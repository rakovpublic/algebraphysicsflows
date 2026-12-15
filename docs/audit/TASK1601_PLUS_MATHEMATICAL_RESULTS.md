# Session 63 — mathematical results (T1601–T1678)

Input `372d7fb743ac9cde7991f4c1229702b5a13e361d` (tree `b801c131`, parent `52979b8`), 2026-12-15. Primary path P1 (CDT–DA/O); P2–P6 untouched.
All statements are exact over Q (or a stated number field) unless marked NUMERICAL. Implementation: `groupimp/src/main/java/mathematics/topology/Session63Derivation.java`
(13 operations `CCDRFinitePath.*-63`, typed flows in `DAOModuleFlow`). Test: `Session63CriticalDerivationTest` (14 tests). Independent check: `tools/session63/verify_session63.py`.
Carrier: CDT slab S^3 x I (20 simplices, 45 interior faces), face 5 (types 2|2), alpha = 3/4; internal DA/O module H (32 real dims). **SM: NOT_DERIVED (0/36 gates).**

## B0. Source-to-claim table (T1603)

| Object | Source | What it is | What it is not |
|---|---|---|---|
| Edge Gram G, normal n, gE, Regge face maps T, hinge holonomies | `CDTSimplicialSlab`, `CDTGluedCarrier`, `CDTSolderedCarrier` | native Lorentzian simplicial geometry | spinors |
| Cochain Hodge–Dirac d + d* | `CDTSpectralOperator`, `diracKahlerBoundary63` | Dirac–Kähler operator (4 species) | Weyl operator |
| Lambda(V) with c(v) = eps(v) + s iota(Gv) | `Session63Derivation.cliffordLambda` | DK Clifford module, left action; right action = species | irreducible spinor |
| Irreducible Clifford module | decided by `ramified` (Hilbert symbols) | exists over Q for c^2 = +g | a choice-free subbundle of Lambda |
| H (32), D0, Gamma_int, J, g | `CDTChiralCompletion`, Sessions 57–62 | internal DA/O module (associative matrix algebra acting on it) | spacetime spinors; the octonion product |
| Lambda (x) H | `combinedCarrier63` | product fibre, Cl (x) 1 and 1 (x) End(H) | an intrinsic (non-product) chiral bundle |

## B. Spinor bridge

**S63-1 (T1605, PCA).** Exact Betti numbers over Q and F_2 of the native complexes: S^3 x I: (1,0,0,1,0), orientable, H^2(F_2) = 0 → spin, unique structure; S^3 x S^1: (1,1,0,1,1), two structures; one stellar refinement preserves this. Premise: the standard topological criterion (w_2 ∈ H^2(M;F_2)).

**S63-2 (T1606/T1607, PCA).** {c(v),c(w)} = 2sG(v,w) on all 20 simplices for s = ±1; omega (antisymmetrised) has omega^2 = det G and anticommutes with every c(v); relabelling gives omega → det(R) omega. det G = −9/16 (types 1,4), −1 (types 2,3).
Hilbert symbols of a rational diagonalisation: for s = +1 (c^2 = +g) Cl(V,G) ≅ M_4(Q) on every type — a **rational irreducible (Majorana) spinor fibre exists**; for s = −1 it is ramified at the real place and one prime, split by Q(sqrt −3).

**S63-3 (T1608/T1609, PCA).** Lambda(T) intertwines Clifford actions on all 45 faces, is rational and satisfies the inverse law: canonical DK spin transport. Each of the 40 closed hinge holonomies is a rotation of a positive-definite plane with cos delta in 10 rational classes; its Spin lift S = c(b)c(a) has spinor norm theta = G(a,a)G(b,b), a square on 4 hinges and in classes {5, 13, 65} on 36. **Irreducible spin transport needs Q(sqrt 5, sqrt 13)** (degree 4), not L.

**S63-4 (T1610/T1652, PCA/PARTIAL).** Four endpoint domains (absolute, relative, Dirichlet at either end). S^3 x I: kernels 2, 2, 0, 0; index 0 on all. S^2 x I: indices 2, −2, 0, 0 (boundary-condition dependent). Mixed domains have no zero modes.

**S63-5 (T1613, PCA).** Gamma = omega J / sqrt(12(−det G)) has Gamma^2 = 1, anticommutes with c(v) (x) 1, and is defined over L = Q(sqrt 3) iff −det G is a rational square: true on all 20 simplices at alpha = 3/4, false on all at alpha = 1. **Session 62's alpha-admissibility condition is exactly rationality of the physical chirality over the native field.**

**S63-6 (T1617/T1618).** Lambda = 4 × irreducible (left commutant dim 16); the species algebra commutes with omega (vector-like). Reducing to one species needs a holonomy-invariant primitive idempotent of the right Clifford algebra — not constructed (BLOCKED).

## C. Electroweak and Majorana

**S63-7 (T1623–T1626, PCA).** Lorentz-commuting operators: Cl' (x) End(H). Species su(2)'s are vector-like, so a chiral weak action is necessarily 1 (x) W; W acts only on Gamma_int = +1 (rank 16/0), T3R only on Gamma_int = −1. Commutant of g: dim 12, commutative; abelian gauge directions z(g) = span(T3R, B−L).

**S63-8 (T1629/T1630, NO_GO scoped).** Spectral potential on X = v D_2 + s T_A: with x = v^2, y = s^2 and scale f_2Λ^2/f_0 removed,
V = −(64x + 48y) + 64x^2 + 192xy + 576y^2 (traces t_D = q_D = 64, t_2 = 48, t_4 = 576, q_2 = 192; odd traces 0). Delta = 110592 > 0, but y* = −1/18 < 0; global minimum on the Higgs axis (depth 16 vs 1), sigma curvature +48. **For every positive moments, sigma = 0: A_M fails at the vacuum and B−L is unbroken.** ({D_2, T_A} ≠ 0; the draft assumption of anticommutation was falsified, F63-2.)

**S63-9 (T1634, PCA).** On the product carrier, Z3 × Z2 × U(1)_Y has a 6-element kernel and no element acting as −1; with U(1)_{B−L}, 18 elements act as −1. Spin–charge identification is available only if B−L is gauged.

**S63-10 (T1635, CONDITIONAL).** tr((Gamma_4 (x) 1)P_+(1 (x) X)) = tr(Gamma_4)trX/2 + tr(Gamma_4^2)tr(Gamma X)/2 = 8 tr(Gamma X): internal anomaly traces (all 0) are the 4D ones on the product fibre; 32 doublets (even).

**S63-11 (T1636).** KO6 form B_1 invariant under the 9 generators commuting with D_2; all 13 traceless on H_2^+ → gauge-invariant Pfaffian. T1614: the real (Majorana) spinor fibre over Q justifies the Pfaffian principle (mostly-plus convention).

## D. Higgs, Yukawa, masses

**S63-12 (T1639, PARTIAL).** g-invariant symmetric forms on the 16-dim Higgs space: exactly 16. Spectral action selects 1 → 15 free (reconciles the earlier "15").
**S63-13 (T1640/T1641/T1644, NO_GO scoped).** Degeneracy = unitary invariance of Tr f(D^2). A splitting term must be Tr(Z f(D^2)) with Z non-scalar in the 6-dim self-adjoint commutant; native Casimirs separate all 6 isotypes but every weight is a free coefficient. No parameter-free native lifting.
**S63-14 (T1647, PCA).** Vacuum direction is moment independent; size ∝ f_2Λ^2/f_0; moments free.

## E. Families

**S63-15 (T1649–T1655, PCA/NO_GO).** Commutant 12 = 6 × Q(J): multiplicity one; Hom_g between isotypes 0; 64 universal sign patterns sum ±J P_i, none in g; colour (3 of 6 isotypes singlet) and weak (4 of 6) instantons non-universal; b_2 = 0 on native complexes → no B−L monopole background; DK index 0. **One family; CKM/PMNS trivial; Jarlskog 0.**

## F. CDT dynamics and alpha

**S63-16 (T1657, PCA).** Rational points of 2t^2 − 3s^2 = 5: slope m through (3,4), u = (18 − 16m)/(2m^2 − 3), s = 3 + u, alpha = (s^2 − 3)/8. Complete: recovers 3/4, 83/4 (≤ 200, Java) and 327/100 (≤ 400, Python).
**S63-17 (T1658, PARTIAL).** D_{1,4}/D_{2,3} = (8α+3)/(12α+7), derivative 20/(12α+7)^2 > 0: alpha is non-redundant.
**S63-18 (T1660, PCA).** 120 vertex orders → one causal census (10 + 10 per layer): single configuration class.
**S63-19 (T1664, NUMERICAL).** d_s on periodic slab (L = 6): 1.9208 … 1.0064 (s = 4 … 128), max < 4.

## G. Quantum consistency

**S63-20 (T1671/T1672, PCA/FALSIFIED).** 1/g_Y^2 = y^T K y with y = (1,1) runs with Σ Y_+^2 above and below M_I; sigma has q_R + q_BL = 0 and is a singlet: delta b_i = 0. B ≤ 65/106 for every native threshold → FALSIFIED in the extended scope.
**S63-21 (T1669/T1673, PARTIAL).** gE positive definite (and Λ^2 gE) on all 20 simplices; g = [g,g] ⊕ z, 13 = 11 + 2, trace form and Killing form negative definite.
**S63-22 (T1670, CONDITIONAL).** U(1)_J anomaly: Tr(Gamma W_0^2) = −192, Tr(Gamma col_0^2) = 0 → theta_SU(2) removable, theta_SU(3) physical and unselected.

## Acceptance-gate ledger (P1)

| Gate | Status |
|---|---|
| spin structure / spinor fibre / DK transport | derived (finite) |
| irreducible spin transport | conditional: Q(sqrt 5, sqrt 13) |
| physical chirality | derived over L at admissible alpha (uses J); product grading conditional |
| species reduction (no doublers) | blocked |
| continuum spinor limit, native measure, 4D regime | blocked / NUMERICAL negative |
| colour, weak | derived (internal) |
| hypercharge, EM | conditional (A_M; A_M not implied) |
| Majorana / B−L breaking | NO_GO (spectral slice) |
| masses / Yukawa hierarchy | NO_GO |
| three families, CKM/PMNS/CP | NO_GO (one family) |
| unification B-test | FALSIFIED (extended scope) |
| unitarity, gravity, constants, RVM | blocked |

**Physical SM gates passed: 0/36. SM NOT_DERIVED.**
