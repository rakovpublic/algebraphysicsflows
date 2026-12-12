# Session 42 (T941–T968) — mathematical results

Input: committed HEAD `2e17be8316a2147685eba080379a48ac37a4fc15` (Session 41 source delta fully committed; parent `2c6cc77`).
Status: **SM NOT_DERIVED; P1–P6 OPEN; physical gates 0/36.** Everything here is a finite algebraic statement about declared
carriers. No physical identification is made.

Notation (as in Session 41): `M = E ⊗_R E` (64 real dimensions; index 8i+j), `μ` the native soldered product (unit `e0`),
fold vector `n = e4`, orientation sign `s`, `I = 1 ⊗ sL_n`, grading `α`, represented algebra `A` (14 Lie generators,
`A ≅ R ⊕ M3(R) ⊕ M4(R) ⊕ M3(C) ⊕ M9(C) ⊕ M12(C)`, real dimension 494). The six isotypic blocks are `B0 = (R,1)`, `B1 = (Λ²,1)`,
`B2 = (V,1)` and `B3, B4, B5 = (R,K), (Λ²,K), (V,K)`. `M_C = M ⊕ iM`, `J` = complex conjugation, `χ = −i I_C`, `P± = (1 ± χ)/2`,
`Q = (P_{B0})_C`, `Y = I_C Q`, `κ = 1 ⊗ (octonion conjugation)`.

---

## 1. T941 — the polarisation axiom (P) is derived from order zero and containment (P1)

**Category (ansatz C).** Representations of `A` on `M_C` of the form `π̃ = π_C E + χ0 (1 − E)`, with `E` an orthogonal
projection in `π_C(A)'`. `π_C` and the unique character `χ0` are the only representations canonically available on `M_C`, and
`π̃` is a *-representation for every such `E`. The real structure is the canonical `J`, which commutes with `π_C` because `π` is real.

**Theorem 1.** In category C:
1. Order zero, `[π̃(a), Jπ̃(b)J⁻¹] = 0`, holds iff `E E' = E' E = 0` on `B1 ⊕ … ⊕ B5`, where `E' = JEJ`. `E` is irrelevant on `B0`.
2. On the complex-type blocks `B3, B4, B5` this means `E|_{B_k} ∈ {0, P+, P−}`. Containment of the native module `(M, I)` forces `P+`,
   because the cubic su(3) trace `tr(I P3 T)` is nonzero (value ∓4) and its sign separates `K` from `K̄`.
3. On the real-type blocks `B1, B2` (`B_k ⊗ C = W_k ⊗ C²`) it means `E = 1 ⊗ vv*` with `vᵀv = 0`, i.e. `v` spans an isotropic line.
   The only isotropic lines are the two `χ`-eigenlines, so `E|_{B_k} ∈ {P+, P−}`.
4. The four solutions `E_σ`, `σ ∈ Z2 × Z2`, are conjugate by the real orthogonal `R_σ`, which equals `κ` on the flipped blocks and `1`
   elsewhere. `R_σ` commutes with `π_C(A)` and with `J`. The four spectral data are therefore isomorphic.
5. Ansatz L: the canonical map `x ↦ E(x ⊗ 1)` from `(M, I)` is complex-linear (`E(I_C − i) = 0`). This holds only for `E_{++} = P+`
   (off `B0`). Hence **(P) ⇔ C + L**, and order zero with containment alone derives (P) up to the `κ`-conjugate `Z2 × Z2` choice.

*Proof.* Products of block operators: `XE · YE' = XY EE'` and `YE' · XE = YX E'E` (since `E, E'` commute with `π_C(A)`). On a block
`W ⊗ C^m` with `dim W ≥ 2`, write `π(a) = A_W ⊗ 1` and `E = 1 ⊗ e`. The block algebra `End W` is noncommutative, so there are `a, b`
in the augmentation ideal with `A_W B_W` and `B_W A_W` linearly independent. Then `A_W B_W ⊗ ee' = B_W A_W ⊗ e'e` forces
`ee' = e'e = 0`. On a complex-type block `J` exchanges `K` and `K̄`, so `e = diag(e1, e2)` and `e' = diag(e2, e1)`, giving
`e1e2 = 0`. On a real-type block `e' = ē` and `e = vv*`; then `eē = v (v*v̄) vᵀ = conj(vᵀv) · v vᵀ`, which is zero iff `vᵀv = 0` (rank 2 is impossible, since `e = 1` would give `1 = 0`). On `B0`,
`π_C = χ0`. The `R_σ` statements and part 5 are exact matrix identities (row 3 and row 1 of the certificate). ∎

**Separable complex structures.** The orthogonal complex structures `1 ⊗ j` that commute with su(3)_n and agree with `I` on `K` are
exactly `sL_n` and `I' = −sR_n` (on the singlet plane `span(e0, e4)` the orthogonal complex structures are `±` the rotation).
Furthermore `κIκ = I'`, and `κ` is an anti-automorphism of `μ` but not an automorphism. So `I` versus `I'` is the choice `μ` versus
`μ^op`, i.e. an orientation of the product.

*Implementation:* `FiniteAlgebraFieldAction.polarisationDerivationCertificate`, registered as
`CCDRFinitePath.polarisation-derivation-certificate`, with flow `DAOModuleFlow.polarisationDerivationCertificate`. It tests 8
candidate projections, including 4 negative controls: the full block (fails), a real line (fails), a non-isotropic complex line
`e0 + 2ie4` (fails), and `P−` on `B3` (order zero holds; containment fails through the cubic sign). It also checks `κ`, `I'`, the
composition norm and `R_σ`, for all four `(ε, s)`.
*Independent control:* the Cayley–Dickson model (`tools/task941_plus_controls.t941`), with integer products, gives the same verdicts.
**Classification: PROVEN_AND_IMPLEMENTED, scoped to category C.** (P) is now derived from C + order zero + containment up to `Z2 × Z2`.
L is the one remaining selector and is equivalent to (P). C itself is a structural ansatz, not a theorem.

## 2. T942 — classification of order-zero enlargements (P1)

**Category.** Finite-dimensional bimodules `H` over `A` (left `π`, right `Jπ(·)*J⁻¹`) with order zero and an antiunitary `J`
(`J² = +1` on self-paired components), such that `H` contains the native module as a left module. By the double-commutant theorem,
`H = ⊕ m_ij U_i ⊗ U_j*`. `J` maps the `(i, j)` component onto `(conj j, conj i)`, so `m` is constant on σ-orbits.

**Derived irreducible data.** The block dimensions are `1, 3, 4, 3, 9, 12`. `B0, B1, B2` are self-conjugate: `κP_k` commutes with `A`
and anticommutes with `I`. `B3, B4, B5` are of complex type (nonzero cubic trace). This gives 9 irreducibles.

**Theorem 2.**
1. The enlargements of complex dimension ≤ 64 are exactly three: dim 62 (`m00 = 0`), dim 63 (`m00 = 1`), and dim 64 (`m00 = 2`; the
   Session 41 polarised double).
2. The minimal enlargement is the 62-dimensional complement `(1 − Q)H_pol` of `K00`. It is a sub-bimodule invariant under `J` and `Γ`.
   Its KO-6 moduli have dimension 480 (= 544 − 32 − 32) and its **gauge-invariant moduli are 0**.
3. A gauge-invariant `Γ`-odd `D` lies in `End_{A⊗A°}(H) = ⊕ M_{m}(C)`. On a multiplicity-one component `Γ` is a scalar, so `D`
   vanishes there. **Nonzero gauge-invariant D therefore requires a multiplicity ≥ 2.** No enlargement below dimension 64 has one
   (independent enumeration up to 70). So the polarised double is the unique dimension-minimal enlargement carrying a nonzero
   gauge-invariant KO-6 Dirac operator.
4. Counts per dimension up to 70: 62:1, 63:1, 64:1, 65:3, 66:3, 67:3, 68:8, 69:8, 70:10 (38 in total).

*Implementation:* `FiniteDiracModuli.orderZeroEnlargements` (exact depth-first search with an admissible lower bound) and
`orderZeroEnlargementTable` (registered as the generic `CCDRFinitePath.order-zero-enlargement-classification`), plus
`FiniteAlgebraFieldAction.orderZeroEnlargementCertificate` (registered as `order-zero-enlargement-certificate`).
*Independent control:* a dynamic programme over σ-orbits with a capped content state (a different algorithm), using irreducible
data derived in the CD model. The counts agree.
**Classification: PROVEN_AND_IMPLEMENTED.** The polarised double is **not** minimal (62 < 64). It is minimal among enlargements that
admit nonzero gauge-invariant `D`.

## 3. T943 / T944 — native reduction of the residual U(1) and the natural Dirac operator (P1)

**Theorem 3 (T943).** The unit `u0 = e0 ⊗ e0` of `μ` (in each slot) is a native, `J`-real vector in `B0`, and `Iu0 = s e0 ⊗ e4 =: w0`.
`Y u0 = s w0` is nonzero and orthogonal to `u0`, so `exp(θY)u0 = u0` iff `θ ∈ 2πZ`. **The stabiliser of the native unit in
`U(1)_Y` is trivial.** The residual `U(1)` is reduced by the unit datum, and no phase is supplied.

**Theorem 4 (T944).** Write `D_t = Re t · D_re + Im t · D_im`, with `D_re = (u0u0ᵀ − w0w0ᵀ)_C` and `D_im = (u0w0ᵀ + w0u0ᵀ)_C`.
1. `D_re` and `D_im` are self-adjoint, complex-linear, `J`-even, `Γ`-odd (KO-6), first-order and gauge-invariant. They span the
   Session 41 gauge-invariant line.
2. `exp(θY)` acts as `t ↦ e^{±2iθ}t` (weight 2; verified at `(c, s) = (3/5, 4/5)`).
3. For a closed subgroup `H ⊂ U(1)_Y`, a nonzero `H`-invariant `D` exists iff `H ⊂ {±1}`. The cases are:
   - full residual symmetry: `D = 0` (Session 41);
   - unit reduction (`H = 1`): the canonically framed plane `t ∈ C`;
   - additionally `κ`-reality (`κ_C D_re κ_C = D_re`, `κ_C D_im κ_C = −D_im`): `D = a D_re` with `a ∈ R`.
4. **The scale `a` is not selected** (T947). The phase is selected by unit + `κ`, the scale is not.

## 4. T963 — crystallographic/lattice stabiliser (≈10% effort)

**Theorem 5.** The integral lattice `Z^64` of the signed-unit basis of `μ` is a native datum. Its stabiliser in `U(1)_Y` is `Z4`,
generated by the integral orthogonal `g4 = 1 − Q + Y`, which commutes with `π̃`, `Jπ̃J⁻¹`, `J` and `Γ`. Since
`g4 D_re g4ᵀ = −D_re` and `g4² = 1 − 2Q`, and `Z4 ⊄ {±1}`, **lattice/crystallographic data alone forbid a nonzero natural D**.
The unit datum (Theorem 3) is what permits it. This is the concrete derivation problem the crystallographic task advanced.
**Classification: PROVEN_AND_IMPLEMENTED** (`singlet-phase-reduction-certificate` row 2).

## 5. T945 / T947 / T950 — geometric data, scale and selectors

- **T945.** The space of `A`-invariant symmetric bilinear forms on `M` is 12-dimensional. Adding `I`-hermiticity reduces it to 6
  (one positive scale per block). The skew commutant is 6 and the total real commutant 18. Explicit invariant families in the CD model
  give matching lower bounds. Invariance therefore does **not** fix the inner product. The composition norm of `μ`
  (`L_aᵀL_b + L_bᵀL_a = 2δ_ab`) is native and fixes it up to one overall scale. The time normal is the native fold vector `n`.
  No refinement-compatible CDT metric operator was constructed. **PARTIALLY_PROVEN (dimensions implemented).**
- **T947.** `D_t² = |t|² Q`, and `D_re` and `D_im` anticommute. Every unitarily invariant spectral functional depends only on `|t|`.
  A homogeneous functional has no isolated nonzero critical point, and a cutoff functional `tr φ(D²/Λ²)` fixes `|t|` only through the
  supplied `Λ` and `φ`. **Scoped no-go: scale and anisotropy are missing data. PROVEN_AND_IMPLEMENTED** (spectral equality row).
- **T950.** The finite causal Lagrangian depends only on the spectra of products `x y` of local correlation operators. It is
  therefore invariant under unitary conjugation and under the residual rotation of `t`, and cannot select the phase. Under scaling it
  is homogeneous, so it cannot select the scale. **PARTIALLY_PROVEN (scoped no-go; no new code).**

## 6. T948 — CST spin cocycles (P2)

**Theorem 6.** The only order-natural `Z2` 1-cochains are the constants.
1. On the order complex `Δ(C)`, the constant cochain is a cocycle iff `C` has no 3-chain.
2. On the Hasse graph every cochain is a cocycle, and the parity class `[ω ≡ 1 on links]` is nonzero iff the Hasse graph has an odd
   cycle.
3. The elementary refinement `a < m < b` on a link subdivides that link and nothing else. The pulled-back class is `[ω + 1_e]`, which
   differs from `[ω]` iff `e` is not a bridge.

Hence the parity class is not refinement-invariant whenever the Hasse graph has a cycle. **A nontrivial spin structure on a causal set
is supplied data.** Implemented as `FiniteCausalSet.spinCocycleCertificate` (`cst-spin-cocycle-certificate`), with GF(2) ranks and
solves. The Python control uses Tarjan bridges and an explicit subdivision check on random 2-orders.
**PROVEN_AND_IMPLEMENTED (scoped no-go).**

## 7. T949 — finite index interface (P2)

For an odd self-adjoint `D` on a finite graded space, `ind D+ = dim ker D+ − dim ker D− = tr Γ` (rank–nullity). Hence every
CST–DA/O finite Dirac operator on the carrier with grading `α` (`tr α = 0`) has index 0, independent of the causal set. A nonzero
finite index needs an unbalanced grading, which is not native. Python control only.
**PARTIALLY_PROVEN** (refinement and continuum behaviour OPEN).

## 8. T951 — local BRST anomaly sector (P3)

`LocalBRSTCohomology` splits exactly by weight `w` and direction degree `N`. The metric-free, power-counting-marginal anomaly
`d_abc C^a d(A^b dA^c + …)` lies in `w = 0`, `N = 0` of `H^{1,4}(s|d)`. Exact complete sector computations (jet bound 4, required
and sufficient; no truncation), using the existing registered op `relative-cohomology-torus-invariant`:

| algebra | dim V | Z | B | H^{1,4}_{w=0,N=0} |
|---|---:|---:|---:|---:|
| su(2) | 3288 | 1738 | 1738 | **0** |
| u(1) | 104 | 79 | 76 | 3 |
| u(1)² | 850 | 535 | 513 | 22 |
| su(2) ⊕ u(1) | 9092 | 4262 | 4256 | 6 |

su(2) has no candidate anomaly in this summand of the x-independent, antifield-free complex, consistent with `d_abc = 0` for su(2).
The u(1) value 3 includes the nontrivial `C F∧F` (also confirmed by `abelian-anomaly-nontrivial`), plus classes that exist because
this complex is x-independent (documented in the class). **Still open:** sectors `w ≠ 0`, the antifield (BV) complex, x-dependence,
Lorentz-covariant sectors with metric contractions, and su(3) (sector size not attempted).
**PARTIALLY_PROVEN** (new exact sector values with JUnit regression; no new op needed).

## 9. T952 / T953 — Dixon envelopes and information loss (P4/P5/P6 algebraic layer)

**Theorem 7 (T952).** In Java's coordinates `16q + 2o + c`, every left multiplication of `T = Q(i) ⊗ H ⊗ O` factors as
`L_q ⊗ L_o ⊗ L_c` over factor tables read off `T`. So the left envelope is `Env = Env(H) ⊗ Env(O) ⊗ Env(C) = H ⊗ M8(R) ⊗ C ≅ M16(C)`
(dimension `4 · 64 · 2 = 512`, centre `C`).

A module carrying `T` through `Env` with a commuting opposite action `J Env J⁻¹` is an `Env ⊗_R Env^op ≅ M256(C ⊕ C)`-module. Its
irreducibles have real dimension `2N² = 512`, i.e. **8 copies of the regular module**. The regular module (64) is excluded (T938), and
the envelope-category minimum is 512.

`T` is simple: the bimodule commutant is 2-dimensional and contains the central `L_{e1}` with `L_{e1}² = −1`, so `End = Q(i)` is a
field and the semisimple multiplication algebra acts irreducibly.

**Theorem 8 (T953).** `a ↦ L_a` is injective (`L_a 1 = a`) and is a homomorphism exactly on associator-free pairs. On
`S_u = C ⊗ H ⊗ span(1, o_u)` (16-dimensional, for all 7 directions `u`) it is multiplicative (0 violations). On every quaternionic
extension `C ⊗ H ⊗ H_{uvw}` it is not (384 of 1024 basis pairs fail; the same count holds in the independent CD basis).

The left nucleus is `C ⊗ H` (dimension 8) `= S_u ∩ S_{u'}`. **The envelope keeps the full linear structure and the products inside the
`S_u`. It loses the associator, so it is not a faithful representation of the non-associative product.**
Implemented as `NonAssociativeBimodule.dixonEnvelopeCertificate` (`dixon-envelope-order-zero-certificate`).
**PROVEN_AND_IMPLEMENTED.**

## 10. Other tasks

- **T955 (P5): PROVEN_BUT_NOT_IMPLEMENTED, scoped.** Any algebra homomorphism from an incidence algebra (associative) into `T` has an
  associative image, so it cannot be surjective or faithful onto `T`. A CST incidence realisation can only reach associative
  subalgebras such as the `S_u`.
- **T958 (P6): PROVEN_BUT_NOT_IMPLEMENTED, scoped.** The causal action is invariant under complex conjugation in a fixed basis
  (spectra conjugate, Lagrangian depends on `|λ|`), so a chiral module and its mirror have equal action.
- **T954, T956, T957, T959, T960, T964: OPEN.** No new result. The T948 obstruction applies to any `Z2` twist in T956.
- **T946: OPEN.** KO-6 feasibility is classified in T942, but no canonical Clifford module was constructed.
- **T961: OPEN, re-assessed.** All 22 directed edges were re-assessed and no verdict changed (see the swap matrix).
- **T962: BLOCKED_WITH_EXACT_REASON.** The missing data are a scale and the unit/κ reduction (§3). No branch among GFT/EPRL, TGFT-RG,
  TN, HaPPY, LGT, AS, SSM, RVM or AQN supplies a finite carrier datum with a defined morphism to the polarised double. The lattice
  realisation (T963) was tried and forbids `D`. No ornamental algebra was added.

## 11. Consistency versus derivation

Derived: (P) from C + order zero + containment, up to a `κ`-conjugate `Z2 × Z2`; the minimal enlargement; the trivial unit stabiliser;
the `Z4` lattice obstruction; the Dixon envelope category minimum; Hasse parity non-invariance; the su(2) sector vanishing.

Supplied or ansatz: category C, ansatz L (equivalent to (P) given C), the scale of `D`, the inner-product scale, `Λ`/`φ` in any
spectral action, nontrivial CST spin structures.

Consistency checks only: KO-6 signs, spectral equalities, and the CD-model cross-checks.
