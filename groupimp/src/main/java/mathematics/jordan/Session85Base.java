package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.*;

/**
 * Session 85 (T5511-T5680) shared exact helpers: rational linear algebra (rank, kernel), univariate rational polynomials (Yun square-free
 * decomposition, Sturm counts) and small utilities. No CCDR content, no expected output.
 */
final class Session85Base {
    private Session85Base() {}
    static Rational R(long v) { return Rational.of(v); }
    static Rational R(long a, long b) { return Rational.of(a, b); }
    static void need(boolean b, String m) { if (!b) throw MathFailure.invalid(m); }
    /** No-argument ops accept [] or [0]. */
    static void noArg(int[] a, String name) { need(a.length == 0 || (a.length == 1 && a[0] == 0), name + " takes [] or [0]"); }
    static int[] ints(mathematics.linear.RationalVector v, String msg) { return Session69Certificates.ints(v, -1, msg); }
    static Session69Certificates.Table table() { return new Session69Certificates.Table(); }
    static long sha48(String s) { try { byte[] h = MessageDigest.getInstance("SHA-256").digest(s.getBytes(java.nio.charset.StandardCharsets.UTF_8)); long o = 0; for (int i = 0; i < 6; i++) o = (o << 8) | (h[i] & 0xff); return o; } catch (Exception e) { throw new IllegalStateException(e); } }

    // ------------------------------------------------------------------ rational linear algebra
    static Rational[][] copy(Rational[][] a) { Rational[][] o = new Rational[a.length][]; for (int i = 0; i < a.length; i++) o[i] = a[i].clone(); return o; }
    static Rational[][] zeros(int r, int c) { Rational[][] m = new Rational[r][c]; for (Rational[] x : m) Arrays.fill(x, Rational.ZERO); return m; }
    /** Row-reduce in place; returns pivot columns. */
    static List<Integer> rref(Rational[][] m) { int rows = m.length, cols = rows == 0 ? 0 : m[0].length, r = 0; List<Integer> piv = new ArrayList<>();
        for (int c = 0; c < cols && r < rows; c++) { int p = -1; for (int i = r; i < rows; i++) if (m[i][c].signum() != 0) { p = i; break; } if (p < 0) continue;
            Rational[] t = m[p]; m[p] = m[r]; m[r] = t; Rational inv = Rational.ONE.divide(m[r][c]); for (int j = c; j < cols; j++) m[r][j] = m[r][j].multiply(inv);
            for (int i = 0; i < rows; i++) if (i != r && m[i][c].signum() != 0) { Rational f = m[i][c]; for (int j = c; j < cols; j++) if (m[r][j].signum() != 0) m[i][j] = m[i][j].subtract(f.multiply(m[r][j])); }
            piv.add(c); r++; }
        return piv; }
    static int rank(Rational[][] a) { return a.length == 0 ? 0 : rref(copy(a)).size(); }
    static int rankRows(List<Rational[]> rows, int cols) { if (rows.isEmpty()) return 0; Rational[][] m = new Rational[rows.size()][]; for (int i = 0; i < m.length; i++) m[i] = rows.get(i).clone(); return rref(m).size(); }
    static List<Rational[]> kernel(Rational[][] a, int cols) { Rational[][] m = copy(a); List<Integer> piv = a.length == 0 ? new ArrayList<>() : rref(m); List<Rational[]> out = new ArrayList<>(); Set<Integer> ps = new HashSet<>(piv);
        for (int f = 0; f < cols; f++) { if (ps.contains(f)) continue; Rational[] v = new Rational[cols]; Arrays.fill(v, Rational.ZERO); v[f] = Rational.ONE; for (int i = 0; i < piv.size(); i++) v[piv.get(i)] = m[i][f].negate(); out.add(v); }
        return out; }
    static Rational[][] mul(Rational[][] a, Rational[][] b) { int n = a.length, k = b.length, m = b[0].length; Rational[][] o = zeros(n, m); for (int i = 0; i < n; i++) for (int t = 0; t < k; t++) if (a[i][t].signum() != 0) for (int j = 0; j < m; j++) if (b[t][j].signum() != 0) o[i][j] = o[i][j].add(a[i][t].multiply(b[t][j])); return o; }
    static Rational[][] tr(Rational[][] a) { Rational[][] o = new Rational[a[0].length][a.length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) o[j][i] = a[i][j]; return o; }
    static Rational[][] idm(int n) { Rational[][] m = zeros(n, n); for (int i = 0; i < n; i++) m[i][i] = Rational.ONE; return m; }
    static Rational trace(Rational[][] a) { Rational s = Rational.ZERO; for (int i = 0; i < a.length; i++) s = s.add(a[i][i]); return s; }
    static boolean eq(Rational[][] a, Rational[][] b) { return Arrays.deepEquals(a, b); }

    /** Rank modulo the prime p of an integer matrix (screening and upper bounds for kernels only). */
    /** Rank modulo a prime p < 2^31 (plain long arithmetic: products stay below 2^62). */
    static int rankMod(long[][] M, int cols, long p) { need(p > 2 && p < (1L << 31), "prime below 2^31"); long[][] m = new long[M.length][]; for (int i = 0; i < M.length; i++) { m[i] = new long[cols]; for (int j = 0; j < cols; j++) m[i][j] = Math.floorMod(M[i][j], p); } int r = 0;
        for (int c = 0; c < cols && r < m.length; c++) { int pv = -1; for (int i = r; i < m.length; i++) if (m[i][c] != 0) { pv = i; break; } if (pv < 0) continue; long[] t = m[pv]; m[pv] = m[r]; m[r] = t; long inv = powmod(m[r][c], p - 2, p);
            for (int j = c; j < cols; j++) m[r][j] = m[r][j] * inv % p;
            for (int i = 0; i < m.length; i++) if (i != r && m[i][c] != 0) { long f = m[i][c]; long[] row = m[i], piv = m[r]; for (int j = c; j < cols; j++) if (piv[j] != 0) { long x = (row[j] - f * piv[j]) % p; row[j] = x < 0 ? x + p : x; } } r++; }
        return r; }
    static long mulmod(long a, long b, long p) { return Math.floorMod(a, p) * Math.floorMod(b, p) % p; }
    static long powmod(long a, long e, long p) { long r = 1, b = Math.floorMod(a, p); while (e > 0) { if ((e & 1) == 1) r = r * b % p; b = b * b % p; e >>= 1; } return r; }

    // ------------------------------------------------------------------ univariate rational polynomials (coefficient i = degree i)
    static Rational[] trim(Rational[] p) { int d = p.length - 1; while (d > 0 && p[d].signum() == 0) d--; return Arrays.copyOf(p, d + 1); }
    static int deg(Rational[] p) { p = trim(p); return p.length == 1 && p[0].signum() == 0 ? -1 : p.length - 1; }
    static Rational[] padd(Rational[] a, Rational[] b) { Rational[] o = new Rational[Math.max(a.length, b.length)]; for (int i = 0; i < o.length; i++) o[i] = (i < a.length ? a[i] : Rational.ZERO).add(i < b.length ? b[i] : Rational.ZERO); return trim(o); }
    static Rational[] pscale(Rational[] a, Rational s) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].multiply(s); return trim(o); }
    static Rational[] pmul(Rational[] a, Rational[] b) { Rational[] o = new Rational[a.length + b.length - 1]; Arrays.fill(o, Rational.ZERO); for (int i = 0; i < a.length; i++) for (int j = 0; j < b.length; j++) o[i + j] = o[i + j].add(a[i].multiply(b[j])); return trim(o); }
    static Rational[][] pdivmod(Rational[] a, Rational[] b) { a = trim(a); b = trim(b); int db = deg(b); need(db >= 0, "division by zero polynomial"); Rational[] r = a.clone(); int dq = Math.max(0, a.length - b.length + 1); Rational[] q = new Rational[Math.max(1, dq)]; Arrays.fill(q, Rational.ZERO);
        while (deg(r) >= db) { int dr = deg(r); Rational c = r[dr].divide(b[db]); q[dr - db] = c; for (int i = 0; i <= db; i++) r[dr - db + i] = r[dr - db + i].subtract(c.multiply(b[i])); r = trim(r); if (deg(r) < 0) break; }
        return new Rational[][]{trim(q), trim(r)}; }
    static Rational[] monic(Rational[] p) { p = trim(p); return pscale(p, Rational.ONE.divide(p[p.length - 1])); }
    static Rational[] pgcd(Rational[] a, Rational[] b) { a = trim(a); b = trim(b); while (deg(b) >= 0) { Rational[] r = pdivmod(a, b)[1]; a = b; b = r; } return deg(a) < 0 ? a : monic(a); }
    static Rational[] pder(Rational[] p) { if (p.length == 1) return new Rational[]{Rational.ZERO}; Rational[] o = new Rational[p.length - 1]; for (int i = 1; i < p.length; i++) o[i - 1] = p[i].multiply(R(i)); return trim(o); }
    static Rational peval(Rational[] p, Rational x) { Rational s = Rational.ZERO; for (int i = p.length - 1; i >= 0; i--) s = s.multiply(x).add(p[i]); return s; }
    /** Characteristic polynomial det(t I - A) by Faddeev-LeVerrier (exact). */
    static Rational[] charPoly(Rational[][] A) { int n = A.length; Rational[] c = new Rational[n + 1]; c[n] = Rational.ONE; Rational[][] M = zeros(n, n);
        for (int k = 1; k <= n; k++) { Rational[][] AM = mul(A, M); for (int i = 0; i < n; i++) AM[i][i] = AM[i][i].add(c[n - k + 1]); M = AM; Rational[][] AMk = mul(A, M); c[n - k] = trace(AMk).negate().divide(R(k)); }
        return c; }
    /** Yun square-free decomposition: list a_1, a_2, ... with p = c * prod a_i^i. */
    static List<Rational[]> yun(Rational[] p) { p = monic(p); List<Rational[]> out = new ArrayList<>(); Rational[] a = pgcd(p, pder(p)); Rational[] b = pdivmod(p, a)[0]; Rational[] c = pdivmod(pder(p), a)[0]; Rational[] d = padd(c, pscale(pder(b), R(-1)));
        while (deg(b) > 0) { Rational[] g = pgcd(b, d); out.add(g); b = pdivmod(b, g)[0]; c = pdivmod(d, g)[0]; d = padd(c, pscale(pder(b), R(-1))); }
        return out; }
    static List<Rational[]> sturm(Rational[] p) { List<Rational[]> s = new ArrayList<>(); s.add(trim(p)); s.add(pder(trim(p))); while (deg(s.get(s.size() - 1)) > 0) { Rational[] r = pdivmod(s.get(s.size() - 2), s.get(s.size() - 1))[1]; if (deg(r) < 0) break; s.add(pscale(r, R(-1))); } return s; }
    static int signChanges(List<Rational[]> s, Rational x) { int ch = 0, last = 0; for (Rational[] q : s) { int sg = peval(q, x).signum(); if (sg == 0) continue; if (last != 0 && sg != last) ch++; last = sg; } return ch; }
    /** Number of distinct real roots of a square-free p in (lo, hi]. */
    static int rootsIn(List<Rational[]> s, Rational lo, Rational hi) { return signChanges(s, lo) - signChanges(s, hi); }
    static Rational cauchy(Rational[] p) { p = monic(p); Rational m = Rational.ZERO; for (int i = 0; i < p.length - 1; i++) { Rational a = p[i].signum() < 0 ? p[i].negate() : p[i]; if (a.compareTo(m) > 0) m = a; } return m.add(Rational.ONE); }
    /** Multiplicity of the smallest real root of p (all roots real, e.g. a symmetric characteristic polynomial), certified by Yun + Sturm. Returns {multiplicity, sturm evaluations}. */
    static int[] lowestRootMultiplicity(Rational[] p) { List<Rational[]> parts = yun(p); Rational B = cauchy(p); Rational lo = B.negate().subtract(Rational.ONE); int bestI = -1; Rational[] bestIv = null; int evals = 0;
        // isolate the smallest root of each part by bisection until all intervals are pairwise ordered
        List<Rational[]> iv = new ArrayList<>(); List<List<Rational[]>> st = new ArrayList<>();
        for (Rational[] a : parts) { if (deg(a) <= 0) { iv.add(null); st.add(null); continue; } List<Rational[]> s = sturm(a); st.add(s); Rational l = lo, h = B.add(Rational.ONE); iv.add(new Rational[]{l, h}); }
        for (int round = 0; round < 400; round++) {
            for (int i = 0; i < parts.size(); i++) { if (iv.get(i) == null) continue; Rational[] I = iv.get(i); Rational mid = I[0].add(I[1]).divide(R(2)); evals++; if (rootsIn(st.get(i), I[0], mid) > 0) I[1] = mid; else I[0] = mid; }
            // decided if one interval lies strictly below all others
            int cand = -1; for (int i = 0; i < parts.size(); i++) { if (iv.get(i) == null) continue; boolean below = true; for (int j = 0; j < parts.size(); j++) if (j != i && iv.get(j) != null && iv.get(i)[1].compareTo(iv.get(j)[0]) >= 0) below = false; if (below) cand = i; }
            int nonNull = 0; for (Rational[] I : iv) if (I != null) nonNull++;
            if (cand >= 0 || nonNull == 1) { if (nonNull == 1) for (int i = 0; i < iv.size(); i++) if (iv.get(i) != null) cand = i; bestI = cand; bestIv = iv.get(cand); break; } }
        need(bestI >= 0, "lowest root isolation failed");
        return new int[]{bestI + 1, evals}; }
    static int pexpBits(Rational[] p) { int b = 0; for (Rational r : p) b = Math.max(b, r.numerator().bitLength() + r.denominator().bitLength()); return b; }

    // ------------------------------------------------------------------ Gaussian rationals
    static RationalComplex cq(long v) { return Qi.of(Rational.of(v)); }
    static RationalComplex cq(Rational v) { return Qi.of(v); }
    static RationalComplex[][] qmul(RationalComplex[][] a, RationalComplex[][] b) { return Qi.mul(a, b); }
    static RationalComplex[][] qid(int n) { return Qi.identity(n); }
}
