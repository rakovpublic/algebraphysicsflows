# Session 16 — CCDR → SM campaign, Tasks 123–160 (interim report)

Repository `rakovpublic/algebraphysicsflows`, branch `ccdr-derivation-audit`. Date: 2026-12-08.

**Verdict.** The Standard Model is **not derived**. No gate N1–N6 is met on any path P1–P6. This session mainly produced **new obstructions**: no native taste-singlet chirality from the doubled Hodge route, gauge-blind overlap indices, and no native weak doublet or Z₆ from the octonion colour centraliser. It also produced two **positive structural results**: a nonzero foliated-CDT index law in 3D, and an exact Wilson plaquette action from tr D_U⁴.

## 1. Toolchain and repository reconciliation

| Item | Result |
|---|---|
| Java | Temurin 17.0.21.1 (`/tmp/ccdr-java-toolchain/jdk`, not on default PATH) |
| Maven | 3.9.11, offline (`-o`), `~/.m2` populated |
| Live HEAD | `214ab77ad0b258c863b531d8815cc367ebe1bd52`, parent `c094ed498ddd9b2cc9def0eb90d1dd3c99cf2015`, 2026-12-08 17:21:20 +0200, message "upd" |
| Author/committer | `Your Name <you@example.com>` (placeholder identity; unsigned). Parent `d4fa528c` was by dmytro. Not rewritten. |
| Session-15 state | **Fully committed**: `c094ed4` + session-15 patch is byte-identical to `214ab77`. The checkpoint's "UNCOMMITTED" wording is stale. |
| task119 manifest | 28 files, all sha256 match the live tree |
| Remote CI | None observed; none claimed |

## 2. Results by task (grades P0–P5)

### P1 CDT–DA/O (primary route)

| Task | Result | Grade |
|---|---|---|
| 123 Doubled primal–dual complex | Dual coboundary d̃ = ε dᵀ, D̃ = −ε(d − dᵀ). The Hodge sign pattern H = diag(+1,−1,−1) gives H D̃ H = −D, so Γ⋆ = [[0,H],[H,0]] is an involution with {Γ⋆, D⊕D̃} = 0. **Theorem T123.1: Ind(D₂, Γ⋆) = 0 for every gauge field and fibre**, because the primal/dual grading K = 1⊕(−1) commutes with D₂ and anticommutes with Γ⋆. There is no primal ⋆ since f₀ ≠ f₂. Taste commutant: 4 for D₂, 2 with Γ⋆ (su(2)_taste → u(1)). The construction is vector-like. | P4 + P5 (native op, Python control) |
| 124 Overlap & locality | H = ε(iD_U + W − m), Ind = −¼·sig(realified H), computed by exact Sylvester inertia. **Theorem T124.1: for W = f(D_U²), Ind = −½·sign(f(0) − m)·χ for every U (gauge-blind).** Signed-Hodge W_B = d†d − dd† gives background-dependent but non-topological indices (P(3,4,3), m = ½: 2, 3, 3, 3, 2, 2, 3, 3 over (q,s)). W = d†d gives 0. Disk: Ind_A = ½. Locality on refinement: not established (P0). | P4 / P2 |
| 125 Foliated-move index law | 2D typed fibres: invariant dim 4 vs Pachner 2; Ind = (m_t − m₁₂)n₀ + (m_t − m₂₁)n_T (boundary-supported). **3D typed: (2,6) = [1,3,2,2,3,3,2,2,0], (2,3) = [0,0,1,0,1,1,0,0,1]; invariant dim 7 vs Pachner 2; Ind = (m_v − m_et)·T·χ(Σ)**, which is nonzero (2T on S²×S¹), whereas Pachner fibres force 0. Verified on explicit S²×S¹ complexes with explicit moves. 4D typed: open. | P4 (2D/3D linear algebra) + P2 |
| 126 Range-r chirality | Anticommutant/commutant dims on P(3,3,3): r = 1: 3/3; r = 2: 5/5; r = 3: 12/12, with 5 + 5 directions outside the native word span. These equal (#time-preserving automorphisms − 1) = 6 − 1, i.e. lattice shifts/reflections (finite-size, not local). Test on the automorphism-free strip [3,5,4] is pending. | P2 + P1 explanation |
| 127 Gauge-covariant KD | Z₄ link variables, covariant d_U; curvature = d_U² ≠ 0; index law T124.1 is gauge-stable. Obstruction persists. | P4 |
| 128 Spin structure | Native carrier is the cylinder S¹ × [0,T]. Flat Z₂ spin cocycle (NS twist) is constructed over GF(2) (none needed on a disk). It changes W_B indices but not T124.1. Minimal extension for genuine spin lifts: periodic time (torus). | P2 / P3 |
| 129/131/132 Octonion colour module | Centraliser of su(3) ⊂ g₂ on 𝕆: n = 1 → [dim 6, compact 2]; compact part u(1) + so(2) is **abelian, so no weak doublet**. Faithful group (SU(3) × U(1))/Z₃ × U(1); **Z₆ does not follow**; hypercharge ratio is a free parameter. n = 2 → [24, 10]: a doublet appears only with externally supplied multiplicity. | P4 + P5 |
| 130 Complex-structure selector | G₂ is transitive on each S⁶ family and conjugation swaps them, so every G₂- and conjugation-invariant functional is constant. **No selector without explicit G₂ breaking.** | P4 |
| 133–136 Generations / Dirac data / anomalies / Higgs | Blocked: no native chiral representation exists to feed them. Index multiplicity under T124.1 is χ·rank, a free degeneracy rather than a topological 3. | blocked (proved obstruction upstream) |
| 137 Spectral/Wilson action | **Theorem T137.1: tr D_U² = tr D²; tr D_U⁴ = tr D⁴ + 4‖d_U²‖² = tr D⁴ + 8 Σ_f (1 − Re hol_f).** This is the exact Wilson plaquette action from the finite fourth moment. Proof: the degree-0 and degree-±2 parts of D_U² are orthogonal; d†d entries are single-term (gauge-blind); (d_U²φ)(abc) = (U_ab U_bc − U_ac)φ_c. Native certificate values: P(3,4,3), q = 1: 924 = 892 + 8·4; P(4,4,4,4), q = 1: 1608 = 1552 + 8·7. tr D⁶ is not a function of the plaquette sum alone. Continuum heat-kernel matching: open. | P4 + P5 |

### Other paths (no transfer between algebras)

| Task | Result | Grade |
|---|---|---|
| 138 P4 doubled/Dixon | T123.1 holds for any fibre, including the Dixon boundary carrier with associator. Index 0, independent proof. | P4 |
| 139 P4 nine-frame 4th order | Not attempted | P0 |
| 140/141 P2 CST Pauli–Jordan | A = C − Cᵀ; Pf ∈ {−1,0,1} for N ≤ 8. **E[Pf] = 2^(−N/2) (proved: disjoint pairs independent).** P(invertible) = 2/(N+2) (conjecture, exact for N ≤ 8). E[dim ker] grows. Pf(A⊗I_m) = Pf(A)^m, so the Z₂ index trivialises for even fibres. | P4 / P2 / P0 |
| 121 review | Contour decomposition re-derived: **E[χ²] = 1 + L_N(2−√5)/√5 − 2L_N(1) + C_N**, with C_N the branch-cut integral on (−∞, −¼], bounded via \|L_N(y)\| ≤ e^(y/2). Confirmed numerically for N = 5…80 (C₈₀ ≈ −0.01564). The asymptotic is upheld. | P4 (analytic) + P1 check |
| 142/143 P3 CFS n ≥ 2 | Lemma (all n): S(½μ + ½μ̄) = ½S + ½S̄ − ¼Q. At a minimiser Q ≥ 0; strict energetic chirality iff Q > 0. The prior 12-point measure is achiral. Native mirror-gap op. Real n ≥ 2 minimisation needs C⁴ support (missing structure). | P4 lemma / blocked |
| 144 P5 CST–Two-Tier | Pfaffian fibre law applies to even Dixon fibres (8, 128): Z₂ index trivial. | P4 |
| 145 P6 CFS–Two-Tier | Mixing lemma is fibre-independent; conjugation symmetry survives unless the boundary action breaks it explicitly. | P3 |

### Layer substitutions and cross-domain directions (Tasks 146–160): short results

- **157 TGFT:** a one-loop sextic with two vertices generates octic terms, so the sextic truncation is not closed (P3).
- **152:** the invariant swamp gradient is \|∇V\|_G / V = √(G^{ij}∂_iV∂_jV)/V; the coordinate expression is not invariant (P4).
- **153:** general seesaw via the Schur complement with an exact fixed-point eigen-equation; valid only when ‖M_light‖ < gap (P4).
- **154:** nested Poisson volumes are a binomial-thinning martingale (standard facts, labelled as such).
- **156:** Born weights are not derivable without noncontextuality plus dim ≥ 3 (Gleason). χ→1 gives no probability measure (P3).
- **159:** ladder H_N = J·A_path(N)⊗I₂ + I_N⊗(gZ+κX) is solved exactly by the product spectrum (P4).
- **160:** the coherence-volume exponent sign depends on the mass prescription (a fitted choice).
- **146–151, 155, 158:** status-level only this session (P0).

## 3. Implementation (existing architecture only)

- **Owners extended:** `FiniteAlgebraFieldAction`, `FiniteCausalSet`, `FiniteCausalFermionSystem`.
- **10 operations registered** in `CCDRFinitePathAlgebra`:
  - `cdt-doubled-hodge-kahler-dirac-certificate`
  - `cdt-gauged-overlap-index-certificate`
  - `cdt-foliated-move-index-law`
  - `cdt-typed-fibre-index`
  - `cdt-range-chirality-certificate`
  - `cdt-gauged-wilson-trace-certificate`
  - `octonion-colour-centraliser-certificate` (DA/O facade only)
  - `cst-pauli-jordan-pfaffian-distribution`
  - `cfs-hermitian-mirror-energy-gap`
- **Facades:** all are reachable via `DAOModuleFlow`; all except the octonion op via `TwoTierFlow`.
- **Arithmetic:** exact Rational throughout. Inertia uses Sylvester congruence; no irrational sign function is formed.
- **Independent controls:** `tools/test_task123_plus_independent.py` (9 tests) uses different algorithms: Jacobi pivots after a random unimodular congruence, a different Fano convention, explicit 3D CDT complexes and moves, and matching-expansion Pfaffians.
- **Float-rank audit:** `numpy.linalg.matrix_rank` was replaced by exact Fraction rank in `test_task119_plus_independent.py`, `test_task114_independent.py` (plus a new exact Cayley-rational non-flat transport test) and `test_task103_independent.py` (exact Gram rank).
- **Remaining float uses:** one remaining float rank (colour kernel from a float eigendecomposition) is labelled P1. `task113_second_order_evidence.py:67` still uses a float rank (an evidence script, not a test).

## 4. Verification status (honest)

| Check | Status |
|---|---|
| `mvn -o -B -f groupimp/pom.xml compile` on final tree | passed |
| New Python controls (9) | pass, 6.9 s |
| Audited controls task119/114/103 (28) | pass, 142.6 s |
| Patch applies to fresh `214ab77` (`git apply --check`) | passed |
| Native Wilson certificate (5 backgrounds) | all law flags = 1 |
| Full `mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify` | **running at report time** (an earlier baseline run was killed by a sandbox outage) |
| Full Python `unittest discover` | **running at report time** |
| JUnit `Task123To160CampaignExactTest`, catalog/coverage regeneration, ledger/JSON matrix updates | **not yet done** |

No commit was made, and no authorship was changed.

## 5. Next actions (checkpoint → Task 161)

1. Record the full Maven/Python results.
2. Add the JUnit exact test for the 10 ops.
3. Regenerate the catalog and coverage, then run both `--check`s.
4. Update the ledgers, the six-path and six-by-layer matrices, the substitution and proof-dependency graphs, and `AUTONOMOUS_RESEARCH_STATUS.json`. Correct the stale "UNCOMMITTED" note.
5. Run range 3 on [3,5,4] (prediction: 0 new directions).
6. Typed 4D CDT moves; Task 139; C⁴ support for CFS n ≥ 2.

---

## Errata (added in Session 17; history not rewritten)

1. **Commit status.** "No commit was made" described the pre-commit snapshot. The source patch was later committed as `f78de6d` together with this
   report; the 10 committed source/test files are byte-identical to the tested working tree.
2. **Operation count.** Nine operations were registered, not ten.
3. **Catalog.** The native manifest `concrete-catalog.tsv` was not regenerated; `f78de6d` fails
   `ConcreteAlgebrasTest.runtimeRegistrationsMatchTheCoverageManifest`. Fixed in Session 17.
4. **Verification.** The full `mvn clean verify` of Session 16 did not complete (sandbox outage). Completed in Session 17 on the final tree.
5. **CFS sign.** For the mirror-mixture lemma the minimiser condition is **Q ≤ 0**, and strict energetic chirality holds iff **Q < 0** (not Q ≥ 0 / Q > 0).
6. **Pfaffian ordering.** Pf(A⊗I_m) = Pf(A)^m holds in block ordering; in Kronecker (i,a) ordering there is a constant sign (−1)^{(N/2)m(m−1)/2}.
   The trivialisation conclusion is unchanged.
7. **Scope of Task 123.** The zero index is not specific to the strip: Ind(D,G) = tr G for every finite anticommuting pair (Session 17, T164.1).
8. **Foliated tables.** `cdt-foliated-move-index-law` uses hard-coded move tables; Session 17 reproduces them with a generated move set.
