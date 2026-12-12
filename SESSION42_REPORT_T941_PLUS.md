# Session 42 report — T941–T968 (derived polarisation, order-zero enlargements, unit reduction, Dixon envelopes, CST spin cocycles)

**Status: SM NOT_DERIVED; P1–P6 OPEN; physical gates 0/36; CI_NOT_RUN.** Proofs are in `docs/audit/TASK941_PLUS_MATHEMATICAL_RESULTS.md` and the source audit in `docs/audit/TASK941_PLUS_SOURCE_AUDIT.md`.

## A. Toolchain and provenance

- Toolchain: JDK Temurin 17.0.21.1 and Maven 3.9.11 at `/tmp/ccdr-java-toolchain` (outside PATH; `JAVA_HOME` must be set); Python 3.14.4; Linux 6.12.119-fly x86_64.
- Remote and local HEAD `2e17be8316a2147685eba080379a48ac37a4fc15` (parent `2c6cc77` Campaign 34, then `77ff4c7` Session 40). The clone was clean.
- **Session 41 delta:** fully committed in `2e17be8` (33 files, byte-identical to the Session 41 working tree). Nothing was reconstructed.
- Session 42 commit: the commit whose parent is `2e17be8` (hash in the delivery notes), local on `ccdr-derivation-audit`, not pushed. Source manifest: `TASK941_PLUS_SOURCE_MANIFEST.json`.

## B. Mathematical achievements

| task | result | class |
|---|---|---|
| T941 | Within the compression category C, order zero + containment force `E ∈ {P±}` per block, `P+` on complex-type blocks (cubic-trace sign), and isotropic lines (= χ-eigenlines) on real-type blocks. The four `E_σ` are κ-conjugate (`R_σ ∈ A'`, `[R_σ, J] = 0`). Complex-linearity L selects `P+`. **(P) = C + L.** Orthogonal separable complex structures are `sL_n` and `−sR_n`, exchanged by κ (μ versus μ^op). | PROVEN_AND_IMPLEMENTED (scoped to C) |
| T942 | Order-zero real-structure enlargements, dim ≤ 64: exactly 62/63/64 (`m00` = 0/1/2). The minimum (62, the K00 complement) has gauge-invariant moduli 0. A nonzero gauge-invariant Γ-odd D needs multiplicity ≥ 2, which first occurs at 64 (the polarised double, unique). Counts up to 70: 38. | PROVEN_AND_IMPLEMENTED |
| T943 | The native unit `u0 = e0⊗e0` has trivial stabiliser in `U(1)_Y` (`Yu0 = s w0 ⊥ u0`). | PROVEN_AND_IMPLEMENTED |
| T944 | `exp(θY)` acts on `D_t` with weight 2. A nonzero H-invariant D exists iff `H ⊂ {±1}`. Unit: a framed plane. Unit + κ-reality: `D = a D_re`, with the scale `a` unselected. | PROVEN_AND_IMPLEMENTED |
| T963 | Lattice `Z^64` stabiliser `Z4 = ⟨g4⟩` (integral residual symmetry) flips `D_re`, so crystallographic data alone forbid a natural D. | PROVEN_AND_IMPLEMENTED |
| T945 | Invariant symmetric forms 12 (6 with I), skew 6, total 18: invariance does not fix the metric. The composition norm of μ is native and fixes it up to scale. | PARTIALLY_PROVEN |
| T947 / T950 | `D_t² = |t|²Q`. Unitarily invariant spectral and causal functionals see only `|t|`, and homogeneity leaves the scale free. | PROVEN_AND_IMPLEMENTED scoped no-go / PARTIALLY_PROVEN |
| T948 | Only the constant `Z2` cochains are order-natural. The Hasse parity class changes under elementary refinement iff the link is not a bridge, so CST spin structures are supplied. | PROVEN_AND_IMPLEMENTED (scoped no-go) |
| T949 | Finite index = `tr Γ`, which is 0 on the DA/O carrier. | PARTIALLY_PROVEN |
| T951 | Exact complete sectors `H^{1,4}_{w=0,N=0}(s|d)`: su(2) **0** (dim V 3288), u(1) 3, u(1)² 22, su(2)⊕u(1) 6. | PARTIALLY_PROVEN |
| T952 | Dixon left envelope `M16(C)` (512). Envelope-category order-zero modules are multiples of 512 = 8 regular copies. T is simple. | PROVEN_AND_IMPLEMENTED |
| T953 | `L` is multiplicative exactly on `S_u = C⊗H⊗C_u` (all 7 u). Quaternionic extensions fail (384/1024). Nucleus `C⊗H`. The associator is lost. | PROVEN_AND_IMPLEMENTED |
| T955 / T958 | Incidence-algebra homomorphisms have associative image (not faithful onto T). The causal action has mirror degeneracy under complex conjugation. | PROVEN_BUT_NOT_IMPLEMENTED (scoped) |
| T946, T954, T956, T957, T959, T960, T964 | not advanced | OPEN |
| T961 | 22 edges re-assessed, no verdict change | OPEN |
| T962 | no branch supplies the missing scale or unit datum; the lattice realisation (T963) forbids D | BLOCKED_WITH_EXACT_REASON |
| T965–T968 | audit, controls, integration, final verification and commit | DONE (process) |

## C. Negative results (`TASK941_PLUS_FALSIFICATIONS.json`)

- The polarised double is not the minimal enlargement (62 < 64).
- "U(1)_Y is irreducible natively" is false: the native unit reduces it.
- Lattice data do not select D; they forbid it.
- Hasse parity is not a natural CST spin structure.
- The Dixon envelope is not faithful (associator lost).

Still possible: deriving C and L from refinement, a native scale constraint, non-envelope Dixon module categories, and the Two-Tier envelope.

## D. Implementation (Algebra → builder/ops → MathTool → typed AlgebraFlow)

There are six new registered operations in `CCDRFinitePathAlgebra`, each with a typed flow in `DAOModuleFlow`:
- `polarisation-derivation-certificate`
- `order-zero-enlargement-certificate`
- `order-zero-enlargement-classification` (generic)
- `singlet-phase-reduction-certificate`
- `dixon-envelope-order-zero-certificate`
- `cst-spin-cocycle-certificate`

The owners are `FiniteAlgebraFieldAction`, `FiniteDiracModuli`, `NonAssociativeBimodule` and `FiniteCausalSet`. T951 uses the existing operation `relative-cohomology-torus-invariant`. Catalog: 3594 → **3600 operations, 142 builders**.

Tests: `Task941PlusSession42Test` (7 JUnit tests) and `tools/test_task941_plus_independent.py` (9 independent Python tests, using the Cayley–Dickson model, a DP enumerator, Tarjan bridges and CD Dixon tables).

## E. Verification (`TASK941_PLUS_VERIFICATION_SUMMARY.json`)

| run | Maven | Python |
|---|---|---|
| exact-HEAD baseline `2e17be8` (separate worktree) | 1995 tests / 274 suites, 0 F/E/S, BUILD SUCCESS (09:25:05Z→10:36:07Z) | 483 OK (1405 s) |
| final Session 42 tree | **2002 / 275**, 0 F/E/S, BUILD SUCCESS (09:57:27Z→10:47:22Z) | **492 OK** (1374 s) |
| delta | +7 tests, +1 suite | +9 |

Command: `mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify`. Python: `python3 -m unittest discover -s tools -p "test_*.py"`.

Checks: `sync_native_catalog.py --check` (3600/142), `coverage.py --check` (4149 concepts), `continuation_native_probe.py --check` (63 outputs), `generate_reference_fixtures.py --check` (104 cases), and `git diff --check` all pass.

The Java, test, tools and catalog files were sha256-verified unchanged after the final Maven run; only docs and JSON were written afterwards.

**CI: CI_NOT_RUN.** At 10:03:49Z, `2e17be8` had 0 check runs, 0 statuses and 0 workflow runs, and `.github/workflows` was absent. The Session 42 commit is local only.

## F. Six paths and transfers

P1–P6 remain **OPEN**, and each is reported separately in `TASK941_PLUS_SIX_PATH_MATRIX.json` and `TASK941_PLUS_SIX_BY_LAYER_MATRIX.json`. All 22 directed edges T795–T816 were re-assessed independently; no new map was made and no verdict changed (`TASK941_PLUS_SWAP_MATRIX.json`).

Crystallography (T963) advanced one concrete problem: it shows that lattice symmetry forbids the natural Dirac operator, so the unit datum is the one that permits it.

## G. Next — T969

Derive category C (or replace it) and ansatz L from native CDT refinement functoriality and time orientation. Then find a native non-homogeneous constraint that fixes the scale of `D = a·D_re`. After that, the Two-Tier envelope (T954).

## H. Honest boundary

No physical Standard Model result was derived. The results are finite algebraic theorems on declared carriers. The Session 41 axiom (P) is now reduced to the structural ansatz C plus L, rather than being supplied outright.
