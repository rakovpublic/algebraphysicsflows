# Session 72 mathematical results (T3301–T3470)

Statuses from the closed enum; row ids of the registered Session 72 operations equal the task they evidence.

## PROVEN_COMPUTER_ASSISTED

- **T3318** (SHARED; S1, S2): Exact single-field phase diagram: bounded iff c > -6b (b > 0); minimum rank 1 for c < 0, rank 2 (orthogonal) for c > 0, degenerate at c = 0; witnesses (a,b,c) = (-1,1,3): V = -1/5; (-1,1,-3): -1/2; (-1,1,-12) unbounded.
- **T3346** (SHARED; S11): Native operators on A0: the g''-commutant has complex dim 4 (J0-commuting real part dim 4), the so10- and k-commutants dim 1; native candidates are (B-L)^2 and the so10 moment-map portal.
- **T3347** (SHARED; S11): Dimopoulos-Wilczek test: the so10-centraliser of g'' is 2-dim with a 1-dim part vanishing on the doublets (B-L: 0, 2, -2, 0 at 6Y = -3, -2, 2, 3); (B-L)^2 = 0 on doublets, 4 on triplets. It is an operator, not a native vev: no native field supplies it.
- **T3349** (SHARED; S11): The doublet zero is not lifted by any so10 portal on the J0-real carrier (and neither is the triplet).
- **T3358** (SHARED; S7, S9): Native real structure J0 = kappa o r_u on A0 (u = E00+E11): an so10-intertwiner, J0^2 = 1, J0 u = -u, preserves the hermitian form and the Jordan triple, J0(x o y) = -J0x o J0y; Fix(J0) = u-perp + iu is definite: one complex doublet and one complex triplet survive.
- **T3416** (P1; S10, S11): Spin lift on the slab S^3 x I (20 four-simplices, f-vector 10/35/60/55/20): Z2 Betti (1,0,0,1,0), relative (0,1,0,0,1), chi = 0; H^1 = H^2 = 0 so the w2-type obstruction group vanishes and the lift is unique (X19 NATIVE_RESOLUTION).

## NO_GO

- **T3326** (P1, UNDERDETERMINED; S9): lambda = b f0 / 2 > 0 natively; mu^2 = e f0 - 2 a f2 Lambda^2 changes sign at Lambda^2 = e f0 / (2 a f2): the EWSB sign is not fixed by the P1 spectral action without the cutoff scale relative to Yukawa traces.
- **T3331** (SHARED, NO_GO_SCOPED; S1): Isotropy of the single-field orbit types e1, e1+f, 2e1+f: stabiliser dims 25/22/16 in k and 24/21/15 in so10; dim g'' = 12 is none of them, so no single-field orbit type has isotropy g''. Scope: single field on W.
- **T3332** (SHARED, UNDERDETERMINED; S1, S2): Sign robustness: the bounded region c > -6b contains both signs of c, so the orbit type (rank 1 vs rank 2) is decided by a free coefficient; boundary c = 0.
- **T3337** (SHARED, UNDERDETERMINED; S1, S2): Two-field invariants on (e1,e2) / (e1,f) / (e1,e1): I1 = 36/36/36, I2 = 0/0/36, I3 = 3/0/6, I4 = 0/0/6, so10-stabiliser dims 12/16/24; only I3 separates (e1,e2) from (e1,f) and its coefficient is free (both signs bounded for small |coefficient|): UNDERDETERMINED.
- **T3348** (SHARED, NO_GO_SCOPED; S11): Moment-map portal: on the J0-real carrier it vanishes identically (no mass for D or T); on the complex carrier D and T get +-3/4 with signs set by free coefficients (UNDERDETERMINED). Scope: so10 portal on A0.
- **T3350** (SHARED, NO_GO_SCOPED; S11): No native heavy-triplet mechanism found; the Session 71 proton-protection NO_GO stands. Triplet fate node k.L4.triplet_fate72 = NO_GO_SCOPED unless X18.k.
- **T3374** (SHARED, NO_GO_SCOPED; S6): Under su(3) = stab(e1): 8v = 8s = 8c = 1+1+3+3bar, real (vector-like); triality permutes isomorphic real colour contents, so it cannot produce three chiral copies. Scope: octonionic triality on 8.
- **T3380** (SHARED, NO_GO_SCOPED; S6): On the slab S^3 x I the Kaehler-Dirac index of any flat bundle is rank x chi = 0 (chi = 0, T3416): no net chirality. Scope: slab; T^3 x I not tested.
- **T3385** (SHARED, NO_GO_SCOPED; S6): The 56 is irreducible under the conformal algebra (every weight block generates it; pairing rank 27): no e7-invariant chiral projector exists, and the 27 + 1 half is invariant only under the grading subalgebra. Scope: e7 route.
- **T3409** (P7, NO_GO_SCOPED; S10): Bergman links U_ij = B(x_i, x_j) on three vertex data in W: invertible, non-flat (holonomy rank(H - I) = 14, tr H = 1269319/86436); all 8 octonion sign automorphisms are globally covariant but none (0 of 7 non-trivial) is locally covariant, so vertex-built Bergman links are not a gauge connection. Scope: Bergman links of the bi-Cayley pair.
- **T3426** (P1, NO_GO_SCOPED; S6): APS/discrete index on the slab: index 0 for every flat twist (chi = 0); no net chirality from slab topology. Scope: slab, flat twists.

## PARTIALLY_PROVEN

- **T3306** (P1; S10): Stack extended: combinedCarrier63 [5, 3/4] (S71 arity bug fixed), m = 6, 7 certificates via the shared Collatz-Wielandt routine, spin topology, m = 8 certificate (s = 6121, u*(8) in [2.395246, 2.395249], u = 11/10 q). m = 9: OutOfMemoryError in Session64Derivation.stacked(9) at -Xmx6g (BLOCKED_WITH_EXACT_REASON). Relaxed first-order / twisted / doubled-carrier entries not built.
- **T3309** (ALL; S9, S11): Decision packet v5: S9a/S9b split stated, S11 variants (S11-strict, S11-heavy-allowed) evaluated qualitatively; X17 minimal form; X18 consequences. No author decision taken.
- **T3316** (SHARED; S1, S2, S4): Frame restriction of the K0-invariant quartics on W (frame e1, f with G(e1,e1) = G(f,f) = 6, G(e1,f) = 0, no mixed triple terms): |x|^4 -> (36, 72), F -> (6, 0) on (t1^4 + t2^4, t1^2 t2^2), rank 2 = dim of the Weyl-invariant quartics, no odd terms; an octonion sign automorphism swaps e1 and f (0 triple defects). Four two-field invariants I1..I4 defined. A0 and second-tripotent invariants not built.
- **T3317** (SHARED; S1, S2, S4): Orbit values r = F/|x|^4: e1 (rank 1) 1/6 = 1/g, e1+f (rank 2) 1/12 = 1/(2g) (g = 6); on the frame grid r lies in [1/12, 1/6], minimum only at |t1| = |t2|, maximum only at t1 t2 = 0. Pati-Salam-type orbit not evaluated.
- **T3352** (SHARED; S3, S7): A0 sector charges: doublets 6Y = -3, +3 (dim 2), triplets 6Y = -2, +2 (dim 3); J0 maps 6Y -> -6Y. Electric charges not tabulated.
- **T3361** (SHARED; S11): Exotics: colour triplets on A0 have no native mass (T3348-T3350); remaining exotics as in Session 71 (OPEN).
- **T3366** (SHARED; S6): Symbolic Freudenthal quartic on the 56: 2771 monomials, invariant under all 54 infinitesimal generators (26244 coefficient checks), coefficient vector (1,4,4,-4) unique; e7 dim 133. The e8 5-grading was not built.
- **T3373** (SHARED; S6): g2 derivations are local triality triples (D, D, D); the order-3 outer triality automorphism itself is not implemented.
- **T3402** (P9; S10): Finite CFS model (3 points, 4-dim spin spaces, signature (2,2)): local S-unitaries (Cayley transforms) preserve closed-chain spectra. The spin spaces do not carry the EJP fibre.
- **T3403** (P9; S10): Bargmann invariant tr P(x,y)P(y,z)P(z,x) = -13 - 33i, gauge invariant and non-real: the kernel defines a non-trivial transport (not pure gauge). No polar-decomposition connection built.
- **T3411** (ALL; S10): S10 per path re-wired to the Session 72 link nodes; S10 stays OPEN/NO_GO without X17.
- **T3429** (P1; S9): Spectral-action signs: Higgs quartic positive natively, mu^2 sign UNDERDETERMINED (T3326); gauge/Higgs kinetic signs not computed.
- **T3453** (ALL; -): Minimum repair sets per path computed from the all-extension blockers (S11: proton_protection71, families_e7_72, exotics71).

## PROVEN_AND_IMPLEMENTED

- **T3305** (P1; S10, S11): P1 stack run standalone: PASS, exit 0, 172 s; 11 OK, 0 failed/skipped; REPRODUCED 6, NEW 5.
- **T3308** (ALL; S9): X18.P1/X18.P7/X18.P8/X18.P9 added with adoption NONE; X19 added NONE + NATIVE_RESOLUTION (H^1 = H^2 = 0 on the slab, T3416). S9 depends on k.L4.vacuum72 = any(SHARED.ewsb_vacuum71 | P1 spectral sign) any(X18.k).
- **T3312** (ALL; S1, S2, S3, S4, S5, S6, S7, S8, S9, S10, S11): Starting STRUCT table = Session 71 Java table (all nine paths BLOCKED in the author state).
- **T3313** (ALL; -): Sign inventory: X14 orbit sign (c), P1 mu^2 sign, portal signs, two-field I3 sign, vacuum orientation — all listed with provenance in the gap register.
- **T3325** (P1; S9): PR-P1-1 registered and evaluated: spectral-action Higgs coefficients from cutoff moments f0, f2 (> 0) and Yukawa traces a, e, b (> 0).
- **T3341** (SHARED; -): Falsification watch: no principle selected an orbit type, so no falsification.
- **T3342** (ALL; S1, S2): Consequence table (rank 1 -> S71 colinear branch; rank 2 -> orthogonal branch, S1 witness unchanged) in the decision packet.
- **T3344** (ALL; -): Coincidence: PR-SH-0 and PR-P1-1 are both UNDERDETERMINED; nothing transfers.
- **T3363** (ALL; S11): S11 per path now depends on k.L4.triplet_fate72 (NO_GO_SCOPED; X18.k would make it conditional).
- **T3391** (ALL; S6): X16 verdicts: no family route gives three chiral copies; X16 stays NONE; S6 NO_GO on all paths (author).
- **T3394** (ALL; S6): No route produced exactly three chiral copies: no falsification.
- **T3410** (ALL; S10): X17 minimal form stated (independent g''-valued link variables on the native complex) in the decision packet.
- **T3437** (P1; S1, S2, S3, S4, S5, S6, S7, S8, S9, S10, S11): P1 STRUCT72 row computed (author BLOCKED: 10 NO_GO + S11 OPEN).
- **T3438** (P1; -): P1 nodes and decision-packet entries added.
- **T3439** (P1; -): Stack profile with per-entry seconds and peak memory recorded.
- **T3443** (P7; S1, S2, S3, S4, S5, S6, S7, S8, S9, S10, S11): P7 STRUCT72 row: author BLOCKED (11 NO_GO); all extensions: S1-S10 CONDITIONAL_ON, S11 NO_GO -> BLOCKED.
- **T3448** (P8; S1, S2, S3, S4, S5, S6, S7, S8, S9, S10, S11): P8 STRUCT72 row: author BLOCKED (11 NO_GO); all extensions: S11 NO_GO -> BLOCKED.
- **T3451** (P9; S1, S2, S3, S4, S5, S6, S7, S8, S9, S10, S11): P9 STRUCT72 row: author BLOCKED (11 NO_GO); all extensions: S11 NO_GO -> BLOCKED.
- **T3452** (ALL; S1, S2, S3, S4, S5, S6, S7, S8, S9, S10, S11): P7/P8/P9 rows are identical in both states: their differences (vertex/causal/CFS data) never reach the gate inputs, which are SHARED-dominated.
- **T3454** (ALL; S1, S2, S3, S4, S5, S7, S9): Gate repaired: witnesses computed natively (Session72Witness) for P7-P9, compared with the comparator only inside Session71StructGate.comparator(); a missing comparator is code 3 (never good); a mismatch is code 2.
- **T3457** (ALL; -): N-gates unchanged (author 0/0/54, all extensions 0/18/36); STRUCT never promotes N-gates.
- **T3458** (ALL; -): Task records, blocker register, falsifications written.
- **T3459** (ALL; -): Typed graph v7 JSON + schema + md and nine PATH_STATUS blocks written.
- **T3460** (ALL; -): Extension register v7 and decision packet v5 written.
- **T3461** (ALL; -): Mathematical results document written.
- **T3462** (ALL; -): Gap register written.
- **T3463** (ALL; -): Structural SM report written.

## Literature anchors (labels only, never proof)

Chamseddine–Connes–Marcolli (spectral-action Higgs coefficients); Dimopoulos–Wilczek (B−L doublet–triplet splitting); Michel (critical orbits); Freudenthal/Krutelevich (quartic of the 56); Dubois-Violette–Todorov, Boyle, Furey (triality / three-generation proposals); Finster (causal fermion systems).
