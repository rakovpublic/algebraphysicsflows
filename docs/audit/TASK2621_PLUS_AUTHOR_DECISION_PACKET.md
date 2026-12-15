# Author Decision Packet v2 — Session 68 (T2635, T2689, T2710, T2736, T2759)

Register: `docs/audit/TASK2621_PLUS_EXTENSION_REGISTER.json` (schema v4). Graph: `docs/audit/TASK2621_PLUS_TYPED_GRAPH.json`.

**Author decisions (15 Dec 2026, decided_by author):** X1a PROVISIONAL, X3 PROVISIONAL (α > 7/12), X4 ADOPTED. Every other entry is NONE, including the new H1, H2 and Y1. The legacy flag `author_approved` stays **false** everywhere and is separate from `adoption_state`. Results that use an adopted or provisional entry carry `CONDITIONAL_ON[X1a:PROVISIONAL, X3:PROVISIONAL, X4:ADOPTED, X2:SCENARIO=…]`. Enabling a scenario is still only a counterfactual query.

Under the author state, the graph has 37 DERIVED, 6 CONDITIONAL, 6 NUMERICAL, 22 NO_GO_SCOPED, 7 UNDERDETERMINED, 75 BLOCKED and 50 OPEN nodes. No gate or sink is derived (SM NOT_DERIVED, 0/36).

| Ext | State | Need | Single change (nodes) | Session 68 evidence | Native attack still open |
|---|---|---|---|---|---|
| X1a | PROVISIONAL | F | 0 (synergy +1 with X1b) | T2627–T2628: ALT_HINGE/ALT_NONLOCAL change ⟨N⟩ already at first order (m = 2, T = 3) | locality selection from the texts |
| X1b | NONE | F | 0 | couplings stay symbolic; cells evaluated at y = z = u = 1 only | T2652–T2655 (phase/critical point) |
| X2 | NONE | F | 4 | trajectory results all assume M1 (T2647–T2651) | measure from texts; T2653 |
| X3 | PROVISIONAL | F | 2 | Whitney mass matrices PD at α = 3/4; α ≤ 7/12 rejected (det G₃₂ = 0 at 7/12) | T2644–T2645 |
| X4 | ADOPTED | F | 1 | symbolic lattice scale a; no numerical value used | — |
| X5 | NONE | S | 1 | KD zero modes = 16 tastes on T⁴ (T2656) | T2722–T2725 |
| X6 | NONE | S | 2 (+P1.L6.yukawa_operator, B8) | B3 theorem: product fluctuations are base-independent | T2718–T2719 |
| X7a | NONE | S | 1 (synergy +13 with X7b) | — | T2726–T2729 |
| X7b | NONE | S | 0 | UNDERDETERMINED: σ sign set by the free moment ratio (T2744, T2746) | T2745, T2747 |
| X8 | NONE | S | 1 | commutant flux F gives a uniform index but is anomalous; other mechanisms have a free integer (T2693, T2698) | T2694–T2697, T2700–T2704 |
| X9 | NONE | S | 1 | Casimir sign fixed by the spin structure (+16 / −46) | T2750–T2754 |
| H1 | NONE (new) | S | 1 | Ω¹ = Y = 16 (four doublets); restricting to weak + T3R gives one doublet, but that is the extension | T2668, T2670–T2672 |
| H2 | NONE (new) | S | 1 | spectral class is cutoff-dependent (witness Φ_w) | T2678, T2680 |
| Y1 | NONE (new) | S | 1 | D0² = 1 means degenerate masses per taste | T2682–T2684 |

With every extension enabled (counterfactually), the P1 Level-A sink still needs the minimum repair set listed in `TASK2621_PLUS_PROOF_DEPENDENCIES.json`. Session 68 moved one-doublet and mass-spectrum selection onto H1/H2, so that set no longer contains them.

## Evidence that would revoke a provisional decision
- **X1a (count/Regge locality).** Revoke if one of the following holds:
  - a hinge-local or non-local term is derived from the CCDR texts; or
  - such a term is shown to change a gate-relevant observable in the continuum limit.

  The finite first-order responses in T2628 are not enough on their own: they are nonzero, but finite.
- **X3 (Euclidean Gram, α > 7/12).** Revoke if any of these holds:
  - Lorentzian (no-Wick) amplitudes are shown to be required by a gate;
  - the α > 7/12 window is shown to exclude the physical phase;
  - Whitney mass PD fails for some admissible α.

  The general Gram-matrix theorem (T2643) rules out the last case for any nondegenerate Euclidean simplex.

## X4 — symbolic scale convention
The lattice scale stays a symbol, a. Every dimensionful output is a dimensionless number times a power of a. No session result fixes a, and no result depends on it numerically.

## H1 / H2 / Y1 — computed consequences (Block C)
- **H1.** With the native EW algebra, Ω¹_{D0} has dimension 32, and its self-adjoint part Y = 16 is four doublets.
  - Neither the first-order condition nor grading parity reduces this (T2667, T2673).
  - J is central and fixes Ω¹, so it is not a selector either (T2674a).
  - Unimodularity is automatic on the native generators (T2669).
  - Restricting the algebra to weak + T3R gives exactly one doublet. That restriction is H1 itself.
- **H2.** The spectral class depends on the cutoff (T2676):
  - With the double well g = (x−1)²(x−4)², the global minima include both D0 and the non-degenerate Φ_w = D0(P_l + 2P_q).
  - With the single well h = (x−1)², only D0 is a minimum.
  - The 8 directions in the orbit of D0 are exact moduli to all orders (T2675).
- **Y1.** D0² = 1, so all masses are equal in one taste (T2679). Splitting needs Y1, H2 or a taste mechanism (T2681).

## X8 — mechanism consequences (Block D)
- **Commutant flux F = (1,…,1).** It gives a uniform index and the correct chirality, but its anomalies are SU(2)²F = 4 and Y²F = −8, so it cannot be gauged.
- **Other mechanisms.** Magnetised T² (M), genus-g (deg E) and T²/Z₂ (M) each give a family number that is a free integer.
- **Verdict.** "3" is an input. X8 stays NONE.

## X5 / X6 / X7a (Block E)
- **B3 theorem.** For 1 ⊗ A_F, inner fluctuations equal Γ ⊗ ω_int, which is independent of the vertex. So no local gauge field is native.
- **Lattice links.** These give exact covariance, but they are an added construction (P1.L3.link_gauge_fields, not wired into the gates).
- No state changes.

## X7b / X9 (Block F)
- **Cutoff moments are free inputs.** Two bumps above the spectral bound B = 101 agree on the whole spectrum but differ in f₀ and f₄ (T2743).
- **σ-mass sign.** It flips at the moment ratio 2⟨D_KD²⟩ = 40/3 (T2744).
- **Casimir sign.** +16 for the periodic spin structure, −46 for the antiperiodic one (T2748–T2749).
- **Verdict.** Both X7b and X9 are UNDERDETERMINED. No vacuum is assumed.
