# Session 45 (T1022–T1030) — mathematical results and proofs

Input `bb3d3f5213430403f544ec534bd0ce70140e0753` (remote `ccdr-derivation-audit` HEAD = Session 44 source, tree `dcf6cbc…`).
Every number below is produced by a registered `CCDRFinitePath.*` operation through a typed `DAOModuleFlow` flow and
asserted in `Task1022PlusSession45Test`; the independent controls are in `tools/task1022_plus_controls.py`.
Nothing here is a physical identification. **SM: NOT_DERIVED, 0/36 gates.**

Conventions. Dixon `T = C ⊗ H ⊗ O` (64), Java index `16q + 2o + c`; `J = L_i`; polarisation `Γ_u = −J R_{q_u}`
(T970), `P_u = (1 − R_{i q_u})/2` (T997), `W = L_H P_+` (chiral weak), colour = `stab(e_u) ⊂ Der(O)`.
Two-Tier `TT` (128) with `Φ = 1 ⊕ α`. CDT slab `S³ × I` built by the staircase rule (`CDTSimplicialSlab.cdt`).

Source gap. The verbatim statements of original Tasks 8 and 9 and of CFS items A–F are not in the repository or the
session inputs. The working definitions used (recorded in `TASK1022_PLUS_SOURCE_AUDIT.md`) are: Task 8 = the
self-adjoint fibre / positivity cone of the native commutant; Task 9 = the CFS functional on polarisations;
CFS-A constrained minimisation on the polarisation fibre (P3); CFS-B second-order stability; CFS-C vacuum selection;
CFS-D coupling of the minimiser to the gauge/chirality/charge module; CFS-E the Two-Tier (P6) polarisation variety and
action; CFS-F continuum/regularisation control.

---

## 1. T1022 (Task 8 = T983): the self-adjoint fibre is a Lorentz cone — `dixon-self-adjoint-fibre`

**Theorem 1.1.** `Comm(L_T)` (dim 8) has symmetric part `Sym = span{1, R_{iq_1}, R_{iq_2}, R_{iq_3}}` (dim 4) and
skew part `span{J, R_{q_1}, R_{q_2}, R_{q_3}}`; `R_{iq_a}R_{iq_b} + R_{iq_b}R_{iq_a} = 2δ_ab`, so `Sym` is the rank-2
spin-factor Jordan algebra `JSpin_3`. For `F = a_0 + x·R_{iq}`:
`F² − 2a_0F + (a_0² − |x|²) = 0`; spec `F = {a_0 ± |x|}` each of multiplicity 32; `F > 0 ⇔ a_0 > 0, a_0² > |x|²`
(the forward Lorentz cone); on the boundary `a_0 = |x|`, `F = 2a_0 P_u`, `u = −x/a_0` — exactly the T997 polarisation
projectors (rank 32). The induced fibre over `S_+` is a ray (self-adjoint part of `Comm(L|S_+)` = scalars).
`F ∈ Env_L` iff `x = 0`; the fibre is `Sp(1)_R`-stable; order zero with `Env_L` holds for every `F`.

*Proof.* Clifford relations of `R_{iq}` (checked exactly) give the quadratic; the eigenvalues follow; the inertia is
verified independently by exact 64×64 congruence (Sylvester criterion and inertia agree on every tested point,
including boundary rank 32 and indefinite (32,32) outside the cone). ∎

Status **PROVEN_AND_IMPLEMENTED** (Task 8).

## 2. T1023 (Task 9 = T984, CFS-A/B/C finite P3 part) — `cfs-polarisation-penalty`

Local operators `F_i = a P_{u_i} − b P_{−u_i}` (`a > 0, 0 ≤ b ≤ a`) on the polarisation variety `S²`, measure
`ρ = Σ w_i δ_{u_i}`. CFS Lagrangian `L(A) = Σ|λ|² − (1/64)(Σ|λ|)²` on the closed chain `A = F_iF_j`.

**Theorem 2.1.** `A² − tA + a²b² = 0` with `t = t(c)`, `c = u_i·u_j`; each root has multiplicity 32;
`L_ij = 16·max(0, t² − 4a²b²)` (complex pair of equal modulus ⇒ 0). For `0 < b < a`, `L_ij > 0 ⇔ c > c* =
(−a² + 6ab − b²)/(a + b)²`. For `a = b`, `L ≡ 0` (total degeneracy).

**Theorem 2.2 (b = 0).** `S[ρ] = 4a⁴(1 + 2|m|² + ‖Q‖²_F)` with `m = Σw u`, `Q = Σ w u uᵀ`; since `tr Q = 1`,
`‖Q‖² ≥ 1/3`, so `S ≥ 16a⁴/3` with equality **iff ρ is a spherical 2-design** (`m = 0`, `Q = I/3`; e.g. octahedron
`S = 16/3`). The minimisers form an infinite family (not one point and not one orbit).

**Theorem 2.3 (second variation, CFS-B).** At a 2-design the Hessian is `JᵀHJ` with `H > 0` on the moment space and
`J` the Jacobian of `(m, Q)` (rank 8 for the octahedron): PSD with `3N − 1 − 8` flat directions (9 for N = 6),
containing the 3 SO(3) orbit directions. Strict stability fails; only stability modulo the 2-design family.

**Theorem 2.4 (vacuum selection, CFS-C).** For `0 < b < a` a single polarisation is never a minimiser:
`S[δ_u] = 16(a² − b²)²`, while the antipodal pair gives half (`a=1, b=1/3`: `1024/81` vs `512/81`; octahedron
`512/243`). Hence the CFS functional on the native polarisation variety **does not select a polarisation**.

Status: Task 9 **PROVEN_AND_IMPLEMENTED** (finite P3 scope); CFS-A **PARTIALLY_PROVEN** (b = 0 solved exactly,
0 < b < a evaluated exactly per configuration, global minimum for 0 < b < a not proved); CFS-B **PROVEN_AND_IMPLEMENTED**
for b = 0 (degenerate PSD); CFS-C **PROVEN_AND_IMPLEMENTED** as a no-selection theorem.

## 3. T1029 (Tasks 27, 28, 32, 33 = T1000, T1001, T1004, T1005) — `native-dirac-scalar-sector`

Native pair `(Env_L, R_N)` (T982), `Γ = Γ_3`, `J = L_i`.

**Theorem 3.1 (T1000).** The symmetric, Γ-odd, first-order operators for `(Env_L, R_N)` form the 2-dimensional
space `{R_{iv} : v ⊥ u}`; they are J-linear, `D² = |v|²`, commute with colour and `L_H`, break `W`, and satisfy
`[D, L_a] = 0` for every `a ∈ T`.

*Proof.* Exact linear solve over the generators of `Env_L` × basis of `R_N`; the solution space equals the odd
symmetric part of `R_N`. ∎

**Corollary 3.2 (T1001, scalar no-go).** Inner fluctuations `Σ a[D, b]` vanish identically: the native finite
geometry has **no scalar (Higgs-type) fluctuation field**. The chiral-weak orbit tangent `span{[W_k, D]}` (dim 6)
meets the first-order space only in 0, so a doublet-type deformation is not a fluctuation.

**Theorem 3.3 (T1004).** Abelian family `m = 6`; directions commuting with every native D: 3; linear-anomaly kernel
`K_lin = 3`; intersection 2. `D` has rank 64 and maps `S_+ → S_−`: the native mass is **vector-like**; no chiral
(Yukawa-type) coupling exists in the native first-order space.

**Theorem 3.4 (T1005).** Majorana space (symmetric, J-antilinear, colour- and W-invariant) has dim 32, all Γ-even
(20 with vector weak `L_H`); there is no order-zero real structure (`dim Env_L = 512 > dim R_N = 8`); 4 distinct
nonzero abelian weights (minimal rank 2) and no neutral weight. Every weight hyperplane meets `K_lin` in the **same**
plane, on which the cubic anomaly vanishes identically; the cubic on `K_lin` is a product of three independent linear
forms; the chiral charge form `Tr(Γ(JZ)²)` has rank 2 on `K_lin`. Hence **no unique abelian (hypercharge-type) ray is
selected** by Majorana neutrality + anomaly freedom.

Status: T1000/T1001 **PROVEN_AND_IMPLEMENTED** (no-go); T1004 **PROVEN_AND_IMPLEMENTED** (scoped: native pair);
T1005 **PROVEN_AND_IMPLEMENTED** (no-selection). CFS-D: **PROVEN_AND_IMPLEMENTED** as no-selection (the CFS data of §2
couple only through `Γ`/`P_u`; §3 shows the resulting module selects no charge ray).

## 4. T1028 (Task 30 = T1002): Lie-algebra cohomology input of the descent — `lie-cohomology-descent`

`g = su(3) ⊕ su(2) ⊕ u(1)⁶` reconstructed from the operators (dim 17): centre 6, derived 11 with Killing form
negative definite, centroid 2, ideals of dims 8 and 3 (absolutely simple, field degree 1).
`H*(su3) = (1 + t³)(1 + t⁵)`, `H*(su2) = 1 + t³` (computed from the actual brackets), Künneth `H³(g) = 22`,
`H⁵(g) = 37`, both equal to the direct Chevalley–Eilenberg computation; primitive generators `p₃ = 2, p₅ = 1`;
Chern–Weil count `dim Inv₃ = 69 = Inv₃` of Session 44; the anomaly cubic `D ∈ Inv₃`.

**Theorem 4.1 (scoped).** In the antifield-independent sector, `H^{1,4}(s|d)` for this g is isomorphic to
`Inv₃(g)` (Barnich–Brandt–Henneaux, Phys. Rep. 338 (2000) 439, §§9–12 descent + the Lie-cohomology data above),
so the candidate anomalies are exactly the 69-dimensional `Inv₃` and the native cubic `D` lies in it. The
antifield-dependent sector and the abelian-factor-specific exceptions of BBH are **not** re-proved here.

Status **PROVEN_AND_IMPLEMENTED** (antifield-independent sector; literature step cited); full jet-space statement
remains **CONDITIONAL** on the cited theorem.

## 5. T1027 (Tasks 11, 13, 14, 31, 34 = T986, T988, T989, T1003/T1006 on TT) — `two-tier-abelian-lattice`, `two-tier-derivation-structure`

**Theorem 5.1 (T988).** On TT, `Comm(C(D), L_H, Γ, J) = 96`, skew centre 6; `Comm(C(D), W, Γ, J) = 240`, skew
centre `m_TT = 6`. Each Dixon abelian `Z` transfers to `Z ⊕ αZα` inside the TT family and the transfers **span** it:
the TT abelian lattice equals `Φ(Dixon)` — now proved by recomputation on TT (not assumed); it commutes with the
tier involution.

**Theorem 5.2 (T989/T1006/T1003 on TT).** Re-run on TT: `dim g_TT = 17`, `Inv₃ = 69`, `D ∈ Inv₃`, colour³ and weak³
vanish, linear rank 3, 16 doublets (Witten parity even), `K_lin = 3`, one nonzero polarised cubic coefficient,
cubic = three linear forms, chiral form rank 2. Identical conclusions as on Dixon: **no hypercharge selection**.

**Theorem 5.3 (T986).** Full-Leibniz `Der(B) = 13` on the 64-dim c = 0 part `B`; `Der(TT) = Der(B) ⊗ Q(i)` gives
26 = `FullTwoTierDerivationAlgebra` (independently re-derived); centre 1, derived 12 with negative-definite Killing
form (compact real form), centroid 4, four 3-dim absolutely simple ideals (`su(2)⁴` type); tier-even 9, odd 4; all
13 annihilate `u`.

**Theorem 5.4 (CFS-E / P6 polarisation variety).** `Comm(L_TT) = 16`, symmetric part 8, centre 4, `Γ ∈ Comm(L_TT)`,
tier involution ∉, not block-diagonal; involution tangent at Γ = 8 (symmetric 4) ⇒ the TT polarisation variety is
`S² × S²` (dim 4). The P6 functional itself is not evaluated (CFS-E **PARTIALLY_PROVEN**).

Status: T986, T988, T989 **PROVEN_AND_IMPLEMENTED**; T1006 **PROVEN_AND_IMPLEMENTED** (no-selection on Dixon and TT).

## 6. T1024 (Task 15 = T990): native CDT soldered carrier — `cdt-native-soldered-carrier`

Input: an actual top simplex of causal type `k` of the 4D slab (spacelike `l² = 1`, timelike `l² = −α`).

**Theorem 6.1.** The edge Gram `G` is Lorentzian (3,1); the slice spans `W` (rank 3, spacelike), normal `n`
timelike. The foliation Wick rotation `g_E = G − 2(Gn)(Gn)ᵀ/g(n,n)` is positive definite for every `α > 0`
(the analytic continuation `α → −α` is Euclidean only for `α > 3/8` ((4,1)) resp. `α > 7/12` ((3,2))).
`det g_E = (8α + 3)/16` ((4,1)) and `(12α + 7)/16` ((3,2)).

**Theorem 6.2 (rational splitting).** `so(V, g_E)` splits over Q into two 3-dim ideals `I_±` iff `D = det g_E ∈ Q²`
(equivalently the unnormalised Hodge star `S` with `S² = D` is rational — independent control); otherwise it is a
single 6-dim Q-ideal of field degree 2, its centroid generator squares to `D q²` and `Gal(Q(√D)/Q)` swaps `I_±`.
Squares occur e.g. at `α = 3/4` (both types: 9/16 and 1) and `α = 1/6` ((3,2): 9/16); `α = 1` gives 11/16 (non-split).

**Theorem 6.3 (native quaternions and octonions; T993/T994).** For D square: `Q_ε = Q·1 ⊕ I_ε` is a quaternion
algebra; `V = Q_ε n` is free of rank 1 and `g_E(Xn, Xn) = N(X) g_E(n, n)`; `Q_+ ∩ Q_− = Q`, `Comm(Q_ε) = Q_{−ε}`,
`Q_εQ_{−ε} = End(V)` (16). The Cayley–Dickson double `O_ε = Q_ε ⊕ Q_ε ℓ`, `ℓ² = γ = −g_E(n,n)`, is alternative with
multiplicative norm, `Der(O_ε) = 14`, `stab(ℓ) = 8` with negative-definite Killing form (compact su(3)-type).
The native imaginary unit is `ℓ/√−γ`; its field is `Q(√−γ)` with `−γ` of square class 2 ((4,1)) or 3 ((3,2)) at
`α = 3/4` (class 22 at α = 1): **the native complex structure is defined over `Q(√−2)` or `Q(√−3)`, not over `Q(i)`**
(isomorphic only after extension to R).

Status T990 **PROVEN_AND_IMPLEMENTED** for D-square α (Galois-conditional otherwise); refinement compatibility of the
carrier between slabs **OPEN**.

## 7. T1025 (Tasks 17–19 = T992–T994) and T1026 (Tasks 4/20 CDT row, 16, 22, 24 = T995, T991, T996, T998)

**Theorem 7.1 (T992, scoped no-go).** On one soldered carrier, the native weak candidate `I_{−ε}` acting on
`V = Q_ε n` closes to a compact 3-dim algebra and is N-skew, but **no nonzero colour element commutes with it**
(0-dim): colour (stab ℓ in Der O_ε) and the Q_{−ε} weak action are incompatible on a single carrier.

**Theorem 7.2 (T998 soldering).** `s : W → I_ε, w ↦ π_ε(n ∧ w)` has rank 3, `s(w)² = −κ g_E(w,w)` with one constant
(`κ = 9/2, 3, 4/3, 9/32` for k = 1..4 at α = 3/4), is `stab(n)`-equivariant (dim 3); even vertex relabellings map
`I_ε` to `I'_ε`, odd ones to `I'_{−ε}`; `s_±` land in different ideals. Thus the soldering `Λ²W ≅ Im Q_ε` is
**native**; the polarisation `u` is fixed only up to the Skolem–Noether `Sp(1)` frame plus a spatial fold datum
(cf. F44-8). Status T998 upgraded **CONDITIONAL → PARTIALLY_PROVEN**; T996 unchanged (nonuniqueness) but its minimal
datum is now the CDT frame.

**T995 CDT row / T991.** Colour and weak are not simultaneously realisable on one `O_ε` carrier; the minimal native
CDT carrier for both must contain at least two soldered carriers or a nonassociative extension — **OPEN** with this
exact obstruction. Task 16 (T991) PARTIALLY_PROVEN; Tasks 4/20 PARTIALLY_PROVEN (CDT row computed).

## 8. Gauge compatibility on CDT (T1003/T1006 extension)

Because no commuting weak exists on the single carrier (Thm 7.1), the anomaly classifier has no admissible input on
CDT; Task 31/34 CDT rows are **BLOCKED_WITH_EXACT_REASON** (no commuting colour×weak pair on a soldered carrier).

## 9. T1030 (Task 41 = T1010): certified Wilson–Kähler–Dirac gap — `cdt-wilson-overlap-gap`

`H_W = Γ(d − d* + rΔ − m)` on cochains of an explicit CDT complex, any positive degree weights.

**Theorem 9.1.** `ΓD_a = −D_aΓ`, `[Δ, D_a] = 0`, `D_a² = −Δ`, hence `H_W² = Δ + (rΔ − m)²` and for `r, m > 0`
`spec H_W² ≥ λ²`, `λ² = m²` if `2rm ≤ 1`, else `min(m², m/r − 1/(4r²))` (minimise `μ + (rμ − m)²` over `μ ≥ 0`).
The overlap `D_ov = 1 + Γ sign(H_W)` has `index = −(Tr Γ − Tr sign H_W)/2 = −χ` for every `r, m > 0`.

*Proof.* On `ker Δ`, `H_W = −mΓ`, `Tr sign = −χ`; on each `E_μ` (`μ > 0`), `D_a` is an odd isomorphism so
`Tr_E Γ = 0`, `H_W²` scalar and `Tr H_W = 0` ⇒ signature 0. The exact certificate checks the identities, PSD of
`W(H_W² − λ²)` by exact inertia (Sylvester), and the signature. `S² × I` (70 cochains): `m = 1/2` bound 1/4 attained
on the 2 harmonic cochains; `m = 2, w = 1/3`: 7/4, not attained; torus: index 0. At `m = 0` the gap closes iff
harmonic cochains exist. ∎

Status **PROVEN_AND_IMPLEMENTED** in the Kähler–Dirac setting. Spinor Dirac (Task 40) remains PARTIALLY_PROVEN.

## 10. Not completed (exact next steps)

* **T1009 / Task 40 spinor Dirac on CDT**: requires a spin connection from Regge transition maps; Lorentzian transition
  maps between adjacent simplices need `h² = det G_σ / det G_τ`, generally irrational (Task 42 same blocker).
* **T1011 / Task 42 Lorentzian 4D transport**: as above; the native `Q_+ × Q_−` lift of Wick-rotated transitions is
  available (Thm 6.3) only for D-square α and only once rational transition maps exist.
* **T1014 / Task 47 curved BD continuum**: no curved-sprinkling ensemble implemented.
* **CFS-F**: no continuum / regularisation limit established.
* **Task 38**: native transitive triality still requires a supplied action.
