#!/usr/bin/env python3
"""Session 80 pre-registration ledger (S80-PREREG): hashes every preregistration file and administrative input and writes
docs/audit/TASK4661_PLUS_PREREGISTRATION_LEDGER.json. An entry whose hash changed is refused (revisions must be new files with new ids).
Administrative only; contains no mathematics and no Session 80 result. Usage: python3 tools/session80/preregister.py"""
import datetime, hashlib, json, re, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
LED = ROOT / "docs/audit/TASK4661_PLUS_PREREGISTRATION_LEDGER.json"
S79 = ROOT / "docs/audit/TASK4491_PLUS_PREREGISTRATION_LEDGER.json"
old = {e["id"]: e for e in json.loads(LED.read_text())["entries"]} if LED.exists() else {}
now = datetime.datetime.now(datetime.timezone.utc).strftime("%Y-%m-%dT%H:%M:%SZ")
def h(p): return hashlib.sha256(p.read_bytes()).hexdigest()
files = [ROOT / "docs/audit/PR-SELP-1.md", ROOT / "docs/audit/PR-NATSRC-1.md"] + sorted((ROOT / "docs/audit/evidence/session80/preregistration").glob("*.md"))
entries = []
for f in files:
    pid = f.stem; txt = f.read_text(); s = h(f)
    if pid in old and old[pid]["sha256"] != s: sys.exit("refused: %s changed after registration" % pid)
    m = re.search(r"Operation: (.+?); tasks: ([^\n]+?)\.\n", txt)
    entries.append({"id": pid, "kind": "principle", "file": str(f.relative_to(ROOT)), "sha256": s, "operations": re.findall(r"`([^`]+)`", m.group(1)),
                    "tasks": [t.strip() for t in m.group(2).split(",")], "registered_utc": old.get(pid, {}).get("registered_utc") or now,
                    "disclosure": "Session 69-79 objects and results and the author-revised prompt known; planning expectations E1-E3 recorded in PR-SELP-1; no Session 80 statistic evaluated"})
for pid, rel in (("AUTHOR_DECISIONS_S80", "docs/audit/AUTHOR_DECISIONS_S80.json"), ("PROMPT_S80", "docs/prompts/SESSION80_PROMPT_T4661-T4830.md"),
                 ("TREE_RECONCILIATION_S79", "docs/audit/evidence/session80/TREE_RECONCILIATION_S79.md"),
                 ("PR-TS-1", "docs/audit/evidence/session79/preregistration/PR-TS-1.md"), ("S79_PREMISE_CLASSES", "docs/audit/TASK4491_PLUS_PREMISE_CLASSES.json")):
    s = h(ROOT / rel)
    if pid in old and old[pid]["sha256"] != s: sys.exit("refused: %s changed after registration" % pid)
    entries.append({"id": pid, "kind": "administrative" if not pid.startswith(("PR-TS", "S79")) else "historical_immutable", "file": rel, "sha256": s, "registered_utc": old.get(pid, {}).get("registered_utc") or now})
anc = []
if S79.exists():
    for e in json.loads(S79.read_text())["entries"]:
        anc.append({"id": e["id"], "session": 79, "sha256": e["sha256"], "ancestor_commit": "83fc4a0b (S79-PREREG, reachable via second parent bb9e8c57 of S80-PREREG)",
                    "file_matches": (ROOT / e["file"]).exists() and h(ROOT / e["file"]) == e["sha256"]})
LED.write_text(json.dumps({"session": 80, "protocol": "single pre-registration commit S80-PREREG, strict ancestor of S80-RESULTS and S80-VERIFY",
                           "base": "f34352b94e32866890e57d7ec3b4e760120d3632", "session79_tip_merged": "bb9e8c57e4c7f2dd808f776bd8ab90a2502dff0e",
                           "results": "none (pre-registration only)", "immutable": True, "entries": entries, "ancestor_registrations": anc}, indent=1) + "\n")
print("ledger:", len(entries), "entries; S79 ancestors", len(anc), "all match:", all(a["file_matches"] for a in anc))
