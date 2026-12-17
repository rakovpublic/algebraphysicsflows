package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 82 (T5001-T5170, structural mode) typed graph v17 (PR-GATE-17): the Session 81 graph v16 rebuilt fresh (every pre-Session-82 node unchanged) plus the
 * Session 82 nodes - theta identification and root gradings, certified D-STRAT orbit tables (k &lt;= 4 and duals, Kronecker k = 2), the k = 5 remainder, the A1 edge
 * pairing tau and the transport ladder, the frozen selector census and its no-go, the Curie principle, the native Z4 volume element and the Spin-Z4 constraint
 * (premise), the tau-bundle and the family-count census, and the STRUCT82 tier. Premise classes from {@link Session82Premises}. No Session 82 node feeds an N-gate.
 */
public final class Session82TypedGraph {
    private Session82TypedGraph() {}
    public static final String[] ACTIVE = Session71TypedGraph.ACTIVE;
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }

    static Session71TypedGraph build() { Session71TypedGraph g = Session81TypedGraph.build(); g.currentSession = 82; session82(g); g.flush(); validate82(g); return g; }
    static Session71TypedGraph buildPermuted() { Session71TypedGraph g = Session81TypedGraph.build(); g.currentSession = 82; session82(g); Collections.reverse(g.pending); g.flush(); validate82(g); return g; }

    static void session82(Session71TypedGraph g) {
        // ---- v17 premises (adoption NONE)
        g.N("X.CITED_GR_CLASS.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T5030, T5039").scope("completeness of the cited GL(5) classification of Gr(3|4, Lambda^2 C^5) (Gauger 1973, Galitski-Timashev 1999; counts are labels, AD-36)");
        g.N("X.TAU_TRANSPORT.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T5049-T5056").scope("tau transport between edge fibres along two-step paths (defined iff common N)");
        g.N("X.CURIE.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T5066-T5069").scope("Curie principle: select the unique joint-stabiliser-invariant edge annihilator");
        g.N("X.SPINZ4.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S6").tasks("T5086-T5095").scope("Spin x_{Z2} Z4 structure with Z4 = native volume element; Omega_5 = Z16 cited (AD-37 premise)");
        // ---- Block A/B: theta and D-STRAT
        g.N("SHARED.theta_ident82").reg("ALGEBRAIC").struct("S1,S2").tasks("T5016-T5024").scope("exact equivariant isomorphism Psi: Lambda^2(A0/L_p) (x) chi = K_p/p (rank 10, 0 defects); the kernel of Stab([p]) -> GL(K_p/p) acts by scalars; P7 pair-orbit dims = rho-model orbit dims + 10 on 24 representatives");
        g.N("SHARED.root_grading82").reg("ALGEBRAIC").struct("S1,S2").tasks("T5001-T5015").scope("Z-gradings: D5 nodes (25,10), E6 (28,20,5), E7 (33,30,15,5), E8 node 4 (40,40,30,20,10,4); E8 Z/5 grading (48,50,50,50,50); G16 order 600, degrees 20, 30");
        g.N("SHARED.dstrat_cert82").reg("ALGEBRAIC").struct("S1,S2").tasks("T5025-T5038").scope("certified distinct GL(5)-orbits on Gr(k, Lambda^2 C^5): 2, 5, 17, 38 for k = 1..4 (exact Q fingerprints) and the duals k = 9..6; exhaustive pool screens reproduce 2, 5, 17 (38 in the export run); k = 1, 9 complete (rank)");
        g.N("SHARED.dstrat_kron82").reg("ALGEBRAIC").struct("S1,S2").tasks("T5036").scope("k = 2, 8: the 5 orbits are the 5 Kronecker types of 5 x 5 skew pencils (L1+J1, L0+2J1, L0+J2, L1+2L0, L2): complete");
        g.N("SHARED.dstrat_k5_82").own("OPEN").reg("ALGEBRAIC").struct("S1,S2").tasks("T5032, T5039").scope("k = 5: generic stratum has trivial stabiliser and the elliptic-normal quintic (Hilbert 5d); the 106 nilpotent / mixed strata are not enumerated (BLOCKED_WITH_EXACT_REASON)");
        g.N("P7.DSTRAT82").all("P7.DSTRAT81", "SHARED.dstrat_cert82", "SHARED.dstrat_kron82", "SHARED.theta_ident82").struct("S1,S2").tasks("T5039").scope("D-STRAT (Session 82, scoped): k in {0,1,2,8,9,10} complete, lower bounds certified for k = 3,4,6,7");
        g.N("P7.DSTRAT82_K34").all("P7.DSTRAT82", "X.CITED_GR_CLASS.P7").struct("S1,S2").tasks("T5039").scope("D-STRAT complete for k != 5 (cited completeness for k = 3,4,6,7)");
        g.N("P7.DSTRAT82_FULL").all("P7.DSTRAT82_K34", "SHARED.dstrat_k5_82").struct("S1,S2").tasks("T5039").scope("D-STRAT complete including the k = 5 special strata");
        // ---- Block C: tau
        g.N("SHARED.tau_pairing82").reg("ALGEBRAIC").struct("S1,S2").tasks("T5041-T5048").scope("A1 edge: radicals of g on L_x x L_y are N, tau perfect on L_x/N x L_y/N, tau_yx = tau_xy^T, (L_x+L_y)/N split with complementary Lagrangians; Spin-equivariant; Hom_h(L_x/N, L_y/N) = 0, Hom_h(L_x/N, (L_y/N)*) = 1 (dual obstruction)");
        g.N("SHARED.tau_transport_nogo82").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T5049-T5053").scope("two-step transport L_v/N_uv -> L_v/N_vw: equivariant Hom under the joint stabiliser = 0 whenever N_uv != N_vw (all models), = 1 when equal");
        g.N("SHARED.tau_holonomy82").reg("ALGEBRAIC").struct("S1,S2").tasks("T5054, T5055").scope("on the common-N stratum: cocycle at a fixed centre (24/24), loop transport through alternating centres = -1 (scalar, non-flat); off the stratum holonomy undefined");
        g.N("P7.L4.tau_route82").all("P7.L4.a1_77", "X.X23a.P7", "X.N_DIST.P7", "X.TAU_TRANSPORT.P7", "SHARED.tau_pairing82", "SHARED.ca_a3_81", "SHARED.sigma_sm80", "SHARED.line_constancy79", "P7.L4.vertex_star75", "SHARED.isotropy77").struct("S1,S2").tasks("T5056").scope("selection by tau transport (equivalent to A3 via CA-A3)");
        // ---- Block D: selector
        g.N("SHARED.selector_census82").reg("ALGEBRAIC").struct("S1,S2").tasks("T5061-T5065").scope("G_min census on U82_star: 56 atom instances, 3318 matrix classes, all 128 extensions realised; Gamma partition = 7 classes, all separated; A3 extension realised at cost 0 by forall-forall NEQ3 (R1)");
        g.N("SHARED.selector_nogo82").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T5064, T5065, T5072").scope("no T_nat-implied G_min formula selects A3 (T_nat holds on all 7 models, A3 on 3); no strictly weaker replacement: A3 irreducible in G_min on U82_star");
        g.N("SHARED.curie82").reg("ALGEBRAIC").struct("S1,S2").tasks("T5066-T5071").scope("vertex stabiliser (dim 35) acts on L_x through gl(5): irreducible, selects nothing; star Curie selects iff A3 (4 countermodels); refinement- and order-invariant");
        g.N("P7.L4.curie_route82").all("P7.L4.a1_77", "X.X23a.P7", "X.N_DIST.P7", "X.CURIE.P7", "SHARED.curie82", "SHARED.ca_a3_81", "SHARED.sigma_sm80", "SHARED.line_constancy79", "P7.L4.vertex_star75", "SHARED.isotropy77").struct("S1,S2").tasks("T5069").scope("selection by the Curie principle (equivalent to A3 on U82_star)");
        g.N("P7.L4.selection_chain82").any("P7.L4.selection_chain81").any("P7.L4.tau_route82").any("P7.L4.curie_route82").struct("S1,S2,S3,S4,S5,S7,S8,S9,S11").tasks("T5115").scope("P7 selection chain (Session 82)");
        // ---- Block E: families
        g.N("SHARED.z4_volume82").reg("ALGEBRAIC").struct("S6").tasks("T5086, T5087").scope("Clifford volume element on S+ is scalar c with c^2 = -prod g(u_k,u_k); omega-hat generates Z4 containing -1; uniform charge on all 16 components");
        g.N("SHARED.spinz4_constraint82").all("SHARED.z4_volume82", "X.SPINZ4.P7").struct("S6").tasks("T5088-T5091").scope("nu(m, d0) = 15 m + d0 mod 16: anomaly-free iff d0 = m mod 16 (every m admissible)");
        g.N("SHARED.tau_bundle82").reg("ALGEBRAIC").struct("S6").tasks("T5101-T5104").scope("tau-bundle on a label line: Plücker degree 2, E = O(-1)^2, chi(E(k)) = 2k even: 3 never attained");
        g.N("SHARED.count_free82").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6").tasks("T5096-T5100, T5105").scope("7 count mechanisms inventoried (5 native): none fixes m = 3; S6.count remains free");
        g.N("P7.L5.s6_completew_z4_82").all("P7.L5.s6_count81", "SHARED.spinz4_constraint82", "X.X_TENSOR_SECT.P7").struct("S6").tasks("T5106").scope("S6.completeW via the Spin-Z4 constraint d0 = m (premise) and sector-wise tensor alignment");
        g.N("P7.L5.s6_completew82").any("P7.L5.s6_completew81").any("P7.L5.s6_completew_z4_82").struct("S6").tasks("T5106").scope("S6.completeW (Session 82)");
        g.N("P7.L5.families82").all("P7.L5.s6_count81", "P7.L5.s6_completew82").struct("S6").tasks("T5107").scope("three chiral families on P7 (Session 82: S6.count and S6.completeW)");
        // ---- STRUCT82 tier
        for (String k : ACTIVE) { String[][] deps = structDeps82(k);
            for (int s = 1; s <= 11; s++) g.N(k + ".STRUCT82.S" + s).kind("STRUCT82").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).all(deps[s - 1]).tasks("T5115, T5116").scope("STRUCT component S" + s + " on " + k + " (Session 82, gate v17)");
            String[][] split = s6Split(k, deps[5]); String[] nm = {"S6_count", "S6_completeW", "S6_align"};
            for (int j = 0; j < 3; j++) g.N(k + ".STRUCT82." + nm[j]).kind("STRUCT82_S6").reg("ALGEBRAIC").level("STRUCT").struct("S6").all(split[j]).tasks("T5117").scope(nm[j] + " on " + k + " (Session 82, gate v17)");
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT82.S" + s);
            g.N(k + ".STRUCT82.GATE").kind("STRUCT82_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T5115, T5116").scope("STRUCTURAL_SM gate on " + k + " (Session 82)"); }
    }
    static String[][] structDeps82(String k) {
        String[][] o = Session81TypedGraph.structDeps81(k); if (!k.equals("P7")) return o;
        for (int s = 0; s < 11; s++) o[s] = Session79TypedGraph.rep(o[s], "P7.L4.selection_chain81", "P7.L4.selection_chain82");
        o[5] = Session79TypedGraph.rep(o[5], "P7.L5.families81", "P7.L5.families82");
        return o;
    }
    static String[][] s6Split(String k, String[] s6) { if (!k.equals("P7")) return new String[][]{s6, s6, s6};
        return new String[][]{Session79TypedGraph.rep(s6, "P7.L5.families82", "P7.L5.s6_count81"), Session79TypedGraph.rep(s6, "P7.L5.families82", "P7.L5.s6_completew82"), Session79TypedGraph.rep(s6, "P7.L5.families82", "P7.L5.s6_align81")}; }

    static void validate82(Session71TypedGraph g) {
        for (Session71TypedGraph.Node n : g.nodes) {
            for (String d : g.deps(n)) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null) { g.violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 82) { boolean cross = !n.path.equals(m.path) && !Session71TypedGraph.neutral(n.path) && !Session71TypedGraph.neutral(m.path); if (cross && !n.kind.equals("MAP")) g.violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) g.violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) g.violations.add("michel-feeds-struct:" + n.id); if (m.id.startsWith("N")) g.violations.add("depends-on-physical-gate:" + n.id); }
                if (n.session < 82 && m.session == 82) g.violations.add("old-node-depends-on-s82:" + n.id); }
            if (n.kind.equals("STRUCT82") || n.kind.equals("STRUCT82_S6")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) g.violations.add("shared-without-map:" + n.id); }
            if (n.session == 82 && n.id.startsWith("N")) g.violations.add("touches-physical-gate:" + n.id);
        }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.startsWith("STRUCT82")) for (String x : Session74TypedGraph.closure(g, n.id)) { if (Arrays.asList(Session74TypedGraph.STATS_EXCLUDED).contains(x)) g.violations.add("statistics-inconsistent-feeds-struct82:" + n.id);
            if (g.byId.get(x).kind.equals("CORRESPONDENCE")) g.violations.add("correspondence-feeds-struct:" + n.id + "<-" + x); if (x.startsWith("N")) g.violations.add("physical-gate-in-struct-closure:" + n.id); }
        Map<String, Integer> col = new HashMap<>(); for (Session71TypedGraph.Node n : g.nodes) if (g.cyc(n.id, col)) { g.violations.add("cycle:" + n.id); break; }
        for (String x : g.ext) if (Session82Premises.classOf(x) == null) g.violations.add("unclassified-premise:" + x);
        for (String x : g.ext) if (g.byId.get(x).session == 82 && !g.byId.get(x).adoption.equals("NONE")) g.violations.add("session82-premise-adopted:" + x);
    }

    private static Session79TypedGraph.Antichains AC;
    public static synchronized Session79TypedGraph.Antichains antichains() { if (AC == null) AC = new Session79TypedGraph.Antichains(spec()); return AC; }
    public static List<TreeSet<String>> nts(String id) { List<TreeSet<String>> o = new ArrayList<>(); for (TreeSet<String> x : antichains().of(id)) { boolean ok = true; for (String p : x) if ("TARGET_SHAPED".equals(Session82Premises.classOf(p))) ok = false; if (ok) o.add(x); } return o; }
    public static int ntsStatus(String id) { Session71TypedGraph g = spec(); int s = g.eval(g.enabled(1)).status(id); if (s > 1) return s; List<TreeSet<String>> m = nts(id); if (m.isEmpty()) return 5; return m.get(0).isEmpty() ? 0 : 1; }
    static int count82(Session71TypedGraph g) { int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.session == 82) c++; return c; }

    /**
     * T5115, T5116, T5121, T5130, T5135 ({@code CCDRFinitePath.typed-graph-82}). Input [query, mode] (mode 0 author; 1 all extensions; 2 none).
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #STRUCT82, #STRUCT82_GATE, #Session 82 nodes, #pre-82 nodes whose status changed vs v16, #STRUCT82_S6]; [#status 0..7, #nodes]
     * query 1: per active path: [path, status S1..S11 of Pk.STRUCT82, GATE, S6_count, S6_completeW, S6_align]
     * query 2: regression: [#pre-82 nodes changed over the three modes (0), #STRUCT82 components whose status differs from STRUCT81 (all modes), #STRUCT82 antichain members failing re-evaluation (0),
     *           #non-minimal members (0), #EXT unclassified (0), #nodes whose status differs in the permuted build (0), flag(edge count equal in the permuted build), #Session 82 nodes with an N-gate in their closure (0)]
     * </pre>
     */
    public static RationalMatrix typedGraph82(Rational[] in) { return Session60P1Derivation.memo("typedGraph82", in, () -> {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 2, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (q == 0) { Session71TypedGraph b = Session81TypedGraph.spec(); Session71TypedGraph.Eval be = b.eval(b.enabled(mode)); int changed = 0; for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) changed++;
            out.add(Session71TypedGraph.row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("STRUCT82"), g.count("STRUCT82_GATE"), count82(g), changed, g.count("STRUCT82_S6")));
            long[] c = new long[9]; for (Session71TypedGraph.Node n : g.nodes) c[ev.status(n.id)]++; c[8] = g.nodes.size(); out.add(Session71TypedGraph.row(c)); }
        else if (q == 1) { for (String k : ACTIVE) { long[] r = new long[16]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 11; s++) r[s] = ev.status(k + ".STRUCT82.S" + s); r[12] = ev.status(k + ".STRUCT82.GATE");
                r[13] = ev.status(k + ".STRUCT82.S6_count"); r[14] = ev.status(k + ".STRUCT82.S6_completeW"); r[15] = ev.status(k + ".STRUCT82.S6_align"); out.add(Session71TypedGraph.row(r)); } }
        else out.add(Session71TypedGraph.row(regression()));
        return Session60P1Derivation.rows(out); }); }
    public static long[] regression() { Session71TypedGraph g = spec(), b = Session81TypedGraph.spec(); Session79TypedGraph.Antichains A = antichains(); long ch = 0, diff = 0, fail = 0, nonmin = 0, uncl = 0, perm = 0, ngate = 0;
        for (int mode = 0; mode < 3; mode++) { Session71TypedGraph.Eval e1 = g.eval(g.enabled(mode)), e0 = b.eval(b.enabled(mode)); for (Session71TypedGraph.Node n : b.nodes) if (e1.status(n.id) != e0.status(n.id)) ch++;
            for (String k : ACTIVE) for (int s = 1; s <= 12; s++) { String t = s == 12 ? "GATE" : "S" + s; if (e1.status(k + ".STRUCT82." + t) != e1.status(k + ".STRUCT81." + t)) diff++; } }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT82")) for (TreeSet<String> m : A.of(n.id)) { if (g.eval(m).status(n.id) > 1) fail++; for (String p : m) { Set<String> s = new HashSet<>(m); s.remove(p); if (g.eval(s).status(n.id) <= 1) nonmin++; } }
        for (String e : g.ext) if (Session82Premises.classOf(e) == null) uncl++;
        for (Session71TypedGraph.Node n : g.nodes) if (n.session == 82) for (String x : Session74TypedGraph.closure(g, n.id)) if (x.startsWith("N")) { ngate++; break; }
        Session71TypedGraph pg = buildPermuted(); for (int mode = 0; mode < 3; mode++) { Session71TypedGraph.Eval e1 = g.eval(g.enabled(mode)), e2 = pg.eval(pg.enabled(mode)); for (Session71TypedGraph.Node n : g.nodes) if (e1.status(n.id) != e2.status(n.id)) perm++; }
        return new long[]{ch, diff, fail, nonmin, uncl, perm, pg.edges() == g.edges() ? 1 : 0, ngate}; }
}
