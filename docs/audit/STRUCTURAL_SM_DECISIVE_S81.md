# Structural SM — decisive classification (Session 81)

**Session 81 CURRENT (T4831–T5000) — input `012be2a9` + Session 80 tip `49e9db4e`, structural mode, gate v16 (2026-12-17):** **SM NOT_DERIVED; D-AX and D1 NOT reached; D-AX-1F / D1-1F CONDITIONAL on A3; 0/54 N-gates.** Selection: pair theorem (dims 5 / 3 / 1) and CA-A3 proved; CA-Σ M3 falsified; Clifford-fold realisations exist but are not unique; no native fold→A0 map (NO_GO_SCOPED); descent blocked; X-CLIFFOLD + DESCENT ≡ A3 (R1), A3 stays TARGET_SHAPED. D-STRAT: remainder reduced to Stab([p])-orbits on Gr(k, Λ²C⁵); k ∈ {0, 1, 9, 10} and generic strata closed, special loci 2 ≤ k ≤ 8 BLOCKED; Σ_SM still 6 types. Families: finite graded index fixed by input; T² / scalar flux / lattice attain every integer (MECHANISM_INSERTED); CP¹, Gr(3,5), OG(5,10) MECHANISM_FAILS; Gresnigt Cl(10)-S₃ reproduced only with Q₁ → −Q₁, sectors W ⊕ W*, MECHANISM_INSERTED; triality / E8 / Jordan NO_GO_SCOPED. P7 STRUCT81 GATE: author BLOCKED, all extensions CONDITIONAL, NTS UNDERDETERMINED, NTS + A3 BLOCKED. +15 operations (4310).

**Verification:** compile clean offline, exit 0, 23.5 s; focused Maven PASS 84/84 (failures 0, errors 0, skipped 0), exit 0, 265.2 s; independent Python PASS 12/12 (1.4 s); verify_session81 PASS 18/18. Full suite NOT_RUN_RESOURCE_LIMIT. CI_NOT_RUN — Co-Scientist cannot launch CI in this session.

## P7 STRUCT81 gate table (v16)

| Comp | Author | All ext. | NTS | No ext. | NTS + A3 | D-STRAT node (scoped, same for every row) | NTS + X-CLIFFOLD + DESCENT | Antichains (TS premises) |
|---|---|---|---|---|---|---|---|---|
| S1 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | CONDITIONAL | 18 (A3.P7, CLIFFOLD.P7, DESCENT.P7, SP_2.P7, T_COLL.P7, X14) |
| S2 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | CONDITIONAL | 9 (A3.P7, CLIFFOLD.P7, DESCENT.P7, SP_2.P7, T_COLL.P7, X14) |
| S3 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | CONDITIONAL | 9 (A3.P7, CLIFFOLD.P7, DESCENT.P7, SP_2.P7, T_COLL.P7, X14) |
| S4 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | CONDITIONAL | 9 (A3.P7, CLIFFOLD.P7, DESCENT.P7, SP_2.P7, T_COLL.P7, X14) |
| S5 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | CONDITIONAL | 9 (A3.P7, CLIFFOLD.P7, DESCENT.P7, SP_2.P7, T_COLL.P7, X14) |
| S6 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | BLOCKED | DERIVED | BLOCKED | 8 (D0_EQ_M.P7, EXT_SEDS3.P7, INT_FLUX_SELECT.P7, INT_T2FLUX.P7, MULT_F_3.P7, SCALAR_U1_FLUX.P7) |
| S7 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | CONDITIONAL | 18 (A3.P7, CLIFFOLD.P7, DESCENT.P7, SP_2.P7, T_COLL.P7, X14) |
| S8 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | BLOCKED | 5 (A3.P7, T_COLL.P7, X14) |
| S9 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | BLOCKED | 5 (A3.P7, T_COLL.P7, X14) |
| S10 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | BLOCKED | 5 (A3.P7, T_COLL.P7, X14) |
| S11 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | CONDITIONAL | DERIVED | BLOCKED | 5 (A3.P7, T_COLL.P7, X14) |
| GATE | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | BLOCKED | DERIVED | BLOCKED | 20 (A3.P7, EXT_SEDS3.P7, INT_FLUX_SELECT.P7, INT_T2FLUX.P7, MULT_F_3.P7, SCALAR_U1_FLUX.P7, T_COLL.P7, X14) |
| S6_count | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | BLOCKED | DERIVED | BLOCKED | 4 (EXT_SEDS3.P7, INT_FLUX_SELECT.P7, INT_T2FLUX.P7, MULT_F_3.P7, SCALAR_U1_FLUX.P7) |
| S6_completeW | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | BLOCKED | DERIVED | BLOCKED | 8 (D0_EQ_M.P7, EXT_SEDS3.P7, INT_FLUX_SELECT.P7, INT_T2FLUX.P7, MULT_F_3.P7, SCALAR_U1_FLUX.P7) |
| S6_align | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | BLOCKED | DERIVED | BLOCKED | 8 (D0_EQ_M.P7, EXT_SEDS3.P7, F_ALIGN.P7, INT_FLUX_SELECT.P7, INT_T2FLUX.P7, MULT_F_3.P7, SCALAR_U1_FLUX.P7) |

## Terminal objectives

- **T4970. D-AX assessment.** — NO_GO[UNDERDETERMINED]: D-AX not reached: every antichain of P7.L5.families81 contains a TARGET_SHAPED integer source (MULT_F_3, INT flux, EXT_SEDS3; minimal antichain size 2) and the GATE needs A3 or a relabelling. [scoped no-go]
- **T4971. D-AX-1F assessment.** — CONDITIONAL CONDITIONAL_ON[A1, A3, X23a, X10, SEL-B, X-GAUGE, X-TENSOR]: D-AX-1F: one-family structure conditional; minimal TARGET_SHAPED set {A3}; X-CLIFFOLD + DESCENT is a relabelling (R1). [conditional]
- **T4972. D-STRAT assessment.** — PARTIALLY_PROVEN: D-STRAT: scoped DERIVED (P7.DSTRAT81), complete BLOCKED by the special remainder (P7.DSTRAT81_FULL); Sigma_SM multiple (6). [computer-assisted on a finite declared class] for the scoped part.
- **T4973. D1 / D1-1F assessment.** — NO_GO[UNDERDETERMINED]: D1 (definition unchanged) not reached: NTS UNDERDETERMINED on every P7 STRUCT81 component; D1-1F conditional on {A1, A3, X23a, X10, SEL-B, X-GAUGE, X-TENSOR} as in Session 80. [scoped no-go]
- **T4977. Final structural theorem (Session 81 form).** — PROVEN_AND_IMPLEMENTED: Final structural theorem (Session 81 form): native content (stabiliser package, chirality, anomaly freedom, sectors) holds on every stratum; line-specific content needs A3 (TARGET_SHAPED; CA-A3 / X-CLIFFOLD equivalent, not native); the family integer is an input (flux, MULT_F_3 or imported S3), neutral d0 separate; no physical gate promoted. [proved on the declared class]
- **T4978. What the theorem does not say.** — PROVEN_AND_IMPLEMENTED: Excluded: dynamics, masses, mixing, physical N-gates (0/54), native status of any unproved premise, and any claim that the external S3 or a topological index derives three families. [proved on the declared class]

## Selection terminal

- **T4855. ★ Selection terminal theorem (Session 81).** — NO_GO[UNDERDETERMINED]: Selection terminal (Session 81): outcome (b) only as a relabelling: X-CLIFFOLD + DESCENT + A1 select the line (P7.L4.cliffold_route81) because, by CA-A3, they are equivalent to A3 (R1); no native predating source and no native fold-to-A0 map exist (T4854); hard-core-compatible countermodels with several fold planes exist (T4856). A3 stays TARGET_SHAPED; native selection UNDERDETERMINED over U80. [scoped no-go]
- **T4875. Block B summary.** — PROVEN_AND_IMPLEMENTED: Block B summary: pair theorem and CA-A3 proved; CA-Sigma M3 falsified; fold realisations exist but are not unique; no native fold-to-A0 map; descent blocked; X-CLIFFOLD TARGET_SHAPED; selection outcome (b) only via R1 relabelling, A3 irreducible; next blocker: a registered native map from fold data to A0. [proved on the declared class]

## Family terminal

- **T4910. ★ FAM-GEN index terminal verdict.** — NO_GO[UNDERDETERMINED] · MECHANISM_INSERTED: FAM-GEN index terminal: T^2 / scalar flux / lattice: MECHANISM_INSERTED (integer = chosen flux); CP^1: MECHANISM_FAILS[one irreducible module, not copies]; Gr(3,5), OG(5,10): MECHANISM_FAILS[3 never attained]; native X_F: BLOCKED (T4897). S6.count, completeW, align not derived natively. [scoped no-go]
- **T4936. ★ Sedenion/Cl(10)-S₃ terminal verdict.** — PROVEN_COMPUTER_ASSISTED · MECHANISM_INSERTED: Terminal: external construction reproduced exactly (with the sign correction Q1 -> -Q1); relative to CCDR the threefold selector is the order of an imported sedenion automorphism, the sector modules are W (+) W*, not W, and the chirality is a label: MECHANISM_INSERTED; class EXT_SEDS3 TARGET_SHAPED (100100), adoption NONE. [computer-assisted on a finite declared class]
- **T4950. Block E summary.** — PROVEN_AND_IMPLEMENTED: Block E summary: Cl(10)-S3 reproduced (sign-corrected) and ruled out as a native P7 mechanism (inserted order 3, W (+) W* modules); triality no-go; CP^1 / O(2) falsified; E8 / Jordan no-go; best current direction: none native - the family integer remains an input. [proved on the declared class]

## D-STRAT

- **T4883. D-STRAT terminal statement.** — PARTIALLY_PROVEN: D-STRAT terminal: scoped classification DERIVED (P7.DSTRAT81 = S80 scoped classification + remainder reduction, k in {0, 1, 9, 10} closed, generic strata and moduli for every k, Sigma_SM count 6); complete classification not reached: special orbits for 2 <= k <= 8 BLOCKED_WITH_EXACT_REASON (missing: enumeration of Stab([p])-orbits on special loci of Gr(k, Lambda^2 C^5)). [computer-assisted on a finite declared class] for the scoped part.

Next: T5001 — a registered native map from fold data to A0 (or its exact absence on a larger catalogue), enumeration of the special D-STRAT loci 2 ≤ k ≤ 8, and a native compact X_F with transport; no physical gate without a dynamics phase.
