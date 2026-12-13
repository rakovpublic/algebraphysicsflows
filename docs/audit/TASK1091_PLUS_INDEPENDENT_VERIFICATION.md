# Session 48 — independent verification (T1091–T1120)

Python controls (`tools/task1091_plus_controls.py`, tests `tools/test_task1091_plus_independent.py`, 11 tests) never read Java output. Each
rebuilds the object from first principles; exact (fractions / sympy) unless labelled NUMERICAL.

| Java result | operation → task | Python control | kind |
|---|---|---|---|
| derived plane basis (1,−3,0,2,−4,−2), (0,0,1,−1,1,−1); cubic ≡ 0 | `cdt-covariance-rank-certificate` → T1091 | `charge_plane_basis`: anomaly rows rebuilt from ranks / colour / weak / chirality; same plane as span{T3R, B−L} | exact (checks the anomaly step and the plane, not the D0-covariance rank) |
| κ = 1/3, −1/3, 1 on the three Majorana lines (T3R not excluded) | `cdt-vacuum-charge-selection` → T1092 | `vacuum_kappa`: neutrality of the l+ → l− Higgs component of Q = T3 + κy/2 | exact |
| k3 = k2 = 2, k1 = 10/3, sin² = 3/8; T3R k1 = 2, sin² = 1/2; 9/10 only with y/6 | `cdt-spectral-action-coefficients` → T1103 | `spectral_on_ray` | exact |
| H⁰..H⁴ = 1, 2, 1, 2, 4 | `cdt-bv-cohomology` → T1102 | `ce_cohomology`: explicit structure constants (Levi-Civita, Gell-Mann), exact coboundary ranks for su(2) ⊕ u(1)² (≤ 4) and su(3) (≤ 3), Künneth | exact |
| S1(N; uv) closed form, deviations at N = 10, 20, value at N = 40 | `cst-bd-asymptotics` → T1110 | `bd_closed_form` vs Session 47 `curved_first_order` (independent sympy 4-fold integration, N = 3..6); limit 1/2 at N = 10⁷ | exact; limit check NUMERICAL |
| dim Inc = 36 (8-chain), 12 ([2,0,3,1,4]) | `cst-interval-compression` → T1112 | `incidence_dimension` | exact |
| S < 129431/125000, S < 1.0347, k_min = 13 | `cfs-improved-upper-witness` → T1113 | `cfs_upper48`: own stereographic map and Lagrangian, Fraction sums | exact |
| cover (−1, −11/20] l3, (−11/20, 1/4] l4, (1/4, 9/20] l5 | `cfs-instability-cover` → T1114 | `cover_check`: sympy Legendre integral, factor (1+γ) removal, `count_roots` | exact |
| cross-summand products vanish, S_k = S/k | `cfs-dispersion-sequence` → T1115/T1117 | `dispersion`: numpy block embeddings | exact zeros (floating matrices with disjoint support) |
| S5 commutant 1, A5 commutant 2 on 6-dim co-closed cochains | `crystallographic-slice-symmetry` → T1119 | `slice_symmetry`: explicit 6 × 6 representation matrices, intertwiner equations (Kronecker form), rank | NUMERICAL rank of an integer-structured system (tolerance 1e-8); independent of the character formula used in Java |

Not independently re-derived in Python (Java exact only): D0-covariance rank (T1091 rows 0–3), Majorana naturality and the doubling (T1093),
curvature selector (T1094), deficit scan (T1095, NUMERICAL in Java), face classification and 2-3 moves (T1096), Dirac bound (T1097), Betti numbers
of the periodic complexes (T1098), census (T1099), Higgs / Yukawa operators (T1100/T1101), bimodules (T1105), Two-Tier package (T1106–T1109),
boost connection (T1111, exact polynomial identities), P6 classification (T1116).
