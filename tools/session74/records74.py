"""Session 74 (T3641-T3810) task records: exactly one record per task, closed status enum, NO_GO sub-labels, path / STRUCT / statistics tags,
pre-registration hash + ancestor commit (5f3898e) for every selection-type result. Row codes ("rows 3684") are the certificate row ids of the
registered *-74 operations. Not-attempted tasks are OPEN or BLOCKED_WITH_EXACT_REASON with the reason, never dropped.
Titles are short paraphrases written by the implementer (the verbatim prompt copy is not stored in the repository for Session 74; disclosed in the handoff).
"""
import json, re
from pathlib import Path

STATUSES = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO",
            "BLOCKED_WITH_EXACT_REASON", "OPEN"]
NO_GO_SUBLABELS = ["UNDERDETERMINED", "NO_GO_SCOPED"]
PATHS = ["INFRA", "SHARED", "P1", "P7", "P8", "P9", "ALL"]
STATS = ["FERMIONIC_W", "BOSONIC_A0", "BOSONIC_SELECTOR", "GEOMETRIC", "NOT_APPLICABLE"]
ROOT = Path(__file__).resolve().parents[2]
PREREG_COMMIT = "5f3898e7"
C = "CCDRFinitePath.%s-74"
PC, PI, PP, CO, FA, NG, BL, OP = "PROVEN_COMPUTER_ASSISTED", "PROVEN_AND_IMPLEMENTED", "PARTIALLY_PROVEN", "CONDITIONAL", "FALSIFIED", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"
NS, UD = "NO_GO_SCOPED", "UNDERDETERMINED"
NA = "Not attempted in Session 74 (budget ranked below the gated Block B tasks, the pre-registered line-in-cone selections, the statistics-consistent spectral triple, PR-DT-3 and PR-P1-BR2); "
S = lambda *x: ["S%d" % i for i in x]
T = lambda op: "op %s; typed flow DAOModuleFlow; Session74CriticalDerivationTest" % (C % op)
F, A0, SEL, GEO, NA_ = "FERMIONIC_W", "BOSONIC_A0", "BOSONIC_SELECTOR", "GEOMETRIC", "NOT_APPLICABLE"
REP = "SESSION74_REPORT_T3641_PLUS.md"

# (task, status, sub_label, path, STRUCT, statistics, title, result, evidence, prereg ids)
R = [
    # ------------------------------------------------------------------ Block A
    (3641, PI, None, "INFRA", [], NA_, "Input HEAD and collision check", "HEAD f2a210e 'upd' (parent c563872) on ccdr-derivation-audit; f2a210e / c563872 / 7706b2e carry placeholder author metadata (disclosed, not rewritten); T3641-T3810 unused; diff against the local Session 73 delivery: pax_global_header added, .gitattributes deleted, executable bits lost.", "git log; TASK3641_PLUS_BASELINE.json", []),
    (3642, PI, None, "INFRA", [], NA_, "pax_global_header and .gitattributes", "pax_global_header untracked and removed (13th recurrence), .gitattributes restored (100644); in commit 5878683.", "commit 5878683; verify_session74 check 0", []),
    (3643, PI, None, "INFRA", [], NA_, "Executable modes and hook", "100755 restored on tools/hooks/pre-commit, tools/session73/*.py (7 files) and run_p1_stack.sh; hook installed in .git/hooks.", "commit 5878683; verify_session74 modes check", []),
    (3644, PI, None, "INFRA", [], NA_, "Baseline reproduction", "Clean compile exit 0 (20.2 s); verify_session73 9/11 (FAIL 0 pax/hook, FAIL 3 prereg ancestry after the input squash); focused S73 + S72 + S71 + catalogue 20/20 exit 0 (102.2 s).", "docs/audit/evidence/session74/baseline_*; TASK3641_PLUS_BASELINE.json", []),
    (3645, PI, None, "INFRA", [], NA_, "Ancestry after squash", "The Session 73 prereg commit 642d0f2f is not an ancestor of the input HEAD (history squashed upstream): recorded ANCESTRY_UNVERIFIABLE_AFTER_SQUASH for Session 73; Session 74 delivers a bundle so that 5f3898e stays an ancestor.", "verify_session74 ancestry check", []),
    (3646, PI, None, "INFRA", [], NA_, "Statistics audit of Session 73 results", "S73 records T3546, T3547, T3549, T3557, T3568, T3569 (W-valued Higgs or W-statistics mixing) re-scoped struct_eligible = false; their graph nodes are kept but are not fed into STRUCT74 (0 leaks, checked in Java and by the verifier).", "Session74TypedGraph.STATS_EXCLUDED; TASK3641_PLUS_STATISTICS_AUDIT.md", []),
    (3647, PI, None, "INFRA", [], NA_, "Re-scope T3524", "T3524 re-scoped to N = 2 (the continuum statement was not computed).", "TASK3641_PLUS_STATISTICS_AUDIT.md", []),
    (3648, PI, None, "INFRA", [], NA_, "Re-scope T3522", "T3522 re-scoped to sigma8 = +1 BD functionals.", "TASK3641_PLUS_STATISTICS_AUDIT.md", []),
    (3649, PI, None, "INFRA", S(1, 2), NA_, "Register v9", "X22.Pk (rank-one labels), X23a.Pk (affine Whitney interpolation), X23b.Pk (cone admissibility) for P7/P8/P9 and X24.P1 (scalar extension Q(i, sqrt 3)); adoption NONE for all; earlier states unchanged.", "TASK3641_PLUS_EXTENSION_REGISTER.json", []),
    (3650, PI, None, "INFRA", [], NA_, "Decision Packet v7", "Items X22, X23a, X23b, X24 added; X17, X18, X20, X21 carried; statistics re-scoping listed.", "TASK3641_PLUS_AUTHOR_DECISION_PACKET.md", []),
    (3651, PI, None, "INFRA", [], NA_, "Two-commit pre-registration", "Commit 1 5f3898e 'prereg: ...' (6 principle files + ledger only, base 5878683); result commit on top; hashes and ancestry checked by the verifier.", "docs/audit/TASK3641_PLUS_PREREGISTRATION_LEDGER.json", []),
    (3652, PI, None, "INFRA", [], NA_, "Verifier", "tools/session74/verify_session74.py: bundle-aware ancestry, pax in HEAD / index / worktree / bundle, modes, prereg hashes, forbidden-literal isolation, record enum, STRUCT re-propagation; a missing input is FAIL.", "tools/session74/verify_session74.py", []),
    (3653, PI, None, "INFRA", [], NA_, "Evidence bundle", "TASK3641_PLUS_EVIDENCE_BUNDLE.json inlines compile / focused / P1-stack / verify logs and the P1 manifest with SHA-256.", "TASK3641_PLUS_EVIDENCE_BUNDLE.json", []),
    (3654, PI, None, "INFRA", [], NA_, "Comparator isolation", "No Session 74 main source contains a forbidden SM literal; the comparator is read only through Session71StructGate.comparator() (verifier grep).", "verify_session74 isolation check", []),
    (3655, PI, None, "INFRA", [], NA_, "Block A summary", "Block A complete.", REP, []),
    # ------------------------------------------------------------------ Block B (gated, commit 5878683 before any C-G code)
    (3656, PI, None, "P7", S(6, 7), F, "W-valued Kaehler-Dirac operator", "K_W = (d + d^T) (x) 1_W on strip [3,2] (cells 6, 14, 8; carrier 448), [3,3] (672), S^3 x I (10, 35, 60, 55, 20; 2880), S^1 x I [3,2] (384); d o d = 0.", T("kd-w-valued") + "; rows 3656", []),
    (3657, PI, None, "P7", S(7), F, "Exact identities of K_W", "K symmetric, trace form hermitian, odd (0 in-degree entries), 46 k generators with 0 commutator defects: self-adjoint, odd, k-equivariant.", T("kd-w-valued") + "; row 3657", []),
    (3658, PP, None, "P7", S(6), F, "Kernel and index on native slabs", "Betti (1,1,0) on strips, (1,0,0,1,0) on S^3 x I: ker K_W = 2 copies of W (32), index 16 chi = 0 (vector-like). T^3 x I not computed: no native triangulation in the repository.", T("kd-w-valued") + "; rows 3658", []),
    (3659, PC, None, "P7", S(7), SEL, "Generic bosonic background", "K_s self-adjoint for all 5 classes; kernels 5, 2, 0, 0, 0; TrK^2 149/2, 74, 147/2, 667/8, 667/8; background-free 64; K_s not Gamma-even. Triangle class 1: rank 110, kernel 2.", T("kd-background") + "; row 3659", []),
    (3660, PI, None, "P7", S(10), GEO, "Regge SO(1,1) holonomy", "Exact developed-star holonomy (alpha = 3/4): (2,2) flat; (1,2), (2,1) cosh 5/3; (3,3), (1,1) cosh 41/9: rapidity proportional to the coordination defect 6 - #triangles. Scope: tangent bundle SO(1,1).", T("regge-holonomy") + "; rows 3660", []),
    (3661, PC, None, "P7", S(10), GEO, "Flatness on regular strips", "Regular strips [3,2], [3,3]: every interior vertex flat; irregular (2,3,2) strip: 1 of 3 middle vertices non-flat.", T("regge-holonomy"), []),
    (3662, NG, NS, "P7", S(10), SEL, "Independence of the edge transformation", "R_e is a function of the vertex data (independence rank 0, 0 undefined edges, 0 covariance defects); Bargmann phases non-real on 12/12 [3,3] triangles. No independent link variable. Scope: local one-dimension reduction along active edges.", T("reduction-residual") + "; row 3662", []),
    (3663, PC, None, "P7", S(10), SEL, "Residual structure algebra", "stab_k(e1) 25, exact pair 12, projective pair 14, residual (exact e1 + projective [e2]) 13.", T("reduction-residual") + "; row 3663", []),
    (3664, PP, None, "P7", S(10), SEL, "Peirce-subspace polar transport", "0 singular edges, inverse law, representative independence, covariance hold; refinement fails; loop det-phase non-real.", T("edge-frame-transport") + "; row 3664", []),
    (3665, NG, NS, "P7", S(10), SEL, "Holonomy versus g''", "Holonomy fibre dim 1 / 2 gives u(fibre) dim 1 / 4 < 12; K-transporter ambiguity 26 (line) / 16 (2-plane): no canonical g'' connection (X17). Scope: projector-kernel transports of Peirce subspaces.", T("edge-frame-transport") + "; row 3665", []),
    (3666, PI, None, "P9", S(10), F, "CFS spin spaces carrying W", "N = 2, 3, 5 models: spin dims 11/11/16, local gauge invariance exact (0 changes, 0 non-unitary); N = 3 sum L = 411/11.", T("cfs-spin-w") + "; row 3666", []),
    (3667, NG, NS, "P9", S(10), F, "CFS kernel holonomy", "Holonomy commutes with the common stabiliser (13 at N = 3, 11 at N = 5; 0 defects): holonomy in the commutant, no MAP to g''. Scope: finite CFS models with frame data.", T("cfs-spin-w") + "; row 3667", []),
    (3668, PC, None, "P8", S(10), SEL, "P8 diamond transport", "Diamond poset: same transport properties as the CDT triangle (inverse law, covariance), holonomy commutes with the common stabiliser (17 / 5).", T("edge-frame-transport") + " (mode 1)", []),
    (3669, NG, NS, "ALL", S(10), NA_, "S10 synthesis", "No native independent internal connection on P7, P8, P9 from Block B; S10 stays CONDITIONAL_ON[X17] / NO_GO_SCOPED.", REP, []),
    (3670, PC, None, "SHARED", S(9), SEL, "Link Goldstone counts", "46 - 25 = 21, 25 - 12 = 13, 12 - 9 = 3 (stabiliser chain of the selector data).", T("reduction-residual") + "; " + T("point-line-stabiliser"), []),
    (3671, PI, None, "INFRA", [], NA_, "Block B gating proof", "Commit 5878683 (Block B ops only) precedes commit 5f3898e (prereg) and the result commit; no Block C-G source exists in 5878683 (verifier).", "git log; verify_session74", []),
    (3672, PI, None, "INFRA", [], NA_, "Statistics labels of Block B carriers", "W fermionic, selector backgrounds bosonic, A0 bosonic: recorded per operation (row 3659 statistics code).", T("kd-background"), []),
    (3673, PC, None, "P7", S(6, 10), GEO, "Python cross-check of Block B", "chi = 0 for strip and slab cell counts, Regge H in SO(1,1) with additive rapidity (cosh 41/9).", "tools/session74/check_spectral74.py", []),
    (3674, PI, None, "P7", S(6), F, "Taste count feed to Block F", "Two W copies on each slab used by families-74 route 1.", T("families"), []),
    (3675, PC, None, "P7", S(10), GEO, "Irregular strip holonomy", "Bresenham merge counts (2,2), (2,2), (1,1): one non-flat interior vertex.", T("regge-holonomy"), []),
    (3676, PC, None, "P7", S(10), SEL, "Bargmann phases", "[3,3]: 12 non-real; [3,2]: 4 flat, 4 non-real.", T("reduction-residual"), []),
    (3677, PI, None, "ALL", S(10), NA_, "X17 item update", "K-transporter ambiguity numbers added to X17; minimal form unchanged.", "TASK3641_PLUS_AUTHOR_DECISION_PACKET.md", []),
    (3678, PI, None, "ALL", S(10), NA_, "Typed graph Block B nodes", "SHARED.kd_w74, SHARED.kd_background74, P7.L2.regge_holonomy74, P7.L2.reduction_residual74, P7.L2.edge_frame74, P9.L2.cfs_spin74.", T("typed-graph"), []),
    (3679, PI, None, "ALL", S(10), NA_, "STRUCT S10 per path", "Unchanged: BLOCKED (author state).", T("struct-gate"), []),
    (3680, PI, None, "INFRA", [], NA_, "Block B summary", "Block B complete before any Block C-G code.", REP, []),
    # ------------------------------------------------------------------ Block C (line in cone)
    (3681, PC, None, "SHARED", S(1, 2), SEL, "Native rank-one cone = pure spinors", "rank q(e1, .) = 5; cone dim 11 = complex orbit tangent; 224/224 test vectors: Jordan rank one <=> q = 0; stab_k(e1) irreducible on V1.", T("pure-spinor-cone") + "; row 3681", []),
    (3682, PC, None, "SHARED", S(1, 2), SEL, "Line criterion", "q(e1 + t y) = 0 for all t <=> y0 = 0 and q(y1) = 0 (224/224); f1 pure in V0, e1 + f1 not pure (qRank 8).", T("pure-spinor-cone") + "; row 3682; check_spinor74.py (300/300)", []),
    (3683, PC, None, "SHARED", S(1, 2), SEL, "Decomposable directions Gr(2,5)", "Orbit dim 13, real cone 14, orbit + scale = cone (transitive on rays).", T("point-line-stabiliser") + "; row 3683; check_spinor74.py (real cone 14)", []),
    (3684, PC, None, "SHARED", S(1, 2), SEL, "Point + line stabiliser table", "Conventions 0-9: [e1] 26; exact e1 25; exact e1 + [e2] 13; exact both 12; projective both 14; so(10) exact both 11; so(10) exact e1 + [e2] 12 = g''.", T("point-line-stabiliser") + "; rows 3684", []),
    (3685, PP, None, "SHARED", S(1), SEL, "Maximal linear subspaces of the cone", "Java: P^4 family (U dim 4, k-stabiliser 26, all pure); P^3 family not found in a 29,917-triple rational sample. Python Fock model: both families exist and are maximal.", T("cone-planes") + "; check_spinor74.py", []),
    (3686, PC, None, "SHARED", S(1, 2), SEL, "g'' as point + line stabiliser", "g'' = s(u(3) + u(2)) is exactly the so(10)-stabiliser of an exact point and a projective decomposable line (12); k-version 13 = g'' + u(1). Python: su(5) value 12, exact both 11, u(5) projective both 13.", T("point-line-stabiliser") + "; check_spinor74.py", []),
    (3687, PC, None, "P7", S(1, 2), SEL, "PR-P7-LIN label alphabet", "Rank-one members of the registered alphabet: 7 of 9 (e1+f1 and e2+v excluded by the native Jordan rank).", T("line-in-cone-p7"), ["PR-P7-LIN"]),
    (3688, PC, None, "P7", S(1, 2), SEL, "PR-P7-LIN link admissibility", "[3,2]: rule 0 (X22 only) 49 pairs; rule 1 (affine Whitney + X23b) 27 = 7 identical + 20 colinear, 0 orthogonal, 0 other; rule 2 (geodesic + X23b) admits all 49.", T("line-in-cone-p7") + "; rows 3688", ["PR-P7-LIN"]),
    (3689, PC, None, "P7", S(1, 2), SEL, "PR-P7-LIN triangles", "343 triples, 85 admissible, 18 three-distinct colinear, 0 with an orthogonal pair, 6 spanning a cone plane.", T("line-in-cone-p7"), ["PR-P7-LIN"]),
    (3690, PP, None, "SHARED", S(1), SEL, "Cone planes through e1", "Greedy maximal isotropic U dim 4, linearly maximal (L = 5), k-stabiliser 26, meets g'' in 10.", T("cone-planes"), []),
    (3691, PC, None, "P7", S(1), SEL, "Cone-plane triangles", "6 admissible triangles span a cone plane.", T("line-in-cone-p7"), []),
    (3692, PC, None, "SHARED", S(1), SEL, "P^3 family (Python)", "1 + Lambda^2 C^3 is a maximal linear subspace of pure spinors (isotropic, maximal, all pure) in the Fock model; the Java rational sample missed it (sampling scope).", "tools/session74/check_spinor74.py", []),
    (3693, CO, None, "P7", S(1, 2), SEL, "PR-P7-LIN verdict", "CONDITIONAL_ON[X22.P7, X23a.P7, X23b.P7]: with rank-one labels, affine Whitney interpolation and cone admissibility every non-constant admissible configuration has colinear-decomposable edges ([3,2] 2599 / 2592 non-constant, all with a colinear edge; [3,3] 66553; [4,3] 1920367); geodesic interpolation admits all relations, so the selection is not native.", T("line-in-cone-p7") + "; row 3693", ["PR-P7-LIN"]),
    (3694, PC, None, "SHARED", S(1, 2), SEL, "Tangent directions", "T_{e1} cone = 11; 4 of 10 V1 basis directions decomposable; a non-decomposable tangent direction leaves the cone at second order (qRank 8).", T("pure-spinor-cone") + "; row 3694", []),
    (3695, PI, None, "P9", S(1, 2), SEL, "PR-P9-LIN set-up", "Complete enumeration of multisets of N frames from the rank-one alphabet under the CFS kernel action.", T("line-in-cone-p9"), ["PR-P9-LIN"]),
    (3696, NG, UD, "P9", S(1, 2), SEL, "PR-P9-LIN verdict", "Minimisers: N = 2 orthogonal; N = 3, 4, 5, 6 mixed (census N = 3: 0 identical, 3 colinear, 6 orthogonal): the kernel does not impose the line condition. Scope: N <= 6.", T("line-in-cone-p9") + "; row 3696", ["PR-P9-LIN"]),
    (3697, NG, NS, "P8", S(1, 2), SEL, "PR-P8-LIN native interpolation", "No native causal-set interpolation of labels along links (0 native constructions); X23a/X23b have no P8 counterpart. Scope: posets 1-6 of the P8 catalogue.", T("line-in-cone-p8"), ["PR-P8-LIN"]),
    (3698, PC, None, "P8", S(1, 2), SEL, "PR-P8-LIN substitute counts", "Substitute (non-native) Whitney rule: admissible / non-constant / with colinear / orthogonal per poset (e.g. code 1: 439 / 432 / 432 / 0); recorded only, carries no selection weight.", T("line-in-cone-p8") + "; rows 3698", ["PR-P8-LIN"]),
    (3699, PP, None, "SHARED", S(1, 2), SEL, "PR-SEQ status", "Tangency to the cone does not select decomposable directions by itself (non-decomposable tangents exist); PR-SEQ remains posited.", T("pure-spinor-cone"), []),
    (3700, PC, None, "SHARED", S(1, 2), SEL, "Overlap functionals", "tau_A (w = +1): min 0 with 96 minimisers (census col 138 / orth 90 / other 60); tau_B (w = +1): min 1, 2 mixed minimisers; tau_B (w = -1): min -31/7, identical / colinear tie.", T("overlap-frustration") + "; row 3700", []),
    (3701, PC, None, "SHARED", S(1, 2), SEL, "Frustration lemma", "dim V0(e1) cap V0(f1) = 0; no label orthogonal to both; no mutually orthogonal triple: zero overlap infeasible on a triangle.", T("overlap-frustration") + "; row 3701", []),
    (3702, PC, None, "SHARED", S(1, 2), SEL, "tau_A lemma hypothesis", "tau_A vanishes on 12 colinear, 10 orthogonal and 10 other pairs: the hypothesis 'tau = 0 only on orthogonal pairs' fails for tau_A.", T("overlap-frustration"), []),
    (3703, PC, None, "SHARED", S(1, 2), SEL, "tau_B negative weight", "w = -1: 8 minimisers with identical / colinear edges only (tie).", T("overlap-frustration"), []),
    (3704, PC, None, "P7", S(1, 2), SEL, "Strip enumeration [4,3]", "Rule 1: 1920367 configurations (640415 Z_L orbits); rule 0 [3,2]: 117649.", T("line-in-cone-p7"), []),
    (3705, NG, NS, "SHARED", S(1, 2), SEL, "Overlap verdict", "No overlap functional of the tested class selects the colinear relation natively. Scope: tau_A, tau_B with w = +-1 on one triangle.", T("overlap-frustration"), []),
    (3706, PI, None, "ALL", S(1, 2), NA_, "Register evaluation per path", "P7: X22, X23a, X23b each needed; P8: no native interpolation (X23a.P8 not even formulable natively); P9: kernel selection mixed.", "TASK3641_PLUS_EXTENSION_REGISTER.json", []),
    (3707, PI, None, "ALL", S(1, 2), NA_, "Path differentiation", "STRUCT74 S1/S2 differ: P7 CONDITIONAL in the all-extension state; P8 NO_GO_SCOPED; P9 UNDERDETERMINED.", T("typed-graph") + " (query 2)", []),
    (3708, PC, None, "SHARED", S(1, 2), SEL, "Python cross-check of Block C", "check_spinor74.py: cone dim 11, rank 5, line criterion 300/300, Gr(2,5) real cone 14, stabilisers 12 / 11 / 13, P^4 and P^3 families.", "tools/session74/check_spinor74.py", []),
    (3709, PI, None, "ALL", S(1, 2), NA_, "Typed graph Block C nodes", "SHARED.pure_spinor_cone74, point_line74, cone_planes74, overlap74; Pk.L4.line_rule74 / line_selection74.", T("typed-graph"), []),
    (3710, PI, None, "INFRA", [], NA_, "Block C summary", "Line-in-cone: cone and g'' characterisation proven; P7 selection conditional on X22/X23a/X23b; P8 no native interpolation; P9 mixed.", REP, []),
    # ------------------------------------------------------------------ Block D
    (3711, PI, None, "SHARED", S(7, 9), F, "Statistics-consistent H_F", "H_F = W + W-bar (32, fermionic); A0 not in H_F (bosonic).", T("spectral-triple-sc") + "; row 3711", []),
    (3712, PC, None, "SHARED", S(7), F, "Algebra and order zero", "Peirce-projector algebra dim 3, order-zero violations 0 / 0; g'' envelope: particle-only 0, a + conj(a) 72 violations.", T("spectral-triple-sc") + "; row 3712", []),
    (3713, PC, None, "SHARED", S(7), F, "Real structure", "J^2 = +1, J gamma = - gamma J, J D = D J: KO 6.", T("spectral-triple-sc") + "; row 3713", []),
    (3714, PC, None, "SHARED", S(9), F, "Native D_F", "0 zero-weight W x W pairs, 16 W x W-bar; k-equivariant odd blocks 0: the unfluctuated native D_F = 0.", T("spectral-triple-sc") + "; row 3714; check_spectral74.py", []),
    (3715, PC, None, "SHARED", S(9), F, "No cubic invariant", "0 zero-weight triples in W^3, W^2 W-bar, W W-bar^2: no linear selector term in D_F.", T("spectral-triple-sc") + "; row 3715; check_spectral74.py", []),
    (3716, NG, NS, "SHARED", S(9), A0, "Higgs from inner fluctuations", "Inner fluctuation space of the native D_F is 0: the Higgs is not generated by fluctuations; it enters only as a bosonic parameter field. Scope: k-equivariant finite triple on W + W-bar.", T("spectral-triple-sc") + "; row 3716", []),
    (3717, CO, None, "SHARED", S(9), A0, "PR-SH-2 set-up", "CONDITIONAL: phi in A0 as a bosonic parameter field (not fluctuation-generated), D(phi) from the native Yukawa tensor.", T("spectral-action-sc"), ["PR-SH-2"]),
    (3718, PC, None, "SHARED", S(9), A0, "PR-SH-2 coefficients", "c2 = 8/9 on all 8 directions; q4 = 4/81 (isotropic), 2/81 (non-isotropic H + H~, T + T~); q6 = 2/729 / 1/1458.", T("spectral-action-sc") + "; rows 3718", ["PR-SH-2"]),
    (3719, NG, UD, "SHARED", S(7, 9), A0, "PR-SH-2 verdict", "mu^2 < 0 for every f2 > 0; the quartic prefers non-isotropic (real) directions, but the real doublet and the real triplet tie exactly at 4th and 6th order: orientation UNDERDETERMINED. Scope: SO(10)-invariant spectral action with bosonic phi.", T("spectral-action-sc") + "; row 3719", ["PR-SH-2"]),
    (3720, PC, None, "SHARED", S(9), A0, "Vacuum manifold", "Doublet orbit dim 17, stabiliser 29, 17 broken generators (k-invariant potential: all orbit directions flat).", T("spectral-action-sc") + "; row 3720", []),
    (3721, PI, None, "INFRA", [], NA_, "Supersession of Session 73 Block D", "S73 PR-SH-1 results used a W-valued Higgs; they are kept as history and excluded from STRUCT74.", "TASK3641_PLUS_STATISTICS_AUDIT.md", []),
    (3722, CO, None, "SHARED", S(9), A0, "Yukawa operator in the triple", "Yukawa couplings appear only through the bosonic phi (native D_F = 0): CONDITIONAL on phi as a parameter.", T("spectral-triple-sc"), []),
    (3723, PI, None, "ALL", S(9), NA_, "Orientation per path", "Pk.L4.orientation74 consumes SHARED.sh2_orientation74 (UNDERDETERMINED) or X18.", T("typed-graph"), []),
    (3724, PC, None, "SHARED", S(9), A0, "Sixth-order tie", "q6 equal on the real doublet and the real triplet (1/1458).", T("spectral-action-sc"), []),
    (3725, PC, None, "SHARED", S(9), A0, "Real-direction preference", "q4(non-isotropic) = 2/81 < 4/81 = q4(isotropic).", T("spectral-action-sc"), []),
    (3726, OP, None, "SHARED", S(9), A0, "Kinetic-term positivity in the new triple", NA + "positivity of the phi kinetic coefficient in the statistics-consistent triple not computed.", "-", []),
    (3727, OP, None, "SHARED", S(9), A0, "Heat-kernel domain", NA + "domain of validity of the expansion not analysed for the new triple.", "-", []),
    (3728, PC, None, "SHARED", S(9), F, "Python cross-check of D_F", "Half-spin weights: 0 W W, 16 W W-bar, 0 W^3, 0 W^2 W-bar zero-weight combinations.", "tools/session74/check_spectral74.py", []),
    (3729, PI, None, "ALL", S(9), NA_, "Typed graph Block D nodes", "SHARED.spectral_triple74, fluct_higgs74, sh2_action74, sh2_orientation74.", T("typed-graph"), []),
    (3730, PI, None, "INFRA", [], NA_, "Block D summary", "Native D_F = 0; Higgs not from fluctuations; orientation tie persists.", REP, []),
    # ------------------------------------------------------------------ Block E
    (3731, PC, None, "SHARED", S(11), A0, "Scalar-only operator class", "Casimirs of k, stab_k(e1), g''; P1 = rho(D(e1, e1)), P2 = rho(D(e2, e2)) (computed as -i rho(i D)); portal -(P1 + P2)^2.", T("dt-joint-peirce"), []),
    (3732, PC, None, "SHARED", S(11), A0, "Operator spectra", "Casimir k 41/18 (scalar); stab(e1) Casimir 34/27 on H, T and 65/54 on H~, T~; g'' Casimir 9/20 doublets, 7/10 triplets; P1 (0, 1/2, 0, 1/2), P2 (1/2, 0, 0, 1/2) on (H, H~, T, T~).", T("dt-joint-peirce") + "; rows 3732", []),
    (3733, PC, None, "SHARED", S(11), A0, "PR-DT-3 joint eigenvalues", "Joint (P1, P2): H (0, 1/2), H~ (1/2, 0), T (0, 0), T~ (1/2, 1/2): each g''-isotypic component is one joint eigenspace.", T("dt-joint-peirce") + "; rows 3733", ["PR-DT-3"]),
    (3734, NG, UD, "SHARED", S(11), A0, "PR-DT-3 classification", "Not HIGGS_CARRIER_SELECTION: H + H~ is not one joint component (4 distinct joint pairs); the decomposition separates triplets exactly as it separates doublets, so it does not single out a Higgs carrier.", T("dt-joint-peirce") + "; row 3734", ["PR-DT-3"]),
    (3735, NG, NS, "SHARED", S(11), A0, "PR-DT-3 exclusion and splitting", "SCALAR_SECTOR_EXCLUSION no (triplets present in the bosonic spectrum); MASS_SPLITTING no (no native operator with derived coefficients gives heavy triplets and light doublets). Scope: registered operator class.", T("dt-joint-peirce") + "; rows 3734, 3737", ["PR-DT-3"]),
    (3736, PC, None, "SHARED", S(11), A0, "Portal anti-splitting", "-(a1 P1 + a2 P2)^2: T eigenvalue 0 while doublets -1/4 for (0,1) and (1,1); (1,0) leaves H massless.", T("dt-joint-peirce") + "; rows 3736", []),
    (3737, PC, None, "SHARED", S(11), A0, "Coefficient freedom", "Native spectra span rank 4 on the 4 sectors: any spectrum is reachable with chosen coefficients; doublet-light / triplet-heavy needs a choice.", T("dt-joint-peirce") + "; row 3737", []),
    (3738, PC, None, "SHARED", S(5, 11), F, "Yukawa Clebsch-Gordan blocks", "9 non-zero (W_a, W_b, A0_r) blocks of Phi with ranks and Frobenius norms (row 3738), sectors labelled by runtime 6Y eigenvalues.", T("yukawa-cg") + "; rows 3738", []),
    (3739, PC, None, "SHARED", S(5, 11), F, "Doublet / triplet couplings", "4 doublet blocks, 5 triplet blocks, 0 additivity violations.", T("yukawa-cg") + "; row 3739", []),
    (3740, PP, None, "SHARED", S(4), F, "Global form charge checks", "Every W and A0 sector: 6Y parity = su(2) doublet parity and 6Y = 0 mod 3 iff colour singlet (all pass); the triality sign (3 vs 3-bar) is not checked, so the Z6 quotient is not fully proven.", T("yukawa-cg") + "; rows 3740", []),
    (3741, PC, None, "SHARED", S(11), F, "Baryon / lepton violation", "Both QQ T and QL T~ blocks are non-zero: no consistent baryon number for the triplet; B and L violating exchange present.", T("yukawa-cg") + "; rows 3738", []),
    (3742, PI, None, "SHARED", S(11), NA_, "Consequence for triplet mass", "Proton stability requires heavy triplets; no native mechanism found (3734-3737).", REP, []),
    (3743, PI, None, "INFRA", [], NA_, "Missing-partner re-scope", "S73 dt_trilinear73 (W-valued selector masses) excluded from STRUCT74 (statistics).", "TASK3641_PLUS_STATISTICS_AUDIT.md", []),
    (3744, NG, NS, "ALL", S(11), NA_, "Triplet fate per path", "Pk.L4.triplet_fate74: no native doublet-triplet mechanism on P7, P8, P9. Scope: registered scalar operator class + Session 73 portal.", T("typed-graph"), []),
    (3745, OP, None, "ALL", S(9), NA_, "X18 resolution", NA + "orientation stays an author decision item (X18).", "-", []),
    (3746, PI, None, "INFRA", [], NA_, "Higgs-lepton mixing re-scope", "With A0 bosonic and W fermionic, the S73 rank-2 A0-lepton mixing (T3569) is not a mass term of the statistics-consistent triple; re-scoped.", "TASK3641_PLUS_STATISTICS_AUDIT.md", []),
    (3747, OP, None, "SHARED", S(11), NA_, "Radiative doublet-triplet effects", NA + "loop / RG analysis not attempted.", "-", []),
    (3748, OP, None, "SHARED", S(5), NA_, "Python check of Yukawa blocks", NA + "an independent Python reconstruction of the 9 blocks was not written.", "-", []),
    (3749, PI, None, "ALL", S(11), NA_, "Typed graph Block E nodes", "SHARED.dt_joint74, SHARED.yukawa_cg74, Pk.L4.triplet_fate74.", T("typed-graph"), []),
    (3750, PI, None, "INFRA", [], NA_, "Block E summary", "PR-DT-3 does not select a Higgs carrier; anti-splitting persists; B/L-violating triplet couplings present.", REP, []),
    # ------------------------------------------------------------------ Block F
    (3751, PC, None, "P7", S(6), F, "P7 Kaehler-Dirac tastes", "S^3 x I, S^1 x I [3,2], strip [3,2]: 2 W copies each, index 0 (vector-like).", T("families") + "; rows 3751", []),
    (3752, PP, None, "SHARED", S(6), SEL, "Three decomposable lines through e1", "10 distinct decomposable lines in the sample, 120 triples, all pairwise q-orthogonal; stab_k(e1, 3 lines) = 5, meets g'' in 4; no non-null triple in the sample.", T("families") + "; row 3752", []),
    (3753, NG, NS, "SHARED", S(6), SEL, "Lines to fermionic copies", "The lines are bosonic selector data; W is one fermionic copy; no native map from three lines to three fermion families (X16). Scope: Jordan-pair carrier W.", T("families") + "; row 3753", []),
    (3754, BL, None, "SHARED", S(6), NA_, "Trinification", "BLOCKED_WITH_EXACT_REASON: needs an e6 construction with su(3)^3 embedding on the CCDR carrier; not implemented within the session budget (no partial code).", "-", []),
    (3755, BL, None, "SHARED", S(6), NA_, "Triality", "BLOCKED_WITH_EXACT_REASON: the so(8) outer automorphism of order 3 is not represented on W in the repository; not implemented.", "-", []),
    (3756, BL, None, "SHARED", S(6), NA_, "E8 Lorentz-signature search", "BLOCKED_WITH_EXACT_REASON: search over real forms / embeddings not run (budget); S73 e8 = E8(-24) unchanged.", "-", []),
    (3757, BL, None, "SHARED", S(6), NA_, "Exhaustive e8 Jacobi", "BLOCKED_WITH_EXACT_REASON: 248^3 Jacobi triples not run (budget); S73 sampled check stands.", "-", []),
    (3758, BL, None, "SHARED", S(6), NA_, "e8 family branching with Lorentz factor", "BLOCKED_WITH_EXACT_REASON: depends on 3756.", "-", []),
    (3759, BL, None, "SHARED", S(6), NA_, "Distler-Garibaldi scope check", "BLOCKED_WITH_EXACT_REASON: depends on 3756.", "-", []),
    (3760, PP, None, "SHARED", S(6), SEL, "Families from cone planes", "Three lines inside one cone plane exist (P^4 and P^3 families) but carry no fermionic multiplicity.", T("cone-planes") + "; check_spinor74.py", []),
    (3761, PC, None, "P7", S(6), F, "Index on slabs", "chi = 0 on every native slab: no chiral zero modes.", T("families") + "; rows 3751", []),
    (3762, PC, None, "SHARED", S(6), SEL, "Three-line stabiliser", "stab_k(e1, [y1], [y2], [y3]) = 5, intersection with g'' = 4: three lines break g''.", T("families") + "; row 3752", []),
    (3763, PP, None, "SHARED", S(6), SEL, "Non-null triples", "None found in the sample (sampling scope).", T("families"), []),
    (3764, NG, NS, "ALL", S(6), NA_, "Chiral families", "No native source of three chiral families from Blocks B, C, F. Scope: KD tastes, decomposable lines, cone planes.", T("families"), []),
    (3765, OP, None, "SHARED", S(6), NA_, "Family symmetry", NA + "not attempted.", "-", []),
    (3766, OP, None, "SHARED", S(6), NA_, "Mixing matrices", NA + "not attempted.", "-", []),
    (3767, OP, None, "P8", S(6), NA_, "P8 families", NA + "not attempted.", "-", []),
    (3768, OP, None, "P9", S(6), NA_, "P9 families", NA + "not attempted.", "-", []),
    (3769, OP, None, "SHARED", S(6), NA_, "Python check of Block F", NA + "no independent family check written.", "-", []),
    (3770, PI, None, "INFRA", [], NA_, "Block F summary", "No native three-family mechanism; trinification / triality / E8 searches blocked with reasons.", REP, []),
    # ------------------------------------------------------------------ Block G
    (3771, PC, None, "P1", [], NA_, "PR-P1-BR2 field items", "J_P1^2 = -12 (class -3), J0^2 = -1; -3 and -1 are squares in K; lambda c(lambda) = 12 has no solution over Q(i) (3 has odd exponent) but lambda = 2 i sqrt 3 (or 2 sqrt 3) solves it over K.", "op CCDRFinitePath.p1-bridge-ext-74; rows 3771; check_spectral74.py", ["PR-P1-BR2"]),
    (3772, NG, NS, "P1", [], NA_, "PR-P1-BR2 decision", "No MAP: the Higgs content (P1 colour-moved 0 vs EJP triplet 1) is a dimension count, invariant under scalar extension; items 2, 3, 6, 7, 8 not established. Scope: c-semilinear bridges after extension to K.", "op CCDRFinitePath.p1-bridge-ext-74; row 3772", ["PR-P1-BR2"]),
    (3773, PI, None, "P1", [], NA_, "X24 status", "K is not the P1 code's own field (P1 data are rational); X24 recorded with adoption NONE; nothing transferred.", "TASK3641_PLUS_EXTENSION_REGISTER.json", []),
    (3774, NG, NS, "P1", S(6), F, "Boundary / domain-wall index", "Relative KD indices chi(X, A) = 0 for all four subcomplex boundary classes on S^3 x I, S^1 x I [3,2], [4,3] (e.g. H^*(S^3 x I, both ends) = (0,1,0,0,1)). Scope: native subcomplex boundary classes.", "op CCDRFinitePath.p1-boundary-74; rows 3774", []),
    (3775, OP, None, "P1", [], NA_, "P1 statistics audit", NA + "P1 internal carrier statistics not re-audited.", "-", []),
    (3776, BL, None, "P1", S(9), NA_, "m = 9 certificate", "BLOCKED_WITH_EXACT_REASON: the S72 m = 9 run ran out of memory at 6 GB (resource, not a no-go); no streamed implementation exists; sandbox has 8 GB.", "docs/audit/evidence/session72", []),
    (3777, OP, None, "P1", [], NA_, "P1 Yukawa texture", NA + "not attempted.", "-", []),
    (3778, OP, None, "P1", [], NA_, "P1 anomaly with tastes", NA + "not attempted.", "-", []),
    (3779, OP, None, "P1", [], NA_, "P1 RG flow", NA + "not attempted.", "-", []),
    (3780, OP, None, "P1", [], NA_, "P1 continuum limit", NA + "not attempted.", "-", []),
    (3781, OP, None, "P1", [], NA_, "P1 hypercharge sign", NA + "X7b unchanged.", "-", []),
    (3782, OP, None, "P1", [], NA_, "P1 Majorana sector", NA + "not attempted.", "-", []),
    (3783, OP, None, "P1", [], NA_, "P1 neutrino masses", NA + "not attempted.", "-", []),
    (3784, OP, None, "P1", [], NA_, "P1 vacuum stability", NA + "not attempted.", "-", []),
    (3785, OP, None, "P1", [], NA_, "P1 taste removal", NA + "X5 unchanged.", "-", []),
    (3786, OP, None, "P1", [], NA_, "P1 gauge coupling unification", NA + "not attempted.", "-", []),
    (3787, OP, None, "P1", [], NA_, "P1 Higgs quartic", NA + "not attempted.", "-", []),
    (3788, OP, None, "P1", [], NA_, "P1 bridge to P7", NA + "not attempted.", "-", []),
    (3789, PC, None, "P9", S(1, 2), SEL, "P9 line condition N <= 6", "Complete enumeration N = 2..6 (28, 84, 210, 462, 924 configurations): minimisers mixed for N >= 3.", T("line-in-cone-p9") + "; rows 3696", ["PR-P9-LIN"]),
    (3790, PI, None, "INFRA", [], NA_, "Block G summary", "Bridge over K obstructed by Higgs content; boundary indices vanish; m = 9 blocked.", REP, []),
    # ------------------------------------------------------------------ Block H
    (3791, PI, None, "INFRA", [], NA_, "Typed graph v9", "Regenerated from Java: 783 nodes, 1432 edges, 50 EXT, 0 violations, 92 Session 74 nodes; Session 73 statuses unchanged.", "docs/audit/TASK3641_PLUS_TYPED_GRAPH.json", []),
    (3792, PI, None, "INFRA", [], NA_, "Statistics exclusion check", "0 STRUCT74 components reach a statistics-excluded Session 73 node (Java + verifier).", T("typed-graph"), []),
    (3793, PI, None, "P1", S(9, 10), NA_, "P1 stack run", "P1 stack run standalone (see verification summary).", "docs/audit/evidence/session74/p1_stack_cache/manifest.tsv", []),
    (3794, PI, None, "ALL", S(*range(1, 12)), NA_, "STRUCT74 author state", "All nine paths BLOCKED; N-gates 0/54; SM NOT_DERIVED.", T("struct-gate"), []),
    (3795, PI, None, "ALL", S(*range(1, 12)), NA_, "All-extensions counterfactual", "P7: S1-S10 CONDITIONAL_ON, S11 BLOCKED; P8, P9: S1, S2 and S11 BLOCKED; P1: S9, S11 BLOCKED. Gate BLOCKED everywhere.", T("struct-gate"), []),
    (3796, PI, None, "ALL", S(*range(1, 12)), NA_, "Minimum repair sets", "Per path in the STRUCTURAL_SM report.", "TASK3641_PLUS_STRUCTURAL_SM_REPORT.md", []),
    (3797, PI, None, "ALL", S(1, 2), NA_, "Path rows differ", "P7 vs P8: 2 components differ, P7 vs P9: 2, P8 vs P9: 1 (blocker labels).", T("typed-graph") + " (query 2)", []),
    (3798, PI, None, "INFRA", [], NA_, "Register v9 final", "Adoption states unchanged (X22, X23a, X23b, X24 NONE).", "TASK3641_PLUS_EXTENSION_REGISTER.json", []),
    (3799, PI, None, "INFRA", [], NA_, "Decision Packet v7 final", "Written.", "TASK3641_PLUS_AUTHOR_DECISION_PACKET.md", []),
    (3800, PI, None, "INFRA", [], NA_, "Report documents", "STRUCTURAL_SM_REPORT, MATHEMATICAL_RESULTS, GAP_REGISTER, SCENARIO_MATRIX, STATISTICS_AUDIT, EVIDENCE_BUNDLE written.", "docs/audit/TASK3641_PLUS_*", []),
    (3801, PI, None, "ALL", S(*range(1, 12)), NA_, "STRUCT74 gate", "Unchanged definition evaluated on STRUCT74; tampered witness -> mismatch; missing comparator never good.", T("struct-gate"), []),
    (3802, PI, None, "INFRA", [], NA_, "Records and registers", "TASK3641_PLUS_TASK_RECORDS.json (T3641-T3810 once), BLOCKER_REGISTER, FALSIFICATIONS.", "TASK3641_PLUS_TASK_RECORDS.json", []),
    (3803, PI, None, "INFRA", [], NA_, "Python re-propagation", "Verifier recomputes STRUCT74 statuses from the exported graph.", "tools/session74/verify_session74.py", []),
    (3804, PI, None, "INFRA", [], NA_, "Compile and focused Maven", "Clean compile + one focused Maven run (see verification summary).", "TASK3641_PLUS_VERIFICATION_SUMMARY.json", []),
    (3805, PI, None, "INFRA", [], NA_, "Verifier run", "verify_session74.py run once (see verification summary); CI_NOT_RUN - Co-Scientist cannot launch CI in this session.", "TASK3641_PLUS_VERIFICATION_SUMMARY.json", []),
    (3806, PI, None, "INFRA", [], NA_, "Checkpoint documents", "Master checkpoint, README and SM status edited in place; SESSION74 report and handoff written.", "SESSION74_*.md", []),
    (3807, PI, None, "INFRA", [], NA_, "Bundle delivery", "session74.bundle (f2a210e..HEAD), import tested in a fresh clone.", "SESSION74_HANDOFF.md", []),
    (3808, PI, None, "INFRA", [], NA_, "ZIP fallback", "Source-only ZIP via git archive (no pax_global_header) plus patch text.", "SESSION74_HANDOFF.md", []),
    (3809, PI, None, "INFRA", [], NA_, "Hygiene", "git diff --check clean; modes 100755 kept; hook installed.", "verify_session74", []),
    (3810, PI, None, "INFRA", [], NA_, "Handoff", "Next pointer T3811.", "SESSION74_HANDOFF.md", []),
]


def ledger():
    p = ROOT / "docs/audit/TASK3641_PLUS_PREREGISTRATION_LEDGER.json"
    return {e["id"]: e for e in json.loads(p.read_text())["entries"]} if p.exists() else {}


def records(verify=None, focused=None, compile_meta=None, stack=None):
    L = ledger(); out = []
    for t, s, sub, path, struct, stat, title, res, ev, pr in R:
        r = {"task": "T%d" % t, "title": title, "status": s, "path": path, "struct": struct, "statistics": stat, "result": res, "evidence": ev}
        if s == "NO_GO": r["sub_label"] = sub
        if pr: r["preregistration"] = [{"id": i, "sha256": L.get(i, {}).get("sha256", "MISSING"), "ancestor_commit": PREREG_COMMIT} for i in pr]
        if t == 3804 and (compile_meta or focused): r["result"] = "Clean offline compile: %s. Focused Maven: %s." % (compile_meta, focused)
        if t == 3805 and verify: r["result"] = "verify_session74.py official run: %s. CI_NOT_RUN - Co-Scientist cannot launch CI in this session." % verify
        if t == 3793 and stack: r["result"] = "P1 stack run standalone: %s." % stack
        for k, txt in ((3804, focused), (3805, verify), (3793, stack)):
            if t == k and txt and not ("PASS" in txt.upper() or "OK" in txt.upper()): r["status"] = PP
        out.append(r)
    return out


def check(recs):
    ts = [int(r["task"][1:]) for r in recs]
    assert ts == list(range(3641, 3811)), "tasks must be T3641..T3810 exactly once"
    for r in recs:
        assert r["status"] in STATUSES, r
        assert r["path"] in PATHS, r
        assert r["statistics"] in STATS, r
        if r["status"] == "NO_GO": assert r.get("sub_label") in NO_GO_SUBLABELS, r
        assert all(x in ["S%d" % i for i in range(1, 12)] for x in r["struct"]), r
        for p in r.get("preregistration", []): assert p["sha256"] != "MISSING", r
    return True


if __name__ == "__main__":
    rs = records(); check(rs)
    from collections import Counter
    print(len(rs), Counter(r["status"] for r in rs)); print(Counter(r["path"] for r in rs))
