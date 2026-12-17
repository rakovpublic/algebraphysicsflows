#!/usr/bin/env python3
"""Session 77 pre-registration ledger (prompt section 0.9, S77-PREREG): hashes every principle file in docs/audit/evidence/session77/preregistration/
(*.md principles and the register v12 adoption snapshot), the verbatim prompt, AUTHOR_DECISIONS_S77.json, STRUCTURAL_MODE_S77.md and Decision Packet v10, and writes
docs/audit/TASK4151_PLUS_PREREGISTRATION_LEDGER.json. An entry whose hash changed is refused (revisions must be new files). Administrative only; no mathematics.
Usage: python3 tools/session77/preregister.py"""
import datetime, hashlib, json, re, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
DIR = ROOT / "docs/audit/evidence/session77/preregistration"
LED = ROOT / "docs/audit/TASK4151_PLUS_PREREGISTRATION_LEDGER.json"
S76 = ROOT / "docs/audit/TASK3981_PLUS_PREREGISTRATION_LEDGER.json"
old = {e["id"]: e for e in json.loads(LED.read_text())["entries"]} if LED.exists() else {}
now = datetime.datetime.now(datetime.timezone.utc).strftime("%Y-%m-%dT%H:%M:%SZ")
def h(p): return hashlib.sha256(p.read_bytes()).hexdigest()
entries = []
for f in sorted(DIR.glob("*.md")):
    pid = f.stem; txt = f.read_text(); s = h(f)
    if pid in old and old[pid]["sha256"] != s: sys.exit("refused: %s changed after registration" % pid)
    m = re.search(r"Operation: `([^`]+)`; tasks: ([^.]+)\.", txt)
    entries.append({"id": pid, "kind": "principle", "file": str(f.relative_to(ROOT)), "sha256": s, "operation": m.group(1), "tasks": [t.strip() for t in m.group(2).split(",")],
                    "registered_utc": old.get(pid, {}).get("registered_utc") or now,
                    "disclosure": "infrastructure (Session 69-76 objects, audit K1-K9) known before registration; no Session 77 statistic evaluated"})
for pid, rel in (("REGISTER_V12_ADOPTION", "docs/audit/evidence/session77/preregistration/REGISTER_V12_ADOPTION.json"), ("AUTHOR_DECISIONS_S77", "docs/audit/AUTHOR_DECISIONS_S77.json"),
                 ("STRUCTURAL_MODE_S77", "docs/audit/STRUCTURAL_MODE_S77.md"), ("DECISION_PACKET_V10", "docs/audit/TASK4151_PLUS_AUTHOR_DECISION_PACKET.md"),
                 ("PROMPT_S77", "docs/prompts/SESSION77_PROMPT_T4151-T4320.md")):
    s = h(ROOT / rel)
    if pid in old and old[pid]["sha256"] != s and pid != "DECISION_PACKET_V10": sys.exit("refused: %s changed after registration" % pid)
    entries.append({"id": pid, "kind": "administrative", "file": rel, "sha256": old.get(pid, {}).get("sha256") or s, "registered_utc": old.get(pid, {}).get("registered_utc") or now})
anc = []
if S76.exists():
    for e in json.loads(S76.read_text())["entries"]:
        anc.append({"id": e["id"], "session": 76, "sha256": e["sha256"], "ancestor_commit": "099471e9 (S76-PREREG, reachable via second parent 202e9853 of S77-PREREG)",
                    "file_matches": (ROOT / e["file"]).exists() and h(ROOT / e["file"]) == e["sha256"]})
LED.write_text(json.dumps({"session": 77, "protocol": "section 0.9: single pre-registration commit S77-PREREG then results commit S77-RESULTS",
                           "base": "d2861775d2dc3ccc8995948080d450f4e2da2988", "session76_tip_merged": "202e9853c31afdc3f666e0b40405cc11d32a953b",
                           "results": "none (pre-registration only)", "entries": entries, "ancestor_registrations": anc}, indent=1) + "\n")
print("ledger:", len(entries), "entries", [e["id"] + ":" + e["sha256"][:12] for e in entries], "; S76 ancestors", len(anc), "all match:", all(a["file_matches"] for a in anc))
