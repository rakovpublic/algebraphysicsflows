package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.util.ArrayList;
import java.util.List;

/**
 * Session 97 Block B builder (T7577-T7580): exact Weyl tensors in k = 4 (from electric / magnetic parts) and k = 5 (Weyl projection of Kulkarni-Nomizu sums), the
 * e_0-frame split C^2 = 4|E|^2 - 4|H|^2 + |D|^2, a rational boost (gamma = 5/4, gamma beta = 3/4) and the Senovilla super-energy density
 * T_0000 = 1/2 sum over X in {C, *C, C*, *C*} of (1/N_X) sum X_{0A0B}^2 (A, B spatial multi-indices; N_X the factorial normalisation), which is a sum of squares.
 */
public final class WeylFrameDecomposition {
    private WeylFrameDecomposition() {}
    public static final String OP = "fold-weyl-eb-split";
    static final int FIXTURES = 6;
    static Rational q(long a) { return Rational.of(a); }
    static int eta(int a) { return a == 0 ? -1 : 1; }
    static final class T4 { final int n; final Rational[] v; T4(int n) { this.n = n; v = new Rational[n * n * n * n]; java.util.Arrays.fill(v, Rational.ZERO); }
        Rational g(int a, int b, int c, int d) { return v[((a * n + b) * n + c) * n + d]; } void p(int a, int b, int c, int d, Rational x) { v[((a * n + b) * n + c) * n + d] = x; }
        void set(int a, int b, int c, int d, Rational x) { Rational m = x.negate(); p(a, b, c, d, x); p(b, a, c, d, m); p(a, b, d, c, m); p(b, a, d, c, x); p(c, d, a, b, x); p(d, c, a, b, m); p(c, d, b, a, m); p(d, c, b, a, x); } }
    static int eps3(int i, int j, int k) { if (i == j || j == k || i == k) return 0; return ((j - i + 3) % 3 == 1) ? 1 : -1; }
    static int epsN(int[] idx) { int n = idx.length; boolean[] seen = new boolean[n]; for (int x : idx) { if (x < 0 || x >= n || seen[x]) return 0; seen[x] = true; } int s = 1; for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) if (idx[i] > idx[j]) s = -s; return s; }
    /** k = 4 Weyl tensor with C_0i0j = E_ij, C_0ijk = eps_jkl B_li, C_ijkl = -eps_ijm eps_kln E_mn (E, B symmetric traceless 3x3). */
    static T4 fromEB(Rational[][] e, Rational[][] b) { T4 c = new T4(4);
        for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) c.set(0, i + 1, 0, j + 1, e[i][j]);
        for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) for (int k = j + 1; k < 3; k++) { Rational s = Rational.ZERO; for (int l = 0; l < 3; l++) s = s.add(b[l][i].multiply(q(eps3(j, k, l)))); c.set(0, i + 1, j + 1, k + 1, s); }
        for (int i = 0; i < 3; i++) for (int j = i + 1; j < 3; j++) for (int k = 0; k < 3; k++) for (int l = k + 1; l < 3; l++) { Rational s = Rational.ZERO;
            for (int m = 0; m < 3; m++) for (int nn = 0; nn < 3; nn++) s = s.add(e[m][nn].multiply(q(eps3(i, j, m) * eps3(k, l, nn)))); c.set(i + 1, j + 1, k + 1, l + 1, s.negate()); }
        return c; }
    static T4 kn(Rational[][] h, Rational[][] k) { int n = h.length; T4 r = new T4(n);
        for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) for (int c = 0; c < n; c++) for (int d = 0; d < n; d++)
            r.p(a, b, c, d, h[a][c].multiply(k[b][d]).add(h[b][d].multiply(k[a][c])).subtract(h[a][d].multiply(k[b][c])).subtract(h[b][c].multiply(k[a][d]))); return r; }
    static Rational[][] etaM(int n) { Rational[][] g = ExactAlgebra.zero(n, n); for (int a = 0; a < n; a++) g[a][a] = q(eta(a)); return g; }
    static Rational[][] ricci(T4 r) { int n = r.n; Rational[][] ric = ExactAlgebra.zero(n, n); for (int b = 0; b < n; b++) for (int d = 0; d < n; d++) { Rational s = Rational.ZERO; for (int a = 0; a < n; a++) s = s.add(q(eta(a)).multiply(r.g(a, b, a, d))); ric[b][d] = s; } return ric; }
    static T4 weylPart(T4 r) { int n = r.n; Rational[][] ric = ricci(r); Rational sc = Rational.ZERO; for (int b = 0; b < n; b++) sc = sc.add(q(eta(b)).multiply(ric[b][b])); Rational[][] g = etaM(n);
        T4 a = kn(ric, g), bb = kn(g, g); T4 c = new T4(n); Rational f1 = Rational.ONE.divide(q(n - 2)), f2 = sc.divide(q(2L * (n - 1) * (n - 2)));
        for (int x = 0; x < c.v.length; x++) c.v[x] = r.v[x].subtract(f1.multiply(a.v[x])).add(f2.multiply(bb.v[x])); return c; }
    static boolean traceFree(T4 c) { Rational[][] r = ricci(c); for (Rational[] row : r) for (Rational x : row) if (x.signum() != 0) return false; return true; }
    static boolean bianchi(T4 c) { int n = c.n; for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) for (int x = 0; x < n; x++) for (int d = 0; d < n; d++) if (c.g(a, b, x, d).add(c.g(a, x, d, b)).add(c.g(a, d, b, x)).signum() != 0) return false; return true; }
    static Rational c2(T4 c) { int n = c.n; Rational s = Rational.ZERO; for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) for (int x = 0; x < n; x++) for (int d = 0; d < n; d++) { Rational v = c.g(a, b, x, d); if (v.signum() == 0) continue;
        s = s.add(q(eta(a) * eta(b) * eta(x) * eta(d)).multiply(v.multiply(v))); } return s; }
    static Rational[] ehd(T4 c) { int n = c.n; Rational e = Rational.ZERO, h = Rational.ZERO, d = Rational.ZERO;
        for (int i = 1; i < n; i++) for (int j = 1; j < n; j++) { e = e.add(c.g(0, i, 0, j).multiply(c.g(0, i, 0, j))); for (int k = 1; k < n; k++) { h = h.add(c.g(0, i, j, k).multiply(c.g(0, i, j, k))); for (int l = 1; l < n; l++) d = d.add(c.g(i, j, k, l).multiply(c.g(i, j, k, l))); } }
        return new Rational[]{e, h, d}; }
    static Rational b2(T4 c) { Rational s = Rational.ZERO; for (int l = 0; l < 3; l++) for (int i = 0; i < 3; i++) { Rational b = Rational.ZERO; for (int j = 0; j < 3; j++) for (int k = 0; k < 3; k++) b = b.add(q(eps3(j, k, l)).multiply(c.g(0, i + 1, j + 1, k + 1))); b = b.divide(q(2)); s = s.add(b.multiply(b)); } return s; }
    static T4 transform(T4 c, Rational[][] l) { int n = c.n; T4 o = c; for (int slot = 0; slot < 4; slot++) { T4 t = new T4(n);
            for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) for (int x = 0; x < n; x++) for (int d = 0; d < n; d++) { Rational s = Rational.ZERO; int[] id = {a, b, x, d};
                for (int e = 0; e < n; e++) { if (l[id[slot]][e].signum() == 0) continue; int[] j = id.clone(); j[slot] = e; s = s.add(l[id[slot]][e].multiply(o.g(j[0], j[1], j[2], j[3]))); } t.p(a, b, x, d, s); } o = t; } return o; }
    static Rational[][] boost(int n) { Rational[][] l = ExactAlgebra.id(n); l[0][0] = Rational.of(5, 4); l[1][1] = Rational.of(5, 4); l[0][1] = Rational.of(3, 4); l[1][0] = Rational.of(3, 4); return l; }
    /** all ordered tuples of distinct spatial indices of length m. */
    static List<int[]> tuples(int n, int m) { List<int[]> o = new ArrayList<>(); tup(n, m, new int[m], 0, o); return o; }
    static void tup(int n, int m, int[] cur, int pos, List<int[]> o) { if (pos == m) { o.add(cur.clone()); return; } for (int i = 1; i < n; i++) { boolean u = false; for (int x = 0; x < pos; x++) u |= cur[x] == i; if (u) continue; cur[pos] = i; tup(n, m, cur, pos + 1, o); } }
    static long fact(int m) { long f = 1; for (int i = 2; i <= m; i++) f *= i; return f; }
    /** (*C)_{0A0f} = 1/2 sum_{e,g} eps_{0Aeg} C_{eg0f} (e, g spatial: raising is +). */
    static Rational leftDual0(T4 c, int[] a, int f) { int n = c.n; Rational s = Rational.ZERO; for (int e = 1; e < n; e++) for (int g = 1; g < n; g++) { int[] idx = new int[n]; idx[0] = 0; System.arraycopy(a, 0, idx, 1, a.length); idx[n - 2] = e; idx[n - 1] = g;
        int sg = epsN(idx); if (sg != 0) s = s.add(q(sg).multiply(c.g(e, g, 0, f))); } return s.divide(q(2)); }
    static Rational doubleDual0(T4 c, int[] a, int[] b) { int n = c.n; Rational s = Rational.ZERO; for (int e = 1; e < n; e++) for (int f = 1; f < n; f++) { int[] i1 = new int[n]; System.arraycopy(a, 0, i1, 1, a.length); i1[n - 2] = e; i1[n - 1] = f; int s1 = epsN(i1); if (s1 == 0) continue;
        for (int g = 1; g < n; g++) for (int h = 1; h < n; h++) { int[] i2 = new int[n]; System.arraycopy(b, 0, i2, 1, b.length); i2[n - 2] = g; i2[n - 1] = h; int s2 = epsN(i2); if (s2 != 0) s = s.add(q(s1 * s2).multiply(c.g(e, f, g, h))); } } return s.divide(q(4)); }
    static Rational superEnergy(T4 c) { int n = c.n; List<int[]> t = tuples(n, n - 3); Rational nx = q(fact(n - 3)); Rational sC = Rational.ZERO, sL = Rational.ZERO, sR = Rational.ZERO, sD = Rational.ZERO;
        for (int e = 1; e < n; e++) for (int f = 1; f < n; f++) { Rational v = c.g(0, e, 0, f); sC = sC.add(v.multiply(v)); }
        for (int[] a : t) for (int f = 1; f < n; f++) { Rational v = leftDual0(c, a, f); sL = sL.add(v.multiply(v)); }
        // right dual: (C*)_{0e0B} = 1/2 eps_{0Bgh} C_{0e gh} = left dual of the pair-swapped tensor; C_{abcd} = C_{cdab} so it equals leftDual0 component-wise with roles swapped
        for (int[] b : t) for (int e = 1; e < n; e++) { Rational v = leftDual0(c, b, e); sR = sR.add(v.multiply(v)); }
        for (int[] a : t) for (int[] b : t) { Rational v = doubleDual0(c, a, b); sD = sD.add(v.multiply(v)); }
        return sC.add(sL.divide(nx)).add(sR.divide(nx)).add(sD.divide(nx.multiply(nx))).divide(q(2)); }
    static Rational[][] sym3(long a, long b, long c, long d, long e) { return new Rational[][]{{q(a), q(d), q(e)}, {q(d), q(b), q(c)}, {q(e), q(c), q(-a - b)}}; }
    static T4 fixture(int k, int f) {
        if (k == 4) { long[][] p = {{1, 2, 0, 1, 0}, {0, 0, 1, 0, 0}, {2, -1, 1, 0, 3}, {1, 1, 0, 0, 0}, {0, 1, 2, -1, 1}, {3, -2, 1, 1, -1}}; long[][] r = {{0, 0, 1, 0, 0}, {2, 1, 0, 1, 1}, {1, 0, -1, 2, 0}, {0, 0, 0, 0, 0}, {1, -1, 0, 0, 2}, {0, 1, 1, -1, 0}};
            long[] e = p[f], b = r[f]; return fromEB(sym3(e[0], e[1], e[2], e[3], e[4]), sym3(b[0], b[1], b[2], b[3], b[4])); }
        if (k == 5) { int n = 5; Rational[][] h = ExactAlgebra.zero(n, n), g = ExactAlgebra.zero(n, n), h2 = ExactAlgebra.zero(n, n), g2 = ExactAlgebra.zero(n, n);
            for (int a = 0; a < n; a++) for (int b = a; b < n; b++) { long s = (long) (a + 1) * (b + 2) + f * (a + 3 * b) + 1; Rational x = q(s % 5 - 2), y = q((s * 7 + f) % 3 - 1), z = q((s * 3 + 2 * f) % 4 - 1), w = q((a == b ? 1 : 0) + (s + f) % 2);
                h[a][b] = h[b][a] = x; g[a][b] = g[b][a] = y; h2[a][b] = h2[b][a] = z; g2[a][b] = g2[b][a] = w; }
            T4 r = kn(h, g), r2 = kn(h2, g2); for (int x = 0; x < r.v.length; x++) r.v[x] = r.v[x].add(r2.v[x]); return weylPart(r); }
        throw MathFailure.invalid("Weyl fixtures exist for k = 4 and k = 5"); }
    static Rational[] invariants(T4 c, int k) { Rational[] e = ehd(c); return k == 4 ? new Rational[]{e[0], b2(c)} : e; }
    /** exact least-squares-free fit: solve on the first independent fixtures, verify on all. */
    static Object[] fit(int k) { int m = k == 4 ? 2 : 3; List<Rational[]> rows = new ArrayList<>(); List<Rational> rhs = new ArrayList<>();
        for (int f = 0; f < FIXTURES; f++) { T4 c = fixture(k, f); rows.add(invariants(c, k)); rhs.add(superEnergy(c)); T4 cb = transform(c, boost(k)); rows.add(invariants(cb, k)); rhs.add(superEnergy(cb)); }
        List<Integer> pick = new ArrayList<>(); for (int i = 0; i < rows.size() && pick.size() < m; i++) { pick.add(i); Rational[][] a = new Rational[pick.size()][m]; for (int x = 0; x < pick.size(); x++) a[x] = rows.get(pick.get(x)); if (ExactAlgebra.rank(a) < pick.size()) pick.remove(pick.size() - 1); }
        if (pick.size() < m) return new Object[]{new Rational[m], false};
        Rational[][] a = new Rational[m][m]; Rational[][] y = new Rational[m][1]; for (int x = 0; x < m; x++) { a[x] = rows.get(pick.get(x)); y[x][0] = rhs.get(pick.get(x)); }
        Rational[][] sol = ExactAlgebra.mul(ExactAlgebra.inv(a), y); Rational[] co = new Rational[m]; for (int x = 0; x < m; x++) co[x] = sol[x][0]; boolean ok = true;
        for (int i = 0; i < rows.size(); i++) ok &= ExactAlgebra.dot(rows.get(i), co).equals(rhs.get(i)); return new Object[]{co, ok}; }
    public static WeylDecompositionResult decompose(int k, int f) {
        if ((k != 4 && k != 5) || f < 0 || f >= FIXTURES) throw MathFailure.invalid("Weyl frame decomposition: k in {4, 5}, fixture 0.." + (FIXTURES - 1));
        T4 c = fixture(k, f); Rational[] e = ehd(c); T4 cb = transform(c, boost(k)); Rational[] eb = ehd(cb); Object[] ft = fit(k); Rational[] co = (Rational[]) ft[0];
        Rational b2 = k == 4 ? b2(c) : Rational.ZERO; Rational cc = c2(c), ccb = c2(cb);
        List<String> a = new ArrayList<>(); a.add("orthonormal frame with time-like unit e_0 (CCDR §3.7.1 frame); the E/H/D split and T_0000 depend on e_0"); a.add("fixture " + f + " (exact rational Weyl tensor)");
        String st = "WEYL_FRAME_SPLIT[C^2 = 4|E|^2 - 4|H|^2 + |D|^2 exact" + (k == 4 ? "; C^2 = 8(|E|^2 - |B|^2)" : "") + "; C^2 sign " + cc.signum() + " (sign-indefinite); split frame-dependent " + !e[0].equals(eb[0]) + "; super-energy T_0000 >= 0 CONDITIONAL[frame e_0]]";
        List<String> qs = new ArrayList<>(); qs.add("Q-1.1c"); qs.add("Q-3.7.1");
        return new WeylDecompositionResult(OP, DerivationProvenance.CONDITIONAL, st, a, qs, k, f, e[0], e[1], e[2], b2, cc, ccb, eb[0], superEnergy(c), superEnergy(cb), traceFree(c), bianchi(c), co, (Boolean) ft[1]); }
}
