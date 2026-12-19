package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 90 Workstream F (T6476-T6495): the frame-free family carrier.
 *
 * <p>S89 family construction (T6476): ordered DF-WITT two-fold histories (a, b), a != b, in a frame f of L_x; target labels y(a, b). Auxiliary data: the frame f (U(5)-torsor of h-orthogonal frames)
 * and the axis labels. The relabelling group S_d acts on ordered k-histories; the carrier is the action groupoid H_{d,k} // S_d (objects: injective maps [k] -&gt; [d]; morphisms: permutations).
 * Stabilisers are retained: groupoid cardinality = sum over orbits of 1 / |Aut|.
 */
public final class Session90Family {
    private Session90Family() {}
    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }
    static List<int[]> perms(int d) { List<int[]> o = new ArrayList<>(); permRec(new int[d], new boolean[d], 0, o); return o; }
    static void permRec(int[] p, boolean[] used, int i, List<int[]> o) { if (i == p.length) { o.add(p.clone()); return; } for (int x = 0; x < p.length; x++) if (!used[x]) { used[x] = true; p[i] = x; permRec(p, used, i + 1, o); used[x] = false; } }
    static List<int[]> histories(int d, int k, boolean ordered) { List<int[]> o = new ArrayList<>(); for (int[] p : perms(d)) { int[] h = Arrays.copyOf(p, k); if (!ordered) Arrays.sort(h); boolean nw = true; for (int[] x : o) if (Arrays.equals(x, h)) nw = false; if (nw) o.add(h); } return o; }
    static int[] act(int[] g, int[] h, boolean ordered) { int[] o = new int[h.length]; for (int i = 0; i < h.length; i++) o[i] = g[h[i]]; if (!ordered) Arrays.sort(o); return o; }
    /** {#objects, #orbits, |stabiliser of the first object|, groupoid cardinality numerator, denominator}. */
    static long[] groupoid(int d, int k, boolean ordered) { List<int[]> H = histories(d, k, ordered), G = perms(d); Map<String, Integer> orbit = new HashMap<>(); int orbits = 0;
        for (int[] h : H) { String key = Arrays.toString(h); if (orbit.containsKey(key)) continue; for (int[] g : G) orbit.put(Arrays.toString(act(g, h, ordered)), orbits); orbits++; }
        Rational card = Rational.ZERO; Set<Integer> seen = new HashSet<>(); int stab0 = -1; for (int[] h : H) { int o = orbit.get(Arrays.toString(h)); if (!seen.add(o)) continue; int st = 0; for (int[] g : G) if (Arrays.equals(act(g, h, ordered), h)) st++; if (stab0 < 0) stab0 = st; card = card.add(R(1, st)); }
        return new long[]{H.size(), orbits, stab0, card.numerator().longValue(), card.denominator().longValue()}; }

    /**
     * T6476-T6495 ({@code CCDRFinitePath.family-carrier-90}). Input []. Action groupoids [6480, d, k, ordered (1) / unordered (0), #objects, #orbits, |Aut| of an object, groupoid cardinality (num, den)] for d = 3..6, k = 1..3 (k &lt; d);
     * reference d = 5, k = 2 stabiliser S_3 acting on the complementary 3 axes (the N block): [6479, multiplicity of trivial, of sign, of standard (2-dim) irreducible] from characters;
     * S89 re-run [6476, #ordered histories, #target labels, #histories per target, twisted-frame #targets, #shared]; Ext [6484, dim N, dim Q, dim Ext^1_h(Q, N), split over h, dim Ext^1_lc(Q, N), split over l_c];
     * index [6489, Fredholm family constructed (0), finite-dimensional index only (1 = INDEX_ONLY diagnostic)]; multiplicity [6491, frame-invariant integers available (#orbits, |Aut|), forced multiplicity (0 = none), three forced (0), dim N (colour block) = 3 (1/0, not a family count)];
     * verdict [6494, family code (2 = UNDERDETERMINED, diagnostic INDEX_ONLY), carrier code (1 = conditional quotient-stack carrier)].
     */
    public static RationalMatrix familyCarrier90(RationalVector v) { noArg(ints(v, "family-carrier-90 takes []"), "family-carrier-90"); return Session77Base.cached("s90fc", () -> { Session69Certificates.Table t = table();
        for (int d = 3; d <= 6; d++) for (int k = 1; k <= 3 && k < d; k++) for (int ord = 1; ord >= 0; ord--) { long[] g = groupoid(d, k, ord == 1); t.row(6480, d, k, ord, g[0], g[1], g[2], R(g[3], g[4])); }
        // stabiliser of the history (0, 1) in S_5 permutes {2, 3, 4}: character of the permutation representation, inner products with the irreducibles of S_3
        List<int[]> S5 = perms(5); int[] h = {0, 1}; long[] chi = new long[3]; long[] size = new long[3]; for (int[] g : S5) { if (!Arrays.equals(act(g, h, true), h)) continue; int fixed = 0, cyc = 0; for (int x = 2; x < 5; x++) if (g[x] == x) fixed++;
            int cls = fixed == 3 ? 0 : fixed == 1 ? 1 : 2; size[cls]++; chi[cls] = fixed; }
        long[][] irr = {{1, 1, 1}, {1, -1, 1}, {2, 0, -1}}; long order = size[0] + size[1] + size[2]; long[] mult = new long[3]; for (int i = 0; i < 3; i++) { long s = 0; for (int c = 0; c < 3; c++) s += size[c] * chi[c] * irr[i][c]; mult[i] = s / order; need(s % order == 0, "character inner product integral"); }
        t.row(6479, mult[0], mult[1], mult[2]);
        RationalMatrix fh = Session89Fields.famHistory89(Session89Local.EMPTY), ce = Session89Fields.famCext89(Session89Local.EMPTY); int at = 0;
        t.row(6476, Session89Cascade.last(fh, 6315, 1), Session89Cascade.last(fh, 6315, 2), Session89Cascade.last(fh, 6315, 3), Session89Cascade.last(fh, 16316, 1), Session89Cascade.last(fh, 16316, 2));
        t.row(6484, Session89Cascade.last(ce, 6311, 1), Session89Cascade.last(ce, 6311, 2), Session89Cascade.last(ce, 6311, 3), Session89Cascade.last(ce, 6311, 4), Session89Cascade.last(ce, 6311, 5), Session89Cascade.last(ce, 6311, 6));
        long[] ref = groupoid(5, 2, true); t.row(6489, 0, 1); t.row(6491, ref[1], ref[2], 0, 0, Session89Cascade.last(ce, 6311, 1) == 3 ? 1 : 0); t.row(6494, 2, 1); return t.matrix(); }); }
}
