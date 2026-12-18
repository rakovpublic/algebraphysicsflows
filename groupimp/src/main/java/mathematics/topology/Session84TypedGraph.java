package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 84 (T5341-T5510, structural residue-reduction mode) typed graph v19 (PR-GATE-19): the Session 83 graph v18 rebuilt fresh (every pre-Session-84 node unchanged)
 * plus the Session 84 nodes - stream A (Pluecker / clique / triangle / Cech / Groebner certificates, the GIT degree theorem with the route P7.L4.git_route84 and its
 * premise X.P_KN_DEG.P7 (TARGET_SHAPED, adoption NONE), deformation, Jordan / Peirce, functional search), stream B (theta frame, E8 branching, commutant / Schur-Weyl,
 * carrier search; the native algebraic fermion carrier deriving D0_EQ_M, S6.completeW and S6.align), stream C (Clifford carrier, normal-bundle labels, unipotent
 * transport and holonomy, Clifford Yukawa tensor), stream D (Chevalley bracket, theta characteristics k = 3, 4, Z/5 theta group), D-STRAT v19 and the STRUCT84 tier.
 * No Session 84 node feeds an N-gate.
 */
public final class Session84TypedGraph {
    private Session84TypedGraph() {}
    public static final String[] ACTIVE = Session71TypedGraph.ACTIVE;
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }
    static Session71TypedGraph build() { Session71TypedGraph g = Session83TypedGraph.build(); g.currentSession = 84; session84(g); g.flush(); validate84(g); return g; }
    static Session71TypedGraph buildPermuted() { Session71TypedGraph g = Session83TypedGraph.build(); g.currentSession = 84; session84(g); Collections.reverse(g.pending); g.flush(); validate84(g); return g; }

    static void session84(Session71TypedGraph g) {
        // ---- v19 premise (adoption NONE)
        g.N("X.P_KN_DEG.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T5361-T5363, T5384").scope("P_KN_DEG: select the vertex star of maximal normalised Hilbert-Mumford degree DEG = mu/|lambda| (Kempf-Ness); R1-equivalent to A3 by the DEG theorem (a relabelling, TARGET_SHAPED)");
        // ---- stream A: native selection
        g.N("SHARED.plucker84").reg("ALGEBRAIC").struct("S1,S2").tasks("T5356").scope("Pluecker / incidence: dim(N_i cap N_j) = 1 + dim(P_i cap P_j) and N_i = N_j iff P_i = P_j on 741/741 U83 label pairs; A3 = line span on 84/84; the A1 clause forces purity (non-pure: dim L_y = 1) and rank one (X22, X23b)");
        g.N("SHARED.clique84").reg("ALGEBRAIC").struct("S1,S2").tasks("T5357").scope("A1 clique complex: adjacency = wedge = Gamma = spinor model on 741/741 pairs; 29 cliques, all linear spans in the cone; PG(4,2) census 186 maximal cliques = 31 stars + 155 planes");
        g.N("SHARED.tri_cech84").reg("ALGEBRAIC").struct("S1,S2").tasks("T5358-T5360").scope("triangle / Cech descent on U83: TRI = CECH (26), TRI and not A3 = 13 countermodels; TRI-on-clique and single-patch CECH are R1 to A3; LINE = A3; Groebner certificates (types 1, 2)");
        g.N("SHARED.git_deg84").reg("ALGEBRAIC").struct("S1,S2").tasks("T5361-T5363").scope("DEG theorem: the normalised HM degree is maximal (6/5 SL5, 3/4 Spin(10) j >= 2) exactly on decomposable line spans = A3 (13/13 on U83; all 1023 SL5 subsets; all 65535 Spin(10) subsets, ties only at adjacent pairs); RAW degree does not select");
        g.N("SHARED.deform84").reg("ALGEBRAIC").struct("S1,S2").tasks("T5364").scope("deformation complex: d1 d0 = 0 and rank d1 = 3n on 84/84 (unobstructed); rigid models 10 (4 A3, 6 not A3): rigidity does not select A3");
        g.N("SHARED.jordan84").reg("ALGEBRAIC").struct("S1,S2").tasks("T5381-T5383, T5385-T5387").scope("Jordan pair JP1-JP3 (0 failures), Peirce type (1,6,3) on 360 labels; Peirce-2 equivalence = A3 (R1), V0 dual-dependent; tripotent stars = A3, event map BLOCKED");
        g.N("SHARED.functional84").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T5384, T5388").scope("predating texts (CCDR v7.10: 865 paragraphs; Synthesis v3.9: 852): 0 reduction-functional definitions: A-FUN not found [scope: the two frozen texts]");
        g.N("P7.L4.git_route84").all("P7.L4.a1_77", "X.X23a.P7", "X.N_DIST.P7", "X.P_KN_DEG.P7", "SHARED.git_deg84", "SHARED.line_span83", "SHARED.sigma_sm80", "SHARED.line_constancy79", "P7.L4.vertex_star75", "SHARED.isotropy77").struct("S1,S2").tasks("T5362, T5384").scope("selection by the GIT route: P_KN_DEG + DEG theorem + line-span theorem give A3 (conditional on a TARGET_SHAPED principle)");
        g.N("P7.L4.selection_chain84").any("P7.L4.selection_chain83").any("P7.L4.git_route84").struct("S1,S2,S3,S4,S5,S7,S8,S9,S11").tasks("T5481").scope("P7 selection chain (Session 84)");
        // ---- stream B: families
        g.N("SHARED.theta_frame84").reg("ALGEBRAIC").struct("S6").tasks("T5396-T5399").scope("theta frame k = 3: g1 = Lambda^2 C^5 (x) C^3 (30-dim, no singlet); 17 G0-orbit classes, 2 with sl3 absorbed: no native 3-copy W");
        g.N("SHARED.e8branch84").reg("ALGEBRAIC").struct("S6").tasks("T5400, T5401, T5406").scope("E8 > SU(3) x E6: 86/81/81, 27 -> (1,10,16), 16 copies 3 and 16bar copies 3: net chirality 0");
        g.N("SHARED.commutant84").reg("ALGEBRAIC").struct("S6").tasks("T5402").scope("commutants: stab([e01]) 19, l_M 13, commutant 6; so(10) commutant on S+ = C (Schur)");
        g.N("SHARED.carrier84").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6").tasks("T5404, T5405, T5410, T5412").scope("native carrier search [scope U84-CAR: 9 frozen candidates]: 0 native 3-copy chiral carriers; index route BLOCKED (N-4 / N = 8 are fit values)");
        g.N("SHARED.fer_carrier84").reg("ALGEBRAIC").struct("S6").tasks("T5426, T5427").scope("native algebraic fermion carrier C^0(K; S+) = S+ (x) C^V: Clifford defects 0, omega = +1 on S+ (algebraic carrier only; S_L Lorentz factor not included, AD-49)");
        g.N("SHARED.d0m84").all("SHARED.fer_carrier84").reg("ALGEBRAIC").struct("S6").tasks("T5427, T5414").scope("D0_EQ_M derived over I84: d0 = m on 84/84 (each multiplicity copy is one S+)");
        g.N("SHARED.falign84").all("SHARED.fer_carrier84", "SHARED.commutant84").reg("ALGEBRAIC").struct("S6").tasks("T5403, T5415").scope("F_ALIGN derived over I84: Schur-Weyl on S+ (x) F (End_so10 S+ = C) gives one multiplicity space F for all components");
        g.N("SHARED.completew84").all("SHARED.fer_carrier84", "SHARED.d0m84").reg("ALGEBRAIC").struct("S6").tasks("T5428, T5414").scope("S6.completeW derived at the algebraic level: every copy is a full S+ = W (no Lorentz factor claimed)");
        g.N("P7.L5.s6_completew84").any("P7.L5.s6_completew82").any("P7.L5.s6_count81", "SHARED.completew84").struct("S6").tasks("T5414").scope("S6.completeW (Session 84): v17 routes, or S6.count with the native carrier (every copy a full W, d0 = m): X_TENSOR / D0_EQ_M no longer needed; the count is not absorbed");
        g.N("P7.L5.s6_align84").any("P7.L5.s6_align81").any("P7.L5.s6_completew84", "SHARED.falign84").struct("S6").tasks("T5415").scope("S6.align (Session 84): v16 routes, or S6.completeW with Schur-Weyl on the native carrier (F_ALIGN derived)");
        g.N("P7.L5.families84").all("P7.L5.s6_count81", "P7.L5.s6_completew84").struct("S6").tasks("T5413").scope("three chiral families on P7 (Session 84: S6.count and S6.completeW)");
        // ---- stream C: field realisation
        g.N("SHARED.ne84").reg("ALGEBRAIC").struct("S7,S8").tasks("T5429, T5430").scope("normal-bundle labels N_e: T_p = 11, N_e = 5 irreducible under P_p (gl5 commutant 1): no SEL_B projector without [SEL]");
        g.N("SHARED.transport84").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S9,S10").tasks("T5431-T5433").scope("unipotent chart transport [scope U84-GAU]: 772/772 edges, 678/678 triangles trivial holonomy, commuting transporters: no native non-abelian link field (X_GAUGE)");
        g.N("SHARED.yukawa84").reg("ALGEBRAIC").struct("S7").tasks("T5434").scope("Clifford Yukawa tensor: mult(C in S+ (x) S+) = 0, mult(V) = 1; Gamma = 0 iff adjacent on 741/741 pairs");
        // ---- stream D: D-STRAT
        g.N("SHARED.chevalley84").reg("ALGEBRAIC").struct("S1,S2").tasks("T5456").scope("native Chevalley bracket D5 / E6 / E7 / E8: Jacobi and antisymmetry failures 0");
        g.N("SHARED.theta_chars84").reg("ALGEBRAIC").struct("S1,S2").tasks("T5457").scope("Vinberg characteristics: k = 3 25 characteristics, 0 ambiguous, full-rank 17 (PROVEN_COMPUTER_ASSISTED); k = 1, 2 complete");
        g.N("SHARED.theta_k4_84").own("OPEN").reg("ALGEBRAIC").struct("S1,S2").tasks("T5458").scope("k = 4: 63 certified, 1 ambiguous characteristic (mod-p screen): full-rank 38 NUMERICAL");
        g.N("SHARED.dstrat_k5_84").own("OPEN").reg("ALGEBRAIC").struct("S1,S2").tasks("T5459-T5461").scope("k = 5 Z/5 theta group A4 x A4: Cartan dimension 2 NUMERICAL; little Weyl group BLOCKED_WITH_EXACT_REASON");
        g.N("P7.DSTRAT84").all("P7.DSTRAT83", "SHARED.chevalley84", "SHARED.theta_chars84").struct("S1,S2").tasks("T5484").scope("D-STRAT (Session 84, scoped): k = 3 complete by characteristics with the native bracket");
        g.N("P7.DSTRAT84_FULL").all("P7.DSTRAT84", "SHARED.theta_k4_84", "SHARED.dstrat_k5_84").struct("S1,S2").tasks("T5484").scope("D-STRAT complete (k = 4 exact, k = 5 little Weyl group): not reached");
        // ---- lift the consumers of selection_chain83 to selection_chain84
        LIFT.clear(); for (int s = 0; s < 11; s++) for (String d : Session83TypedGraph.structDeps83("P7")[s]) lift(g, d);
        for (String k : ACTIVE) { String[][] deps = structDeps84(k);
            for (int s = 1; s <= 11; s++) g.N(k + ".STRUCT84.S" + s).kind("STRUCT84").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).all(deps[s - 1]).tasks("T5481").scope("STRUCT component S" + s + " on " + k + " (Session 84, gate v19)");
            String[][] split = s6Split(k, deps[5]); String[] nm = {"S6_count", "S6_completeW", "S6_align"};
            for (int j = 0; j < 3; j++) g.N(k + ".STRUCT84." + nm[j]).kind("STRUCT84_S6").reg("ALGEBRAIC").level("STRUCT").struct("S6").all(split[j]).tasks("T5481").scope(nm[j] + " on " + k + " (Session 84, gate v19)");
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT84.S" + s);
            g.N(k + ".STRUCT84.GATE").kind("STRUCT84_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T5481").scope("STRUCTURAL_SM gate on " + k + " (Session 84)"); }
    }
    static String[][] structDeps84(String k) { String[][] o = Session83TypedGraph.structDeps83(k); if (!k.equals("P7")) return o;
        for (int s = 0; s < 11; s++) { String[] r = new String[o[s].length]; for (int i = 0; i < r.length; i++) r[i] = LIFT.getOrDefault(o[s][i], o[s][i]); o[s] = r; }
        o[5] = Session79TypedGraph.rep(o[5], "P7.L5.families82", "P7.L5.families84"); return o; }
    static boolean isChain(String id) { return id.matches("P7\\.L4\\.selection_chain(7[0-9]|8[0-3])"); }
    /** Lifted ids (old id -&gt; id consuming selection_chain84); identity when the closure contains no stale selection chain. */
    static final Map<String, String> LIFT = new LinkedHashMap<>();
    static String lift(Session71TypedGraph g, String id) { if (LIFT.containsKey(id)) return LIFT.get(id); if (isChain(id)) { LIFT.put(id, "P7.L4.selection_chain84"); return "P7.L4.selection_chain84"; }
        Session71TypedGraph.Node n = g.byId.get(id); if (n == null || n.kind.equals("EXT") || !n.path.equals("P7")) { LIFT.put(id, id); return id; }
        List<String> all = new ArrayList<>(); boolean ch = false; for (String d : n.all) { String e = lift(g, d); all.add(e); ch |= !e.equals(d); }
        List<List<String>> any = new ArrayList<>(); for (List<String> alt : n.any) { List<String> a2 = new ArrayList<>(); for (String d : alt) { String e = lift(g, d); a2.add(e); ch |= !e.equals(d); } any.add(a2); }
        if (!ch) { LIFT.put(id, id); return id; }
        String nid = id.replaceAll("_s83$", "") + "_s84"; Session71TypedGraph.Node c = g.N(nid).kind(n.kind).own(n.own).reg(n.regime).level(n.level).struct(n.struct).tasks("T5481").scope("Session 84 lift of " + id + " (consumes P7.L4.selection_chain84)").all(all.toArray(new String[0]));
        for (List<String> a2 : any) c.any(a2.toArray(new String[0])); c.cont(n.creq.toArray(new String[0])); c.witness(n.witness); LIFT.put(id, nid); return nid; }
    static String[][] s6Split(String k, String[] s6) { if (!k.equals("P7")) return new String[][]{s6, s6, s6};
        return new String[][]{Session79TypedGraph.rep(s6, "P7.L5.families84", "P7.L5.s6_count81"), Session79TypedGraph.rep(s6, "P7.L5.families84", "P7.L5.s6_completew84"), Session79TypedGraph.rep(s6, "P7.L5.families84", "P7.L5.s6_align84")}; }

    static void validate84(Session71TypedGraph g) {
        for (Session71TypedGraph.Node n : g.nodes) {
            for (String d : g.deps(n)) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null) { g.violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 84) { boolean cross = !n.path.equals(m.path) && !Session71TypedGraph.neutral(n.path) && !Session71TypedGraph.neutral(m.path); if (cross && !n.kind.equals("MAP")) g.violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) g.violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) g.violations.add("michel-feeds-struct:" + n.id); if (m.id.startsWith("N")) g.violations.add("depends-on-physical-gate:" + n.id); }
                if (n.session < 84 && m.session == 84) g.violations.add("old-node-depends-on-s84:" + n.id); }
            if (n.kind.equals("STRUCT84") || n.kind.equals("STRUCT84_S6")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) g.violations.add("shared-without-map:" + n.id); }
            if (n.session == 84 && n.id.startsWith("N")) g.violations.add("touches-physical-gate:" + n.id);
        }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.startsWith("STRUCT84")) for (String x : Session74TypedGraph.closure(g, n.id)) { if (Arrays.asList(Session74TypedGraph.STATS_EXCLUDED).contains(x)) g.violations.add("statistics-inconsistent-feeds-struct84:" + n.id);
            if (g.byId.get(x).kind.equals("CORRESPONDENCE")) g.violations.add("correspondence-feeds-struct:" + n.id + "<-" + x); if (x.startsWith("N")) g.violations.add("physical-gate-in-struct-closure:" + n.id); }
        Map<String, Integer> col = new HashMap<>(); for (Session71TypedGraph.Node n : g.nodes) if (g.cyc(n.id, col)) { g.violations.add("cycle:" + n.id); break; }
        for (String x : g.ext) if (Session84Premises.classOf(x) == null) g.violations.add("unclassified-premise:" + x);
        for (String x : g.ext) if (g.byId.get(x).session == 84 && !g.byId.get(x).adoption.equals("NONE")) g.violations.add("session84-premise-adopted:" + x);
    }

    private static Session79TypedGraph.Antichains AC;
    public static synchronized Session79TypedGraph.Antichains antichains() { if (AC == null) AC = new Session79TypedGraph.Antichains(spec()); return AC; }
    static int count84(Session71TypedGraph g) { int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.session == 84) c++; return c; }

    /**
     * T5481-T5482 ({@code CCDRFinitePath.gate-v19-84}). Input [query, mode] (mode 0 author; 1 all extensions; 2 none).
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #STRUCT84, #STRUCT84_GATE, #Session 84 nodes, #pre-84 nodes whose status changed vs v18, #STRUCT84_S6]; [#status 0..7, #nodes]
     * query 1: per active path: [path, status S1..S11 of Pk.STRUCT84, GATE, S6_count, S6_completeW, S6_align]
     * query 2: regression: [#pre-84 nodes changed (0), #STRUCT84 components differing from STRUCT83 (all modes), #antichain members failing re-evaluation (0), #non-minimal members (0), #EXT unclassified (0),
     *           #nodes differing in the permuted build (0), flag(edge count equal in the permuted build), #Session 84 nodes with an N-gate in their closure (0)]
     * </pre>
     */
    public static RationalMatrix typedGraph84(Rational[] in) { return Session60P1Derivation.memo("typedGraph84", in, () -> {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 2, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (q == 0) { Session71TypedGraph b = Session83TypedGraph.spec(); Session71TypedGraph.Eval be = b.eval(b.enabled(mode)); int changed = 0; for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) changed++;
            out.add(Session71TypedGraph.row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("STRUCT84"), g.count("STRUCT84_GATE"), count84(g), changed, g.count("STRUCT84_S6")));
            long[] c = new long[9]; for (Session71TypedGraph.Node n : g.nodes) c[ev.status(n.id)]++; c[8] = g.nodes.size(); out.add(Session71TypedGraph.row(c)); }
        else if (q == 1) { for (String k : ACTIVE) { long[] r = new long[16]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 11; s++) r[s] = ev.status(k + ".STRUCT84.S" + s); r[12] = ev.status(k + ".STRUCT84.GATE");
                r[13] = ev.status(k + ".STRUCT84.S6_count"); r[14] = ev.status(k + ".STRUCT84.S6_completeW"); r[15] = ev.status(k + ".STRUCT84.S6_align"); out.add(Session71TypedGraph.row(r)); } }
        else out.add(Session71TypedGraph.row(regression()));
        return Session60P1Derivation.rows(out); }); }
    public static long[] regression() { Session71TypedGraph g = spec(), b = Session83TypedGraph.spec(); Session79TypedGraph.Antichains A = antichains(); long ch = 0, diff = 0, fail = 0, nonmin = 0, uncl = 0, perm = 0, ngate = 0;
        for (int mode = 0; mode < 3; mode++) { Session71TypedGraph.Eval e1 = g.eval(g.enabled(mode)), e0 = b.eval(b.enabled(mode)); for (Session71TypedGraph.Node n : b.nodes) if (e1.status(n.id) != e0.status(n.id)) ch++;
            for (String k : ACTIVE) for (int s = 1; s <= 12; s++) { String t = s == 12 ? "GATE" : "S" + s; if (e1.status(k + ".STRUCT84." + t) != e1.status(k + ".STRUCT83." + t)) diff++; } }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT84_GATE") && n.path.equals("P7")) for (TreeSet<String> m : A.of(n.id)) { if (g.eval(m).status(n.id) > 1) fail++; for (String p : m) { Set<String> s = new HashSet<>(m); s.remove(p); if (g.eval(s).status(n.id) <= 1) nonmin++; } }
        for (String e : g.ext) if (Session84Premises.classOf(e) == null) uncl++;
        for (Session71TypedGraph.Node n : g.nodes) if (n.session == 84) for (String x : Session74TypedGraph.closure(g, n.id)) if (x.startsWith("N")) { ngate++; break; }
        Session71TypedGraph pg = buildPermuted(); for (int mode = 0; mode < 3; mode++) { Session71TypedGraph.Eval e1 = g.eval(g.enabled(mode)), e2 = pg.eval(pg.enabled(mode)); for (Session71TypedGraph.Node n : g.nodes) if (e1.status(n.id) != e2.status(n.id)) perm++; }
        return new long[]{ch, diff, fail, nonmin, uncl, perm, pg.edges() == g.edges() ? 1 : 0, ngate}; }
}
