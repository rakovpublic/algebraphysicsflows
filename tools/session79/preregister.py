#!/usr/bin/env python3
"""Session 79 pre-registration ledger (prompt section 0.9, S79-PREREG): hashes every principle file in docs/audit/evidence/session79/preregistration/
(*.md principles and the register v13 adoption snapshot), the verbatim prompt, AUTHOR_DECISIONS_S79.json, STRUCTURAL_MODE_S79.md, Decision Packet v11 and the
tree reconciliation, and writes docs/audit/TASK4491_PLUS_PREREGISTRATION_LEDGER.json. An entry whose hash changed is refused (revisions must be new files).
Administrative only; contains no mathematics and no Session 79 result assumption. Usage: python3 tools/session79/preregister.py"""
import datetime, hashlib, json, re, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
DIR = ROOT / "docs/audit/evidence/session79/preregistration"
LED = ROOT / "docs/audit/TASK4491_PLUS_PREREGISTRATION_LEDGER.json"
S78 = ROOT / "docs/audit/TASK4321_PLUS_PREREGISTRATION_LEDGER.json"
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
                    "disclosure": "infrastructure (Session 69-78 objects, audit M1-M10, prompt expectations) known before registration; no Session 79 statistic evaluated"})
for pid, rel in (("REGISTER_V14_ADOPTION", "docs/audit/evidence/session79/preregistration/REGISTER_V14_ADOPTION.json"), ("AUTHOR_DECISIONS_S79", "docs/audit/AUTHOR_DECISIONS_S79.json"),
                 ("STRUCTURAL_MODE_S79", "docs/audit/STRUCTURAL_MODE_S79.md"), ("DECISION_PACKET_V12", "docs/audit/TASK4491_PLUS_AUTHOR_DECISION_PACKET.md"),
                 ("TREE_RECONCILIATION_S78", "docs/audit/evidence/session79/TREE_RECONCILIATION_S78.md"), ("PROMPT_S79", "docs/prompts/SESSION79_PROMPT_T4491-T4660.md")):
    s = h(ROOT / rel)
    if pid in old and old[pid]["sha256"] != s: sys.exit("refused: %s changed after registration" % pid)
    entries.append({"id": pid, "kind": "administrative", "file": rel, "sha256": s, "registered_utc": old.get(pid, {}).get("registered_utc") or now})
anc = []
if S78.exists():
    for e in json.loads(S78.read_text())["entries"]:
        anc.append({"id": e["id"], "session": 78, "sha256": e["sha256"], "ancestor_commit": "6ee648fc (S78-PREREG, reachable via second parent 92b6ccbb of S79-PREREG)",
                    "file_matches": (ROOT / e["file"]).exists() and h(ROOT / e["file"]) == e["sha256"]})
LED.write_text(json.dumps({"session": 78, "protocol": "section 0.9: single pre-registration commit S79-PREREG then results commit S79-RESULTS",
                           "base": "a9c0ceb5d54e89d059eb49555f7b260c62f89e5e", "session78_tip_merged": "92b6ccbbb1defb68910c3fb06e77928a5723389d",
                           "results": "none (pre-registration only)", "immutable": True, "entries": entries, "ancestor_registrations": anc}, indent=1) + "\n")
print("ledger:", len(entries), "entries", [e["id"] + ":" + e["sha256"][:12] for e in entries], "; S78 ancestors", len(anc), "all match:", all(a["file_matches"] for a in anc))
