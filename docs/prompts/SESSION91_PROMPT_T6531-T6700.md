# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 91 — 170-TASK DECISIVE FULL STRUCTURAL / ALGEBRAIC STANDARD-MODEL DERIVATION
## SST-91: FORCED UPDATE UNDER AD-104, NATIVE Q-SELECTION FROM THE BUILDING STAR, VERTEX-FIBRE TRANSPORT AND HOLONOMY, AND A FRAME-SPACE FAMILY CARRIER

| Item | Value |
|---|---|
| Session | 91 |
| Allocation | **T6531–T6700, exactly 170 tasks** |
| Date | 19 December 2026 |
| Repository | `https://github.com/rakovpublic/algebraphysicsflows` |
| Branch | `ccdr-derivation-audit` |
| Task pointer | T6531 |
| Mode | Structural / algebraic, implementation-first, terminal-theorem |
| Primary scope | P7 Standard-Model structural chain |
| Governing policy | STRICT (AD-94) |
| Comparator policy | SPLIT_ALL, reported separately |
| Primary cascade branch | CDT; CST and CFS remain independent alternatives |
| New decision state | AD-104–107 answered; AD-108–112 evaluated as specified below |
| Adoption state | Nothing adopted; AD-97 remains NOT YET |
| Next task pointer | T6701 |

---

# 0. MISSION AND NON-NEGOTIABLE RULES

## 0.1 Mission

Session 90 converted several broad research bottlenecks into explicit mathematical residuals. Session 91 must now attack those residuals with typed constructions, exact proofs, countermodels, independent verification, and executable integration through the existing project architecture.

Session 91 has five principal research objectives:

1. **B1 — Cascade update:** establish the strongest mathematically valid update theorem under the AD-104 state type.
2. **B2 — Native Q-selection:** determine whether the native building star supplies an equivariant Witt-frame reduction and a native selector \(x\mapsto Q_x\in\mathrm{Gr}_2(L_x)\).
3. **B3 — Vertex-fibre transport:** construct typed-composable transport, compute its full holonomy and phase structure, and decide whether a native \(3+2\) Levi reduction exists.
4. **Orientation:** replace Session 90's vacuous overlap check with actual non-empty geometric and transport overlaps, then compute orientation monodromy.
5. **B4 — Family carrier:** construct the correct compact frame-space carrier, bundles, and a genuine Fredholm family if its hypotheses can be established.

The session must also repair and verify the Session 90 provenance/release defects.

The desired result is the strongest structural theorem or exact no-go supported by the evidence. The session must not force a positive result.

## 0.2 Session 90 baseline: residuals to resolve

The following Session 90 labels are the starting point. Cite and re-use the existing proofs and certificates wherever appropriate; do not repeat the underlying computations except as regression.

| Layer | Session 90 result | Session 91 target |
|---|---|---|
| UPDATE | `UPDATE_UNDERDETERMINED[{U0,U1}; BASE + COMM]` | `UPDATE_FORCED_GIVEN[AD-104; exact hypothesis class]`, or exact failure |
| SPECTRAL | `SPECTRAL_FLAG[U0]` under S-EIG-1 | Compare with S-FRAME under the AD-104 measure state |
| A1 edge | `CONDITIONAL[frame / real structure ι ∈ U(5)/O(5)]` | Native building-star selector, or conditional Q with exact stabiliser |
| D_FOLD | Equivalent to the choice of \(Q\subset L_x\), \(\dim Q=2\) | Determine whether the building star makes that choice native |
| ORIENTATION | `ORIENTATION_TORSOR` with a vacuous overlap check | Non-vacuous overlap consistency or monodromy obstruction |
| X_GAUGE | `LINK_TORSOR[U(1), charge 2]` | Full abelian and non-abelian transport residual |
| POLAR | `TRANSPORT_SINGULAR[native edges]`, 258/258 | Cite; do not repeat except as regression |
| FAMILY | `UNDERDETERMINED`, diagnostic `INDEX_ONLY` | Correct compact carrier and a multiplicity theorem, or exact failure |
| SST-90 | STRICT: `SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]`; SPLIT_ALL: `SM_STRUCT_CONDITIONAL[P*;Q*;L1..L4]` | Recompute using Session 91 task verdicts only |

Session 90's central observations are not new Session 91 hypotheses. They are inherited results with the exact scope specified in the Session 90 reports.

## 0.3 CCDR hard-core invariants — do not alter

The hard core remains:

- Local asynchronous dimensional reduction.
- One dimension is reduced per local fold.
- The formal reduction is \(k\to k-1\).
- Saturation is represented by \(\chi_D^{\mathrm{sat}}\to1\).
- The process is local and asynchronous, not a globally synchronous collapse.

These remain formal premises under AD-54. Session 91 investigates what they imply; it does not strengthen or replace them.

Do not:
- replace one-dimension-per-fold reduction with a multi-dimensional collapse;
- replace the collapse mechanism with oscillating crystallisation or a time-crystal mechanism;
- assume a global update order from local asynchronous rules;
- silently promote an extra geometric, measure, spectral, or transport assumption into the hard core.

Multi-dimensional event readings are reported separately under AD-59.

Keep the six quantities separate:

- \(n_{\rm enc}\)
- \(n_{\rm geom}\)
- \(n_{\rm large}\)
- \(n_{\rm retrig}\)
- \(N_{\rm events}\)
- \(n_{\rm peaks}\)

Numerology firewall:
- No rates, times, couplings, masses, or cosmological numbers enter or leave this session.
- The 0/54 N-gates remain unchanged.
- No physical parameter fit is a substitute for the structural theorems.

Nothing is adopted. AD-97 remains NOT YET.

## 0.4 AD-104 state model: binding and precisely scoped

AD-104 fixes the intended state representation:

\[
\mathrm{CascadeState}_k=(K_k,\mu_k,M_k,h_k),
\]

where:

- \(K_k\): geometric body / complex;
- \(\mu_k\): transported physical measure;
- \(M_k\): covariance derived from \(\mu_k\);
- \(h_k\): fold history.

The geometric update and measure update are separate:

\[
K_{k+1}=F_k(K_k),
\qquad
\mu_{k+1}=(F_k)_\#\mu_k.
\]

A uniform-on-body measure \(u_{K_k}\) is stored as a separate `ReferenceMeasure`. It must never silently replace the transported physical measure \(\mu_k\).

Covariance is derived from the transported measure using an explicit normalisation convention. If \(\mu\) is a probability measure,

\[
M(\mu)=\int_K(x-\bar x_\mu)\otimes(x-\bar x_\mu)\,d\mu(x).
\]

If the source theory instead supplies a nonzero finite positive measure, either:
- retain its total mass as part of the typed state and define the normalised covariance explicitly; or
- prove that normalisation is native and does not discard a relevant physical degree of freedom.

Do not assume that the density expression in Synthesis v3.9 automatically defines a probability measure.

**Provenance:** AD-104 is `EXPLICIT_USER_DECISION`. It is not derived from the one-dimension-per-fold hard core.

### Important terminology distinction

AD-104's `AFF` state choice means that \(\mu_k\) is a transported measure component.

The barycentric theorem additionally uses three mathematical properties of the update operator. Give them distinct names:

- `AFFINE_MAP`: the measure-update map preserves finite convex combinations;
- `WEAK_STAR_CONTINUOUS`: the map is continuous for the declared weak* topologies;
- `DIRAC_COMPATIBLE`: point masses move by the fold, \(U(\delta_x)=\delta_{F(x)}\).

Do not conflate AD-104's `AFF` state-type premise with these three mathematical properties. Prove which properties follow from existing source definitions and which must remain explicit conditional hypotheses.

## 0.5 AD-105 D_FOLD reduction: binding wording

Accept the Session 90 reduction:

\[
D_{\rm FOLD}\equiv\text{selection of }Q\subset L_x,
\qquad \dim Q=2.
\]

Use this wording:

> D_FOLD is parameterised by a choice of Q; it has not been shown to select Q natively.

The new target is:

\[
x\longmapsto Q_x\in\mathrm{Gr}_2(L_x).
\]

The field and real/complex type of \(Q\) must be resolved before selecting a Grassmannian or defining the family bundles. Do not assume the type merely because a particular index construction is convenient.

## 0.6 AD-106 transport composition: binding

Do not impose triangle plane equality as a universal axiom.

Distinguish:

1. **Typed composability:** required. If \(\Phi_{xy}:E_x\to E_y\) and \(\Phi_{yz}:E_y\to E_z\), then \(\Phi_{yz}\circ\Phi_{xy}\) is well-typed.
2. **Defined triangle holonomy:** required for every triangle on which triangle holonomy is claimed.
3. **Identity triangle holonomy:** not required for a general connection. This is an additional flatness condition.
4. **Plane equality at a shared vertex:** not a universal axiom. Edge-dependent planes may be related by comparison isomorphisms.

In particular, do not require

\[
Q_y^{(yx)}=Q_y^{(yz)}
\]

for every triangle. Investigate comparison maps between the edge-dependent fibres.

A connection may be non-flat. Nontrivial triangle holonomy is not, by itself, a failure of composability.

## 0.7 AD-107 frozen datasets

Keep both:
- LCG generic sample plus W90 as the frozen dataset for the update-law subproblem;
- TS89 as the historical regression and structural dataset.

LCG + W90 do not replace TS89 globally.

Freeze:
- LCG seed;
- generator and version;
- state-generation rules;
- sample hash;
- exact sample size and exclusions;
- W90 exact coordinates;
- W90 perturbation protocol;
- TS89 states and identifiers.

List every historical result not rerun.

## 0.8 Required status vocabulary

Carry the Session 90 status vocabulary.

Existing:
- `PROVEN_AND_IMPLEMENTED`
- `PROVEN_COMPUTER_ASSISTED`
- `PARTIALLY_PROVEN`
- `CONDITIONAL`
- `NUMERICAL`
- `FALSIFIED`
- `NO_GO`
- `NO_GO_SCOPED`
- `UNDERDETERMINED`
- `BLOCKED_WITH_EXACT_REASON`
- `OPEN`

New Session 91 labels:

**Update**
- `UPDATE_FORCED_GIVEN[premise; hypothesis class]`
- `HYPOTHESIS_NECESSARY[h; countermodel]`
- `UPDATE_UNRESOLVED[exact reason]`

**Selection**
- `STAB_REDUCTION[tensor → subalgebra]`
- `A1_CANONICAL[building]`
- `A1_CONDITIONAL[Q supplied; residual stabiliser]`
- `MATCHING_NATIVE[G_k]`
- `MATCHING_SUPPLIED`

**Transport**
- `TRANSPORT_COMPOSABLE[fibre]`
- `HOLONOMY[full group; phase kernel; permutation image]`
- `LEVI_REDUCIBLE[section]`
- `LEVI_IRREDUCIBLE[witness]`
- `RESIDUAL_UNIFIED[X_GAUGE ≡ D_FOLD]`

**Orientation**
- `OVERLAP_NONVACUOUS[n; overlap definition]`
- `FLIP_INNER[Spin(10) ambient]`
- `ORIENTED_BY[transport | star | cascade]`
- `MONODROMY_OBSTRUCTED[class]`

**Family**
- `CARRIER_COMPACT[space]`
- `FREDHOLM_FAMILY[operator; fibration]`
- `INDEX_WITH_MULTIPLICITY[theorem]`
- `INDEX_ONLY`

Do not use a new label to hide a weaker underlying status. The typed terminal must still preserve provenance, scope, and evidence type.

## 0.9 ★ terminal discipline

Every ★ task must end with one terminal verdict:

- proved;
- conditional;
- no-go / scoped no-go;
- underdetermined;
- blocked with exact reason;
- not derived.

The following are not terminal for a ★ task:
- `PARTIALLY_PROVEN`
- `RECORDED`
- `RECORDED_POST_HOC`
- `CARRIED`
- `OPEN`

The verifier must report zero ★ tasks with non-terminal verdicts.

A ★ task can terminate as `BLOCKED_WITH_EXACT_REASON` when a required prerequisite fails. It must state the exact missing object or theorem.

## 0.10 Anti-laundering rules

Rules 1–54 are carried, provided their authoritative text is retrieved and hash-verified during preflight.

New binding rules:

**Rule 55 — ★ terminal discipline.** Every ★ task ends with a terminal verdict.

**Rule 56 — Preregistration precedence.** The S91-PREREG commit changes no file under `groupimp/src/main/`, is an ancestor of S91-FLOW, and contains every PR file. Otherwise acceptance fails.

**Rule 57 — No invariant-data search for Q.** Th 4 excludes a selector from data invariant under the full U(5) stabiliser. Every selector proposal must identify the tensor it uses and the exact stabiliser reduction. Invariant-only selectors are rejected without computation.

**Rule 58 — Typed composability.** Every transport has exact source and target fibres. Every path used in a composition is well-typed. Triangle holonomy must be defined wherever triangle paths are used. Flatness is separate.

**Rule 59 — Identification is not a connection.** A representation intertwiner identifies fibres. Gauge links are group-valued fields relative to that identification. State both abelian and non-abelian residuals.

**Rule 60 — Non-vacuous overlaps.** Every consistency claim reports its overlap definition and actual overlap count. An empty overlap set proves no compatibility statement.

**Rule 61 — Release completeness.** The delivered ref and upload package contain tools, evidence, preregistration files, and all prior fixes. A full zip must equal the tree, or split zips must have a union manifest checked against `git ls-tree -r`.

**Rule 62 — State-component read sets.** Every state operation declares which component of `CascadeState` it reads. A reference measure never substitutes for transported \(\mu\).

**Rule 63 — Realisation equivariance.** Building, Fock-coordinate, and Witt-frame results must transform covariantly under Spin(10) or U(5) changes of realisation. Random exact conjugations are tests, not proofs of continuous-group equivariance.

**Rule 64 — Diagram from T-verdicts.** Every diagram arrow is a declared function of named Session 91 task verdicts. Earlier-session operation statuses cannot be direct diagram sources.

**Rule 65 — Family-source firewall.** Family number cannot be inferred from stabiliser cardinalities, history counts, label counts, orbit counts, or \(\dim N\).

**Rule 66 — Q-type gate.** The field, real/complex dimension, inner product, projector type, and complement type of \(Q\) must be resolved from the native definitions before choosing a Grassmannian or constructing family bundles. If unresolved, all dependent constructions are conditional or blocked.

**Rule 67 — Full stabiliser.** A permutation group such as \(S_5\) is not assumed to be the full stabiliser of a set of complex lines. Compute the continuous phase kernel, connected stabiliser, finite signed/permutation part, and permutation image separately.

**Rule 68 — Holonomy layers.** Separate full holonomy, its central phase kernel, its action on the five lines, and any finite signed-permutation representation. A finite permutation image does not imply finite full holonomy.

**Rule 69 — Admissible modification classes.** Separate vertex gauge transformations, changes of torsor representative, and additional independent gauge link fields. Only the first two are native comparison classes unless the third is independently derived.

**Rule 70 — Family fibration and vertical operator.** A compact parameter space is not by itself a Fredholm family. Define the carrier map, compact fibres, vertical tangent structure, operator family, twisting bundles, and ellipticity before computing an index.

## 0.11 Do not repeat except as regression

Do not re-run the following completed Session 90 computations except as explicitly assigned regression:

- Session 90 Theorems 1–7;
- Session 90 native polar singularity tests on 258 native edges;
- Session 90 COMM / AFF / BODY candidate tables;
- S89 LOCAL orientation tables;
- S89 L2 \(2^{21}\) search unless the pool changes;
- S88 EDGE-LEVI computation;
- S86 closure enumeration;
- k=5 D-STRAT classification.

Cite exact artefacts and provenance. Do not copy their status into the Session 91 verdict without checking the applicable dependencies.

---

# 1. INPUT STATE, REPOSITORY PREFLIGHT AND PROVENANCE

## 1.1 Repository preflight

The last public branch state verified during prompt preparation was:

`4e326c249dc6c83a61818dff963e57c2a3e8b5af`

The following historical S90 identifiers were supplied:

| Ref | Identifier |
|---|---|
| S90-MERGE | `4b4a297d4eda8ce51fa9d2371e9f95b1fc7f0f96` |
| S90-FLOW | `0d2bafcc` |
| S90-G2 | `39586669` |
| S90-RESULTS | `91b04eea1e95bdfb48bb0c0d371396c48c65ed64` |

Expected refs: session80–86 and session88–90. Session87 is void per AD-86.

At execution, do not assume these refs are available. Resolve every abbreviated ref to a full SHA from the actual bundle or repository.

Run:

```bash
git status --short
git branch --show-current
git rev-parse HEAD
git rev-parse origin/ccdr-derivation-audit
git show -s --format=fuller HEAD
git show -s --format=%T HEAD
git log --graph --oneline --decorate -20
git ls-tree -r --full-tree HEAD
```

Record:
- branch;
- HEAD SHA;
- parent SHAs;
- tree SHA;
- origin SHA;
- working tree status;
- runtime versions;
- operation count;
- graph node and edge counts;
- task pointer.

Machine-readable output is mandatory.

## 1.2 Authoritative inherited rulebook

Before implementation, locate the authoritative source for Rules 1–54 and the complete AD-1..AD-103 decision history.

Required inputs include:
- `AUTHOR_DECISIONS_S90.json`;
- the exact S90 audit containing H1–H8;
- the complete rulebook for Rules 1–54;
- Session 90 prompt and reports;
- Session 90 handoff;
- the S90 theorem and evidence files.

Do not assume that `Session90_audit.md` is at repository root. Locate its exact tracked path using the tree and history. Record the file path, blob SHA, source commit and contents.

If the authoritative rulebook cannot be located, record:

`BLOCKED_WITH_EXACT_REASON[authoritative inherited rulebook unavailable]`

The explicit rules in this Session 91 prompt remain binding, but do not claim verified compliance with missing inherited rules.

## 1.3 Session 90 provenance and release defect

At prompt preparation, the public branch's `4e326c24...` tree had the following reported differences from S90-RESULTS `91b04eea...`:

- 113 files changed;
- +38 / −5912 lines;
- Session 90 tools removed;
- Session 90 evidence and PR files removed;
- S90-G2 writer fix reverted;
- `pax_global_header` appeared;
- S90-MERGE was not reachable from the public commit inspected.

The files reported missing from the public branch included:

- `tools/session90/check_independent90.py`
- `tools/session90/ops90.tsv`
- `tools/session90/register_ops90.py`
- `tools/session90/reproduce90.sh`
- `tools/session90/verify_session90.py`
- `tools/session90/write_session90.py`
- `docs/audit/evidence/session90/*`
- S90 preregistration files;
- corrected S89 G2 artefacts;
- `.gitattributes` from the verified S90 tree.

The S90 Java code and the S89/S90 registrations were reported present on the public tree. Re-verify this rather than assuming it.

## 1.4 Session 90 bundle and merge — mandatory H1 repair

Verify `session90.bundle`:

```bash
git bundle verify session90.bundle
git bundle list-heads session90.bundle
```

Resolve:
- S90-MERGE;
- S90-FLOW;
- S90-G2;
- S90-RESULTS;
- refs session80–86;
- refs session88–90.

Every ref must resolve to a full 40-character SHA.

### T6533 merge rules

Create an actual two-parent merge between:
- the current public branch state `4e326c24...`;
- the verified S90-RESULTS state `91b04eea...`.

The result must restore:
- S90 tools;
- S90 evidence;
- S90 preregistration files;
- S90-G2 fix;
- corrected S89 ablation and typed-graph JSON;
- `.gitattributes`;
- removal of the unwanted `pax_global_header`.

**Do not use `git merge -s ours` as proof of integration.**

Do not create a commit with an arbitrary tree and call it a merge without auditing the actual contents.

Use a normal two-parent merge or a carefully documented equivalent integration. Preserve current public changes that are not contained in the S90 result. Inspect the complete merge diff and confirm both parents.

Record:
- full merge SHA;
- full tree SHA;
- ordered parent SHAs;
- exact file restoration list;
- exact retained public-branch changes;
- all conflicts and resolutions.

## 1.5 Session 90 baseline reproduction

The verified S90-RESULTS report states:

- SHA256SUMS: 9/9;
- focused `Session90CriticalDerivationTest` plus coverage manifest: 8/0;
- `check_independent90.py`: 14/14;
- `verify_session90.py`: 34/34, mutants 25/25;
- regression: 78/0, but S70–S79 were not run;
- Lean S90Certificates: 12 theorems;
- negative controls: 1/1;
- pre-existing `ConcreteAlgebrasTest#all1880…` NPE documented.

Re-run the prescribed baseline on the restored merged tree. Record any mismatch rather than rewriting S90's historical report.

## 1.6 Session 90 mathematical results to carry

Cite the exact S90 reports and certificates:

**Th 1 — compression equals pushforward.**

For the coordinate projection \(F\),

\[
\operatorname{cov}(F_\#\mu)=F\,\operatorname{cov}(\mu)\,F^{T}.
\]

**Th 2 — SPECTRAL-FLAG.**

Under the S-EIG-1 condition, a simple lowest eigenvalue and the appropriate eigenvector fold, compression gives the spectral flag. It is conditional on the eigenvector condition and does not establish S-FRAME.

**Th 3 — update ambiguity.**

BASE + COMM admits U0 and U1. AFF selects U0 within the Session 90 candidate class; BODY selects U1. AFF ∧ BODY has no model in that candidate table.

The LCG sample showed 139/3977 strict next-fold disagreements. W90 remained stable under the stated perturbation protocol.

**Th 4 — no U(5)-invariant real structure.**

The u(5) stabiliser acts on \(L_x\simeq\mathbb C^5\) irreducibly of complex type. The computed antilinear commutant is zero. Therefore the tested invariant-data route does not produce the required real structure or real two-plane.

**Th 5 — native polar singularity.**

The polar map \(A=P_{Q_y}|_{Q_x}\) vanishes on all 258 native oriented edges.

**Th 6 — intertwiner torsor.**

The tested \(\mathfrak{su}(2)\)-intertwiner space is one-dimensional, with \(T=\sigma\circ j\). The unitary representatives form a U(1)-torsor with the reported charge-two central action.

**Th 7 — inner Spin(10) reversal.**

The reversal is implemented by an ambient Spin(10) element with determinant \(-1\) on the oriented centre plane. The corrected status is `FLIP_INNER[Spin(10) ambient]`, not a claim that the reversal belongs to the derived gauge group.

Additional inherited results:
- D_FOLD reduction: the edge depends only on Q.
- Three frame choices give three distinct A1 edges.
- 94 triangle candidates; the Session 90 plane-equality check found 60 compatible triangles.
- Session 90 action groupoids \([H_{d,k}/S_d]\) have one orbit in the reported cases.
- \(\operatorname{Ext}^1_h=1\), \(\operatorname{Ext}^1_{lc}=0\).
- Betti sequence: \([1,1,1,2,2,2,2,2,1,1,1]\).
- Corrected ablation totals: 522 / 18 / 396 / 24.

Do not treat the 60/94 plane-equality result as proof that 34 triangles cannot support typed transport by comparison maps.

## 1.7 Session 90 audit findings H1–H8

| ID | Finding | Required Session 91 action |
|---|---|---|
| H1 | Public 4e326c24 dropped S90 tools/evidence and reverted G2 | Restore through S91-MERGE; check_public_tree.py |
| H2 | Source zip was 2899/16989 files but called `git archive` | Full zip == tree, or verified split union manifest |
| H3 | PREREG was committed after FLOW | Git-verified PREREG ancestor of FLOW |
| H4 | Diagram status sourced from old operations; coherence → NPU/A3 status was wrongly sourced | Diagram is a function of S91 T-verdicts |
| H5 | S90 overlap set was empty; `FLIP_IS_GAUGE` was too strong | Non-vacuous overlaps; use `FLIP_INNER` |
| H6 | U(1)-only transport residual omitted non-abelian links | State both abelian and non-abelian residuals |
| H7 | Family carrier was finite/combinatorial, not physical frame space | Build the type-correct carrier over the frame space |
| H8 | 11 of 83 ★ tasks had non-terminal statuses | Rule 55; zero violations |

## 1.8 Required inputs

Retrieve and inspect:

- `SESSION90_REPORT_T6361_PLUS.md`
- `SESSION90_HANDOFF.md`
- `SST90_LAYERED_STRUCTURAL_SM_THEOREM.md`
- `UPDATE_LAW_S90.md`
- `FRAME_FREE_SELECTION_S90.md`
- `ORIENTATION_S90.md`
- `EDGE_TRANSPORT_S90.md`
- `FAMILY_CARRIER_S90.md`
- `PROVENANCE_S90.md`
- `AUTHOR_DECISIONS_S90.json`
- the complete Rules 1–54 source;
- the exact `Session90_audit.md` path and blob;
- `docs/audit/evidence/session90/*`;
- `tools/session90/*`;
- `Session90{Update,Spectral,Orientation,Transport,Family,Terminal,Export}.java`;
- `Session89*.java`;
- `Session88Clifford.java`;
- S85 TransitionState objects, G_k matching and fold address;
- U86-BLD building operations;
- predating source texts and their exact blobs:
  - CCDR v7.10, blob `6ed06504`, paragraph 120;
  - Synthesis v3.9, blob `9ac4bba1`, paragraph 655.

The author maintains the predating texts. Session 91 quotes them but does not amend them.

---

# 2. AUTHOR DECISIONS — SESSION 91

## 2.1 Carried and answered decisions

AD-1..AD-75 remain carried with their recorded answers.

Binding values include:
- AD-41: STRICT;
- AD-47, AD-51, AD-57, AD-64, AD-65, AD-70: NOT YET;
- AD-75: NO;
- AD-58: S-FRAME primary;
- AD-59: no grouping;
- AD-60: FSB conditional only;
- AD-61: projection is not a connection;
- AD-62: listed OG+ bundles native;
- AD-86: Session 87 void;
- AD-87: Stream T reopened;
- AD-94: STRICT governs.

## 2.2 AD-104–107 — answered and binding

| AD | Author answer | Binding consequence |
|---|---|---|
| AD-104 | AFF for \(\mu_k\), BODY for \(K_k\), no conflation | `CascadeState=(K,μ,M,h)`; \(K'=F(K)\); \(\mu'=F_\#\mu\); \(M\) from transported μ; reference measure separate |
| AD-105 | YES, as a reduction | \(D_{\rm FOLD}\) is parameterised by Q; Q is not yet canonically selected |
| AD-106 | NO to universal plane equality; YES to typed composability and defined holonomy | Comparison maps allowed; flatness optional |
| AD-107 | NO to replacing TS89 globally; YES to LCG + W90 for update subproblem | Both datasets retained and frozen |

## 2.3 Pending author decisions and defaults

| AD | Question | Status/default |
|---|---|---|
| AD-76..84 | S87/S88 items | YES as recorded |
| AD-85 | Uniform algebra/Lorentz split | PENDING; keep a separate SPLIT_ALL record |
| AD-88 | Cascade arrow orients edges | Evaluate as a reading |
| AD-89 | S-EIG-1 selector | Evaluate as a reading; S-FRAME remains primary |
| AD-90 | X_TENSOR^alg in B | YES |
| AD-91 | Fold-reflection transport | Scoped no-go under AD-95 |
| AD-98 | SPECTRAL-FLAG as a reading | Evaluate as reading; conditional on U0 and S-EIG-1 |
| AD-99 | Measure \(\mu_k\) candidate | Now governed by AD-104 |
| AD-100 | Orientation torsor terminal | YES only with non-vacuous overlap consistency |
| AD-101 | X_GAUGE centre-valued link residual | YES, extended by non-abelian residual |
| AD-102 | DF-SPEC candidate | Not natively definable unless Block C finds a non-scalar tensor |
| AD-103 | Narrative evidence acceptance | YES; extended by Rule 64 |

## 2.4 New AD-108–112

| AD | Question | Default |
|---|---|---|
| AD-108 | May the native building star reduce U(5) to its Weyl stabiliser? | Evaluate as a reading; native only if AD-62 and Rule 63 pass |
| AD-109 | Is \(\Phi_{xy}=\mathrm{id}_N\oplus T_{xy}\) the composable candidate? | Candidate only; must pass all tests |
| AD-110 | If canonical holonomy has no Levi reduction, unify X_GAUGE and D_FOLD residuals? | YES as a residual statement; no adoption |
| AD-111 | Use \(\Lambda(5)\) and the correct Q-space for a compact family carrier? | Candidate only; Rule 66 and Rule 70 apply |
| AD-112 | Bundle-authoritative release and public-tree verification? | YES |

Record all decisions in:

`docs/audit/AUTHOR_DECISIONS_S91.json`

Do not mark pending items answered or adopted merely because their defaults are used in a comparison.

---

# 3. MATHEMATICAL TARGETS

## 3.1 B1 — State and update law (Block B)

### State

Implement:

\[
\mathrm{CascadeState}_k=(K_k,\mu_k,M_k,h_k)
\]

plus a separate `ReferenceMeasure` \(u_{K_k}\).

Every operation declares its read set:
- `K_ONLY`
- `MU_ONLY`
- `M_ONLY`
- `HISTORY_ONLY`
- explicit combinations.

`M` is derived from \(\mu\), with a stated normalisation and support convention.

### Barycentric uniqueness theorem

Let K and K' be compact metrisable spaces and let

\[
F:K\to K'
\]

be continuous.

Let \(\mathcal P(K)\) denote Radon probability measures on K with the weak* topology.

Suppose

\[
U:\mathcal P(K)\to\mathcal P(K')
\]

satisfies:

1. `AFFINE_MAP`: U preserves all finite convex combinations;
2. `WEAK_STAR_CONTINUOUS`: U is weak*-continuous;
3. `DIRAC_COMPATIBLE`:

\[
U(\delta_x)=\delta_{F(x)}
\quad\forall x\in K.
\]

Then

\[
U=F_\#.
\]

Proof:
- finite-support probability measures are weak*-dense in \(\mathcal P(K)\);
- affinity determines U on every finite-support measure;
- the Dirac condition gives \(U(\sum_i a_i\delta_{x_i})=\sum_i a_i\delta_{F(x_i)}\);
- this equals \(F_\#\mu\);
- weak* continuity of U and \(F_\#\) extends equality to all measures.

Give the exact hypotheses. Certify:
- K compact metrisable;
- K' compact metrisable;
- F continuous;
- the chosen measure category;
- the weak* topology;
- whether the fold map is continuous at boundaries, singular strata and support changes.

If the actual source measure is finite positive Radon rather than probability, formulate the finite-measure version explicitly. Do not assume probability normalisation without a source justification.

### Three independent hypothesis-necessity countermodels

Each countermodel must satisfy the other two hypotheses and violate only the named one, within a non-degenerate stated domain.

**Affinity countermodel**

On \(K=[0,1]\), \(F=\mathrm{id}\), choose \(\nu=\delta_0\), and define

\[
v(\mu)=\operatorname{Var}_{\mu}(x),
\qquad
U(\mu)=(1-v(\mu))\mu+v(\mu)\nu.
\]

Check:
- \(0\leq v(\mu)\leq1/4\);
- U is probability-valued;
- U is weak*-continuous;
- U preserves every Dirac measure;
- U is not affine.

Supply an exact pair of measures demonstrating failure of affinity.

**Weak* continuity countermodel**

For a compact metric K supporting non-atomic probability measures, decompose

\[
\mu=\mu_{\rm at}+\mu_{\rm na},
\]

where \(\mu_{\rm at}\) is the purely atomic part and \(\mu_{\rm na}\) the atomless part.

For a fixed \(\nu\in\mathcal P(K')\), define

\[
U(\mu)=F_\#\mu_{\rm at}+\mu_{\rm na}(K)\nu.
\]

Verify:
- positivity;
- total mass one;
- finite affinity;
- Dirac compatibility;
- failure of weak* continuity using finite atomic approximations converging to an atomless measure, with a chosen \(\nu\ne F_\#\mu\).

If the actual K does not support non-atomic probability measures, do not pretend this countermodel applies. Construct another valid countermodel in the declared category or prove that no such countermodel exists under the actual domain restrictions.

**Dirac-compatibility countermodel**

For \(0<\epsilon<1\) and fixed \(\nu\in\mathcal P(K')\), define

\[
U_\epsilon(\mu)=(1-\epsilon)F_\#\mu+\epsilon\nu.
\]

Verify:
- finite affinity;
- weak* continuity;
- failure of the Dirac condition on a non-degenerate domain.

State the degenerate cases in which no such countermodel is possible.

**Important:** the BODY-uniform update U1 is a separate competing update law. It is not the affinity-only countermodel because it generally violates both affinity and the Dirac rule.

### Source status of Dirac compatibility

The density expression in Synthesis v3.9 paragraph 655 supports a measure-like input. CCDR v7.10 paragraph 120 supports a geometric occupancy fold. Neither quote automatically says that point masses are transported by \(F_k\).

Therefore:
- quote the exact source if it explicitly supports point-mass transport;
- otherwise record `DIRAC_COMPATIBLE` as an additional part of the AD-104 modelling premise;
- do not invent a source quotation.

### Selector consistency

S-FRAME uses the source expression

\[
U_a=\int(\rho+\cdots)\omega_a,
\]

which is measure-sensitive.

The least-occupancy / area-to-volume condition in paragraph 120 is geometric and reads K.

Under AD-104, determine:
- whether S-FRAME reads \(\mu\), K, or both;
- whether the geometric and measure selectors agree;
- where they disagree on TS89, LCG and W90;
- whether one can be derived from the other.

### S-FRAME versus S-EIG-1

Under U0:
- SPECTRAL-FLAG remains conditional on S-EIG-1;
- S-FRAME remains the primary declared selector under AD-58;
- coordinate deletion is not eigen-deflation unless the folded axis is an eigenvector;
- describe the actual S-FRAME compression and its dependence on the building frame.

### B1 terminal

The terminal must be one of:

`UPDATE_FORCED_GIVEN[STATE_TYPE(AD-104); AFFINE_MAP; WEAK_STAR_CONTINUITY; DIRAC_COMPATIBILITY; exact class]`

or

`UPDATE_UNRESOLVED[exact missing hypothesis or countermodel]`

or another exact terminal justified by the actual result.

AD-104 alone does not prove the mathematical properties of the update map. If those properties are extra assumptions, retain them in the provenance and theorem statement.

Then:
- decide H_UNIQUE locally under each selector;
- rerun TS89 d3/d4 history in projector form;
- keep cross-star history uniqueness for Block C.

## 3.2 B2 — Native Q-selection (Block C)

### Mandatory Q-type gate — Rule 66

Before selecting a Grassmannian or writing the family bundles, recover the exact type of Q from S90 algebra definitions, Java types, and native building operations.

Determine:

1. Is Q a real two-plane in a selected real form \(\mathbb R^5\)?
2. Is Q a real two-plane in the underlying real ten-dimensional space of \(\mathbb C^5\)?
3. Is Q a complex two-plane in \(\mathbb C^5\)?
4. Is Q a different typed module whose dimension is two over another declared field?

Do not infer the answer from the symbol `Gr(2,5)` or from a desired index theorem.

Candidate spaces, only after type verification:

| Q type | Candidate parameter space |
|---|---|
| Real 2-plane inside a selected real form \(\mathbb R^5\) | \(\mathrm{Gr}_{\mathbb R}(2,\mathbb R^5)\) |
| Real 2-plane in the underlying real \(\mathbb R^{10}\) of \(\mathbb C^5\) | \(\mathrm{Gr}_{\mathbb R}(2,\mathbb R^{10})\) |
| Complex 2-plane in \(\mathbb C^5\) | \(\mathrm{Gr}_{\mathbb C}(2,\mathbb C^5)\) |

The corresponding complement N has a different field and rank in each case. State it explicitly.

If unresolved:

`BLOCKED_WITH_EXACT_REASON[Q field and dimension not fixed by native definitions]`

All downstream Q-dependent claims remain conditional.

### Native tensor catalogue

List every already-derived non-scalar object acting on or defining data in \(L_x\), including:

- Peirce / tripotent data;
- Clifford bilinears;
- edge centres \(X_y\);
- building-star subspaces \(N_y,Q_y\);
- transported covariance \(M\);
- S+ filtration pieces;
- all other native tensors found in the actual code and proofs.

Exclude pure scalars and objects invariant under the full U(5) stabiliser.

### Stabiliser reductions

For every catalogue entry:
- compute the subalgebra of u(5) fixing it;
- report dimension and Lie type;
- identify the connected stabiliser;
- identify discrete components;
- identify residual phase subgroups;
- prove whether the intersection of stabilisers fixes a rank-two projector.

A selector must be an equivariant construction from native data, not a basis-dependent choice.

### STAR-FRAME

Investigate whether the native building star at x determines a Witt frame of \(L_x\).

The building star consists of native A1 neighbours of x and their subspaces in \(L_x\), including \(N_y,Q_y\) where those are already natively defined.

Prove or refute:
- the star is native under AD-62;
- the star is independently defined without using the target Q;
- it determines five distinguished Witt lines or an equivalent frame object;
- it is equivariant under the building automorphism group;
- its stabiliser is exactly computed.

**Do not assume the full stabiliser is \(S_5\).**

For a set of five orthogonal complex lines, the stabiliser may retain phase rotations on each line. Compute separately:

- connected stabiliser \(G_{\rm star}^{0}\);
- phase torus or phase kernel;
- finite signed/permutation subgroup;
- quotient acting by permutations of the five lines;
- full stabiliser and its action.

The expected \(S_5\) may be the permutation image only. A Weyl-group description such as \(W(D_5)\) must be proved from the actual bilinear, pairing, sign and parity constraints.

### Realisation equivariance

A concrete embedding of the building in V is a frame realisation.

Prove equivariance symbolically under the relevant Spin(10) action or by a proof on generators. Random exact Spin(10) conjugations with a frozen seed are independent tests and negative controls, not a proof of full-group equivariance.

### Axis matching

Determine whether the native G_k matching or fold address supplies an S5-equivariant matching between box axes and building-star lines.

Possible results:
- `MATCHING_NATIVE[G_k]`
- `MATCHING_NATIVE[fold address]`
- `MATCHING_SUPPLIED`
- `BLOCKED_WITH_EXACT_REASON`

If matching is native, D_FOLD reduces to a native finite datum and Q is the plane of the two folded star lines.

If not, state that D_FOLD remains the choice of Q together with the supplied matching or frame structure.

### Spectral versus star planes

On TS89, LCG and W90:
- determine how often \(E_{\leq2}(M)\) is a star plane;
- distinguish exact matches from approximate or numerical matches;
- compare S-FRAME and S-EIG-1 compatibility with the building;
- report dependence on the state and the selector.

### Three A1 claims

Decide separately:

1. `A1_GENERIC`: a symbolic genericity proof with exceptional locus and codimension.
2. `A1_AVOIDS_LOCUS`: whether the selected planes avoid the prohibited locus over the whole stated domain.
3. `A1_CANONICAL[building]`: whether the selector is native, equivariant and independent of arbitrary frames.

If canonical selection fails:

`A1_CONDITIONAL[Q supplied; residual stabiliser]`

### Locality and history

Construct a native vertex-to-region map using the building star or a chamber set.

Prove the map is:
- well-typed;
- native;
- independent of the target Q;
- consistent on overlaps.

Count actual star overlaps and compare their induced histories.

T6562 tests local uniqueness on a fixed region only. Global uniqueness across overlapping stars is decided after T6586–T6587.

## 3.3 B3 — Vertex-fibre transport and holonomy (Block D)

### Vertex-fibre transport

The candidate is:

\[
\Phi_{xy}=\mathrm{id}_{N_{xy}}\oplus T_{xy}:L_x\to L_y,
\]

where \(N_{xy}\) is the actual common subspace for the edge and \(T_{xy}\) is the derived intertwiner on the complementary Q data.

Do not assume that the N or Q associated with different edges incident at y are literally the same subspace.

For every oriented edge, prove:
- exact source fibre;
- exact target fibre;
- linearity or antilinearity as appropriate;
- isometry or the precise weaker property;
- image equals the required target;
- inverse or reverse-edge relation;
- phase convention;
- compatibility with the native representation.

The formula must be a genuine map on the full fibre \(L_x\to L_y\), not merely a map on an edgewise subspace.

### Lift to S+

Compute:
- \(\operatorname{Hom}_h(S_x^+,S_y^+)\);
- \(\operatorname{Hom}_h(N_{xy},N_{xy})\);
- the required representation intertwiners.

Construct a spinor lift or give the exact projective / obstruction result.

### Typed path composition

For every path \(x_0\to x_1\to\cdots\to x_n\), define

\[
\Phi_{x_{n-1}x_n}\circ\cdots\circ\Phi_{x_0x_1}.
\]

Verify:
- matching source and target types;
- composition is defined on every path in the declared path groupoid;
- identity paths;
- reverse paths;
- associativity;
- compatible phase bookkeeping.

AD-106 does not require identity holonomy.

### Comparison maps

For the 34 Session 90 triangles that failed literal plane equality, examine:

- Hermitian polar comparison inside the shared vertex fibre;
- \(\Lambda^2\)-line comparison;
- comparison induced by \(\Phi\).

For every map:
- define exact domain and codomain;
- determine whether it is invertible;
- classify singular locus;
- prove transformation law;
- record whether it makes the relevant path composition well-typed.

A comparison map need not force equality of the two edge-dependent Q planes.

### Holonomy layers — mandatory correction

Compute and report four distinct objects:

1. **Full holonomy group:** generated by the exact loop transports with the chosen edge representatives and phases.
2. **Central phase kernel:** subgroup of U(1), or the appropriate central group, acting trivially on the permutation of Witt lines.
3. **Permutation image:** action on the five recovered lines, as a subgroup of S5.
4. **Finite signed-permutation representation:** when a native real/Witt frame and sign data are available, compute the discrete signed action separately.

The audit prediction is:

\[
|W(D_5)|=2^4\cdot5!=1920,
\]

with permutation image \(S_5\).

This is a hypothesis to test, not a target to hardcode.

Test first on the 16-label Fock model, then independently on the native complex.

The triangle

\[
(\varnothing,\{0,1\},\{0,2\})
\]

has the audit prediction

\[
\operatorname{diag}(-1)\oplus
\begin{pmatrix}0&-1\\-1&0\end{pmatrix}
\oplus1\oplus1.
\]

Reproduce or refute it from the transport definitions. Do not insert the matrix as an expected result in production code.

Do not state that the full holonomy group has order 1920 merely because the permutation or signed-permutation representation has that order. Arbitrary edge phases can make the full group infinite or dense in a compact subgroup.

### Phase independence

Prove whether changing edge phases leaves the permutation image unchanged.

State the exact conditions:
- the phase acts centrally on the relevant fibre;
- it commutes with the underlying line permutation;
- no phase-dependent change of Q or of the intertwiner subspace is introduced.

If these conditions fail, report the actual dependence.

### Cycle basis and triangle holonomy

Compute triangle holonomy on all 94 triangle candidates.

Separately:
- compute a cycle basis for each component;
- verify the reported graph cycle rank \(b_1=65\) using the actual graph;
- generate the holonomy group from a declared cycle basis;
- identify redundant triangle loops;
- do not treat all triangle loops as independent cycle generators.

### Levi reduction

Define the admissible modification classes before deciding reducibility.

**Class A — Vertex gauge transformation**

\[
\Phi'_{xy}=g_y\Phi_{xy}g_x^{-1}.
\]

This changes local trivialisation and conjugates holonomy. It does not change the abstract invariant-subspace question.

**Class B — Intertwiner-torsor representative**

Replace a derived edge intertwiner by another admissible representative in its U(1) or full central torsor, with reverse-edge and path conventions enforced.

**Class C — Additional independent gauge link field**

An arbitrary \(G_{\rm SM}\)-valued link is extra mathematical structure unless independently produced by the native flow. It must not be used to refute a no-go for native transport.

For each class, determine whether holonomy preserves a \(3+2\) splitting.

Report:
- invariant subspace or bundle;
- group action;
- phase dependence;
- whether the reduction is native or supplied;
- proof or exact counterexample.

If the holonomy preserves no admissible 3+2 splitting under Classes A and B:

`LEVI_IRREDUCIBLE[witness]`

If a native selector from Block C is preserved:

`LEVI_REDUCIBLE[section]`

### Residual unification

Under AD-110, if a proved holonomy theorem shows that the canonical transport cannot preserve any admissible Q-section, determine whether the X_GAUGE and D_FOLD residuals are the same obstruction:

\[
\text{coherent section }x\mapsto Q_x\in\mathrm{Gr}_2(L_x)
\]

preserved by the native transport.

Only report

`RESIDUAL_UNIFIED[X_GAUGE ≡ D_FOLD]`

if the equivalence of the two residual problems is proved in both directions. A shared symptom is insufficient.

### Full gauge residual

State separately:
- abelian U(1) torsor/phase ambiguity;
- non-abelian gauge-valued links relative to the identification transport;
- what the native flow supplies;
- what remains an extra field;
- whether any genuine connection candidate passes the complete tests.

## 3.4 Orientation — non-vacuous overlaps (Block E)

S90's overlap set was empty. Session 91 must not repeat a vacuous consistency check.

### Overlap definitions

Compute separately:

1. **Incidence overlaps:** pairs of oriented edges sharing a vertex.
2. **Building-star overlaps:** non-empty intersections of the actual star regions or their associated geometric domains.
3. **Transport overlaps:** pairs of edge/path fibres related by a defined \(\Phi\) map.
4. **Chart overlaps:** actual domains on which orientation and centre transition data are both defined.

Do not conflate these overlap notions.

For each:
- give the exact definition;
- count non-empty intersections;
- identify empty or degenerate cases;
- provide exact overlap objects.

A consistency theorem is permitted only on a non-empty domain with defined transition maps.

### Centre transport and orientation

Determine whether \(\Phi_{xy}\), including its S+ lift where required, carries the centre data \((X_x,X_y)\) from one edge to the next.

Compute:
- orientation transition signs;
- centre transport;
- triangle monodromy;
- cycle-basis monodromy;
- relation to S89 SRC/HT odd cycles.

Use:

`FLIP_INNER[Spin(10) ambient]`

unless a separately derived gauge group is proven to realise the flip.

Do not label an ambient Spin(10) normaliser element as a gauge transformation by default.

### Terminal

One of:

- `ORIENTED_BY[transport]`
- `ORIENTED_BY[star]`
- `ORIENTED_BY[cascade]`
- `ORIENTATION_TORSOR[local system]` with non-vacuous overlap consistency
- `MONODROMY_OBSTRUCTED[class]`
- exact blocked result.

## 3.5 B4 — Family carrier over the correct compact frame space (Block F)

### Frame-space and Q-type gate

The auxiliary frame space is a candidate:

\[
\Lambda(5)=U(5)/O(5).
\]

It is compact, with real dimension 15.

The fibre for Q must be selected from the verified Q type.

Candidate dimensions:

| Q type | Space | Dimension |
|---|---|---:|
| Complex 2-plane in \(\mathbb C^5\) | \(\mathrm{Gr}_{\mathbb C}(2,5)\) | complex 6, real 12 |
| Real 2-plane in \(\mathbb R^5\) | \(\mathrm{Gr}_{\mathbb R}(2,5)\) | real 6 |
| Real 2-plane in \(\mathbb R^{10}\) | \(\mathrm{Gr}_{\mathbb R}(2,10)\) | real 16 |

Do not select one until Rule 66 is satisfied.

### Candidate fibration

Do not use a bare product \(\Lambda(5)\times\mathrm{Gr}(2,5)\) without defining how the two factors transform.

Investigate an associated bundle:

\[
\mathcal E=U(5)\times_{O(5)}\mathcal G_Q
\longrightarrow U(5)/O(5),
\]

where \(\mathcal G_Q\) is the Q-space whose type was established in Block C.

Examples, not assumptions:
- if Q is a complex 2-plane, \(\mathcal G_Q=\mathrm{Gr}_{\mathbb C}(2,\mathbb C^5)\), with the natural O(5) action;
- if Q is a real 2-plane in a chosen real form, \(\mathcal G_Q=\mathrm{Gr}_{\mathbb R}(2,\mathbb R^5)\);
- if Q is a real plane in the underlying \(\mathbb R^{10}\), use the corresponding real Grassmannian and action.

Prove that the action is well-defined and the associated bundle exists.

A compact base and compact fibre give a compact total space when the fibration is a genuine locally trivial bundle with the stated hypotheses. Verify these hypotheses.

### Bundles

Construct the tautological Q and complement N bundles with the correct field and rank.

For example, only if Q is a complex rank-two subbundle of a complex rank-five bundle:

- Q: complex rank 2;
- N: complex rank 3.

If Q is real, report real ranks and any complexifications separately.

Construct S+ as an associated bundle only after its representation and transition functions are defined.

Compute Chern/Stiefel–Whitney data appropriate to the actual bundle type. Do not report Chern classes for a real bundle without specifying its complexification.

### Physical versus auxiliary frame actions

Distinguish:
- physical Spin(10) action;
- U(5) stabiliser action;
- building-star stabiliser;
- auxiliary frame relabelling;
- finite S_d history action.

Prove which quotient is physical and which is merely a change of coordinates.

### Fredholm family

A compact parameter space does not automatically give a Fredholm family.

Construct an explicit fibration \(p:\mathcal E\to B\) with:
- compact base B;
- compact fibres;
- a defined vertical tangent structure;
- vertical metric or complex structure as required;
- twisting bundles;
- a continuous family of elliptic operators along the fibres.

If the fibre is complex Grassmannian and the bundle/action preserves its complex structure, investigate a vertical Dolbeault family.

Otherwise investigate a vertical spin^c Dirac family only after proving the spin^c data exist.

Do not claim that \(\Lambda(5)\) itself has a native complex structure merely because a Dolbeault operator would be useful.

Prove:
- ellipticity;
- Fredholmness;
- continuity of the operator family;
- correct bundle and representation action;
- index-theorem hypotheses.

### Index and multiplicity

Compute the family index only after the Fredholm family is defined.

BWB / Atiyah–Bott results remain MODULO under AD-83 unless appropriately formalised.

The index is a virtual difference of kernel and cokernel. It is not automatically a family count.

A multiplicity statement requires an independent theorem, for example:
- a vanishing theorem for the cokernel;
- concentration in a single degree;
- an identification of the relevant kernel with the physical family representation;
- invariance across the physical carrier.

Only then may the result be `INDEX_WITH_MULTIPLICITY`.

Otherwise retain `INDEX_ONLY`.

### Forbidden family evidence

Never infer family number from:
- stabiliser cardinalities;
- orbit counts;
- history counts;
- labels;
- \(\dim N\);
- Betti numbers;
- a direct-sum decomposition alone.

## 3.6 SST-91 — structural theorem and gate (Block G)

SST-91 contains:

- layer labels and exact provenance;
- Q*_91;
- P*;
- state-type premise AD-104;
- STRICT as governing policy;
- SPLIT_ALL reported separately;
- comparator v2.3;
- complete residuals;
- exact non-claims.

Compute the diagram only from Session 91 T-verdicts under Rule 64.

The terminal is evaluated by code over gate v26.

---

# 4. TASK PLAN — EXACTLY 170 TASKS

| Block | Tasks | Count | Focus |
|---|---:|---:|---|
| A | T6531–T6545 | 15 | Preflight, S91-MERGE, errata, ADs, frozen states, preregistration |
| B | T6546–T6570 | 25 | AD-104 CascadeState, barycentric theorem and necessity |
| C | T6571–T6600 | 30 | Native tensor catalogue, STAR-FRAME, Q-selection and locality |
| D | T6601–T6620 | 20 | Vertex-fibre transport, holonomy and Levi reduction |
| E | T6621–T6640 | 20 | Non-vacuous orientation, centre transport and monodromy |
| F | T6641–T6665 | 25 | Compact frame carrier, bundles, Fredholm family and index |
| G | T6666–T6690 | 25 | Provenance, SST-91, diagram, verifier semantics and formal checks |
| H | T6691–T6700 | 10 | Regression, release completeness and delivery |
| **Total** | **T6531–T6700** | **170** | |

Every task receives one verdict, evidence pointer, provenance, and terminal scope.

---

# 5. BLOCK A — PREFLIGHT, MERGE, ERRATA, AUTHOR DECISIONS AND PREREGISTRATION
## T6531–T6545 — 15 tasks

### T6531 — Branch and input snapshot
Record branch, HEAD, parents, tree, origin, runtime, operation count, graph counts, task pointer and working-tree status. Resolve the exact Rules 1–54 source and record its path/blob SHA. Find the exact Session90_audit path and blob.

### T6532 — Session 90 bundle verification
Run `git bundle verify` and `git bundle list-heads`. Resolve S90-MERGE, S90-FLOW, S90-G2, S90-RESULTS and refs session80–86, 88–90 to full SHAs.

### T6533 — S91-MERGE (H1)
Create an actual two-parent merge of public `4e326c24...` and verified S90-RESULTS `91b04eea...`.

Restore:
- `tools/session90/*`;
- `docs/audit/evidence/session90/*`;
- S90 PR files;
- S90-G2 writer correction;
- corrected S89 ABLATION and TYPED_GRAPH JSON;
- `.gitattributes`;
- remove `pax_global_header`.

Preserve non-conflicting current public changes. Do not use `-s ours`. Record the full parent list, full tree SHA and machine-readable diff.

### T6534 — Baseline reproduction
On the merged tree:
- focused S90 critical test and coverage manifest;
- `check_independent90.py` (14/14 target);
- `verify_session90.py` (34/34 target, mutants 25/25);
- S89 independent checks and verifier;
- record all deviations.

### T6535 — Errata H1–H3
Create `ERRATA_S90_IN_S91.md`:
- H1: public squash / missing S90 content;
- H2: incomplete zip falsely called `git archive`;
- H3: S90 preregistration after FLOW.

Keep the historical S90 report immutable.

### T6536 — Errata H4–H8
Record:
- H4: diagram arrows must derive from S91 T-verdicts;
- H5: vacuous overlap consistency and `FLIP_INNER`;
- H6: incomplete U(1)-only residual;
- H7: finite frame-free carrier not equal to physical frame space;
- H8: non-terminal ★ tasks.

Issue corrected S90 labels without retroactively rewriting the historical record.

### T6537 — AD file
Create `AUTHOR_DECISIONS_S91.json`, containing:
- AD-104–107 answered and binding;
- AD-85 pending and separate;
- AD-98–103 defaults;
- AD-108–112;
- all carried AD-1..AD-97 statuses.

### T6538 — ★ Freeze the data sets (AD-107)
Freeze:
- LCG seed, generator/version, state-generation rules, sample hash and actual N;
- W90 exact coordinates and perturbation protocol;
- TS89 states, identifiers and regression role.

Record historical results not rerun.

### T6539 — ★ Freeze PR-STATE91 and measure class
Freeze:
- CascadeState components and operation read sets;
- finite-measure vs probability-measure branch;
- covariance normalisation;
- candidate update class;
- AFFINE_MAP, WEAK_STAR_CONTINUITY, DIRAC_COMPATIBLE definitions;
- hypothesis-drop countermodel protocols;
- source provenance of each condition.

### T6540 — ★ Freeze PR-SEL91
Freeze:
- native tensor catalogue criteria;
- STAR-FRAME construction;
- full stabiliser calculation;
- symbolic equivariance proof protocol;
- random exact conjugation protocol;
- G_k matching and fold-address candidates;
- locality candidates;
- Q-type candidate alternatives.

### T6541 — ★ Freeze PR-TRN91
Freeze:
- vertex-fibre transport \(\Phi\) on L and S+;
- phase conventions;
- comparison-map candidates;
- reverse-edge normalisation;
- cycle bases;
- full / central / permutation holonomy outputs;
- Levi-reduction admissible modification classes;
- seven tests and Rule 58 path tests.

Do not freeze the target holonomy group.

### T6542 — ★ Freeze PR-ORI91 and PR-FAM91
PR-ORI91:
- overlap definitions;
- centre-transport tests;
- orientation transition data;
- monodromy protocol.

PR-FAM91:
- \(\Lambda(5)\);
- all Q-type candidate fibres;
- associated-bundle construction;
- bundle and operator alternatives;
- index and multiplicity criteria;
- forbidden-source list.

Do not freeze a Grassmannian before Rule 66 is resolved.

### T6543 — ★ Freeze PR-GATE-26
Freeze the terminal truth table for:
- UPDATE;
- SELECTION;
- TRANSPORT;
- ORIENTATION;
- FAMILY;
- provenance.

Freeze the diagram-from-verdict mapping under Rule 64.

### T6544 — Task ledger and DAG
Create all 170 task records and an acyclic dependency graph. Include ★ markers, type-resolution dependencies, blocked propagation and exact output artefacts.

### T6545 — ★ S91-PREREG commit (Rule 56)
Create a commit containing:
- errata;
- AD file;
- all preregistration files;
- task ledger;
- dependency DAG;
- frozen protocols.

It must:
- make no changes under `groupimp/src/main/`;
- be an ancestor of S91-FLOW;
- contain every PR file.

Verify using `git diff --name-only` and `git merge-base --is-ancestor`. No implementation result may precede this commit.

---

# 6. BLOCK B — B1 CASCADESTATE, BARYCENTRIC UNIQUENESS AND UPDATE TERMINAL
## T6546–T6570 — 25 tasks

### T6546 — ★ CascadeState type
Implement `(K, μ, M, h)` plus separate `ReferenceMeasure u_K`. Every typed operation declares its read set. Preserve measure mass and covariance normalisation.

### T6547 — ★ Geometric update
Implement BODY for K: projected body / shadow complex under the native fold \(F_k\). Certify on TS89, LCG and W90.

### T6548 — ★ Measure update
Implement AFF for μ: \(\mu'=(F_k)_\#\mu\). Exact for the declared atomic and finite/piecewise measure classes. Derive M from transported μ.

### T6549 — ★ Reference measure separation
Compute and store \(u_{K'}\). Prove it never substitutes for transported μ. Audit every S89/S90 operation using U-RECOMPUTE or uniform-on-body data.

### T6550 — ★ Measure-category setting
Fix the exact category:
- compact metrisable K and K';
- Radon probability measures or finite positive Radon measures;
- weak* topology;
- continuity of F;
- boundary and singular-stratum behaviour.

Prove \(F_\#\) is affine and weak*-continuous in the selected category.

### T6551 — ★ Barycentric uniqueness theorem
Prove:

\[
\text{AFFINE\_MAP}+
\text{WEAK\_STAR\_CONTINUOUS}+
\text{DIRAC\_COMPATIBLE}
\Longrightarrow U=F_\#.
\]

Give the exact proof and category. Formalise the finite-support core in Lean. State where compactness, metrisability and continuity enter.

### T6552 — ★ Necessity: affinity
Implement the variance-based countermodel on \([0,1]\). Prove weak* continuity and Dirac preservation. Supply an exact pair showing non-affinity. Classify `HYPOTHESIS_NECESSARY[AFFINE_MAP]`.

### T6553 — ★ Necessity: continuity
For a compact metric domain supporting atomless measures, implement the atomic/atomless decomposition countermodel. Verify affinity and Dirac preservation, then prove weak* discontinuity.

For a domain where the construction is unavailable, produce a different countermodel or prove the relevant non-existence/automatic-continuity statement.

### T6554 — ★ Necessity: Dirac compatibility
Implement the continuous affine smoothing-kernel update. Prove it violates the Dirac rule and compare its next-fold behaviour on LCG.

### T6555 — ★ Source status of Dirac compatibility
Quote paragraph 655 / paragraph 120 with blob and exact source location if they support the Dirac rule. Otherwise record `PART_OF_AD-104_PREMISE` or a separate explicit modelling premise. Do not manufacture a quote.

### T6556 — ★ Full admissible class
Place every Session 89 and Session 90 update candidate inside or outside the exact update class:

- U0;
- U1;
- U2;
- U½;
- U-NONE;
- U-RESTRICT;
- U-RECOMPUTE;
- U-ISO-RELAX.

For each, record which hypothesis it satisfies or violates and prove the classification.

### T6557 — ★ UPDATE terminal
Produce:
- `UPDATE_FORCED_GIVEN[...]`, if source-derived premises establish all theorem hypotheses; or
- `UPDATE_FORCED_GIVEN[AD-104 + explicit additional hypotheses; class]`; or
- `UPDATE_UNRESOLVED[...]` / `BLOCKED_WITH_EXACT_REASON[...]`.

AD-104 alone must not be represented as proving weak* continuity, affinity, or the Dirac rule.

### T6558 — ★ Selector consistency
Compare S-FRAME's measure-sensitive expression against least-occupancy / area-to-volume selection on K. Compute agreement/disagreement on TS89, LCG and W90. State exactly which state components each selector reads.

### T6559 — ★ S-FRAME under U0
Characterise the cascade when folds are coordinate axes. Use coordinate compression/deletion, not eigen-deflation unless the eigenvector premise holds. Measure its dependence on the building frame.

### T6560 — ★ S-EIG-1 under U0
Cite Session 90 SPECTRAL-FLAG theorem. Recheck projector form, simple-spectrum hypothesis, and tie locus. Do not promote it over S-FRAME.

### T6561 — ★ History in projector form
Rerun TS89 d3 (84) and d4 (210) under U0:
- with S-FRAME;
- with S-EIG-1.

Report unique / order-only / different-plane counts. Session 90 did not complete this projector-form history rerun.

### T6562 — ★ H_UNIQUE per local region
Under the update terminal and each selector, test uniqueness within a fixed region or fixed star. Do not claim cross-star uniqueness before T6586–T6587.

### T6563 — Re-trigger and stopping
Determine χ re-saturation and stopping domain for each update and selector. Do not conflate retrigger with global time evolution.

### T6564 — Six quantities
Report the six hard-core quantities separately under each selector.

### T6565 — LCG / W90 regression
Reproduce the S90 139/3977 result and W90 perturbation stability under the frozen protocol. Report any changed result exactly.

### T6566 — Symbolic transition-state families
Construct parametrised state families, using S89 T6257 and S90 evidence. If a complete symbolic family is unavailable, provide exact rational families with stated parameter ranges.

### T6567 — MULTI_DIM readings
Report simultaneous/multi-dimensional event readings separately under AD-59. Do not change the hard core.

### T6568 — Lean certificates
Formalise the finite barycentric lemma and exact finite-state instances of Th 1. Do not claim Lean formalised the full infinite-dimensional measure theorem unless it has.

### T6569 — Provenance rows
Assign provenance to every Block B result and verify Rule 47.

### T6570 — Document
Create `docs/audit/STATE_UPDATE_S91.md`.

---

# 7. BLOCK C — B2 NATIVE Q-SELECTION AND STAR-FRAME
## T6571–T6600 — 30 tasks

### T6571 — ★ Native tensor catalogue
List every already-derived non-scalar object on \(L_x\):
- Peirce / tripotent data;
- Clifford bilinears;
- edge centres;
- star subspaces;
- transported M;
- S+ filtration;
- every additional native tensor found.

Exclude U(5)-invariant scalars.

### T6572 — ★ Stabiliser reductions
For each entry, compute the exact stabilising Lie subalgebra and group. Give dimension, type, connected component, phase subgroup and finite quotient.

### T6573 — ★ Q type and minimal selector
Complete Rule 66 using native definitions and source code.

State:
- real / complex / other field;
- dimension over that field;
- inner product or bilinear form;
- exact projector type;
- complement type and rank;
- correct Grassmannian.

Then determine whether the tensor catalogue or a combination of its elements fixes an equivariant rank-two projector \(P_Q\).

If type is unresolved, terminate dependent tasks as blocked.

### T6574 — ★ Building star at x
Compute the native building star of every relevant vertex (reported domain: 81 vertices). Record each A1 neighbour, the associated 3-plane, N and Q data, and all incidences.

Prove that the building-star inputs are independent of the target Q selector.

### T6575 — ★ STAR-FRAME theorem
Prove or refute that the star determines a Witt frame of \(L_x\).

Compute the **full stabiliser**, including:
- phase torus;
- connected subgroup;
- signed-permutation subgroup;
- permutation image;
- any residual centre.

Do not assume \(S_5\) is the full stabiliser. \(S_5\) may be only the permutation quotient.

### T6576 — ★ Realisation equivariance
Prove equivariance under the actual Spin(10) action, preferably symbolically or on generators. Run random exact Spin(10) conjugations as independent tests. If only the tests pass and no general proof exists, label accordingly.

### T6577 — ★ Relation to Th 4
Show precisely how the building star evades or fails to evade Session 90 Th 4. State the actual stabiliser reduction from U(5), including its connected phase subgroup.

### T6578 — ★ Relation to S90 groupoids
Identify the relation between:
- S90 \(S_d\) action groupoids with d=5;
- S89 ten labels;
- the star stabiliser;
- the ten candidate star planes.

Prove equality or state exact differences. Do not infer identity from matching cardinalities.

### T6579 — ★ Axis matching from G_k
Determine whether S85 native G_k matching or fold address identifies box axes with star lines equivariantly.

Terminal:
- `MATCHING_NATIVE[G_k]`;
- `MATCHING_NATIVE[fold address]`;
- `MATCHING_SUPPLIED`;
- exact blocked result.

### T6580 — ★ D_FOLD under STAR-FRAME
If matching is native, derive Q from the two folded star lines and prove equivariance. Otherwise state that D_FOLD remains the supplied choice of Q plus residual stabiliser.

### T6581 — ★ Spectral versus star planes
On TS89, LCG and W90 compute exact matches between \(E_{\leq2}(M)\) and star planes. State which selector is compatible with the building and under what hypotheses.

### T6582 — ★ S-FRAME relative to the building
Determine whether S-FRAME is S5-equivariant relative to a proven building frame. Reevaluate TT_CONDITIONAL[frame] and all relevant frame dependence.

### T6583 — ★ Claim 1: A1_GENERIC
Produce a symbolic genericity proof: exceptional locus, equations, codimension and exact domain. S90's finite 40/40 sample alone is insufficient.

### T6584 — ★ Claim 2: A1_AVOIDS_LOCUS
For each selector and matching candidate, prove avoidance over the whole declared domain or provide exact counterexamples.

### T6585 — ★ Claim 3: A1_CANONICAL
Prove `A1_CANONICAL[building]` only if Q is native, equivariant and independent of arbitrary frame choices.

Otherwise:

`A1_CONDITIONAL[Q supplied; residual stabiliser]`

### T6586 — ★ Locality candidate
Construct the vertex-to-region map from building star or chamber set. Prove native origin, type correctness and independence from target Q. If impossible, give exact obstruction.

### T6587 — ★ Overlapping stars
Compute all non-empty star overlaps. Distinguish vertex incidence, geometric region intersection and transport overlap. Record overlap count and exact domain.

### T6588 — ★ H_UNIQUE across stars
Using T6562, T6586 and T6587, decide:
- `HISTORY_UNIQUE`;
- `HISTORY_CONVERGENT[scope]`;
- `HISTORY_PATH_DEPENDENT[witness]`;
- exact blocked or underdetermined result.

### T6589 — Coherence ⇒ NPU / A3
Re-evaluate from Session 91 T-verdicts, not inherited operation statuses. Check the relation to T6242 / T6420 and prior scope.

### T6590 — CASCADE terminal
Compute the sequential cascade terminal using Q*_91 and exact provenance.

### T6591 — Q_91 minimality by removal
Compute minimality by removing each premise in turn. Report whether the selector, update, locality, and history theorem remain valid.

### T6592 — D_FOLD reduction recertified
Verify on the native complex that the edge depends only on Q, within the exact Q type.

### T6593 — Colour piece
Determine the unfolded complement N as a native building/star statement. Do not infer family multiplicity from its dimension.

### T6594 — Frame-change tests
Test real and complex frame changes, inside and outside the building stabiliser. Report effects on star frame, Q and edge.

### T6595 — DF-SPEC revisited
Only investigate DF-SPEC if T6573 produces a valid native non-scalar tensor. Otherwise close it as blocked under AD-102.

### T6596 — Sequential versus simultaneous
Report under Rule 43 and AD-59. Do not change the hard-core sequential rule.

### T6597 — Six quantities
Report all six quantities separately for each selection route.

### T6598 — Lean certificates
Formalise finite stabiliser dimensions, finite star-frame certificate and exact projector identities. State scope.

### T6599 — ★ SELECTION / CASCADE terminal
Produce a terminal with provenance:
- `A1_CANONICAL[building]`, or
- `A1_CONDITIONAL[Q supplied; residual stabiliser]`.

Combine with T6557 and T6588.

### T6600 — Document
Create `docs/audit/Q_SELECTION_S91.md`.

---

# 8. BLOCK D — B3 VERTEX-FIBRE TRANSPORT, HOLONOMY AND LEVI REDUCTION
## T6601–T6620 — 20 tasks

### T6601 — ★ Vertex-fibre transport on L
Construct and type

\[
\Phi_{xy}:L_x\to L_y
\]

from the native decomposition and \(T=\sigma\circ j\), with the appropriate phase datum.

Prove:
- map is well-defined;
- exact image;
- exact source and target;
- isometry or stated weaker property;
- reverse-edge law;
- path composability.

### T6602 — ★ Lift to S+
Compute \(\operatorname{Hom}_h(S_x^+,S_y^+)\) and the required Hom spaces on N. Construct a lift or prove the exact obstruction.

### T6603 — ★ Seven tests and typed path tests
Run the seven Session 90 transport tests on the native complex. Add:
- identity;
- reverse edge;
- associativity;
- path composability;
- phase consistency;
- triangle holonomy definedness.

Classify which tests are exact theorems and which are finite checks.

### T6604 — ★ Comparison maps for 34 triangles
For the three candidate comparison maps:
- Hermitian polar comparison;
- \(\Lambda^2\)-line comparison;
- \(\Phi\)-induced comparison;

compute domains, codomains, invertibility and singular loci. Do not require literal equality of the two planes at the shared vertex.

### T6605 — ★ Triangle holonomy
Compute holonomy for all 94 triangle candidates. Classify identity, scalar phase, signed permutation, other, or undefined.

### T6606 — ★ Cycle-basis holonomy
Compute the holonomy on a verified cycle basis of every connected component. Check the reported edge-graph cycle rank \(b_1=65\) from the actual graph.

### T6607 — ★ Holonomy group
Compute separately:
- full holonomy group;
- central phase kernel;
- quotient/action on five Witt lines;
- finite signed-permutation image, if defined.

Test the Fock 16-label model before the native complex.

Audit the candidate:
- \(W(D_5)\) order 1920;
- permutation image S5;
- predicted triangle matrix.

None is hardcoded.

### T6608 — ★ Phase independence
Determine whether arbitrary allowed edge phases leave the permutation image unchanged. Prove the required centrality conditions. Do not claim that full holonomy is phase-independent unless proved.

### T6609 — ★ Levi-reduction theorem
Test reduction to a \(3+2\) split separately under:
- vertex gauge transformations;
- changes of torsor representatives;
- additional independent \(G_{\rm SM}\) links.

The third class is extra structure unless independently derived.

Decide `LEVI_REDUCIBLE[section]` or `LEVI_IRREDUCIBLE[witness]` for each admissible class.

### T6610 — ★ Residual unification (AD-110)
If the transport preserves no admissible native Q-section, test whether X_GAUGE and D_FOLD are provably the same residual problem. Prove both directions before issuing `RESIDUAL_UNIFIED`.

### T6611 — ★ Relation to STAR-FRAME
Determine whether transport maps star frames to star frames. If so, determine whether the full holonomy lies in the actual full star stabiliser, not merely its permutation image.

### T6612 — ★ Curvature
Compute triangle curvature / holonomy defect. Non-flat transport is allowed. Report distributions and exact representative dependence.

### T6613 — ★ Which U(1)
Identify the torsor phase's U(1) inside \(z_e=\operatorname{span}(X_x,X_y)\). Compare with \(Y_x,Y_y\), and state whether the phase is central in the full fibre action.

### T6614 — Polar regression
Cite Session 90 Th 5 and run only the assigned regression. Do not attempt to rescue zero native polar links by silently regularising them.

### T6615 — Berry/Kato gate
A native Berry/Kato path exists only if the state update and relevant path/fibre maps are established. Otherwise record exact blocked reason.

### T6616 — Relation to τ
Compare \(\Phi\) with S89 fold reflection τ, including projective lift and phase dependence.

### T6617 — ★ Abelian residual
Separate:
- existence of an edgewise unitary torsor representative;
- existence of a set-theoretic selection over all edges;
- reverse-edge-compatible selection;
- path-compatible selection;
- canonical or symmetry-equivariant section.

Do not claim that no edgewise section exists merely because triangles failed the plane-equality test.

### T6618 — ★ Non-abelian residual
Determine the non-abelian gauge link data required relative to \(\Phi\), what native operations supply, and what remains extra structure.

### T6619 — ★ X_GAUGE terminal
Choose one exact terminal:
- `CONNECTION_CANDIDATE`;
- `LINK_TORSOR[full abelian and non-abelian residual]`;
- `RESIDUAL_UNIFIED`;
- `CONNECTION_NO_GO_SCOPED[...]`;
- `BLOCKED_WITH_EXACT_REASON`.

### T6620 — Document
Create `docs/audit/VERTEX_TRANSPORT_S91.md`.

---

# 9. BLOCK E — ORIENTATION WITH NON-VACUOUS OVERLAPS
## T6621–T6640 — 20 tasks

### T6621 — ★ Overlap sets
Define and count:
- oriented edges sharing a vertex;
- non-empty geometric star intersections;
- transport-related edges along a path;
- actual chart domains carrying both orientation and centre data.

Report counts and exact overlap objects. No empty-overlap theorem is accepted.

### T6622 — ★ Centre transport
Determine whether \(\Phi_{xy}\) and its S+ lift transport centre data \((X_x,X_y)\) consistently to adjacent edges.

### T6623 — ★ Orientation transport
Determine whether \(\Phi\) carries an orientation of one edge to a definite orientation of an overlapping edge. Compute transition signs.

### T6624 — ★ Orientation monodromy
Compute monodromy around all valid triangles and a cycle basis. Distinguish trivial, Z2, and undefined cases.

### T6625 — ★ SRC / HT odd cycles
Relate S89 SRC obstruction 14 and HT obstruction 13 to actual Session 91 orientation monodromy. Do not equate line-graph cycles with orientation classes without a map.

### T6626 — ★ Cascade 81/73
Explain the eight inconsistent cascade-oriented labels using the verified orientation/transport data, or reject the earlier explanation.

### T6627 — ★ Chiral-assignment consistency
Check per-trivialisation chirality on non-empty overlaps under AD-100. Report all failures and exceptions.

### T6628 — ★ Flip label
Use `FLIP_INNER[Spin(10) ambient]`. Test whether any separately derived edge Levi or transport holonomy group realises the flip.

### T6629 — ★ Flip versus holonomy
Determine whether reversal element T lies in the holonomy group of Block D. Distinguish membership in ambient Spin(10), the star stabiliser and native holonomy.

### T6630 — Typed classifier regression
Re-run the corrected Session 90 typed classifier.

### T6631 — Comparator per trivialisation
Recompute orientation_assignment for every non-empty trivialisation and overlap.

### T6632 — ORIENT provenance
Track provenance. Change DECLARED only if a native orientation section is proved.

### T6633 — One-fold chirality parity
Cite S83 T5215 and recheck its exact scope.

### T6634 — Reversal normaliser
Recertify the reversal under realisation equivariance and distinguish ambient Spin(10) action from a derived gauge action.

### T6635 — Orientation and star frame
Determine whether the star frame induces an orientation from an actual ordered pair of folded star lines. Check the residual stabiliser.

### T6636 — Orientation and update
Under T6557, test whether cascade order induces consistent edge orientations over all non-empty overlaps.

### T6637 — Lean certificates
Formalise finite overlap and monodromy calculations. Do not claim formalisation of the full geometric local-system theorem unless proved.

### T6638 — Six quantities
Record all six quantities unchanged and separately.

### T6639 — ★ ORIENTATION terminal
Choose:
- `ORIENTED_BY[transport]`;
- `ORIENTED_BY[star]`;
- `ORIENTED_BY[cascade]`;
- `ORIENTATION_TORSOR` with non-vacuous overlap consistency;
- `MONODROMY_OBSTRUCTED[class]`;
- exact blocked result.

### T6640 — Document
Create `docs/audit/ORIENTATION_S91.md`.

---

# 10. BLOCK F — B4 FAMILY OVER A COMPACT FRAME-SPACE FIBRATION
## T6641–T6665 — 25 tasks

### T6641 — ★ Physical frame group
Determine the U(5) stabiliser, the full building reduction from T6575, its phase kernel and finite quotient. Relate it to S90 \(S_d\) without identifying coordinate relabelling with physical symmetry.

### T6642 — ★ Parameter spaces and Q type
Use the type resolved at T6573.

Compute:
- \(\Lambda(5)=U(5)/O(5)\) dimensions and compactness;
- correct Q-space dimensions and compactness;
- relevant \(\pi_1\), cohomology generators and characteristic data where feasible.

Do not substitute complex Gr(2,5) for a real Q-space.

### T6643 — ★ Carrier with order and stabilisers
Construct the ordered-history carrier over the type-correct associated fibration. Preserve chronological order, automorphism groups, stabilisers and their action.

### T6644 — ★ Non-tautological frame invariance
Prove invariance under the physical frame group. Reconcile the S89 4/10 frame-change result explicitly. A quotient that is frame-free by definition is not sufficient evidence of physical invariance.

### T6645 — ★ CARRIER terminal
Return `CARRIER_COMPACT[space]`, `CARRIER_FRAME_DEPENDENT[witness]`, or exact conditional/blocked result.

### T6646 — ★ Tautological bundles
Construct the Q and N bundles with their verified field and ranks. Construct S+ as an associated bundle only after its representation action is defined. Compute appropriate characteristic classes.

### T6647 — ★ Bundles over Λ(5)
Construct the associated bundles over the frame-space base and prove the relation to the Lagrangian / real-form structure. Identify any Maslov or determinant-line data that actually exist.

### T6648 — ★ Gauge-algebra action
Using Block D, determine the action of the edge Levi or full holonomy on bundle sections. Do not assume an edge Levi exists if T6609 refutes it.

### T6649 — ★ Elliptic family
Define a genuine family of elliptic operators along the fibres of the carrier fibration.

Prove:
- fibration is locally trivial;
- fibres are compact;
- vertical tangent data exist;
- a vertical complex or spin^c structure exists;
- twisting bundles are defined;
- operator family is continuous;
- each operator is elliptic and Fredholm.

Use vertical Dolbeault only where the fibre and complex structure justify it. Otherwise use an appropriate vertical spin^c Dirac operator if its data are proved.

### T6650 — ★ Family index
Compute the family index as a K-theory class or virtual representation under the exact theorem hypotheses. BWB / Atiyah–Bott remain MODULO per AD-83 unless formalised.

### T6651 — ★ Vanishing / concentration
Prove or refute the theorem needed to identify the index with an actual multiplicity. Address kernel and cokernel separately. An index is not automatically the kernel dimension.

### T6652 — ★ Index label
Return:
- `INDEX_WITH_MULTIPLICITY[theorem]`, or
- `INDEX_ONLY`, or
- blocked / underdetermined with exact reason.

### T6653 — ★ Forbidden-source scan
Verifier scans family-generation code and reports to ensure no family number comes from stabiliser cardinalities, orbit/history counts, labels or dim N.

### T6654 — Ext¹ reconciliation
Reconcile S90 \(\operatorname{Ext}^1_h(Q,N)=1\) and \(\operatorname{Ext}^1_{lc}=0\) with the actual bundle extension problem over the verified Q-space.

### T6655 — C_label
Resolve or re-scope C_label over the new carrier. Distinguish label-orbits from physical families.

### T6656 — Common F
Determine whether a common family module exists across edges using Block D transport. If not, state the obstruction.

### T6657 — Spectral flow (optional)
Compute spectral flow along non-contractible loops of \(\Lambda(5)\) only if the family is defined and the relevant operator hypotheses hold.

### T6658 — BWB scope
Record BWB as MODULO per AD-83, with exact representation and bundle scope.

### T6659 — Kostant H1
State exact status and its relevance, if any, to the family representation.

### T6660 — Betti / filtration regression
Use prior Betti and S+ filtration results only as checks, not as a family count.

### T6661 — Symbolic versus finite
Classify every family statement by proof type and scope.

### T6662 — Lean certificates
Formalise finite index/character identities and negative controls. Do not claim a complete analytic index theorem is formalised.

### T6663 — Provenance rows
Propagate exact provenance for every F result.

### T6664 — ★ [FAM] terminal
One terminal only. A family number may appear only as the output of T6651.

### T6665 — Document
Create `docs/audit/FAMILY_FRAME_SPACE_S91.md`.

---

# 11. BLOCK G — PROVENANCE, SST-91, DIAGRAM AND VERIFIER SEMANTICS
## T6666–T6690 — 25 tasks

### T6666 — Provenance propagation
Attach `ProvenanceTag` to every new typed object. STATE_TYPE is `EXPLICIT_USER_DECISION` from AD-104.

### T6667 — Provenance table
List P*, Q*_91 and B atoms, including role, origin, scope and Session 91 changes.

### T6668 — Rule-47 check
Enforce in code that no layer above CONDITIONAL rests solely on DECLARED, TRIVIAL_WITNESS, PREMISE_SUPPLIED or EXPLICIT_USER_DECISION support.

### T6669 — M91 semantics
Extend M90 semantics with:
- CascadeState;
- ReferenceMeasure;
- NativeTensorCatalogue;
- BuildingStar;
- AxisMatching;
- VertexTransport;
- HolonomyGroup with phase kernel and permutation image;
- type-correct FrameSpaceCarrier.

### T6670 — L1–L4 rerun
Re-run variants A and B if the pool changes through state type, Q matching or transport. Otherwise provide a no-change proof.

### T6671 — L2 proof objects
Provide proof objects with provenance for each minimal set. No inferred status.

### T6672 — Computed ablation
Run Rule 41 from JSON. Do not hardcode totals.

### T6673 — ★ Comparator v2.3
Typed, per-trivialisation comparator with:
- orientation rows;
- full holonomy and permutation image;
- structure-group row;
- non-abelian residual.

The gauge structure is `NOT_DERIVED` unless Block D proves a G_SM reduction.

### T6674 — ★ STRICT terminal
Evaluate STRICT by code. STRICT remains governing under AD-94.

### T6675 — ★ SPLIT_ALL terminal
Evaluate SPLIT_ALL separately under the AD-85 default. Record AD-85 as pending and distinct from AD-94.

### T6676 — ★ SST-91 statement
State:
- LOCAL layer with orientation;
- UPDATE;
- SELECTION / CASCADE;
- ORIENTATION;
- TRANSPORT / FIELD;
- FAMILY;
- Q*_91 and P*;
- provenance;
- non-claims.

### T6677 — ★ SST-91 terminal and gate v26
Evaluate the terminal by code over the extended truth table. Test every synthetic terminal and every negative control.

### T6678 — R91 ledger
List derived, conditional, open, blocked and no-go residuals, ranked by downstream impact.

### T6679 — Non-claims
Explicitly list:
- every AD-97 item;
- AD-104 as explicit state-type premise;
- unproved update properties;
- unproved Q selection;
- unproved connection or gauge group;
- unproved family multiplicity;
- every comparator assumption.

### T6680 — Writer
Implement `write_session91.py`. Every number and table must be generated from JSON. No literal result statuses.

### T6681 — ★ Diagram from T-verdicts
Every arrow is a declared function of named Session 91 T-verdicts. The verifier recomputes it. Earlier-session statuses cannot be direct sources.

### T6682 — ★ ★-discipline check
Enforce Rule 55. Report all ★ tasks with terminal verdicts. Violations must be zero.

### T6683 — Narrative-evidence map
Map every reported number and theorem to its exact JSON path and supporting proof/test.

### T6684 — S90 open items
Close or relabel:
- U-ISO-RELAX;
- symbolic families;
- locality;
- Q minimality;
- S+ transport;
- Hom_h;
- gate object;
- L1–L4.

### T6685 — P1/P8/P9
Reference only through proved maps. Do not open unrelated branches.

### T6686 — Lean
Use core Lean or Mathlib if the environment supports it. Record the actual version, dependencies, commands and theorem scope.

### T6687 — Negative controls
Provide at least one failing control for each formal file or verifier family.

### T6688 — STRUCT91
Produce the structural summary object from T-verdicts.

### T6689 — Next-step ledger
Rank exact residual proof obligations for T6701 onward. No generic "more work" entries.

### T6690 — Document
Create `docs/audit/SST91_LAYERED_STRUCTURAL_SM_THEOREM.md`.

---

# 12. BLOCK H — VERIFICATION, RELEASE COMPLETENESS AND DELIVERY
## T6691–T6700 — 10 tasks

### T6691 — Focused Maven
Run `Session91CriticalDerivationTest` plus the coverage manifest on the delivered tree. Record command, test count, skipped count, failures and exit code.

### T6692 — Full regression
Run S70–S91 suites in chunks if needed. Report suites separately and list pre-existing failures. Diagnose or document `ConcreteAlgebrasTest#all1880…` NPE.

### T6693 — Independent checks
Implement `check_independent91.py` to independently verify:
- barycentric finite lemma;
- three hypothesis countermodels;
- Q type;
- star-frame stabiliser;
- symbolic / numerical conjugation checks;
- holonomy full group, phase kernel and permutation image;
- overlap counts;
- bundle ranks and characteristic data;
- corrected S90 labels.

Use an implementation path independent from the production calculations where practical.

### T6694 — Verifier
Implement `verify_session91.py` with at least 40 checks, including:

- Rule 55 ★ discipline;
- Rule 56 preregistration order;
- Rule 60 non-empty overlaps;
- Rule 61 release completeness;
- Rule 64 diagram from T-verdicts;
- Rule 65 forbidden sources;
- Rule 66 Q-type gate;
- Rule 67 full stabiliser;
- Rule 68 holonomy layering;
- Rule 69 modification classes;
- Rule 70 vertical family conditions;
- narrative-evidence checks;
- operation registrations;
- read-set declarations;
- provenance consistency.

Mutation-test the checks.

### T6695 — Registration check
Every operation in `ops89.tsv`, `ops90.tsv` and `ops91.tsv` must be:
- registered;
- MathTool-visible;
- catalogued;
- typed;
- certificate-emitting;
- reachable through the existing flow.

### T6696 — Reproduce script
Create `reproduce91.sh`. It must run from a clean checkout of the Session 91 ref and regenerate all evidence that can be reproduced deterministically.

### T6697 — ★ Public-tree check
Create `tools/session91/check_public_tree.py`.

Given a public branch, it must compare the full tree with the Session 91 release ref:
- missing files;
- extra files;
- modified content;
- file modes;
- `.gitattributes`;
- unwanted `pax_global_header`;
- tools;
- evidence;
- preregistration files;
- registrations;
- formal sources.

Run against `4e326c24...` (expected failure) and the delivered ref (expected pass).

### T6698 — ★ Zip equals tree
Create a full `git archive` zip for the Session 91 tree.

If upload limits require splitting:
- create part zips;
- generate `UNION_MANIFEST.json`;
- verify the union exactly equals `git ls-tree -r --full-tree`;
- include paths, modes, blob SHA and archive-part identity;
- include a checker and its successful output.

Do not claim a zip equals the tree from a file-count approximation.

### T6699 — Bundle and release metadata
Create `session91.bundle` with refs session80–86 and 88–91 and tags.

Create `RELEASE_S91.json` with full SHAs for:
- MERGE;
- PREREG;
- FLOW;
- RESULTS;
- VERIFY;
- FINAL.

Include:
- tree hashes;
- parent SHAs;
- bundle SHA256;
- zip SHA256 or split-part hashes;
- union manifest hash;
- verifier output hash.

### T6700 — Report and handoff
Create:
- `SESSION91_REPORT_T6531_PLUS.md`;
- `SESSION91_HANDOFF.md`.

Generate reports through the writer. Set next pointer T6701.

---

# 13. REQUIRED DEPENDENCY ORDER

## Block A

- T6531–T6534 preflight and merge before implementation.
- T6535–T6538 audit and data freeze.
- T6539–T6543 preregistration files.
- T6544 dependency graph.
- T6545 S91-PREREG.
- No implementation result may precede T6545.

## Block B

- T6546 precedes T6547–T6549.
- T6550 precedes T6551.
- T6551–T6554 precede T6556–T6557.
- T6555 fixes source provenance.
- T6558–T6562 require the update terminal or carry explicit branch conditions.
- T6559 feeds T6582.
- T6562 is local only; T6588 is cross-star.
- T6561 uses TS89.
- T6565 uses frozen LCG/W90.

## Block C

- T6571–T6573 first.
- Q-type gate T6573 precedes all Q-space and family tasks.
- T6574–T6578 establish STAR-FRAME and full stabiliser.
- T6579 precedes T6580.
- T6581–T6585 test selectors and A1 claims.
- T6586–T6587 precede T6588.
- T6599 comes last.

## Block D

- T6601 first.
- T6602 requires Hom_h data.
- T6603–T6604 establish composability and comparisons.
- T6605–T6607 compute triangle, cycle and holonomy data.
- T6608–T6611 use the holonomy result.
- T6609 precedes T6610.
- T6617–T6618 precede T6619.
- T6619 comes last.

## Block E

- T6621 first.
- T6622–T6624 use T6601 and the path maps.
- T6625–T6627 require non-vacuous overlap data.
- T6628–T6629 use the reversal and holonomy results.
- T6639 comes last.

## Block F

- T6641 depends on T6575 and, where necessary, T6607.
- T6642 depends on Q type T6573.
- T6643–T6645 define and test the carrier.
- T6646–T6647 depend on type-correct carrier construction.
- T6648 depends on Block D's transport and residual.
- T6649 depends on the bundles, fibration and gauge action.
- T6650–T6652 depend on T6649.
- T6664 comes last.

## Block G

- T6673–T6677 occur after T6557, T6599, T6619, T6639 and T6664.
- T6681 depends on the final Session 91 T-verdicts.
- T6682 checks every ★ terminal.
- T6690 comes after all required outputs.

## Block H

- Block H comes last.
- T6697 and T6698 must pass before the handoff is written.
- If any prerequisite fails, dependent ★ tasks end with a precise blocked or underdetermined verdict.

---

# 14. IMPLEMENTATION REQUIREMENTS

## 14.1 Existing architecture only

Preserve:

**Algebra → concrete builder / registered operations → MathTool → typed flow**

Use the existing:
- `CCDRFinitePathAlgebra`;
- `CCDRFinitePathSession*Operations`;
- concrete builder / operation registration;
- `DAOModuleFlow`;
- typed graph / extension register;
- scenario matrix;
- concrete mathematical catalog;
- Maven module and test structure.

Do not create:
- a parallel algebra engine;
- a parallel flow engine;
- a wrapper engine;
- a documentation-only substitute;
- a disconnected research implementation.

## 14.2 Registered operations

Every operation in Blocks B–G must be:
- typed;
- exact;
- certificate-emitting;
- registered;
- MathTool-visible;
- catalogued;
- tested positively and negatively;
- reachable from the existing typed graph.

Inputs:
- State operations take CascadeState and declare component read sets.
- Selection operations take a vertex and frozen candidate ID, not a target Q.
- Transport operations take path and phase data, not a target holonomy.
- Family operations take the type-correct carrier and declared operator data, not a target multiplicity.

Never pass a target:
- plane;
- edge;
- orientation;
- A3 flag;
- holonomy group;
- family count.

## 14.3 Certificates

| Area | Required certificates |
|---|---|
| State / update | Read sets, pushforward tables, barycentric proof, exact countermodels, selector-consistency tables |
| Selection | Tensor catalogue, stabiliser algebras, full STAR-FRAME stabiliser, equivariance proofs/tests, matching rows, spectral/star comparisons |
| Transport | Φ matrices, Hom_h dimensions, comparison maps, singular loci, triangle/cycle holonomies, phase kernel, group images, Levi proof |
| Orientation | Non-empty overlap lists, centre transport, transition functions, monodromy |
| Family | Q type, parameter-space fibration, bundle ranks, characteristic classes, vertical operator, index and multiplicity proof or failure |
| Release | PR ancestry, merge parents, tree hashes, union manifest, public-tree check, SHAs |

## 14.4 Mathematical exactness

Prefer:
- rational;
- Gaussian-rational;
- algebraic-number exactness with certificates.

Numerical work must be explicitly labelled `NUMERICAL`.

No hardcoding of:
- SM content;
- family count;
- coordinates;
- preferred frames;
- Witt-frame order;
- fold vectors;
- target orientation;
- target update;
- target holonomy.

## 14.5 Maven and CI

Use Maven in the existing module. Do not use manual `javac` as a replacement for the project build.

Record:
- exact commands;
- exit codes;
- test counts;
- failures;
- skipped tests;
- elapsed time;
- CI state.

Use `CI_NOT_RUN` when CI was not run. Do not say CI passed because local tests passed.

---

# 15. REQUIRED OUTPUT FILES

```text
SESSION91_REPORT_T6531_PLUS.md
SESSION91_HANDOFF.md
RELEASE_S91.json

docs/prompts/SESSION91_PROMPT_T6531-T6700.md

docs/audit/AUTHOR_DECISIONS_S91.json
docs/audit/ERRATA_S90_IN_S91.md
docs/audit/STATE_UPDATE_S91.md
docs/audit/Q_SELECTION_S91.md
docs/audit/VERTEX_TRANSPORT_S91.md
docs/audit/ORIENTATION_S91.md
docs/audit/FAMILY_FRAME_SPACE_S91.md
docs/audit/SST91_LAYERED_STRUCTURAL_SM_THEOREM.md
docs/audit/PROVENANCE_S91.md

docs/audit/evidence/session91/
  TASK6531_PLUS_*.json

docs/audit/evidence/session91/preregistration/
  PR-*.json

formal/session91/

tools/session91/
  check_independent91.py
  verify_session91.py
  write_session91.py
  reproduce91.sh
  check_public_tree.py
  ops91.tsv

session91.bundle

algebraphysicsflows_session91_source.zip
  or split parts plus UNION_MANIFEST.json
```

Do not duplicate existing reporting engines or operation catalogues. Extend existing project structures.

---

# 16. REQUIRED REPORT TABLES

All tables are generated from JSON.

1. Input state, merge, parent SHAs and tree SHA.
2. AD-104–107 answers, AD-85 pending, other pending ADs and AD-108–112.
3. Errata H1–H8.
4. Frozen LCG, W90 and TS89 datasets and hashes.
5. CascadeState and operation read sets.
6. Measure category and covariance normalisation.
7. Barycentric theorem and exact hypothesis class.
8. Three independent hypothesis-necessity countermodels.
9. Full placement of S89/S90 candidate updates.
10. UPDATE terminal and provenance.
11. Selector consistency: paragraph 655 vs paragraph 120.
12. S-FRAME and S-EIG-1 under U0.
13. History in projector form.
14. Native tensor catalogue.
15. Stabiliser reductions and full STAR-FRAME stabiliser.
16. Conjugation equivariance proof and random test results.
17. G_k axis matching and D_FOLD under STAR-FRAME.
18. Spectral versus star planes.
19. Three A1 claims.
20. Locality, overlap counts and H_UNIQUE.
21. SELECTION / CASCADE terminal and Q*_91.
22. Vertex transport, seven tests and S+ lift.
23. Comparison maps for former 34 triangles.
24. Triangle holonomy and cycle basis.
25. Full holonomy, central phase kernel, permutation image and signed-permutation action.
26. Phase independence and Levi reduction under each allowed modification class.
27. X_GAUGE terminal with full residual.
28. Non-empty orientation overlaps, centre transport and monodromy.
29. FLIP_INNER and orientation terminal.
30. Physical frame group and type-correct parameter-space fibration.
31. Bundles, ranks, characteristic classes and operator.
32. Fredholm family, index and multiplicity.
33. Forbidden-source scan.
34. FAM terminal.
35. Provenance table.
36. L1–L4 and computed ablation.
37. Comparator v2.3.
38. STRICT governing terminal and separate SPLIT_ALL terminal.
39. SST-91, gate v26, STRUCT91.
40. Cascade-to-SM diagram from S91 T-verdicts.
41. Formalisation.
42. All 170 task verdicts and ★-discipline check.
43. Verification telemetry.
44. Release SHA and archive-tree verification.
45. Exact residuals and next pointer T6701.

---

# 17. TERMINAL ACCEPTANCE CRITERIA

Session 91 is complete only if:

1. Exactly 170 tasks T6531–T6700 exist, each with exactly one verdict.
2. Every ★ task has a terminal verdict. Rule 55 violations = 0.
3. S91-MERGE restores S90 evidence, tools, G2 and required metadata.
4. S91-PREREG precedes FLOW and modifies no `groupimp/src/main/` file.
5. CascadeState implements AD-104 with separate K, μ, M, h and ReferenceMeasure.
6. The update theorem is proved for its exact category, or its missing hypothesis is precisely identified.
7. All three hypothesis-necessity tests have valid countermodels or a proof of non-existence in the actual domain.
8. Every earlier update candidate is classified.
9. UPDATE carries EXPLICIT_USER_DECISION provenance for AD-104 and theorem provenance for the barycentric result.
10. Q type is established before selecting a Grassmannian or family bundle.
11. STAR-FRAME is proved or refuted with its full stabiliser and equivariance.
12. Axis matching is decided.
13. A1_GENERIC, A1_AVOIDS_LOCUS and A1_CANONICAL are separate claims.
14. Locality and H_UNIQUE across overlapping stars are decided or exactly blocked.
15. Transport is typed-composable on every claimed path.
16. Full holonomy, phase kernel, permutation image and any signed-permutation quotient are reported separately.
17. The 1920 / W(D5) prediction is tested, not hardcoded.
18. Phase-independence is claimed only where proved.
19. Levi reduction is tested only over explicitly defined modification classes.
20. X_GAUGE includes both abelian and non-abelian residuals.
21. Orientation uses non-empty overlaps and actual transition maps.
22. FLIP_INNER replaces FLIP_IS_GAUGE unless a gauge subgroup is separately derived.
23. The family carrier is a type-correct compact fibration.
24. The Fredholm family is genuinely defined or blocked with exact reason.
25. Any index has a multiplicity theorem or is `INDEX_ONLY`.
26. No family number comes from forbidden sources.
27. STRICT governs; SPLIT_ALL is separate.
28. Diagram arrows are calculated from Session 91 T-verdicts.
29. All outputs have provenance.
30. Focused Maven, full S70–S91 regression, independent checks, verifier, mutation tests and registrations are recorded.
31. Full zip equals the tree or a verified union manifest does.
32. Public-tree checker passes on the delivered ref.
33. Bundle, full SHAs, release metadata and handoff are delivered.
34. Next pointer is T6701.

A blocked or negative mathematical result can satisfy the mathematical acceptance criterion when it is exact and reproducible. A missing implementation or unverifiable release cannot be presented as complete.

---

# 18. FINAL RESPONSE FORMAT REQUIRED FROM OPUS 5.5

Return in this order:

## A. SST-91
STRICT terminal, separate SPLIT_ALL terminal, all layer labels and provenance.

## B. UPDATE
CascadeState, measure category, barycentric theorem, exact hypothesis class, three countermodels, all candidate placements, terminal and AD-104 provenance.

## C. SELECTION
Native tensor catalogue, full STAR-FRAME stabiliser, Q-type result, equivariance, axis matching, spectral/star comparison, A1 claims, locality and H_UNIQUE.

## D. TRANSPORT
Φ on L and S+, comparison maps, composability, triangle and cycle holonomy, full group, phase kernel, permutation image, signed-permutation image, Levi reduction and full X_GAUGE residual.

## E. ORIENTATION
Overlap definitions and counts, centre transport, monodromy, flip label and terminal.

## F. FAMILY
Type-correct compact carrier, fibration, bundles, vertical operator, Fredholmness, index, multiplicity or INDEX_ONLY.

## G. COMPARATOR
Comparator v2.3, L1–L4, ablation and STRICT/SPLIT_ALL.

## H. ERRATA AND AD COMPLIANCE
H1–H8, AD-85 separate, AD-104–112 and every unresolved decision.

## I. VERIFICATION
Focused tests, full regression, independent checks, verifier count, mutations, registrations, preregistration order and public-tree check.

## J. RELEASE
Full commit chain, parents, tree SHAs, bundle, zip / union manifest, hashes and handoff.

## K. QUESTIONS FOR AUTHOR
AD-113 onward. Each question must include a recommended default, its exact consequence and whether it changes the hard core. Do not ask questions already answered.

## L. NEXT POINTER
T6701 and ranked mathematical obligations justified by the Session 91 residuals.

---

# 19. FINAL INSTRUCTION

Execute Session 91 as a mathematical and implementation session, not a planning-only session.

Prioritise:
1. the measure update theorem under AD-104;
2. the native building-star selector and its full stabiliser;
3. typed vertex-fibre transport and its actual full holonomy;
4. the non-vacuous orientation structure;
5. the type-correct compact family fibration and a genuine Fredholm family.

Preserve the hard core. Preserve STRICT as governing policy. Keep SPLIT_ALL separate. Do not repeat completed S90 work except as regression. Do not conflate AD-104 with the theorem's three mathematical hypotheses. Do not assume Q is real or complex without proof. Do not assume the building stabiliser is \(S_5\). Do not identify finite permutation holonomy with full holonomy. Do not treat an arbitrary added gauge link as native. Do not claim a torsor section is impossible merely because literal plane equality fails. Do not define a Dolbeault or Dirac family without its vertical geometric hypotheses. Do not turn an index into a family count without a multiplicity theorem.

A good Session 91 outcome may be:
- a forced measure update under explicit and fully justified hypotheses;
- a native STAR-FRAME selector;
- a precise stabiliser or holonomy obstruction;
- a proof that the \(3+2\) split must be supplied;
- a non-vacuous orientation monodromy theorem;
- a compact, well-defined carrier with an index but no multiplicity theorem.

A negative result is valuable when it identifies the exact missing mathematical structure.

**Do not force the expected group. Do not force the expected selector. Do not force three families. Do not promote conditional results to unconditional theorems. Do not claim release completeness without a tree-level check.**

The best Session 91 outcome is the strongest reproducible theorem or countertheorem that the native CCDR structure actually supports, with a sharply reduced set of mathematical obligations for Session 92.

**Allocation check: T6531–T6700 = exactly 170 tasks. Next pointer: T6701.**

END OF SESSION 91 PROMPT — T6531–T6700 (170 TASKS).
