# Author decision packet — computed consequences (Session 80)

No adoption state changed in Session 80 (AD-25 NOT YET). Each decision below lists what the v15 graph computes if it is taken; ratification never moves a TARGET_SHAPED premise to GENERIC (R5).

| Decision requested | Current state | Consequence if YES | Consequence if NO |
|---|---|---|---|
| Ratify SP-3 (refinement stability) as GENERIC | GENERIC, provisional | provisional flag removed; no STRUCT change (SP-3 is non-selective) | reclassified TARGET_SHAPED by a new erratum; no STRUCT change |
| Ratify SP-9 (anomaly freedom) as GENERIC | GENERIC, provisional | provisional flag removed; S5 / anomaly lattice unchanged | anomaly-based multiplicity equalities become conditional on a TS premise |
| Ratify X_TENSOR_SECT as GENERIC | GENERIC, provisional | sector-wise carrier native-schema for S6 / mass | S6 and mass results become conditional on a TS carrier |
| Adopt F_ALIGN | TARGET_SHAPED, adoption NONE | diagonal U(F) family symmetry available; class stays TARGET_SHAPED (G6) | product family group ∏ U(d_λ) only |
| Adopt MULT-F(3) or X16 | TARGET_SHAPED, adoption NONE | author-column S6 and D-AX become CONDITIONAL on a TS premise; NTS column unchanged | S6 NO_GO[UNDERDETERMINED] |
| Adopt A3 | TARGET_SHAPED, adoption NONE | author-column S1–S5, S7–S11 CONDITIONAL (P7); D-AX-1F conditional in the author state | P7 author column BLOCKED |
| Accept D-STRAT scoped (special remainder OPEN) | P7.DSTRAT80 DERIVED (scoped), DSTRAT80_FULL BLOCKED by the OPEN remainder | D-STRAT closed as a parameterised classification | remainder stays a next-phase task |
| Ratify A1, X-TENSOR, X25 (Session 79 provisional) | provisional | flags removed | reclassification by erratum |

Single-premise effects on the P7 GATE (author + one premise): see `docs/audit/TASK4661_PLUS_TYPED_GRAPH.json` (struct_table, antichains).
