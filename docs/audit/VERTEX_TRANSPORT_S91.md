# VERTEX_TRANSPORT_S91 — Phi on L and S+, holonomy layers, Levi reduction, X_GAUGE (T6601–T6620)

Scope finding (not regularised): the S90 polar-zero theorem holds on orthogonal representatives; natively sigma Q_x = Q_y on 2/129 edges and the polar part vanishes on 4/258 traversals.

Fock model (lambda = 1, 16 labels): group order 1920, permutation image 120, sign kernel 16; elements with even sign count 960, elements with (prod eps) = sgn pi 1920. The group is the twisted index-2 subgroup of W(B5), isomorphic to W(D5) (W(B5) = W(D5) x {±I} for n = 5) but not the standard W(D5); the triangle (0, {0,1}, {0,2}) has trace 3, not the audit's predicted 1.

## Verdicts
| task | ★ | class | provenance | verdict |
|---|---|---|---|---|
| T6601 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN_AND_IMPLEMENTED[Phi_xy = id_N + lambda T on 129 edges; s a norm on 119; S90 orth-representative scope: sigma Q_x = Q_y natively on 2/129] |
| T6602 | ★ | PROVEN | THEOREM | PROVEN[S+ lift projective: Phi* Phi = P_N + s P_Q on 129; Spin(10) lift up to sign x U(1) torsor] |
| T6603 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN_AND_IMPLEMENTED[7 transport tests + 6 path tests pass] |
| T6604 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN_AND_IMPLEMENTED[34/94 triangles fail plane equality; 102 incidences; polar 79, Lambda^2 79, Phi-induced 99 invertible] |
| T6605 | ★ | PROVEN | THEOREM | PROVEN[94 triangles: 60 SCALAR_PHASE, 0 BLOCK, 34 MIXING; trace non-constant on all => infinite order for a.e. phases] |
| T6606 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN_AND_IMPLEMENTED[17 components, b_1 = 65; triangle rank 58; lambda = 1, generic lambda_0 and saturated algebras] |
| T6607 | ★ | PROVEN | FINITE_COMPUTATION | HOLONOMY_LAYERS[full group infinite a.e. on 14 components; phase kernel on 60 scalar-phase triangles; permutation image undefined natively; Fock model (lambda = 1): order 1920, permutation image 120, sign kernel 16; twisted index-2 subgroup {prod eps = sgn pi} of W(B5), isomorphic to W(D5) but not the standard W(D5)] |
| T6608 | ★ | PROVEN | FINITE_COMPUTATION | PHASE_DEPENDENT[14 components; Fock: permutation image phase-independent, 160/160 traces phase-dependent] |
| T6609 | ★ | PATH_DEPENDENT_OR_NO_GO | THEOREM | LEVI_IRREDUCIBLE[witness CX86-PENCIL, a.e. representative (classes A, B)]; LEVI_REDUCIBLE on 16 components; class C extra structure |
| T6610 | ★ | PROVEN | THEOREM | RESIDUAL_UNIFIED[X_GAUGE(A,B) = coherent D_FOLD section; both directions (parallel section <=> invariant 2-plane); scoped to native transport] |
| T6611 | ★ | PATH_DEPENDENT_OR_NO_GO | FINITE_COMPUTATION | STAR_FRAME_NOT_PRESERVED[0/3, 0/6 cycle generators at the frame vertices] |
| T6612 | ★ | PROVEN | FINITE_COMPUTATION | PROVEN[curvature: flat for all representatives 0; flat at positive-real normalisation 1; representative-dependent 94] |
| T6613 | ★ | PROVEN | THEOREM | U1_IDENTIFIED[i P_Q = (2/5) X_x + (1/5) i(3 P_Q - 2 P_N) on L_x; not central; X_y preserves L_x on 4/258 traversals] |
| T6614 |  | PROVEN | FINITE_COMPUTATION | SCOPE_FINDING[S90 Th 5 polar zero holds on orth representatives; natively on 4/258 traversals; not regularised] |
| T6615 |  | BLOCKED | FINITE_COMPUTATION | BLOCKED_WITH_EXACT_REASON[Berry/Kato needs path maps beyond edges; no flat transport] |
| T6616 |  | PROVEN | FINITE_COMPUTATION | PROVEN[rho(tau) maps L_x onto L_y and fixes N (10/10); not projectively equal to Phi on Q (0/10)] |
| T6617 | ★ | PROVEN | THEOREM | ABELIAN_RESIDUAL[edgewise unitary 129/129 (Gaussian-rational 119); set selection yes; reverse-compatible yes; path-compatible not established; canonical none] |
| T6618 | ★ | NOT_DERIVED | PREMISE_SUPPLIED | NOT_DERIVED[non-abelian links: edge stabiliser U(3) x U(2) on 258 traversals; G_SM-valued links extra structure] |
| T6619 | ★ | PATH_DEPENDENT_OR_NO_GO | THEOREM | CONNECTION_NO_GO_SCOPED[native vertex transport: witness CX86-PENCIL (no invariant 2-plane a.e.); 94 representative-dependent triangles] |
