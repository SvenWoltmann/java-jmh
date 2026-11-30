package eu.happycoders.jmh;

import java.util.Arrays;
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

/**
 * Test data that is tidier than real data: the same number in every call against 1,024 random ones,
 * and sorted against shuffled input for a loop with a branch.
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Fork(3)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
@State(Scope.Benchmark)
public class TestDataBenchmark {

  private static final int SIZE = 1_024;

  private int number = 1_234_567;
  private int[] randomNumbers;
  private int index;

  private int[] shuffled;
  private int[] sorted;

  @Setup
  public void setup() {
    randomNumbers = new Random(42).ints(SIZE).toArray();

    shuffled = new Random(42).ints(SIZE, 0, 256).toArray();
    sorted = shuffled.clone();
    Arrays.sort(sorted);
  }

  @Benchmark
  public String sameNumber() {
    return Integer.toString(number);
  }

  @Benchmark
  public String randomNumbers() {
    return Integer.toString(randomNumbers[index++ & (SIZE - 1)]);
  }

  @Benchmark
  @OperationsPerInvocation(SIZE)
  public int countLargeInSorted() {
    return countLarge(sorted);
  }

  @Benchmark
  @OperationsPerInvocation(SIZE)
  public int countLargeInShuffled() {
    return countLarge(shuffled);
  }

  private int countLarge(int[] values) {
    int count = 0;
    for (int value : values) {
      if (value >= 128) {
        count += Integer.toString(value).length();
      }
    }
    return count;
  }
}
