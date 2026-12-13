# Session 49 — independent verification (T1121–T1150)

Python controls (`tools/task1121_plus_controls.py`, tests `tools/test_task1121_plus_independent.py`, 12 tests) never read Java output. Each
rebuilds the object from first principles; exact (fractions / sympy) unless labelled NUMERICAL.

| Java result | operation → task | Python control | kind |
|---|---|---|---|
| sweep rows D = 5..8 (6/5/4/2/8/6/2, 108/19/8/2/192/30/4, 216/13/0/0/512/34/4, 3888/67/0/0/12288/190/8), flags, 13000 histories | `compactification-chirality-sweep` → T1141 | `chirality_sweep`: own Clifford matrices (Pauli Kronecker products, different basis and phases), own lifts, projectors and traces | numpy complex matrices, integer-rounded traces (exact in value) |
| D = 5 fold ±2; circle vector-like; B+B empty; A+B ±2; Weyl unfoldable; D = 6 circle + fold 0; D = 7 circle, circle, effective fold 4; all strict D = 7 histories 0 | `chirality-inheritance` → T1135 | `history` | as above |
| relation densities 1/20 … 1/660; Dirac copies 1,1,2,2,4 | `compactification-hierarchy-truncation` → T1123 | `mm_fraction` (Γ-ratio recursion), `dirac_copies`; 2D control | exact |
| KK counts | `one-dimensional-transition` → T1124 | `kk_counts`, d = 3..11 | exact |
| E_11(1/2) = 127/64, bound 2 | `dimension-count-audit` → T1131 | `dimension_bound`, N = 5..39 | exact |
| exact E²(z), v1 ansatz = ΛCDM(Ω_m(1+ν)), derivatives 3 / 303/100, 591/100 / 6.06 | `rvm-canonical-equations` → T1127 | `rvm_ode_check`: scipy integration of the Bianchi system vs closed form (max error 1.5e-10) | NUMERICAL ODE; derivatives exact |
| branches 1/4 attractor, 3/4 repeller; Δ = 0.9761 | `rvm-vacuum-branches` → T1128 | `rvm_branches`: roots and finite-difference stability | NUMERICAL |
| interval indices 1 / −1 / 0, circle 0 (both spin structures) | `fibre-dirac-index` → T1134 | `fibre_index`: numpy incidence-matrix ranks | exact in value (integer matrices) |
| σ₁/π bracket, σ_max ≥ 199.97 at n = 100 | `fibre-continuum-dirac-scale` → T1143 | `lowest_dirac_scale`: numpy SVD | NUMERICAL |
| cascade 21/1 and 7/2 | `asynchronous-cascade-confluence` → T1126 | `cascade`: own BFS | exact |
| S₁(30; uv), S₁(30; u²v³), S₁(20; v²) = 0; approach to ½ | `cst-bd-symbolic-closed-form` → T1147 | `region_integrals_check` (sympy double integrals of the region moments) + `bd_s1` (direct alternating-binomial Fraction sums) | exact |
| f_l < 0 on [0.99, 725/729] (l = 54), [725/729, 5313/5329] (l = 73), [5313/5329, 9785/9801] (l = 99), [9785/9801, 0.999] (l = 135) | `cfs-gamma-tail-cover` → T1148 | `tail_interval_negative`: sympy Legendre integral, (1+γ) factor removal, Sturm `count_roots`; l = 54, 73 in the unit suite, l = 99, 135 checked once in the controls run (26 s and 176 s) | exact |
| 9-chain 45/8/30/21; order (3,0,4,1,5,2,7,6) 29/10/29/21 | `cst-radical-quotient` → T1149 | `order_counts`: own relation, cover and longest-chain computation | exact |
| carrier rows S/k_j, 2S/k_j, T/k_j | `cfs-hierarchy-carrier-constraint` → T1150 | `carrier_rows` | exact |

Not independently re-derived in Python (Java exact only): χ_k / Weyl audit (T1122, integer identities), composition table (T1125; covered in
part by the sweep), α ratio (T1129, Session 48 NUMERICAL input), radion exponents (T1130), fibre classification (T1132), Clifford reduction
rows (T1133; the sweep uses an independent Clifford basis), orientation sign table (T1136), non-local transport (T1137), S-breaking and
module traces (T1138), Higgs/RVM separation (T1139), compactification matter and anomaly tensors (T1140, T1145), Yukawa overlaps (T1142),
heat-kernel coefficients (T1144), P4 parity (T1146).
