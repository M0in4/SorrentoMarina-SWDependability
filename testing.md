# Test di SorrentoMarina

I test di unità usano JUnit 6.1.3 e Mockito 5.25.0. Si eseguono con:

```bash
mvn clean test
```

Il comando esegue anche Checkstyle e genera il report di copertura JaCoCo in `target/site/jacoco/`.

## Aggiornamento delle librerie

Il progetto usava JUnit 5.7 e Mockito 3.6. Ho sostituito le due dipendenze di JUnit con l'aggregatore `junit-jupiter` e Mockito con `mockito-junit-jupiter`, che porta anche l'estensione per JUnit.

Dopo l'aggiornamento 54 test fallivano già nel setup. Selenium 3 porta con sé Byte Buddy 1.8, che non riconosce Java 21, e Maven sceglieva quella versione al posto della 1.17 richiesta da Mockito. Ho fissato la versione di Byte Buddy nella sezione `dependencyManagement`. In seguito Dependabot ha aggiornato Byte Buddy alla 1.18.17 e Selenium alla 4.55.0.

Con Java 21 Mockito si collegava da solo alla JVM durante i test e il log mostrava un avviso. Ora surefire lo carica come Java agent all'avvio, con `-Xshare:off` per evitare l'avviso sulla cache delle classi. Ho aggiunto anche `slf4j-nop` solo per i test, per togliere l'avviso di SLF4J senza un logger.

## Componenti scelti

Ho scritto test nuovi dove la copertura era bassa e il codice è importante per l'utente.

`FrontController` riceve tutte le richieste dell'applicazione ed era allo 0%: il suo unico test era disattivato. Ora sei test controllano l'inizializzazione, il forward verso una JSP, il redirect, le risposte ajax, una route inesistente e un metodo HTTP sbagliato. `RootServlet` ha due test per il redirect della radice.

`ModificaCredenzialiAction` e `RegistrazioneAction` gestiscono password e dati personali. Ho coperto i casi di errore che mancavano: password attuale sbagliata per i responsabili, sessione vuota, ogni regola della password, username non valido ed errore del database. Per le regole della password uso un test parametrizzato con un valore per ogni regola.

Scrivendo i test ho trovato due test esistenti che non provavano quello che dice il loro nome. Usavano una password troppo corta e quindi si fermavano al controllo del formato senza arrivare al codice dei responsabili. Ho trovato anche un confronto tra stringhe con `!=` in `FrontController`, che funzionava solo per caso, e l'ho sostituito con `equals`.

## Mock e principi FIRST

Nei test nuovi richiesta, risposta, sessione e configurazione della servlet sono mock di Mockito. Non serve Tomcat e l'intera suite gira in circa dieci secondi. Per gli errori del database uso un `DataSource` finto che lancia `SQLException`, così provo il caso senza rompere il database di test.

Ogni test controlla un risultato preciso con `assertEquals` o `verify`, non solo l'assenza di eccezioni. Le classi esistenti condividono mock statici creati una volta per classe, quindi un `verify` vedrebbe anche le chiamate degli altri test. I test nuovi creano mock propri. Un test modifica la password nel database H2 e un altro dipendeva dall'ordine di esecuzione: ora il test prepara da solo la password di partenza.

## Copertura

Valori misurati alla fine di questo lavoro; quelli aggiornati sono in [coverage.md](coverage.md).

| | Prima | Dopo |
|---|---|---|
| Righe | 91,9% | 96,6% |
| Branch | 92,5% | 95,3% |
| Test eseguiti | 445, 1 saltato | 465, nessuno saltato |

`FrontController`, `RootServlet` e `RegistrazioneAction` sono al 100%. In `ModificaCredenzialiAction` restano scoperti i blocchi `catch` dei responsabili, che ripetono quello del turista già testato.

## CI

La pipeline esegue `mvn clean test` a ogni push e pull request su `main`. I report di surefire vengono caricati come artifact `surefire-reports` anche quando un test fallisce, e restano disponibili per 14 giorni.

## Limiti noti

I 14 test end-to-end con Selenium usano JUnit 4 e non vengono eseguiti, perché nel progetto non c'è il motore vintage e richiedono un browser. Alcune action stampano lo stack trace delle eccezioni con `printStackTrace`, quindi il log dei test contiene stack trace anche quando tutti i test passano. `javac` segnala operazioni unchecked in `PostiOccupati`, dovute alla libreria json-simple che non usa i tipi generici.

Le prime bozze di alcuni test le ho preparate con l'aiuto di uno strumento di AI; le ho rilette, eseguite e corrette prima di ogni commit.
