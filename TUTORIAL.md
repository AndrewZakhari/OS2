# TUTORIAL — Setup & Running the Project on Windows

Audience: Ameer, Sama, Andrew, Nada, Nouran.
Project: OS2 Project #6 — Plagiarism Checker (Java 21 LTS + Swing + Maven).

> Follow this once per machine. All commands below work in **Command Prompt (cmd)** and
> **PowerShell** unless stated otherwise. Replace `C:\Users\<you>\Projects\OS2` with your actual
> project folder (the folder that contains `pom.xml`).

---

## 0. Important: the project is a scaffold

Until the owners implement their `TODO(<Name>)` stubs, every feature method throws
`UnsupportedOperationException` and the test classes are `@Disabled`. So:

- `mvn clean verify` **works already** (green build) — use it to check your setup.
- Starting the GUI currently **fails with `UnsupportedOperationException: TODO(Andrew): implement Main.main()`**.
  That is expected, not a broken installation. It will work once Andrew finishes `Main` and
  Nada finishes `GuiController`.

---

## 1. Install the JDK (Java 21 LTS)

The project targets **Java 21** (`maven.compiler.release=21` in `pom.xml`). Use one of these:

| Distribution | Download | Notes |
|---|---|---|
| Eclipse Temurin 21 (recommended) | https://adoptium.net/temurin/releases/?version=21 | Choose **JDK**, Windows x64, `.msi` installer |
| Microsoft Build of OpenJDK 21 | https://learn.microsoft.com/java/openjdk/download | Good on Windows, `.msi` available |
| Oracle JDK 21 | https://www.oracle.com/java/technologies/downloads/#java21 | Free for personal/educational use |

**Install:** run the `.msi`, keep the default location (e.g.
`C:\Program Files\Eclipse Adoptium\jdk-21.0.x-hotspot`).

**Verify** in a new cmd/PowerShell window:

```bat
java -version
javac -version
```

You should see `version "21..."` for both. If you see a different version, fix `JAVA_HOME`/`PATH`
as described in §4.

---

## 2. Install Maven

1. Download the binary ZIP (e.g. `apache-maven-3.9.9-bin.zip`) from https://maven.apache.org/download.cgi.
2. Extract it to a path without spaces, e.g. `C:\Tools\apache-maven-3.9.9`.
   Inside that folder you should see `bin\mvn.cmd`.
3. Set the environment variables (§4): `MAVEN_HOME=C:\Tools\apache-maven-3.9.9` and add
   `%MAVEN_HOME%\bin` to `PATH`.
4. Verify in a **new** terminal window:

```bat
mvn -version
```

Expected output includes `Apache Maven 3.9.x` and `Java version: 21...`.
The first `mvn` run downloads JUnit/JaCoCo plugins from the internet — be patient and allow
Maven through the Windows Firewall if prompted.

---

## 3. Install an IDE (choose one)

You only need one of these; Maven works from the terminal regardless.

### IntelliJ IDEA Community (recommended)
1. Download from https://www.jetbrains.com/idea/download/ → Community → Windows `.exe`.
2. Install with defaults. On first launch choose a light/dark theme; skip account sign-in.
3. **Open the project:** `File → Open...` → select the `OS2` folder (the one with `pom.xml`) →
   **Trust Project** when asked.
4. IntelliJ detects Maven automatically. Confirm: `File → Settings → Build, Execution, Deployment →
   Build Tools → Maven` → Maven home path points to your installation (or "Bundled").
5. Set the JDK: `File → Project Structure → Project → SDK` → **21**. Also check
   `File → Settings → Build, Execution, Deployment → Compiler → Java Compiler → Target bytecode
   version = 21`.

### Eclipse IDE for Java Developers
1. Download from https://www.eclipse.org/downloads/ → "Eclipse IDE for Java Developers" → Windows x64.
2. Install, launch, pick a workspace folder (e.g. `C:\Users\<you>\Projects\workspace`).
3. `File → Import... → Maven → Existing Maven Projects → Next → Browse` → select the `OS2` folder
   → `Finish`. Wait for dependency download.
4. Check `Project → Properties → Java Compiler → Compiler compliance level = 21`.

### Visual Studio Code
1. Install VS Code from https://code.visualstudio.com/.
2. Install the **Extension Pack for Java** (Microsoft) from the Extensions view. It includes the
   JDK/Maven support and Test Runner.
3. `File → Open Folder...` → select the `OS2` folder → trust the workspace.
4. Set `java.configuration.updateBuildConfiguration` to `automatic` in Settings if prompted.

### Optional: Git
Install Git for Windows from https://gitforwindows.org/ if your team uses version control.
Not required to build or run.

---

## 4. Configure JAVA_HOME / PATH on Windows

### Persistent (recommended)
1. Press `Win + R`, type `sysdm.cpl`, press Enter.
2. **Advanced** tab → **Environment Variables...**
3. Under *System variables* (or *User variables*), click **New...**:
   - Name: `JAVA_HOME`
   - Value: `C:\Program Files\Eclipse Adoptium\jdk-21.0.x-hotspot` (your actual JDK folder —
     the one containing `bin\java.exe`).
4. Click **New...** again:
   - Name: `MAVEN_HOME`
   - Value: `C:\Tools\apache-maven-3.9.9`
5. Find `Path`, click **Edit...** → **New** and add:
   - `%JAVA_HOME%\bin`
   - `%MAVEN_HOME%\bin`
6. Click OK everywhere, then **close and reopen** every terminal/IDE so the changes apply.

### Temporary (current PowerShell session only)

```powershell
$env:JAVA_HOME = "C:\Program Files\Eclipse Adoptium\jdk-21.0.x-hotspot"
$env:MAVEN_HOME = "C:\Tools\apache-maven-3.9.9"
$env:Path = "$env:JAVA_HOME\bin;$env:MAVEN_HOME\bin;$env:Path"
```

### Temporary (current cmd session only)

```bat
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.x-hotspot
set MAVEN_HOME=C:\Tools\apache-maven-3.9.9
set PATH=%JAVA_HOME%\bin;%MAVEN_HOME%\bin;%PATH%
```

---

## 5. Open a terminal in the project folder

**Command Prompt:**

```bat
cd /d C:\Users\<you>\Projects\OS2
dir
```

**PowerShell:**

```powershell
Set-Location C:\Users\<you>\Projects\OS2
Get-ChildItem
```

You should see `pom.xml`, `AGENTS.md`, `DEVELOPERS.md`, `src`, etc.
Tip: in File Explorer, hold **Shift** and right-click the folder → *Open in Terminal* (or
*Open PowerShell window here*) to skip `cd`.

---

## 6. Build and test (all methods)

Run these from the project folder:

```bat
mvn clean verify
```

This compiles main + test code, runs the (currently disabled) tests, packages the JAR and writes
the JaCoCo coverage report. A successful run ends with `BUILD SUCCESS`.

Other useful commands (run them one at a time):

```bat
mvn -q test-compile
```

Fast compile check (main + test sources, no tests run).

```bat
mvn test
```

Run tests only.

```bat
mvn clean
```

Delete `target\` — useful for stale build output.

Open the coverage report in your browser:

```bat
start target\site\jacoco\index.html
```

(PowerShell: `Start-Process target\site\jacoco\index.html`.)

---

## 7. Run the project — all the ways

### 7.1 IntelliJ IDEA (easiest)
1. In the Project tree expand
   `src\main\java\edu\os2\plagiarismchecker`.
2. Right-click `Main.java` → **Run 'Main.main()'** (or open the file and click the green triangle
   next to `public static void main`).
3. Alternatively: open the **Maven** tool window (right side) → **Plugins → exec → exec:java**
   and double-click it. This uses the `mainClass` configured in `pom.xml`.
4. Console output appears in the **Run** tool window; the Swing window opens as a separate window.

### 7.2 Eclipse
1. Right-click `Main.java` → **Run As → Java Application**.
2. If a "Select Java Application" dialog appears, choose `Main - edu.os2.plagiarismchecker`.

### 7.3 VS Code
1. Open `Main.java`, click the **Run** code lens above `main`, or press `Ctrl+F5`.
2. Or open the integrated terminal (press `Ctrl` + backtick) and run `mvn exec:java`.

### 7.4 Command Prompt / PowerShell via Maven

```bat
mvn exec:java
```

Uses `exec-maven-plugin` from `pom.xml` (`mainClass = edu.os2.plagiarismchecker.Main`).
This is the most reliable terminal method because Maven supplies the full classpath.

### 7.5 Terminal via plain `java` (compiled classes)

```bat
mvn clean compile
java -cp target\classes edu.os2.plagiarismchecker.Main
```

Use `java.exe`, **not** `javaw.exe`, while developing — `javaw` hides the console, so you will not
see exceptions or stack traces.

### 7.6 From the packaged JAR

```bat
mvn clean package
java -jar target\plagiarism-checker-0.1.0-SNAPSHOT.jar
```

> Note: the current `pom.xml` does **not** set a `Main-Class` in the JAR manifest, so `java -jar`
> will print `no main manifest attribute`. Use methods 7.1–7.5 instead. If the team wants a
> double-clickable JAR later, Andrew can add a `maven-jar-plugin` manifest entry to `pom.xml`.

### 7.7 Double-clickable `.bat` launcher (optional convenience)

Create `run.bat` in the project folder with this content, then double-click it:

```bat
@echo off
cd /d "%~dp0"
call mvn -q clean compile
if errorlevel 1 goto :fail
java -cp target\classes edu.os2.plagiarismchecker.Main
goto :end
:fail
echo Build failed - see Maven output above.
:end
pause
```

---

## 8. Configure the run

All settings live in `src\main\resources\application.properties` (owned by Andrew):

```properties
submissions.directory=src/test/resources/testdata/submissions
similarity.threshold=70
threads.count=0
gui.step-delay-millis=0
```

- `submissions.directory` — folder whose subdirectories are team submissions. Relative paths are
  resolved from the **current working directory**, so if you launch from an IDE with a different
  working directory, use an absolute path such as
  `C:/Users/<you>/Projects/OS2/src/test/resources/testdata/submissions`.
  Use forward slashes `/` or escaped backslashes `\\` inside properties/Java strings.
- `similarity.threshold` — 0–100; pairs at or above this percentage are suspicious.
- `threads.count` — `0` means "number of processors" (the default required by the PDF).
- `gui.step-delay-millis` — optional artificial pause so real-time GUI updates are visible.

The bundled test directory has 10 submissions, including modified copies. See
`src\test\resources\testdata\README.md` for which teams are copies of which.

For a real thread-scaling demo, use `src\test\resources\testdata\large\submissions`
(156 submissions, 12,090 pairs). Run `benchmark.bat` to compare 1, 2, 4, 8 and 16 threads, or
set that directory in the GUI and run once with **Worker Threads = 1** and once with **0/16**.
The larger dataset is generated deterministically by `tools\generate_submissions.py`.

---

## 9. Troubleshooting on Windows

| Symptom | Fix |
|---|---|
| `'mvn' is not recognized` | `MAVEN_HOME\bin` is missing from `PATH`. Reopen the terminal after editing environment variables and run `mvn -version`. |
| `The JAVA_HOME environment variable is not defined correctly` | `JAVA_HOME` must point to the JDK folder that contains `bin\java.exe`, not to `bin` itself. No trailing backslash. |
| `java -version` shows 17/25 instead of 21 | Another JDK is earlier in `PATH`. Move `%JAVA_HOME%\bin` to the top, or install JDK 21 and update `JAVA_HOME`. |
| `UnsupportedClassVersionError` | You compiled with a newer JDK and run with an older one. Use the same JDK 21 for both. |
| `Error: Could not find or load main class edu.os2.plagiarismchecker.Main` | Run `mvn clean compile` first and make sure you are in the project folder when using `java -cp target\classes ...`. |
| `no main manifest attribute, in ...jar` | Expected — see §7.6. Use `mvn exec:java` or the IDE instead. |
| GUI throws `UnsupportedOperationException: TODO(...)` | Expected in the scaffold phase; the owner must implement that method first. |
| Maven hangs downloading dependencies | Check internet/proxy. Maven settings: `%USERPROFILE%\.m2\settings.xml`. Allow `java.exe` through Windows Firewall. |
| `BUILD FAILURE` after pulling changes | Run `mvn clean verify` to remove stale `target\` output, then check you have JDK 21. |
| IDE reports Java 17/21 mismatch | Set Project SDK and Compiler target to 21 (§3). |
| Swing window appears but no console errors | You used `javaw`/double-click launcher; run with `java.exe` or from the IDE console to see errors. |

---

## 10. Quick checklist for each developer

- [ ] JDK 21 installed; `java -version` and `javac -version` show 21.
- [ ] Maven installed; `mvn -version` shows Maven 3.9.x + Java 21.
- [ ] IDE imported the project as a **Maven** project with JDK 21.
- [ ] `mvn clean verify` → `BUILD SUCCESS`.
- [ ] Can launch the app with `mvn exec:java` (currently shows the expected TODO exception).
- [ ] Read `AGENTS.md` and `DEVELOPERS.md` before implementing your assigned `TODO`s.
