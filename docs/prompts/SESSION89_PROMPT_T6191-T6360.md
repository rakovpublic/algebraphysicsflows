# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 89 — 170-TASK DECISIVE STRUCTURAL / ALGEBRAIC PROGRAMME: LOCAL-SM THEOREM OVER SCOPED B89, ORIENTED A1 EDGES, GLOBAL ORIENTATION, AND THE k → k−1 CASCADE AS THEIR NATIVE SOURCE (SST-89)

| Item | Value |
|---|---|
| Allocation | T6191–T6360, exactly 170 tasks |
| Mode | Structural/algebraic, implementation-first, falsification-first, terminal-theorem |
| Date | 18 December 2026 |
| Repository | https://github.com/rakovpublic/algebraphysicsflows |
| Branch | `ccdr-derivation-audit` |
| Task pointer | T6191 |
| Decision state | AD-65..75 answered; AD-76..85 defaults pending; AD-86..91 new/defaults pending, except AD-87 answered YES by the author (18 Dec 2026). Defaults are not author decisions. |
| Primary scope | P7 SM chain, separated into LOCAL, CASCADE, SELECTION, FIELD and FAMILY layers |
| Secondary scope | P1, P8 and P9 only through proved maps. D-STRAT remains subordinate under AD-75. |
| Next pointer | T6361 |

---

# 0. MISSION AND NON-NEGOTIABLE RULES

Session 88 ended with the binding STRICT terminal `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`; `SPLIT_ALL` produced an alternative `SM_STRUCT_CONDITIONAL[P*; L1..L4]`, subject to AD-85. Session 89 must not blur that distinction.

Session 88's local A1-edge calculations report the following results:

- compact gauge algebra reported as `su(3) ⊕ su(2) ⊕ u(1)`, with the Lie-type statement modulo the Cartan–Killing classification theorem;
- a 16-dimensional `S+` representation matching the SM16 target table;
- primitive `6Y` charge lattice `{−4, −3, 0, 1, 2, 6}`;
- chirality and anomaly matches under the Session88 comparator;
- Higgs, SM Yukawa, explicit doublet–triplet field and family multiplicity remain `NOT_DERIVED` or `UNDERDETERMINED`.

These are Session88 evidence and regression targets, not axioms. Session89 must independently revalidate each LOCAL claim under the orientation-aware comparator. An `EXACT_MATCH` copied from a previous comparator is not a proof certificate.

Session88 found that the local outputs are invariants of the A1-edge orbit, while selection and field outputs were still partly P*-dependent. Its audit then identified the following defects, all binding for Session89:

**F1 — circular ablation.** Session88 statuses and output classes still depended on atom-name membership; the reported ablation had 576 cells and zero `CHANGED` cells. Re-execute constructions on the ablated semantic objects. No status may be assigned from `P.contains(atomName)`.

**F2 — hidden orientation Z2.** The Session88 cut used one endpoint, `g″ = l_c ∩ ker tr(P_{1/2}(e_x)·)`. The two endpoint central directions `X_x` and `X_y` were not treated symmetrically. Reversing the edge may exchange standard and flipped assignments even when the unordered charge multiset is identical. This is a theorem target, not a hard-coded expected result.

**F3 — X_TENSOR double count.** `X_TENSOR^alg` is already `DERIVED_OVER[I88]`; it must enter B89 with exactly that scope. Only the Lorentz part stays in the premise pool under AD-90.

**F4 — literal family count.** Session88 flow contained a literal `3`. All counts and multiplicities must come from frozen premise semantics or proven constructions. Literal scanning is required.

**F5 — selection gates instead of constructing an edge.** Session88 selected an example edge after testing a premise. Session89 must construct the edge from a native cascade history whenever the cascade route is evaluated.

**F6 — unresolved delivery/formalisation work.** Session88 had non-★ `PARTIALLY_PROVEN` tasks, OPEN packaging/SHA tasks and no completed Lean/Mathlib formalisation. Session89 must close or truthfully re-label its own such issues; no history, archive or CI claim may be fabricated.

## 0.1 Central mission: separate local algebra from the physical source

Session89 has two central research questions and three additional closure layers:

1. **LOCAL:** What follows from the scoped base theory and an *oriented* native A1 edge, without any P* selection premise?
2. **CASCADE:** Does the CCDR hard-core sequence `k → k−1 → k−2` natively produce a coherent ordered two-fold history and hence an oriented A1 edge?
3. **SELECTION:** Does the produced edge glue coherently across localities, yielding A3/NPU or an explicit residual premise set `Q*`?
4. **FIELD:** Does fold-reflection transport define a genuine choice-free connection, and do the algebraic/Lorentz field requirements pass?
5. **FAMILY:** Do native extension or history constructions produce a common family multiplicity space, rather than a declared count or raw count of histories?

A LOCAL theorem may be successful while the CASCADE theorem is `SEQUENTIAL_RULE_ONLY`. Do not imply that proving a local A1-edge algebra proves that CCDR natively produces such an edge.

## 0.2 Required layered theorem

SST-89 must report each layer independently:

| Layer | Required meaning |
|---|---|
| LOCAL | `LOCAL_SM_DERIVED_OVER[B89_scoped + oriented A1 edge]`, or exact obstruction. Imported Session86/88 dependencies retain their original scopes. |
| CASCADE | Exactly one of `SEQUENTIAL_CASCADE_DERIVED`, `SEQUENTIAL_CASCADE_CONDITIONAL[Q*]`, `SEQUENTIAL_RULE_ONLY`; a separate `MULTI_DIM_EVENT_READING[...]` may be reported but never replaces the hard core. |
| SELECTION | L1/L2/L3/L4 as in S88, now with cascade-history semantics in M89 and computation-derived ablation. |
| FIELD | Separate terminals for X_GAUGE, SEL_B algebraic/Lorentz pieces, Higgs candidate and X_TENSOR^Lorentz. |
| FAMILY | Symbolic/extension/history result, or `UNDERDETERMINED` with exact category/parameter. |

The overall terminal is exactly one:

- `SM_STRUCT_DERIVED_OVER[I89]`
- `SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]` (omit `Q*` only if no cascade premise is needed)
- `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`
- `SM_STRUCT_OBSTRUCTED`

The overall terminal must be evaluated by code from the layer verdicts and the frozen truth table in PR-GATE-24. It must not be selected by narrative judgement.

A clean negative is decisive. Examples: no native post-fold update; no selector on a degenerate eigenspace; no history coherence; orientation remains an unresolved Z2; reflection transport depends on a choice of fold pair; or a necessary local representation claim is falsified.

## 0.3 Hard-core invariants — do not alter

The CCDR P7 hard core remains the local asynchronous one-dimension-at-a-time reduction with local saturation `χ_D^sat → 1`. It is a formal premise under AD-54. Session89 investigates how repeated one-dimensional transitions may form a coherent history; it does not replace or weaken the hard core.

The two-step chain

`X_k --F_k--> X_{k−1} --F_{k−1}--> X_{k−2}`

contains two sequential one-dimensional folds. A two-plane `Π = span(m,n)` generated by these folds is not a simultaneous two-dimensional collapse event.

Keep these quantities distinct in all reports and code:

- `n_enc`: encoded directions removed at one encoding boundary;
- `n_geom`: geometrical fold rank for a stated reading;
- `n_large`: large-dimension reduction count under an explicitly stated threshold;
- `n_retrig`: number of re-triggered steps;
- `N_events`: number of physical events, not inferred from the algebraic fold plane;
- `n_peaks`: expected observable residue peaks, not event count.

No quantity determines another unless an explicit theorem supplies the map.

**Numerology firewall:** no rates, times, couplings, masses or cosmological numbers enter or leave Stream T. The physical-gate count remains `0/54` unless independently changed by an authorised future decision. Session89 does not alter the numerology firewall.

Nothing is adopted merely by running Session89. AD-64, AD-65 and AD-70 remain NOT YET. FSB remains `CONDITIONAL_ON_PRINCIPLE` under AD-60.

## 0.4 Implementation architecture

Pipeline:

`algebra → concrete builder / registered operations → MathTool → typed flow`.

No parallel engine, wrapper engine or docs-only derivation. Extend the existing CCDR finite-path algebra, registered session operations, extension register, scenario matrix and typed graph. Use Maven and the existing test architecture.

New cascade objects:

| Object | Initial epistemic status |
|---|---|
| `TransitionState` containing native `χ_k, U_a, ω_a, M_ab, I_k, G_k` matching and fold address | Native only to the extent supported by predating definitions; record each field's source/scope |
| `FoldSelector` | Reading-labelled until frame-covariance/frame-freeness theorem passes |
| `FoldDictionary` / `D_FOLD` candidates | Reading-labelled / TARGET_SHAPED unless natively derived |
| `TransitionUpdate` / `F_k` candidates | Reading-labelled until a native update theorem passes |
| `CascadeHistory` | Open until ordered transitions, provenance and compatibility are implemented |
| `HistoryComparator` | Native operation; it may return path-dependence or non-uniqueness |
| `OrientedA1Edge` | Constructed only from the computed ordered history, not searched or supplied as a target |
| `OrientationCover` | Native combinatorial object only after its base and fibres are defined; a global section is not assumed |
| `FoldTransport` | Candidate; it is not a connection until all AD-61/rule-22 conditions pass |

Every cascade operation consumes a `TransitionState` and a frozen candidate identifier. It must not accept a target edge, target plane, desired orientation, A3 flag or expected SM output as an input.

The Session88 `BiCayleyStandardModelChain.of(e1,e2)` / `ofModel(...)` may be used as a parametrised local algebra builder and regression oracle. `get()` is allowed only after new outputs are frozen, as a legacy regression oracle; it is forbidden as the S89 flow input.

Lean checks certificates only (AD-55). Attempt Lean/Mathlib installation using the documented research toolchain route; report unavailable tooling honestly. No claim of formal proof without a checked proof artifact.

## 0.5 Status vocabulary

Carry all S88 task verdicts and layer labels. Add:

**Transition/selector:**
- `TT_FRAME_COVARIANT_LINE[selector]`
- `TT_FRAME_FREE[selector]`
- `TT_CONDITIONAL[frame]`
- `TT_DEGENERATE[multiplicity]`
- `TT_UNDEFINED[exact-domain]`

`TT_FRAME_COVARIANT_LINE` means a one-dimensional eigenspace is selected equivariantly as a line; it does not supply an orientation or a temporal order. `TT_FRAME_FREE` is stronger and requires the full relevant native symmetry statement.

**Update/retrigger/history:**
- `UPDATE_FORCED[rule]`
- `UPDATE_READING[rule]`
- `UPDATE_UNDERDETERMINED[parameter]`
- `RETRIGGER_DERIVED[domain]`
- `RETRIGGER_CONDITIONAL[Q*]`
- `HISTORY_UNIQUE`
- `HISTORY_CONVERGENT[scope]`
- `HISTORY_PATH_DEPENDENT[witness]`

**Cascade:**
- `SEQUENTIAL_CASCADE_DERIVED`
- `SEQUENTIAL_CASCADE_CONDITIONAL[Q*]`
- `SEQUENTIAL_RULE_ONLY[failed-step]`
- `MULTI_DIM_EVENT_READING[reading]` (separate non-primary reading only)

**Orientation:**
- `ORIENTED_BY[datum]`
- `ORIENTATION_FREE_Z2`
- `ORIENTATION_COVER[base]`
- `ORIENTATION_SECTION[scope]`
- `ORIENTATION_OBSTRUCTED[witness]`
- `ORIENTATION_PATH_DEPENDENT[cycle]`
- `STANDARD_ASSIGNMENT`, `FLIPPED_ASSIGNMENT` as descriptive assignment labels, never adopted target labels.

**Transport:**
- `TRANSPORT_MAP_ONLY`
- `TRANSPORT_CHOICE_DEPENDENT[witness]`
- `PROJECTIVE_SPIN_LIFT[Z2]`
- `CONNECTION_DERIVED[scope]`
- `CONNECTION_NO_GO_SCOPED[scope]`

**Local theorem:**
- `LOCAL_SM_DERIVED_OVER[B89_scoped+oriented-edge]`
- `LOCAL_SM_CONDITIONAL[Q]`
- `LOCAL_SM_OBSTRUCTED[witness]`

One status per cell. No ★ task may end `PARTIALLY_PROVEN`. A task may be `UNDERDETERMINED`, `BLOCKED_WITH_EXACT_REASON`, `FALSIFIED`, or `OPEN` if its mathematical target fails or its prerequisite is genuinely absent.

## 0.6 Anti-laundering rules — carry rules 1–40; add rules 41–48

**Rule 41 — computed status only.** Flow and ablation statuses come from executing the construction on the actual ablated premise semantic objects. Atom-name checks, output-index exceptions, and hard-coded status classifications are invalid. A premise's absence must remove or invalidate the semantic object, not merely flip a Boolean.

**Rule 42 — orientation honesty.** Every orientation-dependent output records the actual orientation datum and provenance. Standard and flipped assignments are both computed. Equality of charge multisets does not prove orientation independence. Orientation can be called native only when its orientation datum is native/derived and the orientation section/coherence theorem is proved over the relevant complex.

**Rule 43 — sequential is not simultaneous.** A plane generated by two sequential one-direction folds does not imply a simultaneous rank-two event. Event counts must never be inferred from `dim Π` or `n_geom` without a separate physical theorem. Multi-dimensional event readings remain explicitly separate.

**Rule 44 — frame covariance versus sign/order.** A simple eigenspace of `M_ab` may define a frame-covariant line. A line is not an oriented vector. The reflection `r_n` is sign-independent, but a time-ordered pair of folds requires an independent native ordering datum. At degeneracy, the full eigenspace is reported; no preferred vector may be selected without an additional invariant.

**Rule 45 — no retro-fitting.** All selector, update, dictionary, orientation and history candidates are frozen in `PR-CAS89` before any A1-edge, A3, orientation or SM comparison. A candidate introduced or selected because it yields the desired A1 edge, A3, NPU, standard orientation or SM16 is `TARGET_SHAPED` unless supported by predating source text independent of the target.

**Rule 46 — declared-value provenance.** Every count, dimension, multiplicity and coefficient enters through a frozen typed semantic object or a proved construction. No literal family count, coordinate, orientation, fold vector or SM target may be embedded in a production builder. The verifier scans builders and registered-operation source files for prohibited target literals and fixed-coordinate dependencies.

**Rule 47 — spin-lift discipline.** A vector-space orthogonal transformation may have two Spin lifts differing by the central element. If transport acts on `S+`, the lift ambiguity must be resolved by native history data or the result is projective/ambiguous. Do not silently choose a sign.

**Rule 48 — global orientation discipline.** Local edge orientations define a two-sheeted orientation cover. A global oriented SM assignment requires a section of that cover compatible with edge transitions and cycle holonomy. Local conjugacy or local arrows do not prove global orientability.

## 0.7 Do not repeat, except as regression

Do not repeat:

- S88 L2 exhaustive `2^19 / 2^20` enumeration for its own sake; rerun only for changed `U_PM89`, changed X_TENSOR pool and cascade semantics;
- S88 EDGE-LEVI and compact transitivity over the 129 edges, except orientation-sensitive regression and independent validation;
- S88 symbolic BWB of irreducible bundles, except targeted regression needed for extension/FAM work;
- S86 closure enumeration;
- S85/S86 Stream T reading tables, except as frozen baseline/regression;
- the `k=5` D-STRAT classification;
- the NPU equivalence theorem already certified in S86/S88, except checking its use in the new M89 semantics.

---

# 1. INPUT STATE, REPOSITORY PREFLIGHT AND PROVENANCE

## 1.1 Repository preflight

At execution, fetch the live branch head and record HEAD, parents, tree, branch cleanliness, runtime, Java/Maven versions, operation count, graph counts and task pointer in machine-readable form. Do not trust prompt-preparation metadata if the branch has moved.

Prompt-preparation snapshot (must be verified, not assumed):

- Public branch snapshot: `90169fc3432cf8e968e6deea15de3071adac45ac` (`upd`, the twelfth squashed upload), reported parent `29d5e559`.
- S88-FINAL abbreviated reference in the S88 report: `4d529a4d`; the public API lookup did not resolve this abbreviated identifier. Resolve the full commit from `session88.bundle` and its tags/refs. Do not guess the suffix or substitute another commit.
- S88 bundle commit sequence as reported:
  - merge `dfdd1e40`
  - PREREG `53411270`
  - FLOW `85a6a846`
  - RESULTS `c186f8ad`
  - VERIFY `5eafe312`
  - FINAL `4d529a4d` (resolve full SHA from bundle)
- Session87 was not run and has no bundle/history in the S88 handoff. Under AD-86 default YES, Session87 is void. Bundles carry refs session80–86, session88 and session89; never invent session87 history.
- The expected S89 preregistration merge is a two-parent merge of the verified live snapshot and the resolved S88-FINAL commit, preserving the S88 tree and restoring history/metadata as required. If the two trees differ beyond the documented mode/metadata changes, stop and report exact differences; do not blindly use `-s ours` or overwrite work.

Verify `session88.bundle` with `git bundle verify`, enumerate its heads/tags, resolve all required full commit IDs, and confirm the S88-FINAL tree. Compare the branch snapshot with S88-FINAL; record all paths, modes and blob changes.

## 1.2 Session88 baseline — frozen input facts

The S88 report records:

- STRICT terminal `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`; `SPLIT_ALL` alternative conditional.
- `B88 = X10 + X22 + X23b` with imported source scopes retained (`I86` for the relevant X22/X23b theorems); Variant A places X23a definition in B, Variant B leaves it in the pool.
- Four L2-minimal sets in Variant A, minimum size 5; corresponding Variant B sets include X23a.
- L2 proof kernel with universal and universally-definitional rules; finite-scope and L1-only rules excluded.
- Tripotent/pure-spinor/Peirce data and A1 incidence computed on the S88 building sample.
- EDGE-LEVI dimension table: edge stabiliser 28, derived 26, radical 17, nilradical 15, Levi dimension 11, reductive dimension 13, compact part 13, `g″` dimension 12.
- `g″` uses the first endpoint cut `l_c ∩ ker tr(P_{1/2}(e_x)·)`.
- Comparator v2 reported exact gauge, SM16, charge lattice, chirality and anomaly matches; SM15 partial; Higgs, Yukawa, doublet–triplet and families not derived.
- Associated graded dimensions `dim N = 3`, `dim Q = dim(L_x/N) = 2`; Ext results depend on the named module algebra; no genuine connection was established.
- [FAM] remains `UNDERDETERMINED[C_ext ∪ C_label]`; irreducible-bundle result is scoped and modulo BWB.
- `X_TENSOR^alg = DERIVED_OVER[I88]`; `X_TENSOR^Lorentz = BLOCKED`.
- `0/54` N-gates and HC unchanged.
- Verification reported focused Maven 8/0, regression 134/0, Python 24/24, verifier 29/29 and mutation tests 22/22; CI not run. S88 ZIP/bundle/SHA completion is described in report/handoff and must be independently checked from the delivered artifacts.

These are baseline data only. Reproduce the relevant results under the S89 tree and upgrade only with new certificates.

## 1.3 Required input files

Retrieve from the resolved S88-FINAL tree and verify blob hashes:

- `SESSION88_REPORT_T6021_PLUS.md`, `SESSION88_HANDOFF.md`, `docs/audit/SST88_FOUR_LAYER_STRUCTURAL_SM_THEOREM.md`;
- all `docs/audit/*_S88.md` and `docs/audit/evidence/session88/*`;
- `Session88Semantics.java`, `Session88Flow.java`, `Session88Clifford.java`, `Session88Comparator.java`, `Session88Family.java`, `Session88Terminal.java`, `BiCayleyStandardModelChain.java`;
- Session88 verifier, independent Python checker, Maven tests, typed graph and registries;
- `CASCADE_HISTORY_ROUTE_S83.md`, `SESSION83_REPORT_T5171_PLUS.md` with tasks T5209, T5210, T5215 and T5224;
- `CCDR_DIMENSIONAL_TRANSITION_S85.md`, `TASK5511_PLUS_TRANSITION_READINGS.json`, `STREAM_T_PART_I_S86.md`;
- S85 transition-state, selector and iso-box operations, their preregistration and exact source quotations;
- `Session88_audit.md` if present. If absent at the exact path, search the S88 report/evidence and record absence; do not invent it;
- predating CCDR v7.10 and Synthesis v3.9 blobs, including hashes `6ed06504` and `9ac4bba1` if verified from repository objects.

The S83 cascade facts to reproduce are:

- Single fold: `M(n)p` is pure of opposite chirality; `dim(L ∩ r_n L)=4`; not an A1 edge in the tested cases.
- Two folds: `N(m)M(n)p = g(m,n)p + 1/2 Ψ(m,n)`; A1 incidence when `Π=span(m,n)` and `Π∩L=0`; then `N=L∩Π^⊥`.
- Same-plane fold pairs in the S83 tests produce A1 labels on one line/A3; different planes can produce different N and shared-vertex non-A3 patches.
- `Π → [m̄ ∧ n̄]` was many-to-one in the tested mapping; the existing realisation was endpoint-adaptive, not a canonical native fold-plane map.
- D_FOLD and H_UNIQUE were TARGET_SHAPED, not adopted.

## 1.4 Preflight stop conditions

If S88 bundle/history cannot be verified, do not claim a verified S88 base. Continue only in a detached evidence mode if the S88 tree and files are independently available, mark merge/history tasks BLOCKED, and do not create a fabricated commit chain.

If a source file is absent or differs from the prompt-preparation snapshot, the live repository wins. Record the difference and adapt the tasks without changing the 170 task IDs.

---

# 2. AUTHOR DECISIONS — SESSION 89

Write all decisions and defaults to `docs/audit/AUTHOR_DECISIONS_S89.json`. An unanswered default is a provisional execution policy, not an author answer and not an adoption.

## 2.1 Carried decisions and pending decisions from S87/S88

AD-1..AD-75 are carried. Important binding state:

- AD-41 strict;
- AD-47, AD-51, AD-57, AD-64 and AD-65 remain NOT YET;
- AD-52..56 and AD-58..63 YES as previously recorded;
- AD-70 remains NOT YET;
- AD-75 NO: D-STRAT subordinate unless a direct dependency is proved.

Pending defaults:

| AD | Question | Default until author answers | Binding consequence |
|---|---|---|---|
| AD-76 | Put X23a's AD-2 definition in B? | YES; report both variants | Definition only; no new premise adoption |
| AD-77 | Require flow-produced scalar doublet for SM Yukawa? | YES | Without it Yukawa is NOT_DERIVED; W-internal trilinears are separate |
| AD-78 | Require a general A1-edge transitivity theorem? | YES | Finite conjugating elements are checks, not the theorem |
| AD-79 | Require proof objects or checked universal soundness for L2? | YES | A construction in one model is not entailment |
| AD-80 | Preserve imported result scopes? | YES | All imports retain exact source scopes, including I86/I88 |
| AD-81 | Exclude arbitrary direct sums as family evidence? | YES | Direct sums cannot manufacture geometry-selected multiplicity |
| AD-82 | Fix U(1) normalisation from native primitive lattice? | YES | No target-fitted rescaling |
| AD-83 | Keep BWB MODULO unless formally established? | YES | Native Weyl calculations do not prove BWB itself |
| AD-84 | Require all structural outputs from B alone for DERIVED? | YES | Full theorem cannot hide a required P*/Q* premise |
| AD-85 | Apply alg/Lorentz split uniformly to field atoms? | YES | Report STRICT and SPLIT_ALL; governing policy remains pending until answered |

## 2.2 New decisions

| AD | Question | Status/default | Binding consequence |
|---|---|---|---|
| AD-86 | Declare Session87 void because it was never run? | Default YES | Bundles carry S80–86, S88 and S89; handoff explicitly says S87 void/not included |
| AD-87 | Reopen Stream T as cascade-derivation stream within structural scope? | ANSWERED YES by author, 18 Dec 2026 | Investigate native cascade; hard core unchanged; no numerology; readings remain readings unless derived |
| AD-88 | May the cascade arrow orient A1 edges? | Default: evaluate as a reading | `ORIENTED_BY[cascade]` is native only if F_k, fold dictionary and history ordering are native/derived |
| AD-89 | Evaluate S-EIG-1 as frame-covariant form of S-FRAME? | Default: evaluate as a reading, not adopted | S-FRAME remains verbatim primary under AD-58; distinguish covariant eigenspace line from orientation/order |
| AD-90 | Move X_TENSOR^alg into B89 with I88 scope; leave only Lorentz part in pool? | Default YES | No name-based STRICT exemption; retain a S88-pool variant for comparison |
| AD-91 | Evaluate fold-reflection transport as a candidate connection? | Default: candidate only | Must pass choice-freeness, composability, invertibility and nontrivial holonomy under rule 22 / AD-61 |

---

# 3. MATHEMATICAL TARGETS AND REQUIRED DEFINITIONS

## 3.1 Scoped base theory B89 and premise pool

Define the imported-scope base explicitly. Do not erase the I86/I88 dependencies.

`B89_scoped = B88_scoped + X_TENSOR^alg`, where:

- `B88_scoped` contains the predating native objects and the S88 base constituents X10, X22, X23b, plus X23a as a definition if AD-76 is used;
- X22/X23b and any dependent derived theorem retain their exact `I86` scope where stated;
- X_TENSOR^alg enters only as `DERIVED_OVER[I88]` under AD-90, not as an unrestricted axiom;
- all source blobs and theorem dependencies are frozen in `PR-B89`;
- if any imported result is re-proved independently from a narrower base, record that as a new theorem rather than silently dropping its old scope.

Write the local theorem with scope visible, for example:

`LOCAL_SM_DERIVED_OVER[B89_scoped + oriented_A1_edge]`.

This is not an unconditional derivation from the CCDR hard core alone. Any later claim `DERIVED_OVER[I89]` must carry every imported scope or eliminate it with a new proof.

`U_PM89` is the S88 candidate universe with:

- X23a moved into B under Variant A, retained as a pool item under Variant B;
- X_TENSOR replaced by `X_TENSOR^Lorentz` in the primary pool if AD-90 default is active;
- an explicit S88-pool compatibility variant retained for regression;
- cascade atoms CLIFFOLD, D_FOLD, H_UNIQUE, N_DIST and any new fold/update/orientation candidates represented by typed semantics;
- NPU, MAX_INSTABILITY, FSB and P_KN_DEG treated as separate typed premises, grouped only by their role; no equivalence is assumed beyond proved theorems.

Re-run L1–L4 on Variant A/B × STRICT/SPLIT_ALL. Do not inherit S88's minimal antichain as an L2 result after changing the pool or semantics.

## 3.2 LOCAL-SM theorem for an oriented A1 edge (Block B)

For an oriented edge `e⃗=(x→y)`, prove or refute each item independently.

### L-a. Edge-Levi centre and canonical central cuts

The reported centre is two-dimensional:

`z(l_c) = span(X_x, X_y)`.

Do not interpret “enumerate every native linear functional” as finite enumeration of all functionals. Freeze in `PR-LOCAL89` a finite list of geometrically distinguished, equivariantly constructed candidates:

1. endpoint Peirce trace `A ↦ tr(P_{1/2}(e_x) A)`;
2. reverse-endpoint Peirce trace `A ↦ tr(P_{1/2}(e_y) A)`;
3. Killing-form orthogonality functionals against endpoint stabiliser/centre generators;
4. pure-spinor scalar functionals obtained from the native pure-spinor pair and its polarisation;
5. any additional functional justified by a predating definition, with source hash and equivariance statement.

Classify all projective nonzero functionals on the two-dimensional centre abstractly (a projective line of cuts), then identify which distinguished candidates are canonical under the oriented edge stabiliser.

For each candidate cut:

- compute exact real rank and kernel dimension;
- check Lie-bracket closure;
- compute derived algebra, centre and compact real form;
- compute exact Cartan/root data (not dimension-only identification);
- derive the action on `S+` and primitive charge lattice;
- determine whether the cut is invariant/equivariant under edge-preserving transformations;
- identify how it transforms under edge reversal.

A 12-dimensional kernel by itself is not proof of `su(3) ⊕ su(2) ⊕ u(1)`.

### L-b. Orientation reversal theorem

Compute independently:

`g″_{x→y}` and `g″_{y→x}`.

Test whether they are distinct subalgebras, determine their intersection, and compute both full representation decompositions. The target claim to test—not assume—is:

- both contain a common `su(3) ⊕ su(2)`;
- their chosen central U(1) directions differ;
- their unordered `(representation, 6Y)` multisets may agree while endpoint-specific assignments are exchanged;
- the proposed exchanges `e^c ↔ ν^c` and `u^c ↔ d^c` are verified or refuted by exact highest-weight and intertwiner data.

Construct the reversal element in Spin(10) (or the correct structure group), prove it normalises the appropriate Levi/parabolic data, and prove its action on `X_x,X_y`, the central functionals and spin modules. A single sample conjugating matrix is not a general theorem.

### L-c. Unoriented invariants

Prove exactly which outputs survive reversal. Candidate invariants include:

- common `su(3) ⊕ su(2)` subalgebra;
- the two-dimensional edge-Levi centre as an unoriented vector space;
- unordered representation/charge multiset, if verified;
- chirality and anomaly polynomials, if verified componentwise.

Do not mark an endpoint assignment, hypercharge generator or standard/flipped label as unoriented merely because its spectrum as an unordered multiset is unchanged.

### L-d. LOCAL-SM theorem

For each output—gauge Lie algebra, compact real form, `S+` decomposition, primitive `6Y` lattice, endpoint assignments, chirality, anomalies—produce an L2 proof object or checked universal soundness theorem from `B89_scoped + oriented A1 edge`.

The LOCAL theorem must explicitly exclude P*, Q*, cascade history and a physical gauge/Higgs field unless a stated output genuinely consumes them.

Terminal:

- `LOCAL_SM_DERIVED_OVER[B89_scoped+oriented-edge]`;
- `LOCAL_SM_CONDITIONAL[Q]` with exact additional assumptions;
- `LOCAL_SM_OBSTRUCTED[witness]` only for a genuine contradiction/falsification.

Revalidate the S88 representation and comparator results. Do not assume the old dimension/rank heuristic proves Lie type. Derive Cartan matrices from root systems/Cartan data and prove ideal simplicity/compactness.

## 3.3 CASCADE programme (Block C): five theorems T1–T5

All candidates are frozen in `PR-CAS89` before any edge/A3/SM outcome is inspected. The cascade must start from `TransitionState`, not a desired vector or edge.

### T1. Native selector and frame behaviour

Primary S-FRAME remains the verbatim S85/S86 rule under AD-58. Evaluate S-EIG-1 (simple lowest eigenspace of `M_ab`) as a separate reading under AD-89.

Required distinctions:

- `S-FRAME`: `argmin_a U_a`, frame-indexed; preserve the S86 rotated-frame counterexample;
- `S-EIG-1`: lowest eigenline of `M_ab`, which may be frame-covariant on the simple-eigenvalue locus;
- `S-EIG-M`: multiplicity-aware comparison reading;
- sign-free line versus oriented vector;
- order/time datum for sequential folds, which an eigenspace line alone does not supply.

Prove equality on simplices only if it holds; analyse general boxes and symbolic state families. Test the explicit rotation `(3/5,4/5)`. For a simple eigenvalue, prove equivariance under the full native frame symmetry group. At multiplicity `m>1`, report `TT_DEGENERATE[m]` and identify the stabiliser symmetry preventing a canonical one-dimensional choice. Do not select a preferred vector from a degenerate eigenspace.

Possible results:

- `TT_FRAME_COVARIANT_LINE[S-EIG-1]` on a rigorously stated generic locus;
- `TT_FRAME_FREE[S-EIG-1]` only if the stronger full-symmetry requirement passes;
- `TT_CONDITIONAL[frame]`, `TT_DEGENERATE[m]` or exact obstruction.

### T2. Transition update

Determine whether the native CCDR objects define an actual map:

`F_k : X_k → X_{k−1}`.

Evaluate, as frozen readings, at least:

- `U-NONE` (no post-fold update beyond the source prescription);
- `U-RESTRICT` (restrict the native state/moments to the complement of the folded direction);
- `U-RECOMPUTE` (recompute native quantities on the reduced state);
- `U-ISO-RELAX` (any isotropic relaxation, only if source-supported).

For each candidate identify exact input/output objects, domain, codomain, equivariance, and which quantities are source-native versus externally introduced. Prove whether the source definitions force one update. If multiple updates are compatible with all native premises, exhibit countermodels and return `UPDATE_UNDERDETERMINED[parameter]`.

No update candidate may be selected because it leads to A1/A3/SM outputs.

### T3. Re-trigger and stopping theorem

Given a proposed `F_k`, prove whether:

- the selector is defined on `X_{k−1}`;
- the saturation condition is re-attained under native update;
- the next one-dimensional fold is well-defined;
- finite/infinite stopping conditions are intrinsic;
- a cascade can stop because of selector degeneracy, saturation failure, empty complement, or other proved condition.

Report the exact domain and counterexamples. Distinguish “one re-trigger example” from a theorem for all admissible states.

### T4. History coherence and uniqueness

For overlapping localities/stars compare all admissible histories and their fold planes. Decide among:

- `HISTORY_UNIQUE`;
- `HISTORY_CONVERGENT[scope]` (possibly different histories lead to a common plane/edge orbit);
- `HISTORY_PATH_DEPENDENT[witness]`.

Relate the result to S83's shared-vertex A3 failure when fold planes differ. Define the compatibility relation on histories and prove it is local, equivariant and stable under overlap refinement. A finite list of neighbouring complexes is regression only; state the general theorem or exact restricted scope.

### T5. Fold dictionary, genericity and cascade ⇒ oriented edge ⇒ A3/NPU

Construct D_FOLD candidates mapping native fold address/direction data to a vector `n ∈ V=C^10` through the existing native objects: real structure `L ⊕ L̄`, Peirce decomposition and tripotent frame. Each candidate receives a provenance and equivariance proof or is marked `TARGET_SHAPED` / external.

Prove/refute the two-fold condition:

`Π=span(m,n), Π∩L=0 ⇒ dim(L∩r_m r_n L)=3`, with `N=L∩Π^⊥` and an explicit A1 edge dictionary.

Genericity must be split into two statements:

1. The bad set `{Π : Π∩L ≠ 0}` is a proper, explicitly described exceptional locus in the *admissible two-fold parameter space*, with codimension/dimension and exact boundary cases.
2. The actual native selector and update produce pairs outside that exceptional locus on a proved domain, or identify all native histories that fail. A genericity statement alone does not show the native selector avoids the bad set.

Then determine whether coherent histories force a common plane and hence A3/NPU, eliminating D_FOLD and H_UNIQUE as independent premises. If not, compute the minimal residual cascade premise set `Q*` and give independence/countermodel evidence.

### Cascade orientation (AD-88)

The ordered history may orient the edge only if its ordering is native/derived. Determine whether `x → y=r_m r_n x` gives a canonical orientation datum, whether reversing the history reverses the edge, and whether the resulting central cut yields the standard or flipped assignment. If different histories give different orientations, report path dependence.

`ORIENTED_BY[cascade]` is allowed only when `F_k`, D_FOLD and the required history-ordering data are native/derived. Otherwise label it a reading/conditional premise.

### Sequential versus simultaneous firewall

Compare the two-fold plane with S-BLOCK rank-two quotients and regress S85 T5535 (reported 178/210 agreement at `d=4,n=2`). Report `MULTI_DIM_EVENT_READING` separately. Never reinterpret two sequential one-dimensional folds as a simultaneous two-dimensional event.

## 3.4 Global orientation cover (new required theorem; Blocks B/C/D)

Define the base graph/complex `E_A1` of unordered A1 edges and the two-sheeted cover `Or(E_A1)` whose fibre over `{x,y}` consists of `(x→y)` and `(y→x)`.

Required:

1. Define the cover from native incidence data; do not assume a global orientation.
2. Define edge-reversal Z2 action and its representation on the central cut and SM component assignments.
3. Compute the transition cocycle on overlaps/adjacent edges.
4. Test cycle holonomy and derive the obstruction to a global section (e.g. first cohomology class with Z2 coefficients, if that is the correct invariant for the defined complex).
5. Determine whether native cascade histories define a global section or only local orientations.
6. Give explicit cycle counterexamples when a global orientation fails, or prove triviality on the stated domain.
7. Separate local orientation choice, orientation of a connected component and global standard/flipped assignment.

An orientation section is not automatically a gauge field. A discrete Z2 orientation cover is a separate structure from a continuous gauge connection.

## 3.5 Selection/coherence and L1–L4 (Block D)

Define `M89` as the S88 model class enriched by actual fold histories and their native provenance. CASCADE clauses become interpretable only if the interpreter can validate the fold transitions, directions, order and history compatibility from frozen semantics.

Re-type CLIFFOLD, D_FOLD, H_UNIQUE, N_DIST and any new update/orientation atoms. Each gets:

- semantic type and formal content;
- source hash/provenance;
- consequence map into S1–S11 and cascade theorems;
- countermodel or exact redundancy/irrelevance reason;
- construction provenance for every supplied value.

Re-run L1/L2/L3/L4 on `U_PM89` for:

- Variant A/B (X23a in B vs pool);
- STRICT/SPLIT_ALL field clause policies;
- primary pool with `X_TENSOR^Lorentz` only;
- S88-pool compatibility variant.

Recompute L2-minimal antichains after changing the premise universe; S88 minima are regression only.

L2 requires proof objects in a frozen inference system or a checked universal soundness theorem for each registered construction. Running a constructor in one model proves only `CONSTRUCTS_IN_MODEL`, not `ENTAILS_ALG`.

L3 requires one common model M89 for each reported P*/Q* set. Every configuration, fold history, update output, edge, field, transport, family object and orientation datum must be interpreted and provenance-tracked. No “declared data” may be counted as a derived field. If a supplied premise semantically permits a witness but does not construct it, mark that object `PREMISE_SUPPLIED` and preserve the conditional status.

Ablation is executed by removing semantic objects and rerunning the flow. Do not branch on atom names. Record `UNCHANGED`, `CHANGED`, `UNDEFINED`, `CONDITIONAL` only from observed output objects/hashes and proof dependencies.

## 3.6 Fields and fold-reflection transport (Block E)

For each history-reached edge, consider the candidate

`τ_{x→y} = r_m r_n`

on the vector representation and its induced Spin lift on `S+`, and induced maps on `N` and `Q=L/N`.

Do not assume that `τ` depends only on the plane `Π=span(m,n)`. In a two-plane, the product of two reflections can depend on the two reflecting lines, even when their span is fixed.

Required tests/proofs:

1. **Choice independence:** compare all admissible ordered pairs `(m,n)` representing the same plane/history. Decide if the product is fixed, differs by the stabiliser, or depends on the detailed history. Give exact counterexamples where it varies.
2. **Temporal order:** test `r_m r_n` versus `r_n r_m`; show whether they are inverses, conjugate, or distinct. The order must come from the history, not a convention selected after seeing the result.
3. **Spin lift:** calculate both lifts and the central `±1` ambiguity. Prove a native history datum resolves the sign, or report `PROJECTIVE_SPIN_LIFT[Z2]` / ambiguity.
4. **Fibre action:** verify that the maps preserve the relevant subspaces and induce well-defined maps on `S+`, `N`, `Q`, their duals and specified exterior powers.
5. **Composition:** prove `τ_{y→z} τ_{x→y}` matches the history-composition law, not merely that matrices multiply.
6. **Inverse:** prove the inverse corresponds to reversed history.
7. **Triangles/cycles:** compute holonomy on the S88 94 triangles and cascade complexes, then derive the general cocycle law or give explicit counterexample.
8. **Nontriviality:** identity/flat transport is not a nontrivial gauge connection. Establish nontrivial holonomy on a certified cycle if claiming a nontrivial connection.
9. **Choice-free connection:** only if all of the above and AD-61/rule-22 requirements pass may the output become `CONNECTION_DERIVED[scope]` and support an X_GAUGE upgrade.

Other field requirements:

- SEL_B must have separate `SEL_B^alg` and `SEL_B^Lorentz` status where AD-85 applies.
- X_TENSOR^alg enters B89 only with `DERIVED_OVER[I88]` scope under AD-90; X_TENSOR^Lorentz remains explicitly blocked or is advanced by a real Lorentz theorem.
- The graded quotient `Q=L/N` may be an edge-supported module, but is not automatically a Lorentz scalar or Higgs field. A Higgs claim requires an explicitly constructed scalar field carrier with its transformation law.
- SM Yukawa remains `NOT_DERIVED` without an explicitly flow-produced scalar doublet (AD-77).

## 3.7 Family closure (Block F)

Session88 family categories remain unresolved in non-split extensions `C_ext` and label-generated constructions `C_label`. Session89 must not infer family count from a count of paths, histories, edges or orientations.

Classify:

- non-split extensions in `C_ext`, using Ext¹/cohomology calculations over OG+ with theorem dependencies labelled `MODULO[BWB]` / `MODULO[Kostant]` unless formally proved;
- `C_label` and its admissible native label-generated objects;
- how cascade-history objects act on family carriers and whether inequivalent histories are identified by native equivalences;
- whether a common multiplicity space F exists across all sectors and chirality data.

A family-generation claim requires a native representation `F` and a proven decomposition such as `W_f ≅ S+ ⊗ F`, with a common F across sectors. A raw number of histories is not `dim F`.

Exclude arbitrary direct sums as evidence under AD-81 default. If direct sums are analysed, put them in a separate accounting table and never use them to manufacture geometry-selected multiplicity. Cascade-history multiplicity is admissible only as a theorem outcome, not a target count.

## 3.8 Comparator v2.1 — exact orientation-aware comparison

Comparator v2.1 is read-only and runs after local output hashes are frozen. It receives separately computed standard and flipped edge outputs, their orientation provenance and the native primitive charge lattice.

The target table is versioned/hashed before implementation. Comparator must include:

- exact Lie algebra and compact real forms;
- root systems, Cartan matrices, ideal simplicity and Killing-form signatures;
- global group/kernel data where derivable, not just Lie algebra;
- highest weights and exact multiplicities of every irreducible component;
- charge assignments by endpoint/orientation and the unordered multiset separately;
- full chirality and real/complex/quaternionic type componentwise;
- explicit Higgs field (not a graded stand-in);
- exact Yukawa allowed-coupling set only if a scalar doublet exists;
- doublet/triplet field comparison;
- anomaly polynomial coefficients;
- family multiplicity space only if constructed and proven.

Do not identify Lie type from dimension alone or rank bounds. Determine root systems using exact bracket/root data; any remaining appeal to classification remains `MODULO[Cartan–Killing]`.

U(1) normalisation comes from the native integral character/weight lattice before target comparison (AD-82). Do not permit an arbitrary sign or rescaling to hide the orientation distinction. If an outer automorphism or charge conjugation is considered, report it as a separate equivalence class; it cannot erase the physical oriented assignment.

Verdicts:

- `EXACT_MATCH`: equality of the full compared data under only explicitly authorised native equivalences;
- `MATCH_WITH_EXTRA_COUPLINGS`: target coupling set is a strict subset; list every extra;
- `PARTIAL_MATCH`: only a stated subrepresentation/substructure matches;
- `MISMATCH`: exact contradiction to target data;
- `NOT_DERIVED`: required object (e.g. Higgs or family carrier) is absent.

W-internal trilinears are a separate structural invariant table, never a Yukawa match without a flow-produced scalar doublet.

---

# 4. TASK PLAN — EXACTLY 170 TASKS

Block allocation (five tasks shifted from integration/reporting to family closure):

| Block | Tasks | Count | Focus |
|---|---|---:|---|
| A | T6191–T6205 | 15 | Preflight, merge, errata, ADs, preregistration |
| B | T6206–T6230 | 25 | Scoped LOCAL-SM theorem, central cuts, orientation |
| C | T6231–T6270 | 40 | Cascade T1–T5, D_FOLD, orientation, sequential/simultaneous |
| D | T6271–T6290 | 20 | M89, L1–L4, computed ablation, coherence |
| E | T6291–T6310 | 20 | Fold-reflection transport, fields, orientation-cover interaction |
| F | T6311–T6330 | 20 | C_ext/C_label, family carrier and cascade multiplicity discipline |
| G | T6331–T6350 | 20 | SST-89, comparator v2.1, gate v24, formal/integration |
| H | T6351–T6360 | 10 | Verification, reproducibility, delivery |
| **Total** | **T6191–T6360** | **170** | |

★ marks critical tasks. Every ★ task must have one terminal verdict and must never end `PARTIALLY_PROVEN`.

## Block A — preflight, merge, errata, decisions and preregistration (T6191–T6205)

**T6191 — Branch and input snapshot.** Record live HEAD, full parents/tree, branch cleanliness, runtime, Maven/JDK, operation count, graph v23 counts and pointer in machine-readable form.

**T6192 — Session88 bundle verification.** Run `git bundle verify`, list heads/tags, resolve full commit IDs for S88-PREREG/FLOW/RESULTS/VERIFY/FINAL and refs S80–S86. Resolve S88-FINAL from the bundle; the abbreviated SHA is not sufficient.

**T6193 — Merge and restoration.** Create S89-PREREG as the intended two-parent merge of the verified live snapshot and verified S88-FINAL. Preserve the S88 tree; restore `.gitattributes`, required file modes and `.gitignore` metadata; remove `pax_global_header` if it is only an archive artefact. Record every diff. If non-metadata content differs, stop and reconcile rather than force an ours-merge.

**T6194 — Session87 status (AD-86).** Record Session87 void/not run if the default is used. Do not claim refs S80–S89 are consecutive. Bundle refs are S80–S86, S88 and S89 only.

**T6195 — Baseline reproduction.** Reproduce S88 focused test, `check_independent88`, verifier and the S88 flow/comparator hashes on the merged tree. Report fresh runs separately from historical reported numbers.

**T6196 — Errata F1–F3.** Write `ERRATA_S88_IN_S89.md`: quote the circular ablation and `outputClass` logic; record the endpoint-dependent central cut and the orientation-Z2 risk; correct X_TENSOR^alg double-counting and the name-based STRICT exemption. S88 history remains immutable.

**T6197 — Errata F4–F6.** Record literal family count, first-neighbour edge selection, non-★ partial tasks, OPEN packaging/SHA and Lean status. Do not silently rewrite historical S88 verdicts.

**T6198 — AD file.** Write AD-76..91, distinguishing answered, locked, proposed and default-pending. AD-87 is answered YES; all defaults remain labelled defaults.

**T6199 — ★ Freeze PR-B89 and PR-SEM89.** Freeze `B89_scoped`, imported theorem scopes, `U_PM89`, Variant A/B and STRICT/SPLIT_ALL semantics. Freeze typed content/consequence maps/countermodels before L2/L3 runs.

**T6200 — ★ Freeze PR-CAS89.** Before any edge/A3/SM outcome, freeze selector candidates, update candidates, D_FOLD candidates, history comparison, state families, rotated-frame data, genericity conventions, edge construction, ordering and orientation data, spin-lift conventions, exceptional loci and TARGET_SHAPED policy.

**T6201 — ★ Freeze PR-LOCAL89.** Freeze finite distinguished central-functional list, full projective cut classification convention, endpoint reversal conventions, native lattice normalisation and LOCAL-SM output schema.

**T6202 — ★ Freeze PR-FLOW89 and PR-CMP89.** Freeze computed-status/ablation protocol, source literal scan, comparator v2.1 target table, permitted equivalences and orientation fields. Comparator target hashes precede all comparisons.

**T6203 — ★ Freeze PR-GATE-24.** Freeze layer labels, global orientation-cover status, overall four-terminal truth table and precedence rules.

**T6204 — Task ledger and DAG.** Register exactly 170 tasks and ★ flags; validate acyclic dependencies and prereg-before-result constraints.

**T6205 — S89 preregistration commit.** Commit prompt, decisions and PR files with no implementation results. This commit must be a strict ancestor of every S89 result.

## Block B — LOCAL-SM theorem over scoped B89; central cuts and orientation (T6206–T6230)

**T6206 — ★ B89 and U_PM89.** Implement AD-90 with `X_TENSOR^alg = DERIVED_OVER[I88]` in the scoped base; only Lorentz part remains in the primary pool. Show which S3 statements follow and preserve source scopes.

**T6207 — ★ Edge-Levi centre.** Compute `z(l_c)=span(X_x,X_y)` on the reference edge and all 129 S88 edges. Verify centre dimension and endpoint generators.

**T6208 — ★ Distinguished central cuts.** Implement every frozen PR-LOCAL89 functional, classify the projective family of all nonzero cuts on the 2D centre, and calculate exact kernels, ranks, closure and compactness. Compare `P_{1/2}(e_x)` and `P_{1/2}(e_y)` cuts.

**T6209 — ★ Orientation theorem.** Prove or refute distinctness of `g″_{x→y}` and `g″_{y→x}`, their intersection and their exact representation assignments. Do not hard-code the proposed exchange.

**T6210 — ★ Edge-reversal element.** Construct the Spin(10)/structure-group reversal element; prove its action on both pure-spinor lines, Levi, centre and spin representation, and its normaliser property.

**T6211 — ★ Standard/flipped assignment table.** Derive exact sector → (colour, weak, native `6Y`) data independently for both orientations. Record all permitted equivalences separately.

**T6212 — ★ Unoriented invariants.** Prove which subalgebras, centres, charge multisets, chirality and anomalies survive reversal. Distinguish set/multiset invariance from endpoint assignment invariance.

**T6213 — ★ LOCAL-SM terminal.** Decide LOCAL_SM_DERIVED_OVER, LOCAL_SM_CONDITIONAL or LOCAL_SM_OBSTRUCTED. Emit proof objects/universal soundness certificates per output from scoped B89 + oriented edge, with no P*/Q* input.

**T6214 — Orientation regression.** Run both orientations on all 129 S88 A1 edges and all negative controls; record exact conjugating maps and invariants.

**T6215 — Intersection of the two cuts.** Compute `g″_{x→y} ∩ g″_{y→x}` and determine whether it is exactly the shared `su(3) ⊕ su(2)` or a different algebra.

**T6216 — Native-lattice normalisation.** Fix the U(1) primitive character lattice without target fitting (AD-82); compute the endpoint-dependent generators and charge signs.

**T6217 — Chirality per orientation.** Full W versus W̄ decomposition and real/complex/quaternionic type for each component.

**T6218 — Anomalies per orientation.** Compute exact anomaly polynomials separately for both cuts and compare with unoriented anomaly invariance.

**T6219 — Comparator v2.1 LOCAL regression.** Run exact local comparator for S88 outputs, recording orientation and all changed verdicts from v2.

**T6220 — X_TENSOR pool correction.** Remove every name-based exemption; re-evaluate STRICT/SPLIT_ALL with X_TENSOR^alg in the scoped base and X_TENSOR^Lorentz only in the pool.

**T6221 — Literal/target scan.** Read all declared values through PremiseSemantics. Scan production flow/builders for literal family counts, fixed coordinates, preferred folds, endpoint order and SM-target values.

**T6222 — Endpoint stabilisers.** Identify X_x and X_y as centres of the relevant pure-spinor-line stabilisers; prove or refute their independent canonicality.

**T6223 — Pure-spinor pencil.** Determine whether the X23b pure pencil distinguishes endpoints or supplies a canonical midpoint/orientation, with exact countermodels if not.

**T6224 — Register Block B operations.** Register `b89-base`, `levi-centre-89`, `central-cut-89`, `edge-orient-89`, `edge-reverse-89`, `local-sm-89`.

**T6225 — Independent Python Block B check.** Independently recompute centre/cut ranks, bracket closure, reversal, weight tables and anomaly sums.

**T6226 — Typed graph v24 Block B.** Add one status per local output and all imported-scope edges.

**T6227 — Falsification watch Block B.** Mutations: multiset equality passed off as orientation independence; chosen orientation passed off as derived; dimension-only Lie type; unscoped imported theorem.

**T6228 — Narrative/evidence check Block B.** Every LOCAL statement maps to a frozen proof/certificate and correct scope.

**T6229 — LOCAL decision packet.** Summarise central-cut, orientation and comparator decisions without adoption.

**T6230 — Block B summary.** ★ verdicts first; include exact blockers and LOCAL terminal.

## Block C — cascade T1–T5; fold dictionary, orientation and sequential/simultaneous (T6231–T6270)

**T6231 — ★ TransitionState.** Register `transition-state-89` using only native source-supported `χ_k,U_a,ω_a,M_ab,I_k,G_k` matching and fold address; record each object's provenance/scope.

**T6232 — ★ T1 selector formulas.** Derive S-FRAME and S-EIG-1 formulas symbolically; compare on simplices and general state families; retain S-EIG-M comparison.

**T6233 — ★ T1 frame covariance.** Test rotation `(3/5,4/5)` and symbolic frame actions. Prove `TT_FRAME_COVARIANT_LINE` or report exact obstruction; do not call a line frame-free without proof.

**T6234 — ★ T1 degeneracy locus.** Characterise multiple lowest eigenvalues, stabiliser symmetry and `TT_DEGENERATE[m]`; relate S-EIG-M multiplicities 1–6 without choosing a vector.

**T6235 — ★ T2 update candidates.** Implement U-NONE, U-RESTRICT, U-RECOMPUTE and any source-supported alternative with typed domains/codomains and exact matching data.

**T6236 — ★ T2 forced-update theorem.** Decide whether native objects force a unique `F_k`; if not, construct two models/updates satisfying all native premises but giving different successors.

**T6237 — ★ T3 re-trigger.** Prove selector-domain and saturation re-attainment on `X_{k−1}`, finite cascade domain, stopping cases and counterexamples.

**T6238 — ★ T4 history comparison.** Compare overlapping local histories and fold planes; reproduce S83 shared-vertex A3 failure with native provenance.

**T6239 — ★ T4 history terminal.** Decide HISTORY_UNIQUE, HISTORY_CONVERGENT or HISTORY_PATH_DEPENDENT with proof/counterexample and exact scope.

**T6240 — ★ T5 D_FOLD candidates.** Construct address/direction-to-vector candidates from `L⊕L̄`, Peirce data and tripotent frame; audit source nativeness, equivariance and TARGET_SHAPED status.

**T6241 — ★ T5 genericity and actual selector.** Prove the exceptional locus `Π∩L≠0` is proper in the admissible parameter space and separately prove whether actual native selections avoid it. Produce two-fold A1 edge certificate `x→r_m r_n x`, or exact failure.

**T6242 — ★ Coherence ⇒ NPU/A3.** Prove coherent histories yield a common plane/A3/NPU and eliminate D_FOLD/H_UNIQUE as independent premises, or compute minimal residual Q* with countermodels.

**T6243 — ★ Cascade orientation.** Determine whether ordered folds natively orient the A1 edge; compute how history reversal acts on the edge and the two LOCAL cuts. `ORIENTED_BY[cascade]` only if F_k, D_FOLD and time-order data are derived.

**T6244 — ★ CASCADE terminal.** Decide SEQUENTIAL_CASCADE_DERIVED, SEQUENTIAL_CASCADE_CONDITIONAL[Q*] or SEQUENTIAL_RULE_ONLY[failed-step]. Report MULTI_DIM_EVENT readings separately.

**T6245 — Single-fold regression.** Re-run S83 T5209 through new TransitionState operations; verify opposite chirality and no A1 conclusion in the stated scope.

**T6246 — Two-fold regression.** Re-run S83 T5210 via native typed inputs; verify formula, plane and A1 conditions.

**T6247 — Chirality parity.** Prove/refute parity rule: one fold flips, two return to S+; establish which history lengths return to each chiral module.

**T6248 — Common N identification.** Compare `N=L∩Π^⊥` with Block B colour piece N; exact equivariant identification or counterexample.

**T6249 — Sequential versus S-BLOCK.** Regress S85 T5535 (178/210 at d=4,n=2); explain agreements/disagreements; no rank-two event inference.

**T6250 — MULTI_DIM_EVENT readings.** Separate table of simultaneous/rank-n readings, source support, event semantics and status; never merge with sequential cascade.

**T6251 — Six-quantity table.** Per reading report `n_enc,n_geom,n_large,n_retrig,N_events,n_peaks`; no inferred equivalences.

**T6252 — Cascade stopping/endpoint.** Prove only from predating source definitions or mark reading/conditional; no invented physical endpoint law.

**T6253 — Locality.** Test whether histories remain in local stars; vertex-to-region map candidates, native status and obstruction.

**T6254 — Fold address and G_k matching.** Prove or refute their correspondence; identify information lost by address-to-plane maps.

**T6255 — Shared-vertex conflict regression.** Reproduce S83 different-plane A3 failure and test whether T4 removes it.

**T6256 — FSB versus cascade.** Determine whether coherent cascade implies FSB_FREE/FSB-SFRAME; keep FSB conditional unless proved.

**T6257 — Symbolic transition-state families.** Extend beyond finite samples; state admissible parameter domain and exact symbolic results.

**T6258 — Predating-source quotations.** Quote every cascade ingredient with blob hashes and paragraph/section identifiers; no post-hoc text interpretation.

**T6259 — TARGET_SHAPED audit.** Audit selectors, updates, fold dictionaries, ordering and history rules against PR-CAS89; reject retro-fitted candidates.

**T6260 — Register cascade operations.** Register `transition-state-89`, `selector-89`, `update-89`, `retrigger-89`, `history-89`, `dfold-89`, `two-fold-edge-89`, `cascade-npu-89`, `cascade-orient-89`, `cascade-terminal-89`.

**T6261 — Independent Python cascade check.** Independently recompute selector eigenlines, update examples, intersection/genericity certificates and history comparisons.

**T6262 — Typed graph Block C.** Add all T1–T5 layer nodes, proof dependencies, Q* and reading-labelled alternatives.

**T6263 — Falsification watch Block C.** Mutations: sequential→simultaneous substitution; degenerate eigenspace forced vector; frame choice passed as frame-free; retrofit F_k; genericity passed as actual selector guarantee.

**T6264 — Narrative/evidence check Block C.** All arrows and cascade conclusions evidence-linked.

**T6265 — Literature theorem ledger.** Cartan–Dieudonné, Chevalley, Witt and relevant transition/foliation results; each imported theorem gets MODULO scope.

**T6266 — Statistics and comparator isolation.** No comparator or SM target information enters cascade candidate selection.

**T6267 — Text-ready cascade statements.** Separate predating prescription, native derived theorem, reading and conditional premise.

**T6268 — Cascade decision packet.** Give T1–T5 verdicts, proposed author decisions and Q*.

**T6269 — Cascade residues/next targets.** Machine-readable unresolved parameters and task pointers.

**T6270 — Block C summary.** ★ verdicts first; exact cascade terminal and hard-core confirmation.

## Block D — selection/coherence, M89 and non-circular L1–L4 (T6271–T6290)

**T6271 — ★ M89 interpreter.** Extend M88 model semantics with fold histories, update maps, orientation provenance and overlap relations; interpreter checks each CASCADE clause.

**T6272 — ★ Cascade premise semantics.** Freeze formal semantics, countermodels/redundancies and consequences for CLIFFOLD, D_FOLD, H_UNIQUE, N_DIST, F_k/update and ordering data.

**T6273 — ★ L2 cascade kernel.** Implement proof objects/universal soundness for new cascade rules; one-model execution remains CONSTRUCTS_IN_MODEL only.

**T6274 — ★ L1–L4 recomputation.** Recompute U_PM89 antichains/minimum under Variant A/B × STRICT/SPLIT_ALL and scoped X_TENSOR variants; S88 antichains only regression.

**T6275 — ★ Cascade constructs edge.** Prove flow creates `OrientedA1Edge` by applying the two native folds to the label; no edge lookup, first-neighbour choice or supplied target.

**T6276 — ★ Non-circular ablation.** Remove one typed premise object at a time and execute all constructors/flows; derive output status from result, proof object, failure or changed hash.

**T6277 — ★ Recomputed output classes.** Classify outputs as `DRIVEN_BY_PSTAR/QSTAR`, `LOCAL_INVARIANT_OF_A1_ORBIT`, `ORIENTATION_DEPENDENT`, `HISTORY_DEPENDENT` or `NOT_DRIVEN`, from actual computation and invariance proofs.

**T6278 — Ablation comparison.** Compare S89 with S88 576-cell baseline; explain all changes and verify that no name-keyed logic survives.

**T6279 — Selection-role relations.** Update NPU, MAX_INSTABILITY, FSB and cascade implications/equivalences with theorem scope and countermodels.

**T6280 — Global coherence.** Determine common edge plane/edge across complexes under native histories; exact component scope and patching.

**T6281 — ★ Global orientation section.** Compute orientation double cover and Z2 cocycle/holonomy; decide existence of a global orientation section, cycle obstruction or path dependence.

**T6282 — Minimum cardinality and residual premise set.** Report P*/Q* minima for each policy and variant, relative only to the frozen U_PM89.

**T6283 — Register Block D operations.** Register `m89-model`, `l2-entail-89`, `l3-model-89`, `l4-minimal-89`, `ablation-89`, `orientation-cover-89`.

**T6284 — Independent Python L2/L3 checker.** Re-implement changed antichain logic, model interpretation and ablation semantics independently.

**T6285 — Typed graph update.** Add L1–L4, P*/Q*, orientation cover and derived cascade edge nodes.

**T6286 — Falsification watch Block D.** Mutations: history as declared data; edge found by search; ablation keyed by atom name; global orientation assumed from local arrows.

**T6287 — Narrative/evidence check Block D.** Verify every P*/Q*/orientation statement.

**T6288 — Statistics audit Block D.** Distinguish tasks, proofs, models and mathematical conclusions.

**T6289 — Selection decision packet.** Report theorem status, minimal premises, global orientation and author choices.

**T6290 — Block D summary.** ★ verdicts first.

## Block E — fields and fold-reflection transport (T6291–T6310)

**T6291 — ★ Fold-reflection maps.** Build `τ_{x→y}=r_mr_n` for actual history-reached edges on vector representation, S+, N and Q; record history and lift provenance.

**T6292 — ★ Choice-freeness within a plane/history.** For multiple ordered pairs spanning the same Π, test whether the product is identical, differs by stabiliser, or is choice-dependent. Include reversed order and explicit counterexamples.

**T6293 — ★ Spin lift, composition, inverse and holonomy.** Resolve or expose the ±1 Spin-lift ambiguity; prove composition/inverse laws; compute triangle/cycle holonomy and general cocycle law.

**T6294 — ★ X_GAUGE terminal.** Apply AD-61/rule 22: choice-free, equivariant, invertible, composable transport with nontrivial holonomy. Otherwise `NO_GO_SCOPED`/BLOCKED with exact reason.

**T6295 — ★ SEL_B alg/Lorentz terminal.** Apply AD-85 split uniformly; exact semantic status for algebraic and bosonic Lorentz-scalar clauses.

**T6296 — ★ Higgs-candidate terminal.** Determine whether Q=L/N or another native object is a scalar-doublet field with Lorentz transformation law. Without explicit field carrier, `NOT_DERIVED`.

**T6297 — Transport on graded pieces.** Compute action on N, Q, duals and exterior powers; verify well-defined quotient maps.

**T6298 — Transport versus Ext class.** Determine whether transport preserves extension classes along paths and whether the extension gives an obstruction or naturality condition.

**T6299 — Curvature/holonomy classes.** Only if a connection exists; distinguish discrete orientation holonomy from continuous gauge curvature.

**T6300 — X_TENSOR^Lorentz terminal.** Report blocked reason or derived Lorentz/spacetime carrier; do not repeat X_TENSOR^alg.

**T6301 — Yukawa status.** Apply AD-77 per orientation; W-internal trilinears remain separate structural table.

**T6302 — Doublet/triplet field statement.** Compare explicit field representations, not merely graded sectors; mark NOT_DERIVED if no field exists.

**T6303 — S+ filtration.** Close S88 OPEN filtration item or state exact blocker and source scope.

**T6304 — Register Block E operations.** Register `fold-transport-89`, `spin-lift-89`, `holonomy-89`, `gauge-terminal-89`, `selb-89`, `higgs-candidate-89`.

**T6305 — Independent Python Block E check.** Check reflection products, lift signs, composition, inverse and holonomy independently.

**T6306 — Typed graph Block E.** Add transport, connection, orientation-cover and field terminals.

**T6307 — Falsification watch Block E.** Mutations: projection/reflection called connection; arbitrary spin lift; pair-dependent map called choice-free; identity transport called nontrivial gauge field; Q called Higgs without scalar field.

**T6308 — Narrative/evidence check Block E.** Field claims trace to the exact maps and field carriers.

**T6309 — Field decision packet.** Summarise X_GAUGE, SEL_B, Higgs, Yukawa and Lorentz conclusions.

**T6310 — Block E summary.** ★ verdicts first.

## Block F — family: C_ext/C_label and cascade multiplicity (T6311–T6330; expanded to 20 tasks)

**T6311 — ★ C_ext category freeze.** Specify the exact native category of non-split extensions, allowed objects/morphisms and equivalences; no arbitrary direct sums as geometric evidence.

**T6312 — ★ Ext¹ classification.** Compute relevant `Ext¹` groups/cocycles on OG+ for S88 unresolved extension families; identify MODULO[BWB]/[Kostant] dependencies.

**T6313 — ★ Extension cohomology.** Compute connecting maps, long exact sequences, spectral-sequence differentials and cancellation; distinguish extension class from resulting cohomology.

**T6314 — ★ C_label resolution.** Define label-generated objects and their equivalence relation; classify all permitted labels symbolically or state exact residual parameter.

**T6315 — ★ Cascade-history family carrier.** Determine whether history or oriented-edge classes carry a natural Spin(10)/Levi module and how its action is defined. No raw counting.

**T6316 — ★ History equivalence and multiplicity.** Quotient histories by native equivalence; compute orbit/stabiliser and representation multiplicities; no target dimension supplied.

**T6317 — ★ Common F theorem.** Test existence of one native multiplicity space F with `W_f ≅ S+ ⊗ F` across all relevant sectors in one cohomological degree, including chirality and orientation compatibility.

**T6318 — ★ Family terminal.** Decide `DERIVED_OVER[I89]`, scoped `NO_GO_SCOPED[C_ext/C_label/history]`, or `UNDERDETERMINED[exact-parameter]`; direct sums and index values cannot satisfy it.

**T6319 — Nil-module highest weights.** Close S88 T6121/T6122 or give exact missing module action and theorem dependency.

**T6320 — Kostant H¹.** Close S88 T6123 within exact scope, retaining `MODULO[Kostant]` unless formally established.

**T6321 — Equivariant index.** Close S88 T6150; compare index, Euler characteristic and actual multiplicity separately.

**T6322 — Edge-flag variety.** Analyse S88 T6148 if it can feed the family theorem; otherwise state no proved dependency.

**T6323 — Rule 35/38 audit.** Four statements: index, Euler characteristic, sector dimension, common `dim F`; add history count as fifth distinct quantity.

**T6324 — Register Block F operations.** Register `cext-89`, `clabel-89`, `history-module-89`, `common-family-89`, `fam-terminal-89`.

**T6325 — Independent Python family cross-check.** Verify Ext dimensions, sample cohomology, weight multiplicities and history quotient on frozen test inputs.

**T6326 — Typed graph Block F.** Add category, extension, history-module and common-F nodes with theorem dependencies.

**T6327 — Falsification watch Block F.** Mutations: direct-sum manufacture, index=count, path-count=dim F, history orbit cardinality=family multiplicity without representation, orientation-dependent sectors forced into one F.

**T6328 — Family decision packet.** State exact [FAM] result and author choices, with no desired count.

**T6329 — Family limitations and next theorem.** Machine-readable unresolved class/parameter and next task suggestions.

**T6330 — Block F summary.** ★ verdicts first.

## Block G — integration, SST-89, comparator v2.1, gate v24 and formal checks (T6331–T6350; 20 tasks)

**T6331 — ★ Comparator v2.1 final.** Recompute both orientations, exact Lie/root data, representation multiplicities, chirality, native lattice, anomalies, field/family verdicts; list every v2→v2.1 change.

**T6332 — ★ SST-89 layered statement.** State LOCAL, CASCADE, SELECTION, FIELD and FAMILY labels; scoped B89, P*/Q*, orientation provenance and non-claims.

**T6333 — ★ SST-89 certificates.** Machine-readable certificate bundle for each layer; independently recheck hashes and theorem scopes.

**T6334 — ★ Extended terminal evaluator.** Implement and test the complete PR-GATE-24 truth table; all four overall terminals exercised, and `SEQUENTIAL_RULE_ONLY` does not become OBSTRUCTED.

**T6335 — ★ Gate v24 and STRUCT89.** One status per cell; orientation and layer columns; independently re-propagate.

**T6336 — ★ R89 ledger and cascade-to-SM diagram.** Count evidence/proofs/conditional inputs separately; give status for every arrow from X_k to local SM outputs.

**T6337 — STRICT versus SPLIT_ALL.** Report side-by-side terminals and exact difference under AD-85; default is not author decision.

**T6338 — S1–S11 chain.** Attach layer and scope to every step; include X_TENSOR scope and cascade dependencies.

**T6339 — Gate v23 regression.** Verify no S88 graph regressions and no accidental Stream T/numerology edges.

**T6340 — Orientation-cover integration.** Connect global orientation status to LOCAL comparator and CASCADE output; do not imply a gauge connection.

**T6341 — D-STRAT dependency check.** AD-75; at most five compute tasks only if a direct theorem dependency is shown, otherwise OPEN with reason.

**T6342 — P1/P8/P9 mappings.** Only through exact proved maps; no analogy-based inheritance.

**T6343 — Physical-gate/numerology firewall.** Confirm HC unchanged and 0/54 N-gates; no Stream T output feeds numerology.

**T6344 — Adoption packet.** AD-64/65/70 remain NOT YET; list every proposed adoption separately, none assumed.

**T6345 — Lean/Mathlib installation.** Attempt documented installation; record exact version/availability. Do not claim proof if installation fails.

**T6346 — Formal certificates.** Export/check orientation reversal, Z2-cover cocycle, two-fold A1 criterion and L2 proof objects where feasible. Label finite certificates separately from formal theorem proofs.

**T6347 — Formalisation status.** Table every theorem with `FORMALLY_CHECKED`, finite certificate, modulo theorem, or not formalised.

**T6348 — Global narrative/evidence audit.** Rule 24 across prompt, report, JSON, SST, handoff and source; exact claim-to-certificate links.

**T6349 — AD-76..91 compliance.** One row each; pending defaults are not represented as answers; AD-87 is answered YES.

**T6350 — Final structural report and next tasks.** Summarise terminal, limitations, and task pointers from T6361.

## Block H — verification, reproducibility and delivery (T6351–T6360)

**T6351 — Focused Maven.** Run Session89CriticalDerivationTest and `ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest`; report full command, time and result.

**T6352 — Regression Maven.** Run Session70–89 critical tests and coverage separately; report CI_NOT_RUN if CI unavailable.

**T6353 — Independent Python.** `check_independent89.py`: local cuts/orientation, cascade, L2/L3, orientation cover, transport, family samples.

**T6354 — Verifier and mutations.** `verify_session89.py --bundle` checks preregistration order; exactly 170 titles; no ★ PARTIAL; rules 41–48; no name-keyed status; no fixed coordinates or literal family count; orientation fields; global orientation cover; spin-lift resolution/status; ablation completeness; bundle/archive/tree integrity; AD compliance. Mutations include: name-keyed status, chosen orientation, retro-fitted F_k, two-dimensional event substituted for two folds, literal family count, arbitrary spin lift, pair-dependent transport passed off as connection, global orientation assumed from local arrows.

**T6355 — Packaging.** Build source ZIP using `git archive` from final commit. Verify ZIP/tree equality by paths, modes and blobs; no manual file selection.

**T6356 — Commit chain.** `S89-PREREG → S89-FLOW → S89-RESULTS → S89-VERIFY → S89-FINAL`; preregistration strict ancestor of every result.

**T6357 — Bundle.** Create `session89.bundle` with refs S80–S86, S88 and S89 (if AD-86 default YES); verify and fresh-clone checkout. Do not fabricate S87.

**T6358 — Handoff.** First line per §7.2; accurately state verified refs, terminal and incomplete deliveries.

**T6359 — SHA256/hygiene.** Write checksums and verify; report exact archive/bundle/hash outcomes. No OPEN packaging claims if not done.

**T6360 — Final response.** Follow §9 exactly; next pointer T6361.

---

# 5. REQUIRED DEPENDENCY ORDER

Block A first. S88 history/bundle and source provenance precede the merge. `PR-B89`, `PR-SEM89`, `PR-CAS89`, `PR-LOCAL89`, `PR-FLOW89`, `PR-CMP89` and `PR-GATE-24` must precede any dependent result. No candidate may be selected after looking at the desired edge/A3/SM outcome.

Block B:

- T6206 precedes all LOCAL theorem steps and comparator LOCAL runs.
- T6207/T6208 precede T6209–T6212.
- T6210 reversal proof and T6211 assignment table feed orientation-cover construction.
- T6213 LOCAL terminal follows all L-a..L-c evidence and L2 certificates.

Block C:

- T6231 is first.
- T6232–T6234 selector results precede T6235–T6237 update/retrigger.
- T6237 precedes T6238/T6239 history.
- T6240–T6242 D_FOLD/genericity/coherence use T6232–T6239.
- T6243 uses T6210/T6209 and T6241; it also requires native history ordering.
- T6244 comes after T1–T5 verdicts.

Block D:

- T6271/T6272 use T6244 and typed CASCADE semantics.
- T6273 L2 proof kernel precedes T6274.
- T6275 edge construction requires T6241/T6243.
- T6276/T6277 follow frozen flow hashes and T6275.
- T6281 global orientation cover uses T6210 and T6243 histories.

Block E:

- T6291 uses history-reached edges from T6241/T6275.
- T6292 choice-independence precedes T6293 composition/holonomy.
- T6294 connection terminal follows T6291–T6293.
- T6295/T6296 follow their semantic field split and carrier evidence.

Block F:

- T6311–T6314 category/Ext/label definitions precede T6315–T6318.
- T6315/T6316 history modules require T6239/T6243/T6281.
- T6317 uses sector data from Block B and the exact family category.
- T6318 terminal follows all relevant results.

Block G:

- T6331 after LOCAL output hashes and field/family outputs; comparator read-only.
- T6332/T6333 after all layer terminals.
- T6334/T6335 after PR-GATE-24 and all required layer labels.
- T6336 cascade-to-SM diagram after all arrow statuses.

Block H comes last. If any prerequisite fails, dependants are `BLOCKED_WITH_EXACT_REASON`, `UNDERDETERMINED`, `OPEN` or scoped negative results; do not substitute expected outcomes.

---

# 6. IMPLEMENTATION REQUIREMENTS

## 6.1 Registered operations

Every operation named in Blocks B–G must be:

- registered and MathTool-visible;
- use typed inputs/outputs and exact arithmetic;
- record all conventions, domains and imported theorem dependencies;
- emit machine-checkable certificates;
- have positive and negative tests;
- be reachable from the typed graph;
- be called by the actual flow, not merely registered/documented.

Cascade operations take `TransitionState` plus a frozen candidate ID. They must never take a target edge, desired plane, desired orientation, target standard/flipped label, A3 flag or target SM output.

## 6.2 L2 soundness and proof objects

Every L2 chain step needs either:

1. a proof term in a frozen inference system, or
2. a checked universal soundness theorem proving that the registered construction preserves truth and yields the claimed conclusion for every admissible interpretation of its typed premises.

A run in one model is only `CONSTRUCTS_IN_MODEL`. It is not `ENTAILS_ALG`.

Proof certificate fields: premise semantic hashes consumed, rule/construction ID, inference derivation or universal soundness theorem ID, conclusion formula, checker result, base-scope hash and source references.

## 6.3 L3 model certificates

Each common model M89 stores configuration, carriers, transition states, fold histories, update maps, A1 edges, orientation data, fields, transport, family objects, and an `interpret` result for every premise predicate. Every object has a construction provenance: native definition, derived constructor, or premise-supplied witness. Declared data never counts as derived.

## 6.4 LOCAL certificates

For every orientation: centre basis; distinguished functionals; projective cut classification; kernel basis; bracket closure; compact real form; root/Cartan data; module highest weights; primitive lattice; reversal element; standard/flipped assignments; anomaly sums; proof/soundness object.

## 6.5 CASCADE certificates

Selector eigenvalues/eigenlines with frame action and degeneracy; transition input/output; re-trigger domain; ordered histories with exact fold vectors/planes; D_FOLD map and equivariance; exceptional-locus certificate; actual selected-pair avoidance or failure; overlap/history comparison; global orientation-cover cocycle; cascade-to-edge proof or Q*.

## 6.6 FIELD certificates

Reflection matrices, ordered pair provenance, pair-choice comparison, Spin lifts and signs, induced S+/N/Q maps, inverse/composition identities, triangle holonomies and nontriviality certificate. A transport map alone cannot certify a connection.

## 6.7 FAMILY certificates

Category generators, Ext cocycles, extension classes, connecting maps, cohomology tables, spectral-sequence differentials, history equivalence classes, group action, common F and multiplicity decomposition. Each imported BWB/Kostant theorem remains MODULO unless formally established.

## 6.8 Source and build discipline

- No hardcoded SM matrices, charges, family count, coordinates, frame, fold vectors or orientation.
- No source builder may pick “first edge”/“first neighbour” to obtain an apparently canonical representative.
- The verifier generates its source-file list from the operation registry and typed graph, not a hard-coded partial list.
- Predating texts are quoted with immutable blob hashes.
- Build through Maven; no manual javac substitutes.
- Report `CI_NOT_RUN` when CI is unavailable.
- ZIP comes from `git archive`; compare paths, modes and blobs.

---

# 7. OUTPUT FILES AND REPORT REQUIREMENTS

## 7.1 Required output files

- `SESSION89_REPORT_T6191_PLUS.md`
- `SESSION89_HANDOFF.md`
- `docs/prompts/SESSION89_PROMPT_T6191-T6360.md`
- `docs/audit/AUTHOR_DECISIONS_S89.json`
- `docs/audit/SST89_LAYERED_STRUCTURAL_SM_THEOREM.md`
- `docs/audit/ERRATA_S88_IN_S89.md`
- `docs/audit/LOCAL_SM_ORIENTED_EDGE_S89.md`
- `docs/audit/CASCADE_DERIVATION_S89.md`
- `docs/audit/ORIENTATION_COVER_S89.md`
- `docs/audit/SELECTION_COHERENCE_S89.md`
- `docs/audit/FOLD_TRANSPORT_FIELDS_S89.md`
- `docs/audit/FAMILY_S89.md`
- `docs/audit/COMPARATOR_V21_S89.md`
- `docs/audit/FORMAL_CERTIFICATES_S89.md`
- preregistration, semantic, L1–L4, cascade, orientation-cover, ablation, comparator, residues, typed graph, STRUCT89 and verification JSONs under `docs/audit/` with `TASK6191_PLUS_` prefix;
- `formal/session89/`
- `tools/session89/check_independent89.py`
- `tools/session89/verify_session89.py`
- `tools/session89/reproduce89.sh`
- `session89.bundle`
- `algebraphysicsflows_session89_source.zip` (git archive; ZIP/tree equality verified)
- `SHA256SUMS` for all deliverables.

## 7.2 Required report tables

1. Input state, full commit resolution, merge and Session87 void status.
2. AD-76..91: answered/default/pending and consequence.
3. Errata F1–F6, quoted source evidence.
4. `B89_scoped`, imported scopes, `U_PM89`, Variant A/B and STRICT/SPLIT_ALL.
5. Central functional list, all-cut projective classification, canonical endpoint cuts.
6. Orientation reversal element, exact assignment tables, unoriented invariants.
7. LOCAL-SM terminal with proof object/soundness certificate per output.
8. Selector results T1, frame covariance, sign/order, degeneracy locus.
9. Update/retrigger T2/T3, forcedness, domain, stopping cases.
10. History T4, uniqueness/convergence/path-dependence.
11. D_FOLD candidates and TARGET_SHAPED audit.
12. Genericity exceptional locus and actual selector avoidance/failure.
13. Coherence ⇒ NPU/A3 or residual Q*.
14. Cascade orientation and global orientation-cover/cocycle/holonomy.
15. Sequential versus simultaneous readings and six quantities.
16. CASCADE terminal.
17. M89 semantics and L1/L2/L3/L4 by all variants/policies.
18. Non-circular ablation results and S88 comparison.
19. Fold-reflection transport, pair-choice dependence, Spin lifts, inverse/composition/holonomy.
20. X_GAUGE, SEL_B, Higgs and X_TENSOR^Lorentz terminals.
21. C_ext/C_label, common F, history multiplicity and [FAM] terminal.
22. Comparator v2.1, both orientations, exact root/representation/chirality/charge/anomaly tables and v2 changes.
23. SST-89, extended terminal truth table, R89, gate v24 and STRUCT89.
24. Cascade-to-SM arrow diagram with a separate status for each arrow.
25. Formalisation status and imported theorem ledger.
26. All 170 task verdicts.
27. Verification telemetry, commit chain, bundle, ZIP/tree equality and SHA256.
28. Non-claims, exact blockers and next tasks from T6361.

## 7.3 Handoff first line

If all bundle/history checks actually pass, use:

`HISTORY: session89.bundle VERIFIED (refs session80..86, session88, session89; Session87 void/not run per AD-86). The author must fast-forward ccdr-derivation-audit to the session89 ref. Do not upload a squashed snapshot; if uploading a ZIP, use algebraphysicsflows_session89_source.zip (git archive; ZIP == tree verified).`

Otherwise state exactly which refs/files were verified, which were not, and what is delivered. Never use the verified line when verification did not pass.

---

# 8. TERMINAL ACCEPTANCE CRITERIA AND TRUTH TABLE

## 8.1 Layer-level acceptance

Session89 is complete only if:

- exactly 170 tasks T6191–T6360 exist, each with one verdict; no ★ task is PARTIALLY_PROVEN;
- S88 bundle/history is verified or preflight is accurately BLOCKED; S87 void state is not fabricated;
- all preregistrations precede results;
- imported theorem scopes remain intact in B89;
- LOCAL central cuts, reversal, assignments and invariants are decided with exact certificates or scoped obstructions;
- T1–T5 have individual terminal verdicts; cascade overall status is evaluated;
- sequential folds remain sequential; simultaneous/multidimensional reading is separate;
- genericity is separated from actual native selector avoidance;
- orientation cover and global section/obstruction are decided at stated scope;
- L1–L4 and P*/Q* are recomputed for every required variant/policy;
- ablation is computation-derived, not name-derived;
- field transport passes all choice/Spin/composition/holonomy tests before any connection claim;
- [FAM] obeys the category and multiplicity rules;
- comparator v2.1 reports both orientations and does not identify Lie types by dimensions alone;
- all layer labels and the overall terminal are consistent;
- packaging, bundle, handoff, SHA and next pointer are verified.

## 8.2 Extended overall terminal truth table (binding)

The evaluator must use these logical conditions. The overall theorem is about the full structural SM chain, not only the local algebra.

| Case | Condition | Overall terminal |
|---|---|---|
| A | Every required output is derived over the complete declared I89 premise inventory, including all explicitly listed imported theorem dependencies (for example I86/I88 where retained), with no additional P*/Q* or unlisted external structural premises; LOCAL, CASCADE, SELECTION, FIELD and FAMILY all meet the derived criterion; orientation is globally coherent where needed; comparator v2.1 is exact on every claimed target item | `SM_STRUCT_DERIVED_OVER[I89]` |
| B | Every required layer is certified from explicit typed minimal premise sets; L1/L2/L3/L4 pass for each reported P*/Q*; common models interpret every premise; all external/conditional scopes are printed in the terminal | `SM_STRUCT_CONDITIONAL[P*; Q*; L1..L4]` (omit Q* only when none is needed) |
| C | A required layer remains graph-only, rule-only, underdetermined, blocked or lacks a common model/proof; no formal contradiction to the whole theory is established | `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]` |
| D | A necessary claim is formally contradicted or falsified under the frozen premises and domain, and the contradiction invalidates the stated structural chain | `SM_STRUCT_OBSTRUCTED` |

Additional precedence rules:

1. `SEQUENTIAL_RULE_ONLY` is not a contradiction. If the full theorem requires the cascade, it prevents overall DERIVED and normally leaves GRAPH_ONLY unless a valid Q* conditional theorem is certified.
2. `UNDERDETERMINED`, `OPEN`, `BLOCKED_WITH_EXACT_REASON` and resource limits are not OBSTRUCTED.
3. A falsified *candidate reading* is scoped to that reading; it does not falsify the hard-core rule or every alternative reading.
4. If the LOCAL theorem is derived but CASCADE is rule-only, report LOCAL as derived and overall as GRAPH_ONLY. Never erase the LOCAL result.
5. If CASCADE is conditional on Q*, the overall conditional theorem must include Q*: `P*_total = P* ∪ Q*`.
6. If STRICT fails but SPLIT_ALL passes, report both. The governing terminal follows the actual author decision; an unanswered default is marked provisional and cannot be described as author adoption.
7. `SM_STRUCT_DERIVED_OVER[I89]` requires the full set of claimed structural outputs. If Higgs, Yukawa or families are excluded from the theorem, the theorem title/scope must say “local gauge-and-fermion representation theorem” rather than claiming a full SM derivation.
8. An exact local match of the gauge algebra/SM16/chirality/anomalies does not alone satisfy FIELD or FAMILY.
9. The comparator may have `NOT_DERIVED` categories and the overall theorem may still be a correctly scoped LOCAL theorem; it may not be called full SM derivation.
10. Resource-limited work cannot be used to select a more favourable terminal.

Test all four terminals and these edge cases with positive/negative/mutation tests. The code, not the report author, assigns the terminal.

---

# 9. FINAL RESPONSE FORMAT

The final Session89 response must report, in this order:

1. Overall SST-89 terminal and LOCAL/CASCADE/SELECTION/FIELD/FAMILY labels.
2. Scoped B89 and imported theorem dependencies; AD-76..91 compliance.
3. LOCAL-SM: central-cut classification, orientation reversal, standard/flipped assignments and unoriented invariants.
4. CASCADE T1–T5 verdicts: selector, update, re-trigger, history, D_FOLD, genericity, coherence and Q*.
5. Cascade edge orientation and global Z2 orientation-cover result.
6. Sequential versus simultaneous result and six-quantity table.
7. L1–L4, P*/Q* minima and computed ablation.
8. Fields: fold-reflection transport, Spin lift, holonomy, X_GAUGE, SEL_B, Higgs and Lorentz.
9. [FAM] result: C_ext/C_label, common F, history multiplicity discipline.
10. Comparator v2.1 exact verdicts for both orientations and every changed S88 verdict.
11. Errata, non-claims, formalisation and AD compliance.
12. Focused/regression Maven, Python, verifier/mutations and CI_NOT_RUN status.
13. Commit chain, verified refs, bundle, ZIP/tree equality, SHA256 and handoff.
14. Questions for the author beginning AD-92, each with a clearly labelled default (not a presumed answer).
15. Next pointer T6361.

Do not describe tasks, tests or certificates as physical discoveries unless they establish a mathematical result. Distinguish native theorem, imported theorem, finite certificate, numerical result, reading, conditional premise and open question.

END OF SESSION 89 PROMPT — T6191–T6360 (170 TASKS).
