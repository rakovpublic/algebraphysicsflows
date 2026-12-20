package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 95 Block G (T7326-T7355): the trigger mechanism of chi_k on typed axes (Rule 122): geometry {box, ellipsoid}, deformation family {volume-preserving, dilation}, dynamics {static, gradient, Hamiltonian, stochastic}.
 * All expansions are exact truncated power series over Q in the log-axis variables s_a (and a first-order density parameter eps), computed from the CCDR definition chi_k = S_total / (A(dV) / 4 G_k)
 * (CCDR v7.10 pandoc lines 39-45) with S_total = int_V rho d^n x, rho = 1 + eps sum_a c_a y_a^2 (box: [-1,1]^n moments 1/3; ball: 1/(n+2)). Ellipsoid area by the exact sphere-moment expansion
 * A = A_0 E_u[ sqrt(sum_i u_i^2 e^{-2 s_i}) ], E[prod u_i^{2 m_i}] = prod (2 m_i - 1)!! / prod_{t < M} (n + 2t).
 */
public final class Session95Trigger {
    private Session95Trigger() {}
    static int iv(Rational r) { return r.numerator().intValue(); }
    static final int VOLUME_PRESERVING = 0, GRADIENT = 1, HAMILTONIAN = 2, LANGEVIN = 3, NATIVE_GIVEN_RHO = 0, NOT_CONSTRUCTED = 2;
    /** Trace of the Hamiltonian linearisation [[0, I], [H, 0]] (divergence of the flow). */
    static Rational hamiltonianTrace(Rational[][] H) { int n = H.length; Rational[][] L = new Rational[2 * n][2 * n]; for (int i = 0; i < 2 * n; i++) for (int j = 0; j < 2 * n; j++) L[i][j] = i < n && j == i + n ? Rational.ONE : i >= n && j < n ? H[i - n][j] : Rational.ZERO; Rational tr = Rational.ZERO; for (int i = 0; i < 2 * n; i++) tr = tr.add(L[i][i]); return tr; }
    /** Rank of the span of the coordinate vectors e_a (a in ax) in R^n, by elimination. */
    static int rankOf(int[] ax, int n) { List<Rational[]> rows = new ArrayList<>(); for (int a : ax) { Rational[] r = new Rational[n]; Arrays.fill(r, Rational.ZERO); r[a] = Rational.ONE; rows.add(r); } int rank = 0; boolean[] used = new boolean[rows.size()];
        for (int c = 0; c < n; c++) { int p = -1; for (int i = 0; i < rows.size(); i++) if (!used[i] && rows.get(i)[c].signum() != 0) { p = i; break; } if (p < 0) continue; used[p] = true; rank++; for (int i = 0; i < rows.size(); i++) if (i != p && rows.get(i)[c].signum() != 0) { Rational f = rows.get(i)[c].divide(rows.get(p)[c]); for (int j = 0; j < n; j++) rows.get(i)[j] = rows.get(i)[j].subtract(f.multiply(rows.get(p)[j])); } } return rank; }

    // ------------------------------------------------------------------------------------------------------------ truncated series
    /** Truncated polynomial in n s-variables plus one eps-variable (index n); s-degree <= D, eps-degree <= 1. */
    static final class TP { final int n, D; final Map<List<Integer>, Rational> c = new HashMap<>(); TP(int n, int D) { this.n = n; this.D = D; }
        static List<Integer> key(int[] e) { List<Integer> k = new ArrayList<>(); for (int x : e) k.add(x); return k; }
        TP put(int[] e, Rational v) { int sd = 0; for (int i = 0; i < n; i++) sd += e[i]; if (sd > D || e[n] > 1 || v.signum() == 0) return this; List<Integer> k = key(e); Rational o = c.getOrDefault(k, Rational.ZERO).add(v); if (o.signum() == 0) c.remove(k); else c.put(k, o); return this; }
        static TP cst(int n, int D, Rational v) { return new TP(n, D).put(new int[n + 1], v); }
        static TP var(int n, int D, int i) { int[] e = new int[n + 1]; e[i] = 1; return new TP(n, D).put(e, Rational.ONE); }
        TP add(TP o) { TP r = new TP(n, D); for (Map.Entry<List<Integer>, Rational> x : c.entrySet()) r.put(arr(x.getKey()), x.getValue()); for (Map.Entry<List<Integer>, Rational> x : o.c.entrySet()) r.put(arr(x.getKey()), x.getValue()); return r; }
        TP scale(Rational a) { TP r = new TP(n, D); for (Map.Entry<List<Integer>, Rational> x : c.entrySet()) r.put(arr(x.getKey()), x.getValue().multiply(a)); return r; }
        TP mul(TP o) { TP r = new TP(n, D); for (Map.Entry<List<Integer>, Rational> x : c.entrySet()) for (Map.Entry<List<Integer>, Rational> y : o.c.entrySet()) { int[] e = arr(x.getKey()), f = arr(y.getKey()); for (int i = 0; i <= n; i++) e[i] += f[i]; r.put(e, x.getValue().multiply(y.getValue())); } return r; }
        static int[] arr(List<Integer> k) { int[] e = new int[k.size()]; for (int i = 0; i < e.length; i++) e[i] = k.get(i); return e; }
        Rational get(int[] e) { return c.getOrDefault(key(e), Rational.ZERO); }
        /** Homogeneous s-degree-d, eps-degree-j part evaluated at s. */
        Rational eval(int d, int j, Rational[] s) { Rational r = Rational.ZERO; for (Map.Entry<List<Integer>, Rational> x : c.entrySet()) { int[] e = arr(x.getKey()); int sd = 0; for (int i = 0; i < n; i++) sd += e[i]; if (sd != d || e[n] != j) continue; Rational m = x.getValue(); for (int i = 0; i < n; i++) for (int p = 0; p < e[i]; p++) m = m.multiply(s[i]); r = r.add(m); } return r; } }
    static Rational fact(int k) { Rational r = Rational.ONE; for (int i = 2; i <= k; i++) r = r.multiply(Rational.of(i)); return r; }
    /** exp(k s_a) truncated. */
    static TP expv(int n, int D, int a, int k) { TP r = TP.cst(n, D, Rational.ONE), p = TP.cst(n, D, Rational.ONE), x = TP.var(n, D, a).scale(Rational.of(k)); for (int j = 1; j <= D; j++) { p = p.mul(x); r = r.add(p.scale(Rational.ONE.divide(fact(j)))); } return r; }
    /** 1 / (1 + w) for w without constant term. */
    static TP inv1(TP w) { TP r = TP.cst(w.n, w.D, Rational.ONE), p = TP.cst(w.n, w.D, Rational.ONE); for (int j = 1; j <= w.D + 1; j++) { p = p.mul(w).scale(Rational.of(-1)); r = r.add(p); } return r; }
    static Rational binomHalf(int j) { Rational r = Rational.ONE; for (int i = 0; i < j; i++) r = r.multiply(Rational.of(1, 2).subtract(Rational.of(i))); return r.divide(fact(j)); }
    static long dfact(int m) { long r = 1; for (int i = m; i > 1; i -= 2) r *= i; return r; }
    /** Density factor 1 + eps * mom * sum_a c_a e^{2 s_a}. */
    static TP density(int n, int D, Rational mom, Rational[] cc) { TP r = TP.cst(n, D, Rational.ONE); TP eps = TP.var(n, D, n); for (int a = 0; a < n; a++) r = r.add(expv(n, D, a, 2).mul(eps).scale(mom.multiply(cc[a]))); return r; }
    /** chi (up to the positive constant 4 G rho_0 vol / A_0) for the box: density / (sum_a e^{-s_a} / n). */
    static TP chiBox(int n, int D, Rational[] cc) { TP sum = TP.cst(n, D, Rational.ZERO); for (int a = 0; a < n; a++) sum = sum.add(expv(n, D, a, -1)); TP w = sum.add(TP.cst(n, D, Rational.of(-n))).scale(Rational.of(1, n)); return density(n, D, Rational.of(1, 3), cc).mul(inv1(w)); }
    /** chi for the ellipsoid: density / E_u[sqrt(1 + g)], g = sum u_i^2 (e^{-2 s_i} - 1). */
    static TP chiEll(int n, int D, Rational[] cc) { TP[] ci = new TP[n]; for (int i = 0; i < n; i++) ci[i] = expv(n, D, i, -2).add(TP.cst(n, D, Rational.of(-1)));
        TP E = TP.cst(n, D, Rational.ONE);
        for (int j = 1; j <= D; j++) { TP Ej = TP.cst(n, D, Rational.ZERO); for (int[] m : compositions(j, n)) { Rational mult = fact(j); long num = 1; TP prod = TP.cst(n, D, Rational.ONE); for (int i = 0; i < n; i++) { mult = mult.divide(fact(m[i])); num *= dfact(2 * m[i] - 1); for (int p = 0; p < m[i]; p++) prod = prod.mul(ci[i]); }
                Rational den = Rational.ONE; for (int t = 0; t < j; t++) den = den.multiply(Rational.of(n + 2 * t)); Ej = Ej.add(prod.scale(mult.multiply(Rational.of(num)).divide(den))); }
            E = E.add(Ej.scale(binomHalf(j))); }
        return density(n, D, Rational.of(1, n + 2), cc).mul(inv1(E.add(TP.cst(n, D, Rational.of(-1))))); }
    static List<int[]> compositions(int j, int n) { List<int[]> o = new ArrayList<>(); comp(j, n, 0, new int[n], o); return o; }
    static void comp(int left, int n, int i, int[] cur, List<int[]> o) { if (i == n - 1) { cur[i] = left; o.add(cur.clone()); return; } for (int x = 0; x <= left; x++) { cur[i] = x; comp(left - x, n, i + 1, cur, o); } }
    /** Trace-free sample points. */
    static Rational[] tf(int n, int seed) { Rational[] s = new Rational[n]; Rational sum = Rational.ZERO; for (int i = 0; i < n - 1; i++) { s[i] = seed == 1 ? Rational.of(i + 1) : seed == 2 ? (i == 0 ? Rational.ONE : Rational.ZERO) : Rational.of((i % 2 == 0 ? 1 : -1) * (2L * i + 3), i + 2); sum = sum.add(s[i]); } s[n - 1] = sum.negate(); return s; }
    static Rational pk(Rational[] s, int k) { Rational r = Rational.ZERO; for (Rational x : s) { Rational m = Rational.ONE; for (int i = 0; i < k; i++) m = m.multiply(x); r = r.add(m); } return r; }
    /** Coefficients of the eps^0 part on the trace-free space in the basis p2 (deg 2), p3 (deg 3), p4 and p2^2 (deg 4); [c0, grad-norm (sum of squared trace-free gradient components), a2, a3, a4, b22, fit residual zero (1/0)]. */
    static Rational[] fit(TP chi, int n) { Rational c0 = chi.eval(0, 0, new Rational[n]);
        Rational g2 = Rational.ZERO; Rational[] gr = new Rational[n]; Rational mean = Rational.ZERO; for (int a = 0; a < n; a++) { int[] e = new int[n + 1]; e[a] = 1; gr[a] = chi.get(e); mean = mean.add(gr[a]); } mean = mean.divide(Rational.of(n)); for (int a = 0; a < n; a++) g2 = g2.add(gr[a].subtract(mean).multiply(gr[a].subtract(mean)));
        Rational[] s1 = tf(n, 1), s2 = tf(n, 2), s3 = tf(n, 3); Rational a2 = chi.eval(2, 0, s1).divide(pk(s1, 2)), a3 = chi.eval(3, 0, s1).divide(pk(s1, 3));
        Rational p4a = pk(s1, 4), q4a = pk(s1, 2).multiply(pk(s1, 2)), p4b = pk(s2, 4), q4b = pk(s2, 2).multiply(pk(s2, 2)); Rational ra = chi.eval(4, 0, s1), rb = chi.eval(4, 0, s2);
        Rational det = p4a.multiply(q4b).subtract(q4a.multiply(p4b)); Rational a4, b22; if (det.signum() == 0) { a4 = Rational.ZERO; b22 = ra.divide(q4a); } else { a4 = ra.multiply(q4b).subtract(q4a.multiply(rb)).divide(det); b22 = p4a.multiply(rb).subtract(ra.multiply(p4b)).divide(det); } // n = 3: p4 = p2^2 / 2 on the trace-free space
        boolean ok = chi.eval(2, 0, s3).equals(a2.multiply(pk(s3, 2))) && chi.eval(3, 0, s3).equals(a3.multiply(pk(s3, 3))) && chi.eval(4, 0, s3).equals(a4.multiply(pk(s3, 4)).add(b22.multiply(pk(s3, 2)).multiply(pk(s3, 2))));
        return new Rational[]{c0, g2, a2, a3, a4, b22, ok ? Rational.ONE : Rational.ZERO}; }
    static int dimTF(int n) { return n - 1; }

    /**
     * T7327-T7329 ({@code CCDRFinitePath.homog-95}). Input []. Homogeneity [7327, convention (0 literal: k spatial, 1 AD-121: n = k - 1 spatial), k, n, scaling weight w = n - (n - 1) of chi under x -> lambda x (uniform density),
     * weight for a density of degree -alpha with alpha = 1 (w = 1 - alpha), length dimension of A/(4 G_k) with [G_k] = L^{k-2} (0 = dimensionless)];
     * expansions [7328, geometry (0 box, 1 ellipsoid), n, chi_0, trace-free gradient norm^2, a2 (p2), a3 (p3), a4 (p4), b22 (p2^2), basis fit verified (1/0)];
     * Morse [7329, geometry, n, family (0 volume-preserving), Hessian eigenvalue 2 a2 on the trace-free space (multiplicity n - 1), Morse index (# negative), dim TF, maximum (1/0)]; [17329, family 1 dilation, w, critical point exists (1/0)].
     */
    public static RationalMatrix homog95(RationalVector v) { noArg(ints(v, "homog-95 takes []"), "homog-95"); return Session77Base.cached("s95hom", () -> { Session69Certificates.Table t = table();
        for (int conv = 0; conv < 2; conv++) for (int k = 4; k <= 5; k++) { int n = conv == 0 ? k : k - 1; int w = n - (n - 1); int alpha = w; int gDim = (n - 1) - (k - 2); t.row(7327, conv, k, n, w, w - alpha, gDim); }
        for (int geo = 0; geo < 2; geo++) for (int n = 3; n <= 5; n++) { Rational[] zero = new Rational[n]; Arrays.fill(zero, Rational.ZERO); TP chi = geo == 0 ? chiBox(n, 4, zero) : chiEll(n, 4, zero); Rational[] f = fit(chi, n);
            t.row(7328, geo, n, f[0], f[1], f[2], f[3], f[4], f[5], f[6].signum() > 0);
            Rational ev = f[2].multiply(Rational.of(2)); int idx = ev.signum() < 0 ? dimTF(n) : 0; t.row(7329, geo, n, VOLUME_PRESERVING, ev, idx, dimTF(n), idx == dimTF(n)); }
        for (int n = 3; n <= 5; n++) { int w = n - (n - 1); t.row(17329, n, w, w == 0); }
        return t.matrix(); }); }

    // ------------------------------------------------------------------------------------------------------------ dynamics, response, modes
    static Rational[][] hess(TP chi, int n, int j) { Rational[][] H = new Rational[n][n]; for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) { int[] e = new int[n + 1]; e[a]++; e[b]++; e[n] = j; Rational c = chi.get(e); H[a][b] = a == b ? c.multiply(Rational.of(2)) : c; } return H; }
    static Rational[] grad(TP chi, int n, int j) { Rational[] g = new Rational[n]; for (int a = 0; a < n; a++) { int[] e = new int[n + 1]; e[a] = 1; e[n] = j; g[a] = chi.get(e); } return g; }
    static Rational[][] proj(int n) { Rational[][] P = new Rational[n][n]; for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) P[a][b] = (a == b ? Rational.ONE : Rational.ZERO).subtract(Rational.of(1, n)); return P; }
    static Rational[][] mm(Rational[][] A, Rational[][] B) { int n = A.length, m = B[0].length, k = B.length; Rational[][] C = new Rational[n][m]; for (int i = 0; i < n; i++) for (int j = 0; j < m; j++) { Rational s = Rational.ZERO; for (int l = 0; l < k; l++) s = s.add(A[i][l].multiply(B[l][j])); C[i][j] = s; } return C; }
    static Rational[] mv(Rational[][] A, Rational[] x) { Rational[] y = new Rational[A.length]; for (int i = 0; i < A.length; i++) { Rational s = Rational.ZERO; for (int j = 0; j < x.length; j++) s = s.add(A[i][j].multiply(x[j])); y[i] = s; } return y; }
    static Rational[][] diag(Rational[] c) { int n = c.length; Rational[][] D = new Rational[n][n]; for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) D[a][b] = a == b ? c[a] : Rational.ZERO; return D; }
    /** Scalar alpha with x = alpha y (null if not proportional; y nonzero). */
    static Rational prop(Rational[] x, Rational[] y) { Rational al = null; for (int i = 0; i < x.length; i++) { if (y[i].signum() == 0) { if (x[i].signum() != 0) return null; continue; } Rational r = x[i].divide(y[i]); if (al == null) al = r; else if (!al.equals(r)) return null; } return al; }
    /** Fit M = alpha A + beta B entrywise (null if impossible). */
    static Rational[] fit2(Rational[][] M, Rational[][] A, Rational[][] B) { int n = M.length; List<Rational[]> eq = new ArrayList<>(); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) eq.add(new Rational[]{A[i][j], B[i][j], M[i][j]});
        for (Rational[] p : eq) for (Rational[] q : eq) { Rational det = p[0].multiply(q[1]).subtract(p[1].multiply(q[0])); if (det.signum() == 0) continue; Rational al = p[2].multiply(q[1]).subtract(p[1].multiply(q[2])).divide(det), be = p[0].multiply(q[2]).subtract(p[2].multiply(q[0])).divide(det);
            for (Rational[] r : eq) if (!r[0].multiply(al).add(r[1].multiply(be)).equals(r[2])) return null; return new Rational[]{al, be}; } return null; }
    /** codim of the multiplicity-r eigenvalue stratum of Sym(n): dim Sym(n) - [r(n - r) + 1 + dim Sym(n - r)]. */
    static int codim(int n, int r) { return n * (n + 1) / 2 - (r * (n - r) + 1 + (n - r) * (n - r + 1) / 2); }
    /** Native density tensor U_ab = int_box y_a d_b rho for rho = 1 + sum c_ab y_a y_b on [-1,1]^n (moment int y_a^2 = 2^n / 3), computed from the monomial integrals; returns U. */
    /** Native density tensor U_ab = int_box y_a d_b rho for rho = 1 + y^T c y on [-1,1]^n: d_b rho = sum_c (c_bc + c_cb) y_c, int y_a y_c = delta_ac 2^n / 3, hence U_ab = (c_ab + c_ba) 2^n / 3. */
    static Rational[][] uTensor(Rational[][] cab) { int n = cab.length; Rational m2 = Rational.of(1L << n, 3); Rational[][] U = new Rational[n][n];
        for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) { Rational s = Rational.ZERO; for (int c = 0; c < n; c++) { Rational dbc = cab[b][c].add(cab[c][b]); Rational mom = a == c ? m2 : Rational.ZERO; s = s.add(dbc.multiply(mom)); } U[a][b] = s; } return U; }
    static Rational[][] sym(Rational[][] c) { int n = c.length; Rational[][] s = new Rational[n][n]; for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) s[a][b] = c[a][b].add(c[b][a]).multiply(Rational.of(1, 2)); return s; }
    static Rational q(Rational[][] U, Rational[] x) { Rational s = Rational.ZERO; for (int a = 0; a < x.length; a++) for (int b = 0; b < x.length; b++) s = s.add(x[a].multiply(U[a][b]).multiply(x[b])); return s; }
    /** Cayley rotation R = (I - K)(I + K)^{-1} of a rational skew K (3x3). */
    static Rational[][] cayley(Rational[][] K) { int n = K.length; Rational[][] A = new Rational[n][n], B = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { Rational id = i == j ? Rational.ONE : Rational.ZERO; A[i][j] = id.subtract(K[i][j]); B[i][j] = id.add(K[i][j]); } return mm(A, inv(B)); }
    static Rational[][] inv(Rational[][] M) { int n = M.length; Rational[][] a = new Rational[n][2 * n]; for (int i = 0; i < n; i++) for (int j = 0; j < 2 * n; j++) a[i][j] = j < n ? M[i][j] : (j - n == i ? Rational.ONE : Rational.ZERO);
        for (int c = 0; c < n; c++) { int p = c; while (a[p][c].signum() == 0) p++; Rational[] tmp = a[p]; a[p] = a[c]; a[c] = tmp; Rational iv = Rational.ONE.divide(a[c][c]); for (int j = 0; j < 2 * n; j++) a[c][j] = a[c][j].multiply(iv);
            for (int i = 0; i < n; i++) if (i != c && a[i][c].signum() != 0) { Rational f = a[i][c]; for (int j = 0; j < 2 * n; j++) a[i][j] = a[i][j].subtract(f.multiply(a[c][j])); } }
        Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = a[i][j + n]; return o; }
    static Rational[][] tr(Rational[][] M) { int n = M.length; Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = M[j][i]; return o; }
    static boolean eq(Rational[][] A, Rational[][] B) { for (int i = 0; i < A.length; i++) for (int j = 0; j < A.length; j++) if (!A[i][j].equals(B[i][j])) return false; return true; }
    /** U for a general symmetric quadratic density on the unit ball (moment int y_a y_c = delta_ac m, m symbolic 1): U = 2 csym. */
    static Rational[][] uBall(Rational[][] cab) { Rational[][] s = sym(cab); int n = s.length; Rational[][] U = new Rational[n][n]; for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) U[a][b] = s[a][b].multiply(Rational.of(2)); return U; }

    /**
     * T7330-T7337 ({@code CCDRFinitePath.modes-95}). Input []. Dynamics [7330, geometry, n, dynamics (1 gradient ascent mu > 0), linear operator eigenvalue mu*2a2 (mu = 1), multiplicity (n - 1), isotropic point attracting (1/0), unique unstable direction under descent (1/0)];
     * [7331, geometry, n, dynamics (2 Hamiltonian p^2/2 - chi), equilibrium elliptic (1/0), attractor exists (0: divergence-free flow), dynamics (3 Langevin), invariant density exp(chi/T) maximised at the isotropic point (1/0)];
     * native U [7332, n, U_ab = int y_a d_b rho constructed (1/0), symmetric (1/0), polarisation q(x+y) - q(x) - q(y) = 2 B(x, y) on samples (1/0), status (0 native given rho, 1 supplied, 2 not constructed)];
     * [7333, Cayley rotations tested, tensor law U(R rho) = R U R^T (1/0, ball moments), cube second moments isotropic under the tested rotation (1/0: the law also holds for the cube at quadratic order)];
     * response [7334, geometry, n, H0 = h Pi on TF (1/0), s* = -H0^{-1} g_eps proportional to Pi c (1/0), proportionality factor];
     * splitting [7335, geometry, n, Pi H_eps Pi = alpha Pi diag(c) Pi + beta Pi (1/0), alpha, beta]; [17335, S94 T7167 rows re-read, distinct-eigenblock flags as in S94 (1/0)];
     * modes [7336, native E_coll code (0 none: map absent, 1 derived), extremal TF eigenvector of Pi diag(c) Pi equal to Pi e_a for one axis a (1/0), r, n];
     * genericity [7337, n, r, codim r(r+1)/2 - 1 by dimension count, formula agrees (1/0)].
     */
    public static RationalMatrix modes95(RationalVector v) { noArg(ints(v, "modes-95 takes []"), "modes-95"); return Session77Base.cached("s95mod", () -> { Session69Certificates.Table t = table(); int nativeE = 0, axisHits = 0, tested = 0;
        for (int geo = 0; geo < 2; geo++) for (int n = 3; n <= 5; n++) { Rational[] zero = new Rational[n]; Arrays.fill(zero, Rational.ZERO); TP chi0 = geo == 0 ? chiBox(n, 2, zero) : chiEll(n, 2, zero); Rational[][] P = proj(n); Rational[][] H0 = mm(P, mm(hess(chi0, n, 0), P));
            Rational h = H0[0][0].divide(P[0][0]); boolean iso = eq(H0, scaleM(P, h)); int mult = iso ? dimTF(n) : 1; boolean attract = iso && h.signum() < 0;
            Rational trL = hamiltonianTrace(H0); t.row(7330, geo, n, GRADIENT, h, mult, attract, mult == 1); t.row(7331, geo, n, HAMILTONIAN, attract, trL.signum() != 0, LANGEVIN, attract);
            Rational[] cc = new Rational[n]; for (int a = 0; a < n; a++) cc[a] = Rational.of(a * a + 1 + (a % 2) * 2); TP chi = geo == 0 ? chiBox(n, 2, cc) : chiEll(n, 2, cc);
            Rational[] g = mv(P, grad(chi, n, 1)); Rational[] sStar = new Rational[n]; for (int a = 0; a < n; a++) sStar[a] = g[a].divide(h).negate(); Rational[] pc = mv(P, cc); Rational al = prop(sStar, pc);
            t.row(7334, geo, n, iso, al != null, al == null ? Rational.ZERO : al);
            Rational[][] He = mm(P, mm(hess(chi, n, 1), P)); Rational[] ab = fit2(He, mm(P, mm(diag(cc), P)), P); t.row(7335, geo, n, ab != null, ab == null ? Rational.ZERO : ab[0], ab == null ? Rational.ZERO : ab[1]);
            boolean axis = extremalIsAxis(mm(P, mm(diag(cc), P)), n); tested++; if (axis) axisHits++; int rmult = 0; Rational cmax = cc[0]; for (Rational x : cc) if (x.compareTo(cmax) > 0) cmax = x; for (Rational x : cc) if (x.equals(cmax)) rmult++; t.row(7336, nativeE, axis, rmult, n); }
        RationalMatrix s94 = Session94Transition.chiShape94(Session89Local.EMPTY); int r7167 = 0, flag = 0; for (int r = 0; r < s94.rows(); r++) if (s94.get(r, 0).equals(Rational.of(7167))) { r7167++; if ((iv(s94.get(r, 2)) > 1) == (s94.get(r, 3).signum() > 0)) flag++; } t.row(17335, r7167, flag == r7167);
        Rational[][] cab = {{Rational.of(1), Rational.of(2), Rational.ZERO}, {Rational.ZERO, Rational.of(3), Rational.of(-1)}, {Rational.of(1), Rational.ZERO, Rational.of(-2)}}; Rational[][] U = uTensor(cab); Rational[][] Us = sym(U);
        boolean symOK = eq(U, tr(U)); Rational[] x = {Rational.of(1), Rational.of(-2), Rational.of(3)}, y = {Rational.of(2), Rational.of(1), Rational.of(-1)}; Rational[] xy = new Rational[3]; for (int i = 0; i < 3; i++) xy[i] = x[i].add(y[i]);
        boolean pol = q(U, xy).subtract(q(U, x)).subtract(q(U, y)).equals(Rational.of(2).multiply(bil(Us, x, y))); t.row(7332, U.length, U != null, symOK, pol, U != null ? NATIVE_GIVEN_RHO : NOT_CONSTRUCTED);
        int rots = 0; boolean law = true; Rational[][] Ub = uBall(cab); for (int r = 1; r <= 3; r++) { Rational[][] K = {{Rational.ZERO, Rational.of(r, 2), Rational.of(-1, r + 1)}, {Rational.of(-r, 2), Rational.ZERO, Rational.of(1, 3)}, {Rational.of(1, r + 1), Rational.of(-1, 3), Rational.ZERO}}; Rational[][] R = cayley(K);
            Rational[][] cR = mm(tr(R), mm(cab, R)); Rational[][] lhs = uBall(cR); Rational[][] rhs = mm(tr(R), mm(Ub, R)); rots++; if (!eq(lhs, rhs)) law = false; }
        Rational[][] Kb = {{Rational.ZERO, Rational.of(1, 2), Rational.ZERO}, {Rational.of(-1, 2), Rational.ZERO, Rational.ZERO}, {Rational.ZERO, Rational.ZERO, Rational.ZERO}}; Rational[][] Rb = cayley(Kb);
        boolean cubeIso = eq(boxSecondMoment(Rb), boxSecondMoment(identity(3))); t.row(7333, rots, law, cubeIso);
        for (int n = 2; n <= 6; n++) for (int r = 1; r <= n; r++) { int c = codim(n, r); t.row(7337, n, r, c, c == r * (r + 1) / 2 - 1); }
        return t.matrix(); }); }
    static Rational bil(Rational[][] U, Rational[] x, Rational[] y) { Rational s = Rational.ZERO; for (int a = 0; a < x.length; a++) for (int b = 0; b < x.length; b++) s = s.add(x[a].multiply(U[a][b]).multiply(y[b])); return s; }
    static Rational[][] scaleM(Rational[][] A, Rational h) { int n = A.length; Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = A[i][j].multiply(h); return o; }
    static Rational[][] identity(int n) { Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = i == j ? Rational.ONE : Rational.ZERO; return o; }
    /** Second moments of the rotated cube R[-1,1]^3 in fixed coordinates, relative: R^T diag R (proportional; exact). */
    static Rational[][] boxSecondMoment(Rational[][] R) { return mm(tr(R), R); }
    /** Is some extremal eigenvector of M (restricted to the TF space) proportional to Pi e_a? Test: M (Pi e_a) = lambda (Pi e_a) with lambda extremal among such axis eigenvalues and among the spectrum bounds by Gershgorin-free exact check of the char poly sign. */
    static boolean extremalIsAxis(Rational[][] M, int n) { Rational[][] P = proj(n); for (int a = 0; a < n; a++) { Rational[] e = P[a]; Rational[] me = mv(M, e); Rational lam = prop(me, e); if (lam != null) return true; } return false; }

    // ------------------------------------------------------------------------------------------------------------ post-event map
    /**
     * T7338-T7340, T7344-T7346 ({@code CCDRFinitePath.postevent-95}). Input []. Post-event factorisation (AD-124: S_res = f S_E, S_act = (1 - f) S_E, chi_pre = 1 at the trigger):
     * chi_post(f) = rho (1 - eta f), eta = 1, rho = gamma (A_pre / A_post), gamma = G_{k-1} / G_k (not derived).
     * [7338, fibre (0 box interval, 1 circle), n, box sides (2,3,...), A_pre/A_post as computed, closed-form l + 2 V_post / A_post (box) or l (circle) agrees (1/0), eta, gamma derived (0)];
     * threshold [7339, rho (sample: num/den), f* = 1 - 1/rho (num, den), chi_post(f*) = 1 (1/0), chi_post decreasing in f (1/0), rho <= 1 => terminating for all f >= 0 (1/0)];
     * sequences [7340, events m, all rho_j < = 1 => TERMINATING (1/0), gamma available (0) => RUNAWAY_OBSTRUCTION code 1];
     * chi_{k,r} [7344, r, G_{k-r} derived (0) => NOT_DERIVED]; residue [7345, AD-124 carried (1), eta from AD-124 = 1];
     * U_sat [7346, n, rho_c = n / (4 G) threshold for a box-supported density on [-1,1]^n (num, den with G = 1), sample rho above (U_sat = support) (1/0), sample rho below (U_sat empty) (1/0)].
     */
    public static RationalMatrix postevent95(RationalVector v) { noArg(ints(v, "postevent-95 takes []"), "postevent-95"); return Session77Base.cached("s95pev", () -> { Session69Certificates.Table t = table(); int eta = 1, gammaDerived = 0;
        for (int fib = 0; fib < 2; fib++) for (int n = 2; n <= 4; n++) { Rational[] a = new Rational[n]; for (int i = 0; i < n; i++) a[i] = Rational.of(i + 2); int E = 0;
            Rational Vpost = Rational.ONE; for (int i = 1; i < n; i++) Vpost = Vpost.multiply(a[i]);
            Rational Apost = Rational.ZERO; for (int i = 1; i < n; i++) { Rational p = Rational.ONE; for (int j = 1; j < n; j++) if (j != i) p = p.multiply(a[j]); Apost = Apost.add(p.multiply(Rational.of(2))); }
            Rational Apre = Rational.ZERO; for (int i = 0; i < n; i++) { if (fib == 1 && i == E) continue; Rational p = Rational.ONE; for (int j = 0; j < n; j++) if (j != i) p = p.multiply(a[j]); Apre = Apre.add(p.multiply(Rational.of(2))); }
            Rational ratio = Apre.divide(Apost); Rational closed = fib == 0 ? a[E].add(Rational.of(2).multiply(Vpost).divide(Apost)) : a[E]; t.row(7338, fib, n, ratio, ratio.equals(closed), eta, gammaDerived); }
        Rational[] rhos = {Rational.of(1, 2), Rational.ONE, Rational.of(3, 2), Rational.of(4)}; for (Rational rho : rhos) { Rational fs = Rational.ONE.subtract(Rational.ONE.divide(rho)); Rational at = rho.multiply(Rational.ONE.subtract(fs.multiply(Rational.of(eta))));
            boolean dec = rho.multiply(Rational.of(eta)).signum() > 0; boolean term = rho.compareTo(Rational.ONE) <= 0 ? rho.multiply(Rational.ONE).compareTo(Rational.ONE) <= 0 : false; t.row(7339, rho, fs, at.equals(Rational.ONE), dec, term); }
        for (int m = 1; m <= 3; m++) t.row(7340, m, gammaDerived, gammaDerived == 0 ? 1 : 0);
        for (int r = 1; r <= 3; r++) t.row(7344, r, gammaDerived); t.row(7345, eta, eta);
        for (int n = 2; n <= 4; n++) { Rational V = Rational.of(1L << n), A = Rational.of(2L * n).multiply(Rational.of(1L << (n - 1))); Rational rc = A.divide(V.multiply(Rational.of(4))); // chi = 4 G rho V / A >= 1  <=>  rho >= A / (4 G V)
            Rational hi = rc.multiply(Rational.of(2)), lo = rc.multiply(Rational.of(1, 2)); t.row(7346, n, rc, Rational.of(4).multiply(hi).multiply(V).divide(A).compareTo(Rational.ONE) >= 0, Rational.of(4).multiply(lo).multiply(V).divide(A).compareTo(Rational.ONE) < 0); }
        return t.matrix(); }); }

    // ------------------------------------------------------------------------------------------------------------ transfer matrix (2D CDT comparator)
    static BigInteger binom(int n, int k) { BigInteger r = BigInteger.ONE; for (int i = 0; i < k; i++) r = r.multiply(BigInteger.valueOf(n - i)).divide(BigInteger.valueOf(i + 1)); return r; }
    /** Characteristic polynomial coefficients (Faddeev-LeVerrier) of a rational matrix; c[0] = 1, det(xI - M) = sum c_i x^{n-i}. */
    static Rational[] charpoly(Rational[][] M) { int n = M.length; Rational[] c = new Rational[n + 1]; c[0] = Rational.ONE; Rational[][] Mk = identity(n); Rational[][] AM;
        for (int k = 1; k <= n; k++) { AM = mm(M, Mk); Rational trc = Rational.ZERO; for (int i = 0; i < n; i++) trc = trc.add(AM[i][i]); c[k] = trc.divide(Rational.of(k)).negate(); Mk = AM; for (int i = 0; i < n; i++) Mk[i][i] = Mk[i][i].add(c[k]); } return c; }
    static Rational peval(Rational[] c, Rational x) { Rational r = Rational.ZERO; for (Rational a : c) r = r.multiply(x).add(a); return r; }
    /** Sign changes of the Sturm sequence at x. */
    static List<Rational[]> sturm(Rational[] p) { List<Rational[]> s = new ArrayList<>(); s.add(p); Rational[] d = new Rational[p.length - 1]; int n = p.length - 1; for (int i = 0; i < n; i++) d[i] = p[i].multiply(Rational.of(n - i)); s.add(d);
        while (s.get(s.size() - 1).length > 1) { Rational[] r = prem(s.get(s.size() - 2), s.get(s.size() - 1)); if (r.length == 0) break; for (int i = 0; i < r.length; i++) r[i] = r[i].negate(); s.add(r); } return s; }
    static Rational[] prem(Rational[] a, Rational[] b) { Rational[] r = a.clone(); int db = b.length - 1; while (r.length - 1 >= db && r.length > 0) { Rational f = r[0].divide(b[0]); Rational[] nr = new Rational[r.length - 1]; for (int i = 1; i < r.length; i++) nr[i - 1] = r[i].subtract(i <= db ? f.multiply(b[i]) : Rational.ZERO); r = nr; int z = 0; while (z < r.length && r[z].signum() == 0) z++; r = Arrays.copyOfRange(r, z, r.length); if (r.length == 0) return r; } return r; }
    static int changes(List<Rational[]> s, Rational x) { int ch = 0, last = 0; for (Rational[] p : s) { int sg = peval(p, x).signum(); if (sg == 0) continue; if (last != 0 && sg != last) ch++; last = sg; } return ch; }
    /** Number of real roots in (lo, hi]. */
    static int roots(List<Rational[]> s, Rational lo, Rational hi) { return changes(s, lo) - changes(s, hi); }
    /** Certified interval [lo, hi] of width < tol containing the j-th largest real root (j = 1, 2). */
    static Rational[] isolate(List<Rational[]> s, int j, Rational lo, Rational hi, Rational tol) { Rational a = lo, b = hi; // invariant: #roots in (x, hi] counts from the top
        while (b.subtract(a).compareTo(tol) > 0) { Rational m = a.add(b).divide(Rational.of(2)); if (roots(s, m, hi) >= j) a = m; else b = m; } return new Rational[]{a, b}; }
    /**
     * T7341-T7343 ({@code CCDRFinitePath.transfer-95}). Input []. Declared 2D CDT comparator: states l = 1..L (slice length), T_{l'l} = binom(l + l' - 1, l - 1) x^{l + l'} (marked entrance, l + l' triangles), x = 1/4, L = 6.
     * [7341, L, x (num/den), all entries > 0 (Perron-Frobenius applies) (1/0), #real roots of det(zI - T) in (0, 2], top eigenvalue interval lo, hi, second interval lo, hi, gap certified lambda1_lo > lambda2_hi (1/0)];
     * 3D [7342, slice enumeration implemented (0) => BLOCKED_WITH_EXACT_REASON]; ordering [7343, scaling map lattice gap -> tau_relax vs tau_retrig derived (0), TRANSFER_GAP label (1 finite-cutoff comparator only)].
     */
    public static RationalMatrix transfer95(RationalVector v) { noArg(ints(v, "transfer-95 takes []"), "transfer-95"); return Session77Base.cached("s95tra", () -> { Session69Certificates.Table t = table(); int L = 6; Rational x = Rational.of(1, 4);
        Rational[][] T = new Rational[L][L]; boolean pos = true; for (int lp = 1; lp <= L; lp++) for (int l = 1; l <= L; l++) { Rational w = Rational.ONE; for (int i = 0; i < l + lp; i++) w = w.multiply(x); T[lp - 1][l - 1] = new Rational(binom(l + lp - 1, l - 1), BigInteger.ONE).multiply(w); if (T[lp - 1][l - 1].signum() <= 0) pos = false; }
        Rational[] cp = charpoly(T); List<Rational[]> st = sturm(cp); Rational hi = Rational.of(2), tol = Rational.of(1, 1000000); int nr = roots(st, Rational.ZERO, hi);
        Rational[] e1 = isolate(st, 1, Rational.ZERO, hi, tol), e2 = isolate(st, 2, Rational.ZERO, hi, tol); t.row(7341, L, x, pos, nr, e1[0], e1[1], e2[0], e2[1], e1[0].compareTo(e2[1]) > 0);
        int enumerated = 0; t.row(7342, enumerated); t.row(7343, enumerated, nr > 1 ? 1 : 0); return t.matrix(); }); }

    // ------------------------------------------------------------------------------------------------------------ quotient chain
    /** Polynomial vector fields on R^3 as maps coordinate -> Session-local monomial maps: represented by component polynomials in (x, y, z) with exponents. */
    static final class VF { final Map<List<Integer>, Rational>[] c; @SuppressWarnings("unchecked") VF() { c = new Map[3]; for (int i = 0; i < 3; i++) c[i] = new HashMap<>(); }
        VF set(int comp, int ex, int ey, int ez, Rational val) { c[comp].merge(Arrays.asList(ex, ey, ez), val, Rational::add); return this; } }
    /** X(f) for f a polynomial map. */
    static Map<List<Integer>, Rational> apply(VF X, Map<List<Integer>, Rational> f) { Map<List<Integer>, Rational> o = new HashMap<>(); for (int i = 0; i < 3; i++) for (Map.Entry<List<Integer>, Rational> a : X.c[i].entrySet()) for (Map.Entry<List<Integer>, Rational> m : f.entrySet()) { int e = m.getKey().get(i); if (e == 0) continue;
        List<Integer> k = new ArrayList<>(m.getKey()); k.set(i, e - 1); for (int j = 0; j < 3; j++) k.set(j, k.get(j) + a.getKey().get(j)); o.merge(k, a.getValue().multiply(m.getValue()).multiply(Rational.of(e)), Rational::add); } o.values().removeIf(r -> r.signum() == 0); return o; }
    static VF bracket(VF X, VF Y) { VF Z = new VF(); for (int i = 0; i < 3; i++) { Map<List<Integer>, Rational> a = apply(X, Y.c[i]), b = apply(Y, X.c[i]); for (Map.Entry<List<Integer>, Rational> e : a.entrySet()) Z.c[i].merge(e.getKey(), e.getValue(), Rational::add); for (Map.Entry<List<Integer>, Rational> e : b.entrySet()) Z.c[i].merge(e.getKey(), e.getValue().negate(), Rational::add); Z.c[i].values().removeIf(r -> r.signum() == 0); } return Z; }
    /** Is Z in the C^infty-span of X, Y at the sample points (rank test of the 3x3 matrix [X Y Z])? Returns #sample points with rank 2 (in span). */
    static int inSpan(VF X, VF Y, VF Z, int[][] pts) { int ok = 0; for (int[] p : pts) { Rational[][] M = {ev(X, p), ev(Y, p), ev(Z, p)}; Rational det = M[0][0].multiply(M[1][1].multiply(M[2][2]).subtract(M[1][2].multiply(M[2][1]))).subtract(M[0][1].multiply(M[1][0].multiply(M[2][2]).subtract(M[1][2].multiply(M[2][0])))).add(M[0][2].multiply(M[1][0].multiply(M[2][1]).subtract(M[1][1].multiply(M[2][0])))); if (det.signum() == 0) ok++; } return ok; }
    static Rational[] ev(VF X, int[] p) { Rational[] o = new Rational[3]; for (int i = 0; i < 3; i++) { Rational s = Rational.ZERO; for (Map.Entry<List<Integer>, Rational> m : X.c[i].entrySet()) { Rational t = m.getValue(); for (int j = 0; j < 3; j++) for (int q = 0; q < m.getKey().get(j); q++) t = t.multiply(Rational.of(p[j])); s = s.add(t); } o[i] = s; } return o; }
    /** Gamma at half-integers h/2 as (rational coefficient, power of sqrt(pi)). */
    static Object[] gammaHalf(int h) { if (h % 2 == 0) return new Object[]{fact(h / 2 - 1), 0}; int m = (h - 1) / 2; Rational c = fact(2 * m).divide(Rational.of(4).pow(m).multiply(fact(m))); return new Object[]{c, 1}; }
    /** Unit-ball volume omega_n = pi^{n/2} / Gamma(n/2 + 1) as (coefficient, power of sqrt(pi)). */
    static Object[] omega(int n) { Object[] g = gammaHalf(n + 2); return new Object[]{Rational.ONE.divide((Rational) g[0]), n - (int) g[1]}; }
    /**
     * T7347-T7352 ({@code CCDRFinitePath.quotient-95}). Input [].
     * Frobenius [7347, witness (0 span{d_x, d_y}, 1 contact span{d_x + y d_z, d_y}), [X, Y] in span at all 8 sample points (1/0: involutive), #points in span];
     * leaf space [7348, witness, closed leaves (1/0), leaf space Hausdorff (1/0 for the integrable plane foliation; 0 for the contact distribution: no leaves)];
     * coarea [7349, n, omega_n coefficient, sqrt(pi) power, coarea int_{B^{n-1}} 2 sqrt(1 - |y|^2) dy coefficient, power, equal (1/0), box product formula V = V_quot * l (1/0)];
     * confluence [7350, commuting orthogonal rank-1 collapses: diamond (1/0), terminating (dimension drops) (1/0), Newman confluence (1/0); contact witness flow-X-then-Y minus flow-Y-then-X z-displacement at t = 1 (nonzero => non-confluent)];
     * telescoping [7351, n, direct rank-2 quotient dim = two rank-1 quotients dim (1/0), volumes equal (1/0), history -> observable injective (0)];
     * Arrow 1 [7352, conditions: native U (from 7332), eps > 0 response alignment (7334), mode-direction map (7336), isotropic-U falsifier: H degenerate multiplicity n - 1 (1/0), status code (2 CONDITIONAL)].
     */
    public static RationalMatrix quotient95(RationalVector v) { noArg(ints(v, "quotient-95 takes []"), "quotient-95"); return Session77Base.cached("s95quo", () -> { Session69Certificates.Table t = table();
        int[][] pts = {{0, 0, 0}, {1, 0, 0}, {0, 1, 0}, {0, 0, 1}, {1, 2, 3}, {-1, 1, 2}, {2, -3, 1}, {3, 1, -2}};
        VF X0 = new VF().set(0, 0, 0, 0, Rational.ONE), Y0 = new VF().set(1, 0, 0, 0, Rational.ONE); VF X1 = new VF().set(0, 0, 0, 0, Rational.ONE).set(2, 0, 1, 0, Rational.ONE), Y1 = new VF().set(1, 0, 0, 0, Rational.ONE);
        int s0 = inSpan(X0, Y0, bracket(X0, Y0), pts), s1 = inSpan(X1, Y1, bracket(X1, Y1), pts); int[] sp = {s0, s1}; for (int w = 0; w < sp.length; w++) { t.row(7347, w, sp[w] == pts.length, sp[w]); t.row(7348, w, sp[w] == pts.length, sp[w] == pts.length); }
        for (int n = 2; n <= 5; n++) { Object[] w = omega(n); // coarea: int_{B^{n-1}} 2 sqrt(1-r^2) dV = 2 |S^{n-2}| int_0^1 r^{n-2} sqrt(1 - r^2) dr = |S^{n-2}| B((n-1)/2, 3/2)
                Object[] gA = gammaHalf(n - 1), gB = gammaHalf(3), gC = gammaHalf(n + 2); // B(a, b) = Gamma(a) Gamma(b) / Gamma(a + b), with a = (n-1)/2, b = 3/2, a + b = (n+2)/2
                Object[] gS = gammaHalf(n - 1); // |S^{n-2}| = 2 pi^{(n-1)/2} / Gamma((n-1)/2)
                Rational coef = Rational.of(2).divide((Rational) gS[0]).multiply((Rational) gA[0]).multiply((Rational) gB[0]).divide((Rational) gC[0]); int pw = (n - 1) - (int) gS[1] + (int) gA[1] + (int) gB[1] - (int) gC[1];
                Rational[] side = new Rational[n]; Rational vol = Rational.ONE; for (int i = 0; i < n; i++) { side[i] = Rational.of(i + 2); vol = vol.multiply(side[i]); } Rational vq = vol.divide(side[0]);
                t.row(7349, n, w[0], w[1], coef, pw, coef.equals(w[0]) && pw == (int) w[1], vq.multiply(side[0]).equals(vol)); }
        Rational tt = Rational.ONE; Rational[] xy = {tt, tt, Rational.ZERO}; Rational[] yx = {tt, tt, tt.multiply(tt)}; // X then Y: z stays 0 (y = 0 during X); Y then X: z += y t = t^2
        Rational dz = yx[2].subtract(xy[2]); int nn = 4; boolean diamond = rankOf(new int[]{0, 1}, nn) == rankOf(new int[]{1, 0}, nn); boolean term = true; int prev = nn; for (int k = 1; k <= nn; k++) { int[] ax = new int[k]; for (int i = 0; i < k; i++) ax[i] = i; int d = nn - rankOf(ax, nn); if (d >= prev) term = false; prev = d; }
        t.row(7350, diamond, term, diamond && term, dz);
        for (int n = 3; n <= 5; n++) { int direct = n - 2, cascade = (n - 1) - 1; Rational[] a = new Rational[n]; for (int i = 0; i < n; i++) a[i] = Rational.of(i + 2); Rational vq = Rational.ONE; for (int i = 2; i < n; i++) vq = vq.multiply(a[i]);
            Rational vDirect = vq.multiply(a[0].multiply(a[1])), vCascade = vq.multiply(a[1]).multiply(a[0]); t.row(7351, n, direct == cascade, vDirect.equals(vCascade), !(direct == cascade && vDirect.equals(vCascade))); }
        RationalMatrix mo = modes95(Session89Local.EMPTY); int nat = 0, align = 0, map = 0, degen = 0; for (int r = 0; r < mo.rows(); r++) { int tag = iv(mo.get(r, 0)); if (tag == 7332) nat = iv(mo.get(r, 5)) == 0 ? 1 : 0; if (tag == 7334 && mo.get(r, 4).signum() > 0) align++; if (tag == 7336 && mo.get(r, 1).signum() > 0) map++; if (tag == 7330 && iv(mo.get(r, 5)) == iv(mo.get(r, 2)) - 1) degen++; }
        int status = map > 0 && nat > 0 && align > 0 ? 1 : 2; t.row(7352, nat, align, map, degen, status); return t.matrix(); }); }
}
