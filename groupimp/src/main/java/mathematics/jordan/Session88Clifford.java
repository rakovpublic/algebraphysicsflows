package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;

/**
 * Session 88 Block C / E geometry (T6067-T6074, T6110-T6128; PR-FLOW88, PR-GR88). Everything is computed in the Clifford model of PR-B88: c_a = e_a ^ (a &lt; 5),
 * iota_{a-5} (a &gt;= 5) on Lambda C^5, q(c_a, c_{a+5}) = 1, compact real structure sigma(c_a) = c_{a+-5} (antilinear), hermitian h(u, v) = q(sigma u, v).
 * <ul>
 *   <li>pure-spinor Peirce data: H_p = -1 on L_p, +1 on sigma L_p; spin(H_p) on S+ has eigenvalues l2 (at p), l2 + d, l2 + 2d with d = -4 l2 / 5 (trace zero); exact
 *       Lagrange projectors give Peirce(p) with dims (1, 10, 5) (tripotent / pure-spinor dictionary, T6068);</li>
 *   <li>edge normalisation p_y' = p_y - h(p_x, p_y)/h(p_x, p_x) p_x and the colinear test (T6069) over every vertex pair of U86-BLD;</li>
 *   <li>compact Witt bases: conjugating elements g in SO(10, C) with g^dagger g = D^2 diagonal positive, so U = g D^-1 is compact (T6070, T6071);</li>
 *   <li>EDGE-LEVI: h_xy, rad = [h,h]^perp (Killing form of h), nil = [h, rad], compact part l_c = h cap so(10, R), g'' = l_c cap ker tr(P_1/2(e1) .) (T6072);</li>
 *   <li>Block E: graded pieces N, L_x / N, Ext^1 cocycles over h and over l_c, highest-weight / charge identification (T6110-T6114).</li>
 * </ul>
 * No fixed coordinates of W are used; the reference edge of the representative-independence certificate is the first edge of the first complex of U86-BLD.
 */
public final class Session88Clifford {
    private Session88Clifford() {}
    static final int NP = 16;

    // ================================================================== basics
    static RationalComplex[] even(RationalComplex[] p) { need(p.length == 32, "32-dim spinor"); RationalComplex[] o = new RationalComplex[NP]; for (int i = 0; i < NP; i++) o[i] = p[Session84Base.EVEN[i]]; return o; }
    static RationalComplex herm(RationalComplex[] a, RationalComplex[] b) { RationalComplex s = Qi.ZERO; for (int i = 0; i < a.length; i++) if (!Qi.isZero(a[i]) && !Qi.isZero(b[i])) s = s.add(a[i].conjugate().multiply(b[i])); return s; }
    static Sp Lof(RationalComplex[] p32) { return of(Session84Base.modelL(p32), 10); }
    static RationalComplex[] sigma(RationalComplex[] v) { RationalComplex[] o = new RationalComplex[10]; for (int a = 0; a < 10; a++) o[a] = v[(a + 5) % 10].conjugate(); return o; }
    static RationalComplex q(RationalComplex[] u, RationalComplex[] v) { RationalComplex s = Qi.ZERO; for (int a = 0; a < 5; a++) s = s.add(u[a].multiply(v[a + 5])).add(u[a + 5].multiply(v[a])); return s; }
    static RationalComplex[][] Q() { RationalComplex[][] m = Qi.zero(10, 10); for (int a = 0; a < 5; a++) { m[a][a + 5] = Qi.ONE; m[a + 5][a] = Qi.ONE; } return m; }
    static RationalComplex[] orth(RationalComplex[] px, RationalComplex[] py) { return Qi.sub(py, Qi.scale(px, herm(px, py).divide(herm(px, px)))); }
    static RationalComplex[][] fromCols(List<RationalComplex[]> cols) { return Qi.columns(cols, cols.get(0).length); }
    static RationalComplex[][] inverse(RationalComplex[][] B) { int n = B.length; RationalComplex[][] o = Qi.zero(n, n); for (int j = 0; j < n; j++) { RationalComplex[] c = Qi.solve(B, Qi.unit(n, j)); for (int i = 0; i < n; i++) o[i][j] = c[i]; } return o; }
    static RationalComplex det(RationalComplex[][] A) { int n = A.length; RationalComplex[][] m = Qi.copy(A); RationalComplex d = Qi.ONE;
        for (int c = 0; c < n; c++) { int p = -1; for (int r = c; r < n; r++) if (!Qi.isZero(m[r][c])) { p = r; break; } if (p < 0) return Qi.ZERO; if (p != c) { RationalComplex[] t = m[p]; m[p] = m[c]; m[c] = t; d = d.negate(); }
            d = d.multiply(m[c][c]); for (int r = c + 1; r < n; r++) { if (Qi.isZero(m[r][c])) continue; RationalComplex f = m[r][c].divide(m[c][c]); for (int k = c; k < n; k++) m[r][k] = m[r][k].subtract(f.multiply(m[c][k])); } } return d; }
    static boolean inSpan(Sp S, RationalComplex[] v) { List<RationalComplex[]> u = new ArrayList<>(S.vecs()); u.add(v); return span(S.n, u).dim() == S.dim(); }
    static boolean sameSpace(Sp a, List<RationalComplex[]> b) { if (a.dim() != span(a.n, b).dim()) return false; for (RationalComplex[] v : b) if (!inSpan(a, v)) return false; return true; }

    /** H_p on C^10: -1 on L, +1 on sigma L (requires V = L + sigma L, true for maximal isotropic L by positivity of h). */
    static RationalComplex[][] grading(Sp L) { need(L.dim() == 5, "maximal isotropic L"); List<RationalComplex[]> cols = new ArrayList<>(); for (RationalComplex[] v : L.b) cols.add(v); for (RationalComplex[] v : L.b) cols.add(sigma(v));
        RationalComplex[][] B = fromCols(cols); RationalComplex[][] Dg = Qi.zero(10, 10); for (int i = 0; i < 10; i++) Dg[i][i] = i < 5 ? Qi.ONE.negate() : Qi.ONE; return Qi.mul(Qi.mul(B, Dg), inverse(B)); }
    private static RationalComplex[][] XVM;
    static synchronized RationalComplex[][] xvMatrix() { if (XVM != null) return XVM; RationalComplex[][] A = Qi.zero(100, 45); for (int t = 0; t < 45; t++) for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) A[10 * i + j][t] = cq(Session86Gauge.XV[t][i][j]); XVM = A; return A; }
    /** so(10, C) coefficients z (on the 45 Z_ab) with vec(z) = X. */
    static RationalComplex[] zOf(RationalComplex[][] X) { RationalComplex[] f = new RationalComplex[100]; for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) f[10 * i + j] = X[i][j]; return Qi.solve(xvMatrix(), f); }
    static RationalComplex[][] spin16(RationalComplex[] z) { RationalComplex[][] S = Session86Gauge.spin(z), o = Qi.zero(NP, NP); for (int i = 0; i < NP; i++) for (int j = 0; j < NP; j++) o[i][j] = S[Session84Base.EVEN[i]][Session84Base.EVEN[j]]; return o; }
    private static RationalComplex[][] SPM;
    static synchronized RationalComplex[][] spinMatrix() { if (SPM != null) return SPM; RationalComplex[][] A = Qi.zero(NP * NP, 45); for (int t = 0; t < 45; t++) { RationalComplex[] e = Qi.unit(45, t); RationalComplex[][] S = spin16(e); for (int i = 0; i < NP; i++) for (int j = 0; j < NP; j++) A[NP * i + j][t] = S[i][j]; } SPM = A; return A; }
    /** so(10, C) coefficients z with spin16(z) = A (A must lie in the spin image). */
    static RationalComplex[] zOfSpin(RationalComplex[][] A) { RationalComplex[] f = new RationalComplex[NP * NP]; for (int i = 0; i < NP; i++) for (int j = 0; j < NP; j++) f[NP * i + j] = A[i][j]; return Qi.solve(spinMatrix(), f); }

    static final class PS { RationalComplex[] p32, p16; Sp L; RationalComplex[][] H, S; RationalComplex l2, delta; JordanTripleAnalysis.Peirce peirce; RationalComplex[] zH; }
    /** Peirce data of a pure spinor (T6068). */
    static PS peirce(RationalComplex[] p32) { PS r = new PS(); r.p32 = p32.clone(); r.p16 = even(p32); r.L = Lof(p32); need(r.L.dim() == 5, "pure spinor (dim L = 5)");
        r.H = grading(r.L); r.zH = zOf(r.H); r.S = spin16(r.zH); RationalComplex[] Sp_ = Qi.apply(r.S, r.p16); int j0 = -1; for (int j = 0; j < NP; j++) if (!Qi.isZero(r.p16[j])) { j0 = j; break; } need(j0 >= 0, "even spinor");
        r.l2 = Sp_[j0].divide(r.p16[j0]); need(Qi.equal(Sp_, Qi.scale(r.p16, r.l2)), "p is an eigenvector of spin(H_p)");
        r.delta = r.l2.multiply(Qi.of(R(-4, 5))); RationalComplex l1 = r.l2.add(r.delta), l0 = l1.add(r.delta); RationalComplex[][] I = Qi.identity(NP);
        RationalComplex[][] A2 = Qi.sub(r.S, Qi.scale(I, r.l2)), A1 = Qi.sub(r.S, Qi.scale(I, l1)), A0 = Qi.sub(r.S, Qi.scale(I, l0));
        need(Qi.isZero(Qi.mul(Qi.mul(A2, A1), A0)), "spin(H_p) annihilated by (x - l2)(x - l1)(x - l0)");
        RationalComplex[][] P2 = Qi.scale(Qi.mul(A1, A0), Qi.ONE.divide(r.l2.subtract(l1).multiply(r.l2.subtract(l0))));
        RationalComplex[][] P1 = Qi.scale(Qi.mul(A2, A0), Qi.ONE.divide(l1.subtract(r.l2).multiply(l1.subtract(l0))));
        RationalComplex[][] P0 = Qi.scale(Qi.mul(A2, A1), Qi.ONE.divide(l0.subtract(r.l2).multiply(l0.subtract(l1))));
        RationalComplex[][] d = Qi.scale(A0, Qi.ONE.divide(r.l2.subtract(l0)));
        r.peirce = new JordanTripleAnalysis.Peirce(r.p16, P2, P1, P0, d); return r; }

    private static List<RationalComplex[][]> KS;
    /** Real basis of k_S = compact so(10) (Gamma_a Gamma_b, a &lt; b, on S+) + i Id: 46 skew-hermitian 16 x 16 matrices. */
    static synchronized List<RationalComplex[][]> kS() { if (KS != null) return KS; RationalComplex[][][] G = new RationalComplex[10][][];
        for (int j = 0; j < 5; j++) { RationalComplex[][] a = lc(Session86Gauge.cop(j)), b = lc(Session86Gauge.cop(j + 5)); G[j] = Qi.add(a, b); G[j + 5] = Qi.scale(Qi.sub(a, b), Qi.I); }
        List<RationalComplex[][]> k = new ArrayList<>(); for (int a = 0; a < 10; a++) for (int b = a + 1; b < 10; b++) { RationalComplex[][] M = Qi.mul(G[a], G[b]), o = Qi.zero(NP, NP); for (int i = 0; i < NP; i++) for (int j = 0; j < NP; j++) o[i][j] = M[Session84Base.EVEN[i]][Session84Base.EVEN[j]]; k.add(o); }
        k.add(Qi.scale(Qi.identity(NP), Qi.I)); need(BiCayleyStandardModelChain.realRank(k) == 46, "k_S has real dimension 46");
        for (RationalComplex[][] a : k) need(Qi.equal(Qi.adjoint(a), Qi.scale(a, Qi.ONE.negate())), "k_S skew-hermitian"); KS = Collections.unmodifiableList(k); return KS; }
    static RationalComplex[][] lc(long[][] m) { RationalComplex[][] o = Qi.zero(m.length, m.length); for (int i = 0; i < m.length; i++) for (int j = 0; j < m.length; j++) if (m[i][j] != 0) o[i][j] = cq(m[i][j]); return o; }

    /** The chain at a pure-spinor A1 edge (T6067 ofModel): inputs p_x and the orthogonalised p_y'. */
    static BiCayleyStandardModelChain chainAt(RationalComplex[] px32, RationalComplex[] py32) { RationalComplex[] pyo = orth(px32, py32); PS a = peirce(px32), b = peirce(pyo);
        return BiCayleyStandardModelChain.ofModel(kS(), a.p16, b.p16, a.peirce, b.peirce, Qi.identity(NP)); }

    // ================================================================== dictionary (T6068, T6069)
    static final class Pair { String cx; int ci, x, y; boolean edge; int capDim; boolean colinearOrth, colinearRaw, pureOrth, symmetric; int[] dims = new int[3]; RationalComplex l2; }
    static Pair pair(int ci, Session85Complex.Cx c, int x, int y) { Pair r = new Pair(); r.cx = c.id; r.ci = ci; r.x = x; r.y = y; r.edge = c.adj[x][y]; RationalComplex[] px = c.V.get(x).p, py = c.V.get(y).p;
        r.capDim = cap(Lof(px), Lof(py)).dim(); PS a = peirce(px); r.l2 = a.l2; r.dims = new int[]{a.peirce.dim1, a.peirce.dimHalf, a.peirce.dim0};
        if (r.capDim == 5) return r; RationalComplex[] pyo = orth(px, py); r.pureOrth = Lof(pyo).dim() == 5; RationalComplex[] q = even(pyo), qr = even(py);
        r.colinearOrth = Qi.equal(Qi.apply(a.peirce.pHalf, q), q); r.colinearRaw = Qi.equal(Qi.apply(a.peirce.pHalf, qr), qr);
        if (r.colinearOrth && r.pureOrth) { PS b = peirce(pyo); r.symmetric = Qi.equal(Qi.apply(b.peirce.pHalf, a.p16), a.p16); } return r; }
    static List<Pair> PAIRS;
    static synchronized List<Pair> pairs() { if (PAIRS != null) return PAIRS; List<Pair> o = new ArrayList<>(); List<Session85Complex.Cx> A = Session86Selection.allCx();
        for (int ci = 0; ci < A.size(); ci++) { Session85Complex.Cx c = A.get(ci); for (int x = 0; x < c.V.size(); x++) for (int y = x + 1; y < c.V.size(); y++) o.add(pair(ci, c, x, y)); } PAIRS = o; return o; }
    static List<int[]> edges() { List<int[]> o = new ArrayList<>(); List<Session85Complex.Cx> A = Session86Selection.allCx(); for (int ci = 0; ci < A.size(); ci++) for (int[] e : A.get(ci).edges) o.add(new int[]{ci, e[0], e[1]}); return o; }

    // ================================================================== compact Witt bases and conjugating elements (T6070, T6071)
    static final class Conj { int ci, x, y; RationalComplex[][] g; boolean orthogonal, isotropic, det1, mapsX, mapsY, compact; Rational[] d2; }
    static final int[] REF_F = {7, 8, 9, 5, 6}, REF_M = {2, 3, 4, 0, 1};
    /** Orthogonal (Gram-Schmidt without normalisation) basis of S relative to the hermitian form h on C^10, starting from the vectors of first. */
    static List<RationalComplex[]> gs(List<RationalComplex[]> vs) { List<RationalComplex[]> o = new ArrayList<>(); for (RationalComplex[] v : vs) { RationalComplex[] w = v.clone(); for (RationalComplex[] u : o) w = Qi.sub(w, Qi.scale(u, hq(u, w).divide(hq(u, u)))); if (!Qi.isZero(w)) o.add(w); } return o; }
    static RationalComplex hq(RationalComplex[] u, RationalComplex[] v) { return q(sigma(u), v); }
    static Conj conj(int ci, Session85Complex.Cx c, int x, int y) { Conj r = new Conj(); r.ci = ci; r.x = x; r.y = y; RationalComplex[] px = c.V.get(x).p, pyo = orth(px, c.V.get(y).p);
        Sp Lx = Lof(px), Ly = Lof(pyo), N = cap(Lx, Ly); need(N.dim() == 3, "A1 edge");
        List<RationalComplex[]> f = gs(N.vecs()); List<RationalComplex[]> ext = new ArrayList<>(f); for (RationalComplex[] v : Lx.b) ext.add(v); List<RationalComplex[]> fx = gs(ext); need(fx.size() == 5, "basis of L_x");
        RationalComplex[][] g = Qi.zero(10, 10); for (int i = 0; i < 5; i++) { RationalComplex[] fi = fx.get(i), mi = Qi.scale(sigma(fi), Qi.ONE.divide(hq(fi, fi))); for (int a = 0; a < 10; a++) { g[a][REF_F[i]] = fi[a]; g[a][REF_M[i]] = mi[a]; } }
        RationalComplex[][] Qm = Q(); r.g = g; r.isotropic = Qi.equal(Qi.mul(Qi.mul(Qi.transpose(g), Qm), g), Qm); r.det1 = det(g).equals(Qi.ONE);
        List<RationalComplex[]> gx = new ArrayList<>(), gy = new ArrayList<>(); for (int i = 0; i < 5; i++) gx.add(Qi.column(g, REF_F[i])); for (int i = 0; i < 3; i++) gy.add(Qi.column(g, REF_F[i])); gy.add(Qi.column(g, REF_M[3])); gy.add(Qi.column(g, REF_M[4]));
        r.mapsX = sameSpace(Lx, gx); r.mapsY = sameSpace(Ly, gy); RationalComplex[][] GG = Qi.mul(Qi.adjoint(g), g); r.compact = true; r.d2 = new Rational[10];
        for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) { if (i != j && !Qi.isZero(GG[i][j])) r.compact = false; if (i == j) { if (GG[i][i].imaginary.signum() != 0 || GG[i][i].real.signum() <= 0) r.compact = false; else r.d2[i] = GG[i][i].real; } }
        r.orthogonal = herm(px, pyo).equals(Qi.ZERO); return r; }

    // ================================================================== chain digests (representative independence, T6074)
    static final class Digest { int gp, gpp, centre, derived, nsec; List<Integer> secDims = new ArrayList<>(); List<String> spec = new ArrayList<>(); String key() { return gp + "|" + gpp + "|" + centre + "|" + derived + "|" + secDims + "|" + spec; } }
    static Digest digest(BiCayleyStandardModelChain ch) { Digest d = new Digest(); d.gp = ch.gPrime.size(); d.gpp = ch.gDoublePrime.size(); List<RationalComplex[][]> z = ch.centre(); d.centre = z.size(); d.derived = BiCayleyStandardModelChain.realRank(ch.derived());
        List<int[]> sec = ch.sectors(); d.nsec = sec.size(); int ref = 0; for (int i = 0; i < sec.size(); i++) if (sec.get(i)[2] > sec.get(ref)[2]) ref = i;
        if (z.size() == 1) { Rational[] ev = new Rational[sec.size()]; for (int i = 0; i < sec.size(); i++) ev[i] = ch.scalarOn(z.get(0), sec.get(i)[0], sec.get(i)[1]).imaginary; int[] y = BiCayleyStandardModelChain.primitive(ev, ref);
            List<String> s = new ArrayList<>(); for (int i = 0; i < sec.size(); i++) s.add(sec.get(i)[2] + ":" + y[i]); Collections.sort(s); d.spec = s; }
        for (int[] s : sec) d.secDims.add(s[2]); Collections.sort(d.secDims); return d; }

    // ================================================================== EDGE-LEVI (T6072)
    static final class Levi { int h, derived, rad, nil, levi, reductive, compactReal, gppInLc, lcMinusGpp, lcCnil; boolean iHinLc, iHinGpp, gppEqualsKer; }
    static RationalComplex[] coordsIn(Sp S, RationalComplex[] v) { return Session86Gauge.coords(S, v); }
    static Levi levi(RationalComplex[] px, RationalComplex[] py32) { Levi r = new Levi(); RationalComplex[] pyo = orth(px, py32); Sp h = Session86Gauge.stab(px, pyo); int n = h.dim(); r.h = n;
        List<RationalComplex[][]> X = new ArrayList<>(); for (RationalComplex[] z : h.b) X.add(Session86Gauge.vec(z));
        RationalComplex[][][] c = new RationalComplex[n][n][]; List<RationalComplex[]> br = new ArrayList<>();
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { if (j < i) { c[i][j] = Qi.scale(c[j][i], Qi.ONE.negate()); continue; } if (i == j) { c[i][j] = Qi.zeros(n); continue; } c[i][j] = coordsIn(h, zOf(Qi.commutator(X.get(i), X.get(j)))); br.add(c[i][j]); }
        Sp D = span(n, br); r.derived = D.dim();
        RationalComplex[][] K = Qi.zero(n, n); for (int a = 0; a < n; a++) for (int b = a; b < n; b++) { RationalComplex s = Qi.ZERO; for (int k = 0; k < n; k++) for (int l = 0; l < n; l++) { RationalComplex u = c[a][k][l], v = c[b][l][k]; if (!Qi.isZero(u) && !Qi.isZero(v)) s = s.add(u.multiply(v)); } K[a][b] = s; K[b][a] = s; }
        List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[] d : D.b) rows.add(Qi.apply(K, d)); Sp rad = ker(n, rows); r.rad = rad.dim();
        List<RationalComplex[]> nb = new ArrayList<>(); for (int i = 0; i < n; i++) for (RationalComplex[] w : rad.b) { RationalComplex[] s = Qi.zeros(n); for (int j = 0; j < n; j++) if (!Qi.isZero(w[j])) s = Qi.add(s, Qi.scale(c[i][j], w[j])); nb.add(s); }
        Sp nil = span(n, nb); r.nil = nil.dim(); r.levi = n - r.rad; r.reductive = n - r.nil;
        // compact part: real t = (a, b) in R^{2n}, z = sum (a_k + i b_k) h_k, condition P conj(X) P^-1 = X
        List<Rational[]> eq = new ArrayList<>(); RationalComplex[][][] V = new RationalComplex[2 * n][][]; for (int k = 0; k < n; k++) { V[k] = X.get(k); V[n + k] = Qi.scale(X.get(k), Qi.I); }
        for (int a = 0; a < 10; a++) for (int b = 0; b < 10; b++) { Rational[] re = new Rational[2 * n], im = new Rational[2 * n]; for (int k = 0; k < 2 * n; k++) { RationalComplex w = V[k][(a + 5) % 10][(b + 5) % 10].conjugate().subtract(V[k][a][b]); re[k] = w.real; im[k] = w.imaginary; } eq.add(re); eq.add(im); }
        List<Rational[]> lc = RationalEchelon.nullspace(eq, 2 * n); r.compactReal = lc.size();
        List<RationalComplex[][]> lcS = new ArrayList<>(); List<RationalComplex[]> lcZ = new ArrayList<>(); for (Rational[] t : lc) { RationalComplex[] z = Qi.zeros(45); for (int k = 0; k < n; k++) { RationalComplex co = new RationalComplex(t[k], t[n + k]); z = Qi.add(z, Qi.scale(h.b[k], co)); } lcZ.add(z); lcS.add(spin16(z)); }
        // complexified l_c meets nil trivially and spans h together with nil (Levi complement)
        List<RationalComplex[]> lcC = new ArrayList<>(); for (RationalComplex[] z : lcZ) lcC.add(coordsIn(h, z)); List<RationalComplex[]> u = new ArrayList<>(lcC); u.addAll(nil.vecs()); r.lcCnil = span(n, u).dim();
        BiCayleyStandardModelChain ch = chainAt(px, py32); List<RationalComplex[][]> gpp = ch.gDoublePrime;
        List<RationalComplex[][]> uu = new ArrayList<>(lcS); uu.addAll(gpp); r.gppInLc = BiCayleyStandardModelChain.realRank(uu) == BiCayleyStandardModelChain.realRank(lcS) ? 1 : 0; r.lcMinusGpp = BiCayleyStandardModelChain.realRank(lcS) - BiCayleyStandardModelChain.realRank(gpp);
        PS a = peirce(px); RationalComplex[][] iH = Qi.scale(a.S, Qi.I); List<RationalComplex[][]> w1 = new ArrayList<>(lcS); w1.add(iH); r.iHinLc = BiCayleyStandardModelChain.realRank(w1) == BiCayleyStandardModelChain.realRank(lcS); List<RationalComplex[][]> w2 = new ArrayList<>(gpp); w2.add(iH); r.iHinGpp = BiCayleyStandardModelChain.realRank(w2) == BiCayleyStandardModelChain.realRank(gpp);
        // g'' = l_c cap ker tr(P_1/2 .): real-linear condition on the l_c basis
        List<Rational[]> e2 = new ArrayList<>(); Rational[] re = new Rational[lcS.size()], im = new Rational[lcS.size()]; for (int k = 0; k < lcS.size(); k++) { RationalComplex t = Qi.trace(Qi.mul(a.peirce.pHalf, lcS.get(k))); re[k] = t.real; im[k] = t.imaginary; } e2.add(re); e2.add(im);
        List<Rational[]> kk = RationalEchelon.nullspace(e2, lcS.size()); List<RationalComplex[][]> kerOps = new ArrayList<>(); for (Rational[] t : kk) { RationalComplex[][] s = Qi.zero(NP, NP); for (int k = 0; k < t.length; k++) if (t[k].signum() != 0) s = Qi.add(s, Qi.scale(lcS.get(k), t[k])); kerOps.add(s); }
        List<RationalComplex[][]> w3 = new ArrayList<>(kerOps); w3.addAll(gpp); r.gppEqualsKer = kerOps.size() == gpp.size() && BiCayleyStandardModelChain.realRank(w3) == gpp.size(); return r; }

    // ================================================================== Block E: graded pieces and Ext (T6110-T6114)
    static final class Graded { List<RationalComplex[][]> hActions,hAmbient,lcActions,lcAmbient;List<RationalComplex[]> adaptedBasis;int lx, n, qd, commN, commQ, homNQ, z1, b1, ext1, z1c, b1c, ext1c; boolean splitH, splitLc, hermComplementLcInvariant, hermComplementHInvariant; int idealOnN = -1, idealOnQ = -1; int y6N, y6Q; boolean chargesDefined; int[] idealDims; }
    static List<RationalComplex[][]> actL(List<RationalComplex[]> zs, Sp L) { List<RationalComplex[][]> o = new ArrayList<>(); for (RationalComplex[] z : zs) o.add(Session86Gauge.restrict(Session86Gauge.vec(z), L)); return o; }
    /** dim Z^1, dim B^1 for Hom(Q, N)-valued cocycles of the Lie algebra with basis ops (structure constants from the given modules on L_x: block form [[A_N, c],[0, A_Q]]). */
    static int[] ext1(List<RationalComplex[][]> full, int nN, List<RationalComplex[]> coordsBracket, int dimAlg, RationalComplex[][][] sc) {
        int nQ = full.get(0).length - nN, m = dimAlg, cell = nN * nQ; List<RationalComplex[]> rows = new ArrayList<>();
        for (int i = 0; i < m; i++) for (int j = i + 1; j < m; j++) { RationalComplex[][] Ai = full.get(i), Aj = full.get(j);
            for (int r = 0; r < nN; r++) for (int s = 0; s < nQ; s++) { RationalComplex[] row = Qi.zeros(m * cell);
                for (int k = 0; k < m; k++) if (!Qi.isZero(sc[i][j][k])) row[k * cell + r * nQ + s] = row[k * cell + r * nQ + s].add(sc[i][j][k]);
                // - (A_i^N c_j - c_j A_i^Q) + (A_j^N c_i - c_i A_j^Q)
                for (int t = 0; t < nN; t++) { if (!Qi.isZero(Ai[r][t])) row[j * cell + t * nQ + s] = row[j * cell + t * nQ + s].subtract(Ai[r][t]); if (!Qi.isZero(Aj[r][t])) row[i * cell + t * nQ + s] = row[i * cell + t * nQ + s].add(Aj[r][t]); }
                for (int t = 0; t < nQ; t++) { if (!Qi.isZero(Ai[nN + t][nN + s])) row[j * cell + r * nQ + t] = row[j * cell + r * nQ + t].add(Ai[nN + t][nN + s]); if (!Qi.isZero(Aj[nN + t][nN + s])) row[i * cell + r * nQ + t] = row[i * cell + r * nQ + t].subtract(Aj[nN + t][nN + s]); }
                rows.add(row); } }
        int z1 = m * cell - (rows.isEmpty() ? 0 : Qi.rank(rows.toArray(new RationalComplex[0][])));
        // coboundaries phi -> (A^N phi - phi A^Q)_k
        List<RationalComplex[]> cob = new ArrayList<>(); for (int r = 0; r < nN; r++) for (int s = 0; s < nQ; s++) { RationalComplex[] v = Qi.zeros(m * cell); for (int k = 0; k < m; k++) { RationalComplex[][] A = full.get(k); for (int t = 0; t < nN; t++) v[k * cell + t * nQ + s] = v[k * cell + t * nQ + s].add(A[t][r]); for (int t = 0; t < nQ; t++) v[k * cell + r * nQ + t] = v[k * cell + r * nQ + t].subtract(A[nN + s][nN + t]); } cob.add(v); }
        int b1 = span(m * cell, cob).dim(); // class of the extension: off-diagonal blocks
        RationalComplex[] cls = Qi.zeros(m * cell); for (int k = 0; k < m; k++) for (int r = 0; r < nN; r++) for (int s = 0; s < nQ; s++) cls[k * cell + r * nQ + s] = full.get(k)[r][nN + s];
        List<RationalComplex[]> cc = new ArrayList<>(cob); cc.add(cls); boolean split = span(m * cell, cc).dim() == b1; return new int[]{z1, b1, split ? 1 : 0}; }
    static Graded graded(RationalComplex[] px, RationalComplex[] py32) { Graded g = new Graded(); RationalComplex[] pyo = orth(px, py32); Sp Lx = Lof(px), Ly = Lof(pyo), N = cap(Lx, Ly); g.lx = Lx.dim(); g.n = N.dim(); g.qd = g.lx - g.n;
        // adapted basis of L_x: N basis then the hermitian complement N^perp cap L_x
        List<RationalComplex[]> nb = new ArrayList<>(N.vecs()); List<RationalComplex[]> comp = new ArrayList<>(); { List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[] v : N.b) rows.add(sigma(Session88Clifford.qdual(v))); Sp perp = ker(10, rows); comp = cap(perp, Lx).vecs(); }
        need(comp.size() == g.qd, "hermitian complement of N in L_x"); List<RationalComplex[]> basis = new ArrayList<>(nb); basis.addAll(comp); RationalComplex[][] B = fromCols(basis);
        Sp h = Session86Gauge.stab(px, pyo); List<RationalComplex[][]> full = new ArrayList<>(); for (RationalComplex[] z : h.b) full.add(inLBasis(Session86Gauge.vec(z), B));
        int m = h.dim(); RationalComplex[][][] sc = new RationalComplex[m][m][]; List<RationalComplex[][]> X = new ArrayList<>(); for (RationalComplex[] z : h.b) X.add(Session86Gauge.vec(z));
        for (int i = 0; i < m; i++) for (int j = i + 1; j < m; j++) sc[i][j] = coordsIn(h, zOf(Qi.commutator(X.get(i), X.get(j))));
        g.hActions=full;g.hAmbient=X;g.adaptedBasis=basis;
        int[] e = ext1(full, g.n, null, m, sc); g.z1 = e[0]; g.b1 = e[1]; g.ext1 = e[0] - e[1]; g.splitH = e[2] == 1;
        g.hermComplementHInvariant = true; for (RationalComplex[][] A : full) for (int r = 0; r < g.n; r++) for (int s = 0; s < g.qd; s++) if (!Qi.isZero(A[r][g.n + s])) g.hermComplementHInvariant = false;
        // compact Levi l_c (complexified span) acting on L_x
        Levi lv = null; List<RationalComplex[]> lcZ = compactPart(h); int mc = lcZ.size(); List<RationalComplex[][]> fullC = new ArrayList<>(); List<RationalComplex[][]> Xc = new ArrayList<>(); for (RationalComplex[] z : lcZ) { RationalComplex[][] V = Session86Gauge.vec(z); Xc.add(V); fullC.add(inLBasis(V, B)); }
        Sp lcSp = span(45, lcZ); RationalComplex[][][] scc = new RationalComplex[mc][mc][]; for (int i = 0; i < mc; i++) for (int j = i + 1; j < mc; j++) scc[i][j] = coordsInList(lcZ, zOf(Qi.commutator(Xc.get(i), Xc.get(j))));
        g.lcActions=fullC;g.lcAmbient=Xc;
        int[] ec = ext1(fullC, g.n, null, mc, scc); g.z1c = ec[0]; g.b1c = ec[1]; g.ext1c = ec[0] - ec[1]; g.splitLc = ec[2] == 1;
        g.hermComplementLcInvariant = true; for (RationalComplex[][] A : fullC) for (int r = 0; r < g.n; r++) for (int s = 0; s < g.qd; s++) if (!Qi.isZero(A[r][g.n + s])) g.hermComplementLcInvariant = false;
        // irreducibility of N and Q under l_c, Hom(N, Q)
        List<RationalComplex[][]> AN = new ArrayList<>(), AQ = new ArrayList<>(); for (RationalComplex[][] A : fullC) { AN.add(block(A, 0, 0, g.n)); AQ.add(block(A, g.n, g.n, g.qd)); }
        g.commN = Session86Gauge.hom(AN, AN).dim(); g.commQ = Session86Gauge.hom(AQ, AQ).dim(); g.homNQ = Session86Gauge.hom(AN, AQ).dim();
        // colour / weak identification and charges through the chain ideals (g'' as so(10) elements via zOfSpin)
        BiCayleyStandardModelChain ch = chainAt(px, py32); List<List<RationalComplex[][]>> ideals = Session88Flow.ideals(ch); g.idealDims = new int[ideals.size()];
        for (int k = 0; k < ideals.size(); k++) { g.idealDims[k] = BiCayleyStandardModelChain.realRank(ideals.get(k)); boolean onN = false, onQ = false; for (RationalComplex[][] A : ideals.get(k)) { RationalComplex[][] V = inLBasis(Session86Gauge.vec(zOfSpin(A)), B); if (!Qi.isZero(block(V, 0, 0, g.n))) onN = true; if (!Qi.isZero(block(V, g.n, g.n, g.qd))) onQ = true; }
            if (onN && !onQ) g.idealOnN = k; if (onQ && !onN) g.idealOnQ = k; }
        List<RationalComplex[][]> z = ch.centre(); if (z.size() == 1) { List<int[]> sec = ch.sectors(); int ref = 0; for (int i = 0; i < sec.size(); i++) if (sec.get(i)[2] > sec.get(ref)[2]) ref = i; Rational[] ev = new Rational[sec.size() + 2];
            for (int i = 0; i < sec.size(); i++) ev[i] = ch.scalarOn(z.get(0), sec.get(i)[0], sec.get(i)[1]).imaginary; RationalComplex[][] V = inLBasis(Session86Gauge.vec(zOfSpin(z.get(0))), B);
            RationalComplex sN = V[0][0], sQ = V[g.n][g.n]; need(Qi.equal(block(V, 0, 0, g.n), Qi.scale(Qi.identity(g.n), sN)) && Qi.equal(block(V, g.n, g.n, g.qd), Qi.scale(Qi.identity(g.qd), sQ)), "centre scalar on N and Q");
            ev[sec.size()] = sN.imaginary; ev[sec.size() + 1] = sQ.imaginary; Rational[] evW = Arrays.copyOf(ev, sec.size()); int[] yW = BiCayleyStandardModelChain.primitive(evW, ref);
            // same normalisation as W: y = ev * (yW[ref] / ev[ref]); must be integral
            Rational f = R(yW[ref]).divide(ev[ref]); Rational yN = sN.imaginary.multiply(f), yQ = sQ.imaginary.multiply(f); g.chargesDefined = yN.denominator().intValue() == 1 && yQ.denominator().intValue() == 1;
            if (g.chargesDefined) { g.y6N = yN.numerator().intValue(); g.y6Q = yQ.numerator().intValue(); } }
        return g; }
    static RationalComplex[] qdual(RationalComplex[] v) { RationalComplex[] o = new RationalComplex[10]; for (int a = 0; a < 10; a++) o[a] = v[(a + 5) % 10]; return o; }
    static RationalComplex[][] inLBasis(RationalComplex[][] X, RationalComplex[][] B) { int d = B[0].length; RationalComplex[][] M = Qi.zero(d, d); for (int j = 0; j < d; j++) { RationalComplex[] c = Qi.solve(B, Qi.apply(X, Qi.column(B, j))); for (int i = 0; i < d; i++) M[i][j] = c[i]; } return M; }
    static RationalComplex[][] block(RationalComplex[][] A, int r0, int c0, int d) { RationalComplex[][] o = Qi.zero(d, d); for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) o[i][j] = A[r0 + i][c0 + j]; return o; }
    static RationalComplex[] coordsInList(List<RationalComplex[]> basis, RationalComplex[] v) { return Qi.solve(fromCols(basis), v); }
    /** Complex basis (45-coefficients) of the complexified compact part of h: real points (sigma-fixed) of h, returned as complex vectors. */
    static List<RationalComplex[]> compactPart(Sp h) { int n = h.dim(); List<RationalComplex[][]> X = new ArrayList<>(); for (RationalComplex[] z : h.b) X.add(Session86Gauge.vec(z));
        List<Rational[]> eq = new ArrayList<>(); RationalComplex[][][] V = new RationalComplex[2 * n][][]; for (int k = 0; k < n; k++) { V[k] = X.get(k); V[n + k] = Qi.scale(X.get(k), Qi.I); }
        for (int a = 0; a < 10; a++) for (int b = 0; b < 10; b++) { Rational[] re = new Rational[2 * n], im = new Rational[2 * n]; for (int k = 0; k < 2 * n; k++) { RationalComplex w = V[k][(a + 5) % 10][(b + 5) % 10].conjugate().subtract(V[k][a][b]); re[k] = w.real; im[k] = w.imaginary; } eq.add(re); eq.add(im); }
        List<RationalComplex[]> o = new ArrayList<>(); for (Rational[] t : RationalEchelon.nullspace(eq, 2 * n)) { RationalComplex[] z = Qi.zeros(45); for (int k = 0; k < n; k++) z = Qi.add(z, Qi.scale(h.b[k], new RationalComplex(t[k], t[n + k]))); o.add(z); } return o; }

    // ================================================================== operations
    static Session85Complex.Cx cx(int ci) { return Session86Selection.allCx().get(ci); }

    /**
     * T6068 ({@code CCDRFinitePath.tripotent-spinor-88}). Input []. For every vertex of U86-BLD: [6068, complex, vertex, dim P2, dim P1, dim P0, l2 (exact), delta / l2 (= -4/5)];
     * summary [16068, #vertices, #with Peirce dims (1, 10, 5), #with trace-zero spectrum].
     */
    public static RationalMatrix tripotentSpinor88(RationalVector v) { noArg(ints(v, "tripotent-spinor-88 takes []"), "tripotent-spinor-88"); return Session77Base.cached("s88tsp", () -> { Session69Certificates.Table t = table(); int nv = 0, ok = 0, tr = 0; List<Session85Complex.Cx> A = Session86Selection.allCx();
        for (int ci = 0; ci < A.size(); ci++) for (int x = 0; x < A.get(ci).V.size(); x++) { PS p = peirce(A.get(ci).V.get(x).p); nv++; boolean d = p.peirce.dim1 == 1 && p.peirce.dimHalf == 10 && p.peirce.dim0 == 5; if (d) ok++;
            RationalComplex l1 = p.l2.add(p.delta), l0 = l1.add(p.delta); boolean z = p.l2.add(l1.multiply(cq(10))).add(l0.multiply(cq(5))).equals(Qi.ZERO); if (z) tr++;
            need(p.l2.imaginary.signum() == 0, "real eigenvalue"); t.row(6068, ci, x, p.peirce.dim1, p.peirce.dimHalf, p.peirce.dim0, p.l2.real, p.delta.divide(p.l2).real); }
        t.row(16068, nv, ok, tr); return t.matrix(); }); }

    /**
     * T6069 ({@code CCDRFinitePath.colinear-edge-88}). Input []. Every vertex pair (x &lt; y) of every complex of U86-BLD: [6069, complex, x, y, edge, dim L_x cap L_y,
     * orthogonalised p_y' pure, p_y' in P_1(p_x) (colinear), raw p_y in P_1(p_x), symmetric (p_x in P_1(p_y'))]; summary [16069, #pairs, #edges, #edges colinear,
     * #non-edges colinear (0), #pairs with colinear iff dim 3, #raw colinear among non-orthogonal edges (negative control)].
     */
    public static RationalMatrix colinearEdge88(RationalVector v) { noArg(ints(v, "colinear-edge-88 takes []"), "colinear-edge-88"); return Session77Base.cached("s88col", () -> { Session69Certificates.Table t = table(); int np = 0, ne = 0, ec = 0, nec = 0, iff = 0, rawBad = 0, nonOrth = 0;
        for (Pair p : pairs()) { np++; if (p.edge) ne++; boolean col = p.colinearOrth && p.pureOrth; if (p.edge && col) ec++; if (!p.edge && col) nec++; if (p.capDim != 5 && (col == (p.capDim == 3))) iff++; if (p.capDim == 5) iff++;
            if (p.edge && !p.colinearRaw) nonOrth++; t.row(6069, p.ci, p.x, p.y, p.edge, p.capDim, p.pureOrth, p.colinearOrth, p.colinearRaw, p.symmetric); }
        t.row(16069, np, ne, ec, nec, iff, nonOrth); return t.matrix(); }); }

    static final class Trans { List<Conj> conj = new ArrayList<>(); List<Digest> dig = new ArrayList<>(); List<int[]> e = new ArrayList<>(); }
    private static Trans TRANS;
    static synchronized Trans trans() { if (TRANS != null) return TRANS; Trans T = new Trans(); for (int[] e : edges()) { Session85Complex.Cx c = cx(e[0]); T.e.add(e); T.conj.add(conj(e[0], c, e[1], e[2])); T.dig.add(digest(chainAt(c.V.get(e[1]).p, c.V.get(e[2]).p))); } TRANS = T; return T; }

    /**
     * T6070, T6071 ({@code CCDRFinitePath.edge-transitive-88}). Input []. Per edge of U86-BLD: [6070, complex, x, y, g^T Q g = Q, det g = 1, g L_ref_x = L_x, g L_ref_y = L_y',
     * g^dagger g = D^2 positive diagonal (compact representative U = g D^-1), p_x perp p_y']; summary [16070, #edges, #all checks pass].
     * Theorem (constructive Witt argument): every orthogonalised A1 edge is the image of the reference pair (1, e_0 ^ e_1) under a compact element.
     */
    public static RationalMatrix edgeTransitive88(RationalVector v) { noArg(ints(v, "edge-transitive-88 takes []"), "edge-transitive-88"); return Session77Base.cached("s88tr", () -> { Session69Certificates.Table t = table(); Trans T = trans(); int all = 0;
        for (Conj c : T.conj) { boolean ok = c.isotropic && c.det1 && c.mapsX && c.mapsY && c.compact && c.orthogonal; if (ok) all++; t.row(6070, c.ci, c.x, c.y, c.isotropic, c.det1, c.mapsX, c.mapsY, c.compact, c.orthogonal); }
        t.row(16070, T.conj.size(), all); return t.matrix(); }); }

    /**
     * T6072 ({@code CCDRFinitePath.edge-levi-88}). Input [] (reference edge) or [edge index]. [6072, edge, dim h, dim [h,h], dim rad, dim nil, dim h/rad (Levi), dim h/nil (reductive),
     * real dim compact part l_c, g'' subset l_c, dim l_c - dim g'', i H_x in l_c, i H_x in g'', g'' = l_c cap ker tr(P_1/2 .), complex dim (l_c)_C + nil].
     */
    public static RationalMatrix edgeLevi88(RationalVector v) { int[] a = ints(v, "edge-levi-88 takes [] or [edge index]"); need(a.length <= 1, "edge-levi-88 takes [] or [edge]"); int ei = a.length == 0 ? 0 : a[0]; List<int[]> E = edges(); need(ei >= 0 && ei < E.size(), "edge index");
        return Session77Base.cached("s88levi" + ei, () -> { Session69Certificates.Table t = table(); int[] e = E.get(ei); Session85Complex.Cx c = cx(e[0]); Levi L = levi(c.V.get(e[1]).p, c.V.get(e[2]).p);
            t.row(6072, ei, L.h, L.derived, L.rad, L.nil, L.levi, L.reductive, L.compactReal, L.gppInLc, L.lcMinusGpp, L.iHinLc, L.iHinGpp, L.gppEqualsKer, L.lcCnil); return t.matrix(); }); }

    /**
     * T6074 ({@code CCDRFinitePath.rep-indep-88}). Input []. Per edge [6074, edge, dim g', dim g'', dim centre, dim D, #sectors, digest sha48]; W-native pairs
     * [26074, i, unit1, sign1, unit2, sign2, colinear, digest sha48]; summary [16074, #edges, #distinct edge digests (1), #W pairs, #W colinear, #distinct W digests (1), W digest = S+ digest].
     */
    public static RationalMatrix repIndep88(RationalVector v) { noArg(ints(v, "rep-indep-88 takes []"), "rep-indep-88"); return Session77Base.cached("s88ri", () -> { Session69Certificates.Table t = table(); Trans T = trans(); Set<String> keys = new TreeSet<>();
        for (int i = 0; i < T.dig.size(); i++) { Digest d = T.dig.get(i); keys.add(d.key()); t.row(6074, i, d.gp, d.gpp, d.centre, d.derived, d.nsec, sha48(d.key())); }
        Set<String> wk = new TreeSet<>(); int nw = 0, wc = 0; for (int[] w : wPairs()) { RationalComplex[] e1 = ExceptionalJordanPairs.column(ExceptionalJordanPairs.halfIdempotent(w[0], w[1]), mathematics.numbers.Bioctonion.ZERO), e2 = ExceptionalJordanPairs.column(mathematics.numbers.Bioctonion.ZERO, ExceptionalJordanPairs.halfIdempotent(w[2], w[3]));
            nw++; boolean col; String key = "-"; try { BiCayleyStandardModelChain ch = BiCayleyStandardModelChain.of(e1, e2); col = true; key = digest(ch).key(); wk.add(key); wc++; } catch (mathematics.core.MathFailure f) { col = false; }
            t.row(26074, nw - 1, w[0], w[1], w[2], w[3], col, col ? sha48(key) : 0); }
        boolean same = keys.size() == 1 && wk.size() == 1 && keys.iterator().next().equals(wk.iterator().next());
        t.row(16074, T.dig.size(), keys.size(), nw, wc, wk.size(), same); return t.matrix(); }); }
    /** 24 W-native pairs ((1 + s i e_k)/2, 0), (0, (1 + s' i e_k')/2): deterministic sample of the 196 half-idempotent pairs (both Cayley slots). */
    static List<int[]> wPairs() { List<int[]> o = new ArrayList<>(); int[][] us = new int[14][]; int n = 0; for (int k = 1; k <= 7; k++) for (int s : new int[]{1, -1}) us[n++] = new int[]{k, s};
        for (int i = 0; i < 14 && o.size() < 24; i++) for (int j = 0; j < 14 && o.size() < 24; j += 3) o.add(new int[]{us[i][0], us[i][1], us[(i + j) % 14][0], us[(i + j) % 14][1]}); return o; }

    /**
     * T6110-T6112, T6114 ({@code CCDRFinitePath.gr-edge-88}). Input [] (reference edge) or [edge index]. [6110, edge, dim L_x, dim N, dim L_x/N, commutant N under l_c, commutant Q,
     * dim Hom_lc(N, Q), ideal acting on N only, ideal acting on Q only, dims of the ideals..., 6y on N, 6y on Q, charges integral];
     * [6114, edge, dim Z^1_h, dim B^1_h, dim Ext^1_h(Q, N), extension splits over h, hermitian complement h-invariant, dim Z^1_lc, dim B^1_lc, dim Ext^1_lc, splits over l_c, hermitian complement l_c-invariant].
     */
    public static RationalMatrix grEdge88(RationalVector v) { int[] a = ints(v, "gr-edge-88 takes [] or [edge index]"); need(a.length <= 1, "gr-edge-88 takes [] or [edge]"); int ei = a.length == 0 ? 0 : a[0]; List<int[]> E = edges(); need(ei >= 0 && ei < E.size(), "edge index");
        return Session77Base.cached("s88gr" + ei, () -> { Session69Certificates.Table t = table(); int[] e = E.get(ei); Session85Complex.Cx c = cx(e[0]); Graded g = graded(c.V.get(e[1]).p, c.V.get(e[2]).p);
            t.row(6110, ei, g.lx, g.n, g.qd, g.commN, g.commQ, g.homNQ, g.idealOnN, g.idealOnQ, g.idealDims.length > 0 ? g.idealDims[0] : 0, g.idealDims.length > 1 ? g.idealDims[1] : 0, g.y6N, g.y6Q, g.chargesDefined);
            t.row(6114, ei, g.z1, g.b1, g.ext1, g.splitH, g.hermComplementHInvariant, g.z1c, g.b1c, g.ext1c, g.splitLc, g.hermComplementLcInvariant); return t.matrix(); }); }

    /**
     * T6115-T6118, T6124 ({@code CCDRFinitePath.gr-transport-88}). Input []. Building compatibility of the graded data on U86-BLD: per complex [6115, complex, #vertices, #vertices with
     * neighbour-independent N (gr canonical at x), #edges, #edges with q-pairing L_x/N x L_y/N nondegenerate, #triangles, #triangles with a common N]; summary [16115, totals...,
     * genuine connection available (0): holonomy / curvature BLOCKED (projection / inclusion maps are not a connection, AD-61)].
     */
    public static RationalMatrix grTransport88(RationalVector v) { noArg(ints(v, "gr-transport-88 takes []"), "gr-transport-88"); return Session77Base.cached("s88grt", () -> { Session69Certificates.Table t = table(); List<Session85Complex.Cx> A = Session86Selection.allCx(); long[] tot = new long[6];
        for (int ci = 0; ci < A.size(); ci++) { Session85Complex.Cx c = A.get(ci); int nv = c.V.size(), can = 0, ne = c.edges.size(), nd = 0, nt = c.tri.size(), tc = 0;
            for (int x = 0; x < nv; x++) if (Session86Selection.npuAt(c, x)) can++;
            for (int[] e : c.edges) { Sp Lx = Lof(c.V.get(e[0]).p), Ly = Lof(c.V.get(e[1]).p), N = cap(Lx, Ly); List<RationalComplex[]> qx = complement(Lx, N), qy = complement(Ly, N); RationalComplex[][] P = Qi.zero(qx.size(), qy.size()); for (int i = 0; i < qx.size(); i++) for (int j = 0; j < qy.size(); j++) P[i][j] = q(qx.get(i), qy.get(j)); if (qx.size() == qy.size() && Qi.rank(P) == qx.size()) nd++; }
            for (int[] tr : c.tri) { Sp a = Session86Selection.edgeN(c, tr[0], tr[1]), b = Session86Selection.edgeN(c, tr[1], tr[2]), d = Session86Selection.edgeN(c, tr[0], tr[2]); if (sameSpace(a, b.vecs()) && sameSpace(b, d.vecs())) tc++; }
            t.row(6115, ci, nv, can, ne, nd, nt, tc); tot[0] += nv; tot[1] += can; tot[2] += ne; tot[3] += nd; tot[4] += nt; tot[5] += tc; }
        t.row(16115, tot[0], tot[1], tot[2], tot[3], tot[4], tot[5], 0); return t.matrix(); }); }
    static List<RationalComplex[]> complement(Sp L, Sp N) { List<RationalComplex[]> o = new ArrayList<>(); List<RationalComplex[]> cur = new ArrayList<>(N.vecs()); for (RationalComplex[] v : L.b) { cur.add(v); if (span(10, cur).dim() == cur.size()) o.add(v); else cur.remove(cur.size() - 1); } return o; }
}
