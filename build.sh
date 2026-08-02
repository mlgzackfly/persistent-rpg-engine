#!/usr/bin/env bash
set -euo pipefail

root="$(cd "$(dirname "$0")" && pwd)"
classes="$root/build/classes"
test_classes="$root/build/test-classes"
jar_file="$root/build/persistent-rpg-engine.jar"

rm -rf "$classes" "$test_classes" "$jar_file"
mkdir -p "$classes" "$test_classes"

javac -encoding UTF-8 --release 17 \
    -d "$classes" \
    $(find "$root/src/main/java" -name '*.java' -print)

javac -encoding UTF-8 --release 17 \
    -cp "$classes" \
    -d "$test_classes" \
    $(find "$root/src/test/java" -name '*.java' -print)

java -ea -cp "$classes:$test_classes" dev.zack.rpgengine.EngineRulesTest

(
    cd "$classes"
    jar cf "$jar_file" .
)

printf '%s\n' "$jar_file"
