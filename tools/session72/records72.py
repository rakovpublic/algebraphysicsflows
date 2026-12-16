"""Session 72 (T3301-T3470) task records: exactly one record per task, closed status enum (Session 71 enum), path and STRUCT tags, title from the
prompt copy in docs/audit. Row codes ("rows 3316") are the certificate row ids of the registered Session 72 operations; they coincide with the
prompt task they evidence. Not-attempted tasks are OPEN with the reason (budget ranking), never silently dropped.
"""
import re
from pathlib import Path

STATUSES = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO",
            "BLOCKED_WITH_EXACT_REASON", "OPEN"]
NO_GO_SUBLABELS = ["UNDERDETERMINED", "NO_GO_SCOPED"]
PATHS = ["INFRA", "SHARED", "P1", "P7", "P8", "P9", "ALL"]
ROOT = Path(__file__).resolve().parents[2]
EJP = "ExceptionalJordanPair(Q(i)).ejp-%s-72"; CC = "CCDRFinitePath.%s-72"
OPS = {"sel": EJP % "selection-class", "higgs": EJP % "higgs-real-structure", "dt": EJP % "doublet-triplet", "berg": EJP % "bergman-links", "fts": EJP % "freudenthal-symbolic",
       "cfs": EJP % "cfs-connection", "tri": EJP % "triality", "wit": EJP % "struct-witness", "mtwo": CC % "mtwo-certificate", "spin": CC % "spin-topology",
       "spec": CC % "spectral-moments", "graph": CC % "typed-graph", "gate": CC % "struct-gate"}
PC, PI, PP, NG, BL, OP = "PROVEN_COMPUTER_ASSISTED", "PROVEN_AND_IMPLEMENTED", "PARTIALLY_PROVEN", "NO_GO", "BLOCKED_WITH_EXACT_REASON", "OPEN"
NA = "Not attempted in Session 72 (ranked below the mandatory P1 minimum, the X14 orbit-type and the A0 real-structure / doublet-triplet work); "
S = lambda *x: ["S%d" % i for i in x]

# (task, status, sub_label, path, STRUCT, result, evidence)
R = [
    # ------------------------------------------------------------------ Block A
    (3301, PI, None, "INFRA", [], "HEAD 7706b2e (parent b91db42, message 'upd'), branch ccdr-derivation-audit, clean; T3301-T3470 unused.", "git log/status; TASK3301_PLUS_BASELINE.json"),
    (3302, PI, None, "INFRA", [], "pax_global_header untracked again (git rm --cached; 11th recurrence); tools/hooks/pre-commit rejects it (installed in .git/hooks); README/handoff carry the install line; tools/session72/check_tree.py checks a tree.", "tools/hooks/pre-commit; verify_session72 check 0"),
    (3303, PI, None, "INFRA", [], "docs/audit/evidence/session71/ restored from the Session 71 commit 008992a (blob-identical; SHA-256 list kept); verify_session71.py now reports FAIL (not a crash) on missing stack evidence and tolerates later operation counts; verify_session72.py check 1 reports missing evidence as FAIL.", "docs/audit/evidence/session72/t3304_restored_session71_sha256.txt; verify_session72 check 1"),
    (3304, PP, None, "INFRA", [], "Baseline reproduction: compile exit 0 (21 s); verify_session71 before repair: 0a FAIL + crash at 11d (missing manifest); after restore 18/19; after untracking pax 19/19 PASS (54 s). Baseline focused Session71CriticalDerivationTest was not run separately (it is part of the single Session 72 focused run).", "docs/audit/evidence/session72/t3303_*, t3304_*"),
    (3305, PI, None, "P1", S(10, 11), "P1 stack run standalone with (op, input)-keyed cache and reference manifest (see verification summary).", "docs/audit/evidence/session72/p1_stack_cache/{manifest,profile}.tsv, p1_stack_run.meta"),
    (3306, PP, None, "P1", S(10), "Stack extended: combinedCarrier63 [5, 3/4] (S71 arity bug fixed), m = 6, 7 certificates via the shared Collatz-Wielandt routine, spin topology, m = 8 certificate (s = 6121, u*(8) in [2.395246, 2.395249], u = 11/10 q). m = 9: OutOfMemoryError in Session64Derivation.stacked(9) at -Xmx6g (BLOCKED_WITH_EXACT_REASON). Relaxed first-order / twisted / doubled-carrier entries not built.", OPS["mtwo"] + " rows 3306; " + OPS["spin"]),
    (3307, PP, None, "INFRA", [], "Pre-registration protocol implemented as a hashing tool (tools/session72/preregister.py, refuses changed entries) with ledger; three principles registered (PR-SH-0, PR-P1-1, PR-DT-1). Not a registered Java operation. Registered after exploratory development probes of the operations (disclosed in each file).", "docs/audit/TASK3301_PLUS_PREREGISTRATION_LEDGER.json"),
    (3308, PI, None, "ALL", S(9), "X18.P1/X18.P7/X18.P8/X18.P9 added with adoption NONE; X19 added NONE + NATIVE_RESOLUTION (H^1 = H^2 = 0 on the slab, T3416). S9 depends on k.L4.vacuum72 = any(SHARED.ewsb_vacuum71 | P1 spectral sign) any(X18.k).", OPS["graph"]),
    (3309, PP, None, "ALL", S(9, 11), "Decision packet v5: S9a/S9b split stated, S11 variants (S11-strict, S11-heavy-allowed) evaluated qualitatively; X17 minimal form; X18 consequences. No author decision taken.", "docs/audit/TASK3301_PLUS_AUTHOR_DECISION_PACKET.md"),
    (3310, PI, None, "INFRA", [], "Session72CriticalDerivationTest: 6 fast exact tests through the registered flows (m = 8 certificate kept in the stack run, not in the test).", "groupimp/src/test/java/mathematics/jordan/Session72CriticalDerivationTest.java"),
    (3311, PI, None, "INFRA", [], "Baseline JSON written (HEAD, parent, compile, verify71 before/after, op count 4147 -> 4160).", "docs/audit/TASK3301_PLUS_BASELINE.json"),
    (3312, PI, None, "ALL", S(*range(1, 12)), "Starting STRUCT table = Session 71 Java table (all nine paths BLOCKED in the author state).", "docs/audit/TASK3131_PLUS_TYPED_GRAPH.json struct_table"),
    (3313, PI, None, "ALL", [], "Sign inventory: X14 orbit sign (c), P1 mu^2 sign, portal signs, two-field I3 sign, vacuum orientation — all listed with provenance in the gap register.", "docs/audit/TASK3301_PLUS_GAP_REGISTER.md"),
    (3314, PI, None, "INFRA", [], "verify_session72.py with 15 sections (tree, evidence, isolation, ledger, A0, triality, FTS, topology, CFS, signs, phase, stack, graph, mutation, records).", "tools/session72/verify_session72.py"),
    (3315, PI, None, "INFRA", [], "Block A summary in the Session 72 report.", "SESSION72_REPORT_T3301_PLUS.md"),
    # ------------------------------------------------------------------ Block B — X14 orbit type
    (3316, PP, None, "SHARED", S(1, 2, 4), "Frame restriction of the K0-invariant quartics on W (frame e1, f with G(e1,e1) = G(f,f) = 6, G(e1,f) = 0, no mixed triple terms): |x|^4 -> (36, 72), F -> (6, 0) on (t1^4 + t2^4, t1^2 t2^2), rank 2 = dim of the Weyl-invariant quartics, no odd terms; an octonion sign automorphism swaps e1 and f (0 triple defects). Four two-field invariants I1..I4 defined. A0 and second-tripotent invariants not built.", OPS["sel"] + " rows 3316"),
    (3317, PP, None, "SHARED", S(1, 2, 4), "Orbit values r = F/|x|^4: e1 (rank 1) 1/6 = 1/g, e1+f (rank 2) 1/12 = 1/(2g) (g = 6); on the frame grid r lies in [1/12, 1/6], minimum only at |t1| = |t2|, maximum only at t1 t2 = 0. Pati-Salam-type orbit not evaluated.", OPS["sel"] + " rows 3317"),
    (3318, PC, None, "SHARED", S(1, 2), "Exact single-field phase diagram: bounded iff c > -6b (b > 0); minimum rank 1 for c < 0, rank 2 (orthogonal) for c > 0, degenerate at c = 0; witnesses (a,b,c) = (-1,1,3): V = -1/5; (-1,1,-3): -1/2; (-1,1,-12) unbounded.", OPS["sel"] + " rows 3318"),
] + [(t, OP, None, p, S(1, 2), NA + "principle %s not pre-registered; no native %s action on W data implemented." % (pr, p), "-")
     for t, p, pr in [(3319, "P9", "PR-P9-1"), (3320, "P9", "PR-P9-1"), (3321, "P7", "PR-P7-1"), (3322, "P7", "PR-P7-1"), (3323, "P8", "PR-P8-1"), (3324, "P8", "PR-P8-1")]] + [
    (3325, PI, None, "P1", S(9), "PR-P1-1 registered and evaluated: spectral-action Higgs coefficients from cutoff moments f0, f2 (> 0) and Yukawa traces a, e, b (> 0).", OPS["spec"] + " rows 3325; ledger PR-P1-1"),
    (3326, NG, "UNDERDETERMINED", "P1", S(9), "lambda = b f0 / 2 > 0 natively; mu^2 = e f0 - 2 a f2 Lambda^2 changes sign at Lambda^2 = e f0 / (2 a f2): the EWSB sign is not fixed by the P1 spectral action without the cutoff scale relative to Yukawa traces.", OPS["spec"] + " rows 3326"),
    (3327, BL, None, "SHARED", S(1, 2, 9), "PR-SH-1 (EJP spectral action) blocked: there is no native Dirac operator on W + A0 + W* in the repository; the spectral action cannot be formed.", "-"),
    (3328, BL, None, "SHARED", S(1, 2), "Blocked by T3327 (no EJP Dirac operator).", "-"),
    (3329, BL, None, "ALL", S(1, 2), "Cross-path coincidence table blocked: only PR-SH-0 and PR-P1-1 were evaluated; P7/P8/P9 principles not registered.", "-"),
    (3330, OP, None, "SHARED", S(1), NA + "Pati-Salam branch orbit not constructed.", "-"),
    (3331, NG, "NO_GO_SCOPED", "SHARED", S(1), "Isotropy of the single-field orbit types e1, e1+f, 2e1+f: stabiliser dims 25/22/16 in k and 24/21/15 in so10; dim g'' = 12 is none of them, so no single-field orbit type has isotropy g''. Scope: single field on W.", OPS["sel"] + " rows 3331"),
    (3332, NG, "UNDERDETERMINED", "SHARED", S(1, 2), "Sign robustness: the bounded region c > -6b contains both signs of c, so the orbit type (rank 1 vs rank 2) is decided by a free coefficient; boundary c = 0.", OPS["sel"] + " rows 3318"),
    (3333, OP, None, "SHARED", S(1), NA + "Hessians at the frame minima on all of W not computed.", "-"),
    (3334, OP, None, "SHARED", S(1), NA + "Michel critical orbits vs minima not compared.", "-"),
    (3335, OP, None, "SHARED", S(9), NA + "Higgs vacuum orientation (doublet vs triplet) for mu^2 < 0 not computed.", "-"),
    (3336, OP, None, "SHARED", S(1), NA, "-"),
    (3337, NG, "UNDERDETERMINED", "SHARED", S(1, 2), "Two-field invariants on (e1,e2) / (e1,f) / (e1,e1): I1 = 36/36/36, I2 = 0/0/36, I3 = 3/0/6, I4 = 0/0/6, so10-stabiliser dims 12/16/24; only I3 separates (e1,e2) from (e1,f) and its coefficient is free (both signs bounded for small |coefficient|): UNDERDETERMINED.", OPS["sel"] + " rows 3337"),
    (3338, OP, None, "SHARED", S(1), NA, "-"),
    (3339, PI, None, "SHARED", S(1, 2), "Graph: SHARED.x14_sign72 (UNDERDETERMINED), SHARED.selection_class72, P1 spectral sign node; no rewiring.", OPS["graph"]),
    (3340, PP, None, "SHARED", S(1, 2), "Python cross-check of the phase-diagram arithmetic (verifier check 10); the W-level frame ratios are not rebuilt in Python (the real Peirce-1/2 form gives F/|x|^4 = 1/2 for every element: the rank distinction needs the complex hermitian triple).", "verify_session72 check 10"),
    (3341, PI, None, "SHARED", [], "Falsification watch: no principle selected an orbit type, so no falsification.", "TASK3301_PLUS_FALSIFICATIONS.json"),
    (3342, PI, None, "ALL", S(1, 2), "Consequence table (rank 1 -> S71 colinear branch; rank 2 -> orthogonal branch, S1 witness unchanged) in the decision packet.", "docs/audit/TASK3301_PLUS_AUTHOR_DECISION_PACKET.md"),
    (3343, PI, None, "ALL", S(1, 2), "STRUCT re-evaluated: S1/S2 stay NO_GO[UNDERDETERMINED] in the author state on P7-P9.", OPS["gate"]),
    (3344, PI, None, "ALL", [], "Coincidence: PR-SH-0 and PR-P1-1 are both UNDERDETERMINED; nothing transfers.", "-"),
    (3345, PI, None, "INFRA", [], "Block B summary.", "SESSION72_REPORT_T3301_PLUS.md"),
    # ------------------------------------------------------------------ Block C — A0, doublet-triplet, triplet fate
    (3346, PC, None, "SHARED", S(11), "Native operators on A0: the g''-commutant has complex dim 4 (J0-commuting real part dim 4), the so10- and k-commutants dim 1; native candidates are (B-L)^2 and the so10 moment-map portal.", OPS["dt"] + " rows 3346"),
    (3347, PC, None, "SHARED", S(11), "Dimopoulos-Wilczek test: the so10-centraliser of g'' is 2-dim with a 1-dim part vanishing on the doublets (B-L: 0, 2, -2, 0 at 6Y = -3, -2, 2, 3); (B-L)^2 = 0 on doublets, 4 on triplets. It is an operator, not a native vev: no native field supplies it.", OPS["dt"] + " rows 3347"),
    (3348, NG, "NO_GO_SCOPED", "SHARED", S(11), "Moment-map portal: on the J0-real carrier it vanishes identically (no mass for D or T); on the complex carrier D and T get +-3/4 with signs set by free coefficients (UNDERDETERMINED). Scope: so10 portal on A0.", OPS["dt"] + " rows 3348"),
    (3349, PC, None, "SHARED", S(11), "The doublet zero is not lifted by any so10 portal on the J0-real carrier (and neither is the triplet).", OPS["dt"] + " rows 3349"),
    (3350, NG, "NO_GO_SCOPED", "SHARED", S(11), "No native heavy-triplet mechanism found; the Session 71 proton-protection NO_GO stands. Triplet fate node k.L4.triplet_fate72 = NO_GO_SCOPED unless X18.k.", OPS["graph"]),
    (3351, OP, None, "SHARED", S(11), NA + "broken-generator quantum-number table not computed.", "-"),
    (3352, PP, None, "SHARED", S(3, 7), "A0 sector charges: doublets 6Y = -3, +3 (dim 2), triplets 6Y = -2, +2 (dim 3); J0 maps 6Y -> -6Y. Electric charges not tabulated.", OPS["higgs"] + " rows 3352"),
] + [(t, OP, None, "SHARED", S(11), NA, "-") for t in range(3353, 3358)] + [
    (3358, PC, None, "SHARED", S(7, 9), "Native real structure J0 = kappa o r_u on A0 (u = E00+E11): an so10-intertwiner, J0^2 = 1, J0 u = -u, preserves the hermitian form and the Jordan triple, J0(x o y) = -J0x o J0y; Fix(J0) = u-perp + iu is definite: one complex doublet and one complex triplet survive.", OPS["higgs"] + " rows 3358; verify_session72 check 4"),
    (3359, OP, None, "SHARED", S(9), NA, "-"), (3360, OP, None, "SHARED", S(9), NA, "-"),
    (3361, PP, None, "SHARED", S(11), "Exotics: colour triplets on A0 have no native mass (T3348-T3350); remaining exotics as in Session 71 (OPEN).", OPS["dt"]),
    (3362, PP, None, "SHARED", S(7, 11), "Python: A0 = Peirce-0(E22), B inertia (1,9), -r_u automorphism / r_u not, triple preserved, Fix(J0) inertia (0,10), su(3) Casimir kernel 4 / rank 6. Portal itself not rebuilt.", "verify_session72 check 4"),
    (3363, PI, None, "ALL", S(11), "S11 per path now depends on k.L4.triplet_fate72 (NO_GO_SCOPED; X18.k would make it conditional).", OPS["graph"]),
    (3364, PI, None, "ALL", S(7, 9, 11), "Graph nodes added (higgs real structure, DT, triplet fate, vacuum).", OPS["graph"]),
    (3365, PI, None, "INFRA", [], "Block C summary.", "SESSION72_REPORT_T3301_PLUS.md"),
    # ------------------------------------------------------------------ Block D — families
    (3366, PP, None, "SHARED", S(6), "Symbolic Freudenthal quartic on the 56: 2771 monomials, invariant under all 54 infinitesimal generators (26244 coefficient checks), coefficient vector (1,4,4,-4) unique; e7 dim 133. The e8 5-grading was not built.", OPS["fts"] + " rows 3366"),
] + [(t, OP, None, "SHARED", S(6), NA + "e8 / Distler-Garibaldi computations not built.", "-") for t in range(3367, 3373)] + [
    (3373, PP, None, "SHARED", S(6), "g2 derivations are local triality triples (D, D, D); the order-3 outer triality automorphism itself is not implemented.", OPS["tri"] + " rows 3374"),
    (3374, NG, "NO_GO_SCOPED", "SHARED", S(6), "Under su(3) = stab(e1): 8v = 8s = 8c = 1+1+3+3bar, real (vector-like); triality permutes isomorphic real colour contents, so it cannot produce three chiral copies. Scope: octonionic triality on 8.", OPS["tri"] + " rows 3374"),
] + [(t, OP, None, "SHARED", S(6), NA, "-") for t in range(3375, 3379)] + [
    (3379, OP, None, "SHARED", S(6), NA + "W-valued Kaehler-Dirac operator not implemented (index argument in T3380 is topological).", "-"),
    (3380, NG, "NO_GO_SCOPED", "SHARED", S(6), "On the slab S^3 x I the Kaehler-Dirac index of any flat bundle is rank x chi = 0 (chi = 0, T3416): no net chirality. Scope: slab; T^3 x I not tested.", OPS["spin"] + " rows 3416"),
] + [(t, OP, None, "SHARED", S(6), NA, "-") for t in range(3381, 3385)] + [
    (3385, NG, "NO_GO_SCOPED", "SHARED", S(6), "The 56 is irreducible under the conformal algebra (every weight block generates it; pairing rank 27): no e7-invariant chiral projector exists, and the 27 + 1 half is invariant only under the grading subalgebra. Scope: e7 route.", OPS["fts"] + " rows 3385"),
] + [(t, OP, None, "SHARED", S(6), NA, "-") for t in range(3386, 3390)] + [
    (3390, PP, None, "SHARED", S(6), "Python: triality colour content and Freudenthal coefficient vector reproduced (checks 5, 6).", "verify_session72 checks 5-6"),
    (3391, PI, None, "ALL", S(6), "X16 verdicts: no family route gives three chiral copies; X16 stays NONE; S6 NO_GO on all paths (author).", OPS["gate"]),
    (3392, PI, None, "ALL", S(6), "S6 evidence updated (families_e7_72 NO_GO_SCOPED).", OPS["graph"]),
    (3393, PI, None, "ALL", S(6), "Graph nodes added.", OPS["graph"]),
    (3394, PI, None, "ALL", S(6), "No route produced exactly three chiral copies: no falsification.", "TASK3301_PLUS_FALSIFICATIONS.json"),
    (3395, PI, None, "INFRA", [], "Block D summary.", "SESSION72_REPORT_T3301_PLUS.md"),
    # ------------------------------------------------------------------ Block E — native gauge links
] + [(t, OP, None, "P7" if t < 3399 else "P8", S(10), NA + "Regge holonomy / graviweak / reduction-residual / KK routes not built.", "-") for t in range(3396, 3402)] + [
    (3402, PP, None, "P9", S(10), "Finite CFS model (3 points, 4-dim spin spaces, signature (2,2)): local S-unitaries (Cayley transforms) preserve closed-chain spectra. The spin spaces do not carry the EJP fibre.", OPS["cfs"] + " rows 3402"),
    (3403, PP, None, "P9", S(10), "Bargmann invariant tr P(x,y)P(y,z)P(z,x) = -13 - 33i, gauge invariant and non-real: the kernel defines a non-trivial transport (not pure gauge). No polar-decomposition connection built.", OPS["cfs"] + " rows 3403"),
    (3404, BL, None, "P9", S(10), "Identification of g'' inside the CFS local unitary group requires spin spaces carrying W + A0; not available (T3402).", "-"),
    (3405, OP, None, "P8", S(10), NA, "-"), (3406, OP, None, "P8", S(10), NA, "-"), (3407, OP, None, "P8", S(10), NA, "-"), (3408, OP, None, "P8", S(10), NA, "-"),
    (3409, NG, "NO_GO_SCOPED", "P7", S(10), "Bergman links U_ij = B(x_i, x_j) on three vertex data in W: invertible, non-flat (holonomy rank(H - I) = 14, tr H = 1269319/86436); all 8 octonion sign automorphisms are globally covariant but none (0 of 7 non-trivial) is locally covariant, so vertex-built Bergman links are not a gauge connection. Scope: Bergman links of the bi-Cayley pair.", OPS["berg"] + " rows 3409"),
    (3410, PI, None, "ALL", S(10), "X17 minimal form stated (independent g''-valued link variables on the native complex) in the decision packet.", "docs/audit/TASK3301_PLUS_AUTHOR_DECISION_PACKET.md"),
    (3411, PP, None, "ALL", S(10), "S10 per path re-wired to the Session 72 link nodes; S10 stays OPEN/NO_GO without X17.", OPS["graph"]),
    (3412, PP, None, "P9", S(10), "Python: CFS Bargmann invariant and gauge invariance recomputed with sympy (check 8).", "verify_session72 check 8"),
    (3413, PI, None, "ALL", S(10), "S10 rows recomputed.", OPS["gate"]),
    (3414, PI, None, "ALL", S(10), "Graph nodes added.", OPS["graph"]),
    (3415, PI, None, "INFRA", [], "Block E summary.", "SESSION72_REPORT_T3301_PLUS.md"),
    # ------------------------------------------------------------------ Block F — P1 minimum
    (3416, PC, None, "P1", S(10, 11), "Spin lift on the slab S^3 x I (20 four-simplices, f-vector 10/35/60/55/20): Z2 Betti (1,0,0,1,0), relative (0,1,0,0,1), chi = 0; H^1 = H^2 = 0 so the w2-type obstruction group vanishes and the lift is unique (X19 NATIVE_RESOLUTION).", OPS["spin"] + " rows 3416; verify_session72 check 7"),
    (3417, BL, None, "P1", S(10), "Route (b) K-spinor face transport: the topological obstruction is absent (T3416), but the explicit Clifford/K-spinor normalisation on faces is not implemented, so the transport is not constructed.", "-"),
    (3418, BL, None, "P1", S(10), "Blocked by T3417.", "-"),
    (3419, OP, None, "P1", S(10), "MANDATORY P1 item not executed: relaxed first-order condition not built (budget spent on the stack repair, m = 8 certificate and spin topology).", "-"),
    (3420, OP, None, "P1", S(10), "MANDATORY P1 item not executed: twisted spectral triple not built.", "-"),
] + [(t, OP, None, "P1", S(10), NA, "-") for t in range(3421, 3426)] + [
    (3426, NG, "NO_GO_SCOPED", "P1", S(6), "APS/discrete index on the slab: index 0 for every flat twist (chi = 0); no net chirality from slab topology. Scope: slab, flat twists.", OPS["spin"] + " rows 3426"),
    (3427, OP, None, "P1", [], NA, "-"), (3428, OP, None, "P1", [], NA, "-"),
    (3429, PP, None, "P1", S(9), "Spectral-action signs: Higgs quartic positive natively, mu^2 sign UNDERDETERMINED (T3326); gauge/Higgs kinetic signs not computed.", OPS["spec"]),
    (3430, OP, None, "P1", [], NA, "-"),
    (3431, BL, None, "P1", [], "lambda1 provenance: the Session 66 N = 450 configuration was not reconstructed and its generator was not run; the provenance gap is recorded as permanent (no further carry-over).", "-"),
    (3432, OP, None, "P1", [], NA, "-"), (3433, OP, None, "P1", [], NA, "-"),
    (3434, OP, None, "P1", S(10), "MANDATORY P1 item not executed: bridge construction not built.", "-"),
    (3435, OP, None, "P1", S(10), "Depends on T3434.", "-"),
    (3436, PP, None, "P1", S(10), "Python: slab homology and spin-lift conditions recomputed from an own triangulation (check 7).", "verify_session72 check 7"),
    (3437, PI, None, "P1", S(*range(1, 12)), "P1 STRUCT72 row computed (author BLOCKED: 10 NO_GO + S11 OPEN).", OPS["gate"]),
    (3438, PI, None, "P1", [], "P1 nodes and decision-packet entries added.", OPS["graph"]),
    (3439, PI, None, "P1", [], "Stack profile with per-entry seconds and peak memory recorded.", "p1_stack_cache/profile.tsv"),
    (3440, PI, None, "INFRA", [], "Block F summary (mandatory items T3419, T3420, T3434 not executed, stated).", "SESSION72_REPORT_T3301_PLUS.md"),
    # ------------------------------------------------------------------ Block G — P7/P8/P9 rows
    (3441, OP, None, "P7", [], NA, "-"), (3442, OP, None, "P7", [], NA, "-"),
    (3443, PI, None, "P7", S(*range(1, 12)), "P7 STRUCT72 row: author BLOCKED (11 NO_GO); all extensions: S1-S10 CONDITIONAL_ON, S11 NO_GO -> BLOCKED.", OPS["gate"]),
] + [(t, OP, None, "P8", [], NA, "-") for t in range(3444, 3448)] + [
    (3448, PI, None, "P8", S(*range(1, 12)), "P8 STRUCT72 row: author BLOCKED (11 NO_GO); all extensions: S11 NO_GO -> BLOCKED.", OPS["gate"]),
    (3449, OP, None, "P9", [], NA + "no timing measured.", "-"), (3450, OP, None, "P9", [], NA, "-"),
    (3451, PI, None, "P9", S(*range(1, 12)), "P9 STRUCT72 row: author BLOCKED (11 NO_GO); all extensions: S11 NO_GO -> BLOCKED.", OPS["gate"]),
    (3452, PI, None, "ALL", S(*range(1, 12)), "P7/P8/P9 rows are identical in both states: their differences (vertex/causal/CFS data) never reach the gate inputs, which are SHARED-dominated.", OPS["gate"]),
    (3453, PP, None, "ALL", [], "Minimum repair sets per path computed from the all-extension blockers (S11: proton_protection71, families_e7_72, exotics71).", "docs/audit/TASK3301_PLUS_SCENARIO_MATRIX.json"),
    (3454, PI, None, "ALL", S(1, 2, 3, 4, 5, 7, 9), "Gate repaired: witnesses computed natively (Session72Witness) for P7-P9, compared with the comparator only inside Session71StructGate.comparator(); a missing comparator is code 3 (never good); a mismatch is code 2.", OPS["wit"] + "; " + OPS["gate"]),
    (3455, PI, None, "INFRA", [], "Block G summary.", "SESSION72_REPORT_T3301_PLUS.md"),
    # ------------------------------------------------------------------ Block H
    (3456, PI, None, "ALL", S(*range(1, 12)), "STRUCT table for nine paths in author and all-extension states; native witnesses S1-S5, S7, S9 all match (code 1). No path is STRUCTURAL_SM_DERIVED or CONDITIONAL.", OPS["gate"] + "; " + OPS["wit"]),
    (3457, PI, None, "ALL", [], "N-gates unchanged (author 0/0/54, all extensions 0/18/36); STRUCT never promotes N-gates.", OPS["graph"]),
    (3458, PI, None, "ALL", [], "Task records, blocker register, falsifications written.", "TASK3301_PLUS_TASK_RECORDS.json"),
    (3459, PI, None, "ALL", [], "Typed graph v7 JSON + schema + md and nine PATH_STATUS blocks written.", "docs/audit/TASK3301_PLUS_TYPED_GRAPH.*"),
    (3460, PI, None, "ALL", [], "Extension register v7 and decision packet v5 written.", "docs/audit/TASK3301_PLUS_EXTENSION_REGISTER.json"),
    (3461, PI, None, "ALL", [], "Mathematical results document written.", "docs/audit/TASK3301_PLUS_MATHEMATICAL_RESULTS.md"),
    (3462, PI, None, "ALL", [], "Gap register written.", "docs/audit/TASK3301_PLUS_GAP_REGISTER.md"),
    (3463, PI, None, "ALL", [], "Structural SM report written.", "docs/audit/TASK3301_PLUS_STRUCTURAL_SM_REPORT.md"),
    (3464, PI, None, "INFRA", [], "One official offline compile.", "docs/audit/evidence/session72/compile_official.meta"),
    (3465, PI, None, "INFRA", [], "Single focused Maven invocation.", "docs/audit/evidence/session72/focused_maven.meta"),
    (3466, PI, None, "INFRA", [], "verify_session72.py run once.", "docs/audit/evidence/session72/verify_session72.log.txt"),
    (3467, PI, None, "INFRA", [], "Registration/catalogue/coverage: 4160 operations, 144 builders; full suites NOT_RUN_RESOURCE_LIMIT; CI_NOT_RUN.", "TASK3301_PLUS_VERIFICATION_SUMMARY.json"),
    (3468, PI, None, "INFRA", [], "Master checkpoint, README, SM progress/status edited in place.", "CCDR_MASTER_CHECKPOINT.md etc."),
    (3469, PI, None, "INFRA", [], "SESSION72_REPORT_T3301_PLUS.md and SESSION72_HANDOFF.md written.", "SESSION72_*.md"),
    (3470, PI, None, "INFRA", [], "git diff --check clean; commit with range, results, op count; next pointer T3471.", "git log"),
]


def titles():
    p = ROOT / "docs/audit/SESSION72_PROMPT_T3301-T3470.md"; out = {}
    if p.exists():
        for m in re.finditer(r"^\*\*T(\d{4})\.\*\*\s*(.+)$", p.read_text(encoding="utf-8"), re.M):
            t = re.sub(r"[`*]", "", m.group(2)); t = re.split(r"(?<=[a-z0-9)])[.:](\s|$)", t)[0]; out[int(m.group(1))] = t[:140]
    return out


PATH_EXPLICIT = {"T3399": "P7", "T3400": "P7"}   # Session 73 T3476: reduction-residual links are P7 tasks


def path_fix(task, title, path):
    if task in PATH_EXPLICIT: return PATH_EXPLICIT[task]
    ks = set(re.findall(r"\bP([1-9])\b", title))
    return "P" + ks.pop() if len(ks) == 1 else path


def records(verify=None, focused=None, compile_meta=None, stack=None):
    T = titles(); out = []
    for t, s, sub, path, struct, res, ev in R:
        r = {"task": "T%d" % t, "title": T.get(t, ""), "status": s, "path": path, "struct": struct, "result": res, "evidence": ev}
        if s == "NO_GO": r["sub_label"] = sub
        r["path"] = path_fix(r["task"], r["title"], r["path"])   # Session 73 T3476 (audit F11): path tag follows the task's path keyword
        if t == 3464 and compile_meta: r["result"] = "One official offline compile: exit %s, %s s." % (compile_meta.get("exit"), compile_meta.get("elapsed_s"))
        if t == 3465 and focused: r["result"] = "Single focused Maven invocation: %s." % focused
        if t == 3466 and verify: r["result"] = "verify_session72.py run once: %s." % verify
        if t == 3305 and stack: r["result"] = "P1 stack run standalone: %s." % stack
        for k, txt in ((3464, compile_meta and str(compile_meta.get("exit"))), (3465, focused), (3466, verify), (3305, stack)):
            if t == k and txt and not (txt == "0" or txt.upper().startswith("PASS")): r["status"] = PP
        out.append(r)
    return out


def check(recs):
    ts = [int(r["task"][1:]) for r in recs]
    assert ts == list(range(3301, 3471)), "tasks must be T3301..T3470 exactly once"
    for r in recs:
        assert r["status"] in STATUSES, r
        assert r["path"] in PATHS, r
        if r["status"] == "NO_GO": assert r.get("sub_label") in NO_GO_SUBLABELS, r
        assert all(x in ["S%d" % i for i in range(1, 12)] for x in r["struct"]), r
    return True


if __name__ == "__main__":
    rs = records(); check(rs)
    from collections import Counter
    print(len(rs), Counter(r["status"] for r in rs)); print(rs[0]["title"]); print(rs[100]["title"])
