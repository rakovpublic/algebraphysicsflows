# Finite causal-set incidence calculus

**Status:** the finite inversion theorem below is PROVED; exact native implementation and independent finite tests are supplied. No continuum correspondence or physical field equation follows from it.

Let (P,<=) be a finite partially ordered set with n>0 elements, using the repository's validated reflexive-transitive order. Its labelling need not be a linear extension. Define

\[
Z_{xy}=1_{x\le y},\quad C=Z-I.
\]

For k>=1, (C^k)_(xy) counts strict k-step chains x=x_0<x_1<...<x_k=y. This follows inductively from matrix multiplication: choosing the penultimate element partitions the chains. No strict chain can have n steps in an n-element partial order; hence C^n=0, without any sorted-label assumption.

The finite geometric-series identity therefore proves

\[
\mu=I-C+C^2-\cdots+(-C)^{n-1},\qquad Z\mu=\mu Z=I.
\]

The inverse is unique. Its entries satisfy the interval recurrence

\[
\mu(x,x)=1,\qquad
\mu(x,y)=-\sum_{x\le z<y}\mu(x,z)\quad(x<y),
\]

and vanish on incomparable pairs. This order-theoretic construction is independent of CDT incidence boundaries and of the CFS causal spectral relation.

`CSTIncidenceCalculus` constructs Z from the actual order, sums the powers exactly and verifies nilpotency and both inverse identities. `CCDRFinitePath.cst-zeta` and `.cst-mobius` use the existing RationalMatrix carrier, OperationRegistration, MathTool and typed flow. There is no new registry or matrix abstraction.

Checks include all 64 generating subsets of the six forward pairs on four labels, compared with an independent interval-recurrence oracle; a reverse-labelled diamond with mu(bottom,top)=1; antichains; and the empty representation boundary. Mathematically the empty poset has a unique empty incidence operator. The current native rational matrix type requires positive dimensions, so this primitive explicitly rejects the empty case rather than changing that API or returning a fake 1x1 answer.

Relabelling by a permutation matrix P conjugates both Z and mu; this follows directly from their entries and the uniqueness of the inverse. It is not a continuum approximation theorem. Retarded kernels, scalar actions, faithful manifold sprinklings and an algebraic matter action require further definitions. The same finite order calculation is a shared spacetime primitive for CST–DA/O and CST–Two-Tier, not a transfer of a result between their independent algebras.

Source: `groupimp/src/main/java/mathematics/topology/CSTIncidenceCalculus.java`. Tests: `MandateFiniteDynamicsExactTest` and `tools/test_mandate_exact.py`.
