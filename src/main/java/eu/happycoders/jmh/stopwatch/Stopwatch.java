package eu.happycoders.jmh.stopwatch;

/** Times a million calls of {@code Integer.toString()} with {@code System.nanoTime()}. */
public class Stopwatch {

  private static final int CALLS = 1_000_000;

  void main() {
    long checksum = 0;

    long start = System.nanoTime();
    for (int i = 0; i < CALLS; i++) {
      checksum += Integer.toString(i).length();
    }
    long time = System.nanoTime() - start;

    System.out.printf("%.1f ns per call (checksum: %d)%n", (double) time / CALLS, checksum);
  }
}
