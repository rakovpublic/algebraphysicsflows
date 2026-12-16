"""Session 73 (T3471-T3640) task records: exactly one record per task, closed status enum, NO_GO sub-labels, path and STRUCT tags, title from the prompt copy
docs/audit/SESSION73_PROMPT_T3471-T3640.md, pre-registration hash + ancestor commit for every selection-type result. Row codes ("rows 3511") are the
certificate row ids of the registered *-73 operations. Not-attempted tasks are OPEN with the reason (budget ranking), never dropped.
"""
import json, re
from pathlib import Path

STATUSES = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO",
            "BLOCKED_WITH_EXACT_REASON", "OPEN"]
NO_GO_SUBLABELS = ["UNDERDETERMINED", "NO_GO_SCOPED"]
PATHS = ["INFRA", "SHARED", "P1", "P7", "P8", "P9", "ALL"]
ROOT = Path(__file__).resolve().parents[2]
PREREG_COMMIT = "642d0f2f"
C = "CCDRFinitePath.%s-73"
OPS = {k: C % k for k in ["face-normalisation", "route-b", "kd-first-order", "p1-internal", "p1-mu2-domain", "p1-hypercharge-x7b", "p1-bridge", "ejp-cohomogeneity",
                          "peirce-sequence", "ejp-pair-invariants", "ejp-idempotent-route", "pair-functionals", "pair-selection-p7", "pair-selection-p8",
                          "pair-selection-p9", "ejp-spectral-action", "doublet-triplet-portal", "e8-construction", "typed-graph", "struct-gate"]}
PC, PI, PP, CO, FA, NG, BL, OP = "PROVEN_COMPUTER_ASSISTED", "PROVEN_AND_IMPLEMENTED", "PARTIALLY_PROVEN", "CONDITIONAL", "FALSIFIED", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"
NA = "Not attempted in Session 73 (ranked below the gated Block B star tasks, the pre-registered selector-pair selection (Block C), D_EJP / PR-SH-1 (Block D), PR-DT-2 and the e8 construction); "
S = lambda *x: ["S%d" % i for i in x]
T = lambda op: "op %s; typed flow DAOModuleFlow; Session73CriticalDerivationTest" % OPS[op]

# (task, status, sub_label, path, STRUCT, result, evidence, prereg ids)
R = [
    # ------------------------------------------------------------------ Block A
    (3471, PI, None, "INFRA", [], "HEAD c563872 (parent 7706b2e), branch ccdr-derivation-audit, clean; author metadata Dmytro Rakovskyi; T3471-T3640 unused (no record, ledger or source mentions).", "git log/status; TASK3471_PLUS_BASELINE.json", []),
    (3472, PI, None, "INFRA", [], "pax_global_header untracked (git rm --cached; 12th recurrence), working copy removed, .gitignore + tools/hooks/pre-commit (mode 644 in the input tree restored to 755, installed); delivery is git archive --format=zip only; tools/session73/check_tree.py runs inside the verifier.", "verify_session73 check 0; SESSION73_HANDOFF.md", []),
    (3473, PI, None, "INFRA", [], "docs/audit/TASK3471_PLUS_EVIDENCE_BUNDLE.json inlines the compile / focused / stack logs (text), the P1 stack manifest with SHA-256, the pre-registration files, the isolation grep and the restored Session 71/72 evidence; verifiers read the bundle first. docs/audit/evidence/session71 and session72 restored blob-identically from the Session 72 local commit.", "TASK3471_PLUS_EVIDENCE_BUNDLE.json; verify_session73 check 1", []),
    (3474, PI, None, "INFRA", [], "Two-commit protocol: commit 1 642d0f2f 'prereg: ...' (12 principle files + ledger only, 16:30:38Z), commit 2 = operations + results; the verifier checks hashes, strict ancestry and immutability of the principle files.", "verify_session73 check 3; TASK3471_PLUS_PREREGISTRATION_LEDGER.json", []),
    (3475, PI, None, "INFRA", [], "Baseline reproduced once: clean compile exit 0 (22 s); verify_session72 11/15 (FAIL 0, 1, 3, 11, all packaging/evidence, as audited); focused S72 + S71 + catalogue 13/13 in 45.5 s.", "TASK3471_PLUS_BASELINE.json", []),
    (3476, PI, None, "INFRA", [], "Session 72 path tags repaired (24 records: T3399, T3400, T3407, T3408 -> P7; T3441-T3443 -> P9; Block D routes T3379-T3383 -> P7/P8/P9; P1-titled tasks -> P1); gap register updated; records72.path_fix + verifier check of keyword/tag agreement for Sessions 72 and 73.", "TASK3301_PLUS_TASK_RECORDS.json (path_tag_repair); verify_session73 check 4", []),
    (3477, PI, None, "INFRA", S(1, 2, 7), "Register v8: states carried (X1a PROVISIONAL, X3 PROVISIONAL alpha > 7/12, X4 ADOPTED, X11/X15/X19 NATIVE_RESOLUTION); new X20.P7/P8/P9 and X21.P7/P8/P9 with adoption NONE (attacked natively in Block C).", "TASK3471_PLUS_EXTENSION_REGISTER.json; typed graph v8", []),
    (3478, PI, None, "INFRA", [], "Decision Packet v6: S9a/S9b, S11, X17 carried; new items X20, X21 and 'are P7/P8/P9 independent paths?' (rows now differ in S1/S2 blockers only).", "TASK3471_PLUS_AUTHOR_DECISION_PACKET.md", []),
    (3479, PI, None, "P1", S(9, 10), "P1 stack run standalone (see verification summary).", "docs/audit/evidence/session73/p1_stack_cache/{manifest,profile}.tsv; evidence bundle", []),
    (3480, PI, None, "INFRA", [], "Session73CriticalDerivationTest: 7 tests through the registered flows (Albert exhaustive excluded); one clean offline compile recorded at the end.", "groupimp/src/test/java/mathematics/jordan/Session73CriticalDerivationTest.java", []),
    (3481, PI, None, "INFRA", [], "TASK3471_PLUS_BASELINE.json: tips, Session 72 counts (PAI 55, PCA 6, PARTIAL 20, NO_GO 11, BLOCKED 7, OPEN 71; 589 nodes / 963 edges; 4160 ops / 144 builders), audit F1-F12, starting STRUCT table, reproduction.", "TASK3471_PLUS_BASELINE.json", []),
    (3482, PI, None, "ALL", S(*range(1, 12)), "Starting STRUCT table (Session 72 graph): P1, P7, P8, P9 all BLOCKED (author); the P7, P8, P9 rows are identical (same component codes and blocker classes); every EJP gate input was path-independent (SHARED via MAP).", "TASK3471_PLUS_BASELINE.json (start_struct)", []),
    (3483, PI, None, "SHARED", S(1, 2, 9, 11), "Sign and relation inventory v2: I3 coefficient, single-field c, mu^2, portal, Peirce relation of the selector pair (X21), statistics carrier (X20), with provenance (native / domain-scoped / free).", "TASK3471_PLUS_MATHEMATICAL_RESULTS.md (inventory)", []),
    (3484, PI, None, "INFRA", [], "tools/session73/verify_session73.py: delivery/pax, evidence bundle (FAIL not crash), two-commit pre-registration, comparator isolation, record enum + path tags, independent checks, STRUCT recomputation.", "tools/session73/verify_session73.py", []),
    (3485, PI, None, "INFRA", [], "Block A summary.", "SESSION73_REPORT_T3471_PLUS.md", []),
    # ------------------------------------------------------------------ Block B (P1 first, gated)
    (3486, PC, None, "P1", S(10), "Face Clifford/K-spinor normalisation on the slab with the unique lift: 45/45 faces and 40/40 hinges normalised; hinge holonomy classes {1, 5, 13, 65}; H^1 = 0. Star task closed before any Block C-G code (16:2x Z).", T("face-normalisation") + "; rows 3486", []),
    (3487, PC, None, "P1", S(3, 7), "Route (b): irreducible K-spinor face transport on S_K x H: commutant on e+H gives taste multiplicity k_b = 2, identical on two gauge-equivalent lifts (rows 3487: dims 8/4/2 on both lifts).", T("route-b") + "; rows 3487", []),
    (3488, NG, "NO_GO_SCOPED", "P1", S(3), "Two tastes: one-taste polarisation fails; X5 not natively resolved. Scope: irreducible face transport on the slab with the unique spin lift.", T("route-b") + "; row 3488", []),
    (3489, PC, None, "P1", S(10), "Relaxed first order on C(V) x A_F (T = 3, m = 1): 450 edges in the support count, 150 independent edge one-forms (local vector components), omega^2 support 165; scalar content per vertex as listed.", T("kd-first-order") + "; rows 3489", []),
    (3490, NG, "NO_GO_SCOPED", "P1", S(10), "Twist rho compatible with the Kaehler-Dirac grading: twisted first-order condition fails on 165 entries (H+-); no twisted local gauge content. Scope: twists by the grading automorphism on C(V) x A_F.", T("kd-first-order") + "; row 3490", []),
    (3491, PC, None, "P1", S(3), "Lattice J on the doubled carrier: order zero holds, signs (eps, eps', eps'') = (1, 1, -1): KO 6; reconciled with the product KO = 2 mod 8 as 4 + 6 = 10 = 2 mod 8 (spacetime KO 4 x internal KO 6).", T("kd-first-order") + "; row 3491", []),
    (3492, PC, None, "P1", S(7), "Y (16) under M2(Q(i)): exactly one complex doublet (rows 3492: 1, 1, 4, 0, 1; 25, 4); H1 <=> X5 implication recorded.", T("p1-internal") + "; rows 3492", []),
    (3493, CO, None, "P1", S(7), "CONDITIONAL_ON[X5]: doublet multiplicity on e+H + J e+H is 1 under one taste; route (b) gives two tastes, so without X5 the multiplicity doubles (taste partner doublet).", T("route-b") + ", " + T("p1-internal"), []),
    (3494, NG, "NO_GO_SCOPED", "P1", [], "P1 -> EJP bridge obstructed: square class of the real structure is -3 on the P1 side vs -1 on the EJP side (rows 3494); MAP node P1.MAP.bridge73 recorded NO_GO_SCOPED. Scope: maps preserving representation, Yukawa and J0.", T("p1-bridge") + "; rows 3494", []),
    (3495, PP, None, "P1", [], "Consequence: no P1 STRUCT component becomes MAP-supported; the obstructing invariant is the square class (row 3495).", T("p1-bridge") + "; row 3495", []),
    (3496, PC, None, "P1", S(9), "Trace inequality e <= C_Y ||D_F||^2 a with exact C_Y = 6 for the P1 D0 data (rows 3496).", T("p1-internal") + "; rows 3496", []),
    (3497, PC, None, "P1", S(9), "PR-P1-2: mu^2 = e f0 - 2 a f2 Lambda^2 < 0 for all Lambda^2 > C_Y f0 / (2 f2) ||D_F||^2 at every f >= 0; witnesses (f0, f2) = (1, 1), (2, 1/2), (3/2, 3): thresholds 3, 12, 3/2, mu^2 < 0 at 11/10 x threshold, = 0 on the top eigenspace at threshold. Native, domain-scoped; outside the heat-kernel domain the sign is not determined.", T("p1-mu2-domain") + "; rows 3497", ["PR-P1-2"]),
    (3498, PC, None, "P1", S(9), "Gauge- and Higgs-kinetic coefficients positive (f0 x positive traces 13, 13).", T("p1-internal") + "; row 3498", []),
    (3499, PC, None, "P1", S(7, 9), "Stabiliser of the D0-vacuum direction in the residual algebra: dim 10 = su(3) + u(1)_em + u(1)_(B-L) (u(1)_em present; B-L also unbroken).", T("p1-internal") + "; rows 3499", []),
    (3500, PC, None, "P1", S(9), "Vacuum orientation: most negative eigenspace dim 3, colour invariant, a single doublet orbit (transitive, span 4): minimum on the doublet orbit, no colour or charge breaking.", T("p1-mu2-domain") + "; row 3500", []),
    (3501, NG, "NO_GO_SCOPED", "P1", S(4), "PR-X7b: c = +1 and c = -1 both Majorana-admissible (dim 16 each) and exchanged by the native symmetry S: no native sign; X7b stays CONDITIONAL.", T("p1-hypercharge-x7b") + "; row 3501", ["PR-X7b"]),
    (3502, CO, None, "P1", S(4), "CONDITIONAL_ON[X7b]: the hypercharge lattice is the derived ray up to the X7b sign (conventional).", T("p1-hypercharge-x7b"), ["PR-X7b"]),
    (3503, PC, None, "P1", S(5), "Anomaly traces of the residual algebra on the P1 matter carrier vanish identically (rows 3503).", T("p1-internal") + "; rows 3503", []),
    (3504, PP, None, "P1", S(11), "Exotic inventory: 144 Majorana-block entries, 0 extra, 4 Y+-neutral singlets, 3 classes (row 3504); fates of the taste-partner doublet depend on X5.", T("p1-internal") + "; row 3504", []),
    (3505, BL, None, "P1", S(6), "Domain-wall / taste chirality: no native boundary operator breaking the Kaehler-Dirac grading on the slab exists in the code base; the slab index is 0 (Session 72). Exact reason: a wall construction requires a non-native mass profile (input).", "Session72 spin-topology-72 (index 0)", []),
    (3506, CO, None, "P1", S(3, 4), "CONDITIONAL_ON[X5, X6, X7a]: X5-X7a and X6-X7a interactions recorded as graph dependencies (P1 chirality and hypercharge nodes).", "typed graph v8", []),
    (3507, BL, None, "P1", [], "lambda_1: the Session 66 N = 450 configuration cannot be reconstructed (no seed or provenance in any commit); closed permanently as BLOCKED, no further carry-over (third and last time).", "git history search (Sessions 66-72)", []),
    (3508, PP, None, "P1", S(9), "Python: mu^2 thresholds and signs at the pre-registered witnesses recomputed exactly (check_signs73 item 2); route (b) multiplicity, relaxed counts, twist and bridge are not rebuilt in Python (Java exact only).", "tools/session73/check_signs73.py", []),
    (3509, PI, None, "P1", S(*range(1, 12)), "P1 STRUCT row with witnesses '-' (no native witness on P1); decision entries X5, X6, X7a, X7b, H1, X16.P1, X17, X18.P1 updated.", T("struct-gate"), []),
    (3510, PI, None, "P1", [], "Block B summary with timing: every star task (T3486, T3487, T3489, T3490, T3494, T3496) non-OPEN by about 16:25Z, before Block C-G code; commit 1 at 16:30:38Z.", "SESSION73_REPORT_T3471_PLUS.md", []),
    # ------------------------------------------------------------------ Block C
    (3511, PC, None, "SHARED", S(1, 2), "Cohomogeneity one: k (46) on S(W): orbit types e1 (stab 25), e1+f (22), generic (16), tangents 21/24/30; normal slice {e1, f} of dim 2, polar (Dadok defects 0); r = F/|x|^4 in [1/12, 1/6] with r(e1) = 1/6, r(e1+f) = 1/12: the Session 72 frame phase diagram is complete (closes T3333 for one field).", T("ejp-cohomogeneity") + "; rows 3511", []),
    (3512, PC, None, "SHARED", S(1), "Peirce decomposition of W relative to e1 with the native triple product: dims (1, 10, 5), g'-irreducible (commutants 1, 1), 0 Peirce-rule violations.", T("peirce-sequence") + "; row 3512", []),
    (3513, PC, None, "SHARED", S(1, 2), "Two-selector isotropy in k: colinear e2 in V1 12 (derived 11 + centre 1: su(3)+su(2)+u(1)); orthogonal f in V0 16 = u(4); V1 rank-4 types 7 and 11; generic, mixed and triples 7. Note: stab_k(e1, e2) is isomorphic to g'' but not the same span as the Session 69 line-stabiliser g'' (different u(1)).", T("peirce-sequence") + "; rows 3513", []),
    (3514, PC, None, "SHARED", S(1, 2), "Nine exact K0-invariants on W x W up to degree 4 (including I1-I4); only I3 separates V1 from V0 (values 6, 3, 3, 0 on identical / colinear / v / orthogonal); rank 4 on the square.", T("ejp-pair-invariants") + "; rows 3514", []),
    (3515, NG, "UNDERDETERMINED", "SHARED", S(1, 2), "Idempotent route: both the colinear and the orthogonal configurations are fixed by coefficient-free Jordan-pair relations (k_C stabilisers 27 / 24): the algebra does not force X21.", T("ejp-idempotent-route") + "; rows 3515", []),
    (3516, NG, "NO_GO_SCOPED", "ALL", S(1, 7), "Statistics separation: bosonic W-valued selector data are definable on each path (P7 CDT vertex 0-cochains, P8 causal-set element data, P9 CFS frame data), but the same W carries the fermionic matter and no native construction separates a bosonic copy: X20 needed on P7, P8, P9.", "typed graph v8 (Pk.L1.bosonic_carrier73)", []),
    (3517, BL, None, "ALL", S(6, 7), "Fermionic carriers: the W-valued Kaehler-Dirac field (P7) is not implemented (T3594), the W-valued causal-set field (P8) and the CFS spin space carrying W (P9) are not constructed; typed MAPs bosonic <-> fermionic therefore not built.", "-", []),
    (3518, PC, None, "P7", S(1), "Edge observable: Peirce components of x_j relative to x_i on the quadrangle labels; tau_A, tau_B, L_A, L_B tables (identical 1, 1, 1/2, 3520/81; colinear 0, 5/7, 0, 1984/81; orthogonal 0, 3/7, 0, 320/27), Peirce norms 6.", T("pair-functionals") + "; rows 3518", []),
    (3519, PI, None, "P7", S(1), "PR-P7-2 / PR-P7-3 pre-registered before evaluation: CDT edge action beta x tau (tau_A from the Session 70-71 f4 selector term, tau_B its Peirce-norm variant); the sign beta is X18.P7 data.", T("pair-selection-p7"), ["PR-P7-2", "PR-P7-3"]),
    (3520, NG, "UNDERDETERMINED", "P7", S(1, 2), "PR-P7-2/3 on [3,2], [3,3], [4,3]: tau_A blind (colinear = orthogonal = 0: mixed minimisers); tau_B with beta > 0 min 58/7, 13, 130/7 with mixed minimisers (3, 44, 314 orbits; the orthogonality graph of the labels is triangle-free, so triangulated strips are frustrated); beta < 0 constant. X21 on P7 UNDERDETERMINED.", T("pair-selection-p7") + "; rows 3520", ["PR-P7-2", "PR-P7-3"]),
    (3521, PI, None, "P8", S(1), "PR-P8-2 / PR-P8-3 pre-registered: BD-weighted action (+sigma8 on links, -sigma8/2 on non-link relations) on tau_A / tau_B.", T("pair-selection-p8"), ["PR-P8-2", "PR-P8-3"]),
    (3522, FA, None, "P8", S(1, 2), "Structural falsification watch (P8): PR-P8-3 at sigma8 = +1 selects the ORTHOGONAL relation (u(4)) on chain4, diamond, chain5, 2+2 and the 2x3 grid (antichain trivial); at sigma8 = -1 orthogonal / constant / mixed; no sign selects colinear. tau_A blind/mixed.", T("pair-selection-p8") + "; rows 3522", ["PR-P8-2", "PR-P8-3"]),
    (3523, PI, None, "P9", S(1), "PR-P9-2 / PR-P9-3 pre-registered: CFS-type pair Lagrangians L_A, L_B with native positivity.", T("pair-selection-p9"), ["PR-P9-2", "PR-P9-3"]),
    (3524, FA, None, "P9", S(1, 2), "Structural falsification watch (P9): L_B natively selects the ORTHOGONAL relation (N = 2: min 640/27, one orbit; continuum minimum 320/27 only at the orthogonal corner); N = 3, 4 forced mixtures; L_A blind.", T("pair-selection-p9") + "; rows 3524", ["PR-P9-2", "PR-P9-3"]),
    (3525, PC, None, "SHARED", S(1, 2), "PR-SEQ: the interface of the selected sector is V1(e1) (the only Peirce space with non-zero {V1, V2, V1} and {V1, V0, V1}, 54 each); it forces the colinear relation with stab_k(e1, e2) = 12 (su(3)+su(2)+u(1)).", T("peirce-sequence") + "; rows 3512, 3525", ["PR-SEQ"]),
    (3526, FA, None, "SHARED", S(1), "PR-MIN selects u(5) -> u(4) (removes 9) over g'' (13): the ORTHOGONAL relation; reported as a structural falsification of PR-MIN as an SM-selection principle. Both PR-SEQ and PR-MIN reported.", T("peirce-sequence") + "; row 3526", ["PR-MIN"]),
    (3527, NG, "NO_GO_SCOPED", "SHARED", S(1), "Pati-Salam: so(6)+so(4) (21, semisimple) has no non-zero invariant in W: not reachable by W selectors under any principle.", T("peirce-sequence") + "; row 3527", []),
    (3528, PC, None, "SHARED", S(1), "All isotropy types reachable from pairs and triples: 12, 16, 11, 7 (pairs), 7 (triples); included in every principle's comparison.", T("peirce-sequence") + "; rows 3513", []),
    (3529, PC, None, "SHARED", S(1), "Second order along the square edges: P_SH(e1, .) = A + B cos 2t + C cos 4t with (7/18, 1/6, 0) on e1 -> e2 and (1/9, 1/9, 0) on e2 -> w; P'' = 4/9 > 0 at w (true local minimum along both edges), -4/9 at e2 along e2 -> w (colinear corner is a saddle).", T("ejp-spectral-action") + "; row 3529", ["PR-SH-1"]),
    (3530, PP, None, "SHARED", S(1), "Michel vs minimum: the colinear pair (isotropy 12) is MICHEL_CRITICAL but a saddle of P_SH; the orthogonal pair (16) is MICHEL_CRITICAL and the P_SH minimum (NATIVELY_SELECTED under PR-SH-1). Kept separate.", T("ejp-spectral-action"), ["PR-SH-1"]),
    (3531, NG, "NO_GO_SCOPED", "SHARED", S(1, 2), "Hierarchy: relation data do not order E6 -> SO(10)xU(1) -> U(5) -> SM: the induced single-field sign selects e1+f (not e1) and every energy principle selects u(4) at the second step; only PR-SEQ gives the SM order.", T("ejp-spectral-action") + ", " + T("peirce-sequence"), ["PR-SEQ", "PR-MIN", "PR-SH-1"]),
    (3532, PC, None, "ALL", S(1, 2), "Path differentiation (F10): P7 S1/S2 now blocked by UNDERDETERMINED (PR-P7), P8 and P9 by FALSIFIED (PR-P8-3, PR-P9-3); the other nine components remain path-independent (SHARED via MAP). typed-graph-73 query 2: P7/P8 differ in 2 components, P7/P9 in 2, P8/P9 in 0.", T("typed-graph") + "; query 2", []),
    (3533, FA, None, "ALL", S(1, 2), "FALSIFICATION WATCH: PR-MIN, PR-SH-1, PR-P8-3 (sigma8 = +1) and PR-P9-3 each select the orthogonal relation (u(4)) - a structural falsification of these principles as routes to g''; only PR-SEQ selects colinear. No principle selects Pati-Salam; the real-triplet orientation tie (T3549) leaves a colour-breaking direction degenerate.", "TASK3471_PLUS_FALSIFICATIONS.json", ["PR-MIN", "PR-SH-1", "PR-P8-3", "PR-P9-3"]),
    (3534, PP, None, "SHARED", S(1, 2), "Python (independent u(5) model on L^0 + L^2 + L^4): Peirce dims (1, 10, 5), stabilisers 12 / 16 / 11 / 7 / mixed 7, PR-MIN counts 9 vs 13, triangle-free orthogonality graph; r range [1/12, 1/6]. The k-level Albert computations, the invariant ring and the path actions are Java-only.", "tools/session73/check_pairs73.py, check_signs73.py", []),
    (3535, PC, None, "SHARED", S(1, 2), "Coincidence table (no averaging): PR-SEQ colinear; PR-MIN orthogonal; PR-P7-2 blind; PR-P7-3 mixed/constant; PR-P8-2 blind; PR-P8-3 orthogonal (sigma8 = +1); PR-P9-2 blind; PR-P9-3 orthogonal; PR-SH-1 orthogonal.", "TASK3471_PLUS_MATHEMATICAL_RESULTS.md", ["PR-SEQ", "PR-MIN", "PR-P7-2", "PR-P7-3", "PR-P8-2", "PR-P8-3", "PR-P9-2", "PR-P9-3", "PR-SH-1"]),
    (3536, NG, "UNDERDETERMINED", "ALL", S(1, 2, 7), "Verdicts: X20 needed on P7, P8, P9; X21 UNDERDETERMINED on P7 and SHARED (PR-SEQ vs energy principles), natively ORTHOGONAL on P8 (sigma8 = +1) and P9 (against g''). Adoption states unchanged (NONE).", "TASK3471_PLUS_EXTENSION_REGISTER.json", ["PR-P7-2", "PR-P7-3", "PR-P8-2", "PR-P8-3", "PR-P9-2", "PR-P9-3"]),
    (3537, PI, None, "ALL", S(1, 2, 3, 4, 5, 7, 8), "STRUCT S1-S5, S7, S8 re-evaluated per path: still BLOCKED (author); S1/S2 blockers differ by path.", T("struct-gate"), []),
    (3538, PI, None, "ALL", S(1, 2, 7), "Typed graph: selector-carrier, statistics and relation nodes per path (Pk.L1.bosonic_carrier73, Pk.L1.selector_carrier73, Pk.L4.relation73, Pk.L4.pair_selection73) and MAP.SHARED->Pk requirements; 0 violations.", T("typed-graph"), []),
    (3539, PI, None, "ALL", S(1, 2), "Consequences: adopting X21.P7 (colinear) fills an underdetermination; adopting X21.P8 or X21.P9 would override a native orthogonal verdict (an author choice against a falsification, to be labelled as such).", "TASK3471_PLUS_AUTHOR_DECISION_PACKET.md", []),
    (3540, PI, None, "INFRA", [], "Block C summary.", "SESSION73_REPORT_T3471_PLUS.md", []),
    # ------------------------------------------------------------------ Block D
    (3541, PC, None, "SHARED", S(1, 9), "D_EJP on W + W* + A0 (+ conjugate blocks): dim 52 over Q(i), self-adjoint, odd for the pair grading, Yukawa block from the native trilinear symmetric, 188 non-zeros.", T("ejp-spectral-action") + "; row 3541", ["PR-SH-1"]),
    (3542, PP, None, "SHARED", S(1, 9), "Axioms: self-adjointness and oddness exact; real-structure KO signs, order zero and first order with respect to a native algebra not verified (no algebra representation on H_F constructed).", T("ejp-spectral-action"), []),
    (3543, BL, None, "SHARED", S(9), "Inner fluctuations need a native algebra acting on H_F with order zero; none is constructed, so A0- vs selector-valued fluctuations cannot be separated.", "-", []),
    (3544, PI, None, "SHARED", S(1, 9), "PR-SH-1 pre-registered (commit 1): Tr f(D^2/Lambda^2), f >= 0, fourth order; f0, f2, f4 > 0 natively, magnitudes free.", "preregistration/PR-SH-1.md", ["PR-SH-1"]),
    (3545, PC, None, "SHARED", S(1, 9), "Trace identities exact; ||T_e1||^2 = 5/3; Higgs coefficient k_Y = 4/9 and selector coefficient kappa_T = 5/18 constant on the orbits.", T("ejp-spectral-action") + "; row 3545", ["PR-SH-1"]),
    (3546, FA, None, "SHARED", S(1, 2), "Induced I3 sign native: P_SH(e1, y) = 5/9, 2/9, 2/9, 0 at y = e1, e2, v, w; with f4 > 0 the minimum over the square is 0, only at the orthogonal corner: X21 (SHARED) natively ORTHOGONAL - structural falsification of the PR-SH-1 route to g''.", T("ejp-spectral-action") + "; row 3546", ["PR-SH-1"]),
    (3547, PC, None, "SHARED", S(1, 2), "Induced single-field quartic q = 1/324 + (2/27) r (q(e1) = 5/324, q(e1+f) = 1/108): gamma > 0 natively selects the rank-2 orbit e1+f (stab 22), not the u(5) orbit e1: X14 sign now native (resolution) but adverse to the SM single-field step; listed in the falsification watch (T3557).", T("ejp-spectral-action") + "; row 3547", ["PR-SH-1"]),
    (3548, PC, None, "SHARED", S(9), "Induced A0 portal: eigenvalues m_H = m_H~ = 5/54, m_T = 4/27, m_T~ = 1/27 (same for y* = w); commutes with g''; mu^2 < 0 throughout the expansion domain (domain constant 1/3). Native, domain-scoped.", T("ejp-spectral-action") + "; rows 3548", ["PR-SH-1"]),
    (3549, NG, "UNDERDETERMINED", "SHARED", S(7, 9), "Orientation: the quartic is 1/8 on the four charged (null) directions and 1/16 on J0-real directions (preferred); the real doublet and the real triplet both have portal 5/54 (= (m_T + m_T~)/2): doublet vs colour-breaking real-triplet orientation is a tie at fourth order (stabilisers 9 vs 7).", T("ejp-spectral-action") + "; row 3549", ["PR-SH-1"]),
    (3550, OP, None, "SHARED", S(9), NA + "joint stationary-point classification over (h, e1, e2) not computed.", "-", []),
    (3551, PC, None, "SHARED", S(9), "Goldstone counts from orbit tangents: 21 (k at e1), 13 (stab_k(e1) at e2), 3 (g'' at the null and at the real doublet), matching the broken-generator table; full Hessian at a joint minimum not computed.", T("ejp-spectral-action") + "; row 3551", []),
    (3552, OP, None, "SHARED", S(9), NA + "moduli of native D satisfying the axioms not classified.", "-", []),
    (3553, PI, None, "P1", S(9), "Coincidence only (bridge obstructed, T3494): both P1 (C_Y = 6) and EJP (constant 1/3) give mu^2 < 0 inside their expansion domains; no transfer.", "rows 3497, 3548", []),
    (3554, OP, None, "SHARED", S(9), NA + "f6 bound not computed.", "-", []),
    (3555, PP, None, "SHARED", S(1, 9), "Python: Fourier/edge identities, q-line (alpha 1/324, gamma 2/27), portal tie and domain constant recomputed exactly; D_EJP matrices and traces not rebuilt in Python.", "tools/session73/check_signs73.py", []),
    (3556, PI, None, "SHARED", S(1, 2, 9), "Typed graph: SHARED.ejp_dirac73, sh_i3_73 (FALSIFIED), sh_c73, sh_mu2_73, sh_orientation73 (UNDERDETERMINED) feeding X21, X14 and S9 via MAP.", T("typed-graph"), []),
    (3557, FA, None, "SHARED", S(1, 7), "FALSIFICATION WATCH (Block D): the induced potential selects u(4) for the pair and the rank-2 orbit for one field; a colour-breaking real-triplet vacuum is degenerate with the doublet at fourth order.", "TASK3471_PLUS_FALSIFICATIONS.json", ["PR-SH-1"]),
    (3558, PI, None, "ALL", S(1, 2, 9), "STRUCT S1, S2, S9 re-evaluated (SHARED inputs per path): BLOCKED in the author state.", T("struct-gate"), []),
    (3559, PI, None, "ALL", S(9), "X18 consequences: mu^2 sign now native in the domain; the remaining free sign data are the orientation (tie) and beta / sigma8.", "TASK3471_PLUS_AUTHOR_DECISION_PACKET.md", []),
    (3560, PP, None, "SHARED", S(7), "Statistics: D_EJP acts on the fermionic H_F while selectors and Higgs enter as bosonic parameters; consistent only with a separate bosonic carrier (X20).", T("ejp-spectral-action"), []),
    (3561, OP, None, "SHARED", S(10), NA + "order-one violating terms not computed (no algebra representation).", "-", []),
    (3562, PP, None, "SHARED", S(7), "J0 maps H <-> H~ and T <-> T~ (row 3549 flag); compatibility with an induced J on H_F not proven.", T("ejp-spectral-action") + "; row 3549", []),
    (3563, PI, None, "SHARED", [], "Labels only: Chamseddine-Connes-Marcolli (spectral action expansion; implemented: Tr D^2, Tr D^4 on finite data), Boyle-Farnsworth (Jordan geometries; not implemented).", "TASK3471_PLUS_MATHEMATICAL_RESULTS.md", []),
    (3564, PI, None, "SHARED", S(1, 9), "Author table: native signs (I3 -> orthogonal, c -> rank 2, mu^2 < 0 in domain), domain-scoped (mu^2), free (orientation tie, magnitudes).", "TASK3471_PLUS_MATHEMATICAL_RESULTS.md", []),
    (3565, PI, None, "INFRA", [], "Block D summary.", "SESSION73_REPORT_T3471_PLUS.md", []),
    # ------------------------------------------------------------------ Block E
    (3566, PC, None, "SHARED", S(11), "Moment maps mu(e1), mu(e2) lie in k, commute with g'', span a rank-2 subspace of its 3-dim centraliser (span(Y, B-L, X)).", T("doublet-triplet-portal") + "; row 3566", ["PR-DT-2"]),
    (3567, NG, "NO_GO_SCOPED", "SHARED", S(11), "PR-DT-2: -mu^2 eigenvalues (H, H~, T, T~) = (0, 1/4, 0, 1/4), (1/4, 0, 0, 1/4), (1/4, 1/4, 0, 1) at (1,0), (0,1), (1,1): T is identically massless and the doublets are massive for a1, a2 > 0 - anti-splitting; no native DT and no tuning ratio.", T("doublet-triplet-portal") + "; rows 3567", ["PR-DT-2"]),
    (3568, PC, None, "SHARED", S(11), "Trilinear mass matrix: pairing ranks (H, H~, T, T~) = (2, 0, 3, 0) for e1, (0, 2, 3, 0) for e2, (2, 2, 3, 0) for e1 + e2: T~ never paired; doublets paired - not a missing-partner pattern.", T("doublet-triplet-portal") + "; rows 3568", ["PR-DT-2"]),
    (3569, PC, None, "SHARED", S(11), "Higgs-lepton mixing under <e2>: rank 2 (present); with bosonic Higgs and fermionic L it requires separate carriers (X20); not removed natively.", T("doublet-triplet-portal") + "; row 3569", []),
    (3570, NG, "NO_GO_SCOPED", "SHARED", S(11), "Combined: doublets massive in both portal and trilinear; T massive only via the trilinear, T~ only via the portal: no light doublet with heavy triplets natively. S11 triplet fate NO_GO_SCOPED on every EJP path.", T("doublet-triplet-portal") + "; row 3570", ["PR-DT-2"]),
    (3571, BL, None, "SHARED", S(11), "QQT / QLT~ couplings need the Yukawa Clebsch-Gordan decomposition (T3574, not done); dimension-4 violation from the Higgs-lepton mixing listed qualitatively only.", "-", []),
    (3572, PC, None, "SHARED", S(11), "Broken generators 21, 13, 3 (k -> stab(e1) -> g'' -> stab_g''(h)), Goldstone counts match.", T("doublet-triplet-portal") + "; row 3572", []),
    (3573, PC, None, "SHARED", S(4), "A0 charges from the native isotropy: 6Y = -3 (dim 2), -2 (3), 2 (3), 3 (2).", T("doublet-triplet-portal") + "; rows 3573", []),
] + [(t, OP, None, "SHARED", S(*s), NA + w, "-", []) for t, s, w in [
    (3574, (8,), "Yukawa Clebsch-Gordan decomposition into the 9 g'' monomials not computed."), (3575, (8,), "triplet Yukawa ratios not computed."),
    (3576, (2,), "M_{3,2}(C) basis isomorphism and the Z5 / Z6 reconciliation not redone."), (3577, (2,), "group-level flag stabiliser not certified this session."),
    (3578, (1,), "variety of colinear subtriples not computed."), (3579, (1, 11), "e6 / e7 under g' with exact centre not tabulated."),
    (3580, (11,), "Majorana selector coupling not computed."), (3581, (7,), "hermitian-triple involution / h2(O) restriction not computed.")]] + [
    (3582, PP, None, "SHARED", S(11), "Exotic inventory (partial): A0 triplet fates (T3570), Higgs-lepton mixing (T3569), single-field rank-2 vacuum (T3547); remaining states as in Session 72.", "rows 3567-3570, 3547", []),
    (3583, PP, None, "SHARED", S(11), "Python: moment-portal pattern (T massless, doublets massive) and portal tie recomputed; trilinear matrix and flag group not rebuilt.", "tools/session73/check_signs73.py", []),
    (3584, PI, None, "ALL", S(2, 8, 11), "STRUCT S2, S8, S11 evidence per path; Pk.L4.triplet_fate73 nodes added.", T("typed-graph"), []),
    (3585, PI, None, "INFRA", [], "Block E summary.", "SESSION73_REPORT_T3471_PLUS.md", []),
    # ------------------------------------------------------------------ Block F
    (3586, PC, None, "SHARED", S(6), "e8 = e7 + sl2 + 56 x C^2 (133 + 3 + 112 = 248) from the native FTS; the odd^3 Jacobi identity fixes c1/c2 = -24 uniquely; sampled Jacobi on general elements: 0 defects (2 triples in development, 1 in the focused test), antisymmetry 0. Exhaustive Jacobi not run (cost).", T("e8-construction") + "; row 3586", []),
    (3587, PC, None, "SHARED", S(6), "Invariant form: lambda_sl2/lambda_e7 = 12, lambda_odd/lambda_e7 = -24 (unique); signature (112, 136): E8(-24) (maximal compact e7 + su2), not compact, not split.", T("e8-construction") + "; row 3587", []),
    (3588, PC, None, "SHARED", S(6), "Centraliser of e6 (derived grade-0 part of e7) in e8: dim 8, derived 8 (semisimple, su(3)-type), parts 1 (e7) + 3 (sl2) + 4 (odd). Real form of the centraliser not identified.", T("e8-construction") + "; row 3588", []),
    (3589, PC, None, "SHARED", S(6), "Family content: 6 copies of 27 (dims e7[H = +-2] = 27/27, M[H = +-1] = 27/27), H-charge balance 0: (27, 3) + (27bar, 3bar), 6 W-copies counting conjugates: vector-like.", T("e8-construction") + "; row 3589", []),
    (3590, NG, "NO_GO_SCOPED", "SHARED", S(6), "Distler-Garibaldi: computed vector-likeness of the e6 x su(3) content (balance 0); the sl(2,C) Lorentz-embedding search was not run, so the obstruction is the literature theorem plus the computed balance. Scope: E8(-24) from the native FTS.", T("e8-construction") + "; row 3589", []),
    (3591, OP, None, "ALL", S(6), NA + "path-grading projections of the 27bar copies not computed.", "-", []),
    (3592, PP, None, "SHARED", S(6), "Lemma (proved): an antilinear involution commuting with the gauge algebra intertwines R with its conjugate, so the content is vector-like. Applied: e8 (omega pairing, balance 0), the FTS 56 (Session 72), W + W* of D_EJP; not yet applied to every Session 70-73 carrier.", T("e8-construction"), []),
    (3593, PI, None, "SHARED", S(6), "Typed criterion: three families need three V+ pair copies related by a native family symmetry, or a chiral e8 grading; node SHARED.e8_families73.", T("typed-graph"), []),
    (3594, BL, None, "P7", S(6), "W-valued Kaehler-Dirac operator on CDT Whitney cochains not implemented (third deferral): budget went to the gated Block B and the pre-registered Blocks C-E; exact next task T3641.", "-", []),
    (3595, BL, None, "P7", S(6), "Depends on T3594 (no operator, no zero modes).", "-", []),
    (3596, BL, None, "P7", S(6), "Depends on T3594 (spatial 1-form components of a W-valued field need the operator).", "-", []),
    (3597, OP, None, "P8", S(6), NA + "order-native multiplicity not tested.", "-", []),
    (3598, OP, None, "P9", S(6), NA + "N = 3 CFS minimiser route not run.", "-", []),
] + [(t, OP, None, "SHARED", S(6), NA + w, "-", []) for t, w in [
    (3599, "trinification su(3)^3 not constructed."), (3600, "rank-3 route not tested."), (3601, "DVT subalgebra not computed."),
    (3602, "outer triality automorphism not implemented.")]] + [
    (3603, PP, None, "SHARED", S(6), "e8 route: the count 3 is the su(3) fundamental dimension of the centraliser (forced by e8 > e6 + su(3)), but paired with 3bar (vector-like); other routes not evaluated.", T("e8-construction"), []),
    (3604, OP, None, "SHARED", S(5, 6), NA + "anomalies of candidate three-family contents not computed.", "-", []),
    (3605, PP, None, "SHARED", S(6), "e8 route: three mirror 27bar copies, no native pairing mass computed.", T("e8-construction"), []),
    (3606, OP, None, "SHARED", S(6, 8), NA + "family symmetry / Yukawa space not computed.", "-", []),
    (3607, PP, None, "SHARED", S(6), "Python: e8 dimension and real-form arithmetic (248 = 133 + 3 + 112, index -24, 6 x 27 = 2 x 81) checked; Jacobi sample, centraliser and KD zero modes not rebuilt in Python.", "tools/session73/check_signs73.py", []),
    (3608, NG, "NO_GO_SCOPED", "ALL", S(6), "X16 per path: e8 vector-like (scoped), P7 Kaehler-Dirac route blocked, P8/P9 routes not run: X16 needed on P1, P7, P8, P9.", "typed graph v8", []),
    (3609, PI, None, "ALL", S(6), "STRUCT S6 per path via Pk.L5.families73 (BLOCKED).", T("struct-gate"), []),
    (3610, PI, None, "INFRA", [], "Block F summary: best candidate e8 (E8(-24), (27,3)+(27bar,3bar)); exact obstruction: H-balance 0 (vector-like).", "SESSION73_REPORT_T3471_PLUS.md", []),
    # ------------------------------------------------------------------ Block G
] + [(t, OP, None, p, S(10), NA + w, "-", []) for t, p, w in [
    (3611, "P7", "Regge spin-connection holonomy not computed this session."), (3612, "P7", "graviweak map not decided."), (3613, "P7", "colour/u(1) obstruction not computed."),
    (3614, "P7", "reduction-residual links not constructed."), (3615, "P7", "depends on T3614."), (3616, "P7", "edge-frame transport not built."),
    (3617, "P9", "CFS spin spaces carrying W not built."), (3618, "P9", "polar-decomposition connection not built."), (3619, "P8", "causal-set transport not built."),
    (3620, "P8", "covariant finite-difference operator not built."), (3621, "P7", "plaquette action not built."), (3622, "P7", "link Higgs count not computed."),
    (3623, "SHARED", "KK isometry route not computed."), (3624, "ALL", "independence ranks not computed.")]] + [
    (3625, PP, None, "P1", S(10), "P1 local gauge content: relaxed first order supplies 150 edge one-forms (T3489) but only after dropping the first-order condition (an author-level choice); the twisted route fails (T3490). S10 on P1 unchanged.", T("kd-first-order"), []),
    (3626, PI, None, "ALL", S(10), "X17 item updated: no native S10 route succeeded in Session 73; minimal form unchanged.", "TASK3471_PLUS_AUTHOR_DECISION_PACKET.md", []),
    (3627, OP, None, "ALL", S(10), NA + "Block G Python cross-checks not applicable (no Block G computation).", "-", []),
    (3628, PI, None, "ALL", S(10), "STRUCT S10 per path: unchanged (BLOCKED; X17).", T("struct-gate"), []),
    (3629, PI, None, "ALL", S(10), "Typed graph: P1.L3.relaxed73, P1.L3.twisted73 added; S10 wiring unchanged elsewhere.", T("typed-graph"), []),
    (3630, PI, None, "INFRA", [], "Block G summary.", "SESSION73_REPORT_T3471_PLUS.md", []),
    # ------------------------------------------------------------------ Block H
    (3631, PI, None, "ALL", S(*range(1, 12)), "STRUCT (unchanged definition): author state BLOCKED on all nine paths; all-extensions counterfactual: P7, P8, P9 S1-S10 CONDITIONAL_ON, S11 BLOCKED (gate BLOCKED); P1 S9 and S11 BLOCKED. N-gates unchanged (0/54).", T("struct-gate"), []),
    (3632, PI, None, "ALL", S(*range(1, 12)), "Minimum repair sets per path listed; P7 vs P8/P9 rows now differ (S1/S2: UNDERDETERMINED vs FALSIFIED blockers) because the relation source is path-specific.", "TASK3471_PLUS_STRUCTURAL_SM_REPORT.md", []),
    (3633, PI, None, "INFRA", [], "Typed graph v8 regenerated from Java (691 nodes, 1200 edges, 0 violations) + schema + .md, nine PATH_STATUS files, proof dependencies; Python re-propagation identical (verifier).", "docs/audit/TASK3471_PLUS_TYPED_GRAPH.json", []),
    (3634, PI, None, "INFRA", [], "Register v8 and Decision Packet v6 finalised (X17, X18, X20, X21, path independence); adoption states unchanged.", "TASK3471_PLUS_EXTENSION_REGISTER.json; AUTHOR_DECISION_PACKET.md", []),
    (3635, PI, None, "INFRA", [], "STRUCTURAL_SM_REPORT (main), MATHEMATICAL_RESULTS, GAP_REGISTER, SCENARIO_MATRIX, PREREGISTRATION_LEDGER and EVIDENCE_BUNDLE written.", "docs/audit/TASK3471_PLUS_*", []),
    (3636, PI, None, "INFRA", [], "TASK3471_PLUS_TASK_RECORDS.json (T3471-T3640 once, closed enum, path/STRUCT tags, prereg hash + ancestor commit), BLOCKER_REGISTER, FALSIFICATIONS.", "TASK3471_PLUS_TASK_RECORDS.json", []),
    (3637, PI, None, "INFRA", [], "Clean compile + one focused Maven run (see verification summary).", "TASK3471_PLUS_VERIFICATION_SUMMARY.json", []),
    (3638, PI, None, "INFRA", [], "verify_session73.py run once (see verification summary); CI_NOT_RUN - Co-Scientist cannot launch CI in this session.", "TASK3471_PLUS_VERIFICATION_SUMMARY.json", []),
    (3639, PI, None, "INFRA", [], "Master checkpoint, README, SM progress/status and catalogue edited in place; SESSION73_REPORT_T3471_PLUS.md and SESSION73_HANDOFF.md written (Block B star outcomes first).", "SESSION73_*.md", []),
    (3640, PI, None, "INFRA", [], "git diff --check clean; prereg commit 642d0f2f + result commit; ZIP via git archive (pax absent); next pointer T3641.", "git log; SESSION73_HANDOFF.md", []),
]


def titles():
    p = ROOT / "docs/audit/SESSION73_PROMPT_T3471-T3640.md"; out = {}
    if p.exists():
        for m in re.finditer(r"^\*\*T(\d{4})\.\*\*\s*(.+)$", p.read_text(encoding="utf-8"), re.M):
            t = re.sub(r"[`*]", "", m.group(2)); t = re.split(r"(?<=[a-z0-9)])[.:](\s|$)", t)[0]; out[int(m.group(1))] = t[:140]
    return out


def ledger():
    p = ROOT / "docs/audit/TASK3471_PLUS_PREREGISTRATION_LEDGER.json"
    return {e["id"]: e for e in json.loads(p.read_text())["entries"]} if p.exists() else {}


def records(verify=None, focused=None, compile_meta=None, stack=None):
    Tt = titles(); L = ledger(); out = []
    for t, s, sub, path, struct, res, ev, pr in R:
        r = {"task": "T%d" % t, "title": Tt.get(t, ""), "status": s, "path": path, "struct": struct, "result": res, "evidence": ev}
        if s == "NO_GO": r["sub_label"] = sub
        if pr: r["preregistration"] = [{"id": i, "sha256": L.get(i, {}).get("sha256", "MISSING"), "ancestor_commit": PREREG_COMMIT} for i in pr]
        if t == 3637 and (compile_meta or focused): r["result"] = "Clean offline compile: %s. Focused Maven: %s." % (compile_meta, focused)
        if t == 3638 and verify: r["result"] = "verify_session73.py official run (staged tree): %s; one earlier development run (7/11, packaging/criterion defects, fixed) is disclosed in the verification summary. CI_NOT_RUN - Co-Scientist cannot launch CI in this session." % verify
        if t == 3479 and stack: r["result"] = "P1 stack run standalone: %s." % stack
        for k, txt in ((3637, focused), (3638, verify), (3479, stack)):
            if t == k and txt and not ("PASS" in txt.upper() or "OK" in txt.upper()): r["status"] = PP
        out.append(r)
    return out


def path_keyword_ok(r):
    ks = set(re.findall(r"\bP([1-9])\b", r["title"]))
    return len(ks) != 1 or r["path"] == "P" + next(iter(ks))


def check(recs):
    ts = [int(r["task"][1:]) for r in recs]
    assert ts == list(range(3471, 3641)), "tasks must be T3471..T3640 exactly once"
    for r in recs:
        assert r["status"] in STATUSES, r
        assert r["path"] in PATHS, r
        if r["status"] == "NO_GO": assert r.get("sub_label") in NO_GO_SUBLABELS, r
        assert all(x in ["S%d" % i for i in range(1, 12)] for x in r["struct"]), r
        assert path_keyword_ok(r), ("path tag", r["task"], r["path"], r["title"])
        for p in r.get("preregistration", []): assert p["sha256"] != "MISSING", r
    return True


if __name__ == "__main__":
    rs = records(); check(rs)
    from collections import Counter
    print(len(rs), Counter(r["status"] for r in rs)); print(Counter(r["path"] for r in rs))
