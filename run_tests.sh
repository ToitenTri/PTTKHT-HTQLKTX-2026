#!/usr/bin/env bash
set -euo pipefail

JAVA_HOME_BIN="/Library/Java/JavaVirtualMachines/temurin-21.jdk/Contents/Home/bin"
if [ -x "$JAVA_HOME_BIN/javac" ]; then
  JAVAC="$JAVA_HOME_BIN/javac"
  JAVA="$JAVA_HOME_BIN/java"
else
  JAVAC="javac"
  JAVA="java"
fi

echo "==> Bien dich source moi nhat..."
mkdir -p out/new out/test
find src -name "*.java" > /tmp/qlktx_src.txt
"$JAVAC" -encoding UTF-8 -cp "dist/lib/*" -d out/new @/tmp/qlktx_src.txt

echo "==> Bien dich test..."
find test -name "*.java" > /tmp/qlktx_test.txt
"$JAVAC" -encoding UTF-8 -cp "out/new:dist/lib/*" -d out/test @/tmp/qlktx_test.txt

MODE="${1:-all}"
if [ "$MODE" = "unit" ]; then
  echo "==> Chay Unit Tests (khong can DB)..."
  "$JAVA" -cp "out/test:out/new:dist/lib/*" junit.textui.TestRunner quanlyktx.DinhDangTest
else
  echo "==> Chay toan bo Test Suite..."
  "$JAVA" -cp "out/test:out/new:dist/lib/*" quanlyktx.AllTests
fi
