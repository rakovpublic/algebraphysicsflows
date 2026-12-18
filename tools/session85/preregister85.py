#!/usr/bin/env python3
"""Session 85 preregistration writer (T5511-T5525). Administrative only: parses the verbatim prompt for the 170 task titles and stars, writes the
author-decision file AUTHOR_DECISIONS_S85.json, the predating-quote register (verbatim paragraphs with blob, paragraph index and XML byte offset), the frozen
registers PR-I85, PR-T85, PR-CX85, PR-S85, PR-M85, PR-E85, PR-F85, PR-NUM-5, PR-SST-85, PR-GATE-20, the preflight snapshot, the task ledger with the
dependency DAG, and their hashes. It computes no mathematics and reads no Session 85 result (none exists when it runs)."""
import hashlib, html, json, re, subprocess, zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
PR = ROOT / "docs/audit/evidence/session85/preregistration"; PR.mkdir(parents=True, exist_ok=True)
PROMPT = ROOT / "docs/prompts/SESSION85_PROMPT_T5511-T5680.md"
def sha(p): return hashlib.sha256(Path(p).read_bytes()).hexdigest()
def git(*a): return subprocess.run(["git", *a], cwd=ROOT, capture_output=True, text=True).stdout.strip()
def dump(name, obj, where=PR): p = where / name; p.write_text(json.dumps(obj, indent=1, ensure_ascii=False) + "\n", encoding="utf-8"); return p
text = PROMPT.read_text(encoding="utf-8")

# ------------------------------------------------------------------ T5520: AD-52..AD-57 verbatim (prompt section 2, LOCKED)
ad = {}
for m in re.finditer(r"^\| \*\*(AD-\d+)\*\* \| (.*?) \| (.*?) \|\s*$", text, re.M): ad[m.group(1)] = (m.group(2).strip(), m.group(3).strip())
assert sorted(ad, key=lambda s: int(s[3:])) == ["AD-52", "AD-53", "AD-54", "AD-55", "AD-56", "AD-57"], sorted(ad)
decisions = []
for k in sorted(ad, key=lambda s: int(s[3:])):
    q, d = ad[k]; rec = {"id": k, "question": q, "decision_verbatim": d, "locked": True, "answer": "NOT YET" if k == "AD-57" else "YES"}
    if k == "AD-57": rec["adopted"] = False
    decisions.append(rec)
(ROOT / "docs/audit/AUTHOR_DECISIONS_S85.json").write_text(json.dumps({"session": 85, "date": "2026-12-18", "status": "ANSWERED_LOCKED",
    "source": "docs/prompts/SESSION85_PROMPT_T5511-T5680.md section 2 (author-approved, locked)",
    "carried": "AD-1..AD-51 unchanged; AD-41 strict; AD-47 NOT YET; AD-51 NOT YET; S3 frozen (AD-38)", "decisions": decisions,
    "note": "Investigation / governance decisions only. None adopts a physical, algebraic or selection premise. HC unchanged (AD-54). Next AD number: AD-58."},
    indent=2, ensure_ascii=False) + "\n", encoding="utf-8")

# ------------------------------------------------------------------ predating quotes (T5526 inputs; verbatim, frozen before any Stream T result)
def paras(f):
    x = zipfile.ZipFile(ROOT / f).read("word/document.xml").decode("utf-8"); out = []
    for m in re.finditer(r"<w:p[ >].*?</w:p>", x, re.S):
        t = html.unescape("".join(re.findall(r"<w:t[^>]*>(.*?)</w:t>", m.group(0), re.S)))
        if t.strip(): out.append((m.start(), t))
    return out
BLOB = {f: git("hash-object", f) for f in ("CCDR_v7_10_EN.docx", "Synthesis_v3_9_EN.docx")}
QSEL = {"CCDR_v7_10_EN.docx": {17: "s1.1 heading", 18: "s1.1 single rule", 19: "s1.1 chi_k definition", 20: "s1.1 V k-dimensional SPATIAL, [G_k] = L^(k-2)", 21: "s1.1 S_total decomposition intro",
        22: "s1.1 S_total with d^k x", 23: "s1.1 W_4 vanishes; W_k for k >= 5", 25: "s1.2 locality and asynchrony", 26: "s1.2 local events", 27: "s1.2 reductions k -> k-1 completed/ongoing",
        50: "s3.1 heading", 51: "s3.1 k -> k-1 in V_k", 52: "s3.1 trigger with d^(k-1)x dt", 55: "s3.2 5 -> 4 (4+1D bulk)", 56: "s3.2 Weyl term", 57: "s3.2 chi_5 with d^4 x",
        58: "s3.2 'G_5 of dimension L^3 and A_4D of dimension L^4 ... dimensionless'", 61: "s3.3 G_5 ~ G_4/k_RS (stated G_k matching)",
        67: "s3.6 statement", 68: "s3.6 I_k(V) = A_{k-1}/V_k^{(k-1)/k}", 69: "s3.6 round sphere", 113: "s3.7 scope; residual directions relax to isotropic",
        114: "s3.7.1 heading", 115: "s3.7.1 scalar trigger; isotropic omission harmless", 116: "s3.7.1 one spatial direction removed; fold address (n_k, eps_k)",
        117: "s3.7.1 induced metric h_ab", 118: "s3.7.1 interior side KK", 120: "s3.7.2 least-occupancy statement", 121: "s3.7.2 directional occupancy",
        122: "s3.7.2 U_a formula", 123: "s3.7.2 omega_a = a-a component of normalised M_ab", 124: "s3.7.2 n_k = e_a*, a* = argmin_a U_a",
        125: "s3.7.2 bridging proposition (c_g > 0, OP19)", 126: "s3.7.2 I_{k-1}(fold a)", 127: "s3.7.2 slab limit", 128: "s3.7.2 argmin equality", 129: "s3.7.2 OP19",
        130: "s3.7.2 consistency with trigger", 131: "s3.7.2 ordering of folds over the cascade", 149: "OP19", 150: "OP20", 155: "s4.1 cascade N -> ... -> 4",
        166: "s4.5 r_k, L_k", 167: "s4.5 P_presence", 168: "s4.5 exponent k-4", 170: "s4.5 E[n_peaks]", 663: "OP7 asynchronous simulator"},
    "Synthesis_v3_9_EN.docx": {653: "s21.9.1 scalar trigger (Synthesis)", 655: "s21.9.2 least occupancy (Synthesis)"}}
quotes = []
for f, sel in QSEL.items():
    P = paras(f)
    for i, lab in sel.items():
        off, t = P[i]; quotes.append({"source": f, "blob": BLOB[f], "paragraph_index": i, "xml_byte_offset": off, "label": lab, "text": t})
dump("PREDATING_QUOTES_S85.json", {"session": 85, "task": "T5522/T5526", "rule": "verbatim w:p paragraphs of word/document.xml (non-empty, 0-based), XML byte offset of the <w:p> start; no paraphrase (rule 24, section 6.3)",
    "searched_absent": {"terms": ["re-trigger", "retrigger", "L_c", "chi'", "G_k = L_c G_{k-1}", "U_ab", "Jacobian", "F_k flow", "one dimension at a time"],
        "result_in_CCDR_v7_10": "recorded by stream-t (T5526) from the same paragraph list"}, "quotes": quotes})

# ------------------------------------------------------------------ PR-I85 (T5521)
I85 = {"register": "PR-I85", "task": "T5521", "base": "I84 (PR-I84, Session 84) by hash", "pr_i84_sha256": sha(ROOT / "docs/audit/evidence/session84/preregistration/PR-I84.json") if (ROOT / "docs/audit/evidence/session84/preregistration/PR-I84.json").exists() else "absent",
 "items": {
  "11": {"name": "Stream T formal models", "tag": "NATIVE_OBJECTS_ONLY_FOR_chi_k_U_a_omega_a_M_ab_I_k_Gk_fold_address",
         "native": ["chi_k (s1.1 para 19, s3.1 para 52)", "U_a (s3.7.2 para 122)", "omega_a = a-a component of normalised M_ab (para 123)", "M_ab = <(dx_a)(dx_b)>_content (para 123)",
                    "I_k (s3.6 para 68), I_{k-1}(fold a) (para 126)", "G_k matching: G_5 ~ G_4/k_RS (s3.3 para 61)", "fold address (n_k^fold, eps_k) (s3.7.1 para 116)"],
         "declared_readings_not_native": ["U_hat_ab (covariant occupancy completion)", "F_k (flow)", "J_k (Jacobian)", "rank-n projection rule", "post-fold update (U-RESTRICT, U-RECOMPUTE, U-ISO-RELAX)", "L_c in {l_fold, 2 l_fold, pi l_fold}"],
         "models": "rational boxes d = 2..6, ellipsoids (exact second moments a_i^2/(d+2)), products (disc x interval), finite simplicial regions; densities rho and W_k as exact data (rho = 1, W_k = 0 for k_st <= 4 per para 23; W_k a declared rational constant otherwise)"},
  "12": {"name": "U85-CX", "frozen_in": "PR-CX85"},
  "13": {"name": "moment maps", "frozen_in": "PR-S85 (compact forms declared, EXTERNAL)"},
  "14": {"name": "derived incidence", "frozen_in": "PR-S85 (Buchsbaum-Eisenbud Pfaffian resolution of the Grassmannian cone, Koszul/Tor on star spans)"},
  "15": {"name": "highest-weight data", "frozen_in": "PR-M85 (D5 from the native root data roots(1); E6/E7/E8 roots(2..4))"},
  "16": {"name": "tensor categories", "frozen_in": "PR-M85"}, "17": {"name": "quivers", "frozen_in": "PR-M85"}, "18": {"name": "K-theory", "frozen_in": "PR-M85"},
  "19": {"name": "filtrations", "rule": "exist only if Stream T derives a native reduction filtration with event ranks (T5587 waits for T5540)"},
  "20": {"name": "principal bundles", "frozen_in": "PR-E85"}, "21": {"name": "bordism", "frozen_in": "PR-E85"},
  "22": {"name": "proof-assistant certificates", "rule": "checker only (AD-55); Lean 4 availability tested in T5655; if absent BLOCKED_WITH_EXACT_REASON with checker-ready sources in formal/session85/"}},
 "frozen_external_inputs": {
   "compact_forms": [{"id": "H-STD", "group": "U(5) on C^5", "form": "standard Hermitian <x,y> = sum conj(x_i) y_i in the frozen e_1..e_5 basis", "tag": "EXTERNAL"},
                     {"id": "H-DIAG12345", "group": "U(5) on C^5", "form": "<x,y> = sum i * conj(x_i) y_i (i = 1..5)", "tag": "EXTERNAL", "purpose": "compact-form dependence test"},
                     {"id": "H-SPIN", "group": "Spin(10) on S+ (Lambda^even C^5 model)", "form": "standard Hermitian form on the 16 even basis monomials", "tag": "EXTERNAL"}],
   "fibre_functors": [{"id": "FF-FORGET", "description": "forgetful functor of the concrete native modules (they are subspaces of C^16, C^10, C^32)", "tag": "NATIVE_CANDIDATE (tested T5582)"},
                      {"id": "FF-RES-GPP", "description": "restriction to the S84 native stabiliser g'' (13-dim) then forget", "tag": "EXTERNAL"}],
   "quiver_dimension_vectors": [{"id": "DV-ONES", "vector": "(1,...,1) on the six vertices", "tag": "EXTERNAL"}, {"id": "DV-DIM", "vector": "irrep dimensions of the vertices", "tag": "EXTERNAL"}],
   "stability_parameters": [{"id": "THETA-ZERO", "theta": "0", "tag": "EXTERNAL"}],
   "ktheory_spaces": [{"id": "OGP", "space": "OG+(5,10) = Spin(10)/P5 (pure spinors of S+)", "tag": "NATIVE (vertex labels are pure spinors)"}, {"id": "GR25", "space": "Gr(2,5) = SL5/P2", "tag": "EXTERNAL"},
                      {"id": "FL-D5-B", "space": "full flag Spin(10)/B", "tag": "EXTERNAL"}],
   "ktheory_twists": [{"id": "OGP-O(m)", "bundle": "O(m) on OG+ (m = -10..10), spin structure from K = O(-8)", "tag": "EXTERNAL"}, {"id": "GR25-O(m)", "bundle": "O(m) on Gr(2,5), K = O(-5)", "tag": "EXTERNAL"}],
   "bordism_structures": [{"id": "SPIN", "tag": "EXTERNAL"}, {"id": "SPIN-Z4", "tag": "EXTERNAL (S82 premise)"}]}}

# ------------------------------------------------------------------ PR-T85 (T5522): Stream T readings, models, competing outcomes, decision rule
T85 = {"register": "PR-T85", "task": "T5522", "rule": "rule 18: every formalisation choice is a declared reading registered here before evaluation; rule 24: only chi_k, U_a, omega_a, M_ab, I_k, G_k matching and (n_k, eps_k) are source-native",
 "conventions": {"K-ST": {"primary": True, "spatial_dim": "d = k_st - 1", "basis": "AD-53; s1.1 [G_k] = L^(k-2); s3.2 '4+1D bulk V_5'"}, "K-SP": {"primary": False, "spatial_dim": "d = k", "basis": "s1.1 'V is a k-dimensional spatial region'; s3.6 I_k exponent"}},
 "selectors": {
   "S-FRAME": {"status": "VERBATIM (para 124)", "construction": "a* = argmin_a U_a in the given orthonormal frame; U_a = S_total * omega_a with omega_a = M_aa / tr M (normalised: fractions sum to 1); uniform density rho = 1"},
   "S-EIG-U": {"status": "DECLARED_COMPLETION (not source)", "construction": "U_hat_ab = S_total * M_ab / tr M (content-weighted covariant completion); E_coll = lowest eigenspace"},
   "S-EIG-M": {"status": "DECLARED_READING (native M_ab used as selector; not source rule)", "construction": "E_coll = lowest eigenspace of M_ab"},
   "S-ISO": {"status": "VERBATIM-SUPPORTED (para 126/128, equivalence conditional on OP19)", "construction": "minimise I_{d-1}(fold a) = A(dV')/V'^{(d-2)/(d-1)}, V' = region with axis a removed (box: remaining extents; ellipsoid: remaining semi-axes)"},
   "S-AV": {"status": "VERBATIM-SUPPORTED (para 127 'plain area-to-volume intuition')", "construction": "minimise A(dV')/V'"},
   "S-BLOCK": {"status": "DECLARED_READING", "construction": "minimise I over fixed-size subsets of n axes (residual box of d - n extents), n = 1..d-2"}},
 "multiplicities": {"N-DEG-U": "multiplicity of the lowest eigenvalue of U_hat_ab", "N-DEG-M": "multiplicity of the lowest eigenvalue of M_ab", "N-THR": "number of extents below a declared external scale l_c in {2, 5, 50} at trigger (= n_large)",
   "N-RETRIG": "number of successive one-step trigger events under a declared update and matching", "N-ENC": "codimension of the encoding boundary in the region", "N-GEOM": "rank(E_coll) only where a collapse distribution is independently defined; otherwise UNDEFINED",
   "N-LARGE": "large spatial extents lost in one event (threshold reading)", "separate_fields": ["n_enc", "n_geom", "n_large", "n_retrig", "N_events", "n_peaks"]},
 "matching": {"L_c": {"LC-1": "l_fold", "LC-2": "2 l_fold", "LC-PI": "pi l_fold (pi enclosed in [314159265358979/10^14, 314159265358980/10^14])", "LC-RS": "constant external length 1/k_RS (s3.3 para 61 G_5 ~ G_4/k_RS)"},
   "entropy": {"S-CONS": "S_total conserved through the step", "S-LOSS": "S' = (1 - delta) S with delta in [0, 1/2] (bounded loss)"},
   "re_trigger_expression": "chi'_{k-1} = S / [A(dV')/(4 G_{k-1})] with G_k = L_c G_{k-1} and chi_k = 1  =>  chi' = A(dV) / (L_c A(dV')) (derived from para 19 under S-CONS and the matching reading; NOT verbatim)"},
 "updates": {"U-NONE": "only the first step is defined", "U-RESTRICT": "restrict U / M to the quotient (drop the folded row/column) [CONDITIONAL_ON_PRINCIPLE]",
   "U-RECOMPUTE": "recompute M and the region from the successor region [CONDITIONAL_ON_PRINCIPLE]", "U-ISO-RELAX": "residual directions relax to isotropy (s3.7 para 113 verbatim sentence) [VERBATIM-SUPPORTED, tested for consistency with para 131]"},
 "model_families": {
   "BOX": "axis-aligned boxes, d = 2..6, extents nondecreasing tuples from G = {1, 2, 3, 4, 6, 9, 100} (all multisets), plus named (1,2,100), (1,2,4), (1,1,1), (1,1,2), (1,2,2)",
   "BOX-ROT": "box (1,2,3) and (1,1,2) rotated by the Pythagorean rotation (cos, sin) = (3/5, 4/5) in the (e1, e2) plane (frame-dependence test)",
   "ELL3": "ellipsoids d = 3 with semi-axes from G (all multisets); residual ellipse perimeter by the Gauss-Kummer series with rational tail bound",
   "ELL-HI": "ellipsoids d = 4..6: second moments only (S-EIG, S-FRAME, N-DEG); S-ISO/S-AV surface areas: no closed form, recorded as an exact gap unless certified",
   "PROD": "disc(R) x interval(h) and disc x disc products with rational R, h in G", "SIMP": "simplices with vertices {0, e1, e2}, {0, 2e1, e2}, {0, e1, e2, e3}, {0, 3e1, e2, e3}; non-convex L-shaped union of three unit squares (as 6 triangles)",
   "FIELD": "declared position-dependent readings for TT-4/TT-5: constant field (box), contact field M(x) = I + n n^T with n = (-y, 0, 1), radial line field on an annulus"},
 "decision_rule_overall_label": [
   "R1 N_DERIVED iff n_geom is an OUTPUT (computed from the state by a defined collapse distribution) and is the same for every predating-compatible reading; a reading whose selector codomain is single directions fixes n_geom = 1 as an INPUT and cannot count toward N_DERIVED (prompt section 0: n must be an output).",
   "R2 N_READING_DEPENDENT iff two predating-compatible readings (VERBATIM or VERBATIM-SUPPORTED) yield different defined n_geom outputs.",
   "R3 N_PRESCRIBED_ONLY iff the predating content fixes a one-direction step (fold address n_k a single unit vector) and every n_geom != 1 arises only under DECLARED completion readings.",
   "R4 BLOCKED_WITH_EXACT_REASON otherwise."],
 "tt_component_rule": "TT_DERIVED[reading] only if invariant over all predating-compatible readings or fixed verbatim; TT_PRESCRIBED_ONLY when fixed by definition not mechanism; TT_READING_DEPENDENT when declared readings differ; TT_UNDERDETERMINED when the model data do not decide; TT_BLOCKED when a needed object is absent.",
 "expected_competing_outcomes": {"TT-1": ["trigger determines E_coll", "trigger is dimension-count-blind (determines neither E_coll nor n)"],
   "TT-2": ["S-FRAME = S-EIG-M for all models", "frame dependence on rotated boxes"], "TT-3": ["n_geom = 1 derived", "n = 1 prescribed only", "reading-dependent n"],
   "TT-4": ["geometric quotient always exists", "only fibrewise quotient in general (integrability / leaf-space obstruction)"], "TT-5": ["local quotients glue", "gluing obstructed for independent patch data"],
   "TT-6": ["proved map E_coll -> Pi", "conditional on D_FOLD / exact blocker"]},
 "pi_enclosure": ["314159265358979/100000000000000", "314159265358980/100000000000000"]}

# ------------------------------------------------------------------ PR-CX85 (T5523): U85-CX
CX85 = {"register": "PR-CX85", "task": "T5523/T5561", "model": "Lambda^even C^5 spinor model of Session84Base (cross-validated against native annihilators); chart 0: p = exp(omega) . 1 (omega in Lambda^2 Q(i)^5); chart beta: p = g_beta exp(omega) . 1 with g_beta the Clifford element gamma_1 gamma_2 (maps 1 to a multiple of e_12)",
 "edges": "A1 pairs: dim(L_x cap L_y) = 3 (modelAdj), computed for all vertex pairs", "simplices": "cliques of the A1 graph (flag complex)",
 "complexes": {
   "CX-LINE4": {"chart": 0, "omega": ["0", "e12", "2 e12", "3 e12"], "class": "A3-everywhere"},
   "CX-PLANE": {"chart": 0, "omega": ["0", "e12", "e13", "e12 + e13"], "class": "mixed (plane star)"},
   "CX-TWOLINE": {"chart": 0, "omega": ["0", "e12", "e34", "2 e12"], "class": "mixed (two-line star at 0)"},
   "CX-C4": {"chart": 0, "omega": ["0", "e12", "e12 + e34", "e34"], "class": "4-cycle (no diagonals)"},
   "CX-C6": {"chart": 0, "omega": ["0", "e12", "e12 + e34", "e12 + e34 + e15", "e34 + e15", "e15"], "class": "6-cycle candidate (edges computed)"},
   "CX-C4-REF": {"chart": 0, "omega": ["0", "e12/2", "e12", "e12 + e34/2", "e12 + e34", "e12/2 + e34", "e34", "e34/2"], "class": "refinement of CX-C4 (edge midpoints)"},
   "CX-LINE4-REF": {"chart": 0, "omega": ["0", "e12/2", "e12", "3 e12/2", "2 e12", "5 e12/2", "3 e12"], "class": "refinement of CX-LINE4"},
   "CX-PL": {"chart": 0, "omega": ["0", "e12", "e13", "e14"], "class": "l ^ L (P4-type pencil) star"},
   "CX-2CH": {"charts": [0, "beta"], "vertices": "chart-0 vertices 0, e12, e12 + e34, e34 and chart-beta vertices obtained as g_beta exp(omega') . 1 for omega' in {0, e34, e35}", "class": "two-chart complex; loops through both charts"},
   "CX-MIX": {"chart": 0, "omega": ["0", "e12", "2 e12", "e13", "e12 + e13", "e45"], "class": "mixed complex: A3 and non-A3 vertices"}},
 "bounds": {"max_vertices": 12, "field": "Q(i)", "coefficients": "{-1, 0, 1, 1/2, 2, 3}"}, "census_fields": ["#vertices", "#A1 edges", "#triangles", "#A3 vertices", "#cycles (first Betti number of the graph)", "sha48"]}

# ------------------------------------------------------------------ PR-S85 (T5523): selection inputs
S85 = {"register": "PR-S85", "task": "T5523", "moment_map": {"action": "U(5) on configurations of 2-planes M_i in C^5 (Pluecker points of decomposable u_i)", "formula": "mu = sum_i (P_{M_i} - (2/5) I) with P the H-orthogonal projector",
   "norm": "Frobenius norm of the H-self-adjoint matrix", "compact_forms": ["H-STD", "H-DIAG12345"], "spin_action": "Spin(10) on P(S+)^n: mu_y(X_ab) = <y, gamma_a gamma_b y>/<y, y>, H-SPIN",
   "test_universe": "U83 T_nat stars (Session 83 models, reused by hash) and U85-CX vertex stars", "comparison": "S83 native A3 (equal annihilator intersections) and LINE (rank{p, y_i} = 2)"},
 "derived_incidence": {"ambient": "A = Lambda^2 C^5 (big-cell chart at the centre)", "D": "decomposable cone u ^ u = 0 (Pfaffian ideal, Buchsbaum-Eisenbud resolution R <- R(-2)^5 <- R(-3)^5 <- R(-5))", "W": "star span span{u_i}",
   "Tor": "Tor_i^R(R/I_D, R/I_W) = H_i(BE complex restricted to W), graded dimensions in degrees 0..8", "scheme": "restricted Pluecker quadrics on W: rank, reducedness (binary forms exact)", "pointwise_derived_tangent": "H0 = T_u D cap W, H1 = A/(T_u D + W) at each label"},
 "descent": "on U85-CX: A3 line field l_x = span of star differences; compatibility on edges; refinement invariance on the refinement pairs"}

# ------------------------------------------------------------------ PR-M85, PR-NUM-5 (T5523)
M85 = {"register": "PR-M85", "task": "T5523", "highest_weight": "Freudenthal multiplicity formula on the native Cartan matrices (D5 = roots(1)); modules S+, S-, V, Lambda^2 V, Lambda^3 V; tensor products by Brauer-Klimyk peeling",
 "levi_lM": "the Levi subalgebras of D5 of dimension 13 (the S84 native stabiliser g'' dimension); every Levi of that dimension is reported, no SM labels",
 "category": "C = tensor category generated by native S+, S-, V and the native Clifford maps (Session 81 M, N); tests: rigidity, abelian semisimplicity, Lie algebra of tensor automorphisms of FF-FORGET (stabiliser of the Clifford tensor and the metric)",
 "quiver": "vertices = l_M irreducible summands of S+; arrows i -> j = multiplicity of W_j in (g/l_M) (x) W_i (native root vectors); Euler form and its definiteness",
 "ktheory": "K_G^0(G/P) = R(P) (rank |W|/|W_L| over R(G)), K^1 = 0; Dirac indices via Borel-Weil-Bott on OGP-O(m) and GR25-O(m); kernels of both chiralities from the BWB cohomology degree",
 "dimension_vectors": ["DV-ONES", "DV-DIM"], "fibre_functors": ["FF-FORGET", "FF-RES-GPP"], "iso_carrier": "native carriers over U85-CX: C0(K; S+) = S+ (x) C^V (isotypic, sites) versus native non-isotypic carriers S+ + S- (Clifford module)"}
NUM5 = {"register": "PR-NUM-5", "task": "T5523/T5595", "rule": "freeze the new integers produced by Session 85 operations in this order before their values are computed; entries equal to 3 are then tested for a native carrier S+ (x) C^3 (rule 21)",
 "entries": ["N5-1 #Levi of dim 13 in D5", "N5-2 #irreducible l_M summands of S+", "N5-3 #quiver arrows", "N5-4 rank_R(G) K_G(OG+)", "N5-5 rank_R(G) K_G(Gr(2,5))", "N5-6 index of the untwisted Dirac operator on OG+",
             "N5-7 dim Tor_1 generator space at an A3 star", "N5-8 #U85-CX complexes", "N5-9 |Z_W(w)| for the regular order-5 element of W(E8)", "N5-10 #reflections of that group", "N5-11 rank of the k = 4 ambiguous map", "N5-12 dim of tensor-automorphism Lie algebra"]}
E85 = {"register": "PR-E85", "task": "T5523", "trivialisations": "vertex parabolics P_x = Stab(p_x) in Spin(10, C) acting on the Lambda^even model", "transition_rule": "chart transporter g^alpha_xy = g_alpha exp((omega_y - omega_x) ^) g_alpha^-1 for an edge whose endpoints lie in chart alpha",
 "edge_chart_assignment": ["ASSIGN-0: every edge of CX-2CH contained in chart 0 uses chart 0", "ASSIGN-BETA: edges in both charts use chart beta"], "holonomy": "loop products at the base vertex; unipotency, log, Lie algebra generated, dimension",
 "bordism": ["SPIN", "SPIN-Z4"], "rule_20": "single-chart loops are coboundaries and support no verdict", "rule_22": "a connection is a gauge field only with bundle, structure group, transformation law and curvature on a multi-chart universe"}
F85 = {"register": "PR-F85", "task": "T5523", "k4": "re-test the S84 ambiguous k = 4 candidate by the surjectivity criterion ad e : g(0,0) -> g(1,2) at integer points, ranks over F_p for p in {2^31-1, 1000003, 998244353} and exact rational lift at the same point",
 "k5": "E8 root data roots(4): degrees from heights, Coxeter element c = s_1...s_8, w = c^6, centraliser Z_W(w) by exhaustive search over root pairs, reflections on the zeta_5-eigenspace (rank(z - 1) = 4), Kac coordinates of the height grading versus the mark-5 node grading",
 "labels_after": "Shephard-Todd G16 (order 600, degrees 20, 30) consulted only after the native computation"}
SST = {"register": "PR-SST-85", "task": "T5524", "statement_parts": ["HC and T_pre with blobs", "I85 hash", "Part I: CCDR_DIMENSIONAL_TRANSITION_THEOREM status (TT-1..TT-6 per reading, overall label)", "Part II: R85 with three-column counting against R84",
   "derivation chain S1-S11 (S6 split count / completeW / align)", "entailment necessity on the v20 antichain", "non-claims"], "counting_columns": ["evidence_change", "scope_change", "relabel"]}
GATE = {"register": "PR-GATE-20", "task": "T5524", "schema": "v19 plus node CCDR_DIMENSIONAL_TRANSITION (cells TT-1..TT-6 x readings), firewalled from HC (no edge from the node into HC or any HC-dependent node); nodes I85, U85-CX, ISO_CARRIER, R85, SST-85",
 "one_status_per_cell": True, "counting_fields": ["evidence_change", "scope_change", "relabel"]}

# ------------------------------------------------------------------ preflight snapshot (T5511-T5513)
PF = {"task": "T5511-T5513", "public_head": git("rev-parse", "gh/ccdr-derivation-audit"), "public_parent": git("log", "-1", "--format=%P", "gh/ccdr-derivation-audit"), "public_tree": git("log", "-1", "--format=%T", "gh/ccdr-derivation-audit"),
 "s84_tip": git("rev-parse", "1bb59aba"), "s84_tree": git("log", "-1", "--format=%T", "1bb59aba"), "ninth_squash_diff": {"paths_differing": len(git("diff", "--name-only", "1bb59aba", "gh/ccdr-derivation-audit").split()),
   "mode_only": git("diff", "--summary", "1bb59aba", "gh/ccdr-derivation-audit").count("mode change"), "name_status_non_M": git("diff", "--name-status", "1bb59aba", "gh/ccdr-derivation-audit").splitlines().__len__()},
 "bundle_refs": {r: git("rev-parse", r) for r in ("session80", "session81", "session82", "session83", "1bb59aba", "e57abb0e", "42c6a6e9", "76853866")},
 "java": subprocess.run(["java", "-version"], capture_output=True, text=True).stderr.splitlines()[0], "maven": subprocess.run(["mvn", "-v"], capture_output=True, text=True).stdout.splitlines()[0],
 "ops_before": 4372, "graph_v19": [1636, 3756, 97, 0], "task_pointer": "T5511"}

# ------------------------------------------------------------------ task ledger + DAG (T5525)
tasks = []
for m in re.finditer(r"^- \*\*(T(\d{4})) — (★ )?(.*?)\*\*", text, re.M):
    tasks.append({"id": m.group(1), "n": int(m.group(2)), "star": bool(m.group(3)), "title": m.group(4).rstrip(".")})
assert len(tasks) == 170 and tasks[0]["n"] == 5511 and tasks[-1]["n"] == 5680 and len({t["n"] for t in tasks}) == 170
block = lambda n: "A" if n <= 5525 else "B" if n <= 5560 else "C" if n <= 5580 else "D" if n <= 5605 else "E" if n <= 5625 else "F" if n <= 5640 else "G" if n <= 5665 else "H"
for t in tasks: t["block"] = block(t["n"])
E = set()
A = [t["n"] for t in tasks if t["block"] == "A"]
for t in tasks:
    if t["block"] != "A": E.add((5525, t["n"]))
for a, b in zip(A, A[1:]): E.add((a, b))
for b in [5527] + list(range(5528, 5536)): E.add((5526 if b == 5527 else 5527, b))
for a in range(5528, 5536): E.add((a, 5536)); E.add((a, 5537))
for a in range(5531, 5538): E.add((a, 5538))
for a in range(5526, 5540): E.add((a, 5540))
for a in range(5541, 5560): E.add((a, 5560)) if a != 5540 else None
E.add((5540, 5560)); E.add((5561, 5537))
for b in (5566, 5567, 5568, 5569, 5570, 5571, 5590, 5594) + tuple(range(5606, 5614)): E.add((5561, b))
E.add((5540, 5587)); E.add((5607, 5609)); E.add((5627, 5628))
for a in (5540, 5579, 5596, 5597, 5598, 5614, 5626, 5627, 5628): E.add((a, 5641))
for a, b in [(5641, 5642), (5642, 5643), (5643, 5644), (5644, 5645), (5645, 5646), (5646, 5647)]: E.add((a, b))
for a in range(5655, 5660): E.add((5656, a + 1)) if a + 1 > 5656 else None
E.add((5664, 5656))
for t in tasks:
    if t["block"] == "H":
        for g in (5647, 5665): E.add((g, t["n"]))
E = sorted(e for e in E if e[0] != e[1])
# acyclicity
import collections
adj = collections.defaultdict(list); indeg = collections.Counter()
for a, b in E: adj[a].append(b); indeg[b] += 1
q = [t["n"] for t in tasks if indeg[t["n"]] == 0]; seen = 0
while q:
    x = q.pop(); seen += 1
    for y in adj[x]:
        indeg[y] -= 1
        if indeg[y] == 0: q.append(y)
assert seen == 170, "DAG acyclic"
dump("TASK_LEDGER_S85.json", {"session": 85, "count": len(tasks), "stars": sum(t["star"] for t in tasks), "tasks": tasks})
dump("DAG_S85.json", {"session": 85, "edges": E, "count": len(E), "acyclic": True})
files = {"PR-I85.json": I85, "PR-T85.json": T85, "PR-CX85.json": CX85, "PR-S85.json": S85, "PR-M85.json": M85, "PR-E85.json": E85, "PR-F85.json": F85, "PR-NUM-5.json": NUM5, "PR-SST-85.json": SST, "PR-GATE-20.json": GATE, "PREFLIGHT_S85.json": PF}
for n, o in files.items(): dump(n, o)
AUD = ROOT / "docs/audit"
dump("TASK5511_PLUS_I85_INVENTORY.json", I85, AUD); dump("TASK5511_PLUS_TRANSITION_READINGS.json", T85, AUD)
led = {"session": 85, "task": "T5525", "rule": "every register below is committed in S85-PREREG, a strict ancestor of every Session 85 result", "files": {}}
for p in sorted(PR.glob("*.json")) + [ROOT / "docs/audit/AUTHOR_DECISIONS_S85.json", PROMPT, AUD / "ERRATA_S84_IN_S85.md"]:
    if p.exists(): led["files"][str(p.relative_to(ROOT))] = sha(p)
dump("TASK5511_PLUS_PREREGISTRATION_LEDGER.json", led, AUD)
print("tasks", len(tasks), "stars", sum(t["star"] for t in tasks), "dag edges", len(E), "quotes", len(quotes))
