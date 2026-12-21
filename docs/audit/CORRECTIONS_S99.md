# Corrections S99 (E23-E28, locks C25-C39)

Session 99 (T7891-T8060), structural / algebraic only: no physical identification, no adoption (AD-97 NOT YET), STRICT governs, SPLIT_ALL separate, CI_NOT_RUN.

| id | location | finding | lock | repair (S99) | regression evidence |
|---|---|---|---|---|---|
| E23 | CCDRFinitePathSession98Operations fold-bifurcation-adm; EquivariantBifurcationAlgebra kasner_circle_spectral_flow | both run on CompactificationRankTheory.kasnerCircleTidal() (tidal operator) labelled ADM | C2/C26 | T7922: ADM delta-H family A(p) = -I - p 1^T on the Kasner circle, gauge-reduced log-time state; tidal family relabelled; regression test | Session99CriticalDerivationTest#e23AdmFamilyNotTidal; verifier L26/M26 |
| E24 | CCDRFinitePathSession98Operations fold-index-family | hard-coded vacuum point (-1/2,1/2,1/2,1/2) in a production op | C29 | T8033: consumes a typed carrier from fold-reset-map; point moved to tests | Session99CriticalDerivationTest#e24IndexFamilyTyped; catalog fold-index-family : CarrierTransitionResult |
| E25 | CascadeRecurrence.select | LEAST_OCCUPANCY / SHORTEST_AT_TRIGGER fall through to default: return -1 | C28 | T7946: exhaustive switch, SHORTEST_AT_TRIGGER on trigger-surface extents, LEAST_OCCUPANCY only with a content model else SELECTION_RULE_NOT_IMPLEMENTED | fold-cascade-dynamics selection_rule_status (explicit SHORTEST_AT_TRIGGER; SELECTION_RULE_NOT_IMPLEMENTED otherwise); verifier L28/M28 |
| E26 | QStarStructureAnalysis.qMorphisms | root-only certification: 276/277 candidates undecided because local Q is known only at component roots | C32 | T7966-T7985: local-q-fibre / q-plane-transport at non-root vertices with holonomy certificates; root-only counts kept as regression | q-plane-transport holonomy 6/6; verifier L32 |
| E27 | S98 evidence ledger | one Maven method as evidence for T7738/40/41/42/45/46/47 and T7736/T7739; declared examples labelled NATIVE | C33 | T8047: per-task assertion IDs; DECLARED provenance on declared families | ledger: one task-specific pointer per task (Rule 181); verifier R181/N181 |
| E28 | CCDRFinitePathSession97Operations fold-avalanche | calls the legacy FoldEventRankAnalysis.avalanche builder | AD-205 | T7947-T7949: delegate to fold-cascade-recurrence via MathTool; six acceptance tests | AD-205 tests ad205* (6); S97 hash b9518643... preserved |

Additional S99-session corrections (found while producing evidence, repaired before VERIFY):

- **S99-FLOW-FIX (63e3d4a3)**: `BianchiCosmology.comparator` rendered `Rational[]` values by identity (`[Lmathematics.numbers.Rational;@...`) inside two GR-comparator status strings, so the
  status was not deterministic across JVM runs. Found by the double-export determinism check; repaired (element-wise rendering), evidence regenerated.
- **E28 serialisation**: the rerouted `fold-avalanche` lambda first captured the MathTool (`ConcreteMathematics`), which broke
  `ConcreteAlgebrasTest#registersConcreteLegacyAlgebrasAndKeepsInstancesIsolated` (NotSerializableException). Repaired with a static runner bound at registration; the lambda captures
  nothing; the S97 hash is unchanged.
- **AD ledger header**: `AUTHOR_DECISIONS_S99.json` carried `"rules_new": "158-169"` (copied from S98); corrected to `170-181` (text fix, no decision changed).
