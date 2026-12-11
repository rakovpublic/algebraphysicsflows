# DAO-METRIC-055: sufficient real irreducibility with non-scalar commutants

## Statement and status

**PROVED:** Let g_1,...,g_k in Mat_n(Q), n>0, generate a unital associative operator algebra R, and let H in Mat_n(Q) be symmetric positive definite. Suppose:

1. The H-adjoint g_i^*=H^-1 g_i^T H of every generator belongs to the rational span of I,g_1,...,g_k.
2. The subspace of the joint commutant satisfying HC=C^T H has dimension exactly one over Q.

Then Q^n is irreducible under R, and its real scalar extension is also irreducible under R tensor R. This does **not** assert complex irreducibility or that the joint commutant is scalar. Conditions are sufficient, not necessary for rational irreducibility. Input generators and H are specified data, not derived from octonions or spacetime.

## Proof

Condition 1 makes the generated unital associative algebra closed under the H-adjoint: adjoint reverses each word, and each adjoint generator is again in the algebra. Work first over R. If W is a nontrivial invariant real subspace, its H-orthogonal complement is invariant: for v perpendicular to W and w in W, <g_i v,w>_H=<v,g_i^* w>_H=0. The H-orthogonal projection P onto W thus commutes with all g_i and is H-self-adjoint. It is a nontrivial idempotent, not a scalar.

But the commutant and self-adjointness equations are homogeneous rational linear systems; their ranks are unchanged by extension Q->R. Condition 2 implies every real solution is a multiple of I, contradicting P. Hence real irreducibility holds. A proper invariant rational subspace would extend to a proper invariant real subspace, so rational irreducibility follows too. No scalar-commutant-only inference is made. For n=1 the claim holds directly.

The executable span condition is stronger than merely R being adjoint closed. A failure of that executable condition does not prove the algebra fails adjoint closure. A non-one-dimensional self-adjoint commutant also gives no rational reducibility conclusion: a real eigenspace need not be defined over Q.

## Exact domain, algorithm and output

`DAOJointModuleDecomposition.positiveMetricIrreducibilityCertificate(H)` reuses the actual supplied generators, native RationalMatrix, exact commutant solver, rank and determinant routines. It rejects a nonsquare/wrong-size, nonsymmetric, singular or indefinite H using MathFailure. Positive definiteness is verified by the leading-principal-minor criterion. For completeness, that criterion follows inductively by completing the square with the positive first pivot; each leading minor of the Schur complement is the next leading minor divided by that pivot. The induction gives a positive diagonal LDL^T factorization; conversely a positive definite restriction to each initial coordinate subspace has positive determinant. No floating point or unverified positivity heuristic is used.

The method checks span membership by exact rank. If C_j is a computed commutant basis, it solves

    sum_j z_j (H C_j - C_j^T H)=0.

Basis independence means this kernel dimension is exactly the dimension in condition 2, not merely a count of individually self-adjoint basis elements (linear combinations matter). It returns a 1x3 matrix:

    adjoint_stable_unital_generator_span, self_adjoint_commutant_dimension,
    sufficient_irreducibility.

The Boolean entries are exact 0/1. A final zero is **INCONCLUSIVE**, never a reducibility certificate. Positive-form validation failures are errors rather than inconclusive results. The single new native binary operation is `DAOJointModule.positive-metric-irreducibility-certificate`, source DAOJointModule x Mat(Q), codomain Mat(Q), registered through the original owner and typed flows.

The existing decomposition algorithm now tries this sufficient certificate if its old dimension-one/full-endomorphism-algebra tests do not certify a block. For a returned rational invariant basis W, the actual positive Gram form is W^T W, not an unjustified assumption that nonorthonormal block coordinates have identity Gram form. Existing splitting, invariance, direct-sum checks, and the old sufficient certificate remain unchanged.

## Nontrivial applications and counterexamples

- The rational rotation J=[[0,-1],[1,0]] has a 2D joint commutant Q[J], not the full Mat_2 algebra, but its self-adjoint commutant is scalar. The new theorem certifies its real and rational irreducibility. Over C it splits into the +/-i eigenlines; no complex-chiral selection is inferred.
- Left multiplication by quaternionic i,j on H(Q) has a 4D right-quaternionic commutant. Both generators are skew in the standard positive form; only real scalars in the commutant are self-adjoint. The new test certifies this 4D real/rational module, whereas full-matrix generation would not.
- The upper-triangular Schurian reducible fixture (diagonal projection and E12) still has scalar commutant, but fails adjoint closure. It remains UNRESOLVED in the analyzer rather than being falsely certified.
- Two identical trivial real summands have a 3D self-adjoint commutant and are not certified.
- [[0,-2],[1,0]] is skew for H=diag(1,2), illustrating why the actual metric matters; I is not an automatic replacement.
- [[0,2],[1,0]] has irreducible rational minimal polynomial x^2-2, hence a rationally irreducible module, but splits over R. The sufficient real criterion deliberately returns inconclusive. General rational irreducible decomposition is therefore still unfinished.

All examples execute the real production operation in `DAOPositiveMetricIrreducibilityExactTest`; old Schurian/invariant-subspace tests are retained. This certificate does not construct module generators from CDT/CST/CFS, select a physical complex structure, establish chirality, fix multiplicities, or derive colour/weak/hypercharge. It advances only the DA/O supplied-module-analysis dependency. No Two-Tier representation theorem is imported or implied. Proof review is an adversarial self-review, not independent human or formal verification.
