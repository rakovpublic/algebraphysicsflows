package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.jordan.Session72Witness;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 78 STRUCT gate (T4471, T4336, T4369, T4400, T4419, T4439): identical definition and evaluator (copied; only the tier changes to STRUCT78, built by Session78TypedGraph with
 * the author state AD-1..AD-17: X22-CFG, X22-BG, X-MAXISO, X27.FOLD all NONE; CORRESPONDENCE nodes never feed STRUCT).
 * Session 77 STRUCT gate (T4286, T4185, T4206, T4226, T4249): identical definition and evaluator (copied; only the tier changes to STRUCT77, built by Session77TypedGraph with
 * the author state AD-1..AD-13: S11 row = AD-11 S11-ALG node; A1.P7, A3.P7, S11_ALG, S11_DYN, X17, X25 NONE).
 * Session 76 STRUCT gate (T4136, T4011, T4023, T4041, T4067, T4087, T4112, T4125, T4128): identical definition and evaluator (copied; only the tier changes to STRUCT76,
 * built by Session76TypedGraph with the author state AD-1..AD-10: X26.P7 and X17 NONE).
 * Session 75 STRUCT gate (T3966): identical definition and evaluator as Session 74 (copied; only the tier changes to STRUCT75, built by Session75TypedGraph with the
 * Block A rewiring of T3816 and the author adoption state of AD-1..AD-7: X23a.P7 = AUTHOR_DEFINITION, every other extension NONE except X1a/X3/X4 as before).
 * Session 73 STRUCT gate evaluation (T3631, T3509, T3537, T3558, T3584, T3609, T3628) on the Session 73 typed graph (STRUCT73 tier). Same definition and the same
 * evaluator as Session 72 (copied, only the tier changes); recorded below is the Session 72 description of the two repaired audit defects.
 * Session 72 STRUCT gate evaluation (T3456, T3437, T3443, T3448, T3451). The gate <b>definition</b> is Session 71's (section 0.7: component statuses
 * NATIVE / ORBIT_INVARIANT / CONDITIONAL_ON / NO_GO / OPEN, outcomes DERIVED / CONDITIONAL / BLOCKED). Two audit defects of the Session 71 evaluator are
 * repaired in the evaluation, not in the definition:
 * <ol>
 * <li>witnesses are recomputed natively ({@link Session72Witness} for the EJP paths; P1 has no native witness and reports "-"), not attached as constants;</li>
 * <li>a witnessed component with an absent comparator entry is comparator code 3 (missing), which, like a mismatch (2), can never count as good.
 *     Session 71 mapped "comparator absent" to code 0 (not witnessed) and so counted it as good.</li>
 * </ol>
 * The comparator itself is read only through {@link Session71StructGate#comparator()} (the single reader of the comparator file).
 */
public final class Session78StructGate {
    private Session78StructGate() {}

    static String id(String path, int s) { boolean active = Arrays.asList(Session71TypedGraph.ACTIVE).contains(path); return path + (active ? ".STRUCT78.S" : ".STRUCT.S") + s; }
    static boolean ejp(String path) { return path.equals("P7") || path.equals("P8") || path.equals("P9"); }
    /** Native witnesses per path ("-" where not computed natively). */
    static Map<String, String> witnesses(String path) { if (ejp(path)) return Session72Witness.witnesses(); Map<String, String> w = new TreeMap<>(); for (int s = 1; s <= 11; s++) w.put("S" + s, "-"); return w; }

    static Session71StructGate.Component component(Session71TypedGraph g, Session71TypedGraph.Eval ev, String path, int s, Map<String, String> wit, Map<String, String> cmp) {
        Session71StructGate.Component c = new Session71StructGate.Component(); c.path = path; c.id = id(path, s); int st = ev.status(c.id); c.witness = wit.getOrDefault("S" + s, "-");
        for (String x : ev.cone(c.id)) if (g.byId.get(x).orbit) c.orbit = true;
        if (st == 0) c.code = c.orbit ? 1 : 0;
        else if (st == 1) { c.code = 2; c.tags.addAll(ev.tags(c.id)); }
        else { c.blockers = ev.blockers(c.id); TreeSet<String> labels = new TreeSet<>(); for (String b : c.blockers) { String o = g.byId.get(b).own; if (o.equals("NO_GO_SCOPED") || o.equals("UNDERDETERMINED") || o.equals("FALSIFIED")) labels.add(o); }
            if (!labels.isEmpty()) { c.code = 3; c.label = String.join("|", labels); } else c.code = 4; }
        String w = cmp.get("S" + s);
        c.comparatorCode = c.witness.equals("-") ? 0 : w == null ? 3 : w.equals(c.witness) ? 1 : 2;
        c.status = c.code == 2 ? "CONDITIONAL_ON[" + String.join(", ", c.tags) + "]" : c.code == 3 ? "NO_GO[" + c.label + "]" : Session71StructGate.CODE[c.code];
        return c;
    }
    /** Gate row from explicit witnesses and comparator (public so tests can check semantic independence with tampered witnesses / comparators). */
    public static Session71StructGate.Row evaluate(Session71TypedGraph g, Session71TypedGraph.Eval ev, String path, Map<String, String> wit, Map<String, String> cmp) {
        Session71StructGate.Row r = new Session71StructGate.Row(); r.path = path; boolean allGood = true, onlyCond = true;
        for (int s = 1; s <= 11; s++) { Session71StructGate.Component c = component(g, ev, path, s, wit, cmp); r.comps[s - 1] = c;
            boolean good = c.code <= 1 && (c.comparatorCode == 0 || c.comparatorCode == 1); if (!good) { allGood = false; r.blocking.add("S" + s); }
            if (c.code >= 3 || c.comparatorCode >= 2) onlyCond = false; }
        r.outcome = allGood ? 0 : onlyCond ? 1 : 2; return r;
    }
    public static Session71StructGate.Row row(Session71TypedGraph g, Session71TypedGraph.Eval ev, String path) { return evaluate(g, ev, path, witnesses(path), Session71StructGate.comparator()); }

    /**
     * T4471 ({@code CCDRFinitePath.struct-gate-78}). Input [path, mode] (path 1..9, mode 0 author, 1 all extensions, 2 none). Rows:
     * <pre>
     * S1..S11: [component, status code (0 NATIVE, 1 ORBIT_INVARIANT, 2 CONDITIONAL_ON, 3 NO_GO, 4 OPEN), #condition tags, #blockers, flag(orbit node in the holding cone),
     *           comparator code (0 not witnessed, 1 match, 2 mismatch, 3 witnessed but comparator entry missing), flag(NO_GO_SCOPED blocker), flag(UNDERDETERMINED blocker), flag(FALSIFIED blocker)]
     * gate:    [0, outcome (0 STRUCTURAL_SM_DERIVED, 1 STRUCTURAL_SM_CONDITIONAL, 2 BLOCKED), #blocking, #CONDITIONAL_ON, #ORBIT_INVARIANT, #NATIVE, flag(comparator available), #NO_GO, #natively witnessed components, flag(STRUCT78 tier used)]
     * </pre>
     */
    public static RationalMatrix structGate78(Rational[] in) { return Session60P1Derivation.memo("structGate78", in, () -> structGate78Impl(in)); }
    static RationalMatrix structGate78Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [path, mode]"); int p = Session63Derivation.intIn(in[0], 1, 9, "path"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = Session78TypedGraph.spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>(); String path = "P" + p;
        Session71StructGate.Row r = row(g, ev, path); int cond = 0, orb = 0, nat = 0, nogo = 0, wit = 0;
        for (int s = 0; s < 11; s++) { Session71StructGate.Component c = r.comps[s]; if (c.code == 2) cond++; if (c.code == 1) orb++; if (c.code == 0) nat++; if (c.code == 3) nogo++; if (!c.witness.equals("-")) wit++;
            boolean ns = false, ud = false, fa = false; for (String b : c.blockers) { String o = g.byId.get(b).own; ns |= o.equals("NO_GO_SCOPED"); ud |= o.equals("UNDERDETERMINED"); fa |= o.equals("FALSIFIED"); }
            out.add(Session71TypedGraph.row(s + 1, c.code, c.tags.size(), c.blockers.size(), c.orbit ? 1 : 0, c.comparatorCode, ns ? 1 : 0, ud ? 1 : 0, fa ? 1 : 0, 0)); }
        out.add(Session71TypedGraph.row(0, r.outcome, r.blocking.size(), cond, orb, nat, Session71StructGate.comparator().isEmpty() ? 0 : 1, nogo, wit, Arrays.asList(Session71TypedGraph.ACTIVE).contains(path) ? 1 : 0));
        return Session60P1Derivation.rows(out);
    }

    /** JSON fragment of the Session 78 STRUCT table (author / all-extension / no-extension states). */
    static String json(Session71TypedGraph g) {
        StringBuilder b = new StringBuilder("{\"comparator_available\": ").append(!Session71StructGate.comparator().isEmpty()).append(", \"states\": {");
        String[] st = {"author", "all_extensions", "no_extension"}; for (int m = 0; m < 3; m++) { Session71TypedGraph.Eval ev = g.eval(g.enabled(m)); b.append(m > 0 ? ", " : "").append(Session71TypedGraph.js(st[m])).append(": {");
            for (int p = 0; p < Session71TypedGraph.PATHS.length; p++) { String path = Session71TypedGraph.PATHS[p]; Session71StructGate.Row r = row(g, ev, path); b.append(p > 0 ? ", " : "").append(Session71TypedGraph.js(path)).append(": {\"outcome\": ").append(Session71TypedGraph.js(Session71StructGate.OUTCOME[r.outcome]))
                    .append(", \"blocking\": ").append(Session71TypedGraph.jl(r.blocking)).append(", \"components\": {");
                for (int s = 0; s < 11; s++) { Session71StructGate.Component c = r.comps[s]; b.append(s > 0 ? ", " : "").append("\"S").append(s + 1).append("\": {\"id\": ").append(Session71TypedGraph.js(c.id)).append(", \"status\": ").append(Session71TypedGraph.js(c.status)).append(", \"code\": ").append(c.code)
                        .append(", \"orbit\": ").append(c.orbit).append(", \"tags\": ").append(Session71TypedGraph.jl(c.tags)).append(", \"blockers\": ").append(Session71TypedGraph.jl(c.blockers))
                        .append(", \"witness\": ").append(Session71TypedGraph.js(c.witness)).append(", \"comparator\": ").append(c.comparatorCode).append("}"); }
                b.append("}}"); }
            b.append("}"); }
        return b.append("}}").toString();
    }
}
