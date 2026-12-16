# GIT.md — Fork, Change, Commit, Push, PR

Applies to **Ameer, Sama, Andrew, Nada, Nouran**. Use this workflow for every feature.
One person (Andrew) creates the shared GitHub repository first; everyone else forks it.

---

## 0. Ground rule

**Only edit files you own** (`// OWNER: <Name>` in each source file, `ARCHITECTURE.md` §4,
`DEVELOPERS.md`). Never "fix" another developer's `TODO` — open an issue or comment on their PR
instead. Commit messages must say what you implemented and which `TODO(<Name>)` you closed.

---

## 1. One-time setup

**Repo owner (Andrew):**
1. Create a GitHub repo, e.g. `os2-plagiarism-checker` (public or private as the course requires).
2. Add collaborators (the other four) and protect `main` if desired.
3. Push the initial project:

```bat
git init
git remote add origin https://github.com/<org>/os2-plagiarism-checker.git
git add .
git commit -m "chore: initial Project #6 plagiarism checker"
git push -u origin main
```

`target\`, IDE files and extracted PDF text are excluded by `.gitignore`.

**Every developer (including Andrew, who uses his own fork):**
1. On GitHub, open the shared repo → click **Fork** (top right) → choose your account.
2. Clone **your fork**, then register the shared repo as `upstream`:

```bat
git clone https://github.com/<your-user>/os2-plagiarism-checker.git
cd os2-plagiarism-checker
git remote add upstream https://github.com/<org>/os2-plagiarism-checker.git
git remote -v
```

3. Set identity once:

```bat
git config user.name "Ameer"
git config user.email "ameer@example.com"
```

---

## 2. Branch per feature

Always branch from an up-to-date `main`:

```bat
git checkout main
git fetch upstream
git pull upstream main
git checkout -b <branch-name>
```

| Developer | Branch name | Touch only |
|---|---|---|
| Ameer | `feature/ameer-phase1-preparation` | `model/Submission`, `model/PreparedSubmission`, `preparation/*` + his tests |
| Sama | `feature/sama-similarity` | `model/Ngram`, `model/SimilarityResult`, `comparison/*` + her tests |
| Andrew | `feature/andrew-foundation` then `feature/andrew-orchestration` | `pom.xml`, `Main`, `config/*`, `util/*`, `exception/*`, test data, docs; then `concurrency/*`, `orchestration/*`, Andrew's models/tests |
| Nada | `feature/nada-gui-shell` | `MainFrame`, `GuiController`, `SimilarityMatrixPanel`, `ProgressPanel` |
| Nouran | `feature/nouran-gui-panels` | `InputPanel`, `SuspiciousPairsPanel`, `ThreadStatusPanel` |

---

## 3. Change, verify, commit

Implement your assigned TODOs, then **always** check before committing:

```bat
mvn clean verify
git status
git diff
git add <your-files-only>
git commit -m "feat(preparation): implement tokenizer and identifier replacement"
```

Useful prefixes: `feat:` new feature, `fix:` bug fix, `test:` tests, `docs:` documentation,
`chore:` build/config. If `git status` shows files you do not own, do not add them.

---

## 4. Push and open a PR

```bat
git push -u origin <branch-name>
```

On GitHub, go to **your fork** → **Pull requests → New pull request**:
- base: `upstream/main` (or `org/main`), compare: `<your-user>:<branch-name>`.
- Title: `<Developer>: <feature>`.
- Description must include:
  - which `TODO(<Name>)` markers were implemented,
  - which files changed (all should be owned by you),
  - test results (`mvn clean verify` — BUILD SUCCESS) and coverage,
  - any deviation from the PDF spec or notes for the integrator.

Request a review from at least one teammate. Address comments with new commits on the same
branch, then push again — the PR updates automatically.

---

## 5. Keep your branch in sync

If `main` moved while you worked:

```bat
git fetch upstream
git rebase upstream/main
```

Resolve conflicts only in **your own** files; if a conflict is in someone else's file, stop and
ask them. After a successful rebase:

```bat
git push --force-with-lease
```

(Force-push only to your own feature branch, never to `main`.)

After your PR is merged:

```bat
git checkout main
git pull upstream main
git branch -d <branch-name>
```

---

## 6. Quick reference

```bat
git status
git diff
git add <file>
git commit -m "feat: ..."
git push -u origin <branch>
git fetch upstream
git rebase upstream/main
```

In order: see what changed, review edits, stage, commit, publish your branch, sync with the team,
and rebase onto the latest `main`.

Common problems:
- **`fatal: remote upstream already exists`** → skip `git remote add`, just use `git fetch upstream`.
- **Pushed to the wrong branch/repo** → ask the repo owner; do not force-push shared `main`.
- **Merge conflict** → resolve only your files, then `git add` and `git rebase --continue` (or
  `git commit` after a merge), and re-run `mvn clean verify` before pushing.
