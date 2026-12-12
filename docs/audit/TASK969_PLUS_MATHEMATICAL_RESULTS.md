# Session 43 (T969–T980) — mathematical results

Input: branch HEAD `9daefed65e349ac98e21f77fe9b1d2683ddf7b87` (= the Session 42 work committed on `2e17be8`; source tree identical to the
local Session 42 commit `a7b6b65` apart from evidence files). Status: **SM NOT_DERIVED; P1–P6 OPEN; physical gates 0/36.**
Everything below is a finite algebraic statement about declared carriers. Standard-Model content appears only as a *supplied
comparison control* (§5). No physical identification is made.

Carriers are read from the actual tables: `SparseAlgebra.dixon()` (`T = Q(i) ⊗ H ⊗ O`, coordinate `16q + 2o + c`),
`SparseAlgebra.twoTier()` (`T ⋊ Z2`, 128), `SparseAlgebra.octonions()`. The Python controls rebuild every carrier from an
independent Cayley–Dickson model with a different coordinate order and different algorithms (§10).

| ID | Prompt tasks | Result | Status |
|---|---|---|---|
| T969 | 1, 2, 3 | ordinary vs alternative (flexible) order zero on O, C⊗O, H⊗O, Dixon, Two-Tier | PROVEN_AND_IMPLEMENTED |
| T970 | 4, 7, 14, 17, 20 | Dixon colour/weak lattice: `L_H` gives pure doublets, `ad_H` gives 1⊕3; commutants 96/60; chiral split is a choice on an Sp(1)_R orbit | PROVEN_AND_IMPLEMENTED |
| T975 | 30–34 | exact charge-family classifier; SM control (supplied); operator-derived Dixon family = union of three planes; no SM hypercharge on this carrier | PROVEN_AND_IMPLEMENTED (scoped no-go) / CONDITIONAL (SM uniqueness) |
| T971–T974 | 35–38 | triality algebra of the actual table; S3 of slot maps; g2 fixed part; O³ = 1 + complex pair; no generation count selected | PROVEN_AND_IMPLEMENTED (scoped no-go for selection) |
| T976 | 39 | simplex metric, barycentric data and Whitney mass from edge lengths | PROVEN_AND_IMPLEMENTED |
| T977 | 39, 41 | CDT Wick-rotation thresholds 1/4, 1/2, 7/12 derived; equilateral dihedral cos = 1/d, valences | PROVEN_AND_IMPLEMENTED (deficit part); spectral overlap gaps OPEN |
| T978 | 46, 47 | Benincasa–Dowker action and retarded operator; finite index always 0 | PROVEN_AND_IMPLEMENTED |
| T979 | 44, 45 | orientation of 2D orders: mirror isomorphism, realizers, orientation-reversing automorphisms | PROVEN_AND_IMPLEMENTED |
| T980 | 21, 25, 29 | reproduction audit of the 544 KO6 space, the S41 singlet space, T937 descent, and the historical 1⊕3 weak result | reproduced (§9) |

---

## 1. T969 — ordinary versus alternative order zero (Tasks 1–3)

**Lemma 1.1 (exact, any algebra).** `[L_a, R_b] x = a(xb) − (ax)b = −(a, x, b)` and `[R_a, L_b] x = (bx)a − b(xa) = (b, x, a)`.
So the ordinary order-zero defect of the regular bimodule *is* the associator. `D_ord = span{[L_a, R_b]}` has dimension equal to the
rank of the associator, read as a map `(a, b) ↦ (x ↦ (a, x, b))`. Ordinary order zero holds only on the left nucleus.

**Definition (alternative order zero, AOZ).** `[L_a, R_b] = [R_a, L_b]` for all `a, b`, i.e. `(a, x, b) + (b, x, a) = 0`. This is
the linearised flexible law; in characteristic ≠ 2 it is equivalent to flexibility `(a, x, a) = 0`.

* *Preserves:* the left/right exchange symmetry of the defect. On flexible algebras the whole associator survives in its
  antisymmetric outer part, so no information is discarded.
* *Relaxes:* the vanishing of the associator itself. AOZ does **not** imply ordinary order zero (on O, `D_ord = 21`, `D_alt = 0`).
* It is not tuned to any target: it is the unique linear identity in `{[L_a,R_b], [R_a,L_b]}` that holds on O.

**Theorem 1.2 (exact certificates, `alternative-order-zero-certificate`).**

| carrier | n | alternative | flexible | assoc. span | D_ord | D_alt | left nucleus | flexible nucleus |
|---|---|---|---|---|---|---|---|---|
| H | 4 | yes | yes | 0 | 0 | 0 | 4 | 4 |
| C⊗H | 8 | yes | yes | 0 | 0 | 0 | 8 | 8 |
| O | 8 | yes | yes | 7 | 21 | **0** | 1 | 8 |
| C⊗O | 16 | yes | yes | 14 | 42 | **0** | 2 | 16 |
| H⊗O | 32 | no | no | 28 | 336 | **126** | 4 | 4 |
| Dixon C⊗H⊗O | 64 | no | no | 56 | 672 | **252** | 8 | 8 |
| Two-Tier (C⊗H⊗O)⋊Z2 | 128 | no | no | 112 | 3840 | **1872** | 16 | 16 |

**Theorem 1.3 (AOZ fails on Dixon; proof).** Take `a = q ⊗ e_i`, `b = q' ⊗ e_j`, `x = 1 ⊗ e_k`. H is associative and O is
flexible with an alternating associator, so `(a,x,b) = qq' ⊗ (e_i,e_k,e_j)` and `(b,x,a) = q'q ⊗ (e_j,e_k,e_i) = −q'q ⊗ (e_i,e_k,e_j)`.
The sum is `[q, q'] ⊗ (e_i, e_k, e_j)`, which is nonzero for non-commuting `q, q'` and an associative-free triple `(i, k, j)`.
Hence every carrier containing H⊗O fails AOZ. The relaxation that rescues O and C⊗O does **not** rescue the Dixon or Two-Tier
carriers. The flexible nucleus collapses to the left nucleus there (C⊗H, dimension 8; 16 for Two-Tier).
*Scope:* regular bimodules of the actual tables. Nonregular modules (Task 5) are not covered.

## 2. T970 — Dixon colour/weak/abelian lattice (Tasks 4, 7, 14, 17, 20)

Everything is read off `T`: `O_T` (the coordinates `2o`), `Der(O_T)` solved from the table (dimension 14), colour =
`stab(e_u) ⊂ Der(O_T)` lifted to `T`, `L_q, R_q` = left/right multiplication by `e_{16q}`, `J = L_{e_1}`.
Certificate: `dixon-weak-colour-lattice-certificate [u]`. All statements were checked for `u = 3`; `u` is a parameter in 1..7.

**Theorem 2.1 (native weak doublets).** `{L_1, L_2, L_3}` closes to su(2), and its Killing-normalised Casimir has the single
eigenvalue 3/8 on all 64 real dimensions. Every vector lies in a doublet.
*Proof:* `L_q L_r = L_{qr}` (H is associative and lies in a tensor factor), so `L_H ≅ H` acting on `H ⊗ (C ⊗ O)`, which is 16
copies of the real 4-dim (= complex doublet) module.
The adjoint `ad_q = L_q − R_q` acts on H as derivations: `H = R1 ⊕ Im H`, giving 16 singlets + 48 (= 16 triplets); Casimir ratio 8/3.
**The historical "1 ⊕ 3" falsification is reproduced and is specific to the adjoint action.** The genuine left action is not a
twist and not inserted Pauli matrices: it is left multiplication by the native quaternion factor.

**Theorem 2.2 (compatibility).** Colour (su(3): dimension 8, compact, centreless, Casimir spectrum {0, λ} with 48-dim
non-singlet part) commutes exactly with `L_H`, `R_H` and `J`. `L_H` commutes with `R_H`. So `[su(3), su(2)_L] = 0` holds on the
actual module.
`dim_R Comm(colour + L_H) = 96`, its centre has dimension 3, and its skew centre has dimension **1**. That skew-central element
vanishes on the colour singlets: it is a baryon-number-like u(1), not a hypercharge candidate.

**Theorem 2.3 (chirality is a choice, not native).** For `q = 1, 2, 3`, `Γ_q = −J R_q` satisfies `Γ_q² = 1` and commutes with
colour, `L_H` and `J`. For `w = e_i + e_j`, `R_w` lies in the commutant, `R_w⁻¹ = −R_w/2`, and `R_w Γ_i R_w⁻¹ = Γ_j`. All six
ordered pairs were verified exactly. The chiral split is therefore one point of an Sp(1)_R orbit, and nothing on `T` distinguishes it.

**Theorem 2.4 (content of the chiral weak action).** With `Γ = Γ_3`, `P± = (1 ± Γ)/2` and `W = L_H P+` (closing to su(2)), the
complex content is
`P+ = 2(1,2) ⊕ (3,2) ⊕ (3̄,2)` and `P− = 4(1,1) ⊕ 2(3,1) ⊕ 2(3̄,1)`. Colour is vector-like and the SU(3)³ anomaly is 0.
`dim_R Comm(colour, W, Γ, J) = 60 = 2·Σ m²` and its skew centre has dimension 6: one u(1) per isotypic block, acting by a scalar
multiple of `J` (verified exactly). This is the **operator-derived abelian family**.

## 3. T975 — derived charge family (Tasks 30–34)

**Theorem 3.1 (`dixon-derived-charge-family`).** Restrict charges to the derived family (the span of the six skew-central
charge vectors, which is all of Q⁶) and impose the perturbative conditions [SU3]²U1, [SU2]²U1, grav²U1 and U1³. Then:
1. The linear conditions have rank 3. The solution space `V` has dimension 3 and forces `q[(1,2)+] = q[(1,1)−]`.
2. The cubic restricted to `V` factors over Q as `c·ℓ1ℓ2ℓ3` (status `HIGHER_THREE_PLANES`). This is a complete classification,
   because a nonzero cubic vanishing on three distinct hyperplanes through 0 is their product up to a constant.
3. The anomaly-free set is the union of three rational planes:
   * `{(0, b, −b, 0, e, −e)}`: a real plane (charge `q(3) = −q(3̄)` on each chirality, lepton blocks neutral);
   * two colour-type planes, spanned by `(3,−2,0,3,−2,0), (3,0,−2,3,0,−2)` and by `(3,0,−2,3,−2,0), (3,−2,0,3,0,−2)`, where the
     charge depends only on the colour block (up to the 3 ↔ 3̄ relabelling between P+ and P−).
   (Block order: `(1,2)+, (3,2)+, (3̄,2)+, (1,1)−, (3,1)−, (3̄,1)−`.)

**Corollary 3.2 (scoped no-go).** On `(T, colour = stab e_u, W = L_H P+, Γ = −J R_k)` no anomaly-free derived u(1) separates the
lepton doublet from the lepton singlets. The content is also not one SM generation (two singlet doublets, both quark doublets in
P+). **FALSIFIED:** "this carrier with this chiral split carries a Standard-Model generation with derived hypercharge."
Other carriers and other splits are not covered.

**Theorem 3.3 (classifier and supplied SM control).** `charge-family-classification` solves the linear system exactly (with
scalar charges as extra unknowns) and handles the cubic exactly: evaluated for dim V = 1, a factored binary cubic for dim V = 2,
and identically-zero or three-plane detection for dim V ≥ 3. It also reports SU(3)³ and the Witten parity. On the **supplied**
one-generation SM content (control only):

| constraints | dim V | cubic status | result |
|---|---|---|---|
| anomalies only | 2 | 3 rational rays | Y, Y with u_R↔d_R, and (0,0,1,−1,0) |
| + 3 Yukawas (H) | 1 | ray | unique Y = (1,−3,4,−2,−6) |
| + ν_R, 4 Dirac Yukawas | 2 | identically 0 | plane (Y, B−L = (1,−3,1,1,−3,−3)) |
| + Majorana on ν_R | 1 | ray | unique Y |

So hypercharge uniqueness is **CONDITIONAL** on the supplied content and couplings (these are known results, reproduced). The
Majorana channel is the selection rule that removes B−L. Nothing here derives the content.

## 4. T971–T974 — triality and generation scope (Tasks 35–38)

**Theorem 4.1 (`octonion-triality-certificate`).**
* `tri(O) = {(A,B,C) ∈ so(8)³ : A(xy) = B(x)y + xC(y)}` has dimension 28 on the actual table.
* Of the 48 slot maps (permutation p ∈ S3, conjugation flags), exactly one flag pattern per permutation preserves tri(O), giving an S3 action.
* The 3-cycle θ = (1,2,0; flags 101) satisfies θ³ = 1 and θ ≠ 1. It has a fixed subalgebra of dimension 14, equal to the
  diagonal Der(O) = g2, and `dim ker(θ² + θ + 1) = 14`.
* The three slot representations are pairwise inequivalent: the element with A = E12 − E21 has slot ranks (2, 8, 8), and the
  one with B = E12 − E21 has (8, 2, 8). So θ is outer.
* The intertwiner σ on O³ (σθ = θσ, σ³ = 1, commuting with g2) has a fixed space of dimension 8 and a non-trivial part of real dimension 16.

**Theorem 4.2 (no native generation count; scoped).**
1. For every n = 1..4, the cyclic shift of n diagonal copies commutes with so(8). Cyclic symmetry alone selects no n.
2. The intrinsic "3" is |Z3| ⊂ Out(so(8)) = S3. It permutes three *inequivalent* 8-dim modules, not three copies of one matter module.
3. Under the fixed g2, O³ = O ⊗ (1 ⊕ ω ⊕ ω̄). With the real structure this is one real summand plus a 16-dim complex pair, not
   three equivalent Z3-singlets.

So multiplicity 3 appears only if the matter module is *chosen* to be the sum of the three slots. **A threefold orbit is not
three generations. Task 38 remains OPEN**, with this scoped no-go for selection by triality or cyclic symmetry alone.

## 5. T976/T977 — CDT simplex geometry from edge lengths (Tasks 39, 41)

**Construction (`simplex-edge-whitney-certificate [d, l²…]`).** Squared edge lengths give the Gram metric
`G_ij = (l_0i² + l_0j² − l_ij²)/2` (any signature). The barycentric gradient Gram is `g = G⁻¹`, extended by `dλ_0 = −Σ dλ_i`. The
Whitney mass matrix is exact:
`M_(ij),(kl)/vol = [(1+δ_ik) g_jl − (1+δ_il) g_jk − (1+δ_jk) g_il + (1+δ_jl) g_ik] / ((d+1)(d+2))`.
Inertia comes from Descartes' rule on the real-rooted characteristic polynomial. The metric is therefore *derived* from edge
data and no longer supplied. Equilateral triangle: `g` has diagonal 4/3 and off-diagonal −2/3; `M/vol` has diagonal 5/9 and
off-diagonal ±1/9, positive definite. This is checked independently by explicit coordinates with the exact midpoint rule. A
Lorentzian triangle gives an indefinite Gram and Whitney matrix (1 negative eigenvalue).

**Theorem 5.1 (`cdt-wick-rotation-threshold [d, k]`).** Give a CDT (k, d+1−k) simplex spatial edges of length² 1 and timelike
edges of length² α. Every face Gram determinant is reconstructed exactly by Lagrange interpolation, and all are linear in α. The
simplex is a non-degenerate Euclidean simplex iff α exceeds:

| d | (k, d+1−k) | threshold |
|---|---|---|
| 2 | (1,2), (2,1) | 1/4 |
| 3 | (1,3), (3,1) | 1/3 |
| 3 | (2,2) | 1/2 |
| 4 | (1,4), (4,1) | 3/8 |
| 4 | (2,3), (3,2) | **7/12** |

The binding 4D constraint, α > 7/12, comes from the (3,2) face `(12α − 7)/16`. This reproduces the known CDT Wick-rotation
condition from edge data alone. The Lorentzian Gram (timelike length² −1) has exactly one negative direction in every case.

**Theorem 5.2 (equilateral deficits).** cos θ = 1/d exactly (rational certificate). For d ≥ 3, Niven's theorem shows θ/π is
irrational, so 2π/θ is never an integer: no flat equilateral hinge exists. The maximal positive-deficit valence is 5 (d = 3) and
4 (d = 4). These are double-precision certified with margin > 10⁻⁹; the irrationality is exact. *Spectral overlap gaps on
simplicial carriers (rest of Task 41): OPEN.*

## 6. T978 — Benincasa–Dowker action and operator (Tasks 46, 47)

Interval abundances `N_k` (pairs with exactly k elements strictly between) come from the existing interval machinery.
`S_2D = N − 2N0 + 4N1 − 2N2`, `S_4D = N − N0 + 9N1 − 16N2 + 8N3`, and the retarded operator is `B = −2I + 4L0 − 8L1 + 4L2`.

**Theorem 6.1.** For every finite causal set, B is lower triangular in any linear extension with constant diagonal −2. Hence
`char B = (x + 2)^N`, `B + 2I` is nilpotent, and `ker B = ker Bᵀ = 0`. The finite index of the odd operator
`[[0, B], [Bᵀ, 0]]` is **0** for every finite causal set. The retarded BD operator carries no finite index information (scoped no-go).
The symmetrised `B + Bᵀ` does carry inertia data (chain 5: (3−, 2+); diamond r = 2: (7−, 8+)).
Values: chain n (n ≥ 3) gives S_2D = n (proof: N0 = n−1, N1 = n−2, N2 = n−3). Antichain gives S = N. Lattice diamond r = 2 gives
`N_k = (20, 12, 12, 2)`, `S_2D = −1`, `S_4D = −73`.
*CDT comparison and continuum quantity (rest of Task 47): OPEN.* The diamond is a regular lattice, not a sprinkling, so no
continuum claim is made.

## 7. T979 — orientation of 2D orders (Tasks 44, 45)

**Theorem 7.1.** The spatial reflection (u, v) ↦ (v, u) maps C(p) isomorphically onto C(p⁻¹) through i ↦ p[i]. Every
order-invariant observable therefore takes equal values on a sprinkling and its mirror image: **causal order alone cannot recover
spatial orientation.** The minimal extra datum is an *ordered* realizer (L_u, L_v).
* Counterexample 1 (rigid prime order, p = 1302): 5 linear extensions, a unique realizer, trivial automorphism group. Orientation
  is exactly one bit (a Z2-torsor), and it is not determined by the order.
* Counterexample 2 (decomposable, p = 1032): 2 realizers and 4 automorphisms, one of which exchanges L_u and L_v. An orientation
  is not even a well-defined labelled datum.

The mirror isomorphism was verified for all 720 permutations of length 6 in Java and Python. An oriented CST fibre (Task 44)
therefore needs this supplied bit.

## 8. Six-path summary

* **P1 CDT-DA/O:** T976/T977 derive the simplex metric and Whitney data from CDT edge lengths, with the threshold α > 7/12. The
  T970 lattice gives native doublets on the DA/O module.
* **P2 CST-DA/O:** T978 (BD action/operator; index 0) and T979 (orientation needs one supplied bit).
* **P3 CFS-DA/O:** nothing new (OPEN).
* **P4 CDT-Two-Tier:** T969 (Two-Tier fails both ordinary and alternative order zero: 3840 and 1872).
* **P5/P6:** shared T969 statement only; nothing route-specific is new.

No causal-branch equivalence is claimed.

## 9. T980 — reproduction audit

| claim | where reproduced | result |
|---|---|---|
| 544-dim KO6 Dirac space (S41) | `Task935PlusSession41Test` (baseline Maven on 9daefed) | computed from constraints (moduli column = 544) |
| S41/S42 singlet space and K00 = C² | `Task935PlusSession41Test`, `Task941PlusSession42Test` | reproduced by the baseline run |
| historical weak "1 ⊕ 3" | T970 `ad_H` spectrum (16 + 48), independently in Python | reproduced; shown to be adjoint-specific |
| T937 abelian descent | existing tests in the baseline run | reproduced (no new claim) |

## 10. Independent controls (`tools/test_task969_plus_independent.py`)

The controls use a Cayley–Dickson model (coordinate `c·32 + q·8 + o`, different sign conventions). They check:
* AOZ ranks: floating rank on ± deduplicated rows.
* Der(O) and the colour stabiliser: SVD.
* Casimir spectra.
* Commutant dimensions 96 and 60: zero eigenvalues of `Σ ad_Gᵀ ad_G`, a method independent of the Java sparse exact solve.
* Classifier: sympy solve and sympy factorisation of the Dixon cubic, giving three linear factors.
* Triality: an 84-parameter SVD nullspace.
* CDT thresholds: sympy.
* Whitney matrix: explicit coordinates.
* BD and realizers: brute force.

## 11. Not reached (OPEN, exact frontier)

Tasks 5, 6, 8, 9, 10 (nonregular/split/twisted modules beyond T970; self-adjoint fibre; involution penalty; rational constituents),
11–13 (Two-Tier derivation algebra and metric-skew subalgebras; only T969 for Two-Tier), 15, 16, 18, 19 (CDT soldered carrier),
22–24 (no progress beyond the S42 C + L result), 26–28 (real-factor moduli, scalar extraction, fluctuations), 40, 42, 43 (spin-h
indices, spin transport, fold defects), and CFS A–G. See `SESSION43_REPORT_T969_PLUS.md` §J.
