# TWO_TIER_HYBRID_ALGEBRA_FAILURES

Historical failures are preserved, not rewritten.

## F1 — Full embedding of the nonassociative Tier 1 into the associative Tier 2

- **Claim investigated:** the crossed product \((\mathbb C\otimes\mathbb H\otimes\mathbb O)\rtimes\mathbb Z_2\) embeds as a multiplicative algebra into \(K((G;\sigma,\tau))\).
- **Result:** FALSIFIED.
- **Reason:** an injective multiplicative map into an associative target forces associativity of the source. Tier 1 has the exact nonzero associator \([i,j,l]=(ij)l-i(jl)=2KL\).
- **Evidence:** `TwoTierEmbeddingObstructionTest` (exact); `TwistedHahnMalcevNeumannStructureTest`; `RationalTwistedHahnMalcevNeumannAlgebra` law entry.
- **Consequences:** all three Two-Tier branch paths are `BLOCKED` at the full embedding. Only the quaternion-slice embedding (a proper associative subalgebra) survives.
- **What would reopen it:** new evidence that the intended map is not an injective multiplicative map but a restricted embedding, representation, quotient, or non-faithful map, stated precisely.

## F2 — Raw Dixon commutator as a Lie algebra

- **Claim investigated:** the commutator \([a,b]=ab-ba\) on the 64-coordinate Dixon algebra yields a Lie algebra suitable for gauge generators.
- **Result:** PARTIALLY FALSIFIED.
- **Exact computation:** the commutator span is 63-dimensional over \(\mathbb Q\) and is closed under the commutator, but the Jacobi identity fails on 7424 triples; first witness at span-basis indices (0,1,3).
- **Evidence:** `DixonCommutatorClosureTest`.
- **Consequence:** a closed bracket is not a Lie algebra. Gauge Lie-algebra claims require an additional construction (e.g. restriction to an associative/Lie subalgebra), not the raw commutator.

## F3 — Uncommitted refactor destroyed verified computations (historical, repaired)

- **Observed state at session start:** the working tree replaced `RestrictedColorStabilizer` (348 lines of exact computation) with a 69-line placeholder, replaced `DerivedGaugeObstruction` with `return true`/`return false` placeholders, deleted the `dot` operations, and replaced `RationalDixonZ2Algebra` with a duplicate octonion carrier. The module did not compile (70+ errors).
- **Action taken:** the diff was archived to `C:\Users\dmytr\AppData\Local\Temp\opencode\sm_archive\tracked_changes.patch`; tracked files were restored to the committed baseline `2dda921`; non-compiling untracked scaffolding was moved to `groupimp/docs/quarantine/2026-12-02_broken_scaffold/`.
- **Verification:** `mvn -f groupimp/pom.xml test` → 969 tests, 0 failures.
- **Do not** re-apply the archived patch wholesale.

## F4 — Placeholder "derivation" classes

- Quarantined classes contained literal placeholder results, e.g. spectral coefficients hardcoded as \(1, 1/2, 1/4\), `checkAnomaly()` returning `false`, and flows returning `Rational.ONE` regardless of input.
- These are not derivations and were excluded from compilation. They are preserved only as historical artifacts.
