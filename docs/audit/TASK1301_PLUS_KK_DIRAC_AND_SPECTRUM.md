# T1301+ KK reduction, Dirac operator and spectra (Session 55)

## §1 Isometries (T1315, T1316)

- **so(4).** Quaternion left and right multiplications give so(4) = su(2)_L ⊕ su(2)_R. Checks: antisymmetric, [L,R] = 0, brackets close, tangent to S³.
- **Isometry dimensions of left-invariant metrics.** Round 6, Berger 4 (su(2)⊕u(1)), generic 3.
- **External isometries are not gauge (NO_GO, scoped).** Killing fields of the *external* S³ generate global symmetries with conserved charges. No gauge fields arise, because S³ is space, not an integrated-out fibre (no g_μa = A_μ^I K_I^a).

## §2 Internal S^n fibre (T1314, T1317) — CONDITIONAL on model C

- **Gauge algebra and coupling.** so(n+1) with dim n(n+1)/2. The Killing average ⟨K_a K_b⟩ = R_f² δ_ab/(n+1) gives g² M₄² R_f² = n+1 (n = 3: 4).
- **Masses (n = 3).** Scalars l(l+2)/R_f². Transverse vectors (l+1)² − 4 = 0, 5, 12, 21 with degeneracies 6, 16, 30, 48.
- **No native factor removal.** On a round S³ both SU(2) factors are massless with equal coupling. Berger squashing breaks the isometry to su(2)⊕u(1), but the squashing modulus is not native.
- **Consistent truncation.** Not established (B55-12).

## §3 Harmonics (T1318)

- **Scalar degeneracies.** C(n+l,n) − C(n+l−2,n), checked with our own harmonic-polynomial kernels; on S³ this is (l+1)².
- **l = 1 on S³.** The (1/2,1/2) bidoublet with m² = +3/R_f² for a minimally coupled scalar: no tachyon.
- **Transverse vectors (S³).** (l+1)² − 4 with degeneracy 2l(l+2).
- **Massless modes on a round fibre.** The radion and the vectors of both SU(2) factors.
- **Tensor harmonics.** Not computed (OPEN).

## §4 Dirac on S³ (T1319)

- **Spectrum.** ±(k + 3/2)/R, each with multiplicity (k+1)(k+2). Derived from explicit σ·J blocks on Peter–Weyl components (exact; sympy control).
- **Symmetry and zero modes.** η = 0 and there are no zero modes.
- **Bounds.** Lichnerowicz gives ∇*∇ ≥ 3/(4R²). The Friedrich bound λ² ≥ 9/(4R²) is attained by Killing spinors (R = 2: 9/16).
- **Chirality.** S³ is odd-dimensional, so it has no chirality index.

## §5 Hopf reduction, bundles and indices (T1313, T1320, T1321)

- **Hopf geometry.** S³(R) → S²(R/2) is a principal U(1) bundle with |ξ|² = R², K_B = 4/R², |F|² = 4/R⁴ and c₁ = 1 (R = 3/2: 16/9 and 64/81).
- **Equatorial slices.** These are totally geodesic but are not KK reductions.
- **Line bundles.** On S² they are classified by c₁ ∈ Z, and the twisted Dirac operator with monopole m has |m| zero modes. On S³ they are trivial; on S²×S¹ and T², H² = Z; on L(p,1) there are flat Z_p bundles.
- **Generations.** The native Hopf flux gives |index| = 1 (extends S54 B54-6). Three requires p = 3 (L(3,1) or a degree-3 bundle), which is supplied. For external S³ (model A) the base index is not a 4D family count.

## §6 Higgs on the curved product (T1327) — NO_GO (scoped)

- **Product operator.** D² = D_M²⊗1 + 1⊗D_F², with D_F² = ρ·1 on the 4-dim self-adjoint fluctuation space (Session 54 fixture, face 5, α = 3/4, dim F_sa = 4).
- **Curvature shift.** a₄ is linear in Scal (Scal/12 per mode). The stationary point moves to ρ* = f₂/f₀ − 1/(2R²), with critical R² = f₀/(2f₂).
- **Degeneracy remains.** V still depends only on ρ, so the vacuum set stays degenerate.
- **Candidate scalars.** Neither breaks a symmetry:
  - the normal deformation: a gauge singlet with an l = 0 shrinking mode;
  - the l = 1 bidoublet: m² > 0.

## §7 Radion (T1312, T1328) — CONDITIONAL

- **No flux.** V' = −a < 0 everywhere: no stationary point for any Λ.
- **With flux.** x*^(n−1) = a/(nb) and V'' = n(n−1)b x*^(n−2) > 0. This is the unique, global minimum along the radion. It is AdS for Λ ≤ 0, and dS iff Λ^(n−1) > (a(n−1)/n)^(n−1)·a/(nb).
- **Not established.** Shape-mode stability and Q are not derived (B55-12, B55-14).
- **External-curvature Casimir.** The conformal-scalar Casimir energy on R×S³ is 1/(240 R_c) (ζ(−3) = 1/120; CONDITIONAL on zeta regularisation).
