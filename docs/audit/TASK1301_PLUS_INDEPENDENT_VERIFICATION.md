# T1301+ Independent verification (Session 55)

`tools/test_task1301_plus_independent.py` imports only `tools/task1301_plus_controls.py`, which in turn reads nothing produced by the Java code. Only the Session 54 operator fixture is shared, and it contains operators, not result tables. Re-run on 2026-12-14T12:25Z: 21 tests OK.

| Test class | Checks | Independence |
|---|---|---|
| SphereEmbeddingInAngles | Scal, Einstein, volume 2π²R³, n, K = h/R, H, Gauss, Codazzi, contracted Gauss, reversal (D = 2, 3) | FULL: hyperspherical angles vs Java stereographic jets |
| FlatLimitAndDeformations | area/volume series, Gray (D = 2…5), RNC; S² first variation for l = 0…3 | FULL: sympy series; polar coordinates |
| TopologyByOwnSmithForm | H_*(S^D), H²(S³) = 0, H¹(S³;Z₂) = 0, lens H₁ = Z_p and spin count | FULL: own SNF on a different complex (simplex boundary) |
| ClosedFlrwAndBranes | Friedmann k = +1, Bianchi, Lorentzian constraint, static instability; R^{1,4} embedding; comoving geodesics; minisuperspace; Casimir 1/240; Nambu–Goto | FULL: sympy in (t, χ, θ, φ) |
| RvmOnClosedHypersurface | variants A/B, ratios 1/(1−3ν) and 1/(1−2ν), Ḣ derivation | FULL: symbolic substitution |
| IsometriesHarmonicsDirac | so(4) certificate, isometry dims 6/4/3, harmonic dims, moments, Dirac S³ spectrum, isotropy | FULL: own quaternions, kernels, explicit σ·J |
| HopfFluxRadion | Hopf scal/|ξ|²/|F|²/K_B/c₁, monopole zero modes, flux radion | FULL: Euler angles, sympy solve |
| ProductGeometryOperators | OP20 330 words / 0 traces, Tr(A⊗B) identity, Higgs product ρ*, a₄, critical R² | OPERATOR-LEVEL (fixture operators; tensor products built here; mod p = 1000003 corroborated exactly) |
| HspDependencyGraph | 31 nodes, 63 edges, acyclic, status counts | record check |

The JUnit `Task1301PlusSession55Test` (14 tests) checks the Java outputs against exact expected values and against each other (cross-operation identities).
