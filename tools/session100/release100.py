#!/usr/bin/env python3
"""Session 100 release plan (T8225). `release100.py plan` compares the working tree's commit (HEAD) plus the two release documents with the live public head and writes
docs/audit/evidence/session100/RELEASE_PLAN_S100.json (path / deletion / new-directory counts, bundle refs) and WEB_UPLOAD_FIXUP_S100.md. `release100.py check DELTA_JSON` confirms that the
counts of make_public_delta100.py against S100-FINAL equal the committed plan. Deterministic (no clock). Standard library only."""
import json, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]; EV = ROOT / "docs/audit/evidence/session100"
PUBLIC = "fa02f96dbed8b8ba5b47cec48f028b3b77ca87b8"
REFS = [f"session{i}" for i in list(range(80, 87)) + list(range(88, 101))] + ["session97-wip"]
EXTRA = ["WEB_UPLOAD_FIXUP_S100.md", "docs/audit/evidence/session100/RELEASE_PLAN_S100.json", "tools/session100/release100.py", "tools/session100/make_public_delta100.py", "tools/session100/check_public_tree100.py"]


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
    P = {"session": 100, "public_head": PUBLIC, "bundle_refs": "session80..86, session88..100, session97-wip", "bundle_ref_list": REFS, "refs_missing": missing,
         "paths": len(ship), "added": len(added), "modified": len(changed), "deletions": len(deleted), "deleted_paths": deleted, "new_directories": len(new_dirs), "new_directory_list": new_dirs,
         "new_directory_roots": roots}
    chain = {t[5:]: git("rev-parse", t).strip() for t in ("S100-MERGE", "S100-PREREG", "S100-FLOW", "S100-RESULTS", "S100-VERIFY") if git("tag", "-l", t).strip()}
    P["chain"] = chain
    P["handoff_first_line"] = (f"Session 100 release state (in-tree copy, written before bundling): FINAL = the commit tagged S100-FINAL that contains this file (its SHA cannot appear inside it; "
                               f"see RELEASE_S100.json); chain {' -> '.join(f'{k} {v[:8]}' for k, v in chain.items())} -> FINAL; actual public head {PUBLIC}; NOT pushed, NOT uploaded; "
                               f"upload fix-up: {len(ship)} paths, {len(deleted)} deletions ({', '.join(deleted) or 'none'}), {len(new_dirs)} new directories (WEB_UPLOAD_FIXUP_S100.md); "
                               f"session100.bundle verification is recorded only in RELEASE_S100.json and the delivered handoff; CI_NOT_RUN.")
    (EV / "RELEASE_PLAN_S100.json").write_text(json.dumps(P, indent=1) + "\n")
    W = ["# WEB_UPLOAD_FIXUP_S100 — Session 100 (T8225; Rules 97, 116, 127, 169)\n",
         "Preferred: `git fetch session100.bundle session100 && git push origin session100:ccdr-derivation-audit` (preserves modes, dotfiles, new directories and history).",
         "The GitHub web UI has dropped new directories, `docs/prompts` and `docs/audit/inputs` in earlier sessions.\n",
         f"Web UI route: apply `PUBLIC_DELTA_S100.zip` on top of public head `{PUBLIC}`; then\n",
         "1. create **every directory** below by hand and upload each file into it;", "2. delete every path in `DELETE_LIST.txt` (listed below);",
         "3. keep `.gitattributes` / `.gitignore`;",
         "4. run `python3 tools/session100/check_public_tree100.py --profile WEB_UPLOAD <new public head> S100-FINAL`: CONTENT must PASS with 0 missing paths and the Rule 127 block must PASS.\n",
         f"## Directories to create by hand ({len(new_dirs)})", *[f"- `{d}/`" for d in new_dirs], "",
         f"## Paths to delete ({len(deleted)})", *([f"- `{d}`" for d in deleted] or ["- none"]), "",
         f"## CONTENT paths the upload must contain ({len(ship)})", *[f"- [ ] `{p}`" for p in ship]]
    (ROOT / "WEB_UPLOAD_FIXUP_S100.md").write_text("\n".join(W) + "\n")
    print(f"release100 plan: {len(ship)} paths (+{len(added)} ~{len(changed)}), {len(deleted)} deletions, {len(new_dirs)} new directories; refs missing {missing}")


def check(js):
    d = json.loads(Path(js).read_text()); P = json.loads((EV / "RELEASE_PLAN_S100.json").read_text())
    ok = d["shipped"] == P["paths"] and d["deleted"] == P["deletions"] and d["added"] == P["added"] and d["dry_run_equals_target"]
    print("release100 check:", "PASS" if ok else "FAIL", {"delta": (d["shipped"], d["added"], d["deleted"]), "plan": (P["paths"], P["added"], P["deletions"])}); sys.exit(0 if ok else 1)


if __name__ == "__main__":
    plan() if sys.argv[1] == "plan" else check(sys.argv[2])
