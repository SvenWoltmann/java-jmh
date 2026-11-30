package eu.happycoders.jmh.stopwatch;

import java.util.Map;
import java.util.TreeMap;

/**
 * Calls {@code System.nanoTime()} until its value changes, ten million times, and counts how often
 * each step size occurs.
 */
public class ClockResolution {

  private static final int SAMPLES = 10_000_000;

  void main() {
    Map<Long, Integer> stepCounts = new TreeMap<>();

    for (int i = 0; i < SAMPLES; i++) {
      long before = System.nanoTime();
      long after;
      do {
        after = System.nanoTime();
      } while (after == before);
      stepCounts.merge(after - before, 1, Integer::sum);
    }

    stepCounts.entrySet().stream()
        .limit(6)
        .forEach(entry -> System.out.printf("%4d ns: %,d%n", entry.getKey(), entry.getValue()));
  }
}
