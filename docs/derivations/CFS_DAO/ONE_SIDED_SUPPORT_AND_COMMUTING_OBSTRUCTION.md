# CFS boundary variations and a commuting-support obstruction

## Status and scope

Task CFS-BOUNDARY-054. The propositions below have complete elementary proofs; exact executable checks are recorded separately in the session verification report. Independent human review is **UNREVIEWED** and proof-assistant checking is **UNVERIFIED**. No novelty relative to the entire literature is asserted.

This is a Causal Fermion Systems spacetime result, not a DA/O or Two-Tier representation theorem. Either CFS route can use it independently; it supplies no conclusion for CDT or CST. It does not derive the Standard Model or a minimizing universal measure.

## 1. Domain and the first missing implication

The existing smooth CFS jets reject zero-weight insertion, rank boundaries and zero pair discriminants. Thus equality stationarity on their open chart cannot certify a measure minimum. Extending those jets without changing their two-sided contract is necessary before testing support selection.

For the computational extension, take finitely many real symmetric 2-by-2 matrices x_i with det(x_i)<=0, nonnegative rational weights w_i of positive total mass, symmetric directions u_i and weight directions eta_i. A right-hand affine germ is

    x_i(t)=x_i+t u_i, w_i(t)=w_i+t eta_i, t>=0.

Require nonnegativity of the weights and det(x_i(t))<=0 for all sufficiently small positive t. An atom initially of weight zero may have eta_i>0. It is deliberately retained in every pair contribution: its first cross terms and second self terms need not vanish.

Every displayed polynomial has ascending coefficients. For a nonzero polynomial p, its sign for sufficiently small t>0 is the sign of its first nonzero coefficient. The identically zero polynomial has sign zero. This decides admissibility of affine operator/weight germs exactly; it is not a complete classification of velocities of curved admissible paths.

## 2. Exact piecewise-polynomial right germs

Put q_ij(t)=tr(x_i(t)x_j(t))^2 and d_ij(t)=det(x_i(t))det(x_j(t)). Both have degree at most four. Admissibility implies d_ij>=0. Let Delta_ij=q_ij-4d_ij. The native n=1 spectral definition gives

    L_ij=max(Delta_ij,0)/2,
    b_ij=max(q_ij,4d_ij).

If the right sign of Delta is positive, use the polynomial pair (Delta/2,q). Otherwise use (0,4d). If Delta is identically zero either boundedness branch is identical. Multiplying by (w_i+t eta_i)(w_j+t eta_j) and summing over all ordered pairs gives exact right-germ polynomials S(t), B(t) of degree at most six. The constant coefficients must agree with the original native functionals. The volume and trace polynomials have degrees at most one and two.

**Proof.** The characteristic polynomial of x_i x_j has trace tr(x_i x_j) and nonnegative determinant d_ij. A negative discriminant gives a conjugate pair with equal modulus and b=4d; a nonnegative discriminant gives real same-sign eigenvalues, L=Delta/2 and b=q. The sign of a nonzero polynomial is constant sufficiently close to the right of zero. Polynomial multiplication now gives the stated exact germs. In particular f'(0+)=f_1 and f''(0+)=2 f_2; no floating-point difference is required. This proof also covers rank-one and zero operators.

### A constructive interval

For p=t^k(a_k+...+a_m t^(m-k)), a_k!=0, let H=sum_(j>k)|a_j|. If H=0 use radius 1; otherwise use min(1,|a_k|/(2H)). For 0<t at most this radius, the tail is bounded by Ht<=|a_k|/2, so the leading sign is certified. Taking the minimum over weight, determinant and pair-discriminant polynomials yields a positive rational interval on which the selected functionals equal the native ones and spin/weight admissibility holds. This radius does **not** automatically ensure boundedness feasibility; that constraint has its own polynomial sign test (and may require a smaller interval).

### Constraints without a false critical-cone shortcut

With V0,T0 the initial volume and trace and supplied upper bound C, this particular affine germ is locally feasible iff V(t)-V0 and T(t)-T0 are identically zero and B(t)-C has nonpositive right sign. Merely setting V'=T'=B'=0 is insufficient: a positive higher coefficient can violate the upper bound. Conversely a vanishing first derivative does not invalidate a genuine second-order descent when the complete constraint polynomials are feasible.

At a discriminant boundary the directional derivative of max(Delta,0) generally is not linear in the direction; polarization therefore does not define a Hessian there. The old smooth Hessian is neither extended nor silently reinterpreted as a boundary Hessian.

## 3. Global obstruction: commuting support cannot minimize at nonzero trace

**Theorem (n=1, H=C^2).** Let rho be a positive finite measure of mass V>0 supported on pairwise commuting Hermitian 2-by-2 matrices, each with at most one positive and at most one negative eigenvalue. Suppose its integrated trace is T!=0 and its action/boundedness are finite. Then

    S(rho) >= T^4/(4 V^2),
    B(rho) >= T^4/(2 V^2).

If rho is feasible for B<=C, a real-symmetric four-atom measure with the same V,T is feasible and has strictly smaller action. Consequently no such commuting-support rho is a global minimizer over the unrestricted Hermitian n=1, two-dimensional carrier with those volume/trace/upper-bound constraints.

This excludes an explicitly scoped commuting-support ansatz. It is not a no-go theorem for CFS, larger Hilbert spaces, different constraints or noncommuting measures, and is not a claim that every commuting point lacks a local minimum.

### Proof of the lower bounds

Commuting Hermitian 2-by-2 matrices can be simultaneously unitarily diagonalized. Write a matrix as diag(p,q); spin admissibility implies pq<=0. Define

    A=integral p^2 d rho, D=integral q^2 d rho,
    E=integral |pq| d rho.

For two diagonal support matrices, the eigenvalue moduli of their product are |pp'|, |qq'|. Tonelli's theorem, or a finite sum in the implemented case, gives

    S=(A^2+D^2-2E^2)/2,
    B=A^2+D^2+2E^2.

Finiteness of B ensures the moments needed here are finite. Set r=A+D-2E=integral (p+q)^2 d rho. Cauchy-Schwarz gives r>=T^2/V. Also E>=0. Therefore

    4S=(A-D)^2+(A+D-2E)(A+D+2E)
       >=r^2>=T^4/V^2,
    B>=(A+D)^2/2>=r^2/2>=T^4/(2V^2).

Both bounds are sharp within the commuting class: weights V/2 at diag(T/V,0) and diag(0,T/V) attain them. Negative T is allowed; the rank-one atoms then have one negative eigenvalue instead of one positive eigenvalue.

### Exact rational noncommuting competitor

Let h=T/V, and use x_a=h P_a with weights V/4, where

    P1=[[1,0],[0,0]],       P2=[[0,0],[0,1]],
    P3=[[9,12],[12,16]]/25, P4=[[16,-12],[-12,9]]/25.

Each P is a symmetric rank-one orthogonal projector of trace one. The two pairs are orthonormal bases, but the pairs do not commute with each other. For rank-one projectors det(P_a P_b)=0, hence L=tr(P_a P_b)^2/2 and b=2L. Exact summation gives

    S_*=(481/2500) T^4/V^2 < (1/4) T^4/V^2,
    B_*=(481/1250) T^4/V^2 < (1/2) T^4/V^2.

Any feasible commuting rho requires C>=T^4/(2V^2), so B_*<C. The competitor has the same volume and integrated trace. This proves strict global nonminimality. The result is invariant under the diagonalizing unitary; the chosen rational coordinates are a constructive witness, not a preferred physical basis.

The hypothesis T!=0 is essential. At T=0 a positive measure at the zero operator has S=B=0 and is a commuting global minimizer.

## 4. A complete feasible support-insertion/removal curve

Normalize V=T=1. At epsilon=0 start from the commuting optimum with weights (1/2,1/2,0,0) on the four projectors above. Let

    weights(epsilon)=((1-epsilon)/2,(1-epsilon)/2,epsilon/2,epsilon/2).

For every 0<=epsilon<=1, all operators remain admissible, volume and trace remain exactly one, and

    S(epsilon)=1/4-(144/625) epsilon(1-epsilon),
    B(epsilon)=2 S(epsilon)<=1/2.

Thus this is a genuine feasible descent from the boundary, not only a tangent calculation:

    S'(0+)=-144/625, S''(0+)=288/625,
    B'(0+)=-288/625, B''(0+)=576/625.

At epsilon=1/2 it reaches the four-atom competitor; at epsilon=1 it has completely removed the original two atoms. No assertion that the midpoint is a global minimizer follows. This explicitly refutes certifying a CFS vacuum solely by optimizing positive weights on a fixed commuting support.

## 5. Physical relevance and remaining dependency graph

    CFS spectral definition + positivity + V,T,B constraints
      -> admissible right affine germs and exact support tests
      -> commuting-support minimizer ansatz excluded (H=C^2,n=1,T!=0)
      -> [unresolved] noncommuting minimizing measure / sufficient stability
      -> [unresolved, separately] CFS-to-DA/O physical module/action
      -> [unresolved, separately] CFS-to-Two-Tier physical module/descent
      -> [unresolved] complex chirality, compact/global gauge selection
      -> [unresolved] charges, generations, anomalies, Higgs, interactions
      -> [unresolved] controlled physical spacetime/continuum and parameters.

CDT and CST retain their own geometry/dynamics/refinement dependencies; this theorem supplies neither. Two-Tier's independent ternary splitting and ordinary-derivation colour obstruction remain unchanged. Noncommutativity is necessary for the stated minimization problem, not sufficient for a selected gauge group or Standard Model representation.

## 6. Primary literature checked

Yann Bernard and Felix Finster, *On the Structure of Minimizers of Causal Variational Principles in the Non-Compact and Equivariant Settings*, DOI https://doi.org/10.1515/ACV-2012-0109, https://arxiv.org/html/1205.0403v4. The directly inspected equations (1.3)-(1.8) supply the spectral and constraint definitions. Section 3.1 explains why positive-measure constraints defeat naive unconstrained multiplier arguments; Section 3.3 and Theorems 3.13-3.14 distinguish regular and singular support-variation conclusions. These are not invoked without their regularity hypotheses. Our commuting-moment theorem is proved directly above, not attributed to that paper.

Felix Finster, *Causal variational principles on measure spaces*, DOI https://doi.org/10.1515/CRELLE.2010.069: search metadata explicitly records nonuniqueness and nontriviality examples. No existence, uniqueness or compactness theorem from that paper is used in the proofs here without checking its hypotheses. Full literature priority for the elementary commuting comparison has not been established.

## 7. Implemented and executed evidence

- Production: `groupimp/src/main/java/mathematics/topology/CFSCausalActionVariation.java`, explicit `rightHanded`, `rightFunctionalPolynomials`, `rightAdmissibleRadius`, `rightConstraintFeasible`, existing derivative methods; original smooth constructors remain unchanged.
- Native integration: three registrations in existing `algebra/concrete/CCDRFinitePathAlgebra.java`, using the same CFSOperatorVariation carrier and MathTool/typed AlgebraFlow.
- Java: `groupimp/src/test/java/mathematics/numbers/CFSBoundaryExactTest.java`, eight new methods. They compare native functionals at seven rational points inside the certified interval, test legacy agreement, insertion/removal, invalid domains, spectral nonlinearity, higher-order constraint failure, all new native queries and289 diagonal cases with the exact moment bounds.
- Independent oracle: `tools/test_cfs_boundary_exact.py`, six Fraction tests, including seven-point one-sided polynomial interpolation directly from spectral definitions, moment identities and the noncommuting competitor. This is independent code, not independent human review.
- Current input commit: `6c307832a44003bfbb541a4e81dfe8249f75f298`. Untouched baseline Maven1232 tests passed before edits. Changed-source focused27 and full1240 tests passed, zero failures/errors/skips; full32 Python tests and104 reference fixtures passed. Full Maven elapsed553.315 seconds. No existing test source was changed.
- Execution used native Maven on JDK17.0.21.1+2/Maven3.9.11. SHA256 comparison of569 executed/delivered source and verification files found zero mismatches. No manual javac substitution, commit or push. Logs/XML and commands are preserved in the session evidence archive and packaged repository checkpoint.
