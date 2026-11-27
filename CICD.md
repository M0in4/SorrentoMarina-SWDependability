# CI/CD di SorrentoMarina

Ho configurato `.github/workflows/ci.yml` per eseguire i test a ogni push su `main` e quando si apre o si aggiorna una pull request verso `main`.

## Come funziona il workflow

Il job parte su `ubuntu-latest`, scarica il codice e configura Java 21 con Eclipse Temurin. La cache Maven riutilizza le dipendenze già scaricate. La chiave della cache include l'hash del `pom.xml`, quindi cambia se modifico il file.

Prima dei test, il workflow crea un database SQLite temporaneo usando `schema.sql`. La query `SELECT COUNT(*) FROM LIDO;` verifica che la tabella sia accessibile.

## Test e risultato

Il passo **Run tests** esegue `mvn clean test`. `clean` rimuove gli output della build precedente, poi Maven ricompila il progetto ed esegue i test. Nella stessa fase Checkstyle controlla lo stile del codice e JaCoCo genera il report di copertura. Se un test fallisce, Maven segnala l'errore nel log di GitHub Actions e il job fallisce.

Uso lo stesso comando in locale e su GitHub. Il `pom.xml` e `schema.sql` sono versionati, quindi il runner usa la configurazione del commit che sta verificando. La versione esatta dell'ambiente può cambiare perché `ubuntu-latest` viene aggiornato da GitHub.

In locale ho ottenuto 444 test passati, uno saltato e zero errori o fallimenti. Dopo il push su `main`, ho verificato che anche il passo **Run tests** su GitHub Actions fosse verde.