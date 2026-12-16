package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 74 (T3641-T3810) typed graph: the Session 73 graph (rebuilt fresh) plus the Session 74 nodes and the STRUCT74 tier {@code Pk.STRUCT74.S1..S11} /
 * {@code Pk.STRUCT74.GATE} on the active paths P1, P7, P8, P9. No pre-existing node is rewired (query 0 flag).
 * Register v9 adds X22.Pk (native rank-one vertex labels), X23a.Pk (affine Whitney interpolation of the labels), X23b.Pk (cone-preserving admissibility of the
 * interpolation) for P7, P8, P9 and X24.P1 (scalar extension Q(i) -&gt; Q(i, sqrt 3) for the P1 bridge); adoption NONE.
 * Statistics audit (A8/A9): the Session 73 nodes built on a W-valued Higgs or on W-statistics mixing (sh_i3_73, sh_c73, sh_mu2_73, sh_orientation73,
 * dt_trilinear73, higgs_lepton73) are kept unchanged in the graph but are NOT fed into any STRUCT74 component; the STRUCT74 orientation and triplet rows consume
 * the statistics-consistent Session 74 nodes instead.
 */
public final class Session74TypedGraph {
    private Session74TypedGraph() {}
    public static final String[] ACTIVE = Session71TypedGraph.ACTIVE;
    /** Session 73 nodes excluded from STRUCT74 (statistics-inconsistent). */
    public static final String[] STATS_EXCLUDED = {"SHARED.sh_i3_73", "SHARED.sh_c73", "SHARED.sh_mu2_73", "SHARED.sh_orientation73", "SHARED.dt_trilinear73", "SHARED.higgs_lepton73"};
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }

    static Session71TypedGraph build() {
        Session71TypedGraph g = Session73TypedGraph.build(); int before = g.nodes.size();
        g.currentSession = 74; session74(g); g.flush(); validate74(g, before); return g;
    }

    static void session74(Session71TypedGraph g) {
        // ---- register v9
        for (String k : new String[]{"P7", "P8", "P9"}) {
            g.N("X.X22." + k).kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T3687, T3706").scope("vertex / element / frame labels on " + k + " restricted to native Jordan rank-one elements (pure spinors)");
            g.N("X.X23a." + k).kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T3688, T3706").scope("affine Whitney interpolation of the labels along links on " + k + " (geodesic / substitute interpolations are different principles)");
            g.N("X.X23b." + k).kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T3688, T3706").scope("admissibility: the interpolated field stays in the pure-spinor cone on every link on " + k);
        }
        g.N("X.X24.P1").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").tasks("T3771-T3773").scope("scalar extension Q(i) -> K = Q(i, sqrt 3) for the P1 -> EJP bridge (not part of the P1 code's own field)");
        // ---- Block B (gated bosonic / transport foundations)
        g.N("SHARED.kd_w74").reg("ALGEBRAIC").struct("S6,S7").tasks("T3656-T3658").scope("W-valued Kaehler-Dirac K (x) 1_W on strips and native slabs: self-adjoint, odd, k-equivariant; ker = H^*(X) (x) W (2 copies on S^3 x I, S^1 x I), index 16 chi = 0");
        g.N("SHARED.kd_background74").reg("ALGEBRAIC").struct("S7").tasks("T3659").scope("generic bosonic background K_s = K (x) 1 + sum E (x) M_sigma: self-adjoint, kernels 5/2/0/0/0 by class, not Gamma-even; background is bosonic");
        g.N("P7.L2.regge_holonomy74").reg("ALGEBRAIC").struct("S10").tasks("T3660-T3661").scope("Regge SO(1,1) tangent-bundle holonomy on the 1+1 strip: rapidity proportional to coordination defect 6 - #triangles; regular strips flat, irregular strip non-flat");
        g.N("P7.L2.reduction_residual74").own("NO_GO_SCOPED").struct("S10").tasks("T3662-T3663").scope("edge relative transformation R_e is a function of the vertex data (independence rank 0): no independent link variable; residual structure algebra 13 (exact e1 + projective [e2])");
        g.N("P7.L2.edge_frame74").own("NO_GO_SCOPED").struct("S10").tasks("T3664-T3665").scope("Peirce-subspace polar transport: inverse law, representative independence, covariance hold; refinement fails; holonomy fibre bound < 12 and K-transporter ambiguity 26 / 16: no canonical g'' connection (X17)");
        g.N("P9.L2.cfs_spin74").own("NO_GO_SCOPED").struct("S10").tasks("T3666-T3667").scope("CFS W-valued spin spaces: local gauge invariance exact; kernel holonomy lies in the commutant of the common stabiliser: no MAP to g''");
        // ---- Block C (line in cone)
        g.N("SHARED.pure_spinor_cone74").reg("ALGEBRAIC").struct("S1,S2").tasks("T3681-T3682, T3694").scope("native rank-one cone of W = pure-spinor cone (dim 11, Jacobian = orbit tangent); 224/224 rank-one <=> q = 0; line criterion q(e1 + t y) = 0 <=> y0 = 0 and q(y1) = 0");
        g.N("SHARED.point_line74").reg("ALGEBRAIC").all("SHARED.pure_spinor_cone74").struct("S1,S2").tasks("T3683-T3686").scope("g'' = so(10)-stabiliser of an exact point plus a projective decomposable line (12, equal); k-version 13 = g'' + u(1); Gr(2,5) orbit transitive on rays");
        g.N("SHARED.cone_planes74").reg("ALGEBRAIC").all("SHARED.pure_spinor_cone74").struct("S1").tasks("T3690-T3692").scope("maximal isotropic subspaces through e1: P^4 family found (dim 4 + e1, k-stabiliser 26); P^3 family not found in the rational sample (scoped)");
        g.N("SHARED.overlap74").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T3701-T3705").scope("overlap frustration: no label orthogonal to both e1 and f1; tau_A vanishes on non-orthogonal pairs (lemma hypothesis fails), tau_B never zero (minimisers mixed)");
        g.N("P7.L4.line_rule74").reg("ALGEBRAIC").all("SHARED.pure_spinor_cone74").struct("S1,S2").tasks("T3687-T3689, T3693").scope("PR-P7-LIN (prereg 6b86938484a7): with rank-one labels + affine Whitney + cone admissibility the admissible links are identical or colinear-decomposable (27/49); geodesic interpolation admits all 49");
        g.N("P7.L4.line_selection74").all("P7.L4.line_rule74", "X.X22.P7", "X.X23a.P7", "X.X23b.P7").struct("S1,S2").tasks("T3693, T3706").scope("colinear-decomposable relation on P7 conditional on X22, X23a, X23b");
        g.N("P9.L4.line_rule74").own("UNDERDETERMINED").reg("ALGEBRAIC").struct("S1,S2").tasks("T3695-T3696, T3789").scope("PR-P9-LIN (prereg ecc42079a133): the CFS kernel minimisers are mixed for N = 3..6 (orthogonal at N = 2): no line condition");
        g.N("P9.L4.line_selection74").any("P9.L4.line_rule74").any("P9.L4.line_rule74", "X.X22.P9", "X.X23a.P9", "X.X23b.P9").struct("S1,S2").tasks("T3706").scope("line relation on P9");
        g.N("P8.L4.line_rule74").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T3697-T3698").scope("PR-P8-LIN (prereg f0299d1b0d66): no native causal-set interpolation of labels; substitute (non-native) counts recorded only");
        g.N("P8.L4.line_selection74").any("P8.L4.line_rule74").any("P8.L4.line_rule74", "X.X22.P8", "X.X23a.P8", "X.X23b.P8").struct("S1,S2").tasks("T3706").scope("line relation on P8");
        // ---- Block D / E (statistics-consistent)
        g.N("SHARED.spectral_triple74").reg("ALGEBRAIC").struct("S7,S9").tasks("T3711-T3715").scope("H_F = W + W-bar (fermionic), A0 not in H_F; J^2 = +1, KO 6; order zero for the Peirce-projector algebra; native k-equivariant D_F = 0 (no W W or W^3 invariant)");
        g.N("SHARED.fluct_higgs74").own("NO_GO_SCOPED").reg("ALGEBRAIC").all("SHARED.spectral_triple74").struct("S9").tasks("T3716").scope("inner fluctuations of the native D_F vanish: the Higgs is not generated by fluctuations (enters only as a bosonic parameter field)");
        g.N("SHARED.sh2_action74").reg("ALGEBRAIC").all("SHARED.spectral_triple74").struct("S9").tasks("T3717-T3719").scope("PR-SH-2 (prereg 851f85028046) with phi bosonic: c2 = 8/9 on every direction (mu^2 < 0); quartic minimised on non-isotropic (real) directions q4 = 2/81");
        g.N("SHARED.sh2_orientation74").own("UNDERDETERMINED").reg("ALGEBRAIC").all("SHARED.sh2_action74").struct("S7,S9").tasks("T3719-T3720, T3723").scope("real doublet and real triplet tie exactly at 4th (2/81) and 6th (1/1458) order: SO(10)-invariant potential, orientation not selected");
        g.N("SHARED.dt_joint74").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S11").tasks("T3731-T3737").scope("PR-DT-3 (prereg bee690ca5a00): joint Peirce eigenspaces = the four g''-isotypic components (H (0,1/2), H~ (1/2,0), T (0,0), T~ (1/2,1/2)): no single doublet component; portal anti-splitting; splitting needs chosen coefficients");
        g.N("SHARED.yukawa_cg74").reg("ALGEBRAIC").struct("S5,S11").tasks("T3738-T3740").scope("9 non-zero g'' Yukawa blocks of Phi (4 doublet, 5 triplet), additivity exact; QQT and QL T~ both present (B and L violating triplet couplings); Z2/Z3 charge-lattice checks pass");
        g.N("SHARED.families74").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6").tasks("T3751-T3753, T3764").scope("KD tastes vector-like (2 copies, index 0); three decomposable lines through e1 are bosonic data (stabiliser 5, meets g'' in 4); no native map to three fermionic copies (X16)");
        // ---- Block G (P1)
        g.N("P1.MAP.bridge74").own("NO_GO_SCOPED").tasks("T3771-T3773").scope("PR-P1-BR2 (prereg c0dafd6fe636): over K the norm equation lambda c(lambda) = 12 is solvable (over Q(i) not), but the Higgs-content mismatch (P1 colour-moved 0 vs EJP triplet 1) is field-invariant: no MAP");
        g.N("P1.L5.boundary74").own("NO_GO_SCOPED").tasks("T3774").scope("relative Kaehler-Dirac indices chi(X, A) = 0 for all four subcomplex boundary classes on S^3 x I and S^1 x I");
        // ---- per-path consumer nodes
        for (String k : new String[]{"P7", "P8", "P9"}) {
            g.N(k + ".L4.orientation74").any("SHARED.sh2_orientation74").any("X.X18." + k).struct("S9").tasks("T3723").scope("Higgs vacuum orientation on " + k + " (statistics-consistent)");
            g.N(k + ".L4.triplet_fate74").any("SHARED.dt_joint74").any("SHARED.dt_moment73").any(k + ".L4.triplet_fate72").struct("S11").tasks("T3737").scope("triplet fate on " + k + " (statistics-consistent)");
            g.N(k + ".L5.families74").any("SHARED.families74").any(k + ".L5.families73").struct("S6").tasks("T3764").scope("three chiral families on " + k);
        }
        // ---- STRUCT74 tier
        for (String k : ACTIVE) {
            String[][] deps = structDeps74(k);
            for (int s = 1; s <= 11; s++) g.N(k + ".STRUCT74.S" + s).kind("STRUCT74").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).all(deps[s - 1]).tasks("T3801").scope("STRUCT component S" + s + " on " + k + " (Session 74)");
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT74.S" + s);
            g.N(k + ".STRUCT74.GATE").kind("STRUCT74_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T3801").scope("STRUCTURAL_SM gate on " + k + " (Session 74, unchanged definition)");
        }
    }
    static String[][] structDeps74(String k) {
        String[][] d = Session73TypedGraph.structDeps73(k); String[][] o = new String[11][];
        for (int s = 0; s < 11; s++) o[s] = d[s].clone();
        if (k.equals("P1")) return o;
        o[0] = replace(o[0], k + ".L4.pair_selection73", k + ".L4.line_selection74");
        o[1] = replace(o[1], k + ".L4.pair_selection73", k + ".L4.line_selection74");
        o[5] = replace(o[5], k + ".L5.families73", k + ".L5.families74");
        o[8] = replace(o[8], k + ".L4.orientation73", k + ".L4.orientation74");
        o[10] = replace(o[10], k + ".L4.triplet_fate73", k + ".L4.triplet_fate74");
        return o;
    }
    static String[] replace(String[] a, String from, String to) { String[] o = a.clone(); for (int i = 0; i < o.length; i++) if (o[i].equals(from)) o[i] = to; return o; }

    /** Validation of the Session 74 additions (same rules as Session 73, plus the statistics exclusion). */
    static void validate74(Session71TypedGraph g, int before) {
        for (Session71TypedGraph.Node n : g.nodes) {
            for (String d : g.deps(n)) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null) { g.violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 74) { boolean cross = !n.path.equals(m.path) && !Session71TypedGraph.neutral(n.path) && !Session71TypedGraph.neutral(m.path); if (cross && !n.kind.equals("MAP")) g.violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) g.violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) g.violations.add("michel-feeds-struct:" + n.id); }
                if (n.session < 74 && m.session == 74) g.violations.add("old-node-depends-on-s74:" + n.id); }
            if (n.kind.equals("STRUCT74")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) g.violations.add("shared-without-map:" + n.id); }
        }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT74")) for (String x : closure(g, n.id)) if (Arrays.asList(STATS_EXCLUDED).contains(x)) g.violations.add("statistics-inconsistent-feeds-struct74:" + n.id + "<-" + x);
        Map<String, Integer> col = new HashMap<>(); for (Session71TypedGraph.Node n : g.nodes) if (g.cyc(n.id, col)) { g.violations.add("cycle:" + n.id); break; }
    }
    /** Transitive dependency closure (all_of and every any_of alternative). */
    static Set<String> closure(Session71TypedGraph g, String id) { Set<String> out = new LinkedHashSet<>(); Deque<String> todo = new ArrayDeque<>(Collections.singleton(id));
        while (!todo.isEmpty()) { String x = todo.pop(); if (!out.add(x)) continue; Session71TypedGraph.Node n = g.byId.get(x); if (n != null) todo.addAll(g.deps(n)); } return out; }
    /** Number of STRUCT74 components whose dependency closure contains a statistics-excluded Session 73 node (0 required). */
    public static int statisticsLeaks() { Session71TypedGraph g = spec(); int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT74")) for (String x : closure(g, n.id)) if (Arrays.asList(STATS_EXCLUDED).contains(x)) { c++; break; } return c; }
    static int count74(Session71TypedGraph g) { int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.session == 74) c++; return c; }

    /**
     * T3801-T3803 ({@code CCDRFinitePath.typed-graph-74}). Input [query, mode] (mode 0 author: X1a/X3 PROVISIONAL, X4 ADOPTED; 1 all extensions; 2 none). Rows:
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #STRUCT74, #STRUCT74_GATE, #Session 74 nodes, flag(every Session 73 node keeps its status)]; [#status 0..7 (DERIVED .. OPEN)]
     * query 1: per active path (1, 7, 8, 9): [path, status S1 .. S11 of Pk.STRUCT74, status of Pk.STRUCT74.GATE]
     * query 2: [#X22/X23a/X23b nodes, #X24 nodes, #FALSIFIED Session 74 nodes, #UNDERDETERMINED Session 74 nodes, #michel-feeds-struct, #shared-without-map, #cross-path-without-map, #old-node rewired,
     *           #STRUCT74 components whose status differs between P7 and P8, between P7 and P9, between P8 and P9]
     * </pre>
     */
    public static RationalMatrix typedGraph74(Rational[] in) { return Session60P1Derivation.memo("typedGraph74", in, () -> typedGraph74Impl(in)); }
    static RationalMatrix typedGraph74Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 2, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (q == 0) { Session71TypedGraph b = Session73TypedGraph.spec(); Session71TypedGraph.Eval be = b.eval(b.enabled(mode)); boolean same = true; for (Session71TypedGraph.Node n : b.nodes) same &= be.status(n.id) == ev.status(n.id);
            out.add(Session71TypedGraph.row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("STRUCT74"), g.count("STRUCT74_GATE"), count74(g), same ? 1 : 0));
            long[] c = new long[8]; for (Session71TypedGraph.Node n : g.nodes) c[ev.status(n.id)]++; out.add(Session71TypedGraph.row(c)); }
        else if (q == 1) { for (String k : ACTIVE) { long[] r = new long[13]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 11; s++) r[s] = ev.status(k + ".STRUCT74.S" + s); r[12] = ev.status(k + ".STRUCT74.GATE"); out.add(Session71TypedGraph.row(r)); } }
        else { int x20 = 0, x21 = 0, fal = 0, und = 0, mi = 0, sh = 0, cr = 0, rw = 0;
            for (Session71TypedGraph.Node n : g.nodes) { if (n.id.startsWith("X.X22.") || n.id.startsWith("X.X23")) x20++; if (n.id.startsWith("X.X24.")) x21++; if (n.session == 74 && n.own.equals("FALSIFIED")) fal++; if (n.session == 74 && n.own.equals("UNDERDETERMINED")) und++; }
            for (String v : g.violations) { if (v.startsWith("michel")) mi++; if (v.startsWith("shared-without-map")) sh++; if (v.startsWith("cross-path")) cr++; if (v.startsWith("old-node")) rw++; }
            int[] diff = new int[3]; String[][] pairs = {{"P7", "P8"}, {"P7", "P9"}, {"P8", "P9"}};
            for (int p = 0; p < 3; p++) for (int s = 1; s <= 11; s++) { String a = pairs[p][0] + ".STRUCT74.S" + s, b = pairs[p][1] + ".STRUCT74.S" + s;
                if (ev.status(a) != ev.status(b) || !blockerLabels(g, ev, a).equals(blockerLabels(g, ev, b))) diff[p]++; }
            out.add(Session71TypedGraph.row(x20, x21, fal, und, mi, sh, cr, rw, diff[0], diff[1], diff[2])); }
        return Session60P1Derivation.rows(out);
    }
    /** Own-status labels of the blockers of a node with the path prefix removed (to compare rows across paths). */
    static TreeSet<String> blockerLabels(Session71TypedGraph g, Session71TypedGraph.Eval ev, String id) { TreeSet<String> o = new TreeSet<>(); for (String b : ev.blockers(id)) o.add(g.byId.get(b).own); return o; }

    /** Writes the Session 74 typed graph JSON (nodes with statuses in the three modes + the Session 74 STRUCT table). Usage: main(outFile). */
    public static void main(String[] args) throws Exception {
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1)), z = g.eval(g.enabled(2));
        StringBuilder b = new StringBuilder("{\n \"session\": 74,\n \"tasks\": \"T3641-T3810\",\n \"generator\": \"mathematics.topology.Session74TypedGraph (Java source of truth)\",\n");
        b.append(" \"n_nodes\": ").append(g.nodes.size()).append(",\n \"n_edges\": ").append(g.edges()).append(",\n \"violations\": ").append(Session71TypedGraph.jl(g.violations)).append(",\n \"extensions\": ").append(Session71TypedGraph.jl(g.ext)).append(",\n");
        b.append(" \"struct_table\": ").append(Session74StructGate.json(g)).append(",\n \"nodes\": [\n");
        for (int i = 0; i < g.nodes.size(); i++) { Session71TypedGraph.Node n = g.nodes.get(i);
            b.append("  {\"id\": ").append(Session71TypedGraph.js(n.id)).append(", \"session\": ").append(n.session).append(", \"path\": ").append(Session71TypedGraph.js(n.path)).append(", \"layer\": ").append(Session71TypedGraph.js(n.layer))
             .append(", \"kind\": ").append(Session71TypedGraph.js(n.kind)).append(", \"own_claim\": ").append(Session71TypedGraph.js(n.own)).append(", \"level\": ").append(Session71TypedGraph.js(n.level))
             .append(", \"all_of\": ").append(Session71TypedGraph.jl(n.all)).append(", \"any_of\": [");
            for (int j = 0; j < n.any.size(); j++) { if (j > 0) b.append(", "); b.append(Session71TypedGraph.jl(n.any.get(j))); }
            b.append("], \"continuum_required\": ").append(Session71TypedGraph.jl(n.creq)).append(", \"regime\": ").append(Session71TypedGraph.js(n.regime)).append(", \"source\": ").append(Session71TypedGraph.js(n.source)).append(", \"scope\": ").append(Session71TypedGraph.js(n.scope))
             .append(", \"adoption\": ").append(Session71TypedGraph.js(n.adoption)).append(", \"resolution\": ").append(Session71TypedGraph.js(n.resolution)).append(", \"orbit\": ").append(n.orbit).append(", \"michel\": ").append(n.michel).append(", \"struct\": ").append(Session71TypedGraph.js(n.struct))
             .append(", \"status_author\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[a.status(n.id)])).append(", \"conditions_author\": ").append(Session71TypedGraph.jl(a.tags(n.id)))
             .append(", \"status_all_extensions\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[x.status(n.id)])).append(", \"conditions_all_extensions\": ").append(Session71TypedGraph.jl(x.tags(n.id)))
             .append(", \"status_no_extension\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[z.status(n.id)])).append("}").append(i + 1 < g.nodes.size() ? ",\n" : "\n"); }
        b.append(" ]\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "TASK3641_PLUS_TYPED_GRAPH.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("wrote " + p + " nodes=" + g.nodes.size() + " edges=" + g.edges() + " violations=" + g.violations.size());
    }
}
