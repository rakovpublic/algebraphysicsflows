# CCDR Standard Model — Six-Path Status

Status: **all six paths audited. None is complete. CDT-Dixon is `PARTIALLY_IMPLEMENTED`; CST-Dixon and CFS-Dixon are `FINITE_TOY_ONLY`; all three Two-Tier paths are `BLOCKED` by the falsified full embedding. No equivalence between any two paths is established.**

The six paths are independent. A result obtained in one path is not attributed to another. The shared algebra is a common carrier, not a common derivation.

---

## 1. Status matrix

| Path | Approach A: Dixon / octonionic | Approach B: Two-Tier hybrid |
|---|---|---|
| **CDT** | `PARTIALLY_IMPLEMENTED` | `BLOCKED` |
| **CST** | `FINITE_TOY_ONLY` | `BLOCKED` |
| **CFS** | `FINITE_TOY_ONLY` | `BLOCKED` |

### Status definitions

- `PARTIALLY_IMPLEMENTED`: some path-specific structures exist, but the path's defining dynamics or derivation is absent.
- `FINITE_TOY_ONLY`: an exact finite model exists; no continuum limit, no path-specific CCDR dynamics, no physical derivation.
- `BLOCKED`: a proved obstruction prevents the path from proceeding under its current definition.

---

## 2. CDT-Dixon

**Status:** `PARTIALLY_IMPLEMENTED`.

What exists:

- The shared exact Dixon algebra `RationalDixonZ2`.
- Finite simplicial topology (`FiniteSimplicialComplex` and related classes).
- The finite Dirac spectral triple with \(D^2=I\) (`FiniteDiracSpectralAction`).
- The chiral fold as crossed-product block parity (`CCDRChiralFold`).
- Exact finite heat kernel and propagator (`FiniteSpectralActionAudit`, `FinitePropagatorAudit`).

What is missing:

- No causal triangulation dynamics.
- No foliation operator or CDT transfer matrix.
- No CDT-specific chirality operator.
- No continuum limit.
- No derivation of the Standard Model from CDT data.

The finite Dirac operator has a trivial kernel, so it supplies no chiral zero modes. The fold is not the Dirac grading. These are falsifications, not implementation gaps.

Evidence: `NativeDixonZ2AlgebraTest`, `DixonZ2GradingTest`, `FiniteDiracZeroModeAuditTest`, `CCDRFoldChiralityAuditTest`, `FiniteSpectralActionAuditTest`, `FinitePropagatorAuditTest`.

---

## 3. CDT-TwoTier

**Status:** `BLOCKED`.

The full embedding of the nonassociative Tier 1 algebra into the associative Tier 2 ring is `FALSIFIED` by the exact associator

\[
[i,j,l]=(ij)l-i(jl)=2kl\neq0.
\]

An injective multiplicative map into an associative algebra would force associativity. Therefore no CDT-TwoTier construction that assumes the full embedding can be valid.

What survives:

- The quaternion-slice inclusion \(\mathbb H(\mathbb Q)\hookrightarrow A\) and \(\mathbb H(\mathbb Q)\hookrightarrow B\).
- The faithful Q-linear regular representation, which is not multiplicative.
- Restricted non-faithful maps such as `TwoTierBridge`, defined only on the complex scalar slice.

The E3 associator quotient is zero for the full algebra, so it does not provide a nontrivial associative target either.

Evidence: `TwoTierEmbeddingObstructionTest`, `TwoTierMultiplicationAlgebraTest`, `TwoTierBridgeTest`, `TwistedHahnMalcevNeumannStructureTest`.

---

## 4. CST-Dixon

**Status:** `FINITE_TOY_ONLY`.

What exists:

- Exact finite causal sets (`FiniteCausalSet`): reflexive-transitive closure, antisymmetry, cycle rejection, intervals, links, chains, antichains, product grids, causal diamonds, ordering fractions.
- The Myrheim–Meyer dimension estimator (`MyrheimMeyerDimension`).
- Exact ordering fractions for \(d=1,\dots,5\):
  \[
  1,\quad \frac12,\quad \frac{8}{35},\quad \frac{1}{10},\quad \frac{128}{3003}.
  \]
- Exact inversion of each value by the estimator.

What is missing:

- No continuum limit.
- No sprinkling-to-manifold theorem.
- No causal-set dynamics.
- No CCDR-derived CST branch.
- No Standard Model derivation from causal-set data.

The finite poset and estimator computations are exact, but they are a toy model. An arbitrary finite poset need not have an integer dimension.

Evidence: `FiniteCausalSetTest`, `MyrheimMeyerDimension`.

---

## 5. CST-TwoTier

**Status:** `BLOCKED`.

The same full-embedding obstruction applies. The CST data can be mapped into the Dixon algebra and then through the restricted scalar-slice bridge, but this is not a multiplicative embedding into the associative Tier 2 ring. No CST-specific Two-Tier dynamics or gauge derivation exists.

Evidence: `TwoTierEmbeddingObstructionTest`, `TwoTierBridgeTest`, `FiniteCausalSetTest`.

---

## 6. CFS-Dixon

**Status:** `FINITE_TOY_ONLY`.

What exists:

- Finster's causal Lagrangian on \(2\times2\) real symmetric operators with spin dimension \(n=1\) (`FiniteCausalFermionSystem`).
- Exact closed-form branches:
  - \(L=0\) for a complex conjugate pair;
  - \(L=(T^2-4D)/2\) for a real same-sign pair;
  - \(L=T^2/2\) for a real opposite-sign pair.
- Exact action example \(713/250\), trace constraint \(3/5\), boundedness example \(1354601/125000\).
- The complex-eigenvalue branch uses \(2D\), not the invalid \(T^2-2D\) shortcut.
- \(2\times2\) data cannot be lightlike; the class reports only spacelike/timelike.

What is missing:

- No continuum limit.
- No full causal fermion system.
- No lightlike separation at \(2\times2\).
- No CCDR-derived CFS dynamics.
- No Standard Model derivation.

Evidence: `FiniteCausalFermionSystemTest`.

---

## 7. CFS-TwoTier

**Status:** `BLOCKED`.

The full-embedding obstruction applies. The CFS finite data can be passed through the restricted scalar-slice bridge, but no multiplicative embedding or gauge derivation exists.

Evidence: `TwoTierEmbeddingObstructionTest`, `TwoTierBridgeTest`, `FiniteCausalFermionSystemTest`.

---

## 8. Shared versus path-specific

### Shared (does not imply equivalence)

- `RationalOctonion`, `RationalQuaternion`, `RationalDixonZ2`, `RationalTwistedHahnSeries`.
- `FiniteDiracSpectralAction`.
- `CCDRChiralFold`.
- `TwoTierAlgebra`, `TwoTierDerivationAlgebra`.
- Committed tests for the algebraic carriers.

### Path-specific

- **CDT:** generic finite simplicial topology only; no CDT dynamics.
- **CST:** `FiniteCausalSet`, `MyrheimMeyerDimension`.
- **CFS:** `FiniteCausalFermionSystem`.

The shared algebra cannot be used to claim a CST or CFS derivation. Any such claim is `NOT_ESTABLISHED`.

---

## 9. Two-Tier evidence

| Result | Value | Evidence |
|---|---|---|
| Full embedding | `FALSIFIED` | \([i,j,l]=2kl\neq0\) |
| Octonion associator span | 7 | `octonionAssociatorSpanDimension` |
| Full associator span | 112 | `getAssociatorSpanDimension` |
| Nucleus | 16 | `getNucleusDimension`, lower-bound check |
| Centre | 2 | `getCenterDimension` |
| Commutant | 2 | `getCommutantDimension` |
| Generator span | 254 | `getGeneratorSpanDimension` |
| Associator ideal | 128 | `getAssociatorIdealDimension` |
| E3 quotient | 0 | `getAssociatorQuotientDimension` |
| \(\operatorname{Der}(\mathbb O)\) | 14 | `TwoTierDerivationAlgebra` |
| \(\operatorname{Der}(\mathbb H)\) | 3 | `TwoTierDerivationAlgebra` |
| \(\operatorname{Der}(\mathbb O\rtimes\mathbb Z_2)\) | 7 | `TwoTierDerivationAlgebra` |
| Factor-wise derivations | 10 | `TwoTierDerivationAlgebra` |

The colour \(su(3)\) stabilizer has dimension 8. Every derivation of \(\mathbb O\rtimes\mathbb Z_2\) annihilates \(u\), so restriction to the even block gives a 7-dimensional image in \(\operatorname{Der}(\mathbb O)\); the colour stabilizer cannot lie in that image. The natural colour action does not extend to the crossed product by fixing \(u\).

---

## 10. Overall verdict

No path is complete. The strongest exact results are finite algebraic and finite toy-model computations. The physical Standard Model content is not derived in any path. The Two-Tier paths are blocked by a mathematical obstruction, not by a missing implementation.

The correct status is:

- **CDT-Dixon:** `PARTIALLY_IMPLEMENTED`, no Standard Model derivation.
- **CDT-TwoTier:** `BLOCKED`.
- **CST-Dixon:** `FINITE_TOY_ONLY`, no Standard Model derivation.
- **CST-TwoTier:** `BLOCKED`.
- **CFS-Dixon:** `FINITE_TOY_ONLY`, no Standard Model derivation.
- **CFS-TwoTier:** `BLOCKED`.

---

## 11. Reproduce

```
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierMultiplicationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierDerivationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierEmbeddingObstructionTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteCausalSetTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteCausalFermionSystemTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteDiracZeroModeAuditTest
mvn -f groupimp/pom.xml -q test -Dtest=CCDRFoldChiralityAuditTest
```
