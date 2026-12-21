# Microbenchmark con JMH

Ho misurato alcuni metodi di SorrentoMarina con JMH 1.37, convertito due test con JU2JMH e provato il warm-up dinamico di AMBER.

## Setup

L'applicazione è un `war`, quindi i benchmark stanno nel progetto Maven separato `benchmarks/`, fuori da build principale, CI e Docker. Il `pom.xml` principale pubblica classi e test come jar (`attachClasses`, `test-jar`); `benchmarks/pom.xml` li usa e crea con `maven-shade-plugin` il jar eseguibile.

```bash
mvn install -DskipTests
mvn -f benchmarks/pom.xml package
java -jar benchmarks/target/benchmarks.jar "Router|PasswordHash|DatabaseQuery"
```

Va lanciato dalla cartella del progetto: il database H2 dei test usa percorsi relativi. JVM: GraalVM JDK 21.0.7, Mac M3.

## Metodi misurati e perché

- `Router.handleRoute`: eseguito a ogni richiesta HTTP. Il router ha le stesse 39 route del `FrontController`; misuro una route esistente e una sconosciuta.
- `DigestUtils.sha1Hex`: l'hash della password a ogni login, registrazione e cambio di credenziali. Lo confronto con `sha256Hex`, con una password corta e una lunga (`@Param`).
- Query su H2 di `TableLidoManager` (`retriveAll`, `retriveByServizi` senza filtri e con tutti e sette) e `TablePrenotazioneManager.getAffluenza`: la ricerca in homepage e la dashboard dell'ente.

I metodi restituiscono sempre il risultato, perché il JIT non elimini il lavoro come codice morto.

## Configurazione

Warm-up di 3 iterazioni da 1 s, misura di 5 iterazioni da 1 s, 2 fork, modalità `AverageTime`. Con due fork si vede anche la variabilità tra JVM diverse, che con un solo fork resterebbe nascosta.

## Risultati

| Benchmark | Tempo medio |
|---|---|
| `handleRoute`, route esistente | 2,91 ± 0,02 ns |
| `handleRoute`, route sconosciuta | 3,49 ± 0,03 ns |
| SHA-1, password corta / lunga | 135,8 ± 0,7 / 76,9 ± 0,9 ns |
| SHA-256, password corta / lunga | 80,9 ± 0,3 / 78,1 ± 0,8 ns |
| `retriveAll` | 4,57 ± 0,22 µs |
| `retriveByServizi`, nessun filtro / sette filtri | 4,97 ± 0,46 / 2,09 ± 0,12 µs |
| `getAffluenza` | 3,90 ± 0,67 µs |

Router e hash costano nanosecondi. Le query costano microsecondi già su H2 in memoria, e con MySQL in rete molto di più: il collo di bottiglia è l'accesso ai dati. Il tempo cresce con le righe trasformate in oggetti, non con la costruzione dell'SQL. La route sconosciuta costa 0,6 ns in più perché crea ogni volta un nuovo `NotFoundAction`.

SHA-1 con la password corta è più lento che con la lunga, anche se entrambe stanno in un blocco. Con il JIT C2 (`-XX:-UseJVMCICompiler`) scende a 100 ± 38 ns, con iterazioni tra 75 e 143 ns: l'anomalia dipende dal JIT, non dall'algoritmo. SHA-256 non costerebbe nulla in più.

## JU2JMH

Ho convertito `RouterTest` e `ServizioTest`, deterministici e senza effetti collaterali. Il tool richiede Java 17 e ha copiato in output anche gli altri test, che ho cancellato. I benchmark generati eseguono a ogni operazione il test intero, asserzioni comprese: 52-56 ns contro i 2,9 ns di `handleRoute` misurato direttamente, e circa 1.680 ns per i test con un mock Mockito. Servono a trovare i test costosi; per misurare un metodo serve un benchmark scritto a mano.

## AMBER

AMBER fa durare il warm-up finché un servizio di classificazione (JPT, in Docker, modello OSCNN) non giudica stabili le ultime 100 iterazioni, al massimo 500. Lo uso nel profilo Maven `amber` (`-Pamber`), che compila `AmberWarmupBenchmark` con il `jmh-core` di AMBER installato in locale. Due problemi:

- con il generatore standard indicato dalla traccia, il runner di AMBER non legge l'elenco dei benchmark (`unexpected tag = I`). Ho messo `jmh-core` prima del processor in `annotationProcessorPaths`;
- il jar distribuito non imposta le iterazioni di warm-up a 100 ms come i sorgenti: restavano da 10 s, cioè fino a 83 minuti per fork. Ho passato `-w 100ms`.

```bash
java -jar benchmarks/target/benchmarks.jar AmberWarmupBenchmark -hmodel oscnn -w 100ms
```

| Benchmark | Halt (iterazione) | Risultato |
|---|---|---|
| `listAdd` | 104, 104 | 244,97 ± 0,85 ns |
| SHA-1, password corta | 101, 103 | 86,19 ± 3,28 ns |

Il modello ha fermato il warm-up appena possibile, dopo circa 10 s per fork; la corsa è durata 44 s. Quando c'è l'halt, AMBER non esegue la misura e calcola il risultato sulle ultime 100 iterazioni di warm-up. Per `listAdd` va bene: il tempo è piatto dalla quinta iterazione. Per SHA-1 i due fork si stabilizzano su livelli diversi, circa 100 ns e 72 ns: AMBER giudica ogni fork stabile, ma non può accorgersi che la JVM ha preso decisioni diverse. È la stessa instabilità vista con JMH, e la si vede solo con più fork.

## Miglioramenti

Nessuna modifica al codice: nessun metodo misurato è un collo di bottiglia. Candidati: un solo `NotFoundAction` condiviso nel router, il passaggio a SHA-256, utile soprattutto per la sicurezza, e una sola query in `getAffluenza`, che oggi ne fa due e somma le date di fine sotto una chiave sbagliata.
