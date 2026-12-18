package theboys.sorrentomarina.benchmarks;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

/**
 * First benchmark from the Lab 6 guide: adding one element to a new list.
 * The list is returned so that the JIT cannot remove the work as dead code.
 */
@Warmup(iterations = 3, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 5, time = 2, timeUnit = TimeUnit.SECONDS)
@Fork(1)
@BenchmarkMode(Mode.Throughput)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
@State(Scope.Benchmark)
public class MyFirstBenchmark {

  @Benchmark
  public List<String> arrayListAdd() {
    List<String> list = new ArrayList<>();
    list.add("test");
    return list;
  }

  @Benchmark
  public List<String> linkedListAdd() {
    List<String> list = new LinkedList<>();
    list.add("test");
    return list;
  }
}
