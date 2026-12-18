# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 86 — 170-TASK DECISIVE FULL STRUCTURAL / ALGEBRAIC SM DERIVATION
# PREMISE-MINIMAL THEOREM WITH NATIVE-CLOSURE CERTIFICATE (SST-86)

**Allocation:** T5681–T5850, exactly 170 tasks  
**Mode:** structural/algebraic, implementation-first, theorem-and-certificate driven  
**Date:** 18 December 2026  
**Repository:** https://github.com/rakovpublic/algebraphysicsflows  
**Branch:** `ccdr-derivation-audit`  
**Task pointer:** T5681  
**Decision state:** AD-58..AD-64 answered and locked in §2  
**Primary scope:** P7, the end-to-end structural flow, and the closure certificate  
**Secondary scope:** P1, P8 and P9 only through proved correspondence maps  
**Frozen scope:** P2–P6 unless a regression is demonstrated

Session 86 is decisive because it must establish what is actually derivable, what remains conditional, what is excluded by the frozen native-construction grammar, and what is blocked. It is **not** authorised to presume that [SEL], [FAM] or X_GAUGE will close. The opening hypotheses below are research directions, not results.

---

# 0. MISSION AND NON-NEGOTIABLE RULES

## 0.1 Mission and baseline

Sessions 73–85 investigated a broad set of routes for the remaining structural residues:

- selection: incidence, GIT/Kempf–Ness, moment maps, deformation, Jordan/Peirce and derived incidence;
- families: flux, theta frames, exceptional series, Clifford carriers, Tannakian categories, quivers and K-theory;
- gauge: single-chart and multi-chart transport;
- dimensional transition: Stream T, whose Session 85 terminal was `N_PRESCRIBED_ONLY`.

The Session 85 premise ledger reported core `{SEL_B, X_GAUGE, X_TENSOR}`, minimal residual size 4, plus [SEL] and [FAM]. This is the **input ledger to audit**, not a preordained final answer. Recompute it from the frozen Session 85 evidence and preserve the distinction between evidence changes, scope changes and relabellings.

Session 86 investigates three promising routes:

1. [SEL]: neighbour-plane uniformity (NPU), the exact all-neighbour equality condition associated with A3;
2. [FAM]: the native homogeneous geometry OG⁺(5,10) and explicitly authorised label-built bundles;
3. X_GAUGE: canonical building projections from vertex parabolics, followed by a separate test of whether these projections lift to actual field-fibre transport.

None of these routes is assumed to succeed. Each must terminate with a theorem, a scoped no-go, a conditional result or an exact blocker.

The terminal theorem must be one of:

| Terminal label | Required meaning |
|---|---|
| `SM_STRUCT_DERIVED_OVER[I86]` | Every structural residue in the frozen chain is derived from the native objects in I86, with no unrecorded premise. |
| `SM_STRUCT_CONDITIONAL[P*]` | The complete structural chain follows from a certified, consistent and premise-minimal set P* relative to the frozen candidate universe. |
| `SM_STRUCT_OBSTRUCTED` | A mathematical contradiction or exact obstruction prevents the chain, or all admissible candidate premise sets are inconsistent. Missing implementation alone is not an obstruction. |
| `SM_STRUCT_INCOMPLETE_WITH_EXACT_BLOCKER` | A dependency, resource limit, missing tool or incomplete computation prevents a terminal theorem; the exact blocker and completed partial results are stated. |

A conditional theorem is an acceptable decisive structural endpoint. It must not be described as a native derivation. A bounded closure certificate must never be described as a universal no-go.

## 0.2 Session 85 evidence corrections binding on Session 86

### F1 — NPU and the Session 85 moment-map row

The Session 85 report narrative stated that the moment-map equality locus differed from A3. That narrative conflicts with the actual `moment-map-85` implementation and summary row 15562. The implementation records, for each of the two frozen Hermitian forms, 84 stars and predicate agreement on all 84 between:

- equality in the moment-map triangle bound;
- equality of all associated Plücker planes;
- the A3 predicate;
- the line predicate.

The explicit witness `u1 = e1∧e2`, `u2 = e1∧e3` has two distinct planes and rank `{p,y1,y2}` equal to 3, so it is **not** an A3 star and is not a counterexample to the equivalence. It is a non-equality witness.

Correct the Session 85 narrative by erratum. Do not mutate the historical S85 record. The finite census is evidence for the tested stars, not a proof for arbitrary star sizes. T5696 must prove the general statement symbolically.

For a positive Hermitian form H on C^5, let P_i be the H-orthogonal rank-two projector onto the Plücker plane of neighbour i, and define

`mu_H(P_i) = P_i - (2/5) I`.

With the induced Hilbert–Schmidt norm, `||mu_H(P_i)||_H^2 = 6/5`. Therefore the triangle inequality gives

`||sum_i mu_H(P_i)||_H <= sum_i ||mu_H(P_i)||_H = r sqrt(6/5)`,

and equality holds exactly when all equal-norm vectors `mu_H(P_i)` agree, equivalently all P_i agree, equivalently all neighbour Plücker planes agree. This proves the moment-map equality ↔ NPU implication for a fixed positive H. It does **not**, by itself, prove any separately defined Hilbert–Mumford/DEG statement; the degree functional and its normalization require their own exact definition and proof.

NPU is the predicate: all A1-neighbours of a vertex carry the same Plücker point. On the S83 algebraic star criterion, this is the neighbour-plane formulation of A3. Prove both directions and handle r=0/r=1 boundary conventions explicitly; the main theorem is for r ≥ 1.

The compact/Hermitian forms used in S85 were declared external frozen inputs. Therefore:

- the A3 ↔ NPU algebraic statement must be proved without silently making a compact form native;
- the moment-map equivalence is conditional on each explicitly frozen positive H;
- invariance under changing H must be stated only if proved;
- `DEG-maximal` is a separate equivalence to prove using the exact frozen degree functional;
- the finite S85 agreements are census evidence, not the universal proof.

### F2 — Stream T frame dependence

Session 85 `TT_DERIVED[S-FRAME]` used a frame that the predating text does not uniquely specify. Reclassify it as `TT_CONDITIONAL[frame]`. The overall Stream T terminal remains `N_PRESCRIBED_ONLY`. Do not let the frame reading become a native selector or alter the hard core.

### F3 — X_GAUGE no-go scope

The Session 85 X_GAUGE no-go concerned the enumerated chart-assignment transport rules on U85-CX. Those rules are not all gauge-covariant. Reclassify the claim as `NO_GO_SCOPED[U85-CX × TR85]`, not as a universal no-go for every possible native transport. Tits-building projections are a new candidate route, not a proven gauge construction.

### F4 — k=5 little Weyl group

Where Session 85's k=5 little Weyl group result relies on a cited Springer–Vinberg identification, label the result `PROVEN_COMPUTER_ASSISTED_MODULO[Springer–Vinberg]` until the normaliser/reflection action is realised and checked natively.

### F5 — k=4 rejection

The Session 85 rejection of the ambiguous k=4 candidate lacked an exact dual certificate. Supply an exact left-null certificate or reopen the candidate. Do not preserve the rejection solely from modular rank screens.

### F8 — three-column counting

Do not report inventory renaming as relabelling or as new evidence. Recompute evidence changes (new proof/data), scope changes (same evidence in a different universe), and relabellings (same evidence and scope, different status vocabulary) separately. Session 85's three-column count reported zero evidence changes within its own R85 comparison; reproduce the underlying rows before repeating that statement.

### F9 — OG⁺ native status

The Session 85 PR-I85 already identified the base variety `OG⁺(5,10) = Spin(10)/P5` as native because its points are the native pure-spinor labels. The inaccurate part was the blanket treatment of its K-theory bundle/twist choices as external. AD-62 now promotes only the explicitly enumerated canonical bundles to native status. Do not claim that every arbitrary twist or homogeneous bundle is automatically native.

### F10 — closure work and ISO_CARRIER

Give ISO_CARRIER one consistent label. Closure tasks must be implemented, not labelled blocked merely because an operation is missing. Retire the unbounded raw G_min k=7 search; replace it with the finite, frozen I86^{≤3} construction exercise. A finite result is scoped to that grammar and depth.

## 0.3 Hard-core invariants — do not alter

The P7 hard core remains the local, asynchronous, one-dimension-at-a-time reduction rule with local saturation `chi_D^sat -> 1`. It remains a **formal premise**, not a derived physical mechanism. Stream T's Session 85 terminal was `N_PRESCRIBED_ONLY`.

Session 86 does not alter the hard core, does not infer simultaneous multidimensional compactification, and does not change the one-step fold convention. Any reading-dependent `n_geom` remains a separately labelled result/tension. AD-54 is carried unchanged.

Stream T remains firewalled in its typed node `CCDR_DIMENSIONAL_TRANSITION`. It has no downstream dependency that silently changes HC, the P7 algebraic branch or the new NPU definition.

The fold-to-star bridge (FSB) may be studied only as `CONDITIONAL_ON_PRINCIPLE[FSB]`. AD-41 strict and the fold-dictionary firewall apply. A conditional implication from FSB to NPU is not a native derivation of FSB.

## 0.4 Implementation architecture

Mandatory architecture:

`Algebra -> concrete builder / registered operations -> MathTool -> typed flow`.

Extend the existing `CCDRFinitePathAlgebra`, registered `CCDRFinitePathSession*Operations`, extension register, scenario matrix and typed graph. Do not create a parallel engine, alternate mathematical service, wrapper engine or documentation-only derivation.

All mathematical calculations must be carried out by registered Java operations with typed inputs/outputs and exact arithmetic where applicable. Python is an independent verifier for finite tables and certificates; it must not replace Java production calculations. Maven is the build/test authority.

Lean 4 (mathlib if installable) is a certificate checker only under AD-55. It checks exports from the registered Java operations; it is not a production engine or an alternate source of results.

No hardcoding in production builders of:

- Standard Model matrices, generators, charges, multiplicities or expected outputs;
- the integer 3 or an assumed number of families;
- the six expected sector types;
- A3/NPU as a selector or an output;
- a fold dictionary, preferred fold direction, family symmetry or chiral projection;
- the output values of the SM comparator.

The reference Standard Model tables may appear only in the separate comparator after all flow outputs are frozen and hashed.

## 0.5 Status vocabulary

Task verdicts:

- `PROVEN_AND_IMPLEMENTED`
- `PROVEN_COMPUTER_ASSISTED`
- `PROVEN_COMPUTER_ASSISTED_MODULO[cited theorem]`
- `PROVEN_FORMALLY_CHECKED`
- `PARTIALLY_PROVEN`
- `CONDITIONAL`
- `NUMERICAL`
- `FALSIFIED`
- `NO_GO_SCOPED[U]`
- `UNDERDETERMINED`
- `BLOCKED_WITH_EXACT_REASON`
- `OPEN`

Residue labels:

- `DERIVED_OVER[I86]`
- `DERIVED_OVER[I86 | C]`
- `CONDITIONAL_ON_PRINCIPLE[P]`
- `NO_GO_SCOPED[U]`
- `NO_GO_SCOPED[I86^{<=3}]`
- `INDEPENDENT[U]`
- `ENTAILMENT_NECESSARY[U]`
- `FLAG_LEVEL`

Terminal labels are the four SST-86 labels in §0.1. Stream T labels carry the S85 vocabulary plus `TT_CONDITIONAL[input]`.

Rules:

1. One status per typed matrix cell.
2. A missing implementation is not a mathematical obstruction. Build it or report `OPEN` / `BLOCKED_WITH_EXACT_REASON` with the precise resource or dependency.
3. No ★ task may end `PARTIALLY_PROVEN`.
4. `PROVEN_COMPUTER_ASSISTED_MODULO[T]` means the stated result depends on cited theorem T; computing examples or Weyl data does not remove that dependency.
5. A status may be stronger only when the evidence supports it; never upgrade finite-census evidence to a universal theorem.

## 0.6 Anti-laundering rules

Rules 1–23 from S85 are carried forward. The following rules are binding additions/refinements for S86.

**24 — Narrative/evidence consistency.** Every report sentence making a numerical, equality, inclusion, status or comparison claim must cite the exact summary row/certificate that supports it. The verifier parses summary rows and rejects a contradictory narrative. Preserve the immutable S85 record and issue an erratum for corrected interpretation.

**25 — Choice-dependence.** Any construction depending on a non-native chart, frame, basis, assignment, compact form, random seed, stabilising element or other undeclared choice is a reading. A no-go is scoped to the exact frozen universe and choice rules. It is not a universal no-go for the residue.

**26 — Closure certificate.** `NO_GO_SCOPED[I86^{<=3}]` requires (i) a finite, typed constructor grammar frozen before evaluation; (ii) every well-typed term up to the depth bound enumerated, normalised and hashed; (iii) a complete type census; (iv) exactly one status for every residue × term cell; and (v) an exact countermodel for every `FAILS` cell. If resource limits truncate enumeration, closure is incomplete and must not be called complete.

**27 — Premise minimality.** P* is minimal only relative to a complete, frozen candidate universe U_PM86. Require exhaustive subset entailment, every proper subset to fail with an exhibited countermodel and failing chain step, leave-one-out independence witnesses for each premise, a model satisfying all premises in P*, and a proof that the reported set is inclusion-minimal. Also report all minimum-cardinality sets if more than one exists. State explicitly that minimality is relative to U_PM86, not all imaginable theories.

**28 — Flow/comparator isolation.** The end-to-end flow consumes only the frozen native base objects/operations plus P* as typed premise nodes. Its output tables and hashes are committed before the SM comparator runs. The comparator is a separate operation with read-only access to the frozen outputs and no write path into flow nodes. It may report mismatch; it cannot alter output or feed target values back into construction.

**29 — Cited-theorem provenance.** Any result using a cited theorem as a mathematical step (Borel–Weil–Bott, Atiyah–Bott, Springer–Vinberg, Lichnerowicz, etc.) carries `PROVEN_COMPUTER_ASSISTED_MODULO[theorem]` unless the theorem itself is proved/formally checked in the authorised scope. Implementing Weyl actions, weights, lengths, fixed points or an index formula is not by itself a proof of the theorem invoked.

**30 — Native-object inventory firewall.** AD-52 is binding. Native Stream T objects include `chi_k`, `U_a`, `omega_a`, `M_ab`, `I_k`, the stated `G_k` matching and fold address `(n_k^fold, epsilon_k)`. The source does not define a full occupancy tensor `U_ab`. `U_hat_ab`, `F_k`, `J_k`, a rank-n projection and post-fold update rules are readings, not native. Do not list `U_ab` as a native base object or constructor input. Do not invent an action functional.

**31 — OG⁺ native-bundle boundary.** AD-62 promotes only: the native base OG⁺(5,10), its tautological rank-five bundle, explicitly typed exterior powers, the spinor line, and bundles induced from the stabiliser of a native label, within the frozen weight bound. Arbitrary twists, arbitrary dominant weights, arbitrary flag spaces and any unlisted bundle remain external/conditional. The native base-variety status predates S86; the explicit bundle promotion is the new AD-62 scope.

**32 — Building projection versus fibre transport.** A canonical combinatorial projection between chambers/residues is not automatically an invertible linear map between field fibres. Prove separately: (i) building projection exists and is unique under the exact residue hypotheses; (ii) a well-defined lift to fibres exists; (iii) it is invertible and equivariant; (iv) it respects inverse/composition/overlap; and (v) its loop composites define the claimed connection/holonomy. Never use the word “gauge connection” before these conditions are met.

**33 — PMT candidate-universe freeze.** Freeze the exact, finite candidate atom pool and chain semantics in PR-PMT86 before Block B–F results. No ellipsis, post-result pruning or candidate insertion is allowed. A premise set is minimal only relative to that frozen pool. New candidates discovered later are reported as outside-universe and require a new preregistered session.

**34 — No premise by output leakage.** Do not put A3, NPU, a three-family result, a desired gauge group, a desired hypercharge, six sector types or known SM output into a constructor seed, field, weight, grading, normalisation or comparator input. The verifier audits provenance from source objects to outputs.

## 0.7 Do not repeat retired routes

Do not rerun as new research the following Session 73–85 routes, except as regression or as a precisely scoped theorem input:

- radius-1 enumeration;
- Curie;
- tau transport;
- T-COLL;
- T² flux;
- external S3;
- Spin–Z4 counts;
- E7 sl3 frame;
- E8 (3,27) family argument;
- the one-at-a-time projector as a new selector;
- KN maximum used as a selector without the R1/NPU correction;
- Peirce-2 as an independent new selector;
- single-chart holonomy;
- S85 chart-assignment rules TR85 except as regression;
- Tannaka reconstruction of its input category;
- PR-NUM-5 census;
- the S85 Stream T trigger, selector and multiplicity analyses except for correction/consolidation;
- raw G_min k=7 unbounded search.

The goal is not to generate more candidate mechanisms indiscriminately. It is to close or certify the remaining structural residues and their dependencies.

---

# 1. INPUT STATE, REPOSITORY PREFLIGHT AND PROVENANCE

## 1.1 Repository state observed at prompt preparation

The latest public `ccdr-derivation-audit` branch observation used for this prompt was:

- branch: `ccdr-derivation-audit`;
- public HEAD: `d67075847ea7595c9de5e8b141b8a7b8e8a36276`;
- commit message: `upd`;
- parent: `9e1fbcfb0384391e11f9baaf5357ffc3367489f3`;
- tree: `5b762aeb7554421e9b67b3a0b1584dd47ee8f165`;
- commit time: 2026-12-18T11:13:06Z.

Re-fetch all state at execution. Do not treat these values as guaranteed to remain current.

The public branch tree contains `SESSION85_REPORT_T5511_PLUS.md`, `SESSION85_HANDOFF.md`, S85 audit documents, task/operation exports, Java sources and `docs/prompts/SESSION85_PROMPT_T5511-T5680.md`. The S85 theorem note `docs/audit/SST85_TRANSITION_AND_RESIDUE_THEOREM.md` is absent from the observed public branch tree. The Session 85 bundle is an external bundle artifact, not an ordinary repository-tree file. The prompt names the claimed S85 bundle tip `2989e8b7011fb1f4f3b867ce3724b1331ccbde7e`, verification commit `faac2c09c1d6ac85c8ff04e07823a4ad9fd21672`, results commit `31a4cfe36e28c6029819f8eaa86e01cff75d36a0`, and preregistration commit `f30257f2da19028394084177838f75d4ce596622`.

**Critical provenance instruction:** verify the actual `session85.bundle` from the workspace/attached artifacts before claiming it exists or is verified. The public branch snapshot alone does not prove that the bundle's objects are locally available. If the bundle is absent or unverifiable, do not fabricate refs, ancestry, a merge or a `VERIFIED` handoff. Record `S85_HISTORY_NOT_RESTORABLE_WITH_AVAILABLE_OBJECTS`, identify the missing object/ref, restore only files whose contents/blobs can be independently verified, and deliver a patch/bundle fallback only if it can be built and verified honestly. An absent SST85 note must be restored only from a verified blob/bundle/source; do not reconstruct a theorem note from a report summary and present it as the original.

The prompt's stated tenth-squash comparison is:

- public HEAD `d6707584` vs S85 tip `2989e8b7`;
- 90 paths differ;
- 87 mode-only changes;
- S85 theorem note deleted;
- `.gitattributes` deleted;
- `pax_global_header` added;
- `.gitignore` reduced by three lines.

Recompute every path, blob and mode from actual available objects. Do not reuse these counts without reproduction.

## 1.2 Session 85 baseline to reproduce

At the S85 final tip, the reported baseline was:

- compile: offline clean compile exit 0, 19 seconds;
- focused Maven: 119 tests, zero failures/errors/skips, 8:14 minutes;
- `check_independent85`: 18/18;
- `verify_session85 --bundle`: 28/28;
- mutations: 20/20 rejected;
- full re-export: 35/35 operation row sets byte-identical;
- operations: 4,415;
- graph v20: 1,718 nodes / 3,976 edges / 98 EXT / 0 violations;
- top-level `SM NOT_DERIVED`, 0/54 N-gates, AD-57 NOT YET, S3 frozen, HC unchanged.

Stream T terminal: `N_PRESCRIBED_ONLY`. Under S-FRAME, one direction is prescribed by the source's `argmin_a U_a`; this is a source-level prescription, not a derived physical mechanism. Other readings permit different multiplicities. `n_enc`, `n_geom`, `n_large`, `n_retrig`, `N_events` and `n_peaks` remain distinct.

Selection: S85 row 15562 shows 84/84 agreement for the equality/A3/line/equal-plane predicates under each of the two tested Hermitian forms; the S85 narrative interpretation was wrong and must be corrected by F1. The 84-star table does not prove all-r universality.

Matter/family: S+ sectors had dimensions 6, 3, 3, 2, 1, 1; the Tannakian stabiliser reconstructed the input category; the quiver had six vertices and 22 arrows and was wild; OG⁺ K-rank was 16. S6.count remained blocked. S6.completeW and S6.align were conditional/derived over ISO_CARRIER, not a derivation of three families.

Gauge: S85 multi-chart holonomy depended on assignments. X_GAUGE no-go is scoped to U85-CX × TR85; Chern–Weil and bordism remained blocked; SEL_B had no N_e field.

D-STRAT: k=4 complete with 63 characteristics; k=5 semisimple quotient data were computed, but nilpotent and mixed orbits remained blocked. k=5 little Weyl group had a Springer–Vinberg theorem dependency unless the native normaliser is constructed.

S85 did not derive the physical compactification mechanism or event multiplicity. It did not derive the Standard Model: 0/54 N-gates.

## 1.3 Required input files and sources

At execution, fetch/hash and inspect:

- `SESSION85_REPORT_T5511_PLUS.md`;
- `SESSION85_HANDOFF.md`;
- `SST85_TRANSITION_AND_RESIDUE_THEOREM.md` if present in a verified bundle/source;
- all `docs/audit/*_S85.md` stream/errata files;
- `docs/audit/TASK5511_PLUS_*.json`;
- `docs/audit/evidence/session85/OPS_ROWS_S85.json`;
- `docs/audit/evidence/session85/verify_session85.json`;
- S85 preregistration JSON files;
- Session 85 Java classes and registered operations;
- `tools/session85/*` and `formal/session85/*`;
- predating CCDR v7.10 and Synthesis v3.9 source blobs identified in the earlier audit (`6ed06504` and `9ac4bba1`, verify exact blobs before citation).

Required baseline reproduction: verify report numbers from machine-readable exports. Re-run the S85 result operations and compare row sets. Preserve the S85 historical output unchanged. Add correction records in S86 errata.

## 1.4 Session 86 preregistration and repository history

Session 86 preregistration must be a strict ancestor of every S86 result commit. It contains only the prompt, author-decision file, preregistration registers, exact task ledger and dependency DAG—not implementation code or results.

If the S85 bundle is available and verified, restore the S85 history with the required two-parent preregistration merge and fast-forward. If not, report the exact history limitation and use a verified patch fallback. Do not fabricate a merge commit or claim the session80–85 refs are present when they are not.

---

# 2. AUTHOR DECISIONS — AD-58 THROUGH AD-64 (ANSWERED AND LOCKED)

AD-1..AD-57 are carried. AD-41 strict; AD-47 NOT YET; AD-51 NOT YET; AD-52..AD-57 YES/NOT YET as previously locked; S3 remains frozen; HC unchanged. The S85-internal AD-58..61 labels are void. Store the following S86 answers verbatim in `docs/audit/AUTHOR_DECISIONS_S86.json` with status `ANSWERED_LOCKED`. These are the author's supplied answers to the seven questions; do not leave them as defaults awaiting an answer.

| AD | Locked answer | Binding consequences |
|---|---|---|
| AD-58 | **YES — S-FRAME verbatim is primary; S-EIG-M is the comparison reading; neither is adopted.** | Report `n_geom` per reading only. Preserve the remaining S85 readings in the historical comparison table. Do not collapse readings into one preferred result. |
| AD-59 | **YES — NONE.** | No event-grouping rule is adopted. Consecutive one-step folds remain separate steps; do not reclassify them as a single rank-n event. |
| AD-60 | **YES — FSB is studied only as `CONDITIONAL_ON_PRINCIPLE[FSB]`.** | Determine exactly what FSB implies for NPU. FSB is never native and is not adopted. |
| AD-61 | **YES — building transport is native only if it uses vertex parabolics and A1 incidence without chart, frame, basis or other non-native choices.** | A canonical building projection may be native as combinatorial data. A field-fibre transport needs the additional proofs required by Rule 32. Any choice-dependent lift is a reading. |
| AD-62 | **YES — OG⁺ and the explicitly listed label-built bundles are native.** | Native: OG⁺ base, tautological rank-five bundle, its exterior powers, spinor line, and bundles induced from a native label stabiliser, within frozen weight bound. Other twists/weights remain external. |
| AD-63 | **YES — `SM_STRUCT_CONDITIONAL[P*]` is an acceptable decisive terminal result if P* is certified minimal, consistent and its flow is reproducible.** | Do not force native closure. A clean conditional theorem with exact premises and closure certificate is decisive. |
| AD-64 | **NOT YET.** | No adoption. S3 frozen. D_FOLD, H_UNIQUE, P_KN_DEG and ISO_CARRIER remain unadopted. Produce the adoption packet only. P* is stated and tested, not adopted. |

No AD decision adopts a physical compactification mechanism, a family premise, a gauge premise, NPU, FSB, P_KN_DEG, D_FOLD, H_UNIQUE or ISO_CARRIER.

---

# 3. MATHEMATICAL TARGETS AND REQUIRED DEFINITIONS

## 3.1 Frozen native inventory I86

Freeze I86 in PR-I86 before any result. Start with the verified I85 inventory by hash, preserving its native/external tags, then add only the following S86 additions:

| # | Item | Status/rule |
|---|---|---|
| 23 | NPU predicate on stars and complexes | Native predicate defined from native Plücker labels and A1 incidence; not a selector premise. |
| 24 | Spherical buildings associated to the native vertex parabolics, including chambers/flags, residues and relative positions | Native combinatorial construction only if generated from the parabolics and A1 incidence without non-native choices. |
| 25 | OG⁺(5,10) and AD-62 bundles | Native base and only the explicitly authorised bundle classes, with frozen highest-weight bound. |
| 26 | Typed constructor grammar G86 and its depth-≤3 closure | Registered, finite, frozen before enumeration; see §3.2. |
| 27 | End-to-end flow schema | Typed schema only; it must not contain expected SM values. |
| 28 | Lean toolchain/checker | A checker if successfully installed; otherwise checker-ready exports and exact install log. |

**Stream T inventory correction:** do not add full `U_ab`. Native objects are `chi_k`, `U_a`, `omega_a`, `M_ab`, `I_k`, stated `G_k` matching and fold address `(n_k^fold, epsilon_k)`. `U_hat_ab`, `F_k`, `J_k`, rank-n projection and post-fold update are declared readings. No action functional is invented. The native inventory cannot be expanded by renaming a reading.

**Moment-map correction:** the moment-map constructor requires an explicit positive Hermitian form. The forms frozen in S85 were external. Keep moment-map constructions in a separately tagged conditional extension unless a form is independently shown native. The algebraic A3 ↔ NPU theorem does not depend on declaring a compact form native.

## 3.2 Native-construction closure I86^{≤3}

The goal is a genuinely finite, exact, reproducible closure **relative to a frozen typed grammar**, not a claim that every possible mathematical construction has been exhausted.

### Base objects

Use only typed objects from the verified native inventory:

- native pure-spinor labels `p_x` and A1 edges;
- stars and frozen finite complexes U83/U85-CX plus preregistered U86-CX extensions;
- V, S+, S− and Clifford gamma maps;
- native bracket and root/weight data where already derived;
- vertex parabolics P_x and their native stabilisers;
- Plücker/annihilator data;
- native Stream T objects `chi_k`, `U_a`, `omega_a`, `M_ab`, `I_k`, `G_k` matching and fold address;
- OG⁺ and the AD-62 native bundles within the frozen weight bound.

Do **not** add a full `U_ab`. Do not seed arbitrary compact forms, arbitrary metrics, arbitrary subspaces, arbitrary highest weights, arbitrary twists, arbitrary fibre functors, arbitrary quiver stability parameters, event histories or post-fold update laws. External/conditional data must be listed in a separate extension universe and cannot count as native closure.

### Constructors

Each constructor must be a registered operation with a typed signature and finite, frozen parameter range:

- tensor product and direct sum;
- dual and exterior powers (k ≤ 3);
- symmetric powers (k ≤ 3);
- Hom and invariants under a native group;
- stabiliser, normaliser and centraliser;
- kernel, image, intersection and span;
- quotient by a **specified native subspace**;
- incidence and annihilator;
- Tits building projection between specified native residues;
- restriction to a native subgroup;
- index/Euler characteristic of an AD-62 native bundle;
- commutant.

The moment map is not in the unconditional native grammar unless its required positive Hermitian/compact form is native. If used with frozen S85 external forms, it belongs to a separately typed `I86|H` conditional extension and is not counted in `I86^{≤3}`.

### Finiteness and canonicalisation

Before enumeration, freeze:

1. exact finite seed objects and IDs;
2. all allowed constructor signatures;
3. finite parameters and weight bounds;
4. canonical-isomorphism and normal-form rules;
5. a deterministic ordering of terms;
6. a resource budget (maximum term count, maximum residue×term cells, memory/time limits) chosen from the grammar and measured runtime capacity **before evaluating residue outcomes**.

No arbitrary subobject selection is permitted. Kernel/image/intersection/span outputs are only those generated by registered operations on enumerated inputs. No free choice of bases/frames/charts is admitted into native term identity. Canonicalisation must preserve mathematical type and not merge non-isomorphic objects.

If all well-typed terms up to depth 3 exceed the preregistered resource budget, stop with `CLOSURE_INCOMPLETE_WITH_EXACT_BLOCKER`. Do not truncate and call it complete. Report the enumerated prefix separately and give a reproducible continuation cursor/hash.

`I86^{≤3}` is every well-typed term generated by this exact finite grammar up to depth 3, modulo only the preregistered canonical isomorphisms. It is **not** all equivariant constructions of arbitrary form, all possible functors or all mathematics of depth three.

### Residue × term matrix

Every frozen residue/predicate × every enumerated term receives exactly one of:

- `DERIVES` — with a construction and proof/certificate;
- `FAILS[countermodel_id]` — with an exact countermodel and a clear failed implication;
- `NOT_APPLICABLE[type]` — with a type mismatch certificate.

Every term appears exactly once per canonical term ID. Every failed cell has a countermodel ID. The verifier independently re-propagates the matrix. Report grammar count, hash, type census, normalisation counts, residue count, matrix cell count and hash.

A complete matrix can support only `NO_GO_SCOPED[I86^{≤3}]` for that grammar/universe/depth. It cannot prove that no future native construction or deeper term exists.

## 3.3 [SEL] — neighbour-plane uniformity (NPU)

For a vertex x with A1-neighbours y_1,...,y_r, let q(y_i) be the Plücker point/2-plane label attached to neighbour i. Define

`NPU(x) iff q(y_1) = q(y_2) = ... = q(y_r)`.

The exact A3 star criterion inherited from S83 is that the neighbour Plücker points span one decomposable line; in the relevant nonempty-star setting, this is equivalent to NPU. State all conventions and degeneracies.

### Required equivalence theorem

Prove symbolically for every star size r ≥ 1, over the exact base field and assumptions:

1. A3 iff NPU;
2. for each fixed positive Hermitian form H on C^5, NPU iff equality in the moment-map triangle inequality defined from H-orthogonal rank-two projectors;
3. DEG-maximal iff NPU **only if** the exact DEG functional, norm, linearisation and domain are specified and the equivalence is proved independently;
4. all previously reported S83–S85 R1 routes reduce to NPU only on their declared domains and hypotheses.

Do not merge items 2 and 3 into one statement. The moment-map result is conditional on H where H is external. A finite census (84/84, 10 complexes or any finite set) is supplementary evidence, never the all-r proof.

### Selection questions

(a) **Closure:** is NPU derivable in I86^{≤3}? If yes, exhibit the exact term and derivation. If no, produce `NO_GO_SCOPED[I86^{≤3}]` with a countermodel for every term.

(b) **Fold-to-star bridge:** state FSB exactly as `CONDITIONAL_ON_PRINCIPLE[FSB]` under AD-60. Decide FSB ⇒ NPU, NPU ⇒ FSB, equivalence or incomparability, with exact countermodels where implications fail. FSB is never native.

(c) **Building form:** determine whether NPU is equivalent to a building condition (neighbours in a common residue/panel or satisfying a specified Weyl-distance condition). Prove or refute; determine whether that building condition is native under AD-61.

(d) **Complex propagation:** determine whether local NPU implies global NPU on connected complexes. Give exact obstructions on U85-CX and U86-CX. Do not assume connectedness is sufficient.

(e) **Text form:** search the predating CCDR/Synthesis texts for NPU-equivalent wording. Quote exact blobs/offsets if present; otherwise report bounded search absence with terms and hashes.

[SEL] terminal must be exactly one of `DERIVED_OVER[I86]`, `CONDITIONAL_ON_PRINCIPLE[FSB]`, `NO_GO_SCOPED[I86^{≤3}]`, or a `BLOCKED_WITH_EXACT_REASON` terminal where the proof/implementation is incomplete. Do not call NPU a physical selector unless a native selection rule is independently established.

## 3.4 [FAM] — OG⁺ native bundles and the family problem

OG⁺(5,10) is the homogeneous pure-spinor variety `Spin(10)/P5`; its point-set/base geometry is native because the vertices are pure-spinor labels (PR-I85). AD-62 promotes the following bundle classes only:

- the tautological rank-five bundle;
- its explicitly typed exterior powers;
- the spinor line;
- bundles induced from the stabiliser of a native label;
- only within a frozen, explicit highest-weight/twist bound.

All other bundles, twists, weights, additional flag spaces, compact forms and tangential structures are external/conditional unless separately derived. No infinite “every bundle” claim.

### Required census

1. Freeze the complete finite bundle list and highest-weight bound before calculation.
2. Compute the Weyl group action on weights, rho-shifts, lengths and dominant-chamber representatives via registered operations.
3. Compute the full cohomology/kernel data for each bundle and both chiralities, not only a virtual Euler characteristic.
4. Produce representation-valued indices and exact Euler characteristics.
5. Record every occurrence of a value equal to 3, with the bundle, cohomological degree, representation, chirality, kernel dimensions and input provenance.
6. Apply the carrier test: distinguish sites/vertices from families; distinguish real from complex modules and net chirality; prove a common native family object F exists if claimed.
7. Re-run S6.count, S6.completeW and S6.align over I86^{≤3}; keep the three terminals separate.
8. Re-evaluate ISO_CARRIER over the closure with one stable label and exact scope.
9. Recompute commutants using any successfully derived building transport; do not assume transport exists.

**BWB provenance:** computing Weyl action and the BWB weight algorithm is not by itself a proof of the Borel–Weil–Bott theorem. Unless the theorem is independently proved/formally checked, classify the relevant cohomology result as `PROVEN_COMPUTER_ASSISTED_MODULO[BWB]`. A theorem citation is never silently converted into a native derivation.

[FAM] terminal must separately classify S6.count, S6.completeW and S6.align as `DERIVED_OVER[I86]`, `NO_GO_SCOPED[I86^{≤3}]`, `CONDITIONAL`, `BLOCKED_WITH_EXACT_REASON` or other justified vocabulary. The family claim must not be upgraded because an index equals 3. A value 3 is not automatically three generations.

## 3.5 Gauge and fields — Tits-building route

Let P_x be the native parabolic/stabiliser associated to a vertex label. Construct the appropriate spherical building from the native vertex parabolics and A1 incidence, without arbitrary charts/frames/bases under AD-61.

Use distinct notation:

- `R_x`: the explicitly defined building residue associated to P_x;
- `proj_{R_y}(c)`: projection of a chamber c to a residue, where the building theorem guarantees a unique closest chamber under the stated hypotheses;
- `Pi_{yx}`: any well-defined projection operation on the specified residues, if it exists;
- `F_x`: the actual field/matter fibre over vertex x;
- `T_xy: F_x -> F_y`: a proposed lifted fibre transport, which is a separate construction and is not supplied by the combinatorial projection automatically.

### Required stages

1. Construct chambers/flags/residues from P_x and A1 incidence; compute Weyl distance/relative positions for every A1 edge.
2. Define the exact combinatorial projection object. State whether the source is a chamber, simplex, residue or parabolic. Do not write `proj_{P_y}(P_x)` as if it were automatically a uniquely defined fibre map.
3. Prove existence and uniqueness of the projection under the actual building axioms and relative-position hypotheses, or provide an exact counterexample/blocker.
4. Determine whether the projection admits a canonical lift to F_x -> F_y. Derive the fibre representation and the induced map; do not insert it by hand.
5. Prove that each lift is well-defined, invertible, equivariant, independent of choices, compatible with inverse edges and composition/overlap. If any condition fails, stop the connection claim at the exact failed stage.
6. Compute loop composites, generated group, Zariski closure and comparison with g''. Distinguish nonidentity combinatorial loop action from nontrivial fibre holonomy.
7. Derive discrete curvature and conjugacy-invariant classes only after a valid connection exists. Test refinement invariance.
8. Apply Rule 32. A building projection alone is not `X_GAUGE` and is not called a non-abelian gauge field.

X_GAUGE terminal must distinguish: native building geometry; canonical combinatorial projection; fibre-lift existence; valid connection; nontrivial holonomy; comparison with g''. These are not one boolean.

Also investigate:

- SEL_B / N_e via building residues/panels as a test only;
- X_TENSOR and X_TENSOR_SECT algebraic carriers;
- Lorentz factor remains BLOCKED under AD-49 unless an independently authorised native signature is proved;
- Yukawa Clifford pairing and anomaly sums on flow outputs, consistency tests only until the full chain is derived.

## 3.6 D-STRAT final closure

k=5:

- realise the reflections of the Session 85 little Weyl group via native elements of `G0 = (SL5 × SL5)/mu5` acting on the relevant graded component;
- prove group order, reflection action and degrees natively, removing MODULO if fully certified;
- classify nilpotent and mixed orbits with an exact native characteristic-sequence algorithm, or give exact blockers;
- decide j-invariant separation and component groups.

k=4:

- supply an exact left-null/dual certificate proving the candidate lies outside `ad e(g_-1)` for a generic rational e in the open orbit, or reopen/accept the candidate based on exact evidence;
- do not rely on finite-field rank screens alone.

Closures:

- implement a registered closure-order operation for k≤5;
- produce closure relations, component groups, `Sigma_SM` on the frozen closed universe, and realisability on U85-CX/U86-CX;
- retire X.CITED_GR_CLASS only where replaced by native certificates.

The full classification is bounded by the frozen universe. If the native algorithm cannot finish, report exact blockers and preserve MODULO/OPEN labels.

## 3.7 Stream T consolidation (AD-58..AD-59)

Keep all S85 distinctions. Primary reading: S-FRAME verbatim. Comparison reading: S-EIG-M declared. Neither is adopted. Preserve S-EIG-U, S-ISO, S-AV and S-BLOCK as historical comparison columns.

AD-59 is NONE: do not group consecutive one-step folds into a single higher-rank event. Report `n_geom` only per reading and only where the reading defines it. Preserve:

- `n_enc`: encoding-boundary dimension count;
- `n_geom`: geometric rank of a single collapse event, where defined;
- `n_large`: number of large extents crossing a declared threshold;
- `n_retrig`: repeated one-step re-trigger count;
- `N_events`: number of distinct physical events, non-native unless derived;
- `n_peaks`: observable residue peaks, not an event count.

Stream T remains `N_PRESCRIBED_ONLY` unless a genuinely native trigger and update mechanism is derived. The ten tasks in Block F consolidate/correct S85; they do not authorise a new physical mechanism or modify HC.

## 3.8 PMT-86 and SST-86

### Frozen candidate premise universe

Before Block B–F outcomes, freeze the exact finite candidate atom pool in PR-PMT86. Start with the S85 R85 list:

`A1, CLIFFOLD, D_FOLD, EXT_SEDS3, H_UNIQUE, INT_FLUX_SELECT, INT_T2FLUX, ISO_CARRIER, N_DIST, SCALAR_U1_FLUX, SEL_B, X23a, X_GAUGE, X_TENSOR, X_TENSOR_SECT`.

Explicit additional candidates to include and separately classify:

`NPU, FSB, MULT_F_3, P_KN_DEG, MAX_INSTABILITY`.

If source-ledger reconciliation identifies a missing named S85 atom, add it before the preregistration commit with an exact source/provenance entry. No ellipsis and no post-result insertion. Freeze definitions, logical dependencies and whether each candidate is a premise, a predicate, a derived theorem or an external principle. Do not treat NPU as a premise merely because it is the statement under investigation.

### Chain entailment and minimality

Freeze S1–S11 exactly, splitting S6 into `S6.count`, `S6.completeW`, `S6.align`. Include the gauge, Yukawa and doublet sectors and all structural residues. The candidate pool must be sufficient to run exhaustive subset checks within the resource budget; if not, report incomplete rather than claim minimality.

For every candidate set P:

- test entailment of the entire structural chain from I86 plus P;
- enumerate all subsets or use an exact exhaustive minimal-model algorithm with a verifiable certificate;
- give every minimal set and minimal cardinality;
- for every premise p in P*, give a model satisfying P*\{p} and violating the required conclusion/step that p supports;
- give countermodels for every proper subset with the failing chain step;
- provide a model satisfying all native axioms and all premises in P* (consistency certificate);
- report inclusion minimality and, if relevant, minimum-cardinality minimality separately.

P* is minimal only relative to the frozen U_PM86 candidate universe. State this limitation in the theorem.

### End-to-end typed flow

The flow consumes I86's verified native base objects/operations plus P* as typed premise nodes. It must not receive expected SM values, comparator rows or hidden hand-coded assumptions.

Compute, as typed outputs:

- g'' structure constants and algebra structure;
- hypercharge generator and its spectrum on W;
- chirality assignment and both chiralities' accounting;
- sector content and multiplicities (derive the number/types; do not hardcode six sectors);
- family structure, distinguishing count from carrier/multiplicity;
- Yukawa selection pattern/Clifford or quiver relations;
- doublet/triplet sector;
- anomaly sums.

Freeze and hash all outputs before the separate SM comparator. The comparator may state whether the outputs match the expected SM table; no target value flows back into the typed construction.

### SST-86 statement

The theorem file states exactly one of the four terminal labels from §0.1. Include P* in text-ready wording, classification/provenance of every premise, closure certificate, end-to-end output hashes, comparator verdicts, Stream T Part I, all conditional dependencies, non-claims, and adoption status. AD-64 remains NOT YET and no premise is adopted.

---

# 4. TASK PLAN — EXACTLY 170 TASKS

| Block | Tasks | Count | Focus |
|---|---:|---:|---|
| A | T5681–T5695 | 15 | Preflight, provenance/merge, errata F1–F10, locked ADs, preregistration |
| B | T5696–T5720 | 25 | [SEL] endgame: NPU |
| C | T5721–T5745 | 25 | [FAM] endgame: OG⁺ native bundles and closure |
| D | T5746–T5770 | 25 | Gauge and fields: building projection, fibre lift, X_GAUGE, SEL_B, X_TENSOR |
| E | T5771–T5785 | 15 | D-STRAT final closure |
| F | T5786–T5795 | 10 | Stream T consolidation |
| G | T5796–T5835 | 40 | Native closure, PMT-86, end-to-end flow, SST-86, gate v21, Lean |
| H | T5836–T5850 | 15 | Verification, reproducibility and delivery |
| **Total** | **T5681–T5850** | **170** | |

★ tasks are critical and must end in a terminal verdict, never `PARTIALLY_PROVEN`.

## Block A — preflight, provenance, errata, author decisions and preregistration (T5681–T5695)

**T5681 — ★ Branch and input snapshot.** Record actual HEAD, parents, tree, cleanliness, runtime versions, task pointer, operation count, graph counts, available refs/bundles and exact input file hashes. Machine-readable output. Re-fetch live state; do not trust prompt-preparation values without verification.

**T5682 — ★ Session 85 bundle and object verification.** Locate the actual `session85.bundle` in the workspace/attachments. Run `git bundle verify` and `git bundle list-heads`. Resolve claimed S85-FINAL `2989e8b7`, S85-VERIFY `faac2c09`, S85-RESULTS `31a4cfe3`, S85-PREREG `f30257f2` and session80–84 prerequisites. Check each parent link/object. If unavailable, record the exact missing artifact/object; never fabricate verification.

**T5683 — ★ Merge/restoration and repository hygiene.** If the bundle is verified, compare public d6707584 with S85 tip 2989e8b7 by path/blob/mode and create the required two-parent preregistration merge. Restore `docs/audit/SST85_TRANSITION_AND_RESIDUE_THEOREM.md`, `.gitattributes`, file modes and `.gitignore` lines only from verified sources; remove tracked `pax_global_header`. If source objects are unavailable, record `S85_HISTORY_NOT_RESTORABLE_WITH_AVAILABLE_OBJECTS`, restore only independently verified material, and deliver an honest patch/fallback. Do not claim a verified bundle/merge otherwise.

**T5684 — Session 85 source audit.** Hash S85 report, handoff, theorem note if available, stream docs, errata, JSON exports, operation rows, Java classes, tools and formal sources. Identify missing files/blobs explicitly.

**T5685 — ★ Baseline reproduction and determinism.** Re-run the available S85 operations and tests consumed by S86. Re-export all S85 operation row sets and compare byte-for-byte with `OPS_ROWS_S85.json`. Reproduce row 15562 from source and preserve the original S85 report unmodified. Any reproduction gap is explicit.

**T5686 — ★ Erratum F1: NPU/moment map/A3.** Quote actual source and summary row 15562 for both forms. Withdraw the incorrect S85 narrative claim that equality differs from A3. State exactly what the two 84/84 rows establish, what they do not establish, and include the all-r proof obligation. Record the witness e1∧e2/e1∧e3 correctly as non-A3 and non-equality (rank 3). Keep the S85 record immutable.

**T5687 — Erratum F2: Stream T frame.** Relabel `TT_DERIVED[S-FRAME]` as `TT_CONDITIONAL[frame]`, since the frame is unspecified in the source. Overall Stream T remains `N_PRESCRIBED_ONLY`.

**T5688 — Erratum F3/F10: X_GAUGE scope and ISO_CARRIER labels.** Relabel S85 X_GAUGE as `NO_GO_SCOPED[U85-CX × TR85]`; preserve the assignment-dependent evidence. Give ISO_CARRIER one stable label. Reclassify the old closure blockage as an implementation gap where appropriate. Retire raw G_min k=7.

**T5689 — Errata F4/F5/F8.** Mark cited-theorem-dependent k=5 Weyl group result `PROVEN_COMPUTER_ASSISTED_MODULO[Springer–Vinberg]` pending native normaliser. Supply the k=4 exact dual certificate or reopen the candidate. Recompute evidence/scope/relabel counts; inventory renames are not evidence changes or relabels.

**T5690 — ★ AD-58..AD-64 decision file.** Store the seven answers from §2 verbatim and locked in `AUTHOR_DECISIONS_S86.json`. Carry AD-41 strict, AD-47 NOT YET, AD-51 NOT YET, AD-52..57 and S3 frozen. Do not leave defaults pending.

**T5691 — ★ Freeze PR-I86.** Freeze I86 from verified I85 plus §3.1 additions. Correct Stream T native inventory: no full U_ab; no undeclared compact form; identify exactly which OG⁺ bundles AD-62 promotes. Include provenance tags and hashes.

**T5692 — ★ Freeze PR-CL86.** Freeze typed constructor grammar G86, exact seed IDs, parameter/weight bounds, depth 3, canonicalisation rules, finite resource budget, term ordering, cell budget, and the residue predicates to test. The grammar must exclude arbitrary subspace/weight insertion. The budget and stopping behavior are committed before enumeration.

**T5693 — ★ Freeze PR-SEL86, PR-FAM86, PR-GAU86 and PR-DS86.** Freeze NPU theorem routes and exact FSB statement; native bundle list and highest-weight bound; building/residue definitions and Weyl-distance conventions; fibre-lift tests; D-STRAT algorithms and finite universes.

**T5694 — ★ Freeze PR-PMT86 and PR-GATE-21.** Freeze exact candidate atom pool U_PM86, S1–S11 definitions (S6 split), native base axioms, flow schema/output types, comparator specification/isolation, PMT certificate protocol, v21 schema and terminal labels. No ellipses or post-result candidate pruning.

**T5695 — ★ S86 preregistration commit.** Commit prompt, locked AD file, all PR files, 170-task ledger and DAG. Commit contains no implementation code/results and is a strict ancestor of every S86 result. If history limitation prevents the intended parent structure, document the exact fallback without misrepresenting ancestry.

## Block B — [SEL] endgame: neighbour-plane uniformity (T5696–T5720)

**T5696 — ★ NPU all-r equivalence theorem.** Prove symbolically for every star size r≥1: A3 iff NPU; for each fixed positive Hermitian H, NPU iff equality in the moment-map triangle bound; prove or refute DEG-maximal iff NPU separately using the exact frozen DEG functional. State field, rank, positivity, boundary and normalisation assumptions. Produce exact symbolic proof plus U83/U85-CX census certificates. Do not infer a physical selector from predicate equivalence.

**T5697 — ★ Reduction of prior selection routes to NPU.** Prove precisely which S83–S85 routes reduce to NPU: LINE, TRI on cliques, single-patch Čech, MIN_SPAN, Peirce-2, tripotent class, KN-DEG and moment map. Preserve each route's domain and extra hypotheses; distinguish R1 equivalence from independent derivation.

**T5698 — ★ NPU over native closure.** Test NPU against every term/cell in I86^{≤3} from T5797–T5798. Return `DERIVED_OVER[I86]` with exact term/proof or `NO_GO_SCOPED[I86^{≤3}]` with a countermodel for every term; if closure incomplete, report exact blocker and do not claim terminal no-go.

**T5699 — ★ Fold-to-star bridge (FSB).** State FSB exactly as `CONDITIONAL_ON_PRINCIPLE[FSB]` under AD-60. Decide FSB⇒NPU, NPU⇒FSB, equivalence or incomparability, with countermodels where required. FSB is never native or adopted.

**T5700 — ★ Building form of NPU.** Decide whether NPU is equivalent to a building condition such as all neighbours lying in a common residue/panel or satisfying a fixed Weyl-distance condition. Prove/refute with exact hypotheses. Decide whether the condition is native under AD-61.

**T5701 — ★ NPU propagation on complexes.** Determine whether local NPU implies global NPU on connected complexes. Give exact obstruction classes and countermodels on U85-CX and U86-CX. Do not assume connectedness suffices.

**T5702 — ★ Predating-text form of NPU.** Search CCDR v7.10 and Synthesis v3.9 for exact NPU-equivalent statements. Quote exact source blobs/offsets or provide a bounded absence certificate with search terms and hashes.

**T5703 — ★ [SEL] terminal.** Give exactly one justified terminal label: `DERIVED_OVER[I86]`, `CONDITIONAL_ON_PRINCIPLE[FSB]`, `NO_GO_SCOPED[I86^{≤3}]`, or exact blocker. Include text-ready NPU statement and make clear whether it is only a predicate equivalence or an actual native selector.

**T5704 — U86-CX extension.** Add only preregistered finite complexes for NPU propagation/building tests. Freeze the generated extension and hash it before evaluation; do not add countermodels after seeing results without a new preregistration.

**T5705 — NPU and moment-map strata.** Compute stabiliser dimensions on NPU and non-NPU stars; separate exact theorem from finite census and external-H conditional rows.

**T5706 — NPU and Stream T fold address.** Test the conditional link under S-FRAME and AD-60. No native fold-to-star dictionary is introduced.

**T5707 — NPU under refinement and event ordering.** Test refinement/order invariance on frozen complexes and give exact counterexamples when it fails.

**T5708 — NPU and derived incidence.** Reconcile with S85 scheme/Tor separation; state whether any implication is only within U85-CX.

**T5709 — NPU and deformation complex.** Compare H¹ and obstruction data on NPU/non-NPU stars; do not use rigidity as an unproved selector.

**T5710 — Minimal non-NPU countermodel catalogue.** Produce minimal exact countermodels for each failed local/global/building/FSB implication; these feed PMT independence certificates.

**T5711 — Text-ready NPU and FSB statements.** Draft theorem/premise wording and provenance without adopting either.

**T5712 — Register Block B operations.** Register `npu-86`, `npu-routes-86`, `fsb-86`, `npu-building-86`, `npu-propagation-86`, `sel-terminal-86`; typed, MathTool-visible, graph-reachable.

**T5713 — Independent Python cross-check of Block B.** Independently verify finite tables/countermodels; do not reproduce Java algorithms as a second production engine.

**T5714 — Typed-graph update for Block B.** Add nodes/edges/statuses with zero dangling edges/violations; preserve Stream T firewall.

**T5715 — Falsification watch for Block B.** Detect hardcoded NPU/A3, FSB treated native, degree normalization hidden as input, external H promoted, and finite census upgraded to universal theorem.

**T5716 — Narrative/evidence check for Block B.** Enforce Rule 24 and exact summary-row references.

**T5717 — Statistics and comparator-isolation audit for Block B.** Ensure no SM comparator is used in selection calculations and all counts have source rows.

**T5718 — Literature provenance for Block B.** Record Tits/building, Abramenko–Brown, Kirwan and Ness references as literature labels; any theorem used in proof receives Rule 29 classification.

**T5719 — Decision packet for [SEL].** Summarise NPU, FSB, building form, propagation, closure status and exact remaining premise, if any. AD-64 remains NOT YET.

**T5720 — ★ Block B summary.** Verdicts first, then theorem statements/certificates, finite census, limits and registered operation references.

## Block C — [FAM] endgame: native OG⁺ bundles and family closure (T5721–T5745)

**T5721 — ★ OG⁺ nativeness and bundle list.** Verify OG⁺ base as the orbit carrying native pure-spinor labels. Reconcile PR-I85: base already native; prior arbitrary twists external. Enumerate exactly the AD-62 native bundles within the preregistered weight bound.

**T5722 — ★ Native Weyl/BWB computation.** Implement Weyl action on weights, rho-shifts, lengths and dominant representatives with registered operations. Compute cohomology data for every frozen bundle and both chiralities. If BWB is used without an independent proof/formal check, mark results `PROVEN_COMPUTER_ASSISTED_MODULO[BWB]`; do not claim that computing Weyl data alone proves BWB.

**T5723 — ★ Index census with both chiral kernels.** Compute representation-valued indices, Euler characteristics, full cohomological degrees and both chiral kernels for every native bundle. Report exact values and multiplicities.

**T5724 — ★ Rule-21 carrier tests.** For every index/kernel dimension equal to 3: distinguish sites from families; real from complex modules; left/right chirality and net chirality; virtual index from actual kernel; native inputs from external twists. Require a common native family object before claiming three families.

**T5725 — ★ Family object over native closure.** Search the frozen I86^{≤3} terms for a multiplicity space/common family object F. Report dimension/canonical alignment and whether every copy is carried natively. Distinguish existence from an arbitrary tensor factorisation.

**T5726 — ★ ISO_CARRIER over native closure.** Evaluate ISO_CARRIER once with one stable definition/label over the frozen closure. Produce countermodels/derivation and exact scope; do not infer family number from vertex sites.

**T5727 — ★ Commutants with building transport.** Recompute commutants only if Block D has a valid fibre transport. If it has only combinatorial projection, keep the transport-dependent commutant task conditional/blocked.

**T5728 — ★ [FAM] terminal.** Give separate S6.count, S6.completeW and S6.align verdicts. Decide `DERIVED_OVER[I86]`, `NO_GO_SCOPED[I86^{≤3}]`, `CONDITIONAL` or exact blocker; no forced three-family conclusion.

**T5729 — Dirac/twisted Dirac on OG⁺.** Compute native AD-62 twists only; regress against S85 values. Preserve MODULO[BWB]/index-theorem dependencies.

**T5730 — Label-built partial flag varieties.** Enumerate only partial flags generated by native parabolic/stabiliser data under the frozen bound; treat other flag spaces as external.

**T5731 — Fixed-point cross-check.** Implement an Atiyah–Bott-type localisation check where applicable. If the localisation theorem is cited rather than proved, mark MODULO[Atiyah–Bott]. Compare with direct computation without conflating the two proofs.

**T5732 — Net-chirality accounting.** For every candidate representation, compute both chiral kernels and net chirality; reject real/paired sectors with zero net chirality as a derivation of a chiral family.

**T5733 — Spin(10)-equivariant K-classes.** Compute K-classes and relations for native OG⁺ bundles; distinguish topological K-theory axioms/inputs and external twists.

**T5734 — PR-NUM-6 census.** Freeze/check the exact finite integer list and carrier semantics. Record any value equal to 3, its type and whether it counts families, sites, components, dimensions or indices.

**T5735 — S6.count terminal.** Give exact terminal verdict for family multiplicity/count.

**T5736 — S6.completeW terminal.** Give exact terminal verdict for the complete family representation W.

**T5737 — S6.align terminal.** Give exact terminal verdict for alignment of multiplicity spaces; do not infer it from a site carrier.

**T5738 — Register Block C operations.** Register `og-native-86`, `bwb-native-86`, `index-census-86`, `carrier-test-86`, `family-closure-86`, `fam-terminal-86` with typed signatures and positive/negative tests.

**T5739 — Independent Python cross-check of Block C.** Check Weyl dimensions, weight orbits, selected BWB samples, indices and chirality tables independently.

**T5740 — Typed-graph update for Block C.** Add nodes/edges and explicit native/external/MODULO dependencies; zero graph violations.

**T5741 — Falsification watch for Block C.** Detect index-as-family, sites-as-families, virtual dimension counted as kernel, real representation mistaken for net chirality, unlisted twist labelled native and arbitrary weight insertion.

**T5742 — Narrative/evidence check for Block C.** Enforce Rule 24, Rule 29 and exact source rows.

**T5743 — Statistics/comparator-isolation audit for Block C.** Ensure no SM output is used to select bundles or multiplicity; count all frozen candidates including zeros.

**T5744 — Literature provenance for Block C.** Record Borel–Weil–Bott, Atiyah–Bott, Atiyah–Segal and Lichnerowicz references; apply MODULO labels whenever used as proof steps.

**T5745 — ★ Block C summary and [FAM] packet.** Verdicts first; native bundle census, full cohomology, every 3-valued result and carrier test; S6 split; exact limitations.

## Block D — Gauge and fields: building projection, fibre lift and field terminals (T5746–T5770)

**T5746 — ★ Building of label parabolics.** Construct chambers/flags/residues from native P_x and A1 incidence. Compute Weyl distance/relative positions for every A1 edge on U85-CX and U86-CX. Record exact building type, parabolic types, residues and hypotheses.

**T5747 — ★ Tits projection and fibre-lift separation.** First define the canonical combinatorial projection of a chamber/simplex to a specified residue and prove its hypotheses. Then separately ask whether it induces a canonical `T_xy:F_x→F_y`. Prove existence, uniqueness, invertibility, Spin(10)-equivariance, choice-independence and compatibility, or identify the exact failed condition. A combinatorial projection is not itself a connection.

**T5748 — ★ Loop composites and holonomy.** Compute combinatorial loop projections separately from any valid fibre-map composites. Only calculate the generated fibre holonomy group/Zariski closure if a valid fibre transport exists. Compare with g'' without assuming the result.

**T5749 — ★ Discrete curvature.** Derive curvature and conjugacy-invariant classes only for a proven connection. Test refinement behavior and exact loop identities. If no connection exists, report the precise stage that fails.

**T5750 — ★ X_GAUGE terminal.** Give separate verdicts for native building geometry, canonical residue projection, fibre lift, invertible connection, nontrivial holonomy and comparison with g''. `X_GAUGE` is derived only if all required gauge-connection conditions are met. Otherwise return scoped no-go, conditional or blocker.

**T5751 — ★ SEL_B / N_e via building residues.** Test whether panel/residue structure supplies a native N_e field and doublet–triplet splitting. Require a construction and representation proof; a visual/combinatorial panel analogy is not a field derivation.

**T5752 — ★ X_TENSOR / X_TENSOR_SECT terminal.** Derive the algebraic tensor-carrier part over I86^{≤3}. Keep Lorentz factor BLOCKED under AD-49 unless independent evidence establishes a native signature; no silent import.

**T5753 — TR85 regression.** Reproduce assignment-dependent S85 holonomy and apply Rule 25 scoping. Ensure the old no-go is not broadened beyond U85-CX × TR85.

**T5754 — Gauge covariance tests.** Check equivariance, inverse edges, functoriality/composition and choice-independence of the combinatorial building projection and any fibre lift separately.

**T5755 — Building transport and NPU.** Determine whether NPU constrains building residues/projections or trivialises any transport. Prove/refute; do not assume a relationship.

**T5756 — Yukawa with building transport.** Test Clifford pairing and any derived field transport. Preserve the distinction between algebraic Yukawa selection and full dynamical coupling.

**T5757 — Doublet–triplet via panels.** Test panel/residue candidates for N_e and doublet/triplet sectors. No expected dimensions or charges hardcoded.

**T5758 — Anomaly sums on flow outputs.** Compute anomaly sums from typed output representations once they exist; otherwise mark upstream dependency. Consistency check only, not a selector.

**T5759 — Chern–Weil.** Only compute if a valid discrete connection and curvature exist; otherwise give exact dependency blocker. Any invoked theorem carries Rule 29.

**T5760 — Bordism status.** Preserve AD-49 and external tangential-structure classifications. Do not manufacture a native Spin/Spin-Z4 bordism input.

**T5761 — Package-core recomputation.** Recompute minimal residual package core from updated verified graph. Distinguish changes in evidence, scope and labels.

**T5762 — Register Block D operations.** Register `building-86`, `tits-projection-86`, `fibre-lift-86`, `holonomy-building-86`, `curvature-86`, `gauge-terminal-86`, `selb-building-86`, `tensor-terminal-86`.

**T5763 — Independent Python cross-check of Block D.** Independently verify finite Weyl-distance tables, projection outputs, inverse/composition tests and loop matrices where available.

**T5764 — Typed-graph update for Block D.** Record distinct nodes for building geometry, projection, fibre lift, connection, curvature, holonomy and gauge terminal.

**T5765 — Falsification watch for Block D.** Detect chart/basis choice hidden in transport; combinatorial projection called fibre map; singular/noninvertible lift called connection; nonidentity combinatorial loop called gauge holonomy; gauge field asserted before Rule 32 passes.

**T5766 — Narrative/evidence check for Block D.** Enforce Rule 24 and cite exact summary rows.

**T5767 — Statistics/comparator-isolation audit for Block D.** Prevent target gauge group/charges from entering building construction; record all relative-position and loop counts.

**T5768 — Literature provenance for Block D.** Record Tits, Abramenko–Brown, Lusztig and Kobayashi–Nomizu sources. Apply Rule 29 to any theorem step.

**T5769 — Decision packet for gauge.** Summarise building, projection, fibre lift, connection, holonomy, X_GAUGE, SEL_B and X_TENSOR, including exact stage of any failure.

**T5770 — ★ Block D summary.** Verdicts first, followed by proof certificates, fibre-lift status, loop results and exact limitations.

## Block E — D-STRAT final closure (T5771–T5785)

**T5771 — ★ k=5 native normaliser.** Realise the reflections of the S85 k=5 little Weyl group by explicit native elements of `G0=(SL5×SL5)/mu5` acting on the relevant graded component. Prove the action, group order and degrees from exact matrices. Remove MODULO only when the native certificate is complete.

**T5772 — ★ k=4 dual certificate.** Produce an exact left-null vector certifying `h ∉ ad e(g_-1)` for a generic rational e in the open orbit, or reopen/accept the candidate using an exact certificate. No modular-only rejection.

**T5773 — ★ k=5 nilpotent orbits.** Implement a native characteristic-sequence algorithm and classify the frozen nilpotent universe, or return an exact, reproducible blocker/resource boundary.

**T5774 — ★ k=5 mixed orbits and j-invariant separation.** Compute mixed orbits and determine whether the j-invariant separates the declared classes. Give exact counterexamples or proof.

**T5775 — ★ Closure-order operation.** Build a registered exact closure-order operation for k≤5 and generate closure relations over the frozen universe. Do not claim full classification if orbit enumeration is incomplete.

**T5776 — Component groups.** Compute component groups for the classified nilpotent/mixed strata; state completeness boundary.

**T5777 — Sigma_SM on closed universe.** Compute Sigma_SM on the exact closed universe and do not extrapolate beyond it.

**T5778 — Realisability on U85-CX/U86-CX.** Test realisability and report exact coverage and countermodels.

**T5779 — X.CITED_GR_CLASS retirement.** Retire the cited class only where native closure/normaliser certificates replace it; otherwise retain MODULO.

**T5780 — Register Block E operations.** Register `theta-normaliser-86`, `theta-dual-cert-86`, `theta-nilp-86`, `theta-mixed-86`, `orbit-closure-86`.

**T5781 — Independent Python cross-check of Block E.** Verify exact dual-vector identities, selected normaliser relations, group orders, orbit counts and closure rows.

**T5782 — Typed-graph update for Block E.** Record native vs MODULO dependencies and zero violations.

**T5783 — Falsification and comparator isolation for Block E.** Detect modular-only proof upgraded to exact, unclassified orbit, missing dual certificate or SM-table-driven orbit selection.

**T5784 — Literature provenance for Block E.** Record Vinberg, de Graaf, Springer and Shephard–Todd. Apply Rule 29 to theorem-dependent steps.

**T5785 — ★ Block E summary.** Verdicts, exact classification boundary, normaliser/dual certificates and remaining blockers.

## Block F — Stream T consolidation (T5786–T5795)

**T5786 — ★ TT-2 correction and table consolidation.** Apply F2; relabel frame-dependent `TT_DERIVED[S-FRAME]` as `TT_CONDITIONAL[frame]`. Re-emit all per-reading TT rows and preserve the S85 historical data.

**T5787 — ★ n_geom per AD-58 readings.** Report n_geom under S-FRAME primary and S-EIG-M comparison, with the other S85 readings shown as historical comparisons. Apply AD-59 NONE: no grouping. Preserve all six distinct n/event quantities.

**T5788 — ★ Stream T Part I final statement.** Produce text-ready statement listing native objects, each reading, what fixes n in each, what is prescribed/declared/underdetermined, and all non-claims. HC unchanged; no new physical mechanism.

**T5789 — TT-1 native local trigger in the closure.** Test for a native vertex→region map using the corrected I86 inventory and closure grammar. Do not use U_ab, U_hat_ab, F_k or J_k as native. If no map exists, report exact blocker.

**T5790 — TT-5 on U86-CX.** Run only if a valid vertex→region map exists; otherwise `BLOCKED_WITH_EXACT_REASON` with the missing map named.

**T5791 — FSB consistency with Block B.** Reconcile FSB conditional implications with NPU conclusions; no fold dictionary or premise adoption.

**T5792 — HC firewall audit.** Verify no change to HC, no transition dependency into the structural algebraic graph and no interpretation that changes one-at-a-time premise.

**T5793 — Register Block F operations and independent check.** Register `stream-t-consolidate-86`; independent Python verifies finite reading and transition tables.

**T5794 — Typed-graph update for Block F.** Preserve the Stream T firewalled node and its `N_PRESCRIBED_ONLY` status unless new native evidence legitimately changes it.

**T5795 — Block F summary.** Include per-reading multiplicity and event quantities, HC audit and precise non-claims.

## Block G — decisive integration: closure, PMT-86, end-to-end flow, SST-86, gate v21 and Lean (T5796–T5835)

**T5796 — ★ Constructor grammar G86.** Implement §3.2 typed constructors as registered operations with signature checking, finite parameters, exact arithmetic, source provenance and canonical-isomorphism normalisation. No arbitrary subspace/weight generation.

**T5797 — ★ Closure enumerator I86^{≤3}.** Enumerate every well-typed term of depth ≤3 in frozen G86. Report count, hash, type census, normalisation/deduplication counts, resource usage and cursor. If resource cap reached, report incomplete; never truncate and claim complete.

**T5798 — ★ Residue×term matrix.** For every frozen residue and every canonical term, emit exactly one `DERIVES`, `FAILS[countermodel_id]` or `NOT_APPLICABLE[type]`. Every FAILS cell has an exact countermodel. Independent verifier re-propagates the matrix and verifies coverage/hash.

**T5799 — ★ Candidate premise sets and chain entailment.** From frozen U_PM86 only, enumerate candidate sets and test entailment of the complete S1–S11 structural chain, S6 split, gauge, Yukawa and doublet sectors. Include native base axioms and all dependency semantics. Do not prune the pool post hoc.

**T5800 — ★ Premise minimality, independence and consistency.** Exhaustively certify all minimal P* sets relative to U_PM86. For every proper subset give failing step/countermodel; for each p give a leave-one-out independence model; give a consistency model satisfying native axioms and all of P*. Report inclusion-minimal and minimum-cardinality sets separately.

**T5801 — ★ End-to-end typed flow from I86 plus P*.** Implement registered flow from native base objects/operations plus P* premise nodes. No hardcoding or comparator access. Compute all outputs specified in §3.8; derive sector count/types rather than assuming six.

**T5802 — ★ Output hashing and separate SM comparator.** Freeze and commit all flow output tables/hashes before comparator starts. Run comparator separately; it is read-only and cannot write to construction nodes. Report per-output match/mismatch and no feedback.

**T5803 — ★ SST-86 terminal theorem.** State exactly one of the four terminal labels. Include P* or native derivation or exact mathematical obstruction/incomplete blocker; closure certificate; flow outputs/hashes; comparator verdicts; Stream T Part I; AD-64 NOT YET; HC unchanged; all non-claims.

**T5804 — ★ SST-86 certificate pack.** Machine-readable entailment/necessity, minimality, leave-one-out independence, consistency, closure matrix/hash, flow provenance and comparator isolation. Independent re-check.

**T5805 — ★ Gate v21 and STRUCT86.** One status per cell, including terminal row and P* columns. Propagate exact dependency states. Zero dangling edges/violations.

**T5806 — Flow output: g'' structure constants.** Generate exact structure constants from registered operations and premise inputs; no target group hardcoding.

**T5807 — Flow output: hypercharge generator and spectrum.** Derive candidate generator and exact spectrum on W from flow; compare only after output hash.

**T5808 — Flow output: chirality assignment.** Compute both chirality sectors and net chirality; do not impose a projection.

**T5809 — Flow output: sector content/multiplicities.** Derive the number/type of sectors and multiplicities; do not hardcode six sector types.

**T5810 — Flow output: Yukawa selection rules.** Compute Clifford/quiver relations and distinguish allowed structural couplings from physical coupling values.

**T5811 — Flow output: doublet/triplet sector.** Derive decomposition from typed fields; no hardcoded doublet/triplet projector.

**T5812 — Flow output: anomaly sums.** Calculate anomalies from the derived representation/charge outputs; do not use anomaly cancellation as a hidden construction input.

**T5813 — R86 ledger and three-column counting.** Compare R85/R86 using evidence, scope and relabel columns. Count actual new evidence only; no inventory rename double-counting.

**T5814 — Derivation chain S1–S11.** Each step cites its registered operation, typed premises, proof certificate and tests. Conditional dependencies explicit.

**T5815 — D-AX, D-AX-1F, D1 and D1-1F recomputation.** Recompute using the final verified terminals; do not promote from a package summary.

**T5816 — Gate v20 regression.** Reproduce S85 gate v20 and explain every delta in v21.

**T5817 — Structural SM terminal matrix.** Report each structural residue, its status, premise dependency, closure result and supporting certificate.

**T5818 — Text-ready P* wording.** State each premise precisely, including scope, quantifiers, external/native provenance and whether it is a principle or theorem. Nothing is adopted.

**T5819 — Robustness under AD-58 readings.** Recompute conditional outputs under S-FRAME primary and S-EIG-M comparison; retain other readings as history. Do not combine them or group events.

**T5820 — P1 CDT correspondence.** Only through proved maps. If no map is established, BLOCKED with exact source/target obstruction.

**T5821 — P8 CST correspondence.** Same rule; no analogy promoted to map.

**T5822 — P9 CFS correspondence.** Same rule; no analogy promoted to map.

**T5823 — Cross-branch common-core audit.** Compare P1/P7/P8/P9 only on proved common objects/maps; report non-correspondence explicitly.

**T5824 — Physical-gate firewall.** Keep 0/54 unless real physical tests are run and certified. Structural/algebraic results do not close observational/physical gates automatically.

**T5825 — Adoption packet.** Under AD-64 NOT YET, prepare but do not adopt D_FOLD, H_UNIQUE, P_KN_DEG or ISO_CARRIER; S3 frozen.

**T5826 — Lean installation attempt.** Attempt the authorised Lean 4/mathlib install via the available cos-install manual-app workflow where supported. Record exact command, environment, network/toolchain outcome and logs. Do not repeat the S85 inaccurate claim that installation is impossible without testing. If unavailable, report exact blocker and retain checker-ready certificates.

**T5827 — Formal certificate: NPU theorem.** Export a meaningful all-r theorem proof or checker-ready proof obligations for A3 iff NPU. If the implementation only verifies finite cases, label it finite computer-assisted, not formal theorem proof. Moment-map implication is separate and conditional on H.

**T5828 — Formal certificate: moment-map triangle theorem.** Check exact fixed-H projector identity and equality condition where formalised. Explicitly state the Hermitian form parameter; do not claim the external form is native.

**T5829 — Formal certificates: native bracket and Peirce identities.** Check exported Jacobi/Peirce certificates with substantive hypotheses and conclusions, not tautological wrappers.

**T5830 — Formal certificate: PMT entailment/minimality.** Formalise/check finite subset enumeration and certificate checker. Do not present a Boolean table as a proof unless the formal statement checks the table's semantics.

**T5831 — Formalisation status.** List theorem statement, Lean source, imported library theorem dependencies, checked/un-checked status, and MODULO provenance. Zero false `PROVEN_FORMALLY_CHECKED` claims.

**T5832 — Global narrative/evidence check.** Enforce Rule 24 across report, SST-86 and stream documents; compare all summary rows and all narrative claims.

**T5833 — Exports and independent re-propagation.** Export task/operation rows; independently verify hashes, typed matrices, closure cells, PMT certificates, flow outputs and dependency graph.

**T5834 — Non-claims.** Explicitly list what was not derived: physical compactification mechanism, multidimensional event multiplicity, spacetime dynamics, Lorentz factor unless proved, masses/couplings/values, 0/54 gates unless truly changed, adoption and branch correspondences without maps.

**T5835 — Final structural report and next tasks.** Produce report, exact next pointer T5851 and prioritized blockers based on evidence, not narrative optimism.

## Block H — verification, reproducibility and delivery (T5836–T5850)

**T5836 — Clean compile.** Offline Maven clean compile; report exit code, JDK/Maven versions, duration, warnings and exact command.

**T5837 — Focused Maven tests.** Run Session 86 plus Session 70–85 critical tests and the coverage manifest in one invocation matching `reproduce86.sh`. Report every test class/count separately, failures/errors/skips and elapsed time.

**T5838 — Independent finite checks.** `check_independent86.py` covers Blocks B–G, closure matrix, Weyl/BWB samples, building/projection/fibre data, PMT and output hashes. Python is a verifier, not a replacement engine.

**T5839 — ★ Session 86 verifier.** `verify_session86.py --bundle` checks ancestry/hygiene, preregistration ordering (PR-CL86 before closure, PR-PMT86 before flow, output hashes before comparator), exactly 170 tasks, no ★ partial, one status per cell, Rule 24, Rule 25 scoping, Rule 26 full closure, Rule 27 minimality, Rule 28 isolation, Rule 29 theorem provenance, Rule 30 native inventory, Rule 31 bundle boundary, Rule 32 building/fibre separation, Rule 33 candidate freeze, Rule 34 no leakage, HC firewall and AD-58..64 compliance. If there is no verified bundle, verifier must report that honestly and validate the fallback path separately.

**T5840 — Mutation tests.** Mutations include: narrative contradicts row; choice-dependent no-go reported unscoped; closure term dropped; residue×term cell missing; arbitrary subspace inserted; nonminimal P* called minimal; inconsistency model; comparator writes into flow node; NPU hardcoded; FSB labelled native; OG+ arbitrary twist called native; index/sites counted as families; combinatorial projection called fibre connection; noninvertible lift called transport; cited theorem lacking MODULO; U_ab promoted native; HC altered; ★ task PARTIAL.

**T5841 — Type and graph validation.** Zero violations/dangling edges or exact list and terminal impact.

**T5842 — No-hardcode/source audit.** Generate production file list from operation registry. Check target outputs, NPU, family count, gauge group and sector list are not hardcoded.

**T5843 — Full Maven suite.** Run if resource limits allow. If not, `NOT_RUN_RESOURCE_LIMIT` with exact limit and command; never imply it passed.

**T5844 — CI status.** Report `CI_NOT_RUN` if Co-Scientist cannot launch CI. Do not imply a local Maven run is CI.

**T5845 — Telemetry.** Operations, graph counts, status counts, tests and runtimes with source for every delta; compare S85 and S86 honestly.

**T5846 — Reproduction script.** `tools/session86/reproduce86.sh` from clean checkout with deterministic inputs; verify it reproduces the report's claimed focused checks.

**T5847 — Evidence manifest and hashes.** Include exact source/output hashes, PR files, certificates, test logs and bundle/patch status.

**T5848 — Bundle and history delivery.** Deliver `session86.bundle` with refs session80–86 only if the bundle actually verifies and carries the required ancestry. Otherwise deliver exact patch/archive fallback and state the history limitation. No squashed snapshot as a substitute for a claimed verified bundle.

**T5849 — Handoff.** First line claims `HISTORY: session86.bundle VERIFIED (refs session80..86)` only if independently verified. Otherwise first line states exact fallback/obstruction. Include SST-86 terminal, P*, HC unchanged, AD-64 NOT YET, S3 frozen and next pointer T5851.

**T5850 — ★ Independent final audit.** Exactly 170 tasks T5681–T5850, each once; every ★ terminal; statuses match evidence; SST-86 terminal matches certificates; no HC change; ADs correct; source hashes match actual HEAD/tree; bundle/fallback claims verified.

---

# 5. REQUIRED DEPENDENCY ORDER

1. Block A first. Branch/object preflight, S85 baseline reproduction, errata, locked decisions and all preregistration registers precede every dependent result.
2. PR-I86, PR-CL86, PR-SEL86, PR-FAM86, PR-GAU86, PR-DS86, PR-PMT86 and PR-GATE-21 are frozen before evaluation.
3. T5796 and T5797 (grammar and closure enumeration) are implemented early after PR-CL86. T5698, T5725, T5726 and all native-closure consumers depend on the complete closure/matrix, not on a partial prefix.
4. Blocks B–F may run in parallel after Block A and after any shared closure prerequisite is available. Internal orders:
   - T5696 before T5697 and T5698;
   - T5746 → T5747 → T5748–T5750;
   - T5727 depends on a valid T5747 fibre lift, not merely building projection;
   - T5699 depends on the T5786–T5788 Stream T consolidation;
   - T5725/T5726 depend on T5797–T5798.
5. Block G proceeds only after terminals from B–F and complete closure:
   - T5798 matrix;
   - T5799 candidate sets/entailment;
   - T5800 minimality/independence/consistency;
   - T5801 end-to-end flow;
   - T5802 hash and comparator;
   - T5803 SST-86 statement;
   - T5804 certificates;
   - T5805 gate v21.
6. Lean certificates T5826–T5831 follow the exported source statements/certificates and cannot be used to retrofit the construction results.
7. Block H last.
8. If a prerequisite is unavailable, dependants receive `BLOCKED_WITH_EXACT_REASON`, `UNDERDETERMINED` or `SM_STRUCT_INCOMPLETE_WITH_EXACT_BLOCKER`; do not fabricate downstream results.

---

# 6. IMPLEMENTATION REQUIREMENTS

## 6.1 Registered operations

| Area | Required registered operations |
|---|---|
| Block B | `npu-86`, `npu-routes-86`, `fsb-86`, `npu-building-86`, `npu-propagation-86`, `sel-terminal-86` |
| Block C | `og-native-86`, `bwb-native-86`, `index-census-86`, `carrier-test-86`, `family-closure-86`, `fam-terminal-86` |
| Block D | `building-86`, `tits-projection-86`, `fibre-lift-86`, `holonomy-building-86`, `curvature-86`, `gauge-terminal-86`, `selb-building-86`, `tensor-terminal-86` |
| Block E | `theta-normaliser-86`, `theta-dual-cert-86`, `theta-nilp-86`, `theta-mixed-86`, `orbit-closure-86` |
| Stream T | `stream-t-consolidate-86` |
| Integration | `grammar-86`, `closure-86`, `residue-matrix-86`, `pmt-entail-86`, `pmt-minimal-86`, `sm-flow-86`, `sm-comparator-86`, `sst86-certificate-86`, `gate-v21`, `struct86-matrix`, `formal-export-86`, `export-session86` |

Every operation must:

- be registered and MathTool-visible;
- have typed inputs/outputs and be reachable from the typed graph;
- use exact rationals/number fields where appropriate;
- record conventions, reading IDs, external/native provenance and normalisation;
- emit reproducible certificates and source row IDs;
- have positive and negative tests;
- avoid hardcoded SM or target outputs;
- fail closed on missing prerequisites or resource limits.

## 6.2 Required certificates

- **Closure:** frozen grammar, typed term list, canonicalisation rules, count/hash/type census, residue×term complete matrix, countermodel IDs for every FAILS cell.
- **PMT:** candidate universe hash; all minimal sets; all proper-subset failures and countermodels; leave-one-out independence witnesses; consistency model; chain-step map.
- **Flow:** typed provenance from I86/P* to every output, exact output tables/hashes, no comparator dependency.
- **Comparator:** separate read-only operation, target table version/hash, per-field match/mismatch; no writes to flow nodes.
- **NPU:** symbolic all-r proof, finite census, rank/decomposability equivalence, moment-map H-conditional proof, separately defined DEG proof.
- **Building:** building type, parabolics/residues, Weyl distances, projection source/target, uniqueness hypotheses, projection matrices/objects.
- **Fibre transport:** fibre definitions, induced maps, proof of invertibility/equivariance/choice-independence/inverse/composition, loop composites and generated algebra if available.
- **BWB:** weights, rho-shifts, Weyl words/lengths, dominant representatives, cohomological degree, both chiral kernels; MODULO[BWB] if theorem is invoked.
- **D-STRAT:** explicit normaliser elements, reflection matrices, exact group relations, dual vectors, orbit representatives and closure relations.
- **Lean:** source theorem, imported theorem dependencies, checker output and exact status; no formal claim when merely checker-ready.

## 6.3 Source discipline and non-claims

Predating text quotes require exact blobs/offsets. Reading choices live in preregistration files and remain data; no post-result choice of form/weight/linearisation. Do not call external inputs native. Do not turn mathematical consistency with the SM into derivation of the SM.

The physical compactification mechanism, simultaneous event multiplicity, spacetime dynamics, Lorentz structure, spin-statistics, masses, couplings and empirical N-gates remain outside scope unless independently derived/tested with new native evidence. HC remains unchanged regardless of Stream T outcome.

---

# 7. OUTPUT FILES

Produce at least:

- `SESSION86_REPORT_T5681_PLUS.md`
- `SESSION86_HANDOFF.md`
- `docs/prompts/SESSION86_PROMPT_T5681-T5850.md`
- `docs/audit/AUTHOR_DECISIONS_S86.json`
- `docs/audit/SST86_STRUCTURAL_SM_TERMINAL_THEOREM.md`
- `docs/audit/ERRATA_S85_IN_S86.md`
- `docs/audit/SELECTION_NPU_S86.md`
- `docs/audit/FAMILY_OGPLUS_S86.md`
- `docs/audit/GAUGE_BUILDING_S86.md`
- `docs/audit/DSTRAT_FINAL_S86.md`
- `docs/audit/STREAM_T_PART_I_S86.md`
- `docs/audit/NATIVE_CLOSURE_I86.md`
- `docs/audit/PMT86_PREMISE_MINIMAL_THEOREM.md`
- `docs/audit/SM_FLOW_OUTPUTS_S86.md`
- `docs/audit/FORMAL_CERTIFICATES_S86.md`
- `docs/audit/TASK5681_PLUS_PREREGISTRATION_LEDGER.json`
- `docs/audit/TASK5681_PLUS_CLOSURE_MATRIX.json`
- `docs/audit/TASK5681_PLUS_PMT86.json`
- `docs/audit/TASK5681_PLUS_FLOW_OUTPUTS.json`
- `docs/audit/TASK5681_PLUS_RESIDUES.json`
- `docs/audit/TASK5681_PLUS_TYPED_GRAPH.json`
- `docs/audit/TASK5681_PLUS_STRUCT86_MATRIX.json`
- `docs/audit/TASK5681_PLUS_VERIFICATION_SUMMARY.json`
- `formal/session86/`
- `tools/session86/check_independent86.py`
- `tools/session86/verify_session86.py`
- `tools/session86/reproduce86.sh`
- `session86.bundle` only if actually generated and verified; otherwise an explicit patch/archive fallback

## 7.1 Required report tables

1. Input state, actual HEAD/tree, ancestry, bundle availability and hygiene.
2. S85 baseline reproduction and errata F1–F10.
3. AD-58..AD-64, one row each, locked answer and compliance.
4. I86 inventory and PR hashes, including native/external separation and no-U_ab audit.
5. G86 grammar, finite parameters, term budget and canonicalisation.
6. NPU all-r theorem, moment-map H-conditional theorem, DEG theorem or exact blocker.
7. NPU over I86^{≤3}; FSB; building form; propagation; predating-text form; [SEL] terminal.
8. OG⁺ base/bundle provenance, finite native bundle census and BWB/MODULO status.
9. Index/cohomology census with both kernels, all values equal to 3 and carrier tests.
10. Family object, ISO_CARRIER, S6.count / completeW / align terminals.
11. Building relative positions, combinatorial projection, fibre lift and its proof obligations.
12. Holonomy, curvature and X_GAUGE/SEL_B/X_TENSOR terminals.
13. D-STRAT normaliser, dual certificate, orbit/closure scope.
14. Stream T Part I and all per-reading n/event quantities.
15. Closure enumerator count/hash/type census and residue×term matrix.
16. Candidate premise universe and entailment results.
17. P*: exhaustive minimality, independence, consistency and text-ready premise definitions.
18. End-to-end typed flow outputs and pre-comparator hashes.
19. Separate SM comparator verdicts.
20. SST-86 statement and exactly one terminal label.
21. R86 evidence/scope/relabel ledger and derivation chain.
22. Gate v21 and STRUCT86.
23. P1/P7/P8/P9 deltas only through proved maps.
24. Lean/toolchain/formalisation status and theorem dependencies.
25. All 170 task verdicts and exact evidence references.
26. Verification telemetry, reproduction and bundle/fallback status.
27. Limitations, non-claims and next pointer T5851.

## 7.2 Handoff first line

If the verified bundle is delivered, first line:

`HISTORY: session86.bundle VERIFIED (refs session80..86). The author must fast-forward ccdr-derivation-audit to the session86 ref. Do not upload a squashed snapshot.`

Use this exact line only if `git bundle verify`, list-heads, ancestry and independent re-open all succeed.

Otherwise first line must state the exact fallback, for example:

`HISTORY: session86.bundle NOT VERIFIED — exact blocker: [missing/unavailable ref/object]; verified patch/archive fallback delivered.`

The handoff must state SST-86 terminal, P* if any, HC unchanged, AD-64 NOT YET, S3 frozen and next pointer T5851.

---

# 8. TERMINAL ACCEPTANCE CRITERIA

Session 86 is complete only if all applicable criteria are met and every exception is explicitly recorded:

1. Exactly 170 tasks T5681–T5850, each once, one verdict each; no ★ task is PARTIALLY_PROVEN.
2. Input history is genuinely verified/restored, or exact missing-history obstruction and verified fallback are given.
3. All preregistrations precede dependent results: PR-CL86 before closure, PR-PMT86 before entailment/flow, flow hashes before comparator.
4. Errata F1–F10 are issued; Rule 24 passes globally.
5. AD-58..AD-64 are answered/locked exactly as §2; no premise adoption; HC unchanged.
6. [SEL]: all-r NPU theorem is proved or exactly blocked; moment-map theorem is correctly H-conditional; DEG theorem separately proved/refuted; NPU tested against complete bounded closure if available; FSB/building/propagation/text status decided.
7. [FAM]: OG⁺ native boundary is correctly described; finite AD-62 bundle census complete within declared bound; BWB theorem dependency correctly labelled; both chiral kernels and carrier tests reported; S6 terminals separate.
8. Gauge: building geometry and projection are distinguished from fibre transport; choice-independence and lift conditions proved or exactly failed; X_GAUGE/SEL_B/X_TENSOR terminal labels justified.
9. D-STRAT: native normaliser/dual certificates or exact MODULO/blocker labels; k=5 orbits and closures classified only to declared scope.
10. Stream T: `n_geom` by AD-58 reading, no AD-59 grouping, U_ab excluded from native inventory, HC unchanged.
11. I86^{≤3}: grammar finite and frozen, complete count/hash/census/matrix, or exact resource blocker without false closure claim.
12. PMT: exact candidate universe frozen; all minimal P* sets; exhaustive minimality; independence and consistency certificates; relative-to-pool scope stated.
13. End-to-end flow runs from I86 plus P* without hardcoding; outputs hashed before separate comparator.
14. SST-86 has exactly one of the four terminal labels, matching the evidence.
15. STRUCT86 and typed graph have one status per cell and independent re-propagation; zero violations or exact list.
16. Lean is genuinely attempted; formal theorem claims only for checked proofs. Checker-ready/unavailable is reported honestly.
17. Maven, independent Python, verifier, mutations, full suite and CI status are reported separately.
18. Bundle or exact fallback delivered; handoff claims match actual verification.
19. Non-claims are explicit; no structural result automatically closes physical N-gates.
20. All output files in §7 exist and their hashes are listed.

---

# 9. FINAL RESPONSE FORMAT

The final response begins with the verified history/bundle outcome, then reports:

1. SST-86 terminal label and P* (text-ready), native derivation, obstruction or exact incomplete blocker.
2. Closure grammar/count/hash/type census and residue×term matrix summary; state whether complete.
3. [SEL]: all-r NPU theorem, moment-map/DEG scope, FSB result, building form and terminal.
4. [FAM]: OG⁺ native boundary, bundle census, BWB/MODULO status, values equal to 3 and carrier tests, S6 split.
5. Gauge: building projections, fibre lift, connection/holonomy, X_GAUGE/SEL_B/X_TENSOR terminals.
6. End-to-end typed flow outputs, hashes and comparator verdicts.
7. D-STRAT final status.
8. Stream T Part I per reading; HC unchanged and AD-59 NONE.
9. Formalisation status, including Lean install/check outcome.
10. Errata and AD compliance.
11. Verification numbers and exact test scope.
12. Commit chain, bundle/fallback outcome, hygiene and next pointer T5851.
13. AD-65 onward questions only if a genuinely new author decision is required; no re-asking AD-58..AD-64.

Do not claim success from task count or tests alone. Do not call conditional structure a native SM derivation. Do not describe bounded closure as universal. Do not describe a combinatorial building projection as a gauge connection. Do not infer a physical compactification event rank from S-FRAME or a declared reading. State exact evidence and limitations.

**END OF REVISED SESSION 86 PROMPT — T5681–T5850 (170 TASKS).**
