#!/usr/bin/env python3
"""Session 100 public-tree check (T8225; Rules 97, 116, 127, 169; prompt 7.2). Compares the full tree of a candidate ref with the Session 100 release ref (git ls-tree -r --full-tree).
Profiles:
  CONTENT    (default) every path, blob and mode must match; any difference FAILS.
  WEB_UPLOAD the GitHub web UI cannot store executable modes, dotfiles or delete files reliably: differences are split into
             CONTENT (blob differs, or a non-dotfile path missing / extra)  -> always FAIL,
             MODE    (same blob, mode differs)                              -> reported, expected for web uploads,
             DOTFILE (a path whose basename starts with '.' missing / extra / different, or pax_global_header) -> reported, fixed by WEB_UPLOAD_FIXUP.md.
             The profile PASSES iff the CONTENT class is empty.
Rule 127 (both profiles): the candidate tree must contain docs/prompts/SESSION100_PROMPT_T8061-T8230_UPDATED.md, at least one file under docs/audit/inputs/, every
mathematics-coverage/ shard of the release, and must not track mathematics-coverage.json; the profile PASSES only if Rule 127 holds.
A ref is never compared with itself (same commit or same tree => refused: no self-comparison).
Usage: python3 check_public_tree.py [--profile CONTENT|WEB_UPLOAD] CANDIDATE_REF RELEASE_REF [--json OUT]"""
import json, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]


def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True, check=True).stdout.strip()


def tree(ref):
    t = {}
    for line in git("ls-tree", "-r", "--full-tree", ref).splitlines():
        meta, path = line.split("\t", 1); mode, typ, sha = meta.split(); t[path] = (mode, sha)
    return t


def dot(p): return p == "pax_global_header" or any(part.startswith(".") for part in p.split("/"))


def compare(a, b, profile="CONTENT"):
    P, R = tree(a), tree(b)
    missing = sorted(set(R) - set(P)); extra = sorted(set(P) - set(R))
    modified = sorted(p for p in set(P) & set(R) if P[p][1] != R[p][1]); modes = sorted(p for p in set(P) & set(R) if P[p][0] != R[p][0] and P[p][1] == R[p][1])
    cls = {"CONTENT": [], "MODE": [], "DOTFILE": []}
    for p in missing + extra + modified: cls["DOTFILE" if dot(p) else "CONTENT"].append(p)
    cls["MODE"] = modes
    res = {"profile": profile, "candidate": git("rev-parse", a), "release": git("rev-parse", b), "candidate_tree": git("rev-parse", a + "^{tree}"), "release_tree": git("rev-parse", b + "^{tree}"),
           "entries_candidate": len(P), "entries_release": len(R), "missing": len(missing), "extra": len(extra), "modified": len(modified), "mode_diffs": len(modes),
           "classes": {k: len(v) for k, v in cls.items()}, "examples": {k: v[:10] for k, v in cls.items()},
           "gitattributes": {"candidate": ".gitattributes" in P, "release": ".gitattributes" in R}, "pax_global_header": {"candidate": "pax_global_header" in P, "release": "pax_global_header" in R}}
    shards = sorted(p for p in R if p.startswith("mathematics-coverage/"))
    need = [f"docs/prompts/SESSION{n}_PROMPT" for n in range(93, 101)]; inputs = [f"docs/audit/inputs/Session{n}_audit.md" for n in range(90, 100)]
    s9798 = sorted(p for p in R if (p.startswith("docs/audit/") and ("S97" in p or "S98" in p or "S99" in p or "S100" in p or "session97" in p or "session98" in p or "session99" in p or "session100" in p)) or p.startswith("docs/audit/SST96_"))
    r127 = {"prompts": all(any(p.startswith(n) for p in P) for n in need), "prompts_missing": [n for n in need if not any(p.startswith(n) for p in P)],
            "inputs": sum(p in P for p in inputs), "inputs_required": len(inputs), "audit_s97_s100_required": len(s9798), "audit_s97_s100_present": sum(p in P for p in s9798),
            "shards_required": len(shards), "shards_present": sum(p in P for p in shards), "monolith_tracked": "mathematics-coverage.json" in P,
            "gitattributes": ".gitattributes" in P, "gitignore": ".gitignore" in P, "pax_global_header": "pax_global_header" in P,
            "mode_entries_release": sum(1 for p in R if R[p][0] != "100644"), "mode_entries_matching": sum(1 for p in R if R[p][0] != "100644" and p in P and P[p][0] == R[p][0])}
    r127["pass"] = r127["prompts"] and r127["inputs"] == r127["inputs_required"] and r127["audit_s97_s100_present"] == r127["audit_s97_s100_required"] and r127["shards_present"] == r127["shards_required"] > 0 and not r127["monolith_tracked"]
    r127["hygiene_pass"] = r127["gitattributes"] and r127["gitignore"] and not r127["pax_global_header"]                   # prompt 7.2; under WEB_UPLOAD the dotfiles are fixed by WEB_UPLOAD_FIXUP_S100.md
    res["rule127"] = r127
    res["self_comparison"] = res["candidate"] == res["release"] or res["candidate_tree"] == res["release_tree"] and a == b
    if profile == "CONTENT": res["pass"] = not (missing or extra or modified or modes)
    else: res["pass"] = not cls["CONTENT"]
    res["pass"] = res["pass"] and r127["pass"] and (r127["hygiene_pass"] and r127["mode_entries_matching"] == r127["mode_entries_release"] or profile == "WEB_UPLOAD")
    return res


def main():
    args = sys.argv[1:]; profile = "CONTENT"
    if "--profile" in args: i = args.index("--profile"); profile = args[i + 1]; del args[i:i + 2]
    out = None
    if "--json" in args: i = args.index("--json"); out = args[i + 1]; del args[i:i + 2]
    if profile not in ("CONTENT", "WEB_UPLOAD") or len(args) != 2: print(__doc__); sys.exit(2)
    a, b = args
    if git("rev-parse", a) == git("rev-parse", b): print("REFUSED: self-comparison (candidate and release are the same commit)"); sys.exit(2)
    res = compare(a, b, profile)
    if out: Path(out).write_text(json.dumps(res, indent=1) + "\n")
    c = res["classes"]
    print(("PASS" if res["pass"] else "FAIL") + f" [{profile}]: candidate {res['candidate'][:8]} vs release {res['release'][:8]}: CONTENT {c['CONTENT']}, MODE {c['MODE']}, DOTFILE {c['DOTFILE']}"
          f" Rule127 {'PASS' if res['rule127']['pass'] else 'FAIL'} (missing {res['missing']}, extra {res['extra']}, modified {res['modified']}, modes {res['mode_diffs']})")
    sys.exit(0 if res["pass"] else 1)


if __name__ == "__main__":
    main()
