# Session 65 mathematical results (T1745–T1820)

Input `20e4217`. All values are computed by `Session65Derivation` (operations `CCDRFinitePath.*-65`) and asserted in
`Session65CriticalDerivationTest` through the typed `DAOModuleFlow` flows. Items marked (Py) are also recomputed by `tools/session65/verify_session65.py`,
which does not call the Java code. Fugacities (y, z, u) = (1/2, 1, 1) and α = 3/4 are test inputs, not couplings. SM NOT_DERIVED.

## R1. Action identifiability (T1752–T1758)
* The 192 (m = 1) and 252 (m = 2) layered configurations: the ten global counts have rank 3 (Py). The f-relations 2N1s = 2N0 + N41, 2N1t = 4N0 + N32, N2s = N41, N2t = 2N0 + N41 + 2N32, 2N3s = N41, 2N3t = 4N41 + 5N32 hold, and so does N41 = 6N0 − 20T.
* Hinge-signature histograms: 20 or 21 classes. Rank 11/15 overall, 9/13 timelike; the counts lie in their span.
* Witness: configurations 1 and 2 have equal (N0, N41, N32, T) but different timelike histograms (Σ valence² 1954 vs 1960) (Py). Counts and histograms are exactly additive under concatenation (T = 6).
* **Verdict: the local action is NON-UNIQUE.** Count actions form a 3-parameter family.

## R2. Exact Regge family (T1759–T1762)
* S_R = k0 N0 + k41 N41 + k32 N32, with k0 = 4π a_t, k41 = 2π(a_s + a_t) − Θ41, k32 = 4π a_t − Θ32.
* At α = 3/4: k0 = 4.4429, k41 = −0.1263, k32 = −0.3392. The closed form matches the hinge sum to < 1e-10 on all 192 configurations.
* It reproduces the Session 64 fit (3.6852, −0.3392, 2.5258) (Py, mpmath).
* R³ separates the witness pair (Δ = 1.111). det[R_c, V_c, ∂_α R_c] = 0.098 ≠ 0, so (G, Λ, α) is an open 3-parameter family.
* The Wick prescription is external: neither manuscript states one.

## R3. Measures (T1763–T1770)
* a(K) = #stay layers = #edge orientations acyclic on triangles = 120·5^(n−5) on all stacked classes up to n = 9 (Py up to n = 8). The K5 stay layers are injective: 120 × 120.

tr W³ at (1/2, 1, 1) (Py for m ≤ 3):

| m | M0 | M1 | G1 | G4 |
|---|---|---|---|---|
| 1 | 125/68719476736 | 3125/3298534883328 | 4282875/134217728 | 58957875/134217728 |
| 2 | 8061/4398046511104 | 3127/3298534883328 | 1055838375/8589934592 | 15490038375/8589934592 |
| 3 | 516087/281474976710656 | 1067443/1125899906842624 | 229731859125/549755813888 | 3289262846625/549755813888 |
| 4 | 33030235/18014398509481984 | 25618985/27021597764222976 | 63185504999625/35184372088832 | 899718144449625/35184372088832 |

* Negative eigenvalues (exact inertia), m = 1..4:
  * M0: 0, 1, 1, 4
  * M1: 0, 0, 0, 1
  * G1 and G4: 1, 1, 2, 4
* Left-null cycle criterion: G1 ~ M1 and M0 ~ M1 are absorbable only at m = 1. At m = 2, 3, 4 they are not (null dimensions 2, 8, 26) (Py). G4 ~ G1 is absorbable.
* **Verdict: the measure is NON-UNIQUE.**

## R4. Exact local move layers (T1771–T1774) (Py, all rows)

| region | layers | side patterns | multiplicity | N32 histogram | orders without layer |
|---|---|---|---|---|---|
| tetrahedron stay | 24 | 24 | 1 | {2: 24} | 0/24 |
| tetrahedron 1–4 (cone) | 96 | 24 | 4 | {2, 4, 6, 8: 24 each} | 0/24 |
| bipyramid stay | 208 | 100 | 1–5 | {4: 96, 6: 112} | 0/96 |
| bipyramid 2–3 | 250 | 84 | 1–5 | {4: 86, 6: 164} | 18/96 |
| bipyramid 3–2 | 250 | 84 | 1–5 | {4: 86, 6: 164} | 18/96 |

All counts are symmetric under the region group and time-reversal consistent.

## R5. Non-stacked ensemble (T1775–T1782)
* T = 4, m = 1: 76 configurations, 20 with flip layers. All are closed, foliated, F₂ Betti (1,1,0,1,1), with every vertex link certified a 3-sphere (Py, except links).
* Union T = 3..5 (368 configurations): rank(N0, N41, N32, T) = 4. N41 = 6N0 − 20T fails on exactly the 120 flip configurations (Py). b₂ = 0.

## R6. Extended transfer matrix (T1783–T1790)
* m = 1: 3 states. m = 2: 8 states, 3 of them stacked.
* Flip counts are time-reversal consistent. The matrix is irreducible and aperiodic (primitivity exponent 2 and 5).

| m | tr W³ extended | tr W³ stacked | λ0 (ext / stacked) | ξ (ext / stacked) | negative eigenvalues (ext / stacked) |
|---|---|---|---|---|---|
| 1 | 538671331/134217728 | 58957875/134217728 | 2.1604 / 0.8731 | 5.9152 / 2.7816 | 1 / 1 |
| 2 | 53279511866055/549755813888 | 15490038375/8589934592 | 6.7146 / 1.5423 | 9.2965 / 4.4444 | 4 / 1 |

## R7. Refinement (T1791–T1796)
* 3D stellar: new squared edge 3/8, sub-volumes exactly V/4, zero deficit.
* 4D AJL (4,1) at α = 3/4: new squared edges 39/100 and 6/25 (Py). These lie outside {1, α}, so refinement leaves the CDT class.
* S² FEM eigenvalues: 5.3333, 10.6667, 12.4968, 12.9912 (O(h²)).
* The graph Laplacian ×4^k gives 4.0, 9.7538, 16.2542, 18.8520, a different limit (Py).
* No scale and no continuum limit.

## R8. Phase, RVM and temporal order (T1797–T1800)
* The finite primitive transfer means there is no transition at bounded size.
* Finite-size scaling and critical exponents are BLOCKED.
* RVM coefficients are BLOCKED (couplings non-unique).
* ξ is finite, so there is no temporal long-range order.

## R9. Radion (T1801–T1804)
* Two-term criterion: a stationary point exists iff s1p1s2p2 < 0; it is a minimum iff s1p1(p1 − p2) > 0 (Py, sympy).
* The native potential is a single term, so it runs away.
* There is no second native term (b₂ = 0, no internal metric).

## R10. Species (T1805–T1808)
* 40 closed hinges over 25 bases. The commutant dimension is 2..8.
* 3 bases are fields Q[ω_R] (ω_R² = −9/16 at the base with the most hinges); 22 bases have dimension ≥ 3.
* **Global obstruction:** no primitive species projector over a real field.

## R11. P1 graph and ledger (T1809–T1816)
* 23 nodes and 36 edges, acyclic. Status counts: 6 derived, 2 conditional, 9 numerical/obstruction, 6 blocked.
* Updated nodes: 2 → derived, 3/4/12/14 → obstruction. New nodes: 21 (non-stacked) → derived, 22 (selection principle) → blocked. SM node blocked.
* Six-path statuses: P1 1, P2 2, P3 4, P4 4, P5 0, P6 4. No imports from P1.
