# ERRATA_S92_IN_S93 — Session 92 audit findings K1–K9 (T6875, T6876)

Source: `docs/audit/inputs/Session92_audit.md` (workspace input; SHA-256 in `TASK6871_PLUS_INPUT_SNAPSHOT.json`). The Session 92 record is immutable: S92 files are
not edited; each row states the historical record, the correction and the Session 93 task that discharges it.

| ID | Historical Session 92 record | Correction (Session 93) | Discharged by |
|---|---|---|---|
| K1 | Public `0608b0b4` (web upload) lacks `.gitattributes`, carries the old `.gitignore`, adds `pax_global_header` and drops 99 executable modes | Content-complete (CONTENT class empty in `TASK6871_PLUS_MERGE.json`); S93-MERGE restores dotfiles and modes; `check_public_tree.py --profile WEB_UPLOAD`; every tool invoked through an explicit interpreter | T6873, T6884, T7037 |
| K2 | T6773 verdict: `GENERALISED_OP19_FAILS[argmin U_r != argmin I_(n-r) on 196/196 (box, r); countermodel (1,1,10)]` — the terminal read column `eq` as `n` | Rows are [6773, d, r, n, eq]: equality on 196/798, failure on 602/798; d = 3, r = 1 theorem (b² > ac or a = b = c) and r = n − 1 vacuity added | T6940–T6943, Rule 96 |
| K3 | T6786 / T6789 `CAPACITY_DERIVED_CONDITIONAL` | Only re-indexing (pre) and a KK-conditional post ratio; no direct rank-r capacity; S-conservation is the AD-124 premise: capacity triad (Rule 88) | T6926–T6930 |
| K4 | S92 candidate dynamics listed m ∈ {1, n} | m = n (equal amplitudes) is the dilation, excluded by the volume-preserving family Σ s_i = 0; candidate branches are axial (r = 1 or n − 1) | T6899 |
| K5 | Avalanche sign and Path D irreducibility reported without the fibre topology | Every ρ sign and irreducibility claim carries S¹ (c = 1) or S¹/ℤ₂ (c = 2) (AD-131); ball ρ₃ = 1 is exactly marginal at c = 1 | T6931–T6933 |
| K6 | Telescoping treated as a rank statement | Telescoping ⇒ direct/sequential mechanism history-only (`EVENT_DECOMPOSITION_HISTORY_ONLY`), not r_direct; relaxation breaks telescoping (unit 4-cube witness) | T6893–T6897 |
| K7 | jump² = 32 for the sharp-cutoff local update | The jump is an artefact of the sharp cutoff; the collar map is continuous; the open problem is overlap commutation vs exclusion | T6907–T6919 |
| K8 | T6867 / T6868 release texts name S92-VERIFY; cluster rule r = mult(λ_min) | Post-FINAL release record names FINAL; at isotropy U = cI the cluster rule gives r = n (endpoint-inadmissible for n ≥ 4) | T7039, T6939 |
| K9 | Stratification pursued as a selector | S83 irrelevance lemma: A3 depends only on the k = 1 stratum; stratification is restricted to the field and family layers | T7016–T7021 |

## Corrected T6773 table (K2; rows read from `docs/audit/evidence/session92/TASK6701_PLUS_OPS_ROWS.json`, op `selectors-92`)

| d | r | boxes n | argmin U_r = argmin I_(n−r) | differs | scope |
|---|---|---|---|---|---|
| 3 | 1 | 84 | 38 | 46 | r <= d - 3: no (mathematical only) |
| 3 | 2 | 84 | 7 | 77 | vacuous (I_1 = 2 identically) |
| 4 | 1 | 210 | 77 | 133 | r <= d - 3: yes |
| 4 | 2 | 210 | 67 | 143 | r <= d - 3: no (mathematical only) |
| 4 | 3 | 210 | 7 | 203 | vacuous (I_1 = 2 identically) |
| total | | 798 | 196 | 602 | |

## Process disclosure for Session 93

Before S93-PREREG two exploratory scratch prototypes were compiled in `/tmp` against the S93-MERGE classes (not committed): (a) the determinant of the
h-orthogonal projection transport around the star-complex triangles; (b) a Hilbert–Mumford destabilising-subspace search for Gr(2,5)^k star configurations.
They informed which constructions are frozen in PR-SM93; the PR files freeze definitions, candidate classes and decision rules, not outcomes. Every result
used in a verdict is produced by operations committed after S93-PREREG.
