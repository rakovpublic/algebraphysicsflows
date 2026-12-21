package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.Arrays;

/** Session 97: exact dense linear algebra over Q used by the Session 97 builders (determinant, inverse, products, characteristic polynomial, inertia, Cayley rotations). */
public final class ExactAlgebra {
    private ExactAlgebra() {}
    public static Rational q(long a) { return Rational.of(a); }
    public static Rational q(long a, long b) { return Rational.of(a, b); }
    public static Rational[][] zero(int r, int c) { Rational[][] m = new Rational[r][c]; for (Rational[] x : m) Arrays.fill(x, Rational.ZERO); return m; }
    public static Rational[][] id(int n) { Rational[][] m = zero(n, n); for (int i = 0; i < n; i++) m[i][i] = Rational.ONE; return m; }
    public static Rational[][] diag(Rational... d) { Rational[][] m = zero(d.length, d.length); for (int i = 0; i < d.length; i++) m[i][i] = d[i]; return m; }
    public static Rational[][] mul(Rational[][] a, Rational[][] b) { int n = a.length, k = b.length, m = b[0].length; Rational[][] c = zero(n, m);
        for (int i = 0; i < n; i++) for (int l = 0; l < k; l++) { if (a[i][l].signum() == 0) continue; for (int j = 0; j < m; j++) c[i][j] = c[i][j].add(a[i][l].multiply(b[l][j])); } return c; }
    public static Rational[][] tr(Rational[][] a) { Rational[][] t = new Rational[a[0].length][a.length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) t[j][i] = a[i][j]; return t; }
    public static Rational[][] add(Rational[][] a, Rational[][] b) { Rational[][] c = new Rational[a.length][a[0].length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) c[i][j] = a[i][j].add(b[i][j]); return c; }
    public static Rational[][] scale(Rational s, Rational[][] a) { Rational[][] c = new Rational[a.length][a[0].length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) c[i][j] = s.multiply(a[i][j]); return c; }
    public static boolean eq(Rational[][] a, Rational[][] b) { if (a.length != b.length) return false; for (int i = 0; i < a.length; i++) if (!Arrays.equals(a[i], b[i])) return false; return true; }
    public static boolean symmetric(Rational[][] a) { for (int i = 0; i < a.length; i++) { if (a[i].length != a.length) return false; for (int j = 0; j < i; j++) if (!a[i][j].equals(a[j][i])) return false; } return true; }
    public static Rational det(Rational[][] a0) { int n = a0.length; Rational[][] a = new Rational[n][]; for (int i = 0; i < n; i++) a[i] = a0[i].clone(); Rational d = Rational.ONE;
        for (int c = 0; c < n; c++) { int p = -1; for (int r = c; r < n; r++) if (a[r][c].signum() != 0) { p = r; break; } if (p < 0) return Rational.ZERO;
            if (p != c) { Rational[] t = a[p]; a[p] = a[c]; a[c] = t; d = d.negate(); } d = d.multiply(a[c][c]);
            for (int r = c + 1; r < n; r++) { if (a[r][c].signum() == 0) continue; Rational f = a[r][c].divide(a[c][c]); for (int k = c; k < n; k++) a[r][k] = a[r][k].subtract(f.multiply(a[c][k])); } } return d; }
    public static Rational[][] inv(Rational[][] a0) { int n = a0.length; Rational[][] a = new Rational[n][2 * n];
        for (int i = 0; i < n; i++) for (int j = 0; j < 2 * n; j++) a[i][j] = j < n ? a0[i][j] : (j - n == i ? Rational.ONE : Rational.ZERO);
        for (int c = 0; c < n; c++) { int p = -1; for (int r = c; r < n; r++) if (a[r][c].signum() != 0) { p = r; break; } if (p < 0) throw new ArithmeticException("singular");
            Rational[] t = a[p]; a[p] = a[c]; a[c] = t; Rational piv = a[c][c]; for (int k = 0; k < 2 * n; k++) a[c][k] = a[c][k].divide(piv);
            for (int r = 0; r < n; r++) if (r != c && a[r][c].signum() != 0) { Rational f = a[r][c]; for (int k = 0; k < 2 * n; k++) a[r][k] = a[r][k].subtract(f.multiply(a[c][k])); } }
        Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) System.arraycopy(a[i], n, o[i], 0, n); return o; }
    public static int rank(Rational[][] a0) { int n = a0.length, m = a0[0].length; Rational[][] a = new Rational[n][]; for (int i = 0; i < n; i++) a[i] = a0[i].clone(); int r = 0;
        for (int c = 0; c < m && r < n; c++) { int p = -1; for (int i = r; i < n; i++) if (a[i][c].signum() != 0) { p = i; break; } if (p < 0) continue; Rational[] t = a[p]; a[p] = a[r]; a[r] = t;
            for (int i = r + 1; i < n; i++) if (a[i][c].signum() != 0) { Rational f = a[i][c].divide(a[r][c]); for (int k = c; k < m; k++) a[i][k] = a[i][k].subtract(f.multiply(a[r][k])); } r++; } return r; }
    /** Characteristic polynomial det(xI - A), coefficients c[0..n] of x^0..x^n (Faddeev-LeVerrier). */
    public static Rational[] charpoly(Rational[][] a) { int n = a.length; Rational[] c = new Rational[n + 1]; c[n] = Rational.ONE; Rational[][] m = zero(n, n);
        for (int k = 1; k <= n; k++) { Rational[][] am = mul(a, m); for (int i = 0; i < n; i++) am[i][i] = am[i][i].add(c[n - k + 1]); m = am; Rational[][] a2 = mul(a, m); Rational t = Rational.ZERO; for (int i = 0; i < n; i++) t = t.add(a2[i][i]);
            c[n - k] = t.divide(Rational.of(k)).negate(); } return c; }
    /** Inertia (n+, n-, n0) of a symmetric matrix: n0 from the zero-root multiplicity, n+ = Descartes sign changes (exact for real-rooted polynomials). */
    public static int[] inertia(Rational[][] a) { Rational[] c = charpoly(a); int z = 0; while (z < c.length && c[z].signum() == 0) z++; int changes = 0, last = 0;
        for (int i = z; i < c.length; i++) { int s = c[i].signum(); if (s == 0) continue; if (last != 0 && s != last) changes++; last = s; } int n = a.length; return new int[]{changes, n - z - changes, z}; }
    /** Rational orthogonal matrix (I - S)(I + S)^{-1} from a skew-symmetric S. */
    public static Rational[][] cayley(Rational[][] s) { int n = s.length; Rational[][] i = id(n); return mul(add(i, scale(Rational.of(-1), s)), inv(add(i, s))); }
    public static Rational[][] skew(int n, long... upper) { Rational[][] s = zero(n, n); int t = 0; for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) { Rational v = Rational.of(upper[t++ % upper.length]); s[i][j] = v; s[j][i] = v.negate(); } return s; }
    public static Rational dot(Rational[] a, Rational[] b) { Rational s = Rational.ZERO; for (int i = 0; i < a.length; i++) s = s.add(a[i].multiply(b[i])); return s; }
    public static Rational[] col(Rational[][] a, int j) { Rational[] c = new Rational[a.length]; for (int i = 0; i < a.length; i++) c[i] = a[i][j]; return c; }
    public static Rational[][] cols(Rational[][] a, int... js) { Rational[][] o = new Rational[a.length][js.length]; for (int i = 0; i < a.length; i++) for (int k = 0; k < js.length; k++) o[i][k] = a[i][js[k]]; return o; }
    public static Rational sumsq(Rational[] v) { return dot(v, v); }
    /** floor(log2) style certified square-root bracket is not provided: square roots are compared via squares only. */
    public static int signOf(Rational x) { return x.signum(); }
}
