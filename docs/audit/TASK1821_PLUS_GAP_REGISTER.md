# Session 66 gap register (T1821–T2120)

Input `1935038`. Next task **T2121**. SM NOT_DERIVED, 0/36. Status labels as in `TASK1821_PLUS_TASK_RECORDS.json`.

## Blockers

| id | previous | title | status | exact reason | missing |
|---|---|---|---|---|---|
| B1 | S65 B1 | Action selection | BLOCKED_WITH_EXACT_REASON | Regge form stated, but the hinge-local class has dimension >= 22 on the combined ensemble and (G, Lambda, alpha) is an open 3-parameter family (T1854). | explicit action axiom + couplings |
| B2 | S65 B2 | Measure selection | PARTIALLY_RESOLVED | Manuscripts' sum_T ambiguous (M0 vs M1); reflection positivity selects M1 on the stacked sector (T1862); extended-sector M1 not built. | M1 extended transfer (T2121) |
| B3 | S65 B3 | Wick prescription | BLOCKED_WITH_EXACT_REASON | exp(-S_Regge) written without a continuation (T1863). | stated prescription |
| B4 | S65 B4 | Scale | BLOCKED_WITH_EXACT_REASON | No dimensionful native datum (T1864, T1912). | scale datum |
| B5 | S65 B5 | Continuum / metric refinement | BLOCKED_WITH_EXACT_REASON | No CDT-class refinement (Chebyshev obstruction T1944); diagonal Hodge star fails on (4,1) (T1930). | non-class refinement with a CDT interpretation, or a different continuum route |
| B6 | S65 B6 | Infinite-volume control | BLOCKED_WITH_EXACT_REASON | Slice vertex cap bounds the state space (T1895). | unbounded transfer |
| B7 | S65 B7 | Radion stabilisation | BLOCKED_WITH_EXACT_REASON | Minima need non-native inputs (internal curvature, GB, flux) and are AdS in all tested sets (T1915-T1921). | native second term |
| B8 | S65 B8 | Species / D_F | BLOCKED_WITH_EXACT_REASON | Doubling gives projectors exchanged by J; no J-invariant projector (T1965); no native D_F, hence no Higgs / Yukawa / first-order data (T1960). | native finite Dirac operator |
| B9 | S65 B9 | RVM coefficients | BLOCKED_WITH_EXACT_REASON | Need F(chi) and couplings (T1899). | B1, F |
| B10 | S65 B10 | SM gates 0/36 | BLOCKED_WITH_EXACT_REASON | B1, B3-B8 precede every gate. | B1-B8 |
| B11 | S65 B11 | P2 structure | BLOCKED_WITH_EXACT_REASON | No CST fibre, Dirac operator or dynamics (T2067-T2079); only numerical BD / dimension data. | CST fibre construction |
| B12 | new | P3 / P4-P6 carrier maps | BLOCKED_WITH_EXACT_REASON | CFS spin dimension 1 cannot carry DA/O (T2032); Two-Tier algebra computed but no CDT/CST/CFS-to-Two-Tier map (T2081-T2083). | path-specific carrier maps |

## Falsifications

| id | target | finding | consequence | evidence |
|---|---|---|---|---|
| F1 | Session 65 T1771-T1782 implicit: the ensemble's single layer per pattern is canonical | The minimal-N32 rule has no invariant justification; N32 histograms over patterns take 7 distinct forms in the flip regions and the rule discards 166 of 250 layers per flip region. | Session 65 non-stacked ensemble re-labelled 'representative ensemble'; transfer weights use all layers. | layer-orbits-66 row 1; T1874 |
| F2 | Session 65 T1767/T1786 evidence class 'exact inertia' for eigenvalues | Counts were exact (Descartes on real-rooted characteristic polynomials), the eigenvalue values were floating point. | Counts now doubly exact (LDL + Descartes); values labelled NUMERICAL. | transfer-inertia-66; T1827 |
| F3 | Session 66 draft: eta(L(p,-q)) = -eta(L(p,q)) for the same spin label | False for even p (L(2,1): both -1/4); orientation reversal negates the eta multiset over spin structures, possibly exchanging them. | Java flag corrected before the test run; Python check F1. | lens-dirac-66 row 0 col 5; verifier F1 (run 1 failure) |
| F4 | Session 66 test draft: smallest Dirac level on lens spaces is always 3/2 | L(4,1) with eps = -1 projects out the whole k = 0 level (smallest |lambda| = 5/2). | Test expectation corrected (targeted run 1 failure); operation unchanged. | maven_targeted_test_run1.log; T2007 |
| F5 | Hypothesis: S^3 slices are positively curved (slightly closed) | C(4,15) is a PL 3-sphere with negative equilateral Regge curvature. | Closed topology does not imply positive curvature; hypersphere hypothesis needs a measure on slice densities. | slice-curvature-sign-66 row 1; verifier C1 |

## Suggestion map

Each of the 33 mandatory directions of the session prompt §14.2 (titles paraphrased) is mapped to the tasks that implement, prove, falsify or block it. None is left as future work without an exact reason.

| # | direction | tasks | outcome |
|---|---|---|---|
| 1 | Action uniqueness / admissible local class | T1837-T1840, T1854-T1855 | NON-UNIQUE (exact finite theorem); extension stated |
| 2 | Regge structure, exact Jacobian | T1841-T1842, T1831 | PROVEN_COMPUTER_ASSISTED |
| 3 | Independent volume / curvature-squared / Weyl terms | T1843-T1845, T1904 | rank data; Weyl not in stated 4D action |
| 4 | Gluing, locality, relabelling, time reversal | T1846-T1849 | class satisfies all; no selection |
| 5 | Hard-core / spectral constraints on the action | T1851-T1853 | NO_GO (no constraint) |
| 6 | Measures M0/M1/G1/G4, orbit vs groupoid | T1856-T1860 | explicit; manuscripts ambiguous |
| 7 | Reflection positivity / exact inertia | T1827, T1861-T1862, T1892-T1893 | M1 selected on stacked sector (CONDITIONAL) |
| 8 | Wick prescription | T1863 | BLOCKED B3 |
| 9 | Scale | T1864, T1912, T1946 | BLOCKED B4 |
| 10 | Exact local move layers and orbits | T1866-T1878 | PROVEN_COMPUTER_ASSISTED |
| 11 | Representative-layer rule | T1874 | FALSIFIED (F1) |
| 12 | Non-stacked ensemble + PL certificates | T1879, T1883-T1886, T1829 | certified per configuration |
| 13 | Slice catalogue / move connectivity | T1880-T1882 | 1 vs 5 components |
| 14 | All-layer transfer, detailed balance, primitivity | T1887-T1891 | extended M1 open (T2121) |
| 15 | Continuum / infinite volume | T1895, T1947-T1948 | BLOCKED B5/B6 |
| 16 | F(chi), nu_eff, RVM identifiability | T1897-T1899, T1922-T1923 | CONDITIONAL / BLOCKED B9 |
| 17 | Radion potential and stability | T1914-T1921 | AdS minima only; native runaway |
| 18 | Hypersphere hypothesis vs curvature sign | T1910-T1911 | S^3 does not force R>0 (F5) |
| 19 | Simplex metrics, Gram admissibility, Hodge star | T1926-T1930 | (4,1) not well-centred |
| 20 | Metric FEM vs graph spectra, spectral dimension | T1932, T1939-T1940 | NUMERICAL |
| 21 | Kaehler-Dirac, index, tastes | T1934, T1936, T1941-T1942 | index 0, 4 tastes |
| 22 | Spin structures / spin transport / overlap | T1935, T1937, T1943 | 2 spin structures; transport and overlap BLOCKED |
| 23 | CDT-class refinement | T1944-T1945 | NO_GO (Chebyshev) |
| 24 | Fold fields / defects | T1949-T1951, T2048-T2049 | OPEN/BLOCKED |
| 25 | Doubled real structure / species projectors | T1956-T1965, T1979-T1980 | J exchanges species (B8) |
| 26 | Majorana / B-L / colour-chirality | T1971-T1975, T1996-T1997 | NO_GO |
| 27 | Higgs invariants and potential | T1981-T1988, T1998-T2002 | BLOCKED (no D_F) |
| 28 | Yukawa, masses, CKM/PMNS | T1989-T1995, T2003-T2005 | universal; no mixing |
| 29 | Lens/Hopf eta, zero modes, spin structures | T2006-T2012, T2021-T2026 | exact |
| 30 | Equivariant / monopole family index, triality | T2013-T2020, T2027-T2030 | input-determined; no family selection |
| 31 | P3 CFS bounds, symmetry, DA/O coupling | T2031-T2055 | exact rank-one bounds; coupling BLOCKED |
| 32 | P2 BD action, dimension, CST fibre/Dirac | T2056-T2080 | NUMERICAL; structure BLOCKED |
| 33 | P4-P6 Two-Tier, anomalies, crystallography, six-path graph | T2081-T2120 | exact algebra; vector-like; graph 35 nodes |

## Next

T2121: M1 (labelled/groupoid-cardinality) extended non-stacked transfer and its exact inertia; then B8 (native D_F).
