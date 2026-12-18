#!/usr/bin/env python3
"""Session 84 preregistration writer (T5341-T5355). Administrative only: parses the verbatim prompt for the 170 task titles and stars, writes the
author-decision file AUTHOR_DECISIONS_S84.json, the frozen registers PR-I84, PR-A84, PR-B84, PR-CAR-84, PR-C84, PR-NUM-4, PR-SST-84, PR-GATE-19, the
preflight snapshot, the task ledger with the dependency DAG, and their hashes. It computes no mathematics and reads no Session 84 result."""
import hashlib, json, re, subprocess
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
PR = ROOT / "docs/audit/evidence/session84/preregistration"; PR.mkdir(parents=True, exist_ok=True)
PROMPT = ROOT / "docs/prompts/SESSION84_PROMPT_T5341-T5510.md"
def sha(p): return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
def dump(name, obj): p = PR / name; p.write_text(json.dumps(obj, indent=1, ensure_ascii=False) + "\n", encoding="utf-8"); return p

# ------------------------------------------------------------------ AD-46..AD-51 (verbatim from prompt section 2)
text = PROMPT.read_text(encoding="utf-8")
ad = {}
for m in re.finditer(r"^\| \*\*(AD-\d+)\*\* \| (.*?) \| (.*?) \|\s*$", text, re.M): ad[m.group(1)] = (m.group(2).strip(), m.group(3).strip())
assert sorted(ad) == ["AD-46", "AD-47", "AD-48", "AD-49", "AD-50", "AD-51"], sorted(ad)
decisions = []
for k in sorted(ad, key=lambda s: int(s[3:])):
    q, d = ad[k]; rec = {"id": k, "question": q, "decision_verbatim": d, "locked": True}
    if k in ("AD-47", "AD-51"): rec["adopted"] = False
    if k == "AD-48": rec["scope"] = "investigation of algebraic extremal principles only; no action functional authorised"
    if k == "AD-49": rec["scope"] = "representation content, algebraic carriers, deformation complexes, discrete connections/holonomy; Lorentz, spin-statistics, dynamics BLOCKED unless native"
    if k == "AD-50": rec["adopted"] = False; rec["scope"] = "investigate only; chosen grading/frame/projection never adopted"
    decisions.append(rec)
adf = ROOT / "docs/audit/AUTHOR_DECISIONS_S84.json"
adf.write_text(json.dumps({"session": 84, "date": "2026-12-18", "source": "docs/prompts/SESSION84_PROMPT_T5341-T5510.md section 2 (author-approved, locked)",
    "carried": "AD-1..AD-45 unchanged; AD-41 strict and AD-45 NOT YET remain in force; S3 frozen (AD-38)", "decisions": decisions,
    "note": "These decisions authorise investigation and classification only. No target-shaped premise is adopted; no N-gate moves."}, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")

# ------------------------------------------------------------------ PR-I84: construction grammar and frozen finite universes
I84 = {"register": "PR-I84", "task": "T5351",
 "grammar": {"description": "I84 = registered P7 builder chain (CCDRFinitePath operations up to *-83, 4340 ops) plus the native constructions 1-10 of prompt section 3.1. Closure operations: exact linear algebra over Q and Q(i) (span, intersection, kernel, quotient, tensor, wedge), restriction of a registered group action to an invariant subspace, Lie bracket of registered matrices, root-lattice arithmetic. Anything else entering a stream is a new premise and is classified (G1-G6).",
   "items": {"1": "pure-spinor geometry of OG+(5,10): pure spinors of S+ (Session 80 weight builder, Session 81 annihilators L(y)), lines (dim L cap L' = 3), maximal linear subspaces",
             "2": "Pluecker/Grassmannian incidence of annihilators N_uv and star spans: labels y = s p + Psi(u), u in Lambda^2 C^5 (Session 82 Psi), Pluecker quadrics u ^ u = 0",
             "3": "simplicial incidence / Cech data on finite labelled complexes (clique complex of the A1-adjacency graph)",
             "4": "GL5, SL5, Spin(10,C) actions (Session 82 rho model; Session 81 Clifford maps); Hilbert-Mumford one-parameter subgroups of the diagonal torus and its Weyl conjugates; Kempf-Ness rate for the DECLARED compact form (input, rule 5)",
             "5": "deformation complex of A1-labelled stars (section A-DEF): C0 = gl5 + C^n, C1 = (C + Lambda^2 C^5)^n, C2 = (Lambda^4 C^5)^n",
             "6": "canonical unipotent transporters exp(u), y = p + Psi(u), u in Lambda^2 L_p (acting on S+ = Lambda^even by wedge with u)",
             "7": "Clifford multiplication and pairings S+ x S+ -> V, S+ x V -> S- (Session 81 maps M, N)",
             "8": "D5/E6/E7/E8 root data from the Session 83 reflection closure (roots(k), k = 1..4) and the Chevalley bracket N_{a,b} = eps(a,b) of a bimultiplicative sign cocycle (Frenkel-Kac)",
             "9": "Jordan/Peirce structures only if built from 1-8 (the D5 3-grading Jordan pair of alternating 5x5 matrices)",
             "10": "reduction filtrations/flags built from the predating cascade text only"},
   "full_grammar_claims": "Only results with a general mathematical proof (stated in the stream documents) may be labelled over I84; computer results are labelled with the exact universe id below."},
 "finite_universes": {
   "U83": "Session 83 universe reused by hash: 86 star models (84 T_nat), labels over Q(i), definitions in Session83Universe.models()",
   "U84-PAIRS": "all ordered label pairs of the 84 T_nat models of U83 (Pluecker encoding test)",
   "U84-PLANES-F2": "all 155 two-dimensional subspaces of F_2^5 and all 2-subsets/3-subsets of them (pairwise-meeting lemma, exhaustive)",
   "U84-STRATA": "D-STRAT representatives: k = 1 (2 NF), 2 (5 NF), 3 (17 NF), 4 (38 NF) of Session 82 (pool tuples), the six Levi summand sums k = 1,3,4,6,7,9 of Session 83, the U83 star spans; k = 5: the pool search tuples of Session 82 mode 15 if present, else BLOCKED; k = 7 computed directly (no duality reduction assumed)",
   "U84-DEF": "deformation complexes of the 84 T_nat models of U83 (n <= 7 labels per star)",
   "U84-CAR": "carrier candidates frozen in PR-CAR-84",
   "U84-FER": "field-level algebraic universe: C0(K; S+) for K the clique complexes of the U83 T_nat stars with the centre (vertices <= 8)",
   "U84-GAU": "finite complexes for holonomy: the U83 T_nat stars (centre p plus labels, edges = A1 adjacencies) and the closed loops of their clique complexes (triangles)",
   "U84-ROOTS": "root systems of roots(k), k = 1..4 (D5, E6, E7, E8); Jacobi check over all unordered triples of basis elements"},
 "bounds": {"field": "Q, Q(i); F_p with p = 2^31 - 1 only for screening, never as certificate", "max_labels_per_star": 7, "max_vertices": 8, "sl2_screen_prime": 2147483647}}

# ------------------------------------------------------------------ PR-A84: selection conventions frozen before evaluation
A84 = {"register": "PR-A84", "task": "T5352",
 "incidence_conditions": ["T_nat (A1 with the centre + N_DIST)", "CLIQUE (pairwise A1 adjacency of all labels incl. centre)", "TRI (N_uv = N_vw = N_wu on every 2-simplex of the clique complex)",
                          "CECH-PATCH (N locally constant on every patch: maximal cliques through the centre)", "N-CONST (all non-degenerate N_{p y_i} equal = A3)", "LINE (rank{p, y_i} = 2)"],
 "git": {"group_primary": "SL5 acting on Lambda^2 C^5 (rho model); stars as points [Lambda^k U] of P(Lambda^k(Lambda^2 C^5)) (Pluecker embedding of Gr(k, Lambda^2 C^5))",
         "linearisation": "O(1) of the Pluecker embedding (degree-1 rational character: trivial character of SL5)", "quotient": "affine cone, nullcone = HM-unstable",
         "compact_form": "SU(5) (declared input, rule 5)", "cocharacter_norm": "||lambda||^2 = sum_i w_i^2 for lambda = diag(t^w_1..t^w_5), sum w_i = 0 (trace form of sl5 restricted to the diagonal; Killing form / 10)",
         "central_cocharacter": "excluded (SL5); GL5 central direction acts by a scalar on every point and is not used",
         "hm_weight": "mu(x, lambda) = min { <chi, lambda> : chi in wt-support of x }, x unstable iff mu > 0 for some lambda (sign: weights of the support positive)",
         "kn_rate": "M(x) = sup over g in SL5 and lambda of mu(g x, lambda)/||lambda||; for the diagonal torus T, m_T(x) = distance from 0 to conv(wt-support(x)) (exact squared value in Q)",
         "rate_readings": {"RAW": "M(x) as defined (Pluecker degree not normalised)", "DEG": "M(x)/k for x in P(Lambda^k(Lambda^2 C^5)) (degree-normalised)"},
         "exactness": "m_T(x) exact; m_T(x) = M(x) certified when the projective stabiliser torus of x has centraliser T (Kempf: some optimal lambda centralises any torus fixing x); otherwise m_T is a lower bound only",
         "upper_bound": "M(x) <= max over k-subsets I of the 10 weights of ||sum_I chi||_tracefree (support of any g x has its Pluecker weights among these sums)",
         "secondary_groups": {"SPIN10": "Spin(10,C) on P(S+) and on Gr(j, S+) for star spans incl. the centre; weights (+-1/2)^5 even; norm sum of squares of the D5 coordinates", "LINE_STAB": "Levi GL(M) x GL(N) of the line stabiliser (torus as above)"},
         "cross_group_comparison": "forbidden without matched conventions"},
 "extremal_principles": {"E1_deepest_RAW": "select the stratum with maximal RAW rate", "E2_deepest_DEG": "select the stratum with maximal DEG rate", "E3_closed_orbit": "select closed orbits in the cone (polystable)",
         "E4_max_stabiliser": "select maximal dim stab_sl5(U) per dimension k", "E5_min_rank": "select minimal dim span (k)", "E6_rigidity": "select H^1 = 0 configurations", "E7_min_H1": "select minimal dim H^1 per number of labels"},
 "selection_protocol": "for each principle the selected stratum/configuration is computed and written to the selections table BEFORE the A3 / Sigma columns are joined (Session84Selection.extremal84 mode 0 computes selections without reading A3; mode 1 joins A3/Sigma)",
 "strata": "U84-STRATA of PR-I84 (k = 7 computed directly)",
 "deformation_complex": {"labels": "y_i = s_i p + Psi(u_i)", "equations": "u_i ^ u_i = 0 (A1 with the centre)", "C0": "Lie(P_p) + C^n, Lie(P_p) = gl5 + Lambda^2 C^5* (35-dim Lie stabiliser of the line [p] in so(10); gl5 acts on S+ = Lambda^even C^5 (x) det^-1/2: on s by -tr/2, on u by rho - tr/2; xi in Lambda^2 C^5* acts by contraction u -> <xi, u> p) + C^n (label scalings)",
         "C1": "(C + Lambda^2 C^5)^n", "C2": "(Lambda^4 C^5)^n", "d0": "(X, xi, c) -> (c_i s_i - tr(X)/2 s_i + <xi, u_i>, rho(X) u_i - tr(X)/2 u_i + c_i u_i)", "d1": "(ds_i, du_i) -> 2 u_i ^ du_i",
         "obstruction": "H^2 = coker d1 is reported; an obstruction is claimed only through the Kuranishi map (here: smoothness of the decomposable cone off 0)"},
 "spinor_model": "Lambda^even C^5 model of S+ (p = 1, W = C^5, L_p = W*; gamma(w + xi) = w ^ + iota_xi); cross-validated against the native annihilators on every U84-PAIRS label pair before use",
 "jordan": "Jordan pair V+ = V- = Alt(5) with Q_x y = x y x (matrix product), {x y z} = x y z + z y x; idempotents (e, f): Q_e f = e, Q_f e = f; Peirce spaces by D(e, f) = {e f .} eigenvalues 2, 1, 0",
 "functional_search": "predating texts CCDR_v7_10_EN.docx (blob 6ed06504), Synthesis_v3_9_EN.docx (blob 9ac4bba1): every paragraph matching saturat|chi_k|order parameter|functional|occupancy|isoperimetric is listed; a functional counts only if it is defined on star configurations of P7"}

# ------------------------------------------------------------------ PR-B84, PR-CAR-84, PR-C84, PR-NUM-4
B84 = {"register": "PR-B84", "task": "T5353",
 "theta_candidates": {"E7_k3": "Z-grading of roots(3) by d (grade = (sum a)/2); candidate g0 = gl5 + sl3, g1 = Lambda^2 C^5 (x) C^3; to verify: all graded pieces, sum 133, degree rule via the native bracket, g0 at Lie-algebra level",
                      "E8_k4": "Z-grading of roots(4); g1 = Lambda^2 C^5 (x) C^4", "E8_Z5": "Z/5 grading for k = 5 (g1 = Lambda^2 C^5 (x) C^5) obtained from a grading element in the E8 lattice: derived first, else BLOCKED"},
 "e8_subalgebra": "A2 x E6 from removing the mark-3 node of the extended E8 diagram of roots(4); all Borel-de Siebenthal options enumerated (prime marks)",
 "k3_orbits": "17 NF of Session 82 (Session82Theta.NF[3]) + 5 (k=2) + 2 (k=1)",
 "rules": ["E8-adjoint branching is never a fermion carrier (rule 15)", "a frame factor sl_k is family only under rule 14", "normal-space decomposition and SM labels are outputs, not inputs"],
 "theta_characteristics": {"method": "Vinberg characteristics: candidate h = W0-dominant elements of W.h_O over the characteristics h_O of the nilpotent G-orbits (Dynkin labels in {0,1,2}, each tested); W0-classes of W.h_O by reflection graph search with W0-re-dominantisation",
   "filters_rigorous": "bigraded sl2 condition: on every diagonal 2i - j = c the dimensions D(i, j) are symmetric (j <-> -j) and unimodal",
   "positive_certificate": "explicit integer e in g1(h,2) and exact rational f in g_-1(h,-2) with [e, f] = h (Q arithmetic)",
   "negative_screen": "up to 4 pseudo-random e over F_p (p = 2^31 - 1, seeds 841..844); a candidate passing the rigorous filter but failing all screens is AMBIGUOUS and counted, never silently dropped",
   "k5": "Z/5 grading from the mark-5 node of the extended E8 diagram of roots(4) (Kac coordinates), derived before any orbit computation; Cartan subspace dimension at a pseudo-random point over F_p is NUMERICAL"},
 "g_double_prime": "l_M = gl(M) + gl(N) (M = span(e0, e1), N = span(e2, e3, e4)), the Levi of the stabiliser of the A3 line [e01] in gl5, acting on S+ = Lambda^even C^5 (x) det^-1/2 (derived, Session 83 summands)"}
CAR = {"register": "PR-CAR-84", "task": "T5353", "candidates": [
  {"id": "CAR-1", "name": "Hom_so10(S+, S+)", "kind": "Hom space"}, {"id": "CAR-2", "name": "Hom_so10(S+, S+ (x) V)", "kind": "Hom space"},
  {"id": "CAR-3", "name": "Hom_so10(S+, Lambda^2 V (x) S+)", "kind": "Hom space"},
  {"id": "CAR-4", "name": "H^0(Gr(2,5), O(1)) (Borel-Weil)", "kind": "bundle cohomology"}, {"id": "CAR-5", "name": "H^0(OG+(5,10), O(1)) = S+*", "kind": "bundle cohomology"},
  {"id": "CAR-6", "name": "ker of the transporter difference operator on C0(K; S+) for the U83 T_nat stars", "kind": "Dirac-type kernel"},
  {"id": "CAR-7", "name": "theta multiplicity space of Lambda^2 C^5 (x) C^3 (k = 3)", "kind": "theta multiplicity"},
  {"id": "CAR-8", "name": "E8 g1 = (3,27) under A2 x E6", "kind": "theta multiplicity (real adjoint)"},
  {"id": "CAR-9", "name": "Peirce summands V2 + V1 + V0 of a primitive tripotent", "kind": "Jordan"}],
 "criterion": "a carrier for m families = native multiplicity space of dimension m of independent, complete, same-chirality S+ copies with native so(10) action"}
C84 = {"register": "PR-C84", "task": "T5353", "U_fer": "U84-FER", "U_bos": "normal quotients N_e = W / T_e C at the labels of the U83 T_nat stars (W = S+, C = pure-spinor cone)",
 "U_gau": "U84-GAU", "yukawa_comparison": "S79/S82 Hom dimensions 8/9 (comparison only)", "comparison_labels_only": ["(1,2)_-3 + (3bar,1)_2", "(16.16.10)"],
 "acting_group_on_N_e": "derived: the stabiliser of the point [p] in so(10) acting on T_p(cone) and S+/T_p; Levi gl5",
 "transporters": "for an A1 edge (x, y) with fixed opposite pure spinor q (the native weight vector of weight -w_i0; chart Lambda^even with p = 1): g_xy = exp(omega_y - omega_x), omega = u / s the big-cell coordinate; labels with s = 0 lie outside the chart and are reported, not transported; the class of g_xy modulo Stab(x) cap U_y is computed separately"}
NUM4 = {"register": "PR-NUM-4", "task": "T5410", "frozen_before_comparison": True,
 "entries": ["dim N (A1 edge)", "projective rigidity of PGL2", "number of Peirce summands of a primitive tripotent", "dim V0 (Peirce-0) = dim Lambda^2 N", "frame dimension k of the k = 3 theta module",
             "dim of the A2 fundamental in E8 > A2 x E6", "number of E6 27-copies in E8 g1", "dim H^0(OG+, O(1))", "dim H^0(Gr(2,5), O(1))", "number of chirality classes of S+ under l_M (types)",
             "dim of the Cartan subspace of the k = 5 theta group (if computed)", "cascade integer N - 4 (R6: N not native)", "number of nontrivial sl2 eigenvalue strings", "order of the volume element"],
 "carrier_test": "an entry equal to 3 is a family source only with a native multiplicity space of 3 complete same-chirality S+ copies (PR-CAR-84 criterion)"}
SST = {"register": "PR-SST-84", "task": "T5354", "residues": ["[SEL]", "[FAM]", "SEL_B", "X_TENSOR/D0_EQ_M", "F_ALIGN", "X_GAUGE", "X22", "X23b", "X_TENSOR_SECT"],
 "labels": ["DERIVED_OVER[I84]", "CONDITIONAL_ON_PRINCIPLE[P]", "NO_GO_SCOPED[U]", "BLOCKED_WITH_EXACT_REASON", "INDEPENDENT[U]", "ENTAILMENT_NECESSARY[U]", "FLAG_LEVEL"],
 "entailment_necessity": "for every sufficient package P of the frozen package universe S (the v18 gate antichain, 60 members, reused by hash) there is an individual member c_P of the class C with HC + T_pre + Lambda_gen^- + P |= c_P; the mapping P -> c_P is stored; entailment of a disjunction alone is insufficient",
 "count": "two-level: grouped classes and individual atoms; compared with S83 (2 classes + 12 BLOCKED Lambda_gen members)",
 "non_claims": ["physical compactification mechanism and transition multiplicity n", "spacetime dynamics", "Lorentz structure", "physical spin-statistics", "masses/couplings/values", "N-gates (0/54)", "adoption (AD-51 NOT YET)"]}
GATE = {"register": "PR-GATE-19", "task": "T5354", "base": "typed graph v18 (Session83TypedGraph) rebuilt fresh, every pre-84 node unchanged",
 "new_nodes": "I84 grammar node, bounded-universe nodes, stream constructions, residue atoms/classes, R84, SST-84, STRUCT84 tier",
 "columns": ["author", "all_extensions", "lambda_gen_minus", "plus_sel", "plus_fam", "plus_sel_fam", "I84", "I84_plus_R84"],
 "rules": ["one status per cell", "FLAG_LEVEL tag on flag-level verdicts", "explicit scope tag on every NO_GO", "formal HC premises distinguished from derived physical claims", "no Session 84 node feeds an N-gate"]}

for nm, ob in [("PR-I84.json", I84), ("PR-A84.json", A84), ("PR-B84.json", B84), ("PR-CAR-84.json", CAR), ("PR-C84.json", C84), ("PR-NUM-4.json", NUM4), ("PR-SST-84.json", SST), ("PR-GATE-19.json", GATE)]: dump(nm, ob)

# ------------------------------------------------------------------ preflight snapshot (T5341-T5344)
pre = {"task": "T5341-T5344", "public_head": git("rev-parse", "gh/ccdr-derivation-audit"), "public_parents": git("log", "-1", "--format=%P", "gh/ccdr-derivation-audit"),
 "public_tree": git("rev-parse", "gh/ccdr-derivation-audit^{tree}"), "bundle_tip": git("rev-parse", "b7a4d694"), "bundle_tip_tree": git("rev-parse", "b7a4d694^{tree}"),
 "bundle_refs": {r: git("rev-parse", h) for r, h in [("session83", "b7a4d694"), ("S83-BUNDLE", "174c98e3"), ("S83-VERIFY", "0f0ffe07"), ("S83-RESULTS", "28e8d43f"), ("S83-PREREG", "11774ac3"), ("session82", "57d5a306"), ("session81", "05d0594e"), ("session80", "49e9db4e")]},
 "diff_public_vs_bundle": git("diff", "--shortstat", "gh/ccdr-derivation-audit", "b7a4d694"), "diff_summary_nonmode": [l for l in git("diff", "--summary", "gh/ccdr-derivation-audit", "b7a4d694").splitlines() if "mode change" not in l],
 "mode_changes": sum(1 for l in git("diff", "--summary", "gh/ccdr-derivation-audit", "b7a4d694").splitlines() if "mode change" in l),
 "java": "Temurin 17.0.21.1 (/tmp/ccdr-java-toolchain/jdk)", "maven": "Apache Maven 3.9.11 (offline repository)", "ops_before": 4340, "graph_before": "v18 1542 nodes / 3502 edges / 96 EXT / 0 violations", "task_pointer": "T5341",
 "s83_sources": {p: sha(ROOT / p) for p in ["SESSION83_REPORT_T5171_PLUS.md", "SESSION83_HANDOFF.md", "docs/audit/SST83_STRUCTURAL_SM_THEOREM.md", "docs/audit/LINE_SPAN_AND_SUMMANDS_S83.md", "docs/audit/CASCADE_HISTORY_ROUTE_S83.md",
     "docs/audit/PREMISE_LEDGER_S83.md", "docs/audit/FAMILY_ENDGAME_S83.md", "docs/audit/DSTRAT_CHARACTERISTICS_S83.md", "docs/audit/ERRATA_S82_IN_S83.md", "docs/audit/TASK5171_PLUS_PREMISE_LEDGER.json", "docs/audit/TASK5171_PLUS_UNIVERSES.json",
     "docs/audit/TASK5171_PLUS_FAMILY_CENSUS.json", "docs/audit/TASK5171_PLUS_DSTRAT.json", "docs/audit/TASK5171_PLUS_TYPED_GRAPH.json", "docs/audit/TASK5171_PLUS_STRUCT83_MATRIX.json", "docs/audit/TASK5171_PLUS_VERIFICATION_SUMMARY.json",
     "docs/audit/TASK5171_PLUS_PREREGISTRATION_LEDGER.json", "docs/audit/PREDATING_QUOTES_S83.json", "tools/session83/check_independent83.py", "tools/session83/verify_session83.py"]},
 "predating_blobs": {"CCDR_v7_10_EN.docx": git("rev-parse", "HEAD:CCDR_v7_10_EN.docx"), "Synthesis_v3_9_EN.docx": git("rev-parse", "HEAD:Synthesis_v3_9_EN.docx")},
 "prompt_status": "author-supplied draft; committed verbatim in S84-PREREG at docs/prompts/SESSION84_PROMPT_T5341-T5510.md"}
dump("PREFLIGHT_S84.json", pre)

# ------------------------------------------------------------------ task ledger + DAG
tasks = []
for m in re.finditer(r"^- \*\*T(\d{4}) — (★ )?(.*?)\*\*", text, re.M):
    tid = int(m.group(1)); title = m.group(3).strip().rstrip("."); tasks.append({"id": tid, "star": bool(m.group(2)), "title": title})
blocks = [("A", 5341, 5355), ("B", 5356, 5380), ("C", 5381, 5395), ("D", 5396, 5425), ("E", 5426, 5455), ("F", 5456, 5475), ("G", 5476, 5495), ("H", 5496, 5510)]
for t in tasks: t["block"] = next(b for b, a, z in blocks if a <= t["id"] <= z)
assert [t["id"] for t in tasks] == list(range(5341, 5511)) and sum(t["star"] for t in tasks) == 44
E = set()
for i in range(5341, 5355): E.add((i, i + 1))
for t in range(5356, 5511): E.add((5355, t))
for t in (5400, 5406, 5457, 5458, 5459, 5466, 5396): E.add((5456, t))
for t in (5357, 5358, 5359, 5360): E.add((5356, t))
for s in (5361, 5362, 5363): E.add((s, 5365))
for t in (5382, 5383): E.add((5381, t))
for t in list(range(5356, 5384)): E.add((t, 5384))
for t in (5404, 5410): E.add((5353, t))
for t in (5432, 5433): E.add((5431, t))
E.add((5429, 5430)); E.add((5457, 5396)); E.add((5457, 5397))
for t in (5384, 5413, 5414, 5415, 5435): E.add((t, 5476))
for a, b in [(5476, 5477), (5477, 5478), (5478, 5479), (5479, 5480), (5480, 5481)]: E.add((a, b))
for t in range(5476, 5496): E.add((t, 5496))
for t in range(5496, 5510): E.add((t, 5510))
for b, a, z in blocks[1:7]:
    for t in range(a, z): E.add((t, z))   # block summary after its tasks
E = sorted(e for e in E if e[0] != e[1])
# acyclicity (Kahn)
import collections
ind = collections.Counter(b for a, b in E); adj = collections.defaultdict(list)
for a, b in E: adj[a].append(b)
q = [t for t in range(5341, 5511) if ind[t] == 0]; order = []
while q:
    x = q.pop(0); order.append(x)
    for y in adj[x]:
        ind[y] -= 1
        if ind[y] == 0: q.append(y)
assert len(order) == 170, "DAG has a cycle"
led = {"session": 84, "allocation": "T5341-T5510", "n_tasks": 170, "n_star": 44, "prompt": {"path": str(PROMPT.relative_to(ROOT)), "sha256": sha(PROMPT)},
 "author_decisions": {"path": "docs/audit/AUTHOR_DECISIONS_S84.json", "sha256": sha(adf)},
 "registers": {p.name: sha(p) for p in sorted(PR.glob("*.json"))}, "tasks": tasks, "dag_edges": E, "execution_order": order,
 "rule": "every result commit must have S84-PREREG as an ancestor; extremal selections are written before the A3/Sigma columns; census and candidate lists frozen before comparison"}
(ROOT / "docs/audit/TASK5341_PLUS_PREREGISTRATION_LEDGER.json").write_text(json.dumps(led, indent=1, ensure_ascii=False) + "\n", encoding="utf-8")
print("tasks", len(tasks), "stars", sum(t["star"] for t in tasks), "edges", len(E), "registers", len(led["registers"]))
