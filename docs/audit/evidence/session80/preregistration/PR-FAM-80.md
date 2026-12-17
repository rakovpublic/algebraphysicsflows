# PR-FAM-80 — family schema, multiplicity and mass bilinears (AD-24, AD-25)

Operation: `CCDRFinitePath.family-schema-80`, `CCDRFinitePath.mass-bilinear-80`; tasks: T4669, T4706, T4707, T4708, T4709, T4710, T4711, T4712, T4713, T4731, T4732, T4733, T4734, T4735, T4736, T4737, T4738, T4739, T4744, T4745, T4746, T4747, T4752, T4753, T4754, T4755.

Session 80 pre-registration (S80-PREREG; disclosure as in PR-SELP-1).

## Typed concepts (distinct nodes; no string aliases)
* `X-TENSOR({F_λ})` (sector-wise, AD-24): fermionic carrier ⊕_λ S_L ⊗ W_λ ⊗ F_λ over the g''-sectors W_λ of W, F_λ independent finite-dimensional complex spaces, d_λ = dim F_λ ≥ 0.
* `X-TENSOR(F)` (uniform full-W): the special case S_L ⊗ W ⊗ F, i.e. F_λ = F for all λ **together with** a chosen identification (alignment) of the F_λ.
* `MULT-F(m)`: the charged multiplicities equal m. `MULT-F(3)`: m = 3. `X16`: Session 79 three-family input.
* Four separate claims: existence of non-zero F; dim F; cross-sector alignment; interpretation as observed families.

## Tests fixed in advance
1. Sector decomposition of W under g'' (exact joint eigenspaces of the su3 and su2 Casimirs and Y), irreducibility of each sector (commutant dimension 1) and pairwise inequivalence (dim Hom_{so(1,3) ⊕ g''}(S_L ⊗ W_λ, S_L ⊗ W_μ) = δ_λμ).
2. Commutant: dim End(⊕ S_L ⊗ W_λ ⊗ F_λ) = Σ_λ,μ d_λ d_μ h_λμ with h from test 1; brute-force check on S_L ⊗ W (all d_λ = 1).
3. Sector-wise anomaly lattice: rational kernel of the anomaly matrix (gravitational Y, Y^3, su3^2 Y, su2^2 Y, su3^3) in the variables d_λ, plus the SU(2) Witten parity; all coefficients computed from the g'' matrices, never typed.
4. MULT-F(m): which m and which (d_λ) satisfy test 3; whether any native operation (PR-NATSRC-1 grammar) constrains m.
5. X16 vs MULT-F(3): equivalence only under X-TENSOR(F) with alignment; otherwise the exact difference is reported.
6. Mass bilinears: dim Hom_{g''}(W_λ ⊗ W_μ, C) for all λ, μ; Lorentz factor (1/2,0) ⊗ (1/2,0) ⊃ (0,0) antisymmetric; resulting space of fermionic mass matrices, its rank bound and the radical.

## Competing outcomes
* FAM-a: anomaly freedom forces all d_λ equal / FAM-b: it forces a proper sub-alignment (some d_λ free) / FAM-c: no alignment.
* MASS-a: only a sterile-singlet Majorana channel / MASS-b: additional Dirac / vector-like pairings.
