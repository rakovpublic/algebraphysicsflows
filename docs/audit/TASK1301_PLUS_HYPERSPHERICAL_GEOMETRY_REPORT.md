# T1301+ Hyperspherical geometry report (Session 55)

**SM: NOT_DERIVED. Gates: 0/36. P1–P6: OPEN. CI: CI_NOT_RUN.**

## §1 Baseline (T1301)

Remote ccdr-derivation-audit HEAD 10e1b9b373389b871c68fb5e1fa9a8a3fc0ccd67 (tree 47cf05f8b0e2b5374bffd2f46c0e2239498d0c19, parent b891e98d4b3adde7bed895475b97310886e87174; author/committer placeholder "Your Name <you@example.com>", message "upd", 2026-12-14 10:36:07 +0200, unsigned). Its tree is identical to the tree of the Session54 local commit 43e17a3 (author Academia Co-scientist), including the unchanged root file pax_global_header; only the commit metadata differ. The Session54 statement "committed locally / not pushed" is therefore stale as current provenance (historical text kept; no history rewritten). The Session54 tested working tree 95549eb1dc00 is not an object of this repository; by the Session54 source manifest (files_changed_after_test_run) it differs from 43e17a3 only in result records filled after the runs, so the Session54 test results are tied to 10e1b9b by that manifest, not by a re-hash. GitHub for 10e1b9b: 0 statuses, 0 check runs, no .github/workflows: CI_NOT_RUN.

Before this session the framework had no hypersurface, embedding, extrinsic-curvature or sphere-harmonic code: only flat torus fibres (`FibreDiracSpectrum`, `CompactificationHierarchy`),
the flat RVM (`RunningVacuumDynamics`) and combinatorial CDT/CST/CFS curvature.

## §2 Formal HSP specification (T1302) — CONDITIONAL (postulate)

- **Postulate.** Physical space is a closed Riemannian 3-manifold (Σ, h) isometric to S³(R_c).
- **Distances, volume, topology.** Distances are d_h. The volume element is √h d³x, with total volume 2π²R_c³. Σ ≅ S³.
- **Embedding (auxiliary).** X: Σ → R⁴ with |X| = R_c and n = X/R_c. Then K_ij = h_ij/R_c and H = 3/R_c, with the sign fixed by the choice of n.
- **Where fields live.** Fields are sections of bundles over Σ. The ball B⁴ carries no fields.
- **Rigidity (Beez–Killing).** For D ≥ 3 the Gauss equation R_ijkl = K_ik K_jl − K_il K_jk with rank K ≥ 3 fixes K up to sign. The extrinsic geometry therefore adds exactly one Z₂ datum, the normal sign.
- **Time.** R_c(t) = a(t) (§4). The flat limit is ε = L²/R_c² → 0.
- **Free parameters.** D, R_c and any R_f are symbolic. HSP is not derived from CDT, CST or CFS.

## §3 Models A/B/C (T1303)

| Model | Content | Extra assumption | Result |
|---|---|---|---|
| A | spacetime R×S³(a(t)) (closed FLRW) | none beyond GR + matter | Friedmann k = +1 recomputed; embeds in R^{1,4} as (T(t), a(t)ω), Ṫ = √(1+ȧ²) (exact) |
| B | Σ = boundary of a 4D region; world-volume in R^{1,4} | Nambu–Goto (or other) world-volume action | pure tension: H² + 1/a² = R_m⁶/a⁸ (w_eff = 5/3), always recollapses |
| C | internal S^n fibre over M⁴ | internal fibre (KK) | so(n+1) gauge fields, spectra, flux radion (see KK report) |

Model A needs no new input and is the default reading of HSP. Models B and C each add an assumption that CCDR does not supply.

## §4 Time-dependent HSP (T1309)

G_tt = 3(ȧ²+1)/a² and G_ij = −(2ä/a + ȧ²/a² + 1/a²) g_ij, with G_ti = 0; the Bianchi identity reproduces continuity. The Lorentzian Hamiltonian constraint is 3R + K² − K_ijK^ij = 2G_tt
(at a₀ = 2, a₁ = 1/3: G_tt = 5/6, constraint 5/3). The Euclidean Gauss constraint has the opposite sign of the K terms. Comoving observers are geodesic (Γ^i_tt = 0).
The Einstein static universe is unstable with rate² = 1/a₀².

## §5 Candidate actions (T1310) — native action OPEN (B55-11)

1. **4D Einstein–Hilbert.** Minisuperspace L = 2π²·6(−aȧ² + a) + d/dt(·). The conformal-mode kinetic term is negative.
2. **Euclidean area/tension of Σ ⊂ R⁴.** The first variation is −∫Hφ. The Jacobi spectrum is (l(l+D−1) − D)/R²: l = 0 is negative, l = 1 is zero and l ≥ 2 is positive. The round sphere is stable only under a volume constraint.
3. **Lorentzian Nambu–Goto.** The brane recollapses (model B).

The CCDR trigger χ → 1 is not a variational principle on Σ, and the RVM is a 4D effective ρ_Λ(H). Neither fixes an embedding action or its coefficients.

## §6 RVM on the closed hypersurface (T1311) — CONDITIONAL on the RVM form

| Variant | Vacuum density | Background H² = C a^(−p) + A a^(−2) + B, with p = 3(1+w)(1−ν) and B = c₀/(1−ν) | Effect on curvature |
|---|---|---|---|
| A | ρ_Λ = 3(c₀ + νH²) | A = −k(1+3w)/(3(1+w)(1−ν) − 2); dust −k/(1−3ν), radiation −k/(1−2ν) | curvature renormalised; matter acquires an a^(−2) exchange component (1−ν)A + k |
| B | ρ_Λ = 3(c₀ + ν(H² + k/a²)) | A = −k | no renormalisation |

At k = 0 both variants reduce to the `RunningVacuumDynamics` law. A purely geometric curvature term never exchanges energy (Bianchi identity of G). Entropy release and dimension-dependent coefficients are not derived.

## §7 Radius dynamics (T1312) — CONDITIONAL

The external radius R_c = a(t) obeys the Friedmann and Raychaudhuri equations, and static solutions are unstable. The internal radius R_f (model C) has
V(x) = Λ − a x + b xⁿ with x = R_f⁻², a = n(n−1)M^(n+2)/2 and b ∝ Q². For b = 0 there is no stationary point. For b > 0 the stationary point is the global minimum along the radion
(n = 2, a = 1, b = 1/8, Λ = 1: x* = 4, V'' = 1/4, V* = −1). No equation links R_c and R_f, so the two radii are independent.

## §8 HSP + CCDR integration (T1329)

- **Scale and N.** R_c is a free scale. N = 2π²R_c³/ℓ³ would need a supplied ℓ, so B54-7 is retained.
- **Shape modes.** The weak-deformation modes (l ≥ 2) are geometric shape modes, not CCDR fields.
- **Hopf step.** The Hopf reduction S³ → S² is a genuine one-dimensional principal U(1) step with no radion gradient (|ξ| = R) and KK flux c₁ = 1. Identifying it with the CCDR step is not derived.
- **Falsifiable consequence (CONDITIONAL, variant A).** Ω_k from the a^(−2) term of H(z), divided by Ω_k from distances, equals 1/(1−3ν) for dust. With the OP11 prior ν = 0.00508 this is ≈ 1.0155 (NUMERICAL comparison only).
- **Closed-geometry tests (standard).** Volume deficit V(r)/V_flat = 1 − r²/(5R_c²); Laplacian and Dirac gaps 3/R_c² and 3/(2R_c).
