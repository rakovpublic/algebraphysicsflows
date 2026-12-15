# Session 68 — Mathematical results (T2621–T2790)

Input: `ccdr-derivation-audit` at 1f01d25. SM stays NOT_DERIVED, with 0/36 gates. Author state: X1a PROVISIONAL, X3 PROVISIONAL, X4 ADOPTED; every other extension is NONE.

Labels come from the closed record enum. Numbers come from `docs/audit/evidence/session68/session68_runs.json` (Java, `Session68CriticalDerivationTest`). Independent checks are in `tools/session68/verify_session68.py`.

## B0 — Continuum obligations (T2636; all OPEN)
No finite result satisfies a `continuum_required` edge.

| Node | Statement | Obligation | Domain |
|---|---|---|---|
| P1.CONT.M1_continuum_limit | A sequence of CDT ensembles (T, m → ∞, at couplings on a critical surface) has a limit in which the rescaled observables converge to a 4D continuum theory. | Construct a critical surface and prove convergence of at least the volume profile and the spectral dimension. | Stacked M1, X1a baseline, X3 α > 7/12 |
| P1.CONT.M2_positivity_all_sizes | The transfer matrix is positive (reflection-positive) for every slice size m on one coupling trajectory, and Z is finite. | Uniform-in-m positivity (u > u*(m) with u* increasing: 0.347, 0.556, 0.847, 1.228, 1.626, 1.967 for m = 1..6), together with entropic convergence (κ₄ > ln μ, where the slot-tree bound gives μ ≤ 256/27). | X2 = M1 representative |
| P1.CONT.M3_spinor_limit | Kähler–Dirac on Whitney forms converges to a continuum Dirac operator, with 2⁴ tastes. | A taste-splitting limit h → 0 and a spectral convergence rate. | Kuhn T⁴, CDT complexes |
| P1.CONT.M4_finite_size | Finite-size scaling of the gap and ξ identifies a second-order point. | ξ(m) growing without bound at fixed c (not seen: ξ = 1/ln 4 at m = 6, c = 2, x = 1/2). | Stacked M1 trajectory |

## B — Whitney forms and refinement (T2637–T2665)
- **Whitney mass matrices** (CONDITIONAL_ON[X3:PROVISIONAL]):
  - M_k[s,t] = (k!)² Σ (−1)^{i+j} ∫λ_{s_i}λ_{t_j} det C[s∖s_i, t∖t_j], where C is the gradient Gram.
  - At α = 3/4, every M_k (k = 0..4) is PD on both (4,1) and (3,2), with det G₄₁ = 3/16 and det G₃₂ = 1/8.
  - At α = 7/12: det G₃₂ = 0, rank 3, inertia (3,0,1). Every Gram operation rejects α ≤ 7/12.
- **Theorem (T2643).** On a nondegenerate simplex with a PD metric, each Whitney mass matrix is the L² Gram matrix of linearly independent forms, so it is PD. Well-centredness is not needed.
- **Cohomology.**
  - d∘d = 0 holds exactly.
  - CDT S¹×S³ configurations (T = 3, 4) have Betti numbers (1,1,0,1,1).
  - Kuhn T⁴ has Betti numbers (1,4,6,4,1).
- **λ₁ on CDT** (Euclidean, α = 3/4; NUMERICAL):

  | T | Whitney P1 | Lumped | Graph |
  |---|---|---|---|
  | 3 (N = 450) | 11.0009 | 6.4784 | 7.4257 |
  | 4 | 5.5809 | 4.1374 | 4.6862 |

  These do not agree with the Session-66 N = 450 numbers (3.899 and 4.194). The discrepancy is recorded and not reconciled.
- **Kuhn T⁴.**
  - Exact P1 symbols (consistent, lumped): (54, 27) at L = 3; (48, 32) at L = 4; (216/5, 36) at L = 6. Multiplicity 8.
  - Order 2.02, and Richardson extrapolation recovers 4π² to 3.2·10⁻⁶.
  - Whitney 1-form Hodge Laplacian: 4 harmonic forms; λ₁/4π² = 0.750 (L = 3) and 0.926 (L = 6).
- **Refinement.**
  - Freudenthal: 16^ℓ children and 8 similarity classes. Every child is foliated, but none is equilateral CDT.
  - Bey, sphere-projected: λ₁V^{2/3} = 21.086, 22.846, 22.389, 22.105 against the round value 21.9116. The minimum dihedral angle falls from 70.5° to 24.8°. NUMERICAL.
- **Trajectories** (CONDITIONAL_ON[X2:SCENARIO=M1]):
  - Exact sandwich: Σx^{2Tn₀} ≤ Z ≤ (1+c⁻³)^T Σx^{2Tn₀}.
  - Counts at m = 7: 969 states; per n₀ = 5..12 they are 1, 1, 1, 3, 7, 30, 131, 795.
  - Every count lies below the slot-tree bound (1, 5, 30, 200, 1425, 10626, 81900, 647280) and above the count of trees of degree ≤ 5.
  - The link-RP threshold equals u*(m) for m ≤ 5.
- **Kähler–Dirac (T2656).**
  - 16 zero modes (the sum of the Betti numbers).
  - At θ = 2πe₁/L (L = 4), the 16 lowest modes spread over [33.45, 48.00].

## C — Higgs multiplicity and masses (T2666–T2690)
All results are at face 5, α = 3/4, on the 32-dim carrier.

| Quantity | Value | Consequence |
|---|---|---|
| EW algebra / Ω¹ / self-adjoint Y | 24 / 32 / 16 | four doublets (q, l) × (t = ±), blocks 4, 4, 4, 4 |
| weak + T3R algebra / its Y | 6 / 4 | one doublet = H1 |
| T3R + B−L algebra / its Y | 12 / 8 | — |
| J central, J fixes Ω¹ | yes, yes | real structure is no selector |
| order-zero failures for b° = Jb⁺J⁻¹ | 96 / 576 | opposite action not a selector |
| τ(X) = tr(XJ) on native generators | 0; τ(J·J) = −384 | unimodularity is automatic |
| L = skew Comm(colour, J, Γ) | 16 | orbit of D0 has dim 8 = tangent dim of {Φ ∈ Y : Φ² = 1}, so 8 exact moduli (gauge orbit 3) |
| straight-line Tr X⁴ | 576 | artefact of leaving the orbit |
| witness Φ_w = D0(P_l + 2P_q) | g-value 0 (double well), h-value 216 | spectral minima depend on the cutoff: UNDERDETERMINED |
| D0² = 1 | tr D0² = 32 | equal masses in one taste (Y1 needed) |

## D — Family mechanisms (T2691–T2715)
**Commutant.** The full commutant has dimension 12 and is commutative (≅ C⁶ over the blocks). Its skew part has dimension 6, and its D0-compatible part has dimension 2.

**Six blocks** (dim, chirality, Y): (6, +, 1/3), (2, +, −1), (3, −, 4/3), (3, −, −2/3), (1, −, 0), (1, −, −2). The anomalies of Y vanish.

| Mechanism | Family number | Anomaly | Free inputs | Status |
|---|---|---|---|---|
| commutant flux F = (1,…,1) on S²/T² | n (uniform; correct chirality) | SU(2)²F = 4, Y²F = −8 | flux n | NO_GO_SCOPED (cannot be gauged) |
| F′ = (1,−1,1,1,−1,−1) | non-uniform | SU(2)²F′ = 2, Y²F′ = −4 | flux n | excluded |
| sign patterns | 64 total, 4 D0-compatible, 2 chirality-uniform | — | — | only ±F |
| magnetised T², universal charge | M | — | M | UNDERDETERMINED |
| genus-g, twisted by E | deg E (spin Dirac); deg E + 1 − g (Dolbeault) | — | deg E, g | input integers |
| T²/Z₂ | fixed points 2 (M even) / 1 (M odd); M = 6: 4 even, 2 odd | — | M | input integer |

## E — Local gauge fields (T2716–T2740)
- **Theorem B3 (T2630).** For D = D_KD ⊗ 1 + Γ_KD ⊗ D0 and A = 1 ⊗ A_F, [D, 1 ⊗ b] = Γ_KD ⊗ [D0, b]. Hence Σ a_i[D, b_i] = Γ_KD ⊗ ω_int, with no dependence on the vertex.
  - Machine-checked on P₃ × internal (160-dim, 36 pairs).
  - P1.L3.local_gauge_fields is NO_GO_SCOPED.
- **Leibniz defect (NUMERICAL).** ‖[[D,f],g]‖ for D = (d + dᵀ)/h on Kuhn T⁴:
  - smooth sector: 18.46, 12.17, 15.26, 14.37 for L = 3..6, with no decay like h;
  - checkerboard: 72.18 (L = 4) and 108.28 (L = 6).
- **Links.** With rational SO(2) links, d_U is exactly covariant (L = 4: 256 vertices, 3840 edges). This is a construction, not a fluctuation.

## F — Vacuum coefficients (T2741–T2760)

| Coefficient | Value | Provenance |
|---|---|---|
| spectral bound of D² (T = 3, N = 450) | B = 101 (Gershgorin) | native |
| bump moments above B | (1/30, 203/60, 36058/105); after f₂ matching (ratio 203/205): Δf₀ = 1/3075, Δf₄ = −72826/21525 | FREE_INPUT (cutoff) |
| σ-mass coefficient (T = 4, N = 600, tr D² = 4000) | ⟨D²⟩ = 20/3; sign change at moment ratio 40/3 (+4000 below, −8000 above) | FREE_INPUT (f₂/f₄) |
| S¹ Casimir, nB = 16, nF = 32, D = 5 | periodic +16, antiperiodic −46 | FREE_INPUT (spin structure) |

No weight, moment, cutoff, flux, sign, radius or counterterm was chosen to produce a vacuum.

## G — Structural Z₂ and paths P2–P6 (T2761–T2775)
- **Theorem (T2762).** Suppose an involution Z satisfies ZeZ = 1 − e and commutes with Γ and with the gauge algebra. Then tr(eΓP(Q)) = tr((1 − e)ΓP(Q)) for every polynomial P.
  - Instance C⊗H⊗O (64-dim): every difference vanishes for k ≤ 4.
  - With Γ_a anticommuting with Z, the differences still vanish in this instance.
- **P3.** The left octonion multiplications satisfy Cl(0,7). A compatible structure exists iff 8 | n (checked for n ≤ 16), with an explicit construction at n = 8.
- **P6.** Hom(E₊, E₋) = 2(64/4n)²: 512, 128, none, 32 for n = 1..4.
- **Diamond swap** (r = 2): 36 pairs, 6 fixed, eigenspaces 21/15.
- **P2.** N = 3200 was not run (NOT_RUN_RESOURCE_LIMIT).

## H — Gates and graph
- **Typed graph.** 203 nodes, 259 edges. Status is monotone over all 2¹⁴ extension sets.
- **Gates.**
  - Author state: 36/36 BLOCKED.
  - All extensions: 9 CONDITIONAL (P1 N1, N2, N3, N5, and N2 on P2–P6).
- **P1 Level-A minimum repair set** (all extensions): {M-1, M-2, critical point, EWSB}.
