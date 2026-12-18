#!/usr/bin/env python3
"""Session 86 preregistration writer (T5681-T5695). Administrative only: parses the verbatim prompt for the 170 task titles and stars and the
locked author decisions AD-58..AD-64, writes AUTHOR_DECISIONS_S86.json, the frozen registers PR-I86, PR-CL86 (constructor grammar G86, residues,
budget), PR-SEL86 (NPU theorem routes, exact FSB statement, U86-CX), PR-FAM86 (AD-62 bundle list and weight bound), PR-GAU86 (building, projection,
fibre-lift tests), PR-DS86 (D-STRAT algorithms), PR-PMT86 (candidate pool U_PM86, chain semantics, certificate protocol, flow schema, comparator
isolation), PR-GATE-21, the preflight snapshot, the task ledger and the DAG. It computes no mathematics and reads no Session 86 result (none exists)."""
import collections, hashlib, json, re, subprocess
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
PR = ROOT / "docs/audit/evidence/session86/preregistration"; PR.mkdir(parents=True, exist_ok=True)
PROMPT = ROOT / "docs/prompts/SESSION86_PROMPT_T5681-T5850.md"
AUD = ROOT / "docs/audit"
def sha(p): return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
def dump(name, obj, where=PR): p = where / name; p.write_text(json.dumps(obj, indent=1, ensure_ascii=False) + "\n", encoding="utf-8"); return p
text = PROMPT.read_text(encoding="utf-8")

# ------------------------------------------------------------------ T5690: AD-58..AD-64 verbatim (prompt section 2, ANSWERED_LOCKED)
ad = {m.group(1): (m.group(2).strip(), m.group(3).strip()) for m in re.finditer(r"^\| (AD-\d+) \| \*\*(.*?)\*\* \| (.*?) \|\s*$", text, re.M)}
assert sorted(ad, key=lambda s: int(s[3:])) == ["AD-%d" % i for i in range(58, 65)], sorted(ad)
decisions = []
for k in sorted(ad, key=lambda s: int(s[3:])):
    ans, cons = ad[k]
    decisions.append({"id": k, "locked_answer_verbatim": ans, "binding_consequences_verbatim": cons, "locked": True, "answer": "NOT YET" if k == "AD-64" else "YES", "adopts_premise": False})
(AUD / "AUTHOR_DECISIONS_S86.json").write_text(json.dumps({"session": 86, "date": "2026-12-18", "status": "ANSWERED_LOCKED",
    "source": "docs/prompts/SESSION86_PROMPT_T5681-T5850.md section 2 (author-supplied answers, locked)",
    "carried": "AD-1..AD-57 carried; AD-41 strict; AD-47 NOT YET; AD-51 NOT YET; AD-52..AD-57 as locked in Session 85; S3 frozen (AD-38); HC unchanged (AD-54). The S85-internal AD-58..61 labels are void.",
    "decisions": decisions, "note": "No AD decision adopts a physical compactification mechanism, a family premise, a gauge premise, NPU, FSB, P_KN_DEG, D_FOLD, H_UNIQUE or ISO_CARRIER. Next AD number: AD-65."},
    indent=2, ensure_ascii=False) + "\n", encoding="utf-8")

# ------------------------------------------------------------------ PR-I86 (T5691)
PRI85 = ROOT / "docs/audit/evidence/session85/preregistration/PR-I85.json"
I86 = {"register": "PR-I86", "task": "T5691", "base": "I85 (PR-I85, Session 85) by hash; every native/external tag of I85 preserved", "pr_i85_sha256": sha(PRI85),
 "additions": {
  "23": {"name": "NPU predicate on stars and complexes", "tag": "NATIVE_PREDICATE (not a selector premise)", "definition": "PR-SEL86.npu"},
  "24": {"name": "spherical building of the native vertex parabolics", "tag": "NATIVE_COMBINATORIAL (AD-61) only as generated from P_x and A1 incidence", "definition": "PR-GAU86.building"},
  "25": {"name": "OG+(5,10) and the AD-62 bundles", "tag": "base NATIVE since PR-I85 (points = pure-spinor labels); bundle list NATIVE by AD-62 only within the PR-FAM86 bound", "definition": "PR-FAM86"},
  "26": {"name": "typed constructor grammar G86 and its depth-3 closure", "tag": "REGISTERED, FROZEN in PR-CL86 before enumeration"},
  "27": {"name": "end-to-end flow schema", "tag": "TYPED SCHEMA ONLY (PR-PMT86.flow_schema); contains no expected SM value"},
  "28": {"name": "Lean toolchain / checker", "tag": "CHECKER ONLY (AD-55); install attempted via cos-install manual; otherwise checker-ready sources in formal/session86/"}},
 "stream_t_inventory_correction": {"native": ["chi_k", "U_a", "omega_a", "M_ab", "I_k", "stated G_k matching (G_5 ~ G_4/k_RS)", "fold address (n_k^fold, eps_k)"],
   "not_native_readings": ["U_hat_ab (covariant completion)", "F_k", "J_k", "rank-n projection", "post-fold update rules U-RESTRICT / U-RECOMPUTE / U-ISO-RELAX"],
   "excluded": "no full occupancy tensor U_ab (the source defines none); no action functional", "rule": "rule 30 (AD-52 binding)"},
 "moment_map_correction": {"rule": "the moment-map constructor needs a positive Hermitian form; H-STD and H-DIAG12345 are EXTERNAL frozen inputs (PR-I85); moment-map constructions live in the separately tagged conditional extension I86|H and are not counted in I86^{<=3}",
   "external_forms": ["H-STD", "H-DIAG12345", "H-SPIN"]},
 "og_plus_boundary": {"native_base": "OG+(5,10) = Spin(10)/P5 (already native in PR-I85)", "native_bundles_AD62": "exactly the PR-FAM86 list", "external": "every other twist, highest weight, flag space, compact form, tangential structure (rule 31)"}}

# ------------------------------------------------------------------ PR-FAM86 (T5693): AD-62 bundle list and bound
def dominant_a():
    out = []
    for p in range(5, -1, -1):
        for n in range(0, 6 - p):
            z = 5 - p - n; out.append([1] * p + [0] * z + [-1] * n)
    out.sort(reverse=True); return out
A = dominant_a(); assert len(A) == 21
BUNDLES = [{"index": i * 9 + (m + 4), "a": a, "m": m} for i, a in enumerate(A) for m in range(-4, 5)]
FAM = {"register": "PR-FAM86", "task": "T5693",
 "base": "OG+(5,10) = Spin(10)/P5, P5 = stabiliser of the native pure-spinor label (Levi GL5); D5 in epsilon coordinates, positive roots e_i -/+ e_j (i < j), rho = (4,3,2,1,0), W(D5) = signed permutations with an even number of sign changes (1920)",
 "levi_convention": "Levi weight a (a1 >= ... >= a5) of the irreducible GL5-module; U* <-> (1,0,0,0,0), U <-> (0,0,0,0,-1), Lambda^k U* <-> (1^k,0^(5-k)), Lambda^k U <-> (0^(5-k),(-1)^k); spinor line O(1) <-> (1/2,...,1/2); E(a, m) has D5 weight lambda = a + (m/2)(1,1,1,1,1)",
 "native_list_AD62": "E(a, m) with a in {-1,0,1}^5 dominant (21 Levi weights: tautological U, its exterior powers and duals and the other label-stabiliser-induced modules of the bound) and spinor twist m in {-4..4} (|m| <= 4; K^(1/2) = O(-4) included)",
 "bound": {"levi_entries": [-1, 0, 1], "twist_range": [-4, 4]}, "tuples": len(BUNDLES), "bundles": BUNDLES,
 "canonical_isomorphism": "E(a, m) = E(a', m') iff lambda(a, m) = lambda(a', m') (Lambda^5 U* = O(2)); the census is reported on distinct lambda with all tuple labels kept",
 "bwb": "lambda + rho singular (fixed by a reflection) => all cohomology 0; else the unique w with w(lambda + rho) dominant gives H^(l(w)) = V(w(lambda + rho) - rho), l(w) = #{alpha > 0 : (lambda + rho, alpha) < 0}; dimensions by the Weyl dimension formula. Label MODULO[BWB].",
 "dirac": "K = O(-8) (sum of the roots e_i + e_j of the nilradical = 8 omega_5); spin structure K^(1/2) = O(-4); twisted Dirac kernels ker D+_E = sum_{q even} H^q(E (x) K^(1/2)), ker D-_E = sum_{q odd}; index = chi(E (x) K^(1/2)). Label MODULO[BWB] and MODULO[Kaehler Dirac = Dolbeault identification].",
 "atiyah_bott": "chi(E)(t) = sum over the 16 even sign-change representatives w of W/W_L of w[ch V^L_lambda / prod_{i<j} (1 - e^{-(e_i + e_j)})] at the torus point t_i = s_i^2, s = (2,3,5,7,11); compared with the signed Weyl character of the BWB output; label MODULO[Atiyah-Bott]",
 "carrier_test_rule21": ["site vs family", "real vs complex module", "chirality and net chirality", "virtual index vs actual kernel", "native input vs external twist", "common native family object F required before any family claim"],
 "partial_flags": "only flag varieties generated by native parabolic data: OG+ (P5) and the edge flag variety Spin(10)/(P5 cap P5') of A1 pairs; others EXTERNAL",
 "PR-NUM-6": ["N6-1 #distinct native bundles (lambda)", "N6-2 #bundles with non-zero cohomology", "N6-3 #bundles with |chi| = 3 (dimension)", "N6-4 #Dirac twists with kernel dimension 3", "N6-5 #G86 depth-3 terms", "N6-6 #residues", "N6-7 #minimal P* sets", "N6-8 |P*| minimum", "N6-9 #k = 5 nilpotent characteristic classes", "N6-10 #U86-CX complexes"]}

# ------------------------------------------------------------------ PR-SEL86 (T5693)
SEL = {"register": "PR-SEL86", "task": "T5693",
 "npu": {"definition": "for a vertex x with A1-neighbours y_1..y_r, q_x(y) = N_xy = L_x cap L_y (3-dim isotropic, equivalently the Pluecker point of the chart difference omega_y - omega_x, equivalently the 2-plane M(u) with N = 0 + M(u)^0 at the vacuum centre); NPU(x) iff q_x(y_1) = ... = q_x(y_r)",
   "boundary": "r = 0: NPU vacuously true (convention recorded; S83 eval gives A3 vacuously true, S85 a3At returns false: the mismatch is reported, the main theorem is for r >= 1); r = 1: NPU true",
   "scope": "native predicate; not a selector premise; not an output of any constructor seed (rule 34)"},
 "theorem_routes": {
   "T1 (A3 <=> NPU)": "symbolic: S83 A3 = equality of the N_i; N_i <-> q(y_i) bijectively (annihilator duality inside L_x); r >= 1; field Q(i); plus LINE: rank{p, y_i} = 1 + dim span{u_i}",
   "T2 (moment map, H-conditional)": "for each fixed positive H in {H-STD, H-DIAG12345}: P_i the H-orthogonal projector onto M(u_i), mu_i = P_i - (2/5) I, <A,B>_H = tr(A^* B) with the H-adjoint; ||mu_i||^2 = 6/5, <mu_i, mu_j> = tr(P_i P_j) - 4/5, ||P_i - P_j||^2 = 4 - 2 tr(P_i P_j); equality in the triangle bound iff all P_i equal iff NPU. Conditional on H (EXTERNAL); H-independence stated only if proved",
   "T3 (DEG)": "frozen DEG functionals: DEG_T(W) = m_T(W)^2 / k^2 for the given representative (S84 hm-weight-84: torus min-norm point of the Pluecker support weights of W = span{u_i} in Gr(k, Lambda^2 C^5), SL5 torus weights chi_ij, k = dim W) and DEG_G(W) = sup_{g in SL5} DEG_T(gW). Claim to test: DEG_G-maximal (value 6/5) iff k = 1 iff NPU; DEG_T is tested separately (both directions)",
   "T4 (routes)": "LINE, TRI on cliques, single-patch Cech, MIN_SPAN, Peirce-2, tripotent class, KN-DEG, moment map: each reduced to NPU on its declared domain (symbolic where proved, otherwise census-level on T_nat with the row reference)"},
 "fsb": {"label": "CONDITIONAL_ON_PRINCIPLE[FSB] (AD-60); never native, never adopted",
   "statement": "FSB: (i) every vertex x of a complex carries a fold history h(x), the finite sequence of fold addresses (n_j^fold, eps_j) of the one-step cascade of its locality (AD-59 NONE: every one-step fold is its own event); (ii) there is a fold dictionary delta from histories to Pluecker points (non-native, AD-41 strict, AD-47 NOT YET); (iii) for every vertex x and every A1-neighbour y of x, q_x(y) = delta(h(x)); (iv) locality clause: A1-adjacent vertices lie in one locality and share h.",
   "readings": {"FSB-FREE": "the history assignment h is unconstrained", "FSB-SFRAME": "S-FRAME primary (AD-58): all vertices of a complex inside one cascade region share the history of that region (the 5 -> 4 step has one one-step event)"},
   "questions": ["FSB => NPU", "NPU (at every vertex) => FSB under each reading", "equivalence / incomparability", "countermodels from U86-CX"]},
 "building_form": "NPU(x) iff all N_xy (y ~ x) are one isotropic 3-space N, i.e. all neighbours lie in the residue (star) of the simplex {N, L_x}; equivalently all A1 relative positions at x factor through one type-3 vertex. Nativeness per AD-61.",
 "propagation": "local NPU (one vertex) vs NPU at every vertex vs one global plane per connected component; edge planes N_xy are symmetric",
 "text_search": {"sources": {"CCDR_v7_10_EN.docx": "6ed065041d3ac1cce157be1cbbd0314666bc6ae3", "Synthesis_v3_9_EN.docx": "9ac4bba1e0c8b232d6a36d9da9ac549035c9b199"},
   "terms": ["same plane", "common plane", "one plane", "single plane", "neighbour", "neighbor", "Pl\u00fccker", "Plucker", "A3", "uniform", "pencil", "projective line", "fold plane", "star"],
   "rule": "case-insensitive search over the non-empty w:p paragraphs of word/document.xml; hits reported verbatim with paragraph index and XML byte offset; an NPU-equivalent statement must state equality of all neighbour planes/points"},
 "u86cx": {"model": "PR-CX85 Lambda^even C^5 model, chart 0 (p = exp(omega) . 1), A1 edges by dim(L_x cap L_y) = 3",
   "complexes": {
     "CX86-2COMP": {"omega": ["0", "e12", "e13 + e24", "e13 + e24 + e15"], "purpose": "two NPU components with different planes (FSB-SFRAME countermodel candidate)"},
     "CX86-PROP": {"omega": ["0", "e12", "2 e12", "2 e12 + e34"], "purpose": "NPU at 0 and e12, non-NPU at 2 e12 (local does not propagate)"},
     "CX86-TRI": {"omega": ["0", "e12", "2 e12"], "purpose": "NPU triangle"},
     "CX86-PROP-REF": {"omega": ["0", "e12/2", "e12", "3 e12/2", "2 e12", "2 e12 + e34/2", "2 e12 + e34"], "purpose": "refinement of CX86-PROP"},
     "CX86-PLANE3": {"omega": ["0", "e23", "e24", "e34"], "purpose": "clique star, non-NPU"},
     "CX86-PENCIL": {"omega": ["0", "e12", "e13", "e14", "e15"], "purpose": "pencil star through e1 (P4 type), non-NPU, r = 4"}},
   "rule": "frozen before evaluation; no countermodel is added after results without a new preregistration"},
 "orders": "T5707 event-order invariance: all vertex orders of CX86-PROP (24) and CX86-TRI (6); refinement pairs (CX86-PROP, CX86-PROP-REF), (CX-LINE4, CX-LINE4-REF), (CX-C4, CX-C4-REF)"}

# ------------------------------------------------------------------ PR-CL86 (T5692): grammar G86
CL = {"register": "PR-CL86", "task": "T5692", "field": "Q(i) exact (Session82Rho QI)",
 "evaluation_universe": "the 84 U83 T_nat stars in Session84Base.tnat() order (vacuum centre p = 1, labels y_i = s_i + Psi(u_i)); star data: planes M_i = M(u_i) in V = C^5, Pluecker labels u_i in Lambda^2 V, annihilators L_x, L_{y_i} in V + V* (10 coordinates: w then xi)",
 "sorts": {"V": "subspace of V (5)", "D": "subspace of V* (5)", "L2": "subspace of Lambda^2 V (10)", "L3": "subspace of Lambda^3 V (10)", "S2": "subspace of Sym^2 V (15)", "S3": "subspace of Sym^3 V (35)",
           "G": "subspace of gl(V) (25)", "A": "subspace of V + V* (10)", "T": "U (x) U' in V (x) V (25, terminal)", "P": "U + U' in V + V (10, terminal)", "Q": "quotient U / (U cap U') (terminal)", "R": "virtual Spin(10)-module (index of an AD-62 bundle, terminal)"},
 "seeds": {"SUMP": "V: sum of the neighbour planes M_i", "CAPP": "V: intersection of the neighbour planes", "TOP": "V: V itself", "W": "L2: span{u_i}", "GL": "G: gl(V) (the Levi of P_x)", "LX": "A: L_x"},
 "constructors": [
   ["ann", "V -> D", "annihilator U^0 (incidence / dual)"], ["annD", "D -> V", "annihilator of a subspace of V*"],
   ["w2", "V -> L2", "Lambda^2 U"], ["w3", "V -> L3", "Lambda^3 U"], ["s2", "V -> S2", "Sym^2 U"], ["s3", "V -> S3", "Sym^3 U"],
   ["supp", "L2 -> V", "smallest U with W in Lambda^2 U (incidence)"], ["core", "L2 -> V", "{v : v ^ w = 0 for all w in W} (kernel)"],
   ["stabV", "V -> G", "stabiliser {X : X U in U}"], ["stabL", "L2 -> G", "stabiliser {X : rho(X) W in W}"],
   ["cent", "G -> G", "centraliser in gl(V) (= commutant of the generated associative algebra; the commutant constructor is this one, rule NF3)"], ["norm", "G -> G", "normaliser in gl(V)"], ["der", "G -> G", "[g, g]"],
   ["fix", "G -> V", "invariants V^g (Hom_g(C, V))"], ["img", "G -> V", "g . V (image)"], ["inv2", "G -> L2", "invariants (Lambda^2 V)^g"],
   ["titsS", "A -> A", "Tits projection aggregate: sum_i (U cap L_{y_i}) (projection of the neighbour residues to the residue of U, summed)"], ["titsC", "A -> A", "intersection_i (U cap L_{y_i})"],
   ["avec", "A -> V", "U cap (V + 0) (restriction)"], ["aproj", "A -> V", "projection of U to V (image)"], ["adual", "A -> D", "U cap (0 + V*)"],
   ["sum", "X x X -> X for X in {V, D, L2, G, A}", "span (commutative)"], ["cap", "X x X -> X for X in {V, D, L2, G, A}", "intersection (commutative; restriction to a native subgroup = cap on G, rule NF3)"],
   ["tensor", "V x V -> T", "tensor product (ordered)"], ["dsum", "V x V -> P", "direct sum (ordered)"], ["quot", "V x V -> Q", "quotient by the specified native subspace U cap U' (ordered, U != U' syntactically)"],
   ["idx", "() -> R, parameter b in 0..188 (PR-FAM86 list)", "representation-valued Euler characteristic of the AD-62 bundle b (BWB, MODULO[BWB])"]],
 "excluded": ["moment map (needs a positive Hermitian form: conditional extension I86|H only)", "arbitrary subspaces, weights, twists, bases, frames, charts", "U_ab, U_hat_ab, F_k, J_k, update laws, event histories", "fold dictionaries (firewall)"],
 "depth": "depth(seed) = 0; depth(c(t1..tn)) = 1 + max depth(ti); depth(idx[b]) = 1; enumerate every well-typed term of depth <= 3",
 "normal_forms": {"NF1": "commutative constructors sum, cap: arguments ordered by canonical id (string order)", "NF2": "idempotence: sum(t,t) and cap(t,t) are not formed", "NF3": "aliases: commutant = cent, restriction to a native subgroup = cap on G (no separate constructors)",
   "NF4": "double annihilator: ann(annD(t)) and annD(ann(t)) are not formed (equal to t)", "NF5": "quot(t, t) is not formed (zero quotient)", "rule": "only these syntactic rules; no semantic merging"},
 "ordering": "by depth, then generation order: unary constructors in the listed order over the previous terms in order, then commutative binary per sort (V, D, L2, G, A) over sorted pairs, then ordered binary (tensor, dsum, quot) over ordered pairs; idx terms after depth-1 generation",
 "canonical_id": "prefix string c(arg1,arg2,...) of the constructor names and seed ids; term hash = SHA-256 of the newline-joined id list",
 "budget": {"max_terms": 1000000, "max_cells": 25000000, "max_wall_seconds": 7200, "heap": "3 GB", "stop": "if exceeded: CLOSURE_INCOMPLETE_WITH_EXACT_BLOCKER with the last enumerated id as cursor; never truncate and call complete"},
 "residues": [
   ["NPU", "predicate", "FAILS[CM-NPU] for every term: CM-NPU = first U83 T_nat model (registry order) with NPU false; all G86 constructors are total, so every term is defined at CM-NPU, which satisfies all native axioms and violates NPU"],
   ["A1", "predicate", "FAILS[CM-A1]: first U83 model with N_DIST true and A1 false"], ["N_DIST", "predicate", "FAILS[CM-NDIST]: first U83 model with A1 true and N_DIST false"], ["X23a", "predicate", "FAILS[CM-A1] (X23a = A1 clause on U83)"],
   ["ISO_CARRIER", "predicate", "FAILS[CM-ISO]: the native non-isotypic carrier S+ + S- (iso-carrier-85)"],
   ["S6.count", "dimension census", "FAILS[(star, dim)] at the first evaluation star with dim t != 3; if dim t = 3 on all 84 stars: NOT_APPLICABLE[type: not a multiplicity space of the fermion carrier (rule 21)]; R-sort: FAILS[IDX-VALUE] (multiplicity of S+ / S- in the index is the computed exact value)"],
   ["S6.completeW", "carrier module", "R-sort: FAILS[CM-ISO]; other sorts NOT_APPLICABLE[type: not a Spin(10)-carrier module]"],
   ["S6.align", "carrier module", "R-sort: FAILS[CM-ISO]; other sorts NOT_APPLICABLE[type: not a multiplicity space]"],
   ["X_GAUGE", "object", "NOT_APPLICABLE[type: edge-indexed G''-valued link field (PR-S10A-1); G86 has no edge-map sort]"],
   ["SEL_B", "object", "NOT_APPLICABLE[type: bosonic Lorentz-scalar W-valued field (PR-SELB-1); no spacetime sort]"],
   ["X_TENSOR", "object", "NOT_APPLICABLE[type: fermion field in S_L (x) W; no Lorentz-spinor sort (AD-49)]"], ["X_TENSOR_SECT", "object", "NOT_APPLICABLE[type: sector-wise S_L (x) W_l (x) F_l; no Lorentz-spinor sort]"],
   ["CLIFFOLD", "object", "NOT_APPLICABLE[type: fold-plane dictionary (D_FOLD content); firewalled]"], ["D_FOLD", "object", "NOT_APPLICABLE[type: map from fold addresses to A0 vectors; firewalled]"],
   ["H_UNIQUE", "object", "NOT_APPLICABLE[type: cascade-history uniqueness clause; no history sort]"], ["EXT_SEDS3", "object", "NOT_APPLICABLE[type: external sedenion construction]"],
   ["INT_FLUX_SELECT", "object", "NOT_APPLICABLE[type: flux / degree choice]"], ["INT_T2FLUX", "object", "NOT_APPLICABLE[type: internal T^2 with flux]"], ["SCALAR_U1_FLUX", "object", "NOT_APPLICABLE[type: scalar u(1) flux]"]],
 "diagnostic": "separation (not derivation): for every term of depth <= 2, whether dim t takes one value on all NPU stars and other values on all non-NPU stars (NPU definable by t); reported separately from the matrix",
 "independent_check": "Python re-enumerates the grammar syntactically (same count, same id hash), re-derives every cell code from the rules and the exported per-term certificates, and recomputes a deterministic sample of dimensions with its own rational linear algebra"}

# ------------------------------------------------------------------ PR-GAU86 (T5693)
GAU = {"register": "PR-GAU86", "task": "T5693",
 "building": "spherical building of type D5 realised as the oriflamme complex of totally isotropic subspaces of (V + V*, q), q((w,xi),(w',xi')) = xi(w') + xi'(w); native labels L_x (family +); P_x = Stab(L_x); residue R_x = star of the vertex L_x (chambers containing L_x = complete flags of L_x)",
 "relative_position": "for two family-+ maximal isotropics: dim(L_x cap L_y) in {5, 3, 1}; Weyl-distance class j = (5 - dim)/2 (double coset W_P \\ W / W_P); A1 edge <=> j = 1",
 "projection": "combinatorial residue projection proj_{R_y}(R_x) = R_{N_xy subset L_y} (residue of the flag N_xy = L_x cap L_y in L_y); chamber-level 'unique closest chamber' statement cited (Abramenko-Brown projection lemma) => MODULO for that part",
 "fibres": {"FL-TAUT": "F_x = L_x (tautological U)", "FL-DUAL": "F_x = (V + V*)/L_x = L_x^* via q (U*)", "FL-L2": "F_x = Lambda^2 L_x", "FL-SPLINE": "F_x = C p_x (spinor line)", "FL-SPLUS": "F_x = S+ (constant carrier fibre)"},
 "lift_stages": ["S1 existence: dim Hom_{h_xy}(F_x, F_y) > 0, h_xy = stab(L_x) cap stab(L_y) in so(10)", "S2 invertible element in Hom_{h_xy}", "S3 choice-independence: dim Hom_{h_xy} = 1 and a canonical normalisation without non-native choice",
   "S4 inverse/composition on edges and triangles", "S5 nontrivial loop holonomy", "S6 comparison with g''"],
 "so10_model": "so(10) spanned by X_ab = [c(a), c(b)] (Clifford products on the 32-dim model); the vector action defined by [X, c(v)] = c(X v); stabilisers exact",
 "loops": "U85-CX and U86-CX cycles/triangles; combinatorial loop composite = composite of residue projections, reported separately from fibre holonomy",
 "selb": "test whether the edge flag N_e subset L_x supplies a native N_e field and a doublet/triplet splitting (filtration vs splitting decided exactly)",
 "tensor": "X_TENSOR algebraic carrier S+ (x) C^V (clifford-carrier-84) vs S_L factor (AD-49 BLOCKED)"}

# ------------------------------------------------------------------ PR-DS86 (T5693)
DS = {"register": "PR-DS86", "task": "T5693",
 "k4": "the S85 ambiguous candidate h: M f = h_coroot with M = ad e restricted to g(-1,-2) -> g(0,0) at the S85 integer e (open orbit); an exact left-null vector y (y M = 0) with y . rhs != 0 certifies insolubility; otherwise the candidate is reopened/accepted by an exact solution",
 "k5_normaliser": "elements of Z_W(w) (S85) as exact 8 x 8 integer matrices; lemma: z in W preserves the zeta_5-eigenspace c iff z commutes with w (rationality + w diagonalisable with Galois-conjugate eigenspaces); realisation by elements of G0 = (SL5 x SL5)/mu5 requires Tits lifts commuting with theta: attempted; if not certified, MODULO[Springer-Vinberg] retained",
 "k5_nilpotent": "Z/5 grading of E8 by the mark-5 node coefficient mod 5 (g0 48, g1 50); characteristics h in t: W0-classes (W0 = Weyl group of the grade-0 roots) of W.h_O for every certified E8 nilpotent characteristic h_O (Session 84 G-level list); necessary sl2 filter on diagonals c = (2i - j) mod 10; exact certificate = homogeneous triple [e, f] = h with e in g1 cap g_2(h), f in g_-1 cap g_-2(h); exact rejection = left-null certificate at an open-orbit e; count = #certified classes (Vinberg: MODULO[Vinberg])",
 "k5_mixed": "mixed orbits and j-invariant separation: attempted only if the nilpotent classification completes; else BLOCKED_WITH_EXACT_REASON",
 "closure_order": "necessary-condition order by orbit dimension and ranks of (ad e)^i on g (exact); sufficiency only if certified",
 "resource": {"max_classes": 3000000, "max_wall_seconds": 3600}}

# ------------------------------------------------------------------ PR-PMT86 (T5694)
POOL = ["A1", "CLIFFOLD", "D_FOLD", "EXT_SEDS3", "H_UNIQUE", "INT_FLUX_SELECT", "INT_T2FLUX", "ISO_CARRIER", "N_DIST", "SCALAR_U1_FLUX", "SEL_B", "X23a", "X_GAUGE", "X_TENSOR", "X_TENSOR_SECT",
        "NPU", "FSB", "MULT_F_3", "P_KN_DEG", "MAX_INSTABILITY"]
PMT = {"register": "PR-PMT86", "task": "T5694", "pool_U_PM86": POOL, "pool_size": len(POOL), "pool_sha256": hashlib.sha256("\n".join(POOL).encode()).hexdigest(),
 "source": "S85 R85 list (15 atoms, docs/audit/TASK5511_PLUS_TYPED_GRAPH.json ledger.r85_atoms) + the five explicit additional candidates of prompt section 3.8; source-ledger reconciliation: no further named S85 atom outside the pool is a structural residue (lambda_all minus R85 = [SEL] class members, MULT_F_3 (included), and atoms DERIVED_OVER[I85] or DERIVED_OVER[I85|ISO_CARRIER])",
 "classification": {"A1": "premise (configuration)", "N_DIST": "premise (configuration)", "X23a": "premise (configuration)", "ISO_CARRIER": "premise (carrier)", "SEL_B": "premise (field)", "X_GAUGE": "premise (field)",
   "X_TENSOR": "premise (field)", "X_TENSOR_SECT": "premise (field)", "CLIFFOLD": "principle (dictionary)", "D_FOLD": "principle (dictionary)", "H_UNIQUE": "principle (history)", "EXT_SEDS3": "external principle",
   "INT_FLUX_SELECT": "external choice", "INT_T2FLUX": "external principle", "SCALAR_U1_FLUX": "external principle", "NPU": "predicate used as candidate premise: every vertex star of the P7 complex satisfies NPU",
   "FSB": "principle (PR-SEL86.fsb, CONDITIONAL_ON_PRINCIPLE)", "MULT_F_3": "premise (target instantiation, TARGET_SHAPED)", "P_KN_DEG": "principle: select the star of maximal DEG_T (S84 definition)", "MAX_INSTABILITY": "principle: every vertex star attains the global maximum of DEG_G (PR-SEL86 T3)"},
 "chain": {"steps": ["S1", "S2", "S3", "S4", "S5", "S6.count", "S6.completeW", "S6.align", "S7", "S8", "S9", "S10", "S11"],
   "semantics": "P entails the structural chain iff status(P7.STRUCT86.GATE) <= 1 (DERIVED or CONDITIONAL) in typed graph v21 evaluated with enabled set E(P) = {X.<p> : p in P} + D_native + D_iso(P); D_native = {X10, X22, X23b} (DERIVED_OVER[I85], S85 ledger); D_iso(P) = {D0_EQ_M, F_ALIGN, SPINZ4} iff ISO_CARRIER in P (DERIVED_OVER[I85|ISO_CARRIER]); every other EXT atom (retired routes CURIE, DESCENT, SP_2, TAU_TRANSPORT, T_COLL, A3, X14 and all non-P7 atoms) is disabled. NPU, MAX_INSTABILITY and FSB enter only through v21 nodes whose theorem nodes are certified by registered Session 86 operations; an uncertified implication contributes nothing",
   "gate_components": "S1..S11 with S6 split; gauge (S10), Yukawa (S8), doublet (S7) sectors are components of the gate"},
 "protocol": ["exhaustive evaluation of all 2^20 subsets of U_PM86 by direct graph evaluation (resource budget 4 h); if exceeded: exact DNF from the v21 antichains plus direct evaluation of every minimal set, every leave-one-out, every subset of size <= 2 and of co-size <= 2, and a deterministic sample of 65536 subsets",
   "all inclusion-minimal entailing sets; minimum cardinality reported separately", "for every P* and p in P*: P* \\ {p} fails with the first failing chain step (leave-one-out independence; by monotonicity every proper subset fails)",
   "consistency model: one native model realising all P* atoms simultaneously (configuration atoms on a frozen complex, carrier atom on C^0(K; S+), field atoms by their defining kinematic data)", "minimality is relative to U_PM86 only"],
 "flow_schema": {"inputs": "I86 native operations + P* premise nodes (typed); no comparator rows, no target values",
   "outputs": ["gpp_structure_constants", "hypercharge_generator_and_spectrum_on_W", "chirality_assignment", "sector_content_and_multiplicities", "family_structure", "yukawa_selection_pattern", "doublet_triplet_sector", "anomaly_sums"],
   "hashing": "each output table SHA-256; output hashes committed (S86-RESULTS) before the comparator runs"},
 "comparator": {"operation": "sm-comparator-86 (separate, read-only on the frozen output rows)", "target_table": "textbook SM one-generation table (hypercharges of Q, u^c, d^c, L, e^c, nu^c with SU(3) x SU(2) labels), versioned and hashed inside the comparator only", "rule": "may report mismatch; no write path into flow nodes"},
 "terminals": ["SM_STRUCT_DERIVED_OVER[I86]", "SM_STRUCT_CONDITIONAL[P*]", "SM_STRUCT_OBSTRUCTED", "SM_STRUCT_INCOMPLETE_WITH_EXACT_BLOCKER"]}

GATE = {"register": "PR-GATE-21", "task": "T5694", "schema": "v20 rebuilt fresh plus Session 86 nodes; no pre-86 node edited; EXT X.NPU.P7, X.FSB.P7, X.MAX_INSTABILITY.P7 (adoption NONE); theorem nodes SHARED.npu_theorem86, SHARED.deg_theorem86, SHARED.fsb_theorem86; route nodes P7.L4.npu_chain86, P7.L4.maxinst_chain86, P7.L4.fsb_chain86 (mirrors of the A3 route P7.L4.x14_content78 with A3 replaced); P7.L4.selection_chain86 = any(selection_chain84, the three routes); block nodes for B..F; STRUCT86 tier (S1..S11, S6 split, GATE) = STRUCT85 dependencies with selection_chain84 -> selection_chain86",
 "one_status_per_cell": True, "firewall": "Stream T node keeps no dependants; no S86 node depends on an N-gate", "terminal_row": "P7.STRUCT86.GATE under columns author, all extensions, I86, I86 + P*"}

# ------------------------------------------------------------------ preflight (T5681-T5683)
PUB = "d67075847ea7595c9de5e8b141b8a7b8e8a36276"; S85TIP = "2989e8b7011fb1f4f3b867ce3724b1331ccbde7e"
diff_raw = git("diff", "--raw", "--no-renames", PUB, S85TIP).splitlines()
mode_only = sum(1 for l in diff_raw if l.split()[2] == l.split()[3] and l.split()[0][1:] != l.split()[1])
PF = {"task": "T5681-T5683", "public_head": PUB, "public_parent": git("log", "-1", "--format=%P", PUB), "public_tree": git("log", "-1", "--format=%T", PUB), "public_time": git("log", "-1", "--format=%cI", PUB),
 "s85_tip": S85TIP, "s85_tree": git("log", "-1", "--format=%T", S85TIP),
 "bundle": {"path": "co-scientist-outputs/Session 85 Maven Java toolchain check/session85.bundle", "sha256": "970fa990 (see PREFLIGHT log)", "verify": "git bundle verify: okay",
   "refs": {r: git("rev-parse", r) for r in ("session80", "session81", "session82", "session83", "session84", "session85", "S85-PREREG", "S85-RESULTS", "S85-VERIFY", "S85-FINAL")}},
 "tenth_squash_diff": {"paths_differing": len(diff_raw), "mode_only": mode_only, "raw": diff_raw[-6:], "prompt_claim": "90 paths, 87 mode-only", "recomputed_note": "recomputed from the actual objects"},
 "ops_before": 4415, "graph_v20": [1718, 3976, 98, 0], "task_pointer": "T5681",
 "java": subprocess.run(["java", "-version"], capture_output=True, text=True).stderr.splitlines()[0], "maven": subprocess.run(["mvn", "-v"], capture_output=True, text=True).stdout.splitlines()[0]}

# ------------------------------------------------------------------ task ledger + DAG (T5695)
tasks = [{"id": m.group(1), "n": int(m.group(2)), "star": bool(m.group(3)), "title": m.group(4).rstrip(".")} for m in re.finditer(r"^\*\*(T(\d{4})) — (★ )?(.*?)\*\*", text, re.M)]
assert len(tasks) == 170 and tasks[0]["n"] == 5681 and tasks[-1]["n"] == 5850 and len({t["n"] for t in tasks}) == 170
block = lambda n: "A" if n <= 5695 else "B" if n <= 5720 else "C" if n <= 5745 else "D" if n <= 5770 else "E" if n <= 5785 else "F" if n <= 5795 else "G" if n <= 5835 else "H"
for t in tasks: t["block"] = block(t["n"])
E = set(); Aa = [t["n"] for t in tasks if t["block"] == "A"]
for a, b in zip(Aa, Aa[1:]): E.add((a, b))
for t in tasks:
    if t["block"] != "A": E.add((5695, t["n"]))
E |= {(5796, 5797), (5797, 5798), (5696, 5697), (5696, 5698), (5798, 5698), (5746, 5747), (5747, 5748), (5747, 5749), (5747, 5750), (5747, 5727), (5786, 5699), (5787, 5699), (5788, 5699),
      (5798, 5725), (5798, 5726), (5771, 5779), (5773, 5774), (5773, 5775), (5775, 5776)}
for b in ("B", "C", "D", "E", "F"):
    last = max(t["n"] for t in tasks if t["block"] == b)
    for t in tasks:
        if t["block"] == b and t["n"] != last: E.add((t["n"], last))
    E.add((last, 5799))
for a, b in [(5798, 5799), (5799, 5800), (5800, 5801), (5801, 5802), (5802, 5803), (5803, 5804), (5804, 5805)]: E.add((a, b))
for n in range(5806, 5836): E.add((5805, n)) if n not in (5826,) else None
for n in range(5827, 5832): E.add((5826, n))
for t in tasks:
    if t["block"] == "H": E.add((5835, t["n"]))
for n in range(5836, 5850): E.add((n, 5850))
E = sorted(e for e in E if e[0] != e[1])
adj = collections.defaultdict(list); indeg = collections.Counter()
for a, b in E: adj[a].append(b); indeg[b] += 1
q = [t["n"] for t in tasks if indeg[t["n"]] == 0]; seen = 0
while q:
    x = q.pop(); seen += 1
    for y in adj[x]:
        indeg[y] -= 1
        if indeg[y] == 0: q.append(y)
assert seen == 170, "DAG acyclic"
dump("TASK_LEDGER_S86.json", {"session": 86, "count": len(tasks), "stars": sum(t["star"] for t in tasks), "tasks": tasks})
dump("DAG_S86.json", {"session": 86, "edges": E, "count": len(E), "acyclic": True})
for n, o in {"PR-I86.json": I86, "PR-CL86.json": CL, "PR-SEL86.json": SEL, "PR-FAM86.json": FAM, "PR-GAU86.json": GAU, "PR-DS86.json": DS, "PR-PMT86.json": PMT, "PR-GATE-21.json": GATE, "PREFLIGHT_S86.json": PF}.items(): dump(n, o)
led = {"session": 86, "task": "T5695", "rule": "every register below is committed in S86-PREREG, a strict ancestor of every Session 86 result; the commit contains no implementation code or result", "files": {}}
for p in sorted(PR.glob("*.json")) + [AUD / "AUTHOR_DECISIONS_S86.json", AUD / "ERRATA_S85_IN_S86.md", PROMPT, Path(__file__)]:
    led["files"][str(p.relative_to(ROOT))] = sha(p)
dump("TASK5681_PLUS_PREREGISTRATION_LEDGER.json", led, AUD)
print("tasks", len(tasks), "stars", sum(t["star"] for t in tasks), "dag edges", len(E), "bundles", len(BUNDLES), "pool", len(POOL), "diff", len(diff_raw), mode_only)
