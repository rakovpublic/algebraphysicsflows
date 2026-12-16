package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 71 (T3131-T3300) nine-path typed graph with the STRUCT tier. Java is the source of truth for the node definitions (audit D10, T3136):
 * <ol>
 * <li>Session 68 base: classpath resource {@code /mathematics/session68-typed-graph.tsv} (203 nodes), read through {@link Session68TypedGraph#load()}.</li>
 * <li>Session 70 nine-path extension, ported verbatim from {@code tools/session70/write_session70.py} (119 nodes: X10-X13, P1 Block B/C/D, SHARED, COIN, MAP, P7/P8/P9
 * layers and the 18 P7-P9 N-gates). Session 68 and Session 70 nodes are not rewired: Session 71 only adds nodes, so their statuses are unchanged.</li>
 * <li>Session 71 nodes: SHARED selection-chain / Higgs / Yukawa / family evidence, per-path selectors, connections and families, X14-X17 (adoption NONE), and the STRUCT tier
 * {@code Pk.STRUCT.S1..S11} plus {@code Pk.STRUCT.GATE} on all nine paths (P2-P6 carried from their N-gates without upgrade).</li>
 * </ol>
 * Propagation is the Session 68 rule set (identical to the Python {@code prop} of Session 70). Nodes flagged {@code orbit} certify within-orbit invariance (section 0.9);
 * nodes flagged {@code michel} carry stationarity only and never feed a STRUCT component. The STRUCT vocabulary is produced by {@link Session71StructGate}, the only class
 * that reads the SM comparator.
 */
public final class Session71TypedGraph {
    public static final String[] STATUS = Session68TypedGraph.STATUS;
    static final class Node {
        String id, path, layer, regime = "FINITE_EXACT", kind = "NODE", own = "PROVED", grade, level = "A", source, op = "-", scope = "", adoption = "-", resolution = "-", witness = "-", struct = "-";
        int session; boolean orbit, michel; List<String> all = new ArrayList<>(); List<List<String>> any = new ArrayList<>(); List<String> creq = new ArrayList<>();
        Node kind(String k) { kind = k; return this; } Node own(String o) { own = o; return this; } Node reg(String r) { regime = r; return this; }
        Node all(String... d) { all.addAll(Arrays.asList(d)); return this; } Node any(String... alt) { any.add(new ArrayList<>(Arrays.asList(alt))); return this; }
        Node cont(String... c) { creq.addAll(Arrays.asList(c)); return this; } Node scope(String s) { scope = s; return this; } Node tasks(String t) { source = "Session " + session + " " + t; return this; }
        Node adopt(String a) { adoption = a; return this; } Node level(String l) { level = l; return this; } Node orbit() { orbit = true; return this; } Node michel() { michel = true; return this; }
        Node witness(String w) { witness = w; return this; } Node struct(String s) { struct = s; return this; } Node resolution(String r) { resolution = r; return this; }
    }
    final List<Node> nodes = new ArrayList<>(); final Map<String, Node> byId = new LinkedHashMap<>(); final List<String> ext = new ArrayList<>(); final List<String> violations = new ArrayList<>();
    final List<Node> pending = new ArrayList<>(); int currentSession;
    public static final String[] PATHS = {"P1", "P2", "P3", "P4", "P5", "P6", "P7", "P8", "P9"};
    public static final String[] ACTIVE = {"P1", "P7", "P8", "P9"};
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }

    // -------------------------------------------------------------------------------------------------------------------------------- construction
    Node N(String i) {
        Node n = new Node(); n.id = i; n.session = currentSession; n.source = "Session " + currentSession;
        String path = !(i.startsWith("SHARED") || i.startsWith("COIN") || i.startsWith("MAP") || i.startsWith("X.")) ? i.split("\\.")[0] : i.startsWith("SHARED") ? "SHARED" : i.startsWith("COIN") ? "COIN" : i.startsWith("MAP") ? "MAP" : "X";
        if (i.startsWith("MAP.CDT_dynamics")) path = "P7";
        if (i.startsWith("MAP.SHARED->")) path = i.substring("MAP.SHARED->".length());
        n.path = path; pending.add(n); return n;
    }
    void flush() {
        for (Node n : pending) {
            String[] parts = n.id.split("\\.");
            boolean layered = (n.path.equals("P1") || n.path.equals("P7") || n.path.equals("P8") || n.path.equals("P9")) && parts.length > 2 && !n.id.startsWith("MAP.");
            n.layer = layered ? parts[1] : n.kind; n.grade = n.own.equals("PROVED") ? "EXACT" : n.own;
            if (byId.containsKey(n.id)) throw MathFailure.invalid("duplicate node " + n.id);
            nodes.add(n); byId.put(n.id, n); if (n.kind.equals("EXT")) ext.add(n.id);
        }
        pending.clear();
    }
    static Session71TypedGraph build() {
        Session71TypedGraph g = new Session71TypedGraph();
        Session68TypedGraph b = Session68TypedGraph.load();
        for (Session68TypedGraph.Node m : b.nodes) { Node n = new Node(); n.id = m.id; n.path = m.path; n.regime = m.regime; n.kind = m.kind; n.own = m.own; n.level = m.level; n.adoption = m.adoption;
            n.all.addAll(m.all); for (List<String> a : m.any) n.any.add(new ArrayList<>(a)); n.creq.addAll(m.creq); n.session = 68; n.layer = "-"; n.grade = n.own.equals("PROVED") ? "EXACT" : n.own; n.source = "Session 68 resource";
            g.nodes.add(n); g.byId.put(n.id, n); if (n.kind.equals("EXT")) g.ext.add(n.id); }
        g.currentSession = 70; g.session70(); g.flush();
        g.currentSession = 71; g.session71(); g.flush();
        g.validate(); return g;
    }

    /** Port of tools/session70/write_session70.py lines 25-107 (Session 70 nine-path extension). */
    void session70() {
        for (String k : new String[]{"P7", "P8", "P9"}) N("X.X10." + k).kind("EXT").own("INPUT").reg("SCENARIO").scope("tripotent/frame selection on " + k).tasks("T2969").adopt("NONE").level("X");
        N("X.X11").kind("EXT").own("INPUT").reg("SCENARIO").scope("charge lattice / hypercharge normalisation (resolved natively: Z6, T3044; kept for audit)").tasks("T2969, T3044").adopt("NONE").level("X").resolution("NATIVE_RESOLUTION");
        for (String k : new String[]{"P7", "P8", "P9"}) N("X.X12." + k).kind("EXT").own("INPUT").reg("SCENARIO").scope("SpatialDimensionBridge on " + k).tasks("T2969").adopt("NONE").level("X");
        N("X.X13").kind("EXT").own("INPUT").reg("SCENARIO").scope("H3(C) -> H3(O) embedding unit (P9)").tasks("T2969, T3109").adopt("NONE").level("X");
        N("P1.L0.coupling_dictionary").all("P1.L0.ensemble_stacked", "P1.L0.action_map").scope("W = (zu)^-20 Q(I + u^-3 A)Q").tasks("T2976-T2977");
        N("P1.L0.m2_compatibility_finite").all("P1.L0.coupling_dictionary", "P1.L0.m1rep_positivity_finite").scope("x = 1/4, u = 1.1 q_m, m <= 5 exact").tasks("T2978");
        N("P1.L0.m2_trajectory_m67").own("NUMERICAL").reg("NUMERICAL_FINITE").scope("u*(6), u*(7) numerical").tasks("T2980");
        N("P1.L0.entropy_window").all("P1.L0.ensemble_stacked").scope("mu in [10000/5189, 256/27]").tasks("T2981-T2982");
        N("P1.L0.sector_parity").own("NO_GO_SCOPED").scope("no diagonal symmetry quotient removes the negative mode, m <= 6").tasks("T2983");
        N("P1.L0.delta_inertia").own("NO_GO_SCOPED").scope("Delta acts by congruence on layered transfers").tasks("T2984");
        N("P1.L2.product_ko_value").all("P1.L2.product_ko").reg("ALGEBRAIC").scope("KO 2 mod 8, signs (-,+,-)").tasks("T3012");
        N("P1.L5.commutant_flux_anomaly").own("NO_GO_SCOPED").scope("no uniform anomaly-free commutant U(1) flux").tasks("T3026");
        String[][] shared = {{"global_form", "PROVED", "(Spin(10) x U(1))/Z4", "T3041-T3043"}, {"z6_native", "PROVED", "kernel Z6 from the weight lattice", "T3044"},
            {"subtriple_m32", "PROVED", "colinear subtriple = M_{3,2}(C)", "T3045-T3046"}, {"peirce0_higgs", "PROVED", "Peirce-0 = 10 = H + H~ + T + Tbar", "T3047, T3050"},
            {"real_form_native", "UNDERDETERMINED", "native kappa not g''-compatible on A0", "T3048"}, {"doublet_triplet", "OPEN", "doublet-triplet splitting", "T3049"},
            {"chirality", "PROVED", "W complex (Hom(W,W*) = 1)", "T3051"}, {"structure_group", "PROVED", "structure-group covariance", "T3053"},
            {"freudenthal", "OPEN", "56-dim FTS", "T3054"}, {"yukawa_so10", "PROVED", "unique so(10) Yukawa", "T3060"},
            {"families_native", "NO_GO_SCOPED", "no three g''-isomorphic copies in the frame", "T3058"}};
        for (String[] s : shared) N("SHARED." + s[0]).own(s[1]).reg("ALGEBRAIC").scope(s[2]).tasks(s[3]);
        N("SHARED.anomaly_free").all("SHARED.chirality").reg("ALGEBRAIC").scope("Tr Y = Tr Y^3 = mixed = 0, Witten even").tasks("T3052");
        N("COIN.sector_table").kind("COINCIDENCE").all("SHARED.chirality", "P1.L2.internal_carrier").reg("ALGEBRAIC").scope("16 = one SM generation + nu^c in both P1 and EJP").tasks("T3064").level("none");
        N("COIN.higgs_doublets").kind("COINCIDENCE").all("SHARED.peirce0_higgs", "P1.L4.higgs_fluctuations").reg("ALGEBRAIC").scope("Higgs doublets in Peirce-0 and in Omega^1").tasks("T3064").level("none");
        N("MAP.CDT_dynamics->P7").kind("MAP").all("P1.L0.action_map", "X.X1a", "X.X3", "X.X4").scope("imports the CDT ensemble only (no D0, Y, Majorana)").tasks("T3070");
        String[][] spec = {{"P7", "Wilson plaquette action", "T3072-T3075", "T3067-T3068", "T3077", "T3066"}, {"P8", "BD-type action", "T3093", "T3087-T3089", "T3096", "T3086"},
            {"P9", "CFS-type spectral action", "T3108", "T3103-T3105", "T3111", "T3101"}};
        for (String[] s : spec) { String k = s[0];
            N(k + ".L0.carrier").scope("Albert-pair fibre / H3(O) carrier").tasks(s[5]);
            N(k + ".L1.transport").all(k + ".L0.carrier").scope(!k.equals("P9") ? "structure-group transport (per link)" : "F4-invariant spectral data").tasks(s[3]);
            N(k + ".L1.gauge_covariance").all(k + ".L1.transport").scope("holonomy covariance / invariance").tasks(s[3]);
            N(k + ".L0.action").all(k + ".L0.carrier").scope(s[1]).tasks(s[3]);
            N(k + ".L2.selector_native").own("UNDERDETERMINED").scope("F4/S3-degenerate minimisers").tasks(s[2]);
            N(k + ".L2.selector").all(k + ".L0.action").any(k + ".L2.selector_native").any("X.X10." + k).scope("selected tripotent").tasks(s[2]);
            N(k + ".L2.spatial_native").own("UNDERDETERMINED").scope("no natural spatial map").tasks(s[4]);
            N(k + ".L2.spatial").any(k + ".L2.spatial_native").any("X.X12." + k).scope("SpatialDimensionBridge").tasks(s[4]);
            List<String> car = new ArrayList<>(Collections.singletonList(k + ".L0.carrier")); if (k.equals("P9")) car.add("P9.L0.embedding");
            List<String> mw = new ArrayList<>(car); mw.addAll(Arrays.asList(k + ".L2.selector", k + ".L1.transport", "SHARED.chirality"));
            N(k + ".L3.matter_W").all(mw.toArray(new String[0])).scope("W at a selected vertex").tasks("T3081");
            N(k + ".L3.anomaly_free").all(k + ".L3.matter_W", "SHARED.anomaly_free").scope("anomaly-free W").tasks("T3117");
            N(k + ".L3.gauge_local").all(k + ".L1.gauge_covariance", k + ".L2.selector", "SHARED.global_form").scope("g'' local gauge via stabiliser").tasks("T3081");
            List<String> hg = new ArrayList<>(car); hg.addAll(Arrays.asList(k + ".L2.selector", "SHARED.peirce0_higgs"));
            N(k + ".L4.higgs").all(hg.toArray(new String[0])).scope("Peirce-0 Higgs carrier").tasks("T3082");
            N(k + ".L4.one_doublet").all(k + ".L4.higgs", "SHARED.real_form_native", "SHARED.doublet_triplet").scope("one real doublet, split from triplets").tasks("T3048-T3049");
            N(k + ".L4.ewsb").own("OPEN").scope("EWSB").tasks("-");
            N(k + ".L5.families").any("SHARED.families_native").scope("three families").tasks("T3058");
            N(k + ".L6.yukawa").all(k + ".L3.matter_W", k + ".L4.higgs", "SHARED.yukawa_so10").scope("Yukawa structure").tasks("T3059-T3060");
            N(k + ".CONT.dynamics").own("OPEN").reg("CONTINUUM").scope("continuum / dynamics").tasks("-");
            N(k + ".L6.gauge_kinetic").reg("CONTINUUM").all(k + ".L0.action", k + ".CONT.dynamics").cont(k + ".CONT.dynamics").scope("gauge kinetic term").tasks("T3069");
            Object[][] gates = {{"N1", new String[]{k + ".L3.matter_W", k + ".L3.anomaly_free"}, "chiral fermion carrier"}, {"N2", new String[]{k + ".L3.gauge_local"}, "gauge group"},
                {"N3", new String[]{k + ".L5.families", k + ".L3.matter_W"}, "three families"}, {"N4", new String[]{k + ".L4.one_doublet", k + ".L4.ewsb"}, "Higgs / EWSB"},
                {"N5", new String[]{k + ".L6.yukawa"}, "Yukawa"}, {"N6", new String[]{k + ".L6.gauge_kinetic"}, "gauge kinetic (continuum)"}};
            for (Object[] gt : gates) N(k + "." + gt[0]).kind("GATE").all((String[]) gt[1]).reg(gt[0].equals("N6") ? "CONTINUUM" : "FINITE_EXACT").scope((String) gt[2]).tasks("T3116");
            N(k + ".LEVEL_A").kind("SINK").reg("CONTINUUM").all(k + ".N1", k + ".N2", k + ".N3", k + ".N4", k + ".CONT.dynamics", k + ".L2.spatial").scope("Level A").tasks("T3116");
        }
        N("P7.L1.kappa_reversal").all("P7.L0.carrier").scope("time reversal = kappa").tasks("T3071");
        N("P7.L1.refinement_transport").all("P7.L1.transport").scope("transported refinement 0 defects").tasks("T3078");
        N("P7.L2.async_rule").all("P7.L0.carrier").scope("order-independent local rule").tasks("T3079");
        N("P7.L0.dynamics_import").all("MAP.CDT_dynamics->P7").scope("CDT ensemble on the P7 base").tasks("T3070");
        N("P8.L1.summed_operator").own("NO_GO_SCOPED").scope("multi-link sums fail").tasks("T3087");
        N("P8.L1.green_operator").own("NO_GO_SCOPED").scope("causal Green operator").tasks("T3090");
        N("P8.MAP.cst_cdt").own("UNDERDETERMINED").scope("no CST->CDT map").tasks("T3097");
        N("P8.L1.sprinkling_stats").own("NUMERICAL").reg("NUMERICAL_FINITE").scope("2D sprinklings").tasks("T3095");
        N("P9.L0.embedding_native").own("UNDERDETERMINED").scope("unit not fixed by action (G2)").tasks("T3109");
        N("P9.L0.embedding").any("P9.L0.embedding_native").any("X.X13").scope("H3(C) in H3(O)").tasks("T3109");
        N("P9.L1.euler_lagrange").all("P9.L0.action").scope("EL residual 0").tasks("T3105");
        N("P9.L2.minimisers_small").all("P9.L0.action").scope("N <= 4 exact").tasks("T3106");
        N("P9.L2.minimisers_n6").own("NUMERICAL").reg("NUMERICAL_FINITE").scope("N = 6 numerical").tasks("T3106");
        for (Node n : pending) if (n.id.equals("P7.LEVEL_A")) n.all.add("P7.L0.dynamics_import");
    }

    /** Session 71 nodes (T3131-T3300). Every STRUCT-relevant node carries its component tags in {@code struct}. */
    void session71() {
        // extension register v6 additions (adoption NONE; never changed by the session)
        N("X.X14").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2,S4").tasks("T3138, T3155-T3158")
            .scope("U(5) -> SM orbit-type selection: mixed vector/line stabiliser type V(e1) & L(e2) (including the determinant-phase / volume-form condition)");
        N("X.X15").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S7").tasks("T3138, T3176-T3182").resolution("NATIVE_RESOLUTION")
            .scope("Peirce-0 real structure (natively resolved up to the U(1)_k phase orbit: so(10)-compatible J0, J0^2 = +1; kept for audit)");
        for (String k : new String[]{"P1", "P7", "P8", "P9"}) N("X.X16." + k).kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S6").tasks("T3138, T3222").scope("three-family mechanism on " + k);
        N("X.X17").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S10").tasks("T3251, T3267, T3279").scope("candidate: independent link variables (imposed connection); not native S10");
        // ---- SHARED: Block B selection chain
        N("SHARED.stab_lattice71").reg("ALGEBRAIC").struct("S1,S2,S4").tasks("T3146-T3150").scope("vector/line stabiliser lattice: k 46, so(10) 45, V1 25, L1 26 = G1 + centre, g' = L1 & so(10) = u(5) 25; g'' = V(e1) & L(e2) & so(10) (12); VV 11, LL 13, LV conjugate (e1 <-> e2)");
        N("SHARED.roots71").reg("ALGEBRAIC").struct("S1").tasks("T3147-T3148").scope("roots: so(10) 40; u(5) type A4 (20 roots); g'' type A2+A1 (8 roots), centre 1").witness("su3:8,su2:3,u1:1");
        N("SHARED.albert_isotropy71").reg("ALGEBRAIC").orbit().struct("S1").tasks("T3151, T3153").scope("rank-1 idempotent orbit of the Albert algebra under inn(str) = 79: vector stabiliser 46 = so(10)+u(1), single orbit (within-orbit invariance)");
        N("SHARED.michel71").reg("ALGEBRAIC").michel().tasks("T3152, T3154, T3156").scope("MICHEL_CRITICAL only: E00 (46), E00+E11 (37), unit (52) isolated in their strata; diag(3,2,1) (28) not isolated. Stationarity, not selection");
        N("SHARED.selection_orbit71").reg("ALGEBRAIC").orbit().all("SHARED.stab_lattice71", "SHARED.roots71", "SHARED.albert_isotropy71").struct("S1,S2,S3,S4,S5,S7,S8,S9,S11").tasks("T3161")
            .scope("within-orbit equivariance: conjugate selections of (E22, e1, e2) give isomorphic stabilisers, sector tables, charges and invariants");
        N("SHARED.selection_types71").own("UNDERDETERMINED").reg("ALGEBRAIC").struct("S1,S2,S4").tasks("T3155-T3160")
            .scope("orbit-type selection not native: rank-1/2/3 idempotent orbits all Michel-critical; colinear (g'' 12) and orthogonal (16) tripotent pairs both stationary for the native quartic; VV 11 / LL 13 competitors");
        N("SHARED.selection_chain71").reg("ALGEBRAIC").all("SHARED.selection_orbit71").any("SHARED.selection_types71").any("X.X14").struct("S1,S2,S3,S4,S5,S7,S8,S9").tasks("T3158, T3174")
            .scope("E6 -> so(10)+u(1) -> u(5) -> g'': ORBIT_INVARIANT within orbits; orbit-type selection NO_GO[UNDERDETERMINED] natively, CONDITIONAL_ON[X14] otherwise");
        N("SHARED.parabolic71").reg("ALGEBRAIC").tasks("T3153, T3157").scope("stabiliser of the e1 line: parabolic 36 = Levi 26 + nilradical 10; Albert: 63 = Levi 47 + 16");
        N("SHARED.real_forms71").reg("ALGEBRAIC").tasks("T3178").scope("Der h3(O) = f4 compact (52, negative definite); str0 = e6(-26) (inertia 26/52); FTS automorphisms e7(-25)");
        N("SHARED.potential_native71").own("UNDERDETERMINED").reg("ALGEBRAIC").tasks("T3166-T3167").scope("cubic norm: rank-1 point is a degenerate saddle (inertia 1/9/16); native quartic on W stationary on colinear and orthogonal pairs alike");
        N("SHARED.charges71").reg("ALGEBRAIC").all("SHARED.stab_lattice71").struct("S4").tasks("T3171, T3187").scope("centre of g'' acts on the six W sectors with primitive charges (3,-2,4,-1,-6,0) = -6Y; 3Q spectrum on W: -3:1,-2:3,-1:3,0:2,1:3,2:3,3:1").witness("6Y:primitive");
        N("SHARED.goldstone71").reg("ALGEBRAIC").struct("S11").tasks("T3172, T3195").scope("broken generators 46-25 = 21, 25-12 = 13, 12-9 = 3 (exact stabilisers)");
        // ---- SHARED: Block C Higgs sector
        N("SHARED.real_structure71").reg("ALGEBRAIC").orbit().struct("S7").tasks("T3176-T3182").scope("so(10)-compatible antilinear J0 on A0 unique up to phase, J0^2 = +1, J0 Y = -Y J0; no k-compatible J; native kappa compositions 0/64 g''-compatible");
        N("SHARED.colour_singlet71").reg("ALGEBRAIC").struct("S7").tasks("T3184").scope("colour singlets of A0 = 4-dim Jordan subalgebra (h2(C) type) containing E00, E11, 6Y = +-3 (the doublets)");
        N("SHARED.higgs_orbit71").reg("ALGEBRAIC").struct("S9").tasks("T3186-T3188").scope("nonzero doublet: stabiliser in g'' 9 = su(3)_c + u(1)_em, g'' transitive on the unit sphere S^3 (conditional on an assumed vev)").witness("su3+u1em:9");
        N("SHARED.ewsb_vacuum71").own("OPEN").reg("ALGEBRAIC").struct("S9").tasks("T3188").scope("no native mechanism shown to select a nonzero doublet vev over the origin");
        N("SHARED.bl71").reg("ALGEBRAIC").struct("S8").tasks("T3192").scope("B-L = unique so(10)-centraliser element of g'' vanishing on the A0 doublets; primitive charges (3,1,1,-1,-3,-3) = -3(B-L); Y in span(T3R, B-L)");
        N("SHARED.yukawa_inventory71").reg("ALGEBRAIC").all("SHARED.yukawa_so10").struct("S8").tasks("T3189-T3191").scope("9 g''-invariant trilinears = 4 doublet (Q H u^c, Q H~ d^c, L H~ e^c, L H nu^c) + 5 triplet (QQT, QL Tbar, u^c e^c T, u^c d^c Tbar, nu^c d^c T), multiplicity 1 each, all B-L neutral").witness("QHu^c,QH~d^c,LH~e^c,LHnu^c");
        N("SHARED.proton_protection71").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S11").tasks("T3190, T3193").scope("no native symmetry tested (B-L, g'') forbids the QQT + QL Tbar pair: T-mediated baryon violation unprotected at trilinear level");
        N("SHARED.majorana71").reg("ALGEBRAIC").struct("S11").tasks("T3196").scope("Sym^2 W invariants: g'' 1 (nu^c nu^c), so(10) 0, k 0");
        N("SHARED.qqql71").reg("ALGEBRAIC").struct("S11").tasks("T3193").scope("Q Q Q L: 2 g''-invariants, B-L neutral");
        N("SHARED.colour_g2_71").reg("ALGEBRAIC").orbit().struct("S1").tasks("T3276-T3277").scope("G2 = Der(O) 14, stabiliser of e1 = su(3) (8), orbit S^6 (tangent 6); its diagonal action equals the colour su(3) of g''");
        N("SHARED.exotics71").own("OPEN").reg("ALGEBRAIC").struct("S11").tasks("T3194, T3217").scope("exotic inventory: colour triplets T, Tbar (fate unexplained), selector/Peirce-1 scalars, broken generators typed; no native mass mechanism");
        // ---- SHARED: Block D families
        N("SHARED.fts_e7").reg("ALGEBRAIC").struct("S6").tasks("T3202").scope("Freudenthal triple on C + J + J + C (56): symplectic form, quartic q, Lie algebra of 54 generators closing to dim 133 = e7, real form e7(-25)");
        N("SHARED.families_e7").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6,S11").tasks("T3205, T3217").scope("56 = 1 + 27 + 27bar + 1 is vector-like under e6: the FTS route forces mirror partners (scoped to the FTS/e7 route)");
        N("SHARED.e8_jacobi").own("OPEN").reg("ALGEBRAIC").struct("S6").tasks("T3203-T3204").scope("5-graded e8 from the FTS: Jacobi identity not computed");
        N("SHARED.triality71").own("OPEN").reg("ALGEBRAIC").struct("S6").tasks("T3208-T3210").scope("so(8) triality / tensor routes for three W copies not computed");
        // ---- P1 (Block A/E)
        N("P1.L0.m2_trajectory_m67_exact71").all("P1.L0.coupling_dictionary").tasks("T3143").scope("u*(6) in [1.966897, 1.966898], u*(7) in [2.214533, 2.214534] (Collatz-Wielandt rational certificates)");
        N("P1.L0.stack_profile71").tasks("T3141-T3142").scope("P1 Dirac stack profiled and cached outside surefire (manifest with SHA-256)");
        N("P1.L2.route_b71").own("BLOCKED").tasks("T3226").scope("no operation constructs the irreducible K-spinor face transport on S_K x H with J/e+; needs per-face spin-lift signs");
        N("P1.L3.relaxed_fluct71").own("OPEN").struct("S10").tasks("T3228").scope("relaxed first-order fluctuations not computed");
        N("P1.L3.twisted71").own("OPEN").struct("S10").tasks("T3229").scope("twisted spectral triple not constructed");
        N("P1.L3.local_gauge71").any("P1.L3.local_gauge_fields").any("P1.L3.relaxed_fluct71").any("P1.L3.twisted71").any("P1.L3.link_gauge_fields", "X.X17").struct("S10").tasks("T3230").scope("native local gauge fields on P1");
        N("P1.L4.exotics71").own("OPEN").struct("S11").tasks("T3242").scope("16 Majorana blocks, Y+-neutral states, extra doublets, taste partners: fates not established");
        N("P1.L5.families71").any("P1.L5.three_families").any("X.X16.P1").struct("S6").tasks("T3240").scope("three families on P1");
        // ---- P7 / P8 / P9 (Blocks F, G, H)
        N("P7.L2.frame_orbit71").orbit().all("P7.L0.action").tasks("T3162, T3256").scope("strip selector minimisers form one S3 x Aut orbit: beta = -1 constant (all sizes tested), beta = +1 proper 3-colourings ([3,3], [4,3]); [3,2] beta = +1 has 3 orbits");
        N("P7.L2.tripotent_native71").own("UNDERDETERMINED").tasks("T3165, T3256").scope("beta sign free; the tripotent pair (e1, e2) inside W is not fixed by the CDT selector");
        N("P7.L2.selector71").all("P7.L2.frame_orbit71").any("P7.L2.tripotent_native71").any("X.X10.P7").tasks("T3256").scope("selected (E22, e1, e2) at a vertex");
        N("P8.L2.bd_orbits71").own("UNDERDETERMINED").tasks("T3163, T3269").scope("BD minimisers: chain4 1 orbit, chain5 1, diamond 2, antichain3 3, 2+2 5 orbits under S3 x Aut");
        N("P8.L2.selector71").all("P8.L0.action").any("P8.L2.bd_orbits71").any("X.X10.P8").tasks("T3269").scope("selected (E22, e1, e2) at an element");
        N("P9.L1.f4_isotropy71").orbit().all("P9.L0.action").tasks("T3164").scope("F4 (52): stabiliser of E00 36 = so(9), orbit 16 = OP^2; frame stabiliser 28 = so(8)");
        N("P9.L0.embedding71").orbit().all("SHARED.colour_g2_71").tasks("T3276-T3277").scope("unit e1 in S^6: G2-transitive, stabiliser su(3) = colour; X13 resolved within the orbit");
        N("P9.L2.tripotent_native71").own("UNDERDETERMINED").tasks("T3278").scope("a CFS frame plus a unit does not fix the tripotent pair in W");
        N("P9.L2.selector71").all("P9.L1.f4_isotropy71", "P9.L0.embedding71").any("P9.L2.tripotent_native71").any("X.X10.P9").tasks("T3278").scope("selected (E22, e1, e2)");
        N("P7.L1.vertex_connection71").own("NO_GO_SCOPED").struct("S10").tasks("T3251").scope("links built from vertex data are pure gauge: 0/8 strip triangles with holonomy (independent links: 8/8)");
        N("P8.L1.vertex_connection71").own("NO_GO_SCOPED").struct("S10").tasks("T3267").scope("order-induced links from element data are flat on the diamond (0/1 chain pairs differ; independent links 1/1)");
        N("P9.L1.local_covariance71").own("NO_GO_SCOPED").struct("S10").tasks("T3279").scope("CFS action is invariant only under global F4: a pointwise automorphism changes 3 of 6 T-values");
        for (String k : new String[]{"P7", "P8", "P9"}) {
            N(k + ".L1.local_gauge71").any(k + (k.equals("P9") ? ".L1.local_covariance71" : ".L1.vertex_connection71")).any("X.X17").struct("S10").tasks(k.equals("P7") ? "T3251" : k.equals("P8") ? "T3267" : "T3279").scope("local g'' gauge fields from path structure");
            N(k + ".L5.families71").any("SHARED.families_e7").any("X.X16." + k).struct("S6").tasks(k.equals("P7") ? "T3260" : k.equals("P8") ? "T3271" : "T3281").scope("three chiral families on " + k);
            N("MAP.SHARED->" + k).kind("MAP").all(k + ".L0.carrier", k + ".L1.transport", k + ".L2.selector71").tasks(k.equals("P7") ? "T3254" : k.equals("P8") ? "T3268" : "T3280").scope("SHARED fibre data at a selected point of the " + k + " carrier");
        }
        // ---- STRUCT tier
        for (String k : PATHS) {
            String[][] deps = structDeps(k);
            for (int s = 1; s <= 11; s++) { Node n = N(k + ".STRUCT.S" + s).kind("STRUCT").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).tasks(k.equals("P1") ? "T3247" : k.equals("P7") ? "T3263" : k.equals("P8") ? "T3274" : k.equals("P9") ? "T3284" : "T3286");
                if (deps[s - 1].length == 0) n.own("OPEN").scope("not evaluated on a frozen path (carried OPEN)"); else n.all(deps[s - 1]).scope("STRUCT S" + s + " on " + k);
                n.witness(witnessFor(k, s)); }
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT.S" + s);
            N(k + ".STRUCT.GATE").kind("STRUCT_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T3286").scope("STRUCTURAL_SM gate on " + k);
        }
    }
    static String[][] structDeps(String k) {
        if (k.equals("P1")) return new String[][]{{"P1.L2.colour", "P1.L2.weak", "P1.L3.hypercharge_ray"}, {"P1.L2.gauge_group_global"}, {"P1.L3.chiral_rep"}, {"P1.L3.hypercharge_ray"},
            {"P1.L3.anomaly_free"}, {"P1.L5.families71", "P1.L3.chiral_rep"}, {"P1.L4.one_higgs_doublet_selected"}, {"P1.L6.yukawa"}, {"P1.L4.ewsb"}, {"P1.L3.local_gauge71"}, {"P1.L4.exotics71"}};
        if (k.equals("P7") || k.equals("P8") || k.equals("P9")) { String m = "MAP.SHARED->" + k, c = "SHARED.selection_chain71";
            return new String[][]{{m, c, "SHARED.roots71"}, {m, c, "SHARED.z6_native", "SHARED.global_form"}, {m, c, "SHARED.chirality"}, {m, c, "SHARED.z6_native", "SHARED.charges71"},
                {m, c, "SHARED.anomaly_free"}, {m, k + ".L5.families71"}, {m, c, "SHARED.peirce0_higgs", "SHARED.real_structure71", "SHARED.colour_singlet71"},
                {m, c, "SHARED.yukawa_inventory71", "SHARED.bl71"}, {m, c, "SHARED.higgs_orbit71", "SHARED.ewsb_vacuum71"}, {k + ".L1.local_gauge71"},
                {m, "SHARED.exotics71", "SHARED.goldstone71", "SHARED.families_e7", "SHARED.proton_protection71"}}; }
        // frozen P2-P6: carried from the N-gates without upgrade (S10, S11 not evaluated)
        String n1 = k + ".N1", n2 = k + ".N2", n3 = k + ".N3", n4 = k + ".N4", n5 = k + ".N5";
        return new String[][]{{n2}, {n2}, {n1}, {n2}, {n1}, {n3}, {n4}, {n5}, {n4}, {}, {}};
    }
    static String witnessFor(String k, int s) {
        boolean ejp = k.equals("P7") || k.equals("P8") || k.equals("P9");
        if (!ejp && !k.equals("P1")) return "-";
        switch (s) { case 1: return "su3:8,su2:3,u1:1"; case 2: return "Z6"; case 3: return "1:0,1:6,2:-3,3:-4,3:2,6:1"; case 4: return "6Y:primitive"; case 5: return "TrY=0,TrY3=0,mixed=0,Witten=even";
            case 6: return "3"; case 7: return "(1,2)_1/2:1"; case 8: return "QHu^c,QH~d^c,LH~e^c,LHnu^c"; case 9: return "su3+u1em:9"; default: return "-"; }
    }

    List<String> deps(Node n) { List<String> d = new ArrayList<>(n.all); for (List<String> a : n.any) d.addAll(a); return d; }
    static boolean neutral(String path) { return path.equals("X") || path.equals("SHARED"); }
    void validate() {
        for (Node n : nodes) {
            for (String d : deps(n)) { Node m = byId.get(d); if (m == null) { violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 71) { boolean cross = !n.path.equals(m.path) && !neutral(n.path) && !neutral(m.path); if (cross && !n.kind.equals("MAP")) violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) violations.add("michel-feeds-struct:" + n.id);
                    if (m.session == 71 && n.session < 71) violations.add("old-node-rewired:" + n.id); } }
            if (n.kind.equals("STRUCT") && !n.own.equals("OPEN")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) violations.add("shared-without-map:" + n.id); }
            for (String c : n.creq) if (!deps(n).contains(c)) violations.add("continuum-req-not-dependency:" + n.id + "->" + c);
            if (n.session < 71) for (String d : deps(n)) { Node m = byId.get(d); if (m != null && m.session == 71) violations.add("old-node-depends-on-s71:" + n.id); }
        }
        Map<String, Integer> col = new HashMap<>(); for (Node n : nodes) if (cyc(n.id, col)) { violations.add("cycle:" + n.id); break; }
    }
    boolean cyc(String id, Map<String, Integer> col) { Integer c = col.get(id); if (c != null) return c == 1; col.put(id, 1); Node n = byId.get(id); if (n != null) for (String d : deps(n)) if (byId.containsKey(d) && cyc(d, col)) return true; col.put(id, 2); return false; }

    // -------------------------------------------------------------------------------------------------------------------------------- propagation (Session 68 rules)
    public final class Eval {
        final Set<String> E; final Map<String, Integer> st = new HashMap<>(); final Map<String, TreeSet<String>> cd = new HashMap<>();
        Eval(Set<String> E) { this.E = E; }
        public int status(String id) { Integer s = st.get(id); if (s != null) return s; Node n = byId.get(id); int v; TreeSet<String> c = new TreeSet<>();
            switch (n.own) { case "INPUT": if (E.contains(id)) { v = 1; c.add(id.substring(2) + ":" + (n.adoption.equals("NONE") ? "SCENARIO" : n.adoption)); } else v = 7; break;
                case "NUMERICAL": v = 2; break; case "FALSIFIED": v = 3; break; case "NO_GO_SCOPED": v = 4; break; case "UNDERDETERMINED": v = 5; break; case "BLOCKED": v = 6; break; case "OPEN": v = 7; break;
                case "PROVED": { int[] k = new int[1]; TreeSet<String> rc = req(n, k); if (k[0] == 2) v = 6; else if (k[0] == 1) v = 2; else if (rc.isEmpty()) v = 0; else { v = 1; c.addAll(rc); } break; }
                default: throw MathFailure.invalid("unknown own status " + n.own); }
            st.put(id, v); cd.put(id, c); return v; }
        public TreeSet<String> tags(String id) { status(id); return cd.get(id); }
        TreeSet<String> dep(Node n, String d, int[] kind) { Node m = byId.get(d); TreeSet<String> c = new TreeSet<>(); if (m == null || (n.creq.contains(d) && !m.regime.equals("CONTINUUM"))) { kind[0] = 2; return c; }
            int s = status(d); if (s == 0) kind[0] = 0; else if (s == 1) { kind[0] = 0; c.addAll(cd.get(d)); } else if (s == 2) kind[0] = 1; else kind[0] = 2; return c; }
        TreeSet<String> and(Node n, List<String> ds, int[] kind) { kind[0] = 0; TreeSet<String> c = new TreeSet<>(); for (String d : ds) { int[] k = new int[1]; c.addAll(dep(n, d, k)); kind[0] = Math.max(kind[0], k[0]); } if (kind[0] != 0) c.clear(); return c; }
        /** Index of the any_of alternative chosen (same tie-break as Session 68/70), or -1. */
        int best(Node n) { int bk = 3, bi = -1; TreeSet<String> bc = null; for (int i = 0; i < n.any.size(); i++) { int[] k = new int[1]; TreeSet<String> a = and(n, n.any.get(i), k);
                if (bc == null || k[0] < bk || (k[0] == bk && (a.size() < bc.size() || (a.size() == bc.size() && String.join(",", a).compareTo(String.join(",", bc)) < 0)))) { bk = k[0]; bc = a; bi = i; } } return bi; }
        TreeSet<String> req(Node n, int[] kind) { TreeSet<String> c = and(n, n.all, kind); if (!n.any.isEmpty()) { int bi = best(n); int[] k = new int[1]; TreeSet<String> bc = and(n, n.any.get(bi), k);
                kind[0] = Math.max(kind[0], k[0]); c.addAll(bc); if (kind[0] != 0) c.clear(); } return c; }
        int rank(String id) { int s = status(id); return s >= 3 ? 3 : s; }
        /** Holding support cone (all_of plus the chosen any_of alternative) of a DERIVED/CONDITIONAL node. */
        public Set<String> cone(String id) { Set<String> out = new LinkedHashSet<>(); Deque<String> todo = new ArrayDeque<>(Collections.singleton(id));
            while (!todo.isEmpty()) { String x = todo.pop(); if (!out.add(x)) continue; Node n = byId.get(x); if (status(x) > 1) continue; List<String> ds = new ArrayList<>(n.all); if (!n.any.isEmpty()) ds.addAll(n.any.get(best(n))); todo.addAll(ds); }
            return out; }
        /** Minimal blocking nodes (own claim not PROVED) of a failing node, choosing the smallest alternative of each any_of (Session 70 blockers()). */
        public Set<String> blockers(String id) { return blockers(id, new HashSet<>()); }
        Set<String> blockers(String id, Set<String> seen) { if (seen.contains(id)) return new TreeSet<>(); seen.add(id); Node n = byId.get(id); if (status(id) <= 1) return new TreeSet<>();
            if (!n.own.equals("PROVED")) return new TreeSet<>(Collections.singleton(id)); Set<String> out = new TreeSet<>(); for (String d : n.all) out.addAll(blockers(d, seen));
            if (!n.any.isEmpty()) { Set<String> b = null; for (List<String> alt : n.any) { Set<String> o = new TreeSet<>(); for (String d : alt) o.addAll(blockers(d, new HashSet<>(seen))); if (b == null || o.size() < b.size()) b = o; } out.addAll(b); }
            for (String c : n.creq) if (!byId.get(c).regime.equals("CONTINUUM")) out.add(c); return out; }
    }
    public Eval eval(Set<String> E) { return new Eval(E); }
    public Set<String> author() { Set<String> E = new HashSet<>(); for (String x : ext) if (!byId.get(x).adoption.equals("NONE")) E.add(x); return E; }
    public Set<String> enabled(int mode) { return mode == 0 ? author() : mode == 1 ? new HashSet<>(ext) : new HashSet<>(); }
    public List<Node> nodes() { return nodes; }

    // -------------------------------------------------------------------------------------------------------------------------------- operations
    static Rational R(long v) { return Rational.of(v); }
    static Rational fl(boolean b) { return b ? Rational.ONE : Rational.ZERO; }
    static Rational[] row(long... v) { Rational[] r = new Rational[v.length]; for (int i = 0; i < v.length; i++) r[i] = R(v[i]); return r; }
    int count(String kind) { int c = 0; for (Node n : nodes) if (n.kind.equals(kind)) c++; return c; }
    int edges() { int e = 0; for (Node n : nodes) e += deps(n).size(); return e; }

    /**
     * T3136, T3287, T3289 ({@code CCDRFinitePath.typed-graph-71}). Input [query, mode] (mode 0 author state X1a/X3 PROVISIONAL + X4 ADOPTED; 1 all extensions; 2 none). Rows:
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #GATE (N-gates), #STRUCT components, #STRUCT_GATE, #orbit-flagged]; [#status 0..7 (DERIVED .. OPEN)];
     *          [#N-gates DERIVED, CONDITIONAL, FAIL, #nodes from S68, S70, S71, flag(S68 statuses equal to Session68TypedGraph), flag(no S68/S70 node depends on an S71 node)]
     * query 1: per path P1..P9 [path, status N1..N6, status LEVEL_A]
     * query 2: monotonicity over all subsets of the extensions whose dependant cone meets a STRUCT node (others fixed at mode; nodes outside the union cone are constant): [#varied EXT, #subsets, #edge checks, #rank violations, flag(monotone), #cone nodes, 0, 0]
     * query 3: [#STRUCT components carrying an X1a/X3/X4 tag in this mode, #MICHEL nodes feeding STRUCT, #COINCIDENCE dependants, #SHARED reads without MAP, 0, 0, 0, 0]
     * </pre>
     */
    public static RationalMatrix typedGraph71(Rational[] in) { return Session60P1Derivation.memo("typedGraph71", in, () -> typedGraph71Impl(in)); }
    static RationalMatrix typedGraph71Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 3, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Set<String> E = g.enabled(mode); Eval ev = g.new Eval(E); List<Rational[]> out = new ArrayList<>();
        switch (q) {
            case 0: { int orb = 0; for (Node n : g.nodes) if (n.orbit) orb++;
                out.add(row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("GATE"), g.count("STRUCT"), g.count("STRUCT_GATE"), orb));
                long[] c = new long[8]; for (Node n : g.nodes) c[ev.status(n.id)]++; out.add(row(c));
                Session68TypedGraph b = Session68TypedGraph.spec(); Session68TypedGraph.Eval be = b.new Eval(b.enabled(mode)); boolean same = true; for (Session68TypedGraph.Node m : b.nodes) same &= be.status(m.id) == ev.status(m.id);
                int gd = 0, gc = 0, gf = 0, s68 = 0, s70 = 0, s71 = 0; boolean norew = true; for (Node n : g.nodes) { if (n.kind.equals("GATE")) { int s = ev.status(n.id); if (s == 0) gd++; else if (s == 1) gc++; else gf++; }
                    if (n.session == 68) s68++; else if (n.session == 70) s70++; else s71++; } for (String v : g.violations) if (v.startsWith("old-node")) norew = false;
                out.add(row(gd, gc, gf, s68, s70, s71, same ? 1 : 0, norew ? 1 : 0)); break; }
            case 1: { for (int p = 1; p <= 9; p++) { long[] r = new long[8]; r[0] = p; for (int k = 1; k <= 6; k++) r[k] = ev.status("P" + p + ".N" + k); r[7] = ev.status("P" + p + ".LEVEL_A"); out.add(row(r)); } break; }
            case 2: { List<String> mon = g.monotoneExtensions(); Set<String> fixed = new HashSet<>(E); fixed.removeAll(mon); int k = mon.size(), M = 1 << k; List<String> cone = new ArrayList<>(g.dependantCone(mon)); int N = cone.size(); byte[][] rk = new byte[M][N];
                for (int m = 0; m < M; m++) { Set<String> S = new HashSet<>(fixed); for (int j = 0; j < k; j++) if ((m >> j & 1) != 0) S.add(mon.get(j)); Eval e = g.new Eval(S); for (int j = 0; j < N; j++) rk[m][j] = (byte) e.rank(cone.get(j)); }
                long checks = 0, viol = 0; for (int m = 0; m < M; m++) for (int b = 0; b < k; b++) { if ((m >> b & 1) != 0) continue; checks++; int m2 = m | 1 << b; for (int j = 0; j < N; j++) if (rk[m2][j] > rk[m][j]) viol++; }
                out.add(row(k, M, checks, viol, viol == 0 ? 1 : 0, N, 0, 0)); break; }
            default: { int dyn = 0, mich = 0, coin = 0, sh = 0; for (Node n : g.nodes) { if (n.kind.equals("STRUCT")) for (String t : ev.tags(n.id)) if (t.startsWith("X1a:") || t.startsWith("X3:") || t.startsWith("X4:")) { dyn++; break; } }
                for (String v : g.violations) { if (v.startsWith("michel")) mich++; if (v.startsWith("coincidence")) coin++; if (v.startsWith("shared-without-map")) sh++; }
                out.add(row(dyn, mich, coin, sh, 0, 0, 0, 0)); }
        }
        return Session60P1Derivation.rows(out);
    }
    /** Extensions whose dependant cone meets a STRUCT node (exhaustively varied in the monotonicity check; nodes outside their cone are constant). */
    List<String> monotoneExtensions() { List<String> out = new ArrayList<>(); for (String x : ext) { for (String y : dependantCone(Collections.singletonList(x))) if (byId.get(y).kind.startsWith("STRUCT")) { out.add(x); break; } } return out; }
    Set<String> dependantCone(List<String> xs) {
        Map<String, List<String>> rev = new HashMap<>(); for (Node n : nodes) for (String d : deps(n)) rev.computeIfAbsent(d, z -> new ArrayList<>()).add(n.id);
        Set<String> seen = new LinkedHashSet<>(); Deque<String> todo = new ArrayDeque<>(xs); while (!todo.isEmpty()) { String y = todo.pop(); if (!seen.add(y)) continue; todo.addAll(rev.getOrDefault(y, Collections.emptyList())); } return seen; }

    /**
     * T3138, T3290 ({@code CCDRFinitePath.extension-register-71}). Input [mode]. mode 0: one row per EXT [index, adoption code (1 NONE, 2 PROVISIONAL, 3 ADOPTED), session introduced,
     * #direct dependants, status author, status all extensions, flag(adoption as decided by the author: X1a/X3 PROVISIONAL, X4 ADOPTED, others NONE), resolution code (0 none, 1 NATIVE_RESOLUTION)];
     * mode 1: [#EXT, #ADOPTED, #PROVISIONAL, #NONE, flag(X14, X15, X16.P1/P7/P8/P9, X17 present with adoption NONE), flag(every adoption as decided), #NATIVE_RESOLUTION, 0].
     */
    public static RationalMatrix extensionRegister71(Rational[] in) { return Session60P1Derivation.memo("extensionRegister71", in, () -> extensionRegister71Impl(in)); }
    static RationalMatrix extensionRegister71Impl(Rational[] in) {
        if (in.length != 1) throw MathFailure.invalid("Supply [mode]"); int mode = Session63Derivation.intIn(in[0], 0, 1, "mode"); Session71TypedGraph g = spec(); List<Rational[]> out = new ArrayList<>();
        Eval a = g.new Eval(g.author()), all = g.new Eval(new HashSet<>(g.ext)); Map<String, String> want = new HashMap<>(); want.put("X.X1a", "PROVISIONAL"); want.put("X.X3", "PROVISIONAL"); want.put("X.X4", "ADOPTED");
        int ad = 0, pr = 0, no = 0, res = 0; boolean okAll = true; int i = 0;
        for (String x : g.ext) { Node n = g.byId.get(x); int dd = 0; for (Node m : g.nodes) if (g.deps(m).contains(x)) dd++; boolean ok = n.adoption.equals(want.getOrDefault(x, "NONE")); okAll &= ok;
            int code = n.adoption.equals("NONE") ? 1 : n.adoption.equals("PROVISIONAL") ? 2 : 3; if (code == 1) no++; else if (code == 2) pr++; else ad++; if (n.resolution.equals("NATIVE_RESOLUTION")) res++;
            if (mode == 0) out.add(row(i, code, n.session, dd, a.status(x), all.status(x), ok ? 1 : 0, n.resolution.equals("NATIVE_RESOLUTION") ? 1 : 0)); i++; }
        if (mode == 1) { boolean h = true; for (String x : new String[]{"X.X14", "X.X15", "X.X16.P1", "X.X16.P7", "X.X16.P8", "X.X16.P9", "X.X17"}) h &= g.byId.containsKey(x) && g.byId.get(x).adoption.equals("NONE");
            out.add(row(g.ext.size(), ad, pr, no, h ? 1 : 0, okAll ? 1 : 0, res, 0)); }
        return Session60P1Derivation.rows(out);
    }

    // -------------------------------------------------------------------------------------------------------------------------------- JSON export (T3289)
    static String js(String s) { StringBuilder b = new StringBuilder("\""); for (char c : s.toCharArray()) { if (c == '"' || c == '\\') b.append('\\').append(c); else if (c < 0x20) b.append(String.format("\\u%04x", (int) c)); else b.append(c); } return b.append('"').toString(); }
    static String jl(Collection<String> l) { StringBuilder b = new StringBuilder("["); boolean f = true; for (String s : l) { if (!f) b.append(", "); b.append(js(s)); f = false; } return b.append(']').toString(); }
    /** Writes the typed graph (definitions, statuses in the author / all-extension / no-extension states, STRUCT table) as JSON. Usage: main(outFile). */
    public static void main(String[] args) throws Exception {
        Session71TypedGraph g = spec(); Eval a = g.new Eval(g.enabled(0)), x = g.new Eval(g.enabled(1)), z = g.new Eval(g.enabled(2));
        StringBuilder b = new StringBuilder("{\n \"session\": 71,\n \"tasks\": \"T3131-T3300\",\n \"generator\": \"mathematics.topology.Session71TypedGraph (Java source of truth)\",\n");
        b.append(" \"n_nodes\": ").append(g.nodes.size()).append(",\n \"n_edges\": ").append(g.edges()).append(",\n \"violations\": ").append(jl(g.violations)).append(",\n \"extensions\": ").append(jl(g.ext)).append(",\n");
        b.append(" \"struct_table\": ").append(Session71StructGate.json(g)).append(",\n \"nodes\": [\n");
        for (int i = 0; i < g.nodes.size(); i++) { Node n = g.nodes.get(i); List<String> any = new ArrayList<>(); for (List<String> alt : n.any) any.add(String.join(",", alt));
            b.append("  {\"id\": ").append(js(n.id)).append(", \"session\": ").append(n.session).append(", \"path\": ").append(js(n.path)).append(", \"layer\": ").append(js(n.layer)).append(", \"regime\": ").append(js(n.regime))
             .append(", \"kind\": ").append(js(n.kind)).append(", \"own_claim\": ").append(js(n.own)).append(", \"grade\": ").append(js(n.grade)).append(", \"level\": ").append(js(n.level))
             .append(", \"all_of\": ").append(jl(n.all)).append(", \"any_of\": [");
            for (int j = 0; j < n.any.size(); j++) { if (j > 0) b.append(", "); b.append(jl(n.any.get(j))); }
            b.append("], \"continuum_required\": ").append(jl(n.creq)).append(", \"source\": ").append(js(n.source)).append(", \"scope\": ").append(js(n.scope)).append(", \"adoption\": ").append(js(n.adoption))
             .append(", \"resolution\": ").append(js(n.resolution)).append(", \"orbit\": ").append(n.orbit).append(", \"michel\": ").append(n.michel).append(", \"struct\": ").append(js(n.struct)).append(", \"witness\": ").append(js(n.witness))
             .append(", \"status_author\": ").append(js(STATUS[a.status(n.id)])).append(", \"conditions_author\": ").append(jl(a.tags(n.id)))
             .append(", \"status_all_extensions\": ").append(js(STATUS[x.status(n.id)])).append(", \"conditions_all_extensions\": ").append(jl(x.tags(n.id)))
             .append(", \"status_no_extension\": ").append(js(STATUS[z.status(n.id)])).append("}").append(i + 1 < g.nodes.size() ? ",\n" : "\n"); }
        b.append(" ]\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "TASK3131_PLUS_TYPED_GRAPH.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("wrote " + p + " nodes=" + g.nodes.size() + " edges=" + g.edges() + " violations=" + g.violations.size());
    }
}
