# Author Decision Packet v5 (Session 72, T3309/T3410/T3460)

Adoption states unchanged: X1a PROVISIONAL, X3 PROVISIONAL, X4 ADOPTED, every other extension NONE (X18.P1/P7/P8/P9 and X19 added with NONE). No decision was taken by Co-Scientist.

## S9 split (S9a / S9b)

- **S9a (orbit):** the EWSB orbit is unique with stabiliser su(3)+u(1)_em (native witness `su3+u1em:9`, comparator match).
- **S9b (existence):** a vacuum on that orbit exists. P1: lambda > 0 natively but mu^2 changes sign at Lambda^2 = e f0 / (2 a f2) (T3326) → UNDERDETERMINED. P7–P9: no native potential fixes the sign (X14 sign free).
- Effect: with X18.k adopted, S9 on k becomes CONDITIONAL_ON[X18.k]; without it S9 stays NO_GO/OPEN. Adopting X18 does not touch S11.

## S11 variants

- **S11-strict** (current definition): no light exotics and proton protection. Blocked on every path by `SHARED.proton_protection71` (NO_GO_SCOPED), `SHARED.families_e7_72` (NO_GO_SCOPED) and `SHARED.exotics71` (OPEN), plus `k.L4.triplet_fate72` (no native triplet mass: T3348–T3350).
- **S11-heavy-allowed** (author option, not adopted): colour triplets may be heavy by an external mechanism. Would replace the triplet-fate blocker by X18.k but leaves the proton and family blockers — S11 would still be NO_GO.

## X17 minimal form

Independent g''-valued link variables U_e on the edges of the native complex, transforming as U_e → g_s U_e g_t^-1. Native attempts: vertex-built links are flat (S71) and Bergman links B(x_i, x_j) are non-flat but not locally covariant (T3409, NO_GO_SCOPED); the CFS kernel gives a gauge-invariant non-trivial Bargmann phase but no g''-valued connection (T3402–T3404). Adopting X17 imposes the connection: S10 then CONDITIONAL_ON[X17], never NATIVE.

## X14 consequence table

| Orbit type | Region (b > 0) | Consequence |
|---|---|---|
| rank 1 (e1) | -6b < c < 0 | Session 71 colinear branch: g'' = Stab(e1) ∩ Stab(line e2) |
| rank 2 (e1+f, orthogonal) | c > 0 | u(4)-type stabiliser branch: S1 witness would differ |
| degenerate | c = 0 | both, no selection |
| unbounded | c ≤ -6b | no vacuum |

Keep X14 NONE: native quartics do not decide the sign of c (PR-SH-0 UNDERDETERMINED).

| Extension | Adoption | Session 72 evidence | Recommendation |
|---|---|---|---|
| X14 | NONE | T3316–T3318, T3331, T3332, T3337 | keep NONE (UNDERDETERMINED) |
| X16.* | NONE | T3366, T3374, T3380, T3385 (all NO_GO_SCOPED) | keep NONE; next e8 5-grading |
| X17 | NONE | T3402–T3404, T3409 | keep NONE |
| X18.P1/P7/P8/P9 | NONE | T3326, T3348–T3350 | author decision on S9b only |
| X19 | NONE (NATIVE_RESOLUTION) | T3416 | no decision needed |
