#!/usr/bin/env bash
# Session 95 reproduction (T7370), from a clean checkout of the Session 95 ref. Requires JDK 17 + Maven 3.9 (offline repository populated), Python 3 (standard library only for the
# independent checker); Lean 4.15 core optional (LEAN=/path/to/lean). Regenerates every deterministic Session 95 artefact; elapsed_ms in OPS_ROWS and timings in TELEMETRY differ run to run.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
cd "$ROOT"
python3 tools/coverage_store.py check                       # Rule 116: sharded coverage manifest assembles to the legacy bytes
python3 tools/session95/rule121_scan.py                     # Rule 121: no literal arguments in starred t.row calls
cd "$ROOT/groupimp"
mvn -o -q compile
CP="target/classes:$(mvn -o -q dependency:build-classpath -Dmdep.outputFile=/dev/stdout)"
# 1. evidence: every registered Session 95 operation, computed T-verdicts, layers, arrows -> TASK7211_PLUS_OPS_ROWS.json (~17 min; the joint census is ~16 min)
java -Xmx6g -cp "$CP" mathematics.jordan.Session95Export "$ROOT"
cd "$ROOT"
python3 - <<'PY'
import json, subprocess
new = json.load(open("docs/audit/evidence/session95/TASK7211_PLUS_OPS_ROWS.json"))
old = json.loads(subprocess.run(["git", "show", "HEAD:docs/audit/evidence/session95/TASK7211_PLUS_OPS_ROWS.json"], capture_output=True, text=True).stdout)
for k in ("verdicts", "layers", "arrows", "nonclaims"):
    print(k, "identical" if new[k] == old[k] else "DIFFERENT")
PY
# 2. independent recomputation (exact rationals, standard library)
python3 tools/session95/check_independent95.py
# 3. Lean (core only): certificates must check, every negative control must fail
python3 tools/session95/lean95.py
LEAN="${LEAN:-lean}"; if command -v "$LEAN" >/dev/null; then (cd formal/session95 && "$LEAN" S95Certificates.lean && ! "$LEAN" S95NegativeControl1.lean && ! "$LEAN" S95NegativeControl2.lean && ! "$LEAN" S95NegativeControl3.lean); else echo "lean not installed: formal certificates NOT_CHECKED"; fi
# 4. Maven: focused, then S94 and S70-S93 in chunks, then all1880 (one JVM at a time)
REG="${REG:-/tmp/s95reg}" bash tools/session95/regression95.sh
# 5. telemetry, documents from JSON, verifier (fixpoint and mutation suite). Release checks (archive95.py, make_public_delta.py, check_public_tree.py) write into /tmp/s95/release.
python3 tools/session95/telemetry95.py --reg "${REG:-/tmp/s95reg}" --lean "$LEAN"
python3 tools/session95/write_session95.py
python3 tools/session95/verify_session95.py
