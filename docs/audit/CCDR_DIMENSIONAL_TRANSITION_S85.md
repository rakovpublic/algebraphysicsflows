# CCDR dimensional transition — Session 85 Stream T (T5526–T5560)

**Overall label: N_PRESCRIBED_ONLY.** The only verbatim selector (S-FRAME, `argmin_a U_a`) prescribes a single direction, so k → k − 1 is source-prescribed. Readings frozen in PR-T85 before any result. HC unchanged (AD-54): 0 edits.

## Per-reading TT matrix (stream-t-terminal-85 rows 5540)
| reading | status | single direction | n | TT-1 | TT-2 | TT-3 | TT-4 | TT-5 | TT-6 |
|---|---|---|---|---|---|---|---|---|---|
| S-FRAME | verbatim | yes | 1 | TT_UNDERDETERMINED | TT_DERIVED[S-FRAME] | TT_PRESCRIBED_ONLY | TT_UNDERDETERMINED | TT_UNDERDETERMINED | TT_BLOCKED |
| S-EIG-U | declared | no | 1..6 | TT_UNDERDETERMINED | TT_READING_DEPENDENT | TT_READING_DEPENDENT | TT_UNDERDETERMINED | TT_UNDERDETERMINED | TT_BLOCKED |
| S-EIG-M | declared | no | 1..6 | TT_UNDERDETERMINED | TT_READING_DEPENDENT | TT_READING_DEPENDENT | TT_UNDERDETERMINED | TT_UNDERDETERMINED | TT_BLOCKED |
| S-ISO | verbatim-supported | yes | 1 | TT_UNDERDETERMINED | TT_READING_DEPENDENT | TT_PRESCRIBED_ONLY | TT_UNDERDETERMINED | TT_UNDERDETERMINED | TT_BLOCKED |
| S-AV | verbatim-supported | yes | 1 | TT_UNDERDETERMINED | TT_READING_DEPENDENT | TT_PRESCRIBED_ONLY | TT_UNDERDETERMINED | TT_UNDERDETERMINED | TT_BLOCKED |
| S-BLOCK | declared | no | 1..4 | TT_UNDERDETERMINED | TT_READING_DEPENDENT | TT_PRESCRIBED_ONLY | TT_UNDERDETERMINED | TT_UNDERDETERMINED | TT_BLOCKED |

## Key theorems and certificates
- TT-1: the trigger V/A = 1/(4Gρ) is symmetric in the extents (1708/1708 BOX members invariant, 1708 equivariant); boxes on one level set have different multiplicities (trigger-85 rows 5528).
- Box selector (S-ISO, all d ≤ 6): argmin ⊂ {l_min, l_max}, formula I^m = 2^m (S − x_a)^m P x_a, d = 3 criterion l₂² ≷ l₁l₃ (84/10); ellipsoids d = 3 decided 81/84 by certified Gauss–Kummer enclosures, 3 unresolved; d ≥ 4 ellipsoids an exact gap.
- N-DEG: ambient codimension m(m+1)/2 − 1 (eigmult-85 rows 15531, d = 2..6); within BOX the multiplicity-m stratum has codimension m − 1. Ambient genericity is not promoted to n_geom.
- N-RETRIG: χ' = 1/(c(1 − x_a/S)) on 18004/18004 box-axis pairs. One-step re-triggers are not a rank-n event.
- n_enc = 1 in every d; n_large is external (thresholds {2, 5, 50}: every value 0..d realised); block vs sequential: | d | n | boxes | agree | path-dependent | multiplicity ≥ 2 |
|---|---|---|---|---|---|
| 4 | 2 | 210 | 178 | 6 | 84 |
| 5 | 2 | 462 | 411 | 0 | 210 |
| 5 | 3 | 462 | 289 | 7 | 210 |
| 6 | 2 | 924 | 837 | 0 | 462 |
| 6 | 3 | 924 | 757 | 0 | 462 |
| 6 | 4 | 924 | 378 | 6 | 462 |
- TT-4: fibrewise quotient always; geometric quotient needs integrability, Hausdorff leaf space and a bundle-like metric — contact field non-integrable, radial field not bundle-like, U-region non-Hausdorff (successor-85).
- TT-5: constant-rank chains glue; rank-changing chains are not one Grassmannian bundle; U85-CX has no vertex → region map (TT_BLOCKED).
- TT-6 four cases: n_geom = 1 sequential — no plane persistence (153/210 boxes admit another second fold); n_geom = 2 — conditional on D_FOLD; n_geom > 2 — O(m) transitive on Gr(2, m) (NO_GO_SCOPED[eigenspace data]); variable — exact blocker.
