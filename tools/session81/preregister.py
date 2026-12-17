#!/usr/bin/env python3
"""Session 81 pre-registration ledger (S81-PREREG): hashes every preregistration file and administrative input and writes
docs/audit/TASK4831_PLUS_PREREGISTRATION_LEDGER.json. An entry whose hash changed is refused (revisions must be new files with new ids).
Administrative only; contains no mathematics and no Session 81 result. Usage: python3 tools/session81/preregister.py"""
import datetime, hashlib, json, re, subprocess, sys
from pathlib import Path
ROOT = Path(__file__).resolve().parents[2]
LED = ROOT / "docs/audit/TASK4831_PLUS_PREREGISTRATION_LEDGER.json"
S80 = ROOT / "docs/audit/TASK4661_PLUS_PREREGISTRATION_LEDGER.json"
old = {e["id"]: e for e in json.loads(LED.read_text())["entries"]} if LED.exists() else {}
now = datetime.datetime.now(datetime.timezone.utc).strftime("%Y-%m-%dT%H:%M:%SZ")
def h(p): return hashlib.sha256(p.read_bytes()).hexdigest()
def blob(p): return subprocess.check_output(["git", "hash-object", str(p)], cwd=ROOT, text=True).strip()
DISC = ("Session 69-80 objects/results and the revised Session 81 prompt known; scratch exploration (not committed) of a Fock-space Cl(10) model and of the "
        "published Gresnigt construction preceded this registration; no Session 81 repository operation existed or was run")
entries = []
for f in sorted((ROOT / "docs/audit/evidence/session81/preregistration").glob("*.md")):
    pid = f.stem; txt = f.read_text(); s = h(f)
    if pid in old and old[pid]["sha256"] != s: sys.exit("refused: %s changed after registration" % pid)
    m = re.search(r"Operation: (.+?); tasks: ([^\n]+?)\.\n", txt)
    entries.append({"id": pid, "kind": "principle", "file": str(f.relative_to(ROOT)), "sha256": s, "git_blob": blob(f), "operations": re.findall(r"`([^`]+)`", m.group(1)),
                    "tasks": [t.strip() for t in m.group(2).split(",")], "registered_utc": old.get(pid, {}).get("registered_utc") or now, "disclosure": DISC})
for pid, rel, kind in (("AUTHOR_DECISIONS_S81", "docs/audit/AUTHOR_DECISIONS_S81.json", "administrative"), ("PROMPT_S81", "docs/prompts/SESSION81_PROMPT_T4831-T5000.md", "administrative"),
                       ("TREE_RECONCILIATION_S80", "docs/audit/evidence/session81/TREE_RECONCILIATION_S80.md", "administrative"),
                       ("PR-TS-1", "docs/audit/evidence/session79/preregistration/PR-TS-1.md", "historical_immutable"),
                       ("PR-SELP-1", "docs/audit/PR-SELP-1.md", "historical_immutable"), ("PR-NATSRC-1", "docs/audit/PR-NATSRC-1.md", "historical_immutable"),
                       ("PR-DSTRAT-1", "docs/audit/evidence/session80/preregistration/PR-DSTRAT-1.md", "historical_immutable"),
                       ("PR-FAM-80", "docs/audit/evidence/session80/preregistration/PR-FAM-80.md", "historical_immutable"),
                       ("PR-GATE-15", "docs/audit/evidence/session80/preregistration/PR-GATE-15.md", "historical_immutable"),
                       ("PR-FAM-79", "docs/audit/evidence/session79/preregistration/PR-FAM-79.md", "historical_immutable"),
                       ("S79_PREMISE_CLASSES", "docs/audit/TASK4491_PLUS_PREMISE_CLASSES.json", "historical_immutable"),
                       ("S80_PREMISE_CLASSES", "docs/audit/TASK4661_PLUS_PREMISE_CLASSES.json", "historical_immutable")):
    p = ROOT / rel; s = h(p)
    if pid in old and old[pid]["sha256"] != s: sys.exit("refused: %s changed after registration" % pid)
    entries.append({"id": pid, "kind": kind, "file": rel, "sha256": s, "git_blob": blob(p), "registered_utc": old.get(pid, {}).get("registered_utc") or now})
notes = {"PR-TS-1": "actual path docs/audit/evidence/session79/preregistration/PR-TS-1.md (no root-level docs/audit/PR-TS-1.md exists); contains G1-G6; blob fd145ecf... = verified Session 79 blob",
         "PR-SELP-1/PR-NATSRC-1": "root-level docs/audit/ paths verified"}
anc = []
if S80.exists():
    for e in json.loads(S80.read_text())["entries"]:
        anc.append({"id": e["id"], "session": 80, "sha256": e["sha256"], "ancestor_commit": "3d2e84f1 (S80-PREREG, reachable via second parent 49e9db4e of S81-PREREG)",
                    "file_matches": (ROOT / e["file"]).exists() and h(ROOT / e["file"]) == e["sha256"]})
LED.write_text(json.dumps({"session": 81, "protocol": "single pre-registration commit S81-PREREG, strict ancestor of S81-RESULTS and S81-VERIFY",
                           "base": "012be2a917ee64e3b4e46c883e75265ee296f78a", "session80_tip_merged": "49e9db4e0e16e9132a5de35d6d6f3feaa65c6d36",
                           "results": "none (pre-registration only)", "immutable": True, "path_notes": notes, "entries": entries, "ancestor_registrations": anc}, indent=1) + "\n")
print("ledger:", len(entries), "entries; S80 ancestors", len(anc), "all match:", all(a["file_matches"] for a in anc))
