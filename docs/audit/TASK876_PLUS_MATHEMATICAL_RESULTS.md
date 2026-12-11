# TASK876+ — Native carrier chirality and the Two-Tier module escape (Session 31)

Input HEAD: `7cb265e9304a4e9593a7817d8296116e6e4dff39` (branch `ccdr-derivation-audit`).
Scope: the native DA/O carrier `A = C ⊗ H ⊗ O`, its left-regular module, admissible gradings, the CD parity, the compact gauge
algebra and the B−L ray (T876, T877, T881, T886, T887), together with the actual Two-Tier Dixon crossed product `W = A ⋊_α Z₂`
(T878, T891–T893).

**The Standard Model is NOT derived. No generation multiplicity is derived. No chiral weak action is derived.
B−L is not renamed hypercharge.**

Two status vocabularies are used, never mixed:

* mathematical: `PROVED`, `PROVED_UNDER_ASSUMPTIONS`, `EXACT_FINITE`, `NUMERICAL`, `CONJECTURE`, `PARTIAL`, `OPEN`, `REFUTED`, `NO_GO`;
* implementation: `IMPLEMENTED`, `TESTED`, `INDEPENDENTLY_VERIFIED`, `PARTIAL`, `NOT_IMPLEMENTED`.

## 0. Conventions

* `H = R + Ri + Rj + Rk` is Hamilton's quaternion algebra.
* `O` is the real Cayley–Dickson octonion algebra. `H_O = R + Re₁ + Re₂ + Re₃ ⊂ O` is the distinguished quaternion
  subalgebra; `O = H_O ⊕ H_O^⊥`.
* `C = R + Ri_C` is the complex numbers; `i_C` is central in every tensor factor.
* `α: O → O` is the Cayley–Dickson parity `α|_{H_O} = id`, `α|_{H_O^⊥} = −id`.
* `A = C ⊗_R H ⊗_R O` with the bilinear product `(c⊗h⊗a)(c'⊗h'⊗a') = cc' ⊗ hh' ⊗ aa'`, real dimension `2·4·8 = 64`.
  Basis index `(p,q,o) = p·32 + q·8 + o`, `p ∈ Z/2`, `q ∈ {0,1,2,3}`, `o ∈ {0,…,7}`.
  The octonion factor is the **native soldered product** built from `(V,g,or)` in T861 (`s30SolderedProduct(eps,−1)`), not an
  associative replacement.
* `W = A ⋊_α Z₂ = A ⊕ A U`, `U² = 1`, `U a = α(a) U`; basis `(b,q,o,p) = ((b·4+q)·8+o)·2+p`, real dimension `128`.
  `W` is the actual Dixon table of Session 27.
* `e = (1 + i_C k)/2`, where `k ∈ H` is the third imaginary quaternion unit and `ik = i_C k` is the product in `C ⊗ H`.
* `Γ_u = R_{i_C u}` is right multiplication by `i_C u`, `u ∈ S² ⊂ Im H` a unit imaginary quaternion (`u² = −1`).

## 1. The native carrier (T876.A–E)

### T876.A — dimension bookkeeping — PROVED

`dim_R A = dim_R C · dim_R H · dim_R O = 2·4·8 = 64`, `dim_C A = 32`, `dim_R W = 128 = 2 dim_R A`.
The carrier is the tensor product of three real division algebras in the orders `C`, `H`, `O`; `C` central, `H` associative
non-commutative, `O` non-associative.

### T876.B — nucleus, centre, commutant, simplicity — PROVED

**(i) `C ⊗ H ≅ M₂(C)` and `A ≅ M₂(C) ⊗ O`.** Left multiplication of `C ⊗ H` on `H` (viewed as a complex 2-space via `i_C`)
is faithful and has real dimension `8 = dim_R M₂(C)`; hence `C ⊗ H ≅ M₂(C)`. Therefore
`A = (C ⊗ H) ⊗ O ≅ M₂(C) ⊗ O`, with the matrix product on `M₂(C)` and the native octonion product on `O`.

**(ii) `Nuc_r(A) = C ⊗ H` and `dim_R Nuc_r(A) = 8`.** Write an associator in `M₂(C) ⊗ O`:
`[(M⊗a),(N⊗b),(P⊗c)] = (MNP) ⊗ [a,b,c]` for matrices `M,N,P` and `a,b,c ∈ O`, because the matrix product is associative.
Choosing matrix units makes `MNP ≠ 0` for every triple, so the associator vanishes for all matrices iff `[a,b,c] = 0` for all
`b`, i.e. `a ∈ Nuc_r(O) = R`. Hence `Nuc_r(M₂(C)⊗O) = M₂(C) ⊗ R = M₂(C) ≅ C ⊗ H`.
The same argument gives `Nuc_ℓ(A) = C ⊗ H`.

**(iii) `Z(A) = C` and `dim_R Z(A) = 2`.** The centre of a tensor product of algebras is the tensor product of the centres:
`Z(M₂(C)) = C` and `Z(O) = R`, hence `Z(A) = C ⊗ R = C`. In particular `A` has no central idempotents other than `0,1`
(see T886).

**(iv) `comm(L_A) = {R_c : c ∈ Nuc_r(A)}` and `dim_R comm(L_A) = 8`.** Let `T ∈ End_R(A)` commute with every `L_a`.
Then `T(a) = T(L_a 1) = L_a T(1) = a T(1)`, so `T = R_{T(1)}`. Conversely `R_c` commutes with all `L_a` iff
`(a b)c = a(b c)` for all `a,b`, i.e. `c ∈ Nuc_r(A)`. The map `c ↦ R_c` is injective on the nucleus, so
`comm(L_A) ≅ Nuc_r(A)` and the dimension is `8`. Because the native carrier is isomorphic to the Cayley–Dickson model, the
same dimension holds in both realizations; the independent control computes it on the Cayley–Dickson tables.

**(v) `A` has no proper two-sided ideal.** `M₂(D)` with `D = O` a division algebra is simple: a nonzero two-sided ideal
contains a nonzero matrix entry, and multiplying by matrix units and octonion inverses produces every matrix unit. The exact
samples `g = 0,8,16,…,56` all generate the unit ideal (ideal dimension 64).

**(vi) `A` is not associative.** The octonion associator is nonzero (e.g. `[e₁,e₂,e₄] ≠ 0`), hence so is the carrier
associator by (ii).

### T876.C — left-regular module: two weak doublets, zero singlets — PROVED

`M₂(C) ≅ C ⊗ H` has a unique simple left module `C²`, the **weak doublet** (the fundamental of `SU(2)_H`). As a left
`C ⊗ H`-module,
`A_left ≅ (C² ⊗ O) ⊕ (C² ⊗ O)`.
The two copies are the two columns of `M₂(C)`; they are **not** generations (T886).

Let `e = (1 + i_C k)/2`. Since `i_C k` lies in the nucleus `C ⊗ H` and `(i_C k)² = i_C² k² = (−1)(−1) = 1`, `e` is an
idempotent. Put `f = 1 − e`. Then:
* `A = Ae ⊕ Af` (exact rank check: `dim Ae = dim Af = 32`, `Ae + Af = A`);
* `Ae` is a **left** ideal (`A·Ae ⊆ Ae`) but **not** a right ideal (`Ae·A ⊄ Ae`);
* `Ae ≅ Af ≅ C² ⊗ O` as left `C ⊗ H`-modules.

The left action of `H` is free: `L_k` satisfies `L_k² = −1`, so `1` is not an eigenvalue and `Fix(L_k) = 0` on `A` and on
`Ae`. Consequently the left-regular module contains **two copies of the doublet and zero weak singlets** (precisely:
multiplicity `2` of `C²`, each copy tensored with the weak-trivial `O`; no `H`-fixed vector):
`weak_doublet_copies = 2`, `weak_singlet_copies = 0`. In particular `A_left` is **H-free**: it is a multiple of the free
rank-one module `H`, and `H` is a division algebra.

### T876.D — admissible gradings `Γ_u = R_{i_C u}` — PROVED (self-adjointness) + EXACT_FINITE (spectrum)

For `u ∈ S² ⊂ Im H`, `c = i_C u ∈ C ⊗ H = Nuc_r(A)` and `c² = i_C² u² = 1`. Therefore:
* `Γ_u = R_c` is an involution: `Γ_u² = R_{c²} = id` (right multiplications by nuclear elements compose);
* `Γ_u` commutes with every `L_a`, because `c` is in the right nucleus;
* `Γ_u` is self-adjoint for the Euclidean form: `c* = c` and `|c|² = 1`, so `(x c, y) = (x, y c)`;
* `tr Γ_u = 0` (the trace of right multiplication by a purely imaginary element of `C ⊗ H` on `M₂(C)`, times `dim O`),
  hence `dim X₊ = dim X₋ = 32`, where `X±` are the `±1` eigenspaces;
* `H` acts freely on each `X±`, so `rank_H X± = 32/4 = 8` and there are zero weak singlets;
* the family is parametrized by `u ∈ S²` (`grading_family_parameters = 2`); `u ↦ −u` swaps `X₊` and `X₋`.

**Chirality obstruction.** Since `Γ_u` commutes with the whole left action of `C ⊗ H`, both `X₊` and `X₋` are left
`C ⊗ H`-modules, and both are H-free of rank 8 with `dim_R X± = 32`. Explicitly `X± = A e±` with `e± = (1 ± c)/2`, so
`X₊ ≅ X₋ ≅ C² ⊗ O` as `C ⊗ H`-modules. (Each eigenspace is one column-type copy, not a doubled one; the two copies of
`C² ⊗ O` in `A_left` are precisely `X₊` and `X₋`.)
The grading therefore does **not** distinguish a chiral weak doublet: the weak representation remains vector-like. This is
the carrier-level form of Lemma 866.B and is the precise obstruction to the "#18" chiral weak action (see §5).

### T876.E — the CD parity `α` is an involutive automorphism — PROVED

Write `O = H_O ⊕ H_O l` with `l² = −1` and Cayley–Dickson product `(p,q)(r,s) = (pr − s̄ q, s p + q r̄)`. The map
`α(p,q) = (p,−q)` satisfies
`α((p,q)(r,s)) = (pr − s̄q, −(sp + q r̄)) = (p,−q)(r,−s) = α(p,q) α(r,s)`,
so `α` is an algebra automorphism. It is clearly involutive, fixes `H_O`, and negates `H_O^⊥`.
For `a ∈ H_O^⊥`, `α(ab) = α(a)α(b) = −a α(b)`, so `L_a α = −α L_a`; in particular `L_{e₄} α = −α L_{e₄}`.
**Correction to an earlier draft.** `α` is an automorphism, not merely a grading. The exact control checks
`α(ab) = α(a)α(b)` on all 64 octonion basis pairs, both orientations.

## 2. Compact gauge algebra and the B−L ray (T877)

### T877.A — compact derivations — PROVED for the lifted algebra, full `Der(A)` OPEN

`Der(H) = Im H` (dimension 3, compact `su(2)`) and `Der(O) = g₂` (dimension 14, compact). Lifting by the identity on the
other tensor factors gives a subspace
`Der(H) ⊕ Der(O) ⊂ Der(A)`, of dimension `17 = 3 + 14`.
There is **no** `u(1)_C` derivation: `i_C` is central, so `ad(i_C) = 0`. The extra directions `i_C·Der(H)` are derivations
but are self-adjoint, not skew, and are not part of the compact gauge algebra. The full derivation algebra `Der(A)`
(which contains those extra directions) is **OPEN**; only the compact, gauge-relevant part is certified here.

### T877.B — the maximal commutator-Lie subspace is `u(C⊗H) = u(1) ⊕ su(2)` — EXACT_FINITE

The left multiplications `L_a` do not close under commutators. The associator defect of the skew elements is nonzero:
for `x₁ = e₁`, `x₂ = e₂`, `x₄ = e₄` the cyclic Jacobi sum
`J = [[x₁,x₂],x₄] + [[x₂,x₄],x₁] + [[x₄,x₁],x₂]`
has `‖J‖² = 144` in the native soldered normalization (and in the Cayley–Dickson normalization). The maximal subspace of
`End_R(A)` on which the commutator closes is `u(C⊗H) = u(1) ⊕ su(2)`, of dimension 4, acting by left multiplication.
This is the algebraic origin of the weak `SU(2)` and of the `U(1)` generated by `i_C`; the colour `su(3)` is *not* a
commutator-Lie subspace of the left multiplications and must come from `Der(O)`.

### T877.C — hypercharge centraliser — PROVED (tensor decomposition) + EXACT_FINITE

Let `G = u(1)_C ⊕ su(2)_H ⊕ su(3)_O` act on `A = C ⊗ H ⊗ O` by left multiplication / derivations. Its centraliser in
`End_R(A)` is the tensor product of the factor centralisers:
* `End_C(C)` commutant of `u(1)_C`: `C`, real dim 2, skew part 1;
* `End_H(H)` commutant of `su(2)_H`: `H^op`, real dim 4, skew part 3;
* `End_O(O)` commutant of `su(3)_O`: real dim 6, skew part 2.
Hence `dim comm(G) = 2·4·6 = 48`.
For a threefold tensor product the skew part contains the terms with an **odd** number of skew factors, so with
`(d_i, s_i) = (2,1),(4,3),(6,2)`:
`dim skew comm(G) = s₁(d₂−s₂)(d₃−s₃) + (d₁−s₁)s₂(d₃−s₃) + (d₁−s₁)(d₂−s₂)s₃ + s₁s₂s₃ = 4 + 12 + 2 + 6 = 24`.
The order-three term `s₁s₂s₃ = 6` is genuine: if `T_i` is skew in each factor then
`(T₁⊗T₂⊗T₃)* = (−T₁)⊗(−T₂)⊗(−T₃) = −T₁⊗T₂⊗T₃`. An earlier count omitted it and printed `18`; the exact value is `24`.
Every skew-symmetric endomorphism has trace zero, so the skew part is automatically traceless. One of the 24 directions is
the already-gauged `u(1)_C` generator `L_{i_C}`; the compact centraliser modulo it has dimension `24 − 1 = 23`.
(Without the `u(1)_C` factor, `End_R(C) ⊗ H^op ⊗ M` has dimension `4·4·6 = 96` and compact part `52`.) These are the
numbers printed by the certificate and by the independent control.

### T877.D — B−L ray — PROVED (recheck of T867)

On the octonion factor let `u = e₄`, `J₁ = L_u P_{(1,u)}` (projector onto `span(1,u)`) and `J₂ = L_u P_W` with
`P_W = 1 − P_{(1,u)}`. Then
`tr(L_u J₁) = −2`, `tr(L_u J₂) = −6`, and the ray ratio is `−t₂/t₁ = −3`.
This is the `B−L` ray `(−3,1)`; it is **not** hypercharge, and no `Y_C` or Higgs charge is derived.

## 3. Two-Tier module escape (T878, T891–T893)

### T878.A — the crossed product — PROVED

`W = A ⋊_α Z₂` with `U² = 1` and `U a = α(a) U` is a unital real algebra of dimension 128. The even part is `A`, with the
same unit; the odd part is `A U`. `W` is not associative (explicit witness `(2,6,10)` in the certificate).

### T878.B — centre and nucleus — PROVED + EXACT_FINITE

**Centre.** Write `c = a + bU`, `a,b ∈ A`. Commuting with `U` gives `a = α(a)`; commuting with every `x ∈ A` gives
`a ∈ Z(A)` and `b α(x) = x b` for all `x`. Hence `a ∈ C`.
For `b`, use `A ≅ M₂(C) ⊗ O` and write `b = B ⊗ o` with `B ∈ M₂(C)`, `o ∈ O`. Taking `x = X ⊗ 1` gives
`B X = X B` for all `X ∈ M₂(C)`, so `B ∈ C` and `b ∈ 1 ⊗ O ≅ O`. Taking `x = 1 ⊗ o'` gives `o α(o') = o' o` for all
`o' ∈ O`. For `o' ∈ H_O` this forces `o ∈ C_O(H_O) = R`; for `o' = l ∈ H_O^⊥` it gives `−o l = l o`, hence `o = 0`.
Therefore `b = 0` and `Z(W) = Z(A) = C`, dimension 2.

**Nucleus.** The 16 explicit vectors `c` and `cU`, with `c` running over the eight nuclear basis elements `(p,q,0)` of
`A`, are verified to be nuclear on all basis pairs. The GF(p) nucleus Gram rank is 112 on the 128-dimensional space, so the
rational nucleus has dimension **at most** 16; with 16 explicit nuclear vectors it is **exactly** 16 and equals
`Nuc_r(A) ⊕ Nuc_r(A)U`.

**Ideals.** The ideals generated by `1` and by `U` both have dimension 128, so they are the whole algebra. Since `α` is an
outer automorphism of the simple algebra `A` (it acts non-trivially on the `O` factor and trivially on `C ⊗ H`), the
crossed product is simple; the exact sample is consistent with this. Status: `PROVED_UNDER_ASSUMPTIONS` for simplicity
(outer `α`), `EXACT_FINITE` for the sampled ideals.

### T891–T893 — no new weak singlets and the module escape — PROVED

Every unital left `W`-module restricts to a unital left `A`-module along `A ⊂ W`, hence to a unital left `C ⊗ H`-module
(the unit is the same). Since `C ⊗ H ≅ M₂(C)` is associative and simple, every such module is a multiple of the simple
module `C²`; `H ⊂ C ⊗ H` acts freely on `C²`, so the module is H-free and has no `H`-fixed vector. Therefore:
* `W` adds **no weak singlets**;
* no module-level construction over `W` can produce an `H`-singlet;
* the Two-Tier extension does not escape the weak-singlet obstruction. Status: `NO_GO` for the module-level escape,
  foundation-independent (it uses only `H` being a division algebra).

## 4. Generations (T886, T887)

### T886 — no central idempotents, no generation decomposition — PROVED / NO_GO

`Z(A) = C` is a field. An idempotent `x = a + b i_C` satisfies `b(2a−1) = 0` and `a² − b² = a`. If `b = 0`, then
`a ∈ {0,1}`; if `a = 1/2`, then `b² = −1/4`, impossible over `R`. Hence the only central idempotents are `0` and `1`.
There is no non-trivial decomposition `A = A₁ ⊕ A₂` into two-sided ideals, so there is no algebra-level generation
multiplicity.
The group `μ₃` of cube roots of unity lies in `Z(A) = C`, but it acts on every module by a **global scalar phase**; it
produces no degeneracy and no generation label.
Status: `NO_GO` for deriving three generations from central idempotents or from `μ₃ ⊂ Z(A)`.

### T887 — the weak multiplicity is not a generation multiplicity — PROVED

The factor `2` in `A_left ≅ 2(C² ⊗ O)` is the number of columns of `M₂(C)`, i.e. the left-regular multiplicity of the
unique simple `C ⊗ H`-module; it is not a family index. The gradings `Γ_u` split `A` into `X₊ ⊕ X₋` with
`X₊ ≅ X₋ ≅ C² ⊗ O`, so they also do not produce a chiral or family distinction. Status: `PROVED` (module
classification) + `NO_GO` (generations).

## 5. The "#18 ultimate priority": a chiral weak representation

**Question.** Can the native CDT + DA/O data give a chiral weak representation, i.e. a complex `SU(2)` doublet carrying a
non-trivial chirality projector?

**Answer: NO_GO at the present level; the obstruction is exact and structural.**

What is available natively:
* the weak `SU(2)_H` acting by left multiplication on the doublet `C² ⊂ C ⊗ H`;
* two weak doublets and zero singlets in `A_left`;
* a 2-sphere of self-adjoint involutions `Γ_u = R_{i_C u}` commuting with the whole left action.

What is missing for chirality:
* `Γ_u` commutes with `SU(2)_H`, so `X₊` and `X₋` are isomorphic `C ⊗ H`-modules. A projector that commutes with the
  gauge action cannot distinguish left from right; it only gives a real grading of a vector-like doublet.
* A genuinely chiral weak action would need a complex structure `J` on the doublet that is **not** `SU(2)`-invariant, or a
  weak-breaking grading, or a different real form of the carrier. None of these is native data; supplying one would be an
  extra axiom, not a derivation.
* The Two-Tier crossed product does not help: every unital `W`-module is H-free (T891–T893), so it has no singlets and no
  chiral pair.

Hence the honest status is: **`NO_GO` for a chiral weak representation from `Γ_u` and the native left action alone;
`OPEN` for a construction that adds a weak-breaking structure and proves it is forced by CDT/DA/O data.**
This is the highest-value bottleneck and the subject of the next session.

## 6. What was computed exactly, and by what

| Claim | Java certificate | Independent Python control |
|---|---|---|
| `dim Nuc_r(A) = 8`, `Z(A) = 2`, `comm(L_A) = 8` | `native-carrier-chirality-certificate` rows 1 | `right_nucleus`, `centre`, `commutant_via_nucleus` on Cayley–Dickson tables |
| `A = Ae ⊕ Af`, `Ae` left not right, `Fix(L_k)=0` | row 2 | exact GF(p) spans of `L_x(e)` |
| `Γ_u` involution, commutes, `X± = 32`, rank_H 8 | row 3 | exact matrix identities and trace |
| `α` automorphism, fixes `H`, negates `H⊥`, anticommutes | row 4 | all 64 products on the Cayley–Dickson table |
| Jacobi defect `144`, gauge `48/24/23`, B−L `−3` | rows 4–5 | exact commutators, tensor centralisers, traces |
| `W` even/odd, `U²=1`, `α`-twist, `Nuc=16`, `Z=2`, no new singlets | `dixon-module-escape-certificate` | exact nuclearity of 16 vectors, GF(p) Gram rank 112, centre rank 126 |

The Java carrier is the **native soldered** algebra; the Python control is the **Cayley–Dickson** algebra. The agreement of
basis-independent invariants is a genuine cross-model check, not a shared implementation.

## 7. Not proved / open

* A chiral weak action (T887 / #18): `NO_GO` from `Γ_u`, `OPEN` with extra structure.
* Three generations: `NO_GO` from central idempotents and `μ₃`.
* Hypercharge beyond the B−L ray; `Y_C`; Higgs rank and uniqueness.
* The full derivation algebra `Der(A)` (only the compact 17-dimensional part is certified).
* Module-level Two-Tier colour; the identification of the native `C`, `H` with the DA/O factors at the level of
  representation categories.
* CST/CFS native `S_sol`; the construction-swap certificates; crystallographic groupoid/aperiodic refinement.
