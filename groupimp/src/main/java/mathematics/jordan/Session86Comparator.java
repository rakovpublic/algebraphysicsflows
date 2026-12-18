package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 86 SM comparator (T5802; PR-PMT86 comparator). Separate and read-only: it reads the frozen sm-flow-86 tables through {@link Session86Flow#table(int)}
 * (unmodifiable) and holds the only copy of the textbook one-generation table, versioned and hashed here. It has no write path into flow or graph nodes; it may report mismatch.
 * The export writes the flow outputs and their SHA-256 hashes first (committed as S86-RESULTS) and runs this comparator afterwards, re-checking the hashes.
 */
public final class Session86Comparator {
    private Session86Comparator() {}
    /** Textbook SM one-generation table (version SM-1GEN-v1): name, SU(3) dimension, SU(2) dimension, 6Y. Comparator-internal only. */
    static final String VERSION = "SM-1GEN-v1";
    static final Object[][] TARGET = {{"Q", 3, 2, 1}, {"u^c", 3, 1, -4}, {"d^c", 3, 1, 2}, {"L", 1, 2, -3}, {"e^c", 1, 1, 6}, {"nu^c", 1, 1, 0}};
    static final String[][] YUKAWA = {{"Q", "u^c"}, {"Q", "d^c"}, {"L", "e^c"}, {"L", "nu^c"}};
    static long targetSha() { StringBuilder b = new StringBuilder(VERSION); for (Object[] r : TARGET) b.append(";").append(Arrays.toString(r)); for (String[] y : YUKAWA) b.append(";Y").append(Arrays.toString(y)); return sha48(b.toString()); }
    static List<Object[]> rows(List<Object[]> t, int tag) { List<Object[]> o = new ArrayList<>(); for (Object[] r : t) if (((Number) r[0]).intValue() == tag) o.add(r); return o; }
    static int I(Object o) { return ((Number) o).intValue(); }
    static String key(int c, int w, int y) { return c + "," + w + "," + y; }

    /**
     * T5802 ({@code CCDRFinitePath.sm-comparator-86}). Input []. Rows: [5802, output o, verdict (1 MATCH, 0 MISMATCH, 2 NOT_DERIVED_IN_FLOW)] for o = 0..7;
     * [15802, target table sha48, flow hashes re-verified (1), comparator writes into flow (0)]; [25802, #SM Yukawa pairs found, #structural couplings allowed in the flow beyond them].
     */
    public static RationalMatrix smComparator86(RationalVector v) { noArg(ints(v, "sm-comparator-86 takes []"), "sm-comparator-86"); Session69Certificates.Table t = table();
        String[] before = Session86Flow.outputHashes();
        // ideals of the flow labelled by their dimension (comparator-side dictionary: the 8-dimensional ideal acts as colour, the 3-dimensional one as weak)
        List<Object[]> g = Session86Flow.out(0); List<Integer> idealDims = new ArrayList<>(); for (Object[] r : rows(g, 15806)) idealDims.add(I(r[1])); Object[] gh = rows(g, 5806).get(0);
        int colour = idealDims.indexOf(8), weak = idealDims.indexOf(3);
        boolean m0 = idealDims.size() == 2 && colour >= 0 && weak >= 0 && I(gh[3]) == 1 && I(rows(g, 25806).get(0)[1]) == 1;
        // sector labels (c, w, y) from the flow
        List<Object[]> sec = rows(Session86Flow.out(1), 15807), dt = rows(Session86Flow.out(6), 15812); int m = sec.size(); int[] c = new int[m], w = new int[m], y = new int[m];
        for (int i = 0; i < m; i++) { c[i] = 1; w[i] = 1; y[i] = I(sec.get(i)[5]); } for (Object[] r : dt) { int i = I(r[1]), k = I(r[2]); if (k == colour) c[i] = I(r[3]); if (k == weak) w[i] = I(r[3]); }
        List<String> target = new ArrayList<>(); for (Object[] r : TARGET) target.add(key(I(r[1]), I(r[2]), I(r[3]))); Collections.sort(target);
        int sign = 0; String[] name = new String[m];
        for (int s : new int[]{1, -1}) { List<String> fl = new ArrayList<>(); for (int i = 0; i < m; i++) fl.add(key(c[i], w[i], s * y[i])); Collections.sort(fl); if (fl.equals(target)) { sign = s; break; } }
        if (sign != 0) for (int i = 0; i < m; i++) for (Object[] r : TARGET) if (key(I(r[1]), I(r[2]), I(r[3])).equals(key(c[i], w[i], sign * y[i]))) name[i] = (String) r[0];
        boolean m1 = m0 && sign != 0;
        Object[] ch = rows(Session86Flow.out(2), 5808).get(0); boolean m2 = I(ch[5]) == 1; // SM: W chiral (no sector conjugate within W)
        Object[] sc = rows(Session86Flow.out(3), 5809).get(0); List<Integer> dims = new ArrayList<>(); for (Object[] r : rows(Session86Flow.out(3), 15809)) dims.add(I(r[2])); Collections.sort(dims);
        List<Integer> tdims = new ArrayList<>(); for (Object[] r : TARGET) tdims.add(I(r[1]) * I(r[2])); Collections.sort(tdims); boolean m3 = I(sc[1]) == TARGET.length && I(sc[2]) == 1 && dims.equals(tdims);
        Object[] fam = rows(Session86Flow.out(4), 5810).get(0); int v4 = I(fam[2]) == 0 ? 0 : 2; // native family multiplicity: [FAM] terminal NO_GO -> not derived in the flow
        int found = 0, extra = 0; List<Object[]> yk = rows(Session86Flow.out(5), 15811);
        if (sign != 0) { for (String[] p : YUKAWA) { boolean ok = false; for (Object[] r : yk) { int s = I(r[1]), tt = I(r[2]), u = I(r[3]); boolean pair = (p[0].equals(name[s]) && p[1].equals(name[tt])) || (p[0].equals(name[tt]) && p[1].equals(name[s])); if (pair && "L".equals(name[u])) ok = true; } if (ok) found++; }
            extra = yk.size() - found; }
        boolean m5 = sign != 0 && found == YUKAWA.length; boolean m6 = m1; // doublet / triplet labels are part of the sector-label match
        List<Object[]> an = Session86Flow.out(7); boolean zero = !an.isEmpty(); for (Object[] r : an) for (int j = 1; j < r.length; j++) { if (I(r[0]) == 15813 && j == 1) continue; Object x = r[j]; if (x instanceof Rational ? ((Rational) x).signum() != 0 : ((Number) x).longValue() != 0) zero = false; }
        int[] verdict = {m0 ? 1 : 0, m1 ? 1 : 0, m2 ? 1 : 0, m3 ? 1 : 0, v4, m5 ? 1 : 0, m6 ? 1 : 0, zero ? 1 : 0};
        for (int o = 0; o < 8; o++) t.row(5802, o, verdict[o]);
        t.row(15802, targetSha(), Arrays.equals(before, Session86Flow.outputHashes()) ? 1 : 0, 0); t.row(25802, found, extra); return t.matrix(); }
}
