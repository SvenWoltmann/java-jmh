package eu.happycoders.jmh;

import java.util.ArrayList;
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
import org.openjdk.jmh.annotations.Warmup;

/**
 * Appends to an {@code ArrayList} that starts empty in every iteration: for one second, however
 * many elements that makes, and in batches of exactly 10,000 elements.
 */
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Fork(
    value = 3,
    jvmArgsAppend = {"-Xms12g", "-Xmx12g"})
@State(Scope.Thread)
public class BatchSizeBenchmark {

  private static final int BATCH_SIZE = 10_000;

  private List<Integer> list;

  @Setup(Level.Iteration)
  public void setup() {
    list = new ArrayList<>();
  }

  @Benchmark
  @BenchmarkMode(Mode.AverageTime)
  @Warmup(iterations = 3, time = 1)
  @Measurement(iterations = 5, time = 1)
  public boolean addForOneSecond() {
    return list.add(42);
  }

  @Benchmark
  @BenchmarkMode(Mode.SingleShotTime)
  @Warmup(iterations = 100, batchSize = BATCH_SIZE)
  @Measurement(iterations = 50, batchSize = BATCH_SIZE)
  public boolean addInBatches() {
    return list.add(42);
  }
}
