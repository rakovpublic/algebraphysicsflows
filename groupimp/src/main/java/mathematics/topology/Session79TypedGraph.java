package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 79 (T4491-T4660, structural mode AD-13) typed graph v14: the Session 78 graph (rebuilt fresh, every pre-Session-79 node unchanged)
 * plus the Session 79 nodes (N-DIST test, full-W line constancy, global group, S10-ALG under X-GAUGE, S10-COMP, SEL-B, normal carrier,
 * S9-ALG, S11-ALG, Yukawa space, X-TENSOR, MAP-L, family audit) and the STRUCT79 tier {@code Pk.STRUCT79.S1..S11 / GATE}.
 * <p>Gate v14 (PR-GATE-14): besides the Session 68 status propagation, every node carries its <b>antichain</b> - the set of minimal extension
 * sets under which it holds (the minimal DNF of the monotone pass formula: INPUT x gives {{x}}, a non-PROVED own claim or a NUMERICAL /
 * continuum-blocked dependency gives the empty antichain, all_of is the minimised product and any_of the minimised union). The
 * non-target-shaped (NTS) column keeps only antichain members without a TARGET_SHAPED premise (PR-TS-1 classes, author decision AD-22).
 */
public final class Session79TypedGraph {
    private Session79TypedGraph() {}
    public static final String[] ACTIVE = Session71TypedGraph.ACTIVE;
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }
    static int before;

    static Session71TypedGraph build() { Session71TypedGraph g = Session78TypedGraph.build(); before = g.nodes.size(); g.currentSession = 79; session79(g); g.flush(); validate79(g, before); return g; }

    static void session79(Session71TypedGraph g) {
        // ---- register v14 additions (adoption NONE; AD-18..AD-22)
        g.N("X.N_DIST.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T4506, T4510").scope("N-DIST: adjacent vertices carry projectively distinct labels (preregistered PR-NDIST-1, GENERIC)");
        g.N("X.T_COLL.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T4510").scope("T-COLL: the three labels of every triangle are collinear; equivalent to A3 under N-DIST on complexes with connected links (TARGET_SHAPED by R1)");
        g.N("X.SEL_B.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S7,S8,S9,S11").tasks("T4561").scope("SEL-B: bosonic Lorentz-scalar W-valued selector field with A1 backgrounds and normal fluctuations (PR-SELB-1)");
        g.N("X.X_GAUGE.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S10").tasks("T4540").scope("X-GAUGE: independent G''-valued link field, G'' = stabiliser of the selected background, standard lattice transformation law (PR-S10A-1)");
        g.N("X.X_TENSOR.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S3,S7,S8").tasks("T4586").scope("X-TENSOR: fermionic matter field valued in S_L (x) W, one copy (PR-XT-1)");
        // ---- Blocks A-B
        g.N("SHARED.pure_planes79").reg("ALGEBRAIC").struct("S1,S2").tasks("T4507, T4518").scope("full-W pure subspaces: 56 maximal weight cliques (16 P^4, 40 P^3); the line l lies in pure planes (e.g. span(e1, e2, w3))");
        g.N("SHARED.ndist_route79").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T4506, T4510").scope("A1 + N-DIST does not imply A3: moment-curve labels e1 + t e2 + t^2 w_c satisfy A1 and N-DIST on strips [3,3], [4,3], [4,4] with every star spanning a plane");
        g.N("SHARED.line_constancy79").reg("ALGEBRAIC").struct("S1,S2").tasks("T4508").scope("full W: under A3 + N-DIST the star line is constant on connected components (exhaustive 8-label alphabet on [3,3]: 402 configurations, all constant)");
        g.N("SHARED.global_group79").reg("ALGEBRAIC").struct("S2,S4,S5").tasks("T4512-T4516").scope("G'' = Stab_Spin10(e1, l) connected (pi_0 = 1); pi_1 = Z; G'' = (SU3 x SU2 x U1)/Z6 (Lambda_rep / (Lambda_cor + Z Y0) = Z6); Y0 = 6Y; anomalies vanish; 4 doublets");
        g.N("P7.L4.ndist_chain79").all("SHARED.ndist_route79", "P7.L4.a1_77", "X.X23a.P7", "X.N_DIST.P7").struct("S1,S2").tasks("T4506").scope("selection from A1 + N-DIST alone (fails: countermodel)");
        g.N("P7.L4.tcoll_chain79").all("P7.L4.a1_77", "X.X23a.P7", "X.N_DIST.P7", "X.T_COLL.P7", "SHARED.line_constancy79", "P7.L4.vertex_star75", "SHARED.isotropy77").struct("S1,S2").tasks("T4510").scope("selection from A1 + N-DIST + T-COLL");
        g.N("P7.L4.ndist_a3_chain79").all("P7.L4.a1_77", "X.X23a.P7", "X.N_DIST.P7", "X.A3.P7", "SHARED.line_constancy79", "P7.L4.vertex_star75", "SHARED.isotropy77").struct("S1,S2").tasks("T4508").scope("selection from A1 + N-DIST + A3 (one line per component)");
        g.N("SHARED.x14_content75_gap79").own("FALSIFIED").reg("ALGEBRAIC").struct("S1,S2").tasks("T4507, T4531").scope("erratum: the Session 75 implication X22 + X23a + X23b => one line per vertex star (P7.L4.x14_content75) is refuted: labels on the pure plane span(e1, e2, w3) satisfy X22, X23a and X23b (every affine combination stays pure) while stars span the plane");
        g.N("P7.L4.x14_content75_79").all("SHARED.x14_content75_gap79", "P7.L4.x14_content75").struct("S1,S2").tasks("T4531").scope("the Session 75 route re-read under the Session 79 erratum (never holds)");
        g.N("P7.L4.selection_chain79").any("X.X14").any("P7.L4.x14_content78").any("P7.L4.maxiso_chain78").any("P7.L4.fold_chain78").any("P7.L4.x14_content75_79").any("P7.L4.ndist_chain79").any("P7.L4.tcoll_chain79").any("P7.L4.ndist_a3_chain79").struct("S1,S2,S3,S4,S5,S7,S8,S9,S11").tasks("T4533").scope("P7 selection chain (Session 79)");
        // ---- Block C
        g.N("SHARED.gauge79").reg("ALGEBRAIC").struct("S10").tasks("T4536-T4547").scope("exact G'' links exp(pi/2 X) = sum i^n P_n, non-commuting plaquette holonomies, covariance, Bianchi identity, trivial bundle over the strip (H^2 = 0)");
        g.N("SHARED.s10comp79").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S10").tasks("T4539").scope("S10-COMP: every member of the Hom_h(m, h) family (dim 2) has Abelian restricted holonomy on the fixed-line sub-orbit (span of all curvature coefficients: 2-dim, central)");
        g.N("P7.L1.s10_alg79").all("SHARED.gauge79", "SHARED.global_group79", "X.X_GAUGE.P7", "P7.L4.selection_chain79").struct("S10").tasks("T4541").scope("S10-ALG on P7: CONDITIONAL_ON[X-GAUGE + selection premises]");
        g.N("P7.L1.s10_comp79").all("SHARED.s10comp79", "P7.L4.selection_chain79").struct("S10").tasks("T4539").scope("S10 from pulled-back invariant connections (NO_GO_SCOPED over the family)");
        // ---- Block D
        g.N("SHARED.selb79").reg("ALGEBRAIC").struct("S1,S7,S9,S11").tasks("T4561, T4566").scope("SEL-B => X22-BG; SEL-B and X-TENSOR => X20; X22-BG and X20 and A1 do not imply SEL-B (Lorentz-scalar clause): strict");
        g.N("SHARED.normal79").reg("ALGEBRAIC").struct("S7,S9,S11").tasks("T4562, T4567-T4569").scope("N_e = W / T_e C (5) = (1,2)_{-3} + (3bar,1)_{2}; End_g''(N_e) = 2; unique doublet projector");
        g.N("SHARED.s9alg79").reg("ALGEBRAIC").struct("S9").tasks("T4564, T4573").scope("S9-ALG: Stab_g''(v) = su3 + u1 (9), single orbit on S^3, 3 coset directions (2 charged, 1 neutral), Q = T3 + Y with 3Q spectrum {-3, -2^3, -1^3, 0^2, 1^3, 2^3, 3}");
        g.N("SHARED.s11alg79").reg("ALGEBRAIC").struct("S11").tasks("T4565").scope("S11-ALG inventory: native doublet / triplet separation in N_e (unique projector), triplet (6y = 2) inventoried, no mass ordering");
        g.N("SHARED.yukawa79").reg("ALGEBRAIC").struct("S8").tasks("T4563, T4570-T4572").scope("Hom_g''(W W N_e, C) = 8 (Sym 4, Lambda 4); with the conjugate carrier 9 (Sym 5, Lambda 4)");
        g.N("P7.L1.selector_carrier79").any("P7.L1.selector_carrier73").any("SHARED.selb79", "X.SEL_B.P7").struct("S1,S7").tasks("T4562").scope("bosonic selector carrier on P7 (X20 route or SEL-B)");
        g.N("P7.L4.normal_carrier79").any("SHARED.normal78", "SHARED.normal79", "X.SEL_B.P7", "X.X_TENSOR.P7").any("SHARED.normal78", "X.X22_BG.P7", "X.X20.P7").struct("S7").tasks("T4562").scope("normal Higgs-like carrier: SEL-B + X-TENSOR, or X22-BG + X20");
        g.N("P7.L4.s9_alg79").all("SHARED.s9alg79", "SHARED.normal79", "SHARED.selb79", "X.SEL_B.P7", "P7.L4.selection_chain79").struct("S9").tasks("T4564").scope("S9-ALG on P7: CONDITIONAL_ON[SEL-B + selection premises]");
        g.N("P7.L4.s11_alg79").all("SHARED.s11alg79", "SHARED.normal79", "X.SEL_B.P7", "P7.L4.selection_chain79").struct("S11").tasks("T4565").scope("S11-ALG on P7 (Session 79 operative definition)");
        g.N("P7.L6.yukawa79").all("SHARED.yukawa79", "X.SEL_B.P7", "X.X_TENSOR.P7", "P7.L4.selection_chain79").struct("S8").tasks("T4563").scope("structural Yukawa space on P7");
        g.N("P1.L4.s9_alg79").all("P1.L4.one_higgs_doublet_selected").struct("S9").tasks("T4564, T4639").scope("S9-ALG on P1: needs a doublet carrier; natively none (one_higgs_doublet NO_GO_SCOPED), H1 otherwise");
        for (String k : new String[]{"P8", "P9"}) g.N(k + ".L4.s11_alg79").all("SHARED.s11alg79", "SHARED.normal79", "X.X20." + k, k + ".L4.line_selection74").struct("S11").tasks("T4575").scope("S11-ALG on " + k + " (uniform operative definition AD-11): needs the selected line, which fails at " + k + ".L4.line_rule74");
        g.N("P1.L4.s11_alg79").all("P1.L4.one_higgs_doublet_selected").struct("S11").tasks("T4565, T4639").scope("S11-ALG on P1: needs a doublet carrier (same blocker)");
        // ---- Blocks E, F
        g.N("SHARED.xtensor79").reg("ALGEBRAIC").struct("S3").tasks("T4586-T4588, T4594").scope("S_L (x) W carrier; W not iso W* (chiral); Hom_g''(Sym^2 W, C) = 1 (rank 1, nu^c channel), Lambda^2: 0");
        g.N("SHARED.mapl79").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S3").tasks("T4589").scope("MAP-L: the centraliser of g'' in k is Abelian (3), so no nonzero so(1,3) -> k commuting with g'' exists");
        g.N("SHARED.family79").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6").tasks("T4606, T4607, T4609").scope("families: one independent elementary fermionic carrier (X-TENSOR), no native Grassmann builder; bounded-degree multiplicities (up to 6) are composites, not species");
        g.N("P7.L4.s3_real79").any("SHARED.xtensor79", "X.X_TENSOR.P7").any("SHARED.mapl79").struct("S3").tasks("T4589").scope("S3-REAL: the chiral content is realised on a Lorentz-spinor carrier (X-TENSOR); the MAP-L route is NO_GO");
        g.N("P7.L5.families79").any("P7.L5.families78").any("SHARED.family79").struct("S6").tasks("T4609").scope("three chiral families on P7 (Session 79)");
        // ---- STRUCT79 tier
        for (String k : ACTIVE) { String[][] deps = structDeps79(k);
            for (int s = 1; s <= 11; s++) g.N(k + ".STRUCT79.S" + s).kind("STRUCT79").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).all(deps[s - 1]).tasks("T4636, T4646").scope("STRUCT component S" + s + " on " + k + " (Session 79, gate v14)");
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT79.S" + s);
            g.N(k + ".STRUCT79.GATE").kind("STRUCT79_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T4636, T4646").scope("STRUCTURAL_SM gate on " + k + " (Session 79)"); }
    }
    static String[] rep(String[] a, String x, String y) { return Session74TypedGraph.replace(a, x, y); }
    static String[] add(String[] a, String x) { return Session78TypedGraph.add(a, x); }
    static String[][] structDeps79(String k) {
        String[][] o = Session78TypedGraph.structDeps78(k);
        if (k.equals("P1")) { o[8] = new String[]{"P1.L4.s9_alg79"}; o[10] = new String[]{"P1.L4.s11_alg79"}; return o; }
        if (!k.equals("P7")) { o[10] = new String[]{"MAP.SHARED->" + k, k + ".L4.s11_alg79"}; return o; }
        for (int s = 0; s < 11; s++) { o[s] = rep(o[s], "P7.L4.selection_chain78", "P7.L4.selection_chain79"); o[s] = rep(o[s], "P7.L1.selector_carrier73", "P7.L1.selector_carrier79"); }
        o[2] = add(o[2], "P7.L4.s3_real79");
        o[5] = rep(o[5], "P7.L5.families78", "P7.L5.families79");
        o[6] = add(o[6], "P7.L4.normal_carrier79");
        o[7] = add(o[7], "P7.L6.yukawa79");
        o[8] = new String[]{"MAP.SHARED->P7", "P7.L4.selection_chain79", "P7.L4.s9_alg79"};
        o[9] = new String[]{"P7.L1.s10_alg79"};
        o[10] = new String[]{"MAP.SHARED->P7", "P7.L4.s11_alg79"};
        return o;
    }

    static void validate79(Session71TypedGraph g, int before) {
        for (Session71TypedGraph.Node n : g.nodes) {
            for (String d : g.deps(n)) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null) { g.violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 79) { boolean cross = !n.path.equals(m.path) && !Session71TypedGraph.neutral(n.path) && !Session71TypedGraph.neutral(m.path); if (cross && !n.kind.equals("MAP")) g.violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) g.violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) g.violations.add("michel-feeds-struct:" + n.id); }
                if (n.session < 79 && m.session == 79) g.violations.add("old-node-depends-on-s79:" + n.id); }
            if (n.kind.equals("STRUCT79")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) g.violations.add("shared-without-map:" + n.id); }
        }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT79")) for (String x : Session74TypedGraph.closure(g, n.id)) { if (Arrays.asList(Session74TypedGraph.STATS_EXCLUDED).contains(x)) g.violations.add("statistics-inconsistent-feeds-struct79:" + n.id);
            if (g.byId.get(x).kind.equals("CORRESPONDENCE")) g.violations.add("correspondence-feeds-struct:" + n.id + "<-" + x); }
        Map<String, Integer> col = new HashMap<>(); for (Session71TypedGraph.Node n : g.nodes) if (g.cyc(n.id, col)) { g.violations.add("cycle:" + n.id); break; }
        for (String x : g.ext) if (Session79Premises.classOf(x) == null) g.violations.add("unclassified-premise:" + x);
    }

    // -------------------------------------------------------------------------------------------------------------------------------- gate v14: antichains
    public static final class Antichains {
        final Session71TypedGraph g; final Map<String, List<TreeSet<String>>> memo = new HashMap<>();
        Antichains(Session71TypedGraph g) { this.g = g; }
        public List<TreeSet<String>> of(String id) { List<TreeSet<String>> r = memo.get(id); if (r != null) return r; Session71TypedGraph.Node n = g.byId.get(id); List<TreeSet<String>> out;
            if (n == null) out = new ArrayList<>(); else switch (n.own) {
                case "INPUT": out = new ArrayList<>(); out.add(new TreeSet<>(Collections.singleton(id))); break;
                case "PROVED": { out = unit(); for (String d : n.all) { out = product(out, dep(n, d)); if (out.isEmpty()) break; }
                    if (!out.isEmpty() && !n.any.isEmpty()) { List<TreeSet<String>> u = new ArrayList<>(); for (List<String> alt : n.any) { List<TreeSet<String>> p = unit(); for (String d : alt) { p = product(p, dep(n, d)); if (p.isEmpty()) break; } u.addAll(p); } out = product(out, minimise(u)); }
                    break; }
                default: out = new ArrayList<>(); }
            memo.put(id, out); return out; }
        List<TreeSet<String>> dep(Session71TypedGraph.Node n, String d) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null || (n.creq.contains(d) && !m.regime.equals("CONTINUUM"))) return new ArrayList<>(); return of(d); }
        static List<TreeSet<String>> unit() { List<TreeSet<String>> u = new ArrayList<>(); u.add(new TreeSet<>()); return u; }
        static List<TreeSet<String>> product(List<TreeSet<String>> a, List<TreeSet<String>> b) { if (a.isEmpty() || b.isEmpty()) return new ArrayList<>(); List<TreeSet<String>> o = new ArrayList<>();
            for (TreeSet<String> x : a) for (TreeSet<String> y : b) { TreeSet<String> z = new TreeSet<>(x); z.addAll(y); o.add(z); } return minimise(o); }
        static List<TreeSet<String>> minimise(List<TreeSet<String>> s) { List<TreeSet<String>> sorted = new ArrayList<>(new LinkedHashSet<>(s)); sorted.sort(Comparator.comparingInt((TreeSet<String> x) -> x.size()).thenComparing(x -> String.join(",", x)));
            List<TreeSet<String>> o = new ArrayList<>(); for (TreeSet<String> x : sorted) { boolean dom = false; for (TreeSet<String> y : o) if (x.containsAll(y)) { dom = true; break; } if (!dom) o.add(x); } return o; }
        /** Members avoiding every TARGET_SHAPED premise. */
        public List<TreeSet<String>> nts(String id) { List<TreeSet<String>> o = new ArrayList<>(); for (TreeSet<String> x : of(id)) { boolean ok = true; for (String p : x) if ("TARGET_SHAPED".equals(Session79Premises.classOf(p))) ok = false; if (ok) o.add(x); } return o; }
    }
    private static Antichains AC;
    public static synchronized Antichains antichains() { if (AC == null) AC = new Antichains(spec()); return AC; }

    /** NTS status code: 0/1 as in the all-extension column when an NTS member exists; 5 (UNDERDETERMINED, scoped) when every member needs a TARGET_SHAPED premise; else the all-extension failure code. */
    public static int ntsStatus(String id) { Session71TypedGraph g = spec(); Session71TypedGraph.Eval x = g.eval(g.enabled(1)); int s = x.status(id); if (s > 1) return s; List<TreeSet<String>> m = antichains().nts(id); if (m.isEmpty()) return 5; return m.get(0).isEmpty() ? 0 : 1; }
    static int count79(Session71TypedGraph g) { int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.session == 79) c++; return c; }

    /**
     * T4500, T4502, T4641, T4648 ({@code CCDRFinitePath.typed-graph-79}). Input [query, mode] (mode 0 author AD-1..AD-22; 1 all extensions; 2 none). Rows:
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #STRUCT79, #STRUCT79_GATE, #Session 79 nodes, #pre-79 nodes whose status changed vs the Session 78 graph]; [#status 0..7]
     * query 1: per active path: [path, status S1 .. S11 of Pk.STRUCT79, GATE] in the mode
     * query 2: regression and antichain consistency: [#nodes with (antichain nonempty) != (all-extension status <= 1) (0), #STRUCT78 nodes whose S79-graph status differs from the S78 graph (0, all modes),
     *           #pre-79 nodes changed (0), #STRUCT79 antichain members failing a re-evaluation (0), #non-minimal members (0), #EXT unclassified (0)]
     * </pre>
     */
    public static RationalMatrix typedGraph79(Rational[] in) { return Session60P1Derivation.memo("typedGraph79", in, () -> typedGraph79Impl(in)); }
    static RationalMatrix typedGraph79Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 2, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (q == 0) { Session71TypedGraph b = Session78TypedGraph.spec(); Session71TypedGraph.Eval be = b.eval(b.enabled(mode)); int changed = 0; for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) changed++;
            out.add(Session71TypedGraph.row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("STRUCT79"), g.count("STRUCT79_GATE"), count79(g), changed));
            long[] c = new long[8]; for (Session71TypedGraph.Node n : g.nodes) c[ev.status(n.id)]++; out.add(Session71TypedGraph.row(c)); }
        else if (q == 1) { for (String k : ACTIVE) { long[] r = new long[13]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 11; s++) r[s] = ev.status(k + ".STRUCT79.S" + s); r[12] = ev.status(k + ".STRUCT79.GATE"); out.add(Session71TypedGraph.row(r)); } }
        else { long[] r = regression(); out.add(Session71TypedGraph.row(r)); }
        return Session60P1Derivation.rows(out);
    }
    public static long[] regression() { Session71TypedGraph g = spec(), b = Session78TypedGraph.spec(); Antichains A = antichains(); Session71TypedGraph.Eval x = g.eval(g.enabled(1)); long mism = 0, s78 = 0, ch = 0, fail = 0, nonmin = 0, uncl = 0;
        for (Session71TypedGraph.Node n : g.nodes) if ((!A.of(n.id).isEmpty()) != (x.status(n.id) <= 1)) mism++;
        for (int mode = 0; mode < 3; mode++) { Session71TypedGraph.Eval e1 = g.eval(g.enabled(mode)), e0 = b.eval(b.enabled(mode)); for (Session71TypedGraph.Node n : b.nodes) { if (e1.status(n.id) != e0.status(n.id)) { ch++; if (n.kind.startsWith("STRUCT78")) s78++; } } }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT79")) for (TreeSet<String> m : A.of(n.id)) { if (g.eval(m).status(n.id) > 1) fail++; for (String p : m) { Set<String> s = new HashSet<>(m); s.remove(p); if (g.eval(s).status(n.id) <= 1) nonmin++; } }
        for (String e : g.ext) if (Session79Premises.classOf(e) == null) uncl++;
        return new long[]{mism, s78, ch, fail, nonmin, uncl}; }
}
