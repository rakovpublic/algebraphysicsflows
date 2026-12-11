# Session 37 — T919–T928 mathematical results

> Session38 correction (2026-12-11): this is committed historical Session37 work from b17c5c0, now in f71d2e8; do not reapply. T920 is corrected substantively below. The source certificate uses external complexification, not the native I-polarised carrier. See TASK925_PLUS_MATHEMATICAL_RESULTS.md for the independent audit and stronger central-grading no-go.

**Standard Model: NOT_DERIVED. P1–P6: OPEN. Physical gates: 0/36.**

All results below are exact finite computations over Q (or over the stated real/complex
form). `PROVEN` means a complete argument is given. Where a registered operation or the
independent Python control checks the stated finite identities, this is stated
explicitly. `OPEN` means no derivation is claimed. Nothing here is promoted to a physical
derivation.

Notation is inherited from Session 36 (`TASK911_PLUS_MATHEMATICAL_RESULTS.md`):

* `E_ε = R ⊕ Λ²_ε V ⊕ V`, `dim_R E_ε = 8`, with the soldered product `μ_ε`.
* `d_a = lift(Ω^{−ε}_a)`, `d̄_a = lift(Ω^{ε}_a)` (the two halves of the derivation algebra).
* `n = e_4` (the fold vector), `su3_n = Stab(Der(μ_ε), n)`, `dim su3_n = 8`.
* `α = diag(1,1,1,1,−1,−1,−1,−1)`, `Γ = α ⊗ 1`, `I = 1 ⊗ sL_n`.
* The separate-slot carrier is `M = E_ε ⊗_R (E_ε, s·L_n)`; `dim_R M = 64`.

Throughout, `L_x` denotes left multiplication by `x ∈ E_ε` in the soldered algebra.

---

## T919 — Real structure and finite-Dirac obstruction on the literal carrier

**Status: PROVEN (no-go) + EXACT_FINITE + MACHINE_TESTED + INDEPENDENTLY_CHECKED.**

### T919.1 The native algebra and its commutant

Let
```
B1 = <d_a, d̄_a>_(a=1,2,3)  ⊂ End_R(E_ε)      (unital)
B2 = <su3_n>                 ⊂ End_R(E_ε)      (unital)
A  = B1 ⊗ B2                 ⊂ End_R(M)        (unital)
```
acting on `M = E_ε ⊗ E_ε` by `b1 ⊗ b2`.

**Theorem (exact dimensions).** For both `ε = ±1` and both `s = ±1`:
```
dim B1 = 26,   dim B1′ = 3,
dim B2 = 19,   dim B2′ = 6,
dim A  = 26·19 = 494,   dim A′ = 3·6 = 18.
```
*Proof.* Direct exact closure and commutant computation. The unital closure of
`{d_a, d̄_a}` has 26 elements and its commutant is 3-dimensional; the unital closure of
`su3_n` has 19 elements and its commutant is 6-dimensional. For commuting tensor
factors the commutant is `A′ = B1′ ⊗ B2′` (T911.2 lemma), so `dim A′ = 18`. Both
factors are noncommutative (explicit nonzero brackets exist). The tensor action is faithful:
`B1 → End_R(E)` and `B2 → End_R(E)` are injective, hence so is their tensor product
`B1 ⊗ B2 → End_R(E) ⊗ End_R(E) ≅ End_R(E ⊗ E)` over the field `R`. Therefore
`dim π(A) = dim A = 494`, and the dimension argument in T919.2 applies to the represented
algebra itself, not merely to an abstract tensor product. ∎

The numbers `dim B1′ = 3` and `dim B2′ = 6` agree with T911.2's `End(d,d̄,α) = 3` and
`End(su3_n) = 6`; the `α` and `L_n` were not included in `A`.

### T919.2 No real structure satisfies order zero

A real structure on `M_C` is an antiunitary `J = U∘conj` with `U` unitary. The
order-zero condition is
```
[π(a), Jπ(b)J^{-1}] = 0      for all a,b ∈ A.
```
It forces `Jπ(A)J^{-1} ⊆ π(A)′`. On the faithful **external complexification** `M_C=M tensor_R C` and `A_C`,
anti-linear conjugation preserves complex dimensions, so `dim_C Jπ(A_C)J^{-1}=494`.
This is not the native 32-complex-dimensional I-polarisation (see Session 38).

**Theorem (no-go).** For every `U`, `dim A = 494 > 18 = dim A′`. Hence no antiunitary
`J` satisfies order zero on the literal T911 carrier with the full native algebra `A`.

*Proof.* `Jπ(A)J^{-1} ⊆ A′` gives `dim A ≤ dim A′`, contradicting `494 > 18`. ∎

**Corollary.** Neither the KO-0 structure `(J,Γ)` nor the KO-6 structure `(J,Γ′)` of
T911.4 is a real spectral triple: T911.4 established only the sign patterns, not
order zero. The first-order condition, left OPEN in T911.4, cannot be reached on this
carrier because its prerequisite order-zero already fails.

### T919.3 The two native candidates fail concretely

**J_C = conj.** `J_C π(b) J_C^{-1} = π(b)` because the native matrices are real.
Order zero becomes `[π(a),π(b)] = 0`, false. Witnesses:
```
[d_i, d_j] ≠ 0  inside B1   (4 nonzero entries for the first witness),
[s_a, s_b] ≠ 0  inside B2   (4 nonzero entries for the first witness).
```
Signs: `J_C Γ J_C^{-1} = Γ` (KO-0) and `J_C Γ′ J_C^{-1} = −Γ′` (KO-6), reproducing
T911.4 — but the representation is not a spectral triple.

**J_S = swap∘conj.** The swap `S(v⊗w) = w⊗v` is real and `S² = 1`. Order zero would
require `[d_i, su3_k] = 0`, because `J_S (1⊗s) J_S^{-1} = s⊗1`. It fails:
```
[d_0, su3_0] ≠ 0   (4 nonzero entries).
```
In addition `J_S Γ J_S^{-1} = 1⊗α`, which is neither `Γ = α⊗1` nor `−Γ`. Hence
`(J_S,Γ)` has no KO sign at all. On the colour factor `1⊗B2` alone, `J_S` *does*
satisfy order zero (`[1⊗b, b′⊗1] = 0`), but then the grading is incompatible, so no
graded real spectral triple results.

### T919.4 The canonical soldered Dirac

Define
```
D_cl = Σ_{i=0}^{3} L_{v_i} ⊗ L_{v_i},
```
where `{v_i}` is the orthonormal basis of `V ⊂ E_ε`. This is the canonical operator built
from the metric and the two slots without extra data.

**Theorem (exact properties).**
```
D_cl* = D_cl,   {D_cl, Γ} = 0,
D_cl² (D_cl² − 4)(D_cl² − 16) = 0,
rank D_cl = 40,   dim ker D_cl = 24,
tr D_cl² = 256,  tr D_cl⁴ = 2560,  tr D_cl⁶ = 34816,  tr D_cl⁸ = 532480.
```
The finite graded index with respect to `Γ` is
```
index(D_cl) = dim ker(D_cl|H_+) − dim ker(D_cl|H_-) = 12 − 12 = 0,
```
and `rank(D_cl : H_+ → H_-) = 20`.

`D_cl` is *not* a Dirac operator for the native algebra:
```
[D_cl, I] ≠ 0,
[[D_cl, 1⊗su3_0], su3_0⊗1] ≠ 0   (128 nonzero entries).
```
The first-order failure is an independently checked witness; an order-zero no-go by
itself does not imply that any particular nested commutator is nonzero.

*Proof.* All statements are exact matrix identities on 64×64 rational matrices. ∎

### T919 verdict

* The literal T911 carrier `M` with the full native algebra **cannot** be upgraded to a
  real spectral triple: order zero fails for every antiunitary `J` (T919.2).
* The first-order condition of T911.4 is therefore settled **negatively** on this
  carrier. No `D_F` exists there.
* A genuine `D_F` requires a different Hilbert space: a doubled carrier that carries the
  opposite algebra, or a separately declared algebra restriction. Identical doubling still fails; Session38 also proves the inherited central-grading obstruction. This is a new
  problem, **T925**.
* This is a no-go, not a physical result. It does not say the Standard Model is
  unreachable; it says the present 64-dimensional separate-slot representation is too
  small to accommodate order zero for the full native algebra.

---

## T920 — No globally fixed GF3 axis from the fold stabilizer (corrected Session 38)

**Status: PROVEN at the fixed-line scope; the stronger equivariant-map assertion in the original Session 37 text is FALSIFIED (Session 38, 2026-12-11).**

Let `so(4)` act on `V = R⁴`, let `n = e_0`, and let `so(3) = Stab(so(4), n)`
(`dim = 3`). The stabiliser acts on `Λ²_ε` (dimension 3).

**Theorem.**
```
dim so(4) = 6,   dim Stab(so(4),n) = 3,
the representation so(3) → End(Λ²_ε) has commutant = R·1  (dim 1),
the Casimir is −2·1,
the orbit of a generic vector spans `Λ²_ε` (rank 3), so the generic orbit is the whole
sphere,
```
for both `ε = ±1`. Consequently:

1. The representation is irreducible, so there is **no invariant line**.
2. Every equivariant *linear endomorphism* is scalar. However, `f(x)=R x` is a
   **nonconstant SO(3)-equivariant map** from the sphere to projective space:
   `f(gx)=g f(x)`. Transitivity does not imply constancy. An equivariant map
   `SO(3)/SO(2) -> RP²` is determined by an SO(2)-fixed line; only the polar axis is
   fixed, so projectivisation is the unique such map. This requires a supplied vector
   on the domain sphere, which `(V,g,orientation,n)` alone does not select.
3. A transverse vector `t ∈ V` (independent of `n`) selects the line `n ∧ t`. In the
   `Ω^ε`-basis its self-dual components are `(1/2)e_a` for `t = e_a` (`a = 1,2,3`).
   But `t` is **not** native data (T910), so this does not select a native axis.

**Corrected corollary.** GF3 remains OPEN. The tuple `(V,g,orientation,n)` alone has
SO(3) isotropy and no fixed projective axis. A supplied transverse line permits an
equivariant construction; richer CDT/refinement data require their own isotropy audit
(T926). No no-go for all enriched native data is claimed. The reported rank 3 is the
span of `{x, so(3)x}`, not the tangent-orbit rank (which is 2).

---

## T921 — Finite graded index of the soldered Dirac (P2/P5 transfer)

**Status: EXACT_FINITE, scoped. Continuum and native inner product remain OPEN.**

T919.4 gives an exact finite index `index(D_cl) = 0` with kernel split `12 + 12`. The
computation uses only the native metric and the two tensor slots, so it is invariant
under the T915 orientation transport (which is an algebra isomorphism and does not use
orientation for the finite dimension count). It does **not** provide:

* a native Whitney/Regge inner product,
* a sum over triangulations,
* a continuum index.

Those remain OPEN. The value `0` is a property of the finite soldered candidate, not a
physical prediction.

---

## T922 — CFS mirror compatibility (P3/P6)

**Status: PROVEN (small), exact.**

The CFS mirror is `J_C = complex conjugation` (T916). It commutes with the real swap `S`
(`S` is real), hence with `J_S = S∘conj`. Therefore the T919 order-zero no-go is
mirror-invariant: the failure of `J_C` and of `J_S` is not an orientation artefact. The
mirror does not repair the carrier. No KO dimension is selected (unchanged from T916).

---

## T923 — Anomaly complex and the carrier obstruction (BV/CE)

**Status: structural, exact finite. BV descent remains OPEN.**

T913's anomaly map is computed from the six `Γ`-weighted block traces
`tr_C(Γ P_k C_w)`, etc. It therefore factors through the 6-dimensional block algebra
`C⁶ = span{P_0,…,P_5}`, not through the off-diagonal carrier `M`. The T919 no-go is
about the off-diagonal real structure and does not invalidate the T913 anomaly
equations, which are block-diagonal. Concretely:

* the anomaly coefficients depend only on `k = 0..5`;
* the GF1 locus (rational nodal cubic) and the GF1+ two rays are unchanged;
* the global kernel remains `Z₆`.

A genuine BV/CE descent would have to be formulated on `C⁶` (and on the gauge Lie
algebra acting there), not on `M`. That is **T927**, and it is OPEN.

---

## T924 — Dixon Θ-real modules (P4)

**Status: carried forward, no new theorem. T914 stands.**

The T919 no-go is a statement about `M = E⊗E` (64 real dimensions). The Dixon fold of
T914 lives on `W = (C⊗H⊗O) ⋊_α Z₂` and its idempotent is module-level. The fold does
not use the swap real structure of `M`, and `Θ = conj_C ∘ α` preserves the fold. Hence
T914 is unaffected by T919. What is still missing is a `Θ`-real **module** structure on
the fold image with a compatible Dirac; that is **T928**, OPEN.

---

## T925–T928 — New genuine problems discovered in this session

**T925 (P1).** Build a doubled Hilbert space `H = M ⊕ M` (or `M ⊗ C²`) carrying both
`π(A)` and the opposite algebra `π(A)^op`, with an antiunitary `J` of KO-6 type
(`J² = −1`, `JD = DJ`, `JΓ = −ΓJ`), and construct a self-adjoint odd `D_F` satisfying
order zero and first order. Determine the moduli space of such `D_F` exactly. The
present no-go rules out the undoubled literal carrier and motivates the doubled
construction; it does not by itself prove that doubling is necessary.

**T926 (P1, GF3).** Characterise which additional native data can supply the transverse
vector `t` whose existence selects an axis (T920.3), or prove that no native datum can.
Candidate data: a second fold direction, a metric-distinguished 2-plane, or a
`Z₂`-grading of `V`.

**T927 (P2/P3/P5/P6, BV/CE).** Formulate the anomaly/BV descent on the block algebra
`C⁶` (T923) with the correct Chevalley–Eilenberg differential and compute `H⁰`, `H¹`,
`H²`. Check whether the `Z₆` kernel survives.

**T928 (P4).** Construct a `Θ`-real module over the T914 fold with a compatible finite
Dirac, and determine whether the fold image admits a KO-6 real structure.

---

## Summary of statuses

| Task | Path | Statement | Status |
|---|---|---|---|
| T919 | P1 | No real structure / finite Dirac on the literal T911 carrier | PROVEN no-go, exact |
| T920 | P1 | No globally fixed axis; projectivisation is nonconstant equivariant | PROVEN at corrected scope |
| T921 | P2/P5 | Finite graded index of `D_cl` is 0, kernel 12+12 | EXACT_FINITE (scoped) |
| T922 | P3/P6 | Mirror commutes with swap; no-go is mirror-invariant | PROVEN (small) |
| T923 | anomaly | Anomaly map factors through `C⁶`; T913 unchanged | structural, exact |
| T924 | P4 | T914 unaffected by T919; Θ-real module OPEN | carried, OPEN |
| T925 | P1 | Doubled-carrier Dirac | OPEN (new) |
| T926 | P1 | Native source of the GF3 transverse datum | OPEN (new) |
| T927 | BV/CE | Descent on the block algebra `C⁶` | OPEN (new) |
| T928 | P4 | Θ-real module with Dirac | OPEN (new) |

**SM remains NOT_DERIVED. P1–P6 remain OPEN. Gates 0/36.**
