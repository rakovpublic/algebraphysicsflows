# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW

# SESSION 90 — 170-TASK DECISIVE FULL STRUCTURAL / ALGEBRAIC SM DERIVATION: THE UPDATE LAW, FRAME-FREE SPECTRAL SELECTION, NATIVE ORIENTATION, EDGE TRANSPORT AND A FRAME-FREE FAMILY CARRIER (SST-90)

| Item | Value |
|---|---|
| Allocation | **T6361–T6530, exactly 170 tasks** |
| Mode | structural/algebraic, implementation-first, terminal-theorem |
| Date | 19 December 2026 |
| Repository | `https://github.com/rakovpublic/algebraphysicsflows` |
| Branch | `ccdr-derivation-audit` |
| Task pointer | T6361 |
| Decision state | AD-92..97 **answered by the author** (§2.1). AD-87 answered. AD-76..86 and AD-88..91 keep their defaults. **AD-85 is still pending** and is recorded separately from AD-94. New: AD-98..103. Nothing is adopted (AD-97 NOT YET). |
| Governing policy | **STRICT** (AD-94). SPLIT_ALL is reported separately as the comparison. |
| Primary scope | P7 SM chain. The five bottlenecks B1–B5 plus provenance (§0). P1, P8 and P9 appear only through proved maps; D-STRAT is subordinate (AD-75). |

---

## 0. MISSION AND NON-NEGOTIABLE RULES

Session 89 ended with the following terminals:

| Layer | Label |
|---|---|
| STRICT (governing) | `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]` |
| SPLIT_ALL | `SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]` |
| LOCAL | `LOCAL_SM_DERIVED_OVER[B89_scoped + e_A1 + o]` (AD-92) |
| CASCADE | `SEQUENTIAL_CASCADE_CONDITIONAL[Q*]`, with Q* = {F_UPDATE, D_FOLD, H_UNIQUE, CLIFFOLD} |
| Orientation | `ORIENTATION_FREE_Z2` |
| X_GAUGE | `CONNECTION_NO_GO_SCOPED[label-edge fold transport]` |
| [FAM] | `UNDERDETERMINED[C_ext ∪ C_label]` |

The local SM is derived over an oriented A1 edge. Everything that *produces and coheres* such edges is still premise-supplied. **Session 90 attacks the premises in their order of blocking:**

| # | Bottleneck | Session 89 evidence | Session 90 target |
|---|---|---|---|
| B1 ★ | **No uniquely derived update law** | U-RESTRICT and U-RECOMPUTE differ on 1605/1605 comparisons; the next fold differs in 450; countermodel row 16235 | Define the updated state. Derive minimal source update axioms. Then exactly one of: **forced-update theorem** (uniqueness + frame covariance), or **no-uniqueness theorem** (a countermodel family U_λ satisfying every source-derived axiom with inequivalent next selectors), with the missing premise identified |
| B2 ★ | **A1 geometry exists, native selection does not** | 40/40 generic pairs give A1. DF-WITT uses a Gram–Schmidt Witt frame. History dependence: d3 28/84, d4 84/210. Locality is open. | Frame-free selection by spectral projectors and eigenspaces. Two-stage theorem: fold data ⇒ Π ⇒ A1. The three claims stay separate: generic / avoids the locus / canonical. |
| B3 ★ | **Orientation not generated** | No native cocycle or section. SRC and HT readings obstructed in 14 and 13 complexes. The cascade orients 81 labels, 73 consistently, and depends on the history order. | A native history order that is frame-invariant and cycle-compatible; or an orientation torsor / local system with a consistent-overlap theorem. Classify the flip's action on cells first. |
| B4 ★ | **No native connection** | Fold transport depends on the pair, has a projective Spin lift, and its holonomy is blocked | Polar transport with its singular locus (audit G6), σ/g-pairing transport, the EDGE-INTERTWINER torsor, and GPT's seven tests. Berry/Kato only with a native path. |
| B5 ★ | **Family carrier not frame-free** | Ext¹_h = 1, Ext¹_lc = 0. 20 histories → 10 labels; a frame change keeps 4/10. | A frame-free history carrier that keeps chronological order; then the module; then the equivariant index **with** a multiplicity theorem. |
| P | **Provenance of selection premises** | ORIENT is DECLARED, X_GAUGE a TRIVIAL_WITNESS, F_UPDATE / D_FOLD / H_UNIQUE PREMISE_SUPPLIED | A provenance column on every theorem row. No narrative upgrade over a declared, trivial or supplied object (rule 47). |

**The audit's structural lead (G7, to be proved or refuted, not assumed).** Under U-RESTRICT (compression P M P|_{im P}) and S-EIG-1, the first fold removes an eigenvector of M exactly. The second fold is therefore the next eigenvector, and the k-step plane is the spectral subspace E_{≤k}(M):
- frame-free;
- history-order-independent as a plane;
- failing only at eigenvalue ties.

So H_UNIQUE (per locality) and the history order both reduce to F_UPDATE. **B1 is the critical path, and B2/B3 inherit its outcome.**

U-RESTRICT must not be promoted because of this (AD-93, AD-97). The point is that a *forced-update theorem* would carry B2 and B3 with it, and a *no-uniqueness theorem* would show precisely what they lack.

**SST-90** is layered as in S89 (LOCAL, UPDATE, CASCADE, ORIENTATION, SELECTION, FIELD, FAMILY), with a provenance column, and STRICT as the governing terminal.

**A clean negative is decisive.** For example: "the hard core admits inequivalent updates U_λ; the next fold is not determined"; or "no frame-free orientation section exists; the chiral assignment is a local-system datum".

### 0.1 Hard-core invariants — do not alter

**The hard core** is the local, asynchronous, one-dimension-at-a-time k → k−1 reduction with χ_D^sat → 1. It remains a formal premise (AD-54). Session 90 asks what the hard core *forces* about the updated state; it never replaces or strengthens the rule.

**Multi-dimensional event readings** are reported separately (AD-59).

**Six quantities are kept separate:** n_enc, n_geom, n_large, n_retrig, N_events and n_peaks.

**Numerology firewall:** no rates, times, couplings, masses or cosmological numbers enter or leave Streams T and U. The 0/54 N-gates are unchanged.

**Nothing is adopted (AD-97 NOT YET):**
- not U-RESTRICT;
- not an orientation reading;
- not polar, σ or intertwiner transport;
- not a history-count family.

AD-47, 51, 57, 64, 65 and 70 also stay NOT YET, and the FSB stays `CONDITIONAL_ON_PRINCIPLE` (AD-60).

### 0.2 Implementation architecture

**Pipeline:** algebra → builder / registered operations → MathTool → typed flow. New typed objects:

| Object | Status before S90 |
|---|---|
| `TransitionState` (χ_k, U_a, ω_a, M_ab, I_k, G_k matching, fold address) | native |
| `CascadeState` (the updated state: complex / measure / covariance, §3.1) | to be defined from the source |
| `UpdateAxiom`, `UpdateLaw`, `UpdateFamily` (U_λ) | reading-labelled |
| `SpectralFlag` (E_{≤1} ⊂ E_{≤2} ⊂ … with tie locus) | computed |
| `FoldDictionary` (DF-WITT, DF-SPEC, …) | reading-labelled |
| `OrientationLocalSystem` (cocycle, torsor, sections) | computed |
| `EdgeTransport` (FOLD, POLAR, SIGMA, PAIRING, INTERTWINER) | candidate |
| `HistoryCarrier` (frame-free quotient keeping order) | to be constructed |
| `ProvenanceTag` ∈ {NATIVE, DERIVED, DECLARED, TRIVIAL_WITNESS, PREMISE_SUPPLIED, READING} | carried on every object |

**Requirements:**
- The edge is constructed by the cascade, never searched for.
- Statuses are computed from outcomes (rule 41).
- **No hardcoding** of SM content, the family count, coordinates, preferred frames, fold vectors, Witt-frame order, the target orientation, or the target update.
- Lean checks certificates (AD-55). Mathlib is optional, installed via `cos-install manual … --app ccdr-research-toolchain`; Lean core remains acceptable.

### 0.3 Status vocabulary

The S89 vocabulary is carried. New labels:

- **Update:**
  - `UPDATE_FORCED[axioms]`: unique and frame-covariant;
  - `UPDATE_UNDERDETERMINED[U_λ; axioms]`: a no-uniqueness theorem with a countermodel family;
  - `UPDATE_STATE_UNDEFINED[missing]`: the state itself is not fixed by the source.
- **Spectral:**
  - `SPECTRAL_FLAG[update]`;
  - `SPECTRAL_TIE[locus]`.
- **Selection claims** (rule 50), one label each:
  - `A1_GENERIC`;
  - `A1_AVOIDS_LOCUS[selector]`;
  - `A1_CANONICAL[selector]`.
- **Orientation:**
  - `ORIENTED_BY[native order]`;
  - `ORIENTATION_TORSOR[local system]`;
  - `ORIENTATION_FREE_Z2`.
  - Flip classes: `FLIP_ACTS_AS[cell permutation]`, `FLIP_IS_GAUGE`, `FLIP_IS_PHYSICAL`.
- **Transport:**
  - `TRANSPORT_DEFINED[domain]`;
  - `TRANSPORT_SINGULAR[locus]`;
  - `LINK_TORSOR[group]`;
  - `CONNECTION_CANDIDATE[passes 1..7]`;
  - `CONNECTION_NO_GO_SCOPED[construction]`.
- **Family:**
  - `CARRIER_FRAME_FREE`;
  - `CARRIER_FRAME_DEPENDENT[witness]`;
  - `INDEX_WITH_MULTIPLICITY[theorem]`;
  - `INDEX_ONLY`, which never counts as a family result.

No ★ task may end `PARTIALLY_PROVEN`.

### 0.4 Anti-laundering rules

Rules 1–46 are carried. New:

47. **Provenance is carried into the narrative.** Every report table row, L2 proof object, SST clause and diagram arrow states the provenance of each supporting object. A layer may not be stated above CONDITIONAL if it rests on a DECLARED, TRIVIAL_WITNESS or PREMISE_SUPPLIED object. A role being necessary in L2 is never evidence that the mechanism is generated.
48. **Diagram and narrative from verdicts.** Every diagram status, count and list in the report is generated from the task-verdict and evidence JSON. Literal status codes are forbidden. The verifier checks that each reported number equals its JSON.
49. **Update honesty.** An update law is native only if it follows from axioms that are each quoted from the predating texts (with blob) or derived. Choosing an update because it yields a frame-free plane, an A1 edge, A3 or the standard orientation is TARGET_SHAPED. U_λ countermodels must satisfy *every* source-derived axiom, not only the implemented candidate rules.
50. **Three selection claims stay separate:** generic pairs give A1; the actual selector avoids the exceptional locus; the actual selector is canonical and frame-free. Evidence for one is never reported as another.
51. **No singular transport counted.** A transport is evaluated only on its domain of definition. Its singular locus is classified and reported, including whether the native edges lie in it. Identity links and Hermitian-orthogonal edges never count as non-trivial connection data.
52. **Basis-free spectral objects.** Eigen-objects are reported as projectors or eigenspaces, with tie loci. Results that depend on an eigenvector sign, an eigenbasis or the Gram–Schmidt order are frame-dependent unless proved invariant.
53. **Orientation flip classified, not named.** The orientation flip is never called C, P, CP or relabelling until its action on the actual representation cells has been computed and compared with those operators.
54. **Index ≠ count.** An equivariant index enters a family statement only together with a vanishing or concentration theorem equating it with the multiplicity of the family representation. No integer is taken from a history or label count.

### 0.5 Do not repeat

Do not re-run any of the following, except as regression:
- the S89 L2 2²¹ search (re-run only if the pool changes);
- the S89 LOCAL orientation theorem and endpoint-cut tables;
- the S89 40-pair genericity sample;
- the S89 fold-reflection transport tests;
- the S88 EDGE-LEVI computation;
- the S86 closure enumeration;
- the S85/S86 Stream T reading tables;
- the k = 5 D-STRAT classification.

---

## 1. INPUT STATE, REPOSITORY PREFLIGHT AND PROVENANCE

### 1.1 Repository preflight

Re-fetch the branch head and record HEAD, parents, tree, runtime, operation and graph counts, and the pointer. Verify `session89.bundle`.

**Observed at prompt preparation:**
- Public HEAD `ef199e8a` "upd" (parent `90169fc3`): the **thirteenth squash**, and **not content-preserving** against S89-FINAL `86d1dc098` (94 files, +1/−177):
  - metadata: `.gitattributes` deleted, `pax_global_header` added, `.gitignore` −3, 88 mode changes;
  - **reverted to their S88 versions:** `CCDRFinitePathAlgebra.java` (the `CCDRFinitePathSession89Operations.register` line), `DAOModuleFlow.java` (−128) and `concrete-catalog.tsv` (−42).
  - Result: the eight Session89 classes are present, but the **42 S89 operations are unregistered** on the public tree.
- **S90-PREREG** is a two-parent merge of `ef199e8a` and `86d1dc098` that keeps the S89 tree. The verifier checks that every row of `tools/session89/ops89.tsv` is registered and that the coverage manifest passes on the merged tree.

**Session 89 bundle:**

| Commit | Hash |
|---|---|
| PREREG (merge of `4d529a4d` + `90169fc3`) | `f8a4fd3f` |
| FLOW | `b79de23f` |
| RESULTS | `2d63dbdd` |
| VERIFY | `45f4a075` |
| FINAL | `86d1dc098` |

Refs: session80–86, 88, 89. Session 87 is void (AD-86).

### 1.2 Session 89 baseline (audit reproduction at `86d1dc098`)

**Reproduction:**
- SHA256SUMS 5/5.
- zip == tree: 16946/16946.
- Focused `Session89CriticalDerivationTest` + coverage manifest: **7/0**.
- `check_independent89`: **27/27**.
- `verify_session89`: **12/12, mutants 22/22**.
- Reported: regression 140/0; Lean 4.15 core (HornKernel89 12, LocalSM89 5).
- The pre-existing `ConcreteAlgebrasTest#all1880…` NPE (line 516) is also present on S88.

**Results:**
- **LOCAL:**
  - endpoint cuts [1:−5] and [5:−1] in (X_x, X_y); dim l_c = 13 = 11 + 2 on 258/258 oriented edges;
  - reversal fixes 2 cells and exchanges 4;
  - the reversal-invariant cuts [1:1] and [1:−1] give 4 and 3 charges (non-SM);
  - anomalies vanish in both orientations.
- **Cascade:**
  - T1: S-FRAME is `TT_CONDITIONAL[frame]`; S-EIG-1 is `TT_FRAME_COVARIANT_LINE` (Cayley O(3), 88/88).
  - Degeneracy: SIMP3 has 2132 = 2122 simple + 8 multiplicity-2 + 2 multiplicity-3; BOX d3 84 = 56 + 28; d4 210 = 126 + 84.
  - T2: `UPDATE_UNDERDETERMINED`, with differences on 1605/1605, 450 changed next folds, countermodel row 16235.
  - T3: criterion 3458/3458.
  - T4: `HISTORY_PATH_DEPENDENT`: d3 84 = 35 unique / 21 order-only / 28 different plane; d4 210 = 70 / 56 / 84.
  - D_FOLD: DF-WITT is TARGET_SHAPED (Gram–Schmidt Witt frame; axis a ↦ f_a − σf_a).
  - Genericity: 40/40; the exceptional locus has codimension 8; N = L ∩ Π^⊥ is the colour piece.
  - Coherence: `CONDITIONAL[H_UNIQUE]`; NPU in 4/16 complexes.
- **Orientation:**
  - 129 edges / 258 oriented edges; native cocycle 0; line graph 350; H¹ rank 238; 17 components;
  - SRC obstructed in 14 complexes, HT in 13;
  - the cascade orients 81 labels, 73 consistently.
- **L2:** A minimum 5 (6 minimal sets); B minimum 6; compat minimum 5. New atoms: X_TENSOR_LORENTZ, F_UPDATE, ORIENT. Ablation 960 = 522 / 18 / 396 / 24.
- **Fields:**
  - τ is an involution; `TRANSPORT_CHOICE_DEPENDENT[pair twist]` 258/258; `PROJECTIVE_SPIN_LIFT[Z2]`; holonomy BLOCKED (94 triangles, 127 moved);
  - SEL_B^alg CONDITIONAL, ^Lorentz BLOCKED;
  - Higgs, Yukawa and doublet/triplet NOT_DERIVED;
  - S⁺ filtration 1/10/5.
- **Family:**
  - Ext¹_h(Q,N) = 1; Ext¹_lc = 0; C_label UNDERDETERMINED;
  - history carrier `NO_GO_SCOPED[frame dependent]` (20 → 10; a frame change keeps 4/10);
  - no common F; equivariant index OPEN;
  - Betti [1,1,1,2,2,2,2,2,1,1,1].
- **Comparator v2.1:**
  - EXACT: gauge root data, SM16, lattice, chirality, anomalies, orientation_assignment;
  - PARTIAL: SM15;
  - NOT_DERIVED: global group, Higgs, Yukawa, doublet/triplet, families.
- **OPEN:** T6253 locality, T6257 symbolic families, T6258 predating quotes, T6321 equivariant index, T6342 P1/P8/P9.

### 1.3 Audit findings binding on Session 90 (`Session89_audit.md`)

| ID | Finding | Required action |
|---|---|---|
| G1 | Public `ef199e8a` reverts the three S89 registration files | Two-parent merge keeping the S89 tree; registration check in the verifier (T6363, T6525) |
| G2 | Report writer: ablation printed 80/80/80/80 (true 522/18/396/24); Betti printed as degrees; Table 24 diagram labels misaligned with Java `ARROWS`, with literal statuses s[5], s[6], s[10], s[11] and "coherence → NPU/A3" DERIVED against T6242 | Erratum; rule 48; diagram from verdicts; narrative-evidence check (T6367, T6510, T6524) |
| G3 | The orientation classifier hashes cell-indexed rows (anomalies "sensitive", hypercharge "free") | Typed classifier (T6431) |
| G4 | Provenance (DECLARED / TRIVIAL_WITNESS / PREMISE_SUPPLIED) is absent from the narrative | Rule 47; provenance table (T6496–T6498) |
| G5 | The cascade demonstration uses one frozen TS89 plus DF-WITT in a Gram–Schmidt frame | General transition-state families (Blocks B–C) |
| G6 | Polar transport A = P_{Q_y}\|_{Q_x} vanishes on every native (real-fold / coordinate) edge, because L_y = N ⊕ σQ_x is Hermitian-orthogonal to Q_x. Native edges are the point a = ∞ of the neighbour family {a ∈ C*} ∪ {∞}. | Rule 51; singular-locus theorem (T6452); σ/pairing and intertwiner alternatives |
| G7 | U-RESTRICT + S-EIG-1 ⇒ spectral flag E_{≤k}(M) (proposed) | SPECTRAL-FLAG theorem (T6392–T6395), evaluated as a reading (AD-98) |

### 1.4 Required input files

- `SESSION89_REPORT_T6191_PLUS.md`, `SESSION89_HANDOFF.md`, `SST89_LAYERED_STRUCTURAL_SM_THEOREM.md`
- all `docs/audit/*_S89.md` and `docs/audit/TASK6191_PLUS_*.json`
- `Session89{Local,Cascade,Selection,Fields,Terminal,Export}.java`; `Session88{Clifford,Semantics,Family}.java`
- `tools/session89/*`
- **Stream T record:** `CASCADE_HISTORY_ROUTE_S83.md`, `CCDR_DIMENSIONAL_TRANSITION_S85.md`, `STREAM_T_PART_I_S86.md`, `CASCADE_DERIVATION_S89.md`
- `Session89_audit.md`
- the predating texts with blobs (CCDR v7.10 `6ed06504`; Synthesis v3.9 `9ac4bba1`). The author maintains the texts; Session 90 quotes them and does not amend them.

---

## 2. AUTHOR DECISIONS — SESSION 90

AD-1..AD-75 are carried: AD-41 strict; AD-47, 51, 57, 64, 65 and 70 NOT YET; AD-75 NO; AD-58 S-FRAME primary; AD-59 no grouping; AD-60 FSB conditional only; AD-61 projection ≠ connection; AD-62 listed OG⁺ bundles native. Store everything in `docs/audit/AUTHOR_DECISIONS_S90.json`.

### 2.1 Answered for Session 90 (binding)

| AD | Answer | Binding consequence |
|---|---|---|
| **AD-92** | **YES** | The LOCAL theorem is `LOCAL_SM_DERIVED_OVER[B89_scoped + e_A1 + o]`, with o one of the two orientations and reversal (e, o) ↦ (e, ō). Both orientations give the SM spectrum and anomaly cancellation, with different cell assignments. The datum o is never suppressed. |
| **AD-93** | **YES** | Q* = {F_UPDATE, D_FOLD, H_UNIQUE, CLIFFOLD} stays conditional. Pursue the forced-update theorem and the countermodel family in parallel. Counterexamples count only if they survive **every** source-derived condition. U-RESTRICT is not promoted. |
| **AD-94** | **STRICT governs** | STRICT is `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]` and governs; SPLIT_ALL is reported separately. **AD-85 is not thereby answered**: it stays pending and is recorded in its own entry. |
| **AD-95** | **YES** | The fold-reflection no-go stays. Investigate alternatives, polar transport first. A failure must name the missing structure. |
| **AD-96** | **YES** | Build a frame-free history carrier (keeping genuine chronological order) and its module before any equivariant index. The index needs a multiplicity theorem. |
| **AD-97** | **NOT YET** | No adoption of U-RESTRICT, an orientation reading, polar transport, or a history-count family. |

### 2.2 Pending (defaults apply)

| AD | Question | Default |
|---|---|---|
| AD-76 | X23a in B as the AD-2 definition | YES; report both variants |
| AD-77 | Yukawa requires a flow-produced scalar doublet | YES |
| AD-78 | General A1 transitivity theorem required | YES |
| AD-79 | L2 needs proof objects | YES |
| AD-80 | Imported results keep their source scope | YES |
| AD-81 | Direct sums excluded as family evidence | YES |
| AD-82 | U(1) normalisation from the native lattice | YES |
| AD-83 | BWB stays MODULO unless formalised | YES |
| AD-84 | DERIVED requires every output from B alone | YES |
| **AD-85** | Uniform alg/Lorentz split of every field atom | **PENDING, recorded separately.** The default YES governs only what SPLIT_ALL computes. The governing terminal is STRICT by AD-94, whatever the AD-85 answer. |
| AD-86 | Session 87 void | YES |
| AD-87 | Stream T reopened | **ANSWERED YES** (18 Dec) |
| AD-88 | Cascade arrow orients edges | evaluate as a reading |
| AD-89 | S-EIG-1 as a frame-covariant selector | evaluate as a reading; S-FRAME stays primary |
| AD-90 | X_TENSOR^alg in B | YES |
| AD-91 | Fold-reflection transport as a candidate | candidate only (now scoped no-go, AD-95) |

### 2.3 New for Session 90

| AD | Question | Default |
|---|---|---|
| **AD-98** | Evaluate SPECTRAL-FLAG (the k-step plane = E_{≤k}(M) under U-RESTRICT + S-EIG-1) as a reading? | **Evaluate as a reading.** It counts toward H_UNIQUE only if the update is UPDATE_FORCED. |
| **AD-99** | May a measure μ_k on the local complex enter `CascadeState` as a candidate object, with the pushforward (F_k)_#μ_k as an update candidate? | **Candidate only**, and only with a predating quote that supports a measure. Otherwise `UPDATE_STATE_UNDEFINED[measure]`. |
| **AD-100** | If no native orientation section exists, is `ORIENTATION_TORSOR[local system]` an acceptable LOCAL-layer form, with chiral assignments defined per trivialisation? | **YES as a terminal form**, provided consistency on overlaps is proved. Not an adoption. |
| **AD-101** | If the native edge isomorphisms form a torsor of the Levi centre (EDGE-INTERTWINER), may X_GAUGE be restated as "a centre-valued link field is required", replacing the scoped no-go by a precise residual? | **YES as a statement of the residual**, without adoption. |
| **AD-102** | Is DF-SPEC (a spectral fold dictionary from the transition form to L_x) a D_FOLD candidate subject to the TARGET_SHAPED audit? | **Candidate only**, frozen in PR-UPD90. |
| **AD-103** | Narrative-evidence verification (rule 48) as a session acceptance criterion: a report number that differs from its JSON fails the session | **YES** |

---

## 3. MATHEMATICAL TARGETS

### 3.1 Update law (Block B) — bottleneck B1

**(U-a) State.** Decide from the predating texts (quoted with blob) what X_{k−1} *is*:
- (i) a geometric complex;
- (ii) a measure μ_k on it;
- (iii) a covariance / transition form M_k;
- or a combination.

Record what each choice forces about M_{k−1}. If the texts fix none, the verdict is `UPDATE_STATE_UNDEFINED[missing]`, which is itself a decisive output.

**(U-b) Minimal update axioms.** Write the list A_src of conditions on any update that follow from the source and the hard core, each with a quote or a derivation:
- locality;
- one-direction removal;
- χ re-saturation;
- naturality under the native symmetry group (frame covariance);
- compatibility with G_k matching and the fold address;
- idempotence on already-folded directions;
- positivity.

No axiom may be motivated by a target.

**(U-c) Candidates against A_src.** Test U-NONE, U-RESTRICT, U-RECOMPUTE, U-ISO-RELAX and the pushforward (F_k)_#μ_k (AD-99). Give each its axiom profile.

**(U-d) Countermodel family.** Construct a one-parameter (or larger) family U_λ satisfying all of A_src, interpolating where possible between U-RESTRICT and U-RECOMPUTE, and for each λ compute:
- the next selector;
- the spectral flag;
- the plane;
- A1-ness;
- the orientation.

Report the λ-locus on which the outputs change.

**(U-e) Terminal.** Exactly one of:
- `UPDATE_FORCED[A_src]` (uniqueness proof plus frame covariance);
- `UPDATE_UNDERDETERMINED[U_λ; A_src]` (a no-uniqueness theorem naming the minimal extra premise that would force each candidate);
- `UPDATE_STATE_UNDEFINED`.

**(U-f) SPECTRAL-FLAG (AD-98).** Prove or refute: under U-RESTRICT + S-EIG-1 the k-step history yields the flag E_{≤1}(M) ⊂ E_{≤2}(M) ⊂ …, so that:
- the plane is frame-free;
- the plane is order-independent;
- the only failure is the tie locus λ_j = λ_{j+1}.

Determine which other U_λ preserve the flag.

### 3.2 Frame-free selection (Block C) — bottleneck B2

- Rewrite the selector and the cascade in **projector form**: rank-1 spectral projectors, full eigenspaces at degeneracies, and the symmetry forbidding a choice there (rule 52).
- **Two-stage theorem:**
  - Stage 1: admissible fold data ⇒ Π, which must be native and frame-independent.
  - Stage 2: Π ⇒ dim(L_x ∩ L_y) = 3, the existing geometric criterion.
- **D_FOLD reduction (audit G5).** DF-WITT leaves N = the span of the unfolded Witt directions, so D_FOLD is equivalent to a native choice of a 2-plane Q ⊂ L_x. Test DF-SPEC (AD-102) and any other candidate, with a TARGET_SHAPED audit.
- The three claims carry separate labels (rule 50).
- **Symbolic families** replace the frozen TS89, closing S89 T6257.
- **Locality:** a native vertex-to-region map or its exact obstruction (S89 T6253). If found, check H_UNIQUE across overlapping stars.

### 3.3 Orientation (Block D) — bottleneck B3

1. **Fix the classifier first (G3).** Classify every output by its typed value.
2. **Flip action on cells.** Compute the reversal's action on the 16 cells, as a permutation and with signs. Compare with C, P, CP and the A2 diagram automorphism. Label it `FLIP_ACTS_AS[...]` (rule 53).
3. **Native history order.** Take the eigenvalue order (under SPECTRAL-FLAG) or any other native order. Test frame invariance and cycle compatibility on all 17 components, and compute the induced cocycle.
4. **Torsor / local system.** If no section exists, construct the orientation local system and its monodromy. Prove whether physical chiral assignments are consistent on overlaps (AD-100).

### 3.4 Edge transport (Block E) — bottleneck B4

For an A1 edge put N = L_x ∩ L_y, Q_x = L_x ⊖ N, Q_y = L_y ⊖ N.

- **POLAR:** A_xy = P_{Q_y}|_{Q_x} and U_xy = A(A*A)^{−1/2}.
  - Prove the singular-locus theorem: native edges have L_y = N ⊕ σQ_x, so A = 0.
  - Parametrise the A1 neighbours with a fixed N and classify where A is invertible.
  - Run GPT's seven tests on the regular domain: (1) domain; (2) basis independence; (3) U_yx = U_xy^{−1}; (4) N fixed; (5) intertwining; (6) holonomy; (7) non-triviality.
- **SIGMA / PAIRING:** σ: Q_x → Q_y (antilinear) and g: Q_y ≅ Q_x^*. Determine the linear h-equivariant maps Q_x → Q_y they induce.
- **EDGE-INTERTWINER:** compute the space of h-equivariant isomorphisms between edge fibres (S⁺, N, Q). Prove or refute that it is a torsor of the Levi centre (AD-101). Compute the obstruction to a global section around the 94 triangles.
- **Berry/Kato:** only along a native path. Without one it is `BLOCKED[native path]`, with the dependence on B1 stated.
- **X_GAUGE terminal:** one of `CONNECTION_CANDIDATE`, `LINK_TORSOR[group]` (the residual stated) or `CONNECTION_NO_GO_SCOPED[...]`.

### 3.5 Family (Block F) — bottleneck B5

- **History category.** Objects are admissible fold histories over the pure-spinor carrier; morphisms are auxiliary-frame changes.
- Quotient **only** by the stabiliser of the auxiliary frame, keeping chronological order where it affects the result. Prove frame invariance, extending the S89 test that kept 4/10 labels.
- The associated module, with the gauge-algebra action.
- **Only then** the equivariant index (Atiyah–Bott / BWB, `MODULO` per AD-83), with a vanishing or concentration theorem (rule 54).
- **[FAM] terminal.** A family number may appear only as the output of that theorem.

### 3.6 SST-90 (Block G)

SST-90 states:
- the layer labels (LOCAL incl. o, UPDATE, CASCADE, ORIENTATION, SELECTION, FIELD, FAMILY), each with a provenance column;
- Q* and P* per variant;
- STRICT governing and SPLIT_ALL separately;
- comparator v2.2;
- non-claims.

The cascade-to-SM diagram is generated from the verdicts (rule 48). The terminal is evaluated by code.

---

## 4. TASK PLAN — EXACTLY 170 TASKS

| Block | Tasks | Count | Focus |
|---|---|---:|---|
| A | T6361–T6375 | 15 | Preflight, G1 merge, errata G1–G7, ADs, preregistration (PR-UPD90) |
| B | T6376–T6405 | 30 | **B1 update law:** state, axioms, candidates, U_λ, forced vs no-uniqueness, SPECTRAL-FLAG |
| C | T6406–T6430 | 25 | **B2 frame-free selection:** projectors, two-stage A1 theorem, D_FOLD reduction, symbolic families, locality |
| D | T6431–T6450 | 20 | **B3 orientation:** classifier, flip on cells, native order, cycles, local system |
| E | T6451–T6475 | 25 | **B4 edge transport:** polar + singular locus, σ/pairing, intertwiner torsor, seven tests, Berry/Kato gate |
| F | T6476–T6495 | 20 | **B5 family:** frame-free history carrier, module, index with multiplicity |
| G | T6496–T6520 | 25 | Provenance, SST-90, L1–L4, comparator v2.2, writer fix, diagram from verdicts, formal |
| H | T6521–T6530 | 10 | Verification (≥ S88 coverage, narrative evidence, registrations), delivery |
| **Total** | **T6361–T6530** | **170** | |

★ marks critical tasks, each with a terminal verdict, never `PARTIALLY_PROVEN`.

### Block A — preflight, merge, errata G1–G7, author decisions and preregistration (T6361–T6375)

- **T6361 — Branch and input snapshot.** Record HEAD, parents, tree, runtime, operation count, graph v24 counts and the pointer, machine-readably.
- **T6362 — Session 89 bundle verification.** Run `git bundle verify` and `list-heads`. Resolve `86d1dc098`, `45f4a075`, `2d63dbdd`, `b79de23f`, `f8a4fd3f` and refs session80–86 and 88.
- **T6363 — Merge restoring the S89 registrations (G1).** S90-PREREG is a two-parent merge of `ef199e8a` and `86d1dc098` that keeps the S89 tree:
  - restores `CCDRFinitePathAlgebra.java`, `DAOModuleFlow.java` (+128) and `concrete-catalog.tsv` (+42);
  - restores `.gitattributes`, the modes and the `.gitignore` lines;
  - removes `pax_global_header`.

  Record the thirteenth-squash diff (+1/−177, not content-preserving) machine-readably.
- **T6364 — Baseline reproduction.** On the merged tree: the focused S89 test plus the coverage manifest; `check_independent89` (27/27); `verify_session89` (12/12, 22/22). Compare with the public tree, where the coverage manifest is expected to fail.
- **T6365 — Errata G1, G4, G5.** `ERRATA_S89_IN_S90.md`:
  - G1: the upload reverted the registrations;
  - G4: the provenance table from `Session89Selection.java:80–82`, which the narrative omitted;
  - G5: the cascade demonstration is the frozen TS89 with DF-WITT in a Gram–Schmidt frame.

  The S89 record stays immutable.
- **T6366 — Errata G3, G6, G7.** - G3: the hash-based orientation classifier.
  - G6: polar transport is singular on native edges (audit computation; proved here in T6452).
  - G7: the SPECTRAL-FLAG proposal (to be decided in Block B).
- **T6367 — Erratum G2 (report writer).** `write_session89.py`:
  - line 96 counts the wrong column; the correct ablation is 522/18/396/24;
  - the Betti numbers were printed as degrees; correct: [1,1,1,2,2,2,2,2,1,1,1];
  - `DIAG_NAMES` does not match the Java `ARROWS`; statuses s[5], s[6], s[10] and s[11] are literals; s[7] is DERIVED against T6242.

  Issue corrected S89 tables in the erratum.
- **T6368 — AD file.** `AUTHOR_DECISIONS_S90.json`:
  - AD-92..97 ANSWERED, binding (§2.1);
  - AD-85 PENDING in its own entry, not inferred from AD-94;
  - AD-87 answered;
  - AD-76..91 defaults;
  - AD-98..103 defaults.
- **T6369 — ★ Freeze PR-STATE90.** Freeze the candidate state objects (complex, measure μ_k, covariance M_k) and the source-quote protocol. Freeze the candidate axiom list A_src, each axiom with its quote or derivation route, **before** any update comparison (rule 49).
- **T6370 — ★ Freeze PR-UPD90.** Freeze before any selector, edge, A3 or SM comparison:
  - the update candidates (U-NONE, U-RESTRICT, U-RECOMPUTE, U-ISO-RELAX, PUSHFORWARD);
  - the U_λ family definition;
  - the D_FOLD candidates (DF-WITT, DF-SPEC per AD-102, others);
  - the transition-state families and the frame actions.
- **T6371 — ★ Freeze PR-ORI90.** Freeze:
  - the typed orientation classifier;
  - the cell-action comparison operators (C, P, CP, A2 automorphism, relabelling);
  - the native-order candidates;
  - the cycle basis of the 17 components.
- **T6372 — ★ Freeze PR-TRN90.** Freeze the transport candidates (FOLD, POLAR, SIGMA, PAIRING, INTERTWINER), the seven tests, the metric and real structure used, and the edge and triangle sets.
- **T6373 — ★ Freeze PR-FAM90 and PR-GATE-25.** - PR-FAM90: the history-category definition, the auxiliary-frame group, and the rule for retaining order.
  - PR-GATE-25: the extended terminal truth table with the UPDATE, ORIENTATION and provenance columns.
- **T6374 — Task ledger and DAG.** 170 tasks, the stars, and an acyclic dependency graph.
- **T6375 — S90 preregistration commit.** No implementation code. It must contain the merge, the errata, the AD file, all PR files and the ledger.

### Block B — B1 — the update law: state, source axioms, countermodels, forced vs no-uniqueness, SPECTRAL-FLAG (T6376–T6405)

- **T6376 — ★ What is X_{k−1}?** Quote every predating passage (with blob and line) about the state after a fold: geometry, occupancy, measure, covariance, χ. Decide which of complex / measure / covariance the source fixes. If none, the verdict is `UPDATE_STATE_UNDEFINED[...]`.
- **T6377 — ★ `CascadeState` type.** Implement the typed state (complex plus optional μ_k plus M_k) with registered ops and certificates. Record the provenance tag of each component.
- **T6378 — ★ Measure candidate (AD-99).** Decide whether the source supports a measure μ_k on the local complex. Output: `CANDIDATE_SUPPORTED[quote]` or `UPDATE_STATE_UNDEFINED[measure]`.
- **T6379 — ★ Pushforward update.** Define F_k and (F_k)_#μ_k. Derive the induced covariance update. Prove or refute that it equals the compression P M P\|_{im P} (U-RESTRICT), and give the exact conditions (centring, which projection, the fold map's linearity).
- **T6380 — ★ Source axiom list A_src.** Each axiom with a quote or a derivation from the hard core:
  - locality;
  - one-direction removal;
  - χ re-saturation;
  - naturality under the native frame group;
  - compatibility with G_k and the fold address;
  - idempotence;
  - positivity.

  Axioms motivated by a target are TARGET_SHAPED and excluded.
- **T6381 — ★ Axiom consistency and independence.** For each axiom, give a model satisfying the others but not it, or prove it is implied. The minimal axiom basis.
- **T6382 — U-NONE profile.** Axiom profile and next-selector behaviour.
- **T6383 — ★ U-RESTRICT profile.** Axiom profile; frame covariance; whether it satisfies all of A_src. Never promoted (AD-93).
- **T6384 — ★ U-RECOMPUTE profile.** Axiom profile. Identify which axiom (if any) it violates, or whether it satisfies A_src as well.
- **T6385 — U-ISO-RELAX profile.** Axiom profile and next-selector behaviour.
- **T6386 — ★ PUSHFORWARD profile.** Axiom profile, conditional on T6378.
- **T6387 — ★ Frame covariance of every candidate.** Test under:
  - the rotated frame (3/5, 4/5);
  - Cayley O(3) samples;
  - the full native frame group symbolically.

  Frame-covariant means equivariant as an operator on `CascadeState`.
- **T6388 — ★ Countermodel family U_λ.** Construct a family satisfying every axiom in A_src, interpolating between U-RESTRICT and U-RECOMPUTE where possible (e.g. convex/geodesic interpolation of the covariance, or a λ-weighted re-centring). Prove that each U_λ satisfies A_src.
- **T6389 — ★ Certificates for U_λ ⊨ A_src.** Exact per-λ certificates on the rational sample λ ∈ {0, 1/4, 1/2, 3/4, 1}, plus a symbolic proof in λ.
- **T6390 — ★ λ-sweep.** For each λ and each transition-state family, compute:
  - next selector;
  - spectral flag;
  - plane;
  - A1-ness;
  - orientation.

  Give the λ-loci where they change, the count of changed next folds, and a witness.
- **T6391 — ★ Uniqueness attempt.** Attempt a proof that A_src forces a unique update (up to the native symmetry). Either complete it (`UPDATE_FORCED`), or give the exact step where it fails and the axiom whose absence is responsible.
- **T6392 — ★ SPECTRAL-FLAG theorem (AD-98).** Prove or refute: under U-RESTRICT + S-EIG-1, fold j selects the j-th eigenline of M_k, so the k-step history yields E_{≤1} ⊂ E_{≤2} ⊂ …. Symbolic proof for generic Hermitian/symmetric M, plus finite certificates on SIMP3 / BOX d3 / d4.
- **T6393 — ★ Tie locus of the flag.** The locus λ_j = λ_{j+1}: its codimension, and reconciliation with the S89 degeneracy counts (2132 = 2122 + 8 + 2; d3 56 + 28; d4 126 + 84). At a tie the flag step is an eigenspace with no native choice (`SPECTRAL_TIE`).
- **T6394 — ★ Which U_λ preserve the flag.** Characterise the updates under which the history yields a spectral flag. Is flag preservation equivalent to an axiom (e.g. 'the update commutes with the spectral projectors of M_k')? If that axiom is not in A_src, record it as the minimal extra premise.
- **T6395 — ★ U-RECOMPUTE in flag terms.** Re-explain the S89 1605/1605 and 450 discrepancies and countermodel row 16235: show where U-RECOMPUTE leaves the flag.
- **T6396 — Re-trigger under each candidate.** χ re-saturation and the domain on which the next fold is defined; the cases where the cascade stops.
- **T6397 — Cascade length and the six quantities.** n_enc, n_geom, n_large, n_retrig, N_events and n_peaks per update candidate, kept separate.
- **T6398 — Minimal extra premise per candidate.** For each candidate, the smallest premise beyond A_src that singles it out. This yields the precise F_UPDATE residual.
- **T6399 — Symbolic versus finite.** Mark which update statements are symbolic proofs and which are finite certificates, with scope.
- **T6400 — ★ UPDATE terminal.** Exactly one of:
  - `UPDATE_FORCED[A_src]`;
  - `UPDATE_UNDERDETERMINED[U_λ; A_src]` (with the minimal extra premise);
  - `UPDATE_STATE_UNDEFINED[missing]`.
- **T6401 — ★ H_UNIQUE per locality from the update.** Given T6400 and T6392, decide whether H_UNIQUE per locality is derived, conditional on the flag premise, or open. Cross-locality coherence is decided in Block C.
- **T6402 — MULTI_DIM readings.** Report every multi-dimensional event reading separately (AD-59); the plane dimension never counts as an event count (rule 43).
- **T6403 — Row-16235 countermodel re-certified.** Re-certify the S89 countermodel inside the U_λ framework.
- **T6404 — Lean certificate.** Finite certificate for the flag lemma on the sampled matrices (core Lean; Mathlib optional).
- **T6405 — Document.** `UPDATE_LAW_S90.md` with quotes, A_src, candidate profiles, U_λ and the terminal.

### Block C — B2 — frame-free selection: projectors, two-stage A1 theorem, D_FOLD reduction, locality (T6406–T6430)

- **T6406 — ★ Projector-form selector.** Rewrite S-EIG-1 as a rank-1 spectral projector. Prove equivariance under the native frame group (rule 52).
- **T6407 — ★ Degenerate eigenspaces.** At multiplicity m > 1, report the eigenspace and the stabiliser symmetry forbidding a choice: `TT_DEGENERATE[m]` with that symmetry.
- **T6408 — ★ Two-fold plane as a projector object.** The plane is the range of a rank-2 projector built from successive selections. Prove basis independence, or exhibit the basis dependence.
- **T6409 — ★ Stage 1: fold data ⇒ Π.** Decide whether some native map sends the (box-axis) fold data to a real 2-plane Π ⊂ V. Every candidate is a D_FOLD.
- **T6410 — ★ D_FOLD reduction theorem (G5).** Prove that DF-WITT yields N = the span of the unfolded Witt directions. Prove that, generally, a D_FOLD giving an A1 edge at x is equivalent to a choice of a 2-plane Q ⊂ L_x, i.e. a point of Gr(2, L_x) up to the fold-plane data. State exactly what native datum would select Q.
- **T6411 — ★ DF-SPEC candidate (AD-102).** Define a spectral fold dictionary (a Hermitian transition form on L_x built from native data, or the exact obstruction to defining one). Evaluate it on the transition-state families.
- **T6412 — ★ TARGET_SHAPED audit.** Audit DF-WITT, DF-SPEC and any other D_FOLD candidate: defined from x alone? equivariant without a frame? chosen for its output? The verdict per candidate.
- **T6413 — ★ Stage 2: Π ⇒ A1.** Reuse the S83/S89 criterion (dim L_x ∩ L_y = 3 iff Π ∩ L_x = 0) symbolically, with the exceptional locus and its codimension.
- **T6414 — ★ Claim 1 — `A1_GENERIC`.** A symbolic genericity proof for orthogonal pairs, replacing the 40/40 sample.
- **T6415 — ★ Claim 2 — `A1_AVOIDS_LOCUS[selector]`.** For each selector/D_FOLD candidate, decide whether the selected Π avoids the exceptional locus on the whole domain.
- **T6416 — ★ Claim 3 — `A1_CANONICAL[selector]`.** For each candidate, decide whether the selected Π (hence the edge) is canonical and frame-free. Evidence for claims 1–2 is never reused (rule 50).
- **T6417 — Symbolic transition-state families.** Replace the frozen TS89 by parametrised families. Close S89 T6257.
- **T6418 — History dependence in projector form.** Re-run d3 (84) and d4 (210) with planes as projectors. How many of the 28 / 84 'different plane' cases persist under each update candidate?
- **T6419 — ★ Locality.** A native vertex-to-region map, or its exact obstruction (closing S89 T6253).
- **T6420 — ★ H_UNIQUE across overlapping stars.** Given T6419 and T6401, decide whether neighbouring localities share a plane: `HISTORY_UNIQUE`, `HISTORY_CONVERGENT[scope]` or `HISTORY_PATH_DEPENDENT[witness]`.
- **T6421 — Coherence ⇒ NPU / A3.** Re-evaluate with the T6420 result; NPU per complex (S89: 4/16).
- **T6422 — CASCADE terminal re-evaluated.** `SEQUENTIAL_CASCADE_DERIVED`, `SEQUENTIAL_CASCADE_CONDITIONAL[Q*_90]` or `SEQUENTIAL_RULE_ONLY`, with each element of Q*_90 tagged with its provenance.
- **T6423 — Q*_90 minimality.** Show that removing any element breaks the cascade route (computed, rule 41).
- **T6424 — Sequential versus simultaneous.** Rule 43 check, with the S-BLOCK comparison kept separate.
- **T6425 — Colour piece as the unfolded complement.** An algebraic statement and proof of N = L_x ∩ Π^⊥ = the complement of the folded directions in L_x, without SM labels.
- **T6426 — Frame-change tests.** Rotated frame, Cayley O(3), and U(5) acting on L_x: the effect on the selector, Π, N and the edge for each candidate.
- **T6427 — Predating quotes.** Quote with blobs for every cascade premise (closing S89 T6258).
- **T6428 — The six quantities.** Per selection route, kept separate.
- **T6429 — ★ SELECTION/CASCADE terminal.** Combine T6400, T6416, T6420 and T6422 into one label, with provenance.
- **T6430 — Document.** `FRAME_FREE_SELECTION_S90.md`.

### Block D — B3 — orientation: typed classifier, flip on cells, native order, cycles, local system (T6431–T6450)

- **T6431 — ★ Typed orientation classifier (G3).** Classify every output by its typed value (multiset, per-cell assignment, scalar), never by row hashes. Re-run on S89 outputs and list the corrections (anomalies, hypercharge).
- **T6432 — ★ Flip action on cells.** Compute the reversal (e, o) ↦ (e, ō) on the 16 cells of S⁺: the permutation, and signs and phases where defined.
- **T6433 — ★ Compare with named operators (rule 53).** Compare the flip with C, P, CP, the A2 diagram automorphism and the S88 standard/flipped relabelling. Label it `FLIP_ACTS_AS[...]`.
- **T6434 — ★ Gauge or physical?** State and test a criterion: the flip is gauge iff some element of the native symmetry group fixing the unoriented edge realises it on cells while preserving every typed observable. Label it `FLIP_IS_GAUGE` or `FLIP_IS_PHYSICAL`.
- **T6435 — ★ Native history-order candidates.** The eigenvalue order of the spectral flag (T6392), the cascade arrow (AD-88), and any other native order. Give the provenance of each.
- **T6436 — ★ Frame invariance of each order.** Test under the native frame group. Coordinate or Gram–Schmidt indices fail by rule 52.
- **T6437 — ★ Cycle compatibility.** On the 17 components (line graph 350, H¹ rank 238), compute the cocycle induced by each order and whether it is a coboundary.
- **T6438 — ★ Orientation from SPECTRAL-FLAG.** Conditional on T6400: if the flag is native, does λ₁ < λ₂ orient every edge it produces, and consistently?
- **T6439 — ★ Orientation local system.** Construct the Z₂ local system on the edge complex and its monodromy representation; list the nontrivial classes.
- **T6440 — ★ Overlap consistency (AD-100).** Prove or refute that chiral assignments defined per trivialisation agree on overlaps, using the typed observables of T6431.
- **T6441 — SRC/HT obstructions as monodromy.** Re-express the S89 odd-holonomy obstructions (14 and 13 complexes) as monodromy classes.
- **T6442 — Cascade 81/73.** Explain the 8 inconsistent cascade-oriented labels in terms of T6437/T6439.
- **T6443 — Orientation datum on every output.** Rule 42 check over all LOCAL and comparator outputs.
- **T6444 — Comparator per trivialisation.** orientation_assignment per trivialisation, with its overlap behaviour.
- **T6445 — ORIENT provenance test.** Can ORIENT move from DECLARED to DERIVED or to READING? Record the result; no upgrade without T6449.
- **T6446 — One-fold chirality parity.** Relate the orientation to the even-length rule (S83 T5215).
- **T6447 — Reversal in the normaliser.** Re-certify the Spin(10) normaliser element realising the reversal on the Levi; record its action on cells.
- **T6448 — Lean certificate.** Finite cocycle/coboundary certificates.
- **T6449 — ★ ORIENTATION terminal.** One of:
  - `ORIENTED_BY[native order]`;
  - `ORIENTATION_TORSOR[local system]` (with T6440);
  - `ORIENTATION_FREE_Z2`;

  plus the flip label.
- **T6450 — Document.** `ORIENTATION_S90.md`.

### Block E — B4 — edge transport: polar + singular locus, σ / pairing, intertwiner torsor, seven tests (T6451–T6475)

- **T6451 — ★ Basis-free edge fibres.** Implement N = L_x ∩ L_y, Q_x = L_x ⊖ N and Q_y = L_y ⊖ N as projectors, with the Hermitian structure from σ recorded as a datum.
- **T6452 — ★ Polar singular-locus theorem (G6).** Prove: if y = r_m r_n x with real m, n (the cascade route), or y is a coordinate/Fock neighbour, then L_y = N ⊕ σQ_x, Q_y ⊥_h Q_x and A_xy = 0. Certify on all 129 U86-BLD edges.
- **T6453 — ★ Neighbour family with fixed N.** Parametrise the same-family maximal isotropic L_y ⊃ N with L_x ∩ L_y = N as {a ∈ C*} ∪ {∞} (or the general form). Locate the native edges (expected: a = ∞). Compute det A as a function of the parameter.
- **T6454 — ★ Polar tests 1–2 (regular domain).** (1) Domain of definition. (2) Independence of auxiliary bases.
- **T6455 — ★ Polar tests 3–4.** (3) U_yx = U_xy^{−1}. (4) N fixed when extended by the identity.
- **T6456 — ★ Polar test 5.** Intertwining of the graded and gauge (Levi) actions.
- **T6457 — ★ Polar test 6.** Holonomy around cycles of regular edges. If no native cycle lies in the regular domain, the result is `BLOCKED[no native cycle]`.
- **T6458 — ★ Polar test 7.** Non-triviality: rule 51 (identity and singular links excluded).
- **T6459 — ★ POLAR terminal.** `TRANSPORT_SINGULAR[native edges]` plus the regular-domain verdict, or a candidate label.
- **T6460 — ★ SIGMA transport.** σ: Q_x → Q_y antilinear. The induced linear maps (σ composed with a native antilinear structure on Q_x, if any); equivariance.
- **T6461 — ★ PAIRING transport.** g: Q_y ≅ Q_x^*. With the SU(2) invariant ε on Q_x, the induced Q_x → Q_y. Record its dependence on a choice in Λ²Q_x.
- **T6462 — ★ EDGE-INTERTWINER.** Compute Hom_h(Q_x, Q_y), Hom_h(N, N) and Hom_h(S⁺_x, S⁺_y) for the edge Levi h; their dimensions and invertible loci.
- **T6463 — ★ Torsor theorem (AD-101).** Prove or refute: the invertible h-equivariant edge isomorphisms form a torsor of the Levi centre (or of a stated group). Identify the group by computation.
- **T6464 — ★ Global section obstruction.** Around the 94 triangles, the obstruction to choosing torsor elements with trivial holonomy, as a cohomology class.
- **T6465 — ★ Seven tests for SIGMA / PAIRING / INTERTWINER.** Run GPT's tests 1–7 per candidate, using one table.
- **T6466 — Berry/Kato gate.** `BLOCKED[native path]` unless a native path between successive states exists (it depends on T6400). If it exists, compute the tautological connection and its curvature.
- **T6467 — S⁺ transport.** The transport on the full spinor fibre for each surviving candidate.
- **T6468 — Relation to τ.** Compare each candidate with the fold-reflection τ and its projective lift (S89).
- **T6469 — ★ X_GAUGE terminal.** One of:
  - `CONNECTION_CANDIDATE[passes 1..7]`;
  - `LINK_TORSOR[group]` (residual: a group-valued link field must be supplied);
  - `CONNECTION_NO_GO_SCOPED[...]`.

  Never above CONDITIONAL under rule 47.
- **T6470 — SEL_B under STRICT.** Alg/Lorentz components under STRICT (governing) and SPLIT_ALL (separate).
- **T6471 — Higgs candidate.** Q as an edge-supported field: scalar type or not. NOT_DERIVED unless proved.
- **T6472 — Yukawa and doublet/triplet.** Status with AD-77.
- **T6473 — X_TENSOR^Lorentz.** BLOCKED with the exact reason, or better.
- **T6474 — FIELD terminal.** Combine T6469–T6473.
- **T6475 — Document.** `EDGE_TRANSPORT_S90.md`.

### Block F — B5 — family: frame-free history carrier, module, index with multiplicity (T6476–T6495)

- **T6476 — ★ History category.** Objects: admissible fold histories over the pure-spinor carrier (from Blocks B–C). Morphisms: auxiliary-frame changes. Implement as typed objects.
- **T6477 — ★ Auxiliary-frame group.** Identify the stabiliser group acting on auxiliary frames (Witt frames, box frames), separating it from physical symmetries.
- **T6478 — ★ Order retention.** Decide where chronological order affects results: S89 order-only classes, d3 21 / d4 56. Keep the order exactly there.
- **T6479 — ★ Quotient construction.** Quotient the history category by the auxiliary-frame group only; prove the quotient is well-defined.
- **T6480 — ★ Frame invariance.** Prove frame invariance of the carrier, against the S89 frame test (kept 4/10).
- **T6481 — ★ CARRIER terminal.** `CARRIER_FRAME_FREE` or `CARRIER_FRAME_DEPENDENT[witness]`.
- **T6482 — ★ Associated module.** The module over the carrier. Gated on T6481.
- **T6483 — ★ Gauge-algebra action.** A well-defined action of the edge Levi / gauge algebra on the module.
- **T6484 — Ext¹ reconciliation.** Relate the module to Ext¹_h(Q,N) = 1 and Ext¹_lc = 0.
- **T6485 — C_label.** Resolve or re-scope C_label under the carrier.
- **T6486 — ★ Equivariant index (gated, AD-96).** Compute the index only if T6481 = FRAME_FREE and T6483 holds; otherwise `BLOCKED_WITH_EXACT_REASON`.
- **T6487 — ★ Multiplicity theorem.** A vanishing/concentration theorem equating the index with the multiplicity of the family representation, or its failure (rule 54).
- **T6488 — ★ Index label.** `INDEX_WITH_MULTIPLICITY[theorem]` or `INDEX_ONLY`.
- **T6489 — Common F.** A common family module across edges, or its obstruction.
- **T6490 — No-count scan.** Verifier scan: no integer family count from histories, labels or literals (rules 38, 46, 54).
- **T6491 — BWB.** MODULO per AD-83, with its scope.
- **T6492 — Filtration and Betti.** Reuse the S⁺ filtration 1/10/5 and Betti [1,1,1,2,2,2,2,2,1,1,1] only as checks.
- **T6493 — Kostant H¹.** Status.
- **T6494 — ★ [FAM] terminal.** One label. A family number appears only as the output of T6487.
- **T6495 — Document.** `FAMILY_CARRIER_S90.md`.

### Block G — provenance, SST-90, L1–L4, comparator v2.2, writer fix, formalisation (T6496–T6520)

- **T6496 — Provenance tag.** Implement `ProvenanceTag` and propagate it through every flow object.
- **T6497 — Provenance table.** All P*, Q* and B atoms, with role and provenance, updated by the S90 results (G4).
- **T6498 — Rule-47 enforcement.** A code check that no layer label exceeds CONDITIONAL over a DECLARED, TRIVIAL_WITNESS or PREMISE_SUPPLIED support.
- **T6499 — M90 semantics.** M89 plus `CascadeState`, `UpdateLaw`, `OrientationLocalSystem` and `EdgeTransport`, so that the new clauses are interpretable.
- **T6500 — L1–L4 re-run.** Variants A and B on U_PM90 (pool changes only through the S90 results).
- **T6501 — L2 proof objects with provenance.** One per minimal set; each atom carries its provenance tag.
- **T6502 — Computed ablation.** Rule 41; the counts are reported from JSON (rule 48).
- **T6503 — ★ Comparator v2.2.** Orientation-aware, per trivialisation (T6444), with typed classification (T6431).
- **T6504 — ★ STRICT terminal (governing, AD-94).** Evaluated by code.
- **T6505 — ★ SPLIT_ALL, separately; AD-85 record.** Evaluate SPLIT_ALL under the AD-85 default. Record that AD-85 is still pending and distinct from AD-94.
- **T6506 — ★ SST-90 statement.** The layer labels (LOCAL with o, UPDATE, CASCADE, ORIENTATION, SELECTION, FIELD, FAMILY), each with provenance; Q*_90 and P*; non-claims.
- **T6507 — ★ SST-90 terminal and gate v25.** Evaluate by code over the extended truth table, with all synthetic terminals reachable.
- **T6508 — R90 ledger.** Derived / conditional / open, with provenance.
- **T6509 — Non-claims.** An explicit list, including every AD-97 item.
- **T6510 — Writer fix (G2, rule 48).** The S90 writer generates every table, count and diagram status from JSON. No literal statuses. Unit tests on the S89 inputs reproduce the corrected tables of T6367.
- **T6511 — Narrative-evidence map.** Each reported number is mapped to its JSON path, for the verifier.
- **T6512 — S89 OPEN items.** Close or re-label T6253, T6257, T6258, T6321 and T6342 with exact reasons.
- **T6513 — P1/P8/P9.** Only through proved maps (T6342).
- **T6514 — Lean / Mathlib.** Attempt the Mathlib install via `cos-install manual`; otherwise core Lean, recorded.
- **T6515 — Lean certificates.** Flag lemma, cocycle, torsor dimension, L2 kernels.
- **T6516 — Negative controls.** Each formal file has a negative control that fails.
- **T6517 — STRUCT90.** The structural summary object.
- **T6518 — Cascade-to-SM diagram.** Arrows from state, update, flag, selector, D_FOLD, edge, orientation, LOCAL, transport and family, with statuses taken only from the T-verdicts.
- **T6519 — Next-step ledger.** The residual premises ranked by how much they block, from T6531.
- **T6520 — Document.** `SST90_LAYERED_STRUCTURAL_SM_THEOREM.md`.

### Block H — verification, reproducibility and delivery (T6521–T6530)

- **T6521 — Focused Maven.** `Session90CriticalDerivationTest` plus the coverage manifest, on the merged tree.
- **T6522 — Regression.** S70–S90 suites, reported separately; the pre-existing failures listed.
- **T6523 — Independent checks.** `check_independent90.py`: independent recomputation of the flag lemma, the U_λ sweep, the polar singular locus, the torsor dimension, the cocycle classes and the corrected S89 counts.
- **T6524 — Verifier.** `verify_session90.py` with at least 29 checks (S88 coverage), including:
  - narrative-evidence (every report number = JSON, AD-103);
  - diagram-from-verdicts;
  - the provenance rule;
  - the no-literal scan.

  Mutation testing over these checks.
- **T6525 — Registration check (G1).** Every op in `ops89.tsv` and `ops90.tsv` is registered, MathTool-visible and in the catalogue on the delivered tree.
- **T6526 — Pre-existing NPE.** Diagnose `ConcreteAlgebrasTest#all1880…` (line 516), and fix it or document it as a pre-existing failure.
- **T6527 — Reproduce script.** `reproduce90.sh`.
- **T6528 — Bundle.** `session90.bundle` with refs session80–86, 88, 89 and 90.
- **T6529 — Zip and checksums.** `git archive` zip; zip == tree; SHA256SUMS.
- **T6530 — Report and handoff.** `SESSION90_REPORT_T6361_PLUS.md` and `SESSION90_HANDOFF.md`, generated by the fixed writer; next pointer T6531.

---

## 5. REQUIRED DEPENDENCY ORDER

1. **Block A first.** PR-STATE90 and PR-UPD90 precede every update, selector, edge, A3 or SM comparison (rules 45, 49).
2. **Block B:**
   - T6376–T6380 (state, measure, axioms) precede T6382–T6391.
   - T6388–T6390 (U_λ) precede T6391.
   - T6392–T6395 (flag) may run in parallel with the profiles.
   - T6400 (UPDATE terminal) comes after T6391 and T6394.
   - T6401 uses T6400 and T6392.
3. **Block C:**
   - T6406–T6408 use T6392.
   - T6410–T6412 (D_FOLD) precede T6415 and T6416.
   - T6419 precedes T6420.
   - T6422 uses T6400, T6416 and T6420.
   - T6429 comes last.
4. **Block D:** T6431 comes first. T6432–T6434 precede T6440. T6438 uses T6400. T6449 comes last.
5. **Block E:** T6451 comes first. T6452–T6453 precede the polar tests. T6466 uses T6400. T6469 comes after T6459 and T6465.
6. **Block F:** T6476–T6481 precede T6482. T6486 is gated on T6481 and T6483 (AD-96).
7. **Block G:** T6503–T6507 come after T6400, T6429, T6449, T6469 and T6494. T6510 precedes the report.
8. **Block H comes last.**

If a prerequisite fails, its dependants are `BLOCKED_WITH_EXACT_REASON` or `UNDERDETERMINED`.

---

## 6. IMPLEMENTATION REQUIREMENTS

### 6.1 Registered operations

Every operation named in Blocks B–G is registered, MathTool-visible, typed, exact (rational / Gaussian-rational, or algebraic with certificates), certificate-emitting, tested positively and negatively, and reachable from the typed graph.

**Inputs:**
- Update operations take a `CascadeState` and a frozen candidate id or λ.
- Transport operations take an edge and a frozen candidate id.
- None takes a target plane, edge, orientation, A3 flag or family count.

### 6.2 Certificates

| Area | Certificate |
|---|---|
| State / update | quotes with blobs, axiom models, per-candidate axiom profiles, U_λ certificates, λ-sweep tables, the uniqueness proof or its failure step |
| Flag | eigen-projectors, tie loci, flag-preservation criterion |
| Selection | projectors, D_FOLD audit rows, exceptional-locus data, the three claim labels |
| Orientation | cell permutations, cocycles, monodromy, overlap checks |
| Transport | det A loci, transport matrices, Hom_h dimensions, torsor group, obstruction classes, the seven-test table |
| Family | history-category data, quotient, invariance, module, index, multiplicity theorem or its failure |
| Provenance | a tag on every row; the rule-47 check output |

### 6.3 Source discipline

- No hardcoded SM content, family count, coordinates, frames, Witt-frame order, fold vectors, orientation or target update.
- Declared values are read from the semantics (rule 46).
- Predating texts are quoted with blobs; the author maintains them, and S90 does not amend them.
- The zip comes from `git archive`.

---

## 7. OUTPUT FILES

```text
SESSION90_REPORT_T6361_PLUS.md
SESSION90_HANDOFF.md
docs/prompts/SESSION90_PROMPT_T6361-T6530.md
docs/audit/AUTHOR_DECISIONS_S90.json
docs/audit/ERRATA_S89_IN_S90.md
docs/audit/UPDATE_LAW_S90.md
docs/audit/FRAME_FREE_SELECTION_S90.md
docs/audit/ORIENTATION_S90.md
docs/audit/EDGE_TRANSPORT_S90.md
docs/audit/FAMILY_CARRIER_S90.md
docs/audit/SST90_LAYERED_STRUCTURAL_SM_THEOREM.md
docs/audit/PROVENANCE_S90.md
docs/audit/TASK6361_PLUS_*.json   (prereg, state/axioms, U_lambda, flag, selection, orientation, transport, family, L1-L4, ablation, comparator, typed graph, STRUCT90, narrative map, verification)
formal/session90/
tools/session90/{check_independent90.py, verify_session90.py, write_session90.py, reproduce90.sh, ops90.tsv}
session90.bundle
algebraphysicsflows_session90_source.zip   (git archive; zip == tree)
```

### 7.1 Required report tables

All tables are generated from JSON (rule 48).

1. Input state, the merge, the G1 restoration.
2. AD-92..97 (answered), AD-85 (pending, separate), AD-76..91 and AD-98..103: answers/defaults and compliance.
3. Errata G1–G7, with the corrected S89 tables.
4. State: quotes and the decided state object.
5. A_src: axioms, quotes, independence models.
6. Update candidates × axiom profile × frame covariance.
7. U_λ: certificates and λ-sweep.
8. **UPDATE terminal**, with the minimal extra premise.
9. SPECTRAL-FLAG: theorem, tie locus, flag-preserving updates.
10. Projector selector and degeneracies.
11. D_FOLD reduction, DF-SPEC, TARGET_SHAPED audit.
12. The three selection claims (generic / avoids locus / canonical).
13. Locality and H_UNIQUE.
14. **CASCADE / SELECTION terminal**, with Q*_90 and provenance.
15. The typed orientation classifier and its corrections.
16. Flip action on cells and comparison with named operators.
17. Native orders, cycles, cocycles, local system, overlap consistency.
18. **ORIENTATION terminal.**
19. Polar transport: singular-locus theorem, neighbour family, det A.
20. SIGMA / PAIRING / INTERTWINER: Hom_h, torsor group, obstruction.
21. The seven-test table across all transport candidates.
22. **X_GAUGE and FIELD terminals.**
23. History category, quotient, frame invariance (**CARRIER terminal**).
24. Module, index, multiplicity, **[FAM] terminal**.
25. Provenance table (all atoms).
26. L1–L4 for variants A/B; computed ablation.
27. Comparator v2.2.
28. **SST-90 statement; STRICT terminal (governing); SPLIT_ALL (separate).**
29. R90, gate v25, STRUCT90.
30. Cascade-to-SM diagram (statuses from verdicts).
31. Formalisation.
32. All 170 verdicts.
33. Verification telemetry, including the narrative-evidence and registration checks.
34. Limitations and next tasks from T6531.

### 7.2 Handoff first line

If verified:

> `HISTORY: session90.bundle VERIFIED (refs session80..86, session88..90; Session87 void per AD-86). The author must fast-forward ccdr-derivation-audit to the session90 ref. Do not upload a squashed or partial snapshot: the S89 upload (ef199e8a) reverted three registration files. If uploading a zip, use algebraphysicsflows_session90_source.zip (git archive, zip == tree verified).`

Otherwise, state exactly what is delivered.

---

## 8. TERMINAL ACCEPTANCE CRITERIA

Session 90 is complete only if:

1. Exactly 170 tasks, T6361–T6530, each with one verdict; no ★ task `PARTIALLY_PROVEN`.
2. The merge restores the S89 registrations (G1); the registration check passes; the zip equals the tree.
3. PR-STATE90 and PR-UPD90 precede their results. Every update and D_FOLD candidate is audited for TARGET_SHAPED.
4. **UPDATE** has exactly one terminal (FORCED / UNDERDETERMINED with U_λ and the minimal premise / STATE_UNDEFINED). U_λ satisfies every source-derived axiom. U-RESTRICT is not promoted (AD-93, AD-97).
5. SPECTRAL-FLAG is proved or refuted, with its tie locus and the flag-preserving updates (AD-98).
6. The three selection claims carry separate labels (rule 50). D_FOLD reduction, locality and H_UNIQUE are decided.
7. **ORIENTATION** is decided, the flip classified on cells (rule 53), and AD-100 applied if a torsor results.
8. **Transport:** the polar singular locus is proved; the seven tests are run per candidate; the EDGE-INTERTWINER torsor is decided; X_GAUGE has one label (rule 51).
9. **Family:** the carrier is decided before any index (AD-96). Any index has a multiplicity theorem, or is labelled `INDEX_ONLY` (rule 54).
10. **Provenance:** every theorem row carries provenance; the rule-47 check passes.
11. SST-90: STRICT governs (AD-94); SPLIT_ALL is separate; AD-85 is recorded as pending and separate.
12. The report is generated from JSON; the narrative-evidence check passes (AD-103); the S89 writer errors are corrected.
13. Verification is reported separately (focused, regression, Python, verifier ≥ 29 checks with mutations, registration).
14. Bundle, handoff and next pointer T6531 are delivered.
15. AD compliance is tabulated. Any breach fails the session.

---

## 9. FINAL RESPONSE FORMAT

1. SST-90: the STRICT terminal (governing), the SPLIT_ALL terminal (separate), and the layer labels with provenance.
2. UPDATE: state, A_src, candidates, U_λ, terminal, minimal extra premise.
3. SPECTRAL-FLAG and frame-free selection: the three claims, D_FOLD, locality, H_UNIQUE, CASCADE terminal.
4. ORIENTATION: flip on cells, native order, local system, terminal.
5. Transport: polar singular locus, σ/pairing, intertwiner torsor, X_GAUGE.
6. Family: carrier, module, index / multiplicity, [FAM].
7. Comparator v2.2 and L1–L4.
8. Errata G1–G7 and AD compliance (AD-85 separate).
9. Verification numbers.
10. Commit chain, bundle, zip == tree.
11. Questions for the author (AD-104 onward), each with a default.
12. Next pointer T6531.

END OF SESSION 90 PROMPT — T6361–T6530 (170 TASKS).
