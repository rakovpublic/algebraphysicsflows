# Session 77 structural SM report (T4151–T4320)

**Session 77 CURRENT (T4151–T4320) — input `d2861775`, structural mode (2026-12-17):** **SM NOT_DERIVED; STRUCT BLOCKED on all nine paths (author baseline and all-extensions); 0/54 N-gates; no three-family claim; D1 not reached.** Block B: theorem A1 ⇔ X22 + X23b-edge ⇔ X22 + B-admissibility for the X23a interpolant (exact polarisation identity); no native source for e1 / J / l / p or E22; the hard core admits multi-line stars, so A3 is an explicit premise (Session 75 implicit premise found); criterion (X) selects the one-line orbit type, Michel criticality does not. Block C: homogeneous-space connection data native (complement non-unique, curvature rank 13); S10 CONDITIONAL_ON[X17-min]. Block D: selector composites are triplet-only, no native bosonic doublet carrier (X25 NONE); S11-ALG projector P_D = (36Y² − 4)/5 native on A0 → S11-ALG CONDITIONAL_ON[X25]; S11-DYN deferred. Block E: index / grid / Peirce routes give one or overlapping copies (NO_GO_SCOPED). Block F: six-sector content, primitive lattice hypercharge (6Y = −3, 2, −4, 1, 6, 0), anomalies vanish, B−L — matter realisation CONDITIONAL on a fermionic MAP. +14 operations (4246 -> 4260).

**Verification:** compile clean offline, exit 0, 21.7 s; focused Maven PASS 47/47, exit 0, 344.1 s; independent Python 21/21; verify_session77 PASS 13/13. Full suites NOT_RUN_RESOURCE_LIMIT. CI_NOT_RUN — Co-Scientist cannot launch CI in this session.

## 1. Selection spine (★)

- **T4166. Prove or refute the axiom reduction X22 ∧ X23b ↔ A1 on the repository objects.** — PROVEN_COMPUTER_ASSISTED: THEOREM: for the X23a affine (Whitney) interpolant with pure vertex values, q(sum t_i x_i) = sum_{i<j} 2 t_i t_j q(x_i, x_j); hence A1 (all-face cone-valuedness) <=> every edge pencil pure (X23b as edge cone-valuedness) <=> X22 + B-admissibility. Checked on simplices k = 1..5 (120 checks each, 0 failures); converse: quadratic forms fixed by barycentric values (rank (k+1)(k+2)/2); 969 test triples: all-edge-pure 228 = face-pure 228; X22 alone does not imply A1 (588 X22-only triples). Equivalence is a theorem edge, not an adoption (AD-12 NO).
- **T4167. Jordan-theoretic characterisation of the selection datum.** — PROVEN_COMPUTER_ASSISTED: (i) pure cone = minimal tripotents up to scale (44/44; Peirce dims of e1 (1, 10, 5)); (ii) colinear (cap 3) <=> P0(x)y = 0 <=> q(x, y) = 0 (166/166), while Jordan collinearity is strictly stronger (= cap 3 and h-orthogonal, 135 of 166); (iii) orthogonal => cap 1 (56/56), cap 1 strictly larger (110).
- **T4168. Equivalent characterisations of the point + line stabiliser.** — PARTIALLY_PROVEN: (a) PROVEN: Stab_so10(point + line) = su(5)_J cap Stab(V6) = 12 (u5 version 13 = Stab_k([e1], line)); k versions 25 / 26 / 22 / 13. (c) PROVEN: F4 = Der(Albert) 52, Stab(E22) = spin(9) 36. (b) BLOCKED_WITH_EXACT_REASON: the octonionic-unit form needs a complex unit of O inside the repository Albert model; no native object supplies it.
- **T4169. Native-source inventory for each characterising datum.** — NO_GO[NO_GO_SCOPED]: Native-source inventory: six existing objects (k-invariants, Albert frame E00+E11, E00, Kaehler-Dirac, CDT, real structure c) have stabilisers 46, 28, 29, 46, 46, 45 and supply none of e1, collinear partner, J, sigma, l, p; commutant of so10 on W and A0 is C. Scope: the listed repository objects.
- **T4170. The CDT 3+1 / internal splitting candidate.** — NO_GO[NO_GO_SCOPED]: No MAP.CDT_dynamics->P7.internal exists; k-invariant vectors in W and A0 are 0, so an internal datum from CDT data without such a map cannot split 10 = 4 + 6 or fix J. Needed: an equivariant identification of a CDT tangent frame with internal directions (not added).
- **T4171. One-line condition from the CCDR hard core (A3).** — NO_GO[NO_GO_SCOPED]: PR-LINE-1 outcome (ii): with the native qRank filtration, interior hard-core stars (degree 6) admit 13303161 labellings: 0 lines 1, 1 line 7280, 2 lines 434760, >= 3 lines 12861120; boundary stars 76041 (75240 with >= 2 lines); stable on [3,3], [4,3], [4,4], [5,4]; max 6 lines. The hard core implies admissibility but not one line per star: A3 has no native source. Finding: Session 75 node x14_content75 used one line per star implicitly; Session 77 makes A3 explicit.
- **T4172. Principal / minimal isotropy and Michel criticality of star types.** — PROVEN_COMPUTER_ASSISTED: Isotropy stratification of admissible stars: 34 weight classes; constant Stab 24/25 (so10 / k), one-line 12/13, two-line transverse 8/9, cone-plane 6/7, minimum 4/5. Criterion (X) (maximal non-constant isotropy) selects the one-line class uniquely; criterion (P) (principal) does not.
- **T4173. Neher-grid structure of the selection.** — NO_GO[NO_GO_SCOPED]: Neher grids on the 16 weight lines (collinear degree 10, orthogonal degree 5): 16 five-cliques and 40 four-cliques; 80 collinear and 40 orthogonal pairs. Stab_k: collinear pair 14, orthogonal pair 18, 5-clique 26, 4-clique 20; collinear and orthogonal pairs are both minimal grids, so grids do not single out (E22, e1, e2).
- **T4174. X10-SEL: the frame idempotent E22.** — NO_GO[NO_GO_SCOPED]: X10-SEL: f4 52, str 79; Stab_f4(E22) = Stab_f4(E00) = Stab_f4(E11) = 36; f4-orbit of E22 dim 16, Stab_str(E22) 62; no native object fixes E22. E22 definable (primitive idempotent) but not natively selected: X10 stays a representative convention.
- **T4175. P7 S1/S2 status after the spine.** — CONDITIONAL CONDITIONAL_ON[A1 or (X22, X23b), X23a (AUTHOR_DEFINITION), A3, X10]: P7 S1 / S2 after the spine: remaining premises {A1 or (X22, X23b), X23a, A3, X10}; none promoted (T4169-T4174 give no native source; equivalences never promote). AD-12 = YES would replace (X22, X23b) by A1 only. The S11-ALG branch depends downstream on these selection data (P_D built from g'').

## 2. S10: composite connection (AD-8)

- **T4196. Reductive / symmetric structure of the decorated-star orbit.** — PROVEN_COMPUTER_ASSISTED: k = h + m, h = Stab_k(p) 13, m 33 (Ad(h)-invariant); complement depends on the invariant form and Hom_h(m, h) = 2 (no unique complement); (k, h) not symmetric, (k, u5), (u5, h) symmetric; [m, m]_h rank 13.
- **T4197. Canonical transporters between decorated stars.** — NO_GO[NO_GO_SCOPED]: No native edge path: the S76 transporter maps e1 to e2 but has a non-zero h-component (not a transvection); the complex has no native map into K/G'' with edge paths, so transporters are defined only up to Stab(p_i) and a path choice.
- **T4198. Composite link field and gauge law.** — CONDITIONAL CONDITIONAL_ON[X17]: With a chosen edge path the links transform correctly and are representative-independent up to stabiliser gauge, but the path / section is not configuration-derived.
- **T4199. Holonomy and curvature of the composite connection.** — PARTIALLY_PROVEN: Homogeneous-space curvature rank 13 (non-zero). Graph holonomy BLOCKED (needs a path choice); vertex-section links have trivial plaquette holonomy (pure gauge, as S71 T3251).
- **T4200. AD-8 verdict for the composite connection.** — CONDITIONAL CONDITIONAL_ON[X17-min]: AD-8 verdict: S10 not NATIVE (no derivation_mode=COMPOSITE): missing native map into K/G'', edge paths, configuration-derived sections, pullback holonomy.
- **T4201. Composite gauge content.** — PROVEN_COMPUTER_ASSISTED: h-valued part: [h, h] 11 (su3 + su2), centre 2; solder form on m_C splits into central-character eigenspaces of complex dims 6, 6, 6, 6, 3, 3, 1, 1 (9 characters): coset directions, not gauge components.

## 3. S11: carriers and S11-ALG (AD-11)

- **T4221. Classify native composite bosonic A0-valued carriers.** — PROVEN_COMPUTER_ASSISTED: Composite classification (q-values are covectors on A0, dual action): q(e1, W) dim 5 = doublet + triplet (6Y -3, -3, 2, 2, 2); q(l, W) 7 (doublets + triplet); N = q(e1,W) cap q(e2,W) 3 (triplet only); edge composites on one-line A1 configurations 0; cone- and orbit-tangent fluctuation composites 3 (triplet only); multi-line composites 5; all g''-invariant.
- **T4222. \(\mathfrak g''\) content and background support of each composite.** — PROVEN_COMPUTER_ASSISTED: Edge composites vanish on the one-line background; triplet-only composites arise from fluctuations; doublet-containing composites need an independent W-valued bosonic field or multi-line stars.
- **T4223. Doublet content of composite carriers.** — NO_GO[NO_GO_SCOPED]: No composite from selector data alone contains a doublet (|6Y| = 3); doublets appear only with triplets in composites needing extra fields.
- **T4224. X25 verdict.** — NO_GO[NO_GO_SCOPED]: X25 verdict: no native bosonic A0 carrier (no native configuration space with doublet support). X25 stays NONE.
- **T4225. S11-ALG evaluation under AD-11.** — CONDITIONAL CONDITIONAL_ON[X25]: S11-ALG: commutant of g'' on A0 = 4; P_D = (36 Y^2 - 4)/5 is idempotent, g''-equivariant, rank 4, the unique equivariant idempotent onto the doublet pair: native on A0, applicable to a carrier only if X25 holds.
- **T4226. Algebraic symmetry / kernel inventory for deferred scenario A (S11-DYN).** — BLOCKED_WITH_EXACT_REASON: S11-DYN inventory: ALGEBRAIC_PROTECTION_CANDIDATE (P_D) but NO_NATIVE_PROTECTION (no symmetry forces a doublet kernel). Exact blocker: mass ordering / dynamics frozen by AD-13; deferred to S11-DYN.

S11 versions: historical S11-v1 (AD-3) = NO_GO[NO_GO_SCOPED|UNDERDETERMINED]; operative S11-ALG = NO_GO[NO_GO_SCOPED|UNDERDETERMINED]; S11-DYN not evaluated (AD-13).

## 4. Families and one family

- **T4246. Index route on native selection moduli.** — NO_GO[NO_GO_SCOPED]: Index route: chi(OG(5,10)) 16, H^0(O(1)) = W* (one copy, multiplicity 1); lines through e1 chi 10; lines variety 80 fixed lines; incidence 160; K/H chi 0 (rank 5 < 6). No preregistered index yields three equivalent chiral copies.
- **T4247. Collinear-family / grid route.** — NO_GO[NO_GO_SCOPED]: Grid route: the 5-clique through e1, e2 gives 4 decorated stars with common Stab_k 5: overlapping submodules of one W.
- **T4248. Peirce-copy route.** — NO_GO[NO_GO_SCOPED]: Peirce copies sigma^k W: pairwise overlaps 8, triple 0, sum 24; common g'' of the three copies dim 8 (su3 only); no three equivalent chiral contents.
- **T4249. Family verdict X16.P7.** — NO_GO[NO_GO_SCOPED]: X16.P7: every route NO_GO_SCOPED; X16.P7 NONE.
- **T4266. One-family content from the decorated star.** — CONDITIONAL CONDITIONAL_ON[fermionic MAP (Kaehler-Dirac carrier), A1 or (X22, X23b), X23a (AUTHOR_DEFINITION), A3, X10]: W under g'' = six pairwise non-isomorphic sectors (dims 2, 3, 3, 6, 1, 1: L, d^c, u^c, Q, e^c, nu^c) as functions of the selection data; realisation on a native fermionic carrier not established.
- **T4267. Hypercharge ray and normalisation.** — PROVEN_COMPUTER_ASSISTED: Hypercharge from the native centre of g'' with primitive integral character on the faithful lattice (no multiplicity normalisation): 6Y = -3, 2, -4, 1, 6, 0 on (L, d^c, u^c, Q, e^c, nu^c); A0 -3, -2, 2, 3; central kernel Z6.
- **T4268. Anomaly cancellation as a theorem.** — PROVEN_COMPUTER_ASSISTED: Anomalies vanish (SU3^3, SU3^2 U1, SU2^2 U1, U1^3, grav-U1); Witten parity even; independent traces 0. Theorem for the algebraic content.
- **T4269. Chirality and real structure.** — CONDITIONAL CONDITIONAL_ON[fermionic MAP (Kaehler-Dirac carrier)]: W is chiral under g'' (one self-conjugate sector nu^c); native fermionic carrier map absent.

## 5. Native versus conditional STRUCT per active path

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
| S1 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO, X20.P7:SCENARIO] | su3:8,su2:3,u1:1 (match) | `P7.L1.bosonic_carrier73`, `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S2 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | Z6 (match) | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S3 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | 1:0,1:6,2:-3,3:-4,3:2,6:1 (match) | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S4 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | 6Y:primitive (match) | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S5 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | TrY=0,TrY3=0,mixed=0,Witten=even (match) | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S6 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X16.P7:SCENARIO] | - | `P7.L2.tripotent_native71`, `SHARED.families75` |
| S7 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO, X20.P7:SCENARIO] | (1,2)_1/2:1 (match) | `P7.L1.bosonic_carrier73`, `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S8 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO] | - | `P7.L2.tripotent_native71`, `SHARED.selection_types71` |
| S9 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P7:SCENARIO, X14:SCENARIO, X18.P7:SCENARIO] | su3+u1em:9 (match) | `P7.L2.tripotent_native71`, `SHARED.ewsb_vacuum71`, `SHARED.selection_types71`, `SHARED.sh3_orientation75` |
| S10 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[X17:SCENARIO] | - | `P7.L1.vertex_connection71` |
| S11 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[NO_GO_SCOPED] | - | `P7.L2.tripotent_native71`, `SHARED.exotics71`, `SHARED.families_e7_72`, `SHARED.proton_protection71`, `X.X25` |

Outcome: author **BLOCKED**, all extensions **BLOCKED**.

### P8

| Comp | Author | All extensions | Native witness (comparator) | Author blockers |
|---|---|---|---|---|
| S1 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[NO_GO_SCOPED] | su3:8,su2:3,u1:1 (match) | `P8.L1.bosonic_carrier73`, `P8.L2.bd_orbits71`, `P8.L4.line_rule74`, `SHARED.selection_types71` |
| S2 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[NO_GO_SCOPED] | Z6 (match) | `P8.L2.bd_orbits71`, `P8.L4.line_rule74`, `SHARED.selection_types71` |
| S3 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | 1:0,1:6,2:-3,3:-4,3:2,6:1 (match) | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S4 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | 6Y:primitive (match) | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S5 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | TrY=0,TrY3=0,mixed=0,Witten=even (match) | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S6 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X16.P8:SCENARIO] | - | `P8.L2.bd_orbits71`, `SHARED.families74` |
| S7 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO, X20.P8:SCENARIO] | (1,2)_1/2:1 (match) | `P8.L1.bosonic_carrier73`, `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S8 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO] | - | `P8.L2.bd_orbits71`, `SHARED.selection_types71` |
| S9 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P8:SCENARIO, X14:SCENARIO, X18.P8:SCENARIO] | su3+u1em:9 (match) | `P8.L2.bd_orbits71`, `SHARED.ewsb_vacuum71`, `SHARED.selection_types71`, `SHARED.sh2_orientation74` |
| S10 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[X17:SCENARIO] | - | `P8.L1.vertex_connection71` |
| S11 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[NO_GO_SCOPED] | - | `P8.L2.bd_orbits71`, `SHARED.dt_joint74`, `SHARED.exotics71`, `SHARED.families_e7_72`, `SHARED.proton_protection71` |

Outcome: author **BLOCKED**, all extensions **BLOCKED**.

### P9

| Comp | Author | All extensions | Native witness (comparator) | Author blockers |
|---|---|---|---|---|
| S1 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[UNDERDETERMINED] | su3:8,su2:3,u1:1 (match) | `P9.L1.bosonic_carrier73`, `P9.L2.tripotent_native71`, `P9.L4.line_rule74`, `SHARED.selection_types71` |
| S2 | NO_GO[UNDERDETERMINED] | NO_GO[UNDERDETERMINED] | Z6 (match) | `P9.L2.tripotent_native71`, `P9.L4.line_rule74`, `SHARED.selection_types71` |
| S3 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | 1:0,1:6,2:-3,3:-4,3:2,6:1 (match) | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S4 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | 6Y:primitive (match) | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S5 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | TrY=0,TrY3=0,mixed=0,Witten=even (match) | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S6 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X16.P9:SCENARIO] | - | `P9.L2.tripotent_native71`, `SHARED.families74` |
| S7 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO, X20.P9:SCENARIO] | (1,2)_1/2:1 (match) | `P9.L1.bosonic_carrier73`, `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S8 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO] | - | `P9.L2.tripotent_native71`, `SHARED.selection_types71` |
| S9 | NO_GO[UNDERDETERMINED] | CONDITIONAL_ON[X10.P9:SCENARIO, X14:SCENARIO, X18.P9:SCENARIO] | su3+u1em:9 (match) | `P9.L2.tripotent_native71`, `SHARED.ewsb_vacuum71`, `SHARED.selection_types71`, `SHARED.sh2_orientation74` |
| S10 | NO_GO[NO_GO_SCOPED] | CONDITIONAL_ON[X17:SCENARIO] | - | `P9.L1.local_covariance71` |
| S11 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[NO_GO_SCOPED] | - | `P9.L2.tripotent_native71`, `SHARED.dt_joint74`, `SHARED.exotics71`, `SHARED.families_e7_72`, `SHARED.proton_protection71` |

Outcome: author **BLOCKED**, all extensions **BLOCKED**.

## 6. Cross-path (P8 / P9 / P1)

- **T4186. P8 / P9 rows for the spine.** — NO_GO[NO_GO_SCOPED]: P8 has no Whitney interpolation: A1 is not definable on its own data; A3 and grids only on the SHARED W block via MAP (no native source).
- **T4294. P8 STRUCT row.** — PROVEN_COMPUTER_ASSISTED: P8 STRUCT77 BLOCKED in author mode, unchanged.
- **T4295. P9 row.** — PARTIALLY_PROVEN: P9 frame + unit: point + line characterisation (a) holds on SHARED data; octonionic unit not native.
- **T4296. P9 STRUCT row.** — PROVEN_COMPUTER_ASSISTED: P9 STRUCT77 BLOCKED in author mode.
- **T4278. P1 MAP for the one-family spine.** — BLOCKED_WITH_EXACT_REASON: P1 MAP supplies Kaehler-Dirac and foliation, not a chiral carrier: no map from KD tastes to the W content.

Cross-path differences trace to own data: interpolation (A1) exists only on P7; frame + unit on P9; order data on P8; P1 contributes only through MAP.CDT_dynamics->P7.

## 7. D1 and the minimum premise set

- **T4288. P7 minimum premise set.** — PROVEN_COMPUTER_ASSISTED: Minimal non-native premise set: A1 or (X22, X23b), X23a, A3, X10, X17-min, X25, fermionic MAP, X16.P7 (target-shaped, excluded from D1).
- **T4289. D1 assessment.** — BLOCKED_WITH_EXACT_REASON: D1 not reached: S6 needs X16 (target-shaped) and the gate evaluates BLOCKED in author mode.

## 8. Highest-impact bottleneck per active path

- **P7**: a native source for one line per star (A3) and the selection axioms (A1); then X25 and the fermionic MAP; X16 remains target-shaped.
- **P8**: no interpolation on its own data (T4186).
- **P9**: octonionic unit not native (T4295).
- **P1**: MAP only (T4278).

Next: T4321 — a native source (or an author decision) for A3 / A1, then a native bosonic A0 carrier (X25) and a fermionic MAP for the W content.
