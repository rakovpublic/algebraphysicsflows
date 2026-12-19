# UPDATE LAW — Session 90 (T6376–T6405)

**Terminal: `UPDATE_UNDERDETERMINED[{U0, U1}; A_src = BASE + COMM]`** (code 3). Minimal extra premise: STATE_TYPE — AFF (μ_k is a transported state component) forces U0; BODY (the next state is body-determined) forces U1. U-RESTRICT = U0 on covariances, not promoted (AD-93, AD-97).

## State (T6376–T6378)
| component | origin | support |
|---|---|---|
| K body | NATIVE_DEFINITION | cell |
| μ measure | EXTRA_MATHEMATICAL_STRUCTURE | cell |
| M covariance | DERIVED | cell |
| fold history | NATIVE_DEFINITION | quotient after fold |
| auxiliary frame | EXTRA_MATHEMATICAL_STRUCTURE | global |

Quotes: CCDR_v7_10 ¶120 (blob 6ed06504, commit 1c44b70d) — fold by least occupancy, equivalently by the area-to-volume ratio of the (k−1)-configuration (BODY reading). Synthesis_v3_9 ¶655 (blob 9ac4bba1, commit 30755c7c) — U_a = ∫(ρ_matter + (c_W/G_k)W_k)·ω_a (measure reading). No quote fixes how ρ passes through the fold.

## A_src and candidate profiles (T6380–T6387)
| candidate | LOC | ONE | POS | NORM | EQ | COMM | COV | BODY | AFF |
|---|---|---|---|---|---|---|---|---|---|
| U0 pushforward (F_k)_# mu_k | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ |
| U1 shadow-uniform (U-RECOMPUTE) | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✓ | ✗ |
| U2 central-section-uniform | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✓ | ✗ |
| U_1/2 mixture | ✓ | ✓ | ✓ | ✓ | ✓ | ✗ | ✗ | ✗ | ✗ |

## Countermodels and sweep (T6388–T6391)
| axiom bundle | admissible | #admissible | #admissible pairs with different next fold |
|---|---|---|---|
| BASE (LOC, ONE, POS, NORM, EQ) | U0, U1, U2, U_1/2 | 4 | 6 |
| BASE + COMM | U0, U1 | 2 | 1 |
| BASE + COMM + AFF | U0 | 1 | 0 |
| BASE + COMM + BODY | U1 | 1 | 0 |
| BASE + AFF + BODY | ∅ | 0 | 0 |

COMM per candidate (order-dependent / checked): U0 0/6396, U1 0/6396, U2 4164/6396, U_1/2 3480/6396. Convex U_λ breaks COMM for 0 < λ < 1, so the countermodel is the pair {U0, U1}.

## Theorems
### Theorems (proofs)

**Th 1 (compression = pushforward).** For a probability measure μ on V and the coordinate projection F: V → V/⟨e_a⟩, cov(F_#μ) = P cov(μ) Pᵀ, i.e. the compression of M by deleting row and column a. *Proof.* cov(F_#μ) = E[(Fx − Fm)(Fx − Fm)ᵀ] = F M Fᵀ. ∎

**Th 2 (SPECTRAL-FLAG).** If e_a is an eigenvector of M with eigenvalue λ_a, the compression of M to e_a^⊥ has eigenpairs {(λ_j, v_j) : j ≠ a}. Hence, under U0 and S-EIG-1 (simple lowest eigenvalue), the k-step history folds the eigenlines in increasing eigenvalue order and the folded span is E_≤k(M); it is frame-free and order-independent away from the tie locus λ_j = λ_j+1. *Proof.* M e_a = λ_a e_a and M symmetric ⇒ M preserves e_a^⊥ and the restriction has the remaining eigenpairs; induct. At a tie the eigenspace projector is canonical but no line in it is (the stabiliser O(m) acts transitively on lines). ∎ Finite check: rows 6408/6410/6411; when the fold is the S-FRAME coordinate axis rather than an eigenvector the hypothesis fails (0 of 15 rotated cases).

**Th 3 (update no-uniqueness).** BASE + COMM admits U0 and U1, which differ on next folds generically. AFF forces U0 and BODY forces U1; AFF ∧ BODY has no model. *Proof.* AFF (the update commutes with affine pushforward of the state measure) fixes cov(next) = compression (Th 1), i.e. U0. BODY (the next state depends on the body only) is violated by U0, because two measures on the same body (uniform vs (δ_0 + δ_(0,1,1))/2 type) have different compressions; U1 is the uniform law on the shadow body. A law satisfying both would make the compression a function of the body alone, contradicted by the Dirac pair (variances 1/4 vs 1/12). Strict generic disagreement: 139 of 3977 sampled states; W90 is stable under a lattice perturbation (test M3). ∎

**Th 4 (no Stab-invariant real structure).** The stabiliser u(5) of L_x acts on L_x ≅ C⁵ irreducibly with complex commutant C and no antilinear commutant; hence no invariant real form, real 2-plane or Lagrangian real structure exists, and D_FOLD needs a frame ι ∈ U(5)/O(5). *Proof.* An invariant real structure would be an antilinear commutant; the computed antilinear commutant dimension is 0 (complex commutant 1). ∎

**Th 5 (polar singularity).** For a native edge L_y = N ⊕ σQ_x one has h(Q_x, Q_y) = 0, so A = P_Q_y|Q_x = 0. *Proof.* h(a, σb) = conj q(a, b) = 0 for a, b ∈ L_x since L_x is q-isotropic. ∎ (258/258 edges.)

**Th 6 (intertwiner torsor).** Hom_su(2)(Q_x, Q_y) is one-dimensional, spanned by T = σ∘j; the Levi centre U(1) acts on it with charge 2; unitary intertwiners form a U(1)-torsor. *Proof.* Q_y = σQ_x carries the conjugate representation, which for su(2) is isomorphic to the original via j (ε-tensor); Schur gives dimension 1; a central g = c·id acts by g_y T g_x⁻¹ = conj(c)·T·c⁻¹ = conj(c)² T for |c| = 1. ∎

**Th 7 (orientation).** The reversal is realised by a compact Spin(10) element T fixing the unoriented edge with det(Ad_T|z_e) = −1; hence no Spin-equivariant section of Or(Λ²z_e) exists and the orientation is a Z₂-torsor per edge. *Proof.* Equivariance would force T·o = o, but T acts by −1 on Λ²z_e. ∎

