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
count, optional step delay). Test data lives in `src/test/resources/testdata/submissions/` (10+
submissions, including modified copies).

## What we actually did

TODO(Andrew): describe the final implementation, the concurrency design (phase barrier, shared
pair queue, protected matrix/suspicious list), and any deviations from the spec, once integrated.

## Team members and roles

| Member | Role |
|--------|------|
| Ameer | Submission discovery + Phase 1 preparation (comment/space removal, identifier normalization, tokenization) |
| Sama | Phase 2 similarity algorithm (3-gram generation, Jaccard percentage, threshold decision) |
| Andrew | Concurrency & orchestration (pair queue, protected shared state, worker threads, phase barrier, service); **plus** build setup, config, constants, exceptions, entry point, test data, documentation |
| Nada | Shared Swing GUI: window shell (`MainFrame`), controller (`GuiController`), colored matrix grid, progress/elapsed time |
| Nouran | Shared Swing GUI only: input controls (`InputPanel`), suspicious-pairs table, thread-status table |

The GUI is co-owned: Nada assembles and drives the window; Nouran implements the three input/table
components that Nada's controller calls through the frozen signatures in `AGENTS.md` §6.

## Code documentation

Public types and methods are documented with Javadoc. See `AGENTS.md` for the architecture and
`DEVELOPERS.md` for the per-developer work breakdown.

## Interpreting results

- Similarity = `|3grams(A) ∩ 3grams(B)| / |3grams(A) ∪ 3grams(B)| × 100%`.
- A pair is **suspicious** when similarity `>=` threshold (default 70%).
- The matrix cell for a pair is colored as soon as that pair is compared; suspicious pairs also
  appear in the sorted table. TODO(Andrew): document exact colors after Nada and Nouran finish the
  shared GUI.
