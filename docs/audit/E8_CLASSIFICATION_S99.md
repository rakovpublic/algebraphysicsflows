# E8 classification S99

Session 99 (T7891-T8060), structural / algebraic only: no physical identification, no adoption (AD-97 NOT YET), STRICT governs, SPLIT_ALL separate, CI_NOT_RUN.

- parametrisation: `E8_SUBSYSTEMS_PARAMETRISED[77 W(E8)-classes of root subsystems (including 0) from 921 generated bases by Borel-de Siebenthal / Dynkin deletions; 72 types; non-conjugate same-type classes [2A3 x2, 4A1 x2, A3+2A1 x2, A5+A1 x2, A7 x2]; exact W-conjugacy (844 tests); independent orbit-count check (A1, 2A1, A2) true]`
- classes 77 (W(E8)-classes, incl. E8 itself), types 72, generated 921 (cap 4000 unchanged, AD-204), conjugacy tests 844, stop EXHAUSTED[queue empty]
- same-type non-conjugate pairs: 2A3 x2, 4A1 x2, A3+2A1 x2, A5+A1 x2, A7 x2 (agrees with Dynkin 1952 / Oshima 2006; checker R6)
- independent brute counts: {'A1': 120, '2A1': 3780, 'A2': 1120} (checker R6 recomputes A1 = 120, 2A1 = 3780, A2 = 1120 from the 240 roots)
- Vinberg closure / carriers: `E8_CARRIERS_COVERED[admissible class: 87 root-support carriers (W_0-class representatives in g_1); every generated subsystem matched to a parametrised class: 87/87; nilpotent (positive functional on the support, exact) 87, not decided 0; Vinberg G_0 <-> W(c) closure applies to semisimple carriers in a Cartan subspace only: 0 candidates (VINBERG_SCOPE_EMPTY); remainder E8_CARRIER_CLASSIFICATION_PARTIAL[G_0-classes in [68, 87], bounded search 4000/4000]; non-regular (S-)subalgebras outside the theorem (NON_REGULAR_OUTSIDE_SCOPE)]`
- graded chirality: `CHIRAL_CANDIDATE[g_1, g_2, g_3, g_4][G_0 = 2A4 (from the grade-0 roots); g_i is not self-conjugate as a G_0-module for i in [g_1, g_2, g_3, g_4] (dual of g_i is g_{5-i}); restricted to the carrier tori, g_1 is non-self-conjugate on 87/87 carriers; adjoint 248 vector-like BY_CONSTRUCTION (C25); not SM chirality (no hypercharge, family count or SM subgroup inserted)]`
- Weyl orbit / stabiliser: `WEYL_ORBIT_STABILISER[class 1 (D7): |N_W| = |W(Psi)| |W(Psi-perp)| |A| = 322560 * 1 * 2, orbit 1080]`
- centraliser: `CENTRALISER[class 1 (D7): roots orthogonal to the subsystem form 0 (0 roots), torus 1; centraliser of the regular subalgebra has dimension 1]`
- E8 -> SM chain: `EMBEDDING_NOT_DERIVED[22/87 carrier classes reach a subalgebra containing A2 + A1 (types from invariants; first [5, 8, 10, 13, 14, 19, 23, 24, 26, 28, 29, 32]); chiral one-family content on 0 (the branched 248 is self-conjugate on every carrier torus => CHIRALITY_NOT_DERIVED); hypercharge never inserted]`
- SM-data non-insertion: hard_coded_sm False, hypercharge_inserted False; verifier `SRC.no_sm_data[*]`.

| class | type | roots | rank |
|---|---|---|---|
| 0 | E8 | 240 | 8 |
| 1 | D7 | 84 | 7 |
| 2 | A7 | 56 | 7 |
| 3 | A6+A1 | 44 | 7 |
| 4 | A4+A2+A1 | 28 | 7 |
| 5 | A4+A3 | 32 | 7 |
| 6 | A2+D5 | 46 | 7 |
| 7 | A1+E6 | 74 | 7 |
| 8 | E7 | 126 | 7 |
| 9 | D8 | 112 | 8 |
| 10 | A8 | 72 | 8 |
| 11 | A7+A1 | 58 | 8 |
| 12 | A5+A2+A1 | 38 | 8 |
| 13 | 2A4 | 40 | 8 |
| 14 | A3+D5 | 52 | 8 |
| 15 | A2+E6 | 78 | 8 |
| 16 | A1+E7 | 128 | 8 |
| 17 | A6 | 42 | 6 |
| 18 | A4+2A1 | 24 | 6 |
| 19 | 2A3 | 24 | 6 |
| 20 | A2+D4 | 30 | 6 |
| 21 | A1+D5 | 42 | 6 |
| 22 | D6 | 60 | 6 |
| 23 | 2A1+D5 | 44 | 7 |
| 24 | A3+D4 | 36 | 7 |
| 25 | A5+A1 | 32 | 6 |
| 26 | A4+A2 | 26 | 6 |
| 27 | A3+A2+A1 | 20 | 6 |
| 28 | 2A2+2A1 | 16 | 6 |
| 29 | A3+A2+2A1 | 22 | 7 |
| 30 | A5+2A1 | 34 | 7 |
| 31 | 3A2+A1 | 20 | 7 |
| 32 | E6 | 72 | 6 |
| 33 | A1+D6 | 62 | 7 |
| 34 | A7 | 56 | 7 |
| 35 | A5+A2 | 36 | 7 |
| 36 | 2A3+A1 | 26 | 7 |
| 37 | 2A1+D6 | 64 | 8 |
| 38 | 2D4 | 48 | 8 |
| 39 | 2A3+2A1 | 28 | 8 |
| 40 | 4A2 | 24 | 8 |
| 41 | A5 | 30 | 5 |
| 42 | A4+A1 | 22 | 5 |
| 43 | A3+A2 | 18 | 5 |
| 44 | A3+2A1 | 16 | 5 |
| 45 | A2+3A1 | 12 | 5 |
| 46 | A2+4A1 | 14 | 6 |
| 47 | A1+D4 | 26 | 5 |
| 48 | A3+3A1 | 18 | 6 |
| 49 | D5 | 40 | 5 |
| 50 | 2A1+D4 | 28 | 6 |
| 51 | 2A3 | 24 | 6 |
| 52 | A3+4A1 | 20 | 7 |
| 53 | 2A2+A1 | 14 | 5 |
| 54 | A5+A1 | 32 | 6 |
| 55 | 3A2 | 18 | 6 |
| 56 | 3A1+D4 | 30 | 7 |
| 57 | 4A1+D4 | 32 | 8 |
| 58 | A4 | 20 | 4 |
| 59 | A3+A1 | 14 | 4 |
| 60 | 2A2 | 12 | 4 |
| 61 | A2+2A1 | 10 | 4 |
| 62 | 4A1 | 8 | 4 |
| 63 | 5A1 | 10 | 5 |
| 64 | D4 | 24 | 4 |
| 65 | A3+2A1 | 16 | 5 |
| 66 | 6A1 | 12 | 6 |
| 67 | 7A1 | 14 | 7 |
| 68 | 8A1 | 16 | 8 |
| 69 | A3 | 12 | 3 |
| 70 | A2+A1 | 8 | 3 |
| 71 | 3A1 | 6 | 3 |
| 72 | 4A1 | 8 | 4 |
| 73 | A2 | 6 | 2 |
| 74 | 2A1 | 4 | 2 |
| 75 | A1 | 2 | 1 |
| 76 | 0 | 0 | 0 |
