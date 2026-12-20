HISTORY: session95.bundle VERIFIED (refs session80..86, session88..95; Session87 void per AD-86). PRIMARY: git fetch session95.bundle session95 && git push origin session95:ccdr-derivation-audit (the GitHub web UI has dropped new directories, docs/prompts and docs/audit/inputs in S92, S93 and S94). If the web UI must be used: apply PUBLIC_DELTA_S95.zip on top of public head b8f6c2687e5743a51d8dae8f1862905877a08082; create every directory listed in WEB_UPLOAD_FIXUP.md (mathematics-coverage/, docs/prompts/, docs/audit/inputs/) and upload each file; delete pax_global_header and the tracked mathematics-coverage.json; create .gitattributes/.gitignore in the editor; then run python3 tools/session95/check_public_tree.py --profile WEB_UPLOAD <new head> <FINAL>; CONTENT must PASS with 0 missing paths.

# Session 95 handoff

- Branch `session95`; next task **T7381**. Public head at start: `b8f6c2687e5743a51d8dae8f1862905877a08082`; S94-FINAL `5d8c6426cd19e35a6b11f7d95873b19bdec2db62`.
- STRICT SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]; SPLIT_ALL SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*] (separate, AD-85 pending).
- Ledger 170 tasks / 149 ★, Rule-55 violations 0. Verifier 161/161, mutants 62/62; independent 49/49.
- Open: Q only on 2/17 holonomy components (P* carried); A3 premise (INVARIANT_BLIND); End_𝒯(L) = ℂ (no native P_Q, H-ISO conditional on supplied ι); 0 joint spectral survivors (irreducibility fails universally);
  orientation sign and family multiplicity not derived; MODE_DIRECTION_MAP ABSENT; termination conditional on γ; χ_(k,r) NOT_DERIVED; E₈ orbits BLOCKED beyond |S| = 4; 3D CDT BLOCKED.
- Pending decisions: AD-130 (default YES), AD-85; AD-97 adoption NOT YET.
- Push status: no push credentials in this environment; deliver via the bundle (primary) or the public delta (fallback).
- Reproduce: `bash tools/session95/reproduce95.sh`.

## Author questions (defaults apply if unanswered)
- **AD-161** — Gluing (T7243): the listed-edge union gives 2 components and the clique closure of shared vertex fibres 1 component with no unique invariant 2-plane. Should shared fibres across complexes be identified natively (clique closure) when a vacuum-fibre Q is sought? **Default: NO; the listed-edge union stays native and the clique closure is a labelled candidate.**
- **AD-162** — Termination (T7340): γ_j = G_{k−1}/G_k is not derived without a KK normalisation, so the post-event sequence is a RUNAWAY_OBSTRUCTION. Should S96 search the CCDR/Synthesis text for a source relation between G_k and G_{k−1}? **Default: YES, text search only; no supplied reset constant (Rule 125).**
- **AD-163** — Irreducibility (T7306) fails universally at the (A, H, J) sector level, while Chamseddine–Connes impose it at the A_LR level. Should an A_LR-level irreducibility branch be computed, typed EXTERNAL_COMPARATOR, alongside the native one? **Default: YES as a separate typed branch; STRICT unchanged.**
- **AD-164** — E₈ (T7362): extend Vinberg supports to |S| = 5..8 with the graded-semisimple carrier-algebra test under a declared budget? **Default: YES within a declared budget; otherwise BLOCKED_WITH_EXACT_REASON.**
- **AD-165** — 3D CDT transfer (T7342 BLOCKED): implement a small-slice enumeration as a finite-cutoff comparator? **Default: NO priority; it cannot change any native layer.**
