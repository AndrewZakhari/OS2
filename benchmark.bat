@echo off
REM OWNER: Andrew — quick thread-scaling benchmark for Windows.
cd /d "%~dp0"
call mvn -q test-compile
if errorlevel 1 goto :fail
java -cp "target\test-classes;target\classes" edu.os2.plagiarismchecker.benchmark.ThreadScalingBenchmark src\test\resources\testdata\large\submissions 2 0 1,2,4,8,16
goto :end
:fail
echo Build failed - see Maven output above.
:end
pause
