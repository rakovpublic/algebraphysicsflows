# PR-MCDT-82 — Minimal Conditional Derivation Theorem endpoint (AD-34)

Operations: `CCDRFinitePath.mcdt-endpoint-82`, `CCDRFinitePath.gate-antichain-82`, `CCDRFinitePath.premise-classes-82`. Tasks T5116–T5135.



* Target: T_nat ∪ P_min ⊢ S1 ∧ … ∧ S11 with S1–S11 verbatim from the Session 71 gate (S1_S11_SOURCE.md) and S6 split into S6.count / S6.completeW / S6.align.
* Universe: the v17 pre-pass (T5115) gate model — monotone premise → component dependency graph of Session 71/79/81 typed graphs; model class = premise valuations (all subsets of the declared premise set). Entailment = gate evaluation; necessity = deletion countermodel (valuation dropping one premise fails a target component); independence = valuation satisfying all other premises with the premise false and recorded registered mathematical countermodel; irreducibility in G_min = only for selection premises expressible in G_min (A3 family); other premises: OPEN (not expressible in G_min).
* P_min = inclusion-minimal TARGET_SHAPED parts of the gate antichains (S81 reported 20 antichain members). Verdict vocabulary: proved formal endpoint / CONDITIONAL endpoint / BLOCKED. An MCDT is not a native SM derivation and changes no N-gate.
