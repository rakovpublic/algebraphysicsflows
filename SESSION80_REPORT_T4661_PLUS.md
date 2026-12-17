# Session 80 report — T4661–T4830 (structural mode, structural SM stratification)

**Session 80 CURRENT (T4661–T4830) — input `f34352b9` + Session 79 tip `bb9e8c57`, structural mode, gate v15 (2026-12-17):** **SM NOT_DERIVED; D-AX and D1 NOT reached; D-AX-1F / D1-1F CONDITIONAL on A3; 0/54 N-gates.** D-STRAT scoped: pure strata and the 34 torus-stable star types complete, generic moduli exact for every rank (1-dim only at r = 6), special non-pure remainder OPEN. Σ_SM multiple (6 types, ranks 2, 4, 5, 7, 8, 10): uniqueness falsified; irreducible TARGET_SHAPED selector A3 (relabellings SP-2 + N-DIST, T-COLL). Family: sector-wise X-TENSOR({F_λ}), commutant ∏ End(F_λ); anomaly forces equal charged multiplicities, singlet free; MULT-F(m) consistent for every m; X16 ≡ MULT-F(3) only under the uniform aligned schema; S6 NO_GO[UNDERDETERMINED]. One sterile Majorana channel (rank 1, radical 15 per copy). P7 STRUCT80: author BLOCKED, all-extensions CONDITIONAL, NTS UNDERDETERMINED, NTS + A3 BLOCKED. +11 operations (4295).

**Verification:** compile clean offline, exit 0, 22.1 s; focused Maven PASS 73/73 (failures 0, errors 0, skipped 0), exit 0, 241.3 s; independent Python PASS 12/12 (3.5 s); verify_session80 PASS 21/21. Full suite NOT_RUN_RESOURCE_LIMIT. CI_NOT_RUN — Co-Scientist cannot launch CI in this session.

## 1. Input and provenance

- **T4661. Verify actual repository state.** — PROVEN_AND_IMPLEMENTED: Public ccdr-derivation-audit HEAD f34352b94e32866890e57d7ec3b4e760120d3632 (unchanged from the prompt), single parent a9c0ceb5d54e89d059eb49555f7b260c62f89e5e, tree 5d26e50cd18ff6a303ebc3b23f30d982031c60ee, 16408 tracked files; Session 79 report / handoff / decisive file / PR-TS-1 / class JSON / prompt present. [proved on the declared class]
- **T4662. Reconcile public tree with local working tree.** — PROVEN_AND_IMPLEMENTED: Tracked-path inventory of f34352b9 versus the verified Session 79 tip bb9e8c57: no content difference in any file; 63 hygiene differences recomputed (.gitattributes deleted, pax_global_header added, 61 executable modes 100755 -> 100644); no symlink or submodule; clean working tree before changes. [proved on the declared class]
- **T4663. Verify bundle and archive provenance.** — PROVEN_AND_IMPLEMENTED: session79.bundle (Session 79 delivery) verifies (prerequisite f2a210e4 present); its refs resolve: session79 = bb9e8c57e4c7f2dd808f776bd8ab90a2502dff0e with ancestry 83fc4a0b (S79-PREREG) < 071dfb48 < bb9e8c57; the claimed tip is resolved from the bundle objects, not inferred from reports; it is not reachable from the public one-parent snapshot, so S80-PREREG takes it as second parent. [proved on the declared class]
- **T4664. Repair upload hygiene without destroying evidence.** — PROVEN_AND_IMPLEMENTED: In S80-PREREG 3d2e84f1: pax_global_header removed from the tree, .gitattributes restored byte-identical from bb9e8c57, 61 modes restored, .gitignore ignores pax_global_header; tools/hooks/pre-commit (100755) rejects it; the source archive is produced with git archive and checked by verify_session80 (no pax entry). Before/after path lists in the reconciliation file. [proved on the declared class]

## 2. AD-23…AD-27 dispositions

No adoption state changed.

- **T4668. Register AD-23.** — PROVEN_AND_IMPLEMENTED: D-STRAT registered as a classification objective with explicit parameters (rank r, torus type = graph on 5 vertices, Grassmannian moduli) and scope (PR-DSTRAT-1); no finite-cardinality promise: the result states finiteness only where proved (pure strata, torus-stable class) and generic moduli elsewhere (P7.DSTRAT80 vs P7.DSTRAT80_FULL). [proved on the declared class]
- **T4669. Register AD-24.** — PROVEN_AND_IMPLEMENTED: Separate typed concepts: X.X_TENSOR.P7 (uniform, Session 79), X.X_TENSOR_SECT.P7 (sector-wise X-TENSOR({F_lambda})), X.F_ALIGN.P7 (alignment), X.MULT_F_3.P7, X.X16.P7, and the theorem nodes SHARED.anomaly_lattice80 (MULT-F(m) consistency) and SHARED.multf_free80; X16 == MULT-F(3) is stored as a theorem (row 4753) under the uniform aligned schema, not as an alias. [proved on the declared class]
- **T4670. Register AD-25.** — PROVEN_AND_IMPLEMENTED: A1, X-TENSOR and X25 keep PROVISIONAL_CLASS and adoption NONE; the new GENERIC classes (SP-3, SP-9, X_TENSOR_SECT) are provisional; author-enabled set unchanged (premise-classes-80 mode 0: 0 author-enabled TARGET_SHAPED premises); no code path reads provisional as adopted (adoption field only). [proved on the declared class]
- **T4671. Register AD-26.** — PROVEN_AND_IMPLEMENTED: Hard core preserved (no node replaces chi-saturation); history-independence obligation opened and answered in Block F; H-RANK1 registered as SHARED.hrank1_80 with own status OPEN (candidate), never feeding a STRUCT80 component. [proved on the declared class]
- **T4672. Register AD-27.** — PROVEN_AND_IMPLEMENTED: SP-1..SP-9 registered as X.SP_k.P7 (adoption NONE) with default TARGET_SHAPED in PR-SELP-1; GENERIC only with all six G-tests evidenced individually (features column in the class table). [proved on the declared class]

## 3. PR-TS-1 G1–G6 reconciliation and PR-SELP-1 ancestry

- **T4665. Reconcile PR-TS-1 by exact blob.** — PROVEN_AND_IMPLEMENTED: PR-TS-1.md blob fd145ecfaf89f7f27356ecfc7bf14aa2e6ef0181 verified unchanged; its line 17 defines G1 (uniform for every compact (G, V)), G2 (no SM datum), G3 (formulated before the comparator read), G4 (counterfactual panel on (SU(5), C^5), (SO(10), R^10), (E6, 27), (Spin(8), 8_s), (SU(3), C^3)), G5 (uniform choice rules) and G6 (primacy); R1-R5 follow. G1-G6 are present. [proved on the declared class]
- **T4666. Reconcile the Session 79 class table.** — PROVEN_AND_IMPLEMENTED: TASK4491_PLUS_PREMISE_CLASSES.json blob 5b83f4ba6b59f3cfdc6a77ba1a519dc569c59422 verified unchanged; the Session 79 classes are recomputed from their G-vectors by the written rule in the independent audit (C10, no mismatch) and re-checked against PR-TS-1 in the Session 80 table (RECHECK79: no change). [computer-assisted on a finite declared class]
- **T4667. Preserve historical preregistration.** — PROVEN_AND_IMPLEMENTED: PR-TS-1 and the Session 79 class JSON are byte-identical at HEAD (verifier check 2); every Session 80 correction is a new file: erratum ER-DSTRAT-1a (id, date 2026-12-17, parent 3d2e84f1, prospective only: it changes the evaluation algebra of P4-P6, no class or adoption) and the new class table TASK4661_PLUS_PREMISE_CLASSES.json. [proved on the declared class]
- **T4673. Create PR-SELP-1 before results.** — PROVEN_AND_IMPLEMENTED: PR-SELP-1 committed in S80-PREREG 3d2e84f1 before any Session 80 implementation code existed (the commit contains no .java file); it is a strict ancestor of S80-RESULTS. Disclosure: Session 78/79 results (X-MAXISO, plane countermodel) were known when it was written; it is therefore prospective for the Session 80 evaluations only. [proved on the declared class]
- **T4773. Prove preregistration/result ordering.** — PROVEN_AND_IMPLEMENTED: Ordering: S80-PREREG 3d2e84f1 is a strict ancestor of S80-RESULTS and S80-VERIFY (verifier check 1); it contains no implementation file. [proved on the declared class]

## 4. D-STRAT scope

- **T4676. Re-derive the ambient P7 algebraic data.** — PROVEN_AND_IMPLEMENTED: Ambient data from the builders: W = S+ of Spin(10), dim 16, weights (+-1/2)^5 with an even number of minus signs; B = the 10-valued pairing (B(w_I, w_J) != 0 iff |I ^ J| = 4); K = Spin(10) x U(1); pure cone = orbit of a weight vector, affine dim 11, homogeneous (orbit dim = tangent dim); dim ker B(e1, .) = 11; W(D5) of order 1920. [computer-assisted on a finite declared class]
- **T4677. Declare the link class.** — PROVEN_AND_IMPLEMENTED: Link class U80: every finite link graph (cycles, paths, pinched wedges, any further finite graph) of any size n >= 1 (unbounded) with pure labels in ker B(p, .); no size bound is used: the vertex-star type depends only on ([p], span of labels) inside the 11-dim space ker B(p, .), and the max star rank is min(n + 1, 11) for every n (rows 24677, n = 3..12; independent C4). [proved on the declared class]
- **T4678. Define parameterised structural strata.** — PROVEN_AND_IMPLEMENTED: Parameterised strata: discrete parameter r = dim S (1..11) and, on the torus-stable class, the graph type (34); continuous moduli: the family of ([p], S) of rank r has dim 10 + (r-1)(11-r); generic orbit codimension 0 for r != 6 and exactly 1 for r = 6 (lower bound: Stab([e1]) acts on Gr(5, 10) through a 24-dim image in pgl (row 4678); upper bound: witness codim 1). Quotient: K-orbits on pairs; type count (34 + 9 generic families) is separate from configuration count. [computer-assisted on a finite declared class]
- **T4679. Classify stabiliser jump loci.** — PARTIALLY_PROVEN: Jump loci: pure strata are closed orbits (dims 10, 15, 16, 14/13, 10 for k = 1..5); torus-stable types carry the orbit dims of rows 14677 (10..30); generic non-pure spans are open orbits for r != 6 and a 1-parameter family for r = 6. Not closed: the classification of non-generic, non-torus-stable non-pure orbits (SHARED.nonpure_special80, OPEN). [computer-assisted on a finite declared class] for the listed loci; remainder scoped.
- **T4680. Define the complete comparator package.** — PROVEN_AND_IMPLEMENTED: Comparator package frozen in PR-DSTRAT-1: P1 dim h, P2 dim centre, P3 dim [h,h], P4 dim End_h0(W), P5 chirality (Hom_h0(W, W*) = 0), P6 anomaly (h0 and h), P7 h = h(e1, l); joint equality of the whole package defines Sigma_SM; individual properties are recorded per stratum and may persist off the line (erratum ER-DSTRAT-1a: P7 compares to h(e1, l), P4-P6 evaluated on h0). [proved on the declared class]
- **T4681. Classify pure projective subspaces in full W.** — PROVEN_COMPUTER_ASSISTED: Pure k-subspaces of W: torus-fixed points 16 / 80 / 160 / 120 / 16 for k = 1..5, W(D5)-orbits 1 / 1 / 1 / 2 / 1 (k = 4: 80 non-maximal + 40 maximal P^3); orbit dim = Zariski tangent dim at every fixed point, so each F_k is a finite union of closed K-orbits (Borel fixed point + tangent equality); maximal: P^4 (k = 5) and the maximal P^3. [computer-assisted on a finite declared class]
- **T4682. Compute orbit invariants.** — PARTIALLY_PROVEN: Complete invariants: (k, maximality) on pure strata; the graph isomorphism type of the zero graph on the link labels on the torus-stable class (34 W-orbits = 34 graphs on 5 vertices); the 12 native invariants of PR-NATSRC-1 do not separate the 6 Sigma_SM types except by rank. On generic non-pure spans with r = 6 a continuous invariant is needed and is not identified (partial). [computer-assisted on a finite declared class] on the torus-stable class.
- **T4683. Determine purity constraints.** — PROVEN_AND_IMPLEMENTED: Purity: a torus-stable span is pure iff its weights are pairwise B-orthogonal (clique), equivalently its link edge set is pairwise intersecting (6 types: point, line, plane, maximal P^3, P^3 in P^4, P^4); pointwise purity of labels (A1) does not give purity of the span: 28 of 34 types are non-pure with pure labels. [proved on the declared class]
- **T4688. Exhaust remaining admissible finite links.** — PROVEN_AND_IMPLEMENTED: Exhaustion: for every finite link graph the orbit type of the vertex star is a function of ([p], span of labels) only, so cycles / paths / pinches / arbitrary finite links all reduce to the classification of pairs ([p], S) with S inside ker B(p, .); no topology is excluded. [proved on the declared class]
- **T4803. Integrate D-STRAT result.** — PARTIALLY_PROVEN: D-STRAT: scoped classification DERIVED (P7.DSTRAT80: pure strata and the torus-stable class finite and complete, generic moduli dimension for every rank); complete classification not reached (P7.DSTRAT80_FULL BLOCKED by the OPEN node SHARED.nonpure_special80: special non-generic, non-torus-stable remainder); Sigma_SM multiple (6 types). [computer-assisted on a finite declared class] for the scoped part.

## 5. Full-W countermodels and A1 / N-DIST / A3

- **T4691. Classify A1 + X23a.** — PROVEN_COMPUTER_ASSISTED: A1 + X23a: all 34 torus-stable star types and every generic family are admissible (A1 constrains labels, not spans; X23a fixes refinement labels as sums); nothing beyond the label conditions is implied. [computer-assisted on a finite declared class]
- **T4692. Classify A1 + N-DIST.** — PROVEN_COMPUTER_ASSISTED: A1 + N-DIST (star rank >= 2): 33 of the 34 torus-stable types and all generic families of rank >= 2 remain; plane, P^3, P^4 and non-pure alternatives retained. [computer-assisted on a finite declared class]
- **T4693. Revalidate the S79 plane countermodel.** — PROVEN_COMPUTER_ASSISTED: Session 79 plane countermodel reproduced from current builders: moment-curve plane labels on strips [3,3] and [4,3] satisfy A1, N-DIST (and SP-3..SP-7, SP-9) and violate A3; independent C3 confirms the plane type is pure. No discrepancy with Session 79. [computer-assisted on a finite declared class]
- **T4694. Recheck A3 independence.** — PROVEN_COMPUTER_ASSISTED: A3 independence in the full class: the plane models separate A3 from A1, N-DIST, X23a and X10 jointly (all hold, A3 fails); the line models satisfy A3; the separation uses full-W labels, not a reduced alphabet. [computer-assisted on a finite declared class]
- **T4695. Classify the A3 subspace.** — PROVEN_AND_IMPLEMENTED: Line constancy (Session 79 theorem SHARED.line_constancy79) carried with its hypotheses (A3, connected link, distinct labels on edges); re-checked on the line strips [3,3] and [4,3] (one vertex stratum); equal-label edges are the only exception (they do not span a line). [proved on the declared class]
- **T4697. Test refinement invariance.** — PARTIALLY_PROVEN: Refinement behaviour on the four witnesses: realised strata of the refinement equal the original strata (SP-3), A1 and N-DIST survive refinement, A3 survives on line models; no general invariance theorem is claimed for the unbounded class. [computer-assisted on a finite declared class] on 4 witnesses only.

## 6. Σ_SM and shared properties

- **T4698. Build per-stratum structural packages.** — PROVEN_COMPUTER_ASSISTED: Per-stratum package on all 34 torus-stable types: P1..P4 values in rows 14698; chiral (P5 = 0) on 34/34, h0 anomaly-free on 34/34, scalar u(1) in h on every type (anomaly of h nonzero); package = line package on 6 types. Unavailable quantities (carrier, Yukawa) are marked undefined off the line. [computer-assisted on a finite declared class]
- **T4699. Record properties shared by multiple strata.** — PROVEN_AND_IMPLEMENTED: Shared by line and non-line strata: chirality and h0 anomaly freedom (proof: no two weights of S+ are negatives, and the so(10) anomaly of S+ vanishes, so every torus-containing stabiliser inherits both by Chevalley restriction); the full package is shared by 6 types. These facts are kept (SHARED.shared_props80). [proved on the declared class]
- **T4700. Compute the line-stratum package.** — PROVEN_COMPUTER_ASSISTED: Line package: h(e1, l) of dim 14 (su3 + su2 + two u(1), g'' = 12 its e1-fixing part), centre 3, derived 11, End_h0(W) 6 (six inequivalent sectors), chiral, h0 anomaly-free; native facts (computed on the line) are separated from A3, which only selects the line. [computer-assisted on a finite declared class]
- **T4701. Define Σ_SM.** — PROVEN_COMPUTER_ASSISTED: Sigma_SM over all of U80 (not only torus-stable): any stratum with stabiliser h(e1, l) is h(e1, l)-invariant, hence spanned by h-invariant weight spaces: 2 invariant points, 16 invariant spans, 12 members with Stab = h(e1, l), in 6 Weyl types; classes are K-orbit types of ([p], S). [computer-assisted on a finite declared class]
- **T4702. Test uniqueness of Σ_SM.** — FALSIFIED: Uniqueness of Sigma_SM is false: 6 orbit types share the complete package (ranks 2, 4 (maximal P^3), 5, 7, 8, 10); result SM-b (multiple). Rank 2 (or minimality) singles out the line, i.e. a selection premise is needed. Independent C6 reproduces the 6 types. [counterexample/falsified]
- **T4714. Separate stratum-uniform structural facts.** — PROVEN_COMPUTER_ASSISTED: Stratum-uniform facts on the torus-stable class: chirality, h0 anomaly freedom, scalar u(1) in h, rigidity of every pure stratum; proof of chirality / anomaly by weights (ER-DSTRAT-1a); rigidity by orbit dim = tangent dim. [computer-assisted on a finite declared class]

## 7. Selection irreducibility

- **T4703. Exhaust native selection sources.** — NO_GO[NO_GO_SCOPED]: PR-NATSRC-1 evaluation: 12 native K-invariant stratum functions (rank, purity, edges, P1-P4, orbit dim, maximality, Weyl orbit size, chirality, anomaly); only rank isolates the line and its level set is the rank-2 set (using it is SP-2 = A3 under N-DIST); 4 invariants have level set exactly Sigma_SM. Scope: the inventory of registered builders / operations in NATSRC_EVALUATION.json and the 12 functions. [scoped no-go]
- **T4704. Audit H-RANK1.** — PARTIALLY_PROVEN: H-RANK1 candidate: vertex states rank one (holds), barycentric interior state rank = dim span of the labels (2 on a line edge, 3 on a plane triangle); the proposed correspondence 'rank-one fold direction <-> selected stratum' is not proved; interior purity is not entailed (row 4787). [computer-assisted on a finite declared class] for the rank statements; correspondence candidate.
- **T4705. Prove Selection Irreducibility within scope.** — PROVEN_COMPUTER_ASSISTED: Selection irreducibility (scope: U80, PR-NATSRC-1, PR-SELP-1, PR-TS-1): the moment-curve plane model satisfies A1, N-DIST, X23a, X10, SP-3..SP-7 and SP-9 and is not in the line stratum; every route that selects the line contains A3 or a relabelling of it (T-COLL, SP-2 + N-DIST); the irreducible TARGET_SHAPED premise is A3. [computer-assisted on a finite declared class]
- **T4721. Audit conjunction laundering.** — PROVEN_COMPUTER_ASSISTED: R2: the conjunction of the Session 80 GENERIC premises {SP-3, SP-9} (with A1, N-DIST) holds on the plane model, so it does not select the line: no JOINTLY_TARGET_SHAPED class arises; the claim that the GENERIC panel selects Sigma_SM is refuted (SHARED.sp_generic_excl80). [computer-assisted on a finite declared class]

## 8. SP-1…SP-9 class matrix and portability

| Premise | Class | G1–G6 | Provisional | Primacy |
|---|---|---|---|---|
| F_ALIGN.P7 | TARGET_SHAPED | 111110 | no | introduced in Session 80 to state the uniform schema X-TENSOR(F) |
| MULT_F_3.P7 | TARGET_SHAPED | 100110 | no | Session 71 X16 (three-family input) |
| SP_1.P7 | TARGET_SHAPED | 111110 | no | first stated as a selection rule as X-MAXISO in Session 78 (T4342), i.e. after S |
| SP_2.P7 | TARGET_SHAPED | 111100 | no | first formulated in the Session 80 prompt |
| SP_3.P7 | GENERIC | 111111 | yes | SESSION16_REPORT_Tasks123-160.md: 'Locality on refinement: not established (P0). |
| SP_4.P7 | TARGET_SHAPED | 111110 | no | no pre-Session-74 formulation as a constraint on configurations found (keyword h |
| SP_5.P7 | TARGET_SHAPED | 111110 | no | Session 21 'N_g-homogeneous' concerns polynomial homogeneity, not local uniformi |
| SP_6.P7 | TARGET_SHAPED | 111110 | no | no pre-Session-74 formulation found |
| SP_7.P7 | TARGET_SHAPED | 100110 | no | Session 16 seeks chirality as an SM target property ('no native taste-singlet ch |
| SP_8.P7 | TARGET_SHAPED | 100110 | no | Session 18 lists Higgs/Yukawa as an SM target ('228 Higgs/Yukawa | not derived') |
| SP_9.P7 | GENERIC | 111111 | yes | SESSION19_REPORT_Tasks242-305.md: 'Dynkin-index anomaly checks' applied to candi |
| X_TENSOR_SECT.P7 | GENERIC | 111111 | yes | Session 79 X-TENSOR (PR-XT-1) generalised sector-wise by AD-24 |

- **T4722. Run the preregistered portability panel.** — PROVEN_COMPUTER_ASSISTED: Portability panel (own data, no SM answer): (Spin(10), 16): dim 45, cone 11, generic 16, chiral, anomaly-free; (SU(5), C^5): cone 5, anomalous, chiral; (SO(10), C^10): cone 9, self-dual; (SU(3), C^3): cone 3, anomalous; (Spin(8), 8_s): cone 7, self-dual; (E6, 27) via inn(Albert pair): dim 79, cone 17, generic 27, trace nonzero (scalars), traceless cubic 0, chiral. [computer-assisted on a finite declared class]
- **T4723. Evaluate SP-1.** — PROVEN_COMPUTER_ASSISTED: SP-1 (maximal residual symmetry) never selects the line: A1 admissibility -> 2 types, N-DIST -> the rank-11 type, pure -> the point; not equivalent to X-MAXISO on U80; class TARGET_SHAPED (G6: first stated as a selection rule in Session 78). [computer-assisted on a finite declared class]
- **T4724. Evaluate SP-2.** — PROVEN_COMPUTER_ASSISTED: SP-2 (minimal star rank): the rank-minimising type is unique under N-DIST (the line type) and equal to A3 on stars (R1 relabelling); without N-DIST it selects the point; class TARGET_SHAPED. [computer-assisted on a finite declared class]
- **T4725. Evaluate SP-3.** — PROVEN_COMPUTER_ASSISTED: SP-3 (refinement stability): holds on line and plane witnesses (refined strata equal the original); non-selective; class GENERIC (provisional; G6 quote SESSION16: 'Locality on refinement: not established (P0).'). Invariance is shown on witnesses, not for the unbounded class. [computer-assisted on a finite declared class]
- **T4726. Evaluate SP-4.** — PROVEN_COMPUTER_ASSISTED: SP-4 (rigidity): deformation category = K-orbits in the Grassmannian of spans (fixed [p]); every pure stratum is rigid (orbit dim = tangent dim); generic non-pure spans of rank 6 have a 1-dim modulus (non-rigid); non-selective among pure strata; class TARGET_SHAPED (G6 not evidenced). [computer-assisted on a finite declared class]
- **T4727. Evaluate SP-5 and SP-6.** — PROVEN_COMPUTER_ASSISTED: SP-5 (homogeneity: one stratum per connected configuration) holds on line and plane witnesses (non-selective); SP-6 (every triangle of rank 3, an algebraic open condition on labels) excludes every line configuration - it hides a line exclusion, not a selection; both TARGET_SHAPED (G6 not evidenced). [computer-assisted on a finite declared class]
- **T4728. Evaluate SP-7.** — PROVEN_COMPUTER_ASSISTED: SP-7 (chirality): kinematic chirality holds on all 34 types (no mechanism selecting it); non-selective; class TARGET_SHAPED (chirality is an SM comparator datum: G2, G3 fail). [computer-assisted on a finite declared class]
- **T4729. Evaluate SP-8 and SP-9.** — PROVEN_COMPUTER_ASSISTED: SP-9 (anomaly freedom on h0) holds on all 34 types, returns anomalous output for SU(5) on C^5 and SU(3) on C^3; GENERIC (provisional; G6 quote SESSION19 'Dynkin-index anomaly checks'); it does not derive chirality, family number or Yukawa values. SP-8 (complete invariant coupling) is evaluated only where a normal carrier exists (line stratum, Session 79 Yukawa space); TARGET_SHAPED (G2, G3). [computer-assisted on a finite declared class]
- **T4765. Apply R1.** — PROVEN_COMPUTER_ASSISTED: R1: SP-2 + N-DIST equals A3 on stars (row 4723) -> inherits TARGET_SHAPED; T-COLL unchanged; SP-1 is not a relabelling of X-MAXISO on U80 (different selections). [computer-assisted on a finite declared class]
- **T4766. Apply R2.** — PROVEN_COMPUTER_ASSISTED: R2: no conjunction of individually GENERIC premises selects the target on U80 (plane model satisfies all of them); JOINTLY_TARGET_SHAPED not triggered. [computer-assisted on a finite declared class]

## 9. X-TENSOR(F), sector-wise F_λ, commutant, family symmetry

- **T4706. Formalise X-TENSOR(F).** — PROVEN_AND_IMPLEMENTED: X-TENSOR(F): complex super-vector-space category, field C, carrier S_L (x) W (x) F with S_L = (1/2, 0), W the g''-module, F a finite-dimensional multiplicity space with trivial Lorentz and gauge action, odd grading; morphisms = Lorentz x g''-equivariant maps. Uniform full-W case named X.X_TENSOR.P7. [proved on the declared class]
- **T4707. Decompose W into irreducible sectors.** — PROVEN_COMPUTER_ASSISTED: W = 6 g''-irreducible sectors of dims 6, 3, 3, 2, 1, 1 with 6Y = 1, -4, 2, -3, 0, 6 (Casimir triples distinct: pairwise inequivalent, each multiplicity one); computed from the stabiliser, not hardcoded; independent C5 derives the same sectors and charges from roots. [computer-assisted on a finite declared class]
- **T4708. Define the general sector-wise carrier.** — PROVEN_AND_IMPLEMENTED: Sector-wise carrier (+)_lambda S_L (x) W_lambda (x) F_lambda with independent F_lambda: by complete reducibility and Schur it is the universal form of a Lorentz x g''-module whose irreducible constituents are the W-sectors (isotypic decomposition). [proved on the declared class]
- **T4709. Embed uniform replication as a special case.** — PROVEN_AND_IMPLEMENTED: Uniform replication S_L (x) W (x) F is the special case dim F_lambda = n for all lambda together with chosen isomorphisms F_lambda ~ F (alignment, X.F_ALIGN.P7); without the alignment the equal-dimension carriers are isomorphic but the diagonal family action is not defined. [proved on the declared class]
- **T4710. Compute the full commutant.** — PROVEN_COMPUTER_ASSISTED: Commutant of Spin x g'' on (+)_lambda S_L W_lambda F_lambda = (+)_lambda End(F_lambda) (complex; compact form prod U(F_lambda)); brute-force check on W (+) extra singlet: 9 = 5 + 4; Lorentz Hom(S_L, S_L) = 1. [computer-assisted on a finite declared class]
- **T4711. Distinguish the diagonal family subgroup.** — PROVEN_AND_IMPLEMENTED: Diagonal End(F) (dim n^2) embeds in the product commutant (dim 6 n^2) as a proper subalgebra for every n >= 1; equality would need all sectors equivalent, which they are not. [proved on the declared class]
- **T4713. State the exact F-uniformity theorem.** — PROVEN_AND_IMPLEMENTED: F-uniformity theorem: one F acts on all sectors iff (i) dim F_lambda equal and (ii) isomorphisms F_lambda ~ F are chosen (F_ALIGN); (i) is forced for the charged sectors by anomaly freedom (SP-9), not for the charge-0 singlet; (ii) is an added premise, classed TARGET_SHAPED by default (G6 not evidenced). [proved on the declared class]
- **T4733. Prove the commutant/family symmetry result.** — PROVEN_AND_IMPLEMENTED: Family symmetry: commutant (+)_lambda End(F_lambda), compact group prod_lambda U(d_lambda); the diagonal U(n) appears only after alignment; no equivalences found in T4707 / T4712 to enlarge it. [proved on the declared class]
- **T4747. Determine the actual family symmetry group.** — PROVEN_AND_IMPLEMENTED: Family group prod_lambda U(d_lambda): connected, compact, acting sector-wise; with the anomaly constraint and alignment it contains U(m) (charged, diagonal) x U(d_singlet); not called a diagonal U(F) without alignment. [proved on the declared class]

## 10. MULT-F(m), X16, native dim F, S6

- **T4741. Audit tensor-degree limits.** — PROVEN_COMPUTER_ASSISTED: Degree bound: tensor products of degree d <= 3 over {10, 16, 16bar, 45} (Weyl characters, exact); multiplicity of 16 is 0..1 at d = 2 and 0..3 at d = 3; the bound is stated and the result is bounded. [computer-assisted on a finite declared class]
- **T4743. Test whether native P7 fixes dim F.** — NO_GO[NO_GO_SCOPED]: Within the bounded grammar no native operation fixes dim F: every degree >= 2 realises more than one multiplicity of 16 (0..3 at degree 3), none distinguished. Scope: degree <= 3 over {10, 16, 16bar, 45} and the registered catalogue. [scoped no-go]
- **T4744. Separate F existence from F dimension.** — PROVEN_AND_IMPLEMENTED: Existence vs dimension: F = 0 is consistent (m = 0 row), so a nonzero F is not forced; any positive dimension is consistent with anomaly freedom; existence, dimension, alignment and interpretation as families are separate statements. [proved on the declared class]
- **T4745. Classify sector multiplicities.** — PROVEN_COMPUTER_ASSISTED: Sector multiplicities: the anomaly matrix (5 x 6) has rank 4 and kernel span(charged all equal, charge-0 singlet): anomaly freedom (SP-9) forces equal charged dimensions m, the singlet dimension is free; Witten parity even. Independent C7. [computer-assisted on a finite declared class]
- **T4746. Test native cross-sector alignment.** — NO_GO[NO_GO_SCOPED]: No native map identifies the F_lambda: Hom between distinct sectors is 0, so no equivariant operation induces F_lambda ~ F_mu; alignment is the added premise F_ALIGN (TARGET_SHAPED by default). Scope: Lorentz x g''-equivariant operations on the carrier. [scoped no-go]
- **T4752. Classify MULT-F(m).** — PROVEN_COMPUTER_ASSISTED: MULT-F(m): every m >= 0 is consistent (charged dims m, singlet free) for m = 0..6 by computation and for all m by linearity of the anomaly conditions; no rigid finite set. [computer-assisted on a finite declared class]
- **T4753. Test X16 ≡ MULT-F(3).** — PROVEN_AND_IMPLEMENTED: X16 == MULT-F(3) exactly under the uniform aligned schema (all d_lambda = 3); sector-wise, X16 is strictly stronger (it fixes the singlet multiplicity, which anomaly freedom leaves free); separate nodes kept. [proved on the declared class]
- **T4754. Produce terminal S6 classification.** — NO_GO[UNDERDETERMINED]: S6 terminal: native family number not fixed (bounded grammar), uniform multiplicity m free, sector-wise charged multiplicities equal by anomaly freedom and singlet free; three families need MULT-F(3) or X16 (TARGET_SHAPED); nu = 1 is used only in the Session 79 carrier class. Scope: X-TENSOR({F_lambda}) over the degree <= 3 grammar. [scoped no-go]

## 11. Mass bilinears

- **T4734. Audit Lorentz × gauge representation typing.** — PROVEN_AND_IMPLEMENTED: Typing: the carrier is left-handed Weyl (1/2, 0) (x) W (x) F; its conjugate is (0, 1/2) (x) W* (x) F*; not Dirac (W not self-dual); Majorana-capable only on the self-conjugate charge-0 singlet sector. [proved on the declared class]
- **T4735. Enumerate all invariant mass bilinears.** — PROVEN_COMPUTER_ASSISTED: Invariant bilinears: among the 21 sector pairs only the charge-0 singlet self-pairing is g''-invariant (dim 1, symmetric); Lorentz (1/2,0) (x) (1/2,0) -> (0,0) is antisymmetric (dim 1); total channel = epsilon (x) symmetric form on F_singlet. Independent C8. [computer-assisted on a finite declared class]
- **T4736. Isolate the sterile-singlet Majorana channel.** — PROVEN_AND_IMPLEMENTED: Sterile-singlet Majorana channel nu^c nu^c exists: coefficient space Sym^2(F_singlet), dim n(n+1)/2 (6 for n = 3); no prohibition from W not self-dual. [proved on the declared class]
- **T4737. Classify Dirac/vector-like pairings.** — PROVEN_COMPUTER_ASSISTED: Dirac / vector-like pairings inside the carrier: none (no sector is the conjugate of another: restricted weights never negatives except the singlet); vector-like pairs would need W* constituents, absent from the carrier. [computer-assisted on a finite declared class]
- **T4738. Compute the mass-bilinear rank and radical.** — PROVEN_AND_IMPLEMENTED: Mass form rank 1 per copy of W (the singlet), radical of dim 15 per copy (15 m for m charged copies); a Majorana singlet mass is not a mass for the chiral multiplet. [proved on the declared class]

## 12. Projector theory and hard core

- **T4776. Formalise history independence.** — PROVEN_AND_IMPLEMENTED: History independence defined: two collapse sequences with the same initial state and the same set of collapsed directions give the same final state; holds when the collapse projectors commute (orthogonal or disjoint supports), fails for overlapping non-commuting supports (row 4783). [proved on the declared class]
- **T4777. Correct the orthogonal projector construction.** — PROVEN_AND_IMPLEMENTED: P_fold = sum P_i for mutually orthogonal rank-one projectors (idempotent, Hermitian, rank 3); P_res = prod (I - P_i) = I - sum P_i; P_1 P_2 P_3 = 0 != P_fold (rejected as fold projector). [proved on the declared class]
- **T4780. Generalise to non-orthogonal directions.** — PROVEN_AND_IMPLEMENTED: Non-orthogonal directions: span projector A (A^T A)^-1 A^T (exact Gram inverse); sum P_i is not idempotent; a dependent third vector leaves the rank at 2 and is fixed by the projector. [proved on the declared class]
- **T4781. Test commutation.** — FALSIFIED: Residual product formula without commutation is false: for non-commuting P1, P2, (I - P1)(I - P2) is not idempotent and differs from (I - P2)(I - P1); corrected identity: residual = I - P_span. [counterexample/falsified]
- **T4782. Audit one-dimension-at-a-time hard core.** — PROVEN_AND_IMPLEMENTED: Hard-core audit: the local event is a threshold chi_D^sat -> 1 per direction; the projector algebra imposes no sequential single-direction rule; 'one dimension at a time' is retained as an author hard-core axiom (AD-26), not as a theorem. [proved on the declared class]
- **T4783. Test simultaneous multi-direction collapse.** — FALSIFIED: Claim 'the projector / commutation algebra excludes simultaneous multi-direction collapse' is false: for orthogonal directions the simultaneous collapse I - P1 - P2 equals both sequential orders (SHARED.one_at_a_time80 FALSIFIED). [counterexample/falsified]
- **T4784. Audit asynchronous order dependence.** — PROVEN_COMPUTER_ASSISTED: Order dependence: disjoint orthogonal supports commute (both orders equal); overlapping non-commuting supports give different final states; trace drops by the collapsed weights in either order. [computer-assisted on a finite declared class]
- **T4786. Prove or bound H-RANK1 correspondence.** — PARTIALLY_PROVEN: H-RANK1: rank-one projectors <-> fold directions holds at vertices; the geometric selection condition is not derived from it; status candidate (SHARED.hrank1_80 OPEN). [computer-assisted on a finite declared class] for vertices; correspondence candidate.
- **T4787. Audit interior purity.** — FALSIFIED: Interior purity is not entailed: the barycentric interior state has rank 2 on a line edge and 3 on a plane triangle (rank one only at vertices or on equal-label edges). [counterexample/falsified]
- **T4788. Audit local versus global collapse.** — PARTIALLY_PROVEN: Local -> global: local orthogonal collapses assemble into a global sequence when all directions commute; overlapping non-commuting directions obstruct order-independence; holonomy / topological obstructions are not analysed (no native transport of fold directions in v15). [computer-assisted on a finite declared class] for the commuting case.

## 13. S1–S11 terminal table and terminal objectives

| Comp | Author | All extensions | NTS | NTS + A3 | Antichains (TS premises) |
|---|---|---|---|---|---|
| S1 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 14 (A3.P7, SP_2.P7, T_COLL.P7, X14) |
| S2 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 7 (A3.P7, SP_2.P7, T_COLL.P7, X14) |
| S3 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 7 (A3.P7, SP_2.P7, T_COLL.P7, X14) |
| S4 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 7 (A3.P7, SP_2.P7, T_COLL.P7, X14) |
| S5 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 7 (A3.P7, SP_2.P7, T_COLL.P7, X14) |
| S6 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 2 (F_ALIGN.P7, MULT_F_3.P7, X16.P7) |
| S7 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 14 (A3.P7, SP_2.P7, T_COLL.P7, X14) |
| S8 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| S9 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| S10 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| S11 | BLOCKED | CONDITIONAL | UNDERDETERMINED | CONDITIONAL | 5 (A3.P7, T_COLL.P7, X14) |
| GATE | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 10 (A3.P7, F_ALIGN.P7, MULT_F_3.P7, T_COLL.P7, X14, X16.P7) |

- **T4801. Integrate D-AX result.** — NO_GO[UNDERDETERMINED]: D-AX (three families) not reached: every antichain of P7.L5.families80 contains MULT_F_3 or X16 (TARGET_SHAPED) and the GATE needs A3 or a relabelling; native sources leave m free. [scoped no-go]
- **T4802. Integrate D-AX-1F result.** — CONDITIONAL CONDITIONAL_ON[A1, A3, X23a, X10, SEL-B, X-GAUGE, X-TENSOR]: D-AX-1F (one family, no MULT-F(3)): conditional; minimal TARGET_SHAPED set {A3} (SP-2 + N-DIST is a relabelling); X-TENSOR stays provisional. [conditional]
- **T4803. Integrate D-STRAT result.** — PARTIALLY_PROVEN: D-STRAT: scoped classification DERIVED (P7.DSTRAT80: pure strata and the torus-stable class finite and complete, generic moduli dimension for every rank); complete classification not reached (P7.DSTRAT80_FULL BLOCKED by the OPEN node SHARED.nonpure_special80: special non-generic, non-torus-stable remainder); Sigma_SM multiple (6 types). [computer-assisted on a finite declared class] for the scoped part.
- **T4804. Integrate D1 result.** — NO_GO[UNDERDETERMINED]: D1 (meaning unchanged from Session 78: structural SM on P7 without TARGET_SHAPED premises) not reached: NTS UNDERDETERMINED on every P7 STRUCT80 component. [scoped no-go]
- **T4805. Integrate D1-1F result.** — CONDITIONAL CONDITIONAL_ON[A1, A3, X23a, X10, SEL-B, X-GAUGE, X-TENSOR]: D1-1F: one-family structural classification conditional on {A1, A3, X23a, X10, SEL-B, X-GAUGE, X-TENSOR} (Session 79 fermionic correction: X-TENSOR, not Lorentz x gauge commutation). [conditional]

## 14. P1 / P8 / P9

### P1

| Comp | Author | All extensions | NTS | NTS + A3 | Antichains (TS premises) |
|---|---|---|---|---|---|
| S1 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X7a) |
| S2 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X7a) |
| S3 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X5, X7a) |
| S4 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X7a) |
| S5 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X5, X7a) |
| S6 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 2 (X16.P1, X5, X7a, X8) |
| S7 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (H1) |
| S8 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (H1, Y1) |
| S9 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (H1) |
| S10 | BLOCKED | CONDITIONAL | CONDITIONAL | CONDITIONAL | 1 (-) |
| S11 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (H1) |
| GATE | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 2 (H1, X16.P1, X5, X7a, X8, Y1) |

### P8

| Comp | Author | All extensions | NTS | NTS + A3 | Antichains (TS premises) |
|---|---|---|---|---|---|
| S1 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| S2 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| S3 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S4 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S5 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S6 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X16.P8) |
| S7 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S8 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S9 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14, X18.P8) |
| S10 | BLOCKED | CONDITIONAL | CONDITIONAL | CONDITIONAL | 1 (-) |
| S11 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| GATE | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |

### P9

| Comp | Author | All extensions | NTS | NTS + A3 | Antichains (TS premises) |
|---|---|---|---|---|---|
| S1 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| S2 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| S3 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S4 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S5 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S6 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X16.P9) |
| S7 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S8 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14) |
| S9 | BLOCKED | CONDITIONAL | UNDERDETERMINED | BLOCKED | 1 (X14, X18.P9) |
| S10 | BLOCKED | CONDITIONAL | CONDITIONAL | CONDITIONAL | 1 (-) |
| S11 | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |
| GATE | BLOCKED | BLOCKED | BLOCKED | BLOCKED | 0 (-) |

- **T4791. Produce terminal P1 row.** — BLOCKED_WITH_EXACT_REASON: P1 STRUCT80 = STRUCT79 (no Session 80 node on P1): author BLOCKED, all extensions CONDITIONAL, NTS UNDERDETERMINED except S10 (CONDITIONAL); blockers are the Session 79 author blockers of P1 (graph JSON). No physical gate passed. [exactly blocked]
- **T4792. Produce terminal P8 row.** — BLOCKED_WITH_EXACT_REASON: P8 (CST): no CST -> structural map exists for S1, S2, S11 (BLOCKED even with all extensions); STRUCT80 = STRUCT79; nothing inherited from P7. [exactly blocked]
- **T4793. Produce terminal P9 row.** — BLOCKED_WITH_EXACT_REASON: P9 (CFS): no CFS -> structural map exists for S1, S2, S11 (BLOCKED even with all extensions); STRUCT80 = STRUCT79; nothing inherited from P7. [exactly blocked]
- **T4795. Verify gate separation.** — PROVEN_AND_IMPLEMENTED: 54 physical N-gates: 0 DERIVED (author), 18 CONDITIONAL under all extensions, identical to v14 for every gate; no Session 80 node feeds an N-gate. [proved on the declared class]

## 15. Totals

Verdict totals (not derivation progress): PROVEN_AND_IMPLEMENTED 92, PROVEN_COMPUTER_ASSISTED 50, PARTIALLY_PROVEN 10, NO_GO 7, BLOCKED_WITH_EXACT_REASON 5, FALSIFIED 4, CONDITIONAL 2 (170 tasks); paths CROSS_PATH 36, P1 1, P7 131, P8 1, P9 1.

Operations: +11 (4295 registered); typed graph v15: 1261 nodes, 2770 edges, 0 violations, 84 Session 80 nodes; regression vs v14 [0, 0, 0, 0, 0, 0, 1].

## 16. Verification

- **T4816. Clean offline Maven compile.** — PROVEN_AND_IMPLEMENTED: Clean offline compile: clean offline, exit 0, 22.1 s. [proved on the declared class]
- **T4817. Focused Maven tests.** — PROVEN_AND_IMPLEMENTED: Focused Maven (Session 80 + Sessions 71-79 critical tests + ConcreteAlgebrasTest#runtimeRegistrationsMatchTheCoverageManifest): PASS 73/73 (failures 0, errors 0, skipped 0), exit 0, 241.3 s. [proved on the declared class]
- **T4818. Independent Python checks.** — PROVEN_COMPUTER_ASSISTED: Independent Python checks: PASS 12/12 (3.5 s). [computer-assisted on a finite declared class]
- **T4819. Run the Session 80 verifier.** — PROVEN_AND_IMPLEMENTED: verify_session80 (no archive-size ceiling; tree / manifest parity; regression test for the Session 79 43 MB defect): PASS 21/21. [proved on the declared class]
- **T4820. Run broader test suites where resources permit.** — BLOCKED_WITH_EXACT_REASON: Full Maven suite NOT_RUN_RESOURCE_LIMIT (omitted: mvn -o -f groupimp/pom.xml test; the full suite exceeds the sandbox time budget); no partial evidence is reported as a full pass. [exactly blocked]
- **T4821. Record CI status honestly.** — BLOCKED_WITH_EXACT_REASON: CI_NOT_RUN — Co-Scientist cannot launch CI in this session; no workflow run is claimed. [exactly blocked]

## 17. Limitations, blockers, decisions, next

- OPEN subclaims: special non-pure remainder of D-STRAT (SHARED.nonpure_special80); H-RANK1 correspondence (SHARED.hrank1_80).
- Bounded results: native tensor grammar degree <= 3; refinement behaviour on four witnesses; higher-order independence on witnesses.
- Exact blockers: T4791, T4792, T4793, T4820, T4821.
- Author decisions requested: `docs/audit/TASK4661_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md`.
- Next: T4831 — author decisions on the provisional GENERIC classes (SP-3, SP-9, X_TENSOR_SECT, A1, X-TENSOR, X25), on F_ALIGN and MULT-F(m) as inputs, and on the D-STRAT special remainder; no physical gate without a dynamics phase.
