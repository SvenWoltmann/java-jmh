package eu.happycoders.jmh;

import java.util.Arrays;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;
import org.openjdk.jmh.infra.Blackhole;

/**
 * A loop with a branch over the same numbers, once sorted and once shuffled, for an array of a
 * thousand and one of a million elements. The score is the time for the whole array.
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Fork(3)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
@State(Scope.Benchmark)
public class SortedDataBenchmark {

  @Param({"1024", "1048576"})
  private int size;

  private int[] sorted;
  private int[] shuffled;

  @Setup
  public void setup() {
    shuffled = new Random(42).ints(size, 0, 256).toArray();
    sorted = shuffled.clone();
    Arrays.sort(sorted);
  }

  @Benchmark
  public void sorted(Blackhole blackhole) {
    consumeLargeValues(sorted, blackhole);
  }

  @Benchmark
  public void shuffled(Blackhole blackhole) {
    consumeLargeValues(shuffled, blackhole);
  }

  private void consumeLargeValues(int[] values, Blackhole blackhole) {
    for (int value : values) {
      if (value >= 128) {
        blackhole.consume(value);
      }
    }
  }
}
