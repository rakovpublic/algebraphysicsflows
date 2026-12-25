# Session 103 — intrinsic P7 symmetry and controlled theory revision

## Executive result and completion boundary

The current complete finite P7 path object does **not** give the Standard Model under any of the symmetry definitions actually calculated here. Its parallel unitary group is **U(1) × U(1) × U(5)**. The root-corner star derivations instead give **su(4)**. The fixed complete ambient configuration has **zero connected stabilizer**. These are different questions, not interchangeable answers.

A genuinely Q-free **parameterized quadratic/Clifford branch** is supported: the canonical rank-four sector has a one-dimensional invariant symmetric bilinear-form space. With an explicit nonzero form witness, its complex even Clifford algebra has two M2 blocks and two two-dimensional half-spin classes. Their projectors are in a newly constructed spinor space, not rank-two projectors inserted into the original P7 vector carrier. No weak/colour identification or source-native physical bridge follows.

Synthesis §21.2.1's final subgroup inclusion is impossible. The revised candidate retains only the valid finite chain and requires an independently defined continuum construction. The chirality mechanism becomes an explicit conditional boundary-domain theorem; the three-direction family inference is replaced by a spectral multiplicity obligation. These are separately versioned corrections, not a completed revised physical theory.

**Current continuation verification:** **56 tests, zero failures/errors/skips**; independent driver **PASS**, 4,791 check attempts. All former partial software records now have finite implementations or explicit negative resolutions. Seventeen physical/source-input boundaries remain; no physical SM closure is claimed.

## 1. Baseline, epochs and ownership

- Public refs refreshed once; selected public base: `b9f4d86fcc6bc9f3634bb9acb504103d9c27587c`.
- Original S101 `36f25545803054f5606b344cca172b41d6883ff2`, S101-v2 `a3c56d876d97cd6858869eede98dccc8f8bc13b5`, and locked S102 `1d0f3c4b738b326892a96597f17278a11a87027d` were not repurposed or merged wholesale.
- Owned branch: `session103`, worktree `.worktrees/session103` in the existing project. An interrupted initial checkout was recovered in that worktree alone with a sparse source checkout. No duplicate project was created.
- Public and final S102 production/test Java match. The public root omits five local S102 helper scripts/data files; none is needed for this new route and none was silently imported.
- Existing Java **17.0.21.1** and Maven **3.9.11** were recovered from `/tmp/ccdr-java-toolchain`; they were not on the initial shell PATH. No system package installation was needed.
- S102's 67-test and 9-profile receipts remain historical, not S103 evidence. No S102 reset/queue repair campaign was repeated.
- The companion author JSON is preserved as an input epoch. Current-message AD-230–237 explicitly supersede its older unanswered entries; exact missing original full questions are identified rather than invented. The S102 verbatim block and the distinct older v2 epoch remain separate.

## 2. Frozen mathematical objects

There are rank-five tautological fibres in the native ambient quadratic/Hermitian space, not a native product on each five-dimensional fibre. Actual represented loop algebras, path-image algebras, module commutants, Clifford algebras after adding quadratic data, and a physical gauge action are different objects.

The existing full atlas retains all **16 complexes, 17 local components and 81 occurrences**, including **15:0**. Identity-gluing equal fibres produces **28 vertices**, **67 raw edges**, **65 invertible polar edges** and **two singular absences**. Its nonsingular connected components have **26** and **2** vertices. The larger has **39** fundamental cycles; the smaller has none. No singular arrow is filled by identity and no triangle/flatness relations are imposed.

### 2.1 Root-evaluation theorem

For a chosen rooted spanning forest, let F_v be its actual transport from the root. Naturality on forest edges forces

`X_v = F_v X_root F_v^-1`.

For any remaining edge v→w, define H = F_w^-1 T_wv F_v. Its naturality equation becomes `[X_root,H]=0`. The fundamental cycles freely generate the graph's based loop group; hence imposing every exported cycle is necessary and sufficient for every path. Root evaluation and the displayed transport formula are inverse algebra maps.

The same argument with the transported positive Hermitian form identifies unitary natural automorphisms. Replacing the forest changes coordinates by actual endpoint transports and conjugates the root equations; it does not change their solution group. Production additionally checks the commutant covariance square on every defined edge, not just sampled walks.

### 2.2 Parallel group versus algebra derivations and units

The certified split root representations have types `(n,m)=(1,1),(4,1)` and `(1,5)`. Thus

- root loop-image algebra: **C ⊕ M4(C) ⊕ C**;
- root module commutant: **C ⊕ C ⊕ M5(C)**;
- parallel unitary group: **U(1) × U(1) × U(5)**;
- parallel Lie dimension: **27**, centre dimension **3**, derived algebra **su(5)**, root type **A4**;
- root algebra's compact star-derivations: **su(4)**, dimension **15**, root type **A3**;
- root unitary units: **U(1) × U(4) × U(1)**.

For a matrix algebra, the product derivation identity implies innerness. One explicit construction is `X=Σ_i D(E_i1)E_1i`, for which `[X,E_kl]=D(E_kl)` by differentiating matrix-unit products. Scalar ambiguity can be removed by trace zero. Star preservation makes X anti-Hermitian modulo a scalar. Direct-sum central idempotents are killed by derivations, so the root result follows blockwise. Brackets are matrix commutators; associativity proves closure and Jacobi. The compact forms are reductive (their matrix trace forms give the standard compact semisimple factors and scalar centres), not classified merely from dimensions. Their roots are the standard differences e_i−e_j in each actual matrix block.

Unitary units act faithfully on the complete tautological module because every block occurs. Their action by conjugation on the algebra has one scalar-circle kernel per block. Parallel module automorphisms are a different action. The algebra/module covariance equation is `[X_M,rho(a)]=rho(D_A a)`, not centralization unless D_A is zero; the new actual-action API and controls enforce this distinction.

The block circles have their usual integral character/cocharacter lattices after fixing the actual matrix-group periods. No physical hypercharge combination, determinant constraint or SM Z6 quotient is selected. Quotienting a centre cannot repair the wrong Lie algebra.

### 2.3 Compressed path-image algebra and canonical modules

With vertex corners, the forest transports give matrix units `E_vw(a)=F_v a F_w^-1`. Their product is `E_vw(a)E_st(b)=delta_ws E_vt(ab)`. Actual arrows reduce to these matrix units with a loop element; conversely forest paths and root loops generate every such matrix unit. Therefore a component with N vertices and root algebra A has image M_N(A), not just a coincident dimension count.

Here the finite image is

**B = M26(C) ⊕ M104(C) ⊕ M2(C)**,

of dimension **11,496**. Its three simple dimensions are **26,104,2**. The **140-dimensional** tautological module has multiplicities **1,1,5**; the regular module has multiplicities **26,104,2**. The last simple has rank **one at each of two vertices**, not an internal weak doublet.

This classifies the finite semisimple **image** modules, not all representations of the free path groupoid. The separate `FINITE_MODULE_TABLE_S103.md` gives analytic module, torus-weight, duality and kernel data, with the now-verified typed exports in `docs/audit/session103/continuation/certificates/intrinsic-completion.json` inside the source ZIP. No coproduct or Hopf quotient is inferred. Dual/tensor Lie-generator constructions in the new API are explicitly primitive constructions on supplied action tuples, not a tensor structure silently imposed on B-modules.

Root corners and B are Morita equivalent. Their derivation groups are not: Der(B)'s compact matrix factors would have dimension **11,493**, changing when charts are duplicated. Chart-copy refinement preserves the root representation/category and parallel group up to equivalence, not those presentation matrix sizes. Chart counts therefore do not select a physical gauge group or family count.

## 3. Holonomy, form provenance and the Q-free branch

All 39 actual cycle matrices are real and orthogonal in the displayed root coordinate Gram I5, fix its first line and have determinant +1. Thus generated holonomy is contained in **1 ⊕ SO(4)**; its identity-component Lie dimension is at most **6**, excluding an A2 subalgebra in that holonomy Lie algebra. **Equality with SO(4) is not proved.** Associative closure M4 is not group/Lie closure; no logarithm or H−I-span argument is used.

The rank-four central projector is derived from the actual loop-image algebra, not selected to fit a target. A symmetric nondegenerate witness on that summand descends by

`S_v = F_v^-T S_root F_v^-1`.

Every defined edge in the large component satisfies `T^T S_target T=S_source`. Absolute irreducibility and Schur's lemma give a one-dimensional invariant bilinear-form space; the independent gate also solves the symmetric-form equations directly.

**Provenance matters:** I5 is the Gram of the displayed native root basis for the existing positive Hermitian form. Its being the identity does not turn Hermitian h into a complex bilinear tensor. The native ambient bilinear q restricts to zero on an isotropic fibre. Real cycle coordinates furnish a bilinear/real-structure witness and an intrinsic invariant line, not a source-selected normalized bilinear tensor. Under basis change, bilinear forms transform by B^T S B; Hermitian forms by B† h B. Scalar automorphisms of the unadorned irreducible representation prevent selection of a nonzero normalized form from that representation alone.

### 3.1 Explicit Clifford/module result

For the checked coordinate form witness, production reuses the existing `RationalClifford` multiplication and constructs a faithful Q(i) matrix model of the complexified rank-four Clifford algebra. All **256 blade products** are checked against that existing multiplication. The full image is M4(C); the even image has two M2(C) blocks. The volume idempotents have ranks **2,2 in the spinor space**, not in the original vector carrier.

Six bivector action matrices obey the correct Clifford covariance equation and are anti-Hermitian. Their images on the two half-spin classes have dimensions **3,3**, the internal compact Spin4 half-spin actions. Spin4 here covers the isometry group of the equipped quadratic space; it is **not** identified with the actual generated holonomy closure or the parallel centralizer of the original diagram. These actions do not furnish colour. Reversing orientation exchanges the two classes; without a selected orientation the result is an unordered pair.

The construction does not consume an embedded rank-two Q. Indeed the original rank-four loop representation is irreducible while these two-dimensional modules occur in a **different, explicitly quadratic Clifford category**. This refutes a universal schema-level requirement that every conceivable two-dimensional module must be a rank-two vector subobject; it does not invalidate the old Q/A3 theorem or derive a physical weak action.

### 3.2 Lift boundary

After choosing a quadratic form and orientations, every free loop generator in SO4(C) admits two Spin4(C) lifts. Because the graph has no imposed 2-cells, there are no additional relator signs to solve; lift classes modulo central vertex gauge form H1(graph,Z2), with **39** binary parameters on the large component. This proves complex free-path existence only. **Initial delivery:** actual loop matrices were not yet computed. **Continuation:** all 39 lifts are now explicit exact algebraic matrices `U/t`, with coefficients of U in the existing K and displayed `t>0, t²=s=Σ coefficient²`. Production verifies `U reverse(U)=sI`, `U†=reverse(U)` and actual Clifford/vector covariance for every raw cycle. Thus inverse cancellation is exact; the transported forest frames give an honest lift of the complete free nonsingular graph. No minimal extension-degree claim is made. Source-preferred signs and physical spacetime Spin selection remain absent.

Spin4 acts honestly on its half-spin modules; its central −1 acts by −I. These modules therefore do not descend to honest SO4 modules without extra lift data. Each half-spin kills the opposite Spin4 factor; together the pair is faithful. No projective action is relabelled honest on the vector holonomy group.

## 4. Exact fixed ambient stabilizer

Inside the native compact so(10), write

`X=[[A,B],[conjugate(B),conjugate(A)]]`, with `A†=-A`, `B^T=-B`.

This gives **45 real parameters**. Production constructs every actual Hermitian fibre projector P_v and the real-linear equations `[X,P_v]=0`. The exact rank is **45**, nullity **0**, with **45 independent rational rows** and their addresses exported as a compact witness.

Extra fixed tensors cannot enlarge a stabilizer. This rules out the SM as the connected ambient stabilizer of **this entire fixed finite configuration**. It does not rule out a covariant group action on a family, a local gauge action with a transformed connection, or a separately derived physical object. No source-selected configuration family/action was recovered that identifies one of those alternatives with the physical gauge group.

## 5. Source audit and controlled revisions

Exact source paragraphs, document hashes, paragraph-XML hashes, classifications and proof obligations are in the source-claim ledger. Historical DOCX files are unchanged. The source explicitly contains fold, orbifold, gauge and family claims; they are not treated as nonexistent. It also explicitly concedes in Synthesis §21.5 that the finite algebra F is an input rather than derived by that chain.

### 5.1 S103-R1 — exact simplex-chain correction

Source: Synthesis v3.9 §21.2.1, direct-body paragraph **579**.

The finite inclusions **S5 > A5 > A4 > V4** are valid; exact enumeration gives orders **120,60,12,4**. V4 has no order-three element, so cannot contain Z3 or Z3×Z2, and cannot contain a continuous U(1). The displayed final inclusion is **false**.

Likewise, a fixed finite simplex permutation group is not a continuous SU3 or SU2. A continuum construction needs a resolution-dependent family of objects/groups/representations, compatible actions, a topology and a limiting theorem. None is supplied by asserting N4→infinity. The revised candidate stops the finite chain at V4 and leaves continuum gauge emergence as an unclosed independent obligation. It does not select a target-shaped subgroup as a replacement.

The phase prescription `Y=Im(S_Regge)/(2pi) mod1` separately does not give a physical hypercharge lattice. Compactness alone does not force a phase in R/Z to be rational; group characters have integer weights only after specifying the period and actual representation. No charge table or normalization is inferred from one path-integral phase.

### 5.2 S103-R2 — corrected conditional chirality mechanism

Sources: CCDR §§3.7.3/OP20, paragraphs **135–140,151**; Synthesis §21.9.3, paragraphs **658–662**.

Use explicit 4D chirality GammaStar and 5D generators `Gamma^mu=gamma^mu`, `Gamma^4=i GammaStar` for signature (+----). GammaStar is not a 5D chirality operator. The 5D complex Clifford algebra has two inequivalent irreducible algebra representations; the usual irreducible Dirac Spin action is a distinct statement.

For a flat, massless, trivial compatible bulk bundle on an interval, zero modes are constant in y. Imposing both endpoint projectors `(1-eta0 GammaStar)psi(0)=0` and `(1-etaPi GammaStar)psi(piR)=0` leaves one two-component Weyl class if the parities agree and no zero mode if they disagree. A periodic unprojected circle retains both chiralities. These are conditional kinematic spectrum statements, not the actual CCDR boundary problem or a complete anomaly-free gauge theory.

The same cooling/dimension-order data permit both spatial parity signs. Monotonic order alone cannot select eta or epsilon5. The source itself lists this as OP20. The revised candidate makes the boundary rule and spatial-sign selection explicit additional obligations, rather than deriving them by calling the fifth generator gamma5. Quaternionic weak identification and cosmic/weak sign transport still need actual maps.

### 5.3 S103-R3 — directions are not a family theorem

Source: Synthesis §21.2.2, paragraphs **582–583**.

The same hexagonal BZ admits `H(k)=f(k) I_r` with arbitrary orbital rank r. Its direction labels are unchanged while its spectral multiplicities vary. Three labelled directions therefore do not imply three copies of one physical chiral gauge representation. No actual CCDR band/Dirac operator was recovered that supplies those copies.

An additional exact check of the adjacent mass claim is available: `m I3` is invariant under every unitary C6v representation, but equal positive masses give Koide Q=**1/3**, not 2/3. Thus the asserted universal consequence from point-group symmetry alone is false; additional dynamical/mass constraints would be necessary.

The revised mechanism is an explicit spectral multiplicity obligation, not an inserted family count. No replacement numeric family prediction is made.

### 5.4 S103-R4 — separate parameterized quadratic category

Keep the original atlas and its obstructed Q/A3 branch. The extra Clifford branch has a defined new object: the canonical rank-four path representation **equipped with an explicit nonzero invariant bilinear form**, with orientation/lift data separately tracked. This extension is justified by its invariant-form mathematics, not by an intended doublet count. It is not yet a source-selected physical representation.

## 6. Physical fold-to-object functor and downstream boundaries

The source supplies a fold address, a proposed induced metric, occupancy selection and asserted algebraic/fermionic interpretations. Those data do not supply the complete native state/update/reset or a source-selected map into the actual P7 algebra/module/action object. S102's completed software is reused; its missing physical equations and H1 UNDERDETERMINED status are not repaired by changing a type schema.

The new Q-free consuming operation retains actual finite parent hashes and payloads and reports its first missing physical arrow:

**actual complete post-fold state → source-selected P7/quadratic algebra-module-action object**.

Independent missing obligations include a bilinear/Hermitian/signature map, matter representation and physical gauge covariance, physical overlap/fold squares, spatial orientation/Spin lift, and a real Lorentz/Dirac-domain problem. The continuation gives an explicit relative conjunction contract and an omission countervaluation for every input variable. It also proves **nonidentifiability of a unique globally minimal physical cut** from the finite facts when no physical closure predicate is supplied: extensions with `C=x0` and `C=x1` have the same finite facts but different minimal sets. This is not a positive physical minimality theorem and does not rule out a revised functor.

Positive Hermitian internal geometry cannot simply be identified with Lorentzian Hermitian signature by a complex-linear isometry (inertia is invariant). That scoped mismatch does not exclude a more elaborate physical functor. A spacetime Weyl curvature tensor is not a charged Weyl spinor representation. An entropy density or preserved constraint is not a multiplication/module action. No actual componentwise physical maps are manufactured to bridge these distinctions.

Consequently:

| Question | S103 result |
|---|---|
| Finite path symmetry and image modules | Exact finite construction |
| Q-free internal Clifford modules | Parameterized mathematical candidates |
| Actual physical gauge group/colour/weak selection | NOT_DERIVED |
| Physical fold-to-P7 functor | Missing source-defined physical parents/maps |
| Lorentz Spin(1,3) identification | NOT_DERIVED; internal Spin4/ambient compact Spin10 are different |
| Actual physical Weyl spectrum | NOT_DERIVED |
| Physical Dirac operator/domain | NOT_DERIVED |
| Physical index/family number | No applicable fully specified problem; no index value claimed |
| Physical perturbative/global anomalies | No actual physical chiral gauge spectrum to evaluate |
| New native physical arrows | **0**, historical denominator **10** unchanged |

## 7. New versus reused work and source-input boundaries

**Reused:** complete atlas/transport generation, exact multiquadratic arithmetic, Kato/Wedderburn certificates, existing RationalClifford products, S95 local tensor/Fock machinery and S102 reset/queue software. Their old receipts are not counted as new tests.

**New implementation:** actual-parent intrinsic symmetry and ambient-rank route; compressed block/module certificates; descended bilinear witness; concrete Clifford/spinor model and bivector covariance; explicitly supplied coefficient-aware action/Hom with dual/Lie-tensor helpers; distinct Q-free source-boundary consumer; concrete finite-group/conditional-orbifold audit; focused tests and one independent raw driver; exact source/revision ledgers.

**Continuation completion:** all-occurrence/simple-module descent, the full frozen S95 tensor and Fock/H_F audits, actual-action exterior/restriction/exhaustive branching, typed finite weights/duals/kernels, explicit exact algebraic Spin matrices, real-structure classification, actual Lie/root engine integration, native torus periods, chart-copy controls, and rehashed input/output guards are now implemented and covered by the final gate.

**Still not supplied by the physical theory:** a source-selected complete post-fold state and physical functor, physical gauge/matter action, normalized bilinear/real/orientation selection, Lorentz identification, and an analytic Dirac/domain/spectral family mechanism. These are source-input boundaries, not unimplemented finite functions. No theorem of universal module absence or physical SM closure is claimed.

The ledger resolves the former 26 partial entries as 25 finite implementation/negative-theorem resolutions plus one explicit missing source-physical action. Two resolutions are scoped nonidentifiability theorems, not positive physical constructions. Its current summary is 61 supported-scope completions, two scoped negative-theorem completions, and 17 source-input boundaries. Next pointer: **T8545**.

## 8. Initial-delivery verification — preserved historical epoch

Tested source commit: `7d7905b25a447477913b74fe285d080098a6d4ad`. Production Java tree: `45c5652b3de74cd007a42e9fa7591f934661ddac`; test Java tree: `cc1c64d24cd0a4fc86cd4a6ee65e1419b9677856`. Final documentation/evidence commits do not alter those tested source trees.

- Initial final gate: production/test compilation succeeded;12selected tests reported0failures/2errors because new typed input routes used short aliases rather than the existing owner-qualified IDs. The intrinsic class therefore stopped at setup,not at a mathematical theorem.
- One grouped repair corrected those route names, required execution-bound native parent provenance, and added fixture/omitted15 controls.
- Final affected Maven retry: 25tests/0failures/0errors/0skips; status PASS.
- Independent epoch1 completed its raw graph/algebra/bilinear/ambient/group checks,then failed because the Java route failure had produced no new output. The same consolidated driver was retried after the Maven dependency. Final status: PASS. Raw checks are exact Fraction/multiquadratic calculations; check-attempt counts are not independent theorems or profiles.
- No full suite,CI,historical replay or general mutation campaign was executed. Existing bootstrap/encoding/logging warnings remain.

At the initial delivery the ledger had 38 completions,26 partial records and16 source boundaries. That is historical: the continuation above supersedes the incomplete software classifications,without changing what was actually tested in that earlier epoch.

The source ZIP is a focused current `groupimp` source/test/POM snapshot plus S103 tools and compact evidence. It is not the entire repository history, a historical DOCX source archive or a build-output bundle. `git archive` supplies its committed identity.

## 9. Current continuation verification and implementation details

Tested continuation commit: `90d1390893f9cac848b2e8322ca8d423803d0c28`.

- Production Java tree: `ebbc7c14377f0081dcd595554f4f63328c1bc76e`.
- Test Java tree: `b5747dd6cfc471782ffe1967c44b03f7d98c639d`.
- First continuation gate:53 tests,zero failures/errors/skips; independent4711 attempts PASS.
- Static final review then identified a public output-constructor provenance weakness. One grouped refinement introduced a private native-owner output binding and rehashed-output mutation controls,plus actual periodic torus projectors and the quadratic Spin4 Lie certificate. The preceding gates passed; no failed receipt is fabricated.
- Final affected gate: **56 tests,zero failures/errors/skips**, independent **PASS**, 4,791 check attempts. Attempts are not independent profiles or theorem counts.
- No intermediate compilation/tests/checkers; no full suite,CI,historical replay or broad mutation campaign. Existing compiler/logging warnings remain.

### Exact finite continuation

All81 original occurrences and every local edge/identity overlap are addressed. Each finite simple has actual embeddings,left inverses,isotypic projectors and all arrow actions. The original15:0 and both polar absences remain intact. The actual root action branches with multiplicities1/1/5 using explicit Hom evaluation,and proposed incomplete/duplicate/nonsimple branchings are rejected.

The native root-unit,parallel,root-derivation and equipped quadratic Spin4 Lie algebras have explicit matrix bases,structure constants and existing-engine Jacobi/centre/derived/Killing certificates. Their respective dimensions are18,27,15,6. The paired algebra/module Lie dimension is42. The Spin4 certificate is about the chosen quadratic witness,not actual generated-holonomy closure. Large matrix-image derivations remain indexed matrix-unit formulas,avoiding dense tensors for the 11,493-dimensional image-derivation algebra.

All exterior grades of every defined edge are exported and independently recomputed. Production checks3250 creation/contraction covariance squares,390 grade inverse/Hermitian squares and130 H_F real-structure naturality squares. The10 frozen S95 tensor sorts have separate variance-aware verdicts. The32-dimensional exterior Fock object and S95's `H_F=even+dual-even` are distinct. Coordinate volume is not silently promoted to a source-selected determinant tensor.

Actual native Hermitian orthogonal projectors integrate the root/parallel maximal tori via `exp(iθP)=I+(exp(iθ)-1)P`. The weight/cocharacter periods are therefore tied to real actions,not merely a Lie-centre dimension. Full Fock weights are subset weights; dual weights have opposite signs; half-spin dual/kernel data remain internal,not physical Weyl charges. Strict chart-copy refinement preserves parallel dimension27 but changes image-derivation dimension11493→45981,excluding chart multiplicity as gauge data.

For the rank-four real-type irreducible object,all antilinear intertwiners are `c C0`; involutions require `|c|=1`,and quaternionic square−1 is impossible. A fixed real bilinear witness leaves±C0,with different real signatures. The source selects none of these coordinate representatives.

The source ZIP includes the full machine certificates under `docs/audit/session103/continuation/certificates/`. Original failed initial-delivery receipts and the first passing continuation epoch are preserved separately. No native physical arrow is newly closed; denominator10 remains unchanged.
