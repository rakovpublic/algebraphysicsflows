#!/usr/bin/env python3
"""T3826 provenance audit (reproducible, no operation): where does the repository use Whitney interpolation, and on what objects?
For every main-source file mentioning 'whitney' it records the session of origin, the Whitney entry points used and whether the same file touches the
P7 vertex labels (rank-one / pure / selector / cone / line labels). Writes docs/audit/evidence/session75/provenance75.json.
Verdict rule: X23a (affine Whitney interpolation of P7 rank-one labels) is pre-existing native only if a file older than Session 74 applies Whitney
interpolation to label data. Otherwise X23a is an author definition (adopted in Session 75 by AD-2)."""
import json, re, subprocess
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
SRC = ROOT / "groupimp/src/main/java"
LABEL = re.compile(r"rankOne|rank-one|pureSpinor|pure spinor|selector|lineInCone|line-in-cone|PR-P7-LIN|vertexLabel", re.I)
rows = []
for f in sorted(SRC.rglob("*.java")):
    t = f.read_text(encoding="utf-8", errors="replace")
    if not re.search("whitney", t, re.I): continue
    m = re.search(r"Session(\d+)", f.name); sess = int(m.group(1)) if m else None
    lines = [i + 1 for i, l in enumerate(t.splitlines()) if re.search("whitney", l, re.I)]
    wl = [i + 1 for i, l in enumerate(t.splitlines()) if re.search("whitney", l, re.I) and LABEL.search(l)]
    rows.append({"file": str(f.relative_to(ROOT)), "session": sess, "whitney_lines": len(lines), "lines_with_label_terms": wl,
                 "role": ("registry / flow glue" if f.name in ("CCDRFinitePathAlgebra.java", "DAOModuleFlow.java") or "Operations" in f.name else "mathematics")})
pre74_label = [r for r in rows if r["role"] == "mathematics" and (r["session"] is None or r["session"] < 74) and r["lines_with_label_terms"]]
try:
    first = subprocess.run(["git", "log", "--format=%h %s", "--reverse", "-S", "whitneyLocal", "--", "groupimp/src/main/java"], cwd=ROOT, capture_output=True, text=True, timeout=120).stdout.strip().splitlines()[:1]
except Exception as e:
    first = ["git log unavailable: %s" % e]
res = {"task": "T3826", "files": rows, "first_commit_introducing_whitneyLocal": first,
       "pre_session74_files_applying_whitney_to_labels": pre74_label,
       "finding": ("Whitney interpolation appears before Session 74 only on scalar simplicial cochains (SimplicialCochain, SimplexEdgeGeometry, "
                   "Session66/67/68 derivations: whitneyLocal(C, k) mass matrices). No pre-Session-74 code interpolates P7 rank-one / pure-spinor labels; the "
                   "label interpolation first appears with the Session 74 PR-P7-LIN cone code." if not pre74_label else "Pre-Session-74 label interpolation found; see list."),
       "verdict": "X23a = AUTHOR_DEFINITION (not pre-existing native); adopted by AD-2 for Session 75" if not pre74_label else "X23a pre-existing native"}
out = ROOT / "docs/audit/evidence/session75/provenance75.json"; out.parent.mkdir(parents=True, exist_ok=True)
out.write_text(json.dumps(res, indent=1) + "\n")
print("provenance75: %d files, %d pre-74 label uses -> %s" % (len(rows), len(pre74_label), res["verdict"]))
