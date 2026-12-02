# SM_DERIVATION_BRANCH_COMPARISON

Six paths are treated independently. No equivalence is asserted between any two paths. The statuses below are supported by the cited tests and source, not by prior reports.

## Matrix

| Branch | Approach A (Dixon / Octonionic) | Approach B (Two-Tier Hybrid) |
|---|---|---|
| **CDT** | `PARTIALLY_IMPLEMENTED` — shared Dixon algebra, finite simplicial topology, finite Dirac operator and fold exist; no CDT dynamics or CDT-specific chirality operator | `BLOCKED` — full embedding falsified; only the quaternion slice is available |
| **CST** | `NOT_IMPLEMENTED` — no causal-set construction, operator, or boundary condition in source | `BLOCKED` — full embedding falsified |
| **CFS** | `NOT_IMPLEMENTED` — CFS is not implemented and is not assumed to be CFT | `BLOCKED` — full embedding falsified |

## What is shared versus path-specific

### Shared (does not imply equivalence of the paths)

- `RationalOctonion`, `RationalDixonZ2`, `RationalTwistedHahnSeries`: exact algebraic carriers.
- `FiniteDiracSpectralAction`: a finite 128-dimensional spectral triple.
- `CCDRChiralFold`: sign bookkeeping.
- Committed tests: `NativeOctonionAlgebraTest`, `NativeDixonZ2AlgebraTest`, `NativeTwistedHahnMalcevNeumannTest`, `CCDRDynamicalDerivationTest`, `CCDRGaugeResolutionTest`, `CCDRStandardModelPipelineTest`, `CCDRDerivationUpgradeTest`, `CCDRPhysicalDataValidationTest`, `CCDRStandardModelFlowTest`, `CCDRHistoricalInvarianceTest`.

### Path-specific

- **CDT:** none implemented beyond the generic finite simplicial topology. No causal triangulation dynamics, no foliation operator, no CDT transfer matrix.
- **CST:** nothing implemented.
- **CFS:** nothing implemented.

Consequently the shared algebra cannot be used to attribute a result to CST or CFS. Any claim of a CST-Dixon or CFS-Dixon derivation is currently `NOT_ESTABLISHED`.

## Comparison of the two approaches on the shared algebra

| Aspect | Approach A (Dixon) | Approach B (Two-Tier) |
|---|---|---|
| Carrier | \((Q(i)\otimes H(Q)\otimes O(Q))\rtimes Z_2\), 64 \(Q(i)\) coordinates | Represented subring \(H(Q)(t)\subset H(Q)((Z;\sigma,1))\) |
| Associative | No (exact associator \(2KL\)) | Yes (tested) |
| Full embedding A→B | — | `FALSIFIED` |
| Quaternion slice | Embeds in A | Embeds in B; round trip exact |
| Z2 grading | Block parity, verified for all 64×64 products | Not applicable to the represented subring |
| Gauge Lie algebra | Raw commutator closed but Jacobi fails | No commutator construction registered |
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
