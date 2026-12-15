# Author Decision Packet — Session 67 (Part 1 state)

Counterfactual consequences only. **No extension is adopted; `author_approved = false` for every entry.** A scenario-enabled query is not an author decision. Register: `docs/audit/TASK2121_PLUS_EXTENSION_REGISTER.json` (v3). Graph: `docs/audit/TASK2121_PLUS_TYPED_GRAPH.json`.

"Logical need" (F) means that *some* additional specification is required; it never means that the listed candidate is forced.

| Ext | Logical need | Single-scenario change (nodes) | Filled |
|---|---|---|---|
| X1a | F | 0 (synergy +1 with X1b) | Part 2 |
| X1b | F | 0 | Part 2 |
| X2 | F | 3 | **Part 1** |
| X3 | F | 1 | Part 2 (Block D) |
| X4 | F | 1 | Part 2 |
| X5 | S | 1 | **Part 1** |
| X6 | S | 1 | **Part 1** |
| X7a | S | 1 (synergy +13 with X7b) | Part 2 |
| X7b | S | 0 | Part 2 |
| X8 | S | 1 | Part 2 (Block G) |
| X9 | S | 1 | Part 2 (Block H) |

With every scenario enabled the P1 Level-A sink is still BLOCKED: the residual mathematics is {M-1 continuum limit, M-2 positivity at all sizes, critical point, EWSB, one Higgs doublet}.

## X1a — action locality class
Alternatives: count/Regge action; hinge-local higher terms; non-local terms. Known: count family is 3-dimensional at fixed T (T2138); upward-closure lemma (T2181) shows some specification is needed in every enlargement, not that Regge is forced. *Consequences to be computed in Part 2.*

## X1b — couplings and phase
Alternatives: (κ₀, Δ) in the de Sitter phase with κ₄ critical; a running coupling u(m) > u*(m). A running coupling must diverge with m (T2209, T2246). *Part 2 (Block D).*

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
*Part 2 (Block D).*

## X4 — scale
*Part 2.*

## X5 — species lift (computed in Part 1)
Alternatives: (a) complexification + polarisation e₊ (native: J e₊ J⁻¹ = 1 − e₊); (b) irreducible Q(√5,√13) transport (untested in Part 1); (c) a further native 2 → 1 reduction.
Consequences: the polarisation is native and reduces 4 → **2** tastes (e₊H = S ⊕ S, residual algebra M₂(Q(i))); the native holonomies reduce the commutant to Q(i), so they split the taste degeneracy but do not define a single-species projector. X5 is therefore still needed for one species; enabling X5 changes `P1.L1.single_species`, which feeds N1 only together with X6, X7a, X7b.

## X6 — carrier / product premise (computed in Part 1)
Alternatives: (a) product D = D_KD⊗1 + Γ_KD⊗D0 with algebra 1⊗A_F; (b) with the full C(V)⊗A_F; (c) another carrier.
Consequences: grading is **native** ({D0, Γ_int} = 0 ⇒ {D, Γ} = 0), KO-6 signs with J = 1⊗σ, D self-adjoint for Euclidean⊗h; first order holds for (a) and **fails** for (b) (J = id fails; front/back opposite action holds but has no unitary J: rank mismatch at 14 of 15 vertices). X6 is reduced to the algebra/first-order choice. Enabling X6 changes `P1.L2.product_triple`.

## X7a, X7b — Majorana block and σ-vacuum
*Part 2.* Pair synergy +13 nodes.

## X8 — family source
Round lens and Hopf sectors are closed (Lichnerowicz). Flux / T² / genus: *Part 2 (Block G).*

## X9 — radion stabiliser
*Part 2 (Block H).*
