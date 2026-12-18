package mathematics.jordan;

import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * U85-CX (T5561, PR-CX85): finite simplicial complexes of pure spinors in the Lambda^even C^5 model (Session84Base, cross-validated against the
 * native annihilators in Session 84). Vertices p = g_alpha exp(omega) . 1 with omega in Lambda^2 Q(i)^5; edges are A1 pairs (dim L_x cap L_y = 3);
 * simplices are cliques. Charts: alpha = 0 (big cell of 1) and alpha = beta (g_beta = gamma_1 gamma_2). Generation data are the frozen PR-CX85 lists.
 */
final class Session85Complex {
    private Session85Complex() {}
    static final int N = 32;
    /** Clifford generators gamma_i = e_i ^ + iota_i (i < 5) and gamma_{5+i} = i (e_i ^ - iota_i), Hermitian for the standard form on monomials (H-SPIN). */
    static RationalComplex[][] gamma(int a) { long[][] w = Session84Base.wedgeOp(a % 5), c = Session84Base.contrOp(a % 5); RationalComplex[][] m = Qi.zero(N, N);
        for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) { long x = a < 5 ? w[i][j] + c[i][j] : w[i][j] - c[i][j]; if (x != 0) m[i][j] = a < 5 ? cq(x) : new RationalComplex(Rational.ZERO, R(x)); } return m; }
    static RationalComplex[][] wedge(int i) { long[][] w = Session84Base.wedgeOp(i); RationalComplex[][] m = Qi.zero(N, N); for (int r = 0; r < N; r++) for (int c = 0; c < N; c++) if (w[r][c] != 0) m[r][c] = cq(w[r][c]); return m; }
    static RationalComplex[][] contr(int i) { long[][] w = Session84Base.contrOp(i); RationalComplex[][] m = Qi.zero(N, N); for (int r = 0; r < N; r++) for (int c = 0; c < N; c++) if (w[r][c] != 0) m[r][c] = cq(w[r][c]); return m; }
    /** Omega = sum_{i<j} omega_ij e_i ^ e_j ^ (omega as a 5x5 strictly upper array). */
    static RationalComplex[][] omegaOp(RationalComplex[][] om) { RationalComplex[][] O = Qi.zero(N, N); for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) if (!Qi.isZero(om[i][j])) O = Qi.add(O, Qi.scale(Qi.mul(wedge(i), wedge(j)), om[i][j])); return O; }
    /** exp(Omega) = 1 + Omega + Omega^2 / 2 (Omega^3 = 0 on Lambda C^5). */
    static RationalComplex[][] expOp(RationalComplex[][] om) { RationalComplex[][] O = omegaOp(om); RationalComplex[][] E = Qi.add(Qi.identity(N), O); return Qi.add(E, Qi.scale(Qi.mul(O, O), cq(R(1, 2)))); }
    static RationalComplex[][] gBeta() { return Qi.mul(gamma(0), gamma(1)); }
    static RationalComplex[][] gBetaInv() { return Qi.scale(gBeta(), cq(-1)); }
    static int mask(int i, int j) { return (1 << i) | (1 << j); }

    static final class Vertex { String name; int chart; RationalComplex[][] omega; RationalComplex[] p; }
    static final class Cx { String id; List<Vertex> V = new ArrayList<>(); boolean[][] adj; List<int[]> edges = new ArrayList<>(), tri = new ArrayList<>(); int maxClique; }

    /** omega from a spec "a e12 + b e34 ..." given as int triples {i, j, num, den} (1-based indices). */
    static RationalComplex[][] om(long[]... terms) { RationalComplex[][] o = new RationalComplex[5][5]; for (RationalComplex[] r : o) Arrays.fill(r, Qi.ZERO); for (long[] t : terms) o[(int) t[0] - 1][(int) t[1] - 1] = o[(int) t[0] - 1][(int) t[1] - 1].add(cq(R(t[2], t[3]))); return o; }
    static long[] e(int i, int j) { return new long[]{i, j, 1, 1}; }
    static long[] e(int i, int j, long num, long den) { return new long[]{i, j, num, den}; }
    static Vertex vertex(String name, int chart, RationalComplex[][] omega) { Vertex v = new Vertex(); v.name = name; v.chart = chart; v.omega = omega; RationalComplex[] one = Qi.unit(N, 0);
        RationalComplex[] p = Qi.apply(expOp(omega), one); if (chart == 1) p = Qi.apply(gBeta(), p); v.p = p; return v; }

    /** Frozen PR-CX85 complexes, in registry order. */
    static List<Cx> all() { return Session78Base.memo("s85cx", () -> { List<Cx> L = new ArrayList<>();
        L.add(cx("CX-LINE4", v0("0"), v0("e12", e(1, 2)), v0("2e12", e(1, 2, 2, 1)), v0("3e12", e(1, 2, 3, 1))));
        L.add(cx("CX-PLANE", v0("0"), v0("e12", e(1, 2)), v0("e13", e(1, 3)), v0("e12+e13", e(1, 2), e(1, 3))));
        L.add(cx("CX-TWOLINE", v0("0"), v0("e12", e(1, 2)), v0("e34", e(3, 4)), v0("2e12", e(1, 2, 2, 1))));
        L.add(cx("CX-C4", v0("0"), v0("e12", e(1, 2)), v0("e12+e34", e(1, 2), e(3, 4)), v0("e34", e(3, 4))));
        L.add(cx("CX-C6", v0("0"), v0("e12", e(1, 2)), v0("e12+e34", e(1, 2), e(3, 4)), v0("e12+e34+e15", e(1, 2), e(3, 4), e(1, 5)), v0("e34+e15", e(3, 4), e(1, 5)), v0("e15", e(1, 5))));
        L.add(cx("CX-C4-REF", v0("0"), v0("e12/2", e(1, 2, 1, 2)), v0("e12", e(1, 2)), v0("e12+e34/2", e(1, 2), e(3, 4, 1, 2)), v0("e12+e34", e(1, 2), e(3, 4)), v0("e12/2+e34", e(1, 2, 1, 2), e(3, 4)), v0("e34", e(3, 4)), v0("e34/2", e(3, 4, 1, 2))));
        L.add(cx("CX-LINE4-REF", v0("0"), v0("e12/2", e(1, 2, 1, 2)), v0("e12", e(1, 2)), v0("3e12/2", e(1, 2, 3, 2)), v0("2e12", e(1, 2, 2, 1)), v0("5e12/2", e(1, 2, 5, 2)), v0("3e12", e(1, 2, 3, 1))));
        L.add(cx("CX-PL", v0("0"), v0("e12", e(1, 2)), v0("e13", e(1, 3)), v0("e14", e(1, 4))));
        L.add(cx("CX-2CH", v0("0"), v0("e12", e(1, 2)), v0("e12+e34", e(1, 2), e(3, 4)), v0("e34", e(3, 4)), vb("b:0"), vb("b:e34", e(3, 4)), vb("b:e35", e(3, 5))));
        L.add(cx("CX-MIX", v0("0"), v0("e12", e(1, 2)), v0("2e12", e(1, 2, 2, 1)), v0("e13", e(1, 3)), v0("e12+e13", e(1, 2), e(1, 3)), v0("e45", e(4, 5))));
        return L; }); }
    static Vertex v0(String n, long[]... t) { return vertex(n, 0, om(t)); }
    static Vertex vb(String n, long[]... t) { return vertex(n, 1, om(t)); }
    static Cx cx(String id, Vertex... vs) { Cx c = new Cx(); c.id = id; c.V.addAll(Arrays.asList(vs)); int n = vs.length; c.adj = new boolean[n][n];
        List<List<Object[]>> Ls = new ArrayList<>(); for (Vertex v : vs) { List<Object[]> L = Session84Base.modelL(v.p); need(Session84Base.rankF(L, 10) == 5, "vertex " + v.name + " pure"); Ls.add(L); }
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) if (Session84Base.capDim(Ls.get(i), Ls.get(j), 10) == 3) { c.adj[i][j] = c.adj[j][i] = true; c.edges.add(new int[]{i, j}); }
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) for (int k = j + 1; k < n; k++) if (c.adj[i][j] && c.adj[j][k] && c.adj[i][k]) c.tri.add(new int[]{i, j, k});
        c.maxClique = maxClique(c.adj); return c; }
    static int maxClique(boolean[][] A) { int n = A.length, best = n > 0 ? 1 : 0; for (int m = 1; m < (1 << n); m++) { int b = Integer.bitCount(m); if (b <= best) continue; boolean ok = true; for (int i = 0; i < n && ok; i++) if ((m & (1 << i)) != 0) for (int j = i + 1; j < n; j++) if ((m & (1 << j)) != 0 && !A[i][j]) { ok = false; break; } if (ok) best = b; } return best; }
    static int components(boolean[][] A) { int n = A.length; int[] seen = new int[n]; int c = 0; for (int s = 0; s < n; s++) { if (seen[s] != 0) continue; c++; Deque<Integer> q = new ArrayDeque<>(); q.add(s); seen[s] = 1; while (!q.isEmpty()) { int x = q.poll(); for (int y = 0; y < n; y++) if (A[x][y] && seen[y] == 0) { seen[y] = 1; q.add(y); } } } return c; }
    static List<Integer> nbrs(Cx c, int x) { List<Integer> o = new ArrayList<>(); for (int y = 0; y < c.V.size(); y++) if (c.adj[x][y]) o.add(y); return o; }
    /** Line criterion at x: rank{p_x, p_y : y ~ x} = 2 (the S83 rank-2 A3 criterion with centre p_x). */
    static boolean lineAt(Cx c, int x) { List<RationalComplex[]> s = new ArrayList<>(); s.add(c.V.get(x).p); for (int y : nbrs(c, x)) s.add(c.V.get(y).p); return Qi.rank(Qi.columns(s, N)) == 2; }
    /** Native A3 at x: all N_y = L_x cap L_y equal (S83 definition), for vertices with at least one neighbour. */
    static boolean a3At(Cx c, int x) { List<Integer> nb = nbrs(c, x); if (nb.isEmpty()) return false; List<Object[]> Lx = Session84Base.modelL(c.V.get(x).p); List<List<Object[]>> Ns = new ArrayList<>();
        for (int y : nb) Ns.add(intersect(Lx, Session84Base.modelL(c.V.get(y).p), 10)); for (List<Object[]> Nn : Ns) if (!Session84Base.sameF(Nn, Ns.get(0), 10)) return false; return true; }
    /** Intersection of two subspaces of F^n given by spanning rows. */
    static List<Object[]> intersect(List<Object[]> A, List<Object[]> B, int n) { int a = A.size(), b = B.size(); List<Object[]> rows = new ArrayList<>();
        for (int k = 0; k < n; k++) { Object[] r = new Object[a + b]; for (int i = 0; i < a; i++) r[i] = A.get(i)[k]; for (int j = 0; j < b; j++) r[a + j] = ((RationalComplex) B.get(j)[k]).negate(); rows.add(r); }
        List<Object[]> ker = Session82Rho.kernel(Session84Base.F, rows, a + b); List<Object[]> out = new ArrayList<>();
        for (Object[] c : ker) { Object[] v = new Object[n]; for (int k = 0; k < n; k++) { RationalComplex s = Qi.ZERO; for (int i = 0; i < a; i++) s = s.add(((RationalComplex) c[i]).multiply((RationalComplex) A.get(i)[k])); v[k] = s; } out.add(v); }
        return out; }
    /** Chart membership: chart 0 iff the scalar component is non-zero; chart beta iff the scalar component of g_beta^-1 p is non-zero. */
    static boolean inChart(Vertex v, int chart) { RationalComplex[] q = chart == 0 ? v.p : Qi.apply(gBetaInv(), v.p); return !Qi.isZero(q[0]); }
    /** Chart coordinates omega (upper 5x5) of p in chart alpha. */
    static RationalComplex[][] coords(Vertex v, int chart) { RationalComplex[] q = chart == 0 ? v.p : Qi.apply(gBetaInv(), v.p); need(!Qi.isZero(q[0]), "vertex outside chart"); RationalComplex[][] o = new RationalComplex[5][5]; for (RationalComplex[] r : o) Arrays.fill(r, Qi.ZERO);
        for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) o[i][j] = q[mask(i, j)].divide(q[0]); return o; }
    static RationalComplex[][] diff(RationalComplex[][] a, RationalComplex[][] b) { RationalComplex[][] o = new RationalComplex[5][5]; for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) o[i][j] = a[i][j].subtract(b[i][j]); return o; }
    /** Chart transporter T^alpha_xy = g_alpha exp(omega_y - omega_x) g_alpha^-1. */
    static RationalComplex[][] transporter(Vertex x, Vertex y, int chart) { RationalComplex[][] E = expOp(diff(coords(y, chart), coords(x, chart))); return chart == 0 ? E : Qi.mul(Qi.mul(gBeta(), E), gBetaInv()); }
    static boolean proportional(RationalComplex[] a, RationalComplex[] b) { return Qi.rank(Qi.columns(Arrays.asList(a, b), N)) <= 1; }
    static String sha(Cx c) { StringBuilder s = new StringBuilder(c.id); for (Vertex v : c.V) s.append('|').append(v.name).append(':').append(v.chart).append(':').append(Arrays.toString(v.p)); for (int[] e : c.edges) s.append('|').append(e[0]).append('-').append(e[1]); return s.toString(); }
}
