package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 86 premise classes v86 (PR-GATE-21; PR-TS-1 unchanged; AD-64 adoption NOT YET). Earlier tables are historical and never edited: this class adds the three
 * Session 86 candidate premises X.NPU.P7, X.MAX_INSTABILITY.P7 and X.FSB.P7 and delegates every other premise to {@link Session85Premises}.
 * Rule (unchanged): GENERIC iff G1..G6 all evidenced; otherwise TARGET_SHAPED (default, AD-22).
 */
public final class Session86Premises {
    private Session86Premises() {}
    static final class P { final String base, type, arg, primacy; final boolean[] g; P(String base, String type, String g, String primacy, String arg) { this.base = base; this.type = type; this.g = new boolean[6]; for (int i = 0; i < 6; i++) this.g[i] = g.charAt(i) == '1'; this.primacy = primacy; this.arg = arg; } }
    static final List<P> TABLE = new ArrayList<>(); static final Map<String, P> BY = new LinkedHashMap<>();
    static void p(String base, String type, String g, String primacy, String arg) { P x = new P(base, type, g, primacy, arg); TABLE.add(x); BY.put(base, x); }
    static {
        p("NPU", "PREMISE", "111100", "first formulated in Session 86 (PR-SEL86, T5696); not stated in the predating texts (npu-text-86)",
          "NPU: every vertex star of the P7 complex has all neighbour planes N_i = L_p cap L_{y_i} equal. Proved equivalent to A3 for every r (npu-86: N_i = 0 + M(u_i)^0, M(u) determined by [u]), "
          + "so it is a relabelling of A3 (G6 fails) and selects the same star orbit type (G5 as A3). Uniform, no SM datum (G1, G2). TARGET_SHAPED; adoption NONE (AD-64 NOT YET).");
        p("MAX_INSTABILITY", "PREMISE", "111100", "first formulated in Session 86 (PR-SEL86 T3)",
          "MAX_INSTABILITY: every vertex star attains the global maximum 6/5 of DEG_G (sup over SL5 of the normalised torus min-norm rate). npu-deg-86: DEG_G = 6/5 iff the labels span one line iff NPU (exact enumeration of the 1023 Pluecker weight sums), "
          + "hence a relabelling of NPU / A3 (G5, G6 fail as for A3). TARGET_SHAPED; adoption NONE.");
        p("FSB", "PREMISE", "111110", "first formulated in Session 86 (PR-SEL86.fsb) after the native [SEL] derivation failed (anti-relabelling: G6 fails)",
          "FSB (fold-to-star bridge, both frozen readings FSB-FREE / FSB-SFRAME): a fold history h with a plane map delta such that every edge plane at x is delta(h(x)). fsb-86: FSB-FREE and FSB-SFRAME imply NPU on all 16 complexes "
          + "of U85-CX + U86-CX; NPU everywhere implies FSB-FREE; CX86-2COMP separates FSB-SFRAME from NPU. A principle, CONDITIONAL_ON_PRINCIPLE only (AD-60). TARGET_SHAPED; adoption NONE.");
    }
    public static String base(String ext) { return Session79Premises.base(ext); }
    public static boolean isNew(String ext) { return BY.containsKey(base(ext)); }
    public static String classOf(String ext) { P x = BY.get(base(ext)); return x == null ? Session85Premises.classOf(ext) : Session79Premises.classify(x.type, x.g); }
    public static String argument(String ext) { P x = BY.get(base(ext)); return x == null ? Session85Premises.argument(ext) : x.arg; }
    public static String primacy(String ext) { P x = BY.get(base(ext)); return x == null ? Session85Premises.primacy(ext) : x.primacy; }
    public static String features(String ext) { P x = BY.get(base(ext)); if (x == null) return Session85Premises.features(ext); StringBuilder b = new StringBuilder(); for (boolean v : x.g) b.append(v ? '1' : '0'); return b.toString(); }

    /** T5805 ({@code CCDRFinitePath.premise-classes-86}). Input [mode]. mode 0: [#EXT (v21), #GENERIC, #TARGET_SHAPED, #CONVENTION, #AUTHOR_DEFINITION, #unclassified, #Session 86 premises, #Session 86 TARGET_SHAPED, #Session 85 classes changed (0), #adopted Session 86 premises (0)]; mode 1: per Session 86 premise [index, class index, G1..G6]. */
    public static RationalMatrix premiseClasses86(Rational[] in) {
        if (in.length != 1) throw MathFailure.invalid("Supply [mode]"); int mode = Session63Derivation.intIn(in[0], 0, 1, "mode");
        Session71TypedGraph g = Session86TypedGraph.spec(); List<Rational[]> out = new ArrayList<>();
        if (mode == 0) { long[] c = new long[4]; long un = 0, nNew = 0, nTs = 0, changed = 0, adopted = 0; for (String e : new TreeSet<>(g.ext)) { String k = classOf(e); if (k == null) { un++; continue; } c[Session79Premises.classIndex(k)]++;
                if (isNew(e)) { nNew++; if (k.equals("TARGET_SHAPED")) nTs++; if (!g.byId.get(e).adoption.equals("NONE")) adopted++; } else if (!Objects.equals(k, Session85Premises.classOf(e))) changed++; }
            out.add(Session71TypedGraph.row(g.ext.size(), c[0], c[1], c[2], c[3], un, nNew, nTs, changed, adopted)); }
        else for (int i = 0; i < TABLE.size(); i++) { P x = TABLE.get(i); long[] r = new long[8]; r[0] = i; r[1] = Session79Premises.classIndex(Session79Premises.classify(x.type, x.g)); for (int j = 0; j < 6; j++) r[2 + j] = x.g[j] ? 1 : 0; out.add(Session71TypedGraph.row(r)); }
        return Session60P1Derivation.rows(out);
    }
}
