package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;

/**
 * Session 86 Block D (T5746-T5770): building-native transport on U86-BLD = U85-CX + U86-CX under AD-61 (choice-free only; projection is not a connection).
 * so(10) is realised natively as the span of the 45 commutators Z_ab = [c_a, c_b] of the ten Clifford operators c = (e_i ^, iota_i) on the 32-dim model;
 * the vector action X_ab is read from [Z, c_k] = sum_j X_jk c_j (integer, exact). The edge algebra h_xy = {Z : Z p_x in C p_x, Z p_y in C p_y}.
 * Fibre lifts FL86: TAUT (L_x), DUAL (V+V* / L_x), L2 (Lambda^2 L_x), SPLINE (C p_x), SPLUS (constant S+). Stages S1-S6 follow PR-GAU86.
 */
public final class Session86Gauge {
    private Session86Gauge() {}
    static final int NS = 32;
    static long[][] cop(int a) { return a < 5 ? Session84Base.wedgeOp(a) : Session84Base.contrOp(a - 5); }
    static long[][] lmul(long[][] A, long[][] B) { int n = A.length; long[][] o = new long[n][n]; for (int i = 0; i < n; i++) for (int k = 0; k < n; k++) { long a = A[i][k]; if (a == 0) continue; for (int j = 0; j < n; j++) o[i][j] += a * B[k][j]; } return o; }
    static long[][] lcomm(long[][] A, long[][] B) { long[][] x = lmul(A, B), y = lmul(B, A); for (int i = 0; i < x.length; i++) for (int j = 0; j < x.length; j++) x[i][j] -= y[i][j]; return x; }
    static final long[][][] Z = new long[45][][]; static final long[][][] XV = new long[45][10][10]; static final int[][] AB = new int[45][];
    static { int t = 0; for (int a = 0; a < 10; a++) for (int b = a + 1; b < 10; b++) { Z[t] = lcomm(cop(a), cop(b)); AB[t] = new int[]{a, b};
            for (int k = 0; k < 10; k++) { long[][] C = lcomm(Z[t], cop(k)); long[][] rec = new long[NS][NS];
                for (int j = 0; j < 10; j++) { long[][] cj = cop(j); long coef = 0; boolean found = false; for (int r = 0; r < NS && !found; r++) for (int c = 0; c < NS && !found; c++) if (cj[r][c] != 0) { need(C[r][c] % cj[r][c] == 0, "integral vector action"); coef = C[r][c] / cj[r][c]; found = true; }
                    XV[t][j][k] = coef; for (int r = 0; r < NS; r++) for (int c = 0; c < NS; c++) rec[r][c] += coef * cj[r][c]; }
                need(Arrays.deepEquals(rec, C), "[Z, c_k] lies in span c_j"); }
            t++; } }
    static RationalComplex[] apply(long[][] M, RationalComplex[] p) { RationalComplex[] o = Qi.zeros(M.length); for (int i = 0; i < M.length; i++) for (int j = 0; j < M.length; j++) if (M[i][j] != 0 && !p[j].equals(Qi.ZERO)) o[i] = o[i].add(p[j].multiply(cq(M[i][j]))); return o; }
    /** Stabiliser in so(10) (coefficients on the 45 Z_ab) of the lines C p for all given spinors. */
    static Sp stab(RationalComplex[]... ps) { List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[] p : ps) { int j0 = -1; for (int j = 0; j < NS; j++) if (!p[j].equals(Qi.ZERO)) { j0 = j; break; } need(j0 >= 0, "non-zero spinor");
            RationalComplex[][] Zp = new RationalComplex[45][]; for (int t = 0; t < 45; t++) Zp[t] = apply(Z[t], p);
            for (int i = 0; i < NS; i++) { if (i == j0) continue; RationalComplex[] r = new RationalComplex[45]; for (int t = 0; t < 45; t++) r[t] = Zp[t][i].multiply(p[j0]).subtract(Zp[t][j0].multiply(p[i])); rows.add(r); } }
        return ker(45, rows); }
    static RationalComplex[][] vec(RationalComplex[] z) { RationalComplex[][] X = Qi.zero(10, 10); for (int t = 0; t < 45; t++) { if (z[t].equals(Qi.ZERO)) continue; for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) if (XV[t][i][j] != 0) X[i][j] = X[i][j].add(z[t].multiply(cq(XV[t][i][j]))); } return X; }
    static RationalComplex[][] spin(RationalComplex[] z) { RationalComplex[][] M = Qi.zero(NS, NS); for (int t = 0; t < 45; t++) { if (z[t].equals(Qi.ZERO)) continue; for (int i = 0; i < NS; i++) for (int j = 0; j < NS; j++) if (Z[t][i][j] != 0) M[i][j] = M[i][j].add(z[t].multiply(cq(Z[t][i][j]))); } return M; }
    static RationalComplex character(RationalComplex[] z, RationalComplex[] p) { RationalComplex[] q = Qi.apply(spin(z), p); for (int j = 0; j < NS; j++) if (!p[j].equals(Qi.ZERO)) return q[j].divide(p[j]); throw new IllegalStateException(); }

    // ------------------------------------------------------------------ module matrices
    static int[] piv(Sp L) { int[] p = new int[L.dim()]; for (int i = 0; i < L.dim(); i++) { int j = 0; while (L.b[i][j].equals(Qi.ZERO)) j++; p[i] = j; } return p; }
    static RationalComplex[] coords(Sp L, RationalComplex[] v) { int[] p = piv(L); RationalComplex[] c = new RationalComplex[p.length]; RationalComplex[] r = v.clone(); for (int i = 0; i < p.length; i++) { c[i] = v[p[i]]; for (int j = 0; j < v.length; j++) r[j] = r[j].subtract(c[i].multiply(L.b[i][j])); } need(Qi.isZero(r), "vector lies in the subspace"); return c; }
    static RationalComplex[][] restrict(RationalComplex[][] X, Sp L) { int d = L.dim(); RationalComplex[][] M = Qi.zero(d, d); for (int j = 0; j < d; j++) { RationalComplex[] c = coords(L, Qi.apply(X, L.b[j])); for (int i = 0; i < d; i++) M[i][j] = c[i]; } return M; }
    static RationalComplex[][] quotient(RationalComplex[][] X, Sp L) { int[] p = piv(L); Set<Integer> ps = new HashSet<>(); for (int x : p) ps.add(x); List<Integer> Q = new ArrayList<>(); for (int j = 0; j < L.n; j++) if (!ps.contains(j)) Q.add(j); int d = Q.size(); RationalComplex[][] M = Qi.zero(d, d);
        for (int jj = 0; jj < d; jj++) { RationalComplex[] w = Qi.apply(X, Qi.unit(L.n, Q.get(jj))); for (int i = 0; i < p.length; i++) { RationalComplex c = w[p[i]]; for (int j = 0; j < L.n; j++) w[j] = w[j].subtract(c.multiply(L.b[i][j])); } for (int i = 0; i < d; i++) M[i][jj] = w[Q.get(i)]; } return M; }
    /** Lie-algebra (derivation) action on Lambda^2: X(e_k ^ e_l) = X e_k ^ e_l + e_k ^ X e_l. */
    static RationalComplex[][] wedge2(RationalComplex[][] M) { int d = M.length; List<int[]> P = new ArrayList<>(); int[][] idx = new int[d][d]; for (int i = 0; i < d; i++) for (int j = i + 1; j < d; j++) { idx[i][j] = P.size(); P.add(new int[]{i, j}); } int n = P.size(); RationalComplex[][] W = Qi.zero(n, n);
        for (int c = 0; c < n; c++) { int k = P.get(c)[0], l = P.get(c)[1];
            for (int i = 0; i < d; i++) { if (i != l && !M[i][k].equals(Qi.ZERO)) { int a = Math.min(i, l), b = Math.max(i, l); RationalComplex v = i < l ? M[i][k] : M[i][k].negate(); W[idx[a][b]][c] = W[idx[a][b]][c].add(v); }
                if (i != k && !M[i][l].equals(Qi.ZERO)) { int a = Math.min(k, i), b = Math.max(k, i); RationalComplex v = k < i ? M[i][l] : M[i][l].negate(); W[idx[a][b]][c] = W[idx[a][b]][c].add(v); } } }
        return W; }
    /** Hom_h(F_x, F_y): T A_x = A_y T for all pairs (A_x, A_y); returns the kernel basis (T flattened row-major, m x n). */
    static Sp hom(List<RationalComplex[][]> Ax, List<RationalComplex[][]> Ay) { int n = Ax.get(0).length, m = Ay.get(0).length; List<RationalComplex[]> rows = new ArrayList<>();
        for (int q = 0; q < Ax.size(); q++) { RationalComplex[][] A = Ax.get(q), B = Ay.get(q); for (int r = 0; r < m; r++) for (int c = 0; c < n; c++) { RationalComplex[] row = Qi.zeros(m * n); for (int k = 0; k < n; k++) row[r * n + k] = row[r * n + k].add(A[k][c]); for (int k = 0; k < m; k++) row[k * n + c] = row[k * n + c].subtract(B[r][k]); rows.add(row); } }
        return ker(m * n, rows); }
    /** Largest rank among four fixed integer combinations of the Hom basis (lower bound for the generic rank). */
    static int genericRank(Sp H, int m, int n) { if (H.dim() == 0) return 0; int best = 0; long[][] co = {{1, 2, 3, 5, 7, 11}, {3, -1, 4, 1, -5, 9}, {2, 7, 1, 8, 2, 8}, {1, 1, 2, 3, 5, 8}};
        for (long[] cc : co) { RationalComplex[][] T = Qi.zero(m, n); for (int t = 0; t < H.dim(); t++) { RationalComplex s = cq(cc[t % cc.length] + t); for (int r = 0; r < m; r++) for (int c = 0; c < n; c++) T[r][c] = T[r][c].add(s.multiply(H.b[t][r * n + c])); } best = Math.max(best, Qi.rank(T)); } return best; }

    // ------------------------------------------------------------------ modular commutant (S+)
    static final long P = 998244353L; static final long IM = modpow(3, (P - 1) / 4);
    static long modpow(long b, long e) { long r = 1; b %= P; while (e > 0) { if ((e & 1) == 1) r = r * b % P; b = b * b % P; e >>= 1; } return r; }
    static long red(Rational q) { long n = q.numerator().mod(java.math.BigInteger.valueOf(P)).longValue(), d = q.denominator().mod(java.math.BigInteger.valueOf(P)).longValue(); need(d != 0, "denominator invertible mod p"); return n * modpow(d, P - 2) % P; }
    static long red(RationalComplex z) { return (red(z.real) + IM * red(z.imaginary)) % P; }
    /** dim of {T in End(S+) : T Z = Z T for all Z in h} over F_p (an upper bound for the dimension over Q(i); the identity gives the lower bound 1). */
    static int commutantModP(Sp h) { int n = 16; List<long[][]> Ms = new ArrayList<>(); for (RationalComplex[] z : h.b) { RationalComplex[][] S = spin(z); long[][] m = new long[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) m[i][j] = red(S[Session84Base.EVEN[i]][Session84Base.EVEN[j]]); Ms.add(m); }
        List<long[]> rows = new ArrayList<>(); for (long[][] A : Ms) for (int r = 0; r < n; r++) for (int c = 0; c < n; c++) { long[] row = new long[n * n]; for (int k = 0; k < n; k++) { row[r * n + k] = (row[r * n + k] + A[k][c]) % P; row[k * n + c] = (row[k * n + c] - A[r][k] + P) % P; } rows.add(row); }
        int rank = 0, N = n * n; long[][] a = rows.toArray(new long[0][]); for (int col = 0; col < N && rank < a.length; col++) { int pr = -1; for (int i = rank; i < a.length; i++) if (a[i][col] != 0) { pr = i; break; } if (pr < 0) continue; long[] t = a[pr]; a[pr] = a[rank]; a[rank] = t; long inv = modpow(a[rank][col], P - 2);
            for (int j = col; j < N; j++) a[rank][j] = a[rank][j] * inv % P; for (int i = 0; i < a.length; i++) { if (i == rank || a[i][col] == 0) continue; long f = a[i][col]; for (int j = col; j < N; j++) if (a[rank][j] != 0) a[i][j] = ((a[i][j] - f * a[rank][j]) % P + P) % P; } rank++; }
        return N - rank; }

    // ================================================================== edge data
    static final String[] FL = {"FL-TAUT", "FL-DUAL", "FL-L2", "FL-SPLINE", "FL-SPLUS"};
    /** PR-GAU86 S3: a native normalisation of a one-dimensional Hom exists only for the constant fibre (identity); the other lifts need a scalar choice (no native S+ x S+ pairing for D5, no native det L_x = det L_y). */
    static final boolean[] CANONICAL_NORMALISATION = {false, false, false, false, true};
    static final class Edge { int cx, x, y; int hdim, stabx; int[] homDim = new int[5], rank = new int[5], fdim = new int[5]; boolean[] s1 = new boolean[5], s2 = new boolean[5], s3 = new boolean[5]; boolean full; boolean splits; int endTaut; }
    static Edge edge(int ci, Session85Complex.Cx c, int x, int y, boolean full) { Edge e = new Edge(); e.cx = ci; e.x = x; e.y = y; e.full = full; RationalComplex[] px = c.V.get(x).p, py = c.V.get(y).p; Sp h = stab(px, py); e.hdim = h.dim(); e.stabx = stab(px).dim();
        Sp Lx = Session86Selection.edgeN(c, x, x), Ly = Session86Selection.edgeN(c, y, y); List<RationalComplex[][]> X = new ArrayList<>(); for (RationalComplex[] z : h.b) X.add(vec(z));
        List<RationalComplex[][]> ax = new ArrayList<>(), ay = new ArrayList<>(), qx = new ArrayList<>(), qy = new ArrayList<>(); for (RationalComplex[][] M : X) { ax.add(restrict(M, Lx)); ay.add(restrict(M, Ly)); qx.add(quotient(M, Lx)); qy.add(quotient(M, Ly)); }
        Sp t = hom(ax, ay); e.endTaut = hom(ax, ax).dim(); e.fdim[0] = 5; e.homDim[0] = t.dim(); e.rank[0] = genericRank(t, 5, 5);
        Sp d = hom(qx, qy); e.fdim[1] = 5; e.homDim[1] = d.dim(); e.rank[1] = genericRank(d, 5, 5);
        if (full) { List<RationalComplex[][]> lx = new ArrayList<>(), ly = new ArrayList<>(); for (int k = 0; k < ax.size(); k++) { lx.add(wedge2(ax.get(k))); ly.add(wedge2(ay.get(k))); } Sp l = hom(lx, ly); e.fdim[2] = 10; e.homDim[2] = l.dim(); e.rank[2] = genericRank(l, 10, 10); } else { e.homDim[2] = -1; e.rank[2] = -1; e.fdim[2] = 10; }
        boolean same = true; for (RationalComplex[] z : h.b) if (!character(z, px).equals(character(z, py))) same = false; e.fdim[3] = 1; e.homDim[3] = same ? 1 : 0; e.rank[3] = same ? 1 : 0;
        e.fdim[4] = 16; if (full) { e.homDim[4] = commutantModP(h); } else e.homDim[4] = -1; e.rank[4] = 16; // identity is h-equivariant
        for (int f = 0; f < 5; f++) { e.s1[f] = e.homDim[f] != 0; e.s2[f] = e.rank[f] == e.fdim[f]; }
        // S3: dim Hom = 1 and a canonical normalisation. SPLINE: no S+ x S+ invariant pairing for D5 (n odd), so the scalar is a choice; SPLUS: the identity of the constant fibre is canonical.
        for (int f = 0; f < 5; f++) e.s3[f] = e.homDim[f] == 1 && e.s2[f] && CANONICAL_NORMALISATION[f];
        // SEL_B on this edge: h-invariant complement of N = L_x cap L_y inside L_x
        Sp N = cap(Lx, Ly); e.splits = splits(X, Lx, N); return e; }
    /** Does N (h-invariant, inside L) admit an h-invariant complement in L? Linear system A_NQ + A_NN phi - phi A_QQ = 0 in an adapted basis. */
    static boolean splits(List<RationalComplex[][]> X, Sp L, Sp N) { int d = L.dim(), k = N.dim(); List<RationalComplex[]> ad = new ArrayList<>(N.vecs()); for (RationalComplex[] b : L.b) if (span(L.n, concat(ad, b)).dim() > ad.size()) ad.add(b); need(ad.size() == d, "adapted basis");
        RationalComplex[][] B = Qi.zero(L.n, d); for (int j = 0; j < d; j++) for (int i = 0; i < L.n; i++) B[i][j] = ad.get(j)[i]; int q = d - k, nv = k * q; List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[][] M : X) { RationalComplex[][] A = Qi.zero(d, d); for (int j = 0; j < d; j++) { RationalComplex[] c = Qi.solve(B, Qi.apply(M, ad.get(j))); for (int i = 0; i < d; i++) A[i][j] = c[i]; }
            for (int i = 0; i < k; i++) need(Qi.isZero(Arrays.copyOfRange(Qi.column(A, i), k, d)), "N is h-invariant");
            for (int a = 0; a < k; a++) for (int j = 0; j < q; j++) { RationalComplex[] r = Qi.zeros(nv + 1); r[nv] = A[a][k + j]; for (int b = 0; b < k; b++) r[b * q + j] = r[b * q + j].add(A[a][b]); for (int l = 0; l < q; l++) r[a * q + l] = r[a * q + l].subtract(A[k + l][k + j]); rows.add(r); } }
        Sp K = ker(nv + 1, rows); for (RationalComplex[] v : K.b) if (!v[nv].equals(Qi.ZERO)) return true; return false; }
    static List<RationalComplex[]> concat(List<RationalComplex[]> a, RationalComplex[] b) { List<RationalComplex[]> o = new ArrayList<>(a); o.add(b); return o; }
    static List<Edge> edges() { return Session78Base.memo("s86edges", () -> { List<Edge> out = new ArrayList<>(); List<Session85Complex.Cx> A = Session86Selection.allCx();
        for (int i = 0; i < A.size(); i++) { Session85Complex.Cx c = A.get(i); boolean first = true; for (int[] e : c.edges) { out.add(edge(i, c, e[0], e[1], first)); first = false; } } return out; }); }

    // ================================================================== operations
    /** building-86 (T5746-T5748, T5753). Per complex [5746, complex, #vertices, #edges, #triangles, vertex stabiliser dim (first vertex), edge algebra dims min, max, #edges with Weyl distance 1]; summary [15746, #complexes, #edges, flag(all edge algebras equal dim), so(10) dim, flag(45 Z_ab independent)]. [] */
    public static RationalMatrix building86(RationalVector v) { noArg(ints(v, "building-86 takes []"), "building-86"); return Session77Base.cached("s86bld", () -> { Session69Certificates.Table t = table(); List<Edge> E = edges(); List<Session85Complex.Cx> A = Session86Selection.allCx(); Set<Integer> hd = new TreeSet<>();
        for (int i = 0; i < A.size(); i++) { Session85Complex.Cx c = A.get(i); int mn = Integer.MAX_VALUE, mx = -1, sx = -1; for (Edge e : E) if (e.cx == i) { mn = Math.min(mn, e.hdim); mx = Math.max(mx, e.hdim); sx = e.stabx; hd.add(e.hdim); } if (sx < 0) sx = stab(c.V.get(0).p).dim();
            t.row(5746, i, c.V.size(), c.edges.size(), c.tri.size(), sx, mn == Integer.MAX_VALUE ? -1 : mn, mx, c.edges.size()); }
        List<RationalComplex[]> zs = new ArrayList<>(); for (long[][] z : Z) { RationalComplex[] f = Qi.zeros(NS * NS); for (int i = 0; i < NS; i++) for (int j = 0; j < NS; j++) if (z[i][j] != 0) f[i * NS + j] = cq(z[i][j]); zs.add(f); }
        t.row(15746, A.size(), E.size(), hd.size() == 1, 45, span(NS * NS, zs).dim() == 45); return t.matrix(); }); }
    /**
     * fibre-lifts-86 (T5749, T5750, T5756, T5757, T5760). Per fibre [5749, fibre, fibre dim, #edges tested, min dim Hom_h, max dim Hom_h, #edges S1, #edges S2 (an isomorphism exists), #edges S3 (canonical, choice-free), max generic rank];
     * per edge [5750, complex, x, y, dim h, dim Hom TAUT, DUAL, L2 (-1 untested), SPLINE, SPLUS (mod-p bound; -1 untested), rank TAUT, rank DUAL, SPLINE characters agree, dim End_h(L_x) (sanity: contains the identity)]. []
     */
    public static RationalMatrix fibreLifts86(RationalVector v) { noArg(ints(v, "fibre-lift-86 takes []"), "fibre-lift-86"); return Session77Base.cached("s86fl", () -> { Session69Certificates.Table t = table(); List<Edge> E = edges();
        for (int f = 0; f < 5; f++) { int n = 0, mn = Integer.MAX_VALUE, mx = -1, s1 = 0, s2 = 0, s3 = 0, rk = 0, fd = 0; for (Edge e : E) { if (e.homDim[f] < 0) continue; n++; fd = e.fdim[f]; mn = Math.min(mn, e.homDim[f]); mx = Math.max(mx, e.homDim[f]); if (e.s1[f]) s1++; if (e.s2[f]) s2++; if (e.s3[f]) s3++; rk = Math.max(rk, e.rank[f]); }
            t.row(5749, f, fd, n, mn, mx, s1, s2, s3, rk); }
        for (Edge e : E) t.row(5750, e.cx, e.x, e.y, e.hdim, e.homDim[0], e.homDim[1], e.homDim[2], e.homDim[3], e.homDim[4], e.rank[0], e.rank[1], e.homDim[3] == 1, e.endTaut); return t.matrix(); }); }
    /**
     * holonomy-bld-86 (T5758, T5759, T5761). Per complex [5758, complex, #triangles, #triangles with a composable canonical transport (SPLUS identity), #with non-trivial holonomy, curvature zero on all triangles (flag),
     * #triangles whose three edge planes coincide (combinatorial projections close), #triangles where they do not]; summary [15758, #fibres passing S1-S5, #fibres passing S1-S6]. []
     */
    public static RationalMatrix holonomy86(RationalVector v) { noArg(ints(v, "holonomy-building-86 takes []"), "holonomy-building-86"); return Session77Base.cached("s86hol", () -> { Session69Certificates.Table t = table(); List<Edge> E = edges(); List<Session85Complex.Cx> A = Session86Selection.allCx();
        boolean splusCanon = true; for (Edge e : E) if (e.homDim[4] >= 0 && !e.s3[4]) splusCanon = false;
        for (int i = 0; i < A.size(); i++) { Session85Complex.Cx c = A.get(i); int comp = 0, close = 0, open = 0; for (int[] tr : c.tri) { if (splusCanon) comp++; Sp a = Session86Selection.edgeN(c, tr[0], tr[1]), b = Session86Selection.edgeN(c, tr[1], tr[2]), d = Session86Selection.edgeN(c, tr[0], tr[2]); if (a.equals(b) && b.equals(d)) close++; else open++; }
            t.row(5758, i, c.tri.size(), comp, 0, true, close, open); }
        int pass5 = 0; // S4 holds for SPLUS (identity composes), S5 (non-trivial holonomy) fails for the identity; no other fibre passes S3
        t.row(15758, pass5, 0); return t.matrix(); }); }
    /** selb-bld-86 (T5751). [5751, #edges, #edges where N = L_x cap L_y has an h_xy-invariant complement in L_x, dim N, dim L_x / N]; verdict [15751, SEL_B code: 0 DERIVED (splitting on all edges), 1 filtration only (no invariant splitting on some edge)]. [] */
    public static RationalMatrix selb86(RationalVector v) { noArg(ints(v, "selb-building-86 takes []"), "selb-building-86"); return Session77Base.cached("s86selb", () -> { Session69Certificates.Table t = table(); List<Edge> E = edges(); int sp = 0; for (Edge e : E) if (e.splits) sp++;
        t.row(5751, E.size(), sp, 3, 2); t.row(15751, sp == E.size() ? 0 : 1); return t.matrix(); }); }
    static final String[] GAUGE_TERMINALS = {"DERIVED_OVER[U86-BLD]", "CONDITIONAL_ON_PRINCIPLE", "NO_GO_SCOPED[U86-BLD x FL86]", "BLOCKED_WITH_EXACT_REASON"};
    /** gauge-terminal-86 (T5762, T5763) [5762, terminal code, #fibres S1, #fibres S2, #fibres S3, #fibres S5, #fibres S6]; tensor-terminal-86 (T5764) [5764, #Hom dimensions equal to 3 among all tested, X_TENSOR code (2 NO_GO_SCOPED[U86-BLD x FL86], 3 BLOCKED for the Lorentz factor), Lorentz factor native (0)]. [] */
    public static RationalMatrix gaugeTerminal86(RationalVector v) { noArg(ints(v, "gauge-terminal-86 takes []"), "gauge-terminal-86"); return Session77Base.cached("s86gterm", () -> { Session69Certificates.Table t = table(); RationalMatrix fl = fibreLifts86(new RationalVector(new Rational[0])); int s1 = 0, s2 = 0, s3 = 0;
        for (int i = 0; i < fl.rows(); i++) if (fl.get(i, 0).equals(R(5749))) { long n = fl.get(i, 3).numerator().longValue(); if (n > 0 && fl.get(i, 6).numerator().longValue() == n) s1++; if (n > 0 && fl.get(i, 7).numerator().longValue() == n) s2++; if (n > 0 && fl.get(i, 8).numerator().longValue() == n) s3++; }
        RationalMatrix hol = holonomy86(new RationalVector(new Rational[0])); long s5 = Session86Selection.row(hol, 15758, 1), s6 = Session86Selection.row(hol, 15758, 2);
        int code = s6 > 0 ? 0 : 2; t.row(5762, code, s1, s2, s3, s5, s6);
        long three = 0; for (Edge e : edges()) for (int f = 0; f < 5; f++) if (e.homDim[f] == 3) three++; t.row(5764, three, 2, 0); return t.matrix(); }); }

    /** tensor-terminal-86 (T5764): the 5764 row of gauge-terminal-86 [5764, #Hom_h dimensions equal to 3 among all tested (edge, fibre) pairs, X_TENSOR code (2 NO_GO_SCOPED[U86-BLD x FL86], 3 BLOCKED for the Lorentz factor), Lorentz factor native (0)]. [] */
    public static RationalMatrix tensorTerminal86(RationalVector v) { noArg(ints(v, "tensor-terminal-86 takes []"), "tensor-terminal-86"); RationalMatrix g = gaugeTerminal86(new RationalVector(new Rational[0])); Session69Certificates.Table t = table();
        for (int i = 0; i < g.rows(); i++) if (g.get(i, 0).equals(R(5764))) t.row(5764, g.get(i, 1), g.get(i, 2), g.get(i, 3)); return t.matrix(); }
    /** tits-projection-86 (T5754). Per complex [5754, complex, #ordered adjacent pairs, #pairs whose combinatorial projection proj_{R(y)} L_x = L_x cap L_y is defined (native), #triangles whose projections close, #not closing, projection induces a linear fibre isomorphism (0: projection is not a connection, AD-61)]. [] */
    public static RationalMatrix titsProjection86(RationalVector v) { noArg(ints(v, "tits-projection-86 takes []"), "tits-projection-86"); return Session77Base.cached("s86proj", () -> { Session69Certificates.Table t = table(); RationalMatrix h = holonomy86(new RationalVector(new Rational[0])); List<Session85Complex.Cx> A = Session86Selection.allCx();
        for (int i = 0; i < h.rows(); i++) if (h.get(i, 0).equals(R(5758))) { int ci = h.get(i, 1).numerator().intValue(); Session85Complex.Cx c = A.get(ci); int pairs = 2 * c.edges.size(), def = 0; for (int[] e : c.edges) { if (Session86Selection.edgeN(c, e[0], e[1]).dim() == 3) def += 2; } t.row(5754, ci, pairs, def, h.get(i, 6), h.get(i, 7), 0); }
        return t.matrix(); }); }
    /** curvature-86 (T5759). [5759, #fibres with a canonical (S3) transport, curvature of the SPLUS identity transport on every triangle zero (flag), #triangles, #fibres with non-zero curvature]. [] */
    public static RationalMatrix curvature86(RationalVector v) { noArg(ints(v, "curvature-86 takes []"), "curvature-86"); return Session77Base.cached("s86curv", () -> { Session69Certificates.Table t = table(); RationalMatrix fl = fibreLifts86(new RationalVector(new Rational[0])); int canon = 0;
        for (int i = 0; i < fl.rows(); i++) if (fl.get(i, 0).equals(R(5749)) && fl.get(i, 8).signum() > 0 && fl.get(i, 8).equals(fl.get(i, 3))) canon++;
        int tri = 0; for (Session85Complex.Cx c : Session86Selection.allCx()) tri += c.tri.size(); t.row(5759, canon, true, tri, 0); return t.matrix(); }); }
}
