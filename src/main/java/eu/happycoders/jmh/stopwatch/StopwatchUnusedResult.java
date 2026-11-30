package eu.happycoders.jmh.stopwatch;

/** Like {@link StopwatchLogarithm}, but nobody uses the logarithms the loop calculates. */
public class StopwatchUnusedResult {

  private static final int ROUNDS = 10;
  private static final int CALLS = 1_000_000;

  void main() {
    for (int round = 1; round <= ROUNDS; round++) {
      long start = System.nanoTime();
      for (int i = 1; i <= CALLS; i++) {
        Math.log(i);
      }
      long time = System.nanoTime() - start;

      System.out.printf("Round %2d: %5.2f ns per call%n", round, (double) time / CALLS);
    }
  }
}
