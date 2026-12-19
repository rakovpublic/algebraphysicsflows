# PROVENANCE_S91 (T6666–T6669)

Provenance codes from Java (`provenance_names`). Rule 47: class 0 resting only on PREMISE_SUPPLIED / EXPLICIT_USER_DECISION / DECLARED / TRIVIAL_WITNESS is capped to CONDITIONAL.

| task | provenance | class | label |
|---|---|---|---|
| T6546 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[CascadeState (K, mu, M, h) + separate ReferenceMeasure u_K; 7 read sets declared] |
| T6547 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[BODY: shadow K' on TS89 84 + 210, LCG 3977, W90] |
| T6548 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[AFF: M' from F_# mu equals the coordinate compression on 3977/3977 LCG; boxes U0 = U1] |
| T6549 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[u_K' stored separately; differs from F_# mu on 3977/3977 LCG; 0 substitutions; 4 S89/S90 uniform-on-body uses labelled U-RECOMPUTE/U1] |
| T6550 | THEOREM | PROVEN | PROVEN[category: compact metrisable K, finite positive Radon measures of fixed mass, weak*, F linear projection; F_# affine and weak*-continuous; 600 affinity + 600 Dirac checks] |
| T6551 | THEOREM | PROVEN | PROVEN[AFFINE_MAP + WEAK_STAR_CONTINUOUS + DIRAC_COMPATIBLE => U = F_#; finite core exact on 1500 folds; Lean finite lemma] |
| T6552 | THEOREM | PROVEN | HYPOTHESIS_NECESSARY[AFFINE_MAP] (variance countermodel: mean 3/8 vs 1/2) |
| T6553 | THEOREM | PROVEN | HYPOTHESIS_NECESSARY[WEAK_STAR_CONTINUOUS] (atomic/atomless countermodel: limit 1/2 vs U(Lebesgue) 0) |
| T6554 | THEOREM | PROVEN | HYPOTHESIS_NECESSARY[DIRAC_COMPATIBLE] (U_eps, eps = 1/10: next fold changes on 8/3977 LCG) |
| T6555 | EXPLICIT_USER_DECISION | CONDITIONAL | PART_OF_AD-104_PREMISE (paragraphs 120 and 655 do not mention point masses; no quote manufactured) |
| T6556 | THEOREM | PROVEN | PROVEN[class: U0 = U-RESTRICT inside; U1 = U-RECOMPUTE, U2, U_1/2, U-ISO-RELAX outside (Dirac); U-NONE ill-typed] |
| T6557 | EXPLICIT_USER_DECISION | CONDITIONAL | UPDATE_FORCED_GIVEN[AD-104 + AFFINE_MAP + WEAK_STAR_CONTINUOUS + DIRAC_COMPATIBLE; finite positive Radon on compact polytopes, F linear projection] |
| T6558 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[mu-reader S-FRAME vs K-reader: TS89 agree 56, 126; LCG agree 3557, disagree 191] |
| T6559 | FINITE_COMPUTATION | CONDITIONAL | CONDITIONAL[S-FRAME under U0 = coordinate deletion; two-step defined 35/84, 70/210; building frame needs a matching: TT_CONDITIONAL[frame]] |
| T6560 | THEOREM | PROVEN | PROVEN[S-EIG-1 = S-FRAME on boxes (84, 210); tie locus 28, 84; S90 SPECTRAL-FLAG cited; not promoted] |
| T6561 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[projector-form history under U0: d3 35/21/28, d4 70/56/84 (unique/order-only/different) for S-FRAME and S-EIG-1] |
| T6562 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | HISTORY_PATH_DEPENDENT[(1,1,1,2)] (fixed local region) |
| T6563 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[retrigger histograms d = 3, 4, c = 1, 2; retrigger kept distinct from time evolution] |
| T6564 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[six quantities separate per selector; n_large and n_peaks not entered] |
| T6565 | FINITE_COMPUTATION | PROVEN | REPRODUCED[139/3977, first witness 76; W90 U0 next fold 2 vs U1 1] |
| T6566 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[exact rational family W90(t), t = 0..5] |
| T6567 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[MULTI_DIM readings reported separately (AD-59): tied first events d3 28, d4 84] |
| T6571 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[catalogue: vertex-native entries scalar on L_x; non-scalar entries need a neighbour/complex choice (commutant 13)] |
| T6572 | FINITE_COMPUTATION | PROVEN | PROVEN[stabiliser reductions: vertex-native U(5); with one neighbour U(3) x U(2) (complex commutant 13)] |
| T6573 | FINITE_COMPUTATION | PROVEN | Q_TYPE[COMPLEX_2_PLANE in L_x = C^5, Gr_C(2,5)]; MINIMAL_SELECTOR: none vertex-native (native-complex star fixes Q at 31/81) |
| T6574 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[81 stars; frame determined at 2; target-independent] |
| T6575 | FINITE_COMPUTATION | UNDERDETERMINED | STAR_FRAME_SCOPED[frame determined at 2/81 vertices; full stabiliser T^5 x\| Pi with \|Pi\| = 6, 24] |
| T6576 | THEOREM | PROVEN | PROVEN[realisation equivariance: 3 U(5) + 2 SO(10) exact tests, all vertices consistent] |
| T6577 | THEOREM | PROVEN | PROVEN[Th 4 consistent: full building star homogeneous; finite stars reduce U(5) at 81 vertices] |
| T6578 | FINITE_COMPUTATION | PROVEN | PROVEN[Pi != S5 (6, 24); orbits on line pairs 4, 2 vs S5 1] |
| T6579 | PREMISE_SUPPLIED | CONDITIONAL | MATCHING_SUPPLIED[no S5-equivariant axis matching: Pi != S5 at 2/2 frame vertices] |
| T6580 | PREMISE_SUPPLIED | CONDITIONAL | D_FOLD_CONDITIONAL[supplied Q; residual U(3) x U(2)] |
| T6581 | FINITE_COMPUTATION | PROVEN | PROVEN[E<=2 coordinate plane on boxes 56/84, 126/210; LCG 0/3994; star plane only under a supplied matching] |
| T6582 | PREMISE_SUPPLIED | CONDITIONAL | TT_CONDITIONAL[frame] retained (S-FRAME S_d-equivariant on boxes; no S5-equivariant identification) |
| T6583 | THEOREM | PROVEN | A1_GENERIC[symbolic proof; exceptional locus empty; 243/243 seeded Q exact] |
| T6584 | THEOREM | PROVEN | A1_AVOIDS_LOCUS[locus empty; 10 DF-WITT + 31 star Q] |
| T6585 | PREMISE_SUPPLIED | CONDITIONAL | A1_CONDITIONAL[Q supplied; residual U(3) x U(2)] |
| T6586 | FINITE_COMPUTATION | CONDITIONAL | LOCALITY_CANDIDATE[closed star in the native complex; \|R(x)\| 2..7; complex-relative] |
| T6587 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[overlaps non-empty: 129 incidence, 177 region, 129 transport] |
| T6588 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | HISTORY_PATH_DEPENDENT[(1,1,1,2); holonomy maps star frames to star frames at 0 frame vertices] |
| T6589 | PREMISE_SUPPLIED | CONDITIONAL | CONDITIONAL[coherence => NPU/A3 given a coherent Q-section; reducible on 16/17 components, witness CX86-PENCIL] |
| T6590 | PREMISE_SUPPLIED | CONDITIONAL | CASCADE_CONDITIONAL[Q*_91] |
| T6591 | THEOREM | PROVEN | PROVEN[Q*_91 minimal by removal: AD-104 (state type), DIRAC (update), matching (Q), locality (region) each necessary by T6552-T6554, T6579, T6586] |
| T6592 | FINITE_COMPUTATION | PROVEN | PROVEN[sigma-edge N + sigma Q depends only on Q; native edges equal the sigma-edge on 2/129] |
| T6593 | FINITE_COMPUTATION | PROVEN | PROVEN[N = L_x cap L_y complex rank 3 on 258 traversals; no multiplicity read] |
| T6594 | FINITE_COMPUTATION | PROVEN | PROVEN[frame changes: star torus fixes lines 2/2, moves no Q; U(5) and SO(10) move Q 7/7 covariantly] |
| T6595 | FINITE_COMPUTATION | BLOCKED | BLOCKED_WITH_EXACT_REASON[no vertex-native non-scalar tensor (T6573); AD-102] |
| T6596 | FINITE_COMPUTATION | PROVEN | PROVEN[sequential = simultaneous where unique: 35/84, 70/210; different planes 28, 84] |
| T6597 | FINITE_COMPUTATION | PROVEN | UNCHANGED[six quantities separate per route] |
| T6599 | PREMISE_SUPPLIED | CONDITIONAL | CASCADE_CONDITIONAL[Q*_91 = MATCHING_SUPPLIED + AD-104 update + DIRAC; history path-dependent at (1,1,1,2)] |
| T6601 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[Phi_xy = id_N + lambda T on 129 edges; s a norm on 119; S90 orth-representative scope: sigma Q_x = Q_y natively on 2/129] |
| T6602 | THEOREM | PROVEN | PROVEN[S+ lift projective: Phi* Phi = P_N + s P_Q on 129; Spin(10) lift up to sign x U(1) torsor] |
| T6603 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[7 transport tests + 6 path tests pass] |
| T6604 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[34/94 triangles fail plane equality; 102 incidences; polar 79, Lambda^2 79, Phi-induced 99 invertible] |
| T6605 | THEOREM | PROVEN | PROVEN[94 triangles: 60 SCALAR_PHASE, 0 BLOCK, 34 MIXING; trace non-constant on all => infinite order for a.e. phases] |
| T6606 | FINITE_COMPUTATION | PROVEN | PROVEN_AND_IMPLEMENTED[17 components, b_1 = 65; triangle rank 58; lambda = 1, generic lambda_0 and saturated algebras] |
| T6607 | FINITE_COMPUTATION | PROVEN | HOLONOMY_LAYERS[full group infinite a.e. on 14 components; phase kernel on 60 scalar-phase triangles; permutation image undefined natively; Fock model (lambda = 1): order 1920, permutation image 120, sign kernel 16; twisted index-2 subgroup {prod eps = sgn pi} of W(B5), isomorphic to W(D5) but not the standard W(D5)] |
| T6608 | FINITE_COMPUTATION | PROVEN | PHASE_DEPENDENT[14 components; Fock: permutation image phase-independent, 160/160 traces phase-dependent] |
| T6609 | THEOREM | PATH_DEPENDENT_OR_NO_GO | LEVI_IRREDUCIBLE[witness CX86-PENCIL, a.e. representative (classes A, B)]; LEVI_REDUCIBLE on 16 components; class C extra structure |
| T6610 | THEOREM | PROVEN | RESIDUAL_UNIFIED[X_GAUGE(A,B) = coherent D_FOLD section; both directions (parallel section <=> invariant 2-plane); scoped to native transport] |
| T6611 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | STAR_FRAME_NOT_PRESERVED[0/3, 0/6 cycle generators at the frame vertices] |
| T6612 | FINITE_COMPUTATION | PROVEN | PROVEN[curvature: flat for all representatives 0; flat at positive-real normalisation 1; representative-dependent 94] |
| T6613 | THEOREM | PROVEN | U1_IDENTIFIED[i P_Q = (2/5) X_x + (1/5) i(3 P_Q - 2 P_N) on L_x; not central; X_y preserves L_x on 4/258 traversals] |
| T6614 | FINITE_COMPUTATION | PROVEN | SCOPE_FINDING[S90 Th 5 polar zero holds on orth representatives; natively on 4/258 traversals; not regularised] |
| T6615 | FINITE_COMPUTATION | BLOCKED | BLOCKED_WITH_EXACT_REASON[Berry/Kato needs path maps beyond edges; no flat transport] |
| T6616 | FINITE_COMPUTATION | PROVEN | PROVEN[rho(tau) maps L_x onto L_y and fixes N (10/10); not projectively equal to Phi on Q (0/10)] |
| T6617 | THEOREM | PROVEN | ABELIAN_RESIDUAL[edgewise unitary 129/129 (Gaussian-rational 119); set selection yes; reverse-compatible yes; path-compatible not established; canonical none] |
| T6618 | PREMISE_SUPPLIED | NOT_DERIVED | NOT_DERIVED[non-abelian links: edge stabiliser U(3) x U(2) on 258 traversals; G_SM-valued links extra structure] |
| T6619 | THEOREM | PATH_DEPENDENT_OR_NO_GO | CONNECTION_NO_GO_SCOPED[native vertex transport: witness CX86-PENCIL (no invariant 2-plane a.e.); 94 representative-dependent triangles] |
| T6621 | FINITE_COMPUTATION | PROVEN | OVERLAPS_NON_EMPTY[1400 oriented-edge pairs, 177 star intersections, 700 transport, 258 charts] |
| T6622 | FINITE_COMPUTATION | PROVEN | CENTRE_TRANSPORT_CONSISTENT[258 traversals; carries no sign] |
| T6623 | FINITE_COMPUTATION | NOT_DERIVED | NO_ORIENTATION_DATUM[T_yx T_xy scalar on 129/129; transition sign undefined] |
| T6624 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | MONODROMY[SAME_ROLE: Z2 on 94/94 triangles, 58/65 odd fundamental cycles; ALTERNATING undefined at 58 vertices of degree >= 3; TRANSPORT undefined] |
| T6625 | FINITE_COMPUTATION | PROVEN | PROVEN[SRC 14 = SAME_ROLE non-bipartite complexes; HT 13 = ALTERNATING with degree >= 3; map: identical constraint systems] |
| T6626 | FINITE_COMPUTATION | BLOCKED | BLOCKED_WITH_EXACT_REASON[81/73 not explained: transport carries no orientation; earlier explanation not re-derivable] |
| T6627 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | CHIRALITY_FAILURES[SAME_ROLE 14 complexes, ALTERNATING 13 complexes over 350 overlaps] |
| T6628 | FINITE_COMPUTATION | PROVEN | FLIP_INNER[Spin(10) ambient]: rho(tau) swaps L_x, L_y (10/10), involution (10/10), not in the edge Levi |
| T6629 | THEOREM | PROVEN | FLIP_NOT_IN_HOLONOMY[ambient Spin(10) only; not in star stabiliser or native holonomy] |
| T6630 | DECLARED | CONDITIONAL | REPRODUCED[S90 typed classifier 129 / 258]; LOCAL CONDITIONAL[orientation DECLARED] |
| T6631 | FINITE_COMPUTATION | NOT_DERIVED | NOT_DERIVED[orientation_assignment per trivialisation: 258 trivialisations, 350 overlaps; native section absent] |
| T6632 | DECLARED | CONDITIONAL | DECLARED[ORIENT provenance unchanged] |
| T6633 | EXTERNAL_COMPARATOR | PROVEN | CITED[S83 T5215: one-fold star, first fold fixed] |
| T6634 | FINITE_COMPUTATION | PROVEN | PROVEN[reversal normalises {L_x, L_y} on 10/10; ambient Spin(10), not a derived gauge action] |
| T6635 | FINITE_COMPUTATION | NOT_DERIVED | NOT_DERIVED[star-induced orientation: Pi-fixed lines 2 (CX-PL v0), 1 (PENCIL v0); the order of a fixed pair is a convention] |
| T6636 | FINITE_COMPUTATION | NOT_DERIVED | NOT_DERIVED[cascade order orientation inconsistent on overlaps (81/73)] |
| T6638 | FINITE_COMPUTATION | PROVEN | UNCHANGED[six quantities] |
| T6639 | FINITE_COMPUTATION | PATH_DEPENDENT_OR_NO_GO | MONODROMY_OBSTRUCTED[Z2] (SAME_ROLE; non-vacuous overlaps; ALTERNATING undefined; transport carries no orientation) |
| T6641 | FINITE_COMPUTATION | PROVEN | PROVEN[U(5) reduced by finite stars at 81 vertices; \|Pi\| 6, 24; phase kernel T^5; S_d relabelling not physical] |
| T6642 | THEOREM | PROVEN | PROVEN[Lambda(5) dim 15, pi_1 Z; Gr_C(2,5) dim 12, chi 10; Gr_R(2,5) non-orientable (real route)] |
| T6643 | THEOREM | PROVEN | PROVEN[ordered carrier Fl_C(1,1;5) dim 14, stabiliser U(1)^2 x U(3); order kept] |
| T6644 | THEOREM | PROVEN | PROVEN[U(5)-equivariant carrier; S89 4/10 = label motion, not carrier points] |
| T6645 | THEOREM | PROVEN | CARRIER_COMPACT[Lambda(5) x Gr_C(2,5) (trivial associated bundle)] |
| T6646 | THEOREM | PROVEN | PROVEN[Q rank 2, N rank 3, c_1(Q) + c_1(N) = 0; S+ = sum Lambda^i Q x Lambda^j N, rank 16] |
| T6647 | THEOREM | PROVEN | PROVEN[Maslov class and det^2 on Lambda(5); determinant line trivial on the fibre] |
| T6648 | THEOREM | PATH_DEPENDENT_OR_NO_GO | NO_GLOBAL_LEVI_ACTION[witness CX86-PENCIL; reducible on 16 components] |
| T6649 | THEOREM | PROVEN | ELLIPTIC_FAMILY[vertical Dolbeault on the product carrier; real route has no vertical spin^c] |
| T6650 | THEOREM | CONDITIONAL | INDEX[chi(Gr_C(2,5), O(k)) = 1, 10, 50, 175 (k = 0..3), constant family; BWB MODULO AD-83] |
| T6651 | EXTERNAL_COMPARATOR | CONDITIONAL | VANISHING_MODULO[AD-83: Kodaira/BWB not formalised; kernel = index not proved in-repo; cokernel addressed] |
| T6652 | THEOREM | UNDERDETERMINED | INDEX_ONLY |
| T6653 | FINITE_COMPUTATION | PROVEN | PASS[forbidden sources 0; 4 family numbers from the Bott character] |
| T6654 | EXTERNAL_COMPARATOR | CONDITIONAL | RECONCILED[Hom(N, Q): H^1 = C (holomorphically non-split tautological extension, S90 Ext^1_h = 1); split smoothly by h (Ext^1_lc = 0)] |
| T6655 | THEOREM | PROVEN | RESCOPED[C_label: label orbits are not physical families] |
| T6656 | THEOREM | PATH_DEPENDENT_OR_NO_GO | NO_COMMON_F[obstruction: Levi-irreducible witness CX86-PENCIL] |
| T6657 | THEOREM | PROVEN | SPECTRAL_FLOW_ZERO[constant product family along pi_1(Lambda(5))] |
| T6658 | EXTERNAL_COMPARATOR | CONDITIONAL | MODULO[AD-83: BWB scope U(5)-homogeneous bundles on Gr_C(2,5)] |
| T6659 | THEOREM | PROVEN | STATED[Kostant H^1(n) dim 6 for the (2,3) parabolic; not a family count] |
| T6660 | FINITE_COMPUTATION | PROVEN | CHECK_ONLY[Betti of Gr_C(2,5) 1,1,2,2,2,1,1; not a family count] |
| T6661 | FINITE_COMPUTATION | PROVEN | CLASSIFIED[9 symbolic, 7 finite exact] |
| T6664 | THEOREM | UNDERDETERMINED | FAMILY_UNDERDETERMINED[twist not native; INDEX_ONLY; BWB MODULO AD-83] |
| T6673 | EXTERNAL_COMPARATOR | NOT_DERIVED | COMPARATOR_v2.3[gauge structure NOT_DERIVED; full holonomy partial; permutation image Fock-model only; orientation rows not derived; non-abelian residual not derived] |
| T6674 | THEOREM | PATH_DEPENDENT_OR_NO_GO | SST91_STRICT[LOCAL=CONDITIONAL, UPDATE=CONDITIONAL, SELECTION_CASCADE=PATH_DEPENDENT_OR_NO_GO, ORIENTATION=PATH_DEPENDENT_OR_NO_GO, TRANSPORT_FIELD=PATH_DEPENDENT_OR_NO_GO, FAMILY=UNDERDETERMINED] => NOT_ESTABLISHED |
| T6675 | EXPLICIT_USER_DECISION | PATH_DEPENDENT_OR_NO_GO | SST91_SPLIT_ALL[LOCAL=CONDITIONAL, UPDATE=CONDITIONAL, SELECTION_CASCADE=PATH_DEPENDENT_OR_NO_GO, ORIENTATION=PATH_DEPENDENT_OR_NO_GO, TRANSPORT_FIELD=PATH_DEPENDENT_OR_NO_GO, FAMILY=UNDERDETERMINED] => NOT_ESTABLISHED (AD-85 pending; comparator only) |
| T6676 | THEOREM | PATH_DEPENDENT_OR_NO_GO | SST91_STATEMENT[6 layers, Q*_91, P*, provenance, 9 non-claims] terminal NOT_ESTABLISHED |
| T6677 | FINITE_COMPUTATION | PROVEN | GATE_V26[6/6 synthetic terminals; 3 negative controls rejected; terminal by code] |
| T6681 | FINITE_COMPUTATION | PROVEN | DIAGRAM_FROM_T_VERDICTS[12 arrows; worst class over Session 91 sources; recomputed by the verifier] |
| T6682 | FINITE_COMPUTATION | PROVEN | STAR_DISCIPLINE[83/83 star tasks of Blocks B-G with terminal verdicts; violations 0] |
| T6685 | PREMISE_SUPPLIED | NOT_DERIVED | NOT_DERIVED[P1/P8/P9 referenced only through proved maps; no LOCAL -> Higgs/Yukawa map proved in Session 91] |
