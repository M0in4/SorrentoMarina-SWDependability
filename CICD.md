# CI/CD di SorrentoMarina

La pipeline è in `.github/workflows/ci.yml`. Parte a ogni push su `main` e quando si apre o si aggiorna una pull request verso `main`.

## Fasi del workflow

Il job gira su `ubuntu-latest` ed esegue questi passi:

1. **Checkout.** Scarica il codice con tutta la storia Git (`fetch-depth: 0`), che serve a GitGuardian e SonarQube.
2. **Ambiente.** Configura Java 21 con Eclipse Temurin e recupera dalla cache le dipendenze Maven. La chiave della cache include l'hash dei `pom.xml`, quindi cambia se li modifico.
3. **Database.** Crea un database SQLite temporaneo da `schema.sql`. La query `SELECT COUNT(*) FROM LIDO;` verifica che la tabella sia accessibile.
4. **Test.** `mvn clean test` cancella gli output precedenti, ricompila il progetto ed esegue i test. Nella stessa fase Checkstyle controlla lo stile del codice.
5. **Copertura.** `mvn jacoco:report` genera il report e `mvn verify -DskipTests` applica le soglie JaCoCo, senza ripetere i test. Lo stesso comando crea il WAR.
6. **Sicurezza e qualità.** GitGuardian cerca segreti nei commit nuovi, Snyk controlla le vulnerabilità delle dipendenze e SonarQube Cloud analizza il codice. Ogni controllo parte anche se uno precedente fallisce. Nelle PR di Dependabot i tre passi sono saltati, perché lì i secret non sono disponibili.
7. **Report.** I risultati dei test sono salvati come artifact per 14 giorni, mostrati in GitHub Actions e inviati a Codecov insieme alla copertura.
8. **WAR.** Se tutti i passi obbligatori passano, il WAR viene salvato come artifact per 30 giorni. Il nome contiene lo SHA del commit.

## Riproducibilità della build

- `pom.xml` e `schema.sql` sono versionati: il runner usa la configurazione del commit che sta verificando.
- Le versioni delle librerie sono scritte nel `pom.xml` e aggiornate da Dependabot con pull request controllate dalla CI.
- Ogni esecuzione parte da una macchina nuova e da `mvn clean`, quindi non dipende da file rimasti sul mio computer. In locale uso gli stessi comandi Maven e la stessa versione di Java.
- Il nome del WAR permette di risalire al commit da cui è stato creato.

C'è un limite: `ubuntu-latest` e le azioni, indicate con la sola versione principale, vengono aggiornati nel tempo. Due esecuzioni lontane possono quindi usare un ambiente leggermente diverso.

## Qualità del codice

Il job fallisce se si verifica una di queste condizioni:

- un test fallisce o Checkstyle trova un errore;
- un package scende sotto l'80% di righe, il 75% di branch o il 100% di classi coperte;
- GitGuardian trova un segreto nei commit nuovi;
- Snyk trova una vulnerabilità high o critical.

SonarQube applica il proprio quality gate sul codice nuovo e lo mostra nella sua dashboard. Un problema di Codecov, invece, non blocca la pipeline.

## Altri workflow

- `codeql-analysis.yml`: analisi di sicurezza del codice su push, pull request e ogni lunedì.
- `dependabot-alerts.yml`: fallisce se ci sono alert Dependabot aperti.
- `mutation.yml`: mutation testing a ogni push su `main`.
- `e2e.yml`: test Selenium contro applicazione e MySQL avviati con Docker Compose, su push e pull request.
- `docker-build.yml`: pubblica l'immagine su Docker Hub, solo dopo un'esecuzione riuscita di `ci.yml` su `main`.

I dettagli sono in [testing.md](testing.md), [coverage.md](coverage.md), [mutation.md](mutation.md), [Docker.md](Docker.md), [security.md](security.md) e [Security_and_Quality.md](Security_and_Quality.md).

## Risultato

Al 25 dicembre 2026 la suite conta 573 test, più 36 test end-to-end, senza errori, fallimenti o test saltati.
