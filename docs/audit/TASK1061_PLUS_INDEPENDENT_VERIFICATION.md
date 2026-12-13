# Session 47 — independent verification (T1061–T1090)

Python controls (`tools/task1061_plus_controls.py`, tests `tools/test_task1061_plus_independent.py`) never read Java output. Each rebuilds the
object from first principles; exact (fractions / sympy) unless labelled NUMERICAL.

| Java result | Java operation → task | Python control | kind |
|---|---|---|---|
| block ranks (12, 4, 6, 6, 2, 2) | `cdt-hypercharge-selection` → T1061 | `octonion_blocks`: Fano octonions, Der(O) = 14, su(3)_e = 8, fixed (1, e) ⇒ (6, 2) per copy | exact |
| plane P anomaly-free, rays d1 = 0, d2 = 0, T3R | `cdt-hypercharge-selection` → T1061–T1063 | `charge_plane`: anomaly rows from ranks; cubic ≡ 0 on P; rays from linear conditions | exact (P basis supplied as T3R, B−L: consistency check of the covariance step, not an independent derivation of D0-covariance) |
| k3 = k2 = 2, k1 = 10/3, sin²θ_W = 3/8; T3R ray fails Higgs neutrality | `cdt-spectral-coupling` → T1089 | `spectral_couplings` from ranks and Y6 | exact |
| dim Inv₃ = 17 | `cdt-anomaly-descent` → T1086 | `inv3_dimension`: Gell-Mann/Pauli + u(1)³, invariance system | exact |
| λ² class 6 on the conic, Wick threshold 7/12, α = 3/4 ↔ (13, 16) | `cdt-transport-alpha-family` → T1067 | `alpha_conic` | symbolic |
| L = 4(a+b)⁴(1+c)(c−γ)₊, Lip identity | `cfs-kernel-scaling` → T1082 | `cfs_scaling` (81 rational points) | exact |
| bracket [0.9607581, 1.0354479] | `cfs-polarisation-global-bracket` (S47 witnesses) → T1082 | `cfs_lower` (Sturm via sympy `count_roots`), `cfs_upper` (exact S) | exact |
| LP saturation ≈ 0.96077 | — | `lp_saturation` | **NUMERICAL** (HiGHS on a grid) |
| support ≥ 13 | `cfs-support-bound` → T1087/T1088 | `support_bound` | exact |
| f₅(1/2) = −693/32768 | `cfs-uniform-instability` → T1083 | `uniform_coefficient` (sympy integral) | exact |
| E[S_BD] flat = 1 (N ≤ 7); S1(7; uv) = 79/1120; separable w ⇒ 0 | `cst-curved-bd-ensemble` → T1079 | `flat_census` (all N! permutations), `curved_first_order` (independent sympy integration) | exact |
| T1039 Eilenberg dims H 6, O 5, T 0 | Session 46 `eilenberg-identity-singlet-criterion` | `eilenberg_all`: integer Cayley–Dickson tables, exact rank (replaces the Session 46 floating-point rank; the 400-triple sample for T is deterministic and rank 12 on it is an exact proof) | exact |

Not independently re-derived in Python (Java exact only): D0-covariance (T1061), real-structure dimensions (T1065), transport refinement and
fold patching (T1066, T1068), transported Dirac (T1069/T1070), triality centraliser (T1071), TT derivations/charges/bimodule/Dirac
(T1075–T1078), spin and incidence certificates (T1080/T1081), P6 reduction (T1084: algebraic identity, exact in Java), stability (T1085).
