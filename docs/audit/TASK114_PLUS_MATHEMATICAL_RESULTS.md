# CCDR → SM campaign: Tasks114–118

**Input:** live `ccdr-derivation-audit` HEAD `d4fa528c1b65fd9d64ba6c039a52ab5bfc40c2d4` (2026-12-08), which commits Tasks108–112. Task113, delivered uncommitted last session against `a4642d09`, was re-applied as a purely additive delta. The Tasks108–112 sources in `d4fa528` are byte-identical to the session-13 versions; see `TASK114_PLUS_SOURCE_AUDIT.md`.

**Status:** the Standard Model is **not** derived and all six paths remain **OPEN**. This session's main results are no-go theorems with explicit hypotheses. They state exactly what any chiral construction on these foundations has to supply.

Proof grades: P2 = exact finite computation; P3 = restricted analytic model; P4 = theorem with stated hypotheses; P5 = native implementation with passing JUnit tests and independent controls. A P5 label does not make a result a physical derivation.

| Task | Path(s) | Result | Grade |
|---|---|---|---|
| 114 | P1 (shared with P4 under stated hypotheses) | Chiral-index rigidity under arbitrary, including non-flat, transport; isotypic index law; CDT cylinder ⇒ fully vector-like | P4 theorem; P5 for the native non-flat colour certificate |
| 115 | P1, P4 | On-site index law with degree-dependent fibres; refinement stability forces uniform fibres | P4 + P5 |
| 116 | Dixon nine-frame | NOT attempted this session (remains Task116) | — |
| 117 | P2, P5 | 2D (sprinkling) orders realise every sphere; E[χ]=1−L_N(1); index not self-averaging | P4 (sphere and expectation), P2 (exhaustive N≤6), numerical (fluctuations) |
| 118 | P3, P6 | Complex-conjugation mirror symmetry of the actual CFS action; orientation datum is odd and never selected; known minimisers are achiral | P4 (general n), P5 (n=1) |

---

## 1. Task114 (P1): chiral index under non-flat octonion transport

### 1.1 Setting and definitions

- `K` is a finite cell complex. Here it is the native CDT strip `FiniteCausalTriangulation`: either a disk `fromLayers`, or the periodic-slice cylinder S¹×[0,T] `fromPeriodicLayers`. `n_k` is the number of k-cells, and χ(K)=n₀−n₁+n₂.
- The fibre `W` is a finite-dimensional real vector space; for DA/O, W=O(ℚ)≅ℚ⁸. The cochain space is C=⊕ₖ Cᵏ⊗W, with grading Γ=(−1)ᵏ (cochain-degree parity). The positive-definite inner product is the standard one on cells times the octonion norm.
- A **transport** is any assignment of linear maps to (cell, face) incidences. The twisted coboundary d_∇ is the incidence matrix with blocks s·T, where s=±1 is the incidence sign and T the transport block. We do **not** require d_∇²=0, so non-flat transport is allowed.
- D is any operator on C that is Γ-odd and symmetric. In the Γ-eigenbasis this means D=[[0,Aᵀ],[A,0]] with A:C_ev→C_odd, where C_ev=(C⁰⊕C²)⊗W and C_odd=C¹⊗W. The twisted Hodge–Dirac operator is D=d_∇+d_∇ᵀ, which gives A=[d0_∇ | d1_∇ᵀ].

### 1.2 Theorem 114.1 (index rigidity), P4

For every Γ-odd symmetric D on C:

  dim ker D|_ev − dim ker D|_odd = dim W · χ(K).

**Proof.**
1. Because D is Γ-odd, ker D = ker A ⊕ ker Aᵀ, with ker A ⊂ C_ev and ker Aᵀ ⊂ C_odd.
2. By rank–nullity, dim ker A = dim C_ev − rank A and dim ker Aᵀ = dim C_odd − rank A, since row rank equals column rank.
3. Subtracting gives dim C_ev − dim C_odd = dim W·(n₀+n₂−n₁) = dim W·χ. ∎

Nothing in the proof uses the transport, flatness, the face rule, or the presence of Γ-odd mass or Yukawa blocks. Transport can only add or remove vector-like (even, odd) pairs of zero modes.

### 1.3 Theorem 114.2 (isotypic index law), P4

**Hypotheses.**
- A compact group G acts on C by Γ-even orthogonal operators that commute with D.
- The action is **on-site**: the representation on Cᵏ⊗W is isomorphic to nₖ copies of a G-representation Wₖ. This holds whenever each cell carries a conjugate of Wₖ, so local gauge frames are allowed.

Let π be an irreducible real G-representation with commuting division algebra 𝔻_π=End_G(π)∈{ℝ,ℂ,ℍ}, and let m_k(π)=dim_𝔻 Hom_G(π,Wₖ). Then:

  ind_π := dim_𝔻 Hom_G(π,ker A) − dim_𝔻 Hom_G(π,ker Aᵀ) = Σₖ (−1)ᵏ nₖ mₖ(π).

**Proof.**
1. A is G-equivariant, so it induces an 𝔻_π-linear map A_π: Hom_G(π,C_ev)→Hom_G(π,C_odd).
2. By Schur's lemma, Hom_G(π,ker A)=ker A_π. Because the action is orthogonal, the adjoint A_πᵀ corresponds to Aᵀ, so Hom_G(π,ker Aᵀ)=ker A_πᵀ.
3. Rank–nullity over the division algebra 𝔻_π gives ind_π = dim Hom_G(π,C_ev) − dim Hom_G(π,C_odd) = Σₖ(−1)ᵏ nₖ mₖ(π). ∎

**Corollary 114.3 (uniform fibre).** If W_k=W for every k, then ind_π=χ(K)·m_W(π). Equivalently, the virtual index representation is [ker A]−[ker Aᵀ] = χ(K)·[W] in the representation ring R(G).

- **CDT cylinder.** The CDT topology S¹×[0,T] has χ=0, so **every** on-site symmetry has zero index in every irrep, for every transport, flat or not. The chiral-kernel content of the native P1 construction is therefore identically vector-like. This strengthens Task113, which covered only flat links.
- **Disk.** χ=1 gives index [W]: the chiral content is the inserted fibre, not something derived. For W=O with colour/J, [W]=[1]+[3], with no SU(2) content.

**Corollary 114.4 (SM pattern), P4.**

*Hypothesis (Dirac convention):* D is J-linear and J commutes with Γ. This holds in the native model because J=R_u acts fibrewise and does not depend on degree. Left- and right-handed zero modes are then compared as J-complex G-representations.

One SM generation has virtual index

  [(3,2)_{1/6}] + [(1,2)_{−1/2}] − [(3,1)_{2/3}] − [(3,1)_{−1/3}] − [(1,1)_{−1}] (− [(1,1)_0] if ν_R is included).

This has coefficients of both signs. A uniform fibre gives χ·[W] with W a genuine representation, so every coefficient has the sign of χ. No complex, transport, or uniform fibre can produce the SM pattern under this hypothesis.

*Escape routes, all OPEN (P0):*
- (a) a complex structure that is Γ-odd on the odd sector, i.e. an all-left convention; the native R_u is not of this type;
- (b) a grading other than cochain parity, which needs a genuine spin structure (Task108 showed that graph-spin lifts are not one);
- (c) non-on-site symmetries, such as Kähler–Dirac "taste" rotations, which act across cells;
- (d) degree-dependent fibres (§2).

### 1.4 Native certificate (P5): `CCDRFinitePath.octonion-cdt-twisted-chiral-index-certificate`

The transports are rational Cayley transforms U=(I+X/2)(I−X/2)⁻¹ of two **non-commuting** colour generators X₁,X₂, taken from the colour/J centraliser of the actual octonion action (the same generators as Task113). They are verified exactly to be orthogonal, to commute with J=R_u, and to fix e₀ and u. The checked values are ‖[X₁,X₂]‖²=4 and ‖[U₁,U₂]‖²=1536/625. The edge/face assignment is **selected input data**, not a derived connection. The checked flag d1_∇d0_∇≠0 confirms the transport is non-flat.

| Strip | V,E,F,χ | Flat kernel (ev,odd) | Twisted kernel (ev,odd) | Singlet span(e₀,u) | Triplet (6-dim) |
|---|---|---|---|---|---|
| cylinder [3,3] | 6,12,6,0 | (8,8) | (2,2) | (2,2), index 0 | (0,0), index 0 |
| cylinder [3,4] | 7,14,7,0 | (8,8) | (2,2) | (2,2) | (0,0) |
| cylinder [3,3,3] | 9,21,12,0 | (8,8) | (2,2) | (2,2) | (0,0) |
| disk [2,2] | 4,5,2,1 | (8,0) | (8,0) | (2,0), index 2χ | (6,0), index 6χ |

Interpretation:
- Non-flat colour holonomy lifts the colour-triplet zero modes on the cylinder **in pairs**.
- The singlet pair survives because the transport fixes span(e₀,u).
- On the disk the index-8 zero modes are forced, and they carry both the singlet and the triplet with the **same** chirality.

Independent control: `tools/test_task114_independent.py` uses its own strips and **random** non-flat O(8) transports with numpy ranks, and gets ker_ev−ker_odd=8χ in every trial.

### 1.5 What Task114 does not show

It gives no gauge field dynamics, no derived connection, no spacetime spinor bundle, and no Weyl spectrum. It is a no-go for chirality from cochain parity plus on-site symmetry. It is not a no-go for P1 as a whole.

---

## 2. Task115 (P1, P4): degree-dependent fibres and refinement

### 2.1 Identity, P4 + P5

Let K be a pure 2-complex in which every edge lies in one or two triangles, and let E_∂ be the number of boundary edges. Then 3F=2E−E_∂ and V=χ+E−F, so

  ind_π = V m₀ − E m₁ + F m₂ = χ m₀ + ½F(m₀−3m₁+2m₂) + ½E_∂(m₀−m₁).

**Derivation.**
- Substituting V=χ+E−F gives ind=χm₀ + E(m₀−m₁) + F(m₂−m₀).
- Substituting E=(3F+E_∂)/2 gives ind=χm₀ + F(½m₀−³⁄₂m₁+m₂) + ½E_∂(m₀−m₁). ∎

The native certificate `CCDRFinitePath.cdt-on-site-index-law` checks the identity and the hypothesis 3F=2E−E_∂ exactly. It is tested on 7 strips × 6 fibre triples and controlled independently.

### 2.2 Theorem 115.1 (refinement stability ⇒ uniform fibre), P4

Native CDT strips refine the bulk (F) and the slice lengths (E_∂) independently at fixed χ. For example, cylinders [3,3]→[4,5] keep χ=0 and change E_∂ from 6 to 9. The index is independent of both iff m₀−3m₁+2m₂=0 and m₀=m₁, i.e. m₀=m₁=m₂. Then ind_π=χ m(π), and Corollary 114.3 applies; on the cylinder the index is 0.

Exact example: the fibre (3,1,0) is bulk-stable (3−3+0=0), but its index is χ·3+E_∂ — 6 on [3,3] and 9 on [4,5]. This is a boundary-localised (domain-wall-type) index that grows with slice length, so it is not a continuum invariant.

**Consequence for P1/P4.** Any refinement-stable chirality on native CDT must come from escape route (a), (b) or (c) of §1.3.

**Shared-hypothesis statement for P4.** Theorems 114.1, 114.2 and 115.1 depend only on the cell counts and on (W, G) being finite-dimensional. They hold verbatim for the 128-dimensional Dixon boundary carrier with any orthogonal transport. No DA/O module statement is transferred; only the counting identity is shared.

---

## 3. Task117 (P2, P5): order complexes of sprinkled causal sets

Here, at fixed fibre, the order complex Δ(C) has as its k-simplices the (k+1)-element chains. With chain-parity grading, Theorems 114.1–114.2 hold verbatim with nₖ=cₖ, the number of (k+1)-chains.

### 3.1 Two-dimensional orders realise every sphere, P4 + P5

`FiniteCausalSet.twoDimensionalOrder(p)` defines i≺j iff i<j and p(i)<p(j). This is a sprinkling into a 1+1 causal diamond in light-cone coordinates.

**Theorem 117.1.** The ordinal sum of k two-element antichains, realised by p=(1,0,3,2,…,2k−1,2k−2), has order complex homeomorphic to S^{k−1}.

**Proof.** Δ(P⊕Q)=Δ(P)∗Δ(Q) (join), because every chain of P⊕Q is a chain of P followed by a chain of Q. Then Δ(A₂)=S⁰, and the join of k copies of S⁰ is S^{k−1}. ∎

Exact Betti numbers (1,0,1) and (1,0,0,1), and f-vectors (6,12,8) and (8,24,32,16), are checked natively and independently. Hence χ∈{0,2}, and b_ev=2 occurs (S²). The Task113 cone theorem is preserved: any order with a global minimum or maximum, such as a diamond that includes its tips, is contractible.

### 3.2 Theorem 117.2 (expected Euler index), P4, exhaustively checked for N≤6 (P5 + Python)

For a uniformly random permutation order on N elements:

  E[χ(Δ)] = Σ_{j=1}^{N} (−1)^{j−1} C(N,j)/j! = 1 − L_N(1),

where L_N is the Laguerre polynomial.

**Proof.** χ=Σ_{j≥1}(−1)^{j−1}c_{j−1}. A fixed j-subset is a chain iff its p-values are increasing, which has probability 1/j!. Linearity of expectation gives E[c_{j−1}]=C(N,j)/j!. ∎

Exact values are E[χ]=4873/5760≈0.846 (N=8) and 3133963/6220800≈0.504 (N=12); numerically, 0.758 (N=16) and 1.164 (N=20). By the Laguerre asymptotics, E[χ]→1 with an oscillating O(N^{−1/4}) correction.

### 3.3 Fluctuations (numerical, seeded; `docs/audit/evidence/task114/sprinkling-euler-stats.json`)

| N | trials | mean χ | SD χ | range | P(b_ev≥2 or b_odd≥2) | max homology degree |
|---|---|---|---|---|---|---|
| 8 | 200 | 0.915 | 1.12 | [−3,5] | 0.39 | 2 |
| 12 | 200 | 0.42 | 1.64 | [−7,7] | 0.485 | 2 |
| 16 | 200 | 0.76 | 2.18 | [−6,9] | 0.605 | 3 |
| 20 | 80 | 1.15 | 2.88 | [−5,17] | 0.675 | 3 |

The sample means agree with Theorem 117.2 to within standard error. χ is computed exactly; the Betti numbers use ranks mod 2³¹−1, which are upper bounds for the rational Betti numbers.

**Conclusion (P2/P5).**
- The chain-parity index ind_π=χ(Δ)m(π) is either fixed trivially to m(π) by the diamond tips (a cone), or random.
- Its standard deviation grows with N, so it is not self-averaging. That growth is numerical evidence, not a theorem.
- Degree-dependent fibres make things worse: the E[cₖ] are polynomials in N of different degrees.

The CST order complex therefore yields no refinement-stable chiral index. The Task113 capacity b_ev≥2 is generic but random. A CST-native Dirac operator that is not of chain-parity type remains OPEN.

---

## 4. Task118 (P3, P6): mirror symmetry of the actual CFS action

### 4.1 Theorem 118.1, P4 (any spin dimension n)

Let ρ be a CFS measure supported on self-adjoint operators of rank ≤2n, and let x↦x̄ be complex conjugation in a fixed basis (antiunitary). Then the Lagrangian L(x,y), the boundedness functional |xy|², the trace constraint, and hence the action S, the functional B and every scalar jet (gradient, Hessian, KKT residuals) are invariant under ρ↦ρ̄. The oriented triple invariant Im tr(xyz) changes sign.

**Proof.**
1. x̄ȳ is the complex conjugate of xy, so its eigenvalues are complex conjugates of those of xy, with the same moduli. L and |xy| depend only on these moduli, and tr x̄ = tr x.
2. On the other hand tr(x̄ȳz̄) is the complex conjugate of tr(xyz). ∎

**Corollary 118.2.**
- Every minimiser ρ has a mirror minimiser ρ̄ with the same action, so the CFS action never selects the sign of the orientation datum.
- For n=1 the Bloch identity Im tr(xyz)=2 v_x·(v_y×v_z) holds (checked exactly, triple by triple), and L depends only on (a, |v|, v·v′), so the symmetry is the full O(3), including reflections.
- The triple phase lost by the scalar Hessian (Task108) is exactly the odd part of this Z₂. It can be **carried** by a native datum (Im tr), but not **selected** by the action. This mirrors the P1 "unoriented axis" result of Task108.

### 4.2 Native certificate (P5): `CCDRFinitePath.cfs-hermitian-mirror-certificate`

| Measure | S=S(ρ̄) | triples with Im tr≠0 | Bloch identity | achiral (ρ̄=ρ as a weighted set) |
|---|---|---|---|---|
| six-axis rank-one minimum (V=T=1) | 1/6 | 48 | ✓ | yes |
| cyclic shell q=3/4 | 71/384 | 960 | ✓ | yes |
| mixed 18-point witness (17/21, 14/15) | 7081/42525 | 3456 | ✓ | yes |
| chiral test support {e_x,e_y,e_z}, a=|v|=½ | 1/4 | 6 | ✓ | **no** (6 sign flips) |

So every currently certified minimiser or competitor family is **achiral**: no orientation is even spontaneously chosen.

**P6 statement.** Theorem 118.1 concerns only the CFS layer and transfers to P6 verbatim. The Two-Tier boundary carrier is real (ℚ¹²⁸) and carries no intrinsic complex conjugation. Any orientation for P6 therefore has to come from an internal complex structure, which is unselected (Task110). No DA/O minimiser result is imported into P6.

---

## 5. Updated status of the derivation chain

| Arrow | Status after Task118 |
|---|---|
| foundations → spacetime | CDT strips are finite 1+1 only. CST Δ(C) topology is random (Task117). CFS finite measures. No continuum limit. **OPEN** |
| → native algebra/module | DA/O fibre O, Dixon 128 carrier; no selected module. **OPEN** |
| → chirality | **Obstructed** for cochain/chain parity with on-site symmetry: Ind=χ[W]. CDT cylinder gives 0; CST is random; CFS orientation is unselected (Z₂). Escape routes (a)–(c) OPEN |
| → gauge group | Conditional (SU3×SU2×U1)/Z₆ centraliser for a supplied pair (Task112), vector-like. **OPEN** |
| → Dirac/spectral, Higgs, Yukawa, RG, parameters | **OPEN** |

---

## 6. Not advanced this session

The following were not advanced this session; they are recorded, not hidden:
- Task116 (exact 13-dimensional nine-frame manifold / SDP);
- GFT, EPRL, TGFT-RG, tensor networks, SSM/LGT, RVM, AQN, Dark-Cone, geometry/compactification;
- all nine research directions.

Their latest status is in `TASK108_PLUS_MATHEMATICAL_RESULTS.md` and the TASK091/TASK100/TASK103 reports. The only layer touched here is the LGT/overlap ↔ SSM interface, through the index theorems: Theorem 115.1 is a finite Nielsen–Ninomiya-type statement for cochain discretisations.
