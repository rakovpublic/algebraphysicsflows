#!/usr/bin/env python3
"""Session 100 public delta (T8225). `make_public_delta.py BASE TARGET OUTDIR [--json OUT]`
BASE is the actual current public head (fa02f96d...), TARGET the release ref. Writes into OUTDIR:
  PUBLIC_DELTA_S100.zip   added + modified files of TARGET relative to BASE (git archive of TARGET restricted to those paths, modes preserved)
  DELETE_LIST.txt        paths present in BASE and absent in TARGET
  MODES.txt              "<mode> <path>" for every executable (100755) or symlink (120000) entry in the delta and every mode change
  apply_public_delta.sh  applies the three files on top of a checkout of BASE
Then dry-runs the application in a temporary worktree of BASE (unzip, delete, chmod, git add -A, write-tree) and requires the resulting tree to equal TARGET^{tree}.
Exit 0 iff the dry-run tree equals the target tree."""
import json, os, shutil, subprocess, sys, tempfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]


def git(*a, cwd=ROOT, text=True, check=True):
    return subprocess.run(["git", *a], cwd=cwd, capture_output=True, text=text, check=check).stdout


def lstree(ref):
    t = {}
    for line in git("ls-tree", "-r", "--full-tree", ref).splitlines():
        meta, path = line.split("\t", 1); mode, typ, sha = meta.split(); t[path] = (mode, sha)
    return t


APPLY = """#!/usr/bin/env bash
# Apply PUBLIC_DELTA_S100 on top of a clean checkout of the current public head (BASE below). Run from the repository root:
#   bash /path/to/apply_public_delta.sh /path/to/delta_dir
set -euo pipefail
BASE=%s
D="${1:-$(dirname "$0")}"
test "$(git rev-parse HEAD)" = "$BASE" || { echo "HEAD is not the expected public head $BASE" >&2; exit 2; }
test -z "$(git status --porcelain)" || { echo "working tree not clean" >&2; exit 2; }
unzip -o -q "$D/PUBLIC_DELTA_S100.zip" -d .
while IFS= read -r p; do [ -n "$p" ] && git rm -q --cached -- "$p" >/dev/null 2>&1 || true; [ -n "$p" ] && rm -f -- "$p"; done < "$D/DELETE_LIST.txt"
while read -r m p; do [ -z "$m" ] && continue; if [ "$m" = 100755 ]; then chmod +x -- "$p"; elif [ "$m" = 100644 ]; then chmod -x -- "$p"; fi; done < "$D/MODES.txt"
git add -A
echo "tree after delta: $(git write-tree)  (expected %s)"
"""


def main():
    base, target, outdir = sys.argv[1], sys.argv[2], Path(sys.argv[3]); js = sys.argv[sys.argv.index("--json") + 1] if "--json" in sys.argv else None
    outdir.mkdir(parents=True, exist_ok=True)
    base_sha = git("rev-parse", base).strip(); tgt_sha = git("rev-parse", target).strip(); tgt_tree = git("rev-parse", f"{target}^{{tree}}").strip()
    B, T = lstree(base_sha), lstree(tgt_sha)
    added = sorted(set(T) - set(B)); deleted = sorted(set(B) - set(T))
    modified = sorted(p for p in set(T) & set(B) if T[p][1] != B[p][1]); modech = sorted(p for p in set(T) & set(B) if T[p][0] != B[p][0])
    ship = sorted(set(added) | set(modified) | set(modech))
    data = git("archive", "--format=zip", tgt_sha, "--", *[f":(literal){p}" for p in ship], text=False) if ship else b""
    (outdir / "PUBLIC_DELTA_S100.zip").write_bytes(data)
    (outdir / "DELETE_LIST.txt").write_text("".join(p + "\n" for p in deleted))
    modes = sorted({p for p in ship if T[p][0] in ("100755", "120000")} | set(modech))
    (outdir / "MODES.txt").write_text("".join(f"{T[p][0]} {p}\n" for p in modes))
    (outdir / "apply_public_delta.sh").write_text(APPLY % (base_sha, tgt_tree)); os.chmod(outdir / "apply_public_delta.sh", 0o755)
    # dry run in a temporary worktree of BASE
    tmp = Path(tempfile.mkdtemp(prefix="s100delta_")); wt = tmp / "wt"
    try:
        git("worktree", "add", "--detach", str(wt), base_sha)
        r = subprocess.run(["bash", str(outdir / "apply_public_delta.sh"), str(outdir)], cwd=wt, capture_output=True, text=True)
        dry = git("write-tree", cwd=wt).strip() if r.returncode == 0 else None
    finally:
        subprocess.run(["git", "worktree", "remove", "--force", str(wt)], cwd=ROOT, capture_output=True); shutil.rmtree(tmp, ignore_errors=True)
    import hashlib
    res = {"base": base_sha, "target": tgt_sha, "target_tree": tgt_tree, "added": len(added), "modified": len(modified), "deleted": len(deleted), "mode_changes": len(modech), "mode_entries": len(modes),
           "shipped": len(ship), "dry_run_exit": r.returncode, "dry_run_tree": dry, "dry_run_equals_target": dry == tgt_tree,
           "sha256": {n: hashlib.sha256((outdir / n).read_bytes()).hexdigest() for n in ("PUBLIC_DELTA_S100.zip", "DELETE_LIST.txt", "MODES.txt", "apply_public_delta.sh")},
           "zip_bytes": len(data), "deleted_paths": deleted[:50], "stderr": r.stderr[-300:]}
    if js: Path(js).write_text(json.dumps(res, indent=1) + "\n")
    print(("PASS" if res["dry_run_equals_target"] else "FAIL") + f": delta {base_sha[:8]} -> {tgt_sha[:8]}: +{len(added)} ~{len(modified)} -{len(deleted)} modes {len(modech)}; dry-run tree {dry} vs {tgt_tree}")
    sys.exit(0 if res["dry_run_equals_target"] else 1)


main()
