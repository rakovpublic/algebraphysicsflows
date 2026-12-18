package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 86 (T5681-T5850) typed graph v21 (PR-GATE-21): the Session 85 graph v20 rebuilt fresh (every pre-Session-86 node unchanged) plus the Session 86 nodes:
 * candidate premises X.NPU.P7, X.MAX_INSTABILITY.P7, X.FSB.P7 (adoption NONE), theorem nodes certified by registered operations (npu-86, npu-deg-86, fsb-86),
 * the three route nodes mirroring the A3 route P7.L4.x14_content78 with A3 replaced, P7.L4.selection_chain86 = any(selection_chain84, routes), block nodes for B..F,
 * and the STRUCT86 tier (STRUCT85 dependencies with every consumer of selection_chain84 lifted to selection_chain86). The Stream T node keeps no dependants.
 */
public final class Session86TypedGraph {
    private Session86TypedGraph() {}
    public static final String[] ACTIVE = Session71TypedGraph.ACTIVE;
    public static final String TRANSITION = Session85TypedGraph.TRANSITION;
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }
    static Session71TypedGraph build() { Session71TypedGraph g = Session85TypedGraph.build(); g.currentSession = 86; session86(g); g.flush(); validate86(g); return g; }
    static Session71TypedGraph buildPermuted() { Session71TypedGraph g = Session85TypedGraph.build(); g.currentSession = 86; session86(g); Collections.reverse(g.pending); g.flush(); validate86(g); return g; }
    static final String[] ROUTE_BASE = {"P7.L4.a1_77", "X.X23a.P7", "SHARED.line_constancy78", "P7.L4.vertex_star75", "SHARED.isotropy77"};
    static String[] route(String... extra) { List<String> o = new ArrayList<>(Arrays.asList(ROUTE_BASE)); o.addAll(Arrays.asList(extra)); return o.toArray(new String[0]); }

    static void session86(Session71TypedGraph g) {
        g.N("X.NPU.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T5696, T5703").scope("NPU: every vertex star of the P7 complex has equal neighbour planes; equivalent to A3 for every r (npu-86); TARGET_SHAPED, adoption NONE (AD-64 NOT YET)");
        g.N("X.MAX_INSTABILITY.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T5698").scope("MAX_INSTABILITY: every vertex star attains max DEG_G = 6/5; equivalent to NPU (npu-deg-86); TARGET_SHAPED, adoption NONE");
        g.N("X.FSB.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T5699").scope("FSB: fold-to-star bridge (FSB-FREE / FSB-SFRAME); implies NPU (fsb-86); CONDITIONAL_ON_PRINCIPLE only (AD-60); adoption NONE");
        // ---- Block B theorems (certified by registered operations)
        g.N("SHARED.npu_theorem86").reg("ALGEBRAIC").struct("S1,S2").tasks("T5696-T5697").scope("npu-86: NPU iff A3 iff LINE iff dim span{u_i} = 1 for every r (symbolic: L_vac = 0 + V*, N_i = 0 + M(u_i)^0, M(u) = M(u') iff u ~ u'); census 84/84; moment-map equality conditional on H (npu-mm-86)");
        g.N("SHARED.deg_theorem86").reg("ALGEBRAIC").struct("S1,S2").tasks("T5698").scope("npu-deg-86: max_{|I| = k} |chi_I|^2 / k^2 = 6/5 only for k = 1 (exact enumeration of 1023 subsets), so DEG_G = 6/5 iff NPU; DEG_T is representative-dependent (7/10 at e1 ^ (e2 + e3))");
        g.N("SHARED.fsb_theorem86").reg("ALGEBRAIC").struct("S1,S2").tasks("T5699, T5704").scope("fsb-86: FSB-FREE => NPU and FSB-SFRAME => NPU on all 16 complexes of U85-CX + U86-CX; NPU everywhere => FSB-FREE; CX86-2COMP: NPU everywhere, FSB-SFRAME fails");
        g.N("SHARED.sel_native86").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T5703, T5797-T5798").scope("[SEL] over I86^{<=3}: closure complete (257078 terms x 84 stars), no term derives NPU (countermodel CM-NPU on every cell): NO_GO_SCOPED[I86^{<=3}]");
        g.N("P7.L4.npu_chain86").all(route("X.NPU.P7", "SHARED.npu_theorem86")).struct("S1,S2").tasks("T5696, T5799").scope("selection by NPU (mirror of x14_content78 with A3 replaced by NPU + the npu-86 theorem)");
        g.N("P7.L4.maxinst_chain86").all(route("X.MAX_INSTABILITY.P7", "SHARED.deg_theorem86", "SHARED.npu_theorem86")).struct("S1,S2").tasks("T5698, T5799").scope("selection by MAX_INSTABILITY (DEG_G theorem then NPU theorem)");
        g.N("P7.L4.fsb_chain86").all(route("X.FSB.P7", "SHARED.fsb_theorem86", "SHARED.npu_theorem86")).struct("S1,S2").tasks("T5699, T5799").scope("selection by FSB (FSB => NPU certified on U85-CX + U86-CX, then NPU theorem); CONDITIONAL_ON_PRINCIPLE");
        g.N("P7.L4.selection_chain86").any("P7.L4.selection_chain84").any("P7.L4.npu_chain86").any("P7.L4.maxinst_chain86").any("P7.L4.fsb_chain86").struct("S1,S2,S3,S4,S5,S7,S8,S9,S11").tasks("T5799").scope("P7 selection chain (Session 86)");
        // ---- Block C
        g.N("SHARED.bwb86").reg("ALGEBRAIC").struct("S6").tasks("T5721-T5734").scope("AD-62 bundles on OG+(5,10): 189 tuples, 147 distinct weights, BWB on native D5 (71 non-singular), Atiyah-Bott agreement 147/147 (bundle and Dirac twist); no |chi| = 3, no Dirac kernel of dimension 3");
        g.N("SHARED.fam_terminal86").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6").tasks("T5735").scope("[FAM]: no native family object of multiplicity 3 in I86^{<=3} + AD-62 + FL86: NO_GO_SCOPED");
        // ---- Block D
        g.N("SHARED.building86").reg("ALGEBRAIC").struct("S9,S10").tasks("T5746-T5760").scope("U86-BLD: so(10) = span [c_a, c_b], vertex stabiliser 35, edge algebra 28 on 129 edges; Hom_h vanishes for TAUT, DUAL, L2, SPLINE; End_h(S+) = 1 (identity, trivial holonomy)");
        g.N("SHARED.gauge_terminal86").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S9,S10").tasks("T5762").scope("X_GAUGE: no fibre lift passes S1-S5 with non-trivial holonomy: NO_GO_SCOPED[U86-BLD x FL86]; projection is not a connection (AD-61)");
        g.N("SHARED.selb86").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S7,S8").tasks("T5751").scope("SEL_B: N = L_x cap L_y has no h_xy-invariant complement in L_x on any of 129 edges: filtration only, no native splitting");
        // ---- Block E
        g.N("SHARED.theta_k4_dual86").reg("ALGEBRAIC").struct("S1,S2").tasks("T5772").scope("k = 4: exact left-null certificate y M = 0, y . h = 6 at an open-orbit e (exact rank 12): the ambiguous candidate is rejected exactly");
        g.N("SHARED.theta_normaliser86").reg("ALGEBRAIC").struct("S1,S2").tasks("T5771").scope("Z_W(w): 600 stored integer matrices, closed, root-preserving, 48 reflections, degrees 20, 30; G0 realisation MODULO[Springer-Vinberg]");
        g.N("SHARED.theta_k5_nilp86").reg("ALGEBRAIC").struct("S1,S2").tasks("T5773").scope("k = 5 nilpotent: 106 certified characteristics, 0 ambiguous (exact triples / exact rejections); orbit correspondence MODULO[Vinberg]");
        g.N("SHARED.theta_k5_mixed86").own("BLOCKED").reg("ALGEBRAIC").struct("S1,S2").tasks("T5774, T5776").scope("k = 5 mixed orbits, j-invariant separation and component groups: BLOCKED_WITH_EXACT_REASON (no native algorithm)");
        g.N("P7.DSTRAT86").all("P7.DSTRAT85", "SHARED.theta_k4_dual86", "SHARED.theta_normaliser86", "SHARED.theta_k5_nilp86").struct("S1,S2").tasks("T5785").scope("D-STRAT (Session 86): k <= 4 complete with dual certificate, k = 5 nilpotent classification");
        g.N("P7.DSTRAT86_FULL").all("P7.DSTRAT86", "SHARED.theta_k5_mixed86").struct("S1,S2").tasks("T5785").scope("D-STRAT complete including mixed orbits: not reached");
        // ---- STRUCT86
        LIFT.clear(); for (int s = 0; s < 11; s++) for (String d : Session85TypedGraph.structDeps85("P7")[s]) lift(g, d); for (String[] sp : Session85TypedGraph.s6Split("P7", Session85TypedGraph.structDeps85("P7")[5])) for (String d : sp) lift(g, d);
        for (String k : ACTIVE) { String[][] deps = structDeps86(k);
            for (int s = 1; s <= 11; s++) g.N(k + ".STRUCT86.S" + s).kind("STRUCT86").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).all(deps[s - 1]).tasks("T5805").scope("STRUCT component S" + s + " on " + k + " (Session 86, gate v21)");
            String[][] split = s6Split86(k); String[] nm = {"S6_count", "S6_completeW", "S6_align"};
            for (int j = 0; j < 3; j++) g.N(k + ".STRUCT86." + nm[j]).kind("STRUCT86_S6").reg("ALGEBRAIC").level("STRUCT").struct("S6").all(split[j]).tasks("T5805").scope(nm[j] + " on " + k + " (Session 86, gate v21)");
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT86.S" + s);
            g.N(k + ".STRUCT86.GATE").kind("STRUCT86_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T5805").scope("STRUCTURAL_SM gate on " + k + " (Session 86)"); }
    }
    static final Map<String, String> LIFT = new LinkedHashMap<>();
    static String lift(Session71TypedGraph g, String id) { if (LIFT.containsKey(id)) return LIFT.get(id); if (id.equals("P7.L4.selection_chain84")) { LIFT.put(id, "P7.L4.selection_chain86"); return "P7.L4.selection_chain86"; }
        Session71TypedGraph.Node n = g.byId.get(id); if (n == null || n.kind.equals("EXT") || !n.path.equals("P7")) { LIFT.put(id, id); return id; }
        List<String> all = new ArrayList<>(); boolean ch = false; for (String d : n.all) { String e = lift(g, d); all.add(e); ch |= !e.equals(d); }
        List<List<String>> any = new ArrayList<>(); for (List<String> alt : n.any) { List<String> a2 = new ArrayList<>(); for (String d : alt) { String e = lift(g, d); a2.add(e); ch |= !e.equals(d); } any.add(a2); }
        if (!ch) { LIFT.put(id, id); return id; }
        String nid = id.replaceAll("_s8[34]$", "") + "_s86"; Session71TypedGraph.Node c = g.N(nid).kind(n.kind).own(n.own).reg(n.regime).level(n.level).struct(n.struct).tasks("T5805").scope("Session 86 lift of " + id + " (consumes P7.L4.selection_chain86)").all(all.toArray(new String[0]));
        for (List<String> a2 : any) c.any(a2.toArray(new String[0])); c.cont(n.creq.toArray(new String[0])); c.witness(n.witness); LIFT.put(id, nid); return nid; }
    static String[] liftAll(String[] a) { String[] r = new String[a.length]; for (int i = 0; i < a.length; i++) r[i] = LIFT.getOrDefault(a[i], a[i]); return r; }
    static String[][] structDeps86(String k) { String[][] o = Session85TypedGraph.structDeps85(k); if (!k.equals("P7")) return o; for (int s = 0; s < 11; s++) o[s] = liftAll(o[s]); return o; }
    static String[][] s6Split86(String k) { String[][] s = Session85TypedGraph.s6Split(k, Session85TypedGraph.structDeps85(k)[5]); if (!k.equals("P7")) return s; for (int j = 0; j < 3; j++) s[j] = liftAll(s[j]); return s; }

    static void validate86(Session71TypedGraph g) {
        for (Session71TypedGraph.Node n : g.nodes) {
            for (String d : g.deps(n)) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null) { g.violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 86) { boolean cross = !n.path.equals(m.path) && !Session71TypedGraph.neutral(n.path) && !Session71TypedGraph.neutral(m.path); if (cross && !n.kind.equals("MAP")) g.violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) g.violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) g.violations.add("michel-feeds-struct:" + n.id); if (m.id.startsWith("N")) g.violations.add("depends-on-physical-gate:" + n.id); }
                if (n.session < 86 && m.session == 86) g.violations.add("old-node-depends-on-s86:" + n.id);
                if (d.equals(TRANSITION)) g.violations.add("transition-has-dependant:" + n.id); }
            if (n.kind.equals("STRUCT86") || n.kind.equals("STRUCT86_S6")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) g.violations.add("shared-without-map:" + n.id); }
            if (n.session == 86 && n.id.startsWith("N")) g.violations.add("touches-physical-gate:" + n.id);
        }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.startsWith("STRUCT86")) for (String x : Session74TypedGraph.closure(g, n.id)) { if (Arrays.asList(Session74TypedGraph.STATS_EXCLUDED).contains(x)) g.violations.add("statistics-inconsistent-feeds-struct86:" + n.id);
            if (g.byId.get(x).kind.equals("CORRESPONDENCE")) g.violations.add("correspondence-feeds-struct:" + n.id + "<-" + x); if (x.startsWith("N")) g.violations.add("physical-gate-in-struct-closure:" + n.id); if (x.equals(TRANSITION)) g.violations.add("transition-in-struct-closure:" + n.id); }
        Map<String, Integer> col = new HashMap<>(); for (Session71TypedGraph.Node n : g.nodes) if (g.cyc(n.id, col)) { g.violations.add("cycle:" + n.id); break; }
        for (String x : g.ext) if (Session86Premises.classOf(x) == null) g.violations.add("unclassified-premise:" + x);
        for (String x : g.ext) if (g.byId.get(x).session == 86 && !g.byId.get(x).adoption.equals("NONE")) g.violations.add("session86-premise-adopted:" + x);
    }

    private static Session79TypedGraph.Antichains AC;
    public static synchronized Session79TypedGraph.Antichains antichains() { if (AC == null) AC = new Session79TypedGraph.Antichains(spec()); return AC; }
    static int count86(Session71TypedGraph g) { int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.session == 86) c++; return c; }

    /**
     * T5805, T5816 ({@code CCDRFinitePath.gate-v21}). Input [query, mode] (mode 0 author; 1 all extensions; 2 none).
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #STRUCT86, #STRUCT86_GATE, #Session 86 nodes, #pre-86 nodes whose status changed vs v20, #STRUCT86_S6, #CCDR_DIMENSIONAL_TRANSITION]; [#status 0..7, #nodes, 0]
     * query 1: per active path: [path, status S1..S11 of Pk.STRUCT86, GATE, S6_count, S6_completeW, S6_align]
     * query 2: regression: [#pre-86 nodes changed (0), #STRUCT86 components differing from STRUCT85 (all modes), #antichain members failing re-evaluation (0), #non-minimal members (0), #EXT unclassified (0),
     *           #nodes differing in the permuted build (0), flag(edge count equal in the permuted build), #Session 86 nodes with an N-gate in their closure (0), #nodes depending on the transition node (0)]
     * </pre>
     */
    public static RationalMatrix gateV21(Rational[] in) { return Session60P1Derivation.memo("gateV21", in, () -> {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 2, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (q == 0) { Session71TypedGraph b = Session85TypedGraph.spec(); Session71TypedGraph.Eval be = b.eval(b.enabled(mode)); int changed = 0; for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) changed++;
            out.add(Session71TypedGraph.row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("STRUCT86"), g.count("STRUCT86_GATE"), count86(g), changed, g.count("STRUCT86_S6"), g.count("CCDR_DIMENSIONAL_TRANSITION")));
            long[] c = new long[10]; for (Session71TypedGraph.Node n : g.nodes) c[ev.status(n.id)]++; c[8] = g.nodes.size(); out.add(Session71TypedGraph.row(c)); }
        else if (q == 1) { for (String k : ACTIVE) { long[] r = new long[16]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 11; s++) r[s] = ev.status(k + ".STRUCT86.S" + s); r[12] = ev.status(k + ".STRUCT86.GATE");
                r[13] = ev.status(k + ".STRUCT86.S6_count"); r[14] = ev.status(k + ".STRUCT86.S6_completeW"); r[15] = ev.status(k + ".STRUCT86.S6_align"); out.add(Session71TypedGraph.row(r)); } }
        else out.add(Session71TypedGraph.row(regression()));
        return Session60P1Derivation.rows(out); }); }
    public static long[] regression() { Session71TypedGraph g = spec(), b = Session85TypedGraph.spec(); Session79TypedGraph.Antichains A = antichains(); long ch = 0, diff = 0, fail = 0, nonmin = 0, uncl = 0, perm = 0, ngate = 0, tdep = 0;
        for (int mode = 0; mode < 3; mode++) { Session71TypedGraph.Eval e1 = g.eval(g.enabled(mode)), e0 = b.eval(b.enabled(mode)); for (Session71TypedGraph.Node n : b.nodes) if (e1.status(n.id) != e0.status(n.id)) ch++;
            for (String k : ACTIVE) for (int s = 1; s <= 12; s++) { String t = s == 12 ? "GATE" : "S" + s; if (e1.status(k + ".STRUCT86." + t) != e1.status(k + ".STRUCT85." + t)) diff++; } }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT86_GATE") && n.path.equals("P7")) for (TreeSet<String> m : A.of(n.id)) { if (g.eval(m).status(n.id) > 1) fail++; for (String p : m) { Set<String> s = new HashSet<>(m); s.remove(p); if (g.eval(s).status(n.id) <= 1) nonmin++; } }
        for (String e : g.ext) if (Session86Premises.classOf(e) == null) uncl++;
        for (Session71TypedGraph.Node n : g.nodes) { if (n.session == 86) for (String x : Session74TypedGraph.closure(g, n.id)) if (x.startsWith("N")) { ngate++; break; } if (g.deps(n).contains(TRANSITION)) tdep++; }
        Session71TypedGraph pg = buildPermuted(); for (int mode = 0; mode < 3; mode++) { Session71TypedGraph.Eval e1 = g.eval(g.enabled(mode)), e2 = pg.eval(pg.enabled(mode)); for (Session71TypedGraph.Node n : g.nodes) if (e1.status(n.id) != e2.status(n.id)) perm++; }
        return new long[]{ch, diff, fail, nonmin, uncl, perm, pg.edges() == g.edges() ? 1 : 0, ngate, tdep}; }
}
