package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.structures.RootSystem;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 82 Block B (T5017-T5022, T5025-T5028; PR-THETA-82): exact root-data census of the single-node Z-gradings of D5, E6, E7, E8 (from the registered
 * {@link RootSystem} builder: Cartan matrix -&gt; positive roots in simple-root coordinates), the E8 Z/5 grading obtained by reducing the mark-5 node grading
 * modulo 5 (Kac coordinate 1 on that node), and the complex reflection group G16 generated exactly over Q(zeta_5) (Klein's generators of the binary icosahedral
 * group 2I and the scalar zeta_5). The degrees of G16 follow from |G| = d1 d2 and #reflections = (d1 - 1) + (d2 - 1) (Shephard-Todd), both computed.
 * Identification of G16 as the little Weyl group of the E8 Z/5 theta-representation is cited (Vinberg 1976; Benedetti-Bolognesi-Faenzi-Manivel 2025), not computed.
 */
public final class Session82Roots {
    private Session82Roots() {}

    /** dims of g_j, j = -m..m, for the Z-grading by the coefficient of simple root `node` (m = mark of the node in the highest root). */
    static int[] grading(RootSystem R, int node) { List<int[]> pos = R.positive(); int m = R.highestRoot()[node]; int[] d = new int[2 * m + 1]; d[m] += R.rank();
        for (int[] r : pos) { int c = r[node]; d[m + c]++; d[m - c]++; } return d; }
    static int[] mod(int[] d, int n) { int m = (d.length - 1) / 2; int[] o = new int[n]; for (int j = -m; j <= m; j++) o[((j % n) + n) % n] += d[m + j]; return o; }
    /** Rank of the semisimple part of g0 is rank - 1; its root count = #positive roots with zero coefficient. */
    static int node5(RootSystem R) { for (int n = 0; n < R.rank(); n++) if (R.highestRoot()[n] == 5) return n; return -1; }
    static int g0Roots(RootSystem R, int node) { int c = 0; for (int[] r : R.positive()) if (r[node] == 0) c++; return c; }

    // ---------------------------------------------------------------------------------------------------------------- Q(zeta_5)
    /** Elements a0 + a1 z + a2 z^2 + a3 z^3 with z^4 = -(1 + z + z^2 + z^3). */
    static Rational[] cz(long... a) { Rational[] o = new Rational[4]; for (int i = 0; i < 4; i++) o[i] = Rational.of(i < a.length ? a[i] : 0); return o; }
    static Rational[] zadd(Rational[] x, Rational[] y) { Rational[] o = new Rational[4]; for (int i = 0; i < 4; i++) o[i] = x[i].add(y[i]); return o; }
    static Rational[] zsub(Rational[] x, Rational[] y) { Rational[] o = new Rational[4]; for (int i = 0; i < 4; i++) o[i] = x[i].subtract(y[i]); return o; }
    static Rational[] zmul(Rational[] x, Rational[] y) { Rational[] t = new Rational[7]; Arrays.fill(t, Rational.ZERO); for (int i = 0; i < 4; i++) for (int j = 0; j < 4; j++) t[i + j] = t[i + j].add(x[i].multiply(y[j]));
        for (int d = 6; d >= 4; d--) { Rational c = t[d]; t[d] = Rational.ZERO; for (int q = 1; q <= 4; q++) t[d - q] = t[d - q].subtract(c); } return Arrays.copyOf(t, 4); }
    static Rational[] zscale(Rational[] x, Rational s) { Rational[] o = new Rational[4]; for (int i = 0; i < 4; i++) o[i] = x[i].multiply(s); return o; }
    static boolean zzero(Rational[] x) { for (Rational r : x) if (r.signum() != 0) return false; return true; }
    static Rational[] zpow(int e) { Rational[] o = cz(1); for (int i = 0; i < ((e % 5) + 5) % 5; i++) o = zmul(o, cz(0, 1)); return o; }
    static Rational[][][] mmul(Rational[][][] a, Rational[][][] b) { Rational[][][] o = new Rational[2][2][]; for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) o[i][j] = zadd(zmul(a[i][0], b[0][j]), zmul(a[i][1], b[1][j])); return o; }
    static String key(Rational[][][] g) { StringBuilder s = new StringBuilder(); for (Rational[][] r : g) for (Rational[] x : r) s.append(Arrays.toString(x)); return s.toString(); }
    static final class G16 { int order, reflections, reflOrder5, centreOrder, d1, d2; boolean degreesUnique; }
    static G16 g16() { return Session78Base.memo("s82g16", () -> { Rational[] z = cz(0, 1), s5 = zsub(zadd(zpow(1), zpow(4)), zadd(zpow(2), zpow(3))); // sqrt(5) = z + z^4 - z^2 - z^3
        need(zzero(zsub(zmul(s5, s5), cz(5))), "sqrt(5) in Q(zeta_5)"); Rational inv5 = Rational.of(1, 5); Rational[] is5 = zscale(s5, inv5); // 1/sqrt5 = sqrt5/5
        Rational[][][] S = {{zpow(3), cz(0)}, {cz(0), zpow(2)}};
        Rational[] a = zsub(zpow(1), zpow(4)), b = zsub(zpow(2), zpow(3)); Rational[][][] T = {{zmul(is5, zscale(a, Rational.of(-1))), zmul(is5, b)}, {zmul(is5, b), zmul(is5, a)}};
        Rational[][][] Z = {{z, cz(0)}, {cz(0), z}};
        Map<String, Rational[][][]> G = new LinkedHashMap<>(); Rational[][][] I = {{cz(1), cz(0)}, {cz(0), cz(1)}}; Deque<Rational[][][]> q = new ArrayDeque<>(); G.put(key(I), I); q.add(I);
        while (!q.isEmpty()) { Rational[][][] g = q.poll(); for (Rational[][][] s : new Rational[][][][]{S, T, Z}) { Rational[][][] h = mmul(g, s); if (G.putIfAbsent(key(h), h) == null) { q.add(h); need(G.size() <= 2000, "finite group"); } } }
        G16 r = new G16(); r.order = G.size();
        for (Rational[][][] g : G.values()) { Rational[][][] m = {{zsub(g[0][0], cz(1)), g[0][1]}, {g[1][0], zsub(g[1][1], cz(1))}}; boolean nonzero = !(zzero(m[0][0]) && zzero(m[0][1]) && zzero(m[1][0]) && zzero(m[1][1]));
            Rational[] det = zsub(zmul(m[0][0], m[1][1]), zmul(m[0][1], m[1][0])); if (nonzero && zzero(det)) { r.reflections++; Rational[][][] p = g; int o = 1; while (!key(p).equals(key(I))) { p = mmul(p, g); o++; } if (o == 5) r.reflOrder5++; }
            if (zzero(g[0][1]) && zzero(g[1][0]) && zzero(zsub(g[0][0], g[1][1]))) r.centreOrder++; }
        int sols = 0; for (int d1 = 2; d1 <= r.order; d1++) for (int d2 = d1; d2 <= r.order; d2++) if (d1 * d2 == r.order && (d1 - 1) + (d2 - 1) == r.reflections) { sols++; r.d1 = d1; r.d2 = d2; }
        r.degreesUnique = sols == 1; return r; }); }

    /**
     * T5017-T5022, T5025-T5028 ({@code CCDRFinitePath.root-grading-82}; PR-THETA-82). Input [mode].
     * <pre>
     * mode 0 (T5017-T5021): for each of D5, E6, E7, E8 and each simple node: 15017: [type code (5 D5, 6 E6, 7 E7, 8 E8), node, mark m, dim g_0, dim g_1, ..., dim g_m (padded), #roots of g_0, flag(g_j = g_-j for all j)]
     *        5017: [type code, dim g (45, 78, 133, 248), #positive roots, #nodes whose grading has g_0 = gl(5) + sl(k) and g_1 = 10 k (k = 1, 2, 3, 4 resp.), the first such node, mark of that node]
     * mode 1 (T5022): E8 Z/5 from the mark-5 node: [5022, node, dim g_0 (48), dims g_1..g_4 (50 each), #roots of g_0 / 2 (20 = 2 x 10: sl5 + sl5), flag(g_0 + g_5 + g_-5 = 48), flag(g_1 + g_-4 = 50)]
     * mode 2 (T5026): G16 over Q(zeta_5): [5026, order (600), #reflections (48), #reflections of order 5, order of the scalar subgroup (10), degree d1 (20), degree d2 (30), flag(degrees determined uniquely)]
     * </pre>
     */
    public static RationalMatrix rootGrading82(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("s82roots" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            if (a[0] == 0) { String[] ty = {"D", "E", "E", "E"}; int[] rk = {5, 6, 7, 8}; int[] code = {5, 6, 7, 8};
                for (int x = 0; x < 4; x++) { RootSystem R = new RootSystem(ty[x], rk[x]); int k = x + 1, match = 0, first = -1, fm = -1;
                    for (int n = 0; n < R.rank(); n++) { int[] d = grading(R, n); int m = (d.length - 1) / 2; Object[] row = new Object[3 + 7 + 2]; row[0] = code[x]; row[1] = n; row[2] = m; for (int j = 0; j <= 6; j++) row[3 + j] = j <= m ? d[m + j] : 0;
                        boolean sym = true; for (int j = 1; j <= m; j++) sym &= d[m + j] == d[m - j]; row[10] = g0Roots(R, n); row[11] = sym; t.row(15017, row);
                        boolean ok = m >= 1 && d[m] == 24 + k * k && d[m + 1] == 10 * k; if (ok) { match++; if (first < 0) { first = n; fm = m; } } }
                    t.row(5017, code[x], R.dimensionOfLieAlgebra(), R.positive().size(), match, first, fm); } }
            else if (a[0] == 1) { RootSystem R = new RootSystem("E", 8); int node = -1; for (int n = 0; n < 8; n++) if (R.highestRoot()[n] == 5) node = n; need(node >= 0, "mark-5 node");
                int[] d = grading(R, node), m5 = mod(d, 5); int z = (d.length - 1) / 2; t.row(5022, node, m5[0], m5[1], m5[2], m5[3], m5[4], g0Roots(R, node) + (int) R.positive().stream().filter(r -> r[node5(R)] == 5).count(), d[z] + d[z + 5] + d[z - 5] == 48, d[z + 1] + d[z - 4] == 50); }
            else { G16 g = g16(); t.row(5026, g.order, g.reflections, g.reflOrder5, g.centreOrder, g.d1, g.d2, g.degreesUnique); }
            return t.matrix(); });
    }
}
