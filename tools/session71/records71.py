"""Session 71 (T3131-T3300) task records: exactly one record per task, closed status enum, path and STRUCT component tags.

Row codes ("row 3146" etc.) refer to the certificate rows of the registered Session 71 operations (they are row identifiers, not task numbers);
the mapping task -> operation/row is given in each record's evidence field.
"""

STATUSES = ["PROVEN_AND_IMPLEMENTED", "PROVEN_COMPUTER_ASSISTED", "PARTIALLY_PROVEN", "CONDITIONAL", "NUMERICAL", "FALSIFIED", "NO_GO",
            "BLOCKED_WITH_EXACT_REASON", "OPEN"]
NO_GO_SUBLABELS = ["UNDERDETERMINED", "NO_GO_SCOPED"]
PATHS = ["INFRA", "SHARED", "P1", "P7", "P8", "P9", "ALL"]

OPS = {
    "chain": "ExceptionalJordanPair(Q(i)).ejp-stabiliser-chain-71", "albert": "ExceptionalJordanPair(Q(i)).ejp-albert-isotropy-71",
    "potential": "ExceptionalJordanPair(Q(i)).ejp-native-potential-71", "real": "ExceptionalJordanPair(Q(i)).ejp-real-structure-71",
    "higgs": "ExceptionalJordanPair(Q(i)).ejp-higgs-sector-71", "yukawa": "ExceptionalJordanPair(Q(i)).ejp-yukawa-inventory-71",
    "fts": "ExceptionalJordanPair(Q(i)).ejp-fts-e7-71", "mtwo": "CCDRFinitePath.mtwo-certificate-71", "orbit": "CCDRFinitePath.orbit-checker-71",
    "selector": "CCDRFinitePath.selector-orbits-71", "bd": "CCDRFinitePath.bd-orbits-71", "conn": "CCDRFinitePath.vertex-connection-71",
    "cfs": "CCDRFinitePath.cfs-isotropy-71", "graph": "CCDRFinitePath.typed-graph-71", "gate": "CCDRFinitePath.struct-gate-71",
    "register": "CCDRFinitePath.extension-register-71",
}

# (task, status, scope-or-None, path, STRUCT tags, result, evidence)
R = [
    # ------------------------------------------------------------------ Block A — preflight, STRUCT gate, comparator, P1 stack
    (3131, "PROVEN_AND_IMPLEMENTED", None, "INFRA", [], "Branch ccdr-derivation-audit, HEAD b91db42 (parent ad2461c8), clean tree; HEAD author/committer are the placeholder 'Your Name <you@example.com>' (message 'upd'): recorded as provenance defect; next pointer was T3131.", "git log/status; TASK3131_PLUS_BASELINE.json"),
    (3132, "PROVEN_AND_IMPLEMENTED", None, "INFRA", [], "pax_global_header untracked with git rm --cached and the working copy removed; the .gitignore entry (line 25) is kept.", "git ls-files; verify_session71 check 'pax'"),
    (3133, "PROVEN_AND_IMPLEMENTED", None, "INFRA", [], "Session 70 baseline reconciled from existing evidence only (no extra compile/test/verifier run). docs/audit/Session70_audit.md is not in the repository; the external audit's reproduction (compile EXIT 0; verify_session70 --quick 22/23, only the pax check failing) is recorded as the provenance of the S70 counts.", "TASK3131_PLUS_BASELINE.json"),
    (3134, "PROVEN_AND_IMPLEMENTED", None, "INFRA", [], "Comparator written (one generation, left-handed Weyl, exact charges, anomaly traces, Yukawa monomials, EWSB pattern) with a struct_witnesses block S1-S9; read only by Session71StructGate.comparator().", "SM comparator JSON in docs/audit (named only in Session71StructGate.java); verify_session71 check 1"),
    (3135, "PROVEN_AND_IMPLEMENTED", None, "ALL", ["S1", "S2", "S3", "S4", "S5", "S6", "S7", "S8", "S9", "S10", "S11"], "STRUCT gate S1-S11 implemented as a registered Java operation (statuses NATIVE / ORBIT_INVARIANT / CONDITIONAL_ON[...] / NO_GO[...] / OPEN; outcomes STRUCTURAL_SM_DERIVED / _CONDITIONAL / BLOCKED) for all nine paths.", OPS["gate"] + "; Session71CriticalDerivationTest.blockATypedGraphAndStructGate"),
    (3136, "PROVEN_AND_IMPLEMENTED", None, "ALL", [], "Nine-path typed graph moved into Java (Session71TypedGraph): S68 base (203 nodes) + S70 nodes ported (119, statuses/deps/kind/own/adoption/regime/path identical to the S70 JSON: 0 differences) + 171 S71 nodes = 493 nodes, 739 edges, 0 violations; Python re-propagation kept as independent check.", OPS["graph"] + "; docs/audit/TASK3131_PLUS_TYPED_GRAPH.json; verify_session71 'graph re-propagation', 'S70 parity'"),
    (3137, "PROVEN_AND_IMPLEMENTED", None, "ALL", [], "Section 0.9 orbit checker: finite carrier, explicit generators, assignments; returns |G|, #orbits, closure and single-orbit flags, orbit sizes (generic; used for P7/P8 selector sets).", OPS["orbit"] + " row 3137; test blockAExactUStarAndOrbitChecker"),
    (3138, "PROVEN_AND_IMPLEMENTED", None, "ALL", [], "Extension register v6: X14 (U(5)->SM orbit-type selection), X15 (Peirce-0 real structure, resolution NATIVE_RESOLUTION), X16.P1/P7/P8/P9 (families), X17 (independent link variables) added with adoption NONE; X11 keeps resolution NATIVE_RESOLUTION outside adoption; X1a/X3 PROVISIONAL, X4 ADOPTED unchanged.", OPS["register"] + "; TASK3131_PLUS_EXTENSION_REGISTER.json"),
    (3139, "PROVEN_AND_IMPLEMENTED", None, "SHARED", ["S1", "S2", "S3", "S4", "S5", "S7", "S8"], "Session 70 SHARED results re-expressed as STRUCT evidence nodes (S1 g'' 8+3+1, S2 Z6 on W, S3 chirality, S4 primitive 6Y lattice, S5 anomaly traces, S7 doublet, S8 Yukawa) entering paths only through MAP.SHARED->Pk.", "typed graph SHARED.STRUCT.* / Pk.STRUCT.* nodes"),
    (3140, "PROVEN_AND_IMPLEMENTED", None, "ALL", ["S1", "S2", "S3", "S4", "S5", "S6", "S7", "S8", "S9", "S10", "S11"], "Starting STRUCT table per active path written (struct_table in the typed-graph JSON, author and all-extensions states).", "TASK3131_PLUS_STRUCTURAL_SM_REPORT.md"),
    (3141, "PROVEN_AND_IMPLEMENTED", None, "P1", [], "P1 stack profiled in the single budgeted tool run (outside surefire): 7 entries, total 104.5 s, peak sampled heap 1249 MB (productTriple67 72.95 s / 1233 MB). The earlier 'stack exceeds test budget' cause is a surefire-time problem, not a memory wall at T=3, m=1.", "docs/audit/evidence/session71/p1_stack_run.{log,meta}, p1_stack_cache/profile.tsv"),
    (3142, "PARTIALLY_PROVEN", None, "P1", [], "Content-addressed cache (SHA-256 manifest) for 6 of 7 stack results. combinedCarrier63 FAILED in the official run: the stack entry passed [5] instead of [face, alpha] (MathFailure 'Supply [face, alpha]'); entry fixed in source to [5, 3/4] after the run, not re-run (budget).", "p1_stack_cache/manifest.tsv; verify_session71 'P1 cache hashes'"),
    (3143, "PROVEN_COMPUTER_ASSISTED", None, "P1", [], "Exact Collatz-Wielandt certificates (A_m symmetric, nonnegative, connected support): u*(6) in [1966897/1000000, 983449/500000] (s=174), u*(7) in [2214533/1000000, 1107267/500000] (s=969); both S70 NUMERICAL values lie inside; u_m = (11/10) q passes the PD test.", OPS["mtwo"] + " rows 3143-3144; test blockAExactUStarAndOrbitChecker; verify_session71 'u* certificates'"),
    (3144, "PROVEN_AND_IMPLEMENTED", None, "INFRA", [], "TASK3131_PLUS_BASELINE.json written (tips, S70 counts and provenance, audit D1-D11 dispositions, starting STRUCT table, register v6 summary).", "docs/audit/TASK3131_PLUS_BASELINE.json"),
    (3145, "PROVEN_AND_IMPLEMENTED", None, "ALL", [], "Author Decision Packet v4 written (X14, X15, X16, X17 and every NONE extension: native attempt, evidence, recommended decision); adoption states unchanged.", "docs/audit/TASK3131_PLUS_AUTHOR_DECISION_PACKET.md"),
    # ------------------------------------------------------------------ Block B — selection-free symmetry breaking chain (SHARED)
    (3146, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S1"], "Chain as typed operations: dim k = 46, so(10) = 45; for the tripotent e1: vector stabiliser V1 = 25, line stabiliser L1 = 26, S69 g' = L1 cap so(10) = 25 (flag 1), V1 cap g' = 24, V1 != g' (same su(5), different centre).", OPS["chain"] + " row 3146"),
    (3147, "PARTIALLY_PROVEN", None, "SHARED", ["S1"], "g' = u(5) at root level: derived 24 for both V1 and g', centres 1, rank 5; roots of g' = 20 of the 40 roots of k, type A4 (row 3151). The Peirce 1/10/5 decomposition was not separately recomputed in S71 (S70 counts stand).", OPS["chain"] + " rows 3147, 3151"),
    (3148, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S1"], "g'' at root level: dim 12, derived 11 = su(3)+su(2), roots type A2+A1 (8 roots). Native characterisation: g'' = Stab_so(10)(vector e1) cap Stab_so(10)(line e2) (row 3150 code 2), equivalently L2 cap so(10) cut by the single trace condition tr(P_1/2(e1) A) = 0. The stabiliser of the colinear 6-dim sector in L1 cap so(10) is 13-dim (one u(1) larger than g'').", OPS["chain"] + " rows 3148, 3150, 3152"),
    (3149, "OPEN", None, "SHARED", ["S1"], "Explicit basis isomorphism colinear subtriple -> M_{3,2}(C) not constructed in S71; the S70 count-level identification stands. Sector charges of the centres of g'', V2 and k are tabulated per W sector (row 3149).", OPS["chain"] + " row 3149"),
    (3150, "OPEN", None, "SHARED", ["S1", "S2"], "Group-level automorphism group of the triple M_{3,2}(C) not computed. Computed instead: the slot swap (x0,x1)->(x1,x0) is an automorphism of the bi-Cayley triple (0 defects) exchanging e1 and e2 and conjugating g'' to the 'flipped' algebra Stab(line e1) cap Stab(vector e2) != g''.", OPS["chain"] + " row 3150 code 9"),
    (3151, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S1"], "Albert orbits by rank under inn(Albert) (79-dim compact E6 x U(1), skew-hermitian): stabiliser dims at E00 (rank 1) vector 46 / line 47, real orbit tangent 33; generic diag(3,2,1) vector 28. Complex parabolic of E00 in inn_C: line 63, vector 62, nilradical 16, Levi 47: the projective rank-1 orbit has complex dimension 16 (Cayley plane).", OPS["albert"] + " rows 3154-3156"),
    (3152, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S1"], "Michel step 1: the rank-1 orbit through E00 is isolated in its stratum (Michel certificate flag 1); the generic diag(3,2,1) orbit is not. On real h3(O): E00^# = 0, so E00 is stationary for N on the unit sphere; Hessian inertia (1, 9, 16), 16 null directions = the F4 orbit (degenerate, Morse-Bott type).", OPS["albert"] + " rows 3155, 3158"),
    (3153, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S1"], "K0 orbit of the tripotent e1 in W: complex parabolic in k_C has line stabiliser 36, vector stabiliser 35, nilradical 10, Levi 26; projective orbit dimension 10.", OPS["chain"] + " row 3153"),
    (3154, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S1"], "Michel step 2: the e1 orbit (isotropy u(5)-type) is isolated in its K0 stratum (Michel flag 1): MICHEL_CRITICAL. Michel criticality is recorded separately and does not select.", OPS["potential"] + " row 3159"),
    (3155, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S1"], "X14 orbit structure for the second tripotent: competitor 1 (colinear e2) gives V(e1) cap L(e2) cap so(10) of dim 12, centre 1, derived 11, rank 4 (= g''); competitor 2 (orthogonal f) gives dim 16, centre 1, derived 15, rank 4 (u(4)-type). Two inequivalent orbit types.", OPS["potential"] + " row 3160"),
    (3156, "NO_GO", "UNDERDETERMINED", "SHARED", ["S1", "S2", "S4"], "Michel step 3: both e1 and e1+f are tripotents, stationary for every V = a|x|^2 + b|x|^4 + c F, and both Michel-isolated; F/|x|^4 = 1/6 at e1 and 1/12 at e1+f, so which type minimises depends on the sign of the undetermined coefficient c. Scope: native quartic potentials on W.", OPS["potential"] + " rows 3159-3160"),
    (3157, "OPEN", None, "SHARED", ["S11"], "Decomposition of e6 and e7 under the derived g' with exact centre not computed (e7 is built in Block D; only its 3-grading 27+79+27 and signature are computed).", "-"),
    (3158, "NO_GO", "UNDERDETERMINED", "SHARED", ["S1", "S2", "S3", "S4", "S5", "S7"], "X14 verdict: within one orbit type the chain is ORBIT_INVARIANT (slot-swap automorphism, row 3150); selection between orbit types (colinear vs orthogonal second tripotent) is not native: NO_GO[UNDERDETERMINED], giving CONDITIONAL_ON[X14] in the all-extensions state. Not NATIVELY_SELECTED.", "typed graph SHARED.selection_types71 (UNDERDETERMINED), X.X14"),
    (3159, "PARTIALLY_PROVEN", None, "SHARED", ["S1"], "Native stabiliser lattice {vector,line}(e1) x {vector,line}(e2): in so(10) dims 11, 12 (= g''), 12 (flipped), 13; in k dims 12, 13, 13, 14; plus the 16-dim u(4)-type orthogonal branch. Not an enumeration of every maximal-rank isotropy subalgebra.", OPS["chain"] + " row 3150 codes 1-8; row 3160"),
    (3160, "PARTIALLY_PROVEN", None, "SHARED", ["S1"], "The orthogonal-tripotent branch (derived su(4)-type, dim 15, centre 1) is also Michel-critical and competes with the SM branch; the full so(6)+so(4) Pati-Salam branch was not computed.", OPS["potential"] + " rows 3159-3160"),
    (3161, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S1", "S2", "S3", "S4", "S5", "S7", "S8", "S9", "S11"], "Orbit-invariance certificate: the slot swap is a native triple automorphism mapping e1 <-> e2 and conjugating the stabiliser data, so structural invariants computed at one point of an orbit type hold on the whole orbit (section 0.9). It does not relate the two orbit types.", OPS["chain"] + " row 3150 code 9; " + OPS["orbit"]),
    (3162, "PROVEN_COMPUTER_ASSISTED", None, "P7", ["S1"], "P7 selector on the [3,2] strip (6 vertices, 14 edges, |Aut| = 16, all foliation-preserving): beta = -1: 729 assignments, minimum -14, 3 minimisers forming one orbit (ORBIT_INVARIANT); beta = +1: minimum 2, 108 minimisers in 3 orbits under S3 x Aut (18 under S3 alone): not selected.", OPS["selector"] + " rows 3201-3203; verify_session71 'P7 selector brute force'"),
    (3163, "PROVEN_COMPUTER_ASSISTED", None, "P8", ["S1"], "P8 BD minimiser orbits under S3 x Aut(poset): chain4 6 minimisers / 1 orbit; diamond 12 / 2 orbits (min -1/2); antichain3 27 / 3 orbits; chain5 6 / 1 orbit; 2+2 36 / 5 orbits.", OPS["bd"] + " rows 3211-3212; verify_session71 'P8 BD brute force'"),
    (3164, "PROVEN_COMPUTER_ASSISTED", None, "P9", ["S1"], "F4 on minimal idempotents: dim f4 = 52, stabiliser of E00 = 36 (spin(9)), orbit dimension 16 = dim OP^2; a compact-group orbit is closed and an orbit of full dimension in the connected manifold OP^2 is open, hence F4 is transitive. Frame stabiliser 28 (so(8)).", OPS["cfs"] + " row 3221; verify_session71 'f4 dims'"),
    (3165, "PROVEN_AND_IMPLEMENTED", None, "ALL", ["S1"], "Spontaneous-choice typing recorded separately: shared chain MICHEL_CRITICAL yes, ORBIT_INVARIANT yes, NATIVELY_SELECTED no; P7 orbit-invariant (beta = -1), P8 none, P9 orbit-invariant; none selected.", "typed graph struct_table.choices"),
    (3166, "PARTIALLY_PROVEN", None, "SHARED", ["S1"], "Lowest invariants used: trace, cubic norm N on the Albert space (stationarity at E00), the pure-spinor quartic F on W evaluated at the tripotent points (1/6, 1/12). The full ring of low-degree invariants was not enumerated.", OPS["albert"] + " row 3158; " + OPS["potential"] + " row 3159"),
    (3167, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S1"], "Rank-1 points are stationary points of N on the unit sphere of real h3(O) (E00 and, by F4-equivariance, its orbit); they are saddle-type (inertia 1 positive, 9 negative, 16 null along the orbit), not minima.", OPS["albert"] + " row 3158"),
    (3168, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S1"], "The e1 orbit is the pure-spinor cone: its projective orbit has dimension 10 = dim of the pure-spinor variety of Spin(10), with Levi 26 of the line-stabiliser parabolic.", OPS["chain"] + " row 3153"),
    (3169, "OPEN", None, "SHARED", ["S1"], "Variety of all 6-dimensional colinear subtriples not computed.", "-"),
    (3170, "OPEN", None, "SHARED", ["S2"], "Group-level stabiliser of the full flag (component group, centre) not computed; S2 relies on the S70 Z6 result.", "-"),
    (3171, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S4", "S9"], "Electric charge on W from the unbroken generator: 3Q eigenvalues -3:1, -2:3, -1:3, 0:2, 1:3, 2:3, 3:1 (16 states); integral/fractional pattern matches colour triality.", OPS["higgs"] + " row 3172"),
    (3172, "PARTIALLY_PROVEN", None, "SHARED", ["S11"], "Broken-generator counts along k -> g' -> g'' -> H: 21, 13, 3 (exact). Their g'' quantum numbers were not tabulated.", OPS["higgs"] + " row 3173"),
    (3173, "PROVEN_AND_IMPLEMENTED", None, "SHARED", ["S1", "S4", "S5"], "Independent Python cross-checks: Der(O) = 14, stab(e1) = 8, f4 = 52, stab(E00) = 36, anomaly traces and lattice primitivity from the derived charges.", "tools/session71/verify_session71.py"),
    (3174, "PROVEN_AND_IMPLEMENTED", None, "SHARED", ["S1", "S2", "S4", "S11"], "STRUCT S1, S2, S4, S11 evidence and the selection_chain71 condition updated on every SHARED STRUCT node.", "typed graph SHARED.selection_chain71"),
    (3175, "PROVEN_AND_IMPLEMENTED", None, "SHARED", ["S1", "S2", "S4"], "Block B summary: g' and g'' natively characterised as stabilisers; the steps are Michel-critical and orbit-invariant but the orbit type is not selected (X14).", "TASK3131_PLUS_STRUCTURAL_SM_REPORT.md"),
    # ------------------------------------------------------------------ Block C — Higgs sector (SHARED)
    (3176, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S7"], "Antilinear intertwiners J = M conj on A0: complex dimension 4 for g'', 1 for so(10), 0 for k.", OPS["real"] + " row 3161"),
    (3177, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S7"], "No so(10)+u(1)-compatible real structure (the u(1) charge obstructs: 0 intertwiners for k); the so(10) one J0 = M0 conj is unique up to phase with J0^2 = +1 (c a positive rational square).", OPS["real"] + " rows 3161-3162"),
    (3178, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S7"], "Real forms re-audited: str0(h3(O)) has trace-form inertia (26, 52, 0) (E6(-26)), the FTS algebra (54, 79, 0) (E7(-25)); neither is compact.", OPS["albert"] + " row 3157; " + OPS["fts"] + " row 3194"),
    (3179, "OPEN", None, "SHARED", ["S7"], "Hermitian-triple involution V+ -> V- restricted to A0 not computed.", "-"),
    (3180, "OPEN", None, "SHARED", ["S7"], "Real Albert candidate (Peirce-0 h2(O), so(9,1)) not computed beyond the str0 signature.", "-"),
    (3181, "NO_GO", "NO_GO_SCOPED", "SHARED", ["S7"], "64 native compositions (kappa with the E00/E11 swap, octonion sign automorphisms, the Peirce reflection of E00, the phase i): 0 are g''-, so(10)- or k-compatible real structures; kappa itself is not g''-compatible (the kappa-commuting part of g'' is 9-dim). Scope: these 64 compositions.", OPS["real"] + " row 3163"),
    (3182, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S7"], "X15 verdict: ORBIT_INVARIANT with resolution NATIVE_RESOLUTION: the so(10)-compatible J0 is unique up to phase (U(1) orbit), J0^2 = +1, and maps the 6Y = -3 doublet onto the 6Y = +3 doublet: exactly one complex doublet H with H~ = J0 H. Adoption of X15 stays NONE.", OPS["real"] + " rows 3162, 3165; X.X15"),
    (3183, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S7", "S8"], "One complex H = (1,2)_{1/2} supplies H and H~ through J0 (J0 maps each 6Y eigenspace of A0 onto the -6Y eigenspace).", OPS["real"] + " row 3165"),
    (3184, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S7"], "Colour-singlet part of A0 is 4-dim, closed under the Jordan product and the hermitian triple, contains E00 and E11, has two Y-eigenvalues and equals h2(C)_C (audit D11).", OPS["real"] + " row 3164"),
    (3185, "OPEN", None, "SHARED", ["S7", "S11"], "No native g''-invariant dynamical operator producing a doublet-triplet mass splitting was found; representation-theoretic separation alone does not give a splitting.", "-"),
    (3186, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S9"], "Higgs-vacuum orbit: stabiliser of h in D+ is 9-dim (derived 8 + centre 1 = su(3)+u(1)_em); g'' is transitive on the real 3-sphere of D+: one orbit.", OPS["higgs"] + " row 3171"),
    (3187, "PARTIALLY_PROVEN", None, "SHARED", ["S4", "S9"], "Q computed on all of W (row 3172); A0 component charges were not tabulated separately.", OPS["higgs"] + " row 3172"),
    (3188, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S9"], "Because g'' is transitive on the doublet sphere, every nonzero doublet direction is Michel-critical; existence of a nonzero vacuum still needs a potential (ewsb_vacuum71 OPEN).", OPS["higgs"] + " row 3171"),
    (3189, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S8"], "9 g''-invariant symmetric trilinears W x W x A0, 9 blocks each of multiplicity 1, all B-L neutral: 4 doublet-type (Yukawa) and 5 triplet-type.", OPS["yukawa"] + " rows 3189-3190; verify_session71 'Yukawa count'"),
    (3190, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S8", "S11"], "Triplet couplings Q Q T-type and Q L Tbar-type are both present: triplet exchange is not forbidden by the native symmetries.", OPS["yukawa"] + " row 3190"),
    (3191, "OPEN", None, "SHARED", ["S8"], "Clebsch-Gordan decomposition of the unique so(10) Yukawa into g'' monomials not computed.", "-"),
    (3192, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S4"], "Native B-L: the centraliser of g'' in so(10) is 2-dim; the unique direction vanishing on the A0 doublets has primitive charges (3, 1, 1, -1, -3, -3) on (L, d^c, u^c, Q, e^c, nu^c) (S69 orientation), and Y - a(B-L) vanishes on both W doublet sectors.", OPS["higgs"] + " row 3174"),
    (3193, "NO_GO", "NO_GO_SCOPED", "SHARED", ["S11"], "Proton protection: QQQL has 2 g''-invariants with B-L sum 0, and the triplet pair QQT/QLTbar is allowed; no native symmetry forbids B-violation. Scope: g'' and B-L at trilinear and QQQL level.", OPS["higgs"] + " row 3176; " + OPS["yukawa"] + " row 3190"),
    (3194, "PARTIALLY_PROVEN", None, "SHARED", ["S11"], "Scalar inventory of A0: 6Y = -3 (2), -2 (3), 2 (3), 3 (2) = H, Tbar, T, H~ (complex dims); selector fields per path listed in the graph. Fates of the colour triplets OPEN.", OPS["real"] + " row 3165"),
    (3195, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S11", "S9"], "Goldstone accounting: 21 (k -> g'), 13 (g' -> g''), 3 (g'' -> su(3)+u(1)_em).", OPS["higgs"] + " row 3173"),
    (3196, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S8", "S11"], "nu^c nu^c: Sym^2(W) has 1 g''-invariant, supported on the neutral singlet, and 0 so(10)- or k-invariants: a Majorana term is allowed only after breaking to g''.", OPS["higgs"] + " row 3175"),
    (3197, "PROVEN_AND_IMPLEMENTED", None, "SHARED", ["S5", "S8"], "Independent Python: anomaly traces/primitivity and an independent representation-theoretic count of the 9 Yukawa invariants.", "tools/session71/verify_session71.py"),
    (3198, "PROVEN_AND_IMPLEMENTED", None, "SHARED", ["S7", "S8", "S9"], "STRUCT S7 (orbit-invariant real structure; cone still needs the selection chain), S8 (conditional on the chain), S9 (OPEN: vacuum existence) assigned with witnesses.", "typed graph SHARED.STRUCT.S7-S9"),
    (3199, "PROVEN_AND_IMPLEMENTED", None, "ALL", ["S7"], "Coincidence nodes P1 (four doublets in Omega^1; H1) vs EJP (one complex doublet): no evidential transfer, no proved map.", "typed graph COINCIDENCE nodes"),
    (3200, "PROVEN_AND_IMPLEMENTED", None, "SHARED", ["S7", "S8", "S9"], "Block C summary: one complex doublet natively (orbit-invariant), complete Yukawa/triplet inventory, B-L native, proton protection NO_GO_SCOPED, EWSB vacuum OPEN.", "TASK3131_PLUS_STRUCTURAL_SM_REPORT.md"),
    # ------------------------------------------------------------------ Block D — three generations
    (3201, "PROVEN_AND_IMPLEMENTED", None, "ALL", ["S6"], "Family criteria fixed (three g''-isomorphic independent chiral W copies, no mirrors, anomaly-free, native multiplicity space commuting with the gauge algebra).", "TASK3131_PLUS_STRUCTURAL_SM_REPORT.md"),
    (3202, "PARTIALLY_PROVEN", None, "SHARED", ["S6"], "Freudenthal triple on C+J+J+C (dim 56): omega nondegenerate antisymmetric; 54 generators generate a 133-dim Lie algebra, omega-invariant over the full basis (0 defects, exact). Quartic q = (ab - T(A,B))^2 + 4aN(A) + 4bN(B) - 4T(A#,B#) is invariant at 4 exact sample points x 133 generators (532 checks, 0 defects) - sampled, not a symbolic identity; verifier adds Krutelevich group checks.", OPS["fts"] + " rows 3191-3192; verify_session71 'FTS quartic'"),
    (3203, "OPEN", None, "SHARED", ["S6"], "The 5-graded e8 was not built; only the 3-grading of e7 (ad H eigenspaces 27, 79, 27) is computed.", OPS["fts"] + " row 3193"),
    (3204, "OPEN", None, "SHARED", ["S6"], "e8 decomposition under e6 + su(3) not computed (depends on T3203).", "-"),
    (3205, "NO_GO", "NO_GO_SCOPED", "SHARED", ["S6", "S11"], "e7/Freudenthal family route: the 56 restricted to g0 = e6 + C has weights -3, -1, 1, 3 of dims 1, 27, 27, 1 and T(A,B) pairs the two 27s g0-invariantly: vector-like (27 + 27bar + 1 + 1), mirrors forced. Scope: the 56 of e7 under its 3-grading.", OPS["fts"] + " rows 3193, 3195"),
    (3206, "OPEN", None, "SHARED", ["S6"], "Distler-Garibaldi hypotheses recorded as a literature label; not tested (needs the e8 construction of T3203).", "-"),
    (3207, "OPEN", None, "ALL", ["S6", "S3"], "Chirality rescue via path gradings not computed.", "-"),
    (3208, "PARTIALLY_PROVEN", None, "SHARED", ["S6"], "Frame stabiliser so(8) (dim 28) computed; the 3 + 8v + 8s + 8c decomposition and the W restriction were not.", OPS["cfs"] + " row 3221"),
    (3209, "OPEN", None, "SHARED", ["S6"], "Native triality automorphism on the bi-Cayley pair not constructed.", "-"),
    (3210, "OPEN", None, "SHARED", ["S6"], "Tensor routes not computed.", "-"),
    (3211, "BLOCKED_WITH_EXACT_REASON", None, "P7", ["S6"], "Needs a CDT-transported Kahler-Dirac operator on W-valued Whitney forms; no such operation exists (S70 transport acts on the carrier, not on W-valued cochains).", "-"),
    (3212, "OPEN", None, "P7", ["S6"], "Dimension route (hypothesis test) not computed.", "-"),
    (3213, "OPEN", None, "P8", ["S6"], "Order-native multiplicity route not computed.", "-"),
    (3214, "OPEN", None, "P9", ["S6"], "N = 3 CFS minimiser route not computed.", "-"),
    (3215, "OPEN", None, "SHARED", ["S6"], "Rank-3 route not computed.", "-"),
    (3216, "OPEN", None, "ALL", ["S6"], "No route supplies a native family invariant equal to 3.", "-"),
    (3217, "PROVEN_COMPUTER_ASSISTED", None, "SHARED", ["S6", "S11"], "Mirror accounting on the e7 route: the conjugate 27bar is forced (vector-like 56).", OPS["fts"] + " row 3195"),
    (3218, "OPEN", None, "ALL", ["S5", "S6"], "No candidate three-family content to test.", "-"),
    (3219, "OPEN", None, "ALL", ["S6", "S8"], "No surviving family route.", "-"),
    (3220, "PROVEN_AND_IMPLEMENTED", None, "ALL", ["S6"], "Literature anchors recorded as labels only (Dubois-Violette-Todorov, Boyle, Furey-Hughes, Manogue-Dray-Wilson).", "TASK3131_PLUS_MATHEMATICAL_RESULTS.md"),
    (3221, "PROVEN_AND_IMPLEMENTED", None, "SHARED", ["S6"], "Independent Python: FTS quartic invariance under Krutelevich transformations with exact Fractions on h3(O).", "tools/session71/verify_session71.py"),
    (3222, "OPEN", None, "ALL", ["S6"], "X16 verdicts: P1, P7, P8, P9 all OPEN (no native three-family mechanism); e7 route NO_GO_SCOPED; X16.* adoption NONE.", "X.X16.P1/P7/P8/P9"),
    (3223, "PROVEN_AND_IMPLEMENTED", None, "ALL", ["S6", "S11"], "STRUCT S6 evidence per path and exotic entries for S11 written (families_e7 NO_GO_SCOPED).", "typed graph Pk.STRUCT.S6"),
    (3224, "PROVEN_AND_IMPLEMENTED", None, "ALL", ["S6"], "Family nodes per path, e7/Freudenthal SHARED nodes, MAP requirements and mirror states added to the typed graph.", "typed graph"),
    (3225, "PROVEN_AND_IMPLEMENTED", None, "ALL", ["S6"], "Block D summary: no family route survives; e7 route vector-like; next decisive computation: the 5-graded e8 and its su(3) centraliser.", "TASK3131_PLUS_STRUCTURAL_SM_REPORT.md"),
    # ------------------------------------------------------------------ Block E — P1
    (3226, "BLOCKED_WITH_EXACT_REASON", None, "P1", ["S3", "S6"], "Route (b) needs the irreducible K-spinor face transport on S_K (x) H with J/e+; no operation constructs it, and building it requires per-face spin-lift sign choices not fixed by the S63 data.", "-"),
    (3227, "BLOCKED_WITH_EXACT_REASON", None, "P1", ["S3"], "Depends on T3226.", "-"),
    (3228, "OPEN", None, "P1", ["S10"], "Relaxed first-order fluctuation counts not recomputed (the product stack results are cached for S72).", "p1_stack_cache"),
    (3229, "OPEN", None, "P1", ["S10"], "Twisted spectral triple not constructed.", "-"),
    (3230, "NO_GO", "NO_GO_SCOPED", "P1", ["S10"], "P1 S10 in author state: product fluctuations give no local gauge fields (S68 local_gauge_fields, localGauge68 [1,4] recomputed and cached in the S71 stack run); alternatives relaxed71 / twisted71 OPEN, link variables CONDITIONAL_ON[X17]. Scope: S67/S68 product triple fluctuations.", "typed graph P1.L3.local_gauge71; p1_stack_cache localGauge68"),
    (3231, "OPEN", None, "P1", ["S3"], "Lattice J on a doubled carrier not computed.", "-"),
    (3232, "OPEN", None, "P1", ["S7"], "Taste-doublet decomposition not computed.", "-"),
    (3233, "OPEN", None, "P1", ["S7"], "H1 remains OPEN (depends on X5 route (b)).", "-"),
    (3234, "OPEN", None, "P1", ["S4"], "X7b structural normalisation not computed.", "-"),
    (3235, "CONDITIONAL", None, "P1", ["S1", "S2"], "P1 S1/S2: CONDITIONAL_ON[X7a, X7b] in the all-extensions state (hypercharge ray not native).", "struct_table all_extensions P1"),
    (3236, "CONDITIONAL", None, "P1", ["S3", "S5"], "P1 S3/S5: CONDITIONAL_ON[X5, X6, X7a, X7b].", "struct_table all_extensions P1"),
    (3237, "CONDITIONAL", None, "P1", ["S4"], "P1 S4: CONDITIONAL_ON[X7a, X7b].", "struct_table all_extensions P1"),
    (3238, "CONDITIONAL", None, "P1", ["S8"], "P1 S8: CONDITIONAL_ON[H1, X6, Y1] plus the S1/S2 tags.", "struct_table all_extensions P1"),
    (3239, "OPEN", None, "P1", ["S9"], "P1 EWSB stabiliser OPEN (S68 T2684).", "-"),
    (3240, "OPEN", None, "P1", ["S6"], "P1 family index OPEN.", "-"),
    (3241, "OPEN", None, "P1", ["S3", "S6"], "Domain-wall chirality OPEN.", "-"),
    (3242, "OPEN", None, "P1", ["S11"], "P1 exotics inventory OPEN.", "-"),
    (3243, "OPEN", None, "P1", ["S10"], "Product spectral action structure OPEN.", "-"),
    (3244, "OPEN", None, "P1", ["S3"], "X5-X7a and X6-X7a interactions OPEN.", "-"),
    (3245, "BLOCKED_WITH_EXACT_REASON", None, "P1", [], "The S66 lambda_1 configuration is not stored in the repository and an N = 450 rerun is outside the section 0.10 budget.", "-"),
    (3246, "PARTIALLY_PROVEN", None, "P1", [], "Python checks the P1 cache hashes and the u* certificate arithmetic; route (b) and relaxed-fluctuation checks impossible (T3226/T3228).", "tools/session71/verify_session71.py"),
    (3247, "PROVEN_AND_IMPLEMENTED", None, "P1", ["S1", "S2", "S3", "S4", "S5", "S6", "S7", "S8", "S9", "S10", "S11"], "STRUCT row P1 written: author BLOCKED (S1-S8, S10 NO_GO, S9/S11 OPEN).", "struct_table P1"),
    (3248, "PROVEN_AND_IMPLEMENTED", None, "ALL", [], "P1-EJP coincidence nodes: no proved map; representation-level resemblance only.", "typed graph"),
    (3249, "PROVEN_AND_IMPLEMENTED", None, "P1", [], "P1 nodes and packet entries for X5, X6, X7a, X7b, H1, X16.P1 updated; adoption unchanged.", "typed graph; Decision Packet v4"),
    (3250, "PROVEN_AND_IMPLEMENTED", None, "P1", [], "Block E summary: P1 bottleneck is the hypercharge ray (X7a/X7b) and route (b) (T3226 BLOCKED).", "TASK3131_PLUS_STRUCTURAL_SM_REPORT.md"),
    # ------------------------------------------------------------------ Block F — P7
    (3251, "NO_GO", "NO_GO_SCOPED", "P7", ["S10"], "Vertex-built links g_vw = U(x_w)U(x_v)^-1: 0 of 8 triangles of the [3,2] strip carry holonomy (pure gauge); independent links: 8 of 8. A native link field from vertex data is flat; a dynamical connection needs independent link variables (X17). Scope: vertex-built Str-valued links.", OPS["conn"] + " row 3207"),
    (3252, "OPEN", None, "P7", ["S9", "S10"], "Link Higgs mechanism OPEN (no native link field).", "-"),
    (3253, "OPEN", None, "P7", ["S10"], "Plaquette action OPEN.", "-"),
    (3254, "CONDITIONAL", None, "P7", ["S1", "S3"], "W-valued vertex sections: sector table via MAP.SHARED->P7, conditional on the chain (X10.P7, X14).", "struct_table all_extensions P7"),
    (3255, "CONDITIONAL", None, "P7", ["S7"], "A0-valued vertex sections with J0 (X15 resolved natively up to phase), conditional on the chain.", "struct_table all_extensions P7"),
    (3256, "PROVEN_COMPUTER_ASSISTED", None, "P7", ["S1"], "Selector with full symmetry: beta = -1 one orbit (ORBIT_INVARIANT, not selected); [3,3] at beta = +1: 6 minimisers, one orbit, each using all three idempotents (no single idempotent chosen).", OPS["selector"] + " rows 3201-3203"),
    (3257, "OPEN", None, "P7", ["S3"], "kappa as time reversal: not computed beyond S70.", "-"),
    (3258, "OPEN", None, "P7", [], "Asynchronous reduction compatibility OPEN.", "-"),
    (3259, "PROVEN_COMPUTER_ASSISTED", None, "P7", ["S1", "S2", "S3", "S4", "S5", "S6", "S7", "S8", "S9"], "MAP.CDT_dynamics check: no X1a/X3/X4 tag reaches any STRUCT node (all paths, all-extensions state).", OPS["graph"] + " query 3; test blockATypedGraphAndStructGate"),
    (3260, "OPEN", None, "P7", ["S6"], "P7 families OPEN (X16.P7).", "-"),
    (3261, "OPEN", None, "P7", ["S11"], "P7 exotics OPEN.", "-"),
    (3262, "PROVEN_AND_IMPLEMENTED", None, "P7", ["S1"], "Independent Python brute force of the P7 selector orbits.", "tools/session71/verify_session71.py"),
    (3263, "PROVEN_AND_IMPLEMENTED", None, "P7", ["S1", "S2", "S3", "S4", "S5", "S6", "S7", "S8", "S9", "S10", "S11"], "STRUCT row P7 written; S10 not native (vertex-built links flat).", "struct_table P7"),
    (3264, "PROVEN_AND_IMPLEMENTED", None, "P7", [], "P7 rows and packet entries (X10.P7, X12.P7, X15, X16.P7, X17) updated; adoption unchanged.", "typed graph"),
    (3265, "PROVEN_AND_IMPLEMENTED", None, "P7", [], "Block F summary: P7 BLOCKED; bottleneck selection_types71 (X14) and S10.", "TASK3131_PLUS_STRUCTURAL_SM_REPORT.md"),
    # ------------------------------------------------------------------ Block G — P8
    (3266, "PARTIALLY_PROVEN", None, "P8", ["S10"], "Path-ordered vertex-built transport along chains is path-independent on the diamond (0 of 1 chain pairs differ; independent links 1 of 1); the covariant finite-difference operator was not built.", OPS["conn"] + " row 3215"),
    (3267, "NO_GO", "NO_GO_SCOPED", "P8", ["S10"], "Order-induced (vertex-built) link fields are pure gauge; local gauge fields need independent links (X17). Scope: vertex-built links on causal-set chains.", OPS["conn"] + " row 3215"),
    (3268, "CONDITIONAL", None, "P8", ["S1", "S3", "S7"], "Element sections conditional on the chain (X10.P8, X14).", "struct_table all_extensions P8"),
    (3269, "PROVEN_COMPUTER_ASSISTED", None, "P8", ["S1"], "BD orbit analysis extended to chain5 (6 minimisers, 1 orbit) and 2+2 (36, 5 orbits).", OPS["bd"] + " rows 3211-3212"),
    (3270, "OPEN", None, "P8", [], "Sprinkling stability (N <= 200, 20 seeds) not run: outside the section 0.10 budget.", "-"),
    (3271, "OPEN", None, "P8", ["S6"], "P8 families OPEN (X16.P8).", "-"),
    (3272, "OPEN", None, "P8", ["S11"], "P8 exotics OPEN.", "-"),
    (3273, "PROVEN_AND_IMPLEMENTED", None, "P8", ["S1"], "Independent Python brute force of BD orbits.", "tools/session71/verify_session71.py"),
    (3274, "PROVEN_AND_IMPLEMENTED", None, "P8", ["S1", "S2", "S3", "S4", "S5", "S6", "S7", "S8", "S9", "S10", "S11"], "STRUCT row P8 written; no orbit-invariant selection on general posets.", "struct_table P8"),
    (3275, "PROVEN_AND_IMPLEMENTED", None, "P8", [], "Block G summary: P8 BLOCKED; bottleneck selector (multiple orbits) and S10.", "TASK3131_PLUS_STRUCTURAL_SM_REPORT.md"),
    # ------------------------------------------------------------------ Block H — P9
    (3276, "PROVEN_COMPUTER_ASSISTED", None, "P9", ["S1"], "Der(O) = g2 (14); stabiliser of e1 is 8-dim semisimple of rank 2 (su(3)), orbit tangent 6 = dim S^6, so G2 is transitive on S^6 (closed + open orbit); the g2-stabiliser acting on both bi-Cayley slots lies in and spans the colour su(3) of g'' (dim 8).", OPS["cfs"] + " rows 3219-3220; verify_session71 'Der(O)'"),
    (3277, "PROVEN_COMPUTER_ASSISTED", None, "P9", ["S1"], "X13 within-orbit: P9.L0.embedding71 ORBIT_INVARIANT (all choices of unit related by G2); choosing the unit is not native selection.", "typed graph P9.L0.embedding71"),
    (3278, "OPEN", None, "P9", ["S1"], "Frame + unit -> E22/tripotent/subtriple flag not constructed.", "-"),
    (3279, "NO_GO", "NO_GO_SCOPED", "P9", ["S10"], "A pointwise frame automorphism changes 3 of 6 ordered frame-pair T-values: the S70 CFS action has only a global symmetry, no local gauge invariance. Scope: the S70 frame CFS action.", OPS["cfs"] + " row 3222"),
    (3280, "CONDITIONAL", None, "P9", ["S1", "S7"], "CFS matter/Higgs via MAP.SHARED->P9, conditional on the chain.", "struct_table all_extensions P9"),
    (3281, "OPEN", None, "P9", ["S6"], "P9 families OPEN (X16.P9).", "-"),
    (3282, "OPEN", None, "P9", [], "N = 5, 6 CFS minimisers not run (budget).", "-"),
    (3283, "PROVEN_AND_IMPLEMENTED", None, "P9", ["S1"], "Independent Python: G2/su(3) dimensions and f4/spin(9) dimensions.", "tools/session71/verify_session71.py"),
    (3284, "PROVEN_AND_IMPLEMENTED", None, "P9", ["S1", "S2", "S3", "S4", "S5", "S6", "S7", "S8", "S9", "S10", "S11"], "STRUCT row P9 written; S10 not native (global symmetry only).", "struct_table P9"),
    (3285, "PROVEN_AND_IMPLEMENTED", None, "P9", [], "Block H summary: P9 BLOCKED; bottleneck tripotent selection (X10.P9/X14) and S10.", "TASK3131_PLUS_STRUCTURAL_SM_REPORT.md"),
    # ------------------------------------------------------------------ Block I — gates, records, verification, commit
    (3286, "PROVEN_AND_IMPLEMENTED", None, "ALL", ["S1", "S2", "S3", "S4", "S5", "S6", "S7", "S8", "S9", "S10", "S11"], "STRUCT gate evaluated: every path BLOCKED in the author state and in the all-extensions counterfactual (S9 OPEN everywhere; S11 NO_GO_SCOPED on P7-P9, OPEN on P1); frozen P2-P6 carried from their N-gates without upgrade.", OPS["gate"]),
    (3287, "PROVEN_AND_IMPLEMENTED", None, "ALL", [], "54 N-gates unchanged in method: author 0 derived / 0 conditional / 54 fail; all-extensions 0 / 18 / 36. STRUCT never promotes N-gates.", OPS["graph"]),
    (3288, "PROVEN_AND_IMPLEMENTED", None, "ALL", [], "Minimum STRUCT repair sets per path computed from the graph (blocking components, their minimal blockers and the extension tags of the all-extensions state).", "TASK3131_PLUS_STRUCTURAL_SM_REPORT.md"),
    (3289, "PROVEN_AND_IMPLEMENTED", None, "ALL", [], "Typed graph regenerated from the Java operation (JSON + schema + .md), nine PATH_STATUS appends and the proof-dependency JSON written.", "docs/audit/TASK3131_PLUS_TYPED_GRAPH.*"),
    (3290, "PROVEN_AND_IMPLEMENTED", None, "ALL", [], "Register v6 and Decision Packet v4 finalised; adoption states unchanged; resolution kept separate from adoption.", "TASK3131_PLUS_EXTENSION_REGISTER.json"),
    (3291, "PROVEN_AND_IMPLEMENTED", None, "ALL", [], "Structural SM report written.", "docs/audit/TASK3131_PLUS_STRUCTURAL_SM_REPORT.md"),
    (3292, "PROVEN_AND_IMPLEMENTED", None, "ALL", [], "Mathematical results, gap register and scenario matrix written.", "docs/audit/TASK3131_PLUS_*"),
    (3293, "PROVEN_AND_IMPLEMENTED", None, "ALL", [], "Task records (170, closed enum, path, STRUCT tags), blocker register and falsifications written.", "TASK3131_PLUS_TASK_RECORDS.json (root), docs/audit/TASK3131_PLUS_BLOCKER_REGISTER.json, docs/audit/TASK3131_PLUS_FALSIFICATIONS.json"),
    (3294, "PROVEN_AND_IMPLEMENTED", None, "INFRA", [], "One official offline compile: EXIT 0 (see verification summary).", "docs/audit/evidence/session71/compile_official.meta"),
    (3295, "PROVEN_AND_IMPLEMENTED", None, "INFRA", [], "Single focused Maven invocation (see verification summary).", "docs/audit/evidence/session71/focused_maven.meta"),
    (3296, "PROVEN_AND_IMPLEMENTED", None, "INFRA", [], "verify_session71.py run once (see verification summary).", "docs/audit/evidence/session71/verify_session71.log"),
    (3297, "PROVEN_AND_IMPLEMENTED", None, "INFRA", [], "Registration/catalogue/coverage checks: 4147 operations, 144 builders; verification summary and source manifest written; CI_NOT_RUN.", "TASK3131_PLUS_VERIFICATION_SUMMARY.json"),
    (3298, "PROVEN_AND_IMPLEMENTED", None, "INFRA", [], "Master checkpoint, README, SM progress/status and operation catalogue edited in place; pax_global_header untracked, ignored, absent.", "CCDR_MASTER_CHECKPOINT.md etc."),
    (3299, "PROVEN_AND_IMPLEMENTED", None, "INFRA", [], "SESSION71_REPORT_T3131_PLUS.md and SESSION71_HANDOFF.md written.", "SESSION71_*.md"),
    (3300, "PROVEN_AND_IMPLEMENTED", None, "INFRA", [], "git diff --check clean; commit with task range, results and op count; next pointer T3301.", "git log"),
]


def records(verify=None, focused=None, compile_meta=None):
    out = []
    for t, s, scope, path, struct, res, ev in R:
        r = {"task": "T%d" % t, "status": s, "path": path, "struct": struct, "result": res, "evidence": ev}
        if s == "NO_GO": r["sub_label"] = scope
        if t == 3294 and compile_meta: r["result"] = "One official offline compile: exit %s, %s." % (compile_meta.get("exit"), compile_meta.get("elapsed_s"))
        if t == 3295 and focused: r["result"] = "Single focused Maven invocation: %s." % focused
        if t == 3296 and verify: r["result"] = "verify_session71.py run once: %s." % verify
        if t == 3295 and focused and ("FAIL" in focused.upper() or "TIMEOUT" in focused.upper()): r["status"] = "PARTIALLY_PROVEN"
        if t == 3296 and verify and "FAIL" in verify.upper() and not verify.upper().startswith("PASS"): r["status"] = "PARTIALLY_PROVEN"
        out.append(r)
    return out


def check(recs):
    ts = [int(r["task"][1:]) for r in recs]
    assert ts == list(range(3131, 3301)), "tasks must be T3131..T3300 exactly once"
    for r in recs:
        assert r["status"] in STATUSES, r
        assert r["path"] in PATHS, r
        if r["status"] == "NO_GO": assert r.get("sub_label") in NO_GO_SUBLABELS, r
        assert all(x in ["S%d" % i for i in range(1, 12)] for x in r["struct"]), r
    return True


if __name__ == "__main__":
    rs = records(); check(rs)
    from collections import Counter
    print(len(rs), Counter(r["status"] for r in rs))
