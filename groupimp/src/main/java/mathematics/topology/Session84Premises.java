package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 84 premise classes v84 (PR-GATE-19, PR-SST-84; PR-TS-1 stricter anti-relabelling rule unchanged, AD-48 GIT studied without action functional, AD-51 adoption NOT YET).
 * <p>Earlier tables are historical and never edited: this class adds the Session 84 GIT selection principle P_KN_DEG and delegates every other premise
 * to {@link Session83Premises}. Rule (unchanged): GENERIC iff G1..G6 are all evidenced, else TARGET_SHAPED. A principle first formulated in Session 84 fails G6.
 */
public final class Session84Premises {
    private Session84Premises() {}
    static final class P { final String base, type, arg, primacy; final boolean[] g; P(String base, String type, String g, String primacy, String arg) { this.base = base; this.type = type; this.g = new boolean[6]; for (int i = 0; i < 6; i++) this.g[i] = g.charAt(i) == '1'; this.primacy = primacy; this.arg = arg; } }
    static final List<P> TABLE = new ArrayList<>(); static final Map<String, P> BY = new LinkedHashMap<>();
    static void p(String base, String type, String g, String primacy, String arg) { P x = new P(base, type, g, primacy, arg); TABLE.add(x); BY.put(base, x); }
    static {
        p("P_KN_DEG", "PREMISE", "110100", "first formulated in Session 84 (PR-A84 stream A, GIT route); CCDR v7.10 and Synthesis v3.9 contain no reduction functional (functional-search-84: 0 candidates)",
          "P_KN_DEG: the vertex star is selected by maximal normalised Hilbert-Mumford destabilisation degree DEG = mu / |lambda| among the configurations of the cone (Kempf-Ness / GIT). Uniform (G1, G2); the DEG theorem (hm-weight-84, kempf-ness-84) shows DEG-maximal = decomposable line span = A3 on U83 and over every subset (SL5) and every j >= 2 Spin(10) configuration, so it is R1-equivalent to A3: a relabelling of the target (G3, G5 fail), with no predating source (G6 fails). TARGET_SHAPED; adoption NONE (AD-51)");
    }
    public static String base(String ext) { return Session79Premises.base(ext); }
    public static boolean isNew(String ext) { return BY.containsKey(base(ext)); }
    public static String classOf(String ext) { P x = BY.get(base(ext)); return x == null ? Session83Premises.classOf(ext) : Session79Premises.classify(x.type, x.g); }
    public static String argument(String ext) { P x = BY.get(base(ext)); return x == null ? Session83Premises.argument(ext) : x.arg; }
    public static String primacy(String ext) { P x = BY.get(base(ext)); return x == null ? Session83Premises.primacy(ext) : x.primacy; }
    public static boolean provisional(String ext) { P x = BY.get(base(ext)); return x == null ? Session83Premises.provisional(ext) : false; }
    public static String features(String ext) { P x = BY.get(base(ext)); if (x == null) return Session83Premises.features(ext); StringBuilder b = new StringBuilder(); for (boolean v : x.g) b.append(v ? '1' : '0'); return b.toString(); }

    /**
     * T5476-T5478 ({@code CCDRFinitePath.premise-classes-84}). Input [mode].
     * <pre>mode 0: [#EXT (v19), #GENERIC, #TARGET_SHAPED, #CONVENTION, #AUTHOR_DEFINITION, #unclassified (0), #Session 84 premises (1), #Session 84 TARGET_SHAPED (1), #Session 83 classes changed (0), #adopted Session 84 premises (0)]
     * mode 1: per Session 84 premise: [index, class index, G1..G6]</pre>
     */
    public static RationalMatrix premiseClasses84(Rational[] in) {
        if (in.length != 1) throw MathFailure.invalid("Supply [mode]"); int mode = Session63Derivation.intIn(in[0], 0, 1, "mode");
        Session71TypedGraph g = Session84TypedGraph.spec(); List<Rational[]> out = new ArrayList<>();
        if (mode == 0) { long[] c = new long[4]; long un = 0, nNew = 0, nTs = 0, changed = 0, adopted = 0; for (String e : new TreeSet<>(g.ext)) { String k = classOf(e); if (k == null) { un++; continue; } c[Session79Premises.classIndex(k)]++;
                if (isNew(e)) { nNew++; if (k.equals("TARGET_SHAPED")) nTs++; if (!g.byId.get(e).adoption.equals("NONE")) adopted++; } else if (!Objects.equals(k, Session83Premises.classOf(e))) changed++; }
            out.add(Session71TypedGraph.row(g.ext.size(), c[0], c[1], c[2], c[3], un, nNew, nTs, changed, adopted)); }
        else for (int i = 0; i < TABLE.size(); i++) { P x = TABLE.get(i); long[] r = new long[8]; r[0] = i; r[1] = Session79Premises.classIndex(Session79Premises.classify(x.type, x.g)); for (int j = 0; j < 6; j++) r[2 + j] = x.g[j] ? 1 : 0; out.add(Session71TypedGraph.row(r)); }
        return Session60P1Derivation.rows(out);
    }
}
