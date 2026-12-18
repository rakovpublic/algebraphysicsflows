#!/usr/bin/env python3
"""Session 88 preregistration (T6021-T6035). Writes the frozen PR-B88, PR-SEM88, PR-FLOW88, PR-CMP88, PR-GR88, PR-FAM88, PR-GATE-23 objects, the
author-decision ledger AUTHOR_DECISIONS_S88.json, the 170-task ledger with dependency DAG, and a hash manifest. Administrative only: no results.
Every PR object is content-hashed (sha256 of its canonical JSON); the hashes are recorded in TASK6021_PLUS_PREREGISTRATION_LEDGER.json and are re-checked
by verify_session88.py against the implementation constants (semantic freeze audit, T6054)."""
import hashlib, json, re, sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
PR = ROOT / "docs/audit/evidence/session88/preregistration"
PROMPT = ROOT / "docs/prompts/SESSION88_PROMPT_T6021-T6190.md"


def canon(o):
    return json.dumps(o, sort_keys=True, ensure_ascii=False, separators=(",", ":"))


def sha(o):
    return hashlib.sha256(canon(o).encode()).hexdigest()


# ------------------------------------------------------------------------------------------------ PR-B88 (T6029)
PR_B88 = {
    "id": "PR-B88", "session": 88,
    "base_definitions": [
        {"id": "W", "kind": "DEFINITION", "content": "bi-Cayley hermitian triple W = O_C^2 (JordanPairStructure biCayleyPair), k = inn_R(W) (real span of D(a,b)-D(b,a), i(D(a,b)+D(b,a)))", "scope": "PREDATING_NATIVE"},
        {"id": "CLIFF", "kind": "DEFINITION", "content": "Clifford model: c_a = e_a ^ (a<5), iota_{a-5} (a>=5) on Lambda C^5 (32-dim), S+ = Lambda^even C^5 (16-dim); compact so(10) = span Gamma_a Gamma_b with Gamma_j = c_j + c_{j+5}, Gamma_{j+5} = i(c_j - c_{j+5}); real structure c_a -> c_{a+-5} with complex conjugation of coefficients; standard hermitian form on S+", "scope": "PREDATING_NATIVE"},
        {"id": "BLD", "kind": "DEFINITION", "content": "U86-BLD: the 16 complexes of U85-CX + U86-CX (Session86Selection.allCx), vertices labelled by pure spinors p_x in S+, edges with dim(L_x cap L_y) recorded", "scope": "FINITE_MODEL_CLASS[U86-BLD]"},
        {"id": "X10", "kind": "IMPORTED_THEOREM", "content": "tripotent/frame selection on P7 (selected (E22, e1, e2) at a vertex)", "scope": "DERIVED_OVER[I86]", "source": "Session86StructGate.D_NATIVE; graph node X.X10.P7 (v21)"},
        {"id": "X22", "kind": "IMPORTED_THEOREM", "content": "vertex / element / frame labels on P7 restricted to native Jordan rank-one elements (pure spinors)", "scope": "DERIVED_OVER[I86]", "source": "Session86StructGate.D_NATIVE; graph node X.X22.P7 (v21)"},
        {"id": "X23b", "kind": "IMPORTED_THEOREM", "content": "admissibility: the X23a-interpolated field stays in the pure-spinor cone on every link", "scope": "DERIVED_OVER[I86]", "source": "Session86StructGate.D_NATIVE; graph node X.X23b.P7 (v21)"},
    ],
    "variants": {
        "B88-A": {"X23a": "IN_BASE_AS_AD2_DEFINITION (AD-76 default YES, DEFAULT_PENDING)", "pool": "U_PM86 minus X23a (19 atoms)"},
        "B88-B": {"X23a": "LEGACY_POOL_ATOM (S86 arrangement)", "pool": "U_PM86 (20 atoms)"},
    },
    "scope_rule": "X10, X22, X23b retain DERIVED_OVER[I86]; every theorem, model, antichain and terminal is stated over B88-A[I86] / B88-B[I86] unless an independent scope-widening proof is registered (none preregistered). AD-76 moves X23a into B as a definition/domain item only; no consequence of X23a is assumed.",
}

# ------------------------------------------------------------------------------------------------ PR-SEM88 (T6029, T6036)
# clause kinds: ALG (algebraic object/predicate, interpretable in M88), FIELD_CONTENT (the theory contains a field of the stated type; never derivable from B88),
# LORENTZ (Lorentz / spin-statistics content; uninterpretable in M88: B88 has no Lorentz structure, X_TENSOR^Lorentz BLOCKED under AD-49),
# EXTERNAL (object supplied from outside the predating texts), TARGET (numerical target instantiation), CASCADE (cascade-history data, not in M88).
ATOMS = [
    ("A1", "CONFIGURATION", [("ALG", "every edge of K is an A1 edge: the X23a-extended selector is cone-valued (dim L_x cap L_y = 3 on distinct-label edges)")], "a1", ["S1", "S2"], "T4166: A1 <=> X22 + X23b (polarisation identity); REDUNDANT_OVER[B88] expected"),
    ("CLIFFOLD", "CONFIGURATION", [("ALG", "A1 edges realised by non-isotropic two-reflection lifts"), ("CASCADE", "fold plane Pi with N = L_x cap Pi^perp supplied by the fold data")], "undefined", ["S1", "S2"], "AD-29 candidate"),
    ("D_FOLD", "PRINCIPLE", [("CASCADE", "canonical equivariant map from cascade fold addresses (n_k, eps_k) to non-isotropic vectors of A0")], "undefined", ["S1", "S2"], "not in predating texts"),
    ("EXT_SEDS3", "OBJECT_EXISTENCE", [("EXTERNAL", "sedenion-induced Cl(10)-S3 construction (Gresnigt 2026)"), ("TARGET", "supplies a common charged multiplicity space F with dim F = 3")], "declared", ["S6_count", "S6_completeW", "S6_align"], "external"),
    ("H_UNIQUE", "PRINCIPLE", [("CASCADE", "all A1 steps at one locality use the last two folds of the unique cascade history")], "undefined", ["S1", "S2"], "cascade history"),
    ("INT_FLUX_SELECT", "NUMERICAL", [("TARGET", "choice of flux / degree giving index 3")], "declared", ["S6_count"], "index, not multiplicity (rule 38)"),
    ("INT_T2FLUX", "OBJECT_EXISTENCE", [("EXTERNAL", "flat T^2 with U(1) flux M as internal space")], "declared", ["S6_count"], "pilot"),
    ("ISO_CARRIER", "CONFIGURATION", [("ALG", "fermion carrier isotypic of type S+: C^0(K; S+)")], "native", ["S6"], "NO_GO_SCOPED[CM-ISO] in S85/S86"),
    ("N_DIST", "CONFIGURATION", [("ALG", "adjacent vertices carry projectively distinct labels")], "ndist", ["S1", "S2"], "PR-NDIST-1"),
    ("SCALAR_U1_FLUX", "FIELD", [("EXTERNAL", "flux of the scalar u(1) acting uniformly on W")], "declared", ["S6_count"], "index route"),
    ("SEL_B", "FIELD", [("ALG", "W-valued selector field on the X23a domain with A1 background values"), ("ALG", "normal fluctuation carrier N_e"), ("FIELD_CONTENT", "the theory contains the selector as an independent field"), ("LORENTZ", "bosonic Lorentz-scalar")], "selb", ["S1", "S7", "S8", "S9", "S11"], "PR-SELB-1; selb79: only the Lorentz-scalar clause is strict"),
    ("X23a", "DEFINITION", [("ALG", "AD-2: Whitney 0-cochain with affine extension, the domain on which the selector field is interpreted")], "native", ["S1", "S2", "S11"], "AUTHOR_DEFINITION (AD-2)"),
    ("X_GAUGE", "FIELD", [("ALG", "G''-valued link field on the edges of K, G'' = stabiliser of the selected background"), ("FIELD_CONTENT", "the link field is an independent field with the standard lattice transformation law")], "gauge", ["S10"], "PR-S10A-1"),
    ("X_TENSOR", "FIELD", [("ALG", "X_TENSOR^alg: matter carrier with internal factor W, one copy (C^0(K; W))"), ("FIELD_CONTENT", "the theory contains this matter field"), ("LORENTZ", "X_TENSOR^Lorentz: fermionic, valued in S_L (x) W")], "tensor", ["S3", "S7", "S8"], "PR-XT-1; AD-66 split binding"),
    ("X_TENSOR_SECT", "FIELD", [("ALG", "sector-wise carrier (+)_lambda W_lambda (x) F_lambda"), ("FIELD_CONTENT", "the theory contains this matter field"), ("LORENTZ", "fermionic, S_L factor")], "tsect", ["S3", "S6"], "AD-24"),
    ("NPU", "CONFIGURATION", [("ALG", "every vertex star has equal neighbour planes N_{x,y} = L_x cap L_y")], "npu", ["S1", "S2"], "TARGET_SHAPED; AD-64/65 NOT YET"),
    ("FSB", "PRINCIPLE", [("ALG", "fold-to-star bridge (FSB-FREE / FSB-SFRAME) on the fold data of K"), ("CASCADE", "fold data")], "fsb", ["S1", "S2"], "CONDITIONAL_ON_PRINCIPLE (AD-60)"),
    ("MULT_F_3", "NUMERICAL", [("TARGET", "dim F_lambda = 3 for the charged multiplicity spaces supplied by X_TENSOR_SECT")], "declared", ["S6"], "target instantiation"),
    ("P_KN_DEG", "PRINCIPLE", [("ALG", "select the vertex star of maximal normalised Hilbert-Mumford degree")], "pkn", ["S1", "S2"], "relabelling of A3 (DEG theorem)"),
    ("MAX_INSTABILITY", "CONFIGURATION", [("ALG", "every vertex star attains max DEG_G = 6/5")], "maxinst", ["S1", "S2"], "<=> NPU by deg_theorem86"),
]
CLAUSE_POLICIES = {
    "STRICT": "binding reading: an atom is interpretable in M88 iff every clause is ALG, FIELD_CONTENT (interpreted by adding the native field space), EXTERNAL/TARGET (interpreted only as DECLARED_DATA, counted); any LORENTZ or CASCADE clause makes the atom UNDEFINED in M88 (L1_ONLY for L3). X_TENSOR is split by AD-66 (binding): X_TENSOR^Lorentz is a separate atom outside the structural conclusion.",
    "SPLIT_ALL": "AD-85 (proposed, DEFAULT_PENDING): the AD-66 alg/Lorentz split is applied to every field atom (SEL_B, X_TENSOR_SECT); LORENTZ clauses leave the structural pool and are reported under X_TENSOR^Lorentz / physical gates.",
}
PR_SEM88 = {
    "id": "PR-SEM88", "session": 88, "model_class": "M88 = U86-BLD complexes x (selected vertex / A1 edge) x native field spaces (Whitney selector, C^0(K; W), link fields with values in G'') x declared-data slots",
    "atoms": [{"atom": a, "type": t, "clauses": [{"kind": k, "text": s} for k, s in cl], "interpreter": it, "consumes_steps_L1": st, "note": nt} for a, t, cl, it, st, nt in ATOMS],
    "clause_policies": CLAUSE_POLICIES,
    "interpretation_values": ["TRUE_NATIVE", "TRUE_NATIVE_TRIVIAL", "TRUE_DECLARED_DATA", "FALSE", "UNDEFINED"],
    "rule": "No atom enters L2/L3 before this object is frozen (rule 31). The Java constants of Session88Semantics.ATOMS must hash to the same canonical content (T6054).",
}

# ------------------------------------------------------------------------------------------------ L2 kernel rules (part of PR-SEM88 / PR-GATE-23)
STEPS = ["S1", "S2", "S3", "S4", "S5", "S6_count", "S6_completeW", "S6_align", "S7", "S8", "S9", "S10", "S11"]
# (rule id, conclusion, premises (atoms / steps / base items), soundness tag, theorem / evidence id)
RULES = [
    ("R1.npu", "S1", ["X23a", "NPU"], "UNIVERSAL", "npu_theorem86 (symbolic) + line_constancy78 (two distinct collinear pure points span one line) + X22/X23b[I86]"),
    ("R1.maxinst", "S1", ["X23a", "MAX_INSTABILITY"], "UNIVERSAL", "deg_theorem86 (exhaustive over its complete finite domain of 1023 subsets) => NPU, then R1.npu"),
    ("R1.fsb", "S1", ["X23a", "FSB"], "FINITE_SCOPE[U85-CX+U86-CX]", "fsb_theorem86: FSB => NPU certified on the 16 complexes only"),
    ("R1.pkn", "S1", ["X23a", "P_KN_DEG", "N_DIST"], "FINITE_SCOPE[strip [3,3]]", "git_route84 needs line_constancy79 (exhaustive 8-label alphabet on [3,3] only)"),
    ("R1.cascade", "S1", ["X23a", "D_FOLD", "H_UNIQUE", "N_DIST"], "L1_ONLY", "S84 cascade route: D_FOLD / H_UNIQUE have CASCADE clauses with no M88 semantics"),
    ("R2.edge", "S2", ["S1", "X23a"], "UNIVERSAL", "T6069 colinear <=> A1 edge + hermitian orthogonalisation in the pencil (Session88Clifford)"),
    ("R3.carrier", "S3", ["X_TENSOR"], "UNIVERSAL_DEFINITIONAL", "X_TENSOR^alg field content: matter carrier W, one copy"),
    ("R4.chain", "S4", ["S2"], "UNIVERSAL", "T6070 transitivity (Witt) + T6074 equivariance + exact computation on the reference edge"),
    ("R5.sectors", "S5", ["S4", "S3"], "UNIVERSAL", "chain sectors; orbit-invariant (T6074)"),
    ("R6.count.seds", "S6_count", ["EXT_SEDS3"], "UNIVERSAL_DEFINITIONAL", "EXT_SEDS3 asserts a common multiplicity space F, dim 3 (external, declared)"),
    ("R6.count.sect", "S6_count", ["X_TENSOR_SECT", "MULT_F_3"], "UNIVERSAL_DEFINITIONAL", "MULT_F_3 constrains the F_lambda supplied by X_TENSOR_SECT"),
    ("R6.count.flux", "S6_count", ["INT_T2FLUX", "INT_FLUX_SELECT"], "UNSOUND_RULE38", "index 3 is not dim F = 3 (rule 38)"),
    ("R6.count.scalarflux", "S6_count", ["INT_FLUX_SELECT", "SCALAR_U1_FLUX"], "UNSOUND_RULE38", "index 3 is not dim F = 3 (rule 38)"),
    ("R6.completeW", "S6_completeW", ["S6_count", "S3"], "UNIVERSAL_DEFINITIONAL", "the declared multiplicity space tensors the full carrier"),
    ("R6.align", "S6_align", ["S6_count", "S5"], "UNIVERSAL_DEFINITIONAL", "common F for all sectors (predicate of the family premise)"),
    ("R7.hyper", "S7", ["S4"], "UNIVERSAL", "centre of g'' (dim 1) and its spectrum; orbit-invariant"),
    ("R8.chiral", "S8", ["S5"], "UNIVERSAL", "Hom_{g''}(W, W-bar) computed; orbit-invariant"),
    ("R9.liealg", "S9", ["S4"], "UNIVERSAL_MODULO[Cartan-Killing classification]", "compact simple ideals of dims 8 and 3 with ranks 2 and 1"),
    ("R10.gauge", "S10", ["X_GAUGE", "S4"], "UNIVERSAL_DEFINITIONAL", "X_GAUGE field content: G''-valued link field"),
    ("R11.s11alg", "S11", ["S4", "X23a", "SEL_B"], "UNIVERSAL", "S11-ALG: bosonic fluctuation carrier (SEL_B field content) graded by N subset L_x; K-equivariant hermitian splitting (Block E)"),
]
L2_ADMISSIBLE_TAGS = ["UNIVERSAL", "UNIVERSAL_DEFINITIONAL", "UNIVERSAL_MODULO[Cartan-Killing classification]"]
PR_GATE_23 = {
    "id": "PR-GATE-23", "session": 88, "graph_schema": "v23 (v21 nodes + L1/L2/L3/L4 layer nodes per P*; object construction vs predicate proof edges)",
    "steps": STEPS, "rules": [{"id": r, "concl": c, "prem": p, "tag": t, "evidence": e} for r, c, p, t, e in RULES],
    "l2_admissible_tags": L2_ADMISSIBLE_TAGS,
    "finite_scope_policy": "FINITE_SCOPE rules are L2-admissible only in the scoped base B88[...][U86-CX] report column, never for the unrestricted L2 antichain.",
    "terminal_order": ["SM_STRUCT_OBSTRUCTED", "SM_STRUCT_DERIVED_OVER[I88]", "SM_STRUCT_CONDITIONAL[P*; L1..L4]", "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]"],
    "truth_table": {
        "SM_STRUCT_OBSTRUCTED": "a checkable contradiction / countermodel to a claimed universal statement / proven inconsistency of B88 + every P* in the declared scope (never a timeout, missing file or incomplete search)",
        "SM_STRUCT_DERIVED_OVER[I88]": "the empty premise set L2-entails every structural step (all rules L2-admissible), no unresolved contradiction",
        "SM_STRUCT_CONDITIONAL[P*; L1..L4]": "nonempty L2 antichain; for every L2-minimal P*: L1 recorded, L2 proof objects checked, L3 common model with every atom TRUE (UNDEFINED count 0), L4 exhaustive",
        "SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]": "otherwise, with the exact failing layer / premise / clause",
    },
    "binding_policy_for_terminal": "STRICT clause policy, AD-76 Variant A (default pending; Variant B reported alongside). SPLIT_ALL (AD-85 proposal) is reported as a conditional alternative, never as the terminal.",
}

# ------------------------------------------------------------------------------------------------ PR-FLOW88 (T6030)
PR_FLOW88 = {
    "id": "PR-FLOW88", "session": 88,
    "definitions": {
        "minimal_tripotent": "e in W with {e e e} = e and Peirce dims (W_1, W_1/2, W_0) = (1, 10, 5) (JordanTripleAnalysis.peirce)",
        "pure_spinor_peirce": "for a pure spinor p in S+ with annihilator L (maximal isotropic, dim 5): H_p in so(10,C) acts as -1 on L and +1 on conj(L); P_2, P_1, P_0 = eigenprojectors of spin(H_p) on S+ with C p = image P_2 (dims 1, 10, 5)",
        "colinear": "e2 in W_1/2(e1) (W) / p_y in image P_1(p_x) (S+)",
        "A1_edge": "dim(L_x cap L_y) = 3 (Weyl distance 1 in the half-spin geometry)",
        "edge_normalisation": "p_y' = p_y - <p_x, p_y>/<p_x, p_x> p_x (hermitian orthogonalisation inside the pencil span(p_x, p_y))",
        "chain_of": "BiCayleyStandardModelChain.of(e1, e2) (W) and BiCayleyStandardModelChain.ofModel(k_S, p_x, p_y', Peirce(p_x), Peirce(p_y')) (S+): g' = {A in k : tr A = 0, A e1 in C e1}, g'' = {A in g' : tr(P_1/2(e1) A) = 0, A e2 in C e2}",
        "edge_levi": "h_xy = stab_{so(10,C)}(C p_x, C p_y); rad = [h,h]^perp (Killing form of h); nil = [h, rad]; Levi dims; compact part = h cap so(10,R)",
    },
    "samples": "all 129 U86-BLD edges for the Clifford dictionary, transitivity (conjugating elements in SO(10,C)) and graded modules; at least 20 distinct W-native colinear pairs generated from the half-idempotents (1 +- i e_k)/2 in both Cayley slots for of(e1, e2)",
    "negative_controls": ["pure spinor pairs with dim(L_x cap L_y) = 1 (opposite / Weyl distance 2)", "non-orthogonalised A1 representatives", "non-colinear W tripotent pairs (same slot)"],
    "selection_map": "S1/S2 constructed from the model: the selection-role atom (NPU or MAX_INSTABILITY via deg_theorem86) gives the common neighbour plane N_x at the selected vertex x; the selected A1 edge is (x, y) with y the first neighbour in the complex order; e1 = p_x, e2 = orthogonalised p_y",
    "ablation": "for each atom of each L2-minimal P*: remove it; record per output UNDEFINED / CHANGED / UNCHANGED / CONDITIONAL (dependent through a named downstream premise)",
    "output_classes": ["DRIVEN_BY_PSTAR", "LOCAL_INVARIANT_OF_A1_ORBIT", "NOT_DRIVEN"],
    "hash_order": "flow tables (8) hashed (sha256) before comparator v2 runs; comparator reads hashes + immutable tables only",
    "fixed_coordinates_policy": "production Session88 classes may not call BiCayleyStandardModelChain.get() nor reference halfIdempotent(1, 1) fixed coordinates; get() is a post-hash regression oracle only (static check in verify_session88.py)",
}

# ------------------------------------------------------------------------------------------------ PR-CMP88 (T6031)
TARGET = {
    "gauge": {"simple_ideals": [{"type": "A2", "dim": 8, "real_form": "compact su(3)"}, {"type": "A1", "dim": 3, "real_form": "compact su(2)"}], "centre_dim": 1, "global_form_note": "SM global form (SU3 x SU2 x U1)/Gamma with Gamma in {1, Z2, Z3, Z6} not fixed by data; Z6 recorded as compatible"},
    "fermions_SM15": [{"colour": "3", "weak": 2, "y6": 1}, {"colour": "3bar", "weak": 1, "y6": -4}, {"colour": "3bar", "weak": 1, "y6": 2}, {"colour": "1", "weak": 2, "y6": -3}, {"colour": "1", "weak": 1, "y6": 6}],
    "fermions_SM16": [{"colour": "3", "weak": 2, "y6": 1}, {"colour": "3bar", "weak": 1, "y6": -4}, {"colour": "3bar", "weak": 1, "y6": 2}, {"colour": "1", "weak": 2, "y6": -3}, {"colour": "1", "weak": 1, "y6": 6}, {"colour": "1", "weak": 1, "y6": 0}],
    "chirality": "left-handed Weyl multiplet: W not isomorphic to W-bar; only gauge-singlet neutral components may be self-conjugate",
    "higgs": {"lorentz_spin": 0, "colour": "1", "weak": 2, "y6": 3, "required_object": "explicit flow-produced scalar field"},
    "yukawa": "allowed set {Q H d^c, Q H~ u^c, L H e^c (+ L H~ nu^c for SM16)} with an explicit scalar doublet (AD-77)",
    "anomalies": ["SU3^3", "SU2^2 Y", "SU3^2 Y", "Y^3", "grav Y", "Witten SU2 (even number of doublets)"],
    "families": "common multiplicity space F with dim F = 3 for all sectors (compare only after Block F)",
}
PR_CMP88 = {
    "id": "PR-CMP88", "session": 88, "target_table": TARGET, "target_table_hash": sha(TARGET),
    "normalisation_protocol": "U(1) generator = centre of g''; charges = eigenvalues on the Peirce sectors in iQ; primitive integer vector (Session88 uses BiCayleyStandardModelChain.primitive with reference = largest sector, positive); residual ambiguity = Aut(U(1)) = {+-1}; never rescaled to the target (AD-82 default)",
    "verdicts": ["EXACT_MATCH", "MATCH_WITH_EXTRA_COUPLINGS", "PARTIAL_MATCH", "MISMATCH", "NOT_DERIVED"],
    "categories": ["gauge_algebra", "representation_content_SM15", "representation_content_SM16", "charge_lattice", "chirality", "higgs", "yukawa", "doublet_triplet", "anomalies", "families"],
    "higgs_yukawa_rule": "AD-77 default: without a flow-produced Lorentz-scalar doublet object, higgs, yukawa and doublet_triplet (field level) are NOT_DERIVED; W-internal trilinears are reported in a separate structural table",
    "isolation": "Session88Comparator reads the immutable hashed tables of Session88Flow only; it has no reference to builders / premises; verify_session88.py checks the import graph",
}

# ------------------------------------------------------------------------------------------------ PR-GR88 and PR-FAM88 (T6032)
PR_GR88 = {
    "id": "PR-GR88", "session": 88,
    "category": "finite-dimensional modules over the complex Lie algebra h_xy (edge stabiliser in so(10,C), dim 28) with base field Q(i); morphisms h-linear maps; NOT assumed semisimple",
    "sequence": "0 -> N -> L_x -> L_x/N -> 0, N = L_x cap L_y",
    "ext": "Ext^1_h(L_x/N, N) = Z^1(h, Hom(L_x/N, N)) / B^1 computed as cocycles c: h -> Hom(Q, N) with c([X,Y]) = X.c(Y) - Y.c(X); class of the extension = off-diagonal block in an adapted basis",
    "compact_comparison": "the same sequence over the compact Levi l_c = h_xy cap so(10,R): hermitian complement N^perp cap L_x tested for l_c-invariance",
    "transport_policy": "projection / quotient maps are not connections (AD-61); holonomy / curvature only for a genuine connection",
}
PR_FAM88 = {
    "id": "PR-FAM88", "session": 88,
    "group": "Spin(10), D5, simple roots alpha_1..alpha_5 (alpha_4, alpha_5 the spinor nodes), P5 = maximal parabolic of alpha_5, OG+ = Spin(10)/P5",
    "weight_lattice": "full weight lattice of Spin(10) in fundamental-weight coordinates (Z^5); P5-dominant: a_1..a_4 >= 0, a_5 in Z (no box)",
    "dot_action": "w . lambda = w(lambda + rho) - rho; rho = (1,1,1,1,1); exact integer Weyl group of order 1920 generated by simple reflections",
    "bwb_policy": "PROVEN_COMPUTER_ASSISTED_MODULO[Borel-Weil-Bott] for every cohomology statement; native Weyl computations do not remove the dependency (AD-83 default)",
    "categories": {"C_irr": "irreducible homogeneous bundles E_lambda, lambda P5-dominant", "C_ext": "finite iterated extensions of C_irr objects (P5-modules); Ext data recorded", "C_sum": "finite direct sums (multiplicity accounting only, never family evidence, AD-81 default)", "C_label": "objects generated by registered native labels (S86 og-native-86 tuples) and their extensions"},
    "family_space": "F = Hom_Spin(10)(S+, H^q(OG+, E)); dim F is a theorem output, never a search bound",
    "rule38": ["euler_characteristic", "virtual_index", "sector_dimension", "dim_F"],
}

# ------------------------------------------------------------------------------------------------ author decisions (T6028)
AD_NEW = [
    ("AD-65", "NOT YET", "do not adopt P*", False), ("AD-66", "YES", "split X_TENSOR^alg and X_TENSOR^Lorentz", False),
    ("AD-67", "YES", "filtration / associated graded is a native intermediate; no automatic gauge / Higgs claim", False),
    ("AD-68", "YES", "investigate the full native OG+ homogeneous category symbolically", False),
    ("AD-69", "YES", "continue and expand building-based gauge investigation", False),
    ("AD-70", "NOT YET", "do not adopt NPU, FSB or MAX_INSTABILITY; common SELECTION_ROLE tag for bookkeeping only", False),
    ("AD-71", "YES", "genuinely P*-driven flow and representative-independence certificates", False),
    ("AD-72", "YES", "exact comparator v2", False), ("AD-73", "YES", "distinguish object construction from predicate / theorem derivation", False),
    ("AD-74", "YES", "common model interpreting every premise, including fields / principles", False),
    ("AD-75", "NO", "D-STRAT subordinate unless a direct dependency is proved; at most five compute tasks", False),
]
AD_PENDING = [
    ("AD-76", "YES (default)", "X23a is the AD-2 definition and part of B as a definition / base-language item only; run Variant A and Variant B"),
    ("AD-77", "YES (default)", "SM Yukawa target requires a separate flow-produced scalar doublet; otherwise NOT_DERIVED; W-internal trilinears reported separately"),
]
AD_PROPOSED = [
    ("AD-78", "YES", "general A1-edge transitivity theorem required independently of sampled conjugating elements"),
    ("AD-79", "YES", "L2 requires a proof object or a checked universal soundness theorem for every registered construction"),
    ("AD-80", "YES", "every imported X10/X22/X23b result retains its exact source scope including I86"),
    ("AD-81", "YES", "arbitrary finite direct sums excluded as evidence for geometric family generation"),
    ("AD-82", "YES", "U(1) normalisation fixed by the native primitive lattice before comparison"),
    ("AD-83", "YES", "BWB computations remain MODULO[Borel-Weil-Bott]"),
    ("AD-84", "YES", "SM_STRUCT_DERIVED_OVER[I88] requires every structural output from B88 alone"),
    ("AD-85", "YES", "NEW (Session 88): apply the AD-66 alg / Lorentz split uniformly to every field atom (SEL_B, X_TENSOR_SECT); until answered the STRICT reading governs the terminal"),
]
AUTHOR_DECISIONS = {
    "session": 88, "date": "2026-12-18", "status": "AD-65..AD-75 ANSWERED_LOCKED; AD-76/77 DEFAULT_PENDING; AD-78..AD-85 PROPOSED",
    "source": "docs/prompts/SESSION88_PROMPT_T6021-T6190.md section 2 (author answers of 18 Dec 2026, verbatim summary)",
    "carried": "AD-1..AD-64 carried unchanged (AD-41 strict; AD-47, AD-51, AD-57, AD-64 NOT YET; AD-52..56 and AD-58..63 YES).",
    "decisions": [{"id": i, "answer": a, "consequence": c, "status": "ANSWERED_LOCKED", "adopts_premise": p} for i, a, c, p in AD_NEW]
    + [{"id": i, "answer": a, "consequence": c, "status": "DEFAULT_PENDING", "adopts_premise": False} for i, a, c in AD_PENDING]
    + [{"id": i, "default": a, "question": c, "status": "PROPOSED_NOT_BINDING", "adopts_premise": False} for i, a, c in AD_PROPOSED],
    "note": "No premise is adopted by Session 88. Defaults are never represented as author-confirmed answers.",
}


def tasks():
    txt = PROMPT.read_text()
    out = []
    for m in re.finditer(r"\*\*T(\d{4}) — (★ )?(.+?)\.\*\*", txt):
        out.append({"task": int(m.group(1)), "star": bool(m.group(2)), "title": m.group(3).strip()})
    assert len(out) == 170 and [t["task"] for t in out] == list(range(6021, 6191)), len(out)
    blocks = [("A", 6021, 6035), ("B", 6036, 6066), ("C", 6067, 6094), ("D", 6095, 6109), ("E", 6110, 6133), ("F", 6134, 6164), ("G", 6165, 6180), ("H", 6181, 6190)]
    for t in out:
        b = next(b for b, lo, hi in blocks if lo <= t["task"] <= hi)
        t["block"] = b
        lo = next(lo for bb, lo, hi in blocks if bb == b)
        deps = []
        if b != "A":
            deps.append(6035)  # every result follows the preregistration commit
        if t["task"] > lo:
            deps.append(t["task"] - 1) if b in ("A", "H") else None
        t["deps"] = sorted(set(deps))
    extra = {6040: [6036, 6037, 6039], 6041: [6040], 6042: [6041], 6043: [6042], 6045: [6041], 6064: [6045, 6043], 6075: [6042, 6072, 6074], 6076: [6075], 6077: [6076],
             6104: [6087], 6113: [6032], 6146: [6145], 6147: [6146], 6168: [6064, 6094, 6109, 6133, 6164, 6167], 6170: [6033, 6168], 6185: [6184]}
    for t in out:
        t["deps"] = sorted(set(t["deps"] + extra.get(t["task"], [])))
    return out


def main():
    PR.mkdir(parents=True, exist_ok=True)
    objs = {"PR-B88": PR_B88, "PR-SEM88": PR_SEM88, "PR-GATE-23": PR_GATE_23, "PR-FLOW88": PR_FLOW88, "PR-CMP88": PR_CMP88, "PR-GR88": PR_GR88, "PR-FAM88": PR_FAM88}
    hashes = {}
    for k, o in objs.items():
        (PR / f"{k}.json").write_text(json.dumps(o, indent=1, ensure_ascii=False) + "\n")
        hashes[k] = sha(o)
    T = tasks()
    (PR / "TASK_LEDGER_S88.json").write_text(json.dumps(T, indent=1, ensure_ascii=False) + "\n")
    # DAG acyclicity
    ids = {t["task"] for t in T}
    for t in T:
        assert all(d in ids and d < t["task"] for d in t["deps"]), t
    (ROOT / "docs/audit/AUTHOR_DECISIONS_S88.json").write_text(json.dumps(AUTHOR_DECISIONS, indent=1, ensure_ascii=False) + "\n")
    ledger = {"session": 88, "tasks": "T6021-T6190", "n_tasks": len(T), "n_star": sum(t["star"] for t in T), "next_pointer": "T6191", "pr_hashes": hashes,
              "prompt_sha256": hashlib.sha256(PROMPT.read_bytes()).hexdigest(), "rules_hash": sha(PR_GATE_23["rules"]), "atoms_hash": sha(PR_SEM88["atoms"]),
              "target_table_hash": sha(TARGET), "dag": "every dependency precedes its task; all result tasks depend on T6035 (preregistration commit)"}
    (ROOT / "docs/audit/TASK6021_PLUS_PREREGISTRATION_LEDGER.json").write_text(json.dumps(ledger, indent=1) + "\n")
    print(json.dumps({"tasks": len(T), "star": ledger["n_star"], **hashes}, indent=1))


if __name__ == "__main__":
    main()
