# Session 28 source and provenance audit (T826–T847)

## Live branch (checked 2026-12-09 via the GitHub API and a fresh clone)

* `ccdr-derivation-audit` HEAD: `f0cd6c05014c6515a19b656138dad4d8dcaaf021`.
* Tree `95af018c9504f6ca18a12f273f2a985615ed3f8b`; parent `578afe81c340fad25239e8efc453500bdbb31beb`.
* Message "upd"; author and committer are the placeholder `Your Name <you@example.com>`, dated 2026-12-09 23:30:34 +0200. Unsigned (`%G?` = N).
* Branch protection: none (API `protected: false`).
* CI: 0 check-runs and 0 Actions runs for `f0cd6c0`. **CI is not verified.**
* `f0cd6c0` vs `578afe8`: 28 files, +4532/−619. That is exactly the Session 27 source, tests and reports (T789–T825), so **Session 27 is committed**.
* The parent `578afe8` also carries the placeholder identity. The last real identity on the branch is `affd741` (dmytro).
* Session 28 makes no commit and no push, and rewrites nothing. Output: working-tree patch against `f0cd6c0`.

## Provenance corrections (dated notes; historical text preserved)

The Session 27 documents still described Session 27 as an "uncommitted working-tree patch against 578afe8". Dated 2026-12-09 notes were added to:

- `CCDR_MASTER_CHECKPOINT.md`
- `CCDR_SM_DERIVATION_VERIFICATION_REPORT.md`
- `README.md`
- `SESSION26_REPORT_Tasks778_PLUS.md`
- `SESSION27_REPORT_Tasks789_PLUS.md`
- `docs/audit/AUTONOMOUS_RESEARCH_STATUS.json` (new current block, with the old block kept under `historical_previous_status.session27`)
- `docs/audit/AUTONOMOUS_RESEARCH_LEDGER.md`
- `docs/audit/NEXT_SESSION_CHECKPOINT_TASK_PLUS.md`
- `docs/audit/TASK789_PLUS_SOURCE_AUDIT.md`
- `docs/audit/TASK789_PLUS_MATHEMATICAL_RESULTS.md`
- `docs/audit/TASK789_PLUS_VERIFICATION_SUMMARY.json`
- `docs/audit/TASK789_PLUS_CHANGED_FILES.txt`

Each note says the following:

- the Session 27 input was `578afe81`;
- T789–T825 are in `f0cd6c0`, whose parent is `578afe81`;
- Session 27's local working-tree run (1703 Maven / 361 Python, exit 0) is a local result, and CI is not verified;
- no Session 27 patch is to be re-applied.

**Single authoritative current snapshot:** `docs/audit/AUTONOMOUS_RESEARCH_STATUS.json` together with `docs/audit/NEXT_SESSION_CHECKPOINT_TASK_PLUS.md`. Both say input `f0cd6c0`, last task T847, next T848.

## Source audit

### T790 (`FiniteAlgebraFieldAction.dixonHahnCompletionCommutantCertificate`)

Defects found at `f0cd6c0`:

- twisted degrees were checked only for g < min(window, 4);
- the degreewise dimension was `window·dimC`, not computed;
- the right- and two-sided dimensions for modes 0 and 2 were hardcoded;
- the Python control did not check the window.

**Repaired:** every degree is computed (see `TASK826_PLUS_MATHEMATICAL_RESULTS.md` §A). The interface is unchanged (input `[u, mode, window]`, rows 0–1 keep their meaning) and row 2 is new. Behavioural change: at window 1 the two-sided dimension is now 64, the correct value; the old code reported 32. The existing `Task789PlusSession27Test` only tested windows ≥ 2 and still passes.

### T789.5

- Java certifies the factor-level facts only.
- The full-carrier first-order statement is now an exact Python certificate of the hypotheses of Lemma B.1. It was previously a numerical control, which is kept and labelled NUMERICAL.
- Java full-carrier: NOT_IMPLEMENTED.

### Crystallography

- `docs/audit/TASK789_PLUS_SOURCE_AUDIT.md` said "4 random unimodular skews". The test uses 4 deterministic matrices (identity, two explicit unimodular skews, a cyclic permutation). Corrected by a dated note.
- The Session 27 test Javadoc said "three different unimodular skews", which ignores the identity. Corrected in place: it is a comment-only change in a test.
- New `Session28CrystallographyAuditTest` covers det −1 basis changes for all 14 types and the failure modes.
- `BravaisType` index guards and the metric-aware `MaterialTensor.isInvariantUnder` re-pass.
- No source bug found.

### Architecture compliance (new code)

Four operations were registered in the existing `CCDRFinitePathAlgebra` builder through the existing `unary(...)` helper, as Vec(Q) → Mat(Q) ITransferOperations marked PARTIAL. The bodies live in the existing owner `FiniteAlgebraFieldAction` (Session 28 block at the end of the class). Typed facades were added to the existing `DAOModuleFlow` and `TwoTierFlow`:

| op | owner flow |
|---|---|
| `octonion-defect-holonomy-centraliser-certificate` | DAOModuleFlow only |
| `dixon-defect-holonomy-alpha-certificate` | TwoTierFlow only (actual `RationalDixonZ2` product table) |
| `oriented-fold-chiral-index-certificate` | both flows (shared fold kernel) |
| `cst-link-fibre-naturality-certificate` | both flows (shared CST kernel) |

The code adds no new registry, dispatcher, matrix library or Dixon implementation. The Dixon product used is the exact native table `s27ProductTable`, non-associative, so no associative substitution occurs. The catalogue TSV, `mathematics-coverage.json`, `docs/CROSS_DOMAIN_OPERATION_CATALOG.md` and `docs/MATHEMATICS_COVERAGE.md` were regenerated with the repository tools.

### Certificate honesty check

| op | what is computed vs input |
|---|---|
| holonomy | g is built from u′ and checked to be an automorphism on all 64 basis products. Centralisers are exact nullspaces in the 14-dim exact Der(O). |
| Dixon α | lifts are checked on the full 128×128 product table. |
| fold | index = dim ker − dim coker by exact rank. |
| CST | stabiliser by exhaustive permutation search (n ≤ 8); commutant by exact nullspace; natural dimensions from orbit/orbital structure, with the theorem's hypothesis flagged in the output. |

No expected dimension is hardcoded as output.
