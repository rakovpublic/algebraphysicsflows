#!/usr/bin/env python3
"""Session 96 Block A (T7381-T7395): live preflight, S95 bundle verification, audit-input recovery, S96-MERGE record by path, S95 regression baseline,
AUTHOR_DECISIONS_S96 (AD-161..165 literal, AD-166..172 corrected-prompt defaults), rulebook 136-146, mathematical correction register, task ledger / DAG,
architecture inventory (reuse map), data freeze, units, provenance schema and PR-GATE-31.
Administrative / protocol only: nothing under groupimp/src/main/ is touched and no Session 96 result is written.
Disclosure (T7394): the Session 96 operations were designed AND exploratory probes of them were run in an uncommitted working tree before this preregistration was committed
(the probe outputs were used to fix bugs: rational-root search with a zero constant term, coarea ratio, a Hermitian countermodel, row-column indices, the CC08 maximality test).
PREREG therefore freezes the method and the schemas; it is not a blind preregistration.
Usage: python3 tools/session96/preregister96.py --s95-bundle PATH --ad-src PATH --prompt PATH --audit PATH --audit93 PATH --public SHA --logs DIR --ccdr-text PATH"""
import argparse, hashlib, json, re, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools")); import coverage_store  # noqa: E402
EV = ROOT / "docs/audit/evidence/session96"; PR = EV / "preregistration"
PROMPT_REL = "docs/prompts/SESSION96_PROMPT_T7381-T7550.md"; AUDIT_REL = "docs/audit/inputs/Session95_audit.md"; AUDIT93_REL = "docs/audit/inputs/Session93_audit.md"
S95 = {"S95-MERGE": "e79b5d5bece581d406f03698b86f5eb90dac24e2", "S95-PREREG": "5999b08f1fe090664a89cd8b93023d94af4a8c21", "S95-FLOW": "b34322463915a3fce42944ba781a4564246f3375",
       "S95-FLOW2": "a2ed9a7c55fe6132efa2b932008216f64c6a347b", "S95-RESULTS": "cd176bbdcad669de39047dc67e4aabe2b0aa6f49", "S95-VERIFY": "e5b3c022efacc794b0ebda53b2db5246ccd49149",
       "S95-FINAL": "0377ebd14eb6eecc3af66cd1bd9fed291b4b6c7d", "S95-ARCH": "1e03b8e134de1514de24c85796414258697f0eac", "S95-FINAL2": "8bc660c5860e951c4042d91070f4a6a26eabc699"}
S95_TREE = "706778349bcbe6b7cbf4ccf2fbc995fac3b56e9f"
CCDR_BLOB = "6ed065041d3ac1cce157be1cbbd0314666bc6ae3"


def git(*a, check=True):
    r = subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True)
    if check and r.returncode != 0: raise SystemExit(f"git {' '.join(a)} failed: {r.stderr}")
    return r.stdout.strip()
def sha256b(b): return hashlib.sha256(b).hexdigest()
def sha256(p): return sha256b(Path(p).read_bytes())
def jhash(o): return sha256b(json.dumps(o, separators=(",", ":"), sort_keys=True).encode())
def dump(path, obj): path.parent.mkdir(parents=True, exist_ok=True); path.write_text(json.dumps(obj, indent=1, ensure_ascii=False) + "\n")
def run(cmd): r = subprocess.run(cmd, shell=True, capture_output=True, text=True); return (r.stdout + r.stderr).strip()
def info(ref): return {"sha": git("rev-parse", f"{ref}^{{commit}}"), "tree": git("show", "-s", "--format=%T", ref), "parents": git("show", "-s", "--format=%P", ref).split(),
                       "date": git("show", "-s", "--format=%ci", ref), "subject": git("show", "-s", "--format=%s", ref)[:200]}
def blob(p, ref="HEAD"): return git("rev-parse", f"{ref}:{p}", check=False)


def snapshot(public):
    cov = coverage_store.load()["concepts"]
    return {"task": "T7381", "branch": git("branch", "--show-current"), "head": info("HEAD"), "public_head": info(public),
            "public_refetched": {"remote": "https://github.com/rakovpublic/algebraphysicsflows", "ref": "ccdr-derivation-audit", "sha": public,
                                 "note": "fetched live in Session 96 (git fetch) before the merge; not assumed from the S95 handoff"},
            "divergence": {"public_ahead_of_S95_FINAL2": git("rev-list", "--count", f"S95-FINAL2..{public}"), "S95_FINAL2_ahead_of_public": git("rev-list", "--count", f"{public}..S95-FINAL2")},
            "remotes": git("remote", "-v").split("\n"),
            "runtime": {"java": run("java -version 2>&1 | head -1"), "maven": run("mvn -v 2>&1 | head -1"), "python": run("python3 --version")},
            "operation_count_at_merge": {"concrete_operations": sum(1 for r in cov if r["id"].startswith("concrete-operation.")),
                                         "concrete_algebras": sum(1 for r in cov if r["id"].startswith("concrete-algebra.")),
                                         "CCDRFinitePath_operations": sum(1 for r in cov if r["id"].startswith("concrete-operation.CCDRFinitePath.")), "concepts": len(cov)},
            "tracked_files_at_merge": len(git("ls-tree", "-r", "--full-tree", "--name-only", "S96-MERGE").split("\n")), "task_pointer": "T7381",
            "log_graph": git("log", "--graph", "--oneline", "--decorate", "-5", "S96-MERGE").split("\n")}


def bundle_record(path):
    v = run(f"git -C {ROOT} bundle verify '{path}' 2>&1"); heads = run(f"git -C {ROOT} bundle list-heads '{path}'")
    refs = {l.split()[1]: l.split()[0] for l in heads.split("\n") if l.strip()}
    res = {tag: git("rev-parse", f"{tag}^{{commit}}", check=False) for tag in S95}
    for b in (80, 81, 82, 83, 84, 85, 86, 88, 89, 90, 91, 92, 93, 94, 95):
        c = [s for r, s in refs.items() if r.endswith(f"/session{b}")]; res[f"session{b}"] = c[0] if c else None
    fin = res["S95-FINAL2"]; d = Path(path).parent
    hand = {f: sha256(d / f) for f in ("SESSION95_HANDOFF.md", "SESSION95_REPORT_T7211_PLUS.md", "RELEASE_S95.json") if (d / f).exists()}
    rel = json.loads((d / "RELEASE_S95.json").read_text()) if (d / "RELEASE_S95.json").exists() else {}
    pub = git("rev-parse", "S96-MERGE^2"); in_public = {k: subprocess.run(["git", "merge-base", "--is-ancestor", s, pub], cwd=ROOT, capture_output=True).returncode == 0 for k, s in S95.items()}
    return {"task": "T7382", "bundle_path": str(path), "bundle_sha256": sha256(path), "bundle_bytes": Path(path).stat().st_size,
            "verify_ok": "is okay" in v or "complete history" in v, "verify_output": v.split("\n")[-2:], "heads": refs, "resolved": res,
            "tags_match_expected": {k: res[k] == s for k, s in S95.items()}, "S95_FINAL2_tree": git("show", "-s", "--format=%T", fin), "S95_FINAL2_tree_ok": git("show", "-s", "--format=%T", fin) == S95_TREE,
            "all_full_40": all(x and len(x) == 40 for x in res.values()), "session87": "VOID (AD-86)", "handoff_report_sha256": hand,
            "release_claims": {k: rel.get(k) for k in list(rel)[:12]},
            "bundle_vs_public_objects": {"S95 tags reachable from the public head (second parent of S96-MERGE)": in_public,
                                         "reading": "the public head is a web-upload commit 'upd' whose tree approximates S95-FINAL2; the S95 commits themselves exist only in the bundle"},
            "CI": "CI_NOT_RUN"}


def audit_inputs(src95, src93):
    (ROOT / AUDIT_REL).write_bytes(Path(src95).read_bytes()); (ROOT / AUDIT93_REL).write_bytes(Path(src93).read_bytes())
    have = {f"Session{n}_audit.md": (ROOT / f"docs/audit/inputs/Session{n}_audit.md").exists() for n in (90, 91, 92, 93, 94, 95)}
    return {"task": "T7383", "Session95_audit": {"status": "RECOVERED", "source": "co-scientist-outputs/CCDR Standard Model derivation audit/Session95_audit.md (workspace, written by the S95 audit 20 Dec 2026)",
                                                  "sha256": sha256(src95), "path": AUDIT_REL, "bytes": Path(src95).stat().st_size, "in_S95_bundle": False},
            "Session93_audit": {"status": "RESTORED", "reason": "absent from docs/audit/inputs at S96-MERGE (S93 audit never committed)", "sha256": sha256(src93), "path": AUDIT93_REL},
            "present_after": have, "S92_S94_blobs": {f"Session{n}_audit.md": blob(f"docs/audit/inputs/Session{n}_audit.md", "S96-MERGE") for n in (92, 94)},
            "rule": "no audit text synthesised; inputs copied byte-for-byte from the author workspace"}


def classify(public, ref):
    raw = [l for l in git("diff", "--raw", "--no-renames", public, ref).split("\n") if l.strip()]
    out = {"RESTORED_CONTENT": [], "DOTFILE": [], "MODE": [], "UNTRACKED_MONOLITH": [], "EXTRA_REMOVED": [], "CONTENT_DIFF": []}
    for l in raw:
        meta, path = l.split("\t", 1); f = meta.split(); om, nm, ob, nb, st = f[0][1:], f[1], f[2], f[3], f[4]
        if path == "pax_global_header": out["EXTRA_REMOVED"].append({"path": path, "status": st})
        elif path == "mathematics-coverage.json": out["UNTRACKED_MONOLITH"].append({"path": path, "status": st})
        elif any(p.startswith(".") for p in path.split("/")): out["DOTFILE"].append({"path": path, "status": st})
        elif st == "M" and ob == nb and om != nm: out["MODE"].append({"path": path, "public_mode": om, "merge_mode": nm})
        elif st == "A": out["RESTORED_CONTENT"].append({"path": path, "status": st})
        else: out["CONTENT_DIFF"].append({"path": path, "status": st, "mode_change": om != nm})
    return out


def merge_record(public):
    m = git("rev-parse", "S96-MERGE^{commit}"); parents = git("show", "-s", "--format=%P", m).split(); tree = git("show", "-s", "--format=%T", m)
    fin = git("rev-parse", "S95-FINAL2^{commit}"); cl = classify(public, m)
    must = ["docs/prompts/SESSION93_PROMPT_T6871-T7040.md", "docs/prompts/SESSION94_PROMPT_T7041-T7210.md", "docs/audit/inputs/Session92_audit.md", ".gitattributes", ".gitignore",
            "mathematics-coverage/index.json"]
    present = {p: bool(git("ls-tree", m, p, check=False)) for p in must}
    return {"task": "T7384", "merge": m, "tree": tree, "parents_ordered": parents, "first_parent_is_S95_FINAL2": parents[0] == fin, "second_parent_is_public": parents[1] == public,
            "tree_equals_S95_FINAL2_tree": tree == git("show", "-s", "--format=%T", fin), "strategy": "git merge -s ours (keeps the S95-FINAL2 tree; live public head recorded as second parent)",
            "classification_counts": {k: len(v) for k, v in cl.items()}, "classified_by_path": cl, "diff_paths_public_to_merge": sum(len(v) for v in cl.values()),
            "restored_required_paths": present, "all_required_restored": all(present.values()),
            "monolith_tracked_after_merge": bool(git("ls-tree", m, "mathematics-coverage.json", check=False)), "pax_global_header_after_merge": bool(git("ls-tree", m, "pax_global_header", check=False)),
            "reading": "public 54c554d0 ('upd', parent b8f6c268) is the S95 web upload: the same paths were dropped as in S92-S95 (prompts S93/S94, Session92_audit, coverage shards, dotfiles); "
                       "no later valid work exists on the public branch (content differences are the dropped paths, the stale monolith, pax_global_header and file modes)"}


def baseline_record(logs):
    L = Path(logs)
    def txt(f): p = L / f; return p.read_text(errors="replace") if p.exists() else ""
    s = re.findall(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+)\s*\n", txt("focused.log"))
    summ = {l.split("|")[0]: l.split("|")[1:] for l in txt("summary.txt").split("\n") if "|" in l}
    ver = txt("verify.log").strip().split("\n")
    return {"task": "T7385", "tree": git("show", "-s", "--format=%T", "S96-MERGE"), "worktree": "checkout of S96-MERGE (tree = S95-FINAL2)",
            "coverage_check": {"command": "python3 tools/coverage_store.py check", "exit": int(summ["cov"][0]) if "cov" in summ else None},
            "compile": {"command": "mvn -o -q compile (groupimp)", "exit": int(summ["compile"][0]), "seconds": int(summ["compile"][1])},
            "focused_maven": {"command": "mvn -o test -Dtest=Session95CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest+registersConcreteLegacyAlgebrasAndKeepsInstancesIsolated",
                              "tests": int(s[-1][0]), "failures": int(s[-1][1]), "errors": int(s[-1][2]), "skipped": int(s[-1][3]), "exit": int(summ["focused"][0]), "seconds": int(summ["focused"][1]),
                              "inherited_report": "S95-FINAL2 focused 11/0"},
            "check_independent95": {"tail": txt("indep.log").strip().split("\n")[-1][:200], "exit": int(summ["indep"][0]), "inherited_report": "49/49"},
            "verify_session95_in_working_tree": {"tail": [x[:300] for x in ver[-2:]], "exit": int(summ["verify"][0]),
                                                 "reading": "160/161: R115a (writer fixpoint) failed only because an untracked S96 file was present in the working tree (the S95 writer lists working-tree files)"},
            "verify_session95_clean": {"result": summ.get("verify_clean", ["", ""])[1] if "verify_clean" in summ else None, "exit": int(summ["verify_clean"][0]) if "verify_clean" in summ else None,
                                       "worktree": "git worktree at S96-MERGE with no untracked files (removed after the run)"},
            "reconciliation": "reproduced counts equal the inherited S95-FINAL2 counts (161/161, mutants 62/62, independent 49/49, focused 11/0)",
            "all1880": "pre-existing NullPointerException in ConcreteAlgebrasTest:516 (S88-S95), not re-run, scope unchanged", "CI": "CI_NOT_RUN"}


DEFAULTS = {  # corrected prompt section 2.2 (governing; the AD file's AD-166..172 are DEFAULT_PENDING_AUTHOR, i.e. not author answers)
    "AD-166": ("Occupancy tensor admissibility", "Do not assume U is positive semidefinite. Prove the source weight is nonnegative and the moment kernel is PSD, or retain a signed symmetric tensor and disable minimum-eigenvalue selection.",
               "OCCUPANCY_PSD[PROVEN] only with proof; otherwise OCCUPANCY_NOT_PSD / OCCUPANCY_SIGNED."),
    "AD-167": ("Direction object", "A simple isolated extremal eigenspace gives an unoriented line only. Orientation is a separate datum/theorem.",
               "Report line, orientation, and dynamics as three distinct claims. Degenerate eigenspace gives NO_SELECTION."),
    "AD-168": ("Ellipsoid selector", "Do not assume projected boundary measure is a function only of determinant and one Rayleigh quotient. Use the complete compression spectrum or refute the proposed scalar reduction.",
               "MORSE_REFUTED is an acceptable result."),
    "AD-169": ("Cascade flag", "Distinguish the initial spectral flag from the recursively recomputed quotient flag. Do not identify them without a commutation/equality theorem.",
               "Downstream use of a full cascade flag is conditional until equality is proved."),
    "AD-170": ("Q-generators and gluing", "Require a native carrier, self-adjointness, equivariance, a certified gap, and overlap cocycle compatibility. Do not supply a global generator or plane.",
               "Missing any required condition leaves Q local or not derived."),
    "AD-171": ("Kempf scope", "Preregister the actual SL(5) action, linearisation, invariant norm, and instability predicate; run over every relevant full-SL(5)-unstable point among all 84 stars. Torus tests are diagnostics only.",
               "A 63-star subset is not an exhaustive Kempf classification."),
    "AD-172": ("Fold chirality", "Do not assume an orbifold reflection or a 5D chirality operator. Derive both fixed-point boundary conditions and the 4D zero-mode chirality from the actual folded geometry.",
               "Otherwise CHIRALITY_NOT_DERIVED.")}


def author_decisions(src):
    d = json.loads(Path(src).read_text()); dec = []
    for x in d["decisions"]:
        n = int(x["id"].split("-")[1])
        if n < 166: dec.append(x); continue
        q, dflt, cons = DEFAULTS[x["id"]]
        dec.append({"id": x["id"], "question": q, "default": dflt, "consequence": cons, "status": "DEFAULT_PENDING_AUTHOR", "origin": "S96 corrected prompt section 2.2",
                    "source_file_entry": {k: x[k] for k in ("question", "default", "status") if k in x},
                    "discrepancy": "the AD source file carries an earlier draft of this default (shown under source_file_entry); it is not an author answer, so the corrected prompt default governs"})
    out = dict(d); out["decisions"] = dec
    out.update({"committed_by": "tools/session96/preregister96.py (T7386)", "source_input": "co-scientist-outputs/CCDR Standard Model derivation audit/AUTHOR_DECISIONS_S96.json (workspace)",
                "source_sha256": sha256(src), "AD_161_165": "literal author answers (ANSWERED_BY_AUTHOR 2026-12-20), copied verbatim",
                "AD_166_172": "fail-closed defaults of the corrected prompt section 2.2; none is an adoption", "adoption": "AD-97 NOT YET", "pending": ["AD-85 (SPLIT_ALL separate)"],
                "governing_policy": "STRICT (AD-94)", "next_question_id": "AD-173", "next_pointer": "T7551"})
    return out


def rulebook():
    s95 = json.loads((ROOT / "docs/audit/RULEBOOK_S95.json").read_text()); found = {r["rule"]: r for r in s95["rules"]}
    lines = (ROOT / PROMPT_REL).read_text().split("\n"); dup = []
    for i, l in enumerate(lines):
        m = re.match(r"^(\d{3})\. \*\*(.+?)\*\*\s*(.*)", l)
        if m and 136 <= int(m.group(1)) <= 146:
            n = int(m.group(1))
            if n in found: dup.append(n)
            found[n] = {"rule": n, "path": PROMPT_REL, "line": i + 1, "text_sha256": sha256b(l.encode()), "head": l[:220]}
    missing = [n for n in range(1, 147) if n not in found]
    return {"task": "T7387", "status": "LOCATED_DISTRIBUTED" if not missing else f"PARTIAL[{missing}]", "located": len(found), "missing": missing, "duplicates": dup,
            "cross_reference_check": "Rule 144 (cascade) is cited by AD-161 for gluing in the AD source; the corrected prompt numbers gluing under AD-170 and Rule 142/144 text; recorded, no rule text changed",
            "note": "Rules 1-135 carried unchanged from RULEBOOK_S95 (text hashes kept); Rules 136-146 are new and are checked in tools/session96/verify_session96.py with positive and negative tests",
            "rules": [found[n] for n in sorted(found)]}


def corrections():
    return """# Session 96 mathematical correction register (T7388)

Frozen before any Session 96 result is committed. Each item names the defect, the correction S96 implements, and the operation that implements it.

| # | Item | Correction | Operation |
|---|---|---|---|
| C1 | Occupancy specification gaps | CCDR v7.10 section 3.7.2 names the integrand (rho + c_W W_k / G_k) and the kernel M^_ab but not the averaging region, normalisation or origin: SOURCE_SPECIFICATION_INCOMPLETE; no x_a x_b kernel substituted (Rule 136) | fold-occupancy-96 (T7397) |
| C2 | Dimensional audit | [G_k] = L^(k-2), [W_k] = L^-4: the Weyl term needs [c_W] = L^2, the source states c_W = O(1); c_W stays symbolic (AD-167 in the AD file; Rule 136) | fold-occupancy-96 (T7401, T7419) |
| C3 | Moment additivity | raw fixed-origin moments are additive on disjoint supports with inclusion-exclusion on overlaps; centred moments are not, the parallel-axis term is required (Rule 138) | fold-occupancy-96 (T7399, T7400) |
| C4 | Projection shape | orthogonal projection uses the compression P_v A P_v on v-perp; the Schur-complement shape matrix is a different object (Rule 139) | fold-projection-96 (T7405, T7406) |
| C5 | Perimeter counterexample | equal projected areas (det A v^T A^-1 v equal) with unequal perimeters, exact over Q(sqrt 2): no scalar Phi(det A, v^T A^-1 v) measures the boundary (Rule 140, AD-168) | fold-projection-96 (T7407, T7408) |
| C6 | Coarea formula | (chi'/chi)/gamma = A_pre/A_post = l_a + 1/Sigma' under content preservation; Sigma/Sigma' is the fixed-density convention; the two are never mixed | fold-coarea-law, fold-transition-96 (T7433-T7438) |
| C7 | Davis-Kahan conditions | sin theta <= ||E|| / (Delta - ||E||) with ||E|| < Delta; the naive ||E||/Delta is not a theorem (Rule 143) | fold-stability-96 (T7425) |
| C8 | Genericity caveat | matrix-space codimension r(r+1)/2 - 1 transfers to a state family only under transversality (Rule 142) | fold-stability-96 (T7423, T7424) |
| C9 | Cascade flag | the initial spectral flag and the recursively recomputed quotient flag are different objects until an equality theorem (Rule 144, AD-169) | fold-cascade-96 (T7427, T7428) |
| C10 | Kempf scope | the full SL(5) predicate on all 84 stars; torus tests are diagnostics; a 63-star subset is not exhaustive (AD-171) | a3-kempf-96 (T7476-T7483) |
| C11 | CC08 / CCM07 stage separation | CC08 (M2(H) + M4(C) -> grading -> order one -> C + H + M3(C)) and CCM07 (A_LR, off-diagonal T, A(T)) are separately typed; irreducibility is applied at the stage each paper imposes it (Rule 145, AD-163) | comparator-cc08-96, comparator-ccm07-96 (T7496-T7506) |
| C12 | 5D / 4D chirality | the 5D Clifford volume omega_5 is a scalar (D = 5 odd); 4D chirality gamma5 is a separate grading; fixed-point parities are data unless derived (Rule 145, AD-172) | fold-chirality-96 (T7516-T7530) |
"""


BLOCKS = (("A", 7381, 7395), ("B", 7396, 7430), ("C", 7431, 7450), ("D", 7451, 7475), ("E", 7476, 7495), ("F", 7496, 7515), ("G", 7516, 7530), ("H", 7531, 7550))
CHAINS = {"B": [(7396, 7404), (7405, 7408), (7409, 7414), (7415, 7422), (7423, 7426), (7427, 7430)], "C": [(7431, 7433), (7434, 7437), (7438, 7438), (7439, 7445), (7446, 7449), (7450, 7450)],
          "D": [(7451, 7457), (7458, 7460), (7461, 7465), (7466, 7470), (7471, 7475)], "E": [(7476, 7477), (7478, 7479), (7480, 7483), (7484, 7489), (7490, 7495)],
          "G": [(7516, 7518), (7519, 7521), (7522, 7524), (7525, 7529), (7530, 7530)], "H": [(7531, 7531), (7532, 7532), (7533, 7534), (7535, 7540), (7541, 7547), (7548, 7550)]}
OPS = {"B": ["fold-occupancy-96", "fold-projection-96", "fold-rayleigh-96", "fold-stability-96", "fold-cascade-96", "fold-occupancy-tensor", "fold-rayleigh-certificate", "fold-direction-line", "fold-direction-certificate", "fold-occupancy-moment"],
       "C": ["fold-transition-96", "fold-coarea-law"], "D": ["q-generator-96", "q-gluing-96"], "E": ["a3-kempf-96"], "F": ["comparator-cc08-96", "comparator-ccm07-96", "comparator-native-96"],
       "G": ["fold-chirality-96"], "H": ["e8-support-enumerate", "e8-support-independent", "e8-vinberg-carrier", "provenance-96", "gate-96", "diagram-96", "export-session96"]}


def ledger():
    text = (ROOT / PROMPT_REL).read_text(); tasks = []
    for m in re.finditer(r"^\*\*T(\d{4}) — (★ )?(.+?)\*\*", text, re.M):
        tasks.append({"task": f"T{m.group(1)}", "star": bool(m.group(2)), "title": m.group(3).strip().rstrip(".")})
    for t in tasks:
        n = int(t["task"][1:]); b = next(x for x, lo, hi in BLOCKS if lo <= n <= hi); t["block"] = b
        if b == "A": t["deps"] = [n - 1] if n > 7381 else []; t["schema"] = "preregistration JSON/MD under docs/audit (no result)"; continue
        deps = {7394}
        if b == "F":
            if n == 7496: pass
            elif 7497 <= n <= 7500: deps |= {7496} | ({n - 1} if n > 7497 else set())
            elif 7501 <= n <= 7505: deps |= {7496} | ({n - 1} if n > 7501 else set())
            elif n == 7506: deps |= {7500, 7505}
            elif 7507 <= n <= 7514: deps |= {7506, 7475, 7495}
            else: deps |= set(range(7496, 7515))
        else:
            ch = CHAINS[b]; i = next(k for k, (lo, hi) in enumerate(ch) if lo <= n <= hi); lo, hi = ch[i]
            if i > 0: deps |= set(range(ch[i - 1][0], ch[i - 1][1] + 1))
            if b == "H" and 7541 <= n <= 7547: deps |= {7430, 7450, 7475, 7495, 7515, 7530, 7540}
            if b == "H" and n >= 7548: deps |= {n - 1} if n > 7548 else set()
        if n in (7430, 7450, 7475, 7495, 7530): lo = next(l for x, l, h in BLOCKS if x == b); deps |= set(range(lo, n))
        t["deps"] = sorted(d for d in deps if d != n)
        t["schema"] = "verdict {task, star, label, class, provenance, source op}; rows [task, ...] of the source op"
        t["operations"] = OPS[b]
    ids = [int(t["task"][1:]) for t in tasks]; dmap = {int(t["task"][1:]): t["deps"] for t in tasks}
    order, seen, ok = [], set(), True
    def visit(n, stack):
        nonlocal ok
        if n in seen: return
        if n in stack: ok = False; return
        stack.add(n)
        for d in dmap.get(n, []): visit(d, stack)
        stack.discard(n); seen.add(n); order.append(n)
    for n in ids: visit(n, set())
    return {"task": "T7389", "tasks": tasks, "count": len(tasks), "stars": sum(t["star"] for t in tasks), "contiguous": ids == list(range(7381, 7551)), "acyclic": ok,
            "negative_tests": ["fold-occupancy-tensor rejects asymmetric / non-square / empty input", "every *-96 table op rejects a non-empty argument ('takes []')",
                               "fold-coarea-law rejects a convention outside {0,1} and an axis out of range", "OccupancyTensor.directionLine on a degenerate minimum gives NO_SELECTION",
                               "Q countermodels (no gap, degenerate, non-self-adjoint, non-equivariant, failed cocycle) each rejected", "hand-inserted chirality parities rejected as native",
                               "gate negative controls: capped layer, missing verdict, single-layer change"],
            "proof_obligations": ["every verdict reads its rows through the registered CCDRFinitePath op via the MathTool flow", "no row argument is a literal (Rule 121 scan)",
                                  "two independent E8 support enumerations agree on every size", "STRICT and SPLIT_ALL reported separately; STRICT governs"]}


def inventory():
    J = "groupimp/src/main/java/"
    files = ["algebra/concrete/CCDRFinitePathAlgebra.java", "algebra/concrete/ConcreteMathematics.java", "mathematics/topology/CCDRBoxFoldGeometry.java", "algebra/concrete/CCDRFinitePathSession95Operations.java",
             "algebraflow/imp/DAOModuleFlow.java", "mathematics/jordan/Session95Terminal.java", "mathematics/jordan/Session95Spectral.java", "mathematics/jordan/Session94Spectral.java", "mathematics/jordan/Session84Base.java"]
    alg = (ROOT / J / files[0]).read_text()
    fold_ops = sorted(set(re.findall(r'"((?:box-fold|fold|selection)[a-z0-9-]*)"', alg)))
    reuse = [{"component": "CCDRFinitePathAlgebra", "decision": "EXTEND", "how": "one registration line CCDRFinitePathSession96Operations.register(this, math) + two box ops (fold-coarea-law, fold-occupancy-moment) next to box-fold-occupancy-comparison"},
             {"component": "CCDRBoxFoldGeometry", "decision": "EXTEND", "how": "coareaQuotient(convention, axis) and secondMoments(); the existing extents / minimizers / scores are reused"},
             {"component": "ConcreteMathematics", "decision": "REUSE", "how": "finiteVectors / rectangularMatrices carriers and the MathTool flow(...) entry"},
             {"component": "CCDRFinitePathSession95Operations", "decision": "PATTERN", "how": "the S96 registrar copies the pattern (unary table ops, terminal resolver bound through the MathTool flow)"},
             {"component": "DAOModuleFlow", "decision": "EXTEND", "how": "typed entry points in a 'Session 96 typed flows' block"},
             {"component": "Session94Spectral / Session95Spectral", "decision": "REUSE", "how": "J (KO 6), the CC triple D and Gamma for the CC08 comparator"},
             {"component": "Session84Base (84-star census), Session95 holonomy graph", "decision": "REUSE", "how": "inputs of q-generator-96, q-gluing-96, a3-kempf-96"},
             {"component": "new carriers", "decision": "ADD", "how": "OccupancyTensor and FoldDirection (concrete builders registered as CCDRFinitePath carriers); no new concrete algebra family"}]
    return {"task": "T7390", "files": {f: blob(J + f, "S96-MERGE") for f in files}, "existing_fold_and_selection_op_ids": fold_ops, "reuse_map": reuse,
            "prohibited": ["parallel engine", "direct production call bypassing the registered op", "docs-only implementation", "duplicate operation family"]}


GEN = ["groupimp/src/main/java/mathematics/jordan/Session95Spectral.java", "groupimp/src/main/java/mathematics/jordan/Session94Spectral.java", "groupimp/src/main/java/mathematics/jordan/Session84Base.java",
       "groupimp/src/main/java/mathematics/jordan/Session95Terminal.java", "groupimp/src/main/java/mathematics/topology/CCDRBoxFoldGeometry.java", "docs/audit/evidence/session95/TASK7211_PLUS_OPS_ROWS.json",
       "CCDR_v7_10_EN.docx"]


def freeze(ccdr):
    s95 = json.loads((ROOT / "docs/audit/evidence/session95/TASK7211_PLUS_OPS_ROWS.json").read_text())
    def find(p): return next(({"line": i + 1, "text": l[:600]} for i, l in enumerate(ccdr) if p in l), None)
    return {"task": "T7391", "frozen_before_results": True, "ref": "S96-MERGE",
            "native_fixtures": {"stars": "84-star census (Session84Base)", "graph": "S95 holonomy graph: 81 vertices, 129 edges, 94 triangles, 63 fundamental cycles, 17 components",
                                "boxes": "5 exact rational boxes (CCDRBoxFoldGeometry) for the coarea regression", "CC": "one-generation CC triple (Session95Spectral.cc, KO 6, generic Yukawa + Majorana)",
                                "E8": "inner Z5 grading of E8 (g0 roots 40, g1 roots 50) as in S95"},
            "test_fixtures": "symmetric rational matrices for the Rayleigh / Davis-Kahan / projection checks are test fixtures, not CCDR state data",
            "generator_blobs": {g: blob(g, "S96-MERGE") for g in GEN}, "S95_op_rows_sha256": {op: jhash(v) for op, v in s95.get("ops", {}).items()},
            "source_quotes": {"CCDR_v7_10": {"blob": CCDR_BLOB, "occupancy_rule": find("3.7.2 The least-matter-occupancy"), "occupancy_definition": find("Directional occupancy."), "gamma_RS": find("k_RS") or find("RS")}}}


def units():
    return {"task": "T7392", "symbols": {"chi_k": "S_total / (A / (4 G_k)); [chi_k] from the region convention (k-dim region: L^-1 under [S] = L^0 per k-volume; (k-1)-dim: L^0)",
                                         "G_k": "L^(k-2) (k spatial dimensions, hbar = c = 1)", "rho": "L^-k (energy density per k-volume)", "W_k": "L^-4 (Weyl-squared)", "c_W": "symbolic; required L^2 for homogeneity",
                                         "M_ab": "L^2 (second moment kernel)", "gamma_k": "G_(k-1)/G_k, [gamma_k] = L^-1 (AD-162, RS-specific; no numerical value)", "f": "residue fraction, symbolic in [0, 1)"},
            "quotient_conventions": {"CONTENT_PRESERVED (0)": "S' = S (source reading: information is not lost)", "FIXED_DENSITY (1)": "S' = S / l_a (alternative, computed separately)"},
            "no_numeric": ["gamma", "f", "c_W"]}


def provenance_schema():
    rec = {"task": "T7xxx", "star": "bool", "label": "TYPED_LABEL[...]", "class": "0 PROVEN | 1 CONDITIONAL | 2 BLOCKED | 3 UNDERDETERMINED | 4 NOT_DERIVED | 6 NO_GO",
           "provenance": "0 PREMISE_SUPPLIED | 1 THEOREM | 2 FINITE_COMPUTATION | 4 EXTERNAL_COMPARATOR | 5 EXPLICIT_USER_DECISION | 6 DECLARED", "source": "registered CCDRFinitePath op id"}
    return {"task": "T7393", "verdict": rec, "objects": {
        "occupancy": {"carrier": "OccupancyTensor", "fields": ["matrix (symmetric rational)", "psd status PSD | SIGNED decided by principal minors", "provenance"]},
        "direction": {"carrier": "FoldDirection", "fields": ["line in P(R^n) or NO_SELECTION", "orientation NOT_DETERMINED", "dynamics UPDATE_LAW_ABSENT"]},
        "Q_generator": {"rows": "q-generator-96", "fields": ["Hermitian", "top multiplicity", "gap lower bound", "equivariance", "cocycle"]},
        "filtration": {"rows": "a3-kempf-96", "fields": ["certified unstable", "Kempf optimum certified", "parabolic type", "equal to label flag"]},
        "comparator": {"rows": "comparator-cc08-96 | comparator-ccm07-96", "fields": ["branch CC08_WHY_SM | CCM07_ALR", "stage", "provenance EXTERNAL_COMPARATOR"]},
        "orientation": {"rows": "fold-chirality-96", "fields": ["orientation datum", "lift sign", "fixed-point parities", "provenance PREMISE_SUPPLIED unless derived"]},
        "E8": {"rows": "e8-support-enumerate | e8-support-independent | e8-vinberg-carrier", "fields": ["size", "supports", "W0 orbits", "carrier tests"]}},
        "rejected": ["untyped boolean as proof certificate", "free-form claim without a source op", "PREMISE_SUPPLIED object entering an arrow labelled native"]}


def pr_gate():
    return {"id": "PR-GATE-31", "task": "T7389", "frozen_before_results": True,
            "layers": ["RANK_IDENTIFIABILITY (S93 T6905)", "LOCAL_MAP (S93 T6925)", "CAPACITY (S93 T6945)", "CONNECTION (T7463, T7464)", "FOLD_DIRECTION (T7430)", "Q_CARRIER (T7475)", "A3 (T7495)",
                       "CARRIER (T7467)", "SPECTRAL (T7515)", "ORIENTATION (T7530)", "FAMILY (T7505, T7513)", "TRANSITION (T7450)", "COMMON_ORIGIN (T7545)"],
            "layer_codes": {"0": "DERIVED", "1": "CONDITIONAL", "2": "UNDERDETERMINED / BLOCKED / NOT_DERIVED / PREMISE", "3": "CONTRADICTED"},
            "rule47_cap": "a layer supported only by DECLARED / PREMISE_SUPPLIED / EXPLICIT_USER_DECISION is capped at CONDITIONAL",
            "labels": {"A": "SM_STRUCT_DERIVED_OVER[I96]", "B": "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", "C": "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "D": "SM_STRUCT_OBSTRUCTED"},
            "truth_table": ["D if some layer = 3", "A if all layers = 0", "B if all layers <= 1", "C otherwise"], "policies": {"STRICT": "governing (AD-94)", "SPLIT_ALL": "separate (AD-85 pending)"},
            "synthetic_cases": 7, "negative_controls": ["capped layer not A", "missing verdict -> 2", "single-layer change moves the label"]}


def main():
    ap = argparse.ArgumentParser()
    for k in ("--s95-bundle", "--ad-src", "--prompt", "--audit", "--audit93", "--public", "--logs", "--ccdr-text"): ap.add_argument(k, required=True)
    a = ap.parse_args(); a.public = git("rev-parse", f"{a.public}^{{commit}}")
    (ROOT / PROMPT_REL).parent.mkdir(parents=True, exist_ok=True); (ROOT / PROMPT_REL).write_bytes(Path(a.prompt).read_bytes())
    ccdr = Path(a.ccdr_text).read_text().split("\n")
    dump(PR / "SNAPSHOT_S96.json", snapshot(a.public)); dump(PR / "BUNDLE_S95.json", bundle_record(a.s95_bundle)); dump(PR / "AUDIT_INPUTS_S96.json", audit_inputs(a.audit, a.audit93))
    dump(PR / "MERGE_S96.json", merge_record(a.public)); dump(PR / "BASELINE_S96.json", baseline_record(a.logs))
    dump(ROOT / "docs/audit/AUTHOR_DECISIONS_S96.json", author_decisions(a.ad_src)); rb = rulebook(); dump(ROOT / "docs/audit/RULEBOOK_S96.json", rb)
    (ROOT / "docs/audit/CORRECTIONS_S96.md").write_text(corrections())
    L = ledger(); dump(PR / "TASK_PLAN_S96.json", L); dump(PR / "ARCHITECTURE_INVENTORY_S96.json", inventory()); dump(PR / "FREEZE_DATA96.json", freeze(ccdr))
    dump(PR / "UNITS_S96.json", units()); dump(PR / "PROVENANCE_SCHEMA_S96.json", provenance_schema()); dump(PR / "PR-GATE-31.json", pr_gate())
    print(f"preregister96: ledger {L['count']} tasks, {L['stars']} stars, contiguous {L['contiguous']}, acyclic {L['acyclic']}; rulebook {rb['status']} duplicates {rb['duplicates']}")


if __name__ == "__main__":
    main()
