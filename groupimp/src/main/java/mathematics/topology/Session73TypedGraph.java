package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 73 (T3471-T3640) typed graph: the Session 72 graph (rebuilt fresh) plus the Session 73 nodes and a new STRUCT tier {@code Pk.STRUCT73.S1..S11} /
 * {@code Pk.STRUCT73.GATE} on the active paths P1, P7, P8, P9. No pre-existing node is rewired (checked by {@link #typedGraph73} query 0).
 * Register v8 adds X20.P7/P8/P9 (bosonic W-valued selector carrier, adoption NONE) and X21.P7/P8/P9 (Peirce relation of the second selector, adoption NONE).
 * Path differentiation (audit F10): the P7, P8 and P9 rows now consume path-specific selection nodes (pre-registered PR-P7-2/3, PR-P8-2/3, PR-P9-2/3 verdicts).
 */
public final class Session73TypedGraph {
    private Session73TypedGraph() {}
    public static final String[] ACTIVE = Session71TypedGraph.ACTIVE;
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }

    static Session71TypedGraph build() {
        Session71TypedGraph g = Session72TypedGraph.build(); int before = g.nodes.size();
        g.currentSession = 73; session73(g); g.flush(); validate73(g, before); return g;
    }

    static void session73(Session71TypedGraph g) {
        // ---- register v8
        for (String k : new String[]{"P7", "P8", "P9"}) {
            g.N("X.X20." + k).kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S7").tasks("T3477, T3516")
                .scope("bosonic W-valued selector carrier on " + k + " separate from the fermionic W-valued matter (statistics separation not derived natively)");
            g.N("X.X21." + k).kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T3477, T3536")
                .scope("Peirce relation of the second selector on " + k + ": V1 (colinear, stabiliser g'') rather than V0 (orthogonal, u(4))");
        }
        // ---- SHARED: Block C
        g.N("SHARED.cohomogeneity73").reg("ALGEBRAIC").struct("S1,S2").tasks("T3511").scope("Spin(10).U(1) acts on the unit sphere of W with cohomogeneity one: orbit types e1 (stab 25 in k), e1+f (22), generic (16); normal slice {e1, f} polar (Dadok defects 0); r = F/|x|^4 in [1/12, 1/6] globally (closes T3333 for one field)");
        g.N("SHARED.peirce73").reg("ALGEBRAIC").struct("S1,S2").tasks("T3512").scope("Peirce spaces of the rank-1 tripotent e1: dims (1, 10, 5), g'-irreducible (commutants 1, 1), 0 violations of the Peirce rules; V1 is the only space with non-zero {V1, V2, V1} and {V1, V0, V1}");
        g.N("SHARED.pair_orbits73").reg("ALGEBRAIC").all("SHARED.peirce73").struct("S1,S2").tasks("T3513, T3528").scope("two-selector isotropy: colinear (e1, e2) k-stabiliser 12 = su(3)+su(2)+u(1); orthogonal (e1, f in V0) 16 = u(4); rank-4 V1 types 7 and 11; mixed and generic 7; triples 7");
        g.N("SHARED.pair_invariants73").reg("ALGEBRAIC").struct("S1,S2").tasks("T3514").scope("9 exact K0-invariants of W x W up to degree 4; only I3 separates the V1 relation from the V0 relation (values 6, 3, 3, 0)");
        g.N("SHARED.idempotent_route73").own("UNDERDETERMINED").reg("ALGEBRAIC").struct("S1,S2").tasks("T3515").scope("both the colinear and the orthogonal idempotent configurations are fixed by coefficient-free Jordan-pair relations (k_C stabilisers 27 / 24): the algebra does not force X21");
        g.N("SHARED.pr_seq73").reg("ALGEBRAIC").all("SHARED.peirce73").struct("S1,S2").tasks("T3525").scope("PR-SEQ (prereg 5b0508ddb545): interface of the selected sector = V1(e1) -> colinear relation, stab(e1, e2) dim 12 = su(3)+su(2)+u(1)");
        g.N("SHARED.pr_min73").own("FALSIFIED").reg("ALGEBRAIC").struct("S1,S2").tasks("T3526, T3533").scope("PR-MIN (prereg d184febcfd78): minimal symmetry reduction selects u(5) -> u(4) (9 generators) over g'' (13): selects the orthogonal relation (structural falsification watch)");
        g.N("SHARED.pati_salam73").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1").tasks("T3527").scope("so(6)+so(4) (dim 21) has no non-zero invariant in W: not reachable from W selectors");
        g.N("SHARED.relation_shared73").any("SHARED.pr_seq73", "SHARED.pr_min73").own("UNDERDETERMINED").reg("ALGEBRAIC").struct("S1,S2").tasks("T3535").scope("coincidence table: PR-SEQ selects colinear, PR-MIN and every energy principle select orthogonal: no native SHARED relation");
        // ---- SHARED: Block D (D_EJP, PR-SH-1)
        g.N("SHARED.ejp_dirac73").reg("ALGEBRAIC").struct("S1,S9").tasks("T3541-T3542").scope("D_EJP on W + W* + A0 (+ conjugates), dim 52, self-adjoint, odd for the pair grading, Yukawa block symmetric (188 non-zeros)");
        g.N("SHARED.sh_i3_73").own("FALSIFIED").reg("ALGEBRAIC").all("SHARED.ejp_dirac73").struct("S1,S2").tasks("T3546, T3557").scope("PR-SH-1 (prereg 81c97d273d1a): P_SH(e1, y) = 5/9, 2/9, 2/9, 0 at y = e1, e2, v, w: f4 > 0 selects the orthogonal corner (u(4)) natively");
        g.N("SHARED.sh_c73").reg("ALGEBRAIC").all("SHARED.ejp_dirac73").struct("S1,S2").tasks("T3547").scope("induced single-field quartic q = 1/324 + (2/27) r: gamma > 0 natively, selects the rank-2 e1+f orbit (X14 sign native, but toward e1+f, not e1)");
        g.N("SHARED.sh_mu2_73").reg("ALGEBRAIC").all("SHARED.ejp_dirac73").struct("S9").tasks("T3548").scope("induced Higgs mass on A0: portal eigenvalues (5/54, 5/54, 4/27, 1/27), commute with g''; mu^2 < 0 throughout the expansion domain (constant 1/3)");
        g.N("SHARED.sh_orientation73").own("UNDERDETERMINED").reg("ALGEBRAIC").all("SHARED.sh_mu2_73").struct("S7,S9").tasks("T3549").scope("quartic prefers J0-real directions (1/16 < 1/8); real doublet and real triplet both have portal 5/54: doublet vs triplet orientation tie at fourth order");
        // ---- SHARED: Block E
        g.N("SHARED.dt_moment73").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S11").tasks("T3566-T3567").scope("moment-map portal: -mu^2 eigenvalues leave T massless (0) and the doublets massive for every (|e1|, |e2|): anti-splitting, no native DT (PR-DT-2, prereg 1e87fde25ec2)");
        g.N("SHARED.dt_trilinear73").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S11").tasks("T3568, T3570").scope("trilinear mass matrix with <e1>, <e2>: doublets H, H~ and triplet T paired, Tbar unpaired (rank 0): not a missing-partner pattern");
        g.N("SHARED.higgs_lepton73").reg("ALGEBRAIC").struct("S11").tasks("T3569").scope("A0 doublet - lepton doublet mixing through <e2>: rank 2 (present); removable only by statistics separation (X20)");
        // ---- SHARED: Block F (e8)
        g.N("SHARED.e8_73").reg("ALGEBRAIC").all("SHARED.freudenthal_symbolic72").struct("S6").tasks("T3586-T3588").scope("e8 = e7 + sl2 + 56 x C^2 (248), c1/c2 = -24 unique from the Jacobi identity, sampled Jacobi defects 0; invariant form signature (112, 136): E8(-24); centraliser of e6 dim 8 (semisimple)");
        g.N("SHARED.e8_families73").own("NO_GO_SCOPED").reg("ALGEBRAIC").all("SHARED.e8_73").struct("S6").tasks("T3589-T3592").scope("6 copies of 27 with H-charge balance 0: (27,3) + (27bar,3bar) vector-like over e6; Distler-Garibaldi obstruction (literature label) consistent");
        // ---- P1 (Block B)
        g.N("P1.L2.face_normalisation73").reg("ALGEBRAIC").tasks("T3486").scope("face Clifford normalisation on the slab: 45/45 faces, 40/40 hinges, holonomy classes {1, 5, 13, 65}, H^1 = 0 (unique lift)");
        g.N("P1.L2.route_b73").own("NO_GO_SCOPED").all("P1.L2.face_normalisation73").tasks("T3487-T3488").scope("irreducible K-spinor face transport: taste multiplicity k_b = 2 on two gauge-equivalent lifts (scoped no-go for one taste)");
        g.N("P1.L3.relaxed73").reg("ALGEBRAIC").struct("S10").tasks("T3489").scope("relaxed first order on C(V) x A_F, T = 3, m = 1: 150 edge one-forms, omega^2 support 165");
        g.N("P1.L3.twisted73").own("NO_GO_SCOPED").struct("S10").tasks("T3490").scope("twist compatible with the Kaehler-Dirac grading: twisted first-order failures 165 (H+-)");
        g.N("P1.L4.mu2_domain73").reg("ALGEBRAIC").struct("S9").tasks("T3496-T3497").scope("PR-P1-2 (prereg 5e06d129c6ba): e <= C_Y ||D_F||^2 a with C_Y = 6; mu^2 < 0 for all Lambda^2 > C_Y f0/(2 f2) (domain-scoped native sign)");
        g.N("P1.L4.vacuum73").any("P1.L4.mu2_domain73").any("P1.L4.vacuum72").struct("S9").tasks("T3497, T3500").scope("P1 Higgs vacuum existence inside the heat-kernel expansion domain");
        g.N("P1.L4.x7b73").own("NO_GO_SCOPED").struct("S4").tasks("T3501").scope("PR-X7b (prereg f49ebb017d95): c = +1 and -1 both Majorana-admissible (dim 16) and exchanged by S: no native sign");
        g.N("P1.MAP.bridge73").own("NO_GO_SCOPED").tasks("T3494-T3495").scope("P1 -> EJP bridge obstructed: square class of the real structure -3 vs -1");
        // ---- per-path selection nodes (path differentiation)
        g.N("P7.L4.relation73").own("UNDERDETERMINED").struct("S1,S2").tasks("T3518-T3520").scope("PR-P7-2/3 (prereg 570765320aeb, fcb60e93aee0) on [3,2], [3,3], [4,3]: tau_A blind (colinear = orthogonal = 0), tau_B beta+ mixed (triangle frustration), beta- constant");
        g.N("P8.L4.relation73").own("FALSIFIED").struct("S1,S2").tasks("T3521-T3522").scope("PR-P8-2/3 (prereg 4635e5ae10da, 1dced517ce6d): tau_B at sigma8 = +1 selects orthogonal on all five non-trivial posets; sigma8 = -1 orthogonal / constant / mixed; never colinear");
        g.N("P9.L4.relation73").own("FALSIFIED").struct("S1,S2").tasks("T3523-T3524").scope("PR-P9-2/3 (prereg 50a36f54ab15, 22d3e2d2e8a5): L_A blind; L_B selects the orthogonal relation (N = 2 and continuum minimum 320/27 only at the orthogonal corner)");
        for (String k : new String[]{"P7", "P8", "P9"}) {
            g.N(k + ".L1.bosonic_carrier73").own("NO_GO_SCOPED").struct("S1,S7").tasks("T3516-T3517").scope("bosonic W-valued selector data on " + k + " defined (" + (k.equals("P7") ? "CDT vertex 0-cochains" : k.equals("P8") ? "causal-set element data" : "CFS frame data") + "); separation from the fermionic W matter not native");
            g.N(k + ".L1.selector_carrier73").any(k + ".L1.bosonic_carrier73").any("X.X20." + k).struct("S1,S7").tasks("T3536").scope("selector carrier on " + k);
            g.N(k + ".L4.pair_selection73").any(k + ".L4.relation73").any("X.X21." + k).struct("S1,S2").tasks("T3536").scope("second-selector relation on " + k);
            g.N(k + ".L4.orientation73").any("SHARED.sh_orientation73").any("X.X18." + k).struct("S9").tasks("T3549").scope("Higgs vacuum orientation on " + k);
            g.N(k + ".L4.triplet_fate73").any("SHARED.dt_moment73").any("SHARED.dt_trilinear73").any(k + ".L4.triplet_fate72").struct("S11").tasks("T3570").scope("triplet fate on " + k);
            g.N(k + ".L5.families73").any("SHARED.e8_families73").any(k + ".L5.families72").struct("S6").tasks("T3608").scope("three chiral families on " + k);
        }
        // ---- STRUCT73 tier
        for (String k : ACTIVE) {
            String[][] deps = structDeps73(k);
            for (int s = 1; s <= 11; s++) g.N(k + ".STRUCT73.S" + s).kind("STRUCT73").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).all(deps[s - 1]).tasks("T3631").scope("STRUCT component S" + s + " on " + k + " (Session 73)");
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT73.S" + s);
            g.N(k + ".STRUCT73.GATE").kind("STRUCT73_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T3631").scope("STRUCTURAL_SM gate on " + k + " (Session 73, unchanged definition)");
        }
    }
    static String[][] structDeps73(String k) {
        String[][] d = Session72TypedGraph.structDeps72(k); String[][] o = new String[11][];
        for (int s = 0; s < 11; s++) o[s] = d[s].clone();
        if (k.equals("P1")) { o[8] = new String[]{"P1.L4.ewsb", "P1.L4.vacuum73"}; return o; }
        o[0] = add(o[0], k + ".L4.pair_selection73", k + ".L1.selector_carrier73");
        o[1] = add(o[1], k + ".L4.pair_selection73");
        o[5] = replace(o[5], k + ".L5.families72", k + ".L5.families73");
        o[6] = add(o[6], k + ".L1.selector_carrier73");
        o[8] = add(o[8], k + ".L4.orientation73");
        o[10] = replace(o[10], k + ".L4.triplet_fate72", k + ".L4.triplet_fate73");
        return o;
    }
    static String[] add(String[] a, String... x) { List<String> l = new ArrayList<>(Arrays.asList(a)); l.addAll(Arrays.asList(x)); return l.toArray(new String[0]); }
    static String[] replace(String[] a, String from, String to) { String[] o = a.clone(); for (int i = 0; i < o.length; i++) if (o[i].equals(from)) o[i] = to; return o; }

    /** Validation of the Session 73 additions (same rules as Session 72). */
    static void validate73(Session71TypedGraph g, int before) {
        for (Session71TypedGraph.Node n : g.nodes) {
            for (String d : g.deps(n)) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null) { g.violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 73) { boolean cross = !n.path.equals(m.path) && !Session71TypedGraph.neutral(n.path) && !Session71TypedGraph.neutral(m.path); if (cross && !n.kind.equals("MAP")) g.violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) g.violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) g.violations.add("michel-feeds-struct:" + n.id); }
                if (n.session < 73 && m.session == 73) g.violations.add("old-node-depends-on-s73:" + n.id); }
            if (n.kind.equals("STRUCT73")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) g.violations.add("shared-without-map:" + n.id); }
        }
        Map<String, Integer> col = new HashMap<>(); for (Session71TypedGraph.Node n : g.nodes) if (g.cyc(n.id, col)) { g.violations.add("cycle:" + n.id); break; }
    }
    static int count73(Session71TypedGraph g) { int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.session == 73) c++; return c; }

    /**
     * T3538, T3633 ({@code CCDRFinitePath.typed-graph-73}). Input [query, mode] (mode 0 author: X1a/X3 PROVISIONAL, X4 ADOPTED; 1 all extensions; 2 none). Rows:
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #STRUCT73, #STRUCT73_GATE, #Session 73 nodes, flag(every Session 72 node keeps its status)]; [#status 0..7 (DERIVED .. OPEN)]
     * query 1: per active path (1, 7, 8, 9): [path, status S1 .. S11 of Pk.STRUCT73, status of Pk.STRUCT73.GATE]
     * query 2: [#X20 nodes, #X21 nodes, #FALSIFIED Session 73 nodes, #UNDERDETERMINED Session 73 nodes, #michel-feeds-struct, #shared-without-map, #cross-path-without-map, #old-node rewired,
     *           #STRUCT73 components whose status differs between P7 and P8, between P7 and P9, between P8 and P9]
     * </pre>
     */
    public static RationalMatrix typedGraph73(Rational[] in) { return Session60P1Derivation.memo("typedGraph73", in, () -> typedGraph73Impl(in)); }
    static RationalMatrix typedGraph73Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 2, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (q == 0) { Session71TypedGraph b = Session72TypedGraph.spec(); Session71TypedGraph.Eval be = b.eval(b.enabled(mode)); boolean same = true; for (Session71TypedGraph.Node n : b.nodes) same &= be.status(n.id) == ev.status(n.id);
            out.add(Session71TypedGraph.row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("STRUCT73"), g.count("STRUCT73_GATE"), count73(g), same ? 1 : 0));
            long[] c = new long[8]; for (Session71TypedGraph.Node n : g.nodes) c[ev.status(n.id)]++; out.add(Session71TypedGraph.row(c)); }
        else if (q == 1) { for (String k : ACTIVE) { long[] r = new long[13]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 11; s++) r[s] = ev.status(k + ".STRUCT73.S" + s); r[12] = ev.status(k + ".STRUCT73.GATE"); out.add(Session71TypedGraph.row(r)); } }
        else { int x20 = 0, x21 = 0, fal = 0, und = 0, mi = 0, sh = 0, cr = 0, rw = 0;
            for (Session71TypedGraph.Node n : g.nodes) { if (n.id.startsWith("X.X20.")) x20++; if (n.id.startsWith("X.X21.")) x21++; if (n.session == 73 && n.own.equals("FALSIFIED")) fal++; if (n.session == 73 && n.own.equals("UNDERDETERMINED")) und++; }
            for (String v : g.violations) { if (v.startsWith("michel")) mi++; if (v.startsWith("shared-without-map")) sh++; if (v.startsWith("cross-path")) cr++; if (v.startsWith("old-node")) rw++; }
            int[] diff = new int[3]; String[][] pairs = {{"P7", "P8"}, {"P7", "P9"}, {"P8", "P9"}};
            for (int p = 0; p < 3; p++) for (int s = 1; s <= 11; s++) { String a = pairs[p][0] + ".STRUCT73.S" + s, b = pairs[p][1] + ".STRUCT73.S" + s;
                if (ev.status(a) != ev.status(b) || !blockerLabels(g, ev, a).equals(blockerLabels(g, ev, b))) diff[p]++; }
            out.add(Session71TypedGraph.row(x20, x21, fal, und, mi, sh, cr, rw, diff[0], diff[1], diff[2])); }
        return Session60P1Derivation.rows(out);
    }
    /** Own-status labels of the blockers of a node with the path prefix removed (to compare rows across paths). */
    static TreeSet<String> blockerLabels(Session71TypedGraph g, Session71TypedGraph.Eval ev, String id) { TreeSet<String> o = new TreeSet<>(); for (String b : ev.blockers(id)) o.add(g.byId.get(b).own); return o; }

    /** Writes the Session 73 typed graph JSON (nodes with statuses in the three modes + the Session 73 STRUCT table). Usage: main(outFile). */
    public static void main(String[] args) throws Exception {
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1)), z = g.eval(g.enabled(2));
        StringBuilder b = new StringBuilder("{\n \"session\": 73,\n \"tasks\": \"T3471-T3640\",\n \"generator\": \"mathematics.topology.Session73TypedGraph (Java source of truth)\",\n");
        b.append(" \"n_nodes\": ").append(g.nodes.size()).append(",\n \"n_edges\": ").append(g.edges()).append(",\n \"violations\": ").append(Session71TypedGraph.jl(g.violations)).append(",\n \"extensions\": ").append(Session71TypedGraph.jl(g.ext)).append(",\n");
        b.append(" \"struct_table\": ").append(Session73StructGate.json(g)).append(",\n \"nodes\": [\n");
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
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "TASK3471_PLUS_TYPED_GRAPH.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("wrote " + p + " nodes=" + g.nodes.size() + " edges=" + g.edges() + " violations=" + g.violations.size());
    }
}
