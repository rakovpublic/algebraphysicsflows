#!/usr/bin/env python3
"""Session 78 pre-registration ledger (prompt section 0.9, S78-PREREG): hashes every principle file in docs/audit/evidence/session78/preregistration/
(*.md principles and the register v13 adoption snapshot), the verbatim prompt, AUTHOR_DECISIONS_S78.json, STRUCTURAL_MODE_S78.md, Decision Packet v11 and the
tree reconciliation, and writes docs/audit/TASK4321_PLUS_PREREGISTRATION_LEDGER.json. An entry whose hash changed is refused (revisions must be new files).
Administrative only; contains no mathematics and no Session 78 result assumption. Usage: python3 tools/session78/preregister.py"""
import datetime, hashlib, json, re, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
DIR = ROOT / "docs/audit/evidence/session78/preregistration"
LED = ROOT / "docs/audit/TASK4321_PLUS_PREREGISTRATION_LEDGER.json"
S77 = ROOT / "docs/audit/TASK4151_PLUS_PREREGISTRATION_LEDGER.json"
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
                    "disclosure": "infrastructure (Session 69-77 objects, audit L1-L10, prompt expectations) known before registration; no Session 78 statistic evaluated"})
for pid, rel in (("REGISTER_V13_ADOPTION", "docs/audit/evidence/session78/preregistration/REGISTER_V13_ADOPTION.json"), ("AUTHOR_DECISIONS_S78", "docs/audit/AUTHOR_DECISIONS_S78.json"),
                 ("STRUCTURAL_MODE_S78", "docs/audit/STRUCTURAL_MODE_S78.md"), ("DECISION_PACKET_V11", "docs/audit/TASK4321_PLUS_AUTHOR_DECISION_PACKET.md"),
                 ("TREE_RECONCILIATION_S77", "docs/audit/evidence/session78/TREE_RECONCILIATION_S77.md"), ("PROMPT_S78", "docs/prompts/SESSION78_PROMPT_T4321-T4490.md")):
    s = h(ROOT / rel)
    if pid in old and old[pid]["sha256"] != s: sys.exit("refused: %s changed after registration" % pid)
    entries.append({"id": pid, "kind": "administrative", "file": rel, "sha256": s, "registered_utc": old.get(pid, {}).get("registered_utc") or now})
anc = []
if S77.exists():
    for e in json.loads(S77.read_text())["entries"]:
        anc.append({"id": e["id"], "session": 77, "sha256": e["sha256"], "ancestor_commit": "58f39808 (S77-PREREG, reachable via second parent cd82deed of S78-PREREG)",
                    "file_matches": (ROOT / e["file"]).exists() and h(ROOT / e["file"]) == e["sha256"]})
LED.write_text(json.dumps({"session": 78, "protocol": "section 0.9: single pre-registration commit S78-PREREG then results commit S78-RESULTS",
                           "base": "f4cdfe2273911aa6317d2e5d37b75730274c70df", "session77_tip_merged": "cd82deed32df3bdc7bd0b67a914ef0b5cf2a9637",
                           "results": "none (pre-registration only)", "immutable": True, "entries": entries, "ancestor_registrations": anc}, indent=1) + "\n")
print("ledger:", len(entries), "entries", [e["id"] + ":" + e["sha256"][:12] for e in entries], "; S77 ancestors", len(anc), "all match:", all(a["file_matches"] for a in anc))
