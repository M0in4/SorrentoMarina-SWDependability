# Mutation testing

Il mutation testing usa PIT 1.31.0 con `pitest-junit5-plugin` 1.2.3, che fa girare i test JUnit 6. Si esegue con:

```bash
mvn test-compile org.pitest:pitest-maven:mutationCoverage
```

`test-compile` va lanciato prima di PIT: è la fase che prepara la proprietà `argLine` (agente JaCoCo e Java agent di Mockito) che PIT passa ai test. Senza, PIT si ferma con `NoSuchFileException: {argLine}`. Il report HTML è in `target/pit-reports/index.html`.

## Configurazione

| Parametro | Valore |
|---|---|
| `targetClasses` | `theboys.sorrentomarina.*` |
| `targetTests` | `theboys.sorrentomarina.*` |
| `excludedTestClasses` | `theboys.sorrentomarina.e2e.*` (test Selenium, richiedono un browser) |
| `mutationThreshold` | 80 |
| `coverageThreshold` | 80 |
| `timeoutConstant` / `timeoutFactor` | 5000 ms / 1.5 |
| `outputFormats` | XML, HTML |

Uso l'insieme di mutatori predefinito di PIT: condizioni negate, confini delle condizioni, operazioni matematiche, chiamate a metodi `void` rimosse e valori di ritorno sostituiti. Il timeout ferma i cicli infiniti, contati come uccisi.

La configurazione ereditata aveva PIT 1.15.0 e una soglia del 50%. Ho portato la soglia all'80% come chiede la traccia.

## Risultati

| Misura | Primo giro | Dopo i nuovi test | 25 dicembre 2026 |
|---|---|---|---|
| Mutanti generati | 727 | 727 | 751 |
| Uccisi | 457 | 599 | 628 |
| Sopravvissuti | 240 | 108 | 106 |
| Senza copertura | 30 | 20 | 17 |
| Mutation score | 63% | 82% | 84% |
| Test strength | 66% | 85% | 86% |

L'ultima colonna tiene conto del codice e dei test aggiunti nei laboratori successivi.

Al primo giro la copertura delle righe era già al 97%, ma solo due mutanti su tre venivano scoperti. Molti test eseguivano un'action e controllavano soltanto la pagina restituita.

Ho aggiunto cinque classi di test (52 test) per le action con più mutanti sopravvissuti. Controllano il messaggio esatto per ogni campo non valido, i valori al limite delle regole di lunghezza, i dati scritti nel database, gli attributi messi nella richiesta o tolti dalla sessione e la pagina mostrata quando il database non risponde.

| Classe | Prima | Dopo |
|---|---|---|
| `CreaLidoAction` | 45/81 | 80/81 |
| `ModificaLidoAction` | 29/61 | 60/61 |
| `MostraDashboardEnteAction` | 6/36 | 35/36 |
| `WelcomeAction` | 5/30 | 29/30 |
| `ModificaCredenzialiAction` | 28/46 | 43/46 |

Per la dashboard ho aggiunto prenotazioni al database di test: con una sola prenotazione al giorno `100 * 1` e `100 / 1` danno lo stesso valore e il mutante non si può distinguere.

## Mutanti rimasti

Dei 123 mutanti non uccisi oggi:

- 41 tolgono una chiamata a `request.setAttribute` e 12 a `response.setStatus`: i test non verificano questi effetti;
- 18 tolgono `printStackTrace` nei blocchi `catch`. Sono mutanti equivalenti: la stampa non cambia il comportamento, quindi nessun test può distinguerli;
- 15 sostituiscono il valore restituito, quasi sempre la pagina di errore di un `catch` mai eseguito;
- 13 spostano il confine di una condizione, per esempio `<=` in `<`, in controlli di lunghezza senza un test sul valore limite.

Package con il punteggio più basso:

| Package | Uccisi |
|---|---|
| `actionsRecensione` | 20/36 (56%) |
| `actionsAnnuncio` | 34/59 (58%) |
| `actionsPrenotazione` | 69/96 (72%) |
| `actionsUtente` | 97/126 (77%) |

I modelli e i manager di annunci, recensioni e utenti sono al 100%.

Scrivendo i test per la dashboard ho notato un difetto in `TablePrenotazioneManager.getAffluenza()`: il secondo ciclo, sulle date di fine, leggeva `getData_inizio()` e sommava i conteggi sotto una chiave `null`. L'ho corretto in seguito, con un test che prima falliva.

## Integrazione continua

PIT esegue la suite centinaia di volte, quindi ha un workflow separato, `mutation.yml`, come suggerisce la traccia. Parte a ogni push su `main` e a mano da GitHub Actions, fallisce sotto l'80% e salva il report come artifact `pit-reports`. Il servizio di badge della traccia (`badge.pitest.org`) non risponde: nel README uso il badge del workflow e uno statico con il punteggio.

Un giro ha dato un falso 94%: il file H2 dei test si era corrotto e PIT conta come uccisi i mutanti con `RUN_ERROR`. Ora il database dei test è in memoria e il workflow fallisce se trova un `RUN_ERROR`.

## Piano di miglioramento

1. Verificare `setAttribute` e `setStatus` nei test di `EseguiPrenotazioneAction` (11 mutanti), `RegistrazioneAction` (9), `ModificaAnnuncioRespLidoAction` (7) e `CreaAnnuncioAction` (7), come già fatto per le cinque classi sopra.
2. Aggiungere test sui valori limite delle regole di lunghezza di annunci e recensioni.
3. Coprire i blocchi `catch` con un `DataSource` che lancia `SQLException`.
4. Escludere `printStackTrace` dalle mutazioni con `avoidCallsTo`, oppure sostituirlo con un logger, così il punteggio misura solo mutanti che un test può uccidere.
5. Quando il punteggio supera stabilmente l'85%, alzare `mutationThreshold`.
