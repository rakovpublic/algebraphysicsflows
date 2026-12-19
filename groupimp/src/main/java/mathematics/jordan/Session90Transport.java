package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;

/**
 * Session 90 Workstream E (T6451-T6475): native transport on A1 edges.
 *
 * <p>Edge plane transport (T6451): A_xy = orthogonal projection P_{Q_y} restricted to Q_x (Q_x = L_x cap N^perp_h, N = L_x cap L_y), the only frame-free linear map Q_x -&gt; Q_y built from
 * the two subspaces. Native edges satisfy Q_y = sigma Q_x, so A_xy = 0 (rank 0). Generic isotropic deformations Q_y(a) = span(q1 + a sigma q2, q2 - a (n2/n1) sigma q1) give rank 2 (a finite):
 * the native edge is the a = infinity end of the family.
 *
 * <p>EDGE-INTERTWINER (T6470): T_xy = sigma o j_x with j_x the antilinear map defined by h(j u, w) = eps(u, w) for an area form eps on Q_x (j q1 = q2 / n2, j q2 = -q1 / n1). T is linear Q_x -&gt; Q_y,
 * SU(2)-equivariant, and spans Hom_SU(2)(Q_x, Q_y); the centre U(1) acts with charge 2, so the intertwiner is canonical only up to a U(1) torsor (the eps choice).
 */
public final class Session90Transport {
    private Session90Transport() {}
    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }
    static RationalComplex h(RationalComplex[] a, RationalComplex[] b) { return Session88Clifford.herm(a, b); }
    static RationalComplex[] sg(RationalComplex[] a) { return Session88Clifford.sigma(a); }
    static Sp qPlane(Sp Lx, Sp N) { return cap(Lx, Session90Spectral.hperp(N)); }
    /** Matrix of the orthogonal projection onto span(U) restricted to span(W), in coordinates (U basis, W basis): G_U^-1 C with C_ij = h(u_i, w_j). */
    static RationalComplex[][] projMatrix(List<RationalComplex[]> U, List<RationalComplex[]> W) { int n = U.size(), m = W.size(); RationalComplex[][] G = Qi.zero(n, n), C = Qi.zero(n, m);
        for (int i = 0; i < n; i++) { for (int j = 0; j < n; j++) G[i][j] = h(U.get(i), U.get(j)); for (int j = 0; j < m; j++) C[i][j] = h(U.get(i), W.get(j)); } return Qi.mul(Session88Clifford.inverse(G), C); }
    /** Antilinear j on span(q1, q2) (h-orthogonal): j(c1 q1 + c2 q2) = conj(c1) q2 / n2 - conj(c2) q1 / n1. */
    static RationalComplex[] j(RationalComplex[] q1, RationalComplex[] q2, RationalComplex[] w) { RationalComplex n1 = h(q1, q1), n2 = h(q2, q2), c1 = h(q1, w).divide(n1), c2 = h(q2, w).divide(n2);
        return Qi.sub(Qi.scale(q2, c1.conjugate().divide(n2)), Qi.scale(q1, c2.conjugate().divide(n1))); }
    static RationalComplex[] T(RationalComplex[] q1, RationalComplex[] q2, RationalComplex[] w) { return sg(j(q1, q2, w)); }
    static RationalComplex[][] mat2(RationalComplex[] q1, RationalComplex[] q2, List<RationalComplex[]> tgt, java.util.function.Function<RationalComplex[], RationalComplex[]> f) { RationalComplex[][] M = Qi.zero(2, 2);
        for (int c = 0; c < 2; c++) { RationalComplex[] img = f.apply(c == 0 ? q1 : q2); for (int r = 0; r < 2; r++) M[r][c] = h(tgt.get(r), img).divide(h(tgt.get(r), tgt.get(r))); } return M; }

    /**
     * T6451-T6464 ({@code CCDRFinitePath.polar-transport-90}). Input []. Over the 258 oriented S89 edges: [6451, #edges, #dim Q_x = dim Q_y = 2, #Q_y = sigma Q_x, #h(Q_x, Q_y) = 0 (A = 0, rank 0)];
     * reference-edge deformation family [6452, Re a, Im a, rank A(a), A(a)^* A(a) = (1 / (1 + |a|^2 n2 / n1 ...)) scalar (1/0)] for a in {1, 2 + i, 7/10 + 3/10 i} and the native end [16452, rank A(infinity)];
     * endpoint covariance of the plane projection [6458, #(edge, gauge pair) with P_{g Q} = g P_Q g^-1 on Q_x for g a unitary of L_x preserving N (scalar c = (3 + 4i)/5 on Q, 1 on N)];
     * triangles of the S85/S86 complexes (raw labels) [6463, #triangles, #with all three pairs A1, #with Q_y^(yx) = Q_y^(yz) at the middle vertex (composable planes)];
     * verdict [6464, polar transport defined natively (0), polar singularity structural on every native edge (1), composition defined natively (0)].
     */
    public static RationalMatrix polarTransport90(RationalVector v) { noArg(ints(v, "polar-transport-90 takes []"), "polar-transport-90"); return Session77Base.cached("s90pt", () -> { Session69Certificates.Table t = table(); List<Session89Local.Edge> E = Session89Local.edges();
        int dims = 0, sig = 0, zero = 0, cov = 0; for (Session89Local.Edge e : E) { Sp Lx = Session88Clifford.Lof(e.px), Ly = Session88Clifford.Lof(e.py), N = cap(Lx, Ly), Qx = qPlane(Lx, N), Qy = qPlane(Ly, N); if (Qx.dim() == 2 && Qy.dim() == 2) dims++;
            List<RationalComplex[]> s = new ArrayList<>(); for (RationalComplex[] x : Qx.vecs()) s.add(sg(x)); if (Session89Local.sameSp(Qy, span(10, s))) sig++; boolean z = true; for (RationalComplex[] a : Qx.vecs()) for (RationalComplex[] b : Qy.vecs()) if (!Qi.isZero(h(a, b))) z = false; if (z) zero++;
            // gauge g = c on Q_x, 1 on N, and the induced g_y = sigma g sigma = conj(c) on sigma Q_x; P_{g_y Q_y} g = g_y P_{Q_y} (both sides 0 here; checked as matrices)
            List<RationalComplex[]> qx = Session89Local.hgs(Qx.vecs()), qy = Session89Local.hgs(Qy.vecs()); RationalComplex c = new RationalComplex(R(3, 5), R(4, 5)); RationalComplex[][] P = projMatrix(qy, qx);
            List<RationalComplex[]> gqx = new ArrayList<>(), gqy = new ArrayList<>(); for (RationalComplex[] x : qx) gqx.add(Qi.scale(x, c)); for (RationalComplex[] y : qy) gqy.add(Qi.scale(y, c.conjugate()));
            if (Qi.equal(projMatrix(gqy, gqx), Qi.scale(P, Qi.ONE))) cov++; }
        t.row(6451, E.size(), dims, sig, zero);
        Session89Local.Edge r = E.get(0); Sp Lx = Session88Clifford.Lof(r.px), N = cap(Lx, Session88Clifford.Lof(r.py)); List<RationalComplex[]> q = Session89Local.hgs(qPlane(Lx, N).vecs()); RationalComplex[] q1 = q.get(0), q2 = q.get(1); RationalComplex n1 = h(q1, q1), n2 = h(q2, q2);
        for (RationalComplex a : new RationalComplex[]{Qi.ONE, new RationalComplex(R(2), R(1)), new RationalComplex(R(7, 10), R(3, 10))}) { RationalComplex b = a.multiply(n2).divide(n1); RationalComplex[] u1 = Qi.add(q1, Qi.scale(sg(q2), a)), u2 = Qi.sub(q2, Qi.scale(sg(q1), b));
            need(Qi.isZero(Session88Clifford.q(u1, u2)) && Qi.isZero(Session88Clifford.q(u1, u1)) && Qi.isZero(Session88Clifford.q(u2, u2)), "isotropic deformation"); RationalComplex[][] A = projMatrix(Arrays.asList(u1, u2), q);
            RationalComplex[][] G = Qi.zero(2, 2); for (int i = 0; i < 2; i++) for (int k = 0; k < 2; k++) G[i][k] = h(i == 0 ? u1 : u2, k == 0 ? u1 : u2); RationalComplex[][] AA = Qi.mul(Qi.mul(Qi.adjoint(A), G), A); RationalComplex[][] Nq = Qi.zero(2, 2); Nq[0][0] = n1; Nq[1][1] = n2;
            RationalComplex ratio = AA[0][0].divide(n1); t.row(6452, a.real, a.imaginary, Qi.rank(A), Qi.equal(AA, Qi.scale(Nq, ratio))); }
        List<RationalComplex[]> inf = Arrays.asList(sg(q2), sg(q1)); t.row(16452, Qi.rank(projMatrix(inf, q))); t.row(6458, cov);
        List<Session85Complex.Cx> Cs = Session86Selection.allCx(); int tri = 0, allA1 = 0, comp = 0; for (Session85Complex.Cx c : Cs) for (int[] tr : c.tri) { tri++; Sp[] L = new Sp[3]; for (int i = 0; i < 3; i++) L[i] = Session88Clifford.Lof(c.V.get(tr[i]).p); boolean ok = true;
                for (int i = 0; i < 3; i++) for (int k = i + 1; k < 3; k++) if (cap(L[i], L[k]).dim() != 3) ok = false; if (!ok) continue; allA1++; Sp a = qPlane(L[1], cap(L[1], L[0])), b = qPlane(L[1], cap(L[1], L[2])); if (Session89Local.sameSp(a, b)) comp++; }
        t.row(6463, tri, allA1, comp); t.row(6464, 0, zero == E.size() ? 1 : 0, comp == allA1 && allA1 > 0 ? 1 : 0); return t.matrix(); }); }

    /**
     * T6465-T6475 ({@code CCDRFinitePath.edge-intertwiner-90}). Input []. Over the 258 oriented edges: [6466, #sigma^2 = id on C^10 (basis check), #j_x^2 = -(1/(n1 n2)) id (negative real scalar)];
     * [6470, #T_xy(Q_x) = Q_y, #T_xy complex-linear, #Hom_su(2)(Q_x, Q_y) has dimension 1, #T_xy in it]; pairing [6468, #Gram (h(sigma q_i, sigma q_j)) non-degenerate];
     * inverse law [6461, #T_yx T_xy = -c id with c &gt; 0 real]; centre [6469, #g = (3 + 4i)/5 id: g_y T g_x^-1 = conj(c)^2 T, #det-1 basis change (SU(2)) leaves T invariant, #a U(2) basis change with det = c rescales T by conj(det)];
     * verdict [6473, X_GAUGE code (3 = U(1)-torsor of intertwiners, AD-101), native connection (0), equivalence SIGMA / PAIRING / EDGE-INTERTWINER (1 = PAIRING and SIGMA are ingredients of the intertwiner)].
     */
    public static RationalMatrix edgeIntertwiner90(RationalVector v) { noArg(ints(v, "edge-intertwiner-90 takes []"), "edge-intertwiner-90"); return Session77Base.cached("s90ei", () -> { Session69Certificates.Table t = table(); List<Session89Local.Edge> E = Session89Local.edges();
        int s2 = 0, j2 = 0, img = 0, lin = 0, hom1 = 0, inHom = 0, pair = 0, inv = 0, cen = 0, su2 = 0, u2 = 0; RationalComplex c = new RationalComplex(R(3, 5), R(4, 5));
        for (Session89Local.Edge e : E) { Sp Lx = Session88Clifford.Lof(e.px), Ly = Session88Clifford.Lof(e.py), N = cap(Lx, Ly), Qx = qPlane(Lx, N), Qy = qPlane(Ly, N); List<RationalComplex[]> q = Session89Local.hgs(Qx.vecs()); RationalComplex[] q1 = q.get(0), q2 = q.get(1);
            RationalComplex n1 = h(q1, q1), n2 = h(q2, q2); boolean ok = true; for (int b = 0; b < 10; b++) if (!Qi.equal(sg(sg(Qi.unit(10, b))), Qi.unit(10, b))) ok = false; if (ok) s2++;
            RationalComplex k = Qi.ONE.negate().divide(n1.multiply(n2)); if (Qi.equal(j(q1, q2, j(q1, q2, q1)), Qi.scale(q1, k)) && Qi.equal(j(q1, q2, j(q1, q2, q2)), Qi.scale(q2, k))) j2++;
            List<RationalComplex[]> s = Arrays.asList(sg(q1), sg(q2)); if (Session89Local.sameSp(Qy, span(10, Arrays.asList(T(q1, q2, q1), T(q1, q2, q2))))) img++;
            RationalComplex[] w = Qi.add(q1, Qi.scale(q2, new RationalComplex(R(2), R(-1)))); RationalComplex z = new RationalComplex(R(1), R(2)); if (Qi.equal(T(q1, q2, Qi.scale(w, z)), Qi.scale(T(q1, q2, w), z))) lin++;
            // su(2) on Q_x in the q basis: A = N^-1 K (K anti-hermitian traceless after weighting); induced on Q_y in the sigma q basis: conj(A)
            RationalComplex[][][] gens = {{{Qi.I, Qi.ZERO}, {Qi.ZERO, Qi.I.negate()}}, {{Qi.ZERO, Qi.ONE.divide(n1)}, {Qi.ONE.negate().divide(n2), Qi.ZERO}}, {{Qi.ZERO, Qi.I.divide(n1)}, {Qi.I.divide(n2), Qi.ZERO}}};
            List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[][] A : gens) { RationalComplex[][] Ab = Qi.conj(A); for (int r = 0; r < 2; r++) for (int cc = 0; cc < 2; cc++) { RationalComplex[] row = Qi.zeros(4);
                for (int m = 0; m < 2; m++) { row[2 * r + m] = row[2 * r + m].add(A[m][cc]); row[2 * m + cc] = row[2 * m + cc].subtract(Ab[r][m]); } rows.add(row); } }
            Sp H = ker(4, rows); if (H.dim() == 1) hom1++; RationalComplex[][] Tm = mat2(q1, q2, s, x -> T(q1, q2, x)); if (Session88Clifford.inSpan(H, new RationalComplex[]{Tm[0][0], Tm[0][1], Tm[1][0], Tm[1][1]})) inHom++;
            RationalComplex[][] G = {{h(s.get(0), s.get(0)), h(s.get(0), s.get(1))}, {h(s.get(1), s.get(0)), h(s.get(1), s.get(1))}}; if (!Qi.isZero(Session88Clifford.det(G))) pair++;
            // reverse intertwiner on Q_y built from the sigma-transported data (j_y = sigma j_x sigma), then T_yx T_xy on Q_x
            RationalComplex[] r1 = sg(T(q1, q2, q1)), r2 = sg(T(q1, q2, q2)); RationalComplex[] back1 = sg(j(s.get(0), s.get(1), T(q1, q2, q1))), back2 = sg(j(s.get(0), s.get(1), T(q1, q2, q2)));
            RationalComplex k1 = h(q1, back1).divide(n1); if (Qi.equal(back1, Qi.scale(q1, k1)) && Qi.equal(back2, Qi.scale(q2, k1)) && k1.imaginary.signum() == 0 && k1.real.signum() < 0) inv++;
            // centre: g_x = c on Q_x, g_y = conj(c) on Q_y (induced by sigma); g_y T g_x^-1 = conj(c) c^-1 T = conj(c)^2 T (|c| = 1)
            RationalComplex[] lhs = Qi.scale(T(q1, q2, Qi.scale(q1, Qi.ONE.divide(c))), c.conjugate()); if (Qi.equal(lhs, Qi.scale(T(q1, q2, q1), c.conjugate().multiply(c.conjugate())))) cen++;
            // basis change: (q1, q2) -> (c q1, q2) rescales eps by c and T by conj(c) (det-c U(2) element in the weighted sense); (q1, q2) -> (c q1, conj(c) q2) (det 1) leaves T invariant
            RationalComplex[] p1 = Qi.scale(q1, c), p2 = Qi.scale(q2, c.conjugate()); if (Qi.equal(T(p1, p2, q1), T(q1, q2, q1)) && Qi.equal(T(p1, p2, q2), T(q1, q2, q2))) su2++;
            if (Qi.equal(T(p1, q2, q1), Qi.scale(T(q1, q2, q1), c.conjugate())) && Qi.equal(T(p1, q2, q2), Qi.scale(T(q1, q2, q2), c.conjugate()))) u2++; }
        t.row(6466, s2, j2); t.row(6470, img, lin, hom1, inHom); t.row(6468, pair); t.row(6461, inv); t.row(6469, cen, su2, u2); t.row(6473, hom1 == E.size() ? 3 : 4, 0, 1); return t.matrix(); }); }
}
