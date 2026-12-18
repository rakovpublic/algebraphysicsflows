# SST-83 — structural SM theorem: terminal verdict (T5301–T5325)

**SST83_NOT_CLOSED_WITH_EXACT_REASON.** Form (a) fails: A3 has no native derivation (D_FOLD is absent from the predating texts; dictionary-search-83). Form (b) fails containment necessity on the v18 gate: of 60 sufficient packages, 52 contain a [SEL] member (the other 8 reach selection through D_FOLD + H_UNIQUE) and 15 contain a [FAM] member (the other 45 use EXT_SEDS3 or the flux packages); entailment necessity holds for both (60/60). **Strongest proved conditional theorem:** HC + T_pre + Λ_gen⁻ + [SEL] + [FAM] ⊢ S1 ∧ … ∧ S11 (P7.STRUCT83.GATE CONDITIONAL), where Λ_gen⁻ = Λ_gen minus {D_FOLD, H_UNIQUE, EXT_SEDS3, INT_FLUX_SELECT, INT_T2FLUX, SCALAR_U1_FLUX}; relative to Λ_gen⁻ both classes are necessary (gate BLOCKED with [SEL] alone, with [FAM] alone, and with neither), independent ([SEL] on U83, [FAM] on Ufam) and irreducible ([SEL] in G_min^R1 on U83, non-vacuous; [FAM] in G_fam on Ufam, non-vacuous but tautological on T). Failed-certificate bits 7. SM NOT_DERIVED; 0/54 N-gates.

## Certificates (sst83-certificate-83)

| Certificate | [SEL] | [FAM] |
|---|---|---|
| R1 class | A3.P7, CURIE.P7, DESCENT.P7, SP_2.P7, TAU_TRANSPORT.P7, T_COLL.P7, X14 | MULT_F_3.P7 |
| Independence | INDEPENDENT[U83]: 13 T_nat models with A3, 71 without | INDEPENDENT[Ufam]: T-models with and without m = 3 |
| Containment necessity | 52 / 60 packages — FAILS | 15 / 60 packages — FAILS |
| Entailment necessity | 60 / 60 | 60 / 60 |
| Necessity relative to Λ_gen⁻ | gate BLOCKED without [SEL] | gate BLOCKED without [FAM] |
| Irreducibility | G_min^R1 on U83: every R1 class meeting A3 contains a non-Σ model (E ≤ 2^16 < 2^84). Note: A3 itself is not R1-definable | G_fam on Ufam: 15 weaker candidates, 0 sufficient (tautological on T) |

## Derivation chain (gate column Λ_gen⁻ + [SEL] + [FAM])

| Component | Status | Λ_gen⁻ only | +[SEL] only | +[FAM] only |
|---|---|---|---|---|
| S1 | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED |
| S2 | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED |
| S3 | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED |
| S4 | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED |
| S5 | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED |
| S6 | CONDITIONAL | BLOCKED | BLOCKED | CONDITIONAL |
| S7 | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED |
| S8 | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED |
| S9 | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED |
| S10 | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED |
| S11 | CONDITIONAL | BLOCKED | CONDITIONAL | BLOCKED |
| GATE | CONDITIONAL | BLOCKED | BLOCKED | BLOCKED |

## What SST-83 does not say (T5323)

- It is not a native SM derivation: [SEL], [FAM] and 12 Λ_gen members are not derived from HC.
- It does not adopt D_FOLD, H_UNIQUE or any Session 83 premise (AD-45 NOT YET).
- It does not move any physical N-gate (0/54) and does not import P7 statuses to P1/P8/P9.
- dim N = 3 is a numerical coincidence, not a family carrier.
- D-STRAT completeness for k = 3, 4, 5 is not claimed.
