# Session 73 mathematical results (T3471–T3640)

Statuses from the closed enum; row ids of the registered *-73 operations equal the task they evidence. Pre-registered principles: commit `642d0f2f`.

## Coincidence table (T3535, no averaging)

| Principle | sha256 (prefix) | Verdict |
|---|---|---|
| PR-SEQ | 5b0508ddb545 | colinear (V1 interface), stab 12 |
| PR-MIN | d184febcfd78 | ORTHOGONAL (u(4)) |
| PR-P7-2 | 570765320aeb | blind (mixed) |
| PR-P7-3 | fcb60e93aee0 | mixed minimisers / constant |
| PR-P8-2 | 4635e5ae10da | blind |
| PR-P8-3 | 1dced517ce6d | ORTHOGONAL (sigma8 = +1) |
| PR-P9-2 | 50a36f54ab15 | blind |
| PR-P9-3 | 22d3e2d2e8a5 | ORTHOGONAL |
| PR-SH-1 | 81c97d273d1a | ORTHOGONAL; single field rank 2; mu^2 < 0 in domain; orientation tie |
| PR-DT-2 | 1e87fde25ec2 | no DT (T massless, doublets massive) |
| PR-P1-2 | 5e06d129c6ba | mu^2 < 0 in heat-kernel domain, C_Y = 6 |
| PR-X7b | f49ebb017d95 | no native sign |

## Sign inventory v2 (T3483, T3564)

| Sign | Where | Status |
|---|---|---|
| I3 (pair) | SHARED, PR-SH-1 | native: selects orthogonal |
| c / gamma (single field) | SHARED, PR-SH-1 | native gamma = 2/27 > 0: rank-2 orbit |
| mu^2 (EJP) | SHARED, PR-SH-1 | native < 0 in expansion domain |
| mu^2 (P1) | P1, PR-P1-2 | native < 0 for Lambda^2 > C_Y f0/(2 f2) ||D_F||^2 |
| orientation (doublet vs real triplet) | SHARED | tie at fourth order — UNDERDETERMINED |
| beta (P7), sigma8 (P8) | P7, P8 | free (X18 data) |

## PROVEN_COMPUTER_ASSISTED

- **T3486** (P1; S10): Face Clifford/K-spinor normalisation on the slab with the unique lift: 45/45 faces and 40/40 hinges normalised; hinge holonomy classes {1, 5, 13, 65}; H^1 = 0. Star task closed before any Block C-G code (16:2x Z).
- **T3487** (P1; S3, S7): Route (b): irreducible K-spinor face transport on S_K x H: commutant on e+H gives taste multiplicity k_b = 2, identical on two gauge-equivalent lifts (rows 3487: dims 8/4/2 on both lifts).
- **T3489** (P1; S10): Relaxed first order on C(V) x A_F (T = 3, m = 1): 450 edges in the support count, 150 independent edge one-forms (local vector components), omega^2 support 165; scalar content per vertex as listed.
- **T3491** (P1; S3): Lattice J on the doubled carrier: order zero holds, signs (eps, eps', eps'') = (1, 1, -1): KO 6; reconciled with the product KO = 2 mod 8 as 4 + 6 = 10 = 2 mod 8 (spacetime KO 4 x internal KO 6).
- **T3492** (P1; S7): Y (16) under M2(Q(i)): exactly one complex doublet (rows 3492: 1, 1, 4, 0, 1; 25, 4); H1 <=> X5 implication recorded.
- **T3496** (P1; S9): Trace inequality e <= C_Y ||D_F||^2 a with exact C_Y = 6 for the P1 D0 data (rows 3496).
- **T3497** (P1; S9): PR-P1-2: mu^2 = e f0 - 2 a f2 Lambda^2 < 0 for all Lambda^2 > C_Y f0 / (2 f2) ||D_F||^2 at every f >= 0; witnesses (f0, f2) = (1, 1), (2, 1/2), (3/2, 3): thresholds 3, 12, 3/2, mu^2 < 0 at 11/10 x threshold, = 0 on the top eigenspace at threshold. Native, domain-scoped; outside the heat-kernel domain the sign is not determined.
- **T3498** (P1; S9): Gauge- and Higgs-kinetic coefficients positive (f0 x positive traces 13, 13).
- **T3499** (P1; S7, S9): Stabiliser of the D0-vacuum direction in the residual algebra: dim 10 = su(3) + u(1)_em + u(1)_(B-L) (u(1)_em present; B-L also unbroken).
- **T3500** (P1; S9): Vacuum orientation: most negative eigenspace dim 3, colour invariant, a single doublet orbit (transitive, span 4): minimum on the doublet orbit, no colour or charge breaking.
- **T3503** (P1; S5): Anomaly traces of the residual algebra on the P1 matter carrier vanish identically (rows 3503).
- **T3511** (SHARED; S1, S2): Cohomogeneity one: k (46) on S(W): orbit types e1 (stab 25), e1+f (22), generic (16), tangents 21/24/30; normal slice {e1, f} of dim 2, polar (Dadok defects 0); r = F/|x|^4 in [1/12, 1/6] with r(e1) = 1/6, r(e1+f) = 1/12: the Session 72 frame phase diagram is complete (closes T3333 for one field).
- **T3512** (SHARED; S1): Peirce decomposition of W relative to e1 with the native triple product: dims (1, 10, 5), g'-irreducible (commutants 1, 1), 0 Peirce-rule violations.
- **T3513** (SHARED; S1, S2): Two-selector isotropy in k: colinear e2 in V1 12 (derived 11 + centre 1: su(3)+su(2)+u(1)); orthogonal f in V0 16 = u(4); V1 rank-4 types 7 and 11; generic, mixed and triples 7. Note: stab_k(e1, e2) is isomorphic to g'' but not the same span as the Session 69 line-stabiliser g'' (different u(1)).
- **T3514** (SHARED; S1, S2): Nine exact K0-invariants on W x W up to degree 4 (including I1-I4); only I3 separates V1 from V0 (values 6, 3, 3, 0 on identical / colinear / v / orthogonal); rank 4 on the square.
- **T3518** (P7; S1): Edge observable: Peirce components of x_j relative to x_i on the quadrangle labels; tau_A, tau_B, L_A, L_B tables (identical 1, 1, 1/2, 3520/81; colinear 0, 5/7, 0, 1984/81; orthogonal 0, 3/7, 0, 320/27), Peirce norms 6.
- **T3525** (SHARED; S1, S2): PR-SEQ: the interface of the selected sector is V1(e1) (the only Peirce space with non-zero {V1, V2, V1} and {V1, V0, V1}, 54 each); it forces the colinear relation with stab_k(e1, e2) = 12 (su(3)+su(2)+u(1)).
- **T3528** (SHARED; S1): All isotropy types reachable from pairs and triples: 12, 16, 11, 7 (pairs), 7 (triples); included in every principle's comparison.
- **T3529** (SHARED; S1): Second order along the square edges: P_SH(e1, .) = A + B cos 2t + C cos 4t with (7/18, 1/6, 0) on e1 -> e2 and (1/9, 1/9, 0) on e2 -> w; P'' = 4/9 > 0 at w (true local minimum along both edges), -4/9 at e2 along e2 -> w (colinear corner is a saddle).
- **T3532** (ALL; S1, S2): Path differentiation (F10): P7 S1/S2 now blocked by UNDERDETERMINED (PR-P7), P8 and P9 by FALSIFIED (PR-P8-3, PR-P9-3); the other nine components remain path-independent (SHARED via MAP). typed-graph-73 query 2: P7/P8 differ in 2 components, P7/P9 in 2, P8/P9 in 0.
- **T3535** (SHARED; S1, S2): Coincidence table (no averaging): PR-SEQ colinear; PR-MIN orthogonal; PR-P7-2 blind; PR-P7-3 mixed/constant; PR-P8-2 blind; PR-P8-3 orthogonal (sigma8 = +1); PR-P9-2 blind; PR-P9-3 orthogonal; PR-SH-1 orthogonal.
- **T3541** (SHARED; S1, S9): D_EJP on W + W* + A0 (+ conjugate blocks): dim 52 over Q(i), self-adjoint, odd for the pair grading, Yukawa block from the native trilinear symmetric, 188 non-zeros.
- **T3545** (SHARED; S1, S9): Trace identities exact; ||T_e1||^2 = 5/3; Higgs coefficient k_Y = 4/9 and selector coefficient kappa_T = 5/18 constant on the orbits.
- **T3547** (SHARED; S1, S2): Induced single-field quartic q = 1/324 + (2/27) r (q(e1) = 5/324, q(e1+f) = 1/108): gamma > 0 natively selects the rank-2 orbit e1+f (stab 22), not the u(5) orbit e1: X14 sign now native (resolution) but adverse to the SM single-field step; listed in the falsification watch (T3557).
- **T3548** (SHARED; S9): Induced A0 portal: eigenvalues m_H = m_H~ = 5/54, m_T = 4/27, m_T~ = 1/27 (same for y* = w); commutes with g''; mu^2 < 0 throughout the expansion domain (domain constant 1/3). Native, domain-scoped.
- **T3551** (SHARED; S9): Goldstone counts from orbit tangents: 21 (k at e1), 13 (stab_k(e1) at e2), 3 (g'' at the null and at the real doublet), matching the broken-generator table; full Hessian at a joint minimum not computed.
- **T3566** (SHARED; S11): Moment maps mu(e1), mu(e2) lie in k, commute with g'', span a rank-2 subspace of its 3-dim centraliser (span(Y, B-L, X)).
- **T3568** (SHARED; S11): Trilinear mass matrix: pairing ranks (H, H~, T, T~) = (2, 0, 3, 0) for e1, (0, 2, 3, 0) for e2, (2, 2, 3, 0) for e1 + e2: T~ never paired; doublets paired - not a missing-partner pattern.
- **T3569** (SHARED; S11): Higgs-lepton mixing under <e2>: rank 2 (present); with bosonic Higgs and fermionic L it requires separate carriers (X20); not removed natively.
- **T3572** (SHARED; S11): Broken generators 21, 13, 3 (k -> stab(e1) -> g'' -> stab_g''(h)), Goldstone counts match.
- **T3573** (SHARED; S4): A0 charges from the native isotropy: 6Y = -3 (dim 2), -2 (3), 2 (3), 3 (2).
- **T3586** (SHARED; S6): e8 = e7 + sl2 + 56 x C^2 (133 + 3 + 112 = 248) from the native FTS; the odd^3 Jacobi identity fixes c1/c2 = -24 uniquely; sampled Jacobi on general elements: 0 defects (2 triples in development, 1 in the focused test), antisymmetry 0. Exhaustive Jacobi not run (cost).
- **T3587** (SHARED; S6): Invariant form: lambda_sl2/lambda_e7 = 12, lambda_odd/lambda_e7 = -24 (unique); signature (112, 136): E8(-24) (maximal compact e7 + su2), not compact, not split.
- **T3588** (SHARED; S6): Centraliser of e6 (derived grade-0 part of e7) in e8: dim 8, derived 8 (semisimple, su(3)-type), parts 1 (e7) + 3 (sl2) + 4 (odd). Real form of the centraliser not identified.
- **T3589** (SHARED; S6): Family content: 6 copies of 27 (dims e7[H = +-2] = 27/27, M[H = +-1] = 27/27), H-charge balance 0: (27, 3) + (27bar, 3bar), 6 W-copies counting conjugates: vector-like.

## FALSIFIED

- **T3522** (P8; S1, S2): Structural falsification watch (P8): PR-P8-3 at sigma8 = +1 selects the ORTHOGONAL relation (u(4)) on chain4, diamond, chain5, 2+2 and the 2x3 grid (antichain trivial); at sigma8 = -1 orthogonal / constant / mixed; no sign selects colinear. tau_A blind/mixed.
- **T3524** (P9; S1, S2): Structural falsification watch (P9): L_B natively selects the ORTHOGONAL relation (N = 2: min 640/27, one orbit; continuum minimum 320/27 only at the orthogonal corner); N = 3, 4 forced mixtures; L_A blind.
- **T3526** (SHARED; S1): PR-MIN selects u(5) -> u(4) (removes 9) over g'' (13): the ORTHOGONAL relation; reported as a structural falsification of PR-MIN as an SM-selection principle. Both PR-SEQ and PR-MIN reported.
- **T3533** (ALL; S1, S2): FALSIFICATION WATCH: PR-MIN, PR-SH-1, PR-P8-3 (sigma8 = +1) and PR-P9-3 each select the orthogonal relation (u(4)) - a structural falsification of these principles as routes to g''; only PR-SEQ selects colinear. No principle selects Pati-Salam; the real-triplet orientation tie (T3549) leaves a colour-breaking direction degenerate.
- **T3546** (SHARED; S1, S2): Induced I3 sign native: P_SH(e1, y) = 5/9, 2/9, 2/9, 0 at y = e1, e2, v, w; with f4 > 0 the minimum over the square is 0, only at the orthogonal corner: X21 (SHARED) natively ORTHOGONAL - structural falsification of the PR-SH-1 route to g''.
- **T3557** (SHARED; S1, S7): FALSIFICATION WATCH (Block D): the induced potential selects u(4) for the pair and the rank-2 orbit for one field; a colour-breaking real-triplet vacuum is degenerate with the doublet at fourth order.

## NO_GO

- **T3488** (P1, NO_GO_SCOPED; S3): Two tastes: one-taste polarisation fails; X5 not natively resolved. Scope: irreducible face transport on the slab with the unique spin lift.
- **T3490** (P1, NO_GO_SCOPED; S10): Twist rho compatible with the Kaehler-Dirac grading: twisted first-order condition fails on 165 entries (H+-); no twisted local gauge content. Scope: twists by the grading automorphism on C(V) x A_F.
- **T3494** (P1, NO_GO_SCOPED; -): P1 -> EJP bridge obstructed: square class of the real structure is -3 on the P1 side vs -1 on the EJP side (rows 3494); MAP node P1.MAP.bridge73 recorded NO_GO_SCOPED. Scope: maps preserving representation, Yukawa and J0.
- **T3501** (P1, NO_GO_SCOPED; S4): PR-X7b: c = +1 and c = -1 both Majorana-admissible (dim 16 each) and exchanged by the native symmetry S: no native sign; X7b stays CONDITIONAL.
- **T3515** (SHARED, UNDERDETERMINED; S1, S2): Idempotent route: both the colinear and the orthogonal configurations are fixed by coefficient-free Jordan-pair relations (k_C stabilisers 27 / 24): the algebra does not force X21.
- **T3516** (ALL, NO_GO_SCOPED; S1, S7): Statistics separation: bosonic W-valued selector data are definable on each path (P7 CDT vertex 0-cochains, P8 causal-set element data, P9 CFS frame data), but the same W carries the fermionic matter and no native construction separates a bosonic copy: X20 needed on P7, P8, P9.
- **T3520** (P7, UNDERDETERMINED; S1, S2): PR-P7-2/3 on [3,2], [3,3], [4,3]: tau_A blind (colinear = orthogonal = 0: mixed minimisers); tau_B with beta > 0 min 58/7, 13, 130/7 with mixed minimisers (3, 44, 314 orbits; the orthogonality graph of the labels is triangle-free, so triangulated strips are frustrated); beta < 0 constant. X21 on P7 UNDERDETERMINED.
- **T3527** (SHARED, NO_GO_SCOPED; S1): Pati-Salam: so(6)+so(4) (21, semisimple) has no non-zero invariant in W: not reachable by W selectors under any principle.
- **T3531** (SHARED, NO_GO_SCOPED; S1, S2): Hierarchy: relation data do not order E6 -> SO(10)xU(1) -> U(5) -> SM: the induced single-field sign selects e1+f (not e1) and every energy principle selects u(4) at the second step; only PR-SEQ gives the SM order.
- **T3536** (ALL, UNDERDETERMINED; S1, S2, S7): Verdicts: X20 needed on P7, P8, P9; X21 UNDERDETERMINED on P7 and SHARED (PR-SEQ vs energy principles), natively ORTHOGONAL on P8 (sigma8 = +1) and P9 (against g''). Adoption states unchanged (NONE).
- **T3549** (SHARED, UNDERDETERMINED; S7, S9): Orientation: the quartic is 1/8 on the four charged (null) directions and 1/16 on J0-real directions (preferred); the real doublet and the real triplet both have portal 5/54 (= (m_T + m_T~)/2): doublet vs colour-breaking real-triplet orientation is a tie at fourth order (stabilisers 9 vs 7).
- **T3567** (SHARED, NO_GO_SCOPED; S11): PR-DT-2: -mu^2 eigenvalues (H, H~, T, T~) = (0, 1/4, 0, 1/4), (1/4, 0, 0, 1/4), (1/4, 1/4, 0, 1) at (1,0), (0,1), (1,1): T is identically massless and the doublets are massive for a1, a2 > 0 - anti-splitting; no native DT and no tuning ratio.
- **T3570** (SHARED, NO_GO_SCOPED; S11): Combined: doublets massive in both portal and trilinear; T massive only via the trilinear, T~ only via the portal: no light doublet with heavy triplets natively. S11 triplet fate NO_GO_SCOPED on every EJP path.
- **T3590** (SHARED, NO_GO_SCOPED; S6): Distler-Garibaldi: computed vector-likeness of the e6 x su(3) content (balance 0); the sl(2,C) Lorentz-embedding search was not run, so the obstruction is the literature theorem plus the computed balance. Scope: E8(-24) from the native FTS.
- **T3608** (ALL, NO_GO_SCOPED; S6): X16 per path: e8 vector-like (scoped), P7 Kaehler-Dirac route blocked, P8/P9 routes not run: X16 needed on P1, P7, P8, P9.

## CONDITIONAL

- **T3493** (P1; S7): CONDITIONAL_ON[X5]: doublet multiplicity on e+H + J e+H is 1 under one taste; route (b) gives two tastes, so without X5 the multiplicity doubles (taste partner doublet).
- **T3502** (P1; S4): CONDITIONAL_ON[X7b]: the hypercharge lattice is the derived ray up to the X7b sign (conventional).
- **T3506** (P1; S3, S4): CONDITIONAL_ON[X5, X6, X7a]: X5-X7a and X6-X7a interactions recorded as graph dependencies (P1 chirality and hypercharge nodes).

## PARTIALLY_PROVEN

- **T3495** (P1; -): Consequence: no P1 STRUCT component becomes MAP-supported; the obstructing invariant is the square class (row 3495).
- **T3504** (P1; S11): Exotic inventory: 144 Majorana-block entries, 0 extra, 4 Y+-neutral singlets, 3 classes (row 3504); fates of the taste-partner doublet depend on X5.
- **T3508** (P1; S9): Python: mu^2 thresholds and signs at the pre-registered witnesses recomputed exactly (check_signs73 item 2); route (b) multiplicity, relaxed counts, twist and bridge are not rebuilt in Python (Java exact only).
- **T3530** (SHARED; S1): Michel vs minimum: the colinear pair (isotropy 12) is MICHEL_CRITICAL but a saddle of P_SH; the orthogonal pair (16) is MICHEL_CRITICAL and the P_SH minimum (NATIVELY_SELECTED under PR-SH-1). Kept separate.
- **T3534** (SHARED; S1, S2): Python (independent u(5) model on L^0 + L^2 + L^4): Peirce dims (1, 10, 5), stabilisers 12 / 16 / 11 / 7 / mixed 7, PR-MIN counts 9 vs 13, triangle-free orthogonality graph; r range [1/12, 1/6]. The k-level Albert computations, the invariant ring and the path actions are Java-only.
- **T3542** (SHARED; S1, S9): Axioms: self-adjointness and oddness exact; real-structure KO signs, order zero and first order with respect to a native algebra not verified (no algebra representation on H_F constructed).
- **T3555** (SHARED; S1, S9): Python: Fourier/edge identities, q-line (alpha 1/324, gamma 2/27), portal tie and domain constant recomputed exactly; D_EJP matrices and traces not rebuilt in Python.
- **T3560** (SHARED; S7): Statistics: D_EJP acts on the fermionic H_F while selectors and Higgs enter as bosonic parameters; consistent only with a separate bosonic carrier (X20).
- **T3562** (SHARED; S7): J0 maps H <-> H~ and T <-> T~ (row 3549 flag); compatibility with an induced J on H_F not proven.
- **T3582** (SHARED; S11): Exotic inventory (partial): A0 triplet fates (T3570), Higgs-lepton mixing (T3569), single-field rank-2 vacuum (T3547); remaining states as in Session 72.
- **T3583** (SHARED; S11): Python: moment-portal pattern (T massless, doublets massive) and portal tie recomputed; trilinear matrix and flag group not rebuilt.
- **T3592** (SHARED; S6): Lemma (proved): an antilinear involution commuting with the gauge algebra intertwines R with its conjugate, so the content is vector-like. Applied: e8 (omega pairing, balance 0), the FTS 56 (Session 72), W + W* of D_EJP; not yet applied to every Session 70-73 carrier.
- **T3603** (SHARED; S6): e8 route: the count 3 is the su(3) fundamental dimension of the centraliser (forced by e8 > e6 + su(3)), but paired with 3bar (vector-like); other routes not evaluated.
- **T3605** (SHARED; S6): e8 route: three mirror 27bar copies, no native pairing mass computed.
- **T3607** (SHARED; S6): Python: e8 dimension and real-form arithmetic (248 = 133 + 3 + 112, index -24, 6 x 27 = 2 x 81) checked; Jacobi sample, centraliser and KD zero modes not rebuilt in Python.
- **T3625** (P1; S10): P1 local gauge content: relaxed first order supplies 150 edge one-forms (T3489) but only after dropping the first-order condition (an author-level choice); the twisted route fails (T3490). S10 on P1 unchanged.

## Literature anchors (labels only, never proof)

Chamseddine–Connes–Marcolli (spectral-action expansion); Boyle–Farnsworth (Jordan geometries); Michel (critical orbits); Dadok (polar representations); Distler–Garibaldi (no three-generation theory of everything from E8); Freudenthal / Tits (magic square, e8 from the 56).
