#!/usr/bin/env bash
# Session 99 reproduction (T8057). Run from the repository root:
#   bash tools/session99/reproduce99.sh            # checker -> writer -> verifier -> writer -> verifier (fixpoint on committed evidence)
#   bash tools/session99/reproduce99.sh --export   # first regenerate evidence99.json through DAOModuleFlow (Maven offline compile + exporter)
# Needs JDK 17 and Maven 3 for --export (offline, dependencies in ~/.m2) and Python 3 (standard library) for the rest.
# Exit 0 only if the independent checker and the verifier pass and the regenerated documents equal the committed ones.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"; cd "$ROOT"
EV=docs/audit/evidence/session99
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
  OUTD="$(mktemp -d)"; javac -nowarn -cp "$CP" -d "$OUTD" tools/session99/java/Session99Export.java
  java -cp "$OUTD:$CP" Session99Export "$EV/evidence99.json" 2> "$OUTD/export.err" | tail -1
  ms="$(sed -n 's/^export_ms \([0-9]*\)$/\1/p' "$OUTD/export.err" | tail -1)"
  printf '{"export_ms": %s, "note": "wall-clock telemetry kept outside evidence99.json so the evidence is deterministic"}\n' "${ms:-null}" > "$EV/TELEMETRY99.json"
fi
python3 tools/session99/check_independent99.py
python3 tools/coverage_store.py check
python3 tools/session99/write_session99.py
python3 tools/session99/verify_session99.py || true
python3 tools/session99/write_session99.py
python3 tools/session99/verify_session99.py
git diff --quiet -- SESSION99_REPORT_T7891_PLUS.md SESSION99_HANDOFF.md docs/audit "$EV" ":!$EV/TELEMETRY99.json" \
  && echo "reproduce99: regenerated tree equals the committed tree" \
  || { echo "reproduce99: regenerated files differ from the committed tree:"; git diff --stat -- SESSION99_REPORT_T7891_PLUS.md SESSION99_HANDOFF.md docs/audit "$EV" ":!$EV/TELEMETRY99.json"; exit 1; }
