# CCDR Standard Model — Six-Path Status

## Current authoritative reconciliation — input6c307832, task054 (2026-12-07)

All six paths remain physically **UNRESOLVED**, with zero complete SM derivations. Current independent records are docs/derivations/{CDT,CST,CFS}_{DAO,TWOTIER}/PATH_STATUS.md (from repository root); authoritative source/test checkpoint is docs/audit/GEMMA_PROGRESS.md. Older tables below are retained historical audit evidence, not current claims that finite actions/transfer operators or ternary classification are absent.

| Route | Current finite result | Next physical dependency |
|---|---|---|
| CDT–DA/O | Own cochain tensor action, strip transfer/tail mathematics, actual octonion products | CDT dynamics/refinement/continuum and selected physical module |
| CST–DA/O | Own order-link tensor action, incidence inversion, actual octonion products | Order differential/matter dynamics, continuum and chiral selection |
| CFS–DA/O | Own Hessian tensor action, smooth constraints and new one-sided support/rank/spectral germs | Noncommuting minimizing measure and independent octonionic physical action |
| CDT–Two-Tier | Own cochain tensor action, actual boundary product, exact binary/ternary splitting | CDT physical action/refinement and admissible boundary module |
| CST–Two-Tier | Own order-link tensor action, independent boundary tensors | Order-derived physical module/descent and continuum |
| CFS–Two-Tier | Own Hessian tensor action plus shared new CFS right-germ/minimizer-obstruction theorem | Noncommuting CFS minimum and independent physical boundary action/descent |

The new commuting-support minimizer obstruction applies only to the stated CFS H=C^2,n=1,T!=0 problem; it transfers neither DA/O nor Two-Tier matter conclusions. The old ordinary-Der-only su(3) obstruction is not extended to the282D ternary space, now proved gl16(Q) direct-sum Der(A). Exact native weak tensor actions supersede four-valued signatures as the strongest finite actions, but neither is a physical SM coupling. Full embedding falsifications remain valid. All gauge/global group, physical Weyl spectrum, charges, generations, Higgs, anomalies of a derived spectrum, interactions and physical parameters remain unresolved.

---

## Historical audit below

Status: **all six paths audited. None is complete. CDT-Dixon is `PARTIALLY_IMPLEMENTED`; CST-Dixon and CFS-Dixon are `FINITE_TOY_ONLY`. All three Two-Tier paths now have explicit finite toy bridges (`FINITE_TOY_ONLY`), while the full Tier-1-to-Tier-2 multiplicative embedding remains `FALSIFIED`. The shared Two-Tier derivation algebra carries an exact abstract `su(3)` obstruction: its derived algebra splits into four 6-dimensional ideals, so no non-zero `su(3)` embeds. The earlier `sl_2^8` certificate and the degree-four-field reading of the 12-dimensional block are withdrawn. The shared Two-Tier multiplication-operator algebra is exactly `M_64(Q(i))` (dimension 8192), while its raw 254-dimensional generator span is not Lie closed. No equivalence between any two paths is established.**

The six paths are independent. A result obtained in one path is not attributed to another. The shared algebra is a common carrier, not a common derivation.

---

## 1. Status matrix

| Path | Approach A: Dixon / octonionic | Approach B: Two-Tier hybrid |
|---|---|---|
| **CDT** | `PARTIALLY_IMPLEMENTED` | `FINITE_TOY_ONLY` (full embedding `FALSIFIED`) |
| **CST** | `FINITE_TOY_ONLY` | `FINITE_TOY_ONLY` (full embedding `FALSIFIED`) |
| **CFS** | `FINITE_TOY_ONLY` | `FINITE_TOY_ONLY` (full embedding `FALSIFIED`) |

### Status definitions

- `PARTIALLY_IMPLEMENTED`: some path-specific structures exist, but the path's defining dynamics or derivation is absent.
- `FINITE_TOY_ONLY`: an exact finite model exists; no continuum limit, no path-specific CCDR dynamics, no physical derivation.
- `BLOCKED`: a proved obstruction prevents the path from proceeding under its current definition.
- `FALSIFIED`: an explicit exact counterexample disproves the stated construction.

---

## 2. CDT-Dixon

**Status:** `PARTIALLY_IMPLEMENTED`.

What exists:

- The shared exact Dixon algebra `RationalDixonZ2`.
- Finite simplicial topology (`FiniteSimplicialComplex` and related classes).
- A finite 1+1 causal triangulation carrier (`FiniteCausalTriangulation`): vertex times, causal triangles, spatial-volume profile, spatial/timelike/boundary edges, and the induced causal set.
- The finite Dirac spectral triple with \(D^2=I\) (`FiniteDiracSpectralAction`).
- The chiral fold as crossed-product block parity (`CCDRChiralFold`).
- Exact finite heat kernel and propagator (`FiniteSpectralActionAudit`, `FinitePropagatorAudit`).

What is missing:

- No sum over causal triangulations and no Regge action.
- No foliation operator or CDT transfer matrix.
- No CDT-specific chirality operator.
- No continuum limit.
- No derivation of the Standard Model from CDT data.

The finite Dirac operator has a trivial kernel, so it supplies no chiral zero modes. The fold is not the Dirac grading. These are falsifications, not implementation gaps.

Evidence: `NativeDixonZ2AlgebraTest`, `DixonZ2GradingTest`, `FiniteCausalTriangulationTest`, `FiniteDiracZeroModeAuditTest`, `CCDRFoldChiralityAuditTest`, `FiniteSpectralActionAuditTest`, `FinitePropagatorAuditTest`.

---

## 3. CDT-TwoTier

**Status:** `FINITE_TOY_ONLY`; the full embedding is `FALSIFIED`.

The full embedding of the nonassociative Tier 1 algebra into the associative Tier 2 ring is `FALSIFIED` by the exact associator

\[
[i,j,l]=(ij)l-i(jl)=2kl\neq0.
\]

An injective multiplicative map into an associative algebra would force associativity. Therefore no CDT-TwoTier construction that assumes the full embedding can be valid.

What survives:

- The operational additive boundary map
  `RationalTwistedLatticeAlgebra.foldParityClassesToDixonBoundary()`, from the
  finite-support twisted lattice algebra onto all 128 Dixon coordinates (rank at
  least five). It is additive and surjective, but not multiplicative.
- The quaternion-slice inclusion \(\mathbb H(\mathbb Q)\hookrightarrow A\) and \(\mathbb H(\mathbb Q)\hookrightarrow B\).
- The faithful Q-linear regular representation, which is not multiplicative.
- Restricted non-faithful maps such as `TwoTierBridge`, defined only on the complex scalar slice.
- A finite CDT toy bridge `CdtTwoTierDerivation` driven by the volume profile and
  simplicial/causal counts of `FiniteCausalTriangulation`. It is four-valued,
  non-faithful, and has no continuum limit.

The E3 associator quotient is zero for the full algebra, so it does not provide a nontrivial associative target either.

Evidence: `TwoTierEmbeddingObstructionTest`, `TwoTierMultiplicationAlgebraTest`, `TwoTierBoundaryFoldTest`, `TwoTierBridgeTest`, `TwistedHahnMalcevNeumannStructureTest`, `FiniteCausalTriangulationTest`, `CdtTwoTierDerivationTest`.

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

**Status:** `FINITE_TOY_ONLY`; the full embedding is `FALSIFIED`.

The same full-embedding obstruction applies. The CST data can be mapped into the Dixon algebra and then through the restricted scalar-slice bridge, but this is not a multiplicative embedding into the associative Tier 2 ring. No CST-specific Two-Tier dynamics or gauge derivation exists.

A finite toy bridge `CstTwoTierDerivation` maps an isomorphism-invariant causal-order
signature (relation count, link count, 3-chain count) modulo four to one of four
Dixon coordinates. It distinguishes non-isomorphic causal sets of equal
cardinality, but it is four-valued, non-faithful, and has no continuum limit.

Evidence: `TwoTierEmbeddingObstructionTest`, `TwoTierBridgeTest`, `FiniteCausalSetTest`, `CstTwoTierDerivationTest`.

---

## 6. CFS-Dixon

**Status:** `FINITE_TOY_ONLY`.

What exists:

- Finster's causal Lagrangian on \(2\times2\) real symmetric operators with spin dimension \(n=1\) (`FiniteCausalFermionSystem`).
- Exact closed-form branches:
  - \(L=0\) for a complex conjugate pair;
  - \(L=(T^2-4D)/2\) for a real same-sign pair;
  - \(L=T^2/2\) for a real opposite-sign pair.
- Exact action example \(713/250\), trace constraint \(3/5\), corrected boundedness example \(998101/62500\). The formerly reported \(1354601/125000\) summed squared eigenvalue moduli rather than the square of the spectral weight; it is not the CFS boundedness functional. See `../docs/derivations/CFS_DAO/FINITE_OPERATOR_VARIATIONS.md`.
- The sum of squared moduli uses \(2D\) on the complex-eigenvalue branch, not the invalid \(T^2-2D\) shortcut. The boundedness integrand instead uses \(4D\) there.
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

**Status:** `FINITE_TOY_ONLY`; the full embedding is `FALSIFIED`.

The full-embedding obstruction applies. The CFS finite data can be passed through the restricted scalar-slice bridge, but no multiplicative embedding or gauge derivation exists.

A finite toy bridge `CFSTwoTierDerivation` uses exact CFS operator/spectral data:
the causal action, the boundedness functional, the trace constraint, the
spacelike pair count, and the third-order trace
\(\sum_{ijk} w_i w_j w_k \operatorname{tr}(x_i x_j x_k)\), which is not fixed by
the pair spectra. The signature is reduced modulo four. It is a finite
fingerprint, not an algebra homomorphism and not a Standard Model derivation.

Evidence: `TwoTierEmbeddingObstructionTest`, `TwoTierBridgeTest`, `FiniteCausalFermionSystemTest`, `CFSTwoTierDerivationTest`.

---

## 8. Shared versus path-specific

### Shared (does not imply equivalence)

- `RationalOctonion`, `RationalQuaternion`, `RationalDixonZ2`, `RationalTwistedHahnSeries`, `RationalTwistedLatticeAlgebra`.
- `FiniteDiracSpectralAction`.
- `CCDRChiralFold`.
- `TwoTierAlgebra`, `TwoTierDerivationAlgebra`, `FullTwoTierDerivationAlgebra`, `TwoTierOperatorAlgebra`.
- Committed tests for the algebraic carriers.

### Path-specific

- **CDT:** `FiniteCausalTriangulation`, `CdtTwoTierDerivation`; no CDT sum, transfer matrix or continuum dynamics.
- **CST:** `FiniteCausalSet`, `MyrheimMeyerDimension`, `CstTwoTierDerivation`.
- **CFS:** `FiniteCausalFermionSystem`, `CFSTwoTierDerivation`.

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
| Full \(\dim_{\mathbb Q}\operatorname{Der}(A)\) | 26 | `FullTwoTierDerivationAlgebra` |
| Mixed derivations | 16 | `FullTwoTierDerivationAlgebra` |
| Grading-preserving / reversing | \(18 / 8\) | `FullTwoTierDerivationAlgebra` |
| Centre / derived algebra | \(2 / 24\) | `FullTwoTierDerivationAlgebra` |
| Trace-form / Killing-form ranks | \(26 / 24\) | `FullTwoTierDerivationAlgebra` |
| Octonion restriction image / kernel | \(6 / 6\) | `FullTwoTierDerivationAlgebra` |
| Inherited colour extension | 3 | `FullTwoTierDerivationAlgebra` |
| Derived algebra \(s\): exhibited ideals | four ideals of dimension \(6\) | `TwoTierGaugeEmbeddingAnalysis` |
| Derived algebra \(s\): Killing inertia | non-compact, nullity \(0\) | `TwoTierGaugeEmbeddingAnalysis` |
| Derived algebra \(s\): rank | 8 | `TwoTierGaugeEmbeddingAnalysis` |
| Eight rational 3-dimensional factors | `FALSIFIED` as a certificate | square-free degree is not an eigenbasis |
| Abstract \(\mathfrak{su}(3)\) embedding | `FALSIFIED` | every ideal summand has dimension \(6<8\) |
| Compact \(\mathfrak{su}(2)\) embedding | `VERIFIED_EXACT` | inertia \((0,3,0)\), not \((2,1,0)\) |
| Split \(\mathfrak{sl}(2,\mathbb R)\) | `VERIFIED_EXACT`, separate from compact | inertia \((2,1,0)\) |
| Full commuting SM gauge algebra | `FALSIFIED` for \(g=\operatorname{Der}(A)\) | no \(\mathfrak{su}(3)\) factor |
| Raw multiplication-operator span | \(254\), **not** Lie closed | `TwoTierOperatorAlgebra` (witness \([L_1,L_2]\)) |
| Multiplication algebra \(M(A)\) | \(M_{64}(\mathbb Q(i))\), dimension \(8192\) | `TwoTierOperatorAlgebra` |
| Operator Lie closure | \(gl_{64}(\mathbb Q(i))\), dimension \(8192\) | `TwoTierOperatorAlgebra` |
| Operator-algebra centre / derived | \(2 / 8190\) | `TwoTierOperatorAlgebra` |

The full derivation algebra is not the factor-wise 10-dimensional algebra: it
includes 16 mixed directions. The colour \(su(3)\) stabilizer has dimension 8.
The restriction image of the full \(\operatorname{Der}(A)\) on \(\mathbb O\) has
dimension 6, so the inherited colour stabilizer cannot lie in it; its
intersection with the image is 3-dimensional. This falsifies the gauge-emergence
claim for the inherited colour sector.

The derived algebra \(s=[g,g]\) is semisimple of dimension 24, but it is not a
sum of eight rational 3-dimensional factors. A centroid element has no rational
eigenvalue. Its minimal polynomial is divisible by the irreducible quadratics
\(t^2-4t+8\), \(t^2-12t+72\) and \(t^2-18t+130\), and the kernels are ideals of
dimensions 6, 6 and 12. The claim
\(s\otimes\overline{\mathbb Q}\cong\mathfrak{sl}_2(\mathbb C)^8\) is withdrawn:
a square-free factor's degree is not a count of rational eigenspaces. The
12-dimensional kernel is not simple and does not have a degree-four-field
centroid: exact centroid idempotents split it into two 6-dimensional ideals. Hence
\[
s=I_1\oplus I_2\oplus I_3\oplus I_4,\qquad \dim I_j=6.
\]
Each \(I_j\) is a form of \(\mathfrak{sl}_2\) over a quadratic centroid field.
Because \(\mathfrak{su}(3)\) is simple of dimension 8 and every \(I_j\) has
dimension 6, every component of a homomorphism \(\mathfrak{su}(3)\to s\) is zero;
abstract \(\mathfrak{su}(3)\) is `FALSIFIED`. A compact \(\mathfrak{su}(2)\)
(inertia \((0,3,0)\)) and a split \(\mathfrak{sl}(2,\mathbb R)\)
(inertia \((2,1,0)\)) are exhibited separately. A central direction exists and is
not physical hypercharge. This concerns the shared Two-Tier algebra and is not
transferred to the Dixon branches.

The left/right multiplication operators of the Two-Tier algebra were also
audited exactly (`TwoTierOperatorAlgebra`). Their raw span is \(254=2\cdot128-2\)
and is **not** a Lie subalgebra: an exact modulo-prime witness leaves the span.
The closed object is the associative multiplication algebra. The factorisations
\(B=H\otimes D\) and \(A=C\otimes B\) (with \(C=\mathbb Q(i)\)) are verified
entrywise, and the factor and reduced closures give
\[
M(A)=M_{64}(\mathbb Q(i)),\qquad \dim_{\mathbb Q}M(A)=8192,
\]
with Lie closure \(gl_{64}(\mathbb Q(i))\), centre \(C\cdot I\) (dimension 2)
and derived algebra \(sl_{64}(\mathbb Q(i))\) (dimension 8190). This is a
structural statement about the shared carrier; it derives no Standard Model
gauge group, representation, or quantum number.

---

## 10. Overall verdict

No path is complete. The strongest exact results are finite algebraic and finite toy-model computations. The physical Standard Model content is not derived in any path. The full Two-Tier embedding is falsified, and the inherited colour stabilizer does not extend. The shared derived algebra splits into four ideals of dimension 6, each a form of \(sl(2)\) over a quadratic field. That is not eight rational copies of \(su(2)\), and it excludes abstract \(su(3)\) exactly. Compact \(su(2)\) and split \(sl(2,\mathbb R)\) are both present and are distinguished by Killing inertia.

The correct status is:

- **CDT-Dixon:** `PARTIALLY_IMPLEMENTED`, no Standard Model derivation.
- **CDT-TwoTier:** `FINITE_TOY_ONLY`, full embedding `FALSIFIED`, abstract `su(3)` `FALSIFIED` in the shared derivation algebra.
- **CST-Dixon:** `FINITE_TOY_ONLY`, no Standard Model derivation.
- **CST-TwoTier:** `FINITE_TOY_ONLY`, full embedding `FALSIFIED`, abstract `su(3)` `FALSIFIED` in the shared derivation algebra.
- **CFS-Dixon:** `FINITE_TOY_ONLY`, no Standard Model derivation.
- **CFS-TwoTier:** `FINITE_TOY_ONLY`, full embedding `FALSIFIED`, abstract `su(3)` `FALSIFIED` in the shared derivation algebra.

---

## 11. Reproduce

```
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierMultiplicationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierDerivationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierEmbeddingObstructionTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierBoundaryFoldTest
mvn -f groupimp/pom.xml -q test -Dtest=FullTwoTierDerivationAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierGaugeEmbeddingAnalysisTest
mvn -f groupimp/pom.xml -q test -Dtest=TwoTierOperatorAlgebraTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteCausalSetTest
mvn -f groupimp/pom.xml -q test -Dtest=CstTwoTierDerivationTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteCausalFermionSystemTest
mvn -f groupimp/pom.xml -q test -Dtest=CFSTwoTierDerivationTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteCausalTriangulationTest
mvn -f groupimp/pom.xml -q test -Dtest=CdtTwoTierDerivationTest
mvn -f groupimp/pom.xml -q test -Dtest=FiniteDiracZeroModeAuditTest
mvn -f groupimp/pom.xml -q test -Dtest=CCDRFoldChiralityAuditTest
```
