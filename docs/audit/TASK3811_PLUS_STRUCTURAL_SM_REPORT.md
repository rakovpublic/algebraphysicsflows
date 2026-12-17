# Session 75 structural SM report (T3811–T3980)

**Session 75 CURRENT (T3811–T3980) — input `55cbaaf` (2026-12-16):** **SM NOT_DERIVED; STRUCT BLOCKED on all nine paths (author baseline and all-extensions); 0/54 N-gates; no three-family claim.** Block B: X23a.P7 is an AUTHOR_DEFINITION (no pre-Session-74 label interpolation; AD-2); saturation does not imply purity (X22, X23b NO_GO_SCOPED as consequences); every-edge theorem proved under X22+X23a+X23b (0 exceptions up to [4,3]); star criterion refined (g'' iff exactly one line); no global g'' (stars glue as a conjugacy class); refinement and one-edge selection NO_GO_SCOPED. Block C: L1∩L2 = the 6Y=+2 triplet; separator (P1−P2)² = 1/4 on doublets, 0 on triplets (exact); κ BLOCKED (no native selector–φ action); PR-DT-6 and missing partner NO_GO_SCOPED; scenario A not met, B conditional. Block D: no native A0 field (X25 NONE); PR-SH-3 tie persists at 4th/6th order. Z6 on W⊕A0; taste 2+2 (index 0); rank-3 route NO_GO_SCOPED; P9 mixed through N=7. +23 operations (4202 -> 4225).

**Verification:** compile clean offline, exit 0, 20.9 s; focused Maven PASS 32/32, exit 0, 300.3 s; independent Python 16/16; verify_session75 PASS 12/12 (second run; run 1 11/12 on a verifier defect in check 9, see T3975). Full suites NOT_RUN_RESOURCE_LIMIT. CI_NOT_RUN — Co-Scientist cannot launch CI in this session.

## 1. Block B nativeness verdicts (★)

- **T3826. Determine X23a.P7 provenance and nativeness.** — PROVEN_COMPUTER_ASSISTED: Whitney interpolation exists before Session 74 only on scalar simplicial cochains (SimplicialCochain, SimplexEdgeGeometry, Session66/67/68 whitneyLocal(C, k), first commit df5d735f); whitneyLocal(C, 0) = (1 + delta_ij)/((n+1)(n+2)) on n = 1..4 simplices, trace 2/3, 1/2, 2/5, 1/3. No pre-Session-74 code interpolates P7 rank-one selector labels (that first appears with PR-P7-LIN). X23a.P7 is therefore AUTHOR_DEFINITION (adopted by AD-2), not pre-existing native.
- **T3827. Distinguish affine Whitney extension from geodesic / orbit-manifold interpolation.** — PROVEN_COMPUTER_ASSISTED: Pure cone: k-orbit tangent 21 (real), cone dim 22 (= R+ x orbit); geodesic / orbit interpolation stays in the cone; affine midpoint of the orthogonal pair (e1, f1) is not pure (qRank 8); one two-step colinear chain joins e1 to f1. Affine Whitney extension and orbit-manifold interpolation therefore differ exactly on non-colinear edges; the native operations (KD, Whitney wedge, coboundary, Hodge) act linearly, i.e. affinely.
- **T3828. Test whether CCDR saturation implies rank-one purity.** — NO_GO[NO_GO_SCOPED]: Saturation (chi geometric, Peirce-saturated vertex) does not imply purity: E22 is rank one, u_a, u_b in the E22 Peirce-0 space are rank one, the U-image of their sum is 10-dimensional (rank 2) and is a saturated fixed point; witness W has qRank(e1 + f1) = 8. Scope: the repository chi_D^sat on the bi-Cayley A0 frame, vertices and interiors.
- **T3829. Test X23b.P7 purity and cone admissibility throughout simplices.** — NO_GO[NO_GO_SCOPED]: Polarisation q((1-s)x + s y) = 2 s(1-s) q(x, y) verified on 324 pure pairs; 42 orthogonal pairs leave the cone in every interior point (midpoint qRank 8). X23b holds only on admissible (q = 0) edges; it is not implied by saturation. Scope: affine interiors of edges of the pure label set.
- **T3830. Prove or refute the every-edge theorem.** — PROVEN_COMPUTER_ASSISTED: Every-edge theorem holds under X22 + X23a + X23b: 18 pure labels, 324 pairs, 240/240 admissible pairs have qRank(x + y) <= 1 (identical or colinear), 42 orthogonal pairs excluded (q != 0). Enumeration [3,2] 2599, [3,3] 66553, [4,3] 1920367 admissible configurations, 0 exceptions; rule 1 = rule 3. Independent Lambda(R^5) check 196/196.
- **T3842. Issue separate verdicts for X22.P7, X23a.P7, X23b.P7 and X20.P7.** — PROVEN_COMPUTER_ASSISTED: X22.P7: NO_GO_SCOPED as a consequence of saturation (T3828) -> remains a premise (STRUCT CONDITIONAL_ON[X22.P7]); X23a.P7: AUTHOR_DEFINITION (T3826, AD-2) -> CONDITIONAL_ON[X23a.P7]; X23b.P7: NO_GO_SCOPED from saturation, holds on admissible edges only (T3829); X20.P7: carriers distinct, coupling open (T3838).
- **T3844. Apply the conditional P7 S1/S2 promotion test.** — CONDITIONAL CONDITIONAL_ON[X22.P7, X23a.P7, X23b.P7]: Premises are not all native, so no promotion. Under the premises, S1 is CONDITIONAL (point + line stabiliser g'' per star, every-edge theorem); S2 stays BLOCKED (global group not computed, T3906; stars glue only as a conjugacy class, T3833).
- **T3845. If any of X22/X23a/X23b is not native, state the minimal conditional repair.** — PROVEN_COMPUTER_ASSISTED: Minimal conditional repair: {X22.P7 (pure labels), X23a.P7 (author definition, AD-2), X23b.P7 (admissible edges)}; no target-shaped extension; X14.P7 is implied (T3816), not added.

## 2. S11: isotropic geometry, separator and κ (sign convention: κ is the coefficient of −(P1−P2)² in the selector–Higgs quadratic operator, PR-DT-5)

- **T3851. Decompose A0⊗C relative to the two maximal isotropic spaces.** — PROVEN_COMPUTER_ASSISTED: A0 x C sectors (6Y: dim, cap L1, cap L2, cap L1 cap L2, cap L_f1): +3: 2,0,2,0,1; -3: 2,2,0,0,1; -2: 3,0,0,0,3; +2: 3,3,3,3,0. L1 cap L2 = the 6Y = +2 triplet ('T~' in repository convention, 'T' in the audit), L1 = (+2) + (-3), L2 = (+2) + (+3); the -2 triplet lies in neither; both maximal isotropic (dim 5).
- **T3852. Prove the separator algebra.** — PROVEN_COMPUTER_ASSISTED: Separator S = (P1 - P2)^2: 1/4 on both doublets, 0 on both triplets; (P1 + P2)^2 = 1/4, 1/4, 0, 1; [P1, P2] = 0; S commutes with g'' but not with k; rank 4, kernel 6.
- **T3853. Compute the pre-registered PR-DT-5 portal from the actual action.** — BLOCKED_WITH_EXACT_REASON: BLOCKED: kappa is the coefficient of -(P1 - P2)^2 in the native selector-Higgs quadratic operator, but no native selector-phi action exists (D_F = 0; phi in A0 is not a native field, X25 NONE). Computed: {1, P1, P2, P1P2} has rank 4 on the sectors, S in its span; a portal would split doublets by -kappa/4. PR-DT-5 neither confirmed nor falsified.
- **T3855. Prove the doublet–triplet ordering theorem or give its exact obstruction.** — CONDITIONAL CONDITIONAL_ON[kappa > 0, native selector-phi action, no other doublet-splitting operator]: Conditional theorem: if kappa > 0 and S has the computed spectrum, the portal gives m_D^2 - m_T^2 = -kappa/4 < 0 (doublet below triplet).
- **T3856. Distinguish a selection-scale gap from a naturally light doublet.** — CONDITIONAL CONDITIONAL_ON[universal mu^2 term, kappa > 0]: A light doublet with heavy triplet needs mu^2 - kappa/4 ~ 0 with mu^2 ~ kappa: a cancellation of codimension 1 in the two-coefficient space (scenario B only; tuned, not protection).
- **T3857. Execute the pre-registered PR-DT-6 pseudo-Goldstone test.** — NO_GO[NO_GO_SCOPED]: PR-DT-6 fails: line-configuration tangent dim 19 = complexified k-orbit tangent, moduli 0; dq has rank 0 on it; q(e1, .) maps the tangent onto a rank-3 space entirely inside the +2 triplet, not onto H + H~. Scope: the [3,3] line orbit with the native q.
- **T3858. If PR-DT-6 fails, state the exact obstruction.** — NO_GO[NO_GO_SCOPED]: Obstruction: (N2) the tangent image is (0, 0, 0, 3) in the sector basis, not H + H~; (N3) no moduli; (N4) no native tangent -> A0 action map. Light-doublet protection by pseudo-Goldstone mechanism is NO_GO_SCOPED on P7.
- **T3859. Test a statistics-consistent missing-partner mechanism.** — NO_GO[NO_GO_SCOPED]: Missing partner with bosonic couplings only: per-vertex (e1: H 0, H~ 2; e2: H 2, H~ 0) and jointly only T~ (3) is unpaired; doublets are paired. The mechanism has the wrong sign. Scope: q-couplings A0 x selector at the [3,3] line configuration.

Scenario A (binding, AD-3): **not met**. Scenario B (intermediate): **CONDITIONAL_ON[κ > 0, native selector–φ action]**.

## 3. S9

- **T3881. Determine the native status of the A0-valued bosonic Higgs carrier φ.** — BLOCKED_WITH_EXACT_REASON: No native A0-valued bosonic field: D_F = 0 and A0 is a representation space; the selector-pair data (T3836) give labels, not a field with configuration space and action. S9 is CONDITIONAL_ON[X25] at best.
- **T3882. Evaluate the pre-registered PR-SH-3 coupling/trace principle.** — NO_GO[UNDERDETERMINED]: PR-SH-3 evaluated on the sector traces: Tr D^2/|h|^2 = 8/9, Tr D^4 = 4/81, Tr D^6 = 2/729 on all four sectors: the doublet/triplet tie persists at 4th and 6th order; 0 derived background couplings; non-uniqueness shown after applying the trace functional.
- **T3887. Determine the vacuum manifold and stabiliser.** — CONDITIONAL CONDITIONAL_ON[X25, vacuum in a doublet sector]: For a vacuum in each sector: stabiliser in g'' 9 (doublets, orbit 3) and 7 (triplets, orbit 5) of 12.
- **T3892. Resolve the two-doublet issue.** — NO_GO[UNDERDETERMINED]: B pairs H with H~ (B(H, H) = 0, dual); native data do not pick H vs H~; with J0 the two are conjugate, so one complex doublet up to the choice; choice not fixed.

## 4. Native versus conditional STRUCT per active path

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
| S11 | NO_GO[NO_GO_SCOPED|UNDERDETERMINED] | NO_GO[NO_GO_SCOPED] | - | `P7.L2.tripotent_native71`, `P7.L4.portal_kappa75`, `SHARED.exotics71`, `SHARED.families_e7_72`, `SHARED.proton_protection71` |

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

## 5. Global form, families, links, P8/P9/P1

- **T3905. Prove the Z6 global form and faithful image.** — PROVEN_COMPUTER_ASSISTED: The Session 70 SM kernel is cyclic of order 6; Phi has rank 10 in the A0 slot and the action is so(10)-equivariant, so the kernel on W + A0 is Z6 (faithful image (SU3 x SU2 x U1)/Z6 at the Lie-group level of the computed torus).
- **T3906. Compute the full group-level point-plus-line stabiliser.** — BLOCKED_WITH_EXACT_REASON: Lie algebra of the point + line stabiliser: 12 in so(10) (= g''), 13 in k; group components, topology and centre not computed (requires a group-level stabiliser routine not present).
- **T3921. Re-derive the Kähler–Dirac taste representation on P7.** — PROVEN_COMPUTER_ASSISTED: Lambda(R^4) (16) = spinor (4) x taste (4): left-Clifford commutant dim 16, taste 4 (x W).
- **T3922. Derive taste reduction under the CDT foliation.** — PROVEN_COMPUTER_ASSISTED: Under the residual spatial so(3) of the foliation the right (taste) action has Casimir 3/4 everywhere: taste = 2 + 2 (two spin-1/2 doublets), not 3 + 1.
- **T3924. Test the Albert rank-3 family route.** — NO_GO[NO_GO_SCOPED]: Peirce-1/2 spaces of E11 and E33 are 16-dimensional but not g''-invariant and their 6Y spectra differ from W (only E22's is invariant): no three g''-isomorphic W copies. Scope: the bi-Cayley rank-3 frame.
- **T3933. Compute anomalies for every surviving candidate family content.** — PROVEN_COMPUTER_ASSISTED: One W copy: Tr Y = Tr Y^3 = mixed su(2)/su(3) = su(3)^3 = 0; 4 doublets (even, Witten anomaly free). Global anomalies beyond these not computed.
- **T3944. Recompute the link–selector–Higgs breaking count conditionally.** — PROVEN_COMPUTER_ASSISTED: so(10): 45 -> 24 -> 12 -> 9 (differences 21/12/3); k: 46 -> 25 -> 13 -> 10 (21/12/3). The quoted 46 -> 25 -> 12 -> 9 with 21/13/3 mixes the k and so(10) conventions.
- **T3946. Test the Regge holonomy lift correctly.** — PROVEN_COMPUTER_ASSISTED: Boost u = 2 in the Session 74 SO(1,1): cosh 5/4, sinh 3/4, det 1, identity component; a Spin(1,1) lift exists over Q(sqrt 2), not over Q.
- **T3953. Test a P9 CFS line condition beyond the N≤6 census.** — NO_GO[UNDERDETERMINED]: N = 6 reproduces Session 74 (924 configurations, 2 minimisers, min 160/11, census 4/10/16/0); N = 7: 1716, 2 minimisers, min 21, census 4/20/18/0, verdict mixed: the CFS action imposes no line condition through N = 7.
- **T3956. Keep P1 minimal.** — PROVEN_AND_IMPLEMENTED: P1 role: dynamics substrate via MAP.CDT_dynamics->P7 only. The 13 invented Session 74 P1 OPEN records (T3775, T3777-T3788) are identifiable against the recovered prompt candidate and are closed as BLOCKED_WITH_EXACT_REASON: out of scope / not prompt-authorised (Session 74 records are not rewritten; closures in TASK3811_PLUS_S74_P1_CLOSURES.json). No new P1 task.

## 6. Highest-impact bottleneck per active path

- **P7**: native purity / admissibility (X22, X23b) and a native selector–φ action (S11 κ, S9); S2 group-level stabiliser.
- **P8**: no native interpolation (no X23a counterpart); no line configuration of its own.
- **P9**: CFS action imposes no line condition through N = 7.
- **P1**: dynamics substrate only (no STRUCT work).

Next: T3981 — a native purity / admissibility principle for P7 (replacing X22/X23b), the group-level point + line stabiliser (S2), a native selector–φ action (κ sign, S9), and the untested E8 / trinification family routes.
