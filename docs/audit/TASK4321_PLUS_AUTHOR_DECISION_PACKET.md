# Decision Packet v11 (Session 78, T4328) — pre-registration version

This file is part of S78-PREREG. It records the binding author branches and their STRUCT consequences **as rules**. No Session 78 result appears here. The results-dependent consequences are written after Commit 1 to `TASK4321_PLUS_AUTHOR_DECISION_PACKET_CONSEQUENCES.md`.

## Binding branches (AUTHOR_DECISIONS_S78.json)

| ID | Branch | STRUCT consequence rule |
|---|---|---|
| AD-14 | X22-CFG and X22-BG are both evaluated. Neither is adopted (author state NONE). | A carrier found only under X22-BG enters STRUCT only as `CONDITIONAL_ON[X22-BG, ...]`. A carrier under X22-CFG must come from tangent variations. In author state, S7 / S11-ALG keep their S77 statuses unless a native carrier is proved under no extension. |
| AD-15 | X-MAXISO is not adopted. | Whatever X-MAXISO implies is recorded as a branch (`CONDITIONAL_ON[X-MAXISO]`), never as native selection. S1/S2 in author state keep A3 as a premise. |
| AD-16 | D1-1F is a report classification only. | D1-1F is never D1, never `STRUCTURAL_SM_DERIVED`, never a gate promotion. S6 is reported beside it, unchanged. |
| AD-17 | Fold picture: CORRESPONDENCE plus X27.FOLD (NONE). | CORRESPONDENCE edges never feed STRUCT. X27.FOLD consequences are branch-only. The hard core is unchanged. |

Carried: AD-1..AD-13 (AD-3 historical; AD-11 operative S11-ALG; AD-13 structural mode).

## Open questions carried from Session 77

- Q-77.1: adopt A1 (one premise) instead of (X22, X23b)?
- Q-77.2: supply a native source for A3 or adopt A3?
- Q-77.3: adopt criterion (X) as a selection principle? (AD-15 now answers this for the star-level form: NO.)
- Q-77.4: adopt X25 or supply a carrier? (AD-14 branches are tested in Block D.)

## New provenance question (not an assumed result)

- Q-78.P1: the published GitHub snapshot f4cdfe22 is a one-parent upload. It does not contain the S77 preregistration → results ancestry (58f39808 → 9bec4f9b → cd82deed), and its tree differs from the bundle tip only by hygiene (43 paths: 41 modes, `.gitattributes`, `pax_global_header`). S78-PREREG restores the ancestry as a second parent. Should future uploads push the bundle refs (`git push origin session78:ccdr-derivation-audit` from an imported bundle) rather than an archive upload, so the ancestry stays public?
- Q-78.P2: the `session74-results` ref (92de968e) is in the bundle but is not an ancestor of the Session 77 tip, because S75 was built on the squashed upload 55cbaaf. It stays reachable only through its ref. Should it keep being carried in every bundle?
