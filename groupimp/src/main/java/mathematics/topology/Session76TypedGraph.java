package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 76 (T3981-T4150) typed graph v11: the Session 75 graph (rebuilt fresh, author state AD-1..AD-7 unchanged) plus the Session 76 nodes and the STRUCT76 tier
 * {@code Pk.STRUCT76.S1..S11} / {@code Pk.STRUCT76.GATE} on the active paths. Author inputs AD-8..AD-10 (docs/audit/AUTHOR_DECISIONS_S76.json):
 * <ul>
 * <li>AD-8: native transporter-torsor geometry is native geometry; sections / connection / gauge dynamics stay behind X17 (adoption NONE): the X17-min route into
 *     S10 is an any-of alternative that requires X.X17 and is therefore never enabled in the author state;</li>
 * <li>AD-9: every coefficient sign not fixed by a native theorem is an entry of X26.P7 (adoption NONE); nodes that need such a sign depend on X.X26.P7;</li>
 * <li>AD-10: the induced action is native only if every ingredient is native; the fermionic induced action needs phi (X25 NONE) and a regulator: BLOCKED.</li>
 * </ul>
 * No pre-existing node changes its own data (validate76 checks that no Session &lt; 76 node depends on a Session 76 node). STRUCT76 rows on P7 consume the
 * Session 76 any-of nodes, each of which keeps the Session 75 node as one alternative, so the native outcome can only improve if a Session 76 route is genuinely native.
 */
public final class Session76TypedGraph {
    private Session76TypedGraph() {}
    public static final String[] ACTIVE = Session71TypedGraph.ACTIVE;
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }

    static Session71TypedGraph build() {
        Session71TypedGraph g = Session75TypedGraph.build(); int before = g.nodes.size();
        g.currentSession = 76; session76(g); g.flush(); validate76(g, before); return g;
    }

    static void session76(Session71TypedGraph g) {
        // ---- register v11 (AD-9)
        g.N("X.X26.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S9,S11").tasks("T3987, T4012").scope("register of unresolved P7 bosonic-action data (AD-9): gamma, epsilon (edge), Dirichlet normalisation a, selector mass m, quartic g1, portal kappa, mu^2, cross couplings; adoption NONE, not a licence to select");
        // ---- Block B (native P7 action)
        g.N("SHARED.invariant_algebra76").reg("ALGEBRAIC").struct("S1,S9").tasks("T3996").scope("complete candidate invariant algebra: one invariant Hermitian form on W (inertia (16,0)) and on A0 (10,0); no holomorphic invariants; quadratic 1, quartic 2 (h^2, |q|^2), edge 19, mixed W-A0 15; Phi so(10)-invariant but centre-charged (cubic Re Phi forbidden)");
        g.N("P7.L4.action_provenance76").own("BLOCKED").struct("S1,S9").tasks("T3997, T4008").scope("PR-ACT-1: no native variational principle selects one action from the invariant family (invariant availability only); induced fermionic action needs phi (X25 NONE) and a regulator (AD-10): BLOCKED");
        g.N("P7.L1.kinetic76").reg("ALGEBRAIC").all("X.X3").struct("S1").tasks("T3998, T4015-T4016").scope("Euclidean cotangent Hodge weights w_t = 1/2, w_s = 3/4 at alpha = 5/4; Dirichlet form PSD with kernel = constants iff alpha > 1/2 (contains the X3 region alpha > 7/12); a < 0 excluded by kinetic positivity");
        g.N("SHARED.boundedness76").reg("ALGEBRAIC").all("SHARED.invariant_algebra76").struct("S1").tasks("T3999").scope("rho_max = max |q(x)|^2 / h(x,x)^2 = 8 on the pure cone side; boundedness iff g1 >= 0 and g1 + 8 gamma >= 0 (vertex); sufficient edge condition g1 + 8 gamma^- + 4 d_max eps^- >= 0");
        g.N("P7.L4.purity_vacuum76").reg("ALGEBRAIC").all("SHARED.boundedness76", "P7.L1.kinetic76").struct("S1").tasks("T4000-T4001").scope("with a, gamma, eps > 0 the unique minima are constant pure configurations (D = 0 iff constant): constant-vacuum stabiliser 24 (so10) / 25 (k), not g''; purity and edge admissibility are full-action vacuum conditions only in that chamber");
        g.N("P7.L4.strip_vacua76").own("NO_GO_SCOPED").reg("ALGEBRAIC").all("P7.L4.purity_vacuum76").struct("S1,S2").tasks("T4002, T4010-T4011").scope("exact strip minimisation [3,2], [3,3], [4,3], [4,4], 12 sign chambers, 17-label alphabet: for a > 0 minima are constant pure (+,+,+), identical/orthogonal (+,+,-) or impure (gamma < 0); colinear one-line-per-star never a minimiser; lines only for a < 0 (excluded)");
        g.N("P7.L4.selection_chain76").any("P7.L4.selection_chain75").any("P7.L4.strip_vacua76", "X.X26.P7").struct("S1,S2,S3,S4,S5,S7,S8,S9").tasks("T4011, T4023").scope("P7 selection chain after the action: Session 75 chain or a full-action line selection (none found natively)");
        g.N("P7.L4.portal_nolink76").own("BLOCKED").all("X.X26.P7").struct("S11").tasks("T4003").scope("no-link portal: kappa sign not fixed natively (no native selector-phi action, phi not native); recorded in X26.P7");
        g.N("P7.L4.mu2_76").own("BLOCKED").all("X.X26.P7").struct("S9").tasks("T4004").scope("mu^2: no native determination (no native phi action, induced action regulator-dependent and needs X25): X26.P7");
        g.N("SHARED.vacuum_orientation76").own("UNDERDETERMINED").reg("ALGEBRAIC").struct("S9").tasks("T4005, T4009").scope("doublet vs triplet orientation: B pairs H with H~ and T with T~; no native invariant separates the doublet direction without the portal sign (X26)");
        g.N("P7.L4.orientation76").any("P7.L4.orientation75").any("SHARED.vacuum_orientation76", "P7.L4.mu2_76").struct("S9").tasks("T4005, T4023").scope("Higgs vacuum orientation on P7 (Session 76)");
        g.N("P7.L4.hessian76").reg("ALGEBRAIC").struct("S1").tasks("T4006").scope("selector Hessian at the pure vacua e1, f1, e1+e2: q-rank 5, kernel 21 = orbit tangent, 11 positive modes (10 negative if gamma < 0)");
        g.N("SHARED.accidental76").reg("ALGEBRAIC").struct("S1,S11").tasks("T4007, T4054").scope("symmetry algebra of {h, |q|^2} in u(16) = k (46): no accidental symmetry; at gamma = 0 it is u(16) (256), giving 10 pseudo-Goldstones along the 21-dim orbit complement");
        // ---- Block C (transporter torsors, AD-8)
        g.N("SHARED.torsor76").reg("ALGEBRAIC").struct("S10").tasks("T4026, T4029-T4030").scope("decorated point+line stars form one k-orbit (dim 33 = 21 + 12); torsor Tor(p1, p2) = U Stab(p1) nonempty for equal types, empty across types (two-line star stab 9, orthogonal 17)");
        g.N("SHARED.groupoid76").reg("ALGEBRAIC").all("SHARED.torsor76").struct("S10").tasks("T4027, T4033").scope("action groupoid: composition, inverses, gauge law exact; flat section holonomy 1; with a non-canonical section the triangle holonomy is s = exp(3 pi Y) in Stab(p1), section dependent");
        g.N("SHARED.wilson76").reg("ALGEBRAIC").all("SHARED.groupoid76").struct("S10").tasks("T4028").scope("class functions W_W, W_A0 gauge invariant on holonomies; W_A0(s) = 8/5; theta^2 coefficient 1/2; native torsor geometry, no native dynamics");
        g.N("P7.L1.s10_torsor76").all("MAP.SHARED->P7", "SHARED.wilson76", "X.X17").struct("S10").tasks("T4030, T4041").scope("X17-min connection on the native torsor groupoid: sections, link variables and gauge action need X17 (AD-8)");
        g.N("P7.L1.s10_76").any("P7.L1.local_gauge72").any("P7.L1.s10_torsor76").struct("S10").tasks("T4041").scope("S10 on P7 (Session 76): Session 72 local gauge node or the X17-min torsor connection");
        g.N("P7.L4.covariant_portal76").own("FALSIFIED").all("SHARED.torsor76").struct("S11").tasks("T4031").scope("PR-DT-8b: with genuine transporters U P1 U^-1 = P2 and the covariant difference has no S-portal (kappa_8b = 0); the non-covariant U = 1 version gives kappa = -1 with non-native coefficient sign (X26)");
        // ---- Block D (anti-splitting, PR-DT-7, carriers)
        g.N("SHARED.anti_splitting76").reg("ALGEBRAIC").struct("S11").tasks("T4051-T4052").scope("four-sector table of {I, P1, P2, P1P2, S, (P1+P2)^2, O*}: commutant 4 = rank 4; AS_univ refuted (C1, C2); AS_both refuted in C1, proven in C2 (T in common kernel, nonnegative generators)");
        g.N("P7.L4.protected_kernel76").own("NO_GO_SCOPED").all("SHARED.anti_splitting76").struct("S11").tasks("T4053, T4057").scope("PR-DT-7: common kernel of selector operators = T sector (3), no doublet; fluctuation tangent at e1 has no doublet; complement 5 = L + d^c (doublet and triplet together): no protected light doublet");
        g.N("SHARED.carriers76").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S11").tasks("T4055-T4058, T4060").scope("gauge-Higgs: ad(Y) on k has no 6Y = +-3 modes (no gauge-Higgs doublet); E6 27 = 1 + 10 + 16 (3 doublets, 4 triplets, e6 not native); two-star intersection 11 unprotected");
        g.N("P7.L4.triplet_fate76").all("SHARED.dt_separator75", "P7.L4.portal_nolink76", "P7.L4.protected_kernel76").struct("S11").tasks("T4067").scope("S11 on P7 (Session 76): scenario A requires a protected doublet (AD-3)");
        // ---- Block E
        g.N("SHARED.yukawa_cg76").reg("ALGEBRAIC").struct("S8").tasks("T4076-T4077, T4079-T4080").scope("Phi on 6Y sectors: 9 nonzero blocks of 84, 6Y conserving, single invariant; down = charged lepton and up = neutrino Dirac per component at the so(10) point; triplet blocks 5 (QQ, QL present); nu^c nu^c absent");
        g.N("SHARED.group_stab76").reg("ALGEBRAIC").struct("S2").tasks("T4078, T4081, T4083").scope("point+line stabiliser 13 (k) / 12 (so10) = g'', derived 11, centre 1 / 2; transitive on the incidence manifold; U(1)_Y period 12 pi; kernel order 6 on W = on W + A0; connectedness argued via pi_1 (literature input)");
        // ---- Block F
        g.N("SHARED.family_routes76").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6").tasks("T4096-T4103").scope("E8(-24) reproduced (248, Jacobi 0, (112,136)); centraliser of e6 is A2 (8, simple): no so(3,1) commuting with e6; (27,3)+(27bar,3bar) vector-like; triality permutes Peirce spaces (sigma W cap W = 8); W content once in 27");
        g.N("P7.L5.families76").any("P7.L5.families75").any("SHARED.family_routes76").struct("S6").tasks("T4110, T4112").scope("three chiral families on P7 (Session 76)");
        // ---- Block G
        g.N("P8.L4.action76").own("BLOCKED").struct("S1").tasks("T4123-T4124").scope("P8 order-native action: no variational principle on the order structure; invariant family only");
        g.N("P9.L4.line_rule76").own("UNDERDETERMINED").reg("ALGEBRAIC").struct("S1,S2").tasks("T4126-T4127").scope("PR-P9-N8: N = 8 minimiser mixed (1 minimiser, census 3 / 13 / 12 / 0): no native line condition");
        // ---- STRUCT76 tier
        for (String k : ACTIVE) {
            String[][] deps = structDeps76(k);
            for (int s = 1; s <= 11; s++) g.N(k + ".STRUCT76.S" + s).kind("STRUCT76").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).all(deps[s - 1]).tasks("T4136").scope("STRUCT component S" + s + " on " + k + " (Session 76)");
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT76.S" + s);
            g.N(k + ".STRUCT76.GATE").kind("STRUCT76_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T4136").scope("STRUCTURAL_SM gate on " + k + " (Session 76, unchanged definition)");
        }
    }
    static String[][] structDeps76(String k) {
        String[][] o = Session75TypedGraph.structDeps75(k);
        if (!k.equals("P7")) return o;
        for (int s = 0; s < 11; s++) o[s] = Session74TypedGraph.replace(o[s], "P7.L4.selection_chain75", "P7.L4.selection_chain76");
        o[1] = add(o[1], "SHARED.group_stab76");
        o[5] = Session74TypedGraph.replace(o[5], "P7.L5.families75", "P7.L5.families76");
        o[7] = add(o[7], "SHARED.yukawa_cg76");
        o[8] = Session74TypedGraph.replace(o[8], "P7.L4.orientation75", "P7.L4.orientation76");
        o[9] = Session74TypedGraph.replace(o[9], "P7.L1.local_gauge72", "P7.L1.s10_76");
        o[10] = Session74TypedGraph.replace(o[10], "P7.L4.triplet_fate75", "P7.L4.triplet_fate76");
        return o;
    }
    static String[] add(String[] a, String x) { String[] o = Arrays.copyOf(a, a.length + 1); o[a.length] = x; return o; }

    /** Validation of the Session 76 additions (Session 75 rules applied to Session 76 nodes and the STRUCT76 tier). */
    static void validate76(Session71TypedGraph g, int before) {
        for (Session71TypedGraph.Node n : g.nodes) {
            for (String d : g.deps(n)) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null) { g.violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 76) { boolean cross = !n.path.equals(m.path) && !Session71TypedGraph.neutral(n.path) && !Session71TypedGraph.neutral(m.path); if (cross && !n.kind.equals("MAP")) g.violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) g.violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) g.violations.add("michel-feeds-struct:" + n.id); }
                if (n.session < 76 && m.session == 76) g.violations.add("old-node-depends-on-s76:" + n.id); }
            if (n.kind.equals("STRUCT76")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) g.violations.add("shared-without-map:" + n.id);
                if (n.all.contains("P7.L4.selection_chain76") && (n.all.contains("P7.L4.line_selection74") || n.all.contains("P7.L4.line_selection75"))) g.violations.add("double-count:" + n.id); }
        }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT76")) for (String x : Session74TypedGraph.closure(g, n.id)) if (Arrays.asList(Session74TypedGraph.STATS_EXCLUDED).contains(x)) g.violations.add("statistics-inconsistent-feeds-struct76:" + n.id + "<-" + x);
        Map<String, Integer> col = new HashMap<>(); for (Session71TypedGraph.Node n : g.nodes) if (g.cyc(n.id, col)) { g.violations.add("cycle:" + n.id); break; }
    }
    static int count76(Session71TypedGraph g) { int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.session == 76) c++; return c; }

    /**
     * T4017, T4043, T4070, T4090, T4113, T4131, T4138 ({@code CCDRFinitePath.typed-graph-76}). Input [query, mode] (mode 0 author: AD-1..AD-10; 1 all extensions; 2 none). Rows:
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #STRUCT76, #STRUCT76_GATE, #Session 76 nodes, #Session 75 nodes whose status changed]; [#status 0..7]
     * query 1: per active path: [path, status S1 .. S11 of Pk.STRUCT76, status of Pk.STRUCT76.GATE]
     * query 2: [#EXT with adoption != NONE, flag(X23a.P7 = AUTHOR_DEFINITION), flag(X26.P7 present, NONE), flag(X17 NONE), #double-count violations, #michel-feeds-struct, #shared-without-map, #cross-path-without-map, #old-node rewired]
     * </pre>
     */
    public static RationalMatrix typedGraph76(Rational[] in) { return Session60P1Derivation.memo("typedGraph76", in, () -> typedGraph76Impl(in)); }
    static RationalMatrix typedGraph76Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 2, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (q == 0) { Session71TypedGraph b = Session75TypedGraph.spec(); Session71TypedGraph.Eval be = b.eval(b.enabled(mode)); int changed = 0; for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) changed++;
            out.add(Session71TypedGraph.row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("STRUCT76"), g.count("STRUCT76_GATE"), count76(g), changed));
            long[] c = new long[8]; for (Session71TypedGraph.Node n : g.nodes) c[ev.status(n.id)]++; out.add(Session71TypedGraph.row(c)); }
        else if (q == 1) { for (String k : ACTIVE) { long[] r = new long[13]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 11; s++) r[s] = ev.status(k + ".STRUCT76.S" + s); r[12] = ev.status(k + ".STRUCT76.GATE"); out.add(Session71TypedGraph.row(r)); } }
        else { int dc = 0, mi = 0, sh = 0, cr = 0, rw = 0; for (String v : g.violations) { if (v.startsWith("double-count")) dc++; if (v.startsWith("michel")) mi++; if (v.startsWith("shared-without-map")) sh++; if (v.startsWith("cross-path")) cr++; if (v.startsWith("old-node")) rw++; }
            out.add(Session71TypedGraph.row(g.author().size(), g.byId.get("X.X23a.P7").adoption.equals("AUTHOR_DEFINITION") ? 1 : 0, g.byId.containsKey("X.X26.P7") && g.byId.get("X.X26.P7").adoption.equals("NONE") ? 1 : 0, g.byId.get("X.X17").adoption.equals("NONE") ? 1 : 0, dc, mi, sh, cr, rw)); }
        return Session60P1Derivation.rows(out);
    }

    /** Statuses of the Session 75 nodes that change between the Session 75 and Session 76 graphs in a mode (id -> "old->new"). */
    public static Map<String, String> changed(int mode) { Session71TypedGraph g = spec(), b = Session75TypedGraph.spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)), be = b.eval(b.enabled(mode)); Map<String, String> o = new TreeMap<>();
        for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) o.put(n.id, Session71TypedGraph.STATUS[be.status(n.id)] + "->" + Session71TypedGraph.STATUS[ev.status(n.id)]); return o; }

    /** Writes the Session 76 typed graph JSON (nodes with statuses in the three modes + the Session 76 STRUCT table). Usage: main(outFile). */
    public static void main(String[] args) throws Exception {
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1)), z = g.eval(g.enabled(2));
        StringBuilder b = new StringBuilder("{\n \"session\": 76,\n \"version\": \"v11\",\n \"tasks\": \"T3981-T4150\",\n \"generator\": \"mathematics.topology.Session76TypedGraph (Java source of truth)\",\n");
        b.append(" \"n_nodes\": ").append(g.nodes.size()).append(",\n \"n_edges\": ").append(g.edges()).append(",\n \"violations\": ").append(Session71TypedGraph.jl(g.violations)).append(",\n \"extensions\": ").append(Session71TypedGraph.jl(g.ext)).append(",\n");
        b.append(" \"author_enabled\": ").append(Session71TypedGraph.jl(new ArrayList<>(new TreeSet<>(g.author())))).append(",\n");
        b.append(" \"changed_vs_session75_author\": {"); int i0 = 0; for (Map.Entry<String, String> e : changed(0).entrySet()) b.append(i0++ > 0 ? ", " : "").append(Session71TypedGraph.js(e.getKey())).append(": ").append(Session71TypedGraph.js(e.getValue())); b.append("},\n");
        b.append(" \"struct_table\": ").append(Session76StructGate.json(g)).append(",\n \"nodes\": [\n");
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
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "TASK3981_PLUS_TYPED_GRAPH.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("wrote " + p + " nodes=" + g.nodes.size() + " edges=" + g.edges() + " violations=" + g.violations.size());
    }
}
