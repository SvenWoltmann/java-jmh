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

/**
 * The same input as a literal, from a final field, and from a non-final field: for parsing a
 * string, which the JIT compiler carries out completely at compile time, and for the conversion to
 * a string.
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Fork(3)
@Warmup(iterations = 3, time = 1)
@Measurement(iterations = 5, time = 1)
@State(Scope.Benchmark)
public class ConstantFoldingBenchmark {

  private final String finalText = "1234567";
  private String text = "1234567";

  private final int finalNumber = 1_234_567;
  private int number = 1_234_567;

  @Benchmark
  public int parseIntOfLiteral() {
    return Integer.parseInt("1234567");
  }

  @Benchmark
  public int parseIntOfFinalField() {
    return Integer.parseInt(finalText);
  }

  @Benchmark
  public int parseIntOfField() {
    return Integer.parseInt(text);
  }

  @Benchmark
  public String intToStringOfLiteral() {
    return Integer.toString(1_234_567);
  }

  @Benchmark
  public String intToStringOfFinalField() {
    return Integer.toString(finalNumber);
  }

  @Benchmark
  public String intToStringOfField() {
    return Integer.toString(number);
  }
}
