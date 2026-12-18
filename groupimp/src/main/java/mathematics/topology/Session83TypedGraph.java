package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 83 (T5171-T5340, structural mode) typed graph v18 (PR-GATE-18): the Session 82 graph v17 rebuilt fresh (every pre-Session-83 node unchanged) plus the
 * Session 83 nodes - the line-span theorem, the Levi summands, the corrected tau ladder (loop = cross-ratio), the fold geometry (single folds, fold-plane theorem,
 * one-fold star, patching countermodel), the predating-text dictionary search, the cascade-history route P7.L4.chr_route83 with its two premises X.D_FOLD.P7 and
 * X.H_UNIQUE.P7 (adoption NONE), the U83 / G_min^R1 and G_fam certificates, the frozen integer census (numerical coincidence node), the theta character and
 * coset tables, D-STRAT v18, and the STRUCT83 tier. No Session 83 node feeds an N-gate.
 */
public final class Session83TypedGraph {
    private Session83TypedGraph() {}
    public static final String[] ACTIVE = Session71TypedGraph.ACTIVE;
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }
    static Session71TypedGraph build() { Session71TypedGraph g = Session82TypedGraph.build(); g.currentSession = 83; session83(g); g.flush(); validate83(g); return g; }
    static Session71TypedGraph buildPermuted() { Session71TypedGraph g = Session82TypedGraph.build(); g.currentSession = 83; session83(g); Collections.reverse(g.pending); g.flush(); validate83(g); return g; }

    static void session83(Session71TypedGraph g) {
        // ---- v18 premises (adoption NONE)
        g.N("X.D_FOLD.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T5207, T5208, T5217").scope("D_FOLD: canonical equivariant map from the cascade fold addresses (n_k, eps_k) to non-isotropic vectors of A0 (not in the predating texts)");
        g.N("X.H_UNIQUE.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T5213, T5214, T5220").scope("H_UNIQUE: all A1 steps at one locality use the last two folds of the unique cascade history of that locality");
        // ---- Block B: line-span, summands, tau
        g.N("SHARED.line_span83").reg("ALGEBRAIC").struct("S1,S2").tasks("T5186").scope("line-span theorem: N_{p y} depends only on [u] (y = s p + Psi(u)); on T_nat stars A3 iff span mod p = 1 (decomposable) iff rank{p, y_i} = 2; 84/84 U83 T_nat models");
        g.N("SHARED.sigma_summand83").reg("ALGEBRAIC").struct("S1,S2").tasks("T5187, T5188").scope("Levi l_M summands 1 + 6 + 3 (centre eigenspaces), dim End_l = 3, 6 proper sums k = 1,3,4,6,7,9 all realised by weight-decomposable A1 stars; parabolic-invariant: k = 1, 7 only; S81 aligned Sigma spans re-read (|I| = k + 1)");
        g.N("SHARED.tau_ladder83").reg("ALGEBRAIC").struct("S1,S2").tasks("T5200-T5202").scope("tau ladder corrected: loop transport on a label line = cross-ratio (8/8 quadruples incl. infinity); the S82 value -1 is the harmonic case; two-step chart scalar (t_u - t_v)/(t_w - t_v); centred cocycle a coboundary");
        // ---- Block C: folds and cascade history
        g.N("SHARED.fold_single83").reg("ALGEBRAIC").struct("S1,S2").tasks("T5210").scope("single fold: M(n) p is a pure spinor of the opposite chirality with annihilator r_n L, dim(L cap r_n L) = 4: never an A1 edge");
        g.N("SHARED.fold_plane83").reg("ALGEBRAIC").struct("S1,S2").tasks("T5211-T5213").scope("fold-plane theorem: N(m) M(n) p = g(m,n) p + Psi(m,n)/2; dim(L cap r_m r_n L) = 3 iff Pi cap L = 0 (9/9 configurations D0-D4), N = L cap Pi^perp; every pair spanning one Pi gives labels on one line (A3)");
        g.N("SHARED.fold_manyone83").reg("ALGEBRAIC").struct("S1,S2").tasks("T5214, T5208").scope("Pi -> [m_bar ^ n_bar] is many-to-one (Pi' = span(n + l, m + l')); Session81Fold.realise is endpoint-adaptive (free lambda): no canonical fold plane of an edge");
        g.N("SHARED.fold_star83").reg("ALGEBRAIC").struct("S1,S2").tasks("T5215").scope("one-fold star {N(a) M(n) p}: pure P^4 (rank 5 incl. p), span mod p = n_bar ^ C^5 (dim 4), not A3, not Sigma");
        g.N("SHARED.fold_patch83").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T5220").scope("locality countermodel: two patches with different fold planes meeting at a vertex satisfy T_nat, each patch A3, the union not A3 (dim N1 cap N2 = 1): local asynchronous cascades do not imply A3");
        g.N("SHARED.dict_search83").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T5206-T5208").scope("predating texts (CCDR v7.10, Synthesis v3.9): no sentence maps fold addresses to A0 (two fold/A0 co-occurrence paragraphs: CCDR 9 'folded into the reshape' (idiom; the only map-verb hit) and CCDR 134 (4+1D Clifford non-chirality); neither is a map); D_FOLD is not native");
        g.N("SHARED.chr_readings83").reg("ALGEBRAIC").struct("S1,S2").tasks("T5209, T5216-T5219").scope("readings CHR-a..f: a incompatible (single folds), b/e/f countermodel, c = DESCENT (R1 of A3), d CONDITIONAL_A3 on D_FOLD and H_UNIQUE; no NATIVE_A3 reading");
        g.N("P7.L4.chr_route83").all("P7.L4.a1_77", "X.X23a.P7", "X.N_DIST.P7", "X.D_FOLD.P7", "X.H_UNIQUE.P7", "SHARED.fold_plane83", "SHARED.line_span83", "SHARED.sigma_sm80", "SHARED.line_constancy79", "P7.L4.vertex_star75", "SHARED.isotropy77").struct("S1,S2").tasks("T5217, T5221").scope("selection by the cascade-history route (CHR-d): D_FOLD + H_UNIQUE + fold-plane theorem + line-span theorem give A3");
        g.N("P7.L4.selection_chain83").any("P7.L4.selection_chain82").any("P7.L4.chr_route83").struct("S1,S2,S3,S4,S5,S7,S8,S9,S11").tasks("T5305").scope("P7 selection chain (Session 83)");
        // ---- Block D: universe / grammar
        g.N("SHARED.u83_census83").reg("ALGEBRAIC").struct("S1,S2").tasks("T5189-T5199").scope("U83: 86 models (84 T_nat), 13 A3, 24 Sigma, 0 undecided; Gamma: 20 raw / 16 R1 classes; NEQ3 = TCOMP = (N_e = N_f) on 1842 pairs; forall-forall NEQ3 = A3 on 84/84");
        g.N("SHARED.gmin_r1_83").reg("ALGEBRAIC").struct("S1,S2").tasks("T5193-T5197").scope("G_min^R1 (NEQ3, TCOMP removed): A3 not definable; every R1 class meeting A3 contains a non-Sigma model, so no G_min^R1 sentence true on all A3 models implies Sigma: [SEL] irreducible in G_min^R1 on U83 (non-vacuous: E <= 2^16 < 2^84)");
        g.N("SHARED.gmin_raw83").own("OPEN").reg("ALGEBRAIC").struct("S1,S2").tasks("T5195").scope("raw G_min on U83: one Gamma class outside A3 lies inside Sigma (the k = 7 summand star); whether a bounded sentence isolates it is not decided (raw grammar is historical only)");
        g.N("SHARED.curie83").reg("ALGEBRAIC").struct("S1,S2").tasks("T5203").scope("CURIE on U83: the joint stabiliser preserves every N_i on 84/84 T_nat models; a unique invariant annihilator exists iff A3 (84/84): CURIE is R1-equivalent to A3");
        // ---- Block E: families
        g.N("SHARED.gfam83").reg("ALGEBRAIC").struct("S6").tasks("T5256-T5263").scope("G_fam on Ufam (34560 models): 200 literal / 33464 two-literal extensions; T and MULT_F_3 = T and endpoint; 15 weaker candidates, 0 weaker-and-sufficient (counterexamples m = 0,1,2,4,5,19): [FAM] irreducible (tautological on T)");
        g.N("SHARED.spinz4_cong83").all("SHARED.z4_volume82").struct("S6").tasks("T5264").scope("Spin-Z4: nu16 = 0 iff d0_total = m (mod 16), i.e. d0_total = m + 16 n: a congruence, every m admissible");
        g.N("COIN.dimN3_83").kind("COINCIDENCE").reg("ALGEBRAIC").struct("S6").tasks("T5265-T5268").scope("PR-NUM-3 census (14 entries, frozen): dim N = 3 and projective rigidity 3 equal 3; no carrier (N carries no stabiliser-invariant vector: a colour module, not a multiplicity space): NUMERICAL_COINCIDENCE");
        // ---- Block F: D-STRAT
        g.N("SHARED.theta_char83").reg("ALGEBRAIC").struct("S1,S2").tasks("T5281, T5283").scope("reflection closure: 40, 72, 126, 240 roots (D5, E6, E7, E8); gradings (25,10), (28,20,5), (33,30,15,5), (40,40,30,20,10,4); grade-1 roots = weights of Lambda^2 C^5 (x) C^k (character identification)");
        g.N("SHARED.theta_cosets83").reg("ALGEBRAIC").struct("S1,S2").tasks("T5284").scope("|W/W0| = W-orbit of the grading element: 16, 216, 4032, 241920 (|W| = 1920, 51840, 2903040, 696729600)");
        g.N("SHARED.dstrat_complete83").own("OPEN").reg("ALGEBRAIC").struct("S1,S2").tasks("T5282, T5285-T5299").scope("k = 3, 4 completeness by characteristics needs the bracket g1 x g-1 -> g0 (not built natively); k = 5 Cartan subspace needs g1 x g1 -> g2: BLOCKED_WITH_EXACT_REASON");
        g.N("P7.DSTRAT83").all("P7.DSTRAT82", "SHARED.theta_char83", "SHARED.theta_cosets83").struct("S1,S2").tasks("T5300").scope("D-STRAT (Session 83, scoped): k in {0,1,2,8,9,10} complete, lower bounds k = 3,4,6,7, theta modules identified natively; off the SM-selection path by the line-span theorem");
        g.N("P7.DSTRAT83_FULL").all("P7.DSTRAT83", "SHARED.dstrat_complete83").struct("S1,S2").tasks("T5300").scope("D-STRAT complete without X.CITED_GR_CLASS (blocked)");
        // ---- v18 erratum E83-4: lift the consumers of the stale selection chains (S8-S11 consumed P7.L4.selection_chain79 in v15-v17, so the Session 80-82 routes never reached them)
        LIFT.clear(); for (int s = 0; s < 11; s++) for (String d : Session82TypedGraph.structDeps82("P7")[s]) lift(g, d);
        // ---- STRUCT83 tier
        for (String k : ACTIVE) { String[][] deps = structDeps83(k);
            for (int s = 1; s <= 11; s++) g.N(k + ".STRUCT83.S" + s).kind("STRUCT83").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).all(deps[s - 1]).tasks("T5305, T5306").scope("STRUCT component S" + s + " on " + k + " (Session 83, gate v18)");
            String[][] split = s6Split(k, deps[5]); String[] nm = {"S6_count", "S6_completeW", "S6_align"};
            for (int j = 0; j < 3; j++) g.N(k + ".STRUCT83." + nm[j]).kind("STRUCT83_S6").reg("ALGEBRAIC").level("STRUCT").struct("S6").all(split[j]).tasks("T5307").scope(nm[j] + " on " + k + " (Session 83, gate v18)");
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT83.S" + s);
            g.N(k + ".STRUCT83.GATE").kind("STRUCT83_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T5305, T5306").scope("STRUCTURAL_SM gate on " + k + " (Session 83)"); }
    }
    static String[][] structDeps83(String k) { String[][] o = Session82TypedGraph.structDeps82(k); if (!k.equals("P7")) return o;
        for (int s = 0; s < 11; s++) { String[] r = new String[o[s].length]; for (int i = 0; i < r.length; i++) r[i] = LIFT.getOrDefault(o[s][i], o[s][i]); o[s] = r; } return o; }
    static boolean isChain(String id) { return id.matches("P7\\.L4\\.selection_chain(7[0-9]|8[0-2])"); }
    /** Lifted ids (old id -&gt; id consuming selection_chain83); identity when the closure contains no stale selection chain. */
    static final Map<String, String> LIFT = new LinkedHashMap<>();
    static String lift(Session71TypedGraph g, String id) { if (LIFT.containsKey(id)) return LIFT.get(id); if (isChain(id)) { LIFT.put(id, "P7.L4.selection_chain83"); return "P7.L4.selection_chain83"; }
        Session71TypedGraph.Node n = g.byId.get(id); if (n == null || n.kind.equals("EXT") || !n.path.equals("P7")) { LIFT.put(id, id); return id; }
        List<String> all = new ArrayList<>(); boolean ch = false; for (String d : n.all) { String e = lift(g, d); all.add(e); ch |= !e.equals(d); }
        List<List<String>> any = new ArrayList<>(); for (List<String> alt : n.any) { List<String> a2 = new ArrayList<>(); for (String d : alt) { String e = lift(g, d); a2.add(e); ch |= !e.equals(d); } any.add(a2); }
        if (!ch) { LIFT.put(id, id); return id; }
        String nid = id + "_s83"; Session71TypedGraph.Node c = g.N(nid).kind(n.kind).own(n.own).reg(n.regime).level(n.level).struct(n.struct).tasks("T5248, T5305").scope("Session 83 lift of " + id + " (consumes P7.L4.selection_chain83; v18 erratum E83-4)").all(all.toArray(new String[0]));
        for (List<String> a2 : any) c.any(a2.toArray(new String[0])); c.cont(n.creq.toArray(new String[0])); c.witness(n.witness); LIFT.put(id, nid); return nid; }
    static String[][] s6Split(String k, String[] s6) { return Session82TypedGraph.s6Split(k, s6); }

    static void validate83(Session71TypedGraph g) {
        for (Session71TypedGraph.Node n : g.nodes) {
            for (String d : g.deps(n)) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null) { g.violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 83) { boolean cross = !n.path.equals(m.path) && !Session71TypedGraph.neutral(n.path) && !Session71TypedGraph.neutral(m.path); if (cross && !n.kind.equals("MAP")) g.violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) g.violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) g.violations.add("michel-feeds-struct:" + n.id); if (m.id.startsWith("N")) g.violations.add("depends-on-physical-gate:" + n.id); }
                if (n.session < 83 && m.session == 83) g.violations.add("old-node-depends-on-s83:" + n.id); }
            if (n.kind.equals("STRUCT83") || n.kind.equals("STRUCT83_S6")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) g.violations.add("shared-without-map:" + n.id); }
            if (n.session == 83 && n.id.startsWith("N")) g.violations.add("touches-physical-gate:" + n.id);
        }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.startsWith("STRUCT83")) for (String x : Session74TypedGraph.closure(g, n.id)) { if (Arrays.asList(Session74TypedGraph.STATS_EXCLUDED).contains(x)) g.violations.add("statistics-inconsistent-feeds-struct83:" + n.id);
            if (g.byId.get(x).kind.equals("CORRESPONDENCE")) g.violations.add("correspondence-feeds-struct:" + n.id + "<-" + x); if (x.startsWith("N")) g.violations.add("physical-gate-in-struct-closure:" + n.id); }
        Map<String, Integer> col = new HashMap<>(); for (Session71TypedGraph.Node n : g.nodes) if (g.cyc(n.id, col)) { g.violations.add("cycle:" + n.id); break; }
        for (String x : g.ext) if (Session83Premises.classOf(x) == null) g.violations.add("unclassified-premise:" + x);
        for (String x : g.ext) if (g.byId.get(x).session == 83 && !g.byId.get(x).adoption.equals("NONE")) g.violations.add("session83-premise-adopted:" + x);
    }

    private static Session79TypedGraph.Antichains AC;
    public static synchronized Session79TypedGraph.Antichains antichains() { if (AC == null) AC = new Session79TypedGraph.Antichains(spec()); return AC; }
    static int count83(Session71TypedGraph g) { int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.session == 83) c++; return c; }

    /**
     * T5305-T5310 ({@code CCDRFinitePath.typed-graph-83}). Input [query, mode] (mode 0 author; 1 all extensions; 2 none).
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #STRUCT83, #STRUCT83_GATE, #Session 83 nodes, #pre-83 nodes whose status changed vs v17, #STRUCT83_S6]; [#status 0..7, #nodes]
     * query 1: per active path: [path, status S1..S11 of Pk.STRUCT83, GATE, S6_count, S6_completeW, S6_align]
     * query 2: regression: [#pre-83 nodes changed (0), #STRUCT83 components differing from STRUCT82 (all modes), #antichain members failing re-evaluation (0), #non-minimal members (0), #EXT unclassified (0),
     *           #nodes differing in the permuted build (0), flag(edge count equal in the permuted build), #Session 83 nodes with an N-gate in their closure (0)]
     * </pre>
     */
    public static RationalMatrix typedGraph83(Rational[] in) { return Session60P1Derivation.memo("typedGraph83", in, () -> {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 2, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (q == 0) { Session71TypedGraph b = Session82TypedGraph.spec(); Session71TypedGraph.Eval be = b.eval(b.enabled(mode)); int changed = 0; for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) changed++;
            out.add(Session71TypedGraph.row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("STRUCT83"), g.count("STRUCT83_GATE"), count83(g), changed, g.count("STRUCT83_S6")));
            long[] c = new long[9]; for (Session71TypedGraph.Node n : g.nodes) c[ev.status(n.id)]++; c[8] = g.nodes.size(); out.add(Session71TypedGraph.row(c)); }
        else if (q == 1) { for (String k : ACTIVE) { long[] r = new long[16]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 11; s++) r[s] = ev.status(k + ".STRUCT83.S" + s); r[12] = ev.status(k + ".STRUCT83.GATE");
                r[13] = ev.status(k + ".STRUCT83.S6_count"); r[14] = ev.status(k + ".STRUCT83.S6_completeW"); r[15] = ev.status(k + ".STRUCT83.S6_align"); out.add(Session71TypedGraph.row(r)); } }
        else out.add(Session71TypedGraph.row(regression()));
        return Session60P1Derivation.rows(out); }); }
    public static long[] regression() { Session71TypedGraph g = spec(), b = Session82TypedGraph.spec(); Session79TypedGraph.Antichains A = antichains(); long ch = 0, diff = 0, fail = 0, nonmin = 0, uncl = 0, perm = 0, ngate = 0;
        for (int mode = 0; mode < 3; mode++) { Session71TypedGraph.Eval e1 = g.eval(g.enabled(mode)), e0 = b.eval(b.enabled(mode)); for (Session71TypedGraph.Node n : b.nodes) if (e1.status(n.id) != e0.status(n.id)) ch++;
            for (String k : ACTIVE) for (int s = 1; s <= 12; s++) { String t = s == 12 ? "GATE" : "S" + s; if (e1.status(k + ".STRUCT83." + t) != e1.status(k + ".STRUCT82." + t)) diff++; } }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT83_GATE") && n.path.equals("P7")) for (TreeSet<String> m : A.of(n.id)) { if (g.eval(m).status(n.id) > 1) fail++; for (String p : m) { Set<String> s = new HashSet<>(m); s.remove(p); if (g.eval(s).status(n.id) <= 1) nonmin++; } }
        for (String e : g.ext) if (Session83Premises.classOf(e) == null) uncl++;
        for (Session71TypedGraph.Node n : g.nodes) if (n.session == 83) for (String x : Session74TypedGraph.closure(g, n.id)) if (x.startsWith("N")) { ngate++; break; }
        Session71TypedGraph pg = buildPermuted(); for (int mode = 0; mode < 3; mode++) { Session71TypedGraph.Eval e1 = g.eval(g.enabled(mode)), e2 = pg.eval(pg.enabled(mode)); for (Session71TypedGraph.Node n : g.nodes) if (e1.status(n.id) != e2.status(n.id)) perm++; }
        return new long[]{ch, diff, fail, nonmin, uncl, perm, pg.edges() == g.edges() ? 1 : 0, ngate}; }
}
