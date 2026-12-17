# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW

# SESSION 80 — 170-TASK STRUCTURAL (ALGEBRAIC) STANDARD-MODEL CLASSIFICATION ON P1, P7, P8, P9

**Allocation:** T4661–T4830, exactly 170 tasks.  
**Mode:** structural/algebraic, decisive classification, implementation-first.  
**Primary goal:** close the S74–S80 strategy by classifying the selection problem over an explicitly declared and mathematically honest stratification, separating universal fermionic representation schema from family multiplicity, and producing the strongest justified terminal results for P7, P8, P9 and P1.  
**Do not optimise for a positive result. Optimise for a correct, independently auditable theorem or scoped no-go.**

---

## 0. REPOSITORY, INPUT AND PROVENANCE

**Repository:** https://github.com/rakovpublic/algebraphysicsflows  
**Branch:** `ccdr-derivation-audit`  
**Public HEAD observed at prompt preparation (17 Dec 2026):** `f34352b94e32866890e57d7ec3b4e760120d3632` (`f34352b9`).  
**Observed parent:** `a9c0ceb5d54e89d059eb49555f7b260c62f89e5e`.  
**Latest public Session 79 files:**

- `SESSION79_REPORT_T4491_PLUS.md`
- `SESSION79_HANDOFF.md`
- `docs/audit/STRUCTURAL_SM_DECISIVE_S79.md`
- `docs/audit/evidence/session79/preregistration/PR-TS-1.md`
- `docs/audit/TASK4491_PLUS_PREMISE_CLASSES.json`
- `docs/prompts/SESSION79_PROMPT_T4491-T4660.md`

**Session 79 exact provenance anchors (re-fetch and verify; do not trust this prompt as a substitute for Git inspection):**

- `PR-TS-1.md` blob SHA observed on the public branch: `fd145ecfaf89f7f27356ecfc7bf14aa2e6ef0181`.
- `TASK4491_PLUS_PREMISE_CLASSES.json` blob SHA observed on the public branch: `5b83f4ba6b59f3cfdc6a77ba1a519dc569c59422`.
- The branch contains the Session 79 report/handoff, but Session 80 prompt/report/handoff files were not present at prompt preparation.
- The published branch is a one-parent snapshot of the Session 79 tree. The Session 79 handoff describes a multi-parent/bundle history; a claimed Session 79 bundle tip `bb9e8c57e4c7f2dd808f776bd8ab90a2502dff0e` was not resolvable through the public commit API when checked. Do not infer missing ancestry, bundle availability, or exact bundle content from report text. Verify any locally supplied bundle independently.
- The published tree includes `pax_global_header`; `.gitattributes` was not present in the inspected tree. The earlier claim of 61 executable-mode differences was not verified against the unavailable bundle. Recompute every mode difference from the actual local inputs; do not copy the number as fact.

**Session 79 allocation:** T4491–T4660.  
**Session 80 allocation:** T4661–T4830.  
**Task pointer at start:** T4661.  
**Paths in scope:** P1, P7, P8, P9. P2–P6 remain frozen and must not be modified except to repair a demonstrated shared regression.

### 0.1 Session 79 baseline — carry forward, do not silently rewrite

Session 79 report states:

- `SM NOT_DERIVED`; `D-AX`, `D-AX-1F`, `D1`, `D1-1F` not reached; `0/54` physical N-gates.
- P7 STRUCT79: author route BLOCKED; all-extensions route CONDITIONAL; NTS UNDERDETERMINED; NTS + A3 route BLOCKED for S6 pending X16.
- A3 remains TARGET_SHAPED and is not implied by A1 + N-DIST. A full-W pure projective-plane countermodel exists. X16 is TARGET_SHAPED and fixes the three-family multiplicity; the native carrier audit gave `ν = 1` in the declared Session 79 carrier class.
- A conditional one-family structural theorem exists under `{A1, A3, X23a, X10, SEL-B, X-GAUGE, X-TENSOR}`. It is not a physical SM derivation or a native derivation.
- Conditional one-family package recorded by S79: `G'' = (SU(3) × SU(2) × U(1))/Z6`, one chiral anomaly-free family, doublet plus triplet normal carrier, eight plus nine Yukawa invariants (Lorentz-invariant symmetric parts four plus five), breaking to `su(3) + u(1)` with `Q` derived, non-Abelian `G''` curvature, and one permitted Majorana channel.
- Session 79 verification reported clean offline compile PASS (22.2 s), focused Maven PASS 64/64 (352.3 s), independent Python 33/33. `verify_session79.py` initially reported 18/19 due to a 10 MB archive-size bound against a required ~43 MB archive; the bound was removed in an S79-VERIFY correction but the verifier was not rerun. Full suites were `NOT_RUN_RESOURCE_LIMIT`; CI was `CI_NOT_RUN`.

Treat these as reported baseline results pending direct local verification. Preserve the distinction between a reported result, a verified result in the current checkout, and a result rerun in Session 80.

### 0.2 Critical PR-TS-1 correction — binding

The committed Session 79 `PR-TS-1.md` **does contain G1–G6**. Do not repeat the erroneous assertion that those criteria are absent. The file explicitly defines:

- **G1:** uniform formulation for every compact `(G,V)`;
- **G2:** no SM datum;
- **G3:** formulated before the comparator is read;
- **G4:** counterfactual portability panel, applying the same schema to `(SU(5), C^5)`, `(SO(10), R^10)`, `(E6, 27)`, `(Spin(8), 8_s)`, `(SU(3), C^3)` and obtaining each group's own data rather than SM data;
- **G5:** uniform choice rules, with no stabiliser-type-dependent clause;
- **G6:** primacy — the premise was not introduced after, and because of, a failed derivation of the target.

PR-TS-1 says TARGET_SHAPED is the default; a premise is GENERIC only if all G1–G6 pass. It also defines AUTHOR_DEFINITION and CONVENTION tests and anti-laundering rules R1–R5. T4665–T4667 must reconcile the exact committed blob/hash and class JSON; they must not overwrite the preregistration or invent new criteria. Any correction is a new, separately identified erratum or preregistration artifact with explicit provenance.

---

# 1. MISSION, PRIORITY AND SUCCESS CRITERIA

## 1.1 Priority order

1. **D-STRAT:** construct the strongest complete, parameterised structural/orbit-type stratification of the admissible P7 selection configurations and determine which strata carry the complete comparator-defined SM structural package.
2. **Selection irreducibility:** prove whether selecting the SM package requires an explicitly target-shaped stratum-selection premise (such as A3), relative to the declared native-source inventory and preregistered selection panel.
3. **D-AX-1F:** determine whether one-family structure follows from native CCDR data plus a minimal admissible premise set, without concealing A3 or X-TENSOR.
4. **D-AX:** determine whether three-family multiplicity is natively or generically fixed. Do not infer it from the existence of representation multiplicities.
5. **P7 terminal classification:** every operative P7 structural component must receive a terminal, evidence-backed classification. No artificial OPEN status, and no forced positive theorem.
6. **P1/P8/P9 terminal comparison:** update only the rows justified by native data and completed flows; retain independent branch distinctions.
7. **Verification and reproducible delivery:** produce source, tests, machine-readable evidence, reports, handoff and a clean archive/patch.

## 1.2 Required mathematical outcome vocabulary

Task verdicts must use the project vocabulary exactly:

- `PROVEN_AND_IMPLEMENTED`
- `PROVEN_COMPUTER_ASSISTED`
- `PARTIALLY_PROVEN`
- `CONDITIONAL`
- `NUMERICAL`
- `FALSIFIED`
- `NO_GO`
- `BLOCKED_WITH_EXACT_REASON`
- `OPEN`

For `NO_GO`, explicitly label scope as `UNDERDETERMINED` or `NO_GO_SCOPED` and state the quantified class. Do not use a bare NO_GO.

STRUCT component statuses must use the established typed vocabulary:

- `NATIVE`
- `ORBIT_INVARIANT`
- `CONDITIONAL_ON[...]`
- `NO_GO`
- `OPEN`
- `BLOCKED_WITH_EXACT_REASON` only where the exact missing indispensable object prevents a truthful classification.

`NATIVE` means constructed from native CCDR objects/operations without adding the premise that the claim is supposed to establish. A construction that requires X-GAUGE remains conditional on X-GAUGE. A result verified only for a bounded grammar remains scoped to that grammar.

## 1.3 Structural mode does not promote physics gates

This session is algebraic/structural. No STRUCT result may be used to promote, count as passed, or imply any of the 54 physical N-gates. Keep `0/54` unless a separate, explicitly authorised physical test is actually executed and its required evidence is present. Do not create gate passes from representation matches, anomaly traces alone, or task counts.

## 1.4 Architecture and implementation rules

Follow the existing architecture:

`Algebra → concrete builder / registered operations → MathTool → typed flow`.

- Extend the existing `CCDRFinitePathAlgebra`, concrete builders, `CCDRFinitePathSession*Operations`, operation/extension registers, typed graph, scenario matrix and verifier framework.
- Do not create a parallel engine, wrapper-only engine, duplicate registry, shadow graph, or docs-only substitute.
- Do not hardcode Standard Model matrices, charges, group factors, dimensions, or expected answers into production operations. Use exact symbolic/rational constructions and derive outputs through registered mathematical operations.
- Every new operation must have a concrete builder route, typed input/output, mathematical contract, provenance, tests, and verifier registration.
- Use Maven and the repository's established build/test path. Do not manually compile selected Java files as a substitute for the module build.
- Keep exact arithmetic exact. Label numerical computations and finite computer-assisted searches as such.
- No fake CI: if Co-Scientist cannot launch CI, report `CI_NOT_RUN`; if a resource limit prevents a suite, report `NOT_RUN_RESOURCE_LIMIT` with the exact omitted command/scope.

---

# 2. AUTHOR DECISIONS FOR SESSION 80 (AD-23 THROUGH AD-27)

These are the controlling Session 80 author decisions. They authorise work/classification, not automatic adoption of premises.

| AD | Decision | Binding interpretation |
|---|---|---|
| AD-23 | YES | Produce a D-STRAT structural report. Interpret finite classification as finite structural/orbit-type schemas **only where proved**; allow explicit discrete link-size parameters and continuous moduli. Do not claim a finite list over unbounded links/moduli without proof. |
| AD-24 | YES | Split universal `X-TENSOR(F)` from the family-multiplicity claim `MULT-F(m)`. A common F on the whole W-block is a uniform replication schema, not the most general sector-wise multiplicity structure. |
| AD-25 | NOT YET | A1, X-TENSOR schema/instantiation, X25 and related premises remain provisional unless separately ratified by the author after seeing the evidence. No automatic adoption. |
| AD-26 | YES | Preserve the CCDR hard core. Investigate history independence. Treat H-RANK1 as a candidate/correspondence until its exact hypotheses and proof close. Correct the commuting-projector formula; do not multiply orthogonal rank-one projectors to obtain the fold projector. |
| AD-27 | YES, bounded | Preregister and evaluate SP-1…SP-9 under PR-TS-1 before inspecting target-selection results. This is approval of the panel and procedure, **not** approval that the principles are GENERIC. Each class must pass G1–G6 and anti-laundering independently. |

AD-22 anti-laundering remains binding. No task result changes adoption state. Do not infer AD-25 adoption from an author-facing packet or from a successful calculation.

---

# 3. MATHEMATICAL DEFINITIONS AND SCOPE CONTROLS

## 3.1 Native P7 data and prior results

Use the actual Session 79 definitions and builders for `W`, `A0`, `k`, the pure cone, `q`, its polarisation `B`, frame choices, `g''`, normal carrier `N_e`, link/complex data and all registered operations. Re-derive each symbol's type and domain from source code and mathematical documentation before use. Do not reconstruct a symbol from its name.

Known Session 79 facts to test/regress, not blindly assume:

- `W` is the declared 16-dimensional complex bi-Cayley Peirce-1/2 triple carrier with covector-valued quadratic data `q` and polarisation `B`.
- The full-W pure projective-plane countermodel disproves `A1 + N-DIST ⇒ A3`.
- With A3, line constancy holds in the declared full-W class; changes between lines require equal-label edges under the proved conditions.
- Without A3, plane / P3 / P4 star configurations can occur.
- N-DIST is not refinement-invariant; the A3 route is the candidate refinement-stable route.
- The complete non-maximal stabiliser-orbit classification was not closed in S79.

## 3.2 Critical correction: finite stratification versus moduli

Do **not** equate “finite algebraic type vocabulary” with “a finite number of all configurations.” Link size was not bounded in the S80 objective, and continuous moduli may exist.

D-STRAT must therefore choose and justify one of these mathematically valid endpoints:

1. A genuinely finite classification, only if a proof establishes finite cardinality of the relevant strata and moduli quotient;
2. A **finite structural/orbit-type schema** parameterised by explicit discrete link invariants (including unbounded size where allowed) and explicit continuous algebraic moduli;
3. A scoped classification for a declared bounded link class, with a separate exact theorem/no-go for the unbounded remainder.

Never call outcome 2 a finite list of configurations. Give the parameter spaces, equivalence relation, quotient, invariant coordinates, parameter constraints, and completeness proof. If a parameter family is countably infinite or continuous, say so plainly.

Residual stabilisers can jump on special algebraic loci. Each broad stratum must be refined by stabiliser conjugacy type / orbit type and its jump loci. One representative per broad stratum is not evidence of uniform stabiliser or uniform package.

## 3.3 Target uniqueness means uniqueness of the complete package

Define a fixed comparator schema for the complete SM structural package, including the exact S1–S11 properties that are operative in this repository. Then define:

`Σ_SM = { parameterised strata whose combined, comparator-defined structural package matches the registered SM package }`.

The uniqueness question is whether `Σ_SM` contains exactly one structural/orbit-type stratum (or one explicitly defined equivalence class of strata) within the declared classification scope.

Do **not** require every individual SM-like property to fail on every non-line stratum. Individual properties such as anomaly freedom, portions of a gauge schema, or invariant-theoretic facts may persist on multiple strata. Record per-component truth on every stratum. Uniqueness concerns the **joint package**, not each separate feature.

## 3.4 Family schema and multiplicity decomposition

Let the relevant gauge/Lorentz representation decompose into inequivalent sectors. The general sector-wise form is schematically:

`R = ⊕_λ (S_L ⊗ W_λ ⊗ F_λ)`.

A common-family schema:

`R_uniform(F) = S_L ⊗ W ⊗ F`

is a **special uniform replication** of the complete W-block, requiring the relevant sector multiplicities to be identified/aligned. Do not silently identify the two expressions.

If the six W sectors are pairwise inequivalent irreducible representations of `Spin × G''`, each occurring once before family replication, then the commutant on the replicated representation is:

`Comm(Spin × G'') ≅ ⊕_λ End(F_λ)`.

If all six multiplicity spaces are isomorphic to a common F, the full commutant is generically a product of six copies of `End(F)` (unitary group `U(F)^6` after choosing Hermitian structures), not merely one `End(F)` / `U(F)`. The diagonal `U(F)` acting identically on all six sectors is a distinguished subgroup. State and prove any extra intertwining or alignment that reduces the product commutant to the diagonal subgroup.

The precise commutant must be recomputed if the actual representation contains repeated equivalent irreducibles, additional intertwiner spaces, reality conditions, or antiunitary structures. Do not apply Schur's lemma without establishing the decomposition and field.

## 3.5 Projector identity — binding correction

For orthonormal fold directions `u_i` and rank-one orthogonal projectors `P_i = u_i u_i†`:

- projector onto the fold span: `P_fold = Σ_i P_i`;
- projector onto the orthogonal residual: `P_res = Π_i (I - P_i) = I - Σ_i P_i`;
- product `P_1 P_2 … P_r = 0` for mutually orthogonal directions when `r > 1`.

The sum formula assumes mutually orthogonal projectors. For nonorthogonal directions, derive the projector onto the span using the Gram matrix / Moore–Penrose inverse or an exact orthogonalisation; do not reuse the sum formula without its hypotheses. The residual product identity requires commuting projectors. Prove those assumptions in code and mathematics.

## 3.6 Family multiplicity vocabulary

- `X-TENSOR(F)`: universal schema for a fermionic carrier with explicit finite-dimensional multiplicity space(s), with the uniform full-W case named separately.
- `MULT-F(m)`: claim that the relevant multiplicity has dimension m.
- `MULT-F(3)`: the target three-family instantiation.
- `X16`: Session 79 label for the three-family input. Test whether it is exactly equivalent to `MULT-F(3)` under the **uniform full-W** schema; if not, write the precise equivalence conditions and retain separate nodes.

Existence of a nonzero multiplicity space, its dimension, alignment across sectors, and interpretation as observed families are four distinct claims.

## 3.7 Selection irreducibility theorem scope

Any theorem that says a target package requires a target-shaped selection premise must be stated **relative to**:

- the exact declared native-source inventory `PR-NATSRC-1` (created/updated in this session);
- the exact preregistered selection panel `PR-SELP-1`;
- the Session 79 premise-class criteria `PR-TS-1` and anti-laundering rules;
- the exact parameterised configuration/stratification class classified by D-STRAT.

Do not state “all conceivable generic mathematical principles” or universal impossibility beyond this declared universe. Name the irreducible premise and provide countermodels to every claimed implication.

---

# 4. PREREGISTERED SELECTION PANEL SP-1…SP-9

Create `PR-SELP-1` **before** running result-producing evaluation for the new panel. It must list the exact statement, domain, quantifiers, motivation predating target inspection, proposed class, tests, counterfactual applications, and falsifiers for each principle. The following starting descriptions are an evaluation plan, not pre-approved classes:

| ID | Candidate principle | Initial class caution (not a verdict) |
|---|---|---|
| SP-1 | Maximal residual symmetry among admissible configurations | Likely TARGET_SHAPED if the rule is selected because it singles out the SM line stabiliser; may be GENERIC only with independent prior motivation and successful G1–G6. |
| SP-2 | Minimal rank / minimal carrier complexity | Likely TARGET_SHAPED if “minimal” is tuned to yield the line stratum or the desired representation dimension. Define an invariant minimisation rule uniformly before reading the comparator. |
| SP-3 | Refinement stability | Candidate GENERIC only if stated for arbitrary admissible complexes and independent of the target; test against N-DIST and A3. |
| SP-4 | Rigidity under perturbation / deformation | Candidate GENERIC only with a fixed topology and perturbation class that was not selected from the target result. |
| SP-5 | Homogeneity / uniformity of local structure | Candidate GENERIC only if quantified uniformly over configurations and not a disguised single-line restriction. |
| SP-6 | Generic face non-degeneracy | Candidate GENERIC only if its open/dense or measure-generic meaning is precise and does not encode the target stabiliser. |
| SP-7 | Chirality selection | Default TARGET_SHAPED unless an independently motivated pre-comparator mechanism passes all G1–G6 and portability. |
| SP-8 | Complete Yukawa/invariant coupling criterion | Default TARGET_SHAPED unless the full criterion was independently formulated before the SM comparator and passes G1–G6. |
| SP-9 | Anomaly freedom / universal gauge consistency | Potentially GENERIC as a general consistency rule only if it is applied to arbitrary compact groups/representations and passes the portability and primacy tests. |

Mandatory class rules:

1. Default `TARGET_SHAPED`.
2. A premise is `GENERIC` only if every PR-TS-1 test G1–G6 is evidenced, not asserted.
3. A principle introduced after a failed target derivation, or whose exact formulation is target-tuned, fails G6/G3 and is TARGET_SHAPED.
4. A collection of individually GENERIC-looking premises selected jointly to force the SM target, and which fails the joint portability panel, is `JOINTLY_TARGET_SHAPED` under R2.
5. Do not promote SP-1…SP-9 as a group. Record a separate class, evidence and portability result for each.
6. Freeze the exact preregistration commit before implementation/evaluation results. Any later correction gets a new ID and must not alter the historical pre-registration.

---

# 5. TASK PLAN — EXACTLY 170 TASKS

Every task below must receive a ledger entry with: task ID, exact question, input object, method, output artifact/operation, verdict, scope, evidence path, dependencies, and verifier/test. Reuse an existing operation where appropriate. Do not create task-count-only placeholders.

## BLOCK A — PREFLIGHT, AUTHOR DECISIONS, PREREGISTRATION AND GATE V15

### T4661–T4675 — 15 tasks

**T4661 — Verify actual repository state.** Fetch the current branch, HEAD, parent(s), tree, and relevant Session 79 files. Confirm whether public HEAD still equals `f34352b9`; if it moved, use the actual HEAD and record the delta. Stop treating a stale expected SHA as current.

**T4662 — Reconcile public tree with local working tree.** Produce a complete tracked-path inventory and compare file contents, symlinks, executable bits, and submodules. Identify untracked or modified files before changing anything.

**T4663 — Verify bundle and archive provenance.** If a Session 79 bundle is available locally, verify its refs, commits, parents, tree and all object hashes. If unavailable, explicitly say so; do not infer history from reports. Reconcile any claimed `bb9e8c57…` tip without pretending it is resolved.

**T4664 — Repair upload hygiene without destroying evidence.** Identify and remove the accidental `pax_global_header` from tracked content, preserve the required source archive, and prevent recurrence through the established upload/pre-commit workflow. Record exact before/after paths.

**T4665 — Reconcile PR-TS-1 by exact blob.** Fetch `docs/audit/evidence/session79/preregistration/PR-TS-1.md`, verify blob SHA `fd145ecfaf89f7f27356ecfc7bf14aa2e6ef0181` or record the actual changed SHA, and demonstrate from its text that G1–G6 are present. Do not state they are absent.

**T4666 — Reconcile the Session 79 class table.** Verify `docs/audit/TASK4491_PLUS_PREMISE_CLASSES.json` blob SHA `5b83f4ba6b59f3cfdc6a77ba1a519dc569c59422` or record the new hash. Recompute any class claims against PR-TS-1; do not copy classes without the underlying evidence.

**T4667 — Preserve historical preregistration.** Ensure PR-TS-1 and the S79 JSON are immutable historical evidence. Any correction, clarification, or class reevaluation must be a new erratum/version with its own ID, date, exact parent, and explanation of whether it is prospective only.

**T4668 — Register AD-23.** Implement D-STRAT as a classification objective with explicit parameterisation and scope. Do not encode a finite-cardinality promise unless the mathematical proof supports it.

**T4669 — Register AD-24.** Add separate typed concepts for `X-TENSOR(F)`, sector-wise `X-TENSOR({F_λ})`, `MULT-F(m)`, `MULT-F(3)`, and `X16`; store any proved implication/equivalence as a theorem, not as a string alias.

**T4670 — Register AD-25.** Preserve A1, X-TENSOR, X25 and other unratified assumptions as provisional/non-adopted. Ensure no code path treats provisional status as adopted.

**T4671 — Register AD-26.** Preserve the CCDR hard core, open a history-independence proof obligation, and label H-RANK1 as a candidate until its exact correspondence theorem closes.

**T4672 — Register AD-27.** Register SP-1…SP-9 as a panel for evaluation, explicitly with no pre-approved GENERIC classes. Require separate evidence for all G1–G6 tests.

**T4673 — Create PR-SELP-1 before results.** Write and commit the complete selection-panel preregistration: statements, quantifiers, motivation, proposed classes, exact portability panel, class tests, dependencies, falsifiers, and anti-laundering controls. Make the commit a strict ancestor of all result-producing commits. If work already performed has exposed results, disclose that fact and do not claim the preregistration is pre-result; scope it prospectively.

**T4674 — Extend the typed register to v15.** Add only the necessary nodes/edges/fields for D-STRAT, parameterised strata, stabiliser jump loci, selection principles, uniform/sector-wise family schema and multiplicity. Keep historical gate versions immutable.

**T4675 — Rewire gate and scenario matrix.** Add D-STRAT and the two distinct family questions as independently inspectable routes. Remove any hidden dependency that forces `MULT-F(3)` merely because `X-TENSOR(F)` exists. Preserve P1/P8/P9 separation and do not change physical N-gate counts.

## BLOCK B — FULL-W ORBIT/STRATUM CLASSIFICATION AND SELECTION THEOREM

### T4676–T4705 — 30 tasks

**T4676 — Re-derive the ambient P7 algebraic data.** Read builders and exact definitions for W, q, B, pure cone, frame, stabiliser action and all local-complex data; produce a typed mathematical specification with dimensions/fields derived from code.

**T4677 — Declare the link class.** Define admissible vertex links (including cycles, paths, pinched links and any further native types). State whether link size is unbounded. If a size bound is used, justify it from native mathematics rather than available compute.

**T4678 — Define parameterised structural strata.** Specify discrete combinatorial parameters, continuous algebraic moduli, equivalence relations, orbit invariants, and the topology/algebraic geometry of the quotient. Separate structural type count from number of configurations.

**T4679 — Classify stabiliser jump loci.** Compute or symbolically characterise loci where stabilisers enlarge/shrink, orbit dimensions change, or the structural package changes. Refine broad strata by conjugacy/orbit type; do not infer uniformity from a single representative.

**T4680 — Define the complete comparator package.** Freeze the comparator fields for S1–S11 and the rule for joint package equality. Clarify that individual properties may persist off the line stratum; only the combined package is being tested for unique selection.

**T4681 — Classify pure projective subspaces in full W.** Determine admissible ranks/dimensions, incidence relations and group orbits under the actual native stabiliser/action. Include maximal and non-maximal subspaces.

**T4682 — Compute orbit invariants.** Identify exact algebraic invariants that distinguish subspace/orbit types; prove completeness of the invariant set or label it partial.

**T4683 — Determine purity constraints.** Evaluate q=0 and all relevant polarisation constraints on candidate subspaces; distinguish pointwise purity from purity of the entire span/interior.

**T4684 — Classify line and plane cases.** Give exact representatives, stabilisers, incidence structure and parameter conditions for line, plane and higher-dimensional pure subspaces.

**T4685 — Classify cycle-link vertex stars.** Derive all permitted star types as a function of cycle size and algebraic labels. Record degeneracies and jump loci.

**T4686 — Classify path-link vertex stars.** Derive all permitted path-star types, including endpoints and interior vertices, with exact dependence on path length.

**T4687 — Classify pinched-link vertex stars.** Define pinching combinatorics exactly and classify the resulting star types; do not treat a pinched link as an ordinary cycle without proof.

**T4688 — Exhaust remaining admissible finite links.** Either prove cycles/paths/pinches exhaust the native local-link grammar or add every additional link family. State any excluded topology and why.

**T4689 — Produce canonical parameterised representatives.** For each orbit type, give a canonical representative plus full moduli/stabiliser data. Verify representative independence of reported invariants.

**T4690 — Build exact q/B certificates.** For every representative and parameter family, provide exact rational/algebraic certificates for purity, non-purity, incidence and polarisation constraints. Avoid floating-point-only classification.

**T4691 — Classify A1 + X23a.** Determine all star/orbit types allowed by these premises in the declared full-W class. Distinguish implications from additional conventions.

**T4692 — Classify A1 + N-DIST.** Enumerate or parameterise the allowed configurations for every declared link type. Explicitly retain plane and higher-rank alternatives where admissible.

**T4693 — Revalidate the S79 plane countermodel.** Reproduce the full-W pure projective-plane construction (including its labels, q/B checks, edge labels and link incidence) from current builders and add independent verification. If code has changed, explain any discrepancy.

**T4694 — Recheck A3 independence.** Construct explicit models separating A3 from A1, N-DIST, X23a and X10 in the full declared class. Do not rely only on a reduced five-label example.

**T4695 — Classify the A3 subspace.** Prove the full-W line-constancy statement under its exact hypotheses. Identify all equal-label-edge exceptions and connectedness/link assumptions.

**T4696 — Formalise refinement maps.** Define the allowed refinement/coarsening morphisms on complexes, labels, stars and local links. Make the maps executable in the typed graph.

**T4697 — Test refinement invariance.** Determine separately whether A1, N-DIST, A3 and every SP principle is invariant, covariant, or not preserved under each declared refinement. Give counterexamples for failures.

**T4698 — Build per-stratum structural packages.** For every orbit-type/moduli stratum, compute S1–S11 where defined, stabiliser, carrier, chirality, anomaly and invariant data. Mark unavailable quantities exactly rather than filling them from the comparator.

**T4699 — Record properties shared by multiple strata.** Identify every component that is true on line and non-line strata. These facts must not be erased to manufacture uniqueness.

**T4700 — Compute the line-stratum package.** Reconstruct the full line package using registered operations, exact invariants and proofs. Separate native facts from conditions introduced by the line-selection premise.

**T4701 — Define Σ_SM.** Implement the set of strata whose **combined** package matches the preregistered comparator. Include the exact equivalence relation for treating two parameter strata as one structural class.

**T4702 — Test uniqueness of Σ_SM.** Prove uniqueness, exhibit multiple matching strata, or give a parameterised/scoped unresolved classification. Do not assert uniqueness from representative sampling.

**T4703 — Exhaust native selection sources.** Create/update `PR-NATSRC-1`: enumerate all native fields, builders, registered operations, symmetry principles, constraints and construction paths that could select a stratum. For each, show whether it distinguishes the line orbit and whether that use is circular/target-shaped.

**T4704 — Audit H-RANK1.** State the exact candidate rank-one/hyperplane correspondence, hypotheses and proposed connection to the selected stratum. Prove it or label it `PARTIALLY_PROVEN`/`CONDITIONAL`; do not promote it by analogy.

**T4705 — Prove Selection Irreducibility within scope.** Relative to `PR-NATSRC-1`, `PR-SELP-1`, PR-TS-1 and the D-STRAT universe, prove that the SM package requires at least one target-shaped selection premise, or prove the contrary with a complete generic route. Name the minimal irreducible premise(s) and independence countermodels.

## BLOCK C — STRATUM-UNIFORM FACTS, FAMILY-SCHEMA CONSEQUENCES AND INDEPENDENCE

### T4706–T4730 — 25 tasks

**T4706 — Formalise X-TENSOR(F).** Give the precise category, field, Lorentz representation, gauge representation, grading and morphisms for a common multiplicity space F replicating the whole W-block.

**T4707 — Decompose W into irreducible sectors.** Compute the exact irreducible decomposition under the actual Spin × G'' action; prove inequivalence and multiplicities, including exceptional parameter values if any.

**T4708 — Define the general sector-wise carrier.** Implement `⊕_λ (S_L ⊗ W_λ ⊗ F_λ)` with independent finite-dimensional multiplicity spaces. Identify the conditions under which this is the universal form.

**T4709 — Embed uniform replication as a special case.** Prove when all F_λ≅F yields `S_L ⊗ W ⊗ F`; separately record the common-alignment choice required to identify the spaces.

**T4710 — Compute the full commutant.** Derive `Comm(Spin × G'')` for the actual representation. Under six inequivalent sectors each occurring once, test/prove `⊕_λ End(F_λ)` and its appropriate real/complex qualifications.

**T4711 — Distinguish the diagonal family subgroup.** Show the diagonal `U(F)` embedding into the product commutant when all sectors share F. Prove it is a subgroup, not the full commutant, unless extra constraints force equality.

**T4712 — Classify possible inter-sector intertwiners.** Determine whether any sectors are equivalent or admit nonzero intertwiners under the full Lorentz × gauge action; recompute the commutant if they do.

**T4713 — State the exact F-uniformity theorem.** Give necessary and sufficient hypotheses for the same F to act on all W sectors. If alignment is an additional premise, name and classify it.

**T4714 — Separate stratum-uniform structural facts.** Identify all algebraic statements that hold on every admissible stratum, with proofs and explicit domain.

**T4715 — Separate line-specific facts.** Identify the statements that depend on the line stratum or A3 and prove that dependency with countermodels on other strata.

**T4716 — Build a property-by-stratum matrix.** For every S-component and derived invariant, mark NATIVE / conditional / absent / undefined on each structural stratum. Retain properties shared by non-line strata.

**T4717 — Recompute minimal premise antichains by stratum.** Give minimal sufficient antichains for the complete SM package and for each S-component, separately. No redundant or relabelled premise may survive a minimality proof.

**T4718 — Bind antichains to PR-TS-1.** Class every premise under the exact historical tests, including provisional labels. Do not promote on the basis of current success.

**T4719 — Reproduce pairwise independence tests.** Recheck all claimed pairwise independence models in the full-W/parameterised setting; give exact witnesses and ensure no omitted hypothesis is used.

**T4720 — Test higher-order independence.** Search for a single model violating two or more selection premises jointly while preserving the rest. If such a model exists, record it; if not, bound the search and label the result accordingly.

**T4721 — Audit conjunction laundering.** Apply R2 to every conjunction of individually GENERIC premises. Test the entire combination on the PR-TS-1 portability panel and classify `JOINTLY_TARGET_SHAPED` where required.

**T4722 — Run the preregistered portability panel.** Apply each candidate principle separately and in its declared combinations to all five PR-TS-1 counterfactual groups. Return their own group data, never a forced SM answer.

**T4723 — Evaluate SP-1.** Formalise maximal residual symmetry uniformly; compute whether it selects a unique stratum; apply G1–G6 and joint portability. Use TARGET_SHAPED by default unless all tests pass.

**T4724 — Evaluate SP-2.** Formalise minimal rank/complexity without target-derived weights or cutoffs. Prove existence and uniqueness of minimisers or show non-uniqueness; apply G1–G6.

**T4725 — Evaluate SP-3.** Test refinement stability over the full parameterised complex class. Distinguish invariant statements from statements preserved only under restricted refinements.

**T4726 — Evaluate SP-4.** Define the deformation/perturbation category and rigidity property before examining the target comparator. Compute deformation spaces and jump loci.

**T4727 — Evaluate SP-5 and SP-6.** Formalise homogeneity and generic face non-degeneracy. Give exact algebraic/open-dense/measure-theoretic meanings, and test whether either hides a line-only restriction.

**T4728 — Evaluate SP-7.** Analyse chirality selection uniformly. Separate a kinematic chiral representation from a native mechanism selecting it; test G1–G6 and portability.

**T4729 — Evaluate SP-8 and SP-9.** Test the complete Yukawa/invariant-coupling principle and anomaly-freedom principle separately. Do not treat anomaly cancellation as a derivation of chirality, family number, or Yukawa values.

**T4730 — Execute the integrated typed selection flow.** Run the full builder → registered operations → MathTool → typed-flow pipeline for representative and parameterised examples. Record exactly which subflows are exhaustive and which are witnesses only.

## BLOCK D — FERMIONIC CARRIER, MULTIPLICITY, NATIVE LIMITS AND S6

### T4731–T4755 — 25 tasks

**T4731 — Specify the uniform full-W fermionic schema.** Implement `X-TENSOR(F)` as a clearly labelled special case, with F explicitly external unless derived. State whether F is one global multiplicity space or a family of aligned sector spaces.

**T4732 — Specify sector-wise fermionic multiplicities.** Implement `X-TENSOR({F_λ})` and allow independent dimensions. Demonstrate that this is not silently collapsed to the uniform schema.

**T4733 — Prove the commutant/family symmetry result.** Derive the full product commutant and distinguish the diagonal family subgroup. Include tests for six sectors and any actual equivalences discovered in T4707/T4712.

**T4734 — Audit Lorentz × gauge representation typing.** Establish whether the representation is left-handed Weyl, right-handed conjugate, Dirac, Majorana-capable, or a direct sum; make all duals and conjugations explicit.

**T4735 — Enumerate all invariant mass bilinears.** Compute the complete space of Lorentz- and gauge-invariant bilinears on the actual carrier, with symmetry/antisymmetry conditions and exact basis.

**T4736 — Isolate the sterile-singlet Majorana channel.** Test the `ν^c ν^c` bilinear if an invariant self-conjugate gauge-singlet sector exists. Determine its exact rank, coefficient space and conditions. Do not prohibit it merely because the full W is not self-dual.

**T4737 — Classify Dirac/vector-like pairings.** Determine all conjugate-sector pairings, their gauge quantum numbers and ranks. Distinguish vector-like subrepresentations from a mass for the full chiral family.

**T4738 — Compute the mass-bilinear rank and radical.** Give total rank, radical, sector decomposition and generic/special loci. A single permitted Majorana channel does not imply a non-degenerate mass for the complete chiral multiplet.

**T4739 — Recheck the X-TENSOR consequences.** Prove exactly which anomaly, chirality, mass and gauge statements follow from the schema alone and which require extra assumptions.

**T4740 — Inventory native fermionic builders.** Search all concrete builders, operation registries, extension points and typed carrier factories for fermionic objects and multiplicity creation. Produce a path-complete inventory.

**T4741 — Audit tensor-degree limits.** If the inventory or theorem uses a degree cutoff, state the exact bound and prove only the bounded result. Do not claim completeness of all native objects from a finite cutoff.

**T4742 — Prove builder-grammar completeness or scope it.** Either prove that the declared builder grammar exhausts all native fermionic carrier constructions, or name the exact unexamined constructors and return a scoped result.

**T4743 — Test whether native P7 fixes dim F.** Search every native operation/constraint for a relation fixing multiplicity dimension. A no-constraint theorem is allowed only relative to the exhaustive grammar from T4740–T4742.

**T4744 — Separate F existence from F dimension.** Determine whether a nonzero F is forced, whether F may be absent/zero, and whether only a positive but arbitrary dimension is permitted. Keep each as a separate theorem.

**T4745 — Classify sector multiplicities.** Determine whether each dim(F_λ) is independent, correlated by a native symmetry, or constrained by an additional alignment premise.

**T4746 — Test native cross-sector alignment.** Identify any existing native map/operation that identifies the different F_λ. Prove it is native and functorial, or classify the alignment as an added premise.

**T4747 — Determine the actual family symmetry group.** Compute its connected components, compact form and action on the carrier. Do not call the full product commutant a diagonal U(F) unless proved.

**T4748 — Audit E8 → E6 × SU(3) candidate.** Compute the relevant branching, chirality and anomaly indices. Preserve the S79 result that the 27 candidate is vector-like/index zero unless a new exact calculation refutes it.

**T4749 — Audit Spin(8)/Cl(8) triality.** Distinguish 8v, 8s and 8c as inequivalent modules and test whether any allowed structure selects one chirally without a target-shaped choice.

**T4750 — Audit h3(O) exceptional Jordan candidates.** Identify the Spin(8) modules carried by the distinct slots and test whether their slot asymmetry fixes family multiplicity or merely supplies different representation spaces.

**T4751 — Complete external candidate screen.** For every candidate, evaluate embedding, chirality, anomaly cancellation, mass invariants, multiplicity and portability. No candidate is a derivation merely because it contains a 16-dimensional representation.

**T4752 — Classify MULT-F(m).** Treat m as a free positive integer unless a theorem constrains it. Determine whether the schema admits arbitrary m, a subset of m, or a rigid finite set.

**T4753 — Test X16 ≡ MULT-F(3).** Prove exact equivalence only under the uniform full-W schema and explicitly stated family-identification assumptions. Otherwise retain distinct premises and nodes.

**T4754 — Produce terminal S6 classification.** Give the strongest result on native family number, uniform multiplicity, and sector-wise multiplicity. If native grammar leaves m free, state `NO_GO_SCOPED`/`UNDERDETERMINED` for the declared class with exact reason; do not use `ν=1` outside the scope that produced it.

**T4755 — Update D-AX family consequence.** Determine whether three families are native, GENERIC, TARGET_SHAPED, or underdetermined relative to PR-NATSRC-1/PR-SELP-1. Keep D-AX distinct from D-AX-1F.

## BLOCK E — PREMISE EVIDENCE, PREREGISTRATION, PORTABILITY AND RATIFICATION

### T4756–T4775 — 20 tasks

**T4756 — Build the complete premise evidence packet.** For every premise used by any structural theorem, include formal statement, native/non-native type, dependencies, exact source, proof/countermodel and status.

**T4757 — Audit provenance and chronology.** Establish whether each premise predates the comparator/result. Use commit ancestry and authored artifacts, not recollection or file timestamps alone.

**T4758 — Build the class-by-premise matrix.** Record AUTHOR_DEFINITION, CONVENTION, GENERIC, TARGET_SHAPED, JOINTLY_TARGET_SHAPED, PROVISIONAL_CLASS, or unclassified, with individual G1–G6 evidence.

**T4759 — Verify G1 for every proposed GENERIC premise.** Check true uniform quantification over arbitrary compact groups/representations in the declared category. Reject statements whose domain is silently narrowed to the SM-like carrier.

**T4760 — Verify G2.** Search statements, constants, dimensions, ranks, charge labels, orbit constraints and parameter choices for direct or encoded SM data.

**T4761 — Verify G3.** Prove pre-comparator formulation using prior commits/artifacts. If it was formulated after seeing the target, classify TARGET_SHAPED regardless of its later universal rewording.

**T4762 — Verify G4.** Run the complete PR-TS-1 counterfactual panel for each principle and each proposed conjunction. Report the native group's own output and all failed cases.

**T4763 — Verify G5.** Inspect the choice rule itself for stabiliser-type-dependent branches, exceptional clauses, tuned thresholds or hidden selection by desired output.

**T4764 — Verify G6.** Establish primacy independently of the success/failure history. A principle introduced after and because of a failed target derivation is not GENERIC by default.

**T4765 — Apply R1.** Detect relabelling/splitting/renaming of premises. Parts inherit the whole's class unless each independently passes the complete tests.

**T4766 — Apply R2.** Test whether a conjunction of individually GENERIC premises was selected to produce the target and fails the joint G4 portability panel. Use `JOINTLY_TARGET_SHAPED` where required.

**T4767 — Apply R3.** Detect hidden SM data through parameters, alphabets, chosen orbits, representatives, stabiliser types or comparator-informed cutoffs.

**T4768 — Apply R4.** Implement an independent Python class audit from written criteria. It must recompute class features and decisions rather than copy Java classifications.

**T4769 — Apply R5.** Ensure author ratification cannot convert TARGET_SHAPED into GENERIC. Keep all unratified classes visibly provisional.

**T4770 — Reclassify Session 79 premises.** Recheck A1, A3, N-DIST, T-COLL, X23a, X10, SEL-B, X-GAUGE, X-TENSOR, X16, X14 and every relevant class using the actual PR-TS-1 text. Do not rewrite historical S79 classes; put changes in a new table with reasons.

**T4771 — Classify SP-1…SP-9.** Apply the full G1–G6 and anti-laundering procedure. No blanket GENERIC classification is allowed.

**T4772 — Freeze the prospective class table.** Commit the preregistered classifications and all definitions before any new result-producing calculation that could alter them. Identify what is prospective and what is a retrospective audit.

**T4773 — Prove preregistration/result ordering.** Verify commit ancestry: preregistration commit must be an ancestor of every result commit. If not, mark the relevant results retrospective and ineligible as preregistered evidence.

**T4774 — Produce author ratification packet.** Present only the decisions requiring author adoption, with concise mathematical consequences and unresolved options. Do not alter adoption state in the repository absent explicit author approval.

**T4775 — Publish final premise ledger.** Include each premise's class, G1–G6 vector, portability output, anti-laundering result, author adoption state, theorem dependencies and exact evidence location.

## BLOCK F — HISTORY INDEPENDENCE, PROJECTOR ALGEBRA, HARD-CORE AUDIT AND P1/P8/P9

### T4776–T4795 — 20 tasks

**T4776 — Formalise history independence.** Define two valid sequences of local collapses/refinements with identical initial/final data. State precisely what “history independent” means for the resulting algebra, carrier, invariant and typed-flow outputs.

**T4777 — Correct the orthogonal projector construction.** Implement and prove `P_fold = Σ_i P_i` for mutually orthogonal rank-one projectors; implement `P_res = Π_i(I-P_i) = I-Σ_iP_i`. Explicitly reject `P_1…P_r` as the fold projector.

**T4778 — Verify orthogonality conditions.** For all fold directions, prove exact inner-product zero or compute the Gram matrix. No numerical tolerance may silently justify an exact theorem.

**T4779 — Verify projector rank and idempotence.** Test `P_fold²=P_fold`, `rank(P_fold)=r` and `P_res²=P_res`; verify `P_fold P_res=0` under the stated hypotheses.

**T4780 — Generalise to non-orthogonal directions.** Derive the span projector from the Gram matrix/pseudoinverse or exact basis reduction; expose singular/dependent directions and rank drops.

**T4781 — Test commutation.** Prove the residual product formula only for commuting projectors. Construct a counterexample for noncommuting projectors and record the corrected general identity.

**T4782 — Audit one-dimension-at-a-time hard core.** Formalise the native CCDR condition for local asynchronous dimensional reduction with `χ_D^sat → 1`. Determine exactly whether the mathematics imposes a sequential single-direction update or merely states a local threshold event.

**T4783 — Test simultaneous multi-direction collapse.** Determine whether two independent dimensions can satisfy the collapse condition in the same local event under the native equations. Distinguish “one at a time” as a hard-core axiom from a theorem derived from projectors/commutation. Do not assume the answer.

**T4784 — Audit asynchronous order dependence.** Compare different allowed event orders, overlapping collapse supports and disjoint supports. Prove when they commute and when order changes intermediate/final states.

**T4785 — Keep time-crystal mechanisms out of the hard core.** Confirm that oscillating crystallisation/time-crystal ideas are not substituted for local χ-saturation. They may appear only as optional mechanisms if independently authorised, not as a replacement definition.

**T4786 — Prove or bound H-RANK1 correspondence.** Relate rank-one projectors, fold directions and the proposed geometric selection condition. State whether it is a theorem, candidate, conditional lemma or counterexample.

**T4787 — Audit interior purity.** Determine whether `χ_D^sat → 1` entails local state purity on every point, including simplex interiors, or only on selected cells/faces. Distinguish vertex/edge/face/interior statements and do not assume rank one globally.

**T4788 — Audit local versus global collapse.** Prove whether local collapse conditions can be assembled into a global dimension-reduction sequence. Record obstructions from overlap, topology, holonomy or incompatible local directions.

**T4789 — Audit compactification interpretation.** Distinguish mathematical dimensional collapse, geometric compactification, and black-hole formation. Preserve only mappings explicitly derived; treat 3→2 as an observed/testable case, not evidence that every transition has the same initial dimension.

**T4790 — Preserve branch independence.** Recheck that CDT is primary for P1 and that CST/CFS remain independent swappable branches. Do not copy a P7 conclusion into P8/P9 without a branch-specific map.

**T4791 — Produce terminal P1 row.** Report the strongest justified algebraic status for P1, the exact inherited/new blockers and any branch-specific proof. Do not imply physical N-gates passed.

**T4792 — Produce terminal P8 row.** Classify P8 independently, including the exact CST-to-structural map or its absence. No inheritance from P7 by analogy.

**T4793 — Produce terminal P9 row.** Classify P9 independently, including the exact CFS-to-structural map or its absence. No inheritance from P7 by analogy.

**T4794 — Compare P1/P8/P9 under common invariants.** Identify which statements are genuinely branch-independent and which depend on CDT/CST/CFS-specific objects or operations.

**T4795 — Verify gate separation.** Check that all structural work leaves the 54 physical N-gates unchanged unless a separately authorised physical test has been fully executed and audited.

## BLOCK G — STRUCT80 INTEGRATION, TERMINAL DECISIONS AND GRAPH RECONCILIATION

### T4796–T4815 — 20 tasks

**T4796 — Define STRUCT80 schema.** Version the structural report schema to include parameterised strata, moduli, stabiliser jumps, package-by-stratum results, selection-principle classes and separate family multiplicity fields.

**T4797 — Build gate v15 from v14.** Preserve all previous gates and historical records. Add versioned D-STRAT and family-schema routes without mutating earlier results.

**T4798 — Add typed graph nodes.** Include structural strata, parameter families, orbit types, jump loci, `Σ_SM`, `PR-NATSRC-1`, `PR-SELP-1`, X-TENSOR(F), sector-wise multiplicities and MULT-F(m).

**T4799 — Add proof/countermodel edges.** Link each theorem to hypotheses, every countermodel to the exact implication it refutes, and each status to evidence. Do not encode a conjecture as a proof edge.

**T4800 — Add per-stratum property edges.** Represent shared properties and line-specific properties separately. Ensure a non-line stratum can retain anomaly freedom or other individual features without being mislabeled as the complete SM package.

**T4801 — Integrate D-AX result.** Compute three-family reachability from the combined stratification and multiplicity results. Mark every target-shaped premise and every unresolved native source.

**T4802 — Integrate D-AX-1F result.** Compute one-family reachability without MULT-F(3), but do not erase the dependence on A3 or X-TENSOR if present.

**T4803 — Integrate D-STRAT result.** Record whether the parameterised classification is complete, its discrete/continuous parameters, and whether `Σ_SM` is unique, multiple or scoped/underdetermined.

**T4804 — Integrate D1 result.** Carry forward the structural one-family/three-family distinctions and reconcile any historical D1 definitions without changing their meaning silently.

**T4805 — Integrate D1-1F result.** Reconcile the Session 79 fermionic premise correction; use X-TENSOR, not the disqualified Lorentz × gauge-commutation route. Record exact conditional premises.

**T4806 — Assign terminal STRUCT statuses.** Give every S1–S11 component a status with exact premise list and evidence. No OPEN status merely because it is inconvenient; no false NO_GO to force closure.

**T4807 — Audit BLOCKED_WITH_EXACT_REASON.** Each BLOCKED item must name the absent object, why it is indispensable, the completed proof/search, the remaining scope, and why a theorem/countermodel cannot yet decide it. It cannot be a disguised deferral.

**T4808 — Audit NO_GO/UNDERDETERMINED scopes.** Quantify the object class and state what is and is not excluded. A finite search only supports the finite searched class.

**T4809 — Produce minimal premise antichains.** For D-AX, D-AX-1F, each S-component and each Σ_SM stratum, give all minimal sufficient antichains and proof/countermodel evidence for irreducibility.

**T4810 — Produce stratum summary.** Summarise each structural/orbit type, parameter range, stabiliser, comparator match, individual shared properties and dependencies.

**T4811 — Verify source provenance.** Every claim in STRUCT80 must point to source code, exact calculation, theorem file, preregistration, countermodel or verifier output.

**T4812 — Independent mathematical audit.** Have an independent path recompute key orbit, q/B, stabiliser, commutant, multiplicity, mass-bilinear, and projector results without importing the primary Java verdicts.

**T4813 — Regression audit.** Ensure Session 79 facts (plane counterexample, A3 line constancy, G1–G6, Majorana channel, X-GAUGE conditionality, S6 scope) remain intact unless an explicit new proof changes one.

**T4814 — Validate machine-readable outputs.** Run schema validation on gate v15, premise tables, stratum data, evidence graph, verifier manifests and reports. Reject dangling IDs and untyped edges.

**T4815 — Final structural integration review.** Check logical consistency across D-AX, D-AX-1F, D-STRAT, S1–S11, P1/P8/P9, AD-23…AD-27 and the 54-gate separation. Fix contradictions before delivery.

## BLOCK H — VERIFICATION, ARCHIVE, REPORT AND HANDOFF

### T4816–T4830 — 15 tasks

**T4816 — Clean offline Maven compile.** Run the established clean compile command from the repository root and record Java/Maven versions, exit code and duration.

**T4817 — Focused Maven tests.** Run all focused tests for changed builders, operations, graph/gate schema, projectors, representation decomposition and verifiers. Capture exact test totals and output.

**T4818 — Independent Python checks.** Recompute critical exact results independently: orbit/stratum certificates, q/B purity, stabiliser dimensions, commutant, mass bilinear ranks, projector identities, class tests and JSON consistency.

**T4819 — Run the Session 80 verifier.** Update/create the verifier with no arbitrary archive-size ceiling that conflicts with a complete source archive. Validate archive contents/manifest/tree parity; include a regression test for the S79 43 MB archive-size defect.

**T4820 — Run broader test suites where resources permit.** If unavailable, mark `NOT_RUN_RESOURCE_LIMIT` and list omitted commands. Never use partial test evidence as a full-suite pass.

**T4821 — Record CI status honestly.** Use `CI_NOT_RUN` if Co-Scientist cannot launch CI. Do not fabricate a workflow run or infer a pass from local Maven tests.

**T4822 — Verify archive hygiene.** Source archive must include the exact tracked source tree and necessary documentation, exclude `.git`, build outputs and stale Surefire XML, and contain no `pax_global_header`.

**T4823 — Repair repository attributes policy.** Add a justified `.gitattributes` policy if appropriate for stable line endings/modes. Do not introduce broad transformations that rewrite unrelated files.

**T4824 — Verify executable modes.** Compare all relevant mode bits against the actual Git tree and the supplied bundle. Fix accidental mode flips; report exact path list and count derived from the comparison.

**T4825 — Produce bundle and patch.** Deliver a verifiable Git bundle/patch or exact source archive plus manifest. Include required refs and prove that the import instructions work against the declared base.

**T4826 — Write Session 80 report.** Include mission result, task verdict counts, D-STRAT theorem/scope, Σ_SM result, D-AX/D-AX-1F, S6, premise classifications, SP-1…SP-9, P1/P8/P9, tests and exact limitations.

**T4827 — Write Session 80 handoff.** Include next pointer T4831, all artifact paths, commit hashes, bundle import command, unresolved exact issues and author decisions required. Do not create a hidden follow-up task disguised as completed work.

**T4828 — Write a concise executive result.** State plainly whether SM is derived, conditionally classified, underdetermined or no-go-scoped; identify the key irreducible selection premise and family-number limitation.

**T4829 — Final evidence audit.** Check every quantitative/verdict claim in the report against a source, test, exact certificate or explicit status. Remove unsupported adjectives such as “complete,” “unique,” “native” or “derived.”

**T4830 — Delivery checklist and freeze.** Confirm exactly 170 task IDs, all ledgers and artifacts present, clean compile/focused tests recorded, CI/full-suite limitations disclosed, archive reproducible, no uncommitted required work, and next task pointer T4831.

---

# 6. REQUIRED MATHEMATICAL DELIVERABLES

The session is not complete unless it produces the following, or explicitly records the precise reason any item cannot be completed within the declared scope:

1. **`DSTRAT80` theorem/report:** a full-W structural/orbit-type classification, with exact parameter spaces and a declaration of finite/infinite/continuous scope.
2. **Stabiliser atlas:** representative, stabiliser, orbit dimension/type, continuous moduli and jump loci for every declared structural stratum.
3. **`Σ_SM` classification:** unique / multiple / empty / scoped-underdetermined result for the complete comparator-defined package.
4. **Selection irreducibility theorem:** relative to `PR-NATSRC-1`, `PR-SELP-1`, PR-TS-1 and the declared D-STRAT universe. Explicitly name the irreducible target-shaped premise(s) or prove a complete non-target-shaped route.
5. **`X-TENSOR(F)` and sector-wise carrier theorem:** show the uniform full-W schema as a special case and compute the actual commutant.
6. **`MULT-F(m)` classification:** distinguish arbitrary multiplicity, native constraints, sector alignment and the target `MULT-F(3)` instantiation. State whether X16 is equivalent to MULT-F(3).
7. **Mass-bilinear classification:** all gauge/Lorentz invariant bilinears, including any sterile-singlet Majorana channel; rank and radical; no blanket duality claim.
8. **Correct projector/commuting-collapse theory:** exact formulae and hypotheses for fold/residual projectors, nonorthogonal directions, event order and hard-core one-dimension-at-a-time scope.
9. **Per-stratum S1–S11 matrix:** individual properties as well as complete-package result, avoiding the false claim that every single component fails off the line stratum.
10. **P1/P8/P9 terminal comparison:** independent branch-specific results with no analogy-based inheritance.
11. **Prerequisite evidence packet:** PR-TS-1 reconciliation, PR-SELP-1, PR-NATSRC-1, G1–G6 matrix, R1–R5 audit, portability panel and author ratification packet.
12. **Reproducible software artifacts:** registered builders/operations, typed flows, tests, independent checks, updated gate v15 and clean upload bundle.

---

# 7. NON-NEGOTIABLE ANTI-OVERCLAIM RULES

1. A1 + N-DIST does not imply A3 in the known full-W countermodel. Do not reintroduce this implication through a renamed premise.
2. N-DIST is not refinement-invariant merely because it is locally natural. Prove every claimed refinement theorem.
3. A finite collection of sample representatives does not classify an unbounded link family or continuous moduli.
4. A broad stratum with stabiliser jumps is not uniform until all jump loci are classified.
5. Unique complete SM package does not mean every individual SM property occurs only on the line stratum.
6. `S_L ⊗ W ⊗ F` is a uniform replication schema; the general reducible-W representation allows `F_λ` per sector.
7. With six inequivalent sectors, do not replace the product commutant by a diagonal U(F) without a separate alignment theorem.
8. `X-TENSOR(F)` does not imply `dim F = 3`. `MULT-F(3)` is a separate target-specific claim.
9. Tensor-product multiplicity is not automatically a new fermionic field species.
10. `W ≄ W*` does not rule out every invariant mass term if a self-conjugate gauge-singlet sector exists. Enumerate the actual bilinears.
11. A permitted neutrino Majorana mass does not prove a mass for the full chiral multiplet.
12. `P_1 … P_r` is not the projector onto orthogonal fold directions. Use the sum; use the product of complements for the residual projector under commutation.
13. Do not state “one dimension at a time” as a derived theorem unless the local CCDR equations actually exclude simultaneous collapse. Distinguish author hard-core axiom from mathematical consequence.
14. No time-crystal/oscillating-crystallisation replacement of the CCDR hard core.
15. Principal bundle/torsor structure remains conditional on X-GAUGE unless independently constructed from native CCDR data.
16. Candidate E8, Spin(8), Cl(8), exceptional Jordan or other embeddings are not family/chirality derivations without full proof of representation, chirality, anomaly, mass and multiplicity claims.
17. No SM charge/matrix/multiplicity hardcoding in production code.
18. No physical N-gate promotion in this structural session.
19. A preregistered class is not changed after results. Use a new erratum/version for corrections.
20. Author ratification does not convert TARGET_SHAPED to GENERIC.
21. Do not force terminal statuses. OPEN is allowed for genuinely unfinished non-critical subclaims, but no central P7 component may be hidden behind OPEN: provide a terminal classification or a rigorous exact blocker.
22. `CI_NOT_RUN` and `NOT_RUN_RESOURCE_LIMIT` are valid honest outcomes. Never claim a test was run if only its previous report exists.

---

# 8. EXPECTED FILES / ARTIFACTS

Use existing repository naming conventions where present; avoid duplicate parallel registries. At minimum create or update:

- `docs/audit/STRUCTURAL_SM_DECISIVE_S80.md`
- `SESSION80_REPORT_T4661_PLUS.md`
- `SESSION80_HANDOFF.md`
- `docs/audit/TASK4661_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md`
- `docs/audit/TASK4661_PLUS_PREMISE_CLASSES.json` (new version; preserve S79 table)
- `docs/audit/PR-SELP-1.md`
- `docs/audit/PR-NATSRC-1.md`
- `docs/audit/STRUCTURAL_STRATIFICATION_S80.json` (schema-validated, parameterised)
- `docs/audit/evidence/session80/` with exact certificates, countermodels, portability outputs and verifier manifests
- Versioned gate/register/typed-graph artifacts in the existing locations
- Builder/operation/MathTool/typed-flow implementations and focused tests in the existing architecture
- Independent Python verification under the established tools directory
- A complete source archive or Git bundle plus upload manifest/checklist

If a named artifact already exists, inspect and extend it rather than creating a duplicate. Preserve S79 historical files byte-for-byte unless writing a separately identified erratum.

---

# 9. REPORT FORMAT

The final Session 80 report must include, in this order:

1. Exact input HEAD, parent, tree and bundle provenance (verified versus claimed).
2. AD-23…AD-27 dispositions and whether any adoption state changed (normally none without explicit author ratification).
3. PR-TS-1 G1–G6 reconciliation with exact blob hash and PR-SELP-1 ancestry.
4. D-STRAT scope: link grammar, unbounded/discrete parameters, continuous moduli, orbit equivalence and stabiliser jump loci.
5. Full-W countermodels and all A1/N-DIST/A3 results.
6. `Σ_SM` result for the complete joint package, plus individual properties that remain shared by other strata.
7. Selection irreducibility theorem and exact scope relative to PR-NATSRC-1/PR-SELP-1.
8. SP-1…SP-9 class matrix with G1–G6 vectors and portability results.
9. X-TENSOR(F), sector-wise F_λ, commutant and family symmetry.
10. MULT-F(m), X16 equivalence or non-equivalence, native dim-F theorem and S6 terminal status.
11. Invariant mass bilinears, sterile-singlet Majorana channel and rank/radical.
12. Correct projector theory and CCDR hard-core/history-independence results.
13. S1–S11 terminal table; D-AX, D-AX-1F, D-STRAT, D1 and D1-1F results.
14. P1/P8/P9 separate terminal rows.
15. Task verdict totals (not used as derivation progress), operations added, graph nodes/edges/violations.
16. Maven compile, focused tests, independent verification, broader-suite status, CI status.
17. Known limitations, exact blockers, author decisions requested, and next pointer T4831.

Every result must be labelled as one of: **proved on the declared class**, **computer-assisted on a finite declared class**, **conditional**, **numerical**, **counterexample/falsified**, **scoped no-go**, or **exactly blocked**. Include the domain and assumptions immediately alongside the label.

---

# 10. FINAL SUCCESS CONDITION

Session 80 succeeds if it produces the strongest correct terminal mathematical classification supported by its declared universe, even if the result is:

- `D-STRAT` complete only as a parameterised orbit-type theorem;
- the complete SM package unique only after a target-shaped line-selection premise A3;
- `D-AX-1F` conditional rather than native;
- `MULT-F(3)` underdetermined or target-shaped;
- `D-AX` not reached;
- or one or more results scoped because the native builder grammar or link universe is not complete.

Session 80 fails if it claims a finite exhaustive classification while leaving unbounded link sizes/moduli untreated; calls every individual SM property line-exclusive; conflates sector-wise multiplicities with one common F; gives a diagonal U(F) as the full commutant without proof; uses an invalid projector product; states that G1–G6 are absent from PR-TS-1; upgrades SP classes by outcome; or reports unsupported derivation/progress claims.

**Final instruction to Opus 5.5:** implement and prove, do not merely plan. Use the available time and compute on the mathematically decisive objects first. If full closure is impossible, leave a rigorously scoped theorem/no-go with explicit residual unknowns. Never trade mathematical truth for a green status, a high task-completion count, or a claimed Standard Model derivation.
