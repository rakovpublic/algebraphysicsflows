# MCDT endpoint (Session 82, T5116–T5135; AD-34)

Universe: the 94 EXT premises of graph v17 (classes {'GENERIC': 34, 'TARGET_SHAPED': 48, 'AUTHOR_DEFINITION': 2, 'CONVENTION': 10}) and G_min on U82_star. Entailment: the Java graph evaluator (Session82StructGate) re-run by an independent Python evaluator (check_independent82 C9).

## Certificate

| property (§8.9) | result | status |
|---|---|---|
| sufficiency | NTS ∪ part derives P7.STRUCT82.GATE for all 12 parts (Java + independent C9) | PROVEN_COMPUTER_ASSISTED |
| necessity | no TARGET_SHAPED premise in every part; NTS premises needed by every part: SEL_B.P7, X10.P7, X_GAUGE.P7, X_TENSOR.P7 | PROVEN_COMPUTER_ASSISTED (as a statement about alternatives) |
| independence | every premise of every part is needed by that part (12/12) | PROVEN_COMPUTER_ASSISTED |
| irreducibility in G_min | A3 irreducible; MULT_F_3, EXT_SEDS3, X14, T-COLL, INT_* not expressible in the star grammar | BLOCKED_WITH_EXACT_REASON |
| endpoint | NTS + one part ⇒ S1–S11 (gate) | CONDITIONAL |

## P_min

| # | P_min part (TARGET_SHAPED, over NTS) |
|---|---|
| 0 | A3.P7, EXT_SEDS3.P7 |
| 1 | A3.P7, MULT_F_3.P7 |
| 2 | EXT_SEDS3.P7, T_COLL.P7 |
| 3 | EXT_SEDS3.P7, X14 |
| 4 | MULT_F_3.P7, T_COLL.P7 |
| 5 | MULT_F_3.P7, X14 |
| 6 | A3.P7, INT_FLUX_SELECT.P7, INT_T2FLUX.P7 |
| 7 | A3.P7, INT_FLUX_SELECT.P7, SCALAR_U1_FLUX.P7 |
| 8 | INT_FLUX_SELECT.P7, INT_T2FLUX.P7, T_COLL.P7 |
| 9 | INT_FLUX_SELECT.P7, INT_T2FLUX.P7, X14 |
| 10 | INT_FLUX_SELECT.P7, SCALAR_U1_FLUX.P7, T_COLL.P7 |
| 11 | INT_FLUX_SELECT.P7, SCALAR_U1_FLUX.P7, X14 |

Verdict (T5135): **CONDITIONAL** — the endpoint is reached from NTS plus any one of the 12 parts. Because irreducibility in G_min cannot be tested for the S6 premises, the word *minimal* is restricted to the antichain (inclusion-minimal) sense; the §8.9 'minimal' claim is BLOCKED (T5124, T5134).
