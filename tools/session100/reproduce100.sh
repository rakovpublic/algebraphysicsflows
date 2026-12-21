#!/usr/bin/env bash
# Session 100 reproduction (T8224). Run from the repository root:
#   bash tools/session100/reproduce100.sh            # checker -> writer -> verifier -> writer -> verifier (fixpoint on committed evidence)
#   bash tools/session100/reproduce100.sh --export   # first regenerate evidence100.json through DAOModuleFlow (Maven offline compile + exporter)
# Needs JDK 17 and Maven 3 for --export (offline, dependencies in ~/.m2) and Python 3 (standard library) for the rest.
# Exit 0 only if the independent checker and the verifier pass and the regenerated documents equal the committed ones.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"; cd "$ROOT"
EV=docs/audit/evidence/session100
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
  OUTD="$(mktemp -d)"; javac -nowarn -cp "$CP" -d "$OUTD" tools/session100/java/Session100Export.java
  java -cp "$OUTD:$CP" Session100Export "$EV/evidence100.json" 2> "$OUTD/export.err" | tail -1
  ms="$(sed -n 's/^export_ms \([0-9]*\)$/\1/p' "$OUTD/export.err" | tail -1)"
  printf '{"export_ms": %s, "note": "wall-clock telemetry kept outside evidence100.json so the evidence is deterministic"}\n' "${ms:-null}" > "$EV/TELEMETRY100.json"
fi
python3 tools/session100/check_independent100.py
python3 tools/coverage_store.py check
python3 tools/session100/write_session100.py
python3 tools/session100/verify_session100.py || true
python3 tools/session100/write_session100.py
python3 tools/session100/verify_session100.py
git diff --quiet -- SESSION100_REPORT_T8061_PLUS.md SESSION100_HANDOFF.md docs/audit "$EV" ":!$EV/TELEMETRY100.json" \
  && echo "reproduce100: regenerated tree equals the committed tree" \
  || { echo "reproduce100: regenerated files differ from the committed tree:"; git diff --stat -- SESSION100_REPORT_T8061_PLUS.md SESSION100_HANDOFF.md docs/audit "$EV" ":!$EV/TELEMETRY100.json"; exit 1; }
