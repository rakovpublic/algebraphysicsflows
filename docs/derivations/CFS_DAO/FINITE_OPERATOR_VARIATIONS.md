# Causal Fermion Systems: corrected boundedness and operator variations

CFS here means **Causal Fermion Systems**, never conformal field theory. Results concern the repository's exact n=1, 2x2 real-symmetric subclass on the complex Hilbert space C^2 with the usual inner product. They do not establish a continuum CFS vacuum, a constrained minimizer, or a gauge/matter identification.

## 1. Actual source definitions

`FiniteCausalFermionSystem.of` accepts a nonempty finite support of symmetric rational 2x2 operators x_i with det(x_i)<=0, and nonnegative rational weights of positive total mass. These conditions imply at most one positive and one negative eigenvalue. The universal measure is the specified atomic measure rho=sum_i w_i delta_(x_i); its support and weights are inputs, not a derived minimizing measure.

For full-rank support, the spin space S_x=x(C^2)=C^2 carries the standard CFS spin product -<u,xv>. In this special case the orthogonal Hilbert-space projection pi_x is the identity, so P(x,y)=pi_x y|_(S_y)=y and the closed chain is yx. Its spectrum agrees with xy. These elementary special-case definitions do not construct a physical fermionic projector or a continuum Dirac equation.

For z=xy let t=tr(z), d=det(z), Delta=t^2-4d. Valid support gives d>=0. Denote

\[
A=\sum_a|\lambda_a|^2=|(xy)^2|,\qquad B=(\sum_a|\lambda_a|)^2=|xy|^2.
\]

When Delta>=0 and d>=0, the eigenvalues are real with the same sign (allowing zero), hence A=t^2-2d and B=t^2. When Delta<0, the eigenvalues are a conjugate pair of common modulus sqrt(d), hence A=2d and B=4d. Thus

\[
L(x,y)=A-\tfrac12 B=\tfrac12\max(Delta,0)
\]

on this valid-support subclass. This also derives the exact branch formula used in the existing action. The legacy method `spectralWeightSquared` computes A, not B; its behavior is preserved for compatibility. The new `spectralWeightSumSquared` computes B.

## 2. Falsified boundedness implementation and correction

The CFS boundedness functional is

\[
\mathcal T(\rho)=\sum_{ij}w_iw_j B_{ij}.
\]

The baseline called the A method instead. This was a genuine mathematical error, despite the old expected-value test passing. For x=diag(2,-1), z=x^2=diag(4,1): A=17 but B=25. For x=diag(2,-1), y=[[0,1],[1,0]], the eigenvalues of xy are +/-i sqrt(2): A=4 but B=8. These are direct independent counterexamples to equating the two quantities.

For the repository's five-support example with weights 1/5, exact summation gives

| Quantity | Value |
|---|---:|
| Old sum of A, not the boundedness functional | 1354601/125000 |
| Correct boundedness functional, sum of B | 998101/62500 |
| Causal action, unchanged | 713/250 |

The correction changes the finite observable (and any downstream spectral signature using it). It does not alter the action or the legacy A method. The old incorrect expected boundedness value has been replaced, not hidden by weakening the test. A new test verifies the defining identity L=A-B/2 for every support pair.

## 3. Smooth-branch operator variations

Choose symmetric tangents v_i and x_i(s)=x_i+s v_i, keeping w fixed. Require det(x_i)<0 for every support point, ensuring an open admissible neighborhood. For every positive-weight pair require Delta_ij(0)!=0. This sufficient regularity condition is deliberately restrictive; the implementation does not claim that every Delta=0 direction is nondifferentiable.

Write, for x=x_i, y=x_j, u=v_i, v=v_j,

\[
t(s)=t_0+t_1s+t_2s^2,\quad t_0=tr(xy),\ t_1=tr(uy+xv),\ t_2=tr(uv).
\]

The 2x2 determinant polynomial has coefficients

\[
\det(x+su)=d_{x,0}+d_{x,1}s+d_{x,2}s^2,
\]

where d_(x,0)=det(x), d_(x,2)=det(u), and

\[
d_{x,1}=x_{00}u_{11}+u_{00}x_{11}-x_{01}u_{10}-u_{01}x_{10}.
\]

Multiplying the determinant polynomials gives d(s)=det(x(s))det(y(s)) with coefficients D_0,D_1,D_2. Hence

\[
Delta_1=2t_0t_1-4D_1,\qquad Delta_2=t_1^2+2t_0t_2-4D_2.
\]

Continuity and the finite number of support pairs imply a common neighborhood where all signs remain unchanged. On Delta_0<0, L vanishes identically locally. On Delta_0>0,

\[
L'(0)=Delta_1/2,\qquad L''(0)=Delta_2.
\]

Summing with w_iw_j gives the two implemented exact directional derivatives of the actual causal action. This is a proof of the formulas under the stated assumptions, independently of Java testing. The local function is quartic on these branches, so five-point derivative stencils give exact rational cross-checks, not a finite-difference approximation, for the chosen test points that remain on those branches.

## 4. Scope and next prerequisites

These are **unconstrained** operator variations. They do not solve the CFS causal variational principle with fixed volume, trace and boundedness constraints. A zero first derivative in one supplied direction would not prove stationarity in all admissible directions. Constrained tangent spaces, nonsmooth spectral strata, support creation/removal, continuum regularization, and Euler–Lagrange sufficiency remain unresolved. No gauge field follows from an arbitrary choice of basis in the spin spaces.

Implementation: `mathematics/topology/CFSCausalActionVariation.java`; registrations `CCDRFinitePath.cfs-operator-first-variation` and `.cfs-operator-second-variation` in the existing native owner. Tests: `MandateFiniteDynamicsExactTest`, `FiniteCausalFermionSystemTest`, and independent `tools/test_mandate_exact.py`. The same spacetime primitive may be used in either CFS route, but no DA/O–Two-Tier map is thereby constructed.
