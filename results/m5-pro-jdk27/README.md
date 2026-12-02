# Results: Apple M5 Pro, JDK 27

Measured on 2026-11-30 on a MacBook Pro with Apple M5 Pro (18 cores, 64 GB), macOS 27.2.1, on mains power, with OpenJDK 27 (build 27+35-2325) and JMH 1.37. `environment.txt` holds the details as the run recorded them.

Each JMH run has its log (`.txt`) and its result file (`.json`). The logs use the number format of the JVM's locale, here German; the files ending in `-en` are separate runs with `-Duser.language=en -Duser.country=US`, so their figures differ slightly from those of the German runs.

| File | Benchmark | Result |
|---|---|---|
| `1-stopwatch` | the programs of the `stopwatch` package | see below |
| `1-clock-resolution` | `ClockResolution` (stopwatch package) | steps of `System.nanoTime()`: 41 or 42 ns in 99.9 % of ten million samples |
| `2-first-benchmark` | `IntToStringBenchmark`, JMH defaults | 214,750,906 ± 1,175,686 ops/s (4.66 ns per call) |
| `3-baseline` | `BaselineBenchmark` | empty method 0.245 ns, returning the input 0.314 ns |
| `3-dead-code` | `DeadCodeBenchmark` | `Math.log()`: dropped 0.244 ns, returned 3.093 ns, consumed 3.097 ns; `Integer.toString()`: dropped 3.607 ns, returned 4.706 ns, consumed 4.633 ns |
| `3-dead-code-prof-gc` | `DeadCodeBenchmark.intToString*` with `-prof gc -f 1` | dropped 24 bytes per call, returned and consumed 48 bytes |
| `4-constant-folding` | `ConstantFoldingBenchmark`, run on 2026-12-02 | `parseInt`: literal 0.240 ns, final field 0.244 ns, non-final field 3.278 ns; `Integer.toString()`: literal 4.368 ns, final field 4.359 ns, non-final field 4.531 ns |
| `5-loop` | `LoopBenchmark` | one number per call 5.852 ns, loop in the method 5.615 ns per number |
| `6-sorted-data` | `SortedDataBenchmark` | 1,024 elements: sorted 176 ns, shuffled 262 ns; 1,048,576 elements: sorted 183,608 ns, shuffled 1,807,468 ns (each for the whole array) |
| `6-single-type` | `SingleTypeBenchmark` | only `Integer` 4.357 ns, only `Long` 4.288 ns, only `Short` 4.301 ns, mixed 6.344 ns |
| `6-benchmark-runner` | `BenchmarkRunner` (`main()` with `OptionsBuilder`, one fork) | 208,736,529 ± 5,480,719 ops/s |
| `7-prof-gc` | `IntToStringBenchmark` with `-prof gc -f 1` | 48 bytes per call (`gc.alloc.rate.norm`) |
| `8-batch-size` | `BatchSizeBenchmark` | one second per iteration 2.105 ns per call; batches of 10,000: 26,904 ns per batch |
| `8-batch-size-4g-heap` | `BatchSizeBenchmark.addForOneSecond` with `-f 1 -jvmArgsAppend "-Xms4g -Xmx4g"` | `OutOfMemoryError` in measurement iteration 2 |
| `13-threads` | `ThreadsBenchmark`, four threads, run on 2026-12-02 | `AtomicLong`: own 1.642 ns, shared 23.136 ns; `LongAdder`: own 4.387 ns, shared 4.476 ns |
| `13-read-write` | `ReadWriteBenchmark`, three readers and one writer | group 2.493 ns, `increment` 4.782 ns, `read` 1.730 ns |
| `9-fork-0` | `BaselineBenchmark.empty` with `-f 0` | the warnings JMH prints for a run without fork |
| `14-lprof` | `-lprof` | the profilers JMH 1.37 supports on macOS with JDK 27, and why the others do not run |
| `15-command-line-wins` | `BaselineBenchmark.empty` (annotated with `@Fork(3)`) with `-f 1` | `Fork: 1 of 1` – the option overrides the annotation |

## The stopwatch programs

* `Stopwatch`, three runs in fresh JVMs: 11.9, 9.3 and 9.0 ns per call.
* `StopwatchRounds`: from 9.5 ns in round 1 down to 3.3 ns in round 4, up to about 5.6 ns in rounds 10 to 16, then back to about 3.4 ns. The run with `-Xlog:gc` shows that the slow rounds lie between two young collections, right after the heap grew from 96 to 288 MB. With `-Xms4g -Xmx4g -XX:+AlwaysPreTouch` the rounds stay between 3.2 and 4.2 ns after the warm-up.
* `StopwatchLogarithm` against `StopwatchUnusedResult`: about 3.2 ns per call with the results added up, about 0.23 ns from round 4 on when nobody uses them.
* `StopwatchTwoCandidates`: the candidate measured first takes about 6 ns in its round 10, the one measured second about 3.8 ns – in both orders and in all three runs. Round 10 of the first candidate falls into the slow rounds of `StopwatchRounds`.

## What was tried and showed no difference on this machine

These variants ran once with 3 forks and 5 iterations of 1 second each; the code is no longer in the repository.

* The same number in every call against 1,024 random seven-digit numbers for `Integer.toString()`: 4.671 against 4.909 ns, of which 0.3 ns is the array access (0.538 ns against the baseline).
* A sorted against a shuffled array of 1,024 elements with a branch whose body the JIT compiler turns into branch-free code (adding up a value): 1.29 ns per element for both.
* `Math.log()` and a hand-written digit sum with a constant against a field as input: 3.09 against 3.14 ns, and 4.11 against 4.21 ns.
