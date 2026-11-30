package eu.happycoders.jmh;

import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

/**
 * Calls {@code toString()} on the elements of an array that holds the same 1,024 numbers as {@code
 * Integer}, as {@code Long}, as {@code Short}, and as a random mix of the three types.
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Fork(3)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
@State(Scope.Benchmark)
public class SingleTypeBenchmark {

  private static final int SIZE = 1_024;

  private Object[] integers;
  private Object[] longs;
  private Object[] shorts;
  private Object[] mixed;
  private int index;

  @Setup
  public void setup() {
    int[] numbers = new Random(42).ints(SIZE, 1_000, 10_000).toArray();
    Random typeSelector = new Random(43);

    integers = new Object[SIZE];
    longs = new Object[SIZE];
    shorts = new Object[SIZE];
    mixed = new Object[SIZE];

    for (int i = 0; i < SIZE; i++) {
      integers[i] = numbers[i];
      longs[i] = (long) numbers[i];
      shorts[i] = (short) numbers[i];
      mixed[i] =
          switch (typeSelector.nextInt(3)) {
            case 0 -> integers[i];
            case 1 -> longs[i];
            default -> shorts[i];
          };
    }
  }

  @Benchmark
  public String onlyIntegers() {
    return integers[index++ & (SIZE - 1)].toString();
  }

  @Benchmark
  public String onlyLongs() {
    return longs[index++ & (SIZE - 1)].toString();
  }

  @Benchmark
  public String onlyShorts() {
    return shorts[index++ & (SIZE - 1)].toString();
  }

  @Benchmark
  public String mixedTypes() {
    return mixed[index++ & (SIZE - 1)].toString();
  }
}
