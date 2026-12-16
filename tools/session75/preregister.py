#!/usr/bin/env python3
"""Session 75 pre-registration ledger (prompt section 0.8, S75-PREREG): hashes every principle file in docs/audit/evidence/session75/preregistration/
and writes docs/audit/TASK3811_PLUS_PREREGISTRATION_LEDGER.json. An entry whose hash changed is refused (revisions must be new files).
The Session 74 ancestor registration PR-P7-LIN (sha256 6b869384...) is carried by reference only; it is read from the Session 74 ledger if present and never rewritten.
Usage: python3 tools/session75/preregister.py"""
import datetime, hashlib, json, re, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
DIR = ROOT / "docs/audit/evidence/session75/preregistration"
LED = ROOT / "docs/audit/TASK3811_PLUS_PREREGISTRATION_LEDGER.json"
S74 = ROOT / "docs/audit/TASK3641_PLUS_PREREGISTRATION_LEDGER.json"
S74_PR_P7_LIN = "6b86938484a73d922b9c0706b05b9c4e5aeb74913026f496e2de0aa9eddd3b22"
old = {e["id"]: e for e in json.loads(LED.read_text())["entries"]} if LED.exists() else {}
entries = []
for f in sorted(DIR.glob("*.md")):
    pid = f.stem; txt = f.read_text(); h = hashlib.sha256(f.read_bytes()).hexdigest()
    if pid in old and old[pid]["sha256"] != h: sys.exit("refused: %s changed after registration" % pid)
    m = re.search(r"Operation: `([^`]+)`; tasks: ([^.]+)\.", txt)
    entries.append({"id": pid, "file": str(f.relative_to(ROOT)), "sha256": h, "operation": m.group(1), "tasks": [t.strip() for t in m.group(2).split(",")],
                    "registered_utc": old.get(pid, {}).get("registered_utc") or datetime.datetime.now(datetime.timezone.utc).strftime("%Y-%m-%dT%H:%M:%SZ"),
                    "disclosure": "infrastructure (Session 69-74 carriers, frame, Peirce values T3733, Phi, external audit H5/H6 exploratory statements) known before registration; no Session 75 statistic evaluated"})
anc = {"id": "PR-P7-LIN", "session": 74, "sha256": S74_PR_P7_LIN, "ancestor_commit": "5f3898e7 (Session 74 prereg, recovered from session74.bundle)",
       "ledger_present_in_tree": S74.exists(), "note": "historical registration carried by reference; not rewritten, no new hash substituted"}
if S74.exists():
    e74 = {e["id"]: e for e in json.loads(S74.read_text())["entries"]}
    anc["ledger_match"] = e74.get("PR-P7-LIN", {}).get("sha256") == S74_PR_P7_LIN
LED.write_text(json.dumps({"session": 75, "protocol": "section 0.8: single pre-registration commit S75-PREREG then results commit S75-RESULTS",
                           "base": "55cbaaf85eac898826df017572fca6004465364f", "results": "none (pre-registration only)", "entries": entries, "ancestor_registrations": [anc]}, indent=1) + "\n")
print("ledger:", len(entries), "entries", [e["id"] + ":" + e["sha256"][:12] for e in entries])
