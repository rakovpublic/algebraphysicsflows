# Mathematical verification ledger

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
