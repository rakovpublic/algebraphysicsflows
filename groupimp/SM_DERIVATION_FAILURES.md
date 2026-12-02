# SM_DERIVATION_FAILURES

Failures and negative results are preserved. Nothing here was rewritten as a success.

## F1 — Full two-tier embedding

- **Claim:** \((\mathbb C\otimes\mathbb H\otimes\mathbb O)\rtimes\mathbb Z_2\) embeds injectively and multiplicatively into the associative HMN ring.
- **Status:** `FALSIFIED`.
- **Reason:** injective multiplicative maps into associative targets force associativity. The source has \([i,j,l]=(ij)l-i(jl)=2KL\neq0\).
- **Evidence:** `TwoTierEmbeddingObstructionTest`, `TwistedHahnMalcevNeumannStructureTest`.
- **Consequence:** all Two-Tier paths (`CDT-TwoTier`, `CST-TwoTier`, `CFS-TwoTier`) are `BLOCKED`.

## F2 — Raw Dixon commutator as a gauge Lie algebra

- **Claim:** the commutator of the 64-coordinate Dixon algebra is a Lie algebra.
- **Status:** `FALSIFIED` (Jacobi).
- **Exact result:** commutator span is 63-dimensional over Q and closed under the commutator, but Jacobi fails on 7424 triples; first witness at span indices (0,1,3).
- **Evidence:** `DixonCommutatorClosureTest`.
- **Consequence:** the raw commutator cannot be reported as a derived gauge Lie algebra.

## F3 — Uncommitted refactor destroyed verified computations (historical; repaired)

- **Observed at session start:** the working tree had 70+ compile errors and had replaced `RestrictedColorStabilizer` (348 lines) with a placeholder, `DerivedGaugeObstruction` with `return true`/`return false`, deleted `dot` operations, and replaced `RationalDixonZ2Algebra` with a duplicate octonion carrier.
- **Repair:** archived the diff to `C:\Users\dmytr\AppData\Local\Temp\opencode\sm_archive\tracked_changes.patch`; restored tracked files to committed baseline `2dda921`; quarantined non-compiling untracked scaffolding under `groupimp/docs/quarantine/2026-12-02_broken_scaffold/`.
- **Verification:** `mvn -f groupimp/pom.xml test` → 969 tests, 0 failures.
- **Do not** re-apply the archived patch wholesale.

## F4 — Placeholder “derivation” classes

- Quarantined classes hardcoded results, e.g. heat-kernel coefficients \(1,1/2,1/4\), `checkAnomaly()` returning `false`, and flows returning `Rational.ONE` regardless of input.
- These are preserved only as historical artifacts and are not compiled or treated as derivations.

## F5 — Chiral zero modes from the finite Dirac operator

- **Claim:** the finite Dirac operator supplies chiral zero modes.
- **Status:** `FALSIFIED`.
- **Exact result:** the implemented `D` is a sign-one involution, so \(D^2=I\), \(\operatorname{rank}D=128\), and \(\ker D=\{0\}\). No zero modes exist.
- **Evidence:** `FiniteDiracZeroModeAuditTest`.

## F6 — Fold chirality identified with Dirac grading

- **Claim:** `CCDRChiralFold` selects the chirality used by the finite Dirac triple.
- **Status:** `FALSIFIED`.
- **Exact result:** the fold selects crossed-product block parity, while `gamma` grades the octonion index. The fold-even block contains both \(\gamma=+1\) and \(\gamma=-1\) directions.
- **Evidence:** `CCDRFoldChiralityAuditTest`.

## F7 — Joint Standard Model gauge representation on the occupation module

- **Claim:** the historical construction yields \(SU(3)\times SU(2)_L\times U(1)_Y\) with correct fermion representations.
- **Status:** `FALSIFIED` (adopted from the committed historical audit, re-verified in the baseline suite).
- **Reasons:** the weak adjoint has no doublet; the proposed weak plane is not invariant; dictionary hypercharge does not commute with color; the color derivations do not commute with the finite Dirac data; the occupation module is complex dimension 8 while the color module is two copies of the 8-dim octonion module.
- **Evidence:** `CCDRGaugeResolutionTest` (18 tests), `DerivedGaugeObstruction`.
