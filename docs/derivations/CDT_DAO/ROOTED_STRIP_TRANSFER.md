# Exact rooted causal-strip dynamics: a conditional 1+1 model

**Status:** finite identities PROVED below and implemented exactly; this is an explicitly chosen model, not a derived four-dimensional CDT action, a matter construction, or a Standard Model derivation. Its spacetime calculation is usable with either algebraic route, without identifying those algebras.

## 1. Definitions and assumptions

A spatial state is a positive integer length l. A one-step strip from l to m is defined combinatorially by a word containing l symbols U and m symbols D, starting with U. We use counting measure on these words. U and D record the two orientations of triangles in a foliated 1+1 strip. Rooting removes the cyclic starting-point ambiguity **by definition of this word ensemble**; no claim of a bijection to the repository's strict abstract simplicial complexes is used. Length-one/two loops and generalized cellulations are allowed. Establishing a geometric gluing equivalence under stricter manifold/simplicial conventions would be a separate theorem.

The triangle count is N=l+m. We choose a dimensionless fugacity 0<=g<1, independent of either algebra. For g>0 the specified action is S=-N log(g), giving weight exp(-S)=g^N. This is a model input; it is not computed Regge curvature. At g=0 all strip weights vanish, a useful degenerate algebraic boundary, not a finite-action ensemble.

We retain intermediate and boundary lengths 1,...,M when building finite matrices. Matrix entries are rows=initial length, columns=final length; composition sums over retained intermediate lengths with counting measure.

## 2. Counting and transfer entries

After the initial U, choose l-1 of l+m-1 positions for the remaining U's. Thus

\[
N_{lm}=\binom{l+m-1}{l-1},\qquad T_{lm}(g)=N_{lm}g^{l+m}.
\]

This is a bijective count of the defined words, so the formula is a theorem for this ensemble. Java computes the binomial with arbitrary-precision integers and the weight with the native Rational scalar. Exhaustive binary-word enumeration supplies an independent finite oracle.

The elementary identity N_lm/l=N_ml/m proves

\[
H T=T^t H,\quad H_{ll}=1/l.
\]

H is positive definite for every finite M. Hence T is self-adjoint in the specified weighted finite inner product. This is not a physical Hilbert-space or reflection-positivity derivation.

## 3. Exact finite time blocking and its obstruction

Time blocking in the retained state space is the actual sum

\[
B_{ln}=\sum_{m=1}^M T_{lm}T_{mn}=(T_M^2)_{ln}.
\]

No target spectral dimension or affine coupling map is inserted. For any matrix in the putative family c T_M(g'), its first two lengths obey the necessary identity

\[
R(B)=2B_{11}B_{22}-3B_{12}B_{21}=0.
\]

At M=2 the input matrix is

\[
T_2=\begin{pmatrix}g^2&g^3\\2g^3&3g^4\end{pmatrix}.
\]

Direct multiplication gives

\[
R(T_2^2)=-2g^{10}(1+5g^2+9g^4)<0\quad (g>0).
\]

**Conclusion (PROVED):** with this cutoff and this fixed length basis, exact time blocking is not c T_2(g') for any real c,g'. At g=1/4 the exact residual is -345/134217728. This falsifies the one-coupling-plus-normalization ansatz for this specified model, not every possible CDT coarse-graining or state redefinition. A vanishing residual alone would not establish family membership. In particular, this calculation supplies no beta function, fixed point, or continuum limit for the physical CDT program.

## 4. Controlled cutoff errors

The negative-binomial series, convergent for 0<=g<1, gives

\[
\sum_{m\ge1}T_{lm}=\left(\frac g{1-g}\right)^l-g^l.
\]

Subtracting the finite row sum gives the **exact** omitted one-step row mass. It is nonnegative; finite partial sums approach it monotonically. Uniform boundedness of these row sums over l changes at g=1/2: the supremum is finite for g<=1/2 and infinite for g>1/2. This is an l-infinity kernel bound, not a demonstrated physical critical exponent or RG fixed point.

For fixed endpoints let a_m=T_lm T_mn. Then

\[
\frac{a_{m+1}}{a_m}=g^2\frac{(l+m)(m+n)}{m(m+1)}=:q_m.
\]

For positive l,n, q_m is nonincreasing, since it is the product g^2(1+l/m)(1+(n-1)/(m+1)). Therefore, if q_(M+1)<1,

\[
0\le\sum_{m>M}a_m\le\frac{a_{M+1}}{1-q_{M+1}}.
\]

The implementation rejects the bound when that sufficient ratio condition fails; it does not return a fabricated finite error. For every fixed l,n and g<1, sufficiently large M meets the condition. At g=0 the tail is exactly zero. These bounds control the stated one-/two-step quantities only, not arbitrary long-time limits or geometric refinement.

## 5. Native implementation and evidence

- Algorithm: `groupimp/src/main/java/mathematics/topology/CDTStripTransfer.java`.
- Existing owner: `algebra/concrete/CCDRFinitePathAlgebra.java`; six registered `strip-*` operations, through original OperationRegistration, MathTool and AlgebraFlow.
- Exact unit, negative and typed-flow tests: `MandateFiniteDynamicsExactTest`.
- Independent Fraction/combinatorial checks: `tools/test_mandate_exact.py`.

All assumptions (dimension, rooting, cellulation scope, measure, weight, boundary convention and cutoff) are exposed. No algebraic matter representation is selected by this calculation. Next dependencies: choose/derive a physically justified CDT ensemble and refinement transformation; establish its actual geometric correspondence; derive a spacetime-to-algebra action separately in CDT–DA/O and CDT–Two-Tier.
