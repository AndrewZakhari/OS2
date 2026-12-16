# OS2 Project #6 — Plagiarism Checker

> Skeleton documentation. OWNER: Andrew (fill in the TODOs; see `DEVELOPERS.md` §3b).

## Project description

A Java/Swing desktop application that detects possibly copied code submissions. Given a directory
whose subdirectories are team submissions, it combines each team's `.java` files, normalizes them,
compares every pair of submissions using 3-gram Jaccard similarity, and shows the results live in
a GUI. Pairs at or above a configurable threshold are marked suspicious.

## How to build / run

```bash
mvn verify       # build + tests + JaCoCo coverage report
mvn exec:java    # launch the Swing GUI
```

Configuration lives in `src/main/resources/application.properties` (directory, threshold, thread
count, optional step delay). Two test datasets are provided:

- `src/test/resources/testdata/submissions/` — 10 small submissions (45 pairs) for quick tests.
- `src/test/resources/testdata/large/submissions/` — 156 submissions / 12,090 pairs with renamed,
  commented and reordered copies, for seeing the thread-count difference. See
  `src/test/resources/testdata/large/README.md`.

Run `benchmark.bat` (Windows) or `benchmark.sh` (Linux/macOS) to time the same workload with
1, 2, 4, 8 and 16 threads.

## What we actually did

**Andrew (implemented):** the foundation and the two-phase concurrency engine.

- `AppConfig` reads `application.properties` from the classpath, validates the threshold
  (`[0,100]`), thread count (`[0,#cores]`, where 0 resolves to `availableProcessors()`), the
  directory and the optional step delay. `JavaKeywords` provides the keyword set used by Phase 1.
- `Main` validates the config and shows the Swing window on the EDT.
- `PairGenerator` emits every unordered pair once — N×(N−1)/2 pairs.
- `PairQueue` is a lock-free `ConcurrentLinkedQueue` guarded by an `AtomicBoolean` that forbids
  additions after the producer closes it; workers drain it with `poll()`, so no pair can be
  delivered twice.
- `SimilarityMatrix` uses a `ReentrantReadWriteLock` and returns deep-copy snapshots;
  `SuspiciousPairRegistry` uses `CopyOnWriteArrayList` and sorts snapshots descending;
  `WorkerStatusTracker` uses `ConcurrentHashMap` for live per-thread activity.
- `PlagiarismCheckService` creates a fixed pool, submits Phase 1 preparation tasks and waits on a
  `CountDownLatch` **before** starting Phase 2 workers — the hard phase barrier from the PDF.
  It then fills and closes the pair queue, starts one `ComparisonWorker` per thread, waits for a
  second latch, builds `CheckReport`, and always shuts the pool down in `finally`.
- `ComparisonWorker` writes both symmetric matrix cells, records suspicious pairs, updates status
  and forwards every `ProgressListener` event; it counts its latch down in `finally` even on error.
- Tests cover config validation, pair generation, queue draining under 4 consumers, concurrent
  matrix writes, suspicious sorting, worker status, worker error handling, and an end-to-end
  service test that asserts the phase barrier (no pair compared before `onPreparationFinished`).

**Still to be integrated:** Ameer's preparation pipeline, Sama's similarity algorithm, and the GUI
components owned by Nada and Nouran are intentionally left as `TODO` stubs for their owners.
No deviations from the PDF specification.

Setup and run instructions are in `TUTORIAL.md`; the team Git workflow is in `GIT.md`.

## Team members and roles

| Member | Role |
|--------|------|
| Ameer | Submission discovery + Phase 1 preparation (comment/space removal, identifier normalization, tokenization) |
| Sama | Phase 2 similarity algorithm (3-gram generation, Jaccard percentage, threshold decision) |
| Andrew | Concurrency & orchestration (pair queue, protected shared state, worker threads, phase barrier, service); **plus** build setup, config, constants, exceptions, entry point, test data, documentation |
| Nada | Shared Swing GUI: window shell (`MainFrame`), controller (`GuiController`), colored matrix grid, progress/elapsed time |
| Nouran | Shared Swing GUI only: input controls (`InputPanel`), suspicious-pairs table, thread-status table |

The GUI is co-owned: Nada assembles and drives the window; Nouran implements the three input/table
components that Nada's controller calls through the shared signatures in `ARCHITECTURE.md` §5.

## Code documentation

Public types and methods are documented with Javadoc. See `ARCHITECTURE.md` for the design and
`DEVELOPERS.md` for the per-developer work breakdown.

## Interpreting results

- Similarity = `|3grams(A) ∩ 3grams(B)| / |3grams(A) ∪ 3grams(B)| × 100%`.
- A pair is **suspicious** when similarity `>=` threshold (default 70%).
- The matrix cell for a pair is colored as soon as that pair is compared (Andrew emits the value
  through `ProgressListener.onPairCompared`); suspicious pairs also appear in the sorted table.
  Andrew writes both `(i,j)` and `(j,i)` so the grid stays symmetric. Exact colors will be chosen
  by Nada (matrix/progress panels) and Nouran (table panels) when their GUI work is integrated.
