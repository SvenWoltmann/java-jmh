# JMH: Benchmarking Java Code

The benchmarks and stopwatch programs of the HappyCoders.eu article on the Java Microbenchmark Harness (JMH). The article is in preparation; the links follow with its publication.

The project is set up the way the JMH Maven archetype generates it, with the one addition JDK 23 and newer need: the annotation processor `jmh-generator-annprocess` is named in the `annotationProcessorPaths` of the compiler plugin.

## Running the benchmarks

The sources need Java 25 or newer. Build the benchmark JAR:

```
mvn clean package
```

List the benchmarks, then run one of them – the argument is a regular expression matched against package, class and method name:

```
java -jar target/benchmarks.jar -l
java -jar target/benchmarks.jar 'eu\.happycoders\.jmh\.IntToStringBenchmark'
```

`IntToStringBenchmark` runs with the JMH defaults and takes 8 minutes and 20 seconds; the other benchmarks set shorter runs in their annotations.

## Benchmarks

All in the package `eu.happycoders.jmh`:

* `IntToStringBenchmark` – the first benchmark: `Integer.toString()` in one method, everything else left to the JMH defaults
* `BaselineBenchmark` – an empty method and one that returns its input: what a call through the harness costs
* `DeadCodeBenchmark` – the conversion with its result dropped, returned, and handed to a `Blackhole`
* `ConstantFoldingBenchmark` – a constant as input against a non-final field
* `LoopBenchmark` – one conversion per call against a loop in the benchmark method with `@OperationsPerInvocation`
* `TestDataBenchmark` – the same number in every call against random numbers; sorted against shuffled input for a loop with a branch
* `BatchSizeBenchmark` – appending to an `ArrayList` for one second per iteration against `SingleShotTime` with a batch size of 10,000

## Stopwatch programs

The package `eu.happycoders.jmh.stopwatch` holds what the article measures without JMH, with `System.nanoTime()`:

* `Stopwatch` – a million conversions, timed once
* `StopwatchRounds` – the same measurement ten times in one JVM
* `StopwatchUnusedResult` – the loop without anybody using its result
* `StopwatchTwoCandidates` – two ways to convert, one after the other; with the argument `reverse` in the opposite order

Run them after `mvn compile`, for example:

```
java -cp target/classes eu.happycoders.jmh.stopwatch.Stopwatch
```
