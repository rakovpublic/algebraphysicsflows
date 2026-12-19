package mathematics.jordan;

import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 92 shared exact toolkit: rational matrices, characteristic polynomials (Faddeev-LeVerrier), polynomial gcd / square-free parts, Sturm root counting, the frozen
 * PR-DATA92 data sets (TS89, TS92, LCG, W90, SIMP3-89, SIMP4-92, ELL92) and rational pi bounds. No verdict is typed here.
 *
 * <p>Dimension convention (AD-121): every model dimension d below is the SPATIAL dimension n; spacetime D = d + 1; endpoint cap r &lt;= D - 4 = d - 3 (Rule 80).
 */
public final class Session92Base {
    private Session92Base() {}
    static final Rational Z = Rational.ZERO, ONE = Rational.ONE;

    // ================================================================== matrices
    static Rational[][] zeros(int r, int c) { Rational[][] m = new Rational[r][c]; for (Rational[] x : m) Arrays.fill(x, Z); return m; }
    static Rational[][] eye(int n) { Rational[][] m = zeros(n, n); for (int i = 0; i < n; i++) m[i][i] = ONE; return m; }
    static Rational[][] mul(Rational[][] a, Rational[][] b) { int n = a.length, k = b.length, m = b[0].length; Rational[][] o = zeros(n, m); for (int i = 0; i < n; i++) for (int l = 0; l < k; l++) { if (a[i][l].signum() == 0) continue; for (int j = 0; j < m; j++) o[i][j] = o[i][j].add(a[i][l].multiply(b[l][j])); } return o; }
    static Rational[][] add(Rational[][] a, Rational[][] b) { Rational[][] o = zeros(a.length, a[0].length); for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) o[i][j] = a[i][j].add(b[i][j]); return o; }
    static Rational[][] sub(Rational[][] a, Rational[][] b) { Rational[][] o = zeros(a.length, a[0].length); for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) o[i][j] = a[i][j].subtract(b[i][j]); return o; }
    static Rational[][] scale(Rational[][] a, Rational s) { Rational[][] o = zeros(a.length, a[0].length); for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) o[i][j] = a[i][j].multiply(s); return o; }
    static Rational[][] tp(Rational[][] a) { Rational[][] o = zeros(a[0].length, a.length); for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) o[j][i] = a[i][j]; return o; }
    static Rational tr(Rational[][] a) { Rational s = Z; for (int i = 0; i < a.length; i++) s = s.add(a[i][i]); return s; }
    static boolean eq(Rational[][] a, Rational[][] b) { if (a.length != b.length || a[0].length != b[0].length) return false; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) if (!a[i][j].equals(b[i][j])) return false; return true; }
    static boolean isZero(Rational[][] a) { for (Rational[] r : a) for (Rational x : r) if (x.signum() != 0) return false; return true; }
    static boolean symmetric(Rational[][] a) { return eq(a, tp(a)); }
    static Rational[][] diag(Rational... d) { Rational[][] m = zeros(d.length, d.length); for (int i = 0; i < d.length; i++) m[i][i] = d[i]; return m; }
    static Rational[][] col(Rational... v) { Rational[][] m = zeros(v.length, 1); for (int i = 0; i < v.length; i++) m[i][0] = v[i]; return m; }
    static Rational dot(Rational[] a, Rational[] b) { Rational s = Z; for (int i = 0; i < a.length; i++) s = s.add(a[i].multiply(b[i])); return s; }
    static Rational[] colOf(Rational[][] m, int j) { Rational[] o = new Rational[m.length]; for (int i = 0; i < m.length; i++) o[i] = m[i][j]; return o; }
    static Rational[][] fromCols(List<Rational[]> cs) { int n = cs.get(0).length; Rational[][] m = zeros(n, cs.size()); for (int j = 0; j < cs.size(); j++) for (int i = 0; i < n; i++) m[i][j] = cs.get(j)[i]; return m; }
    static Rational[][] sub(Rational[][] M, int[] idx) { Rational[][] o = zeros(idx.length, idx.length); for (int i = 0; i < idx.length; i++) for (int j = 0; j < idx.length; j++) o[i][j] = M[idx[i]][idx[j]]; return o; }
    static Rational[] rats(long... v) { Rational[] o = new Rational[v.length]; for (int i = 0; i < v.length; i++) o[i] = R(v[i]); return o; }

    /** Row echelon rank. */
    static int rank(Rational[][] a0) { if (a0.length == 0) return 0; Rational[][] a = new Rational[a0.length][]; for (int i = 0; i < a0.length; i++) a[i] = a0[i].clone(); int r = 0, n = a.length, m = a[0].length;
        for (int c = 0; c < m && r < n; c++) { int p = -1; for (int i = r; i < n; i++) if (a[i][c].signum() != 0) { p = i; break; } if (p < 0) continue; Rational[] t = a[p]; a[p] = a[r]; a[r] = t;
            for (int i = r + 1; i < n; i++) { if (a[i][c].signum() == 0) continue; Rational f = a[i][c].divide(a[r][c]); for (int j = c; j < m; j++) a[i][j] = a[i][j].subtract(f.multiply(a[r][j])); } r++; } return r; }
    static Rational det(Rational[][] a0) { int n = a0.length; Rational[][] a = new Rational[n][]; for (int i = 0; i < n; i++) a[i] = a0[i].clone(); Rational d = ONE;
        for (int c = 0; c < n; c++) { int p = -1; for (int i = c; i < n; i++) if (a[i][c].signum() != 0) { p = i; break; } if (p < 0) return Z; if (p != c) { Rational[] t = a[p]; a[p] = a[c]; a[c] = t; d = d.negate(); }
            d = d.multiply(a[c][c]); for (int i = c + 1; i < n; i++) { if (a[i][c].signum() == 0) continue; Rational f = a[i][c].divide(a[c][c]); for (int j = c; j < n; j++) a[i][j] = a[i][j].subtract(f.multiply(a[c][j])); } } return d; }
    static Rational[][] inv(Rational[][] a0) { int n = a0.length; Rational[][] a = new Rational[n][2 * n]; for (int i = 0; i < n; i++) { for (int j = 0; j < n; j++) { a[i][j] = a0[i][j]; a[i][n + j] = i == j ? ONE : Z; } }
        for (int c = 0; c < n; c++) { int p = -1; for (int i = c; i < n; i++) if (a[i][c].signum() != 0) { p = i; break; } need(p >= 0, "singular"); Rational[] t = a[p]; a[p] = a[c]; a[c] = t; Rational piv = a[c][c]; for (int j = 0; j < 2 * n; j++) a[c][j] = a[c][j].divide(piv);
            for (int i = 0; i < n; i++) { if (i == c || a[i][c].signum() == 0) continue; Rational f = a[i][c]; for (int j = 0; j < 2 * n; j++) a[i][j] = a[i][j].subtract(f.multiply(a[c][j])); } }
        Rational[][] o = zeros(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = a[i][n + j]; return o; }
    /** Orthogonal projector onto the column span of B (full column rank): B (B^T B)^-1 B^T. */
    static Rational[][] projector(Rational[][] B) { return mul(mul(B, inv(mul(tp(B), B))), tp(B)); }
    /** Rational orthogonal matrix: Cayley transform (I - S)(I + S)^-1 of the integer skew matrix S_ij = ((i + 2 j + seed) mod 5) - 2, i &lt; j. */
    static Rational[][] cayley(int n, int seed) { Rational[][] S = zeros(n, n); for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) { long a = Math.floorMod(i + 2 * j + seed, 5) - 2; S[i][j] = R(a); S[j][i] = R(-a); }
        return mul(sub(eye(n), S), inv(add(eye(n), S))); }
    /** Positive semidefinite test of a symmetric rational matrix: all principal minors &gt;= 0. */
    static boolean psd(Rational[][] A) { int n = A.length; for (int m = 1; m < (1 << n); m++) { int[] idx = new int[Integer.bitCount(m)]; int k = 0; for (int i = 0; i < n; i++) if (((m >> i) & 1) == 1) idx[k++] = i; if (det(sub(A, idx)).signum() < 0) return false; } return true; }
    /** Positive definite: leading principal minors &gt; 0 (Sylvester). */
    static boolean pd(Rational[][] A) { for (int k = 1; k <= A.length; k++) { int[] idx = new int[k]; for (int i = 0; i < k; i++) idx[i] = i; if (det(sub(A, idx)).signum() <= 0) return false; } return true; }

    // ================================================================== polynomials (coefficient arrays, index = degree)
    static Rational[] charPoly(Rational[][] A) { int n = A.length; Rational[] c = new Rational[n + 1]; c[n] = ONE; Rational[][] M = zeros(n, n);
        for (int k = 1; k <= n; k++) { M = add(mul(A, M), scale(eye(n), c[n - k + 1])); c[n - k] = tr(mul(A, M)).divide(R(-k)); } return c; }
    static Rational[] trim(Rational[] p) { int d = p.length - 1; while (d > 0 && p[d].signum() == 0) d--; return Arrays.copyOf(p, d + 1); }
    static int deg(Rational[] p) { p = trim(p); return p.length == 1 && p[0].signum() == 0 ? -1 : p.length - 1; }
    static Rational ev(Rational[] p, Rational x) { Rational s = Z; for (int i = p.length - 1; i >= 0; i--) s = s.multiply(x).add(p[i]); return s; }
    static Rational[] der(Rational[] p) { if (p.length <= 1) return new Rational[]{Z}; Rational[] o = new Rational[p.length - 1]; for (int i = 1; i < p.length; i++) o[i - 1] = p[i].multiply(R(i)); return o; }
    static Rational[] rem(Rational[] a, Rational[] b) { a = trim(a).clone(); b = trim(b); int db = b.length - 1; while (deg(a) >= db && deg(a) >= 0) { int da = deg(a); Rational f = a[da].divide(b[db]); for (int i = 0; i <= db; i++) a[da - db + i] = a[da - db + i].subtract(f.multiply(b[i])); a = trim(a); if (da == 0) break; } return trim(a); }
    static Rational[] quo(Rational[] a, Rational[] b) { a = trim(a).clone(); b = trim(b); int db = b.length - 1, da0 = deg(a); if (da0 < db) return new Rational[]{Z}; Rational[] q = new Rational[da0 - db + 1]; Arrays.fill(q, Z);
        while (deg(a) >= db && deg(a) >= 0) { int da = deg(a); Rational f = a[da].divide(b[db]); q[da - db] = f; for (int i = 0; i <= db; i++) a[da - db + i] = a[da - db + i].subtract(f.multiply(b[i])); a = trim(a); if (da == 0) break; } return trim(q); }
    static Rational[] monic(Rational[] p) { p = trim(p); Rational l = p[p.length - 1]; Rational[] o = new Rational[p.length]; for (int i = 0; i < p.length; i++) o[i] = p[i].divide(l); return o; }
    static Rational[] gcd(Rational[] a, Rational[] b) { a = trim(a); b = trim(b); while (deg(b) >= 0) { Rational[] r = rem(a, b); a = b; b = r; } return monic(a); }
    /** Simple spectrum iff gcd(p, p') is constant. */
    static boolean simple(Rational[][] A) { Rational[] p = charPoly(A); return deg(gcd(p, der(p))) == 0; }
    /** Sturm sequence. */
    static List<Rational[]> sturm(Rational[] p) { List<Rational[]> s = new ArrayList<>(); s.add(trim(p)); s.add(der(trim(p))); while (deg(s.get(s.size() - 1)) > 0) { Rational[] r = rem(s.get(s.size() - 2), s.get(s.size() - 1)); if (deg(r) < 0) break; Rational[] nr = new Rational[r.length]; for (int i = 0; i < r.length; i++) nr[i] = r[i].negate(); s.add(nr); } return s; }
    static int signChanges(List<Rational[]> s, Rational x) { int ch = 0, last = 0; for (Rational[] q : s) { int g = ev(q, x).signum(); if (g == 0) continue; if (last != 0 && g != last) ch++; last = g; } return ch; }
    /** Number of DISTINCT real roots of p in (a, b]. */
    static int roots(Rational[] p, Rational a, Rational b) { List<Rational[]> s = sturm(p); return signChanges(s, a) - signChanges(s, b); }
    static Rational bound(Rational[] p) { p = trim(p); Rational m = Z; for (int i = 0; i < p.length - 1; i++) { Rational q = p[i].divide(p[p.length - 1]); if (q.signum() < 0) q = q.negate(); if (q.compareTo(m) > 0) m = q; } return m.add(ONE); }
    /** Square-free decomposition (Yun): list f_1, f_2, ... with p = prod f_i^i (monic). */
    static List<Rational[]> yun(Rational[] p) { List<Rational[]> out = new ArrayList<>(); Rational[] a = monic(p), b = der(a), c = gcd(a, b), w = quo(a, c); Rational[] y = quo(b, c), z = sub(y, der(w));
        while (deg(w) > 0) { Rational[] g = gcd(w, z); out.add(g); w = quo(w, g); y = quo(z, g); z = sub(y, der(w)); } return out; }
    static Rational[] sub(Rational[] a, Rational[] b) { int n = Math.max(a.length, b.length); Rational[] o = new Rational[n]; for (int i = 0; i < n; i++) o[i] = (i < a.length ? a[i] : Z).subtract(i < b.length ? b[i] : Z); return trim(o); }
    /** Isolating interval (lo, hi] of the smallest real root of p (p with at least one real root). */
    static Rational[] smallestRoot(Rational[] p) { Rational B = bound(p), lo = B.negate(), hi = B; for (int it = 0; it < 400; it++) { if (roots(p, lo, hi) == 1 && roots(p, B.negate().subtract(ONE), lo) == 0) return new Rational[]{lo, hi}; Rational mid = lo.add(hi).divide(R(2)); if (roots(p, lo, mid) >= 1) hi = mid; else lo = mid; } return new Rational[]{lo, hi}; }
    /** Multiplicity of the smallest eigenvalue of a real symmetric matrix (exact: square-free decomposition + Sturm isolation). */
    static int minMult(Rational[][] A) { List<Rational[]> f = yun(charPoly(A)); Rational[][] iv = new Rational[f.size()][]; for (int i = 0; i < f.size(); i++) iv[i] = deg(f.get(i)) > 0 ? smallestRoot(f.get(i)) : null;
        for (int it = 0; it < 200; it++) { int best = -1; boolean clear = true; for (int i = 0; i < f.size(); i++) { if (iv[i] == null) continue; if (best < 0 || iv[i][1].compareTo(iv[best][1]) < 0) best = i; }
            for (int i = 0; i < f.size(); i++) if (iv[i] != null && i != best && iv[i][0].compareTo(iv[best][1]) < 0) clear = false; if (clear) return best + 1;
            for (int i = 0; i < f.size(); i++) if (iv[i] != null) { Rational mid = iv[i][0].add(iv[i][1]).divide(R(2)); if (roots(f.get(i), iv[i][0], mid) >= 1) iv[i][1] = mid; else iv[i][0] = mid; } } throw new IllegalStateException("minMult isolation"); }
    /** Number of eigenvalues (with multiplicity is not needed: distinct) strictly greater than x. */
    static int distinctAbove(Rational[][] A, Rational x) { Rational[] p = charPoly(A); return roots(p, x, bound(p)); }

    // ================================================================== pi bounds (Archimedes-type rational bounds, 333/106 &lt; pi &lt; 355/113)
    static final Rational PI_LO = R(333, 106), PI_HI = R(355, 113);
    /** Sign of c * pi^e - 1 decided with the rational bounds; 0 only if e = 0 and c = 1; Integer.MIN_VALUE if undecided. */
    static int signPiMinusOne(Rational c, int e) { if (e == 0) return c.compareTo(ONE); Rational lo = c, hi = c; for (int i = 0; i < Math.abs(e); i++) { lo = e > 0 ? lo.multiply(PI_LO) : lo.divide(PI_HI); hi = e > 0 ? hi.multiply(PI_HI) : hi.divide(PI_LO); }
        if (lo.compareTo(ONE) > 0) return 1; if (hi.compareTo(ONE) < 0) return -1; return Integer.MIN_VALUE; }
    /** Unit n-ball volume omega_n = c * pi^e with c rational: omega_n = pi^{n/2}/Gamma(n/2+1). */
    static Object[] omega(int n) { if (n % 2 == 0) { BigInteger f = BigInteger.ONE; for (int i = 2; i <= n / 2; i++) f = f.multiply(BigInteger.valueOf(i)); return new Object[]{Rational.of(BigInteger.ONE).divide(Rational.of(f)), n / 2}; }
        // odd n: omega_n = 2^n ((n-1)/2)! pi^{(n-1)/2} / n!
        BigInteger num = BigInteger.valueOf(2).pow(n), fac = BigInteger.ONE, nf = BigInteger.ONE; for (int i = 2; i <= (n - 1) / 2; i++) fac = fac.multiply(BigInteger.valueOf(i)); for (int i = 2; i <= n; i++) nf = nf.multiply(BigInteger.valueOf(i));
        return new Object[]{Rational.of(num.multiply(fac)).divide(Rational.of(nf)), (n - 1) / 2}; }

    // ================================================================== frozen data (PR-DATA92)
    static List<long[]> ts89(int d) { return Session85Transition.multisets(d); }
    static List<long[]> ts92(int d) { List<long[]> o = new ArrayList<>(); rec(d, 0, new long[d], 1, o); return o; }
    private static void rec(int d, int pos, long[] cur, int from, List<long[]> o) { if (pos == d) { o.add(cur.clone()); return; } for (int i = from; i <= 7; i++) { cur[pos] = i; rec(d, pos + 1, cur, i, o); } }
    static List<long[]> boxes(int d) { return d <= 4 ? ts89(d) : ts92(d); }
    static List<long[][]> lcg() { List<long[][]> o = new ArrayList<>(); for (long[][] S : Session90Update.lcgSample()) if (Session90Update.det3(S).signum() != 0) o.add(S); return o; }
    static final long[][] W90 = Session90Update.W90;
    static List<long[][]> simp3() { return Session89Cascade.simp3(); }
    /** SIMP4-92: LCG seed 92, 600 draws of 5 x 4 integer vertices, degenerate excluded. */
    static List<long[][]> simp4() { List<long[][]> o = new ArrayList<>(); long x = 92; for (int k = 0; k < 600; k++) { long[][] S = new long[5][4]; for (int i = 0; i < 5; i++) for (int j = 0; j < 4; j++) { x = (1103515245L * x + 12345L) % (1L << 31); S[i][j] = (x >> 16) % 31; }
            Rational[][] E = zeros(4, 4); for (int i = 0; i < 4; i++) for (int j = 0; j < 4; j++) E[i][j] = R(S[i + 1][j] - S[0][j]); if (det(E).signum() != 0) o.add(S); } return o; }
    static final long[][] ELL_AXES = {{1, 2, 3}, {2, 2, 3}, {1, 1, 2}, {1, 2, 3, 4}, {1, 1, 2, 3}, {2, 3, 3, 5}, {1, 2, 3, 4, 5}, {1, 1, 2, 2, 3}, {1, 2, 3, 4, 5, 6}};
    static final int[] ELL_SEEDS = {0, 1, 2};
    /** ELL92 covariance of the uniform solid ellipsoid: Q diag(a^2) Q^T / (n + 2). */
    static Rational[][] ellCov(long[] a, int seed) { int n = a.length; Rational[][] Q = cayley(n, seed), D = zeros(n, n); for (int i = 0; i < n; i++) D[i][i] = R(a[i] * a[i], n + 2); return mul(mul(Q, D), tp(Q)); }
    static Rational[][] boxCov(long[] l) { Rational[][] M = zeros(l.length, l.length); for (int i = 0; i < l.length; i++) M[i][i] = R(l[i] * l[i], 12); return M; }

    // ================================================================== combinatorics
    static List<int[]> subsets(int n, int r) { List<int[]> o = new ArrayList<>(); for (int m = 0; m < (1 << n); m++) if (Integer.bitCount(m) == r) { int[] s = new int[r]; int k = 0; for (int i = 0; i < n; i++) if (((m >> i) & 1) == 1) s[k++] = i; o.add(s); } return o; }
    static int mask(int[] s) { int m = 0; for (int i : s) m |= 1 << i; return m; }
    static List<int[]> perms(int n) { List<int[]> o = new ArrayList<>(); permRec(new int[n], new boolean[n], 0, o); return o; }
    private static void permRec(int[] p, boolean[] used, int k, List<int[]> o) { if (k == p.length) { o.add(p.clone()); return; } for (int i = 0; i < p.length; i++) if (!used[i]) { used[i] = true; p[k] = i; permRec(p, used, k + 1, o); used[i] = false; } }
    static int sgn(int[] p) { int s = 1; for (int i = 0; i < p.length; i++) for (int j = i + 1; j < p.length; j++) if (p[i] > p[j]) s = -s; return s; }
    static long fact(int n) { long f = 1; for (int i = 2; i <= n; i++) f *= i; return f; }
    /** Partitions of n into ordered positive parts (compositions). */
    static List<int[]> compositions(int n) { List<int[]> o = new ArrayList<>(); for (int m = 0; m < (1 << (n - 1)); m++) { List<Integer> parts = new ArrayList<>(); int c = 1; for (int i = 0; i < n - 1; i++) { if (((m >> i) & 1) == 1) { parts.add(c); c = 1; } else c++; } parts.add(c); int[] a = new int[parts.size()]; for (int i = 0; i < a.length; i++) a[i] = parts.get(i); o.add(a); } return o; }
    /** Integer partitions of n (non-increasing parts). */
    static List<int[]> partitions(int n) { List<int[]> o = new ArrayList<>(); partRec(n, n, new ArrayList<>(), o); return o; }
    private static void partRec(int n, int max, List<Integer> cur, List<int[]> o) { if (n == 0) { int[] a = new int[cur.size()]; for (int i = 0; i < a.length; i++) a[i] = cur.get(i); o.add(a); return; } for (int k = Math.min(n, max); k >= 1; k--) { cur.add(k); partRec(n - k, k, cur, o); cur.remove(cur.size() - 1); } }
    static Rational[] sortedR(long[] l) { long[] s = l.clone(); Arrays.sort(s); return rats(s); }
}
