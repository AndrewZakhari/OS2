# OS2 Project 6 — Plagiarism Checker (our documentation)

Okay so this is the full write up for our project. Its basically everything you need to know about
what we built, why we built it this way, and how to run it without getting stuck. We tried to keep
it simple but there is a fair bit of detail here because the concurrency part is were most of the
marks are.

## 1. What the project is supposed to do

The idea is pretty simple. You give the program a folder. Inside that folder every sub-folder is one
team's submission, and all the `.java` files in that sub-folder get glued together into one
submission. The program then compares every pair of submissions and tells you the percentage of
similarity. If two submissions are above a threshold (we use 70% by default) we flag them as
suspicious.

The whole point is that a student can't hide copying by just renaming variables, adding a bunch of
comments or moving the methods around. So before we compare anything we clean the code up first.

The course asked for Java and a GUI, and for the work to be shared between 5 to 7 people. We are 5:
Ameer, Sama, Andrew, Nada and Nouran.

## 2. How the checker actually works

There are two phases and we made sure phase 2 cannot start until phase 1 is completly finished.
That was one of the big requirements.

### Phase 1 — getting the submissions ready

For every submission we:

1. throw away line comments, block comments, empty lines and extra spaces. We had to be carefull
   here because things like `"http://site/*x*/"` and `'/'` are not comments, they are inside string
   or char literals. We wrote a small scanner that knows when it is inside a literal so it doesn't
   eat those.
2. Replace every identifier that is not a Java keyword with the same symbol, `ID`. So `int score`
   and `int points` both become `int ID`. Our keyword list is in `JavaKeywords` and includes stuff
   like `class`, `return`, `true` and `null`.
3. Split the result into tokens. A token is a word, a number or a single symbol like `{`, `;`, `=`.

The result of this phase is a `PreparedSubmission` which is just the team name plus an ordered list
of tokens.

### Phase 2 — comparing

For N submissions there are `N * (N - 1) / 2` pairs. We take every 3 tokens in a row (a "3-gram")
and put them in a set. Then the similarity is:

```
|3grams(A) intersect 3grams(B)| / |3grams(A) union 3grams(B)| * 100
```

Because we use sets, moving methods around or duplicating a line doesn't change much, wich is
exactly what we wanted. If the number is at or above the threshold the pair is suspicious.

### The threading part

This is the part we spent the most time on:

- `PlagiarismCheckService` makes a fixed thread pool. The size comes from the config (between 1 and
  the number of processors).
- In phase 1 it gives each submission to a worker and waits on a `CountDownLatch`. Nothing else
  happens until all of them are done.
- In phase 2 `PairGenerator` makes all the pairs and they go into a shared `PairQueue`. The queue is
  filled first and then closed, so a worker that sees an empty queue knows there is no more work.
  Because `poll()` is atomic, no pair can be handed to two threads.
- The similarity matrix has a read/write lock, the suspicious list uses a copy-on-write list, and
  the per-thread status map uses a concurrent hash map. We definately didn't want any races in
  there.
- Each worker writes both `(i,j)` and `(j,i)` in the matrix, because the grid would look wrong
  otherwise. It reports every finished pair back to the GUI through `ProgressListener`.
- Latch countdown and executor shutdown are both in `finally` blocks so a failure can't hang the
  whole program.

## 3. What each of us did

**Ameer** did the submission loader and phase 1. He handles reading the folders, finding all the
`.java` files (including nested ones), joining them, stripping comments without breaking string
literals, replacing identifiers and tokenizing. His `SubmissionPreparer` just chains those steps.

**Sama** did the similarity algorithm. `NgramGenerator` makes the set of 3-grams,
`SimilarityCalculator` does the Jaccard percentage, and `PairComparator` puts it together and
decides if the pair is suspicious. She also handled the empty-set case so we don't divide by zero.

**Andrew** did the config, exceptions, entry point, all the concurrency classes and the service that
runs the two phases. He also made the test data and most of the build files. The pair queue, matrix,
suspicious list and worker status tracker are all his.

**Nada** did the main window, the controller, the colored matrix panel and the progress bar. Her
controller is the one that starts the checker on a background thread and makes sure all GUI changes
happen on the Event Dispatch Thread.

**Nouran** did the three smaller GUI pieces: the input panel with the browse button, the suspicious
pairs table and the thread status table. Those are passive components, Nada's controller calls them.

The GUI was kind of shared between Nada and Nouran but the split worked out fine — they agreed on
the method signatures and didn't step on each other's files.

## 4. Running it

You need JDK 21 and Maven. In Windows, open a command prompt in the project folder (the one with
`pom.xml`) and do:

```bat
mvn clean verify
mvn exec:java
```

That second command opens the window. Type or browse to the submissions directory, pick a
threshold and a number of threads, then press **Start Checking**.

You can also do it the plain Java way:

```bat
mvn clean compile
java -cp target\classes edu.os2.plagiarismchecker.Main
```

Use `java.exe` and not `javaw.exe` while testing, otherwise you won't see any errors in the console.
In IntelliJ you can just right click `Main.java` and run `Main.main()`.

One thing: `java -jar target\...jar` will not work because we never put a Main-Class in the JAR
manifest. Use one of the ways above.

### Settings

Everything is in `src\main\resources\application.properties`:

```properties
submissions.directory=src/test/resources/testdata/submissions
similarity.threshold=70
threads.count=
gui.step-delay-millis=0
```

- `submissions.directory` — relative paths are from wherever you launched the program, so if you
  run from an IDE with a different working dir, just put an absolute path in.
- `similarity.threshold` — 0 to 100.
- `threads.count` — has to be between 1 and the number of processors. Leave it blank to use all
  of them. We used to allow 0 as "all cores" but that was confusing so we removed it.
- `gui.step-delay-millis` — a tiny pause after each pair. It's not needed for the result, it just
  makes the real time updates visible when you are showing the project to someone.

## 5. The test data

We have two sets. The small one in `src/test/resources/testdata/submissions/` has 10 teams and 45
pairs. It has copies that were changed by renaming variables, re-ordering methods and adding
comments. At 70% it finds 5 suspicious pairs, which are exactly the copied ones.

The big one in `src/test/resources/testdata/large/submissions/` has 156 teams and 12,090 pairs.
It is 12 algorithm families with 13 versions of each. The versions differ only in the kinds of
things the spec says shouldn't hide copying. At 70% it reports 1105 suspicious pairs. The extra
ones above the 936 true copies are cross-family pairs that share a lot of generic Java boilerplate
in such short programs, so if you want only the obvious copies just raise the threshold.

You can regenerate the big set with:

```bash
python3 tools/generate_submissions.py src/test/resources/testdata/large/submissions
```

## 6. Seeing the thread difference

`benchmark.bat` (or `benchmark.sh`) runs the same work with 1, 2, 4, 8 and 16 threads. On our
machine with 16 cores we got:

| Threads | No delay | 2 ms delay per pair |
|---------|----------|---------------------|
| 1       | 147 ms   | 25,317 ms           |
| 16      | 70 ms    | 1,605 ms            |

So for the pure computation its only about twice as fast, but with the visible-update delay its
about 16 times faster. You can also just use the GUI with the big folder, run once with 1 thread
and once with all cores, and watch the grid fill.

## 7. Tests and stuff we fixed along the way

`mvn clean verify` runs 51 tests and they all pass. We cover config validation, pair counts, the
queue being drained by several consumers without duplicates, concurrent matrix writes, the
suspicious list sorting, worker failures, and a full service test that checks that no comparison
happens before the preparation finish event.

A few things that caused us headaches along the way:

- One problem occured with the thread status "elapsed" column, it always showed 0. The comparisons are quicker than 1 ms so
  converting nanoseconds to whole milliseconds rounded everything down. We changed it to store
  microseconds and show them as milliseconds with 3 decimals. We also made it cumulative for each
  worker instead of resetting to 0 for the next pair.
- The total execution time looked way too small when we lowered the threshold. Turns out the
  backend finished quickly but the GUI still had a huge queue of table updates to draw. Now the
  displayed time is measured from the moment you press Start, and we only rebuild the tables every
  100 ms (statuses every 50 ms) instead of on every single result.
- Someone's PR tried to add tests for GUI panels that weren't written yet and it broke the build.
  We left that PR alone and only took the parts that belonged to that person.
- We also decided 0 threads was a bad input, so now the spinner and config both reject it.

## 8. Git

We each worked on our own branch and opened a pull request. The rule was simple: only touch files
that are yours, run `mvn clean verify` before you push, and say in the PR what you changed. One
person looks over the PR and merges it if the build is green. `GIT.md` has the exact commands if
you forget.

## 9. Limitations

- Very short programs share enough tokens that unrelated submissions can score fairly high. The
  threshold is there for a reason, so pick it based on how strict you want to be.
- The checker works on Java source text, not on compiled code. It doesn't actually run the code.
- With 156 teams the colored grid is quite big, so we put it inside a scroll pane. On a small
  laptop screen you will need to scroll a bit.

Anyway, that's the project. If something doesn't make sense, read `ARCHITECTURE.md` for the class
layout and `TUTORIAL.md` for setup, or just ask one of us.
