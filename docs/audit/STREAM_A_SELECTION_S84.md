# Stream A — selection ([SEL]) in Session 84 (T5356–T5395)

Preregistration PR-A84 (commit 76853866); universe U83 (84 T_nat models); every number below is a row of `OPS_ROWS_S84.json`.

## Incidence (T5356–T5360)
- Plücker (plucker-84 5356): 741 label pairs on 84 models; dim(N_i∩N_j) = 1 + dim(P_i∩P_j) on 741, (N_i = N_j ⇔ P_i = P_j) on 741; A3 native = A3 via planes on 84/84.
- X22/X23b (25356): 12 seeded non-pure spinors, all with dim L_y < 3 (max 1: L_y = span Q(y)); 360 labels, 360 pure, 360 decomposable ⇒ both are entailed by the A1 dim-3 clause.
- Clique (clique-84 5357): A1 ⇔ u_i∧u_j = 0 ⇔ Γ(y_i,y_j) = 0 on 741/741 pairs; 29 cliques, all spans in the pure cone; types P4 4, P3 4, both 21.
- Triangle (5358): TRI on 26, A3 on 13, TRI∧¬A3 13 (countermodels), CLIQUE∧TRI∧¬A3 0 ⇒ TRI is R1 on cliques and strictly weaker in general.
- Čech (5359): CECH on 26, CECH∧¬A3 13; single-patch models 29 with CECH ≠ A3 on 0; multi-patch CECH models without global section 13.
- R6 input (25359): dim(N1∩N2) = 1 recomputed from foldPair83 row 5220.

| condition | #T_nat with C | with A3 | without A3 | certificate | verdict |
|---|---|---|---|---|---|
| CLIQUE | 29 | 13 | 16 | countermodel | strictly weaker |
| TRI | 26 | 13 | 13 | countermodel | strictly weaker |
| CECH | 26 | 13 | 13 | countermodel | strictly weaker |
| LINE | 13 | 13 | 0 | unimodular column op. | R1 to A3 |
| TRI on cliques | 13 | 13 | 0 | generator inclusion | R1 to A3 |
| CECH on single patches | 13 | 13 | 0 | generator inclusion | R1 to A3 |
| T_nat | 84 | 13 | 71 | countermodel | strictly weaker |

### Named countermodels under every Block B condition (T5368–T5371)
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

## GIT (T5361–T5363), frozen norm ‖λ‖² = Σw_i² (SL5), compact form SU(5) declared
- SL5 torus rates (5361): DEG maximum 6/5 attained by 13 models, 13 of them decomposable lines (= A3).
- Spin(10) (hm-weight mode 1, 5363): DEG max over j ≥ 2 = 3/4, attained by 13, with A3 13.
- Kempf–Ness global bounds (5362): RAW max 36/5 at k = 4; DEG max 6/5 at k = 1 only (flag 1), 10 weight lines attain it. Spin(10): j = 2 max 3/4 on 80 pairs (80 adjacent), every j ≥ 3 below (flag 1).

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

| j | max DEG | #att. |
|---|---|---|
| 3 | 7/12 | 160 |
| 4 | 1/2 | 120 |
| 5 | 9/20 | 16 |
| 6 | 11/36 | 400 |
| 7 | 53/196 | 80 |
| 8 | 1/4 | 10 |
| 9 | 53/324 | 80 |
| 10 | 11/100 | 400 |

**Linearisation dependence (T5363).** RAW and DEG select different strata. DEG-maximality on the 84 T_nat models is exactly A3 (R1), so the GIT selection needs the premise P_KN_DEG ("select the DEG-maximal stratum"), classified TARGET_SHAPED (G1–G6 = 110100), not adopted (AD-51).

## Deformation (T5364)
d1∘d0 = 0 on 84/84, unobstructed on 84; rigid on 10 (4 A3, 6 non-A3); A3 not open in 9 of 13 A3 models. Rigidity does not select A3.

## Extremal principles (T5365), recorded before the A3 join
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

Summary (35365): 3 principles select exactly the A3 class (all R1: degree normalisation or span), 1 selects a proper subset of A3, 4 select non-A3 models.

## Jordan / Peirce (T5381–T5388)
- Jordan pair (5381): 40 seeded samples, failures JP1 0, JP2 0, JP3 0, model 0; constant c = 1.
- Peirce (5382): 360 labels, (1,6,3) on 360, V2 canonical on 360, V0 dual-dependent on 234; Peirce-2 equivalence on 13 models = the 13 A3 models (R1).
- Tripotent (5383): unique per-vertex class on 13 = A3 13 (R1 flag 1); event → tripotent map BLOCKED (no native map from fold events to vertex-level Jordan elements).
- Functional search (15384): text 0: 865 paragraphs, 126 functional, 50 star/spinor, 17 both, 2 defined, 0 candidates; text 1: 852 paragraphs, 99 functional, 34 star/spinor, 6 both, 0 defined, 0 candidates.

## Terminal
**[SEL] = NO_GO_SCOPED[U83].** No native selector at radius 1 (erratum R3); every route that selects A3 (GIT/DEG, MIN_SPAN, Peirce-2, tripotent class, single-patch Čech, cliques with TRI) is R1 to A3 or needs the TARGET_SHAPED P_KN_DEG. The predating texts contain no reduction functional.
