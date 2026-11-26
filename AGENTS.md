# AGENTS.md — AI Agent Guide for OS2 Project #6 "Plagiarism Checker"

> Read this file **before** touching any source file in this repository.
> This is the binding contract between the course specification, the five developers,
> and any AI agent asked to help on this project.

---

## 0. Source of truth

- The authoritative requirements are in `OS2 Projects.pdf`, **Project #6 (Plagiarism Checker)**,
  plus the *Projects' General Guidelines* at the front of the same PDF.
- The text of that PDF has been distilled into this file. **If this file and the PDF disagree,
  the PDF wins** — update this file first, then the code.
- The team is fixed: **Ameer, Sama, Andrew, Nada, Nouran** (5 members — satisfies the 5–7 rule).

---

## 1. What must be built (exact specification)

The program detects similar (possibly copied) code submissions.

**Input**
- A directory. Each **subdirectory** is one team submission; **all `.java` files inside it are
  combined into one submission**.
- Similarity threshold (e.g. `70%`).
- Number of worker threads (default = number of available processors/cores).

**Preparation (Phase 1)** — applied to every submission before any comparison:
1. Remove comments, blank lines and extra spaces.
2. Replace every identifier that is **not** a Java keyword with the same symbol (e.g. `ID`),
   so renaming variables does not hide copying.
3. Split the code into tokens (words, numbers and symbols).

**Comparison (Phase 2)**
- For `N` submissions there are `N * (N - 1) / 2` pairs.
- Similarity uses the sets of every **3 consecutive tokens (3-grams)**:
  `Similarity(A, B) = |A ∩ B| / |A ∪ B| * 100%`.
- A pair is **suspicious** when its similarity is **>= threshold**.
- **Comparison must not begin until all submissions are prepared** (hard phase barrier).

**Concurrency model**
- Main thread discovers submissions and shows them in the GUI.
- Phase 1: each worker prepares one or more submissions (`threads = #cores` by default).
- Phase 2: pairs live in a **shared queue / shared counter**; each worker repeatedly takes the
  next pair and compares it.
- The shared queue, the similarity matrix and the suspicious-pair list are shared between
  threads and **must be protected** (mutex locks / semaphores / `synchronized`).
- Every worker sends progress updates to the GUI.

**GUI (must update in real time)**
- Inputs: directory path (or browse button), threshold, thread count.
- Outputs: `N x N` similarity matrix drawn as a **colored grid** (a cell is colored as soon as its
  pair is finished); a **table of suspicious pairs sorted by similarity**; a **progress bar**
  (`#compared / #total`); **current work of each thread** (e.g. `Thread 2: comparing Team 3 vs Team 7`);
  **total execution time**.

**Testing obligation**
- Provide a test directory containing **at least 10 submissions**, including copies that were
  modified (renamed variables, reordered methods, added comments). Located at
  `src/test/resources/testdata/submissions/`.

---

## 2. Course-wide constraints (from the PDF, apply to all work)

- Implement everything in **Java** and **include a GUI** — both are mandatory.
- Documentation must be organized and must contain: project description, what you actually did,
  team member roles, and code documentation (Javadoc).
- **Plagiarism (copy/paste) is punishable, up to dropping the course.** Do not copy code from
  other teams, from the internet, or from an AI-generated answer to another team's project.
  All code in this repo must be written by this team. AI agents may help design and scaffold,
  but the final work must be understood and owned by the team.
- Externalize configuration — never hardcode directory paths, thresholds, thread counts or delays.

---

## 3. Architecture (layered, Java 21)

```
edu.os2.plagiarismchecker
├── Main                          entry point            [Andrew]
├── config/AppConfig              externalized config    [Andrew]
├── util/JavaKeywords, Constants  keyword set, constants  [Andrew]
├── exception/*                   exception hierarchy    [Andrew]
├── model/                        immutable records
│   ├── Submission, PreparedSubmission                    [Ameer]
│   ├── Ngram, SimilarityResult                           [Sama]
│   └── SubmissionPair, WorkerStatus, CheckReport         [Andrew]
├── preparation/                  PHASE 1                 [Ameer]
│   ├── SubmissionLoader, SourceNormalizer
│   ├── IdentifierReplacer, Tokenizer, SubmissionPreparer
├── comparison/                   PHASE 2 algorithm       [Sama]
│   ├── NgramGenerator, SimilarityCalculator, PairComparator
├── concurrency/                  shared state + workers  [Andrew]
│   ├── PairQueue, SimilarityMatrix, SuspiciousPairRegistry
│   ├── WorkerStatusTracker, ComparisonWorker
├── orchestration/                coordination           [Andrew]
│   ├── PairGenerator, PlagiarismCheckService, ProgressListener
└── gui/                          Swing GUI       [Nada + Nouran]
    ├── MainFrame, GuiController                    [Nada]
    ├── SimilarityMatrixPanel, ProgressPanel        [Nada]
    ├── InputPanel                                  [Nouran]
    └── SuspiciousPairsPanel, ThreadStatusPanel     [Nouran]
```

The GUI is **shared**: Nada owns the window shell, controller and the custom-drawn/progress
components; Nouran owns the input controls and the two table views. Both must agree on the
signatures in §6 before implementing — Nada's `GuiController` calls Nouran's `InputPanel`
getters/`setStartAction`/`setRunning` and Nouran's panel setters (`setResults`, `setStatuses`).

Dependency direction (no cycles):
`config/util/exception -> model -> preparation -> comparison -> concurrency -> orchestration -> gui`

---

## 4. Hard rules for AI agents

1. **Ownership is mandatory.** Each file is stamped with `// OWNER: <Name>`.
   Only implement/change files whose owner is the developer you are acting for.
   **Never implement another developer's `TODO`.**
2. **Do not write feature logic in this scaffolding phase.** Every method marked
   `TODO(<Name>): ...` must keep its `throw new UnsupportedOperationException(...)` (or placeholder)
   until that developer implements it. Boilerplate (fields, constructors, getters, Javadoc,
   wiring) is already provided and may be kept.
3. **Preserve all owner comments and TODO markers.** They are how work is distributed and tracked.
4. Use **Java 21** features (records, sealed types, pattern matching where useful). Set
   `maven.compiler.release=21`. Do not use deprecated Spring/Swing/AWT APIs.
5. **Thread safety is part of the grade**, not an afterthought: guard every shared mutable structure
   (pair queue, matrix, suspicious list, worker status map) with the provided lock/
   concurrent-collection and never let two threads race on the GUI.
6. **GUI updates must happen on the Event Dispatch Thread** via `SwingUtilities.invokeLater`.
   The checker service must run off the EDT (e.g. an executor/`SwingWorker`) so the UI stays live.
7. **Input validation**: validate threshold range, thread count, directory existence and file
   readability before starting work; fail with the provided exception hierarchy.
8. **No hardcoded values**: read from `AppConfig` / `application.properties`.
9. When a developer implements a feature, they must also remove `@Disabled` from their test
   skeletons, add real assertions, and keep coverage at **85%+** (JaCoCo report:
   `target/site/jacoco/index.html`).
10. Do not commit build output, IDE files or the extracted PDF text.

---

## 5. Ownership map (who writes what)

| Developer | Owns | Feature |
|-----------|------|---------|
| **Ameer** | `model/Submission`, `model/PreparedSubmission`, `preparation/*` | Discover submissions; strip comments/blank lines/extra spaces; replace non-keyword identifiers with `ID`; tokenize; `SubmissionPreparer` pipeline |
| **Sama** | `model/Ngram`, `model/SimilarityResult`, `comparison/*` | 3-gram generation, Jaccard similarity `|A∩B|/|A∪B|*100`, pair comparison, threshold decision |
| **Andrew** | `model/SubmissionPair`, `model/WorkerStatus`, `model/CheckReport`, `concurrency/*`, `orchestration/*`, `ProgressListener`, **plus** `pom.xml`, `Main`, `config/*`, `util/*`, `exception/*`, `application.properties`, `README.md`, `src/test/resources/testdata/*` | Pair generation, shared protected queue/matrix/suspicious list, worker threads, phase barrier, thread pool, orchestration service; **also** build setup, externalized config, constants, exception hierarchy, entry point/wiring, ≥10 test submissions, project docs |
| **Nada** | `gui/MainFrame`, `gui/GuiController`, `gui/SimilarityMatrixPanel`, `gui/ProgressPanel` | Window shell/layout, controller that implements `ProgressListener` and runs the service off the EDT, colored matrix grid, progress bar + elapsed time |
| **Nouran** | `gui/InputPanel`, `gui/SuspiciousPairsPanel`, `gui/ThreadStatusPanel` | GUI share only: directory/threshold/thread inputs + Start button, sorted suspicious table, per-thread activity table |

> Andrew owns both the **foundation** (build/config/entry point/test data/docs) and the
> **orchestration** layer. He should implement the foundation first so everyone can compile
> against `AppConfig`, the exception hierarchy and the keyword set.
>
> **GUI is co-owned.** Nada integrates Nouran's three components into `MainFrame` and drives them
> from `GuiController`; Nouran must implement the public methods Nada calls (see §6 and
> `DEVELOPERS.md` §4–§5). Neither developer may implement the other's files.

See **`DEVELOPERS.md`** for the exact step-by-step assignment for each person.

---

## 6. Shared contracts (do not change these signatures without team agreement)

```java
// Phase 1 (Ameer)
List<Submission> SubmissionLoader.load(Path rootDirectory) throws PlagiarismCheckerException;
String SourceNormalizer.normalize(String rawSource);
String IdentifierReplacer.replaceIdentifiers(String normalizedSource);
List<String> Tokenizer.tokenize(String source);
PreparedSubmission SubmissionPreparer.prepare(Submission submission);

// Phase 2 (Sama)
Set<Ngram> NgramGenerator.generate(PreparedSubmission submission);
double SimilarityCalculator.similarityPercent(Set<Ngram> left, Set<Ngram> right);
SimilarityResult PairComparator.compare(SubmissionPair pair, double thresholdPercent);

// Concurrency + orchestration (Andrew)
List<SubmissionPair> PairGenerator.generate(List<PreparedSubmission> submissions);
int PairGenerator.pairCount(int submissionCount);            // n*(n-1)/2
CheckReport PlagiarismCheckService.run(ProgressListener listener);
void ComparisonWorker.run();                                 // Runnable

// GUI contract (Andrew defines, Nada implements)
void ProgressListener.onSubmissionDiscovered(String name, int index);
void ProgressListener.onSubmissionPrepared(String name, int done, int total);
void ProgressListener.onPreparationFinished(int total);
void ProgressListener.onPairCompared(SimilarityResult result, int done, int totalPairs);
void ProgressListener.onWorkerStatusChanged(WorkerStatus status);
void ProgressListener.onFinished(CheckReport report);
void ProgressListener.onError(String phase, Throwable cause);

// GUI components Nouran owns (Nada calls these from GuiController — signatures are frozen)
Path InputPanel.getDirectory();
double InputPanel.getThreshold();
int InputPanel.getThreadCount();
void InputPanel.setStartAction(Runnable action);
void InputPanel.setRunning(boolean running);
void SuspiciousPairsPanel.setResults(List<SimilarityResult> results);
void ThreadStatusPanel.setStatuses(List<WorkerStatus> statuses);
```

---

## 7. Concurrency design (Andrew owns this)

- `PlagiarismCheckService.run` creates a fixed thread pool of `config.threadCount()` threads.
- **Phase 1**: submit preparation tasks; wait for **all** to finish (`CountDownLatch` /
  `invokeAll`) before continuing. Emit `onSubmissionPrepared` and worker status updates.
- **Phase 2**: fill `PairQueue` with all pairs, then start `ComparisonWorker`s. Each worker
  loops `pollNext()` until the queue is closed and empty. Each comparison writes to
  `SimilarityMatrix`, conditionally to `SuspiciousPairRegistry`, updates `WorkerStatusTracker`,
  and notifies the listener.
- Shutdown the pool in a `finally` block; measure elapsed time with `System.nanoTime()`.

---

## 8. Commands & verification

```bash
mvn -q test-compile          # fast: does everything compile? (tests are @Disabled stubs)
mvn verify                   # full build + tests + JaCoCo report
mvn -q exec:java             # run the GUI (after adding exec plugin / from IDE)
```

The current scaffolding **intentionally** has all feature methods throwing
`UnsupportedOperationException` and all tests `@Disabled`, so `mvn verify` passes but proves
nothing about features. That is expected until developers implement their parts.

---

## 9. Definition of done (per feature)

- [ ] Owner's TODOs replaced with real implementations, owner comments kept.
- [ ] Javadoc on public types/methods; no deprecated APIs.
- [ ] Shared state protected; no data races; GUI only touched on EDT.
- [ ] Owner's test skeletons un-disabled and passing with 85%+ coverage.
- [ ] `mvn verify` green from a clean checkout.
- [ ] Real-time GUI updates verified manually with the 10+ submission test directory.

---

## 10. Glossary

- **Submission** — one team's combined `.java` sources.
- **Token** — a word, number or symbol produced by the tokenizer.
- **3-gram** — a tuple of three consecutive tokens.
- **Jaccard similarity** — `|A ∩ B| / |A ∪ B|`, here multiplied by 100 for a percentage.
- **Suspicious pair** — similarity `>= threshold`.
- **Phase barrier** — synchronization point that prevents comparison before preparation ends.
- **EDT** — AWT/Swing Event Dispatch Thread; the only thread allowed to mutate Swing components.
