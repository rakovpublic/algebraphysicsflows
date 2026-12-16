#!/usr/bin/env python3
"""Session 72 (T3302) tree check: pax_global_header must be absent from a git tree (default HEAD; 'STAGED' = the index via git write-tree)
and from the working tree, and ignored. Usage: python3 tools/session72/check_tree.py [HEAD|STAGED|<treeish>]"""
import json, subprocess, sys
from pathlib import Path


def check(root, tree="HEAD"):
    g = lambda *a: subprocess.run(["git", *a], cwd=root, capture_output=True, text=True)
    if tree == "STAGED": tree = g("write-tree").stdout.strip()
    names = g("ls-tree", "-r", "--name-only", tree).stdout.split("\n")
    in_tree = "pax_global_header" in names; present = (Path(root) / "pax_global_header").exists()
    ignored = g("check-ignore", "-q", "pax_global_header").returncode == 0
    return {"tree": tree, "pax_in_tree": in_tree, "pax_in_worktree": present, "ignored": ignored, "files_in_tree": len([n for n in names if n]), "ok": not in_tree and not present and ignored}


if __name__ == "__main__":
    r = check(Path(__file__).resolve().parents[2], sys.argv[1] if len(sys.argv) > 1 else "HEAD"); print(json.dumps(r)); sys.exit(0 if r["ok"] else 1)
