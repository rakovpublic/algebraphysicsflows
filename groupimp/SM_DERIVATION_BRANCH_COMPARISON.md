# SM_DERIVATION_BRANCH_COMPARISON

> Historical comparison retained. Current six independent records and baseline6c307832 execution are reconciled in CCDR_SM_SIX_PATH_STATUS.md and ../docs/audit/GEMMA_PROGRESS.md. The absence-of-transfer/action/ternary-structure statements below are superseded by the actual finite strip transfer, six weak actions and gl16-plus-Der splitting. Embedding/ordinary-derivation obstructions remain valid with their stated hypotheses. Task054 adds only CFS boundary/minimization prerequisites; it does not equate any physical paths. All six remain physically unresolved.

Six paths are treated independently. No equivalence is asserted between any two paths. The statuses below are supported by the cited tests and source, not by prior reports.

## Matrix

| Branch | Approach A (Dixon / Octonionic) | Approach B (Two-Tier Hybrid) |
|---|---|---|
| **CDT** | `PARTIALLY_IMPLEMENTED` — shared Dixon algebra, finite simplicial topology, finite Dirac operator and fold exist; no CDT dynamics or CDT-specific chirality operator | `BLOCKED` — full embedding falsified; only the quaternion slice is available |
| **CST** | `FINITE_TOY_ONLY` — exact finite causal sets and the Myrheim–Meyer estimator implemented; no continuum limit, sprinkling theorem, or CCDR-derived CST dynamics | `BLOCKED` — full embedding falsified; only the quaternion slice is available |
| **CFS** | `FINITE_TOY_ONLY` — exact Finster causal Lagrangian on 2×2, \(n=1\) data; no continuum limit and no lightlike separation at 2×2 | `BLOCKED` — full embedding falsified; only the quaternion slice is available |

## What is shared versus path-specific

### Shared (does not imply equivalence of the paths)

- `RationalOctonion`, `RationalDixonZ2`, `RationalTwistedHahnSeries`: exact algebraic carriers.
- `FiniteDiracSpectralAction`: a finite 128-dimensional spectral triple.
- `CCDRChiralFold`: sign bookkeeping.
- Committed tests: `NativeOctonionAlgebraTest`, `NativeDixonZ2AlgebraTest`, `NativeTwistedHahnMalcevNeumannTest`, `CCDRDynamicalDerivationTest`, `CCDRGaugeResolutionTest`, `CCDRStandardModelPipelineTest`, `CCDRDerivationUpgradeTest`, `CCDRPhysicalDataValidationTest`, `CCDRStandardModelFlowTest`, `CCDRHistoricalInvarianceTest`.

### Path-specific

- **CDT:** none implemented beyond the generic finite simplicial topology. No causal triangulation dynamics, no foliation operator, no CDT transfer matrix.
- **CST:** `FiniteCausalSet` and `MyrheimMeyerDimension` implement exact finite poset observables and the dimension estimator. This is a finite toy model; no continuum limit or causal-set dynamics is claimed.
- **CFS:** `FiniteCausalFermionSystem` implements Finster's causal Lagrangian and action exactly on 2×2 operators with spin dimension \(n=1\). This is a finite toy model; no continuum limit is claimed, and 2×2 data cannot be lightlike.

Consequently the shared algebra cannot be used to attribute a result to CST or CFS. Any claim of a CST-Dixon or CFS-Dixon derivation is currently `NOT_ESTABLISHED`; the finite implementations do not change that.

## Comparison of the two approaches on the shared algebra

| Aspect | Approach A (Dixon) | Approach B (Two-Tier) |
|---|---|---|
| Carrier | \((Q(i)\otimes H(Q)\otimes O(Q))\rtimes Z_2\), 64 \(Q(i)\) coordinates | Represented subring \(H(Q)(t)\subset H(Q)((Z;\sigma,1))\) |
| Associative | No (exact associator \(2KL\)) | Yes (tested) |
| Full embedding A→B | — | `FALSIFIED` |
| Quaternion slice | Embeds in A | Embeds in B; round trip exact |
| Z2 grading | Block parity, verified for all 64×64 products | Not applicable to the represented subring |
| Gauge Lie algebra | Raw commutator closed but Jacobi fails; explicit compact \(g_2\) and \(su(3)\) derivations exist | No commutator construction registered; E3 associator quotient implemented but not faithful |
| Chirality | Fold sign bookkeeping; not the Dirac grading | Not implemented |
| Zero modes | None: \(D^2=I\) | Not applicable |

## Equivalence claims

None established. The only proven relation between the tiers is the partial quaternion-slice inclusion

\[
H(Q)\hookrightarrow A,\qquad H(Q)\hookrightarrow B,
\]

which is not an equivalence of the full algebras and does not extend to the octonion or odd-block directions.

## Evidence index

| Result | Test |
|---|---|
| Octonion arithmetic | `NativeOctonionAlgebraTest` |
| Dixon crossed product and grading | `NativeDixonZ2AlgebraTest`, `DixonZ2GradingTest` |
| Commutator span / Jacobi failure | `DixonCommutatorClosureTest` |
| HMN subring structure | `TwistedHahnMalcevNeumannStructureTest`, `NativeTwistedHahnMalcevNeumannTest` |
| Embedding obstruction | `TwoTierEmbeddingObstructionTest` |
| Fold vs Dirac chirality | `CCDRFoldChiralityAuditTest` |
| No chiral zero modes | `FiniteDiracZeroModeAuditTest` |
| Gauge sector and joint-representation failure | `CCDRGaugeResolutionTest` |
| Spectral triple signs and quartic | `CCDRDynamicalDerivationTest` |
| Octonion derivation algebra \(g_2\) and colour stabilizer | `OctonionDerivationAlgebraTest` |
| Supplied 16-state SM gauge module and anomalies | `StandardModelGaugeModuleTest` |
| Finite causal sets and Myrheim–Meyer estimator | `FiniteCausalSetTest` |
| Finite causal fermion system (2×2, \(n=1\)) | `FiniteCausalFermionSystemTest` |
| Electroweak vacuum and gauge masses | `StandardModelElectroweakSectorTest` |
| Finite heat kernel and spectral action | `FiniteSpectralActionAuditTest` |
| Finite Euclidean propagator | `FinitePropagatorAuditTest` |
| E3 associator quotient | `AssociativeQuotientTest` |
| CKM unitarity / Jarlskog | `CkmMixingAuditTest` |
| Yukawa mass relation | `StandardModelYukawaSectorTest` |
