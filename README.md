# JMH: Benchmarking Java Code

[![Build](https://github.com/SvenWoltmann/java-jmh/actions/workflows/build.yml/badge.svg)](https://github.com/SvenWoltmann/java-jmh/actions/workflows/build.yml)
[![Maintainability Rating](https://sonarcloud.io/api/project_badges/measure?project=SvenWoltmann_java-jmh&metric=sqale_rating)](https://sonarcloud.io/dashboard?id=SvenWoltmann_java-jmh)
[![Reliability Rating](https://sonarcloud.io/api/project_badges/measure?project=SvenWoltmann_java-jmh&metric=reliability_rating)](https://sonarcloud.io/dashboard?id=SvenWoltmann_java-jmh)
[![Security Rating](https://sonarcloud.io/api/project_badges/measure?project=SvenWoltmann_java-jmh&metric=security_rating)](https://sonarcloud.io/dashboard?id=SvenWoltmann_java-jmh)

The benchmarks and stopwatch programs of the HappyCoders.eu article “JMH (Java Microbenchmark Harness): Benchmark Code Correctly” ([English](https://www.happycoders.eu/java/java-jmh/), [German](https://www.happycoders.eu/de/java/java-jmh/)).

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
* `DeadCodeBenchmark` – a result that is dropped, returned, or handed to a `Blackhole`, for `Math.log()` and for `Integer.toString()`
* `ConstantFoldingBenchmark` – the same input as a literal, from a final field, and from a non-final field, for `Integer.parseInt()` and for `Integer.toString()`
* `LoopBenchmark` – one conversion per call against a loop in the benchmark method with `@OperationsPerInvocation`
* `SortedDataBenchmark` – a loop with a branch over sorted and over shuffled numbers, for a thousand and for a million elements
* `SingleTypeBenchmark` – `toString()` on an array that holds one type against an array that mixes three
* `ThreadsBenchmark` – four threads with `@Threads(4)` increment one shared counter (`Scope.Benchmark`) or one each (`Scope.Thread`), as an `AtomicLong` and as a `LongAdder`
* `ReadWriteBenchmark` – three threads read an `AtomicLong` while a fourth increments it, with `@Group` and `@GroupThreads`
* `BatchSizeBenchmark` – appending to an `ArrayList` for one second per iteration against `SingleShotTime` with a batch size of 10,000

`BenchmarkRunner` starts `IntToStringBenchmark` from a `main()` method with JMH's `OptionsBuilder`, the way to run a benchmark from the IDE.

## Stopwatch programs

The package `eu.happycoders.jmh.stopwatch` holds what the article measures without JMH, with `System.nanoTime()`:

* `ClockResolution` – the step size of `System.nanoTime()` on the machine it runs on
* `Stopwatch` – a million conversions, timed once
* `StopwatchRounds` – the same measurement thirty times in one JVM
* `StopwatchLogarithm` – a million logarithms per round, added up
* `StopwatchUnusedResult` – the same loop without anybody using the logarithms
* `StopwatchTwoCandidates` – two ways to convert, one after the other; with the argument `reverse` in the opposite order

Run them after `mvn compile`, for example:

```
java -cp target/classes eu.happycoders.jmh.stopwatch.Stopwatch
```

## Results

`results/m5-pro-jdk27/` holds the logs and JSON files of the runs the article quotes, measured on JDK 27 on an Apple M5 Pro, with a summary in its `README.md`.


<!-- happycoders-resources:start -->
<!-- Generated from happycoders-website-astro/data/github-readme by scripts/content/sync-github-readmes.mjs. Edit there, not here. -->

## <br>Additional Resources

### <br>Java Versions PDF Cheat Sheet

**Stay up-to-date** with the latest Java features with this **free** [PDF Cheat Sheet](https://www.happycoders.eu/java-versions/)!

[<img src="/img/java-versions-cheat-sheet-mockup.png" alt="Java Versions PDF Cheat Sheet Mockup" width="468">](https://www.happycoders.eu/java-versions/)

* Avoid lengthy research with this **concise overview of all Java versions from Java 10 to Java 27**.
* **Discover the innovative features** of each new Java version, summarized on a single page.
* **Impress your team** with your up-to-date knowledge of the latest Java version.

👉 [Download the free Java Versions PDF](https://www.happycoders.eu/java-versions/)<br>

_(Hier geht's zur deutschen Version &rarr; [Java-Versionen PDF](https://www.happycoders.eu/de/java-versionen/))_


### <br>The Big O Cheat Sheet

With this **free** [1-page PDF cheat sheet](https://www.happycoders.eu/big-o-cheat-sheet/), you'll always have the **7 most important complexity classes** at a glance.

[<img src="/img/big-o-cheat-sheet-mockup.png" alt="Big O PDF Cheat Sheet Mockup" width="304">](https://www.happycoders.eu/big-o-cheat-sheet/)

* **Always choose the most efficient data structures** and thus increase the performance of your applications.
* **Be prepared for technical interviews** and confidently present your algorithm knowledge.
* **Become a sought-after problem solver** and be known for systematically tackling complex problems.

👉 [Download the free Big O Cheat Sheet](https://www.happycoders.eu/big-o-cheat-sheet/)<br>

_(Hier geht's zur deutschen Version &rarr; [O-Notation Cheat Sheet](https://www.happycoders.eu/de/o-notation-cheat-sheet/))_


### <br>HappyCoders Newsletter
👉 Want to stay on top of modern Java?
Sign up for the [HappyCoders newsletter](https://www.happycoders.eu/newsletter/) – Modern Java: new versions & features, performance, and JVM insights – once a month.

_(Hier geht's zur deutschen Version &rarr; [HappyCoders-Newsletter deutsch](https://www.happycoders.eu/de/newsletter/))_


### <br>🇩🇪 An alle Java-Entwickler:innen, die durch fundierte Kenntnisse über Datenstrukturen besseren Code schreiben wollen

Trage dich jetzt unverbindlich auf die [Warteliste](https://www.happycoders.eu/de/mastering-data-structures-warteliste/) von „Mastering Data Structures in Java“ ein, und erhalte das beste Angebot!

[<img src="/img/mastering-data-structures-product-mockup.png" alt="Mastering Data Structures Mockup" width="640">](https://www.happycoders.eu/de/mastering-data-structures-warteliste/)

👉 [Zur Warteliste](https://www.happycoders.eu/de/mastering-data-structures-warteliste/)
<!-- happycoders-resources:end -->
