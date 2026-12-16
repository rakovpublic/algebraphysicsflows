# Session 73 report — T3471–T3640 (P1 first; P7, P8, P9 structural derivation)

**Session 73 CURRENT (T3471–T3640) — input `c563872` (2026-12-16):** **SM NOT_DERIVED; STRUCT BLOCKED on all nine paths (author and all-extensions); 0/54 N-gates; no three-family claim.** P1 first: face normalisation complete; route (b) gives two tastes (X5 not native); relaxed first order 150 edge one-forms, twist fails; J KO 6 reconciles product KO 2; bridge obstructed (square class -3 vs -1); mu^2 < 0 in the heat-kernel domain (C_Y = 6); X7b no native sign. FALSIFICATION WATCH: PR-MIN, PR-SH-1, PR-P8-3, PR-P9-3 select the orthogonal relation u(4); only PR-SEQ gives g''. D_EJP built (52-dim); no native doublet–triplet splitting; e8 = E8(-24) from the FTS, families (27,3)+(27bar,3bar) vector-like. P7 S1/S2 UNDERDETERMINED vs P8/P9 FALSIFIED. +20 operations (4160 -> 4180), 144 builders.

**Verification:** compile clean, exit 0, 20.3 s; focused Maven PASS, 20 tests, 0 failures, 0 errors, 0 skipped, exit 0, 240 s; P1 stack PASS, exit 0, 414 s; 18 entries OK (11 Session 72 entries REPRODUCED incl. m = 8 certificate 202.5 s; 7 Session 73 entries NEW); total 413.8 s; verify_session73 PASS 11/11 (0.5 s). Full suites NOT_RUN_RESOURCE_LIMIT. CI_NOT_RUN — Co-Scientist cannot launch CI in this session.

## Block B (P1, gated star tasks first)

- **T3486** PROVEN_COMPUTER_ASSISTED: Face Clifford/K-spinor normalisation on the slab with the unique lift: 45/45 faces and 40/40 hinges normalised; hinge holonomy classes {1, 5, 13, 65}; H^1 = 0. Star task closed before any Block C-G code (16:2x Z).
- **T3487** PROVEN_COMPUTER_ASSISTED: Route (b): irreducible K-spinor face transport on S_K x H: commutant on e+H gives taste multiplicity k_b = 2, identical on two gauge-equivalent lifts (rows 3487: dims 8/4/2 on both lifts).
- **T3488** NO_GO[NO_GO_SCOPED]: Two tastes: one-taste polarisation fails; X5 not natively resolved. Scope: irreducible face transport on the slab with the unique spin lift.
- **T3489** PROVEN_COMPUTER_ASSISTED: Relaxed first order on C(V) x A_F (T = 3, m = 1): 450 edges in the support count, 150 independent edge one-forms (local vector components), omega^2 support 165; scalar content per vertex as listed.
- **T3490** NO_GO[NO_GO_SCOPED]: Twist rho compatible with the Kaehler-Dirac grading: twisted first-order condition fails on 165 entries (H+-); no twisted local gauge content. Scope: twists by the grading automorphism on C(V) x A_F.
- **T3491** PROVEN_COMPUTER_ASSISTED: Lattice J on the doubled carrier: order zero holds, signs (eps, eps', eps'') = (1, 1, -1): KO 6; reconciled with the product KO = 2 mod 8 as 4 + 6 = 10 = 2 mod 8 (spacetime KO 4 x internal KO 6).
- **T3492** PROVEN_COMPUTER_ASSISTED: Y (16) under M2(Q(i)): exactly one complex doublet (rows 3492: 1, 1, 4, 0, 1; 25, 4); H1 <=> X5 implication recorded.
- **T3493** CONDITIONAL: CONDITIONAL_ON[X5]: doublet multiplicity on e+H + J e+H is 1 under one taste; route (b) gives two tastes, so without X5 the multiplicity doubles (taste partner doublet).
- **T3494** NO_GO[NO_GO_SCOPED]: P1 -> EJP bridge obstructed: square class of the real structure is -3 on the P1 side vs -1 on the EJP side (rows 3494); MAP node P1.MAP.bridge73 recorded NO_GO_SCOPED. Scope: maps preserving representation, Yukawa and J0.
- **T3495** PARTIALLY_PROVEN: Consequence: no P1 STRUCT component becomes MAP-supported; the obstructing invariant is the square class (row 3495).
- **T3496** PROVEN_COMPUTER_ASSISTED: Trace inequality e <= C_Y ||D_F||^2 a with exact C_Y = 6 for the P1 D0 data (rows 3496).
- **T3497** PROVEN_COMPUTER_ASSISTED: PR-P1-2: mu^2 = e f0 - 2 a f2 Lambda^2 < 0 for all Lambda^2 > C_Y f0 / (2 f2) ||D_F||^2 at every f >= 0; witnesses (f0, f2) = (1, 1), (2, 1/2), (3/2, 3): thresholds 3, 12, 3/2, mu^2 < 0 at 11/10 x threshold, = 0 on the top eigenspace at threshold. Native, domain-scoped; outside the heat-kernel domain the sign is not determined.
- **T3498** PROVEN_COMPUTER_ASSISTED: Gauge- and Higgs-kinetic coefficients positive (f0 x positive traces 13, 13).
- **T3499** PROVEN_COMPUTER_ASSISTED: Stabiliser of the D0-vacuum direction in the residual algebra: dim 10 = su(3) + u(1)_em + u(1)_(B-L) (u(1)_em present; B-L also unbroken).
- **T3500** PROVEN_COMPUTER_ASSISTED: Vacuum orientation: most negative eigenspace dim 3, colour invariant, a single doublet orbit (transitive, span 4): minimum on the doublet orbit, no colour or charge breaking.
- **T3501** NO_GO[NO_GO_SCOPED]: PR-X7b: c = +1 and c = -1 both Majorana-admissible (dim 16 each) and exchanged by the native symmetry S: no native sign; X7b stays CONDITIONAL.
- **T3502** CONDITIONAL: CONDITIONAL_ON[X7b]: the hypercharge lattice is the derived ray up to the X7b sign (conventional).
- **T3503** PROVEN_COMPUTER_ASSISTED: Anomaly traces of the residual algebra on the P1 matter carrier vanish identically (rows 3503).
- **T3504** PARTIALLY_PROVEN: Exotic inventory: 144 Majorana-block entries, 0 extra, 4 Y+-neutral singlets, 3 classes (row 3504); fates of the taste-partner doublet depend on X5.

## STRUCT table per active path

### P1

| Comp | Author | All extensions | Native witness (comparator) | Author blockers |
|---|---|---|---|---|
| S1 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X7a:SCENARIO, X7b:SCENARIO] | - | `P1.L3.hypercharge_ray_native` |
| S2 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X7a:SCENARIO, X7b:SCENARIO] | - | `P1.L3.hypercharge_ray_native` |
| S3 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X5:SCENARIO, X6:SCENARIO, X7a:SCENARIO, X7b:SCENARIO] | - | `P1.L1.taste_reduction_native`, `P1.L2.kd_real_structure`, `P1.L3.hypercharge_ray_native` |
| S4 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X7a:SCENARIO, X7b:SCENARIO] | - | `P1.L3.hypercharge_ray_native` |
| S5 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X5:SCENARIO, X6:SCENARIO, X7a:SCENARIO, X7b:SCENARIO] | - | `P1.L1.taste_reduction_native`, `P1.L2.kd_real_structure`, `P1.L3.hypercharge_ray_native` |
| S6 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X16.P1:SCENARIO, X5:SCENARIO, X6:SCENARIO, X7a:SCENARIO, X7b:SCENARIO] | - | `P1.L1.taste_reduction_native`, `P1.L2.kd_real_structure`, `P1.L3.hypercharge_ray_native`, `P1.L5.family_index_native` |
| S7 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[H1:SCENARIO] | - | `P1.L4.one_higgs_doublet` |
| S8 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[H1:SCENARIO, X6:SCENARIO, Y1:SCENARIO] | - | `P1.L2.kd_real_structure`, `P1.L4.one_higgs_doublet`, `P1.L6.yukawa_nonuniversal` |
| S9 | OPEN | OPEN | - | `P1.L4.ewsb` |
| S10 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[X17:SCENARIO] | - | `P1.L3.local_gauge_fields` |
| S11 | OPEN | OPEN | - | `P1.L4.exotics71` |

Outcome: author **BLOCKED**, all extensions **BLOCKED**.

### P7

| Comp | Author | All extensions | Native witness (comparator) | Author blockers |
|---|---|---|---|---|
| S1 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO, X20.P7:SCENARIO, X21.P7:SCENARIO] | su3:8,su2:3,u1:1 (match) | `P7.L1.bosonic_carrier73`, `P7.L2.tripotent_native71`, `P7.L4.relation73`, `SHARED.selection_types71` |
| S2 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO, X21.P7:SCENARIO] | Z6 (match) | `P7.L2.tripotent_native71`, `P7.L4.relation73`, `SHARED.selection_types71` |
| S3 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | 1:0,1:6,2:-3,3:-4,3:2,6:1 (match) | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S4 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | 6Y:primitive (match) | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S5 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | TrY=0,TrY3=0,mixed=0,Witten=even (match) | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S6 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X16.P7:SCENARIO] | - | `P7.L2.tripotent_native71`, `SHARED.e8_families73` |
| S7 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO, X20.P7:SCENARIO] | (1,2)_1/2:1 (match) | `P7.L1.bosonic_carrier73`, `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S8 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | - | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S9 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO, X18.P7:SCENARIO] | su3+u1em:9 (match) | `P7.L2.tripotent_native71`, `SHARED.ewsb_vacuum71`, `SHARED.selection_types71`, `SHARED.sh_orientation73` |
| S10 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[X17:SCENARIO] | - | `P7.L1.vertex_connection71` |
| S11 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[NO_GO_SCOPED] | - | `P7.L2.tripotent_native71`, `SHARED.dt_moment73`, `SHARED.exotics71`, `SHARED.families_e7_72`, `SHARED.proton_protection71` |

Outcome: author **BLOCKED**, all extensions **BLOCKED**.

### P8

| Comp | Author | All extensions | Native witness (comparator) | Author blockers |
|---|---|---|---|---|
| S1 | NO_GO[FALSIFIED|NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO, X20.P8:SCENARIO, X21.P8:SCENARIO] | su3:8,su2:3,u1:1 (match) | `P8.L1.bosonic_carrier73`, `P8.L2.bd_orbits71`, `P8.L4.relation73`, `SHARED.selection_types71` |
| S2 | NO_GO[FALSIFIED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO, X21.P8:SCENARIO] | Z6 (match) | `P8.L2.bd_orbits71`, `P8.L4.relation73`, `SHARED.selection_types71` |
| S3 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | 1:0,1:6,2:-3,3:-4,3:2,6:1 (match) | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S4 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | 6Y:primitive (match) | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S5 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | TrY=0,TrY3=0,mixed=0,Witten=even (match) | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S6 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X16.P8:SCENARIO] | - | `P8.L2.bd_orbits71`, `SHARED.e8_families73` |
| S7 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO, X20.P8:SCENARIO] | (1,2)_1/2:1 (match) | `P8.L1.bosonic_carrier73`, `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S8 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | - | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S9 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO, X18.P8:SCENARIO] | su3+u1em:9 (match) | `P8.L2.bd_orbits71`, `SHARED.ewsb_vacuum71`, `SHARED.selection_types71`, `SHARED.sh_orientation73` |
| S10 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[X17:SCENARIO] | - | `P8.L1.vertex_connection71` |
| S11 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[NO_GO_SCOPED] | - | `P8.L2.bd_orbits71`, `SHARED.dt_moment73`, `SHARED.exotics71`, `SHARED.families_e7_72`, `SHARED.proton_protection71` |

Outcome: author **BLOCKED**, all extensions **BLOCKED**.

### P9

| Comp | Author | All extensions | Native witness (comparator) | Author blockers |
|---|---|---|---|---|
| S1 | NO_GO[FALSIFIED|NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO, X20.P9:SCENARIO, X21.P9:SCENARIO] | su3:8,su2:3,u1:1 (match) | `P9.L1.bosonic_carrier73`, `P9.L2.tripotent_native71`, `P9.L4.relation73`, `SHARED.selection_types71` |
| S2 | NO_GO[FALSIFIED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO, X21.P9:SCENARIO] | Z6 (match) | `P9.L2.tripotent_native71`, `P9.L4.relation73`, `SHARED.selection_types71` |
| S3 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | 1:0,1:6,2:-3,3:-4,3:2,6:1 (match) | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S4 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | 6Y:primitive (match) | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S5 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | TrY=0,TrY3=0,mixed=0,Witten=even (match) | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S6 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X16.P9:SCENARIO] | - | `P9.L2.tripotent_native71`, `SHARED.e8_families73` |
| S7 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO, X20.P9:SCENARIO] | (1,2)_1/2:1 (match) | `P9.L1.bosonic_carrier73`, `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S8 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | - | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S9 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO, X18.P9:SCENARIO] | su3+u1em:9 (match) | `P9.L2.tripotent_native71`, `SHARED.ewsb_vacuum71`, `SHARED.selection_types71`, `SHARED.sh_orientation73` |
| S10 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[X17:SCENARIO] | - | `P9.L1.local_covariance71` |
| S11 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[NO_GO_SCOPED] | - | `P9.L2.tripotent_native71`, `SHARED.dt_moment73`, `SHARED.exotics71`, `SHARED.families_e7_72`, `SHARED.proton_protection71` |

Outcome: author **BLOCKED**, all extensions **BLOCKED**.

## Relation verdicts and falsification watch

- **T3520** NO_GO[UNDERDETERMINED]: PR-P7-2/3 on [3,2], [3,3], [4,3]: tau_A blind (colinear = orthogonal = 0: mixed minimisers); tau_B with beta > 0 min 58/7, 13, 130/7 with mixed minimisers (3, 44, 314 orbits; the orthogonality graph of the labels is triangle-free, so triangulated strips are frustrated); beta < 0 constant. X21 on P7 UNDERDETERMINED.
- **T3522** FALSIFIED: Structural falsification watch (P8): PR-P8-3 at sigma8 = +1 selects the ORTHOGONAL relation (u(4)) on chain4, diamond, chain5, 2+2 and the 2x3 grid (antichain trivial); at sigma8 = -1 orthogonal / constant / mixed; no sign selects colinear. tau_A blind/mixed.
- **T3524** FALSIFIED: Structural falsification watch (P9): L_B natively selects the ORTHOGONAL relation (N = 2: min 640/27, one orbit; continuum minimum 320/27 only at the orthogonal corner); N = 3, 4 forced mixtures; L_A blind.
- **T3525** PROVEN_COMPUTER_ASSISTED: PR-SEQ: the interface of the selected sector is V1(e1) (the only Peirce space with non-zero {V1, V2, V1} and {V1, V0, V1}, 54 each); it forces the colinear relation with stab_k(e1, e2) = 12 (su(3)+su(2)+u(1)).
- **T3526** FALSIFIED: PR-MIN selects u(5) -> u(4) (removes 9) over g'' (13): the ORTHOGONAL relation; reported as a structural falsification of PR-MIN as an SM-selection principle. Both PR-SEQ and PR-MIN reported.
- **T3533** FALSIFIED: FALSIFICATION WATCH: PR-MIN, PR-SH-1, PR-P8-3 (sigma8 = +1) and PR-P9-3 each select the orthogonal relation (u(4)) - a structural falsification of these principles as routes to g''; only PR-SEQ selects colinear. No principle selects Pati-Salam; the real-triplet orientation tie (T3549) leaves a colour-breaking direction degenerate.
- **T3536** NO_GO[UNDERDETERMINED]: Verdicts: X20 needed on P7, P8, P9; X21 UNDERDETERMINED on P7 and SHARED (PR-SEQ vs energy principles), natively ORTHOGONAL on P8 (sigma8 = +1) and P9 (against g''). Adoption states unchanged (NONE).

## D_EJP signs, triplet fate, families, S10

- **T3541** PROVEN_COMPUTER_ASSISTED: D_EJP on W + W* + A0 (+ conjugate blocks): dim 52 over Q(i), self-adjoint, odd for the pair grading, Yukawa block from the native trilinear symmetric, 188 non-zeros.
- **T3546** FALSIFIED: Induced I3 sign native: P_SH(e1, y) = 5/9, 2/9, 2/9, 0 at y = e1, e2, v, w; with f4 > 0 the minimum over the square is 0, only at the orthogonal corner: X21 (SHARED) natively ORTHOGONAL - structural falsification of the PR-SH-1 route to g''.
- **T3547** PROVEN_COMPUTER_ASSISTED: Induced single-field quartic q = 1/324 + (2/27) r (q(e1) = 5/324, q(e1+f) = 1/108): gamma > 0 natively selects the rank-2 orbit e1+f (stab 22), not the u(5) orbit e1: X14 sign now native (resolution) but adverse to the SM single-field step; listed in the falsification watch (T3557).
- **T3548** PROVEN_COMPUTER_ASSISTED: Induced A0 portal: eigenvalues m_H = m_H~ = 5/54, m_T = 4/27, m_T~ = 1/27 (same for y* = w); commutes with g''; mu^2 < 0 throughout the expansion domain (domain constant 1/3). Native, domain-scoped.
- **T3549** NO_GO[UNDERDETERMINED]: Orientation: the quartic is 1/8 on the four charged (null) directions and 1/16 on J0-real directions (preferred); the real doublet and the real triplet both have portal 5/54 (= (m_T + m_T~)/2): doublet vs colour-breaking real-triplet orientation is a tie at fourth order (stabilisers 9 vs 7).
- **T3567** NO_GO[NO_GO_SCOPED]: PR-DT-2: -mu^2 eigenvalues (H, H~, T, T~) = (0, 1/4, 0, 1/4), (1/4, 0, 0, 1/4), (1/4, 1/4, 0, 1) at (1,0), (0,1), (1,1): T is identically massless and the doublets are massive for a1, a2 > 0 - anti-splitting; no native DT and no tuning ratio.
- **T3570** NO_GO[NO_GO_SCOPED]: Combined: doublets massive in both portal and trilinear; T massive only via the trilinear, T~ only via the portal: no light doublet with heavy triplets natively. S11 triplet fate NO_GO_SCOPED on every EJP path.
- **T3586** PROVEN_COMPUTER_ASSISTED: e8 = e7 + sl2 + 56 x C^2 (133 + 3 + 112 = 248) from the native FTS; the odd^3 Jacobi identity fixes c1/c2 = -24 uniquely; sampled Jacobi on general elements: 0 defects (2 triples in development, 1 in the focused test), antisymmetry 0. Exhaustive Jacobi not run (cost).
- **T3587** PROVEN_COMPUTER_ASSISTED: Invariant form: lambda_sl2/lambda_e7 = 12, lambda_odd/lambda_e7 = -24 (unique); signature (112, 136): E8(-24) (maximal compact e7 + su2), not compact, not split.
- **T3589** PROVEN_COMPUTER_ASSISTED: Family content: 6 copies of 27 (dims e7[H = +-2] = 27/27, M[H = +-1] = 27/27), H-charge balance 0: (27, 3) + (27bar, 3bar), 6 W-copies counting conjugates: vector-like.
- **T3590** NO_GO[NO_GO_SCOPED]: Distler-Garibaldi: computed vector-likeness of the e6 x su(3) content (balance 0); the sl(2,C) Lorentz-embedding search was not run, so the obstruction is the literature theorem plus the computed balance. Scope: E8(-24) from the native FTS.
- **T3625** PARTIALLY_PROVEN: P1 local gauge content: relaxed first order supplies 150 edge one-forms (T3489) but only after dropping the first-order condition (an author-level choice); the twisted route fails (T3490). S10 on P1 unchanged.

## Task status counts

PROVEN_AND_IMPLEMENTED 51, OPEN 36, PROVEN_COMPUTER_ASSISTED 35, PARTIALLY_PROVEN 16, NO_GO 15, BLOCKED_WITH_EXACT_REASON 8, FALSIFIED 6, CONDITIONAL 3 (170 tasks).

- NO_GO: T3488[NO_GO_SCOPED], T3490[NO_GO_SCOPED], T3494[NO_GO_SCOPED], T3501[NO_GO_SCOPED], T3515[UNDERDETERMINED], T3516[NO_GO_SCOPED], T3520[UNDERDETERMINED], T3527[NO_GO_SCOPED], T3531[NO_GO_SCOPED], T3536[UNDERDETERMINED], T3549[UNDERDETERMINED], T3567[NO_GO_SCOPED], T3570[NO_GO_SCOPED], T3590[NO_GO_SCOPED], T3608[NO_GO_SCOPED].
- FALSIFIED: T3522, T3524, T3526, T3533, T3546, T3557.
- BLOCKED_WITH_EXACT_REASON: T3505, T3507, T3517, T3543, T3571, T3594, T3595, T3596.
- OPEN: 36 tasks (`docs/audit/TASK3471_PLUS_GAP_REGISTER.md`).

## Next

Next: T3641 — W-valued Kähler–Dirac operator on P7 (third deferral), then the Yukawa Clebsch–Gordan decomposition and the algebra action on H_F.

Documents: `docs/audit/TASK3471_PLUS_*`, `TASK3471_PLUS_TASK_RECORDS.json`, `BLOCKER_REGISTER.json`, `FALSIFICATIONS.json`, nine `PATH_STATUS.md` blocks.
