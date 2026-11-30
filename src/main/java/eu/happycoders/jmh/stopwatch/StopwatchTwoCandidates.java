package eu.happycoders.jmh.stopwatch;

import java.util.function.IntFunction;

/**
 * Times two ways to convert an {@code int} to a {@code String}, one after the other. Started with
 * the argument {@code reverse}, it measures them in the opposite order.
 */
public class StopwatchTwoCandidates {

  private static final int ROUNDS = 10;
  private static final int CALLS = 1_000_000;

  void main(String[] args) {
    if (args.length > 0 && args[0].equals("reverse")) {
      measure("String.valueOf(i)  ", i -> String.valueOf(i));
      measure("Integer.toString(i)", i -> Integer.toString(i));
    } else {
      measure("Integer.toString(i)", i -> Integer.toString(i));
      measure("String.valueOf(i)  ", i -> String.valueOf(i));
    }
  }

  private void measure(String name, IntFunction<String> conversion) {
    long checksum = 0;
    long time = 0;

    for (int round = 1; round <= ROUNDS; round++) {
      long start = System.nanoTime();
      for (int i = 0; i < CALLS; i++) {
        checksum += conversion.apply(i).length();
      }
      time = System.nanoTime() - start;
    }

    System.out.printf(
        "%s: %5.1f ns per call in round %d (checksum: %d)%n",
        name, (double) time / CALLS, ROUNDS, checksum);
  }
}
