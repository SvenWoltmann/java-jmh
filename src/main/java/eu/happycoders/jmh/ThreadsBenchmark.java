package eu.happycoders.jmh;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Threads;
import org.openjdk.jmh.annotations.Warmup;

/**
 * Four threads increment a counter: either one counter they all share, or one counter per thread.
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Fork(3)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
@Threads(4)
public class ThreadsBenchmark {

  @State(Scope.Benchmark)
  public static class SharedCounter {
    final AtomicLong value = new AtomicLong();
  }

  @State(Scope.Thread)
  public static class OwnCounter {
    final AtomicLong value = new AtomicLong();
  }

  @Benchmark
  public long incrementShared(SharedCounter counter) {
    return counter.value.incrementAndGet();
  }

  @Benchmark
  public long incrementOwn(OwnCounter counter) {
    return counter.value.incrementAndGet();
  }
}
