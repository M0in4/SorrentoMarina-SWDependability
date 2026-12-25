# Sicurezza e qualità: GitGuardian, Snyk e SonarQube Cloud

Questo report completa [security.md](security.md), dedicato agli strumenti di GitHub. Dati al 23 dicembre 2026.

## Integrazione nella CI

I tre controlli sono in `.github/workflows/ci.yml`, dopo i test e le soglie JaCoCo, su push e pull request verso `main`.

| Strumento | Azione | Cosa fa |
|---|---|---|
| GitGuardian | `GitGuardian/ggshield-action@v1` | cerca segreti nei commit nuovi |
| Snyk | `snyk/actions/maven@v1` | fallisce con vulnerabilità high o critical nelle dipendenze |
| SonarQube Cloud | `SonarSource/sonarqube-scan-action@v9` | analizza il codice e legge la copertura da JaCoCo |

- I token stanno nei secret di GitHub: `GITGUARDIAN_API_KEY`, `SNYK_TOKEN`, `SONAR_TOKEN`.
- Il checkout usa `fetch-depth: 0`, perché GitGuardian e SonarQube leggono la storia Git.
- Ogni controllo parte anche se il precedente fallisce, così un'esecuzione mostra tutti i risultati.
- Nelle PR di Dependabot i tre passi sono saltati, perché lì i secret non sono disponibili.

La prima esecuzione è fallita per due errori di configurazione. Snyk riceveva il `JAVA_HOME` del runner, che nel suo container non esiste: ora il passo imposta quello del container. SonarQube rifiutava l'analisi dalla CI perché era attiva anche l'Automatic Analysis, che ho disattivato.

## Problemi di sicurezza trovati

**GitGuardian.** Nella CI nessun segreto nei commit nuovi. La scansione della storia ha trovato 13 incidenti:

| Incidenti | Dove | Valutazione |
|---|---|---|
| 11 | `src/test/` | credenziali finte usate dai test |
| 1 | `k8s/minimal-deployment.yaml` | password del database in un file rimosso, ancora nella storia Git |
| 1 | `src/main/webapp/js/weather.js` | chiave OpenWeatherMap, segnalata come valida (trovata anche da SonarQube) |

Gli ultimi due sono reali e vengono dal progetto di partenza. La password va considerata pubblica e non va riutilizzata: oggi quelle del database stanno in `secrets/`, esclusa da Git. La chiave OpenWeatherMap è ancora aperta: viaggia nel browser, quindi spostarla in un altro file non basta. Va revocata dal proprietario e sostituita con una usata solo dal server.

La vecchia password SMTP, descritta in `security.md`, non compare tra i 13 incidenti: è un falso negativo.

**Snyk.** 22 dipendenze controllate, nessuna vulnerabilità high o critical. Il risultato è coerente con Dependabot, i cui alert erano già stati chiusi.

**SonarQube.** La prima analisi ha segnalato una SQL injection in `TablePrenotazioneManager`: le date ricevute dalla richiesta erano concatenate nella query. CodeQL non aveva alert aperti su questo punto. Rileggendo la classe ho trovato lo stesso difetto in un terzo metodo, non segnalato. Ho scritto tre test che passano SQL al posto della data: prima della correzione fallivano, ora passano. Le tre query usano parametri `?`.

## Metriche di qualità

Analisi della CI su `src/main` e `src/test`, commit `67b80df`.

| Metrica | Valore |
|---|---|
| Quality gate | superato |
| Bug | 61 (affidabilità E) |
| Vulnerabilità | 30 (sicurezza E) |
| Code smell | 13 (manutenibilità A) |
| Copertura | 61,2% |
| Copertura del codice nuovo | 100% |
| Duplicazione | 3,6% |

- 38 bug su 61 sono campi dei form senza etichetta, un problema di accessibilità. Altri sono in librerie CSS e JavaScript di terzi.
- 18 vulnerabilità su 30 sono chiamate a `printStackTrace`, 7 riguardano hash deboli: le password erano salvate con SHA-1.
- Il quality gate passa perché valuta il codice nuovo, non quello ereditato.

La prima analisi automatica contava 78 bug e 37 vulnerabilità. Il calo non è un miglioramento: la CI analizza meno file. Inoltre SonarQube ha segnato la SQL injection come risolta prima della correzione. La prova che il difetto è chiuso sono i test, non il contatore.

**Password.** Dopo questa analisi ho sostituito SHA-1 con bcrypt (classe `PasswordHasher`, costo 10). SHA-1 è veloce e senza sale: chi ruba il database prova miliardi di password al secondo. I vecchi hash non sono più accettati, quindi un database già creato va ricreato. Nell'analisi del 25 dicembre le vulnerabilità sono scese da 30 a 23.

**Prossimi interventi**: usare un logger al posto di `printStackTrace`, aggiungere le etichette ai form.

## Lezioni apprese

- **Un controllo verde non dimostra che il codice è sicuro.** La CI era verde con la SQL injection ancora presente.
- **Più strumenti si completano.** Solo SonarQube ha visto la SQL injection, solo GitGuardian la password nella storia Git. Nessuno ha segnalato la password SMTP.
- **Togliere un segreto dal codice non basta.** Resta nella storia Git: va revocato.
- **Gli avvisi vanno valutati uno per uno.** 11 incidenti su 13 erano dati di test; quelli reali erano 2.
