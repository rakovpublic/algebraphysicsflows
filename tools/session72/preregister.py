#!/usr/bin/env python3
"""Session 72 pre-registration protocol (section 0.8, T3307): hashes every principle file in docs/audit/evidence/session72/preregistration/
and writes the ledger docs/audit/TASK3301_PLUS_PREREGISTRATION_LEDGER.json. An existing entry whose hash changed is refused (a revised
principle must be a new file). Usage: python3 tools/session72/preregister.py"""
import datetime, hashlib, json, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
DIR = ROOT / "docs/audit/evidence/session72/preregistration"
LED = ROOT / "docs/audit/TASK3301_PLUS_PREREGISTRATION_LEDGER.json"
OPS = {"PR-SH-0": ("ExceptionalJordanPair(Q(i)).ejp-selection-class-72", ["T3316", "T3317", "T3318", "T3331", "T3332", "T3337"]),
       "PR-P1-1": ("CCDRFinitePath.spectral-moments-72", ["T3325", "T3326", "T3429"]),
       "PR-DT-1": ("ExceptionalJordanPair(Q(i)).ejp-doublet-triplet-72", ["T3346", "T3347", "T3348", "T3349"])}
old = {e["id"]: e for e in json.loads(LED.read_text())["entries"]} if LED.exists() else {}
entries = []
for f in sorted(DIR.glob("*.md")):
    pid = f.stem; h = hashlib.sha256(f.read_bytes()).hexdigest()
    if pid in old and old[pid]["sha256"] != h: sys.exit("refused: %s changed after registration (register a new principle instead)" % pid)
    op, tasks = OPS.get(pid, ("-", []))
    entries.append({"id": pid, "file": str(f.relative_to(ROOT)), "sha256": h, "operation": op, "tasks": tasks,
                    "registered_utc": old.get(pid, {}).get("registered_utc") or datetime.datetime.now(datetime.timezone.utc).strftime("%Y-%m-%dT%H:%M:%SZ"),
                    "note": "registered after exploratory development probes of the operation (disclosed in the file)"})
LED.write_text(json.dumps({"session": 72, "protocol": "section 0.8", "entries": entries}, indent=1) + "\n")
print("ledger:", len(entries), "entries", [e["id"] + ":" + e["sha256"][:12] for e in entries])
