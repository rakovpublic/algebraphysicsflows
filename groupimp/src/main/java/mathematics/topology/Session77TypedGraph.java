package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 77 (T4151-T4320, structural mode AD-13) typed graph v12: the Session 76 graph (rebuilt fresh, author state AD-1..AD-10 unchanged) plus the Session 77
 * nodes and the STRUCT77 tier {@code Pk.STRUCT77.S1..S11} / {@code Pk.STRUCT77.GATE}. Author inputs AD-11..AD-13 (docs/audit/AUTHOR_DECISIONS_S77.json):
 * <ul>
 * <li>AD-11: S11-ALG is the operative structural S11 (node P7.L4.AD11_S11_STRUCTURAL); S11-DYN is deferred (X.S11_DYN, never in the gate); the Session 76 AD-3 row
 *     (P7.L4.triplet_fate76) is preserved unchanged as historical;</li>
 * <li>AD-12: A1 is not a definition: X.A1.P7 is a register entry with adoption NONE and its equivalence with X22 + X23b is a theorem edge (T4166);</li>
 * <li>AD-13: structural mode: no action/sign/vacuum node is added; X26.P7 frozen.</li>
 * </ul>
 * No pre-existing node changes its own data (validate77 checks that no Session &lt; 77 node depends on a Session 77 node).
 */
public final class Session77TypedGraph {
    private Session77TypedGraph() {}
    public static final String[] ACTIVE = Session71TypedGraph.ACTIVE;
    private static Session71TypedGraph SPEC;
    public static synchronized Session71TypedGraph spec() { if (SPEC == null) SPEC = build(); return SPEC; }

    static Session71TypedGraph build() {
        Session71TypedGraph g = Session76TypedGraph.build(); int before = g.nodes.size();
        g.currentSession = 77; session77(g); g.flush(); validate77(g, before); return g;
    }

    static void session77(Session71TypedGraph g) {
        // ---- register v12 (AD-11, AD-12, AD-13): new scenario entries, all adoption NONE
        g.N("X.A1.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T4166, T4178").scope("A1: cone-valued Whitney field (X23a-extended selector takes values in the cone of minimal tripotents); A1 <=> X23b (edge cone-valued) <=> X22 + B-admissibility is a theorem (T4166), not an adoption (AD-12)");
        g.N("X.A3.P7").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S1,S2").tasks("T4171, T4184").scope("A3: one projective line per vertex star; hard-core analysis (T4171) finds admissible stars with 0, 1, 2, >= 3 lines: A3 has no native source (outcome ii)");
        g.N("X.S11_ALG").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S11").tasks("T4221, T4226").scope("AD-11 structural S11 criterion marker (native bosonic carrier + native g''-equivariant doublet/triplet separation, companions inventoried, no mass ordering); operative definition of the STRUCT77 S11 row (P7.L4.AD11_S11_STRUCTURAL)");
        g.N("X.S11_DYN").kind("EXT").own("INPUT").reg("SCENARIO").adopt("NONE").level("X").struct("S11").tasks("T4226").scope("deferred dynamical S11 (scenario A: protected light doublet, mass ordering); separate dependency, never a Session 77 gate");
        // ---- Block A (spine theorems)
        g.N("SHARED.polarisation77").reg("ALGEBRAIC").struct("S1,S2").tasks("T4166, T4178, T4184").scope("Whitney-polarisation theorem: for an X23a-extended field, A1 (all simplex points pure) <=> every edge pencil pure (X23b edge-cone) <=> X22 + B-admissibility; identity checked on simplices k = 1..5 (0 failures), converse span rank (k+1)(k+2)/2; 969 triples: all-edge-pure 228 = face-pure 228");
        g.N("SHARED.jordan_collinearity77").reg("ALGEBRAIC").struct("S1,S2").tasks("T4167, T4176, T4182").scope("pure spinor = minimal tripotent (44/44); dim cap = 3 <=> P0(x) y = 0 <=> q(x, y) = 0; Jordan-collinear <=> cap 3 and h-orthogonal; orthogonal pairs cap 1");
        g.N("SHARED.stab_char77").reg("ALGEBRAIC").struct("S2").tasks("T4168, T4177").scope("stabilisers: su(5) 24, u(5) 25 (so10), V6 21; point+line su5 cap sigma 12 = g''; F4 = Der(Albert) 52, Stab(E22) 36; octonionic complex unit not native (T4168(b) BLOCKED); Gr(2,5) orbit 12, Betti 1,1,2,2,2,1,1");
        g.N("SHARED.native_sources77").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T4169, T4170, T4174").scope("six native objects (k-invariants, Peirce frame, E00, KD, CDT, real structure c) supply none of e1, J, sigma, l, p; F4 orbit of E22 (dim 16) and str (79): X10 is a representative convention");
        g.N("SHARED.hard_core77").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T4171, T4184").scope("hard-core star census on [3,3], [4,3], [4,4], [5,4]: interior stars admissible 13303161 (0 lines 1, 1 line 7280, 2 lines 434760, >= 3 12861120): admissibility does not force one line (A3 not native); note: the Session 75 implication node x14_content75 used one line per star implicitly");
        g.N("SHARED.isotropy77").reg("ALGEBRAIC").struct("S1,S2").tasks("T4172, T4180, T4181, T4183").scope("34 star weight classes; maximal non-constant stabiliser = one-line star 13 (unique), minimum 5; Michel criticality holds for all five orbit types (not selective)");
        g.N("SHARED.grids77").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S1,S2").tasks("T4173, T4247").scope("Neher grids: 16 five-cliques, 40 four-cliques; collinear and orthogonal pairs both minimal grids: no native grid selection of one line");
        g.N("P7.L4.a1_77").all("SHARED.polarisation77", "SHARED.jordan_collinearity77").any("X.A1.P7").any("X.X22.P7", "X.X23b.P7").struct("S1,S2").tasks("T4166").scope("A1 on P7: adopted directly or via the equivalent pair X22 + X23b (theorem T4166)");
        g.N("P7.L4.x14_content77").all("P7.L4.a1_77", "X.X23a.P7", "X.A3.P7", "P7.L4.vertex_star75", "SHARED.isotropy77").struct("S1,S2").tasks("T4178, T4184").scope("X14 content (point + line stabiliser g'' at every star) from A1 + X23a + A3 (one line made explicit)");
        g.N("P7.L4.selection_chain77").any("P7.L4.selection_chain76").any("P7.L4.x14_content77").struct("S1,S2,S3,S4,S5,S7,S8,S9").tasks("T4185").scope("P7 selection chain (Session 77): Session 76 chain or A1 + X23a + A3");
        // ---- Block C (composite connection, AD-8 unchanged)
        g.N("SHARED.composite77").reg("ALGEBRAIC").struct("S10").tasks("T4196, T4197, T4199, T4201").scope("composite connection algebra: k = h + m (m 33), Hom_h(m, h) = 2 (reductive complement not unique), (k, h) not symmetric, curvature rank 13; no native edge transport (X2 has an h-part)");
        g.N("P7.L1.connection77").all("SHARED.composite77", "X.X17").struct("S10").tasks("T4200, T4206").scope("composite connection needs X17-min (complement choice + edge transport)");
        g.N("P7.L1.s10_77").any("P7.L1.s10_76").any("P7.L1.connection77").struct("S10").tasks("T4206").scope("S10 on P7 (Session 77)");
        // ---- Block D (S11-ALG, AD-11)
        g.N("SHARED.carriers77").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S11").tasks("T4221, T4225").scope("selector composites carry triplets only (N 3-dim, cone/orbit tangents triplet-only); doublets only with an independent W field or multi-line stars: no native bosonic doublet carrier (X25 NONE)");
        g.N("SHARED.s11_alg77").reg("ALGEBRAIC").struct("S11").tasks("T4222, T4224, T4229").scope("native g''-equivariant projector P_D onto the A0 doublet pair, commutant 4: the algebraic separation exists on A0");
        g.N("P7.L4.AD11_S11_STRUCTURAL").all("SHARED.s11_alg77", "X.X25").struct("S11").tasks("T4226").scope("AD-11 operative S11: separation (native) + bosonic carrier (X25); Session 76 AD-3 row triplet_fate76 preserved as historical");
        g.N("P7.L4.s11_dyn77").all("P7.L4.AD11_S11_STRUCTURAL", "X.S11_DYN").struct("S11").tasks("T4226").scope("deferred scenario A (S11-DYN), outside the Session 77 gate");
        // ---- Blocks E, F (families, one-family spine)
        g.N("SHARED.family77").own("NO_GO_SCOPED").reg("ALGEBRAIC").struct("S6").tasks("T4246-T4249, T4255").scope("index (chi OG = 16 = one copy of W), grids, Peirce copies (overlaps 8, sum 24), same line: no route yields three chiral families");
        g.N("P7.L5.families77").any("P7.L5.families76").any("SHARED.family77").struct("S6").tasks("T4249").scope("three chiral families on P7 (Session 77)");
        g.N("SHARED.one_family77").reg("ALGEBRAIC").struct("S3,S4,S5").tasks("T4266-T4273").scope("one-family content: six pairwise non-isomorphic g'' sectors, primitive hypercharge from the faithful lattice (gcd on W + A0, Z6 kernel), anomalies 0, B-L unique, M_{3,2}(C) certificate");
        // ---- STRUCT77 tier
        for (String k : ACTIVE) {
            String[][] deps = structDeps77(k);
            for (int s = 1; s <= 11; s++) g.N(k + ".STRUCT77.S" + s).kind("STRUCT77").reg("ALGEBRAIC").level("STRUCT").struct("S" + s).all(deps[s - 1]).tasks("T4286").scope("STRUCT component S" + s + " on " + k + " (Session 77; S11 = AD-11 S11-ALG)");
            List<String> all = new ArrayList<>(); for (int s = 1; s <= 11; s++) all.add(k + ".STRUCT77.S" + s);
            g.N(k + ".STRUCT77.GATE").kind("STRUCT77_GATE").reg("ALGEBRAIC").level("STRUCT").all(all.toArray(new String[0])).tasks("T4286").scope("STRUCTURAL_SM gate on " + k + " (Session 77, unchanged definition, S11 per AD-11)");
        }
    }
    static String[][] structDeps77(String k) {
        String[][] o = Session76TypedGraph.structDeps76(k);
        if (!k.equals("P7")) return o;
        for (int s = 0; s < 11; s++) o[s] = Session74TypedGraph.replace(o[s], "P7.L4.selection_chain76", "P7.L4.selection_chain77");
        for (int s = 2; s <= 4; s++) { o[s] = add(o[s], "SHARED.one_family77"); if (!Arrays.asList(o[s]).contains("MAP.SHARED->P7")) o[s] = add(o[s], "MAP.SHARED->P7"); }
        o[5] = Session74TypedGraph.replace(o[5], "P7.L5.families76", "P7.L5.families77");
        o[9] = Session74TypedGraph.replace(o[9], "P7.L1.s10_76", "P7.L1.s10_77");
        o[10] = Session74TypedGraph.replace(o[10], "P7.L4.triplet_fate76", "P7.L4.AD11_S11_STRUCTURAL");
        return o;
    }
    static String[] add(String[] a, String x) { String[] o = Arrays.copyOf(a, a.length + 1); o[a.length] = x; return o; }

    /** Validation of the Session 77 additions (Session 76 rules applied to Session 77 nodes and the STRUCT77 tier). */
    static void validate77(Session71TypedGraph g, int before) {
        for (Session71TypedGraph.Node n : g.nodes) {
            for (String d : g.deps(n)) { Session71TypedGraph.Node m = g.byId.get(d); if (m == null) { g.violations.add("missing:" + n.id + "->" + d); continue; }
                if (n.session == 77) { boolean cross = !n.path.equals(m.path) && !Session71TypedGraph.neutral(n.path) && !Session71TypedGraph.neutral(m.path); if (cross && !n.kind.equals("MAP")) g.violations.add("cross-path-without-map:" + n.id + "->" + d);
                    if (m.kind.equals("COINCIDENCE")) g.violations.add("coincidence-has-dependant:" + n.id); if (m.michel && n.kind.startsWith("STRUCT")) g.violations.add("michel-feeds-struct:" + n.id); }
                if (n.session < 77 && m.session == 77) g.violations.add("old-node-depends-on-s77:" + n.id); }
            if (n.kind.equals("STRUCT77")) { boolean usesShared = false, hasMap = false; for (String d : n.all) { if (d.startsWith("SHARED.")) usesShared = true; if (d.equals("MAP.SHARED->" + n.path)) hasMap = true; }
                if (usesShared && !hasMap) g.violations.add("shared-without-map:" + n.id);
                if (n.all.contains("P7.L4.selection_chain77") && (n.all.contains("P7.L4.line_selection74") || n.all.contains("P7.L4.line_selection75"))) g.violations.add("double-count:" + n.id); }
        }
        for (Session71TypedGraph.Node n : g.nodes) if (n.kind.equals("STRUCT77")) for (String x : Session74TypedGraph.closure(g, n.id)) if (Arrays.asList(Session74TypedGraph.STATS_EXCLUDED).contains(x)) g.violations.add("statistics-inconsistent-feeds-struct77:" + n.id + "<-" + x);
        Map<String, Integer> col = new HashMap<>(); for (Session71TypedGraph.Node n : g.nodes) if (g.cyc(n.id, col)) { g.violations.add("cycle:" + n.id); break; }
    }
    static int none(Session71TypedGraph g, String id) { return g.byId.containsKey(id) && g.byId.get(id).adoption.equals("NONE") ? 1 : 0; }
    static int count77(Session71TypedGraph g) { int c = 0; for (Session71TypedGraph.Node n : g.nodes) if (n.session == 77) c++; return c; }

    /**
     * T4185, T4206, T4226, T4249, T4286, T4290 ({@code CCDRFinitePath.typed-graph-77}). Input [query, mode] (mode 0 author: AD-1..AD-13; 1 all extensions; 2 none). Rows:
     * <pre>
     * query 0: [#nodes, #edges, #EXT, #violations, #STRUCT77, #STRUCT77_GATE, #Session 77 nodes, #Session 76 nodes whose status changed]; [#status 0..7]
     * query 1: per active path: [path, status S1 .. S11 of Pk.STRUCT77, status of Pk.STRUCT77.GATE]
     * query 2: [#EXT with adoption != NONE, flag(X23a.P7 = AUTHOR_DEFINITION), flag(A1.P7 NONE), flag(A3.P7 NONE), flag(S11_ALG NONE), flag(S11_DYN NONE), flag(X17 NONE), flag(X25 NONE), #double-count, #michel-feeds-struct, #shared-without-map, #cross-path-without-map, #old-node rewired, flag(historical AD-3 S11 row preserved)]
     * </pre>
     */
    public static RationalMatrix typedGraph77(Rational[] in) { return Session60P1Derivation.memo("typedGraph77", in, () -> typedGraph77Impl(in)); }
    static RationalMatrix typedGraph77Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [query, mode]"); int q = Session63Derivation.intIn(in[0], 0, 2, "query"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (q == 0) { Session71TypedGraph b = Session76TypedGraph.spec(); Session71TypedGraph.Eval be = b.eval(b.enabled(mode)); int changed = 0; for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) changed++;
            out.add(Session71TypedGraph.row(g.nodes.size(), g.edges(), g.ext.size(), g.violations.size(), g.count("STRUCT77"), g.count("STRUCT77_GATE"), count77(g), changed));
            long[] c = new long[8]; for (Session71TypedGraph.Node n : g.nodes) c[ev.status(n.id)]++; out.add(Session71TypedGraph.row(c)); }
        else if (q == 1) { for (String k : ACTIVE) { long[] r = new long[13]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 11; s++) r[s] = ev.status(k + ".STRUCT77.S" + s); r[12] = ev.status(k + ".STRUCT77.GATE"); out.add(Session71TypedGraph.row(r)); } }
        else { int dc = 0, mi = 0, sh = 0, cr = 0, rw = 0; for (String v : g.violations) { if (v.startsWith("double-count")) dc++; if (v.startsWith("michel")) mi++; if (v.startsWith("shared-without-map")) sh++; if (v.startsWith("cross-path")) cr++; if (v.startsWith("old-node")) rw++; }
            out.add(Session71TypedGraph.row(g.author().size(), g.byId.get("X.X23a.P7").adoption.equals("AUTHOR_DEFINITION") ? 1 : 0, none(g, "X.A1.P7"), none(g, "X.A3.P7"), none(g, "X.S11_ALG"), none(g, "X.S11_DYN"), none(g, "X.X17"), none(g, "X.X25"), dc, mi, sh, cr, rw, g.byId.containsKey("P7.L4.triplet_fate76") ? 1 : 0)); }
        return Session60P1Derivation.rows(out);
    }

    /** Statuses of the Session 76 nodes that change between the Session 76 and Session 77 graphs in a mode (id -> "old->new"). */
    public static Map<String, String> changed(int mode) { Session71TypedGraph g = spec(), b = Session76TypedGraph.spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)), be = b.eval(b.enabled(mode)); Map<String, String> o = new TreeMap<>();
        for (Session71TypedGraph.Node n : b.nodes) if (be.status(n.id) != ev.status(n.id)) o.put(n.id, Session71TypedGraph.STATUS[be.status(n.id)] + "->" + Session71TypedGraph.STATUS[ev.status(n.id)]); return o; }

    /** Writes the Session 77 typed graph JSON (nodes with statuses in the three modes + the Session 77 STRUCT table). Usage: main(outFile). */
    public static void main(String[] args) throws Exception {
        Session71TypedGraph g = spec(); Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1)), z = g.eval(g.enabled(2));
        StringBuilder b = new StringBuilder("{\n \"session\": 77,\n \"version\": \"v12\",\n \"tasks\": \"T4151-T4320\",\n \"generator\": \"mathematics.topology.Session77TypedGraph (Java source of truth)\",\n");
        b.append(" \"n_nodes\": ").append(g.nodes.size()).append(",\n \"n_edges\": ").append(g.edges()).append(",\n \"violations\": ").append(Session71TypedGraph.jl(g.violations)).append(",\n \"extensions\": ").append(Session71TypedGraph.jl(g.ext)).append(",\n");
        b.append(" \"author_enabled\": ").append(Session71TypedGraph.jl(new ArrayList<>(new TreeSet<>(g.author())))).append(",\n");
        b.append(" \"changed_vs_session76_author\": {"); int i0 = 0; for (Map.Entry<String, String> e : changed(0).entrySet()) b.append(i0++ > 0 ? ", " : "").append(Session71TypedGraph.js(e.getKey())).append(": ").append(Session71TypedGraph.js(e.getValue())); b.append("},\n");
        b.append(" \"struct_table\": ").append(Session77StructGate.json(g)).append(",\n \"nodes\": [\n");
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
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "TASK4151_PLUS_TYPED_GRAPH.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("wrote " + p + " nodes=" + g.nodes.size() + " edges=" + g.edges() + " violations=" + g.violations.size());
    }
}
