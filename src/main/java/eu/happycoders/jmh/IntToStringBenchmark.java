package eu.happycoders.jmh;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;

/** The first benchmark of the article: one method, everything else left to the JMH defaults. */
@State(Scope.Benchmark)
public class IntToStringBenchmark {

  private int number = 1_234_567;

  @Benchmark
  public String intToString() {
    return Integer.toString(number);
  }
}
