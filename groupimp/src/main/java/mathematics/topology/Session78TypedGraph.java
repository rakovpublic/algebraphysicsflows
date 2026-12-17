package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 78 (T4321-T4490, structural mode AD-13, close-out of S74-S78) typed graph v13: the Session 77 graph (rebuilt fresh, author state AD-1..AD-13 unchanged) plus the
 * Session 78 nodes and the STRUCT78 tier {@code Pk.STRUCT78.S1..S11} / {@code Pk.STRUCT78.GATE}. Author inputs AD-14..AD-17 (docs/audit/AUTHOR_DECISIONS_S78.json):
 * <ul>
 * <li>AD-14: X22-CFG and X22-BG are both evaluated and neither adopted (X.X22_CFG.P7, X.X22_BG.P7 adoption NONE);</li>
 * <li>AD-15: X-MAXISO is not adopted (X.X_MAXISO.P7 NONE);</li>
 * <li>AD-16: D1-1F is a classification only (SHARED.d1_1f78 is outside every STRUCT cone);</li>
 * <li>AD-17: CORRESPONDENCE edges (kind CORRESPONDENCE, label-only, no dependants) plus X27.FOLD (X.X27_FOLD.P7 NONE).</li>
 * </ul>
 * No pre-existing node changes its own data (validate78 checks that no Session &lt; 78 node depends on a Session 78 node and that no CORRESPONDENCE node feeds STRUCT).
 */
public final class Session78TypedGraph {
    private Session78TypedGraph() {}
    public static final String[] ACTIVE = Session71TypedGraph.ACTIVE;
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }

    static Session71TypedGraph build() {
        Session71TypedGraph g = Session77TypedGraph.build(); int before = g.nodes.size();
        g.currentSession = 78; session78(g); g.flush(); validate78(g, before); return g;
    }

    static void session78(Session71TypedGraph g) {
        // ---- register v13 (AD-14, AD-15, AD-17): all adoption NONE
        g.N("X.X22_CFG.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S11").tasks("T4394, T4400").scope("X22-CFG: the selector configuration fluctuation (tangent T_e C) as bosonic carrier; T_e C = k_C e1 has no colour-singlet doublet (T4393): NO_GO_SCOPED as a doublet carrier (AD-14: evaluated, not adopted)");
        g.N("X.X22_BG.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S11").tasks("T4394, T4400").scope("X22-BG: bosonic normal-fluctuation field valued in N_e = W / T_e C (L-like doublet + d^c-like triplet; H_d-like under q); conditions configuration, map, transformation, support native, statistics needs X20 (AD-14: evaluated, not adopted)");
        g.N("X.X_MAXISO.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T4341, T4342, T4345").scope("X-MAXISO: maximal non-constant isotropy selects the configuration; X-P maximum 14 attained by 3 single-neighbour sets, X-L maximum 13 by the 13 one-line sets: not unique, not native (AD-15: NOT adopted)");
        g.N("X.X27_FOLD.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2,S8").tasks("T4343, T4420, T4458").scope("X27.FOLD: a fold / orientation datum (F-S9, F-S2, F-S6) supplying point or line; F-S2 supplies a point only given the line, F-S6 the line only; none implies A3, none native (AD-17: candidate / correspondence, adoption NONE)");
        // ---- Block A/B (reduction, line constancy, stabiliser conventions, octonion unit, maxiso / fold)
        g.N("SHARED.line_constancy78").reg("ALGEBRAIC").struct("S1,S2").tasks("T4336, T4337, T4349, T4350").scope("line constancy: on an A1 configuration the projective line is constant along every distinct-label edge (two distinct q-collinear pure points span one line); strips [3,3], [4,3], [4,4]: 0 violations; multi-line configurations only through equal-label edges (1352 on [4,3], 17984 on [4,4]); A3 <=> no equal-label line change");
        g.N("SHARED.stab_conventions78").reg("ALGEBRAIC").struct("S2,S3,S4,S5").tasks("T4331, T4332, T4338, T4340").scope("stabiliser conventions (so10 / k): e1 24/25, [e1] 25/26, l 15/16, (e1,l) 12/13, ([e1],l) 13/14, ([e1],[e2]) 13/14; g'' = Stab_so10(e1, l) = Stab_k([e1],[e2]) cap ker Tr_W cap ker Tr(P1/2(e1) .); Y = -T3R + (B-L)/2 (S70 normalisation)");
        g.N("SHARED.octonion_unit78").reg("ALGEBRAIC").struct("S2").tasks("T4339, T4346, T4352").scope("octonionic unit: l = annihilated(c N) with N the +i eigenspace of J6 on V6; Stab(l) = Stab(V6) cap C(J6); J_L(e1) = J4 + J6; frame n in V4 gives Stab(n, l) 12 != g'' (DVT-2); so(9)/Clifford branching lemma m = 2..5");
        g.N("SHARED.maxiso78").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T4341, T4342").scope("maximal isotropy: Stab([e1]) orbit of pure lines through [e1] single (12 = 12); X-P max 14 not unique (3 sets), X-L max 13 not unique (13 sets); Michel 1, natively selected 0");
        g.N("SHARED.fold78").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T4343, T4344").scope("fold candidates F-S9 (36, no fixed point), F-S2 (14, 2 fixed points on P(l)), F-S6 (12, line only); none implies A3; V4 reflection swaps su2L <-> su2R (det -1)");
        g.N("P7.L4.maxiso_chain78").all("SHARED.maxiso78", "X.X_MAXISO.P7", "P7.L4.a1_77", "X.X23a.P7").struct("S1,S2").tasks("T4345").scope("selection by X-MAXISO (author: NOT adopted)");
        g.N("P7.L4.fold_chain78").all("SHARED.fold78", "X.X27_FOLD.P7", "P7.L4.a1_77", "X.X23a.P7", "X.A3.P7").struct("S1,S2").tasks("T4343, T4345").scope("selection with an X27.FOLD datum (still needs A3)");
        g.N("P7.L4.x14_content78").all("P7.L4.a1_77", "X.X23a.P7", "SHARED.line_constancy78", "X.A3.P7", "P7.L4.vertex_star75", "SHARED.isotropy77").struct("S1,S2").tasks("T4336, T4350").scope("X14 content from A1 + X23a + line constancy + A3 (A3 now only excludes equal-label line changes)");
        g.N("P7.L4.selection_chain78").any("P7.L4.selection_chain77").any("P7.L4.x14_content78").any("P7.L4.maxiso_chain78").any("P7.L4.fold_chain78").struct("S1,S2,S3,S4,S5,S7,S8,S9").tasks("T4350").scope("P7 selection chain (Session 78)");
        // ---- Block C (Whitney transport, S10)
        g.N("SHARED.whitney78").reg("ALGEBRAIC").struct("S10").tasks("T4366, T4367, T4368, T4375").scope("Whitney transport along pure pencils: horizontal for every reductive complement; endpoints fixed, path depends on the phase (5 distinct paths for 6 phases); global covariance yes, local no; no native complement (Hom_h(m, h) = 2)");
        g.N("SHARED.holonomy78").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S10").tasks("T4369, T4370, T4371").scope("holonomy: hol(K/H) = h only with all of m; fixed-line holonomy 1-dim central, depends on the form (Y + C'/18 vs Y + 3C'/46); over P(l) Abelian span T3R: non-Abelian g'' holonomy from fixed-line paths NO_GO_SCOPED");
        g.N("P7.L1.whitney78").all("SHARED.whitney78", "X.X17").struct("S10").tasks("T4372").scope("S10 through Whitney transport needs the X17-min complement choice");
        g.N("P7.L1.s10_78").any("P7.L1.s10_77").any("P7.L1.whitney78").struct("S10").tasks("T4372").scope("S10 on P7 (Session 78)");
        // ---- Block D (selector normal, S11-ALG under AD-14)
        g.N("SHARED.normal78").reg("ALGEBRAIC").struct("S11").tasks("T4391-T4399").scope("tangent T_e C = k_C e1 (11) = nu^c + e^c + u^c + Q (no doublet); normal N_e = W / T (5) = L-like doublet + d^c-like triplet; q(e1, .) maps N_e onto the H_d-like doublet + triplet of A0* (B-L shift +1); dual pull-back of P_D unique");
        g.N("SHARED.cfg_nogo78").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S11").tasks("T4393, T4394").scope("X22-CFG: tangent fluctuations contain no colour-singlet doublet");
        g.N("P7.L4.s11_bg78").all("SHARED.normal78", "X.X22_BG.P7", "X.X20.P7").struct("S11").tasks("T4400").scope("S11-ALG through the normal carrier: CONDITIONAL_ON[X22-BG, X20]");
        g.N("P7.L4.s11_78").any("P7.L4.AD11_S11_STRUCTURAL").any("P7.L4.s11_bg78").struct("S11").tasks("T4400").scope("S11-ALG on P7 (Session 78); Session 76 / 77 rows preserved");
        // ---- Blocks E, F (fermionic MAP, families) and close-out classification
        g.N("SHARED.kd_map78").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S3,S6").tasks("T4416-T4419").scope("KD <-> W: (a) Witt/Fock map needs a splitting C^5 = C^4 + C and Lorentz inside su(5) (graviGUT mixing, CONDITIONAL); (b) so4_sigma: W iso Lambda(C^4) only for the spin-left action, Lorentz = weak ideal (falsifier); (c) no native map: centraliser of g'' in k Abelian (3)");
        g.N("SHARED.family78").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6").tasks("T4436-T4441").scope("spin-taste (taste 4, index 0, vector-like), crystallographic (no native point-group object: BLOCKED), three lines (vector of SO(3), no commuting family symmetry; one line per component), line-bundle cohomology: no route gives three chiral families");
        g.N("P7.L5.families78").any("P7.L5.families77").any("SHARED.family78").struct("S6").tasks("T4439").scope("three chiral families on P7 (Session 78)");
        g.N("SHARED.d1_1f78").reg("ALGEBRAIC").tasks("T4461, T4466").scope("D1-1F classification only (AD-16): one-family structural content conditional on the S74-S78 premise set; not a gate input");
        // ---- CORRESPONDENCE (AD-17): label-only, no dependants, never in STRUCT
        String[][] corr = {{"COIN.CORR78.cdt_fold", "CDT time orientation <-> X27.FOLD orientation datum (T4420)"}, {"COIN.CORR78.kd_taste", "Kahler-Dirac taste su(4) <-> Pati-Salam so(6) = centraliser of so4_sigma (T4417)"},
            {"COIN.CORR78.fock", "Witt/Fock grading Lambda^0 + Lambda^2 + Lambda^4 (1, 10, 5) <-> nu^c / 10 / 5-bar of su(5) (T4416)"}, {"COIN.CORR78.octonion", "octonionic unit J6 on V6 <-> colour complex structure (T4339)"},
            {"COIN.CORR78.higgs", "normal doublet (L-like) <-> A0* doublet (H_d-like) under q(e1, .) (T4393)"}, {"COIN.CORR78.crystal", "hexagonal / square stars (A1 + E, A1 + B) <-> three directions (T4437 control, no native object)"}};
        for (String[] c : corr) g.N(c[0]).kind("CORRESPONDENCE").reg("ALGEBRAIC").level("C").tasks("T4458").scope(c[1] + "; label only (AD-17)");
        // ---- STRUCT78 tier
        for (String k : ACTIVE) {
            String[][] deps = structDeps78(k);
            for (int s = 1; s <= 11; s++) g.N(k + ".STRUCT78.S" + s).kind("STRUCT78").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).all(deps[s - 1]).tasks("T4471").scope("STRUCT component S" + s + " on " + k + " (Session 78; S11 = AD-11 S11-ALG with the AD-14 X22-BG alternative)");
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT78.S" + s);
            g.N(k + ".STRUCT78.GATE").kind("STRUCT78_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T4471").scope("STRUCTURAL_SM gate on " + k + " (Session 78, unchanged definition)");
        }
    }
    static String[][] structDeps78(String k) {
        String[][] o = Session77TypedGraph.structDeps77(k);
        if (!k.equals("P7")) return o;
        for (int s = 0; s < 11; s++) o[s] = Session74TypedGraph.replace(o[s], "P7.L4.selection_chain77", "P7.L4.selection_chain78");
        o[5] = Session74TypedGraph.replace(o[5], "P7.L5.families77", "P7.L5.families78");
        o[9] = Session74TypedGraph.replace(o[9], "P7.L1.s10_77", "P7.L1.s10_78");
        o[10] = Session74TypedGraph.replace(o[10], "P7.L4.AD11_S11_STRUCTURAL", "P7.L4.s11_78");
        return o;
    }
    static String[] add(String[] a, String x) { String[] o = Arrays.copyOf(a, a.length + 1); o[a.length] = x; return o; }

    /** Validation of the Session 78 additions (Session 77 rules applied to Session 78 nodes and the STRUCT78 tier, plus correspondence isolation). */
    static void validate78(Session71TypedGraph g, int before) {
        for (Session71TypedGraph.Node n : g.nodes) {
            for (String d : g.deps(n)) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null) { g.violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 78) { boolean cross = !n.path.equals(m.path) && !Session71TypedGraph.neutral(n.path) && !Session71TypedGraph.neutral(m.path); if (cross && !n.kind.equals("MAP")) g.violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) g.violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) g.violations.add("michel-feeds-struct:" + n.id); }
                if (n.session < 78 && m.session == 78) g.violations.add("old-node-depends-on-s78:" + n.id); }
            if (n.kind.equals("STRUCT78")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) g.violations.add("shared-without-map:" + n.id);
                if (n.all.contains("P7.L4.selection_chain78") && (n.all.contains("P7.L4.line_selection74") || n.all.contains("P7.L4.line_selection75"))) g.violations.add("double-count:" + n.id); }
        }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT78")) for (String x : Session74TypedGraph.closure(g, n.id)) if (Arrays.asList(Session74TypedGraph.STATS_EXCLUDED).contains(x)) g.violations.add("statistics-inconsistent-feeds-struct78:" + n.id + "<-" + x);
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.startsWith("STRUCT")) for (String x : Session74TypedGraph.closure(g, n.id)) if (g.byId.get(x).kind.equals("CORRESPONDENCE")) g.violations.add("correspondence-feeds-struct:" + n.id + "<-" + x);
        for (Session71TypedGraph.Node n : g.nodes) for (String d : g.deps(n)) if (g.byId.containsKey(d) && g.byId.get(d).kind.equals("CORRESPONDENCE")) g.violations.add("correspondence-has-dependant:" + n.id);
        Map<String, Integer> col = new HashMap<>(); for (Session71TypedGraph.Node n : g.nodes) if (g.cyc(n.id, col)) { g.violations.add("cycle:" + n.id); break; }
    }
    static int none(Session71TypedGraph g, String id) { return g.byId.containsKey(id) && g.byId.get(id).adoption.equals("NONE") ? 1 : 0; }
    static int count78(Session71TypedGraph g) { int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.session == 78) c++; return c; }

    /**
     * T4336, T4369, T4400, T4419, T4439, T4471, T4472 ({@code CCDRFinitePath.typed-graph-78}). Input [query, mode] (mode 0 author: AD-1..AD-17; 1 all extensions; 2 none). Rows:
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #STRUCT78, #STRUCT78_GATE, #Session 78 nodes, #Session 77 nodes whose status changed]; [#status 0..7]
     * query 1: per active path: [path, status S1 .. S11 of Pk.STRUCT78, status of Pk.STRUCT78.GATE]
     * query 2: [#EXT with adoption != NONE, flag(X23a.P7 = AUTHOR_DEFINITION), flag(X22_CFG NONE), flag(X22_BG NONE), flag(X_MAXISO NONE), flag(X27_FOLD NONE), flag(X17 NONE), flag(X20.P7 NONE), #CORRESPONDENCE nodes,
     *           #correspondence-feeds-struct, #double-count, #michel-feeds-struct, #shared-without-map, #cross-path-without-map, #old-node rewired, flag(historical AD-3 and AD-11 S11 rows preserved)]
     * </pre>
     */
    public static RationalMatrix typedGraph78(Rational[] in) { return Session60P1Derivation.memo("typedGraph78", in, () -> typedGraph78Impl(in)); }
    static RationalMatrix typedGraph78Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 2, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (q == 0) { Session71TypedGraph b = Session77TypedGraph.spec(); Session71TypedGraph.Eval be = b.eval(b.enabled(mode)); int changed = 0; for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) changed++;
            out.add(Session71TypedGraph.row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("STRUCT78"), g.count("STRUCT78_GATE"), count78(g), changed));
            long[] c = new long[8]; for (Session71TypedGraph.Node n : g.nodes) c[ev.status(n.id)]++; out.add(Session71TypedGraph.row(c)); }
        else if (q == 1) { for (String k : ACTIVE) { long[] r = new long[13]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 11; s++) r[s] = ev.status(k + ".STRUCT78.S" + s); r[12] = ev.status(k + ".STRUCT78.GATE"); out.add(Session71TypedGraph.row(r)); } }
        else { int dc = 0, mi = 0, sh = 0, cr = 0, rw = 0, cf = 0; for (String v : g.violations) { if (v.startsWith("double-count")) dc++; if (v.startsWith("michel")) mi++; if (v.startsWith("shared-without-map")) sh++; if (v.startsWith("cross-path")) cr++; if (v.startsWith("old-node")) rw++; if (v.startsWith("correspondence-feeds")) cf++; }
            out.add(Session71TypedGraph.row(g.author().size(), g.byId.get("X.X23a.P7").adoption.equals("AUTHOR_DEFINITION") ? 1 : 0, none(g, "X.X22_CFG.P7"), none(g, "X.X22_BG.P7"), none(g, "X.X_MAXISO.P7"), none(g, "X.X27_FOLD.P7"), none(g, "X.X17"), none(g, "X.X20.P7"), g.count("CORRESPONDENCE"),
                cf, dc, mi, sh, cr, rw, g.byId.containsKey("P7.L4.triplet_fate76") && g.byId.containsKey("P7.L4.AD11_S11_STRUCTURAL") ? 1 : 0)); }
        return Session60P1Derivation.rows(out);
    }

    /** Statuses of the Session 77 nodes that change between the Session 77 and Session 78 graphs in a mode (id -> "old->new"). */
    public static Map<String, String> changed(int mode) { Session71TypedGraph g = spec(), b = Session77TypedGraph.spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)), be = b.eval(b.enabled(mode)); Map<String, String> o = new TreeMap<>();
        for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) o.put(n.id, Session71TypedGraph.STATUS[be.status(n.id)] + "->" + Session71TypedGraph.STATUS[ev.status(n.id)]); return o; }

    /** Writes the Session 78 typed graph JSON (nodes with statuses in the three modes + the Session 78 STRUCT table). Usage: main(outFile). */
    public static void main(String[] args) throws Exception {
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1)), z = g.eval(g.enabled(2));
        StringBuilder b = new StringBuilder("{\n \"session\": 78,\n \"version\": \"v13\",\n \"tasks\": \"T4321-T4490\",\n \"generator\": \"mathematics.topology.Session78TypedGraph (Java source of truth)\",\n");
        b.append(" \"n_nodes\": ").append(g.nodes.size()).append(",\n \"n_edges\": ").append(g.edges()).append(",\n \"violations\": ").append(Session71TypedGraph.jl(g.violations)).append(",\n \"extensions\": ").append(Session71TypedGraph.jl(g.ext)).append(",\n");
        b.append(" \"author_enabled\": ").append(Session71TypedGraph.jl(new ArrayList<>(new TreeSet<>(g.author())))).append(",\n");
        b.append(" \"changed_vs_session77_author\": {"); int i0 = 0; for (Map.Entry<String, String> e : changed(0).entrySet()) b.append(i0++ > 0 ? ", " : "").append(Session71TypedGraph.js(e.getKey())).append(": ").append(Session71TypedGraph.js(e.getValue())); b.append("},\n");
        b.append(" \"struct_table\": ").append(Session78StructGate.json(g)).append(",\n \"nodes\": [\n");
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
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "TASK4321_PLUS_TYPED_GRAPH.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("wrote " + p + " nodes=" + g.nodes.size() + " edges=" + g.edges() + " violations=" + g.violations.size());
    }
}
