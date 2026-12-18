# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 88 — 170-TASK DECISIVE STRUCTURAL / ALGEBRAIC STANDARD-MODEL PROGRAMME
## Four-layer conditional theorem, genuinely P*-driven A1-edge flow, exact comparator v2, associated-graded modules, and symbolic family classification (SST-88)

| Item | Value |
|---|---|
| Allocation | **T6021–T6190, exactly 170 tasks** |
| Mode | Structural/algebraic; implementation-first; proof-aware; terminal-theorem |
| Date | 18 December 2026 |
| Repository | `https://github.com/rakovpublic/algebraphysicsflows` |
| Branch | `ccdr-derivation-audit` |
| Task pointer | **T6021** |
| Next pointer | **T6191** |
| Decision state | AD-65..AD-75 answered by the author on 18 Dec 2026. AD-76 and AD-77 have defaults pending author confirmation. AD-1..AD-64 are carried. New questions AD-78 onward are proposals only, not adopted. |
| Primary scope | P7 structural SM chain: premise semantics, four-layer entailment, P*-driven flow, exact comparator, associated graded, symbolic family classification |
| Secondary scope | P1, P8 and P9 only through proved maps. D-STRAT is subordinate under AD-75. |
| Session predecessor | Session87 occupies the preceding task block. Do not reuse T5851–T6020. |

---

# 0. MISSION AND NON-NEGOTIABLE RULES

Session86 ended with `SM_STRUCT_CONDITIONAL[P*]`, based on 20 inclusion-minimal graph-relative premise sets of minimum cardinality 6. That result is preserved as the **L1 historical baseline**, not promoted to an algebraic theorem.

The Session86 audit exposed three central defects:

1. **Graph-relative entailment was mistaken for algebraic entailment.** `Session86StructGate.ok(mask)` tests graph status. The associated consistency witness interpreted configuration atoms, while several field/principle atoms were represented only as declared data.
2. **The end-to-end flow was not P*-driven.** `Session86Flow` called the fixed-coordinate `BiCayleyStandardModelChain.get()` path, using the fixed pair conventionally denoted `e1=(u,0)`, `e2=(0,u)`. The graph gate could be blocked while the output remained unchanged.
3. **The comparator was permissive.** Gauge types were inferred partly from ideal dimensions; Yukawa matching checked inclusion rather than equality; the L sector stood in for a Higgs field; doublet/triplet comparison reused a sector match; chirality was reduced to an “at least one unpaired component” test.

Other binding findings:

- `X23a` is the AD-2 author definition: a Whitney 0-cochain with affine extension, defining the domain on which the selector field is interpreted. It is not merely an “A1 clause”. `A1` is a purity predicate on the extended field and is reported as equivalent to `X22 + X23b` under the T4166 scope. Keep these as distinct objects/predicates and prove the exact relationship.
- `X_TENSOR` has inconsistent labels in Session86 records. AD-66 requires separate `X_TENSOR^alg` and `X_TENSOR^Lorentz` statuses.
- The Session86 family census was a bounded box. It is not a symbolic classification of the full native homogeneous-bundle category.
- The building result established an A1 incidence geometry and an edge stabiliser of dimension 28 in the tested construction. The proposed reductive Levi has dimension 13, with a proposed 15-dimensional complementary/unipotent part. A dimension match is not an isomorphism theorem.

The promising structural route is:

`native configuration / P* semantics → minimal-tripotent pair → pure-spinor lines → A1 edge → edge stabiliser and its Levi data → parametrised bi-Cayley chain → orbit-invariant representation data`.

This is a **research target**, not an assumed result. Prove or refute every arrow. In particular, the existence of an A1 edge does not show that a particular P* configuration selects that edge, and transitivity does not make orbit invariants P*-dependent.

## 0.1 Required four-layer theorem

SST-88 must report four distinct layers. Never collapse them into one status.

| Layer | Meaning | Minimum evidence |
|---|---|---|
| **L1** | Graph-relative entailment, retained from Session86 and re-expressed in the Session88 graph schema | Exact graph version, gate semantics, frozen candidate universe, reproducible mapping to the S86 result |
| **L2** | Algebraic entailment from frozen typed premise definitions and a correctly scoped base theory | A formal derivation in a frozen inference system, or a soundness theorem for each registered construction, plus checkable proof/certificate objects |
| **L3** | Model-theoretic consistency of every reported P* set | One common model per P* interpreting every premise, including field and principle premises, with construction provenance and no undeclared supplied-data placeholders |
| **L4** | Inclusion-minimality relative to the frozen candidate universe `U_PM88` under the **L2** entailment relation | Exhaustive subset/minimal-antichain certificate, or an explicitly bounded search labelled `UNDERDETERMINED`; no unqualified minimality claim |

The S86 20 minimal sets are **L1 regression inputs only**. They are not presumed to remain L2-minimal, and must not be copied into the Session88 conclusion as if L2 had already been checked.

## 0.2 Four permitted terminal labels and exact truth table

Exactly one terminal is emitted by code:

1. `SM_STRUCT_DERIVED_OVER[I88]`
2. `SM_STRUCT_CONDITIONAL[P*; L1..L4]`
3. `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`
4. `SM_STRUCT_OBSTRUCTED`

Use this decision order and truth table:

| Terminal | Required condition | Forbidden shortcut |
|---|---|---|
| `SM_STRUCT_DERIVED_OVER[I88]` | Every claimed mandatory structural chain statement follows from the properly scoped base theory `B88` alone (or from premises formally proved from `B88`); every registered derivation is sound; no unadopted P* premise is needed; no unresolved contradiction exists. P* is redundant or derivable. | Do not award this because a finite model happens to produce the target, because a graph gate passes, or because a conditional theorem is strong. |
| `SM_STRUCT_CONDITIONAL[P*; L1..L4]` | For every reported L2-minimal P*, L1 is recorded; L2 is soundly certified for every claimed chain step; L3 has a complete common model interpreting every premise; L4 is certified relative to the frozen `U_PM88`. All limitations and comparator mismatches remain explicit. | Do not imply a full physical SM derivation where Higgs, family, Lorentz, or comparator targets remain `NOT_DERIVED` or mismatched. The terminal applies only to the theorem's explicitly enumerated structural claims. |
| `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]` | L1 is the strongest certified layer, or the later layers are blocked/underdetermined; state the exact premise, chain step, layer, search bound, and reason. Use this if L2, L3, or L4 is not certified. If L1 itself cannot be reproduced, state that explicitly and treat the graph-only terminal as an evidence-limited outcome, not as a positive L1 result. | Do not call a resource timeout a mathematical contradiction. Do not hide an L2/L3/L4 gap behind a generic “conditional” label. |
| `SM_STRUCT_OBSTRUCTED` | A checkable contradiction, explicit countermodel to a claimed universal statement, algebraic obstruction, or proven inconsistency blocks the stated theorem in its declared scope. Give the smallest obstruction and scope. | Do not use for time limits, missing files, unavailability of Mathlib, incomplete search, or ordinary `BLOCKED`/`UNDERDETERMINED` results. |

The terminal evaluator must implement this table directly and test all four branches, including `OBSTRUCTED`. The theorem scope is the exact list of structural propositions proved. Comparator failures must be reported independently; a structural conditional theorem is not equivalent to “the full Standard Model has been derived”.

## 0.3 Hard-core invariants — do not alter

- CCDR P7 hard core remains local, asynchronous, **one-dimension-at-a-time** reduction with local saturation `χ_D^sat → 1`.
- It remains a formal premise, not a mechanism newly derived in this session.
- Stream T remains firewalled and `N_PRESCRIBED_ONLY` (S85/S86). No Session88 result feeds back into Stream T.
- The fold-to-star bridge (FSB) remains `CONDITIONAL_ON_PRINCIPLE` only under AD-60; do not silently promote it.
- No premise is adopted by this prompt. AD-65 and AD-70 remain `NOT YET`; P* remains conditional unless the evidence proves the premises from B88 without adopting them.
- Do not replace the hard core with a time-crystal or oscillating-crystallisation mechanism.

## 0.4 Implementation architecture

Required pipeline:

`Algebra → existing concrete builder / registered operations → MathTool → typed flow → certificate and independent verifier`.

Extend the existing architecture; do not create a parallel engine or wrapper stack. Reuse and extend `CCDRFinitePathAlgebra`, registered `CCDRFinitePathSession*Operations`, the existing typed graph, extension registry, and scenario matrix. No documentation-only “implementation”.

### Premise semantics

Every atom in `U_PM88` receives a frozen typed semantic object before it can participate in L2 or L3:

```java
interface PremiseSemantics<M, C> {
    TypeSignature typeSignature();
    FormalPredicate<M> predicate();
    InterpretationResult interpret(M model);
    ConsequenceMap consequences();
    CountermodelResult countermodel(ModelClass baseAndOtherPremises);
}
```

The exact Java shape may be adapted to existing repository conventions, but the semantics must be executable, typed, registered, versioned, and hashed. A premise that cannot be interpreted without an external assertion remains L1-only or is marked `BLOCKED_WITH_EXACT_REASON`.

### L2 soundness

A registered construction running on one example is **not** by itself an entailment proof. For each construction used in L2, provide at least one of:

- A proof object in a frozen inference system, checked by an independent proof checker; or
- A soundness theorem proving that, for every model satisfying the typed inputs/premises, the construction's output satisfies the declared conclusion.

A finite exhaustive certificate may prove a finite-domain theorem only when the domain is explicit and fully enumerated. It cannot silently prove an unrestricted or symbolic statement.

Use separate result labels:

- `CONSTRUCTS_IN_MODEL[model-id]`
- `PROVES_PREDICATE_IN_MODEL[model-id; predicate-id]`
- `ENTAILS_ALG[B88-scope; defs-hash; proof-id]`

Only the last supports L2. A construction success, a model witness, and a theorem proof are distinct facts.

### Base theory scope

Freeze `B88` in `PR-B88`. It consists of predating native definitions and only those derived atoms whose scopes are explicitly justified.

- X10, X22 and X23b must retain their actual theorem scopes and source/proof hashes.
- Session86 statements established only over `I86` remain `DERIVED_OVER[I86]`; they must not be silently promoted to global or unrestricted base facts.
- If X22/X23b are available only over `I86`, write `B88[I86]` and propagate that scope through every theorem, minimality result, model and terminal.
- If broader scope is claimed, provide an independent proof that removes the `I86` restriction.
- AD-76 default YES moves X23a into B as a definition/domain item only; it does not adopt a new physical premise or prove any consequence of X23a.

Freeze both AD-76 variants:

- **Variant A:** X23a is in B88 as the AD-2 definition; the candidate pool excludes X23a.
- **Variant B:** legacy S86 arrangement; X23a remains in the candidate pool.

Never count the same definition twice. State how the candidate universe changes and compare the results.

### Flow

Create `sm-flow-88`. It consumes typed P* semantic objects and a common model/configuration and constructs its selected tripotent pair or A1 edge. It must not use fixed coordinates as production inputs or call the old `BiCayleyStandardModelChain.get()` path. Add a parametrised `BiCayleyStandardModelChain.of(e1,e2)` and keep the old chain only as a post-hash regression oracle.

### Comparator

Comparator v2 is a separate read-only operation. It may read immutable, already-hashed flow outputs; it must not mutate builders, premises, or flow results.

### Hardcoding restrictions

No hardcoded SM matrices, charges, sector lists, `e1/e2` coordinates, expected output spectra, integer family count, Higgs quantum numbers, or desired gauge types in production builders. The comparator may contain a separately versioned mathematical target table, isolated from the construction path. The verifier generates its implementation file list from the operation registry, not a manually maintained allowlist.

Lean checks certificates only (AD-55). Mathlib installation is optional; attempt the documented `cos-install manual ... --app ccdr-research-toolchain` only if available. Never claim formal proof merely because Lean files compile or `native_decide` checks a finite certificate.

## 0.5 Status vocabulary

### Task verdicts

- `PROVEN_AND_IMPLEMENTED`
- `PROVEN_COMPUTER_ASSISTED`
- `PROVEN_COMPUTER_ASSISTED_MODULO[theorem]`
- `PROVEN_FORMALLY_CHECKED`
- `FINITE_CERTIFICATE_CHECKED`
- `PARTIALLY_PROVEN`
- `CONDITIONAL`
- `FALSIFIED`
- `NO_GO_SCOPED[U]`
- `UNDERDETERMINED`
- `BLOCKED_WITH_EXACT_REASON`
- `OPEN`

A ★ task must end with one terminal verdict, never `PARTIALLY_PROVEN`. A ★ task may be `BLOCKED_WITH_EXACT_REASON`, `UNDERDETERMINED`, `FALSIFIED`, or a scoped `NO_GO` when evidence requires it.

### Layer and construction labels

- `ENTAILS_GRAPH[v23]`
- `CONSTRUCTS_IN_MODEL[model-id]`
- `PROVES_PREDICATE_IN_MODEL[model-id; predicate-id]`
- `ENTAILS_ALG[B88-scope; defs-hash; proof-id]`
- `CONSISTENT_MODEL[model-id]`
- `MINIMAL_REL[U_PM88; antichain-hash]`
- `REDUNDANT_OVER[B88 + other-premises]`
- `L1_ONLY[reason]`

### Comparator v2 verdicts

- `EXACT_MATCH`
- `MATCH_WITH_EXTRA_COUPLINGS`
- `PARTIAL_MATCH`
- `MISMATCH`
- `NOT_DERIVED`

### Flow-output provenance labels

- `DRIVEN_BY_PSTAR`
- `LOCAL_INVARIANT_OF_A1_ORBIT`
- `NOT_DRIVEN`

### Family labels

- `DERIVED_OVER[I88]`
- `NO_GO_SCOPED[C88]`
- `UNDERDETERMINED[exact-parameter-or-domain]`
- `PROVEN_COMPUTER_ASSISTED_MODULO[Borel-Weil-Bott]`

One status per cell. Do not mix statuses in one cell. Use a separate scope field and evidence reference.

## 0.6 Anti-laundering rules — carry Rules 1–30 and add Rules 31–40

31. **Semantics before entailment.** No premise enters L2 or L3 until its typed semantics, predicate, interpretation rules, dependencies, and hash are frozen in `PR-SEM88`.
32. **Model construction is not entailment.** A successful construction in one model yields `CONSTRUCTS_IN_MODEL`, not `ENTAILS_ALG`. L2 requires a proof object or a checked universal soundness theorem.
33. **Scoped base theory.** Every imported theorem carries its original scope. An `I86`-relative result cannot become an unrestricted axiom merely by inclusion in B88.
34. **Flow dependence.** An output counts as `DRIVEN_BY_PSTAR` only if it is computed from an object constructed from P* content and ablation of a necessary premise makes that object/output undefined or changes it. Gate status alone never drives an output.
35. **Orbit invariance.** If a result is constant on the A1-edge orbit, label it `LOCAL_INVARIANT_OF_A1_ORBIT`; do not falsely call it P*-dependent. A P* may select a representative even when the final invariant is orbit-constant. Certify the selection map and invariant separately.
36. **Representative independence.** Prove the general equivariance/orbit-invariance theorem. Conjugating elements for at least 20 sampled edges are regression evidence, not a substitute for the theorem. If only orbit invariants are reported, prove they are well-defined on the orbit.
37. **Comparator exactness.** Compare exact Lie types, real forms, representations with multiplicities, charge lattices/normalisations, chirality, scalar fields and exact coupling sets. Inclusion is not equality. Missing target fields produce `NOT_DERIVED`.
38. **Index is not multiplicity.** Euler characteristic, virtual index, a 3-dimensional sector, and a 3-dimensional family multiplicity space are different statements. Only a native common `F` with `W_f ≅ S+ ⊗ F` (and the required sector/chirality compatibility) supports [FAM].
39. **Filtration is not splitting or connection.** `gr L` is a native intermediate under AD-67. It yields neither a splitting, gauge connection, curvature, nor Higgs field without separate proof.
40. **Packaging integrity.** The source archive is created from the final commit using `git archive`. The verifier compares paths, modes where represented, and blob contents against the commit tree. No hand-built ZIP is accepted.

## 0.7 Do not repeat

Do not rerun as a new result, except for regression or a specific necessary delta:

- The S86 bounded closure `I86^{≤3}` enumeration.
- The old `2^20` graph-gate PMT as a result in itself; reuse it only as frozen L1 evidence.
- The bounded AD-62 189-tuple family census as if it were a new classification.
- TR85 / FL86 transport tests.
- The k=5 nilpotent classification.
- The S86 NPU equivalence theorem.
- Stream T analyses.

Do not reproduce these analyses merely to increase task/test counts. If new work uses an old result, cite its exact source, hash, scope and limitations.

---

# 1. INPUT STATE, REPOSITORY PREFLIGHT AND PROVENANCE

## 1.1 Mandatory live preflight

At execution, fetch the actual `ccdr-derivation-audit` branch head. Do not assume that the prompt-preparation snapshot is still current. Record machine-readably:

- Full HEAD SHA, parents, tree SHA, branch, clean/dirty state, task pointer and commit timestamp.
- Java, Maven, Python, Lean and Mathlib versions/availability.
- Operation-registry count, typed-graph counts, graph schema version and test inventory.
- Available memory/disk/time constraints where exposed by the runtime.
- Exact `session86.bundle` and Session87 history refs available to the checkout.

Prompt-preparation reference only (not an execution-time assertion): public snapshot `29d5e559d2ac9f76e7dfa0520990996c0bbac425`, message `upd`, tree `573a27c8ba0af20fb1c3ded5c85fb4c17695a331`. If branch HEAD differs, preserve and explain the intervening history; never reset or overwrite it.

The prior audit described the S86 final commit by abbreviated SHA `0475028a` (tree prefix `2892022e`), with refs `S86-VERIFY` (`a49525b7`), `S86-RESULTS` (`a75dbfb5`) and `S86-PREREG` (`3e1360dc`). These abbreviations are hints only. Verify the full object IDs from `session86.bundle` using `git bundle verify`, `git bundle list-heads`, and object lookup. Never fabricate a full SHA or substitute a different commit if the bundle does not contain the referenced object.

Session88 preregistration must preserve the current branch history and be based on the verified Session87 final history plus the actual current branch head. If the exact Session86/87 history is unavailable, mark the relevant history tasks `BLOCKED_WITH_EXACT_REASON`; do not fabricate a merge parent.

## 1.2 Session86 frozen baseline

The external audit recorded this baseline at the S86 final object (verify the exact object before relying on it):

| Check | Recorded result |
|---|---:|
| Compile | exit 0 |
| Focused Session86 test + coverage | 9/0/0/0 |
| Independent Python | 12/12 |
| Session86 verifier | 28/28 |
| Mutations rejected | 22/22 |
| Regression | 127 tests, 0 failures (reported) |
| Operations | 4,458 (4,415 + 43) |
| Typed graph v21 | 1,804 nodes / 4,232 edges / 101 EXT / 0 violations |
| Lean | 3 finite `native_decide` certificate files; 0 formal proofs; no Mathlib in that run |

Session86 mathematical results retained with scope:

- SST-86: `SM_STRUCT_CONDITIONAL[P*]`, graph-relative only.
- Old graph PMT: 45,864 of 1,048,576 subsets entailed; 20 inclusion-minimal sets, minimum cardinality 6. Every minimal set contained `SEL_B`, `X23a`, `X_GAUGE`, and `X_TENSOR`.
- Bounded closure `I86^{≤3}`: 257,078 terms; zero derivations for the tested residues. This is bounded-scope evidence only.
- Selection: symbolic NPU/A3/LINE relation as reported in S86; `NO_GO_SCOPED[I86^{≤3}]`; FSB ⇒ NPU in the stated S86 scope. Do not rerun the theorem as new work.
- Building: 16 complexes, 129 edges, vertex stabiliser dimension 35, edge stabiliser dimension 28, tested Weyl distance 1. `N=L_x∩L_y` has dimension 3 and no invariant complement in the tested edge module. Only the constant S+ identity transport passed and was flat. This is not a derived nontrivial gauge connection.
- `X_GAUGE`: `NO_GO_SCOPED[U86-BLD × FL86]` in the tested S86 search domain.
- D-STRAT: k=5 normaliser order 600, 48 reflections, degrees (20,30), theorem-modulo status; 106 nilpotent classes in the tested pipeline; mixed orbits blocked; k=4 dual certificate recorded.
- Fixed-chain output: `dim g''=12`; ideals of dimensions 8 and 3; centre dimension 1. Sectors `(dim,6Y)`: `(2,-3)`, `(3,2)`, `(3,-4)`, `(6,1)`, `(1,6)`, `(1,0)`. Chirality summary: 15 unpaired in the reported convention. 21 Yukawa slots, 17 allowed. Anomaly traces reported zero.
- S86 comparator: 7 `MATCH` labels, family `NOT_DERIVED_IN_FLOW`; these are historical outputs, not accepted exact SM matches.
- S86 graph v21: 1,804 nodes, 4,232 edges, 101 EXT, 0 violations.

Use the raw reports and JSON evidence as the source of truth. If a number differs after reproduction, preserve both the historical value and the reproduced value, with exact scope and explanation.

## 1.3 Required Session86/87 input files

Retrieve and hash all relevant files before implementation:

- `SESSION86_REPORT_T5681_PLUS.md`, `SESSION86_HANDOFF.md`, `SST86_STRUCTURAL_SM_TERMINAL_THEOREM.md`, `PMT86_PREMISE_MINIMAL_THEOREM.md`, `NATIVE_CLOSURE_I86.md`.
- All `docs/audit/*_S86.md` and `docs/audit/evidence/session86/*`, especially `FLOW_OUTPUTS_S86.json`, `COMPARATOR_S86.json`, `OPS_ROWS_S86.json`, and all preregistration files.
- `Session86Flow.java`, `Session86Comparator.java`, `Session86StructGate.java`, `Session86TypedGraph.java`, `BiCayleyStandardModelChain.java`, `Session79Premises.java`, `Session77TypedGraph.java` (including T4166 lineage).
- `tools/session86/*`, `formal/session86/*`, `Session86_audit.md`.
- Predating documents with verified blobs: CCDR v7.10 (reported blob `6ed06504`) and Synthesis v3.9 (reported blob `9ac4bba1`). Verify exact objects/blobs; do not rely on short hashes alone.
- Session87 preregistration/results/verification and bundle, where present.

Create a machine-readable source inventory with path, full blob SHA, origin commit, status (present/missing), and the exact downstream task depending on it.

## 1.4 Session86 errata E1–E8 carried into Session88

| ID | Finding | Binding action |
|---|---|---|
| E1 | S86 PMT was graph-relative; field/principle atoms were not fully interpreted | Re-label L1; implement typed semantics and L2/L3 proof/model checks |
| E2 | S86 fixed-coordinate flow did not consume P* | Construct edge/tripotent input from P* semantics; ablation and provenance |
| E3 | Comparator overclaimed by dimension and inclusion | Comparator v2 exact comparisons |
| E4 | X23a was misdescribed as the A1 clause | Reconcile AD-2 definition, A1 predicate, X22/X23b theorem and scope |
| E5 | Family search was bounded | Symbolic full-category classification with direct-sum safeguards |
| E6 | No invariant complement does not imply no native graded structure | Compute associated graded and extension class in a frozen module category |
| E7 | X_TENSOR labels inconsistent | Separate algebraic and Lorentz parts, one label per object everywhere |
| E8 | Source ZIP omitted theorem notes/gz files; old terminal implementation did not exercise OBSTRUCTED | Use `git archive`; tree/ZIP equality check; test all four terminals |

---

# 2. AUTHOR DECISIONS — SESSION88

Store the decision ledger in `docs/audit/AUTHOR_DECISIONS_S88.json`. Preserve the provenance and exact wording of prior answers.

## 2.1 Carried binding decisions

- AD-1..AD-64 carry unchanged. In particular: AD-41 strict; AD-47, AD-51, AD-57 and AD-64 remain `NOT YET`; AD-52..56 and AD-58..63 remain `YES`.
- AD-65: `NOT YET` — do not adopt P*.
- AD-66: `YES` — split `X_TENSOR^alg` and `X_TENSOR^Lorentz`.
- AD-67: `YES` — filtration/associated graded is a native intermediate; no automatic gauge/Higgs claim.
- AD-68: `YES` — investigate the full native OG+ homogeneous category symbolically.
- AD-69: `YES` — continue and expand building-based gauge investigation.
- AD-70: `NOT YET` — do not adopt NPU, FSB or MAX_INSTABILITY. Treat them as a common selection role for bookkeeping only; do not assume equivalence.
- AD-71: `YES` — require a genuinely P*-driven flow and representative-independence certificates.
- AD-72: `YES` — exact comparator v2.
- AD-73: `YES` — distinguish object construction from predicate/theorem derivation.
- AD-74: `YES` — require a common model interpreting every premise, including fields/principles.
- AD-75: `NO` — D-STRAT subordinate unless a direct dependency is proved; at most five compute tasks otherwise.

## 2.2 New defaults pending author confirmation

| AD | Question | Default and consequence |
|---|---|---|
| AD-76 | Is X23a the AD-2 author definition of the selector domain and therefore part of B, not a separate removable premise? | **YES as a definition/base-language item only.** Run both variants: X23a in B and X23a retained in the legacy pool. This is not premise adoption. |
| AD-77 | What counts as a Yukawa target in comparator v2? | The SM Yukawa target requires a separate scalar doublet field actually produced by the flow. Without it, Yukawa is `NOT_DERIVED`. Report W-internal trilinear invariants separately as structural data, never as SM Yukawa matches. |

Until the author answers, defaults are recorded as `DEFAULT_PENDING`, not as a new adopted premise. A default must not be represented as an author-confirmed answer.

## 2.3 Proposed author questions AD-78 onward — not binding until answered

Include these in the final decision packet; do not stall implementation waiting for answers.

| AD | Question | Default |
|---|---|---|
| AD-78 | Should the general A1-edge transitivity theorem be required independently of the sampled conjugating-element tests? | YES. Sampled elements are tests, not the general proof. |
| AD-79 | Should L2 require a proof object or a checked universal soundness theorem for every registered construction? | YES. A single successful model construction is insufficient. |
| AD-80 | Should every imported X10/X22/X23b result retain its exact source scope, including `I86` restrictions? | YES. No scope promotion without a separate proof. |
| AD-81 | Should arbitrary finite direct sums be excluded as evidence for geometric family generation? | YES. Report direct-sum multiplicity separately; require natural label-generated multiplicity. |
| AD-82 | Should U(1) normalization be fixed by the native primitive character/weight lattice before comparison, rather than fitted to SM target charges? | YES. Report residual normalization ambiguity if the native lattice does not fix it. |
| AD-83 | Should BWB computations remain `MODULO[Borel-Weil-Bott]` unless the theorem itself is proved/formalised, even if the Weyl-group calculation is native? | YES. |
| AD-84 | Should `SM_STRUCT_DERIVED_OVER[I88]` require all claimed structural outputs from B88 alone, without any unadopted P* assumption? | YES. |

---

# 3. MATHEMATICAL TARGETS AND REQUIRED DEFINITIONS

## 3.1 Base theory and premise semantics — Block B

Define two explicit base-theory variants:

- `B88-A`: predating native definitions plus only the derived atoms whose original scope is retained; X23a is included as the AD-2 definition/domain item under AD-76.
- `B88-B`: same scoped base facts, but X23a remains in the legacy candidate pool for direct comparison with S86.

If X10, X22 or X23b is only proved over `I86`, the base is explicitly `B88-A[I86]`/`B88-B[I86]`. The theorem cannot be stated over unrestricted B88 unless the scope is independently widened.

Freeze the candidate universe `U_PM88` from the S86 premise pool, with these rules:

1. Variant A removes X23a from the premise pool because its definition is in B; Variant B retains the legacy S86 placement.
2. NPU, FSB, MAX_INSTABILITY and P_KN_DEG remain individually typed atoms. They may share a role tag `SELECTION_ROLE`, but no equivalence or interchangeability is presumed.
3. D_FOLD, H_UNIQUE and N_DIST remain separate candidates unless a proof establishes an exact implication/equivalence in the declared scope.
4. Every universe member has a stable atom ID, type, formal predicate, source/hash, consequence map, model interpretation, and countermodel/independence result or exact redundancy reason.

For every premise, freeze in `PR-SEM88`:

| Field | Required content |
|---|---|
| Type | Configuration predicate, object-existence predicate, field predicate, principle, numerical constraint, or other precisely defined type |
| Formal content | Typed predicate/object schema, not prose alone |
| Domain | The exact model class and base-theory scope |
| Interpretation | Executable `interpret(Model)` returning proof-carrying truth/falsehood/undefined |
| Consequence map | Exact chain steps and constructions consuming the premise |
| Provenance | How each witness is generated; no unlabelled externally supplied data |
| Independence | Countermodel of B + all other candidates where the premise's specified consequence fails, or `REDUNDANT_OVER[B+others]` with proof |

Do not demand a countermodel if the premise is logically redundant. Do not invent one. Conversely, do not report `REDUNDANT` merely because a finite search found no countermodel.

### L2 — algebraic entailment

Freeze a small inference kernel and proof-object schema. Each mandatory chain step S1–S11 (with S6 split where applicable) is a proposition/predicate with typed premises and conclusion. Each registered builder used in the derivation must have a soundness theorem.

For every P* and every claimed step `S_i`, L2 requires:

1. The exact premise semantic objects consumed.
2. A proof term, or a checked theorem that the registered operation is sound for all models of its input predicates.
3. A conclusion certificate checked independently of the builder.
4. The source definition hashes and base scope.

A construction performed for one chosen configuration is only `CONSTRUCTS_IN_MODEL`. It supports L3/model construction, not L2. If only a finite configuration space is covered, state the finite quantifier domain and label the result finite-scope.

### L3 — common-model consistency

For each reported P*, build one explicit common model `M(P*)` interpreting every member of `B88 ∪ P*`, including all field/principle premises. It must contain, as required by the selected atoms:

- A configuration/star/complex and its incidence relations.
- All carriers and maps.
- The selected edge/tripotent data, including the relation to the A1 building.
- An `N_e` section and the exact predicate it satisfies.
- Fibre/transport data satisfying the typed transport premise, if present.
- A tensor carrier satisfying the algebraic tensor premise, if present.
- The family object and its construction from the frozen category, if present.
- Proof/provenance objects for every component, including dependencies and hashes.

All premises must be interpreted by the frozen interpreter. A field object copied into the model as an arbitrary constant is not a construction. If a field is supplied as an explicit witness by a premise, identify that premise and do not claim the field was derived from B alone. Count and report `declared-data` atoms; the desired outcome is zero unexplained declared-data atoms. If this cannot be achieved, report the exact atom and why.

L3 proves consistency/existence of a common model. It does not prove that every model of the premises has the desired structure; that is L2.

### L4 — minimality under L2

The S86 20 sets are seed/regression candidates only. Recompute the L2 entailment antichain under both AD-76 variants.

- Search all subsets of the frozen `U_PM88` when feasible; use caching/pruning but preserve a verifiable completeness certificate.
- If exhaustive search is not feasible, define the exact explored neighbourhood and bounds. Report `UNDERDETERMINED[search-domain]`; do not issue `MINIMAL_REL` for the full universe.
- A set is minimal only if it entails the declared full structural conclusion under L2 and no proper subset does. If the conclusion consists of multiple steps, state whether minimality is for the full conjunction or each step separately.
- Report both L2 antichains and the delta against the S86 L1 antichain. Never compare cardinalities without showing that the universes and conclusion predicates are the same.

## 3.2 X23a / A1 reconciliation

Settle this from source provenance and theorem dependencies:

- X23a is the AD-2 selector-domain definition: Whitney 0-cochain with affine extension.
- A1 is the purity predicate applied to the X23a-extended field.
- T4166 is reported to establish `A1 ⇔ X22 + X23b` over the applicable X23a domain. Verify exact hypotheses, quantifiers and scope.

Give exactly one semantic label to each object:

- `X23a`: definition/domain item in B (Variant A) and legacy premise candidate in Variant B.
- `A1`: predicate/theorem, with its derivation/redundancy status relative to X22/X23b and exact scope.

Do not call X23a equivalent to A1. Do not count a definition and its consequence as two independent premise atoms. Explain the effect on the L1/L2 antichains and minimum cardinalities in both variants.

## 3.3 P*-driven flow: tripotent, pure-spinor and A1-edge route — Block C

### C1. Tripotent/pure-spinor dictionary

Test and prove or refute the correspondence between minimal tripotents of `W = O_C^2` and pure-spinor lines in `S+`. Provide:

- The exact Jordan algebra, scalar field, conjugation, normalisation and minimality definition.
- The map from a minimal tripotent to a pure-spinor line and the inverse where it exists.
- Proof of well-definedness, injectivity/surjectivity or exact quotient statement.
- Exact dependence on the chosen real/complex form.
- Regression over all applicable U86-BLD labels.

Do not assume the dictionary merely because dimensions agree.

### C2. Colinear pair ↔ A1 edge

Prove or refute:

`e2 ∈ W_{1/2}(e1)` for a pair of minimal tripotents iff the corresponding maximal isotropic 5-spaces define an A1 edge, with `dim(L_x ∩ L_y)=3` under the frozen Weyl-distance convention.

State the exact direction of each implication, all hypotheses, and negative controls. Verify all 129 S86 building edges where the dictionary applies, plus Weyl-distance-2 and opposite-pair controls. Do not confuse a sampled finite correspondence with the general theorem.

### C3. Transitivity

Prove the general theorem that the relevant structure group (Spin(10), if that is the correct group) acts transitively on the specified A1-edge orbit. Identify whether there are multiple edge orbits, including orientation/component distinctions. Supply conjugating elements from a fixed reference edge to at least 20 distinct native sample edges as regression evidence.

### C4. EDGE-LEVI conjecture

For an A1 edge `(x,y)`, define without ambiguity:

- The full edge stabiliser `h_xy`.
- The intersection of parabolics/stabilisers `P_x ∩ P_y`.
- Its reductive Levi factor and unipotent radical.
- The compact real form and any quotient/central reduction used.

Decide whether `g''(e1,e2)` is isomorphic to the compact Levi or to a precisely defined quotient by one central direction. Required evidence:

- An exact bracket-preserving isomorphism, not dimension matching.
- The centre and derived algebra of each side.
- Cartan matrices, real-form/Killing-form data, root spaces and module action.
- The exact removed central generator, its character/action and proof it is the correct quotient.
- Reconciliation of the expected dimension arithmetic `28 = 13 + 15` and the `13 → 12` issue. Treat these as hypotheses to check, not fixed targets.

If the 28-dimensional algebra is not a semidirect sum of a 13-dimensional Levi and a 15-dimensional module in the claimed sense, report the exact alternative decomposition.

### C5. Parametrised chain and representative invariance

Add `BiCayleyStandardModelChain.of(e1,e2)`. Verify `of(fixed-pair)` reproduces the old S86 output byte-for-byte before comparator changes. Run it on at least 20 distinct native A1 edges.

Prove a general equivariance theorem:

`of(g·e1, g·e2) = g·of(e1,e2)` (or the correctly typed equivalent),

and prove that each reported orbit invariant descends to the orbit. Sample conjugating elements are tests of the theorem, not its proof.

### C6. Genuine P*-driven flow and ablation

For every L2-minimal P* produced in Block B, in both AD-76 variants:

1. Interpret the P* configuration/model.
2. Construct the tripotent pair/edge from its semantic content, using registered operations.
3. Show how the selection-role atom(s) determine the selected edge/edge plane. “There exists some edge” is insufficient.
4. Supply family and field objects only from the premise semantics that require them; never insert arbitrary stand-ins.
5. Run the parametrised chain and hash the outputs before comparator v2.
6. Ablate each atom and report per object/output: undefined, changed, unchanged, or dependent only through a specified downstream premise.
7. Classify every output as `DRIVEN_BY_PSTAR`, `LOCAL_INVARIANT_OF_A1_ORBIT`, or `NOT_DRIVEN` with certificates.
8. Explain every difference between P* sets. If outputs are equal by transitivity, say that they are orbit invariants, not evidence that P* has no construction role.

Run negative controls on Weyl distance 2, opposite pairs and non-colinear pairs. Identify how `g''` changes or report the exact obstruction/undefined state.

### C7. Derived representation data

Only after the edge-Levi theorem is proved (or with an explicit conditional label), compute:

- The proposed central/U(1) direction from native edge data.
- Hypercharge-like weights of `S+`, with normalisation fixed from the primitive native character/weight lattice, not fitted to SM target values.
- Chirality: exact `W` versus `W̄` decomposition as modules, including self-conjugate, real, complex and quaternionic types.
- Sector branching with highest weights and multiplicities.

Keep the native U(1) generator and its normalisation ambiguity distinct from target charge comparison.

## 3.4 Comparator v2 — Block D

Freeze a comparator-internal target table in `PR-CMP88`, with version/hash. The target table is not a production builder and cannot feed expected values back into the flow.

Compare the flow output to the target in these independent categories:

1. **Gauge algebra:** simple ideals, Lie types, centres, compact real forms, Killing forms, global form/central quotient where available.
2. **Representation content:** exact irreducible components with multiplicities, highest weights, colour/weak representation pair, and hypercharge weight.
3. **Charge conventions:** primitive integral character lattice, rational normalisation, global charge lattice and any quotient. Never rescale the native generator merely to force a match. If normalization remains ambiguous, report a family of compatible normalisations and `PARTIAL_MATCH`/`UNDERDETERMINED` as appropriate.
4. **Chirality:** `W` versus `W̄` as exact modules; per-component complex/real/quaternionic type; multiplicities and conjugate pairing.
5. **Higgs:** an explicit scalar (Lorentz spin 0) doublet field as a distinct flow-produced object. A fermionic sector, graded module, or representation occurring inside W is not a Higgs field.
6. **Yukawa:** exact allowed-coupling set derived using an explicit flow-produced scalar doublet. Under AD-77 default, if no such scalar field exists, verdict is `NOT_DERIVED`. Report W-internal trilinear invariants in a separate structural table only.
7. **Doublet/triplet:** explicit field/carrier comparison, independent of sector matching.
8. **Anomalies:** exact SU(3)^3, SU(2)^2Y, SU(3)^2Y, Y^3, gravitational–Y and any applicable global anomaly checks. State representation and normalisation conventions.
9. **Families:** compare only after Block F has a genuine common multiplicity space F; no sector dimension or index substitution.

For each simple ideal, certify simplicity, Cartan matrix/root data and Killing-form signature. For each representation, certify highest weights and multiplicities. For couplings, compare the entire allowed set against the target set.

Verdict rules:

- `EXACT_MATCH`: exact equality of the relevant complete data, including multiplicities and conventions.
- `MATCH_WITH_EXTRA_COUPLINGS`: the target allowed-coupling set is a strict subset of the computed set; list every extra and type. Do not use this label for a representation mismatch.
- `PARTIAL_MATCH`: some, but not all, independently stated target components match; enumerate exact matches and gaps.
- `MISMATCH`: a checkable contradiction with the target in the stated convention.
- `NOT_DERIVED`: required flow object is absent or not constructed; do not infer a substitute.

Run the S86 comparator unchanged as regression, then v2 on S86 fixed-chain outputs and Session88 P*-driven outputs. Report every verdict change and why.

## 3.5 Associated graded, extensions and fields — Block E

For every applicable A1 edge, use the exact short exact sequence:

`0 → N → L_x → L_x/N → 0`, where `N=L_x∩L_y`.

Freeze the module category before computing Ext:

- Base field/ring (Q, algebraic extension, or C) and scalar-extension map.
- Exact edge stabiliser/Levi Lie algebra acting on each module.
- Finite-dimensional module category and morphisms.
- Whether the category is semisimple; do not assume it is.

Compute:

1. The action on N and L_x/N, highest weights and irreducibility/inequivalence.
2. The extension class in `Ext^1_{h_xy}(L_x/N,N)` as a cocycle modulo coboundaries, including the dimension of the Ext space where computable.
3. Whether the specific extension is zero/nonzero, and whether that result is canonical under all choices.
4. Building compatibility along paths and triangles, including transition/conjugation maps and any obstruction cocycles.
5. Graded fibres N, L/N, duals and exterior powers over all 129 S86 edges; do not infer a global bundle solely from local module data.
6. Equivariant edge maps, inverses, composition and holonomy. A projection or quotient map is not a connection (AD-61).
7. Curvature/holonomy only when a genuine connection and comparison maps have been defined.
8. Induced filtration on S+ and the graded decomposition of the relevant parabolic/so(10) algebra.
9. The 15-dimensional complement/unipotent radical as a Levi module, if that decomposition is proven.
10. Kostant cohomology results with explicit theorem-modulo labels unless the theorem itself is formalised.

The absence of an invariant complement in S86 establishes non-splitting only in the exact category/action where that fact is proved. It does not by itself give the dimension or full structure of Ext^1.

End with one consistent status each for `SEL_B` and `X_GAUGE`. A native filtration or nontrivial extension is not automatically a gauge field or Higgs field. State doublet/triplet conclusions only as graded statements unless a separate field construction is proved.

## 3.6 Symbolic family classification — Block F

Let `OG+ = Spin(10)/P5`. Define `C88` as a precisely frozen native homogeneous-bundle category; do not use “full category” without defining its objects and closure operations.

### Category decomposition

- `C_irr`: irreducible P5-modules indexed by P5-dominant weights in the **full native weight lattice**, with the lattice and dominance inequalities explicitly defined.
- `C_ext`: objects obtained by finite extensions generated by the label-built/native modules. Record extension classes, not just composition factors.
- `C_sum`: finite direct sums, tracked separately for accounting. Arbitrary direct sums or repeated copies cannot be used to manufacture a 3-family result.
- `C_label`: objects generated by the actual native labels and morphisms/extension operations registered in the repository.

The classification target is the union of the allowed native objects in `C_irr`, `C_ext` and `C_label`. `C_sum` is not admissible as evidence of family generation unless the multiplicity is forced by a native construction/natural object and not inserted as an arbitrary coefficient.

### Required symbolic programme

1. Freeze the weight lattice, parabolic convention, positive roots, Weyl group, rho and dot action.
2. Implement exact native Weyl-group actions, regularity/singularity checks and cohomological degree as symbolic functions of λ, without arbitrary weight cutoffs.
3. Keep the theorem dependency honest: native Weyl calculations do not prove Borel–Weil–Bott. Unless BWB itself is established, each use of the theorem remains `PROVEN_COMPUTER_ASSISTED_MODULO[Borel-Weil-Bott]` or the precise theorem dependency.
4. Derive the closed-form multiplicity `m_{S+}(λ)` and the finite dot-orbit/preimage list of P5-dominant λ whose cohomology can equal S+; prove completeness of the list.
5. For reducible bundles/extensions, use composition series, long exact sequences/spectral sequences and explicit differentials/cancellations. Do not assume multiplicities add across non-split extensions.
6. Classify all admissible E for which `H^q(OG+,E) ≅ S+ ⊗ F` in one cohomological degree as Spin(10)-modules. Define `F = Hom_Spin(10)(S+, H^q(E))` with the residual multiplicity-space structure stated explicitly.
7. Determine whether a common F is produced naturally for all required sectors, is native, and is chirality-compatible.
8. Test `dim(F)=3` only as a theorem outcome. Do not hardcode 3 in builders, search bounds, candidate construction or acceptance logic.
9. Distinguish four separate outputs: Euler characteristic, virtual index, sector dimension, and actual family multiplicity dim(F).
10. If the symbolic classification excludes dim(F)=3, issue `NO_GO_SCOPED[C88]` with a proof covering the full declared category. If a parameter/domain remains unclassified, issue `UNDERDETERMINED` with the exact parameter. A bounded sample cannot support a full-category no-go.

Required independent checks: symbolic sample re-evaluation, Weyl dimension formula, character identities, and a second implementation of representative symbolic cases. Use Lean where meaningful, but do not claim a formal theorem beyond the checked content.

## 3.7 SST-88 theorem statement

SST-88 must state:

- Exactly one of the four terminals from §0.2, evaluated by code.
- `B88-A` and `B88-B`, with all imported theorem scopes.
- `U_PM88` and both AD-76 variants.
- The S86 L1 antichain as immutable historical data, and the newly computed L2 antichain(s) separately.
- For every reported P*: L1, L2, L3 and L4 results with proof/model hashes and exact failures.
- Typed premise semantics and independence/redundancy results.
- X23a/A1 reconciliation.
- P*-driven flow: selection map, tripotent/pure-spinor/edge dictionary, EDGE-LEVI result, representative independence, per-output ablation and cross-P* comparison.
- Comparator v2 verdicts and S86→S88 changes.
- Associated-graded modules, Ext class, building compatibility, transport/holonomy, SEL_B and X_GAUGE statuses.
- Symbolic family category and theorem, [FAM] terminal and rule-38 table.
- Separate `X_TENSOR^alg` and `X_TENSOR^Lorentz` statuses.
- D-STRAT dependency status and exact non-claims.

---

# 4. TASK PLAN — EXACTLY 170 TASKS

## Allocation

| Block | Tasks | Count | Focus |
|---|---:|---:|---|
| A | T6021–T6035 | 15 | Preflight, provenance, packaging, errata, AD ledger and preregistration |
| B | T6036–T6066 | 31 | Typed semantics, sound L2, common L3 models, L4 antichain, X23a/A1 and base scope |
| C | T6067–T6094 | 28 | Tripotent/edge theorem, EDGE-LEVI, P*-driven flow, ablation and orbit invariance |
| D | T6095–T6109 | 15 | Exact comparator v2 |
| E | T6110–T6133 | 24 | Associated graded, Ext, building compatibility and fields |
| F | T6134–T6164 | 31 | Symbolic homogeneous-bundle category and family theorem |
| G | T6165–T6180 | 16 | Tensor split, SST-88, terminal code, gate v23, formalisation and integration |
| H | T6181–T6190 | 10 | Verification, bundle, archive, handoff and final response |
| **Total** | **T6021–T6190** | **170** | |

★ marks critical tasks. Every ★ task receives one terminal verdict and a certificate/evidence reference or exact blocker. No ★ task may end `PARTIALLY_PROVEN`.

## Block A — preflight, source restoration, errata, author decisions and preregistration (T6021–T6035)

**T6021 — Branch and input snapshot.** Fetch the live branch head. Record full HEAD, parents, tree, cleanliness, task pointer, operation count, graph counts/schema, runtime/tool versions and available resources. Treat the prompt-preparation SHA only as a reference.

**T6022 — Bundle and history verification.** Verify `session86.bundle` and the Session87 bundle/history. List refs; resolve all expected commits by full object ID. Check the S86 final object, verify refs/tags, and record missing objects without substitution.

**T6023 — History merge/restoration.** Preserve the live branch history. Reconcile the S86 final history and Session87 predecessor using verified parents. Restore any missing theorem notes, evidence files, gz matrices, `.gitattributes`, file modes and `.gitignore` entries. Remove only packaging artefacts proven extraneous (e.g. `pax_global_header`); do not delete user work.

**T6024 — Packaging root-cause proof.** Inspect prior S85/S86/Session87 source archives and show exactly which files were omitted. Replace the archive builder with `git archive` from the final commit. Implement the tree/archive equivalence verifier under Rule 40.

**T6025 — S86 baseline reproduction.** Re-run only the required focused baseline checks on the verified source tree: focused test, `check_independent86`, and `verify_session86 --bundle`. Report separate fresh results and historical results; do not rerun prohibited scientific enumerations.

**T6026 — Errata E1–E3.** Create `ERRATA_S86_IN_S88.md`: quote the exact `Session86StructGate.ok` logic; document fixed-coordinate flow provenance and the blocked-gate same-output observation; quote the comparator's permissive ideal-dimension, inclusion and chirality/doublet logic. Keep S86 records immutable.

**T6027 — Errata E4, E7 and E8.** Correct X23a/A1 descriptions with AD-2/T4166 provenance; reconcile X_TENSOR labels; document the archive omission and the four-terminal bug. Do not rewrite historical results to make them appear stronger.

**T6028 — Author decision ledger.** Write `AUTHOR_DECISIONS_S88.json`. Carry AD-1..77 with exact status, source/answer and consequence. Mark AD-76/77 `DEFAULT_PENDING` unless the author has answered. Add AD-78..84 as proposals/defaults only.

**T6029 — ★ Freeze PR-B88 and PR-SEM88.** Freeze the scoped base theory variants, candidate universe, formal premise predicates, interpretation domains, consequence maps, and semantic hashes. No L2/L3 evaluation may precede this freeze.

**T6030 — ★ Freeze PR-FLOW88.** Freeze tripotent/edge definitions, general theorem targets, sampled edges and negative controls, selection map requirements, ablation protocol, output schema, representative-independence plan and hashing order.

**T6031 — ★ Freeze PR-CMP88.** Freeze comparator target tables, primitive charge-normalisation protocol, exact verdict definitions, Higgs/Yukawa rule and output hash protocol.

**T6032 — ★ Freeze PR-GR88 and PR-FAM88.** Freeze module category/base field/Ext conventions, edge-fibre stages, homogeneous-bundle category C88, full native weight lattice, direct-sum policy and BWB theorem-modulo policy.

**T6033 — ★ Freeze PR-GATE-23 and terminal truth table.** Freeze v23 graph schema, L1–L4 fields, four terminal conditions, outcome precedence, and blocked/underdetermined handling.

**T6034 — Task ledger and dependency DAG.** Register exactly 170 task IDs T6021–T6190, titles, stars, owners/operations, evidence requirements and an acyclic dependency graph. Validate count and pointer.

**T6035 — Session88 preregistration commit.** Commit this prompt, AD ledger and all PR files without result/implementation code. The preregistration commit must be a strict ancestor of all Session88 result commits.

## Block B — typed semantics, sound L2, L3 models, L4 minimality and X23a/A1 (T6036–T6066)

**T6036 — ★ Typed premise semantics.** Implement the `PremiseSemantics` contract for every atom in each `U_PM88` variant: type, exact predicate, domain, source, consequence map, interpreter and provenance. Atoms not meaningfully typed are L1-only with exact reasons.

**T6037 — ★ Frozen proof kernel and L2 soundness interface.** Implement the proof-object schema/inference kernel. Define how each registered construction is certified sound for all models satisfying its typed inputs. Include negative tests showing that a single successful model run cannot be promoted to L2.

**T6038 — ★ Independence, countermodels and redundancy.** For each premise, construct a countermodel of B plus other premises where its specified consequence fails, or prove `REDUNDANT_OVER[B+others]`. Distinguish no countermodel found from a proof of redundancy.

**T6039 — ★ Registered chain-step proofs.** Implement S1–S11 (including the S6 split) as typed constructions with proof/soundness certificates. Record which premise definitions each consumes and what exact proposition each step concludes.

**T6040 — ★ L2 evaluation on frozen S86 sets.** Re-evaluate the 20 S86 L1-minimal sets as candidate inputs under L2 for both AD-76 variants. Emit per-step proof status; do not label them L2-minimal yet.

**T6041 — ★ L2 antichain search.** Search the full frozen `U_PM88` subsets for all L2-minimal sets in both AD-76 variants, with exhaustive completeness where feasible. If bounded, emit exact search bounds and `UNDERDETERMINED`; never claim global minimality.

**T6042 — ★ L3 common-model construction.** For every P* reported after the L2 search, construct one common model interpreting every premise, field and principle. Include all selected carriers, edge data, N_e section, transport/tensor data and family object where required.

**T6043 — ★ L3 provenance/interpreter audit.** Verify every object in each common model by the frozen interpreter and source construction. Detect and reject unexplained declared data, arbitrary field insertion and post-hoc model edits. Emit a model hash and per-premise truth certificate.

**T6044 — ★ L1/L2/L3/L4 comparison.** Produce a per-P* matrix for both AD-76 variants. Explain every L1→L2 change, every missing common model, and every L4 search limitation by exact premise and chain step.

**T6045 — ★ L4 minimality certificates.** Certify subset minimality relative to `U_PM88` under L2, including every proper subset or a compact verifiable antichain proof. If not exhaustive, mark the universe-level result underdetermined.

**T6046 — ★ X23a/A1 terminal.** Prove the precise AD-2 definition of X23a, the A1 purity predicate on its extended field, and the T4166 `A1 ⇔ X22 + X23b` theorem under exact hypotheses/scope. Assign one semantic label to each.

**T6047 — X23a source provenance.** Quote AD-2 and the S75 provenance node `P7.L4.x23a_provenance75`, with verified source blobs and exact domain interpretation.

**T6048 — A1 redundancy proof.** Reproduce T4166 and provide the L2 proof of A1 from X22+X23b over the X23a domain. Preserve original scope; if the theorem is only I86-scoped, report that.

**T6049 — Corrected PR-CL86 countermodel.** Correct the X23a/A1 mislabelling. State what the countermodel actually falsifies and what it does not. No false equivalence or double-counting.

**T6050 — L1 legacy/Variant-A comparison.** Reuse frozen S86 L1 evidence and compute only the necessary AD-76 reclassification/delta. Report L1 antichains and cardinalities for both variants; do not rerun the old 2^20 graph PMT as a new result.

**T6051 — Selection-role relations.** Determine exact implications/equivalences/non-equivalences among NPU, FSB, MAX_INSTABILITY, P_KN_DEG, D_FOLD, H_UNIQUE and N_DIST. Keep separate atoms unless proven equivalent; provide countermodels for failed implications.

**T6052 — Closure semantics split.** Reclassify relevant S86 residue×term cells into `BUILDS_OBJECT` versus `PROVES_PREDICATE`; preserve finite-scope tags and do not rerun the old closure enumeration.

**T6053 — ★ Base-theory scope audit.** Audit X10, X22 and X23b theorem scopes, especially `I86`. Either preserve `B88[I86]` or provide independent scope-widening proofs. Reject any unproved promotion into B88.

**T6054 — Semantic freeze audit.** Compare PR-SEM88 content hashes to source, registered operation definitions and the implementation. Detect post-hoc semantics changes; any change requires a new preregistration/version and invalidates dependent results.

**T6055 — Independent Python L2/L3 checker.** Independently verify selected construction/proof certificates, common-model interpretations, premise provenance and representative countermodels. Do not merely re-evaluate the typed-graph formula.

**T6056 — Register Block B operations.** Register `premise-sem-88`, `countermodel-88`, `proof-kernel-88`, `l2-entail-88`, `l3-model-88`, `l3-provenance-88`, `l4-minimal-88`, `x23a-a1-88`.

**T6057 — Typed-graph v23 L-layer nodes.** Add distinct L1/L2/L3/L4 nodes and source-scope edges. Ensure graph status does not substitute for proof/model certificates.

**T6058 — Falsification watch for Block B.** Mutation tests: graph gate passed off as L2; single model passed off as entailment; declared data passed off as a model; redundant premise forced into countermodel; X23a counted twice; I86 scope widened silently.

**T6059 — Narrative/evidence audit for Block B.** Check every claim in notes/report against machine-readable certificate IDs, hashes and scopes (Rule 24).

**T6060 — Text-ready premise definitions.** Produce author-readable definitions with exact mathematical notation and scope, without changing frozen semantics or adopting premises.

**T6061 — Literature/theorem dependencies.** Label Whitney forms, Jordan polarisation, model-theoretic consistency, proof soundness and any cited theorem. Distinguish definitions from externally invoked theorems.

**T6062 — Statistics and completeness audit.** Count atoms, models, proof objects, countermodels, redundancies, antichains and search bounds from registries, not hand-entered report totals.

**T6063 — Decision packet for P*.** Present both AD-76 variants, L1–L4, exact blockers, candidate minimal sets and implications for AD-65/70. No premise adoption.

**T6064 — ★ Block B terminal evaluation.** Apply the frozen L2/L3/L4 rules to every P*. Verify that no P* is labelled minimal without an exhaustive L2 certificate.

**T6065 — ★ Adversarial L2/L3 integration tests.** Inject unsound builder, wrong-scope theorem, false field interpretation, inconsistent common model and arbitrary multiplicity; ensure proof/model validators reject them.

**T6066 — Block B summary.** Verdicts first; then full evidence table, both antichains, exact scope and next dependency status.

## Block C — tripotent/A1-edge theorem, EDGE-LEVI and P*-driven flow (T6067–T6094)

**T6067 — ★ Parametrised bi-Cayley chain.** Add `BiCayleyStandardModelChain.of(e1,e2)`. Confirm the fixed-pair parameter reproduces S86 output byte-for-byte before any comparator change.

**T6068 — ★ Tripotent/pure-spinor theorem.** Prove or refute the minimal-tripotent ↔ pure-spinor-line dictionary, with exact Jordan/field conventions and inverse/quotient map.

**T6069 — ★ Colinear pair/A1-edge theorem.** Prove or refute the equivalence between colinearity in the Jordan pair and the frozen A1 incidence condition `dim(Lx∩Ly)=3`. State both directions and hypotheses.

**T6070 — ★ General A1 transitivity theorem.** Prove the structure group acts transitively on the relevant A1-edge orbit, or classify multiple orbits. Establish the correct group, components and orientation data.

**T6071 — Conjugating-element regression.** Compute exact conjugating elements for at least 20 distinct native A1 edges, plus negative controls. These test, but do not replace, T6070.

**T6072 — ★ EDGE-LEVI bracket theorem.** Compare the computed `g''(e1,e2)` with the exact reductive Levi or quotient of the intersection stabiliser. Produce a bracket-preserving map and inverse, not just dimension arithmetic.

**T6073 — Central direction and 28/13/15 audit.** Identify the centre, derived algebra, exact central generator/quotient and any 15-dimensional nilpotent/complement module. Decide whether `28=13+15` and `13→12` hold in the actual algebra.

**T6074 — ★ Representative independence.** Prove general equivariance and orbit-invariance of the parametrised chain's reported outputs. Verify on ≥20 edges and report any representative-sensitive objects.

**T6075 — ★ P*-driven flow implementation.** Build `sm-flow-88` consuming frozen premise objects and common models. Construct the selected tripotent/edge from P* configuration content; no fixed-coordinate production path.

**T6076 — ★ Complete ablation matrix.** For every L2-minimal P* and atom, ablate the atom and report construction/output as undefined, changed, unchanged, or conditionally dependent. Preserve distinction between edge-selection dependence and orbit-invariant output.

**T6077 — ★ Cross-P* output comparison.** Compare all L2-minimal P* sets in both AD-76 variants. Attribute differences to exact premises; identify universal A1-orbit invariants.

**T6078 — ★ Flow provenance and classification.** Every output gets `DRIVEN_BY_PSTAR`, `LOCAL_INVARIANT_OF_A1_ORBIT` or `NOT_DRIVEN`, with a certificate. No flow output may be labelled P*-driven merely because it is downstream of a gate.

**T6079 — Negative controls.** Evaluate Weyl-distance-2 edges, opposite pairs and non-colinear tripotents. Record algebra dimension/type, failure mode or undefined result.

**T6080 — Native central/U(1) direction.** Derive the central direction from the edge-Levi data, identify its primitive character and all remaining normalisation ambiguity. Do not fit to target charges.

**T6081 — Chirality from native edge data.** Compute W versus W-bar as exact modules, including complex/real/quaternionic type and multiplicities.

**T6082 — Sector decomposition.** Compute highest weights and multiplicities of the S+ branching under the proven edge-Levi algebra. Label conditional if EDGE-LEVI is not established.

**T6083 — Selection-role-to-edge maps.** Test NPU, FSB, MAX_INSTABILITY, P_KN_DEG, D_FOLD, H_UNIQUE and N_DIST as separate typed constructions. Prove or refute each route to the selected edge.

**T6084 — Family premise-to-F supply.** Determine exactly how EXT_SEDS3, INT_FLUX variants, MULT_F_3 and X_TENSOR_SECT construct or constrain F. No prefilled F object.

**T6085 — Field premise-to-field supply.** Determine what SEL_B, X_GAUGE and X_TENSOR provide and which outputs consume them. Keep algebraic carrier and Lorentz field separate.

**T6086 — Global coherence.** Test the edge-selection map across complexes/components. Prove component consistency or report obstruction. A local edge choice need not automatically glue globally.

**T6087 — Hashing protocol.** Hash all flow objects/output tables before comparator v2. Record immutable hashes and prove comparator has no write path.

**T6088 — Fixed-coordinate source audit.** Static verifier rejects production builders that call `get()` or reference S86 fixed coordinates/expected output constants. Allow the old chain only after-hash regression.

**T6089 — Register Block C operations.** Register `chain-of-88`, `tripotent-spinor-88`, `colinear-edge-88`, `edge-transitive-88`, `edge-levi-88`, `rep-indep-88`, `sm-flow-88`, `ablation-88`.

**T6090 — Independent Python Block C check.** Independently check incidence, algebra dimensions, structure constants, conjugations, orbit invariants, central quotient and ablation summaries.

**T6091 — Typed-graph update.** Add proof edges from semantics/model to selected edge and chain outputs; label representative invariants and P*-dependent outputs separately.

**T6092 — Falsification watch for Block C.** Mutations: fixed-coordinate dependency; gate-driven output; non-equivariant choice; false A1 dictionary; dimension-only Levi claim; ablation omission.

**T6093 — Narrative/evidence and scope audit.** Ensure every tripotent, edge, Levi, selection and invariance assertion points to proof/certificate and states the right general/finite scope.

**T6094 — Block C summary.** Verdicts first; dictionary, transitivity, EDGE-LEVI, P*-driven outputs, ablation and exact blockers.

## Block D — exact comparator v2 (T6095–T6109)

**T6095 — ★ Lie-type and real-form certificates.** For every ideal of g'', compute simplicity, Cartan matrix/root system, centre and Killing-form signature from flow structure constants.

**T6096 — ★ Primitive charge-lattice normalisation.** Derive the native central character lattice, primitive U(1) generator and rational charges. Keep all residual normalisation ambiguities; do not fit the SM target.

**T6097 — ★ Exact irreducible-component comparison.** Compare highest weights, multiplicities, colour/weak modules and charges against the independent target table.

**T6098 — ★ Exact chirality comparison.** Compare W and W-bar modules, conjugate multiplicities and real/complex/quaternionic type component by component.

**T6099 — ★ Yukawa exact-set comparison.** Under AD-77, require an explicit flow-produced scalar doublet. If absent, `NOT_DERIVED`. Report W-internal trilinears separately; never call them SM Yukawa matches.

**T6100 — ★ Higgs and doublet/triplet comparison.** Require an explicit scalar field object with Lorentz spin and gauge representation. A graded fermionic piece or sector label is not a Higgs field.

**T6101 — Anomaly-polynomial comparison.** Compute exact perturbative and applicable global anomaly checks with stated normalisation and chirality convention.

**T6102 — Family comparator.** Consume Block F output only. No index/sector substitution; compare common F and chirality/sector compatibility.

**T6103 — S86 comparator regression.** Run the old comparator unchanged on frozen S86 outputs. Record historical verdicts and exact differences to v2.

**T6104 — Comparator v2 on S86 and S88.** Run v2 on S86 fixed-chain hashes and S88 P*-driven hashes. Produce separate verdict vectors and all changes.

**T6105 — Extra-coupling catalogue.** Enumerate every extra coupling in S86/S88, classify its representation type, field content and reason it is allowed; do not infer Yukawas without scalar Higgs.

**T6106 — Target table versioning.** Hash target definitions, representation convention, global gauge group/quotients, charge lattice and coupling rules. Prove they are isolated from production builders.

**T6107 — Register comparator operations.** Register `lie-type-88` and `sm-comparator-88`, with exact typed schemas and read-only access.

**T6108 — Independent comparator and isolation audit.** Implement independent Python comparison; verify no write path into flow builders/results and no target leakage into construction.

**T6109 — Block D summary.** Provide one five-valued verdict per comparator category, S86→S88 change table, exact matches/gaps and no aggregate “SM MATCH” unless every declared required component supports it.

## Block E — associated graded, extension class, building compatibility and fields (T6110–T6133)

**T6110 — ★ Graded pieces and edge action.** Compute `gr Lx=N⊕Lx/N` and exact h_xy/Levi actions for all 129 S86 edges where defined.

**T6111 — ★ Irreducibility and highest weights.** Determine irreducibility, inequivalence, multiplicities and highest weights of N and Lx/N.

**T6112 — ★ Colour/weak identification.** Compare graded modules with representations of the proven g''/edge-Levi. Prove or refute identifications; do not infer them from dimensions.

**T6113 — ★ Freeze Ext category and compute class.** State the base field, Lie algebra/module category and morphisms; compute the extension cocycle in `Ext^1_h(Lx/N,N)` or give exact obstruction.

**T6114 — ★ Ext non-splitting and canonicity.** Prove whether the specific class is zero/nonzero, compute Ext dimension if possible, and determine independence from choices. No inference from “no complement” beyond its exact category.

**T6115 — ★ Building compatibility.** Compare extension data along paths/triangles; compute transition/coboundary data and obstruction to global gluing.

**T6116 — ★ Graded fibre families.** Compute N, L/N, duals and exterior powers on the 129 edges with consistent fibre conventions.

**T6117 — ★ Equivariant maps and composition.** Test maps, inverses, composition and compatibility through the S1–S6 stages; projections remain distinct from connections.

**T6118 — ★ Holonomy/curvature terminal.** Only if a genuine connection is defined, calculate holonomy on triangles and curvature. Otherwise state why these quantities are undefined; do not invent them from projections.

**T6119 — ★ X_GAUGE and SEL_B terminals after grading.** Give one exact label each, comparing S86 no-go scopes with the expanded graded search; no automatic gauge conclusion.

**T6120 — Induced filtration on S+.** Compute the filtration and graded pieces of S+ under the edge stabiliser, with representation labels.

**T6121 — Parabolic algebra filtration.** Compute the graded decomposition of so(10)/relevant parabolic algebra; identify Levi and complementary pieces by brackets.

**T6122 — Unipotent-radical module.** Compute action and highest weights of the proposed 15-dimensional component, if it exists.

**T6123 — Kostant H1.** Compute relevant nilpotent cohomology; preserve `MODULO[Kostant]` unless theorem dependencies are proved.

**T6124 — Triangle comparison.** Verify building compatibility and extension-class changes around representative triangles.

**T6125 — Curvature-class audit.** Separate genuine curvature from extension obstruction/holonomy-like data; no naming equivalence without proof.

**T6126 — Graded doublet/triplet statement.** Produce a text-ready graded result only. No splitting or physical Higgs inference.

**T6127 — Scalar-Higgs candidate audit.** Check whether any native graded piece is actually a scalar field carrier with the required representation and transformation law. Otherwise `NOT_DERIVED`.

**T6128 — Refinement behaviour.** Test stability of the graded/extension results under building refinement and compare maps.

**T6129 — Register Block E operations.** Register `gr-edge-88`, `ext-class-88`, `gr-transport-88`, `gauge-terminal-88`, `selb-gr-88`.

**T6130 — Independent Python Block E check.** Verify module matrices, highest weights, cocycle identities/coboundaries, path/triangle comparisons and transport data independently.

**T6131 — Typed-graph update.** Add graded module, extension and field-construction dependencies with proper distinction of object/predicate/connection.

**T6132 — Falsification watch.** Mutations: filtration called splitting; no complement called nonzero Ext without proof; projection called connection; fermionic piece called Higgs.

**T6133 — Block E summary.** Verdicts first; module data, Ext class, building compatibility, transport, SEL_B/X_GAUGE and exact non-claims.

## Block F — symbolic family classification on OG+ (T6134–T6164)

**T6134 — ★ Freeze category C88.** Define all generators, closure operations and morphisms for C_irr, C_ext, C_sum and C_label. Prove the category covers the declared native domain.

**T6135 — Weight-lattice domain.** Define the full native P5-dominant weight lattice, positive roots, fundamental weights, central character and integral constraints. No arbitrary finite box.

**T6136 — ★ Native symbolic BWB machinery.** Implement Weyl-group dot action, regularity, singularity and cohomological degree symbolically. Emit exact symbolic outputs for all domain weights.

**T6137 — BWB theorem dependency.** State exactly which conclusions use Borel–Weil–Bott. Native calculation does not remove the theorem dependency; preserve `MODULO[Borel-Weil-Bott]` unless independently proved/formalised.

**T6138 — ★ S+ multiplicity formula.** Derive the closed form for `m_{S+}(λ)` under the frozen conventions, including zero/singularity cases.

**T6139 — ★ Dot-orbit completeness.** Enumerate and prove completeness of the P5-dominant λ whose cohomology can be S+, using the finite Weyl orbit of `ω5+ρ` where applicable.

**T6140 — ★ Direct-sum anti-manufacture rule.** Prove/implement separate multiplicity accounting for C_sum. Demonstrate that arbitrary repetition of a summand cannot count as native geometric family generation.

**T6141 — ★ Indecomposable extension classification.** Classify the extension generators admitted by C_ext; compute the relevant extension classes or exact unresolved parameters.

**T6142 — ★ Reducible/extension cohomology.** Use composition series, long exact sequences and spectral sequences; compute differentials/cancellations instead of adding composition-factor multiplicities blindly.

**T6143 — ★ Irreducible-bundle classification.** Classify all E in C_irr with cohomology equal to S+ in one degree, with theorem-modulo and native-computation labels.

**T6144 — ★ Full admissible-object classification.** Extend the result to C_ext and C_label, including non-split extensions; state exact domain and any unclassified object class.

**T6145 — ★ Define common family multiplicity F.** Define `F=Hom_Spin(10)(S+,H^q(E))`, its residual structure, naturality and compatibility across all required sectors.

**T6146 — ★ Family dimension and Rule 38.** Determine dim(F) from the classification, without hardcoding 3; test commonality, native origin and chirality compatibility.

**T6147 — ★ [FAM] terminal.** Return `DERIVED_OVER[I88]`, `NO_GO_SCOPED[C88]` with a full symbolic theorem, or `UNDERDETERMINED[exact parameter/domain]`. A bounded search is not a category-wide no-go.

**T6148 — Edge-flag variety.** Analyse the edge-flag variety and its relation to the previously reported 160 Weyl cosets; prove the relevant bundle correspondence.

**T6149 — Twisted-Dirac kernels.** Compute symbolic kernels only where the operator and domain are natively defined; separate index from kernel multiplicity.

**T6150 — Equivariant-index cross-check.** Compare symbolic BWB/cohomology results with equivariant index. Record virtual versus actual multiplicity.

**T6151 — S86 bounded census regression.** Re-evaluate the old 189-tuple census against the symbolic formulas as regression only. Do not treat it as classification evidence.

**T6152 — Four-statement table.** For every candidate show Euler characteristic, virtual index, sector dimension and actual dim(F) as separate columns.

**T6153 — Chirality compatibility.** Verify the family multiplicity space is common to all sectors and preserves the required chirality/module pairing.

**T6154 — Premise semantics comparison.** Reconcile EXT_SEDS3, INT_FLUX variants, MULT_F_3 and X_TENSOR_SECT with the symbolic classification; distinguish premise definitions from derived results.

**T6155 — Register Block F operations.** Register `fam-category-88`, `bwb-symbolic-88`, `splus-mult-88`, `fam-terminal-88`.

**T6156 — Independent Python symbolic check.** Reimplement Weyl actions and evaluate representative symbolic formulas; check Weyl dimensions and character identities.

**T6157 — Formal certificate attempt.** Formalise finite Weyl identities/dot-action identities and any manageable symbolic lemmas. State exact formal coverage; no formal proof inflation.

**T6158 — Typed-graph update.** Register category, cohomology, family object and Rule-38 distinctions.

**T6159 — Falsification watch.** Mutations: index treated as count; sector dimension called family number; arbitrary direct sum used to manufacture dim 3; bounded box called a full no-go; BWB theorem dependency omitted.

**T6160 — Narrative/evidence check.** Cross-check every category/classification statement against proof and output hashes.

**T6161 — Statistics audit.** Generate counts of irreducibles, weight strata, extension classes, spectral-sequence differentials and candidates directly from registries.

**T6162 — Literature/theorem ledger.** Label Bott/BWB, Kostant, Demazure, Atiyah–Bott and other invoked results. Cite exact theorem roles and preserve `MODULO` where used.

**T6163 — Family decision packet.** Present full symbolic classification, common-F test, Rule-38 table, no-go/undertermination scope and implications for AD-68.

**T6164 — Block F summary.** Verdicts first; exact family theorem, proof dependencies and open parameters.

## Block G — tensor split, SST-88, gate v23, formalisation and integration (T6165–T6180)

**T6165 — ★ X_TENSOR^alg terminal.** Determine native algebraic carrier/sector representations using only certified I88/graded/edge-Levi results. One consistent status everywhere.

**T6166 — ★ X_TENSOR^Lorentz terminal.** Determine spacetime/Lorentz structure and physical-field interpretation. Preserve `BLOCKED_WITH_EXACT_REASON` under AD-49 unless a real construction/proof closes it.

**T6167 — ★ Label reconciliation.** Enforce one status per X_TENSOR variant across task records, ledger, JSON, report and SST-88. No algebra/Lorentz label leakage.

**T6168 — ★ SST-88 statement.** Produce the complete four-layer theorem with both AD-76 variants, the L2 antichain, scope, flow, comparator, graded, family and non-claims sections.

**T6169 — ★ SST-88 certificate bundle.** Machine-readable per-P* L1–L4 proofs/models/minimality, flow ablation, representative invariance and comparator data; independent verifier checks every reference/hash.

**T6170 — ★ Terminal evaluator.** Implement the truth table in §0.2 and tests for DERIVED, CONDITIONAL, GRAPH_ONLY and OBSTRUCTED. Include negative tests showing timeout/missing dependency does not trigger OBSTRUCTED.

**T6171 — ★ Gate v23 and STRUCT88 matrix.** One status per cell; separate L1/L2/L3/L4, object construction/predicate proof, algebraic/Lorentz tensor split and physical gates.

**T6172 — R88 ledger.** Three-column comparison against R87: newly proven, reclassified, unresolved. Counts generated from task/typed-graph registries.

**T6173 — S1–S11 derivation chain.** For each step provide premise inputs, proof/model status, theorem scope, output hash and comparator consequence.

**T6174 — Gate v22 regression.** Confirm old gate results remain reproducible and identify only justified schema/status deltas.

**T6175 — D-STRAT dependency check (AD-75).** Determine whether any required SST-88 statement depends on theta-group strata. If no direct dependency is proved, limit compute to at most five tasks and keep the remainder OPEN with effort estimate.

**T6176 — P1/P8/P9 correspondences.** Include only exact proved maps. No narrative analogy or shared labels counted as a correspondence.

**T6177 — Physical-gate firewall and adoption packet.** Confirm 0/54 N-gates unless genuine new results exist; Stream T unchanged; AD-64/65/70 remain NOT YET; no implicit adoption.

**T6178 — Lean/Mathlib and formalisation status.** Attempt toolchain setup if permitted. List each checked theorem/certificate and exact formal coverage; `CI_NOT_RUN` if CI unavailable.

**T6179 — Global narrative/evidence, export and propagation audit.** Re-propagate from source registry, verify all claim references, emit docs/JSON and ensure no report value is hand-entered.

**T6180 — Final structural report and next tasks.** Include terminal, complete open-question list, exact blockers, and proposed task pointer T6191.

## Block H — verification, reproducibility, packaging and delivery (T6181–T6190)

**T6181 — Focused Maven.** Run Session88 critical derivation tests plus `ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest`; report command, environment and full outcome.

**T6182 — Regression Maven.** Run the agreed Session70–88 critical/regression suite and coverage manifest. Report separately from the focused suite; do not substitute a smaller suite without disclosure.

**T6183 — Independent Python.** Run `check_independent88.py`: L2 proof/soundness checks where independently expressible, L3 model interpretation/provenance, Levi/edge checks, symbolic BWB samples and comparator v2.

**T6184 — Verifier and mutation suite.** Run `verify_session88.py --bundle`. Check: preregistration ordering; exactly 170 task titles; no ★ PARTIAL; one status/certificate per cell; Rules 31–40; base-scope preservation; L2 soundness; L3 provenance; L4 completeness flags; no fixed-coordinate production path; complete ablation; comparator isolation; direct-sum family guard; terminal truth table; archive/tree equality; AD compliance. Mutations must include graph→L2 laundering, one-model→entailment laundering, unsound construction, declared-data common model, fixed-coordinate flow, gate-driven output, inclusion-only Yukawa match, Higgs stand-in, arbitrary direct-sum dim 3, omitted BWB dependency, X23a double-counting, I86 scope promotion, and ZIP omission.

**T6185 — Packaging.** Build `algebraphysicsflows_session88_source.zip` from the final commit using `git archive`. Verify paths and blob contents equal the commit tree. Record command and SHA256.

**T6186 — Commit chain.** Create and verify `S88-PREREG → S88-RESULTS → S88-VERIFY → S88-FINAL`, with each commit parentage and refs recorded. No history rewriting or squashed handoff.

**T6187 — Bundle.** Create `session88.bundle` with refs session80–88 and tags; verify it, list refs, and reopen in a fresh clone. If any predecessor ref is unavailable, state exact delivered history rather than claiming full refs.

**T6188 — Handoff.** First line if fully verified:

`HISTORY: session88.bundle VERIFIED (refs session80..88). The author must fast-forward ccdr-derivation-audit to the session88 ref. Do not upload a squashed snapshot; if uploading a ZIP, use algebraphysicsflows_session88_source.zip (git archive, commit-tree equality verified).`

Otherwise state precisely which refs/files/checks were delivered and which failed.

**T6189 — SHA256 and hygiene.** Generate `SHA256SUMS`, verify all deliverables, ensure no temporary files, no unrelated modifications, no missing theorem notes and no stale generated artefacts.

**T6190 — Final response.** Follow §9 exactly; next pointer T6191.

---

# 5. REQUIRED DEPENDENCY ORDER

1. Block A must complete before any Session88 result. All preregistrations and the S88-PREREG commit precede implementation/results.
2. T6036 semantics and T6037 proof kernel precede all L2 work. T6039 sound constructions precede T6040–T6045. T6042/T6043 common models follow frozen semantics and candidate selection.
3. T6041 L2 antichain search must use the frozen universe and both AD-76 variants. T6045 L4 follows the L2 relation, not the old graph gate.
4. T6053 scope audit precedes final B88 theorem statements and all L2 terminal decisions.
5. Block C theorem work T6067–T6074 may run alongside some Block B work after preregistration, but T6075 P*-driven flow requires frozen semantics, candidate P* sets and L3 models. T6076/T6077 follow the flow hashes.
6. Comparator v2 target tables are frozen at T6031. Lie-type calculations may start on S86 output as regression; comparator on S88 outputs follows T6087 immutable hashes.
7. Block E uses T6072 EDGE-LEVI when identifying colour/weak reps. Extension category must be frozen before T6113. Holonomy/curvature follows a genuine connection definition, not merely a projection.
8. Block F is independent until family/sector comparison consumes T6082 data. C88 category and weight lattice must be frozen before symbolic computation. BWB theorem-modulo labels are fixed at preregistration.
9. Block G SST/terminal follows the results of B–F and tensor terminals. The terminal evaluator is frozen in PR-GATE-23 before it is run against results.
10. Block H runs last, after final result commit. Archive is created from S88-FINAL, then bundle/hand-off hashes are checked.

If a prerequisite fails, dependants must receive `BLOCKED_WITH_EXACT_REASON` or `UNDERDETERMINED`. Never fill a missing dependency with a hardcoded value or a narrative assumption.

---

# 6. IMPLEMENTATION REQUIREMENTS

## 6.1 Registered operations

| Area | Required operations |
|---|---|
| Premises/proofs | `premise-sem-88`, `countermodel-88`, `proof-kernel-88`, `l2-entail-88`, `l3-model-88`, `l3-provenance-88`, `l4-minimal-88`, `x23a-a1-88` |
| Flow | `chain-of-88`, `tripotent-spinor-88`, `colinear-edge-88`, `edge-transitive-88`, `edge-levi-88`, `rep-indep-88`, `sm-flow-88`, `ablation-88` |
| Comparator | `lie-type-88`, `sm-comparator-88` |
| Graded | `gr-edge-88`, `ext-class-88`, `gr-transport-88`, `gauge-terminal-88`, `selb-gr-88` |
| Family | `fam-category-88`, `bwb-symbolic-88`, `splus-mult-88`, `fam-terminal-88` |
| Integration | `tensor-alg-88`, `tensor-lorentz-88`, `sst88-certificate-88`, `terminal-rule-88`, `gate-v23`, `struct88-matrix`, `ledger-88`, `formal-export-88`, `export-session88` |

Every operation must be:

- Registered and MathTool-visible.
- Typed, with explicit input/output schemas and exact arithmetic conventions.
- Provenance-aware and deterministic where expected.
- Certificate-producing, with positive and negative tests.
- Reachable from the typed graph.
- Covered by the registry-generated verifier file list.

## 6.2 Certificate requirements

| Area | Required certificate |
|---|---|
| Premise semantics | Type, formal predicate, source/content hash, scope, interpretation function, consequence map and countermodel/redundancy ID |
| L2 | Per (P*, step): inference/proof object or soundness theorem, construction ID, exact premise objects consumed, conclusion and independent checker result |
| L3 | Full common model, interpreted value per premise, provenance DAG and model hash |
| L4 | Frozen universe hash, exhaustive subset/antichain certificate or exact bounded-search declaration |
| Flow | Selected edge/tripotent IDs, P* construction provenance, conjugating elements, equivariance/orbit proof, output tables/hashes and complete ablation matrix |
| Comparator v2 | Cartan matrices, root/weight data, Killing signatures, charge lattice, highest weights/multiplicities, chirality, scalar/Higgs objects, exact coupling sets and verdicts |
| Graded | Module matrices, highest weights, Ext cocycles/coboundaries, category definition, path/triangle comparisons and transport data |
| Family | C88 definition, symbolic weight formulas, dot-orbit completeness, extension/spectral-sequence data, common F proof and dimension result |
| Terminal | Truth-table inputs, chosen branch, exact certificate IDs and machine-readable explanation |
| Packaging | Final commit ID, git-archive command, path/blob equality report, ZIP SHA256 and bundle refs |

## 6.3 Source and evidence discipline

- No hardcoded SM content, expected output, fixed coordinates or desired family count in production builders.
- Comparator target data is versioned and isolated from construction.
- Imported theorem scopes remain explicit.
- Predating texts are quoted with exact blob IDs.
- The verifier generates file lists from the registry.
- The source archive is `git archive` from the final commit.
- Co-Scientist/tool-limited environments must report `CI_NOT_RUN` or the exact missing tool. Never claim a CI run that did not occur.
- Do not create parallel engines/wrappers or manually compile Java outside the Maven architecture.

---

# 7. OUTPUT FILES

Required deliverables (rename consistently; no S87/T5851 filenames remain):

- `SESSION88_REPORT_T6021_PLUS.md`
- `SESSION88_HANDOFF.md`
- `docs/prompts/SESSION88_PROMPT_T6021-T6190.md`
- `docs/audit/AUTHOR_DECISIONS_S88.json`
- `docs/audit/SST88_FOUR_LAYER_STRUCTURAL_SM_THEOREM.md`
- `docs/audit/ERRATA_S86_IN_S88.md`
- `docs/audit/PREMISE_SEMANTICS_S88.md`
- `docs/audit/X23A_A1_RECONCILIATION_S88.md`
- `docs/audit/L2_SOUNDNESS_S88.md`
- `docs/audit/L3_COMMON_MODELS_S88.md`
- `docs/audit/PSTAR_DRIVEN_FLOW_S88.md`
- `docs/audit/EDGE_LEVI_S88.md`
- `docs/audit/COMPARATOR_V2_S88.md`
- `docs/audit/ASSOCIATED_GRADED_S88.md`
- `docs/audit/FAMILY_SYMBOLIC_BWB_S88.md`
- `docs/audit/X_TENSOR_SPLIT_S88.md`
- `docs/audit/FORMAL_CERTIFICATES_S88.md`
- `docs/audit/TASK6021_PLUS_PREREGISTRATION_LEDGER.json`
- `docs/audit/TASK6021_PLUS_SEMANTICS.json`
- `docs/audit/TASK6021_PLUS_L1_L2_L3_L4.json`
- `docs/audit/TASK6021_PLUS_FLOW_ABLATION.json`
- `docs/audit/TASK6021_PLUS_COMPARATOR_V2.json`
- `docs/audit/TASK6021_PLUS_RESIDUES.json`
- `docs/audit/TASK6021_PLUS_TYPED_GRAPH.json`
- `docs/audit/TASK6021_PLUS_STRUCT88_MATRIX.json`
- `docs/audit/TASK6021_PLUS_VERIFICATION_SUMMARY.json`
- `formal/session88/`
- `tools/session88/check_independent88.py`
- `tools/session88/verify_session88.py`
- `tools/session88/reproduce88.sh`
- `session88.bundle`
- `algebraphysicsflows_session88_source.zip` (from `git archive`, commit-tree equality verified)
- `SHA256SUMS`

## 7.1 Required report tables

1. Live input state, verified history, merge and packaging root cause.
2. Session86 historical baseline versus fresh reproduction.
3. AD-65..AD-84 status, answer/default, consequence and compliance.
4. Errata E1–E8.
5. B88-A/B88-B and all imported theorem scopes.
6. U_PM88 universe, semantic types, predicates, dependencies and hashes.
7. Independence countermodels and proven redundancies.
8. L1/L2/L3/L4 per P*, both AD-76 variants; old L1 versus new L2 antichain.
9. L2 soundness: inference kernel, proof objects and registered-construction theorems.
10. L3 common models, interpretation/provenance for every premise and declared-data count.
11. X23a/A1 reconciliation and minimum-cardinality changes.
12. Selection-role implication/equivalence/countermodel table.
13. Tripotent ↔ pure-spinor ↔ A1-edge dictionary.
14. Transitivity theorem and conjugating-element regression.
15. EDGE-LEVI exact algebra isomorphism/quotient and 28/13/15/12 reconciliation.
16. Representative independence, P*-driven edge selection and complete ablation.
17. Flow outputs/hashes and cross-P* comparisons.
18. Comparator v2 verdicts and S86→S88 changes.
19. Primitive charge lattice/normalisation and extra-coupling catalogue.
20. Associated-graded pieces, highest weights, Ext class, building compatibility, transport/holonomy, X_GAUGE and SEL_B.
21. C88 category, symbolic BWB formula, S+ dot orbit and family classification.
22. [FAM] terminal and four-statement Rule-38 table.
23. X_TENSOR^alg and X_TENSOR^Lorentz.
24. SST-88 terminal and complete truth-table evidence.
25. R88 ledger, gate v23 and STRUCT88 matrix.
26. D-STRAT dependency status and resource cap.
27. Formalisation status and exact theorem-modulo labels.
28. All 170 task verdicts.
29. Verification telemetry, commit chain, bundle, archive equality and hygiene.
30. Exact limitations and next tasks from T6191.

## 7.2 Handoff first line

If verified, the first line must be exactly:

`HISTORY: session88.bundle VERIFIED (refs session80..88). The author must fast-forward ccdr-derivation-audit to the session88 ref. Do not upload a squashed snapshot; if uploading a ZIP, use algebraphysicsflows_session88_source.zip (git archive, commit-tree equality verified).`

Otherwise replace it with a truthful statement of the exact refs/files/checks that were delivered; never claim verification that did not occur.

---

# 8. TERMINAL ACCEPTANCE CRITERIA

Session88 is complete only if all of the following are satisfied or are explicitly recorded as exact blockers with truthful terminal selection:

1. Exactly 170 tasks T6021–T6190, one verdict each; no ★ task is `PARTIALLY_PROVEN`.
2. Live branch/history snapshot is recorded; predecessor bundles/objects are verified; no missing history is fabricated.
3. Preregistration is a strict ancestor of all results. PR-SEM88 precedes L2/L3; PR-FLOW88 precedes flow; flow hashes precede comparator v2.
4. Base theory preserves all imported source scopes, especially I86 restrictions.
5. Every premise has typed semantics or is explicitly L1-only/blocked. Every atom has a checked countermodel or a proven redundancy/exact reason.
6. L2 is supported by proof objects or universal soundness theorems. A one-model construction never counts as entailment.
7. L3 has a common model for every reported P* interpreting every premise with provenance. No unexplained declared-data atoms are relabelled as native construction.
8. L4 is exhaustive relative to frozen U_PM88, or explicitly underdetermined. The S86 graph antichain is retained only as L1.
9. X23a/A1 labels and T4166 dependency are exact; no double-counting; both AD-76 variants reported.
10. The tripotent/pure-spinor/A1-edge map, transitivity and EDGE-LEVI are proved or refuted at the claimed scope. Dimension agreement alone is insufficient.
11. The P*-driven flow constructs its edge from P* content; fixed coordinates are absent from production. Representative independence and complete ablation are certified.
12. Orbit-invariant outputs are labelled as such, not falsely described as P*-dependent.
13. Comparator v2 uses exact representation/charge/chirality/scalar/coupling comparisons and five-valued verdicts; missing Higgs produces Yukawa `NOT_DERIVED`.
14. Associated graded is computed in a frozen module category; Ext and transport claims are proved at the scope stated. No filtration→connection/Higgs laundering.
15. Family terminal comes from symbolic classification over C88, with arbitrary direct-sum multiplicity excluded as family-generation evidence. BWB theorem dependency remains explicit.
16. X_TENSOR^alg and X_TENSOR^Lorentz have one consistent status everywhere.
17. SST-88 carries exactly one of four terminals; terminal code exercises all branches and distinguishes obstruction from resource limitation.
18. STRUCT88 has one status per cell and is independently re-propagated.
19. D-STRAT receives at most five compute tasks unless a direct dependency is demonstrated.
20. Verification runs are separately reported: focused Maven, regression Maven, Python, verifier/mutations, Lean/formal checks, and CI if genuinely run.
21. `session88.bundle` and `algebraphysicsflows_session88_source.zip` are verified; ZIP contents equal the final commit tree; SHA256 sums pass.
22. AD-65..AD-84 compliance is tabulated; no default is represented as an author-confirmed answer.
23. Handoff is truthful; next task pointer is **T6191**.

A session can be complete as a rigorous negative/conditional research result. Do not force a positive terminal to satisfy the task count.

---

# 9. FINAL RESPONSE FORMAT

The final response must begin with the exact SST-88 terminal label and the scope of the theorem. Then report, in this order:

1. Terminal and truth-table evaluation; every P* with L1/L2/L3/L4 in both AD-76 variants.
2. Base-theory scope and premise semantics; X23a/A1 result.
3. L2 soundness model and proof objects; L3 common models/provenance; L4 search completeness.
4. P*-driven flow: dictionary, transitivity, EDGE-LEVI, representative independence, ablation and cross-P* differences.
5. Comparator v2 verdicts, charge normalisation, Yukawa/Higgs status and S86→S88 changes.
6. Associated graded: modules, Ext class, building compatibility, transport/holonomy, X_GAUGE and SEL_B.
7. [FAM] symbolic theorem, C88 scope, common F result and Rule-38 table.
8. X_TENSOR^alg and X_TENSOR^Lorentz.
9. D-STRAT status (subordinate), P1/P8/P9 proved correspondences and physical-gate firewall.
10. Formalisation status, theorem-modulo dependencies and non-claims.
11. Errata and AD compliance, including pending defaults and AD-78 onward.
12. Verification numbers, CI status, commit chain, bundle, ZIP/tree equality and SHA256.
13. All remaining blockers and next pointer **T6191**.

Do not report only task counts or test counts as scientific progress. Separate proved algebraic results, computer-assisted finite certificates, theorem-modulo results, conditional assumptions, numerical checks, blocked items and open questions.

**END OF SESSION 88 PROMPT — T6021–T6190 (EXACTLY 170 TASKS). NEXT POINTER T6191.**
