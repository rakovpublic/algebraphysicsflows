package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.jordan.Session72Witness;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 79 STRUCTURAL_SM gate v14 (T4628, T4636-T4648): the STRUCT79 table in five columns, the antichain audit and the JSON export.
 * Columns: 0 author (AD-1..AD-22 enabled set), 1 all extensions, 2 non-target-shaped (NTS: a component passes iff its antichain has a member
 * without a TARGET_SHAPED premise; otherwise UNDERDETERMINED, scoped), 3 no extension, 4 NTS closure plus A3 (every GENERIC / CONVENTION /
 * AUTHOR_DEFINITION premise and X.A3.P7 enabled; ordinary propagation).
 */
public final class Session79StructGate {
    private Session79StructGate() {}
    static final String[] COLS = {"author", "all_extensions", "non_target_shaped", "no_extension", "nts_plus_A3"};

    public static Set<String> ntsPlusA3() { Session71TypedGraph g = Session79TypedGraph.spec(); Set<String> E = new HashSet<>(); for (String x : g.ext) if (!"TARGET_SHAPED".equals(Session79Premises.classOf(x))) E.add(x); E.add("X.A3.P7"); return E; }
    public static int status(String id, int col) { Session71TypedGraph g = Session79TypedGraph.spec();
        switch (col) { case 0: return g.eval(g.enabled(0)).status(id); case 1: return g.eval(g.enabled(1)).status(id); case 2: return Session79TypedGraph.ntsStatus(id); case 3: return g.eval(g.enabled(2)).status(id); default: return g.eval(ntsPlusA3()).status(id); } }
    static String sid(String k, int s) { return k + ".STRUCT79." + (s == 12 ? "GATE" : "S" + s); }
    /** TARGET_SHAPED premises of a member. */
    static TreeSet<String> ts(Set<String> m) { TreeSet<String> o = new TreeSet<>(); for (String p : m) if ("TARGET_SHAPED".equals(Session79Premises.classOf(p))) o.add(p); return o; }

    /**
     * T4636-T4639, T4646 ({@code CCDRFinitePath.struct-gate-79}). Input [column] (0..4 as above). Rows per active path: [path, status S1..S11, GATE].
     */
    public static RationalMatrix structGate79(Rational[] in) { return Session60P1Derivation.memo("structGate79", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [column]"); int col = Session63Derivation.intIn(in[0], 0, 4, "column"); List<Rational[]> out = new ArrayList<>();
        for (String k : Session79TypedGraph.ACTIVE) { long[] r = new long[13]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 12; s++) r[s] = status(sid(k, s), col); out.add(Session71TypedGraph.row(r)); }
        return Session60P1Derivation.rows(out); }); }

    /**
     * T4628, T4631, T4647 ({@code CCDRFinitePath.gate-antichain-79}). Input [path] (1, 7, 8, 9). Rows per component S1..S11, GATE (index 12):
     * [index, #antichain members, minimal member size, #NTS members, minimal #TARGET_SHAPED premises over members (-1 if none),
     *  some member's TARGET_SHAPED set is exactly {A3} (1/0), some member's TARGET_SHAPED set is exactly {X16.Pk} (1/0), every member contains a TARGET_SHAPED premise (1/0)]
     */
    public static RationalMatrix gateAntichain79(Rational[] in) { return Session60P1Derivation.memo("gateAntichain79", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [path]"); int p = Session63Derivation.intIn(in[0], 1, 9, "path"); String k = "P" + p; if (!Arrays.asList(Session79TypedGraph.ACTIVE).contains(k)) throw MathFailure.invalid("inactive path " + k);
        Session79TypedGraph.Antichains A = Session79TypedGraph.antichains(); List<Rational[]> out = new ArrayList<>();
        for (int s = 1; s <= 12; s++) { List<TreeSet<String>> ac = A.of(sid(k, s)); int minSize = -1, minTs = -1, a3 = 0, x16 = 0;
            for (TreeSet<String> m : ac) { if (minSize < 0 || m.size() < minSize) minSize = m.size(); TreeSet<String> t = ts(m); if (minTs < 0 || t.size() < minTs) minTs = t.size();
                if (t.equals(new TreeSet<>(Collections.singleton("X.A3.P7")))) a3 = 1; if (t.size() == 1 && t.first().startsWith("X.X16.")) x16 = 1; }
            out.add(Session71TypedGraph.row(s, ac.size(), minSize, A.nts(sid(k, s)).size(), minTs, a3, x16, !ac.isEmpty() && A.nts(sid(k, s)).isEmpty() ? 1 : 0)); }
        return Session60P1Derivation.rows(out); }); }


    // -------------------------------------------------------------------------------------------------------------------------------- comparator gate (Session 71 semantics, STRUCT79 tier)
    static String cid(String path, int s) { return path + (Arrays.asList(Session79TypedGraph.ACTIVE).contains(path) ? ".STRUCT79.S" : ".STRUCT.S") + s; }
    static Map<String, String> witnesses(String path) { if (path.equals("P7") || path.equals("P8") || path.equals("P9")) return Session72Witness.witnesses(); Map<String, String> w = new TreeMap<>(); for (int s = 1; s <= 11; s++) w.put("S" + s, "-"); return w; }
    /** Gate row with explicit witnesses and comparator (Session 71 rules: a component is good iff its code <= 1 and its comparator code is 0 or 1). */
    public static Session71StructGate.Row evaluate(Session71TypedGraph g, Session71TypedGraph.Eval ev, String path, Map<String, String> wit, Map<String, String> cmp) {
        Session71StructGate.Row r = new Session71StructGate.Row(); r.path = path; boolean allGood = true, onlyCond = true;
        for (int s = 1; s <= 11; s++) { Session71StructGate.Component c = new Session71StructGate.Component(); c.path = path; c.id = cid(path, s); int st = ev.status(c.id); c.witness = wit.getOrDefault("S" + s, "-");
            for (String x : ev.cone(c.id)) if (g.byId.get(x).orbit) c.orbit = true;
            if (st == 0) c.code = c.orbit ? 1 : 0; else if (st == 1) { c.code = 2; c.tags.addAll(ev.tags(c.id)); }
            else { c.blockers = ev.blockers(c.id); TreeSet<String> labels = new TreeSet<>(); for (String b : c.blockers) { String o = g.byId.get(b).own; if (o.equals("NO_GO_SCOPED") || o.equals("UNDERDETERMINED") || o.equals("FALSIFIED")) labels.add(o); }
                if (!labels.isEmpty()) { c.code = 3; c.label = String.join("|", labels); } else c.code = 4; }
            String w = cmp.get("S" + s); c.comparatorCode = c.witness.equals("-") ? 0 : w == null ? 3 : w.equals(c.witness) ? 1 : 2;
            c.status = c.code == 2 ? "CONDITIONAL_ON[" + String.join(", ", c.tags) + "]" : c.code == 3 ? "NO_GO[" + c.label + "]" : Session71StructGate.CODE[c.code];
            r.comps[s - 1] = c; boolean good = c.code <= 1 && (c.comparatorCode == 0 || c.comparatorCode == 1); if (!good) { allGood = false; r.blocking.add("S" + s); } if (c.code >= 3 || c.comparatorCode >= 2) onlyCond = false; }
        r.outcome = allGood ? 0 : onlyCond ? 1 : 2; return r; }
    public static Session71StructGate.Row row(Session71TypedGraph g, Session71TypedGraph.Eval ev, String path) { return evaluate(g, ev, path, witnesses(path), Session71StructGate.comparator()); }
    /** JSON of the comparator gate over the nine paths (author / all-extension / no-extension states). */
    static String gateJson(Session71TypedGraph g) {
        StringBuilder b = new StringBuilder("{\"comparator_available\": ").append(!Session71StructGate.comparator().isEmpty()).append(", \"states\": {");
        String[] st = {"author", "all_extensions", "no_extension"}; for (int m = 0; m < 3; m++) { Session71TypedGraph.Eval ev = g.eval(g.enabled(m)); b.append(m > 0 ? ", " : "").append(Session71TypedGraph.js(st[m])).append(": {");
            for (int p = 0; p < Session71TypedGraph.PATHS.length; p++) { String path = Session71TypedGraph.PATHS[p]; Session71StructGate.Row r = row(g, ev, path); b.append(p > 0 ? ", " : "").append(Session71TypedGraph.js(path)).append(": {\"outcome\": ").append(Session71TypedGraph.js(Session71StructGate.OUTCOME[r.outcome])).append(", \"blocking\": ").append(Session71TypedGraph.jl(r.blocking)).append(", \"components\": {");
                for (int s = 0; s < 11; s++) { Session71StructGate.Component c = r.comps[s]; b.append(s > 0 ? ", " : "").append("\"S").append(s + 1).append("\": {\"id\": ").append(Session71TypedGraph.js(c.id)).append(", \"status\": ").append(Session71TypedGraph.js(c.status)).append(", \"code\": ").append(c.code)
                    .append(", \"comparator\": ").append(c.comparatorCode).append(", \"witness\": ").append(Session71TypedGraph.js(c.witness)).append("}"); }
                b.append("}}"); }
            b.append("}"); }
        return b.append("}}").toString(); }

    /** JSON of the STRUCT79 table (5 columns, tags, blockers, antichains with premise classes). */
    public static String json(Session71TypedGraph g) { Session79TypedGraph.Antichains A = Session79TypedGraph.antichains(); Session71TypedGraph.Eval x = g.eval(g.enabled(1)), au = g.eval(g.enabled(0)); StringBuilder b = new StringBuilder("{");
        for (int pi = 0; pi < Session79TypedGraph.ACTIVE.length; pi++) { String k = Session79TypedGraph.ACTIVE[pi]; b.append(pi > 0 ? ", " : "").append("\"").append(k).append("\": {");
            for (int s = 1; s <= 12; s++) { String id = sid(k, s); b.append(s > 1 ? ", " : "").append("\"").append(s == 12 ? "GATE" : "S" + s).append("\": {");
                for (int c = 0; c < 5; c++) b.append("\"").append(COLS[c]).append("\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[status(id, c)])).append(", ");
                b.append("\"conditions_all_extensions\": ").append(Session71TypedGraph.jl(x.tags(id))).append(", \"blockers_author\": ").append(Session71TypedGraph.jl(new ArrayList<>(au.blockers(id))))
                 .append(", \"blockers_all_extensions\": ").append(Session71TypedGraph.jl(new ArrayList<>(x.blockers(id)))).append(", \"antichain\": [");
                List<TreeSet<String>> ac = A.of(id); for (int i = 0; i < ac.size(); i++) b.append(i > 0 ? ", " : "").append("{\"premises\": ").append(Session71TypedGraph.jl(new ArrayList<>(ac.get(i)))).append(", \"target_shaped\": ").append(Session71TypedGraph.jl(new ArrayList<>(ts(ac.get(i))))).append("}");
                b.append("]}"); }
            b.append("}"); }
        return b.append("}").toString(); }

    /** Writes the Session 79 typed graph JSON. Usage: main(outFile). */
    public static void main(String[] args) throws Exception {
        Session71TypedGraph g = Session79TypedGraph.spec(); Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1)), z = g.eval(g.enabled(2));
        StringBuilder b = new StringBuilder("{\n \"session\": 79,\n \"version\": \"v14\",\n \"tasks\": \"T4491-T4660\",\n \"generator\": \"mathematics.topology.Session79StructGate (Java source of truth)\",\n");
        b.append(" \"n_nodes\": ").append(g.nodes.size()).append(",\n \"n_edges\": ").append(g.edges()).append(",\n \"violations\": ").append(Session71TypedGraph.jl(g.violations)).append(",\n");
        b.append(" \"author_enabled\": ").append(Session71TypedGraph.jl(new ArrayList<>(new TreeSet<>(g.author())))).append(",\n \"premise_classes\": {");
        int i0 = 0; for (String e : new TreeSet<>(g.ext)) b.append(i0++ > 0 ? ", " : "").append(Session71TypedGraph.js(e)).append(": {\"class\": ").append(Session71TypedGraph.js(Session79Premises.classOf(e))).append(", \"features_G1_G6\": ").append(Session71TypedGraph.js(Session79Premises.features(e)))
            .append(", \"provisional_class\": ").append(Session79Premises.provisional(e)).append(", \"argument\": ").append(Session71TypedGraph.js(Session79Premises.argument(e))).append("}");
        b.append("},\n \"regression\": ").append(Arrays.toString(Session79TypedGraph.regression())).append(",\n \"struct_table\": ").append(json(g)).append(",\n \"comparator_gate\": ").append(gateJson(g)).append(",\n \"nodes\": [\n");
        for (int i = 0; i < g.nodes.size(); i++) { Session71TypedGraph.Node n = g.nodes.get(i);
            b.append("  {\"id\": ").append(Session71TypedGraph.js(n.id)).append(", \"session\": ").append(n.session).append(", \"path\": ").append(Session71TypedGraph.js(n.path)).append(", \"kind\": ").append(Session71TypedGraph.js(n.kind))
             .append(", \"own_claim\": ").append(Session71TypedGraph.js(n.own)).append(", \"all_of\": ").append(Session71TypedGraph.jl(n.all)).append(", \"any_of\": [");
            for (int j = 0; j < n.any.size(); j++) { if (j > 0) b.append(", "); b.append(Session71TypedGraph.jl(n.any.get(j))); }
            b.append("], \"continuum_required\": ").append(Session71TypedGraph.jl(n.creq)).append(", \"regime\": ").append(Session71TypedGraph.js(n.regime)).append(", \"source\": ").append(Session71TypedGraph.js(n.source)).append(", \"scope\": ").append(Session71TypedGraph.js(n.scope))
             .append(", \"adoption\": ").append(Session71TypedGraph.js(n.adoption)).append(", \"struct\": ").append(Session71TypedGraph.js(n.struct))
             .append(", \"status_author\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[a.status(n.id)])).append(", \"status_all_extensions\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[x.status(n.id)]))
             .append(", \"conditions_all_extensions\": ").append(Session71TypedGraph.jl(x.tags(n.id))).append(", \"status_no_extension\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[z.status(n.id)])).append("}").append(i + 1 < g.nodes.size() ? ",\n" : "\n"); }
        b.append(" ]\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "TASK4491_PLUS_TYPED_GRAPH.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("wrote " + p + " nodes=" + g.nodes.size() + " edges=" + g.edges() + " violations=" + g.violations.size());
    }
}
