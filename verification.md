# Verifica formale con JML

Ho aggiunto specifiche JML ad alcune classi di SorrentoMarina e le ho verificate con OpenJML, in modo statico (ESC) e a runtime (RAC).

## Setup

Uso OpenJML 21.0.30 per macOS arm64, che include un JDK e il solver Z3, aggiunto al `PATH`. Le specifiche sono commenti `//@` nei file `.java`: `javac`, Maven e Docker le ignorano, e non serve `--specs-path`.

Il classpath delle dipendenze si genera con Maven:

```bash
mvn -q dependency:build-classpath -Dmdep.outputFile=target/cp.txt -Dmdep.includeScope=compile
```

Verifica statica:

```bash
M=src/main/java/theboys/sorrentomarina
openjml -esc -cp "$(cat target/cp.txt)" -sourcepath src/main/java --exclude getSource \
  $M/router/Router.java $M/models/modelsLido/Servizio.java $M/models/modelsLido/Lido.java \
  $M/models/modelsPrenotazione/Prenotazione.java $M/models/modelsPrenotazione/Ombrellone.java
```

Verifica a runtime, con gli stessi file più il driver `RacDemo`, che sta in `jml/`, fuori dalla build Maven:

```bash
openjml -rac -d target/rac -cp "$(cat target/cp.txt)" -sourcepath src/main/java <file> jml/theboys/sorrentomarina/router/RacDemo.java
openjml-java -cp "target/rac:$(cat target/cp.txt)" theboys.sorrentomarina.router.RacDemo
```

`openjml-java` è `java -ea` con in più `jmlruntime.jar`; senza, il codice instrumentato fallisce con `NoClassDefFoundError`.

## Specifiche aggiunte

Il progetto non ha uno strato di servizi: la logica sta nelle action, che sono controller. Ho scelto il router e i modelli.

- `Router`: invariante `actionMap != null`; il costruttore richiede una mappa non nulla; `addRoute`, `get` e `post` richiedono argomenti non nulli e garantiscono `\result == this` e la presenza del metodo HTTP nella mappa; `handleRoute` garantisce `\result != null` e restituisce `NotFoundAction` per un metodo non registrato; `getActionMap` è `pure`.
- `Servizio`: invariante `id >= 0`; postcondizioni sui tre costruttori; `isAllFalse` è `pure` con `\result <==> !(bar || ristorante || ... || canoa)`; getter `pure`; setter con `assignable` ed `ensures`.
- `Lido`, `Prenotazione`, `Ombrellone`: invarianti `>= 0` su identificativi, prezzi, costi, numero di posti, righe e colonne; precondizioni corrispondenti su costruttori e setter; getter `pure`; setter con `assignable` ed `ensures`.

## Risultati ESC

Ho provato prima l'esempio `User` della traccia. La soluzione proposta dava 11 errori di visibilità, perché specifiche `public` nominano campi `private`: ho usato `spec_public`. Poi ESC ha trovato un overflow: con `loginCount == Integer.MAX_VALUE`, `login()` viola l'invariante `loginCount >= 0`. Ho aggiunto `requires loginCount < Integer.MAX_VALUE`.

Su SorrentoMarina ESC ha segnalato:

- `NullField` sui campi `String` dei modelli, che sono nulli dopo il costruttore vuoto usato da DbUtils. Ho dichiarato `Lido` e `Prenotazione` `nullable_by_default`.
- `toString` non rispetta una postcondizione di `Object.jml` sulla stringa modellata. L'ho escluso con `//@ skipesc`.
- Due difetti reali in `Router`: `actionMap.get(method)` può essere nullo anche dopo `containsKey`, e `handleRoute` può restituire `null` se una route è registrata con un'action nulla, causando una `NullPointerException` nel `FrontController`. Ho riscritto i due metodi con una sola lettura della mappa e un controllo su `null`: anche nel secondo caso ora restituisce `NotFoundAction`.
- `PossiblyBadCast` in `Action.getSource`, che fa il cast dell'attributo servlet `db` a `DataSource`. È il confine con il container e l'ho escluso con `--exclude getSource`.

Dopo le correzioni ESC non segnala nulla sulle cinque classi, in circa 6 secondi. I 429 test di modelli, router e action passano.

## Risultati RAC

`RacDemo` esegue prima un uso corretto (route sconosciuta, `isAllFalse`, modelli con valori validi): nessuna segnalazione. Poi viola apposta i contratti:

- `addRoute` con action nulla dà `JML precondition is false`;
- `setPrezzo_singolo(-5f)`, `new Prenotazione(..., -1, ...)` e `setNum_riga(-1)` danno la precondizione falsa e `JML invariant is false on leaving method`, con il rimando all'invariante violata.

RAC segnala e lascia proseguire. Il primo caso replica `RouterTest`, che registra action nulle solo per contarle: incoerenza tra test e contratto.

## Esito

Verificate con ESC: tutte le specifiche di `Router`, `Servizio`, `Lido`, `Prenotazione` e `Ombrellone`. Escluse: i `toString` e `Action.getSource`. RAC conferma le specifiche sulle esecuzioni corrette e rileva le violazioni attese.

## Lezioni apprese

- Una verifica fallita non è sempre un bug: nell'esempio `User` mancava una precondizione, in `Router` c'era un difetto vero.
- I default di JML (riferimenti non nulli, visibilità) obbligano a dichiarare cosa il codice assume.
- ESC copre tutte le esecuzioni ma vuole specifiche anche per le librerie; RAC controlla solo i casi eseguiti.
- Le action, legate al container servlet, sono difficili da specificare: conviene isolare la logica in classi semplici.
