# Session 94 handoff

- Branch `session94`; next task **T7211**. Public head at start: `347962fcba53dc4e9b1c18d2accf6cce1920dfdf`.
- STRICT SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]; SPLIT_ALL SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*] (separate).
- Ledger 170 tasks / 132 ★, Rule-55 violations 0. Verifier 134/134, mutants 49/49; independent 48/48.
- Open: Q not derived at the vacuum fibre (P*); A3 premise; no native ι; A_F / Γ underdetermined; D_F invariance computed only for the first-order kernel (T7132, AD-151); MODE_DIRECTION_MAP ABSENT; E8 orbit classification BLOCKED_WITH_EXACT_REASON.
- Pending decisions: AD-130 (default YES), AD-85; AD-97 adoption NOT YET.
- Coverage: `mathematics-coverage.json` is generated (`python3 tools/coverage_store.py assemble`) from `mathematics-coverage/` (Rule 116).
- Reproduce: `bash tools/session94/reproduce94.sh`.

## Author questions (defaults apply if unanswered)
- **AD-149** — Holonomy reduction on 2/17 components (CX-PL, CX86-PLANE3) only. Should a *vacuum-fibre* Q be sought from a different native connection (e.g. curvature-weighted / Berry on Λ^even), or is P* accepted as the standing premise for P7? **Default: keep P* as a labelled premise; no new connection without a native construction.**
- **AD-150** — A_F is underdetermined (5 admissible algebras, 3 gradings). May a selector among them be sought only from first-order + unimodularity + anomaly cancellation applied jointly (all native constraints), with the Chamseddine–Connes choice kept as EXTERNAL_COMPARATOR? **Default: YES, joint native constraints only.**
- **AD-151** — T7132 now computes the invariance algebra of the Γ-odd first-order kernel (a subalgebra of the D_F family's). Refine it in S95 to the Hermitian J-compatible D_F family itself and identify the algebras (not only dimensions and su(2)_H / su(3) containment)? **Default: YES (output only, never imposed).**
- **AD-152** — The χ_k deformation space is not fixed by the source. Should the author fix it (volume-preserving log-extent vs general symmetric strain), or should both remain declared families? **Default: both remain declared (CANDIDATE_DYNAMICS, AD-146).**
