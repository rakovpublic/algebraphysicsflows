# Session123 continuation 2 — actual completed source/action

**T15654–T15656 implemented and verified, conditionally on the supplied source/equipment. Full structural SM remains unproved.**

Continues delivery `2de90230b27904c1c13492c07076a8722dd33db4` in the same owned `session123-sol61` worktree. No project copy, push, target SM charge/group/family table, or new physical adoption. The exact final delivery commit/tree and artifact hashes are in `Session123_continuation2_RELEASE_BINDING.json`; the source implementation/binding commit is `42bd4579d29a04894bec1addf2a1a4989bb1b604`.

## Implemented construction

- **T15654:** actual conjugated split source `E_c=diag(E,bar(E))`, its retraction and both local J-square signs. Field rows are site-interleaved; coefficient/profile columns are sector-ordered. Exact membership rejects off-profile fields rather than projecting them silently. A complex nonunitary moving-frame control exposes the naive common-profile error.
- **T15655:** actual transported G and every base/affine D coefficient, full/reduced odd Hessians and exact operator leakage. The two lifts are deliberately distinct:
  - **OPERATOR:** `D_c=diag(D,bar(D))`; its complete strict joint kernel is exactly the original **six-law** operator/pairing/profile/scalar kernel. The old undoubled J condition is not inherited. The original odd action need not be preserved.
  - **ODD_ACTION:** with `T=M^-1 D`, use `D_c=[[0,bar(T)],[epsilon*T,0]]`. Its raw bilinear is `diag(B,bar(B))`, so its entire original **action-only** joint kernel is preserved. For complex alpha the lower Hessian is `alpha*bar(B-B^T)`, not `bar(H)`. Strict operator/domain compatibility need not be preserved.
- **T15656:** correct conjugated right-source Hom action, global center comparison and full-rank naive center/J defect. The full-Fock comparison has a chirality-phase twist, not one common right scalar. Nondegenerate operator-lift controls retain the **complete computed native ray algebra**, rather than obtaining symmetry from a zero odd action.

All scalar compensation variables remain: unknowns are `g_ray + gl(m,R)`, never just the native generators with frozen scalars. Both Hom and left representations are evaluated separately; equal kernel dimensions do not identify their charges or global actions.

## Architecture retained

`Algebra -> SAME CCDRSession120Operations.Structural -> MathTool -> existing typed flow`.

The new operation is `native-completed-source-action-s123-c2`, with its carriers, typed node and required inventory. Production reuses Qi, ExactLieAlgebra, native representations and the **single Session121ActionLaws nine-law evaluator**. The latter now accepts actual explicit split-profile/equipment matrices; its old `parents` retain the scalar/provenance donor, not a claim that the completed coefficient carrier equals the old one. The old constructor and law equations remain. Python independently verifies and is not a production solver.

## Actual finite results

These are supplied-equipment comparison controls, not selected physical operators or species.

| Executed case | Strict Hom | Strict left | Computed native ray | D preserves completed profile |
|---|---:|---:|---:|---|
| operator, epsilon=-1, identity | 12 | 12 | 12 | yes |
| operator, epsilon=+1, complex frames | 12 | 12 | 12 | yes |
| odd-action, epsilon=+1, real alpha | 4 | 4 | 12 | no: nonzero leakage retained |
| odd-action, epsilon=-1, imaginary alpha | 4 | 4 | 12 | no: nonzero leakage retained |

The first two have nondegenerate full and profile-reduced odd Hessians. Their expected symmetry is compared to the source's computed ray dimension, **not a hardcoded SM dimension**. The last two preserve their original full action-only kernels but do not receive a false invariant-domain admission.

`DERIVATION.md` proves the two complete joint-kernel identities, correct global right-source transport and nondegenerate full-ray construction. It also gives an algebraic finite-equipment underdetermination proof: positive distinct diagonal D can preserve the same source/profile/J and nondegenerate odd action while restricting the native kernel to an abelian centralizer. That universal comparison is not an extra executed case and does not contradict additional constraints from the full CCDR working axioms.

## Verification actually executed

- **Focused default Maven lifecycle M1:** 23 tests / 4 classes, zero failures/errors/skips; four production and two test sources compiled.
- **Broader standard Surefire:** 142 tests / 24 classes, zero failures/errors/skips. It includes the focused tests; **do not add 23+142** as unique coverage. It used the accepted retained build, not a clean-build claim.
- **New independent exact E1:** four actual lift/sign cases, all full nine-law kernels and stated six-law/action-kernel identities reconstructed; **12 corruptions rejected**, one legitimate kernel rebasing accepted. Eight exact-zero primitive comparisons passed. The direct comparison counters report 348 matrix equalities / 4,030,500 entries; kernel checks additionally use the existing independent helper.
- **Seven new Java rejection controls** passed.
- Native geometry is reused only after complete-object and prior independent SHA256 equality; **no fresh isotropy re-solve** is claimed.
- Fresh M1 Java C1 and S121 exports are **byte-identical** to their previously independently certified exports, and the old verifier bytes are unchanged. Those certificates are rebound, **not presented as fresh independent reruns**. See `evidence/REUSED_BYTE_IDENTICAL_CERTIFICATES.json`.
- Complete immutable source binding covers **2,240 files = 1,641 Java + 598 Python + one POM**. Every Java/POM hash equals the accepted Maven snapshot; all 597 inherited Python files match the preceding accepted binding; the new verifier equals the actual executed E1 bytes.
- Toolchain: Java17.0.21.1+2 / Maven3.9.11, compiler target1.8. No Java8-runtime, full-module/CI, Lean or clean-build validation is claimed.

### Failed epochs preserved, not erased

1. **M0:** initial compilation failed on two owner carrier references because the explicit completed-source import was missing; **zero tests executed**. Correction committed in `beba02aa`; accepted M1 followed. The failed receipt and diagnostic remain.
2. **Independent E0:** after reconstructing both operator cases' kernels, its complex-frame naive-profile diagnostic exposed an omitted conjugation in the Python checker (`J*wrong` instead of `J*bar(wrong)`). Java and its complex-frame assertions were already correct. Corrected in `42bd4579`, with E0 retained and E1 freshly passed.

The verifier-only performance change reuses immutable frozen exact zeros in matrix construction/addition/scaling/conjugation. Z field arithmetic and elimination are unchanged; eight comparisons against the original standalone operations passed before E1 reconstruction.

## Source and evidence navigation

Production: `groupimp/src/main/java/mathematics/jordan/Session123CompletedSourceAction.java` and shared `Session121ActionLaws.java`; integration remains in the same owner/typed graph. Controls: `Session123CompletedSourceActionTest.java`. Independent entry: `tools/session123/independent123_c2.py`.

This audit folder contains `DERIVATION.md`, `DEPENDENCIES.json`, `TASK_LEDGER.json`, `VERIFICATION.json`, `REPRODUCE.md` and compact evidence/export JSON. Prior deliveries and failed epochs are preserved. The source ZIP is a checked Git archive, excluding compiled/build/cache/JUnit-report directories. Its binary patch starts at continuation1 delivery `2de90230`; reverse dry-run is checked without applying it. No fresh remote-head observation is implied.

## Unchanged original boundary and next step

The asynchronous one-dimension saturation core is unchanged. Original accounting remains **4,096 obligations / 2,207 references: 192 partial + 3 scientific/original-unproved + 3,901 not executed**. There are **zero new full original physical closures**. P7 `UNREPAIRED 15:0 / DNT`, original AD150, native AD229, completed-S-only admission and no-adoption gates remain.

Native source/equipment and operator/lift/sign selection, physical gauging, chirality/family/interactions and the remaining original arrows are still open. The conditional full-ray construction is not a derivation of physical SM matter or a physical anomaly-repair prescription.

**Next unused task: T15657.** A concrete continuation is to construct source-generated projector/moment operator candidates from the actual native source and evaluate their completed kernels and source-arrow naturality, rather than selecting a physical D by its desired symmetry. No such new selector API is claimed in this delivery.
