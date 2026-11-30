package eu.happycoders.jmh;

import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OperationsPerInvocation;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;
import org.openjdk.jmh.infra.Blackhole;

/**
 * Converts 1,024 random numbers: one per call of the benchmark method, and all of them in a loop
 * inside the benchmark method.
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Fork(3)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
@State(Scope.Benchmark)
public class LoopBenchmark {

  private static final int SIZE = 1_024;

  private int[] numbers;
  private int index;

  @Setup
  public void setup() {
    numbers = new Random(42).ints(SIZE).toArray();
  }

  @Benchmark
  public String oneNumberPerCall() {
    return Integer.toString(numbers[index++ & (SIZE - 1)]);
  }

  @Benchmark
  @OperationsPerInvocation(SIZE)
  public void allNumbersInALoop(Blackhole blackhole) {
    for (int number : numbers) {
      blackhole.consume(Integer.toString(number));
    }
  }
}
