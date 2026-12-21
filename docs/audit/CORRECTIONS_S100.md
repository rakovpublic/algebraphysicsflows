# Corrections S100 (E29-E36, SF1; locks C40-C60)

Session 100 (T8061-T8230), structural / algebraic only: no physical identification, no premise adoption (AD-97 NOT YET, AD-85 pending), q_source = 1 HARD_CORE, STRICT governs, SPLIT_ALL separate, CI_NOT_RUN.

| id | location | issue | repair (S100) | actual repair tasks | regression evidence |
|---|---|---|---|---|---|
| E29 | groupimp/src/main/java/mathematics/topology/ConstrainedEvolutionTheory.java (trigger: base point with chi(base) = 1 on I1) | S99 I1 E1 first hit was vacuous: the base point lies on Sigma | relabel BY_CONSTRUCTION[initial datum on Sigma]; new off-surface instance (content 61, chi0 = 1/2) through fold-first-hit | T8137, T8138 | Session100CriticalDerivationTest#firstHitAndTrigger; checker FH.* |
| E30 | CCDRFinitePathSession99Operations fold-directional-saturation | the §3.7.2 occupancy tensor was folded into the ABSENT directional-saturation status | separate OccupancySelection op group (occupancy tensor, E_min, q_sel, q_frame); chi_a stays ABSENT (AD-213) | T8076-T8084 | Session100CriticalDerivationTest#occupancyTensorAndSelection; checker OT1.*, OT2.* |
| E31 | fold-retrigger RETRIGGER_IMMEDIATE[61/31] | the 61/31 value is CD1 with f = 0 on box (1,2,3,5), L_1 = 1, not the fixture content law | cascade-capacity-ratio reproduces 61/31 with f typed NO_TRANSFER; timing typed by sign(phi - f) | T8107-T8109 | Session100CriticalDerivationTest#capacityTimingBurst; checker CD1.chi+_f0=61/31(S99 E31) |
| E32 | fold-kk-action NATIVE_ACTION_ABSENT | KK action criterion not evaluated against Q99-3.7.1c | fold-kk-action-criterion QuoteCriterionResult (AD-222 not adopted) | T8186, T8187 | Session100CriticalDerivationTest#fermionicRealizationAndChiral (fold-kk-action-criterion); checker KA1.* |
| E33 | S99 section 6.5 extensions | extension scope incomplete | six E33 targets: FiniteCategory, RootSystem, MatrixLie, SpinGeometry, LocalBRST, FiniteDiracModuli (extend or written negative proof) | T8195-T8200 | Session100CriticalDerivationTest#constrainedEvolutionSystemAdditions (six extensions through MathTool) |
| E34 | tools/session99/verdicts99.py | task evidence collapsed into shared status strings | verdicts100 assigns task-specific assertion ids; verifier checks uniqueness | T8212, T8218 | verify_session100 TASK.assertion_ids_unique / TASK.evidence_specific |
| E35 | S99 H1 table | duplicated n = 3 row | regenerate the table from code; verifier checks distinct n | T8225 | verify_session100 DOC.h1_rows_distinct (FOLD_EVENT_THEOREM_S100.md H1 table, one row per n) |
| E36 | live public head fa02f96d | missing paths, coverage regressions, tracked 24.7 MB monolith, pax header, modes, flattened history | S100-MERGE -s ours restores the S99-FINAL tree; public delta and fix-up note | T8064, T8221, T8222 | check_public_tree100.py; verify_session100 FILES.* / PUB.* |
| SF1 | CCDR_v7_10_EN.docx §3.7.2 bridging proposition (line 257) | argmin U_a = argmin I_{k-1}(fold a) fails for uniform box (1,1,1,3) under both exponent readings | SelectionRuleComparison records both rules and the disagreement set; AD-219 default (least occupancy primary) | T8091-T8093 | Session100CriticalDerivationTest#selectionRulesSF1; checker SF1.* |

Pointer drift in the preregistration: `ERRATA_S100.json` (frozen at S100-PREREG) names planned task numbers and planned test names (e.g. `firstHitOffSurface`, `sf1Witness`) that
were assigned before the task list was laid out against the code. The record stays unchanged (preregistration is immutable); the two right-hand columns above are the actual
tasks and the actual test methods / checks that carry each regression. No erratum was dropped.

SF1 exact witness: uniform box (1,1,1,3): U = diag(1/4, 1/4, 1/4, 9/4), least occupancy selects axes {0, 1, 2} (q_sel = 3), while the isoperimetric rule selects axis 3 under both
exponent readings (scale-invariant 2/3, literal 3/4) - `SELECTION_RULES_DISTINCT[least occupancy [0, 1, 2], capacity [0, 1, 2], isoperimetric scale-invariant [3], literal [3] (SF1, Q100-3.7.2b-8)]`.

Session corrections found while producing S100 evidence (repaired before RESULTS):

- `fold-occupancy-tensor` id collided with the S96 operation of the same name: the S100 operation is `fold-occupancy-tensor-v2` (carrier `S100OccupancyTensorResult`); the S97
  `OccupancyTensorResult` is the precursor and is unchanged.
- Javadoc task labels on Session100Pipeline / SST100Inputs / Session100Integration / SST100Result / E8KacGradings / FermionicRealizationTheory pointed at the wrong task ranges;
  corrected to T8206 / T8207-T8211 / Block F T8168-T8185 / Block G T8186-T8205 (comment-only change).
- FIXTURE first hit (I1 content 61) is confined to `fixture_only` in the evidence and never enters STRICT or SPLIT_ALL (Rule 187).
- Maven all1880: the eight Session 100 extension-hook operations added to legacy algebras made `ConcreteAlgebrasTest.all1880...` fail first with
  `expected:<25> but was:<23>` (line 525), an S100-introduced regression that would have masked the pre-existing NPE. Repaired: the legacy expected-value table now
  excludes exactly those eight operations (each is dispatched through AlgebraFlow in Session100CriticalDerivationTest); the chunk again fails only with the pre-existing
  NullPointerException (line 532; line 524 on S99-FINAL), which stays classified, not masked.
