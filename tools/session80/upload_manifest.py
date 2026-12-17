#!/usr/bin/env python3
"""Session 80 upload manifest (T4822 / T4830).

  generate  python3 tools/session80/upload_manifest.py generate [--tree STAGED|<commit>]
            Writes docs/audit/UPLOAD_MANIFEST.json (path, sha256, bytes, mode of every file of the committed / staged tree, read from Git objects, not
            the worktree) and docs/audit/UPLOAD_CHECKLIST.md (per-directory counts, largest files, required paths, bundle / ZIP commands). The two
            output files are excluded from the manifest itself.
  check     python3 tools/session80/upload_manifest.py check docs/audit/UPLOAD_MANIFEST.json <uploaded-tree-dir> [--small]
            (--small: the small source ZIP; paths excluded by small_excluded() are reported as excluded-by-design, not missing)
            Lists every missing and hash-mismatched path (and a pax_global_header if present); exit 1 if any. Extra files are reported, not failed.
"""
import hashlib, json, os, subprocess, sys
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
MAN, CHK = "docs/audit/UPLOAD_MANIFEST.json", "docs/audit/UPLOAD_CHECKLIST.md"
REQUIRED = ["SESSION80_REPORT_T4661_PLUS.md", "SESSION80_HANDOFF.md", "TASK4661_PLUS_TASK_RECORDS.json", "TASK4661_PLUS_BLOCKER_REGISTER.json", "TASK4661_PLUS_FALSIFICATIONS.json",
            "docs/prompts/SESSION80_PROMPT_T4661-T4830.md", "docs/audit/AUTHOR_DECISIONS_S80.json", "docs/audit/PR-SELP-1.md", "docs/audit/PR-NATSRC-1.md", "docs/audit/ER-DSTRAT-1a.md",
            "docs/audit/STRUCTURAL_SM_DECISIVE_S80.md", "docs/audit/STRUCTURAL_STRATIFICATION_S80.json", "docs/audit/STRUCTURAL_STRATIFICATION_S80.schema.json",
            "groupimp/src/test/java/mathematics/jordan/Session80CriticalDerivationTest.java", "groupimp/src/main/java/algebra/concrete/CCDRFinitePathSession80Operations.java",
            "tools/session80/verify_session80.py", "tools/session80/check_independent80.py", "tools/session80/upload_manifest.py", "tools/session80/records80.py", "tools/session80/write_session80.py",
            "tools/session80/ops80.tsv", "tools/session80/register_ops80.py", "tools/session80/preregister.py",
            "docs/audit/evidence/session80/TREE_RECONCILIATION_S79.md", "docs/audit/evidence/session80/OPS_ROWS_S80.json", "docs/audit/evidence/session80/NATSRC_EVALUATION.json",
            "docs/audit/evidence/session80/check_independent80.json"] + \
           ["docs/audit/TASK4661_PLUS_" + n for n in ("TYPED_GRAPH.json", "TYPED_GRAPH.schema.json", "PREMISE_CLASSES.json", "AUTHOR_DECISION_PACKET_CONSEQUENCES.md", "PREREGISTRATION_LEDGER.json",
            "EVIDENCE_BUNDLE.json", "VERIFICATION_SUMMARY.json")] + \
           ["docs/audit/evidence/session80/preregistration/" + n for n in ("PR-DSTRAT-1.md", "PR-FAM-80.md", "PR-PROJ-80.md", "PR-GATE-15.md")] + \
           ["docs/audit/evidence/session79/preregistration/PR-TS-1.md", "docs/audit/TASK4491_PLUS_PREMISE_CLASSES.json", "docs/audit/TASK4491_PLUS_TYPED_GRAPH.json", "SESSION79_HANDOFF.md", "TASK4491_PLUS_TASK_RECORDS.json"]
# Small source ZIP (download-size fallback): the full tree minus historical material of Sessions <= 79 (docs/audit, root TASK*_PLUS_* records, older prompts, tools/session<=78 except 71); all of it stays in the full tar.xz and the bundle.
def small_excluded(p):
    import re as _re
    if _re.match(r"TASK\d+_PLUS_", p) and not p.startswith(("TASK4661_PLUS_", "TASK4491_PLUS_")): return True
    if p.startswith("docs/prompts/") and "SESSION80" not in p: return True
    m = _re.match(r"tools/session(\d+)/", p)
    if m and m.group(1) not in ("71", "79", "80"): return True
    if not p.startswith("docs/audit/"): return False
    keep = ("TASK4661_PLUS_", "STRUCTURAL_STRATIFICATION_S80", "STRUCTURAL_SM_DECISIVE_S80", "PR-SELP-1", "PR-NATSRC-1", "ER-DSTRAT-1a", "UPLOAD_", "AUTHOR_DECISIONS_S80", "TASK4491_PLUS_PREMISE_CLASSES", "TASK4491_PLUS_TYPED_GRAPH.json", "CORRESPONDENCE_DICTIONARY", "TASK3131_PLUS_")
    if p.startswith("docs/audit/evidence/session80/") or p.startswith("docs/audit/evidence/session79/preregistration/"): return False
    return not any(Path(p).name.startswith(k) for k in keep)

def git(*a, inp=None):
    return subprocess.run(["git", *a], cwd=ROOT, input=inp, capture_output=True)

def tree_entries(tree):
    out = git("ls-tree", "-r", "-z", tree).stdout.decode().split("\0"); ents = []
    for l in out:
        if not l: continue
        meta, path = l.split("\t", 1); mode, typ, oid = meta.split()
        if typ == "blob" and path not in (MAN, CHK): ents.append((path, mode, oid))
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
    man = {"tool": "tools/session80/upload_manifest.py", "tree": tree, "tree_arg": tree_arg, "n_files": len(files), "total_bytes": sum(v["bytes"] for v in files.values()),
           "excluded": [MAN, CHK], "files": dict(sorted(files.items()))}
    (ROOT / MAN).write_text(json.dumps(man, indent=0) + "\n")
    dirs = Counter("/".join(p.split("/")[:2]) if "/" in p else "." for p in files)
    big = sorted(files.items(), key=lambda kv: -kv[1]["bytes"])[:15]
    miss = [r for r in REQUIRED if r not in files]
    pax = [p for p in files if p.endswith("pax_global_header")]
    L = ["# Upload checklist (Session 80, T4830)", "",
         "Generated by `tools/session80/upload_manifest.py generate` from Git tree `%s` (%d files, %.1f MB; this file and `%s` excluded). The bundle is the primary delivery (prerequisite f34352b9); the full tar.xz and the small source ZIP are fallbacks." % (tree[:12], len(files), man["total_bytes"] / 1e6, MAN), "",
         "## 1. Primary: Git bundle (preserves ancestry)", "", "```", "git bundle verify session80.bundle   # prerequisite f34352b9 must exist locally", "git bundle list-heads session80.bundle",
         "git fetch session80.bundle session80:session80 session79:s79",
         "git merge-base --is-ancestor 3d2e84f1 session80 && git merge-base --is-ancestor bb9e8c57 session80 && echo ancestry-ok",
         "git checkout ccdr-derivation-audit && git merge --ff-only session80 && git push origin ccdr-derivation-audit", "```", "",
         "## 2. Fallbacks (git archive of the final tree; do NOT preserve Git ancestry)", "", "```", "tar -xJf session80-full.tar.xz && cd apf && test ! -e pax_global_header && echo no-pax",
         "python3 tools/session80/upload_manifest.py check docs/audit/UPLOAD_MANIFEST.json .", "# small ZIP (historical docs/audit of Sessions <= 79 omitted by design):",
         "unzip -q session80-source-small.zip -d apf && cd apf && python3 tools/session80/upload_manifest.py check docs/audit/UPLOAD_MANIFEST.json . --small", "```", "",
         "## 3. After uploading to GitHub (exact command)", "", "```", "git clone -b ccdr-derivation-audit https://github.com/rakovpublic/algebraphysicsflows.git apf-check && cd apf-check",
         "python3 tools/session80/upload_manifest.py check docs/audit/UPLOAD_MANIFEST.json .", "python3 tools/session80/verify_session80.py --tree HEAD", "```", "",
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
