package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 75 (T3811-T3980) typed graph v10: the Session 74 graph (rebuilt fresh) plus the Session 75 nodes and the STRUCT75 tier {@code Pk.STRUCT75.S1..S11} /
 * {@code Pk.STRUCT75.GATE} on the active paths. Author inputs AD-1..AD-7 (docs/audit/AUTHOR_DECISIONS_S75.json): X23a.P7 carries adoption AUTHOR_DEFINITION (AD-2),
 * so it is enabled in the author mode and every dependant is CONDITIONAL_ON[X23a.P7:AUTHOR_DEFINITION]; X22.P7 / X23b.P7 stay NONE (AD-1: saturation is not assumed to
 * imply purity; T3828-T3829 show it does not); X25 (independent bosonic Higgs carrier) is added with adoption NONE; X10-SEL (selection of the frame representative)
 * is open; X17 is a conditional model only (AD-5), never wired into the native STRUCT75 rows.
 * Block A rewiring (T3816): the implication (X22.P7 and X23a.P7 and X23b.P7) =&gt; X14.P7 content is the node P7.L4.x14_content75; the P7 selection chain
 * P7.L4.selection_chain75 takes X14 or that implication as alternatives, and STRUCT75 S1/S2 on P7 consume the chain only (no separate line_selection
 * dependency), so the implied content is not counted twice. The Session 74 X23a.P7 node is the only pre-existing node whose own data changes (adoption), authorised by AD-2.
 */
public final class Session75TypedGraph {
    private Session75TypedGraph() {}
    public static final String[] ACTIVE = Session71TypedGraph.ACTIVE;
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }

    static Session71TypedGraph build() {
        Session71TypedGraph g = Session74TypedGraph.build(); int before = g.nodes.size();
        g.byId.get("X.X23a.P7").adopt("AUTHOR_DEFINITION");
        g.currentSession = 75; session75(g); g.flush(); validate75(g, before); return g;
    }

    static void session75(Session71TypedGraph g) {
        // ---- register v10
        g.N("X.X25").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S9,S11").tasks("T3818, T3881").scope("independent bosonic A0-valued Higgs carrier phi (not generated natively: D_F = 0, no fluctuation Higgs, Session 74)");
        g.N("X.X10-SEL").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1").tasks("T3819").scope("open selection of the frame representative within the X10 representative convention (AD-7)");
        // ---- Block B
        g.N("P7.L4.x23a_provenance75").reg("ALGEBRAIC").tasks("T3826").scope("repository Whitney machinery on 0-forms = barycentric P1 interpolation (exact, n = 1..4); never applied to P7 rank-one labels before Session 74 PR-P7-LIN: X23a.P7 not pre-existing -> AUTHOR_DEFINITION (AD-2)");
        g.N("P7.L4.sat_purity75").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T3828-T3829").scope("saturation quantities are geometric (degree ratios, area ratios, cell loads); saturated-vertex fixed points include rank-2 Albert elements; orthogonal pure endpoints have non-pure affine interiors: saturation does not imply X22 or X23b");
        g.N("SHARED.q_polarisation75").reg("ALGEBRAIC").all("SHARED.pure_spinor_cone74").struct("S1,S2").tasks("T3836").scope("q symmetric complex-bilinear (A0*-valued); q((1-s)x + s y) = 2 s (1-s) q(x, y) for pure x, y; q(e1, e2) = 0, q(e1, f1) != 0");
        g.N("SHARED.isotropic75").reg("ALGEBRAIC").all("SHARED.q_polarisation75").struct("S1,S11").tasks("T3837, T3851").scope("pure e -> L_e (5-dim, B-isotropic, maximal); dim(L_x cap L_y) = 5 / 3 / 1 for identical / colinear / orthogonal on all 324 test pairs; L_e1 cap L_e2 = 6Y = +2 sector");
        g.N("P7.L4.every_edge75").reg("ALGEBRAIC").all("SHARED.q_polarisation75").struct("S1,S2").tasks("T3830-T3831").scope("under X22 + X23a + X23b every edge is identical or colinear-decomposable (polarisation + Jordan rank additivity; 324/324 pairs; [3,2], [3,3], [4,3] exceptions 0); admissible triangles = cone planes or degenerate");
        g.N("P7.L4.vertex_star75").reg("ALGEBRAIC").all("P7.L4.every_edge75", "SHARED.point_line74").struct("S1,S2").tasks("T3832").scope("so(10) star stabiliser: 0 lines 24, 1 line 12 (= g''), 2 lines 6, 3 lines 4, 4 lines 4: g'' contained iff <= 1 line, equal iff exactly 1");
        g.N("P7.L4.global_stab75").reg("ALGEBRAIC").all("P7.L4.vertex_star75").struct("S1,S2,S10").tasks("T3833, T3942").scope("no non-constant admissible configuration on [3,3] / [4,3] has global stabiliser g''; stab(e1, l) != stab(e2, l), intersection 11: local g'' copies glue as a conjugacy class (groupoid), not one group");
        g.N("P7.L4.refinement75").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1").tasks("T3834").scope("colinear stars refinement-invariant; cone-plane stars are not (star stabiliser 6 -> 5 after one barycentric subdivision)");
        g.N("P7.L4.edge_select75").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1").tasks("T3835").scope("local reduction rules act on all incident edges (degree 4..6 on [3,3]); no one-active-edge selection");
        g.N("P7.L4.line_selection75").all("P7.L4.every_edge75", "X.X22.P7", "X.X23a.P7", "X.X23b.P7").struct("S1,S2").tasks("T3842-T3845").scope("colinear-decomposable relation on P7 from the every-edge theorem; conditional on X22, X23a (AUTHOR_DEFINITION), X23b");
        g.N("P7.L4.x14_content75").all("P7.L4.line_selection75", "P7.L4.vertex_star75").struct("S1,S2").tasks("T3816, T3844").scope("implication (X22.P7 and X23a.P7 and X23b.P7) => X14.P7 content (point + line stabiliser g'' at every vertex star with one line)");
        g.N("P7.L4.selection_chain75").all("SHARED.selection_orbit71").any("SHARED.selection_types71").any("X.X14").any("P7.L4.x14_content75").struct("S1,S2,S3,S4,S5,S7,S8,S9").tasks("T3816, T3843").scope("P7 selection chain: X14 or its implied content (no double counting)");
        // ---- Block C
        g.N("SHARED.dt_separator75").reg("ALGEBRAIC").all("SHARED.isotropic75").struct("S11").tasks("T3852").scope("S = (P1 - P2)^2 = 1/4 on H + H~, 0 on T + T~ (repository normalisation); [P1, P2] = 0; S commutes with g'' but not with k");
        g.N("P7.L4.portal_kappa75").own("BLOCKED").struct("S11").tasks("T3853-T3856, T3872").scope("PR-DT-5: no native selector-phi action (D_F = 0, phi not native): kappa undefined; {1, P1, P2, P1P2} realise every sector pattern; ordering kappa > 0 => Delta = -kappa/4 only conditional; light doublet needs a cancellation");
        g.N("P7.L4.dt_protection75").own("NO_GO_SCOPED").struct("S11").tasks("T3857-T3858, T3864-T3866").scope("PR-DT-6: T M (19) = complexified k-orbit tangent (19): no moduli; q(e1, .) maps T M onto the 6Y = +2 triplet (3), not H + H~");
        g.N("P7.L4.missing_partner75").own("NO_GO_SCOPED").struct("S11").tasks("T3859").scope("joint pairing leaves only the 6Y = +2 triplet unpaired; doublets paired: no missing-partner separation");
        g.N("P7.L4.triplet_fate75").all("SHARED.dt_separator75", "P7.L4.portal_kappa75").struct("S11").tasks("T3869").scope("S11 on P7 (statistics-consistent, Session 75)");
        // ---- Block D
        g.N("SHARED.sh3_orientation75").own("UNDERDETERMINED").reg("ALGEBRAIC").struct("S9").tasks("T3882-T3884").scope("PR-SH-3: candidate trace Tr D^2, D^4, D^6 per unit direction identical on all four sectors (8/9, 4/81, 2/729); no derived background coupling; native action does not contain the trace: TIE_PERSISTS");
        g.N("SHARED.vacuum75").reg("ALGEBRAIC").struct("S9").tasks("T3887-T3892").scope("conditional vacuum direction h in H: g''-stabiliser 9, orbit 3; triplet direction stabiliser 7; B pairs H with H~ only (dual modules): native data do not choose H versus H~");
        g.N("P7.L4.orientation75").any("SHARED.sh3_orientation75").any("X.X18.P7").struct("S9").tasks("T3896-T3897").scope("Higgs vacuum orientation on P7 (Session 75)");
        // ---- Block E
        g.N("SHARED.z6_w_a0_75").reg("ALGEBRAIC").struct("S2").tasks("T3905").scope("kernel of SU(3) x SU(2) x U(1) on W + A0 = Z6 (cyclic): Phi injective in the A0 slot and so(10)-equivariant");
        g.N("SHARED.group_stab75").own("BLOCKED").struct("S2").tasks("T3906").scope("group-level point-plus-line stabiliser: Lie algebra 12 (so(10)) / 13 (k); component group not computed (no exact group enumeration)");
        g.N("SHARED.breaking_chain75").reg("ALGEBRAIC").struct("S9,S10").tasks("T3944").scope("so(10): 45 -> 24 -> 12 -> 9 (broken 21 / 12 / 3); k: 46 -> 25 -> 13 -> 10 (21 / 12 / 3); the reported 21 / 13 / 3 mixes the k and so(10) conventions");
        // ---- Block F
        g.N("SHARED.families75").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6").tasks("T3921-T3935").scope("KD taste 4, spatial so(3) on taste 2 + 2, index 0 per taste; Albert rank-3: Peirce-1/2 of E11, E33 not g''-invariant and with different 6Y spectra; no three-family route");
        g.N("SHARED.anomaly75").reg("ALGEBRAIC").struct("S5").tasks("T3933").scope("W: Tr Y = Tr Y^3 = mixed = su(3)^3 = 0, 4 doublets (even)");
        g.N("P7.L5.families75").any("SHARED.families75").any("P7.L5.families74").struct("S6").tasks("T3937, T3939").scope("three chiral families on P7 (Session 75)");
        // ---- Block G
        g.N("P7.L1.x17_min75").all("X.X17", "P7.L4.global_stab75").struct("S10").tasks("T3941-T3948").scope("conditional X17-min link model (AD-5): independent g''-valued links; not wired into native STRUCT75");
        g.N("P7.L2.spin_lift75").reg("ALGEBRAIC").struct("S10").tasks("T3946").scope("SO(1,1) Regge holonomy (identity component) lifts to Spin(1,1) over Q(sqrt u); not over Q for non-square u");
        g.N("P9.L4.line_rule75").own("UNDERDETERMINED").reg("ALGEBRAIC").struct("S1,S2").tasks("T3953").scope("PR-P9-N7: N = 7 minimisers mixed (2 minimisers, census 4 / 20 / 18 / 0): no native line condition");
        // ---- STRUCT75 tier
        for (String k : ACTIVE) {
            String[][] deps = structDeps75(k);
            for (int s = 1; s <= 11; s++) g.N(k + ".STRUCT75.S" + s).kind("STRUCT75").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).all(deps[s - 1]).tasks("T3966").scope("STRUCT component S" + s + " on " + k + " (Session 75)");
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT75.S" + s);
            g.N(k + ".STRUCT75.GATE").kind("STRUCT75_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T3966").scope("STRUCTURAL_SM gate on " + k + " (Session 75, unchanged definition)");
        }
    }
    static String[][] structDeps75(String k) {
        String[][] d = Session74TypedGraph.structDeps74(k); String[][] o = new String[11][];
        for (int s = 0; s < 11; s++) o[s] = d[s].clone();
        if (!k.equals("P7")) return o;
        for (int s = 0; s < 11; s++) o[s] = Session74TypedGraph.replace(o[s], "SHARED.selection_chain71", "P7.L4.selection_chain75");
        o[0] = remove(o[0], "P7.L4.line_selection74"); o[1] = remove(o[1], "P7.L4.line_selection74");
        o[5] = Session74TypedGraph.replace(o[5], "P7.L5.families74", "P7.L5.families75");
        o[8] = Session74TypedGraph.replace(o[8], "P7.L4.orientation74", "P7.L4.orientation75");
        o[10] = Session74TypedGraph.replace(o[10], "P7.L4.triplet_fate74", "P7.L4.triplet_fate75");
        return o;
    }
    static String[] remove(String[] a, String x) { List<String> l = new ArrayList<>(Arrays.asList(a)); l.remove(x); return l.toArray(new String[0]); }

    /** Validation of the Session 75 additions (Session 74 rules + no-double-count check: no STRUCT75 P7 row depends both on the chain and on line_selection directly). */
    static void validate75(Session71TypedGraph g, int before) {
        for (Session71TypedGraph.Node n : g.nodes) {
            for (String d : g.deps(n)) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null) { g.violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 75) { boolean cross = !n.path.equals(m.path) && !Session71TypedGraph.neutral(n.path) && !Session71TypedGraph.neutral(m.path); if (cross && !n.kind.equals("MAP")) g.violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) g.violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) g.violations.add("michel-feeds-struct:" + n.id); }
                if (n.session < 75 && m.session == 75) g.violations.add("old-node-depends-on-s75:" + n.id); }
            if (n.kind.equals("STRUCT75")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) g.violations.add("shared-without-map:" + n.id);
                if (n.all.contains("P7.L4.selection_chain75") && (n.all.contains("P7.L4.line_selection74") || n.all.contains("P7.L4.line_selection75"))) g.violations.add("double-count:" + n.id); }
        }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT75")) for (String x : Session74TypedGraph.closure(g, n.id)) if (Arrays.asList(Session74TypedGraph.STATS_EXCLUDED).contains(x)) g.violations.add("statistics-inconsistent-feeds-struct75:" + n.id + "<-" + x);
        Map<String, Integer> col = new HashMap<>(); for (Session71TypedGraph.Node n : g.nodes) if (g.cyc(n.id, col)) { g.violations.add("cycle:" + n.id); break; }
    }
    static int count75(Session71TypedGraph g) { int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.session == 75) c++; return c; }

    /**
     * T3848, T3873, T3899, T3915, T3959, T3968 ({@code CCDRFinitePath.typed-graph-75}). Input [query, mode] (mode 0 author: AD-1..AD-7; 1 all extensions; 2 none). Rows:
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #STRUCT75, #STRUCT75_GATE, #Session 75 nodes, #Session 74 nodes whose status changed (author-authorised changes only)]; [#status 0..7]
     * query 1: per active path: [path, status S1 .. S11 of Pk.STRUCT75, status of Pk.STRUCT75.GATE]
     * query 2: [#EXT with adoption != NONE, flag(X23a.P7 = AUTHOR_DEFINITION), flag(X25 present, NONE), flag(X10-SEL present), #double-count violations, #michel-feeds-struct, #shared-without-map, #cross-path-without-map, #old-node rewired]
     * </pre>
     */
    public static RationalMatrix typedGraph75(Rational[] in) { return Session60P1Derivation.memo("typedGraph75", in, () -> typedGraph75Impl(in)); }
    static RationalMatrix typedGraph75Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 2, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (q == 0) { Session71TypedGraph b = Session74TypedGraph.spec(); Session71TypedGraph.Eval be = b.eval(b.enabled(mode)); int changed = 0; for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) changed++;
            out.add(Session71TypedGraph.row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("STRUCT75"), g.count("STRUCT75_GATE"), count75(g), changed));
            long[] c = new long[8]; for (Session71TypedGraph.Node n : g.nodes) c[ev.status(n.id)]++; out.add(Session71TypedGraph.row(c)); }
        else if (q == 1) { for (String k : ACTIVE) { long[] r = new long[13]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 11; s++) r[s] = ev.status(k + ".STRUCT75.S" + s); r[12] = ev.status(k + ".STRUCT75.GATE"); out.add(Session71TypedGraph.row(r)); } }
        else { int dc = 0, mi = 0, sh = 0, cr = 0, rw = 0; for (String v : g.violations) { if (v.startsWith("double-count")) dc++; if (v.startsWith("michel")) mi++; if (v.startsWith("shared-without-map")) sh++; if (v.startsWith("cross-path")) cr++; if (v.startsWith("old-node")) rw++; }
            out.add(Session71TypedGraph.row(g.author().size(), g.byId.get("X.X23a.P7").adoption.equals("AUTHOR_DEFINITION") ? 1 : 0, g.byId.containsKey("X.X25") && g.byId.get("X.X25").adoption.equals("NONE") ? 1 : 0, g.byId.containsKey("X.X10-SEL") ? 1 : 0, dc, mi, sh, cr, rw)); }
        return Session60P1Derivation.rows(out);
    }

    /** Statuses of the Session 74 nodes that change between the Session 74 and Session 75 graphs in a mode (id -> "old->new"). */
    public static Map<String, String> changed(int mode) { Session71TypedGraph g = spec(), b = Session74TypedGraph.spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)), be = b.eval(b.enabled(mode)); Map<String, String> o = new TreeMap<>();
        for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) o.put(n.id, Session71TypedGraph.STATUS[be.status(n.id)] + "->" + Session71TypedGraph.STATUS[ev.status(n.id)]); return o; }

    /** Writes the Session 75 typed graph JSON (nodes with statuses in the three modes + the Session 75 STRUCT table). Usage: main(outFile). */
    public static void main(String[] args) throws Exception {
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1)), z = g.eval(g.enabled(2));
        StringBuilder b = new StringBuilder("{\n \"session\": 75,\n \"version\": \"v10\",\n \"tasks\": \"T3811-T3980\",\n \"generator\": \"mathematics.topology.Session75TypedGraph (Java source of truth)\",\n");
        b.append(" \"n_nodes\": ").append(g.nodes.size()).append(",\n \"n_edges\": ").append(g.edges()).append(",\n \"violations\": ").append(Session71TypedGraph.jl(g.violations)).append(",\n \"extensions\": ").append(Session71TypedGraph.jl(g.ext)).append(",\n");
        b.append(" \"author_enabled\": ").append(Session71TypedGraph.jl(new ArrayList<>(new TreeSet<>(g.author())))).append(",\n");
        b.append(" \"changed_vs_session74_author\": {"); int i0 = 0; for (Map.Entry<String, String> e : changed(0).entrySet()) b.append(i0++ > 0 ? ", " : "").append(Session71TypedGraph.js(e.getKey())).append(": ").append(Session71TypedGraph.js(e.getValue())); b.append("},\n");
        b.append(" \"struct_table\": ").append(Session75StructGate.json(g)).append(",\n \"nodes\": [\n");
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
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "TASK3811_PLUS_TYPED_GRAPH.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("wrote " + p + " nodes=" + g.nodes.size() + " edges=" + g.edges() + " violations=" + g.violations.size());
    }
}
