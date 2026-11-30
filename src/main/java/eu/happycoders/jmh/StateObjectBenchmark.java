package eu.happycoders.jmh;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;

/**
 * The input lives in a separate State class; JMH creates it and passes it to the benchmark method.
 */
public class StateObjectBenchmark {

  @State(Scope.Thread)
  public static class Input {
    int number = 1_234_567;
  }

  @Benchmark
  public String intToString(Input input) {
    return Integer.toString(input.number);
  }
}
