# Session 28 report — Tasks T826–T847 (CCDR → SM, six paths, crystallographic reduction)

> **Provenance correction (Session 29, 2026-12-09):** Session 28 (T826–T847, T790 repair, T789.5 lemma, four operations, tests, controls, reports) is committed in `fa9ab29deb56befdaa261e142964fb0a15df3f40` (parent `f0cd6c05`, placeholder author/committer `Your Name <you@example.com>`, unsigned, message `upd`, 35 files +4801/−568). Statements below that call Session 28 an "uncommitted working-tree patch against f0cd6c0" are historical. Its verification counts (1710 Maven / 221 suites / 370 Python / 2444 ops / 86 builders / 2937 concepts) are a local working-tree run, not a GitHub Actions run on fa9ab29. Session 29 did not reapply Session 28.

**Input HEAD** `f0cd6c05014c6515a19b656138dad4d8dcaaf021` on branch `ccdr-derivation-audit`, tree `95af018c`, parent `578afe81`. It is 578afe8 plus Session 27, committed under the placeholder identity `Your Name <you@example.com>`, unsigned, on an unprotected branch, with 0 CI runs.
**Output:** an uncommitted working-tree patch against f0cd6c0 (`SESSION28_delta_against_f0cd6c0.patch.txt`). No commit, push or history rewrite: no real Git identity or authorisation is available, and a placeholder commit is forbidden. CI is not verified.
**No Standard-Model derivation is claimed. 0/36 N1–N6 gates PASS.** ν = 0.00508 ± 0.0012 is unchanged. CFS ≠ CFT. The excluded swap stays excluded, and DA/O and Two-Tier are kept separate.

Environment limits:

- The model and effort level are set by the platform; the session reports itself as Opus 5.5, and no model selector was available.
- No parallel agents were used.
- GitHub was read-only (API and clone).
- Maven and Python were run locally.

## Verification (this tree; see `docs/audit/TASK826_PLUS_VERIFICATION_SUMMARY.json`)

| check | result |
|---|---|
| baseline `mvn -o -B -f groupimp/pom.xml -DargLine=-Xmx2g clean verify` on pristine f0cd6c0 | exit 0; 1703 tests / 219 suites; 0 failures, errors, skips; 46:47 min |
| final `mvn … clean verify` (same command, this tree) | exit 0; 1710 tests / 221 suites (+5 Task826PlusSession28Test, +2 Session28CrystallographyAuditTest); 0 failures, errors, skips; 39:59 min |
| `OPENBLAS_NUM_THREADS=1 python3 -m unittest discover -s tools -p 'test_*.py'` | exit 0; 370 tests (361 + 9 new) |
| `python3 tools/sync_native_catalog.py --check` | exit 0; 2444 operations, 86 builders |
| `python3 tools/coverage.py --check` | exit 0; 2937 concepts |
| `git diff --check` | exit 0 |

Toolchain: Temurin 17.0.21.1 and Maven 3.9.11 at `/tmp/ccdr-java-toolchain`, with Java 8 bytecode target.

## Results in one table

| task | outcome | status |
|---|---|---|
| Preflight | S27 is committed in f0cd6c0; 12 stale documents given dated provenance notes; one current snapshot | — |
| T790 | Source repaired: every degree up to window 64 is computed (previously < min(window,4), with hardcoded dimensions). K=1 two-sided commutant is 64, so the S27 value 32 is wrong at K=1. | EXACT_FINITE + Lemma PROVED; INDEPENDENTLY_VERIFIED |
| T789.5(iv) | First order for every C-linear block-preserving D_F, via an exact lemma and a rational certificate | PROVED_UNDER_ASSUMPTIONS (s, A_sm) |
| T826 | No natural 4-dim CST link fibre (full-S6 star); decorated transfer of T778–T783 | NO_GO / PROVED_UNDER_ASSUMPTIONS |
| T827 | Finite holonomy fixes the U(1) charge only mod n; ω_L not built | PROVED obstruction; OPEN |
| T828 | c=1: L=2 sharp, L=3 best 0.979, L=4 best 0.85 | CONJECTURE (NUMERICAL) |
| T829 | No S₄-fixed spacelike s at the apex; A_sm unselected; Two-Tier colour chirality blocked (T837.2) | NO_GO / OPEN |
| T830 | Labelled 1+1 strip reconstruction from graded order fails (UUUUDDD); CFS splitting not advanced | EXACT_FINITE NO_GO / OPEN |
| T831 | CCDR crystal object (K, patch groupoid, fold addresses, fibre bundle); no global lattice required | PROVED (consistency) |
| T832 | Nontrivial groupoid representation on fibres needs the coupling axiom A_hol | PROVED |
| T833 | Global oriented fold iff the Z₂ cocycle in H¹(K;Z₂) is trivial | PROVED |
| T834 | Discrete isoperimetric minimisers are non-unique (n=7: 4 shapes) | EXACT_FINITE NO_GO |
| T835 | The χ functional is fibre-blind, so reduction does not select C⊗H⊗O, DA/O or Dixon | PROVED NO_GO |
| T836 | Under A_hol, a Z₃ defect holonomy (Fix 2) has centraliser su(3)_u and orientation fixes ±u; su(3)⊕su(2)⊕u(1) is never a holonomy centraliser | PROVED_UNDER_ASSUMPTIONS |
| T837 | DA/O: ±u selected only via A_hol. Two-Tier: α-odd holonomy has no block-diagonal Dixon lift, so colour is vector-like | PROVED + EXACT_FINITE |
| T838 | Apex S₄ gluing acts trivially on O; centraliser all of g₂ | PROVED |
| T839 | g_eff ⊂ su(3)_u under A_hol (DA/O); blocked for α-odd units (Two-Tier) | PROVED (scoped) |
| T840 | Oriented-fold index = ε, independent of refinement and walls; product of folds ε₁ε₂ | PROVED + EXACT_FINITE |
| T841 | Simplex-phase hypercharge is a scalar (type obstruction); "S₅ ⊃ … U(1)" impossible | PROVED / REFUTED as stated |
| T842 | Folds give index ±1, never 3; BZ "three directions" holds in 4 of 7 holohedries and is a band property, not a species count | NO_GO |
| T843–T847 | det −1 Bravais audit and failure modes; "random" → deterministic; contribution classification | TESTED |
| Swaps | 6 + 16 carried; Proposition G.1 (fibre-blind reduction commutes with swaps on the fibre); T796 and T813 refined | — |

Details, proofs and the P1–P6, foundation and construction tables: `docs/audit/TASK826_PLUS_MATHEMATICAL_RESULTS.md`. Source audit: `docs/audit/TASK826_PLUS_SOURCE_AUDIT.md`.

## New source

New operations, registered in `CCDRFinitePathAlgebra`, implemented in `FiniteAlgebraFieldAction`, with flow facades:

- `octonion-defect-holonomy-centraliser-certificate` (DAOModuleFlow);
- `dixon-defect-holonomy-alpha-certificate` (TwoTierFlow);
- `oriented-fold-chiral-index-certificate` (both flows);
- `cst-link-fibre-naturality-certificate` (both flows).

Repaired: `dixon-hahn-completion-commutant-certificate`.

New tests:

- `Task826PlusSession28Test` (5 tests);
- `Session28CrystallographyAuditTest` (2 tests);
- `tools/test_task826_plus_independent.py` (9 tests);
- independent controls in `tools/session28_controls.py`.

## Remaining assumptions

- A_hol, the geometry → G₂ coupling;
- the fibre C⊗H⊗O, a core assumption that is not selected;
- s and A_sm;
- the CST decoration 𝔇_x;
- the integer-lift data for Q;
- the slice cyclic order (graded reconstruction);
- Y_C and the nonzero Majorana term (carried over).

## Next

**T848**: derive or refute A_hol, i.e. a functor from the CDT patch groupoid to G₂ built from native data. Carry-over: T827, T828, T829 (A_sm), T830, T844.
