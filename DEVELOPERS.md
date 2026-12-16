# DEVELOPERS.md — Exact Work Assignment

Team: **Ameer, Sama, Andrew, Nada, Nouran** (5 members).
Project: **OS2 Project #6 — Plagiarism Checker** (see `OS2 Projects.pdf` and `ARCHITECTURE.md`).

This document tells each developer **exactly** what to do. Every Java file already contains a
`// OWNER: <Name>` marker and `TODO(<Name>): ...` stubs. Implement **only** your own TODOs.
Do not write logic for anyone else's files.

---

## 0. Recommended implementation order (dependency chain)

```
Andrew, pass 1 (foundation: pom.xml/config/util/exceptions/Main/test data/docs)
   ↓
Ameer (models + Phase 1 preparation)   ─┐
Sama  (Phase 2 comparison algorithm)    ├─ can work in parallel once foundation exists
Nouran (GUI share: inputs/tables)      ─┤
   ↓
Andrew, pass 2 (concurrency + orchestration)
   ↓
Nada  (GUI share: shell/controller/matrix/progress + wiring in Main)
```

Work can start in parallel because all cross-feature signatures are already fixed in
`ARCHITECTURE.md` §5. Andrew owns both ends of the chain: implement the foundation (§3b) first so the
others can compile, then come back to orchestration (§3). Only the final wiring in `Main`
(Andrew) and `GuiController` (Nada) needs everyone to be done.

**GUI is co-owned by Nada and Nouran.** Nouran implements `InputPanel`, `SuspiciousPairsPanel`
and `ThreadStatusPanel`; Nada implements `MainFrame`, `GuiController`, `SimilarityMatrixPanel`
and `ProgressPanel`. They may review each other's interfaces but must never write code in each
other's files. Nada's controller calls Nouran's already-frozen public methods — agree on them
before starting (they are listed in `ARCHITECTURE.md` §5).

---

## 1. Ameer — Submissions & Phase 1 Preparation

**Owns:**
- `src/main/java/edu/os2/plagiarismchecker/model/Submission.java`
- `src/main/java/edu/os2/plagiarismchecker/model/PreparedSubmission.java`
- `src/main/java/edu/os2/plagiarismchecker/preparation/SubmissionLoader.java`
- `src/main/java/edu/os2/plagiarismchecker/preparation/SourceNormalizer.java`
- `src/main/java/edu/os2/plagiarismchecker/preparation/IdentifierReplacer.java`
- `src/main/java/edu/os2/plagiarismchecker/preparation/Tokenizer.java`
- `src/main/java/edu/os2/plagiarismchecker/preparation/SubmissionPreparer.java`
- Tests: `src/test/java/edu/os2/plagiarismchecker/preparation/SourceNormalizerTest.java`,
  `TokenizerTest.java`, `IdentifierReplacerTest.java`

**Do exactly this:**
1. `SubmissionLoader.load(rootDirectory)` — list subdirectories of the given directory; each
   subdirectory is one team. Collect all `.java` files in it (recursively), concatenate their
   contents into one raw source string, and build a `Submission(name, dir, files, rawSource)`.
   Validate that the directory exists and is readable; throw `SubmissionReadException` otherwise.
2. `SourceNormalizer.normalize(rawSource)` — remove `//` and `/* */` comments, drop blank lines,
   and collapse runs of whitespace to a single space. Be careful not to strip `//` or `/*`
   inside string literals — handle that explicitly.
3. `IdentifierReplacer.replaceIdentifiers(normalizedSource)` — walk the source and replace every
   identifier that is **not** in `JavaKeywords.KEYWORDS` with the literal `ID`. Do not touch
   numbers, string literals or symbols; do not replace keywords such as `class`, `public`, `int`,
   `for`, `return`, `true`, `null`.
4. `Tokenizer.tokenize(source)` — split into a `List<String>` of words, numbers and symbols
   (e.g. `{`, `}`, `;`, `=`, `(`, `)`, `.`). Keep the order; this order is what makes 3-grams work.
5. `SubmissionPreparer.prepare(submission)` — chain the three steps above and return
   `new PreparedSubmission(submission.name(), tokens)`.
6. Un-`@Disabled` your three test classes and add real cases: a source with line+block comments,
   a string containing `//`, renamed variables producing identical token streams, and symbol
   tokenization. Keep coverage >= 85%.

**Acceptance:** two submissions that differ only in comments/whitespace/variable names produce
**identical** token lists. Report `onSubmissionPrepared` updates through the listener when called
from the service (Andrew wires this).

---

## 2. Sama — Phase 2 Similarity Algorithm

**Owns:**
- `src/main/java/edu/os2/plagiarismchecker/model/Ngram.java`
- `src/main/java/edu/os2/plagiarismchecker/model/SimilarityResult.java`
- `src/main/java/edu/os2/plagiarismchecker/comparison/NgramGenerator.java`
- `src/main/java/edu/os2/plagiarismchecker/comparison/SimilarityCalculator.java`
- `src/main/java/edu/os2/plagiarismchecker/comparison/PairComparator.java`
- Tests: `comparison/NgramGeneratorTest.java`, `comparison/SimilarityCalculatorTest.java`

**Do exactly this:**
1. `Ngram.of(tokens, startIndex)` — build the 3-gram from tokens at `startIndex`,
   `startIndex+1`, `startIndex+2`.
2. `NgramGenerator.generate(submission)` — slide a window of size `Constants.NGRAM_SIZE` (3)
   over the token list and collect the **set** of `Ngram`s (duplicates collapse). A submission
   with fewer than 3 tokens yields an empty set.
3. `SimilarityCalculator.similarityPercent(left, right)` — compute
   `|left ∩ right| / |left ∪ right| * 100.0`. Return `0.0` when the union is empty (avoid
   division by zero).
4. `PairComparator.compare(pair, thresholdPercent)` — generate both n-gram sets once, compute
   the percentage, and build `SimilarityResult(leftIndex, rightIndex, percent,
   percent >= thresholdPercent)`.
5. Un-`@Disabled` your tests: identical submissions = 100%, disjoint = 0%, one known partial
   overlap = exact expected value, and threshold boundary (equal to threshold is suspicious).
   Keep coverage >= 85%.

**Acceptance:** the formula matches the PDF exactly and boundary behaviour is tested. No GUI or
threading code in your files — you are a pure, stateless algorithm layer.

---

## 3. Andrew — Concurrency, Shared State & Orchestration

**Owns:**
- `src/main/java/edu/os2/plagiarismchecker/model/SubmissionPair.java`
- `src/main/java/edu/os2/plagiarismchecker/model/WorkerStatus.java`
- `src/main/java/edu/os2/plagiarismchecker/model/CheckReport.java`
- `src/main/java/edu/os2/plagiarismchecker/orchestration/ProgressListener.java`
- `src/main/java/edu/os2/plagiarismchecker/orchestration/PairGenerator.java`
- `src/main/java/edu/os2/plagiarismchecker/orchestration/PlagiarismCheckService.java`
- `src/main/java/edu/os2/plagiarismchecker/concurrency/PairQueue.java`
- `src/main/java/edu/os2/plagiarismchecker/concurrency/SimilarityMatrix.java`
- `src/main/java/edu/os2/plagiarismchecker/concurrency/SuspiciousPairRegistry.java`
- `src/main/java/edu/os2/plagiarismchecker/concurrency/WorkerStatusTracker.java`
- `src/main/java/edu/os2/plagiarismchecker/concurrency/ComparisonWorker.java`
- Tests: `orchestration/PairGeneratorTest.java`, `concurrency/PairQueueTest.java`,
  `concurrency/SimilarityMatrixTest.java`

**Do exactly this:**
1. `PairGenerator.generate(submissions)` — emit every unordered pair once (`i < j`) as
   `SubmissionPair(left, right, i, j)`. `pairCount(n)` returns `n*(n-1)/2`.
2. `PairQueue` — thread-safe producer/consumer structure. `addAll` before workers start,
   `closeForSubmissions()` after filling, `pollNext()` returns `Optional.empty()` only when
   closed **and** empty, `remaining()` reports size. Use the provided concurrent queue and
   `AtomicBoolean`, or explicit synchronization — document your choice.
3. `SimilarityMatrix` — N×N storage guarded by the provided `ReadWriteLock`; `set/get` must be
   safe under concurrent workers; `snapshot()` returns a deep copy for the GUI.
4. `SuspiciousPairRegistry` — record only results with `suspicious() == true`; keep a sorted
   snapshot (descending similarity) for the GUI table.
5. `WorkerStatusTracker` — one entry per worker; `update()` and `snapshot()` must be thread-safe.
6. `ComparisonWorker.run()` — loop: update status (`"Comparing <A> vs <B>"`), poll a pair,
   compare with Sama's `PairComparator`, write matrix + suspicious registry, notify
   `listener.onPairCompared(...)`, then go idle. Always `countDown()` the done latch in `finally`.
7. `PlagiarismCheckService.run(listener)` — the heart of the OS assignment:
   - create fixed pool with `config.threadCount()` threads;
   - **Phase 1**: submit preparation tasks (one per submission or chunks), wait with a
     `CountDownLatch` for **all** to finish before proceeding; emit discovery/preparation events;
   - **Phase 2**: generate pairs, fill and close the queue, start workers, wait for all;
   - measure elapsed time with `System.nanoTime()`, build and return `CheckReport`, notify
     `onFinished`; route any exception to `onError(phase, cause)`;
   - shut the executor down in `finally`. Never run service code on the EDT.
8. Un-`@Disabled` your tests: pair count for N=0,1,2,10; queue thread safety under multiple
   consumers; concurrent matrix writes/read snapshot. Keep coverage >= 85%.

**Acceptance:** no comparison starts before all submissions are prepared; no lost or duplicated
pairs; all shared state protected; GUI receives every progress event.

---

## 3b. Andrew — Foundation (build, config, entry point, test data, docs)

> This is Nouran's former non-GUI work, now owned by Andrew. Do it **first** — Ameer, Sama,
> Nada and Nouran all compile against `AppConfig`, the exceptions and `JavaKeywords`.

**Owns:**
- `pom.xml`, `.gitignore`
- `src/main/java/edu/os2/plagiarismchecker/Main.java`
- `src/main/java/edu/os2/plagiarismchecker/config/AppConfig.java`
- `src/main/java/edu/os2/plagiarismchecker/util/JavaKeywords.java`
- `src/main/java/edu/os2/plagiarismchecker/util/Constants.java`
- `src/main/java/edu/os2/plagiarismchecker/exception/PlagiarismCheckerException.java`,
  `SubmissionReadException.java`, `InvalidConfigurationException.java`
- `src/main/resources/application.properties`
- `README.md`
- `src/test/resources/testdata/submissions/**` (10+ submissions)
- Test: `src/test/java/edu/os2/plagiarismchecker/config/AppConfigTest.java`

**Do exactly this:**
1. Keep `pom.xml` on Java 21 (`maven.compiler.release=21`), JUnit 5, SureFire, JaCoCo.
2. `AppConfig.load()` — read `application.properties` from the classpath (and/or accept CLI
   args), validate threshold in `[0,100]` and thread count in `[1, #cores]` (blank → available
   processors), and throw `InvalidConfigurationException` for bad values. Getters are provided.
3. `JavaKeywords.KEYWORDS` is already populated with Java reserved words + literals — keep it
   as the single source of truth for Ameer's identifier replacement. Implement the `isKeyword`
   helper stub.
4. Complete the exception hierarchy constructors/messages; keep them checked exceptions where
   the signatures demand it.
5. `Main.main` — load config, construct `MainFrame` + `GuiController` on the EDT
   (`SwingUtilities.invokeLater`), show the frame. Keep wiring minimal; Nada owns the window
   shell/controller, Nouran owns the input/table panels.
6. `application.properties` — keep all tunable values here (directory, threshold, thread count,
   optional step delay). No magic numbers in Java code.
7. **Test directory**: `src/test/resources/testdata/submissions/` already contains 10 team
   folders. Verify/extend it so it includes copied submissions that were modified by renaming
   variables, reordering methods and adding comments (the PDF explicitly requires this), plus
   at least one clearly original/unrelated submission. Add a short `README` inside explaining
   which teams are copies of which.
8. `README.md` — fill in project description, how to build/run, what each member did (including
   the GUI split between Nada and Nouran), and how to interpret results (the PDF requires
   organized documentation including team roles).
9. Un-`@Disabled` `AppConfigTest` with valid/invalid config cases.

**Acceptance:** `mvn verify` is green; `mvn exec:java` (or IDE run of `Main`) opens the GUI with
the co-owned panels live; the test directory has >= 10 submissions with real modified copies.

---

## 4. Nada — Shared GUI: window shell, controller, matrix & progress

> The GUI is **co-owned** with Nouran. Nouran writes `InputPanel`, `SuspiciousPairsPanel` and
> `ThreadStatusPanel` (see §5); you write the four files below and integrate his three panels.
> Do not implement his files, and do not change the signatures listed in `ARCHITECTURE.md` §5.

**Owns:**
- `src/main/java/edu/os2/plagiarismchecker/gui/MainFrame.java`
- `src/main/java/edu/os2/plagiarismchecker/gui/GuiController.java`
- `src/main/java/edu/os2/plagiarismchecker/gui/SimilarityMatrixPanel.java`
- `src/main/java/edu/os2/plagiarismchecker/gui/ProgressPanel.java`

**Do exactly this:**
1. `SimilarityMatrixPanel` — custom `JPanel` that renders the N×N matrix as a colored grid:
   uncompared cells neutral, compared cells shaded by percentage, suspicious cells highlighted.
   Color each cell as soon as its pair is compared. `setMatrix(double[][], List<String> names)`
   plus a per-cell update method if needed.
2. `ProgressPanel` — `JProgressBar` for `compared/total`, labels for phase, comparisons done and
   **total execution time** (`setProgress`, `setElapsedMillis`, `setPhase`).
3. `MainFrame` — assemble **all seven** panels into one readable window (`BorderLayout` center =
   your matrix, right = Nouran's suspicious pairs + thread status, south = your progress,
   north = Nouran's inputs). Use the provided getters (`inputPanel()`, `matrixPanel()`,
   `suspiciousPairsPanel()`, `progressPanel()`, `threadStatusPanel()`) — do not construct new ones.
4. `GuiController` — implement **all** `ProgressListener` methods; every override must marshal UI
   work with `SwingUtilities.invokeLater(...)`. `startCheck()` reads inputs through Nouran's
   `getDirectory()/getThreshold()/getThreadCount()`, builds config and all dependencies
   (Ameer/Sama/Andrew classes — Andrew also owns config), runs `PlagiarismCheckService.run(this)` on a background
   thread/`SwingWorker`, and disables Start via Nouran's `setRunning(true/false)`.
5. Drive Nouran's panels from the listener: `onPairCompared` → `suspiciousPairsPanel().setResults(...)`
   with a fresh sorted list when needed; `onWorkerStatusChanged` → `threadStatusPanel().setStatuses(...)`
   with a snapshot; `onError` → show a dialog. You may read/call these methods but must not edit
   their implementation.
6. **No GUI mutation from worker threads** — this is the most common source of lost marks.

**Acceptance:** all five GUI outputs update in real time while the checker runs; the window stays
responsive; results match the matrix/table/progress invariants; Nouran's three panels work
without you touching them.

---

## 5. Nouran — Shared GUI: input controls & table views

> You now own **only** the GUI share. Andrew took over your former foundation work (`pom.xml`,
> `config/*`, `util/*`, `exception/*`, `Main`, `application.properties`, test data and docs) —
> see §3b. You share the GUI with Nada: he writes `MainFrame`, `GuiController`,
> `SimilarityMatrixPanel` and `ProgressPanel` (§4); you write the three files below. Do not
> change the public method signatures he calls — they are listed in `ARCHITECTURE.md` §5.

**Owns:**
- `src/main/java/edu/os2/plagiarismchecker/gui/InputPanel.java`
- `src/main/java/edu/os2/plagiarismchecker/gui/SuspiciousPairsPanel.java`
- `src/main/java/edu/os2/plagiarismchecker/gui/ThreadStatusPanel.java`

**Do exactly this:**
1. **Do these early — Nada needs them:**
   - `InputPanel` — directory text field + **Browse** button (`JFileChooser` for directories),
     threshold spinner (0–100, default from config), thread-count spinner (1..available cores,
     default = all cores),
     and a **Start** button wired via `setStartAction(Runnable)`. Implement exactly
     `getDirectory()`, `getThreshold()`, `getThreadCount()`, `setStartAction(...)`, `setRunning(...)`.
   - `SuspiciousPairsPanel` — `JTable` with columns `Team A | Team B | Similarity %`, rows sorted
     descending by similarity, fed by `setResults(List<SimilarityResult>)`.
   - `ThreadStatusPanel` — table/list of `Thread 1: comparing Team 3 vs Team 7`, driven by
     `setStatuses(List<WorkerStatus>)`.
2. Keep all three components passive: they expose setters/getters only. Nada's controller owns
   EDT marshalling and decides when to call them; do not start threads or call the checker service.
3. Read defaults from Andrew's `AppConfig` (do not hardcode directory/threshold/thread count).
4. Use only the model records already provided (`SimilarityResult`, `WorkerStatus`) — do not edit
   them. Nada passes fresh snapshots to your setters.

**Acceptance:** Nada can assemble and drive your three panels without editing your files;
`mvn verify` is green; the panels display real-time values when Nada's controller calls them.

---

## 6. Integration checklist (whole team, at the end)

- [ ] All `TODO(<Name>)` markers are gone and owner comments remain (including both GUI owners).
- [ ] All `@Disabled` removed from tests; JaCoCo >= 85%; `mvn verify` green.
- [ ] GUI shows matrix coloring, sorted suspicious pairs, progress, per-thread activity and
      elapsed time — all updating live; Nada's controller drives Nouran's three panels through
      the frozen signatures, no one edited the other's GUI files.
- [ ] Verified with the 10+ modified-copy test directory that suspicious pairs are detected.
- [ ] README documents description, what was done, roles, and code docs (Javadoc).
- [ ] No copied code from other teams (course penalty applies).
