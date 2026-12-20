package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 96 Block H (T7531-T7550): E8 Vinberg supports of the inner Z5 grading (S94 construction) at sizes 1-8 by two independent Java implementations, plus exact carrier-candidate tests on orbit representatives.
 * Algorithm A ({@code e8-support-enumerate}): S95 layered enumeration (sorted index lists, exact rational rank) with W_0 orbits by union-find over all 40 grade-0 root reflections.
 * Algorithm B ({@code e8-support-independent}): depth-first search over 64-bit masks of the 50 grade-1 roots, fraction-free integer rank, W_0 orbits by breadth-first search over the 8 simple reflections of a positive
 * system of the grade-0 roots chosen by a generic integer functional. Budget (prompt T7532): 900 s, 4 GiB, 10^6 stored supports per size; the wall time is reported by the telemetry tool, never in a row.
 * Carrier tests ({@code e8-vinberg-carrier}): pi-system (pairwise non-positive inner products), Cartan matrix, component types, the characteristic coweight h = sum c_i alpha_i^vee with C c = 2 (1, .., 1), integrality of beta(h)
 * on all 240 roots, positivity of c. Completeness and local flatness of the carrier algebra are NOT implemented, so classification remains SUPPORT_ENUMERATED and E8_CARRIER_UNDERDETERMINED.
 */
public final class Session96E8 {
    private Session96E8() {}
    static Session69Certificates.Table table() { return Session85Base.table(); }
    /** Prompt T7532 budget: stored supports per size, memory (GiB), wall seconds. */
    static final int BUDGET_SUPPORTS = 1000000, BUDGET_GIB = 4, BUDGET_SECONDS = 900, MAX_SIZE = 8;
    /** Classification status codes (T7540). */
    static final int SUPPORT_ENUMERATED = 1, CARRIER_CLASSIFIED = 2, E8_CARRIER_UNDERDETERMINED = 3;
    /** Carrier ingredients implemented: pi-system, Cartan type, coweight, integrality, positivity = 1; completeness, local flatness = 0. */
    static final boolean COMPLETENESS_IMPLEMENTED = false, LOCAL_FLATNESS_IMPLEMENTED = false;

    static final class Data { List<Integer> g0 = new ArrayList<>(), g1 = new ArrayList<>(); int[][] act; boolean[][] ok; }
    static Data DATA;
    static synchronized Data data() { if (DATA != null) return DATA; Session94Strat.E8 e = Session94Strat.e8(); Data d = new Data();
        for (int k = 0; k < 240; k++) { int gr = e.grade[8 + k]; if (gr == 0) d.g0.add(k); if (gr == 1) d.g1.add(k); }
        Map<Integer, Integer> pos = new HashMap<>(); for (int j = 0; j < d.g1.size(); j++) pos.put(d.g1.get(j), j); int m = d.g1.size();
        d.act = new int[d.g0.size()][m]; for (int a = 0; a < d.g0.size(); a++) for (int j = 0; j < m; j++) { int[] im = Session95Terminal.refl(e.roots.get(d.g1.get(j)), e.roots.get(d.g0.get(a))); Integer k = e.index.get(Arrays.toString(im)); Session85Base.need(k != null && pos.containsKey(k), "W_0 preserves g_1"); d.act[a][j] = pos.get(k); }
        d.ok = new boolean[m][m]; for (int x = 0; x < m; x++) for (int y = 0; y < m; y++) { int[] df = new int[8]; for (int k = 0; k < 8; k++) df[k] = e.roots.get(d.g1.get(x))[k] - e.roots.get(d.g1.get(y))[k]; d.ok[x][y] = x != y && !e.index.containsKey(Arrays.toString(df)); }
        DATA = d; return d; }
    static int[] root(Data d, int x) { return Session94Strat.e8().roots.get(d.g1.get(x)); }

    // ------------------------------------------------------------------ algorithm A
    static final class Layer { int size, count, orbits; boolean withinBudget; List<List<Integer>> reps = new ArrayList<>(); }
    static List<Layer> A;
    static synchronized List<Layer> algA() { if (A != null) return A; Data d = data(); int m = d.g1.size(); List<Layer> out = new ArrayList<>();
        List<List<Integer>> layer = new ArrayList<>(); for (int x = 0; x < m; x++) layer.add(Collections.singletonList(x));
        for (int s = 1; s <= MAX_SIZE && !layer.isEmpty(); s++) { Map<String, Integer> idx = new HashMap<>(); List<List<Integer>> keep = new ArrayList<>();
            for (List<Integer> S : layer) { List<int[]> vs = new ArrayList<>(); for (int x : S) vs.add(root(d, x)); if (Session95Terminal.rank(vs) == S.size()) { idx.put(S.toString(), keep.size()); keep.add(S); } }
            int[] par = new int[keep.size()]; for (int j = 0; j < par.length; j++) par[j] = j;
            for (int j = 0; j < keep.size(); j++) for (int[] g : d.act) { List<Integer> im = new ArrayList<>(); for (int x : keep.get(j)) im.add(g[x]); Collections.sort(im); Integer k = idx.get(im.toString()); Session85Base.need(k != null, "W_0 preserves supports"); Session95Terminal.union(par, j, k); }
            Layer L = new Layer(); L.size = s; L.count = keep.size(); L.withinBudget = keep.size() <= BUDGET_SUPPORTS; for (int j = 0; j < par.length; j++) if (Session95Terminal.find(par, j) == j) { L.orbits++; L.reps.add(keep.get(j)); } out.add(L);
            List<List<Integer>> next = new ArrayList<>(); if (s < MAX_SIZE) for (List<Integer> S : keep) { int last = S.get(S.size() - 1); for (int y = last + 1; y < m; y++) { boolean good = true; for (int x : S) if (!d.ok[x][y] || !d.ok[y][x]) { good = false; break; } if (good) { List<Integer> N = new ArrayList<>(S); N.add(y); next.add(N); } } }
            layer = next; }
        A = out; return out; }

    // ------------------------------------------------------------------ algorithm B
    static final class Census { long[] count = new long[MAX_SIZE + 1]; int[] orbits = new int[MAX_SIZE + 1]; int simple; int positive; List<List<Long>> reps = new ArrayList<>(); }
    static Census B;
    static synchronized Census algB() { if (B != null) return B; Session94Strat.E8 e = Session94Strat.e8(); Data d = data(); int m = d.g1.size(); Census c = new Census();
        long[] okMask = new long[m]; for (int x = 0; x < m; x++) for (int y = 0; y < m; y++) if (d.ok[x][y] && d.ok[y][x]) okMask[x] |= 1L << y;
        // generic functional: f(v) = sum_k w_k v_k with rapidly growing integer weights (no root is orthogonal to it)
        long[] w = {1, 37, 1291, 45013, 1569007, 54700001L, 1907000003L, 66480000007L}; List<int[]> pos = new ArrayList<>();
        for (int k : d.g0) { int[] r = e.roots.get(k); long f = 0; for (int i = 0; i < 8; i++) f += w[i] * r[i]; Session85Base.need(f != 0, "generic functional"); if (f > 0) pos.add(r); }
        List<int[]> simple = new ArrayList<>(); for (int[] a : pos) { boolean dec = false; for (int[] b : pos) { int[] df = new int[8]; for (int i = 0; i < 8; i++) df[i] = a[i] - b[i]; for (int[] q : pos) if (Arrays.equals(q, df)) { dec = true; break; } if (dec) break; } if (!dec) simple.add(a); }
        c.positive = pos.size(); c.simple = simple.size();
        Map<Integer, Integer> idx = new HashMap<>(); for (int j = 0; j < m; j++) idx.put(d.g1.get(j), j); int[][] perm = new int[simple.size()][m];
        for (int s = 0; s < simple.size(); s++) for (int j = 0; j < m; j++) { int[] im = Session95Terminal.refl(root(d, j), simple.get(s)); perm[s][j] = idx.get(e.index.get(Arrays.toString(im))); }
        List<Set<Long>> bySize = new ArrayList<>(); for (int s = 0; s <= MAX_SIZE; s++) bySize.add(new HashSet<>());
        Deque<Object[]> stack = new ArrayDeque<>(); for (int x = 0; x < m; x++) stack.push(new Object[]{1L << x, okMask[x] & ~((2L << x) - 1), new long[][]{toLong(root(d, x))}});
        while (!stack.isEmpty()) { Object[] st = stack.pop(); long mask = (Long) st[0], cand = (Long) st[1]; long[][] basis = (long[][]) st[2]; int sz = Long.bitCount(mask); bySize.get(sz).add(mask); c.count[sz]++;
            if (sz == MAX_SIZE) continue; for (long cc = cand; cc != 0; cc &= cc - 1) { int y = Long.numberOfTrailingZeros(cc); long[][] nb = extend(basis, toLong(root(d, y))); if (nb == null) continue; stack.push(new Object[]{mask | (1L << y), cand & okMask[y] & ~((2L << y) - 1), nb}); } }
        for (int s = 1; s <= MAX_SIZE; s++) { Set<Long> all = bySize.get(s), seen = new HashSet<>(); List<Long> reps = new ArrayList<>(); List<Long> sorted = new ArrayList<>(all); Collections.sort(sorted);
            for (long start : sorted) { if (seen.contains(start)) continue; reps.add(start); Deque<Long> q = new ArrayDeque<>(); q.add(start); seen.add(start);
                while (!q.isEmpty()) { long x = q.poll(); for (int[] p : perm) { long y = 0; for (long b = x; b != 0; b &= b - 1) y |= 1L << p[Long.numberOfTrailingZeros(b)]; if (seen.add(y)) q.add(y); } } }
            c.orbits[s] = reps.size(); c.reps.add(reps); }
        B = c; return c; }
    static long[] toLong(int[] r) { long[] o = new long[8]; for (int i = 0; i < 8; i++) o[i] = r[i]; return o; }
    /** Fraction-free incremental echelon: returns the extended basis, or null if v is dependent on it. */
    static long[][] extend(long[][] basis, long[] v0) { long[] v = v0.clone(); for (long[] b : basis) { int p = lead(b); if (v[p] != 0) { long f = v[p], g = b[p]; for (int i = 0; i < 8; i++) v[i] = v[i] * g - f * b[i]; normalise(v); } }
        if (lead(v) < 0) return null; long[][] o = Arrays.copyOf(basis, basis.length + 1); o[basis.length] = v; return o; }
    static int lead(long[] v) { for (int i = 0; i < 8; i++) if (v[i] != 0) return i; return -1; }
    static void normalise(long[] v) { long g = 0; for (long x : v) g = gcd(g, Math.abs(x)); if (g > 1) for (int i = 0; i < 8; i++) v[i] /= g; }
    static long gcd(long a, long b) { while (b != 0) { long t = a % b; a = b; b = t; } return a; }

    /**
     * {@code CCDRFinitePath.e8-support-enumerate} (algorithm A). Input []. Jacobi/grading [7531, #Jacobi failures (e8-grading-94 row 7182), #grade-0 roots, #grade-1 roots]; budget [7532, budget seconds, budget GiB, budget supports per size,
     * all sizes within the support budget (1/0)]; census [7533, |S|, #supports, #W_0-orbits] for |S| = 1..8; total [17533, #supports, #orbits].
     */
    public static RationalMatrix enumerate(RationalVector v) { Session85Base.noArg(Session85Base.ints(v, "e8-support-enumerate takes []"), "e8-support-enumerate"); return Session77Base.cached("s96e8a", () -> { Session69Certificates.Table t = table(); Data d = data();
        RationalMatrix g94 = Session96Terminal.registered("e8-grading-94"); t.row(7531, Session96Terminal.at(g94, 7182, 2), d.g0.size(), d.g1.size());
        List<Layer> L = algA(); boolean within = true; for (Layer l : L) within &= l.withinBudget; t.row(7532, BUDGET_SECONDS, BUDGET_GIB, BUDGET_SUPPORTS, within);
        long tot = 0, orb = 0; for (Layer l : L) { t.row(7533, l.size, l.count, l.orbits); tot += l.count; orb += l.orbits; } t.row(17533, tot, orb); return t.matrix(); }); }

    /** {@code CCDRFinitePath.e8-support-independent} (algorithm B). Input []. Positive system [7534, #positive grade-0 roots, #simple reflections]; census [17534, |S|, #supports, #orbits] for |S| = 1..8; total [27534, #supports, #orbits]. */
    public static RationalMatrix independent(RationalVector v) { Session85Base.noArg(Session85Base.ints(v, "e8-support-independent takes []"), "e8-support-independent"); return Session77Base.cached("s96e8b", () -> { Session69Certificates.Table t = table(); Census c = algB();
        t.row(7534, c.positive, c.simple); long tot = 0, orb = 0; for (int s = 1; s <= MAX_SIZE; s++) { t.row(17534, s, c.count[s], c.orbits[s]); tot += c.count[s]; orb += c.orbits[s]; } t.row(27534, tot, orb); return t.matrix(); }); }

    /**
     * {@code CCDRFinitePath.e8-vinberg-carrier}. Input []. Reconciliation [7535, |S|, A count, B count, A orbits, B orbits, agree (1/0)]; all agree [17535, (1/0), #sizes]; frontier [7536, largest size with a support, S95 frontier 4];
     * carrier tests per algorithm-B orbit representative [7537, |S|, orbit number, pi-system (1/0), det Cartan, #components, component code (sum over components of 10 * rank + type: 1 A, 2 D, 3 E), coweight solved (1/0),
     * integral on 240 roots (1/0), all c_i &gt; 0 (1/0)]; summary [7538, #representatives, #pi-systems, #integral, #positive, #all three]; missing ingredients [7539, completeness implemented (1/0), local flatness implemented (1/0)];
     * status [7540, classification status code, carrier status code].
     */
    public static RationalMatrix carrier(RationalVector v) { Session85Base.noArg(Session85Base.ints(v, "e8-vinberg-carrier takes []"), "e8-vinberg-carrier"); return Session77Base.cached("s96e8c", () -> { Session69Certificates.Table t = table();
        RationalMatrix a = Session96Terminal.registered("e8-support-enumerate"), b = Session96Terminal.registered("e8-support-independent"); boolean all = true; int sizes = 0, largest = 0;
        for (int s = 1; s <= MAX_SIZE; s++) { long ca = 0, oa = 0, cb = 0, ob = 0; for (int r = 0; r < a.rows(); r++) if (Session96Terminal.atRow(a, r, 0) == 7533 && Session96Terminal.atRow(a, r, 1) == s) { ca = Session96Terminal.atRow(a, r, 2); oa = Session96Terminal.atRow(a, r, 3); }
            for (int r = 0; r < b.rows(); r++) if (Session96Terminal.atRow(b, r, 0) == 17534 && Session96Terminal.atRow(b, r, 1) == s) { cb = Session96Terminal.atRow(b, r, 2); ob = Session96Terminal.atRow(b, r, 3); }
            boolean ag = ca == cb && oa == ob; all &= ag; sizes++; if (cb > 0) largest = s; t.row(7535, s, ca, cb, oa, ob, ag); }
        t.row(17535, all, sizes); RationalMatrix s95 = Session96Terminal.registered("e8-supports-95"); t.row(7536, largest, Session96Terminal.at(s95, 7362, 1));
        Census c = algB(); Data d = data(); Session94Strat.E8 e = Session94Strat.e8(); int reps = 0, pis = 0, integ = 0, posi = 0, three = 0;
        for (int s = 1; s <= MAX_SIZE; s++) { List<Long> R = c.reps.get(s - 1); for (int o = 0; o < R.size(); o++) { long mask = R.get(o); List<int[]> S = new ArrayList<>(); for (long x = mask; x != 0; x &= x - 1) S.add(root(d, Long.numberOfTrailingZeros(x)));
                int n = S.size(); int[][] C = new int[n][n]; boolean pi = true; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { C[i][j] = Session94Strat.dot(S.get(i), S.get(j)); if (i != j && C[i][j] > 0) pi = false; }
                Rational[][] Cm = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) Cm[i][j] = Rational.of(C[i][j], 1); Rational det = Session96Base.det(Cm); int[] comp = components(C); int code = 0; for (int k : comp) code += k;
                boolean solved = det.signum() != 0; boolean integral = false, positive = false;
                if (solved) { Rational[] two = new Rational[n]; Arrays.fill(two, Rational.of(2, 1)); Rational[] cc = Session96Base.mv(Session96Base.inv(Cm), two); positive = true; for (Rational x : cc) if (x.signum() <= 0) positive = false;
                    integral = true; for (int[] beta : e.roots) { Rational h = Rational.ZERO; for (int i = 0; i < n; i++) h = h.add(cc[i].multiply(Rational.of(Session94Strat.dot(beta, S.get(i)), 1))); if (!h.denominator().equals(java.math.BigInteger.ONE)) { integral = false; break; } } }
                int orbitNo = o + 1; t.row(7537, s, orbitNo, pi, det, comp.length, code, solved, integral, positive); reps++; if (pi) pis++; if (integral) integ++; if (positive) posi++; if (pi && integral && positive) three++; } }
        t.row(7538, reps, pis, integ, posi, three); t.row(7539, COMPLETENESS_IMPLEMENTED, LOCAL_FLATNESS_IMPLEMENTED);
        int status = (COMPLETENESS_IMPLEMENTED && LOCAL_FLATNESS_IMPLEMENTED) ? CARRIER_CLASSIFIED : SUPPORT_ENUMERATED; t.row(7540, status, status == CARRIER_CLASSIFIED ? CARRIER_CLASSIFIED : E8_CARRIER_UNDERDETERMINED); return t.matrix(); }); }
    /** Connected components of a simply-laced Cartan matrix: each encoded 10 * rank + type (1 A_n, 2 D_n, 3 E_n; 0 not finite type). */
    static int[] components(int[][] C) { int n = C.length; int[] comp = new int[n]; Arrays.fill(comp, -1); int k = 0; List<Integer> codes = new ArrayList<>();
        for (int s = 0; s < n; s++) { if (comp[s] >= 0) continue; List<Integer> mem = new ArrayList<>(); Deque<Integer> q = new ArrayDeque<>(); q.add(s); comp[s] = k; while (!q.isEmpty()) { int x = q.poll(); mem.add(x); for (int y = 0; y < n; y++) if (y != x && C[x][y] != 0 && comp[y] < 0) { comp[y] = k; q.add(y); } }
            int r = mem.size(), maxDeg = 0, edges = 0; boolean simplyLaced = true; for (int x : mem) { int dg = 0; for (int y : mem) if (y != x && C[x][y] != 0) { dg++; if (C[x][y] != -1) simplyLaced = false; } maxDeg = Math.max(maxDeg, dg); edges += dg; } edges /= 2;
            int type = 0; if (simplyLaced && edges == r - 1) { if (maxDeg <= 2) type = 1; else if (maxDeg == 3) { int branch = -1; for (int x : mem) { int dg = 0; for (int y : mem) if (y != x && C[x][y] != 0) dg++; if (dg == 3) branch = x; }
                    List<Integer> arms = new ArrayList<>(); for (int y : mem) if (y != branch && C[branch][y] != 0) arms.add(armLength(C, mem, branch, y)); Collections.sort(arms); if (arms.get(0) == 1 && arms.get(1) == 1) type = 2; else if (arms.get(0) == 1 && arms.get(1) == 2 && arms.get(2) <= 4) type = 3; } }
            codes.add(10 * r + type); k++; }
        int[] o = new int[codes.size()]; for (int i = 0; i < o.length; i++) o[i] = codes.get(i); return o; }
    static int armLength(int[][] C, List<Integer> mem, int from, int start) { int len = 0, prev = from, cur = start; while (true) { len++; int nx = -1; for (int y : mem) if (y != cur && y != prev && C[cur][y] != 0) nx = y; if (nx < 0) return len; prev = cur; cur = nx; } }
}
