package mathematics.jordan;

import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session85Base.R;

/**
 * Session 93 shared exact helpers: numbers of the form q * pi^e (q rational), box and ball post / pre ratios under the two fibre topologies (AD-131: c = 1 circle of circumference = extent,
 * c = 2 orbifold S^1/Z2 = doubled circumference), and canonical keys for terminal bodies. No floating point enters any verdict.
 */
final class Session93Base {
    private Session93Base() {}
    static final Rational Z = Rational.ZERO, ONE = Rational.ONE;

    /** q * pi^e. */
    static final class P { final Rational q; final int e; P(Rational q, int e) { this.q = q; this.e = e; }
        P mul(P o) { return new P(q.multiply(o.q), e + o.e); } P div(P o) { return new P(q.divide(o.q), e - o.e); }
        /** sign(this - 1): +1, 0, -1, or Integer.MIN_VALUE if the pi bounds of Session92Base cannot decide. */
        int cmp1() { return Session92Base.signPiMinusOne(q, e); }
        @Override public boolean equals(Object o) { return o instanceof P && ((P) o).q.equals(q) && ((P) o).e == e; } @Override public int hashCode() { return q.hashCode() * 31 + e; }
        @Override public String toString() { return q + (e == 0 ? "" : " pi^" + e); } }
    static P omega(int n) { Object[] o = Session92Base.omega(n); return new P((Rational) o[0], (Integer) o[1]); }
    static P rat(Rational q) { return new P(q, 0); }

    // ------------------------------------------------------------ boxes
    static Rational S(long[] l) { Rational s = Z; for (long x : l) s = s.add(R(1, x)); return s; }
    /** Direct rank-r post / pre ratio of a box with product fibre: S / (c^r (S - sum_F 1/l_f)). */
    static Rational boxRho(long[] l, int[] F, int c) { Rational S = S(l), sF = Z; for (int f : F) sF = sF.add(R(1, l[f])); return S.divide(R(c).pow(F.length).multiply(S.subtract(sF))); }
    static long[] dropIdx(long[] l, int[] F) { boolean[] k = new boolean[l.length]; for (int f : F) k[f] = true; long[] o = new long[l.length - F.length]; for (int i = 0, j = 0; i < l.length; i++) if (!k[i]) o[j++] = l[i]; return o; }
    static long[] sorted(long[] l) { long[] o = l.clone(); Arrays.sort(o); return o; }
    static Rational vol(long[] l) { Rational v = ONE; for (long x : l) v = v.multiply(R(x)); return v; }
    /** Boundary (n-1)-measure of a box (n = 1: two points). */
    static Rational area(long[] l) { if (l.length == 1) return R(2); Rational V = vol(l), A = Z; for (long x : l) A = A.add(V.divide(R(x))); return A.multiply(R(2)); }
    /** Indices of the r least extents (ties broken by index; outcomes depend only on the sorted residual). */
    static int[] least(long[] l, int r) { Integer[] idx = new Integer[l.length]; for (int i = 0; i < l.length; i++) idx[i] = i; Arrays.sort(idx, (a, b) -> l[a] != l[b] ? Long.compare(l[a], l[b]) : Integer.compare(a, b)); int[] o = new int[r]; for (int i = 0; i < r; i++) o[i] = idx[i]; return o; }

    // ------------------------------------------------------------ balls
    /** Rank-one post / pre ratio of the round n-ball (fibre = one diameter): n omega_n / (2 c (n - 1) omega_{n-1}). */
    static P ballRho(int n, int c) { return omega(n).mul(rat(R(n))).div(omega(n - 1).mul(rat(R(2L * c * (n - 1))))); }
    /** Direct rank-2 ball ratio with cube fibre (2cR)^2 and with disc fibre c^2 pi R^2. */
    static P ballRho2Cube(int n, int c) { return omega(n).mul(rat(R(n))).div(omega(n - 2).mul(rat(R(4L * c * c * (n - 2))))); }
    static P ballRho2Disc(int n, int c) { return omega(n).mul(rat(R(n))).div(omega(n - 2).mul(new P(R((long) c * c * (n - 2)), 1))); }

    // ------------------------------------------------------------ subsets / permutations
    static List<int[]> subsets(int n, int r) { List<int[]> o = new ArrayList<>(); sub(n, r, 0, new int[r], 0, o); return o; }
    private static void sub(int n, int r, int from, int[] cur, int pos, List<int[]> o) { if (pos == r) { o.add(cur.clone()); return; } for (int i = from; i < n; i++) { cur[pos] = i; sub(n, r, i + 1, cur, pos + 1, o); } }
    static List<int[]> perms(int[] a) { List<int[]> o = new ArrayList<>(); perm(a.clone(), 0, o); return o; }
    private static void perm(int[] a, int k, List<int[]> o) { if (k == a.length) { o.add(a.clone()); return; } for (int i = k; i < a.length; i++) { int t = a[k]; a[k] = a[i]; a[i] = t; perm(a, k + 1, o); t = a[k]; a[k] = a[i]; a[i] = t; } }

    static BigInteger lcm(BigInteger a, BigInteger b) { return a.divide(a.gcd(b)).multiply(b); }
    static int sgn(Rational x) { return x.signum(); }
}
