#!/usr/bin/env bash
# Session 98 reproduction (T7887, T7888). Run from the repository root:
#   bash tools/session98/reproduce98.sh            # checker -> writer -> verifier -> writer -> verifier (fixpoint on committed evidence)
#   bash tools/session98/reproduce98.sh --export   # first regenerate evidence98.json through DAOModuleFlow (Maven offline compile + exporter)
#   bash tools/session98/reproduce98.sh --quick    # independent checker in quick mode (skips S_6 and E8 3875; the verifier then reports F3)
# Needs JDK 17 and Maven 3 for --export (offline, dependencies in ~/.m2) and Python 3 (standard library) for the rest.
# Exit 0 only if the independent checker and the verifier pass and the regenerated documents equal the committed ones.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"; cd "$ROOT"
EV=docs/audit/evidence/session98; Q=""
for a in "$@"; do [[ "$a" == "--quick" ]] && Q="--quick"; done
if [[ " $* " == *" --export "* ]]; then
  ( cd groupimp && mvn -o -q compile )
  CP="groupimp/target/classes:$(python3 - <<'PY'
import os, xml.etree.ElementTree as ET
ns = {"m": "http://maven.apache.org/POM/4.0.0"}; repo = os.path.expanduser("~/.m2/repository"); out = []
for d in ET.parse("groupimp/pom.xml").getroot().findall("m:dependencies/m:dependency", ns):
    g, a, v, sc = (d.findtext("m:" + k, None, ns) for k in ("groupId", "artifactId", "version", "scope"))
    if sc not in ("test", "provided") and v and "${" not in v: out.append(os.path.join(repo, *g.split("."), a, v, f"{a}-{v}.jar"))
print(":".join(out))
PY
)"
  OUTD="$(mktemp -d)"; javac -nowarn -cp "$CP" -d "$OUTD" tools/session98/java/Session98Export.java
  java -cp "$OUTD:$CP" Session98Export "$EV/evidence98.json" 2> "$OUTD/export.err" | tail -1
  ms="$(sed -n 's/^export_ms \([0-9]*\)$/\1/p' "$OUTD/export.err" | tail -1)"
  printf '{"export_ms": %s, "note": "wall-clock telemetry kept outside evidence98.json so the evidence is deterministic"}\n' "${ms:-null}" > "$EV/TELEMETRY98.json"
fi
python3 tools/session98/check_independent98.py $Q
python3 tools/coverage_store.py check
( cd tools/session98 && python3 write_session98.py )
python3 tools/session98/verify_session98.py || true
( cd tools/session98 && python3 write_session98.py )
python3 tools/session98/verify_session98.py
git diff --quiet -- SESSION98_REPORT_T7721_PLUS.md SESSION98_HANDOFF.md docs/audit "$EV" ":!$EV/TELEMETRY98.json" \
  && echo "reproduce98: regenerated tree equals the committed tree" \
  || { echo "reproduce98: regenerated files differ from the committed tree:"; git diff --stat -- SESSION98_REPORT_T7721_PLUS.md SESSION98_HANDOFF.md docs/audit "$EV" ":!$EV/TELEMETRY98.json"; exit 1; }
