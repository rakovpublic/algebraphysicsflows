# EDGE TRANSPORT — Session 90 (T6451–T6475)

**X_GAUGE: `LINK_TORSOR[U(1) = Levi centre acting with charge 2]`.** POLAR: `TRANSPORT_SINGULAR[native edges]`.

## Seven tests (T6465)
| candidate | 1 domain | 2 basis | 3 inverse | 4 N fixed | 5 intertwining | 6 holonomy | 7 non-trivial |
|---|---|---|---|---|---|---|---|
| POLAR | ✗ on native edges (A = 0) | ✓ (regular domain) | ✓ | ✓ | ✓ | BLOCKED[no native cycle] | ✗ (rule 51) |
| SIGMA | ✓ | ✓ | ✓ (σ² = id) | ✓ | ✗ antilinear | BLOCKED | ✗ |
| PAIRING | ✓ | U(1) choice in Λ²Q_x | T_yx T_xy = −c | ✓ | ✓ | BLOCKED | ✗ without section |
| INTERTWINER | ✓ | U(1) torsor | T_yx T_xy = −c | ✓ | ✓ (Hom_su(2) dim 1) | BLOCKED (triangles compose 60/94) | ✗ without section |

| task | ★ | title | status | result | evidence | limitation |
|---|---|---|---|---|---|---|
| T6451 | ★ | Basis-free edge fibres | PROVEN_AND_IMPLEMENTED | basis-free fibres on 258 edges: dim Q = 2 (258), Q_y = σQ_x (258) | polar-transport-90 #6451 |  |
| T6452 | ★ | Polar singular-locus theorem (G6) | PROVEN_AND_IMPLEMENTED | TRANSPORT_SINGULAR[native edges]: h(Q_x, Q_y) = 0 on 258/258 ⇒ A = 0 (rank 0); proof: h(a, σb) = conj q(a, b) = 0 for a, b ∈ L_x isotropic | polar-transport-90 #6451/#16452 |  |
| T6453 | ★ | Neighbour family with fixed N | PROVEN_AND_IMPLEMENTED | neighbour family Q_y(a), a ∈ C* ∪ {∞}: rank A(a) = 2 for a ∈ {1, 2+i, 7/10+3/10 i}, A*A scalar; native end a = ∞ rank 0 | polar-transport-90 #6452 |  |
| T6454 | ★ | Polar tests 1–2 (regular domain) | PROVEN_AND_IMPLEMENTED | polar tests 1–2 on the regular domain a ∈ C*: defined; A*A scalar ⇒ U independent of auxiliary bases | polar-transport-90 #6452 | regular domain contains no native edge |
| T6455 | ★ | Polar tests 3–4 | PROVEN_AND_IMPLEMENTED | tests 3–4: U_yx = U_xy^{-1} for the scalar polar part; N fixed by construction | polar-transport-90 #6452 |  |
| T6456 | ★ | Polar test 5 | PROVEN_AND_IMPLEMENTED | test 5: P_gQ = g P_Q g^-1 on 258 (edge, gauge) pairs | polar-transport-90 #6458 |  |
| T6457 | ★ | Polar test 6 | BLOCKED_WITH_EXACT_REASON | BLOCKED[no native cycle]: no native edge lies in the regular domain | polar-transport-90 #6464 |  |
| T6458 | ★ | Polar test 7 | PROVEN_AND_IMPLEMENTED | test 7 (rule 51): every native link is singular ⇒ no non-trivial native polar data | polar-transport-90 #6464 |  |
| T6459 | ★ | POLAR terminal | TRANSPORT_SINGULAR[native edges] | POLAR: defined natively 0, structural singularity 1, composition 0; triangles 94, all-A1 94, composable planes 60 | polar-transport-90 #6463/#6464 |  |
| T6460 | ★ | SIGMA transport | PROVEN_AND_IMPLEMENTED | SIGMA: σ² = id (258), σ: Q_x → Q_y antilinear; composed with j_x (j² = −1/(n1n2), 258) gives the linear T = σ∘j | edge-intertwiner-90 #6466 |  |
| T6461 | ★ | PAIRING transport | PROVEN_AND_IMPLEMENTED | PAIRING: Gram of h(σq_i, σq_j) non-degenerate on 258; T_yx T_xy = −c id (c > 0) on 258; the induced map depends on a choice in Λ²Q_x (the U(1) below) | edge-intertwiner-90 #6468/#6461 |  |
| T6462 | ★ | EDGE-INTERTWINER | PROVEN_AND_IMPLEMENTED | Hom_su(2)(Q_x, Q_y) has dimension 1 on 258; T ∈ Hom on 258; T(Q_x) = Q_y 258, linear 258 | edge-intertwiner-90 #6470 | Hom_h(N, N), Hom_h(S⁺_x, S⁺_y) not computed |
| T6463 | ★ | Torsor theorem (AD-101) | PROVEN_AND_IMPLEMENTED | torsor theorem: the invertible intertwiners form a C*-torsor; the unitary ones a U(1)-torsor of the Levi centre acting with charge 2 (g_y T g_x^-1 = conj(c)² T on 258; SU(2) invariance 258; U(2) det rescaling 258) | edge-intertwiner-90 #6469 |  |
| T6464 | ★ | Global section obstruction | NO_GO_SCOPED[global section] | a global section needs composable planes on triangles; only 60 of 94 triangles compose (Q_y^(yx) = Q_y^(yz)), so the obstruction is a missing composition, before any cohomology class | polar-transport-90 #6463 |  |
| T6465 | ★ | Seven tests for SIGMA / PAIRING / INTERTWINER | PROVEN_AND_IMPLEMENTED | seven-test table (EDGE_TRANSPORT_S90.md): POLAR fails 1 on native edges; SIGMA is antilinear (fails 5 as a linear transport); PAIRING and INTERTWINER pass 1–5 up to the U(1) choice, 6 BLOCKED, 7 fails without a section | polar-transport-90, edge-intertwiner-90 |  |
| T6466 |  | Berry/Kato gate | BLOCKED_WITH_EXACT_REASON | BLOCKED[native path]: the update is UNDERDETERMINED (T6400), so no native path between successive states | update-theorem-90 #6404 |  |
| T6467 |  | S⁺ transport | OPEN | S⁺ transport not computed |  |  |
| T6468 |  | Relation to τ | RECORDED | the S89 fold-reflection τ stays CONNECTION_NO_GO_SCOPED; T differs from τ by the U(1) choice | S89 |  |
| T6469 | ★ | X_GAUGE terminal | LINK_TORSOR[U(1) = Levi centre acting with charge 2] | X_GAUGE code 3; native connection 0; residual: a U(1)-valued link field (section of the intertwiner torsor) and triangle composition | edge-intertwiner-90 #6473 | AD-101 default: statement of the residual, no adoption |
| T6470 |  | SEL_B under STRICT | CARRIED | SEL_B: STRICT and SPLIT_ALL differ only in SELECTION (layer sensitivity ['0', '0', '1', '0', '0']) | selection-90 #6508 |  |
| T6471 |  | Higgs candidate | NOT_DERIVED | Higgs: no flow-produced scalar doublet (AD-77) | higgs-terminal-89 |  |
| T6472 |  | Yukawa and doublet/triplet | NOT_DERIVED | Yukawa and doublet/triplet: NOT_DERIVED (AD-77) | selection-90 #6511 |  |
| T6473 |  | X_TENSOR^Lorentz | BLOCKED_WITH_EXACT_REASON | X_TENSOR^Lorentz: BLOCKED (no Lorentz factor produced by the flow) | S89 |  |
| T6474 |  | FIELD terminal | BLOCKED_WITH_EXACT_REASON | FIELD: gauge field needs a torsor section; Higgs/Yukawa NOT_DERIVED | typed-output-90 |  |
| T6475 |  | Document | RECORDED | EDGE_TRANSPORT_S90.md | docs/audit/EDGE_TRANSPORT_S90.md |  |
