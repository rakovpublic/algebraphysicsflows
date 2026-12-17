# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW

# SESSION 82 — 170-TASK DECISIVE STRUCTURAL PROGRAMME: D-STRAT / THETA-GROUPS, NATIVE PAIRING TRANSPORT, MINIMAL SELECTION, FAMILY INDEX AND MCDT ENDPOINT

**Allocation:** T5001–T5170, exactly 170 tasks.  
**Mode:** structural/algebraic, implementation-first, theorem-or-exact-blocker.  
**Date:** 17 December 2026.  
**Repository:** `https://github.com/rakovpublic/algebraphysicsflows`  
**Branch:** `ccdr-derivation-audit`  
**Task pointer:** T5001.  
**Primary scope:** P7 structural bottlenecks, with explicit P1/P8/P9 integration and branch-specific transfer checks.  
**P2–P6:** frozen except for a demonstrated shared regression.

---

## 0. MISSION AND NON-NEGOTIABLE RULES

Session 82 must make decisive structural progress on four linked problems:

1. **D-STRAT completion:** classify the special non-generic remainder of the stabiliser action on the relevant Grassmannians. Use exceptional Lie algebra gradings and Vinberg θ-group methods where an exact representation-theoretic identification exists. Do not use a θ-group label as a substitute for proving that the actual P7 action is that θ-representation.
2. **Native pairing and transport:** prove the canonical edge pairing on the quotients induced by an A1 edge; then determine separately whether it yields a native edge pairing, a path transport, a connection, or holonomy. These are four different claims.
3. **Selection and minimality:** test Curie/stabiliser arguments, selector independence and the minimum premise package in an explicitly finite selector grammar. Do not leave the grammar's degree or syntax unspecified.
4. **Family integer and MCDT endpoint:** complete the topological/index and anomaly audit; define the MCDT endpoint exactly, including the three separate S6 obligations; prove necessity and irreducibility relative to the finite grammar or return exact countermodels and blockers.

**Do not optimise for a positive result.** Optimise for correct theorems, falsifying countermodels, finite exhaustive classifications, independently reproducible computation and scoped no-go results. A candidate can be mathematically valid externally and still be non-native to CCDR. A finite computation can prove a theorem only on the exact finite class it exhausts.

### 0.1 Hard-core invariants — do not alter

The CCDR hard core remains the local, asynchronous, one-dimension-at-a-time reduction rule with local saturation

\[
\chi_D^{\mathrm{sat}}\to 1
\]

triggering one local dimensional reduction step. Do not replace this by simultaneous multi-dimension collapse, global collapse, oscillating crystallisation, a time crystal, or a different mechanism. If a derivation appears to require simultaneous collapse, identify the conflict and return a scoped no-go or an explicit author decision request; do not silently rewrite the hard core.

Retain the Session 80/81 declarations and their provenance. In particular, the Session 81 countermodels are valid baselines until an exact new proof or a counterexample to their construction is supplied.

### 0.2 Implementation architecture

All new implementation must follow the existing project architecture:

**Algebra → concrete builder / registered operations → MathTool → typed flow.**

Extend the existing `CCDRFinitePathAlgebra`, registered `CCDRFinitePathSession*Operations`, extension register, scenario matrix and typed graph. Do not add a parallel engine, shadow algebra, convenience wrapper that bypasses the builders, or docs-only pseudo-implementation. Mathematical results must be accessible through registered operations and typed flows where the project architecture supports them.

Use Maven. Do not use manual `javac` as the verification route. Python may independently verify finite exact tables or certificates, but it must not replace the registered Java/Maven implementation.

No hardcoded Standard Model matrices, charges, multiplicities, gauge generators or expected output tables in production builders. Inputs may be explicit mathematical data; derived outputs must be calculated by the registered operations. Tests may contain small independent expected fixtures.

### 0.3 Status vocabulary — exact use

Use the project's labels without inflation:

- `PROVEN_AND_IMPLEMENTED`
- `PROVEN_COMPUTER_ASSISTED`
- `PARTIALLY_PROVEN`
- `CONDITIONAL`
- `NUMERICAL`
- `FALSIFIED`
- `NO_GO_SCOPED`
- `UNDERDETERMINED`
- `BLOCKED_WITH_EXACT_REASON`
- `OPEN`

`NO_GO` must always be scoped as `NO_GO_SCOPED` or `UNDERDETERMINED`, with the exact universe and assumptions stated. Do not use an unqualified NO_GO.

A task may be `PROVEN_AND_IMPLEMENTED` only if the theorem statement, assumptions, implementation, operation registration and tests all agree. `PROVEN_COMPUTER_ASSISTED` requires a finite class that is exhaustively enumerated, a certificate or independently checkable verifier, and a precise statement of the finite universe. Random samples are diagnostic only.

Do not leave a **starred/critical task** at `PARTIALLY_PROVEN`. Close it with the strongest scoped theorem plus `BLOCKED_WITH_EXACT_REASON` for the unproved remainder, or provide a complete proof. Never use a broad status to hide a narrow completed result.

### 0.4 Anti-laundering rules

1. An equivalence or relabelling of A3 is R1 and does not derive A3.
2. A map to Clifford or pure-spinor data is native only if its source objects are produced by a pre-existing or explicitly registered P7-native builder chain and the map is canonical/equivariant. Naming external data as CCDR data is not a map.
3. An external algebraic construction is not native merely because it can be represented in the repository.
4. A representation multiplicity, basis vector, invariant subspace, overlapping sector, orbit, or formal copy is not automatically an independent fermion field.
5. A chosen flux, degree, bundle, integer, charge convention, spin structure, or alignment is an input unless CCDR derives it.
6. Do not convert `TARGET_SHAPED` to `GENERIC` through adoption, wording, a new node name, or a reorganisation of the graph. Adoption is governance; it does not change mathematical provenance.
7. Do not call a full Standard Model derivation. The top-level status remains `SM NOT_DERIVED` unless every required structural and physical stage is actually proved.
8. Never silently promote a finite matrix result to a theorem on all dimensions, all complexes, all modules or all representations.
9. If an earlier result is corrected, add a versioned erratum with the old result, exact correction, evidence and affected dependencies. Do not edit immutable preregistrations in place.
10. Maintain the compact-stabiliser / complex-stabiliser distinction from S81: the S81 falsification of complex-stabiliser M3 does not falsify the separate compact common-stabiliser statement.

---

## 1. INPUT STATE, REPOSITORY PREFLIGHT AND PROVENANCE

### 1.1 Repository preflight

At execution, re-fetch the actual branch head, parent, tree and current contents. Do not copy a SHA from this prompt or an old report as the current head. Record:

- actual `HEAD`, parent(s), tree SHA, branch name and dirty/clean status;
- exact Java and Maven versions;
- current operation count and typed-graph version/counts;
- current task pointer and the exact Session 81 report/handoff/prompt blobs;
- whether the Session 81 bundle exists locally and whether its named refs resolve.

If the public branch is a squashed snapshot or lacks the Session 81 bundle ancestry, say so. Never fabricate parentage or claim the bundle was imported when it was not.

### 1.2 Session 81 baseline to carry forward

The following are Session 81 claims and mathematical baselines. Re-fetch the files and verify evidence before relying on any claim. The list is a guide to the expected state, not permission to repeat unverified telemetry.

**Top-level:** `SM NOT_DERIVED`; D-AX and D1 not reached; D-AX-1F and D1-1F conditional on A3 and the other declared assumptions; `0/54` physical N-gates. P7 STRUCT81 author gate blocked; extension rows conditional; NTS underdetermined; NTS + A3 blocked.

**Selection / annihilators:**

- For arbitrary complex pure spinors `x,y` of one chirality, S81 reports \(\dim(L_x\cap L_y)\in\{5,3,1\}\), with dimension 5 iff projective labels agree and \(B(x,y)=0\) iff the intersection dimension is at least 3. Re-prove or independently verify the full quantifiers; do not treat the finite conjugated-pair samples as the proof.
- Under A1, S81 reports CA-A3: A3 iff all non-degenerate edge annihilator 3-planes \(N_{vu}=L_x\cap L_q\) coincide. This is an equivalence/reformulation (R1), not a derivation of A3.
- The S81 claim M3 that all six \(\Sigma_{SM}\) types encode the same complex 3|2 split is `FALSIFIED`. Complex stabilisers of dimensions 30/30/24 encode N, M, or N+M according to rank. Separately, compact stabilisers of the six types coincide as the compact common stabiliser of dimension 14. Preserve that distinction.
- The full-W moment-curve plane countermodel has four non-degenerate edges, pairwise N-intersections of dimension 2, a common 2-plane, union rank 4; A1 and N-DIST hold while A3 fails. The N-planes form a pencil.
- Pin/Clifford fold realisations exist for all tested A1 edges, but the fold plane is not determined by the edge annihilator. Tested countermodels satisfy A1, N-DIST, X23a, X10, SP-3 and SP-9 while A3 fails.
- The S81 native fold→A0 scan was a scoped no-go over its registered catalogue and specified equivariant linear maps, not a universal impossibility theorem. Descent/holonomy remained blocked because no native N-field transport was registered.
- X-CLIFFOLD and DESCENT are R1-equivalent to A3 in the tested formulation; this does not change A3's `TARGET_SHAPED` status.

**D-STRAT:**

- S81 reduced the remainder to \(\operatorname{Stab}_{\mathbb C}([p])\)-orbits on \(\operatorname{Gr}(k,K_p/p)\), with \(K_p/p\simeq\Lambda^2\mathbb C^5\), dimension 10.
- The effective \(\mathfrak{gl}_5\) image has dimension 25; an abelian unipotent kernel of dimension 10 was reported to act trivially. Verify this for the exact representation and every k before using the reduction.
- Generic orbit dimensions reported for k=0,…,10 are `0,9,16,21,24,24,24,21,16,9,0`; k=5 is the generic locus with a continuous modulus candidate. The candidate is the j-invariant of the degree-five genus-one curve obtained by intersection with the decomposable-bivector/Pfaffian variety; separation of orbits is not proved.
- k=0,10 have one orbit; k=1,9 have decomposable and generic orbits. The special loci 2≤k≤8 remain unenumerated/blocked. k=2,8 are reported finite-orbit by Kronecker-type classification, but finite-orbit does not mean the complete list has been given.
- `P7.DSTRAT81` is scoped DERIVED; `P7.DSTRAT81_FULL` remains BLOCKED; special remainder remains OPEN.

**Family / index:**

- A finite graded index is fixed by the input graded multiplicity; finite matrices do not generate a new integer.
- A magnetised \(T^2\) line bundle of degree M has index M and can attain every integer; choosing M=3 inserts the desired integer. The scalar U(1) flux acts uniformly on W but has its own anomaly question.
- Lattice Wilson/overlap pilots are exact finite tests on their stated lattices, not a general admissibility/index theorem.
- CP1/O(k) yields one irreducible module, not three W copies. Gr(3,5) and OG(5,10) did not attain 3 in the registered degree range.
- The external Gresnigt Cl(10)-S3 construction was reproduced with a sign convention correction, but sectors are W⊕W*, chirality labels are imported, and orthonormalisation/inner-product compatibility is not established. It remains `MECHANISM_INSERTED`; AD-38 freezes it as an external line, not a native derivation.
- S6 is split into `S6.count`, `S6.completeW`, and `S6.align`. Count does not imply complete W; complete W does not imply aligned family symmetry.
- Under the earlier anomaly matrix, the five charged multiplicities equalise; the neutral singlet multiplicity remains separate. The scalar-U(1) anomaly must be analysed independently.

**S81 verification reported:** clean offline compile PASS; focused Maven 84/84 PASS; independent Python 12/12 PASS; Session81 verifier 18/18 PASS; full Maven `NOT_RUN_RESOURCE_LIMIT`; `CI_NOT_RUN`. Treat these as historical claims and re-run the relevant baseline/new checks. Do not report them as newly executed by Session 82.

### 1.3 Required input files

Fetch and inspect the actual available versions, not guessed filenames:

- `SESSION81_REPORT_T4831_PLUS.md`
- `SESSION81_HANDOFF.md`
- `docs/prompts/SESSION81_PROMPT_T4831-T5000.md`
- `docs/audit/STRUCTURAL_SM_DECISIVE_S81.md`
- `docs/audit/ANNIHILATOR_SELECTION_S81.md`
- `docs/audit/FAMILY_GENERATION_S81.md`
- `docs/audit/TASK4831_PLUS_PREMISE_CLASSES.json`
- `docs/audit/TASK4831_PLUS_TYPED_GRAPH.json`
- `docs/audit/STRUCTURAL_STRATIFICATION_S81.json`
- `docs/audit/TASK4831_PLUS_VERIFICATION_SUMMARY.json`
- the immutable S81 preregistration/decision files and all prior gate definitions needed to reproduce S80/S81.

If a path is absent, search the actual branch and record the actual path. Do not invent a file or silently substitute a similarly named file.

### 1.4 Git history / bundle

Verify `session81.bundle` if supplied: `git bundle verify`, `git bundle list-heads`, object resolution, parent chain and tree equality. Compare every path, blob, mode, symlink and submodule. If absent, record `BUNDLE_ABSENT`; if incomplete, list exact missing object IDs. Preserve source history. Never fabricate a merge parent. Retain executable modes and do not re-add `pax_global_header` or other archive metadata. Do not upload a squashed tree while claiming full bundle ancestry.

---

## 2. AUTHOR DECISIONS — FROZEN FOR SESSION 82

Treat these as the author’s binding scope decisions. Store them verbatim in a versioned machine-readable decision file and in the report.

- **AD-34 — MCDT endpoint: YES.** Session 82 must deliver the formal MCDT endpoint \(T_{nat}\cup P_{min}\vdash S_1\land\cdots\land S_{11}\), with every premise's status, necessity, independence and irreducibility classified inside a finite declared grammar. This is a structural/logical endpoint, not a claim that the Standard Model has been natively derived.
- **AD-35 — canonical pairing candidate: YES.** The A1 edge quotient pairing is a candidate. It is `NATIVE_EDGE_PAIRING` only if it is canonical, well-defined and equivariant, and its inputs originate in an actual registered P7-native builder/operation chain. It is not automatically `NATIVE_PATH_TRANSPORT`, `NATIVE_CONNECTION` or `NATIVE_HOLONOMY`.
- **AD-36 — θ-group methods: YES.** Use θ-group / exceptional Lie grading methods and code the orbit lists/normal forms. A θ-group method counts as a classification of the P7 remainder only after the exact P7 action is identified with the representation in question, or an explicit equivariant reduction/slice is proved.
- **AD-37 — anomaly/cobordism structure: YES.** Carry out the anomaly and cobordism classification. Do not assume a Spin-Z4 or Spin^Z4 structure merely because a centre contains an abstract Z4; identify the actual spacetime/gauge structure and prove the premise or leave it conditional.
- **AD-38 — external S3 line: FREEZE.** Freeze the external Cl(10)-S3/sedenion mechanism as `MECHANISM_INSERTED` / `TARGET_SHAPED`, adoption NONE. Reproduce it only as a historical/external comparison if needed for regression. Do not reopen it as a native candidate unless genuinely new native provenance is established independently of the frozen construction.
- **AD-39 — adoption packet: YES; adoption NOT YET.** Produce an adoption decision packet for every new candidate, but do not adopt any candidate in Session 82. Adoption is explicitly deferred. Do not change `TARGET_SHAPED` to `GENERIC` via the packet.

---

## 3. MATHEMATICAL TARGETS AND REQUIRED DEFINITIONS

### 3.1 T_nat — natural/predating premise set

Start with the Session 81 declared inventory, but classify every item rather than assuming its status:

\[
T_{nat}=\{\text{CCDR hard core}, A1, N\text{-DIST}, X23a, X10, SP\text{-}3, SP\text{-}9, \text{PR-NATSRC-3 candidates}, \text{verified predating texts}\}.
\]

`SP-3` and `SP-9` remain provisional. `PR-NATSRC-3` is the proposed successor inventory to `PR-NATSRC-2`, adding only the τ edge pairing, duality facts and θ-invariant facts that Session 82 actually proves. A mathematical statement proved during Session 82 is not automatically a predating/natural premise: keep *mathematical truth* and *historical/native primacy* as separate axes. For each candidate apply G1–G6 and R1–R5 individually. If a new candidate was first introduced after seeing the target, it cannot pass G6 in this session.

### 3.2 MCDT endpoint

The endpoint is the formal entailment

\[
T_{nat}\cup P_{min}\;\vdash\;S_1\land S_2\land\cdots\land S_{11}.
\]

Use the exact frozen definitions of S1–S11 from the existing gate/manifest. Do not invent, rename, weaken or silently rewrite the propositions. If any definition cannot be found or its provenance is ambiguous, record the exact missing source and block the affected row.

**S6 is a three-component target, not one undifferentiated proposition.** The machine-readable target must expose:

- `S6.count`: charged-family multiplicity m; the target comparator is m=3.
- `S6.completeW`: each counted family is a complete intended W module, including the required sectors, rather than W⊕W*, a partial module or an overlapping algebraic sector. Record the exact module isomorphism and neutral-singlet condition. `D0_EQ_M` / `X_TENSOR` evidence belongs here when applicable.
- `S6.align`: a common family symmetry acts diagonally through explicit inter-family alignment isomorphisms. `F_ALIGN` belongs here.

A proof of `S6.count` does not prove `S6.completeW` or `S6.align`; a proof of all three must not be collapsed to “three copies” without the module maps.

### 3.3 Finite selector grammar for PR-MINSEL-1

**The primary grammar is fixed for Session 82.** The earlier symbolic “degree d” was underspecified; do not leave it as a variable.

`G_min(3,1,3,2,12)` is defined by the tuple:

- **Polynomial/contraction degree:** `d ≤ 3` in the registered native tensors and invariant contractions.
- **Graph radius:** `r ≤ 1` around the selected vertex/star. No information from radius 2 or beyond is permitted in the primary grammar.
- **Quantified variables:** at most 3 vertex/edge variables per formula, with no more than 2 quantifier alternations. Quantifiers range only over the finite star/link supplied as input; the formula syntax remains finite and fixed.
- **Atomic signature:** the finite, preregistered list of native predicates and invariant operations frozen in `PR-MINSEL-82` before comparator evaluation. Include the declared hard-core predicates and only the S81/S82 native operation outputs whose provenance is verified. No SM labels, target ranks, `Σ_SM` membership, family count 3, measured constants, or target-derived constants may appear as atomic predicates.
- **Coefficients/constants:** no free real/complex coefficients and no data-fitted constants. Polynomial atoms use the exact canonical invariant basis and coefficient convention registered in `PR-MINSEL-82`; formula constants are only logical `TRUE/FALSE` and equality to values explicitly in the finite codomain of a registered operation.
- **Boolean syntax:** at most 12 logical nodes from `{AND, OR, NOT, IMPLIES}`; no user-defined predicates, recursion, unbounded formula macros or second-order quantification.
- **Output:** a selector is a formula in this grammar that selects one candidate orbit/line/stratum under a declared equivalence relation. Its truth table must be computed on the full enumerated finite orbit class, or proved symbolically on the stated infinite class.

The grammar is finite up to variable renaming and the registered finite codomains. Implement a grammar enumerator and canonical formula hash. If the atomic signature is not finite or its codomains are not fixed before comparator evaluation, the grammar is not finite and PR-MINSEL-1 is BLOCKED.

Report **sensitivity extensions** `d≤4`, `r≤2` only in a separate exploratory appendix. They do not alter the primary minimality claim and cannot be used to rescue a failed selector after comparator access.

### 3.4 Semantic implication, independence and irreducibility

Do not define irreducibility as “we did not find a shorter formula.” Use a semantic implication preorder on the declared class:

- `P ⇒ Q` iff every admissible native input structure in the declared universe satisfying P also satisfies Q.
- `P ≡ Q` iff `P ⇒ Q` and `Q ⇒ P` on that universe.
- `P` is strictly weaker than `Q` iff `Q ⇒ P` but not `P ⇒ Q`.

A premise p is **independent** of the other premises when the remaining premises do not entail p on the declared universe. Produce a witness/certificate when this is a finite class; otherwise prove it or mark it open/blocked.

A premise p is **necessary for the endpoint** when dropping p from the candidate package makes the target conjunction no longer follow; give a countermodel satisfying all other premises and violating at least one target component. A premise is **irreducible in G_min** only if no strictly weaker premise expressible in the same grammar can replace it while preserving the endpoint and the declared naturalness conditions. Quotient equivalent formulae before counting the antichain. Report necessity, independence, irreducibility and historical primacy as separate columns.

### 3.5 Pairing / transport ladder

Use four distinct status levels:

1. `NATIVE_EDGE_PAIRING`: a canonical, well-defined, equivariant perfect pairing on the two quotient spaces of an A1 edge, with input provenance traced to P7-native builders.
2. `NATIVE_PATH_TRANSPORT`: a canonical map between the relevant fibre at the end of one edge and the fibre at the start of the next, compatible with edge reversal and composition.
3. `NATIVE_CONNECTION`: a coherent assignment of transport satisfying the appropriate composition/locality/cocycle rules on the actual complex.
4. `NATIVE_HOLONOMY`: a well-defined loop transport/holonomy representation, independent of arbitrary choices and supported by the native connection.

A result at level 1 does not promote levels 2–4. Report exact obstructions for each missing level.

### 3.6 Spin-Z4 / Spin^Z4 anomaly convention

Do not conflate `Spin × Z4`, `Spin-Z4` (often written `Spin^{Z4}`), and a gauge group with a Z4 centre. First establish which structure group acts on spacetime fermions and whether the central identification with fermion parity is present.

For the standard `Spin-Z4` case with generator U satisfying \(U^2=(-1)^F\), Weyl charges ±i, and the convention \(\nu_4=n_+-n_-\pmod {16}\), the bordism group is reported as \(\Omega_5^{Spin-Z4}\cong\mathbb Z_{16}\). Reproduce/cite the theorem and verify that the actual CCDR structure meets its hypotheses before using it.

Under the illustrative all-`+i` convention, m copies of the 15 charged Standard Model Weyl states and d0 neutral-singlet Weyl states give

\[
\nu_4=15m+d_0\pmod {16}.
\]

Cancellation implies \(d_0\equiv m\pmod {16}\), not m=3 and not the exact equality d0=m. If fields have opposite Z4 charges, count them with the opposite sign. If the actual Z4 charge assignment differs, recompute from the actual representation. This congruence is conditional until the Spin-Z4 structure and charge assignment are established.

### 3.7 Exceptional Lie algebra / θ-group cross-check data

Independently verify root and grading calculations; do not hardcode the following as unquestionable expected output. Useful dimension cross-checks for standard gradings are:

- D5: `10,25,10`.
- E6: `5,20,28,20,5`.
- E7: `5,15,30,33,30,15,5`.
- E8: `4,10,20,30,40,40,30,20,10,4`.

For the E8 \(\mathbb Z/5\) grading discussed in the 2025 Göpel-varieties work, cross-check: \(\mathfrak g_0\simeq\mathfrak{sl}_5\oplus\mathfrak{sl}_5\) (dimension 48); each nonzero graded component has dimension 50; \(\mathfrak g_1\simeq\Lambda^2 A_5\otimes B_5\); Cartan subspace dimension 2; little Weyl group `G16`, order 600, invariant degrees 20 and 30. These are literature cross-checks, not proof that the P7 stabiliser action is this θ-representation.

Primary references to verify and cite in the report:

- Vinberg θ-groups / gradings and invariant theory: use a primary mathematical source and state the exact theorem used.
- E8 Z/5 grading and the `G16` little Weyl group: V. Benedetti, M. Bolognesi, D. Faenzi and L. Manivel, “Göpel Varieties” (July 2025 preprint), DOI `10.13140/RG.2.2.10128.52485`, `https://doi.org/10.13140/RG.2.2.10128.52485`. Re-fetch the source and verify the exact decomposition and theorem context before relying on it.
- Spin-Z4 anomaly: Shlomo S. Razamat and David Tong, “Gapped Chiral Fermions,” *Physical Review X* 11, 011063 (2021), DOI `10.1103/PhysRevX.11.011063`, `https://doi.org/10.1103/PhysRevX.11.011063`. Also verify the bordism-group computation in the primary cobordism/anomaly source cited by the repository’s prior audit; do not treat the PRX discussion alone as a proof of every bordism hypothesis.

---

## 4. TASK PLAN — EXACTLY 170 TASKS

Task blocks are sequentially allocated as follows. Some independent calculations inside Block B may be parallelised, but the dependency gates below are mandatory.

| Block | Tasks | Count | Focus |
|---|---:|---:|---|
| A | T5001–T5015 | 15 | Preflight, provenance, registries, preregistration |
| B | T5016–T5040 | 25 | Exceptional gradings, θ-groups, D-STRAT special orbits |
| C | T5041–T5060 | 20 | τ pairing, native provenance, path transport and connection |
| D | T5061–T5085 | 25 | Curie selector, independence, finite grammar and minimality |
| E | T5086–T5115 | 30 | Integer census, bundles, index, anomalies, S6, v17 pre-pass |
| F | T5116–T5135 | 20 | MCDT endpoint, antichains and irreducibility |
| G | T5136–T5155 | 20 | Final STRUCT82, P1/P7/P8/P9 integration and terminal theorem |
| H | T5156–T5170 | 15 | Maven, independent verification, bundle and delivery |
| **Total** | **T5001–T5170** | **170** | |

### Block A — preflight, provenance and finite registries (T5001–T5015)

- **T5001 — Branch and input snapshot.** Resolve the actual `ccdr-derivation-audit` HEAD, parents, tree, branch cleanliness, runtime versions, current task pointer and operation/graph counts. Store the snapshot in machine-readable form.
- **T5002 — Session 81 bundle verification.** Verify the supplied bundle and every named ref/object/parent. If absent or incomplete, record exact result and do not fake ancestry.
- **T5003 — Full tree reconciliation.** Compare public branch and bundle by path, blob, mode, symlink and submodule; explain every discrepancy and preserve an upload-hygiene manifest.
- **T5004 — S81 source audit.** Fetch the S81 prompt, report, handoff, decisive structural audit, annihilator selection audit, family generation audit, graph, premise classes, stratification and verification summary. Record exact blobs and paths.
- **T5005 — Baseline reproduction.** Reconstruct the S81 results that are prerequisites for S82: A1 pair theorem scope, CA-A3 equivalence, CA-Σ correction, plane countermodel, D-STRAT remainder, family/index outcomes and gate v16. Re-run focused tests where practical.
- **T5006 — Immutable evidence and errata.** Mark prior preregistrations immutable; create versioned errata for any correction. Verify G1–G6 and R1–R5 evidence rather than relying on summaries.
- **T5007 — AD-34…AD-39 decision file.** Store the exact author decisions, including AD-35's four-level pairing ladder, AD-38 freeze and AD-39 adoption-not-yet state.
- **T5008 — Native operation inventory.** Enumerate all current builders, registered operations, typed flow entry points, MathTool methods and extension/scenario registries relevant to P7, D-STRAT, τ and family index.
- **T5009 — Frozen S1–S11 source.** Find the exact authoritative definitions and provenance of each S1–S11 proposition and all S6 sub-obligations. Hash the source. Missing definitions block the relevant endpoint; do not rewrite them.
- **T5010 — T_nat inventory.** Produce the complete candidate list with source, date, G1–G6 vector, R1–R5 analysis, current status and whether it is mathematically proved, historically predating, both or neither.
- **T5011 — Finite selector signature.** Enumerate the finite primitive predicates, invariant operations, codomains and native input objects allowed by `G_min(3,1,3,2,12)`.
- **T5012 — Typed graph v17 schema.** Specify node and edge types for θ-gradings, orbit strata, τ edge pairing, path transport, connection, index bundles, Spin-Z4 structure, anomaly, S6 components and MCDT.
- **T5013 — Task/claim ledger.** Carry forward every S81 open/blocked/conditional item with its old ID, new S82 task ID, dependency and supersession relation.
- **T5014 — Regression and resource plan.** Identify focused Maven suites, exact finite verifiers, independent Python checks, expected runtime constraints and what cannot be executed in this session. No unsupported CI claim.
- **T5015 — S82 preregistration commit.** Commit the prompt, AD file, source manifest, frozen finite grammar, target definitions, task ledger and preregistration records before implementing new mathematical operations. No Java implementation in this preregistration commit.

### Block B — exceptional gradings, θ-groups and D-STRAT (T5016–T5040)

- **T5016 — Actual stabiliser representation.** Define the precise effective group, Lie algebra and representation acting on \(K_p/p\simeq\Lambda^2\mathbb C^5\). Verify the claimed trivial action of the 10-dimensional unipotent kernel for all k, not only sample points.
- **T5017 — Root-data engine.** Implement exact root systems, Weyl reflections, grading elements, root-space dimensions and Dynkin-diagram automorphism checks for D5, E6, E7 and E8.
- **T5018 — D5 grading census.** Independently enumerate relevant D5 gradings and verify the `10,25,10` dimension pattern and its hypotheses.
- **T5019 — E6 grading census.** Enumerate relevant E6 gradings and verify `5,20,28,20,5`; identify which are θ-gradings and which are not.
- **T5020 — E7 grading census.** Enumerate relevant E7 gradings and verify `5,15,30,33,30,15,5`.
- **T5021 — E8 grading census.** Enumerate relevant E8 gradings and verify `4,10,20,30,40,40,30,20,10,4`.
- **T5022 — E8 Z/5 θ-representation audit.** Verify the `sl5⊕sl5`, 50-dimensional graded pieces, \(\Lambda^2A_5\otimes B_5\), 2-dimensional Cartan subspace, `G16` order 600 and degrees 20/30 against the primary source and an independent calculation. Record the exact grading convention.
- **T5023 — Identify candidate θ-group equivalences.** For every proposed θ-group bridge to P7, exhibit the explicit grading, group isomorphism, representation intertwiner and invariant form; otherwise mark it as an analogy only.
- **T5024 — P7-to-θ slice map.** Search for an explicit equivariant embedding, quotient, slice or categorical reduction from the actual P7 stabiliser action to one of the verified θ-representations. Prove injectivity/surjectivity as needed; do not infer equivalence from matching dimensions.
- **T5025 — Cartan subspaces.** Compute Cartan subspaces for each valid candidate representation, prove their dimension and regularity scope, and determine which P7 orbit data they can encode.
- **T5026 — Little Weyl groups.** Compute little Weyl groups, invariant degrees and reflection structure for valid candidates; distinguish the little Weyl group from the full Weyl group and from the ambient stabiliser.
- **T5027 — Invariant-ring cross-check.** Compute exact invariant generators/relations for the relevant representation and independently compare with the literature; state whether the invariant ring separates closed orbits only or all orbits.
- **T5028 — Nilpotent-orbit theorem scope.** State the exact Vinberg/θ-group finiteness theorem used and what it classifies. Do not apply finite nilpotent-orbit results to all semisimple orbits without a valid reduction.
- **T5029 — Special locus k=2.** Enumerate all \(\operatorname{Stab}([p])\)-orbits on the actual special locus in \(\operatorname{Gr}(2,\Lambda^2\mathbb C^5)\); produce canonical normal forms, stabilisers, dimensions and closure relations.
- **T5030 — Special locus k=3.** Perform the corresponding exhaustive orbit/stratum classification for k=3.
- **T5031 — Special locus k=4.** Perform the corresponding exhaustive orbit/stratum classification for k=4.
- **T5032 — Special locus k=5.** Classify every special stratum, isolate the generic continuous modulus, determine whether the Pfaffian-intersection j-invariant separates the relevant orbits, and prove or refute completeness of that invariant.
- **T5033 — Special locus k=6.** Perform the corresponding exhaustive orbit/stratum classification for k=6.
- **T5034 — Special locus k=7.** Perform the corresponding exhaustive orbit/stratum classification for k=7.
- **T5035 — Special locus k=8.** Perform the corresponding exhaustive orbit/stratum classification for k=8; verify any duality with k=2 rather than assuming it.
- **T5036 — Kronecker finite-orbit cases.** For k=2 and k=8, if the action reduces to a Kronecker/matrix-pencil problem, list every canonical block type and prove the reduction covers the whole locus. A statement “finite orbits” without the list is incomplete.
- **T5037 — Orbit stabilisers and dimensions.** Compute exact stabiliser Lie algebras, orbit dimensions, component groups and degenerations for all representatives obtained in T5029–T5036.
- **T5038 — Completeness certificate.** Prove that the normal forms cover every point in the declared special loci. Use exact normal-form algorithms, invariant-theoretic arguments and closure stratification. Rational random samples are not a completeness proof.
- **T5039 — Comparator and six-strata isolation.** Recompute the six \(\Sigma_{SM}\) comparator types only after orbit classification is frozen. Preserve the distinction between complex stabiliser M3 (S81 FALSIFIED) and compact common stabiliser (separate statement).
- **T5040 — D-STRAT terminal.** Report scoped and full D-STRAT statuses separately; supply the exact remaining blocker if any special locus is not classified. Update the typed graph and structural stratification JSON.

### Block C — τ edge pairing, native provenance and transport (T5041–T5060)

- **T5041 — Define the A1 edge data.** Fix notation for two maximal isotropic 5-planes \(L_u,L_v\subset A_0\), the non-degenerate A1 edge intersection \(N_{uv}=L_u\cap L_v\) of dimension 3, the ambient bilinear form and quotient spaces.
- **T5042 — Left/right radical theorem.** Prove that the left and right radicals of the restricted pairing \(B|_{L_u\times L_v}\) are exactly N, using maximal isotropicity and the non-degenerate ambient form. State all hypotheses.
- **T5043 — Perfect quotient pairing.** Prove that \(\tau_{uv}: (L_u/N)\times(L_v/N)\to\mathbb C\), induced by B, is well-defined and perfect, with both quotient dimensions equal to 2.
- **T5044 — Equivariance and canonicity.** Prove Spin(10)-equivariance and independence from Witt-basis choices. Determine whether the form is symmetric, alternating or has a different induced symmetry after the correct dual identifications; do not guess the type.
- **T5045 — Reverse-edge duality.** Derive the exact relation between \(\tau_{uv}\) and \(\tau_{vu}\), including sign, transpose and dual-space conventions. Test edge reversal twice.
- **T5046 — Native builder provenance.** Trace every input `u,v,L_u,L_v,N` to registered P7-native builders and source operations. If any are externally supplied Clifford/spinor data, pairing status is conditional/external, not NATIVE.
- **T5047 — Registered edge-pairing operation.** Implement the canonical quotient pairing as a registered algebra operation and typed flow, with exact rational/algebraic carriers and kernel/perfectness certificates.
- **T5048 — Edge-pairing test matrix.** Test degenerate equal-label edges, B≠0 edges, A1 edges, rank-deficient cases, edge reversal, equivariance and mutation tests. Verify no invalid edge is silently coerced into the A1 type.
- **T5049 — Consecutive-edge fibre comparison.** At a path u→v→w, compare \(L_v/N_{uv}\) with \(L_v/N_{vw}\). Determine exact conditions under which they coincide or admit a canonical isomorphism. Do not assume they do.
- **T5050 — Transport candidate.** Search for a canonical map between the quotient fibres at v induced by native CCDR data. If it requires a choice of complement, basis, trivialisation or fold plane, record that dependence and do not call it canonical.
- **T5051 — Composition law.** Test/derive composition for two and three adjacent edges and show whether the resulting maps are independent of parenthesisation and intermediate choices.
- **T5052 — Duality obstruction.** Determine whether the natural edge pairing lands in a dual fibre rather than the same fibre; classify the obstruction to composing pairings into a transport map.
- **T5053 — Common-N special case.** Analyse the case where all edge N-planes coincide. Prove what this gives locally and separately whether it implies A3, descent or a vertex-level bundle. Do not infer A3 from a weaker common subspace without checking the exact dimension.
- **T5054 — Bundle construction.** Define any proposed vertex/edge bundle, transition functions and cocycle conditions. Prove that the construction is independent of local trivialisation.
- **T5055 — Holonomy and path dependence.** If a connection exists, compute loop transport and show path-independence only where proved. Otherwise record holonomy as undefined, not zero.
- **T5056 — Native catalogue scan.** Extend the registered catalogue scan for edge-pairing, path-transport and connection outputs. Report exact types and source provenance; do not infer registration from class names or documentation.
- **T5057 — Hard-core-compatible obstruction model.** Rebuild the S81 plane/two-line countermodels and search for a model where edge pairings exist but no canonical path transport exists. Verify the model against A1, N-DIST, X23a, X10, SP-3 and SP-9.
- **T5058 — Scoped transport no-go.** If no map exists, prove the strongest no-go over the actual registered catalogue/equivariant map class; list excluded operations and exact missing object. Do not claim universal impossibility.
- **T5059 — Four-level status matrix.** Assign independent verdicts to `NATIVE_EDGE_PAIRING`, `NATIVE_PATH_TRANSPORT`, `NATIVE_CONNECTION` and `NATIVE_HOLONOMY`; include canonicality, equivariance and provenance evidence.
- **T5060 — Pairing/transport terminal.** Close the AD-35 decision with a theorem or exact blocker. Explicitly state which earlier S81 blocked rows remain blocked and why; do not automatically unblock T4857/T4862/T4897/T4898/T4903/T4905/T4913/T4917 solely because T5043 succeeds.

### Block D — Curie selector, independence and minimal selector grammar (T5061–T5085)

- **T5061 — Freeze G_min.** Instantiate the primary finite grammar `G_min(3,1,3,2,12)` exactly as specified in §3.3. Hash the finite signature and grammar before looking at comparator outcomes.
- **T5062 — Grammar enumerator.** Implement a canonical enumerator that generates every legal formula up to variable renaming, removes syntactic duplicates and records a stable formula hash.
- **T5063 — Semantic equivalence quotient.** Compute/prove formula equivalence on the fully classified finite orbit/stratum universe; quotient equivalent selectors before ranking them.
- **T5064 — Candidate selector census.** Evaluate every grammar selector on the complete D-STRAT orbit table and record selected orbit(s), false positives, false negatives and invariance under the declared group action.
- **T5065 — Selector independence.** For every candidate selector, determine whether it is logically implied by the remaining T_nat predicates. Provide finite countermodels or symbolic proofs.
- **T5066 — Curie/stabiliser principle.** Formulate the exact Curie principle being proposed: symmetry, stabiliser, fixed-point or orbit-dimension statement. State the group, representation, subgroup and quantified objects.
- **T5067 — Curie implication proof.** Prove or refute whether the exact Curie principle selects a unique line/stratum on the whole declared P7 universe. Matching a known stabiliser is not enough; prove uniqueness and comparator independence.
- **T5068 — Curie countermodels.** Search all previously established countermodels and newly enumerated D-STRAT strata for structures satisfying the Curie premises but violating the claimed selector conclusion.
- **T5069 — Invariant-ring selector basis.** Identify the exact invariant polynomials/contractions of degree ≤3 available from native tensors. Prove the basis is complete for the permitted degree and list relations.
- **T5070 — Selector under refinement.** Evaluate each selector under admissible local refinement/subdivision rules. Distinguish invariant selectors from selectors that change under the three S81 refinement rules.
- **T5071 — Selector under asynchronous patching.** Test selector consistency under asynchronous local events and independent patch refinements. No global synchronisation assumption may be silently introduced.
- **T5072 — Selector locality.** Prove each selector reads only radius-1 native data; reject any formula that reads nonlocal graph information or target comparator membership.
- **T5073 — Selector portability.** Apply G1–G6 to each apparent selector theorem. Record whether it predates the target, has a uniform choice rule and survives counterfactual changes of comparator.
- **T5074 — A3 independence.** Determine whether A3 is independent of T_nat within G_min. Produce a finite/symbolic model satisfying all other T_nat assumptions and violating A3, or prove no such model exists within the declared class.
- **T5075 — N-DIST independence.** Repeat the independence test for N-DIST.
- **T5076 — X23a independence.** Repeat the independence test for X23a.
- **T5077 — X10 independence.** Repeat the independence test for X10.
- **T5078 — SP-3 / SP-9 independence.** Test SP-3 and SP-9 separately; do not merge them into one opaque premise.
- **T5079 — Necessary-premise deletion tests.** For each premise in every minimal candidate package, delete it and seek an admissible countermodel to the full S1–S11 target.
- **T5080 — Weaker-replacement tests.** For each alleged irreducible premise, enumerate all strictly weaker formulas in G_min and test whether any can replace it without losing entailment or historical admissibility.
- **T5081 — Minimal antichains.** Compute the minimal premise antichains modulo semantic equivalence and implication. Report antichain members, cardinalities and coverage of S1–S11 components.
- **T5082 — Grammar sensitivity.** Repeat only as an explicitly separate sensitivity study at `d≤4` and/or `r≤2`. Report newly appearing selectors; do not retrofit them into the primary d≤3/r≤1 claim.
- **T5083 — Selector target firewall.** Verify selector generation did not read `Σ_SM`, rank labels, family multiplicity 3, Standard Model charges, physical constants or target membership. Provide an executable audit.
- **T5084 — Selector theorem terminal.** State whether any generic selector exists in the frozen grammar. If not, return the exact scoped no-go/underdetermination and the smallest demonstrated countermodel.
- **T5085 — Minimality ledger.** Emit the premise-to-target matrix with separate columns for entailment, independence, necessity, irreducibility, G1–G6, R1–R5 and adoption. Preserve `TARGET_SHAPED` where required.

### Block E — family integer census, bundles, index, anomalies and v17 pre-pass (T5086–T5115)

- **T5086 — Family mechanism inventory.** Enumerate every existing native, conditional, external and inserted source of multiplicity. Include finite graded multiplicity, T² flux, scalar U(1), lattice index, CP1/O(k), Gr(3,5), OG(5,10), S3 and any genuinely new native construction.
- **T5087 — Integer-source theorem.** Prove that a finite graded index equals the input graded multiplicity under the exact assumptions. Identify every mechanism that can change the integer and whether it inserts an input.
- **T5088 — τ-associated bundle candidate.** Determine whether the edge pairing from Block C assembles into a globally defined rank-2 quotient bundle or dual bundle on the native complex. Prove gluing/cocycle conditions; otherwise give an exact obstruction.
- **T5089 — Native compact internal space.** Search for a compact internal space \(X_F\) constructed from native CCDR data, without inserting its topology, dimension or bundle degree. State whether it exists in the current registered architecture.
- **T5090 — Bundle and K-theory classification.** Classify the allowed line/vector bundles and K-theory/index classes on the actual candidate \(X_F\). If \(X_F\) is not natively defined, keep this conditional and do not select a convenient space.
- **T5091 — Index theorem hypotheses.** State the precise index theorem, operator, bundle, connection, orientation/spin structure, compactness and regularity conditions. Separate continuum theorem hypotheses from finite-lattice tests.
- **T5092 — Exact index census.** Compute the attainable index set for every admissible native bundle/geometry in the declared class. Provide the proof or complete finite classification; compare the set with all integers and with 3 only after the census is frozen.
- **T5093 — Lattice index/spectral flow.** Reproduce the Wilson/overlap pilots and test admissibility conditions exactly. Do not extrapolate from a finite lattice to arbitrary CCDR simplicial complexes without the relevant theorem.
- **T5094 — Spin-Z4 structure identification.** Determine whether the actual theory has Spin×Z4, Spin-Z4/Spin^Z4, or a different structure. Prove the central identification with fermion parity if claimed; do not infer it from a Z4 centre alone.
- **T5095 — Spin-Z4 bordism theorem.** Verify the applicable bordism group \(\Omega_5\) and its generator from a primary source, state conventions and assumptions, and provide an independent check if feasible.
- **T5096 — Weyl Z4 charge assignment.** Derive the Z4 charges of all Weyl components from the actual representation. Tabulate `+i`, `-i`, neutral and any other charges; do not choose all `+i` merely to obtain a desired congruence.
- **T5097 — Mod-16 anomaly formula.** Compute \(\nu_4\) with the correct sign conventions. Under the illustrative all-`+i` convention verify \(15m+d_0\pmod{16}\); for mixed charges compute the actual signed sum.
- **T5098 — Anomaly solution set.** Determine all allowed pairs `(m,d0)` satisfying the anomaly condition. Explicitly state that the illustrative congruence gives `d0 ≡ m (mod 16)` and does not force m=3 or exact d0=m.
- **T5099 — Gauge and gravitational anomalies.** Recompute perturbative gauge, mixed, cubic and gravitational anomaly conditions per copy and per family, including the scalar-U(1) anomaly identified in S81.
- **T5100 — Witten SU(2) anomaly.** Verify the number/parity of SU(2) doublets per family and for the complete multiplet, with exact representation content.
- **T5101 — Irreducibility of family sectors.** Prove the proposed copies are mutually inequivalent/independent irreducible modules under the full registered algebra, or give the exact decomposition (including W⊕W* where relevant).
- **T5102 — Fermion-field criterion.** Define an independent fermionic field operationally in the project: independent Hilbert/module sector, correct chirality, non-degenerate inner product, gauge action and locality. Test every candidate against all criteria.
- **T5103 — Neutral singlet and Majorana channel.** Recompute the neutral sector, radical and mass-bilinear rank under the exact hypotheses. Separate the neutral multiplicity d0 from the charged family count m.
- **T5104 — S6.count.** Determine the source and status of charged multiplicity m, its complete attainable set, and whether m=3 is derived or inserted.
- **T5105 — S6.completeW.** Determine whether every counted family is a complete W. Require an explicit module isomorphism and account for neutral singlets, conjugate modules and omitted sectors. Do not use the S3 W⊕W* result as proof of complete W.
- **T5106 — S6.align.** Determine whether a diagonal family group acts after explicit alignment maps are constructed. Keep `F_ALIGN` separate from count and completeW.
- **T5107 — D0_EQ_M and X_TENSOR.** Test the exact hypotheses and provenance of `D0_EQ_M` and `X_TENSOR`; establish which S6 component(s) they support and whether they are native or target-shaped.
- **T5108 — Family integer independence.** Build countermodels or proofs showing whether m can vary while T_nat and other structural data remain fixed. Do not infer a unique integer from anomaly cancellation alone.
- **T5109 — Flux insertion audit.** For T² and scalar U(1) flux candidates, list the input degree/flux, the full attainable set and all anomaly conditions. Classify the integer as chosen/input unless derived.
- **T5110 — Candidate mechanism status matrix.** Record each family mechanism as native, conditional, inserted, mechanism-fails, scoped no-go or blocked. Do not reopen the frozen S3 line as a native route.
- **T5111 — PR-NATSRC-3.** Produce the successor source inventory with τ, duality and θ-invariant results, but admit each item only if canonicality, native provenance, predating status and G1–G6 all pass. Mathematical proof alone does not establish primacy.
- **T5112 — Family and anomaly typed operations.** Register all newly proved operations through the existing builders and MathTool. Type the index, bundle, anomaly and S6 results; include invalid-input and sign-convention tests.
- **T5113 — AD-38 freeze audit.** Verify the external Cl(10)-S3/sedenion line remains `MECHANISM_INSERTED` / `TARGET_SHAPED`, adoption NONE. Only a separately sourced native construction could alter a different node; it cannot rewrite this frozen evidence.
- **T5114 — Adoption packet preparation.** Prepare a non-adopting dossier for each new mathematically valid candidate: exact theorem, source provenance, assumptions, independent checks, failure modes, status, G1–G6/R1–R5 and adoption recommendation field set to `NOT_YET`.
- **T5115 — STRUCT82 pre-pass / gate v17 freeze.** After Blocks B–E are complete, build a **provisional pre-pass** of STRUCT82/gate v17 from the verified v16 baseline plus new B–E evidence. Freeze its graph hash and target vector for MCDT. This pre-pass is not the final Block G STRUCT82 and does not depend on Block G. If a B–E result is missing, encode it as blocked/conditional in the pre-pass; do not invent completion.

### Block F — MCDT endpoint and minimal premise package (T5116–T5135)

**Dependency correction:** Block F consumes the v17 pre-pass frozen by T5115. It must not depend on final STRUCT82 from Block G (T5136 onward). The old circular reference is removed.

- **T5116 — MCDT endpoint contract.** Formalise \(T_{nat}\cup P_{min}\vdash\bigwedge_{i=1}^{11}S_i\) using the exact S1–S11 definitions and the separate S6 target vector. State that this is not D-AX, D1 or a native SM derivation.
- **T5117 — MCDT universe.** Freeze the admissible model/universe class and its relationship to the v17 pre-pass. State which components are finite, algebraic-symbolic or open-ended.
- **T5118 — Premise universe enumeration.** Enumerate all T_nat candidates and all formulae in the frozen G_min grammar that can act as P_min members. Use canonical hashes and semantic equivalence quotient.
- **T5119 — Entailment engine.** Implement/prove the semantic implication preorder on the finite declared class, with certificate support. For infinite classes, require symbolic proof or an exact blocker; do not infer entailment from sampled inputs.
- **T5120 — Target dependency matrix.** Compute which premises entail which S_i components, including S6.count, S6.completeW and S6.align independently.
- **T5121 — Candidate premise packages.** Enumerate candidate P_min packages and test sufficiency for the full target conjunction. Record failed packages and the first counterexample.
- **T5122 — Necessity of every selected premise.** Delete each premise from each sufficient package and produce an admissible countermodel or proof that the deletion still suffices (in which case the premise is not necessary).
- **T5123 — Independence of every selected premise.** Prove or refute independence from the remaining package using semantic countermodels, not syntactic non-duplication.
- **T5124 — Irreducibility under weaker replacement.** Search the entire finite G_min grammar for strictly weaker replacements. Prove no replacement preserves the endpoint and required provenance, or report the replacement and shrink P_min.
- **T5125 — Minimality antichain.** Compute all minimal packages modulo equivalence and implication. Demonstrate no package strictly dominates another under the declared order.
- **T5126 — T_nat primacy audit.** For every member of T_nat, apply G1–G6 and R1–R5; distinguish predating source, mathematically established fact, target-shaped premise and newly introduced S82 lemma.
- **T5127 — Countermodel coverage.** Test S81 plane/two-line countermodels and every new D-STRAT orbit representative against the candidate premises. Add exact countermodels wherever an alleged implication fails.
- **T5128 — S1–S5 endpoint proof.** Give proof/certificate for S1–S5 separately, with exact assumptions and dependency subgraph.
- **T5129 — S6.count endpoint proof.** Prove or block the charged multiplicity target; a chosen integer/flux is `INSERTED`, not derived.
- **T5130 — S6.completeW endpoint proof.** Prove or block full-W module completeness, including the neutral sector and exclusion of W⊕W* substitutions.
- **T5131 — S6.align endpoint proof.** Prove or block diagonal family alignment with explicit intertwiners and group action.
- **T5132 — S7–S11 endpoint proof.** Prove/certify S7–S11 separately; retain exact conditional assumptions and no-go scopes.
- **T5133 — MCDT proof certificate.** Emit a machine-readable dependency proof from T_nat and P_min to every S1–S11 component, with premise provenance, proof status and countermodel references.
- **T5134 — MCDT irreducibility terminal.** State whether each selected premise is independent, necessary and irreducible in G_min. If any condition fails, shrink/reclassify the package; do not call it minimal.
- **T5135 — MCDT endpoint verdict.** Deliver the exact result under AD-34: proved formal endpoint, conditional endpoint, or blocked/underdetermined with exact reason. State prominently that even a proved MCDT package is not a native SM derivation and does not advance N-gates.

### Block G — final STRUCT82, branch integration and structural theorem (T5136–T5155)

- **T5136 — Final gate v17 construction.** Rebuild final v17 from the frozen v16 baseline and all verified S82 evidence, including Blocks F/MCDT. Do not copy the T5115 pre-pass without incorporating F results.
- **T5137 — Gate v16 regression.** Prove that all pre-S82 rows retain their prior status unless an explicit versioned correction is supported. List every changed node and the exact evidence causing it.
- **T5138 — STRUCT82 mode matrix.** Compute Author / all extensions / none modes and compare them against the frozen S81 baseline. Report componentwise deltas, not only aggregate counts.
- **T5139 — P7 D-AX assessment.** Recompute D-AX with the updated selection, family and D-STRAT statuses. Do not pass through target-shaped premises as generic.
- **T5140 — P7 D-AX-1F assessment.** Recompute the one-family conditional theorem and list its exact irreducible premises.
- **T5141 — P7 D1 and D1-1F assessment.** Recompute both separately; do not promote D-AX to D1 without the missing dynamical/physical content.
- **T5142 — P7 full D-STRAT gate.** State whether the special loci 2≤k≤8 are now completely classified. A scoped theorem may remain DERIVED while full D-STRAT is BLOCKED.
- **T5143 — P1 CDT correspondence.** Identify exactly which P7 structural results transfer to P1 CDT through a proved map. No transfer by analogy or shared terminology.
- **T5144 — P1 one-dimension-at-a-time consistency.** Audit all new constructions against the local asynchronous one-dimension-at-a-time hard core. Reject any construction requiring simultaneous dimensional collapse unless it is explicitly outside the hard-core claim and separately labelled.
- **T5145 — P1 native algebra route.** Update the P1 CDT–DA/O route using only registered builders, operations and proved correspondences. Keep its remaining continuum/EWSB/Higgs gaps explicit.
- **T5146 — P8 CST correspondence.** Determine which P7/P1 results transfer to CST. Require an explicit CST map and preserve CST's independent/swappable status.
- **T5147 — P9 CFS correspondence.** Determine which results transfer to CFS. Require an explicit CFS map and preserve CFS's independent/swappable status.
- **T5148 — Cross-branch common-core audit.** Compare shared assumptions and identify any regression or incompatible branch premise. Do not average or merge branch-specific statuses.
- **T5149 — P7 selection terminal theorem.** State the strongest selection theorem: native, conditional, R1-relabelling only, scoped countermodel or underdetermined. Preserve A3's status unless a genuine native proof passes provenance and G1–G6.
- **T5150 — P7 family terminal theorem.** State the strongest family theorem with separate `S6.count`, `S6.completeW`, `S6.align`, neutral singlet and anomaly results. Identify exactly what remains inserted or conditional.
- **T5151 — D-STRAT / θ-group terminal theorem.** State the full classification result and exact coverage; distinguish θ-method success on an auxiliary representation from a proved classification of the actual P7 action.
- **T5152 — Structural SM terminal matrix.** For S1–S11, show native/conditional/target-shaped/blocked/underdetermined status and dependencies. Do not declare SM DERIVED unless the actual defined endpoint is met.
- **T5153 — Physical-gate firewall.** Keep `0/54` N-gates unless the relevant physical predictions have actually been tested. No algebraic theorem alone changes physical gate counts.
- **T5154 — Final typed graph and machine-readable exports.** Export the final task premise classes, graph v17, stratification, D-STRAT, selector, τ ladder, family/anomaly, MCDT and STRUCT82 results with stable schema/version/hash.
- **T5155 — Final structural report.** Write the terminal structural theorem, what it proves, what it does not prove, exact blockers, all branch deltas, and the next task pointer T5171.

### Block H — verification, reproducibility and delivery (T5156–T5170)

- **T5156 — Clean compile.** Run the clean offline Maven compile using the repository's documented command. Record exact exit code, versions, duration and warnings.
- **T5157 — Focused Maven tests.** Run all relevant existing and new focused suites. Report passed/failed/errors/skipped separately and attach Surefire reports.
- **T5158 — Independent finite checks.** Run independent exact Python or other permitted verifiers for the θ-gradings, orbit representatives, invariant degrees, τ identities, anomaly congruence and MCDT finite universe. Record inputs and scripts.
- **T5159 — Session82 verifier.** Implement and run `tools/session82/verify_session82.py` (or the exact project naming convention) with bundle, manifest, graph, status and test-summary validation.
- **T5160 — Mutation tests.** Mutate a premise, selector, edge orientation, pairing kernel, orbit representative, anomaly charge and S6 component to confirm the verifier fails when it should.
- **T5161 — Type/graph validation.** Validate every operation and typed edge against the schema; require zero graph violations or list every unresolved violation.
- **T5162 — No-hardcode/source audit.** Inspect production code for embedded SM matrices, target constants, desired multiplicity, comparator membership or hidden bypasses. Report exact file/line findings.
- **T5163 — Full Maven suite.** Run the full Maven suite if resources permit. If not, state `NOT_RUN_RESOURCE_LIMIT` and the exact limiting constraint; never claim pass.
- **T5164 — CI status.** Query/record actual CI. If the agent cannot launch CI, state `CI_NOT_RUN`; do not infer CI success from local tests.
- **T5165 — Operation and graph telemetry.** Record before/after operation count, graph nodes/edges, task count, focused suite totals, independent checks and runtime. Explain the source of every delta.
- **T5166 — Reproduction script.** Provide an exact command sequence from a clean checkout to rebuild graph, run verifiers and reproduce reports. No hidden local-only state.
- **T5167 — Evidence manifest and hashes.** Hash prompt, author decisions, preregistrations, report, handoff, source references, JSON outputs, test reports and bundle.
- **T5168 — Bundle/history delivery.** Create a full Git bundle with named refs and verified parents, plus any fallback archive/patch required by project practice. Verify the bundle after creation.
- **T5169 — Handoff and adoption packet.** Write the Session 82 handoff and non-adopting adoption packet. State AD-39 adoption `NOT_YET`, AD-38 frozen, full-suite/CI limitations and exact next task.
- **T5170 — Independent final audit.** Run a final check that exactly 170 tasks T5001–T5170 are present, all critical tasks are closed or exactly blocked, all statuses match evidence, no circular dependency remains, and no unsupported SM-derived claim appears. Sign the final report with actual HEAD/tree/hash.

---

## 5. DEPENDENCY ORDER — CIRCULARITY REMOVED

The mandatory dependency order is:

1. **Block A** freezes inputs, S1–S11 definitions, T_nat inventory, finite grammar and preregistration.
2. **Block B** runs in parallel with early independent parts of Block C, but the final D-STRAT orbit tables are required by selector tasks in Block D.
3. **Block C** proves the edge pairing independently. Transport/connection tasks may be blocked even if the edge pairing succeeds.
4. **Block D** consumes the completed Block B orbit universe and Block C's proved facts; it may not use the final comparator as an input.
5. **Block E** consumes B–D results, completes index/anomaly/S6 analysis and then T5115 freezes a provisional v17 pre-pass.
6. **Block F** consumes T5115. It does **not** depend on final STRUCT82.
7. **Block G** performs final STRUCT82/gate v17 only after Block F completes.
8. **Block H** verifies the integrated outputs.

**Explicit correction to the previous plan:** any old instruction making T5116 depend on `STRUCT82` generated in Block G is circular and is superseded. T5115 creates the only pre-pass needed by MCDT. Block G creates the final STRUCT82.

Parallelism is permitted only where there is no data dependency. Record the dependency DAG in JSON and validate it for cycles.

---

## 6. REQUIRED IMPLEMENTATION AND DATA MODEL

### 6.1 Registered operations

Implement only after the mathematical object is specified. Expected operation families include (names may follow the repository's established naming convention):

- exact root/grading and θ-representation construction;
- orbit representative, stabiliser, invariant and closure computation;
- τ edge quotient pairing and reversal;
- optional path transport, connection and holonomy only if each is separately proved;
- finite selector grammar enumeration and semantic comparison;
- bundle/index and anomaly computations;
- S6 component checks;
- MCDT entailment, necessity, independence and irreducibility certificates;
- gate v17 and STRUCT82 evaluation.

Every operation must declare exact input/output types, field/carrier, invariants, failure modes and provenance. Use the existing extension register and scenario matrix. No parallel engine.

### 6.2 Mathematical certificates

Each computer-assisted theorem must emit a certificate with:

- exact finite universe / generators / representatives;
- canonical normal form and equivalence relation;
- exhaustive coverage argument;
- exact arithmetic carrier and all tolerances if any;
- proof/checker version and content hash;
- independent verification route;
- explicit statement of what the certificate does not cover.

Do not call random rational samples an exhaustive certificate. Do not call numerical rank or floating-point equality an exact theorem.

### 6.3 Source and literature discipline

For every external theorem, record the exact source, version/date, theorem/proposition number, hypotheses, conclusion and the exact way it applies. Re-fetch literature where publication details may have changed. Prefer primary sources. Do not cite a search snippet as a proof. Avoid using secondary summaries to strengthen the theorem beyond the primary source.

---

## 7. REQUIRED OUTPUT FILES

Create or update the following files using the repository's established naming and evidence conventions. If a canonical path already exists, preserve it and add versioned content rather than creating duplicate parallel truth sources.

1. `SESSION82_REPORT_T5001_PLUS.md`
2. `SESSION82_HANDOFF.md`
3. `docs/prompts/SESSION82_PROMPT_T5001-T5170.md`
4. `docs/audit/AUTHOR_DECISIONS_S82.json`
5. `docs/audit/STRUCTURAL_SM_DECISIVE_S82.md`
6. `docs/audit/DSTRAT_THETA_GROUPS_S82.md`
7. `docs/audit/ANNIHILATOR_TRANSPORT_S82.md`
8. `docs/audit/MINIMAL_SELECTOR_S82.md`
9. `docs/audit/FAMILY_INDEX_ANOMALY_S82.md`
10. `docs/audit/MCDT_ENDPOINT_S82.md`
11. `docs/audit/TASK5001_PLUS_PREMISE_CLASSES.json`
12. `docs/audit/TASK5001_PLUS_TYPED_GRAPH.json`
13. `docs/audit/STRUCTURAL_STRATIFICATION_S82.json`
14. `docs/audit/TASK5001_PLUS_VERIFICATION_SUMMARY.json`
15. `docs/audit/evidence/session82/` containing source extracts, theorem certificates, exact test outputs, hashes and manifests.
16. `tools/session82/` containing verifier and independent finite checkers, following established project conventions.

### 7.1 Required report tables

The terminal report must include:

- task-by-task verdict T5001–T5170;
- theorem statement / assumptions / proof scope / implementation / test evidence;
- D-STRAT classification by k and representative, including all special orbits or the exact remaining blocker;
- θ-group candidates, exact representation maps and whether they truly classify the P7 action;
- τ status ladder: edge pairing / path transport / connection / holonomy;
- finite G_min definition, formula count, selector truth table and minimal antichains;
- separate necessity, independence, irreducibility and G1–G6/R1–R5 tables;
- full index attainable set and source of every integer;
- Spin-Z4 structure, charge assignments, bordism assumptions and anomaly result;
- S6.count / S6.completeW / S6.align separately;
- MCDT proof/dependency certificate and exact status;
- P1/P7/P8/P9 transfer matrix;
- gate v16→v17 delta table;
- verification table with compile, focused Maven, Python, verifier, full Maven and CI statuses;
- operation count, graph node/edge count, runtime and reproducibility commands;
- next task pointer T5171.

### 7.2 Handoff first line

The first line of `SESSION82_HANDOFF.md` must state the exact bundle/history outcome, e.g. **“Push session82.bundle history, not a squashed tree.”** Use that wording only if the bundle was actually created and verified; otherwise state the actual blocker in the first line. Do not make a false delivery claim.

---

## 8. TERMINAL ACCEPTANCE CRITERIA

Session 82 is complete only when:

1. Exactly 170 task IDs T5001–T5170 exist, with no duplicates or gaps.
2. The S81 baseline and all required source hashes are recorded.
3. Every critical task has a complete proof or a strongest scoped result plus an exact blocker; no critical task remains vaguely `PARTIALLY_PROVEN`.
4. Every θ-group claim is tied to an explicit grading/representation map or labelled analogy only.
5. Special D-STRAT coverage is complete or the unclassified loci and exact mathematical obstacle are stated.
6. Edge pairing, path transport, connection and holonomy are independently classified.
7. The primary selector grammar is finite and frozen at d≤3, radius≤1, at most three quantified variables, at most two quantifier alternations and formula size≤12; minimality is semantic, not merely syntactic.
8. S1–S11 are the exact frozen target propositions; S6's three components are separate in code, graph and report.
9. The MCDT endpoint's premises are tested for sufficiency, necessity, independence and irreducibility in G_min; any unmet property blocks the “minimal” claim.
10. Spin-Z4 structure is proved or conditional, not assumed; the mod-16 anomaly calculation uses actual charges and correct signs.
11. The family multiplicity source is explicit; no integer is presented as derived if it is selected as input.
12. AD-38 external S3 remains frozen and non-native; AD-39 adoption remains `NOT_YET`.
13. No P1/P8/P9 status is imported from P7 without an explicit proof map.
14. No physical N-gate is advanced merely by structural algebra; preserve 0/54 unless real physical tests justify a change.
15. Maven and independent verification results are exact and reproducible; full suite/CI limitations are honestly labelled.
16. Git bundle, ancestry, tree and upload manifest are verified, or the exact failure is reported.
17. Final top-level status is honest. Unless all required derivation gates are genuinely satisfied, keep `SM NOT_DERIVED`.

---

## 9. FINAL RESPONSE FORMAT FROM OPUS

Return, in this order:

1. **Executive verdict:** what was genuinely proved, what was falsified, what remains conditional/blocked; never headline a conjecture as a derivation.
2. **Task ledger:** all 170 IDs with final status; group compactly by block but include every ID.
3. **Mathematical results:** D-STRAT/θ, τ pairing/transport, selector/minimality, index/anomaly, MCDT and S6.
4. **Native-vs-external table:** explicit provenance and adoption state for every candidate.
5. **Gate and branch matrix:** P1/P7/P8/P9, D-AX/D1, STRUCT82 and 0/54 N-gates.
6. **Verification telemetry:** exact Maven/Python/verifier/full-suite/CI outputs.
7. **Git delivery:** HEAD/tree, commits, bundle refs and reproducibility commands.
8. **Exact next tasks:** T5171 onward, ordered by mathematical dependency.

Do not state that the task is complete merely because files were written. Completion requires the mathematical, implementation, verification and provenance criteria above.

**END OF SESSION 82 PROMPT — T5001–T5170 (170 TASKS).**
