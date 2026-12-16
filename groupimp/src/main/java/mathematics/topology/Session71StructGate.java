package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Session 71 STRUCT gate evaluator (section 0.8, T3135, T3286). This is the <b>only</b> class allowed to read the SM comparator
 * {@code docs/audit/TASK3131_PLUS_SM_COMPARATOR.json} (static isolation check in {@code tools/session71/verify_session71.py}); no computation, selector, minimiser,
 * orbit classifier or derivation operation reads it. Component statuses:
 * <ul>
 * <li>{@code NATIVE}: the component node is DERIVED and no node of its holding support cone is orbit-flagged;</li>
 * <li>{@code ORBIT_INVARIANT}: DERIVED with an orbit-flagged node in the cone (within-orbit invariance, section 0.9; never inferred from a MICHEL node);</li>
 * <li>{@code CONDITIONAL_ON[tags]}: CONDITIONAL with the extension tags;</li>
 * <li>{@code NO_GO[NO_GO_SCOPED|UNDERDETERMINED|FALSIFIED]}: failing with at least one no-go blocker; {@code OPEN}: failing otherwise (OPEN / BLOCKED / NUMERICAL blockers).</li>
 * </ul>
 * Gate outcome: STRUCTURAL_SM_DERIVED iff all eleven components are NATIVE or ORBIT_INVARIANT and every witnessed component matches the comparator;
 * STRUCTURAL_SM_CONDITIONAL iff every defect is CONDITIONAL_ON typed extensions; otherwise BLOCKED with the blocking components.
 */
public final class Session71StructGate {
    private Session71StructGate() {}
    public static final String COMPARATOR = "docs/audit/TASK3131_PLUS_SM_COMPARATOR.json";
    public static final String[] CODE = {"NATIVE", "ORBIT_INVARIANT", "CONDITIONAL_ON", "NO_GO", "OPEN"};
    public static final String[] OUTCOME = {"STRUCTURAL_SM_DERIVED", "STRUCTURAL_SM_CONDITIONAL", "BLOCKED"};

    private static Map<String, String> comparator;
    /** Comparator witnesses (key "struct_witnesses"), located by walking up from user.dir; empty when unavailable. */
    static synchronized Map<String, String> comparator() {
        if (comparator != null) return comparator; Map<String, String> m = new TreeMap<>();
        Path d = Paths.get(System.getProperty("user.dir")).toAbsolutePath();
        for (int up = 0; d != null && up < 6; up++, d = d.getParent()) { Path f = d.resolve(COMPARATOR); if (Files.isRegularFile(f)) {
            try { String s = new String(Files.readAllBytes(f), StandardCharsets.UTF_8); int i = s.indexOf("\"struct_witnesses\""); if (i < 0) break; int j = s.indexOf('{', i), k = s.indexOf('}', j);
                Matcher mt = Pattern.compile("\"(S\\d+)\"\\s*:\\s*\"([^\"]*)\"").matcher(s.substring(j, k)); while (mt.find()) m.put(mt.group(1), mt.group(2)); }
            catch (java.io.IOException e) { throw MathFailure.undefined("comparator unreadable"); } break; } }
        comparator = m; return m;
    }

    public static final class Component { public String path, id, status, label = "-"; public int code; public TreeSet<String> tags = new TreeSet<>(); public Set<String> blockers = new TreeSet<>(); public boolean orbit; public int comparatorCode; public String witness; }
    public static final class Row { public String path; public Component[] comps = new Component[11]; public int outcome; public List<String> blocking = new ArrayList<>(); }

    static Component component(Session71TypedGraph g, Session71TypedGraph.Eval ev, String path, int s) {
        Component c = new Component(); c.path = path; c.id = path + ".STRUCT.S" + s; int st = ev.status(c.id); Session71TypedGraph.Node n = g.byId.get(c.id); c.witness = n.witness;
        for (String x : ev.cone(c.id)) if (g.byId.get(x).orbit) c.orbit = true;
        if (st == 0) c.code = c.orbit ? 1 : 0;
        else if (st == 1) { c.code = 2; c.tags.addAll(ev.tags(c.id)); }
        else { c.blockers = ev.blockers(c.id); TreeSet<String> labels = new TreeSet<>(); for (String b : c.blockers) { String o = g.byId.get(b).own; if (o.equals("NO_GO_SCOPED") || o.equals("UNDERDETERMINED") || o.equals("FALSIFIED")) labels.add(o); }
            if (!labels.isEmpty()) { c.code = 3; c.label = String.join("|", labels); } else c.code = 4; }
        Map<String, String> cmp = comparator(); String w = cmp.get("S" + s);
        c.comparatorCode = (n.witness.equals("-") || w == null) ? 0 : (w.equals(n.witness) ? 1 : 2);
        c.status = c.code == 2 ? "CONDITIONAL_ON[" + String.join(", ", c.tags) + "]" : c.code == 3 ? "NO_GO[" + c.label + "]" : CODE[c.code];
        return c;
    }
    public static Row row(Session71TypedGraph g, Session71TypedGraph.Eval ev, String path) {
        Row r = new Row(); r.path = path; boolean allGood = true, onlyCond = true;
        for (int s = 1; s <= 11; s++) { Component c = component(g, ev, path, s); r.comps[s - 1] = c; boolean good = c.code <= 1 && c.comparatorCode != 2; if (!good) { allGood = false; r.blocking.add("S" + s); } if (c.code >= 3 || c.comparatorCode == 2) onlyCond = false; }
        r.outcome = allGood ? 0 : onlyCond ? 1 : 2; return r;
    }

    /** Spontaneous-choice typing (T3158, T3165): [michel, within-orbit invariance, natively selected] for the shared chain and the P7-P9 selectors. */
    static final String[][] CHOICES = {{"SHARED.selection_chain71", "SHARED.michel71", "SHARED.selection_orbit71", "SHARED.selection_types71"},
        {"P7.L2.selector71", "-", "P7.L2.frame_orbit71", "P7.L2.tripotent_native71"}, {"P8.L2.selector71", "-", "-", "P8.L2.bd_orbits71"},
        {"P9.L2.selector71", "-", "P9.L1.f4_isotropy71", "P9.L2.tripotent_native71"}};

    /**
     * T3135, T3137, T3158, T3165, T3286 ({@code CCDRFinitePath.struct-gate-71}). Input [path, mode] (path 1..9; path 0 = choice typing; mode 0 author, 1 all extensions, 2 none). Rows for a path:
     * <pre>
     * S1..S11: [component, status code (0 NATIVE, 1 ORBIT_INVARIANT, 2 CONDITIONAL_ON, 3 NO_GO, 4 OPEN), #condition tags, #blockers, flag(orbit node in the holding cone),
     *           comparator code (0 not witnessed, 1 match, 2 mismatch), flag(NO_GO_SCOPED blocker), flag(UNDERDETERMINED blocker)]
     * gate:    [0, outcome (0 STRUCTURAL_SM_DERIVED, 1 STRUCTURAL_SM_CONDITIONAL, 2 BLOCKED), #blocking components, #CONDITIONAL_ON, #ORBIT_INVARIANT, #NATIVE, flag(comparator available), #NO_GO]
     * </pre>
     * path 0: per choice (shared chain, P7, P8, P9 selectors) [index, flag(MICHEL_CRITICAL evidence), flag(ORBIT_INVARIANT within orbit), flag(NATIVELY_SELECTED), status author, status all extensions, 0, 0].
     */
    public static RationalMatrix structGate71(Rational[] in) { return Session60P1Derivation.memo("structGate71", in, () -> structGate71Impl(in)); }
    static RationalMatrix structGate71Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [path, mode]"); int p = Session63Derivation.intIn(in[0], 0, 9, "path"), mode = Session63Derivation.intIn(in[1], 0, 2, "mode");
        Session71TypedGraph g = Session71TypedGraph.spec(); Session71TypedGraph.Eval ev = g.eval(g.enabled(mode)); List<Rational[]> out = new ArrayList<>();
        if (p == 0) { Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1));
            for (int i = 0; i < CHOICES.length; i++) { String[] c = CHOICES[i]; boolean mi = !c[1].equals("-") && a.status(c[1]) == 0, orb = !c[2].equals("-") && a.status(c[2]) == 0 && g.byId.get(c[2]).orbit, sel = a.status(c[3]) == 0;
                out.add(Session71TypedGraph.row(i, mi ? 1 : 0, orb ? 1 : 0, sel ? 1 : 0, a.status(c[0]), x.status(c[0]), 0, 0)); }
            return Session60P1Derivation.rows(out); }
        Row r = row(g, ev, "P" + p); int cond = 0, orb = 0, nat = 0, nogo = 0;
        for (int s = 0; s < 11; s++) { Component c = r.comps[s]; if (c.code == 2) cond++; if (c.code == 1) orb++; if (c.code == 0) nat++; if (c.code == 3) nogo++; boolean ns = false, ud = false; for (String b : c.blockers) { String o = g.byId.get(b).own; ns |= o.equals("NO_GO_SCOPED"); ud |= o.equals("UNDERDETERMINED"); }
            out.add(Session71TypedGraph.row(s + 1, c.code, c.tags.size(), c.blockers.size(), c.orbit ? 1 : 0, c.comparatorCode, ns ? 1 : 0, ud ? 1 : 0)); }
        out.add(Session71TypedGraph.row(0, r.outcome, r.blocking.size(), cond, orb, nat, comparator().isEmpty() ? 0 : 1, nogo));
        return Session60P1Derivation.rows(out);
    }

    /** JSON fragment of the STRUCT table for the author / all-extension states (used by the typed-graph export). */
    static String json(Session71TypedGraph g) {
        StringBuilder b = new StringBuilder("{\"comparator_available\": ").append(!comparator().isEmpty()).append(", \"states\": {");
        String[] st = {"author", "all_extensions"}; for (int m = 0; m < 2; m++) { Session71TypedGraph.Eval ev = g.eval(g.enabled(m)); b.append(m > 0 ? ", " : "").append(Session71TypedGraph.js(st[m])).append(": {");
            for (int p = 0; p < Session71TypedGraph.PATHS.length; p++) { String path = Session71TypedGraph.PATHS[p]; Row r = row(g, ev, path); b.append(p > 0 ? ", " : "").append(Session71TypedGraph.js(path)).append(": {\"outcome\": ").append(Session71TypedGraph.js(OUTCOME[r.outcome]))
                    .append(", \"blocking\": ").append(Session71TypedGraph.jl(r.blocking)).append(", \"components\": {");
                for (int s = 0; s < 11; s++) { Component c = r.comps[s]; b.append(s > 0 ? ", " : "").append("\"S").append(s + 1).append("\": {\"status\": ").append(Session71TypedGraph.js(c.status)).append(", \"code\": ").append(c.code)
                        .append(", \"orbit\": ").append(c.orbit).append(", \"tags\": ").append(Session71TypedGraph.jl(c.tags)).append(", \"blockers\": ").append(Session71TypedGraph.jl(c.blockers))
                        .append(", \"witness\": ").append(Session71TypedGraph.js(c.witness)).append(", \"comparator\": ").append(c.comparatorCode).append("}"); }
                b.append("}}"); }
            b.append("}"); }
        b.append("}, \"choices\": {"); Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1));
        for (int i = 0; i < CHOICES.length; i++) { String[] c = CHOICES[i]; b.append(i > 0 ? ", " : "").append(Session71TypedGraph.js(c[0])).append(": {\"MICHEL_CRITICAL\": ").append(!c[1].equals("-") && a.status(c[1]) == 0)
                .append(", \"ORBIT_INVARIANT\": ").append(!c[2].equals("-") && a.status(c[2]) == 0).append(", \"NATIVELY_SELECTED\": ").append(a.status(c[3]) == 0)
                .append(", \"status_author\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[a.status(c[0])])).append(", \"status_all_extensions\": ").append(Session71TypedGraph.js(Session71TypedGraph.STATUS[x.status(c[0])])).append("}"); }
        return b.append("}}").toString();
    }
}
