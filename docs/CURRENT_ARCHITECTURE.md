# Current architecture audit

Audit baseline: `ef1a9a548aea4ea75fc98d6798952f373de48da9` (2026-09-21).
This document records the repository **before** the universal mathematics extension.
Every tracked package, operation interface, example, resource and test was inspected.
The uncommitted `testjson` experiment in the original checkout is outside this branch.

## Existing model

`Algebra<T>` is a named carrier representation (a raw Java Class), a list of
membership predicates, and registries of operations. It does not enumerate the
carrier, so it already accommodates infinite domains with decidable membership.
Its name/class pair does not encode dimension, modulus, smoothness, measure or
other mathematical structure. `buildAlgebraItem` returns null when a rule fails;
without rules it does not enforce the carrier class or reject null.

`AlgebraItem<T>` stores an algebra and a value. `AlgebraItemDecorator<T>` delays
same-carrier binary evaluation until `perform()`. Other item operations evaluate
their preceding computation and invoke a registered operation.
`AbstractAlgebra<T>` implements this dispatch.
`MathTool` is a name-indexed registry of algebras, not a theorem prover.
`IValidationRule` has a Boolean test and description; it cannot report unknown
membership, assumptions or proof evidence.

## Exact interface/signature inventory

Here A, B and C denote mathematical domains, not necessarily different Java classes.
The method-level type variables in several legacy interfaces are caller-selected
and consequently rely on unchecked casts and honest implementations.

| Existing interface | Mathematical shape | Actual runtime result / caveat |
| --- | --- | --- |
| IOneOperandOperation<A> | A → A | Raw A; declared only, no Algebra registry or flow dispatch |
| ITransferOperation<A> | A → B | IAlgebraItem<B>; also usable when B = A |
| IOperation<A> | A × A → A | Raw A; deferred item decorator |
| ICustomResultOperation<A> | A × A → B | IAlgebraItem<B> |
| IUnsafeOperation<A> | A × B → C | IAlgebraItem<C>; includes C = B and C = A |
| ICustomMemberOperation<A> | A × B → A | IAlgebraItem<A>; may transform A |
| ILeftProjectionOperation<A,B> | A × B → A | Raw A; supplied implementation returns first unchanged |
| IFlatOperation<A> | A × A → List(A) | List<IAlgebraItem<A>> |
| ICustomResultFlatOperation<A> | A × A → List(B) | List<IAlgebraItem<B>> |
| IUnsafeFlatOperation<A> | A × B → List(C) | List<IAlgebraItem<C>> |
| ICustomMemberFlatOperation<A> | A × B → List(A) | List<IAlgebraItem<A>> |
| ILeftProjectionFlatOperation<A,B> | A × B → List(A) | Supplied implementation emits one item |
| ITransferFlatOperation<A> | **declared A → B, not A → List(B)** | Returns a single IAlgebraItem; AbstractAlgebra casts it to List |

A × B → B requires no new mathematical operation family: specialize the result
domain of an unsafe operation to B. A × B → A is not in general a projection:
scalar-dependent transformation of a vector can change its value. The existing
left-projection classes implement only the special identity-on-first operation.
All working legacy flat results are finite eager ordered lists with duplicates;
they do not imply sets, distributions or complete solution families.

## Flow and execution

`AlgebraFlow` builds a shared mutable list of `IFlowInvoke` closures and executes
it on collection. Cross-domain methods return another facade with a different
current algebra. Closures capture their originating facade's mutable currentFlow.
Chains crossing more than one facade can therefore read stale/null state.
InputFormat, IPart, IWriter and collection methods all use finite Lists.
There is no native infinite streaming executor or inspectable typed dependency graph.

## Findings affecting faithful mathematics

* Custom-member and unsafe registration have reversed containsKey branches: a
  first registration dereferences a missing list. Existing name overloads also
  cannot be trusted until corrected and tested.
* Unsafe flow dispatch consults the custom-member registry.
* Flat transfer flow checks the scalar transfer registry, and its result signature
  is inconsistent as described above.
* Item dispatch selects the first custom/unsafe overload without checking B's
  class, although some flow methods inspect the class.
* Cross-domain compatibility is based on names and raw classes, not mathematical
  definitions. Integer residues with different moduli would share a Java class.
* Invalid membership, undefined operations, numerical failure and programmer
  errors have no distinct result protocol. Custom exceptions extend NPE.
* Laws, provenance, computational accuracy, review and proof status are absent.
* generateDescription omits operation registries; its JSON builder does not escape
  names/descriptions. No sound categorical interpretation follows from this alone.

These are baseline observations, not claims that every legacy path is verified.

## Other packages inspected

| Package | Role and limitations |
| --- | --- |
| example | Integer sum/subtraction/comparison, Boolean conjunction, eager list input |
| cluster / factory | Host-supplied queue, partitions, properties and launchers; Runner has null configuration placeholders; counter increments are not atomic; no tested distributed deployment |
| filesystems | Host filesystem/path/pointer/format interfaces, eager parsing and ad-hoc partition serialization |
| dbinput | JDBC split/read scaffolding; zero-based parameter/column indexes and unclosed resources require separate remediation |
| webinput | Marker splitter interface |
| utils | Property and input-queue contracts |
| algebraflow.IPhysicsFlow / PhysicsItem | Unimplemented API / empty placeholder, not a physics model |
| exceptions | Historical NPE subclasses |
| resources | Log4j file-appender configuration |
| tests | Five left-projection integration tests; baseline Maven test succeeds |

Java source/target is 8. The baseline Log4j API 2.17.1/core 2.25.4 pairing emits
a fallback logger diagnostic. This project must not equate successful compilation
with correctness of untested mathematical or cluster behavior.

## Extension boundary

The recurring gaps are domain identity/constraints, typed composition,
partial-result semantics, provenance/laws, and lazy mathematical members.
An additive `mathematics` layer can attach these to existing Algebra carriers and
adapt operations to the legacy interfaces without deleting or changing those APIs.
Dependent domains, quotient witnesses and infinitary evaluation need explicit RFCs;
they are not solved by labeling an arbitrary Java object with a mathematical name.

## Changes since the audit

This baseline is retained for comparison. Current code fixes registration/overload dispatch, shared flow state and flat transfers; adds native scalar/flat unary support; and changes ILeftProjectionOperation to A x B -> IAlgebraItem<B> as requested. Concrete builders in algebra/concrete register implementations from operations directly in MathTool. The optional mathematics.core prototype is not their executor. See [the current operation model](MATHEMATICAL_OPERATION_MODEL.md) and [implementation status](IMPLEMENTATION_STATUS.md) for current contracts and limits.

### Session 68 CURRENT: adoption-aware graph and Session 68 operations

- `mathematics.topology.Session68TypedGraph` reads `groupimp/src/main/resources/mathematics/session68-typed-graph.tsv` (Session 67 columns plus `adoption`; 14 EXT nodes X1a..X9, H1, H2, Y1). Propagation: EXT enabled -> CONDITIONAL{X:STATE}, otherwise OPEN; status order DERIVED < CONDITIONAL < NUMERICAL < FAIL. Operations `typed-graph-68` [query 0..4, mode 0 author / 1 all / 2 none] and `extension-register-68` [mode].
- `mathematics.topology.Session68Derivation`: `whitney-forms-68`, `refinement-68`, `trajectory-68`, `scenario-matrix-68`. `mathematics.topology.Session68Part2Derivation`: `higgs-selection-68`, `family-commutant-68`, `local-gauge-68`, `vacuum-68`, `z2-structural-68` (sparse rational matrix helper for the Kuhn T^4 assemblies).
- Registered in `CCDRFinitePathSession68Operations`, typed flows in `DAOModuleFlow`, exercised by `Session68CriticalDerivationTest` (which writes `docs/audit/evidence/session68/session68_runs.json`). Independent checks: `tools/session68/verify_session68.py`; generators in `tools/session68/`.

### Session67 Part 1 CURRENT: typed derivation graph API

- `mathematics.topology.Session67TypedGraph` reads `groupimp/src/main/resources/mathematics/session67-typed-graph.tsv` (id, path, layer, regime, kind, own claim, evidence grade, all_of, any_of, continuum_required, level, source, operation, scope) and computes statuses by fixpoint propagation (AND over all_of, OR over complete any_of alternatives, CONTINUUM regime required for continuum_required, CONDITIONAL_ON unions, NUMERICAL propagation). `validate()` rejects cycles, missing evidence, cross-path edges without a MAP node.
- Registered operations `CCDRFinitePath.typed-graph-67` (query 0 counts, 1 nodes, 2 scenario mask, 3 rule probes, 4 cuts/repair) and `CCDRFinitePath.extension-register-67` (single-extension changes, pairwise synergy, minimal scenarios); typed flows `DAOModuleFlow.typedGraph67`, `DAOModuleFlow.extensionRegister67`. Scenario masks are explicit inputs; statuses never depend on them; author_approved is always false.
- Export `docs/audit/TASK2121_PLUS_TYPED_GRAPH.json` (schema `TASK2121_PLUS_TYPED_GRAPH.schema.json`) by `tools/session67/typed_graph.py`; `tools/coverage.py --check` runs `tools/session67/check_typed_graph.py` (schema, export freshness, pax_global_header guard).
- Measure / product operations: `m1-threshold-67`, `measure-comparison-67`, `m1-all-layer-67`, `reflection-transfer-67`, `product-triple-67`, `species-polarisation-67` (Session67Derivation).

### Session67 Part 2 CURRENT: Part 2 operations

- `mathematics.topology.Session67Part2Derivation` (registered in `CCDRFinitePathSession67Operations`, typed flows in `DAOModuleFlow`): `cdt-action-map-67` [kappa0, Delta, kappa4, alpha], `cdt-branch-67` [y, z, u, m <= 4, T <= 8, measure], `majorana-product-67` [face, alpha, w], `family-flux-67` [face, alpha, a, b, q], `lattice-twisted-index-67` [L, k], `radion-classify-67` [n, Lambda, B, C, F, p], `extension-independence-67` [mode]. All inputs explicit; extension flags are scenario inputs of the typed-graph queries only.
- The typed-graph export carries `extension_independence` (relations with witnesses; unknown pairs listed, not counted).

### Session67 Part 3 (historical): Part 3 operations

- `mathematics.topology.Session67Part3Derivation` (registered in `CCDRFinitePathSession67Operations`, typed flows in `DAOModuleFlow`): `higgs-product-67` [face, alpha], `fem-refinement-67` [geom, size], `cst-order-67` [mode, N, d, S], `cfs-spin2-67` [mode, N], `two-tier-module-67` [r]. All inputs explicit; NUMERICAL rows are marked in the Javadoc.
