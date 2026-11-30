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

/**
 * A result that is dropped, returned, or handed to a {@code Blackhole}: for a logarithm, which the
 * JIT compiler removes completely when nobody uses it, and for the conversion to a string, of which
 * it removes only a part.
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Fork(3)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
@State(Scope.Benchmark)
public class DeadCodeBenchmark {

  private int number = 1_234_567;

  @Benchmark
  public void logDropped() {
    Math.log(number);
  }

  @Benchmark
  public double logReturned() {
    return Math.log(number);
  }

  @Benchmark
  public void logConsumed(Blackhole blackhole) {
    blackhole.consume(Math.log(number));
  }

  @Benchmark
  public void intToStringDropped() {
    Integer.toString(number);
  }

  @Benchmark
  public String intToStringReturned() {
    return Integer.toString(number);
  }

  @Benchmark
  public void intToStringConsumed(Blackhole blackhole) {
    blackhole.consume(Integer.toString(number));
  }
}
