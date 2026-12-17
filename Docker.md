# Docker di SorrentoMarina

Ho containerizzato SorrentoMarina con un container Tomcat per l'applicazione e un servizio MySQL. Lo schema è in `mysql-init/01-schema.sql` e viene caricato al primo avvio.

## Dockerfile

Il Dockerfile usa due stage. Il primo compila il WAR con Maven e Java 21, lo stesso JDK della CI. Il secondo prende dal primo solo il WAR e lo mette in un'immagine Tomcat 11 con JRE 21. In questo modo l'immagine finale non contiene Maven né i sorgenti.

Ho evitato gli errori più comuni. Le immagini base hanno una versione precisa e non un tag che cambia nel tempo. Tomcat non gira come root ma con un utente dedicato, proprietario solo delle cartelle in cui Tomcat scrive. Nel Dockerfile non ci sono password e per i file uso solo `COPY`. Ho aggiunto anche timeout e tentativi per i download di Maven: in una prova un download bloccato aveva fermato la build per un'ora.

L'immagine ha un `HEALTHCHECK` che controlla la pagina di login. È scritto in bash perché nell'immagine non c'è curl.

## Docker Compose

Il file `docker-compose.yml` avvia due servizi. Il servizio `web` è l'applicazione sulla porta 8080 e parte solo quando il database risponde. Il servizio `db` usa MySQL 8.4 e salva i dati nel volume nominato `db_data`. La porta del database non è esposta sul computer host.

Entrambi i servizi hanno un healthcheck e `restart: on-failure`. Le password non sono scritte nel compose: le leggo da due file nella cartella `secrets/`, che è esclusa da Git. MySQL le legge con le variabili `_FILE`, mentre per Tomcat lo script `docker/setenv.sh` legge il file e passa la password a `context.xml`.

Per avviare il progetto bisogna prima creare i due file con le password:

```bash
mkdir -p secrets && chmod 700 secrets
(umask 077; openssl rand -base64 24 > secrets/db_password.txt; openssl rand -base64 24 > secrets/db_root_password.txt)
docker compose up -d --build
```

## Prova di guasti e persistenza

Sul compose di riferimento c'è un solo servizio: quando lo fermo, tutta l'applicazione diventa irraggiungibile e devo riavviarla a mano. I dati si salvano solo perché il file del database è montato da `/tmp` del mio computer.

Con il mio compose ho fermato il database con `docker compose stop db`. L'applicazione è rimasta attiva: il login funzionava, mentre le pagine che leggono i dati davano errore. Dopo `docker compose start db` la home è tornata a funzionare senza riavviare `web`, perché il pool di connessioni controlla le connessioni con una query di prova. Nella prima prova MySQL veniva chiuso in modo forzato, perché Docker aspettava solo un secondo. Ho aggiunto `stop_grace_period` per dargli il tempo di chiudersi correttamente. Infine ho registrato un utente, ho eseguito `docker compose down` e poi `up -d`: l'utente era ancora presente, quindi i dati restano nel volume.

## Audit dei file di riferimento

Il Dockerfile di riferimento usa un tag che cambia nel tempo: il commento parla di Tomcat 10, ma oggi viene installato Tomcat 11. Il container gira come root e non ha un healthcheck. Il WAR deve essere compilato prima, fuori da Docker.

Il compose di riferimento ha un solo servizio, senza un database separato, senza volume nominato, healthcheck o politica di riavvio. Il database SQLite è un file montato da `/tmp`: se il file non esiste, Docker crea una cartella al suo posto e l'applicazione non funziona.

## Audit del workflow di riferimento

1. Il workflow parte con `workflow_run` quando termina "CI/CD Pipeline" e controlla che la conclusione sia `success`. Nel progetto però due workflow hanno quel nome, quindi parte due volte. Lo stesso controllo blocca anche l'avvio manuale.
2. Le credenziali di Docker Hub sono salvate come secret di GitHub e nei log vengono nascoste. Al posto della password è meglio usare un access token.
3. L'immagine viene costruita per `linux/amd64` e `linux/arm64`, così funziona sia sui server x86 sia sui computer ARM. Non configura però QEMU, che Docker indica per costruire immagini di un'altra architettura.
4. Le dipendenze Maven sono in cache con una chiave basata sul `pom.xml`, e anche la build Docker usa la cache di GitHub Actions.
5. I tag vengono creati con `docker/metadata-action`, ma sono sempre `latest` e `jakarta-ee10`, quindi non si capisce da quale commit arriva l'immagine. Inoltre il checkout prende l'ultimo commit di `main` e non per forza quello testato.

## Il mio workflow

Nel mio `docker-build.yml` il job parte solo quando `ci.yml` termina con successo dopo un push, oppure quando lo avvio a mano. Prima della build faccio il checkout del commit testato dalla CI. Il workflow pubblica l'immagine `michs404/sorrentomarina` per amd64 e arm64, con il tag `latest` e un tag con lo SHA del commit. Ho verificato che la run fosse verde e che i tag fossero su Docker Hub.

`deployment.yaml` e il deploy su GCP non fanno parte del laboratorio e usano ancora SQLite.
