# PR-IDX-1 — index conventions and standards

Operation: `CCDRFinitePath.finite-index-81`, `CCDRFinitePath.lattice-index-81`, `CCDRFinitePath.family-index-81`; tasks: T4896, T4901, T4902, T4903, T4904, T4905, T4919, T4920, T4927.

Session 81 pre-registration (disclosure as in PR-CA-1).
* Spin Dirac (closed spin): `ind = ∫ Â ch(E)`; Spinᶜ: `∫ e^{c₁(L)/2} Â ch(E)`; Dolbeault on complex manifolds: `ind ∂̄_E = χ(X, E) = ∫ Td ch(E)`; APS for boundaries (closed formula not used). CP¹ is not spin: only the Spinᶜ/Dolbeault convention is used there.
* Finite graded case: index of an odd **self-adjoint** `D = [[0, D⁺†],[D⁺, 0]]` equals `dim H⁺ − dim H⁻`; anticommutation without self-adjointness is not sufficient (explicit counterexample required).
* Lattice: Wilson `D_W = Σ_μ [γ_μ (∇_μ + ∇*_μ)/2 − ∇*_μ ∇_μ / 2]`, `H_W(m) = γ₃ (D_W − m)` on an L×L torus (2D, γ₁ = σ₁, γ₂ = σ₂, γ₃ = σ₃), overlap index `Tr[Γ(1 − D_ov/2)] = −½ Tr sign H_W(1)`. Computed by **exact Hermitian inertia over Q(i)** (Sylvester; congruence LDL), with exact nullity 0 certifying invertibility. Links are exact unit Gaussian rationals; the topological charge is an integer determined from exact plaquette products and a floating sum with an explicit error bound.
* Spectral flow: `½[sig H_W(m₀) − sig H_W(m₁)]` with exact inertia at both endpoints.
* Exact vs numerical: exact inertia → PROVEN_COMPUTER_ASSISTED on the declared finite configurations; floating eigenvalues → NUMERICAL. The flat-torus Wilson/continuum theorem (Aoki et al., LMP 116, 57, 2026) is cited only for the flat torus.
* CCDR complexes: an index is claimed only after Hilbert spaces, grading, connection, operator, locality and gap are defined from native data.
