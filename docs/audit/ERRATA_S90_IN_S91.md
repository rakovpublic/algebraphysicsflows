# ERRATA_S90_IN_S91 — Session 90 findings H1–H8 (T6535, T6536)

Source: `docs/audit/inputs/Session90_audit.md` (workspace input, not tracked before Session 91; SHA-256 recorded in
`docs/audit/evidence/session91/TASK6531_PLUS_INPUT_SNAPSHOT.json`). The historical Session 90 report and evidence are not edited;
each item below states the historical record, the correction and where Session 91 discharges it.

| ID | Historical Session 90 record | Correction (Session 91) | Discharged by |
|---|---|---|---|
| H1 | Public branch `4e326c24` (squash "upd") dropped `tools/session90/*`, `docs/audit/evidence/session90/*` (incl. PR files), the S90-G2 writer fix, corrected S89 ABLATION/TYPED_GRAPH JSON and `.gitattributes`, and added `pax_global_header`; S90-MERGE not reachable from it | Two-parent merge S91-MERGE (public first parent, S90-RESULTS second); tree restored; `check_public_tree.py` compares any public ref with the delivered tree | T6533, T6697 |
| H2 | The S90 "source zip" held 2899 of 16989 tracked files but was described as `git archive` | Full `git archive` zip, or split parts with `UNION_MANIFEST.json` checked path-by-path (mode, blob) against `git ls-tree -r --full-tree` | T6698 |
| H3 | S90 PR files were written after S90-FLOW (recorded by S90 itself as NOT_DONE_AS_SPECIFIED, T6375) | S91-PREREG commit before S91-FLOW, no change under `groupimp/src/main/`, verified with `git diff --name-only` and `git merge-base --is-ancestor` | T6545, verifier |
| H4 | S90 diagram statuses were taken from earlier-session operation outputs; the arrow coherence→NPU/A3 was reported PROVEN, inconsistent with the S89/S90 task verdicts T6242/T6420 | Every S91 diagram arrow is a declared function of named S91 task verdicts (Rule 64); recomputed by the verifier | T6589, T6681 |
| H5 | The S90 overlap set for orientation consistency was empty, so "consistent on overlaps" was vacuous; the flip was labelled FLIP_IS_GAUGE | Corrected S90 labels: overlap consistency **VACUOUS (0 overlaps)**; flip **FLIP_INNER[Spin(10) ambient]**. S91 reports four overlap notions with counts (Rule 60) | T6621–T6628 |
| H6 | X_GAUGE residual stated as a U(1) torsor only | Corrected S90 label: **LINK_TORSOR[U(1), charge 2] — abelian part only; non-abelian residual not stated**. S91 states both | T6617–T6619 |
| H7 | The S90 family carrier was a finite combinatorial quotient, frame-free by construction | Corrected S90 label: **carrier not the physical frame space; frame-freeness tautological**. S91 builds the type-correct associated fibration over U(5)/O(5) | T6641–T6645 |
| H8 | 11 of 83 ★ tasks in S90 ended with non-terminal statuses (RECORDED, PARTIALLY_PROVEN, …) | Rule 55: S91 verifier fails on any ★ task with a non-terminal verdict | T6682, verifier |

## Process disclosure for Session 91

Before the S91-PREREG commit, exploratory scratch computations were run outside the repository (in `/tmp`, not committed): loading the native
complexes, the commutant of the star projectors, trial Segre-map transports and trial holonomies on the native and Fock models. They informed
which protocols are frozen; the PR files freeze definitions, candidate lists and decision rules, not target outcomes, and every result used in a
verdict is produced by the registered operations committed after S91-PREREG.
