# Session 45 (T1022+) — independent verification

Controls: `tools/task1022_plus_controls.py`, tests `tools/test_task1022_plus_independent.py` (12 tests). No Java output is
read. The Dixon model is the independent Cayley–Dickson model of `task969_plus_controls` (coordinates `c·32 + q·8 + o`,
own sign conventions); only basis-independent invariants are compared.

| result | Java method (exact) | independent method | agreement |
|---|---|---|---|
| T1022 Lorentz cone | Clifford quadratic + exact 64×64 congruence inertia | floating eigenvalues of `a₀ + x·R_iq` (a₀ ± \|x\|, 32 each); numerical commutant symmetric part | spectra, inertia (64,0,0)/(32,0,32)/(32,32), Sym = 4 of 8 |
| T1023 CFS penalty | exact closed-chain quadratic, moment identities | numerical eigenvalues of all products `F_iF_j`, `L = Σ\|λ\|² − (Σ\|λ\|)²/64` | 16/3, 512/243, 1024/81, 512/81, a=b → 0 |
| T1029 native D | exact first-order solve over `(Env_L, R_N)` | direct check of `D = R_iv` (symmetric, Γ-odd, J-linear, commutes with all 64 `L_a`, `D² = \|v\|²`, rank 64, breaks W); `R_iu` not Γ-odd | all properties |
| T1029 Majorana | exact sparse solve | numerical nullspace on 2080 symmetric coordinates (colour u = 7 in the control model) | 32 and 20 |
| T1028 Lie cohomology | exact centroid/ideal/Killing + Künneth from computed brackets | Gell-Mann / Pauli structure constants, Chevalley–Eilenberg `d₂, d₃` numerical ranks; Poincaré product; Chern–Weil generating function | H³ = 22, H⁵ = 37, Inv₃ = 69, Killing (0,11,0) |
| T1024 CDT carrier | exact so(V,g_E) ideals, centroid, Pfaffian labels | sympy Gram from an independently coded simplex; unnormalised Hodge star `S² = det g_E · I` on Λ²; square class of `g_E(n,n)` | det 9/16, 1, 11/16, 9/16; classes 2, 3, 22, 3; AJL det −5/16 |
| T1030 overlap gap | exact identities + inertia of `W(H_W² − λ²)` | independently built staircase complexes, orthonormalised weights, numerical spectra and signature | min spec 1/4 attained; ≥ 7/4; index −2 / 0 |

**Java-only (no independent control):** the 128-dimensional Two-Tier commutants and Φ-transfer span (T1027), Der(B) = 13
and its ideal structure (T986), relabelling covariance and soldering constant κ (T1026). These are covered by exact
JUnit assertions and by internal consistency checks (Der(TT) = 26 reproduced against `FullTwoTierDerivationAlgebra`;
TT Inv₃ = 69 equals the Chern–Weil count computed independently).
