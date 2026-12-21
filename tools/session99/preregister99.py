#!/usr/bin/env python3
"""Session 99 preregistration (T7891-T7905). Writes docs/audit/evidence/session99/preregistration/*.json, docs/audit/AUTHOR_DECISIONS_S99.json and docs/audit/RULEBOOK_S99.json
from: the git facts of this clone (live head bc3a78de, S98 chain, S99-MERGE), the S98 bundle facts recorded below (verified in this session), the CCDR source extraction
(pandoc -t plain --wrap=none CCDR_v7_10_EN.docx; line numbers of that extraction; each quote carries the SHA-256 of its line so later checks are environment-independent),
the S99 prompt (docs/prompts/SESSION99_PROMPT_T7891-T8060.md) and AUTHOR_DECISIONS_S98.json. Deterministic (no clocks). Standard library only.
Usage: python3 tools/session99/preregister99.py SOURCE_TEXT"""
import hashlib, json, re, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
OUT = ROOT / "docs/audit/evidence/session99/preregistration"; OUT.mkdir(parents=True, exist_ok=True)
git = lambda *a: subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True, check=True).stdout.strip()
sha = lambda s: hashlib.sha256(s.encode("utf-8")).hexdigest()
fsha = lambda p: hashlib.sha256(p.read_bytes()).hexdigest()
dump = lambda p, o: p.write_text(json.dumps(o, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")
LIVE = "bc3a78ded10a834bfa192e0b0dd038c289ed01b1"
CHAIN = {"S98-MERGE": "54659917", "S98-PREREG": "d773f685", "S98-FLOW": "7d1542de", "S98-RESULTS": "e1ae82d5", "S98-VERIFY": "d1f7edc5", "S98-FINAL": "f06095c0"}

src = Path(sys.argv[1]).read_text(encoding="utf-8").splitlines()
prompt = (ROOT / "docs/prompts/SESSION99_PROMPT_T7891-T8060.md").read_text(encoding="utf-8").replace("\u00a0", " ")  # NBSP normalised for parsing
ad = json.loads((ROOT / "docs/audit/AUTHOR_DECISIONS_S98.json").read_text(encoding="utf-8"))

# T7891 snapshot
chain = {k: git("rev-parse", k) for k in CHAIN}; assert all(chain[k].startswith(v) for k, v in CHAIN.items())
dump(OUT / "SNAPSHOT_S99.json", {"task": "T7891", "remote": "https://github.com/rakovpublic/algebraphysicsflows", "branch": "ccdr-derivation-audit",
     "live_head": LIVE, "live_tree": git("rev-parse", LIVE + "^{tree}"), "live_parents": git("log", "-1", "--format=%P", LIVE).split(), "live_commit_time": git("log", "-1", "--format=%cI", LIVE),
     "live_subject": git("log", "-1", "--format=%s", LIVE), "fetched": "git fetch origin ccdr-derivation-audit on 2026-12-21 (S99 session)",
     "expected_live_head_matches": True, "groupimp_tree_live": git("rev-parse", LIVE + ":groupimp"), "groupimp_tree_S98_FINAL": git("rev-parse", "S98-FINAL:groupimp"),
     "groupimp_tree_identity_vs_3a4937f9": git("rev-parse", LIVE + ":groupimp").startswith("3a4937f9"),
     "divergence_vs_S98_FINAL": {"live_only_commits": int(git("rev-list", "--count", "S98-FINAL.." + LIVE)), "s98_only_commits": int(git("rev-list", "--count", LIVE + "..S98-FINAL"))},
     "live_vs_S98_FINAL": {"deleted_paths": [l[2:] for l in git("diff", "--name-status", "S98-FINAL", LIVE).splitlines() if l.startswith("D\t")],
                           "added_paths": [l[2:] for l in git("diff", "--name-status", "S98-FINAL", LIVE).splitlines() if l.startswith("A\t")],
                           "mode_changes": sum(1 for l in git("diff", "--summary", "S98-FINAL", LIVE).splitlines() if "mode change" in l)},
     "dirty_state": "clean checkout (no local modifications at preflight)", "remotes": ["origin = GitHub (fetch only; no push credentials)", "local98 = clone of session98.bundle"]})
# T7892 bundle
dump(OUT / "BUNDLE_S98.json", {"task": "T7892", "file": "session98.bundle", "sha256": "89c4806941926613bb7c67825054636eb6be11f822fc9167c045b70ef76b4303",
     "git_bundle_verify": "The bundle records a complete history (exit 0)", "refs": "session80-86, session88-98, session97-wip + tags S84..S98", "chain": chain,
     "S98_FINAL_tree": git("rev-parse", "S98-FINAL^{tree}"), "session97_wip": git("rev-parse", "session97-wip"), "handoff_live_head_note": "SESSION98_HANDOFF names dce43eb2 as live head; superseded by bc3a78de (live fetch)",
     "release_json_chain_matches": True, "ci": "CI_NOT_RUN"})
# T7893 audit inputs
inputs = {}
for s in range(90, 99):
    p = ROOT / f"docs/audit/inputs/Session{s}_audit.md"; inputs[f"Session{s}_audit.md"] = {"present": p.exists(), "sha256": fsha(p) if p.exists() else None}
prompts = {}
for p in sorted((ROOT / "docs/prompts").glob("SESSION9[3-9]_PROMPT_*.md")): prompts[p.name] = fsha(p)
dump(OUT / "AUDIT_INPUTS_S99.json", {"task": "T7893", "inputs": inputs, "missing": [k for k, v in inputs.items() if not v["present"]], "prompts_S93_S99": prompts,
     "Session98_audit_origin": "author-supplied (co-scientist-outputs/CCDR Standard Model derivation audit/Session98_audit.md), placed at docs/audit/inputs/ in S99-PREREG",
     "restored_from_bundle": "Session92/93/96_audit.md and prompts SESSION93/94/97 are absent on the live head; present at S98-FINAL (restored by S99-MERGE)"})
# T7894 merge
diff_ls = git("diff", "--name-status", LIVE, "S99-MERGE").splitlines()
dump(OUT / "MERGE_S99.json", {"task": "T7894", "commit": git("rev-parse", "S99-MERGE"), "tree": git("rev-parse", "S99-MERGE^{tree}"), "parents": git("log", "-1", "--format=%P", "S99-MERGE").split(),
     "tree_equals_S98_FINAL": git("rev-parse", "S99-MERGE^{tree}") == git("rev-parse", "S98-FINAL^{tree}"),
     "groupimp_tree_equals_S98_FINAL": git("rev-parse", "S99-MERGE:groupimp") == git("rev-parse", "S98-FINAL:groupimp"),
     "restored_paths": [l[2:] for l in diff_ls if l.startswith("A\t")], "removed_paths": [l[2:] for l in diff_ls if l.startswith("D\t")],
     "restored_count": sum(1 for l in diff_ls if l.startswith("A\t")), "mode_changes_restored": sum(1 for l in git("diff", "--summary", LIVE, "S99-MERGE").splitlines() if "mode change" in l),
     "modified_paths": [l[2:] for l in diff_ls if l.startswith("M\t")]})
# T7895 baseline (filled from the fresh-clone reproduction log after it finishes: docs/audit/evidence/session99/REPRO_S98.json, written in RESULTS)
dump(OUT / "BASELINE_S99.json", {"task": "T7895", "expected": {"check_independent98": "109/109", "verify_session98": "147/147", "mutants": "97/97", "reproduce98": "regenerated tree equals committed"},
     "procedure": "fresh clone of session98.bundle (/tmp clone, branch session98) -> tools/session98/reproduce98.sh; then tools/session98/regression98.sh chunks offline on the S98-FINAL groupimp tree (-Xmx4g)",
     "recorded_in": "docs/audit/evidence/session99/REPRO_S98.json (written after the run; the run started before PREREG and touches no source; disclosed)"})
# T7896 errata (summary; details in docs/audit/CORRECTIONS_S99.md)
ERR = [
    {"id": "E23", "location": "CCDRFinitePathSession98Operations fold-bifurcation-adm; EquivariantBifurcationAlgebra kasner_circle_spectral_flow", "finding": "both run on CompactificationRankTheory.kasnerCircleTidal() (tidal operator) labelled ADM", "lock": "C2/C26", "repair": "T7922: ADM delta-H family A(p) = -I - p 1^T on the Kasner circle, gauge-reduced log-time state; tidal family relabelled; regression test"},
    {"id": "E24", "location": "CCDRFinitePathSession98Operations fold-index-family", "finding": "hard-coded vacuum point (-1/2,1/2,1/2,1/2) in a production op", "lock": "C29", "repair": "T8033: consumes a typed carrier from fold-reset-map; point moved to tests"},
    {"id": "E25", "location": "CascadeRecurrence.select", "finding": "LEAST_OCCUPANCY / SHORTEST_AT_TRIGGER fall through to default: return -1", "lock": "C28", "repair": "T7946: exhaustive switch, SHORTEST_AT_TRIGGER on trigger-surface extents, LEAST_OCCUPANCY only with a content model else SELECTION_RULE_NOT_IMPLEMENTED"},
    {"id": "E26", "location": "QStarStructureAnalysis.qMorphisms", "finding": "root-only certification: 276/277 candidates undecided because local Q is known only at component roots", "lock": "C32", "repair": "T7966-T7985: local-q-fibre / q-plane-transport at non-root vertices with holonomy certificates; root-only counts kept as regression"},
    {"id": "E27", "location": "S98 evidence ledger", "finding": "one Maven method as evidence for T7738/40/41/42/45/46/47 and T7736/T7739; declared examples labelled NATIVE", "lock": "C33", "repair": "T8047: per-task assertion IDs; DECLARED provenance on declared families"},
    {"id": "E28", "location": "CCDRFinitePathSession97Operations fold-avalanche", "finding": "calls the legacy FoldEventRankAnalysis.avalanche builder", "lock": "AD-205", "repair": "T7947-T7949: delegate to fold-cascade-recurrence via MathTool; six acceptance tests"}]
dump(OUT / "ERRATA_S99.json", {"task": "T7896", "errata": ERR, "new_locks": ["C35", "C36", "C37", "C38", "C39"]})
# T7897 AD ledger
sec21 = prompt[prompt.index("## 2.1 AD-200"):prompt.index("## 2.2 AD-207")]; sec22 = prompt[prompt.index("## 2.2 AD-207"):prompt.index("## 2.3 Adoption")]
def rows(sec):
    o = []
    for line in sec.splitlines():
        m = re.match(r"^\| \*\*(AD-\d{3}) — (.+?)\*\*\s*\|(.+)\|(.+)\|\s*$", line)
        if m: o.append((m.group(1), m.group(2).strip(), m.group(3).strip(), m.group(4).strip()))
    return o
r21, r22 = rows(sec21), rows(sec22)
assert [r[0] for r in r21] == [f"AD-{i}" for i in range(200, 207)] and [r[0] for r in r22] == [f"AD-{i}" for i in range(207, 212)], ([r[0] for r in r21], [r[0] for r in r22])
for i, q, ans, cons in r21: ad["decisions"].append({"id": i, "question": q, "answer": ans, "consequence": cons, "status": "ANSWERED_BY_AUTHOR", "date": "2026-12-21", "origin": "S99"})
for i, q, dflt, scope in r22: ad["decisions"].append({"id": i, "question": q, "default": dflt, "scope": scope, "status": "DEFAULT_PENDING_AUTHOR", "origin": "S99"})
ad.update({"session": 99, "tasks": "T7891-T8060", "date": "2026-12-21", "next_ad": "AD-212", "next_pointer": "T8061",
           "s99_status": {"AD-200..206": "ANSWERED_BY_AUTHOR (2026-12-21)", "AD-207..211": "DEFAULT_PENDING_AUTHOR", "AD-195..199": "DEFAULT_PENDING_AUTHOR (not reopened)", "AD-97": "NOT YET", "AD-85": "pending", "next_ad": "AD-212"}})
dump(ROOT / "docs/audit/AUTHOR_DECISIONS_S99.json", ad)
# T7898 rulebook 170-181 + C25-C39
sec = prompt[prompt.index("## 3.12 Track D"):prompt.index("## 3.13")]
rules = [{"rule": int(n), "name": a.strip(), "text": b.strip()} for n, a, b in re.findall(r"^(\d{3})\. \*\*(.+?):\*\*\s*(.+)$", sec, re.M)]
locks = [{"id": i, "name": a.strip(), "text": b.strip()} for i, a, b in re.findall(r"^- \*\*(C\d\d) — (.+?):\*\*\s*(.+)$", prompt[prompt.index("## 3.13"):prompt.index("# 4. TASK PLAN")], re.M)]
assert [r["rule"] for r in rules] == list(range(170, 182)) and [c["id"] for c in locks] == [f"C{i}" for i in range(25, 40)], (len(rules), len(locks))
dump(ROOT / "docs/audit/RULEBOOK_S99.json", {"session": 99, "carried": "Rules 1-169 unchanged (RULEBOOK_S98.json) including correction locks C1-C24", "new": rules, "correction_locks": locks,
     "tests": "each rule / lock has one positive and one negative executable check in tools/session99/verify_session99.py (R170..R181, N170..N181, L25..L39, M25..M39)", "numbering_ok": True})
# T7902 source quotes
def quote(qid, line, start, end=None, what=""):
    l = src[line - 1]; i = l.index(start); j = (l.index(end, i) + len(end)) if end else len(l)
    return {"id": qid, "line": line, "text": l[i:j], "line_sha256": sha(l), "about": what}
Q = [quote("Q99-1.1a", 39, "χ_k(V, t)", what="trigger chi_k (scalar)"), quote("Q99-1.1b", 45, "S_total", what="S_total with c_W W_k"),
     quote("Q99-1.3a", 63, "Thermodynamic time directionality.", "in normal cosmological evolution.", "RVM monotone cooling / cascade direction"),
     quote("Q99-1.3b", 75, "ρ_vac(H) =", "between vacuum and matter.", "RVM vacuum law"),
     quote("Q99-3.7.1a", 233, "Let the pre-reduction region", "(defined in §3.7.3).", "frame e_0..e_{k-1}; removes one spatial direction (q_source = 1, HARD_CORE)"),
     quote("Q99-3.7.1b", 235, "The induced metric on ∂V is", "projected out.", "induced metric h_ab"), quote("Q99-3.7.1c", 237, "The Kaluza–Klein tower", "along n_k;", "KK tower on the folded direction"),
     quote("Q99-3.7.2s", 241, "Among the (k−1) candidate spatial directions", "most sparsely distributed.", "selection statement argmin U_a"),
     quote("Q99-3.7.2a", 245, "U_a =", what="occupancy functional U_a"), quote("Q99-3.7.2w", 247, "where ω_a(x) is the directional extent weight", "⟨ (Δx_a)(Δx_b) ⟩_content.", "omega_a as normalised second moment"),
     quote("Q99-3.7.2t", 261, "The trigger χ_k = S_total / [A_{k−1}/4G_k] saturates first along the configuration", "least boundary capacity;", "qualitative 'saturates first along' remark (not a direction-resolved saturation functional)"),
     quote("Q99-3.7.2c", 263, "Applied at every stage", "terminal 5 → 4 step", "endpoint / ordering rule"),
     quote("Q99-273", 273, "The reduction flows strictly", "future-pointing temporal arrow e_0.", "orientation of e_0 (AD-195)"),
     quote("Q99-311", 311, "N → N−1", "evaluated at the appropriate k.", "cascade chain N -> 4, trigger chi_k -> 1 per step"),
     quote("Q99-519", 519, "energy sloshing", "dρ_vac/dt = −dρ_matter/dt.", "RVM exchange relation"),
     quote("Q99-729", 729, "P24 — DA/O upper bound N ≤ 11.", what="N <= 11"),
     quote("Q99-1403", 1403, "we can only observe the k = 4 → 3 (BH formation)", "of our own slice.", "4 -> 3 the only observable transition")]
MISSING = ["nonlinear local update law (CCDR evolution of V_k between events)", "kinetic/variational structure for occupancy (metric on the U_a variations)", "relaxation criterion after a fold",
           "next-axis selection law on the post-fold carrier beyond argmin U_a with an underdetermined omega_a domain/normalisation (OP19 open)", "Q transport law at non-root vertices",
           "native A3 selector (map fold/Q history -> star configuration)", "native group action for the index", "directional (direction-resolved) saturation functional chi_a", "native reset/quotient map R_{D,q}", "simultaneous-event rule"]
dump(OUT / "SOURCE_QUOTES_S99.json", {"task": "T7902", "source": "CCDR_v7_10_EN.docx", "source_sha256": fsha(ROOT / "CCDR_v7_10_EN.docx"),
     "extraction": "pandoc -t plain --wrap=none (line numbers of that extraction)", "numbers_firewalled": True, "quotes": Q, "SOURCE_INPUT_MISSING": MISSING})
# T7899 inventory plan / T7901 schema / T7903 capacity / T7904 predictions / task plan
dump(OUT / "ARCHITECTURE_PLAN_S99.json", {"tasks": ["T7899", "T7901"], "pipeline": "Algebra -> concrete builder / registered operations -> MathTool -> typed flow",
     "new_algebra": {"class": "algebra.concrete.ConstrainedEvolutionEventAlgebra", "carrier": "mathematics.topology.ConstrainedEvolutionSystem", "field": "constrainedEvolutionEvents",
                     "ops": ["constraint-manifold", "constraint-preserving-vector-field", "native-kinetic-metric", "constrained-hessian", "nonlinear-flow", "saturation-functional", "trigger-surface", "spatial-fibration",
                             "directional-saturation-data", "event-transversality", "fold-direction", "fold-reset-map", "post-fold-carrier", "relaxation-dynamics", "retrigger-time", "event-sequence", "simultaneous-event-rank"]},
     "builders": {"ConstrainedEvolutionTheory": "the 17 operations on a system (general mathematics)", "BianchiCosmology": "GR_BULK Bianchi-I / Kasner-scalar / Bianchi-II systems, H1, DeWitt, BKL, billiards, quiescence, KK landing, direct T^q vs sequential, G1/G2",
                  "FoldEventTheory": "CCDR I3 system from quoted data, E1-E6 assembly, no-map theorem, compactification amount, cascade dynamics", "QDescentTheory (jordan)": "local Q fibres, transport, intertwiners, cocycle, descent",
                  "E8SubsystemClassification (jordan)": "closed root subsystems of E8, W-conjugacy, coverage, centralisers, Vinberg scope, graded pieces", "ChiralSectorTheory": "KK U(1) action, spin lifts, Dirac on T^q, index transport, K1a/K1b",
                  "A3SpectralBridge (jordan)": "native selector signature, star-map/HM/Kempf on the selector image, spectral-triple constructor and axiom checks", "PolynomialIdealCertificates (jordan)": "cofactor / Groebner ideal-membership certificates"},
     "typed_results": "mathematics.topology.EventResults (ConstraintManifoldResult ... ChiralSectorResult), SST99Inputs / SST99Result (mathematics.jordan)",
     "registrar": "CCDRFinitePathSession99Operations.register(this, math) after the S98 registrar in CCDRFinitePathAlgebra",
     "extensions": {"(a)": "FiniteCategoryAlgebra + TannakianReconstructionAlgebra: local-q-fibre, q-plane-transport, overlap-intertwiner, cocycle-obstruction, shared-vertex-descent, global-q-descent",
                    "(b)": "ReductiveIncidenceInvariantAlgebra: native-fold-q-selector, equivariant-star-map, hilbert-mumford-certificate, kempf-optimality, stable-orbit-uniqueness",
                    "(c)": "RootSystemAlgebra + ExceptionalLieRepresentationAlgebra + MatrixLieRepresentationAlgebra: closed-subsystem-parametrisation, weyl-orbit-stabiliser, centraliser-classification, graded-embedding, exhaustive-coverage-certificate, vinberg-conjugacy",
                    "(d)": "SpinGeometryAlgebra + EquivariantIndexAlgebra + LocalBRSTCohomologyAlgebra: native-group-action, spin-lift, lift-cocycle, equivariant-dirac, index-transport, derived-anomaly",
                    "(e)": "SpectralTripleDeformationAlgebra + FiniteDiracModuliAlgebra: native-spectral-triple-constructor, spectral-triple-axioms"},
     "no_LocalQSystemAlgebra": "unless T7966 negative proof", "no_RootSubsystemOrbitAlgebra": "unless T8006 negative proof", "no_parallel_engine": True})
dump(OUT / "SCHEMA_S99.json", {"task": "T7901", "common": ["operation", "provenance", "status", "assumptions", "source_quotes", "hypotheses (PASS/FAIL/NOT_APPLICABLE/NOT_CHECKED)", "certificate", "result_sha256 (SHA-256 of json())"],
     "records": ["ConstrainedEvolutionSystem", "ConstraintManifoldResult", "KineticMetricResult", "ConstrainedHessianResult", "FlowResult", "SpatialFibrationResult", "DirectionalSaturationResult", "TriggerSurfaceResult", "TransversalityResult",
                 "FoldDirectionResult", "ResetMapResult", "RelaxationResult", "RetriggerResult", "EventSequenceResult", "SimultaneousRankResult", "EventTheoremResult", "CompactificationAmountResult", "GenericityResult", "TieOrbitResult",
                 "ComparatorResult", "GaugeSpectrumResult", "CascadeDynamicsResult", "QDescentResult", "SelectorResult", "SpectralTripleConstructionResult", "E8ClassificationResult", "ChiralSectorResult", "SST99Inputs", "SST99Result"]})
dump(OUT / "CAPACITY_PLAN_S99.json", {"task": "T7903", "priority": ["Block A", "Block B core (algebra, I1 slice, H1, DeWitt, transversality, E1-E6, amount table, G1/G2, comparators)", "Block C (retrigger on the post-fold carrier, AD-205)",
     "Block D (transport + one certified gluing)", "Block E (selector signature)", "Block F (E8 parametrisation)", "Block G (KK action, spin lifts)", "Block H (integration, verification, release)"],
     "ledger_columns": ["completed_with_evidence", "conditional", "exact_no_go", "source_blocked", "resource_limited"],
     "may_terminate_NOT_IMPLEMENTED_RESOURCE_LIMIT": ["T7998 (deformation complex of a constructed triple: only if a triple is constructed)", "T8013 (centralisers beyond root-subsystem data)", "T8034 (boundary / eta route)", "T7981 (Tannakian reconstruction of a descended object)"],
     "never_resource_limited": "Block B core tasks T7906-T7942"})
dump(OUT / "PREDICTIONS_S99.json", {"task": "T7904", "predictions": [
    {"id": "P-H1", "claim": "Bianchi-I vacuum, lapse 1: constrained linear solutions = time translation (-eps p/t^2) + (n-2) neutral Kasner-sphere moves (c/t, 1^T c = p^T c = 0) + n constant rescalings; physical homogeneous growing modes 0 in both orientations (n = 3..10)", "falsifier": "a constrained solution outside this span, or a gauge-invariant ratio growing in one orientation"},
    {"id": "P-DEWITT", "claim": "G = I - 1 1^T (+ (1/2) G_AB scalar block): signature (n-1, 1) (+ m positive); Hamiltonian constraint = null cone; Euclidean (= identity) on 1^T dbeta = 0; S98 log-extent Gram equals the DeWitt restriction exactly", "falsifier": "different inertia or a nonzero difference of Gram matrices"},
    {"id": "P-BKL", "claim": "DeWitt reflection in the wall alpha = 2 beta_1 maps Kasner p to p' = (-p1, p2 + 2p1, p3 + 2p1)/(1 + 2p1); sum p' = 1, sum p'^2 = 1; selected axis = the negative exponent; bounce (n unchanged)", "falsifier": "constraint failure"},
    {"id": "P-BILLIARD", "claim": "stable Kasner (all 1 + p_a - p_b - p_c > 0) exists at D = 11 with the rational witness (-5421, -5421, -4776, 4309 x 7)/14545 (minimum wall 506/14545); D <= 10 none (Demaret-Henneaux-Spindel, EXTERNAL_THEOREM); FIREWALL: never an explanation of N <= 11", "falsifier": "witness fails a constraint or a wall"},
    {"id": "P-LANDING", "claim": "KK fold on axis a lands in the all-positive region iff p_i > -p_a/(d-3) for all i != a; folding the unique negative axis of W1 lands there for d = 5..11", "falsifier": "a point violating the equivalence"},
    {"id": "P-G2", "claim": "at an S_m tie the post-fold carriers of all tied axes coincide up to permutation (exponents, scalar velocities, field metric); exact on (-1/3, 2/3, 2/3) and S_m ties m <= 6, d <= 11", "falsifier": "non-isometric post-fold carriers for tied axes"},
    {"id": "P-TORUS", "claim": "direct T^q reduction field metric 2(delta_ab + 1/(d'-2)) on radions equals the sequential metric after sigma_j' = sigma_j + sum_{i<j} sigma_i/(d-2-i) ...; q vectors, q(q-1)/2 axions both ways", "falsifier": "metric or count mismatch"},
    {"id": "P-Q", "claim": "first Q target: one certified shared-vertex gluing with a non-root occurrence and a verified composition law; otherwise exact reason", "falsifier": "n/a (investigate only, AD-203)"},
    {"id": "P-E8", "claim": "closed root subsystems of E8 enumerated by iterated extended/ordinary diagram deletions; W-classes decided by a canonical form; same-type non-conjugate pairs detected; Vinberg scope = semisimple carriers only (S98 root-support carriers are nilpotent)", "falsifier": "independent count mismatch"},
    {"id": "P-K1", "claim": "flat T^q: Isom_0 = U(1)^q abelian; even q: twisted chiral Dirac index 0 (A-hat = 1, flat Chern character); odd q: ODD_DIMENSIONAL_CHIRAL_INDEX_NOT_DEFINED", "falsifier": "nonzero index on an exact flat instance"}],
    "limits": {"E8_cap": 4000, "E8_cap_unchanged_AD_204": True, "maven_heap": "-Xmx4g (8 GB host)", "subsystem_enumeration_cap": "none needed (finite; stop at fixpoint)", "Q_reroot_budget": "Session95Poly / Kato budgets as in S95; overrun -> BLOCKED_WITH_EXACT_REASON",
               "stopping_rules": "E8 bounded search stops at the 4000 candidate cap; Q scaling only after one certified gluing", "independent_checks": "tools/session99/check_independent99.py (no session imports, no Java-generated expectations)"}})
tasks = re.findall(r"\*\*T(\d{4}) — ★ (.+?)\*\*", prompt); assert [int(t) for t, _ in tasks] == list(range(7891, 8061)), len(tasks)
blocks = [("A", 7891, 7905), ("B", 7906, 7945), ("C", 7946, 7965), ("D", 7966, 7985), ("E", 7986, 8005), ("F", 8006, 8025), ("G", 8026, 8040), ("H", 8041, 8060)]
blk = lambda t: next(b for b, lo, hi in blocks if lo <= t <= hi)
dump(OUT / "TASK_PLAN_S99.json", {"task": "T7904", "count": len(tasks), "blocks": {b: hi - lo + 1 for b, lo, hi in blocks}, "tasks": [{"id": f"T{t}", "block": blk(int(t)), "title": n.rstrip(".")} for t, n in tasks]})
dump(OUT / "DISCLOSURE_S99.json", {"task": "T7905", "probes_before_prereg": ["read-only inspection of S98 sources (registrar, KK reduction, cascade recurrence, Q morphisms, E8 classification)", "S98 reproduction (reproduce98.sh + Maven chunks) on a fresh bundle clone (no source edits)",
     "exploratory float search for a D = 11 stable Kasner point, rounded to the exact rational witness recorded in PREDICTIONS (scratch script, not in the tree)"], "wip_refs": [], "rule_169": "every ref cited by S99 documents is in session99.bundle"})
print("preregister99: wrote", len(list(OUT.glob("*.json"))), "records;", len(Q), "quotes;", len(rules), "rules;", len(locks), "locks;", len(tasks), "tasks")
