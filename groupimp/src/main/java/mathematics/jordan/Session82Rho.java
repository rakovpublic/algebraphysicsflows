package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 82 Block B helper (T5016, T5029-T5038; PR-THETA-82): the theta-model rho of gl(5) on Lambda^2 C^5 and a GL(5)-invariant fingerprint of
 * k-dimensional subspaces U of Lambda^2 C^5, computed by one generic routine over two fields: the prime field F_p (p = 2^31 - 1, used only to screen a finite
 * search pool) and Q (exact certificate). Every fingerprint component is the dimension of a space canonically attached to U by GL(5)-equivariant linear algebra,
 * hence an orbit invariant; different fingerprints prove different orbits. Nothing about the Standard Model enters.
 * <p>Fingerprint components (exact): [0] dim stab_gl5(U); [1] dim [s,s]; [2] dim [[s,s],[s,s]]; [3] dim [s,[s,s]]; [4] dim centre(s); [5] rank of trace on s;
 * [6] dim common radical {xi : i_xi u = 0 for all u}; [7] dim support (smallest W with U in Lambda^2 W); [8] dim U^U in Lambda^4; [9] dim V^U in Lambda^3;
 * [10] dim {u in U : u ^ U = 0}; [11] dim span of the five 4x4 Pfaffians restricted to U; [12..14] Hilbert function of the restricted Pfaffian ideal in
 * degrees 2, 3, 4; [15] dim of the image of s in gl(U).
 */
final class Session82Rho {
    private Session82Rho() {}

    // ---------------------------------------------------------------------------------------------------------------- generic field
    abstract static class Fld { abstract Object z(); abstract Object of(long v); abstract Object add(Object a, Object b); abstract Object sub(Object a, Object b); abstract Object mul(Object a, Object b); abstract Object inv(Object a); abstract boolean isZ(Object a); }
    static final long P = 2147483647L;
    static final Fld FP = new Fld() {
        Object z() { return 0L; } Object of(long v) { long r = v % P; return r < 0 ? r + P : r; }
        Object add(Object a, Object b) { long r = ((Long) a + (Long) b) % P; return r; } Object sub(Object a, Object b) { long r = ((Long) a - (Long) b) % P; return r < 0 ? r + P : r; }
        Object mul(Object a, Object b) { return ((Long) a) * ((Long) b) % P; } boolean isZ(Object a) { return ((Long) a) == 0L; }
        Object inv(Object a) { long r = 1, b = (Long) a, e = P - 2; while (e > 0) { if ((e & 1) == 1) r = r * b % P; b = b * b % P; e >>= 1; } return r; } };
    static final Fld QQ = new Fld() {
        Object z() { return Rational.ZERO; } Object of(long v) { return Rational.of(v); } Object add(Object a, Object b) { return ((Rational) a).add((Rational) b); } Object sub(Object a, Object b) { return ((Rational) a).subtract((Rational) b); }
        Object mul(Object a, Object b) { return ((Rational) a).multiply((Rational) b); } Object inv(Object a) { return Rational.ONE.divide((Rational) a); } boolean isZ(Object a) { return ((Rational) a).signum() == 0; } };

    /** Row reduction in place; returns pivot columns. */
    static int[] rref(Fld f, Object[][] m, int cols) { int r = 0; int[] pc = new int[cols]; Arrays.fill(pc, -1);
        for (int c = 0; c < cols && r < m.length; c++) { int piv = -1; for (int i = r; i < m.length; i++) if (!f.isZ(m[i][c])) { piv = i; break; } if (piv < 0) continue;
            Object[] t = m[piv]; m[piv] = m[r]; m[r] = t; Object iv = f.inv(m[r][c]); for (int j = c; j < cols; j++) m[r][j] = f.mul(m[r][j], iv);
            for (int i = 0; i < m.length; i++) if (i != r && !f.isZ(m[i][c])) { Object q = m[i][c]; for (int j = c; j < cols; j++) m[i][j] = f.sub(m[i][j], f.mul(q, m[r][j])); }
            pc[c] = r; r++; }
        int[] out = new int[r]; int k = 0; for (int c = 0; c < cols; c++) if (pc[c] >= 0) out[k++] = c; return out; }
    static Object[][] copy(List<Object[]> rows) { Object[][] m = new Object[rows.size()][]; for (int i = 0; i < m.length; i++) m[i] = rows.get(i).clone(); return m; }
    static int rank(Fld f, List<Object[]> rows, int cols) { return rows.isEmpty() ? 0 : rref(f, copy(rows), cols).length; }
    static List<Object[]> kernel(Fld f, List<Object[]> rows, int cols) { List<Object[]> out = new ArrayList<>(); if (rows.isEmpty()) { for (int e = 0; e < cols; e++) out.add(unit(f, cols, e)); return out; }
        Object[][] m = copy(rows); int[] piv = rref(f, m, cols); Set<Integer> ps = new HashSet<>(); for (int c : piv) ps.add(c);
        for (int fr = 0; fr < cols; fr++) { if (ps.contains(fr)) continue; Object[] v = zeros(f, cols); v[fr] = f.of(1); for (int i = 0; i < piv.length; i++) v[piv[i]] = f.sub(f.z(), m[i][fr]); out.add(v); }
        return out; }
    static Object[] zeros(Fld f, int n) { Object[] v = new Object[n]; Arrays.fill(v, f.z()); return v; }
    static Object[] unit(Fld f, int n, int i) { Object[] v = zeros(f, n); v[i] = f.of(1); return v; }
    static Object dot(Fld f, Object[] a, Object[] b) { Object s = f.z(); for (int i = 0; i < a.length; i++) if (!f.isZ(a[i]) && !f.isZ(b[i])) s = f.add(s, f.mul(a[i], b[i])); return s; }

    // ---------------------------------------------------------------------------------------------------------------- rho on Lambda^2 C^5
    static final int[][] PAIR = new int[10][]; static final int[][] IDX = new int[5][5]; static final int[][] TRI = new int[10][];
    static { int t = 0; for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) { PAIR[t] = new int[]{i, j}; IDX[i][j] = t; IDX[j][i] = t; t++; }
        t = 0; for (int a = 0; a < 5; a++) for (int b = a + 1; b < 5; b++) for (int c = b + 1; c < 5; c++) TRI[t++] = new int[]{a, b, c}; }
    /** Integer matrix of rho(E_ab) on the basis e_i ^ e_j (i &lt; j), from rho(A)(x ^ y) = Ax ^ y + x ^ Ay. */
    static long[][] rhoInt(int a, int b) { long[][] m = new long[10][10];
        for (int t = 0; t < 10; t++) { int i = PAIR[t][0], j = PAIR[t][1]; if (i == b) put(m, a, j, t, 1); if (j == b) put(m, i, a, t, 1); } return m; }
    private static void put(long[][] m, int x, int y, int col, long s) { if (x == y) return; m[IDX[x][y]][col] += x < y ? s : -s; }
    static long[][] rhoOf(long[][] A) { long[][] m = new long[10][10]; for (int a = 0; a < 5; a++) for (int b = 0; b < 5; b++) if (A[a][b] != 0) { long[][] e = rhoInt(a, b); for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) m[i][j] += A[a][b] * e[i][j]; } return m; }
    static Object[] conv(Fld f, long[] v) { Object[] o = new Object[v.length]; for (int i = 0; i < v.length; i++) o[i] = f.of(v[i]); return o; }
    static Object[][] conv(Fld f, long[][] m) { Object[][] o = new Object[m.length][]; for (int i = 0; i < m.length; i++) o[i] = conv(f, m[i]); return o; }
    static Object[] apply(Fld f, Object[][] m, Object[] v) { Object[] o = zeros(f, m.length); for (int i = 0; i < m.length; i++) o[i] = dot(f, m[i], v); return o; }
    static Object[][] skew(Fld f, Object[] u) { Object[][] x = new Object[5][5]; for (Object[] r : x) Arrays.fill(r, f.z()); for (int t = 0; t < 10; t++) { int i = PAIR[t][0], j = PAIR[t][1]; x[i][j] = u[t]; x[j][i] = f.sub(f.z(), u[t]); } return x; }
    static Object[][] mm(Fld f, Object[][] a, Object[][] b) { int n = a.length; Object[][] o = new Object[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { Object s = f.z(); for (int k = 0; k < n; k++) if (!f.isZ(a[i][k]) && !f.isZ(b[k][j])) s = f.add(s, f.mul(a[i][k], b[k][j])); o[i][j] = s; } return o; }
    static Object[][] br(Fld f, Object[][] a, Object[][] b) { Object[][] x = mm(f, a, b), y = mm(f, b, a); for (int i = 0; i < x.length; i++) for (int j = 0; j < x.length; j++) x[i][j] = f.sub(x[i][j], y[i][j]); return x; }
    static Object[] flat(Object[][] a) { int n = a.length; Object[] o = new Object[n * n]; for (int i = 0; i < n; i++) System.arraycopy(a[i], 0, o, i * n, n); return o; }
    static List<Object[][]> basis(Fld f, List<Object[][]> ms) { List<Object[][]> o = new ArrayList<>(); List<Object[]> rows = new ArrayList<>(); for (Object[][] m : ms) { rows.add(flat(m)); if (rank(f, rows, 25) > o.size()) o.add(m); else rows.remove(rows.size() - 1); } return o; }
    static int dimSpan(Fld f, List<Object[][]> ms) { List<Object[]> rows = new ArrayList<>(); for (Object[][] m : ms) rows.add(flat(m)); return rank(f, rows, 25); }
    static int sgn(int[] a) { int s = 1; for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++) { if (a[i] == a[j]) return 0; if (a[i] > a[j]) s = -s; } return s; }
    /** u ^ w in Lambda^4 C^5, coordinate m = the omitted index. */
    static Object[] wedge22(Fld f, Object[] u, Object[] w) { Object[] o = zeros(f, 5); for (int s = 0; s < 10; s++) for (int t = 0; t < 10; t++) { if (f.isZ(u[s]) || f.isZ(w[t])) continue; int[] q = {PAIR[s][0], PAIR[s][1], PAIR[t][0], PAIR[t][1]}; int sg = sgn(q); if (sg == 0) continue;
        int miss = 10 - q[0] - q[1] - q[2] - q[3]; Object v = f.mul(u[s], w[t]); o[miss] = sg > 0 ? f.add(o[miss], v) : f.sub(o[miss], v); } return o; }
    /** e_m ^ u in Lambda^3 C^5. */
    static Object[] wedge12(Fld f, int m, Object[] u) { Object[] o = zeros(f, 10); for (int s = 0; s < 10; s++) { if (f.isZ(u[s])) continue; int[] q = {m, PAIR[s][0], PAIR[s][1]}; int sg = sgn(q); if (sg == 0) continue; int[] srt = q.clone(); Arrays.sort(srt);
        for (int t = 0; t < 10; t++) if (Arrays.equals(TRI[t], srt)) o[t] = sg > 0 ? f.add(o[t], u[s]) : f.sub(o[t], u[s]); } return o; }
    static Object pf(Fld f, Object[][] x, int a, int b, int c, int d) { return f.add(f.sub(f.mul(x[a][b], x[c][d]), f.mul(x[a][c], x[b][d])), f.mul(x[a][d], x[b][c])); }
    static final int[][] OMIT = {{1, 2, 3, 4}, {0, 2, 3, 4}, {0, 1, 3, 4}, {0, 1, 2, 4}, {0, 1, 2, 3}};

    /** Stabiliser of U in gl(5): coefficient vectors over E_ab (index 5a + b). */
    static List<Object[]> stab(Fld f, List<Object[]> U) { int k = U.size(); List<Object[]> ann = kernel(f, U, 10); if (ann.isEmpty()) { List<Object[]> all = new ArrayList<>(); for (int e = 0; e < 25; e++) all.add(unit(f, 25, e)); return all; }
        Object[][][] R = RHO(f); List<Object[]> eq = new ArrayList<>();
        for (Object[] g : ann) for (Object[] u : U) { Object[] row = new Object[25]; for (int e = 0; e < 25; e++) row[e] = dot(f, g, apply(f, R[e], u)); eq.add(row); }
        return kernel(f, eq, 25); }
    private static final Map<Fld, Object[][][]> RHOC = new IdentityHashMap<>();
    static synchronized Object[][][] RHO(Fld f) { return RHOC.computeIfAbsent(f, ff -> { Object[][][] r = new Object[25][][]; for (int a = 0; a < 5; a++) for (int b = 0; b < 5; b++) r[5 * a + b] = conv(ff, rhoInt(a, b)); return r; }); }
    static Object[][] mat(Fld f, Object[] c) { Object[][] m = new Object[5][5]; for (int e = 0; e < 25; e++) m[e / 5][e % 5] = c[e]; return m; }

    static int[] fingerprint(Fld f, List<Object[]> U) {
        int k = U.size(); if (rank(f, U, 10) != k) throw MathFailure.invalid("U must be linearly independent");
        List<Object[]> st = stab(f, U); List<Object[][]> S = new ArrayList<>(); for (Object[] c : st) S.add(mat(f, c));
        List<Object[][]> D1 = new ArrayList<>(); for (Object[][] a : S) for (Object[][] b : S) D1.add(br(f, a, b)); D1 = basis(f, D1);
        List<Object[][]> D2 = new ArrayList<>(); for (Object[][] a : D1) for (Object[][] b : D1) D2.add(br(f, a, b));
        List<Object[][]> C1 = new ArrayList<>(); for (Object[][] a : S) for (Object[][] b : D1) C1.add(br(f, a, b));
        int ns = S.size(), cen = 0; if (ns > 0) { List<Object[]> ce = new ArrayList<>(); for (int j = 0; j < ns; j++) { Object[][] fl = new Object[ns][]; for (int i = 0; i < ns; i++) fl[i] = flat(br(f, S.get(i), S.get(j))); for (int q = 0; q < 25; q++) { Object[] row = new Object[ns]; for (int i = 0; i < ns; i++) row[i] = fl[i][q]; ce.add(row); } } cen = kernel(f, ce, ns).size(); }
        List<Object[]> trs = new ArrayList<>(); for (Object[][] a : S) { Object t = f.z(); for (int i = 0; i < 5; i++) t = f.add(t, a[i][i]); trs.add(new Object[]{t}); }
        List<Object[]> stk = new ArrayList<>(); for (Object[] u : U) { Object[][] x = skew(f, u); stk.addAll(Arrays.asList(x)); }
        List<Object[]> sup = new ArrayList<>(); for (int a = 0; a < 5; a++) { Object[] row = new Object[5 * k]; for (int j = 0; j < k; j++) { Object[][] x = skew(f, U.get(j)); System.arraycopy(x[a], 0, row, 5 * j, 5); } sup.add(row); }
        List<Object[]> w4 = new ArrayList<>(); for (int i = 0; i < k; i++) for (int j = i; j < k; j++) w4.add(wedge22(f, U.get(i), U.get(j)));
        List<Object[]> w3 = new ArrayList<>(); for (int m = 0; m < 5; m++) for (Object[] u : U) w3.add(wedge12(f, m, u));
        List<Object[]> z = new ArrayList<>(); for (int j = 0; j < k; j++) { Object[][] col = new Object[k][]; for (int i = 0; i < k; i++) col[i] = wedge22(f, U.get(i), U.get(j)); for (int q = 0; q < 5; q++) { Object[] row = new Object[k]; for (int i = 0; i < k; i++) row[i] = col[i][q]; z.add(row); } }
        List<Object[]> quads = pfaffQuadrics(f, U); int nm = k * (k + 1) / 2;
        int[] h = hilbert(f, quads, k, 4);
        Object[][] Um = new Object[10][k]; for (int i = 0; i < 10; i++) for (int j = 0; j < k; j++) Um[i][j] = U.get(j)[i];
        Object[][][] R = RHO(f); List<Object[]> act = new ArrayList<>();
        for (Object[] c : st) { Object[] img = new Object[k * k]; for (int j = 0; j < k; j++) { Object[] w = zeros(f, 10); for (int e = 0; e < 25; e++) if (!f.isZ(c[e])) { Object[] y = apply(f, R[e], U.get(j)); for (int i = 0; i < 10; i++) w[i] = f.add(w[i], f.mul(c[e], y[i])); }
                Object[] co = solve(f, Um, w, k); for (int i = 0; i < k; i++) img[i * k + j] = co[i]; } act.add(img); }
        return new int[]{S.size(), D1.size(), dimSpan(f, D2), dimSpan(f, C1), cen, rank(f, trs, 1), kernel(f, stk, 5).size(), rank(f, sup, 5 * k), rank(f, w4, 5), rank(f, w3, 10), kernel(f, z, k).size(),
                rank(f, quads, nm), h[0], h[1], h[2], rank(f, act, k * k)};
    }
    /** Coefficients (monomials t_i t_j, i &lt;= j) of the five 4x4 Pfaffians restricted to U = span(u_1..u_k). */
    static List<Object[]> pfaffQuadrics(Fld f, List<Object[]> U) { int k = U.size(); List<Object[]> quads = new ArrayList<>();
        for (int[] o : OMIT) { Object[] q = new Object[k * (k + 1) / 2]; int idx = 0;
            for (int i = 0; i < k; i++) for (int j = i; j < k; j++) { Object[][] xi = skew(f, U.get(i)), xj = skew(f, U.get(j)); Object v;
                if (i == j) v = pf(f, xi, o[0], o[1], o[2], o[3]);
                else { Object[][] s = new Object[5][5]; for (int a = 0; a < 5; a++) for (int b = 0; b < 5; b++) s[a][b] = f.add(xi[a][b], xj[a][b]); v = f.sub(f.sub(pf(f, s, o[0], o[1], o[2], o[3]), pf(f, xi, o[0], o[1], o[2], o[3])), pf(f, xj, o[0], o[1], o[2], o[3])); }
                q[idx++] = v; }
            quads.add(q); }
        return quads; }
    static Object[] solve(Fld f, Object[][] Um, Object[] w, int k) { List<Object[]> rows = new ArrayList<>(); for (int i = 0; i < Um.length; i++) { Object[] r = new Object[k + 1]; System.arraycopy(Um[i], 0, r, 0, k); r[k] = w[i]; rows.add(r); }
        Object[][] m = copy(rows); int[] piv = rref(f, m, k + 1); Object[] o = zeros(f, k); for (int i = 0; i < piv.length; i++) { if (piv[i] == k) throw MathFailure.undefined("stabiliser image leaves U"); o[piv[i]] = m[i][k]; } return o; }
    static int[] hilbert(Fld f, List<Object[]> quads, int k, int maxDeg) { int[] h = new int[maxDeg - 1]; List<int[]> mon2 = monomials(k, 2);
        List<Map<String, Object>> Q = new ArrayList<>(); for (Object[] q : quads) { Map<String, Object> m = new HashMap<>(); int idx = 0; for (int i = 0; i < k; i++) for (int j = i; j < k; j++) { int[] e = new int[k]; e[i]++; e[j]++; if (!f.isZ(q[idx])) m.put(Arrays.toString(e), q[idx]); idx++; } Q.add(m); }
        for (int d = 2; d <= maxDeg; d++) { List<int[]> mons = monomials(k, d); Map<String, Integer> ix = new HashMap<>(); for (int i = 0; i < mons.size(); i++) ix.put(Arrays.toString(mons.get(i)), i);
            List<Object[]> rows = new ArrayList<>(); for (int[] m : monomials(k, d - 2)) for (Map<String, Object> q : Q) { Object[] row = zeros(f, mons.size()); for (Map.Entry<String, Object> e : q.entrySet()) { int[] qe = parse(e.getKey()); int[] s = new int[k]; for (int t = 0; t < k; t++) s[t] = qe[t] + m[t]; int j = ix.get(Arrays.toString(s)); row[j] = f.add(row[j], e.getValue()); } rows.add(row); }
            h[d - 2] = mons.size() - rank(f, rows, mons.size()); }
        return h; }
    static int[] parse(String s) { String[] p = s.replace("[", "").replace("]", "").split(","); int[] o = new int[p.length]; for (int i = 0; i < p.length; i++) o[i] = Integer.parseInt(p[i].trim()); return o; }
    static List<int[]> monomials(int vars, int deg) { List<int[]> o = new ArrayList<>(); mono(new int[vars], 0, deg, o); return o; }
    private static void mono(int[] e, int i, int left, List<int[]> o) { if (e.length == 0) { if (left == 0) o.add(e.clone()); return; } if (i == e.length - 1) { e[i] = left; o.add(e.clone()); return; } for (int k = left; k >= 0; k--) { e[i] = k; mono(e, i + 1, left - k, o); } }

    // ---------------------------------------------------------------------------------------------------------------- search pool
    /** Declared finite pool: the 10 coordinate bivectors e_ij and the 45 sums of two distinct coordinate bivectors (integer vectors). */
    static List<long[]> pool() { List<long[]> P0 = new ArrayList<>(); for (int t = 0; t < 10; t++) { long[] v = new long[10]; v[t] = 1; P0.add(v); }
        for (int s = 0; s < 10; s++) for (int t = s + 1; t < 10; t++) { long[] v = new long[10]; v[s] = 1; v[t] = 1; P0.add(v); } return P0; }
    static List<Object[]> subspace(Fld f, int[] idx) { List<long[]> P0 = pool(); List<Object[]> U = new ArrayList<>(); for (int i : idx) U.add(conv(f, P0.get(i))); return U; }
    /** Exhaustive search over all k-subsets of the pool (F_p screening): fingerprint -&gt; first index tuple (lexicographic). Returns also the number of independent subsets. */
    static Map<String, int[]> search(int k, long[] count) { List<long[]> P0 = pool(); Map<String, int[]> cls = new TreeMap<>(); int[] c = new int[k]; for (int i = 0; i < k; i++) c[i] = i; long n = 0;
        while (true) { List<long[]> U = new ArrayList<>(); for (int i : c) U.add(P0.get(i));
            if (FastP.rank(U.toArray(new long[0][]), 10) == k) { n++; String key = Arrays.toString(FastP.fp(U)); cls.putIfAbsent(key, c.clone()); }
            int i = k - 1; while (i >= 0 && c[i] == P0.size() - k + i) i--; if (i < 0) break; c[i]++; for (int j = i + 1; j < k; j++) c[j] = c[j - 1] + 1; }
        if (count != null) count[0] = n; return cls; }
    /** Orthogonal complement in Lambda^2 C^5 for the coefficient pairing sum_{i&lt;j} u_ij w_ij (rho(A)* = rho(A^T)). */
    static List<Object[]> perp(Fld f, List<Object[]> U) { return kernel(f, U, 10); }
    static BigInteger lcmDen(Rational[] v) { BigInteger l = BigInteger.ONE; for (Rational r : v) l = l.divide(l.gcd(r.denominator())).multiply(r.denominator()); return l; }

    /** Primitive-long F_p engine (identical fingerprint layout to {@link #fingerprint}); used only to screen the search pool fast. */
    static final class FastP {
        private FastP() {}
        static final long P = Session82Rho.P;
        static long md(long a) { a %= P; return a < 0 ? a + P : a; }
        static long inv(long a) { long r = 1, b = md(a), e = P - 2; while (e > 0) { if ((e & 1) == 1) r = r * b % P; b = b * b % P; e >>= 1; } return r; }
        static int[][] PAIR = new int[10][]; static int[][] IDX = new int[5][5];
        static { int t = 0; for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) { PAIR[t] = new int[]{i, j}; IDX[i][j] = t; IDX[j][i] = t; t++; } }
        // rho(E_ab) on Lambda^2: e_i^e_j -> (E e_i)^e_j + e_i^(E e_j); E_ab e_b = e_a
        static long[][][] RHO = new long[25][10][10];
        static { for (int a = 0; a < 5; a++) for (int b = 0; b < 5; b++) { long[][] m = RHO[a * 5 + b];
            for (int t = 0; t < 10; t++) { int i = PAIR[t][0], j = PAIR[t][1];
                if (i == b) add(m, a, j, t, 1); if (j == b) add(m, i, a, t, 1); } } }
        static void add(long[][] m, int x, int y, int col, long s) { if (x == y) return; int sg = x < y ? 1 : -1; m[IDX[x][y]][col] = md(m[IDX[x][y]][col] + sg * s); }
        static int rank(long[][] a, int cols) { long[][] m = new long[a.length][]; for (int i = 0; i < a.length; i++) m[i] = a[i].clone(); int r = 0;
            for (int c = 0; c < cols && r < m.length; c++) { int piv = -1; for (int i = r; i < m.length; i++) if (m[i][c] != 0) { piv = i; break; } if (piv < 0) continue;
                long[] tmp = m[piv]; m[piv] = m[r]; m[r] = tmp; long iv = inv(m[r][c]); for (int j = c; j < cols; j++) m[r][j] = m[r][j] * iv % P;
                for (int i = 0; i < m.length; i++) if (i != r && m[i][c] != 0) { long f = m[i][c]; for (int j = c; j < cols; j++) m[i][j] = md(m[i][j] - f * m[r][j]); } r++; }
            return r; }
        static List<long[]> kernel(long[][] a, int cols) { long[][] m = new long[a.length][]; for (int i = 0; i < a.length; i++) m[i] = a[i].clone(); int r = 0; int[] pc = new int[cols]; Arrays.fill(pc, -1);
            for (int c = 0; c < cols && r < m.length; c++) { int piv = -1; for (int i = r; i < m.length; i++) if (m[i][c] != 0) { piv = i; break; } if (piv < 0) continue;
                long[] tmp = m[piv]; m[piv] = m[r]; m[r] = tmp; long iv = inv(m[r][c]); for (int j = c; j < cols; j++) m[r][j] = m[r][j] * iv % P;
                for (int i = 0; i < m.length; i++) if (i != r && m[i][c] != 0) { long f = m[i][c]; for (int j = c; j < cols; j++) m[i][j] = md(m[i][j] - f * m[r][j]); } pc[c] = r; r++; }
            List<long[]> out = new ArrayList<>(); for (int f = 0; f < cols; f++) { if (pc[f] >= 0) continue; long[] v = new long[cols]; v[f] = 1; for (int c = 0; c < cols; c++) if (pc[c] >= 0) v[c] = md(-m[pc[c]][f]); out.add(v); }
            return out; }
        static long[] apply(long[][] m, long[] v) { long[] o = new long[m.length]; for (int i = 0; i < m.length; i++) { long s = 0; for (int j = 0; j < v.length; j++) if (m[i][j] != 0 && v[j] != 0) s = (s + m[i][j] * v[j]) % P; o[i] = s; } return o; }
        static long[][] skew(long[] u) { long[][] x = new long[5][5]; for (int t = 0; t < 10; t++) { int i = PAIR[t][0], j = PAIR[t][1]; x[i][j] = u[t]; x[j][i] = md(-u[t]); } return x; }
        static long[][] mm(long[][] a, long[][] b) { int n = a.length; long[][] o = new long[n][n]; for (int i = 0; i < n; i++) for (int k = 0; k < n; k++) if (a[i][k] != 0) for (int j = 0; j < n; j++) o[i][j] = (o[i][j] + a[i][k] * b[k][j]) % P; return o; }
        static long[] flat(long[][] a) { int n = a.length; long[] f = new long[n * n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) f[i * n + j] = a[i][j]; return f; }
        static long[][] br(long[][] a, long[][] b) { long[][] x = mm(a, b), y = mm(b, a); for (int i = 0; i < x.length; i++) for (int j = 0; j < x.length; j++) x[i][j] = md(x[i][j] - y[i][j]); return x; }
        static List<long[][]> basis(List<long[][]> ms) { List<long[][]> o = new ArrayList<>(); List<long[]> rows = new ArrayList<>(); for (long[][] m : ms) { rows.add(flat(m)); if (rank(rows.toArray(new long[0][]), 25) > o.size()) o.add(m); else rows.remove(rows.size() - 1); } return o; }
        static int dimSpan(List<long[][]> ms) { if (ms.isEmpty()) return 0; long[][] r = new long[ms.size()][]; for (int i = 0; i < ms.size(); i++) r[i] = flat(ms.get(i)); return rank(r, 25); }
        static long pf(long[][] x, int a, int b, int c, int d) { return md(x[a][b] * x[c][d] % P - x[a][c] * x[b][d] % P + x[a][d] * x[b][c] % P); }

        /** dim of the gl(5)-stabiliser of span(U) (first fingerprint component only). */
        static int stabDim(List<long[]> U) { int k = U.size(); long[][] Ut = new long[k][]; for (int j = 0; j < k; j++) Ut[j] = U.get(j); List<long[]> ann = kernel(Ut, 10); if (ann.isEmpty()) return 25;
            long[][] eq = new long[ann.size() * k][25]; int r = 0;
            for (long[] f : ann) for (long[] u : U) { for (int e = 0; e < 25; e++) { long[] w = apply(RHO[e], u); long s = 0; for (int i = 0; i < 10; i++) s = (s + f[i] * w[i]) % P; eq[r][e] = s; } r++; }
            return kernel(eq, 25).size(); }

        static int[] fp(List<long[]> U) {
            int k = U.size(); long[][] Um = new long[10][k]; for (int i = 0; i < 10; i++) for (int j = 0; j < k; j++) Um[i][j] = U.get(j)[i];
            // annihilator rows
            long[][] Ut = new long[k][]; for (int j = 0; j < k; j++) Ut[j] = U.get(j); List<long[]> ann = kernel(Ut, 10);
            long[][] eq = new long[Math.max(1, ann.size() * k)][25]; int r = 0;
            for (long[] f : ann) for (long[] u : U) { for (int e = 0; e < 25; e++) { long[] w = apply(RHO[e], u); long s = 0; for (int i = 0; i < 10; i++) s = (s + f[i] * w[i]) % P; eq[r][e] = s; } r++; }
            List<long[]> st = ann.isEmpty() ? id25() : kernel(eq, 25);
            List<long[][]> S = new ArrayList<>(); for (long[] c : st) { long[][] m = new long[5][5]; for (int e = 0; e < 25; e++) m[e / 5][e % 5] = c[e]; S.add(m); }
            List<long[][]> D1 = new ArrayList<>(); for (long[][] a : S) for (long[][] b : S) D1.add(br(a, b)); D1 = basis(D1);
            List<long[][]> D2 = new ArrayList<>(); for (long[][] a : D1) for (long[][] b : D1) D2.add(br(a, b)); int d2 = dimSpan(D2);
            List<long[][]> C1 = new ArrayList<>(); for (long[][] a : S) for (long[][] b : D1) C1.add(br(a, b)); int c1 = dimSpan(C1);
            // centre
            int ns = S.size(); int cen = 0; if (ns > 0) { long[][] ce = new long[ns * 25][ns]; for (int j = 0; j < ns; j++) for (int i = 0; i < ns; i++) { long[] f = flat(br(S.get(i), S.get(j))); for (int q = 0; q < 25; q++) ce[j * 25 + q][i] = f[q]; } cen = kernel(ce, ns).size(); }
            int tr0 = 0; { List<long[]> rows = new ArrayList<>(); for (long[][] a : S) { long t = 0; for (int i = 0; i < 5; i++) t = (t + a[i][i]) % P; rows.add(new long[]{t}); } tr0 = rows.isEmpty() ? 0 : rank(rows.toArray(new long[0][]), 1); }
            // common radical
            long[][] stk = new long[5 * k][5]; for (int j = 0; j < k; j++) { long[][] x = skew(U.get(j)); for (int a = 0; a < 5; a++) stk[5 * j + a] = x[a]; } int rad = kernel(stk, 5).size();
            // support
            long[][] sup = new long[5][5 * k]; for (int j = 0; j < k; j++) { long[][] x = skew(U.get(j)); for (int a = 0; a < 5; a++) for (int b = 0; b < 5; b++) sup[a][5 * j + b] = x[a][b]; } int supp = rank(sup, 5 * k);
            // U^U in Lambda^4 (index by omitted m)
            List<long[]> w4 = new ArrayList<>(); for (int i = 0; i < k; i++) for (int j = i; j < k; j++) w4.add(wedge22(U.get(i), U.get(j)));
            int dw4 = rank(w4.toArray(new long[0][]), 5);
            // V ^ U in Lambda^3
            List<long[]> w3 = new ArrayList<>(); for (int m = 0; m < 5; m++) for (long[] u : U) w3.add(wedge12(m, u)); int dw3 = rank(w3.toArray(new long[0][]), 10);
            // {u in U: u ^ U = 0}
            long[][] z = new long[5 * k][k]; for (int j = 0; j < k; j++) for (int i = 0; i < k; i++) { long[] w = wedge22(U.get(i), U.get(j)); for (int q = 0; q < 5; q++) z[5 * j + q][i] = w[q]; } int iso = kernel(z, k).size();
            // restricted Pfaffian quadrics: coefficients of t_i t_j
            List<long[]> quads = new ArrayList<>(); int nm = k * (k + 1) / 2; int[][] om = {{1, 2, 3, 4}, {0, 2, 3, 4}, {0, 1, 3, 4}, {0, 1, 2, 4}, {0, 1, 2, 3}};
            for (int[] o : om) { long[] q = new long[nm]; int idx = 0; for (int i = 0; i < k; i++) for (int j = i; j < k; j++) { long[][] xi = skew(U.get(i)), xj = skew(U.get(j)); long v;
                    if (i == j) v = pf(xi, o[0], o[1], o[2], o[3]); else { long[][] s = new long[5][5]; for (int a = 0; a < 5; a++) for (int b = 0; b < 5; b++) s[a][b] = md(xi[a][b] + xj[a][b]); v = md(pf(s, o[0], o[1], o[2], o[3]) - pf(xi, o[0], o[1], o[2], o[3]) - pf(xj, o[0], o[1], o[2], o[3])); }
                    q[idx++] = v; } quads.add(q); }
            int npf = rank(quads.toArray(new long[0][]), nm);
            int[] h = hilbert(quads, k, 4);
            // action of s on U
            List<long[]> act = new ArrayList<>(); for (long[] c : st) { long[] img = new long[k * k]; for (int j = 0; j < k; j++) { long[] w = new long[10]; for (int e = 0; e < 25; e++) if (c[e] != 0) { long[] y = apply(RHO[e], U.get(j)); for (int i = 0; i < 10; i++) w[i] = (w[i] + c[e] * y[i]) % P; }
                    long[] co = solveIn(Um, w, k); for (int i = 0; i < k; i++) img[i * k + j] = co[i]; } act.add(img); }
            int dact = act.isEmpty() ? 0 : rank(act.toArray(new long[0][]), k * k);
            return new int[]{S.size(), D1.size(), d2, c1, cen, tr0, rad, supp, dw4, dw3, iso, npf, h[0], h[1], h[2], dact};
        }
        static List<long[]> id25() { List<long[]> o = new ArrayList<>(); for (int e = 0; e < 25; e++) { long[] v = new long[25]; v[e] = 1; o.add(v); } return o; }
        static long[] solveIn(long[][] Um, long[] w, int k) { long[][] aug = new long[10][k + 1]; for (int i = 0; i < 10; i++) { for (int j = 0; j < k; j++) aug[i][j] = Um[i][j]; aug[i][k] = w[i]; }
            // gaussian
            int r = 0; int[] pc = new int[k]; Arrays.fill(pc, -1);
            for (int c = 0; c < k && r < 10; c++) { int piv = -1; for (int i = r; i < 10; i++) if (aug[i][c] != 0) { piv = i; break; } if (piv < 0) continue; long[] t = aug[piv]; aug[piv] = aug[r]; aug[r] = t; long iv = inv(aug[r][c]); for (int j = 0; j <= k; j++) aug[r][j] = aug[r][j] * iv % P;
                for (int i = 0; i < 10; i++) if (i != r && aug[i][c] != 0) { long f = aug[i][c]; for (int j = 0; j <= k; j++) aug[i][j] = md(aug[i][j] - f * aug[r][j]); } pc[c] = r; r++; }
            long[] o = new long[k]; for (int c = 0; c < k; c++) o[c] = pc[c] >= 0 ? aug[pc[c]][k] : 0; for (int i = r; i < 10; i++) if (aug[i][k] != 0) throw new RuntimeException("not in span"); return o; }
        static int sgn(int[] a) { int s = 1; for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++) if (a[i] > a[j]) s = -s; else if (a[i] == a[j]) return 0; return s; }
        static long[] wedge22(long[] u, long[] w) { long[] o = new long[5]; for (int s = 0; s < 10; s++) for (int t = 0; t < 10; t++) { if (u[s] == 0 || w[t] == 0) continue; int[] q = {PAIR[s][0], PAIR[s][1], PAIR[t][0], PAIR[t][1]}; int sg = sgn(q); if (sg == 0) continue;
                int miss = 10 - q[0] - q[1] - q[2] - q[3]; o[miss] = md(o[miss] + sg * (u[s] * w[t] % P)); } return o; }
        static int[][] TRI = new int[10][]; static { int t = 0; for (int a = 0; a < 5; a++) for (int b = a + 1; b < 5; b++) for (int c = b + 1; c < 5; c++) TRI[t++] = new int[]{a, b, c}; }
        static long[] wedge12(int m, long[] u) { long[] o = new long[10]; for (int s = 0; s < 10; s++) { if (u[s] == 0) continue; int[] q = {m, PAIR[s][0], PAIR[s][1]}; int sg = sgn(q); if (sg == 0) continue; int[] srt = q.clone(); Arrays.sort(srt);
                for (int t = 0; t < 10; t++) if (Arrays.equals(TRI[t], srt)) o[t] = md(o[t] + sg * u[s]); } return o; }
        static int[] hilbert(List<long[]> quads, int k, int maxDeg) { int[] h = new int[maxDeg + 1]; List<int[]> q2 = monomials(k, 2); Map<String, Integer> i2 = new HashMap<>(); for (int i = 0; i < q2.size(); i++) i2.put(Arrays.toString(q2.get(i)), i);
            // convert quads (upper-triangular pair order) to monomial maps
            List<Map<String, Long>> Q = new ArrayList<>(); for (long[] q : quads) { Map<String, Long> m = new HashMap<>(); int idx = 0; for (int i = 0; i < k; i++) for (int j = i; j < k; j++) { int[] e = new int[k]; e[i]++; e[j]++; if (q[idx] != 0) m.put(Arrays.toString(e), q[idx]); idx++; } Q.add(m); }
            for (int d = 1; d <= maxDeg; d++) { List<int[]> mons = monomials(k, d); if (d < 2) { h[d] = mons.size(); continue; } Map<String, Integer> idx = new HashMap<>(); for (int i = 0; i < mons.size(); i++) idx.put(Arrays.toString(mons.get(i)), i);
                List<long[]> rows = new ArrayList<>(); for (int[] m : monomials(k, d - 2)) for (Map<String, Long> q : Q) { long[] row = new long[mons.size()]; for (Map.Entry<String, Long> e : q.entrySet()) { int[] qe = parse(e.getKey()); int[] s = new int[k]; for (int t = 0; t < k; t++) s[t] = qe[t] + m[t]; int j = idx.get(Arrays.toString(s)); row[j] = md(row[j] + e.getValue()); } rows.add(row); }
                h[d] = mons.size() - (rows.isEmpty() ? 0 : rank(rows.toArray(new long[0][]), mons.size())); }
            return Arrays.copyOfRange(h, 2, maxDeg + 1); }
        static int[] parse(String s) { String[] p = s.replace("[", "").replace("]", "").split(",\\s*"); int[] o = new int[p.length]; for (int i = 0; i < p.length; i++) o[i] = Integer.parseInt(p[i].trim()); return o; }
        static List<int[]> monomials(int vars, int deg) { List<int[]> o = new ArrayList<>(); mono(new int[vars], 0, deg, o); return o; }
        static void mono(int[] e, int i, int left, List<int[]> o) { if (i == e.length - 1) { e[i] = left; o.add(e.clone()); return; } for (int k = left; k >= 0; k--) { e[i] = k; mono(e, i + 1, left - k, o); } }


    }
}
