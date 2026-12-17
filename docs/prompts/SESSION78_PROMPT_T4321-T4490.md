# OPUS 5.5 — CCDR / ALGEBRA PHYSICS FLOW
# SESSION 78 — 170-TASK STRUCTURAL (ALGEBRAIC) STANDARD-MODEL DERIVATION ON P1, P7, P8, P9

**Focus:** structural mode; close-out of the S74–S78 strategy. Reduce the P7 premise set and assemble the one-family structural theorem chain (D1-1F), while reporting the full D1 result separately. Topics: line-constancy under A3; reduction to a line plus a point field; the left-right reading and the point as an SU(2)_R direction; completion of the octonionic-unit equivalence; X-MAXISO and X27.FOLD as candidate sources of A3; Whitney-path transport for S10; selector normal-fluctuation representations as a possible bosonic doublet carrier; S11-ALG and graph rewiring; the fermionic MAP (Kähler–Dirac ↔ W); external family routes with numerology prohibited; integration and honest D1 / D1-1F verdicts.

**Repository:** https://github.com/rakovpublic/algebraphysicsflows  
**Branch:** `ccdr-derivation-audit`  
**Expected GitHub HEAD at prompt preparation:** `f4cdfe2273911aa6317d2e5d37b75730274c70df` (`f4cdfe22`, published Session 77 snapshot; parent `d2861775`). Re-inspect live HEAD at execution; do not assume it remains unchanged.  
**Session 77 bundle tip claimed by the Session 77 handoff:** `cd82dee` (`S77-VERIFY-RECORD`; `9bec4f9` results; `58f3980` preregistration; the exact full hashes and ancestry must be verified from the actual bundle).  
**Previous session:** Session 77, tasks T4151–T4320.  
**Previous task pointer:** T4321.  
**Session 78 allocation:** T4321–T4490, exactly 170 tasks.  
**Paths in scope:** P1, P7, P8, P9; P2–P6 remain frozen.  
**Strategy context:** session 5 of 5 (close-out). Session 77 reported the A1 axiom reduction, made A3 explicit, found no native source for the selection data, found no native A0 composite with doublet support, and gave scoped no-go verdicts for its tested family routes. The reported D1 blocker is S6 (X16 target-shaped). Session 78 must verify the Session 77 bundle and reconcile its published snapshot before relying on those results.

**Primary objective:** a rigorous algebraic / structural Standard-Model derivation, with every definition, axiom, equivalence, dependency and gap explicit. This is not a physics check.

---

## 0. MISSION AND NON-NEGOTIABLE RULES

This is an implementation and derivation session, not a documentation-only session. Preserve mathematical honesty even when the result is negative. Every claimed proof must have an exact mathematical statement, domain, hypotheses, proof or certificate, and a dependency trail.

### 0.1 Structural mode — binding author directive (17 Dec 2026; AD-13, carried)

The goal is an algebraic / structural Standard-Model derivation, not a physics check. Session 78 performs **no new action, coefficient-sign, vacuum-minimisation, regulator, induced-action, Hessian, mass-ordering or protection work**. Session 74–76 dynamics results stay recorded, and X26.P7 stays frozen as the dynamics register. A task that drifts into dynamics is closed as `BLOCKED_WITH_EXACT_REASON` with the exact reason `structural mode` and the next dependency identified.

Structural claims rest only on:

- representation theory;
- Jordan / Lie / spinor / Clifford algebra;
- incidence and orbit geometry;
- definitions and exact algebraic identities;
- preregistered algebraic principles.

Physics-motivated theory text (the author's Synthesis v3.9, especially §§3.6, 21.2.2 and 21.9) may enter only in two forms:

1. a labelled correspondence: an exact algebraic dictionary recorded as `CORRESPONDENCE`, never as native evidence;
2. a preregistered candidate extension, with adoption `NONE` unless the author later changes it.

Least-matter-occupancy selection, radii, KK spectra, CP magnitudes, Koide relations and any other quantitative or dynamical content of the synthesis are out of scope. Do not use these to select representations, families, coefficients or signs.

The sequence is binding:

1. Reconcile the published Session 77 snapshot with the claimed Session 77 bundle. Commit the exact Session 78 prompt, author decisions and preregistration package before evaluating anything new.
2. Complete Block B. Every Block B ★ task T4336–T4345 must reach a status other than `OPEN` before writing implementation code for Blocks C–G. A scoped no-go or exact blocker is a valid non-OPEN outcome; silently omitting a ★ task is a session defect.
3. Complete Blocks C and D (Whitney-path transport for S10; selector normal-fluctuation carrier for S7 / S11-ALG), keeping the structure group, connection, holonomy, bosonic carrier and statistics separation distinct.
4. Complete Block E (fermionic MAP) and Block F (external family routes), reconciling earlier results before repeating searches.
5. Complete Block G (integration, D1 / D1-1F) and Block H regardless of how much mathematics succeeds.
6. A successful STRUCT result never promotes an N-gate. A result matching the comparator is not, by itself, a derivation.

### 0.2 Scientific status and verdict vocabulary

The baseline remains `SM NOT_DERIVED`; STRUCT remains blocked on all nine paths unless new evidence actually changes those results. The 54 physical N-gates are deferred validation; they are not the measure of Session 78 structural progress.

Task-record verdicts form this closed enum:

`PROVEN_AND_IMPLEMENTED`, `PROVEN_COMPUTER_ASSISTED`, `PARTIALLY_PROVEN`, `CONDITIONAL`, `NUMERICAL`, `FALSIFIED`, `NO_GO`, `BLOCKED_WITH_EXACT_REASON`, `OPEN`.

- `NO_GO` must include `UNDERDETERMINED` or `NO_GO_SCOPED` and its exact scope.
- `CONDITIONAL` must include `CONDITIONAL_ON[...]` with named dependencies.
- `FALSIFIED` must name the exact principle / functional, domain, configuration family and scope tested. Falsifying one principle does not falsify an entire path.
- `UNDERDETERMINED` is valid only after the path's own structure has been applied over the stated domain and remaining non-uniqueness is demonstrated. Missing implementation, missing artifacts or lack of budget is not underdetermination.
- `BLOCKED_WITH_EXACT_REASON` is for a missing input, unavailable artifact, unimplemented prerequisite or resource limit. State the exact missing item and next dependency.
- `OPEN` means not resolved and not adequately tested. A ★ task may not be left `OPEN` without declaring a session defect.
- Never use `UNKNOWN`.

Keep three status systems separate:

1. Task verdicts: the enum above.
2. STRUCT component statuses: `NATIVE`, `ORBIT_INVARIANT`, `CONDITIONAL_ON[...]`, `NO_GO`, `OPEN`.
3. Adoption states: extension-register values controlled only by the author.

Do not put `NATIVE` or `ORBIT_INVARIANT` into the task-verdict enum. Computation does not change an adoption state; only an explicit author decision may do so. `NATIVE_COMPOSITE` is not a new STRUCT status: record `NATIVE` with an evidence/provenance attribute such as `derivation_mode=COMPOSITE`.

Report classifications are not task verdicts or STRUCT component statuses:

- **D1:** `STRUCTURAL_SM_CONDITIONAL(P7)`. Every unresolved component, including S6, is conditional on a finite, explicit, preregistered, non-target-shaped premise set.
- **D1-1F (AD-16):** a one-family structural conditional report classification covering S1–S5, S7–S11-ALG for one chiral family, with S6 reported separately and unchanged. D1-1F is never reported as D1, `STRUCTURAL_SM_DERIVED`, a three-family derivation or a physical Standard Model derivation.

Author definitions, representative conventions and candidate extensions count as non-native premises and must be listed. A premise set containing a target-shaped condition cannot qualify as a non-target-shaped D1 premise set.

### 0.3 Framework architecture and evidence

The required pipeline is:

`Algebra → concrete builder / registered operations → MathTool → typed flow`.

Extend the existing implementation. Do not create a parallel engine, duplicate framework or wrapper-only result. Reuse and extend, as applicable:

- Session77* (polarisation, isotropy strata, composite connection, composite-carrier classification, family index, one-family spine) and Session76* (torsors, commutant, Yukawa CG, group-level stabiliser);
- Session75* classes (every-edge, star criterion, isotropic decomposition);
- Session 73–74 line-in-cone and Whitney classes;
- Session 70–72 Jordan classes;
- `ExceptionalJordanPairAlgebra`;
- `CCDRFinitePathAlgebra`;
- `DAOModuleFlow`.

For new work, use Session78* classes and registered *-78 operations. Do not rewrite historical evidence; use errata and new versioned graph nodes.

Requirements:

- Every new executable mathematical result has a registered *-78 operation, typed flow, focused test, task record and independent Python check.
- Administrative / provenance tasks require a reproducible artifact or check and a task record. Do not create dummy operations.
- No hardcoded Standard-Model matrices, charges, representations, masses, mixing angles or target group dimensions.
- The comparator is read only by the STRUCT gate's comparator method.
- Witnesses are computed from native inputs, and mutation tests stay active.
- Exact rational / symbolic certificates are preferred. Floating-point exploration may discover candidates but cannot certify exact rank, equality, stabiliser, kernel, orbit or index claims. Any numerical calculation must state its tolerance and be backed by an exact certificate or be labelled `NUMERICAL` / `PROVEN_COMPUTER_ASSISTED` with an explicit scope.

### 0.4 Path independence and attribution

P1 ↔ P7 interact only via `MAP.CDT_dynamics→P7`. SHARED results enter a path only via `MAP.SHARED→Pk`. P1 and EJP content are identified only through a proved bridge (Block G). P7, P8 and P9 count as distinct evidence only where their own data enters the gate inputs: cone constraint, interpolation, bosonic carrier, fermionic carrier and/or link data.

A result established in a conditional torsor / link model must not be inserted into the P7 native baseline without the required MAP and dependency tags. A Synthesis correspondence is never a MAP and never enters STRUCT.

### 0.5 CCDR hard core

The hard core is local asynchronous dimensional reduction, one dimension at a time, with \(\chi_D^{sat}\to1\). No time crystals, oscillating crystallisation or global collapse. No extension modifies this hard core.

Session 77 reported:

- saturation does not imply rank-one purity;
- the scalar hard core (qRank filtration) admits stars with 0, 1, 2 or at least 3 lines;
- A3 (one projective line per vertex star) is not implied by the hard core alone.

What Session 78 may test: the addressed reading of Synthesis §21.9.1 (each reduction step has a direction identity), but only as candidate extension X27.FOLD (§0.7). It must never be used to reinterpret the hard core. A reduction step must be formalised with an existing native rank / dimension / filtration object or with the preregistered X27.FOLD definition. Never invent a map merely because it returns one line.

### 0.6 Geometric hypotheses

Hypersphere, compactification and parent dimension remain hypotheses or symbolic. 3→2 is a conjectural target. The SpatialDimensionBridge contract binds the “three lines” family route (Block F). The Synthesis hexagonal-Brillouin-zone statement (§21.2.2) is a hypothesis to be tested as an external route, never a count. No family multiplicity may be inferred from the number three in a geometric frame without an independent representation-theoretic, spacetime-equivariant and chiral proof.

### 0.7 Extension register v13 and adoption policy

Carry the Session 77 adoption state without silent changes:

- X1a `PROVISIONAL`;
- X3 `PROVISIONAL` (α > 7/12);
- X4 `ADOPTED`;
- X23a.P7 `AUTHOR_DEFINITION` (AD-2);
- `NATIVE_RESOLUTION`: X11, X15, X19;
- `NONE`: all others, including X10-SEL, X16.Pk, X17, X20.Pk, X22.Pk, X23b.Pk, X24.P1, X25, A1.P7, A3.P7 and S11-DYN;
- X26.P7 is frozen as the dynamics register.

New register entries (adoption `NONE` unless the author explicitly changes them):

- **X-MAXISO.P7:** every vertex star lies in the preregistered maximal non-constant isotropy stratum (criterion X of PR-MAXISO-1, applied star by star). Session 77 reported this as the only one of three tested criteria selecting the one-line type. Explicitly disclose the look-elsewhere issue; do not treat the outcome as native selection.
- **X27.FOLD.P7:** “one fold address per reduction step”. The proposed synthesis fold address \((n_k,\epsilon_k)\) becomes an algebraic datum per vertex: a unit direction in a specified native imaginary-unit sphere, with orientation. Its exact algebraic definition and alternatives must be fixed in PR-FOLD-1 before evaluation.
- **X22-BG.P7:** purity as a selected-background condition. Retain an ambient W-valued bosonic selector field space, constrain the selected background to the pure cone, and allow transverse variations. This is contrasted with X22-CFG (all configurations restricted to the cone). It is a candidate extension; it is not implied merely by the existence of a W-valued cochain module.

Carry AD-7 consolidation unchanged:

- X13 is a representative convention.
- X10 is a representative convention only; X10-SEL stays open.
- X8 is an alias under X16.P1.
- X9 and Y1 are frozen.
- X1b is symbolic.
- X7b is physical and `NONE`.
- X2 is not adopted.

Only the author changes adoption states. Derive, do not select. Implication and equivalence edges are structural facts, not adoptions. `CORRESPONDENCE` edges (Synthesis dictionary) are labels and never feed STRUCT.

### 0.8 STRUCT gate, S11 versioning and report classifications

S1–S10 remain exactly as defined in Sessions 71–73. S11 is evaluated as S11-ALG (AD-11); S11-DYN stays a separate, unpassed, deferred requirement. S11-v1 (historical AD-3) stays historical.

**S11 rewiring (audit L8, binding).** Session 77 reports that P7.STRUCT77.S11 depended on three inherited v1 nodes: `SHARED.proton_protection71`, `SHARED.exotics71` and `SHARED.families_e7_72`. Session 78 creates `P7.STRUCT78.S11` (and P8 / P9 / P1 analogues) with each inherited dependency explicitly classified:

- **S11-ALG:** algebraic triplet / exotic inventory with algebraic fates. Permitted algebraic fates: projected; vector-like; gauge-orbit direction / candidate Goldstone direction; identified companion multiplet; unresolved. Do not call a direction physically “eaten” without gauge dynamics.
- **S11-DYN:** mass mechanism, light-doublet protection, proton stability and mass ordering.
- **S6:** family-route content and family multiplicity.

No historical node is mutated. Separation alone is not a pass: the carrier must be native, and the multiplet inventory must be complete.

STRUCT component statuses are `NATIVE`, `ORBIT_INVARIANT`, `CONDITIONAL_ON[...]`, `NO_GO`, `OPEN`.

`ORBIT_INVARIANT` requires: (i) a single orbit; (ii) equivariant invariants; and (iii) a native orbit-type / relation selection. Record `MICHEL_CRITICAL`, `ORBIT_INVARIANT` and `NATIVELY_SELECTED` separately.

### 0.9 Pre-registration, ancestry and delivery

**Input state:** the published branch at prompt preparation is `f4cdfe2273911aa6317d2e5d37b75730274c70df`, with parent `d2861775d2dc3ccc8995948080d450f4e2da2988`. The published commit contains the Session 77 prompt, report, handoff, task records, audit artifacts, Session77 Java sources and Python checker. Its published commit history is a one-parent upload snapshot; do not assume it preserves the original Session 77 preregistration/results ancestry.

**Required Session 77 bundle check:** obtain `session77.bundle` and verify the claimed tip `cd82dee`, preregistration `58f3980`, results `9bec4f9`, and Session 76/75/74 refs using full object IDs from the bundle. Run `git bundle verify`, `git bundle list-heads`, `git cat-file -t` and ancestry checks. Do not trust short hashes alone. The full hashes in the bundle and the relation of the commits to one another are authoritative.

Reconcile in this order:

1. Fetch the live branch and record its exact HEAD, parent(s), tree and cleanliness.
2. Verify the bundle and whether the original S77 commits and earlier refs are present and reachable.
3. Compare the bundle tip tree with the published `f4cdfe22` tree. Produce a path-by-path tree diff and identify all differences, especially generated manifests, modes, `.gitattributes`, audit files and `pax_global_header`.
4. If the bundle tip is already an ancestor of the live HEAD, do not merge it again. If the trees are identical but the bundle ancestry is not reachable, create the preregistration commit with the live public HEAD as first parent and the verified Session 77 bundle tip as second parent. If trees differ, reconcile explicitly before Commit 1; preserve both histories and explain each resolved path. Never overwrite the published report or silently choose one tree.
5. If the bundle is unavailable, record `ANCESTRY_UNVERIFIABLE_AFTER_SQUASH`. Continue only with artifacts whose exact contents and hashes are available from the published snapshot. Every result depending on missing preregistration or ancestry becomes `BLOCKED_WITH_EXACT_REASON`; never fabricate provenance.

Before Commit 1 (setup and provenance only; no evaluated Session 78 result code):

- inspect current branch, bundle, manifests, source tree, task pointer and hygiene;
- repair hygiene (`pax_global_header`, `.gitattributes`, executable modes);
- prepare the exact prompt, author-decision JSON, register v13 snapshot, principle files, Decision Packet v11 and ledger.

**Commit 1 — preregistration, strict ancestor of every Session 78 result:**

- verbatim prompt at `docs/prompts/SESSION78_PROMPT_T4321-T4490.md`;
- `docs/audit/AUTHOR_DECISIONS_S78.json` and `docs/audit/STRUCTURAL_MODE_S78.md`;
- register v13 snapshot;
- principle files, each with competing outcomes: `PR-LINE-2` (line constancy / reduced configuration), `PR-OCT-1` (line ↔ splitting / octonionic unit; point ↔ SU(2)_R unit), `PR-MAXISO-1` (star-level criterion X), `PR-FOLD-1` (X27.FOLD definition and correspondence dictionary), `PR-WPT-1` (Whitney path / trace-form complement / connection / holonomy), `PR-NM-1` (selector tangent / normal representations and AD-14 branches), `PR-KD-1` (fermionic MAP candidates), `PR-FAM-78` (external family routes and numerology ban);
- Decision Packet v11 and immutable ledger.

No evaluated results go in Commit 1. Test/verifier scaffolds that encode expected outcomes must be added after Commit 1. Purely administrative scripts may be added before it only if they contain no Session 78 result assumptions; document this distinction.

**Commit 2 — results:** everything else. Every selection, equivalence or route verdict cites its prereg hash and strict-ancestor Commit 1.

Delivery:

- `git status --porcelain` must be empty before bundling.
- Primary: create `session78.bundle` from the correct common ancestor through HEAD, with verified Session 74/75/76/77 refs reachable; run `git bundle verify` and `git bundle list-heads`.
- Fallback: one full ZIP from `git archive HEAD` (all of `docs/audit/`, all sources and history-independent current files), plus `docs/audit/UPLOAD_CHECKLIST.md` and regenerated upload manifest. No changed-files overlay ZIP. A ZIP does not preserve ancestry.
- Give exact import, push (`git push origin session78:ccdr-derivation-audit`) and post-upload check commands.
- Verify no `pax_global_header` exists in tree, index, worktree, bundle or archive.

### 0.10 Structural evidence: definitions, axioms, equivalences, selections

Structural claims may rest on representation theory, algebraic identities, incidence / orbit geometry and algebraically forced relations. They never rest on fitted magnitudes, chosen coefficients or vacuum computations.

For every selection datum, keep five levels separate:

1. **Definability:** the datum (minimal tripotent, collinear pair, line, complex structure, 4|6 splitting, section) is expressible by native operations.
2. **Equivalence:** proven equivalences between characterisations, e.g. point + line ↔ (complex structure J, J-compatible 4|6 splitting) ↔ Albert idempotent + compatible octonionic unit, on the repository objects.
3. **Native source:** an existing P7 object (not chosen for the target) supplies the datum.
4. **Orbit-type selection:** a preregistered, non-target-shaped algebraic criterion singles out the orbit type.
5. **Definition / adoption:** if no native source exists, the datum can enter only as an author definition or extension.

Do not promote level 1 or 2 to level 3 or 4. An equivalence moves a gap; it does not close it. Preregister every target-informed principle (PR-LINE-2, PR-OCT-1, PR-MAXISO-1, PR-FOLD-1, PR-WPT-1, PR-NM-1, PR-KD-1, PR-FAM-78) with competing outcomes before computing. A `CORRESPONDENCE` (Synthesis dictionary) is a separate label-only category below these five levels; it never moves a gap or feeds STRUCT.

### 0.11 Quadratic cone and all-face polarisation convention

Use one explicit convention throughout Session 78. Let \(Q:W\to V\) be the full vector-valued quadratic map defining the pure / minimal-tripotent cone, and let \(B:W\times W\to V\) be its symmetric polarisation, normalised so that \(Q(x)=B(x,x)\). Then

\[
Q((1-t)x+ty)=(1-t)^2Q(x)+2t(1-t)B(x,y)+t^2Q(y).
\]

For a simplex with barycentric coordinates \(\lambda_i\), the exact identity to prove / use is

\[
Q\!\left(\sum_i\lambda_i x_i\right)
=\sum_i\lambda_i^2Q(x_i)+2\sum_{i<j}\lambda_i\lambda_jB(x_i,x_j).
\]

Do not replace the full vector-valued system by a single scalar quadratic, sampled component or rank surrogate. Prove the identity for every independent quadratic component / generator used by the repository's pure-cone equations. Establish that the repository's X23a Whitney interpolant is exactly this affine map on each simplex and that X23b is exactly the required complete pairwise condition. Edge admissibility implies higher-face admissibility only under these proved hypotheses; do not infer it from an edge sample or one scalar equation.

Session 77 reported A1 as equivalent to X22 plus complete edge B-admissibility for the X23a affine interpolation. Treat this as a prior proved result with its recorded scope, not as permission to enlarge its domain. Reconcile the exact algebraic proof and the tests; if the continuous all-face statement, the converse or the repository-object identification has a narrower scope than the report summary, state that scope exactly.

### 0.12 Statistics and native carrier rules

Every carrier has a statistics tag: bosonic (selectors, Higgs fields, links) or fermionic (matter). A finite Dirac operator acts only on fermionic \(H_F\). A Higgs may arise from a genuine inner fluctuation if the relevant triple supports it, or be an independent bosonic field; do not conflate those cases. Sessions 74–76 had native \(D_F=0\) and no native Higgs fluctuation, so \(\phi\in A_0\) remains X25 `NONE` unless a native bosonic A0 field-space construction is proved.

Distinguish:

- an abstract representation module;
- a composite expression in native data;
- a bosonic field-space of admissible configurations / variations;
- a local gauge transformation law;
- an actual native field entering a path construction.

A list of algebraic composites does not establish a field. To count as a native bosonic carrier, give the configuration space, native construction map, statistics, transformation law and nontriviality / support statement. Cochain degree alone does not establish statistics; prove whether the bosonic selector and fermionic Kähler–Dirac matter are distinct native carriers. Boson–fermion bilinears are couplings, never bosonic mass terms by themselves. A result that violates this is at most `SCOPED[statistics-inconsistent]` and does not feed STRUCT.

**AD-14 branch discipline:**

- `X22-CFG`: every selector configuration is constrained to the pure cone. Allowed infinitesimal variations are tangent to the cone; quotient-normal fluctuations are not admissible field variations. Still compute the tangent representation and test whether it contains a candidate doublet.
- `X22-BG`: the ambient W-valued bosonic selector field space is retained; only the selected background is constrained to the pure cone. Transverse normal fluctuations are candidate bosonic degrees of freedom. Prove the field-space, construction map, statistics, transformation law and support; do not assume they are native merely because W exists.

X25 and X20 are distinct:

- X25 is an independent native bosonic A0-valued field-space.
- X20 is the required statistics/carrier separation between bosonic selector variables and fermionic matter.
- X22-BG may bypass the need for X25 if a native W-valued bosonic normal-fluctuation carrier is proved; it does not turn X25 into X20. X20 remains a separate dependency unless a native proof establishes distinct bosonic and fermionic fields.

### 0.13 Transporter geometry and Whitney-path transport

Keep five objects distinct:

1. a torsor / principal bundle;
2. an edge path / section;
3. a principal connection;
4. curvature / restricted holonomy;
5. gauge dynamics.

The principal connection is \(\mathfrak h\)-valued. The \(\mathfrak m\)-valued part of \(\mathfrak k=\mathfrak h\oplus\mathfrak m\) is the solder / coset form and must be reported separately.

Session 78 tests one specific construction (PR-WPT-1):

**(a) Edge path.** The X23a affine Whitney interpolant \(x(t)=(1-t)x_v+tx_w\) is an author-defined path (AD-2). Under A1 it stays in the cone. Under A3, projective labels lie on a common line on each connected component of the distinct-label graph. Prove that the *decorated projective image* is a path in \(K/H\) or the relevant homogeneous orbit. Crucially, projective endpoints do not by themselves determine a unique affine path in W: changing vector phases / normalisations may change the projective path. Prove that native configuration data supplies the actual vector representatives, or prove the induced projective path is independent of those choices up to a precisely stated gauge transformation / reparametrisation. Otherwise record the extra representative/phase convention as a non-native premise and do not call the path native.

**(b) Complement.** Compute the complement \(\mathfrak m\) of \(\mathfrak h=\operatorname{Stab}_k(p)\) orthogonal for the trace form of the native module, \(B_W(X,Y)=\operatorname{ReTr}_W(\rho_W(X)\rho_W(Y))\), and the \(W\oplus A_0\) control form. For anti-Hermitian conventions, state the sign convention (e.g. \(-\operatorname{ReTr}\)); orthogonality is unchanged. Prove Ad(H)-invariance, non-degeneracy on \(\mathfrak h\), direct-sum property and uniqueness for this *specified form*. Compare with Killing-orthogonality and the Session 77 family of invariant complements. Do not claim that all invariant complements are unique if \(\operatorname{Hom}_{\mathfrak h}(\mathfrak m,\mathfrak h)\ne0\).

**(c) Transport.** The horizontal lift of a well-defined decorated path gives parallel transport. Prove existence, uniqueness for a fixed initial point/path/connection, gauge covariance, and that the resulting transporter lies in the native torsor. Distinguish unique transport for a specified path from uniqueness given endpoint data alone. The latter does not follow from a homogeneous-space connection. Prove no independent link variable is introduced.

**(d) Holonomy.** Compute exact plaquette / loop holonomies on admissible [3,3], [4,3], [4,4] configurations (one size beyond if feasible) and the Ambrose–Singer holonomy algebra. State the basepoint, loop family, bundle and connection. Numerical path samples alone do not certify the holonomy algebra.

**Native-status rule.** Under AD-8, the composite connection is `NATIVE` with `derivation_mode=COMPOSITE`, conditional only on the already declared selection premises, only if (a)–(d) are proved from native data plus author-defined X23a, including projective representative/gauge covariance, a well-defined base path, connection, transport and holonomy. Otherwise state exactly which object is native and which remains conditional.

**Structure group versus holonomy (binding).** An Abelian restricted holonomy algebra on paths confined to \(P(\ell)\) does not imply that the principal structure group of the native bundle is Abelian. Report separately: (i) full structure group; (ii) principal connection algebra; (iii) allowed local gauge transformations; (iv) restricted holonomy algebra for the tested loops; (v) image / tangent directions of the selected configuration. Do not infer that the full non-Abelian gauge structure is absent merely from Abelian holonomy on one restricted subspace.

**Preregistered competing outcome (audit L6).** Under line constancy, paths may be confined to \(P(\ell)\simeq\mathbb{CP}^1\simeq S^2\) (subject to the verified projective/affine path result). The induced restricted holonomy may be trivial or Abelian. If so, prove only the exact restricted-holonomy theorem supported by the computation. A stronger A3–S10 no-go requires a proof that *every admissible configuration-derived connection in the declared class* lacks the needed non-Abelian local connection content; do not infer that from one pullback connection. No coefficient or induced kinetic term is evaluated.

### 0.14 Resource-limited verification and priority

Budget:

- Use the Session 77 recorded telemetry as the baseline: compile 21.7 s; focused Maven 47/47 in 344.1 s; Python 21/21; verifier 13/13. The Session 77 evidence is recorded; do not rerun it merely to reproduce the baseline.
- One final clean offline compile.
- One focused Maven invocation: Session78 critical test + Session77–Session71 critical tests + catalogue, target under 12 minutes. If budget is exceeded, record exact timing and outcome; do not drop the Session 78 critical tests or claim tests passed when they did not.
- One consolidated `tools/session78/check_independent78.py` run.
- One `tools/session78/verify_session78.py` run against the final tree and bundle.
- Full suites: `NOT_RUN_RESOURCE_LIMIT`. CI: `CI_NOT_RUN` — Co-Scientist cannot launch CI in this session. Never fabricate results.

**Session 77 evidence caveat:** the published `check_independent77.py` uses NumPy float64, SVD/tolerance tests and seeded finite/random samples for some checks; its 21/21 result is a recorded successful checker run, not a universal exact proof of every continuous identity. Session 78 must preserve the 21/21 telemetry while stating this limitation. New Session 78 exact equality/rank/stabiliser claims must use rational/symbolic certificates or explicitly scoped computer-assisted proofs; do not copy the floating-tolerance method as an exact proof.

Priority:

- Block A.
- Block B ★ T4336–T4345: line constancy, reduced configuration, left-right reading, octonionic-unit equivalence, stabiliser conventions, X-MAXISO and X27.FOLD. Critical path.
- Block C ★ T4366–T4371: Whitney-path transport (S10).
- Block D ★ T4391–T4396: selector tangent / normal carrier and S11-ALG.
- Block E ★ T4416–T4419: fermionic MAP.
- Block F ★ T4436–T4439: external family routes.
- Remaining tasks of B–G.
- Block H always.

Path budget: P7 ≥ 102, P8 + P9 ≤ 25, P1 ≤ 17. Do not invent tasks. Keep task titles verbatim in records. A ★ task left OPEN is a defect. A third-or-later deferral must be closed with an exact blocker.

### 0.15 Author Decision Inputs — binding

Commit verbatim as `docs/audit/AUTHOR_DECISIONS_S78.json`. Every dependent task records its branch.

**Carried decisions:**

| ID | Binding decision |
|---|---|
| AD-1 | Saturation does not imply purity. |
| AD-2 | X23a is an author definition (affine Whitney interpolation); it is not retroactively native. |
| AD-3 | Historical only; superseded for the operative structural gate by AD-11. Preserve old records. |
| AD-4 | X25 `NONE`; native carrier must be proved before use. |
| AD-5 | X17 not adopted. |
| AD-6 | Native family search; no three-copy adoption. |
| AD-7 | Consolidation in §0.7. |
| AD-8 | Links are not native unless path, section and connection are derived from the path's data. |
| AD-9 | Free signs stay open in X26.P7; no new sign work in this session. |
| AD-10 | Induced actions are historical only; no induced-action work in this session. |
| AD-11 | YES: S11-ALG is the structural gate. Scenario A is S11-DYN, unpassed. A native carrier and complete inventory are required. |
| AD-12 | NO: labels are not pure by definition; A1 is not a definition. A later full-field definition would be `AUTHOR_DEFINITION`, never native. |
| AD-13 | Structural mode; no new dynamics. |

**New decisions (binding defaults for Session 78):**

| ID | Question | Binding answer |
|---|---|---|
| AD-14 | Is purity a constraint on all configurations (X22-CFG) or only on the selected background (X22-BG)? | **Evaluate both branches; adopt neither.** X22-CFG: variations tangent to the cone; still test tangent representation. X22-BG: ambient W-valued bosonic selector space retained, selected background pure; test normal fluctuations as a candidate bosonic carrier. X22-BG is not automatically native. |
| AD-15 | Adopt X-MAXISO as the source of A3? | **NO.** Test exactly what it implies, all admitted star types and the look-elsewhere issue. Keep adoption `NONE`. |
| AD-16 | Accept D1-1F as a close-out report classification? | **YES, classification only.** S6 remains separately reported and unchanged; D1 is still reported independently. D1-1F is never a gate promotion or a derived-SM claim. |
| AD-17 | May the fold-address picture enter as a labelled dictionary and as a candidate extension? | **YES, limited.** Synthesis dictionary as `CORRESPONDENCE` only; X27.FOLD is preregistered and tested, adoption `NONE`. It cannot redefine the CCDR hard core. |

These decisions do not authorize any unlisted adoption. Every task states the applicable AD-14 branch and the AD-15 / AD-17 status. Only the author can change adoption states.

---

## 1. BASELINE — RECONCILE BEFORE WORK

### 1.1 Session 77 baseline (claimed bundle tip cd82dee; published snapshot f4cdfe22)

The published Session 77 report states:

- Task outcomes: `PROVEN_AND_IMPLEMENTED 82`, `PROVEN_COMPUTER_ASSISTED 47`, `NO_GO 20`, `CONDITIONAL 13`, `PARTIALLY_PROVEN 4`, `BLOCKED_WITH_EXACT_REASON 4`, `OPEN 0` (170 tasks).
- STRUCT blocked on all nine paths; no three-family claim; D1 not reached.
- Catalogue: 4260 operations; typed graph v12: 1012 nodes / 2080 edges / 0 violations.
- Verification: clean offline compile exit 0 in 21.7 s; focused Maven 47/47 in 344.1 s; independent Python checker 21/21; Session 77 verifier 13/13. Full suites `NOT_RUN_RESOURCE_LIMIT`; CI `CI_NOT_RUN`.

**Selection spine:**

- A1 reported as equivalent to X22 plus X23b complete edge B-admissibility for the X23a affine Whitney interpolation.
- Pure cone reported equal to minimal tripotents up to scale.
- Session 77 distinguishes `colinear` (the relation `q(x,y)=0` / pure pencil / cap-dimension 3 in its stated model) from **Jordan collinear**, which is strictly stronger in the report's Peirce test. Session 78 must keep these terms distinct and identify exactly which relation A3 and line-constancy use.
- Baez–Huerta point-plus-line form reported proven; F4 form gives `Stab(E22)=Spin(9)`; the octonionic-unit form remained blocked.
- No native source for the selection point, complex structure, line or E22 was reported.
- The hard core admits multi-line stars; A3 is an explicit premise.
- Criterion X selected the one-line type in the tested stratum; Michel criticality and principal-isotropy criteria did not. This is subject to the look-elsewhere disclosure.

**S10:**

- Homogeneous-space connection geometry was computed; the complement is non-unique (`Hom_h(m,h)=2`); `(k,h)` is not a symmetric pair; homogeneous-space curvature rank reported as 13.
- No native edge path was found; S10 remains `CONDITIONAL_ON[X17-min]`.

**S7 / S11:**

- A0 composites of cone-valued selectors were reported triplet-only; X25 remains `NONE`.
- The A0 commutant projector `P_D=(36Y^2-4)/5` was reported as the unique equivariant doublet-pair projector on A0; S11-ALG remains `CONDITIONAL_ON[X25]` because there is no native carrier for it.
- S11-DYN is deferred under AD-11.

**S6 and one-family spine:**

- Session 77's tested index, grid, Peirce and same-line routes all received `NO_GO_SCOPED`.
- The algebraic W-content was reported as six sectors with primitive lattice charges `6Y=(-3,2,-4,1,6,0)` in the report's declared sector order; anomaly traces vanish and B−L is identified.
- Fermionic realisation remains conditional on a fermionic MAP.
- Minimum premise set reported by Session 77: `{A1 or (X22, X23b), X23a (AUTHOR_DEFINITION), A3, X10, X17-min, X25, fermionic MAP}` plus X16 (target-shaped) for full D1.

All items above are **reported baseline facts**, not permission to broaden the proof domain. Reconcile every cited task, operation, typed node and evidence artifact before relying on it. Where the report summary compresses a condition or a numerical test, preserve its exact scope.

### 1.2 External audit and known reconciliation points

The Session 77 published handoff / audit findings to carry:

- The first published fallback was a changed-files ZIP overlay; Session 78 must create a full archive, not another overlay.
- `colinear` is not interchangeable with Jordan collinear.
- Stabiliser conventions were mixed in historical reports (12/13 vs 14 and other projective/linear dimensions). Session 78 must issue one exact table with definitions, not silently alter historical records.
- Under A3, adjacent distinct-label stars are reported to share a line; this yields line constancy on components of the distinct-label graph, subject to degenerate/equal-label edges.
- The left-right reading is a candidate theorem: the line stabiliser is expected to have `su(3)+su(2)+su(2)+u(1)` type; the point moves under one SU(2) factor (candidate SU(2)_R/U(1)), while the other factor fixes each point of the line. Prove or refute.
- X23a supplies an author-defined affine edge interpolation; projective endpoint data alone may not fix its path. Resolve representative / phase covariance.
- The normal space at a pure-spinor point is a promising candidate representation; derive it exactly. Do not assume a bosonic carrier from a vector-space decomposition alone.
- S11 graph still requires versioned rewiring of proton-protection, exotics and family dependencies.
- Criterion X was one of three preregistered criteria and was the only one reported to select one-line stars; disclose this selection history.
- D1 was reported blocked by S6; D1-1F is a separate possible report classification.

**Synthesis v3.9 insights admitted only as labels / candidates:**

- §21.9 Step 4 may correspond to the point as an imaginary quaternionic / SU(2)_R unit and the fold-address direction.
- The line may correspond to `(sigma, Im(O) unit)` in the Dubois-Violette–Todorov / Krasnov-type reading.
- §21.9 Steps 1–2 may correspond to restriction Spin(11) → Spin(10) with an oriented normal; test this separately from Spin(10) → Spin(9).
- §3.6 may motivate maximal little-group / isotropy testing.
- §21.2.2 may motivate a crystallographic family route, but is not a multiplicity count.
- §21.2.1 (`Z3 → SU(3)`, `Y=Im S_Regge/2π`) and Koide statements are not structurally usable in this session.

### 1.3 Files to re-read

- `SESSION77_REPORT_T4151_PLUS.md`, `SESSION77_HANDOFF.md`;
- `docs/audit/TASK4151_PLUS_*`, especially `SELECTION_SPINE.md`, author-decision consequences, typed graph, evidence bundle, task records and verification summary;
- `docs/audit/AUTHOR_DECISIONS_S77.json`, `docs/audit/STRUCTURAL_MODE_S77.md`, register v12 snapshot and preregistration ledger;
- `Session77*`, `Session76*`, `Session75*` and Session 70–74 Jordan / line-in-cone sources;
- `tools/session77/*`, `Session77_audit.md` if present in the verified bundle, and the exact bundle manifest.

### 1.4 Block map — 170 tasks

| Block | Tasks | Count | Content |
|---|---:|---:|---|
| A | T4321–T4335 | 15 | Preflight on current public HEAD and S77 bundle; hygiene; AD-14..AD-17; register v13; S11 rewiring; stabiliser conventions; terminology |
| B | T4336–T4365 | 30 | Gated selection reduction: line constancy, line + point field, left-right reading, octonionic unit, g'' bookkeeping, X-MAXISO, X27.FOLD |
| C | T4366–T4390 | 25 | Gated S10: trace-form complement, Whitney-path transport, structure group vs holonomy, AD-8 verdict |
| D | T4391–T4415 | 25 | Gated S7 / S11-ALG: selector field space, tangent / normal representations, AD-14, doublet / triplet inventory, rewired S11 |
| E | T4416–T4435 | 20 | Gated fermionic MAP: Kähler–Dirac ↔ W, Lorentz compatibility, chirality and real structure |
| F | T4436–T4455 | 20 | Gated family routes: spin–taste, crystallographic directions, three-lines bridge; X16 verdict |
| G | T4456–T4475 | 20 | Integration: one-family theorem, premise set, D1 / D1-1F, P8/P9, P1 MAP, strategy close-out |
| H | T4476–T4490 | 15 | STRUCT, deferred N-gates, records, verification, full archive and delivery |

---

## 2. BLOCK A — TASKS T4321–T4335 — PREFLIGHT, PROVENANCE, HYGIENE, AUTHOR INPUTS, REGISTER V13, S11 REWIRING, CONVENTIONS

**T4321. Inspect the live repository and establish the Session 78 input state.** Inspect the live branch and record exact HEAD, all parents, tree, cleanliness and task-pointer collisions. Expected current public HEAD at prompt preparation: `f4cdfe2273911aa6317d2e5d37b75730274c70df`; re-inspect and use the actual live tip. Fetch `session77.bundle`; verify full commit hashes for the claimed tip `cd82dee`, results `9bec4f9`, prereg `58f3980`, and Session 76/75/74 refs. Compare the bundle-tip tree with the published HEAD tree, report all path differences, and confirm T4321–T4490 are unused. Do not create Commit 1 before T4327 and do not evaluate Session 78 candidates before it.

**T4322. Establish Session 77 ancestry.** Verify bundle object existence, parents, reachability and the preregistration-before-results order. If the bundle tip is already reachable from live HEAD, do not duplicate it. If not, preserve live HEAD as first parent and merge the verified bundle tip as a second parent of Commit 1; reconcile identical or differing trees explicitly. If the bundle is unavailable, record `ANCESTRY_UNVERIFIABLE_AFTER_SQUASH`; never fabricate ancestry or full hashes.

**T4323. Repository hygiene before preregistration.** Remove tracked `pax_global_header`; restore `.gitattributes` and executable modes; regenerate the upload manifest for the reconciled input tree; verify hygiene in tree, index and worktree.

**T4324. Reconcile the Session 77 baseline from telemetry and source evidence.** Use recorded telemetry (compile 21.7 s, focused Maven 47/47 in 344.1 s, Python 21/21, verifier 13/13) without rerunning a baseline. Trace every major Session 77 result to task record, Java operation, test, typed node and evidence. Explicitly disclose that the published independent Python checker uses float64/SVD/tolerances and seeded finite tests for some checks; the 21/21 run is recorded evidence, not a universal exact proof. Record any tree/bundle/provenance gaps.

**T4325. Commit the canonical author decisions.** Write `docs/audit/AUTHOR_DECISIONS_S78.json`: AD-1..AD-13 carried and AD-14..AD-17 binding exactly as §0.15. Record defaults without silently changing any earlier adoption state.

**T4326. Declare the structural-mode freeze and correspondence policy.** Write `docs/audit/STRUCTURAL_MODE_S78.md`: X26.P7 frozen; no new dynamics; Synthesis content admitted only as `CORRESPONDENCE` labels or preregistered candidate extensions; excluded synthesis content listed; the difference between candidate extension and native result explained.

**T4327. Finalise register v13 and create preregistration Commit 1.** Add X-MAXISO.P7, X27.FOLD.P7 and X22-BG.P7 (all adoption `NONE`). Write `PR-LINE-2`, `PR-OCT-1`, `PR-MAXISO-1`, `PR-FOLD-1`, `PR-WPT-1`, `PR-NM-1`, `PR-KD-1`, `PR-FAM-78`, each with competing outcomes and scopes, plus the immutable ledger. Commit 1 is a strict ancestor of every Session 78 result. Preserve verified S77 ancestry as specified in §0.9. No evaluated results go in Commit 1.

**T4328. Decision Packet v11.** Record AD-14 branches (X22-CFG / X22-BG), AD-15 (X-MAXISO), AD-16 (D1-1F), AD-17 (correspondence / X27.FOLD), with exact STRUCT consequences. Carry Q-77.1..Q-77.4 and add any new provenance discrepancy as a separate question, not an assumed result.

**T4329. Create Session78CriticalDerivationTest scaffold after Commit 1.** Fast exact tests only (target under 3 minutes for Session 78-only critical checks), exercising every *-78 operation through typed flows. Tests must not encode a desired mathematical result where PR files allow alternatives.

**T4330. Write `docs/audit/TASK4321_PLUS_BASELINE.json`.** Record live input state, bundle and ancestry status, tree reconciliation, Session 77 telemetry, evidence caveat for Python checks, audit L1–L10, source hashes and starting STRUCT table.

**T4331. Create verifier scaffold `tools/session78/verify_session78.py` after Commit 1.** Check Session 77 verifier invariants plus correspondence isolation (no CORRESPONDENCE edge feeds STRUCT), S11 rewiring integrity (historical nodes unmutated), stabiliser-convention table, AD branch immutability, provenance/ancestry, operation/test registration and full-ZIP delivery (not an overlay). A missing input is FAIL, not an automatic pass.

**T4332. Stabiliser convention table (audit L3).** Produce one exact table for point, line, point + line, projective pair ([e1],[e2]), linear pair (e1,e2), and the star types of T4172/T4181. For each, give the defining equations and stabiliser in so(10) and k, with vector / projective / subspace action distinguished. Reconcile 12/13/14/26 only after deriving each from its own definition. Derive the 12-dimensional g'' as an explicitly identified subalgebra; name every removed or retained u(1) and the datum responsible. No dimension subtraction without an algebraic map / kernel proof.

**T4333. Terminology erratum: colinear versus Jordan collinear (audit L2).** Fix terminology in new code, docs and graph scopes, with errata for history. Decide whether (e1,e2) is Jordan-collinear or only `q(e1,e2)=0`-colinear. Identify the exact relation used by A3, Session 75 every-edge theorem, Session 77 A1 and line-constancy. Never use “collinear” without naming the relation.

**T4334. Rewire S11 under AD-11 (audit L8).** Create P7.STRUCT78.S11 and P8/P9/P1 analogues. Classify every inherited dependency of P7.STRUCT77.S11 as S11-ALG, S11-DYN or S6 with a stated reason. Preserve historical nodes and records. Re-propagate and report the change versus STRUCT77.

**T4335. Publish Block A summary.** List verified input, ancestry, hashes, hygiene, AD decisions, register v13, S11 rewiring and exact blockers before mathematical work.

---

## 3. BLOCK B — TASKS T4336–T4365 — GATED: SELECTION REDUCTION (S1/S2)

★ Tasks T4336–T4345 must reach a non-OPEN verdict before implementation code for Blocks C–G. Everything here is algebraic; no action, coefficient, vacuum or minimiser enters.

**T4336. ★ Line-constancy theorem under A3.** PR-LINE-2. Prove or refute: if every vertex star satisfies A3 and adjacent vertex labels are projectively distinct, the two stars sharing that edge have the same line. Therefore line labels are constant on each connected component of the graph whose edges join projectively distinct labels. State the theorem for equal-label edges, isolated vertices, boundary stars and disconnected complexes separately. Prove it from the exact relation A3 uses (distinguish q-colinearity from Jordan collinearity). Verify by exact enumeration on [3,3], [4,3], [4,4], [5,4] and extend one size beyond if feasible. Enumeration confirms; it does not replace the proof.

**T4337. ★ Reduction to line components plus point fields.** Prove that under A1 + A3 + T4336, each connected component of the distinct-label graph has a fixed projective line \(\ell_\alpha\), with vertex labels a map into \(P(\ell_\alpha)\). State the exact residual configuration space, including isolated vertices, equal-label edges, boundary conditions and compatibility where components meet through degenerate edges. Determine whether all pairs of distinct points on \(\ell\) satisfy the required B-admissibility; prove or refute. Compute the residual global symmetry `Stab_k(ell)`.

**T4338. ★ Left-right reading of the line.** Compute `Stab_so10(ell)` and `Stab_k(ell)` exactly (candidate type `su(3)+su(2)+su(2)+u(1)`, expected dimensions 15/16, not assumed). Identify the two su(2) factors by their actions on the line, W and A0. Prove or refute that `P(ell)` is the homogeneous space `SU(2)_R/U(1) ≅ S²`, that SU(2)_R moves points along the line, and that the other SU(2)_L fixes every point of the line. Give W and A0 decompositions under the line stabiliser. State projective / linear and global-group conventions; do not assume the expected left-right decomposition.

**T4339. ★ Line ↔ (sigma, ±J6) ↔ octonionic unit; point ↔ SU(2)_R unit (complete T4168(b) as a definability equivalence).** PR-OCT-1. Prove or refute on repository objects: (i) what the line determines about the 4|6 splitting sigma and complex structure J6, including signs and orientation; (ii) whether `(sigma, ±J6)` is equivalent to a unit imaginary octonion u in the repository Albert model; (iii) whether a point on ell is equivalent to a unit vector / complex structure J4 in the moving su(2)_R sector; (iv) point + line ↔ `J=J4⊕J6` ↔ `u(5)_J ∩ (so(4)+so(6))_sigma` in the precise Baez–Huerta construction. Initially include the Albert idempotent/frame E22 as a possible required input: prove whether the line alone determines it, or record `CONDITIONAL_ON[X10]`. Give explicit maps, inverses, equivariance and stabilisers. An equivalence moves a gap and never supplies a native source. Compare the DVT / Spin(9) stabiliser in the Albert model with the P7 g'' in so(10): prove conjugacy or refute it, and check its A0 fixed vectors.

**T4340. ★ Derive g'' from the decorated point + line with explicit u(1) bookkeeping.** From T4332, prove which subalgebra is the derived g'' (candidate `su(3)+su(2)+u(1)`, dimension 12). Identify separately the k-centre, stabiliser-centre, hypercharge ray, B−L and J-phase. Compute their actions on W and A0 and state which act trivially, which are independent and which are removed by a proved datum. Use the comparator only inside the gate.

**T4341. ★ ORBIT_INVARIANT test for S1 under A1 + A3.** Is the set of lines in the projectivised pure cone a single K-orbit? Prove or compute its orbit decomposition exactly. With T4337, apply §0.8 criteria (i)–(iii). Record `ORBIT_INVARIANT`, `MICHEL_CRITICAL` and `NATIVELY_SELECTED` separately. A3 remains a premise unless T4342/T4343 supply a valid source; an orbit equivalence alone does not select the orbit.

**T4342. ★ X-MAXISO: star-level criterion (X).** PR-MAXISO-1. Formalise “every star lies in the maximal non-constant isotropy stratum”. Define the partial order being used (conjugacy-class inclusion, isotropy dimension, semisimple rank or another exact order); specify whether stabilisers are projective/linear and in so(10)/k. Prove or refute X-MAXISO ⇒ A3. Enumerate every star type admitted, including one neighbour, two distinct neighbours on the same line, equal-label degeneracies, cone-plane and multi-line stars. Disclose that X was one of three tested criteria and the only one reported to select the one-line type (look-elsewhere). No adoption.

**T4343. ★ X27.FOLD definition and test.** PR-FOLD-1. Define “one fold address per reduction step” before evaluation: per vertex, a unit direction n_v in a specified native imaginary-unit sphere and orientation epsilon_v. Preregister candidate spaces separately: S² of the moving su(2)_R; S⁶ of Im(O); or a specified real A0 unit sphere. For each, prove whether the space and orientation are native, and whether X27.FOLD implies A3, supplies point data only, supplies line data only, or implies nothing. Do not invent a map from the hard core. No occupancy, radius or dynamics.

**T4344. ★ Fold-address correspondence dictionary.** Under AD-17, give the exact Synthesis §21.9 ↔ repository dictionary as `CORRESPONDENCE`, never native evidence: point ↔ Im(H_R) / su(2)_R unit; line ↔ (sigma, Im(O) unit); orientation epsilon ↔ which so(4) ideal is broken. Prove the algebraic parts independently: (a) point breaks exactly one so(4) ideal of Stab(ell), while the other survives in g''; (b) determine whether an outer automorphism exchanging the ideals is native and whether orientation reversal exchanges them. State exactly which ideal is the weak su(2) in repository terms. If a part is only a label, say so.

**T4345. ★ P7 S1/S2 status after the reduction.** Re-evaluate P7 S1/S2 in author state and in each branch (X-MAXISO; each X27.FOLD candidate; AD-14 branches only where relevant; X10/E22 retained or removed). Give the exact minimal premise set in the form `{A1 or (X22,X23b), X23a (AUTHOR_DEFINITION), A3 or proved replacement, X10 or proved replacement}`. State which premises are native, definitions, conventions, extensions or target-shaped. Decide whether X10 remains necessary after T4339; an equivalence does not itself remove X10.

**T4346. Jordan-collinearity of the selected pair.** Exact decision for (e1,e2), and for all pairs on ell. Resolve the T4333 follow-up: distinguish q-colinear pure-pencil pairs from Jordan-collinear pairs by Peirce conditions and exact certificates.

**T4347. Lines variety.** Compute dimension, orbit structure and stabilisers of the variety of lines in the projectivised pure cone; incidence with points; compare with T4177. State whether the variety is a homogeneous space and what data is required to identify it.

**T4348. Admissibility on P(ell).** Prove the exact B-admissibility of every pair of points on ell and the cone-valuedness of X23a Whitney interpolants on every face whose vertices lie on ell. Use the full vector-valued Q/B system of §0.11.

**T4349. Refinement of the reduced configuration.** Prove or refute that barycentric subdivision preserves line-component labels and A1. State the conditions on degenerate edges and whether A3 is preserved at newly introduced stars.

**T4350. Degenerate edges and line changes.** Classify configurations in which a line can change across equal-projective-label edges. Decide whether these configurations satisfy A1 and A3. Give exact counts on [4,3] and the general combinatorial criterion; do not hide such cases by using only the distinct-label graph.

**T4351. Global gluing on the reduced space.** Revisit Session 75 conjugacy-class gluing for a P(ell)-valued point field. Determine whether local g''_v are conjugate inside Stab(ell) by elements of the moving su(2)_R, and compute the exact conjugacy cocycle / obstruction. Distinguish a global subgroup, a reduction of structure group and a groupoid of conjugate subgroups.

**T4352. Spin(2m+1) → Spin(2m) oriented-normal chirality lemma.** Prove the correct branching statement algebraically and distinguish two embeddings: (a) Spin(2m+1) spinor restricted to Spin(2m) splits into the two chiral half-spin modules; an oriented normal / volume convention identifies the two halves; (b) Spin(2m) Weyl spinor restricted to Spin(2m−1) is the spin representation of the smaller group and does not split into two Weyl modules there. Determine whether repository objects realise Spin(11) → Spin(10), Spin(10) → Spin(9), or Spin(10) inside Spin(11)/Spin(10,1), with exact representation maps. Test whether epsilon is supplied by a native CDT time orientation / foliation or only by X27.FOLD. Do not claim a chirality source from Spin(9)=Stab_F4(E22) alone. This is a labelled correspondence to Synthesis §21.9 Steps 1–2 unless native MAP evidence exists.

**T4353. Independent Python cross-check of Block B.** Independently check line-constancy, distinct-label components and degeneracies, Stab(ell) decomposition, octonionic-unit equivalence, stabiliser convention table, X-MAXISO and X27.FOLD. Use exact rational / symbolic methods where possible; Python must not parse Java result matrices as its mathematics input.

**T4354. P8 / P9 rows for the reduction.** State whether line-constancy, left-right reading and octonionic datum are definable on P8/P9 own data. For P9 test frame + unit ↔ line datum; distinguish definability from native selection.

**T4355. Typed-graph update for Block B.** Add LINE2 nodes; equivalence, implication, native-source, selection and degeneracy nodes; X-MAXISO, X27.FOLD and X22-BG extension nodes. Isolate all `CORRESPONDENCE` edges from STRUCT.

**T4356. Falsification watch for Block B.** Report line changes without permitted degeneracy; a Stab(ell) not of the derived type; X-MAXISO admitting multi-line types; failure of any octonionic or SU(2)_R equivalence; or a fold candidate not supplying the claimed datum.

**T4357. Statistics audit for Block B.** Selectors are bosonic labels; no fermionic carrier enters. Record whether any allegedly native selector datum actually comes from the fermionic Kähler–Dirac field.

**T4358. Comparator isolation for Block B.** Witness group data computed natively; comparator read only by the gate.

**T4359. Decision-packet entries for AD-15 and AD-17.** State exactly what X-MAXISO and X27.FOLD settle, their premises, selection bias, and the remaining premise set. Adoption remains NONE.

**T4360. Literature labels for Block B.** Baez–Huerta; Dubois-Violette–Todorov; Krasnov (SO(9) characterisation); Michel–Radicati maximal little groups; Pati–Salam / left-right symmetric algebra. Give exact correspondence or difference; labels only, no imported theorem as native evidence.

**T4361. Errata for earlier records.** Re-scope T4168(b) as an equivalence; reconcile T4172/T4173/T4181 stabiliser figures; correct colinear terminology; do not rewrite history.

**T4362. Timing record for every ★ task.** Record start/end, elapsed time, compute bounds and any resource limit.

**T4363. Write the reduction theorem chain.** `docs/audit/TASK4321_PLUS_SELECTION_REDUCTION.md`: A1 → line-constancy → distinct-label components with global line + point field → left-right reading → octonionic / SU(2)_R equivalences → native-source / selection gaps.

**T4364. P7 selection premise ledger.** Minimal selection premise set in author state and each branch; classify each as author definition, representative convention, candidate extension, native premise or target-shaped.

**T4365. Block B summary.** ★ verdicts first; state exact reduced configuration theorem, what it depends on, and minimum P7 S1/S2 premises.

---

## 4. BLOCK C — TASKS T4366–T4390 — GATED S10: WHITNEY-PATH TRANSPORT

★ Tasks T4366–T4371 must reach a non-OPEN verdict before non-★ tasks of this block. §0.13 applies; no coefficient or induced term is evaluated.

**T4366. ★ Trace-form complement.** PR-WPT-1(b). Compute the `B_W`-orthogonal and `B_(W⊕A0)`-orthogonal complements m of h = Stab_k(p) in k. Prove Ad(h)-invariance, non-degeneracy of the restricted form on h, direct-sum property and uniqueness for each specified trace form. Compare with Killing-orthogonality and the Session 77 two-parameter family (`Hom_h(m,h)=2`). State dependence on centre normalisation and whether the A0 form is degenerate on h. A unique complement for one fixed form does not mean the invariant complement is unique among all forms.

**T4367. ★ Decorated Whitney path.** PR-WPT-1(a). Prove that under A1 + A3 the X23a affine interpolant defines a path in the pure cone and that its decorated projective image lies in K/H on each distinct-label component. Address equal-label edges and boundary cases. Prove that the vector representatives / phases are supplied by native data or that the projective path is well-defined up to gauge. Characterise its image in P(ell) ≅ S² / CP¹. Test geodesicity only after specifying the metric; do not assume affine interpolation is a geodesic.

**T4368. ★ Parallel transport and the torsor.** PR-WPT-1(c). For a well-defined edge path and the specified principal connection, compute the horizontal lift. Prove existence and uniqueness for fixed path and initial point, that its endpoint transporter lies in the native torsor T_vw, and that it is gauge-covariant and configuration-derived with no independent link variables. State explicitly whether endpoint data alone determines it; if not, preserve the path as an input. Compare with Session 76 U=exp(pi X), including whether that element is a canonical transvection or only one torsor representative.

**T4369. ★ Holonomy and the holonomy algebra.** PR-WPT-1(d). Compute exact plaquette / loop holonomies on admissible [3,3], [4,3], [4,4] configurations (one size beyond if feasible). Apply Ambrose–Singer to the actual connection and loop family. Preregistered outcomes: H0 trivial; H1 Abelian u(1) (identify which central generator); H2 non-Abelian subalgebra of g''; H3 leaves h; or another exact algebra. Report restricted holonomy separately from the full structure group and local gauge group. Numerical sampling alone cannot certify the Lie algebra.

**T4370. ★ AD-8 verdict and the A3–S10 relation.** If (a)–(d), including representative/gauge covariance, hold, record S10 as NATIVE with `derivation_mode=COMPOSITE`, conditional only on the declared selection premises. Otherwise report exactly which of path, section, connection, transformation law or holonomy remains conditional. If H0/H1, prove the restricted-holonomy statement for the A3 configuration class. A stronger theorem that *all* configuration-derived connections in a preregistered class fail to realise non-Abelian g'' gauge structure requires a universal proof over that class; do not infer it from one pullback connection. Distinguish `structure group = H` from `restricted holonomy = U(1)`; do not claim the former is Abelian merely because the latter is.

**T4371. ★ Principal-connection versus solder-form content.** Decompose composite data into the h-valued principal connection and m-valued solder form along Whitney paths. Identify coset directions actually explored (candidate moving su(2)_R/u(1)), prove the decomposition is gauge-covariant, and state what part of the full coset bundle is not sampled by the fixed-line paths.

**T4372. Relation to Session 71 pure-gauge result and T4197.** Reconcile exactly with vertex-section links and the Session 71 zero-holonomy result. If T4367 constructs a new path, prove why it differs from the old vertex-only construction. Correct prior status only by erratum / new versioned evidence.

**T4373. Berry-phase form of Abelian restricted holonomy.** If H1, express the plaquette holonomy as an exact Bargmann / Pancharatnam invariant of vertex labels and projective phases. State whether it is gauge-invariant and what additional representative data it requires.

**T4374. Multi-line control.** On admissible multi-line configurations (excluded by A3 if proven), compute holonomy algebra for contrast. Do not mix this control class into the A3 native baseline.

**T4375. Refinement of Whitney-path transport.** Prove / refute subdivision covariance of the path, parallel transport and holonomy. State whether holonomy is exactly invariant under path subdivision or only composes by the connection law.

**T4376. Matter covariance.** Prove covariance of covariant differences for the W-valued field with Whitney-path transporters. Keep fermionic matter and bosonic selector as separate carriers unless a native MAP identifies them.

**T4377. Anomaly bookkeeping with composite gauge content.** For the structure group and restricted holonomy actually obtained, compute the relevant representation and anomaly bookkeeping. Do not report an SU(3)×SU(2)×U(1) anomaly theorem if the derived connection only realises a smaller subgroup.

**T4378. Independent Python cross-check of Block C.** Independently check trace-form complement, Ad-invariance, non-degeneracy, horizontal transport, gauge covariance, loop holonomy and Ambrose–Singer algebra. Exact algebra preferred; no Java output as mathematical input.

**T4379. P8 / P9 rows for S10.** Determine whether their own data supplies a path, section and principal connection. Do not import P7's conditional result without MAP tags.

**T4380. Typed-graph update for S10.** Add WPT path, representative/phase, connection, structure-group, restricted-holonomy and A3–S10 nodes; preserve X17 residual and MAP dependencies.

**T4381. Falsification watch for S10.** Non-unique path beyond gauge; path changes under representative choice; transport leaves torsor; failed gauge law; holonomy outside h; or an invalid inference from Abelian holonomy to Abelian structure group.

**T4382. Statistics audit for S10.** Links are bosonic composites of bosonic selectors. Any coupling to fermionic matter must preserve distinct carrier tags.

**T4383. Comparator isolation for S10.** All witnesses computed from the path and connection; comparator only at gate.

**T4384. Decision-packet entry for X17.** Exact residual after Whitney-path transport; distinguish X17-min as a possible extra link/section choice from the structure group and holonomy conclusions.

**T4385. STRUCT S10 per path.** Report P1/P7/P8/P9 separately: native torsor geometry; path; connection; structure group; restricted holonomy; full S10 gate status.

**T4386. Literature labels for S10.** Kobayashi–Nomizu canonical connections; Ambrose–Singer; composite gauge fields in CP¹ / CP^N models; Berry / Pancharatnam phase. Exact correspondence only; no imported results as evidence.

**T4387. Timing record for every ★ task.**

**T4388. Write the S10 theorem chain.** Add a section to the reduction document containing path definition → representative/gauge issue → complement → connection → transport → holonomy → structure-group distinction → AD-8 verdict.

**T4389. Errata and history for S10.** Record any correction to T4197/T4200 without rewriting prior evidence. Explain whether the new path construction satisfies the same hypotheses as the old no-path theorem.

**T4390. Block C summary.** ★ verdicts first; report what is genuinely native and the exact residual for S10.

---

## 5. BLOCK D — TASKS T4391–T4415 — GATED S7 / S11-ALG: SELECTOR TANGENT / NORMAL REPRESENTATIONS AS BOSONIC CARRIER

★ Tasks T4391–T4396 must reach a non-OPEN verdict before non-★ tasks of this block. §0.12 applies. No mass, sign, vacuum, Hessian, protection or ordering statement (S11-DYN) is evaluated.

**T4391. ★ Native selector field space.** PR-NM-1. From Session 73 bosonic 0-cochains and the Session 76 native framework, state exactly what native selector configuration space exists and its transformation law. Determine whether the bosonic 0-cochain interpretation is actually native and whether its statistics is proven. Record AD-14 branches X22-CFG and X22-BG as distinct hypotheses; adopt neither.

**T4392. ★ Tangent / normal decomposition at the selected background.** At a background pure point e_v (and along ell), compute exactly the tangent space T_e C of the pure cone and the quotient normal representation N_e = W/T_e C. Distinguish this canonical quotient from a chosen orthogonal complement (which may require a metric). Compute both as Stab_k(e_v)-modules and g''-modules. Session 77 suggests tangent dimension 1+10 and quotient normal dimension 5; test the claim and its exact complex/real conventions. Prove or refute that q(e_v,·): W→A0* has kernel exactly T_e C and induces an isomorphism N_e ≅ q(e_v,W) ⊂ A0*. State the dual/covector action explicitly.

**T4393. ★ Doublet content of tangent and normal representations.** Decompose N_e under g'' and the global hypercharge lattice derived in T4267. Test whether it contains the expected colour-singlet weak doublet and its exact 6Y; inventory the accompanying triplet and conjugate representations. Also decompose T_e C, including gauge-orbit directions, and determine whether X22-CFG tangent variations contain any acceptable doublet. Do not assume `5bar → (3bar,1)+(1,2)` or its charge signs; derive them from the native embedding.

**T4394. ★ Native-carrier verdict under each AD-14 branch.** Under X22-BG, test transverse normal fluctuations as a candidate bosonic W-valued carrier: give configuration space, background condition, construction map, bosonic statistics, gauge transformation law and nontrivial support. Explain precisely how this may bypass X25 (independent A0 carrier) without turning X25 into X20. X20 remains the separate bosonic-selector / fermionic-matter distinction unless proven natively. Under X22-CFG, normal fluctuations are not allowed; test tangent fluctuations from T4392–T4393 and state whether they can provide a carrier. No branch is adopted; author state remains NONE. Do not label either carrier native unless every field-space condition is met.

**T4395. ★ S11-ALG on the actual tangent / normal carrier.** Construct the g''-equivariant projector separating the doublet pair from triplet sectors on the candidate carrier. If pulling back the Session 77 A0 projector P_D through q(e,·), prove that q is an equivariant isomorphism on the quotient, that its image is invariant, and that the correct **dual** projector P_D* acts on A0*; do not identify A0 and A0* without a native invariant pairing. Alternatively derive the projector directly. Prove uniqueness up to the stated commutant. Complete inventory: normal triplet, doublet, conjugates, tangent gauge-orbit directions, A0 companions and unresolved multiplets. Use “gauge-orbit / candidate Goldstone direction”, not “physically eaten”, absent gauge dynamics. Evaluate rewired P7.STRUCT78.S11.

**T4396. ★ Statistics separation and X20 (P7.L1.bosonic_carrier73).** Decide whether bosonic W-valued selector and fermionic W-valued matter are distinct native fields (distinct field/cochain carriers, measures and transformation laws) or the same module reused without a native statistics distinction. Cochain degree alone is not enough. State the exact X20 status and whether it is an independent premise for S1/S7 under X22-BG. Never state X25→X20 as an identity: X25 and X20 are different extensions.

**T4397. Tangent directions and coset geometry.** Identify tangent directions with the tangent to K/H at the background where justified; compare with the T4371 solder form. Call them gauge-orbit directions / candidate Goldstone directions. Do not claim physical eating.

**T4398. Normal bundle along the global line.** Determine how N_e varies as the point moves on P(ell), including transition functions, equivariant structure, weights and possible twisting. State the dependency on representative phases and E22/frame data.

**T4399. A0 composites revisited under X22-BG.** Classify q(x,x), q(x_v,x_w), and composites involving transverse W fluctuations as maps into A0 or A0* with correct dual action. Determine whether they have doublet support, remain triplet-only, or require an independent field. Reconcile with T4221–T4224.

**T4400. Yukawa intertwiner on the candidate normal carrier.** Classify algebraically native trilinear intertwiners W⊗W⊗N_e and W⊗W⊗A0/A0*; relate to Session 76 CG blocks. Distinguish an invariant tensor from a native interaction term; no action is introduced.

**T4401. Exotic inventory under X22-BG.** Give complete multiplet list with algebraic fates: projected, vector-like, gauge-orbit/candidate Goldstone direction, identified companion multiplet or unresolved. Keep S11-DYN fates (massive, eaten physically, protected) out of scope.

**T4402. Algebraic baryon-number structure.** Classify trilinear invariant tensors / operators involving the normal triplet and list their symmetry quantum numbers for later S11-DYN work. No rates, coefficients, mass terms or proton-stability claims.

**T4403. B−L on tangent and normal representations.** Compute charges from the native generators; compare with T4273 and distinguish gauged, global and merely representation-theoretic generator. No physical breaking claim.

**T4404. Independent Python cross-check of Block D.** Independently verify tangent / quotient-normal decomposition, exact weights, dual map q, projector pullback, field-space branches and complete representation inventory.

**T4405. P8 / P9 rows for S7 / S11-ALG.** Use own bosonic carrier data; no automatic P7 inheritance.

**T4406. Typed-graph update for S7 / S11-ALG.** Add NM, tangent/normal, X22-BG branch, X20, X25 bypass/residual and rewired S11 nodes. Preserve historical nodes.

**T4407. Falsification watch for S7 / S11-ALG.** No doublet in normal space; tangent branch unexpectedly contains / fails to contain a doublet; wrong hypercharge; q-kernel mismatch; dual projector failure; non-native statistics; non-unique or non-equivariant projector.

**T4408. Statistics audit for S7 / S11-ALG.** Audit all selector, normal, A0 and fermion carriers; no boson–fermion bilinear is used as a bosonic field.

**T4409. Comparator isolation for S7 / S11-ALG.** Compute all decompositions and projectors natively; comparator only at gate.

**T4410. Decision-packet entry for AD-14.** Exact consequences of X22-CFG and X22-BG for S1, S7, S9 symbolic baseline, S11-ALG, X20 and X25. No adoption.

**T4411. STRUCT S7 and S11-ALG per path.** Report author state and both AD-14 branches; S11-DYN separately unpassed.

**T4412. Literature labels for S7 / S11-ALG.** Spin(10) 16_H / pure-spinor Higgs descriptions; doublet–triplet representation splitting. Exact dictionary only; do not import dynamics or claim the representation is native.

**T4413. Timing record for every ★ task.**

**T4414. Write the S7 / S11-ALG theorem chain.** Document selector field-space → tangent/normal quotient → representation content → bosonic carrier test → projector → complete algebraic inventory → AD-14 branch verdict.

**T4415. Block D summary.** ★ verdicts first; distinguish X25 bypass, X20 statistics separation, and any remaining carrier premise.

---

## 6. BLOCK E — TASKS T4416–T4435 — GATED FERMIONIC MAP: KÄHLER–DIRAC ↔ W

★ Tasks T4416–T4419 must reach a non-OPEN verdict before non-★ tasks of this block. PR-KD-1 fixes candidate maps and competing outcomes before computation.

**T4416. ★ Candidate MAPs.** PR-KD-1. Classify linear identifications of the complexified four-dimensional Kähler–Dirac module \(\Lambda(T^*M)\otimes\mathbb C\) (complex dimension 16 when dim M=4) with W (complex dimension 16). Candidates: (a) Witt/Fock: W as a chiral Spin(10) module built from \(\Lambda^{even}(\mathbb C^5)\), with a specified splitting \(\mathbb C^5=\mathbb C^4\oplus\mathbb C\); derive the actual linear and equivariant map to \(\Lambda(\mathbb C^4)\), not merely dimension equality; (b) via the 4|6 splitting sigma; (c) additional native maps. For each candidate state internal data, Clifford action, grading, reality and equivariance required.

**T4417. ★ Lorentz compatibility.** For each candidate MAP, determine whether spacetime Spin(4) acts through an internal subalgebra of k (graviGUT-type mixing), commutes with g'', or neither. Compute the joint representation and commutants. Test whether taste symmetry is identified with an internal symmetry. An identification of the spacetime Lorentz factor with the internal weak so(4) ideal is a falsifier and must be reported prominently. A map of vector spaces is not sufficient; require an equivariant module map preserving the stated actions.

**T4418. ★ Chirality and real structure on mapped content.** For each surviving MAP, prove whether the g'' content of W is realised as a chiral fermionic carrier. Give the native real / charge-conjugation structure, grading, chirality operator and compatibility with the Kähler–Dirac operator. Reconcile with Kähler–Dirac taste-index 0 (T4269); do not equate a chiral abstract representation with a native chiral fermion field.

**T4419. ★ Fermionic MAP verdict.** `NATIVE`, `CONDITIONAL_ON[...]` or `NO_GO_SCOPED` per candidate. Update T4266/T4269 dependencies and the D1-1F premise set. Require map, equivariance, Lorentz compatibility, Clifford structure, grading and reality.

**T4420. Oriented-fold chirality on P1.** Using the corrected T4352 branching lemma, test whether CDT time orientation or foliation supplies epsilon algebraically and through a proved MAP.CDT_dynamics→P7. Otherwise X27.FOLD remains a candidate extension / correspondence. Relate to κ/time reversal only as a frozen historical algebraic statement; no dynamics.

**T4421. Spin–taste structure under the foliation.** Decompose \(\Lambda(\mathbb R^4)\) under the spatial SO(3) of a foliation (candidate 4·1 + 4·3) and under the twisted spin+taste diagonal. Prove dimensions, multiplicities and commuting actions; input to Block F, not a family count by itself.

**T4422. Statistics audit for the fermionic MAP.** Prove that the fermionic carrier is distinct from the bosonic selector (T4396) or state the exact X20 dependency.

**T4423. Yukawa structure with the mapped carrier.** Classify invariant fermion–fermion–boson intertwiners with the native bosonic carrier from Block D. Distinguish allowed representation tensors from an actual native interaction; no action.

**T4424. Independent Python cross-check of Block E.** Independently verify MAP candidates, equivariance, Lorentz commutant, Clifford/grading/reality constraints and chirality.

**T4425. P1 MAP content for the fermionic carrier.** Record only P1 data actually used and the explicit MAP.CDT_dynamics→P7 dependency.

**T4426. P8 / P9 rows for the fermionic MAP.** Determine own-path carrier and candidate map; no cross-path borrowing.

**T4427. Typed-graph update for the fermionic MAP.** Add candidate, equivalence, Lorentz, chirality, X20 and MAP dependency nodes.

**T4428. Falsification watch for the fermionic MAP.** Dimension-only map; non-equivariant action; Lorentz/weak identification; incompatible real structure; taste/chirality mismatch; no distinct fermionic carrier.

**T4429. Comparator isolation for the fermionic MAP.** No representation choice may use the comparator.

**T4430. Decision-packet entry for the fermionic MAP.** Exact native/conditional/no-go status and D1-1F dependency.

**T4431. Literature labels for the fermionic MAP.** Kähler–Dirac / staggered tastes; Witt / Fock spinors; graviGUT / graviweak proposals (Nesti–Percacci, Lisi). Labels only; compare exact representations.

**T4432. STRUCT S3–S5 realisation dependency per path.** Distinguish abstract representation and anomaly theorem from native fermionic carrier, chirality and MAP.

**T4433. Timing record for every ★ task.**

**T4434. Write the fermionic-MAP theorem chain.** Candidate module → equivariant map → Lorentz compatibility → Clifford / reality / chirality → statistics → verdict.

**T4435. Block E summary.** ★ verdicts first; state whether a native chiral one-family fermion realisation exists.

---

## 7. BLOCK F — TASKS T4436–T4455 — GATED EXTERNAL FAMILY ROUTES (S6)

★ Tasks T4436–T4439 must reach a non-OPEN verdict before non-★ tasks of this block. PR-FAM-78 fixes each route's multiplicity space / operator before computation and bans numerology. A family route counts only if it gives a multiplicity space commuting with g'' and continuum spacetime rotations, carrying equivalent chiral fermionic copies and satisfying anomaly / vector-like checks. Report every value, not only 3.

**T4436. ★ Spin–taste foliation route.** From T4421, determine whether a native subspace of the Kähler–Dirac module under the foliation gives a multiplicity space commuting with g'' and the (twisted) rotation group. Give exact multiplicities, chiralities, real structures and fermionic carrier status. Taste multiplicity alone is not a family count.

**T4437. ★ Crystallographic-direction route (Synthesis §21.2.2).** Preregister which native repository object carries inequivalent high-symmetry directions (e.g. a point-group representation of a CDT spatial complex). If no such native object exists, return `BLOCKED_WITH_EXACT_REASON` naming it. If present, compute the point-group action and test whether its multiplicity space commutes with g'' and continuum spacetime rotations; distinguish discrete lattice directions from Lorentz scalars. No Koide or mass content.

**T4438. ★ Three-lines / SpatialDimensionBridge route.** Under the SpatialDimensionBridge contract, test whether a native map takes spatial directions to copies of W commuting with g''. Reconcile with line constancy (T4336): the internal line is global per distinct-label component, not automatically three independent family copies. Prove any independent multiplicity, chirality and spacetime-rotation commutation.

**T4439. ★ Family verdict X16.P7.** Per route: `NATIVE`, `CONDITIONAL_ON[...]` or `NO_GO_SCOPED`, with chirality, anomaly, commuting actions and vector-like checks. Produce final S72–S78 family ledger. No route is promoted by a raw count of 3.

**T4440. Group-level stabiliser component group (T4250 carried).** Compute π0 of Stab_K(p) natively if feasible; otherwise give an exact blocker. Distinguish Lie algebra, connected group, global quotient and central kernel.

**T4441. Same-line multiplicity on the reduced space.** Compute cohomology of line bundles over P(ell) relevant to normal / tangent bundles. Report all cohomology groups and equivariant representations; no family claim unless the independent multiplicity criteria are met.

**T4442. Family integrality and anomalies per route.** Check integral representation multiplicity, chirality, gauge and mixed anomalies for each surviving route.

**T4443. Family symmetry and Yukawa space per surviving route.** Compute commuting family symmetry and invariant Yukawa tensor space; do not infer Yukawa matrices or masses.

**T4444. Independent Python cross-check of Block F.** Independently verify multiplicity spaces, commutants, spacetime-rotation action, chirality, anomaly and vector-like status.

**T4445. X16.P8 / X16.P9 rows.** Evaluate family routes on path-own data.

**T4446. Typed-graph update for families.** Add route nodes, exact multiplicity spaces, commutant and chirality dependencies.

**T4447. Falsification watch for families.** Report any route yielding wrong chirality, noncommuting multiplicity, vector-like pairs, anomaly, overlap or multiplicity not equal to a claimed count.

**T4448. Statistics audit for families.** Family multiplicities act on fermionic carriers, not bosonic selector labels.

**T4449. Comparator isolation for families.** No target family count is used in route selection.

**T4450. Literature labels for families.** Staggered tastes and rotation twisting; family-from-geometry proposals. Labels only; exact differences stated.

**T4451. STRUCT S6 per path.** Report author state, conditional routes, no-go scope and whether S6 is native / conditional / no-go.

**T4452. Decision-packet entry for X16.** What remains and whether any non-target-shaped family premise exists. Do not adopt a three-copy premise.

**T4453. Timing record for every ★ task.**

**T4454. Write the S6 ledger.** Section in the reduction document: every family route since Session 72 with verdict, evidence, multiplicity and exact reason for closure.

**T4455. Block F summary.** ★ verdicts first; explicitly state whether S6 remains unresolved and what family multiplicity, if any, was actually derived.

---

## 8. BLOCK G — TASKS T4456–T4475 — INTEGRATION: ONE-FAMILY THEOREM CHAIN, D1 / D1-1F, P8/P9, P1 MAP, STRATEGY CLOSE-OUT

**T4456. P7 end-to-end structural typed flow.** Run S1–S11-ALG on [3,3] and [4,3] in the author state and each AD-14 / AD-15 / AD-17 branch. Every conditional node lists exact premises. Keep structure group and restricted holonomy separate. Use the native bosonic selector / fermionic matter only where proved; otherwise preserve X20 and MAP dependencies.

**T4457. Refinement robustness of integrated flow.** Test one barycentric subdivision, including equal-label edges, distinct-label components, representative phases, path transport, carrier bundles and typed-graph propagation.

**T4458. P7 minimum premise set.** Compute the minimal non-native premise set per branch; classify each as author definition, representative convention, candidate extension, correspondence-only, conditional MAP or target-shaped. Compare with T4288. Distinguish a minimal set for the abstract one-family representation from one for a native fermionic realisation.

**T4459. D1 assessment.** Honest verdict: is D1 reached in any branch without target-shaped premises? Include all S1–S11-ALG, including S6; do not infer a positive D1 from D1-1F.

**T4460. D1-1F assessment.** Under AD-16, decide whether P7 reaches the one-family structural conditional report classification. State covered gates, exact premise set and S6 status beside it. Include native / conditional status of bosonic carrier, fermionic MAP, connection and Yukawa intertwiner. Never call D1-1F a gate promotion.

**T4461. Structural SM theorem statement (one family).** State one precise conditional theorem: from the listed premises and repository objects, P7 yields (as supported): g'' and its global quotient; one chiral anomaly-free **abstract representation** with primitive hypercharge; native fermionic realisation only if the fermionic MAP is proved or listed as a premise; selector tangent/normal bosonic carrier and S11-ALG separation only under the successful AD-14 carrier branch; S10 principal structure group, connection and restricted holonomy as separately established; allowed Yukawa intertwiners and their carrier dependencies. Every clause references its proof and certificate. Explicitly separate `abstract one-family content`, `fermionic realisation`, `bosonic carrier`, `gauge connection`, and `interaction`. If any is conditional, it must appear in the theorem's premise list.

**T4462. What the theorem does not say.** Explicitly list: three families; resolved S6; S11-DYN mass ordering/protection; physical eating of Goldstones; S9 orientation / vacuum selection beyond symbolic structure; action dynamics; numerical masses / mixings; all physical N-gates. State `SM NOT_DERIVED`.

**T4463. P7 exotics, algebraic fates.** Consolidate complete inventory and algebraic fates from Block D; separate unresolved exotics and later dynamics.

**T4464. P8 row.** Spine items definable on P8; identify which shared blocks may be used through explicit MAPs.

**T4465. P8 STRUCT row.** Evaluate all S gates based on P8's own native inputs; do not copy P7 outcomes.

**T4466. P9 row.** Test frame + unit ↔ line datum (T4339(ii)) on P9's own objects; distinguish definability and source / selection.

**T4467. P9 STRUCT row.** Evaluate gates using P9's own data; preserve mixed/frozen status where appropriate.

**T4468. P1 MAP content.** Record only P1 content used by fermionic MAP and chirality lemma, with exact `MAP.CDT_dynamics→P7` dependencies.

**T4469. Cross-path table.** Every difference traced to path-specific cone, interpolation, bosonic carrier, fermionic carrier or link data. No path inheritance by label only.

**T4470. Typed-graph update for integration.** Add one-family theorem, D1, D1-1F, AD branches, structure-group/holonomy distinction, X20 and family blockers.

**T4471. Independent re-propagation of integrated STRUCT table.** Recompute from graph JSON independently; no CORRESPONDENCE edge may feed STRUCT. Java and Python outputs must match exactly.

**T4472. Strategy close-out S74–S78.** One document: D1 / D2 / D3 and D1-1F targets; what each session proved; premise-set history; path/gate status changes; remaining open items ranked by structural impact. Keep N-gates out of the structural progress metric.

**T4473. Next-phase register.** Recommend structural work after Session 78 (no dynamics unless author lifts AD-13), with exact first tasks and dependency order. Identify which S78 questions truly close strategy and which remain open.

**T4474. Comparator isolation for integration.**

**T4475. Block G summary.** State D1 and D1-1F separately, the exact one-family theorem scope, and the single highest-impact remaining premise.

---

## 9. BLOCK H — TASKS T4476–T4490 — STRUCT AND DEFERRED N-GATES, RECORDS, VERIFICATION, DELIVERY

**T4476. Evaluate STRUCT for all nine paths.** S1–S10 as defined; S11 = S11-ALG with rewired dependencies; S11-DYN separately unpassed. Report author state, all-extensions counterfactual, AD-14 / AD-15 / AD-17 branches, structure group / holonomy distinctions and X17 residual separately. N-gates remain deferred and unchanged.

**T4477. Minimum STRUCT repair sets.** Per path; P7 set must name every target-shaped premise. Separate repair set for D1 and conditional D1-1F.

**T4478. Regenerate typed graph and path statuses.** From Java: `docs/audit/TASK4321_PLUS_TYPED_GRAPH.json` + schema + Markdown; nine PATH_STATUS.md files; proof dependencies. Python re-propagation must match exactly; `CORRESPONDENCE` edges must not feed STRUCT.

**T4479. Finalise register v13 and Decision Packet v11.** Adoption states change only by author decision. Record AD-14 through AD-17 binding branches; candidate extensions remain NONE.

**T4480. Write the main structural report.** `docs/audit/TASK4321_PLUS_STRUCTURAL_SM_REPORT.md`, led by selection reduction, then S10, S7/S11-ALG, fermionic MAP, families, one-family theorem and D1/D1-1F.

**T4481. Write mathematical and evidence artifacts.** `TASK4321_PLUS_MATHEMATICAL_RESULTS.md`, `GAP_REGISTER.md`, `SCENARIO_MATRIX.json`, `PREREGISTRATION_LEDGER.json`, `EVIDENCE_BUNDLE.json`, `PROOF_DEPENDENCIES.json`, `SELECTION_REDUCTION.md`, `STABILISER_CONVENTIONS.md`, `CORRESPONDENCE_DICTIONARY.md`, `STRATEGY_CLOSEOUT_S74_S78.md`, source hashes and provenance manifest.

**T4482. Write task, blocker and falsification records.** `TASK4321_PLUS_TASK_RECORDS.json` (T4321–T4490 once; titles verbatim = bold first sentence of each task), blocker register and falsifications. Each task records path, STRUCT components, verdict/sub-label, exact scope, prereg hash, evidence, dependencies and limitations.

**T4483. One final clean offline compile.** Record exact command, environment, exit code and elapsed time.

**T4484. One final focused Maven invocation.** Session78 + Session77–71 critical tests + catalogue. No source edits between compile and run. Record actual tests and timing; if >12 minutes, report actual result and do not suppress failures.

**T4485. One final verifier invocation.** `tools/session78/verify_session78.py` against final tree and `session78.bundle`; missing input is FAIL.

**T4486. Registration, catalogue and coverage checks.** Write VERIFICATION_SUMMARY.json and SOURCE_MANIFEST.json. `CI_NOT_RUN` — Co-Scientist cannot launch CI.

**T4487. Update project documentation in place.** Master checkpoint, README, SM progress/status and catalogue; historical errata rather than rewrites.

**T4488. Write Session 78 report and handoff.** `SESSION78_REPORT_T4321_PLUS.md` and `SESSION78_HANDOFF.md`: ★ verdicts first, then reduction, S10, S7/S11-ALG, fermionic MAP, families, one-family theorem, D1/D1-1F and close-out.

**T4489. Final commits, diff and delivery.** `git diff --check`; prereg and result commits; `git status --porcelain` empty; `session78.bundle` from the correct common ancestor through HEAD with Session 74–77 refs reachable; one full `git archive` ZIP and upload manifest; exact import, push and post-upload check commands. No overlay ZIP.

**T4490. Confirm archive hygiene and next pointer.** `pax_global_header` absent from tree, index, worktree, bundle and ZIP. Next pointer T4491 with exact next task and strongest remaining premise.

---

## 10. IMPLEMENTATION RULES FOR ALL 170 TASKS

### 10.1 Deliver actual mathematics

For every task, aim for one of:

- a proof;
- an exact certificate;
- an independent verification;
- a counterexample;
- a proven underdetermination (only after the path's own structure has been applied);
- a scoped no-go;
- a precise conditional statement;
- an exact blocker with missing input and next dependency.

Extend every finite test one size beyond the last positive case where computationally feasible. If not feasible, state exact complexity / budget reason. A finite enumeration does not prove a universal theorem unless a completeness argument is supplied.

### 10.2 Structural discipline

- Every record carries correct path tags and STRUCT components.
- SHARED results enter paths only via MAP nodes.
- Comparator is read only by the gate comparator method.
- Every selection / equivalence / route verdict cites preregistration hash from strict-ancestor Commit 1.
- Signs and algebraic relations may be native; fitted magnitudes never enter STRUCT.
- Structural mode: no action coefficient, sign, minimiser, regulator, induced action, Hessian, mass ordering or protection is evaluated. Definability, equivalence, native source, orbit-type selection and definition/adoption are kept separate (§0.10); equivalence moves a gap and never closes it.
- A1 proof uses the full vector-valued quadratic system and all-face polarisation (§0.11).
- `colinear` (q-polarised / pure-pencil relation) and Jordan collinearity are separate labels; state the relation used in every theorem.
- Line constancy is per connected component of the distinct-label graph; equal-label edges and isolated vertices require separate treatment.
- Statistics: selector / Higgs field lives on a bosonic carrier; matter on a fermionic carrier. Any mixed-carrier misuse is at most `CONDITIONAL_ON[X20]` and does not feed STRUCT.
- S11-ALG is the AD-11 structural gate target with rewired dependencies (§0.8); S11-DYN / scenario A is deferred and not evaluated here.
- X22-CFG, X22-BG, X25 and X20 are distinct; X22-BG may bypass X25 only if the W-valued bosonic normal carrier is fully proved, and never automatically resolves X20.
- `CORRESPONDENCE` edges never feed STRUCT; X-MAXISO, X27.FOLD and X22-BG stay NONE unless author adopts them.
- Stabiliser claims state convention (projective / linear; so(10) / k) as in STABILISER_CONVENTIONS.md.
- Native transporter torsors do not imply native paths, sections or connections. Whitney-path transport is native only under all conditions of §0.13; projective endpoints alone do not fix vector interpolation.
- Structure group, local gauge group, connection algebra and restricted holonomy are reported separately. Abelian restricted holonomy does not prove an Abelian structure group.
- The m-valued solder form is not part of the h-valued principal connection.
- Native Lie-algebra stabiliser dimensions do not alone determine global group, global quotient or physical Goldstone eating.
- The tangent/normal quotient is canonical; an orthogonal normal subspace requires a chosen metric. Any A0/A0* identification requires an invariant pairing.
- An abstract representation / projector / invariant tensor does not alone establish a native field or native interaction.
- Family counts require an independent chiral fermionic multiplicity commuting with g'' and spacetime rotations; raw grid cardinality, three Peirce copies or a numerical value 3 do not count.
- Hypercharge normalisation must derive from the global group weight lattice / primitive character; no multiplicity-six or comparator normalisation.
- One-family abstract representation, native fermionic realisation, bosonic carrier, gauge connection and interaction are separate theorem clauses with separate dependencies.

### 10.3 Mandatory directions

Each direction must yield implementation, exact result, counterexample or explicit blocker:

- **Block A:** provenance on the actual live HEAD and cd82dee bundle; tree reconciliation; hygiene; preregistration; AD-14..AD-17; register v13; stabiliser conventions; terminology; S11 rewiring.
- **Block B ★:** line constancy by distinct-label component; equal-label degeneracies; global line + point field; left-right reading; octonionic-unit and SU(2)_R equivalences with E22 dependency; g'' u(1) bookkeeping; orbit invariance; X-MAXISO; X27.FOLD; correspondence dictionary; premise status.
- **Block C ★:** trace-form complement; projective/affine Whitney path; representative and phase covariance; horizontal transport; torsor; restricted holonomy; structure group versus holonomy; AD-8 verdict / exact A3–S10 result; connection versus solder form.
- **Block D ★:** native selector field space; tangent / normal quotient; dual q map; normal and tangent representation content; doublet; carrier verdict for both AD-14 branches; X20; S11-ALG with complete inventory.
- **Block E ★:** Kähler–Dirac ↔ W candidate MAPs; equivariance; Lorentz compatibility; Clifford / grading / real structure; chirality; oriented-normal lemma with Spin(11)→Spin(10) distinguished from Spin(10)→Spin(9).
- **Block F ★:** spin–taste, crystallographic and three-lines family routes (preregistered; numerology banned); X16 verdict; family ledger.
- **Block G:** end-to-end flow; minimum premise set; D1 and D1-1F; one-family theorem with abstract/native distinctions; P8/P9; P1 MAP; strategy close-out; next-phase register.
- **Block H:** STRUCT / deferred N-gate accounting, records, one compile, one focused Maven run, one independent Python check, one verifier run, bundle/ZIP delivery.

### 10.4 Verification

`Session78CriticalDerivationTest` exercises every new executable mathematical operation through registered typed flows and finishes within the Session78-only target of 3 minutes as part of the single focused Maven invocation.

`tools/session78/check_independent78.py` is independent of Java outputs. It checks, from separately implemented mathematics:

- line-constancy theorem and exact enumeration, including degenerate edges and connected components;
- Stab(ell) decomposition and left-right action;
- octonionic-unit and J4/J6 equivalences, including E22 dependency;
- stabiliser convention table and g'' u(1) bookkeeping;
- X-MAXISO and X27.FOLD implications;
- trace-form complement, Whitney paths, representative/phase covariance, transport, holonomy and Ambrose–Singer algebra;
- tangent / quotient-normal decomposition, q map into A0*, doublet content, dual projector and inventory;
- Kähler–Dirac ↔ W candidates, Lorentz equivariance and corrected oriented-normal branching;
- family multiplicity spaces, commutants, chirality and anomalies;
- STRUCT recomputation from graph JSON, including rewired S11 and CORRESPONDENCE isolation.

Use exact rational / symbolic arithmetic for exact assertions. Python must not parse Java output as its mathematical input. If a finite or numerical cross-check is used, state its domain and tolerance and do not call it a universal exact proof.

`tools/session78/verify_session78.py` checks:

- ancestry, full hashes, bundle refs, actual tree reconciliation, no pax, upload manifest and full-ZIP fallback (no overlay);
- prereg hashes and immutability;
- every report-named file and task-title fidelity (170 tasks exactly once);
- enum / path / statistics tags and adoption immutability;
- operations, typed flows, evidence references and comparator isolation;
- correspondence isolation;
- graph re-propagation;
- historical S11 preservation and rewired S11-ALG;
- mutation tests and exact certificates;
- structural-mode compliance;
- stabiliser-convention table;
- no target-shaped hypercharge normalisation or family numerology;
- projective path / phase assumptions and structure-group vs holonomy distinction;
- X25/X20/X22-BG separation and A0/A0* duality.

A missing input is FAIL, never crash or automatic pass. Fix source or record an exact blocker; never weaken verifier expectation to hide a failure.

### 10.5 Task records

Every task T4321–T4490 appears exactly once. Each record contains:

- ID and verbatim task title;
- correct path and STRUCT components;
- closed-enum label, sub-label, scope and exact `CONDITIONAL_ON[...]` dependencies;
- preregistration hash and ancestor Commit 1 for every selected principle;
- exact mathematical statement and domain;
- source operation, typed flow and focused test for executable results;
- independent Python check / certificate;
- graph nodes and MAP dependencies;
- provenance of every relation and representation (Session 78 must not newly evaluate dynamics);
- carrier / statistics type where relevant;
- distinction between abstract representation, field-space and native realisation;
- limitation, resource use and next dependency.

A ★ task not attempted is a session defect. A third-or-later deferral must be closed with an exact blocker / scoped no-go and concrete reason; it may not be hidden as OPEN.

### 10.6 Final deliverables

Commit at least:

- `SESSION78_REPORT_T4321_PLUS.md` and `SESSION78_HANDOFF.md`;
- `TASK4321_PLUS_TASK_RECORDS.json`, `TASK4321_PLUS_BLOCKER_REGISTER.json`, `TASK4321_PLUS_FALSIFICATIONS.json`;
- `docs/audit/TASK4321_PLUS_STRUCTURAL_SM_REPORT.md` (main report) and `docs/audit/TASK4321_PLUS_SELECTION_REDUCTION.md` (theorem chain);
- `docs/audit/TASK4321_PLUS_STABILISER_CONVENTIONS.md`, `CORRESPONDENCE_DICTIONARY.md`, `STRATEGY_CLOSEOUT_S74_S78.md`;
- evidence bundle, baseline, typed graph JSON/schema/Markdown, extension register, author decision packet, mathematical results, gap register, scenario matrix, preregistration ledger, proof dependencies, verification summary and source manifest;
- `docs/audit/AUTHOR_DECISIONS_S78.json`, `docs/audit/STRUCTURAL_MODE_S78.md`, `docs/audit/UPLOAD_CHECKLIST.md` and upload manifest;
- nine PATH_STATUS.md files;
- `docs/prompts/SESSION78_PROMPT_T4321-T4490.md` verbatim;
- Session78 sources, *-78 operations, `Session78CriticalDerivationTest.java` and `tools/session78/*`;
- master checkpoint, README, SM progress/status and catalogue, edited in place with historical errata.

Deliver `session78.bundle` (primary) plus one full `git archive` ZIP and upload manifest. `git status --porcelain` must be empty before bundling; `pax_global_header` must be absent.

### 10.7 Completion criteria

Session 78 succeeds structurally to the extent the mathematics allows if it delivers:

1. The line-constancy theorem (or exact counterexample), including degenerate edges, and reduction to line-components plus point fields; left-right reading; octonionic-unit and J4/J6 equivalences; explicit g'' u(1) bookkeeping under one stabiliser convention.
2. Exact verdicts for ORBIT_INVARIANT S1 under {A1,A3}, X-MAXISO ⇒ A3, and each X27.FOLD candidate; correspondence dictionary isolated from STRUCT.
3. Whitney-path transport result: projective/affine path and phase treatment, complement, connection, transport, structure group, restricted holonomy and AD-8 verdict (or exact residual).
4. Selector tangent/normal representations under both AD-14 branches; native bosonic carrier verdict; S11-ALG on a native carrier or exact residual; complete triplet/exotic inventory; X20 and X25 kept distinct.
5. Fermionic MAP verdict with Lorentz compatibility, Clifford/grading/reality and chirality.
6. External family routes with exact multiplicity spaces, X16 verdict and complete family ledger.
7. One-family theorem statement with abstract representation / native fermionic realisation / bosonic carrier / connection / interactions separated; minimum premise set; honest D1 and D1-1F verdict per branch; S74–S78 close-out and next-phase register.
8. Structural-mode compliance and CORRESPONDENCE isolation.
9. Verifiable delivery: bundle ancestry, full ZIP, manifest, every report-named file present, 170 task records exactly once, no pax.

`STRUCTURAL_SM_DERIVED(Pk)` may be claimed only when S1–S10 and operative S11-ALG are all NATIVE or ORBIT_INVARIANT for that path, every selection is preregistered in a strict ancestor, statistics are separated, native bosonic and fermionic carriers / MAPs exist, and no unexplained exotics remain. An equivalence, correspondence, candidate extension or author definition is not a native derivation; it is recorded as such. D1-1F is never reported as D1 or as `STRUCTURAL_SM_DERIVED`. S11-DYN and physical validation remain separate later-stage requirements. The physical SM remains `NOT_DERIVED`; 54 N-gates are deferred validation, not a Session 78 progress score.

The report names the highest-impact structural premise per active path and the exact next task, T4491.
