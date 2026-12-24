# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW

# SESSION 93 — 170-TASK DECISIVE STRUCTURAL INVESTIGATION (REVISED)

## RANK IDENTIFIABILITY, LOCAL EVENT GEOMETRY AND THE CAPACITY TRIAD — PLUS THE NATIVE-CARRIER PROGRAMME FOR THE SM CHAIN (A3, (E\_{\rm coll}\to Q), BUNDLE/CONNECTION, ORIENTATION, SPECTRAL TRIPLE, FAMILIES)

**SST-93: Turn `RANK_UNDERDETERMINED` into a theorem about *what* the retained CCDR premises can and cannot identify. Construct the local event geometry and the capacity triad with every premise visible. Attack the six SM-chain root blockers through native constructions, accepting a construction only when it derives the object rather than receiving it as input.**

| Item              | Value                                                                                                               |
| ----------------- | ------------------------------------------------------------------------------------------------------------------- |
| Session           | 93                                                                                                                  |
| Allocation        | T6871–T7040, exactly 170 tasks                                                                                      |
| Date              | 19 December 2026                                                                                                    |
| Repository        | `https://github.com/rakovpublic/algebraphysicsflows`                                                                |
| Branch            | `ccdr-derivation-audit`                                                                                             |
| Task pointer      | T6871                                                                                                               |
| Mode              | Structural / algebraic, implementation-first, terminal-theorem                                                      |
| Primary scope     | (I) Event rank: identifiability, local geometry, capacity (Blocks B–D). (II) SM chain native carriers (Blocks E–G). |
| Governing policy  | STRICT (AD-94)                                                                                                      |
| Comparator policy | SPLIT_ALL reported separately; AD-85 remains pending                                                                |
| Hard core         | AD-120 carried: rank one is `OPEN_HYPOTHESIS_RANK_ONE`; locality, asynchrony and saturation are retained            |
| Decisions         | AD-113–129 binding; AD-130 pending (default YES); AD-131–138 new (defaults in §2)                                   |
| Adoption          | Nothing adopted; AD-97 NOT YET                                                                                      |
| Next pointer      | T7041                                                                                                               |

---

# 0. MISSION AND NON-NEGOTIABLE RULES

## 0.1 Mission

Session 92 ended at [ \texttt{RANK_UNDERDETERMINED[no native one-trigger rank law]}, ] with each path failing for a different reason:

- **Path A:** no native stability operator;
- **Path B:** the rank is supplied to Ky Fan;
- **Path C:** there is no direct rank-r capacity;
- **Path D:** outcome equivalence holds on c = 1 boxes.

Session 93 has two workstreams of comparable weight.

**(I) Event rank — from "underdetermined" to an identifiability theorem.** The decisive question is no longer "which rank?" but:

[ \boxed{\text{Which functions of the event history are determined by the retained CCDR premises and by the physical outcome?}} ]

The audit ([`Session92_audit.md`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FSession92_audit.md "co-scientist-outputs/CCDR Standard Model derivation audit/Session92_audit.md"), K6) shows two things:

1. On every model where the post-fold ratios telescope (boxes, T6797), a direct rank-r event and its admissible sequential history are outcome-equivalent (T6816). There, (r\_{\rm direct}) is a history-only quantity.
2. Telescoping fails when the §3.7 relaxation acts between stages. Witness: a unit 4-cube, (c=1).
   - Direct rank 2: (\rho=\tfrac43\cdot\tfrac32=2), and the residual is a square.
   - Sequential with relaxation ((\rho_3^{\rm ball}=1)): (\rho=\tfrac43), and the residual is a disc.

So the rank question has observable content **only** in the relaxation regime, and its answer depends on a symbolic ordering between relaxation and re-trigger.

Block B must:

- (a) formalise the retained premises as P-RET-core plus a separately gated P-RET+selector augmentation (AD-132 / Rule 100);
- (b) build two admissible models that differ in (r\_{\rm direct}) (the independence theorem);
- (c) prove outcome-unidentifiability on telescoping models;
- (d) characterise the relaxation regime where rank is outcome-identifiable;
- (e) audit whether the sources supply the inputs that the **dynamical route** and the **information route** each require.

Choose between the routes only by whether the sources supply their inputs, never by which rank a route produces.

Blocks C and D build the local event geometry (collar maps, overlap commutation or exclusion) and the capacity triad (source / post-KK / direct-rank). They also settle the occupancy tensor and the restricted OP19 theorems.

**(II) SM chain — native carriers.** STRICT stays at `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`. Six root blockers remain:

| # | Blocker                                      | Block | Acceptance in one line                                                                                       |
| - | -------------------------------------------- | ----- | ------------------------------------------------------------------------------------------------------------ |
| 1 | A3 (one-line star) not selected natively     | E     | A derived condition excludes all known multi-line countermodels and leaves a nonempty, stable one-line locus |
| 2 | No native map from physical reduction to (Q) | F     | A typed construction *derives* (Q) (never receives it), or a Hom-space no-go over the stated map class       |
| 3 | Stabiliser algebra is not a gauge field      | G     | Bundle with cocycle on triple overlaps, plus a connection, curvature and holonomy, all from native data      |
| 4 | No native global orientation                 | F     | A native ℤ₂-structure with cocycle reproducing the assignments on all admissible cycles                      |
| 5 | No native fermion/Higgs/Yukawa               | G     | ((A_F,H_F,D_F,J_F,\Gamma_F)) generated from P7 modules; (D_F\neq0) derived; Higgs from inner fluctuations    |
| 6 | Three families                               | G     | (\dim F\_{\rm charged}=3) as a kernel theorem, with nothing inserted                                         |

The stratification (GPT blocker 7) is handled in Block H, restricted to the layers it can feed. The S83 irrelevance lemma removes D-STRAT (k\ge2) from the A3 selection path.

Valid negative results are successful outputs. For example: "The retained premises do not identify (r\_{\rm direct}); it is outcome-identifiable only when relaxation precedes re-trigger, and there it equals …" or "No P7-derived linearisation has the one-line stratum as its semistable locus".

## 0.2 S92 baseline (carried; cite by artefact, do not repeat)

| Layer             | S92 terminal                                                                      | S93 treatment                                                                   |
| ----------------- | --------------------------------------------------------------------------------- | ------------------------------------------------------------------------------- |
| EVENT-RANK        | `RANK_UNDERDETERMINED` (T6857)                                                    | Identifiability theorem (B)                                                     |
| Path A            | `NO_STABILITY_OPERATOR`; candidate m ∈ {1, n}; mode→direction absent              | Restate per K4 (m = n is the dilation); input audit for the dynamical route (B) |
| Path B            | `RANK_SUPPLIED`; U_ab candidate, PSD only for w = 1                               | Native tensor gate (D)                                                          |
| Path C            | `CAPACITY_DERIVED_CONDITIONAL` (mislabelled, K3); box/ball/prism ρ; no direct law | Capacity triad and relabel (D)                                                  |
| Path D            | c = 1 boxes outcome-equivalent; c = 2 has 269 irreducible witnesses (d4 r2)       | Fibre topology AD-131; telescoping theorem (B)                                  |
| Local map         | jump² = 32 (T6718); 8/21 pairs commute; same-E charts 3/6                         | Collar and overlap theory (C)                                                   |
| OP19              | `GENERALISED_OP19_FAILS` (verdict counts wrong, K2)                               | Corrected counts and restricted theorems (D)                                    |
| UPDATE            | CONDITIONAL (AD-113 hypotheses visible)                                           | Carried; collar pushforward (C)                                                 |
| SELECTION/CASCADE | MATCHING_SUPPLIED (0/81); STAR-FRAME 2/81; A3 a premise                           | A3 programme (E)                                                                |
| E_coll→Q          | `NO_NATIVE_MAP` (L_x ∩ σL_x = 0 at 81/81)                                         | Bilinear / incidence / no-go (F)                                                |
| ORIENTATION       | `MONODROMY_OBSTRUCTED[Z2]` 94/94; 4 cover candidates fail                         | Operator-determinant route (F)                                                  |
| TRANSPORT/FIELD   | STRICT NO_GO scoped (AD-116); identity transport only                             | Bundle and connection (G)                                                       |
| FAMILY            | UNDERDETERMINED; χ(Gr(2,5), O(k)) = 1, 10, 50, 175 are indices, not counts        | Kernel-theorem programme (G)                                                    |
| SST-92            | STRICT and SPLIT_ALL both `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`                  | Recompute                                                                       |

## 0.3 Hard core, endpoint, six quantities, firewall

All carried from S92 §0.3 without change:

- AD-120;
- endpoint (r\le D-4=n-3) (Rule 80), an admissibility cap only;
- (r\_{\rm direct}) vs (m\_{\rm cascade}) (AD-128, Rule 84);
- the six quantities;
- the numerology firewall (no rates, times, couplings, masses or cosmological numbers; (\tau)-symbols are ordering relations only; 0/54 N-gates; nothing adopted).

Convention AD-121: (D=k) is the spacetime dimension, (n=D-1) is the spatial dimension, and the boundary index is (D-2).

## 0.4 Identifiability vocabulary (new, Block B)

Use a typed history space with separate domains:

- `H_direct` contains only DIRECT one-trigger events and carries the partial quantity `r_direct`;
- `H_seq` contains SEQUENTIAL histories and carries `m_cascade`, not `r_direct`;
- UNRESOLVED_SEQUENTIAL histories retain their event records and do not receive an invented direct rank;
- the disjoint union `H = H_direct ⊔ H_seq ⊔ H_unresolved` carries the event-class / mechanism-decomposition observable.

For a quantity `q` defined on a declared domain and model class `C`:

- **outcome-identifiable** iff `h ~outcome h'` implies `q(h)=q(h')` for all admissible histories in that domain;
- **premise-determined** iff every model of the named frozen premise set assigns the same `q` to the same initial state;
- **history-only** iff neither property holds, with the quantity and domain stated explicitly.

For direct rank, let `H_r ⊆ H_direct` be histories with direct rank `r`, and let `O` be the frozen physical-outcome map. The exact criterion is:

\[
\boxed{r_{\rm direct}\text{ is outcome-identifiable on }C
\iff O(H_r)\cap O(H_s)=\varnothing\quad\forall r\ne s.}
\]

This is a criterion to prove/test, not a claim that relaxation necessarily makes the images disjoint. A non-trivial relaxation is neither sufficient nor, without further assumptions on `O`, necessary for rank identifiability. Direct-rank identifiability and event-mechanism identifiability are separate questions.

Labels:

- `RANK_HISTORY_ONLY[class; domain]`
- `RANK_OUTCOME_IDENTIFIABLE[class; pairwise-disjoint outcome images]`
- `RANK_OUTCOME_NONIDENTIFIABLE[class; collision witness]`
- `RANK_PREMISE_INDEPENDENT[premise_set; countermodels]`
- `RANK_PREMISE_DETERMINED[premise_set; theorem]`
- `EVENT_DECOMPOSITION_HISTORY_ONLY[class; direct/sequential outcome equivalence]`
- `MECHANISM_OUTCOME_IDENTIFIABLE[class; outcome separator]`

An independence theorem requires two models of a named frozen premise set. For the core theorem, use P-RET-core (Rule 100); test the optional augmented selector premise separately. Both models must:

- agree on every source-native observable (χ, `U_a`, `M_ab`, `I_k`, `F[∂V]`) at the same initial state, with `U_a` retaining its source frame label;
- be machine-checked to satisfy every axiom in the named premise set;
- differ in `r_direct` on a common nonempty, endpoint-admissible direct-event domain.

Do not assign `r_direct` to a sequential or unresolved-sequential history. Compare those histories by event class, `m_cascade` and physical outcome instead.

## 0.5 Status vocabulary additions

**Rank and identifiability:**

- `RANK_HISTORY_ONLY[class; domain]`
- `RANK_OUTCOME_IDENTIFIABLE[class; pairwise-disjoint outcome images]`
- `RANK_OUTCOME_NONIDENTIFIABLE[class; collision witness]`
- `RANK_PREMISE_INDEPENDENT[premise_set; countermodels]`
- `RANK_PREMISE_DETERMINED[premise_set; theorem]`
- `EVENT_DECOMPOSITION_HISTORY_ONLY[class; witness]`
- `MECHANISM_OUTCOME_IDENTIFIABLE[class; separator]`

**Local maps:**

- `LOCAL_MAP_CONTINUOUS[collar]`
- `LOCAL_MAP_LIPSCHITZ[bound; fixed/varying plane]`
- `OVERLAP_COMMUTES[condition]`
- `OVERLAP_EXCLUSION[local law; provenance]`
- `ASYNC_ORDER_DEPENDENT[witness]`

**Capacity:**

- `CAPACITY_REINDEXED`
- `POST_CAPACITY_CONDITIONAL[fibre; normalisation; area law]`
- `DIRECT_RANK_CAPACITY_NOT_DERIVED[missing]`

**Tensor:**

- `TENSOR_NATIVE[contraction]`
- `TENSOR_FRAME_LABELLED`
- `TENSOR_EXTENSION[X-UTENSOR]`
- `PSD_MOMENT[quadratic-form criterion]`

**SM chain:**

- `A3_SELECTED[condition; provenance; configuration-space scope]`
- `A3_PREMISE[exact reason]`
- `GIT_LOCUS[full-space | finite-only; witnesses]`
- `NO_NATIVE_LINEARISATION[exact missing object]`
- `Q_DERIVED[construction]`
- `HOM_NO_GO[map class]`
- `BUNDLE_COCYCLE[proved | fails]`
- `CONNECTION_NATIVE`
- `ORIENTATION_NATIVE[Z2 cocycle; local-system/global status]`
- `ORIENTATION_LOCAL_SYSTEM_NATIVE[Z2 cocycle]`
- `GLOBAL_ORIENTATION_OBSTRUCTED[w1]`
- `ORIENTATION_NOT_DERIVED[exact obstruction]`
- `DF_NONZERO[derived]`
- `HIGGS_FROM_FLUCTUATION`
- `YUKAWA_HOM[...]`
- `FAMILY_KERNEL[dim; complete-generation multiplicity theorem]`
- `FAMILY_UNDERDETERMINED[missing theorem]`

The core statuses, the ★ discipline (Rule 55) and all S92 labels are carried. A finite-catalogue pass cannot be labelled `A3_SELECTED` unless the catalogue is proved exhaustive for the declared configuration space or a universal exclusion theorem is proved.

## 0.6 Anti-laundering rules — Rules 86–104

Rules 1–85 are carried. They are retrieved and hash-verified at preflight. New:

- **Rule 86 — Identifiability before law.** No rank law may be stated for a model class on which (r\_{\rm direct}) is history-only. A rank claim states its identifiability label (§0.4).
- **Rule 87 — Countermodel discipline.** An independence proof names P-RET-core or P-RET+selector and supplies a certificate per axiom per model. Core independence is always tested first. Models agree on all source-native observables at the same initial state and may differ only in the target quantity and in what that target forces; unconstrained auxiliary choices are disclosed.
- **Rule 88 — Capacity triad.** The three capacity claims stay separate, and none is promoted to another:
  - (\mathcal B^{\rm pre}\_D) (source, re-indexed);
  - (\mathcal B^{\rm post}\_{D,r}) (needs the KK fibre topology and an area law in (D-r));
  - a direct rank-r capacity (must be derived from the information principle).

  (S\_{\rm active}+S\_{\rm residue}=S\_{\rm total}) is a premise (AD-124) unless derived. (f_j) is a transfer fraction only.
- **Rule 89 — Local-map certificates.** Measure theorems for local maps require proofs, in this order:
  1. continuity across (\partial U);
  2. the pushforward axioms;
  3. overlap consistency;
  4. commutation, exclusion or order dependence for intersecting supports.

  The Euclidean projection stays `GLOBAL_EUCLIDEAN_MODEL`.
- **Rule 90 — Selection is not classification.** A stratification, orbit list or incidence classification is not a selector. A selector is a condition or functional derived from P7 operations that leaves a nonempty locus and excludes every multi-line configuration in the full declared space (or a finite catalogue proved exhaustive). Excluding the known countermodels is mandatory but not sufficient by itself. Maximum isotropy, moment-map norms, DEG, simple rank/degree selectors and derived-Tor refinements have already been tested (S78, S86, S83); renaming them is a Rule 90 breach.
- **Rule 91 — No identification by dimension or name.** Objects are never identified because their dimensions agree or their names match (generalises Rule 72 to the whole chain). Real→complex constructions must prove compatibility with the real structure σ.
- **Rule 92 — Stabiliser ≠ bundle ≠ connection.** A stabiliser algebra is not a principal bundle. Edgewise unitary maps are not a connection. Bundle claims need transition maps with a cocycle on every triple overlap. Connection claims need path- and chart-independent parallel transport.
- **Rule 93 — Orientation from structure, not from representatives.** A chirality sign must come from a native ℤ₂-structure (a determinant or Pfaffian line, (w_1) of a derived real line bundle, or a native real-structure involution) with cocycle. Representative-dependent scalars (Segre), chosen line orderings and the orientation of (E\_{\rm coll}) are inadmissible as physical chirality.
- **Rule 94 — Finite spectral triple provenance.**
  - (H_F) is generated by P7 modules; nothing is imported.
  - (D_F\neq0) is derived.
  - The Higgs arises only through inner fluctuations.
  - Colour-triplet scalars are removed only by a native symmetry.
  - A connection does not produce a Dirac operator.
- **Rule 95 — Family count.** (\dim F\_{\rm charged}=3) counts only as a kernel or vanishing theorem on a natively derived operator and bundle. Excluded: an index as a count, an inserted flux integer, a copied multiplicity, (m=3) as an input, and anomaly cancellation used to *choose* the count.
- **Rule 96 — Narrative–evidence binding (K2).** For every fraction or count displayed in a verdict, the verifier recomputes it from evidence rows, with column semantics declared in the op docstring. A verdict whose numbers do not match its rows fails.
- **Rule 97 — Upload channel (K1).**
  - Tools are invoked through explicit interpreters, so file modes are never load-bearing.
  - `check_public_tree.py` gains a `WEB_UPLOAD` profile that reports mode-only and dotfile differences separately from content.
  - A content mismatch is always FAIL.

- **Rule 98 — Partial rank domain.** `r_direct` exists only for DIRECT one-trigger events. Sequential histories carry `m_cascade`; unresolved sequential histories carry neither a fabricated direct rank nor an inferred equivalence. A theorem comparing direct and sequential histories is a mechanism/event-decomposition theorem, not a theorem assigning `r_direct` to a sequential history.
- **Rule 99 — Outcome-fibre criterion.** On a declared direct-history class, rank is outcome-identifiable exactly when the frozen outcome images of every two distinct direct-rank strata are pairwise disjoint. Non-trivial relaxation alone is not an identifiability theorem. Every claimed relaxation separator names the outcome map, invariants and disjointness proof; every failure includes a cross-rank collision witness.
- **Rule 100 — Core versus augmented P-RET.** P-RET-core contains only retained premises: locality, asynchrony with its stated domain, trigger and information re-encoding (AD-124 remains a premise). Ky Fan / plane selection given `r` is a separate P-RET+selector augmentation, conditional on a native basis-independent operator/tensor gate. Independence is tested against P-RET-core first; the augmented result is reported separately.
- **Rule 101 — Moment PSD, not measure positivity.** For signed weights, PSD is exactly `xᵀUx ≥ 0` for every `x` (or the corresponding quadratic-form condition). A nonnegative measure is sufficient but not necessary. Supply signed PSD and signed non-PSD examples; never claim the converse without additional hypotheses on the admissible measure class.
- **Rule 102 — GIT selector domain.** The acting group is derived from unselected native P7 data and acts on the full declared star-configuration space. The selected-line stabiliser cannot be used circularly to select its own line. Excluding the finite countermodel catalogue is necessary but not sufficient for A3 unless the catalogue is proved exhaustive or a universal theorem excludes all multi-line configurations in the declared space.
- **Rule 103 — Stiefel–Whitney distinction.** `w₁ ≠ 0` obstructs a global orientation/trivialisation of a real line bundle; it can define a nontrivial orientation local system. Test whether that native local system has a cocycle reproducing the required assignments. Do not infer absence of a native local system from nonzero `w₁`.
- **Rule 104 — Local collar differential and pushforward.** For fixed `E`, give the derivative/Lipschitz bound for the collar. For varying `E_x`, include derivatives of the projection field. Pushforward preserves total measure mass, not Euclidean volume or density in general. Global geometric ratios do not prove local trigger exclusion without a pointwise post-event subcritical bound on `χ` over the overlap region.

## 0.7 Amendments carried into the operative targets

This revised S93 version keeps the original allocation T6871–T7040 (170 tasks) and all task IDs. The mathematical clarifications are binding throughout:

1. `r_direct` is defined only on DIRECT histories; sequential histories use `m_cascade`. Mechanism/event-decomposition identifiability is not direct-rank identifiability.
2. Direct-rank outcome identifiability is tested by pairwise disjointness of the frozen outcome images of distinct direct-rank strata. Relaxation is a possible mechanism, not an iff condition.
3. P-RET-core and the conditional P-RET+selector augmentation are frozen and tested separately.
4. PSD of a signed moment tensor is a quadratic-form condition; positivity of the underlying measure is sufficient but not necessary.
5. A3 selection requires a native action on the full unselected configuration space and universal multi-line exclusion (or a proof the finite catalogue is exhaustive).
6. Nonzero w₁ obstructs global trivialisation but may define a native nontrivial orientation local system.
7. Collar-map derivatives include varying-plane terms; pushforward mass preservation is not volume preservation; local exclusion requires local χ control.
8. OP19 theorems carry a separate physical endpoint-admissibility label, and F_charged counts complete-generation multiplicities.

Rules 98–104 encode these clarifications and are included in preregistration, verification and release requirements. Any terminal that ignores them fails S93 acceptance.

## 0.8 Do not repeat except as regression

Do not repeat:

- S92 Blocks B–F computations, except the corrected T6773 counts and the items Blocks B–D generalise;
- S91 Blocks B–F;
- S90 Theorems 1–7;
- S89 LOCAL;
- S88 EDGE-LEVI;
- the S86 closure, NPU census and DEG table;
- the S83 incidence/derived-Tor tables;
- the S78 maximum-isotropy test;
- the S86 OG⁺ 189-tuple search;
- the Λ(5) × Gr(2,5) index table.

---

# 1. INPUT STATE, PREFLIGHT AND PROVENANCE

## 1.1 Repository preflight

Re-fetch `ccdr-derivation-audit` and record:

- HEAD, parents and tree;
- public HEAD, working-tree status and runtimes;
- operation, graph and task-pointer counts.

All SHAs are 40 characters. At prompt preparation:

- **Public HEAD:** `0608b0b4fe3bf9dd6a44a5c8043cf018a82d553e` ("upd", parent `26763d8c…`).
- **Against S92-FINAL** (`aed7522f15e813d615ce96c8645a6080b542405d`, tree `8b76c2d6ceb3d3ec72afd435f9b8a7a1b9c27af7`), the content is complete. Differences:
  - `.gitattributes` missing;
  - `.gitignore` old version;
  - `pax_global_header` added;
  - 99 executable modes lost.
- **Cause (K1):** a web upload. The delta package was verified correct (its dry-run gives tree `8b76c2d6`).

**S93-MERGE** is a two-parent merge of the actual public head and `aed7522f` that keeps the S92-FINAL tree. It restores the dotfiles and modes and removes `pax_global_header`.

## 1.2 Session 92 bundle and baseline

**Chain (full SHAs):**

| Ref         | Commit                                     |
| ----------- | ------------------------------------------ |
| S92-MERGE   | `8699e4c15c78f1b0d85fe75766cdaa0a404b2879` |
| S92-PREREG  | `01226776d8c6ba5855522f799419d23ab52ae8ea` |
| S92-FLOW    | `edff415255df858647a10aba0b401e15d8599187` |
| S92-RESULTS | `6a02614574076254d67102b62828becccafda7f0` |
| S92-VERIFY  | `b30712be8d568faafc9c7e987729bb2e53b17c2e` |
| S92-FINAL   | `aed7522f15e813d615ce96c8645a6080b542405d` |

**Bundle refs:** session80–86, 88–92 and tags. Session 87 is void (AD-86).

**Audit reproduction at FINAL:**

- focused 8 + 1 / 0 failures;
- `check_independent92` 26/26;
- `verify_session92` 81/81, mutants 51/51;
- zip union = FINAL tree (17105);
- delta dry-run = FINAL tree.

**Pre-existing issue:** the `all1880` NPE. Re-confirm its scope.

## 1.3 Audit findings binding on Session 93

| ID | Finding                                                                                                                                                          | Action                                                                                                                |
| -- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------- |
| K1 | Public `0608b0b4` is content-complete; dotfiles, pax header and 99 modes are web-upload artefacts                                                                | S93-MERGE; Rule 97 `WEB_UPLOAD` profile; interpreter-invoked tools (T6873, T6884)                                     |
| K2 | T6773 verdict reads the wrong columns: equality holds on 196/798, not "fails 196/196". d = 3, r = 1 exact: OP19 ⇔ b² > ac or cube. r = n − 1 is vacuous (I₁ ≡ 2) | Errata; Rule 96 verifier; restricted theorems (T6875, T6940–T6943)                                                    |
| K3 | `CAPACITY_DERIVED_CONDITIONAL` overstates: only re-indexing + KK post-ratio; no direct rank-r capacity; S-conservation is a premise                              | Capacity triad, Rule 88 (T6926–T6930)                                                                                 |
| K4 | The candidate m = n branch is the dilation, excluded by the volume-preserving family; candidate dynamics select a single axial branch (r = 1 or n − 1)           | Restate; dynamical-route audit (T6898–T6900)                                                                          |
| K5 | Avalanche sign and Path D irreducibility depend on the fibre topology (S¹, c = 1 vs S¹/ℤ₂, c = 2); ball ρ₃ = 1 is exactly marginal at c = 1                      | AD-131; topology carried in every claim (T6931–T6933)                                                                 |
| K6 | Telescoping ⇒ (r\_{\rm direct}) history-only; relaxation breaks telescoping (4-cube witness)                                                                     | Identifiability theorem (Block B)                                                                                     |
| K7 | jump² = 32 comes from a sharp cutoff; a collar gives continuity and the pushforward axioms; the real obstruction is overlap commutation vs exclusion             | Block C                                                                                                               |
| K8 | T6867/T6868 texts name VERIFY; the cluster rule gives r = n at isotropy                                                                                          | Post-FINAL release record (T7039); cluster rule refuted as a law at isotropy unless anisotropy is regenerated (T6939) |
| K9 | S83 irrelevance lemma: A3 depends only on the k = 1 stratum                                                                                                      | Stratification restricted to the field and family layers (T7016–T7021)                                                |

## 1.4 Required inputs

**S92 deliverables:**

- report, handoff, `RELEASE_S92.json`, `ZIP_CHECK_FINAL.json`;
- `EVENT_RANK_FOUNDATIONS_S92.md`, `PATH_[A-D]_*_S92.md`, `SM_CHAIN_S92.md`, `SST92_*`, `PROVENANCE_S92.md`;
- `docs/audit/evidence/session92/*`, `tools/session92/*`;
- `Session92*.java` (Foundations, PathB, Terminal, …).

**SM chain sources:**

- `SELECTION_NPU_S86.md`;
- `SST83_STRUCTURAL_SM_THEOREM.md`, `LINE_SPAN_AND_SUMMANDS_S83.md` (irrelevance lemma, two-patch counterexample);
- S77 multi-line star census; S78 maximum-isotropy;
- `GAUGE_BUILDING_S86.md`, `ORIENTATION_S89–S91`, `ORIENTATION_COVER_S89.md`;
- `FAMILY_*` (S81–S91), `FAMILY_OGPLUS_S86.md`;
- `STRUCTURAL_SM_DECISIVE_S82.md`, `DSTRAT_CHARACTERISTICS_S83.md`;
- S74/S77 reports (W six-sector decomposition 2,3,3,6,1,1; charges/anomalies; Yukawa CG; finite D_F = 0).

**Texts (quote by blob and line; no amendment):**

- CCDR v7.10 `6ed06504`: §§1.1, 3.1, 3.6, 3.7.1–3.7.3, OP19, OP20, §9;
- Synthesis v3.9 `9ac4bba1`.

---

# 2. AUTHOR DECISIONS

All decisions are stored in `docs/audit/AUTHOR_DECISIONS_S93.json`.

- AD-1..129 are carried as answered.
- AD-130 is PENDING, default YES.
- AD-85 is PENDING and recorded separately.
- No text amendments.

## 2.1 New for Session 93 (defaults apply until the author answers)

| AD         | Question                                                                                                                                                                                      | Default                                                                                                                                                                       |
| ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **AD-131** | KK fibre topology for a folded direction: S¹ with circumference = extent (c = 1), or S¹/ℤ₂ orbifold (c = 2)?                                                                                  | **No selection.** Every avalanche, ρ-sign and irreducibility claim carries the topology; both are reported.                                                                   |
| **AD-132** | Formalise the retained premises as frozen axioms for independence proofs? | **YES.** Freeze P-RET-core using only quoted source text plus AD-120/124/127: locality, source-scoped asynchrony, trigger χ ≥ 1 and information re-encoding (AD-124 remains a premise). Plane selection by U_a/Ky Fan given r is a separate P-RET+selector augmentation and is never silently inserted into the core. |
| **AD-133** | Order of the §3.7 relaxation relative to the post-fold re-trigger                                                                                                                             | **Symbolic.** Report both orderings (τ_relax ≺ τ_retrig and ≻); no rate enters.                                                                                               |
| **AD-134** | Collar local map (x\mapsto x-\varphi(x)P_Ex)                                                                                                                                                  | **CANDIDATE_LOCAL_MAP.** Admissible for theorems with its label; never native unless the source supplies φ.                                                                   |
| **AD-135** | Occupancy tensor route                                                                                                                                                                        | **Try a native (\mathcal U\_{ab})** from the source contraction. If that fails, STRICT uses the frame-labelled diagonal (U_a) and X-UTENSOR is reported as an extension only. |
| **AD-136** | A3 by GIT / Hilbert–Mumford                                                                                                                                                                   | **Only with a linearisation and character derived from P7 data** (Φ, Jordan, Peirce, incidence). No inserted character or coefficient.                                        |
| **AD-137** | Finite spectral triple                                                                                                                                                                        | (H_F) is generated from P7 modules, the KO-dimension is computed (not inserted), and the Higgs comes only from inner fluctuations of a derived (D_F\neq0).                    |
| **AD-138** | Family acceptance | `dim F_charged=3` counts only as a complete-generation common multiplicity space established by a native kernel/vanishing theorem (Rule 95); not a colour dimension, single-multiplet dimension or index. |

Ask AD-139 onward only where a genuine decision remains.

---

# 3. MATHEMATICAL TARGETS

## 3.1 Rank identifiability (Block B)

1. **P-RET-core** (AD-132 / Rule 100). Freeze and quote only the retained source premises:
   - locality (event support `U_x`);
   - asynchrony, with the exact source scope (at minimum disjoint-support commutation; do not silently assert overlapping-support commutation);
   - trigger (an event at `x` only if χ ≥ 1 at `x`);
   - information re-encoding (`S_active + S_residue = S_total`), explicitly labelled AD-124 premise unless derived.

   Keep `U_a` frame-labelled and record `M_ab`, `I_k` and `F[∂V]` as source observables. Include AD-120 rank as an open hypothesis, not a core axiom, and retain AD-128's direct/sequential separation.
2. **P-RET+selector augmentation.** Put plane selection by `U_a`/Ky Fan given `r` in a separately named augmented premise set. It is admissible only if a native basis-independent Hermitian tensor/operator is established; otherwise it is conditional/blocked by the Block D tensor gate. Never use this augmentation to claim a core independence theorem.
3. **Independence theorem.** Build M1 (direct rank-one law) and M2 (direct rank-two law on a common, nonempty, endpoint-admissible stratum; rank two requires spatial `d ≥ 5` under `r ≤ d−3`). They agree on all source-native observables at the same initial state and satisfy every P-RET-core axiom with per-axiom certificates. Then:
   - prove `RANK_PREMISE_INDEPENDENT[P-RET-core; M1,M2]`, or identify the exact core axiom that forbids M2;
   - repeat separately under P-RET+selector only if that augmentation is actually defined;
   - give the smallest dimension/body pair and identify the endpoint-admissible rank domain.
4. **Endpoint level (d = 4, D = 5).** Since `r ≤ D−4 = 1`, every nonempty direct-event domain has `r_direct = 1` by admissibility. Report `RANK_PREMISE_DETERMINED[endpoint cap; nonempty direct-event domain]` for that restricted rank question. Separately compare DIRECT rank-one events with SEQUENTIAL / UNRESOLVED_SEQUENTIAL histories by event class, `m_cascade` and physical outcome. Do not describe this as a rank-1/rank-2 independence pair and do not assign `r_direct` to a sequential history.
5. **Telescoping outcome theorem.** Characterise product bodies with product fibres (under each topology) for which `ρ^dir_r = ∏_j ρ_{a_j}` in every order and the residual body/outcome is fold-order independent. Prove that a direct rank-r event and its admissible sequential rank-one realisation are outcome-equivalent on this class. The resulting history-only quantity is event decomposition / mechanism (`EVENT_DECOMPOSITION_HISTORY_ONLY`), not `r_direct`. Separately test whether two different DIRECT-rank strata can have the same outcome.
6. **Relaxation regime (AD-133).** With relaxation between stages, retain the exact unit 4-cube witnesses (direct ρ=2, square residual; relaxed sequential ρ=4/3, disc residual), plus d=5,6 and c=2 controls. Freeze the outcome map and invariants. Test whether the images of distinct direct-rank strata are disjoint; if not, give a rank-collision witness. Non-trivial relaxation is a candidate separator, not a sufficient condition by itself. State both symbolic orderings `τ_relax ≺ τ_retrig` and `τ_relax ≻ τ_retrig`.
7. **Premise determination in the relaxation regime.** Decide whether P-RET-core plus the explicitly stated relaxation rule determines `r_direct` for the same initial state across all admissible models. Prove `RANK_PREMISE_DETERMINED` only with a universal model-class proof; otherwise give two certified models and `RANK_PREMISE_INDEPENDENT`. Repeat under P-RET+selector only as a separate conditional result. Do not infer premise determination from outcome-identifiability.
8. **Route input audits** (no route preferred by outcome):
   - **Dynamical route:** does any source supply a fold-deformation space, second variation, nonlinear coefficients (cubic `tr A³` sign, quartic β and γ) and mode→direction map? Restate K4.
   - **Information route:** does any source supply dimensionless `χ_{D,r}(E)` comparable across r within one trigger? Record each missing input exactly.
9. **Terminal:** `RANK_IDENTIFIABILITY` separately reports (i) direct-rank outcome identifiability by outcome-image criterion, (ii) premise determination/independence under P-RET-core and, separately, P-RET+selector, (iii) direct-versus-sequential mechanism identifiability, (iv) relaxation ordering and fibre topology, and (v) route inputs present/absent. No single label may conflate these questions.

## 3.2 Local event geometry (Block C)

1. **`S_x`** (AD-130 default YES): source-native or supplied premise. Type it as a rank-(D−1) distribution with its chart transformation; no time removal.
2. **Collar map** `F_{U,E,φ}(x)=x−φ(x)P_E x` (AD-134): register as `CANDIDATE_LOCAL_MAP`, never native unless source supplies φ. Require φ=1 on the core and φ=0 on/away from ∂U as declared.
3. **Continuity and differential:** for fixed E and φ∈C¹, compute `DF = I−φP_E−(P_E x)⊗∇φ` (with the vector/covector convention stated) and give a valid Lipschitz bound on compact K. If `E=E_x` varies, include the additional term `−φ(DP_E[·])x` and bound it. Reproduce S92's jump²=32 case with zero collar-boundary jump.
4. **Pushforward axioms:** for a fixed continuous F on compact K, prove `F_#μ` is affine, weak*-continuous and Dirac-compatible. Prove total finite-measure mass preservation. Do not claim Euclidean volume preservation, density preservation or injectivity. State what additional hypotheses remain when F depends on the state/history.
5. **Image/support and local mass:** identify image and support (including closure where required), fixed set off U, and the transition-zone deviation from projection. Keep total measure mass separate from volume and density.
6. **Overlap theory.** For supports `U_1∩U_2≠∅`, derive necessary and sufficient conditions for `F_1∘F_2=F_2∘F_1` for the declared collar family. Include the interaction of `E_1,E_2`, `φ_1,φ_2` and variable-plane terms. Orthogonality, equal planes or nested supports alone are not accepted as sufficient without proof.
7. **Order dependence and measures:** give minimal noncommuting witnesses with different outcomes under `~_outcome`; compare transported measures and residues under both orders.
8. **Asynchrony:** prove commutation on the admissible class, derive a local exclusion law, or report `ASYNC_ORDER_DEPENDENT`. A global post-fold ratio ρ<1 is not by itself a pointwise local trigger bound. An exclusion proof requires `χ_post(y)<1` throughout the relevant overlap region until re-saturation, with source provenance.
9. **Topology and exclusion controls:** classify where ρ>1 (including boxes and ball n=2, with topology) and test whether local exclusion fails or re-trigger remains admissible. Do not infer immediate re-trigger without the local trigger criterion.
10. **Triple-overlap cocycle:** for three intersecting supports, prove consistency of event records, transported measures and residues, or compute the obstruction.
11. **Residue bookkeeping:** retain AD-124 and `f_j` as a transfer fraction only.
12. **Curved/varying geometry:** derive the tangent-plane linearisation as the first-order term of a local event on a curved body, state error terms and conditions; global Euclidean projection remains `GLOBAL_EUCLIDEAN_MODEL`.

## 3.3 Capacity triad, tensor, OP19 (Block D)

1. **Relabel** T6786/T6789 per Rule 88:
   - (\mathcal B^{\rm pre}*D=A*{D-2}/4G_D) is `CAPACITY_REINDEXED`;
   - (\mathcal B^{\rm post}\_{D,r}) is `POST_CAPACITY_CONDITIONAL[fibre; area law in D−r]`;
   - a direct rank-r capacity is `DIRECT_RANK_CAPACITY_NOT_DERIVED`, unless a derivation of (S\_{\rm active}+S\_{\rm residue}=S\_{\rm total}) **and** an entropy interpretation of the residual boundary measure is given.
2. **Fibre topology** (AD-131):
   - ball ρ at c = 1 and c = 2 (c = 1: π/2, **1**, π/4, 2/3, 3π/16; c = 2: all < 1);
   - box first-stage subthreshold counts;
   - Path D irreducibility by topology;
   - the KK premise statement with topology, normalisation and induced measure.
3. **Native (\mathcal U\_{ab})** (AD-135):
   - recover the source contraction for (U_a) (§3.7.2);
   - decide whether a basis-independent symmetric extension is forced (uniqueness among O(n)-equivariant symmetric bilinear extensions agreeing with (U_a) on all frames);
   - PSD is the exact quadratic-form condition xᵀU x = ∫(xᵀv)²dν(v) ≥ 0 for every x; a nonnegative weight is sufficient but not necessary. Give signed PSD and signed non-PSD examples (Rule 101);
   - without a native PSD condition, keep only the justified Hermitian Ky Fan claims and drop unsupported monotonicity.
4. **Anisotropy regeneration:**
   - which of matter, tidal, Weyl, residue and extrinsic terms are rank-2 tensors (T6742);
   - the symmetry-breaking order;
   - whether a native term fixes the cubic sign.
5. **Cluster rule at isotropy (K8):** (\mathcal U=cI\Rightarrow r=n) violates the endpoint. Record `CLUSTER_RULE_REFUTED_AT_ISOTROPY` unless anisotropy is regenerated. Isotropy is exactly where Path A symmetry-breaking must decide.
6. **OP19, restricted (K2):**
   - corrected counts 196/798;
   - **d = 3 theorem:** argmin U₁ = argmin I₂ ⇔ b² > ac or a = b = c;
   - d = 4, 5 semi-algebraic regions (symbolic);
   - an ellipsoid class and a simplex class with explicit hypotheses;
   - r = n − 1 excluded as vacuous;
   - a separate statement for generic correlated states.

## 3.4 A3 — native selection of the one-line star (Block E)

- **Route A (GIT):**
  - the native group action on the full unselected star-configuration space (Rule 102);
  - a linearisation derived from Φ / Jordan / Peirce / incidence (AD-136), with its line bundle and character;
  - the Hilbert–Mumford numerical function;
  - semistable / stable / polystable loci over the full declared domain.

  Acceptance (all required):
  1. every catalogued multi-line countermodel (S77 census, S83 two-patch, S86 non-NPU stars) is unstable or excluded;
  2. the one-line locus is nonempty and stable/polystable;
  3. selected configurations are closed under the allowed equivalences;
  4. **universal scope:** prove that every multi-line configuration in the full declared configuration space is excluded, or prove that the frozen catalogue exhausts that space. A finite-catalogue pass alone is `GIT_LOCUS[finite-only; ...]`, not `A3_SELECTED`;
  5. any VGIT chamber is derived natively, not selected to make A3 pass.
- **Route B (incidence):**
  - stars as point + family-of-lines incidence objects;
  - incidence schemes and orbit closures;
  - a **selection mechanism** (e.g. a canonical closed orbit forced by the incidence correspondence), not a refined classification (Rule 90).
- **Route C (gluing):**
  - native local incidence + native overlap compatibility ⇒ A3 globally?
  - test against the S83 two-patch counterexample;
  - if it fails, a stronger countermodel, and A3 stays `A3_PREMISE`.

**Terminal:** `A3_SELECTED[…]` | `A3_PREMISE[…]` with an exact reason.

## 3.5 Native carriers for Q and orientation (Block F)

- **(E\_{\rm coll}\to Q):**
  1. **Clifford-bilinear:** for a pair of physical directions (u,v), does (\gamma(u)\gamma(v)) acting on the spinor module determine a complex 2-plane in (L_x)? Prove equivariance, kernel/image, rank and σ-compatibility.
  2. **Incidence correspondence:** physical data → a point or isotropic subspace of a native Spin(10) incidence variety → Q as fibre or quotient.
  3. **No-go:** classify the equivariant linear and bilinear maps under the stabiliser. If the Hom spaces vanish, give `HOM_NO_GO[map class]` and name the next representation or nonlinear class.

  Acceptance: Q is **derived**, never input (Rule 91).
- **Orientation (Rules 93 and 103):**
  - the determinant or Pfaffian line of a native chiral Dirac-type operator on the P7 data;
  - w₁ of the derived real determinant bundle over the complex of stars;
  - the induced orientation local system and its cocycle;
  - a native real-structure involution.

  Acceptance: either (i) a native ℤ₂ local-system structure whose cocycle reproduces the assignments on all 94 admissible triangles and all fundamental cycles, or (ii) a scoped obstruction showing no native structure in the tested construction class. A nonzero w₁ proves nontriviality and obstructs a global trivialisation/orientation; it does **not** by itself rule out a native nontrivial orientation local system. Report `ORIENTATION_LOCAL_SYSTEM_NATIVE` and `GLOBAL_ORIENTATION_OBSTRUCTED` separately where appropriate.

## 3.6 Bundle/connection, spectral triple, families (Block G)

- **Bundle and connection (Rule 92):**
  1. a candidate principal bundle with structure group the line stabiliser, built from line/plane incidence data;
  2. transition maps from native incidence or spinorial transport;
  3. the triple-overlap cocycle;
  4. a connection;
  5. curvature and holonomy;
  6. the action on the candidate fermion bundle;
  7. the **doublet/triplet splitting**: a canonical invariant complement to the building residue filtration from an equivariant deformation or a spectral projection of a native operator, or `FILTRATION_ONLY`.
- **Finite spectral triple (AD-137, Rule 94):**
  1. (H_F) generated by the P7 modules (W six-sector 2,3,3,6,1,1);
  2. (J_F), (\Gamma_F) and the KO-dimension computed;
  3. order-zero and first-order conditions;
  4. the space of admissible (D_F) as an equivariant Hom space; is it non-zero? (S74: the finite (D_F) = 0 in the earlier candidate; identify what changes);
  5. inner fluctuations: is exactly a weak doublet produced, and are colour triplets projected out by a native symmetry?
  6. Yukawa equivariant Hom spaces: allowed and vanishing couplings, completeness.
- **Families (AD-138, Rule 95):**
  1. the incidence flag (\mathrm{Fl}\_{\mathbb C}(1,2;5)) and its natural bundles over the P7 carrier: is the family non-constant (unlike Λ(5) × Gr(2,5))?
  2. a P7-derived homogeneous bundle and twist (GIT route linked to Block E);
  3. an equivariant index **and** a kernel/vanishing theorem;
  4. derived moduli / Ext of P7 modules for a canonical multiplicity space;
  5. anomaly and chirality as constraints only.
  Define F_charged as the common multiplicity space of complete P7-derived chiral-generation modules, carrying all required colour, weak and hypercharge sectors. Its dimension counts copies of the complete generation, not a colour representation or one irreducible multiplet. Prove common multiplicity compatibility across all required chiral sectors; if sector multiplicities differ, do not compress them into one F_charged.
  Acceptance: `dim F_charged=3` as a native kernel/vanishing theorem for complete chiral-generation content, or `FAMILY_UNDERDETERMINED` with the exact missing theorem. An index alone is never the count (Rule 95).

## 3.7 Stratification and synthesis (Block H)

- **Stratification restricted by the S83 irrelevance lemma:** state for each stratum which SM layer it could support (field, family). Then:
  - the k = 5 Cartan subspace via the native (g_1\times g_1\to g_2) bracket;
  - the 106 nilpotent orbits, where feasible;
  - closure order and stabiliser jumps;
  - which strata support the required P7 representations and incidence data.

  A classification is not a selector (Rule 90).
- **SST-93:**
  - layers: RANK_IDENTIFIABILITY, LOCAL_MAP, CAPACITY, A3, Q_CARRIER, ORIENTATION, BUNDLE_CONNECTION, SPECTRAL_TRIPLE, FAMILY;
  - STRICT governs; SPLIT_ALL is separate; gate v28;
  - the diagram is computed from T-verdicts.

---

# 4. TASK PLAN — EXACTLY 170 TASKS

| Block     | Tasks           |   Count | Focus                                                                                         |
| --------- | --------------- | ------: | --------------------------------------------------------------------------------------------- |
| A         | T6871–T6885     |      15 | Preflight, S93-MERGE, K1 upload profile, errata K2–K8, ADs, prereg                            |
| B         | T6886–T6905     |      20 | Rank identifiability: P-RET, independence, telescoping, relaxation regime, route audits       |
| C         | T6906–T6925     |      20 | Local event geometry: S_x, collar, overlaps, asynchrony, cocycle                              |
| D         | T6926–T6945     |      20 | Capacity triad, fibre topology, native U_ab, anisotropy, cluster at isotropy, OP19 restricted |
| E         | T6946–T6970     |      25 | A3: GIT, incidence, gluing, countermodel exclusion                                            |
| F         | T6971–T6990     |      20 | E_coll→Q constructions/no-go; orientation from operator determinant                           |
| G         | T6991–T7015     |      25 | Bundle + connection; finite spectral triple, Higgs, Yukawa; families                          |
| H         | T7016–T7040     |      25 | Stratification (restricted); synthesis; SST-93; verification; release                         |
| **Total** | **T6871–T7040** | **170** |                                                                                               |

All task IDs are unique. ★ marks a critical task, which needs a terminal verdict (Rule 55).

## Block A — preflight, S93-MERGE, upload profile, errata K1–K9, decisions, preregistration (T6871–T6885; 15 tasks)

**T6871 — Branch and input snapshot.** Record the branch, actual HEAD, parents, tree, public HEAD, runtimes, operation/graph counts and the pointer, with full SHAs. Expected public HEAD: `0608b0b4…` (refetch; do not assume).

**T6872 — S92 bundle verification.** Run `git bundle verify` and `list-heads`. Resolve S92 MERGE…FINAL (`aed7522f`), refs session80–86 and 88–92, and tags. Confirm the FINAL tree `8b76c2d6`.

**T6873 — S93-MERGE (K1).** A two-parent merge of the actual public head and `aed7522f` that keeps the S92-FINAL tree: it restores `.gitattributes`, `.gitignore` and the 99 executable modes, and removes `pax_global_header`. Record the diff machine-readably and classify it into CONTENT, DOTFILE, MODE and EXTRA.

**T6874 — Baseline reproduction.** On S93-MERGE run:

- the focused S92 test plus the coverage manifest;
- `check_independent92` (26/26);
- `verify_session92` (81/81, mutants 51/51).

Re-confirm the scope of the `all1880` NPE. Record CI_NOT_RUN unless CI actually runs.

**T6875 — Errata K1–K4.** Write `ERRATA_S92_IN_S93.md`:

- **K1:** the web-upload artefacts.
- **K2:** T6773 column bug. The rows are [6773, d, r, n, eq], and the terminal read eq as n. Correct reading: equality on 196/798, failure on 602/798. Add the d = 3 theorem and the r = n − 1 vacuity.
- **K3:** capacity relabel.
- **K4:** the m = n candidate branch is the dilation.

The S92 record stays immutable.

**T6876 — Errata K5–K9.** - **K5:** fibre-topology dependence; ball ρ₃ = 1 is marginal at c = 1.

- **K6:** telescoping ⇒ history-only, with the 4-cube relaxation witness.
- **K7:** the sharp-cutoff origin of jump² = 32.
- **K8:** T6867/T6868 texts name VERIFY; cluster rule at isotropy.
- **K9:** S83 irrelevance lemma, which scopes the stratification.

**T6877 — AD file.** Write [`AUTHOR_DECISIONS_S93.json`](https://www.academia.edu/co-scientist/files?path=co-scientist-outputs%2FCCDR%20Standard%20Model%20derivation%20audit%2FAUTHOR_DECISIONS_S93.json "co-scientist-outputs/CCDR Standard Model derivation audit/AUTHOR_DECISIONS_S93.json"):

- AD-1..129 carried;
- AD-130 PENDING (default YES);
- AD-85 PENDING in its own entry;
- AD-131..138 defaults, with their binding consequences recorded exactly.

**T6878 — ★ Rulebook 86–104.** Implement Rules 86–104 in the verifier, with positive and negative tests:

- direct-rank partial-domain and outcome-fibre identifiability labels;
- countermodel certificates for separately named P-RET-core and P-RET+selector sets;
- capacity-triad labels and local-map certificate order;
- Rule 90 selector blacklist and universal-versus-finite GIT scope;
- Rule 91 dimension-identification scan;
- bundle cocycle and connection requirements;
- orientation provenance and w₁ / orientation-local-system distinction;
- spectral-triple provenance and complete-generation family-count check;
- exact quadratic-moment PSD criterion with signed PSD and signed non-PSD controls;
- fixed/varying-plane collar derivative, mass-versus-volume, local exclusion provenance;
- narrative–evidence recomputation and WEB_UPLOAD profile.

**T6879 — ★ Freeze data.** Freeze:

- the S92 data (TS89/TS92 grid {1,2,3,4,6,9,100}, LCG, W90, SIMP3/4, ELL92), by hash;
- the relaxation models (box → equal-volume ball);
- both fibre topologies;
- the SM countermodel catalogues: the S77 multi-line star census, the S83 two-patch configuration and the S86 non-NPU stars (84 stars, 13 NPU);
- the 81-vertex building data, the 94 triangles and 65 fundamental cycles.

**T6880 — ★ Freeze PR-RANK93.** Freeze:

- P-RET-core and the P-RET+selector augmentation (AD-132 / Rule 100), each with source quote and blob/line;
- the direct / sequential / unresolved typed domains and identifiability definitions (§0.4);
- the countermodel protocol (Rule 87);
- the telescoping-class definition and direct/sequential mechanism comparison;
- the physical-outcome map, invariants and outcome-fibre tests;
- both relaxation orderings (AD-133);
- route input checklists (dynamical: deformation space, second variation, cubic/quartic coefficients, mode→direction; information: one-trigger cross-rank χ).

**T6881 — ★ Freeze PR-LOCAL93 and PR-CAP93.** Freeze:

- collar φ class, fixed/varying-plane classes, overlap classes, exact commutation tests, local exclusion candidates and cocycle tests;
- capacity-triad definitions and KK statements for both fibre topologies;
- tensor routes (AD-135), including signed PSD and non-PSD control classes;
- OP19 classes (boxes d=3..5, ellipsoid, simplex, generic) with a separate endpoint-admissibility label for every rank.

**T6882 — ★ Freeze PR-SM93.** Freeze:

- the full unselected star-configuration space, native acting group and equivalence relation;
- the GIT linearisation sources (Φ, Jordan, Peirce, incidence), VGIT chamber protocol and universal/finite scope;
- incidence objects and gluing tests;
- Q-map classes (linear, bilinear, incidence correspondence);
- orientation constructions, distinguishing global trivialisation from a native orientation local system;
- bundle/connection, spectral-triple and complete-generation family protocols;
- the acceptance test for each blocker (§0.1 table).


**T6883 — ★ Freeze PR-GATE-28, ledger and DAG.** - Terminal truth tables for the new layers.

- The diagram-from-verdict map.
- 170 tasks, stars and an acyclic dependency graph.
- The blocked-dependency rule.

**T6884 — Upload-profile tooling (Rule 97).** - `check_public_tree.py --profile WEB_UPLOAD` separates MODE and DOTFILE from CONTENT; a content mismatch is always FAIL.

- Every `tools/session7x–93` invocation in docs and scripts goes through an explicit interpreter.
- Write `WEB_UPLOAD_FIXUP.md`, the manual steps for the GitHub UI.

**T6885 — ★ S93-PREREG, git-verified (Rule 56).** Commit all PR files, the errata, the AD file and the ledger. **No** change under `groupimp/src/main/`. PREREG must be an ancestor of S93-FLOW. Disclose any exploratory runs made before PREREG.

## Block B — rank identifiability: typed P-RET-core, conditional selector, outcome fibres, telescoping, relaxation regime and route input audits (T6886–T6905; 20 tasks)

**T6886 — ★ P-RET axioms.** Implement P-RET-core as typed predicates on `CascadeState` histories: locality, source-scoped asynchrony, trigger χ≥1 and AD-124 re-encoding premise. Keep DIRECT, SEQUENTIAL and UNRESOLVED_SEQUENTIAL types disjoint. Implement P-RET+selector as a separately gated augmentation; plane selection given r is not part of the core. Add finite Lean encodings for boxes d≤6.

**T6887 — ★ P-RET consistency.** Exhibit a model satisfying every P-RET-core axiom with certificates; test the augmented selector axioms separately. If either set is inconsistent, report the minimal inconsistent subset and do not attribute augmented inconsistency to the core.

**T6888 — ★ Identifiability operators.** Implement `isOutcomeIdentifiable`, `isPremiseDetermined` and `isHistoryOnly` with explicit quantity/domain types. For direct rank, operate only on DIRECT histories; implement the outcome-image pairwise-disjointness criterion and collision witnesses. Implement event-mechanism identifiability separately using `~_outcome` from S92 (AD-126).

**T6889 — ★ Model M1 (rank-1 law).** Build a P-RET-core model whose DIRECT event law is rank one throughout its declared nonempty direct-event domain, with every core axiom certificate. Do not encode sequential cascade length as direct rank.

**T6890 — ★ Model M2 (direct rank-2 on a declared stratum).** Build a P-RET-core model with DIRECT rank-2 events on a common endpoint-admissible stratum (spatial d≥5 under r≤d−3). It must agree with M1 on χ, frame-labelled U_a, M_ab, I_k and F[∂V] at the same initial states; certify every core axiom. If impossible, identify the exact excluding core axiom. Test P-RET+selector only separately.

**T6891 — ★ Independence theorem.** Prove `RANK_PREMISE_INDEPENDENT[P-RET-core; M1,M2]`, or name the exact core axiom excluding M2. Repeat for the augmented selector set only if its native tensor premise is established. Give minimal dimension/body under both fibre topologies.

**T6892 — ★ Endpoint level.** At spatial d=4 (D=5), r≤D−4=1. On a nonempty direct-event domain the direct rank is fixed to one by the endpoint cap. Separately test whether DIRECT rank-one outcomes are distinguishable from SEQUENTIAL / UNRESOLVED_SEQUENTIAL outcomes by event class, m_cascade and physical invariants. This is not a direct-rank independence pair; never assign r_direct to sequential histories.

**T6893 — ★ Telescoping class.** Characterise the models on which ρ^dir_r = ∏ρ\_{a_j} in every order and the residual is fold-order independent: product bodies with product fibres, under each topology. Give a proof and counterexamples at the boundary of the class.

**T6894 — ★ Telescoping ⇒ mechanism history-only.** Prove that on the telescoping class a DIRECT rank-r event and its admissible SEQUENTIAL rank-one realisation are outcome-equivalent. Conclude only that event decomposition / mechanism is history-only (`EVENT_DECOMPOSITION_HISTORY_ONLY`), not that r_direct is. Test direct-rank strata separately for outcome collisions.

**T6895 — ★ Relaxation regime (AD-133).** Implement relaxation between stages (residual → equal-volume ball, as in §3.7) with symbolic orderings τ_relax ≺ τ_retrig and ≻. Prove which outcome invariants change.

**T6896 — ★ 4-cube witness.** Exact unit 4-cube, c=1: direct rank 2 has ρ=2 and square residual; relaxed sequential has ρ=4/3 (ρ₃^ball=1) and disc residual. Repeat for d=5,6 and c=2; freeze observable maps/invariants and record whether outcomes are actually separated, not merely geometrically different.

- direct rank 2: ρ = 2, residual = unit square;
- relaxed sequential: ρ = 4/3 (ρ₃^ball = 1), residual = disc.

Repeat for d = 5, 6 and for c = 2. Tabulate the outcome invariants that separate the two.

**T6897 — ★ Identifiability criterion (Rule 99).** Prove direct-rank outcome identifiability iff outcome images O(H_r) and O(H_s) are pairwise disjoint for all r≠s. Freeze O and its invariants; determine whether either AD-133 relaxation ordering actually creates this disjointness. Give a non-trivial-relaxation collision witness if one exists, and a rank-separating witness if one exists. Non-trivial relaxation alone is neither sufficient nor, without extra assumptions, necessary.

**T6898 — ★ Dynamical-route input audit.** For each required input (fold-deformation space, second variation, cubic tr A³ sign, quartic β and γ, mode→direction map), give a source quote or `ABSENT[exact object]`. No route is preferred by outcome.

**T6899 — ★ Candidate branches restated (K4).** Within the volume-preserving log-extent family (Σ s_i = 0), prove that the equal-amplitude m = n state is excluded (it is the dilation) and that the strict branches are axial. Classify oblate (r = 1) versus prolate (r = n − 1) by the cubic sign. Label everything `CANDIDATE_DYNAMICS`.

**T6900 — ★ Native cubic-sign search.** Search §3.6, §3.7.2 and the anisotropy sources for a term fixing the sign of the tr A³ coefficient on fold deformations. Result: a derivation, or `UNDERDETERMINED[missing coefficient]`.

**T6901 — ★ Information-route input audit.** Does any source define a dimensionless χ\_{D,r}(E) that is comparable across r **within one trigger** (not the post-fold χ, not KK-conditional)? Quote it or record `ABSENT`. Decide whether the AD-122 post-χ can serve without becoming a cascade criterion (Rule 84).

**T6902 — ★ Relaxation regime: premise-determined or independent?** Test P-RET-core plus the explicit relaxation rule across all admissible models for the same initial state. Prove `RANK_PREMISE_DETERMINED` only with a universal model-class theorem; otherwise give two certified models and `RANK_PREMISE_INDEPENDENT`. Repeat under P-RET+selector only as a separate conditional result. Outcome-identifiability does not imply premise determination.

**T6903 — Lean certificates.** Finite P-RET-core axiom instances, typed direct/sequential separation, telescoping identities and the 4-cube witness. Formalise the d=3 OP19 theorem only after T6940 fixes its exact statement; keep endpoint admissibility distinct.

**T6904 — Independent checks and provenance.** Python recomputation of the witnesses and the telescoping identities without session code. Provenance rows for every Block B verdict.

**T6905 — ★ RANK_IDENTIFIABILITY terminal and document.** Report separately: direct-rank outcome identifiability; premise determination/independence under P-RET-core and augmented selector; direct/sequential mechanism identifiability; relaxation ordering/topology; route inputs. Write `RANK_IDENTIFIABILITY_S93.md`.

## Block C — local event geometry: spatial distribution, collar maps, overlaps, asynchrony, cocycle (T6906–T6925; 20 tasks)

**T6906 — ★ Spatial distribution S_x (AD-130).** Is S_x source-native? Quote it, or keep it as a supplied premise. Type it as a rank-(D−1) distribution with its chart transformation. Test that no collapse direction can contain time.

**T6907 — ★ Collar map.** Implement F\_{U,E,φ}(x) = x − φ(x)P_E x, with φ continuous, equal to 1 on the core and 0 off U (AD-134, CANDIDATE_LOCAL_MAP). Register it, give it a read set, and test it.

**T6908 — ★ Continuity and differential.** For fixed E, derive continuity across ∂U and compute DF=I−φP_E−(P_E x)⊗∇φ with a valid compact-K Lipschitz bound. For varying E_x include −φ(DP_E[·])x and bound it. Regression: S92 jump²=32 gives zero collar-boundary jump.

**T6909 — ★ Pushforward axioms.** Prove that pushforward by a fixed continuous map on compact K is affine, weak*-continuous and Dirac-compatible. Distinguish preservation of total finite-measure mass from volume/density preservation. State additional hypotheses when the map depends on state/history.

**T6910 — ★ Mass, image and support.** Prove total finite-measure mass preservation, identify image and support (including closure where required), and the fixed set off U. Do not claim volume or density preservation in the transition zone; quantify deviation from projection.

**T6911 — ★ Same-E charts.** Revisit S92's 3/6 same-E chart compatibility with collars. Give the condition for chart independence (φ transforming as a scalar, E parallel-transported).

**T6912 — ★ Overlap commutation.** Prove necessary and sufficient conditions for F₁∘F₂=F₂∘F₁ on U₁∩U₂ for the declared collar family, including φ₁/φ₂ compatibility and varying-plane terms. Orthogonality or equal planes alone are not sufficient unless proved. Compare with S92 8/21.

**T6913 — ★ Order-dependence witnesses.** Minimal witnesses where non-commuting local events on overlapping supports give different outcomes under ∼\_outcome.

**T6914 — ★ Measures on overlaps.** Consistency of transported measures and residues on overlaps under both orders.

**T6915 — ★ Exclusion-law candidate.** Derive or refute a pointwise local condition χ_post(y)<1 throughout the relevant overlap region until re-saturation. A global ball ratio ρ<1 (ball n≥4 at c=1, all stated n at c=2) is only a candidate input, not a local χ bound. Record exact source provenance or `BLOCKED_WITH_EXACT_REASON`.

**T6916 — ★ Exclusion by topology.** Where ρ > 1 (boxes; ball n = 2), exclusion fails and re-trigger is immediate. Classify the regions of model space by topology.

**T6917 — ★ Asynchrony terminal.** `OVERLAP_COMMUTES[condition]`, `OVERLAP_EXCLUSION[law; provenance]` or `ASYNC_ORDER_DEPENDENT[witness]`, with scope.

**T6918 — ★ Triple-overlap cocycle.** For three intersecting supports, consistency of event records, measures and residues; otherwise the obstruction class.

**T6919 — ★ Residue bookkeeping on overlaps.** Residue partition under overlapping events (AD-124), with f_j as a transfer fraction.

**T6920 — ★ Curved or varying geometry.** The tangent-plane linearisation as the first-order term of a local event on a curved body. State error terms and the conditions under which the Euclidean projection is the leading approximation.

**T6921 — Euclidean model regression.** All S92 global-projection results are re-labelled `GLOBAL_EUCLIDEAN_MODEL`; regression on the frozen data.

**T6922 — Update theorem for local maps.** Restate the AD-113 update for collar maps, with AFFINE_MAP, WEAK_STAR_CONTINUOUS and DIRAC_COMPATIBLE visible, and state which are now proved for the candidate map class.

**T6923 — Lean and independent checks.** Commutation conditions on small cases; an independent recomputation of the witnesses.

**T6924 — Provenance rows.** Every Block C verdict.

**T6925 — ★ LOCAL_MAP terminal and document.** One statement covering continuity, axioms, overlap, asynchrony and cocycle. Write `LOCAL_EVENT_GEOMETRY_S93.md`.

## Block D — capacity triad, fibre topology, native occupancy tensor, anisotropy, cluster rule at isotropy, restricted OP19 (T6926–T6945; 20 tasks)

**T6926 — ★ Pre-event capacity.** Re-label T6786 as `CAPACITY_REINDEXED`: B^pre_D = A\_{D−2}/4G_D. Quote the source, flag the literal index mismatch, and note that it is independent of r.

**T6927 — ★ Post-event capacity.** `POST_CAPACITY_CONDITIONAL[fibre topology; normalisation; area law in D−r]` for B^post\_{D,r}. List each premise separately.

**T6928 — ★ Direct rank-r capacity.** Attempt a derivation from the information principle of a capacity that decides a direct rank-r event within one trigger. Result: a derivation, or `DIRECT_RANK_CAPACITY_NOT_DERIVED[missing]`.

**T6929 — ★ Entropy partition.** Attempt to derive S_active + S_residue = S_total from §1.1 (S92 T6790 found no quote). Result: a derivation, or the AD-124 premise retained.

**T6930 — ★ Transfer fraction and residual boundary entropy.** Give f_j the semantics of an active→residue transfer only. Decide whether the residual boundary measure has a native entropy interpretation in D − r.

**T6931 — ★ KK statement by topology (AD-131).** State G\_{D−r} = G_D/Vol_r(F) with topology (S¹ or S¹/ℤ₂), normalisation and induced measure. ℓ is the fibre circumference (AD-122).

**T6932 — ★ Ratios under both topologies.** Ball: ρ_n = nω_n/(2c(n−1)ω\_{n−1}) at c = 1, 2 for n = 2..6, giving c = 1: π/2, 1, π/4, 2/3, 3π/16, and c = 2: all < 1. Box: first-stage subthreshold counts. Prism and convex bounds carried. Every ρ sign carries its topology.

**T6933 — ★ Irreducibility by topology.** Re-run the Path D irreducibility classification under each topology. Prove that c = 1 boxes have none and characterise the c = 2 witnesses symbolically.

**T6934 — ★ Source contraction for U_a.** Recover the §3.7.2 contraction for U_a exactly (weights, ω_a from M_ab, the Weyl term).

**T6935 — ★ Equivariant extension.** Decide whether the symmetric bilinear extension U_ab is the unique O(n)-equivariant symmetric extension agreeing with U_a on every orthonormal frame. Give a proof or a non-uniqueness witness.

**T6936 — ★ PSD criterion.** For U=∫vvᵀdν(v), prove the exact condition xᵀUx=∫(xᵀv)²dν(v)≥0 for every x. Nonnegative ν is sufficient, not necessary. Include a signed-PSD witness ν=2δ_e1+2δ_e2−δ_(e1+e2)/√2 with U=[[3/2,−1/2],[−1/2,3/2]]≻0 and an independently checked signed-Weyl non-PSD witness; state the admissible measure class and precise Ky Fan/monotonicity scope.

**T6937 — ★ Tensor terminal (AD-135).** `TENSOR_NATIVE[contraction]`, `TENSOR_FRAME_LABELLED` (STRICT uses U_a with its frame label) or `TENSOR_EXTENSION[X-UTENSOR]`.

**T6938 — ★ Anisotropy regeneration.** Which of matter, tidal, Weyl, residue and extrinsic terms enter as rank-2 tensors after relaxation (T6742), at which order, and whether any native term fixes the cubic sign (shared with T6900).

**T6939 — ★ Cluster rule at isotropy (K8).** U = cI ⇒ r = n, which violates the endpoint for n ≥ 4. Record `CLUSTER_RULE_REFUTED_AT_ISOTROPY` unless a regenerated anisotropy is native. Isotropy is the regime Path A must decide.

**T6940 — ★ OP19 corrected and the d = 3 theorem.** Correct T6773 counts (equality on 38, 7, 77, 67, 7 of 84, 84, 210, 210, 210). Prove for boxes a≤b≤c: argmin U₁=argmin I₂ iff b²>ac or a=b=c, using P²/A=2+x/y+y/x. This is a geometric theorem for the declared box class; d=3 has no positive physical rank admissible under r≤d−3, so the r=1 theorem is not a physical positive-rank event result.

**T6941 — ★ OP19, d = 4 and 5.** Derive symbolic semi-algebraic regions for argmin U_r=argmin I_{n−r} on boxes, r≤n−2. For every (d,r), report separately whether r≤d−3; non-admissible rows are mathematical OP19 results only, not physical CCDR event selectors.

**T6942 — ★ OP19 on ellipsoids and simplices.** Prove or refute one ellipsoid class and one simplex class with explicit hypotheses; add endpoint-admissibility status for each rank.

**T6943 — ★ OP19, generic and vacuous cases.** Separate generic correlated states (LCG/W90); exclude r=n−1 as vacuous (I₁≡2); keep occupancy and isoperimetric selectors independent absent a bridge theorem. Every row carries mathematical scope and physical endpoint-admissibility status.

**T6944 — Lean, independent checks and provenance.** The OP19 d = 3 theorem, the ball ratios, the PSD criterion and the countermodel.

**T6945 — ★ CAPACITY / TENSOR / OP19 terminal and document.** Write `CAPACITY_TENSOR_OP19_S93.md`.

## Block E — A3 — native selection of the one-line star: GIT, incidence, gluing, countermodel exclusion (T6946–T6970; 25 tasks)

**T6946 — ★ Countermodel catalogue.** Assemble, typed and hashed:

- the S77 multi-line stars (degree-six interior);
- the S83 two-patch configuration;
- the S86 non-NPU stars (71/84).

This catalogue is the acceptance test for every A3 route.

**T6947 — ★ Native group action.** Derive the automorphism group from unselected native P7 algebraic data and define its action on the full star-configuration space. A selected-line stabiliser / Levi may be computed after a line is chosen but cannot select that line. Prove equivariance and non-circularity; otherwise give the exact missing action or `NO_NATIVE_GIT_CONFIGURATION_SPACE`.

**T6948 — ★ Native invariants.** The invariants of star configurations available from P7 operations (Φ trilinear, Jordan norm/trace, Peirce projections, incidence numbers). Compute generators where feasible.

**T6949 — ★ Linearisation (AD-136).** Derive the linearisation and character from P7 data only, with a derivation chain. If none is forced, give `NO_NATIVE_LINEARISATION` and stop Route A with that reason.

**T6950 — ★ Hilbert–Mumford function.** Compute μ(x, λ) for one-parameter subgroups on star configurations under the derived linearisation.

**T6951 — ★ Semistable locus.** Determine the semistable locus on the frozen star data and symbolically where possible.

**T6952 — ★ Stable and polystable loci.** Closed orbits and stabilisers.

**T6953 — ★ Countermodel exclusion.** Test every catalogued multi-line countermodel as unstable/excluded/surviving. Separately prove universal exclusion in the full declared configuration space, or prove the catalogue exhaustive. Finite-catalogue success alone is `GIT_LOCUS[finite-only; ...]`, not A3 selection.

**T6954 — ★ Nonemptiness and stability of the one-line locus.** Prove the one-line locus is nonempty and stable/polystable in the full declared configuration space, not merely among sampled stars.

**T6955 — ★ Equivalence closure.** Prove closure of the selected locus under all allowed equivalences (realisation, star relabelling, Rule 63), including orbit-closure boundary configurations.

**T6956 — ★ Chamber dependence.** If the stable locus depends on a GIT chamber (VGIT walls), the chamber must itself be native; otherwise A3 is chamber-supplied.

**T6957 — ★ Route A terminal.** `A3_SELECTED[GIT; native linearisation; full configuration-space exclusion]` only if every acceptance condition passes. Otherwise report `GIT_LOCUS[finite-only | mismatch]`, `NO_NATIVE_LINEARISATION`, `NO_NATIVE_GIT_CONFIGURATION_SPACE` or `A3_PREMISE[exact reason]`.

**T6958 — ★ Incidence objects.** Stars as (point, family of lines) incidence objects, typed, with the native incidence correspondence.

**T6959 — ★ Incidence schemes and orbit closures.** Classify the incidence schemes and orbit closures (carry S83 tables as regression; no recomputation).

**T6960 — ★ Selection mechanism.** Find a canonical closed orbit or another selection forced by the incidence correspondence that singles out one line, and prove universal multi-line exclusion over the declared domain. A finite sample or refined orbit catalogue is not a selector (Rule 90).

**T6961 — ★ Route B terminal.** `A3_SELECTED[incidence]` or `CLASSIFICATION_ONLY[no selector]`.

**T6962 — ★ Local→global formalisation.** Formalise native local incidence conditions and native overlap compatibility on the star complex.

**T6963 — ★ S83 two-patch test.** Apply the formalised compatibility to the S83 two-patch configuration (each patch A3, union not).

**T6964 — ★ Gluing theorem or stronger countermodel.** Prove local + overlap ⇒ A3 globally (per connected component), or construct a stronger countermodel satisfying all native compatibility conditions.

**T6965 — ★ Route C terminal.** `A3_GLUES[theorem]` or `A3_PREMISE[countermodel]`.

**T6966 — Cross-route consistency.** Compare the loci selected by Routes A–C on shared data.

**T6967 — Effect on P7 conditionality.** Which P7/L1–L4 premises A3's status changes.

**T6968 — Lean and independent checks.** Finite Hilbert–Mumford evaluations and countermodel certificates.

**T6969 — Provenance rows.** Every Block E verdict.

**T6970 — ★ A3 terminal and document.** `A3_SELECTED[…]` or `A3_PREMISE[exact reason]`. Write `A3_SELECTION_S93.md`.

## Block F — native carriers: E_coll → Q constructions or no-go; orientation from an operator determinant (T6971–T6990; 20 tasks)

**T6971 — ★ Typing.** Fix the types: physical reduction data (real, in S_x); L_x ≅ ℂ⁵ with real structure σ; the spinor module; the P7 incidence data. Record L_x ∩ σL_x = 0 at 81/81 (S92) as the starting obstruction.

**T6972 — ★ Clifford-bilinear construction.** For u, v ∈ E_coll, use γ(u)γ(v) on the native spinor module to construct a candidate complex 2-plane, with an explicit formula.

**T6973 — ★ Equivariance, kernel, image and rank.** Prove or refute the stabiliser equivariance, and compute the kernel, image and rank of the construction.

**T6974 — ★ σ-compatibility and recovery of Q.** Does the construction land in L_x and recover the P7 Q at the 81 vertices without Q as input? Give certificates.

**T6975 — ★ Incidence correspondence.** Physical reduction data → a point or isotropic subspace of a native Spin(10) incidence variety (e.g. OG⁺(5,10) / flag), with the construction.

**T6976 — ★ Q as fibre or quotient.** Recover Q from the incidence image as a fibre or quotient; equivariance and naturality.

**T6977 — ★ Hom-space classification, linear.** Classify the equivariant linear maps from the physical representation to the P7 incidence data under the relevant stabiliser (character computation).

**T6978 — ★ Hom-space classification, bilinear.** The same for Λ²/Sym² of the physical representation. If all vanish, give `HOM_NO_GO[map class]` and name the next class (higher tensor or nonlinear).

**T6979 — ★ Q-carrier terminal.** `Q_DERIVED[construction]` or `HOM_NO_GO[classes]` (Rules 72, 91).

**T6980 — ★ Native chiral Dirac-type operator.** Construct, from P7 data only (Clifford/spinor structure on the star complex), a Dirac-type operator with chirality grading; source chain and equivariance.

**T6981 — ★ Determinant and Pfaffian line.** The determinant (or Pfaffian, if skew) line of the operator family over the star complex.

**T6982 — ★ w₁ computation.** Compute w₁ of the derived real determinant line on all 94 triangles and 65 fundamental cycles. Distinguish nontriviality from failure of existence; w₁≠0 obstructs global trivialisation only.

**T6983 — ★ Orientation local system.** Construct the induced native orientation local system and its cocycle; compare with SAME_ROLE monodromy (94/94).

**T6984 — ★ Real-structure involution.** Test a native real-structure involution as a chirality source; prove involutivity, compatibility and its cocycle.

**T6985 — ★ Reproduction test.** Determine whether the native local system / involution reproduces the assignments on all admissible triangles and cycles. A global sign choice or representative-dependent scalar is not acceptable.

**T6986 — ★ ORIENTATION terminal.** `ORIENTATION_LOCAL_SYSTEM_NATIVE[Z2 cocycle]` if native transport reproduces the assignments; additionally `GLOBAL_ORIENTATION_OBSTRUCTED[w₁≠0]` if no global trivialisation exists. Otherwise `ORIENTATION_NOT_DERIVED[exact obstruction]`. Nonzero w₁ alone is not a no-go for a local system.

**T6987 — Non-claims.** Record: the orientation of E_coll does not orient Q; a chosen order of two projective lines is not chirality; Segre scalars are representative-dependent (Rule 93).

**T6988 — Lean and independent checks.** Character computations and w₁ on small cycles.

**T6989 — Provenance rows.** Every Block F verdict.

**T6990 — Document.** `Q_CARRIER_ORIENTATION_S93.md`.

## Block G — bundle and connection; finite spectral triple, Higgs and Yukawa; family kernel theorem (T6991–T7015; 25 tasks)

**T6991 — ★ Principal bundle candidate.** Build a principal bundle over the star complex from native line/plane incidence data, carrying A3 as proved result or explicit supplied premise. Transitions must be well-defined independently of a selected local representative. If using Clifford/spinorial transport, depend explicitly on the successful Block F tasks T6972–T6976; incidence-only construction has its own path. A line stabiliser alone is not a bundle.

**T6992 — ★ Transition maps.** Transition maps from native incidence or spinorial transport, with explicit formulas.

**T6993 — ★ Triple-overlap cocycle.** Check the cocycle on every triple overlap: `BUNDLE_COCYCLE[proved | fails: witness]`.

**T6994 — ★ Connection.** A connection from native algebraic or differential structure; path- and chart-independence of parallel transport.

**T6995 — ★ Curvature and holonomy.** Curvature and holonomy, compared with identity transport (S86) and the twisted W(D₅) comparator (AD-114, PARTIAL).

**T6996 — ★ Action on the fermion bundle.** Action on the candidate fermion bundle, with representation content.

**T6997 — ★ Doublet/triplet splitting.** Search for a canonical invariant complement to the building residue filtration, from an equivariant deformation or a spectral projection of a native operator. Result: a construction, or `FILTRATION_ONLY`.

**T6998 — ★ Bundle/connection terminal.** `CONNECTION_NATIVE[…]` or the scoped NO_GO (AD-116 scope carried).

**T6999 — ★ H_F from P7 modules.** Generate H_F from the P7 algebraic modules (W six-sector 2, 3, 3, 6, 1, 1 under the selected stabiliser), with Lorentz/Clifford action. Nothing imported.

**T7000 — ★ J_F, Γ_F and KO-dimension.** Construct the real structure and grading; compute the KO-dimension (AD-137).

**T7001 — ★ Order conditions.** Order-zero and first-order conditions for A_F acting on H_F.

**T7002 — ★ Admissible D_F.** The space of admissible D_F as an equivariant Hom space. Is it non-zero? Explain the difference from the S74 candidate with D_F = 0.

**T7003 — ★ Inner fluctuations.** Compute the inner fluctuations: does a weak doublet arise, and only it?

**T7004 — ★ Colour-triplet removal.** Is a native symmetry projecting out colour-triplet scalars? Proof or witness.

**T7005 — ★ Yukawa Hom spaces.** Equivariant Hom(fermion ⊗ fermion, Higgs): allowed and vanishing couplings, completeness.

**T7006 — ★ Spectral triple terminal.** `DF_NONZERO[derived]` and `HIGGS_FROM_FLUCTUATION` and `YUKAWA_HOM[…]`, or the exact blocker for each.

**T7007 — ★ Flag bundles.** Derive Fl_ℂ(1,2;5), its tautological bundles, projection to Gr_ℂ(2,5), fibres and transitions from P7 data. Test whether the family is genuinely non-constant (unlike Λ(5)×Gr(2,5)); do not insert the flag variety as a base just because it is available.

**T7008 — ★ P7-derived homogeneous bundle.** A homogeneous bundle and twist derived from P7 data (linked to the Block E linearisation if any). No O(k) chosen for its index.

**T7009 — ★ Index and kernel theorem.** Compute the equivariant index **and** prove a kernel or vanishing theorem that identifies dim ker with the index (or not).

**T7010 — ★ Ext and derived moduli.** Ext groups and derived moduli of P7 modules: is there a canonical multiplicity space, and is its dimension forced?

**T7011 — ★ Anomaly and chirality constraints.** For any candidate family module: net chiral index, anomaly cancellation and representation content, as constraints only (Rule 95).

**T7012 — ★ FAMILY terminal.** `FAMILY_KERNEL[dim F_charged=…; complete-generation kernel theorem]` or `FAMILY_UNDERDETERMINED[missing theorem]`. Verify F_charged is a common multiplicity space for the full chiral-generation representation, not a colour dimension or an index.

**T7013 — Lean and independent checks.** Hom-space dimensions, cocycle checks and index values.

**T7014 — Provenance rows.** Every Block G verdict.

**T7015 — Document.** `SM_CARRIERS_S93.md`.

## Block H — stratification (restricted), synthesis, SST-93, verification, release (T7016–T7040; 25 tasks)

**T7016 — Stratum → layer map.** Using the S83 irrelevance lemma, list for each θ-group stratum the SM layer it could support (field, family). Strata without a layer are deferred and recorded.

**T7017 — ★ k = 5 Cartan subspace.** Build the native g₁ × g₁ → g₂ bracket and the Cartan subspace for E₈/ℤ₅ (S83 blocker), or record BLOCKED_WITH_EXACT_REASON.

**T7018 — ★ k = 5 nilpotent orbits.** Enumerate the 106 nilpotent orbits where feasible, with certificates, or the exact remaining blocker.

**T7019 — ★ Closure order and stabiliser jumps.** Closure order and stabiliser jumps on the enumerated strata.

**T7020 — ★ Strata supporting P7 data.** Which strata support the required P7 representations, incidence data, and the field/family structures of Block G?

**T7021 — ★ Stratification terminal.** A classification with layer support. Not a selector (Rule 90).

**T7022 — ★ Cross-workstream matrix.** Rank identifiability (B) ↔ local maps (C) ↔ Q carrier (F): does any rank-2 relaxation-regime result feed a typed Q construction? Computed, not asserted.

**T7023 — ★ L1–L4 and L2 proof objects.** Recompute over the S93 pool; form L2 proof objects wherever a layer becomes premise-liftable.

**T7024 — ★ Comparator v2.5.** The S92 rows plus the new carrier rows (bundle, spectral triple, family kernel).

**T7025 — ★ STRICT terminal.** Computed from S93 verdicts under AD-94.

**T7026 — ★ SPLIT_ALL and AD-85.** Computed separately; AD-85 pending.

**T7027 — ★ SST-93 and gate v28.** The new layers, provenance and non-claims; all synthetic terminals reachable; negative controls rejected.

**T7028 — ★ Diagram from T-verdicts.** Edges: TransitionState → event class/rank → local map → selector → update → cascade → A3 → Q carrier → orientation → bundle/connection → spectral triple → family. Each status is a declared function of S93 verdicts, recomputed by the verifier.

**T7029 — ★ Star discipline.** 170 verdicts, 0 non-terminal ★.

**T7030 — Writer and narrative map (Rule 96).** `write_session93.py` reads JSON only. Every displayed number is mapped to its row and column, and recomputed by the verifier.

**T7031 — Focused Maven and regression.** `Session93CriticalDerivationTest` plus the coverage manifest; S70–S93 in chunks; the `all1880` scope; CI status.

**T7032 — Independent checks.** `check_independent93.py`: Blocks B–G recomputed without session code.

**T7033 — Verifier.** `verify_session93.py` ≥85 checks: Rules 55–104, prereg order, K2 regression, typed partial direct-rank domains, outcome-fibre identifiability, P-RET-core/augmented separation, countermodel certificates, Rule 90 blacklist and universal GIT scope, signed-moment PSD controls, w₁/local-system distinction, collar derivative/local exclusion provenance and ops89–93; mutation testing.

**T7034 — Formalisation summary.** Lean certificates and negative controls (they must fail).

**T7035 — ★ Archive of FINAL.** `git archive` of the delivered FINAL, with a union manifest checked against its `ls-tree` (path/mode/blob).

**T7036 — ★ Public delta.** Against the actual public head: adds/modifies, DELETE_LIST, MODES and `apply_public_delta.sh`; dry-run = FINAL tree; `WEB_UPLOAD_FIXUP.md`.

**T7037 — ★ Public tree checks.** `check_public_tree.py` CONTENT profile (public vs FINAL; dry-run vs FINAL must PASS) and WEB_UPLOAD profile; never a self-comparison.

**T7038 — Bundle and RELEASE.** `session93.bundle` (refs session80–86, 88–93 and tags); `RELEASE_S93.json` with full SHAs, trees and hashes.

**T7039 — Post-FINAL release record (K8).** Verdict texts for the archive and delta name the FINAL commit and tree, or point to an out-of-tree release record that does; no VERIFY-named release claims.

**T7040 — Report, handoff and pointer.** `SESSION93_REPORT_T6871_PLUS.md` and `SESSION93_HANDOFF.md`; next pointer T7041.

---

# 5. REQUIRED DEPENDENCY ORDER

1. **Block A first.** T6885 (PREREG) is an ancestor of FLOW and touches no `src/main`.
2. **Block B:**
   - T6886–T6888 freeze and implement P-RET-core / augmented selector types before T6889–T6892.
   - T6890 rank-two model is tested only on endpoint-admissible d≥5 strata; T6892 is endpoint rank determination plus separate mechanism test.
   - T6893–T6894 prove telescoping and direct/sequential mechanism equivalence before T6895–T6897.
   - T6897 outcome-fibre rank criterion is not inferred from relaxation non-triviality; T6902 tests premise determination separately.
   - T6898–T6901 are independent of the outcome results.
   - T6902 needs T6897.
3. **Block C:**
   - T6906–T6910 come before T6911–T6919.
   - T6915–T6916 use the Block D ratios (T6931–T6932).
4. **Block D:**
   - T6926–T6930 come before T6931.
   - T6934–T6936 come before T6937.
   - T6940 comes before T6941–T6943.
5. **Block E:**
   - T6946 (catalogue) comes before every route.
   - T6949 comes before T6950–T6957.
   - T6962 comes before T6963–T6965.
6. **Block F:**
   - T6971 comes before T6972–T6979.
   - T6980 comes before T6981–T6986.
7. **Block G:**
   - T6991 uses the T6970 A3 status (premise or result); any spinorial transition map additionally depends on its Block F construction (T6972–T6976).
   - T6999 comes before T7000–T7006.
   - T7008 may use T6949.
8. **Block H:**
   - T7022 follows T6905, T6925 and T6979.
   - T7025–T7028 follow every block terminal.
   - T7035–T7037 must pass before T7038–T7040.

A failed prerequisite makes its dependent ★ tasks `BLOCKED_WITH_EXACT_REASON` or `UNDERDETERMINED`.

---

# 6. IMPLEMENTATION REQUIREMENTS

## 6.1 Architecture

The pipeline is: **Algebra → concrete builder / registered operations → MathTool → typed flow**.

- Extend `CCDRFinitePathAlgebra`, `CCDRFinitePathSession*Operations`, `DAOModuleFlow`, the typed graph, the extension register and the scenario catalog.
- Every Block B–G operation is registered, MathTool-visible, typed, certificate-emitting, tested positively and negatively, and reachable from the typed graph.
- Keep types for DIRECT rank, SEQUENTIAL cascade length and unresolved sequential records disjoint in Java and the typed graph; no coercion from m_cascade to r_direct.
- No parallel engine, no hand-coded result tables, no docs-only substitution.

Operations must never take any of the following as input:

- a target rank or target plane;
- a target linearisation character;
- (Q), an orientation sign, a Higgs content or a family count.

A Q-construction operation takes physical data and returns a candidate plane, which is then compared with the P7 (Q) by a *separate* operation.

## 6.2 Certificates

| Area                     | Certificate                                                                                                                                                    |
| ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Identifiability          | P-RET-core and augmented-selector certificates per model; distinct direct-rank / cascade types; independence pair; telescoping mechanism-equivalence proof; outcome-image disjointness/collision certificates; relaxation witnesses; route input checklists |
| Local maps               | fixed/varying-plane derivative and Lipschitz bounds; pushforward axioms; mass-versus-volume statement; overlap commutation condition; order witnesses; local χ-exclusion provenance; cocycle |
| Capacity / tensor / OP19 | triad labels; topology tables; extension uniqueness; exact quadratic-moment PSD criterion with signed PSD/non-PSD controls; corrected OP19 counts; d=3 theorem; semi-algebraic regions with endpoint-admissibility labels |
| A3                       | full configuration-space definition; native unselected group action; countermodel catalogue hashes; linearisation derivation chain; Hilbert–Mumford values; full-domain loci; universal exclusion or finite-only scope; chamber analysis; gluing theorem or countermodel |
| Q / orientation          | construction formulas; equivariance; Hom-space characters; w₁ values; distinction between global trivialisation and local-system cocycles                         |
| Bundle / triple / family | cocycle tables; connection and holonomy; Hom spaces for D_F and Yukawa; KO-dimension; fluctuation content; index and kernel theorem for complete-generation multiplicity; Ext dimensions |
| Release                  | prereg chain; archive of FINAL; delta dry-run; CONTENT and WEB_UPLOAD profiles; post-FINAL record                                                              |

## 6.3 Discipline

- **Texts:** quoted by blob and line, with no amendment.
- **External results** carry `EXTERNAL_COMPARATOR` / MODULO with their assumptions stated: GIT theory, BWB, Kodaira, noncommutative-geometry spectral-action results, and KK.
- **Numerology firewall:** unchanged.
- **CI:** claim it only if it was actually run.

---

# 7. OUTPUT FILES

```text
SESSION93_REPORT_T6871_PLUS.md
SESSION93_HANDOFF.md
RELEASE_S93.json
WEB_UPLOAD_FIXUP.md
docs/prompts/SESSION93_PROMPT_T6871-T7040.md
docs/audit/AUTHOR_DECISIONS_S93.json
docs/audit/ERRATA_S92_IN_S93.md
docs/audit/RANK_IDENTIFIABILITY_S93.md
docs/audit/LOCAL_EVENT_GEOMETRY_S93.md
docs/audit/CAPACITY_TENSOR_OP19_S93.md
docs/audit/A3_SELECTION_S93.md
docs/audit/Q_CARRIER_ORIENTATION_S93.md
docs/audit/SM_CARRIERS_S93.md
docs/audit/STRATIFICATION_S93.md
docs/audit/SST93_LAYERED_STRUCTURAL_THEOREM.md
docs/audit/PROVENANCE_S93.md
docs/audit/evidence/session93/TASK6871_PLUS_*.json
docs/audit/evidence/session93/preregistration/PR-*.json
formal/session93/
tools/session93/{check_independent93.py, verify_session93.py, write_session93.py, reproduce93.sh, check_public_tree.py, make_public_delta.py, ops93.tsv}
session93.bundle
zip/algebraphysicsflows_session93_source.partNN.zip + UNION_MANIFEST.json   (archive of FINAL)
PUBLIC_DELTA_S93.zip + DELETE_LIST.txt + MODES.txt + apply_public_delta.sh  (against the actual public head)

```

## 7.1 Required report tables

All tables are generated from JSON (Rules 48 and 96):

1. Input/ref state and S93-MERGE classification.
2. AD-131..138, AD-130 and AD-85.
3. Errata K1–K9, including the corrected T6773 table.
4. P-RET-core and augmented-selector axioms with their separate source quotes.
5. Independence pair and certificates.
6. Telescoping class and direct/sequential mechanism-history theorem (not direct-rank history-only unless separately proved).
7. Relaxation witnesses, outcome-image disjointness/collision tests and premise-determination verdict.
8. Route input audits.
9. **RANK_IDENTIFIABILITY.**
10. S_x.
11. Collar continuity and axioms.
12. Overlap commutation and witnesses.
13. Exclusion / asynchrony.
14. Cocycle.
15. **LOCAL_MAP.**
16. Capacity triad.
17. Topology tables.
18. Tensor gate.
19. Anisotropy and the cluster rule.
20. OP19 restricted theorems, each with endpoint-admissibility status.
21. A3 Route A (full configuration space, native action, linearisation, HM, loci, universal exclusion, chambers).
22. A3 Routes B and C.
23. **A3 terminal.**
24. Q constructions and Hom spaces.
25. **Q-carrier.**
26. Operator, determinant, w₁, local system and global-orientability distinction.
27. **ORIENTATION.**
28. Bundle, cocycle, connection and splitting.
29. H_F, J, Γ, KO, order conditions, D_F, fluctuations and Yukawa.
30. Flag bundles, index/kernel, Ext and complete-generation common-multiplicity-space test.
31. **FAMILY.**
32. Stratification with layer support.
33. Cross-workstream matrix.
34. L1–L4 / L2.
35. Comparator v2.5.
36. **SST-93: STRICT (governing) and SPLIT_ALL (separate).**
37. Gate v28 and the diagram.
38. All 170 verdicts with the ★ check.
39. Verification.
40. Release (archive, delta, profiles, post-FINAL record).
41. Limitations and T7041 onward.

## 7.2 Handoff first line

If verified:

> `HISTORY: session93.bundle VERIFIED (refs session80..86, session88..93; Session87 void per AD-86). Preferred: git fetch session93.bundle session93 && git push origin session93:ccdr-derivation-audit (the only route that preserves file modes and dotfiles). If uploading through the GitHub web UI instead: apply PUBLIC_DELTA_S93.zip on top of the current public head <sha>, then follow WEB_UPLOAD_FIXUP.md (delete pax_global_header, create .gitattributes/.gitignore in the editor), then run python3 tools/session93/check_public_tree.py --profile WEB_UPLOAD <new public head> <FINAL>; CONTENT must PASS; MODE-only differences are expected for web uploads.`

Otherwise, state exactly what was delivered.

---

# 8. TERMINAL ACCEPTANCE CRITERIA

1. Exactly 170 tasks, T6871–T7040, with one verdict each; every ★ verdict terminal; 0 violations.
2. S93-MERGE restores the dotfiles and modes. PREREG precedes FLOW and does not touch `src/main` (git-verified).
3. **Identifiability:** P-RET-core and P-RET+selector frozen separately with quotes; direct-rank / cascade domains remain disjoint; independence pair or excluding axiom; telescoping direct/sequential mechanism theorem; direct-rank outcome-fibre disjointness/collision certificate; relaxation witnesses; premise determination tested separately; route input audits (Rules 86, 98–100).
4. **Local maps:** collar continuity and fixed/varying-plane derivative; pushforward axioms and mass-versus-volume distinction; exact overlap condition; local χ exclusion or order-dependence terminal; cocycle; Euclidean projection labelled.
5. **Capacity:** triad labels (no `CAPACITY_DERIVED` without a derivation); topology carried in every ρ or irreducibility claim; tensor gate decided; cluster rule at isotropy recorded; OP19 corrected, with the d = 3 theorem and restricted classes.
6. **A3:** native action on the full unselected configuration space; catalogue exclusion plus universal multi-line exclusion (or exhaustiveness proof); derived linearisation; no Rule 90 repeats; `A3_SELECTED` only with full-domain scope, otherwise finite-only / `A3_PREMISE` with exact reason.
7. **Q / orientation:** Q derived or a scoped Hom-space no-go; orientation local system and global-trivialisation status reported separately; non-claims recorded.
8. **Bundle / triple / family:** the cocycle is checked; a connection or scoped NO_GO is reported; H_F is generated from P7 modules; D_F is derived or blocked; Higgs arises only from inner fluctuations; Yukawa Hom spaces are complete; family count is only via a kernel theorem. `F_charged` is the common multiplicity space for complete chiral-generation content, not a single representation dimension or index.
9. **Stratification** is restricted to layers and is not a selector.
10. **SST-93:** STRICT governs; SPLIT_ALL is separate; AD-85 pending; the diagram comes from T-verdicts.
11. **Verification:**
    - focused tests and S70–S93 regression;
    - independent checks;
    - a verifier with ≥ 85 checks and mutants;
    - narrative numbers recomputed (Rule 96);
    - the K2 regression.
12. **Release:** archive = FINAL; delta dry-run = FINAL; CONTENT and WEB_UPLOAD profiles; post-FINAL record; full SHAs; bundle; handoff with the T7041 pointer.

Any breach fails acceptance. A scientifically valid underdetermined, premise-independent or no-go result is acceptable; a fabricated law, selector, map or count is not.

---

# 9. FINAL RESPONSE FORMAT

1. **RANK_IDENTIFIABILITY:** direct-rank outcome-image test; premise independence/determination under P-RET-core and augmented selector; telescoping mechanism-history result; relaxation ordering; route inputs.
2. **Local maps:** continuity, axioms, overlap, asynchrony, cocycle.
3. **Capacity triad, topology, tensor, cluster rule, OP19.**
4. **A3:** each route's result and the terminal.
5. **Q-carrier and orientation.**
6. **Bundle/connection, spectral triple (D_F, Higgs, Yukawa), family.**
7. **Stratification** (restricted); cross-workstream matrix; SST-93 (STRICT governing, SPLIT_ALL separate).
8. **Errata K1–K9 and AD compliance** (AD-130 and AD-85 pending).
9. **Verification and release:** prereg order, tests, independent checks, verifier and mutants, archive, delta, profiles, full SHAs.
10. **Author questions:** AD-139 onward, only where a genuine decision remains, each with a default.
11. **Next pointer:** T7041.

**END OF SESSION 93 PROMPT — T6871–T7040 (EXACTLY 170 TASKS).**