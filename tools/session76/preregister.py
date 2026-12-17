#!/usr/bin/env python3
"""Session 76 pre-registration ledger (prompt section 0.8, S76-PREREG): hashes every principle file in docs/audit/evidence/session76/preregistration/
(*.md principles and the register v11 adoption snapshot), the verbatim prompt and the canonical AUTHOR_DECISIONS_S76.json, and writes
docs/audit/TASK3981_PLUS_PREREGISTRATION_LEDGER.json. An entry whose hash changed is refused (revisions must be new files). Administrative only; no mathematics.
Usage: python3 tools/session76/preregister.py"""
import datetime, hashlib, json, re, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
DIR = ROOT / "docs/audit/evidence/session76/preregistration"
LED = ROOT / "docs/audit/TASK3981_PLUS_PREREGISTRATION_LEDGER.json"
S75 = ROOT / "docs/audit/TASK3811_PLUS_PREREGISTRATION_LEDGER.json"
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
                    "disclosure": "infrastructure (Session 69-75 carriers, frame, Session 75 sector spectra, audit J1-J8) known before registration; no Session 76 statistic evaluated"})
for pid, rel in (("REGISTER_V11_ADOPTION", "docs/audit/evidence/session76/preregistration/REGISTER_V11_ADOPTION.json"), ("AUTHOR_DECISIONS_S76", "docs/audit/AUTHOR_DECISIONS_S76.json"),
                 ("PROMPT_S76", "docs/prompts/SESSION76_PROMPT_T3981-T4150.md")):
    s = h(ROOT / rel)
    if pid in old and old[pid]["sha256"] != s: sys.exit("refused: %s changed after registration" % pid)
    entries.append({"id": pid, "kind": "administrative", "file": rel, "sha256": s, "registered_utc": old.get(pid, {}).get("registered_utc") or now})
anc = []
if S75.exists():
    for e in json.loads(S75.read_text())["entries"]:
        anc.append({"id": e["id"], "session": 75, "sha256": e["sha256"], "ancestor_commit": "082c1cb2 (S75-PREREG, recovered from session75.bundle; reachable as second parent of S76-PREREG)",
                    "file_matches": (ROOT / e["file"]).exists() and h(ROOT / e["file"]) == e["sha256"]})
LED.write_text(json.dumps({"session": 76, "protocol": "section 0.8: single pre-registration commit S76-PREREG then results commit S76-RESULTS",
                           "base": "ef086728a1b34a1ec28bb0b7097f4746e57461f7", "session75_tip_merged": "4a80296a6ba03df43b61cd1affe89e83b470f0d2",
                           "results": "none (pre-registration only)", "entries": entries, "ancestor_registrations": anc}, indent=1) + "\n")
print("ledger:", len(entries), "entries", [e["id"] + ":" + e["sha256"][:12] for e in entries], "; S75 ancestors", len(anc), "all match:", all(a["file_matches"] for a in anc))
