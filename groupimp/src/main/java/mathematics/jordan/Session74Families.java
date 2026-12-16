package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.topology.CDTSimplicialSlab;

import java.util.*;

/**
 * Session 74 Block F (T3751-T3770) family sources computable within the budget, and the Block G boundary index (T3774).
 * <ul>
 * <li>{@link #families74}: P7 Kaehler-Dirac tastes on the native slabs (W copies = sum of Betti numbers, chiral index = Euler characteristic),
 *     three decomposable lines through the selected point (pure-spinor cone of {@link Session74Cone}) and their stabilisers, and the fermionic
 *     multiplicity map (lines are bosonic selector data; W is one fermionic copy).</li>
 * <li>{@link #p1Boundary74}: relative cochain complexes C(X, A) for the four native subcomplex boundary classes of the slabs (absolute, relative bottom,
 *     relative top, relative both); the Kaehler-Dirac kernel is H^*(X, A) and the Gamma-index is chi(X, A).</li>
 * </ul>
 * Trinification, triality and the E8 Lorentz-signature search (T3754-T3759) are not implemented here (BLOCKED_WITH_EXACT_REASON in the records).
 */
public final class Session74Families {
    private Session74Families() {}
    static Rational R(long v) { return Rational.of(v); }
    private static final Map<String, RationalMatrix> CACHE = new HashMap<>();
    static synchronized RationalMatrix cached(String key, java.util.function.Supplier<RationalMatrix> f) { RationalMatrix m = CACHE.get(key); if (m == null) { m = f.get(); CACHE.put(key, m); } return m; }

    /**
     * T3751-T3753, T3764 ({@code CCDRFinitePath.families-74}). Input [route] (1 tastes, 2 three lines, 3 multiplicity map). Rows:
     * <pre>
     * route 1, 3751: [complex code (2 = S^3 x I, 3 = S^1 x I [3, 2], 1 = strip [3, 2]), sum of Betti numbers (= number of W copies in ker K_W / 16), chi (index), flag(vector-like: chi = 0), dim ker K_W]
     * route 2, 3752: [#decomposable lines through e1 in V1 found (directions), #unordered triples, #triples with pairwise q-orthogonal lines (span(e1, y1, y2, y3) totally null),
     *                 #triples not totally null, dim stab_k(e1, [y1], [y2], [y3]) for the first null triple, its intersection with g'', same two numbers for the first non-null triple (-1 if none)]
     * route 3, 3753: [#fermionic W copies on the carrier (1), #lines (3), flag(native map from bosonic lines to fermionic copies) (0), flag(three-line stabiliser contains g'') for the first null triple, for the first non-null triple]
     * </pre>
     */
    public static RationalMatrix families74(RationalVector v) {
        int route = Session69Certificates.ints(v, 1, "Supply [route]")[0]; if (route < 1 || route > 3) throw MathFailure.invalid("route 1..3");
        return cached("fam" + route, () -> {
            Session69Certificates.Table t = new Session69Certificates.Table();
            if (route == 1) { int[][] cs = {{2, 0, 0}, {3, 3, 2}, {1, 3, 2}}; for (int[] c : cs) { Session74BlockB.Cx x = Session74BlockB.complex(c[0], c[1], c[2]); int[] b = Session74BlockB.betti(x); int s = 0, chi = 0;
                    for (int k = 0; k < b.length; k++) { s += b[k]; chi += (k % 2 == 0 ? 1 : -1) * b[k]; } t.row(3751, c[0], s, chi, chi == 0, 16 * s); } return t.matrix(); }
            Session73Pairs.Frame f = Session73Pairs.frame(); List<RationalComplex[]> lines = distinctLines(Session74Cone.decomposables()); int n = lines.size(), triples = 0, nul = 0, non = 0; int[] first = null, firstNon = null;
            for (int a = 0; a < n; a++) for (int b = a + 1; b < n; b++) for (int c = b + 1; c < n; c++) { triples++; boolean z = Qi.isZero(Session74Cone.q(lines.get(a), lines.get(b))) && Qi.isZero(Session74Cone.q(lines.get(a), lines.get(c))) && Qi.isZero(Session74Cone.q(lines.get(b), lines.get(c)));
                if (z) { nul++; if (first == null) first = new int[]{a, b, c}; } else { non++; if (firstNon == null) firstNon = new int[]{a, b, c}; } }
            int[] s1 = stab3(f, lines, first), s2 = stab3(f, lines, firstNon);
            if (route == 2) t.row(3752, n, triples, nul, non, s1[0], s1[1], s2[0], s2[1]);
            else t.row(3753, 1, 3, false, s1[1] == 12 && s1[0] >= 12, s2[1] == 12 && s2[0] >= 12);
            return t.matrix(); });
    }
    static List<RationalComplex[]> distinctLines(List<RationalComplex[]> ys) { List<RationalComplex[]> o = new ArrayList<>();
        for (RationalComplex[] y : ys) { boolean dup = false; for (RationalComplex[] z : o) if (Qi.rank(Qi.columns(Arrays.asList(y, z), 16)) == 1) { dup = true; break; } if (!dup) o.add(y); } return o; }
    /** [dim stab_k(e1 exact, [y_a], [y_b], [y_c]), its intersection with g'']; [-1, -1] if no triple. */
    static int[] stab3(Session73Pairs.Frame f, List<RationalComplex[]> lines, int[] tr) { if (tr == null) return new int[]{-1, -1};
        List<RationalComplex[][]> S = Session71Lie.vectorStabiliser(f.c.k, f.e1); for (int i : tr) S = Session71Lie.lineStabiliser(S, lines.get(i));
        return new int[]{BiCayleyStandardModelChain.realRank(S), Session71Lie.intersectionDim(S, f.c.gDoublePrime)}; }

    // ------------------------------------------------------------------------------------------------ T3774 boundary classes
    /** Cells of the simplicial complex generated by tops (same enumeration as Session74BlockB.simplicial). */
    static List<List<int[]>> cells(List<int[]> tops) { int d = tops.get(0).length - 1; List<List<int[]>> cells = new ArrayList<>(); List<Set<String>> seen = new ArrayList<>();
        for (int k = 0; k <= d; k++) { cells.add(new ArrayList<>()); seen.add(new HashSet<>()); }
        for (int[] s : tops) { int[] t = s.clone(); Arrays.sort(t); int m = t.length; for (int mask = 1; mask < (1 << m); mask++) { int k = Integer.bitCount(mask) - 1; int[] c = new int[k + 1]; int p = 0; for (int i = 0; i < m; i++) if ((mask & (1 << i)) != 0) c[p++] = t[i];
            if (seen.get(k).add(Arrays.toString(c))) cells.get(k).add(c); } } return cells; }
    /** Relative Betti numbers of (X, A), A = disjoint union of the slice subcomplexes (cells inside one slice) for the slices in the excluded set. */
    static int[] relativeBetti(List<int[]> tops, int[] time, Set<Integer> excluded) { List<List<int[]>> all = cells(tops); int d = all.size() - 1; List<List<int[]>> keep = new ArrayList<>(); List<Map<String, Integer>> idx = new ArrayList<>();
        for (int k = 0; k <= d; k++) { List<int[]> l = new ArrayList<>(); Map<String, Integer> m = new HashMap<>(); for (int[] c : all.get(k)) { boolean inA = excluded.contains(time[c[0]]); for (int x : c) inA &= time[x] == time[c[0]]; if (!inA) { m.put(Arrays.toString(c), l.size()); l.add(c); } } keep.add(l); idx.add(m); }
        int[] r = new int[d + 2];
        for (int k = 1; k <= d; k++) { int[][] b = new int[keep.get(k - 1).size()][keep.get(k).size()]; for (int j = 0; j < keep.get(k).size(); j++) { int[] c = keep.get(k).get(j);
                for (int i = 0; i <= k; i++) { int[] g = new int[k]; int p = 0; for (int a = 0; a <= k; a++) if (a != i) g[p++] = c[a]; Integer row = idx.get(k - 1).get(Arrays.toString(g)); if (row != null) b[row][j] += (i % 2 == 0) ? 1 : -1; } }
            r[k] = Session74BlockB.rankInt(b); }
        int[] betti = new int[d + 1]; for (int k = 0; k <= d; k++) betti[k] = keep.get(k).size() - r[k] - r[k + 1]; return betti; }
    /**
     * T3774 ({@code CCDRFinitePath.p1-boundary-74}). Input [slab] (1 = S^3 x I native P1 slab, 2 = S^1 x I [3, 2], 3 = S^1 x I [4, 3]). Boundary classes 0 absolute,
     * 1 relative to the bottom slice, 2 relative to the top slice, 3 relative to both. Rows:
     * <pre>
     * 3774: [slab, class, relative Betti numbers b_0..b_d, sum (dim ker of the relative Kaehler-Dirac operator per W component), chi(X, A) (Gamma-index), flag(index 0)]
     * 3774: [slab, 9, #classes with non-zero index (0 = scoped no-go for a chiral boundary index in the native subcomplex boundary class)]
     * </pre>
     */
    public static RationalMatrix p1Boundary74(RationalVector v) {
        int slab = Session69Certificates.ints(v, 1, "Supply [slab]")[0]; if (slab < 1 || slab > 3) throw MathFailure.invalid("slab 1..3");
        return cached("bnd" + slab, () -> {
            CDTSimplicialSlab s = slab == 1 ? CDTSimplicialSlab.cdt(CDTSimplicialSlab.sphere(3), 3, 5, 2, false) : slab == 2 ? CDTSimplicialSlab.cdt(CDTSimplicialSlab.polygon(3), 1, 3, 2, false) : CDTSimplicialSlab.cdt(CDTSimplicialSlab.polygon(4), 1, 4, 3, false);
            List<int[]> tops = s.topSimplices(); int nv = 0; for (int[] x : tops) for (int y : x) nv = Math.max(nv, y + 1); int[] time = new int[nv]; int tmax = 0; for (int i = 0; i < nv; i++) { time[i] = s.timeOf(i); tmax = Math.max(tmax, time[i]); }
            Session69Certificates.Table t = new Session69Certificates.Table(); int nonzero = 0;
            for (int cls = 0; cls < 4; cls++) { Set<Integer> ex = new HashSet<>(); if (cls == 1 || cls == 3) ex.add(0); if (cls == 2 || cls == 3) ex.add(tmax);
                int[] b = relativeBetti(tops, time, ex); int sum = 0, chi = 0; for (int k = 0; k < b.length; k++) { sum += b[k]; chi += (k % 2 == 0 ? 1 : -1) * b[k]; } if (chi != 0) nonzero++;
                List<Object> r = new ArrayList<>(); r.add(slab); r.add(cls); for (int x : b) r.add(x); r.add(sum); r.add(chi); r.add(chi == 0); t.row(3774, r.toArray()); }
            t.row(3774, slab, 9, nonzero); return t.matrix(); });
    }
}
