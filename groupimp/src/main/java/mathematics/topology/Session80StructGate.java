package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 80 STRUCTURAL_SM gate v15 (T4796-T4815): the STRUCT80 table in six columns, antichains with Session 80 classes, D-STRAT / D-AX / D-AX-1F rows
 * and the JSON export. Columns: 0 author, 1 all extensions, 2 non-target-shaped (Session 80 classes), 3 no extension, 4 NTS closure plus A3, 5 D-STRAT
 * column (status of P7.DSTRAT80, constant over components; recorded so that the stratification route is inspectable next to the gate).
 */
public final class Session80StructGate {
    private Session80StructGate() {}
    static final String[] COLS = {"author", "all_extensions", "non_target_shaped", "no_extension", "nts_plus_A3", "dstrat"};

    public static Set<String> ntsPlusA3() { Session71TypedGraph g = Session80TypedGraph.spec(); Set<String> E = new HashSet<>(); for (String x : g.ext) if (!"TARGET_SHAPED".equals(Session80Premises.classOf(x))) E.add(x); E.add("X.A3.P7"); return E; }
    public static int status(String id, int col) { Session71TypedGraph g = Session80TypedGraph.spec();
        switch (col) { case 0: return g.eval(g.enabled(0)).status(id); case 1: return g.eval(g.enabled(1)).status(id); case 2: return Session80TypedGraph.ntsStatus(id); case 3: return g.eval(g.enabled(2)).status(id);
            case 4: return g.eval(ntsPlusA3()).status(id); default: return g.eval(g.enabled(1)).status("P7.DSTRAT80"); } }
    static String sid(String k, int s) { return k + ".STRUCT80." + (s == 12 ? "GATE" : "S" + s); }
    static TreeSet<String> ts(Set<String> m) { TreeSet<String> o = new TreeSet<>(); for (String p : m) if ("TARGET_SHAPED".equals(Session80Premises.classOf(p))) o.add(p); return o; }

    /** T4806 ({@code CCDRFinitePath.struct-gate-80}). Input [column 0..5]. Rows per active path: [path, status S1..S11, GATE]. */
    public static RationalMatrix structGate80(Rational[] in) { return Session60P1Derivation.memo("structGate80", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [column]"); int col = Session63Derivation.intIn(in[0], 0, 5, "column"); List<Rational[]> out = new ArrayList<>();
        for (String k : Session80TypedGraph.ACTIVE) { long[] r = new long[13]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 12; s++) r[s] = status(sid(k, s), col); out.add(Session71TypedGraph.row(r)); }
        return Session60P1Derivation.rows(out); }); }

    /**
     * T4809 ({@code CCDRFinitePath.gate-antichain-80}). Input [path]. Rows per component S1..S11, GATE (12), then D-AX (13: P7.L5.families80), D-AX-1F (14: P7.L5.one_family80), D-STRAT scoped (15), D-STRAT complete (16):
     * [index, #antichain members, minimal member size, #NTS members, minimal #TARGET_SHAPED over members (-1 if none), some member's TARGET_SHAPED set exactly {A3}, some member contains MULT_F_3,
     *  every member contains a TARGET_SHAPED premise, some member contains SP_2 (A3 relabelling route)]
     */
    public static RationalMatrix gateAntichain80(Rational[] in) { return Session60P1Derivation.memo("gateAntichain80", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [path]"); int p = Session63Derivation.intIn(in[0], 1, 9, "path"); String k = "P" + p; if (!Arrays.asList(Session80TypedGraph.ACTIVE).contains(k)) throw MathFailure.invalid("inactive path " + k);
        Session79TypedGraph.Antichains A = Session80TypedGraph.antichains(); List<Rational[]> out = new ArrayList<>(); int last = k.equals("P7") ? 16 : 12;
        for (int s = 1; s <= last; s++) { String id = s <= 12 ? sid(k, s) : s == 13 ? "P7.L5.families80" : s == 14 ? "P7.L5.one_family80" : s == 15 ? "P7.DSTRAT80" : "P7.DSTRAT80_FULL"; List<TreeSet<String>> ac = A.of(id); int minSize = -1, minTs = -1, a3 = 0, m3 = 0, sp2 = 0;
            for (TreeSet<String> m : ac) { if (minSize < 0 || m.size() < minSize) minSize = m.size(); TreeSet<String> t = ts(m); if (minTs < 0 || t.size() < minTs) minTs = t.size();
                if (t.equals(new TreeSet<>(Collections.singleton("X.A3.P7")))) a3 = 1; if (m.contains("X.MULT_F_3.P7")) m3 = 1; if (m.contains("X.SP_2.P7")) sp2 = 1; }
            List<TreeSet<String>> nts = Session80TypedGraph.nts(id); out.add(Session71TypedGraph.row(s, ac.size(), minSize, nts.size(), minTs, a3, m3, !ac.isEmpty() && nts.isEmpty() ? 1 : 0, sp2)); }
        return Session60P1Derivation.rows(out); }); }

    /** JSON of the STRUCT80 table (6 columns, conditions, blockers, antichains with Session 80 classes). */
    public static String json(Session71TypedGraph g) { Session79TypedGraph.Antichains A = Session80TypedGraph.antichains(); Session71TypedGraph.Eval x = g.eval(g.enabled(1)), au = g.eval(g.enabled(0)); StringBuilder b = new StringBuilder("{");
        for (int pi = 0; pi < Session80TypedGraph.ACTIVE.length; pi++) { String k = Session80TypedGraph.ACTIVE[pi]; b.append(pi > 0 ? ", " : "").append("\"").append(k).append("\": {");
            for (int s = 1; s <= 12; s++) { String id = sid(k, s); b.append(s > 1 ? ", " : "").append("\"").append(s == 12 ? "GATE" : "S" + s).append("\": {");
                for (int c = 0; c < 6; c++) b.append("\"").append(COLS[c]).append("\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[status(id, c)])).append(", ");
                b.append("\"conditions_all_extensions\": ").append(Session71TypedGraph.jl(x.tags(id))).append(", \"blockers_author\": ").append(Session71TypedGraph.jl(new ArrayList<>(au.blockers(id))))
                 .append(", \"blockers_all_extensions\": ").append(Session71TypedGraph.jl(new ArrayList<>(x.blockers(id)))).append(", \"antichain\": [");
                List<TreeSet<String>> ac = A.of(id); for (int i = 0; i < ac.size(); i++) b.append(i > 0 ? ", " : "").append("{\"premises\": ").append(Session71TypedGraph.jl(new ArrayList<>(ac.get(i)))).append(", \"target_shaped\": ").append(Session71TypedGraph.jl(new ArrayList<>(ts(ac.get(i))))).append("}");
                b.append("]}"); }
            b.append("}"); }
        return b.append("}").toString(); }

    /** Writes the Session 80 typed graph JSON. Usage: main(outFile). */
    public static void main(String[] args) throws Exception {
        Session71TypedGraph g = Session80TypedGraph.spec(); Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1)), z = g.eval(g.enabled(2));
        StringBuilder b = new StringBuilder("{\n \"session\": 80,\n \"version\": \"v15\",\n \"tasks\": \"T4661-T4830\",\n \"generator\": \"mathematics.topology.Session80StructGate (Java source of truth)\",\n");
        b.append(" \"n_nodes\": ").append(g.nodes.size()).append(",\n \"n_edges\": ").append(g.edges()).append(",\n \"violations\": ").append(Session71TypedGraph.jl(g.violations)).append(",\n");
        b.append(" \"author_enabled\": ").append(Session71TypedGraph.jl(new ArrayList<>(new TreeSet<>(g.author())))).append(",\n \"premise_classes\": {");
        int i0 = 0; for (String e : new TreeSet<>(g.ext)) b.append(i0++ > 0 ? ", " : "").append(Session71TypedGraph.js(e)).append(": {\"class\": ").append(Session71TypedGraph.js(Session80Premises.classOf(e))).append(", \"features_G1_G6\": ").append(Session71TypedGraph.js(Session80Premises.features(e)))
            .append(", \"provisional_class\": ").append(Session80Premises.provisional(e)).append(", \"session80_entry\": ").append(Session80Premises.isNew(e)).append(", \"primacy\": ").append(Session71TypedGraph.js(Session80Premises.primacy(e))).append(", \"argument\": ").append(Session71TypedGraph.js(Session80Premises.argument(e))).append("}");
        b.append("},\n \"regression\": ").append(Arrays.toString(Session80TypedGraph.regression())).append(",\n \"struct_table\": ").append(json(g)).append(",\n \"comparator_gate\": ").append(Session79StructGate.gateJson(g)).append(",\n \"nodes\": [\n");
        for (int i = 0; i < g.nodes.size(); i++) { Session71TypedGraph.Node n = g.nodes.get(i);
            b.append("  {\"id\": ").append(Session71TypedGraph.js(n.id)).append(", \"session\": ").append(n.session).append(", \"path\": ").append(Session71TypedGraph.js(n.path)).append(", \"kind\": ").append(Session71TypedGraph.js(n.kind))
             .append(", \"own_claim\": ").append(Session71TypedGraph.js(n.own)).append(", \"all_of\": ").append(Session71TypedGraph.jl(n.all)).append(", \"any_of\": [");
            for (int j = 0; j < n.any.size(); j++) { if (j > 0) b.append(", "); b.append(Session71TypedGraph.jl(n.any.get(j))); }
            b.append("], \"continuum_required\": ").append(Session71TypedGraph.jl(n.creq)).append(", \"regime\": ").append(Session71TypedGraph.js(n.regime)).append(", \"source\": ").append(Session71TypedGraph.js(n.source)).append(", \"scope\": ").append(Session71TypedGraph.js(n.scope))
             .append(", \"adoption\": ").append(Session71TypedGraph.js(n.adoption)).append(", \"struct\": ").append(Session71TypedGraph.js(n.struct))
             .append(", \"status_author\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[a.status(n.id)])).append(", \"status_all_extensions\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[x.status(n.id)]))
             .append(", \"conditions_all_extensions\": ").append(Session71TypedGraph.jl(x.tags(n.id))).append(", \"status_no_extension\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[z.status(n.id)])).append("}").append(i + 1 < g.nodes.size() ? ",\n" : "\n"); }
        b.append(" ]\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "TASK4661_PLUS_TYPED_GRAPH.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("wrote " + p + " nodes=" + g.nodes.size() + " edges=" + g.edges() + " violations=" + g.violations.size());
    }
}
