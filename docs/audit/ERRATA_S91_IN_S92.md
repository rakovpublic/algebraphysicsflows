# ERRATA_S91_IN_S92 — Session 91 findings J1–J7 (T6705, T6706)

Source: `docs/audit/inputs/Session91_audit.md` (workspace input, SHA-256 in `TASK6701_PLUS_INPUT_SNAPSHOT.json`). Session 91 files are not edited;
each row gives the historical record, the correction and the Session 92 task that discharges it.

| ID | Historical Session 91 record | Correction (Session 92) | Discharged by |
|---|---|---|---|
| J1 | Public squash `26763d8c` dropped `tools/session90/*` (6), `docs/audit/evidence/session90/*` (13), `.gitattributes`, the executable modes of 97 files, and added `pax_global_header`; the S91 changed-files delta was computed from S91-MERGE, so it could not restore what the squash had removed | S92-MERGE = two-parent commit (public head first, S91-FINAL second) carrying the S91-FINAL tree; the public delta is computed against the actual public head with DELETE_LIST and MODES (Rule 81) | T6703, T6868 |
| J2 | The S91 source archive was cut from S91-VERIFY, not S91-FINAL, and the delivered-tree check compared the candidate with itself | Archive the exact FINAL tree; `check_public_tree.py <public head> <FINAL>` (expected FAIL before upload) and `<dry-run result> <FINAL>` (must PASS); never self-compare | T6867, T6869 |
| J3 | S91 T6560 read the tie locus a1 = a2 as the source of path dependence and conflated extent-gap strata with the occupancy spectrum | Lower tie (a1 = a2), upper tie (a2 = a3) and triple tie are reported as separate sets of sorted extents; the actual tensor U spectrum is computed separately (T6778); historical counts 35/21/28 (d = 3) and 70/56/84 (d = 4) re-verified. The S91 PR-DATA text "extents in {1..7}" for TS89 is corrected: TS89 is the BOX GRID {1,2,3,4,6,9,100} (Session85Transition.GRID) | T6777, T6778, T6817 |
| J4 | The §3.7 sentence "the residual directions relax to the isotropic configuration" was promoted to a full occupancy degeneracy U = cI | U = cI is a conditional theorem: isotropic residual metric, O(n)-equivariant symmetric-tensor construction and no anisotropic matter / Weyl / tidal / residue / extrinsic source; the source establishes none of these as hypotheses for U | T6741, T6742 |
| J5 | The post-fold saturation ratio was evaluated on the box although the source relaxes the residual body to a round ball | rho is computed on the actual intermediate body, with the KK fibre volume / circumference convention stated (AD-122); box, ball and general convex bodies separated; direct capacity separated from the sequential cascade | T6791–T6797 |
| J6 | The source uses k both as spatial (§1.1: V k-dimensional spatial, boundary (k−1)-dimensional) and as spacetime (§1.1: G_k of k-dimensional spacetime; §3.7.1 frame e_0..e_{k−1}) dimension | AD-121: D = k spacetime, n = k − 1 spatial, boundary index D − 2; the literal source indices are quoted unamended and the mismatch is flagged (T6712) | T6712, T6786–T6788 |
| J7 | Family over Λ(5) is a constant product; STAR-FRAME frames only 2/81 vertices; D_FOLD is the two-fold A1 edge | Retained as S91 facts; only a typed E_coll → Q test is added (AD-125) | T6841, T6851 |

## Process disclosure for Session 92

Before the S92-PREREG commit, exploratory scratch computations were run in `/tmp` (not committed): source-paragraph extraction from the two docx
blobs, hand checks of the R² projection counterexample, the box/ball ratio formulas and the quadratic mode-competition Hessian. They informed which
protocols are frozen; the PR files freeze definitions, candidate lists and decision rules, not target outcomes. Every result used in a verdict is
produced by operations committed after S92-PREREG.
