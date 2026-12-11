# T925.D+ — mathematical results (Session 40 audit of the Session 39 increment)

Input: branch `ccdr-derivation-audit` at `b6b8de20e3e94efae9372503341a74a771e10243` (tree `dc651e6d…`, parent `604cee1b…`).
Session 39's source increment is committed in `b6b8de2`; this session audits and corrects it and adds new results.
Status words follow the repository vocabulary. **SM NOT_DERIVED; P1–P6 OPEN; physical gates 0/36.**

Notation. `S36Carrier(eps,s)`: the literal T911 carrier `M = E ⊗_R E` (each `E ≅ R^8`, the soldered octonion slot);
slot 1 carries the weak half `d_a` and the opposite half `dbar_a`; slot 2 carries `su(3)_n = Der(O)_n`; the complex
structure is `I = 1 ⊗ s L_n`; the inherited grading is `Γ = α ⊗ 1`. `B1`, `B2` are the generated real algebras,
`'` is the commutant in `End_R`.

---

## 1. T925.D — literal-carrier commutant and native grading

### Theorem 1 (literal carrier; PROVEN_EXACT_FINITE, all four `(eps,s)`)

(a) `dim B1' = 3`, `B1'` is commutative and consists of symmetric matrices; `B1' = span{P_R, P_L, P_V}`
(ranks 1, 3, 4; `P_V = C_w/3`, `P_L` the `C_b=8` part of `ker C_w`, `P_R` the rest).

(b) `dim B2' = 6` (symmetric part 4), `dim (B2' ∩ L_n') = 4`, and
`B2' ∩ L_n' = span{P_s, P_k, L_n P_s, L_n P_k}` (commutative; symmetric part `span{P_s,P_k}`, skew part `span{L_nP_s, L_nP_k}`).

(c) The I-linear commutant of the represented algebra on `M` is `B1' ⊗ (B2' ∩ L_n')` (dimension 12, commutative).
Its self-adjoint part is `span{P_i ⊗ P_j}` (dimension 6). Hence every self-adjoint I-linear involution commuting
with the represented algebra is `Σ ε_ij P_i⊗P_j`, `ε_ij = ±1` — exactly 64 elements, all central
(the `P`'s are polynomials in the Casimirs, which lie in `B1`, `B2`).

*Proof.* For finite-dimensional algebras over any field, `(X⊗1)' = X'⊗End W`, `(1⊗Y)' = End V⊗Y'` and
`(X'⊗End W) ∩ (End V⊗Y') = X'⊗Y'`; adding `I = 1⊗sL_n` replaces `Y'` by `Y' ∩ L_n'`. (a), (b) are exact nullspace
computations on the 8-dimensional slots. Since `B1'` consists of commuting symmetric idempotent combinations,
`X = Σ_i P_i ⊗ c_i` is self-adjoint iff every `c_i` is symmetric, i.e. `c_i ∈ span{P_s,P_k}`. Commutativity gives
`X² = Σ P_i⊗P_j ε_ij²`, so `X² = 1` iff `ε_ij = ±1`. ∎

Combined with the Session 38 theorem (`[[D,Γ],−Γ] = −4D` for odd `D` with central `Γ` under KO-6 and first order),
**every admissible grading on the literal carrier kills every odd Dirac operator**: NO_GO_SCOPED (literal T911 carrier).

**Session 39 defect corrected.** Session 39 required `skew dim(B2'∩L_n') = 0` for its "central only" flag. That
skew dimension is 2 (`L_nP_s`, `L_nP_k`) and is irrelevant to self-adjoint elements; the flag was therefore 0 and
`Task925DPlusSession39Test.iLinearCommutantInvolutionsAreCentral` **failed on the exact HEAD**. The flag is now
`match1 ∧ skew(B1')=0 ∧ match2`.

### The real-linear plane reflection

`ρ = diag(1,1,1,1,−1,1,1,1)` on slot 2 is a symmetric involution commuting with `B2`, outside `span{P_s,P_k}`.
It is **not** an endomorphism of the I-polarised complex carrier: `[ρ, L_n] ≠ 0`; precisely
`ρ L_n P_s = −L_n ρ P_s` (conjugate-linear on the 2-dimensional singlet line `C·1 ⊕ C·n`, where it is complex
conjugation `n ↦ −n`) while `ρ L_n P_k = L_n ρ P_k` (complex-linear on the colour triplet). So `ρ` is neither
C-linear nor C-antilinear; on `M` the same holds for `1⊗ρ` relative to `I`. A grading on a complex Hilbert
carrier must be a C-linear unitary involution; `ρ` is excluded by the exact commutator, not by convention.

### Theorem 2 (beyond the literal carrier; PROVEN, abstract)

Let `π` be a finite-dimensional *-representation on a complex Hilbert space `H` and let `Γ` be a grading commuting
with `π(A)`. (i) If `π(A)'` is commutative (multiplicity-free carrier), then `π(A)' ⊂ π(A)''`, so `Γ` is central
and, under KO-6 + first order, every odd `D` vanishes. (ii) If `Γ` is required to be natural, i.e. invariant under
the unitary group of `π(A)' ∩ J'` (the automorphisms of the carrier fixing all native data), then `Γ` commutes with
that C*-algebra and again `Γ ∈ Z(π(A)'')` whenever `π(A)'∩J'` generates `π(A)'`.
**Minimal extra axiom.** A nonzero D needs (1) a multiplicity space of dimension ≥ 2 and (2) a symmetry-breaking
datum on it (a chosen noncentral self-adjoint involution in the commutant). On every native datum checked
(soldered product, fold `n`, metric, orientation, derivation halves, `L_n`) no such datum exists: their joint
commutant on `M` is the commutative algebra of Theorem 1. A native enlargement would have to produce a
multiplicity space together with a distinguished splitting; none is available from the declared data
(OPEN as an existence question for richer native data, NO_GO_SCOPED for the declared data).

---

## 2. T925.D — the unordered double (complete solution)

Carrier (SUPPLIED): `H = M_n(C) ⊕ M_n(C)` (two copies of the regular bimodule of one matrix factor), real dimension
`4n²`, coordinates `(Re copy0, Re copy1, Im copy0, Im copy1)`, `I = [[0,−1],[1,0]]`. Grading (SUPPLIED): the copy
swap `S`. Real structure: `J(x,y) = (−y*, x*)`. Action: left multiplication on both copies.

**Real structure audit (all exact).** `J² = −1`, `JS = −SJ`, `JI = −IJ` (antilinear), `JᵀJ = 1` (orthogonal, hence
antiunitary for `h(x,y) = g(x,y) + i g(x,Iy)`), and `J π(b*) J⁻¹ = R_b` (right multiplication by `b` on both
copies) for every matrix unit `b ∈ {E_ij, iE_ij}`; order zero `[L_a, R_b] = 0` holds.

**The Session 39 flaw.** Session 39 solved self-adjointness + S-oddness + `JD=DJ` inside the blockwise `L_A+R_B`
normal form only, returned that kernel's dimension, and checked first order on a single witness.

**Session 40 system.** Unknowns: all complex-linear operators (`8q²` real parameters, `q = n²`; 128 for `n = 2`).
Stage 1 imposes the three linear KO conditions; stage 2 imposes **every** first-order equation
`[[D,a],J b* J⁻¹] = 0` for all `a, b` in the 2n² real generators `{E_ij, iE_ij}` (`(2n²)²·(4n²)²` scalar rows: 64 for
`n=1`, 16 384 for `n=2`) on the stage-1 kernel — i.e. the exact intersection.

### Theorem 3 (PROVEN_EXACT_FINITE for the supplied carrier and grading)

| n | complex-linear params | after KO-linear conditions | first-order complex-linear space | FINAL |
|---|---|---|---|---|
| 1 | 8 | 0 | 8 | **0** |
| 2 | 128 | 12 | 56 | **6** |

(a) The first-order complex-linear operators are exactly the blockwise normal form
`{[[L_{A00}+R_{B00}, L_{A01}+R_{B01}],[L_{A10}+R_{B10}, L_{A11}+R_{B11}]]}`; with `A` traceless (the scalar overlap
`L_1 = R_1` is removed once per block) the normal-form basis is linearly independent of real dimension
`4·2·(2n²−1)` = 8 (n=1), 56 (n=2) and spans the full first-order space (checked: span rank equals the first-order
nullity). So the Session 39 normal-form ansatz was complete, but this had not been proved.

(b) The final space is `{D_{H,K} = [[ad H, ad K],[−ad K, −ad H]] : H Hermitian traceless, K anti-Hermitian traceless}`,
of real dimension `2(n²−1)`. For `n = 1` every `ad` vanishes, so `D = 0`.

(c) All six returned basis vectors and a rational combination satisfy complex linearity, self-adjointness,
oddness, `JD = DJ`, order zero and all 16 384 first-order rows. First order is linear in `D`, so the basis check
covers the whole space.

(d) **Naturality.** The J-compatible commutant symmetry of the action is `Sp(1) = {[[a,−c̄],[c,ā]]}` acting on the
copy index. `U = [[1,−1],[1,1]]` conjugates `S` to `diag(−1,1)` (the Session 38 copy-diagonal grading) and
`V = diag(i,−i)` conjugates `S` to `−S`. So the admissible copy gradings form one orbit (a 2-sphere) and no point
of it is natural: the swap grading is SUPPLIED. The Dirac spaces for different points are conjugate.

**Independent control.** `tools/test_task925d_plus_session40_independent.py` rebuilds `I, S, J`, the actions and the
whole simultaneous system with integer `(Re, Im)` arrays (no Java), obtains 0/0 (n=1) and 12/6 (n=2), and
verifies that the six closed-form `D_{H,K}` satisfy every equation and are independent.

**Supplied data, stated explicitly:** the second copy, the copy-swap grading, the identification of the algebra
with one matrix factor, and `J`. None is derived from CDT data; the result does not solve native T925.D.

---

## 3. T926 — GF3 tensors

**Terminology corrected.** The Session 39 operation works on `Sym²(R³)` (6 symmetric 3×3 matrices = rank-two
symmetric tensors), not on symmetric rank-three tensors.

### Theorem 4 (PROVEN_EXACT_FINITE)
Invariant dimensions of `Sym^k(R³)`:

| k | dim | so(3) | T (12) | Td (24) | Th (24) | O (24) | Oh (48) |
|---|---|---|---|---|---|---|---|
| 1 | 3 | 0 | 0 | 0 | 0 | 0 | 0 |
| 2 | 6 | 1 | 1 | 1 | 1 | 1 | 1 |
| 3 | 10 | 0 | 1 (`xyz`) | 1 | 0 | 0 | 0 |
| 4 | 15 | 1 | 2 | 2 | 2 | 2 | 2 |

(Java: generator kernels; Python: Molien averages `|G|⁻¹ Σ_g [t^k] det(1−tg)⁻¹` and an so(3) Casimir kernel.)
All five groups act irreducibly on `R³` (commutant = scalars; no fixed vector). An axis constructed naturally from
G-invariant data is a G-invariant line; irreducibility forbids it. **No invariant tensor of any rank selects an
axis, a projective axis or a frame.** `xyz` is a T/Td-invariant pseudo-scalar that the octahedral quarter turn and
`−1` negate: it distinguishes handedness only for the tetrahedral classes and selects no direction.
Degree 4: the only extra cubic invariant is `x⁴+y⁴+z⁴` (stabiliser all of O, 24, and Oh, 48).

**Supplied anisotropic tensors.** `diag(1,2,3)`: `Stab_O` = Klein four-group of half turns (order 4), `Stab_Oh`
order 8; it fixes the three coordinate lines but reverses each of them. It selects an *eigenvalue-ordered triple of
unoriented lines*; a single axis needs an additional eigenvalue convention; orientation is never selected.
`diag(1,1,2)`: `Stab_O = D_4` (order 8), selects the projective z-axis only (z is reversed inside the stabiliser).
These tensors are SUPPLIED; restricting to them restricts to an asymmetric category the physical construction has not
been shown entitled to. Status: NO_GO_SCOPED for cubic-invariant selectors; native anisotropy OPEN.

---

## 4. T927 — Abelian descent, cubic traces, Casimirs

**Algebra.** Generators `c (gh 1, form 0)`, `A (0,1)`, `F (0,2)`, `dc (1,1)`; total parity odd/odd/even/even;
quotient of the free graded-commutative algebra by `(F⁴, dc²)` (and `c² = A² = 0` by oddness) — 32 normally
ordered monomials. `d c = dc, d A = F, d F = d dc = 0`; `s c = 0, s A = −dc, s F = s dc = 0`.
The ideal `(F⁴, dc²)` is stable under both antiderivations (they never lower F- or dc-degree). Exhaustively on all
32 monomials (Java `s40AbelianAudit`; Python with an independent Koszul-sorting word algebra): associativity, graded
commutativity, graded Leibniz for `d` and `s`, `d² = s² = sd+ds = 0`, and the bidegrees (`d`: form +1, `s`: ghost +1).
Descent: `d(AF²) = F³`, `s(AF²) + d(cF²) = 0`, `s(cF²) = 0`, `d F³ = 0`.
**Scope:** a formal bounded Abelian identity; not `H^{1,4}(s|d)`, not non-Abelian, not a determinant line, not a
global anomaly (PROVEN_EXACT_FINITE for the formal algebra; local BV cohomology OPEN).

### Theorem 5 (cubic traces; PROVEN_EXACT_FINITE)
(a) Every colour and weak generator is real skew, so `tr_R({X_a,X_b}X_c) = tr(sym·skew) = 0` identically.
Session 39's "colour d-tensor nonzero" flag (value 0, failing assertion) was wrong in its claim, not just its sign:
the column now reports "vanishes" (= 1).
(b) The anomaly-relevant tensor is the complex trace on the I-polarised carrier with Hermitian `T_a = I X_a`:
`d_abc = tr_C(T_a{T_b,T_c}) = −½ tr_R(I X_a{X_b,X_c})` (the real part vanishes by (a)). On the colour slot
`κ = d_abc d_def B^{ad}B^{be}B^{cf} = 10/3` with `B_ab = −tr_R(X_aX_b)`; `d ≠ 0`, it is odd in `s`
(conjugate representation), on `M` it equals 8× the slot value, its Γ-weighted trace vanishes (`tr α = 0`:
the two Γ-sectors cancel), and the weak complex cubic trace vanishes (`tr L_n = 0`).
This is the cubic Casimir of the colour triplet in the stated normalisation, **not** a statement of anomaly
cancellation for any physical field content.

### Casimir block values (independently recomputed from generator matrices)
Blocks `(R,L,V)⊗(s,k)`: colour `(0,0,0,4/3,4/3,4/3)`, weak `(0,0,3,0,0,3)`. Minimisers: colour = the three singlet
blocks; weak = `{R⊗s, L⊗s, R⊗k, L⊗k}`; colour+weak = `{R⊗s, L⊗s}` — **a tie; no unique selector**. Ties are not
broken by index order.

---

## 5. T928 — Dixon `J_q = Θ L_q` on the left regular module

Actual `RationalDixonZ2` product (Java) / own crossed product (Python), 128 real dimensions.
Verified: `Θ` antilinear, multiplicative on all 128² basis products, `Θ² = 1`, `αΘ = Θα`; fold projector
`P_s = (1 + s L_{i⊗n})/2` idempotent, `tr P_s = 64`, `α P_s α = P_{−s}`; `Θ` commutes with `L_q` for nucleus `q`.

### Theorem 6 (NO_GO_SCOPED)
For `q ∈ {i, j, k}` (quaternion nucleus units): `J_q² = −1`; `J_q L_i = −L_i J_q`; `J_q` and `L_i` are signed
permutations, hence orthogonal, so `J_q` is antiunitary for `h = g + i g(·, L_i ·)`; `[J_q, P_s] = 0`.
`Γ_r = L_i R_r` (`r` a nucleus unit) is a grading: `Γ_r² = 1`, symmetric, `tr Γ_r = 0`, commutes with every `L_b`
and with `P_s`, and `J_q Γ_r = −Γ_r J_q` for all nine `(q,r)` (KO-6 sign).
**But** `J_q L_b J_q⁻¹ = L_{qΘ(b)q⁻¹}` for all 128 basis `b` (nucleus associativity + Θ multiplicative): the would-be
opposite action is again a *left* multiplication, and order zero fails on 8 064 of 16 384 basis pairs (already on
nucleus units, e.g. `[L_j, J_i L_k J_i⁻¹] ≠ 0`). Therefore `(left regular W-module, J_q, Γ_r)` is not a real
spectral triple for any `D`. The three `J_q` are mutually equivalent: `L_{1±r} J_q = J_{q'} L_{1±r}` for suitable
units (all six ordered pairs). Other modules (bimodule/enveloping constructions, the nuclear module of Session 38)
and real structures remain OPEN; no DA/O index is transferred.

---

## 6. T930/T931 — Spin covering

The Session 39 "spin lift S with S² = J" is a matrix square root, not a Spin lift. Correct model:
`Spin(3) = unit quaternions`, `p(q)v = q v q⁻¹`; a lift of `g` is any `q` with `p(q) = g` (exactly `±q`).
`p(1+k) = R_z(π/2)`, `(1+k)² = 2k` (the lift of `R_z(π)` is `k` up to scale).
Plaquettes (normalised lifted products; SO holonomy 1 in each case): four quarter-turn edges lifted by `1+k`:
**−1**; one edge lift flipped: **+1**; half turns about x, y, z composed as `k j i`: **+1** (as `i j k` order: −1).
The central sign depends on the edge-lift choices (a spin structure) and the loop presentation; with no native
edge transport these are SUPPLIED comparison models (Python control: SU(2) matrices and the adjoint covering).
CP²: `I_ε = −(χ+εσ)/2 = (−2, −1)`; orientation reversal **exchanges** the sectors, `I_ε(−or) = I_{−ε}(or)`.

---

## 7. T929 — Whitney two-simplex assembly

Local normalized Whitney mass re-audited: degree 0 gives `(1+δ_ij)/30`, **independent of the metric** (Session 39's
assembly output is the same for every positive Gram; the Gram only enters through validation).
Orientation: `[0,1,2,3,4]` and `[0,1,2,3,5]` induce the **same** orientation on the shared face (`∂` coefficient +1
each), so the Session 39 orderings are not an oriented gluing; Session 40 uses `+σ₁, −σ₂` (`∂` cancels on τ).

New operation `whitney-two-simplex-assembly`: input `[G₁; G₂]` (8×4) and `[k, w₁, w₂]`; requires the shared-face
metric (upper-left 3×3 blocks) to agree; `M = w₁E₁ᵀN(G₁)E₁ + w₂E₂ᵀN(G₂)E₂` on the 6/14/16/9/2 global k-faces.
**Theorem 7.** `M` is symmetric positive definite for all positive weights (each local mass is PD on its faces and the
two face sets cover all faces), verified by leading minors for k = 0..4 and nonuniform metrics/weights in Java and
Python; with `G₂ = diag(1,1,1,4)`, `w = (1/24, 1/12)` the weights are the Euclidean volumes (`576 w² = det G`).
Status: PROVEN_EXACT_FINITE comparison model; not a native CDT metric, no continuum claim.

---

## 8. New task identifiers

| ID | Problem | Owner | Status |
|---|---|---|---|
| T935 | Native multiplicity space with distinguished splitting (escape from Theorem 2) | `FiniteAlgebraFieldAction.s36Carrier`, `nativeNoncentralGradingCertificate` | OPEN |
| T936 | Unordered double for `A_F`-sized multi-factor algebras; moduli of `D_{H,K}` modulo Sp(1) | `FiniteDiracSpectralAction.unorderedDoubleSwapDirac` | OPEN |
| T937 | Local BRST cohomology `H^{1,4}(s|d)` for a declared non-Abelian algebra via `JetBicomplex`/`PolynomialBV` | `mathematics.structures` BV owners | OPEN |
| T938 | Dixon real structure satisfying order zero (bimodule/enveloping module) | `FiniteAlgebraFieldAction.dixonJqKo6AuditCertificate` | OPEN |
| T939 | Native simplicial spin connection (edge transports) for plaquette signs | `spinCoveringPlaquetteCertificate` | OPEN |
| T940 | Native CDT simplex metrics feeding `whitneyTwoSimplexAssembly`; refinement | `SimplicialCochain` + CDT/Regge owners | OPEN |
