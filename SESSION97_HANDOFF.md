RELEASE STATE: session97.bundle VERIFIED with `git bundle verify` (refs session80..86, session88..97; Session87 void per AD-86) — see RELEASE_S97.json for the S97-FINAL commit and tree SHAs. Live public head at release: 9dfcbf5a8fb8f1ddb8fdd6ca8926a23af9f43a7f (NOT updated by this session: no push credentials; no push or web upload was observed). PRIMARY: git fetch session97.bundle session97 && git push origin session97:ccdr-derivation-audit. FALLBACK: apply PUBLIC_DELTA_S97.zip on 9dfcbf5a8fb8 and follow WEB_UPLOAD_FIXUP_S97.md (7 new directories, 220 paths, 2 deletions). CI_NOT_RUN.

# Session 97 handoff

- Branch `session97`; next task **T7721**; next author question **AD-194** (AD-187..AD-193 below carry defaults). Live public head at start: `9dfcbf5a8fb8f1ddb8fdd6ca8926a23af9f43a7f`; S97-MERGE `52d928a478d073b9e2e849e409e8f1a34c014b1b`.
- STRICT SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*] (governs); SPLIT_ALL SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*] (separate, AD-85 pending). Common origin: SEPARATE_PROGRAMMES. AD-97 adoption NOT YET.
- Ledger 170 tasks / 170 ★, Rule-55 violations 0. Verifier 149/149 checks, mutants 73/73; independent 48/48; CI_NOT_RUN.
- Open: UPDATE_LAW_ABSENT; content law absent (TRIGGER_TIME_UNDERDETERMINED); c_W dimension open; ORIENTATION_NOT_DETERMINED; mode-to-fold map absent (Q_MAX_UNDERDETERMINED); GLUING_ABSENT; A3_NOT_SELECTED; E8_CARRIER_CLASSIFICATION_PARTIAL.
- History: S97-PREREG holds preregistration documents only; probe runs and WIP commits (refs/heads/session97-wip) preceded it and are disclosed (DISCLOSURE_S97).
- Reproduce: `bash tools/session97/reproduce97.sh` (add `--export` to regenerate evidence97.json from the Java flows).

## Author questions (defaults apply if unanswered)

- **AD-187** — Adapters (T7561, T7710): the 20 deprecated S96 adapters call the legacy row builders (byte-identical by construction and by SHA-256) instead of re-deriving rows from the typed successors. Accept, or require re-derivation in S98? **Default:** Accept for S97; re-derivation from the typed results is an S98 task and the hashes must stay identical.
- **AD-188** — c_W (T7572, T7573): the source calls c_W ≈ 1/(8π²) the holographic-anomaly coefficient, a dimensionless boundary number, while the bulk χ_5 term needs [c_W] = L³ under R-ENT. Supply a bulk-to-boundary map with a length, or keep c_W dimensionally open? **Default:** Keep open (UNDERDETERMINED); no length is inserted.
- **AD-189** — Content law (T7601, T7602): χ(t) needs S(t). Supply a source content law, or keep constant comoving content as a labelled FIXTURE only? **Default:** FIXTURE only; TRIGGER_TIME_UNDERDETERMINED stands.
- **AD-190** — Time orientation (T7608, T7615): the selection theorem selects different extrema forward and backward. Fix the orientation of the 5 → 4 event, or keep ORIENTATION_NOT_DETERMINED? **Default:** Keep ORIENTATION_NOT_DETERMINED; both orientations reported.
- **AD-191** — Q gluing (T7662): no native inter-component transition exists. Admit a typed candidate transition from shared vertex fibres, investigate-only? **Default:** Investigate-only; never a STRICT closure.
- **AD-192** — Stable star (T7677): star 71 is the only Mumford-stable label configuration. Treat it as a typed candidate A3 locus, investigate-only? **Default:** Investigate-only; A3_NOT_SELECTED stands.
- **AD-193** — E8 (T7702): extend the carrier classification beyond root supports (G_0-conjugacy, carriers without a root support) within a declared budget? **Default:** YES, bounded; E8_CARRIER_CLASSIFICATION_PARTIAL until then.

