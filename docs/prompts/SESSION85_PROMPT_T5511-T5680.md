# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW

# SESSION 85 — 170-TASK DECISIVE STRUCTURAL PROGRAMME: DIMENSIONAL-TRANSITION THEOREM AND RESIDUE CLOSURE (SST-85) — TRIGGER, COLLAPSE SUBSPACE AND MULTIPLICITY n; MULTI-VERTEX COMPLEXES; TANNAKIAN, QUIVER, K-THEORY, BUNDLE AND D-STRAT CLOSURE

**Allocation:** T5511–T5680, exactly 170 tasks.\
**Mode:** structural/algebraic, implementation-first, theorem-or-exact-blocker.\
**Date:** 18 December 2026.\
**Repository:** `https://github.com/rakovpublic/algebraphysicsflows`\
**Branch:** `ccdr-derivation-audit`\
**Task pointer:** T5511.\
**Decision state:** AD-52..AD-57 are answered and LOCKED as recorded in §2. All six are scope, method or governance decisions; none adopts a new physical or algebraic premise.\
**Primary scope:** P7, plus the new typed node `CCDR_DIMENSIONAL_TRANSITION` (shared by P1 and P7). P1/P8/P9 integration only through proved maps.\
**P2–P6:** frozen except for a demonstrated shared regression.

---

## 0. MISSION AND NON-NEGOTIABLE RULES

Session 84 delivered SST-84 (R84 = [SEL] 8 + [FAM] 1 + 14 Λ_gen atoms). It genuinely derived X22 and X23b from the A1 clause, built the native Chevalley bracket, and closed D-STRAT k = 3. It also gave scoped negative results for every selection route (incidence, GIT, deformation, Jordan) and every exceptional family route (θ-frame, E8, carrier search).

The external audit ([`Session84_audit.md`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FSession84_audit.md "co-scientist-outputs/CCDR Standard Model derivation audit/Session84_audit.md")) found three labels weaker than stated:

- **R1.** The X_GAUGE no-go is a single-chart coboundary, flat by construction.
- **R2.** D0_EQ_M, F_ALIGN and SPINZ4 are derived only for so(10)-isotypic carriers S⁺ ⊗ F, whose multiplicity space in S84 is the vertex space.
- **R3.** P_KN_DEG is R1 to A3: maximal instability is the equality case of the triangle inequality for the moment map.

The audit also found that **every S84 universe consists of single-vertex stars**, so gluing, holonomy, refinement and ordering were never tested.

The author has raised a more fundamental question. **The one-dimension-at-a-time rule is a prescription, not a derived mechanism.** Given a local state in dimension k, what determines the number n of dimensions lost in the next transition, the subspace E_coll that collapses, and the trigger? n must be an output, not an input: neither n = 1 nor n = 2 may be assumed.

Session 85 is the **decisive transition-and-residue session**. It has two terminal parts.

**(I) CCDR_DIMENSIONAL_TRANSITION_THEOREM — status.** From the predating CCDR texts only, decide six components, each per declared reading:

- **TT-1 trigger:** the criterion for a k-dimensional state;
- **TT-2 selector:** the collapse subspace E_coll;
- **TT-3 rank:** n = dim E_coll, its uniqueness and degeneracy, and genericity;
- **TT-4 successor:** the fibrewise quotient `T_xV/E_coll(x)` and, only when the distribution/foliation hypotheses hold, a geometric successor `V/𝓕` of dimension `k_st−n_geom`, with its surviving structure;
- **TT-5 gluing:** a composition theorem for transitions across neighbouring local patches;
- **TT-6 fold-plane link:** a proved link between E_coll and the Session-83 fold-plane geometry, or an exact obstruction to one.

Here `n` in the overall transition label refers to `n_geom` only when a collapse distribution is actually defined. The source-stated one-direction encoding (`n_enc=1`) is recorded separately and is not treated as a derived physical event rank. The overall label is exactly one of:

| Label                       | Meaning                                                                           |
| --------------------------- | --------------------------------------------------------------------------------- |
| `N_DERIVED`                 | `n_geom` is fixed by predating content and invariant over all predating-compatible readings |
| `N_READING_DEPENDENT`       | declared readings give different `n_geom` outcomes; the reading table identifies each |
| `N_PRESCRIBED_ONLY`         | the text prescribes a `k→k−1`/one-direction step, but no physical mechanism derives its event rank |
| `BLOCKED_WITH_EXACT_REASON` | the components cannot be decided, for a named reason                              |

**(II) Residue closure R85.** Run the mathematics programme below:

- **Moment maps, derived incidence and multi-vertex complexes** for [SEL].
- **Highest-weight theory, Tannakian reconstruction, quivers, equivariant K-theory and filtration spectral sequences** for [FAM], ISO_CARRIER and completeW / align.
- **Principal bundles, Chern–Weil and bordism** for X_GAUGE and consistency.
- **The k = 4 / k = 5 closure** for D-STRAT.
- **Proof-assistant certificates** for verification.

Then state R85 against R84 with **three-column counting**: evidence change, scope change, relabel.

Either outcome is terminal. A derived n, a precise reading table or a certified obstruction are all decisive. **Do not optimise for a positive result, and do not optimise for n = 1 or n = 2.**

### 0.1 Hard-core invariants — do not alter

The CCDR hard core of the P7 formal branch is the local, asynchronous, one-dimension-at-a-time reduction rule with local saturation χ_D^sat → 1 triggering one local reduction step. Session 85 does **not** alter it (AD-54).

**Status of HC.** HC is a **formal premise** of the P7 branch. It is not a theorem about the physical compactification mechanism. Earlier audits showed that simultaneous orthogonal collapse can agree algebraically with a sequence of single-direction projections in tested cases; this equivalence is not evidence that the physical event has geometric multiplicity one, nor that a simultaneous physical event occurs.

**Stream T.** Block B investigates the transition question in a **separate typed node** `CCDR_DIMENSIONAL_TRANSITION`. It may classify the physical interpretation of the predating prescriptions, but may not change the P7 formal premise:

- Its results never feed back into HC.
- An outcome `n_geom ≠ 1`, or a reading-dependent rank, is reported as a tension for the author's decision. It is never acted on in S85.
- Spatial locality and asynchrony are separate from `n_geom`, `n_retrig` and `n_large`. Keep them distinct.

### 0.2 Implementation architecture

**Algebra → concrete builder / registered operations → MathTool → typed flow.**

- Extend `CCDRFinitePathAlgebra`, the registered `CCDRFinitePathSession*Operations`, the extension register, the scenario matrix and the typed graph. No new standalone engine.
- The following are registered operations or verified exports:
  - Stream T exact models (boxes, ellipsoids, finite complexes);
  - exact symmetric-matrix eigenvalue multiplicity (characteristic polynomial, gcd with the derivative, Sturm sequences), with the input matrix and its provenance recorded;
  - source-native occupancy data (`U_a`, `ω_a`, `M_ab`) kept distinct from any declared covariant completion (`Û_ab`);
  - Gröbner and derived-intersection (Tor) computations;
  - character and branching computations;
  - quiver and Tannakian computations;
  - K-theory index computations;
  - orbit algorithms.
- A proof assistant (AD-55) only **checks certificates exported by registered operations**. It is never a second production engine.
- Use Maven; manual `javac` is not a verification route. Python independently verifies finite exact tables; it never replaces Java.
- Production builders must not hardcode SM matrices, charges, multiplicities, gauge generators, the integer 3, the six Σ_SM types, A3, a fold dictionary, a family symmetry, a preferred n, or expected output tables.

### 0.3 Status vocabulary — exact use

**Task verdicts:**

- `PROVEN_AND_IMPLEMENTED`
- `PROVEN_COMPUTER_ASSISTED`
- `PROVEN_FORMALLY_CHECKED`: new; the certificate is checked by the proof assistant, with the statement and assumptions explicit.
- `PARTIALLY_PROVEN`
- `CONDITIONAL`
- `NUMERICAL`
- `FALSIFIED`
- `NO_GO_SCOPED[U]`
- `UNDERDETERMINED`
- `BLOCKED_WITH_EXACT_REASON`
- `OPEN`

**Residue labels:**

- `DERIVED_OVER[I85]`
- `DERIVED_OVER[I85 | C]`: new; derived for a named class C, such as ISO_CARRIER.
- `CONDITIONAL_ON_PRINCIPLE[P]`
- `NO_GO_SCOPED[U]`
- `INDEPENDENT[U]`, with `FLAG_LEVEL` where applicable
- `ENTAILMENT_NECESSARY[U]`

**Stream T labels**, one per component and per reading:

- `TT_DERIVED[reading]`
- `TT_READING_DEPENDENT`
- `TT_PRESCRIBED_ONLY`
- `TT_UNDERDETERMINED`
- `TT_BLOCKED`

**General rules:**

- A no-go is always scoped to a named universe.
- **A bounded negative search is never a universal no-go.**
- **No starred task may end `PARTIALLY_PROVEN`.**

### 0.4 Anti-laundering rules

Rules 1–17 are carried from S83/S84 (rule 17 is the compactification-mechanism firewall). Rules 18–28 are applied in S85; rules 24–28 make AD-52–AD-56 operational.

18. **Transition-reading rule.** Every formalisation choice in Stream T is a declared reading, registered in PR-T85 before evaluation. This covers:
    - the convention for k;
    - the selector reading;
    - the multiplicity reading;
    - the L_c normalisation;
    - entropy conservation;
    - any update rule after a fold;
    - any flow F_k.

    A Stream T result is `TT_DERIVED` only if it is invariant over all predating-compatible readings, or the reading is fixed verbatim by predating text.
19. **Fold-dictionary firewall** (AD-41 restated). A map from a physical collapse subspace E_coll ⊂ T_xV_k to an algebraic plane Π (the S83 fold-pair theorem) is never invented. Equal dimension (dim E_coll = dim Π = 2) is not a map. Absent a proved canonical equivariant map, the link is a named conditional premise or an exact blocker.
20. **Single-chart vacuity.** Transport, holonomy or cocycle results computed inside one chart, where transporters are exponentials of differences in an abelian group, are coboundaries by construction. They cannot support a no-go (compare rule 11). Gauge claims need at least two charts with non-trivial overlaps and a stated transition-function construction.
21. **Reconstruction rule.** Tannakian, quiver, K-theory and spectral-sequence outputs reconstruct only the structure fed in. A multiplicity object of dimension 3 counts only if all of the following hold:
    - the input category and fibre functor (or quiver, bundle or filtration) were frozen beforehand and are native;
    - rule 4 applies: sites ≠ families, and a representation multiplicity ≠ a family count;
    - for an index, the full kernels of both chiralities are computed.
22. **Connection rule.** A connection is not a gauge field until all of the following are established on a multi-chart universe:
    - its principal bundle and structure group, derived from native stabilisers;
    - its transformation law;
    - its curvature.
23. **Formalisation rule.** A proof-assistant encoding of an assumed statement does not prove the assumption. Each formal certificate states its exact statement, hypotheses and scope. The verdict "fully formalised" is distinguished from "independently checked computational certificate".
24. **Predating-object boundary (AD-52).** The source-native Stream T inventory consists only of objects explicitly present in the predating texts: `χ_k`, `U_a`, `ω_a`, `M_ab`, `I_k`, the stated `G_k` matching, and fold address `(n_k, ε_k)`, with exact source quotes and blob offsets. The source does **not** define a full occupancy tensor `U_ab`; any `Û_ab`, spectral selector built from it, rank-n projection, local flow `F_k`, Jacobian `J_k`, transition dynamics or post-fold update is a declared reading. It may be studied, but cannot be labelled a derivation from the predating text.
25. **Dimension-notation rule (AD-53).** Use `k_st` for spacetime dimension and `d = k_st − 1` for spatial dimension in the primary convention. Report the alternative spatial-k reading wherever it changes a formula. Use `κ_strat` for the D-STRAT grading/stratum index in new prose; when retaining source/task labels `k = 3,4,5`, mark them as algebraic indices, not spacetime dimensions. The source fold address `(n_k, ε_k)` uses `n_k` for a direction/co-vector, not a scalar count; in new prose call it `n_k^fold` (or bold `n⃗_k`) and reserve `n_geom` for the event-rank integer.
26. **Geometric-quotient rule.** A fibrewise vector-space quotient `T_xV/E_coll(x)` is not automatically a quotient manifold. A global/local regular successor `V/𝓕` requires a well-defined constant-rank distribution, integrability (or an explicitly justified alternative quotient construction), a regular leaf space with stated separation/holonomy conditions, and a non-degenerate induced quotient or horizontal metric. If these fail, report only the fibrewise quotient or an exact obstruction.
27. **Multiplicity-accounting rule.** Keep separate: `n_enc` (codimension of the holographic encoding boundary), `n_geom = rank(E_coll)` (dimensions collapsed in one geometric event), `n_large` (large spatial extents lost/compactified in that event), `n_retrig` (number of successive trigger steps in a cascade), `N_events` (number of transition events), and `n_peaks` (observable residue-species peaks). No equality between these quantities is assumed.
28. **Frozen-external-input rule (AD-56).** A declared fibre functor, quiver dimension vector/stability parameter, K-theory bundle/twist/space, compact or Hermitian form, or bordism tangential structure must be frozen in preregistration before calculation. Frozen does not mean native. Results depending on external declared inputs remain conditional on those inputs and cannot be promoted to `DERIVED_OVER[I85]` without a separate native derivation of the input.

### 0.5 Do not repeat

- Radius-1 G_min enumeration.
- Curie, τ as general transport, T-COLL.
- T² flux M = 3; the external sedenion S₃ (frozen).
- Spin–Z4 as a family-count derivation.
- E7 sl₃ = families (absorbed, S84).
- E8 (3,27) as chiral (net 0, S84).
- The one-at-a-time projector as a proof of A3.
- Kempf–Ness DEG maximum as a selector (R1, audit R3).
- Peirce-2 equivalence (R1, S84).
- Single-vertex-star holonomy (audit R1).
- so(10)-isotypic F_ALIGN (done; now scoped as ISO_CARRIER).
- The S84 carrier list CAR-1..9 (re-use by hash only).

---

## 1. INPUT STATE, REPOSITORY PREFLIGHT AND PROVENANCE

### 1.1 Repository preflight

At execution, re-fetch the branch head and record:

- HEAD, parents, tree and cleanliness;
- Java and Maven versions;
- operation and graph counts and the task pointer;
- the S84 report and handoff blobs;
- whether `session84.bundle` resolves.

**Observed at prompt preparation:**

- Public HEAD `9e1fbcfb0384391e11f9baaf5357ffc3367489f3` ("upd"), single parent `65cb2c51`, tree `23f3034d…`. This is the **ninth** squashed upload.
- Compared with the S84 tip, 88 paths differ:
  - 85 mode-only;
  - `.gitattributes` deleted;
  - `pax_global_header` added;
  - `.gitignore` −3 lines.
- There is no content loss: the SST83 and SST84 documents and the T5511 brief are present.

**Session 84 bundle claims to verify:**

| Ref / commit            | Hash                                                                        |
| ----------------------- | --------------------------------------------------------------------------- |
| `session84` / S84-FINAL | `1bb59ababb7896f9e135d3e23f7847e622d4259c`                                  |
| S84-VERIFY              | `e57abb0eed50190f27895950fbbfb9825549c65c`                                  |
| S84-RESULTS             | `42c6a6e9d1aab4300d2414096579d2af4c01b30b`                                  |
| S84-PREREG              | `76853866de45fafcc7080f30f8a2368e819e7319` (parents `b7a4d694`, `65cb2c51`) |
| `session83`             | `b7a4d694e2704f23bf23e19aeead707e464742a0`                                  |
| `session80`–`session82` | as before                                                                   |

S85-PREREG is a two-parent merge of `9e1fbcf` and `1bb59aba`, made only if both resolve. It restores `.gitattributes`, the executable modes and the `.gitignore` lines, and removes `pax_global_header`.

### 1.2 Session 84 baseline to carry forward (reproduced by the external audit at `1bb59aba`)

**Verification:**

- compile exit 0, 20 s;
- focused Maven (Session70–84 critical tests + coverage) 111/0/0/0, BUILD SUCCESS, 564 s;
- `check_independent84` 10/10;
- `verify_session84 --bundle` 22/22, mutations 19/19.

**Top level:**

- SM NOT_DERIVED; 0/54 N-gates; AD-51 NOT YET; S₃ frozen.
- 4372 operations.
- Gate v19: 1636 nodes, 3756 edges, 97 EXT, 0 violations; 68 sufficient antichain members, entailment 68/68 for both classes.
- Package core {SEL_B, X_GAUGE, X_TENSOR}; minimal residual size 4.

**Selection.**

- Poset: LINE ⇔ A3 ⇔ (CLIQUE ∧ TRI) ⇔ ČECH on single patches; TRI, ČECH and CLIQUE strictly weaker.
- KN DEG rates 6/5, 7/10, 8/15, 9/20, … with the maximum only at k = 1; RAW maximum at k = 4 and 6.
- 8 extremal principles: 3 equal A3 (R1), 1 is inside A3, 4 are non-A3.
- Rigidity selects 4 A3 and 6 non-A3 models.
- Alt₅ Jordan pair; Peirce (1, 6, 3); event → tripotent BLOCKED.
- No predating functional on stars.
- [SEL] `NO_GO_SCOPED[U83]`.

**Family.**

- θ-frame absorbed; A3 ⇒ sl₁.
- g₁(k = 3) = 3 × 10, with no complete W.
- E8 ⊃ A2 × E6: 86/81/81, net chirality 0.
- Carriers 0/9; census entries 0–6 equal 3, with 0 carriers.
- S6.count `NO_GO_SCOPED[U84-CAR]`; completeW and align CONDITIONAL on [FAM].

**Fields.**

- U_fer = S⁺ ⊗ C^V.
- N_e = 5, P_p-irreducible.
- Γ(y_i, y_j) = 0 ⇔ A1 (741/741); Hom(S⁺⊗S⁺, C) = 0.
- Transport flat in one chart (vacuous, audit R1).
- X_TENSOR and X_TENSOR_SECT BLOCKED (Lorentz factor, AD-49).

**D-STRAT.**

- Native bracket with Jacobi checked exhaustively for D5/E6/E7/E8.
- k = 3 complete (25 / 17); k = 4: 63/64 certified, 1 ambiguous (dims 12/18).
- k = 5: g₀ 48, g_i 50, Cartan dimension 2 NUMERICAL, little Weyl group BLOCKED.
- Closures and component groups OPEN.

**Open items carried:**

- T5366 / T5367 refinement and ordering;
- T5440 mixed complexes;
- T5482 raw G_min k = 7;
- T5485 / 5487 / 5488 P1 / P8 / P9;
- the T5511 brief (`COMPACTIFICATION_TRANSITION_RESEARCH_BRIEF_T5511.md`).

### 1.3 Audit findings binding on Session 85

| ID | Finding                                                                                                                  | Required action                                                                                      |
| -- | ------------------------------------------------------------------------------------------------------------------------ | ---------------------------------------------------------------------------------------------------- |
| H1 | Ninth squash (no content loss)                                                                                           | Merge, restore, hygiene (T5513)                                                                      |
| R1 | X_GAUGE no-go is a single-chart coboundary (`g_xy = exp(ω_y − ω_x)` in abelian Λ²L_p); "ambiguity dim 9"                 | Erratum: X_GAUGE → `BLOCKED_WITH_EXACT_REASON` (no multi-chart universe); rule 20; Block E on U85-CX |
| R2 | D0_EQ_M, F_ALIGN and SPINZ4 hold for any so(10)-isotypic carrier S⁺ ⊗ F; F = C^V counts sites                            | Erratum: `DERIVED_OVER[I85 \| ISO_CARRIER]`; register ISO_CARRIER as a Λ_gen atom (T5517, T5588)     |
| R3 | P_KN_DEG: DEG is the symmetric configuration linearisation; maximal instability ⇔ equality in ‖Σμ(u_i)‖ ≤ Σ‖μ(u_i)‖ ⇔ A3 | Erratum: R1 + `CONDITIONAL_ON_PRINCIPLE`; prove as a moment-map theorem (T5562)                      |
| R4 | S84 counting mixes relabels with results (only X22 and X23b are new derivations)                                         | Three-column counting in R85 (T5642)                                                                 |
| R5 | Every universe is single-vertex stars                                                                                    | Build U85-CX (T5561) before C, E and B-gluing                                                        |
| R6 | k = 4: 1 ambiguous; k = 5 little Weyl group blocked                                                                      | Block F                                                                                              |
| R7 | `reproduce84.sh` differs from the quoted focused set; no-hardcode audit list is static                                   | Fix in Block H                                                                                       |
| T  | Compactification question (author / GPT): derive trigger, selector and n; predating-text facts C1–C8 (§3.2)              | Block B                                                                                              |

### 1.4 Required input files

Fetch the actual versions:

- `SESSION84_REPORT_T5341_PLUS.md`, `SESSION84_HANDOFF.md`, `SST84_RESIDUE_REDUCTION_THEOREM.md`;
- `docs/audit/{STREAM_A_SELECTION, STREAM_B_FAMILY, STREAM_C_FIELDS, STREAM_D_DSTRAT}_S84.md`, `ERRATA_S83_IN_S84.md`, `COMPACTIFICATION_TRANSITION_RESEARCH_BRIEF_T5511.md`;
- `docs/audit/TASK5341_PLUS_*.json`, `OPS_ROWS_S84.json`;
- the Session84 Java classes (`Session84Export`, `Session84Fields`, `Session84Family`, `Session84StructGate`, …) and `tools/session84/*`;
- the predating texts with blobs (`CCDR_v7_10_EN.docx` `6ed06504`; `Synthesis_v3_9_EN.docx` `9ac4bba1`), and [`Session84_audit.md`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FSession84_audit.md "co-scientist-outputs/CCDR Standard Model derivation audit/Session84_audit.md").

---

## 2. AUTHOR DECISIONS — FOR SESSION 85 (AD-52 THROUGH AD-57)

AD-1..AD-51 are carried. AD-41 remains strict; AD-47 and AD-51 remain NOT YET. The author has answered AD-52..AD-57 as follows. These decisions are **LOCKED for S85** and must be stored verbatim in `docs/audit/AUTHOR_DECISIONS_S85.json`. They are investigation/governance decisions only; none adopts a new physical, algebraic or selection premise.

| AD | Question | Author decision — locked |
|---|---|---|
| **AD-52** | Stream T scope | **YES.** Formalise only transition objects already present in predating texts: `χ_k`, `U_a`, `ω_a`, `M_ab`, `I_k`, the stated `G_k` matching and fold address `(n_k, ε_k)` (where source `n_k` denotes a direction, not a scalar rank). The source does not define a full `U_ab`; any covariant occupancy completion `Û_ab`, flow `F_k`, Jacobian `J_k`, rank-n projection rule or post-fold update is a declared reading, not a derivation. No action functional is invented. |
| **AD-53** | Dimension convention | **YES.** `k_st` = spacetime dimension is primary; `d = k_st − 1` is spatial dimension. Preserve the predating inconsistencies in §1.1 and §3.1 and report the alternative spatial-k convention wherever outcomes differ. |
| **AD-54** | Hard core | **YES.** HC unchanged. It remains the formal P7 premise whatever Stream T finds. Any `n_geom ≠ 1` or reading-dependent outcome is reported as a tension for the author's decision and is never acted on in S85. |
| **AD-55** | Proof assistant | **YES.** Lean 4 (mathlib if installable) is a certificate checker only. It checks certificates exported by registered Java operations; it is not a production or alternative mathematical engine. If unavailable, record `BLOCKED_WITH_EXACT_REASON` and emit checker-ready certificates. |
| **AD-56** | Inputs to new mathematics | **YES.** Tannakian fibre functors, quiver dimension vectors/stability parameters, K-theory spaces/bundles/twists, compact or Hermitian forms, and bordism tangential structures are declared inputs unless independently shown native. Freeze every choice before evaluation. A frozen external input remains external and conditional. |
| **AD-57** | Adoption | **NOT YET.** S₃ stays frozen. D_FOLD, H_UNIQUE and P_KN_DEG are not adopted. Produce the adoption packet only; no new premise adoption. |

---

## 3. MATHEMATICAL TARGETS AND REQUIRED DEFINITIONS

### 3.1 Inventory I85 (frozen in PR-I85 before any result)

I85 = I84 + the following:

| #    | Item                         | Content                                                                                                                                                           |
| ---- | ---------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| (11) | Stream T formal models       | Rational boxes, ellipsoids with exact second moments, product regions and finite simplicial regions; densities ρ and W_k as exact data; source-native `U_a`, directional weights `ω_a` and second-moment tensor `M_ab`. A full `Û_ab` is a separately preregistered reading, not a native inventory item. |
| (12) | U85-CX                       | Multi-vertex A1 complexes with varying centres (§3.3)                                                                                                             |
| (13) | Moment maps                  | For declared compact forms (AD-56)                                                                                                                                |
| (14) | Derived incidence            | Scheme-theoretic and derived intersections (Tor) of the A1, annihilator and star-incidence loci                                                                   |
| (15) | Highest-weight data          | D5, E6, E7, E8 and Levi restrictions                                                                                                                              |
| (16) | Tensor categories            | Generated by native modules/morphisms; canonical native fibre-functor existence is tested, while external candidate functors are frozen and tagged EXTERNAL                                      |
| (17) | Quivers                      | Vertices are native g″-irreps; arrows come only from native Hom-spaces or Clifford intertwiners                                                                   |
| (18) | K-theory                     | Equivariant K-theory on native spaces only where a CCDR map is proved; OG⁺, Gr(2,5), flag varieties and twists may otherwise be frozen EXTERNAL test inputs                               |
| (19) | Filtrations                  | Filtered complexes from native reduction filtrations, existing only if Stream T derives them                                                                      |
| (20) | Principal bundles            | Over U85-CX from native vertex parabolics                                                                                                                         |
| (21) | Bordism                      | Groups for native tangential structures                                                                                                                           |
| (22) | Proof-assistant certificates | Checker only                                                                                                                                                      |

### 3.2 Stream T — the dimensional transition (Block B)

**Facts established by the audit, to be re-derived and cited by blob.**

- **C1.** `n = 1` is **stated** in §3.7.1 (the `k → k−1` step removes one spatial direction) but no physical mechanism deriving that multiplicity has been identified. The text supplies the holographic saturation trigger and an isoperimetric variational principle for shape/geometry in §3.6; it does not supply a native local evolution equation `q(τ)` or a rank-selecting flow `F_k` for a general `k → k−n` event. Do not paraphrase this as absence of all time-dependent physics.
- **C2.** The text uses `k` inconsistently. §1.1 calls `V` a `k`-dimensional spatial region with a `(k−1)`-dimensional boundary; §2.2, §3.2 and §3.7 use `k` as spacetime dimension; §3.1 writes `d^{k−1}x dt` whereas §1.1 writes `d^k x`. AD-53 makes `k_st` primary and `d=k_st−1` the spatial dimension; both readings must be tabulated where different.
- **C3.** §3.7.2 defines the directional occupancy scalars `U_a` through the directional weights `ω_a` and identifies `ω_a` operationally with diagonal information from the normalized second-moment tensor `M_ab`. It does **not** define a full occupancy tensor `U_ab`. The written selector `a*=argmin_a U_a` is frame-component based. Any full covariant occupancy tensor `Û_ab`, or use of `M_ab` eigenvectors as a selector, is a declared completion reading. In the unrestricted space `Sym_d(ℝ)`, the stratum with a lowest eigenvalue of multiplicity exactly `m` and a strict gap above it has codimension `m(m+1)/2−1`; `m=1` is ambient-generic. This does not prove generic `n_geom=1` for CCDR unless the admissible CCDR data map into `Sym_d(ℝ)` is shown to be sufficiently unconstrained/transverse. Eigenvalue multiplicity is a candidate indicator, not automatically the physical collapse rank.
- **C4.** For a three-dimensional box with `0<ℓ₁≤ℓ₂≤ℓ₃`, the scale-invariant residual ratio after folding axis `a` is, up to the source's common normalisation, `I₂(fold a)=2(ℓ_i+ℓ_j)/√(ℓ_iℓ_j)` for the two retained lengths. The strict selector is: fold `ℓ₁` if `ℓ₂²>ℓ₁ℓ₃`; fold `ℓ₃` if `ℓ₂²<ℓ₁ℓ₃`; the two choices tie if `ℓ₂²=ℓ₁ℓ₃`. Folding `ℓ₂` is not strictly optimal, except that all choices tie in the fully isotropic box `ℓ₁=ℓ₂=ℓ₃`. The plain residual `A/V` selector favours folding `ℓ₁` for strict anisotropy, with all axes tied in the isotropic case. `OP19` remains reading-dependent; retain `(1,2,100)` as a discriminator.
- **C5.** Under the declared readings `S` conserved and `G_k=L_cG_{k−1}`, the source's re-trigger expression for `χ'_{k−1}` can be evaluated (including `L_c∈{ℓ_fold,2ℓ_fold,πℓ_fold}`). `N-RETRIG` counts successive one-step trigger events under a chosen post-step continuation; it is not the geometric rank `n_geom` of one simultaneous event. Any update after the first fold is a reading, not a predating rule. An effective multi-step cascade must not be called one block event without a separately stated event-grouping criterion.
- **C6.** Keep three quantities distinct: `n_enc=1` is the codimension of the holographic encoding boundary in the stated construction; `n_geom=rank(E_coll)` is the dimension of a geometric collapse distribution in one event; `n_large` counts large spatial extents lost/compactified in that event. A thin region can have two small/large extents in a geometric model, but that does not by itself prove simultaneous physical collapse. None of these quantities is identified with another by notation alone.
- **C7.** Keep `N_events` (number of transition events), `Σ_j n_geom,j` (total geometric dimensions removed, if a rank is defined at every event), and `E[n_peaks]` (expected number of observable residue-species peaks) separate. The source's `E[n_peaks]=Σ_k P_presence(k)` is a species-observability expectation; it is **not** a count of transition events. If the cascade starts at `k₀` and ends at spacetime dimension 4, the bookkeeping identity `Σ_j n_geom,j=k₀−4` holds only if each event's rank accounts for the entire dimension drop and no other dimensional change occurs. No equality with `N_events` or `E[n_peaks]` is assumed.
- **C8.** If a declared symmetric completion has lowest-eigenspace multiplicity exactly 2, that eigenspace is a candidate canonical 2-plane. If its multiplicity exceeds 2, it determines a subspace of dimension greater than 2 but does **not** select a unique 2-plane inside it: the choice space is a Grassmannian unless extra native structure selects one. Even when the eigenspace has dimension 2, identifying it with the S83 fold plane `Π` requires the D_FOLD dictionary (AD-41 strict, rule 19). Sequential folds remaining in the same eigenspace require a post-fold update rule, which is not predating.

**Readings, frozen in PR-T85 before evaluation:**

| Family                | Readings                                                                                                                                                                                                                                                                       |
| --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| **Convention**        | K-ST (k spacetime), K-SP (k spatial)                                                                                                                                                                                                                                           |
| **Selector** | `S-FRAME`: written `argmin_a U_a`; `S-EIG-U`: lowest eigenspace of an explicitly defined `Û_ab` (external covariant-completion reading); `S-EIG-M`: eigenspaces of native `M_ab` used as a selector (reading, not source rule); `S-ISO`: minimise the scale-invariant residual `I`; `S-AV`: minimise plain residual `A/V`; `S-BLOCK`: minimise over fixed-size subsets. Freeze each construction and normalisation. |
| **Multiplicity** | `N-DEG-U`: multiplicity of the lowest eigenvalue of declared `Û_ab`; `N-DEG-M`: multiplicity of the lowest eigenvalue of native `M_ab` if used as a reading; `N-THR`: number of extents below a declared compactification scale at trigger; `N-RETRIG`: number of successive trigger steps under a declared update; `N-ENC`: encoding-boundary codimension; `N-GEOM`: `rank(E_coll)` only if the collapse distribution is independently defined; `N-LARGE`: large extents lost/compactified in one event. Do not equate these. |
| **Matching**          | L_c ∈ {ℓ_fold, 2ℓ_fold, πℓ_fold}; S-conservation yes / no (bounded loss); G_k ↔ G\_{k−1} as in §3.4                                                                                                                                                                            |
| **Update after fold** | U-NONE (no update; only the first step is defined), U-RESTRICT (restrict U to the quotient), U-RECOMPUTE (recompute from the successor region). Any choice other than U-NONE is `CONDITIONAL_ON_PRINCIPLE`.                                                                    |

**Required outputs:**

1. For each preregistered reading, decide TT-1..TT-6 on the frozen model families. Distinguish a source statement, a formal finite-model representation and an additional completion principle.
2. Prove the ambient matrix-stratum codimension formula and classify symmetry-forced degeneracies. Separately determine whether the image of admissible CCDR occupancy data is generic/transverse enough for the ambient result to apply. Report ambient genericity and model-relative genericity separately.
3. Prove the box and ellipsoid selector criteria in every spatial dimension `d≤6`, or for all `d` where possible. Return the complete `argmin` set, including ties and isotropic degeneracies; use exact symbolic comparison where available and certified intervals only where exact closed forms are unavailable.
4. Prove the re-trigger criteria under every frozen `L_c`, entropy-conservation and update reading. Distinguish the number of sequential trigger steps from the rank of one event.
5. State the **TT-6 four-case table** with an exact verdict per case:
   | Case | What must be shown |
   |---|---|
   | `n_geom=1`, sequential events | whether successive one-dimensional events are constrained to a common plane; no such persistence follows from HC or asynchrony alone |
   | `n_geom=2` | whether `E_coll=Π` through a proved canonical equivariant map; equal dimension alone is insufficient |
   | `n_geom>2` | whether native structure selects a distinguished 2-plane inside `E_coll`, or proves a unique line-star directly from the block; a larger eigenspace alone does not |
   | variable `n_geom` | a general rank-selection and patch-compatibility theorem, including rank-changing strata |
6. Run the asynchrony and gluing analysis on U85-CX patches.
7. Give the overall Stream T label.

### 3.3 U85-CX (Block C)

U85-CX is a frozen family of finite simplicial complexes. Its features:

- vertices carry pure spinors p_x with exact labels over Q(i);
- edges are A1 pairs;
- vertex centres vary;
- it includes A3-everywhere, mixed, two-chart, cycle and refinement-pair complexes.

Its bounds and generation rule are frozen in PR-CX85, and every S84 OPEN item that needs complexes runs on it.

### 3.4 Selection mathematics (Block C)

- **Moment maps.** For each admissible action (U(5) on configurations in P(Λ²L)ⁿ; Spin(10) on P(S⁺)ⁿ) with declared Hermitian structure:
  - compute μ, μ⁻¹(0), the critical points of ‖μ‖² and their stabilisers;
  - compare with the HM / KN strata;
  - prove the triangle-equality theorem (audit R3);
  - test the plane, two-line, ℓ ∧ L and k = 7 countermodels;
  - state compact-form dependence.
- **Derived incidence.**
  - Form scheme-theoretic intersections of the A1, annihilator and incidence loci for stars and U85-CX patches, and compute Tor_i and the derived tangent / obstruction complexes.
  - Decide whether higher Tor or non-reduced structure distinguishes A3 from the countermodels.
  - Test derived descent on simplex overlaps, and refinement invariance.

### 3.5 Matter mathematics (Block D)

- **Highest weight.**
  - Give complete weight multiplicities and Weyl characters of S⁺, S⁻, V, Λ²V, Λ³V and the θ-modules.
  - Give the tensor products S⁺⊗S⁺, S⁺⊗S⁻ and S⁺⊗V, and the intertwiner multiplicities.
  - Restrict to l_M, distinguishing representation dimension, multiplicity space and independent copy throughout.
- **Tannakian.**
  - Define the tensor category generated by native P7 modules and native morphisms (Clifford, transport on U85-CX).
  - Decide rigidity, abelianness and whether a canonical native fibre functor exists. Any externally chosen candidate fibre functor is frozen under AD-56, but its reconstruction is conditional on that choice.
  - Compute `G_rec=Aut^⊗(ω)` separately for each frozen fibre-functor reading; compare with `G″`, stabilisers and Spin(10).
  - Determine whether the multiplicity object and common family object `F` are forced by native category data or depend on the chosen external fibre functor. Report `dim F`; never target 3.
- **Quivers.**
  - Vertices: the six g″-irreps of S⁺. Arrows: only native Hom or Clifford intertwiners. Relations: from the algebra, the grading and the incidence data.
  - Compute the canonical decomposition, the automorphism group, the identification of the F_λ, and the Yukawa selection rules from the relations, and compare with Γ(y_i, y_j).
  - Stability parameters and dimension vectors are inputs (AD-56).
- **Equivariant K-theory.**
  - Treat `OG⁺`, `Gr(2,5)`, flag varieties and any Stream-T successor as candidate spaces. A space is `NATIVE` only if a native CCDR construction and map are proved; otherwise it is a frozen external test space under AD-56.
  - Freeze the group action, bundles, twists, compact forms and pushforward conventions before calculation. Compute `K_G⁰`, `K_G¹`, native classes where available and representation-valued Dirac indices.
  - Compute the untwisted and each declared twisted index; do not pre-assume an index value from a literature label. State exactly which hypotheses (spin structure, metric/curvature, bundle and twist) justify any Lichnerowicz or Borel–Weil–Bott argument.
  - Compute both actual chiral kernels, not only the virtual index. If either chirality is unavailable, a family-count conclusion is blocked.
- **Spectral sequence.** Only if Stream T derives a native reduction filtration and event/history data. Freeze the filtered complex from that native filtration, then compute pages, differentials, convergence and event-ordering independence. Otherwise `BLOCKED_WITH_EXACT_REASON`, naming the missing native filtration, event ranks and history object. A chosen filtration cannot derive the cascade length or family index.
- **ISO_CARRIER.** Decide whether "family multiplicity enters as S⁺ ⊗ F" is derivable, independent or blocked over U85-CX carriers.

### 3.6 Gauge and consistency mathematics (Block E)

- **Principal bundle on U85-CX.**
  - Local trivialisations come from the vertex parabolics P_x. Transition functions come from A1-edge data: the relative position of P_x and P_y, with the residual ambiguity stated.
  - Check the cocycle on triangles, derive the structure group from the native stabilisers, and decide whether a canonical bundle exists.
- **Connection.** Decide whether a canonical connection exists from the reduction geometry, and give its transformation law, curvature, holonomy algebra (Zariski closure in Spin(10,C)) and refinement behaviour. Decide whether the S82 Abelian obstruction disappears with multiple charts.
- **Chern–Weil.** Only from a derived bundle and connection: the invariant polynomials Tr F^r, their classes, and compatibility with the K-theory of Block D.
- **Bordism.** Decide whether CCDR supplies a tangential structure and group natively. If so, compute the relevant Ω_d(BG) invariants as a consistency filter only; otherwise BLOCKED. Never use it as a family selector.
- **SEL_B.** Compute the derived deformation of A1 labellings on U85-CX, and decide whether one geometric construction yields both a selector and the N_e field.

### 3.7 D-STRAT closure (Block F)

- **k = 4.** Resolve the ambiguous candidate exactly: rank certificates over Q, or over several primes plus a lift.
- **k = 5.** Compute the native normaliser of the Cartan subspace. Then:
  - derive the little Weyl group, with its order, reflections and degrees;
  - classify the semisimple, nilpotent and mixed orbits;
  - decide j-invariant separation.

  Literature tables are labels, consulted only after the native computation.
- **Closure relations and component groups**, k ≤ 5.

### 3.8 Coordination matrix (required report table)

| Combined methods                                   | Target                       | Tasks                     |
| -------------------------------------------------- | ---------------------------- | ------------------------- |
| Moment maps + GIT + derived incidence              | A3                           | T5562–T5566               |
| Tannakian + Schur–Weyl + quivers                   | S6.align / ISO_CARRIER       | T5582–T5584, T5588        |
| Highest weight + θ-gradings + commutants           | S6.count / completeW         | T5581, T5589–T5590        |
| Equivariant K-theory + spectral sequences + index  | S6.count                     | T5585–T5587               |
| Bordism + K-theory + anomaly                       | S6 consistency               | T5610, T5617              |
| Principal bundles + Chern–Weil + holonomy          | X_GAUGE                      | T5606–T5609               |
| Derived geometry + deformation + obstruction       | A3 / SEL_B                   | T5565, T5611              |
| Quivers + Clifford intertwiners + invariant theory | Yukawa / matter              | T5584, T5591              |
| Stream T + U85-CX + P1 CDT                         | transition mechanism, gluing | T5526–T5560, T5561, T5652 |
| Proof assistant + Java certificates                | all streams                  | T5655–T5660               |

### 3.9 SST-85 endpoint

The statement lists:

- HC and T_pre (with blobs);
- the I85 hash;
- **Part I:** the CCDR_DIMENSIONAL_TRANSITION_THEOREM status (TT-1..TT-6 per reading, plus the overall label);
- **Part II:** R85 with labels, certificates and three-column counting against R84;
- the derivation chain S1–S11 (S6 split three ways);
- entailment necessity on the v20 antichain;
- **non-claims:** dynamics, values, N-gates, adoption, and any change to HC.

---

## 4. TASK PLAN — EXACTLY 170 TASKS

| Block     | Tasks           |   Count | Focus                                                                                          |
| --------- | --------------- | ------: | ---------------------------------------------------------------------------------------------- |
| A         | T5511–T5525     |      15 | Preflight, merge, errata R1–R4 and R7, AD-52..57, preregistration (PR-I85, PR-T85, PR-CX85, …) |
| B         | T5526–T5560     |      35 | Stream T: dimensional-transition theorem                                                       |
| C         | T5561–T5580     |      20 | U85-CX, moment maps, derived incidence, invariance, raw G_min k = 7                            |
| D         | T5581–T5605     |      25 | Matter: highest weight, Tannakian, quivers, K-theory, spectral sequences, ISO_CARRIER          |
| E         | T5606–T5625     |      20 | Gauge and fields: bundles, holonomy, Chern–Weil, bordism, SEL_B                                |
| F         | T5626–T5640     |      15 | D-STRAT closure                                                                                |
| G         | T5641–T5665     |      25 | Integration: SST-85, gate v20 / STRUCT85, P1 / P8 / P9, formal certificates                    |
| H         | T5666–T5680     |      15 | Verification, reproducibility, delivery                                                        |
| **Total** | **T5511–T5680** | **170** |                                                                                                |

★ marks critical tasks: they must end with a terminal verdict, never `PARTIALLY_PROVEN`.

### Block A — preflight, merge, errata, author decisions and preregistration (T5511–T5525)

- **T5511 — Branch and input snapshot.** Resolve the actual HEAD, parents, tree and cleanliness; the runtime versions; the task pointer; the operation and graph counts. Record them machine-readably.
- **T5512 — Session 84 bundle verification.** Run `git bundle verify` and `list-heads`. Resolve `1bb59aba`, `e57abb0e`, `42c6a6e9`, `76853866`, `b7a4d694` and session80–82; check every parent link. Record `BUNDLE_ABSENT` or the missing objects exactly.
- **T5513 — Merge, restoration and hygiene.** Compare public `9e1fbcf` with `1bb59aba` by path, blob, mode and symlink. S85-PREREG is a two-parent merge. Restore `.gitattributes`, the modes and the `.gitignore` lines; remove `pax_global_header`. Record the ninth-squash diff.
- **T5514 — Session 84 source audit.** Hash the S84 report, handoff, SST-84 note, stream documents, errata, the T5511 brief, the JSON exports, the Session84 Java classes and the tools.
- **T5515 — Baseline reproduction and R7.** Re-run the S84 results consumed by S85. Make `reproduce84.sh` / `reproduce85.sh` run the focused set the report quotes, and generate the no-hardcode file list from the operation registry.
- **T5516 — Erratum R1 (X_GAUGE).** Record that `g_xy = exp(ω_y − ω_x)` in one abelian chart Λ²L_p is a coboundary: commutation and trivial holonomy hold by construction, and the edge ambiguity has dimension 9. Change X_GAUGE to `BLOCKED_WITH_EXACT_REASON` (no multi-chart universe) pending Block E. The S84 record stays immutable.
- **T5517 — Erratum R2 (ISO_CARRIER).** Restate D0_EQ_M, F_ALIGN and SPINZ4 as `DERIVED_OVER[I85 | ISO_CARRIER]`. Prove the class theorem: every so(10)-isotypic carrier S⁺ ⊗ F has d₀ = m, aligned F_λ and m̄ = 0. Register ISO_CARRIER ("family multiplicity enters as S⁺ ⊗ F") as a Λ_gen atom, to be decided in T5588.
- **T5518 — Erratum R3 (P_KN_DEG).** Record that DEG is the S_n-symmetric product linearisation, and that maximal instability is R1 to A3 through the equality case of ‖Σμ(u_i)‖ ≤ Σ‖μ(u_i)‖. Reclassify it as R1 + `CONDITIONAL_ON_PRINCIPLE[max-instability]`. The proof is T5562.
- **T5519 — Erratum R4 (counting).** Re-tabulate the S84 verdict changes in three columns (evidence change / scope change / relabel). Only X22 and X23b are evidence changes.
- **T5520 — AD-52..AD-57 decision file.** Store the six author answers exactly as LOCKED in §2 in `docs/audit/AUTHOR_DECISIONS_S85.json`; do not retain stale `defaults hold until answered` wording. Carry AD-41 strict, AD-47 NOT YET and AD-51 NOT YET.
- **T5521 — Freeze PR-I85.** Freeze inventory I85 (§3.1) with hashes. Record source-native `U_a`, `ω_a`, `M_ab` separately from any declared `Û_ab` completion. Freeze declared compact/Hermitian forms, candidate fibre functors, quiver dimension vectors/stability parameters, candidate K-theory spaces/bundles/twists and bordism tangential structures (AD-56), each tagged NATIVE or EXTERNAL. Commit before any result.
- **T5522 — Freeze PR-T85.** Freeze the Stream T readings (§3.2: convention, selector, multiplicity, matching, update), explicitly labelling every non-predating completion (including `Û_ab`, `F_k`, `J_k` and post-fold updates). Freeze model families, exact bounds, expected competing outcomes for every TT component, and predating quotes/blob offsets. Record `n_enc`, `n_geom`, `n_large`, `n_retrig`, `N_events` and `n_peaks` as separate fields.
- **T5523 — Freeze PR-CX85, PR-S85, PR-M85 and PR-E85.** Freeze the U85-CX generation rule and bounds; selection conditions (moment-map and derived-incidence inputs); matter candidates (categories, fibre functors, quivers, K-theory spaces/bundles/twists, census PR-NUM-5) and tag every object NATIVE or EXTERNAL; and gauge constructions (trivialisations, transition rules, bordism structures). All external fibre functors, quiver vectors/stability parameters, K-theory spaces/bundles/twists, compact/Hermitian forms and bordism tangential structures must be frozen before any result.
- **T5524 — Typed graph v20 schema and PR-SST-85.** v19 plus the `CCDR_DIMENSIONAL_TRANSITION` node (TT-1..TT-6 with per-reading cells), firewalled from HC. Add nodes for I85, U85-CX, ISO_CARRIER, R85 and SST-85, with one status per cell and three-column counting fields.
- **T5525 — S85 preregistration commit.** Commit the prompt, the AD file, PR-I85, PR-T85, PR-CX85, PR-S85, PR-M85, PR-E85, PR-NUM-5, PR-SST-85, PR-GATE-20, the task ledger and the dependency DAG. No implementation code. It must be a strict ancestor of every result.

### Block B — Stream T — the dimensional-transition theorem (k → k − n) (T5526–T5560)

- **T5526 — ★ Predating extraction and convention theorem.** Extract every predating sentence on trigger, selector, fold address, multiplicity, asynchrony and successor geometry, with blob offsets. Prove C1 (n = 1 stated, not derived; no F_k) and C2 (the k-convention and measure inconsistencies). Tabulate the transition objects.
- **T5527 — ★ Formal transition state space.** Register exact state objects `X_k` under both dimension conventions: region model, extents, native second-moment tensor `M_ab`, native directional occupancies `U_a` and weights `ω_a`, densities `ρ` and `W_k`, `G_k`, `G_{k−1}` and stated matching data. Do not register a source-native `U_ab`; register any `Û_ab` only as a frozen declared reading. Register rational boxes, ellipsoids, products and simplicial regions with exact `χ_k` evaluation.
- **T5528 — ★ TT-1 trigger.** Formalise χ_k → 1 per convention as a semialgebraic trigger set in the model parameters. Prove that the scalar trigger alone determines neither E_coll nor n (it is dimension-count-blind), or refute this. Verdict per reading.
- **T5529 — ★ Selector covariance (C3).** Prove exactly what the source's `argmin_a U_a` selects in a declared orthonormal frame. Establish frame dependence or invariance only under stated symmetry/adapted-frame conditions. Separately preregister and test `S-EIG-U` from a declared `Û_ab` and `S-EIG-M` from native `M_ab`; neither is called the source rule. Give exact conditions under which each agrees with S-FRAME, including degeneracies. Classify the source's 'adapted frame' wording without upgrading it to a covariant tensor selector.
- **T5530 — ★ Selector equivalence and OP19 (C4).** For boxes, prove the S-ISO criterion in every spatial dimension `d≤6`, and all `d` if possible. In `d=3`, for `0<ℓ₁≤ℓ₂≤ℓ₃`, verify from the declared residual functional `I₂(fold a)=2(ℓ_i+ℓ_j)/√(ℓ_iℓ_j)` (up to its common normalisation): fold `ℓ₁` if `ℓ₂²>ℓ₁ℓ₃`; fold `ℓ₃` if `ℓ₂²<ℓ₁ℓ₃`; both `ℓ₁` and `ℓ₃` minimise if equality holds. Folding `ℓ₂` is not strictly optimal, but in the fully isotropic box all axes tie. For plain residual `A/V`, prove the strict-anisotropy selector and return the full tie set in degenerate cases. Repeat for ellipsoids; use exact symbolic criteria where possible and certified intervals if exact surface-area expressions are unavailable. Decide OP19 per reading with counterexample families.
- **T5531 — ★ Genericity and degeneracy under N-DEG.** Prove that the stratum of lowest-eigenvalue multiplicity exactly `m` in `Sym_d(ℝ)`, with a strict gap above that eigenvalue, has codimension `m(m+1)/2−1`; show the ambient generic value is `m=1`. Then separately determine whether the admissible CCDR data map into this matrix space is dominant/transverse or constrained by geometry/symmetry. Do not infer generic `n_geom=1` from ambient matrix genericity without that image theorem. Classify symmetry-forced degeneracies (isotropy subgroups, product regions and isotropic limits). Here `m` is eigenvalue multiplicity; do not silently identify it with `n_geom`.
- **T5532 — ★ Threshold multiplicity N-THR.** Define `n_large` as the number of extents below the declared compactification/large-scale threshold at trigger. Show which values occur on open parameter sets for each frozen scale reading; identify whether the scale is predating or external input. Compare `n_large` with eigenvalue multiplicities and `n_geom`; do not equate them.
- **T5533 — ★ Re-trigger cascade N-RETRIG (C5).** Under each frozen reading of entropy conservation and `G_k=L_cG_{k−1}`, derive/check the source's `χ'_{k−1}` expression and its box form. Give re-trigger criteria and the number `n_retrig` of successive one-step triggers per model, plus sensitivity to bounded entropy loss. State explicitly that a sequence of re-triggered one-dimensional steps is not a single rank-`n_geom` event unless an independent event-grouping rule exists in predating text; otherwise classify that grouping as conditional.
- **T5534 — ★ Encoding versus geometric and large-dimension multiplicity (C6).** Prove `n_enc=1` for the stated boundary encoding. Independently compute `n_large` in slab, tube and product models, and compute `n_geom` only where a collapse distribution is actually defined. Decide which quantity each predating passage describes. Report all three; no notation substitution or equality is allowed without a theorem.
- **T5535 — ★ Block versus sequential selection.** Compare fixed-rank `S-BLOCK` readings with successive single-direction folds under `U-NONE`, `U-RESTRICT` and `U-RECOMPUTE`. Determine when the resulting quotient/retained geometry agrees, when it is path-dependent, and when a second fold remains in the same lowest eigenspace. Keep `n_retrig`, `n_geom` and `n_large` separate; every update except what is verbatim in the predating text is conditional.
- **T5536 — ★ TT-4 successor state.** First construct the fibrewise quotient `T_xV/E_coll(x)` for a declared rank. Separately test whether `E_coll` defines a smooth constant-rank distribution and whether it is integrable; construct a geometric quotient `V/𝓕` only if the leaf space is regular (state holonomy/separation conditions) and the quotient metric is well-defined and non-degenerate. If not, report only the fibrewise quotient or an exact obstruction. Generalise the §3.7.1 induced-metric formula only under explicit hypotheses. Give surviving isometries, structural KK content and residual stabiliser content; map to P7 only through proved maps.
- **T5537 — ★ TT-5 gluing.** For constant `n_geom`, treat `E_coll(x)` as a Grassmannian-valued distribution and derive patch compatibility, transition functions and the Čech/descent class. Prove that local distributions and local quotient geometries glue; check integrability and quotient regularity patchwise. If rank changes, do not force one Grassmannian bundle: use explicitly defined rank strata/stratified data or report a blocker. Separate asynchrony (different trigger times) from event multiplicity and from global quotient existence. Run on U85-CX patches and declared continuum families.
- **T5538 — ★ TT-6 fold-plane link.** Give the four-case table (`n_geom=1` sequential, `n_geom=2`, `n_geom>2`, variable `n_geom`), each with a proved map, a named conditional premise, or an exact blocker. AD-41 strict and rule 19: equal dimension is not a map.
- **T5539 — ★ Event-count versus dimension-count and species-count discriminator (C7).** Keep `N_events`, `Σ_j n_geom,j` (if defined), `N−4` and `E[n_peaks]=Σ_k P_presence(k)` separate. Prove only the bookkeeping identity `Σ_j n_geom,j=k₀−4` under explicit assumptions that the cascade starts at `k₀`, ends at 4 and each event rank accounts for the full dimension drop. The expected number of visible residue species is not the event count. State which individual event ranks are identifiable under each reading. This is a test-design exercise only; `N` remains a fitted/non-native quantity unless separately derived.
- **T5540 — ★ Stream T terminal.** Give the overall label (`N_DERIVED` / `N_READING_DEPENDENT` / `N_PRESCRIBED_ONLY` / BLOCKED), the full per-reading TT-1..TT-6 table, and the tension report against HC (AD-54: HC unchanged).
- **T5541 — Orientation of rank-n blocks.** Define the determinant/orientation line `det(E_coll)` for a rank-n distribution and determine whether it is orientable locally/globally; compare its orientation data with `ε_k` and §3.7.3. Do not assume a global orientation when the determinant line bundle is nontrivial.
- **T5542 — Weyl contribution to occupancy data.** Compute the `W_k` contribution (for `k≥5`) to source-native `U_a` and `M_ab` wherever the source equations define it. For any declared `Û_ab` completion, state its formula and input choices before evaluation; compare its eigenspaces/degeneracies without calling it source-native.
- **T5543 — Isotropic limit.** Compute the isotropic limit for native `U_a` and `M_ab`, and for each declared completion. Full eigenvalue degeneracy means the eigenspace fails to select a unique direction/plane; it does not mean all dimensions physically collapse or that `n_geom=d`. Record the predating remark that directional omission is harmless in an isotropic bulk.
- **T5544 — Perturbation stability.** Give exact eigenspace/subspace perturbation bounds for each declared symmetric matrix reading (Davis–Kahan type) and state the required spectral gap. Distinguish stability of an isolated eigenspace from stability of its multiplicity: multiplicity can split under generic perturbation unless protected by symmetry/constraints. Do not claim `n_geom` stability unless the map from eigenspace to collapse subspace is independently proved.
- **T5545 — Asynchrony on patch chains.** Transitions at different times in neighbouring patches; commutation on overlaps.
- **T5546 — Cascade compositions.** Enumerate compositions of `k₀−4` into event ranks only for readings that define `n_geom,j`; separately enumerate one-step event counts and threshold-loss counts. Mark `k₀` and cascade history non-native if not fixed by the predating sources. Report identifiability and non-identifiability without equating peak count with events.
- **T5547 — Re-trigger with the Weyl term.**
- **T5548 — OP7 simulator assumptions.** What the predating OP7 asynchronous simulator assumes about n, classified as a reading.
- **T5549 — Shape versus axis.** Consistency of the §3.6 round-sphere shape selection with the anisotropic E_coll selection.
- **T5550 — Convention sensitivity table.** K-ST versus K-SP for every Stream T result.
- **T5551 — Register Stream T operations.** `transition-state-85`, `trigger-85`, `selector-85`, `eigmult-85`, `iso-box-85`, `retrigger-85`, `successor-85`, `collapse-glue-85`, `foldlink-85`, `stream-t-terminal-85`.
- **T5552 — Independent Python cross-check of Stream T.** Exact rationals: box criteria, the codimension formula on samples, the re-trigger identity, eigen-multiplicities.
- **T5553 — Typed-graph update for Stream T.** The `CCDR_DIMENSIONAL_TRANSITION` node, with edges to P1 and P7, firewalled from HC.
- **T5554 — Falsification watch for Stream T.** A reading chosen after seeing an outcome; `n_enc=n_geom` or `n_retrig=n_geom` by notation; ambient matrix genericity promoted to CCDR genericity; `Û_ab` presented as predating; `n_geom=1` inferred from asynchrony; non-integrable distributions treated as quotient manifolds; invented flow `F_k`; invented post-fold update; invented fold dictionary.
- **T5555 — Comparator isolation for Stream T.** The per-reading `n_geom` (or `UNDEFINED` when no collapse distribution exists), plus `n_enc`, `n_large` and `n_retrig`, is recorded before the TT-6 / A3 comparison.
- **T5556 — Statistics audit for Stream T.** Exact results only; random sampling is a seeded diagnostic.
- **T5557 — Literature labels for Stream T.** von Neumann–Wigner, Davis–Kahan, isoperimetric inequalities, KK reduction, holographic bound. Labels only.
- **T5558 — Author decision packet for Stream T.** The HC tension (if any) and the reading choices needed to determine or classify `n_geom`; do not collapse the other multiplicity notions into it.
- **T5559 — T5511 brief reconciliation.** Answer each of the five questions in `COMPACTIFICATION_TRANSITION_RESEARCH_BRIEF_T5511.md`.
- **T5560 — Block B summary.** ★ verdicts first.

### Block C — U85-CX, moment maps, derived incidence and selection on multi-vertex complexes (T5561–T5580)

- **T5561 — ★ U85-CX construction and freeze.** Generate the multi-vertex A1 complexes with varying centres: A3-everywhere, mixed, two-chart, cycle and refinement pairs. Exact labels over Q(i), frozen bounds, census, hash (PR-CX85).
- **T5562 — ★ Moment-map triangle-equality theorem (R3): prove or refute.** Freeze the U(5) action, compact form, Hermitian metric, Fubini–Study/linearisation convention and moment-map normalisation before evaluation (AD-56). For a configuration of `r` decomposable Plücker points / 2-planes `M_i⊂L≅C^5`, test the declared formula `μ=Σ_{i=1}^r(P_{M_i}−(2/5)I)`. Prove the exact triangle inequality `‖Σμ_i‖≤Σ‖μ_i‖` and its equality condition. Because all summands have equal norm, equality should force all `P_{M_i}` equal; verify this exactly, then compare that locus with the **native A3 criterion** from S83: `span{ū_i}` is one linear line, equivalently `rank{p,y_i}=2`. Prove the equivalence in both directions under the actual Plücker/label dictionary, or provide an exact counterexample and classify the loci as different. Do **not** treat two distinct decomposable Plücker points as A3 merely because the projective line joining them lies in the Grassmannian: for `u₁=e₁∧e₂`, `u₂=e₁∧e₃`, the two quotient vectors are linearly independent and `rank{p,y₁,y₂}=3`, so this is not an A3 star under the S83 rank-2 criterion. Report the precise equality locus, its relationship to A3, compact-form dependence and an R1/conditional certificate. If the result is only a property of the chosen symmetric linearisation, retain `CONDITIONAL_ON_PRINCIPLE`; do not adopt `P_KN_DEG`.
- **T5563 — ★ Moment-map strata.** Compute μ⁻¹(0), the critical points of ‖μ‖² and their stabilisers for U(5) and Spin(10) on P(S⁺)ⁿ. Compare with the HM / KN strata, test the countermodels, and state the compact-form dependence.
- **T5564 — ★ Scheme-theoretic incidence.** Ideals, primary decompositions and non-reduced structure of the A1, annihilator and star loci at A3 and at the countermodels.
- **T5565 — ★ Derived intersections.** Tor_i and the derived tangent / obstruction complexes for A3 versus the plane, two-line, ℓ ∧ L and k = 7 stars. Decide whether higher Tor distinguishes A3.
- **T5566 — ★ Derived descent on U85-CX and [SEL] update.** Overlap conditions, refinement invariance, and the [SEL] verdict over U85-CX.
- **T5567 — Refinement invariance.** S84 T5366, on the U85-CX refinement pairs.
- **T5568 — Event-ordering invariance.** S84 T5367, on ordered histories.
- **T5569 — Mixed complexes.** S84 T5440.
- **T5570 — Raw G_min k = 7 class.** S84 T5482.
- **T5571 — Incidence poset over U85-CX.** TRI / ČECH / CLIQUE on multi-vertex complexes.
- **T5572 — Register Block C operations.** `u85cx`, `moment-map-85`, `scheme-incidence-85`, `derived-tor-85`, `derived-descent-85`.
- **T5573 — Independent Python cross-check of Block C.**
- **T5574 — Typed-graph update for Block C.**
- **T5575 — Falsification watch for Block C.** A derived enhancement chosen to separate A3; a compact form chosen afterwards.
- **T5576 — Statistics audit and comparator isolation for Block C.**
- **T5577 — Literature labels for Block C.** Kirwan; Ness; Kempf; Serre Tor formula; derived intersections (Ciocan-Fontanine–Kapranov, Toën–Vezzosi, Lurie). Labels only.
- **T5578 — Decision packet for [SEL].**
- **T5579 — [SEL] terminal over U85-CX.**
- **T5580 — Block C summary.** ★ verdicts first.

### Block D — matter — highest weight, Tannakian reconstruction, quivers, equivariant K-theory, spectral sequences, ISO_CARRIER (T5581–T5605)

- **T5581 — ★ Highest-weight theory and complete branching.** Weights, multiplicities and Weyl characters of S⁺, S⁻, V, Λ²V, Λ³V and the θ-modules. Tensor products S⁺⊗S⁺, S⁺⊗S⁻ and S⁺⊗V, with intertwiner multiplicities. Restriction to l_M and the six sectors, keeping dimension, multiplicity space and independent copy distinct.
- **T5582 — ★ Tannakian category and fibre functor.** The tensor category is generated by native modules and morphisms (Clifford, U85-CX transport). Decide rigidity and abelianness, and whether a canonical native forgetful fibre functor exists. Freeze any externally selected fibre functor before use and label results depending on it as conditional; failure to find a canonical fibre functor is an exact result, not permission to choose one after seeing the reconstruction.
- **T5583 — ★ Reconstruction and the family object.** Compute `G_rec=Aut^⊗(ω)` separately for each preregistered fibre-functor input and compare it with `G″`, stabilisers and Spin(10). Decide which reconstructed data are invariant across all admissible native readings and which depend on an external functor. Compute multiplicity objects and determine whether a common `F` in `W_total=W⊗F` is forced by native data. Report `dim F`; never target it.
- **T5584 — ★ Quiver of the six sectors.** Vertices are the native `g″` irreps; arrows are native Hom-spaces and Clifford intertwiners; relations come from native algebra, grading and incidence. Freeze candidate dimension vectors and stability parameters before calculation (AD-56). Distinguish quiver results invariant under all admissible vectors from results conditional on a chosen vector/stability input. Compute decomposition, automorphism group, `F_λ` identification and Yukawa selection rules; do not encode three copies in the input vector.
- **T5585 — ★ Equivariant K-theory on native or declared candidate spaces.** Compute `K_G⁰` and `K_G¹` for `OG⁺`, `Gr(2,5)`, flag varieties and any Stream-T successor only after classifying each space as native or external candidate. A native label requires an explicit CCDR map/construction; otherwise the result is conditional on the frozen test space. Freeze native/external bundles and all K-theory twists (AD-56). Compute representation-valued Dirac indices; derive any untwisted-zero claim from its exact spin/curvature hypotheses rather than assuming it, and label every twisted result by its input.
- **T5586 — ★ Chiral kernels.** Both chiralities for every index candidate; virtual versus actual multiplicities.
- **T5587 — ★ Reduction-filtration spectral sequence.** Only if Stream T derives a native reduction filtration together with event/history data and its `n_geom,j`. Construct the filtered complex from those native data; compute pages, differentials, convergence and event-ordering independence. Otherwise `BLOCKED_WITH_EXACT_REASON`, naming the missing native filtration, event ranks or history object. A chosen filtration or externally supplied `N` cannot derive a family count.
- **T5588 — ★ ISO_CARRIER status.** Decide whether 'family multiplicity enters as S⁺ ⊗ F' is derivable, independent or blocked over the U85-CX carriers and the Block D categories.
- **T5589 — θ-module multiplicities via highest weight.** Recheck frame versus multiplicity.
- **T5590 — Commutants on U85-CX carriers and completeW.**
- **T5591 — Quiver relations versus the Clifford pairing.** Compare with Γ(y_i, y_j) = 0 ⇔ A1.
- **T5592 — Complete representation table.** Neutral sectors and both chiralities.
- **T5593 — Rigidity, abelianness and semisimplicity of the category.**
- **T5594 — Schur–Weyl on multi-vertex carriers.**
- **T5595 — PR-NUM-5 census extension.** Freeze the new integers, then run carrier tests for every entry equal to 3.
- **T5596 — S6.count terminal.**
- **T5597 — S6.completeW terminal.**
- **T5598 — S6.align terminal.**
- **T5599 — Register Block D operations.** `weights-85`, `tannaka-85`, `quiver-85`, `ktheory-85`, `chiral-kernel-85`, `specseq-85`, `iso-carrier-85`, `census-85`.
- **T5600 — Independent Python cross-check of Block D.**
- **T5601 — Typed-graph update for Block D.**
- **T5602 — Falsification watch for Block D.** Reconstructing what was fed in; sites counted as families; a virtual index counted as a family count.
- **T5603 — Statistics audit and comparator isolation for Block D.**
- **T5604 — Literature labels for Block D.** Deligne–Milne; Saavedra Rivano; Gabriel; King; Atiyah–Segal; Atiyah–Bott; Bott; Lichnerowicz; Leray–Serre. Labels only.
- **T5605 — Block D summary and [FAM] packet.** ★ verdicts first.

### Block E — gauge and fields — principal bundles, holonomy, Chern–Weil, bordism, SEL_B (T5606–T5625)

- **T5606 — ★ Principal bundle on U85-CX.** Trivialisations from the vertex parabolics P_x; transition functions from the relative position of P_x and P_y on A1 edges, with the ambiguity stated. Cocycle on triangles; structure group from the native stabilisers; existence of a canonical bundle.
- **T5607 — ★ Canonical connection and transformation law.** Existence from the reduction geometry, or an exact obstruction.
- **T5608 — ★ Holonomy on multi-chart complexes.** Loop holonomies, Lie algebra and Zariski closure in Spin(10, C), compared with g″. Decide whether the S82 Abelian obstruction disappears (rule 20).
- **T5609 — ★ Curvature, Bianchi identity and Chern–Weil classes.** Only from a derived connection: Tr F^r and the classes, and compatibility with the T5585 K-theory.
- **T5610 — ★ Bordism / global anomaly filter.** Native tangential structure and group, or BLOCKED. Ω_d(BG) invariants as a consistency filter only.
- **T5611 — ★ SEL_B via derived deformation.** Derived deformation of A1 labellings on U85-CX. Decide whether one construction gives both a selector and the N_e field, and give the doublet–triplet verdict.
- **T5612 — Refinement behaviour of the connection.**
- **T5613 — Gauge-transformation law under vertex-stabiliser changes.**
- **T5614 — X_GAUGE terminal.**
- **T5615 — X_TENSOR / X_TENSOR_SECT algebraic-part recheck.** AD-49 scope.
- **T5616 — Clifford Yukawa with transport on U85-CX.**
- **T5617 — Anomaly filters on Block D candidates.** Perturbative, Witten and Spin–Z4, as filters only.
- **T5618 — Interaction audit and package-core recomputation.**
- **T5619 — Register Block E operations.** `bundle-85`, `connection-85`, `holonomy-cx-85`, `chern-weil-85`, `bordism-85`, `selb-derived-85`.
- **T5620 — Independent Python cross-check of Block E.** Must use exact arithmetic or a stated tolerance.
- **T5621 — Typed-graph update for Block E.**
- **T5622 — Falsification watch for Block E.** Single-chart flatness reused; a connection called a gauge field before rule 22 is met.
- **T5623 — Statistics audit and comparator isolation for Block E.**
- **T5624 — Literature labels for Block E.** Kobayashi–Nomizu; Chern–Weil; Wilson; Witten SU(2); Freed–Hopkins; García-Etxebarria–Montero. Labels only.
- **T5625 — Block E summary.** ★ verdicts first.

### Block F — D-STRAT closure (T5626–T5640)

- **T5626 — ★ k = 4 ambiguous candidate and completeness.** Exact rank certificates over Q, or several primes plus a lift. Certify k = 4 complete or give the exact gap.
- **T5627 — ★ k = 5 normaliser and little Weyl group.** Native normaliser of the Cartan subspace; the generated reflection group with its order, reflections and degrees. Compare with literature only afterwards.
- **T5628 — ★ k = 5 orbit classification.** Semisimple, nilpotent and mixed orbits, or an exact blocker; j-invariant separation.
- **T5629 — Closure relations k ≤ 4.**
- **T5630 — Closure relations k = 5.** As far as possible.
- **T5631 — Stabilisers and component groups.**
- **T5632 — Σ_SM on the closed universe.**
- **T5633 — Realisability by A1 neighbours on U85-CX.**
- **T5634 — X.CITED_GR_CLASS retirement.**
- **T5635 — Register Block F operations.** `theta-char-85`, `theta-z5-weyl-85`, `orbit-closure-85`.
- **T5636 — Independent Python cross-check of Block F.**
- **T5637 — Typed-graph update for Block F.**
- **T5638 — Falsification watch and comparator isolation for Block F.**
- **T5639 — Literature labels for Block F.** Vinberg; Vinberg–Elashvili; de Graaf; Shephard–Todd; Popov. Labels only.
- **T5640 — Block F summary.**

### Block G — integration — SST-85, gate v20 / STRUCT85, branches and formal certificates (T5641–T5665)

- **T5641 — ★ Residue ledger R85.** Freeze every residue with its verdict, certificates and scope, including ISO_CARRIER and the corrected X_GAUGE and P_KN_DEG.
- **T5642 — ★ Three-column counting against R84.** Evidence change, scope change and relabel, per atom (R4).
- **T5643 — ★ SST-85 statement.** Part I (transition theorem status) and Part II (R85), per §3.9, with the I85 hash and non-claims.
- **T5644 — ★ SST-85 certificates.** Entailment necessity on the v20 antichain, independence, labels; machine-readable and independently re-checked.
- **T5645 — ★ Derivation chain S1–S11.** S6 split three ways; each step cites its operation and test.
- **T5646 — ★ D-AX, D-AX-1F, D1 and D1-1F recomputation.**
- **T5647 — ★ Gate v20 and STRUCT85 matrix.** Rebuild with one status per cell, including the `CCDR_DIMENSIONAL_TRANSITION` rows (TT-1..TT-6 per reading).
- **T5648 — Gate v19 regression.**
- **T5649 — Full D-STRAT gate status.**
- **T5650 — HC firewall audit (AD-54).** No Stream T result edits HC or any HC-dependent node.
- **T5651 — Structural SM terminal matrix.**
- **T5652 — P1 CDT correspondence through transitions.** Only through proved maps between the CDT reduction structure and Stream T objects.
- **T5653 — P8 CST correspondence.**
- **T5654 — P9 CFS correspondence.**
- **T5655 — Proof-assistant preflight.** Check Lean 4 availability, version and mathlib/library support. Lean is a certificate checker only (AD-55); do not move production construction out of the registered Java operations. If installation is unavailable, record `BLOCKED_WITH_EXACT_REASON` and still emit checker-ready certificate sources/data.
- **T5656 — Formal certificate format and export.** Export from the registered operations, never from a parallel engine.
- **T5657 — Formal certificates: incidence.** Plücker identities, incidence implications, rank and nullity.
- **T5658 — Formal certificates: algebra.** Bracket and Jacobi tables, Peirce and idempotent identities, intertwiner identities.
- **T5659 — Formal certificates: Stream T.** Box criteria as polynomial inequalities, the codimension formula and the re-trigger identity, where feasible.
- **T5660 — Formalisation status table.** `PROVEN_FORMALLY_CHECKED` versus checked computational certificate versus not formalised (rule 23).
- **T5661 — Cross-branch common-core audit.**
- **T5662 — Physical-gate firewall.** 0/54 N-gates unless real tests are run.
- **T5663 — Adoption packet (AD-57).**
- **T5664 — Exports and independent re-propagation.**
- **T5665 — Non-claims, next tasks from T5681 and final structural report.**

### Block H — verification, reproducibility and delivery (T5666–T5680)

- **T5666 — Clean compile.** Offline Maven; exit code, versions, duration, warnings.
- **T5667 — Focused Maven tests.** Session 85 plus the Session 70–84 critical tests and the coverage manifest in one invocation; the same set as `reproduce85.sh`. Report each count separately.
- **T5668 — Independent finite checks.** `check_independent85.py`, covering Blocks B–G.
- **T5669 — Session 85 verifier.** `verify_session85.py --bundle`: ancestry/hygiene; preregistration ordering; exactly 170 task titles/IDs once; no ★ PARTIAL; one status per cell; complete reading table; HC firewall; no single-chart gauge verdict; three-column counting; AD-52 native-object audit (`U_a`,`M_ab` versus declared `Û_ab`); three-n accounting; no ambient-to-CCDR genericity upgrade; geometric quotient/integrability checks; full box-selector argmin tie sets; and moment-map equality-locus/A3 cross-check against the S83 rank-2 definition.
- **T5670 — Mutation tests.** A reading added after results; native `U_ab` fabricated; `n_enc`, `n_retrig`, `n_large` and `n_geom` conflated; `n=1` inferred from asynchrony; ambient matrix genericity promoted to model genericity; rank-changing distribution forced into one Grassmannian bundle; non-integrable `E_coll` declared a quotient manifold; a fold dictionary invented; a single-chart holonomy no-go; sites counted as families; a virtual index counted as a family number; external fibre functor/quiver vector/K-theory twist called native; a formalised assumption reported as proved; a ★ PARTIAL.
- **T5671 — Type and graph validation.** Zero violations or an exact list.
- **T5672 — No-hardcode and source audit.** File list generated from the operation registry (R7).
- **T5673 — Full Maven suite.** `NOT_RUN_RESOURCE_LIMIT`, with the exact limit, if not run.
- **T5674 — CI status.** CI_NOT_RUN — Co-Scientist cannot launch CI in this session.
- **T5675 — Telemetry.** Operations, graph counts, test totals and runtimes, with the source of every delta.
- **T5676 — Reproduction script.** `tools/session85/reproduce85.sh` from a clean checkout.
- **T5677 — Evidence manifest and hashes.**
- **T5678 — Bundle and history delivery.** `session85.bundle` (refs session80–85), verified after creation; patch and archives as fallback; exact fast-forward commands.
- **T5679 — Handoff.** First line states the verified bundle outcome; AD-57 NOT YET; S₃ frozen; HC unchanged; next pointer T5681.
- **T5680 — Independent final audit.** Exactly 170 tasks T5511–T5680; ★ tasks terminal; statuses match evidence; no SM-derived claim; no HC change; signed with the actual HEAD and tree.

---

## 5. REQUIRED DEPENDENCY ORDER

1. **Block A.** Merge, errata R1–R4, the AD file and all preregistrations (PR-I85, PR-T85, PR-CX85, PR-S85, PR-M85, PR-E85, PR-NUM-5, PR-SST-85, PR-GATE-20) come before any result.
2. **T5561 (U85-CX)** comes early: T5537, T5566–T5571, T5590, T5594 and T5606–T5613 depend on it.
3. **Block B internal order:**
   - T5526 → T5527 → T5528–T5535;
   - T5536 and T5537 after the selector and multiplicity tasks;
   - T5538 after T5531–T5537;
   - T5540 last.
4. **Blocks C, D, E and F** run in parallel after Block A and T5561:
   - T5587 waits for T5540;
   - T5609 waits for T5607;
   - T5627 comes before T5628.
5. **Block G** comes after the terminals T5540, T5579, T5596–T5598, T5614 and T5626–T5628:
   - R85 → counting → SST-85 → certificates → chain → D-AX → gate v20;
   - formal certificates T5655–T5660 come after the exports they check.
6. **Block H** comes last.

If a prerequisite fails, its dependants are `BLOCKED_WITH_EXACT_REASON` or `UNDERDETERMINED`.

---

## 6. IMPLEMENTATION REQUIREMENTS

### 6.1 Registered operations

Add registered operations for:

- **Stream T:** `transition-state-85`, `trigger-85`, `selector-85`, `eigmult-85`, `iso-box-85`, `retrigger-85`, `successor-85`, `collapse-glue-85`, `foldlink-85`, `stream-t-terminal-85`.
- **Block C:** `u85cx`, `moment-map-85`, `scheme-incidence-85`, `derived-tor-85`, `derived-descent-85`.
- **Block D:** `weights-85`, `tannaka-85`, `quiver-85`, `ktheory-85`, `chiral-kernel-85`, `specseq-85`, `iso-carrier-85`, `census-85`.
- **Block E:** `bundle-85`, `connection-85`, `holonomy-cx-85`, `chern-weil-85`, `bordism-85`, `selb-derived-85`.
- **Block F:** `theta-char-85`, `theta-z5-weyl-85`, `orbit-closure-85`.
- **Integration:** `sst85-certificate-85`, `gate-v20`, `struct85-matrix`, `formal-export-85`, `export-session85`.

Every operation must:

- be registered and visible through MathTool;
- use typed inputs and outputs;
- use exact rationals or number fields, with floating point only as a labelled diagnostic;
- record its conventions (k-convention, reading, compact form, twist);
- emit certificates;
- have positive and negative tests;
- be reachable from the typed graph;
- route through `CCDRFinitePathAlgebra` / builder chains.

### 6.2 Certificates

- **Stream T.**
  - Reading identifiers on every row.
  - Exact eigen-multiplicity certificates (gcd of the characteristic polynomial with its derivative; Sturm counts).
  - Polynomial-inequality certificates for the selector criteria.
  - Exact re-trigger identities.
  - Collapse-field transition functions.
- **Incidence and derived.** Ideals, Gröbner bases, primary components, free resolutions and Tor dimensions.
- **Moment maps.** μ in exact form, critical sets, stabilisers.
- **Matter.**
  - Weight tables and characters.
  - Category generators and relations, the fibre functor and the reconstructed group's Lie algebra.
  - Quiver presentations.
  - K-theory classes and index computations, with both kernels.
- **Gauge.** Trivialisations, transition matrices, cocycle checks, holonomy generators, closure dimensions, curvature data.
- **D-STRAT.** Normaliser generators, reflection-group order and degrees, orbit data.
- **Formal.** Proof-assistant source and checker log per certificate, with statement and hypotheses.

### 6.3 Source discipline

- Production builders must not contain:
  - SM content, the integer 3 as a target, a preferred n;
  - the Σ_SM list or A3;
  - a fold dictionary, a family symmetry or a chiral projection;
  - expected outputs.
- Predating texts are quoted with blob hashes and offsets, never paraphrased into stronger statements.
- Stream T readings are data (PR-T85), not code branches chosen after the results.

---

## 7. OUTPUT FILES

Produce at least:

```text
SESSION85_REPORT_T5511_PLUS.md
SESSION85_HANDOFF.md
docs/prompts/SESSION85_PROMPT_T5511-T5680.md
docs/audit/AUTHOR_DECISIONS_S85.json
docs/audit/SST85_TRANSITION_AND_RESIDUE_THEOREM.md
docs/audit/CCDR_DIMENSIONAL_TRANSITION_S85.md
docs/audit/ERRATA_S84_IN_S85.md
docs/audit/SELECTION_U85CX_S85.md
docs/audit/MATTER_CATEGORIES_S85.md
docs/audit/GAUGE_BUNDLES_S85.md
docs/audit/DSTRAT_CLOSURE_S85.md
docs/audit/FORMAL_CERTIFICATES_S85.md
docs/audit/TASK5511_PLUS_PREREGISTRATION_LEDGER.json
docs/audit/TASK5511_PLUS_I85_INVENTORY.json
docs/audit/TASK5511_PLUS_TRANSITION_READINGS.json
docs/audit/TASK5511_PLUS_U85CX.json
docs/audit/TASK5511_PLUS_RESIDUES.json
docs/audit/TASK5511_PLUS_FAMILY_CENSUS.json
docs/audit/TASK5511_PLUS_DSTRAT.json
docs/audit/TASK5511_PLUS_TYPED_GRAPH.json
docs/audit/TASK5511_PLUS_STRUCT85_MATRIX.json
docs/audit/TASK5511_PLUS_VERIFICATION_SUMMARY.json
formal/session85/                                     (proof-assistant sources and logs, or BLOCKED note)
tools/session85/check_independent85.py
tools/session85/verify_session85.py
tools/session85/reproduce85.sh
session85.bundle

```

### 7.1 Required report tables

1. Input state, merge and hygiene.
2. AD-52..AD-57.
3. Errata R1–R4 and R7.
4. I85 inventory and PR hashes.
5. Predating transition objects with quotes (C1, C2).
6. Stream T readings (PR-T85).
7. Trigger results (TT-1).
8. Selector results: covariance, box and ellipsoid criteria, OP19 per reading.
9. Multiplicity results: ambient/model-relative N-DEG genericity, N-THR, N-RETRIG, and separate n_enc / n_geom / n_large / N_events / n_peaks.
10. Block versus sequential selection, update readings and event-grouping assumptions.
11. Fibrewise successor quotient versus geometric quotient (TT-4), including integrability/regularity/metric conditions, and gluing (TT-5).
12. Fold-plane four-case table (TT-6).
13. Event-count versus dimension-count discriminator.
14. **Stream T terminal:** overall label, per-reading TT matrix, and the HC tension report.
15. The U85-CX census.
16. Moment-map inequality/equality locus (proved or refuted), exact comparison with the S83 rank-2 A3 criterion, and strata.
17. Scheme-theoretic and derived incidence; [SEL] over U85-CX.
18. Highest-weight and branching tables.
19. Tannakian reconstruction and quiver results.
20. K-theory, chiral kernels and spectral sequence.
21. ISO_CARRIER and S6.count / completeW / align.
22. Bundle, connection, holonomy, curvature and Chern–Weil.
23. Bordism and anomaly filters; SEL_B.
24. D-STRAT closure: k = 4, k = 5 Weyl group and orbits, closures.
25. Coordination matrix (§3.8) with outcomes.
26. R85 with three-column counting; SST-85 statement and certificates.
27. Derivation chain, gate v20 and the STRUCT85 matrix.
28. P1 / P7 / P8 / P9 deltas.
29. Formalisation status.
30. All 170 task verdicts.
31. Verification telemetry.
32. Frozen-input provenance: native versus external fibre functors, quiver vectors/stability, K-theory spaces/bundles/twists, compact forms and bordism structures.
33. Quotient hypotheses: distribution rank, integrability, leaf-space regularity/holonomy and quotient metric.
34. Limitations and next tasks from T5681.

### 7.2 Handoff first line

If the verified bundle is delivered:

> `HISTORY: session85.bundle VERIFIED (refs session80..85). The author must fast-forward ccdr-derivation-audit to the session85 ref. Do not upload a squashed snapshot (nine squashes so far).`

Otherwise, state exactly what is delivered. The handoff must also state: **HC unchanged (AD-54)**; the Stream T overall label; and any open tension.

---

## 8. TERMINAL ACCEPTANCE CRITERIA

Session 85 is complete only if all of the following hold:

1. Exactly 170 tasks, T5511–T5680, each with one verdict. No ★ task is `PARTIALLY_PROVEN`.
2. History is merged and restored, or the exact obstruction is given.
3. Every preregistration precedes every result. PR-T85 readings precede every Stream T result, and the per-reading n is recorded before the TT-6 / A3 comparison.
4. Errata R1–R4 are issued; X_GAUGE, P_KN_DEG, D0_EQ_M, F_ALIGN and SPINZ4 are relabelled; ISO_CARRIER is registered.
5. **Stream T** delivers:
   - TT-1..TT-6 per reading;
   - the ambient matrix-stratum codimension theorem and a separate model-relative genericity verdict;
   - full selector `argmin` sets, including ties;
   - re-trigger calculations distinguished from one-event geometric rank;
   - the three quantities `n_enc`, `n_geom`, `n_large` and separate `N_events` / `n_peaks` bookkeeping;
   - successor/patch-gluing results with distribution rank, integrability, quotient regularity and metric conditions;
   - the four-case fold-plane table under AD-41 strict;
   - one overall label.

   No Stream T result alters HC.
6. U85-CX is frozen, and refinement, ordering, mixed complexes and raw G_min k = 7 are each run on it or given an exact gap.
7. The moment-map triangle inequality and equality locus are proved or refuted with exact certificates; its equality locus is compared in both directions with the S83 native A3 condition. Derived incidence is computed and [SEL] carries a verdict over U85-CX. No expected equivalence is assumed.
8. The matter mathematics delivers highest-weight tables, Tannakian and quiver results, and K-theory with both chiral kernels, plus an ISO_CARRIER verdict. No three-dimensional object counts as a family without rule 21.
9. Gauge: the bundle and connection are built on multi-chart complexes, or an exact obstruction is given. No single-chart no-go (rule 20); no connection called a gauge field before rule 22 is met.
10. D-STRAT: the k = 4 ambiguity is resolved, and the k = 5 little Weyl group is computed natively, or exact blockers are given.
11. SST-85 is stated with Part I and Part II, three-column counting, certificates and non-claims.
12. The STRUCT85 matrix has one status per cell and is independently re-propagated.
13. Formal certificates are checked, or BLOCKED with checker-ready files, with the status table.
14. The top-level SM status is reported honestly; 0/54 N-gates unless real tests are run.
15. Focused Maven, independent Python, the verifier and the mutations have each run, and are reported separately.
16. A bundle or the exact fallback, a handoff and the next pointer T5681 are delivered.

---

## 9. FINAL RESPONSE FORMAT

The final response to the author must contain, in this order:

1. **Stream T verdict:** the overall label for `n_geom` (if defined), source-prescribed `k→k−1`, and reading-dependent alternatives; ambient versus model-relative genericity; selector `argmin` sets/ties; re-trigger results; separate `n_enc`, `n_geom`, `n_large`, `n_retrig`, `N_events` and `n_peaks`; TT-4 quotient regularity; per-reading summary and HC tension report.
2. TT-6 fold-plane outcome (four cases).
3. SST-85 statement: R85 against R84, with three-column counting.
4. [SEL] over U85-CX: moment maps and derived incidence.
5. Matter: Tannakian, quiver and K-theory outcomes; ISO_CARRIER; S6.count / completeW / align.
6. Gauge: bundle, connection, holonomy and Chern–Weil; bordism; SEL_B.
7. D-STRAT closure.
8. Formalisation status.
9. Errata issued.
10. Verification numbers: compile, Maven, Python, verifier, mutations.
11. Commit chain, bundle outcome and hygiene.
12. Questions for the author (AD-58 onward), each with a default.
13. Next pointer T5681.

END OF SESSION 85 PROMPT — T5511–T5680 (170 TASKS).