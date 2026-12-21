#!/usr/bin/env python3
"""Session 98 preregistration (T7721-T7735). Writes docs/audit/evidence/session98/preregistration/*.json, docs/audit/AUTHOR_DECISIONS_S98.json and docs/audit/RULEBOOK_S98.json
from: the git facts of this clone (live head, S97 chain, S98-MERGE), the S97 bundle facts recorded below (verified in this session), the CCDR source extraction
(pandoc -t plain --wrap=none CCDR_v7_10_EN.docx; line numbers of that extraction; each quote carries the SHA-256 of its line so later checks are environment-independent),
the S98 prompt (docs/prompts/SESSION98_PROMPT_T7721-T7890.md) and the author-decision file prepared for S98. Deterministic (no clocks). Standard library only.
Usage: python3 tools/session98/preregister98.py SOURCE_TEXT AUTHOR_DECISIONS_JSON"""
import hashlib, json, re, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
OUT = ROOT / "docs/audit/evidence/session98/preregistration"; OUT.mkdir(parents=True, exist_ok=True)
git = lambda *a: subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True, check=True).stdout.strip()
sha = lambda s: hashlib.sha256(s.encode("utf-8")).hexdigest()
dump = lambda p, o: p.write_text(json.dumps(o, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")
LIVE = "dce43eb2c248ef76117f1e3d409437dcffaf49fe"
CHAIN = {"S97-MERGE": "52d928a4", "S97-PREREG": "40df95a4", "S97-FLOW": "b6ddd2f0", "S97-RESULTS": "5ac39969", "S97-VERIFY": "f561d03b", "S97-FINAL": "2a003d88d878afcaa3355542833d371348d65ab8"}

src = Path(sys.argv[1]).read_text(encoding="utf-8").splitlines(); ad = json.loads(Path(sys.argv[2]).read_text(encoding="utf-8"))
prompt = (ROOT / "docs/prompts/SESSION98_PROMPT_T7721-T7890.md").read_text(encoding="utf-8")

# T7721 / T7722 snapshot and bundle
chain = {k: git("rev-parse", k) for k in CHAIN}; assert all(chain[k].startswith(v) for k, v in CHAIN.items())
dump(OUT / "SNAPSHOT_S98.json", {"task": "T7721", "remote": "https://github.com/rakovpublic/algebraphysicsflows", "branch": "ccdr-derivation-audit",
     "live_head": LIVE, "live_tree": git("rev-parse", LIVE + "^{tree}"), "live_parents": git("log", "-1", "--format=%P", LIVE).split(), "live_commit_time": git("log", "-1", "--format=%cI", LIVE),
     "live_subject": git("log", "-1", "--format=%s", LIVE), "fetched": "git ls-remote / git fetch on 2026-12-21 (S98 session); head unchanged since the S97 audit",
     "divergence_vs_S97_FINAL": {"live_only_commits": int(git("rev-list", "--count", "S97-FINAL.." + LIVE)), "s97_only_commits": int(git("rev-list", "--count", LIVE + "..S97-FINAL"))},
     "dirty_state": "clean checkout (no local modifications at preflight)"})
dump(OUT / "BUNDLE_S97.json", {"task": "T7722", "file": "session97.bundle", "sha256": "d17115055c1d0548baa3418a9f9694741cac85b020b04b6ece4127d57f07a3e1",
     "git_bundle_verify": "The bundle records a complete history (exit 0)", "heads": 23, "chain": chain, "S97_FINAL_tree": git("rev-parse", "S97-FINAL^{tree}"),
     "wip_ref_in_bundle": False, "wip_ref": "refs/heads/session97-wip", "wip_commit": git("rev-parse", "session97-wip"),
     "wip_ref_source": "recovered from the S97 working clone (sandbox), not from the bundle; S98 bundle includes it (Rule 169)", "ci": "CI_NOT_RUN"})
# T7723 audit inputs
inputs = {}
for s in range(90, 98):
    p = ROOT / f"docs/audit/inputs/Session{s}_audit.md"; inputs[f"Session{s}_audit.md"] = {"present": p.exists(), "sha256": hashlib.sha256(p.read_bytes()).hexdigest() if p.exists() else None}
dump(OUT / "AUDIT_INPUTS_S98.json", {"task": "T7723", "inputs": inputs, "missing": [k for k, v in inputs.items() if not v["present"]],
     "Session97_audit_origin": "author-supplied (co-scientist-outputs/CCDR Standard Model derivation audit/Session97_audit.md), placed at docs/audit/inputs/ in S98-PREREG"})
# T7724 merge
dump(OUT / "MERGE_S98.json", {"task": "T7724", "commit": git("rev-parse", "S98-MERGE"), "tree": git("rev-parse", "S98-MERGE^{tree}"), "parents": git("log", "-1", "--format=%P", "S98-MERGE").split(),
     "tree_equals_S97_FINAL": git("rev-parse", "S98-MERGE^{tree}") == git("rev-parse", "S97-FINAL^{tree}"),
     "groupimp_tree_equals_S97_FINAL": git("rev-parse", "S98-MERGE:groupimp") == git("rev-parse", "S97-FINAL:groupimp"),
     "restored_paths": [l[2:] for l in git("diff", "--name-status", LIVE, "S98-MERGE").splitlines() if l.startswith("A\t")],
     "removed_paths": [l[2:] for l in git("diff", "--name-status", LIVE, "S98-MERGE").splitlines() if l.startswith("D\t")],
     "mode_changes": sum(1 for l in git("diff", "--summary", LIVE, "S98-MERGE").splitlines() if "mode change" in l),
     "content_changes_beyond_hygiene": [l[2:] for l in git("diff", "--name-status", LIVE, "S98-MERGE").splitlines() if l.startswith("M\t") and git("diff", "--ignore-all-space", LIVE, "S98-MERGE", "--", l[2:]) and l[2:] != ".gitignore"]})
# T7725 baseline (S97 reproduction from the bundle alone; Maven reruns on the S97-FINAL tree are recorded in RESULTS: MAVEN_S97_ON_FINAL)
dump(OUT / "BASELINE_S98.json", {"task": "T7725", "from_bundle_alone": {"verify_session97": "148/149 (check A 'non-blind preregistration disclosed with the WIP ref' FAILS: refs/heads/session97-wip absent)", "mutants": "73/73", "check_independent97": "48/48"},
     "with_recovered_wip_ref": {"verify_session97": "149/149", "mutants": "73/73"},
     "maven_s97_chunks_on_S97_FINAL_tree": "run in this session on worktree S98-MERGE (tree = S97-FINAL tree 9c7c96b6); results: docs/audit/evidence/session98/MAVEN_S97_ON_FINAL.json (written after the run; disclosed: the run started before PREREG and finished after it, it touches no source)"})
# T7726 errata
dump(OUT / "ERRATA_S98.json", {"task": "T7726", "errata": [
    {"id": "E18", "location": "docs/audit/ARCHITECTURE_INVENTORY_S97.md", "finding": "component table iterates a string character by character (one row per letter)", "consequence": "S97 inventory unusable as an architecture record", "repair": "T7730 regenerates ARCHITECTURE_INVENTORY_S98.md with a well-formedness test (>= 6 non-empty cells per row)"},
    {"id": "E19", "location": "CCDRFinitePathSession97Operations (sst97-arrow-certificate, sst97-gate) -> Session97Integration.standardInputs()", "finding": "the gate builds fixed sample inputs internally (Kasner p = (-2/7, 3/7, 6/7), fixture occupancy)", "consequence": "S97 '0/9 arrows' is a fixture census, not a pipeline result", "repair": "T7871-T7878: SST98Inputs assembled from same-run MathTool results with op ids and hashes; standardInputs() kept as FIXTURE for tests (sst98-fixture-gate)"},
    {"id": "E20", "location": "FoldEventRankAnalysis.avalanche", "finding": "one (chi0, f, gamma) fixture for all stages, immediate re-trigger, implicit shortest-extent selection", "consequence": "the avalanche is not stage-indexed and carries an undeclared selection premise", "repair": "T7796-T7810: fold-cascade-recurrence with stage-indexed symbolic f_i, gamma_i, r_i = A_pre/A_post, declared selection rule, three timing branches; fold-avalanche becomes a deprecated adapter"},
    {"id": "E21", "location": "session97.bundle / MAVEN_S97.json", "finding": "refs/heads/session97-wip (5196969d) absent from the bundle; Maven chunks s95..s70_79 ran on the WIP-4 source tree", "consequence": "verify_session97 148/149 from the bundle; regression evidence not reproducible from the bundle", "repair": "T7725 reruns the S97 chunks on the S97-FINAL tree; S98 bundle includes session97-wip; all S98 chunks run on the S98-FINAL groupimp tree (Rule 169)"},
    {"id": "E22", "location": "S97 KasnerBianchiModel.update (T7597/T7598: full-state spectrum t*lambda in {0 (x3), -1 (x2), -2 (x1)})", "finding": "the full state operator was taken as the block [[0, I], [0, A]]; with the derived variables (delta beta, delta h = t delta H) in log time the autonomous system is [[0, I], [0, I + A]] = [[0, I], [0, -p 1^T]]", "consequence": "the S97 six-mode full-state spectrum is not derived; the A-spectrum and the constrained q_mode counts stand", "repair": "T7753-T7755 (C19)"}]})
# T7729 source quotes
def quote(qid, line, start, end=None, what=""):
    l = src[line - 1]; i = l.index(start); j = (l.index(end, i) + len(end)) if end else len(l)
    return {"id": qid, "line": line, "text": l[i:j], "line_sha256": sha(l), "about": what}
Q = [quote("Q98-1.1a", 39, "χ_k(V, t)", what="trigger chi_k"), quote("Q98-1.1b", 45, "S_total", what="S_total with c_W W_k"), quote("Q98-1.1c", 41, "where V is", "dimensionless)", "G_k units"),
     quote("Q98-1.3a", 63, "Thermodynamic time directionality.", "in normal cosmological evolution.", "RVM monotone cooling / cascade direction"),
     quote("Q98-1.3b", 75, "ρ_vac(H) =", "between vacuum and matter.", "RVM vacuum law and source 'continuity equation' (omits 3H rho_m)"),
     quote("Q98-1.3c", 77, "where ρ_bulk evolves", "much slower clock than ν.", "nu_bulk vs nu"), quote("Q98-OP11", 89, "joint extractor ν = 5.08", "across four datasets", "numeric nu (provenance only; firewalled)"),
     quote("Q98-2.5", 97, "ν_bulk is currently a free parameter", "Diósi–Penrose × reducing-volume).", "nu_bulk free parameter"),
     quote("Q98-3.7.1a", 233, "Let the pre-reduction region", "(defined in §3.7.3).", "frame e_0..e_{k-1}; removes one spatial direction (hard core q_fold = 1)"),
     quote("Q98-3.7.1b", 235, "The induced metric on ∂V is", "projected out.", "induced metric h_ab"), quote("Q98-3.7.1c", 237, "The Kaluza–Klein tower", "along n_k;", "KK tower on the folded direction"),
     quote("Q98-3.7.2a", 245, "U_a =", what="occupancy functional"), quote("Q98-3.7.2c", 263, "Applied at every stage", "terminal 5 → 4 step", "endpoint / ordering rule"),
     quote("Q98-273", 273, "The reduction flows strictly", "future-pointing temporal arrow e_0.", "orientation of e_0 (AD-195)"),
     quote("Q98-311", 311, "N → N−1", "evaluated at the appropriate k.", "cascade endpoint chain N -> 4"), quote("Q98-519", 519, "energy sloshing", "dρ_vac/dt = −dρ_matter/dt.", "RVM exchange relation"),
     quote("Q98-729", 729, "P24 — DA/O upper bound N ≤ 11.", what="N <= 11"), quote("Q98-769", 769, "c_W ≈ 1/(8π²)", "holographic-anomaly coefficient", "boundary anomaly coefficient (dimensionless, AD-188)"),
     quote("Q98-1403", 1403, "we can only observe the k = 4 → 3 (BH formation)", "of our own slice.", "4 -> 3 the only observable transition")]
dump(OUT / "SOURCE_QUOTES_S98.json", {"task": "T7729", "source": "CCDR_v7_10_EN.docx", "source_sha256": hashlib.sha256((ROOT / "CCDR_v7_10_EN.docx").read_bytes()).hexdigest(),
     "extraction": "pandoc -t plain --wrap=none (line numbers of that extraction)", "numbers_firewalled": True, "quotes": Q,
     "AD_195_line_273": src[272]})
# T7727 author decisions
for d in ad["decisions"]:
    if d["id"] == "AD-196": d["default"] = "SOURCE_CONDITIONAL[GR_BULK,KK,circle,isometry,truncation]: reduction along n_k with Einstein-frame rescaling, K_{d,m} -> K_{d-1,m+1} (d = spacetime dimension); investigate, not adopted."
ad["s98_status"] = {"AD-187..194": "ANSWERED_BY_AUTHOR (2026-12-21)", "AD-195..199": "DEFAULT_PENDING_AUTHOR", "AD-97": "NOT YET", "AD-85": "pending", "next_ad": "AD-200"}
dump(ROOT / "docs/audit/AUTHOR_DECISIONS_S98.json", ad)
# T7728 rulebook 158-169 (+ C13-C24)
sec = prompt[prompt.index("## 3.12 Added rulebook"):prompt.index("## 3.13")]
rules = [{"rule": int(n), "name": a.strip(), "text": b.strip()} for n, a, b in re.findall(r"^(\d{3})\. \*\*(.+?):\*\* (.+)$", sec, re.M)]
locks = [{"id": i, "name": a.strip(), "text": b.strip()} for i, a, b in re.findall(r"^- \*\*(C\d\d) — (.+?):\*\* (.+)$", prompt[prompt.index("## 3.13"):prompt.index("# 4. TASK PLAN")], re.M)]
assert [r["rule"] for r in rules] == list(range(158, 170)) and [c["id"] for c in locks] == [f"C{i}" for i in range(13, 25)], (len(rules), len(locks))
dump(ROOT / "docs/audit/RULEBOOK_S98.json", {"session": 98, "carried": "Rules 1-157 unchanged (RULEBOOK_S97.json) including correction lock C1-C12", "new": rules, "correction_locks": locks,
     "tests": "each rule has one positive and one negative executable check in tools/session98/verify_session98.py (R158..R169 / N158..N169)", "numbering_ok": True})
# T7731-T7734 plan, schema, predictions, task plan
ALG = {"EquivariantBifurcationAlgebra": {"carrier": "EquivariantOperatorFamily (mathematics.linear); nonlinear EquivariantEquationFamily", "field": "equivariantBifurcation",
        "ops": ["spectral-decomposition", "isotypic-decomposition", "spectral-flow", "morse-index", "crossing-classify", "isotropy-lattice", "axial-subgroups", "equivariant-branching", "lyapunov-schmidt", "persistence", "multi-eigen-admissibility"],
        "slice": "ADM operator A = -I - p 1^T with its tie group -> spectral-decomposition -> SpectralDecompositionResult (exact Jordan data)"},
       "SpectralTripleDeformationAlgebra": {"carrier": "DeformationProblem (mathematics.structures)", "field": "spectralTripleDeformation",
        "ops": ["d-deformation-complex", "representation-ext1", "embedding-tangent", "q-carrier-constrained", "separability-certificate", "deformation-cohomology"],
        "slice": "finite real spectral triple -> d-deformation-complex -> DeformationResult (H^0, H^1, linear problem: unobstructed)"},
       "ExceptionalLieRepresentationAlgebra": {"carrier": "ExceptionalLieData (mathematics.jordan, wraps Session94Strat E8)", "field": "exceptionalLieRepresentation",
        "ops": ["structure-constants", "jacobi-verify", "weyl-dimension", "highest-weight-module", "centraliser-type", "subalgebra-from-carrier", "carrier-branching", "g0-invariants"],
        "slice": "E8 data -> weyl-dimension / highest-weight-module -> ExceptionalRepresentationResult (248, 3875 multiplicities)"},
       "EquivariantIndexAlgebra": {"carrier": "IndexProblem (mathematics.topology): finite Z/2-graded spectral geometry with optional native finite action", "field": "equivariantIndex",
        "ops": ["dirac-index", "equivariant-index", "localisation-check", "eta-invariant", "free-action-theorem", "spectral-flow-index"],
        "slice": "finite graph de Rham operator with a free Z_k action -> equivariant-index -> EquivariantIndexResult (character, regular-representation coefficient)"}}
dump(OUT / "ARCHITECTURE_PLAN_S98.json", {"tasks": ["T7731", "T7732"], "pipeline": "Algebra -> concrete builder / registered operations -> MathTool -> typed flow", "order_AD_194": list(ALG), "algebras": ALG,
     "registrar": "CCDRFinitePathSession98Operations.register(this, math) called from CCDRFinitePathAlgebra after the S97 registrar; CCDR registrations delegate lazily to math.<algebra field>",
     "extensions": {"ReductiveIncidenceInvariantAlgebra": "a3-kempf-scope (Kempf/Hesselink certification scope; model equivalence as hypothesis)", "TannakianReconstructionAlgebra": "multiplicity-provenance",
                    "MatrixLieRepresentationAlgebra": "cartan-weight-branching (exact eigenvalue multiplicities of a Cartan element)", "FiniteDiracModuliAlgebra": "projector-constrained-moduli",
                    "SpinGeometryAlgebra": "torus-spin-structures (count on flat T^n slices of K_{d,m})", "LocalBRSTCohomologyAlgebra": "abelian-anomaly-traces (cubic / mixed-gravitational traces on typed charge data)"},
     "no_new_GIT_algebra": True, "no_parallel_engine": True})
dump(OUT / "SCHEMA_S98.json", {"task": "T7733", "common": ["operation", "provenance", "status", "assumptions", "source_quotes", "result_sha256 (SHA-256 of json())"],
     "records": {"SpectralDecompositionResult": "eigen data per irreducible factor (minimal polynomial, algebraic/geometric multiplicity, Jordan block sizes)",
                 "BifurcationResult": "q_mode per orientation, E_crit dimension, isotypic data, axial subgroups, nonlinear residual hash or NOT_AVAILABLE, q_fold_candidate, verdict",
                 "RankTheoremResult": "R1-R5 statements, certificates, verdicts; identification lemmas; q_fold provenance HARD_CORE",
                 "CarrierTransitionResult": "spacetime d, spatial n = d-1, exponents before/after, old/new scalar exponents, field-space metric before/after, radius convention, denominator and constraint certificates",
                 "CascadeResult": "stages (symbolic f_i, gamma_i, r_i = A_pre/A_post), selection rule, timing branch, admissibility, bound",
                 "NuTriggerBridgeResult": "nu / nu_bulk provenance, RVM law, continuity, content law, verdict",
                 "IndexResult/EquivariantIndexResult": "ordinary and equivariant index separately; action and lift certificates",
                 "SST98Inputs": "per field: run id, op id, input hash, result hash, provenance, upstream hashes"}})
dump(OUT / "PREDICTIONS_S98.json", {"task": "T7734", "predictions": [
    {"id": "P-R1", "claim": "nontrivial vacuum Kasner: 2 <= #{p>0} <= n-1, 1 <= #{p<0} <= n-2, p_i <= 1; witnesses (2/n,...,2/n,(2-n)/n) and (1-2/[n(n-1)], -2/[n(n-1)] x (n-2), 2/n)", "falsifier": "a rational Kasner point violating a bound or a witness failing a constraint"},
    {"id": "P-R2", "claim": "A = -I - p 1^T: -1 on 1^T v = 0 (n-1), -2 on p; constraint (1-p)^T dH = 0 invariant; constrained multiplicities n-2 and 1", "falsifier": "different multiplicities for some n <= 10"},
    {"id": "P-R5", "claim": "Einstein-frame KK map: p'_i = ((d-3)p_i + p_a)/(d-3+p_a), v' = v/s, pi = p_a/s, G_sigma_sigma = 2(d-2)/(d-3), old block preserved; full constraint holds; p_a >= -(d-3)/(d-1)", "falsifier": "constraint failure or non-positive denominator on a valid point"},
    {"id": "P-NU", "claim": "under rho_vac = C0 + c H^2 (C0 constant, alpha = 0), flat Friedmann, dust: d rho_vac/dt = -3 nu_eff H rho_m and chi ~ a^(3 nu_eff - 1); nu_eff < 1/3 => homogeneous expanding NO_GO", "falsifier": "a model instance where chi rises in expansion with nu_eff < 1/3"},
    {"id": "P-AXIAL", "claim": "subgroup conjugacy classes of S_m: 1, 2, 4, 11, 19, 56 (m = 1..6); axial on the standard representation iff exactly two orbits on {1..m}", "falsifier": "a different census or an axial subgroup with != 2 orbits"},
    {"id": "P-HH", "claim": "separable comparator algebras have HH^1 = 0 (computed) and Ext^1(M, M) = 0; D-moduli of the two-point comparator nonzero", "falsifier": "nonzero HH^1 on a separable algebra"},
    {"id": "P-INDEX", "claim": "free Z_k action on the k-fold cyclic cover of the figure-eight graph: ordinary index -k, character 0 off identity, equivariant index = -1 x regular representation", "falsifier": "nonzero character at a nonidentity element"},
    {"id": "P-E8", "claim": "Weyl dimension 248 (theta), 3875 (omega_1) with multiplicities 1/7/35; Jacobi on all basis triples; carrier classification stays PARTIAL unless an exhaustive parametrisation proof exists", "falsifier": "dimension mismatch or Jacobi failure"}],
    "external_theorems": [{"name": "Equivariant branching lemma (Golubitsky-Stewart-Schaeffer, Vol. II, XIII Thm 3.3)", "hypotheses": ["finite group action on V = ker", "absolutely irreducible", "Fix(Gamma) = 0", "D_xF(0,lambda) = c(lambda) I, c(0) = 0, c'(0) != 0", "Sigma axial"]},
                          {"name": "Robbin-Salamon spectral flow (crossing forms)", "hypotheses": ["symmetric family", "regular crossings"]},
                          {"name": "Hochschild vanishing for separable algebras", "hypotheses": ["finite-dimensional", "semisimple (trace form nondegenerate)", "characteristic 0"]},
                          {"name": "Free action / Lefschetz (Hopf trace) for finite complexes", "hypotheses": ["finite free cellular action", "operator equivariant"]}],
    "E8_budget_AD_193": {"candidates": "nilpotent elements supported on <= 3 degree-1 roots inside an open half-space (certified nilpotent), coefficients in {1, 2}", "max_candidates": 4000, "max_seconds": 600, "max_heap": "5g",
                         "stop": "candidate cap or time cap", "independent_check": "check_independent98.py recomputes the orbit-dimension invariants of a deterministic sample", "completeness": "never claimed without an exhaustive parametrisation proof (C24)"}})
tasks = re.findall(r"\*\*T(\d{4}) — ★ (.+?)\*\*", prompt); assert [int(t) for t, _ in tasks] == list(range(7721, 7891))
blocks = [("A", 7721, 7735), ("B", 7736, 7770), ("C", 7771, 7795), ("D", 7796, 7810), ("E", 7811, 7835), ("F", 7836, 7855), ("G", 7856, 7870), ("H", 7871, 7890)]
blk = lambda t: next(b for b, lo, hi in blocks if lo <= t <= hi)
dump(OUT / "TASK_PLAN_S98.json", {"task": "T7734", "count": len(tasks), "blocks": {b: hi - lo + 1 for b, lo, hi in blocks}, "tasks": [{"id": f"T{t}", "block": blk(int(t)), "title": n.rstrip(".")} for t, n in tasks]})
dump(OUT / "DISCLOSURE_S98.json", {"task": "T7735", "probes_before_prereg": ["read-only inspection of the S97 sources and S97 verifier/checker runs on a bundle clone (no src/main edits)", "S97 Maven chunks started on worktree S98-MERGE (no source edits)"],
     "wip_refs": [], "rule_169": "every ref cited by S98 documents is in session98.bundle"})
print("preregister98: wrote", len(list(OUT.glob("*.json"))), "records;", len(Q), "quotes;", len(rules), "rules;", len(locks), "locks;", len(tasks), "tasks")
