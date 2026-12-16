package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 74 Block C (T3681-T3710): pure-spinor cone, line criterion, point + line stabilisers, linear subspaces of the cone, and the pre-registered
 * line-in-cone selections PR-P7-LIN / PR-P9-LIN / PR-P8-LIN (principle files in docs/audit/evidence/session74/preregistration, ancestor commit 5f3898e).
 * <p>Native data only: the vector bilinear q(x, y)_r = Phi(x, y, u_r) is read off the so(10)-invariant trilinear Phi (Session73Pairs.phiTensor); the Jordan
 * rank of x is read off the quadratic operator Q_x : y -&gt; {x y x} (dimension of its image). Nothing here contains SM target data.
 */
public final class Session74Cone {
    private Session74Cone() {}
    static Rational R(long v) { return Rational.of(v); }
    static Rational R(long a, long b) { return Rational.of(a, b); }
    static RationalComplex C(long v) { return Qi.of(Rational.of(v)); }
    private static final Map<String, RationalMatrix> CACHE = new HashMap<>();
    static synchronized RationalMatrix cached(String key, java.util.function.Supplier<RationalMatrix> f) { RationalMatrix m = CACHE.get(key); if (m == null) { m = f.get(); CACHE.put(key, m); } return m; }
    static Session73Pairs.Frame F() { return Session73Pairs.frame(); }

    // ------------------------------------------------------------------------------------------------ primitives
    /** q(x, y) in C^10: q_r = sum_ij x_i y_j Phi[i][j][r] (symmetric). */
    static RationalComplex[] q(RationalComplex[] x, RationalComplex[] y) { RationalComplex[][][] t = Session73Pairs.phiTensor(); RationalComplex[] o = Qi.zeros(10);
        for (int i = 0; i < 16; i++) { if (Qi.isZero(x[i])) continue; for (int j = 0; j < 16; j++) { if (Qi.isZero(y[j])) continue; RationalComplex c = x[i].multiply(y[j]); for (int r = 0; r < 10; r++) if (!Qi.isZero(t[i][j][r])) o[r] = o[r].add(c.multiply(t[i][j][r])); } } return o; }
    static RationalComplex[] q(RationalComplex[] x) { return q(x, x); }
    static boolean pure(RationalComplex[] x) { return !Qi.isZero(x) && Qi.isZero(q(x)); }
    /** Matrix (10 x 16) of z -&gt; q(x, z). */
    static RationalComplex[][] qMap(RationalComplex[] x) { RationalComplex[][] M = Qi.zero(10, 16); for (int j = 0; j < 16; j++) { RationalComplex[] c = q(x, Qi.unit(16, j)); for (int r = 0; r < 10; r++) M[r][j] = c[r]; } return M; }
    /** Dimension of the image of the Jordan quadratic operator Q_x (y -&gt; {x y x}); 1 iff x has Jordan rank one (image = C x). */
    static int qRank(RationalComplex[] x) { JordanPairStructure p = F().p; List<RationalComplex[]> cols = new ArrayList<>(); for (int i = 0; i < 16; i++) cols.add(p.herm(x, Qi.unit(16, i), x)); return Qi.rank(Qi.columns(cols, 16)); }
    static boolean jordanRankOne(RationalComplex[] x) { if (qRank(x) != 1) return false; JordanPairStructure p = F().p; for (int i = 0; i < 16; i++) { RationalComplex[] y = p.herm(x, Qi.unit(16, i), x); if (!Qi.isZero(y) && Qi.rank(Qi.columns(Arrays.asList(x, y), 16)) != 1) return false; } return true; }
    static List<RationalComplex[]> basisOf(RationalComplex[][] P) { return Qi.image(P); }
    /** Peirce components of y relative to e1. */
    static RationalComplex[][] peirce(RationalComplex[] y) { return Session73Pairs.peirce(y); }

    /** The pre-registered label alphabet of PR-P7-LIN (candidates; rank-one members are filtered by the native Jordan rank). */
    static List<RationalComplex[]> alphabetCandidates() { Session73Pairs.Frame f = F(); RationalComplex[] v = Session73Pairs.vCorner(), w = Session73Pairs.wCorner();
        return Arrays.asList(f.e1, f.e2, f.f1, v, w, Qi.add(f.e1, f.e2), Qi.add(f.e1, v), Qi.add(f.e1, f.f1), Qi.add(f.e2, v)); }
    static final String[] ALPHA_NAMES = {"e1", "e2", "f1", "v", "w", "e1+e2", "e1+v", "e1+f1", "e2+v"};
    static List<Integer> alphabetRankOne() { List<Integer> o = new ArrayList<>(); List<RationalComplex[]> c = alphabetCandidates(); for (int i = 0; i < c.size(); i++) if (jordanRankOne(c.get(i))) o.add(i); return o; }

    // ------------------------------------------------------------------------------------------------ T3681, T3682, T3694
    /**
     * T3681, T3682, T3694 ({@code CCDRFinitePath.pure-spinor-cone-74}). Input [mode] (0). Rows:
     * <pre>
     * 3681: [rank of q(e1, .) on W, rank on V2 + V1 (0 expected for the line criterion), rank on V0, dim_C span{X e1 : X in k} (complex orbit tangent),
     *        16 - rank dq_{e1} (affine cone dimension at e1 via the Jacobian of q), #test vectors, #test vectors where (Jordan rank one) == (q(x) = 0), flag(all agree),
     *        dim_C span q(V1, V1), complex commutant dimension of stab_k(e1) on V1 (1 = irreducible)]
     * 3682: [#test directions y, #directions where (q(e1 + t y) = 0 for all t) == (y0 = 0 and q(y1) = 0), flag(all agree), flag(q(e1, V2+V1) = 0), flag(q(e1, .) injective on V0),
     *        flag(f1 pure), flag(f1 in V0(e1)), Jordan qRank(e1 + f1) (orthogonal sum), flag(q(e1 + f1) != 0), qRank(e2 + v) , flag(e2 + v pure)]
     * 3694: [dim T_{e1} cone = 11, #tangent test directions y1 in V1, #decomposable (q(y1) = 0), qRank of e1 + y1 for the non-decomposable test direction, flag(non-decomposable tangent direction leaves the cone at second order)]
     * </pre>
     */
    public static RationalMatrix pureSpinorCone74(RationalVector v) {
        return cached("cone", () -> {
            Session73Pairs.Frame f = F(); RationalComplex[] e1 = f.e1; BiCayleyStandardModelChain c = f.c; Session69Certificates.Table t = new Session69Certificates.Table();
            RationalComplex[][] M = qMap(e1); int rW = Qi.rank(M);
            int r21 = Qi.rank(Qi.mul(M, Qi.add(c.peirce1.p1, c.peirce1.pHalf))), r0 = Qi.rank(Qi.mul(M, c.peirce1.p0));
            List<RationalComplex[]> orb = new ArrayList<>(); for (RationalComplex[][] X : c.k) orb.add(Qi.apply(X, e1)); int orbit = Qi.rank(Qi.columns(orb, 16));
            int cone = 16 - Qi.rank(Qi.scale(M, Qi.of(R(2))));
            List<RationalComplex[]> tests = testVectors(); int agree = 0; for (RationalComplex[] x : tests) if (jordanRankOne(x) == pure(x)) agree++;
            List<RationalComplex[]> V1 = basisOf(c.peirce1.pHalf); List<RationalComplex[]> qs = new ArrayList<>(); for (int i = 0; i < V1.size(); i++) for (int j = i; j < V1.size(); j++) qs.add(q(V1.get(i), V1.get(j)));
            int qspan = Qi.rank(Qi.columns(qs, 10)); int comm = commutantDim(Session71Lie.vectorStabiliser(c.k, e1), V1);
            t.row(3681, rW, r21, r0, orbit, cone, tests.size(), agree, agree == tests.size(), qspan, comm);
            List<RationalComplex[]> dirs = testVectors(); int ok = 0; for (RationalComplex[] y : dirs) { RationalComplex[][] pc = peirce(y); boolean actual = Qi.isZero(q(e1, y)) && Qi.isZero(q(y)); boolean pred = Qi.isZero(pc[2]) && Qi.isZero(q(pc[1])); if (actual == pred) ok++; }
            RationalComplex[] ef = Qi.add(e1, f.f1), vv = Session73Pairs.vCorner(), ev = Qi.add(f.e2, vv);
            t.row(3682, dirs.size(), ok, ok == dirs.size(), r21 == 0, r0 == 5, pure(f.f1), Qi.equal(Qi.apply(c.peirce1.p0, f.f1), f.f1), qRank(ef), !Qi.isZero(q(ef)), qRank(ev), pure(ev));
            int dec = 0; RationalComplex[] nd = null; for (RationalComplex[] y : V1) { if (Qi.isZero(q(y))) dec++; }
            for (int i = 0; i < V1.size() && nd == null; i++) for (int j = i + 1; j < V1.size() && nd == null; j++) { RationalComplex[] y = Qi.add(V1.get(i), V1.get(j)); if (!Qi.isZero(q(y))) nd = y; }
            int qr = nd == null ? -1 : qRank(Qi.add(e1, nd)); t.row(3694, 11, V1.size(), dec, qr, nd != null && !pure(Qi.add(e1, nd)));
            return t.matrix(); });
    }
    /** Deterministic test set: the alphabet, the V1 basis, pairwise sums / i-sums of alphabet and basis vectors (exact rational complex vectors). */
    static List<RationalComplex[]> testVectors() { List<RationalComplex[]> base = new ArrayList<>(alphabetCandidates()); base.addAll(basisOf(F().c.peirce1.pHalf)); base.addAll(basisOf(F().c.peirce1.p0));
        List<RationalComplex[]> o = new ArrayList<>(base); for (int i = 0; i < base.size(); i++) for (int j = i + 1; j < base.size(); j += 3) { o.add(Qi.add(base.get(i), base.get(j))); o.add(Qi.add(base.get(i), Qi.scale(base.get(j), Qi.I))); } return o; }
    /** Complex dimension of the commutant of the operators restricted to the invariant subspace V (realified linear solve). */
    static int commutantDim(List<RationalComplex[][]> ops, List<RationalComplex[]> V) { int d = V.size(); List<RationalComplex[][]> res = new ArrayList<>(); for (RationalComplex[][] X : ops) res.add(Session74BlockB.restrict(X, V));
        // unknown A (d x d complex) -> realified 2 d^2 unknowns; equations [X, A] = 0
        int n = 2 * d * d; List<Rational[]> eq = new ArrayList<>();
        for (RationalComplex[][] X : res) for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) { Rational[] re = new Rational[n], im = new Rational[n]; Arrays.fill(re, Rational.ZERO); Arrays.fill(im, Rational.ZERO);
            // (XA - AX)_ij = sum_k X_ik A_kj - A_ik X_kj
            for (int k = 0; k < d; k++) { addC(re, im, X[i][k], k, j, d, 1); addC(re, im, X[k][j], i, k, d, -1); } eq.add(re); eq.add(im); }
        return (n - RationalEchelon.rank(eq, n)) / 2; }
    private static void addC(Rational[] re, Rational[] im, RationalComplex x, int a, int b, int d, int s) { if (Qi.isZero(x)) return; int ix = 2 * (a * d + b); Rational xr = x.real.multiply(R(s)), xi = x.imaginary.multiply(R(s));
        // x * (ar + i ai) = (xr ar - xi ai) + i (xr ai + xi ar)
        re[ix] = re[ix].add(xr); re[ix + 1] = re[ix + 1].subtract(xi); im[ix] = im[ix].add(xi); im[ix + 1] = im[ix + 1].add(xr); }

    // ------------------------------------------------------------------------------------------------ T3683, T3684, T3686
    /** Decomposable directions found in V1 (pure members of the V1 basis and of pairwise sums), for the Grassmannian orbit test. */
    static List<RationalComplex[]> decomposables() { List<RationalComplex[]> V1 = basisOf(F().c.peirce1.pHalf), o = new ArrayList<>(); o.add(F().e2);
        for (RationalComplex[] y : V1) if (Qi.isZero(q(y))) o.add(y); for (int i = 0; i < V1.size(); i++) for (int j = i + 1; j < V1.size(); j++) { RationalComplex[] y = Qi.add(V1.get(i), V1.get(j)); if (Qi.isZero(q(y))) o.add(y); } return o; }
    /**
     * T3683, T3684, T3686 ({@code CCDRFinitePath.point-line-stabiliser-74}). Input [convention 0..9]. Stabilisers in the existing k action (46) of the point-plus-line
     * datum (e1, e2) with e2 a decomposable V1 direction (pure, e1 + t e2 pure for all t). Conventions:
     * 0 projective point [e1]; 1 exact e1; 2 exact e1 + projective [e2]; 3 exact e1 + exact e2; 4 projective [e1] + projective [e2]; 5 projective line P(span(e1, e2)) (subspace);
     * 6 flag [e1] in span(e1, e2); 7 exact e1 + subspace span(e1, e2); 8 so(10) part only, exact e1 + exact e2; 9 so(10) part, exact e1 + projective [e2]. Rows:
     * <pre>
     * 3684: [convention, real dim of the stabiliser, dim of its intersection with g'' (existing chain, 12), flag(equal to g''), dim of the derived algebra (semisimple part), centre dim]
     * 3683 (convention 1 only): [#decomposable test directions, orbit dimension of stab_k(e1) at each (all equal?), real cone dimension of decomposables in V1 (2 x (10 - rank of the Jacobian of q|V1)), flag(orbit + scale = cone: transitive on rays), rank of the Jacobian of q|V1 at e2]
     * </pre>
     */
    public static RationalMatrix pointLineStabiliser74(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [convention 0..9]"); if (a[0] < 0 || a[0] > 9) throw MathFailure.invalid("convention 0..9");
        return cached("pls" + a[0], () -> {
            Session73Pairs.Frame f = F(); BiCayleyStandardModelChain c = f.c; List<RationalComplex[][]> k = c.k, so10 = f.h.so10; RationalComplex[] e1 = f.e1, e2 = f.e2; List<RationalComplex[]> pl = Arrays.asList(e1, e2);
            List<RationalComplex[][]> s;
            switch (a[0]) { case 0: s = Session71Lie.lineStabiliser(k, e1); break; case 1: s = Session71Lie.vectorStabiliser(k, e1); break;
                case 2: s = Session71Lie.lineStabiliser(Session71Lie.vectorStabiliser(k, e1), e2); break; case 3: s = Session73Selection.stab(k, e1, e2); break;
                case 4: s = Session71Lie.lineStabiliser(Session71Lie.lineStabiliser(k, e1), e2); break; case 5: s = Session71Lie.subspaceStabiliser(k, pl); break;
                case 6: s = Session71Lie.subspaceStabiliser(Session71Lie.lineStabiliser(k, e1), pl); break; case 7: s = Session71Lie.subspaceStabiliser(Session71Lie.vectorStabiliser(k, e1), pl); break;
                case 8: s = Session73Selection.stab(so10, e1, e2); break; default: s = Session71Lie.lineStabiliser(Session71Lie.vectorStabiliser(so10, e1), e2); }
            int dim = BiCayleyStandardModelChain.realRank(s), inter = Session71Lie.intersectionDim(s, c.gDoublePrime); boolean eq = inter == dim && dim == c.gDoublePrime.size();
            List<RationalComplex[][]> der = new ArrayList<>(); for (int i = 0; i < s.size(); i++) for (int j = i + 1; j < s.size(); j++) der.add(Qi.commutator(s.get(i), s.get(j))); int dd = der.isEmpty() ? 0 : BiCayleyStandardModelChain.realRank(der);
            int centre = centreDim(s);
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(3684, a[0], dim, inter, eq, dd, centre);
            if (a[0] == 1) { List<RationalComplex[]> dec = decomposables(); int minO = Integer.MAX_VALUE, maxO = -1;
                for (RationalComplex[] y : dec) { int o = dim - BiCayleyStandardModelChain.realRank(Session71Lie.vectorStabiliser(s, y)); minO = Math.min(minO, o); maxO = Math.max(maxO, o); }
                List<RationalComplex[]> V1 = basisOf(c.peirce1.pHalf); RationalComplex[][] J = Qi.zero(10, V1.size()); for (int j = 0; j < V1.size(); j++) { RationalComplex[] cc = q(e2, V1.get(j)); for (int r = 0; r < 10; r++) J[r][j] = cc[r]; }
                int rj = Qi.rank(J); int coneReal = 2 * (V1.size() - rj); t.row(3683, dec.size(), minO == maxO ? minO : -1, coneReal, minO == maxO && minO + 1 == coneReal, rj); }
            return t.matrix(); });
    }
    static int centreDim(List<RationalComplex[][]> s) { List<Rational[]> ker = Session71Lie.realKernel(s, x -> { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[][] y : s) for (RationalComplex[] r : Qi.commutator(x, y)) o.addAll(Arrays.asList(r)); return o.toArray(new RationalComplex[0]); }); return ker.size(); }

    // ------------------------------------------------------------------------------------------------ T3685
    /** Greedy maximal q-isotropic subspaces U of V1 through a seed (all pairs q(u, u') = 0). */
    static List<RationalComplex[]> greedyIsotropic(List<RationalComplex[]> seed, List<RationalComplex[]> cand) { List<RationalComplex[]> U = new ArrayList<>(seed);
        for (RationalComplex[] y : cand) { if (!Qi.isZero(q(y))) continue; boolean ok = true; for (RationalComplex[] u : U) if (!Qi.isZero(q(u, y))) { ok = false; break; }
            if (!ok) continue; List<RationalComplex[]> W = new ArrayList<>(U); W.add(y); if (Qi.rank(Qi.columns(W, 16)) > U.size()) U.add(y); } return U; }
    /** Linear closure L(U) = {z in W : q(z, u) = 0 for all u in U}. */
    static int linearClosureDim(List<RationalComplex[]> U) { List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[] u : U) { RationalComplex[][] M = qMap(u); rows.addAll(Arrays.asList(M)); } return 16 - Qi.rank(rows.toArray(new RationalComplex[0][])); }
    /**
     * T3685, T3686 ({@code CCDRFinitePath.cone-planes-74}). Input [seed order 0..3]. Linear subspaces of the pure-spinor cone through e1: Ce1 + U with U q-isotropic in V1
     * (by the line criterion every linear space through e1 inside the cone has this form). Rows:
     * <pre>
     * 3685: [seed order, dim U found (greedy maximal), projective dim of Ce1 + U, dim of the linear closure L(Ce1 + U) in W, flag(L = Ce1 + U: linearly maximal), dim k-stabiliser of the subspace Ce1 + U,
     *        dim of its intersection with g'', flag(every vector of a basis-sum test set of Ce1 + U is pure)]
     * </pre>
     */
    public static RationalMatrix conePlanes74(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [seed order 0..3]"); if (a[0] < 0 || a[0] > 3) throw MathFailure.invalid("seed order 0..3");
        return cached("planes" + a[0], () -> {
            Session73Pairs.Frame f = F(); List<RationalComplex[]> dec = decomposables(); List<RationalComplex[]> cand = new ArrayList<>(dec);
            if (a[0] == 1) Collections.reverse(cand); if (a[0] == 2) Collections.rotate(cand, cand.size() / 3); if (a[0] == 3) { Collections.reverse(cand); Collections.rotate(cand, cand.size() / 2); }
            List<RationalComplex[]> U = greedyIsotropic(Collections.singletonList(f.e2), cand); List<RationalComplex[]> P = new ArrayList<>(); P.add(f.e1); P.addAll(U);
            int L = linearClosureDim(P); List<RationalComplex[][]> st = Session71Lie.subspaceStabiliser(f.c.k, P); int sd = BiCayleyStandardModelChain.realRank(st), inter = Session71Lie.intersectionDim(st, f.c.gDoublePrime);
            boolean allPure = true; for (int i = 0; i < P.size(); i++) for (int j = i; j < P.size(); j++) allPure &= pure(Qi.add(P.get(i), Qi.scale(P.get(j), Qi.of(1, 1))));
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(3685, a[0], U.size(), U.size(), L, L == P.size(), sd, inter, allPure);
            if (a[0] == 0) { // second family: isotropic 3-spaces U3 in V1 with L(Ce1 + U3) = Ce1 + U3 (linearly maximal, not inside a P^4)
                List<RationalComplex[]> ext = new ArrayList<>(dec); for (int i = 0; i < dec.size(); i++) for (int j = i + 1; j < dec.size(); j++) for (RationalComplex ph : new RationalComplex[]{Qi.ONE, Qi.I, Qi.ONE.negate()}) { RationalComplex[] y = Qi.add(dec.get(i), Qi.scale(dec.get(j), ph)); if (pure(y)) ext.add(y); }
                if (ext.size() > 60) ext = new ArrayList<>(ext.subList(0, 60)); List<RationalComplex[][]> maps = new ArrayList<>(); for (RationalComplex[] y : ext) maps.add(qMap(y)); RationalComplex[][] me1 = qMap(f.e1);
                int found = 0, tested = 0, sd3 = -1, in3 = -1; outer:
                for (int i = 0; i < ext.size(); i++) for (int j = i + 1; j < ext.size(); j++) { if (!Qi.isZero(Qi.apply(maps.get(i), ext.get(j)))) continue; for (int k = j + 1; k < ext.size(); k++) {
                    if (!Qi.isZero(Qi.apply(maps.get(i), ext.get(k))) || !Qi.isZero(Qi.apply(maps.get(j), ext.get(k)))) continue; List<RationalComplex[]> P3 = Arrays.asList(f.e1, ext.get(i), ext.get(j), ext.get(k)); if (Qi.rank(Qi.columns(P3, 16)) != 4) continue; tested++;
                    List<RationalComplex[]> rows = new ArrayList<>(Arrays.asList(me1)); rows.addAll(Arrays.asList(maps.get(i))); rows.addAll(Arrays.asList(maps.get(j))); rows.addAll(Arrays.asList(maps.get(k)));
                    if (16 - Qi.rank(rows.toArray(new RationalComplex[0][])) == 4) { found++; List<RationalComplex[][]> st3 = Session71Lie.subspaceStabiliser(f.c.k, P3); sd3 = BiCayleyStandardModelChain.realRank(st3); in3 = Session71Lie.intersectionDim(st3, f.c.gDoublePrime); break outer; } } }
                t.row(3685, 10, ext.size(), tested, found, sd3, in3); }
            return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------ relation classes
    /** Edge relation class of rank-one x, y: 0 identical, 1 colinear-decomposable (x + y pure), 2 orthogonal (Jordan-pair orthogonality D(x, y) = D(y, x) = 0), 3 other. */
    static int relClass(RationalComplex[] x, RationalComplex[] y) { if (Qi.rank(Qi.columns(Arrays.asList(x, y), 16)) == 1) return 0; if (pure(Qi.add(x, y))) return 1;
        JordanPairStructure p = F().p; if (Qi.isZero(p.hermD(x, y)) && Qi.isZero(p.hermD(y, x))) return 2; return 3; }
    /** Affine-Whitney + cone preservation on an edge: (1-s) x + s y pure for all s iff q(x, y) = 0 (given pure x, y). Checked directly at s = 1/2 and s = 1/3 (quadratic in s). */
    static boolean edgeCone(RationalComplex[] x, RationalComplex[] y) { RationalComplex[] m1 = Qi.add(Qi.scale(x, Qi.of(R(1, 2))), Qi.scale(y, Qi.of(R(1, 2)))), m2 = Qi.add(Qi.scale(x, Qi.of(R(2, 3))), Qi.scale(y, Qi.of(R(1, 3))));
        return Qi.isZero(q(m1)) && Qi.isZero(q(m2)); }
    /** Barycentric triangle cone preservation computed directly: q(a x + b y + c z) = 0 at the 6 points needed to determine the quadratic (not inferred from edges). */
    static boolean triangleCone(RationalComplex[] x, RationalComplex[] y, RationalComplex[] z) { long[][] pts = {{1, 1, 1}, {2, 1, 1}, {1, 2, 1}, {1, 1, 2}, {3, 1, 2}, {1, 3, 2}};
        for (long[] p : pts) { RationalComplex[] s = Qi.add(Qi.add(Qi.scale(x, C(p[0])), Qi.scale(y, C(p[1]))), Qi.scale(z, C(p[2]))); if (!Qi.isZero(q(s))) return false; } return pure(x) && pure(y) && pure(z); }

    /**
     * T3688, T3689, T3693, T3704 ({@code CCDRFinitePath.line-in-cone-p7-74}; PR-P7-LIN sha256 6b86938484a7..., ancestor 5f3898e). Input [T, L, rule]
     * (rule 0 = affine/Whitney without cone preservation (X22 only), 1 = affine/Whitney + X23b edges, 2 = orbit-path (geodesic-type) + X23b, 3 = affine + X23b on triangles (variant B)). Rows:
     * <pre>
     * 3688: [rule, #rank-one alphabet labels, #ordered label pairs admissible on an edge, admissible counts by class: identical, colinear-decomposable, orthogonal, other,
     *        flag(non-identical admissible relations = colinear-decomposable only), flag(constant configuration admissible)]
     * 3689 (rule 3): [#label triples, #admissible triangles (computed from the barycentric quadratic), #admissible with three distinct pairwise-colinear labels, #with an orthogonal pair, #triangles spanning a cone plane (rank 3)]
     * 3693: [T, L, rule, #vertices, #admissible assignments (exact count by transfer over slices), #non-constant admissible assignments, #orbits under the Z_L rotations (Burnside), #admissible with at least one colinear-decomposable edge]
     * </pre>
     */
    public static RationalMatrix lineInConeP774(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 3, "Supply [T, L, rule]"); if (a[0] < 2 || a[0] > 4 || a[1] < 2 || a[1] > 4 || a[2] < 0 || a[2] > 3) throw MathFailure.invalid("T, L in 2..4; rule 0..3");
        return cached("p7lin" + Arrays.toString(a), () -> {
            List<RationalComplex[]> cand = alphabetCandidates(); List<Integer> idx = alphabetRankOne(); int n = idx.size(); RationalComplex[][] A = new RationalComplex[n][]; for (int i = 0; i < n; i++) A[i] = cand.get(idx.get(i));
            boolean[][] ok = new boolean[n][n]; int[] byClass = new int[4]; int adm = 0; int[][] cls = new int[n][n];
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { cls[i][j] = relClass(A[i], A[j]); boolean e;
                switch (a[2]) { case 0: e = true; break; case 2: e = true; break; default: e = edgeCone(A[i], A[j]); }
                ok[i][j] = e; if (e) { adm++; byClass[cls[i][j]]++; } }
            Session69Certificates.Table t = new Session69Certificates.Table();
            t.row(3688, a[2], n, adm, byClass[0], byClass[1], byClass[2], byClass[3], byClass[2] == 0 && byClass[3] == 0 && byClass[1] > 0, ok[0][0]);
            boolean[][][] tri = null;
            if (a[2] == 3) { tri = new boolean[n][n][n]; int nt = 0, at = 0, distinctCol = 0, withOrth = 0, plane = 0;
                for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) for (int k = 0; k < n; k++) { nt++; boolean e = triangleCone(A[i], A[j], A[k]); tri[i][j][k] = e; if (!e) continue; at++;
                    if (cls[i][j] == 1 && cls[j][k] == 1 && cls[i][k] == 1) distinctCol++; if (cls[i][j] == 2 || cls[j][k] == 2 || cls[i][k] == 2) withOrth++; if (Qi.rank(Qi.columns(Arrays.asList(A[i], A[j], A[k]), 16)) == 3) plane++; }
                t.row(3689, nt, at, distinctCol, withOrth, plane); }
            long[] cnt = count(a[0], a[1], n, ok, tri, cls); t.row(3693, a[0], a[1], a[2], a[0] * a[1], cnt[0], cnt[0] - n, cnt[1], cnt[2]);
            return t.matrix(); });
    }
    /** Exact enumeration of assignments on the strip (DFS with edge / triangle checks; Z_L Burnside). Returns {count, orbits, #with a colinear edge}. */
    static long[] count(int T, int L, int n, boolean[][] ok, boolean[][][] tri, int[][] cls) {
        mathematics.jordan.Session74BlockB.Cx cx = Session74BlockB.strip(T, L); int V = T * L, E = cx.n[1]; int[][] ends = new int[E][2]; int[][] b1 = cx.bd.get(1);
        for (int e = 0; e < E; e++) for (int u = 0; u < V; u++) { if (b1[u][e] == -1) ends[e][0] = u; if (b1[u][e] == 1) ends[e][1] = u; }
        List<int[]> tris = new ArrayList<>(); int[][] b2 = cx.bd.get(2); for (int f = 0; f < cx.n[2]; f++) { Set<Integer> s = new TreeSet<>(); for (int e = 0; e < E; e++) if (b2[e][f] != 0) { s.add(ends[e][0]); s.add(ends[e][1]); } int[] tv = new int[3]; int p = 0; for (int x : s) tv[p++] = x; tris.add(tv); }
        long total = (long) Math.pow(n, V); boolean allOk = true; for (boolean[] r : ok) for (boolean x : r) allOk &= x;
        if (allOk && tri == null) { // every assignment admissible: Burnside over rotations x -> x + r
            long orb = 0; for (int r = 0; r < L; r++) { int g = gcd(r, L); orb += (long) Math.pow(n, T * g); } long col = -1; return new long[]{total, orb / L, col}; }
        int[] lab = new int[V]; long[] res = new long[3]; long[] fixed = new long[L]; dfs(0, V, n, lab, ok, tri, ends, tris, res, fixed, T, L, cls); long orb = 0; for (long x : fixed) orb += x; res[1] = orb / L; return res; }
    static int gcd(int a, int b) { return b == 0 ? a : gcd(b, a % b); }
    static void dfs(int pos, int V, int n, int[] lab, boolean[][] ok, boolean[][][] tri, int[][] ends, List<int[]> tris, long[] res, long[] fixed, int T, int L, int[][] cls) {
        if (pos == V) { res[0]++; boolean col = false; for (int[] e : ends) if (cls[lab[e[0]]][lab[e[1]]] == 1) col = true; if (col) res[2]++;
            for (int r = 0; r < L; r++) { boolean fx = true; for (int t = 0; t < T && fx; t++) for (int x = 0; x < L; x++) if (lab[t * L + x] != lab[t * L + Math.floorMod(x + r, L)]) { fx = false; break; } if (fx) fixed[r]++; } return; }
        for (int c = 0; c < n; c++) { lab[pos] = c; boolean good = true;
            for (int[] e : ends) { int u = e[0], w = e[1]; if (Math.max(u, w) != pos) continue; if (!ok[lab[u]][lab[w]]) { good = false; break; } }
            if (good && tri != null) for (int[] tv : tris) { if (tv[2] != pos) continue; if (!tri[lab[tv[0]]][lab[tv[1]]][lab[tv[2]]]) { good = false; break; } }
            if (good) dfs(pos + 1, V, n, lab, ok, tri, ends, tris, res, fixed, T, L, cls); } }

    /**
     * T3696, T3789 ({@code CCDRFinitePath.line-in-cone-p9-74}; PR-P9-LIN sha256 ecc42079a133..., ancestor 5f3898e). Input [N] (2..6). Complete enumeration of multisets of N frames from the
     * rank-one alphabet; CFS action S = sum_{i != j} L_ij with the Block B kernel. Rows:
     * <pre>
     * 3696: [N, #configurations, #minimisers, minimum S (exact), minimiser pair census: identical, colinear-decomposable, orthogonal, other, verdict code (1 line condition imposed, 2 orthogonal, 3 mixed, 4 identical only)]
     * </pre>
     */
    public static RationalMatrix lineInConeP974(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [N]"); if (a[0] < 2 || a[0] > 6) throw MathFailure.invalid("N in 2..6");
        return cached("p9lin" + a[0], () -> {
            List<RationalComplex[]> cand = alphabetCandidates(); List<Integer> idx = alphabetRankOne(); int n = idx.size(); RationalComplex[][] A = new RationalComplex[n][]; for (int i = 0; i < n; i++) A[i] = cand.get(idx.get(i));
            Rational[][] Lp = new Rational[n][n]; int[][] cls = new int[n][n]; Session73Pairs.Frame f = F(); List<RationalComplex[][]> Fo = new ArrayList<>(); List<List<RationalComplex[]>> S = new ArrayList<>();
            for (int i = 0; i < n; i++) { RationalComplex[][] D = f.p.hermD(A[i], A[i]); Fo.add(D); S.add(Qi.image(D)); }
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { cls[i][j] = relClass(A[i], A[j]); RationalComplex[][] Pij = Session74BlockB.kernelOp(Fo.get(j), S.get(j), S.get(i)), Pji = Session74BlockB.kernelOp(Fo.get(i), S.get(i), S.get(j));
                RationalComplex[][] M = Qi.mul(Pij, Pji); Rational ta = Qi.trace(M).real, ta2 = Qi.trace(Qi.mul(M, M)).real; Lp[i][j] = ta2.subtract(ta.multiply(ta).divide(R(2L * S.get(i).size()))); }
            List<int[]> configs = new ArrayList<>(); multisets(new int[a[0]], 0, 0, n, configs); Rational best = null; List<int[]> mins = new ArrayList<>();
            for (int[] c : configs) { Rational s = Rational.ZERO; for (int i = 0; i < c.length; i++) for (int j = 0; j < c.length; j++) if (i != j) s = s.add(Lp[c[i]][c[j]]);
                int cmp = best == null ? -1 : s.compareTo(best); if (cmp < 0) { best = s; mins.clear(); mins.add(c); } else if (cmp == 0) mins.add(c); }
            int[] census = new int[4]; for (int[] c : mins) for (int i = 0; i < c.length; i++) for (int j = i + 1; j < c.length; j++) census[cls[c[i]][c[j]]]++;
            int verdict = census[2] == 0 && census[3] == 0 ? (census[1] > 0 ? 1 : 4) : (census[0] == 0 && census[1] == 0 && census[3] == 0 ? 2 : 3);
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(3696, a[0], configs.size(), mins.size(), best, census[0], census[1], census[2], census[3], verdict); return t.matrix(); });
    }
    static void multisets(int[] cur, int pos, int start, int n, List<int[]> out) { if (pos == cur.length) { out.add(cur.clone()); return; } for (int c = start; c < n; c++) { cur[pos] = c; multisets(cur, pos + 1, c, n, out); } }

    /**
     * T3697, T3698 ({@code CCDRFinitePath.line-in-cone-p8-74}; PR-P8-LIN sha256 f0299d1b0d66..., ancestor 5f3898e). Input [poset code 1..6]. Rows:
     * <pre>
     * 3698: [poset code, #elements, #links, native order interpolation present (0: the P8 carrier defines none), substitute (NON-NATIVE) admissible labellings, #non-constant,
     *        #labellings with a colinear-decomposable link, #with an orthogonal link (0 under the substitute), #order automorphisms]
     * </pre>
     */
    public static RationalMatrix lineInConeP874(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [poset code 1..6]"); if (a[0] < 1 || a[0] > 6) throw MathFailure.invalid("poset code 1..6");
        return cached("p8lin" + a[0], () -> {
            int[][] rel = Session73Selection.poset(a[0]); int m = rel.length; Rational[][] link = Session69CausalJordanPaths.links(rel); List<int[]> links = new ArrayList<>();
            for (int i = 0; i < m; i++) for (int j = 0; j < m; j++) if (link[i][j].signum() != 0) links.add(new int[]{i, j});
            List<RationalComplex[]> cand = alphabetCandidates(); List<Integer> idx = alphabetRankOne(); int n = idx.size(); RationalComplex[][] A = new RationalComplex[n][]; for (int i = 0; i < n; i++) A[i] = cand.get(idx.get(i));
            boolean[][] ok = new boolean[n][n]; int[][] cls = new int[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { ok[i][j] = edgeCone(A[i], A[j]); cls[i][j] = relClass(A[i], A[j]); }
            long[] r = new long[4]; int[] lab = new int[m]; dfsPoset(0, m, n, lab, ok, cls, links, r);
            int aut = Session69CausalJordanPaths.orderAutomorphisms(rel).size();
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(3698, a[0], m, links.size(), 0, r[0], r[0] - n, r[1], r[2], aut); return t.matrix(); });
    }
    static void dfsPoset(int pos, int m, int n, int[] lab, boolean[][] ok, int[][] cls, List<int[]> links, long[] r) {
        if (pos == m) { r[0]++; boolean col = false, orth = false; for (int[] l : links) { int c = cls[lab[l[0]]][lab[l[1]]]; if (c == 1) col = true; if (c == 2) orth = true; } if (col) r[1]++; if (orth) r[2]++; return; }
        for (int c = 0; c < n; c++) { lab[pos] = c; boolean good = true; for (int[] l : links) { if (Math.max(l[0], l[1]) != pos) continue; if (!ok[lab[l[0]]][lab[l[1]]]) { good = false; break; } } if (good) dfsPoset(pos + 1, m, n, lab, ok, cls, links, r); } }

    // ------------------------------------------------------------------------------------------------ T3700, T3701
    /**
     * T3700, T3701 ({@code CCDRFinitePath.overlap-frustration-74}). Input [w sign (+1 | -1), tau (1 = tau_A, 2 = tau_B)]. Positive-overlap functional sum_edges w tau_A(x_i, x_j) on one triangle with labels from the
     * rank-one alphabet (tau_A = the Session 73 trace-form overlap, tau_A &gt;= 0, zero exactly on orthogonal pairs). Rows:
     * <pre>
     * 3701: [dim_C (V0(e1) cap V0(f1)) (third mutually orthogonal rank-one direction space), #rank-one alphabet labels z orthogonal to both e1 and f1, flag(three mutually orthogonal rank-one labels exist in the alphabet)]
     * 3700: [w, tau, #triangle labellings, minimum value, #minimisers, minimiser edge census: identical, colinear, orthogonal, other, flag(zero overlap feasible on the triangle),
     *        #ordered label pairs with tau = 0 by class: identical, colinear, orthogonal, other (the lemma needs tau = 0 exactly on orthogonal pairs)]
     * </pre>
     */
    public static RationalMatrix overlapFrustration74(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 2, "Supply [w sign, tau 1 (A) | 2 (B)]"); if ((a[0] != 1 && a[0] != -1) || a[1] < 1 || a[1] > 2) throw MathFailure.invalid("w sign +1 or -1; tau 1 or 2");
        return cached("ovl" + a[0] + "," + a[1], () -> {
            Session73Pairs.Frame f = F(); JordanTripleAnalysis.Peirce pf = JordanTripleAnalysis.peirce(f.p, f.f1); List<RationalComplex[]> V0e = basisOf(f.c.peirce1.p0);
            // V0(e1) cap V0(f1): kernel of (1 - P0(f1)) on V0(e1)
            RationalComplex[][] B = Qi.columns(V0e, 16); RationalComplex[][] M = Qi.mul(Qi.sub(Qi.identity(16), pf.p0), B); int inter = V0e.size() - Qi.rank(M);
            List<RationalComplex[]> cand = alphabetCandidates(); List<Integer> idx = alphabetRankOne(); int n = idx.size(); RationalComplex[][] A = new RationalComplex[n][]; for (int i = 0; i < n; i++) A[i] = cand.get(idx.get(i));
            int orth = 0; for (RationalComplex[] z : A) if (relClass(f.e1, z) == 2 && relClass(f.f1, z) == 2) orth++;
            boolean three = false; int[][] cls = new int[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) cls[i][j] = relClass(A[i], A[j]);
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) for (int k = 0; k < n; k++) if (cls[i][j] == 2 && cls[j][k] == 2 && cls[i][k] == 2) three = true;
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(3701, inter, orth, three);
            Rational best = null; List<int[]> mins = new ArrayList<>(); int tot = 0; boolean zero = false;
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) for (int k = 0; k < n; k++) { tot++; Rational s = tau(a[1], A[i], A[j]).add(tau(a[1], A[j], A[k])).add(tau(a[1], A[i], A[k])).multiply(R(a[0]));
                if (a[0] > 0 && s.signum() == 0) zero = true; int cmp = best == null ? -1 : s.compareTo(best); if (cmp < 0) { best = s; mins.clear(); mins.add(new int[]{i, j, k}); } else if (cmp == 0) mins.add(new int[]{i, j, k}); }
            int[] census = new int[4]; for (int[] c : mins) { census[cls[c[0]][c[1]]]++; census[cls[c[1]][c[2]]]++; census[cls[c[0]][c[2]]]++; }
            int zeroCls[] = new int[4]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (tau(a[1], A[i], A[j]).signum() == 0) zeroCls[cls[i][j]]++;
            t.row(3700, a[0], a[1], tot, best, mins.size(), census[0], census[1], census[2], census[3], zero, zeroCls[0], zeroCls[1], zeroCls[2], zeroCls[3]); return t.matrix(); });
    }
    static Rational tau(int which, RationalComplex[] x, RationalComplex[] y) { return which == 1 ? Session73Pairs.tauA(x, y) : Session73Pairs.tauB(x, y); }
}
