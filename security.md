# Sicurezza del codice

Il repository usa le funzioni gratuite di GitHub per i progetti pubblici: CodeQL, secret scanning con push protection e Dependabot.

## Code scanning

Il workflow `.github/workflows/codeql-analysis.yml` usa il setup avanzato di CodeQL (il default setup è disattivato, perché i due non possono convivere). Parte su push e pull request verso `main` e ogni lunedì, così le nuove query vengono applicate anche senza commit.

- Linguaggio: `java`, con `build-mode: manual`. Il progetto viene compilato con JDK 21 (`setup-java`) e `mvn -B clean compile`.
- Query suite: `security-and-quality`, che aggiunge alle query di sicurezza quelle di qualità del codice.
- `github/codeql-action` v4 pubblica i risultati nella scheda Security e salva il SARIF in `sarif-results/`.

## Secret scanning

Secret scanning e push protection sono attivi (Settings > Advanced Security). Un push che contiene un segreto riconosciuto viene bloccato prima di arrivare su GitHub. Non ho definito pattern personalizzati. GitHub non ha trovato segreti; quelli rilevati da GitGuardian sono in [Security_and_Quality.md](Security_and_Quality.md). Le password locali del database stanno in `secrets/`, esclusa da Git.

## Dependabot

Alert e security update sono attivi. `.github/dependabot.yml` controlla tre ecosistemi ogni lunedì:

- `maven` nella radice, cioè l'applicazione (massimo 10 PR aperte);
- `maven` in `/benchmarks`, il modulo JMH (massimo 5 PR);
- `github-actions`, le azioni usate dai workflow.

Minor e patch di ogni ecosistema arrivano in una sola PR di gruppo, i major restano separati. Le PR sono assegnate a `@M0in4`, revisore tramite `.github/CODEOWNERS` (l'opzione `reviewers` è deprecata). Prefissi dei commit: `deps` e `ci`. H2 resta sulla 2.3.232: con la 2.5.x i minion di PIT si bloccano su un lock del database di test, quindi `dependabot.yml` ignora i suoi aggiornamenti minor e major.

## Integrazione nella CI e quality gate

- **CodeQL:** dopo l'analisi, un passo con `jq` legge il SARIF e fa fallire il job se c'è un alert con `security-severity` >= 7.0 (high o critical). Gli alert di sola qualità non bloccano.
- **Dependabot Alert Check:** `.github/workflows/dependabot-alerts.yml` parte su push verso `main`, ogni giorno e a mano. Fallisce se esiste almeno un alert aperto, e stampa severità, pacchetto e GHSA. `GITHUB_TOKEN` non può leggere gli alert Dependabot (HTTP 403), quindi il workflow usa il secret `DEPENDABOT_ALERTS_TOKEN`: un token fine-grained limitato a questo repository con il solo permesso "Dependabot alerts: read".
- Le PR passano anche da build, test, JaCoCo e Checkstyle; su `main` gira anche il mutation testing.

## Politica di sicurezza

**Priorità.** Critical e high si correggono subito, perché bloccano la CI. Medium entro la release successiva. Low e note si valutano: si correggono se il costo è basso, altrimenti si chiudono con una motivazione.

**PR di Dependabot.** Prima del merge tutti i controlli devono essere verdi. Le PR si uniscono una alla volta con squash, controllando la CI di `main` dopo ogni merge. Un aggiornamento che cambia il comportamento a runtime, come il driver MySQL, si prova prima con `docker compose` contro il database reale. Se un aggiornamento rompe la build, si corregge il progetto o si blocca la versione con un `ignore` motivato.

**Segreti.** Nessun segreto nel codice. Le credenziali SMTP arrivano da variabili d'ambiente (`SMTP_USER`, `SMTP_PASSWORD`) o da un file Docker secret (`SMTP_PASSWORD_FILE`). I token della CI stanno nei secret di GitHub, hanno i permessi minimi e scadono dopo 90 giorni al massimo; un token esposto si revoca e si sostituisce subito. Una credenziale SMTP che era nel codice resta nella storia Git: è stata tolta dal codice e va revocata dal proprietario dell'account.

**Altre misure.** I workflow dichiarano permessi minimi. Le librerie di test hanno scope `test` e non finiscono nel `war`.

## Metriche

Al 23 dicembre 2026.

| Strumento | Trovati | Risolti | Aperti |
|---|---|---|---|
| CodeQL, high | 16 | 16 | 0 |
| CodeQL, medium | 1 | 1 | 0 |
| CodeQL, note | 11 | 0 | 11 |
| Secret scanning | 0 | 0 | 0 |
| Dependabot, critical | 5 | 5 | 0 |
| Dependabot, high | 5 | 5 | 0 |
| Dependabot, medium | 1 | 1 | 0 |

- **CodeQL.** I 16 high erano `java/redos` e `java/polynomial-redos` sulle regex di validazione di email e password. Le ho sostituite con `InputValidator`, lineare, verificato da un test con 5000 caratteri ostili. Il medium era `java/insecure-smtp-ssl`: ora `SendMail` verifica l'identità del server SMTP. Gli 11 note sono di sola qualità.
- **Dependabot.** Gli 11 alert riguardavano `h2` 1.4.200, `webdrivermanager`, `mysql-connector-java` e `junit`. Si sono chiusi aggiornando le dipendenze e spostando le librerie di test nello scope `test`.

| Tempo di correzione | |
|---|---|
| Dependabot, dalla prima analisi al merge | 4 minuti |
| CodeQL high e medium | 66 minuti |
| 13 PR Dependabot di aggiornamento | unite in 2 giorni |
