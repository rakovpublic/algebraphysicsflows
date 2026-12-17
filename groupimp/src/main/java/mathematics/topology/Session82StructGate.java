package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 82 STRUCTURAL_SM gate v17 (T5115-T5140) and the minimal conditional derivation theorem (MCDT) endpoint (T5141-T5150; AD-34, PR-MCDT-82).
 * Columns: 0 author, 1 all extensions, 2 non-target-shaped (Session 82 classes), 3 no extension, 4 NTS closure plus A3, 5 D-STRAT column (status of P7.DSTRAT82),
 * 6 NTS closure plus TAU_TRANSPORT, 7 NTS closure plus SPINZ4. MCDT: P_min = the inclusion-minimal TARGET_SHAPED parts of the antichain members of P7.STRUCT82.GATE;
 * necessity is tested by deletion from the all-extensions set, independence inside each part by deletion from (NTS closure + part) - each deletion is a countermodel
 * of the gate evaluator.
 */
public final class Session82StructGate {
    private Session82StructGate() {}
    static final String[] COLS = {"author", "all_extensions", "non_target_shaped", "no_extension", "nts_plus_A3", "dstrat", "nts_plus_tau_transport", "nts_plus_spinz4"};

    static Set<String> nts() { Session71TypedGraph g = Session82TypedGraph.spec(); Set<String> E = new HashSet<>(); for (String x : g.ext) if (!"TARGET_SHAPED".equals(Session82Premises.classOf(x))) E.add(x); return E; }
    static Set<String> ntsPlus(String... xs) { Set<String> E = nts(); E.addAll(Arrays.asList(xs)); return E; }
    public static Set<String> ntsPlusPublic(String... xs) { return ntsPlus(xs); }
    public static int status(String id, int col) { Session71TypedGraph g = Session82TypedGraph.spec();
        switch (col) { case 0: return g.eval(g.enabled(0)).status(id); case 1: return g.eval(g.enabled(1)).status(id); case 2: return Session82TypedGraph.ntsStatus(id); case 3: return g.eval(g.enabled(2)).status(id);
            case 4: return g.eval(ntsPlus("X.A3.P7")).status(id); case 5: return g.eval(g.enabled(1)).status("P7.DSTRAT82"); case 6: return g.eval(ntsPlus("X.TAU_TRANSPORT.P7")).status(id); default: return g.eval(ntsPlus("X.SPINZ4.P7")).status(id); } }
    static String sid(String k, int s) { return k + ".STRUCT82." + (s == 12 ? "GATE" : s == 13 ? "S6_count" : s == 14 ? "S6_completeW" : s == 15 ? "S6_align" : "S" + s); }
    static TreeSet<String> ts(Set<String> m) { TreeSet<String> o = new TreeSet<>(); for (String p : m) if ("TARGET_SHAPED".equals(Session82Premises.classOf(p))) o.add(p); return o; }

    /** T5115-T5117 ({@code CCDRFinitePath.struct-gate-82}). Input [column 0..7]. Rows per active path: [path, status S1..S11, GATE, S6_count, S6_completeW, S6_align]. */
    public static RationalMatrix structGate82(Rational[] in) { return Session60P1Derivation.memo("structGate82", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [column]"); int col = Session63Derivation.intIn(in[0], 0, 7, "column"); List<Rational[]> out = new ArrayList<>();
        for (String k : Session82TypedGraph.ACTIVE) { long[] r = new long[16]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 15; s++) r[s] = status(sid(k, s), col); out.add(Session71TypedGraph.row(r)); }
        return Session60P1Derivation.rows(out); }); }

    /**
     * T5118-T5120 ({@code CCDRFinitePath.gate-antichain-82}). Input [path]. Rows per component S1..S11, GATE (12), S6_count (13), S6_completeW (14), S6_align (15), then for P7: D-AX (16: P7.L5.families82),
     * D-STRAT scoped (17: P7.DSTRAT82), D-STRAT k != 5 (18: P7.DSTRAT82_K34), D-STRAT complete (19):
     * [index, #antichain members, minimal member size, #NTS members, minimal #TARGET_SHAPED over members (-1 if none), some member's TARGET_SHAPED set exactly {A3}, some member contains MULT_F_3,
     *  every member contains a TARGET_SHAPED premise, some member contains TAU_TRANSPORT, some member contains SPINZ4]
     */
    public static RationalMatrix gateAntichain82(Rational[] in) { return Session60P1Derivation.memo("gateAntichain82", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [path]"); int p = Session63Derivation.intIn(in[0], 1, 9, "path"); String k = "P" + p; if (!Arrays.asList(Session82TypedGraph.ACTIVE).contains(k)) throw MathFailure.invalid("inactive path " + k);
        Session79TypedGraph.Antichains A = Session82TypedGraph.antichains(); List<Rational[]> out = new ArrayList<>(); int last = k.equals("P7") ? 19 : 15;
        for (int s = 1; s <= last; s++) { String id = s <= 15 ? sid(k, s) : s == 16 ? "P7.L5.families82" : s == 17 ? "P7.DSTRAT82" : s == 18 ? "P7.DSTRAT82_K34" : "P7.DSTRAT82_FULL"; List<TreeSet<String>> ac = A.of(id); int minSize = -1, minTs = -1, a3 = 0, m3 = 0, tau = 0, z4 = 0;
            for (TreeSet<String> m : ac) { if (minSize < 0 || m.size() < minSize) minSize = m.size(); TreeSet<String> t = ts(m); if (minTs < 0 || t.size() < minTs) minTs = t.size();
                if (t.equals(new TreeSet<>(Collections.singleton("X.A3.P7")))) a3 = 1; if (m.contains("X.MULT_F_3.P7")) m3 = 1; if (m.contains("X.TAU_TRANSPORT.P7")) tau = 1; if (m.contains("X.SPINZ4.P7")) z4 = 1; }
            List<TreeSet<String>> nts = Session82TypedGraph.nts(id); out.add(Session71TypedGraph.row(s, ac.size(), minSize, nts.size(), minTs, a3, m3, !ac.isEmpty() && nts.isEmpty() ? 1 : 0, tau, z4)); }
        return Session60P1Derivation.rows(out); }); }

    /** Inclusion-minimal TARGET_SHAPED parts of the antichain members of id. */
    public static List<TreeSet<String>> pmin(String id) { List<TreeSet<String>> parts = new ArrayList<>(); for (TreeSet<String> m : Session82TypedGraph.antichains().of(id)) { TreeSet<String> t = ts(m); if (!parts.contains(t)) parts.add(t); }
        List<TreeSet<String>> min = new ArrayList<>(); for (TreeSet<String> t : parts) { boolean ok = true; for (TreeSet<String> u : parts) if (u != t && t.containsAll(u) && !u.equals(t)) ok = false; if (ok) min.add(t); }
        min.sort(Comparator.comparingInt((TreeSet<String> t) -> t.size()).thenComparing(Object::toString)); return min; }

    /**
     * T5141-T5150 ({@code CCDRFinitePath.mcdt-endpoint-82}; PR-MCDT-82). Input [mode]. Target: P7.STRUCT82.GATE.
     * <pre>
     * mode 0: [#antichain members, #minimal TARGET_SHAPED parts |P_min|, min part size, max part size, #NTS members (0), #premises in the union of P_min, #premises necessary by deletion from the all-extensions set,
     *          #parts all of whose premises are independent (deleting any one from NTS + part breaks the gate) (= |P_min|), #parts that alone with NTS establish the gate (= |P_min|)]
     * mode 1: per part in P_min: [index, size, has A3, has MULT_F_3, has SPINZ4, has TAU_TRANSPORT, has CURIE, has EXT_SEDS3, flag(independent), flag(sufficient with NTS)]
     * mode 2: endpoint: [status code of the gate in the all-extensions column (1 CONDITIONAL), flag(no NTS derivation: every member carries a TARGET_SHAPED premise), flag(STRUCT82 = STRUCT81 componentwise in all modes),
     *          #Session 82 premises adopted (0: AD-39 NOT YET), #N-gates passed (0 of 54)]
     * </pre>
     */
    public static RationalMatrix mcdtEndpoint82(Rational[] in) { return Session60P1Derivation.memo("mcdtEndpoint82", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [mode]"); int mode = Session63Derivation.intIn(in[0], 0, 2, "mode"); String id = "P7.STRUCT82.GATE";
        Session71TypedGraph g = Session82TypedGraph.spec(); List<TreeSet<String>> ac = Session82TypedGraph.antichains().of(id), P = pmin(id); Set<String> base = nts(); List<Rational[]> out = new ArrayList<>();
        boolean[] indep = new boolean[P.size()], suff = new boolean[P.size()];
        for (int i = 0; i < P.size(); i++) { Set<String> E = new HashSet<>(base); E.addAll(P.get(i)); suff[i] = g.eval(E).status(id) <= 1; boolean ok = true; for (String p : P.get(i)) { Set<String> F = new HashSet<>(E); F.remove(p); if (g.eval(F).status(id) <= 1) ok = false; } indep[i] = ok; }
        if (mode == 0) { int mn = 99, mx = 0; TreeSet<String> union = new TreeSet<>(); for (TreeSet<String> t : P) { mn = Math.min(mn, t.size()); mx = Math.max(mx, t.size()); union.addAll(t); }
            int nec = 0; for (String p : union) { Set<String> E = new HashSet<>(g.enabled(1)); E.remove(p); if (g.eval(E).status(id) > 1) nec++; }
            int ni = 0, ns = 0; for (int i = 0; i < P.size(); i++) { if (indep[i]) ni++; if (suff[i]) ns++; }
            out.add(Session71TypedGraph.row(ac.size(), P.size(), mn, mx, Session82TypedGraph.nts(id).size(), union.size(), nec, ni, ns)); }
        else if (mode == 1) { for (int i = 0; i < P.size(); i++) { TreeSet<String> t = P.get(i); out.add(Session71TypedGraph.row(i, t.size(), t.contains("X.A3.P7") ? 1 : 0, t.contains("X.MULT_F_3.P7") ? 1 : 0, t.contains("X.SPINZ4.P7") ? 1 : 0,
                t.contains("X.TAU_TRANSPORT.P7") ? 1 : 0, t.contains("X.CURIE.P7") ? 1 : 0, t.contains("X.EXT_SEDS3.P7") ? 1 : 0, indep[i] ? 1 : 0, suff[i] ? 1 : 0)); } }
        else { long[] r = Session82TypedGraph.regression(); int adopted = 0; for (String x : g.ext) if (g.byId.get(x).session == 82 && !g.byId.get(x).adoption.equals("NONE")) adopted++;
            out.add(Session71TypedGraph.row(g.eval(g.enabled(1)).status(id), Session82TypedGraph.nts(id).isEmpty() ? 1 : 0, r[1] == 0 ? 1 : 0, adopted, 0)); }
        return Session60P1Derivation.rows(out); }); }

    /** P_min as JSON (for the MCDT audit document). */
    public static String pminJson() { StringBuilder b = new StringBuilder("["); List<TreeSet<String>> P = pmin("P7.STRUCT82.GATE"); for (int i = 0; i < P.size(); i++) b.append(i > 0 ? ", " : "").append(Session71TypedGraph.jl(new ArrayList<>(P.get(i)))); return b.append("]").toString(); }

    /** JSON of the STRUCT82 table (8 columns, S6 split, conditions, blockers, antichains with Session 82 classes). */
    public static String json(Session71TypedGraph g) { Session79TypedGraph.Antichains A = Session82TypedGraph.antichains(); Session71TypedGraph.Eval x = g.eval(g.enabled(1)), au = g.eval(g.enabled(0)); StringBuilder b = new StringBuilder("{");
        for (int pi = 0; pi < Session82TypedGraph.ACTIVE.length; pi++) { String k = Session82TypedGraph.ACTIVE[pi]; b.append(pi > 0 ? ", " : "").append("\"").append(k).append("\": {");
            for (int s = 1; s <= 15; s++) { String id = sid(k, s); b.append(s > 1 ? ", " : "").append("\"").append(id.substring(id.lastIndexOf('.') + 1)).append("\": {");
                for (int c = 0; c < COLS.length; c++) b.append("\"").append(COLS[c]).append("\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[status(id, c)])).append(", ");
                b.append("\"conditions_all_extensions\": ").append(Session71TypedGraph.jl(x.tags(id))).append(", \"blockers_author\": ").append(Session71TypedGraph.jl(new ArrayList<>(au.blockers(id))))
                 .append(", \"blockers_all_extensions\": ").append(Session71TypedGraph.jl(new ArrayList<>(x.blockers(id)))).append(", \"antichain\": [");
                List<TreeSet<String>> ac = A.of(id); for (int i = 0; i < ac.size(); i++) b.append(i > 0 ? ", " : "").append("{\"premises\": ").append(Session71TypedGraph.jl(new ArrayList<>(ac.get(i)))).append(", \"target_shaped\": ").append(Session71TypedGraph.jl(new ArrayList<>(ts(ac.get(i))))).append("}");
                b.append("]}"); }
            b.append("}"); }
        return b.append("}").toString(); }

    /** Writes the Session 82 typed graph JSON. Usage: main(outFile). */
    public static void main(String[] args) throws Exception {
        Session71TypedGraph g = Session82TypedGraph.spec(); Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1)), z = g.eval(g.enabled(2));
        StringBuilder b = new StringBuilder("{\n \"session\": 82,\n \"version\": \"v17\",\n \"tasks\": \"T5001-T5170\",\n \"generator\": \"mathematics.topology.Session82StructGate (Java source of truth)\",\n");
        b.append(" \"n_nodes\": ").append(g.nodes.size()).append(",\n \"n_edges\": ").append(g.edges()).append(",\n \"violations\": ").append(Session71TypedGraph.jl(g.violations)).append(",\n");
        b.append(" \"author_enabled\": ").append(Session71TypedGraph.jl(new ArrayList<>(new TreeSet<>(g.author())))).append(",\n \"premise_classes\": {");
        int i0 = 0; for (String e : new TreeSet<>(g.ext)) b.append(i0++ > 0 ? ", " : "").append(Session71TypedGraph.js(e)).append(": {\"class\": ").append(Session71TypedGraph.js(Session82Premises.classOf(e))).append(", \"features_G1_G6\": ").append(Session71TypedGraph.js(Session82Premises.features(e)))
            .append(", \"provisional_class\": ").append(Session82Premises.provisional(e)).append(", \"session82_entry\": ").append(Session82Premises.isNew(e)).append(", \"primacy\": ").append(Session71TypedGraph.js(Session82Premises.primacy(e))).append(", \"argument\": ").append(Session71TypedGraph.js(Session82Premises.argument(e))).append("}");
        b.append("},\n \"regression\": ").append(Arrays.toString(Session82TypedGraph.regression())).append(",\n \"mcdt_pmin\": ").append(pminJson()).append(",\n \"struct_table\": ").append(json(g)).append(",\n \"nodes\": [\n");
        for (int i = 0; i < g.nodes.size(); i++) { Session71TypedGraph.Node n = g.nodes.get(i);
            b.append("  {\"id\": ").append(Session71TypedGraph.js(n.id)).append(", \"session\": ").append(n.session).append(", \"path\": ").append(Session71TypedGraph.js(n.path)).append(", \"kind\": ").append(Session71TypedGraph.js(n.kind))
             .append(", \"own_claim\": ").append(Session71TypedGraph.js(n.own)).append(", \"all_of\": ").append(Session71TypedGraph.jl(n.all)).append(", \"any_of\": [");
            for (int j = 0; j < n.any.size(); j++) { if (j > 0) b.append(", "); b.append(Session71TypedGraph.jl(n.any.get(j))); }
            b.append("], \"scope\": ").append(Session71TypedGraph.js(n.scope)).append(", \"adoption\": ").append(Session71TypedGraph.js(n.adoption)).append(", \"struct\": ").append(Session71TypedGraph.js(n.struct))
             .append(", \"status_author\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[a.status(n.id)])).append(", \"status_all_extensions\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[x.status(n.id)]))
             .append(", \"status_no_extension\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[z.status(n.id)])).append("}").append(i + 1 < g.nodes.size() ? ",\n" : "\n"); }
        b.append(" ]\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "TASK5001_PLUS_TYPED_GRAPH.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("wrote " + p + " nodes=" + g.nodes.size() + " edges=" + g.edges() + " violations=" + g.violations.size());
    }
}
