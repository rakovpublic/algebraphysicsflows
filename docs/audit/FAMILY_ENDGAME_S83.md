# Family endgame (Block E, T5256–T5280)

Ufam: 34560 models, 20 T-models, 1 endpoint model; G_fam: 264 literal instances, 200 distinct extensions, 33464 two-literal extensions (non-vacuous).

- MULT_F_3 INDEPENDENT[Ufam]; T ∧ MULT_F_3 = T ∧ endpoint; 15 weaker candidates, none sufficient (counterexample m: [1, 4, 0, 2, 19, 0, 0, 0, 0, 0, 0, 0, 1, 5, 19]).
- Irreducibility is exact and non-vacuous but tautological on T (the endpoint restricted to T is m = 3) — recorded, not hidden.
- Spin-Z4: 48 box solutions of ν16 = 0, all with d0_total ≡ m (mod 16); every m admissible (20 of 20). D0_EQ_M and m̄ = 0 entail ν16 = 0, so SPINZ4 is ELIMINABLE relative to Λ_gen. d0_total is the total neutral count (d0_total = m + 16n).

## Census (frozen before comparison, sha48 11057418654996)

| # | Quantity | Value | Canonical | Native | = 3 | Carrier | Verdict |
|---|---|---|---|---|---|---|---|
| 0 | dim N (colour 3-plane of an A1 edge) | 3 | 1 | 1 | 1 | 0 | NUMERICAL_COINCIDENCE |
| 1 | dim(L cap L') = 5 | 5 | 1 | 1 | 0 | 0 | not 3 |
| 2 | dim(L cap L') = 1 | 1 | 1 | 1 | 0 | 0 | not 3 |
| 3 | projective rigidity (PGL2 sharply 3-transitive) | 3 | 1 | 0 | 1 | 0 | NUMERICAL_COINCIDENCE |
| 4 | cascade integer N - 4 | -1 | 0 | 0 | 0 | 0 | not 3 |
| 5 | tau-bundle chi(P^1) | 2 | 1 | 0 | 0 | 0 | not 3 |
| 6 | chi(pure spinor variety) | 16 | 1 | 1 | 0 | 0 | not 3 |
| 7 | chi(Gr(2,5)) | 10 | 1 | 1 | 0 | 0 | not 3 |
| 8 | orbit count k = 1 | 2 | 1 | 1 | 0 | 0 | not 3 |
| 9 | orbit count k = 2 | 5 | 1 | 1 | 0 | 0 | not 3 |
| 10 | orbit count k = 3 (lower bound) | 17 | 1 | 1 | 0 | 0 | not 3 |
| 11 | orbit count k = 4 (lower bound) | 38 | 1 | 1 | 0 | 0 | not 3 |
| 12 | |Omega_5^{Spin-Z4}| (cited) | 16 | 1 | 0 | 0 | 0 | not 3 |
| 13 | order of the volume element | 4 | 1 | 1 | 0 | 0 | not 3 |

Carrier test for N: dim 3, stabiliser-fixed vectors 0 (stabiliser algebra dim 27): N is a colour module, not a multiplicity space.

## Terminals

- S6.count: CONDITIONAL on [FAM]; no native carrier for 3.
- S6.completeW: CONDITIONAL (X_TENSOR, D0_EQ_M, [FAM]).
- S6.align: CONDITIONAL (F_ALIGN, [FAM]).
- [FAM] decision packet: adoption NOT YET.
