# OS2 Project #6 — Plagiarism Checker: Architecture

This document records the requirements, package layout, shared interfaces and concurrency design
of the project. The authoritative specification is **`OS2 Projects.pdf`**, Project #6, together
with the general guidelines at the front of that file.

## 1. Requirements summary

The program detects similar (possibly copied) code submissions.

- **Input:** a directory whose subdirectories are team submissions; all `.java` files in one
  subdirectory are combined into one submission. Also a similarity threshold (e.g. 70%) and a
  worker-thread count (default: number of processors).
- **Preparation (Phase 1):** remove comments, blank lines and extra whitespace; replace every
  identifier that is not a Java keyword with `ID`, so renaming variables cannot hide copying;
  split the result into tokens (words, numbers and symbols).
- **Comparison (Phase 2):** for N submissions there are `N*(N-1)/2` pairs. Similarity uses the
  sets of every three consecutive tokens (3-grams):
  `Similarity(A,B) = |A ∩ B| / |A ∪ B| * 100%`. A pair is suspicious when similarity is at or
  above the threshold. Comparison must not start before all submissions are prepared.
- **Concurrency:** pairs are kept in a shared queue; each worker repeatedly takes the next pair.
  The queue, similarity matrix and suspicious-pair list are protected and shared. Workers report
  progress to the GUI.
- **GUI (real time):** directory/threshold/thread inputs; an N×N colored matrix whose cells are
  colored as pairs finish; a table of suspicious pairs sorted by similarity; a progress bar;
  the current activity of each thread; and total execution time.

## 2. Course constraints

- Java and a GUI are both mandatory; configuration must be externalized.
- The team is Ameer, Sama, Andrew, Nada and Nouran.
- Documentation must include the project description, what was done, member roles and Javadoc.
- Plagiarism (copying from other teams or external sources) is penalised.

## 3. Package layout

```
edu.os2.plagiarismchecker
├── Main                          entry point
├── config/AppConfig              externalized configuration
├── util/JavaKeywords, Constants  keyword set and constants
├── exception/*                   exception hierarchy
├── model/
│   ├── Submission, PreparedSubmission              Phase 1 values
│   ├── Ngram, SimilarityResult                     Phase 2 values
│   └── SubmissionPair, WorkerStatus, CheckReport   concurrency values
├── preparation/                  Phase 1
│   ├── SubmissionLoader, SourceNormalizer
│   └── IdentifierReplacer, Tokenizer, SubmissionPreparer
├── comparison/                   Phase 2 algorithm
│   └── NgramGenerator, SimilarityCalculator, PairComparator
├── concurrency/                  shared state and workers
│   ├── PairQueue, SimilarityMatrix, SuspiciousPairRegistry
│   └── WorkerStatusTracker, ComparisonWorker
├── orchestration/                coordination
│   └── PairGenerator, PlagiarismCheckService, ProgressListener
└── gui/                          Swing GUI
    ├── MainFrame, GuiController, SimilarityMatrixPanel, ProgressPanel
    └── InputPanel, SuspiciousPairsPanel, ThreadStatusPanel
```

Dependency direction (no cycles):
`config/util/exception -> model -> preparation -> comparison -> concurrency -> orchestration -> gui`

## 4. Member responsibilities

| Member | Area |
|---|---|
| Ameer | Submission discovery and Phase 1 preparation (`model/Submission`, `model/PreparedSubmission`, `preparation/*`) |
| Sama | Phase 2 similarity (`model/Ngram`, `model/SimilarityResult`, `comparison/*`) |
| Andrew | Concurrency, orchestration and foundation (`concurrency/*`, `orchestration/*`, config, exceptions, entry point, test data, documentation) |
| Nada | GUI shell, controller, matrix panel and progress panel |
| Nouran | GUI input panel, suspicious-pairs table and thread-status table |

The three GUI components owned by Nouran are passive: Nada's controller assembles them and calls
their public getters/setters.

## 5. Shared interfaces

```java
// Phase 1
List<Submission> SubmissionLoader.load(Path rootDirectory) throws PlagiarismCheckerException;
String SourceNormalizer.normalize(String rawSource);
String IdentifierReplacer.replaceIdentifiers(String normalizedSource);
List<String> Tokenizer.tokenize(String source);
PreparedSubmission SubmissionPreparer.prepare(Submission submission);

// Phase 2
Set<Ngram> NgramGenerator.generate(PreparedSubmission submission);
double SimilarityCalculator.similarityPercent(Set<Ngram> left, Set<Ngram> right);
SimilarityResult PairComparator.compare(SubmissionPair pair, double thresholdPercent);

// Orchestration
List<SubmissionPair> PairGenerator.generate(List<PreparedSubmission> submissions);
int PairGenerator.pairCount(int submissionCount);            // n*(n-1)/2
CheckReport PlagiarismCheckService.run(ProgressListener listener);

// Progress callback implemented by the GUI controller
void ProgressListener.onSubmissionDiscovered(String name, int index);
void ProgressListener.onSubmissionPrepared(String name, int done, int total);
void ProgressListener.onPreparationFinished(int total);
void ProgressListener.onPairCompared(SimilarityResult result, int done, int totalPairs);
void ProgressListener.onWorkerStatusChanged(WorkerStatus status);
void ProgressListener.onFinished(CheckReport report);
void ProgressListener.onError(String phase, Throwable cause);

// GUI components called by the controller
Path InputPanel.getDirectory();
double InputPanel.getThreshold();
int InputPanel.getThreadCount();
void InputPanel.setStartAction(Runnable action);
void InputPanel.setRunning(boolean running);
void SuspiciousPairsPanel.setResults(List<SimilarityResult> results);
void ThreadStatusPanel.setStatuses(List<WorkerStatus> statuses);
```

## 6. Concurrency design

- `PlagiarismCheckService.run` creates a fixed thread pool sized by `AppConfig.threadCount()`.
- **Phase 1:** preparation tasks are submitted and awaited with a `CountDownLatch`; comparison
  cannot begin early. A failure is captured and reported before Phase 2 starts.
- **Phase 2:** `PairGenerator` builds all pairs, `PairQueue` is filled and closed, and one
  `ComparisonWorker` per thread drains it. Workers write to `SimilarityMatrix` and
  `SuspiciousPairRegistry`, update `WorkerStatusTracker`, and emit `onPairCompared`.
- `PairQueue` uses `ConcurrentLinkedQueue` plus an `AtomicBoolean` close flag; `SimilarityMatrix`
  uses a `ReentrantReadWriteLock` and deep-copy snapshots; `SuspiciousPairRegistry` uses
  `CopyOnWriteArrayList`; `WorkerStatusTracker` uses `ConcurrentHashMap`.
- Workers count down their latch in `finally`, and the pool is shut down in `finally`.
- All GUI updates are marshalled onto the Swing Event Dispatch Thread; the checker service runs
  on a background thread.

## 7. Verification

```bash
mvn clean verify     # build, 51 tests, JaCoCo report
mvn exec:java        # launch the Swing GUI
benchmark.bat        # compare 1, 2, 4, 8, 16 threads on the large dataset
```

See `DEVELOPERS.md` for the per-member work breakdown, `TUTORIAL.md` for Windows setup and
running instructions, and `GIT.md` for the team's branching and pull-request workflow.

## 8. Glossary

- **Submission** — one team's combined Java sources.
- **Token** — a word, number or symbol.
- **3-gram** — three consecutive tokens.
- **Jaccard similarity** — `|A ∩ B| / |A ∪ B|`, expressed as a percentage.
- **Suspicious pair** — similarity at or above the threshold.
- **Phase barrier** — the synchronization point between preparation and comparison.
- **EDT** — Swing Event Dispatch Thread, the only thread that may mutate Swing components.
