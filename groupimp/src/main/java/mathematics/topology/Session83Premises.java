package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 83 premise classes v83 (PR-GATE-18, PR-LEDGER-83; PR-TS-1 rules unchanged, AD-41 dictionary premise, AD-45 adoption NOT YET).
 * <p>Earlier tables are historical and never edited: this class adds the two Session 83 premises of the cascade-history route and delegates every other premise
 * to {@link Session82Premises}. Rule (unchanged): GENERIC iff G1..G6 are all evidenced, else TARGET_SHAPED. A principle first formulated in Session 83 fails G6.
 */
public final class Session83Premises {
    private Session83Premises() {}
    static final class P { final String base, type, arg, primacy; final boolean[] g; P(String base, String type, String g, String primacy, String arg) { this.base = base; this.type = type; this.g = new boolean[6]; for (int i = 0; i < 6; i++) this.g[i] = g.charAt(i) == '1'; this.primacy = primacy; this.arg = arg; } }
    static final List<P> TABLE = new ArrayList<>(); static final Map<String, P> BY = new LinkedHashMap<>();
    static void p(String base, String type, String g, String primacy, String arg) { P x = new P(base, type, g, primacy, arg); TABLE.add(x); BY.put(base, x); }
    static {
        p("D_FOLD", "PREMISE", "110100", "first formulated in Session 83 (PR-CHR-83); CCDR v7.10 section 3.7.1 defines fold addresses (n_k, eps_k) as physical frame directions but states no map to A0 (dictionary-search-83)",
          "D_FOLD: a canonical Spin(10)-equivariant map sending the fold addresses (n_k, eps_k) of the cascade to non-isotropic vectors of A0 (two folds = one A1 step N(m) M(n) p). Uniform (G1, G2) but chosen because it converts the cascade history into the fold-plane theorem (G3 fails as it is formulated for the SM route, G5 fails: with H_UNIQUE it entails A3), no predating source (G6)");
        p("H_UNIQUE", "PREMISE", "110100", "first formulated in Session 83 (PR-CHR-83); CCDR v7.10 section 1.2 allows different cascade histories in different patches",
          "H_UNIQUE: every A1 step at one locality uses the last two folds of the unique cascade history of that locality (one fold plane per vertex). With D_FOLD it entails A3 (fold-pair-83 mode 1); two patches with different fold planes meeting at a vertex violate A3 (fold-pair-83 mode 3), so it is new content beyond the texts (G5, G6 fail)");
    }
    public static String base(String ext) { return Session79Premises.base(ext); }
    public static boolean isNew(String ext) { return BY.containsKey(base(ext)); }
    public static String classOf(String ext) { P x = BY.get(base(ext)); return x == null ? Session82Premises.classOf(ext) : Session79Premises.classify(x.type, x.g); }
    public static String argument(String ext) { P x = BY.get(base(ext)); return x == null ? Session82Premises.argument(ext) : x.arg; }
    public static String primacy(String ext) { P x = BY.get(base(ext)); return x == null ? Session82Premises.primacy(ext) : x.primacy; }
    public static boolean provisional(String ext) { P x = BY.get(base(ext)); return x == null ? Session82Premises.provisional(ext) : false; }
    public static String features(String ext) { P x = BY.get(base(ext)); if (x == null) return Session82Premises.features(ext); StringBuilder b = new StringBuilder(); for (boolean v : x.g) b.append(v ? '1' : '0'); return b.toString(); }

    /**
     * T5301-T5303 ({@code CCDRFinitePath.premise-classes-83}). Input [mode].
     * <pre>mode 0: [#EXT (v18), #GENERIC, #TARGET_SHAPED, #CONVENTION, #AUTHOR_DEFINITION, #unclassified (0), #Session 83 premises (2), #Session 83 TARGET_SHAPED (2), #Session 82 classes changed (0), #adopted Session 83 premises (0)]
     * mode 1: per Session 83 premise: [index, class index, G1..G6]</pre>
     */
    public static RationalMatrix premiseClasses83(Rational[] in) {
        if (in.length != 1) throw MathFailure.invalid("Supply [mode]"); int mode = Session63Derivation.intIn(in[0], 0, 1, "mode");
        Session71TypedGraph g = Session83TypedGraph.spec(); List<Rational[]> out = new ArrayList<>();
        if (mode == 0) { long[] c = new long[4]; long un = 0, nNew = 0, nTs = 0, changed = 0, adopted = 0; for (String e : new TreeSet<>(g.ext)) { String k = classOf(e); if (k == null) { un++; continue; } c[Session79Premises.classIndex(k)]++;
                if (isNew(e)) { nNew++; if (k.equals("TARGET_SHAPED")) nTs++; if (!g.byId.get(e).adoption.equals("NONE")) adopted++; } else if (!Objects.equals(k, Session82Premises.classOf(e))) changed++; }
            out.add(Session71TypedGraph.row(g.ext.size(), c[0], c[1], c[2], c[3], un, nNew, nTs, changed, adopted)); }
        else for (int i = 0; i < TABLE.size(); i++) { P x = TABLE.get(i); long[] r = new long[8]; r[0] = i; r[1] = Session79Premises.classIndex(Session79Premises.classify(x.type, x.g)); for (int j = 0; j < 6; j++) r[2 + j] = x.g[j] ? 1 : 0; out.add(Session71TypedGraph.row(r)); }
        return Session60P1Derivation.rows(out);
    }
}
