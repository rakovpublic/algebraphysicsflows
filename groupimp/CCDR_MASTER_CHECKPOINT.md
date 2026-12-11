# CCDR_MASTER_CHECKPOINT.md

## Session 2026-12-05 — build repair and exact Two-Tier ideal decomposition

- **Branch:** `ccdr-derivation-audit`
- **Starting HEAD:** `71bdf5f0cf23de2510a3c59b82db5a8fa6b39062`. The reported
  working tree was clean; `stash@{0}` still holds an older unrelated entry.
- **Baseline failure.** `mvn -f groupimp/pom.xml clean test` at that HEAD failed
  with 16 compile errors. Four JUnit test classes had been committed under
  `src/main/java` while JUnit is `scope=test`. They were deleted: their content
  was not evidence (`DAOInvarianceTest` used zero matrices,
  `DixonRepresentationVerificationTest` used arbitrary dummy matrices,
  `TwoTierControlTest` called nonexistent APIs, and
  `TwoTierDerivedIdealStructureTest` was an empty placeholder).
- **Derivation-algebra regression repaired.** HEAD had changed the octonion
  index map from the even `A = C⊗B` indices `2*o` to `0..7` and rewrote the
  kernel/colour constraints inconsistently, producing two Der(A) test failures.
  The parent-verified constraints were restored. `FullTwoTierDerivationAlgebraTest`
  is 15/15.
- **Complete irreducibility.** The bounded centroid heuristic was replaced by
  `PolynomialIrreducibility`, a complete exact Kronecker enumeration over `Q`,
  with `UNRESOLVED` guards where the enumeration is not completed. A transposed
  Vandermonde index was found and fixed; it had misclassified the reducible
  quartic `x^4-20x^3+168x^2-584x+740` as irreducible. Exact controls are in
  `PolynomialIrreducibilityTest`.
- **Centroid certificate.** The audit now checks centroid identity, closure,
  commutativity, generator degree equal to centroid dimension, complete
  irreducibility, and reports a nontrivial idempotent as an exact non-field
  certificate.
- **Exact decomposition.** `s = I1 ⊕ I2 ⊕ I3 ⊕ I4`, with every `dim I_j = 6`.
  Each `I_j` is simple and a form of `sl(2)` over a quadratic centroid field;
  the audit certifies an element with minimal polynomial `t^2-6t+10`. The union
  of two summands (the old 12-dimensional block) has centroid `Q(i) x Q(i)`,
  not a field. Its generic minimal polynomial is
  `(t^2-6t+10)(t^2-14t+74)`; the earlier degree-four-field claim is withdrawn.
- **Abstract `su(3)`.** `FALSIFIED`. `su(3)` is simple of dimension 8, while
  every ideal summand has dimension 6, so every component of a homomorphism
  `su(3) -> s` is zero. The same holds in `g = Z ⊕ s`. This is an exact
  structural obstruction, not a failed search, and it is distinct from the
  separately falsified inherited colour stabilizer.
- **DA/O audit.** The derived colour action
  (`RestrictedColorStabilizer` through `WittGaugeAction`, two copies of the
  8-dimensional octonion module) spans a different 8-dimensional subspace from
  the supplied `RationalOctonionRepresentationLift` (union rank 16). The
  supplied block lift is not a derivation restriction. A tautological
  ideal-membership assertion was replaced by the real Witt-vacuum check.
- **Tests:** `mvn -f groupimp/pom.xml clean test` → **1132 tests, 0 failures,
  0 errors, 0 skipped, BUILD SUCCESS** (2026-12-05T12:05:34+02:00).
- **Commits:** `4b25a58` (Two-Tier decomposition and classifier), `01f6ed5`
  (DA/O separation). Documentation reconciliation is the final step of this
  session.
- **Next task:** reconcile the remaining six-path records with these results
  and keep continuum limits marked `NOT_IMPLEMENTED` in every path.

### ACTION_049 — DA/O gauge-action audit (computed colour Casimir, supplied weak su(2))

- **Colour su(3) Casimir computed, not hard-coded.** `WittGaugeAction.su3Casimir`
  now evaluates `RestrictedColorStabilizer.casimir()` (built from the eight
  restricted octonion-stabilizer generators and their trace form). The derived
  eigenvalue is **2/3** on the colour fundamental and **0** on the singlets; the
  former hard-coded `4/3` was the Gell-Mann normalization (a rescaling of the
  generators) and is withdrawn as a derived value.
- **Weak su(2) is supplied, not derived.** `su2Casimir` is documented as a
  supplied-module value (on a doublet `T3^2 = Tx^2 = Ty^2 = 1/4`, so the second
  `Tx^2` term stands for `Ty^2`); `su2IsDerivedOnIdeal()` is `false`. Of the three
  quaternion-adjoint su(2) generators, two (the I and K adjoints) have nonzero
  `HistoricalIdealInvariance` residual, so the weak action does not preserve the
  16D ideal and no derived weak gauge action exists on it.
- **Derived vs supplied classification.** `WittGaugeAction.classification()`
  marks `isospin`, `hypercharge`, `weakSwap`, `colorCycle`, `representationLabel`
  as `SUPPLIED_INPUT`, and `su3Casimir`, `historicalResidual` as
  `DERIVED_FROM_IDEAL_ACTION`.
- **16D ideal.** The Witt vacuum `(1 + i_C l)/2` is idempotent; the 16 occupation
  states are independent (rank 16); all eight colour generators preserve the span
  (two copies of the 8D octonion module); the weak su(2) does not.
- **Tests:** `DAOGaugeActionAuditTest` (6) added; `CCDRDerivationUpgradeTest`
  corrected (`4/3` → `2/3` for the derived colour Casimir).
- **No Standard Model gauge action is derived on the ideal.**

### ACTION_050 — Derived central u(1) and `su(3) ⊕ u(1)` on the 16D ideal

- `DAOColorU1Centralizer` proves the central complex phase preserves the 16D
  occupation ideal exactly (augmented rank 16, no residual). Its coordinate
  restriction `J` is a `16 x 16` matrix with `J^2 = -I`, rank 16, trace 0, and
  `J^T G + G J = 0`; it commutes with all eight derived colour generators.
- `{J, T_a}` has rank 9 and one-dimensional centre, so a derived
  `su(3) ⊕ u(1)` exists on the ideal.
- The supplied hypercharge `Y` fails 7 of 8 colour commutators and is not
  proportional to `J`. The real commutant is 24-dimensional, so the central
  `u(1)` is not unique; `J` is not the physical hypercharge.
- **Tests:** `DAOColorU1CentralizerTest` (5); full suite 1143 green.

### ACTION_051 — Exact colour commutant `C` and metric-skew algebra `k`

- **`C`:** one exact rational system (eight colour generators against all
  `16 x 16` entries). `dim C = 24`; `C` is closed under product, unital, and
  semisimple (trace-form rank 24). Centre 3; primitive central idempotents of
  ranks 4 and 12 with factor dimensions 16 and 8, so
  `C ≅ M4(R) ⊕ M2(C)` exactly.
- **`k`:** combined commutator plus metric-skew system (not a filter of an
  arbitrary commutant basis). `dim k = 10`; closed under bracket; compact
  (`k ⊂ so(G)` for `G = B^T B`); centre 1; derived 9; Killing rank 9 and
  negative semidefinite. Derived label `su(2)^3 ⊕ u(1)` from the exact
  invariants plus the dimension classification of compact simple algebras.
- **`J`:** lies in `C ∩ k`, `J^2 = -I`, rank 16; the `k`-centre element has
  rank 12, so `J` is not the centre.
- **Compact `su(2)`:** explicit triples in `k` are independent, closed,
  3-dimensional derived, and negative definite. They are
  `DERIVED_MODULE_SYMMETRY`, not the physical weak group.
- **Supplied weak data:** `weakSwap`, `isospin`, `[T3,T1]`, and hypercharge are
  all outside `C`. The real triple is a non-compact `sl(2,R)` with Killing
  form `diag(2,-2,2)`; the standard supplied complex `SU(2)` Casimir remains
  `3/4` on a doublet, the unweighted real square sum is `1/4`, and the
  invariant real Casimir is `3/8`. The three values are exact and distinct.
- **Lie-centre correction:** the centre system must contract the input index
  (`sum_a c_{ab}^c x_a = 0`); contracting the output index computes the
  codimension of the derived algebra instead. The corrected system gives
  centre 1, and the test directly verifies that the centre element commutes
  with every `k` basis vector.
- **Withdrawal:** the non-compiling 128-dimensional
  `TwoTierOperatorAlgebraSearchTest` was withdrawn to
  `groupimp/docs/quarantine/2026-12-05_withdrawn_operator_search/` and recorded
  as `WITHDRAWN` (not `FALSIFIED`).
- **Tests:** `DAOCommutantDerivationTest` (5), `DAOCommutantStructureTest` (8),
  `DAOGaugeActionAuditTest` (7), `CCDRDerivationUpgradeTest` (7); full suite
  1157 green.

### ACTION_052 — Two-Tier left/right operator algebra `M(A) = M_64(Q(i))`

- **Raw generator span.** The linear span of `{L_a, R_a : a ∈ A}` on the
  128-dimensional Two-Tier algebra is exactly
  `254 = 2·128 − dim Z(A)`. It is **not** a Lie subalgebra of `End(A)`: an
  explicit modulo-prime witness `[L1, L2]` on the reduced algebra `B` leaves the
  span.
- **Factorisation.** `B = H ⊗ D` (dimension 64) and `A = C ⊗ B` (dimension 128,
  `C = Q(i)`) are verified entrywise from the multiplication table. Hence the
  multiplication algebras factor as `M(B) = M(H) ⊗ M(D)` and
  `M(A) = M(C) ⊗ M(B)`.
- **Factor closures.** `M(H) = End(H)` (16), `M(D) = End(D)` (256); the
  quaternion Lie closure is exactly 7 over `Q` (the raw span is already closed).
- **Reduced Lie closure.** The Lie algebra generated by the multiplication
  operators of `B` is the full `gl(B)`, dimension `4096 = 64²`. Since it is
  contained in `M(B) ⊆ End(B)`, this proves `M(B) = End(B)` directly.
- **Full algebra.** `M(A) = C ⊗ End(B) = M_64(C)`, dimension `8192 = 2·64²`.
  The Lie algebra generated by all `L_a, R_a` is the same full matrix algebra
  (8192), with centre `C·I` (dimension 2) and derived algebra `sl_64(C)`
  (dimension 8190).
- **Exactness.** Factor closures are certified modulo the prime `1000003`;
  reaching the ambient bound `n²` proves equality over `Q`. The non-closure
  witness is a modular certificate; the small quaternion Lie closure is decided
  exactly over `Q`.
- **Scope.** Structural statement about the Two-Tier algebra only. No Standard
  Model gauge group, representation, or quantum number is derived.
- **Tests.** `TwoTierOperatorAlgebraTest` (12); full suite **1178 tests, 0
  failures, 0 errors, 0 skipped, BUILD SUCCESS** (2026-12-06).

## Session 2026-12-04 (Grok 4.7) — compact/split su(2) and the withdrawn sl_2^8 certificate

- **Branch:** `ccdr-derivation-audit`
- **Starting HEAD:** `94745742fc5b452d8f02f45d12c1cfacba3c87c0`
- **Correction:** `findSu2` no longer returns a Killing inertia of `(2,1,0)` as a compact `su(2)`. Compact and split real forms are separate statuses. Inertia uses hyperbolic 2×2 pivots; the old one-by-one off-diagonal pivot divides by zero on the standard `sl(2,R)` Killing matrix.
- **Withdrawn:** `s ⊗ Qbar ≅ sl_2(C)^8`. A square-free factor of degree 8 is not eight rational eigenvalues. The centroid operator has no rational eigenvalue. Its cyclic polynomial factors as `(t^2-4t+8)(t^2-12t+72)(t^2-18t+130)`, and the kernels are ideals of dimensions **6, 6 and 12**. *Superseded 2026-12-05:* the 12-dimensional kernel splits by exact centroid idempotents into two 6-dimensional ideals, so `s` has four 6-dimensional summands.
- **Abstract su(3):** `NOT_CLASSIFIED`. The 12-dimensional ideal is large enough to contain it. *Superseded 2026-12-05:* the 12-dimensional ideal splits, so abstract `su(3)` is `FALSIFIED`. The inherited octonion stabilizer remains a separate `FALSIFIED` extension.
- **Exhibited:** compact `su(2)` with inertia `(0,3,0)`, and split `sl(2,R)` with inertia `(2,1,0)`. The centre is not physical hypercharge.
- **Tests:** `mvn -f groupimp/pom.xml test -Dtest=TwoTierGaugeEmbeddingAnalysisTest,ThreeDimensionalLieAlgebraTest` → 15 tests, 0 failures. The full module suite was not re-run.
- **Next task:** split the 12-dimensional ideal. Restrict the invariant forms to that kernel and decide whether it is one simple real algebra or a sum of two 6-dimensional ideals. Only a decomposition into ideals of dimension less than 8 would make abstract `su(3)` `FALSIFIED`. Do not revive the square-free characteristic-polynomial count. *Completed 2026-12-05:* the block splits into two 6-dimensional ideals, and abstract `su(3)` is `FALSIFIED`.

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
| Classification of all abstract su(3) subalgebras | `FALSIFIED` (2026-12-05); was `NOT_IMPLEMENTED` | `TwoTierGaugeEmbeddingAnalysisTest` |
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
