#!/usr/bin/env bash
# Session 100 Maven driver (T8220): offline, one JVM at a time, chunked; records surefire XML and one summary line per chunk under $REG.
# CHUNKS="focused s97" restricts the run to the named chunks. all1880 carries the pre-existing NPE (ConcreteAlgebrasTest, documented since S91).
set -uo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"; cd "$ROOT"
REG="${REG:-/tmp/s100reg}"; mkdir -p "$REG"; : > "$REG/summary.txt"
run() { [[ -n "${CHUNKS:-}" && " $CHUNKS " != *" $1 "* ]] && return 0; s=$(date +%s); rm -rf groupimp/target/surefire-reports; (cd groupimp && mvn -o test "-Dtest=$2" -DargLine=-Xmx5g -DfailIfNoTests=false > "$REG/$1.log" 2>&1) && ec=0 || ec=$?; echo "$1|$2|$ec|$(( $(date +%s) - s ))" >> "$REG/summary.txt"; mkdir -p "$REG/$1"; cp groupimp/target/surefire-reports/*.xml "$REG/$1/" 2>/dev/null || true; cp groupimp/target/session100-evidence.jsonl "$REG/" 2>/dev/null || true; }
run focused "Session100CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest+registersConcreteLegacyAlgebrasAndKeepsInstancesIsolated"
run s99 "Session99CriticalDerivationTest"
run s98 "Session98CriticalDerivationTest,Session98AdapterHashTest"
run s97 "Session97CriticalDerivationTest,Session97AdapterHashTest"
run s96 "Session96CriticalDerivationTest"
run s95 "Session95CriticalDerivationTest"
run s94 "Session94CriticalDerivationTest"
run s88_93 "Session88CriticalDerivationTest,Session89CriticalDerivationTest,Session90CriticalDerivationTest,Session91CriticalDerivationTest,Session92CriticalDerivationTest,Session93CriticalDerivationTest"
run s80_86 "$(printf 'Session8%dCriticalDerivationTest,' 0 1 2 3 4 5 6 | sed 's/,$//')"
run s70_79 "$(printf 'Session7%dCriticalDerivationTest,' 0 1 2 3 4 5 6 7 8 9 | sed 's/,$//')"
run all1880 "ConcreteAlgebrasTest#all1880RegisteredOperationsReturnIndependentExpectedValues"
echo DONE >> "$REG/summary.txt"
