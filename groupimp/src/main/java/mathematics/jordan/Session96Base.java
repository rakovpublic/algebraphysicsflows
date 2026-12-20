package mathematics.jordan;

import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 96 shared exact kernels: univariate polynomials over Q (descending coefficients), Sturm root isolation and multiplicities, rational symmetric matrices,
 * Cayley rotations, the quadratic field Q(sqrt 2) and Hermitian matrices over Q(i). No session conclusion, target value or verdict lives here (Rule 146, layer 1).
 */
public final class Session96Base {
    private Session96Base() {}
    static final Rational ZERO = Rational.ZERO, ONE = Rational.ONE;
    static Rational R(long a) { return Rational.of(a); }
    static Rational R(long a, long b) { return Rational.of(a, b); }
    static Rational abs(Rational x) { return x.signum() < 0 ? x.negate() : x; }
    static Rational max(Rational a, Rational b) { return a.compareTo(b) >= 0 ? a : b; }
    static Rational min(Rational a, Rational b) { return a.compareTo(b) <= 0 ? a : b; }

    // ------------------------------------------------------------------ polynomials (descending coefficients, p[0] leading)
    static Rational[] trim(Rational[] p) { int i = 0; while (i < p.length - 1 && p[i].signum() == 0) i++; return Arrays.copyOfRange(p, i, p.length); }
    static int deg(Rational[] p) { p = trim(p); return p.length == 1 && p[0].signum() == 0 ? -1 : p.length - 1; }
    static Rational eval(Rational[] p, Rational x) { Rational r = ZERO; for (Rational a : p) r = r.multiply(x).add(a); return r; }
    static Rational[] deriv(Rational[] p) { int n = p.length - 1; if (n <= 0) return new Rational[]{ZERO}; Rational[] d = new Rational[n]; for (int i = 0; i < n; i++) d[i] = p[i].multiply(R(n - i)); return d; }
    static Rational[] rem(Rational[] a, Rational[] b) { a = trim(a); b = trim(b); Rational[] r = a.clone(); int db = b.length - 1;
        while (deg(r) >= db && deg(r) >= 0) { r = trim(r); Rational f = r[0].divide(b[0]); Rational[] nr = new Rational[r.length - 1]; for (int i = 1; i < r.length; i++) nr[i - 1] = r[i].subtract(i < b.length ? f.multiply(b[i]) : ZERO); if (nr.length == 0) return new Rational[]{ZERO}; r = nr; }
        return trim(r); }
    static Rational[] quo(Rational[] a, Rational[] b) { a = trim(a); b = trim(b); int dq = a.length - b.length; if (dq < 0) return new Rational[]{ZERO}; Rational[] q = new Rational[dq + 1]; Rational[] r = a.clone();
        for (int k = 0; k <= dq; k++) { Rational f = r[k].divide(b[0]); q[k] = f; for (int j = 0; j < b.length; j++) r[k + j] = r[k + j].subtract(f.multiply(b[j])); } return q; }
    static Rational[] monic(Rational[] p) { p = trim(p); Rational l = p[0]; Rational[] o = new Rational[p.length]; for (int i = 0; i < p.length; i++) o[i] = p[i].divide(l); return o; }
    static Rational[] gcd(Rational[] a, Rational[] b) { a = trim(a); b = trim(b); while (deg(b) >= 0) { Rational[] r = rem(a, b); a = b; b = r; } return deg(a) < 0 ? a : monic(a); }
    static Rational[] squarefree(Rational[] p) { Rational[] g = gcd(p, deriv(p)); return deg(g) <= 0 ? monic(p) : monic(quo(p, g)); }
    static List<Rational[]> sturm(Rational[] p) { List<Rational[]> s = new ArrayList<>(); s.add(trim(p)); s.add(trim(deriv(p)));
        while (deg(s.get(s.size() - 1)) > 0) { Rational[] r = rem(s.get(s.size() - 2), s.get(s.size() - 1)); if (deg(r) < 0) break; Rational[] n = new Rational[r.length]; for (int i = 0; i < r.length; i++) n[i] = r[i].negate(); s.add(n); } return s; }
    static int changes(List<Rational[]> s, Rational x) { int ch = 0, last = 0; for (Rational[] p : s) { int sg = eval(p, x).signum(); if (sg == 0) continue; if (last != 0 && sg != last) ch++; last = sg; } return ch; }
    /** Number of distinct real roots of the squarefree polynomial q in (a, b] (Sturm). */
    static int count(Rational[] q, Rational a, Rational b) { List<Rational[]> s = sturm(q); return changes(s, a) - changes(s, b); }
    /** Cauchy bound for the absolute value of every root. */
    static Rational bound(Rational[] p) { p = trim(p); Rational m = ZERO; for (int i = 1; i < p.length; i++) { Rational x = abs(p[i].divide(p[0])); if (x.compareTo(m) > 0) m = x; } return m.add(ONE); }
    /** Isolating intervals (lo, hi] of the distinct real roots of p in increasing order, each refined until hi - lo &lt;= eps. Exact (Sturm). */
    static List<Rational[]> isolate(Rational[] p, Rational eps) { Rational[] q = squarefree(p); List<Rational[]> out = new ArrayList<>(); if (deg(q) <= 0) return out; Rational B = bound(q); split(q, B.negate(), B, eps, out); return out; }
    private static void split(Rational[] q, Rational a, Rational b, Rational eps, List<Rational[]> out) { int c = count(q, a, b); if (c == 0) return;
        if (c == 1 && b.subtract(a).compareTo(eps) <= 0) { out.add(new Rational[]{a, b}); return; }
        if (c == 1 && eval(q, b).signum() == 0) { out.add(new Rational[]{b, b}); return; }
        Rational m = a.add(b).divide(R(2)); split(q, a, m, eps, out); split(q, m, b, eps, out); }
    /** Multiplicity of the root isolated by (lo, hi] of squarefree(p) in p. */
    static int multiplicity(Rational[] p, Rational[] iv) { int m = 0; Rational[] cur = trim(p); while (deg(cur) > 0) { Rational[] sq = squarefree(cur); int c = iv[0].equals(iv[1]) ? (eval(sq, iv[0]).signum() == 0 ? 1 : 0) : count(sq, iv[0], iv[1]); if (c == 0) break; m++; cur = gcd(cur, deriv(cur)); } return m; }
    /** Rational root (if the isolated root is rational, found by the rational-root test on the squarefree part). */
    static Rational rationalRoot(Rational[] p, Rational[] iv) { if (iv[0].equals(iv[1])) return iv[0]; Rational[] q = squarefree(p); java.math.BigInteger L = java.math.BigInteger.ONE; for (Rational x : q) L = lcm(L, x.denominator());
        java.math.BigInteger[] z = new java.math.BigInteger[q.length]; for (int i = 0; i < q.length; i++) z[i] = q[i].multiply(Rational.of(L)).numerator();
        if (z[z.length - 1].signum() == 0) { Rational zr = ZERO; if (iv[0].compareTo(zr) < 0 && zr.compareTo(iv[1]) <= 0) return zr; int k = z.length; while (k > 1 && z[k - 1].signum() == 0) k--; z = java.util.Arrays.copyOf(z, k); q = java.util.Arrays.copyOf(q, k); }
        java.math.BigInteger a0 = z[z.length - 1].abs(), an = z[0].abs();
        if (a0.bitLength() > 40 || an.bitLength() > 40) return null; for (long pn : divisors(a0.longValue())) for (long qd : divisors(an.longValue())) for (int s : new int[]{1, -1}) { Rational x = R(s * pn, qd); if (iv[0].compareTo(x) < 0 && x.compareTo(iv[1]) <= 0 && eval(q, x).signum() == 0) return x; } return null; }
    static java.math.BigInteger lcm(java.math.BigInteger a, java.math.BigInteger b) { return a.divide(a.gcd(b)).multiply(b); }
    static List<Long> divisors(long n) { List<Long> o = new ArrayList<>(); for (long d = 1; d * d <= n; d++) if (n % d == 0) { o.add(d); if (d != n / d) o.add(n / d); } return o; }

    // ------------------------------------------------------------------ rational matrices
    static Rational[][] zero(int n, int m) { Rational[][] o = new Rational[n][m]; for (Rational[] r : o) Arrays.fill(r, ZERO); return o; }
    static Rational[][] id(int n) { Rational[][] o = zero(n, n); for (int i = 0; i < n; i++) o[i][i] = ONE; return o; }
    static Rational[][] diag(Rational... d) { Rational[][] o = zero(d.length, d.length); for (int i = 0; i < d.length; i++) o[i][i] = d[i]; return o; }
    static Rational[][] diagL(long... d) { Rational[] r = new Rational[d.length]; for (int i = 0; i < d.length; i++) r[i] = R(d[i]); return diag(r); }
    static Rational[][] mm(Rational[][] A, Rational[][] B) { int n = A.length, m = B[0].length, k = B.length; Rational[][] C = zero(n, m); for (int i = 0; i < n; i++) for (int l = 0; l < k; l++) { if (A[i][l].signum() == 0) continue; for (int j = 0; j < m; j++) C[i][j] = C[i][j].add(A[i][l].multiply(B[l][j])); } return C; }
    static Rational[][] tr(Rational[][] A) { Rational[][] o = new Rational[A[0].length][A.length]; for (int i = 0; i < A.length; i++) for (int j = 0; j < A[0].length; j++) o[j][i] = A[i][j]; return o; }
    static Rational[][] add(Rational[][] A, Rational[][] B, Rational s) { Rational[][] o = new Rational[A.length][A[0].length]; for (int i = 0; i < A.length; i++) for (int j = 0; j < A[0].length; j++) o[i][j] = A[i][j].add(B[i][j].multiply(s)); return o; }
    static Rational[][] scale(Rational[][] A, Rational s) { return add(zero(A.length, A[0].length), A, s); }
    static Rational[] mv(Rational[][] A, Rational[] x) { Rational[] y = new Rational[A.length]; for (int i = 0; i < A.length; i++) { Rational s = ZERO; for (int j = 0; j < x.length; j++) s = s.add(A[i][j].multiply(x[j])); y[i] = s; } return y; }
    static Rational dot(Rational[] a, Rational[] b) { Rational s = ZERO; for (int i = 0; i < a.length; i++) s = s.add(a[i].multiply(b[i])); return s; }
    static Rational quad(Rational[][] A, Rational[] x) { return dot(x, mv(A, x)); }
    static Rational trace(Rational[][] A) { Rational s = ZERO; for (int i = 0; i < A.length; i++) s = s.add(A[i][i]); return s; }
    static boolean eq(Rational[][] A, Rational[][] B) { for (int i = 0; i < A.length; i++) for (int j = 0; j < A[0].length; j++) if (!A[i][j].equals(B[i][j])) return false; return true; }
    static boolean symmetric(Rational[][] A) { return A.length == A[0].length && eq(A, tr(A)); }
    static Rational[][] outer(Rational[] a, Rational[] b) { Rational[][] o = new Rational[a.length][b.length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < b.length; j++) o[i][j] = a[i].multiply(b[j]); return o; }
    static Rational det(Rational[][] M) { int n = M.length; Rational[][] a = new Rational[n][]; for (int i = 0; i < n; i++) a[i] = M[i].clone(); Rational d = ONE;
        for (int c = 0; c < n; c++) { int p = -1; for (int i = c; i < n; i++) if (a[i][c].signum() != 0) { p = i; break; } if (p < 0) return ZERO; if (p != c) { Rational[] t = a[p]; a[p] = a[c]; a[c] = t; d = d.negate(); }
            d = d.multiply(a[c][c]); for (int i = c + 1; i < n; i++) { if (a[i][c].signum() == 0) continue; Rational f = a[i][c].divide(a[c][c]); for (int j = c; j < n; j++) a[i][j] = a[i][j].subtract(f.multiply(a[c][j])); } } return d; }
    static Rational[][] inv(Rational[][] M) { int n = M.length; Rational[][] a = zero(n, 2 * n); for (int i = 0; i < n; i++) { for (int j = 0; j < n; j++) a[i][j] = M[i][j]; a[i][n + i] = ONE; }
        for (int c = 0; c < n; c++) { int p = -1; for (int i = c; i < n; i++) if (a[i][c].signum() != 0) { p = i; break; } if (p < 0) throw mathematics.core.MathFailure.invalid("singular matrix"); Rational[] t = a[p]; a[p] = a[c]; a[c] = t;
            Rational iv = ONE.divide(a[c][c]); for (int j = 0; j < 2 * n; j++) a[c][j] = a[c][j].multiply(iv); for (int i = 0; i < n; i++) if (i != c && a[i][c].signum() != 0) { Rational f = a[i][c]; for (int j = 0; j < 2 * n; j++) a[i][j] = a[i][j].subtract(f.multiply(a[c][j])); } }
        Rational[][] o = zero(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = a[i][n + j]; return o; }
    static int rank(List<Rational[]> rows0) { List<Rational[]> rows = new ArrayList<>(); for (Rational[] r : rows0) rows.add(r.clone()); if (rows.isEmpty()) return 0; int m = rows.get(0).length, rk = 0;
        for (int c = 0; c < m && rk < rows.size(); c++) { int p = -1; for (int i = rk; i < rows.size(); i++) if (rows.get(i)[c].signum() != 0) { p = i; break; } if (p < 0) continue; Collections.swap(rows, rk, p); Rational[] P = rows.get(rk);
            for (int i = rk + 1; i < rows.size(); i++) { Rational[] S = rows.get(i); if (S[c].signum() == 0) continue; Rational f = S[c].divide(P[c]); for (int j = c; j < m; j++) S[j] = S[j].subtract(f.multiply(P[j])); } rk++; } return rk; }
    /** Kernel basis of a rational matrix (rows x cols). */
    static List<Rational[]> kernel(Rational[][] M) { int n = M.length, m = M[0].length; Rational[][] a = new Rational[n][]; for (int i = 0; i < n; i++) a[i] = M[i].clone(); List<Integer> piv = new ArrayList<>(); int r = 0;
        for (int c = 0; c < m && r < n; c++) { int p = -1; for (int i = r; i < n; i++) if (a[i][c].signum() != 0) { p = i; break; } if (p < 0) continue; Rational[] t = a[p]; a[p] = a[r]; a[r] = t; Rational iv = ONE.divide(a[r][c]); for (int j = 0; j < m; j++) a[r][j] = a[r][j].multiply(iv);
            for (int i = 0; i < n; i++) if (i != r && a[i][c].signum() != 0) { Rational f = a[i][c]; for (int j = 0; j < m; j++) a[i][j] = a[i][j].subtract(f.multiply(a[r][j])); } piv.add(c); r++; }
        List<Rational[]> out = new ArrayList<>(); for (int f = 0; f < m; f++) { if (piv.contains(f)) continue; Rational[] v = new Rational[m]; Arrays.fill(v, ZERO); v[f] = ONE; for (int i = 0; i < piv.size(); i++) v[piv.get(i)] = a[i][f].negate(); out.add(v); } return out; }
    /** Characteristic polynomial det(x I - M), descending (Faddeev-LeVerrier, exact). */
    static Rational[] charpoly(Rational[][] M) { int n = M.length; Rational[] c = new Rational[n + 1]; c[0] = ONE; Rational[][] Mk = zero(n, n);
        for (int k = 1; k <= n; k++) { Mk = add(mm(M, Mk), id(n), c[k - 1]); c[k] = trace(mm(M, Mk)).divide(R(k)).negate(); }
        return c; }

    /** Rational orthogonal matrix (I - K)(I + K)^-1 for skew K (Cayley). */
    static Rational[][] cayley(Rational[][] K) { int n = K.length; return mm(add(id(n), K, ONE.negate()), inv(add(id(n), K, ONE))); }
    static Rational[][] skew3(long a, long b, long c) { Rational[][] K = zero(3, 3); K[0][1] = R(a); K[1][0] = R(-a); K[0][2] = R(b); K[2][0] = R(-b); K[1][2] = R(c); K[2][1] = R(-c); return K; }
    /** Spectrum of a rational symmetric matrix: increasing distinct eigenvalues as isolating intervals (lo, hi], multiplicities and exact rational values when rational. */
    static final class Spec { final Rational[] p; final List<Rational[]> iv; final int[] mult; final Rational[] exact;
        Spec(Rational[] p, Rational eps) { this.p = p; iv = isolate(p, eps); mult = new int[iv.size()]; exact = new Rational[iv.size()]; for (int i = 0; i < iv.size(); i++) { mult[i] = multiplicity(p, iv.get(i)); exact[i] = rationalRoot(p, iv.get(i)); } }
        int distinct() { return iv.size(); }
        /** Certified lower bound of the gap between the i-th and (i+1)-th distinct eigenvalue. */
        Rational gapLo(int i) { return iv.get(i + 1)[0].subtract(iv.get(i)[1]); }
        int total() { int s = 0; for (int m : mult) s += m; return s; } }
    static Spec spec(Rational[][] A) { return new Spec(charpoly(A), R(1, 1 << 20)); }
    /** Upper rational bound s &gt;= sqrt(x) with s - sqrt(x) &lt;= eps (x &gt;= 0). */
    static Rational sqrtUp(Rational x, Rational eps) { if (x.signum() == 0) return ZERO; Rational lo = ZERO, hi = x.add(ONE); while (hi.subtract(lo).compareTo(eps) > 0) { Rational m = lo.add(hi).divide(R(2)); if (m.multiply(m).compareTo(x) >= 0) hi = m; else lo = m; } return hi; }
    static Rational sqrtDown(Rational x, Rational eps) { if (x.signum() == 0) return ZERO; Rational lo = ZERO, hi = x.add(ONE); while (hi.subtract(lo).compareTo(eps) > 0) { Rational m = lo.add(hi).divide(R(2)); if (m.multiply(m).compareTo(x) > 0) hi = m; else lo = m; } return lo; }
    /** Exact square root of a non-negative rational when numerator and denominator are perfect squares, else null. */
    static Rational exactSqrt(Rational x) { if (x.signum() < 0) return null; java.math.BigInteger n = x.numerator().sqrt(), d = x.denominator().sqrt(); return n.multiply(n).equals(x.numerator()) && d.multiply(d).equals(x.denominator()) ? new Rational(n, d) : null; }
    static Rational frob2(Rational[][] A) { Rational s = ZERO; for (Rational[] r : A) for (Rational x : r) s = s.add(x.multiply(x)); return s; }
    /** Exact spectral norm interval of a rational symmetric matrix: [lo, hi] containing max |lambda|. */
    static Rational[] specNorm(Rational[][] E) { Spec s = spec(E); Rational lo = ZERO, hi = ZERO; for (Rational[] iv : s.iv) { Rational a = max(abs(iv[0]), abs(iv[1])), b = iv[0].signum() >= 0 ? iv[0] : iv[1].signum() <= 0 ? iv[1].negate() : ZERO; if (a.compareTo(hi) > 0) hi = a; if (b.compareTo(lo) > 0) lo = b; } return new Rational[]{lo, hi}; }

    // ------------------------------------------------------------------ Q(sqrt 2)
    /** a + b sqrt 2 with a, b rational. */
    static final class Q2 { final Rational a, b; Q2(Rational a, Rational b) { this.a = a; this.b = b; }
        static Q2 of(Rational a) { return new Q2(a, ZERO); } static Q2 of(Rational a, Rational b) { return new Q2(a, b); }
        Q2 add(Q2 o) { return new Q2(a.add(o.a), b.add(o.b)); } Q2 neg() { return new Q2(a.negate(), b.negate()); } Q2 sub(Q2 o) { return add(o.neg()); }
        Q2 mul(Q2 o) { return new Q2(a.multiply(o.a).add(R(2).multiply(b.multiply(o.b))), a.multiply(o.b).add(b.multiply(o.a))); }
        Q2 div(Rational r) { return new Q2(a.divide(r), b.divide(r)); }
        boolean isZero() { return a.signum() == 0 && b.signum() == 0; } boolean rational() { return b.signum() == 0; } @Override public boolean equals(Object o) { return o instanceof Q2 && ((Q2) o).a.equals(a) && ((Q2) o).b.equals(b); } @Override public int hashCode() { return a.hashCode() * 31 + b.hashCode(); } }
    static Q2[][] q2(Rational[][] A) { Q2[][] o = new Q2[A.length][A[0].length]; for (int i = 0; i < A.length; i++) for (int j = 0; j < A[0].length; j++) o[i][j] = Q2.of(A[i][j]); return o; }
    static Q2[][] q2mm(Q2[][] A, Q2[][] B) { int n = A.length, m = B[0].length, k = B.length; Q2[][] C = new Q2[n][m]; for (int i = 0; i < n; i++) for (int j = 0; j < m; j++) { Q2 s = Q2.of(ZERO); for (int l = 0; l < k; l++) s = s.add(A[i][l].mul(B[l][j])); C[i][j] = s; } return C; }
    static Q2[][] q2id(int n) { Q2[][] o = new Q2[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = Q2.of(i == j ? ONE : ZERO); return o; }
    static Q2[][] q2add(Q2[][] A, Q2[][] B, Q2 s) { Q2[][] o = new Q2[A.length][A[0].length]; for (int i = 0; i < A.length; i++) for (int j = 0; j < A[0].length; j++) o[i][j] = A[i][j].add(B[i][j].mul(s)); return o; }
    /** Characteristic polynomial over Q(sqrt 2) (Faddeev-LeVerrier); coefficients returned as Q2. */
    static Q2[] q2charpoly(Q2[][] M) { int n = M.length; Q2[] c = new Q2[n + 1]; c[0] = Q2.of(ONE); Q2[][] Mk = q2add(q2id(n), q2id(n), Q2.of(R(-1)));
        for (int k = 1; k <= n; k++) { Mk = q2add(q2mm(M, Mk), q2id(n), c[k - 1]); Q2[][] AM = q2mm(M, Mk); Q2 tr = Q2.of(ZERO); for (int i = 0; i < n; i++) tr = tr.add(AM[i][i]); c[k] = tr.div(R(k)).neg(); } return c; }

    // ------------------------------------------------------------------ Hermitian matrices over Q(i)
    static RationalComplex[][] cmm(RationalComplex[][] A, RationalComplex[][] B) { return Qi.mul(A, B); }
    /** Characteristic polynomial of a Hermitian matrix over Q(i); the coefficients are real, returned as rationals (imaginary parts checked to vanish). */
    static Rational[] hcharpoly(RationalComplex[][] M) { int n = M.length; RationalComplex[] c = new RationalComplex[n + 1]; c[0] = Qi.of(1, 0); RationalComplex[][] Mk = Qi.zero(n, n);
        for (int k = 1; k <= n; k++) { Mk = Qi.add(Qi.mul(M, Mk), Qi.scale(Qi.identity(n), c[k - 1])); c[k] = Qi.trace(Qi.mul(M, Mk)).multiply(Qi.of(R(-1, k))); }
        Rational[] o = new Rational[n + 1]; for (int i = 0; i <= n; i++) { if (c[i].imaginary.signum() != 0) throw new IllegalStateException("non-real characteristic coefficient"); o[i] = c[i].real; } return o; }
    static boolean hermitian(RationalComplex[][] M) { return Qi.equal(M, Qi.adjoint(M)); }
    /** Orthogonal projector onto span of the columns (Hermitian, over Q(i)): B (B* B)^-1 B*. */
    static RationalComplex[][] projector(List<RationalComplex[]> basis, int n) { RationalComplex[][] B = Qi.columns(basis, n); RationalComplex[][] G = Qi.mul(Qi.adjoint(B), B); return Qi.mul(Qi.mul(B, cinv(G)), Qi.adjoint(B)); }
    static RationalComplex[][] cinv(RationalComplex[][] M) { int n = M.length; RationalComplex[][] a = Qi.zero(n, 2 * n); for (int i = 0; i < n; i++) { for (int j = 0; j < n; j++) a[i][j] = M[i][j]; a[i][n + i] = Qi.of(1, 0); }
        for (int c = 0; c < n; c++) { int p = -1; for (int i = c; i < n; i++) if (!Qi.isZero(a[i][c])) { p = i; break; } if (p < 0) throw mathematics.core.MathFailure.invalid("singular matrix"); RationalComplex[] t = a[p]; a[p] = a[c]; a[c] = t;
            RationalComplex iv = Qi.of(1, 0).divide(a[c][c]); for (int j = 0; j < 2 * n; j++) a[c][j] = a[c][j].multiply(iv); for (int i = 0; i < n; i++) if (i != c && !Qi.isZero(a[i][c])) { RationalComplex f = a[i][c]; for (int j = 0; j < 2 * n; j++) a[i][j] = a[i][j].subtract(f.multiply(a[c][j])); } }
        RationalComplex[][] o = Qi.zero(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = a[i][n + j]; return o; }
    /** Unitary Cayley transform (I - X)(I + X)^-1 of an anti-Hermitian X over Q(i). */
    static RationalComplex[][] ucayley(RationalComplex[][] X) { int n = X.length; return Qi.mul(Qi.sub(Qi.identity(n), X), cinv(Qi.add(Qi.identity(n), X))); }
}
