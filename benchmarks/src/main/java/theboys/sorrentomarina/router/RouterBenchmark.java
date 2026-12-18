package theboys.sorrentomarina.router;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;
import theboys.sorrentomarina.actions.actionsUtils.Action;
import theboys.sorrentomarina.actions.actionsUtils.NotFoundAction;

/**
 * Route lookup done by the FrontController on every HTTP request.
 * It lives in the router package because Router and HttpMethod are package-private.
 */
@Warmup(iterations = 3, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@Fork(2)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Benchmark)
public class RouterBenchmark {

  private static final String[] GET_ROUTES = {
    "/", "/index", "/dashboard", "/registrazione", "/login", "/logout", "/profilo",
    "/prenotazioniTurista", "/lido", "/annunciLido", "/info", "/dettagliAnnuncio",
    "/recensioniLido", "/formRecensione", "/previsioniMeteo", "/affluenzaLido",
    "/addRecensione", "/mostraPrenotazione1", "/eseguiPrenotazione1", "/dashboardEnte",
    "/mostraCreaLido", "/rimuoviLido", "/annunciRespLido", "/cancellaAnnuncio",
    "/recensioniRespLido", "/cancellaRecensione", "/tutteRecensioni", "/tuttiAnnunci",
    "/mostraModificaLido", "/mostraDisponibilita"
  };

  private static final String[] POST_ROUTES = {
    "/registrazione_account", "/login_account", "/modificaCredenziali", "/creaAnnuncio",
    "/creaLido", "/postiOccupati", "/listaSelezionati", "/modificaAnnuncio", "/modificaLido"
  };

  private Router router;

  /** Registers the same 39 routes as the FrontController. */
  @Setup
  public void setup() {
    router = new Router(new HashMap<>());
    for (String route : GET_ROUTES) {
      router.get(route, new NotFoundAction());
    }
    for (String route : POST_ROUTES) {
      router.post(route, new NotFoundAction());
    }
  }

  @Benchmark
  public Action registeredRoute() {
    return router.handleRoute(HttpMethod.GET, "/lido");
  }

  @Benchmark
  public Action unknownRoute() {
    return router.handleRoute(HttpMethod.GET, "/doesNotExist");
  }
}
