#!/usr/bin/env python3
"""Session 98 release plan (T7889). `release98.py plan` compares the working tree's commit (HEAD) plus the two release documents with the live public head and writes
docs/audit/evidence/session98/RELEASE_PLAN_S98.json (path / deletion / new-directory counts, bundle refs) and WEB_UPLOAD_FIXUP_S98.md. `release98.py check DELTA_JSON` confirms that the
counts of make_public_delta97.py against S98-FINAL equal the committed plan. Deterministic (no clock). Standard library only."""
import json, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session98"
PUBLIC = "dce43eb2c248ef76117f1e3d409437dcffaf49fe"
REFS = [f"session{i}" for i in list(range(80, 87)) + list(range(88, 99))]
EXTRA = ["WEB_UPLOAD_FIXUP_S98.md", "docs/audit/evidence/session98/RELEASE_PLAN_S98.json", "tools/session98/release98.py"]


def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True, check=True).stdout


def lstree(ref):
    t = {}
    for line in git("ls-tree", "-r", "--full-tree", ref).splitlines():
        meta, path = line.split("\t", 1); mode, _, sha = meta.split(); t[path] = (mode, sha)
    return t


def plan():
    B, T = lstree(PUBLIC), lstree("HEAD")
    for p in EXTRA: T.setdefault(p, ("100644", "new"))
    added = sorted(set(T) - set(B)); deleted = sorted(set(B) - set(T))
    changed = sorted(p for p in set(T) & set(B) if T[p] != B[p]); ship = sorted(set(added) | set(changed))
    bdirs = {d for p in B for d in [str(x) for x in Path(p).parents]}
    new_dirs = sorted({str(x) for p in added for x in Path(p).parents if str(x) != "." and str(x) not in bdirs})
    roots = [d for d in new_dirs if str(Path(d).parent) in bdirs or str(Path(d).parent) == "."]
    missing = [r for r in REFS if not git("for-each-ref", f"refs/heads/{r}").strip()]
    P = {"session": 98, "public_head": PUBLIC, "bundle_refs": "session80..86, session88..98", "bundle_ref_list": REFS, "refs_missing": missing,
         "paths": len(ship), "added": len(added), "modified": len(changed), "deletions": len(deleted), "deleted_paths": deleted, "new_directories": len(new_dirs), "new_directory_list": new_dirs,
         "new_directory_roots": roots}
    (EV / "RELEASE_PLAN_S98.json").write_text(json.dumps(P, indent=1) + "\n")
    W = ["# WEB_UPLOAD_FIXUP_S98 — Session 98 (T7889; Rules 97, 116, 127)\n",
         "Preferred: `git fetch session98.bundle session98 && git push origin session98:ccdr-derivation-audit` (preserves modes, dotfiles, new directories and history).",
         "The GitHub web UI has dropped new directories, `docs/prompts` and `docs/audit/inputs` in earlier sessions.\n",
         f"Web UI route: apply `PUBLIC_DELTA_S98.zip` on top of public head `{PUBLIC}`; then\n",
         "1. create **every directory** below by hand and upload each file into it;", "2. delete every path in `DELETE_LIST.txt` (listed below);",
         "3. keep `.gitattributes` / `.gitignore`;",
         "4. run `python3 tools/session98/check_public_tree98.py --profile WEB_UPLOAD <new public head> S98-FINAL`: CONTENT must PASS with 0 missing paths and the Rule 127 block must PASS.\n",
         f"## Directories to create by hand ({len(new_dirs)})", *[f"- `{d}/`" for d in new_dirs], "",
         f"## Paths to delete ({len(deleted)})", *([f"- `{d}`" for d in deleted] or ["- none"]), "",
         f"## CONTENT paths the upload must contain ({len(ship)})", *[f"- [ ] `{p}`" for p in ship]]
    (ROOT / "WEB_UPLOAD_FIXUP_S98.md").write_text("\n".join(W) + "\n")
    print(f"release98 plan: {len(ship)} paths (+{len(added)} ~{len(changed)}), {len(deleted)} deletions, {len(new_dirs)} new directories; refs missing {missing}")


def check(js):
    d = json.loads(Path(js).read_text()); P = json.loads((EV / "RELEASE_PLAN_S98.json").read_text())
    ok = d["shipped"] == P["paths"] and d["deleted"] == P["deletions"] and d["added"] == P["added"] and d["dry_run_equals_target"]
    print("release98 check:", "PASS" if ok else "FAIL", {"delta": (d["shipped"], d["added"], d["deleted"]), "plan": (P["paths"], P["added"], P["deletions"])}); sys.exit(0 if ok else 1)


if __name__ == "__main__":
    plan() if sys.argv[1] == "plan" else check(sys.argv[2])
