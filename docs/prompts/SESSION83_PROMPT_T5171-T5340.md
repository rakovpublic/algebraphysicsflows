# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW

# SESSION 83 — 170-TASK DECISIVE STRUCTURAL PROGRAMME
## STRUCTURAL SM THEOREM (SST-83): CASCADE-HISTORY SELECTION, COMPLETE PREMISE LEDGER, FAMILY-INTEGER IRREDUCIBILITY AND D-STRAT CLOSURE

**Allocation:** T5171–T5340, exactly 170 tasks.  
**Mode:** structural/algebraic, implementation-first, theorem-or-exact-blocker.  
**Programme date:** 17 December 2026.  
**Execution snapshot:** refresh at execution; the repository snapshot observed during prompt preparation is dated 18 December 2026 in Europe/Kyiv.  
**Repository:** https://github.com/rakovpublic/algebraphysicsflows  
**Branch:** `ccdr-derivation-audit`  
**Task pointer:** T5171.  
**Primary scope:** P7 structural endpoint, with P1/P8/P9 integration and branch-specific transfer checks.  
**P2–P6:** frozen except for a demonstrated shared regression.

---

# 0. MISSION AND NON-NEGOTIABLE RULES

Session 82 left the structural Standard Model derivation at a conditional endpoint. Two principal unresolved residues remain:

1. The one-line star selector A3.
2. The exact family integer, especially the assertion that the number of independent, complete, chirality-correct W carriers is exactly three.

Session 82 also left unresolved or incorrectly stated several audit-sensitive claims:

- The reported τ holonomy \(-1\) was a cross-ratio for one harmonic configuration, not a universal holonomy theorem.
- The STRUCT82 D-STRAT column returned the status of `P7.DSTRAT82` for every path.
- The S82 \(G_{\min}\) irreducibility claim was made on a seven-model universe whose 128 realised extensions define all \(2^7\) subsets.
- The S82 selector grammar contains atoms such as `NEQ3` and `TCOMP` that may already express the A3 common-annihilator condition under A1. Their semantic aliasing must be explicitly audited.
- The S82 `weaker`-extension test contains an impossible pair of bitmask conditions and therefore cannot support the claimed irreducibility result.
- The S82 \(P_{\min}\) analysis was not fully quotiented by R1 equivalence.
- “NTS” is not synonymous with “native”; the S82 MCDT universe included GENERIC premises.
- The Spin–Z4 relation proves a congruence, not \(d_0=m\).
- The S82 family-count census did not construct three independent, complete, chirality-correct W carriers.

Session 83 must deliver the strongest defensible structural theorem and its certificates. It must not be designed to force a positive result.

The terminal objective is the **Structural SM Theorem SST-83**, in one of the following two forms, provided the relevant certificates actually exist.

### SST-83(a) — native selection, with the family residue retained

\[
HC\cup T_{\mathrm{pre}}\cup\Lambda_{\mathrm{gen}}\cup[FAM]
\;\vdash\;
S1\land S2\land\cdots\land S11.
\]

This form is admissible only if the cascade-history route derives A3 from the verified predating hard-core text through a canonical, equivariant native dictionary. In this form, [SEL] is not an independent premise class because A3 has been derived.

### SST-83(b) — two-residue structural theorem

\[
HC\cup T_{\mathrm{pre}}\cup\Lambda_{\mathrm{gen}}
\cup[SEL]\cup[FAM]
\;\vdash\;
S1\land S2\land\cdots\land S11.
\]

This form is admissible only if [SEL] and [FAM] are each:

- independent of the remaining premises on a certified universe;
- necessary, meaning every sufficient package contains a member of the relevant R1 class;
- irreducible in a frozen grammar on a universe with a verified non-triviality certificate.

Every member of \(\Lambda_{\mathrm{gen}}\) must be classified as one of:

- `DERIVED_FROM_HC`;
- `INDEPENDENT[U]`;
- `ELIMINABLE`;
- `BLOCKED_WITH_EXACT_REASON`.

**Important terminal guard:** if the conditions for either form are not met, do not manufacture SST-83(a) or SST-83(b). Report `SST83_NOT_CLOSED_WITH_EXACT_REASON`, provide the strongest proved conditional theorem, and identify the failed certificate. This is an honest terminal outcome of the investigation, not a reason to weaken the acceptance criteria.

Neither SST-83 form is a native Standard Model derivation unless [SEL], [FAM] and every required \(\Lambda_{\mathrm{gen}}\) member are derived from HC and verified predating texts.

The top-level status remains **SM NOT_DERIVED** unless every required structural and physical stage is genuinely proved. SST-83 is a structural theorem and does not move physical N-gates.

## 0.1 Hard-core invariants — do not alter

The CCDR hard core is the local, asynchronous, one-dimension-at-a-time reduction rule with local saturation:

\[
\chi_D^{\mathrm{sat}}\to1,
\]

triggering one local dimensional reduction step.

Do not replace it by simultaneous multi-dimension collapse, global collapse, oscillating crystallisation, a time crystal or another mechanism.

Block C formalises predating statements of this hard core, including fold addresses and locally triggered stages. It may not amend them.

A formal reading may only receive predating-text credit for content actually present in the source sentence. If a formal reading needs content absent from the predating text, that content is a new premise and must be classified as such.

In particular:

- One-dimensional-at-a-time reduction does not automatically imply A3.
- Local triggering does not automatically imply one unique history per locality.
- A sequence of fold operations constructed after observing a target A1 edge is not automatically a predating native fold dictionary.
- A fold sequence that produces A3 by construction is not evidence that HC selects A3.

## 0.2 Implementation architecture

Required architecture:

**Algebra → concrete builder / registered operations → MathTool → typed flow.**

Extend:

- `CCDRFinitePathAlgebra`;
- the registered `CCDRFinitePathSession*Operations`;
- the extension register;
- the scenario matrix;
- the typed graph.

No parallel engine, shadow algebra, bypassing wrapper or docs-only pseudo-implementation.

Use Maven. Manual `javac` is not a verification route.

Python independently verifies finite exact tables and certificates; it never replaces the Java implementation or the registered operation chain.

No hardcoded SM matrices, charges, multiplicities, gauge generators, the integer 3 as a target, the six \(\Sigma_{SM}\) types as a production list, or expected output tables in production builders. Tests may hold small independent fixtures.

All new operations must be reachable through the existing builder architecture and visible through MathTool.

## 0.3 Status vocabulary — exact use

Task verdicts:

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

Endpoint labels:

- `INDEPENDENT[U]`: certified models in universe U, one with the premise true and one with it false, both satisfying all remaining premises.
- `NECESSARY[U]`: every sufficient package contains a member of the premise's R1 class, with certified countermodels for each sufficient package lacking that class.
- `IRREDUCIBLE[G,U]`: no strictly weaker formula of frozen grammar G, on universe U, replaces the premise while preserving the endpoint. Requires the non-triviality certificate in §3.4.
- `DERIVED_FROM_HC`.
- `ELIMINABLE`.

Rules:

1. `NO_GO` is always scoped (`NO_GO_SCOPED` or `UNDERDETERMINED`), with universe and assumptions stated.
2. `PROVEN_COMPUTER_ASSISTED` requires an exhaustively enumerated finite class, a certificate or independent verifier, and an exact statement of the class.
3. Random samples are diagnostics only.
4. No starred task may end `PARTIALLY_PROVEN`. Close it with the strongest scoped theorem plus `BLOCKED_WITH_EXACT_REASON` for the remainder.
5. A finite computation may establish a finite classification, not an unrestricted theorem for all dimensions, complexes, modules or representations.
6. A source label or cited classification is not a native derivation.
7. Distinguish proof of a mathematical statement from proof that the statement is native to CCDR.
8. Distinguish a structural premise from its historical primacy and from its author adoption status.

## 0.4 Anti-laundering rules

1. An equivalence or relabelling of A3 is R1 and does not derive A3.
2. The R1 class [SEL] is computed in Block B and binding for every later count.
3. A map from fold addresses, Clifford data or pure-spinor data to P7 objects is native only if its source objects come from a registered P7-native builder chain or verified predating text, and the map is canonical and equivariant.
4. Naming external data “CCDR data” is not a map.
5. A formal reading of a predating sentence earns G6 credit only for content actually present in that sentence. Choices made by Session 83 in formalising it are Session-83 content.
6. If a reading is chosen because it yields A3, that is a G3/G5 failure.
7. A representation multiplicity, basis vector, invariant subspace, overlapping sector, orbit or formal copy is not an independent fermion field.
8. A chosen flux, degree, bundle, integer, charge convention, spin structure or alignment is an input unless CCDR derives it.
9. Never convert TARGET_SHAPED to GENERIC by adoption, wording, a new node name or graph reorganisation.
10. Never call NTS “native”. GENERIC and AUTHOR_DEFINITION premises are not HC-derived merely because they are not TARGET_SHAPED.
11. Never report an irreducibility theorem on a universe where the frozen grammar defines every subset of models.
12. A status matrix cell reports the status of its own node. Never print another node's status in that cell.
13. Preserve the compact- versus complex-stabiliser distinction from S81.
14. Corrections are versioned errata with old result, correction, evidence and affected dependencies. Immutable preregistrations are never edited.
15. Do not change the S3 line. AD-38 remains frozen.
16. Do not adopt any premise in Session 83. AD-45 remains NOT YET.

## 0.5 New mandatory integrity rules for Session 83

### 0.5.1 Semantic selector aliases

The original S82 \(G_{\min}\) grammar must be reproduced unchanged as a historical diagnostic grammar.

However, inspect its semantics. In the S82 implementation:

- `NEQ3(e,f)` tests \(\dim(N_e\cap N_f)=3\);
- for A1 edges, \(\dim N_e=\dim N_f=3\), so this is equivalent to \(N_e=N_f\);
- `TCOMP` tests a transport condition which also requires equality of the relevant annihilator fibres.

Therefore, on the A1 domain, these predicates may already express the common-annihilator condition defining A3.

Do not infer that the grammar independently derives A3 merely because it can express A3 through a renamed atom.

Create and freeze a second grammar for irreducibility:

**\(G_{\min}^{R1}\): the R1-neutral selector grammar.**

Construction:

1. Preserve every atom and formula in the raw historical grammar.
2. Compute semantic equivalence classes under the relevant assumptions and declared universe.
3. Identify all atoms and formulas equivalent to A3, T-COLL, X14, CURIE, TAU_TRANSPORT or another member of [SEL].
4. Quotient those expressions into the [SEL] equivalence class.
5. Do not count an expression in [SEL] as an independent weaker native selector.
6. Evaluate irreducibility only among strictly weaker, non-R1-equivalent definable extensions.
7. If the quotient grammar has all subsets definable, irreducibility is vacuous.
8. If the quotient operation cannot be certified, irreducibility is `BLOCKED_WITH_EXACT_REASON`.

The finite equivalence on \(U83_{\mathrm{finite}}\) must not be promoted to global equivalence on \(U83_{\mathrm{param}}\) without a symbolic proof.

### 0.5.2 Finite and parametrised universes

A finite set of representatives cannot represent every orbit in a stratum containing continuous moduli.

Maintain two separate selection universes:

- \(U83_{\mathrm{finite}}\): finite, exact witness universe.
- \(U83_{\mathrm{param}}\): parametrised family universe, including continuous orbit moduli and their exceptional loci.

A finite irreducibility result is always labelled with \(U83_{\mathrm{finite}}\).

A statement over \(U83_{\mathrm{param}}\) needs exact symbolic semantics, including exceptional parameter values. If the grammar cannot be evaluated over the full parameter family, report the result as blocked or conditional. Never claim finite witnesses exhaust a continuous moduli family.

The finite census must include A1-realisable span dimensions through at least \(k=9\). The previous bound \(n\leq6\) is insufficient for every proposed \(\Sigma_{SM}\) proper-sum type.

### 0.5.3 Family integer semantics

Use a typed distinction between:

- `dim(N)` or any geometric dimension;
- `m`: the multiplicity of independent, complete, chirality-correct W carriers;
- `d0_total`: total neutral fermion multiplicity;
- `d0_extra`: additional neutral multiplicity beyond the neutral component already included in each W.

Never interchange these values merely because they numerically coincide.

The S82 expression

\[
\nu=15m+d_0\pmod {16}
\]

is consistent only if \(d_0\) means the total neutral multiplicity under the stated charge assignment. If it means extra neutral fermions beyond the W neutral component, recompute the formula from the registered carriers. Do not silently assume \(d_0=m\).

The complete nonnegative solutions of

\[
15m+d_0\equiv0\pmod{16}
\]

are

\[
d_0=m+16n,\qquad n\geq0,
\]

when \(d_0\) is the total neutral multiplicity. This is a congruence, not an equality.

### 0.5.4 Premise ledger partition

Do not count [SEL] or [FAM] twice inside \(\Lambda_{\mathrm{gen}}\).

Define the complete non-hard-core premise set:

\[
\Lambda_{\mathrm{all}}
=
[SEL]\;\dot\cup\;[FAM]\;\dot\cup\;\Lambda_{\mathrm{gen}}.
\]

The three components are disjoint R1 classes or residual premise classes.

- [SEL]: the computed R1 class containing A3 if it is not derived.
- [FAM]: the computed R1 class containing the exact family-integer premise if it is not derived.
- \(\Lambda_{\mathrm{gen}}\): every remaining GENERIC, CONVENTION, AUTHOR_DEFINITION or other non-hard-core premise used by any sufficient package.

Compute the classes; do not assume the expected memberships.

---

# 1. INPUT STATE, REPOSITORY PREFLIGHT AND PROVENANCE

## 1.1 Repository preflight

At execution, re-fetch the actual branch head, parents, tree and contents. Do not copy a SHA from this prompt as the current head.

Record:

- HEAD;
- parent(s);
- tree;
- branch;
- clean/dirty status;
- Java and Maven versions;
- registered operation count;
- graph version and counts;
- task pointer;
- exact Session 82 report, handoff and prompt blobs;
- whether `session82.bundle` exists locally and resolves;
- every bundle ref and parent relation;
- public branch refs and bundle refs separately;
- author and committer metadata for the final commits.

### Observed at prompt preparation

Public branch `ccdr-derivation-audit`:

- HEAD: `ea571a9d118a800bc83a201cd10b1f4d353acd8e`
- Parent: `5044d5f765b6b80dfe0de1d016c590d4e9085aa4`
- Tree: `a963e601a4dfac36b5255c8f9119dbe16f68fc47`
- Commit message: `upd`
- Commit timestamp: 17 December 2026, 22:37:36 UTC.
- Commit metadata observed: `Your Name <you@example.com>`, unsigned.

This is the seventh squashed public upload reported by the prior audit.

External comparison at prompt preparation reported 86 paths differing from the verified bundle tree:

- `pax_global_header` added;
- `.gitattributes` deleted;
- 83 mode changes;
- no other content difference reported.

These are observed facts to re-check, not permission to assume local bundle availability.

Session 82 bundle claims to verify:

| Ref / commit | Hash | Note |
|---|---|---|
| `session82` (S82-VERIFY 2/2) | `57d5a306d0451f3106f211727ca59bef7a841cef` | tree `111e8fff4ecf0bf5b5f744e867cbe49fa72307dd` |
| S82-VERIFY 1/2 | `953235b810d42ed5ed041369bbc2b6d090cee438` | |
| S82-RESULTS | `479f864514c5443871257e07062287d451714def` | |
| S82-PREREG | `d3391fd0ced8359daafbf1a5f631d70398bcb552` | parents `5044d5f7`, `05d0594e` |
| `session81` | `05d0594eb74de3a6ddef76128c50015d07ef6973` | |
| `session80` | `49e9db4e0e16e9132a5de35d6d6f3feaa65c6d36` | |

Never fabricate a merge parent.

If both the public HEAD and the bundle tip resolve, S83-PREREG may be a two-parent merge, as in S82. Otherwise record `BUNDLE_ABSENT` or the exact missing objects.

Restore `.gitattributes` and executable modes only from verified history. Do not invent file contents or modes. Remove `pax_global_header` as an accidental archive artefact only after verifying its role.

Use correct author/committer metadata for new commits. Do not repeat placeholder identity metadata.

## 1.2 Session 82 baseline to carry forward

These are historical S82 claims. Re-run every result S83 depends on.

Historical verification:

- clean offline compile, exit 0, approximately 22 s;
- focused Maven 92/92, BUILD SUCCESS, approximately 4:22;
- independent Python `check_independent82`: 11/11;
- `verify_session82 --bundle`: 13/13;
- full Maven: `NOT_RUN_RESOURCE_LIMIT`;
- CI: `CI_NOT_RUN`.

Top-level S82 state:

- SM `NOT_DERIVED`;
- D-AX and D1 not reached;
- D-AX-1F and D1-1F `CONDITIONAL` on A3;
- 0/54 N-gates;
- graph v17: 1,452 nodes, 3,260 edges, 94 EXT, 0 violations;
- 4,324 registered operations.

### θ / D-STRAT baseline

Gradings:

- D5, E6, E7, E8 and E8-Z/5 gradings computed from Cartan matrices;
- \(g_1\) dimension \(10k\);
- \(g_0\) dimension \(24+k^2\), \(k=1,\ldots,5\).

E8 erratum: the mark-5 node gives graded dimensions

\[
4,10,20,30,40,40,40,30,20,10,4.
\]

Do not omit one of the three 40-dimensional graded pieces.

Slice map:

\[
\operatorname{Gr}(k,\Lambda^2\mathbb C^5)
\leftrightarrow
GL_5\times GL_k
\text{ orbits of rank-}k\text{ tensors}.
\]

The module identification \(g_1\simeq\Lambda^2\mathbb C^5\otimes\mathbb C^k\) was conditional on cited irreducibility. Session 83 must compute the module identification directly.

S82 orbit status:

- \(k=0,10\): one orbit each.
- \(k=1,9\): complete, 2 orbits.
- \(k=2,8\): complete, 5 orbits.
- \(k=3,7\): lower bound 17 certified; completeness conditional on cited classification.
- \(k=4,6\): lower bound 38 certified; completeness conditional on cited classification.
- \(k=5\): generic stratum has a continuous modulus; special strata blocked.

For \(k=5\), labels G16 (order 600, degrees 20 and 30) and a 2-dimensional Cartan subspace are cited labels, not yet native computations.

Closure relations were partial.

### τ baseline

- Edge pairing is proven: radicals equal \(N\), the pairing is perfect, canonical and reverses by transpose.
- No nonzero equivariant map exists between distinct annihilator fibres in the scoped calculation.
- Two-step transport is defined only when consecutive annihilators coincide.
- The S82 “holonomy \(-1\)” is superseded by the corrected cross-ratio result in §1.3 and §3.6.

### Selection baseline

- A3 is independent of \(T_{\mathrm{nat}}\) on \(U82_\star\): four countermodels `PLANE4`, `TWOLINE_B0`, `TWOLINE_BNZ`, `GENERIC3`.
- The vertex stabiliser acts irreducibly on \(L_x\).
- The raw \(G_{\min}(3,1,3,2,12)\) census had 50,083 formulas, 3,318 truth matrices, and 128 realised extensions on seven models.
- Since \(128=2^7\), irreducibility on that universe is vacuous.
- The semantic alias problem in `NEQ3` and `TCOMP` must be tested; the `weaker` implementation must be corrected and independently checked.

### Family baseline

Every earlier index route carries an input integer.

- \(\tau\)-bundle: \(E=\mathcal O(-1)^{\oplus2}\), \(\chi(E(k))=2k\).
- Spin–Z4: \(15m+d_0\equiv0\pmod{16}\), with \(d_0\equiv m\pmod{16}\), under the S82 charge assignment.
- Every \(m\) is admissible under that congruence.
- \(S6.count\) is `UNDERDETERMINED`.
- \(S6.completeW\) and \(S6.align\) are `CONDITIONAL`.
- The external sedenion S3 route remains frozen and target-shaped.

## 1.3 Session 82 audit findings binding on Session 83

| ID | Finding | Required action |
|---|---|---|
| R1 | Seventh squashed upload `ea571a9` | Reconcile history with verified bundle; repair hygiene; handoff first line |
| R2 | Two-step τ transport is a coordinate-dependent scalar; loop value is cross-ratio, not universally \(-1\) | Erratum to T5055/T5059 and ladder; task T5188 |
| R3 | `Session82StructGate.status` column 5 returns `P7.DSTRAT82` for every path | Erratum, corrected matrices, verifier; T5189 |
| R4 | \(G_{\min}\) on \(U82_\star\) defines all \(2^7\) subsets | Restate irreducibility as vacuous; new U83; T5191–T5195 |
| R5 | \(P_{\min}\) not R1-quotiented; T-COLL and X14 are relabellings of A3 | R1 quotient; semantic atom audit; full premise ledger |
| R6 | A3 equivalence to the decomposable line span and six proper sums of \(\Lambda^2M,\Lambda^2N,N\otimes M\) | Prove T5186/T5187; D-STRAT moves off selection critical path |
| R7 | Predating fold-address text in CCDR v7.10 §3.7.1 | Test cascade-history route under strict no-new-definition rule |
| R8 | Family irreducibility requires multiplicity grammar and expanded census | Block E |
| R9 | D-STRAT \(k=3,4\) may be closed by Vinberg characteristics | Block F |
| R10 | Do not adopt X.CITED_GR_CLASS; multiplicity grammar yes; k5 nilpotent cone lower priority | AD-42/43; Block F |

### R2 corrected data

In line coordinates \(L_t=\operatorname{graph}(t\omega)\), the two-step transport is:

\[
T_{u\to w\mid v}
=
\frac{t_u-t_v}{t_w-t_v}.
\]

A loop through four labels gives a cross-ratio:

\[
\operatorname{CR}(t_0,t_1,t_2,t_3)
=
\frac{(t_0-t_1)(t_2-t_3)}
{(t_2-t_1)(t_0-t_3)}.
\]

It equals \(-1\) only for a harmonic configuration under the S82 convention. Reported counterexamples include:

- labels \((1,2,3,5)\): \(-1/2\);
- labels \((0,1,3,-2)\): \(-5/4\).

Fixed-centre transports are a trivial cocycle. No centre-independent connection follows unless a native rule fixes the centre.

### R4/R5 semantic audit requirements

The S82 PR-MINSEL-82 signature contains `NEQ3` and `TCOMP`.

For A1 edges, \(\dim N_e=\dim N_f=3\). Hence:

\[
\dim(N_e\cap N_f)=3
\iff N_e=N_f.
\]

This is the common-annihilator condition. `TCOMP` also depends on common-annihilator transport.

The S82 raw grammar may therefore define A3 directly. Its raw extension count must be retained as historical data, but no selector irreducibility claim may rely on it.

The code's prior `weaker` check must be independently inspected and corrected; do not just report its old output.

## 1.4 Required input files

Fetch actual versions; do not guess names.

Session 82 report and handoff:

- `SESSION82_REPORT_T5001_PLUS.md`
- `SESSION82_HANDOFF.md`
- `docs/prompts/SESSION82_PROMPT_T5001-T5170.md`
- `docs/audit/AUTHOR_DECISIONS_S82.json`

Session 82 audit documents:

- `docs/audit/STRUCTURAL_SM_DECISIVE_S82.md`
- `docs/audit/DSTRAT_THETA_GROUPS_S82.md`
- `docs/audit/ANNIHILATOR_TRANSPORT_S82.md`
- `docs/audit/MINIMAL_SELECTOR_S82.md`
- `docs/audit/FAMILY_INDEX_ANOMALY_S82.md`
- `docs/audit/MCDT_ENDPOINT_S82.md`

Session 82 data files:

- `docs/audit/TASK5001_PLUS_PREMISE_CLASSES.json`
- `docs/audit/TASK5001_PLUS_TYPED_GRAPH.json`
- `docs/audit/STRUCTURAL_STRATIFICATION_S82.json`
- `docs/audit/TASK5001_PLUS_VERIFICATION_SUMMARY.json`
- `docs/audit/TASK5001_PLUS_PREREGISTRATION_LEDGER.json`
- PR-MINSEL-82 signature SHA-256 `f92c04a9…`

Predating texts:

- `CCDR_v7_10_EN.docx`
- `Synthesis_v3_9_EN.docx`

Record their git blobs and earliest commits, with document core properties as supporting evidence only.

Relevant S81 source:

- `Session81Fold.java`
- `Session81Annihilator.java`
- `CCDRFinitePathSession81Operations.java`
- S81 PR-CLF / PR-NATSRC source records.

S81 fold realisation is not itself a canonical predating dictionary. It constructs two A0 normals for a chosen A1 edge using complement choices and a free parameter. Different fold planes may produce the same annihilator. Treat it as a realisation theorem, not a canonical fold-address map.

Session 82 code:

- `Session82StructGate.java`
- `Session82Pairing.java`
- `Session82Selector.java`
- `Session82Theta.java`
- `Session82Family.java`
- `Session82Premises.java`
- `Session82TypedGraph.java`

---

# 2. AUTHOR DECISIONS — SESSION 83 (AD-40 THROUGH AD-45)

AD-1 through AD-39 are carried unchanged. In particular:

- AD-34: MCDT endpoint.
- AD-35: pairing is not connection.
- AD-36: θ-methods with computational verification.
- AD-37: Spin–Z4 as premise.
- AD-38: S3 frozen.
- AD-39: adoption NOT YET.

The defaults below are binding for investigation and classification. Store them verbatim in `docs/audit/AUTHOR_DECISIONS_S83.json`.

| AD | Decision | Default |
|---|---|---|
| AD-40 | Make SST-83 the decisive endpoint, superseding S82 MCDT? | **YES.** Use a complete premise ledger; “over NTS” is retired; NTS is not native. |
| AD-41 | Test cascade-history route using predating texts? | **YES, with no new definitions.** Fold-to-A0 map must come from predating text or an existing registered native builder. If absent, exact blocker or named conditional dictionary premise. |
| AD-42 | Finish D-STRAT with Vinberg characteristics rather than adopt cited classification? | **YES.** Do not adopt X.CITED_GR_CLASS. Move full D-STRAT off the SM-selection critical path after line-span theorem. |
| AD-43 | Freeze multiplicity-capable grammar for [FAM] irreducibility? | **YES.** Freeze bounds and atoms before evaluation. |
| AD-44 | Replace U82 star universe by U83? | **YES.** Keep U82 results as historical; use finite and parametrised U83 universes. |
| AD-45 | Adopt any premise? | **NOT YET.** Keep [SEL], [FAM] and all other classes unadopted. The S3 line stays frozen. |

These decisions do not prove or adopt any premise.

---

# 3. MATHEMATICAL TARGETS AND REQUIRED DEFINITIONS

## 3.1 Native P7 data and line-span theorem

Re-derive every symbol from registered builders. The parabolic model is a cross-check, not a substitute for the native derivation.

Use:

\[
p=1\in\Lambda^{\mathrm{even}}L,
\qquad
L_p=L^*,
\qquad
K_p=\ker B(p,\cdot)=\Lambda^0\oplus\Lambda^2,
\]

\[
K_p/p\simeq\Lambda^2L,
\]

with the unipotent radical acting trivially, subject to re-verification from S82 T5016.

For every star at \(p\) whose neighbours are A1-adjacent pure spinors, prove over \(\mathbb C\) the equivalence:

1. **A3:** all non-degenerate \(N_{py}\) coincide.
2. All neighbours project to one point \([\eta]\in\mathbb P(K_p/p)\), with \(\eta\) decomposable.
3. The star span modulo \(p\) is the decomposable \(k=1\) stratum.
4. The star lies on one projective line of the spinor tenfold \(OG^+(5,10)\) through \(p\).

Lines correspond to isotropic 3-planes \(N\); points of the line are the maximal isotropic 5-planes \(L\supset N\) belonging to the \(+\) family.

Requirements:

- Prove both directions symbolically.
- State the exact quantifiers and all hypotheses.
- Handle one-edge stars, multiple labels, repeated labels, degenerate intersections, and the projective point at infinity.
- Distinguish vector-space span dimension from projective span dimension.
- Identify precisely when the statement requires pairwise-distinct labels.
- No sampling-only proof.
- Register the theorem as an operation.
- Use exact witnesses for positive and negative sanity tests.

## 3.2 The \(\Sigma_{SM}\) summand theorem

Let \(M\) be the 2-plane of decomposable \(\eta\), and \(N=\operatorname{ann}(M)\).

Prove the stabiliser decomposition:

\[
\Lambda^2L
=
\Lambda^2M\oplus\Lambda^2N\oplus(N\otimes M),
\]

with dimensions \(1,3,6\).

The six proper non-zero sums are the candidate types with dimensions:

\[
k=1,3,4,6,7,9.
\]

Do not hardcode this list in a production builder. Derive the summands, dimensions and possible sums from the representations.

For each candidate sum:

- determine whether it is realised as a span of A1-neighbour configurations;
- give an exact representative or a proof of non-realisability;
- determine its A3 status;
- give the stabiliser and representation decomposition;
- distinguish the vector span modulo \(p\) from the span including \(p\);
- reconcile with S80/S81 rank labels.

In particular, audit the expected convention:

\[
\text{rank including }p = k+1
\]

when \(k\) is the span dimension modulo \(p\). Verify rather than assume it.

The finite star universe must admit enough neighbours to realise candidate dimensions through \(k=9\). The former \(n\leq6\) limit is insufficient for a universe claiming all six candidate types.

The A3 comparison is read only after the universe and summand census are frozen.

## 3.3 Cascade-history route — Block C

### 3.3.1 Predating statements to extract

At minimum:

- CCDR v7.10 §1.1 — dimensional reduction is a local, scale-dependent phase transition.
- §1.2 — each cascade stage is a locally triggered event.
- §3.6 — fold/chirality context.
- §3.7.1 — “The \(k\to k-1\) reduction removes one spatial direction; label the unit vector along it the reduction co-vector \(n_k\in\{e_1,\ldots,e_{k-1}\}\), together with a cascade orientation \(\epsilon_k=\pm1\) … The pair \((n_k,\epsilon_k)\) is the fold address of the step.”
- §3.7.2 — least-matter-occupancy rule; dynamical, recorded but not used in structural mode.
- §3.7.3 — chirality fixed at \(5\to4\) by \((n_5,\epsilon_5)\).
- Synthesis v3.9 §21.9.1–21.9.3.
- Hard-core statement in the Lakatos architecture paragraph.

Extract the actual text from the exact blobs. Record hashes, earliest commits and dates.

Flag any sentence whose earliest commit is on or after the relevant target was first formulated. Do not give G6 credit to post-target text.

### 3.3.2 Two distinct dictionary/history questions

Do not merge these questions.

**\(D_{\mathrm{fold}}\): fold-address dictionary**

A canonical, equivariant map from predating fold-frame directions \(n_k\) and orientations \(\epsilon_k\) to vectors of \(A_0\), with a precise domain, codomain, parity convention and relationship to the Clifford action.

**\(H_{\mathrm{unique}}\): unique history per locality**

A rule that all relevant A1 steps at one locality use one shared cascade history and its last two fold addresses.

These are separate possible premises. The text “each cascade stage is a locally triggered event” does not by itself prove \(H_{\mathrm{unique}}\).

Search the predating texts, X23a / AD-1 and registered catalogue for \(D_{\mathrm{fold}}\). Do not construct a new map.

If it is absent:

- `D_fold` is `BLOCKED_WITH_EXACT_REASON` or a named conditional premise;
- `H_unique` is separately classified;
- CHR-b, CHR-c or CHR-d may not silently inherit G6.

The S81 `Session81Fold.realise` construction is an endpoint-adaptive realisation using complement choices and a free parameter. It is not a canonical predating dictionary.

### 3.3.3 Fold geometry

Let \(L=L_p\) be a maximal isotropic subspace of the 10-dimensional quadratic space \(A_0\). For a non-isotropic vector \(n\), the reflection is:

\[
r_n(v)=v-\frac{2g(v,n)}{g(n,n)}n.
\]

Prove or refute each statement for all admissible complex non-isotropic vectors, not just rational samples.

**Single fold**

- \(r_n(L)\) lies in the opposite orthogonal-Grassmannian family.
- \(\dim(L\cap r_nL)=4\).
- The opposite-family neighbours obtained by one fold have the claimed projective description.
- Classify all exceptional and degenerate cases.

**Two folds**

For non-isotropic \(n,m\), classify:

\[
L\cap r_mr_nL
\]

by exact Gram data of \(\operatorname{span}(n,m)\).

In the generic A1 case establish:

\[
N=L\cap n^\perp\cap m^\perp,
\qquad \dim N=3.
\]

Give the full degeneracy table: parallel, proportional, orthogonal, degenerate Gram determinant, special incidence with \(L\), and any other distinct algebraic cases.

**One fixed fold, varying second folds**

Determine the corresponding maximal projective linear subspace of \(OG^+(5,10)\). The anticipated description is a maximal \(\mathbb P^4\), with span related to \(\ell\wedge L\), but verify the actual vector-space and projective dimensions.

Do not assume that the symbol \(k=4\) means the vector-space span has dimension four. State all conventions explicitly.

Establish whether A3 fails for generic stars in this locus and give exact exceptions.

**Fixed fold pair / fold plane**

Determine exactly when fold-pair data generate a line star. Distinguish:

- ordered pair;
- unordered pair;
- fold plane \(\Pi\);
- image of \(\Pi\) in \(L^*\);
- annihilator \(N\).

Use S81's result that the map from fold planes \(\Pi\) to \(N\) is many-to-one. Do not assume a unique inverse.

### 3.3.4 Frozen readings register PR-CHR-83

Freeze the following competing readings before computation.

| Reading | Content |
|---|---|
| CHR-a | Elementary event = one reflection \(r_n\). |
| CHR-b | Elementary same-chirality event = minimal chirality-preserving composite of folds (two folds). |
| CHR-c | One event per vertex (descent). |
| CHR-d | One cascade history per locality; the fold sequence is unique at a locality, and every A1 step at a vertex uses the last two folds of that history. |
| CHR-e | Temporal reading only: one event at a time (asynchrony), no spatial constraint. |
| CHR-f | No per-vertex constraint. |

For each reading, report:

- formal P7 statement;
- implied star type;
- A3 verdict;
- SM-package verdict;
- text-supplied content;
- Session-83 formalisation choices;
- G1–G6;
- R1–R5;
- dependence on \(D_{\mathrm{fold}}\);
- dependence on \(H_{\mathrm{unique}}\);
- whether it preserves one-dimension-at-a-time collapse.

A reading that implies A3 by definition is R1, not a derivation.

### 3.3.5 Chirality

Prove the parity relation between the number of folds and spinor chirality:

- one fold: \(S^+\to S^-\);
- two folds: chirality-preserving action.

Reconcile CHR-b and CHR-d with the predating claim that chirality is fixed at \(5\to4\) by \((n_5,\epsilon_5)\), and with the choice \(W=S^+\).

Separate a mathematical parity theorem from historical evidence that CCDR already specified the relevant event.

### 3.3.6 Local asynchronous patching

Construct exact models in which different locally triggered patches meet at one vertex.

Test whether §1.2's locally triggered stages imply one unique cascade history per locality.

If not, record \(H_{\mathrm{unique}}\) as an additional premise or exact blocker.

Do not claim a one-history theorem from asynchrony alone.

## 3.4 Universes and grammars

### 3.4.1 Selection universe \(U83_{\mathrm{finite}}\)

Build a finite, reproducible, exact witness universe according to PR-U83.

Include:

- one certified representative for every A1-realizable discrete D-STRAT orbit within the finite classification;
- enough neighbours to realise every relevant candidate span dimension through \(k=9\);
- at least one exact representative for each A1-realizable D-STRAT stratum;
- plane, P4, two-line and generic countermodels;
- all required S81/S82 countermodels;
- line stars with at least four labels;
- harmonic and non-harmonic line-star configurations;
- exact degeneracy witnesses.

Every model must record:

- model ID and certificate hash;
- HC compatibility;
- all \(T_{\mathrm{nat}}\) predicates;
- A1;
- N-DIST;
- X23a;
- X10;
- A3;
- \(\Sigma_{SM}\) membership, read only after freeze;
- D-STRAT orbit;
- \(\tau\) data;
- number of neighbours;
- vector span dimension;
- projective span dimension;
- whether the representative belongs to a parametrised family.

The former seven-model U82 universe remains historical. It is not the new irreducibility universe.

### 3.4.2 Parametrised universe \(U83_{\mathrm{param}}\)

Represent continuous orbit families symbolically.

For each family, record:

- parameter space;
- generic locus;
- discriminant and exceptional parameter loci;
- exact equivalence relation under the relevant group;
- stabiliser changes;
- A1-realisability;
- A3 status;
- exact cross-ratio or other moduli;
- degeneration/closure behaviour.

A finite set of sampled parameter values is not an exhaustive parametrised universe.

A claim on \(U83_{\mathrm{param}}\) requires a symbolic proof or an exact symbolic decision procedure. Otherwise label it `BLOCKED_WITH_EXACT_REASON`.

### 3.4.3 \(G_{\min}\) and the R1-neutral grammar

Reuse PR-MINSEL-82 verbatim as the historical raw grammar:

\[
G_{\min}(3,1,3,2,12).
\]

Its signature hash remains `f92c04a9…`.

Run its raw census on \(U83_{\mathrm{finite}}\) and, as far as possible, \(U83_{\mathrm{param}}\).

Compute:

- formulas;
- truth matrices;
- semantic extensions;
- \(|U|\);
- number of realised extensions \(E\);
- number of possible subsets \(2^{|U|}\);
- all alias classes;
- the semantic implication order.

Before any irreducibility claim, compute the non-triviality certificate.

If:

\[
E=2^{|U|},
\]

irreducibility is vacuous.

Then construct and freeze \(G_{\min}^{R1}\), the selector grammar after quotienting expressions semantically equivalent to [SEL].

At minimum audit:

- A1E;
- EQL;
- BNZ;
- NEQ3;
- NGE2;
- NGE1;
- TCOMP;
- ID;
- all Boolean combinations and quantifier prefixes allowed by PR-MINSEL-82.

In particular, test whether:

\[
NEQ3(e,f)\iff N_e=N_f
\]

on the A1 domain, and whether the all-pairs common-annihilator formula is exactly A3.

Test whether TCOMP is also R1-equivalent under the relevant assumptions.

The raw grammar is retained for historical diagnostics. The R1-neutral grammar is used for the irreducibility theorem.

If the R1-neutral grammar still defines all subsets of \(U83_{\mathrm{finite}}\), irreducibility remains vacuous on that universe.

If a formula is equivalent to A3 only on a finite witness universe, do not claim global R1 equivalence without a symbolic theorem.

### 3.4.4 Family grammar \(G_{\mathrm{fam}}\) — PR-GFAM-83

Freeze a finite typed grammar before evaluation.

Atoms may include:

- registered charged-sector multiplicities \(m_\lambda\);
- total neutral multiplicity \(d0_{\mathrm{total}}\);
- extra neutral multiplicity \(d0_{\mathrm{extra}}\);
- Hom dimensions between registered sector carriers;
- anomaly coefficients;
- Z4 charges;
- index values;
- carrier-completeness indicators;
- chirality indicators;
- alignment relations;
- equalities, inequalities and congruences.

Bounds:

- at most 3 atoms per literal;
- at most 8 logical nodes;
- congruence moduli \(\leq16\);
- fixed finite set of constants, with typed provenance;
- constants must be traced to registered operation outputs or explicitly listed as comparator-test constants;
- no untyped reuse of the geometric number \(\dim N=3\) as a family multiplicity;
- the exact family comparator is held out of the grammar's primitive vocabulary.

The candidate weaker formulas must include, where syntactically admissible:

- \(m\) odd;
- \(m\geq3\);
- \(m\leq3\);
- \(m\) prime;
- \(m\equiv3\pmod{16}\);
- any condition inferred from anomaly, index, Hom, carrier or alignment data.

Do not omit a weaker condition merely because it is inconvenient.

### 3.4.5 Family universes

Maintain two universes.

**\(U_{\mathrm{fam,finite}}\)**

At minimum:

\[
m\in\{0,\ldots,19\},
\qquad
d0_{\mathrm{total}}\in\{0,\ldots,35\}.
\]

Include models for:

- complete W versus \(W\oplus W^*\) versus partial W;
- aligned versus non-aligned multiplicity spaces;
- independent carrier versus module multiplicity only;
- neutral and charged sectors;
- vector-like and chiral cases;
- \(m=1,2,3,4\) and values beyond 16 for modulo-16 alias testing.

The upper bounds must be fixed in PR-GFAM-83 and justified as a finite test domain. Do not claim they classify every nonnegative integer.

**\(U_{\mathrm{fam,param}}\)**

The symbolic family universe with nonnegative integer \(m\), \(d0_{\mathrm{total}}\), sector multiplicities and alignment conditions.

Use exact arithmetic and congruence reasoning. A finite test universe cannot replace a universal integer proof.

Every model must satisfy the remaining premises specified in §3.8, excluding the [FAM] class being tested.

### 3.4.6 Non-triviality and irreducibility certificate rule

Before every irreducibility statement:

1. Compute \(E\), the number of realised grammar extensions.
2. Compute \(|U|\) or provide the symbolic analogue on a parameter universe.
3. Compare \(E\) to \(2^{|U|}\) for finite universes.
4. If not all subsets are definable, compute the semantic implication order.
5. Enumerate strictly weaker definable extensions.
6. Test whether any weaker extension replaces the candidate premise while preserving the endpoint.
7. Quotient R1 aliases before counting independent formulas.
8. Report the exact scope.

No irreducibility claim without this certificate.

## 3.5 Premise ledger and R1 equivalence

Let \(\Lambda_{\mathrm{all}}\) be every premise, other than HC and verified predating texts, occurring in any sufficient or antichain member of the P7 structural GATE in v17 or v18.

Compute, do not assume, the disjoint partition:

\[
\Lambda_{\mathrm{all}}
=
[SEL]\;\dot\cup\;[FAM]\;\dot\cup\;\Lambda_{\mathrm{gen}}.
\]

Potential members include:

- SEL_B;
- X_GAUGE;
- X_TENSOR;
- X10;
- X23a;
- N_DIST;
- SP-3;
- SP-9;
- every Session 82 premise;
- every S6 premise;
- dictionary/history premises from Block C;
- all additional assumptions actually used by a sufficient package.

Two premises are R1-equivalent when they are inter-derivable under:

\[
HC\cup T_{\mathrm{pre}}\cup
(\Lambda_{\mathrm{all}}\setminus\{p,q\})
\]

on the declared universe.

For each proposed equivalence, provide proof or a countermodel.

Expected [SEL] candidates:

\[
\{A3,\ T_{\mathrm{COLL}},\ X14,\ CURIE,\ TAU_{\mathrm{TRANSPORT}},
X_{\mathrm{CLIFFOLD}}+\mathrm{DESCENT}\}.
\]

Expected [FAM] candidates:

\[
\{MULT\_F_3,\ EXT\_SEDS3,\ INT\_FLUX\_SELECT+INT\_T2FLUX,
INT\_FLUX\_SELECT+SCALAR\_U1\_FLUX\}.
\]

These are hypotheses, not forced classifications.

For each \(\Lambda_{\mathrm{gen}}\) member, classify:

- `DERIVED_FROM_HC`;
- `ELIMINABLE`, with a representative-independence or convention theorem;
- `INDEPENDENT[U]`, with certified models;
- `BLOCKED_WITH_EXACT_REASON`.

Separate necessity and historical primacy columns.

Do not merge [SEL] and [FAM] into \(\Lambda_{\mathrm{gen}}\). Do not count a class member more than once.

The preliminary ledger may use v17 and the preregistered v18 extension vocabulary. The final ledger must be reconciled against the actual v18 antichains. If v18 introduces a new premise, issue a versioned ledger erratum and re-run all affected certificates.

## 3.6 Corrected τ ladder after R2

Prove the following levels separately.

| Level | Required statement |
|---|---|
| Edge pairing | Canonical perfect pairing; radicals are N; reverse is transpose |
| Path transport | Defined iff consecutive annihilators coincide |
| Two-step transport | In affine line coordinates, scalar \((t_u-t_v)/(t_w-t_v)\) |
| Centre transport | Trivial cocycle, flat and gauge-trivial |
| Groupoid of centres | Loop values are cross-ratios of labels, with continuous modulus |
| Connection | No centre-independent connection unless a native rule fixes the centre |
| Holonomy | Report the cross-ratio function, not a universal sign |

Requirements:

- Prove the homogeneous projective version, not only the affine formula.
- Handle \(t=\infty\), coincident labels and undefined denominators.
- Re-run the S82 operation on at least three non-harmonic quadruples and the S82 LINE4 labels.
- Reproduce the harmonic \(-1\) case.
- Prove the centred cocycle is trivial.
- Issue the versioned erratum superseding T5055 and T5059.
- Do not claim non-flat connection from a cross-ratio without a specified centre-independent connection.

## 3.7 D-STRAT by Vinberg characteristics

### \(k=1,\ldots,4\)

For the relevant Z-gradings, every element of \(g_1\) is nilpotent.

Use the Vinberg correspondence:

\[
\{\text{nilpotent }G_0\text{-orbits in }g_1\}
\longleftrightarrow
\{G_0\text{-classes of homogeneous }\mathfrak{sl}_2
\text{-triples }(h,e,f)\}.
\]

Use a de Graaf-type algorithm:

1. Enumerate candidate characteristics \(h\) in the dominant chamber of \(g_0\) which are W-conjugate to characteristics of nilpotent orbits of \(g\).
2. Compute \(g_1(h,2)\).
3. Decide whether \(G_0(h,0)\) has an open orbit in the relevant weight-2 subspace.
4. Construct \(e\) and \(f\) completing a homogeneous \(\mathfrak{sl}_2\)-triple.
5. Output representatives, dimensions, stabilisers, component groups and closure data.
6. Filter to full-rank tensors in \(\mathbb C^k\).
7. Compare with S82 lower bounds 17 and 38.

Completeness is certified through the characteristic bijection, not through a pool screen or comparison with a cited count.

### Module identification

Compute the \(g_0\)-character of \(g_1\) and prove highest-weight cyclicity for \(k=1,\ldots,5\).

Establish:

\[
g_1\simeq\Lambda^2\mathbb C^5\otimes\mathbb C^k
\]

or the correctly oriented dual representation.

Do not rely on X.CITED_GR_CLASS. If a module identification remains conditional, state precisely which later classification depends on it.

### \(k=5\), E8 Z/5 θ-group

Best effort:

- construct a Cartan subspace \(c\) explicitly;
- prove its dimension;
- compute \(N_{G_0}(c)/Z_{G_0}(c)\);
- compute generators and order of the little Weyl group;
- verify it is a complex reflection group;
- identify it from the computed action;
- describe semisimple orbits as \(c/W\);
- enumerate nilpotent orbits by characteristics;
- classify mixed orbits through centralisers of semisimple elements;
- determine whether the proposed j-invariant separates generic orbits.

If incomplete, name the exact unclassified family. A generic-stratum result is not a complete k5 classification.

For a two-dimensional Cartan quotient, determine whether the proposed j-like invariant is enough to separate affine or projective orbits. Do not assume one scalar invariant classifies a two-dimensional quotient.

### D-STRAT scope

Once T5186 is proved, full D-STRAT is not the immediate SM-selection mechanism. It remains a separate structural completeness gate, an orbit catalogue and a source of exact countermodels.

Do not allow k5 enumeration to displace A3, [FAM] or the premise ledger.

## 3.8 Family census, carrier firewall and S6

Carry PR-NUM-2 and the Spin–Z4 premise forward, but fix the interpretation issues.

Freeze the native integer census before comparing any value with 3.

Every integer canonically attached to native objects or verified predating text must report:

- definition;
- canonicity;
- value set;
- source;
- proof status;
- carrier status;
- whether it counts independent, complete, chirality-correct W carriers.

Mandatory entries:

1. \(\dim N=3\), the colour 3-plane.
2. Intersection-dimension classes \(\{5,3,1\}\).
3. Projective rigidity of points on the label line: three points rigid, four carry cross-ratio.
4. Cascade integers: number of fold steps from the declared start dimension to 4.
5. τ-bundle indices.
6. θ-group invariants.
7. Euler characteristics.
8. Z4 / bordism integers.

An integer equal to three without a carrier construction is `NUMERICAL_COINCIDENCE`. It never enters [FAM].

### Family mechanism firewall

For each candidate count source, prove whether it constructs:

- independent fermionic fields;
- complete W modules;
- correct chirality;
- no mirror duplication;
- a common multiplicity space across all W sectors;
- actual field carriers, not just representation multiplicities.

A family representation, basis copy, invariant subspace, orbit or index value is not automatically an independent fermion field.

### Spin–Z4

Under the S82 convention:

\[
\nu=15m+d0_{\mathrm{total}}\pmod{16}.
\]

Therefore:

\[
d0_{\mathrm{total}}\equiv m\pmod{16},
\quad
d0_{\mathrm{total}}=m+16n
\]

for nonnegative admissible solutions.

Verify whether the S82 variable \(d_0\) meant total neutral multiplicity or additional neutral fermions. If it meant extras, recompute the anomaly expression.

Do not promote the least nonnegative solution \(d_0=m\) to a theorem \(d_0=m\). The least solution is not the only solution.

### S6 split

Keep the following separate.

- `S6.count`: exact family integer \(m=3\).
- `S6.completeW`: complete chiral W module in every family, including the correct neutral/singlet sector.
- `S6.align`: all six sector multiplicity spaces \(F_\lambda\) are canonically identified, yielding one family symmetry \(U(F)\), not \(\prod_\lambda U(F_\lambda)\).

For each component, provide:

- minimal sufficient antichains;
- R1 classes;
- independence;
- necessity;
- carrier certificates;
- exact remaining blockers.

`F_ALIGN` is not native merely because a common multiplicity is convenient.

### [FAM] irreducibility

Test only after:

1. PR-GFAM-83 has been frozen;
2. \(U_{\mathrm{fam,finite}}\) and \(U_{\mathrm{fam,param}}\) have been built;
3. the census has been frozen;
4. carrier tests are recorded;
5. the Spin–Z4 interpretation is fixed.

Enumerate the weaker candidates, including parity, bounds, primality, congruence and index constraints.

The finite domain is not a proof over all nonnegative integer multiplicities. Use symbolic integer reasoning for general claims.

## 3.9 SST-83 endpoint

State the theorem once, after the Block B–E evidence has been completed.

Use form (a) only if T5217 establishes native A3 from the predating hard-core text through a native dictionary.

Otherwise use form (b) only if:

- [SEL] is computed as an R1 class;
- [FAM] is computed as an R1 class;
- both have certified independence;
- both have certified necessity;
- both have non-vacuous irreducibility certificates;
- the complete \(\Lambda_{\mathrm{gen}}\) ledger has a verdict for every member;
- the S1–S11 chain is certified.

If these requirements are not met, report `SST83_NOT_CLOSED_WITH_EXACT_REASON` and the strongest conditional structural theorem.

Every final statement must list:

- HC;
- T_pre, with exact blobs;
- [SEL], if form (b);
- [FAM];
- \(\Lambda_{\mathrm{gen}}\), with one verdict per premise;
- the derivation chain to S1–S11;
- S6.count / completeW / align separately;
- scope, universes and grammars;
- certificates;
- residual assumptions;
- explicit non-claims.

SST-83 does not assert dynamics, masses, mixing, measured values, N-gates, or author adoption.

---

# 4. TASK PLAN — EXACTLY 170 TASKS

| Block | Tasks | Count | Focus |
|---|---:|---:|---|
| A | T5171–T5185 | 15 | Preflight, hygiene, S82 errata registration, author decisions, preregistration |
| B | T5186–T5205 | 20 | Line-span theorem, summands, τ erratum, gate erratum, R1 quotient, U83 and grammar audit |
| C | T5206–T5235 | 30 | Cascade-history selection route |
| D | T5236–T5255 | 20 | Complete premise ledger |
| E | T5256–T5280 | 25 | Family endgame |
| F | T5281–T5300 | 20 | D-STRAT closure by characteristics |
| G | T5301–T5325 | 25 | SST-83, certificates, derivation chain, gate v18, P1/P8/P9 |
| H | T5326–T5340 | 15 | Verification and delivery |
| **Total** | **T5171–T5340** | **170** | |

★ marks critical tasks. They must end with a terminal verdict, never `PARTIALLY_PROVEN`.

## Block A — preflight, hygiene, author decisions and preregistration (T5171–T5185)

**T5171 — Branch and input snapshot.** Resolve actual HEAD, parents, tree, cleanliness, runtime versions, task pointer, operation and graph counts. Store machine-readably. Capture commit author/committer metadata.

**T5172 — Session 82 bundle verification.** Verify `session82.bundle`; list heads; resolve all claimed S82 refs and parent links. Record `BUNDLE_ABSENT` or exact missing objects. Keep local bundle availability separate from public branch refs.

**T5173 — Tree reconciliation and hygiene.** Compare public HEAD and verified bundle tip by path, blob, mode, symlink and submodule. Remove accidental `pax_global_header`; restore `.gitattributes` and executable modes only from verified history. Use a two-parent S83 preregistration only if both objects resolve. Correct new commit metadata.

**T5174 — Session 82 source audit.** Hash the S82 report, handoff, prompt, six audit documents, graph, premise classes, stratification, verification summary and preregistration ledger.

**T5175 — Baseline reproduction.** Re-run the S82 results consumed by S83: τ pairing, transport rows, Gmin raw census, U82 star models, Spin–Z4 table, STRUCT82 antichains and Pmin. Reproduce or explain the historical weaker-test defect.

**T5176 — Register audit findings R1–R10.** Store versioned erratum candidates with evidence pointers. Do not rewrite any S82 record in place.

**T5177 — AD-40..AD-45 decision file.** Store the decisions verbatim in `AUTHOR_DECISIONS_S83.json`. AD-41's no-new-definition rule and AD-45 adoption NOT YET are binding.

**T5178 — Predating-text inventory.** Locate every version of CCDR_v7.10, Synthesis v3.9 and other CCDR source texts in repository history. Record blob, earliest commit, date and document core-properties metadata.

**T5179 — Frozen S1–S11 source.** Re-hash the S1–S11 source used by S82 (sha256 `99b3b873…`), retaining the S6 three-way split. Missing definitions block affected rows.

**T5180 — Native operation inventory.** Inventory builders, registered operations, flows and MathTool methods relevant to fold geometry, stars, τ, θ-gradings, family modules and the gate.

**T5181 — Freeze PR-CHR-83.** Freeze readings CHR-a..f, exact predating quotes, dictionary search scope, separate \(D_{\mathrm{fold}}\) and \(H_{\mathrm{unique}}\) questions, and competing outcomes before fold computation.

**T5182 — Freeze PR-U83 and PR-GFAM-83.** Freeze finite and parametrised universe rules, Gmin raw reuse, R1-neutral grammar construction, non-triviality certificate, family universe, typed grammar bounds and constants.

**T5183 — Freeze PR-LEDGER-83, PR-NUM-3 and PR-SST-83.** Freeze complete premise membership rule, disjoint partition, R1-equivalence standard, census list, SST-83 statement forms and certificate standard.

**T5184 — Typed graph v18 schema.** Define v17 plus nodes for line-span theorem, summands, fold readings, dictionary/history premises, complete ledger, [SEL]/[FAM], finite/parametrised universes, raw and R1-neutral grammars, family universes, corrected τ ladder, D-STRAT and SST-83. Enforce one-status-per-cell.

**T5185 — S83 preregistration commit.** Commit prompt, AD file, PR-CHR-83, PR-U83, PR-GFAM-83, PR-LEDGER-83, PR-NUM-3, PR-SST-83, PR-GATE-18, task ledger and dependency DAG. No result implementation code. This commit must be an ancestor of every result commit.

## Block B — foundations, selector aliases, corrected errata and U83 (T5186–T5205)

**T5186 — ★ Line-span theorem.** Prove §3.1 equivalences for all complex A1 star configurations. Register operation. Include degenerate and projective-infinity cases. Exact witnesses are tests only; the proof must be symbolic.

**T5187 — ★ \(\Sigma_{SM}\) summand theorem.** Prove \(\Lambda^2L=\Lambda^2M\oplus\Lambda^2N\oplus(N\otimes M)\), derive all proper non-zero sums, determine A1-realisability and A3 status, and reconcile S80/S81 rank conventions. Use enough neighbours to represent all relevant dimensions through \(k=9\).

**T5188 — ★ τ transport erratum.** Prove the two-step scalar formula, homogeneous projective version and loop cross-ratio formula. Test three non-harmonic quadruples and the S82 LINE4 labels. Prove the centred cocycle is trivial. Supersede T5055/T5059.

**T5189 — ★ STRUCT82 column erratum.** Prove column 5 reports `P7.DSTRAT82` for every cell. Re-issue matrices with D-STRAT as its own row. Add a verifier that every matrix cell reports the status of its own node, for every path.

**T5190 — ★ R1 quotient of Pmin and semantic alias audit.** Prove or refute the proposed R1 equivalences A3, T-COLL, X14, CURIE, TAU_TRANSPORT and family representatives. Explicitly test `NEQ3` and `TCOMP` for semantic equivalence to A3 on the A1 domain. Correct the claim that T-COLL and X14 were not expressible. Recompute all necessity counts modulo R1.

**T5191 — ★ Gmin vacuity and implementation audit.** Certify the S82 census defines all \(2^7\) subsets of U82. Restate prior irreducibility as vacuous. Inspect and correct the impossible `weaker` bitmask test. Preserve old outputs as historical and issue erratum.

**T5192 — ★ U83 construction.** Build \(U83_{\mathrm{finite}}\) and \(U83_{\mathrm{param}}\) per PR-U83. Include A1-realizable D-STRAT representatives and the required strata, up to nine neighbours where necessary, S81/S82 countermodels, harmonic/non-harmonic line stars and exact hashes. Parametrise continuous families rather than pretending they have finitely many orbit representatives.

**T5193 — Gmin census on U83.** Evaluate raw frozen Gmin on finite and parametrised universes. Report formulas, truth matrices, extensions, \(|U|\), \(E\), non-triviality status, aliases and semantic implication order. No irreducibility conclusion before the certificate.

**T5194 — A3 independence on U83.** Provide A3-true and A3-false certified models satisfying HC, T_pre and remaining premises excluding [SEL]. Report finite and parametrised scopes separately.

**T5195 — A3 irreducibility on U83.** Only if non-triviality certificates hold. Evaluate \(G_{\min}^{R1}\), not the raw alias grammar. Enumerate strictly weaker non-R1 extensions. Report the extension poset modulo R1. If vacuous or incomplete, give exact blocker.

**T5196 — Curie restated on U83.** Test joint-stabiliser selection on every finite witness and parametrised stratum. Classify as R1, independent, conditional or blocked. Do not present Curie as a separate native selector if it merely relabels A3.

**T5197 — Line-star moduli.** Parametrise line stars by labels on \(\mathbb P^1\) modulo PGL2. Three labels are projectively rigid; four or more carry cross-ratios. Handle infinity, repeated labels, degeneracies and exact non-harmonic witnesses.

**T5198 — Plane, P4 and two-line strata.** Give stabilisers, spans, annihilator profiles and \(\Sigma_{SM}\) memberships. Include all relevant A3-false candidate proper-sum types. Resolve neighbour-count and rank conventions.

**T5199 — Errata file S82.** Issue versioned R2, R3, R4 and R5 errata with old result, corrected result, evidence, affected graph nodes and affected dependencies. Include NEQ3/TCOMP and weaker-test defects.

**T5200 — Independent Python cross-check of Block B.** Verify line-span equivalence witnesses, summand dimensions, A1-realisation tables, cross-ratio formulas, matrix-cell audit, finite U83 census and grammar non-triviality.

**T5201 — Typed-graph update for Block B.** Register theorems, corrected claims, universe and grammar nodes, dependencies and verdicts.

**T5202 — Falsification watch for Block B.** Test A3 with span dimension greater than one, an unclassified \(\Sigma_{SM}\) type, a non-trivial centred cocycle, an extension count equal to \(2^{|U|}\), and semantic aliases missed by the quotient.

**T5203 — Statistics audit for Block B.** Verify every count and its denominator. Report finite and parametrised counts separately.

**T5204 — Comparator isolation for Block B.** Freeze U83, grammar and model hashes before reading A3 or \(\Sigma_{SM}\) comparator columns. Prove no comparator leaks into production builders.

**T5205 — Block B summary.** Give starred verdicts first. State line-span theorem, summand theorem, corrected τ result, gate erratum, R1 quotient, Gmin vacuity and the exact U83 scopes.

## Block C — cascade-history selection route (T5206–T5235)

**T5206 — ★ Predating-text extraction.** Extract verbatim CCDR v7.10 §1.1, §1.2, §3.6, §3.7.1–3.7.3, Synthesis v3.9 §21.9.1–21.9.3 and the hard-core statement. Include blob, earliest commit and date. Flag text introduced on or after target formulation.

**T5207 — ★ Readings register evaluation plan.** Freeze formal P7 statements for CHR-a..f. Separate quoted text from formalisation choices. Include separate \(D_{\mathrm{fold}}\) and \(H_{\mathrm{unique}}\) requirements. No fold evaluation before this register is committed.

**T5208 — ★ Dictionary search.** Search predating texts, X23a / AD-1 and registered catalogue for a canonical map from frame directions \(n_k\) and orientations \(\epsilon_k\) to A0 vectors. Return exact map with source or `BLOCKED_WITH_EXACT_REASON`. Do not construct one. Do not treat S81 `realise` as canonical.

**T5209 — ★ Single-fold theorem.** For non-isotropic \(n\), prove the dimension and family-change theorem for \(L\) and \(r_nL\). Prove the opposite-family description. Classify all degenerate and exceptional cases.

**T5210 — ★ Two-fold theorem.** For non-isotropic \(n,m\), classify \(\dim(L\cap r_mr_nL)\) by Gram data. Prove \(N=L\cap n^\perp\cap m^\perp\) in the generic A1 case and enumerate every degenerate case.

**T5211 — ★ One-fold star theorem.** Prove the maximal projective linear subspace obtained by fixing the first fold and varying the second. Verify the anticipated P4 and \(\ell\wedge L\) description, including vector/projective dimension conventions. Determine A3 status, stabiliser and \(\Sigma_{SM}\) type.

**T5212 — ★ Fold-pair star theorem.** Determine which ordered/unordered fold pairs, fold planes and images generate a line star. Prove uniqueness of the line's 2-plane when valid or certify the many-to-one obstruction.

**T5213 — ★ Cascade-history formalisation.** Formalise CHR-d with the distinct \(D_{\mathrm{fold}}\) and \(H_{\mathrm{unique}}\) conditions visible. Prove the star theorem under those hypotheses or provide an exact asynchronous patching countermodel.

**T5214 — ★ Locality and asynchrony against unique-history assumption.** Re-test S81 locality, X23a and asynchrony results with the fold-address text added. Decide whether one history per locality follows from §1.2. Do not infer it merely from “locally triggered event”.

**T5215 — ★ Chirality consistency.** Prove fold parity and spinor chirality. Reconcile CHR-b/d with the predating \(5\to4\) claim and \(W=S^+\). Separate algebraic parity from textual provenance.

**T5216 — ★ R1 and G1–G6 classification of every reading.** For each reading implying A3, decide whether it is definitionally A3 under A1 or adds independent testable content. G6 credit only text-supplied content. Classify \(D_{\mathrm{fold}}\) and \(H_{\mathrm{unique}}\) separately.

**T5217 — ★ Core selection theorem and branch verdict.** State the strongest theorem proved from T5206–T5216. Choose native A3, conditional A3 with named dictionary/history premises, or a scoped no-go/underdetermined result. Give assumptions, scope and quantifiers. This is the terminal verdict for the core theorem at this stage; T5235 consolidates the final audit after implementation and falsification checks.

**T5218 — Register fold-geometry operations.** Register reflections, fold composites, star generation, fold-pair-to-line data and CHR reading evaluation. Dictionary search is a search record only, not a constructor.

**T5219 — Fold-geometry test matrix.** Exact isotropic, degenerate, orthogonal, parallel and generic fold data. Include all family/parity cases.

**T5220 — Asynchronous patching models under CHR-d.** Certified models with two locally triggered patches meeting at one vertex. Test uniqueness of history.

**T5221 — Refinement behaviour of fold-generated stars.** Test under S81 refinement rules. Distinguish invariance of annihilator data from uniqueness of fold history.

**T5222 — Least-matter-occupancy rule.** Record as a dynamical selector outside structural mode. Show whether it chooses a direction only after matter data are supplied. Do not use it in structural proofs.

**T5223 — Cascade orientation \(\epsilon\).** Determine its role in P7: fold orientation, reflection sign, spin lift and star type. Do not assume it affects or does not affect star selection.

**T5224 — P4 stars and the \(S^-\) side.** Determine whether the bipartite \(S^+/S^-\) complex is native through single-fold edges, and how A1 edges sit in it.

**T5225 — Curie with fold data.** Test whether a fold datum breaks \(\operatorname{Stab}([p])\) to the line stabiliser through a canonical native construction. Distinguish chosen fold vector from selected fold vector.

**T5226 — τ in fold language.** Express pairing and two-step transport using fold data. Determine whether a predating history fixes the centre and removes cross-ratio ambiguity. No assumed result.

**T5227 — P1 CDT one-dimension-at-a-time check.** Test whether P1 CDT moves realise single-fold steps through a proved map. No transfer by analogy.

**T5228 — Typed-graph nodes for readings and dictionary/history premises.** Include \(D_{\mathrm{fold}}\), \(H_{\mathrm{unique}}\), source provenance and G6 status.

**T5229 — Independent Python cross-check of Block C.** Check exact single-fold/two-fold dimensions, P4 span conventions, fold-pair line condition, chirality parity and patching models.

**T5230 — Falsification watch for Block C.** Test any claimed G6 credit for formalisation choice, invented dictionary, A3-failing fold-pair star, asynchronous multi-history vertex and non-unique line map.

**T5231 — Statistics audit for Block C.** Distinguish exhaustive classifications from samples.

**T5232 — Comparator isolation for Block C.** Evaluate readings before inspecting \(\Sigma_{SM}\) or A3 comparator output. Prove no target data affected the dictionary search.

**T5233 — Decision packet for dictionary/history premises.** For AD-45, record consequences of every possible future author ruling on \(D_{\mathrm{fold}}\) and \(H_{\mathrm{unique}}\), including G6 consequences. Do not adopt.

**T5234 — Literature labels for Block C.** Cartan–Dieudonné; pure spinors; spinor tenfold; lines and isotropic 3-planes; maximal projective linear spaces. Labels and references only; native proof remains required.

**T5235 — Block C final selection verdict.** Reconcile T5217 with all later implementation, patching and falsification evidence. State one final terminal outcome: native A3, conditional A3 with exact premise classes, `NO_GO_SCOPED`, `UNDERDETERMINED` or `BLOCKED_WITH_EXACT_REASON`. No implied adoption.

## Block D — complete premise ledger \(\Lambda_{\mathrm{all}}\) (T5236–T5255)

**T5236 — ★ Full premise ledger.** Enumerate every premise in all v17 sufficient/antichain packages and all v18 candidate packages. Partition into [SEL], [FAM] and \(\Lambda_{\mathrm{gen}}\). Include class, provisional status, primacy evidence and served S-components.

**T5237 — ★ R1 classes of the ledger.** Compute [SEL], [FAM] and all other R1 classes by proof or countermodel. Do not assume expected membership. All later counts are modulo R1.

**T5238 — ★ SEL_B verdict.** Test derivability from HC plus T_pre; otherwise provide independence models, necessity per package and primacy.

**T5239 — ★ X_GAUGE verdict.** Test derivability and independence. Distinguish “G'' computed” from “an independent G''-valued link field exists”.

**T5240 — ★ X_TENSOR verdict.** Test derivability and independence. Resolve provisional class; distinguish representation decomposition from an actual fermionic field carrier. State S-components served.

**T5241 — ★ X10, X23a and N_DIST verdicts.** X10 is ELIMINABLE only with representative-independence proof for every endpoint output. Classify X23a's predating status and use beyond definition. N_DIST is GENERIC unless proved otherwise.

**T5242 — SP-3 / SP-9 redundancy confirmation.** Confirm on U83 and parametrised scope where possible that endpoint does not use them. AD-28 remains NOT YET.

**T5243 — D0_EQ_M, F_ALIGN and Spin-Z4 placement.** Assign to S6.completeW or S6.align as appropriate. Correct the total-versus-extra neutral multiplicity convention. No least-solution shortcut.

**T5244 — Independence models for \(\Lambda_{\mathrm{gen}}\).** Export certified models, one per member where independence is claimed, with hashes.

**T5245 — Necessity per package.** Determine which R1 classes occur in every sufficient package. Provide countermodel for each package lacking a proposed necessary class.

**T5246 — Primacy table.** Predating source, first-session formulation, G6 evidence, author-definition status and adoption status, per premise.

**T5247 — Interaction audit.** Find premise pairs jointly necessary but not separately necessary. Report minimal interacting packages.

**T5248 — Ledger stability under v18.** Compare v17 and v18 candidate antichains. No premise silently dropped or added. If new premise appears, issue ledger addendum and re-run affected tasks.

**T5249 — Independent Python cross-check of Block D.** Recheck R1 equivalence certificates, antichain necessity, model satisfaction and ledger partition.

**T5250 — Typed-graph update for Block D.** Register every premise and R1 class with dependencies and verdicts.

**T5251 — Falsification watch for Block D.** Look for GENERIC premise marked derived without proof, convention marked eliminable without representative-independence theorem, missing premise, duplicate class or invalid independence model.

**T5252 — Statistics audit for Block D.** Check package counts, R1 quotient counts and denominator provenance.

**T5253 — Comparator isolation for Block D.** Verify no ledger classification used target charge, family or \(\Sigma_{SM}\) information to relabel a premise as generic.

**T5254 — Decision packet for \(\Lambda_{\mathrm{gen}}\).** For AD-45, state consequences of possible future adoption choices. Adoption remains NOT YET.

**T5255 — Block D summary.** Report starred verdicts first. State disjoint partition, R1 classes, independence, necessity, primacy and remaining blockers.

## Block E — family endgame (T5256–T5280)

**T5256 — ★ Freeze and implement \(G_{\mathrm{fam}}\).** Implement the preregistered grammar with typed atoms, canonical hash, finite codomains and constant provenance. Verify no comparator leakage.

**T5257 — ★ Family universes.** Build \(U_{\mathrm{fam,finite}}\) and \(U_{\mathrm{fam,param}}\). At minimum finite ranges \(m=0,\ldots,19\), \(d0_{\mathrm{total}}=0,\ldots,35\). Include complete W, W+W*, partial W, aligned and non-aligned sectors, carrier status and neutral convention. Verify each model against HC, T_pre and \(\Lambda_{\mathrm{all}}\) minus [FAM].

**T5258 — ★ Family independence theorem.** Test \(m\) independence on finite and parametrised universes. Include certified models with \(m=1,2,3,4\) and further values needed to test mod-16 aliases. Supersedes S82 T5108 only within the declared scope.

**T5259 — ★ [FAM] irreducibility.** Non-triviality certificate first. Enumerate all definable weaker candidates in \(G_{\mathrm{fam}}\), including parity, congruence, bounds, primality and index conditions. Test whether any strictly weaker predicate replaces \(m=3\) while preserving S6.count. Separate finite and symbolic integer claims.

**T5260 — ★ Native integer census freeze.** Finalise and freeze the census after T5264–T5268 are complete and before any comparison with 3. Include definition, canonicity, values, provenance and carrier status. Hash the frozen census.

**T5261 — ★ Carrier tests for census integers equal to 3.** For each such integer, attempt to construct exactly that many independent, complete, chirality-correct W carriers. Otherwise mark `NUMERICAL_COINCIDENCE`. No dimension, index or orbit count is a family source without a carrier proof.

**T5262 — ★ S6.completeW terminal.** Minimal antichains for complete W, including X_TENSOR versus Spin-Z4 plus neutral-sector conditions. Resolve total versus extra neutral count. Prove independence and necessity modulo R1.

**T5263 — ★ S6.align terminal.** Minimal antichains for alignment. Decide whether [SEL] supplies alignment natively or F_ALIGN remains necessary. Provide sector-by-sector multiplicity-space identifications or exact blocker.

**T5264 — Cascade integers.** From predating texts, derive declared start dimension and number of one-direction fold steps to four. Record value, canonicity and carrier status. Do not compare to 3 until the census is frozen.

**T5265 — Rigidity integer.** Three points on \(\mathbb P^1\) are projectively rigid; four carry a modulus. Prove and report carrier status (expected none).

**T5266 — Intersection-class integer.** Recompute \(|\{5,3,1\}|\) and \(\dim N=3\) from registered geometry. Distinguish geometric dimensions from family multiplicities.

**T5267 — τ-bundle indices.** Recompute the bundle, degree, splitting and indices under corrected τ ladder. Distinguish all twists and their input degrees.

**T5268 — Z4 / bordism entries.** Recompute the Spin-Z4 congruence under X.SPINZ4.P7. State total/extra neutral convention, full solution set and exact conditions.

**T5269 — Anomaly re-check per \(U_{\mathrm{fam}}\) model.** Perturbative, Witten and Spin–Z4 results. Do not infer exact m=3 from anomaly freedom.

**T5270 — Mirror / vector-like audit.** Flag all W+W* models; distinguish chiral W carriers from vector-like copies.

**T5271 — Family symmetry per model.** Compute the actual commutant and family symmetry. Distinguish a common U(F) from \(\prod_\lambda U(F_\lambda)\).

**T5272 — AD-38 freeze audit.** S3 line remains frozen. EXT_SEDS3 remains an external representative only, not a native mechanism.

**T5273 — Register family grammar operations.** Register typed Gfam enumeration, universe construction, census, carrier tests and certificate validators.

**T5274 — Independent Python cross-check of Block E.** Verify grammar counts, finite and symbolic model constraints, census values, neutral conventions and carrier verdicts.

**T5275 — Typed-graph update for Block E.** Register [FAM], S6.count, S6.completeW, S6.align and all certificates.

**T5276 — Falsification watch for Block E.** Test census integer used as family count without carrier, congruence reported as equality, total/extra neutral confusion, \(E=2^{|U|}\), mirror copies counted as families, or alignment assumed.

**T5277 — Statistics audit for Block E.** Check universe bounds, grammar size and number of extensions, census freeze time and all denominators.

**T5278 — Comparator isolation for Block E.** Verify census was frozen before comparison with 3. No target comparator enters production census or carrier builder.

**T5279 — Decision packet for [FAM].** For AD-45, state consequences of every possible future adoption choice. Do not adopt.

**T5280 — Block E summary.** Give terminal results for S6.count, completeW and align; [FAM] independence and irreducibility; frozen census; carrier results; exact blockers.

## Block F — D-STRAT closure by characteristics (T5281–T5300)

**T5281 — ★ Module identification by computation.** For \(k=1,\ldots,5\), compute \(g_0\)-character of \(g_1\), highest-weight cyclicity and exact module identification with \(\Lambda^2\mathbb C^5\otimes\mathbb C^k\) or its dual. Supersedes the cited-irreducibility condition.

**T5282 — ★ k=3 classification by characteristics.** Enumerate homogeneous \(\mathfrak{sl}_2\)-triples for E7 grading. Give complete \(G_0\)-orbits in \(g_1\), filter rank-3 tensors and compare with 17 lower bound. Completeness comes from characteristic bijection.

**T5283 — ★ k=4 classification by characteristics.** Same for E8 Z-grading. Compare with 38 lower bound. Include orbit dimensions, stabilisers and certificates.

**T5284 — ★ k=5 θ-group.** Explicit Cartan subspace, dimension proof, little Weyl group, semisimple orbit quotient, nilpotent characteristics, mixed orbit centralisers and j-invariant separation. If incomplete, name exact remaining family.

**T5285 — Duality \(k\leftrightarrow10-k\).** Re-verify k=6,7 from k=4,3 lists, including module orientation.

**T5286 — Closure relations.** Resolve S82 undecided pairs: k2 three; k3 78; k4 495. Use rank, characteristic and exact one-parameter limit criteria.

**T5287 — Stabilisers and component groups.** Compute for every new representative.

**T5288 — \(\Sigma_{SM}\) on closed universe.** Recompute summand membership after T5187 and universe freeze. Confirm all six candidate proper sums without hardcoding them.

**T5289 — Realisability by A1 neighbours.** Determine which orbits contain spans of decomposable bivectors. Feed exact representatives and parameter families to U83.

**T5290 — D-STRAT irrelevance lemma for SM selection.** Using T5186, prove or scope the statement that SM selection depends only on whether the star span is the \(\Lambda^2M\) line. State what D-STRAT still contributes: completeness, countermodels and summand catalogue.

**T5291 — Kronecker cross-check.** Re-verify k=2,8 orbit and closure results.

**T5292 — X.CITED_GR_CLASS retirement.** Remove dependency where T5282/T5283 succeed. Otherwise retain conditional status and exact gap. Never adopt it.

**T5293 — Register θ-characteristic operations.** Register character, triple, Cartan subspace and little Weyl group operations.

**T5294 — Independent Python cross-check of Block F.** Verify characters, characteristics, orbit dimensions, stabilisers, Cartan subspace and certificate hashes.

**T5295 — Typed-graph update for Block F.** D-STRAT is a separate gate; no unsupported transfer to P1/P8/P9.

**T5296 — Falsification watch for Block F.** Check characteristic count versus lower bound, pool screen mistaken for completeness, missing mixed orbits, incorrect little Weyl action or false module identification.

**T5297 — Statistics audit for Block F.** Every orbit count must state the exact stratum, representation, quotient and completeness basis.

**T5298 — Comparator isolation for Block F.** Verify no \(\Sigma_{SM}\) or desired rank informed orbit construction.

**T5299 — Literature labels for Block F.** Vinberg, Kac, de Graaf, Elashvili–Vinberg, Galitski–Timashev, Benedetti–Bolognesi–Faenzi–Manivel. Labels only, no adoption by citation.

**T5300 — Block F summary.** Starred verdicts first. State k3/k4 classification, k5 exact status, closure status and D-STRAT irrelevance result.

## Block G — SST-83, certificates, derivation chain, gate v18 and integration (T5301–T5325)

**T5301 — ★ Final ledger and R1 classes.** Reconcile v17 and v18 premise sets, using Block D classifications and the frozen v18 vocabulary. Finalise disjoint [SEL], [FAM], \(\Lambda_{\mathrm{gen}}\). If v18 adds a premise, issue erratum and re-run.

**T5302 — ★ SST-83 statement.** State form (a) or (b) under §3.9. If neither certificate path qualifies, report `SST83_NOT_CLOSED_WITH_EXACT_REASON` rather than weaken a requirement. Include scope, universes, grammars and non-claims.

**T5303 — ★ SST-83 certificates.** Sufficiency, independence, necessity and irreducibility for [SEL]/[FAM] where applicable. Non-triviality certificates mandatory. Provide verdict for every \(\Lambda_{\mathrm{gen}}\) member. Machine-readable and independently rechecked.

**T5304 — ★ Derivation chain S1–S11.** Step-by-step derivation under SST-83: gauge algebra \(g''\), six sectors and hypercharges, chirality, anomaly freedom, S6.count / completeW / align, Majorana channel, S7–S11. Every step references registered operation and test. Mark all residual premises.

**T5305 — ★ D-AX, D-AX-1F, D1, D1-1F recomputation.** Use corrected selection, family and ledger statuses. No TARGET_SHAPED premise may be passed as GENERIC.

**T5306 — ★ Gate v18 and STRUCT83 matrix.** Rebuild from v17 plus S83 evidence. One status per cell, each cell bound to its own node. D-STRAT is a separate row. Columns: author; all extensions; HC+T_pre+\(\Lambda_{\mathrm{gen}}\); plus [SEL]; plus [SEL]+[FAM]; plus dictionary/history premise where applicable. Show P1/P7/P8/P9 separately.

**T5307 — Gate v17 regression.** Recheck all changed nodes; apply R2–R5 and semantic selector-alias errata. No unexplained status changes.

**T5308 — Full D-STRAT gate status.** Separate from SST-83. Report exact completeness by k and branch; no transfer without a map.

**T5309 — τ ladder final.** Publish corrected pairing, transport, cocycle, cross-ratio and connection status.

**T5310 — P1 CDT correspondence.** Only through a proved map. No analogy-based import.

**T5311 — P1 one-dimension-at-a-time consistency.** Audit every new construction against the hard core. No simultaneous collapse or replacement mechanism.

**T5312 — P8 CST correspondence.** Only through a proved map.

**T5313 — P9 CFS correspondence.** Only through a proved map.

**T5314 — Cross-branch common-core audit.** Identify theorems shared among P1/P7/P8/P9 and prove branch-specific applicability. No imported statuses.

**T5315 — Selection terminal statement.** Consolidate T5235, including dictionary/history verdict and scope.

**T5316 — Family terminal statement.** Consolidate Block E with S6 three-way split and carrier results.

**T5317 — D-STRAT terminal statement.** Consolidate Block F; state separate gate and exact remaining families.

**T5318 — Structural SM terminal matrix.** S1–S11 with native / conditional / target-shaped / blocked status and every premise dependency. Distinguish author, all-extension and residue cases.

**T5319 — Physical-gate firewall.** 0/54 N-gates unless real physical tests are run and independently recorded.

**T5320 — Final adoption packet (AD-45).** Show SST-83 under every potential adoption choice. Classes remain unchanged. Adoption remains NOT YET.

**T5321 — Final typed graph and exports.** Export ledger, R1 classes, finite/parametrised universes, grammars, census, τ ladder, D-STRAT, SST-83 and STRUCT83 with stable schemas and hashes.

**T5322 — Independent re-propagation of STRUCT83.** Independently recompute every cell. Exact match required.

**T5323 — What SST-83 does not say.** Explicitly list non-claims: dynamics, values, masses, mixing, N-gates, adoption and native status of unresolved residues.

**T5324 — Exact next tasks.** Define T5341 onward ordered by mathematical dependency. Do not create new tasks inside T5171–T5340.

**T5325 — Final structural report.** Terminal theorem or exact non-closure verdict, scope, non-claims, blockers, branch deltas and next pointer T5341.

## Block H — verification, reproducibility and delivery (T5326–T5340)

**T5326 — Clean compile.** Offline Maven; exit code, Java/Maven versions, duration and warnings.

**T5327 — Focused Maven tests.** Session83 plus Session71–82 critical tests and coverage manifest in one invocation. Report passed, failed, errors and skipped separately.

**T5328 — Independent finite checks.** `check_independent83.py`: line-span witnesses, summands, A1 realisability, cross-ratio, status-cell audit, U83/Ufam counts, fold geometry, characteristics, census, carrier firewall, SST certificates and gate re-propagation.

**T5329 — Session83 verifier.** `verify_session83.py --bundle`: ancestry, hygiene/modes, preregistration ordering, 170 task titles exactly once, no starred PARTIAL, one-status-per-cell, non-triviality certificates, census freeze before comparison, predating quotes and hashes.

**T5330 — Mutation tests.** Hidden dictionary, invented \(H_{\mathrm{unique}}\), vacuous irreducibility, semantic A3 alias, foreign status in matrix cell, harmonic-only holonomy claim, neutral-count convention confusion, census integer used as family count, unregistered comparator constant and starred task left PARTIAL.

**T5331 — Type and graph validation.** Zero violations or exact list.

**T5332 — No-hardcode and source audit.** File and line findings for production builders. Check no SM constants, target multiplicities, target matrices, A3 assumptions or fold dictionary insertion.

**T5333 — Full Maven suite.** Run if resources permit. Otherwise `NOT_RUN_RESOURCE_LIMIT` with exact limit and reason.

**T5334 — CI status.** Report `CI_NOT_RUN` if Co-Scientist cannot launch CI. Do not claim CI success.

**T5335 — Telemetry.** Operations, graph counts, test totals and runtimes, with source of every delta.

**T5336 — Reproduction script.** `tools/session83/reproduce83.sh` from clean checkout. No reliance on uncommitted local files.

**T5337 — Evidence manifest and hashes.** Prompt, ADs, preregistrations, reports, handoff, predating quotes, JSON outputs and bundle.

**T5338 — Bundle and history delivery.** Create `session83.bundle` with refs session80–83 if possible. Verify bundle after creation. Patch and archive are fallback. Give exact fast-forward push commands.

**T5339 — Handoff.** First line states verified bundle outcome. AD-45 NOT YET; S3 frozen; limitations; next pointer T5341.

**T5340 — Independent final audit.** Exactly 170 tasks T5171–T5340; starred tasks terminal; verdicts match evidence; no circular dependency; no SM-derived claim; signed with actual HEAD and tree.

---

# 5. REQUIRED DEPENDENCY ORDER

Task numbering is fixed, but the dependency DAG may require tasks later in numerical order to be executed before earlier-numbered finalisation tasks. Record the actual DAG and execution order.

## Block A

- Preflight and source hashes first.
- Author decisions stored verbatim.
- PR-CHR-83, PR-U83, PR-GFAM-83, PR-LEDGER-83, PR-NUM-3, PR-SST-83 and PR-GATE-18 frozen.
- Every preregistration committed before any result commit.

## Block B

- T5186 and T5187 before Block C and the D-STRAT irrelevance lemma.
- T5188–T5191 before using τ, STRUCT82 or Gmin historical results.
- T5190's R1 alias analysis before any irreducibility claim.
- T5192 before U83 independence or irreducibility.
- T5193 before T5195.
- T5192 finite and parametrised universes before any universe-specific theorem.

## Block C

- T5206 text extraction.
- T5207 frozen readings.
- T5208 dictionary search.
- T5209–T5212 fold geometry.
- T5213–T5214 unique-history test.
- T5215 chirality.
- T5216 classification.
- T5217 core selection theorem.
- T5218–T5232 implementation, countermodels, falsification and comparator-isolation checks.
- T5235 final terminal selection verdict.

No A3-native theorem can rely on an invented dictionary or on the fact that a later fold construction happens to produce an A3 star.

## Block D

- May run in parallel with Block C after T5190.
- Provisional ledger may use v17 plus the preregistered v18 candidate vocabulary.
- Final ledger is reconciled against actual v18 antichains.
- Any new premise requires a versioned ledger addendum and certificate rerun.

## Block E

- PR-GFAM-83 and PR-NUM-3 must precede all evaluation.
- T5256 and T5257 precede independence and irreducibility.
- T5264–T5268 produce the census entries.
- T5260 freezes the complete census **after** T5264–T5268 and **before** any comparison with 3.
- T5261 carrier testing follows the freeze.
- T5258 and T5259 may proceed after the grammar and family universes are frozen.
- S6.completeW and S6.align remain separate.

## Block F

- May run in parallel with C–E after preregistration.
- T5281 precedes T5282–T5284.
- T5186 precedes T5290.
- D-STRAT is not a substitute for A3 or S6.

## Block G

- Build candidate v18 gate and compute antichains using the preregistered premise vocabulary.
- Reconcile ledger with actual v18 output.
- Finalise R1 classes and the disjoint premise partition before SST-83 certificates.
- Then state SST-83, certificates, derivation chain, D-AX/D1, gate matrix and branch integrations.
- Any new premise discovered in v18 forces a versioned ledger correction before theorem closure.

## Block H

All verification and delivery tasks follow the evidence tasks. No claim of completion before tests, independent verifier and mutation tests are run.

If a prerequisite fails, dependants become `BLOCKED_WITH_EXACT_REASON` or `UNDERDETERMINED` unless an independent route is proved.

---

# 6. IMPLEMENTATION REQUIREMENTS

## 6.1 Registered operations

Add registered operations for:

- `line-span-83`;
- `sigma-summand-83`;
- `tau-crossratio-83`;
- `struct-cell-audit-83`;
- `r1-quotient-83`;
- `universe-u83-finite`;
- `universe-u83-param`;
- `gmin-census-u83`;
- `gmin-r1-neutral-83`;
- `fold-reflect-83`;
- `fold-pair-83`;
- `fold-star-83`;
- `chr-reading-83`;
- `dictionary-search-83` (search record only; no map construction);
- `ledger-83`;
- `gfam-grammar-83`;
- `universe-ufam-finite-83`;
- `universe-ufam-param-83`;
- `family-census-83`;
- `carrier-test-83`;
- `theta-character-83`;
- `theta-characteristic-83`;
- `theta-cartan-z5-83`;
- `theta-littleweyl-83`;
- `sst83-certificate-83`;
- `gate-v18`;
- `struct83-matrix`;
- `export-session83`.

Every operation must:

1. Be registered and visible through MathTool.
2. Use typed inputs and outputs.
3. Use exact rationals or algebraic numbers where possible.
4. Record field or characteristic, basis convention and stabiliser convention.
5. Emit certificates.
6. Include positive and negative tests.
7. Be reachable from the typed graph.
8. Route through CCDRFinitePathAlgebra / existing builder chains.
9. Not use a parallel engine.
10. Declare finite versus symbolic scope.

## 6.2 Certificates

**Linear algebra:** exact bases, ranks, kernels, transition matrices and residual checks.

**Fold geometry:** explicit n, m and L; intersection bases; family parity; generated stars; span ranks; Gram degeneracies.

**Line-span theorem:** symbolic proof plus exact witness tests.

**Summands:** decomposition maps, stabiliser action, irreducible summands and rank convention.

**Cross-ratio:** homogeneous formula, affine chart, infinity cases, exact harmonic and non-harmonic witnesses.

**Universes:** finite model data, parametrised family schemas, predicate tables, hashes and non-triviality certificates.

**R1 quotient:** semantic equivalence certificates and countermodels; do not infer global equivalence from finite agreement.

**Independence and necessity:** certified models satisfying all remaining premises; countermodel for each package lacking a proposed necessary class.

**Characteristics:** h list, \(g_1(h,2)\) dimensions, open-orbit witnesses, homogeneous triples and orbit dimensions.

**k=5:** Cartan subspace basis, commuting checks, little Weyl group generators and order, semisimple/nilpotent/mixed data or exact blocker.

**Family census:** definitions, canonicity proofs, values, typed semantics and carrier verdicts.

**SST-83:** premise list with hashes, derivation chain with operation IDs, all endpoint labels and non-claims.

## 6.3 Source discipline

Production builders must not contain:

- SM matrices;
- SM charges or hypercharges;
- the integer 3 as a family target;
- the six \(\Sigma_{SM}\) types as a hardcoded list;
- hardcoded multiplicities;
- A3 as an assumption;
- a fold-to-A0 dictionary;
- a desired family symmetry or alignment;
- expected output tables.

Exact proved invariants may be asserted in tests.

Predating texts are quoted with blob hashes, never paraphrased into stronger statements.

A later author decision cannot become a predating source.

---

# 7. OUTPUT FILES

Produce at least:

- `SESSION83_REPORT_T5171_PLUS.md`
- `SESSION83_HANDOFF.md`
- `docs/prompts/SESSION83_PROMPT_T5171-T5340.md`
- `docs/audit/AUTHOR_DECISIONS_S83.json`
- `docs/audit/SST83_STRUCTURAL_SM_THEOREM.md`
- `docs/audit/CASCADE_HISTORY_ROUTE_S83.md`
- `docs/audit/LINE_SPAN_AND_SUMMANDS_S83.md`
- `docs/audit/PREMISE_LEDGER_S83.md`
- `docs/audit/FAMILY_ENDGAME_S83.md`
- `docs/audit/DSTRAT_CHARACTERISTICS_S83.md`
- `docs/audit/ERRATA_S82_IN_S83.md`
- `docs/audit/TASK5171_PLUS_PREREGISTRATION_LEDGER.json`
- `docs/audit/TASK5171_PLUS_PREMISE_LEDGER.json`
- `docs/audit/TASK5171_PLUS_UNIVERSES.json`
- `docs/audit/TASK5171_PLUS_FAMILY_CENSUS.json`
- `docs/audit/TASK5171_PLUS_DSTRAT.json`
- `docs/audit/TASK5171_PLUS_TYPED_GRAPH.json`
- `docs/audit/TASK5171_PLUS_STRUCT83_MATRIX.json`
- `docs/audit/TASK5171_PLUS_VERIFICATION_SUMMARY.json`
- `docs/audit/PREDATING_QUOTES_S83.json`
- `tools/session83/check_independent83.py`
- `tools/session83/verify_session83.py`
- `tools/session83/reproduce83.sh`
- `session83.bundle`

Additional evidence files may be added. Do not omit a required file because a result is blocked; the file should contain the exact blocker and evidence.

## 7.1 Required report tables

The report must contain:

1. Input state and history reconciliation.
2. AD-40..AD-45 decisions.
3. Errata R2–R5, including semantic selector alias and weaker-test defects.
4. Line-span theorem and \(\Sigma_{SM}\) summand table.
5. Corrected τ ladder.
6. U83 finite census and parametrised families.
7. Gmin raw census, R1-neutral grammar and non-triviality certificates.
8. A3 independence and irreducibility on each declared universe.
9. Predating quotes with blobs, commits and dates.
10. CHR-a..f readings, star type, A3 verdict and G1–G6.
11. Dictionary search for \(D_{\mathrm{fold}}\) and unique-history test for \(H_{\mathrm{unique}}\).
12. Selection terminal verdict.
13. Complete premise ledger with disjoint [SEL]/[FAM]/\(\Lambda_{\mathrm{gen}}\) partition.
14. R1 classes.
15. Gfam census and family independence/irreducibility.
16. Frozen native integer census and carrier verdicts.
17. S6.count / completeW / align terminal table.
18. D-STRAT by k, method, orbit count, completeness and closure.
19. k5 θ-group result or exact blocker.
20. SST-83 statement or exact non-closure verdict.
21. Certificates.
22. Derivation chain S1–S11.
23. Gate v18 changes and STRUCT83 matrix with one status per cell.
24. P1/P7/P8/P9 deltas.
25. All 170 task verdicts, one row each.
26. Verification telemetry.
27. Limitations and next tasks from T5341.

## 7.2 Handoff first line

If the verified bundle is delivered:

`HISTORY: session83.bundle VERIFIED (refs session80..83). The author must fast-forward ccdr-derivation-audit to the session83 ref. Do not upload a squashed snapshot.`

Otherwise, state exactly what is delivered: patch, archive, missing objects or other fallback.

The handoff must also state:

- AD-45 NOT YET;
- S3 line frozen;
- top-level SM NOT_DERIVED unless proved otherwise;
- 0/54 N-gates unless real physical tests were performed;
- exact task pointer T5341.

---

# 8. TERMINAL ACCEPTANCE CRITERIA

Session 83 is complete only if all of the following hold:

1. Exactly 170 tasks, T5171–T5340, each with one verdict.
2. No starred task is `PARTIALLY_PROVEN`.
3. History is reconciled with actual HEAD and every resolving bundle object.
4. Hygiene is repaired from verified history or exact obstruction is recorded.
5. Every preregistration precedes every result commit.
6. Line-span theorem and \(\Sigma_{SM}\) summand theorem are proved or blocked with exact reason.
7. Errata R2–R5 are issued with corrected outputs and verifier checks.
8. The S82 Gmin semantic alias and impossible weaker-test defect are audited.
9. U83 finite and parametrised universes are built, with explicit scope.
10. Every irreducibility claim carries a non-triviality certificate.
11. Vacuous irreducibility is reported as vacuous.
12. The cascade-history route ends with a terminal verdict.
13. No dictionary is invented.
14. \(D_{\mathrm{fold}}\) and \(H_{\mathrm{unique}}\) are separate.
15. G6 credit goes to text-supplied content only.
16. Every \(\Lambda_{\mathrm{gen}}\) member has a verdict, proof or certified model, or exact blocker.
17. Every count is taken modulo R1.
18. [SEL], [FAM] and \(\Lambda_{\mathrm{gen}}\) form a disjoint premise partition.
19. Gfam census, family independence and irreducibility verdicts are delivered.
20. Family census is frozen before comparison with 3.
21. No integer without a carrier counts as a family source.
22. Total-versus-extra neutral multiplicity is resolved explicitly.
23. S6.count, completeW and align remain separate.
24. D-STRAT k=3,4 are completed by characteristics or have exact gaps.
25. k5 has a result or an exact remaining-family blocker.
26. D-STRAT irrelevance lemma for SM selection is stated.
27. SST-83 is stated in form (a) or (b) only if the certificates qualify; otherwise exact non-closure is reported.
28. Complete S1–S11 derivation chain or exact conditional dependencies are provided.
29. STRUCT83 matrix obeys one-status-per-cell and independently re-propagates.
30. No status is imported from P7 to P1/P8/P9 without a proved map.
31. Top-level SM status is honest.
32. 0/54 N-gates unless real physical tests are run.
33. Focused Maven, independent Python, verifier and mutation tests each run, with separate results.
34. Bundle or exact fallback, handoff and next pointer T5341 are delivered.

---

# 9. FINAL RESPONSE FORMAT

The final response to the author must contain, in this order:

1. **SST-83 statement or exact non-closure verdict.** One paragraph. Explicitly state form (a), form (b), or `SST83_NOT_CLOSED_WITH_EXACT_REASON`.
2. **Selection terminal verdict (T5235).** Include dictionary and unique-history outcomes.
3. **Family terminal verdict.** S6.count, completeW and align separately.
4. **\(\Lambda_{\mathrm{gen}}\) verdict table.** One line per member, with class, verdict, evidence and served S-components.
5. **[SEL] and [FAM] classes.** R1 membership, independence, necessity and irreducibility scope.
6. **D-STRAT status.** k=3, k=4, k=5 and irrelevance lemma.
7. **Errata issued.** Old result, new result and affected nodes.
8. **Verification numbers.** Compile, Maven, Python, verifier, mutation tests; passed, failed, errors and skipped separately.
9. **Commit chain, bundle outcome and hygiene.** Actual HEAD, tree, parents, preregistration ancestor, bundle refs or exact fallback.
10. **AD decisions and adoption packet.** AD-40..AD-45, with AD-45 NOT YET.
11. **Next pointer T5341.** Ordered by mathematical dependency.

Never claim that a structural theorem is a native Standard Model derivation unless every required premise and stage is actually derived.

Never claim physical verification from structural algebra.

Never claim CI success when CI was not run.

---

# END OF SESSION 83 PROMPT — T5171–T5340 (EXACTLY 170 TASKS)
