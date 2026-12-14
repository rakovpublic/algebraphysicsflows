# Mathematical verification ledger

## Current session 15 — Tasks116, 119–122 — input c094ed4, 2026-12-08

| ID | Exact question and assumptions | Proof / independent executable evidence | Status and limit |
|---|---|---|---|
| M-T116-1 | Second-order (σ-term) form on the critical cone at the nine-frame M0=P_V/9 | exact block LDLᵀ in Java (`dixonNineFrameSecondOrderCertificate`) and Python (`test_task119_plus_independent`) | PROVED PSD, rank 526, nullity 13 (not strict) |
| M-T116-2 | Are the 13 first-order directions frame curves? | exact Clifford/orthogonality equations per basis direction | PROVED: 13 exact great circles; span ker h |
| M-T116-3 | Product parametrisation by exp of generators | numerical composition residual ≈1 | FALSE (counterexample); manifold structure OPEN |
| M-T119-1 | Local (range ≤1) involutions anticommuting with D_K=d+dᵀ on native strips | exact null spaces (Java+Python), X²-identity | PROVED only ±Γ (staggered ε) on 5 strips; general strips need Δ|C0,Δ|C2≠0 |
| M-T119-2 | Index of any involution anticommuting with self-adjoint D | spectral pairing | PROVED Ind=tr Γ′ (any finite complex) |
| M-T120-1 | Complex structures in the pencil L_x+R_y on O(ℚ) | exact proof + Java + own Cayley–Dickson in Python | PROVED two S⁶ families, exchanged by conjugation; no unique selector |
| M-T121-1 | E[χ²] for random 2D orders | generating function proof; exhaustive N≤9 (Python), N≤6 via native orders (Java) | PROVED exact |
| M-T121-2 | Asymptotics / self-averaging | pole + cut analysis, Szegő bound; numerics N≤1280 | PROVED Var→∞, not self-averaging |
| M-T122-1 | Is the triple-trace order parameter informative? | x↔z relabelling | PROVED ≡0 for all measures |
| M-T122-2 | Chiral global minimisers, n=1, B_min≤C<7T⁴/(12V²) | boundedness theorem + exact 9-atom design + exact O(3) search | PROVED exist; set convex & conjugation-invariant ⇒ no energetic SSB |
| M-P-1 | Pachner-invariant fibres in dimension d | f-vector deltas (closed form d≤7), sphere check d≤12, Dehn–Sommerville | PROVED Ind=χ(M)m₀ on closed PL manifolds |

## Historical tasks 114–118 (committed as c094ed4) — input d4fa528c, 2026-12-08

| ID | Exact question and assumptions | Proof / independent executable evidence | Status and limit |
|---|---|---|---|
| M-T114-1 | Can transport change the parity index of a Gamma-odd D? | rank–nullity; `Task114To118IndexMirrorExactTest`; random O(8) transports in `test_task114_independent.py` | PROVED (any finite complex, any transport) |
| M-T114-2 | Isotypic index with on-site compact symmetry | Schur + rank–nullity over End_G(pi) | PROVED; Ind=chi[W] for uniform fibre |
| M-T114-3 | Native non-flat colour transport kernels | exact Cayley transforms, d1d0!=0, sector kernels | PROVED on listed strips (finite exact) |
| M-T114-4 | SM virtual index from uniform fibre | mixed signs vs chi[W] | PROVED under Dirac convention; escape routes OPEN |
| M-T115-1 | Degree-dependent fibre index on CDT strips | 3F=2E-E_bd identity; Java + Python | PROVED; refinement-stable iff uniform |
| M-T117-1 | Sphere orders | join of S^0; exact Betti Java + Python | PROVED |
| M-T117-2 | E[chi] of random 2D orders | linearity of expectation; exhaustive N<=6 Java + Python | PROVED |
| M-T117-3 | Fluctuations of chi | seeded sampling, mod-p ranks | NUMERICAL only |
| M-T118-1 | CFS conjugation symmetry | spectrum argument; n=1 exact certificate; numpy random control | PROVED (general n); orientation unselected |

## Historical tasks 108–113 — input a4642d09, 2026-12-08

| ID | Exact question and assumptions | Proof / independent executable evidence | Status and limit |
|---|---|---|---|
| M-T108-1 | Does Q>=4/9 hold for self-adjoint Dixon moments? | SOS Q=4tr(M²)+R; tr(M²)>=1/r; `Task109To112DixonExactTest`, `test_task108_independent.py` | PROVED for rank<=9; unrestricted OPEN (certified >=1/16) |
| M-T109-1 | Penalised optimum on rank<=9 | Q>=4τ²/r Cauchy–Schwarz; nucleus-conjugation family attains | PROVED on rank<=9 |
| M-T111-1 | Can a tenth operator extend the old nine? | odd volume ±I forces X=0 | PROVED; different Cl(10)/Cl(11) frames exist (exact) |
| M-T112-1 | Global group of (V9,R_e4) centraliser | kernel Z6, normaliser witness w | PROVED conditional on supplied pair |
| M-T113-1 | Chirality of symmetries commuting with odd D | D: E+_λ→E−_λ intertwines; `Task113ChiralKernelAndKktExactTest` | PROVED (general finite lemma) |
| M-T113-2 | Native CDT kernel parities (flat octonion fibre) | Betti ranks, exact graded commutant; independent formula check in `test_task113_independent.py` | PROVED on tested disks/cylinders; 2D corollary by topology |
| M-T113-3 | Cell-local colour/J symmetries of D⊗I | constancy on connected support | PROVED (flat links) |
| M-T113-4 | Order-complex homology of CST orders | `FiniteCausalSet.orderComplexBettiNumbers`, independent Python | PROVED for listed orders; cone ⇒ contractible |
| M-T113-5 | KKT at nine-frame for all ranks | Z diagonal, exact spectrum, ZM0=0, ker Z=V; Java + Python integer/Fraction | PROVED (first order only) |
| M-T113-6 | Local minimality across ranks | 13 exact first-order deformations; numerical Hessian+σ PSD, kernel 13; numerical integration | NUMERICAL (Morse–Bott); exact local theorem OPEN |

## Historical tasks 100–102 — input 413c5a38, 2026-12-08

| ID | Exact question and assumptions | Proof / independent executable evidence | Status and limit |
|---|---|---|---|
| M-T100-1 | Is the native crossed-product \(*\) on the actual 128-real Dixon/Z2 carrier and the octonion conjugation anti-multiplicative, isometric and the adjoint of left multiplication? | `Task100HermitianSelectorExactTest` checks all 64 complex basis vectors and all \(64^2\) products, plus \(L_x^{\mathsf T}=L_{x^*}\); `tools/test_task100_independent.py` rebuilds the Cayley–Dickson carrier and repeats the checks with exact fractions | PROVED for the native structure constants; IMPLEMENTED; focused TESTED. Not a physical selection theorem. |
| M-T100-2 | Does \(x^*=\pm x\) and \(x^2=0\) force \(x=0\) on the native carrier? | Adjoint identity plus positive definiteness: \(\langle x,x\rangle=\langle1,x^*x\rangle=0\). Exact Task099 nilpotent has both defects \(2\) and is neither self-adjoint nor anti-self-adjoint | PROVED P4; finite controls TESTED. Uses no associativity. |
| M-T100-3 | On the compact self-adjoint or anti-self-adjoint unit fibre, is the centred anticommutator energy uniformly positive? | Lemma 100.2 excludes a zero measure; compactness of the probability-measure space and continuity of the energy give an attained positive minimum. DA/O exact gaps \(m_+=4\), \(m_-=4/7\); Dixon \(0<m_+\le4/3\) | PROVED P3/P4 on the restricted domain; exact Dixon value OPEN. The hard self-adjoint restriction is not physically justified. |
| M-T101-1 | Is every antisymmetric chiral intersection form on an odd number of active simple factors singular? | \(\det Q=\det(-Q)=(-1)^n\det Q\); even rank; odd nullity. Actual A5 rank4/nullity1; actual A6 det1/rank6/Pfaffian \(-1\) | PROVED P4; finite controls TESTED. Does not select a physical factor set or repair the five-factor form. |
| M-T102-1 | What are the exact ranks of all principal subforms of the supplied A6 intersection? | `Task102FactorSubsetParityExactTest` and `tools/test_task102_independent.py` enumerate all 63 subsets with exact rational arithmetic: size1 \(0:6\); size2 \(0:8,2:7\); size3 \(0:3,2:17\); size4 \(2:9,4:6\); size5 \(4:6\); size6 \(6:1\) | P2/P5 exact finite computation on the supplied descriptor only. Nondegenerate subsets: seven edges, six quartets, full set. No physical selection. |

## Current task CFS-BOUNDARY-054 — input6c307832, 2026-12-07

| ID | Exact question and assumptions | Proof / independent executable evidence | Status and limit |
|---|---|---|---|
| M-CFS-7 | Right affine n=1 real-symmetric2x2 germs, nonnegative weights and det<=0; all pair discriminants including zero | Leading-nonzero-coefficient sign proof; native Polynomial composition; seven native evaluations per certified rational interval, legacy agreement, independent one-sided Fraction interpolation | PROVED formula; IMPLEMENTED; focused TESTED. Affine germs are not every curved feasible variation. |
| M-CFS-8 | Is this entire affine germ locally V/Trace/B-feasible? | All polynomial coefficients checked; exact second-order boundedness and mixed-trace counterexamples falsify first-order-only feasibility | PROVED decision for this germ; no general critical-cone/minimum solver. |
| M-CFS-9 | Can pairwise commuting Hermitian2x2 support minimize at V>0,T!=0? | Simultaneous-diagonalization moment bounds S>=T^4/(4V^2), B>=T^4/(2V^2), strictly better rational noncommuting four-projector witness;289 independent small diagonal cases and scaling tests | PROVED commuting-support global-minimizer obstruction in the stated problem, not a universal CFS no-go. T=0 exception explicit. |
| M-CFS-10 | Does zero-weight support insertion give genuine feasible descent? | Full curve S(e)=1/4-(144/625)e(1-e), B=2S<=1/2, V=Trace=1, for0<=e<=1; native rank-one/insertion/removal tests and independent Fraction checks | PROVED exact feasible descent; competitor is NOT claimed globally minimizing. |

Proof/source/test mapping: ../derivations/CFS_DAO/ONE_SIDED_SUPPORT_AND_COMMUTING_OBSTRUCTION.md; CFSBoundaryExactTest (8 new methods), tools/test_cfs_boundary_exact.py (6 new independent tests). Current full execution is recorded in GEMMA_PROGRESS.md. Human review UNREVIEWED; proof-assistant verification UNVERIFIED. No physical DA/O/Two-Tier matter selection follows. Older active headings below are historical checkpoints.

## Active checkpoint — 2026-12-07, source 4e864c3e8f15de1bc2f0a521cb958c5e8153a214

Older checkpoints below are historical. Actual execution results are in `GEMMA_PROGRESS.md` and `evidence/2026-12-07/`; statuses of proofs below concern only their exact mathematical statements.

| ID | Statement / assumptions | Implementation and independent evidence | Scope/status |
|---|---|---|---|
| M-CFS-3 | Simultaneous positive-weight/strictly-indefinite operator jets for S,B,V,T on nonzero pair-discriminant branches include every weight/operator cross term. | Extended `CFSCausalActionVariation`; exact degree-six interpolation of native functionals, both spectral branches, independent Python Fraction checks. | IMPLEMENTED; polynomial formulas PROVED. No nonsmooth/support-insertion or continuum claim. |
| M-CFS-4 | P=I-C^+C projects onto the active-equality tangent; d=-P grad S obeys C d=0 and grad S dot d=-norm(d)^2. Nonzero d plus LICQ implies a real feasible descent curve. | `CFSConstraintAnalysis`, original rational pseudoinverse; exact projector/rank/norm checks. Proof in `../derivations/CFS_DAO/CONSTRAINED_FINITE_VARIATIONS.md`. | IMPLEMENTED; finite identities and conditional IFT implication PROVED. LICQ is not inferred from a test fixture for arbitrary inputs. |
| M-CFS-5 | Equality stationary multipliers are not automatically KKT: one atom diag(2,-1), w=1, bound25 has unique kappa=-1/10. | Exact affine solve and independent trace/radial calculation; negative-sign and feasible-lowering examples. | This proposed constrained vacuum FALSIFIED. No global absence of CFS vacua claimed. |
| M-CFS-6 | Polarization reconstructs full coordinate Hessian S+lambdaV V+lambdaT T+kappa B, including simultaneous trace/weight terms. | `CFSConstraintAnalysis.lagrangianHessian`; directional interpolation and symmetry checks. | IMPLEMENTED; formula PROVED. PSD/sufficiency/global minimum remain UNRESOLVED. |
| M-ACT-1 | rho_A(K)f=Kf is a faithful representation M_N(Q)->End_Q(A^N), A actual O(Q) or RationalDixonZ2. | `FiniteAlgebraFieldAction`, separate CDT cochain/CST link/CFS weight-Hessian sources, all six route tests. | IMPLEMENTED; representation/kernel/image/invariant-subspace statements PROVED. Weak kinematic lift, not selected physical matter. |
| M-ACT-2 | Scalar lift satisfies ordinary Leibniz iff K=0; every derivation of pointwise A^N is sitewise. For either actual nonassociative A the scalar ternary-associator derivation also requires K=0. | All site-unit residuals, native products/nonzero associator witnesses, exhaustive 81 small matrices; component proofs in SM_SYNTHESIS/FINITE_FIELD_ACTIONS_AND_OBSTRUCTIONS.md. | PROVED scoped obstruction; no general six-path impossibility theorem. |
| M-ACT-3 | Scalar lift multiplicative iff each row is zero or a single 1; unit preservation separate; invertible unital such lifts are permutations. | Exact complete site-unit residuals and negative/positive tests. | PROVED for pointwise field product; geometric relabelling is not an internal gauge group. |
| M-ACT-4 | Field quotient F tensor id_A is well-defined for K iff FK ker F=0, with barK F=FK. | Original `RationalOperatorDescent`, exact good/bad kernels and native second-result flows. | PROVED finite linear descent, not product quotient or physical representation selection. |
| M-ALG-2 | Presentation-based 26D ordinary basis and full streamed binary kernel agree by inclusion, independent-generator rank and equal dimension. | Added cross-certificate to `TwoTierAssociatorExactTest`; existing four commuting 6D-ideal analysis then concerns this same binary space. | Exact finite cross-check; no classification of the 282D ternary space inferred. |

**Documentation correction:** earlier prose below saying all Two-Tier binary Lie classification is absent was too broad. Existing `TwoTierGaugeEmbeddingAnalysis` already supplies a 2D centre plus four 6D ideals and an su(3) obstruction. The new exact ternary result below now resolves its finite structural splitting; real/global integration details and physical operator selection remain open. A 6D-ideal decomposition (preserved under real extension) alone suffices to exclude a real simple 8D su(3) subalgebra by projection; no dimension-only gauge identification is made.

### M-ALG-3 — Ternary Lie splitting (continued current increment)

The actual common three-slot radical has dimension 16 and complements the 112D associator image. Every tensor derivation preserves both. On the radical all 16x16 endomorphisms are free. The ordinary 26D algebra restricts injectively to the image (rank26), and full ternary dimension282 leaves image-stabilizer dimension26. Therefore **h = gl_16(Q) direct-sum Der_Q(A)** as Lie algebras, with the ordinary factor represented purely on the image. Source: `TwoTierAssociatorOperatorAlgebra.associatorRadicalProjector/associatorSplittingCertificate`; original native registrations; `TwoTierAssociatorExactTest` checks all radical-slot triples and all off-diagonal blocks of every ternary basis operator. A radical projector is an explicit ternary-but-not-binary negative witness. Theorems/hypotheses/proof and physical limitations: `../derivations/SM_SYNTHESIS/TWOTIER_TERNARY_LIE_SPLITTING.md`. IMPLEMENTED; splitting implication PROVED; executed certificate status in current progress/evidence. The 16 radical coordinates are not a derived Weyl generation, and gl_16 is not a selected gauge group.

## Historical mandate increment at bb4985b8af0776ab3cce6222fe27faa2a4193e85

The older entries below remain historical evidence, not claims about new test execution. Current execution totals are in `GEMMA_PROGRESS.md` and packaged logs/XML. New results:

| ID | Exact statement / assumptions | Source and independent verification | Status / limits |
|---|---|---|---|
| M-CDT-1 | Rooted words starting U with l U and m D symbols number binomial(l+m-1,l-1); weight g^(l+m); 0<=g<1, positive lengths and retained cutoff M. | `CDTStripTransfer`; exhaustive word-count oracle and native transfer-flow tests. Proof in `derivations/CDT_DAO/ROOTED_STRIP_TRANSFER.md`. | IMPLEMENTED; TESTED; PROVED for the specified 1+1 causal-word ensemble, not physical 3+1 CDT. |
| M-CDT-2 | H_ll=1/l gives HT=T^tH; exact finite time blocking is T_M^2. | Exact native matrices, independent count identity and matrix-product oracle. | PROVED finite identities; not a continuum transfer/Hamiltonian derivation. |
| M-CDT-3 | At M=2, R(T^2)=-2g^10(1+5g^2+9g^4), while R(cT(g'))=0. | Exact Java residual -345/134217728 at g=1/4; independent Fraction checks and polynomial expansion proof. | One-coupling-plus-scale blocking ansatz FALSIFIED for g>0 in that cutoff/basis; no general CDT no-go. |
| M-CDT-4 | Exact omitted row mass and two-step tail <=a_(M+1)/(1-q_(M+1)) when q_(M+1)<1. | Negative-binomial theorem and monotone ratio proof; longer independent sums; bound rejection case. | PROVED with explicit hypotheses, not a long-time/continuum bound. |
| M-CST-1 | For a finite nonempty order, (Z-I)^n=0 and mu=sum_(k=0)^(n-1)(I-Z)^k is the two-sided inverse of Z. | `CSTIncidenceCalculus`; all 64 forward-edge generating subsets against interval recurrence, reverse labels and antichains. | IMPLEMENTED; TESTED; PROVED chain-counting identity; empty native matrix representation explicitly unsupported. |
| M-CFS-1 | B=|xy|^2 differs from A=|(xy)^2|. The boundedness functional must sum B. | `FiniteCausalFermionSystem`; diag(2,-1) gives A=17,B=25 on x*x; every example pair checked against L=A-B/2. | Prior boundedness implementation FALSIFIED and corrected. Example new value 998101/62500, old 1354601/125000. Causal action unchanged. |
| M-CFS-2 | Fixed-weight symmetric operator-direction derivatives from local quartic discriminant coefficients, with det(x_i)<0 and nonzero active pair discriminants. | `CFSCausalActionVariation`; exact five-point quartic interpolation on noncommuting support, scaling/zero/invalid/branch cases; native flow and item tests. | IMPLEMENTED; TESTED; PROVED smooth-branch formulas. Not constrained EL, a minimizer, or treatment of every nonsmooth stratum. |
| M-ALG-1 | Ordinary derivations preserve the associator; stabilizers of either multilinear tensor are Lie algebras. | Parenthesis-preserving Leibniz expansion and induced-tensor commutator proof in SM synthesis. Existing binary/ternary solvers stay separate. | PROVED under bilinearity; no equality or gauge classification inferred. |

Adversarial review: all explicit hypotheses are retained; the rooted model permits generalized cellulations and is not silently identified with strict simplicial CDT; zero residual is only a necessary family test; tail rejection is not divergence; spectral-boundary rejection is insufficient certification, not a claim all such derivatives fail to exist; CFS derivatives are unconstrained; shared spacetime code supplies no DA/O–Two-Tier map. No complete physical SM path is asserted.

## Prior finite-mathematics checkpoint

Scope: exact finite calculations over Q, plus explicit guards around missing physics. `MATHEMATICALLY_VERIFIED` here means the stated finite identities have executable exact certificates/checks. It does not mean formal proof-assistant verification, physical interpretation or a continuum theorem. Generated coverage records remain formally UNVERIFIED and human UNREVIEWED.

## Implemented mathematics and evidence

All source paths below are relative to `groupimp/src/main/java/`; test names are in `groupimp/src/test/java/mathematics/numbers/` unless stated otherwise.

| Task / source | Executable mathematics | Tests | Verification and remaining work |
|---|---|---|---|
| `mathematics/numbers/DAOJointModuleDecomposition.java`: commutant | Exact kernel of every DG_i-G_iD equation; each returned operator rechecked against each generator. | `DAOJointModuleExactTest` | Exact supplied-representation calculation. A commutant basis is never relabelled a subspace decomposition. |
| Same: invariant subspaces | Recursively split complete rational eigenspace decompositions of commuting operators; construct actual ambient basis matrices; verify G_i W lies in W and concatenation is an invertible direct sum. | `DAOJointModuleExactTest` | Verified invariant blocks. Not a complete irreducible-decomposition algorithm over Q. |
| Same: irreducibility certificates | Certify dimension one or full generated associative matrix algebra End_Q(W); otherwise return UNRESOLVED. | Includes reducible Schurian/scalar-commutant negative example. | Sufficient conditions only; no scalar-commutant shortcut, no fixed [8,8] constituents. |
| `DAOCompactFactorSelection.java` | Actual X^T G+GX=0, [X,J]=0, (I-P)XP=0; supplied invertible conjugation witness checked on generator spans. | `DAOActionAuditExactTest` | Finite preservation and supplied equivalences tested. Global automorphism orbits and uniqueness remain UNRESOLVED. |
| `DAOGaugeAlgebraVerification.java` | Rank of actual action span; all generator brackets in span; mutual commutation and independence of factor spans; formal-generator faithfulness by rank. | `DAOActionAuditExactTest` | Negative tests for commuting overlapping factors and nonclosed spans; redundant spanning lists accepted for closure. Not a physical SM identification. |
| `DAOHyperchargeAnomalyAnalysis.java` | Tr(Y), Tr(Y^3), full symmetrized Tr(Y{T_a,T_b}) tensors for colour and weak generators. | `DAOActionAuditExactTest` | A zero summed component can hide a nonzero tensor; negative example retained. A complex chiral Weyl representation is not derived. |
| `mathematics/linear/RationalHomogeneousSystem.java` | Incremental exact row reduction, rank and canonical kernel. | `ExactRefactoringPrimitivesTest` | Streams equations; skips only rows already zero on the entire current exact kernel. |
| `TwoTierAssociatorOperatorAlgebra.java`: multiplication and image | Actual 128-dimensional rational product table; associator coefficients from its two bracketings; span of all associator values. | `TwoTierAssociatorExactTest.fullTableAndEveryBasisTripleDetermineAssociatorImage` | Computed associator-image dimension **112**. Not an endomorphism-space dimension. |
| Same: ternary operators | Solve X([a,b,c])=[Xa,b,c]+[a,Xb,c]+[a,b,Xc] on all basis triples. | `TwoTierAssociatorExactTest` | Computed dimension **282**. Full rational End(A), not merely complex-linear operators. |
| Same: ordinary derivations and intersection | Independently impose X(ab)=X(a)b+aX(b); combine binary and ternary constraints for the intersection. | Same | Computed ordinary dimension **26**, intersection dimension **26**. These numbers are outputs, not solver inputs. |
| Same: Lie structure | All pairs of solution basis operators bracket-tested against solved space; exact linear combinations tested; matrix antisymmetry/Jacobi checked on selected triples. | Same | Both binary and ternary solution spaces are Lie closed. Tests also check every returned operator on mixed inputs using native multiplication. No Lie-factor classification asserted. |
| `mathematics/linear/RationalOperatorDescent.java` | For surjective supplied F, require FX ker(F)=0; construct induced operator with exact right inverse and verify barX F=FX. | `ExactRefactoringPrimitivesTest` | Valid finite quotient/descent calculation. Does not derive F from spacetime or make it multiplicative. |
| `mathematics/topology/CDTRenormalizationGroup.java` | Solve supplied affine map g'=Ag+b: fixed affine set, residual, Jacobian A and complete rational-spectrum stability when available. | `ExactRefactoringPrimitivesTest` | Exact supplied-map infrastructure. No geometric CDT coarse-graining map, beta function or continuum limit is derived. Incomplete rational spectrum gives unresolved stability. |
| `CDTGeometryInvariants.java`, `CDTSpectralOperator.java` | Typed finite triangulation incidence boundaries, Euler/layer observables, cochain Hodge-Dirac and exact matrix/spectral checks. | `FiniteSpacetimeExactTest` | Boundary squared vanishes and finite operator identities checked. This is not a derived spinor Dirac operator or metric curvature. |
| `CSTInvariantExpansion.java`, `CSTDiscreteOperator.java` | Validate finite strict order; interval counts, height, maximum antichain via matching, skew link operator. | `FiniteSpacetimeExactTest` | Maximum antichain compared with exhaustive oracle on all 64 four-label forward-edge generating subsets. No continuum Dirac claim. |
| `CFSOperatorExpansion.java` | Existing finite CFS action and selected operators, trace invariants and causal-action measure-weight Hessian at fixed support. | `FiniteSpacetimeExactTest` | Hessian checked by finite differences. Not an operator-variable Hessian or continuum variation. |
| `MatterChiralityAudit.java` | Supplied D,Gamma with Gamma^2=I and {D,Gamma}=0; exact +/- kernel dimensions and finite index. | `ExactRefactoringPrimitivesTest` | Complex structure J is not substituted for chirality. Missing data fail explicitly; finite index is not a physical Weyl derivation. |
| `CCDRFinitePath.java`, `algebra/concrete/CCDRFinitePathAlgebra.java` | Six typed finite combinations, native analyze/finite-operator operations and explicit unresolved coupling/continuum/SM fields. | `FiniteSpacetimeExactTest`, `TwoTierAssociatorExactTest` | All six finite combinations exercised; zero completed physical derivation paths. No algebraic-route result copying. |

## Exact grading reduction: completeness argument

The implementation checks that every native basis product is a signed basis vector with degree i XOR j. Every rational endomorphism decomposes uniquely into 128 shifts X_s(e_i)=x_i e_(i XOR s). Binary and ternary identities are homogeneous by output degree, so the full endomorphism kernel is the direct sum of the separately solved shift kernels.

For each shift, every basis pair/triple constraint is evaluated. An equation may be omitted only if it annihilates the entire current exact kernel; later kernels only shrink. Reaching full rank likewise permits termination. Integer-scaled certificates use a bounded long fast path and BigInteger fallback; no floating-point tolerance is used. The all-pair Lie bracket formula is checked in the corresponding XOR shift. Tests independently compare the signed table to native multiplication, cover all basis triples for the associator image, and exercise every returned operator on mixed native inputs.

## Explicitly unresolved / guarded, not completed mathematics

- `CDTActionTransfer`, all three continuum-prerequisite classes, unresolved methods in `CFSInducedSymmetryAlgebra`, `CFSToTwoTierOperatorMap`, `CSTTwoTierConstruction` and `CrossPathComparison` no longer certify physics with constants, empty results or unconditional true.
- `MatterRepresentationAudit` and `MatterGenerationAnalysis` do not infer physical chirality or generations from a complex structure, commutant dimension or copied Two-Tier data.
- `DAOHiggsDirectionDerivation` requires a supplied Dirac operator for its finite commutator-direction test. Full spectral-triple inner fluctuations remain unestablished.
- Correct failure guards are regression protection, not newly solved research problems.
- No faithful multiplicative embedding of nonassociative octonions in an associative algebra and no multiplicative parity fold is introduced.

## Reproducible test groups

- `DAOJointModuleExactTest`: 5 tests.
- `TwoTierAssociatorExactTest`: 6 tests.
- `ExactRefactoringPrimitivesTest`: 7 tests.
- `FiniteSpacetimeExactTest`: 6 tests.
- `DAOActionAuditExactTest`: 4 tests.

These 28 new test methods are identity/negative/integration tests, not merely construction checks. Existing invalid DAO test source was repaired against the real JUnit4/API contracts; existing catalog/law tests were retained. See `GEMMA_PROGRESS.md` for final Maven totals and commands.

## Tasks103–107 verification record (input 447e285a)

- New exact JUnit: Task103TraceFormPenaltyExactTest (4), Task104DixonHermitianGapExactTest (5), Task105CliffordNineExactTest (4), Task106SpinCentraliserExactTest (2), Task107OctonionSpinSevenExactTest (2).
- Independent: `tools/test_task103_independent.py` (12, Java-independent Cayley–Dickson code, exact Fractions/GF(p), floating only for the labelled centraliser checks).
- Full clean verify: 1556 tests, 0 failures/errors/skips. See TASK103_PLUS_VERIFICATION_SUMMARY.json.
- Floating evidence (not proof): global m_+=4/9, the penalised Dixon curve, vector-likeness and the complex-structure scan.

## Tasks 161–196 verification record (input f78de6d)

- New native ops (exact): cdt-foliated-move-law-general, simplicial-wilson-trace-certificate, cdt-doubled-grading-trace-certificate,
  octonion-colour-commutant-module-certificate (DA/O only), octonion-left-multiplication-trace-law.
- New JUnit: Task123To160CampaignExactTest (8; covers all 9 S16 public ops through typed flows), Task161To196CampaignExactTest (5).
- Independent: `tools/test_task161_plus_independent.py` (9; own move generator, Cayley-transform U(2) Wilson check, alternative Fano table,
  Bareiss determinants, brute-force automorphisms; float only in the labelled C-evenness identity).
- Evidence (not proof): `tools/session17_evidence/` (torus overlap P1, CFS Q survey P1, CST sampling N ≥ 12 P1, U(1) Pfaffian P1).
- Full verification on the final tree: `TASK161_PLUS_VERIFICATION_SUMMARY.json`.

## Session 18 (Tasks 197–241)
- New native ops (6): cdt-wilson-overlap-index-certificate, wilson-ordering-average-certificate, cdt-foliated-move-rank-theorem,
  octonion-colour-su2-representation-certificate (DA/O only), cst-two-order-pfaffian-modular-census, cst-u1-gauged-pauli-jordan-certificate.
- New JUnit: Task197To241CampaignExactTest (9; every new op through DAOModuleFlow and, where applicable, TwoTierFlow; CFS sign regression).
- Independent: `tools/test_task197_plus_independent.py` (9; realified Fraction-LDL overlap inertia, lowest-triangle μ_f counting,
  explicit vertex-set moves d = 7–9, perfect-matching Pfaffians and int64 Bareiss over all 10! orders, Leibniz det(iK_U), CFS trace/det
  case split, own-Fano octonion Casimirs).
- Evidence (not proof): `tools/session18_evidence/` (4D overlap P1, locality P1, range r = 4 certification scripts, N = 12 census runner,
  move-lattice SNF).
- Full verification on the final tree: `TASK197_PLUS_VERIFICATION_SUMMARY.json`.

## Session 19 (Tasks 242–305, input b57e61f; uncommitted delta)
- New native ops (6): cdt-overlap-exact-charge-certificate, cdt-overlap-sign-enclosure-certificate, cdt-overlap-4d-exact-index-certificate,
  cubical-simplicial-kahler-dirac-certificate, octonion-chiral-module-certificate (DA/O only), cst-gauged-pauli-jordan-support-theorem.
- New JUnit: Task242To305CampaignExactTest (12; every new op through DAOModuleFlow and, where shared, TwoTierFlow; PF_MAX_N guard; Var 9/20;
  T216.1(iv) counterexample regression).
- Independent: `tools/test_task242_plus_independent.py` (14; rational interval Arg enclosures, realified Fraction LDL inertia, Kronecker-built
  4D gamma matrices, Tutte/Leibniz brute force, vertex-triple simplicial complex + Fourier spectra, own-Fano commutants via tensor identities,
  Dynkin-index anomaly sums, constituent counting).
- Evidence (not proof, P1): float sign-function Newton and SU(2)/real-fibre causal-set determinant census (no sign change, N ≤ 5).
- Errata recorded: Pfaffian lift N ≤ 25 (was "N ≤ 40"); Var μ_f = 9/20; T216.1(iv) false → T216.1′.
- Full verification on the final tree: `TASK242_PLUS_VERIFICATION_SUMMARY.json` (Maven 1 636 / 0 failures; Python 289 OK).

## Session 54 (T1271–T1300, input b891e98)

Canonical registry: `docs/audit/TASK1271_PLUS_RESULT_REGISTRY.json`. Verification: Maven (chunked, see verification summary): 2133 tests in 287 suites, 0 failures, 0 errors, 0 skipped, all 24 chunks BUILD SUCCESS (2026-12-14T07:02:15Z to 2026-12-14T07:41:25Z, wall 39:10); Python (per-module unittest discover, 3 parallel): 634 tests in 62/62 modules OK, 0 skipped; targeted Task1271PlusSession54Test 7/7, independent controls 20/20; catalogue 3835 ops / 142 builders, coverage, reference fixtures (104) and continuation probe (63) checks pass; tested working tree 95549eb1dc00; CI_NOT_RUN.
