package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 69 (T2795, T2803, T2826): dense exact linear algebra over the Gaussian rationals Q(i) on top of the existing
 * {@link RationalComplex} scalar. Vectors are RationalComplex[], matrices RationalComplex[rows][cols]. Ranks, kernels and images are
 * computed by exact Gaussian elimination over Q(i) (a field), never by floating point.
 */
public final class Qi {
    private Qi() {}
    public static final RationalComplex ZERO = new RationalComplex(Rational.ZERO, Rational.ZERO);
    public static final RationalComplex ONE = new RationalComplex(Rational.ONE, Rational.ZERO);
    public static final RationalComplex I = new RationalComplex(Rational.ZERO, Rational.ONE);
    public static RationalComplex of(Rational re) { return new RationalComplex(re, Rational.ZERO); }
    public static RationalComplex of(long a, long b) { return new RationalComplex(Rational.of(a), Rational.of(b)); }
    public static RationalComplex scale(RationalComplex z, Rational q) { return new RationalComplex(z.real.multiply(q), z.imaginary.multiply(q)); }
    public static boolean isZero(RationalComplex z) { return z.real.signum() == 0 && z.imaginary.signum() == 0; }

    public static RationalComplex[] zeros(int n) { RationalComplex[] v = new RationalComplex[n]; Arrays.fill(v, ZERO); return v; }
    public static RationalComplex[] unit(int n, int i) { RationalComplex[] v = zeros(n); v[i] = ONE; return v; }
    public static RationalComplex[][] zero(int r, int c) { RationalComplex[][] m = new RationalComplex[r][c]; for (RationalComplex[] row : m) Arrays.fill(row, ZERO); return m; }
    public static RationalComplex[][] identity(int n) { RationalComplex[][] m = zero(n, n); for (int i = 0; i < n; i++) m[i][i] = ONE; return m; }
    public static RationalComplex[] add(RationalComplex[] a, RationalComplex[] b) { check(a.length == b.length); RationalComplex[] o = new RationalComplex[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].add(b[i]); return o; }
    public static RationalComplex[] sub(RationalComplex[] a, RationalComplex[] b) { check(a.length == b.length); RationalComplex[] o = new RationalComplex[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].subtract(b[i]); return o; }
    public static RationalComplex[] scale(RationalComplex[] a, RationalComplex s) { RationalComplex[] o = new RationalComplex[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].multiply(s); return o; }
    public static RationalComplex[] conj(RationalComplex[] a) { RationalComplex[] o = new RationalComplex[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].conjugate(); return o; }
    public static boolean isZero(RationalComplex[] a) { for (RationalComplex z : a) if (!isZero(z)) return false; return true; }
    public static boolean equal(RationalComplex[] a, RationalComplex[] b) { return Arrays.equals(a, b); }
    public static RationalComplex dot(RationalComplex[] a, RationalComplex[] b) { RationalComplex s = ZERO; for (int i = 0; i < a.length; i++) if (!isZero(a[i]) && !isZero(b[i])) s = s.add(a[i].multiply(b[i])); return s; }

    public static RationalComplex[][] mul(RationalComplex[][] a, RationalComplex[][] b) {
        int r = a.length, k = b.length, c = b[0].length; check(a[0].length == k);
        RationalComplex[][] o = zero(r, c);
        for (int i = 0; i < r; i++) for (int t = 0; t < k; t++) { if (isZero(a[i][t])) continue; for (int j = 0; j < c; j++) if (!isZero(b[t][j])) o[i][j] = o[i][j].add(a[i][t].multiply(b[t][j])); }
        return o;
    }
    public static RationalComplex[] apply(RationalComplex[][] a, RationalComplex[] v) {
        check(a[0].length == v.length); RationalComplex[] o = zeros(a.length);
        for (int i = 0; i < a.length; i++) for (int j = 0; j < v.length; j++) if (!isZero(a[i][j]) && !isZero(v[j])) o[i] = o[i].add(a[i][j].multiply(v[j]));
        return o;
    }
    public static RationalComplex[][] add(RationalComplex[][] a, RationalComplex[][] b) { RationalComplex[][] o = new RationalComplex[a.length][]; for (int i = 0; i < a.length; i++) o[i] = add(a[i], b[i]); return o; }
    public static RationalComplex[][] sub(RationalComplex[][] a, RationalComplex[][] b) { RationalComplex[][] o = new RationalComplex[a.length][]; for (int i = 0; i < a.length; i++) o[i] = sub(a[i], b[i]); return o; }
    public static RationalComplex[][] scale(RationalComplex[][] a, RationalComplex s) { RationalComplex[][] o = new RationalComplex[a.length][]; for (int i = 0; i < a.length; i++) o[i] = scale(a[i], s); return o; }
    public static RationalComplex[][] scale(RationalComplex[][] a, Rational s) { return scale(a, of(s)); }
    public static RationalComplex[][] conj(RationalComplex[][] a) { RationalComplex[][] o = new RationalComplex[a.length][]; for (int i = 0; i < a.length; i++) o[i] = conj(a[i]); return o; }
    public static RationalComplex[][] transpose(RationalComplex[][] a) { RationalComplex[][] o = new RationalComplex[a[0].length][a.length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) o[j][i] = a[i][j]; return o; }
    public static RationalComplex[][] adjoint(RationalComplex[][] a) { return conj(transpose(a)); }
    public static RationalComplex trace(RationalComplex[][] a) { RationalComplex s = ZERO; for (int i = 0; i < a.length; i++) s = s.add(a[i][i]); return s; }
    public static boolean isZero(RationalComplex[][] a) { for (RationalComplex[] r : a) if (!isZero(r)) return false; return true; }
    public static boolean equal(RationalComplex[][] a, RationalComplex[][] b) { return Arrays.deepEquals(a, b); }
    public static RationalComplex[][] commutator(RationalComplex[][] a, RationalComplex[][] b) { return sub(mul(a, b), mul(b, a)); }
    public static RationalComplex[][] columns(List<RationalComplex[]> cols, int n) { RationalComplex[][] m = zero(n, cols.size()); for (int j = 0; j < cols.size(); j++) for (int i = 0; i < n; i++) m[i][j] = cols.get(j)[i]; return m; }
    public static RationalComplex[] column(RationalComplex[][] m, int j) { RationalComplex[] v = new RationalComplex[m.length]; for (int i = 0; i < m.length; i++) v[i] = m[i][j]; return v; }
    public static RationalComplex[][] fromRational(Rational[][] r) { RationalComplex[][] m = new RationalComplex[r.length][r[0].length]; for (int i = 0; i < r.length; i++) for (int j = 0; j < r[0].length; j++) m[i][j] = of(r[i][j]); return m; }
    public static boolean isRational(RationalComplex[][] m) { for (RationalComplex[] r : m) for (RationalComplex z : r) if (z.imaginary.signum() != 0) return false; return true; }

    /** Reduced row echelon form over Q(i); returns pivot columns, and replaces a by its RREF. */
    public static List<Integer> rref(RationalComplex[][] a) {
        int rows = a.length, cols = rows == 0 ? 0 : a[0].length, r = 0; List<Integer> piv = new ArrayList<>();
        for (int c = 0; c < cols && r < rows; c++) {
            int p = -1; for (int i = r; i < rows; i++) if (!isZero(a[i][c])) { p = i; break; }
            if (p < 0) continue;
            RationalComplex[] t = a[p]; a[p] = a[r]; a[r] = t;
            RationalComplex inv = ONE.divide(a[r][c]); for (int j = c; j < cols; j++) a[r][j] = a[r][j].multiply(inv);
            for (int i = 0; i < rows; i++) { if (i == r || isZero(a[i][c])) continue; RationalComplex f = a[i][c]; for (int j = c; j < cols; j++) if (!isZero(a[r][j])) a[i][j] = a[i][j].subtract(f.multiply(a[r][j])); }
            piv.add(c); r++;
        }
        return piv;
    }
    public static RationalComplex[][] copy(RationalComplex[][] a) { RationalComplex[][] o = new RationalComplex[a.length][]; for (int i = 0; i < a.length; i++) o[i] = a[i].clone(); return o; }
    public static int rank(RationalComplex[][] a) { return a.length == 0 ? 0 : rref(copy(a)).size(); }
    /** Exact kernel basis over Q(i). */
    public static List<RationalComplex[]> kernel(RationalComplex[][] a) {
        int n = a[0].length; RationalComplex[][] b = copy(a); List<Integer> piv = rref(b); List<RationalComplex[]> out = new ArrayList<>();
        Set<Integer> ps = new HashSet<>(piv);
        for (int f = 0; f < n; f++) { if (ps.contains(f)) continue; RationalComplex[] x = zeros(n); x[f] = ONE; for (int k = 0; k < piv.size(); k++) x[piv.get(k)] = b[k][f].negate(); out.add(x); }
        return out;
    }
    /** Exact image (column space) basis over Q(i): the pivot columns of a. */
    public static List<RationalComplex[]> image(RationalComplex[][] a) { List<Integer> piv = rref(copy(a)); List<RationalComplex[]> out = new ArrayList<>(); for (int c : piv) out.add(column(a, c)); return out; }
    /** Solve B c = v exactly for a full-column-rank B; throws if v is not in the image. */
    public static RationalComplex[] solve(RationalComplex[][] b, RationalComplex[] v) {
        int n = b.length, k = b[0].length; RationalComplex[][] aug = zero(n, k + 1);
        for (int i = 0; i < n; i++) { for (int j = 0; j < k; j++) aug[i][j] = b[i][j]; aug[i][k] = v[i]; }
        List<Integer> piv = rref(aug);
        if (piv.contains(k)) throw MathFailure.undefined("Vector is not in the column space");
        if (piv.size() != k) throw MathFailure.undefined("Basis matrix must have full column rank");
        RationalComplex[] c = zeros(k); for (int r = 0; r < piv.size(); r++) c[piv.get(r)] = aug[r][k]; return c;
    }
    /** Realification: z=a+ib acts on R^{2n}=(Re,Im) as [[A,-B],[B,A]]. */
    public static Rational[][] realify(RationalComplex[][] m) {
        int r = m.length, c = m[0].length; Rational[][] o = new Rational[2 * r][2 * c];
        for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) { o[i][j] = m[i][j].real; o[i][c + j] = m[i][j].imaginary.negate(); o[r + i][j] = m[i][j].imaginary; o[r + i][c + j] = m[i][j].real; }
        return o;
    }
    public static Rational[] realify(RationalComplex[] v) { Rational[] o = new Rational[2 * v.length]; for (int i = 0; i < v.length; i++) { o[i] = v[i].real; o[v.length + i] = v[i].imaginary; } return o; }
    public static Rational[] flattenRealified(RationalComplex[][] m) { int r = m.length, c = m[0].length; Rational[] o = new Rational[2 * r * c]; int k = 0; for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) { o[k] = m[i][j].real; o[r * c + k] = m[i][j].imaginary; k++; } return o; }
    public static RationalComplex[][] unflattenRealified(Rational[] f, int r, int c) { RationalComplex[][] m = zero(r, c); int k = 0; for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) { m[i][j] = new RationalComplex(f[k], f[r * c + k]); k++; } return m; }
    public static RationalMatrix toMatrix(Rational[][] a) { return new RationalMatrix(a); }
    static void check(boolean b) { if (!b) throw MathFailure.invalid("Dimension mismatch in exact Q(i) linear algebra"); }
}
