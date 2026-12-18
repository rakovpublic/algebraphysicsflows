#!/usr/bin/env bash
# Session 89 reproduction (T6191-T6360). Requires JDK 17 + Maven 3.9 (offline repository populated), Python 3 with numpy; Lean 4.15 optional (ELAN_HOME).
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
cd "$ROOT/groupimp"
mvn -o -q compile
CP="target/classes:$(mvn -o -q dependency:build-classpath -Dmdep.outputFile=/dev/stdout)"
# 1. flow phase (LOCAL + flow hashes are written before the comparator reads anything)
java -Xmx5g -Dccdr.root="$ROOT" -cp "$CP" mathematics.jordan.Session89Export "$ROOT" flow
# 2. comparator phase (verifies the frozen LOCAL 3/3 and flow 144/144 hashes first)
java -Xmx5g -Dccdr.root="$ROOT" -cp "$CP" mathematics.jordan.Session89Export "$ROOT" comparator
cd "$ROOT"
python3 tools/session89/check_independent89.py
python3 tools/session89/verify_session89.py
# 3. Maven (focused, then regression)
(cd groupimp && mvn -o test "-Dtest=Session89CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest" -DargLine="-Xmx5g -Dccdr.root=$ROOT")
(cd groupimp && mvn -o test "-Dtest=Session7*CriticalDerivationTest,Session8*CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest" -DargLine="-Xmx5g -Dccdr.root=$ROOT")
# 4. Lean (core only)
if command -v lean >/dev/null; then for f in formal/session89/*.lean; do lean "$f"; done; else echo "lean not installed: formal certificates NOT_CHECKED"; fi
git diff --exit-code -- docs/audit/evidence/session89/TASK6191_PLUS_LOCAL_HASHES.json docs/audit/evidence/session89/TASK6191_PLUS_FLOW_OUTPUTS.json && echo "hashes reproduced"
