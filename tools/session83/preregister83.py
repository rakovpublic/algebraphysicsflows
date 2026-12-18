#!/usr/bin/env python3
"""Session 83 preregistration writer (Block A, T5171-T5185). Administrative only: writes the frozen registers
PR-CHR-83, PR-U83, PR-GFAM-83, PR-LEDGER-83, PR-NUM-3, PR-SST-83, PR-GATE-18, the author-decision file AD-40..45,
the 170-task ledger with its dependency DAG and the Block A preflight snapshot. Contains no algebra and no results."""
import hashlib, json, re, subprocess, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
EV = ROOT / "docs/audit/evidence/session83/preregistration"
EV.mkdir(parents=True, exist_ok=True)
PROMPT = ROOT / "docs/prompts/SESSION83_PROMPT_T5171-T5340.md"


def sh(*a):
    return subprocess.run(a, cwd=ROOT, capture_output=True, text=True).stdout.strip()


def sha(p):
    return hashlib.sha256(Path(p).read_bytes()).hexdigest()


def dump(name, obj):
    p = EV / name
    p.write_text(json.dumps(obj, indent=2, ensure_ascii=False) + "\n")
    return p


# ------------------------------------------------------------------ task ledger (titles parsed from the verbatim prompt)
txt = PROMPT.read_text()
tasks = []
for m in re.finditer(r"(?m)^\*\*T(\d{4}) — (★ )?(.*?)\*\* ?(.*)$", txt):
    tasks.append({"id": int(m.group(1)), "star": bool(m.group(2)), "title": m.group(3).rstrip("."), "body": m.group(4)})
assert len(tasks) == 170 and [t["id"] for t in tasks] == list(range(5171, 5341)), len(tasks)
BLOCKS = [("A", 5171, 5185), ("B", 5186, 5205), ("C", 5206, 5235), ("D", 5236, 5255), ("E", 5256, 5280), ("F", 5281, 5300), ("G", 5301, 5325), ("H", 5326, 5340)]
blk = lambda i: next(b for b, a, z in BLOCKS if a <= i <= z)
# dependency DAG from prompt section 5 (edges point from prerequisite to dependant)
E = set()
def dep(a, b): E.add((a, b))
for i in range(5172, 5186): dep(5171, i)
for i in range(5181, 5185): dep(5177, i)
for i in range(5177, 5185): dep(i, 5185)
for t in tasks:
    if t["id"] > 5185: dep(5185, t["id"])
for b in (5186, 5187):
    for i in range(5206, 5236): dep(b, i)
    dep(b, 5290)
for b in range(5188, 5192):
    for i in (5193, 5195, 5199, 5307, 5309): dep(b, i)
dep(5190, 5195); dep(5190, 5236); dep(5190, 5237); dep(5192, 5193); dep(5192, 5194); dep(5192, 5195); dep(5193, 5195); dep(5192, 5196)
for i in range(5200, 5205): dep(5195, i)
for i in range(5186, 5205): dep(i, 5205)
chain = [5206, 5207, 5208, 5209, 5210, 5211, 5212, 5213, 5214, 5215, 5216, 5217]
for a, b in zip(chain, chain[1:]): dep(a, b)
for i in range(5218, 5235): dep(5217, i)
for i in range(5218, 5235): dep(i, 5235)
for i in range(5237, 5255): dep(5236, i)
for i in range(5238, 5255): dep(5237, i)
for i in range(5236, 5255): dep(i, 5255)
for i in (5256, 5257):
    for j in (5258, 5259): dep(i, j)
for i in range(5264, 5269): dep(i, 5260)
dep(5260, 5261); dep(5261, 5262); dep(5261, 5263)
for i in range(5256, 5280): dep(i, 5280)
dep(5281, 5282); dep(5281, 5283); dep(5281, 5284)
for i in range(5281, 5300): dep(i, 5300)
dep(5235, 5301); dep(5255, 5301); dep(5280, 5301); dep(5300, 5308)
for i in range(5302, 5326): dep(5301, i)
dep(5302, 5303); dep(5303, 5304); dep(5304, 5305); dep(5305, 5306)
for i in range(5306, 5325): dep(i, 5325)
for i in range(5326, 5341): dep(5325, i)
for i in range(5326, 5340): dep(i, 5340)
# acyclicity (Kahn) and execution order
nodes = [t["id"] for t in tasks]
indeg = {n: 0 for n in nodes}
for a, b in E: indeg[b] += 1
order, ready = [], sorted(n for n in nodes if indeg[n] == 0)
while ready:
    n = ready.pop(0); order.append(n)
    for a, b in sorted(E):
        if a == n:
            indeg[b] -= 1
            if indeg[b] == 0: ready.append(b); ready.sort()
assert len(order) == 170, "dependency cycle"

# ------------------------------------------------------------------ preflight snapshot (T5171-T5174)
pub = "ea571a9d118a800bc83a201cd10b1f4d353acd8e"
snap = {
    "task": [5171, 5172, 5173, 5174],
    "public_branch": "ccdr-derivation-audit",
    "public_head": sh("git", "rev-parse", "origin/ccdr-derivation-audit") or pub,
    "public_head_parent": sh("git", "rev-parse", pub + "^"),
    "public_head_tree": sh("git", "rev-parse", pub + "^{tree}"),
    "public_head_author": sh("git", "log", "-1", "--format=%an <%ae> %aI", pub),
    "public_head_committer": sh("git", "log", "-1", "--format=%cn <%ce> %cI", pub),
    "public_head_message": sh("git", "log", "-1", "--format=%s", pub),
    "bundle": {"file": "session82.bundle (Session 82 delivery)", "refs": {
        "session82": sh("git", "rev-parse", "b82/session82"), "session81": sh("git", "rev-parse", "b82/session81"), "session80": sh("git", "rev-parse", "b82/session80")},
        "session82_tree": sh("git", "rev-parse", "b82/session82^{tree}"),
        "parents": {c: sh("git", "log", "-1", "--format=%P", c) for c in ["57d5a306", "953235b8", "479f8645", "d3391fd0", "05d0594e", "49e9db4e"]},
        "status": "VERIFIED (git bundle verify OK; all six claimed commits resolve with the claimed parent links)"},
    "reconciliation_public_vs_bundle": {
        "paths_differing": int(sh("bash", "-c", f"git diff --name-only {pub} 57d5a306 | wc -l") or 0),
        "summary": "pax_global_header added in public (content '52 comment=<sha>', a tar-archive artefact); .gitattributes deleted in public; 83 executable-mode changes 100755->100644; .gitignore differs by removal of a duplicated 'pax_global_header' ignore line and its Session 80 comment (the prompt said no other content difference: corrected here)",
        "restoration": "S83-PREREG tree = verified bundle tree 111e8fff (restores .gitattributes, executable modes and .gitignore from verified history; pax_global_header removed) + Session 83 preregistration files",
        "two_parent_merge": "S83-PREREG parents = public HEAD ea571a9 and bundle tip 57d5a306 (both resolve)"},
    "runtime": {"java": "Temurin 17.0.21.1 (OpenJDK 64-Bit Server VM)", "maven": "Apache Maven 3.9.11", "baseline_offline_compile": "exit 0 (23 s) on 57d5a306"},
    "task_pointer": 5171,
    "registered_operations_s82": 4324, "graph_v17": {"nodes": 1452, "edges": 3260, "ext": 94, "violations": 0},
    "s82_sources_sha256": {p: sha(ROOT / p) for p in [
        "SESSION82_REPORT_T5001_PLUS.md", "SESSION82_HANDOFF.md", "docs/prompts/SESSION82_PROMPT_T5001-T5170.md", "docs/audit/AUTHOR_DECISIONS_S82.json",
        "docs/audit/STRUCTURAL_SM_DECISIVE_S82.md", "docs/audit/DSTRAT_THETA_GROUPS_S82.md", "docs/audit/ANNIHILATOR_TRANSPORT_S82.md", "docs/audit/MINIMAL_SELECTOR_S82.md",
        "docs/audit/FAMILY_INDEX_ANOMALY_S82.md", "docs/audit/MCDT_ENDPOINT_S82.md", "docs/audit/TASK5001_PLUS_PREMISE_CLASSES.json", "docs/audit/TASK5001_PLUS_TYPED_GRAPH.json",
        "docs/audit/STRUCTURAL_STRATIFICATION_S82.json", "docs/audit/TASK5001_PLUS_VERIFICATION_SUMMARY.json", "docs/audit/TASK5001_PLUS_PREREGISTRATION_LEDGER.json"] if (ROOT / p).exists()},
    "s82_source_blobs": {p: sh("git", "rev-parse", "57d5a306:" + p) for p in ["SESSION82_REPORT_T5001_PLUS.md", "SESSION82_HANDOFF.md", "docs/prompts/SESSION82_PROMPT_T5001-T5170.md"]},
    "s1_s11_source": {"path": "docs/audit/SESSION71_PROMPT_T3131-T3300.md", "sha256": sha(ROOT / "docs/audit/SESSION71_PROMPT_T3131-T3300.md"), "expected_prefix": "99b3b873"},
    "pr_minsel_82_signature_sha256_prefix": "f92c04a9",
}
assert snap["s1_s11_source"]["sha256"].startswith("99b3b873"), snap["s1_s11_source"]
dump("PREFLIGHT_S83.json", snap)

# ------------------------------------------------------------------ predating texts (T5178) and quote locators
pre = {}
for f in ["CCDR_v7_10_EN.docx", "Synthesis_v3_9_EN.docx"]:
    hist = sh("git", "log", "--all", "--reverse", "--format=%H %aI", "--", f).splitlines()
    pre[f] = {"blob": sh("git", "rev-parse", "HEAD:" + f), "sha256": sha(ROOT / f), "earliest_commit": hist[0].split()[0] if hist else None,
              "earliest_commit_date": hist[0].split()[1] if hist else None, "distinct_blobs_in_history": sorted({sh("git", "rev-parse", h.split()[0] + ":" + f) for h in hist}),
              "core_properties_note": "docProps/core.xml created/modified 2026-05-27 (supporting evidence only)"}
QUOTES = [  # locators: (file, section heading regex, paragraph index offset after heading); the text is extracted verbatim in Block C (T5206)
    ("Q1.1", "CCDR_v7_10_EN.docx", "1.1 The Single Rule", 1), ("Q1.2", "CCDR_v7_10_EN.docx", "1.2 Locality and Asynchrony", 1),
    ("Q1.2b", "CCDR_v7_10_EN.docx", "1.2 Locality and Asynchrony", 2), ("Q3.6", "CCDR_v7_10_EN.docx", "3.6 Compactification Principle", 1),
    ("Q3.7.1", "CCDR_v7_10_EN.docx", "3.7.1 The reduction co-vector", 2), ("Q3.7.2", "CCDR_v7_10_EN.docx", "3.7.2 The least-matter-occupancy", 1),
    ("Q3.7.3", "CCDR_v7_10_EN.docx", "3.7.3 Chirality from the oriented terminal fold", 1), ("Q3.7.3s2", "CCDR_v7_10_EN.docx", "3.7.3 Chirality from the oriented terminal fold", 3),
    ("QS21.9.1", "Synthesis_v3_9_EN.docx", "21.9.1 Dimension-identity", 1), ("QS21.9.2", "Synthesis_v3_9_EN.docx", "21.9.2 Least-matter", 1),
    ("QS21.9.3", "Synthesis_v3_9_EN.docx", "21.9.3 The oriented fold", 1), ("QHC", "Synthesis_v3_9_EN.docx", "The architecture follows Lakatos", 0)]

# ------------------------------------------------------------------ PR-CHR-83 (T5181)
chr83 = {
    "id": "PR-CHR-83", "task": 5181, "frozen_before": "any fold-geometry computation (Block C)",
    "predating_sources": pre, "quote_locators": [dict(zip(["id", "file", "heading", "offset"], q)) for q in QUOTES],
    "g6_rule": "G6 credit only for content literally present in the quoted sentence; every formalisation choice made in Session 83 is Session-83 content and is listed per reading.",
    "readings": {
        "CHR-a": {"content": "Elementary event = one reflection r_n.", "formal_P7": "every edge of the cascade complex is L -> r_n L for one non-isotropic n in A0", "text_supplied": ["one direction removed per k->k-1 step (Q3.7.1)"], "s83_choices": ["identify the physical removed direction with a vector of A0 (requires D_fold)", "identify the step with a reflection"]},
        "CHR-b": {"content": "Elementary same-chirality event = minimal chirality-preserving composite of folds (two folds).", "formal_P7": "every A1 edge at a vertex is L -> r_m r_n L for non-isotropic n, m", "text_supplied": ["fold addresses (n_k, eps_k) (Q3.7.1)", "chirality fixed by the oriented terminal fold (Q3.7.3)"], "s83_choices": ["D_fold", "pairing consecutive folds into one event"]},
        "CHR-c": {"content": "One event per vertex (descent).", "formal_P7": "the edge annihilator N is constant over the star (DESCENT)", "text_supplied": [], "s83_choices": ["vertex = locality", "one event per vertex"]},
        "CHR-d": {"content": "One cascade history per locality; the fold sequence is unique at a locality, and every A1 step at a vertex uses the last two folds of that history.", "formal_P7": "D_fold and H_unique: every A1 neighbour of p is r_{m'} r_{n'} L_p with n', m' in the fold plane Pi spanned by the images of the last two fold addresses of the unique history at p", "text_supplied": ["fold addresses (Q3.7.1)", "locally triggered stages (Q1.2)"], "s83_choices": ["D_fold", "H_unique", "steps at a vertex use the last two folds"]},
        "CHR-e": {"content": "Temporal reading only: one event at a time (asynchrony), no spatial constraint.", "formal_P7": "no constraint on the star", "text_supplied": ["local, asynchronous (QHC, Q1.2)"], "s83_choices": []},
        "CHR-f": {"content": "No per-vertex constraint.", "formal_P7": "no constraint on the star", "text_supplied": [], "s83_choices": []}},
    "per_reading_report": ["formal P7 statement", "implied star type", "A3 verdict", "SM-package verdict", "text-supplied content", "Session-83 formalisation choices", "G1-G6", "R1-R5", "dependence on D_fold", "dependence on H_unique", "preserves one-dimension-at-a-time collapse"],
    "dictionary_search_scope": {"texts": ["CCDR_v7_10_EN.docx", "Synthesis_v3_9_EN.docx"], "patterns": ["fold address", "co-vector", "n_k", "A_0", "A0", "Cl(10)", "Clifford", "spinor", "reflection", "Spin(10)"],
                                "author_definitions": ["X23a / AD-1 (docs/audit/AUTHOR_DECISIONS_S75.json)"], "catalogue": "groupimp/src/test/resources/mathematics/concrete-catalog.tsv operation names containing 'fold'",
                                "acceptance": "a map counts only if it is stated with domain {n_k, eps_k}, codomain A0 (or a registered P7 builder output), and is canonical and equivariant; Session81Fold.realise is excluded by AD-41 (endpoint-adaptive, free parameter)"},
    "separate_questions": {"D_fold": "canonical equivariant map (n_k, eps_k) -> A0", "H_unique": "all A1 steps at one locality use one shared history and its last two fold addresses"},
    "outcomes": ["NATIVE_A3 (requires D_fold and H_unique from predating text)", "CONDITIONAL_A3 on named D_fold/H_unique premises", "NO_GO_SCOPED", "UNDERDETERMINED", "BLOCKED_WITH_EXACT_REASON"],
    "patching_test": "exact models of two locally triggered patches with different last fold planes meeting at one vertex (T5213/T5214/T5220)",
}
dump("PR-CHR-83.json", chr83)

# ------------------------------------------------------------------ PR-U83 (T5182)
u83 = {
    "id": "PR-U83", "task": 5182,
    "finite_universe_rules": [
        "labels are p + Psi(u) with u in Lambda^2 C^5 (rho model, Session82Theta.ident Psi; exact rationals); every label is checked natively (purity, L_p cap L_y)",
        "line stars with 1..5 labels on one decomposable line, including the point at infinity, a harmonic quadruple and at least three non-harmonic quadruples, and a repeated-label degeneracy witness",
        "summand-sum stars: for every non-zero proper sum of the summands produced by sigma-summand-83 (derived, not listed), the star of weight decomposables spanning it (up to 9 neighbours)",
        "one-fold (P4-type) stars ell ^ x with 2..4 labels; plane stars (Lambda^2 of a 3-space); two-line stars (common point / skew); generic stars of 3 random decomposables (fixed seeds)",
        "the seven historical U82 models (LINE4, LINE2, EDGE1, PLANE4, TWOLINE_B0, TWOLINE_BNZ, GENERIC3) transported into rho coordinates through Psi^-1",
        "D-STRAT representatives: every S82 normal form (k = 1..3) whose span is certified to be spanned by decomposables (decomposable {-1,0,1}-combinations spanning U); others recorded as not certified with the reason",
        "degeneracy witnesses: a non-A1 edge (u not decomposable) and an equal-label pair"],
    "recorded_per_model": ["id", "certificate sha256", "HC compatible", "T_nat predicates (A1 per edge, N_DIST, X23a, X10)", "A3", "Sigma_SM (comparator, read after freeze)", "D-STRAT fingerprint", "tau data", "#neighbours", "vector span dim mod p", "vector span dim incl. p", "projective span dim", "parametrised family id"],
    "sigma_comparator": "decision procedure frozen here: Sigma(U) iff some Levi gl(M)+gl(N') (dim M = 2) stabilises U and U is a non-zero proper sum of its isotypic summands; exact negative test dim stab_gl5(U) < 13; exact positive test for torus-stable U over the 10 coordinate 2-planes; otherwise UNDECIDED (counted, never guessed). Cross-checked against the six S81 aligned Sigma spans.",
    "param_universe_rules": ["families: line stars (labels in P^1 modulo PGL2, cross-ratio moduli, coincidence/infinity loci), P4 stars (labels in P(L/ell)), plane stars, two-line stars, summand-sum stars (GL(M)xGL(N') orbits of label sets), generic stars",
                             "grammar semantics over a family must be given by a symbolic theorem (plane-incidence reduction) or the claim is BLOCKED_WITH_EXACT_REASON"],
    "gmin_raw": {"grammar": "PR-MINSEL-82 verbatim: G_min(3,1,3,2,12), atoms A1E, EQL, BNZ, NEQ3, NGE2, NGE1, TCOMP, ID", "signature_sha256_prefix": "f92c04a9", "use": "historical diagnostic only"},
    "gmin_r1_neutral": {"construction": "raw grammar with every atom whose semantics on the A1 domain is the common-annihilator relation (or presupposes it) quotiented into [SEL]; candidates audited: NEQ3 (dim N_e cap N_f = 3), TCOMP (transport compatibility); a formula is R1 iff it is equivalent to A3 under T_nat by a symbolic proof",
                        "freeze": "the quotient (removed atoms) is fixed by the alias audit theorem, before any irreducibility evaluation"},
    "non_triviality_certificate": "E = number of realised extensions; since every sentence is a function of the model's type tree Gamma, E <= 2^{#Gamma classes}; vacuous iff E = 2^{|U|}; weaker-replacement test exact over unions of Gamma classes",
    "endpoints": {"E_A": "line endpoint (A3 itself)", "E_Sigma": "Sigma_SM membership of the star span"},
}
dump("PR-U83.json", u83)

# ------------------------------------------------------------------ PR-GFAM-83 (T5182)
gfam = {
    "id": "PR-GFAM-83", "task": 5182,
    "atoms_typed": {"m": "multiplicity of independent complete chirality-correct W carriers (int >= 0)", "mbar": "multiplicity of mirror W* carriers", "d0_total": "total neutral multiplicity", "d0_extra": "d0_total minus the neutral components inside complete W carriers",
                    "complete": "every carrier is a complete W (bool)", "chiral": "no vector-like pair W+W* (bool)", "aligned": "the six sector multiplicity spaces are identified (bool)", "carrier": "multiplicities are independent field carriers, not module multiplicity (bool)",
                    "nu16": "Spin-Z4 anomaly 15(m - mbar) + d0_total mod 16 under the S82 charge convention", "witten": "SU(2) Witten anomaly parity", "pert": "perturbative anomaly vanishes (bool)"},
    "literals": ["x = y", "x <= y", "x = c", "x <= c", "x >= c", "x == r (mod q)", "x odd", "x prime", "bool atom"],
    "bounds": {"atoms_per_literal": 3, "logical_nodes": 8, "moduli": "q in {2, 4, 8, 16}", "constants": "c in {0, 1, 2, 16}: 0, 1 (unit), 2 (Witten parity), 16 (|Omega_5 Spin-Z4|, X.SPINZ4.P7 output); the comparator constant 3 is held out of the primitive vocabulary and appears only in listed comparator-test literals",
               "comparator_test_literals": ["m = 3", "m == 3 (mod 16)", "m >= 3", "m <= 3"]},
    "no_untyped_reuse": "dim N = 3 (geometric) is never an atom value for m",
    "weaker_candidates_required": ["m odd", "m >= 3", "m <= 3", "m prime", "m == 3 (mod 16)", "nu16 = 0", "witten = 0", "pert", "complete", "chiral", "aligned", "carrier", "Boolean combinations within the bounds"],
    "finite_universe": {"m": [0, 19], "mbar": [0, 2], "d0_total": [0, 35], "flags": ["complete", "chiral", "aligned", "carrier"], "justification": "covers m = 0..19 (beyond 16 for mod-16 aliases), d0 up to 35 >= 19+16; finite test domain only, never a classification of all integers"},
    "param_universe": "all non-negative integers (m, mbar, d0_total) with flags; claims by symbolic congruence reasoning only",
    "endpoint": "S6.count is the comparator 'm = 3 with complete chiral independent carriers'; S6.completeW and S6.align are separate endpoints",
    "remaining_premises_in_models": "every model satisfies HC, T_pre and Lambda_all minus [FAM] as encoded by the flags (X_TENSOR carrier, SPINZ4 congruence, D0 convention fixed per model)",
}
dump("PR-GFAM-83.json", gfam)

# ------------------------------------------------------------------ PR-LEDGER-83, PR-NUM-3, PR-SST-83 (T5183)
ledger = {
    "id": "PR-LEDGER-83", "task": 5183,
    "membership_rule": "Lambda_all = every EXT premise occurring in any sufficient package or antichain member of P7.STRUCT82.GATE (v17) or P7.STRUCT83.GATE (v18), plus premises of every route that is sufficient for the gate (CURIE, TAU_TRANSPORT, DESCENT, CLIFFOLD packages) and every S6 premise (SPINZ4, D0_EQ_M, F_ALIGN), and the Block C dictionary/history premises",
    "partition": "Lambda_all = [SEL] disjoint-union [FAM] disjoint-union Lambda_gen; [SEL] = R1 class of A3, [FAM] = R1 class of MULT_F_3; every other premise in Lambda_gen; nothing counted twice",
    "r1_standard": "p ~ q iff p and q are inter-derivable under HC + T_pre + (Lambda_all - {p, q}) on the declared universe, by a symbolic proof; a one-way entailment is NOT R1 (recorded as 'strictly stronger'); finite agreement is never promoted to R1",
    "necessity": {"containment": "NECESSARY[U] as defined in the prompt: every sufficient package contains a member of the R1 class", "entailment": "recorded separately: every sufficient package entails a member of the class"},
    "lambda_gen_verdicts": ["DERIVED_FROM_HC", "ELIMINABLE", "INDEPENDENT[U]", "BLOCKED_WITH_EXACT_REASON"],
    "provisional_vocabulary_v18": ["X.D_FOLD.P7 (dictionary premise, Block C)", "X.H_UNIQUE.P7 (unique-history premise, Block C)"],
    "erratum_rule": "if v18 antichains contain a premise absent from the preliminary ledger, issue a versioned ledger addendum and re-run the affected certificates",
}
dump("PR-LEDGER-83.json", ledger)
num3 = {
    "id": "PR-NUM-3", "task": 5183, "supersedes": "PR-NUM-2 (carried, with typed semantics)",
    "census_entries": ["dim N (colour 3-plane)", "intersection-dimension classes {5,3,1}", "projective rigidity on the label line (3 rigid, 4 cross-ratio)", "cascade integers (fold steps from the declared start dimension to 4)",
                       "tau-bundle indices", "theta-group invariants", "Euler characteristics", "Z4 / bordism integers"],
    "fields": ["definition", "canonicity", "value set", "source", "proof status", "carrier status", "counts independent complete chirality-correct W carriers"],
    "freeze_rule": "the census is hashed and frozen after T5264-T5268 and before any comparison with 3; the comparison runs in a separate later step; an integer equal to 3 without a carrier construction is NUMERICAL_COINCIDENCE",
    "neutral_convention": "d0 in nu = 15m + d0 (mod 16) is d0_total; d0_extra = d0_total - m for complete W carriers; the congruence d0_total == m (mod 16) has solutions d0_total = m + 16n, n >= 0",
}
dump("PR-NUM-3.json", num3)
sst = {
    "id": "PR-SST-83", "task": 5183,
    "form_a": "HC + T_pre + Lambda_gen + [FAM] |- S1..S11, only if native A3 from predating text through a canonical equivariant native dictionary (T5217)",
    "form_b": "HC + T_pre + Lambda_gen + [SEL] + [FAM] |- S1..S11, only if [SEL] and [FAM] are R1 classes with INDEPENDENT[U], NECESSARY[U] (containment) and IRREDUCIBLE[G,U] with non-triviality certificates, every Lambda_gen member has a verdict, and the S1..S11 chain is certified",
    "terminal_guard": "otherwise SST83_NOT_CLOSED_WITH_EXACT_REASON with the strongest proved conditional theorem and the failed certificate",
    "certificate_standard": ["sufficiency: gate v18 evaluation", "independence: certified models", "necessity: package audit with countermodels", "irreducibility: frozen grammar, non-triviality certificate, weaker-replacement test", "derivation chain: registered operation per step"],
    "non_claims": ["dynamics", "masses", "mixing", "measured values", "N-gates", "author adoption", "native status of unresolved residues"],
}
dump("PR-SST-83.json", sst)
gate = {
    "id": "PR-GATE-18", "task": 5184,
    "schema": "v18 = v17 + Session 83 nodes: theorem nodes (line-span, summands, tau ladder corrected, fold geometry, chirality parity), premise nodes X.D_FOLD.P7 and X.H_UNIQUE.P7 (adoption NONE), route node P7.L4.chr_route83 = all(D_FOLD, H_UNIQUE, fold-plane theorem, line-span theorem), selection chain P7.L4.selection_chain83 = any(v17 selection chain, chr_route83), STRUCT83 tier mirroring STRUCT82 with selection_chain83, ledger / universe / grammar / census / D-STRAT nodes",
    "matrix_columns": ["author", "all_extensions", "HC+T_pre+Lambda_gen", "+[SEL]", "+[SEL]+[FAM]", "+D_FOLD+H_UNIQUE+[FAM]"],
    "rows": "S1..S11 components of P7, P7 GATE, and P7.DSTRAT83 as its own row; P1/P8/P9 shown separately (no transfer without a proved map)",
    "one_status_per_cell": "each cell = status of the row's own node under the column's extension set; verified by an independent re-propagation",
}
dump("PR-GATE-18.json", gate)

# ------------------------------------------------------------------ author decisions (T5177)
ad = {"session": 83, "date": "2026-12-17", "carried": "AD-1..AD-39 unchanged (AD-34 MCDT endpoint, AD-35 pairing is not connection, AD-36 theta-methods with computational verification, AD-37 Spin-Z4 as premise, AD-38 S3 frozen, AD-39 adoption NOT YET)",
      "decisions": [
          {"id": "AD-40", "decision": "Make SST-83 the decisive endpoint, superseding S82 MCDT?", "default": "YES. Use a complete premise ledger; “over NTS” is retired; NTS is not native."},
          {"id": "AD-41", "decision": "Test cascade-history route using predating texts?", "default": "YES, with no new definitions. Fold-to-A0 map must come from predating text or an existing registered native builder. If absent, exact blocker or named conditional dictionary premise."},
          {"id": "AD-42", "decision": "Finish D-STRAT with Vinberg characteristics rather than adopt cited classification?", "default": "YES. Do not adopt X.CITED_GR_CLASS. Move full D-STRAT off the SM-selection critical path after line-span theorem."},
          {"id": "AD-43", "decision": "Freeze multiplicity-capable grammar for [FAM] irreducibility?", "default": "YES. Freeze bounds and atoms before evaluation."},
          {"id": "AD-44", "decision": "Replace U82 star universe by U83?", "default": "YES. Keep U82 results as historical; use finite and parametrised U83 universes."},
          {"id": "AD-45", "decision": "Adopt any premise?", "default": "NOT YET. Keep [SEL], [FAM] and all other classes unadopted. The S3 line stays frozen."}],
      "note": "These decisions do not prove or adopt any premise."}
(ROOT / "docs/audit/AUTHOR_DECISIONS_S83.json").write_text(json.dumps(ad, indent=2, ensure_ascii=False) + "\n")

# ------------------------------------------------------------------ preregistration ledger
regs = ["PR-CHR-83.json", "PR-U83.json", "PR-GFAM-83.json", "PR-LEDGER-83.json", "PR-NUM-3.json", "PR-SST-83.json", "PR-GATE-18.json", "PREFLIGHT_S83.json"]
led = {"session": 83, "allocation": "T5171-T5340", "n_tasks": len(tasks), "n_star": sum(t["star"] for t in tasks),
       "prompt": {"path": str(PROMPT.relative_to(ROOT)), "sha256": sha(PROMPT)},
       "author_decisions": {"path": "docs/audit/AUTHOR_DECISIONS_S83.json", "sha256": sha(ROOT / "docs/audit/AUTHOR_DECISIONS_S83.json")},
       "registers": {r: sha(EV / r) for r in regs},
       "tasks": [{"id": t["id"], "block": blk(t["id"]), "star": t["star"], "title": t["title"]} for t in tasks],
       "dag_edges": sorted([list(e) for e in E]), "execution_order": order,
       "rule": "this ledger and the registers are immutable after the S83-PREREG commit; corrections are versioned errata"}
(ROOT / "docs/audit/TASK5171_PLUS_PREREGISTRATION_LEDGER.json").write_text(json.dumps(led, indent=2, ensure_ascii=False) + "\n")
print("prereg ok:", len(tasks), "tasks,", led["n_star"], "starred,", len(E), "DAG edges")
