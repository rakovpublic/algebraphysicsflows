# Session 84 report — T5341–T5510 (SST-84 residue reduction)

Date 2026-12-18. Input: public `65cb2c51` + Session 83 bundle tip `b7a4d694`; preregistration `76853866`; HEAD at writing `e57abb0e`. Vocabulary per prompt §0.3.

**Top line:** SST-84: HC + T_pre + Λ_gen⁻ + R84 ⊢ S1–S11 (CONDITIONAL), with R84 = [SEL] (8) + [FAM] (1) + 14 Λ_gen atoms (4 NO_GO_SCOPED, 10 BLOCKED_WITH_EXACT_REASON), against S83 2 classes + 18 atoms (12 BLOCKED + 6 INDEPENDENT). 6 Λ_gen atoms DERIVED_OVER[I84]: 4 that were residues in S83 (D0_EQ_M, F_ALIGN, X22, X23b) and 2 that were ELIMINABLE (SPINZ4, X10). **SM NOT_DERIVED; 0/54 N-gates; AD-51 NOT YET; S3 frozen.** Next pointer T5511.

Non-claims: physical compactification mechanism and transition multiplicity n; spacetime dynamics; Lorentz structure; physical spin–statistics; masses, couplings and values; N-gates (0/54); adoption (AD-51 NOT YET).

Verification: clean compile mvn -o -q clean compile: exit 0, 20 s, 2026-12-18T03:01:22Z, Temurin 17.0.21.1, Maven 3.9.11; focused Maven focused Maven (Session70-84 critical derivation tests + ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest): exit 0, Tests run: 111, Failures: 0, Errors: 0, Skipped: 0, 400 s; independent Python 10/10 PASS (58.3 s); verifier 22/22 PASS, mutations 19/19. Full suite NOT_RUN_RESOURCE_LIMIT; CI_NOT_RUN.

## Table 1. Input state, history reconciliation and restoration
| item | value |
|---|---|
| public head | 65cb2c5181cf54e8fd1c023d6fb1cfe2f8ccd883 |
| bundle tip (session83) | b7a4d694e2704f23bf23e19aeead707e464742a0 |
| S84-PREREG | 76853866de45fafcc7080f30f8a2368e819e7319 |
| reconciliation | -s ours merge; SST83_STRUCTURAL_SM_THEOREM.md restored; pax_global_header removed; 84 mode-only diffs |
| operations | 4340 → 4372 (+32) |
| graph | v18 1542/3502/96 EXT → v19 1636/3756/97 EXT, 0 violations |

## Table 2. AD-46..AD-51
| id | decision |
|---|---|
| AD-46 | YES — LOCKED |
| AD-47 | NOT YET — LOCKED |
| AD-48 | YES — LOCKED |
| AD-49 | LOCKED SCOPE: representation content, algebraic carriers, deformation complexes and discrete connections/holonomy only |
| AD-50 | INVESTIGATE, NEVER ADOPT — LOCKED |
| AD-51 | NOT YET — LOCKED |

## Table 3. Errata R2–R6 and SST-83(b-ent)
See ERRATA_S83_IN_S84.md. SST-83(b-ent): C10 SST-83(b-ent): v18 gate antichain 60 members; [SEL] containment 52, entailment 60; [FAM] containment 15, entailment 60.

## Table 4. I84 grammar and frozen universes
| universe | definition |
|---|---|
| U83 | Session 83 universe reused by hash: 86 star models (84 T_nat), labels over Q(i), definitions in Session83Universe.models() |
| U84-PAIRS | all ordered label pairs of the 84 T_nat models of U83 (Pluecker encoding test) |
| U84-PLANES-F2 | all 155 two-dimensional subspaces of F_2^5 and all 2-subsets/3-subsets of them (pairwise-meeting lemma, exhaustive) |
| U84-STRATA | D-STRAT representatives: k = 1 (2 NF), 2 (5 NF), 3 (17 NF), 4 (38 NF) of Session 82 (pool tuples), the six Levi summand sums k = 1,3,4,6,7,9 of Session 83, the U83 star spans; k = 5: the pool search tuples of Session 82 mode 15 if present, else BLOCKED; k = 7 computed directly (no duality reduction assumed) |
| U84-DEF | deformation complexes of the 84 T_nat models of U83 (n <= 7 labels per star) |
| U84-CAR | carrier candidates frozen in PR-CAR-84 |
| U84-FER | field-level algebraic universe: C0(K; S+) for K the clique complexes of the U83 T_nat stars with the centre (vertices <= 8) |
| U84-GAU | finite complexes for holonomy: the U83 T_nat stars (centre p plus labels, edges = A1 adjacencies) and the closed loops of their clique complexes (triangles) |
| U84-ROOTS | root systems of roots(k), k = 1..4 (D5, E6, E7, E8); Jacobi check over all unordered triples of basis elements |

Grammar sha256 `825b6870d7d30030`; frozen in 76853866; scope rule: bounded results are NO_GO_SCOPED[U84-…] or [U83], never [I84].

## Table 5. Incidence / Plücker / Čech and the implication poset
| condition | #T_nat with C | with A3 | without A3 | certificate | verdict |
|---|---|---|---|---|---|
| CLIQUE | 29 | 13 | 16 | countermodel | strictly weaker |
| TRI | 26 | 13 | 13 | countermodel | strictly weaker |
| CECH | 26 | 13 | 13 | countermodel | strictly weaker |
| LINE | 13 | 13 | 0 | unimodular column op. | R1 to A3 |
| TRI on cliques | 13 | 13 | 0 | generator inclusion | R1 to A3 |
| CECH on single patches | 13 | 13 | 0 | generator inclusion | R1 to A3 |
| T_nat | 84 | 13 | 71 | countermodel | strictly weaker |

Plücker formula on 741/741 pairs; clique criteria on 741/741; poset: LINE ⇔ A3 ⇔ (CLIQUE ∧ TRI) ⇔ CECH on single patches; TRI, CECH, CLIQUE strictly weaker. Named countermodels:

| model | U83 idx | k | TRI | CLIQUE | CECH | LINE | A3 | H1 | SL5 DEG rate | #patches |
|---|---|---|---|---|---|---|---|---|---|---|
| plane (Λ²N, T5368) | 12 | 3 | 0 | 1 | 0 | 0 | 0 | 6 | 8/15 | 1 |
| two-line (T5369) | 13 | 2 | 0 | 1 | 0 | 0 | 0 | 14 | 7/10 | 1 |
| two-line (T5369) | 14 | 2 | 1 | 0 | 1 | 0 | 0 | 12 | 1/5 | 2 |
| ℓ∧L / P4 (T5370) | 9 | 2 | 0 | 1 | 0 | 0 | 0 | 2 | 7/10 | 1 |
| ℓ∧L / P4 (T5370) | 10 | 3 | 0 | 1 | 0 | 0 | 0 | 5 | 8/15 | 1 |
| ℓ∧L / P4 (T5370) | 11 | 4 | 0 | 1 | 0 | 0 | 0 | 8 | 9/20 | 1 |
| k = 7 summand (T5371) | 25 | 7 | 0 | 0 | 0 | 0 | 0 | 22 | 24/245 | 5 |
| A3 line (reference) | 0 | 1 | 1 | 1 | 1 | 1 | 1 | 0 | 6/5 | 1 |

## Table 6. HM weights, KN strata and extremal selections
| k | #subsets | max RAW | #att. | max DEG | #att. |
|---|---|---|---|---|---|
| 1 | 10 | 6/5 | 10 | 6/5 | 10 |
| 2 | 45 | 14/5 | 30 | 7/10 | 30 |
| 3 | 120 | 24/5 | 30 | 8/15 | 30 |
| 4 | 210 | 36/5 | 5 | 9/20 | 5 |
| 5 | 252 | 6 | 60 | 6/25 | 60 |
| 6 | 210 | 36/5 | 5 | 1/5 | 5 |
| 7 | 120 | 24/5 | 30 | 24/245 | 30 |
| 8 | 45 | 14/5 | 30 | 7/160 | 30 |
| 9 | 10 | 6/5 | 10 | 2/135 | 10 |
| 10 | 1 | 0 | 1 | 0 | 1 |

| principle | #selected (mode 0, before A3) | sha48 | with A3 | without A3 | = A3 class | inside A3 | sha unchanged |
|---|---|---|---|---|---|---|---|
| MAX_STAB | 4 | 259845613880563 | 4 | 0 | 0 | 1 | 1 |
| RIGID | 10 | 424884310865 | 4 | 6 | 0 | 0 | 1 |
| MIN_H1 | 10 | 424884310865 | 4 | 6 | 0 | 0 | 1 |
| MAX_DEG_SL5 | 13 | 28142679615624 | 13 | 0 | 1 | 1 | 1 |
| MAX_RAW_SL5 | 3 | 219554987140819 | 0 | 3 | 0 | 0 | 1 |
| MAX_DEG_SPIN | 13 | 28142679615624 | 13 | 0 | 1 | 1 | 1 |
| MAX_RAW_SPIN | 1 | 25732187831056 | 0 | 1 | 0 | 0 | 1 |
| MIN_SPAN | 13 | 28142679615624 | 13 | 0 | 1 | 1 | 1 |

## Table 7. Deformation complexes
d1∘d0 = 0 on 84/84; unobstructed 84; H¹ = 0 on 10 (4 A3, 6 non-A3); A3 not open in 9/13.

## Table 8. Jordan pair and Peirce
| quantity | value |
|---|---|
| Jordan-pair samples / failures | 40 / 0 |
| Peirce (1,6,3) labels | 360/360 |
| V0 dual-dependent | 234 |
| Peirce-2 equivalent models = A3 | 13 = 13 |
| tripotent class = A3 | 13 = 13 |

## Table 9. [SEL] terminal verdict
| route | result | label |
|---|---|---|
| incidence (TRI, CECH, CLIQUE) | R1 on cliques / single patches, strictly weaker otherwise | NO_GO_SCOPED[U83] |
| GIT / KN (DEG) | DEG-max = A3 on 84/84 | needs P_KN_DEG (TARGET_SHAPED) |
| deformation rigidity | rigid set ≠ A3 | NO_GO_SCOPED[U83] |
| extremal principles | 3 = A3 (R1), 1 ⊂ A3, 4 non-A3 | R1 / NO_GO |
| Jordan / Peirce / tripotent | Peirce-2 = A3, tripotent class = A3 | R1; event map BLOCKED |
| reduction functional | 0 candidates in predating texts | BLOCKED |
| **[SEL] terminal** | no native selector | **NO_GO_SCOPED[U83]** |

## Table 10. θ-frame absorption and selection–family incompatibility
k = 3 orbits 17, fully absorbed 2; θ-module g1 = 30 = 10 weights × 3; complete W 0 ⇒ NO_GO_SCOPED[U84-CAR].

## Table 11. θ-grading, E8 ⊃ SU(3) × E6, chirality firewall
| quantity | value |
|---|---|
| g0 / g1 / g2 | 86 / 81 / 81 |
| A2 classes × size | 3 × 27 |
| E6 classes × multiplicity | 27 × 3 |
| real (g2 = −g1) | 1 |
| 16 in g1 / 16bar in g2 / net | 3 / 3 / 0 |

## Table 12. Commutant / F_λ / Schur–Weyl
| quantity | value |
|---|---|
| dim stab / l_M | 19 / 13 |
| commutant of l_M on S+ | 6 |
| isotypic types / max multiplicity | 6 / 1 |
| so(10)-commutant on S+ | 1 |
| F_ALIGN | DERIVED_OVER[I84] |

## Table 13. Carrier search, index and PR-NUM-4 census
| id | candidate | S+ | S− | net | native | carrier |
|---|---|---|---|---|---|---|
| CAR-1 | Hom_so10(S+, S+) | 1 | 0 | 1 | 1 | 0 |
| CAR-2 | Hom_so10(S+, S+ (x) V) | 0 | 1 | -1 | 1 | 0 |
| CAR-3 | Hom_so10(S+, Lambda^2 V (x) S+) | 1 | 0 | 1 | 1 | 0 |
| CAR-4 | H^0(Gr(2,5), O(1)) (Borel-Weil) | 0 | 0 | 0 | 1 | 0 |
| CAR-5 | H^0(OG+(5,10), O(1)) = S+* | 0 | 1 | -1 | 1 | 0 |
| CAR-6 | ker of the transporter difference operator on C0(K; S+) for the U83 T_nat stars | 1 | 0 | 1 | 1 | 0 |
| CAR-7 | theta multiplicity space of Lambda^2 C^5 (x) C^3 (k = 3) | 0 | 0 | 0 | 1 | 0 |
| CAR-8 | E8 g1 = (3,27) under A2 x E6 | 3 | 3 | 0 | 0 | 0 |
| CAR-9 | Peirce summands V2 + V1 + V0 of a primitive tripotent | 0 | 0 | 0 | 1 | 0 |

| # | entry (PR-NUM-4) | value | defined | canonical | native | type | = 3 | carrier | verdict |
|---|---|---|---|---|---|---|---|---|---|
| 0 | dim N (A1 edge) | 3 | 1 | 1 | 1 | subspace dim | 1 | 0 | NUMERICAL_COINCIDENCE |
| 1 | projective rigidity of PGL2 | 3 | 1 | 1 | 1 | frame size | 1 | 0 | NUMERICAL_COINCIDENCE |
| 2 | number of Peirce summands of a primitive tripotent | 3 | 1 | 1 | 1 | summand count | 1 | 0 | NUMERICAL_COINCIDENCE |
| 3 | dim V0 (Peirce-0) = dim Lambda^2 N | 3 | 1 | 0 | 1 | subspace dim | 1 | 0 | NUMERICAL_COINCIDENCE |
| 4 | frame dimension k of the k = 3 theta module | 3 | 1 | 0 | 0 | grading index (input) | 1 | 0 | NUMERICAL_COINCIDENCE |
| 5 | dim of the A2 fundamental in E8 > A2 x E6 | 3 | 1 | 0 | 0 | module dim | 1 | 0 | NUMERICAL_COINCIDENCE |
| 6 | number of E6 27-copies in E8 g1 | 3 | 1 | 0 | 0 | copy count | 1 | 0 | NUMERICAL_COINCIDENCE |
| 7 | dim H^0(OG+, O(1)) | 16 | 1 | 1 | 1 | module dim | 0 | 0 | not 3 |
| 8 | dim H^0(Gr(2,5), O(1)) | 10 | 1 | 1 | 1 | module dim | 0 | 0 | not 3 |
| 9 | number of chirality classes of S+ under l_M (types) | 6 | 1 | 0 | 0 | class count | 0 | 0 | not 3 |
| 10 | dim of the Cartan subspace of the k = 5 theta group (if computed) | 2 | 1 | 1 | 1 | subspace dim | 0 | 0 | not 3 |
| 11 | cascade integer N - 4 (R6: N not native) | — | 0 | 0 | 0 | copy count | 0 | 0 | REMOVED (ill-defined) |
| 12 | number of nontrivial sl2 eigenvalue strings | — | 0 | 0 | 0 | class count | 0 | 0 | REMOVED (ill-defined) |
| 13 | order of the volume element | 2 | 1 | 1 | 1 | order | 0 | 0 | not 3 |

Index: BLOCKED (N fitted posterior; n_j not native).

## Table 14. S6.count, completeW and align terminals
| terminal | verdict |
|---|---|
| S6.count | NO_GO_SCOPED[U84-CAR] |
| S6.completeW | CONDITIONAL on [FAM] (one W per copy native) |
| S6.align | CONDITIONAL on [FAM] (F_ALIGN derived) |

## Table 15. Fermion carrier and U_fer
| quantity | value |
|---|---|
| complexes / d0 = m | 84 / 84 |
| Clifford defects | 0 |
| ω on S+ / S− / order | 1 / -1 / 2 |
| U_fer independence | D0_EQ_M DERIVED_OVER[I84] (replaces FLAG_LEVEL); X_TENSOR BLOCKED (AD-49) |

## Table 16. Deformation of labellings, N_e, stabiliser action, then labels
| step | value |
|---|---|
| dim T_p / N_e | 11 / 5 |
| P_p-invariant proper subspaces of N_e | 0 |
| after [SEL]: l_M blocks | 3 + 2, Y = 2, -3 |
| doublet–triplet match | 1 (CONDITIONAL on [SEL]) |

## Table 17. Unipotent transporters, holonomy, curvature
| quantity | value |
|---|---|
| edges / ok / inverse | 772 / 772 / 772 |
| triangles / trivial | 678 / 678 |
| holonomy Lie algebra dim | 0 |
| X_GAUGE | NO_GO_SCOPED[U84-GAU] |

## Table 18. Clifford Yukawa
mult C = 0, mult V = 1; Γ(ψ,ψ) = 0 on 360/360; Γ = 0 ⇔ A1 on 741/741.

## Table 19. Field-residue verdicts
| atom | S84 verdict | S83 verdict | class | reason |
|---|---|---|---|---|
| D0_EQ_M | DERIVED_OVER[I84] | INDEPENDENT[Ufam] | TARGET_SHAPED | on the native carrier every multiplicity copy is one S+: d0 = m on 84/84 (clifford-carrier-84); the S83 Ufam countermodels use carriers that are not native |
| F_ALIGN | DERIVED_OVER[I84] | INDEPENDENT[Ufam] | TARGET_SHAPED | native algebraic carrier C^0(K; S+) = S+ (x) C^V (clifford-carrier-84) and End_so10(S+) = C (commutant-84): Schur-Weyl gives one multiplicity space for every component (align flag 1) |
| SPINZ4 | DERIVED_OVER[I84] | ELIMINABLE | TARGET_SHAPED | nu16 = 15 (m - mbar) + d0_total with D0_EQ_M derived and mbar = 0 (the native carrier is S+ only: omega = +1, clifford-carrier-84) |
| X22 | DERIVED_OVER[I84] | BLOCKED_WITH_EXACT_REASON | GENERIC | entailed by the A1 clause dim(L_p cap L_y) = 3: Pluecker theorem (plucker-84 5356) gives y = s p + Psi(u) with u decomposable (rank one) on 360/360 labels |
| X23b | DERIVED_OVER[I84] | BLOCKED_WITH_EXACT_REASON | GENERIC | entailed by the A1 clause: a non-pure D5 spinor has dim L_y = 1 (L_y = span Q(y); plucker-84 25356, 12/12), so dim(L_p cap L_y) = 3 forces purity (cone admissibility) |
| X_GAUGE | NO_GO_SCOPED[U84-GAU] | BLOCKED_WITH_EXACT_REASON | GENERIC | U84-GAU (native chart transport): 772/772 unipotent transporters commute, 678/678 triangles have trivial holonomy (unipotent-transport-84, holonomy-84): the native transport is flat abelian, no independent G''-valued link field |
| X_TENSOR | BLOCKED_WITH_EXACT_REASON | INDEPENDENT[Ufam] | GENERIC | algebraic content derived (native carrier S+ (x) C^V); the remaining S_L Lorentz-spinor factor is outside the algebraic scope (AD-49: Lorentz BLOCKED) |
| X_TENSOR_SECT | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | GENERIC | sector-wise split subsumed by the aligned native carrier; the S_L Lorentz factor is BLOCKED (AD-49) |

## Table 20. Chevalley bracket and D-STRAT k = 3, 4, 5
| k | rank | dim g | #roots | triples | Jacobi fail | antisym fail |
|---|---|---|---|---|---|---|
| 1 | 5 | 45 | 40 | 14190 | 0 | 0 |
| 2 | 6 | 78 | 72 | 76076 | 0 | 0 |
| 3 | 7 | 133 | 126 | 383306 | 0 | 0 |
| 4 | 8 | 248 | 240 | 2511496 | 0 | 0 |

| k | W0-classes | candidates | certified | ambiguous | complete | full-rank | sha48 |
|---|---|---|---|---|---|---|---|
| 1 | 109 | 3 | 3 | 0 | 1 | 2 | 168201528498897 |
| 2 | 1286 | 8 | 8 | 0 | 1 | 5 | 281306690425060 |
| 3 | 22940 | 25 | 25 | 0 | 1 | 17 | 10691027489250 |
| 4 | 1196412 | 64 | 63 | 1 | 0 | 38 | 62320829418263 |

k = 5: Z/5 g0 48, g_i 50; Cartan dim 2 NUMERICAL; little Weyl group BLOCKED.

## Table 21. R84 and SST-84
| atom | verdict | S83 verdict | class | in R84 |
|---|---|---|---|---|
| A1 | NO_GO_SCOPED[U83] | INDEPENDENT[U83] | GENERIC | yes |
| CLIFFOLD | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | TARGET_SHAPED | yes |
| D0_EQ_M | DERIVED_OVER[I84] | INDEPENDENT[Ufam] | TARGET_SHAPED | no |
| D_FOLD | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | TARGET_SHAPED | yes |
| EXT_SEDS3 | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | TARGET_SHAPED | yes |
| F_ALIGN | DERIVED_OVER[I84] | INDEPENDENT[Ufam] | TARGET_SHAPED | no |
| H_UNIQUE | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | TARGET_SHAPED | yes |
| INT_FLUX_SELECT | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | TARGET_SHAPED | yes |
| INT_T2FLUX | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | TARGET_SHAPED | yes |
| N_DIST | NO_GO_SCOPED[U83] | INDEPENDENT[U83] | GENERIC | yes |
| SCALAR_U1_FLUX | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | TARGET_SHAPED | yes |
| SEL_B | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | GENERIC | yes |
| SPINZ4 | DERIVED_OVER[I84] | ELIMINABLE | TARGET_SHAPED | no |
| X10 | DERIVED_OVER[I84] | ELIMINABLE | CONVENTION | no |
| X22 | DERIVED_OVER[I84] | BLOCKED_WITH_EXACT_REASON | GENERIC | no |
| X23a | NO_GO_SCOPED[U83] | INDEPENDENT[U83] | AUTHOR_DEFINITION | yes |
| X23b | DERIVED_OVER[I84] | BLOCKED_WITH_EXACT_REASON | GENERIC | no |
| X_GAUGE | NO_GO_SCOPED[U84-GAU] | BLOCKED_WITH_EXACT_REASON | GENERIC | yes |
| X_TENSOR | BLOCKED_WITH_EXACT_REASON | INDEPENDENT[Ufam] | GENERIC | yes |
| X_TENSOR_SECT | BLOCKED_WITH_EXACT_REASON | BLOCKED_WITH_EXACT_REASON | GENERIC | yes |

Two-level count: ledger 2 classes + 14 atoms vs S83 2 classes + 18 atoms (12 BLOCKED + 6 INDEPENDENT); package level minimal size 4, core {SEL_B, X_GAUGE, X_TENSOR}. Entailment: v18 60/60 (preregistered), v19 68/68 and 68/68. Full mapping: SST84_RESIDUE_REDUCTION_THEOREM.md, TASK5341_PLUS_RESIDUES.json.

## Table 22. Derivation chain S1–S11 (P7, column all_extensions / I84 / I84_plus_R84)
| step | all_extensions | I84 | I84 + R84 |
|---|---|---|---|
| S1 | CONDITIONAL | BLOCKED | CONDITIONAL |
| S2 | CONDITIONAL | BLOCKED | CONDITIONAL |
| S3 | CONDITIONAL | BLOCKED | CONDITIONAL |
| S4 | CONDITIONAL | BLOCKED | CONDITIONAL |
| S5 | CONDITIONAL | BLOCKED | CONDITIONAL |
| S6 | CONDITIONAL | BLOCKED | CONDITIONAL |
| S7 | CONDITIONAL | BLOCKED | CONDITIONAL |
| S8 | CONDITIONAL | BLOCKED | CONDITIONAL |
| S9 | CONDITIONAL | BLOCKED | CONDITIONAL |
| S10 | CONDITIONAL | BLOCKED | CONDITIONAL |
| S11 | CONDITIONAL | BLOCKED | CONDITIONAL |
| S6_count | CONDITIONAL | BLOCKED | CONDITIONAL |
| S6_completeW | CONDITIONAL | BLOCKED | CONDITIONAL |
| S6_align | CONDITIONAL | BLOCKED | CONDITIONAL |

## Table 23. Gate v19 and STRUCT84 matrix (P7)
v19: 1636 nodes, 3756 edges, 97 EXT, 0 violations; regression [0, 0, 0, 0, 0, 0, 1, 0].

| comp. | author | all_extensions | lambda_gen_minus | plus_sel | plus_fam | plus_sel_fam | I84 | I84_plus_R84 |
|---|---|---|---|---|---|---|---|---|
| S1 | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL |
| S2 | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL |
| S3 | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL |
| S4 | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL |
| S5 | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL |
| S6 | BLOCKED | CONDITIONAL | BLOCKED | BLOCKED | CONDITIONAL | CONDITIONAL | BLOCKED | CONDITIONAL |
| S7 | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL |
| S8 | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL |
| S9 | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL |
| S10 | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL |
| S11 | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL |
| GATE | BLOCKED | CONDITIONAL | BLOCKED | BLOCKED | BLOCKED | CONDITIONAL | BLOCKED | CONDITIONAL |
| S6_count | BLOCKED | CONDITIONAL | BLOCKED | BLOCKED | CONDITIONAL | CONDITIONAL | BLOCKED | CONDITIONAL |
| S6_completeW | BLOCKED | CONDITIONAL | BLOCKED | BLOCKED | CONDITIONAL | CONDITIONAL | BLOCKED | CONDITIONAL |
| S6_align | BLOCKED | CONDITIONAL | BLOCKED | BLOCKED | CONDITIONAL | CONDITIONAL | BLOCKED | CONDITIONAL |

D-STRAT rows (own nodes):

| comp. | author | all_extensions | lambda_gen_minus | plus_sel | plus_fam | plus_sel_fam | I84 | I84_plus_R84 |
|---|---|---|---|---|---|---|---|---|
| P7.DSTRAT84 | DERIVED | DERIVED | DERIVED | DERIVED | DERIVED | DERIVED | DERIVED | DERIVED |
| P7.DSTRAT84_FULL | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED |
| P7.DSTRAT83 | DERIVED | DERIVED | DERIVED | DERIVED | DERIVED | DERIVED | DERIVED | DERIVED |

## Table 24. P1 / P8 / P9 deltas
| branch | author | all_extensions | lambda_gen_minus | plus_sel | plus_fam | plus_sel_fam | I84 | I84_plus_R84 |
|---|---|---|---|---|---|---|---|---|
| P1 | BLOCKED | CONDITIONAL | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED |
| P8 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED |
| P9 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED | BLOCKED |

No S84 construction touches P1, P8 or P9; their GATE rows are recomputed on v19 without change of construction (T5485, T5487, T5488 OPEN).

## Table 25. All 170 task verdicts
Counts: PROVEN_AND_IMPLEMENTED 81, PROVEN_COMPUTER_ASSISTED 47, BLOCKED_WITH_EXACT_REASON 13, OPEN 10, NO_GO_SCOPED 8, CONDITIONAL 4, UNDERDETERMINED 3, PARTIALLY_PROVEN 2, NUMERICAL 2. Starred (44): PROVEN_COMPUTER_ASSISTED 26, NO_GO_SCOPED 7, BLOCKED_WITH_EXACT_REASON 5, PROVEN_AND_IMPLEMENTED 4, NUMERICAL 1, CONDITIONAL 1; no starred PARTIALLY_PROVEN.

| task | ★ | title | verdict | evidence |
|---|---|---|---|---|
| T5341 |  | Branch and input snapshot | PROVEN_AND_IMPLEMENTED | Branch ccdr-derivation-audit at public head 65cb2c51; bundle tip b7a4d694 (session83); PREFLIGHT_S84.json records both trees. |
| T5342 |  | Session 83 bundle verification | PROVEN_AND_IMPLEMENTED | session83.bundle refs session80..session83, S83-PREREG/RESULTS/VERIFY/BUNDLE verified (git bundle verify) and recorded in PREFLIGHT_S84.json. |
| T5343 |  | Tree reconciliation, hygiene and restoration | PROVEN_AND_IMPLEMENTED | Trees reconciled by an -s ours merge (S84-PREREG 76853866): SST83_STRUCTURAL_SM_THEOREM.md restored, pax_global_header removed, .gitattributes kept, 84 mode-only diffs recorded. |
| T5344 |  | Session 83 source audit | PROVEN_AND_IMPLEMENTED | 19 Session 83 sources hashed (sha256) in PREFLIGHT_S84.json; predating blobs CCDR 6ed06504, Synthesis 9ac4bba1. |
| T5345 |  | Baseline reproduction | PROVEN_AND_IMPLEMENTED | Baseline: 4340 operations, graph v18 1542/3502/96 EXT/0 violations reproduced; S83 census sha48 11057418654996 recomputed by census-84 (row 5410). Focused S71-S83 tests: focused Maven (Session70-84 critical derivation tests + ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest): exit 0, Tests run: 111, Failures: 0, Errors: 0, Skipped: 0, 400 s. |
| T5346 |  | Erratum R2 and SST-83(b-ent) registration | PROVEN_COMPUTER_ASSISTED | Erratum R2 + SST-83(b-ent): own antichain of P7.STRUCT83.GATE over the S83 export: 60 members, [SEL] containment 52 but entailment 60/60, [FAM] containment 15 but entailment 60/60 (check C10). Registered under AD-46. |
| T5347 |  | Erratum R3 | PROVEN_AND_IMPLEMENTED | Erratum R3: S83 [SEL] irreducibility in G_min^R1 restated as 'no native selector at radius 1, aliases excluded'; raw G_min k = 7 stays OPEN (T5482). |
| T5348 |  | Erratum R4 | PROVEN_AND_IMPLEMENTED | Erratum R4: S83 INDEPENDENT[Ufam] verdicts of X_TENSOR, D0_EQ_M, F_ALIGN relabelled FLAG_LEVEL; field-level replacements in T5427/T5435. |
| T5349 |  | Erratum R6 | PROVEN_AND_IMPLEMENTED | Erratum R6: dim(N1 cap N2) = 1 recomputed from foldPair83 mode 3 row 5220 (cech-84 row 25359); the census entry 'N - 4' has no stated N and is removed as ill-defined (index-84 row 5405 flag). |
| T5350 |  | AD-46..AD-51 decision file | PROVEN_AND_IMPLEMENTED | docs/audit/AUTHOR_DECISIONS_S84.json: AD-46 YES, AD-47 NOT YET, AD-48 GIT YES (no action functional), AD-49 algebraic carriers only, AD-50 investigate-only, AD-51 NOT YET. |
| T5351 |  | Freeze PR-I84 | PROVEN_AND_IMPLEMENTED | PR-I84 frozen in S84-PREREG 76853866 (grammar hash, universes and bounds) before any result. |
| T5352 |  | Freeze PR-A84 | PROVEN_AND_IMPLEMENTED | PR-A84 frozen (Stream A conditions, GIT norms / linearisations, extremal-principle list of 8 principles) before any result. |
| T5353 |  | Freeze PR-B84, PR-CAR-84 and PR-C84 | PROVEN_AND_IMPLEMENTED | PR-B84, PR-CAR-84 (CAR-1..CAR-9) and PR-C84 frozen before any result; PR-NUM-4 census entries frozen in the same commit. |
| T5354 |  | Typed graph v19 schema and PR-SST-84 | PROVEN_AND_IMPLEMENTED | Typed graph v19 schema + PR-SST-84 + PR-GATE-19 frozen; v19 enforces one status per cell, FLAG_LEVEL, scope tags on NO_GO, HC as formal premise. |
| T5355 |  | S84 preregistration commit | PROVEN_AND_IMPLEMENTED | S84-PREREG commit 76853866de45fafcc7080f30f8a2368e819e7319 (ancestor of HEAD; check C8): 11 preregistered files, 170 tasks, 398 DAG edges, acyclic. |
| T5356 | ★ | Plücker encoding | PROVEN_COMPUTER_ASSISTED | plucker-84 row 5356: on all 84 T_nat models of U83, 741 label pairs satisfy dim(N_i cap N_j) = 1 + dim(P_i cap P_j) and (N_i = N_j iff P_i = P_j); A3 native = A3 via planes on 84/84. X22/X23b: row 25356. |
| T5357 | ★ | Clique theorem | PROVEN_COMPUTER_ASSISTED | clique-84 row 5357: native A1 iff u_i ^ u_j = 0 iff Gamma(y_i, y_j) = 0 on 741/741 pairs; 29 cliques, all with linear span in the pure cone; types P4 4, P3 4, both 21. Mode 1: PG(4,2) shadow. |
| T5358 | ★ | Triangle-compatibility theorem | NO_GO_SCOPED | [U83] triangle-84 row 5358: TRI holds on 26 models, A3 on 13; 13 countermodels TRI and not A3; on cliques TRI = A3 (R1). TRI does not derive A3 over U83. |
| T5359 | ★ | Čech descent | NO_GO_SCOPED | [U83] cech-84 row 5359: CECH on 26 models, 13 without A3 (multi-patch, no global section); on the 29 single-patch models CECH = A3 (R1). |
| T5360 | ★ | Gröbner elimination certificates | PROVEN_COMPUTER_ASSISTED | groebner-84 row 5360: 7 conditions; 3 R1 to A3 by membership certificates (generator inclusion / unimodular column operation), 4 strictly weaker with exact countermodels, 0 strictly stronger. |
| T5361 | ★ | Hilbert–Mumford weights | PROVEN_COMPUTER_ASSISTED | hm-weight-84 row 5361: SL5 torus rates of all 84 representatives; DEG maximum 6/5 attained by 13 models, exactly the decomposable lines (= A3). Spin(10) mode: DEG max 3/4 (j >= 2) attained by 13, all A3. |
| T5362 | ★ | Kempf–Ness stratification | PROVEN_COMPUTER_ASSISTED | kempf-ness-84 row 5362: all 1023 coordinate subspaces of Lambda^2 C^5 (k = 1..10, incl. k = 7): RAW max 36/5 at k = 4 (and 6), DEG max 6/5 only at k = 1 (10 weight lines); Spin(10) 65535 subsets: j = 2 max 3/4 on 80 adjacent pairs, j >= 3 below. |
| T5363 | ★ | Linearisation and compact-form dependence | PROVEN_COMPUTER_ASSISTED | Linearisation dependence (kempf-ness-84 rows 5362/5363): RAW selects k = 4/6 strata, DEG selects k = 1; the selection depends on the linearisation, an input (rule 5). P_KN_DEG classified TARGET_SHAPED. |
| T5364 | ★ | Deformation rigidity | PROVEN_COMPUTER_ASSISTED | deform-star-84 row 5364: d1 d0 = 0 and unobstructed on 84/84; rigid (H1 = 0) on 10 models: 4 A3, 6 not; A3 not open in 9 of 13 A3 models. Rigidity does not select A3. |
| T5365 | ★ | Extremal-principle classification | PROVEN_COMPUTER_ASSISTED | extremal-84: 8 principles recorded before the A3 join (row 15365 shas unchanged in 25365); MAX_DEG_SL5, MAX_DEG_SPIN, MIN_SPAN select exactly A3 (R1 / TARGET_SHAPED), MAX_STAB a 4-model subset of A3, RIGID / MIN_H1 / MAX_RAW_SL5 / MAX_RAW_SPIN select non-A3 models (row 35365 = 3, 1, 4). |
| T5366 |  | Refinement invariance | OPEN | Refinement invariance needs subdivision maps between complexes; U83 consists of single-vertex stars and no refinement operator is registered. |
| T5367 |  | Event-ordering invariance | OPEN | Event-ordering invariance needs ordered fold histories; the one-at-a-time rule is a premise of this branch (section 0.1) and no ordering universe is frozen. |
| T5368 |  | Plane (Λ²N) countermodel under all Block B conditions | PROVEN_COMPUTER_ASSISTED | Plane star PLANE3 (U83 model 12, k = 3) evaluated under every Block B condition (per-model rows 15356-15364); table 5 of the report. |
| T5369 |  | Two-line countermodels under all Block B conditions | PROVEN_COMPUTER_ASSISTED | Two-line stars (U83 models 13, 14) evaluated under every Block B condition; table 5. |
| T5370 |  | ℓ ∧ L (P⁴) stars under all Block B conditions | PROVEN_COMPUTER_ASSISTED | l ^ L (P4-type) stars (U83 models 9-11) evaluated under every Block B condition; table 5. |
| T5371 |  | k = 7 parabolic-invariant summand star under all Block B conditions | PROVEN_COMPUTER_ASSISTED | k = 7 parabolic-invariant summand star (U83 model 25) evaluated under every Block B condition; table 5. Raw G_min k = 7 stays OPEN (T5482). |
| T5372 |  | Register Block B operations | PROVEN_AND_IMPLEMENTED | Block B operations registered: plucker-84, clique-84, triangle-84, cech-84, groebner-84, hm-weight-84, kempf-ness-84, deform-star-84, extremal-84. |
| T5373 |  | Bounded SAT/SMT countermodel search | PROVEN_COMPUTER_ASSISTED | Bounded countermodel search = exhaustive enumeration of U83 (84 T_nat), 1023 SL5 and 65535 Spin(10) coordinate subspaces; no external SAT/SMT solver is used. |
| T5374 |  | Independent Python cross-check of Block B | PROVEN_AND_IMPLEMENTED | Independent Python C1-C3, C6 (10/10 PASS (58.3 s)). |
| T5375 |  | Typed-graph update for Block B | PROVEN_AND_IMPLEMENTED | Graph v19 nodes for Block B (SHARED.git_deg84, P7.L4.git_route84). |
| T5376 |  | Falsification watch for Block B | PROVEN_AND_IMPLEMENTED | Falsification watch: no preregistered Block B prediction failed. |
| T5377 |  | Statistics audit for Block B | PROVEN_AND_IMPLEMENTED | No statistics used: every Block B number is exact. |
| T5378 |  | Comparator isolation for Block B | PROVEN_AND_IMPLEMENTED | Comparator isolation: A3 / Sigma columns joined only in mode 1 after the mode-0 freeze (sha flags 1 on 8/8 principles). |
| T5379 |  | Literature labels for Block B | PROVEN_AND_IMPLEMENTED | Literature labels: Hilbert-Mumford, Kempf-Ness, Kirwan stratification; Pluecker relations (classical). |
| T5380 |  | Block B summary | PROVEN_AND_IMPLEMENTED | Block B summary: incidence / GIT / deformation conditions are R1 to A3 or strictly weaker; no native selector. |
| T5381 | ★ | Native Jordan pair from the D5 3-grading | PROVEN_AND_IMPLEMENTED | jordan-pair-84 row 5381: Alt5 Jordan pair of the D5 3-grading (Loos / TKK); JP1-JP3 and (1/2)[R(x),[R(x),Lambda(y)]] = R(Q_x y) exact on 40 seeded samples, constant 1. |
| T5382 | ★ | Star conditions in Peirce language | PROVEN_COMPUTER_ASSISTED | peirce-84 row 5382: all 360 labels have Peirce dims (1, 6, 3); V2 = span(u) canonical, V0 depends on the dual for 234 labels; Peirce-2 equivalence holds on exactly the 13 A3 models (R1). |
| T5383 | ★ | Event → tripotent | BLOCKED_WITH_EXACT_REASON | tripotent-star-84 row 5383: a unique per-vertex tripotent class holds on exactly the 13 A3 models (R1); the event -> tripotent map is BLOCKED: no native map from fold events to vertex-level Jordan elements (blocker 1). |
| T5384 | ★ | Native reduction functional and Stream A selection terminal | NO_GO_SCOPED | [U83] Stream A terminal: functional-search-84 finds 0 candidate reduction functionals in the predating texts (row 5384); every principle selecting A3 is R1 / TARGET_SHAPED (T5363, T5365); [SEL] stays NO_GO_SCOPED[U83]. |
| T5385 |  | Orthogonal-tripotent and frame stars | PROVEN_COMPUTER_ASSISTED | Orthogonal-tripotent / frame stars: tripotent-star-84 row 5383, unique class = A3 (R1). |
| T5386 |  | Peirce data and the τ pairing | PROVEN_COMPUTER_ASSISTED | tau pairing at Peirce level needs the dual: V0 dual-dependent on 234/360 labels (row 5382); not canonical. |
| T5387 |  | Exceptional Jordan reachability | UNDERDETERMINED | AD-50 investigate-only: the D5 3-grading gives the Alt5 pair; Albert (E6 / E7 TKK) structures appear in the E8 theta-modules (T5400) but no native route selects them. |
| T5388 |  | χ_D^sat formalisations | BLOCKED_WITH_EXACT_REASON | chi_D^sat: no formal definition on star configurations in the predating texts (functional-search-84 rows 15384: 0 candidates); kept as a premise of the branch. |
| T5389 |  | Register Block C operations | PROVEN_AND_IMPLEMENTED | Block C operations registered: jordan-pair-84, peirce-84, tripotent-star-84, functional-search-84. |
| T5390 |  | Independent Python cross-check of Block C | PROVEN_AND_IMPLEMENTED | Independent Python C2, C5 (10/10 PASS (58.3 s)). |
| T5391 |  | Typed-graph update for Block C | PROVEN_AND_IMPLEMENTED | Graph v19: Block C nodes. |
| T5392 |  | Falsification watch for Block C | PROVEN_AND_IMPLEMENTED | Falsification watch: none failed. |
| T5393 |  | Statistics audit and comparator isolation for Block C | PROVEN_AND_IMPLEMENTED | Exact; selections recorded before comparison. |
| T5394 |  | Literature labels for Block C | PROVEN_AND_IMPLEMENTED | Literature labels: Loos (Jordan pairs), Koecher-Tits-Kantor, Faulkner. |
| T5395 |  | Block C summary | PROVEN_AND_IMPLEMENTED | Block C summary: Jordan / Peirce conditions are R1 to A3; no native functional. |
| T5396 | ★ | θ-frame absorption theorem | PROVEN_COMPUTER_ASSISTED | chevalley-84 mode 1 rows 15396 + theta-frame-84 row 5397: theta-frame absorption computed on all 17 k = 3 orbits; the frame is fully absorbed on 2, the Lambda^2 N frame has residual 0, A3 (k = 1) trivially (sl1 = 0). |
| T5397 | ★ | Stabiliser images on all k = 3 orbits | PROVEN_COMPUTER_ASSISTED | theta-frame-84 rows 15397: stabiliser images in gl(U) for every k = 1..4 normal form, incl. all 17 k = 3 orbits. |
| T5398 | ★ | Selection–family incompatibility | NO_GO_SCOPED | [U84-CAR] selection-family incompatibility: the k = 1 (A3) stratum carries no frame; the k = 3 theta-module g1 (dim 30) is three copies of the 10 with no SL5 singlet and no complete W (row 25397 flag 0). |
| T5399 | ★ | θ-module inside the fermion carrier | NO_GO_SCOPED | [U84-CAR] theta-module inside the fermion carrier: g1 = 3 x 10 only, complete W absent (row 25397); no native multi-copy chiral carrier (carrier-search-84). |
| T5400 | ★ | E8 ⊃ SU(3) × E6 decomposition and chirality | PROVEN_COMPUTER_ASSISTED | e8-branch-84 row 15400: mark-3 Kac node, g0 86 / g1 81 / g2 81; g1 = (3, 27) as 3 A2 classes of 27 and 27 E6 classes of multiplicity 3; g2 = -g1 (real); net 27 chirality 0. Row 5400: 3 x 16 in g1, 3 x 16bar in g2, net 0. |
| T5401 | ★ | Reachability and grading index | BLOCKED_WITH_EXACT_REASON | Grading index: the mark-3 Kac node is a choice of grading (rule 5); no native selector (AD-50 investigate-only). |
| T5402 | ★ | Commutant and multiplicity spaces | PROVEN_COMPUTER_ASSISTED | commutant-84 row 5402: dim stab 19, l_M 13, commutant of l_M on S+ dim 6 with 6 isotypic types of multiplicity 1 (no multiplicity space); so(10) commutant on S+ dim 1. |
| T5403 | ★ | Schur–Weyl / F_ALIGN | PROVEN_AND_IMPLEMENTED | F_ALIGN DERIVED_OVER[I84]: Schur-Weyl on S+ (x) F, so(10)-commutant = End(F), restricting diagonally to the six F_lambda (row 5402 flag 1; check C9). |
| T5404 | ★ | Carrier search beyond the census | NO_GO_SCOPED | [U84-CAR] carrier-search-84 row 5404: 0 of the 9 frozen candidates CAR-1..CAR-9 is a native chiral carrier with multiplicity >= 2 (so none with 3). |
| T5405 | ★ | Reduction-filtration index | BLOCKED_WITH_EXACT_REASON | index-84 row 5405: the reduction-filtration index needs N, a fitted posterior in the texts (blocker 1), and the n_j, which are not native (blocker 2). |
| T5406 |  | E6 27 under SO(10) × U(1) | PROVEN_COMPUTER_ASSISTED | e8-branch-84 rows 25400: an E6 node splits the 27 as 16 + 10 + 1 under SO(10) x U(1). |
| T5407 |  | Zero-mode spectra | BLOCKED_WITH_EXACT_REASON | Zero-mode spectra need a Dirac operator and dynamics (AD-49: algebraic carriers only). |
| T5408 |  | Equivariant indices on OG⁺ and Gr(2,5) | UNDERDETERMINED | Borel-Weil: H0(Gr(2,5), O(1)) = 10, H0(OG+, O(1)) = 16 (row 25404); an equivariant index needs a bundle / flux choice, an input (rule 5). |
| T5409 |  | R1 status of EXT_SEDS3 and flux packages | PROVEN_AND_IMPLEMENTED | EXT_SEDS3 and flux packages keep their S83 premise classes (TARGET_SHAPED / BLOCKED) in v19; EXT_SEDS3 lies in one of the two minimal residual sets. |
| T5410 |  | PR-NUM-4 census extension | PROVEN_COMPUTER_ASSISTED | census-84 (PR-NUM-4): the 14 frozen entries evaluated in order before comparison (sha48 131246533644246); 12 defined, 2 removed as ill-defined (N - 4: R6; sl2 strings: sl2 unspecified); entries 0-6 equal 3, none a native copy count: 0 carriers, all NUMERICAL_COINCIDENCE (row 35410). |
| T5411 |  | Anomaly filter | PROVEN_AND_IMPLEMENTED | Anomaly filter is vacuous on so(10) carriers: D5 has no cubic invariant, so every candidate is anomaly-free; it removes nothing. |
| T5412 |  | W ⊕ W rejection audit | PROVEN_COMPUTER_ASSISTED | W (+) W rejection: carrier-search-84 rows 15404 report net chirality per candidate; mixed S+ / S- candidates have net chirality 0 and are rejected. |
| T5413 |  | S6.count terminal | NO_GO_SCOPED | [U84-CAR] S6.count: needs MULT_F_3 ([FAM]); no native carrier (T5404). |
| T5414 |  | S6.completeW terminal | CONDITIONAL | S6.completeW: one complete W per S+ copy natively (clifford-carrier-84, SHARED.completew84), three full copies conditional on [FAM] (graph node P7.L5.s6_completew84). |
| T5415 |  | S6.align terminal | CONDITIONAL | S6.align: F_ALIGN derived; the align terminal inherits the [FAM] condition of completeW (P7.L5.s6_align84). |
| T5416 |  | AD-38 freeze audit | PROVEN_AND_IMPLEMENTED | AD-38 freeze audit: frozen dictionaries / S3 untouched (AD-51). |
| T5417 |  | Register Block D operations | PROVEN_AND_IMPLEMENTED | Block D operations registered: theta-frame-84, e8-branch-84, commutant-84, carrier-search-84, index-84, census-84. |
| T5418 |  | Independent Python cross-check of Block D | PROVEN_AND_IMPLEMENTED | Independent Python C1, C9 (10/10 PASS (58.3 s)). |
| T5419 |  | Typed-graph update for Block D | PROVEN_AND_IMPLEMENTED | Graph v19: Block D nodes. |
| T5420 |  | Falsification watch for Block D | PROVEN_AND_IMPLEMENTED | Falsification watch: none failed. |
| T5421 |  | Statistics audit for Block D | PROVEN_AND_IMPLEMENTED | Exact. |
| T5422 |  | Comparator isolation for Block D | PROVEN_AND_IMPLEMENTED | Census frozen before comparison (sha unchanged flag 1). |
| T5423 |  | Decision packet for [FAM] | PROVEN_AND_IMPLEMENTED | Decision packet for [FAM] in SST84 document: MULT_F_3 remains the only [FAM] member; adoption NOT YET. |
| T5424 |  | Literature labels for Block D | PROVEN_AND_IMPLEMENTED | Literature labels: Kac coordinates, Vinberg theta-groups, Borel-Weil, Schur-Weyl. |
| T5425 |  | Block D summary | PROVEN_AND_IMPLEMENTED | Block D summary: no native family carrier in U84-CAR; F_ALIGN derived. |
| T5426 | ★ | Native algebraic fermion carrier | PROVEN_AND_IMPLEMENTED | clifford-carrier-84 row 5426: U_fer = C^0(K; S+) = S+ (x) C^V on 84/84 complexes, d0 = m, 0 Clifford defects, chirality omega = +1 on S+, -1 on S-, order 2. |
| T5427 | ★ | Field-level universe U_fer | PROVEN_COMPUTER_ASSISTED | Field-level U_fer: D0_EQ_M holds natively on 84/84 (replaces FLAG_LEVEL, DERIVED_OVER[I84]); X_TENSOR at field level needs the Lorentz factor S_L (AD-49), recorded BLOCKED in T5435. |
| T5428 | ★ | Neutral singlet and completeW at carrier level | PROVEN_COMPUTER_ASSISTED | One SL5-singlet weight per S+ copy (row 5426), complete W per copy at carrier level. |
| T5429 | ★ | Deformation complex of A1-labellings | PROVEN_COMPUTER_ASSISTED | deform-labels-84 row 5429: dim T_p = 11, N_e = 5, P_p-irreducible (0 invariant proper subspaces); l_M blocks 3 + 2 with Y = 2, -3 appear only after the A3 line ([SEL]). |
| T5430 | ★ | Canonical projector and complementary-sector separation | NO_GO_SCOPED | [U84-GAU] no canonical projector separating the 3 and 2 blocks of N_e without the line: N_e is P_p-irreducible (row 5429). |
| T5431 | ★ | Canonical unipotent transporters | PROVEN_COMPUTER_ASSISTED | unipotent-transport-84 row 5431: 772 A1 edges, g_xy x ~ y and g_yx = g_xy^-1 on 772/772; transporters commute; 20 labels outside the chart reported. |
| T5432 | ★ | Holonomy algebra | PROVEN_COMPUTER_ASSISTED | holonomy-84 row 5432: 678 triangles with trivial holonomy; holonomy Lie algebra dim 0; no G''-valued non-abelian link field. |
| T5433 | ★ | Discrete curvature and Bianchi identity | PROVEN_COMPUTER_ASSISTED | Discrete curvature zero on 678/678 triangles, Bianchi identity trivial; check C4 (defects < 1e-14). |
| T5434 | ★ | Clifford intertwiner | PROVEN_COMPUTER_ASSISTED | yukawa-clifford-84 row 5434: Hom(S+ (x) S+, C) = 0, V once; Gamma(psi, psi) = 0 on 360/360 labels; Gamma(y_i, y_j) = 0 iff A1 on 741/741 pairs. |
| T5435 | ★ | Field-residue terminal | BLOCKED_WITH_EXACT_REASON | Field-residue terminal: X_TENSOR and X_TENSOR_SECT need Lorentz / statistics content (AD-49); X_GAUGE NO_GO_SCOPED[U84-GAU]; D0_EQ_M, F_ALIGN, SPINZ4 DERIVED_OVER[I84]. |
| T5436 |  | Statistics / Grassmann structure | BLOCKED_WITH_EXACT_REASON | Statistics / Grassmann structure: AD-49 (algebraic carriers only). |
| T5437 |  | Lorentz content | BLOCKED_WITH_EXACT_REASON | Lorentz content: AD-49. |
| T5438 |  | Algebraic real-structure / Majorana candidate | PROVEN_COMPUTER_ASSISTED | so(10)-invariant bilinear forms on S+: dim 0 (check C9); no invariant Majorana form on S+. |
| T5439 |  | Transporter composition and refinement | PARTIALLY_PROVEN | Composition: cocycle and inverse exact on 772 edges (row 5431, C4); refinement not available (T5366). |
| T5440 |  | A3-everywhere versus mixed complexes | OPEN | Mixed complexes with A3 and non-A3 vertices are not in the frozen universe (only single-vertex stars). |
| T5441 |  | S82 Abelian obstruction reconciliation | PROVEN_COMPUTER_ASSISTED | S82 Abelian obstruction reconciled: holonomy algebra abelian (dim 0) on 678 triangles. |
| T5442 |  | Higgs triplet deformation class | CONDITIONAL | Higgs-triplet deformation class: the 3 + 2 split of N_e exists only after the A3 line ([SEL]) (row 5429). |
| T5443 |  | Yukawa with Higgs in N_e versus V | PROVEN_COMPUTER_ASSISTED | Yukawa with Higgs in V exists once (row 5434); N_e is not an so(10)-module, so no so(10)-equivariant Yukawa into N_e. |
| T5444 |  | X22 / X23b field-level universes | PROVEN_AND_IMPLEMENTED | X22 / X23b DERIVED_OVER[I84] from the A1 dim-3 clause: non-pure spinors have dim L_y = 1 < 3 (row 25356: 12/12), all 360 labels pure and decomposable. A1 stays in R84. |
| T5445 |  | X_TENSOR_SECT at field level | BLOCKED_WITH_EXACT_REASON | X_TENSOR_SECT at field level: AD-49. |
| T5446 |  | Interaction audit among field premises | PROVEN_COMPUTER_ASSISTED | Interaction audit: package-level residual sets computed over the v19 antichain (ledger-84; 2 minimal sets of size 4, core of 3). |
| T5447 |  | Register Block E operations | PROVEN_AND_IMPLEMENTED | Block E operations registered: clifford-carrier-84, deform-labels-84, unipotent-transport-84, holonomy-84, yukawa-clifford-84. |
| T5448 |  | Independent Python cross-check of Block E | PROVEN_AND_IMPLEMENTED | Independent Python C4, C9 (10/10 PASS (58.3 s)). |
| T5449 |  | Typed-graph update for Block E | PROVEN_AND_IMPLEMENTED | Graph v19: Block E nodes. |
| T5450 |  | Falsification watch for Block E | PROVEN_AND_IMPLEMENTED | Falsification watch: none failed. |
| T5451 |  | Statistics audit for Block E | PROVEN_AND_IMPLEMENTED | Exact (Python C4 is floating-point with stated tolerance; Java exact). |
| T5452 |  | Comparator isolation for Block E | PROVEN_AND_IMPLEMENTED | Doublet-triplet labels compared only after the native quotient (row 5429 order). |
| T5453 |  | Decision packet for field premises | PROVEN_AND_IMPLEMENTED | Decision packet for field premises in SST84 document. |
| T5454 |  | Literature labels for Block E | PROVEN_AND_IMPLEMENTED | Literature labels: Clifford modules, pure spinors (Cartan, Chevalley), lattice holonomy. |
| T5455 |  | Block E summary | PROVEN_AND_IMPLEMENTED | Block E summary: four S83 non-derived atoms derived; X_GAUGE scoped no-go; X_TENSOR / X_TENSOR_SECT blocked. |
| T5456 | ★ | Native Chevalley bracket | PROVEN_COMPUTER_ASSISTED | chevalley-84 row 5456: native Chevalley bracket (Frenkel-Kac sign cocycle) for k = 1..4 (A4, D5, E7, E8); Jacobi and antisymmetry exhaustive on all basis triples, 0 failures (erratum R5). |
| T5457 | ★ | k = 3 by characteristics | PROVEN_COMPUTER_ASSISTED | theta-char-84 k = 3 row 25457: 22940 W0-classes, 25 candidates, 25 characteristics certified, 0 ambiguous, 17 full-rank orbits (sha48 10691027489250). |
| T5458 | ★ | k = 4 by characteristics | NUMERICAL | theta-char-84 k = 4: 64 candidates, 63 certified, 1 ambiguous (dims 12 / 18, passes post-hoc screens), 38 full-rank; completeness not certified. |
| T5459 | ★ | k = 5 θ-group | BLOCKED_WITH_EXACT_REASON | theta-z5-84: Z/5 grading of E8 at node 7 exact (g0 48, g_i 50); Cartan-subspace dim 2 NUMERICAL; little Weyl group BLOCKED (no native normaliser algorithm, blocker 3). |
| T5460 |  | Closure relations | OPEN | Closure relations not computed. |
| T5461 |  | Stabilisers and component groups | OPEN | Stabilisers and component groups not computed. |
| T5462 |  | Duality k ↔ 10 − k re-check | PROVEN_COMPUTER_ASSISTED | Duality k <-> 10 - k: SL5 RAW maxima symmetric (k and 10 - k equal for k = 1..9; check C3). |
| T5463 |  | Realisability by A1 neighbours update | PROVEN_COMPUTER_ASSISTED | Realisability by A1 neighbours: S83 universeU83Finite83 mode 2 rows reused by hash; unchanged. |
| T5464 |  | Σ_SM on the closed universe | UNDERDETERMINED | Sigma_SM on the closed universe needs k = 4 completeness (1 ambiguous) and k >= 5. |
| T5465 |  | D5 3-grading consistency with the Jordan pair | PROVEN_AND_IMPLEMENTED | D5 3-grading consistent with the Jordan pair: constant c = 1 (row 5381). |
| T5466 |  | E8 ⊃ SU(3) × E6 sub-decomposition | PROVEN_COMPUTER_ASSISTED | E8 > SU(3) x E6 sub-decomposition rows 15400 / 25400. |
| T5467 |  | X.CITED_GR_CLASS final status | NUMERICAL | X.CITED_GR_CLASS: k = 3 replaced natively (exact), k = 4 NUMERICAL (1 ambiguous); k >= 5 cited. |
| T5468 |  | Register Block F operations | PROVEN_AND_IMPLEMENTED | Block F operations registered: chevalley-84, theta-char-84, theta-z5-84. |
| T5469 |  | Independent Python cross-check of Block F | PROVEN_AND_IMPLEMENTED | Independent Python C1 (10/10 PASS (58.3 s)). |
| T5470 |  | Typed-graph update for Block F | PROVEN_AND_IMPLEMENTED | Graph v19: SHARED.theta_k4_84, SHARED.dstrat_k5_84, P7.DSTRAT84(_FULL). |
| T5471 |  | Falsification watch for Block F | PROVEN_AND_IMPLEMENTED | Falsification watch: none failed. |
| T5472 |  | Statistics audit for Block F | PROVEN_AND_IMPLEMENTED | k = 4 F_p screens preregistered (seeds 841..844); post-hoc screens diagnostic only. |
| T5473 |  | Comparator isolation for Block F | PROVEN_AND_IMPLEMENTED | Comparator isolation: Sigma_SM not consulted by the classification. |
| T5474 |  | Literature labels for Block F | PROVEN_AND_IMPLEMENTED | Literature labels: Vinberg, Kac, Frenkel-Kac, Djokovic (cited, not used as evidence). |
| T5475 |  | Block F summary | PROVEN_AND_IMPLEMENTED | Block F summary: native bracket; k = 3 exact; k = 4 NUMERICAL; k = 5 blocked. |
| T5476 | ★ | Residue ledger R84 | PROVEN_AND_IMPLEMENTED | R84 = [SEL] (8) + [FAM] (1) + 14 Lambda_gen atoms (4 NO_GO_SCOPED, 10 BLOCKED); 6 Lambda_gen atoms DERIVED_OVER[I84] (ledger-84 row 0). |
| T5477 | ★ | SST-84 statement | PROVEN_COMPUTER_ASSISTED | SST-84 statement over the frozen v19 graph: sst84-certificate-84 row 5477 = 2 classes + 14 atoms vs S83 2 classes + 12 BLOCKED; package level: minimal residual size 4, 2 minimal sets, core {SEL_B, X_GAUGE, X_TENSOR} (row 25477). |
| T5478 | ★ | SST-84 certificates | PROVEN_COMPUTER_ASSISTED | Certificates: all 68 antichain members of P7.STRUCT84.GATE entail a [SEL] and a [FAM] member (row 5478); package-to-entailed-atom mapping exported; check C6. |
| T5479 | ★ | Derivation chain S1–S11 | CONDITIONAL | Derivation chain S1-S11: each step CONDITIONAL on R84 + [SEL] + [FAM]; top level SM NOT_DERIVED. |
| T5480 | ★ | D-AX, D-AX-1F, D1 and D1-1F recomputation | PROVEN_COMPUTER_ASSISTED | D-AX, D-AX-1F, D1, D1-1F recomputed on v19: statuses over the 8 columns 6 1 6 6 6 1 6 1 (row 5480). |
| T5481 | ★ | Gate v19 and STRUCT84 matrix | PROVEN_COMPUTER_ASSISTED | Gate v19: 1636 nodes, 3756 edges, 97 EXT, 0 violations; STRUCT84 matrix 8 columns x 63 cells, one status per cell (C6 re-propagation 504 cells). |
| T5482 |  | Raw G_min k = 7 class | OPEN | Raw G_min k = 7 class: OPEN (carried). |
| T5483 |  | Gate v18 regression | PROVEN_COMPUTER_ASSISTED | Gate v18 regression: pre-84 node statuses unchanged (typed-graph-84 mode 2). |
| T5484 |  | Full D-STRAT gate status | BLOCKED_WITH_EXACT_REASON | Full D-STRAT: P7.DSTRAT84_FULL BLOCKED (k = 4 exact completeness and k = 5 little Weyl group). |
| T5485 |  | P1 CDT correspondence | OPEN | P1 CDT correspondence: no S84 construction; carried. |
| T5486 |  | P1 formal-HC consistency audit | PROVEN_AND_IMPLEMENTED | HC used only as formal premise; v19 separates formal HC premises from physical claims. |
| T5487 |  | P8 CST correspondence | OPEN | P8 CST correspondence: no S84 construction; carried. |
| T5488 |  | P9 CFS correspondence | OPEN | P9 CFS correspondence: no S84 construction; carried. |
| T5489 |  | Cross-branch common-core audit | PARTIALLY_PROVEN | Common core computed for P7 only ({SEL_B, X_GAUGE, X_TENSOR}); P1 / P8 / P9 not recomputed. |
| T5490 |  | Structural SM terminal matrix | PROVEN_COMPUTER_ASSISTED | Structural SM terminal matrix = STRUCT84 matrix (TASK5341_PLUS_STRUCT84_MATRIX.json). |
| T5491 |  | Physical-gate firewall | PROVEN_AND_IMPLEMENTED | Physical-gate firewall: 0/54 N-gates; no N node added in S84. |
| T5492 |  | Final adoption packet (AD-51) | PROVEN_AND_IMPLEMENTED | Adoption packet: AD-51 NOT YET; P_KN_DEG TARGET_SHAPED, not adopted; S3 frozen. |
| T5493 |  | Exports and independent re-propagation | PROVEN_COMPUTER_ASSISTED | Exports + independent re-propagation: 180 node-mode evaluations, 504 matrix cells, 0 mismatches (C6). |
| T5494 |  | Non-claims and T5511 transition-mechanism handoff | PROVEN_AND_IMPLEMENTED | Non-claims and COMPACTIFICATION_TRANSITION_RESEARCH_BRIEF_T5511.md. |
| T5495 |  | Final structural report | PROVEN_AND_IMPLEMENTED | Final structural report SESSION84_REPORT_T5341_PLUS.md (row 5495: SM NOT_DERIVED, 0 N-gates). |
| T5496 |  | Clean compile | PROVEN_AND_IMPLEMENTED | Clean compile: mvn -o -q clean compile: exit 0, 20 s, 2026-12-18T03:01:22Z, Temurin 17.0.21.1, Maven 3.9.11. |
| T5497 |  | Focused Maven tests | PROVEN_AND_IMPLEMENTED | Focused Maven: focused Maven (Session70-84 critical derivation tests + ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest): exit 0, Tests run: 111, Failures: 0, Errors: 0, Skipped: 0, 400 s. |
| T5498 |  | Independent finite checks | PROVEN_AND_IMPLEMENTED | Independent finite checks: 10/10 PASS (58.3 s). |
| T5499 |  | Session 84 verifier | PROVEN_AND_IMPLEMENTED | verify_session84.py: 22/22 PASS, mutations 19/19. |
| T5500 |  | Mutation tests | PROVEN_AND_IMPLEMENTED | Mutation tests: in verify_session84.py and Session84CriticalDerivationTest#mutationTests. |
| T5501 |  | Type and graph validation | PROVEN_AND_IMPLEMENTED | Type and graph validation: v19 validate84 0 violations, no dangling edge. |
| T5502 |  | No-hardcode and source audit | PROVEN_AND_IMPLEMENTED | No-hardcode audit on the Session 84 production files (verifier); census entries computed from registered operations (no literal values). |
| T5503 |  | Full Maven suite | BLOCKED_WITH_EXACT_REASON | Full Maven suite NOT_RUN_RESOURCE_LIMIT: the sandbox cannot complete the full suite in the session budget; focused suite run instead. |
| T5504 |  | CI status | BLOCKED_WITH_EXACT_REASON | CI_NOT_RUN: no push credentials in the sandbox. |
| T5505 |  | Telemetry | PROVEN_AND_IMPLEMENTED | Telemetry: per-operation timings in the export log (OPS_ROWS_S84.json ms fields). |
| T5506 |  | Reproduction script | PROVEN_AND_IMPLEMENTED | tools/session84/reproduce84.sh. |
| T5507 |  | Evidence manifest and hashes | PROVEN_AND_IMPLEMENTED | Evidence manifest and sha256 hashes in TASK5341_PLUS_VERIFICATION_SUMMARY.json. |
| T5508 |  | Bundle and history delivery | PROVEN_AND_IMPLEMENTED | session84.bundle with refs session80..session84 and S84-* tags, verified. |
| T5509 |  | Handoff | PROVEN_AND_IMPLEMENTED | SESSION84_HANDOFF.md, next pointer T5511. |
| T5510 |  | Independent final audit | OPEN | Independent final audit requires an external auditor; the internal verifier is not independent. |
