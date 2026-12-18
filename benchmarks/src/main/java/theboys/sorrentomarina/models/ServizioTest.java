package theboys.sorrentomarina.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import theboys.sorrentomarina.models.modelsLido.Servizio;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author theboys
 */
public class ServizioTest {

    Servizio servizio;

    /**
     * Metodo che inizializza un servizio
     */
    @BeforeEach
    public void init() {
        servizio = new Servizio(1, true, false, true, false, false, true, false);
    }

    /**
     * test per il metodo getId
     */
    @Test
    public void getIdTest() {
        int id = servizio.getId();
        assertEquals(1, id, "Should return 1");
    }

    /**
     * test per il metodo isBar
     */
    @Test
    public void isBarTest() {
        assertEquals(servizio.isBar(), true, "Should return true");
    }

    /**
     * test per il metodo isRistorante
     */
    @Test
    public void isRistoranteTest() {
        assertEquals(servizio.isRistorante(), false, "Should return false");
    }

    /**
     * test per il metodo isAnimazione
     */
    @Test
    public void isAnimazioneTest() {
        assertEquals(servizio.isAnimazione(), true, "Should return true");
    }

    /**
     * test per il metodo isWifi
     */
    @Test
    public void isWifiTest() {
        assertEquals(servizio.isWifi(), false, "Should return false");
    }

    /**
     * test per il metodo isCabina
     */
    @Test
    public void isCabinaTest() {
        assertEquals(servizio.isCabina(), false, "Should return false");
    }

    /**
     *  test per il metodo isBeachVolley
     */
    @Test
    public void isBeachVolleyTest() {
        assertEquals(servizio.isBeach_volley(), true, "Should return true");
    }

    /**
     * test per il metodo isCanoa
     */
    @Test
    public void isCanoaTest() {
        assertEquals(servizio.isCanoa(), false, "Should return false");
    }

    /**
     * test per il metodo setId
     */
    @Test
    public void setIdTest() {
        servizio.setId(2);
        assertEquals(2, servizio.getId(), "Should return 2");
    }

    /**
     * test per il metodo setBar
     */
    @Test
    public void setBarTest() {
        servizio.setBar(false);
        assertEquals(false, servizio.isBar(), "Should return false");
    }

    /**
     * test per il metodo setRistorante
     */
    @Test
    public void setRistoranteTest() {
        servizio.setRistorante(true);
        assertEquals(true, servizio.isRistorante(), "Should return true");
    }

    /**
     * test per il metodo setAnimazione
     */
    @Test
    public void setAnimazioneTest() {
        servizio.setAnimazione(false);
        assertEquals(false, servizio.isAnimazione(), "Should return false");
    }

    /**
     * test per il metodo setWifi
     */
    @Test
    public void setWifiTest() {
        servizio.setWifi(true);
        assertEquals(true, servizio.isWifi(), "Should return true");
    }

    /**
     * test per il metodo setCabina
     */
    @Test
    public void setCabinaTest() {
        servizio.setCabina(true);
        assertEquals(true, servizio.isCabina(), "Should return true");
    }

    /**
     * test per il metodo setBeach_volley
     */
    @Test
    public void setBeachVolleyTest() {
        servizio.setBeach_volley(false);
        assertEquals(false, servizio.isBeach_volley(), "Should return false");
    }

    /**
     * test per il metodo setCanoa
     */
    @Test
    public void setCanoaTest() {
        servizio.setCanoa(true);
        assertEquals(true, servizio.isCanoa(), "Should return true");
    }

    /**
     * test per il metodo isAllFalse
     */
    @Test
    public void isAllFalseTest1() {
        Servizio servizio = new Servizio(false, false, false, false, false, false, true);
        assertEquals(false, servizio.isAllFalse(), "Should return false");
    }

    /**
     * test per il metodo isAllFalse
     */
    @Test
    public void isAllFalseTest2() {
        Servizio servizio = new Servizio(false, false, false, false, false, false, false);
        assertEquals(true, servizio.isAllFalse(), "Should return true");
    }

    /**
     * test per il metodo isAllFalse
     */
    @Test
    public void isAllFalseTest3() {
        Servizio servizio = new Servizio(true, true, true, true, true, true, true);
        assertEquals(false, servizio.isAllFalse(), "Should return false");
    }

    /**
     * test per il metodo isAllFalse
     */
    @Test
    public void isAllFalseTest4() {
        Servizio servizio = new Servizio(false, false, false, false, false, true, false);
        assertEquals(false, servizio.isAllFalse(), "Should return false");
    }

    /**
     * test per il metodo isAllFalse
     */
    @Test
    public void isAllFalseTest5() {
        Servizio servizio = new Servizio(false, false, false, false, true, false, false);
        assertEquals(false, servizio.isAllFalse(), "Should return false");
    }

    /**
     * test per il metodo isAllFalse
     */
    @Test
    public void isAllFalseTest6() {
        Servizio servizio = new Servizio(false, false, false, true, false, false, false);
        assertEquals(false, servizio.isAllFalse(), "Should return false");
    }

    /**
     * test per il metodo isAllFalse
     */
    @Test
    public void isAllFalseTest7() {
        Servizio servizio = new Servizio(false, false, true, false, false, false, false);
        assertEquals(false, servizio.isAllFalse(), "Should return false");
    }

    /**
     * test per il metodo isAllFalse
     */
    @Test
    public void isAllFalseTest8() {
        Servizio servizio = new Servizio(false, true, false, false, false, false, false);
        assertEquals(false, servizio.isAllFalse(), "Should return false");
    }

    /**
     * test per il metodo isAllFalse
     */
    @Test
    public void isAllFalseTest9() {
        Servizio servizio = new Servizio(true, false, false, false, false, false, false);
        assertEquals(false, servizio.isAllFalse(), "Should return false");
    }

    @org.openjdk.jmh.annotations.State(org.openjdk.jmh.annotations.Scope.Thread)
    public static class _Benchmark extends se.chalmers.ju2jmh.api.JU2JmhBenchmark {

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_getIdTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::getIdTest, this.description("getIdTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isBarTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isBarTest, this.description("isBarTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isRistoranteTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isRistoranteTest, this.description("isRistoranteTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isAnimazioneTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isAnimazioneTest, this.description("isAnimazioneTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isWifiTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isWifiTest, this.description("isWifiTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isCabinaTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isCabinaTest, this.description("isCabinaTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isBeachVolleyTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isBeachVolleyTest, this.description("isBeachVolleyTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isCanoaTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isCanoaTest, this.description("isCanoaTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_setIdTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::setIdTest, this.description("setIdTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_setBarTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::setBarTest, this.description("setBarTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_setRistoranteTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::setRistoranteTest, this.description("setRistoranteTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_setAnimazioneTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::setAnimazioneTest, this.description("setAnimazioneTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_setWifiTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::setWifiTest, this.description("setWifiTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_setCabinaTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::setCabinaTest, this.description("setCabinaTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_setBeachVolleyTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::setBeachVolleyTest, this.description("setBeachVolleyTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_setCanoaTest() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::setCanoaTest, this.description("setCanoaTest"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isAllFalseTest1() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isAllFalseTest1, this.description("isAllFalseTest1"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isAllFalseTest2() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isAllFalseTest2, this.description("isAllFalseTest2"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isAllFalseTest3() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isAllFalseTest3, this.description("isAllFalseTest3"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isAllFalseTest4() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isAllFalseTest4, this.description("isAllFalseTest4"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isAllFalseTest5() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isAllFalseTest5, this.description("isAllFalseTest5"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isAllFalseTest6() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isAllFalseTest6, this.description("isAllFalseTest6"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isAllFalseTest7() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isAllFalseTest7, this.description("isAllFalseTest7"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isAllFalseTest8() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isAllFalseTest8, this.description("isAllFalseTest8"));
        }

        @org.openjdk.jmh.annotations.Benchmark
        public void benchmark_isAllFalseTest9() throws java.lang.Throwable {
            this.createImplementation();
            this.runBenchmark(this.implementation()::isAllFalseTest9, this.description("isAllFalseTest9"));
        }

        @java.lang.Override
        public void before() throws java.lang.Throwable {
            super.before();
            this.implementation().init();
        }

        private ServizioTest implementation;

        @java.lang.Override
        public void createImplementation() throws java.lang.Throwable {
            this.implementation = new ServizioTest();
        }

        @java.lang.Override
        public ServizioTest implementation() {
            return this.implementation;
        }
    }
}
