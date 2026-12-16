#!/usr/bin/env bash
# Session 71 T3141-T3142: the single budgeted P1 Dirac-stack tool run (outside surefire). Profiles each stack operation (wall time, peak heap,
# result size) and caches the exact results content-addressed (SHA-256) in docs/audit/evidence/session71/p1_stack_cache.
# Usage (repository root, after `mvn -o -q -f groupimp/pom.xml -DskipTests test-compile`):
#   CP=<dependency classpath> tools/session71/run_p1_stack.sh [budget-seconds]
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"; cd "$ROOT"
BUDGET="${1:-1800}"; OUT=docs/audit/evidence/session71; mkdir -p "$OUT/p1_stack_cache"
CLASSPATH_ALL="groupimp/target/classes${CP:+:$CP}"
START=$(date -u +%FT%TZ); T0=$(date +%s)
set +e; java ${JAVA_OPTS:--Xmx3g} -cp "$CLASSPATH_ALL" mathematics.topology.Session71P1 "$OUT/p1_stack_cache" "$BUDGET" > "$OUT/p1_stack_run.log" 2>&1; RC=$?; set -e
T1=$(date +%s)
printf 'command: java -Xmx3g -cp groupimp/target/classes:<deps> mathematics.topology.Session71P1 %s %s\nstart_utc: %s\nexit: %s\nelapsed_s: %s\n' "$OUT/p1_stack_cache" "$BUDGET" "$START" "$RC" "$((T1-T0))" > "$OUT/p1_stack_run.meta"
cat "$OUT/p1_stack_run.meta"; exit $RC
