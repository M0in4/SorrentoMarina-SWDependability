package theboys.sorrentomarina.benchmarks;

import java.util.concurrent.TimeUnit;

import org.apache.commons.codec.digest.DigestUtils;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;
import theboys.sorrentomarina.managers.managersUtils.PasswordHasher;

/**
 * Password hashing done at every login, registration and credential change.
 * The application used SHA-1 and now uses bcrypt; SHA-256 is another fast hash for comparison.
 */
@Warmup(iterations = 3, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@Fork(2)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Benchmark)
public class PasswordHashBenchmark {

  @Param({"password1", "una-password-molto-piu-lunga-di-quaranta-caratteri"})
  private String password;

  @Benchmark
  public String sha1() {
    return DigestUtils.sha1Hex(password);
  }

  @Benchmark
  public String sha256() {
    return DigestUtils.sha256Hex(password);
  }

  @Benchmark
  public String bcrypt() {
    return PasswordHasher.hash(password);
  }
}
