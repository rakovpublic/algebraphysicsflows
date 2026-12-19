# SST-91 — layered structural SM theorem (T6666–T6690)

**STRICT (governing): NOT_ESTABLISHED.** SPLIT_ALL (comparator only; AD-85 pending; does not govern): NOT_ESTABLISHED. Nothing adopted (AD-97 NOT YET). Hard core unchanged.

## Layers
| layer | S91 source tasks | STRICT | SPLIT_ALL | source verdicts |
|---|---|---|---|---|
| LOCAL | T6630 | CONDITIONAL | CONDITIONAL | REPRODUCED[S90 typed classifier 129 / 258]; LOCAL CONDITIONAL[orientation DECLARED] |
| UPDATE | T6557 | CONDITIONAL | CONDITIONAL | UPDATE_FORCED_GIVEN[AD-104 + AFFINE_MAP + WEAK_STAR_CONTINUOUS + DIRAC_COMPATIBLE; finite positive Radon on compact polytopes, F linear projection] |
| SELECTION_CASCADE | T6599, T6588 | PATH_DEPENDENT_OR_NO_GO | PATH_DEPENDENT_OR_NO_GO | CASCADE_CONDITIONAL[Q*_91 = MATCHING_SUPPLIED + AD-104 update + DIRAC; history path-dependent at (1,1,1,2)]; HISTORY_PATH_DEPENDENT[(1,1,1,2); holonomy maps star frames to star frames at 0 frame vertices] |
| ORIENTATION | T6639 | PATH_DEPENDENT_OR_NO_GO | PATH_DEPENDENT_OR_NO_GO | MONODROMY_OBSTRUCTED[Z2] (SAME_ROLE; non-vacuous overlaps; ALTERNATING undefined; transport carries no orientation) |
| TRANSPORT_FIELD | T6619, T6609 | PATH_DEPENDENT_OR_NO_GO | PATH_DEPENDENT_OR_NO_GO | CONNECTION_NO_GO_SCOPED[native vertex transport: witness CX86-PENCIL (no invariant 2-plane a.e.); 94 representative-dependent triangles]; LEVI_IRREDUCIBLE[witness CX86-PENCIL, a.e. representative (classes A, B)]; LEVI_REDUCIBLE on 16 components; class C extra structure |
| FAMILY | T6664 | UNDERDETERMINED | UNDERDETERMINED | FAMILY_UNDERDETERMINED[twist not native; INDEX_ONLY; BWB MODULO AD-83] |

## Q*_91 and P*
Q*_91: CASCADE_CONDITIONAL[Q*_91 = MATCHING_SUPPLIED + AD-104 update + DIRAC; history path-dependent at (1,1,1,2)]

| premise task | provenance | label |
|---|---|---|
| T6555 | EXPLICIT_USER_DECISION | PART_OF_AD-104_PREMISE (paragraphs 120 and 655 do not mention point masses; no quote manufactured) |
| T6557 | EXPLICIT_USER_DECISION | UPDATE_FORCED_GIVEN[AD-104 + AFFINE_MAP + WEAK_STAR_CONTINUOUS + DIRAC_COMPATIBLE; finite positive Radon on compact polytopes, F linear projection] |
| T6579 | PREMISE_SUPPLIED | MATCHING_SUPPLIED[no S5-equivariant axis matching: Pi != S5 at 2/2 frame vertices] |
| T6580 | PREMISE_SUPPLIED | D_FOLD_CONDITIONAL[supplied Q; residual U(3) x U(2)] |
| T6582 | PREMISE_SUPPLIED | TT_CONDITIONAL[frame] retained (S-FRAME S_d-equivariant on boxes; no S5-equivariant identification) |
| T6585 | PREMISE_SUPPLIED | A1_CONDITIONAL[Q supplied; residual U(3) x U(2)] |
| T6589 | PREMISE_SUPPLIED | CONDITIONAL[coherence => NPU/A3 given a coherent Q-section; reducible on 16/17 components, witness CX86-PENCIL] |
| T6590 | PREMISE_SUPPLIED | CASCADE_CONDITIONAL[Q*_91] |
| T6599 | PREMISE_SUPPLIED | CASCADE_CONDITIONAL[Q*_91 = MATCHING_SUPPLIED + AD-104 update + DIRAC; history path-dependent at (1,1,1,2)] |
| T6618 | PREMISE_SUPPLIED | NOT_DERIVED[non-abelian links: edge stabiliser U(3) x U(2) on 258 traversals; G_SM-valued links extra structure] |
| T6630 | DECLARED | REPRODUCED[S90 typed classifier 129 / 258]; LOCAL CONDITIONAL[orientation DECLARED] |
| T6632 | DECLARED | DECLARED[ORIENT provenance unchanged] |
| T6675 | EXPLICIT_USER_DECISION | SST91_SPLIT_ALL[LOCAL=CONDITIONAL, UPDATE=CONDITIONAL, SELECTION_CASCADE=PATH_DEPENDENT_OR_NO_GO, ORIENTATION=PATH_DEPENDENT_OR_NO_GO, TRANSPORT_FIELD=PATH_DEPENDENT_OR_NO_GO, FAMILY=UNDERDETERMINED] => NOT_ESTABLISHED (AD-85 pending; comparator only) |
| T6685 | PREMISE_SUPPLIED | NOT_DERIVED[P1/P8/P9 referenced only through proved maps; no LOCAL -> Higgs/Yukawa map proved in Session 91] |

## Gate v26
GATE_V26[6/6 synthetic terminals; 3 negative controls rejected; terminal by code]

## Cascade-to-SM diagram (from S91 T-verdicts, Rule 64)
| arrow | S91 source verdicts | class (worst) |
|---|---|---|
| TransitionState->selector | T6558 PROVEN, T6559 CONDITIONAL | CONDITIONAL |
| selector->update | T6557 CONDITIONAL | CONDITIONAL |
| update->retrigger | T6563 PROVEN | PROVEN |
| retrigger->history | T6561 PROVEN, T6562 PATH_DEPENDENT_OR_NO_GO | PATH_DEPENDENT_OR_NO_GO |
| history->D_FOLD | T6580 CONDITIONAL | CONDITIONAL |
| D_FOLD->two-fold A1 edge | T6585 CONDITIONAL, T6592 PROVEN | CONDITIONAL |
| history->orientation | T6636 NOT_DERIVED, T6639 PATH_DEPENDENT_OR_NO_GO | PATH_DEPENDENT_OR_NO_GO |
| coherence->NPU/A3 | T6589 CONDITIONAL | CONDITIONAL |
| oriented edge->LOCAL SM | T6630 CONDITIONAL | CONDITIONAL |
| LOCAL->gauge field | T6619 PATH_DEPENDENT_OR_NO_GO | PATH_DEPENDENT_OR_NO_GO |
| LOCAL->Higgs/Yukawa | T6685 NOT_DERIVED | NOT_DERIVED |
| LOCAL->family | T6664 UNDERDETERMINED | UNDERDETERMINED |

## Computed ablation (T6672)
| premise removed | layers changed | gate code |
|---|---|---|
| T6555 | - | 2 |
| T6557 | UPDATE | 2 |
| T6579 | - | 2 |
| T6580 | - | 2 |
| T6582 | - | 2 |
| T6585 | - | 2 |
| T6589 | - | 2 |
| T6590 | - | 2 |
| T6599 | - | 2 |
| T6618 | - | 2 |
| T6630 | LOCAL | 2 |
| T6632 | - | 2 |
| T6675 | - | 2 |
| T6685 | - | 2 |

## S90 open items (T6684)
| S90 item | S91 task | class | verdict |
|---|---|---|---|
| U-ISO-RELAX | T6556 | PROVEN | PROVEN[class: U0 = U-RESTRICT inside; U1 = U-RECOMPUTE, U2, U_1/2, U-ISO-RELAX outside (Dirac); U-NONE ill-typed] |
| symbolic families | T6566 | PROVEN | PROVEN_AND_IMPLEMENTED[exact rational family W90(t), t = 0..5] |
| locality | T6586 | CONDITIONAL | LOCALITY_CANDIDATE[closed star in the native complex; \|R(x)\| 2..7; complex-relative] |
| Q minimality | T6591 | PROVEN | PROVEN[Q*_91 minimal by removal: AD-104 (state type), DIRAC (update), matching (Q), locality (region) each necessary by T6552-T6554, T6579, T6586] |
| S+ transport | T6602 | PROVEN | PROVEN[S+ lift projective: Phi* Phi = P_N + s P_Q on 129; Spin(10) lift up to sign x U(1) torsor] |
| Hom_h | T6654 | CONDITIONAL | RECONCILED[Hom(N, Q): H^1 = C (holomorphically non-split tautological extension, S90 Ext^1_h = 1); split smoothly by h (Ext^1_lc = 0)] |
| gate object | T6677 | PROVEN | GATE_V26[6/6 synthetic terminals; 3 negative controls rejected; terminal by code] |
| L1-L4 | T6670 | UNDERDETERMINED | UNDERDETERMINED[condition not met: L1-L4 were not recomputed in Session 91; the S89 evidence TASK6191_PLUS_L1L4.json is carried unchanged (present)] |

## R91 residual ledger (T6678)
| task | class | transitive dependants | verdict |
|---|---|---|---|
| T6575 | UNDERDETERMINED | 70 | STAR_FRAME_SCOPED[frame determined at 2/81 vertices; full stabiliser T^5 x\| Pi with \|Pi\| = 6, 24] |
| T6586 | CONDITIONAL | 56 | LOCALITY_CANDIDATE[closed star in the native complex; \|R(x)\| 2..7; complex-relative] |
| T6555 | CONDITIONAL | 55 | PART_OF_AD-104_PREMISE (paragraphs 120 and 655 do not mention point masses; no quote manufactured) |
| T6557 | CONDITIONAL | 54 | UPDATE_FORCED_GIVEN[AD-104 + AFFINE_MAP + WEAK_STAR_CONTINUOUS + DIRAC_COMPATIBLE; finite positive Radon on compact polytopes, F linear projection] |
| T6609 | PATH_DEPENDENT_OR_NO_GO | 51 | LEVI_IRREDUCIBLE[witness CX86-PENCIL, a.e. representative (classes A, B)]; LEVI_REDUCIBLE on 16 components; class C extra structure |
| T6618 | NOT_DERIVED | 49 | NOT_DERIVED[non-abelian links: edge stabiliser U(3) x U(2) on 258 traversals; G_SM-valued links extra structure] |
| T6619 | PATH_DEPENDENT_OR_NO_GO | 48 | CONNECTION_NO_GO_SCOPED[native vertex transport: witness CX86-PENCIL (no invariant 2-plane a.e.); 94 representative-dependent triangles] |
| T6648 | PATH_DEPENDENT_OR_NO_GO | 42 | NO_GLOBAL_LEVI_ACTION[witness CX86-PENCIL; reducible on 16 components] |
| T6562 | PATH_DEPENDENT_OR_NO_GO | 39 | HISTORY_PATH_DEPENDENT[(1,1,1,2)] (fixed local region) |
| T6650 | CONDITIONAL | 39 | INDEX[chi(Gr_C(2,5), O(k)) = 1, 10, 50, 175 (k = 0..3), constant family; BWB MODULO AD-83] |
| T6623 | NOT_DERIVED | 37 | NO_ORIENTATION_DATUM[T_yx T_xy scalar on 129/129; transition sign undefined] |
| T6588 | PATH_DEPENDENT_OR_NO_GO | 36 | HISTORY_PATH_DEPENDENT[(1,1,1,2); holonomy maps star frames to star frames at 0 frame vertices] |
| T6624 | PATH_DEPENDENT_OR_NO_GO | 36 | MONODROMY[SAME_ROLE: Z2 on 94/94 triangles, 58/65 odd fundamental cycles; ALTERNATING undefined at 58 vertices of degree >= 3; TRANSPORT undefined] |
| T6579 | CONDITIONAL | 34 | MATCHING_SUPPLIED[no S5-equivariant axis matching: Pi != S5 at 2/2 frame vertices] |
| T6580 | CONDITIONAL | 33 | D_FOLD_CONDITIONAL[supplied Q; residual U(3) x U(2)] |
| T6651 | CONDITIONAL | 32 | VANISHING_MODULO[AD-83: Kodaira/BWB not formalised; kernel = index not proved in-repo; cokernel addressed] |
| T6585 | CONDITIONAL | 31 | A1_CONDITIONAL[Q supplied; residual U(3) x U(2)] |
| T6652 | UNDERDETERMINED | 31 | INDEX_ONLY |
| T6599 | CONDITIONAL | 30 | CASCADE_CONDITIONAL[Q*_91 = MATCHING_SUPPLIED + AD-104 update + DIRAC; history path-dependent at (1,1,1,2)] |
| T6626 | BLOCKED | 28 | BLOCKED_WITH_EXACT_REASON[81/73 not explained: transport carries no orientation; earlier explanation not re-derivable] |
| T6627 | PATH_DEPENDENT_OR_NO_GO | 28 | CHIRALITY_FAILURES[SAME_ROLE 14 complexes, ALTERNATING 13 complexes over 350 overlaps] |
| T6635 | NOT_DERIVED | 28 | NOT_DERIVED[star-induced orientation: Pi-fixed lines 2 (CX-PL v0), 1 (PENCIL v0); the order of a fixed pair is a convention] |
| T6636 | NOT_DERIVED | 28 | NOT_DERIVED[cascade order orientation inconsistent on overlaps (81/73)] |
| T6639 | PATH_DEPENDENT_OR_NO_GO | 27 | MONODROMY_OBSTRUCTED[Z2] (SAME_ROLE; non-vacuous overlaps; ALTERNATING undefined; transport carries no orientation) |
| T6664 | UNDERDETERMINED | 27 | FAMILY_UNDERDETERMINED[twist not native; INDEX_ONLY; BWB MODULO AD-83] |
| T6673 | NOT_DERIVED | 25 | COMPARATOR_v2.3[gauge structure NOT_DERIVED; full holonomy partial; permutation image Fock-model only; orientation rows not derived; non-abelian residual not derived] |
| T6674 | PATH_DEPENDENT_OR_NO_GO | 23 | SST91_STRICT[LOCAL=CONDITIONAL, UPDATE=CONDITIONAL, SELECTION_CASCADE=PATH_DEPENDENT_OR_NO_GO, ORIENTATION=PATH_DEPENDENT_OR_NO_GO, TRANSPORT_FIELD=PATH_DEPENDENT_OR_NO_GO, FAMILY=UNDERDETERMINED] => NOT_ESTABLISHED |
| T6675 | PATH_DEPENDENT_OR_NO_GO | 23 | SST91_SPLIT_ALL[LOCAL=CONDITIONAL, UPDATE=CONDITIONAL, SELECTION_CASCADE=PATH_DEPENDENT_OR_NO_GO, ORIENTATION=PATH_DEPENDENT_OR_NO_GO, TRANSPORT_FIELD=PATH_DEPENDENT_OR_NO_GO, FAMILY=UNDERDETERMINED] => NOT_ESTABLISHED (AD-85 pending; comparator only) |
| T6676 | PATH_DEPENDENT_OR_NO_GO | 22 | SST91_STATEMENT[6 layers, Q*_91, P*, provenance, 9 non-claims] terminal NOT_ESTABLISHED |
| T6590 | CONDITIONAL | 3 | CASCADE_CONDITIONAL[Q*_91] |
| T6559 | CONDITIONAL | 1 | CONDITIONAL[S-FRAME under U0 = coordinate deletion; two-step defined 35/84, 70/210; building frame needs a matching: TT_CONDITIONAL[frame]] |
| T6582 | CONDITIONAL | 0 | TT_CONDITIONAL[frame] retained (S-FRAME S_d-equivariant on boxes; no S5-equivariant identification) |
| T6589 | CONDITIONAL | 0 | CONDITIONAL[coherence => NPU/A3 given a coherent Q-section; reducible on 16/17 components, witness CX86-PENCIL] |
| T6595 | BLOCKED | 0 | BLOCKED_WITH_EXACT_REASON[no vertex-native non-scalar tensor (T6573); AD-102] |
| T6611 | PATH_DEPENDENT_OR_NO_GO | 0 | STAR_FRAME_NOT_PRESERVED[0/3, 0/6 cycle generators at the frame vertices] |
| T6615 | BLOCKED | 0 | BLOCKED_WITH_EXACT_REASON[Berry/Kato needs path maps beyond edges; no flat transport] |
| T6630 | CONDITIONAL | 0 | REPRODUCED[S90 typed classifier 129 / 258]; LOCAL CONDITIONAL[orientation DECLARED] |
| T6631 | NOT_DERIVED | 0 | NOT_DERIVED[orientation_assignment per trivialisation: 258 trivialisations, 350 overlaps; native section absent] |
| T6632 | CONDITIONAL | 0 | DECLARED[ORIENT provenance unchanged] |
| T6654 | CONDITIONAL | 0 | RECONCILED[Hom(N, Q): H^1 = C (holomorphically non-split tautological extension, S90 Ext^1_h = 1); split smoothly by h (Ext^1_lc = 0)] |
| T6656 | PATH_DEPENDENT_OR_NO_GO | 0 | NO_COMMON_F[obstruction: Levi-irreducible witness CX86-PENCIL] |
| T6658 | CONDITIONAL | 0 | MODULO[AD-83: BWB scope U(5)-homogeneous bundles on Gr_C(2,5)] |
| T6685 | NOT_DERIVED | 0 | NOT_DERIVED[P1/P8/P9 referenced only through proved maps; no LOCAL -> Higgs/Yukawa map proved in Session 91] |

## Non-claims (T6679)
- AD-97 adoption NOT YET (nothing adopted)
- AD-104 is an explicit state-type premise
- affinity, weak* continuity and Dirac compatibility are not derived from the source
- no native Q selection
- no native connection, no gauge group G_SM
- no family multiplicity
- comparator assumptions (v2.3 target data)
- BWB / Kodaira MODULO AD-83
- STRICT governs; SPLIT_ALL comparator only (AD-85 pending)

## Verdicts (Block G)
| task | ★ | class | provenance | verdict |
|---|---|---|---|---|
| T6666 |  | PROVEN | FINITE_COMPUTATION | PROVEN[provenance propagated to 117 computed verdicts] |
| T6667 |  | PROVEN | FINITE_COMPUTATION | PROVEN[provenance table in PROVENANCE_S91.md] |
| T6668 |  | PROVEN | FINITE_COMPUTATION | PROVEN[Rule 47 cap evaluated on 6 layers; capped: 0] |
| T6669 |  | PROVEN | FINITE_COMPUTATION | PROVEN[M91 semantics: 8 provenance object types] |
| T6670 |  | UNDERDETERMINED | EXTERNAL_COMPARATOR | UNDERDETERMINED[condition not met: L1-L4 were not recomputed in Session 91; the S89 evidence TASK6191_PLUS_L1L4.json is carried unchanged (present)] |
| T6671 |  | NOT_DERIVED | DECLARED | NOT_DERIVED[condition not met: no L2 proof objects were produced in Session 91] |
| T6672 |  | PROVEN | FINITE_COMPUTATION | PROVEN[14 supplied/declared premises ablated; 2 change a layer class] |
| T6673 | ★ | NOT_DERIVED | EXTERNAL_COMPARATOR | COMPARATOR_v2.3[gauge structure NOT_DERIVED; full holonomy partial; permutation image Fock-model only; orientation rows not derived; non-abelian residual not derived] |
| T6674 | ★ | PATH_DEPENDENT_OR_NO_GO | THEOREM | SST91_STRICT[LOCAL=CONDITIONAL, UPDATE=CONDITIONAL, SELECTION_CASCADE=PATH_DEPENDENT_OR_NO_GO, ORIENTATION=PATH_DEPENDENT_OR_NO_GO, TRANSPORT_FIELD=PATH_DEPENDENT_OR_NO_GO, FAMILY=UNDERDETERMINED] => NOT_ESTABLISHED |
| T6675 | ★ | PATH_DEPENDENT_OR_NO_GO | EXPLICIT_USER_DECISION | SST91_SPLIT_ALL[LOCAL=CONDITIONAL, UPDATE=CONDITIONAL, SELECTION_CASCADE=PATH_DEPENDENT_OR_NO_GO, ORIENTATION=PATH_DEPENDENT_OR_NO_GO, TRANSPORT_FIELD=PATH_DEPENDENT_OR_NO_GO, FAMILY=UNDERDETERMINED] => NOT_ESTABLISHED (AD-85 pending; comparator only) |
| T6676 | ★ | PATH_DEPENDENT_OR_NO_GO | THEOREM | SST91_STATEMENT[6 layers, Q*_91, P*, provenance, 9 non-claims] terminal NOT_ESTABLISHED |
| T6677 | ★ | PROVEN | FINITE_COMPUTATION | GATE_V26[6/6 synthetic terminals; 3 negative controls rejected; terminal by code] |
| T6678 |  | PROVEN | FINITE_COMPUTATION | PROVEN[43 residuals ranked by transitive dependants] |
| T6679 |  | PROVEN | FINITE_COMPUTATION | PROVEN[9 non-claims (Java NONCLAIMS)] |
| T6680 |  | PROVEN | FINITE_COMPUTATION | PROVEN[write_session91.py reads JSON only; no literal result statuses] |
| T6681 | ★ | PROVEN | FINITE_COMPUTATION | DIAGRAM_FROM_T_VERDICTS[12 arrows; worst class over Session 91 sources; recomputed by the verifier] |
| T6682 | ★ | PROVEN | FINITE_COMPUTATION | STAR_DISCIPLINE[83/83 star tasks of Blocks B-G with terminal verdicts; violations 0] |
| T6683 |  | PROVEN | FINITE_COMPUTATION | PROVEN[narrative-evidence map written (TASK6531_PLUS_NARRATIVE_MAP.json)] |
| T6684 |  | PROVEN | FINITE_COMPUTATION | PROVEN[S90 open items mapped to S91 verdicts (table 36 / SST91 doc)] |
| T6685 |  | NOT_DERIVED | PREMISE_SUPPLIED | NOT_DERIVED[P1/P8/P9 referenced only through proved maps; no LOCAL -> Higgs/Yukawa map proved in Session 91] |
| T6686 |  | PROVEN | THEOREM | PROVEN[Lean (version 4.15.0, x86_64-unknown-linux-gnu, commit 11651562caae, Release); 9 theorems; no Mathlib (measure-theoretic extension not formalised)] |
| T6687 |  | PROVEN | FINITE_COMPUTATION | PROVEN[3 Lean negative controls fail as required; verifier mutants killed 34/34] |
| T6688 |  | PROVEN | FINITE_COMPUTATION | PROVEN[STRUCT91 object from T-verdicts] |
| T6689 |  | PROVEN | FINITE_COMPUTATION | PROVEN[10 ranked obligations from T6701, each tied to an S91 verdict] |
| T6690 |  | PROVEN | FINITE_COMPUTATION | PROVEN[docs/audit/SST91_LAYERED_STRUCTURAL_SM_THEOREM.md generated] |
