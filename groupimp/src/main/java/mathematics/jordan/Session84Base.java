package mathematics.jordan;

import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import java.util.*;
import static mathematics.jordan.Session77Base.*;

/**
 * Session 84 shared helpers (PR-I84, PR-A84): star data over U83 with native label decomposition y = s p + Psi(u), native A1 adjacency, Pluecker planes,
 * the frozen Lambda^even C^5 spinor model (cross-validated against native annihilators before use) and exact min-norm points (Wolfe) for Hilbert-Mumford rates.
 */
final class Session84Base {
    private Session84Base() {}
    static final Session82Rho.Fld F = Session83Universe.QI;
    static RationalComplex c(long v) { return Qi.of(Rational.of(v)); }
    static RationalComplex c(Rational v) { return Qi.of(v); }

    // ------------------------------------------------------------------------------------------------ stars
    static final class Star { int idx; String id; Session83Universe.Model m; Session83Universe.Eval v; List<RationalComplex[]> y = new ArrayList<>(), u = new ArrayList<>(); List<RationalComplex> s = new ArrayList<>(); int n() { return y.size(); } }
    static List<Star> stars() { return Session78Base.memo("s84stars", () -> { List<Star> out = new ArrayList<>(); List<Session83Universe.Model> M = Session83Universe.models(); List<RationalComplex[]> cols = new ArrayList<>(Session82Theta.ident().psi); cols.add(Session83Universe.p());
        RationalComplex[][] C = Qi.columns(cols, 16);
        for (int i = 0; i < M.size(); i++) { Star s = new Star(); s.idx = i; s.m = M.get(i); s.id = s.m.id; s.v = Session83Universe.eval(s.m);
            for (RationalComplex[] y : s.m.labels) { RationalComplex[] co = Qi.solve(C, y); need(co != null, "label in K_p"); s.y.add(y); s.u.add(Arrays.copyOf(co, 10)); s.s.add(co[10]); } out.add(s); }
        return out; }); }
    static List<Star> tnat() { List<Star> o = new ArrayList<>(); for (Star s : stars()) if (s.v.tnat) o.add(s); return o; }

    // ------------------------------------------------------------------------------------------------ native geometry
    static List<RationalComplex[]> N(RationalComplex[] x, RationalComplex[] y) { return Session81Annihilator.cap(Session81Annihilator.L(x), Session81Annihilator.L(y)); }
    static boolean adj(RationalComplex[] x, RationalComplex[] y) { return pure(x) && pure(y) && !proportional(x, y) && N(x, y).size() == 3; }
    static boolean sameSpace(List<RationalComplex[]> A, List<RationalComplex[]> B) { return Session81Annihilator.same(A, B, A.isEmpty() ? (B.isEmpty() ? 1 : B.get(0).length) : A.get(0).length); }
    static Object[] obj(RationalComplex[] u) { return Session83Universe.obj(u); }
    static boolean isZ(Object[] v) { for (Object z : v) if (!F.isZ(z)) return false; return true; }
    /** u ^ w in Lambda^4 (5 coordinates). */
    static Object[] w22(RationalComplex[] u, RationalComplex[] w) { return Session82Rho.wedge22(F, obj(u), obj(w)); }
    static boolean meet(RationalComplex[] u, RationalComplex[] w) { return isZ(w22(u, w)); }
    /** The plane P(u) = {v in C^5 : v ^ u = 0} (dimension 2 for a decomposable u != 0). */
    static List<Object[]> plane(RationalComplex[] u) { List<Object[]> rows = new ArrayList<>(); Object[][] cols = new Object[5][]; for (int m = 0; m < 5; m++) cols[m] = Session82Rho.wedge12(F, m, obj(u));
        for (int t = 0; t < 10; t++) { Object[] r = new Object[5]; for (int m = 0; m < 5; m++) r[m] = cols[m][t]; rows.add(r); } return Session82Rho.kernel(F, rows, 5); }
    static int rankF(List<Object[]> rows, int cols) { return rows.isEmpty() ? 0 : Session82Rho.rank(F, rows, cols); }
    static int capDim(List<Object[]> A, List<Object[]> B, int n) { List<Object[]> u = new ArrayList<>(A); u.addAll(B); return rankF(A, n) + rankF(B, n) - rankF(u, n); }
    static boolean sameF(List<Object[]> A, List<Object[]> B, int n) { List<Object[]> u = new ArrayList<>(A); u.addAll(B); int r = rankF(A, n); return r == rankF(B, n) && r == rankF(u, n); }

    // ------------------------------------------------------------------------------------------------ Lambda C^5 spinor model (frozen in PR-A84 spinor_model)
    static int sgnBefore(int mask, int i) { return (Integer.bitCount(mask & ((1 << i) - 1)) & 1) == 0 ? 1 : -1; }
    /** e_i ^ (32 x 32 integer). */
    static long[][] wedgeOp(int i) { long[][] m = new long[32][32]; for (int S = 0; S < 32; S++) if ((S & (1 << i)) == 0) m[S | (1 << i)][S] = sgnBefore(S, i); return m; }
    /** iota_{e*_i} (32 x 32 integer). */
    static long[][] contrOp(int i) { long[][] m = new long[32][32]; for (int S = 0; S < 32; S++) if ((S & (1 << i)) != 0) m[S & ~(1 << i)][S] = sgnBefore(S, i); return m; }
    static long[][] mm(long[][] a, long[][] b) { int n = a.length; long[][] o = new long[n][n]; for (int i = 0; i < n; i++) for (int k = 0; k < n; k++) if (a[i][k] != 0) for (int j = 0; j < n; j++) o[i][j] += a[i][k] * b[k][j]; return o; }
    static final int[] EVEN = new int[16], ODD = new int[16];
    static { int e = 0, o = 0; for (int S = 0; S < 32; S++) if ((Integer.bitCount(S) & 1) == 0) EVEN[e++] = S; else ODD[o++] = S; }
    /** Model vector (32 coordinates) of s + sum_t u_t e_{PAIR t}. */
    static RationalComplex[] modelVec(RationalComplex s, RationalComplex[] u) { RationalComplex[] v = Qi.zeros(32); v[0] = s; for (int t = 0; t < 10; t++) v[(1 << Session82Rho.PAIR[t][0]) | (1 << Session82Rho.PAIR[t][1])] = u[t]; return v; }
    /** Model annihilator {(w, xi) in C^5 + C^5* : (w ^ + iota_xi) y = 0} as kernel vectors (10 coordinates: w then xi). */
    static List<Object[]> modelL(RationalComplex[] y) { long[][][] G = new long[10][][]; for (int i = 0; i < 5; i++) { G[i] = wedgeOp(i); G[5 + i] = contrOp(i); }
        List<Object[]> rows = new ArrayList<>(); for (int r = 0; r < 32; r++) { Object[] row = new Object[10]; for (int g = 0; g < 10; g++) { RationalComplex z = Qi.ZERO; for (int c = 0; c < 32; c++) if (G[g][r][c] != 0 && !Qi.isZero(y[c])) z = z.add(y[c].multiply(c(G[g][r][c]))); row[g] = z; } rows.add(row); }
        return Session82Rho.kernel(F, rows, 10); }
    static boolean modelAdj(RationalComplex[] x, RationalComplex[] y) { return capDim(modelL(x), modelL(y), 10) == 3; }

    // ------------------------------------------------------------------------------------------------ exact min-norm point (Wolfe 1976), rationals
    static Rational dot(Rational[] a, Rational[] b) { Rational s = Rational.ZERO; for (int i = 0; i < a.length; i++) s = s.add(a[i].multiply(b[i])); return s; }
    static Rational[] minNorm(List<Rational[]> P0) { List<Rational[]> P = new ArrayList<>(); Set<String> seen = new HashSet<>(); for (Rational[] p : P0) if (seen.add(Arrays.toString(p))) P.add(p); int d = P.get(0).length;
        int best = 0; for (int i = 1; i < P.size(); i++) if (dot(P.get(i), P.get(i)).compareTo(dot(P.get(best), P.get(best))) < 0) best = i;
        List<Rational[]> S = new ArrayList<>(); List<Rational> lam = new ArrayList<>(); S.add(P.get(best)); lam.add(Rational.ONE); int guard = 0;
        while (true) { need(++guard < 10000, "Wolfe terminates"); Rational[] x = comb(S, lam, d); Rational xx = dot(x, x); int j = -1; Rational bv = null;
            for (int i = 0; i < P.size(); i++) { Rational v = dot(x, P.get(i)); if (bv == null || v.compareTo(bv) < 0) { bv = v; j = i; } }
            if (bv.compareTo(xx) >= 0) return x; boolean in = false; for (Rational[] s : S) if (Arrays.equals(s, P.get(j))) in = true; if (in) return x;
            S.add(P.get(j)); lam.add(Rational.ZERO);
            while (true) { need(++guard < 10000, "Wolfe minor cycle terminates"); Rational[] mu = affineMin(S); boolean pos = true; for (Rational m : mu) if (m.signum() <= 0) pos = false;
                if (pos) { lam = new ArrayList<>(Arrays.asList(mu)); break; }
                Rational th = null; for (int i = 0; i < mu.length; i++) if (mu[i].signum() <= 0) { Rational den = lam.get(i).subtract(mu[i]); if (den.signum() == 0) continue; Rational q = lam.get(i).divide(den); if (th == null || q.compareTo(th) < 0) th = q; }
                if (th == null) th = Rational.ZERO;
                for (int i = 0; i < mu.length; i++) lam.set(i, Rational.ONE.subtract(th).multiply(lam.get(i)).add(th.multiply(mu[i])));
                for (int i = S.size() - 1; i >= 0; i--) if (lam.get(i).signum() <= 0) { S.remove(i); lam.remove(i); }
                Rational tot = Rational.ZERO; for (Rational l : lam) tot = tot.add(l); for (int i = 0; i < lam.size(); i++) lam.set(i, lam.get(i).divide(tot)); } } }
    static Rational[] comb(List<Rational[]> S, List<Rational> lam, int d) { Rational[] x = new Rational[d]; Arrays.fill(x, Rational.ZERO); for (int i = 0; i < S.size(); i++) for (int c = 0; c < d; c++) x[c] = x[c].add(lam.get(i).multiply(S.get(i)[c])); return x; }
    static Rational[] affineMin(List<Rational[]> S) { int m = S.size(); Rational[][] A = new Rational[m + 1][m + 1]; Rational[] b = new Rational[m + 1];
        for (int i = 0; i < m; i++) { for (int j = 0; j < m; j++) A[i][j] = dot(S.get(i), S.get(j)); A[i][m] = Rational.ONE; b[i] = Rational.ZERO; } for (int j = 0; j < m; j++) A[m][j] = Rational.ONE; A[m][m] = Rational.ZERO; b[m] = Rational.ONE;
        Rational[] z = Session84Chevalley.solveQ(A, b); need(z != null, "affine min-norm system solvable"); return Arrays.copyOf(z, m); }

    // ------------------------------------------------------------------------------------------------ torus weights and Pluecker supports
    /** Trace-free SL5 weight of e_i ^ e_j. */
    static Rational[] chi(int t) { Rational[] w = new Rational[5]; for (int i = 0; i < 5; i++) w[i] = Rational.of(-2, 5); w[Session82Rho.PAIR[t][0]] = w[Session82Rho.PAIR[t][0]].add(Rational.ONE); w[Session82Rho.PAIR[t][1]] = w[Session82Rho.PAIR[t][1]].add(Rational.ONE); return w; }
    /** D5 weight of e_S in Lambda^even (x) det^-1/2. */
    static Rational[] spinW(int S) { Rational[] w = new Rational[5]; for (int i = 0; i < 5; i++) w[i] = Rational.of((S & (1 << i)) != 0 ? 1 : -1, 2); return w; }
    /** Weights of the non-zero Pluecker coordinates of span(rows) (rows over F, length n), weight of coordinate set I = sum of wt(i). Null if too many minors. */
    static List<Rational[]> plueckerSupport(List<Object[]> rows0, int n, java.util.function.IntFunction<Rational[]> wt, long limit) { List<Object[]> rows = new ArrayList<>(); for (Object[] r : rows0) { rows.add(r); if (rankF(rows, n) < rows.size()) rows.remove(rows.size() - 1); }
        int k = rows.size(); if (binom(n, k) > limit) return null; List<Rational[]> out = new ArrayList<>(); int[] I = new int[k]; for (int i = 0; i < k; i++) I[i] = i;
        while (true) { List<Object[]> sub = new ArrayList<>(); for (Object[] r : rows) { Object[] o = new Object[k]; for (int i = 0; i < k; i++) o[i] = r[I[i]]; sub.add(o); }
            if (rankF(sub, k) == k) { Rational[] w = new Rational[5]; Arrays.fill(w, Rational.ZERO); for (int i : I) { Rational[] x = wt.apply(i); for (int c = 0; c < 5; c++) w[c] = w[c].add(x[c]); } out.add(w); }
            int p = k - 1; while (p >= 0 && I[p] == n - k + p) p--; if (p < 0) break; I[p]++; for (int q = p + 1; q < k; q++) I[q] = I[q - 1] + 1; }
        return out; }
    static long binom(int n, int k) { long r = 1; for (int i = 1; i <= k; i++) r = r * (n - k + i) / i; return r; }
    static Rational sq(Rational[] x) { return dot(x, x); }
    static Rational[] zero5() { Rational[] w = new Rational[5]; Arrays.fill(w, Rational.ZERO); return w; }
}
