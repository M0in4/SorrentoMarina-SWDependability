package theboys.sorrentomarina.benchmarks;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.commons.codec.digest.DigestUtils;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.DynamicHalt;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;

/**
 * Benchmarks whose warm-up is ended by AMBER: the JPT service classifies the last
 * 100 warm-up iterations and stops the warm-up once it predicts a steady state.
 * Only compiled with the amber profile, because @DynamicHalt exists only in AMBER.
 */
@Measurement(iterations = 10, time = 1, timeUnit = TimeUnit.SECONDS)
@Fork(2)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Thread)
@DynamicHalt(model = "oscnn")
public class AmberWarmupBenchmark {

  /**
   * Example from the Lab 6 guide. The guide keeps the list in the state and resets it
   * per iteration, but within one iteration it grows by 50 strings per call (millions of
   * calls per second); a new list per call keeps memory bounded.
   */
  @Benchmark
  public List<String> listAdd() {
    List<String> list = new ArrayList<>();
    for (int i = 0; i < 50; i++) {
      list.add("element" + i);
    }
    return list;
  }

  /** The SHA-1 hash with a short password, whose warm-up was unstable with plain JMH. */
  @Benchmark
  public String sha1ShortPassword() {
    return DigestUtils.sha1Hex("password1");
  }
}
