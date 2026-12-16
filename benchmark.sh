#!/usr/bin/env bash
# OWNER: Andrew — quick thread-scaling benchmark for Linux/macOS.
set -e
cd "$(dirname "$0")"
mvn -q test-compile
java -cp "target/test-classes:target/classes" \
  edu.os2.plagiarismchecker.benchmark.ThreadScalingBenchmark \
  src/test/resources/testdata/large/submissions 2 0 1,2,4,8,16
