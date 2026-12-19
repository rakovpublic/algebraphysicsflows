#!/usr/bin/env bash
# Session 93 reproduction (T7031), from a clean checkout of the Session 93 ref. Requires JDK 17 + Maven 3.9 (offline repository populated), Python 3 with sympy;
# Lean 4.15 core optional (LEAN=/path/to/lean). Regenerates every deterministic Session 93 artefact; elapsed_ms in OPS_ROWS and timings in TELEMETRY differ run to run.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
cd "$ROOT/groupimp"
mvn -o -q compile
# 1. evidence: every registered Session 93 operation, computed T-verdicts, layers, arrows -> TASK6871_PLUS_OPS_ROWS.json
java -Xmx5g -cp target/classes mathematics.jordan.Session93Export "$ROOT"
cd "$ROOT"
python3 - <<'PY'
import json, subprocess
new = json.load(open("docs/audit/evidence/session93/TASK6871_PLUS_OPS_ROWS.json"))
old = json.loads(subprocess.run(["git", "show", "HEAD:docs/audit/evidence/session93/TASK6871_PLUS_OPS_ROWS.json"], capture_output=True, text=True).stdout)
for k in ("ops", "verdicts", "layers", "arrows", "nonclaims"):
    print(k, "identical" if new[k] == old[k] else "DIFFERENT")
PY
# 2. independent recomputation
python3 tools/session93/check_independent93.py
# 3. Lean (core only): certificates must check, every negative control must fail
LEAN="${LEAN:-lean}"; if command -v "$LEAN" >/dev/null; then (cd formal/session93 && "$LEAN" S93Certificates.lean && ! "$LEAN" S93NegativeControl1.lean && ! "$LEAN" S93NegativeControl2.lean && ! "$LEAN" S93NegativeControl3.lean); else echo "lean not installed: formal certificates NOT_CHECKED"; fi
# 4. Maven: focused, then S70-S93 in chunks (driver records surefire XML under REG)
REG="${REG:-/tmp/s93reg}"; mkdir -p "$REG"; : > "$REG/summary.txt"
run() { s=$(date +%s); rm -rf groupimp/target/surefire-reports; (cd groupimp && mvn -o test "-Dtest=$2" -DargLine=-Xmx5g -DfailIfNoTests=false > "$REG/$1.log" 2>&1) && ec=0 || ec=$?; echo "$1|$2|$ec|$(( $(date +%s) - s ))" >> "$REG/summary.txt"; mkdir -p "$REG/$1"; cp groupimp/target/surefire-reports/*.xml "$REG/$1/" 2>/dev/null || true; }
run focused "Session93CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest"
run s70_79 "$(printf 'Session7%dCriticalDerivationTest,' 0 1 2 3 4 5 6 7 8 9 | sed 's/,$//')"
run s80_86 "$(printf 'Session8%dCriticalDerivationTest,' 0 1 2 3 4 5 6 | sed 's/,$//')"
run s88_93 "Session88CriticalDerivationTest,Session89CriticalDerivationTest,Session90CriticalDerivationTest,Session91CriticalDerivationTest,Session92CriticalDerivationTest,Session93CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest"
run all1880 "ConcreteAlgebrasTest#all1880RegisteredOperationsReturnIndependentExpectedValues"
echo DONE >> "$REG/summary.txt"
# 5. telemetry, documents from JSON, verifier (regenerates the documents and compares; mutation suite)
python3 tools/session93/telemetry93.py --reg "$REG" --lean "$LEAN"
python3 tools/session93/write_session93.py
python3 tools/session93/verify_session93.py
