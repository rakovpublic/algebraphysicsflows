# Session 46 — T1031–T1060 mathematical results

Input HEAD `1985d7a4a66b2cef7e751e7444fd6b0cb26dcb37` (remote `ccdr-derivation-audit`, = Session 45 source; see the provenance correction in
`docs/audit/TASK1031_PLUS_SOURCE_AUDIT.md`). Every number below is computed exactly by a registered operation (`CCDRFinitePath.*`) through a typed
`DAOModuleFlow` flow and asserted in `Task1031PlusSession46Test`; independent controls are in `tools/task1031_plus_controls.py`
(`tools/test_task1031_plus_independent.py`). Nothing here identifies a physical particle. **SM: NOT_DERIVED. P1–P6: OPEN.**

Common data. Slab = `CDTSimplicialSlab.cdt(sphere(3), 3, 5, 2)`: 20 top simplices, 45 shared tetrahedra (faces), causal type k = number of
vertices on the lower slice. Squared lengths: spacelike 1, timelike −α. At α = 3/4 every foliation-Wick metric g_E has det g_E ∈ Q²
(types 1, 4: 9/16; types 2, 3: 1), so every carrier Q_ε, O_ε (S45 T1024) is defined over Q. Field arithmetic uses the new exact
`MultiQuadraticNumber` (real multiquadratic fields Q(√d₁, …, √d_r), squarefree radical basis, exact inverse via Galois conjugates).

## §1 Transport across faces (T1033, T1035; Tasks 15, 42)

For a face F shared by σ and τ the Regge map T (identity on F, apex ↦ reflected apex) is a G-isometry. The foliation-compatible map T_E
(identity on F, n_σ ↦ λ n_τ with the face normal decomposition) is computed over the explicit field.

**Theorem (computed; `cdt-glued-carrier-transport`).** At α = 3/4: 45 faces = 20 same-type + 9 mirror (k + k' = 5) + 16 type-changing.
Every height ratio h² is a rational square (0 irrational h). On the 16 type-changing faces λ² has square class 6 (face 0: λ² = 3/2), so
T_E is defined over Q(√6) but not over Q; on the 29 same-type/mirror faces T_E is rational. T_E is a G- and g_E-isometry everywhere and
maps n_σ to a positive multiple of n_τ; the Regge T preserves the foliation only on the 9 mirror faces (where T_E = T). At α = 1/2 the
heights themselves become irrational on 16 faces (Q(√91, √546)).

**Corollary.** No Q-rational Wick-compatible transport exists across a type-changing face for α = 3/4; the minimal field is Q(√6).

## §2 Hinge holonomy (T1037; Task 41 continuation)

`cdt-hinge-holonomy`: 40 closed timelike hinge loops; the Regge holonomies H are G-isometries with det 1 fixing the hinge, satisfy the
inverse law, have 10 distinct traces and none is trivial (curvature everywhere). The Wick-compatible holonomies H_E are g_E-isometries
preserving n positively but **never** fix the hinge (0 of 40), and need Q(√6) (field degree 2). Star lengths ≤ 6.

## §3 Two glued carriers: colour × weak (T1031, T1032; Tasks 4, 16, 20, 26)

Face 5 (simplices 1 and 5, both type 2) has rational T_E. The transport Φ: O^σ_ε → O^τ_{ε'} (q, 0) ↦ (Ad_{T_E} q, 0), (0, q) ↦ (0, λ Ad_{T_E} q)
is an **algebra isomorphism** (checked on all 64 basis products) with transported label ε' = −ε.
On M = O^σ ⊕ O^τ (16 real): colour acts diagonally through Φ (stab(ℓ) ⊂ Der O, dim 8, Killing negative definite);
the carrier-index weak e₁ = J ⊕ −ΦJΦ⁻¹, e₂ = [[0, −Φ⁻¹], [Φ, 0]], e₃ = e₁e₂ has squares (−12, −1, −12)·1, closes to su(2), and commutes
with colour and J.

| quantity | value |
|---|---|
| dim Comm_M(colour), Comm_M(colour, J) | 24, 16 |
| dim Comm_M(colour, weak, J) | 4 |
| weak singlets on M | 0 (M is vector-like: triplet isotype rank 12, singlet 4, both weak-stable) |
| single carrier: Comm_O(colour), Comm_O(colour, J) | 6, 4 (commutative: no su(2) on one carrier — S45 no-go recovered) |

**Theorem (T1031).** Two glued native carriers realise commuting colour su(3) and weak su(2) natively (no supplied Γ or weak), but the
module is vector-like. **T1032 alternatives:** unglued carriers give two independent colour factors (Lie closure 16 — an extra gauge factor);
O ⊗ O carries non-(1,3) colour irreps (4 Casimir values, 6 invariants); the glued colour Φ D Φ⁻¹ is a derivation of O^τ.

## §4 Native fold frame (T1034, T1040; Tasks 22, 24, 38)

`cdt-native-fold-frame`. k = 1, 4: the slice tetrahedron gives 3 g_E-orthogonal opposite-edge axes; 24 slice-preserving relabellings,
12 even, acting on I_ε through A₄ (image order 12), transitively on the axes, with axis reversals; even relabellings are automorphisms of O_ε
fixing ℓ, i.e. colour-group elements; 0 of them commute with all colour generators (no native flavour symmetry); soldered axis images
anticommute. k = 2, 3: one axis (the slice edge, parallel to the g_E-normal of the opposite triangle), relabelling image S₃ (order 6), axis
fixed only up to sign. Across the 17 faces joining (2|3)-type simplices T_E maps axis line to axis line on 8 faces (Regge T on 6).

**Theorem (scoped no-go).** The CDT combinatorics fixes u nowhere on (1|4) simplices and only up to sign on (2|3) simplices, and the (2|3)
axes are not coherent under transport: no global fold datum u is native. (T1040: the relabelling symmetry lies inside colour; no flavour.)

## §5 Spinor transport and Dirac blocks (T1036, T1038; Tasks 38, 40, 42)

S_σ = Q_ε ⊕ Q_ε with c(Xn)(a, b) = (Xb, X̄a), Γ = diag(1, −1); U = Ad_{T_E} ⊕ Ad_{T_E}. At α = 3/4 over Q(√6): covariance
U c_σ(v) = λ⁻¹ c_τ(T_E v) U holds on all 45 faces, U is an isometry of the spinor norm and commutes with Γ on all 45; the sorted-order
transport labels form a consistent Z₂ cocycle (coherent orientation). Clifford relation c(v)² = g_E(v,v)/g_E(n,n) holds. The transported
geometric face normal is parallel to the τ normal on exactly 9 faces = the mirror faces = the faces with T_E = T. Total spinor dimension 160,
tr Γ = 0, hence every Γ-odd finite operator has index 0.

**Status: PARTIALLY_PROVEN.** Covariant skew-adjoint spinor transport exists; geometric Dirac blocks are compatible only on mirror faces;
the finite index is structurally 0; the continuum Dirac operator remains OPEN.

## §6 Four-copy chiral module (T1041–T1043, T1051, T1058, T1059; Tasks 27–34, 30, 38)

M = O_+^σ ⊕ O_{ε'}^τ ⊕ O_−^σ ⊕ O_{−ε'}^τ (32 real) on face 5. The two chiral sectors are identified by the **native parity isomorphisms**
Ψ = Ad_P ⊕ Ad_P, P = −1 + 2n g_E(n,·)/g_E(n,n) (fixes n, negates W). Ψ_σ, Ψ_τ are algebra isomorphisms and Ψ_τ Φ_+ = Φ_− Ψ_σ. Colour acts
through Φ and Ψ, J = L_ℓ, Γ = ±1 on the sectors, the carrier-index weak on the + sector.

* Blocks (real ranks): q₊ 12, l₊ 4, q₋^σ 6, q₋^τ 6, l₋^σ 2, l₋^τ 2; Comm(colour, weak, J, Γ, Π₃, Π₄) = 12 = its centre; the six J-charges lie in it.
* Anomalies on y = (a, b, c₁, c₂, d₁, d₂): linear conditions rank 3, kernel 3; the cubic on the kernel is −18 a (x² − y²) (three planes);
  colour³ = 0; 4 doublets (Witten parity even).
* **Majorana d₁ = 0:** 3 rational rays; the two with a ≠ 0 are (b, c₁, c₂, d₁, d₂)/a = (−3, 4, −2, 0, −6) and (−3, −2, 4, 0, −6) (c₁ ↔ c₂),
  plus a lepton-neutral a = 0 ray. Restricting to central-only charges (c₁ = c₂, d₁ = d₂) leaves only the vector-like ray.
* Yukawa (T1042): D₀ = Ψ-offdiagonal commutes with colour and J, anticommutes with Γ, does not commute with the weak (chiral coupling);
  fluctuations Σ a[D₀, b] over A = H_w ⊕ C_R span 8 real dimensions (one weak doublet), Γ-odd and weak-covariant; D₀² = 1 (universal Yukawa,
  no hierarchy).
* Real structure (T1058): antilinear colour-commuting maps form a 32-dim space whose generic rank is 8 < 32 — no invertible one: no real structure.
* BRST (T1051): global flavour symmetry of the free kinetic term Comm(colour, weak, J, Γ) has dimension 20 with centre 8.

**Theorem (T1043, CONDITIONAL).** On the native four-copy module, anomaly freedom + right-lepton neutrality (d₁ = 0) + a ≠ 0 give exactly the
one-generation SM hypercharge ratios (q, l, u, d, ν, e) ∝ (1, −3, 4, −2, 0, −6), up to the residual Z₂ (which right carrier block is "up") and
the excluded a = 0 ray. The extra conditions (Majorana choice of d₁, a ≠ 0, pairing) are inputs, not native consequences.

## §7 Two-Tier native chirality (T1044–T1046, T1057; Tasks 11–14, 30, 31, 34)

On TT (128): Comm(L_TT) = 16 = span R_{N_R}, centre 4, symmetric part of the centre span{1, z}; z = ±R_u (tier swap) is the unique central
symmetric involution; e± = (1 ± z)/2 rank 64; z anticommutes with the tier involution. C(D) does not commute with z; D ⊕ D commutes with
z, J, L_H (its derivation subspace has dimension 4); W = L_H e₊ is an su(2) acting only on e₊. Content: e₊ 16 singlet / 48 triplet,
e₋ 16 / 48. Classifier on (D ⊕ D, W, z, J, e₊): dim g 17, abelian 6, Inv₃ 69, D ∈ Inv₃, colour³ = 0, linear rank 3, 16 doublets (even).
Block charges (e± × {triplet A, triplet B, singlet}, A/B by J L_{e_u}): ranks 24, 24, 16, 24, 24, 16; Majorana slice e = 0 is a 2-dimensional,
lepton-neutral family on which the cubic vanishes identically; the e₋ triplet blocks contain 4 colour triplets sharing one central charge.

**Theorem.** TT has a canonical (choice-free) chirality R_u, unlike P3. **No-go (scoped):** central charges cannot separate u_R from d_R,
and Majorana neutrality leaves a 2-dim B-like family: no hypercharge ray on P4.

## §8 CFS global problem (T1047–T1050; CFS-A, B, E, F)

L(c) = 16 max(0, t² − 4a²b²), t = ((a−b)² + (a+b)²c)/2 (S45). For (a, b) = (1, 1/3): c* = 1/2, L(1) = 1024/81.

* **Upper bound (exact):** a 30-point rational stereographic configuration with rational weights has S = 1.0376681… (exact rational,
  `session46_cfs_upper_witness.txt`).
* **Lower bound (certified):** g = Σ_{l≤10} g_l P_l with g_l ≥ 0 (l ≥ 1) and g ≤ L on [−1, 1] (Sturm root counting on [−1, c*] and [c*, 1])
  gives S(μ) ≥ g₀ = 36230548571/37714290000 ≈ 0.96066 for **every** probability measure (Delsarte–Yudin; addition theorem).
* Hence min S ∈ [0.96066, 1.03767]. Excluded as minimisers: Dirac measure (1024/81), uniform (352/243), octahedron (512/243; violates the
  first-order condition: φ(2/3, 2/3, 1/3) = 2560/2187 < S), every fully separated configuration (value Σw²L(1) ≥ L(1)/12 = 256/243 by the
  Tammes bound N ≤ 12 at 60°, cited) — the minimiser has interacting pairs.
* Legendre coefficients f₀..f₇ = 352/243, 296/81, 1022/243, 28/9, 5/4, −77/288, −923/1152, −179/384: L is not a positive-definite kernel.
* **CFS-B (T1048):** L is C⁰ with a kink at c*: slopes 0 / 32ab(a+b)², Lipschitz constant 16(a²+b²)(a+b)²; on separated configurations the
  action is position-independent (2N flat directions).
* **CFS-E (T1049, P6):** on TT, F = a(P⁺_{u₊} + P⁻_{u₋}) − b(P⁺_{−u₊} + P⁻_{−u₋}); chains obey sector quadratics exactly (128×128) and
  L_TT = L₊ + L₋ + (s₊ − s₋)²/128. For b = 0 the coupling is 2a⁴ Σ ww (c⁺ − c⁻)², so S_TT ≥ 32a⁴/3 with equality iff both sectors are 2-designs
  with equal Gram matrices: **minimisers are correlated, u₋ = O u₊ for one global O ∈ O(3)** (octahedron/cyclic: 32/3; shuffled: 100/9).
  For 0 < b < a separated configurations decouple (C = 0).
* **CFS-F (T1050): PARTIALLY_PROVEN** — finite bracket, Lipschitz control and kernel indefiniteness; continuum/regularisation limit OPEN.

## §9 Eilenberg degree-3 identities (T1039; Task 23)

Identity space dims: H 6 (associative), O 5 (alternative + flexible), **T = C⊗H⊗O: 0** (no degree-3 multilinear identity). For any algebra
the zero bimodule (and any multiple of it) and the regular bimodule A[ε] satisfy every multilinear identity. **No-go:** the Eilenberg criterion
cannot fix or forbid weak/colour singlet multiplicities.

## §10 Causal sets: P, T, census (T1053–T1055; Tasks 44, 45, 47)

* Pfaffian label: |Pf(C − Cᵀ)| is order-invariant; with spatial labelling Pf_mirror = (−1)^{n(n−1)/2} Pf (p = (2,0,4,1,5,3): 1 → −1), i.e. P-odd
  only for n ≡ 2, 3 (mod 4); the sign is a labelling artefact (non-order datum).
* Time reversal: transpose is an anti-isomorphism I(C) → I(C^op); Möbius(C^op) = Möbius(C)ᵀ; C is T-blind iff self-dual.
* Census of 2D orders n = 1..6: classes 1, 2, 5, 16, 63, 315; self-dual 1, 2, 3, 8, 15, 49; P maps every class to itself; duals of 2D orders are 2D.
* T1052 (curved BD continuum): BLOCKED_WITH_EXACT_REASON — exact finite ensembles exist only for the flat diamond (S45 T1014); a curved
  comparison needs ρ → ∞ asymptotics, not available as an exact finite statement.

## §11 SM gate audit (T1060)

0/36 gates passed. New CONDITIONAL item: P1 hypercharge ratios (§6). New no-gos: global fold datum (§4), P4 hypercharge (§7), Eilenberg
singlet criterion (§9), real structure on the four-copy module (§6). **SM NOT_DERIVED.**
