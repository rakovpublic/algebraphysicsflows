"""Session 58 records: writes TASK1391_PLUS_TASK_RECORDS.json, _BLOCKER_REGISTER.json, _FALSIFICATIONS.json and
docs/audit/TASK1391_PLUS_PROOF_DEPENDENCIES.json from one table (single source of truth for statuses)."""
import json, os, sys
ROOT = os.path.abspath(os.path.join(os.path.dirname(__file__), "..", ".."))
HEAD = {"session": 58, "date": "2026-12-14", "input_head": "45fef8cadcbee7d199d1646d0b445011f0732f0d",
        "input_tree": "48703c57a035cc727762f37bd7e26d772dcb29d0", "parent": "4c15dc5054fe6a9ca00bcba58edf0eb1b6b1adec",
        "branch": "ccdr-derivation-audit", "SM": "NOT_DERIVED", "gates_passed": "0/36",
        "six_paths": "P1 OPEN (bridge re-scoped to CONDITIONAL over the adjoined L_sigma; physical gates not passed); P2-P6 OPEN, independent, unchanged",
        "ci": "CI_NOT_RUN", "next_task": "T1421"}
T = "groupimp/src/test/java/mathematics/topology/Task1391PlusSession58Test.java"
C = "groupimp/src/test/java/mathematics/Session58CapabilityExactTest.java"
PY = "tools/test_task1391_plus_independent.py"
P1 = "mathematics.topology.Session58P1Integration"
TASKS = [
 ("T1391", "baseline, provenance and exact scalar extensions", "PROVEN_AND_IMPLEMENTED",
  "Input 45fef8c (tree 48703c5, parent 4c15dc5; Session57 content arrived via 'upd' commits). ExactScalarExtension: canonical Q(sqrt d) with squarefree d, square classes, field-checked embedding of NumberField(Q) elements; no universal sqrt 3.",
  "Q and K = Q[x]/(m), m proved irreducible", "mathematics.structures.ExactScalarExtension; NumberFieldSession58Operations", C, "-", []),
 ("T1392", "gap register", "PROVEN_AND_IMPLEMENTED", "Gap register of the Session57 open nodes mapped to Session58 capabilities (docs/audit/TASK1391_PLUS_GAP_REGISTER.md).", "-", "docs", "-", "-", ["T1391"]),
 ("T1393", "exact matrices over number fields", "PROVEN_AND_IMPLEMENTED",
  "New builder NumberFieldMatrix(K) (142 -> 143): field-checked arithmetic, rank, inverse, kernel, solve, determinant, Weil restriction to Q, intertwiner systems and spanning sets, block assembly.",
  "K number field, n <= 64", "mathematics.analytic.NumberFieldMatrix; algebra.concrete.NumberFieldMatrixAlgebra", C, "Weil restriction identities checked in-test", ["T1391"]),
 ("T1394", "type-dependent bridge extension L_sigma", "PROVEN_AND_IMPLEMENTED",
  "L_sigma = Q(sqrt(-gamma_sigma)) built from the actual J^2 = gamma 1: Q(sqrt 3) on types 2,3 (gamma = -12, -16/3), Q(sqrt 2) on types 1,4 (gamma = -18, -9/8). The field is ADJOINED, not native (native centre K = Q(sqrt gamma)).",
  "all admissible (face, alpha); field adjoined", P1 + ".nativeBridgeExtension58", T, PY + " test_bridge_extension_square_classes", ["T1391", "T1393"]),
 ("T1395", "weights and characters", "PROVEN_AND_IMPLEMENTED",
  "RootSystem: dominant conjugates with reducing-word length, weight multiplicities (Freudenthal + Weyl invariance), character products, congruence classes in P/Q.",
  "simple root systems", "mathematics.structures.RootSystem; RootSystemSession58Operations", C, "Weyl dimension formula cross-check in-test", []),
 ("T1396", "bridge over L_sigma", "CONDITIONAL",
  "Over Q the bridge stays NO_GO. Over L the rescaled Jhat = J/sqrt(-gamma) has Jhat^2 = -1, commutes with colour, Gamma, D0, weak and k and is h-skew. An L-linear bridge preserving the Casimirs exists (80-dimensional solution space, invertible witness), but the colour structure constants differ, so the identification psi must be supplied.",
  "face 5 / 16 at alpha = 3/4 in tests; field L adjoined; psi supplied", P1 + ".nativeBridgeExtension58", T, "-", ["T1394"]),
 ("T1397", "re-scoping of bridge descendants", "CONDITIONAL",
  "Graph node 2 moves NO_GO -> CONDITIONAL with the two new SUPPLIED premises (node 37 L_sigma, node 38 psi); every descendant carries these premises.",
  "P1 graph", P1 + ".p1DerivationGraph58", T, "-", ["T1396"]),
 ("T1398", "graded Clifford modules", "PROVEN_AND_IMPLEMENTED",
  "Graded Clifford module checks over K; on the carrier (D0, H1, H2, H3) generate a 32-dimensional Clifford module with 16-dimensional commutant (not the regular module).",
  "K number field", "mathematics.analytic.NumberFieldSpectralCertificate.clifford", C + "; " + T, "-", ["T1393"]),
 ("T1399", "finite spectral triples over number fields", "PROVEN_AND_IMPLEMENTED", "Even finite spectral triple certificates (self-adjointness w.r.t. supplied form, grading, first order) over K.", "K", "NumberFieldSpectralCertificate.triple", C, "-", ["T1393"]),
 ("T1400", "adjoints and conjugation by antilinear J over K", "PROVEN_AND_IMPLEMENTED", "Adjoint w.r.t. a supplied Hermitian form and conjugation by J = U o (Galois conjugation).", "K with a quadratic automorphism", "NumberFieldSpectralCertificate.adjoint/conjugateByJ", C, "-", ["T1393"]),
 ("T1401", "real structure on the P1 triple", "NO_GO",
  "Scoped: neither Jhat nor Jhat Gamma is a real structure: the order-zero condition fails (6 failures) when the weak generators are in the algebra, so no KO dimension is defined.",
  "face 5 / 4 / 16, alpha = 3/4; linear Jhat", P1 + ".gradedRealSpectralP1", T, "-", ["T1396", "T1400"]),
 ("T1402", "graded real spectral checks on P1", "PROVEN_AND_IMPLEMENTED",
  "Even triple over L on the equal-type carriers (D0 h-self-adjoint, Gamma grading). On mixed carriers D0 is NOT h-self-adjoint. Chirality is internal only: 4D chirality is not established.",
  "faces 5, 16 (equal), 4 (mixed)", P1 + ".gradedRealSpectralP1", T, "-", ["T1398", "T1399"]),
 ("T1403", "commutant chain on the domain", "PROVEN_COMPUTER_ASSISTED",
  "Comm(C) > Comm(C,J) > Comm(C,J,Gamma) > Comm(C,J,Gamma,D0) = 96 > 64 > 32 > 16 on all 216 dumped admissible carriers; k = su(2)^2 + u(1)^2 (dim 8) on equal types, u(1)^4 on mixed (2|3).",
  "216 carriers (the Session57 admissible list)", P1 + ".carrierScan58 + tools/session58/java/S58Scan.java", T, "tools/session58/s58_domain_scan.py (216 carriers, fractions)", ["T1405"]),
 ("T1404", "cause of the rank jump", "PROVEN_COMPUTER_ASSISTED",
  "M = h^-1 D0^T h D0 (the h-adjoint defect of D0) has minimal polynomial dividing (x-1)(x-rho)(x-1/rho), rho = gamma_s/gamma_t. Equal types: M = 1, D0 h-self-adjoint, k dim 8. Mixed 2|3: rho = 9/4 at every alpha; only e1 commutes with M. An explicit candidate is h-skew iff it commutes with M, and k = span of the h-skew candidates, so k = u(1)^4.",
  "216 carriers", P1 + ".rankJumpClassification58", T, PY + " test_rank_jump_and_ray_separation_on_dumps; s58_domain_scan.py", ["T1403"]),
 ("T1405", "representations, intertwiners, isotypes", "PROVEN_AND_IMPLEMENTED",
  "MatrixLieAlgebra: representation checks, intertwiner spaces, isotypic decomposition (trivial isotype fix), invariant forms, associative envelope, commutant centre via Dieudonne semisimplicity + double commutant for large commutants.",
  "MatrixLie(Q)", "MatrixLieAlgebra; MatrixLieRepresentationSession58Operations", C, "-", []),
 ("T1406", "weak algebra over the domain", "PROVEN_AND_IMPLEMENTED",
  "Equal types: the weak algebra is 3-dimensional, compact, faithful, with two isotypes (16 trivial, 16 doublet), and the orbit identity holds with K in k. Mixed types: K is not in k, so the Session57 uniqueness theorem does NOT extend (scope).",
  "faces 5, 16 / 4 at alpha = 3/4", P1 + ".weakDomainAudit58", T, "-", ["T1404", "T1405"]),
 ("T1407", "gauge algebra and charge lattice", "CONDITIONAL",
  "g_A = colour + weak + span(T3R, B-L): dim 13, compact, derived 11. Block charges of (T3R, B-L) on the six isotypic blocks are derived; the lattice depends on choosing a hypercharge ray (conditional).",
  "face 5 / 4 / 16", P1 + ".gaugeGroupChargeLattice58", T, "-", ["T1405", "T1406"]),
 ("T1408", "weight lattice and character algebra", "PROVEN_AND_IMPLEMENTED", "Congruence classes, characters and products for the colour/weak factors.", "simple root systems", "RootSystem", C, "-", ["T1395"]),
 ("T1409", "global quotient", "CONDITIONAL", "The kernel of the torus action on the carrier has order 6, both for T^2 and for each right-neutral ray: the global form (SU(3)xSU(2)xU(1))/Z6 holds for the ray once chosen.", "face 5", P1 + ".gaugeGroupChargeLattice58", T, "-", ["T1407"]),
 ("T1410", "anomalies from characters", "PROVEN_AND_IMPLEMENTED", "All 1183 anomaly components on g_A from block characters agree with the operator-tensor computation (all vanish); gravitational anomaly vanishes; Witten parity even.", "face 5 / 4 / 16", P1 + ".anomalyCharacterAudit58", T, "-", ["T1407", "T1408"]),
 ("T1411", "native S-odd selector search", "NO_GO",
  "Scoped to equal-type carriers: 9 new candidates (M, colour Casimir, weak Casimir, k, isotype projectors, J P, F_sa, Gamma, S-average of D0, and h by congruence S^T h S) are all S-even, so no native S-odd datum. Mixed carriers: S is not an h-isometry and does not commute with M; M acts as 9/4 on Ps pi_3 and 1 on Ps pi_4, so the rays are natively inequivalent there (F58-1). These carriers have abelian k and dim F_sa = 1, so this is not a hypercharge selection.",
  "faces 5 / 4 / 16 + 216-carrier scan", P1 + ".sOddSelectorSearch58, carrierScan58 row 4", T, PY, ["T1404", "T1410"]),
 ("T1412", "continuous invariant theory", "PROVEN_AND_IMPLEMENTED", "PolynomialLieInvariants: exact Lie actions on Sym^d(V*), invariants by degree, products of invariants, orbit/stabiliser dimensions.", "MatrixLie(Q)", "mathematics.representation.PolynomialLieInvariants", C, "-", ["T1405"]),
 ("T1413", "Higgs orbit by invariant theory", "CONDITIONAL", "g = span(e1,e2,e3,T3R) on F_sa (dim 4, Clifford, q = diag(1,12,1,12) on face 5): Hilbert function of invariants 1,0,1,0,1 (degrees 0-4) generated by q; the orbit of D0 has dimension 3 = dim of the q-sphere (one orbit), stabiliser u(1) = span(e1 + T3R); B-L acts trivially (extra unbroken U(1)_{B-L}). Physical potential truncated, hence CONDITIONAL. Mixed carriers: dim F_sa = 1 (no doublet).", "face 5 / 16 (face 4 degenerate)", P1 + ".higgsOrbitInvariants58", T, "-", ["T1412"]),
 ("T1414", "B-L and Majorana", "NO_GO", "Scoped: among h-self-adjoint operators commuting with colour and weak (dim 16), 6 anticommute with J (change B-L); all are Gamma-even and supported on the singlet isotype (Majorana-type), so B-L breaking is ALLOWED by the symmetries, but F_sa has no J-anticommuting part and no native datum selects such a term.", "face 5 / 4 / 16", P1 + ".bMinusLMajoranaAudit58", T, "-", ["T1407"]),
 ("T1415", "Yukawa and flavour", "NO_GO", "Scoped: Dirac-type couplings compatible with colour and J form a 16-dim space, of which none commutes with the weak (Y_w = 0: Yukawas need the Higgs); D0^2 is scalar (degenerate masses); n_f = 1, so 0 CP phases and 0 mixing angles.", "face 5", P1 + ".yukawaFlavourAudit58", T, "-", ["T1413"]),
 ("T1416", "DGA / Chevalley-Eilenberg", "PROVEN_AND_IMPLEMENTED", "ExactGradedComplex: sparse exact differentials, d^2 = 0 checks, Betti numbers, explicit cocycle representatives; CE complexes of matrix Lie algebras.", "Q", "mathematics.representation.ExactGradedComplex", C, PY + " test_ce_betti_su2_and_kunneth", []),
 ("T1417", "non-Abelian antifield jet BV", "PROVEN_AND_IMPLEMENTED", "LocalBRSTCohomology antifield mode: s_BV derived from the master action with invariant metric k_ab; (S,S) = 0 checked through Euler-Lagrange derivatives; H^{1,n}_w(s|d) per sector.", "n <= 4, bounded jets", "LocalBRSTCohomology; LocalBRSTSession58Operations", C, "-", ["T1416"]),
 ("T1418", "BV sectors of the P1 gauge algebra", "PROVEN_COMPUTER_ASSISTED",
  "H^{1,n}_0: n=2: u(1)_BL 1, weak 1, colour 1, plane 3, full g_A 5 (additive); n=4: u(1)_BL 3, plane 22, weak 0; n=2 w=2 plane 0. CE Betti numbers of g_A (dim 13) = [1,2,1,2,4,3,3,3,3,4,2,1,2,1], equal to the Kunneth product. All-weight cohomology OPEN.",
  "face 5, alpha = 3/4, bounded jet sectors", P1 + ".bvP1Sector58", T, PY + " (Kunneth)", ["T1417", "T1407"]),
 ("T1419", "equivariant index", "BLOCKED_WITH_EXACT_REASON", "General equivariant chiral index certificate implemented. On the carrier D0 is invertible (16|16, index 0); the native involutions commuting with D0 and Gamma generate a Klein 4-group (no element of order 3), all index characters equal the supertraces (0). Generation counting needs an order-3 datum, which is absent natively and may not be supplied.", "face 5", "EquivariantFiniteIndex; " + P1 + ".equivariantIndexP158", T, "-", ["T1402"]),
 ("T1420", "P1 derivation graph 58", "PROVEN_AND_IMPLEMENTED", "45 nodes / 82 edges, acyclic. Derived 14, conditional 15, supplied 2, NO_GO 8, blocked 6. Cut 6, 29 unresolved ancestors of the 4D action. Largest non-derived descendant set: node 37 (L_sigma supplied, 27). SM NOT_DERIVED.", "P1", P1 + ".p1DerivationGraph58", T, "-", ["T1397", "T1404", "T1411", "T1418", "T1419"]),
]
BLOCKERS = [
 ("B58-1", "B57-1", "bridge", "CONDITIONAL", "Removable over the ADJOINED field L_sigma = Q(sqrt(-gamma_sigma)) only, and only with the supplied colour identification psi (structure constants differ).", 2, "a native element of square class -gamma, or a derivation of psi"),
 ("B58-2", "B57 S-odd", "hypercharge ray selection", "NO_GO (scoped, equal types)", "Equal types: all 9 native candidates are S-even. Mixed types: the rays are separated by M, but k is abelian and F_sa has dim 1 (not SM-like).", 41, "a native S-odd datum on equal-type carriers"),
 ("B58-3", "B57 B-L", "B-L breaking / Majorana", "NO_GO (scoped)", "No native B-L-breaking operator.", 42, "new native sector"),
 ("B58-4", "B57 generations", "order-3 datum", "BLOCKED_WITH_EXACT_REASON", "No native order-3 symmetry: the equivariant index is not defined; one family.", 44, "native Z3 (not supplied)"),
 ("B58-5", "T1401", "real structure", "NO_GO (scoped)", "Order zero fails for Jhat and Jhat Gamma when the weak is in the algebra; no KO dimension.", None, "antilinear real structure over L"),
 ("B58-6", "B57 4D chirality", "4D chirality", "OPEN", "Internal chirality only.", None, "P1 geometry"),
 ("B58-7", "T1418", "BV all weights", "OPEN", "Only bounded sectors computed.", None, "finiteness argument"),
]
FALS = [
 ("F58-1", "Session57 T1377: 'the right-neutral rays c = +-1 are exchanged by S and no native S-odd datum exists'", "Holds only on equal-type carriers. On mixed (2|3) carriers S is not an h-isometry and does not commute with M = h^-1 D0^T h D0; M acts as 9/4 on Ps pi_3 and 1 on Ps pi_4, so the rays are natively inequivalent.", "Scope correction; no SM consequence because mixed carriers have abelian k and dim F_sa = 1.", "carrierScan58 row 4 (216 carriers) + s58_domain_scan.py"),
 ("F58-2", "Session57 T1365: the rank jump recorded without a cause", "Cause identified: M != 1 exactly when gamma_s != gamma_t (equivalently, types differ).", "Refinement (not a falsification of the dimensions).", "rankJumpClassification58"),
 ("F58-3", "Session57 T1370/T1371 weak uniqueness read as domain-wide", "Holds on equal types; on mixed types K is not in k.", "Scope correction.", "weakDomainAudit58 on face 4"),
]

def main():
    rec = dict(HEAD); rec["theme"] = "Exact scalar extensions, graded Clifford / spectral checks over number fields, representation and invariant theory, CE/DGA and non-Abelian antifield jet BV, equivariant index, P1 integration"
    rec["catalogue"] = "3859 -> 3956 operations, 142 -> 143 builders"
    rec["tasks"] = [dict(task=t, title=ti, status=s, statement=st, scalar_field_and_domain=dom, implementation=impl, tests=te, independent_verification=iv, dependencies=dep) for t, ti, s, st, dom, impl, te, iv, dep in TASKS]
    assert len(rec["tasks"]) == 30 and [t["task"] for t in rec["tasks"]] == ["T%d" % i for i in range(1391, 1421)]
    ok = {"PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"}
    assert all(t["status"] in ok for t in rec["tasks"])
    rec["status_counts"] = {s: sum(1 for t in rec["tasks"] if t["status"] == s) for s in sorted(ok) if any(t["status"] == s for t in rec["tasks"])}
    json.dump(rec, open(os.path.join(ROOT, "TASK1391_PLUS_TASK_RECORDS.json"), "w"), indent=1, ensure_ascii=False)
    b = dict(HEAD); b["blockers"] = [dict(id=i, previous=p, title=ti, status=s, exact_reason=r, graph_node=n, next=nx) for i, p, ti, s, r, n, nx in BLOCKERS]
    json.dump(b, open(os.path.join(ROOT, "TASK1391_PLUS_BLOCKER_REGISTER.json"), "w"), indent=1, ensure_ascii=False)
    f = dict(HEAD); f["falsifications"] = [dict(id=i, target=t, finding=fi, consequence=c, evidence=e) for i, t, fi, c, e in FALS]
    json.dump(f, open(os.path.join(ROOT, "TASK1391_PLUS_FALSIFICATIONS.json"), "w"), indent=1, ensure_ascii=False)
    dep = dict(HEAD); dep["edges"] = [[d, t] for t, *_r, ds in TASKS for d in ds]
    json.dump(dep, open(os.path.join(ROOT, "docs/audit/TASK1391_PLUS_PROOF_DEPENDENCIES.json"), "w"), indent=1, ensure_ascii=False)
    print(rec["status_counts"])

if __name__ == "__main__":
    main()
