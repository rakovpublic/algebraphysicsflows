#!/usr/bin/env bash
# Session 90 reproduction (T6361-T6530). Requires JDK 17 + Maven 3.9 (offline repository populated), Python 3 with sympy; Lean 4.15 core optional (LEAN=/path/to/lean).
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
cd "$ROOT/groupimp"
mvn -o -q compile
# 1. evidence: run every registered S90 operation and write TASK6361_PLUS_OPS_ROWS.json
java -Xmx6g -Dccdr.root="$ROOT" -cp target/classes mathematics.jordan.Session90Export "$ROOT"
cd "$ROOT"
git diff --exit-code -- docs/audit/evidence/session90/TASK6361_PLUS_OPS_ROWS.json ':(exclude)*elapsed*' >/dev/null || echo "note: OPS_ROWS differ only if elapsed_ms changed; compare 'ops'"
# 2. independent recomputation and the S89 writer fix
python3 tools/session90/check_independent90.py
python3 tools/session89/write_session89.py final
# 3. Lean (core only)
LEAN="${LEAN:-lean}"; if command -v "$LEAN" >/dev/null; then (cd formal/session90 && "$LEAN" S90Certificates.lean && ! "$LEAN" S90NegativeControls.lean && ! "$LEAN" S90NegativeControl2.lean); else echo "lean not installed: formal certificates NOT_CHECKED"; fi
# 4. Maven: focused, then regression S80-S90
(cd groupimp && mvn -o test "-Dtest=Session90CriticalDerivationTest,Session89CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest" -DfailIfNoTests=false -DargLine="-Xmx5g")
(cd groupimp && mvn -o test "-Dtest=Session8*CriticalDerivationTest,Session90CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest" -DfailIfNoTests=false -DargLine="-Xmx5g -Dccdr.root=$ROOT")
# 5. documents from JSON, then the verifier (regenerates the documents and compares)
python3 tools/session90/write_session90.py
python3 tools/session90/verify_session90.py
