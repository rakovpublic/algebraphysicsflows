RELEASE STATE: session96.bundle VERIFIED with `git bundle verify` (refs session80..86, session88..96; Session87 void per AD-86) — see RELEASE_S96.json for the S96-FINAL commit and tree SHAs. Live public head at release: 54c554d083dc91f164cac0b6f8b5091051401801 (NOT updated by this session: no push credentials; no push or web upload was observed). PRIMARY: git fetch session96.bundle session96 && git push origin session96:ccdr-derivation-audit. FALLBACK: apply PUBLIC_DELTA_S96.zip on 54c554d083dc and follow WEB_UPLOAD_FIXUP_S96.md (4 new directories, 173 paths, 2 deletions).

# Session 96 handoff

- Branch `session96`; next task **T7551**; next author question **AD-173**. Public head at start and at release: `54c554d083dc91f164cac0b6f8b5091051401801`; S95-FINAL2 `8bc660c5860e951c4042d91070f4a6a26eabc699`.
- STRICT SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*] (governs); SPLIT_ALL SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*] (separate, AD-85 pending). Common origin: SEPARATE_PROGRAMMES[missing link: mode->direction, direction->fold, fold->Q, Q->A3, A3->finite comparator, transition->SM objects].
- Ledger 170 tasks / 170 ★, Rule-55 violations 0. Verifier 152/152, mutants 74/74; independent 25/25; CI_NOT_RUN.
- Open: occupancy source specification incomplete and c_W units; fold direction a LINE only for simple spectra, no orientation, UPDATE_LAW_ABSENT, MODE_DIRECTION_MAP_ABSENT; transition conditional on γ and f;
  Q LOCAL_ONLY (no native gluing); A3 not selected (Kempf certified on 13/64); comparators EXTERNAL_COMPARATOR only, N = 3 an input; chirality not derived natively; E₈ supports enumerated (810,425 / 107, two algorithms), carrier underdetermined.
- Pending decisions: AD-85; AD-166..172 corrected-prompt defaults (DEFAULT_PENDING_AUTHOR); AD-97 adoption NOT YET.
- Reproduce: `bash tools/session96/reproduce96.sh`.

## Author questions (defaults apply if unanswered)
- **AD-173** — Occupancy kernel (T7397, C1): the source names M_ab = ⟨dx_a dx_b⟩_content but not the averaging region, normalisation or origin. Supply the region/normalisation from the CCDR text, or keep SOURCE_SPECIFICATION_INCOMPLETE? **Default: keep SOURCE_SPECIFICATION_INCOMPLETE; no region is chosen by the agent.**
- **AD-174** — c_W units (T7401, T7419): the curvature term needs [c_W] = L² while the source states c_W = O(1). Read c_W as c̃_W ℓ² with a named length ℓ, or leave the term dimensionally open? **Default: leave symbolic and flagged (Rule 136); no length scale is introduced.**
- **AD-175** — Update law (T7415, T7416, T7439): search the CCDR/Synthesis texts for a state update U_λ linking the unstable mode to the fold direction? **Default: YES, text search only; absent a quoted law, MODE_DIRECTION_MAP_ABSENT and UPDATE_LAW_ABSENT stand.**
- **AD-176** — Q gluing (T7461, T7473): Q is LOCAL_ONLY (23 stars). Investigate a native inter-component transport from the S95 connection data, typed investigate-only? **Default: YES investigate-only; no premise, no clique-closure gluing (AD-161 stands).**
- **AD-177** — Kempf scope (T7480): optima are certified on 13/64 unstable stars. Extend certification by an exact search over all maximal tori (weight-polytope distance) within a declared budget? **Default: YES within a declared budget; otherwise KEMPF_SCOPE_INCOMPLETE stands.**
- **AD-178** — E₈ carrier (T7539): implement Vinberg completeness and local-flatness tests on the 107 orbit representatives? **Default: YES, bounded; SUPPORT_ENUMERATED and E8_CARRIER_UNDERDETERMINED stay separate until then.**
- **AD-179** — Chirality (T7519, T7530): the native fold is a quotient without fixed points; S¹/ℤ₂ is not native. Should an orbifold fold with fixed points be admitted as a candidate object? **Default: NO; chirality stays CHIRALITY_NOT_DERIVED[native] with the S¹/ℤ₂ branch CONDITIONAL.**
