#!/usr/bin/env python3
"""Session 74 pre-registration ledger (prompt section 0.8, T3651): hashes every principle file in docs/audit/evidence/session74/preregistration/
and writes docs/audit/TASK3641_PLUS_PREREGISTRATION_LEDGER.json. An entry whose hash changed is refused (revisions must be new files).
Usage: python3 tools/session74/preregister.py"""
import datetime, hashlib, json, re, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
DIR = ROOT / "docs/audit/evidence/session74/preregistration"
LED = ROOT / "docs/audit/TASK3641_PLUS_PREREGISTRATION_LEDGER.json"
old = {e["id"]: e for e in json.loads(LED.read_text())["entries"]} if LED.exists() else {}
entries = []
for f in sorted(DIR.glob("*.md")):
    pid = f.stem; txt = f.read_text(); h = hashlib.sha256(f.read_bytes()).hexdigest()
    if pid in old and old[pid]["sha256"] != h: sys.exit("refused: %s changed after registration" % pid)
    m = re.search(r"Operation: `([^`]+)`; tasks: ([^.]+)\.", txt)
    entries.append({"id": pid, "file": str(f.relative_to(ROOT)), "sha256": h, "operation": m.group(1), "tasks": [t.strip() for t in m.group(2).split(",")],
                    "registered_utc": old.get(pid, {}).get("registered_utc") or datetime.datetime.now(datetime.timezone.utc).strftime("%Y-%m-%dT%H:%M:%SZ"),
                    "disclosure": "infrastructure (Session 69-73 carriers, frame, Peirce, Phi invariance, Block B outputs at base 5878683) computed before registration; no selection outcome evaluated"})
LED.write_text(json.dumps({"session": 74, "protocol": "section 0.8 two-commit", "entries": entries}, indent=1) + "\n")
print("ledger:", len(entries), "entries", [e["id"] + ":" + e["sha256"][:12] for e in entries])
