# Premise ledger Λ_all (Block D, T5236–T5255)

|Λ_all| = 28 = |[SEL]| 7 + |[FAM]| 1 + |Λ_gen| 20 (disjoint). v18 gate antichain: 60 members (v17: 20); new premises in v18 antichains: 7; dropped: 0.

**Erratum E83-4.** In v15–v17 the S8–S11 consumers (P7.L4.s9_alg79, P7.L1.s10_alg79, P7.L4.s11_alg79, P7.L6.yukawa79) depended on the stale P7.L4.selection_chain79, so the Session 80–82 routes (DESCENT/CLIFFOLD, TAU_TRANSPORT, CURIE) never reached the gate; the S82 statement 'new S82 routes are never minimal' was an artifact. v18 adds Session 83 lifts (*_s83) consuming selection_chain83; old nodes unchanged.

## [SEL] and [FAM]

- [SEL] = A3.P7, CURIE.P7, DESCENT.P7, SP_2.P7, TAU_TRANSPORT.P7, T_COLL.P7, X14 — R1-certified against A3 on the 84 T_nat models of U83 (TCOMP 84/84, X14 line orbit 84/84, CURIE 84/84, DESCENT/TAU definitional, SP_2 rank 84/84).
- [FAM] = MULT_F_3.P7 — R1-certified on the T-models of Ufam.

## Λ_gen verdicts

| Premise | Class | Verdict | In Λ_gen⁻ | Served | Evidence / exact reason |
|---|---|---|---|---|---|
| A1.P7 | GENERIC | INDEPENDENT[U83] | yes | S1,S2 | U83 witness: N_DIST holds and A1 fails (non-A1 star), and T_nat models where both hold (universe-u83-finite-83, independence83) |
| CLIFFOLD.P7 | TARGET_SHAPED | BLOCKED_WITH_EXACT_REASON | yes | S1,S2 | edge realisability by two reflections is a theorem (fold-pair-83: every A1 edge, free lambda), but the dictionary clause fold = A0 normal is the D_FOLD content, absent from the predating texts |
| D0_EQ_M.P7 | TARGET_SHAPED | INDEPENDENT[Ufam] | yes | S6 | Ufam: models with the remaining T-conditions and d0_total != m (nu16 = 0 still possible: d0_total = m + 16 n) |
| D_FOLD.P7 | TARGET_SHAPED | BLOCKED_WITH_EXACT_REASON | no | S1,S2 | jointly entail A3 (fold-plane theorem) but are not R1-equivalent to A3 (A3 is a star property; they constrain cascade histories); absent from the predating texts (dictionary-search-83): stronger than [SEL], not adopted |
| EXT_SEDS3.P7 | TARGET_SHAPED | BLOCKED_WITH_EXACT_REASON | no | S6 | sufficient for S6 in a v17 package; R1 equivalence with MULT_F_3 is not representable on Ufam (flux / external degree data are not Ufam atoms): stronger than or equal to [FAM], uncertified |
| F_ALIGN.P7 | TARGET_SHAPED | INDEPENDENT[Ufam] | yes | S6 | Ufam: models with the remaining T-conditions and no alignment |
| H_UNIQUE.P7 | TARGET_SHAPED | BLOCKED_WITH_EXACT_REASON | no | S1,S2 | jointly entail A3 (fold-plane theorem) but are not R1-equivalent to A3 (A3 is a star property; they constrain cascade histories); absent from the predating texts (dictionary-search-83): stronger than [SEL], not adopted |
| INT_FLUX_SELECT.P7 | TARGET_SHAPED | BLOCKED_WITH_EXACT_REASON | no | S6 | sufficient for S6 in a v17 package; R1 equivalence with MULT_F_3 is not representable on Ufam (flux / external degree data are not Ufam atoms): stronger than or equal to [FAM], uncertified |
| INT_T2FLUX.P7 | TARGET_SHAPED | BLOCKED_WITH_EXACT_REASON | no | S6 | sufficient for S6 in a v17 package; R1 equivalence with MULT_F_3 is not representable on Ufam (flux / external degree data are not Ufam atoms): stronger than or equal to [FAM], uncertified |
| N_DIST.P7 | GENERIC | INDEPENDENT[U83] | yes | S1,S2 | U83 witness: A1 holds and N_DIST fails (repeated label), and T_nat models where both hold |
| SCALAR_U1_FLUX.P7 | TARGET_SHAPED | BLOCKED_WITH_EXACT_REASON | no | S6 | sufficient for S6 in a v17 package; R1 equivalence with MULT_F_3 is not representable on Ufam (flux / external degree data are not Ufam atoms): stronger than or equal to [FAM], uncertified |
| SEL_B.P7 | GENERIC | BLOCKED_WITH_EXACT_REASON | yes | S1,S7,S8,S9,S11 | bosonic W-valued selector: no certified universe of selector fields; derivation from HC + T_pre not found |
| SPINZ4.P7 | TARGET_SHAPED | ELIMINABLE | yes | S6 | entailed by D0_EQ_M and mbar = 0 (nu16 = 15 (m - mbar) + d0_total = 16 m = 0 mod 16): eliminable relative to Lambda_gen, not independent |
| X10.P7 | CONVENTION | ELIMINABLE | yes | - | convention: native symmetry acts transitively on the frame choices and the endpoint outputs are representative-independent (S78 T4336, T4509/T4521) |
| X22.P7 | GENERIC | BLOCKED_WITH_EXACT_REASON | yes | S1,S2 | component of the A1 label definition (rank-one labels / cone admissibility); every U83 model satisfies it by construction, so U83 certifies no countermodel |
| X23a.P7 | AUTHOR_DEFINITION | INDEPENDENT[U83] | yes | S1,S2 | U83 witness: N_DIST holds and A1 fails (non-A1 star), and T_nat models where both hold (universe-u83-finite-83, independence83); X23a is the A1 admissibility clause of the label definition (author definition in its predating part) |
| X23b.P7 | GENERIC | BLOCKED_WITH_EXACT_REASON | yes | S1,S2 | component of the A1 label definition (rank-one labels / cone admissibility); every U83 model satisfies it by construction, so U83 certifies no countermodel |
| X_GAUGE.P7 | GENERIC | BLOCKED_WITH_EXACT_REASON | yes | S10 | G'' is computed, but the existence of an independent G''-valued link field is a field-content premise with no certified universe |
| X_TENSOR.P7 | GENERIC | INDEPENDENT[Ufam] | yes | S3,S7,S8 | Ufam: models with the remaining T-conditions and no independent carrier (product universe; scope: flag encoding) |
| X_TENSOR_SECT.P7 | GENERIC | BLOCKED_WITH_EXACT_REASON | yes | S3,S6 | sector-wise generalisation (AD-24, SP panel NOT YET under AD-28): not separately represented on Ufam |

Counts: DERIVED_FROM_HC 0, INDEPENDENT[U83] 3, INDEPENDENT[Ufam] 3, ELIMINABLE 2, BLOCKED_WITH_EXACT_REASON 12.

## Primacy (T5246)

| Premise | Class | G1–G6 | Primacy |
|---|---|---|---|
| A1.P7 | GENERIC | 111111 | - |
| A3.P7 | TARGET_SHAPED | 111100 | - |
| CLIFFOLD.P7 | TARGET_SHAPED | 110100 | candidate first stated in the Session 81 prompt (AD-29); v7.10 sections 1.1-1.2 describe fold events but contain no Clifford reflection or A |
| CURIE.P7 | TARGET_SHAPED | 110100 | first formulated in Session 82 (Curie principle at a star) |
| D0_EQ_M.P7 | TARGET_SHAPED | 111110 | first formulated in Session 81 (AD-32 split S6.count / S6.completeW) |
| DESCENT.P7 | TARGET_SHAPED | 111100 | first formulated in Session 81 (PR-DESC-1) |
| D_FOLD.P7 | TARGET_SHAPED | 110100 | first formulated in Session 83 (PR-CHR-83); CCDR v7.10 section 3.7.1 defines fold addresses (n_k, eps_k) as physical frame directions but st |
| EXT_SEDS3.P7 | TARGET_SHAPED | 100100 | Gresnigt, Phys. Lett. B 880 (2026) 140782 (external, 2026) |
| F_ALIGN.P7 | TARGET_SHAPED | 111110 | introduced in Session 80 to state the uniform schema X-TENSOR(F) |
| H_UNIQUE.P7 | TARGET_SHAPED | 110100 | first formulated in Session 83 (PR-CHR-83); CCDR v7.10 section 1.2 allows different cascade histories in different patches |
| INT_FLUX_SELECT.P7 | TARGET_SHAPED | 100100 | Session 71 X16 (three families) restated as a flux / degree choice |
| INT_T2FLUX.P7 | TARGET_SHAPED | 110110 | magnetised torus is an external pilot (Session 81) |
| MULT_F_3.P7 | TARGET_SHAPED | 100110 | Session 71 X16 (three-family input) |
| N_DIST.P7 | GENERIC | 111111 | - |
| SCALAR_U1_FLUX.P7 | TARGET_SHAPED | 111100 | first formulated in the Session 81 prompt (T4900) |
| SEL_B.P7 | GENERIC | 111111 | - |
| SPINZ4.P7 | TARGET_SHAPED | 110110 | AD-37: Spin-Z4 identification of the P7 structure is a premise; bordism group cited from Garcia-Etxebarria-Montero 2019 |
| SP_2.P7 | TARGET_SHAPED | 111100 | first formulated in the Session 80 prompt |
| TAU_TRANSPORT.P7 | TARGET_SHAPED | 110100 | first formulated in Session 82 (PR-TAU-82) |
| T_COLL.P7 | TARGET_SHAPED | 111110 | - |
| X10.P7 | CONVENTION | 111111 | - |
| X14 | TARGET_SHAPED | 110100 | - |
| X22.P7 | GENERIC | 111111 | - |
| X23a.P7 | AUTHOR_DEFINITION | 111111 | - |
| X23b.P7 | GENERIC | 111111 | - |
| X_GAUGE.P7 | GENERIC | 111111 | - |
| X_TENSOR.P7 | GENERIC | 111111 | - |
| X_TENSOR_SECT.P7 | GENERIC | 111111 | Session 79 X-TENSOR (PR-XT-1) generalised sector-wise by AD-24 |

Adoption: no Session 83 premise adopted; AD-45 NOT YET.
