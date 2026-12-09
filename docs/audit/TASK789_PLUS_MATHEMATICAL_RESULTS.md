# Session 27 — Tasks T789–T825: mathematical results

> **Provenance correction (Session 28, 2026-12-09):** Session 27's input HEAD was `578afe81`. Its T789–T825 source, tests and reports are committed in `f0cd6c05014c6515a19b656138dad4d8dcaaf021` (parent `578afe81`, tree `95af018c`, placeholder author/committer `Your Name <you@example.com>`, unsigned). Statements below that call Session 27 an "uncommitted working-tree patch" are historical. Session 27's verification (1703 Maven / 361 Python, exit 0) is a local working-tree run; GitHub Actions for `f0cd6c0` are NOT verified (0 check-runs, 0 runs). No Session 27 patch should be re-applied. Current status: Session 28 (T826–T847) on input `f0cd6c0`, next task T848 — see `docs/audit/AUTONOMOUS_RESEARCH_STATUS.json` and `docs/audit/NEXT_SESSION_CHECKPOINT_TASK_PLUS.md`.
> **T790 scope correction (Session 28):** the Session 27 implementation checked degrees only below min(window,4) and hardcoded several dimensions; it is repaired in Session 28. At window K=1 the two-sided commutant is 64 (translation constraints vacuous); the 32 = M4(R)+M4(R) statement holds for K ≥ 2. T789.5(iv) first order is now an exact lemma (TASK826_PLUS_MATHEMATICAL_RESULTS.md §B); the numerical control below remains NUMERICAL.


> **Provenance correction (Session 28, 2026-12-09):** Session 27's input HEAD was `578afe81`. Its T789–T825 source, tests and reports are committed in `f0cd6c05014c6515a19b656138dad4d8dcaaf021` (parent `578afe81`, tree `95af018c`, placeholder author/committer `Your Name <you@example.com>`, unsigned). Statements below that call Session 27 an "uncommitted working-tree patch" are historical. Session 27's verification (1703 Maven / 361 Python, exit 0) is a local working-tree run; GitHub Actions for `f0cd6c0` are NOT verified (0 check-runs, 0 runs). No Session 27 patch should be re-applied. Current status: Session 28 (T826–T847) on input `f0cd6c0`, next task T848 — see `docs/audit/AUTONOMOUS_RESEARCH_STATUS.json` and `docs/audit/NEXT_SESSION_CHECKPOINT_TASK_PLUS.md`.


Input HEAD `578afe81c340fad25239e8efc453500bdbb31beb` (parent `affd741`, S26 T778–T788 + crystallography domain, committed with placeholder identity, unsigned).
Output: uncommitted working-tree patch (see `TASK789_PLUS_CHANGED_FILES.txt`). **No Standard-Model derivation is claimed. 0/36 N1–N6 gates PASS.**

Status vocabulary: mathematical status ∈ {PROVED, PROVED_UNDER_ASSUMPTIONS (PUA), EXACT_FINITE, NUMERICAL, CONJECTURE, OPEN, REFUTED, NO_GO}; implementation status ∈ {IMPLEMENTED, TESTED, INDEPENDENTLY_VERIFIED, NOT_IMPLEMENTED}. They are reported separately.

Fixed conventions (unchanged): ν = 0.00508 ± 0.0012; CFS ≠ CFT; the oscillating-crystallisation swap is excluded; DA/O and Two-Tier are kept separate; the Dixon product is the native non-associative one (`(a+bU)(c+dU) = (ac + bα(d)) + (ad + bα(c))U`, α = sign flip on octonion units e4..e7, colour unit u = e7).

---

## Allocation actually spent

| Block | Tasks | Share |
|---|---|---|
| P1 CDT–DA/O / Two-Tier carry-over | T789, T790, T780, T781, T784, T785, T786 | ≈ 55 % |
| P4 (CDT Two-Tier) | T789.5 on Λ⊗D, T790 completion commutant | ≈ 10 % |
| P2 / P3 / P5 / P6 | T791–T794 | ≈ 4 % each |
| 22 directed swaps | T795–T816 | ≈ 9 % |
| Crystallography | T817–T824 | ≈ 7 % |
| Integration | T825 | ≈ 2 % |

---

## T789 — Two-Tier Dixon real structure (P1/P4)

Native op `two-tier-dixon-real-structure-certificate[u]` (Java) and an independent Python control (own Cayley–Dickson octonions in a *different* basis convention) agree on every number below.

**T789.1 Nucleus (PROVED + EXACT_FINITE).** For D = C⊗H⊗O⋊Z₂ (real dim 128): left = middle = right nucleus = N(D), dim_R 16, N(D) = C⊗H⊗⟨1,U⟩; centre dim_R 2 (= C); U ∈ N(D).
*Proof.* Write D = ⊕_{g∈(Z₂)³×Z₂} D_g as a twisted group algebra with 2-cocycle ε from the octonion signs and the α-twist. An element is nuclear iff its support lies in the radical of the associator 3-form of ε. Octonion units e_i (i≠0) have nonzero associators with suitable pairs, so the octonion support is {e0}; C and H are associative and central/commuting with the octonion factor, and U associates because α is an automorphism. The 128³ basis check confirms dim 16. ∎

**T789.2 Conjugation classification (EXACT_FINITE).** Candidates on D, tested for: anti-automorphism, automorphism, antilinearity w.r.t. i_C, colour (su(3)_u) equivariance, J R_U J⁻¹ = ±R_U, order zero on N(D):

| candidate | anti-aut | aut | antilinear | colour-equiv. | sign on R_U | order zero |
|---|---|---|---|---|---|---|
| κ (complex conj.) | no | yes | yes | yes | +1 | **no** |
| native * | yes | no | yes | **no** | 0 (not ±) | yes |
| *₋ | yes | no | yes | **no** | 0 | yes |
| Y1 = κ∘(H,O conj.) | no | no | yes | yes | +1 | yes |
| Y3 = Y1∘θ (θ = U-grading) | no | no | yes | yes | **−1** | yes |

Thus in Two-Tier — unlike DA/O (T778.7), where no colour-equivariant antilinear J existed — the central i_C allows a colour-equivariant antilinear J. **Y3 is the unique candidate in the list with J Γ = −Γ J for Γ = R_U**, i.e. KO-dimension 6 signs (ε, ε′, ε″) = (+1, +1, −1) on the D-only carrier.

**T789.3 KO-6 on D (EXACT_FINITE).** With Γ = R_U and J = Y3: J² = 1, JΓ = −ΓJ, order zero on R(N(D)) holds (KO row all 1).

**T789.4 Chirality-projector lemma (PROVED, general).** Let (A, H, D, J, Γ) be a real-structure datum with P₊ = (1+Γ)/2 ∈ π(A) and JΓ = −ΓJ. Then the first-order condition forces every Γ-odd D to vanish.
*Proof.* JP₊J⁻¹ = P₋ ∈ π(A)°. First order gives [[D, P₊], P₋] = 0. For odd D, [D, P₊] = DP₊ − P₊D = P₋DP₊ − P₊DP₋ (block form), and [[D,P₊],P₋] = −P₋DP₊ − P₊DP₋ = −D. Hence D = 0. ∎
*Control.* On the 16-dim nucleus block: dim{odd D} = 128, dim{odd D with first order} = 0, J P₊ J⁻¹ = P₋ exact (Java and Python).
*Consequence.* With J = Y3 and Γ = R_U on D alone, the structure is first-order-trivial: the D-only Two-Tier fibre cannot carry a nonzero Dirac operator. **Scoped NO_GO** for the D-only carrier.

**T789.5 Λ⊗D escape (PROVED; NUMERICAL control).** On H = Λ*(E_v)⊗D take
Γ = (ω_R/|s| ⊗ i_C)(1 ⊗ R_U), J = r(s) ⊗ Y3, s spacelike (G(s,s) > 0),
and A_sm = {P_T₊⊗R(hP₊), P_T₋⊗R(zP₊), 1⊗R(λP₋) : h ∈ H, z, λ ∈ C}, P_T± = (1 ± ω_R/|s| ⊗ i)/2.
Then (i) KO-6 signs hold: r(s)² = G(s,s), r(s) anticommutes with ω_R, κ-part antilinear ⇒ J² = +1, JΓ = −ΓJ (exact at the apex vertex with t² = −13/8, s = e0−e1: G(s,s) = 1, ω_R² = det G = −1); (ii) order zero holds; (iii) the weak part P_T₊⊗R(hP₊) lies in the Γ = +1 block (chiral); (iv) **every nonzero C-linear particle-block odd D_F satisfies first order**.
*Proof of (iv).* Supports: the particle block is P₊ on D; A acts there through P_T±⊗R(·P₊), whereas J A J⁻¹ acts through r(s)P_T∓r(s)⊗R(·P₋)-type terms after Y3 swaps P₊ ↔ P₋ (T789.4). For D_F supported in the particle block and commuting with i_C, [D_F, a] stays in the particle block and the opposite algebra acts on it only through the C-central part 1⊗R(λP₋) mapped to scalars λ̄ on the particle block — which commutes. ∎
*Controls.* Python, 256-dim realified Λ⊗N: order zero < 1e-12; first order < 1e-10 for random C-linear D_F (‖D_F‖ ≈ O(1)); first order fails (> 1e-3) for non-C-linear D_F (C-linearity is necessary). Java certifies the factor-level facts (KO row, Λ row).
*Non-native inputs.* The choice of s and of A_sm. *Content.* Colour-vectorlike: the colour sector is 3 ⊕ 3̄ doublets, **not the SM content**. Status: PROVED_UNDER_ASSUMPTIONS for "Two-Tier admits a KO-6 nondegenerate first-order datum"; no SM claim.

## T790 — Hahn completion commutant (P1/P4)

Native op `dixon-hahn-completion-commutant-certificate[u, mode, window]`.

**T790.1 (REFUTED: naive extension).** In the degreewise completion the commutant is ∏_g C_g, so the colour-class count is 3^K for K degrees — naive extension of the finite result is REFUTED.
**T790.2 (PROVED).** With translation equivariance (mode 0, trivial σ; mode 2, σ = Ad(i)) the commutant is M₈(R) with 3 classes — certificate [64,1,192,64,64,8,0,0], [8,1,1,8].
**T790.3 (PROVED).** With the α-parity twist and two-sided equivariance (mode 1) the commutant is M₄(R) ⊕ M₄(R) — certificate [64,1,192,64,32,4,4,0], [4,0,0,3]. The three colour generators commute with α, so only the trivial su(3) action survives. Independent control: C = 64, C_α = 32, α R_U eigenspaces (4,4) quaternionic blocks.

## T785 — Q-dependent index on simplicial surfaces (P1)

Native op `simplicial-euler-overlap-index-certificate[surface, seed, roughness, mass, wilson]` with exact Q(i) Hermitian inertia.

**T785.1 (PROVED).** The twisted Euler operator d + d* on Ω⁰⊕Ω¹⊕Ω² with any unitary link field has index rk·χ, independent of the topological charge Q (Atiyah–Singer for the twisted de Rham complex; the twist bundle is flat for the Euler characteristic count).
**T785.2 (EXACT_FINITE).** Overlap with m = 3/2:
- octahedron (S², seed 3): smooth links (r = 7, Laplacian W) → index 2 = χ; rough links (r = 0, Laplacian W) → index 0 with [W, D] ≠ 0; W = D² → 2; trivial links → 2;
- torus L = 3 (seed 1): smooth (r = 8) → 0 = χ; rough → −1.

Deviations occur only for rough fields with a non-commuting Wilson term (admissibility artefacts).
**T785.3 (NO_GO, scoped).** A Q-dependent index needs the spin chirality ω_L plus a simplicial frame gluing between vertex fibres. This is the minimal missing structure: no native simplicial operator built from the Euler complex alone can give a Q-dependent index.

## T786 — Admissibility constant (P1)

**T786.1 (NUMERICAL).** At L = 2 the checkerboard ±φ family gives (1 − λ_min(X*X))/ε → 1 as φ → 0 (0.99750 at φ = 0.01, 0.97531 at 0.1, 0.90514 at 0.4). So c = 1 is sharp and cannot be lowered.
**T786.2 (NUMERICAL).** At L = 3 the best ratio found is 0.939.
**T786.3 (CONJECTURE, unchanged).** The universal bound c = 1 remains a conjecture. T491's proved c = 5 still stands.

## T780, T781, T784 — carry-over (P1)

**T780 (PUA).** G2-naturality lemma: a construction that is equivariant in u is invariant under Stab(u) = SU(3)_u, so its output is a colour singlet. Independence of D_M (PROVED): the axioms are homogeneous linear in D, so D_M = 0 satisfies all of them. A nonzero Majorana term is therefore an independent input.
**T781.2 (REFUTED: uniqueness in the enlarged category).** Krajewski multiplicity classification: bimodules with different multiplicity matrices satisfy the same axioms. Native placement ⇔ tensor-factorisation axiom (multiplicity 4 on A×B pairs) (PROVED).
**T784 (NO_GO, scoped).** Order-3 elements of G2 have fixed-point dimensions {2, 4} on O. Triality on 8_v⊕8_s⊕8_c fixes 8. The ω-eigenspace of the SU(3)_u centre is 3-dimensional and is colour, so reading it as generations double-counts. On Σ×S¹ the multiplicity is b₁(Σ), which is topological input. No native order-3 action yields 3 generations.

## P2, P3, P5, P6 (T791–T794)

**T791 (P2/P5, PROVED common-abstraction transfer lemma).** T779–T783 use only a 4-dim real vector space E with a Lorentzian Gram G (det G < 0). j additionally needs a timelike n. Any foundation supplying such (E, G) per point inherits those results verbatim. T789.1–T789.4 are foundation-independent and hold in P5.
**T792 (P2, NO_GO scoped).** In CST the link valence is unbounded (Bombelli–Henson–Sorkin), so no canonical 4-dim E_x is assigned. T789.5 in P5 needs a CST-native Lorentzian fibre and a spacelike s (OPEN).
**T793 (P3/P6, PROVED).** The Krein identification of the CFS spin space with the fibre forces spin dimension n = 64 (DA/O) or n = 512 (Λ⊗D).
**T794 (P3/P6, OPEN).** Minimiser existence (Finster) holds only for the variational problem. Whether a minimiser realises the required fibre splitting is OPEN.

## Directed swaps T795–T816 (22 edges)

| # | edge | status S26 → S27 | result |
|---|---|---|---|
| T795 | CDT→CST | PUA → **PROVED** | Forgetful functor: faithful on isomorphisms, not full. The order recovers slice rank (it is graded) and timelike edges (= covering relations). Spacelike edges and simplices are lost. Minimal decoration = slice complexes + 4-simplices. |
| T796 | CST→CDT | OPEN → **NO_GO (unrestricted) / OPEN (graded)** | The image consists of graded posets. Counterexample outside it: x<a<y, x<b<c<y. |
| T797 | CST→CFS | PUA → PUA (refined) | The SJ construction is functorial on isomorphisms but not on embeddings. Exact: W(2-chain) = [[.5, .5i], [−.5i, .5]] vs the 3-chain restricted [[.5774, .2887+.5i], …]. |
| T798 | CFS→CST | NO_GO → NO_GO (exact order) + quotient | The spectral relation is symmetric, so only the comparability graph survives. Orientation is non-unique beyond reversal (Gallai; two disjoint edges admit 4 orientations). |
| T799 | CDT→CFS | PUA → PUA / OPEN | A fibre-based measure exists. Whether a minimiser has CDT form is OPEN. |
| T800 | CFS→CDT | NO_GO → NO_GO (sharpened) | Incidence is lost entirely: F(v) depends only on simplex type. Maximal reconstruction = vertex count + type multiplicities. |
| T801 | GFT→EPRL | OPEN → **PUA** | EPRL/FK GFT (Ben Geloun–Gurau–Rivasseau 2010; Baratin–Oriti 2012). The label map j ↦ (\|1+γ\|j/2, \|1−γ\|j/2) is injective. |
| T802 | EPRL→GFT | OPEN → **PUA + non-uniqueness PROVED** | φ → cφ leaves amplitudes invariant since 2E = 5V. Non-simplicial interactions can be added freely. |
| T803 | TGFT-RG→AS | PARTIAL (carried) | Melonic truncations only. |
| T804 | AS→TGFT-RG | PARTIAL + **scoped NO_GO** | There is no map from metric operators: TGFT has no metric field. |
| T805 | TGFT-RG→TN | OPEN → **PUA** (invariant level) | Bubble = closed TN. RG data OPEN. |
| T806 | TN→TGFT-RG | OPEN → **PROVED** (characterisation) | A TN is a TGFT invariant iff its graph is bipartite, properly D-edge-coloured and D-regular. |
| T807 | TN→HaPPY | PARTIAL (carried) | Needs {5,4} perfect-tensor structure. CDT-derived TNs OPEN. |
| T808 | HaPPY→TN | PUA (forgetful) | Bulk/boundary code designation and recovery maps are lost. |
| T809 | EG→CDT+TN | OPEN → **NO_GO (time direction, scoped)** | Single-slice entanglement data carry no causal data. |
| T810 | CDT+TN→EG | OPEN → **PUA** | Random tensor networks satisfy RT at large bond dimension. |
| T811 | SSM→LGT | PARTIAL → **PUA** | T491's c = 5 bound gives admissibility for ε < 1/5 without c = 1. |
| T812 | LGT→SSM | NO_GO → NO_GO (general) + PUA (restricted) | Given π and H, A is generated by π(G). Otherwise not unique. |
| T813 | Geometry→Compactification | OPEN → map exists / principle OPEN | KK spectrum map exists. The minimisation principle is OPEN. |
| T814 | Compactification→Geometry | OPEN → **NO_GO** (unique reconstruction) | Isospectral non-isometric examples (Milnor; Gordon–Webb–Wolpert). |
| T815 | Endpoint→Geometry | OPEN → **PUA** (commutative) / NO_GO (noncommutative) | Connes reconstruction theorem. |
| T816 | Geometry→Endpoint | OPEN → **PROVED** | Canonical spectral triple, injective up to isometry. The finite endpoint is not induced. |

## Crystallography (T817–T824)

**Usefulness.** Mostly technique; one minor direct application.
- **T817/T818 (implementation).** Audit of the S26 domain (items 1–15 in `TASK789_PLUS_SOURCE_AUDIT.md`) found two defects, both fixed:
  - `BravaisType.classify` accepted wrong centring indices;
  - `MaterialTensor.isInvariantUnder` did not check frame-metric preservation.
- **T819 (NO_GO).** A Hahn series needs an ordered, torsion-free value group, while space groups have torsion. Nonsymmorphic data in H²(P, Z³) ≅ H¹(P, R³/Z³) do not transfer to τ.
- **T820 (EXACT_FINITE; directly applicable, minor).**
  - (4,1) apex: S₄ symmetry (|Aut| = 24) with a unique invariant vector w, G(w,w) = −22 at t² = −1, so it selects the slice normal n.
  - Base vertices of the (4,1) simplex and vertices of the (3,2) simplex have no unique n.
  - The local group acts trivially on O, so it cannot select the colour singlet.
- **T821 (EXACT_FINITE).** The invariant forms (2 at the apex) fix the Gram matrix up to t².
- **T822 (scoped).** Fourier/Bloch methods apply only to translation-symmetric periodic CDT.
- **T823, T824.** Reusable technique (Wyckoff-style orbit stratification) and analogy (Landau theory). No gate impact.

## T825 — Integration

- Path statuses:
  - P1: conditional partial, sharpened by T789/T790/T785;
  - P4: partial; T789.5 gives a nondegenerate KO-6 first-order datum with colour-vectorlike content;
  - P2/P5: transfer lemma (T791), CST fibre OPEN;
  - P3/P6: n fixed, splitting OPEN.
- **Gates: 0/36 PASS.** No gate was promoted.
- Next task: **T826**.
