# Session 27 report — Tasks T789–T825

> **Provenance correction (Session 28, 2026-12-09):** Session 27's input HEAD was `578afe81`. Its T789–T825 source, tests and reports are committed in `f0cd6c05014c6515a19b656138dad4d8dcaaf021` (parent `578afe81`, tree `95af018c`, placeholder author/committer `Your Name <you@example.com>`, unsigned). Statements below that call Session 27 an "uncommitted working-tree patch" are historical. Session 27's verification (1703 Maven / 361 Python, exit 0) is a local working-tree run; GitHub Actions for `f0cd6c0` are NOT verified (0 check-runs, 0 runs). No Session 27 patch should be re-applied. Current status: Session 28 (T826–T847) on input `f0cd6c0`, next task T848 — see `docs/audit/AUTONOMOUS_RESEARCH_STATUS.json` and `docs/audit/NEXT_SESSION_CHECKPOINT_TASK_PLUS.md`.


**Input HEAD** `578afe81c340fad25239e8efc453500bdbb31beb` (branch `ccdr-derivation-audit`; = affd741 + Session 26 + crystallography; placeholder author identity; unsigned).
**Output** uncommitted working-tree patch against 578afe8 (`SESSION27_delta_against_578afe8.patch.txt`). No commit, push or history rewrite. CI not verified.
**No Standard-Model derivation is claimed. 0/36 gates PASS.**

## Verification

| check | result |
|---|---|
| baseline `mvn -o clean verify` on pristine 578afe8 | exit 0, 1697 (217 suites) tests, 0/0 failures/errors |
| final `mvn -o clean verify` on the Session 27 tree | exit 0, 1703 tests / 219 suites, failures/errors/skips 0/0/0 |
| Python `unittest discover -s tools` | exit 0, 361 tests |
| `sync_native_catalog.py --check` / `coverage.py --check` / `git diff --check` | exit 0 / 0 / 0 |

## Task statuses (mathematics | implementation)

| task | result | math | impl |
|---|---|---|---|
| T789.1 | Dixon nucleus C⊗H⊗⟨1,U⟩, dim 16, centre C | PROVED + EXACT_FINITE | INDEPENDENTLY_VERIFIED |
| T789.2–3 | Y3 is the colour-equivariant antilinear KO-6 J on D (κ fails order zero; native * not colour-equivariant) | EXACT_FINITE | INDEPENDENTLY_VERIFIED |
| T789.4 | chirality-projector lemma: D-only datum is first-order-trivial | PROVED (scoped NO_GO) | INDEPENDENTLY_VERIFIED |
| T789.5 | Λ⊗D: KO-6, order zero, chiral weak part, nonzero C-linear first-order D_F; colour-vectorlike | PUA (inputs s, A_sm) | TESTED; first order NUMERICAL |
| T790 | naive completion REFUTED (3^K); M8(R) translation-equivariant; M4⊕M4 α-parity | PROVED | INDEPENDENTLY_VERIFIED |
| T785 | index = rk·χ, Q-independent; rough deviations are artefacts; ω_L + frame gluing missing | PROVED / EXACT_FINITE / scoped NO_GO | INDEPENDENTLY_VERIFIED |
| T786 | c = 1 sharp at L = 2; universal c = 1 | NUMERICAL / CONJECTURE | Python control |
| T780 | G2-naturality ⇒ singlet; D_M independent input | PUA / PROVED | — |
| T781.2 | uniqueness in the enlarged category | REFUTED | — |
| T784 | no native generation triplication | scoped NO_GO | — |
| T791–T794 | transfer lemma; CST fibre; n = 64/512; splitting | PROVED / NO_GO / PROVED / OPEN | — |
| T795–T816 | 22 directed edges (table below) | see table | Python SJ check |
| T817–T824 | crystallography audit and 2 fixes; T819 NO_GO; T820 apex normal | EXACT_FINITE / NO_GO | TESTED |
| T825 | integration; 0/36 | — | — |

## 22 directed edges

| task | edge | status |
|---|---|---|
| T795 | CDT→CST | PROVED (faithful on isos, not full) |
| T796 | CST→CDT | NO_GO unrestricted / OPEN graded |
| T797 | CST→CFS | PUA (iso-functorial, not embedding-functorial) |
| T798 | CFS→CST | NO_GO exact order; comparability quotient |
| T799 | CDT→CFS | PUA / OPEN |
| T800 | CFS→CDT | NO_GO |
| T801 | GFT→EPRL | PUA |
| T802 | EPRL→GFT | PUA + non-uniqueness PROVED |
| T803 | TGFT-RG→AS | PARTIAL |
| T804 | AS→TGFT-RG | PARTIAL + scoped NO_GO |
| T805 | TGFT-RG→TN | PUA (invariant level) |
| T806 | TN→TGFT-RG | PROVED characterisation |
| T807 | TN→HaPPY | PARTIAL |
| T808 | HaPPY→TN | PUA |
| T809 | EG→CDT+TN | scoped NO_GO (time) |
| T810 | CDT+TN→EG | PUA |
| T811 | SSM→LGT/overlap | PUA (c = 5 suffices) |
| T812 | LGT/overlap→SSM | NO_GO general / PUA restricted |
| T813 | Geometry→Compactification | map PROVED / principle OPEN |
| T814 | Compactification→Geometry | NO_GO unique reconstruction |
| T815 | Endpoint→Geometry | PUA commutative / NO_GO noncommutative |
| T816 | Geometry→Endpoint | PROVED |

## Crystallography usefulness

Mostly reusable technique and two real code fixes (Bravais centring guards, metric-aware invariance). The one direct CCDR application is minor: T820 shows the (4,1)-apex S₄ symmetry selects the slice normal; it cannot select a colour singlet. T819 is a NO_GO for Hahn/space-group transfer.

## Files

* math: `docs/audit/TASK789_PLUS_MATHEMATICAL_RESULTS.md`
* audit: `docs/audit/TASK789_PLUS_SOURCE_AUDIT.md`
* matrices: `docs/audit/TASK789_PLUS_SIX_PATH_MATRIX.json`, `docs/audit/TASK789_PLUS_SIX_BY_LAYER_MATRIX.json`, `docs/audit/TASK789_PLUS_SUBSTITUTION_GRAPH.json`
* `docs/audit/TASK789_PLUS_PROOF_DEPENDENCIES.json`, `docs/audit/TASK789_PLUS_VERIFICATION_SUMMARY.json`, `docs/audit/TASK789_PLUS_CHANGED_FILES.txt`
* tests: `Task789PlusSession27Test`, `Session27CrystallographyAuditTest`, `tools/test_task789_plus_independent.py` (controls: `tools/session27_controls.py`)

## Next

**T826**:
1. CST-native Lorentzian fibre for P2/P5 (needed for T789.5 there);
2. simplicial spin-frame gluing giving an ω_L Q-dependent index (T785.3);
3. exact proof of c = 1 (T786);
4. a native mechanism for s / A_sm, and colour chirality on Two-Tier.
