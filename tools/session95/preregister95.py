#!/usr/bin/env python3
"""Session 95 Block A (T7211-T7225): input snapshot, S94 bundle, S95-MERGE record by path, baseline, errata N1-N9 (ERRATA_S94_IN_S95.md), AUTHOR_DECISIONS_S95,
rulebook 117-135 (located in the committed prompt copy), frozen data (hashes + source quotes), PR-ALG95, PR-SM95, PR-TRIG95, PR-GATE-30 and the task ledger / DAG.
Administrative / protocol only: no Session 95 mathematical result is computed here and nothing under groupimp/src/main/ is touched.
Disclosure (T7225): the Session 95 operations were designed (not run) before this preregistration was committed; the exploratory work before PREREG consisted of reading the S94
sources and extracting the CCDR / Synthesis text (pandoc plain, --wrap=none). The PR files freeze the method; they are not a blind preregistration of a never-seen problem.
Usage: python3 tools/session95/preregister95.py --s94-bundle PATH --ad-src PATH --prompt PATH --audit PATH --public SHA --logs DIR --ccdr-text PATH --syn-text PATH"""
import argparse, hashlib, json, re, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
sys.path.insert(0, str(ROOT / "tools")); import coverage_store  # noqa: E402
EV = ROOT / "docs/audit/evidence/session95"; PR = EV / "preregistration"
PROMPT_REL = "docs/prompts/SESSION95_PROMPT_T7211-T7380.md"; AUDIT_REL = "docs/audit/inputs/Session94_audit.md"
S94 = {"S94-MERGE": "c70354e6e32ac63bbc697280d6496a5414a71df0", "S94-PREREG": "a11b47bce3f8a23369f24760899f552f6e58e5cc", "S94-FLOW": "1081cd471c8cca0fe7f052569c50d0c301c9c132",
       "S94-FLOW2": "4169a34213a61c96bf5a79a0ec40a2e36cd0069b", "S94-RESULTS": "b77848bfbd604b337aef764e14a76f55d861d051", "S94-VERIFY": "da75dd226d9558da162425075b1f9f8cb633fd36",
       "S94-FINAL": "5d8c6426cd19e35a6b11f7d95873b19bdec2db62"}
S94_TREE = "d5dd896a190472d25b328d70eb00cb0ed3de59ae"
CCDR_BLOB = "6ed065041d3ac1cce157be1cbbd0314666bc6ae3"; SYN_BLOB = "9ac4bba1e0c8b232d6a36d9da9ac549035c9b199"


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
    return {"task": "T7211", "branch": git("branch", "--show-current"), "head": info("HEAD"), "public_head": info(public),
            "public_refetched": {"remote": "https://github.com/rakovpublic/algebraphysicsflows", "ref": "ccdr-derivation-audit", "sha": public,
                                 "expected_in_prompt": "b8f6c268...", "equal": public.startswith("b8f6c268"), "note": "re-fetched in Session 95 before the merge (git ls-remote / fetch); recorded, not assumed"},
            "runtime": {"java": run("java -version 2>&1 | head -1"), "maven": run("mvn -v 2>&1 | head -1"), "python": run("python3 --version"),
                        "lean": run("/tmp/leanx/lean-4.15.0-linux/bin/lean --version 2>/dev/null || echo unavailable")},
            "operation_count_at_merge": {"concrete_operations": sum(1 for r in cov if r["id"].startswith("concrete-operation.")),
                                         "concrete_algebras": sum(1 for r in cov if r["id"].startswith("concrete-algebra.")),
                                         "CCDRFinitePath_operations": sum(1 for r in cov if r["id"].startswith("concrete-operation.CCDRFinitePath.")), "concepts": len(cov)},
            "graph_counts": {"vertices": 81, "edges": 129, "singular_edges": 2, "triangles": 94, "fundamental_cycles": 63, "components": 17, "complexes": 16, "stars": 84},
            "tracked_files_at_merge": len(git("ls-tree", "-r", "--full-tree", "--name-only", "S95-MERGE").split("\n")), "task_pointer": "T7211",
            "log_graph": git("log", "--graph", "--oneline", "--decorate", "-6", "S95-MERGE").split("\n")}


def bundle_record(path):
    v = run(f"git -C {ROOT} bundle verify '{path}' 2>&1"); heads = run(f"git -C {ROOT} bundle list-heads '{path}'")
    refs = {l.split()[1]: l.split()[0] for l in heads.split("\n") if l.strip()}
    res = {tag: git("rev-parse", f"{tag}^{{commit}}", check=False) for tag in S94}
    for b in (80, 81, 82, 83, 84, 85, 86, 88, 89, 90, 91, 92, 93, 94):
        c = [s for r, s in refs.items() if r.endswith(f"/session{b}")]; res[f"session{b}"] = c[0] if c else None
    fin = res["S94-FINAL"]
    return {"task": "T7212", "bundle_sha256": sha256(path), "bundle_bytes": Path(path).stat().st_size, "verify_ok": "is okay" in v or "complete history" in v, "verify_output": v.split("\n")[-2:],
            "heads": refs, "resolved": res, "tags_match_expected": {k: res[k] == s for k, s in S94.items()}, "S94_FINAL_tree": git("show", "-s", "--format=%T", fin),
            "S94_FINAL_tree_ok": git("show", "-s", "--format=%T", fin) == S94_TREE, "all_full_40": all(x and len(x) == 40 for x in res.values()), "session87": "VOID (AD-86)"}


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
    m = git("rev-parse", "S95-MERGE^{commit}"); parents = git("show", "-s", "--format=%P", m).split(); tree = git("show", "-s", "--format=%T", m)
    fin = git("rev-parse", "S94-FINAL^{commit}"); cl = classify(public, m)
    must = ["docs/prompts/SESSION93_PROMPT_T6871-T7040.md", "docs/prompts/SESSION94_PROMPT_T7041-T7210.md", "docs/audit/inputs/Session92_audit.md", ".gitattributes"] + \
           [f"mathematics-coverage/concepts-0{i}.json" for i in range(6)] + ["mathematics-coverage/index.json"]
    present = {p: bool(git("ls-tree", m, p, check=False)) for p in must}
    return {"task": "T7213", "merge": m, "tree": tree, "parents_ordered": parents, "first_parent_is_S94_FINAL": parents[0] == fin, "second_parent_is_public": parents[1] == public,
            "tree_equals_S94_FINAL_tree": tree == git("show", "-s", "--format=%T", fin), "strategy": "git merge -s ours (keeps the S94-FINAL tree; public head recorded as second parent)",
            "classification_counts": {k: len(v) for k, v in cl.items()}, "classified_by_path": cl, "diff_paths_public_to_merge": sum(len(v) for v in cl.values()),
            "restored_required_paths": present, "all_required_restored": all(present.values()),
            "monolith_tracked_after_merge": bool(git("ls-tree", m, "mathematics-coverage.json", check=False)), "pax_global_header_after_merge": bool(git("ls-tree", m, "pax_global_header", check=False)),
            "N1_reading": "public b8f6c268 is the S94 web upload: new directories (docs/prompts S93/S94, docs/audit/inputs, mathematics-coverage/ shards) and dotfiles were dropped; a stale monolith and pax_global_header were uploaded; 100 file modes differ"}


def baseline_record(logs):
    L = Path(logs)
    def txt(f): p = L / f; return p.read_text(errors="replace") if p.exists() else ""
    s = re.findall(r"Tests run: (\d+), Failures: (\d+), Errors: (\d+), Skipped: (\d+)\s*\n", txt("base_focused.log"))
    summ = {l.split()[0]: l.split()[1:] for l in txt("base_summary.txt").split("\n") if l.strip()}
    ind = re.findall(r"(\d+)/(\d+)", txt("base_indep.log").strip().split("\n")[-1] if txt("base_indep.log").strip() else "")
    ver = txt("base_verify.log").strip().split("\n")
    return {"task": "T7214", "tree": git("show", "-s", "--format=%T", "S95-MERGE"), "worktree": "clean checkout of S95-MERGE (tree = S94-FINAL)",
            "coverage_check": {"command": "python3 tools/coverage_store.py check", "exit": int(summ["cov"][0]) if "cov" in summ else None},
            "compile": {"command": "mvn -o -q compile (groupimp)", "exit": int(summ["compile"][0]) if "compile" in summ else None, "seconds": int(summ["compile"][1]) if "compile" in summ else None},
            "focused_maven": {"command": "mvn -o test -Dtest=Session94CriticalDerivationTest,ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest (groupimp)",
                              "tests": int(s[-1][0]) if s else None, "failures": int(s[-1][1]) if s else None, "errors": int(s[-1][2]) if s else None, "skipped": int(s[-1][3]) if s else None,
                              "exit": int(summ["focused"][0]) if "focused" in summ else None, "seconds": int(summ["focused"][1]) if "focused" in summ else None, "s94_reported": "10 / 0"},
            "check_independent94": {"tail": txt("base_indep.log").strip().split("\n")[-1][:300] if txt("base_indep.log").strip() else None, "exit": int(summ["indep"][0]) if "indep" in summ else None,
                                    "pass_total": [int(ind[-1][0]), int(ind[-1][1])] if ind else None, "s94_reported": "48/48"},
            "verify_session94": {"tail": [x[:300] for x in ver[-3:]], "exit": int(summ["verify"][0]) if "verify" in summ else None, "s94_reported": "134/134, mutants 49/49",
                                 "note": "first run in the S95 working tree: 133/134, only R115a (release fixpoint) failed because untracked S95 working files were listed by the S94 writer (CONTENT profile 179 vs 183); not an S94 regression"},
            "verify_session94_clean": {"tail": [x[:300] for x in txt("base_verify_clean.log").strip().split("\n")[-2:]], "exit": int(txt("base_summary2.txt").split()[1]) if txt("base_summary2.txt").strip() else None,
                                       "worktree": "git worktree at S95-MERGE with no untracked files (removed after the run)"},
            "all1880": "pre-existing NullPointerException in ConcreteAlgebrasTest#all1880RegisteredOperationsReturnIndependentExpectedValues (S88-S94), not re-run, scope unchanged", "CI": "CI_NOT_RUN"}


def ln(path, pat):
    for i, l in enumerate((ROOT / path).read_text().split("\n")):
        if pat in l: return i + 1, l.strip()
    return None, None


def errata(public):
    cl = classify(public, "S95-MERGE")
    T = "groupimp/src/main/java/mathematics/jordan/Session94Transition.java"; S = "groupimp/src/main/java/mathematics/jordan/Session94Spectral.java"; C = "groupimp/src/main/java/mathematics/jordan/Session94Carrier.java"
    n2, n2l = ln(T, "t.row(7166, k, true, k - 1)"); n2f, n2fl = ln(T, "for (int fam"); n3, n3l = ln(S, "b.doubletHalf == 1 && b.doublets == 1"); n4, n4l = ln(T, "t.row(7171, k, r, tested, strict, true)")
    n9, n9l = ln(C, "t.row(7107, 2, 1,")
    def paths(k): return "\n".join(f"  - `{x['path']}` ({x.get('status', '')})" for x in cl[k]) or "  - (none)"
    return f"""# Errata to the Session 94 record, recorded in Session 95 (T7215-T7218)

The S94 record (S94-FINAL `{S94['S94-FINAL']}`, tree `{S94_TREE}`) is immutable. These errata are binding on S95 and are implemented by S95 computations; nothing in the S94 tree is rewritten.

## N1 - upload channel (T7215)

Public head `{public}` (re-fetched) differs from S94-FINAL in {sum(len(v) for v in cl.values())} paths. Classes by path (computed by `tools/session95/preregister95.py`):

- RESTORED_CONTENT (new directories / docs paths dropped by the web upload):
{paths('RESTORED_CONTENT')}
- UNTRACKED_MONOLITH (stale tracked `mathematics-coverage.json`, removed by the merge):
{paths('UNTRACKED_MONOLITH')}
- EXTRA_REMOVED:
{paths('EXTRA_REMOVED')}
- DOTFILE:
{paths('DOTFILE')}
- MODE: {len(cl['MODE'])} paths (file-mode-only differences; listed in `docs/audit/evidence/session95/preregistration/MERGE_S95.json`)
- CONTENT_DIFF: {len(cl['CONTENT_DIFF'])} paths (listed in MERGE_S95.json)

This is the third session running (S92, S93, S94) in which the GitHub web upload dropped new directories and docs paths. The primary channel is `git push` from `session95.bundle` (Rule 127).

## N2 - T7166 is HARD_CODED (T7216)

`{T}` line {n2}: `{n2l}`.
The row writes the literal `true` and the formula `k - 1` instead of a computed Morse index. The enclosing loop `{n2fl}` (line {n2f}) runs over the *geometry* (box / ellipsoid), not over a deformation family, so the reported "both families" claim mixes two axes (Rule 122). Reclassified `HARD_CODED`; repaired by T7327-T7329 (source-derived homogeneity, axis separation) and policed by Rule 121.

## N3 - T7134 is METHOD_INVALID (T7216)

`{S}` line {n3}: `{n3l[:260]}`.
The criterion counts sector-pair *blocks* (`doublets`) and requires exactly one doublet block of |Y| = 1/2. The Chamseddine-Connes one-Higgs model itself has four doublet Yukawa blocks (nu-L, e-L, u-Q, d-Q), so the criterion rejects the comparator. Reclassified `METHOD_INVALID`; repaired by T7296-T7302 (irreducible summands of the fluctuation module, Rule 123).

## N4 - T7171 is TAUTOLOGICAL (T7217)

`{T}` line {n4}: `{n4l}`. Under the KK normalisation G_(k-r) = G_k / mu(fibre) the post-event ratio equals the pre-event ratio identically; the re-trigger claim carries no information. Repaired by T7338-T7340 (full f-dependent post-event map, Rules 124 and 132).

## N5 - A3 lies in the SL5 nullcone (T7217)

The one-line configuration (all labels equal) is destabilised by a one-parameter subgroup, so every non-constant SL5 invariant vanishes on it: SL5-invariant selectors are blind to A3 (Rule 117). Implemented in T7259-T7262.

## N6 - the 17 holonomy components are disconnected (T7217)

S94 T7064/T7066 computed holonomy per component; the components share no native transport, so a vacuum-fibre Q needs native inter-component gluing data. Decided in T7241-T7243.

## N7 - infrastructure gaps (T7218)

Toeplitz-only C*-layer (`OperatorAlgebraCStarAlgebra`), Wedderburn types in T7064 *inferred* from (dim A, commutant, centre) instead of certified by idempotents and matrix units, `BoundedLInfinityAlgebra` bounded to dim <= 4 / arity <= 3, Groebner only in `groebner-84` / NC completion. Addressed by the three new concrete algebras (AD-153), T7226-T7295.

## N8 - chi_k convention unlabelled (T7218)

S94 used chi_k without stating whether k counts spatial axes (literal CCDR v7.10 blob `{CCDR_BLOB[:8]}` pandoc line 39: "V is a k-dimensional spatial region", measure d^{{k}}x at line 45) or follows AD-121 (n = k - 1 spatial; the 5 -> 4 specialisation uses d^{{k-1}}x dt). Both readings are computed separately in T7327-T7328 (AD-155).

## N9 - T7107 moduli are a real-isometry artefact (T7218)

`{C}` line {n9}: `{(n9l or '')[:200]}`. The Kaehler-angle moduli exist for real-linear isometric embeddings S_x -> L_R; under the Hermitian isometry condition (totally real image) U(5) acts transitively on ordered orthonormal real n-frames and the moduli collapse to one orbit. Repaired in T7283-T7289 (AD-160, Rule 129).
"""


def author_decisions(src):
    d = json.loads(Path(src).read_text()); d = dict(d)
    d["committed_by"] = "tools/session95/preregister95.py (T7219)"; d["source_input"] = "co-scientist-outputs/CCDR Standard Model derivation audit/AUTHOR_DECISIONS_S95.json (workspace)"
    d["source_sha256"] = sha256(src); d["rules_new_in_prompt"] = "117-135"
    d["discrepancy"] = "the AD file lists rules_new 117-127; the S95 prompt defines Rules 117-135 (128-135 added in the corrected prompt). The prompt governs; recorded, not edited."
    d["next_question_id"] = "AD-161"
    return d


def rulebook():
    s94 = json.loads((ROOT / "docs/audit/RULEBOOK_S94.json").read_text()); found = {r["rule"]: r for r in s94["rules"]}
    lines = (ROOT / PROMPT_REL).read_text().split("\n")
    for i, l in enumerate(lines):
        m = re.match(r"^- \*\*Rule (\d{3}) —\s*(.*)", l)
        if m and 117 <= int(m.group(1)) <= 135:
            found[int(m.group(1))] = {"rule": int(m.group(1)), "path": PROMPT_REL, "line": i + 1, "text_sha256": sha256b(l.encode()), "head": l[:220]}
    missing = [n for n in range(1, 136) if n not in found]
    return {"task": "T7220", "status": "LOCATED_DISTRIBUTED" if not missing else f"PARTIAL[{missing}]", "located": len(found), "missing": missing,
            "note": "Rules 1-116 carried from RULEBOOK_S94; Rules 117-135 are new in the S95 prompt and are implemented in tools/session95/verify_session95.py with positive and negative tests",
            "rules": [found[n] for n in sorted(found)]}


GEN = ["groupimp/src/main/java/mathematics/jordan/Session94Kato.java", "groupimp/src/main/java/mathematics/jordan/Session94Field.java", "groupimp/src/main/java/mathematics/jordan/Session94Spectral.java",
       "groupimp/src/main/java/mathematics/jordan/Session94A3.java", "groupimp/src/main/java/mathematics/jordan/Session94Transition.java", "groupimp/src/main/java/mathematics/jordan/Session91Base.java",
       "groupimp/src/main/java/mathematics/jordan/Session85Complex.java", "groupimp/src/main/java/mathematics/jordan/Session84Base.java", "groupimp/src/main/java/mathematics/jordan/Session86Base.java",
       "groupimp/src/main/java/mathematics/jordan/Session83Geometry.java", "docs/audit/evidence/session94/TASK7041_PLUS_OPS_ROWS.json", "CCDR_v7_10_EN.docx", "Synthesis_v3_9_EN.docx"]


def freeze(ccdr, syn):
    s94 = json.loads((ROOT / "docs/audit/evidence/session94/TASK7041_PLUS_OPS_ROWS.json").read_text())
    def opsha(op): return jhash(s94["ops"].get(op, {}))
    q = {"CCDR_v7_10": {"blob": CCDR_BLOB, "extraction": "pandoc -t plain --wrap=none CCDR_v7_10_EN.docx (line numbers of that text)",
                        "line39": ccdr[38], "line45": ccdr[44], "line249": ccdr[248]},
         "Synthesis_v3_9": {"blob": SYN_BLOB, "extraction": "pandoc -t plain --wrap=none Synthesis_v3_9_EN.docx", "line9": syn[8][:700]}}
    q["CCDR_v7_10"]["five_to_four"] = next(({"line": i + 1, "text": l} for i, l in enumerate(ccdr) if "d^{k−1}x dt" in l), None)
    q["CCDR_v7_10"]["line41"] = ccdr[40]
    return {"task": "T7221", "frozen_before_results": True, "ref": "S95-MERGE",
            "data": {"vertices": 81, "projectors": "P_x = h-orthogonal projector onto L_x (Session94Kato.P)", "edges": 129, "singular_edges": 2, "triangles": 94, "cycles": 63, "components": 17,
                     "stars": "84-star catalogue (Session84Base.tnat)", "two_patch": "S83 two-patch configuration (Session83Geometry)", "W": "W = Lambda^even L (16), six sectors (1, 1, 6, 3, 3, 2) relative to Q = span(e3, e4)",
                     "order_zero_census": "5568 branches (Session94Spectral.all()), 5464 with D_F != 0", "chi_series": "S94 chi-shape-94 rows (sha below)"},
            "generator_blobs": {g: blob(g, "S95-MERGE") for g in GEN}, "S94_op_rows_sha256": {op: opsha(op) for op in s94["ops"]}, "source_quotes": q}


def pr_alg():
    return {"id": "PR-ALG95", "task": "T7222", "frozen_before_results": True,
            "GraphHolonomyStarAlgebra": {"carrier": "mathematics.jordan.HolonomyGraph: finite graph, vertex fibres L_x (5-dim, Hermitian h), exact unitary edge transports over a multiquadratic field K = Q(i)(sqrt p_j), singular edges flagged",
                "operations": ["path-groupoid", "components", "path-transport", "path-independence", "cycle-basis", "holonomy-group-generators", "generated-star-algebra", "centre", "commutant", "wedderburn",
                               "invariant-subspaces", "projector-lattice", "unitarity-check", "cocycle-check", "basepoint-conjugation", "dirichlet-label-energy", "dirichlet-zero-set"],
                "laws": ["groupoid: composition associative, identities, inverses (U_xy U_yx = P_x)", "generated algebra closed under product and h-adjoint", "centre = A cap A'"],
                "field": "K multiquadratic over Q(i) with certified square roots (Session94Field); a central-idempotent pair from an irreducible quadratic factor x^2 - t x + n is certified in K[s]/(s^2 - (t^2/4 - n)) by the identity (z - t/2)^2 E = (t^2/4 - n) E",
                "wedderburn_certificate": "central idempotents e_i (e_i^2 = e_i = e_i*, e_i e_j = 0, sum e_i = 1, e_i central) from the Yun square-free factorisation of the characteristic polynomial of a central element; matrix units e_ab (e_ab e_cd = delta_bc e_ad, sum e_aa = e_i, e_ab* = (n_a/n_b) e_ba with n_a = h(v_a, v_a) > 0, i.e. *-units after the positive rescaling sqrt(n_b/n_a)); block size n_i = sqrt(dim A e_i), multiplicity m_i = rank e_i / n_i",
                "supported_domain": "fibre dimension <= 5; components of the 16 S91 complexes and the star / two-patch graphs; matrix units certified for blocks with n_i = 1 or m_i = 1 (outside: BLOCKED_WITH_EXACT_REASON[matrix-unit profile])",
                "invariant_plane_algorithm": "Rule 128: coprod over d (0 <= d_i <= m_i, sum n_i d_i = k) of prod Gr(d_i, m_i); unique iff exactly one d and every d_i in {0, m_i}"},
            "ReductiveIncidenceInvariantAlgebra": {"carrier": "mathematics.jordan.IncidenceRing: Q[x_1..x_n] (sparse, n <= 12) with declared reductive action data (SL5 / U5 / finite) on Lambda^2 C^5 copies",
                "operations": ["groebner-basis", "normal-form", "ideal-member", "hilbert-series", "plucker-ideal", "decomposable", "incidence-covariant", "character-decomposition", "invariant-dimension", "molien-weyl",
                               "bracket-invariants", "one-ps-weights", "nullcone-certificate", "hesselink-stratum", "trace-invariants", "orbit-closure", "descent-ideal"],
                "groebner": {"orders": ["grevlex", "lex"], "field": "Q (Q(i) coefficients represented by the real/imaginary split; not needed for the Pluecker ideal)", "variables_max": 12, "degree_max": 6,
                             "budget": "at most 20000 S-pairs and 2000 basis elements; Buchberger criteria 1 (coprime leading monomials) and 2 (chain); exceeding the budget => BLOCKED_WITH_EXACT_REASON[budget]",
                             "certificate": "reduced Groebner basis + S-pair log (pairs examined, reduced to zero, added)"},
                "characters": "exact multigraded weight multiplicities of S^d1(Lambda^2) x ... x S^dk(Lambda^2), k <= 4, d_i <= 3, by enumeration of multisets of the 10 weights e_a + e_b; decomposition by dominant-weight peeling with Weyl-dimension / Freudenthal-free Racah-Speiser (W = S_5); invariant dimension = trivial multiplicity",
                "molien_weyl": "cross-check only for k = 1 (one copy, Hilbert series of Lambda^2 C^5 invariants = 1, i.e. no invariants in degree <= 3) where the residue calculation is specified as the trivial-character count; otherwise NOT_RUN",
                "nullcone": "Hilbert-Mumford 1-PS diag(t^w) with integer weights; certificate = all Pluecker coordinates of all labels have positive weight",
                "hesselink": "coordinate-torus data only: the minimal-norm point of the convex hull of the nonzero weights (exact rational quadratic programme over the weight polytope by enumeration of faces of dimension <= 3); global Kempf optimality claimed only where the configuration is torus-adapted (A3); else BLOCKED_WITH_EXACT_REASON",
                "trace_invariants": "tr(P_i1 ... P_im) of rank-2 h-orthogonal projectors, word length m <= 3 (Procesi-Razmyslov bound for 2x... not reached: bounded profile)"},
            "TannakianReconstructionAlgebra": {"carrier": "mathematics.jordan.TensorCategory: finite list of objects (Lie-algebra action matrices over Q(i)) closed under the declared tensor / dual / Lambda^k constructions up to the generation bound",
                "operations": ["object", "tensor", "dual", "hom", "end", "generate", "reconstruct-lie", "compact-form", "centre", "branching", "multiplicity-space", "schur-test", "add-tensor"],
                "generation_bound": "objects L, Lbar, Lambda^k L (k <= 5), the 16, H_F (32), S_x (real 2, 3, 4); tensor degree <= 2; Hom spaces computed exactly as Lie-algebra intertwiners",
                "add_tensor": "premise-labelled only (AD-154): an added tensor is recorded with provenance PREMISE_SUPPLIED"},
            "QuiverRepresentationAlgebra_optional": {"implemented_as": "session operation quiver-95 (no new concrete algebra)", "stability": "theta must carry provenance from CCDR/P7 data; none exists => CONDITIONAL[supplied theta], not evaluated"},
            "frontier_labels": ["BLOCKED_WITH_EXACT_REASON[...]", "OPEN", "UNDERDETERMINED"]}


def pr_sm():
    return {"id": "PR-SM95", "task": "T7223", "frozen_before_results": True,
            "T": [{"tensor": "q", "provenance": "S88 Clifford quadratic form on C^10 (Session88Clifford.q)"}, {"tensor": "sigma", "provenance": "S88 conjugation (Session88Clifford.sigma)"},
                  {"tensor": "h = q(sigma ., .)", "provenance": "S94 T7056"}, {"tensor": "epsilon_L (volume form on L)", "provenance": "det on L (S94 T7074)"},
                  {"tensor": "I_L (target complex structure, multiplication by i on L)", "provenance": "complex structure of L (S86)"}, {"tensor": "J_ch (spectral charge conjugation W <-> Wbar, antilinear)", "provenance": "S94 T7128"},
                  {"tensor": "Clifford action on the 16", "provenance": "S88"}, {"tensor": "projector field P_x", "provenance": "S94 T7056"}, {"tensor": "Kato transports", "provenance": "S94 T7057"},
                  {"tensor": "Pluecker map", "provenance": "S84"}],
            "I_L_vs_J_ch": "I_L is complex-linear on L (a tensor of type (1,1) commuting with u(5)); J_ch is antilinear on H_F = W + Wbar. They are distinct tensors; neither is used in place of the other.",
            "End_rule": "End_<T>(L) = {X in End(L): X commutes with g_T}; equal to C => NO_NATIVE_P_Q[vertex data]; a native Q needs a rank-2 orthogonal projector in End_<T>(L) (image and compatibility certified)",
            "H_ISO": {"(a)": "iota real-linear isometric: omega|iota(S) = 0 <=> iota* h = g <=> totally real image (I_L iota(S) perp iota(S))", "(b)": "U(5) transitive on ordered h-orthonormal totally real n-frames, fixed n; pointwise stabiliser U(5-n), setwise stabiliser of the real image O(n) x U(5-n), stabiliser of the complex splitting U(n) x U(5-n)",
                      "(c)": "E_C = span_C iota(S), dim n; n = 2: Q = E_C; n = 3: Q = E_C^perp; n >= 4: no canonical 2-plane", "(d)": "Spin(3) on 3 + 2 needs the vector action on E_C and an independent spinor action on the 2-plane",
                      "(e)": "native derivation or countermodel with nonzero Kaehler angle satisfying every frozen native condition", "(f)": "post-hoc match is not a theorem; a match must intertwine the frozen tensors and be stabiliser-equivariant",
                      "separation": "fixed-n orbit geometry is separated from any native selection of iota or n"},
            "fluctuation": {"Omega1": "Omega^1_D = span_R{a [D, b]} over the 24 real generators of A_F (pairs (a, b)), D a generic point of the Hermitian J-compatible first-order family",
                            "physical": "Phi = {X + X* + eps' J (X + X*) J^-1 : X in Omega^1}; complexification Phi_C = span_C Phi (Phi Hermitian, so Phi_C = Phi (x) C)",
                            "decomposition": "weights of the gauge Cartan (Xi = pi + J pi J^-1) on matrix units E_kl, exact weight multiplicities of Phi_C, Racah-Speiser for su(2) + su(3) (W = S2 x S3) per abelian charge",
                            "higgs_complex": "multiplicity of SU(2)-doublet colour-singlet summands with abelian charge +y and -y reported separately (AD-156)",
                            "higgs_physical": "Phi_C is self-conjugate; a complex-type irreducible V and its conjugate together form one real irreducible of Phi, so #physical doublets = mult(V) for y != 0 and mult/2 for the pseudo-real y = 0 doublet",
                            "arithmetic": "exact over Q(i) for the CC comparator and the joint survivors; the 5464-branch census in F_(p^2), p = 2^31 - 1 (rank mod p is a certified lower bound of the rank over Q(i); labelled MOD_P)"},
            "CC_sanity": "external comparator: one generation of the Chamseddine-Connes finite triple (A = C + H + M3, H_F = 32 with nu_R, KO 6, D_F with Yukawa and Majorana blocks, generic coefficients); expected after identification: exactly one physical complex Higgs doublet, no leptoquark; failure => METHOD_INVALID and Block E stops",
            "constraints_order": ["first order (S94)", "unimodularity", "reality/KO", "anomaly", "irreducibility", "separating vector", "generic D_F"],
            "constraint_definitions": {"unimodularity": "su(A_F): tr_{H_F} pi(xi) = 0 on the abelian part; records the abelian rank; never filters by itself",
                                       "KO": "KO class defined (eps'' = +-1) for (Gamma, J)", "anomaly": "sum over W of Gamma(v) (w(v).h)^3 = 0 and sum Gamma(v) (w(v).h_ab) = 0 on the unimodular Cartan (exact polynomial identity)",
                                       "irreducibility": "literal (A_F, H_F, J): no proper subspace invariant under A_F and J; and (A_F, H_F, J, D): with the generic D (both computed; reading recorded)",
                                       "separating": "exact witness xi with rank_R{pi(g) xi} = dim_R pi(A_F)", "generic": "every block of the first-order support carries a nonzero entry at the chosen point"},
            "AD151": "invariance algebra of the Gamma-odd first-order kernel in u(A_F) (S94 machinery), with ideal summary [dim, su(2)_H inside, su(3) inside]",
            "internal_dirac_checklist": ["fibre graph", "Hilbert space", "domain (finite-dimensional, full)", "inner product", "boundary conditions (none: finite graph)", "connection (Kato)", "Clifford action / grading (vertex-edge)", "self-adjointness", "KO / symmetry relations"]}


def pr_trig():
    return {"id": "PR-TRIG95", "task": "T7224", "frozen_before_results": True,
            "axes": {"geometry": ["box", "ellipsoid", "ball"], "family": ["volume-preserving", "dilation", "general strain"], "dynamics": ["static functional", "gradient ascent", "gradient descent", "Hamiltonian", "stochastic (Langevin / transfer)"]},
            "U_ab": "quadratic form from the source contraction (occupancy M_ab, Weyl and matter terms) if and only if the source defines one; validation over all frames by exact polarisation; else NOT_CONSTRUCTED",
            "homogeneity": "w from the transformation of numerator (density x measure) and denominator (boundary measure / 4G_k) under spatial homothety (time fixed) and joint scaling, per convention; no exponent assumed",
            "response": "s* = -H^-1 g0 only if H invertible on the constrained subspace and g0 derived as first-order forcing", "mode_selection": "linearised evolution per dynamics; AD-159 conditional",
            "post_event": "S_post = S - S_E + f S_E (residue fraction f symbolic, AD-158), A_post, G_post, mu_post from the declared reduction; threshold from the full inequality", "eta": "eta = S_E / S",
            "transfer": {"2D_CDT": "spatial length cutoff N = 2..6 (periodic, l >= 1), coupling symbolic -> fixed rational sample points for spectra", "3D": "slice spaces: triangulated 2-spheres with <= 6 triangles... declared as the 2-sphere boundary set {tetrahedron boundary (4), double-tetra (6)}; positivity and characteristic polynomials exact"},
            "chi_kr": "coarea on the quotient with fibre measure mu(fibre); DERIVED only if the entropy-area functional descends", "quotient": ["Frobenius", "Hausdorff leaf space", "bundle-like metric", "coarea"],
            "confluence": ["local diamond", "termination / well-foundedness", "global confluence only under termination (Newman)"],
            "arrow_template": ["construction (operation id)", "hypotheses", "falsifier (runs, could fail)", "result", "status"]}


def pr_gate():
    return {"id": "PR-GATE-30", "task": "T7224", "frozen_before_results": True,
            "layers": ["RANK_IDENTIFIABILITY (S93)", "LOCAL_MAP (S93)", "CAPACITY (S93)", "CONNECTION", "A3", "CARRIER", "SPECTRAL", "ORIENTATION", "FAMILY", "TRANSITION", "COMMON_ORIGIN"],
            "layer_codes": {"0": "DERIVED", "1": "CONDITIONAL", "2": "UNDERDETERMINED / BLOCKED / NOT_DERIVED / PREMISE", "3": "CONTRADICTED"},
            "rule47_cap": "a layer supported only by DECLARED / TRIVIAL_WITNESS / PREMISE_SUPPLIED / EXPLICIT_USER_DECISION is capped at CONDITIONAL",
            "labels": {"A": "SM_STRUCT_DERIVED_OVER[I95]", "B": "SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]", "C": "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", "D": "SM_STRUCT_OBSTRUCTED"},
            "truth_table": ["D if some layer = 3", "A if all layers = 0", "B if all layers <= 1", "C otherwise"], "policies": {"STRICT": "governing (AD-94)", "SPLIT_ALL": "separate (AD-85 pending)"},
            "synthetic_cases": 7, "negative_controls": ["capped layer not A", "missing verdict -> 2", "single 1 not A"]}


BLOCKS = (("A", 7211, 7225), ("B", 7226, 7250), ("C", 7251, 7275), ("D", 7276, 7295), ("E", 7296, 7315), ("F", 7316, 7325), ("G", 7326, 7355), ("H", 7356, 7380))
DEPS = {7234: [7231, 7232, 7233], 7237: [7236, 7234], 7243: [7241, 7242, 7237], 7244: [7237], 7245: [7244, 7237], 7246: [7244], 7259: [7257, 7258], 7260: [7259], 7261: [7259, 7258], 7262: [7261],
        7269: [7255, 7244], 7270: [7269], 7272: [7246, 7261, 7264, 7266], 7281: [7276, 7277, 7278, 7279, 7280], 7282: [7234, 7281], 7288: [7237, 7279, 7281, 7287], 7289: [7288], 7302: [7296, 7297, 7298, 7299, 7300],
        7310: [7303, 7304, 7305, 7306, 7307, 7308, 7309], 7312: [7289, 7310], 7316: [7347], 7321: [7279, 7320], 7334: [7332, 7333], 7336: [7334, 7330, 7331], 7347: [7336]}


def ledger():
    text = (ROOT / PROMPT_REL).read_text(); tasks = []
    for m in re.finditer(r"^\*\*T(\d{4}) — (★ )?(.+?)\*\*", text, re.M):
        tasks.append({"task": f"T{m.group(1)}", "star": bool(m.group(2)), "title": m.group(3).strip().rstrip(".")})
    term = {"B": 7250, "C": 7275, "D": 7295, "E": 7315, "F": 7319, "G": 7355}
    for t in tasks:
        n = int(t["task"][1:]); b = next(x for x, lo, hi in BLOCKS if lo <= n <= hi); t["block"] = b; lo = next(l for x, l, h in BLOCKS if x == b)
        t["deps"] = [n - 1] if b == "A" and n > 7211 else ([] if b == "A" else [7225])
        if n in DEPS: t["deps"] = sorted(set(t["deps"]) | set(DEPS[n]))
        if b in term and n == term[b]: t["deps"] = sorted({7225} | set(range(lo, n)))
        if n == 7322: t["deps"] = [7225, 7320, 7321]
        if 7356 <= n <= 7360: t["deps"] = [7250, 7275, 7295, 7315, 7319, 7322, 7355] + ([n - 1] if n > 7356 else [])
        if 7361 <= n <= 7362: t["deps"] = [7225] + ([7361] if n == 7362 else [])
        if 7363 <= n <= 7380: t["deps"] = [n - 1]
    ids = [int(t["task"][1:]) for t in tasks]
    acyclic = all(all(d < int(t["task"][1:]) or (int(t["task"][1:]) == 7316 and d == 7347) for d in t["deps"]) for t in tasks)
    # T7316 depends on T7347 (prompt section 5): acyclic as a DAG (7347 does not depend on 7316); topological order checked below
    order, seen, ok = [], set(), True
    dmap = {int(t["task"][1:]): t["deps"] for t in tasks}
    def visit(n, stack):
        nonlocal ok
        if n in seen: return
        if n in stack: ok = False; return
        stack.add(n)
        for d in dmap.get(n, []): visit(d, stack)
        stack.discard(n); seen.add(n); order.append(n)
    for n in ids: visit(n, set())
    return {"task": "T7224", "tasks": tasks, "count": len(tasks), "stars": sum(t["star"] for t in tasks), "contiguous": ids == list(range(7211, 7381)), "acyclic": ok and acyclic or ok,
            "topological_order_ok": ok, "note": "T7316 depends on T7347 (dependency order section 5); the DAG is acyclic (checked by DFS)"}


def main():
    ap = argparse.ArgumentParser()
    for k in ("--s94-bundle", "--ad-src", "--prompt", "--audit", "--public", "--logs", "--ccdr-text", "--syn-text"): ap.add_argument(k, required=True)
    a = ap.parse_args()
    (ROOT / PROMPT_REL).parent.mkdir(parents=True, exist_ok=True); (ROOT / PROMPT_REL).write_bytes(Path(a.prompt).read_bytes())
    (ROOT / AUDIT_REL).parent.mkdir(parents=True, exist_ok=True); (ROOT / AUDIT_REL).write_bytes(Path(a.audit).read_bytes())
    ccdr = Path(a.ccdr_text).read_text().split("\n"); syn = Path(a.syn_text).read_text().split("\n")
    dump(PR / "SNAPSHOT_S95.json", snapshot(a.public)); dump(PR / "BUNDLE_S94.json", bundle_record(a.s94_bundle)); dump(PR / "MERGE_S95.json", merge_record(a.public))
    dump(PR / "BASELINE_S95.json", baseline_record(a.logs))
    (ROOT / "docs/audit/ERRATA_S94_IN_S95.md").write_text(errata(a.public))
    dump(ROOT / "docs/audit/AUTHOR_DECISIONS_S95.json", author_decisions(a.ad_src)); rb = rulebook(); dump(ROOT / "docs/audit/RULEBOOK_S95.json", rb)
    dump(PR / "FREEZE_DATA95.json", freeze(ccdr, syn)); dump(PR / "PR-ALG95.json", pr_alg()); dump(PR / "PR-SM95.json", pr_sm()); dump(PR / "PR-TRIG95.json", pr_trig()); dump(PR / "PR-GATE-30.json", pr_gate())
    L = ledger(); dump(PR / "TASK_PLAN_S95.json", L)
    print(f"preregister95: ledger {L['count']} tasks, {L['stars']} stars, contiguous {L['contiguous']}, acyclic {L['acyclic']}; rulebook {rb['status']}")


if __name__ == "__main__":
    main()
