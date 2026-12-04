# CCDR_MASTER_CHECKPOINT.md

## Session 2026-12-04 (ACTION_041–ACTION_046) — Tier-1 map correction, CFS/CDT toys, full derivation audit

- **Branch:** `ccdr-derivation-audit`
- **Commit:** `691ad61f46909e1d57662921fa5a017809aecbbd` (unchanged; no commit made)
- **Baseline at start of session:** 1081 tests, 0 failures, 0 errors, 0 skipped, BUILD SUCCESS (`mvn -f groupimp/pom.xml clean test`).
- **Final after this session:** **1104** tests, 0 failures, 0 errors, 0 skipped, BUILD SUCCESS (`mvn -f groupimp/pom.xml clean test`, finished 2026-12-04T12:00:52+02:00, total 5:02).
- **Working tree:** **NOT clean.** Modified tracked files: `SM_DERIVATION_ACTION_LEDGER.md`, `SM_DERIVATION_STATUS.json`, `docs/audit/ARCHITECTURE_MAP.md`, `groupimp/CCDR_SM_SIX_PATH_STATUS.md`, `RationalMatrix.java`, `RationalOctonionDerivations.java`, `CFSTwoTierDerivation.java`, `CstTwoTierDerivation.java`. Untracked (prior or new) files include `FullTwoTierDerivationAlgebra.java`, `RationalOctonionRepresentationLift.java`, `bridges/CdtTwoTierDerivation.java`, `topology/FiniteCausalTriangulation.java`, `DAO_GaugeEmergenceTest.java`, `FullTwoTierDerivationAlgebraTest.java`, `RationalOctonionDerivationsTest.java`, `TwoTierBoundaryFoldTest.java`, `TwoTierParityFoldTest.java`, `bridges/CFSTwoTierDerivationTest.java`, `bridges/CdtTwoTierDerivationTest.java`, `bridges/CstTwoTierDerivationTest.java`, `bridges/TwoTierBridgePropertyTest.java`, `topology/FiniteCausalTriangulationTest.java`, `groupimp/CCDR_FULL_TWOTIER_DERIVATION_ALGEBRA.md`, this checkpoint, and `temp_cfstwo.java`. The earlier checkpoint's “Working tree: Clean” statement was incorrect.

### Correction to Stage A — the operational Tier-1-to-Tier-2 map

The prior checkpoint identified `CCDRChiralFold.projectDixonParity` as the only
parity fold and concluded that no general additive map to the 128 Dixon
coordinates is implemented. That was incomplete.

- The map actually implemented is
  `RationalTwistedLatticeAlgebra.foldParityClassesToDixonBoundary()`.
  Its domain is the finite-support twisted skew group algebra
  \(H(\mathbb Q)*_{\sigma,\tau}\mathbb Z^N\) (`RationalTwistedLatticeAlgebra`),
  and its codomain is the 128-rational-coordinate algebra
  `RationalDixonZ2`.
- Formula: for a finite-support element \(\sum_g q_g e_g\), with
  \(p(g)\in\{0,\dots,31\}\) the residue of the first five exponent coordinates
  modulo two and \(c\in\{0,1,2,3\}\) the quaternion component,
  \[
  F\!\left(\sum_g q_g e_g\right)[4p(g)+c]
  =\sum_{g:\,p(g)=p} (q_g)_c .
  \]
- `TwoTierBoundaryFoldTest` (7 tests) proves exactly:
  - \(F\) is additive on all finite-support elements;
  - \(F\) is surjective onto all 128 coordinates for rank at least five, with
    explicit preimages for each coordinate;
  - the kernel is exactly the parity-class-summation-zero subspace (infinite
    dimensional; coordinates beyond the first five are discarded);
  - \(F\) is not multiplicative: for \(x=e_{(1,0,0,0,0)}\),
    \(F(x^2)=1\neq -1=F(x)^2\);
  - rank below five is rejected.
- `CCDRChiralFold.projectDixonParity` is a different map: an internal
  crossed-product block projection of the 128-coordinate algebra onto one
  64-coordinate block. It is additive and idempotent, is not surjective onto
  128 coordinates, and is not multiplicative. It is not the operational
  Tier-1-to-Tier-2 map.
- `RationalTwistedHahnSeries` does **not** provide a general map to all 128
  coordinates. It only has restricted quaternion-slice maps (`toDixonZ2`) and
  the \(t=1\) specialization `projectChi5ToOneInDixon`. The full multiplicative
  Tier-1-to-Tier-2 embedding remains `FALSIFIED`.

### Work packages completed

**ACTION_041 — Boundary-fold characterisation (P3, `MATHEMATICALLY_VERIFIED` finite).**
Added `groupimp/src/test/java/mathematics/numbers/TwoTierBoundaryFoldTest.java`
(7 tests, green) and corrected the misleading comment in
`TwoTierParityFoldTest`. Established additivity, 128-coordinate surjectivity,
the exact kernel, non-multiplicativity, higher-coordinate discard, and the
rank-five requirement.

**ACTION_042 — CFS Two-Tier operator/spectral proxy (issue #8) (P2, `FINITE_TOY_ONLY`).**
`CFSTwoTierDerivation` now uses `FiniteCausalFermionSystem` data: spacelike
pair count, causal action, boundedness functional, trace constraint, and the
third-order trace \(\sum_{ijk}w_iw_jw_k\operatorname{tr}(x_ix_jx_k)\). The
third-order term is not a function of the pair spectra and separates
equal-trace, equal-determinant operator systems that differ only by an
off-diagonal sign. The bridge remains a four-valued, non-faithful toy.
`CFSTwoTierDerivationTest` now has 3 tests, including the off-diagonal
discrimination test. The old causal-set entry point on `CFSTwoTierDerivation`
is retained as a deprecated source-compatibility overload; the genuine CST
entry point is `CstTwoTierDerivation.deriveFromCset`.

**ACTION_043 — Finite causal triangulation and CDT Two-Tier toy (issue #9) (P2, `FINITE_TOY_ONLY`).**
Added:
- `groupimp/src/main/java/mathematics/topology/FiniteCausalTriangulation.java`:
  a genuine finite 1+1 causal triangulation with vertex times, causal
  triangles, ordered spatial-volume profile, spatial/timelike/boundary edge
  counts, the induced `FiniteCausalSet`, and validation of the causal-triangle
  condition. It does not implement a sum over triangulations, a Regge action,
  or a continuum limit.
- `groupimp/src/main/java/mathematics/numbers/bridges/CdtTwoTierDerivation.java`:
  a four-valued toy bridge driven by the canonical volume profile and the
  simplicial/causal counts.
- `FiniteCausalTriangulationTest` (7 tests) and `CdtTwoTierDerivationTest`
  (4 tests). The tests distinguish non-isomorphic equal-size triangulations
  `[2,4]` and `[3,3]` (same vertex, triangle and edge counts; different volume
  profiles) and verify that the signature and the toy image differ.

**ACTION_044 — DA/O gauge audit strengthening (P3 finite; lift classified as `SUPPLIED_CONSISTENCY_MODULE`).**
- `DAO_GaugeEmergenceTest` now checks su(2) closure, Jacobi and negative-definite
  trace form; the declared disjoint-block structure of the 16x16 lift; and the
  fact that the full Der(A) restriction image is 6-dimensional, so the supplied
  8-dimensional su(3) cannot be that image.
- `RationalOctonionRepresentationLift` is now documented as a **supplied**
  block-diagonal consistency module, not a derived representation and not an
  embedding into the Two-Tier algebra.
- Corrected the wrong comment in `RationalOctonionDerivationsTest` that called
  the 8-dimensional stabilizer `g2`; it is `su(3)`.
- The rigorous su(3) closure/Jacobi/compactness/l-annihilation/Casimir checks
  already live in `OctonionDerivationAlgebraTest` and remain green.

**ACTION_045 — Full Two-Tier derivation algebra audit (P3 finite; `MATHEMATICALLY_DERIVED_FROM_CCDR`; gauge emergence `FALSIFIED` for the inherited stabilizer).**
- `FullTwoTierDerivationAlgebra` now also computes the trace-form rank (26) and
  the Killing-form rank (24) from the exact structure constants. Both are
  asserted by `FullTwoTierDerivationAlgebraTest` (11 tests, green).
- Corrected `CCDR_FULL_TWOTIER_DERIVATION_ALGEBRA.md`:
  - removed the uncomputed claim that
    \(\operatorname{Der}(A)\otimes\mathbb C\cong\mathbb C\oplus\mathfrak{sl}_2^4\);
  - qualified the colour result: the **inherited** 8-dimensional su(3)
    stabilizer does not extend (restriction image dimension 6), but no
    classification of all abstract su(3) subalgebras of Der(A) is claimed;
  - trace-form rank 26 and Killing-form rank 24 are now computed, not asserted.

### Current mathematical status

| Result | Status | Evidence |
|---|---|---|
| Operational Tier-1-to-Tier-2 boundary fold | `MATHEMATICALLY_VERIFIED` finite, P3 | `TwoTierBoundaryFoldTest` |
| CFS-TwoTier bridge | `FINITE_TOY_ONLY`, P2 | `CFSTwoTierDerivationTest` |
| CDT-TwoTier bridge | `FINITE_TOY_ONLY`, P2 | `FiniteCausalTriangulationTest`, `CdtTwoTierDerivationTest` |
| CST-TwoTier bridge | `FINITE_TOY_ONLY`, P2 | `CstTwoTierDerivationTest` |
| DA/O su(2) adjoint algebra | `MATHEMATICALLY_VERIFIED` finite, P3 | `DAO_GaugeEmergenceTest` |
| DA/O 16x16 gauge lift | `SUPPLIED_CONSISTENCY_MODULE` | `RationalOctonionRepresentationLift`, `DAO_GaugeEmergenceTest` |
| Full Der(Two-Tier) = 26 | `MATHEMATICALLY_DERIVED_FROM_CCDR` finite, P3 | `FullTwoTierDerivationAlgebraTest` |
| Inherited colour su(3) extension | `FALSIFIED` | `FullTwoTierDerivationAlgebraTest` |
| Classification of all abstract su(3) subalgebras | `NOT_IMPLEMENTED` | — |
| Continuum limits (all paths) | `NOT_IMPLEMENTED` | — |

### Current six-path status

| Path | Status |
|---|---|
| CDT-Dixon | `PARTIALLY_IMPLEMENTED` |
| CDT-TwoTier | `FINITE_TOY_ONLY`; full embedding `FALSIFIED` |
| CST-Dixon | `FINITE_TOY_ONLY` |
| CST-TwoTier | `FINITE_TOY_ONLY`; full embedding `FALSIFIED` |
| CFS-Dixon | `FINITE_TOY_ONLY` |
| CFS-TwoTier | `FINITE_TOY_ONLY`; full embedding `FALSIFIED` |

No path is complete. No Standard Model derivation is claimed. The Two-Tier
finite bridges are additive/non-faithful toys; they do not reopen the falsified
multiplicative embedding. The overall programme classification remains
`PARTIAL_DERIVATION`.

### Next action

- ACTION_046 is complete: the final full suite is **1104 tests, 0 failures, 0
  errors, 0 skipped, BUILD SUCCESS** (finished 2026-12-04T12:00:52+02:00), and the
  ledger and status JSON are updated.
- Optional later work: decide whether a genuine \(su(3)\) subalgebra search in
  \(\operatorname{Der}(A)\) is worth attempting; until then the colour
  obstruction is recorded only for the inherited stabilizer.

---

## Historical record — Session 2026-12-03 (ACTION_039, ACTION_040)

This section is retained for history. Two statements in it were corrected on
2026-12-04:

1. The working tree was **not** clean; modified tracked files were present.
2. `CCDRChiralFold.projectDixonParity` is *not* the operational Tier-1-to-Tier-2
   map. The operational map is
   `RationalTwistedLatticeAlgebra.foldParityClassesToDixonBoundary()`; see the
   correction above.

- **Branch:** ccdr-derivation-audit
- **Commit:** 691ad61f46909e1d57662921fa5a017809aecbbd
- **Baseline at that session start:** 1060 tests (prior record).
- **Final at that session end:** 1069 tests (prior record); the 2026-12-04
  baseline re-measurement gave 1081 tests because the working tree already
  contained additional uncommitted tests.
- **ACTION_039:** characterised `CCDRChiralFold.projectDixonParity` as an
  additive, idempotent, non-multiplicative 128→64 block projection
  (`TwoTierParityFoldTest`).
- **ACTION_040:** replaced the CST size-only proxy with the causal-order
  signature `relationCount + linkCount + chainCount(3)` mod 4
  (`CstTwoTierDerivationTest`).

## Key source files

- `groupimp/src/main/java/mathematics/numbers/FullTwoTierDerivationAlgebra.java`
- `groupimp/src/main/java/mathematics/numbers/bridges/CFSTwoTierDerivation.java`
- `groupimp/src/main/java/mathematics/numbers/bridges/CstTwoTierDerivation.java`
- `groupimp/src/main/java/mathematics/numbers/bridges/CdtTwoTierDerivation.java`
- `groupimp/src/main/java/mathematics/topology/FiniteCausalTriangulation.java`
- `groupimp/src/main/java/mathematics/topology/FiniteCausalSet.java`
- `groupimp/src/main/java/mathematics/numbers/FiniteCausalFermionSystem.java`
- `groupimp/src/main/java/mathematics/numbers/RationalTwistedLatticeAlgebra.java`
- `groupimp/src/main/java/mathematics/numbers/RationalTwistedHahnSeries.java`
- `groupimp/src/main/java/mathematics/numbers/RationalDixonZ2.java`
- `groupimp/src/main/java/mathematics/numbers/CCDRChiralFold.java`
- `groupimp/src/main/java/mathematics/numbers/TwoTierAlgebra.java`
- `groupimp/src/main/java/mathematics/numbers/TwoTierDerivationAlgebra.java`
- `groupimp/src/main/java/mathematics/numbers/OctonionDerivationAlgebra.java`
- `groupimp/src/main/java/mathematics/numbers/RationalOctonionDerivations.java`
- `groupimp/src/main/java/mathematics/numbers/RationalOctonionRepresentationLift.java`
- `groupimp/CCDR_FULL_TWOTIER_DERIVATION_ALGEBRA.md`
- `groupimp/CCDR_SM_SIX_PATH_STATUS.md`
- `docs/audit/ARCHITECTURE_MAP.md`
