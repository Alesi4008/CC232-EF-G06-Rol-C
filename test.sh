#!/usr/bin/env bash

set -euo pipefail

rm -rf out/test
mkdir -p out/test
sources=()
while IFS= read -r f; do
  sources+=("$f")
done < <(find src/main/java src/test/java -name '*.java')
javac --release 17 -d out/test "${sources[@]}"
java -cp out/test com.example.qualityqueries.Tests
