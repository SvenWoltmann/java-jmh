package eu.happycoders.jmh;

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
import org.openjdk.jmh.infra.Blackhole;

/** The same conversion with its result dropped, returned, and handed to a {@code Blackhole}. */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Fork(3)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
@State(Scope.Benchmark)
public class DeadCodeBenchmark {

  private int number = 1_234_567;

  @Benchmark
  public void resultDropped() {
    Integer.toString(number);
  }

  @Benchmark
  public String resultReturned() {
    return Integer.toString(number);
  }

  @Benchmark
  public void resultConsumed(Blackhole blackhole) {
    blackhole.consume(Integer.toString(number));
  }
}
