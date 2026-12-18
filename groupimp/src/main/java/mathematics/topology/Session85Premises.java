package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 85 premise classes v85 (PR-GATE-20; PR-TS-1 unchanged; AD-57 adoption NOT YET). Earlier tables are historical and never edited: this class adds the
 * Session 85 carrier premise ISO_CARRIER and delegates every other premise to {@link Session84Premises}. Rule (unchanged): GENERIC iff G1..G6 all evidenced.
 */
public final class Session85Premises {
    private Session85Premises() {}
    static final class P { final String base, type, arg, primacy; final boolean[] g; P(String base, String type, String g, String primacy, String arg) { this.base = base; this.type = type; this.g = new boolean[6]; for (int i = 0; i < 6; i++) this.g[i] = g.charAt(i) == '1'; this.primacy = primacy; this.arg = arg; } }
    static final List<P> TABLE = new ArrayList<>(); static final Map<String, P> BY = new LinkedHashMap<>();
    static void p(String base, String type, String g, String primacy, String arg) { P x = new P(base, type, g, primacy, arg); TABLE.add(x); BY.put(base, x); }
    static {
        p("ISO_CARRIER", "PREMISE", "110100", "first formulated in Session 85 (T5588): the predating texts name no carrier; Session 84 used the isotypic carrier C^0(K; S+) without stating the choice",
          "ISO_CARRIER: the fermion carrier on a complex K is isotypic of type S+ (C^0(K; S+)). Native carriers of both kinds exist (iso-carrier-85: C^0(K; S+) isotypic on all ten U85-CX complexes, S+ + S- = Lambda C^5 non-isotypic), so the choice is INDEPENDENT[U85-CX] of I85. "
          + "Uniform (G1, G2); it is exactly the hypothesis making d0 = m and mbar = 0 (G3, G5 fail: a relabelling of D0_EQ_M / SPINZ4 content); no predating source (G6 fails). TARGET_SHAPED; adoption NONE (AD-57).");
    }
    public static String base(String ext) { return Session79Premises.base(ext); }
    public static boolean isNew(String ext) { return BY.containsKey(base(ext)); }
    public static String classOf(String ext) { P x = BY.get(base(ext)); return x == null ? Session84Premises.classOf(ext) : Session79Premises.classify(x.type, x.g); }
    public static String argument(String ext) { P x = BY.get(base(ext)); return x == null ? Session84Premises.argument(ext) : x.arg; }
    public static String primacy(String ext) { P x = BY.get(base(ext)); return x == null ? Session84Premises.primacy(ext) : x.primacy; }
    public static String features(String ext) { P x = BY.get(base(ext)); if (x == null) return Session84Premises.features(ext); StringBuilder b = new StringBuilder(); for (boolean v : x.g) b.append(v ? '1' : '0'); return b.toString(); }

    /** T5641 ({@code CCDRFinitePath.premise-classes-85}). Input [mode]. mode 0: [#EXT (v20), #GENERIC, #TARGET_SHAPED, #CONVENTION, #AUTHOR_DEFINITION, #unclassified, #Session 85 premises, #Session 85 TARGET_SHAPED, #Session 84 classes changed (0), #adopted Session 85 premises (0)]; mode 1: per Session 85 premise [index, class index, G1..G6]. */
    public static RationalMatrix premiseClasses85(Rational[] in) {
        if (in.length != 1) throw MathFailure.invalid("Supply [mode]"); int mode = Session63Derivation.intIn(in[0], 0, 1, "mode");
        Session71TypedGraph g = Session85TypedGraph.spec(); List<Rational[]> out = new ArrayList<>();
        if (mode == 0) { long[] c = new long[4]; long un = 0, nNew = 0, nTs = 0, changed = 0, adopted = 0; for (String e : new TreeSet<>(g.ext)) { String k = classOf(e); if (k == null) { un++; continue; } c[Session79Premises.classIndex(k)]++;
                if (isNew(e)) { nNew++; if (k.equals("TARGET_SHAPED")) nTs++; if (!g.byId.get(e).adoption.equals("NONE")) adopted++; } else if (!Objects.equals(k, Session84Premises.classOf(e))) changed++; }
            out.add(Session71TypedGraph.row(g.ext.size(), c[0], c[1], c[2], c[3], un, nNew, nTs, changed, adopted)); }
        else for (int i = 0; i < TABLE.size(); i++) { P x = TABLE.get(i); long[] r = new long[8]; r[0] = i; r[1] = Session79Premises.classIndex(Session79Premises.classify(x.type, x.g)); for (int j = 0; j < 6; j++) r[2 + j] = x.g[j] ? 1 : 0; out.add(Session71TypedGraph.row(r)); }
        return Session60P1Derivation.rows(out);
    }
}
