package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 81 Block E (T4931-T4936, T4943, T4945; external candidate, adoption NONE): exact reproduction of the sedenion-induced Cl(10) S3 construction
 * (Gresnigt, Phys. Lett. B 880 (2026) 140782 = arXiv 2601.07857v2) over the field K = Q(i)(sqrt 3).
 * <p>Every operator below is the paper's external definition (Cl(8) generators e_1..e_8 as Pauli tensor products, B_i, g_i, psi_3, the Cl(10) extension, Witt basis,
 * the first-sector states S1 and the gauge / charge generators). Nothing here is a CCDR datum: the construction is EXTERNAL and TARGET_SHAPED by default. The comparison
 * with the paper's Table 2 is done only by the independent Python checker; the comparison with P7 uses only computed flags (colour-trivial, weak-trivial) and the
 * computed Y spectrum up to an overall scale against the Session 80 g'' sectors of W (+) W*.
 * <p>Exactness: arithmetic in K is exact (a + b sqrt 3, a, b in Q(i)). Rank certificates reduce modulo the prime p = 1000000009 (p = 1 mod 12) with i -&gt; sqrt(-1), sqrt 3 -&gt; sqrt(3)
 * computed by Tonelli-Shanks; full rank modulo p implies full rank over K.
 */
public final class Session81Sedenion {
    private Session81Sedenion() {}

    // ------------------------------------------------------------------------------------------------------------------------------ the field K
    static final class Kq { final RationalComplex a, b; Kq(RationalComplex a, RationalComplex b) { this.a = a; this.b = b; }
        Kq add(Kq o) { return new Kq(a.add(o.a), b.add(o.b)); } Kq sub(Kq o) { return new Kq(a.subtract(o.a), b.subtract(o.b)); } Kq neg() { return new Kq(a.negate(), b.negate()); }
        Kq mul(Kq o) { if (zero() || o.zero()) return Z; return new Kq(a.multiply(o.a).add(b.multiply(o.b).multiply(Qi.of(3, 0))), a.multiply(o.b).add(b.multiply(o.a))); }
        Kq conj() { return new Kq(a.conjugate(), b.conjugate()); }
        Kq inv() { RationalComplex n = a.multiply(a).subtract(b.multiply(b).multiply(Qi.of(3, 0))); need(!Qi.isZero(n), "invertible in K"); return new Kq(a.divide(n), b.negate().divide(n)); }
        boolean zero() { return Qi.isZero(a) && Qi.isZero(b); }
        @Override public boolean equals(Object o) { return o instanceof Kq && a.equals(((Kq) o).a) && b.equals(((Kq) o).b); } @Override public int hashCode() { return Objects.hash(a, b); } }
    static final Kq Z = new Kq(Qi.ZERO, Qi.ZERO), ONE = new Kq(Qi.ONE, Qi.ZERO), I = new Kq(Qi.I, Qi.ZERO), R3 = new Kq(Qi.ZERO, Qi.ONE);
    static Kq q(long n, long d) { return new Kq(Qi.of(Rational.of(n, d)), Qi.ZERO); }
    static Kq r3(long n, long d) { return new Kq(Qi.ZERO, Qi.of(Rational.of(n, d))); }
    static Kq[][] zero(int n) { Kq[][] m = new Kq[n][n]; for (Kq[] r : m) Arrays.fill(r, Z); return m; }
    static Kq[][] id(int n) { Kq[][] m = zero(n); for (int i = 0; i < n; i++) m[i][i] = ONE; return m; }
    static Kq[][] mul(Kq[][] x, Kq[][] y) { int n = x.length; Kq[][] o = zero(n); for (int i = 0; i < n; i++) for (int k = 0; k < n; k++) { Kq v = x[i][k]; if (v.zero()) continue; for (int j = 0; j < n; j++) if (!y[k][j].zero()) o[i][j] = o[i][j].add(v.mul(y[k][j])); } return o; }
    static Kq[][] mul(Kq[][]... xs) { Kq[][] o = xs[0]; for (int i = 1; i < xs.length; i++) o = mul(o, xs[i]); return o; }
    static Kq[][] add(Kq[][] x, Kq[][] y) { int n = x.length; Kq[][] o = new Kq[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = x[i][j].add(y[i][j]); return o; }
    static Kq[][] sub(Kq[][] x, Kq[][] y) { return add(x, sc(y, ONE.neg())); }
    static Kq[][] sc(Kq[][] x, Kq s) { int n = x.length; Kq[][] o = new Kq[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = x[i][j].mul(s); return o; }
    static Kq[][] comm(Kq[][] x, Kq[][] y) { return sub(mul(x, y), mul(y, x)); }
    static boolean eq(Kq[][] x, Kq[][] y) { for (int i = 0; i < x.length; i++) for (int j = 0; j < x.length; j++) if (!x[i][j].equals(y[i][j])) return false; return true; }
    static boolean isZ(Kq[][] x) { for (Kq[] r : x) for (Kq v : r) if (!v.zero()) return false; return true; }
    static Kq tr(Kq[][] x) { Kq s = Z; for (int i = 0; i < x.length; i++) s = s.add(x[i][i]); return s; }
    static Kq[][] adj(Kq[][] x) { int n = x.length; Kq[][] o = new Kq[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = x[j][i].conj(); return o; }
    static Kq[][] kron(Kq[][] x, Kq[][] y) { int n = x.length, m = y.length; Kq[][] o = zero(n * m); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (!x[i][j].zero()) for (int k = 0; k < m; k++) for (int l = 0; l < m; l++) o[i * m + k][j * m + l] = x[i][j].mul(y[k][l]); return o; }
    static Kq[][] k(Kq[][]... f) { Kq[][] o = id(1); for (Kq[][] x : f) o = kron(o, x); return o; }
    /** [[X, 0], [0, X]]. */
    static Kq[][] io(Kq[][] x) { return kron(id(2), x); }
    static Kq inner(Kq[][] x, Kq[][] y) { Kq s = Z; for (int i = 0; i < x.length; i++) for (int j = 0; j < x.length; j++) if (!x[i][j].zero() && !y[i][j].zero()) s = s.add(x[i][j].conj().mul(y[i][j])); return s; }
    /** Eigenvalue c with [G, X] = c X (null if X is not an eigenvector). */
    static Kq ev(Kq[][] G, Kq[][] X) { Kq[][] C = comm(G, X); int n = X.length; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (!X[i][j].zero()) { Kq c = C[i][j].mul(X[i][j].inv()); return eq(C, sc(X, c)) ? c : null; } return null; }

    // ------------------------------------------------------------------------------------------------------------------------------ Gresnigt Cl(8) data
    static final class G8 { Kq[][][] e = new Kq[9][][], B = new Kq[8][][], g = new Kq[8][][], psi = new Kq[9][][]; List<int[]> mons = new ArrayList<>(); List<Kq[][]> eM = new ArrayList<>(), pM = new ArrayList<>(); }
    static Kq[][] pauli(int w) { Kq[][] m = zero(2); switch (w) { case 0: m[0][0] = ONE; m[1][1] = ONE; break; case 1: m[0][1] = ONE; m[1][0] = ONE; break; case 2: m[0][1] = I.neg(); m[1][0] = I; break; default: m[0][0] = ONE; m[1][1] = ONE.neg(); } return m; }
    static Kq[][] word(Kq[][][] gens, String s) { Kq[][] o = id(gens[1].length); for (char ch : s.toCharArray()) o = mul(o, gens[ch - '0']); return o; }
    /** g_i(gens) = 1/2 gens_i gens_8 (B_i(gens) - 1). */
    static Kq[][] Bi(Kq[][][] e, int i) { switch (i) {
        case 1: return add(add(sc(word(e, "2345"), ONE.neg()), word(e, "2367")), word(e, "4567")); case 2: return add(add(word(e, "1346"), word(e, "1357")), word(e, "4567"));
        case 3: return add(sub(word(e, "1256"), word(e, "1247")), word(e, "4567")); case 4: return add(add(word(e, "1256"), word(e, "1357")), word(e, "2367"));
        case 5: return add(add(sc(word(e, "1247"), ONE.neg()), word(e, "1346")), word(e, "2367")); case 6: return sub(add(sc(word(e, "1247"), ONE.neg()), word(e, "1357")), word(e, "2345"));
        default: return sub(add(word(e, "1256"), word(e, "1346")), word(e, "2345")); } }
    static Kq[][] gi(Kq[][][] e, int i) { return sc(mul(e[i], e[8], sub(Bi(e, i), id(e[1].length))), q(1, 2)); }
    /** psi_i(gens) = 1/4 e_i + sqrt3/4 g_i - sqrt3/4 e_i e_8 - 3/4 g_i e_8 (i &lt;= 7), psi_8 = e_8 (published formula). */
    static Kq[][][] psiOf(Kq[][][] e) { Kq[][][] p = new Kq[9][][]; for (int i = 1; i <= 7; i++) { Kq[][] g = gi(e, i); p[i] = add(add(sc(e[i], q(1, 4)), sc(g, r3(1, 4))), add(sc(mul(e[i], e[8]), r3(-1, 4)), sc(mul(g, e[8]), q(-3, 4)))); } p[8] = e[8]; return p; }
    static G8 g8() { return Session78Base.memo("s81g8", () -> { G8 d = new G8(); Kq[][] s0 = pauli(0), s1 = pauli(1), s2 = pauli(2), s3 = pauli(3);
        d.e[1] = sc(k(s1, s1, s1, s1), I); d.e[2] = sc(k(s1, s1, s3, s0), I); d.e[3] = sc(k(s1, s1, s1, s3), I.neg()); d.e[4] = sc(k(s1, s3, s0, s0), I.neg());
        d.e[5] = sc(k(s1, s1, s1, s2), I.neg()); d.e[6] = sc(k(s1, s2, s0, s0), I.neg()); d.e[7] = sc(k(s1, s1, s2, s0), I); d.e[8] = sc(k(s2, s0, s0, s0), I);
        for (int i = 1; i <= 7; i++) { d.B[i] = Bi(d.e, i); d.g[i] = gi(d.e, i); } d.psi = psiOf(d.e);
        for (int r = 0; r < 256; r++) { int[] c = new int[Integer.bitCount(r)]; int t = 0; for (int b = 0; b < 8; b++) if (((r >> b) & 1) == 1) c[t++] = b + 1; d.mons.add(c); }
        for (int[] c : d.mons) { Kq[][] m = id(16), p = id(16); for (int x : c) { m = mul(m, d.e[x]); p = mul(p, d.psi[x]); } d.eM.add(m); d.pM.add(p); }
        return d; }); }
    /** Apply the automorphism e_I -&gt; img_I (expansion X = sum c_I e_I, c_I = tr(e_I^* X)/16; the e_I are unitary monomial matrices). */
    static Kq[][] applyAut(Kq[][] X, List<Kq[][]> img) { G8 d = g8(); Kq[][] o = zero(16); if (isZ(X)) return o;
        for (int r = 0; r < 256; r++) { Kq[][] E = d.eM.get(r); Kq c = Z; for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) if (!E[i][j].zero() && !X[i][j].zero()) c = c.add(E[i][j].conj().mul(X[i][j])); if (c.zero()) continue; o = add(o, sc(img.get(r), c.mul(q(1, 16)))); }
        return o; }
    static Kq[][] Psi(Kq[][] X) { return applyAut(X, g8().pM); }
    static Kq[][] block(Kq[][] X, int p, int q) { Kq[][] o = zero(16); for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) o[i][j] = X[16 * p + i][16 * q + j]; return o; }
    static Kq[][] Psi10(Kq[][] X) { Kq[][] o = zero(32); for (int p = 0; p < 2; p++) for (int q = 0; q < 2; q++) { Kq[][] b = Psi(block(X, p, q)); for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) o[16 * p + i][16 * q + j] = b[i][j]; } return o; }
    static int cliffordDefects(Kq[][][] gens, int from, int to) { int n = gens[from].length, bad = 0; for (int i = from; i <= to; i++) for (int j = from; j <= to; j++) { Kq[][] s = add(mul(gens[i], gens[j]), mul(gens[j], gens[i])); if (!eq(s, i == j ? sc(id(n), q(-2, 1)) : zero(n))) bad++; } return bad; }

    // ------------------------------------------------------------------------------------------------------------------------------ Cl(10) sectors
    static final class G10 { Kq[][][] E = new Kq[11][][], A = new Kq[6][][], Ad = new Kq[6][][]; Kq[][] f, W8, P, T1, T2, T3, Q1; Kq[][][] Lam = new Kq[9][][]; List<Kq[][]> S1 = new ArrayList<>(), S2 = new ArrayList<>(), S3 = new ArrayList<>(); }
    static G10 g10() { return Session78Base.memo("s81g10", () -> { G8 d = g8(); G10 c = new G10(); Kq[][] w8 = word(d.e, "12345678");
        for (int i = 1; i <= 8; i++) c.E[i] = io(d.e[i]); c.E[9] = sc(kron(pauli(1), w8), I.neg()); c.E[10] = sc(kron(pauli(2), w8), I);
        for (int j = 1; j <= 4; j++) { c.Ad[j] = io(sc(add(d.e[j], sc(d.e[j + 4], I)), q(1, 2))); c.A[j] = io(sc(add(sc(d.e[j], ONE.neg()), sc(d.e[j + 4], I)), q(1, 2))); }
        c.A[5] = sc(add(sc(c.E[9], ONE.neg()), sc(c.E[10], I)), q(1, 2)); c.Ad[5] = sc(add(c.E[9], sc(c.E[10], I)), q(1, 2));
        c.f = id(32); for (int j = 1; j <= 5; j++) c.f = mul(c.f, c.A[j], c.Ad[j]);
        Kq[][] f = c.f; List<Kq[][]> V = new ArrayList<>(); V.add(mul(c.Ad[1], c.Ad[2], c.Ad[3], c.Ad[4], f)); for (int i = 1; i <= 3; i++) V.add(mul(c.Ad[i], c.Ad[4], f));
        int[][] pr = {{1, 2}, {1, 3}, {2, 3}}; for (int[] x : pr) V.add(mul(c.Ad[x[0]], c.Ad[x[1]], f)); V.add(mul(c.Ad[4], c.Ad[5], f));
        c.S1.addAll(V); for (Kq[][] x : V) c.S1.add(mul(x, c.A[5])); for (Kq[][] x : V) c.S1.add(mul(x, c.A[4])); for (Kq[][] x : V) c.S1.add(mul(x, c.A[4], c.A[5]));
        for (Kq[][] x : c.S1) c.S2.add(Psi10(x)); for (Kq[][] x : c.S2) c.S3.add(Psi10(x));
        Kq[][][] A = c.A, D = c.Ad; Kq mi = I.neg();
        c.Lam[1] = sc(add(mul(D[2], A[1]), mul(D[1], A[2])), ONE.neg()); c.Lam[2] = sub(sc(mul(D[2], A[1]), I), sc(mul(D[1], A[2]), I)); c.Lam[3] = sub(mul(D[2], A[2]), mul(D[1], A[1]));
        c.Lam[4] = sc(add(mul(D[1], A[3]), mul(D[3], A[1])), ONE.neg()); c.Lam[5] = add(sc(mul(D[1], A[3]), mi), sc(mul(D[3], A[1]), I)); c.Lam[6] = sc(add(mul(D[3], A[2]), mul(D[2], A[3])), ONE.neg());
        c.Lam[7] = sub(sc(mul(D[3], A[2]), I), sc(mul(D[2], A[3]), I)); c.Lam[8] = sc(sub(add(mul(D[1], A[1]), mul(D[2], A[2])), sc(mul(D[3], A[3]), q(2, 1))), r3(-1, 3));
        c.W8 = io(w8); c.P = zero(32); for (int i : new int[]{0, 13, 16, 29}) c.P[i][i] = ONE;
        Kq hi = new Kq(new RationalComplex(Rational.ZERO, Rational.of(1, 2)), Qi.ZERO);
        c.T1 = sc(mul(c.E[9], c.W8, c.P), hi); c.T2 = sc(mul(c.E[10], c.W8, c.P), hi); c.T3 = sc(mul(c.E[9], c.E[10], c.P), hi);
        c.Q1 = sc(sub(add(add(mul(D[1], A[1]), mul(D[2], A[2])), mul(D[3], A[3])), sc(mul(D[4], A[4]), q(3, 1))), q(1, 3));
        return c; }); }
    /** Q' and Y for a sign s of Q1 (s = +1 the printed formula, s = -1 the variant Q1 -&gt; -Q1). */
    static Kq[][][] charges(int s) { G10 c = g10(); Kq[][] Q1 = sc(c.Q1, q(s, 1)), Q = sc(add(add(Q1, Psi10(Q1)), Psi10(Psi10(Q1))), q(1, 3)); Kq[][] Qp = add(Q, mul(sub(sc(c.P, q(2, 1)), id(32)), c.Ad[5], c.A[5]));
        return new Kq[][][]{Qp, sc(sub(Qp, c.T3), q(2, 1))}; }

    // ------------------------------------------------------------------------------------------------------------------------------ rank modulo p
    static final long PR = 1000000009L;
    static long pw(long b, long e) { long r = 1; b %= PR; if (b < 0) b += PR; while (e > 0) { if ((e & 1) == 1) r = mulmod(r, b); b = mulmod(b, b); e >>= 1; } return r; }
    static long mulmod(long a, long b) { return BigInteger.valueOf(a).multiply(BigInteger.valueOf(b)).mod(BigInteger.valueOf(PR)).longValue(); }
    /** Tonelli-Shanks square root modulo PR. */
    static long sqrtMod(long n) { n %= PR; if (n < 0) n += PR; need(pw(n, (PR - 1) / 2) == 1, "quadratic residue"); long qq = PR - 1; int s = 0; while (qq % 2 == 0) { qq /= 2; s++; } long z = 2; while (pw(z, (PR - 1) / 2) != PR - 1) z++;
        long m = s, c = pw(z, qq), t = pw(n, qq), r = pw(n, (qq + 1) / 2); while (t != 1) { long i = 0, tt = t; while (tt != 1) { tt = mulmod(tt, tt); i++; } long b = c; for (long j = 0; j < m - i - 1; j++) b = mulmod(b, b); m = i; c = mulmod(b, b); t = mulmod(t, c); r = mulmod(r, b); } return r; }
    static long modQ(Rational x) { BigInteger P = BigInteger.valueOf(PR); return x.numerator().mod(P).multiply(x.denominator().modInverse(P)).mod(P).longValue(); }
    static long modK(Kq x, long ip, long sp) { long a = (modQ(x.a.real) + mulmod(modQ(x.a.imaginary), ip)) % PR, b = (modQ(x.b.real) + mulmod(modQ(x.b.imaginary), ip)) % PR; return (a + mulmod(b, sp)) % PR; }
    static int rankModP(List<Kq[][]> rows) { long ip = sqrtMod(PR - 1), sp = sqrtMod(3); need(mulmod(ip, ip) == PR - 1 && mulmod(sp, sp) == 3, "square roots mod p"); int n = rows.get(0).length, cols = n * n; long[][] m = new long[rows.size()][cols];
        for (int r = 0; r < rows.size(); r++) { Kq[][] X = rows.get(r); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) m[r][i * n + j] = X[i][j].zero() ? 0 : modK(X[i][j], ip, sp); }
        int rank = 0; for (int c = 0; c < cols && rank < m.length; c++) { int piv = -1; for (int r = rank; r < m.length; r++) if (m[r][c] != 0) { piv = r; break; } if (piv < 0) continue; long[] t = m[piv]; m[piv] = m[rank]; m[rank] = t; long inv = pw(m[rank][c], PR - 2);
            for (int r = 0; r < m.length; r++) { if (r == rank || m[r][c] == 0) continue; long f = mulmod(m[r][c], inv); for (int j = c; j < cols; j++) if (m[rank][j] != 0) { m[r][j] = (m[r][j] - mulmod(f, m[rank][j])) % PR; if (m[r][j] < 0) m[r][j] += PR; } } rank++; }
        return rank; }

    // ------------------------------------------------------------------------------------------------------------------------------ sedenions
    /** Cayley-Dickson basis products of dimension 2^n: (a,b)(c,d) = (ac - d* b, da + b c*); entry [i][j] = {sign, k}. */
    static int[][][] cd(int n) { if (n == 0) return new int[][][]{{{1, 0}}}; int[][][] p = cd(n - 1); int h = 1 << (n - 1); int[][][] t = new int[2 * h][2 * h][];
        for (int i = 0; i < 2 * h; i++) for (int j = 0; j < 2 * h; j++) { if (i < h && j < h) t[i][j] = p[i][j].clone(); else if (i < h) { int[] s = p[j - h][i]; t[i][j] = new int[]{s[0], s[1] + h}; }
            else if (j < h) { int[] s = p[i - h][j]; t[i][j] = new int[]{s[0] * (j == 0 ? 1 : -1), s[1] + h}; } else { int[] s = p[j - h][i - h]; t[i][j] = new int[]{-s[0] * (j - h == 0 ? 1 : -1), s[1]}; } }
        return t; }
    static Kq[] smul(int[][][] T, Kq[] x, Kq[] y) { Kq[] o = new Kq[16]; Arrays.fill(o, Z); for (int i = 0; i < 16; i++) if (!x[i].zero()) for (int j = 0; j < 16; j++) if (!y[j].zero()) { int[] s = T[i][j]; o[s[1]] = o[s[1]].add(x[i].mul(y[j]).mul(q(s[0], 1))); } return o; }
    static Kq[][] Lmat(int[][][] T, int i) { Kq[][] m = zero(16); for (int j = 0; j < 16; j++) { int[] s = T[i][j]; m[s[1]][j] = q(s[0], 1); } return m; }
    static Kq[] unitS(int i) { Kq[] v = new Kq[16]; Arrays.fill(v, Z); v[i] = ONE; return v; }
    /** Linear map on sedenions given by the matrix M (columns = images of basis vectors): automorphism test on all basis pairs. */
    static boolean isAut(int[][][] T, Kq[][] M) { for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) { Kq[] lhs = applyV(M, smul(T, unitS(i), unitS(j))), rhs = smul(T, col(M, i), col(M, j)); if (!Arrays.equals(lhs, rhs)) return false; } return true; }
    static Kq[] col(Kq[][] M, int j) { Kq[] v = new Kq[M.length]; for (int i = 0; i < M.length; i++) v[i] = M[i][j]; return v; }
    static Kq[] applyV(Kq[][] M, Kq[] v) { Kq[] o = new Kq[M.length]; Arrays.fill(o, Z); for (int i = 0; i < M.length; i++) for (int j = 0; j < v.length; j++) if (!M[i][j].zero() && !v[j].zero()) o[i] = o[i].add(M[i][j].mul(v[j])); return o; }
    static Kq[][] rot(Kq c, Kq s) { Kq[][] M = zero(16); M[0][0] = ONE; M[8][8] = ONE; for (int i = 1; i <= 7; i++) { M[i][i] = c; M[i + 8][i] = s; M[i][i + 8] = s.neg(); M[i + 8][i + 8] = c; } return M; }

    /**
     * T4931-T4936, T4943, T4945 ({@code CCDRFinitePath.sedenion-s3-81}; external candidate X.EXT.SEDS3, adoption NONE). Input [mode].
     * <pre>
     * mode 0 (T4931): sedenions: [4931, dim, #i in 1..15 with L_i^2 = -1, #anticommutation failures among L_1..L_8, among L_1..L_15, rank of the 256 monomials in L_1..L_8 (mod p), flag(zero divisor (e3+e10)(e6-e15) = 0),
     *          flag(rotation by c = -1/2, s = +sqrt3/2 in the (e_i, e_{i+8}) planes is an automorphism), flag(s = -sqrt3/2 automorphism), flag(rotation cubed = id), flag(eps_S : (a,b) -&gt; (a,-b) automorphism)]
     * mode 1 (T4931): published Cl(8) data: [14931, Clifford defects of e_1..e_8, of psi_1..psi_8, flag(psi^3 = id on generators), #i with Psi(g_i) = published formula, flag(eps psi eps psi = id), flag(eps(g_i) = g_i),
     *          #i with phi(L_{8+i}) = g_i (phi : L_j -&gt; e_j, j = 1..8, extended as an algebra map), #i with phi(L_{8+i}) = -g_i, flag(sigma_+ : e_i -&gt; -1/2 e_i + sqrt3/2 g_i Clifford), flag(sigma_- Clifford),
     *          flag(psi_3 = Ad(v) o sigma_+), flag(psi_3 = Ad(v) o sigma_-), v = 1/2 - sqrt3/2 e_8, #i with psi_3(e_i) outside span{1, e_j, g_j}]
     * mode 2 (T4932, T4934): Cl(10) sectors: [24932, Cl(10) defects, CAR defects, flag(f = E_11), rank S1, rank S1 + S2 + S3 (mod p), flag(Psi^3 S1 = S1 elementwise), #Lambda invariant (of 8), #T invariant (of 3), flag(P invariant),
     *          flag([T1,T2] = i T3), flag(Q' invariant, printed sign), flag([Q1, Psi Q1] != 0), flag(some cross-sector Frobenius inner product != 0), flag(Gram positive definite: implied by full rank)]
     * mode 3 (T4933): charges on S1 for the printed sign (s = 1) and the variant (s = -1): 34933: [s, block (0 V, 1 V a5, 2 V a4, 3 V a4 a5), index, T3 (num, den, flag eigen), Q' (num, den, flag eigen), Y (num, den, flag eigen),
     *          flag(colour-trivial: killed by every ad Lambda), flag(weak-trivial: killed by every ad T)]
     * mode 4 (T4933, T4945): sector comparison with P7: 44933: [sector (1..3), s, dim, #colour-trivial, #weak-trivial, flag(multiset (colour-trivial, weak-trivial, lambda Y) = that of W (+) W* from the Session 80 g'' sectors for one lambda),
     *          lambda (num, den), flag(every state an eigenvector of Y)]
     * mode 5 (T4935): sigma-only variant psi = sigma_- (no Ad(v)): [54935, flag(T1, T2, T3 all invariant), flag(P invariant)]
     * </pre>
     */
    public static RationalMatrix sedenionS381(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..5]"); if (a[0] < 0 || a[0] > 5) throw MathFailure.invalid("mode 0..5");
        return cached("s81sed" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            if (a[0] == 0) { int[][][] T = cd(4); Kq[][][] L = new Kq[16][][]; for (int i = 0; i < 16; i++) L[i] = Lmat(T, i); int sq = 0; for (int i = 1; i < 16; i++) if (eq(mul(L[i], L[i]), sc(id(16), ONE.neg()))) sq++;
                int f8 = 0, f15 = 0; for (int i = 1; i < 16; i++) for (int j = i + 1; j < 16; j++) if (!isZ(add(mul(L[i], L[j]), mul(L[j], L[i])))) { f15++; if (j <= 8) f8++; }
                List<Kq[][]> mon = new ArrayList<>(); for (int r = 0; r < 256; r++) { Kq[][] m = id(16); for (int b = 0; b < 8; b++) if (((r >> b) & 1) == 1) m = mul(m, L[b + 1]); mon.add(m); }
                Kq[] x = unitS(3); x[10] = ONE; Kq[] y = unitS(6); y[15] = ONE.neg(); boolean zd = true; for (Kq z : smul(T, x, y)) if (!z.zero()) zd = false;
                Kq[][] Rp = rot(q(-1, 2), r3(1, 2)), Rm = rot(q(-1, 2), r3(-1, 2)); Kq[][] eS = id(16); for (int i = 8; i < 16; i++) eS[i][i] = ONE.neg();
                t.row(4931, 16, sq, f8, f15, rankModP(mon), zd, isAut(T, Rp), isAut(T, Rm), eq(mul(Rp, Rp, Rp), id(16)), isAut(T, eS)); }
            else if (a[0] == 1) { G8 d = g8(); int ce = cliffordDefects(d.e, 1, 8), cp = cliffordDefects(d.psi, 1, 8);
                Kq[][][] p3 = psiOf(psiOf(d.psi)); boolean cube = true; for (int i = 1; i <= 8; i++) if (!eq(p3[i], d.e[i])) cube = false;
                int gform = 0; for (int i = 1; i <= 7; i++) { Kq[][] lhs = gi(d.psi, i), exp = add(add(sc(d.e[i], r3(-1, 4)), sc(d.g[i], q(1, 4))), add(sc(mul(d.e[i], d.e[8]), q(3, 4)), sc(mul(d.g[i], d.e[8]), r3(-1, 4)))); if (eq(lhs, exp)) gform++; }
                Kq[][][] me = new Kq[9][][]; for (int i = 1; i <= 8; i++) me[i] = sc(d.e[i], ONE.neg()); Kq[][][] inner = psiOf(me); Kq[][][] mi = new Kq[9][][]; for (int i = 1; i <= 8; i++) mi[i] = sc(inner[i], ONE.neg());
                Kq[][][] epep = psiOf(mi); boolean ee = true; for (int i = 1; i <= 8; i++) if (!eq(epep[i], d.e[i])) ee = false;
                boolean eg = true; for (int i = 1; i <= 7; i++) if (!eq(gi(me, i), d.g[i])) eg = false;
                int[][][] T = cd(4); Kq[][][] Ls = new Kq[16][][]; for (int i = 0; i < 16; i++) Ls[i] = Lmat(T, i); List<Kq[][]> lm = new ArrayList<>(); for (int[] c : d.mons) { Kq[][] m = id(16); for (int x : c) m = mul(m, Ls[x]); lm.add(m); }
                int phiP = 0, phiM = 0; for (int i = 1; i <= 7; i++) { Kq[][] im = expandIn(Ls[8 + i], lm, d.eM); if (im == null) continue; if (eq(im, d.g[i])) phiP++; if (eq(im, sc(d.g[i], ONE.neg()))) phiM++; }
                Kq[][] vv = sub(sc(id(16), q(1, 2)), sc(d.e[8], r3(1, 2))), vi = add(sc(id(16), q(1, 2)), sc(d.e[8], r3(1, 2))); need(eq(mul(vv, vi), id(16)), "v inverse");
                boolean[] cl = new boolean[2], ad = new boolean[2]; for (int sgn = 0; sgn < 2; sgn++) { Kq[][][] sg = new Kq[9][][]; for (int i = 1; i <= 7; i++) sg[i] = add(sc(d.e[i], q(-1, 2)), sc(d.g[i], r3(sgn == 0 ? 1 : -1, 2))); sg[8] = d.e[8];
                    cl[sgn] = cliffordDefects(sg, 1, 7) == 0; boolean ok = true; for (int i = 1; i <= 7; i++) if (!eq(mul(vv, sg[i], vi), d.psi[i])) ok = false; ad[sgn] = ok; }
                List<Kq[][]> span = new ArrayList<>(); span.add(id(16)); for (int j = 1; j <= 8; j++) span.add(d.e[j]); for (int j = 1; j <= 7; j++) span.add(d.g[j]); int r0 = rankModP(span), outside = 0;
                for (int i = 1; i <= 7; i++) { List<Kq[][]> s2 = new ArrayList<>(span); s2.add(d.psi[i]); if (rankModP(s2) > r0) outside++; }
                t.row(14931, ce, cp, cube, gform, ee, eg, phiP, phiM, cl[0], cl[1], ad[0], ad[1], outside); }
            else if (a[0] == 2) { G10 c = g10(); int c10 = cliffordDefects(c.E, 1, 10), car = 0; for (int i = 1; i <= 5; i++) for (int j = 1; j <= 5; j++) { if (!eq(add(mul(c.A[i], c.Ad[j]), mul(c.Ad[j], c.A[i])), i == j ? id(32) : zero(32))) car++; if (!isZ(add(mul(c.A[i], c.A[j]), mul(c.A[j], c.A[i])))) car++; }
                Kq[][] E11 = zero(32); E11[0][0] = ONE; List<Kq[][]> all = new ArrayList<>(c.S1); all.addAll(c.S2); all.addAll(c.S3); boolean back = true; for (int i = 0; i < 32; i++) if (!eq(Psi10(c.S3.get(i)), c.S1.get(i))) back = false;
                int lam = 0; for (int i = 1; i <= 8; i++) if (eq(Psi10(c.Lam[i]), c.Lam[i])) lam++; int tin = 0; for (Kq[][] T : new Kq[][][]{c.T1, c.T2, c.T3}) if (eq(Psi10(T), T)) tin++;
                Kq[][] Qp = charges(1)[0]; boolean cross = false; for (int i = 0; i < 32 && !cross; i++) for (int j = 0; j < 32 && !cross; j++) if (!inner(c.S1.get(i), c.S2.get(j)).zero()) cross = true;
                int r1 = rankModP(c.S1), r3 = rankModP(all);
                t.row(24932, c10, car, eq(c.f, E11), r1, r3, back, lam, tin, eq(Psi10(c.P), c.P), eq(comm(c.T1, c.T2), sc(c.T3, I)), eq(Psi10(Qp), Qp), !isZ(comm(c.Q1, Psi10(c.Q1))), cross, r3 == 96); }
            else if (a[0] == 3) { G10 c = g10(); for (int s : new int[]{1, -1}) { Kq[][][] ch = charges(s); for (int i = 0; i < 32; i++) { Kq[][] x = c.S1.get(i); Kq t3 = ev(c.T3, x), qp = ev(ch[0], x), y = ev(ch[1], x);
                        t.row(34933, s, i / 8, i % 8, num(t3), den(t3), t3 != null, num(qp), den(qp), qp != null, num(y), den(y), y != null, colourTrivial(c, x), weakTrivial(c, x)); } } }
            else if (a[0] == 4) { G10 c = g10(); List<List<Kq[][]>> secs = Arrays.asList(c.S1, c.S2, c.S3);
                Map<String, Integer> ref = new TreeMap<>(); Rational ymax = Rational.ZERO; for (Session80Family.Sec s : Session80Family.sectors()) { for (int sg : new int[]{1, -1}) ref.merge((s.c3.signum() == 0) + "|" + (s.c2.signum() == 0) + "|" + s.y6.multiply(Rational.of(sg)), s.dim, Integer::sum); if (abs(s.y6).compareTo(ymax) > 0) ymax = abs(s.y6); }
                for (int si = 0; si < 3; si++) for (int s : new int[]{1, -1}) { Kq[][] Y = charges(s)[1]; int ct = 0, wt = 0; boolean allEig = true; List<Object[]> st = new ArrayList<>(); Rational gmax = Rational.ZERO;
                        for (Kq[][] x : secs.get(si)) { boolean c0 = colourTrivial(c, x), w0 = weakTrivial(c, x); if (c0) ct++; if (w0) wt++; Kq y = ev(Y, x); if (y == null || !Qi.isZero(y.b) || y.a.imaginary.signum() != 0) { allEig = false; continue; } Rational yr = y.a.real; if (abs(yr).compareTo(gmax) > 0) gmax = abs(yr); st.add(new Object[]{c0, w0, yr}); }
                        boolean match = false; Rational lam = Rational.ZERO; if (allEig && gmax.signum() != 0) { lam = ymax.divide(gmax); Map<String, Integer> got = new TreeMap<>(); for (Object[] o : st) got.merge(o[0] + "|" + o[1] + "|" + ((Rational) o[2]).multiply(lam), 1, Integer::sum); match = got.equals(ref); }
                        t.row(44933, si + 1, s, secs.get(si).size(), ct, wt, match, lam.numerator(), lam.denominator(), allEig); } }
            else { G8 d = g8(); G10 c = g10(); Kq[][][] sg = new Kq[9][][]; for (int i = 1; i <= 7; i++) sg[i] = add(sc(d.e[i], q(-1, 2)), sc(d.g[i], r3(-1, 2))); sg[8] = d.e[8];
                List<Kq[][]> img = new ArrayList<>(); for (int[] cc : d.mons) { Kq[][] m = id(16); for (int x : cc) m = mul(m, sg[x]); img.add(m); }
                boolean tInv = true; for (Kq[][] T : new Kq[][][]{c.T1, c.T2, c.T3}) if (!eq(applyAut10(T, img), T)) tInv = false; t.row(54935, tInv, eq(applyAut10(c.P, img), c.P)); }
            return t.matrix(); });
    }
    static Kq[][] applyAut10(Kq[][] X, List<Kq[][]> img) { Kq[][] o = zero(32); for (int p = 0; p < 2; p++) for (int q = 0; q < 2; q++) { Kq[][] b = applyAut(block(X, p, q), img); for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) o[16 * p + i][16 * q + j] = b[i][j]; } return o; }
    /** Express X in the basis lm (256 monomials, invertible) and map coefficients onto em; null if lm is not a basis. Uses exact Gaussian elimination over K on the 256 x 256 system. */
    /** Express a real matrix X in the basis lm (256 real monomials) by exact Gaussian elimination over Q and map the coefficients onto em; null if not in the span. */
    static Kq[][] expandIn(Kq[][] X, List<Kq[][]> lm, List<Kq[][]> em) { int n = 256; Rational[][] A = new Rational[256][n + 1];
        for (int r = 0; r < 256; r++) { int i = r / 16, j = r % 16; for (int c = 0; c < n; c++) A[r][c] = re(lm.get(c)[i][j]); A[r][n] = re(X[i][j]); }
        int[] pc = new int[256]; Arrays.fill(pc, -1); int row = 0;
        for (int c = 0; c < n && row < 256; c++) { int piv = -1; for (int r = row; r < 256; r++) if (A[r][c].signum() != 0) { piv = r; break; } if (piv < 0) continue; Rational[] tt = A[piv]; A[piv] = A[row]; A[row] = tt; Rational inv = Rational.ONE.divide(A[row][c]);
            for (int j = c; j <= n; j++) A[row][j] = A[row][j].multiply(inv); for (int r = 0; r < 256; r++) { if (r == row || A[r][c].signum() == 0) continue; Rational f = A[r][c]; for (int j = c; j <= n; j++) if (A[row][j].signum() != 0) A[r][j] = A[r][j].subtract(f.multiply(A[row][j])); } pc[row] = c; row++; }
        for (int r = row; r < 256; r++) if (A[r][n].signum() != 0) return null;
        Kq[][] o = zero(16); for (int r = 0; r < row; r++) if (A[r][n].signum() != 0) o = add(o, sc(em.get(pc[r]), new Kq(Qi.of(A[r][n]), Qi.ZERO))); return o; }
    static Rational re(Kq x) { need(Qi.isZero(x.b) && x.a.imaginary.signum() == 0, "real entry"); return x.a.real; }
    static Rational abs(Rational r) { return r.signum() < 0 ? r.negate() : r; }
    static boolean colourTrivial(G10 c, Kq[][] x) { for (int i = 1; i <= 8; i++) if (!isZ(comm(c.Lam[i], x))) return false; return true; }
    static boolean weakTrivial(G10 c, Kq[][] x) { for (Kq[][] T : new Kq[][][]{c.T1, c.T2, c.T3}) if (!isZ(comm(T, x))) return false; return true; }
    static BigInteger num(Kq x) { if (x == null || !Qi.isZero(x.b) || x.a.imaginary.signum() != 0) return BigInteger.ZERO; return x.a.real.numerator(); }
    static BigInteger den(Kq x) { if (x == null || !Qi.isZero(x.b) || x.a.imaginary.signum() != 0) return BigInteger.ONE; return x.a.real.denominator(); }
}
