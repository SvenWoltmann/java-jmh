package eu.happycoders.jmh.stopwatch;

/** Times a million calls of {@code Math.log()} per round and adds up the results. */
public class StopwatchLogarithm {

  private static final int ROUNDS = 10;
  private static final int CALLS = 1_000_000;

  void main() {
    for (int round = 1; round <= ROUNDS; round++) {
      double checksum = 0;

      long start = System.nanoTime();
      for (int i = 1; i <= CALLS; i++) {
        checksum += Math.log(i);
      }
      long time = System.nanoTime() - start;

      System.out.printf(
          "Round %2d: %5.2f ns per call (checksum: %.1f)%n",
          round, (double) time / CALLS, checksum);
    }
  }
}
