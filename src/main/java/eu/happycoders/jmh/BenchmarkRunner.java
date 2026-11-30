package eu.happycoders.jmh;

import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

/** Starts the first benchmark of the article from a main() method, for example in the IDE. */
public class BenchmarkRunner {

  void main() throws RunnerException {
    String benchmark = IntToStringBenchmark.class.getName();
    Options options = new OptionsBuilder().include(benchmark).forks(1).build();
    new Runner(options).run();
  }
}
