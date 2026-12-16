# Session 69 report — exceptional Jordan-pair paths (T2791–T2960)

## Summary
- **Execution.** All 170 tasks have a record in `TASK2791_PLUS_TASK_RECORDS.json`:
  - 112 are proven: 40 PROVEN_AND_IMPLEMENTED and 72 PROVEN_COMPUTER_ASSISTED.
  - 23 are PARTIALLY_PROVEN, 2 CONDITIONAL and 2 FALSIFIED.
  - 6 are NO_GO_SCOPED, 2 BLOCKED_WITH_EXACT_REASON, 9 UNDERDETERMINED and 14 OPEN.
- **Base.** Input HEAD is `df5d735` (Session 68 has landed). Session 69 adds one local commit on top of it.
- **New code.** One builder, `ExceptionalJordanPair(Q(i))`, with 21 operations, plus 3 path operations `CCDRFinitePath.{cdt,cst,cfs}-exceptional-jordan-69` and 16 typed `DAOModuleFlow` entry points. The catalogue grows from 4093 to 4117 operations and from 143 to 144 builders.
  - Package `mathematics/jordan` contains Qi, RationalEchelon, ModPrimeRank, JordanPairStructure, JordanPairElement, ExceptionalJordanPairs, JordanTripleAnalysis, ExactLieAlgebra, ExceptionalLieCertificates, BiCayleyStandardModelChain, Session69Certificates and Session69CausalJordanPaths.
  - `numbers/Bioctonion` is the bioctonion value type.
  - There is no parallel engine or registry.
- **Machinery now proven and implemented.**
  - Generic exact Jordan pairs over Q(i) with distinct V+ and V-.
  - The antilinear involution kappa and hermitian triples.
  - An exact positivity test, tripotents, Peirce projectors and rules, and frames and rank.
  - TKK algebras, exact Lie certificates (Killing form, rank bound, type enumeration, compact forms) and typed failures.
- **Dimensions and Peirce data.**
  - Albert pair: 27/27.
  - E00: Peirce 1/16/10 in h3(O_C) and 10/16/1 for the real L_e.
  - Rank 3 for the Albert algebra and rank 2 for the Peirce-0 corner.
  - Bi-Cayley pair: 16/16, equal to W_1/2(E22). Minimal tripotents have Peirce 1/10/5.
  - Nested flag 27 → 16 → 10 → 6.
- **Identities.** Albert and bi-Cayley pair identities hold exactly on every basis 5-tuple, with 0 failures:
  - 14,348,907 tuples per sign for the Albert pair;
  - 1,048,576 tuples per sign for the bi-Cayley pair.
  - Two literal formulas in the source are FALSIFIED and kept as regression tests (T2844, T2863).
- **Lie algebras.** The following are verified at Lie-algebra level only. No global group is identified.
  - so(10)⊕u(1) = inn(bi-Cayley), dimension 46.
  - f4 = Der(Albert), dimension 52.
  - e6: both TKK(bi-Cayley) (78) and the derived algebra of inn(Albert) (78).
  - e7 = TKK(Albert), dimension 133.
  - The compact real forms are certified exactly.
  - The Z4 quotient is BLOCKED and Z6 is CONDITIONAL on the charge-lattice convention.
- **P7, P8 and P9** were established independently, as finite exact maps and no-go results (see the path status files).
  - **P7 (CDT).** Causal incidence and averaging are not pair morphisms. Time reversal is an automorphism but not kappa. Asynchronous local tripotents work. The f4-invariant action density is certified.
  - **P8 (CST).** The link operator is a homomorphism only when every element has a unique past link. Order automorphisms act as pair automorphisms. The selector is underdetermined.
  - **P9 (CFS).** Embeddings exist but are non-unique. Char-poly invariants agree. Σ|λ| is not a polynomial Jordan invariant. Minimisers are degenerate.
- **3→2.** No map from spatial dimension 3→2 to Jordan rank 3→2 was proved. The bridge is UNDERDETERMINED in P7, P8 and P9.
- **Tests.**
  - Ran: the focused Maven selection (37 tests, 0 failures, 105 s) and a baseline run on `df5d735` (10/10).
  - Not run: the full suite (NOT_RUN_RESOURCE_LIMIT) and CI (CI_NOT_RUN).

## Status counts
| Label | Count |
|---|---|
| PROVEN_AND_IMPLEMENTED | 40 |
| PROVEN_COMPUTER_ASSISTED | 72 |
| PARTIALLY_PROVEN | 23 |
| CONDITIONAL | 2 |
| FALSIFIED | 2 |
| NO_GO_SCOPED | 6 |
| BLOCKED_WITH_EXACT_REASON | 2 |
| UNDERDETERMINED | 9 |
| OPEN | 14 |
| **Total** | **170** |
| Block | Tasks | P&I | PCA | PART | COND | FALS | NO_GO | BLOCKED | UNDET | OPEN |
|---|---|---|---|---|---|---|---|---|---|---|
| A Repository, baseline, path registration | T2791-T2800 | 4 | 5 | 1 | 0 | 0 | 0 | 0 | 0 | 0 |
| B Generic Jordan pair / hermitian triple | T2801-T2835 | 16 | 15 | 4 | 0 | 0 | 0 | 0 | 0 | 0 |
| C Albert algebra, Albert pair, Peirce, 3->2 algebraic candidate | T2836-T2860 | 7 | 14 | 2 | 0 | 1 | 0 | 0 | 1 | 0 |
| D Bi-Cayley pair/triple and maps | T2861-T2895 | 6 | 18 | 4 | 2 | 1 | 1 | 2 | 0 | 1 |
| E TKK, exceptional Lie algebras, invariants | T2896-T2915 | 2 | 8 | 7 | 0 | 0 | 0 | 0 | 0 | 3 |
| F P7 CDT-EJP | T2916-T2930 | 2 | 6 | 1 | 0 | 0 | 2 | 0 | 2 | 2 |
| G P8 CST-EJP | T2931-T2945 | 2 | 2 | 3 | 0 | 0 | 1 | 0 | 2 | 5 |
| H P9 CFS-EJP | T2946-T2960 | 1 | 4 | 1 | 0 | 0 | 2 | 0 | 4 | 3 |
Falsifications: `TASK2791_PLUS_FALSIFICATIONS.json`. Blockers: `TASK2791_PLUS_BLOCKER_REGISTER.json`.

## Strongest exact certificates
1. Albert pair identity: 14,348,907 basis tuples per sign, 0 failures.
2. TKK(Albert): 383,306 Jacobi triples, 0 failures. Killing form rank 133 and rank ≤ 7, so the type is E7 only. The compact form has (79,54).
3. Bi-Cayley → Albert: a hermitian-triple homomorphism on all basis triples, with image exactly W_1/2(E22).
4. Der(Albert) = 52 (lower bound from explicit derivations, upper bound mod p), and the type is F4.
5. The real-form chain on W gives six irreducible sectors with exact U(1) ratios and a cyclic kernel of order 6.

## Algebra vs hypothesis vs interpretation
- **Algebraic facts.** Everything in §Strongest and in `docs/audit/TASK2791_PLUS_MATHEMATICAL_RESULTS.md`.
- **Causal hypotheses (open).**
  - A path-native tripotent selector.
  - A spatial-carrier → Jordan-rank map.
  - An interface/horizon carrier built from the W_1/2 sector.
- **Physical interpretation.** None is drawn.
  - The Standard Model is not derived (SM NOT_DERIVED).
  - Black-hole collapse is not shown to make the bulk 2D.
  - Three families are not obtained from three equivalent tripotents (T2894 NO_GO_SCOPED).

## Three most consequential blockers
1. **S69-B1, global group forms.** Needs exact weights of W under a Cartan subalgebra of so(10)⊕u(1) over Q(i), or explicit Spin(10) central elements. These would certify or refute the Z4 quotient, and fix the Z6 normalisation without a convention.
2. **S69-B2, spatial carrier → Jordan rank.** Needs a structure-preserving map from an independently defined spatial carrier, natural under refinement. Without it, 3→2 stays UNDERDETERMINED.
3. **S69-B3, dynamical tripotent selection.** Every tested invariant is symmetric, and the CFS |λ| term is non-polynomial. A path-native selecting functional is required.

## Files
- **Source.**
  - `groupimp/src/main/java/mathematics/jordan/*` (12 classes).
  - `mathematics/numbers/Bioctonion.java`.
  - `algebra/concrete/ExceptionalJordanPairAlgebra.java` and `CCDRFinitePathSession69Operations.java`.
  - Edits to `ConcreteMathematics.java`, `CCDRFinitePathAlgebra.java` and `DAOModuleFlow.java`.
- **Tests.** `groupimp/src/test/java/mathematics/jordan/`:
  - `JordanPairGenericExactTest`, `AlbertJordanPairExactTest`, `BiCayleyJordanPairExactTest`, `ExceptionalJordanTripleFlowTest` and `Session69CausalPathsTest`;
  - support class `Session69Rows`.
- **Catalogue.** `concrete-catalog.tsv` (+24 lines), `mathematics-coverage.json`, `docs/MATHEMATICS_COVERAGE.md`, `docs/CROSS_DOMAIN_OPERATION_CATALOG.md` and `tools/sync_native_catalog.py` (SESSION69 owner).
- **Docs.**
  - Root: this report, `SESSION69_HANDOFF.md`, `TASK2791_PLUS_TASK_RECORDS.json`, `TASK2791_PLUS_BLOCKER_REGISTER.json` and `TASK2791_PLUS_FALSIFICATIONS.json`.
  - `docs/audit/`: `TASK2791_PLUS_{GAP_MATRIX,MATHEMATICAL_RESULTS,DEPENDENCY_GRAPH,VERIFICATION_SUMMARY}`.
  - Path status: `docs/derivations/{CDT,CST,CFS}_EJP/PATH_STATUS.md`.
  - Evidence: `docs/audit/evidence/session69/`.
- **Removed.** The tracked `pax_global_header`.

## Task ledger
| Task | Status | Statement |
|---|---|---|
| T2791 | PROVEN_COMPUTER_ASSISTED | HEAD df5d735fb81e054723e90ba88fcc8c89f57dddbe ('upd', parent 1f01d25): Session 68 has landed. Tracked pax_global_header reappeared (8th recurrence) and was removed from the index. |
| T2792 | PROVEN_COMPUTER_ASSISTED | T2791-T2960 are unused in source registers, typed graphs, handoffs and reports; no renumbering. |
| T2793 | PROVEN_AND_IMPLEMENTED | Insertion points: new builder ExceptionalJordanPairAlgebra registered in ConcreteMathematics after jordanAlgebras; P7/P8/P9 ops in CCDRFinitePathSession69Operations registered by CCDRFinitePathAlgebra; 16 typed DAOModuleFlow entry points. No new engine/registry. |
| T2794 | PROVEN_COMPUTER_ASSISTED | Audit: Campaign32JordanExactTest (4 tests) and ContinuationIntegrationExactTest (6) test generic Jordan(Q) (dim<=16) and AlbertJordanElement product/norm/adjoint on examples; Jordan(Q) cannot carry the 27-dim Albert algebra, so the pair engine reads AlbertJordanElement#jordan directly. |
| T2795 | PROVEN_AND_IMPLEMENTED | Q(i)=RationalComplex and RationalOctonion exist; no tensor carrier composes them multiplicatively, so a minimal value type Bioctonion (product table read from RationalOctonion) was added. |
| T2796 | PROVEN_COMPUTER_ASSISTED | Real rational Albert: unit and commutativity exhaustive on 27x27 basis pairs; polarised cubic (generic minimal polynomial) identity on 3654 basis triples, 0 failures, degree 3. No sign/parenthesisation defect found in AlbertJordanElement. |
| T2797 | PARTIALLY_PROVEN | The new engine does not use JordanElement.triple; its triple is checked independently by the exhaustive pair identity. JordanElement.triple itself was not re-derived (baseline tests pass). |
| T2798 | PROVEN_COMPUTER_ASSISTED | Baseline on df5d735: mvn -o -B -f groupimp/pom.xml -Dtest=Campaign32JordanExactTest,ContinuationIntegrationExactTest test -> 10 tests, 0 failures/errors/skips, exit 0, 24 s wall; JDK 17.0.21.1, Maven 3.9.11 offline. |
| T2799 | PROVEN_AND_IMPLEMENTED | P7=CDT_EJP, P8=CST_EJP, P9=CFS_EJP under docs/derivations/; ops CCDRFinitePath.{cdt,cst,cfs}-exceptional-jordan-69; evidence docs/audit/evidence/session69; closed status vocabulary. P1-P6 files untouched. |
| T2800 | PROVEN_AND_IMPLEMENTED | Gap matrix written before implementation (existing vs missing machinery, files, expected dimensions, acceptance tests). |
| T2801 | PROVEN_AND_IMPLEMENTED | JordanPairStructure: distinct carriers V+ (nP) and V- (nM), base field Q(i), rational structure tensors per sign, declared basis order. |
| T2802 | PROVEN_AND_IMPLEMENTED | Products typed V_s x V_-s x V_s -> V_s; wrong-sign operands rejected with typed SIGN failures. |
| T2803 | PROVEN_AND_IMPLEMENTED | Exact sparse structure constants over Q (Q-forms) with Q(i) coordinates; complex dimensions are ranks over Q. |
| T2804 | PROVEN_AND_IMPLEMENTED | JordanPairElement: immutable, dimension/sign/pair checks, equals/hashCode, Serializable; from-coordinates/coordinates ops. |
| T2805 | PARTIALLY_PROVEN | Positive triple implemented per sign and exposed through registered D(x,y) (d-operator-realified) and Q_x (quadratic); the framework has no ternary registered operation (n-ary RFC), so {x,y,z} is obtained as D(x,y) applied to z. |
| T2806 | PROVEN_AND_IMPLEMENTED | Negative product stored and checked independently of the positive one (different tensors for bi-Cayley rows/columns). |
| T2807 | PROVEN_COMPUTER_ASSISTED | Outer symmetry on every basis triple of both signs: 432 (M23), 8192 (bi-Cayley), 39366 (Albert). |
| T2808 | PROVEN_AND_IMPLEMENTED | delta(x,y) = (D(x,y), -D(y,x)) on V+ (+) V-; sign convention fixed in the linear identity. |
| T2809 | PROVEN_COMPUTER_ASSISTED | Pair identity {a,b,{c,d,e}}-{c,d,{a,b,e}} = {{a,b,c},d,e}-{c,{b,a,d},e} on every basis 5-tuple per sign: 7776 (M23), 1,048,576 (bi-Cayley), 14,348,907 (Albert), 0 failures. Multilinearity makes the basis certificate complete. |
| T2810 | PROVEN_COMPUTER_ASSISTED | Quadratic identities JP2 and JP3 hold exactly on mixed Gaussian-rational elements of the control pair, both signs; the linear identity is the standard 5-linear Jordan pair identity (Loos), equivalent to JP1-JP3 in characteristic 0. |
| T2811 | PROVEN_AND_IMPLEMENTED | Inner derivations as exact block matrices; dim inn = 12 (M23), 46 (bi-Cayley), 79 (Albert). |
| T2812 | PROVEN_COMPUTER_ASSISTED | The verified linear identity is literally 'delta(a,b) is a derivation of both products' on basis inputs; exhaustive for all three carriers. |
| T2813 | PROVEN_COMPUTER_ASSISTED | inn is closed under commutators: ExactLieAlgebra built from the operator span; Jacobi 15180 (bi-Cayley inn) and 79079 (Albert inn) basis triples, 0 failures. |
| T2814 | PROVEN_COMPUTER_ASSISTED | The commutator identity [delta(a,b),delta(c,d)] = delta(delta(a,b)c,d) - delta(c,delta(b,a)d) is the same linear identity; covered by the exhaustive check. |
| T2815 | PROVEN_COMPUTER_ASSISTED | inn is defined as the faithful operator image (kernel 0 by construction); centre dimension 1 (the grading element) for bi-Cayley and Albert. |
| T2816 | PROVEN_AND_IMPLEMENTED | Pair morphisms (f+,f-) with exact defect count: identity and (2,1/2) are automorphisms, (2,1) is not. |
| T2817 | PROVEN_AND_IMPLEMENTED | Opposite pair V^op=(V-,V+); (V^op)^op = V; for M_{2,3} the sign swap is an isomorphism V -> V^op via transposition, and V^op equals M_{3,2}. |
| T2818 | PROVEN_AND_IMPLEMENTED | kappa_s(x)=K_s conj(x) antilinear exchange; kappa^2=1 for all three carriers; typed KAPPA_INVOLUTION failure otherwise. |
| T2819 | PROVEN_COMPUTER_ASSISTED | kappa preserves both products on every basis triple (0 defects); hermitian triple is linear in outer slots and antilinear in the middle slot (tested). |
| T2820 | PROVEN_COMPUTER_ASSISTED | Hermitian triple identity: exhaustive on M23 (7776 tuples), deterministic sample on bi-Cayley (19,785 tuples), 0 failures; in general it follows from the pair identity plus kappa compatibility (proof in the results document). |
| T2821 | PARTIALLY_PROVEN | Pair -> hermitian triple on W=V- implemented; the reverse construction (W, conj W) -> pair is not implemented as an operation. |
| T2822 | PROVEN_AND_IMPLEMENTED | Q_x returned as matrix M with Q_x(y)=M conj(y); antilinearity Q_x(iy)=-iQ_x(y) tested. |
| T2823 | PROVEN_COMPUTER_ASSISTED | D(x,y) and self-adjointness defects relative to the trace form; the compact inner algebra k is skew-Hermitian (bi-Cayley). |
| T2824 | PROVEN_COMPUTER_ASSISTED | <x/y>=Tr D(x,y) Hermitian for all three carriers. |
| T2825 | PROVEN_AND_IMPLEMENTED | Positivity by exact symmetric Gaussian elimination on the realified Gram matrix (all pivots >0): 12, 32 and 54 real coordinates; no floating point. |
| T2826 | PROVEN_AND_IMPLEMENTED | Exact kernels, images, complements and projectors over Q and Q(i) (RationalEchelon, Qi), returning projector-defect certificates. |
| T2827 | PROVEN_AND_IMPLEMENTED | Tripotent [e,e,e]=e and real idempotent e o e = e are separate operations; -E00 is a tripotent but not an idempotent; iE00 is a tripotent and is rejected by the real test with SCALAR_FIELD. |
| T2828 | PARTIALLY_PROVEN | Orthogonality via D(e,f)=0 and colinearity via mutual Peirce-1/2 membership implemented and tested; the partial order of tripotents is not implemented. |
| T2829 | PROVEN_COMPUTER_ASSISTED | Maximal orthogonal frames: Albert E00,E11,E22 rank 3; bi-Cayley (u,0),(u*,0) rank 2 (P0 of the frame sum = 0). |
| T2830 | PROVEN_COMPUTER_ASSISTED | For every tested tripotent the projectors built from D(e,e) are complete orthogonal idempotents (projector defects 0), i.e. D(e,e) is annihilated by t(t-1/2)(t-1). |
| T2831 | PROVEN_COMPUTER_ASSISTED | P1=Q^2, P1/2=2(D-Q^2), P0=1-2D+Q^2: idempotent, orthogonal, complete; dims Albert 1/16/10, bi-Cayley minimal 1/10/5, bi-Cayley (1,0) 8/8/0. |
| T2832 | PROVEN_COMPUTER_ASSISTED | Peirce multiplication rules on all basis-sector triples: 0 defects (Albert E00, bi-Cayley minimal tripotents). |
| T2833 | PARTIALLY_PROVEN | Peirce projectors are self-adjoint for the trace form (Albert E00, bi-Cayley (u,0)); compatibility with morphisms and inner derivations not separately certified. |
| T2834 | PROVEN_AND_IMPLEMENTED | Matrix control pair M_{p,q}(Q(i)) (p*q<=36) validated with all axioms; TKK(M23) has dim 24 and compact form (10,14). |
| T2835 | PROVEN_AND_IMPLEMENTED | Typed failures: DIMENSION, SCALAR_FIELD, SIGN, OUTER_SYMMETRY, PAIR_IDENTITY, KAPPA_INVOLUTION, NOT_TRIPOTENT, NOT_POSITIVE, each tested. |
| T2836 | PROVEN_AND_IMPLEMENTED | Existing AlbertJordanAlgebra interface and coordinate order unchanged; ContinuationIntegrationExactTest passes. |
| T2837 | PARTIALLY_PROVEN | Unit, commutativity (all basis pairs) and the cubic identity (3654 triples) checked exactly; the full Jordan identity, trace form and adjoint were not re-exhausted on all basis tuples in this session. |
| T2838 | PROVEN_AND_IMPLEMENTED | h3(O_C) realised as Q(i) coordinates on the rational Albert structure tensors (27 x 27 x 27 read from AlbertJordanElement). |
| T2839 | PROVEN_AND_IMPLEMENTED | 27 complex coordinates, 54 rational real coordinates (realified Gram 54x54); kept separate in APIs. |
| T2840 | PROVEN_AND_IMPLEMENTED | Bioctonion: pairwise product, complex, octonionic and combined (dagger) conjugations as distinct operations. |
| T2841 | PROVEN_COMPUTER_ASSISTED | Associator alternating on all 512 basis triples; 168 nonzero associators (witnesses). |
| T2842 | PROVEN_AND_IMPLEMENTED | Complex-bilinear norm and trace; norm multiplicative on test elements; (1+ie1)/2 is isotropic, so the bilinear norm is not a positive Hermitian norm. |
| T2843 | PROVEN_COMPUTER_ASSISTED | dagger = octonionic + complex conjugation (+transpose on matrices); kappa on h3(O_C) is involutive and preserves the triple (0 defects). |
| T2844 | FALSIFIED | The paper's literal matrix display 1/2(x(yz)+z(yx)) on M3(O) is not Hermitian-valued on 1512 of 10206 basis triples (witness (4,5,15)); whenever Hermitian it agrees with the Jordan triple (0 differ). The Jordan-triple form is used. |
| T2845 | PROVEN_COMPUTER_ASSISTED | Albert pair: dims 27/27, outer symmetry 39366, pair identity 14,348,907 basis tuples per sign, 0 failures. |
| T2846 | PROVEN_COMPUTER_ASSISTED | Albert hermitian triple: kappa compatibility 0 defects on all basis triples; triple identity follows from the pair identity + kappa (proof); not separately exhausted. |
| T2847 | PROVEN_COMPUTER_ASSISTED | Trace form Hermitian and positive definite on the 54-dim realification (exact pivots; reproducible via realGram + positiveDefinite). |
| T2848 | PROVEN_AND_IMPLEMENTED | E00 checked as tripotent in h3(O_C) and as idempotent in H3(O_Q) by separate operations. |
| T2849 | PROVEN_COMPUTER_ASSISTED | Real Peirce of E00: eigenspaces 0, 1/2, 1 of L_e with dims 10, 16, 1; minimal polynomial t(t-1/2)(t-1) holds. |
| T2850 | PROVEN_COMPUTER_ASSISTED | Complex triple Peirce of E00: 1/16/10 with exact projectors (defects 0). |
| T2851 | PROVEN_COMPUTER_ASSISTED | Peirce-0 corner: closed under the product (55 basis pairs), generic degree 2, i.e. rank 2 (H2(O_Q) in coordinates); complex: E11,E22 frame of rank 2. |
| T2852 | PROVEN_COMPUTER_ASSISTED | Image of the bi-Cayley carrier = W_1/2(E22) (16 of 16); induced product is the bi-Cayley triple (homomorphism certificate). |
| T2853 | PROVEN_COMPUTER_ASSISTED | Injective hermitian-triple homomorphism bi-Cayley -> Albert (A02=x0, A12=x1): 2176 basis triples (outer symmetry reduced), 0 defects. |
| T2854 | PARTIALLY_PROVEN | The inverse is coordinate extraction from W_1/2(E22); image equality certified, but the two compositions were not tested as separate operations. |
| T2855 | PROVEN_COMPUTER_ASSISTED | All Peirce rules among 1, 1/2, 0 sectors of E00: 0 defects. |
| T2856 | PROVEN_COMPUTER_ASSISTED | Jordan rank 3 (Albert) -> rank 2 (Peirce-0 corner) with the 16-dim bi-Cayley interface. Jordan-rank result only; no spatial meaning. |
| T2857 | PROVEN_COMPUTER_ASSISTED | Real H3(O_Q) (10,16,1) and complex h3(O_C) (1,16,10 as P1,P1/2,P0) have equal dimensions; base extension adds phase tripotents (iE00 is a tripotent, not an idempotent). |
| T2858 | UNDERDETERMINED | SpatialDimensionBridge contract documented: requires an independent spatial carrier and a proved structure-preserving map to Jordan rank; none exists, so the answer is UNDERDETERMINED (CDT row 2926 shows Jordan rank 3 for slice dimensions 1, 2, 3). |
| T2859 | PROVEN_COMPUTER_ASSISTED | Der(Albert) = 52: inner derivations [L_a,L_b] span 52 with 0 derivation defects, mod-p upper bound 52; Killing nondegenerate, rank <= 4, only F4 fits. Distinct from the structure algebra (79). |
| T2860 | PROVEN_AND_IMPLEMENTED | AlbertJordanPairExactTest (8 tests) through registered operations and DAOModuleFlow. |
| T2861 | PROVEN_AND_IMPLEMENTED | V+ = M_{1,2}(O_C): 16 complex / 32 real coordinates. |
| T2862 | PROVEN_AND_IMPLEMENTED | V- = M_{2,1}(O_C): separate carrier, 16 complex / 32 real. |
| T2863 | FALSIFIED | The literal parenthesisation x(yz) of 1/2(x(yz)+z(yx)) (y z read as a 2x2 octonion matrix) violates the pair identity: 245,952 failures (V-, witness (-1,0,1,0,2,12)) and 100,800 (V+); kappa defects 1344; kept as a regression counterexample. |
| T2864 | PROVEN_COMPUTER_ASSISTED | Corrected products 1/2((xy)z+(zy)x) (inner product first, a scalar in O_C) for both signs, stored independently; exhaustive identity holds. |
| T2865 | PROVEN_AND_IMPLEMENTED | Only nested pairwise O_C products are used; no reassociation or inverses; the literal/corrected difference is exactly the non-associativity witness. |
| T2866 | PROVEN_COMPUTER_ASSISTED | Trilinear by construction (tensors); outer symmetry on 8192 basis triples. |
| T2867 | PROVEN_AND_IMPLEMENTED | kappa = row-column dagger (octonionic + complex conjugation), distinct from complex conjugation alone. |
| T2868 | PROVEN_COMPUTER_ASSISTED | kappa^2=1 and kappa compatibility on all basis triples (0 defects). |
| T2869 | PROVEN_COMPUTER_ASSISTED | Hermitian triple on W=M_{2,1}(O_C) from the pair: [x,y,z]={x,kappa y,z}_-. |
| T2870 | PROVEN_COMPUTER_ASSISTED | Pair identity 1,048,576 basis tuples per sign + hermitian identity sample 19,785, 0 failures. |
| T2871 | PROVEN_COMPUTER_ASSISTED | Trace form Hermitian and positive definite on the 32-dim realification (exact pivots). |
| T2872 | PROVEN_AND_IMPLEMENTED | Q_x (antilinear matrix), D(x,y) and delta implemented with linear/antilinear typing. |
| T2873 | PROVEN_COMPUTER_ASSISTED | inn(bi-Cayley): dim 46, grading element inner, Jacobi 15180/0, centre 1, derived 45, Killing rank 45. |
| T2874 | PROVEN_COMPUTER_ASSISTED | Derived algebra: Killing nondegenerate, rank <= 5, only D5 fits (native RootSystem enumeration); so(10) = traceless part, 45, D5. Lie-algebra level over C. |
| T2875 | PROVEN_COMPUTER_ASSISTED | Compact real form via the rational involution Theta: E+ 36, E- 10, involutive automorphism, negative definite -> so(10) + u(1). |
| T2876 | PROVEN_COMPUTER_ASSISTED | Real k (46) has complex rank 46, is skew-Hermitian for the positive form and compact; orbit tangent of (u,0) has dim 21. |
| T2877 | PROVEN_COMPUTER_ASSISTED | W is so(10)-irreducible (sector graph connected 6/6, g'' sectors pairwise non-isomorphic) and D5 has exactly two 16-dim irreps (half-spins): W is a half-spin module. Equivalent exact representation = the action matrices; explicit Clifford generators not built. |
| T2878 | PARTIALLY_PROVEN | Lie-algebra action faithful (so(10) simple, action nonzero; k has complex rank 46). Group-level kernel not computed. |
| T2879 | CONDITIONAL | U(1) eigenvalue ratios on the six sectors are exact (-1/2, 1/3, -2/3, 1/6, 1, 0 after normalising); the overall normalisation is fixed only by the primitive integer charge-lattice convention. |
| T2880 | BLOCKED_WITH_EXACT_REASON | Needs an explicit Cartan subalgebra and weight decomposition of W under so(10)+u(1) over Q(i) (or explicit Spin(10) central elements); not implemented. Lie algebra alone does not fix the global group. |
| T2881 | BLOCKED_WITH_EXACT_REASON | Z4 quotient not certified (depends on T2880); global form unresolved. The paper's eq. (70) Z4 vs eq. (73) Z2 normalisations are inconsistent. |
| T2882 | PARTIALLY_PROVEN | Four minimal tripotents (u,0),(0,u),(u*,0),(0,u*) have identical Peirce data 1/10/5; orbit tangent dim 21 (stabiliser 25). Full classification up to the group not certified. |
| T2883 | PROVEN_COMPUTER_ASSISTED | Peirce projectors of (u,0): defects 0, rules 0, dims 1/10/5. |
| T2884 | PROVEN_COMPUTER_ASSISTED | Peirce-1 space of each minimal tripotent has dim 1 (minimal criterion). |
| T2885 | PROVEN_COMPUTER_ASSISTED | (u,0) and (0,u) are colinear: each lies in the other's Peirce-1/2 space (exact), and they are not orthogonal. |
| T2886 | PROVEN_COMPUTER_ASSISTED | Common subtriple W_1/2(e1) n W_1/2(e2) has dim 6 (sector (1,1)); closed under the triple by the two exact Peirce-rule certificates. |
| T2887 | OPEN | An explicit isomorphism of the 6-dim subtriple with M_{3,2}(C) preserving the triple product was not constructed (dimension matches). |
| T2888 | PARTIALLY_PROVEN | The joint stabiliser g'' (dim 12) has derived algebra 11 = ideals 8 + 3 (su3 + su2) and centre 1; its identification with inn of the 6-dim subtriple was not computed directly. |
| T2889 | CONDITIONAL | Kernel of SU(3)xSU(2)xU(1) on W by exact enumeration of sector data: order 6, cyclic (Z6), conditional on the primitive integer charge lattice. |
| T2890 | PROVEN_COMPUTER_ASSISTED | W splits into 6 g''-invariant sectors (dims 2,3,3,6,1,1); Hom matrix = identity (pairwise non-isomorphic, irreducible). |
| T2891 | PROVEN_COMPUTER_ASSISTED | Sector data (triality, doublet, 6Y): (0,1,-3), (2,0,2), (2,0,-4), (1,1,1), (0,0,6), (0,0,0): the representation content of one generation including a singlet. Representation-theory check only; no physical derivation. |
| T2892 | PROVEN_COMPUTER_ASSISTED | Conjugate sectors from the action: 3-dim sectors are 3-bar relative to the 6-dim sector (same-Hom 0, dual-Hom 2); charges from eigenvalues of the explicit action. |
| T2893 | PARTIALLY_PROVEN | E00, E11, E22 have identical Peirce/frame invariants; an explicit automorphism permuting them was not constructed. Equivalence would not derive three generations. |
| T2894 | NO_GO_SCOPED | No computed invariant (Peirce dimensions, frame data, trace/norm values, order-invariant labels) distinguishes the three diagonal tripotents or the flags: symmetry obstruction to a dynamical three-family selection within these invariants. |
| T2895 | PROVEN_AND_IMPLEMENTED | BiCayleyJordanPairExactTest (6) and ExceptionalJordanTripleFlowTest (3) call registered operations through typed flows. |
| T2896 | PROVEN_AND_IMPLEMENTED | Generic TKK V- + inn + V+ with exact bracket dispatch and grading element. |
| T2897 | PROVEN_COMPUTER_ASSISTED | Jacobi on all basis triples: 2024 (M23), 76076 (bi-Cayley), 383,306 (Albert), 0 failures; grading eigenvalues -1,0,1 verified. |
| T2898 | PROVEN_COMPUTER_ASSISTED | TKK(bi-Cayley) = 16+46+16 = 78, Killing nondegenerate, rank <= 6 -> {B6, C6, E6}; B6/C6 excluded because so(10) inside has a 16-dim constituent while their natural representations restrict to 1s and 10s (10x10 = 1+45+54). E6 at the Lie-algebra level; no explicit root-space basis exported. |
| T2899 | PROVEN_COMPUTER_ASSISTED | TKK(Albert) = 27+79+27 = 133, Jacobi 383,306/0, Killing rank 133, rank <= 7 -> E7 only. |
| T2900 | PROVEN_COMPUTER_ASSISTED | Compact real forms from the hermitian involution (s=-1): (E+,E-) = (52,26) for e6, (79,54) for e7, (10,14) for the control; s=+1 not compact. |
| T2901 | PROVEN_COMPUTER_ASSISTED | f4 = Der(Albert) (52) and str = inn(Albert pair) = e6 + C (79) are distinct; e6 confirmed by irreducibility of the 27 (commutant 1) and absence of 27-dim B6/C6 irreps. |
| T2902 | PARTIALLY_PROVEN | Native RootSystem reused for type enumeration and Weyl dimensions; explicit Cartan/root data of the constructed algebras not extracted. |
| T2903 | PROVEN_COMPUTER_ASSISTED | Independent constructions give 45, 46, 78, 133, 52. |
| T2904 | PARTIALLY_PROVEN | Trace forms Hermitian; trace and cubic norm invariant under all 52 f4 derivations; quartic invariant on the 56 not implemented. |
| T2905 | OPEN | Structure-group covariance of norm and adjoint not tested. |
| T2906 | PARTIALLY_PROVEN | Bi-Cayley trace form is positive and the compact generators are skew-Hermitian for it; the normalisation factor relative to the standard O_C^2 Hermitian product was not exported in tests. |
| T2907 | PARTIALLY_PROVEN | D5: 10x10 = 1+45+54 by Weyl dimensions; End(W) decomposition not computed. |
| T2908 | PARTIALLY_PROVEN | Commutant of str(Albert) on 27 is 1-dim (mod-p upper bound + identity); on W the so(10) commutant is scalar by irreducibility; Peirce subspaces not done. |
| T2909 | OPEN | Invariant complex/real structures on W not analysed. |
| T2910 | OPEN | Representation traces not computed in this session. |
| T2911 | PROVEN_COMPUTER_ASSISTED | Nested flag in h3(O_C): 27 -> W_1/2(E22) 16 -> 10 -> 6 (complex dims), with explicit Peirce maps. |
| T2912 | PARTIALLY_PROVEN | Dimensions and stabilisers along Albert (79) -> bi-Cayley (46) -> g' (25) -> g'' (12) computed; g'' inside so(10) (12/12); not every embedding exported as a map. |
| T2913 | PARTIALLY_PROVEN | Stabilisers g', g'' computed from linear equations; reconciliation with root-system subalgebra tables not done. |
| T2914 | PROVEN_COMPUTER_ASSISTED | Obstruction search: no non-positive form, no unexpected centre, faithful actions, embeddings preserve products; found two FALSIFIED literal formulas (T2844, T2863) and an unresolved global quotient (T2881). |
| T2915 | PROVEN_AND_IMPLEMENTED | Dependency graph published with theorem vs code dependencies; unproved arrows marked OPEN/UNDERDETERMINED. |
| T2916 | PROVEN_AND_IMPLEMENTED | P7 fibre: Albert pair per CDT vertex ([3,2]: 6 vertices, 162 complex dims), defined separately from the shared algebra. |
| T2917 | PROVEN_COMPUTER_ASSISTED | Vertex -> section map; section pair is a direct product (identity 1024 tuples on the control fibre, 0 failures); refinement pullback is a homomorphism. Scope: small triangulations. |
| T2918 | NO_GO_SCOPED | Forward causal incidence is neither a pair homomorphism (24 defects) nor a derivation (32). |
| T2919 | PROVEN_COMPUTER_ASSISTED | Time reversal induces a linear vertex-permutation automorphism (0 defects), not kappa (antilinear exchange) and not an anti-isomorphism; it is not a derivation (18 defects). |
| T2920 | NO_GO_SCOPED | The averaging transfer fails product preservation on 32/32 tested triples; Hermitian form, Peirce filtration and inner derivations not separately reported. |
| T2921 | OPEN | No CDT-derived chi_D^sat candidate constructed. |
| T2922 | OPEN | No variational tripotent selector derived from the CDT action. |
| T2923 | PROVEN_COMPUTER_ASSISTED | Asynchronous local selection: different E_kk at 5 of 6 vertices form a tripotent of the section triple with Peirce dims 5/80/77; no global flag needed. |
| T2924 | PROVEN_COMPUTER_ASSISTED | Each selected vertex carries the Albert split 1/16/10 (5x1, 5x16, 5x10+27). |
| T2925 | UNDERDETERMINED | No structure-preserving map from the spatial slice to Jordan rank/Peirce sectors; missing: a spatial carrier with a Jordan structure. |
| T2926 | UNDERDETERMINED | Slice dims 1, 2, 3 (vertices 2, 4, 8): fibre Jordan rank 3 throughout, section ranks 6, 12, 24; spatial dimension, Jordan rank and Peirce dimension are distinct outputs. |
| T2927 | PARTIALLY_PROVEN | Interface candidate: the per-vertex W_1/2 (bi-Cayley) sector with its induced triple (T2852-T2853); boundary incidence compatibility not tested. |
| T2928 | PROVEN_COMPUTER_ASSISTED | Refinement: pullback commutes (0 defects); midpoint averaging defect 16 (quantified). |
| T2929 | PROVEN_COMPUTER_ASSISTED | Action density from trace and cubic norm is invariant under all 52 f4 derivations (0, 0); coefficients symbolic. |
| T2930 | PROVEN_AND_IMPLEMENTED | P7 test and flow: CDT input -> Albert sections -> transfer -> Peirce/selector via CCDRFinitePath.cdt-exceptional-jordan-69. |
| T2931 | PROVEN_AND_IMPLEMENTED | P8 fibre over finite posets (chain4, diamond, antichain3), separate prefix. |
| T2932 | PARTIALLY_PROVEN | Elements -> sections and induced-subposet restriction implemented; Alexandrov-interval operators not implemented separately. |
| T2933 | NO_GO_SCOPED | Link operator is a pair homomorphism exactly when each element has at most one past link (chain: 0 defects; diamond: 6); causal matrix never (30, 24); neither is a derivation. |
| T2934 | PARTIALLY_PROVEN | Causal matrix support = strict order (exact); the causal matrix is not symmetric, hence not self-adjoint; retarded Green operator not implemented. |
| T2935 | PROVEN_COMPUTER_ASSISTED | Order automorphisms (1, 2, 6) induce pair automorphisms (0 defects); faithful on the tested posets. |
| T2936 | PROVEN_COMPUTER_ASSISTED | Restriction to an induced subposet is a pair homomorphism (0 defects). |
| T2937 | PARTIALLY_PROVEN | Order-invariant local labels (past cardinality) available as selector inputs; no continuum dimension estimator used. |
| T2938 | OPEN | No CST saturation functional constructed. |
| T2939 | UNDERDETERMINED | Two distinct Aut-invariant selections (all E00, all E11) exist on each poset: order-naturality does not select a tripotent. |
| T2940 | OPEN | Overlapping-interval asynchronous selection not tested. |
| T2941 | UNDERDETERMINED | Ordering fractions 1, 5/6, 0 vs Jordan rank 3 in all cases: no map from order geometry to Jordan rank. |
| T2942 | OPEN | CST interface from the Peirce-1/2 sector not constructed. |
| T2943 | OPEN | Refinement/sprinkling stability not tested. |
| T2944 | OPEN | No explicit structure-preserving CST <-> CDT map; no comparison made. |
| T2945 | PROVEN_AND_IMPLEMENTED | P8 test and flow via CCDRFinitePath.cst-exceptional-jordan-69. |
| T2946 | PARTIALLY_PROVEN | P9 input type: finite Hermitian 3x3 observables over Q(i) as CFS-local data; a full audit of the existing CFS carriers for P9 was not written. |
| T2947 | PROVEN_COMPUTER_ASSISTED | Jordan product A o B on H3(C) observables; the two embeddings into H3(O) are Jordan homomorphisms (0 defects). |
| T2948 | PROVEN_COMPUTER_ASSISTED | Structure-preserving maps H3(C) -> H3(O) exist (R-linear Jordan homomorphisms through a unit e_k). |
| T2949 | UNDERDETERMINED | The map is not fixed by the CFS data: units e1 and e2 give different images on 3 basis elements (S^6 of choices). |
| T2950 | PROVEN_COMPUTER_ASSISTED | Characteristic polynomial: S on 45 pairs and det = N on 165 triples agree; sum lambda_i^2 = T(U_x y, y) (-11 = -11). |
| T2951 | NO_GO_SCOPED | sum /lambda/ (the CFS Lagrangian ingredient) is not a polynomial Jordan invariant: f(-1)=3 vs degree<=4 interpolation 1. Scope: the 3x3 model. |
| T2952 | OPEN | First variation not derived. |
| T2953 | UNDERDETERMINED | On idempotents the pair functional is degenerate: S(E00,E11)=S(E00,E22)=0, S(E00,E00)=1, S(E00,p)=1/4: no tripotent selection. |
| T2954 | OPEN | Compatibility of minimisers with positivity/compact algebra not tested. |
| T2955 | NO_GO_SCOPED | L_x are not derivations (313 defects); commutators [L_x,L_y] are (0 defects): only inner derivations arise. |
| T2956 | OPEN | No CFS-native saturation functional constructed. |
| T2957 | UNDERDETERMINED | Operator rank drop 3 -> 2 on the Peirce-0 corner exists; no map from a CFS spatial carrier. |
| T2958 | UNDERDETERMINED | The finite models represent operator rank only; neither a 2D boundary observable nor a 2D bulk carrier is represented. |
| T2959 | PROVEN_COMPUTER_ASSISTED | Witnesses recorded: non-unique causal-to-Jordan maps (T2949) and degenerate minimisers (T2953). |
| T2960 | PROVEN_AND_IMPLEMENTED | P9 test and flow via CCDRFinitePath.cfs-exceptional-jordan-69. |
