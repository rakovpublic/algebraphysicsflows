package mathematics.linear;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.util.*;

/** Exact rational matrix utilities (row reduction, null space, rank, products, powers, solving, inertia of symmetric forms). General mathematics; no session data. */
public final class ExactMatrices {
    private ExactMatrices() {}
    public static Rational[][] zero(int r, int c) { Rational[][] m = new Rational[r][c]; for (Rational[] x : m) Arrays.fill(x, Rational.ZERO); return m; }
    public static Rational[][] id(int n) { Rational[][] m = zero(n, n); for (int i = 0; i < n; i++) m[i][i] = Rational.ONE; return m; }
    public static Rational[][] copy(Rational[][] a) { Rational[][] o = new Rational[a.length][]; for (int i = 0; i < a.length; i++) o[i] = a[i].clone(); return o; }
    public static Rational[][] mul(Rational[][] a, Rational[][] b) { int n = a.length, k = b.length, m = b.length == 0 ? 0 : b[0].length; Rational[][] c = zero(n, m);
        for (int i = 0; i < n; i++) for (int t = 0; t < k; t++) { Rational x = a[i][t]; if (x.signum() == 0) continue; for (int j = 0; j < m; j++) if (b[t][j].signum() != 0) c[i][j] = c[i][j].add(x.multiply(b[t][j])); } return c; }
    public static Rational[] apply(Rational[][] a, Rational[] v) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) { Rational s = Rational.ZERO; for (int j = 0; j < v.length; j++) if (a[i][j].signum() != 0 && v[j].signum() != 0) s = s.add(a[i][j].multiply(v[j])); o[i] = s; } return o; }
    public static Rational[][] add(Rational[][] a, Rational[][] b) { Rational[][] c = new Rational[a.length][a[0].length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) c[i][j] = a[i][j].add(b[i][j]); return c; }
    public static Rational[][] sub(Rational[][] a, Rational[][] b) { Rational[][] c = new Rational[a.length][a[0].length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) c[i][j] = a[i][j].subtract(b[i][j]); return c; }
    public static Rational[][] scale(Rational s, Rational[][] a) { Rational[][] c = new Rational[a.length][a.length == 0 ? 0 : a[0].length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) c[i][j] = s.multiply(a[i][j]); return c; }
    public static Rational[][] tr(Rational[][] a) { if (a.length == 0) return new Rational[0][0]; Rational[][] t = new Rational[a[0].length][a.length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) t[j][i] = a[i][j]; return t; }
    public static Rational[][] shift(Rational[][] a, Rational l) { Rational[][] c = copy(a); for (int i = 0; i < a.length; i++) c[i][i] = c[i][i].subtract(l); return c; }
    public static Rational[][] pow(Rational[][] a, int k) { Rational[][] r = id(a.length); for (int i = 0; i < k; i++) r = mul(r, a); return r; }
    public static Rational trace(Rational[][] a) { Rational s = Rational.ZERO; for (int i = 0; i < a.length; i++) s = s.add(a[i][i]); return s; }
    public static boolean eq(Rational[][] a, Rational[][] b) { if (a.length != b.length) return false; for (int i = 0; i < a.length; i++) if (!Arrays.equals(a[i], b[i])) return false; return true; }
    public static boolean isZero(Rational[][] a) { for (Rational[] r : a) for (Rational x : r) if (x.signum() != 0) return false; return true; }
    public static boolean symmetric(Rational[][] a) { for (int i = 0; i < a.length; i++) { if (a[i].length != a.length) return false; for (int j = 0; j < i; j++) if (!a[i][j].equals(a[j][i])) return false; } return true; }
    /** Reduced row echelon form in place; returns pivot columns. */
    public static int[] rref(Rational[][] a) { int n = a.length, m = n == 0 ? 0 : a[0].length, r = 0; List<Integer> piv = new ArrayList<>();
        for (int c = 0; c < m && r < n; c++) { int p = -1; for (int i = r; i < n; i++) if (a[i][c].signum() != 0) { p = i; break; } if (p < 0) continue; Rational[] t = a[p]; a[p] = a[r]; a[r] = t; Rational iv = Rational.ONE.divide(a[r][c]);
            for (int j = c; j < m; j++) a[r][j] = a[r][j].multiply(iv); for (int i = 0; i < n; i++) { if (i == r || a[i][c].signum() == 0) continue; Rational f = a[i][c]; for (int j = c; j < m; j++) if (a[r][j].signum() != 0) a[i][j] = a[i][j].subtract(f.multiply(a[r][j])); } piv.add(c); r++; }
        return piv.stream().mapToInt(Integer::intValue).toArray(); }
    public static int rank(Rational[][] a) { if (a.length == 0 || a[0].length == 0) return 0; return rref(copy(a)).length; }
    /** Basis of {x : a x = 0} (columns returned as rows). */
    public static List<Rational[]> nullspace(Rational[][] a, int cols) { Rational[][] r = a.length == 0 ? new Rational[0][cols] : copy(a); int[] piv = r.length == 0 ? new int[0] : rref(r); Set<Integer> ps = new HashSet<>(); for (int p : piv) ps.add(p); List<Rational[]> o = new ArrayList<>();
        for (int f = 0; f < cols; f++) { if (ps.contains(f)) continue; Rational[] v = new Rational[cols]; Arrays.fill(v, Rational.ZERO); v[f] = Rational.ONE; for (int i = 0; i < piv.length; i++) v[piv[i]] = r[i][f].negate(); o.add(v); } return o; }
    /** Solves a x = b exactly (some solution) or returns null. */
    public static Rational[] solve(Rational[][] a, Rational[] b) { int n = a.length, m = a[0].length; Rational[][] g = new Rational[n][m + 1]; for (int i = 0; i < n; i++) { System.arraycopy(a[i], 0, g[i], 0, m); g[i][m] = b[i]; } int[] piv = rref(g);
        for (int p : piv) if (p == m) return null; Rational[] x = new Rational[m]; Arrays.fill(x, Rational.ZERO); for (int i = 0; i < piv.length; i++) x[piv[i]] = g[i][m]; return x; }
    public static Rational[][] inverse(Rational[][] a) { int n = a.length; Rational[][] g = new Rational[n][2 * n]; for (int i = 0; i < n; i++) { for (int j = 0; j < n; j++) { g[i][j] = a[i][j]; g[i][n + j] = i == j ? Rational.ONE : Rational.ZERO; } }
        int[] piv = rref(g); if (piv.length < n || piv[n - 1] != n - 1) throw MathFailure.undefined("singular matrix"); Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) System.arraycopy(g[i], n, o[i], 0, n); return o; }
    /** Matrix whose rows are the given vectors. */
    public static Rational[][] rows(List<Rational[]> v, int cols) { Rational[][] o = new Rational[v.size()][]; for (int i = 0; i < v.size(); i++) { if (v.get(i).length != cols) throw MathFailure.invalid("row length"); o[i] = v.get(i).clone(); } return o.length == 0 ? new Rational[0][cols] : o; }
    /** Inertia (n+, n-, n0) of a symmetric matrix by exact LDL^T with symmetric pivoting (congruence; Sylvester). */
    public static int[] inertia(Rational[][] s0) { if (!symmetric(s0)) throw MathFailure.invalid("inertia needs a symmetric matrix"); Rational[][] s = copy(s0); int n = s.length, pos = 0, neg = 0, k = 0; boolean[] done = new boolean[n];
        while (true) { int p = -1; for (int i = 0; i < n; i++) if (!done[i] && s[i][i].signum() != 0) { p = i; break; }
            if (p < 0) { int a = -1, b = -1; for (int i = 0; i < n && a < 0; i++) if (!done[i]) for (int j = i + 1; j < n; j++) if (!done[j] && s[i][j].signum() != 0) { a = i; b = j; break; }
                if (a < 0) break; for (int j = 0; j < n; j++) s[a][j] = s[a][j].add(s[b][j]); for (int j = 0; j < n; j++) s[j][a] = s[j][a].add(s[j][b]); continue; }
            Rational d = s[p][p]; if (d.signum() > 0) pos++; else neg++; done[p] = true; k++;
            for (int i = 0; i < n; i++) { if (done[i] || s[i][p].signum() == 0) continue; Rational f = s[i][p].divide(d); for (int j = 0; j < n; j++) s[i][j] = s[i][j].subtract(f.multiply(s[p][j])); }
            for (int j = 0; j < n; j++) if (!done[j]) s[p][j] = Rational.ZERO; for (int i = 0; i < n; i++) if (!done[i]) s[i][p] = Rational.ZERO; }
        return new int[]{pos, neg, n - pos - neg}; }
    /** Sylvester test for positive definiteness (leading principal minors). */
    public static boolean positiveDefinite(Rational[][] g) { if (!symmetric(g)) return false; int[] in = inertia(g); return in[0] == g.length; }
    public static Rational det(Rational[][] a0) { int n = a0.length; Rational[][] a = copy(a0); Rational d = Rational.ONE;
        for (int c = 0; c < n; c++) { int p = -1; for (int i = c; i < n; i++) if (a[i][c].signum() != 0) { p = i; break; } if (p < 0) return Rational.ZERO; if (p != c) { Rational[] t = a[p]; a[p] = a[c]; a[c] = t; d = d.negate(); } d = d.multiply(a[c][c]);
            for (int i = c + 1; i < n; i++) { if (a[i][c].signum() == 0) continue; Rational f = a[i][c].divide(a[c][c]); for (int j = c; j < n; j++) a[i][j] = a[i][j].subtract(f.multiply(a[c][j])); } } return d; }
    /** Characteristic polynomial coefficients c_0..c_n of det(x I - a) (Faddeev-LeVerrier). */
    public static Rational[] charpoly(Rational[][] a) { int n = a.length; Rational[] c = new Rational[n + 1]; c[n] = Rational.ONE; Rational[][] m = zero(n, n);
        for (int k = 1; k <= n; k++) { Rational[][] am = mul(a, m); for (int i = 0; i < n; i++) am[i][i] = am[i][i].add(c[n - k + 1]); m = am; Rational[][] t = mul(a, m); c[n - k] = trace(t).negate().divide(Rational.of(k)); } return c; }
    public static Rational frobenius2(Rational[][] a) { Rational s = Rational.ZERO; for (Rational[] r : a) for (Rational x : r) s = s.add(x.multiply(x)); return s; }
}
