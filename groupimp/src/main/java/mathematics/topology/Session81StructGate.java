package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 81 STRUCTURAL_SM gate v16 (T4966-T4985): the STRUCT81 table in seven columns, antichains with Session 81 classes, S6 split, D-STRAT / D-AX / D-AX-1F rows
 * and the JSON export. Columns: 0 author, 1 all extensions, 2 non-target-shaped (Session 81 classes), 3 no extension, 4 NTS closure plus A3, 5 D-STRAT
 * column (status of P7.DSTRAT81, constant over components), 6 NTS closure plus X-CLIFFOLD and descent (AD-29 candidate column; adoption NONE).
 */
public final class Session81StructGate {
    private Session81StructGate() {}
    static final String[] COLS = {"author", "all_extensions", "non_target_shaped", "no_extension", "nts_plus_A3", "dstrat", "nts_plus_cliffold"};

    public static Set<String> ntsPlusA3() { Session71TypedGraph g = Session81TypedGraph.spec(); Set<String> E = new HashSet<>(); for (String x : g.ext) if (!"TARGET_SHAPED".equals(Session81Premises.classOf(x))) E.add(x); E.add("X.A3.P7"); return E; }
    public static int status(String id, int col) { Session71TypedGraph g = Session81TypedGraph.spec();
        switch (col) { case 0: return g.eval(g.enabled(0)).status(id); case 1: return g.eval(g.enabled(1)).status(id); case 2: return Session81TypedGraph.ntsStatus(id); case 3: return g.eval(g.enabled(2)).status(id);
            case 4: return g.eval(ntsPlusA3()).status(id); case 5: return g.eval(g.enabled(1)).status("P7.DSTRAT81"); default: return g.eval(ntsPlusCliffold()).status(id); } }
    public static Set<String> ntsPlusCliffold() { Session71TypedGraph g = Session81TypedGraph.spec(); Set<String> E = new HashSet<>(); for (String x : g.ext) if (!"TARGET_SHAPED".equals(Session81Premises.classOf(x))) E.add(x); E.add("X.CLIFFOLD.P7"); E.add("X.DESCENT.P7"); return E; }
    static String sid(String k, int s) { return k + ".STRUCT81." + (s == 12 ? "GATE" : s == 13 ? "S6_count" : s == 14 ? "S6_completeW" : s == 15 ? "S6_align" : "S" + s); }
    static TreeSet<String> ts(Set<String> m) { TreeSet<String> o = new TreeSet<>(); for (String p : m) if ("TARGET_SHAPED".equals(Session81Premises.classOf(p))) o.add(p); return o; }

    /** T4966, T4967 ({@code CCDRFinitePath.struct-gate-81}). Input [column 0..6]. Rows per active path: [path, status S1..S11, GATE, S6_count, S6_completeW, S6_align]. */
    public static RationalMatrix structGate81(Rational[] in) { return Session60P1Derivation.memo("structGate81", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [column]"); int col = Session63Derivation.intIn(in[0], 0, 6, "column"); List<Rational[]> out = new ArrayList<>();
        for (String k : Session81TypedGraph.ACTIVE) { long[] r = new long[16]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 15; s++) r[s] = status(sid(k, s), col); out.add(Session71TypedGraph.row(r)); }
        return Session60P1Derivation.rows(out); }); }

    /**
     * T4976 ({@code CCDRFinitePath.gate-antichain-81}). Input [path]. Rows per component S1..S11, GATE (12), S6_count (13), S6_completeW (14), S6_align (15), then for P7: D-AX (16: P7.L5.families81), D-AX-1F (17: P7.L5.one_family80), D-STRAT scoped (18: P7.DSTRAT81), D-STRAT complete (19):
     * [index, #antichain members, minimal member size, #NTS members, minimal #TARGET_SHAPED over members (-1 if none), some member's TARGET_SHAPED set exactly {A3}, some member contains MULT_F_3,
     *  every member contains a TARGET_SHAPED premise, some member contains SP_2 (A3 relabelling route)]
     */
    public static RationalMatrix gateAntichain81(Rational[] in) { return Session60P1Derivation.memo("gateAntichain81", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [path]"); int p = Session63Derivation.intIn(in[0], 1, 9, "path"); String k = "P" + p; if (!Arrays.asList(Session81TypedGraph.ACTIVE).contains(k)) throw MathFailure.invalid("inactive path " + k);
        Session79TypedGraph.Antichains A = Session81TypedGraph.antichains(); List<Rational[]> out = new ArrayList<>(); int last = k.equals("P7") ? 19 : 15;
        for (int s = 1; s <= last; s++) { String id = s <= 15 ? sid(k, s) : s == 16 ? "P7.L5.families81" : s == 17 ? "P7.L5.one_family80" : s == 18 ? "P7.DSTRAT81" : "P7.DSTRAT81_FULL"; List<TreeSet<String>> ac = A.of(id); int minSize = -1, minTs = -1, a3 = 0, m3 = 0, sp2 = 0;
            for (TreeSet<String> m : ac) { if (minSize < 0 || m.size() < minSize) minSize = m.size(); TreeSet<String> t = ts(m); if (minTs < 0 || t.size() < minTs) minTs = t.size();
                if (t.equals(new TreeSet<>(Collections.singleton("X.A3.P7")))) a3 = 1; if (m.contains("X.MULT_F_3.P7")) m3 = 1; if (m.contains("X.SP_2.P7")) sp2 = 1; }
            List<TreeSet<String>> nts = Session81TypedGraph.nts(id); out.add(Session71TypedGraph.row(s, ac.size(), minSize, nts.size(), minTs, a3, m3, !ac.isEmpty() && nts.isEmpty() ? 1 : 0, sp2)); }
        return Session60P1Derivation.rows(out); }); }

    /** JSON of the STRUCT81 table (7 columns, S6 split, conditions, blockers, antichains with Session 81 classes). */
    public static String json(Session71TypedGraph g) { Session79TypedGraph.Antichains A = Session81TypedGraph.antichains(); Session71TypedGraph.Eval x = g.eval(g.enabled(1)), au = g.eval(g.enabled(0)); StringBuilder b = new StringBuilder("{");
        for (int pi = 0; pi < Session81TypedGraph.ACTIVE.length; pi++) { String k = Session81TypedGraph.ACTIVE[pi]; b.append(pi > 0 ? ", " : "").append("\"").append(k).append("\": {");
            for (int s = 1; s <= 15; s++) { String id = sid(k, s); b.append(s > 1 ? ", " : "").append("\"").append(id.substring(id.lastIndexOf('.') + 1)).append("\": {");
                for (int c = 0; c < 7; c++) b.append("\"").append(COLS[c]).append("\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[status(id, c)])).append(", ");
                b.append("\"conditions_all_extensions\": ").append(Session71TypedGraph.jl(x.tags(id))).append(", \"blockers_author\": ").append(Session71TypedGraph.jl(new ArrayList<>(au.blockers(id))))
                 .append(", \"blockers_all_extensions\": ").append(Session71TypedGraph.jl(new ArrayList<>(x.blockers(id)))).append(", \"antichain\": [");
                List<TreeSet<String>> ac = A.of(id); for (int i = 0; i < ac.size(); i++) b.append(i > 0 ? ", " : "").append("{\"premises\": ").append(Session71TypedGraph.jl(new ArrayList<>(ac.get(i)))).append(", \"target_shaped\": ").append(Session71TypedGraph.jl(new ArrayList<>(ts(ac.get(i))))).append("}");
                b.append("]}"); }
            b.append("}"); }
        return b.append("}").toString(); }

    /** Writes the Session 81 typed graph JSON. Usage: main(outFile). */
    public static void main(String[] args) throws Exception {
        Session71TypedGraph g = Session81TypedGraph.spec(); Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1)), z = g.eval(g.enabled(2));
        StringBuilder b = new StringBuilder("{\n \"session\": 81,\n \"version\": \"v16\",\n \"tasks\": \"T4831-T5000\",\n \"generator\": \"mathematics.topology.Session81StructGate (Java source of truth)\",\n");
        b.append(" \"n_nodes\": ").append(g.nodes.size()).append(",\n \"n_edges\": ").append(g.edges()).append(",\n \"violations\": ").append(Session71TypedGraph.jl(g.violations)).append(",\n");
        b.append(" \"author_enabled\": ").append(Session71TypedGraph.jl(new ArrayList<>(new TreeSet<>(g.author())))).append(",\n \"premise_classes\": {");
        int i0 = 0; for (String e : new TreeSet<>(g.ext)) b.append(i0++ > 0 ? ", " : "").append(Session71TypedGraph.js(e)).append(": {\"class\": ").append(Session71TypedGraph.js(Session81Premises.classOf(e))).append(", \"features_G1_G6\": ").append(Session71TypedGraph.js(Session81Premises.features(e)))
            .append(", \"provisional_class\": ").append(Session81Premises.provisional(e)).append(", \"session81_entry\": ").append(Session81Premises.isNew(e)).append(", \"primacy\": ").append(Session71TypedGraph.js(Session81Premises.primacy(e))).append(", \"argument\": ").append(Session71TypedGraph.js(Session81Premises.argument(e))).append("}");
        b.append("},\n \"regression\": ").append(Arrays.toString(Session81TypedGraph.regression())).append(",\n \"struct_table\": ").append(json(g)).append(",\n \"comparator_gate\": ").append(Session79StructGate.gateJson(g)).append(",\n \"nodes\": [\n");
        for (int i = 0; i < g.nodes.size(); i++) { Session71TypedGraph.Node n = g.nodes.get(i);
            b.append("  {\"id\": ").append(Session71TypedGraph.js(n.id)).append(", \"session\": ").append(n.session).append(", \"path\": ").append(Session71TypedGraph.js(n.path)).append(", \"kind\": ").append(Session71TypedGraph.js(n.kind))
             .append(", \"own_claim\": ").append(Session71TypedGraph.js(n.own)).append(", \"all_of\": ").append(Session71TypedGraph.jl(n.all)).append(", \"any_of\": [");
            for (int j = 0; j < n.any.size(); j++) { if (j > 0) b.append(", "); b.append(Session71TypedGraph.jl(n.any.get(j))); }
            b.append("], \"continuum_required\": ").append(Session71TypedGraph.jl(n.creq)).append(", \"regime\": ").append(Session71TypedGraph.js(n.regime)).append(", \"source\": ").append(Session71TypedGraph.js(n.source)).append(", \"scope\": ").append(Session71TypedGraph.js(n.scope))
             .append(", \"adoption\": ").append(Session71TypedGraph.js(n.adoption)).append(", \"struct\": ").append(Session71TypedGraph.js(n.struct))
             .append(", \"status_author\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[a.status(n.id)])).append(", \"status_all_extensions\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[x.status(n.id)]))
             .append(", \"conditions_all_extensions\": ").append(Session71TypedGraph.jl(x.tags(n.id))).append(", \"status_no_extension\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[z.status(n.id)])).append("}").append(i + 1 < g.nodes.size() ? ",\n" : "\n"); }
        b.append(" ]\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "TASK4831_PLUS_TYPED_GRAPH.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("wrote " + p + " nodes=" + g.nodes.size() + " edges=" + g.edges() + " violations=" + g.violations.size());
    }
}
