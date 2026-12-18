package theboys.sorrentomarina.benchmarks;

import java.io.FileNotFoundException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.TearDown;
import org.openjdk.jmh.annotations.Warmup;
import theboys.sorrentomarina.managers.managersLido.TableLidoManager;
import theboys.sorrentomarina.managers.managersPrenotazione.TablePrenotazioneManager;
import theboys.sorrentomarina.models.modelsLido.Lido;
import theboys.sorrentomarina.models.modelsLido.Servizio;
import theboys.sorrentomarina.utils.MockConnection;

/**
 * Read queries behind the home page search and the dashboard of the local authority,
 * run on the H2 test database loaded from src/test/resources/backup.sql.
 * Run from the SorrentoMarina folder: MockConnection uses paths relative to it.
 */
@Warmup(iterations = 3, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@Fork(2)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.MICROSECONDS)
@State(Scope.Benchmark)
public class DatabaseQueryBenchmark {

  private TableLidoManager lidoManager;
  private TablePrenotazioneManager prenotazioneManager;
  private Servizio noService;
  private Servizio allServices;

  @Setup(Level.Trial)
  public void setup() throws SQLException, FileNotFoundException {
    MockConnection db = MockConnection.getInstance();
    db.initeDb();
    lidoManager = new TableLidoManager(db);
    prenotazioneManager = new TablePrenotazioneManager(db);
    noService = new Servizio(false);
    allServices = new Servizio(true);
  }

  @TearDown(Level.Trial)
  public void tearDown() throws SQLException {
    MockConnection.getInstance().clearDb();
  }

  @Benchmark
  public List<Lido> retriveAll() throws SQLException {
    return lidoManager.retriveAll();
  }

  @Benchmark
  public List<Lido> retriveByServiziNone() throws SQLException {
    return lidoManager.retriveByServizi(noService);
  }

  @Benchmark
  public List<Lido> retriveByServiziAll() throws SQLException {
    return lidoManager.retriveByServizi(allServices);
  }

  @Benchmark
  public HashMap<String, Integer> getAffluenza() throws SQLException {
    return prenotazioneManager.getAffluenza();
  }
}
