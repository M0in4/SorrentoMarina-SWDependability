package theboys.sorrentomarina.router;

import java.util.HashMap;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.mockito.Mockito;
import theboys.sorrentomarina.actions.actionsUtils.Action;
import theboys.sorrentomarina.actions.actionsUtils.ChainableAction;
import theboys.sorrentomarina.actions.actionsUtils.NotFoundAction;

/**
 * @author theboys
 */
public class RouterTest {

    /**
     * Test - router
     */
    @Test
    public void testCtor() {
        Router router = new Router(new HashMap<>());
        assertNotNull(router, "It should create a non empty router");
    }

    /**
     * Test - senza percorso
     */
    @Test
    public void testAddRouteWithNoRoutes() {
        Router router = new Router(new HashMap<>());
        router.addRoute(HttpMethod.GET, "/someUrl", null);
        int size = router.getActionMap().get(HttpMethod.GET).size();
        assertEquals(1, size, "It should initialize and add route");
    }

    /**
     * Test - con percorso
     */
    @Test
    public void testAddRouteWithRoutes() {
        Router router = new Router(new HashMap<>());
        router.addRoute(HttpMethod.GET, "/someUrl", null);
        router.addRoute(HttpMethod.GET, "/another", null);
        int size = router.getActionMap().get(HttpMethod.GET).size();
        assertEquals(2, size, "It sohuld append route");
    }

    /**
     * Testa la gestione del percorso con azione non registrata
     */
    @Test
    public void testHandleRouteWithUnregisteredAction() {
        Router router = new Router(new HashMap<>());
        Action action = router.handleRoute(HttpMethod.GET, "/");
        assertTrue(action instanceof NotFoundAction, "It should return NotFound Action");
    }

    /**
     * Testa la gestione del percorso con azione registrata
     */
    @Test
    public void testHandleRouteWithRegisteredActions() {
        Router router = new Router(new HashMap<>());
        ChainableAction ca = Mockito.mock(ChainableAction.class);
        router.post("/postaction", ca);
        Action action = router.handleRoute(HttpMethod.POST, "/postaction");
        assertTrue(action instanceof ChainableAction, "It should return a ChainableAction");
    }

    /**
     * Testa la gestione del percorso senza azione
     */
    @Test
    public void testHandleRouteWithActionNotFound() {
        Router router = new Router(new HashMap<>());
        ChainableAction ca = Mockito.mock(ChainableAction.class);
        router.post("/postaction", ca);
        Action action = router.handleRoute(HttpMethod.POST, "/post");
        assertTrue(action instanceof NotFoundAction, "It should return a NotFound action");
    }

    @org.openjdk.jmh.annotations.State(org.openjdk.jmh.annotations.Scope.Thread)
    public static class _Benchmark extends se.chalmers.ju2jmh.api.JU2JmhBenchmark {

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testCtor() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testCtor, this.description("testCtor"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testAddRouteWithNoRoutes() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testAddRouteWithNoRoutes, this.description("testAddRouteWithNoRoutes"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testAddRouteWithRoutes() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testAddRouteWithRoutes, this.description("testAddRouteWithRoutes"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testHandleRouteWithUnregisteredAction() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testHandleRouteWithUnregisteredAction, this.description("testHandleRouteWithUnregisteredAction"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testHandleRouteWithRegisteredActions() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testHandleRouteWithRegisteredActions, this.description("testHandleRouteWithRegisteredActions"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_testHandleRouteWithActionNotFound() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::testHandleRouteWithActionNotFound, this.description("testHandleRouteWithActionNotFound"));
        }

        private RouterTest implementation;

        @java.lang.Override
        public void createImplementation() throws java.lang.Throwable {
            this.implementation = new RouterTest();
        }

        @java.lang.Override
        public RouterTest implementation() {
            return this.implementation;
        }
    }
}
