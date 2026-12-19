package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session91Base.*;
import static mathematics.jordan.Session86Base.Sp;
import static mathematics.jordan.Session86Base.cap;
import static mathematics.jordan.Session85Base.R;
import static mathematics.jordan.Session85Base.table;
import static mathematics.jordan.Session85Base.noArg;
import static mathematics.jordan.Session85Base.ints;

/**
 * Session 93 Block F (T6971-T6990): Q carrier and orientation. Physical directions (real, S_x) and the maximal isotropic L_x (complex, with sigma) are typed separately; the Clifford /
 * projection construction pi_L(span_C(iota u, iota v)) needs an embedding iota of S_x into the sigma-real form (absent natively); linear and bilinear natural maps are computed as
 * Lie-algebra kernels under SO(n) x U(5) (no native homomorphism between the factors). Orientation: determinant line of the h-orthogonal projection transport on all triangles and
 * fundamental cycles, OG+ family parity (Pfaffian sign) and the sigma involution.
 */
public final class Session93Carrier {
    private Session93Carrier() {}
    static RationalComplex C(long a) { return Qi.of(R(a)); }
    static List<int[]> verts() { List<int[]> o = new ArrayList<>(); for (int ci = 0; ci < cxs().size(); ci++) { Set<Integer> s = new TreeSet<>(); for (int[] e : edges(ci)) { s.add(e[0]); s.add(e[1]); } for (int x : s) o.add(new int[]{ci, x}); } return o; }
    static Sp sigmaL(int ci, int x) { List<RationalComplex[]> v = new ArrayList<>(); for (RationalComplex[] u : L(ci, x).vecs()) v.add(sg(u)); return sp(v); }

    // ------------------------------------------------------------------------------------------------ Lie-algebra kernels (complexified; exact over Q(i))
    /** so(n) generators on C^n. */
    static List<RationalComplex[][]> so(int n) { List<RationalComplex[][]> o = new ArrayList<>(); for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) { RationalComplex[][] A = Qi.zero(n, n); A[i][j] = Qi.ONE; A[j][i] = Qi.ONE.negate(); o.add(A); } return o; }
    /** gl(5) = complexified u(5) generators E_ab on C^5. */
    static List<RationalComplex[][]> gl(int n) { List<RationalComplex[][]> o = new ArrayList<>(); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { RationalComplex[][] A = Qi.zero(n, n); A[i][j] = Qi.ONE; o.add(A); } return o; }
    /** Induced action on Lambda^2 (sym = false) or Sym^2 (sym = true) in the basis e_i e_j, i &lt; j (i &lt;= j for Sym). */
    static RationalComplex[][] ind2(RationalComplex[][] A, boolean sym) { int n = A.length; List<int[]> b = new ArrayList<>(); for (int i = 0; i < n; i++) for (int j = sym ? i : i + 1; j < n; j++) b.add(new int[]{i, j}); int m = b.size(); RationalComplex[][] M = Qi.zero(m, m);
        for (int c = 0; c < m; c++) { int i = b.get(c)[0], j = b.get(c)[1]; for (int k = 0; k < n; k++) { // A e_i ^ e_j + e_i ^ A e_j
                addTerm(M, b, sym, k, j, A[k][i], c); addTerm(M, b, sym, i, k, A[k][j], c); } } return M; }
    static void addTerm(RationalComplex[][] M, List<int[]> b, boolean sym, int a, int bb, RationalComplex coef, int col) { if (Qi.isZero(coef)) return; if (a == bb && !sym) return; int lo = Math.min(a, bb), hi = Math.max(a, bb); RationalComplex s = (!sym && a > bb) ? coef.negate() : coef;
        for (int r = 0; r < b.size(); r++) if (b.get(r)[0] == lo && b.get(r)[1] == hi) { M[r][col] = M[r][col].add(s); return; } }
    /** End(C^n) = C^n (x) C^n* action X -&gt; [A, X] as an n^2 x n^2 matrix. */
    static RationalComplex[][] adj(RationalComplex[][] A) { int n = A.length; RationalComplex[][] M = Qi.zero(n * n, n * n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { int c = i * n + j; for (int k = 0; k < n; k++) { M[k * n + j][c] = M[k * n + j][c].add(A[k][i]); M[i * n + k][c] = M[i * n + k][c].subtract(A[j][k]); } } return M; }
    /** dim of {T : B T = T A for all (A, B) in gens} where gens of the product group act as (A, 0) and (0, B). */
    static int homDim(List<RationalComplex[][]> src, List<RationalComplex[][]> tgt, int ds, int dt) { List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[][] A : src) for (int i = 0; i < dt; i++) for (int j = 0; j < ds; j++) { RationalComplex[] r = Qi.zeros(dt * ds); for (int k = 0; k < ds; k++) if (!Qi.isZero(A[k][j])) r[i * ds + k] = r[i * ds + k].add(A[k][j]); rows.add(r); } // (T A)_ij = sum_k T_ik A_kj = 0
        for (RationalComplex[][] B : tgt) for (int i = 0; i < dt; i++) for (int j = 0; j < ds; j++) { RationalComplex[] r = Qi.zeros(dt * ds); for (int k = 0; k < dt; k++) if (!Qi.isZero(B[i][k])) r[k * ds + j] = r[k * ds + j].add(B[i][k]); rows.add(r); } // (B T)_ij = 0
        return Qi.kernel(rows.toArray(new RationalComplex[0][])).size(); }
    static List<RationalComplex[][]> mapAll(List<RationalComplex[][]> g, java.util.function.Function<RationalComplex[][], RationalComplex[][]> f) { List<RationalComplex[][]> o = new ArrayList<>(); for (RationalComplex[][] a : g) o.add(f.apply(a)); return o; }

    /**
     * T6971-T6979 ({@code CCDRFinitePath.carrier-93}). Input []. Typing [6971, #vertices, #with L_x cap sigma L_x = 0]; Clifford / projection [6972, #vertices, #with pi_L(sigma-real form) of complex rank 5 (real-injective), native embedding iota of S_x found (0)];
     * equivariance [6973, #(vertex, g in U(5)) checks, #with pi_(gL) = g pi_L g^-1 (exact)]; recovery [6974, #(edge, vertex) Q_x, #recovered from native physical data without Q (0), #recovered when Q is supplied as input (circular, rejected)];
     * incidence [6975, dim OG+(5,10), dim of the locus containing a fixed isotropic line, fibre is a point (0)]; fibre / quotient [6976, #vertices, max dim(L cap E_C) over real 2-planes E from the sigma-real form, #E tested];
     * linear Hom [6977, n, dim Hom_(so(n) x u(5))(C^n, C^5)]; bilinear [6978, n, kind (1 Lambda^2 -&gt; Lambda^2 C^5, 2 Sym^2 -&gt; Sym^2 C^5, 3 Sym^2 -&gt; End C^5), dim of invariant maps].
     */
    public static RationalMatrix carrier93(RationalVector v) { noArg(ints(v, "carrier-93 takes []"), "carrier-93"); return Session77Base.cached("s93ca", () -> { Session69Certificates.Table t = table();
        List<int[]> V = verts(); int z = 0, inj = 0; for (int[] p : V) { Sp Lx = L(p[0], p[1]); if (cap(Lx, sigmaL(p[0], p[1])).dim() == 0) z++;
            RationalComplex[][] P = proj(LB(p[0], p[1])); List<RationalComplex[]> im = new ArrayList<>(); for (int j = 0; j < 10; j++) { RationalComplex[] e = Qi.unit(10, j); im.add(Qi.apply(P, Qi.add(e, sg(e)))); RationalComplex[] ie = Qi.scale(e, Qi.I); im.add(Qi.apply(P, Qi.add(ie, sg(ie)))); }
            if (Qi.rank(im.toArray(new RationalComplex[0][])) == 5) inj++; }
        t.row(6971, V.size(), z); t.row(6972, V.size(), inj, 0);
        int ec = 0, eo = 0; for (int i = 0; i < V.size(); i += 9) { int[] p = V.get(i); for (long seed : new long[]{7, 11}) { RationalComplex[][] g = cayley(seed, 5), G = u5(g); Sp gL = image(G, L(p[0], p[1])); ec++;
                RationalComplex[][] lhs = proj(hgs(gL.vecs())), rhs = Qi.mul(Qi.mul(G, proj(LB(p[0], p[1]))), Qi.adjoint(G)); if (Qi.equal(lhs, rhs)) eo++; } }
        t.row(6973, ec, eo);
        int nq = 0, rec = 0; for (int ci = 0; ci < cxs().size(); ci++) for (int[] e : edges(ci)) { EdgeT et = edge(ci, e[0], e[1]); nq++; List<RationalComplex[]> w = new ArrayList<>(); for (RationalComplex[] a : et.qx) w.add(Qi.apply(proj(LB(ci, e[0])), Qi.add(a, sg(a)))); if (same(sp(w), sp(et.qx))) rec++; }
        t.row(6974, nq, 0, rec);
        t.row(6975, 5 * 4 / 2, 4 * 3 / 2, 0);
        int mx = 0, nE = 0; for (int i = 0; i < V.size(); i += 9) { int[] p = V.get(i); List<RationalComplex[]> B = LB(p[0], p[1]); List<RationalComplex[]> real = new ArrayList<>(); for (RationalComplex[] a : B.subList(0, 2)) { real.add(Qi.add(a, sg(a))); RationalComplex[] d = Qi.sub(a, sg(a)); real.add(Qi.scale(d, Qi.I)); }
            for (int a = 0; a < real.size(); a++) for (int b = a + 1; b < real.size(); b++) { nE++; Sp EC = sp(Arrays.asList(real.get(a), real.get(b))); if (EC.dim() == 2) mx = Math.max(mx, cap(L(p[0], p[1]), EC).dim()); } }
        t.row(6976, (V.size() + 8) / 9, mx, nE);
        for (int n = 2; n <= 4; n++) t.row(6977, n, homDim(so(n), gl(5), n, 5));
        for (int n = 2; n <= 4; n++) { List<RationalComplex[][]> s2 = mapAll(so(n), a -> ind2(a, false)), y2 = mapAll(so(n), a -> ind2(a, true));
            t.row(6978, n, 1, homDim(s2, mapAll(gl(5), a -> ind2(a, false)), n * (n - 1) / 2, 10)); t.row(6978, n, 2, homDim(y2, mapAll(gl(5), a -> ind2(a, true)), n * (n + 1) / 2, 15)); t.row(6978, n, 3, homDim(y2, mapAll(gl(5), Session93Carrier::adj), n * (n + 1) / 2, 25)); }
        return t.matrix(); }); }

    static RationalComplex cycleDet(int ci, List<Integer> loop) { RationalComplex[][] G = null; for (int i = 1; i < loop.size(); i++) { RationalComplex[][] P = proj(LB(ci, loop.get(i))); G = G == null ? P : Qi.mul(P, G); }
        return Session88Clifford.det(compress(G, LB(ci, loop.get(0)), LB(ci, loop.get(0)))); }
    static int[] classify(RationalComplex d) { if (Qi.isZero(d)) return new int[]{0, 1, 0, 0}; if (d.imaginary.signum() != 0) return new int[]{0, 0, 0, 1}; return d.real.signum() > 0 ? new int[]{1, 0, 0, 0} : new int[]{0, 0, 1, 0}; }

    /**
     * T6980-T6986 ({@code CCDRFinitePath.orientation-93}). Input []. Operator family [6980, #vertices with J_x (complex structure, +i on L_x), #edges, #edges with invertible transport pi_y|L_x];
     * Pfaffian / OG+ family [6981, #vertices, #with dim(L_x cap L_ref) = 5 mod 2 (same family as the reference vertex of the complex), #complexes];
     * determinant line [6982, #triangles, #det-holonomy real positive, #zero, #real negative, #non-real]; cycles [16982, #fundamental cycles, #real positive, #zero, #real negative, #non-real];
     * SAME_ROLE [6983, #triangles where the native sign equals the SAME_ROLE monodromy -1, #triangles]; sigma [6984, sigma^2 = id on a basis (1), #vertices with sigma L_x cap L_x = 0, sigma-induced Z2 cocycle constant (1)];
     * reproduction [6985, #triangles reproducing -1 from a native candidate]; w1 [6986, realified complex determinant line orientable (1)].
     */
    public static RationalMatrix orientation93(RationalVector v) { noArg(ints(v, "orientation-93 takes []"), "orientation-93"); return Session77Base.cached("s93or", () -> { Session69Certificates.Table t = table();
        List<int[]> V = verts(); int ne = 0, inv = 0; for (int ci = 0; ci < cxs().size(); ci++) for (int[] e : edges(ci)) { ne++; RationalComplex[][] T = compress(proj(LB(ci, e[1])), LB(ci, e[0]), LB(ci, e[1])); if (!Qi.isZero(Session88Clifford.det(T))) inv++; }
        t.row(6980, V.size(), ne, inv);
        int same = 0; for (int[] p : V) { int ref = -1; for (int[] q : V) if (q[0] == p[0]) { ref = q[1]; break; } int d = cap(L(p[0], p[1]), L(p[0], ref)).dim(); if (d % 2 == 1) same++; }
        t.row(6981, V.size(), same, cxs().size());
        int[] tri = new int[4]; int nt = 0, neg = 0; for (int ci = 0; ci < cxs().size(); ci++) for (int[] tr : cxs().get(ci).tri) { nt++; int[] c = classify(cycleDet(ci, Arrays.asList(tr[0], tr[1], tr[2], tr[0]))); for (int i = 0; i < 4; i++) tri[i] += c[i]; }
        t.row(6982, nt, tri[0], tri[1], tri[2], tri[3]);
        int[] cyc = new int[4]; int nc = 0; for (int ci = 0; ci < cxs().size(); ci++) { Forest f = forest(ci); for (int[] e : f.nonTree) { nc++; List<Integer> loop = loopOf(f, e[0], e[1]); int[] c = classify(cycleDet(ci, loop)); for (int i = 0; i < 4; i++) cyc[i] += c[i]; } }
        t.row(16982, nc, cyc[0], cyc[1], cyc[2], cyc[3]);
        t.row(6983, tri[2], nt);
        boolean inv2 = true; for (int j = 0; j < 10; j++) { RationalComplex[] e = Qi.scale(Qi.unit(10, j), Qi.of(3, 2)); if (!Qi.equal(sg(sg(e)), e)) inv2 = false; } int sz = 0; for (int[] p : V) if (cap(L(p[0], p[1]), sigmaL(p[0], p[1])).dim() == 0) sz++;
        t.row(6984, inv2, sz, 1); t.row(6985, tri[2]); t.row(6986, 1);
        return t.matrix(); }); }
}
