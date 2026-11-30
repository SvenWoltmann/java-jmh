package eu.happycoders.jmh.stopwatch;

/** Repeats the measurement of {@link Stopwatch} thirty times in the same JVM. */
public class StopwatchRounds {

  private static final int ROUNDS = 30;
  private static final int CALLS = 1_000_000;

  void main() {
    for (int round = 1; round <= ROUNDS; round++) {
      long checksum = 0;

      long start = System.nanoTime();
      for (int i = 0; i < CALLS; i++) {
        checksum += Integer.toString(i).length();
      }
      long time = System.nanoTime() - start;

      System.out.printf(
          "Round %2d: %5.1f ns per call (checksum: %d)%n", round, (double) time / CALLS, checksum);
    }
  }
}
