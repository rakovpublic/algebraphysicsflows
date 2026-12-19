# FRAME-FREE SELECTION — Session 90 (T6406–T6430)

Selection claims (rule 50): `A1_GENERIC` CARRIED (S89); `A1_AVOIDS_LOCUS[DF-WITT]` CONDITIONAL[frame ι]; `A1_CANONICAL` NO_GO_SCOPED[A1_CANONICAL].

| task | ★ | title | status | result | evidence | limitation |
|---|---|---|---|---|---|---|
| T6406 | ★ | Projector-form selector | PROVEN_AND_IMPLEMENTED | S-EIG-1 as a rank-1 spectral projector; sign-free on 45/45; equivariance = the charpoly/commutation rows | spectral-flag-90 #6413 |  |
| T6407 | ★ | Degenerate eigenspaces | PROVEN_AND_IMPLEMENTED | TT_DEGENERATE[m]: m = 2 on 8, m = 3 on 2 SIMP3 states; at a tie the eigenspace projector is canonical (10/10) while the choice of line is not | spectral-flag-90 #6411/#16414 |  |
| T6408 | ★ | Two-fold plane as a projector object | PROVEN_AND_IMPLEMENTED | two-fold plane = range of the rank-2 projector E_≤2, basis independent (90/90 nested) | spectral-flag-90 #6410 |  |
| T6409 | ★ | Stage 1: fold data ⇒ Π | NO_GO_SCOPED[native map fold data → Π] | the u(5) stabiliser of L_x (25 generators, all in so(q), compact, preserving L_x) acts irreducibly of complex type: complex commutant dim 1, antilinear commutant dim 0 ⇒ no Stab-invariant real structure or real 2-plane; Π needs a frame ι ∈ U(5)/O(5) | a1-bridge-90 #6418 |  |
| T6410 | ★ | D_FOLD reduction theorem (G5) | PROVEN_AND_IMPLEMENTED | D_FOLD reduction: on 10 DF-WITT planes L_y = N + σQ (10) and the twisted Π gives the same L_y (10): the edge depends only on Q ⊂ L_x, so D_FOLD ≡ a native choice of a 2-plane Q | a1-bridge-90 #6425 |  |
| T6411 | ★ | DF-SPEC candidate (AD-102) | BLOCKED_WITH_EXACT_REASON | DF-SPEC needs a Hermitian transition form on L_x from native data; the only native forms are U(5)-invariant (complex commutant dim 1 ⇒ scalar), which select no plane | a1-bridge-90 #6418 | AD-102 candidate cannot be defined natively |
| T6412 | ★ | TARGET_SHAPED audit | RECORDED | TARGET_SHAPED audit: DF-WITT uses the Witt frame order (frame-dependent, rule 52); DF-SPEC undefined; no candidate defined from x alone | a1-bridge-90 #6427 |  |
| T6413 | ★ | Stage 2: Π ⇒ A1 | PROVEN_AND_IMPLEMENTED | Π ⇒ A1 criterion reused: every constructed edge isotropic of dim 5 with dim L_x ∩ L_y = 3 (3/3, 3/3); Clifford γ(m)² = ½q(m,m) on 10/10, anticommutation 10/10 | a1-bridge-90 #6423/#6427 |  |
| T6414 | ★ | Claim 1 — `A1_GENERIC` | CARRIED | A1_GENERIC: carried from S89 (40/40 sample + S83 criterion); no new symbolic genericity proof in S90 | S89 | symbolic proof OPEN |
| T6415 | ★ | Claim 2 — `A1_AVOIDS_LOCUS[selector]` | CONDITIONAL[frame ι] | A1_AVOIDS_LOCUS[DF-WITT]: the three frame choices give 3 distinct edges, all A1 | a1-bridge-90 #6427 |  |
| T6416 | ★ | Claim 3 — `A1_CANONICAL[selector]` | NO_GO_SCOPED[A1_CANONICAL] | A1_CANONICAL fails: real and complex frame changes give different Q (cols 0, 0) and different edges | a1-bridge-90 #6427 |  |
| T6417 |  | Symbolic transition-state families | OPEN | symbolic transition-state families not constructed; the LCG generic sample (N = 4000) and W90 replace TS89 for the update question only | update-theorem-90 #6402 | S89 T6257 stays OPEN |
| T6418 |  | History dependence in projector form | RECORDED | history dependence d3 84/28, d4 210/84 carried; projector re-run not done | update-theorem-90 #6403 |  |
| T6419 | ★ | Locality | OPEN | no native vertex-to-region map constructed |  | S89 T6253 stays OPEN |
| T6420 | ★ | H_UNIQUE across overlapping stars | BLOCKED_WITH_EXACT_REASON | H_UNIQUE across stars needs T6419 |  |  |
| T6421 |  | Coherence ⇒ NPU / A3 | CARRIED | NPU/A3 per complex carried from S89 (4/16) | S89 |  |
| T6422 |  | CASCADE terminal re-evaluated | CONDITIONAL | SEQUENTIAL_CASCADE_CONDITIONAL[Q*_90 = {STATE_TYPE, S-FRAME, S-EIG-1, D_FOLD frame ι}] | update-theorem-90 #6404, a1-bridge-90 #6429 |  |
| T6423 |  | Q*_90 minimality | OPEN | Q*_90 minimality not computed by removal |  |  |
| T6424 |  | Sequential versus simultaneous | CARRIED | sequential vs simultaneous: S89 result carried | S89 |  |
| T6425 |  | Colour piece as the unfolded complement | PROVEN_AND_IMPLEMENTED | colour piece: N = L_x ∩ L_y has dimension 3 = the unfolded complement of Q (dim 2) on every DF-WITT plane | family-carrier-90 #6484, a1-bridge-90 #6425 |  |
| T6426 |  | Frame-change tests | PROVEN_AND_IMPLEMENTED | frame-change tests: real rotation f0+f2 and complex f0+i f2 change Q and the edge (3 distinct edges); Cayley O(3) on boxes: S-FRAME axis an eigenvector 0/15 | a1-bridge-90 #6427, spectral-flag-90 #6414 |  |
| T6427 |  | Predating quotes | PROVEN_AND_IMPLEMENTED | predating quotes for the cascade premises: ¶120 and ¶655 (blobs above); the update, D_FOLD and orientation premises have none | PREDATING_QUOTES_S83.json | S89 T6258 closed as 'no quote for F_UPDATE, D_FOLD, ORIENT' |
| T6428 |  | The six quantities | CARRIED | six quantities per route carried from S89 | S89 |  |
| T6429 | ★ | SELECTION/CASCADE terminal | CONDITIONAL | SELECTION/CASCADE: UPDATE_UNDERDETERMINED[{U0, U1}; A_src = BASE + COMM]; SPECTRAL_FLAG[U0]; A1 edge CONDITIONAL[frame / real structure iota in U(5)/O(5)]; provenance: STATE_TYPE and ι are PREMISE_SUPPLIED | typed-output-90 #6513 |  |
| T6430 |  | Document | RECORDED | FRAME_FREE_SELECTION_S90.md | docs/audit/FRAME_FREE_SELECTION_S90.md |  |
