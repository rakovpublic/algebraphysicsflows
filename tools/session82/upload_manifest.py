#!/usr/bin/env python3
"""Session 82 upload manifest (T5167 / T5168).

  generate  python3 tools/session82/upload_manifest.py generate [--tree STAGED|<commit>]
            Writes docs/audit/UPLOAD_MANIFEST.json (path, sha256, bytes, mode of every file of the committed / staged tree, read from Git objects, not
            the worktree) and docs/audit/UPLOAD_CHECKLIST.md (per-directory counts, largest files, required paths, bundle / ZIP commands). The two
            output files are excluded from the manifest itself.
  check     python3 tools/session82/upload_manifest.py check docs/audit/UPLOAD_MANIFEST.json <uploaded-tree-dir> [--small]
            (--small: the small source ZIP; paths excluded by small_excluded() are reported as excluded-by-design, not missing)
            Lists every missing and hash-mismatched path (and a pax_global_header if present); exit 1 if any. Extra files are reported, not failed.
"""
import hashlib, json, os, subprocess, sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
MAN, CHK = "docs/audit/UPLOAD_MANIFEST.json", "docs/audit/UPLOAD_CHECKLIST.md"
VER = "docs/audit/evidence/session82/verify_session82.json"  # verifier output: written after the manifest, so self-referential; excluded like MAN / CHK
REQUIRED = ["SESSION82_REPORT_T5001_PLUS.md", "SESSION82_HANDOFF.md", "TASK5001_PLUS_TASK_RECORDS.json", "docs/prompts/SESSION82_PROMPT_T5001-T5170.md", "docs/audit/AUTHOR_DECISIONS_S82.json",
            "docs/audit/STRUCTURAL_SM_DECISIVE_S82.md", "docs/audit/DSTRAT_THETA_GROUPS_S82.md", "docs/audit/ANNIHILATOR_TRANSPORT_S82.md", "docs/audit/MINIMAL_SELECTOR_S82.md",
            "docs/audit/FAMILY_INDEX_ANOMALY_S82.md", "docs/audit/MCDT_ENDPOINT_S82.md", "docs/audit/TASK5001_PLUS_PREMISE_CLASSES.json", "docs/audit/TASK5001_PLUS_TYPED_GRAPH.json",
            "docs/audit/STRUCTURAL_STRATIFICATION_S82.json", "docs/audit/TASK5001_PLUS_VERIFICATION_SUMMARY.json", "docs/audit/TASK5001_PLUS_PREREGISTRATION_LEDGER.json",
            "docs/audit/evidence/session82/OPS_ROWS_S82.json", "docs/audit/evidence/session82/check_independent82.json", "docs/audit/evidence/session82/nts_deletion_s82.json",
            "groupimp/src/test/java/mathematics/jordan/Session82CriticalDerivationTest.java", "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession82Operations.java",
            "tools/session82/verify_session82.py", "tools/session82/check_independent82.py", "tools/session82/upload_manifest.py", "tools/session82/records82.py", "tools/session82/write_session82.py",
            "tools/session82/ops82.tsv", "tools/session82/register_ops82.py", "tools/session82/reproduce82.sh", "tools/session82/preregister82.py",
            "docs/audit/TASK4831_PLUS_TYPED_GRAPH.json", "docs/audit/TASK4831_PLUS_PREMISE_CLASSES.json", "SESSION81_HANDOFF.md", "TASK4831_PLUS_TASK_RECORDS.json"]
# Small source ZIP (download-size fallback): the full tree minus historical material of Sessions <= 81 (docs/audit history, root TASK*_PLUS_* records of older
# sessions, older prompts, tools/session<=80 except 71) and minus the evidence bulk; all of it stays in the bundle and the full tar.xz.
def small_excluded(p):
    import re as _re
    if _re.match(r"TASK\d+_PLUS_", p) and not p.startswith(("TASK5001_PLUS_", "TASK4831_PLUS_")): return True
    if p.startswith("docs/prompts/") and "SESSION82" not in p: return True
    m = _re.match(r"tools/session(\d+)/", p)
    if m and m.group(1) not in ("71", "81", "82"): return True
    if not p.startswith("docs/audit/"): return False
    if p.startswith("docs/audit/evidence/session82/"): return Path(p).name in ("OPS_ROWS_S82.json",) or p.endswith((".log", ".out"))
    keep = ("TASK5001_PLUS_", "TASK4831_PLUS_PREMISE_CLASSES", "TASK4831_PLUS_TYPED_GRAPH", "STRUCTURAL_STRATIFICATION_S8", "STRUCTURAL_SM_DECISIVE_S82", "DSTRAT_THETA_GROUPS_S82",
            "ANNIHILATOR_TRANSPORT_S82", "MINIMAL_SELECTOR_S82", "FAMILY_INDEX_ANOMALY_S82", "MCDT_ENDPOINT_S82", "UPLOAD_", "AUTHOR_DECISIONS_S82", "TASK3131_PLUS_SM_COMPARATOR")
    if p.startswith("docs/audit/evidence/session79/preregistration/") or p.startswith("docs/audit/evidence/session82/"): return False
    return not any(Path(p).name.startswith(k) for k in keep)

def git(*a, inp=None):
    return subprocess.run(["git", *a], cwd=ROOT, input=inp, capture_output=True)

def tree_entries(tree):
    out = git("ls-tree", "-r", "-z", tree).stdout.decode().split("\0"); ents = []
    for l in out:
        if not l: continue
        meta, path = l.split("\t", 1); mode, typ, oid = meta.split()
        if typ == "blob" and path not in (MAN, CHK, VER): ents.append((path, mode, oid))
    return ents

def blob_hashes(ents):
    p = subprocess.Popen(["git", "cat-file", "--batch"], cwd=ROOT, stdin=subprocess.PIPE, stdout=subprocess.PIPE)
    res = {}
    for path, mode, oid in ents:
        p.stdin.write((oid + "\n").encode()); p.stdin.flush()
        hdr = p.stdout.readline().split(); size = int(hdr[2]); data = p.stdout.read(size); p.stdout.read(1)
        res[path] = {"sha256": hashlib.sha256(data).hexdigest(), "bytes": size, "mode": mode}
    p.stdin.close(); p.wait(); return res

def generate(tree_arg):
    tree = git("write-tree").stdout.decode().strip() if tree_arg == "STAGED" else tree_arg
    files = blob_hashes(tree_entries(tree))
    man = {"tool": "tools/session82/upload_manifest.py", "tree": tree, "tree_arg": tree_arg, "n_files": len(files), "total_bytes": sum(v["bytes"] for v in files.values()),
           "excluded": [MAN, CHK, VER], "files": dict(sorted(files.items()))}
    (ROOT / MAN).write_text(json.dumps(man, indent=0) + "\n")
    dirs = Counter("/".join(p.split("/")[:2]) if "/" in p else "." for p in files)
    big = sorted(files.items(), key=lambda kv: -kv[1]["bytes"])[:15]
    miss = [r for r in REQUIRED if r not in files]
    pax = [p for p in files if p.endswith("pax_global_header")]
    L = ["# Upload checklist (Session 82, T5167)", "",
         "Generated by `tools/session82/upload_manifest.py generate` from Git tree `%s` (%d files, %.1f MB; this file, `%s` and the verifier output `verify_session82.json` excluded). The bundle is the primary delivery (prerequisite 5044d5f7); the full tar.xz and the small source ZIP are fallbacks." % (tree[:12], len(files), man["total_bytes"] / 1e6, MAN), "",
         "## 1. Primary: Git bundle (preserves ancestry)", "", "```", "git bundle verify session82.bundle   # prerequisite 5044d5f7 must exist locally", "git bundle list-heads session82.bundle",
         "git fetch session82.bundle session82:session82 session81:s81 session80:s80",
         "git merge-base --is-ancestor d3391fd0 session82 && git merge-base --is-ancestor 05d0594e session82 && echo ancestry-ok",
         "git checkout ccdr-derivation-audit && git merge --ff-only session82 && git push origin ccdr-derivation-audit", "```", "",
         "## 2. Fallbacks (git archive of the final tree; do NOT preserve Git ancestry)", "", "```", "tar -xJf session82-full.tar.xz && cd apf && test ! -e pax_global_header && echo no-pax",
         "python3 tools/session82/upload_manifest.py check docs/audit/UPLOAD_MANIFEST.json .", "# small ZIP (historical docs/audit of Sessions <= 81 omitted by design):",
         "unzip -q session82-source-small.zip -d apf && cd apf && python3 tools/session82/upload_manifest.py check docs/audit/UPLOAD_MANIFEST.json . --small", "```", "",
         "## 3. After uploading to GitHub (exact command)", "", "```", "git clone -b ccdr-derivation-audit https://github.com/rakovpublic/algebraphysicsflows.git apf-check && cd apf-check",
         "python3 tools/session82/upload_manifest.py check docs/audit/UPLOAD_MANIFEST.json .", "python3 tools/session82/verify_session82.py --tree HEAD", "```", "",
         "The check lists every missing or hash-mismatched path and exits 1 if there is any.", "",
         "## 4. Required report-named paths (%d; missing in this tree: %s; pax_global_header: %s)" % (len(REQUIRED), ", ".join(miss) or "none", ", ".join(pax) or "absent"), ""] + \
        ["- `%s` %s" % (r, "present" if r in files else "**MISSING**") for r in REQUIRED] + \
        ["", "## 5. Files per directory (top two levels)", "", "| directory | files |", "|---|---|"] + ["| `%s` | %d |" % kv for kv in sorted(dirs.items())] + \
        ["", "## 6. Largest files", "", "| path | bytes |", "|---|---|"] + ["| `%s` | %d |" % (p, v["bytes"]) for p, v in big]
    (ROOT / CHK).write_text("\n".join(L) + "\n")
    print("manifest: %d files, %d required missing, pax %s" % (len(files), len(miss), pax or "absent"))
    return 0 if not miss and not pax else 1

def check(man_path, d, small=False):
    man = json.loads(Path(man_path).read_text()); d = Path(d); missing, bad, excl = [], [], 0
    for p, v in man["files"].items():
        f = d / p
        if small and small_excluded(p): excl += 1; continue
        if not f.is_file(): missing.append(p); continue
        if hashlib.sha256(f.read_bytes()).hexdigest() != v["sha256"]: bad.append(p)
    have = {str(Path(r).relative_to(d) / n) for r, _, fs in os.walk(d) if "/.git" not in r + "/" and not str(Path(r).relative_to(d)).startswith(".git") for n in fs}
    have = {h[2:] if h.startswith("./") else h for h in have}
    extra = sorted(have - set(man["files"]) - set(man.get("excluded", [])))
    pax = (d / "pax_global_header").exists()
    for p in missing: print("MISSING", p)
    for p in bad: print("MISMATCH", p)
    print("checked %d manifest files: %d missing, %d mismatched, %d extra (not failed), %d excluded by design (small ZIP), pax_global_header %s" % (len(man["files"]), len(missing), len(bad), len(extra), excl, "PRESENT" if pax else "absent"))
    return 1 if missing or bad or pax else 0

if __name__ == "__main__":
    if len(sys.argv) >= 2 and sys.argv[1] == "generate":
        sys.exit(generate(sys.argv[sys.argv.index("--tree") + 1] if "--tree" in sys.argv else "STAGED"))
    if len(sys.argv) in (4, 5) and sys.argv[1] == "check":
        sys.exit(check(sys.argv[2], sys.argv[3], small="--small" in sys.argv))
    print(__doc__); sys.exit(2)
