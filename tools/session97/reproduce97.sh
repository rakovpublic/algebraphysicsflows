#!/usr/bin/env bash
# Session 97 reproduction (T7714). Run from the repository root:
#   bash tools/session97/reproduce97.sh            # checker -> writer -> verifier -> writer -> verifier (fixpoint on committed evidence)
#   bash tools/session97/reproduce97.sh --export   # first regenerate evidence97.json through the typed flows (Maven offline compile + exporter)
# Needs JDK 8+ and Maven 3 for --export (offline, dependencies already in ~/.m2) and Python 3 (standard library) for the rest.
# Exit status 0 only if the independent checker and the verifier pass and the regenerated documents equal the committed ones.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"; cd "$ROOT"
EV=docs/audit/evidence/session97
if [[ "${1:-}" == "--export" ]]; then
  ( cd groupimp && mvn -o -q compile )
  # runtime classpath = compiled classes + the compile-scope jars declared in groupimp/pom.xml, resolved in the local Maven repository (no dependency plugin needed offline)
  CP="groupimp/target/classes:$(python3 - <<'PY'
import os, xml.etree.ElementTree as ET
ns = {"m": "http://maven.apache.org/POM/4.0.0"}; repo = os.path.expanduser("~/.m2/repository"); out = []
for d in ET.parse("groupimp/pom.xml").getroot().findall("m:dependencies/m:dependency", ns):
    g, a, v, sc = (d.findtext("m:" + k, None, ns) for k in ("groupId", "artifactId", "version", "scope"))
    if sc not in ("test", "provided"): out.append(os.path.join(repo, *g.split("."), a, v, f"{a}-{v}.jar"))
print(":".join(out))
PY
)"
  OUTD="$(mktemp -d)"; javac -nowarn -cp "$CP" -d "$OUTD" tools/session97/java/Session97Export.java
  java -cp "$OUTD:$CP" Session97Export "$EV/evidence97.json" 2> "$OUTD/export.err" | tail -1
  ms="$(sed -n 's/^export_ms \([0-9]*\)$/\1/p' "$OUTD/export.err" | tail -1)"
  printf '{"export_ms": %s, "note": "wall-clock telemetry kept outside evidence97.json so the evidence is deterministic"}\n' "${ms:-null}" > "$EV/TELEMETRY97.json"
fi
python3 tools/session97/check_independent97.py "$EV/evidence97.json" --out "$EV/CHECK_INDEPENDENT97.json"
( cd tools/session97 && python3 write_session97.py )
python3 tools/session97/verify_session97.py || true
( cd tools/session97 && python3 write_session97.py )
python3 tools/session97/verify_session97.py
git diff --quiet -- SESSION97_REPORT_T7551_PLUS.md SESSION97_HANDOFF.md docs/audit "$EV" ":!$EV/TELEMETRY97.json" \
  && echo "reproduce97: regenerated tree equals the committed tree" \
  || { echo "reproduce97: regenerated files differ from the committed tree:"; git diff --stat -- SESSION97_REPORT_T7551_PLUS.md SESSION97_HANDOFF.md docs/audit "$EV" ":!$EV/TELEMETRY97.json"; exit 1; }
