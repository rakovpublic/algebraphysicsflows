# Family index, Spin-Z4 anomaly and the S6 split (Session 82, T5086–T5115)

Native maps `CCDRFinitePath.family-census-82`, `spin-z4-anomaly-82`. No integer below is derived unless marked native; every family count is an input.

## Index attainable sets

| mechanism | native | count-sensitive | fixes m = 3 | attainable set | source of the integer |
|---|---|---|---|---|---|
| Spin-Z4 constraint (d0 ≡ m mod 16) | 1 | 1 | 0 | every m (d0 = m) | cited bordism Ω5 = Z16 (premise X.SPINZ4.P7); charges native |
| perturbative lattice (charged all-equal, singlet free) | 1 | 1 | 0 | every m | native lattice (S80/S81) |
| Witten parity | 1 | 0 | 0 | every m (even doublets per copy) | native doublet count |
| T² index (flux M) | 0 | 1 | 0 | ℤ (input M) | chosen flux (X.INT_T2FLUX) |
| CP¹ index χ(O(k)) = k + 1 | 1 | 1 | 0 | ℤ (input k) | chosen degree |
| Gr(3,5) / OG(5,10) Euler characteristics | 0 | 1 | 0 | {…, 0, 1, 10, 50, …} / {…, 1, 16, 126, …}; 3 never | native Borel–Weil (S81) |
| τ-bundle twists χ(E(k)) = 2k | 1 | 1 | 0 | 2ℤ; 3 never | native τ-bundle on the A3 label line |

τ-bundle on the A3 label line: E = O(−1)² (Plücker degree 2):

| k | -3 | -2 | -1 | 0 | 1 | 2 | 3 |
|---|---|---|---|---|---|---|---|
| χ(E(k)) | -6 | -4 | -2 | 0 | 2 | 4 | 6 |

## Spin-Z4 (premise X.SPINZ4.P7, AD-37)

Native: the Clifford volume element ω is scalar on S± (c² = −∏g, c₋ = −c₊), commutes with so(10), ω̂² = −1 (the Spin→SO kernel), uniform Z4 charge 1 on all 16 components (row [1, 1, 1, 1, 1, 1, 16]). Cited: Ω5^{Spin-Z4} = Z16 (García-Etxebarria–Montero 2019) — premise.

Per copy of W: 15 charged + 1 neutral component (charge 1 each); m copies plus d0 extra neutral fermions give ν = 15m + d0 mod 16.

| g'' sector | dim | neutral | Z4 charge |
|---|---|---|---|
| 0 | 6 | 0 | 1 |
| 1 | 3 | 0 | 1 |
| 2 | 3 | 0 | 1 |
| 3 | 2 | 0 | 1 |
| 4 | 1 | 1 | 1 |
| 5 | 1 | 0 | 1 |

| m (copies of W) | d0 solving 15m + d0 ≡ 0 (16) | perturbative | Witten |
|---|---|---|---|
| 0 | 0 | 1 | 1 |
| 1 | 1 | 1 | 1 |
| 2 | 2 | 1 | 1 |
| 3 | 3 | 1 | 1 |
| 4 | 4 | 1 | 1 |
| 5 | 5 | 1 | 1 |
| 6 | 6 | 1 | 1 |

Perturbative g'' anomalies cancel per copy; the scalar U(1) has Tr q³ = 16 ≠ 0 (not gaugeable as U(1)); Witten parity even. Result: d0 ≡ m (mod 16) for every m — the anomaly does not select a family number.

## S6 components (separate in code, graph and report)

| component | status | graph (P7, NTS) | graph (all ext.) | premises |
|---|---|---|---|---|
| S6.count | UNDERDETERMINED | UNDERDETERMINED | CONDITIONAL | MULT_F_3 or EXT_SEDS3 or INT_FLUX_SELECT + (INT_T2FLUX | SCALAR_U1_FLUX) |
| S6.completeW | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | S6.count + Spin-Z4 (D0_EQ_M) or X_TENSOR |
| S6.align | CONDITIONAL (inserted by premise) | UNDERDETERMINED | CONDITIONAL | alignment premise (X14 / T-COLL / A3 route) |

AD-38: external S3 (EXT_SEDS3) frozen, TARGET_SHAPED, non-native; adoption NOT_YET (AD-39).
