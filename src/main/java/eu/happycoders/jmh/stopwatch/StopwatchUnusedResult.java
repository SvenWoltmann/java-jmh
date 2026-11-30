package eu.happycoders.jmh.stopwatch;

/** Like {@link StopwatchRounds}, but nobody uses the strings the loop creates. */
public class StopwatchUnusedResult {

  private static final int ROUNDS = 10;
  private static final int CALLS = 1_000_000;

  void main() {
    for (int round = 1; round <= ROUNDS; round++) {
      long start = System.nanoTime();
      for (int i = 0; i < CALLS; i++) {
        Integer.toString(i);
      }
      long time = System.nanoTime() - start;

      System.out.printf("Round %2d: %5.1f ns per call%n", round, (double) time / CALLS);
    }
  }
}
