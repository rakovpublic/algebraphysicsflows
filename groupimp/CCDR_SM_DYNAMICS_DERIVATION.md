# CCDR Standard Model — Dynamics Derivation

Status: **finite Dirac, heat-kernel and propagator computations are `MATHEMATICALLY_VERIFIED` in the finite model. There is no continuum limit, no Seeley–DeWitt curvature expansion, no orientability or Poincaré duality, no massless pole, and no CCDR-derived dynamics for CDT, CST or CFS. Continuum dynamics is `NOT_ESTABLISHED`.**

This report records the exact finite dynamics and the precise point at which the continuum derivation stops.

---

## 1. The finite Dirac operator

The implemented finite spectral triple lives on 128 rational coordinates. The exact verified signs are:

\[
\gamma^2=I,\qquad J^2=I,\qquad D^2=I,
\]
\[
\{J,\gamma\}=0,\qquad \{D,\gamma\}=0,\qquad [J,D]=0.
\]

The operator \(D\) is a sign-one involution. Consequences:

- \(\operatorname{rank}D=128\);
- \(\ker D=\{0\}\);
- there are no zero modes and no chiral zero modes.

The claim that the finite Dirac operator supplies chiral zero modes is `FALSIFIED` (`FiniteDiracZeroModeAuditTest`).

The Higgs direction in the finite triple is an explicit ansatz. `higgsDirectionIsAnsatz()` returns `true`. The finite triple does not derive the Higgs field.

---

## 2. Finite heat kernel and spectral action

`FiniteSpectralActionAudit` proves exactly:

\[
\operatorname{Tr}\bigl(e^{-tD^2}\bigr)=128e^{-t}.
\]

Because \(D^2=I\), every even heat-kernel coefficient is the same:

\[
a_{2n}=128\qquad(n\ge0).
\]

For a polynomial spectral function \(f(x)=\sum_k f_k x^k\),

\[
\operatorname{Tr}f\!\left(\frac{D^2}{\Lambda^2}\right)
=128\sum_k f_k\Lambda^{-2k}.
\]

This is an exact finite computation. It is not a continuum spectral action.

What is missing:

- a Seeley–DeWitt curvature expansion \(a_2\sim\int R\), \(a_4\sim\int(R^2,\dots)\);
- orientability (a Hochschild cycle);
- Poincaré duality;
- a continuum limit;
- a derivation of the Einstein–Hilbert or Yang–Mills terms.

Because \(D^2=I\), the finite model cannot by itself distinguish \(a_2\) from \(a_4\); every even moment has the same trace. Claiming a curvature expansion from this data would be fabricated.

---

## 3. Finite propagator

`FinitePropagatorAudit` proves exactly

\[
G(m^2)=(D^2+m^2I)^{-1}=\frac{I}{1+m^2},\qquad m^2\ge0.
\]

The propagator equation

\[
(D^2+m^2I)G(m^2)=I
\]

is verified by direct matrix multiplication for several values of \(m^2\). The propagator is scalar.

Because \(D^2=I\), the denominator at \(m^2=0\) is \(1\), not \(0\). Therefore:

- there is no massless pole;
- there is no continuum lightlike pole;
- the finite model does not produce a physical massless propagator.

This is `FALSIFIED` for the claim that the finite propagator supplies a massless pole (`FinitePropagatorAuditTest`).

---

## 4. CDT dynamics

No CDT-specific dynamics is implemented:

- no causal triangulation ensemble;
- no foliation operator;
- no transfer matrix;
- no CDT action;
- no continuum limit.

The finite simplicial topology is generic. It is not CDT dynamics. The CDT-Dixon path is `PARTIALLY_IMPLEMENTED` at best.

---

## 5. CST dynamics

`FiniteCausalSet` and `MyrheimMeyerDimension` implement exact finite poset observables:

- reflexive-transitive closure;
- antisymmetry and cycle rejection;
- intervals, links, chains, antichains;
- product grids and causal diamonds;
- ordering fractions and the Myrheim–Meyer estimator.

Exact ordering fractions for \(d=1,\dots,5\) are

\[
1,\quad \frac12,\quad \frac{8}{35},\quad \frac{1}{10},\quad \frac{128}{3003}.
\]

The estimator inverts each exact value.

What is missing:

- a continuum limit;
- a sprinkling-to-manifold theorem;
- causal-set dynamics;
- a CCDR-derived CST action;
- a derivation of the Standard Model.

The CST branch is `FINITE_TOY_ONLY`. An arbitrary finite poset need not have an integer dimension, and no manifold-like continuum limit is claimed.

---

## 6. CFS dynamics

`FiniteCausalFermionSystem` implements Finster's causal Lagrangian on \(2\times2\) real symmetric operators with spin dimension \(n=1\). The exact branches are:

\[
L=0\quad\text{(complex conjugate pair)},
\]
\[
L=\frac{T^2-4D}{2}\quad\text{(real same-sign pair)},
\]
\[
L=\frac{T^2}{2}\quad\text{(real opposite-sign pair)}.
\]

Exact sample values:

- action \(713/250\);
- trace constraint \(3/5\);
- corrected boundedness \(998101/62500\).

The previously reported \(1354601/125000\) is the sum of squared moduli, not the CFS boundedness functional. That moment uses \(2D\) on the complex-eigenvalue branch; the square of the spectral weight, required for boundedness, uses \(4D\). See `../docs/derivations/CFS_DAO/FINITE_OPERATOR_VARIATIONS.md` for the correction and defining identity. Both quantities are non-negative.

At \(2\times2\), a non-real conjugate pair always has equal modulus, so lightlike separation cannot occur. The class reports only spacelike/timelike; it does not invent a lightlike branch.

What is missing:

- the full causal fermion system;
- a continuum limit;
- a CCDR-derived CFS action;
- a derivation of the Standard Model.

The CFS branch is `FINITE_TOY_ONLY`.

---

## 7. What would count as a dynamics derivation

A genuine continuum dynamics derivation would need:

1. a continuum limit of the finite Dirac operator or causal structure;
2. a Seeley–DeWitt or equivalent curvature expansion;
3. a derivation of the gravitational and gauge kinetic terms;
4. a massless pole or a mechanism that produces one;
5. a derivation of the Higgs potential and its parameters;
6. a derivation of the fermion masses and mixings;
7. a consistency with the observed Lorentzian causal structure.

None of these is established.

---

## 8. Verdict

The finite dynamics is exact but toy-like. The continuum dynamics is `NOT_ESTABLISHED`.

- finite Dirac: `MATHEMATICALLY_VERIFIED`, trivial kernel;
- finite heat kernel: `MATHEMATICALLY_VERIFIED`, no curvature expansion;
- finite propagator: `MATHEMATICALLY_VERIFIED`, no massless pole;
- CDT: `PARTIALLY_IMPLEMENTED`, no dynamics;
- CST: `FINITE_TOY_ONLY`;
- CFS: `FINITE_TOY_ONLY`;
- continuum dynamics: `NOT_IMPLEMENTED` / `UNRESOLVED`.

Any claim of a continuum derivation from the current finite data would be unsupported.

---

## 9. Reproduce

```
mvn -f groupimp/pom.xml -q test -Dtest=FiniteDiracZeroModeAuditTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteSpectralActionAuditTest
mvn -f groupimp/pom.xml -q test -Dtest=FinitePropagatorAuditTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteCausalSetTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteCausalFermionSystemTest
mvn -f groupimp/pom.xml -q test -Dtest=CCDRDynamicalDerivationTest
```
