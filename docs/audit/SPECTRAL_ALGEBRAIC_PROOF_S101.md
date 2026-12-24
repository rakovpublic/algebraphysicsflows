# Exact algebraic spectral integration: proof and representation

## Hypotheses and scope

Let g be a rational positive-definite symmetric n by n matrix and U a rational symmetric matrix. Set A=g^-1U. The implementation's declared computational domain is n=1..32, input numerator/denominator bit length<=4096, characteristic coefficient bit length<=131072 and a default budget16384 processed root-isolation intervals. These are software-policy boundaries, not physical constants. The mathematical statements hold in every finite dimension. No assertion about an indefinite metric is made.

No source evolution/update/reset law is introduced. A tensor provided as input remains a declared/comparator input. Source-frame selection and intrinsic spectral selection remain different. AD-93 and all source-adoption gates remain unchanged.

## Complete exact spectral data

The positive square root of g conjugates A to a real symmetric matrix. Therefore A is real diagonalizable. Let p=det(tI-A), q=p/gcd(p,p'), normalized monic. Its roots are the distinct eigenvalues and q(A)=0. The implementation independently checks q(A)=0 using existing polynomial-matrix evaluation.

Cauchy's bound gives a finite interval containing every root. Existing Sturm variation counts recursively partition this interval into ordered half-open rational intervals (lo,hi], each with exactly one root of q. Right endpoints may be roots; left endpoints are excluded. Adjacent intervals consequently distinguish their roots strictly even if their rational endpoints meet. No decimal tolerance is used. The number of isolated roots must equal deg(q), and total multiplicity must equal n before a resolution is returned.

For p_0=p, p_(j+1)=gcd(p_j,p'_j), a root of multiplicity m belongs to precisely p_0,...,p_(m-1). Count the square-free part of each chain member in an isolating interval to recover m. Square-free counting matters at repeated rational roots on interval endpoints; it avoids treating a simultaneous zero of an entire non-square-free Sturm chain as the right-hand variation.

An exact eigenvalue is the indexed root of q in its certified interval. The minimum is root0, with its computed multiplicity q_sel. A rational-only minimumEigenvalue field may be null when this exact algebraic minimum is present; null there does not mean spectral data are unavailable.

## Constructive exact projector and eigenspace

In Q[t], q is square-free, so there exists b with b(t)q'(t)=1 mod q(t). Existing Polynomial Euclidean arithmetic computes b. Define the polynomial divided difference

D(A,t)=sum_(k=1..d) q_k sum_(j=0..k-1) A^(k-1-j)t^j.

The computed matrix polynomial is E(t)=D(A,t)b(t) mod q(t), with explicit rational matrix coefficients of degree<d. No common primitive element or factorization into irreducible polynomials is needed: Q[t]/q need not be a field, and no such claim is made.

Fix a root alpha of q. On the lambda-eigenspace of A, D(A,alpha) is (q(lambda)-q(alpha))/(lambda-alpha)=0 if lambda differs from alpha, and q'(alpha) if lambda=alpha. Consequently E(alpha) is identity on the entire alpha-eigenspace and zero on every other eigenspace. It is the unique g-orthogonal projector onto ker(A-alpha I), with rank equal to the multiplicity of alpha. Its columns are exact spanning vectors for that eigenspace, not an arbitrary selected line.

Thus E(alpha)^2=E(alpha), AE(alpha)=alpha E(alpha), and E(alpha)^Tg=gE(alpha). Distinct projectors are orthogonal and their sum is I. These identities establish correctness for every input satisfying the hypotheses, not merely the test fixtures.

The public exact projector representation is a finite sum of indexed evaluations of this explicit coefficient-matrix polynomial. A ProjectorSum stores its immutable resolution, ordered distinct root indices and the sum of their certified ranks. This is an exact constructible matrix-entry expression, not a numerical approximation or a claim that its entries are rational. Legacy rational-matrix fields are populated by the rational branch, and also for zero/identity cuts.

## Cut, covariance and degeneracy

A cut k is canonical precisely when it does not split a multiplicity block (with zero/whole-space boundary cuts understood). Its projector is the sum of all preceding whole eigenspace projectors. The ordered isolated roots and multiplicities certify the spectral gap. If k splits a block of dimension d after a prefix of rank l, return that entire block and the prefix; no rank-k projector is selected. With r=k-l, choices form a real Grassmannian of dimension r(d-r). Rotations within the eigenspace preserve g and A but move any proper nonzero r-plane, ruling out an invariant preferred choice.

Under an invertible rational coordinate change S, A_new=S^-1AS. Its characteristic and square-free polynomials are unchanged; every coefficient matrix of E transforms by S^-1(-)S. Therefore every indexed eigenspace projector and every admissible prefix sum is covariant. The rational Gram-projector branch agrees with this construction whenever both apply, by uniqueness of the orthogonal projector.

## Verification boundary

Actual execution records are ALGEBRAIC_SPECTRAL_EXECUTION_S101.json, ALGEBRAIC_SPECTRAL_OBSERVATIONS_S101.jsonl and ALGEBRAIC_SPECTRAL_INDEPENDENT_S101.json under docs/audit/evidence/session101. The independent checker reconstructs characteristic polynomials by determinant expansion, then verifies residue idempotence, eigen/metric-adjoint identities and isolated-root trace ranks. It does not import Java expected values or repeat Java's divided-difference construction. Separate current rational/G7 observations are verified by the Lagrange-projector checker.

A primitive budget1 test genuinely exhausts the interval-processing counter on a two-root problem; the scalar case succeeds at the same budget. This exercises a declared computational policy, not an assertion of exhausted system resources. No incomplete spectrum is returned as complete. The existing G7 restriction result remains conditional under AD-93 and does not imply a fresh post-fold tensor equals a compression.
