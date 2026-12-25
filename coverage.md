# Copertura del codice

La copertura è misurata con JaCoCo 0.8.16 sui test di unità e di integrazione (573 test). Il report locale si genera con:

```bash
mvn clean verify
```

Il report HTML è in `target/site/jacoco/index.html`.

## Configurazione

Il plugin `jacoco-maven-plugin` nel `pom.xml` ha tre esecuzioni:

- `prepare-agent` collega l'agente JaCoCo alla JVM dei test tramite la proprietà `argLine`. Per questo la configurazione di surefire inizia con `@{argLine}`, prima del Java agent di Mockito;
- `report`, nella fase `test`, scrive il report in HTML, XML e CSV;
- `check`, nella fase `verify`, applica il quality gate e fa fallire la build se una soglia non è rispettata.

Le soglie valgono per ogni package (`<element>PACKAGE</element>`), come chiede la traccia del laboratorio:

| Contatore | Minimo |
|---|---|
| Righe (`LINE`) | 80% |
| Branch (`BRANCH`) | 75% |
| Classi (`CLASS`) | 100% |

La configurazione ereditata usava una sola regola su tutto il progetto (`BUNDLE`) con righe e branch all'80%. Una regola per package è più severa: un package poco testato non può più nascondersi dietro la media degli altri.

## Risultati

Dati al 25 dicembre 2026.

| Misura | Valore |
|---|---|
| Righe | 1524 su 1562 (97,6%) |
| Branch | 399 su 412 (96,8%) |
| Metodi | 372 su 375 (99,2%) |
| Classi | 73 su 73 (100%) |

Tutti i package rispettano le soglie. I più vicini al limite sono:

| Package | Righe | Branch |
|---|---|---|
| `actionsAnnuncio` | 100% | 76,9% |
| `actionsRecensione` | 93,8% | 92,9% |
| `actionsPrenotazione` | 91,1% | 93,8% |

Le classi con la copertura più bassa:

| Classe | Righe coperte |
|---|---|
| `MostraPrevisioni` | 1 su 2 |
| `SendMail` | 14 su 27 |
| `MostraFormRecensione` | 6 su 9 |
| `MostraModificaLido` | 11 su 14 |
| `ControllaDisponibilitaAction` | 14 su 17 |

Nella maggior parte di queste classi le righe scoperte sono il blocco `catch (SQLException)`, che stampa l'errore e restituisce la pagina 500. I test usano un database H2 funzionante, quindi quel ramo non viene mai eseguito. In `SendMail` è scoperto l'invio vero e proprio, che richiede un server SMTP: i test controllano solo le credenziali mancanti e la scelta del mittente.

Oltre alla lambda di un errore impossibile in `RegistrazioneAction`, due metodi non sono mai eseguiti dai test:

- `MostraPrevisioni.execute`: il suo test chiama solo il metodo `view` della classe base, non l'action;
- `TableTuristaManager.create`: la registrazione è testata tramite `RegistrazioneAction`, ma nessun test crea un turista direttamente dal manager.

I test Selenium non entrano in questi numeri: il codice gira nel container di Tomcat, senza l'agente JaCoCo.

## Integrazione continua

Il workflow `ci.yml` esegue `mvn clean test`, poi `mvn verify -DskipTests` per il quality gate: il secondo comando riusa i dati raccolti dal primo e non ripete i test. Seguono il report dei test con `dorny/test-reporter@v3` e due caricamenti su CodeCov con `codecov/codecov-action@v7`: il file `jacoco.xml` per la copertura e i file XML di surefire per i risultati dei test.

Rispetto alla traccia ho aggiornato le azioni alle versioni correnti. `codecov/test-results-action` è stata archiviata dai suoi autori: al suo posto uso `codecov-action` con `report_type: test_results`. Entrambi i caricamenti hanno `fail_ci_if_error: false`, quindi un problema di CodeCov non blocca la pipeline. Il repository è pubblico e CodeCov accetta i dati anche senza token; il secret `CODECOV_TOKEN` resta previsto nel workflow.

## Piano di miglioramento

1. Coprire i blocchi `catch` con un `DataSource` che lancia `SQLException`, come già fatto per `CreaLidoAction`, `ModificaLidoAction`, `WelcomeAction`, `MostraDashboardEnteAction` e le action che eliminano lidi, annunci e recensioni. Le prossime sono `MostraFormRecensione`, `MostraModificaLido` e `ControllaDisponibilitaAction`.
2. Correggere il test di `MostraPrevisioni` perché chiami `execute`.
3. Aggiungere un test di `TableTuristaManager.create` che crea un turista e lo rilegge dal database.
4. Portare i branch di `actionsAnnuncio` sopra l'80%, coprendo i controlli su titolo, contenuto e foto (valore mancante e lunghezza al limite) in `CreaAnnuncioAction` e `ModificaAnnuncioRespLidoAction`.
5. Quando il package più debole supera stabilmente l'85%, alzare la soglia dei branch da 75% a 80%.

La copertura dice quali righe vengono eseguite, non se i test ne controllano il risultato. Per questo la affianco al mutation testing, descritto in [mutation.md](mutation.md).
