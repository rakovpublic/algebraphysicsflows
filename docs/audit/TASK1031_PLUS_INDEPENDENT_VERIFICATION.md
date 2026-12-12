# Session 46 — independent verification (T1031–T1060)

Java results run through the registered operations and typed flows. JUnit: `groupimp/src/test/java/mathematics/numbers/Task1031PlusSession46Test.java`
(11 tests). Independent controls: `tools/task1031_plus_controls.py` (sympy/Fraction, no Java), with tests in `tools/test_task1031_plus_independent.py` (9 tests).

| result | Java (op → JUnit) | independent control | independence |
|---|---|---|---|
| CDT face census, heights, det g_E (T1033) | `cdt-glued-carrier-transport` → t1033 | `cdt_census`: own slab rebuild, sympy Gram matrices, α = 3/4 and 1/2 | independent |
| four-copy charges, anomaly planes, Majorana rays (T1043, T1059) | `cdt-four-copy-chiral-module` → t1041 | `four_copy_charges`: sympy anomaly polynomials from the block ranks | partial (uses Java block ranks 12,4,6,6,2,2 as input) |
| CFS upper witness, LP lower bound, Legendre coefficients, octahedron (T1047, T1048, T1050) | `cfs-polarisation-global-bracket` → t1047 | `cfs_bracket`: Fraction re-evaluation, own Sturm check, independent 2×2 Pauli-matrix model of L (max error < 1e-9) | independent |
| two-tier coupling 32/3, 100/9, 1024/243 (T1049) | `cfs-two-tier-polarisation-action` → t1049 | `two_tier_coupling`: decomposition formula evaluated on independent configurations | independent of the 128×128 chains (formula-level) |
| Eilenberg identity dimensions H 6, O 5, T 0 (T1039) | `eilenberg-identity-singlet-criterion` → t1039 | `eilenberg`: Cayley–Dickson products and own linear algebra | independent |
| 2D-order census and Pfaffian label (T1053, T1055) | `cst-*` → t1053 | `census`, `pfaffian_label`: brute-force permutations, own Pfaffian | independent |
| TT central chirality, classifier, charges (T1044–T1046) | `two-tier-native-chirality` → t1044 | — | Java-only |
| hinge holonomy (T1037), spinor transport (T1036/T1038), fold frame (T1034/T1040), two-carrier (T1031/T1032), Yukawa/real structure (T1042/T1058) | respective ops → JUnit | — | Java-only |
| incidence anti-isomorphism (T1054) | `cst-time-reversal-incidence` → t1053 | — | Java-only |

Cited, not re-proved: the Delsarte–Yudin LP principle (positive-definite Legendre expansions give lower bounds via the addition theorem); the Tammes N = 13 bound
(Musin–Tarasov 2012), used only to exclude separated configurations; the Barnich–Brandt–Henneaux antifield descent (T1051, CONDITIONAL).

Numerical inputs: the CFS witness configurations were found numerically (Python optimiser, LP). Only their exact rational verification is claimed.
