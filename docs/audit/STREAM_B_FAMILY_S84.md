# Stream B — family ([FAM]) in Session 84 (T5396–T5425)

Preregistration PR-B84, PR-CAR-84, PR-NUM-4 (commit 76853866).

## θ-frame absorption and stabiliser images (T5396–T5399)
k = 3 orbits 17; frame fully absorbed on 2, sl(U) absorbed on 2; Λ²N residual 0; k = 1 orbits with residual 0: 2.

| k | orbit | dim stab | image in gl(U) | residual frame | sl(U) ⊂ image |
|---|---|---|---|---|---|
| 3 | 0 | 10 | 7 | 2 | 0 |
| 3 | 1 | 11 | 7 | 2 | 0 |
| 3 | 2 | 11 | 5 | 4 | 0 |
| 3 | 3 | 11 | 7 | 2 | 0 |
| 3 | 4 | 12 | 4 | 5 | 0 |
| 3 | 5 | 12 | 6 | 3 | 0 |
| 3 | 6 | 13 | 5 | 4 | 0 |
| 3 | 7 | 15 | 7 | 2 | 0 |
| 3 | 8 | 18 | 9 | 0 | 1 |
| 3 | 9 | 19 | 9 | 0 | 1 |
| 3 | 10 | 4 | 4 | 5 | 0 |
| 3 | 11 | 5 | 5 | 4 | 0 |
| 3 | 12 | 6 | 5 | 4 | 0 |
| 3 | 13 | 7 | 3 | 6 | 0 |
| 3 | 14 | 7 | 6 | 3 | 0 |
| 3 | 15 | 8 | 4 | 5 | 0 |
| 3 | 16 | 9 | 5 | 4 | 0 |
| 3 | -1 | 19 | 9 | 0 | 1 |

θ-module of k = 3 (25397): dim g1 = 30, 10 distinct A4 weights of multiplicity 3, SL5 singlets 0, complete W present: 0. The θ-module is three copies of the 10 only, so selection (k = 1, no frame) and family (k = 3) are incompatible inside one carrier: NO_GO_SCOPED[U84-CAR].

## E8 ⊃ SU(3) × E6 (T5400, T5406, T5466)
Mark-3 Kac node: g0 86 (incl. Cartan), g1 81, g2 81; 3 A2 classes of size 27, 27 E6 classes of multiplicity 3; real (g2 = −g1): 1; net 27-chirality 0. 16 copies in g1: 3, 16bar in g2: 3, net 0 — chirality firewall: the adjoint is real, no net chiral family. The node is a choice (rule 5, AD-50 investigate-only).

## Commutant / Schur–Weyl (T5402–T5403)
dim stab 19, l_M 13, commutant of l_M on S+ 6 with 6 isotypic types (dims 1, 6, 1, 3, 3, 2), max multiplicity 1; so(10)-commutant on S+ 1. F_ALIGN flag 1: on S+⊗F the so(10)-commutant is End(F) and restricts diagonally to the six F_λ ⇒ **F_ALIGN DERIVED_OVER[I84]**.

## Carrier search (T5404, T5412) and index (T5405)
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

Hom(S+,S+) = 1, Hom(S+,S+⊗V) = 0, Hom(S+,S+⊗Λ²V) = 1, Hom(S−,S+⊗V) = 1, H⁰(Gr(2,5),O(1)) = 10, H⁰(OG⁺,O(1)) = 16. Native chiral carriers with multiplicity ≥ 2 (hence none with 3): 0 of 9 ⇒ **[FAM] NO_GO_SCOPED[U84-CAR]** (bounded; not I84-wide).
Index (5405): status BLOCKED — blocker 1: N is a fitted posterior in the texts; blocker 2: the n_j are not native; R6 flag 1 ('N − 4' removed).

## PR-NUM-4 census (T5410), frozen before comparison (sha48 131246533644246; S83 census sha48 11057418654996 recomputed)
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

Entries equal to 3: 7 (#0, #1, #2, #3, #4, #5, #6); carriers 0; removed 2. None is a native copy count of complete same-chirality S+ copies, so every 3 is a NUMERICAL_COINCIDENCE.

## S6 terminals (T5413–T5415)
S6.count NO_GO_SCOPED[U84-CAR]; S6.completeW CONDITIONAL on [FAM] (one complete W per S+ copy is native); S6.align CONDITIONAL on [FAM] (F_ALIGN derived).
