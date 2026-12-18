package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 85 (T5511-T5680) typed graph v20 (PR-GATE-20): the Session 84 graph v19 rebuilt fresh (every pre-Session-85 node unchanged) plus the Session 85 nodes:
 * Stream T (the CCDR dimensional-transition node, kind CCDR_DIMENSIONAL_TRANSITION, firewalled: no dependants, never in a STRUCT closure, HC unchanged by AD-54),
 * Block C (U85-CX, moment-map theorem, derived Tor, descent), Block D (Tannaka reconstruction, quiver, K-theory, the carrier premise ISO_CARRIER),
 * Block E (bundle, chart-dependent transport, holonomy, deformation complex) and Block F (k = 4 resolved, Z/5 little Weyl group), and the STRUCT85 tier.
 * S6.completeW / S6.align on the native-carrier route now require X.ISO_CARRIER.P7 (iso-carrier-85: ISO_CARRIER is INDEPENDENT[U85-CX]). No Session 85 node feeds an N-gate.
 */
public final class Session85TypedGraph {
    private Session85TypedGraph() {}
    public static final String[] ACTIVE = Session71TypedGraph.ACTIVE;
    public static final String TRANSITION = "SHARED.ccdr_dimensional_transition85";
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }
    static Session71TypedGraph build() { Session71TypedGraph g = Session84TypedGraph.build(); g.currentSession = 85; session85(g); g.flush(); validate85(g); return g; }
    static Session71TypedGraph buildPermuted() { Session71TypedGraph g = Session84TypedGraph.build(); g.currentSession = 85; session85(g); Collections.reverse(g.pending); g.flush(); validate85(g); return g; }

    static void session85(Session71TypedGraph g) {
        g.N("X.ISO_CARRIER.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S6").tasks("T5588").scope("ISO_CARRIER: the fermion carrier is isotypic of type S+ (C^0(K; S+)); INDEPENDENT[U85-CX] of I85 (S+ + S- is a native non-isotypic carrier); TARGET_SHAPED, adoption NONE (AD-57)");
        // ---- Stream T (firewalled)
        g.N(TRANSITION).kind("CCDR_DIMENSIONAL_TRANSITION").own("OPEN").reg("ALGEBRAIC").struct("").tasks("T5526-T5540").scope("CCDR dimensional transition: trigger sum 1/l = 3/2 not an n-selector; the single-direction verbatim selector prescribes n_geom = 1; eigen / isotropic readings are declared; overall N_PRESCRIBED_ONLY (PR-T85 R1-R4). Firewalled from HC (AD-54) and from every STRUCT closure");
        // ---- Block C
        g.N("SHARED.u85cx85").reg("ALGEBRAIC").struct("S1,S2").tasks("T5561").scope("U85-CX: ten frozen complexes in the Lambda C^5 model (two charts), A1 edges by dim(L cap L) = 3; native A3 = line criterion on every vertex");
        g.N("SHARED.momentmap85").reg("ALGEBRAIC").struct("S1,S2").tasks("T5562-T5563").scope("moment-map theorem: for U(5) with H-STD and H-DIAG12345, ||sum mu_i||^2 = (6/5) r^2 iff all planes equal iff A3 (84/84 each); Spin(10) on P(S+): equality never for distinct labels (0 pairs). R3 erratum: P_KN_DEG is R1 to A3");
        g.N("SHARED.dertor85").reg("ALGEBRAIC").struct("S1,S2").tasks("T5564-T5565").scope("scheme incidence and Tor(R/I_D, R/I_W) via the Buchsbaum-Eisenbud complex: A3 iff w = 1 iff dim Tor0 in degree 1 = 1 (84/84); derived data do not select beyond A3");
        g.N("SHARED.descent85").reg("ALGEBRAIC").struct("S1,S2").tasks("T5566-T5570").scope("derived descent on U85-CX: refinement invariant, final A3 status order-independent (720 orders), history-dependent intermediates; raw G_min k = 7 gap");
        // ---- Block D
        g.N("SHARED.hw85").reg("ALGEBRAIC").struct("S6").tasks("T5581, T5589-T5594").scope("highest-weight theory on native D5: four 13-dim Levis (A2 x A1), S+ = six multiplicity-free sectors (6,3,3,2,1,1); End_g C^0(K; S+) = |V|^2");
        g.N("SHARED.tannaka85").reg("ALGEBRAIC").struct("S6").tasks("T5582-T5583, T5593").scope("Clifford-tensor reconstruction: stabiliser dim 47 (46 with the metric: so(10) + C), exact: upper bound by ranks mod 3 primes = explicit solutions; FF-RES-GPP reconstructs its input");
        g.N("SHARED.quiver85").reg("ALGEBRAIC").struct("S6").tasks("T5584").scope("quiver of the six sectors: 22 arrows, no loops, indefinite Tits form (wild); no 3 in the quiver data");
        g.N("SHARED.ktheory85").reg("ALGEBRAIC").struct("S6").tasks("T5585-T5586").scope("K-theory ranks OG+ 16, Gr(2,5) 10; c1 8 / 5; Dirac index on OG+ for m = -10..10: untwisted index 0, negative kernel 0; Gr(2,5) not spin");
        g.N("SHARED.isocarrier85").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6").tasks("T5588").scope("ISO_CARRIER INDEPENDENT[U85-CX]: isotypic native carriers (C^0(K; S+), 11) and a non-isotypic one (S+ + S-)");
        g.N("P7.L5.s6_completew85").any("P7.L5.s6_completew82").any("P7.L5.s6_count81", "SHARED.completew84", "X.ISO_CARRIER.P7").struct("S6").tasks("T5597").scope("S6.completeW (Session 85): native carrier route requires ISO_CARRIER");
        g.N("P7.L5.s6_align85").any("P7.L5.s6_align81").any("P7.L5.s6_completew85", "SHARED.falign84").struct("S6").tasks("T5598").scope("S6.align (Session 85): via S6.completeW (Session 85) and Schur-Weyl");
        g.N("P7.L5.families85").all("P7.L5.s6_count81", "P7.L5.s6_completew85").struct("S6").tasks("T5596").scope("three chiral families on P7 (Session 85)");
        // ---- Block E
        g.N("SHARED.bundle85").reg("ALGEBRAIC").struct("S9,S10").tasks("T5606, T5613").scope("vertex stabilisers dim 35 (parabolic P), edge stabilisers 28, chart transporters exact, single-chart triangle cocycles trivial; gauge law verified");
        g.N("SHARED.connection85").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S9,S10").tasks("T5607-T5608, T5614").scope("no canonical connection [scope U85-CX]: the two native chart transports differ by non-trivial D_e in P_x; mixed assignments give non-unipotent non-commuting holonomy in P_x, single-chart holonomy trivial");
        g.N("SHARED.selb85").own("OPEN").reg("ALGEBRAIC").struct("S7,S8").tasks("T5611").scope("derived deformation complex computed (Def, trivial, H1 per complex); no N_e field in I85: SEL_B BLOCKED");
        // ---- Block F
        g.N("SHARED.theta_k4_85").reg("ALGEBRAIC").struct("S1,S2").tasks("T5626").scope("k = 4: the ambiguous candidate is rejected exactly (open-orbit e, [e, f] = h insoluble over Q): 63 characteristics, complete");
        g.N("SHARED.z5weyl85").reg("ALGEBRAIC").struct("S1,S2").tasks("T5627").scope("k = 5: w = c^6, char poly Phi5^2, |Z_W(w)| = 600, 48 reflections, degrees 20, 30 (G16); Kac coordinates of rho/5 = mark-5 node");
        g.N("SHARED.dstrat_k5_orbits85").own("OPEN").reg("ALGEBRAIC").struct("S1,S2").tasks("T5628").scope("k = 5 orbit classification: semisimple via c/W (degrees 20, 30); nilpotent and mixed BLOCKED");
        g.N("P7.DSTRAT85").all("P7.DSTRAT84", "SHARED.theta_k4_85", "SHARED.z5weyl85").struct("S1,S2").tasks("T5640").scope("D-STRAT (Session 85): k <= 4 complete, k = 5 little Weyl group");
        g.N("P7.DSTRAT85_FULL").all("P7.DSTRAT85", "SHARED.dstrat_k5_orbits85").struct("S1,S2").tasks("T5640").scope("D-STRAT complete including the k = 5 orbit classification: not reached");
        for (String k : ACTIVE) { String[][] deps = structDeps85(k);
            for (int s = 1; s <= 11; s++) g.N(k + ".STRUCT85.S" + s).kind("STRUCT85").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).all(deps[s - 1]).tasks("T5641").scope("STRUCT component S" + s + " on " + k + " (Session 85, gate v20)");
            String[][] split = s6Split(k, deps[5]); String[] nm = {"S6_count", "S6_completeW", "S6_align"};
            for (int j = 0; j < 3; j++) g.N(k + ".STRUCT85." + nm[j]).kind("STRUCT85_S6").reg("ALGEBRAIC").level("STRUCT").struct("S6").all(split[j]).tasks("T5641").scope(nm[j] + " on " + k + " (Session 85, gate v20)");
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT85.S" + s);
            g.N(k + ".STRUCT85.GATE").kind("STRUCT85_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T5641").scope("STRUCTURAL_SM gate on " + k + " (Session 85)"); }
    }
    static String[][] structDeps85(String k) { String[][] o = Session84TypedGraph.structDeps84(k); if (!k.equals("P7")) return o; o[5] = Session79TypedGraph.rep(o[5], "P7.L5.families84", "P7.L5.families85"); return o; }
    static String[][] s6Split(String k, String[] s6) { if (!k.equals("P7")) return new String[][]{s6, s6, s6};
        return new String[][]{Session79TypedGraph.rep(s6, "P7.L5.families85", "P7.L5.s6_count81"), Session79TypedGraph.rep(s6, "P7.L5.families85", "P7.L5.s6_completew85"), Session79TypedGraph.rep(s6, "P7.L5.families85", "P7.L5.s6_align85")}; }

    static void validate85(Session71TypedGraph g) {
        for (Session71TypedGraph.Node n : g.nodes) {
            for (String d : g.deps(n)) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null) { g.violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 85) { boolean cross = !n.path.equals(m.path) && !Session71TypedGraph.neutral(n.path) && !Session71TypedGraph.neutral(m.path); if (cross && !n.kind.equals("MAP")) g.violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) g.violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) g.violations.add("michel-feeds-struct:" + n.id); if (m.id.startsWith("N")) g.violations.add("depends-on-physical-gate:" + n.id); }
                if (n.session < 85 && m.session == 85) g.violations.add("old-node-depends-on-s85:" + n.id);
                if (d.equals(TRANSITION)) g.violations.add("transition-has-dependant:" + n.id); }
            if (n.kind.equals("STRUCT85") || n.kind.equals("STRUCT85_S6")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) g.violations.add("shared-without-map:" + n.id); }
            if (n.session == 85 && n.id.startsWith("N")) g.violations.add("touches-physical-gate:" + n.id);
        }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.startsWith("STRUCT85")) for (String x : Session74TypedGraph.closure(g, n.id)) { if (Arrays.asList(Session74TypedGraph.STATS_EXCLUDED).contains(x)) g.violations.add("statistics-inconsistent-feeds-struct85:" + n.id);
            if (g.byId.get(x).kind.equals("CORRESPONDENCE")) g.violations.add("correspondence-feeds-struct:" + n.id + "<-" + x); if (x.startsWith("N")) g.violations.add("physical-gate-in-struct-closure:" + n.id); if (x.equals(TRANSITION)) g.violations.add("transition-in-struct-closure:" + n.id); }
        Map<String, Integer> col = new HashMap<>(); for (Session71TypedGraph.Node n : g.nodes) if (g.cyc(n.id, col)) { g.violations.add("cycle:" + n.id); break; }
        for (String x : g.ext) if (Session85Premises.classOf(x) == null) g.violations.add("unclassified-premise:" + x);
        for (String x : g.ext) if (g.byId.get(x).session == 85 && !g.byId.get(x).adoption.equals("NONE")) g.violations.add("session85-premise-adopted:" + x);
    }

    private static Session79TypedGraph.Antichains AC;
    public static synchronized Session79TypedGraph.Antichains antichains() { if (AC == null) AC = new Session79TypedGraph.Antichains(spec()); return AC; }
    static int count85(Session71TypedGraph g) { int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.session == 85) c++; return c; }

    /**
     * T5641-T5642 ({@code CCDRFinitePath.gate-v20-85}). Input [query, mode] (mode 0 author; 1 all extensions; 2 none).
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #STRUCT85, #STRUCT85_GATE, #Session 85 nodes, #pre-85 nodes whose status changed vs v19, #STRUCT85_S6, #CCDR_DIMENSIONAL_TRANSITION]; [#status 0..7, #nodes, 0 (padding)]
     * query 1: per active path: [path, status S1..S11 of Pk.STRUCT85, GATE, S6_count, S6_completeW, S6_align]
     * query 2: regression: [#pre-85 nodes changed (0), #STRUCT85 components differing from STRUCT84 (all modes), #antichain members failing re-evaluation (0), #non-minimal members (0), #EXT unclassified (0),
     *           #nodes differing in the permuted build (0), flag(edge count equal in the permuted build), #Session 85 nodes with an N-gate in their closure (0), #nodes depending on the transition node (0)]
     * </pre>
     */
    public static RationalMatrix typedGraph85(Rational[] in) { return Session60P1Derivation.memo("typedGraph85", in, () -> {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 2, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (q == 0) { Session71TypedGraph b = Session84TypedGraph.spec(); Session71TypedGraph.Eval be = b.eval(b.enabled(mode)); int changed = 0; for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) changed++;
            out.add(Session71TypedGraph.row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("STRUCT85"), g.count("STRUCT85_GATE"), count85(g), changed, g.count("STRUCT85_S6"), g.count("CCDR_DIMENSIONAL_TRANSITION")));
            long[] c = new long[10]; for (Session71TypedGraph.Node n : g.nodes) c[ev.status(n.id)]++; c[8] = g.nodes.size(); out.add(Session71TypedGraph.row(c)); }
        else if (q == 1) { for (String k : ACTIVE) { long[] r = new long[16]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 11; s++) r[s] = ev.status(k + ".STRUCT85.S" + s); r[12] = ev.status(k + ".STRUCT85.GATE");
                r[13] = ev.status(k + ".STRUCT85.S6_count"); r[14] = ev.status(k + ".STRUCT85.S6_completeW"); r[15] = ev.status(k + ".STRUCT85.S6_align"); out.add(Session71TypedGraph.row(r)); } }
        else out.add(Session71TypedGraph.row(regression()));
        return Session60P1Derivation.rows(out); }); }
    public static long[] regression() { Session71TypedGraph g = spec(), b = Session84TypedGraph.spec(); Session79TypedGraph.Antichains A = antichains(); long ch = 0, diff = 0, fail = 0, nonmin = 0, uncl = 0, perm = 0, ngate = 0, tdep = 0;
        for (int mode = 0; mode < 3; mode++) { Session71TypedGraph.Eval e1 = g.eval(g.enabled(mode)), e0 = b.eval(b.enabled(mode)); for (Session71TypedGraph.Node n : b.nodes) if (e1.status(n.id) != e0.status(n.id)) ch++;
            for (String k : ACTIVE) for (int s = 1; s <= 12; s++) { String t = s == 12 ? "GATE" : "S" + s; if (e1.status(k + ".STRUCT85." + t) != e1.status(k + ".STRUCT84." + t)) diff++; } }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT85_GATE") && n.path.equals("P7")) for (TreeSet<String> m : A.of(n.id)) { if (g.eval(m).status(n.id) > 1) fail++; for (String p : m) { Set<String> s = new HashSet<>(m); s.remove(p); if (g.eval(s).status(n.id) <= 1) nonmin++; } }
        for (String e : g.ext) if (Session85Premises.classOf(e) == null) uncl++;
        for (Session71TypedGraph.Node n : g.nodes) { if (n.session == 85) for (String x : Session74TypedGraph.closure(g, n.id)) if (x.startsWith("N")) { ngate++; break; } if (g.deps(n).contains(TRANSITION)) tdep++; }
        Session71TypedGraph pg = buildPermuted(); for (int mode = 0; mode < 3; mode++) { Session71TypedGraph.Eval e1 = g.eval(g.enabled(mode)), e2 = pg.eval(pg.enabled(mode)); for (Session71TypedGraph.Node n : g.nodes) if (e1.status(n.id) != e2.status(n.id)) perm++; }
        return new long[]{ch, diff, fail, nonmin, uncl, perm, pg.edges() == g.edges() ? 1 : 0, ngate, tdep}; }
}
