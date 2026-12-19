#!/usr/bin/env python3
"""Session 92 public-tree check (T6869). Compares the full tree of a public ref with the Session 92 release ref (git ls-tree -r --full-tree):
missing / extra paths, modified blobs, file modes, .gitattributes, pax_global_header, and per-area counts (tools, evidence, preregistration, registrations, formal).
Usage: check_public_tree.py PUBLIC_REF RELEASE_REF [--json OUT]. Exit 0 iff the trees are identical."""
import json, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]


def tree(ref):
    out = subprocess.run(["git", "ls-tree", "-r", "--full-tree", ref], cwd=ROOT, capture_output=True, text=True, check=True).stdout
    t = {}
    for line in out.splitlines():
        meta, path = line.split("\t", 1); mode, typ, sha = meta.split(); t[path] = (mode, sha)
    return t


def main():
    a, b = sys.argv[1], sys.argv[2]; out = sys.argv[sys.argv.index("--json") + 1] if "--json" in sys.argv else None
    P, R = tree(a), tree(b)
    missing = sorted(set(R) - set(P)); extra = sorted(set(P) - set(R))
    modified = sorted(p for p in set(P) & set(R) if P[p][1] != R[p][1]); modes = sorted(p for p in set(P) & set(R) if P[p][0] != R[p][0])
    areas = {"tools": "tools/", "evidence": "docs/audit/evidence/", "preregistration": "docs/audit/evidence/session92/preregistration/", "registrations": "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession", "formal": "formal/"}
    per = {k: {"missing": sum(p.startswith(v) for p in missing), "extra": sum(p.startswith(v) for p in extra), "modified": sum(p.startswith(v) for p in modified)} for k, v in areas.items()}
    res = {"public": subprocess.run(["git", "rev-parse", a], cwd=ROOT, capture_output=True, text=True).stdout.strip(), "release": subprocess.run(["git", "rev-parse", b], cwd=ROOT, capture_output=True, text=True).stdout.strip(),
           "entries_public": len(P), "entries_release": len(R), "missing": len(missing), "extra": len(extra), "modified": len(modified), "mode_diffs": len(modes),
           "gitattributes": {"public": ".gitattributes" in P, "release": ".gitattributes" in R}, "pax_global_header": {"public": "pax_global_header" in P, "release": "pax_global_header" in R},
           "areas": per, "examples": {"missing": missing[:10], "extra": extra[:10], "modified": modified[:10], "modes": modes[:10]}}
    res["identical"] = not (missing or extra or modified or modes)
    if out: Path(out).write_text(json.dumps(res, indent=1) + "\n")
    print(("PASS" if res["identical"] else "FAIL") + f": public {res['public'][:8]} vs release {res['release'][:8]}: missing {len(missing)}, extra {len(extra)}, modified {len(modified)}, modes {len(modes)}; "
          f".gitattributes {res['gitattributes']}; pax_global_header {res['pax_global_header']}")
    sys.exit(0 if res["identical"] else 1)


main()
