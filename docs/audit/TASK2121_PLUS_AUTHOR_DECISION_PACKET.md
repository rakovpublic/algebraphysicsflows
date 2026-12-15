# Author Decision Packet — Session 67 (Parts 1+2 state)

Counterfactual consequences only. **No extension is adopted; `author_approved = false` for every entry.** A scenario-enabled query is not an author decision. Register: `docs/audit/TASK2121_PLUS_EXTENSION_REGISTER.json` (v3). Graph: `docs/audit/TASK2121_PLUS_TYPED_GRAPH.json`.

"Logical need" (F) means that *some* additional specification is required; it never means that the listed candidate is forced.

| Ext | Logical need | Single-scenario change (nodes) | Native status after Part 2 | Filled |
|---|---|---|---|---|
| X1a | F | 0 (synergy +1 with X1b) | textual Regge form + extension (hinge-local exclusion) | **Part 2 (D)** |
| X1b | F | 0 | input; positivity gives only κ₄ < −ln u*(m) at fixed m | **Part 2 (D, K)** |
| X2 | F | 3 | no measure selected (F67-1) | **Part 1** |
| X3 | F | 1 | consistent convention iff α > 7/12 | **Part 2 (D)** |
| X4 | F | 1 | independent of everything (scaling) | **Part 2 (D, K)** |
| X5 | S | 1 | still needed (2 tastes) | **Part 1**, K |
| X6 | S | 1 | reduced to the first-order/algebra choice | **Part 1** |
| X7a | S | 1 (synergy +13 with X7b) | existence native; inclusion is the choice | **Part 2 (F)** |
| X7b | S | 0 | NO_GO_SCOPED (unweighted) / UNDERDETERMINED (weighted) | **Part 2 (F)** |
| X8 | S | 1 | NO_GO_SCOPED (single abelian flux) | **Part 2 (G)** |
| X9 | S | 1 | NO_GO_SCOPED natively (theorem: AdS only) | **Part 2 (H)** |

With every scenario enabled the P1 Level-A sink is still BLOCKED: the residual mathematics is {M-1 continuum limit, M-2 positivity at all sizes, critical point, EWSB, one Higgs doublet}.

## X1a — action locality class
Alternatives: count/Regge action; hinge-local higher terms (class dimension ≥ 22); non-local terms.
Computed (Block D, `cdt-action-map-67`): the count action and the standard CDT action are related by an exact map with det −1, (k₀,k₄₁,k₃₂) = (−κ₀−6Δ, κ₄+Δ, κ₄). On stacked configurations N₄₁ = 6N₀ − 20T, so Δ only adds a constant at fixed T; Δ is identifiable only with flips (affine rank 3 → 4). Textual part of X1a: Z = Σ_T exp(−S_Regge) (Synthesis §1.4 as quoted). Extension part: exclusion of hinge-local terms. With X1b and X2 the finite branch is exact (Z, profiles, order parameters; CONDITIONAL_ON[X1a, X1b, X2]); G(κ₀) and Λ(κ₄) are symbolic under X1a + X4. The global-count class has no Weyl² term.

## X1b — couplings and phase
Alternatives: a declared point (κ₀, Δ) with κ₄ tuned; a running coupling u(m) > u*(m).
Computed: the coupling point is an explicit input of `cdt-branch-67`; the phase label is never an output (finite branch is analytic: crossovers only). X2 + M1 positivity gives κ₄ < −ln u*(m) at fixed m (1.05935 at m = 1), shrinking with m; since sup u* = ∞ no fixed coupling is positive for all m, so X2 does not fix X1b (T2487). Labelled and unlabelled sums over T give different finite observables (m = 2, T = 3: ⟨N₀⟩ differs by −9/122).

## X2 — measure (computed in Part 1)

| Alternative | Exact positivity of the one-step stacked transfer | Status |
|---|---|---|
| M1 (labelled/|Aut| = 1/C(T)) | PD **iff** u > u*(m); u* = 0.3467, 0.5559, 0.8466, 1.2282, 1.6260, 1.9669 (m = 1..6), algebraic of degree 1, 2, 4, 8, 18, 64 | u*(m) non-decreasing, **unbounded** |
| M0 (unlabelled) | singular at m = 1, u = 1; indefinite at u = 1 for m ≥ 2; PD above its own threshold (m = 4: 1.4815) | threshold measure |
| G1 | PD above its own threshold (m = 1: 1.1225; m = 4: 1.5547) | threshold measure |
| G4 | never PD (exact certificate, every u > 0) | excluded by positivity |
| all-layer M1 (flips included) | windows only m = 1 (both) and m = 2 stacked; none for m = 2 with flips, m ≥ 3 | no window at larger m |
| two-step T² | PSD for every measure | selects nothing |

Consequences: (i) reflection positivity does **not** select M1 (F67-1); (ii) M1 has the largest pointwise positivity region among the four for m ≤ 4; (iii) at any fixed coupling one-step positivity fails at large enough m (NO_GO_SCOPED), so M1 positivity needs a running coupling (X1b) or a different transfer; (iv) the CCDR/Synthesis texts do not decide labelled vs unlabelled (T2230). Enabling X2 alone changes 3 nodes (`measure_M1rep`, `m1rep_positivity_finite`, `transfer_rp_finite`) and no gate.

## X3 — Wick prescription
Convention table: spacelike edge length² = 1, timelike length² = α (Euclidean), −α (Lorentzian); t := a_t²/a_s² = α for edge lengths (the Session 65 code uses a_s, a_t for triangle areas — symbol clash recorded). det Gram₄₁ = t/2 − 3/16, det Gram₃₂ = 3t/4 − 7/16. α → −α sends Lorentzian (3,1) data to Euclidean-admissible data **iff α > 7/12**; the Session 62 admissible α (3/4, 83/4, 327/100) all qualify. Consequence: X3 is a consistent convention on α > 7/12; it is not a theorem about the rotated path integral. Enabling X3 together with the native `wick_convention` node satisfies `P1.L0.wick`.

## X4 — scale
One scale datum (lattice spacing or one 4-volume), no fitted value. Every finite-branch quantity is dimensionless; rescaling is a countermodel showing X4 is independent of every other candidate pairwise **and** of all others jointly (the only candidate with the joint result). Needed for G, Λ, radion and B−L scales in physical units.

## X5 — species lift (computed in Part 1)
Alternatives: (a) complexification + polarisation e₊ (native: J e₊ J⁻¹ = 1 − e₊); (b) irreducible Q(√5,√13) transport (untested in Part 1); (c) a further native 2 → 1 reduction.
Consequences: the polarisation is native and reduces 4 → **2** tastes (e₊H = S ⊕ S, residual algebra M₂(Q(i))); the native holonomies reduce the commutant to Q(i), so they split the taste degeneracy but do not define a single-species projector. X5 is therefore still needed for one species; enabling X5 changes `P1.L1.single_species`, which feeds N1 only together with X6, X7a, X7b.

## X6 — carrier / product premise (computed in Part 1)
Alternatives: (a) product D = D_KD⊗1 + Γ_KD⊗D0 with algebra 1⊗A_F; (b) with the full C(V)⊗A_F; (c) another carrier.
Consequences: grading is **native** ({D0, Γ_int} = 0 ⇒ {D, Γ} = 0), KO-6 signs with J = 1⊗σ, D self-adjoint for Euclidean⊗h; first order holds for (a) and **fails** for (b) (J = id fails; front/back opposite action holds but has no unitary J: rank mismatch at 14 of 15 vertices). X6 is reduced to the algebra/first-order choice. Enabling X6 changes `P1.L2.product_triple`.

## X7a, X7b — Majorana block and σ-vacuum
**X7a.** Existence is native: 16 gauge-covariant, real, first-order KO-6 Majorana blocks on the internal factor (matches Session 64), 2 of them Y₊-neutral. Inclusion in D is not forced (Session 62 D2 countermodel satisfies first order + KO 6 without A_M). X7a is reduced to the choice "D contains A_M".

**X7b.** Product identity Tr(D_KD⊗1 + Γ⊗X)² = Tr D_KD² + Tr X² (quartic likewise): the KD factor, curvature, χ and radion terms enter uniformly, so for every positive moment set the global minimum has σ = 0 → **NO_GO_SCOPED** in the unweighted spectral class. In weighted gauge-invariant functionals the minimum moves to σ ≠ 0 from weight 3 → **UNDERDETERMINED** there. σ adds no radion term (vacuum depth b-independent) and does not enter the twisted index, so X7b cannot replace X8 or X9.

Consequences under X7b (CONDITIONAL): ray Y₊ = T3R + (B−L) (1-dim null space), residual algebra dimension 12, global form (SU(3)×SU(2)×U(1))/Z₆, anomaly traces zero, one neutral singlet (ν_R) in ker Y₊, see-saw block structure. Under X7a without X7b only the plane span{T3R, B−L} remains. Pair synergy +13 nodes.

## X8 — family source
Closed natively: native slabs (b₂ = 0), round lens/Hopf sectors (Lichnerowicz), universal flux (no universal direction in span{T3R, B−L}).
**Flux route:** 6 chiral blocks; on any closed oriented surface the index of a block of charge Q under flux q along aT3R + b(B−L) is qQ — never equal on all chiral blocks: **NO_GO_SCOPED** for a single abelian flux; q stays an input; genus is not native. The lattice Wilson–Dirac index on L×L tori (L = 4, 6, 8) equals −k (NUMERICAL), agreeing with the continuum formula. **Equivariant route:** BLOCKED (no native internal space with a group action; an order-three symmetry is not a chiral index). **Betti route:** closed natively (b₂ = 0). Needed beyond X8: internal metric/radius, flux quantum, non-abelian or orbifold structure. 3 was used only as a comparison target.

## X9 — radion stabiliser
Theorem (symbolic n): with only native terms {Λ, internal curvature B} the unique stationary point x* = −nΛ/((n+2)B) is a minimum iff B > 0, x* > 0, hence Λ < 0: **every minimum is AdS** (NO_GO_SCOPED natively). Λ > 0, B < 0 gives a runaway. One extra positive term is necessary and sufficient in the tested classes: with flux C x² a minimum needs ΛC/B² ≤ (n+2)²/(4n(n+4)) (1/3 at n = 2), Minkowski exactly at 1/4 (codimension 1), dS between. A Casimir-type x^(n+2) term gives dS without flux (its sign is not derived). X8 ⇏ X9 (r = 1/2 has no minimum) and X9 ⇏ X8.

## Reduced list after Block K (Part 2)

Pairwise relations (55 pairs): **20 independent** (scoped countermodels: X4 with all; X2 with X1a, X1b, X3, X5, X6, X7a, X7b, X8; X7b–X8; X8–X9), **2 implied** (X1b ⇒ X1a, X7b ⇒ X7a; definitional), 0 contradicted, **33 unknown** (listed in the register; not counted). Largest proved pairwise-independent set: {X2, X4, X7b, X8}. Independence from all others jointly: proved only for X4.

No candidate is eliminated. X7a is reduced to an inclusion choice; X5 is not implied by polarisation + first order. Minimal Level-A union (satisfiable Level-A gates, counterfactual): {X5, X6, X7a, X7b, X8}; the Level-A sink stays unsatisfied (continuum). Level B: no gate is reachable with all extensions, so no minimal set is defined.

## Session 67 Part 3 (T2596): computed consequences added

- **H1.** Select one Higgs doublet in the multiplicity space C^4 (End_g(Y) = M_4(C))? Without it: without it: 4 doublets, P1.L4.one_higgs_doublet NO_GO_SCOPED. Evidence: T2441, T2442.
- **H2.** Add non-spectral potential terms (break Tr Phi^4 / (Tr Phi^2)^2 = 1/n equality)? Without it: without it: degenerate masses at every spectral minimum, 5 non-gauge flat directions. Evidence: T2446.
- **Y1.** Select a non-universal Yukawa element in the 16-dimensional allowed space? Without it: without it: D0^2 = 1 (universal), no top dominance. Evidence: T2448, T2453.
- **Path-specific analogues** (P2, P3/P6, P4, P5) are listed in the extension register v3 (`path_specific_analogues`); none approved.
- Per-extension Part 3 consequences: `part3_consequences` in the register. `author_approved = false` for every entry; SM NOT_DERIVED, 0/36.
