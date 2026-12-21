# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW

# SESSION 98 — 170-TASK DECISIVE STRUCTURAL / ALGEBRAIC STANDARD-MODEL DERIVATION

## COMPACTIFICATION-RANK THEOREM (q_mode, q_shrink, q_fold, q_eff); POST-FOLD CARRIER BY KALUZA–KLEIN REDUCTION; ν-TRIGGER BRIDGE; STAGE-INDEXED CASCADE; FOUR NEW MANDATORY ALGEBRAS — EQUIVARIANT BIFURCATION, SPECTRAL-TRIPLE DEFORMATION, EXCEPTIONAL LIE REPRESENTATION, EQUIVARIANT INDEX; GENUINELY CONNECTED SM GRAPH

**SST-98 objective:** (i) close the **compactification-rank theorem**, i.e. prove the four separate rank statements for `q_mode`, `q_shrink`, `q_fold`, `q_eff` and never identify two of them without a proved map; (ii) remove `CARRIER_NOT_PRESERVED` by deriving the post-fold state through the source-quoted Kaluza–Klein reduction (Einstein frame), or prove an exact obstruction; (iii) derive or close the ν-trigger bridge (`NuTriggerBridgeResult`); (iv) replace the fixture avalanche with a stage-indexed symbolic recurrence under all three timing orders; (v) implement the four mandatory new algebras (AD-194) in the order EquivariantBifurcation → SpectralTripleDeformation → ExceptionalLieRepresentation → EquivariantIndex, each through the full four-layer architecture (§6), and use them on the actual CCDR objects; (vi) feed the SST gate from the typed outputs of the registered operations, not from fixtures, and close at least one native integration arrow or prove why none can close. Every arrow is a typed construction with exact hypotheses, a falsifier, provenance and a terminal verdict.

| Item                | Value                                                                                                                                                                                                                     |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Session             | 98                                                                                                                                                                                                                        |
| Allocation          | **T7721–T7890, exactly 170 tasks**                                                                                                                                                                                        |
| Date                | 21 December 2026                                                                                                                                                                                                          |
| Repository / branch | `https://github.com/rakovpublic/algebraphysicsflows` / `ccdr-derivation-audit`                                                                                                                                            |
| Task pointer        | T7721                                                                                                                                                                                                                     |
| Mode                | Structural / algebraic; implementation-first; theorem- and terminal-status-driven; numerology firewall                                                                                                                    |
| Main focus          | Compactification rank and carrier; ν bridge; cascade recurrence; four new algebras; connected SM graph                                                                                                                    |
| Governing policy    | STRICT (AD-94); SPLIT_ALL recomputed separately; AD-85 pending                                                                                                                                                            |
| Hard core           | Local, asynchronous reduction; "The k → k−1 reduction removes one spatial direction" (CCDR §3.7.1) ⇒ `q_fold = 1` per event (hard-core rule, not a GR result); local saturation `χ_D^sat → 1`; `OPEN_HYPOTHESIS_RANK_ONE` |
| Decisions           | AD-1–186 as recorded; **AD-187–193 ANSWERED_BY_AUTHOR (21 Dec 2026, §2.1)**; **AD-194 ANSWERED_BY_AUTHOR (four mandatory algebras)**; AD-195–199 new fail-closed defaults (§2.2)                                          |
| Adoption            | No new premise adopted; **AD-97 = NOT YET**                                                                                                                                                                               |
| Rules               | Rules 1–157 carried (including the S97 correction lock C1–C12); Rules 158–169 added in §3.12                                                                                                                              |
| Next pointer        | T7891                                                                                                                                                                                                                     |

---

# 0. MISSION AND NON-NEGOTIABLE RULES

## 0.1 Mission

The structural chain under test is

`native state X → update U_λ → linearisation L_X → critical space E_crit (q_mode) → J_mode→fold → W_fold (q_fold) → post-fold carrier X' (KK/Einstein frame) → re-trigger recurrence (q_eff) → native Q-generators and descent → A3 filtration/selection → finite spectral data (deformation-controlled) → exceptional / SM representation objects → index, chirality and anomalies`.

This is a test programme. A missing arrow stays `ABSENT`, `NOT_DERIVED`, `UNDERDETERMINED` or `NO_GO_SCOPED`. Do not replace a missing arrow with a supplied plane, hand-chosen eigenvector, invented update law, numerical ν, new length, renormalised exponents, fixture integration input, inserted orbifold, hard-coded SM subgroup or target count.

**Primary theorem target — the compactification-rank theorem (ASAP).** Four independent claims, each with its own verdict, plus the carrier claim:

| Claim         | Statement (to prove exactly, under stated hypotheses)                                                                                                                                                                                                   | Status entering S98                    |
| ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------- |
| R1 `q_shrink` | Vacuum Kasner, `n ≥ 3` spatial dims, nontrivial: `2 ≤ #{p_i > 0} ≤ n−1` (shrinking as `t → 0⁺`) and `1 ≤ #{p_i < 0} ≤ n−2` (shrinking as `t → ∞`); both bounds attained (e.g. `p = (2/n,…,2/n,(2−n)/n)`)                                                | GPT analysis; to prove                 |
| R2 `q_mode`   | Homogeneous ADM linearisation `A = −I − p𝟙ᵀ`: eigenvalue `−1` on `𝟙ᵀv = 0` (dim `n−1`), `−2` on `p`; after the linearised Hamiltonian constraint multiplicities `n−2` and `1`; hence `q_mode^fwd = 0`, `q_mode^bwd = n−1` under S97's sign convention | S97 T7597/T7598 (n = 3); generalise    |
| R3 `q_fold`   | `q_fold = 1` per CCDR event — **hard-core rule** (source §3.7.1), recorded as `HARD_CORE`, never as a GR consequence                                                                                                                                    | AD answers                             |
| R4 `q_eff`    | `q_eff ≤ D − 4` sequential rank-one events (endpoint rule), distinct from any direct rank-q event; table D = 5…11 → 1…7                                                                                                                                 | to prove with stage-indexed recurrence |
| R5 carrier    | Post-fold carrier: Einstein-frame Kaluza–Klein reduction maps `K_{D,0}` to `K_{D−1,1}`; iterates close on `K_{D−j,j}` with complete scalar-field metric/exponent transport; or exact scoped obstruction | **new; §3.3** |

Exit criterion: a mathematically complete rank classification in which no mode rank, shrink count or event count is identified with the fold rank without a proved map; and a derived post-fold carrier (or an exact no-go) so that a cascade beyond the first event is defined.

**Parallel targets.** ν bridge (§3.4); stage-indexed cascade (§3.5); occupancy Hessian (§3.6); four algebras (§3.7–§3.10, §6); Q morphisms, star 71, connected integration graph (§3.11).

## 0.2 Hard-core invariants

1. Local asynchrony; one spatial direction per event (`q_fold = 1`, hard core). Contrary mathematics is `HARD_CORE_TENSION[...]`, never adopted.
2. Several contracting axes (`q_shrink > 1`) or several unstable modes (`q_mode > 1`) are **not** a simultaneous multi-dimensional compactification.
3. Local saturation `χ_D^sat → 1` retained; saturation is not rank-one purity and not a fold direction.
4. Selection ≠ dynamics (Rule 149); degenerate eigenspace ≠ simultaneous fold (Rule 152).
5. No target-shaped constants: no `q = 1` in code, no numeric `ν`, `ν_bulk`, `γ`, `f`, `c_W`, `τ`, length, family count, SM subgroup, hypercharge or representation dimension in production code.
6. No new physical premise. AD-97 = NOT YET.
7. STRICT governs; SPLIT_ALL separate.
8. Every ★ task gets a terminal verdict.
9. Provenance classes: `NATIVE`, `DERIVED`, `SOURCE_CONDITIONAL[quote]`, `EXTERNAL_THEOREM[citation; hypotheses checked]`, `DECLARED`, `TRIVIAL_WITNESS`, `BY_CONSTRUCTION`, `HARD_CORE`, `FIXTURE`, `PREMISE_SUPPLIED`, `CONDITIONAL`, `NUMERIC_WITNESS`, `EXTERNAL_COMPARATOR`.
10. Never call a numerical observation a proof, a fixture a native input, a census a selection, an index a family count, or a cohomology group a physical multiplicity.
11. A task is terminal only when its evidence and limitations are recorded. Permitted non-success terminals include `NOT_RUN_RESOURCE_LIMIT`, `NOT_IMPLEMENTED_RESOURCE_LIMIT`, `SOURCE_INPUT_MISSING`, `UNDERDETERMINED`, `NO_GO_SCOPED`, and `NOT_DERIVED`; these are not disguised successes.
12. A class skeleton, empty operation, placeholder predicate, or `law(...)` text without executable domain validation is not implementation. Every mandatory new algebra must have at least one substantive vertical slice exercised through the production pipeline; unimplemented optional operations are reported explicitly.
13. Separate mathematical-core completion from breadth of implementation. Never dilute an exact result to claim coverage of all 170 tasks. Report completed, conditional, blocked, and resource-limited task counts separately.

## 0.3 S97 baseline to be reproduced, not silently rewritten

S97 terminals: STRICT and SPLIT_ALL `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`; 0/9 arrows closed; common origin `SEPARATE_PROGRAMMES`. Carried results (reproduce; do not re-derive by assertion):

- **Occupancy (T7566–T7590):** SOURCE_FAITHFUL `SOURCE_SPECIFICATION_INCOMPLETE`; SIGNED sign-indefinite (inertia [2,1,0] on the R-ENT fixture), four selectors disagree, matter-only argmin reversed by the Weyl part; POSITIVE_MEASURE PSD by premise (super-energy `T_0000 ≥ 0` on fixtures; k > 4 cited, not derived); R-ENT closes only with `[c_W] = L³`; R-MASS source conflict; literal reading `L⁻¹`. T7586: occupancy is a static functional, no native map to a dynamical mode.
- **Dynamics (T7591–T7620):** `UPDATE_LAW_ABSENT` in the source (no bulk field equation); GR-bulk branch SOURCE_CONDITIONAL; homogeneous ADM Bianchi-I linearisation spectrum `tλ ∈ {0 (×3), −1 (×2), −2 (×1)}` (n = 3), non-normal, direction-blind; selection theorem time-orientation dependent; `DYNAMICS_NOT_DERIVED`; finite-trigger shortest axis ≠ asymptotic shortest axis on 3/3 fixtures; `CARRIER_NOT_PRESERVED` (removing an exponent leaves vacuum Kasner iff `p_a = 0`); errata E16 (S50 T1166 GR sign) and E17 (S50 T1165 selects the least-focusing axis).
- **Trigger/rank (T7621–T7650):** T-PRED underdetermined (content law), T-DIR not derived, T-QUOT exact for boxes/axis zonotopes, volume-only for ellipsoids/zonotopes; T-RET underdetermined; `Q_MAX_UNDERDETERMINED`; `AVALANCHE_CONDITIONAL` (fixture chains (D, q_eff) = (5,1), (6,2), …); TIMING_ORDER_UNDERDETERMINED; `TRIGGER_TIME_UNDERDETERMINED` (constant comoving content: unique bracketed root, FIXTURE only).
- **Q (T7651–T7670):** DISCRETE_PROJECTOR_TRANSPORT (not Kato); 17 components: unique plane 2, family 14, none 1; 0 inter-component transitions; `GLUING_ABSENT`.
- **A3 (T7671–T7690):** Mumford census 84/84: 83 unstable, 1 stable (star 71); direct Kempf optima 83/83; HN types census; Kempf = HN `EXTERNAL_COMPARATOR_ONLY` (model equivalence not proved); E15 (S96 "semistable" used a different model); `A3_NOT_SELECTED`.
- **E8 (T7691–T7702):** 107 root-support representatives; 88 carriers; 87 W₀-classes; complete-as-generated 78/107; carriers without root support and `G_0`-conjugacy not covered; `E8_CARRIER_CLASSIFICATION_PARTIAL`.

S97 validation as reported: verifier 149/149, mutants 73/73; independent 48/48; Maven 7 chunks 207/0; CI_NOT_RUN.

## 0.4 Audit findings binding on S98 (from [`Session97_audit.md`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FSession97_audit.md "co-scientist-outputs/CCDR Standard Model derivation audit/Session97_audit.md"))

**Reproducibility.**

1. `verify_session97.py` reproduces **148/149** from `session97.bundle`: check A ("non-blind preregistration disclosed with the WIP ref") needs `refs/heads/session97-wip`, but the WIP ref and its commit `5196969d…` are **not in the bundle**.
2. Maven chunks s95, s94, s88_93, s80_86, s70_79 were run on the WIP-4 source tree, not on S97-FLOW/FINAL; that tree is not reproducible from the bundle. Only `focused` and `s96` ran on the FLOW tree.
3. `docs/audit/ARCHITECTURE_INVENTORY_S97.md` is malformed: its component table iterates a string character by character (one row per letter).

**Integration.** `sst97-arrow-certificate` / `sst97-gate` call `Session97Integration.standardInputs()`, which builds fixed sample inputs internally (e.g. Kasner `p = (−2/7, 3/7, 6/7)`). The gate therefore never consumes the outputs of the registered operations; S97's "0/9 arrows" is a census on fixtures, not a pipeline result.

**Cascade code.** `FoldEventRankAnalysis.avalanche` uses one `(χ₀, f, γ)` fixture for all stages, assumes immediate re-triggering, and selects the shortest remaining extent at each stage (an undeclared selection premise).

**Public tree (6th consecutive session).** Live head `dce43eb2c248ef76117f1e3d409437dcffaf49fe` ("upd", parent `9dfcbf5a`) has the S97 source code but is missing 47 paths:

- all S97 `docs/audit/*` documents and `docs/audit/evidence/session97/**` (10 documents + 22 evidence files);
- `docs/audit/inputs/Session92_audit.md`, [`Session93_audit.md`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FSession93_audit.md "co-scientist-outputs/CCDR Standard Model derivation audit/Session93_audit.md"), [`Session96_audit.md`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FSession96_audit.md "co-scientist-outputs/CCDR Standard Model derivation audit/Session96_audit.md");
- `docs/prompts/SESSION93…`, `SESSION94…`, [`SESSION97_PROMPT_T7551-T7720.md`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FSESSION97_PROMPT_T7551-T7720.md "co-scientist-outputs/CCDR Standard Model derivation audit/SESSION97_PROMPT_T7551-T7720.md");
- `docs/audit/SST96_LAYERED_STRUCTURAL_THEOREM.md`;
- 7 `mathematics-coverage/` shards;
- `.gitattributes`.

It also carries a stale `.gitignore`, tracked `mathematics-coverage.json` and `pax_global_header`, and 104 mode changes. Repair by a two-parent merge.

**Mathematical audit points (verified in the audit).**

- Kasner sign counts (R1) hold: one positive exponent forces `p = e_i`; all nonnegative forces triviality.
- ADM spectrum (R2) holds algebraically: `A p = −p − p(𝟙ᵀp) = −2p`.
- The KK Einstein-frame reduction of a vacuum Kasner point along axis `a` (§3.3) gives exponents with `Σp' = 1` and `Σp'² + ((n−1)/(n−2))π² = 1`, with `π` the scalar exponent; checked exactly on 12 rational cases. Example: `p = (−1/3, 2/3, 2/3)`, removing a 2/3 axis gives `p' = (1/5, 4/5)`, all positive.
- **Source line \~273** states: "The reduction flows strictly from higher to lower dimensionality (RVM monotonic cooling, §1.3; the dτ > 0 ordering of the companion Synthesis §9.3), and the CDT time foliation supplies the future-pointing temporal arrow e_0." This was not used by S97 for AD-190 (see AD-195).
- **Source lines \~15/21/77** distinguish `ν` (4D slice, OP11, `5.08 × 10⁻³`) from `ν_bulk` (bulk RVM, "much slower clock"); line \~519 states `dρ_vac/dt = −dρ_matter/dt`.

## 0.5 Correction lock carried from S97 (binding)

The S97 correction lock C1–C12 remains binding verbatim. In particular:

- tidal ≠ ADM linearisation;
- Kasner fixes no content law;
- `γ_(k,q)` for rank-q, stage-indexed `f_i`, `γ_i`, `r_i`;
- three timing orders;
- discrete transport ≠ Kato;
- supermodularity ≠ finiteness;
- Kempf = HN gated by model equivalence;
- support ≠ carrier;
- builders ≠ algebras.

## 0.6 Negative results are valid

Valid terminals include:

- `RANK_THEOREM[R1..R5]`, `HARD_CORE_TENSION[…]`;
- `CARRIER_PRESERVED[K_{D−j,j}]`, `CARRIER_NOT_PRESERVED[obstruction]`;
- `NU_TRIGGER_NOT_DERIVED`, `NU_TRIGGER_CONDITIONAL[RVM, k=4]`, `TIMING_ORDER_UNDERDETERMINED`;
- `MODE_FOLD_MAP_ABSENT`, `BRANCHING_AXIAL[…]`;
- `DEFORMATION_RIGID`, `DEFORMATION_MODULI[dim …]`, `OBSTRUCTED`;
- `EMBEDDING_NOT_DERIVED`, `EQUIVARIANT_INDEX_REGULAR_REPRESENTATION`, `CHIRALITY_NOT_DERIVED`;
- `GLUING_ABSENT`, `A3_NOT_SELECTED`, `E8_CARRIER_CLASSIFICATION_PARTIAL`;
- `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`.

---


## 0.7 Execution priority and resource discipline

The 170-task allocation is a tracking and evidence contract, not permission to overclaim. Execute in this order, without dropping or renumbering tasks:

1. **Mathematical core:** source/preflight and preregistration; R1–R4; KK R5 with the complete scalar carrier; ν bridge; corrected stage recurrence; occupancy second variation. These are the primary theorem deliverables.
2. **Mandatory algebra vertical slices:** implement all four AD-194 algebras in the required order. Each must have a real carrier, executable nontrivial predicate, at least one mathematically substantive operation, a positive and negative test, `ConcreteMathematics` instantiation, MathTool discovery, and one typed-flow invocation. A skeleton does not satisfy AD-194. Broader operations may be individually terminalised as `NOT_IMPLEMENTED_RESOURCE_LIMIT` rather than stubbed.
3. **Structural bridge and integration:** Q/A3/E8/index investigations, same-run typed integration, STRICT/SPLIT_ALL, regression and release. A graph arrow remains open unless its typed upstream evidence really exists.

At each block boundary, publish a compact capacity ledger: tasks completed with evidence; tasks conditional; exact no-gos; source-blocked; resource-limited. Do not spend the remaining budget polishing release prose while a core mathematical claim is still unverified. Conversely, do not sacrifice a reproducible release to force a mathematical closure. The 170 task IDs remain contiguous and each receives one terminal status.


# 1. INPUT STATE, PREFLIGHT, AND PROVENANCE

## 1.1 Mandatory source order

1. Fetch the live branch; record full SHA, tree, parents, time and dirty state. Expected `dce43eb2…`; refresh, do not assume.
2. Verify `session97.bundle` (sha256 `d17115055c1d0548…`; refs session80–86, 88–97; Session87 void per AD-86) and `RELEASE_S97.json`:
   | Tag         | Commit                                                       |
   | ----------- | ------------------------------------------------------------ |
   | S97-MERGE   | `52d928a4…`                                                  |
   | S97-PREREG  | `40df95a4…`                                                  |
   | S97-FLOW    | `b6ddd2f0…`                                                  |
   | S97-RESULTS | `5ac39969…`                                                  |
   | S97-VERIFY  | `f561d03b…`                                                  |
   | S97-FINAL   | `2a003d88d878afcaa3355542833d371348d65ab8`, tree `9c7c96b6…` |
   Record that the WIP ref is absent from the bundle.
3. Read `SESSION97_HANDOFF.md`, `SESSION97_REPORT_T7551_PLUS.md`, `CORRECTIONS_S97.md`, [`Session97_audit.md`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FSession97_audit.md "co-scientist-outputs/CCDR Standard Model derivation audit/Session97_audit.md") (input `docs/audit/inputs/Session97_audit.md`), and `docs/audit/inputs/Session90–96_audit.md`. Missing inputs are recorded; never synthesised.
4. Reproduce S97 verification at S98-MERGE (T7725) before any change.
5. Inventory every class/operation in §6.2 before editing.
6. Quote the CCDR source for:
   - χ_k, `U_a`, `c_W`;
   - §3.7.1 ("removes one spatial direction"; frame `e_0…e_{k−1}`; induced metric `h_ab = g_ab − (g·n_k)_a(g·n_k)_b/|n_k|²`; "Kaluza–Klein tower built on the folded direction has masses m_n \~ n/r(n_k)");
   - line \~273 (orientation);
   - §1.3 RVM, lines \~15/21/77/519 (`ν`, `ν_bulk`, `dρ_vac/dt = −dρ_matter/dt`);
   - line \~1403 (k = 4 → 3 is BH formation, the only observable transition);
   - endpoint rule and N ≤ 11 (line \~341).

   Numeric values are quoted but firewalled.
7. Freeze the S98 preregistration before any production `src/main` edit; if probing precedes it, disclose and **include every cited ref in the bundle**.

## 1.2 S97 terminal ledger carried into S98

- Occupancy: static functional; no mode.
- Dynamics: GR-conditional, direction-blind, orientation-dependent.
- Carrier: not preserved in vacuum Kasner.
- Rank: `Q_MAX_UNDERDETERMINED`.
- Q: local only.
- A3: star 71 unique stable; not selected.
- E8: partial.
- Integration: fixture census, 0/9.

## 1.3 Provenance and exactness

Every output record carries:

- operation ID and input carrier;
- assumptions, source quote ID, domain predicate;
- exact/numeric status and certificate;
- falsifier;
- provenance class and dependency IDs;
- terminal status.

Exact arithmetic (ℚ, number fields, exact algebraic numbers) for all finite statements. Certified intervals for transcendental quantities. Every `EXTERNAL_THEOREM` record lists the citation, the exact hypotheses, and an exact check of each hypothesis on the instance.

---

# 2. DECISION LEDGER — AD-187–199

## 2.1 AD-187–194: answered by the author (21 December 2026) — binding

| Decision                             | Author answer                                                                                                                                                                                                                                                                                                                                                                                                          | Operational consequence                                                                                                                                                                                                                                                                                                |
| ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **AD-187 — Adapters**                | **YES.** Legacy-builder calls accepted for S97; byte-identical SHA-256 suffices for adapter compatibility.                                                                                                                                                                                                                                                                                                             | S98: typed results are canonical; S96/S97 adapters are deprecated export compatibility only; re-derive adapter rows from typed results with identical hashes (T7883).                                                                                                                                                  |
| **AD-188 — c_W**                     | **KEEP OPEN.** No new length scale and no agent-invented bulk-to-boundary map.                                                                                                                                                                                                                                                                                                                                         | Keep the boundary anomaly coefficient (dimensionless, source "≈ 1/(8π²)") as a separate typed object from the dimensionally unresolved bulk coefficient.                                                                                                                                                               |
| **AD-189 — Content law**             | **FIXTURE ONLY.** Constant comoving content only for tests.                                                                                                                                                                                                                                                                                                                                                            | Physical `χ(t)` and trigger time stay underdetermined; stage-dependent `f_i`, `γ_i` symbolic unless source equations exist.                                                                                                                                                                                            |
| **AD-190 — Time orientation**        | **NOT DETERMINED.** Report both orientations.                                                                                                                                                                                                                                                                                                                                                                          | Never select an orientation to force an instability direction or a desired rank (see AD-195 for the source line \~273 investigation, which cannot override this answer).                                                                                                                                               |
| **AD-191 — Q gluing**                | **INVESTIGATE ONLY.** Canonical shared-vertex morphisms.                                                                                                                                                                                                                                                                                                                                                               | Require intertwining, invertibility, composition and loop consistency; no clique closure; no STRICT arrow closure.                                                                                                                                                                                                     |
| **AD-192 — Star 71**                 | **INVESTIGATE ONLY.**                                                                                                                                                                                                                                                                                                                                                                                                  | Unique stable configuration = candidate A3 locus; not promoted to the selected physical star without a native Q/history selector.                                                                                                                                                                                      |
| **AD-193 — E8 beyond root supports** | **YES, BOUNDED.**                                                                                                                                                                                                                                                                                                                                                                                                      | Preregister candidate limits, runtime/memory limits, stopping conditions and independent-check requirements before execution; if the budget is exhausted, `E8_CARRIER_CLASSIFICATION_PARTIAL` stands.                                                                                                                  |
| **AD-194 — New algebras**            | **YES, all four mandatory**, in order: `EquivariantBifurcationAlgebra`, `SpectralTripleDeformationAlgebra`, `ExceptionalLieRepresentationAlgebra`, `EquivariantIndexAlgebra`. Extend (do not duplicate) `ReductiveIncidenceInvariantAlgebra`, `TannakianReconstructionAlgebra`, `MatrixLieRepresentationAlgebra`, `FiniteDiracModuliAlgebra`, `SpinGeometryAlgebra`, `LocalBRSTCohomologyAlgebra`. No new GIT algebra. | Each new algebra is a `ConcreteAlgebra` subclass instantiated in `ConcreteMathematics`; its CCDR-specific operations are registered on `CCDRFinitePathAlgebra` via `CCDRFinitePathSession98Operations`; full §6 pipeline; no parallel engine; never hard-code `q = 1`, three families or SM representation dimensions. |

## 2.2 AD-195–199: new fail-closed defaults

| Decision                                         | Default                                                                                                                                                                                                                                                                                                                                                                            | Consequence                                                                                                                   |
| ------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| **AD-195 — Source line \~273 and orientation**   | Quote it. It fixes the **orientation of `e_0`** (future-pointing, CDT foliation) and the monotone direction of the cascade, but **not** whether the local region is on an expanding or a contracting branch (state data). AD-190 stands: both Kasner orientations reported.                                                                                                        | Question to author: may the future-pointing `e_0` plus a declared local collapse branch be used as a CONDITIONAL orientation? |
| **AD-196 — KK reading of the post-fold carrier** | The source's "Kaluza–Klein tower built on the folded direction" and induced metric `h_ab` support a SOURCE_CONDITIONAL[GR_BULK, KK] carrier map: dimensional reduction along `n_k`, Einstein-frame rescaling in the reduced dimension. Investigate; not adopted.                                                                                                                   | Track A carrier claim R5.                                                                                                     |
| **AD-197 — ν vs ν_bulk**                         | Distinct quantities. `ν = 5.08 × 10⁻³` (4D slice, OP11) never enters a bulk (k > 4) trigger; `ν_bulk` is symbolic. A ν-dependent trigger is admissible only at k = 4 → 3 (BH formation) and only SOURCE_CONDITIONAL[RVM].                                                                                                                                                          | Track B.                                                                                                                      |
| **AD-198 — Cited external theorems**             | Equivariant branching lemma (Golubitsky–Stewart–Schaeffer), Lyapunov–Schmidt reduction, crossing-form spectral flow (Robbin–Salamon), Hochschild vanishing for separable algebras, Atiyah–Bott / Atiyah–Segal localisation, Atiyah–Patodi–Singer, Vinberg/de Graaf criteria may be used as `EXTERNAL_THEOREM` with every hypothesis checked exactly on the instance; never NATIVE. | All new algebras.                                                                                                             |
| **AD-199 — Release reproducibility**             | Every ref cited in release/handoff/verifier is in the bundle; all Maven chunks run on the FINAL source tree; no environment-dependent verifier check.                                                                                                                                                                                                                              | Block A/H.                                                                                                                    |

## 2.3 Adoption and unresolved decisions

No default is an adoption. AD-97 = NOT YET. AD-85 pending. AD-166–172 and AD-180–186 remain as recorded. New questions start at **AD-200**.

---

# 3. MATHEMATICAL TARGETS AND CORRECTIONS

## 3.1 Track A — the four ranks (R1–R4)

- **R1 (vacuum Kasner sign counts).** Let `n ≥ 3` be the number of spatial dimensions and let `p` satisfy `Σp_i = Σp_i² = 1`. Exclude the trivial points `p=e_i`. Prove:
  - `2 ≤ #{p_i>0} ≤ n−1` and `1 ≤ #{p_i<0} ≤ n−2`;
  - `p_i ≤ 1` for every i;
  - the bounds are sharp. For `n−1` positive entries use `(2/n,…,2/n,(2−n)/n)`. For `n−2` negative entries use the exact rational witness
    `p=(1−2/[n(n−1)], −2/[n(n−1)], …, −2/[n(n−1)], 2/n)`,
    with the negative entry repeated `n−2` times; verify both Kasner constraints algebraically.
  - classify equal-exponent multiplicity patterns for `n≤10` (extend S97 T7600).

  The signs have a geometric meaning only after the time orientation is declared: `p_i>0` contracts as `t→0⁺`; `p_i<0` contracts as `t→∞`. Report both (AD-190).
- **R2 (homogeneous ADM mode count).** For general `n`, state lapse, shift, gauge, time coordinate, and the exact perturbation variables. Derive the homogeneous Bianchi-I linearised equations. The operator `A=−I−p𝟙ᵀ` acts on the specified dimensionless/log-time perturbation of the directional expansion variables; prove its two eigenspaces and then impose the linearised Hamiltonian constraint. Do **not** infer the full state matrix from `A` alone. In particular, do not assume a block matrix such as `[[0,I],[0,A]]` until the definitions and time-dependent rescalings of every state coordinate derive it. Give the complete full-system spectrum/Jordan data only after that derivation.
- **R3.** `q_fold=1` per CCDR event is the §3.7.1 **HARD_CORE** rule. A production operation may report a fold rank only from a certified map; the hard-core value itself is not a GR theorem or an operation output.
- **R4.** `q_eff≤D−4` follows conditionally from the quoted endpoint rule. Quote the source and distinguish a sequence of rank-one events from a direct rank-q event. Tabulate `D=5…11`.
- **Identification lemmas (separate verdicts).** `q_mode=q_fold`, `q_shrink=q_fold`, and `q_mode=q_shrink` each remain `NOT_IDENTIFIED` unless a native map with the required rank property is proved. Use `p=(−1/3,2/3,2/3)` as the worked counterexample: `q_shrink(t→0⁺)=2`, `q_shrink(t→∞)=1`, `q_mode^bwd=2` under the S97 convention, while `q_fold=1` only by hard core. The tied 2/3 axes still require an axis-selection rule.

## 3.2 Track A — mode-to-fold map via equivariant bifurcation

Use `EquivariantBifurcationAlgebra` (§3.7) on the actual ADM linearisation, the occupancy Hessian (§3.6), and the box-quotient functional. A linear operator family is sufficient for spectra, eigenspaces, crossings and Morse data; it is **not** sufficient to invoke an equivariant branching lemma or to claim nonlinear branches.

For every proposed branching result, require an explicit finite-dimensional nonlinear residual family
`F: V×R→W`, with declared Γ-representations on V and W, `F(0,λ)=0`, and `D_xF(0,λ)=L(λ)` equal to the operator actually under study. Record the exact function/domain, codomain, differentiability or polynomial regularity, equivariance identity, kernel, range, cokernel, Fredholm/index assumptions, parameter crossing and nonlinear Taylor coefficients. Verify the precise version of the branching theorem being used, including its irreducibility and axial fixed-space hypotheses. If only `L(λ)` is available, return `REDUCTION_LINEAR_ONLY` / `BRANCHING_HYPOTHESES_FAIL`; do not invent `F`.

For the S98 exact character-projector and subgroup-enumeration implementation, `Γ` is a **finite group** with multiplication table and exact representation matrices. Compact Lie groups such as `O(n)` may be discussed as external/comparator symmetry, but are outside the finite character-projector implementation unless a separate exact Haar/representation-theoretic method and its hypotheses are implemented. Do not mix finite-group formulas with a generator list for a continuous group.

**Tied-cluster test.** For `S_m` acting on m tied coordinates, compute the full isotropy/subgroup data. The setwise block stabilisers `S_{m−j}×S_j` are useful canonical examples, not an exhaustive list of axial subgroups. A subgroup is axial on a representation exactly when its fixed space in the relevant critical representation has dimension one. Determine whether its branch singles out one axis, a j-subset, or something else. Branch geometry gives at most `q_fold_candidate`; it does not create a physical fold map without a native update law.

## 3.3 Track A — post-fold carrier by Kaluza–Klein reduction (R5)

**Dimension convention (mandatory).** `d` denotes spacetime dimension and `n=d−1` denotes spatial dimension. Write `K_{d,m}` for a d-dimensional Einstein-frame Kasner solution with m free massless scalar fields. Thus the proposed iterated chain is
`K_{D,0} → K_{D−1,1} → … → K_{4,D−4}`.
Do not use `K_{d,m}` with an ambiguous mixture of spatial and spacetime dimensions. A reduction from d spacetime dimensions to d−1 spacetime dimensions removes one spatial direction. The formula below requires d≥4; the S98 chain stops at d=4.

**Source status.** §3.7.1 supports investigation of a fold-direction Kaluza–Klein tower and one removed spatial direction. The identification of a CCDR fold with reduction on a compact isometric circle, and the use of a vacuum GR bulk, remain `SOURCE_CONDITIONAL[GR_BULK,KK,circle,isometry]`, not adopted premises.

For a d-dimensional solution with n=d−1 spatial directions,
`ds_d²=−dt²+Σ_{i=1}^{n}t^{2p_i}dx_i²`,
reduce along a compact circle `x_a` on which the retained fields are independent. State the circle period, isometry, truncation, boundary conditions and consistency assumptions. Use the Einstein–scalar action convention
`S_d ∝ ∫√−g_d [R_d − (1/2) G^{(d)}_{AB} ∂φ^A·∂φ^B]`,
with `φ^A=v^A ln t` and positive-definite scalar target metric `G^{(d)}`. The incoming constraints are
`Σ_i p_i=1`, `Σ_i p_i²+(1/2)G^{(d)}_{AB}v^A v^B=1`.

For the first reduction, write the logarithmic circle-radius field as `σ=ln R_a=p_a ln t` (or explicitly state any alternative normalisation), the lower-dimensional metric with the Kaluza–Klein vector retained, and the Einstein-frame rescaling. In d−1 spacetime dimensions:

1. `g_{d−1,E}=e^{2σ/(d−3)} ĝ`, with the precise sign convention and reduction ansatz derived from the reduced action; `τ∝t^s`, `s=1+p_a/(d−3)`.
2. The remaining spatial exponents are
   `p'_i=((d−3)p_i+p_a)/(d−3+p_a)`, `i≠a`,
   and the new radion exponent is `π=p_a/s`. Prove `Σ_{i≠a}p'_i=1`.
3. Existing scalar exponents transform too: `v'^A=v^A/s`. Derive the lower-dimensional field-space metric from the reduced action. With the action convention above and the stated radius coordinate, verify whether the new radion entry is `G^{(d−1)}_{σσ}=2(d−2)/(d−3)` and whether the old block is preserved; if a different radius/canonical coordinate is used, give the exact change-of-basis matrix. Do not simply reuse a scalar coefficient `c_n` across dimensions.
4. Prove the full constraint
   `Σ_{i≠a}(p'_i)²+(1/2)G^{(d−1)}_{AB}v'^A v'^B+(1/2)G^{(d−1)}_{σσ}π²=1`
   in the chosen coordinate convention. The familiar one-scalar expression `Σ(p'_i)²+((d−2)/(d−3))π²=1` is a special case to verify from the reduced action, not an unexamined coefficient.
5. Prove positivity of the proper-time denominator from the **full** incoming constraint. For `n=d−1` spatial directions, `p_a≥−(n−2)/n=−(d−3)/(d−1)`, hence `d−3+p_a≥(d−3)(d−2)/(d−1)>0` for d≥4. The weaker assertion `p_a≤1` does not prove denominator positivity.
6. Define and prove closure `K_{d,m}→K_{d−1,m+1}` including every old scalar exponent and the dimension-dependent scalar metric. Iterate only while the reduction hypotheses remain valid; do not assume every later direction is compact/isometric merely because the first was.
7. Re-derive sign-count bounds with scalar energy `Sφ=(1/2)G_{AB}v^Av^B`. In vacuum (`Sφ=0`) recover R1. For `Sφ>0`, prove `2≤#{p_i>0}≤n` and `0≤#{p_i<0}≤n−2`; all-positive exponents are allowed. Give exact rational witnesses: all-positive `p_i=1/n` with scalar norm chosen to satisfy the constraint, and an `n−2`-negative witness `p=(x,x,−a,…,−a)`, `a=1/[4n(n−2)]`, `x=(1+(n−2)a)/2`, with the scalar norm fixed by the constraint. State the special zero-scalar cases separately. Report `q_shrink` for both time orientations after every stage.
8. Distinguish the diagonal background value `A_μ=0` from vector perturbations and the massive KK tower. A diagonal Kasner metric has no background off-diagonal KK vector; this does **not** prove vector fluctuations or the KK tower are absent.
9. Record not-derived items: radius dynamics/stabilisation; consistency of truncation beyond the stated sector; matter content; whether the CCDR fold truly is a circle reduction; all later compactification/isometry assumptions.

Register `fold-kk-reduce` as a typed operation returning the full transformed metric/scalar carrier, not merely exponents. Verdict: `CARRIER_PRESERVED[K_{D−j,j},SOURCE_CONDITIONAL[GR_BULK,KK,circle,isometry]]` or an exact scoped obstruction. Never renormalise surviving exponents.

## 3.4 Track B — the ν-trigger bridge (`NuTriggerBridgeResult`)

Mandatory fields: source definitions and provenance of `ν` and `ν_bulk`; permitted appearances; exact matter/vacuum continuity law; equation of state; `ρ_vac(H)` ansatz and Friedmann assumptions if present; content law `S_k(t;ν)` / `M_k(t;ν)`; regional measure and R-ENT/R-MASS reading; `G_k` dependence; resulting `χ_k(t;ν)`; existence, uniqueness and timing of `χ=1`; assumptions and falsifier for every step.

Required analyses:

1. Quote the source's RVM equations and the exact definition/units of ν. The source relation `dot(ρ_vac)=−dot(ρ_m)` by itself is **not** the dust continuity equation: it omits the dilution term `3Hρ_m`. First determine whether the source symbols denote densities or total comoving contents, including their volume factors. Do not infer a matter scaling law from that one relation alone.
2. For pressureless matter, the covariant continuity equation is `dot(ρ_m)+3Hρ_m=−dot(ρ_vac)`. The often-used scaling `ρ_m∝a^{-3(1−ν)}` follows only if the chosen model additionally gives `dot(ρ_vac)=−3νHρ_m` (or a demonstrably equivalent relation), with the required Friedmann/`ρ_vac(H)` assumptions. Derive that relation from the quoted model or return `CONTENT_LAW_ABSENT`. Different RVM realisations can produce different effective exponents; do not present this as universal.
3. Only under that specific constant-ν pressureless model, fixed `G_4`, comoving volume `∝a³`, and R-MASS hoop radius `R∝a`, derive `M_com∝a^{3ν}` and `χ∝G_4M/R∝a^{3ν−1}`. For `ν<1/3`, prove a homogeneous expanding comoving region starting below threshold cannot reach `χ=1`. Mark this as a model-conditional `NO_GO[homogeneous expanding region]`, not a local collapse theorem.
4. A local collapsing region needs its own density/content/volume/radius law. State the missing local dynamics; do not import the homogeneous scaling. R-ENT has a separate dimensional issue and is not silently replaced by R-MASS.
5. For k>4 use symbolic `ν_bulk` only (AD-197). The 4D `ν` and its numeric OP11 value never enter a bulk trigger.
6. Final verdict `NU_TRIGGER_NOT_DERIVED`, `NU_TRIGGER_CONDITIONAL[RVM,k=4→3,…]`, or a fully source-backed equation with a proved root. The numerical `ν=0.00508±0.0012` is provenance only and is never substituted in a trigger.

## 3.5 Track C — stage-indexed cascade recurrence

Replace the fixture avalanche with stage-indexed symbolic data. Let `χ^(0)` be the pre-first-event trigger variable and let `k_i=k_0−i` be the dimension at stage i. For stage i define `f_i`, `γ_i=γ_{(k_i,1)}`, a declared selection rule and the area ratio
`r_i := A_pre^(i)/A_post^(i)`.
The direction of this ratio is binding: S96 T7436 gives
`(χ'/χ)/γ = A_pre/A_post`
for the content-preserving quotient branch. Thus the multiplicative factor is **pre-area divided by post-area**. If an implementation instead stores `s_i=A_post/A_pre`, it must use `1/s_i`; it must not multiply by the post/pre ratio.

Under the explicitly stated conservation and quotient hypotheses, derive
`χ^(i+1)=χ^(i)(1−f_i)γ_{(k_i,1)}r_i`.
Each `r_i` is computed on the **post-fold carrier** from §3.3. If only a volume ratio is established, do not label it an area ratio. For shapes beyond boxes/axis zonotopes, return the exact weaker volume-only result or `UNDERDETERMINED`.

The axis/plane selection rule at every stage is an explicit typed input (shortest extent, least occupancy, branch-selected axis, shortest-at-trigger, or `NOT_DEFINED`); none is native unless derived. Analyse all three timing orders `τ_retrig<τ_relax`, `=`, `>`; equality requires a source boundary rule and `>` requires a relaxation map before another event can occur.

Define event counting without an off-by-one ambiguity: event i+1 is admissible only if the pre-event value `χ^(i)≥1`, the selection map exists, the carrier is valid, and the timing condition permits it. Let `j*` be the first positive stage index for which the post-stage value `χ^(j*)<1`; then at most `j*` events have occurred and event `j*+1` is not admissible. If `χ^(0)<1`, no first event is admissible and `q_eff=0`. If no post-stage undershoot occurs, use the endpoint bound. Prove the sharp conditional bound `q_eff≤min(D−4,j*)` with this convention, or state the conditions under which the trigger variable is re-evaluated and can re-saturate. No bound on later re-saturation follows from a one-step monotone recurrence unless monotonicity is proved.

Finally, compare direct `f_(k,q)` and `γ_(k,q)` with the sequential product. Do not identify a direct rank-q residue with `1−Π(1−f_i)` without a derived composition law.

## 3.6 Occupancy Hessian (S97 T7586 blocker)

Derive the first and second variations of the source-defined occupancy functional `U_a[V]=∫[ρ+(c_W/G_k)W_k]ω_a` at saturation on: (i) log-extent box deformations under the volume constraint; (ii) general symmetric strain; (iii) content redistribution. State the domain, topology/norm, symmetry, admissible perturbations, constraint treatment (including any Lagrange multiplier), and provenance of every term.

Keep three logically separate objects:

- positivity of a measure/integrand or a premise such as `T_0000≥0`;
- the constrained second-variation bilinear form `D²U` on an explicitly defined tangent space;
- a self-adjoint operator representing that form, which requires a specified positive-definite inner product (source-derived if available; otherwise labelled `DECLARED_COMPARATOR`).

`U≥0` or `T_0000≥0` does **not** imply `D²U` is positive semidefinite. For example, a positive function can have a negative Hessian at a positive stationary point (`U(x)=2−x²` near x=0). Compute the Hessian and its inertia independently for SIGNED and POSITIVE_MEASURE. SOURCE_FAITHFUL remains `UNDERDETERMINED` where its definition is incomplete. Never import PSD from the positive-measure premise. Feed a self-adjoint operator to the bifurcation algebra only after the inner product is supplied; otherwise pass the bilinear form and report operator-level branching as unavailable.

Retire the S50 extremum as a direction source (E17). A candidate direction must come from a native update law acting on the state and be evaluated at the finite trigger surface `χ=1`, not inferred from an asymptotic Kasner exponent. If there is no native update law, return `NATIVE_ROUTE_UNDERDETERMINED`.

## 3.7 New algebra 1 — `EquivariantBifurcationAlgebra` (first)

**Carriers.** Separate the following instead of conflating them:

- `EquivariantOperatorFamily`: an exact finite-dimensional linear family `L(λ):V→W`, exact finite group Γ multiplication table/representation matrices, declared inner products and equivariance certificates. This carrier supports spectral, kernel, crossing and isotypic operations only.
- `EquivariantEquationFamily`: an actual nonlinear residual `F(x,λ):V→W`, with exact/rational polynomial or certified analytic coefficients, `F(0,λ)=0`, Γ-actions on V and W, `D_xF(0,λ)=L(λ)`, domain/range data, regularity, and a certificate of Γ-equivariance. This second carrier is mandatory for Lyapunov–Schmidt and branching claims.

**Operations:** exact spectral/Jordan decomposition; finite-group isotypic decomposition; regular and nonregular crossing forms/spectral flow; Morse index with explicit sign/orientation; crossing classification; isotropy lattice and complete axial-subgroup enumeration within preregistered finite groups; equivariant branching from `EquivariantEquationFamily`; Lyapunov–Schmidt reduction using the supplied nonlinear coefficients; and perturbation persistence only under the required gap/operator hypotheses. The `multi-eigen-admissibility` operation tests invariance/integrability of a rank-q branch but never inserts q.

**Laws and gates:**

- character projectors are used only for finite Γ with verified multiplication/representation tables. A compact Lie group is not enumerated by a finite character sum.
- a branching theorem is applied only to the exact version whose hypotheses are checked on the given V, W, F and Γ. Check the kernel representation, fixed-space dimension, crossing/transversality, Fredholm/index assumptions and nonlinearity. Do not automatically treat absolute irreducibility as universal if the selected theorem has a different hypothesis; report the theorem and exact hypothesis set.
- if only L(λ) is present, branch operations return `REDUCTION_LINEAR_ONLY` / `BRANCHING_HYPOTHESES_FAIL`.
- non-self-adjoint problems return generalised eigenspaces/Jordan data; self-adjoint fast paths require a certified inner product.

**Results:** `SpectralFlowResult`, `MorseIndexResult`, `BifurcationResult` with `q_mode`, `E_crit`, representation decomposition, isotropy/axial data, nonlinear-equation hash, branch coefficients, checked hypotheses, `q_fold_candidate`, provenance and terminal verdict.

**CCDR registrations:** `fold-bifurcation-adm`, `fold-bifurcation-occupancy`, `fold-bifurcation-cluster`, `fold-rank-theorem`.

## 3.8 New algebra 2 — `SpectralTripleDeformationAlgebra` (second)

**Carrier** `DeformationProblem(A,H,D,J,Γ,𝒞)` has exact finite spectral data, native constraints, a declared deformation space and an explicit cochain complex with differential. Every proposed cohomology interpretation includes a proof that the complex governs that deformation problem and that the differential squares to zero; any group action/invariant subcomplex must preserve the differential.

**Operations:** construct the separate deformation complexes for (a) D at fixed `(A,H,J,Γ)`; (b) the representation/module structure; (c) the embedded subalgebra `A⊂End(H)` under order-zero/first-order conditions; and (d) Q-carrier-compatible deformations. Compute exact `H⁰,H¹,H²`, gauge-orbit tangent, obstruction map, moduli dimension, and local-to-global compatibility. A quadratic Kuranishi map is sufficient only if higher terms vanish by proof or the governing problem is formally quadratic; otherwise compute higher `L∞/A∞` obstruction data to the needed order or leave formal smoothness undecided.

**Hochschild/separability correction.** For a finite-dimensional separable algebra over a field of characteristic zero, `HH^n(A,M)=0` for `n≥1` for every A-bimodule M (EXTERNAL_THEOREM, hypotheses checked). This vanishing controls associative-algebra deformations governed by the Hochschild complex. It does **not** prove that Dirac-operator deformations (type a) are rigid. For representation/module deformations, use the relevant `Ext¹_A(M,M)` or explicit representation deformation complex; semisimplicity may imply vanishing under the exact finite-dimensional module hypotheses, which must be checked. Embedding/orbit deformations and D-moduli remain separate.

Targets Q1–Q3: gauge algebra/representation rigidity; extension of local Q-carrier to finite spectral data; whether `D_F` and matter representation are forced. Run comparator data first as `EXTERNAL_COMPARATOR`, then only native candidates. A cohomology dimension is never a family count; CCM07 N remains an input unless independently derived.

**Results:** `DeformationResult`, `ObstructionResult`, `ModuliResult`, each carrying the governing-complex certificate, deformation type, native/comparator provenance, higher-obstruction status and exact hypotheses.

**CCDR registrations:** `sm-deformation-comparator`, `sm-deformation-native`, `q-extension-uniqueness`.

## 3.9 New algebra 3 — `ExceptionalLieRepresentationAlgebra` (third)

Build on S94 exact E8 data (`Session94Strat` roots/structure constants and `ExceptionalLieCertificates`); do not duplicate the data. Reuse `RootSystemAlgebra`'s Freudenthal/Weyl methods where applicable and extend `MatrixLieRepresentationAlgebra` only within its established dimension bound.

Carrier `ExceptionalLieData` records type, Chevalley basis, structure constants, Cartan, grading and source hash; `ExceptionalRepresentation` records highest weight and exact module data. Operations: Chevalley basis/structure constants; exact Jacobi verification on all triples or a proved certified spanning set; highest-weight modules and multiplicities; Weyl dimension; centraliser/stabiliser; subalgebra from a **derived** carrier/grading; embedding index; branching along a **derived** embedding; decomposition.

No hard-coded SM subgroup, hypercharge, family count or multiplicity. Identify a candidate subalgebra by computed dimension, rank, Cartan/root data and Killing-form invariants. **Completeness discipline:** finite runtime or memory budget does not establish completeness. A complete classification requires a proof that the candidate parametrisation is exhaustive and that equivalence/conjugacy classes are all covered. Otherwise return `E8_CARRIER_CLASSIFICATION_PARTIAL[exact covered scope]`, even if every generated candidate is processed.

**Results:** `ExceptionalRepresentationResult`, `BranchingResult`, `EmbeddingResult`. Registrations: `e8-carrier-subalgebra`, `e8-carrier-branching`, `e8-g0-conjugacy`.

## 3.10 New algebra 4 — `EquivariantIndexAlgebra` (fourth)

**Carrier** `IndexProblem` requires an actual compact geometry (or a precisely declared finite spectral geometry), exact Dirac-type elliptic operator, spin/spin-c structure and bundle data, chirality grading, domain/codomain, and boundary data only when genuinely present. A group action is optional but must be a native finite-group action on the geometry, lifted to the spinor/bundle data and commuting with the operator. A fold quotient or orientation datum alone is not a group action.

**Operations:** Dirac index; family/spectral-flow index along a native operator family; equivariant character only for a certified native action/lift; localisation with fixed-point data only where fixed points actually exist; APS η/boundary correction only on an actual manifold-with-boundary and a source-supported elliptic boundary condition; representation index; anomaly traces on derived representations.

**Free finite-action theorem.** If a finite group Γ acts freely on the compact geometry, the action lifts to the relevant bundle, and the elliptic operator is Γ-equivariant, the equivariant index character vanishes at every nonidentity element. Therefore the virtual equivariant index is an integer multiple of the regular representation. This does **not** mean that the ordinary index is zero, that the equivariant index vanishes, or that chirality is absent. For Γ=Z₂, the two one-dimensional character sectors have equal virtual index multiplicities, which may be nonzero. Record `EQUIVARIANT_INDEX_REGULAR_REPRESENTATION[...]`, not `EQUIVARIANT_INDEX_REGULAR_REPRESENTATION`.

Before applying the theorem to a CCDR fold, prove a native finite-group action on the actual geometry and its lift to the spinor bundle/Dirac operator. S96/S97's fixed-point-free fold description does not by itself supply an involution or group action. If no such action is defined, return `INDEX_ACTION_NOT_DEFINED`; do not infer one from a Z₂ orientation label. The theorem applies to the equivariant index, not automatically to the ordinary index.

**Boundary route.** Test whether the actual source geometry supplies a compact region with boundary, elliptic boundary problem and admissible APS condition. Otherwise return `BOUNDARY_INDEX_NOT_DEFINED`; never insert an orbifold, fixed point or boundary condition to create chirality. Anomaly checks use only derived representations; comparators remain labelled.

**Results:** `IndexResult`, `EquivariantIndexResult`, `AnomalyResult`, including geometry/action/lift certificates, fixed-point data, ordinary versus equivariant index, regular-representation coefficient and limitations. Registrations: `fold-index-free-quotient`, `fold-index-boundary`, `sm-anomaly-derived`.

## 3.11 Track D — a genuinely connected SM graph

1. Build `SST98Inputs` only from typed results returned by registered operations through MathTool in the **same execution run**. Every field stores run ID, operation ID, input hash, result hash, provenance, and the upstream dependency hashes. A manually assembled value or fixture cannot enter STRICT/SPLIT_ALL.
2. Fold→Q: investigate canonical shared-vertex morphisms (AD-191), requiring projector intertwining, fibre isometry, inverse/composition laws, and loop holonomy. No inserted transitions and no clique closure.
3. Q→A3: analyse star 71 (stabiliser, HN type, label-plane relation, 13 one-line stars, native fold/history discriminator). Stability alone is not selection.
4. A3→finite comparator: a native map or an exact obstruction from the deformation algebra. External comparators never close the arrow.
5. E8→SM objects: require a derived carrier, derived embedding and exact branching. A carrier census is not a representation/charge derivation.
6. Each of the nine arrow verdicts is independently certified. Close an arrow only on actual typed native evidence; otherwise provide the exact missing object/hypothesis and terminal status. There is no quota to force an arrow closed.

## 3.12 Added rulebook — Rules 158–169

158. **Four-rank rule:** `q_mode`, `q_shrink`, `q_fold`, `q_eff` are distinct typed quantities; identifications require a proved map with the correct rank.
159. **Hard-core event-rank rule:** `q_fold=1` is the CCDR hard-core rule (`HARD_CORE`), not a GR result; contrary mathematics is `HARD_CORE_TENSION`.
160. **Carrier-transition rule:** the post-fold carrier is produced by a derived/conditional KK map with unambiguous spacetime indexing, scalar-exponent transport and dimension-dependent field-space metric, or an exact scoped obstruction; no exponent renormalisation.
161. **Orientation rule:** both time orientations are reported; fixing future-pointing `e₀` does not choose local expanding/contracting state data.
162. **ν-provenance rule:** `ν` and `ν_bulk` are distinct; the RVM continuity/Friedmann assumptions must be complete; no numeric ν in triggers.
163. **Stage-cascade rule:** `f_i`, `γ_i`, `r_i=A_pre/A_post`, selection and timing are stage-indexed; the three timing branches are separate.
164. **Integration-provenance rule:** STRICT/SPLIT_ALL inputs are same-run typed op results with IDs/hashes; fixtures cannot close arrows.
165. **New-algebra rule:** four AD-194 algebras are substantive `ConcreteAlgebra` subclasses instantiated in `ConcreteMathematics`, with executable predicates, laws, a vertical slice and MathTool/typed-flow route; six existing algebras are extended in place.
166. **Deformation/Hessian rule:** cohomology is used only with a governing-complex certificate; Hochschild/separability conclusions are scoped to the complex they control; positivity of a measure does not imply PSD Hessian.
167. **Exceptional-representation rule:** no hard-coded SM data; all embeddings derived; completeness requires an exhaustive parametrisation proof.
168. **Index rule:** actual geometry/operator and native action/lift are prerequisites; a free finite action gives a regular-representation character constraint, not a trivial/zero index or a family count.
169. **Release-reproducibility rule:** every cited ref is in the bundle; all Maven chunks run on FINAL; checks are environment-independent.

## 3.13 S98 correction locks (C13–C24)

- **C13 — KK dimension:** write `d` for spacetime and `n=d−1` for spatial dimension; use `K_{d,m}` and terminate at `K_{4,D−4}`.
- **C14 — KK scalar carrier:** transport every existing scalar exponent, derive the new radion kinetic coefficient from the reduced action, and store the full field-space metric at each dimension.
- **C15 — KK denominator:** prove `d−3+p_a>0` from the full Kasner–scalar constraint; `p_a≤1` alone is insufficient.
- **C16 — nonlinear branching:** a linear operator does not define nonlinear branches; require an actual equivariant residual `F` and check the theorem-specific hypotheses.
- **C17 — finite-group scope:** finite character projectors and subgroup enumeration require a finite group; compact Lie symmetries are separate comparator work.
- **C18 — axial completeness:** `S_{m−j}×S_j` are canonical examples, not the complete axial-subgroup list; enumerate all relevant conjugacy classes for the bounded `m≤6` task.
- **C19 — ADM state coordinates:** `A` does not determine an unspecified full block-state operator; derive all variables and scalings explicitly.
- **C20 — cascade ratio:** `r_i` is pre-area/post-area. If storing post/pre, invert it in the recurrence.
- **C21 — RVM conservation:** `dotρ_vac=−dotρ_m` alone is not the dust continuity law; derive the matter law from full continuity and the model's vacuum ansatz.
- **C22 — Hessian:** positive measure/integrand does not imply positive-semidefinite constrained Hessian; operator conversion requires an inner product.
- **C23 — free index:** free finite action implies regular-representation character under exact geometric/lift hypotheses; it does not imply zero index/chirality.
- **C24 — bounded E8 search:** no completeness claim without an exhaustive parametrisation proof; resource exhaustion is an explicit partial terminal.

# 4. TASK PLAN — EXACTLY 170 TASKS

| Block     | Tasks           | Count   |                                                                                                              Focus |
| --------- | --------------- | ------- | -----------------------------------------------------------------------------------------------------------------: |
| A         | T7721–T7735     | 15      | Preflight, S97 reproduction, hygiene merge, AD ledger, rules, architecture plan for four algebras, preregistration |
| B         | T7736–T7770     | 35      |                              `EquivariantBifurcationAlgebra` + Track A rank theorem R1–R4, mode→fold via branching |
| C         | T7771–T7795     | 25      |                                        Post-fold carrier by KK reduction (R5), occupancy Hessian, ν-trigger bridge |
| D         | T7796–T7810     | 15      |                                               Stage-indexed cascade recurrence, timing branches, sharp event bound |
| E         | T7811–T7835     | 25      |                                   `SpectralTripleDeformationAlgebra`; Q morphisms; star 71; A3 → finite comparator |
| F         | T7836–T7855     | 20      |                           `ExceptionalLieRepresentationAlgebra`; E8 beyond root supports (AD-193); E8 → SM objects |
| G         | T7856–T7870     | 15      |                                          `EquivariantIndexAlgebra`; free-quotient index; boundary route; anomalies |
| H         | T7871–T7890     | 20      |                   Typed integration aggregate, SST-98, regressions, architecture acceptance, verification, release |
| **Total** | **T7721–T7890** | **170** |                                                                                                                    |

## Block A — Preflight, S97 reproduction, hygiene merge, ADs, rules, four-algebra architecture plan, preregistration (T7721–T7735; 15 tasks)

**Execution control:** TIDs/counts remain fixed. Use §0.7 priority order; if capacity is insufficient, record explicit resource/source terminals rather than placeholder methods, incomplete proofs presented as completed, or unverified claims.

**T7721 — ★ Live repository preflight.** Fetch `ccdr-derivation-audit`; record full commit/tree SHAs, parents, time, dirty state, remotes and divergence against S97-FINAL `2a003d88…`. Expected live head `dce43eb2…` (tree `7b63ea1e…`); refresh, do not assume.

**T7722 — ★ S97 bundle and release verification.** `git bundle verify session97.bundle`; check refs session80–86 and 88–97 (Session87 void) and the chain MERGE `52d928a4…` → PREREG `40df95a4…` → FLOW `b6ddd2f0…` → RESULTS `5ac39969…` → VERIFY `f561d03b…` → FINAL `2a003d88…` against `RELEASE_S97.json`. Record that `refs/heads/session97-wip` and commit `5196969d…` are **not** in the bundle (audit finding 1). CI_NOT_RUN unless observed.

**T7723 — ★ Audit-input recovery.** Place [`Session97_audit.md`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FSession97_audit.md "co-scientist-outputs/CCDR Standard Model derivation audit/Session97_audit.md") (author-supplied) at `docs/audit/inputs/`; verify S90–S96 audit inputs; restore any missing ones from the bundle only. Missing inputs are `SOURCE_INPUT_MISSING`, never synthesised.

**T7724 — ★ S98-MERGE public reconciliation.** Two-parent merge of S97-FINAL and the live head. Restore the 47 missing paths (S97 `docs/audit/*` and `evidence/session97/**`, `inputs/Session92/93/96_audit.md`, prompts SESSION93/94/97, `SST96_LAYERED_STRUCTURAL_THEOREM.md`, 7 coverage shards, `.gitattributes`); remove tracked `mathematics-coverage.json` and `pax_global_header`; restore `.gitignore`; restore the executable bits of the 104 mode-changed tools. Prove source-tree identity with S97-FINAL under `groupimp/`.

**T7725 — ★ S97 reproduction at S98-MERGE.** Run `verify_session97.py`, `check_independent97.py`, the mutant suite and `reproduce97.sh`. Expected from the bundle alone: verifier 148/149 (check A needs the absent WIP ref), mutants 73/73, independent 48/48. Rerun the S97 Maven chunks s95, s94, s88_93, s80_86, s70_79 on the **S97-FINAL** tree (they were run on WIP-4) and record results.

**T7726 — ★ Correction register E18–E21.** E18: `ARCHITECTURE_INVENTORY_S97.md` table malformed (character rows). E19: `sst97-arrow-certificate`/`sst97-gate` consume `Session97Integration.standardInputs()` fixtures; S97 0/9 is a fixture census. E20: `FoldEventRankAnalysis.avalanche` single `(χ₀,f,γ)`, immediate re-trigger, implicit shortest-extent selection. E21: WIP ref absent from bundle; Maven regression chunks on WIP-4 tree. Each with location, consequence and S98 repair task.

**T7727 — ★ AD ledger.** Record AD-187–194 as ANSWERED_BY_AUTHOR (21 Dec 2026) verbatim with §2.1 consequences; AD-195–199 as DEFAULT_PENDING_AUTHOR; carry AD-1–186; AD-97 NOT YET; AD-85 pending; next AD-200. Emit `docs/audit/AUTHOR_DECISIONS_S98.json`.

**T7728 — ★ Rulebook 158–169.** Encode Rules 158–169 in `RULEBOOK_S98.json` with one positive and one negative executable test each, plus carried Rules 1–157 and correction lock C1–C12.

**T7729 — ★ Source quotation pass.** Quote with line IDs: §3.7.1 (one spatial direction, frame, induced metric, KK tower), line \~273 (orientation), §1.3 RVM, lines \~15/21/77 (`ν`, `ν_bulk`), \~519 (RVM exchange), \~1403 (4→3 BH formation), \~341 (N, endpoint), `c_W`, `U_a`, χ_k definitions. Numbers firewalled. Record AD-195 question with the exact line-273 text.

**T7730 — ★ Architecture inventory regenerated.** Regenerate `ARCHITECTURE_INVENTORY_S98.md` with a correct component table (algebra / carrier / ops / registrar / MathTool / typed result / tests) for every S90–S97 CCDR component and the planned S98 components; test that each row has ≥ 6 non-empty cells (E18 regression).

**T7731 — ★ Four-algebra architecture plan.** For each AD-194 algebra specify package/class names, carrier and executable domain predicate, operations/signatures, laws, `ConcreteMathematics` field and instantiation, CCDR registrations, typed results, MathTool discovery and typed graph wiring. Include one substantive vertical slice per algebra (real input→operation→typed result) with positive/negative tests. For bifurcation, separate linear and nonlinear equation carriers; finite character-projector operations require finite Γ. Prove no overlap/duplication and no parallel engine.

**T7732 — ★ Existing-algebra extension plan.** Extension specs for ReductiveIncidenceInvariant (SL(5) Kempf/Hesselink certification scope), Tannakian (native descent, derived-tensor reconstruction, multiplicity provenance), MatrixLieRepresentation (embeddings, exact branching), FiniteDiracModuli (constraints from derived Q/representation carriers), SpinGeometry (dimension/carrier support where the source warrants), LocalBRSTCohomology (derived-representation and mixed anomalies). No new GIT algebra.

**T7733 — ★ Typed result schema.** Freeze records/JSON schemas for every S98 result. `BifurcationResult` carries the nonlinear residual hash or explicit `NOT_AVAILABLE`; `CarrierTransitionResult` stores spacetime/spatial dimensions, all old/new scalar exponents, field-space metric before/after, radius-coordinate convention and denominator/constraint certificates; `CascadeResult` fixes `r_i=A_pre/A_post`; `IndexResult` separates ordinary/equivariant index and action/lift certificates. Every result carries provenance, hypotheses, falsifier, op ID, run ID and hashes.

**T7734 — ★ Prediction and budget preregistration.** Preregister exact R1 witnesses (including n−2 negatives), R2 variables and constraint, complete KK scalar-metric map, conditional ν no-go assumptions, full finite `S_m` axial-subgroup enumeration for m≤6, scoped Hochschild/Ext claims, free-action regular-representation theorem hypotheses, and E8 candidate/runtime/memory/stop/independent-check budget. Each prediction has a falsifier and each external theorem has a source and hypothesis checklist.

**T7735 — ★ Preregistration freeze.** Commit S98-PREREG before any production `src/main` edit; any earlier probe disclosed with its ref, and that ref included in the bundle (Rule 169).

## Block B — EquivariantBifurcationAlgebra and the compactification-rank theorem R1–R4 (T7736–T7770; 35 tasks)

**T7736 — ★ EquivariantOperatorFamily / EquivariantEquationFamily carriers.** Implement an exact linear family `L(λ):V→W` with finite Γ multiplication table and representation matrices, exact equivariance and inner-product provenance. Add a distinct nonlinear `EquivariantEquationFamily` carrying `F(x,λ)`, V/W actions, `F(0,λ)=0`, `D_xF(0,λ)=L(λ)`, regularity and exact Taylor data. Compact Lie groups are outside the finite character-projector path unless separately implemented.

**T7737 — ★ EquivariantBifurcationAlgebra class.** Implement a substantive `ConcreteAlgebra` over the exact carriers with executable predicates/laws; instantiate in `ConcreteMathematics`, register via the S98 registrar, discover through MathTool and execute at least one spectral operation end-to-end. A class shell with empty operations is not completion.

**T7738 — ★ spectral-decomposition.** Exact eigenvalues (number-field), algebraic/geometric multiplicities, invariant subspaces and Jordan chains for non-normal `H`; self-adjoint fast path only with a certified inner product. Tests: normal, non-normal (S97 ADM), defective.

**T7739 — ★ isotypic-decomposition.** Use character projectors only for a certified finite Γ with verified multiplication/representation tables. Decompose eigenspaces and verify absolute irreducibility exactly; reject continuous-group generator lists passed as finite groups. Test S3/S4 and a non-faithful representation.

**T7740 — ★ crossing-form and spectral-flow.** For self-adjoint families: crossing form `Γ(λ*) = P H'(λ*) P` on `ker H(λ*)`; regular-crossing certificate; spectral flow = Σ signature; non-regular crossings reported as `NONREGULAR_CROSSING`. Robbin–Salamon as EXTERNAL_THEOREM with hypotheses checked (AD-198). Typed `SpectralFlowResult`.

**T7741 — ★ morse-index.** Number of eigenvalues on the declared unstable side at λ, with sign convention and time orientation as explicit inputs (AD-190: both reported). Typed `MorseIndexResult`.

**T7742 — ★ crossing-classify.** Genuine transition iff the eigenvalue derivative (or crossing form) is nondegenerate; tangential and multiple crossings classified exactly; mutation test with a tangential crossing.

**T7743 — ★ isotropy-lattice and axial-subgroups.** For finite Γ with `|Γ|≤720`, enumerate all subgroup conjugacy classes in the preregistered scope, compute `dim Fix(Σ)` by exact rank and identify axial subgroups by `dim Fix=1`; verify lattice inclusion. Tests include complete bounded `S_m` data for m≤6, not only hand-listed families.

**T7744 — ★ equivariant-branching.** Accept only `EquivariantEquationFamily`, not an operator-only carrier. Apply a named theorem version and check the actual V/W representations, kernel, fixed spaces, crossing, Fredholm/index assumptions and nonlinear residual. Return branches only when the selected theorem permits them; otherwise `BRANCHING_HYPOTHESES_FAIL[list]` or `REDUCTION_LINEAR_ONLY`.

**T7745 — ★ lyapunov-schmidt.** Derive the reduced map from supplied nonlinear F using exact kernel/complement projections, a justified complement inverse or Fredholm solvability certificate, and Taylor coefficients to declared order. Verify equivariance and remainder control. No supplied nonlinearity or no justified inverse gives `REDUCTION_LINEAR_ONLY` / `LYAPUNOV_SCHMIDT_NOT_DEFINED`.

**T7746 — ★ persistence.** Certified radius `ε` such that perturbations `‖ΔH‖ < ε` preserve the dimension of the critical spectral cluster (gap-based bound, exact/interval); Davis–Kahan only under its hypotheses.

**T7747 — ★ multi-eigen-admissibility.** For rank-q `E_crit`, determine whether an actual Γ-invariant nonlinear branch of that rank exists from the nonlinear residual, stabiliser and integrability conditions; return admissible branch ranks. An invariant linear subspace alone is not a nonlinear branch; never insert q=1.

**T7748 — ★ Algebra laws, negatives and discovery.** Positive/negative tests per operation; MathTool discovery and typed-flow invocation. Mutants include non-equivariant operator, continuous group passed to finite projector, linear-only carrier passed to EBL, invented nonlinear coefficient, dropped Jordan block, wrong crossing sign and non-axial branch accepted.

**T7749 — ★ R1(a)–(c) Kasner sign lemma.** Prove: nontrivial vacuum Kasner has ≥ 2 positive and ≥ 1 negative exponent and all `p_i ≤ 1` (`Σp_i = Σp_i² = 1`); exact symbolic proof plus exhaustive rational-point checks for n ≤ 10.

**T7750 — ★ R1(d) attainment.** Construct exact witnesses for every 3≤n≤10: n−1 positives via `(2/n,…,2/n,(2−n)/n)`; n−2 negatives via `(1−2/[n(n−1)],−2/[n(n−1)] repeated n−2 times,2/n)`. Prove both Kasner constraints symbolically, not only by sampling.

**T7751 — ★ R1(e) multiplicity classification.** Classify equal-exponent patterns (ties) on the Kasner sphere for n ≤ 10 (extend S97 T7600); ties define the degenerate clusters used in T7764.

**T7752 — ★ q_shrink both orientations.** Typed `q_shrink(t→0⁺) = #{p>0}`, `q_shrink(t→∞) = #{p<0}`; bounds per orientation; AD-190 both reported.

**T7753 — ★ R2 ADM linearisation derivation.** Derive homogeneous Bianchi-I equations with lapse/shift/gauge and exact state variables. Identify the dimensionless/log-time variable obeying `δh′=Aδh`, `A=−I−p𝟙ᵀ`; derive all couplings to scale/metric perturbations and time-dependent rescalings. Do not assume a full zero-block matrix. SOURCE_CONDITIONAL[GR_BULK].

**T7754 — ★ R2 spectrum and Jordan data.** Prove A has eigenvalue −1 on `𝟙ᵀv=0` (dimension n−1) and −2 along p; derive the complete state-system spectrum/Jordan structure from T7753 variables. If unavailable, report only the proved A-spectrum and `FULL_STATE_OPERATOR_UNDERDETERMINED`; do not assume `[[0,I],[0,A]]`.

**T7755 — ★ R2 constraint reduction.** Impose the linearised Hamiltonian constraint on the derived variable system. Prove the −1 multiplicity reduces from n−1 to n−2 while the p direction remains, if the stated constraint does so; derive `q_mode^fwd=0`, `q_mode^bwd=n−1` only under the S97 sign convention and list both orientations. Otherwise report the exact altered count.

**T7756 — ★ Direction-blindness theorem.** Prove that the homogeneous mode spectrum is independent of which axis has which exponent (invariance under coordinate permutations of `A` up to similarity) — hence the ADM operator alone carries no fold direction; spectral flow along a Kasner-circle path for n = 3 via `spectral-flow`.

**T7757 — ★ R3 hard-core record.** Record `q_fold = 1` per event from §3.7.1 as `HARD_CORE` in `RankTheoremResult`; test that no production op returns a fold rank without a map.

**T7758 — ★ R4 sequential endpoint bound.** Prove `q_eff ≤ D − 4` from the quoted endpoint rule; table D = 5…11 → 1…7; conditional on the endpoint rule; separate from any direct rank-q event.

**T7759 — ★ Direct versus sequential.** Re-derive S97 T7640/T7641 on typed results: a direct rank-q event and q sequential rank-one events differ in carrier, quotient ratio and coupling composition; no identification without a composition law.

**T7760 — ★ Identification lemma q_mode = q_fold.** Verdict: `NOT_IDENTIFIED` unless a native map is proved; counter-example table (n, q_mode^bwd = n−1, q_fold = 1).

**T7761 — ★ Identification lemma q_shrink = q_fold.** Verdict with counter-examples from R1 (q_shrink ≥ 2 as t → 0⁺).

**T7762 — ★ Identification lemma q_mode = q_shrink.** Compare per orientation; exact cases of agreement/disagreement; no physical identification.

**T7763 — ★ Worked point (−1/3, 2/3, 2/3).** q_shrink(0⁺) = 2, q_shrink(∞) = 1, q_mode^bwd = 2, q_fold = 1 (hard core); tie between the two 2/3 axes; requires an axis rule; full typed record.

**T7764 — ★ Tied-cluster symmetry.** For each tie pattern of T7751 build the symmetry group `S_m` (and products) acting on log-extent perturbations; verify equivariance of ADM, box-quotient and occupancy operators exactly.

**T7765 — ★ Axial subgroups of S_m.** For every m≤6 enumerate all conjugacy classes of subgroups of `S_m` and compute their fixed-space dimensions on the standard representation. Record all axial subgroups (`dim Fix=1`). Treat `S_{m−j}×S_j` as canonical setwise block stabilisers only, not a complete list; distinguish one-axis and j-subset fixed lines.

**T7766 — ★ Branching on the ADM operator.** Analyse ADM with Γ the tie group. For `S_m` acting on m tied coordinates inside `R^n`, decompose `E_crit={𝟙ᵀv=0}` into the standard `S_m` representation plus `n−m` trivial directions. For n>m the full critical representation is reducible and `Fix(S_m)` is nonzero; at n=m analyse the standard representation separately. Branching still requires a supplied nonlinear residual F.

**T7767 — ★ Branching on the box-quotient functional.** Derive an equivariant nonlinear residual from the constrained first-variation/stationarity equation of the exact box-quotient functional, including a declared metric or dual-space formulation. Pass that actual residual to the EBL/LS machinery; if it is unavailable, report linear/variational data only and no branch claim.

**T7768 — ★ Mode→fold map verdict.** Combine the spectral, symmetry, nonlinear-branching and update-law results. Prove a native `E_crit→W_fold` map or report `MODE_FOLD_MAP_ABSENT[missing update law/map]`. A branch candidate is not a physical fold and cannot set `q_fold`.

**T7769 — ★ fold-rank-theorem operation.** Register `fold-rank-theorem` and `fold-bifurcation-adm`, `fold-bifurcation-cluster` on `CCDRFinitePathAlgebra` via `CCDRFinitePathSession98Operations`; returns `RankTheoremResult` (R1–R4 now, R5 filled by T7780); MathTool flow test.

**T7770 — ★ Block B certificate.** Exact certificate of R1–R4, branching results and identification lemmas; ≥ 8 mutants (sign-count off-by-one, ADM multiplicity swap, hard-coded q = 1, orientation forced, non-axial branch, Jordan block dropped, tie group wrong, rank identification inserted).

## Block C — Post-fold carrier by Kaluza–Klein reduction (R5), occupancy Hessian, ν-trigger bridge (T7771–T7795; 25 tasks)

**T7771 — ★ KK source reading.** Quote §3.7.1 and state separately what is source-native and what is assumed by the GR/KK comparison: compact circle, isometry, retained fields independent of the circle, consistent truncation, vacuum GR bulk and diagonal Kasner. Mark the map `SOURCE_CONDITIONAL[GR_BULK,KK,circle,isometry,truncation]`; do not promote AD-196 to adoption.

**T7772 — ★ Reduced metric, radion and action.** Reduce the d-dimensional metric along `x_a`, retain the Kaluza–Klein vector in the ansatz, define `σ=ln R_a`, derive the lower-dimensional Einstein–scalar–vector action and identify the background value of the vector for diagonal Kasner. Keep vector fluctuations and the massive KK tower distinct from the zero background vector.

**T7773 — ★ Einstein frame and proper time.** Use d for incoming spacetime dimension, d−1 for reduced spacetime dimension, and n=d−1 spatial directions. Derive `g_{d−1,E}=e^{2σ/(d−3)}ĝ` and `τ∝t^{1+p_a/(d−3)}` from the reduced action. The reduced spacetime must remain at least 3D; the S98 chain stops at 4D.

**T7774 — ★ Exponent map and denominator.** Prove `p′_i=((d−3)p_i+p_a)/(d−3+p_a)` and `Σp′_i=1`. Derive `p_a≥−(d−3)/(d−1)` from the full incoming Kasner–scalar constraints, hence `d−3+p_a≥(d−3)(d−2)/(d−1)>0` for d≥4. `p_a≤1` alone is not a denominator-positivity proof.

**T7775 — ★ Kasner–scalar constraint and field-space metric.** Derive the reduced scalar action in the convention `R−(1/2)G_AB∂φ^A∂φ^B`; transform every old scalar exponent `v′^A=v^A/(1+p_a/(d−3))`; derive the radion coefficient and verify whether `G_σσ=2(d−2)/(d−3)` for `σ=ln R_a`. Prove the full constraint; treat the one-radion formula as a checked special case.

**T7776 — ★ Recovery of S97 T7616.** Prove the radion exponent vanishes iff the removed exponent is zero, under the chosen radius coordinate and positive proper-time scale, so vacuum Kasner is preserved iff `p_a=0`; match `CARRIER_NOT_PRESERVED` otherwise.

**T7777 — ★ Closure K_{d,m}→K_{d−1,m+1}.** Define K_{d,m} with d spacetime dimensions, d−1 spatial exponents and field-space metric `G^(d)`. Prove the reduction updates all old scalar exponents, appends the radion and transports the full metric. Iterate `K_{D,0}→…→K_{4,D−4}` only while compact-isometry/truncation assumptions hold at every stage.

**T7778 — ★ Sign counts in K_{d,m}.** For n=d−1 spatial exponents and positive scalar energy prove `2≤#{p>0}≤n`, `0≤#{p<0}≤n−2`; give exact rational witnesses including `p_i=1/n` and `p=(x,x,−a,…,−a)`, `a=1/[4n(n−2)]`, `x=(1+(n−2)a)/2`. Treat zero scalar energy separately; report both time orientations at each stage.

**T7779 — ★ What is not derived.** Show the diagonal background has `A_μ=0`; distinguish this from vector perturbations and the KK tower, which are not thereby removed. Record radius stabilisation, matter content, consistency of truncation, circle/isometry assumptions and later-stage compactification as SOURCE_CONDITIONAL or NOT_DERIVED. No exponent renormalisation.

**T7780 — ★ fold-kk-reduce and R5 verdict.** Register `fold-kk-reduce` returning the full metric/scalar carrier, dimension labels, every old/new scalar exponent, field-space metric, constraints and conditional assumptions. Fill R5 as `CARRIER_PRESERVED[K_{D−j,j},SOURCE_CONDITIONAL[GR_BULK,KK,circle,isometry]]` or an exact scoped obstruction.

**T7781 — ★ Occupancy functional and variation domain.** State `U_a[V] = ∫[ρ + (c_W/G_k)W_k]ω_a` per branch (SOURCE_FAITHFUL / SIGNED / POSITIVE_MEASURE), the admissible variations (log-extent box under volume constraint, symmetric strain, content redistribution), domain, norm (source or declared) and symmetry.

**T7782 — ★ First variation at saturation.** Exact first variation on the box family and on strain; saturation conditions; stationary points; SOURCE_FAITHFUL ⇒ UNDERDETERMINED with the missing datum.

**T7783 — ★ Second variation — SIGNED.** Compute the constrained Hessian as a bilinear form, its exact inertia and eigenspaces relative to an explicitly declared/source inner product; compare with S97 inertia [2,1,0]. Do not infer operator self-adjointness without the metric.

**T7784 — ★ Second variation — POSITIVE_MEASURE.** Compute constrained Hessian and inertia independently. `U≥0` or `T_0000≥0` is not a PSD-Hessian proof; a positive function may have a negative Hessian. Convert to an operator only with a specified inner product; otherwise retain a bilinear form and mark operator spectrum unavailable.

**T7785 — ★ Hessian into bifurcation algebra.** Register `fold-bifurcation-occupancy`; pass a bilinear form or certified self-adjoint operator with inner-product provenance. Test invariant directions, but do not run nonlinear branching without the actual nonlinear residual required by §3.7.

**T7786 — ★ Finite-trigger-surface evaluation.** Evaluate candidate directions at the finite trigger surface χ=1 only with an available content/update law. Fixture content law is FIXTURE (AD-189); otherwise report trigger-surface direction `NOT_DEFINED`. Retire the S50 extremum (E17) as a direction source.

**T7787 — ★ Occupancy verdict.** `NATIVE_ROUTE_UNDERDETERMINED` / `STABILITY_OPERATOR_DERIVED[branch]` / `NO_SIMPLE_DIRECTION`; never a convenient kernel.

**T7788 — ★ ν and ν_bulk source search.** Quote every occurrence of `ν`, `ν_bulk`, OP11; units; whether `ν` is a model input (verification report) and the recorded CKM-phase tension; NuTriggerBridgeResult provenance fields.

**T7789 — ★ RVM law and permitted appearances.** Quote `ρ_vac(H)` if present and `dotρ_vac=−dotρ_m`; determine whether the source variables are densities or total comoving contents; separately locate/derive the full dust continuity equation `dotρ_m+3Hρ_m=−dotρ_vac` and the model-specific relation required for constant ν. State whether the source derivative relation alone is incomplete; enumerate permitted ν appearances under Rule 162.

**T7790 — ★ Content law symbolic in ν.** Start from `dotρ_m+3Hρ_m=−dotρ_vac`; derive `dotρ_vac=−3νHρ_m` (or the model-specific equivalent) from the quoted `ρ_vac(H)`/Friedmann system before inferring `ρ_m∝a^{−3(1−ν)}`. Then derive `M_com∝a^{3ν}` for pressureless matter in a comoving volume. Otherwise `CONTENT_LAW_ABSENT`.

**T7791 — ★ Regional measure and G_k.** Derive regional measures separately for R-ENT/R-MASS; retain AD-188 dimensional issue. Use `G_k` only where the source establishes it (RS 5→4 conditional); do not conflate area and volume or add a new length.

**T7792 — ★ Homogeneous expanding NO_GO.** Under the derived constant-ν pressureless RVM law, fixed `G_4`, comoving volume `∝a³`, R-MASS hoop radius `R∝a` and homogeneous expansion, derive `χ∝a^{3ν−1}` and prove for `ν<1/3` that a region starting below unity cannot reach χ=1. Label assumptions; no conclusion about local collapse.

**T7793 — ★ k=4→3 conditional bridge.** Formulate the collapsing-region `χ_4(t;ν)` using separate symbolic local density/content/volume/radius dynamics. Identify the exact missing law; do not transfer the homogeneous expansion scaling to collapse. Verdict `NU_TRIGGER_CONDITIONAL[RVM,k=4→3,local collapse law absent]` unless fully sourced.

**T7794 — ★ Bulk triggers and ν_bulk.** For k > 4 only symbolic `ν_bulk`; prove no admissible appearance of the 4D `ν` (AD-197).

**T7795 — ★ NuTriggerBridgeResult verdict.** Fill all fields; terminal `NU_TRIGGER_NOT_DERIVED` unless a source-backed equation with a proved root exists; mutant: substitute 0.00508 into a bulk trigger (must fail).

## Block D — Stage-indexed cascade recurrence (T7796–T7810; 15 tasks)

**T7796 — ★ Avalanche audit.** Document E20 in `FoldEventRankAnalysis.avalanche`: one `(χ₀,f,γ)` fixture, immediate re-trigger, implicit shortest-extent selection; keep it as FIXTURE adapter only.

**T7797 — ★ CascadeStage types.** Typed `CascadeStage(i,k,carrier K_{d,m},f_i,γ_i,r_i,selectionRule,timingBranch)` with `r_i=A_pre^(i)/A_post^(i)`, symbolic parameters and provenance per field. If storing `s_i=A_post/A_pre`, use an explicit reciprocal and never multiply by s_i.

**T7798 — ★ r_i orientation on the post-fold carrier.** Compute `r_i=A_pre^(i)/A_post^(i)` on the KK post-fold carrier. This is the S96 T7436 orientation required by the multiplicative recurrence. Exact for boxes/axis zonotopes; volume-only elsewhere. Include a mutant that swaps the ratio and verify it fails.

**T7799 — ★ Selection rule as declared input.** Per stage require an explicit typed selection rule (shortest extent, least occupancy, branch-selected axis, shortest-at-trigger, or NOT_DEFINED). Compare rules on S97 fixtures only as fixtures; none is native unless derived.

**T7800 — ★ General recurrence.** Prove `χ^(i+1)=χ^(i)(1−f_i)γ_(k_i,1)r_i` with `r_i=A_pre/A_post`, stage-indexed `k_i`, and explicit conservation assumptions. Reconcile `(χ′/χ)/γ=A_pre/A_post` with S96 T7436. Keep direct `γ_(k,q)=G_(k−q)/G_k` separate and conditional.

**T7801 — ★ Branch τ_retrig<τ_relax.** Event i+2 is admissible only after stage i+1 has been completed and its post-state satisfies `χ^(i+1)≥1`, with valid selection/carrier and no unresolved relaxation; state whether the triggering event itself used `χ^(i)≥1`.

**T7802 — ★ Branch τ_retrig=τ_relax.** Require an explicit source boundary/matching rule at equality; otherwise `TIMING_ORDER_UNDERDETERMINED` and no event is silently scheduled.

**T7803 — ★ Branch τ_retrig>τ_relax.** No immediate next event without a relaxation law; define a symbolic relaxation map and prove its domain/monotonicity before conditional re-trigger admissibility.

**T7804 — ★ Sharp conditional event bound.** With `χ^(0)` pre-event and event i+1 admissible only when `χ^(i)≥1`, let j* be the first post-stage with `χ^(j*)<1`. At most j* events have occurred and event j*+1 is blocked; prove `q_eff≤min(D−4,j*)`. If no undershoot occurs use D−4. State recurrence monotonicity/re-saturation assumptions and give sharp symbolic witnesses.

**T7805 — ★ Direct rank-q residue vs product.** Compare `f_(k,q)` and `1−Π(1−f_i)`; do not identify them without a composition law. Supply an exact counter-model and retain direct `γ_(k,q)` separately from the rank-one product.

**T7806 — ★ Full-cascade conditions.** Exact semialgebraic conditions for reaching 4D from D = 5…11 in branch <; prove they are not implied by any source datum (or cite the datum).

**T7807 — ★ Fixture regression.** Reproduce S97 chains as FIXTURE instances of the new recurrence; byte-identical rows for the S97 adapter (AD-187).

**T7808 — ★ fold-cascade-recurrence operation.** Register `fold-cascade-recurrence` returning `CascadeResult`; `fold-avalanche` becomes a deprecated adapter delegating to it.

**T7809 — ★ Orientation interaction.** Run the recurrence on both orientations (AD-190) where the carrier exponents enter; record differences.

**T7810 — ★ Block D verdict.** `CASCADE_RECURRENCE_PROVED[conditional]` with bound; `Q_EFF_BOUND[min(D−4, …)]`; timing-branch verdicts.

## Block E — SpectralTripleDeformationAlgebra; Q morphisms; star 71; A3 → finite comparator (T7811–T7835; 25 tasks)

**T7811 — ★ DeformationProblem carrier.** Exact `(A,H,D,J,Γ,𝒞)` plus deformation type, cochain spaces/differential, gauge action and optional Q-carrier/connection data. Domain predicate verifies spectral-triple axioms, `d²=0`, and preservation of the differential by any symmetry/invariant subcomplex. Separate D-, representation-, embedding- and Q-carrier deformations.

**T7812 — ★ SpectralTripleDeformationAlgebra class.** Implement a substantive `ConcreteAlgebra<DeformationProblem>` with executable predicates/laws; instantiate in `ConcreteMathematics`; implement at least one exact deformation-complex vertical slice with tests; MathTool discovery and typed-flow invocation. No skeleton-only completion.

**T7813 — ★ Complex type (a): D-deformations.** Build the actual `D`-variation complex with fixed `(A,H,J,Γ)`, exact gauge tangent and constraints. Do not infer D-rigidity from Hochschild vanishing; reuse FiniteDiracModuliAlgebra and determine whether nonzero D-moduli remain.

**T7814 — ★ Complex type (b): representation deformations.** Construct the actual J-compatible representation deformation complex. Use Hochschild vanishing only for associative-algebra deformations it governs; for module/representation rigidity prove the relevant `Ext¹_A(M,M)=0` under finite-dimensional semisimple hypotheses. Check the J-compatible subcomplex is preserved and its differential squares to zero.

**T7815 — ★ Complex type (c): subalgebra embedding variety.** Tangent space to the variety of subalgebras `A ⊂ End(H)` satisfying order-zero/first-order with D; quadratic obstruction; rigidity of semisimple subalgebras of a fixed representation type up to conjugacy (cite, check).

**T7816 — ★ Complex type (d): Q-carrier-compatible deformations.** Constraint set from the native Q-carrier (S96/S97 local projectors); tangent and obstruction.

**T7817 — ★ cohomology, obstruction-map, moduli-dimension.** Compute exact H⁰/H¹/H² only after certifying that the complex governs the deformation problem. A quadratic Kuranishi map is complete only with a proof higher obstructions vanish or the problem is quadratic; otherwise compute required L∞/A∞ terms or leave formal smoothness undecided. Never interpret cohomology dimension as a family count.

**T7818 — ★ local-to-global-compatibility.** Compatibility of local deformations with Q transport/descent; returns obstruction class or compatible global family.

**T7819 — ★ Laws, negatives and discovery.** Test rigid associative-algebra deformations, a nonzero D-moduli case, representation Ext¹ under checked semisimple hypotheses, a non-preserved J-subcomplex, a wrong governing complex and the cohomology-as-family-count mutant.

**T7820 — ★ Comparator Q1: gauge-algebra rigidity.** On CCM07/CC08 finite data (EXTERNAL_COMPARATOR): is A_F rigid given its representation type? discrete vs continuous; `DEFORMATION_RIGID[...]` expected.

**T7821 — ★ Comparator Q3: D_F moduli.** Dimension of D_F moduli mod gauge on comparator data; N (family number) recorded as input; multiplicity provenance.

**T7822 — ★ Native Q2: q-extension-uniqueness.** Register `q-extension-uniqueness`: does the native local Q-carrier extend uniquely to finite spectral data? H¹/H² of type (d) on native carriers; verdict.

**T7823 — ★ sm-deformation-native verdict.** Register `sm-deformation-native` and `sm-deformation-comparator`; terminal per Q1–Q3 with native/comparator separation.

**T7824 — ★ FiniteDiracModuliAlgebra extension.** Add ops constraining D by derived Q/representation carriers (native constraint rows typed with provenance); tests.

**T7825 — ★ TannakianReconstructionAlgebra extension.** Native descent data, reconstruction from derived tensors, family multiplicity as typed input vs derived quantity; tests; no multiplicity inserted.

**T7826 — ★ Shared vertex fibres.** Enumerate shared vertex fibres between the 17 Q components (S97) with exact fibre data.

**T7827 — ★ Candidate canonical morphisms.** For each shared vertex: maps intertwining the local projectors and isometric for the fibre inner product, determined canonically (no choice) or a family; record determinacy.

**T7828 — ★ Groupoid laws.** Inverse and composition laws exactly; failing pairs listed; no clique closure.

**T7829 — ★ Loop holonomy.** Holonomy around every cycle of the resulting morphism graph; trivial/nontrivial; consistency.

**T7830 — ★ Q gluing verdict.** `GLUING_DERIVED[components…]` or `GLUING_ABSENT[obstruction]`; INVESTIGATE ONLY (AD-191), no STRICT arrow closure from this block alone.

**T7831 — ★ ReductiveIncidenceInvariantAlgebra extension.** Full SL(5) Kempf/Hesselink certification scope: exact optimal 1-PS certificates, uniqueness up to parabolic, Hesselink stratum labels; model equivalence for Kempf = HN stated as a hypothesis.

**T7832 — ★ Star 71 structure.** Stabiliser in the relevant group, HN type, orbit data, invariants; reproduce S97 stability.

**T7833 — ★ Star 71 relations.** Relation to the label plane, the 13 one-line stars and fold/Q data; any distinguishing native datum.

**T7834 — ★ Native selector search.** Search for a selector from fold/Q history to star configurations; verdict `A3_SELECTOR_DERIVED` or `A3_NOT_SELECTED[missing selector]` (AD-192).

**T7835 — ★ A3 → finite comparator.** Native map from A3 data to finite spectral data or proof of limitation using the deformation results; external comparators never close the arrow.

## Block F — ExceptionalLieRepresentationAlgebra; E8 beyond root supports; E8 → SM objects (T7836–T7855; 20 tasks)

**T7836 — ★ ExceptionalLieData carrier.** Wrap S94 exact E8 roots/structure constants (`Session94Strat`, `ExceptionalLieCertificates`) without duplicating data; domain predicate checks type, rank and bracket table hash.

**T7837 — ★ ExceptionalLieRepresentationAlgebra class.** Implement a substantive `ConcreteAlgebra` over the S94 data wrapper with executable predicates/laws; instantiate in `ConcreteMathematics`; implement at least one exact operation (Jacobi certificate or Weyl dimension) with independent tests; MathTool discovery and typed-flow invocation. No copied E8 data or skeleton-only completion.

**T7838 — ★ chevalley-basis and structure-constants.** Chevalley basis with integral structure constants; sign conventions recorded; cross-check against S94.

**T7839 — ★ jacobi-verify.** Exact Jacobi identity on all basis triples (or certified spanning set with proof); E8, F4, G2 tests.

**T7840 — ★ highest-weight-module.** Weights and multiplicities via Freudenthal (reuse RootSystemAlgebra where applicable); tests: adjoint 248, 3875 multiplicities against Weyl dimension.

**T7841 — ★ weyl-dimension, centraliser, stabiliser.** Exact centralisers of elements/subalgebras, stabilisers of weights/gradings; tests.

**T7842 — ★ subalgebra-from-carrier.** Reductive subalgebra generated or centralised by a derived carrier/grading; Cartan type identification by computed invariants only.

**T7843 — ★ embedding-index, branching, decomposition.** Dynkin embedding index; restriction of representations along derived embeddings; decomposition with multiplicities.

**T7844 — ★ MatrixLieRepresentationAlgebra extension.** Exact embeddings and branching for matrix Lie algebras within its bound; interoperability tests with the exceptional algebra.

**T7845 — ★ Laws, negatives and discovery.** Tests: hard-coded SM subgroup rejected (mutant), wrong bracket sign detected, non-derived embedding rejected.

**T7846 — ★ AD-193 budget execution: non-root-support carriers.** Execute the preregistered bounded search for carriers without root support; log candidates, CPU/memory, stop condition.

**T7847 — ★ Completeness of remaining representatives.** Prove the parametrisation is exhaustive and covers all equivalence classes among the remaining 29/107 representatives, or list uncovered cases and the exact scope. Processing every generated candidate is not a completeness proof.

**T7848 — ★ G_0-conjugacy.** Decide `G_0`-conjugacy among carrier classes (not only W₀) with certificates (normal forms / invariants); bounded.

**T7849 — ★ Independent check.** Independent recomputation of the E8 classification within budget (separate code path).

**T7850 — ★ E8 classification verdict.** `E8_CARRIER_CLASSIFICATION_COMPLETE[bounded scope]` only if the candidate parametrisation is proved exhaustive and all equivalence classes covered; otherwise `E8_CARRIER_CLASSIFICATION_PARTIAL[exact covered scope; reason]`, even if the runtime budget completed.

**T7851 — ★ e8-carrier-subalgebra.** Register `e8-carrier-subalgebra`: derived subalgebra for each carrier class; typed `EmbeddingResult`.

**T7852 — ★ Cartan-type identification.** Identify the derived subalgebras' types by invariants (dimension, rank, Killing-form data, root system); no name assigned without invariants.

**T7853 — ★ e8-carrier-branching.** Register `e8-carrier-branching`: branch 248 (and preregistered further modules) along derived chains; typed `BranchingResult`.

**T7854 — ★ E8 → SM-object test.** Does any derived chain reach a subalgebra of type A2 + A1 + u(1) with a chiral one-family-type content? Report exactly what is derived; hypercharge normalisation never inserted.

**T7855 — ★ Block F verdict.** `E8_SM_CHAIN_DERIVED[...]`, `EMBEDDING_NOT_DERIVED`, or partial; separation of census from representation derivation.

## Block G — EquivariantIndexAlgebra; free-quotient index; boundary route; anomalies (T7856–T7870; 15 tasks)

**T7856 — ★ IndexProblem carrier.** Actual compact/declared finite spectral geometry, exact Dirac-type operator, spin/spin-c and bundle data, chirality, elliptic domain, genuine boundary data where present, optional finite group action with geometry action + spinor/bundle lift + operator-equivariance certificates. A fold quotient or orientation datum alone is not a group action.

**T7857 — ★ EquivariantIndexAlgebra class.** Implement a substantive `ConcreteAlgebra<IndexProblem>` with executable geometry/operator predicates and laws; instantiate in `ConcreteMathematics`; implement at least one exact index vertical slice on a valid test geometry with positive/negative tests; MathTool discovery and typed-flow invocation. No skeleton-only completion.

**T7858 — ★ dirac-index.** Chiral kernel/cokernel dimensions where exactly computable (finite, torus/flat atlases); index by heat-coefficient route cross-check where available.

**T7859 — ★ spectral-flow-index.** Index change along a native transition via `spectral-flow` of the bifurcation algebra; typed.

**T7860 — ★ equivariant-index and localisation-check.** Character only for a native finite action lifted to the relevant bundle and commuting with the operator. Apply fixed-point formula only at actual fixed-point sets; a free action has none for nonidentity elements. Keep ordinary and equivariant index separate.

**T7861 — ★ eta-boundary.** APS η-invariant and boundary correction with certified enclosures where a boundary exists; tests on intervals/discs with exact spectra.

**T7862 — ★ SpinGeometryAlgebra extension.** Extend dimension and carrier support where the source warrants (post-fold carriers K_{d,m} slices); tests.

**T7863 — ★ LocalBRSTCohomologyAlgebra extension.** Mixed and gravitational anomaly traces from derived representations; abelian/nonabelian anomaly cocycles; comparator labelling.

**T7864 — ★ Laws, negatives and discovery.** Tests reject inserted fixed points/orbifolds, non-native actions, missing spinor/operator lifts, invalid elliptic domains and index-as-family-count mutants.

**T7865 — ★ Free-action theorem.** Under compactness, ellipticity, finite free action, bundle/spinor lift and operator equivariance, prove/cite that the equivariant index character vanishes off identity and is an integer multiple of the regular representation. Explicitly show this does not imply zero ordinary index or absence of chirality.

**T7866 — ★ Native fold application.** Register `fold-index-free-quotient` only if a native finite group action on the actual fold geometry and its spinor/operator lift are derived. Otherwise `INDEX_ACTION_NOT_DEFINED`. If all hypotheses hold, report `EQUIVARIANT_INDEX_REGULAR_REPRESENTATION[…]`; never infer zero index or absent chirality.

**T7867 — ★ Boundary route on ∂V.** Register `fold-index-boundary` only if the source supplies the actual manifold-with-boundary, elliptic operator and admissible boundary condition. Otherwise `BOUNDARY_INDEX_NOT_DEFINED`; no invented APS condition, orbifold or fixed point (AD-179 NO).

**T7868 — ★ Index change across the fold.** Spectral flow of a Dirac family across a native transition `K_{d,0}→K_{d−1,1}` only if that operator family and bundle identification exist; otherwise `INDEX_FAMILY_NOT_DEFINED`.

**T7869 — ★ sm-anomaly-derived.** Register `sm-anomaly-derived`: anomaly checks on derived representations only (Block F); comparator representations labelled.

**T7870 — ★ Block G verdict.** `CHIRALITY_NOT_DERIVED[...]` / `EQUIVARIANT_INDEX_REGULAR_REPRESENTATION` / `BOUNDARY_INDEX_CONDITIONAL[...]`; no family count from an index.

## Block H — Typed integration aggregate, SST-98, regressions, architecture acceptance, verification, release (T7871–T7890; 20 tasks)

**T7871 — ★ SST98Inputs aggregate.** Build only from registered MathTool op results in the same run. Each field stores run ID, op ID, input hash, result hash, upstream hashes, provenance and terminal status. Reject fixture, manually assembled, stale-run and hash-mismatched inputs.

**T7872 — ★ MathTool pipeline runner.** Execute the full chain through MathTool in one run (no direct Java calls in the gate path); record hashes.

**T7873 — ★ FIXTURE gate separation.** `sst98-fixture-gate` for tests only; Rule 164 test: fixture results cannot close an arrow (mutant).

**T7874 — ★ Arrows fold → Q and Q → A3.** Evaluate with typed upstream inputs; terminal per arrow.

**T7875 — ★ Arrows A3 → finite and finite → SM objects.** Evaluate with deformation/exceptional results; terminal per arrow.

**T7876 — ★ Arrows rank, carrier, trigger, cascade, index.** Evaluate the compactification arrows (R1–R5, ν bridge, cascade, index) with typed inputs; terminal per arrow.

**T7877 — ★ SST-98 STRICT.** Register `sst98-arrow-certificate` and `sst98-gate` consuming `SST98Inputs`; STRICT terminal.

**T7878 — ★ SST-98 SPLIT_ALL.** Separate recomputation; never merged with STRICT.

**T7879 — ★ Common-origin test.** Fold/Q/A3/E8 common origin re-tested on typed results.

**T7880 — ★ S97/S96 regression on typed results.** Reproduce S97/S96 terminals or explain changes by E18–E21, C13–C24 or new derivations; never silently relabel the prior fixture census as a native integration result.

**T7881 — ★ Errata propagation.** Propagate E15–E21 to dependent documents and records; no silent rewrite.

**T7882 — ★ Mutation suite.** ≥ 60 mutants of §7.1 all killed; exact counts.

**T7883 — ★ Adapter re-derivation (AD-187).** S96/S97 adapter rows re-derived from typed results with byte-identical SHA-256; adapters marked deprecated export compatibility.

**T7884 — ★ Maven on FINAL tree.** Run every chunk (focused, s98, s97, s96, s95, s94, s88_93, s80_86, s70_79) on the S98-FINAL source tree; record per-chunk counts and tree SHA (Rule 169).

**T7885 — ★ Independent checker.** `check_independent98.py` independently recomputes R1 witnesses, only the proved part of R2 (refuse assumed full-state matrices), R5 including old-scalar transport and metric, conditional ν NO_GO, complete bounded axial subgroups, scoped Hochschild/Ext claims, free-action regular-representation theorem and E8 completeness boundary.

**T7886 — ★ Verifier.** `verify_session98.py` has ≥110 environment-independent checks, including Rules 158–169 and C13–C24; state exact count and ensure checks test the corrected ratio, nonlinear EBL carrier, scalar-metric transport, index-action prerequisites and genuine vertical slices.

**T7887 — ★ Reproduction script and coverage.** `tools/session98/reproduce98.sh` committed and run from a fresh clone of the bundle; coverage shards updated.

**T7888 — ★ Fixpoint and FINAL.** Committed tree equals regenerated tree; S98-FINAL; full SHAs.

**T7889 — ★ Release artefacts.** `RELEASE_S98.json`, `session98.bundle` (refs 80–86, 88–98 and every cited WIP ref), `PUBLIC_DELTA_S98.zip`, `WEB_UPLOAD_FIXUP_S98.md`, public-tree profile.

**T7890 — ★ Handoff.** `SESSION98_HANDOFF.md`: first line release rule, rank theorem status, open items, AD-200 onward with defaults, next pointer T7891.

---

# 5. REQUIRED DEPENDENCY ORDER

1. **Block A comes first.**
   - T7721–T7733 establish:
     - inputs and S97 reproduction (T7725);
     - the hygiene merge;
     - errata E18–E21;
     - ADs, rules and inventory;
     - the four-algebra plan and typed schemas.
   - T7734 preregisters the predictions and the E8 budget.
   - T7735 (PREREG) is an ancestor of every production FLOW commit.
2. **Block B — algebra before track.**
   - T7736–T7748 (EquivariantBifurcationAlgebra) precede every use of its operations.
   - The R1 proofs (T7749–T7752) are independent of the algebra and may run in parallel.
   - Then R2 (T7753–T7756, which needs T7738), R3/R4 (T7757–T7759) and the identification lemmas (T7760–T7763).
   - The branching chain runs T7764 → T7765 → T7766/T7767 → T7768.
   - T7769 registers the rank theorem. R5 stays open until T7780.
3. **Block C** needs B's spectral operations.
   - KK chain: T7771 → T7772–T7780, a linear chain. T7777 needs T7774–T7775.
   - Occupancy: T7781 → T7782 → T7783/T7784 → T7785 (needs T7738–T7744) → T7786–T7787.
   - ν bridge: T7788 → T7789 → T7790 → T7791 → T7792–T7795. This chain is independent of KK and occupancy.
4. **Block D** needs T7780 (carrier) and T7767 (branch-selected axis rule).
   - T7796 → T7797 → T7798 → T7799 → T7800 → T7801–T7803 → T7804–T7806 → T7807 → T7808 → T7809 → T7810.
5. **Block E, algebra second.**
   - T7811–T7819 precede T7820–T7823.
   - The extensions (T7824–T7825) may run in parallel.
   - Q morphisms T7826–T7830 are independent of the deformation algebra.
   - A3 chain: T7831 → T7832–T7834 → T7835. T7835 needs T7820–T7823.
6. **Block F, algebra third.**
   - T7836–T7845 precede the classification T7846–T7850.
   - Then T7851–T7855. T7854 needs T7851–T7853.
7. **Block G, algebra fourth.**
   - T7856–T7864 precede T7865–T7870.
   - T7859 needs T7740.
   - T7868 needs T7780.
   - T7869 needs T7855.
8. **Block H** runs after every block terminal.
   - T7871–T7873 come before the arrows T7874–T7879.
   - Then T7880–T7882, T7883 (adapters), and T7884–T7887.
   - The T7888 fixpoint precedes T7889–T7890.

**Ordering exception.** After T7748, Blocks E, F and G are independent of C and D, except where a dependency is stated above.

**Failed prerequisites.** A dependent ★ task becomes `BLOCKED_WITH_EXACT_REASON` or `UNDERDETERMINED`. It is never silently skipped or replaced by a hand-supplied object.

**Algebra order.** The order of the four algebras (AD-194) is binding for the **first production commit** of each algebra class.

---

# 6. IMPLEMENTATION REQUIREMENTS — MANDATORY ARCHITECTURE

## 6.1 Non-negotiable pipeline

**All production code MUST follow:**

`Algebra → concrete builder / registered operations → MathTool → typed flow`.

This is an implementation constraint, not a style suggestion.

- **Bypassing the pipeline fails the task.** A method that computes the right number but bypasses the Algebra/MathTool/typed-flow path does **not** satisfy a task.
- **Direct builder calls** are permitted only inside unit tests and independent checkers.
- **What S97 broke.** S97 kept registration and the MathTool route, but its integration gate consumed fixtures (E19), and its architecture inventory was malformed (E18).
- **What S98 must do.** S98 must satisfy all four layers and feed the gate from typed results (Rule 164).

### Layer 1 — Algebra

**The four new algebras (AD-194)** live in `groupimp/src/main/java/algebra/concrete/`. Each follows the repository pattern (`FiniteHochschildAlgebra`, `GraphHolonomyStarAlgebra`):

```java
public final class EquivariantBifurcationAlgebra extends ConcreteAlgebra<EquivariantOperatorFamily> {
    public EquivariantBifurcationAlgebra(ConcreteMathematics m) {
        super(carrier("EquivariantOperatorFamily", EquivariantOperatorFamily.class,
              "Exact parametrised Γ-equivariant operator family", EquivariantOperatorFamily::isValid), m.unit);
        unary("spectral-decomposition", algebra(), /* typed carrier */ ..., true, ...);
        ...
        law("…");
    }
}

```

**Instantiation.** Each is declared and instantiated in `ConcreteMathematics` next to the existing algebras (pattern near line 336: `graphHolonomyStars=new GraphHolonomyStarAlgebra(this); values.add(graphHolonomyStars);`):

- `equivariantBifurcation`
- `spectralTripleDeformation`
- `exceptionalLieRepresentation`
- `equivariantIndex`

**Carrier data classes** go in the matching mathematics packages:

| Data class                                           | Package                                                                       |
| ---------------------------------------------------- | ----------------------------------------------------------------------------- |
| `EquivariantOperatorFamily`                          | `mathematics/analysis` or `mathematics/linear`                                |
| `DeformationProblem`                                 | `mathematics/structures`                                                      |
| `ExceptionalLieData` and `ExceptionalRepresentation` | `mathematics/jordan`, next to `Session94Strat` / `ExceptionalLieCertificates` |
| `IndexProblem`                                       | `mathematics/topology` or the spin-geometry package                           |

**Algebra content rules:**

- Each carrier declares a real domain predicate (never `a -> true`), its exactness conditions, and its laws as `law(...)` text.
- No CCDR-specific scenario, expected verdict, target count or session constant may sit inside these algebras. They are general mathematics.
- `CCDRFinitePathAlgebra` is the **registrar**, not a domain algebra.
- Do not create new `Session98*` static helper classes that hold domain mathematics. Session classes only orchestrate.

**Six extensions** (AD-194; no new GIT algebra):

- `ReductiveIncidenceInvariantAlgebra`
- `TannakianReconstructionAlgebra`
- `MatrixLieRepresentationAlgebra`
- `FiniteDiracModuliAlgebra`
- `SpinGeometryAlgebra`
- `LocalBRSTCohomologyAlgebra`

Extend each in place, with new ops and laws.

### Layer 2 — Concrete builder / registered operations

- CCDR-specific operations are registered by a new `CCDRFinitePathSession98Operations.register(this, math)`.
  - Call it from `CCDRFinitePathAlgebra` immediately after line 763: `session97=CCDRFinitePathSession97Operations.register(this,math);`.
  - The registrar delegates to the four new algebras and the extended ones.
- Result records carry: certificate, hypotheses (with their check results), provenance class, source quotation ID, terminal status, op ID and result hash.
- Results may not be: `Object`; an untyped map; a stringly-typed boolean; or a `Vec(Q) → Mat(Q)` row table used as the primary result.
- No second path engine, hidden registry or side-channel result store.

### Layer 3 — MathTool

- Every new algebra op and CCDR registration must be discoverable and executable by MathTool, via `math.flow(...).performAlgebraTransfer("CCDRFinitePath.<operation>")` or the exact equivalent for algebra-level ops.
- Errors are typed, deterministic and fail-closed.
- No precomputed conclusion may be keyed on a fixture.

### Layer 4 — Typed flow

**Graph wiring.** Add every new operation to the typed graph / scenario matrix with real upstream and downstream types. The resource files must change; editing only `concrete-catalog.tsv` is not enough.

**Required graph rejections.** The graph must reject:

- a fold rank not computed from a map;
- an identification of two of `q_mode`, `q_shrink`, `q_fold` and `q_eff` without a map certificate;
- a post-fold carrier not produced by `fold-kk-reduce` or an obstruction;
- a numeric ν in a trigger;
- a cascade stage with an implicit selection rule;
- a cohomology group without a governing-complex certificate;
- an embedding not derived from a carrier;
- an index with a non-native action;
- a gate input without a producing op ID and hash.

## 6.2 Explicit repository reuse map

Re-verify each item on the live branch before coding.

| Existing component                                                                                                                     | Required S98 treatment                                                                                                                                                             |
| -------------------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `CCDRFinitePathAlgebra.java`                                                                                                           | Registrar. Add the S98 registrar after line 763 (S97). Existing S50 and S96/S97 registrations stay.                                                                                |
| `CCDRFinitePathSession97Operations.java`                                                                                               | Keep IDs. `sst97-*` become regression wrappers over typed inputs. `fold-avalanche` becomes a deprecated adapter delegating to `fold-cascade-recurrence`.                           |
| `CCDRFinitePathSession98Operations.java`                                                                                               | New registrar (§6.3).                                                                                                                                                              |
| `ConcreteMathematics.java`                                                                                                             | Four new fields and instantiations. No duplicates.                                                                                                                                 |
| `FiniteDiracModuliAlgebra`                                                                                                             | Reused by `SpectralTripleDeformationAlgebra` type (a), with no duplicate solver; extended with native constraint rows.                                                             |
| `FiniteHochschildAlgebra`, `SemiFreeDGAAlgebra`, `BoundedAInfinityAlgebra`, `BoundedLInfinityAlgebra`                                  | Reuse their cochain/cohomology machinery where applicable. The `FiniteHochschildAlgebra` scope is `Q[G]`, so a general `C*(A, End(H))` is new code inside the deformation algebra. |
| `AnalyticOperatorAlgebra`, `OperatorEvolutionAlgebra`, `MatrixSpectralOperations`, `RationalOperatorAlgebra`                           | Reuse exact spectral/Jordan routines inside `EquivariantBifurcationAlgebra`.                                                                                                       |
| `RootSystemAlgebra`                                                                                                                    | Reuse Freudenthal/Weyl dimension. Its Chevalley realisation covers only A/C/D ≤ 16, so exceptional realisation is new code backed by S94 data.                                     |
| `Session94Strat`, `ExceptionalLieCertificates`                                                                                         | Exact E8 source of truth. Wrap; do not copy.                                                                                                                                       |
| `MatrixLieRepresentationAlgebra` (dim ≤ 80)                                                                                            | Extend for embeddings and branching within its bound.                                                                                                                              |
| `SpinGeometryAlgebra`, `TwistedKahlerDiracAlgebra`, `CliffordSpinorModuleAlgebra`, `FiniteKTheoryAlgebra`, `TopologicalKTheoryAlgebra` | Index inputs and K-theory. Extend `SpinGeometryAlgebra` only where the source warrants it.                                                                                         |
| `LocalBRSTCohomologyAlgebra`                                                                                                           | Extend: derived-representation and mixed/gravitational anomalies (`symmetrized-cubic-trace` reused).                                                                               |
| `ReductiveIncidenceInvariantAlgebra`                                                                                                   | Extend: SL(5) Kempf/Hesselink certification scope.                                                                                                                                 |
| `TannakianReconstructionAlgebra`                                                                                                       | Extend: native descent, derived-tensor reconstruction, multiplicity provenance.                                                                                                    |
| `GraphHolonomyStarAlgebra`                                                                                                             | Q morphisms, groupoid laws, loop holonomy (Block E).                                                                                                                               |
| `FoldTransportDynamics`, `CCDRBoxFoldGeometry`, `FoldEventRankAnalysis`                                                                | ADM/Kasner/quotient code is reused. Cascade logic moves to the recurrence. The KK map is added as fold geometry, not as a new engine.                                              |
| `Session97Integration`, `Session97TypedGraph`                                                                                          | `standardInputs()` stays as a FIXTURE for tests only. The S98 gate uses `SST98Inputs`.                                                                                             |
| `TypedGraph` / scenario matrix / `DAOModuleFlow`                                                                                       | Add nodes, typed edges, preconditions and terminal rules for every S98 family.                                                                                                     |

### Existing operation IDs to audit and reuse

**S97 (22):**

- `fold-chi-dimension`, `fold-occupancy-branch`, `fold-weyl-eb-split`, `fold-kasner-classify`, `fold-tidal-operator`, `fold-bianchi1-flow`
- `fold-instability-eigenspace`, `fold-dynamics-theorem`, `fold-sign-reconcile`, `fold-trigger-predicate`, `fold-quotient-rank-q`, `fold-polytope-quotient`
- `fold-ellipsoid-projection-q`, `fold-event-rank`, `fold-direct-vs-sequential`, `fold-avalanche`, `q-transport-census`, `q-intercomponent-probe`
- `a3-selection-audit`, `e8-carrier-closure`, `sst97-arrow-certificate`, `sst97-gate`

**Earlier:**

- the S97 Mumford/HN ops on `ReductiveIncidenceInvariantAlgebra`;
- all 26 S96 ops;
- the S50 ops `compactification-selection-tensor` and `op19-occupancy-isoperimetry`, with errata E16/E17. **Neither may be used as a direction source.**
- `fold-holonomy-action`, `fold-orientation-rule`, `native-gamma-f-lift`.

If an equivalent op exists, extend it; do not duplicate it under a new name.

## 6.3 Required S98 operation families

**Algebra-level ops** (§3.7–§3.10) on the four new algebras, plus **CCDR registrations** in `CCDRFinitePathSession98Operations`:

1. **Bifurcation / rank:** `fold-bifurcation-adm`, `fold-bifurcation-occupancy`, `fold-bifurcation-cluster`, `fold-rank-theorem`.
2. **Carrier:** `fold-kk-reduce`.
3. **Trigger:** `fold-nu-bridge`.
4. **Cascade:** `fold-cascade-recurrence`.
5. **Deformation:** `sm-deformation-comparator`, `sm-deformation-native`, `q-extension-uniqueness`.
6. **Q / A3:** `q-shared-vertex-morphism`, `q-groupoid-holonomy`, `a3-star71-analysis`, `a3-native-selector`, `a3-finite-map`.
7. **Exceptional:** `e8-carrier-subalgebra`, `e8-carrier-branching`, `e8-g0-conjugacy`, `e8-sm-chain`.
8. **Index:** `fold-index-free-quotient`, `fold-index-boundary`, `sm-anomaly-derived`.
9. **Integration:** `sst98-inputs`, `sst98-arrow-certificate`, `sst98-gate`, `sst98-fixture-gate`. These do verdict orchestration only.

These IDs do not license placeholder methods. Every op has:

- a valid domain predicate;
- typed input and output;
- an exact law;
- at least one positive test and one negative test.

## 6.4 Required code-change sequence

For each new algebra, in the AD-194 order:

1. carrier data class with its predicate;
2. the algebra class with ops and laws;
3. `ConcreteMathematics` field and instantiation;
4. unit tests (positive, negative, laws);
5. MathTool discovery test.

Then, per CCDR family:

6. Typed result records in the builder layer.
7. Registration in `CCDRFinitePathSession98Operations` and the call from `CCDRFinitePathAlgebra`.
8. Typed graph / scenario matrix (resource diff).
9. Integration test through the public typed-flow path.
10. Adapters (`fold-avalanche`, `sst97-*`) delegating to the S98 typed families, with hash identity (T7883).
11. Independent Python verification: no session Java imports and no Java-generated expectations.
12. Coverage shards/index and verifier assertions.
13. Maven offline from the module root on the FINAL tree. No manual `javac` substitute.

## 6.5 Concrete typed result requirements

Use immutable records with strongly typed, validated fields:

- `SpectralFlowResult`: family hash, interval, crossings with crossing forms, regularity, signed flow, hypotheses.
- `MorseIndexResult`: λ, sign convention, orientation, index, eigen-data.
- `BifurcationResult`: `q_mode`, `E_crit` basis, isotypic data, isotropy lattice, axial subgroups, branches, hypothesis checks, `q_fold_candidate`, provenance, verdict.
- `StabilityOperatorResult`: branch, variation domain, norm provenance, Hessian, inertia, simple invariant direction (optional), verdict.
- `RankTheoremResult`: R1–R5 records (each with statement, hypotheses, proof certificate, verdict), identification lemmas, `q_fold` provenance `HARD_CORE`.
- `CarrierTransitionResult`: pre-carrier `K_{d,m}`, removed axis, post-carrier `K_{d−1,m+1}`, exponent map, constraint certificate, hypotheses (GR_BULK, KK, circle), not-derived list.
- `NuTriggerBridgeResult`: fields of §3.4.
- `CascadeResult`: stages (symbolic `f_i`, `γ_i`, `r_i`, declared selection rule, timing branch), admissibility predicates, bound, verdict.
- `DeformationResult` / `ObstructionResult` / `ModuliResult`: problem type, complex certificate (governs-proof), `H⁰`/`H¹`/`H²` dimensions and bases, Kuranishi map, moduli dimension, native/comparator label.
- `ExceptionalRepresentationResult` / `BranchingResult` / `EmbeddingResult`: data hash, highest weight, weight multiplicities, derived embedding chain, index, decomposition, invariants used for identification.
- `IndexResult` / `EquivariantIndexResult` / `AnomalyResult`: operator, geometry provenance, kernel/cokernel by chirality, character, localisation data, η and boundary terms (enclosures), anomaly traces, derived/comparator label.
- `SST98Inputs` / `SST98Result`: per field producing op ID, input/result hash, provenance; per-arrow verdicts; STRICT and SPLIT_ALL terminals.

## 6.6 Prohibited implementation shortcuts

**Architecture:**

- No second engine, wrapper-only algebra, shadow registry or docs-only pseudo-code.
- No algebra placed anywhere other than a `ConcreteAlgebra` subclass instantiated in `ConcreteMathematics`.
- No `a -> true` / `x -> true` predicates in new code.
- No direct production calls bypassing MathTool and the typed graph.

**Fixtures and hard-coded values:**

- No `Session97Integration.standardInputs()` or any fixture in the S98 STRICT/SPLIT_ALL gate.
- No hard-coded targets: no `q = 1`, number of families, SM subgroup, hypercharge, representation dimension or selected star.
- No numeric `ν`, `ν_bulk`, `γ`, `f`, `c_W`, `τ` or length.
- No desired `H¹` dimension.

**Unjustified mathematical steps:**

- No renormalisation of post-fold exponents.
- No orbifold, fixed point, group action/lift or boundary condition inserted to produce chirality.
- No orientation chosen to force a result.
- No branching-lemma conclusion without checked hypotheses.
- No cohomology interpretation without a governing-complex proof.
- No Kempf = HN without model equivalence.
- No support used as a carrier.
- No `W_0`-classes reported as `G_0`-orbits.

**Governance:** no change to premise status or AD adoption without explicit authorisation.

## 6.7 Acceptance tests for the architecture

**Per family.** At least one end-to-end test per §6.3 family (9 families), plus one per new algebra, must:

1. instantiate the production `ConcreteMathematics`/MathTool wiring;
2. discover the op;
3. invoke it through `math.flow(...).performAlgebraTransfer(...)` or the exact equivalent;
4. pass through the public typed graph;
5. obtain the typed result with its provenance;
6. match an independent exact computation;
7. fail with the expected typed error/status on invalid input.

**Extra tests:**

- Each of the four algebras appears in `ConcreteMathematics.values` and in MathTool discovery output.
- The S98 gate's inputs all carry producing op IDs/hashes from the same run.
- The fixture gate cannot close an arrow.
- `fold-avalanche` and the `sst97-*` adapters reproduce S97 rows byte-for-byte.
- The regenerated architecture inventory passes its well-formedness test (E18).

A unit test calling a builder directly is not sufficient.

**The verifier fails if:**

- any of the four algebras is not instantiated;
- the S98 registrar is omitted;
- an op is unreachable from MathTool/typed flow;
- any new predicate is trivially true;
- the gate references a fixture.

---

# 7. VERIFICATION, GOVERNANCE, AND RELEASE

## 7.1 Required verification

1. **Maven.**
   - Focused tests for every touched algebra, builder, registrar, typed graph and adapter.
   - Regression chunks s97, s96, s95, s94, s88_93, s80_86, s70_79.
   - **All on the S98-FINAL source tree**, offline from the module root, with the tree SHA recorded (Rule 169).
2. **Independent Python checker.** No session imports and no Java-generated expectations. It must cover:
   - R1 sign counts and witnesses (n ≤ 10);
   - R2 spectrum and constraint reduction;
   - the KK exponent map and the Kasner–scalar constraint on all preregistered points, and `K_{d,m}` closure;
   - the ν homogeneous NO_GO;
   - S_m axial subgroups (m ≤ 6);
   - the cascade recurrence on symbolic and fixture instances;
   - separable-algebra rigidity on comparator algebras;
   - Q morphism groupoid laws;
   - E8 Jacobi on a certified spanning set, the 248/3875 multiplicities and the bounded carrier scope;
   - the free-action regular-representation index on a valid test quotient (including a nonzero index example);
3. **`verify_session98.py`.** At least 110 environment-independent checks, including:
   - Rule 158–169 positive/negative scans;
   - the §6.7 architecture scans.

   State the exact count.
4. **Mutation suite.** At least 60 mutants, including at minimum:
   - **Ranks, carrier and trigger:**
     - identify `q_mode` with `q_fold`;
     - identify `q_shrink` with `q_fold`;
     - hard-code `q = 1` in an op;
     - report `q_eff` as a simultaneous rank;
     - off-by-one in the Kasner sign bounds;
     - swap the ADM multiplicities;
     - drop the Hamiltonian constraint;
     - force a time orientation;
     - renormalise post-fold exponents;
     - wrong Kasner–scalar coefficient;
     - fail to transform an existing scalar exponent or field-space metric;
     - claim denominator positivity from `p_a≤1` alone;
     - use only the `S_{m−j}×S_j` list as a complete axial census;
     - apply finite character projectors to a continuous group;
     - run EBL from a linear operator without a nonlinear residual;
     - drop the scalar exponent in `K_{d,m}` closure;
     - substitute numeric ν into a bulk trigger;
     - conflate ν and ν_bulk;
     - use the S50 extremum as a direction;
     - evaluate a direction at asymptotic exponents instead of the trigger surface.
   - **Cascade:**
     - uniform `f`/`γ` across stages;
     - implicit selection rule;
     - collapse the three timing branches;
     - identify the direct rank-q residue with the sequential product;
     - use post/pre area ratio multiplicatively instead of pre/post;
     - claim a monotone first-undershoot bound without checking re-saturation.
   - **Bifurcation and deformation:**
     - accept a branch without the absolute-irreducibility check;
     - accept a tangential crossing as genuine;
     - drop a Jordan block;
     - interpret `H¹` without a governing-complex certificate;
     - report a cohomology dimension as a family count;
     - treat deformations of a separable algebra as nontrivial.
   - **Q, A3 and E8:**
     - glue Q by clique closure;
     - ignore a groupoid composition failure;
     - promote star 71 to selected;
     - use Kempf = HN without model equivalence;
     - hard-code an SM subgroup or hypercharge;
     - use a non-derived embedding;
     - report `W_0`-classes as `G_0`-orbits;
     - exceed the E8 budget silently.
   - **Index:**
     - insert a fixed point or orbifold;
     - use a non-native group action or omit the spinor/operator lift;
     - infer zero ordinary index from a free-action character;
     - report an index as a family count.
   - **Architecture and release:**
     - feed fixture inputs to the STRICT gate;
     - register an op with a trivially true predicate;
     - omit a new algebra from `ConcreteMathematics`;
     - omit the S98 registrar;
     - bypass MathTool/typed graph;
     - change the rows of an S97 adapter;
     - run Maven on a non-FINAL tree;
     - cite a ref absent from the bundle.
5. **CI status.** Report `CI_NOT_RUN` unless CI actually ran.
6. **Release fixpoint.** The committed tree must equal a freshly regenerated tree. `reproduce98.sh` must succeed from a fresh clone of `session98.bundle`.

## 7.2 Public-tree and archive rules

- No file may exceed 20 MiB. Archive parts plus the union manifest must equal the FINAL tree.
- The bundle contains refs session80–86 and 88–98 **and every ref cited by the release, handoff or verifier**. Session87 is void (AD-86).
- The public delta is generated against the actual live head; its dry-run result equals FINAL.
- The CONTENT and WEB_UPLOAD profiles check:
  - `docs/prompts/` (S93–S98);
  - `docs/audit/inputs/` (S90–S97);
  - the S97/S98 `docs/audit/*` and `evidence/**`;
  - `docs/audit/SST96_*`;
  - all `mathematics-coverage/` shards;
  - `.gitattributes` and `.gitignore`;
  - absence of `pax_global_header` and of a tracked coverage monolith;
  - **file modes**.
- `git push` is the primary route. A web upload needs per-path WEB_UPLOAD_FIXUP instructions, including directory creation, deletions and mode restoration. Note that the public tree has missed paths for six sessions running.
- Record full SHA-256 for: prompt, report, handoff, audit inputs, shards, verifier, checker, archive, bundle and release manifest.

## 7.3 Required deliverables

- `docs/prompts/SESSION98_PROMPT_T7721-T7890.md`
- `docs/audit/inputs/Session97_audit.md`
- `SESSION98_REPORT_T7721_PLUS.md`, `SESSION98_HANDOFF.md`, `RELEASE_S98.json`, `session98.bundle`
- `PUBLIC_DELTA_S98.zip` (or patch), `WEB_UPLOAD_FIXUP_S98.md`
- `ARCHITECTURE_INVENTORY_S98.md` (well-formed), `CORRECTIONS_S98.md` (E18–E21 onward), `RANK_THEOREM_S98.md`, `CARRIER_KK_S98.md`, `NU_BRIDGE_S98.md`, `NEW_ALGEBRAS_S98.md` (carriers, ops, laws, tests per algebra)
- `tools/session98/reproduce98.sh`, `verify_session98.py`, `check_independent98.py`, mutation report, Maven chunk reports with tree SHA
- Updated coverage shards and index; complete ledger; dependency diagram; STRICT/SPLIT_ALL gates; provenance matrix

---

# 8. TERMINAL ACCEPTANCE CRITERIA

1. Exactly 170 tasks T7721–T7890, contiguous, with one verdict each; every ★ task terminal; zero unclassified. Resource-limited and source-blocked tasks are terminally labelled, not passed with placeholders.
2. S97 bundle and inputs verified. S97 reproduction is recorded, including the 148/149 WIP-ref discrepancy and the Maven reruns on FINAL. Missing inputs are reported, not fabricated.
3. PREREG precedes all production FLOW commits. The E8 budget is preregistered (AD-193).
4. **Four new algebras** are implemented in AD-194 order. Each is a `ConcreteAlgebra` subclass with real predicates and laws, is instantiated in `ConcreteMathematics`, is discoverable by MathTool, and has a typed-flow test. The **six extensions** are done or have an exact blocker.
5. R1–R4 are proved with exact certificates. Identification lemmas carry separate verdicts. `q_fold = 1` is recorded as `HARD_CORE` only.
6. R5: the KK carrier map is derived with dimension-consistent `K_{d,m}` indexing, transport of every scalar exponent and the full dimension-dependent field-space metric, its constraint and closure, or an exact scoped obstruction. No renormalised exponents.
7. Branching analysis uses an actual nonlinear equivariant residual and checked theorem-specific hypotheses; operator-only cases remain linear-only. The mode→fold verdict is explicit.
8. Occupancy Hessian derived per branch, or `NATIVE_ROUTE_UNDERDETERMINED`. Directions are evaluated at the finite trigger surface. The S50 extremum is retired as a direction source.
9. `NuTriggerBridgeResult` is complete. No numeric ν appears in any trigger.
10. The cascade recurrence is stage-indexed and symbolic, uses `r_i=A_pre/A_post`, gives three timing branches and states the first-undershoot/re-saturation convention for its conditional bound.
11. Deformation: Q1–Q3 answered (comparator/native separated); rigidity is proved or cited with checked hypotheses.
12. Q morphisms are investigated with groupoid laws and holonomy. Star 71 is analysed. The A3 selector is derived or reported `A3_NOT_SELECTED`.
13. E8: bounded classification executed; `G_0`-conjugacy decided within budget; derived subalgebras and branching produced; no hard-coded SM data.
14. Index: free-action theorem applied only after native finite action and spinor/operator lift are proved; otherwise `INDEX_ACTION_NOT_DEFINED`. If applicable, report the regular-representation constraint, not a trivial/zero index. Boundary route classified; anomalies only on derived representations.
15. The SST-98 gate consumes only typed results of registered ops from the same run, and fixtures are separated. At least one native arrow is closed, or an exact obstruction is given per arrow.
16. Maven (on FINAL), verifier, independent checker, mutants, regressions, coverage and public-tree profiles all have exact outcomes. `CI_NOT_RUN` unless observed. Fixpoint proven. The bundle includes every cited ref.
17. STRICT governs; SPLIT_ALL is separate. No adoption; AD-97 NOT YET.
18. FINAL, the release JSON, bundle, delta, handoff and the T7891 pointer are hash-consistent.

Any breach fails acceptance. Completing the task list means completing the evidence/status accounting, not falsely marking every mathematical or implementation target as derived.

**Acceptable outcomes:** valid no-gos, underdetermination, `MODE_FOLD_MAP_ABSENT`, `NU_TRIGGER_NOT_DERIVED`, `GLUING_ABSENT`, `A3_NOT_SELECTED`, partial E8, `CHIRALITY_NOT_DERIVED`, or an unchanged SM terminal.

**Not acceptable:** fabricated premises, dynamics, thresholds, lengths, planes, ranks, counts, embeddings, carriers or chiral spectra.

---

# 9. FINAL RESPONSE FORMAT

1. **Preflight and S97:** live head, bundle (WIP ref), inputs, reproduction, hygiene merge, Maven on FINAL.
2. **AD/rulebook:** the AD-187–199 ledger; compliance with Rules 158–169.
3. **New algebras:** per algebra — classes, carriers, ops, laws, `ConcreteMathematics` wiring, MathTool discovery, tests. The six extensions.
4. **Compactification-rank theorem:** R1–R5 with certificates; identification lemmas; worked point; the table of the four quantities.
5. **Mode→fold:** tie groups, axial subgroups, branching outcomes, verdict.
6. **Occupancy Hessian:** per branch; trigger-surface direction; the S50 retirement.
7. **ν bridge:** the `NuTriggerBridgeResult` fields and verdict.
8. **Cascade:** recurrence, timing branches, bound on `q_eff`.
9. **Deformation:** Q1–Q3, rigidity, moduli; native versus comparator.
10. **Q/A3:** morphisms, groupoid, holonomy; star 71; selector; A3 → finite.
11. **E8:** budget, completeness, `G_0`-conjugacy, derived subalgebras, branching, SM-object test.
12. **Index/anomaly:** free-quotient result, boundary route, index change, anomalies.
13. **Integration / SST-98:** typed inputs, arrow certificates, STRICT, SPLIT_ALL, common origin, gate and diagram.
14. **Code architecture:** changed classes, registrar, typed results, typed-graph diff, MathTool route, adapters, acceptance tests.
15. **Verification/release:** Maven (tree SHA), verifier, checker, mutants, CI status, fixpoint, archive, bundle, delta, profiles, full SHAs.
16. **All 170 task verdicts,** each with status, provenance, dependency and evidence pointer.
17. **Remaining author questions:** AD-200 onward only, each with a default. Do not reopen answered ADs.
18. **Next pointer:** T7891.

## 9.1 Handoff first-line rule

The handoff states the exact verified release state.

- It may say `session98.bundle VERIFIED` only after verification.
- It names:
  - the actual live public head;
  - the final commit;
  - every missing or upload-fixup path.
- Every script and ref it cites must exist in the FINAL tree and the bundle.
- Never copy a previous session's SHA. Never claim a push or web upload succeeded without observing it.

**END OF SESSION 98 PROMPT — T7721–T7890 (EXACTLY 170 TASKS).**
