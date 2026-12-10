# Session 29 report — Tasks T848–T860 (A_hol, fibre functional, six paths, swaps, crystallography)

> **Dated note (Session 30, 2026-12-10):** this Session 29 output is committed as `b7f906fc74cc8f5aee36ec754df45a9be3bbfe6f` (parent fa9ab29, placeholder identity); the "uncommitted patch" wording is historical and the verification was local, not CI. The S_sol axiom of 848.H is now DERIVED from native CDT data (Session 30, T861; `docs/audit/TASK861_PLUS_MATHEMATICAL_RESULTS.md`). 848.G concerns the canonical simplicial transition, which is a reflection; the S_sol bundle uses Regge transport (861.F).

**Input HEAD** `fa9ab29deb56befdaa261e142964fb0a15df3f40`, branch `ccdr-derivation-audit`, re-read live on 2026-12-09 and unchanged.
- Parent: `f0cd6c05`.
- Author and committer: placeholder `Your Name <you@example.com>`.
- Unsigned, message `upd`.

**Output:** an uncommitted working-tree patch against fa9ab29 (`SESSION29_delta_against_fa9ab29.patch.txt`). No commit, push, force-push or history rewrite was made, and no placeholder-identity commit was created.
**No Standard-Model derivation is claimed. 0/36 N1–N6 gates PASS.** ν = 0.00508 ± 0.0012. CFS ≠ CFT. DA/O and Two-Tier stay separate, the Dixon product stays nonassociative, and the excluded swap stays excluded.

## 1. Platform

- **Model:** the session reports itself as Opus 5.5. There is no user-visible model or effort selector, and none was claimed.
- **Agents:** no parallel agents were used, and Java was edited by a single writer.
- **GitHub:** read-only (clone and ls-remote).
- **Local execution:**
  - Maven 3.9.11 on Temurin 17.0.21.1, using the provisioned toolchain at `/tmp/ccdr-java-toolchain`. `JAVA_HOME` must be set; plain `mvn` fails with "JAVA_HOME not defined correctly".
  - Python 3.

## 2. Session 28 provenance correction

Session 28 is committed in fa9ab29 (35 files, +4801/−568). Its report calls it an uncommitted patch against f0cd6c0; dated notes now correct this in:
- `SESSION28_REPORT_Tasks826_PLUS.md`;
- `TASK826_PLUS_MATHEMATICAL_RESULTS.md`;
- the master checkpoint, the verification report and the ledger.

The 1710/221/370 counts are a local run, not CI. Session 28 was not reapplied.

## 3. Results (full proofs in `docs/audit/TASK848_PLUS_MATHEMATICAL_RESULTS.md`)

**T848: A_hol is not derivable from native CCDR data (NO_GO).**

| result | statement | status |
|---|---|---|
| 848.A | Natural (frame-free) couplings are trivial, because Z(G₂) = 1. | NO_GO |
| 848.B | Lorentzian, SL(2,C) and SU(n,n) local groups couple trivially. | NO_GO |
| 848.C | Tensorial frame transport sends 3-cycles to C₄, never to C₂. | NO_GO |
| 848.D | A spin lift reaches C₂ but leaves only sp(1). | — |
| 848.E | su(3)_u survives exactly when the image is Z₃. | PROVED |
| 848.E′ | An inverting element cuts su(3) down to so(3). | PROVED |
| 848.F | Synthesis §21.2.1's "CDT simplex → S₅ → … → C⊗H⊗O" chain cannot yield su(3): S₅, A₅, S₄ and (S₃×S₂)⁺ all invert 3-cycles. | NO_GO |
| 848.G | Canonical facet-transition monodromy: hinge holonomy has order ≤ 2; simply connected complexes give Young subgroups; **H¹(K; Z₃) ≠ 0 is necessary**; Kuhn tori give Z_{d+1}, which is Z₅ in 4D, with no Z₃. | PROVED, EXACT_FINITE |
| 848.H | Under the soldering axiom **S_sol** (Im O ≅ Λ²₊V ⊕ V, where V is the pre-fold spatial 4-space; unique up to two scales and orientation), the CCDR v7.10 §3.7 fold address (n, ε) selects su(3)_n with sign ε. No Z₃ is needed. | PROVED_UNDER_ASSUMPTIONS |

**S_sol is the recommended minimal replacement for A_hol.**

**Other tasks.**
- **T849:** NO_GO.
  - GL-invariant functionals are constant.
  - The associator density is 21/16 for O, C⊗H⊗O and Dixon alike.
  - The commutator sign flips the selection.
  - Under S_sol, Hurwitz selects O and nothing more.
- **T850:** the octonion bundle exists under S_sol. Global SU(3)_n reduction needs χ(Σ) = 0 and a trivial orientation cocycle.
- **T851:** native L_u under S_sol. There is no parallel quaternionic structure, consistent with T778.
- **T852/P4:** under an α-compatible soldering, α = −1_V is central and n is α-odd, so **the T837 obstruction is forced**.
- **T853–T855:** OPEN or partial (native triality only).
- **T856:** NO_GO for multiplicity 3.
- **T857–T860:** the 32-class census gives the su(3)-admissible three-fold classes {3, −3, 6, −6, 6/m, 23, m−3}. Balanced complexes have trivial monodromy.

**Paths and swaps.** All six paths are OPEN, and the swap baselines are carried with a T848 column added (see the matrices).

## 4. Source

Three registered operations in `CCDRFinitePathAlgebra` / `FiniteAlgebraFieldAction`, with flow facades:
- `g2-patch-holonomy-functor-certificate` (DAOModuleFlow);
- `simplicial-canonical-monodromy-certificate` (DAOModuleFlow, TwoTierFlow);
- `fibre-functional-invariance-certificate` (DAOModuleFlow, TwoTierFlow).

New tests:
- `Task848PlusSession29Test`;
- `Session29CrystallographyAuditTest`;
- 11 independent Python controls.

Totals: 2447 operations, 86 builders, 2940 concepts. See `docs/audit/TASK848_PLUS_SOURCE_AUDIT.md`.

## 5. Verification (local; CI not verified)

- **Runtime:** openjdk version "17.0.21.1" 2026-11-17; Apache Maven 3.9.11 (3e54c93a704957b63ee3494413a2b544fd3d825b); Python 3.14.4.
- **Baseline** (pristine fa9ab29), `mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify`: exit 0, 1710 tests in 221 suites, 0 failures, errors or skips. This reproduces Session 28's reported counts.
- **Final:** exit 0, **1714 tests in 223 suites**, 0 failures, errors or skips. The new tests are Task848PlusSession29Test (3) and Session29CrystallographyAuditTest (1).
- **Python:** `OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p 'test_*.py'` passes **381 tests** (370 + 11), exit 0.
- **Checks:** `sync_native_catalog.py --check` (2447 operations, 86 builders), `coverage.py --check` (2940 concepts) and `git diff --check` all exit 0.
- **CI:** not verified.

## 6. Next

T861: derive or refute S_sol itself, for example from a 4+1 bulk vielbein or spinor construction, and settle its simplicial refinement. Carry-over:
- T827, T828, T829 (A_sm), T830;
- T853–T855;
- 4D triangulations with Z₃ canonical monodromy;
- α-generic soldering.
