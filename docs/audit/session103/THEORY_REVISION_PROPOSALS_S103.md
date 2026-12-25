# S103 theory-revision proposals

Original documents are not edited. Each candidate below preserves exact old statements in the linked source and revision ledgers. Mathematical corrections are not native physical closure.

## S103-R1 — Finite simplex symmetry is not a continuum gauge derivation

**Status:** PROVISIONAL_REVISED_CANDIDATE; mathematical correction/support only, not physical adoption

### Original formulation

Synthesis v3.9, 21.2.1 Stage 1 — Gauge group from 4-simplex symmetry, paragraph 579; document SHA-256 `b43628060d0424a3b23e2f2ab3dbef61764e1f04440d269044b3b79e385108a6`.

> A 4-simplex σ⁴ has 5 vertices, 10 edges, 10 triangular faces, 5 tetrahedral faces. Its symmetry group is the symmetric group S₅ (order 120), with subgroup chain S₅ ⊃ A₅ ⊃ A₄ ⊃ V₄ ⊃ Z₃ × Z₂ × U(1)_phase. The decomposition into the SM gauge group proceeds in three steps. (a) SU(3) from Z₃: the three-element cyclic subgroup acts on the three internal face orientations of the simplex; in the continuum N₄ → ∞ limit the discrete Z₃ extends to the continuous SU(3). The three colours correspond to the three cyclic orientations; colour confinement is the lattice Bloch theorem (only Z₃-singlet combinations propagate beyond one lattice spacing). (b) SU(2)_L from Z₂ with causal constraint: Z₂ exchanges the two simplex face classes (type-(4,1) future-pointing vs type-(1,4) past-pointing); the CDT global time foliation breaks Z₂ to the identity on one chirality, giving SU(2)_L only — the microscopic origin of parity violation. (c) U(1)_Y from the simplex phase: each simplex carries a Lorentzian-CDT path-integral weight exp(−S_Regge[σ]) whose imaginary part defines hypercharge Y = Im(S_Regge[σ])/(2π) mod 1. Compactness of U(1) on the lattice quantises Y to rational values.

### Minimal replacement

Retain S5>A5>A4>V4 as finite symmetries. A continuum gauge action is an independent unresolved construction requiring resolution data, compatible actions and a convergence theorem.

### Derivation and scope

Enumerate120 permutations; even permutations60; stabilizer of fifth vertex12; identity plus three double transpositions is V4 of order4. Lagrange excludes Z3 and cardinality excludes U1. A fixed finite permutation group cannot contain a positive-dimensional Lie group. Merely taking more simplices does not specify a limiting group or action.

### Consequences and falsifiers

Affected predictions: SM-D1, SM-D2, SM-D3, SM-D9. A proposed new continuum mechanism must actually supply the missing limiting objects and actions; disagreement of its derived gauge algebra/modules with observations rejects that mechanism.

## S103-R2 — Chirality is a conditional boundary-spectrum theorem, not dimension order alone

**Status:** PROVISIONAL_REVISED_CANDIDATE; mathematical correction/support only, not physical adoption

### Original formulation

CCDR v7.10, 3.7.3 Chirality from the oriented terminal fold, paragraph 135; document SHA-256 `05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb`.

> Step 1 — 4+1D is non-chiral. In odd spacetime dimension d = 5 the Clifford algebra admits a single irreducible Dirac representation and no independent chirality operator: the product γ⁰γ¹γ²γ³γ⁴ is proportional to the identity, so there is no γ⁵-analogue anticommuting with the 5D Dirac operator. A 4+1D bulk fermion is therefore vector-like — it carries both 4D chiralities on an equal footing. The pre-reduction bulk has no preferred handedness, exactly as required: chirality cannot be an input to the cascade, it must be produced by the fold.

CCDR v7.10, 3.7.3 Chirality from the oriented terminal fold, paragraph 136; document SHA-256 `05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb`.

> Step 2 — The oriented fold produces a 4D Weyl zero mode. Compactifying the terminal direction n_5 as a closed or orbifolded fiber — the slightly-closed hyperspherical geometry of §3.6 specialised to k = 5, an S¹/Z₂ interval — splits the 5D Dirac field into 4D KK modes. The orbifold parity assignment P : ψ(y) → ε_5 γ⁵ ψ(−y) keeps exactly one 4D chirality as the massless zero mode and lifts the other into the massive tower. Which chirality survives is the sign of the parity, i.e. the cascade orientation ε_5. This is the standard domain-wall / orbifold-fermion outcome (Kaplan domain-wall fermions; the Ginsparg–Wilson / Neuberger overlap chirality already invoked in OP5, SM-D10, and Resolution Path 4) — read here as a consequence of the oriented compactification of the exact 5th direction rather than as an externally imposed boundary condition.

CCDR v7.10, 3.7.3 Chirality from the oriented terminal fold, paragraph 137; document SHA-256 `05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb`.

> Step 3 — The orientation is fixed, not random. The arrow ε_5 along n_5 is not a free coin-flip: it is inherited from the same monotone cascade ordering that orients everything else in the framework. The reduction flows strictly from higher to lower dimensionality (RVM monotonic cooling, §1.3; the dτ > 0 ordering of the companion Synthesis §9.3), and the CDT time foliation supplies the future-pointing temporal arrow e_0. The surviving 4D chirality is fixed by the product of the two arrows,

CCDR v7.10, 3.7.3 Chirality from the oriented terminal fold, paragraph 151; document SHA-256 `05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb`.

> OP20 — Uniqueness of the terminal orientation ε_5. Determine whether the cascade-flow arrow fixes ε_5 — and hence the handedness sign — uniquely from first principles, or whether ε_5 is a spontaneously selected sign, in which case our left-handedness is one of two a-priori-equal outcomes and the prediction content of §3.7.3 is the correlation CL9, not the absolute sign. Resolution path: overlap-Dirac on CDT (Resolution Path 4) with full anti-Hermitian structure; ties to OP5 closure.

Synthesis v3.9, 21.9.3 The oriented fold completes Stage 1(b), paragraph 659; document SHA-256 `b43628060d0424a3b23e2f2ab3dbef61764e1f04440d269044b3b79e385108a6`.

> Step 2 — The oriented fold makes one Weyl zero mode. Compactifying the terminal direction n_5 on the orbifold interval S¹/Z₂ splits the 5D Dirac field into 4D KK modes; the orbifold parity P : ψ(y) → ε_5 γ⁵ ψ(−y) keeps exactly one 4D chirality as the massless zero mode and lifts the other into the tower. Which chirality survives is the sign of ε_5. This is the domain-wall / overlap mechanism (Kaplan; Ginsparg–Wilson / Neuberger, already invoked in SM-D10 and Resolution Path 4), read as a consequence of the oriented compactification of the exact 5th direction.

### Minimal replacement

Use an explicit bulk spin module and both orbifold boundary projectors. GammaStar is 4D induced chirality. Keep spatial orientation/parity selection unresolved unless independently derived.

### Derivation and scope

For signature(+----), Gamma4=i GammaStar supplies 5D Clifford relations. The 5D complex Clifford algebra has two inequivalent irreducible algebra modules; its even/Spin action has the usual irreducible Dirac module. No independent 5D chirality anticommutes with all generators. Flat massless zero modes solve d_y psi=0. Equal eta0,etaPi select the same GammaStar eigenspace of dimension2; opposite signs select zero. A periodic circle without projection keeps both. Both boundary choices respect time/dimension order, so that scalar order cannot select eta.

### Consequences and falsifiers

Affected predictions: P-A30, SM-D11, CL9. Derive the actual boundary spectrum and orientation transport. Additional light opposite-chirality modes, an incompatible parity assignment, or failure of a separately defined signed correlation rejects the physical application.

## S103-R3 — Replace directional family counting with a spectral multiplicity obligation

**Status:** PROVISIONAL_REVISED_CANDIDATE; mathematical correction/support only, not physical adoption

### Original formulation

Synthesis v3.9, 21.2.2 Stage 2 — Three generations from the hexagonal Brillouin zone, paragraph 582; document SHA-256 `b43628060d0424a3b23e2f2ab3dbef61764e1f04440d269044b3b79e385108a6`.

> The CDT C-phase has a spatial geometry consistent with hexagonal-close-packed structure (from triple-junction topology and 6-fold simplex packing coordination). The hexagonal Brillouin zone has high-symmetry points Γ (zone centre), K and K’ (inequivalent zone corners), M (zone edge midpoints), A (zone top/bottom). The three inequivalent high-symmetry directions Γ–K, Γ–M, Γ–A correspond to the three fermion generations (light, intermediate, heavy). Fermions propagating along each direction experience different effective lattice potentials, giving identical gauge quantum numbers but different masses — standard crystal physics. The exact count of three generations follows from the count of three inequivalent high-symmetry directions on the hexagonal BZ.

Synthesis v3.9, 21.2.2 Stage 2 — Three generations from the hexagonal Brillouin zone, paragraph 583; document SHA-256 `b43628060d0424a3b23e2f2ab3dbef61764e1f04440d269044b3b79e385108a6`.

> The Koide ratio Q = (m_e + m_μ + m_τ)/(√m_e + √m_μ + √m_τ)² = 2/3 is then a theorem of hexagonal symmetry on a 3×3 Hermitian mass matrix with C₆ᵥ point-group symmetry, not a numerological coincidence. Quark Koide-like relations should hold with one-loop QCD self-energy corrections at the BZ boundary: Q_quarks = 2/3 + O(α_s/π). The CKM mixing matrix V_CKM = U†_uL · U_dL is the rotation between Γ-point gauge eigenstates and BZ-direction mass eigenstates; the CKM angles θ₁₂, θ₂₃, θ₁₃ are crystallographic misorientation angles between up-quark and down-quark BZ directions; the CP phase δ is the same phase that appears in the EPRL chiral amplitude (δ_CP ~ 10⁻³ from CDT simplicial chirality).

### Minimal replacement

Family count is the multiplicity of an actual common physical chiral gauge representation in a specified spectral problem; geometric direction labels are not a count. Do not assign a new numeric family prediction.

### Derivation and scope

The same hexagonal BZ supports H(k)=f(k)I_r for any orbital rank r. Direction labels stay unchanged while multiplicities vary. For any unitary C6v action, mI3 commutes with it; equal positive masses give KoideQ=1/3, contradicting a universal implication Q=2/3 from that symmetry alone. Additional mass/operator structure is indispensable.

### Consequences and falsifiers

Affected predictions: SM-D4, SM-D5, SM-D7. Any proposed operator must derive exactly the observed same-charge chiral copies and masses, rather than assume them. A wrong calculated spectral multiplicity or Koide value rejects that specific operator/mechanism.

## S103-R4 — Separate invariant quadratic-line mathematics from physical normalization

**Status:** PROVISIONAL_REVISED_CANDIDATE; mathematical correction/support only, not physical adoption

### Original formulation

CCDR v7.10, 3.7.1 The reduction co-vector: physics depends on which direction is folded, not only on k, paragraph 118; document SHA-256 `05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb`.

> Boundary (holographic) side. The induced metric on ∂V is h_{ab} = g_{ab} − (g·n_k)_a (g·n_k)_b / |n_k|² — the bulk metric with the n_k direction projected out. For an anisotropic bulk g, distinct choices of n_k give inequivalent h, hence inequivalent boundary CFT data, a distinct warp factor K(y) (§3.4), and distinct cascade-residue surface densities ρ_residue (the α_R term of the §3.6 functional). The holographically encoded theory therefore carries the index n_k: the boundary on which the reduced state is written is not merely (k−1)-dimensional, it is the specific (k−1)-dimensional quotient transverse to n_k.

CCDR v7.10, 3.7.1 The reduction co-vector: physics depends on which direction is folded, not only on k, paragraph 119; document SHA-256 `05dd5f3569c885081d1551796230becc92326ac17eb03e27a04f8df7ef489bdb`.

> Interior side. The Kaluza–Klein tower built on the folded direction has masses m_n ~ n / r(n_k) set by the compactification radius of that specific direction; the isometry spent by the fold is the one along n_k; and the surviving automorphism content of the C ⊗ H ⊗ O structure (§1.10, DA/O) — which factors remain as unbroken gauge symmetry — depends on which direction was used. Different folds leave different residual gauge structure on the 3+1D slice. The exact dimensions that have been compactified therefore enter both the interior effective theory and the boundary encoding directly, as the framework’s guiding assumption now requires.

Synthesis v3.9, 21.5 Honest scope statement and what is *not* derived, paragraph 637; document SHA-256 `b43628060d0424a3b23e2f2ab3dbef61764e1f04440d269044b3b79e385108a6`.

> What is not derived by the chain even in principle: (i) the choice of finite space F = C ⊕ H ⊕ M₃(C); this is taken as an input from the DA/O programme, with the cross-check provided by C ⊗ H ⊗ O, but the deeper origin of why this specific algebra rather than another remains an open question. (ii) The specific hexagonal C-phase geometry; this is observed in CDT simulations but the derivation of why the C-phase is hexagonal-close-packed rather than another lattice structure is not yet given. (iii) The exact AS fixed-point values G, α; these are computed in continuum AS work but the joint AS-on-CDT calculation has not been completed.

### Minimal replacement

Retain unadorned P7 path-image modules and add a separately parameterized quadratic-object Clifford branch. Never equate coordinate I5, Hermitian h, vanishing isotropic q and a selected bilinear tensor.

### Derivation and scope

Actual cycles give an absolutely irreducible rank4 sector with an invariant symmetric nondegenerate witness. Schur makes its invariant bilinear space a line. Scalar automorphisms lambda I preserve the unadorned representation but act on bilinear forms by lambda^2; no nonzero invariant normalized form is selected by that object alone. Choosing a nonzero form and orientation gives a legitimate separate Clifford functor and an unordered pair of half-spin module classes.

### Consequences and falsifiers

Affected predictions: physical gauge/chirality identification remains unresolved. A physically selected form/lift must be derived upstream and preserve all actual overlaps. Failure of those equations rejects that application, not the original fixed-atlas obstruction.

## Comparison and unchanged baseline

The original finite chain is false at its final inclusion; the revised finite chain is valid but does not derive a continuous gauge group. The original unconditional single-zero-mode inference is replaced by an explicit conditional boundary-domain theorem with outcomes 0 or one Weyl class. The direction-count family inference is replaced by an unresolved operator/multiplicity calculation. The Q-free Clifford experiment is a separate mathematical category, not a repair of the old Q/A3 theorem.

No new numerical SM prediction follows. The sequential local cascade, least-occupancy default with all ties, operational source q=1, full atlas and15:0, and all historical receipts are unchanged. P-A30/SM-D11/CL9 require an explicit convention-independent observable map before sign comparisons can be predictions; no absolute spatial sign is fixed by monotonic cooling alone. Physical gauge selection, state functor, Lorentz Spin, Dirac domain and family index remain independent missing inputs.

## Continuation implementation evidence

The R4 mathematical candidate now has explicit actual-loop lifts `U/t`, with exact Clifford coefficients and displayed positive-root equations `t²=s`, plus full Fock/H_F descent, finite weights/kernels and native-output guards. These finite computations do not adopt a physical form,orientation or lift sign and do not change the source-native physical status of R1–R4. The missing physical-closure predicate makes a unique globally minimal physical premise cut nonidentifiable from these finite facts; a separately labelled relative contract has explicit omission witnesses.
