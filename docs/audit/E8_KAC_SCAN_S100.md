# E8 Kac-coordinate scan S100

Session 100 (T8061-T8230), structural / algebraic only: no physical identification, no premise adoption (AD-97 NOT YET, AD-85 pending), q_source = 1 HARD_CORE, STRICT governs, SPLIT_ALL separate, CI_NOT_RUN.

`KAC_SCAN_COMPLETE[orders 2..16: 3285 Kac coordinates, 3080 primitive classes analysed; 56 g0 types; 163 with g1 = 0; among nonempty g1: 561 self-conjugate (semisimple part), 2 anomaly-free (cubic + mixed gravitational); consistency failures 0; all SCAN, NATIVE-INDUCED 0]`

- highest-root marks True; orders [2, 16]; cap 4000 (cap hit False); raw 3285, primitive 3080, g1 = 0: 163,
  distinct g0 types 56, inconsistent 0, anomaly-free (full flags) 2; NATIVE-INDUCED 0 (label SCAN).
- cap test: `SEARCH_INCOMPLETE[cap 100 < raw 3285; orders 2..16: 3285 Kac coordinates, 85 primitive classes analysed; 27 g0 types; 2 with g1 = 0; among nonempty g1: 20 self-conjugate (semisimple part), 2 anomaly-f`
- D8 (m = 2): `KAC_GRADING[m = 2, g0 = D8, g1 = 1 constituent(s) of total dim 128, self-conjugate on the semisimple part; SCAN]`
- A1+E7 (m = 2): `KAC_GRADING[m = 2, g0 = A1+E7, g1 = 1 constituent(s) of total dim 112, self-conjugate on the semisimple part; SCAN]`
- E7+u(1) (m = 3): `KAC_GRADING[m = 3, g0 = E7 + u(1)^1, g1 = 2 constituent(s) of total dim 57, self-conjugate on the semisimple part; SCAN]`
- A4+A4 (m = 5): `KAC_GRADING[m = 5, g0 = A4+A4, g1 = 1 constituent(s) of total dim 50, complex; SCAN]`; anomaly `ANOMALOUS_SCAN[m = 5, g0 = A4+A4; factor^3 false, factor^2-center true, center^3 true, grav true; SCAN]`
- E8 -> SM: NOT_APPLICABLE (no NATIVE-INDUCED grading); multiplicities are not read as family numbers.
- independent check: the checker rebuilds the 240 roots from the Cartan matrix and recomputes raw / primitive / g1-empty counts per order and the four dimension pairs (18/18 pass).

| m | Kac coordinates | primitive | g1 empty | self-conjugate (ss) | anomaly-free |
|---|---|---|---|---|---|
| 2 | 3 | 2 | 0 | 2 | 2 |
| 3 | 5 | 4 | 0 | 1 | 0 |
| 4 | 10 | 7 | 0 | 2 | 0 |
| 5 | 15 | 14 | 0 | 4 | 0 |
| 6 | 27 | 20 | 0 | 4 | 0 |
| 7 | 39 | 38 | 2 | 7 | 0 |
| 8 | 63 | 53 | 2 | 9 | 0 |
| 9 | 90 | 85 | 4 | 15 | 0 |
| 10 | 135 | 118 | 4 | 21 | 0 |
| 11 | 187 | 186 | 13 | 31 | 0 |
| 12 | 270 | 236 | 8 | 41 | 0 |
| 13 | 364 | 363 | 26 | 61 | 0 |
| 14 | 505 | 464 | 23 | 86 | 0 |
| 15 | 670 | 651 | 36 | 117 | 0 |
| 16 | 902 | 839 | 45 | 160 | 0 |
