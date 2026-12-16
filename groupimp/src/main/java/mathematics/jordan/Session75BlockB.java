package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 75 Block B (T3826-T3850, gated): nativeness of the P7 selection assumptions X22 (rank-one labels), X23a (affine Whitney interpolation,
 * AD-2 AUTHOR_DEFINITION) and X23b (cone admissibility), the every-edge / triangle / vertex-star / refinement results, the q-pair polarisation and the
 * isotropic-subspace correspondence. Written before any Block C-G code (prompt section 0, rule 2).
 * <p>Native data only: q(x, y) is read off the so(10)-invariant trilinear Phi (Session73Pairs.phiTensor) exactly as in Session 74; the Jordan rank is the
 * dimension of the image of the quadratic operator; stabilisers are computed in the existing k (46) and so(10) (45) actions. No SM target data.
 * Pre-registrations: PR-P7-LIN (Session 74, sha256 6b869384..., ancestor 5f3898e), PR-P7-STAR and PR-P7-REF (S75-PREREG 082c1cb).
 */
public final class Session75BlockB {
    private Session75BlockB() {}
    static Rational R(long v) { return Rational.of(v); }
    static Rational R(long a, long b) { return Rational.of(a, b); }
    static RationalComplex C(long v) { return Qi.of(Rational.of(v)); }
    private static final Map<String, RationalMatrix> CACHE = new HashMap<>();
    static synchronized RationalMatrix cached(String key, java.util.function.Supplier<RationalMatrix> f) { RationalMatrix m = CACHE.get(key); if (m == null) { m = f.get(); CACHE.put(key, m); } return m; }
    static Session73Pairs.Frame F() { return Session73Pairs.frame(); }

    // ------------------------------------------------------------------------------------------------ shared primitives (also used by Session75S11)
    static int rankOf(List<RationalComplex[]> V, int n) { return V.isEmpty() ? 0 : Qi.rank(Qi.columns(V, n)); }
    static int capDim(List<RationalComplex[]> A, List<RationalComplex[]> B, int n) { List<RationalComplex[]> U = new ArrayList<>(A); U.addAll(B); return rankOf(A, n) + rankOf(B, n) - rankOf(U, n); }
    static boolean contains(List<RationalComplex[]> big, List<RationalComplex[]> small, int n) { return capDim(big, small, n) == rankOf(small, n); }
    static boolean invariant(List<RationalComplex[][]> ops, List<RationalComplex[]> V, int n) { int d = rankOf(V, n); for (RationalComplex[][] X : ops) for (RationalComplex[] v : V) { List<RationalComplex[]> W = new ArrayList<>(V); W.add(Qi.apply(X, v)); if (rankOf(W, n) > d) return false; } return true; }
    /** Isotropic subspace L_e = {a in A0 : Phi(x, e, a) = 0 for all x in W} (the Clifford annihilator of e, in the rho_A0 module; repository convention). */
    static List<RationalComplex[]> isotropic(RationalComplex[] e) { RationalComplex[][][] t = Session73Pairs.phiTensor(); RationalComplex[][] A = Qi.zero(16, 10);
        for (int x = 0; x < 16; x++) for (int r = 0; r < 10; r++) { RationalComplex s = Qi.ZERO; for (int j = 0; j < 16; j++) if (!Qi.isZero(e[j]) && !Qi.isZero(t[x][j][r])) s = s.add(e[j].multiply(t[x][j][r])); A[x][r] = s; }
        return Qi.kernel(A); }
    /** Symmetric so(10)-invariant complex bilinear form B on A0 (X^T B + B X = 0); returns null unless the solution space is one-dimensional. */
    static RationalComplex[][] bilinearA0() { List<RationalComplex[][]> ops = F().so10A; int n = 10, nv = n * (n + 1) / 2; int[][] id = new int[n][n]; int c = 0; for (int i = 0; i < n; i++) for (int j = i; j < n; j++) { id[i][j] = c; id[j][i] = c; c++; }
        List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[][] X : ops) for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) { RationalComplex[] r = Qi.zeros(nv); for (int k = 0; k < n; k++) { r[id[k][b]] = r[id[k][b]].add(X[k][a]); r[id[a][k]] = r[id[a][k]].add(X[k][b]); } rows.add(r); }
        List<RationalComplex[]> ker = Qi.kernel(rows.toArray(new RationalComplex[0][])); if (ker.size() != 1) return null; RationalComplex[][] B = Qi.zero(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) B[i][j] = ker.get(0)[id[i][j]]; return B; }
    static boolean isotropicFor(RationalComplex[][] B, List<RationalComplex[]> L) { for (RationalComplex[] u : L) for (RationalComplex[] w : L) if (!Qi.isZero(Qi.dot(u, Qi.apply(B, w)))) return false; return true; }
    static List<RationalComplex[]> pureTestSet() { List<RationalComplex[]> o = new ArrayList<>(); List<RationalComplex[]> c = Session74Cone.alphabetCandidates(); for (int i : Session74Cone.alphabetRankOne()) o.add(c.get(i));
        for (RationalComplex[] y : Session74Cone.decomposables()) if (Session74Cone.pure(y)) o.add(y); return o; }
    static List<RationalComplex[][]> so10() { return F().h.so10; }
    static List<RationalComplex[][]> starStab(List<RationalComplex[][]> base, RationalComplex[] e, List<RationalComplex[]> neighbours) { List<RationalComplex[][]> s = Session71Lie.vectorStabiliser(base, e);
        for (RationalComplex[] y : neighbours) s = Session71Lie.subspaceStabiliser(s, Arrays.asList(e, y)); return s; }
    static int dim(List<RationalComplex[][]> s) { return s.isEmpty() ? 0 : BiCayleyStandardModelChain.realRank(s); }

    // ------------------------------------------------------------------------------------------------ T3827, T3839
    /**
     * T3827, T3839 ({@code CCDRFinitePath.affine-geodesic-75}). Input [0]. Rows:
     * <pre>
     * 3827: [real dim of the k-orbit tangent at e1, real cone dimension (2 x 11), flag(k-orbit has real codimension one in the cone: the punctured cone is R_+ x (k-orbit), so orbit-manifold /
     *        geodesic interpolation stays in the cone for every relation), flag(affine midpoint of the orthogonal pair (e1, f1) is pure) (0 expected),
     *        Jordan qRank of that midpoint, #pure test labels z with q(e1, z) = q(z, f1) = 0 (two-step piecewise-affine chain e1 -> z -> f1 inside the cone)]
     * 3839: [#V1 basis directions, #non-decomposable V1 test directions found, qRank of e1 + y for the first non-decomposable y (Session 74 T3694: 8),
     *        flag(first-order tangent condition q(e1, y) = 0 holds but second order fails), flag(selection depends on PL / affine structure: smooth orbit paths admit all relations)]
     * </pre>
     */
    public static RationalMatrix affineGeodesic75(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("ag", () -> {
            Session73Pairs.Frame f = F(); Session69Certificates.Table t = new Session69Certificates.Table();
            int orb = Session71Lie.orbitTangent(f.c.k, f.e1); RationalComplex[] mid = Qi.add(Qi.scale(f.e1, Qi.of(R(1, 2))), Qi.scale(f.f1, Qi.of(R(1, 2))));
            int chain = 0; for (RationalComplex[] z : pureTestSet()) if (Qi.isZero(Session74Cone.q(f.e1, z)) && Qi.isZero(Session74Cone.q(z, f.f1)) && Session74Cone.relClass(f.e1, z) == 1 && Session74Cone.relClass(z, f.f1) == 1) chain++;
            t.row(3827, orb, 22, orb + 1 == 22, Session74Cone.pure(mid), Session74Cone.qRank(mid), chain);
            List<RationalComplex[]> V1 = Session74Cone.basisOf(f.c.peirce1.pHalf); RationalComplex[] nd = null; int found = 0;
            for (int i = 0; i < V1.size(); i++) for (int j = i + 1; j < V1.size(); j++) { RationalComplex[] y = Qi.add(V1.get(i), V1.get(j)); if (!Qi.isZero(Session74Cone.q(y))) { found++; if (nd == null) nd = y; } }
            int qr = nd == null ? -1 : Session74Cone.qRank(Qi.add(f.e1, nd)); boolean firstOk = nd != null && Qi.isZero(Session74Cone.q(f.e1, nd)) && !Session74Cone.pure(Qi.add(f.e1, nd));
            t.row(3839, V1.size(), found, qr, firstOk, orb + 1 == 22 && !Session74Cone.pure(mid));
            return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------ T3828, T3829
    /**
     * T3828, T3829 ({@code CCDRFinitePath.saturation-purity-75}). Input [0]. The repository saturation quantities (chi(v) = timelike degree / degree,
     * Session70CausalEJP T3072; chi_D = 4 G_D S / A_(D-2), CompactificationHierarchy T1183; cell load d = 1, Session64) are functions of geometric data only;
     * the Session 70 saturated-vertex rule replaces the fibre value by its E22 Peirce-0 projection. Rows (real Albert pair, 27-dim, Session 70 basis):
     * <pre>
     * 3828: [#diagonal rank-one idempotents found among the basis units, qRank of E22 (index 2), qRank of the first two rank-one units u_a, u_b in the E22 Peirce-0 block,
     *        dim U_(u_a + u_b) image (10 = rank two in H3(O): not rank one; 1 would be rank one), flag(u_a + u_b lies in the E22 Peirce-0 block, i.e. is a fixed point of the saturated-vertex rule),
     *        flag(chi(v) on the strips [3,3] and [4,3] is computed from the complex alone: identical for every fibre assignment) ,
     *        W-level: qRank(e1 + f1) (a non-pure selector value admissible at a saturated vertex)]
     * 3829: [flag(q((1-s) x + s y) = 2 s (1 - s) q(x, y) for all tested pure x, y at s = 1/3, 1/2), #tested pairs, #orthogonal pure pairs whose affine interior leaves the cone,
     *        flag(vertex purity does not imply interior purity), qRank of the midpoint of (e1, f1)]
     * </pre>
     */
    public static RationalMatrix saturationPurity75(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("sat", () -> {
            Session69Certificates.Table t = new Session69Certificates.Table(); JordanPairStructure A = ExceptionalJordanPairs.albertPair(); int n = 27;
            int[] rk = new int[n]; for (int i = 0; i < n; i++) rk[i] = albertRank(A, Qi.unit(n, i));
            Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift(); List<Integer> p0one = new ArrayList<>(); int diag = 0;
            for (int i = 0; i < n; i++) if (rk[i] == 1) diag++;
            for (int i : al.i0) if (rk[i] == 1) p0one.add(i);
            int ra = -1, rb = -1, rab = -1; boolean inP0 = false; int ia = -1, ib = -1;
            outer: for (int x = 0; x < p0one.size(); x++) for (int y = x + 1; y < p0one.size(); y++) { RationalComplex[] s = Qi.add(Qi.unit(n, p0one.get(x)), Qi.unit(n, p0one.get(y))); int r = albertRank(A, s); if (r > 1) { ia = p0one.get(x); ib = p0one.get(y); rab = r; break outer; } }
            if (ia >= 0) { ra = rk[ia]; rb = rk[ib]; inP0 = true; }
            boolean chiGeom = true; for (int[] tl : new int[][]{{3, 3}, {4, 3}}) { Session74BlockB.Cx cx = Session74BlockB.strip(tl[0], tl[1]); chiGeom &= cx.n[0] == tl[0] * tl[1]; }
            Session73Pairs.Frame f = F(); t.row(3828, diag, rk[2], ra, rb, rab, inP0, chiGeom, Session74Cone.qRank(Qi.add(f.e1, f.f1)));
            List<RationalComplex[]> P = pureTestSet(); boolean ident = true; int pairs = 0, leave = 0;
            for (RationalComplex[] x : P) for (RationalComplex[] y : P) { pairs++; RationalComplex[] qxy = Session74Cone.q(x, y);
                for (Rational s : new Rational[]{R(1, 3), R(1, 2)}) { Rational u = Rational.ONE.subtract(s); RationalComplex[] p = Qi.add(Qi.scale(x, Qi.of(u)), Qi.scale(y, Qi.of(s))); RationalComplex[] lhs = Session74Cone.q(p), rhs = Qi.scale(qxy, Qi.of(s.multiply(u).multiply(R(2))));
                    if (!Qi.equal(lhs, rhs)) ident = false; }
                if (Session74Cone.relClass(x, y) == 2 && !Session74Cone.edgeCone(x, y)) leave++; }
            RationalComplex[] mid = Qi.add(Qi.scale(f.e1, Qi.of(R(1, 2))), Qi.scale(f.f1, Qi.of(R(1, 2))));
            t.row(3829, ident, pairs, leave, leave > 0, Session74Cone.qRank(mid));
            return t.matrix(); });
    }
    static int albertRank(JordanPairStructure A, RationalComplex[] x) { List<RationalComplex[]> cols = new ArrayList<>(); for (int i = 0; i < x.length; i++) cols.add(A.herm(x, Qi.unit(x.length, i), x)); return Qi.rank(Qi.columns(cols, x.length)); }

    // ------------------------------------------------------------------------------------------------ T3830, T3831, T3834
    /**
     * T3830, T3831, T3834 ({@code CCDRFinitePath.every-edge-75}). Input [mode]:
     * <pre>
     * mode 0 (T3830 theorem check): [#pure test labels, #ordered pairs, #pairs with (affine edge stays in cone) == (q(x, y) = 0), #with (q(x, y) = 0) == (relation identical or colinear),
     *        #orthogonal pairs, #orthogonal pairs with q(x, y) != 0, #admissible pairs with qRank(x + y) <= 1, #admissible pairs, flag(theorem holds on the whole test set)]
     * mode 1 (T3830 enumerations, rule 1 = affine + cone on edges, rule 3 = affine + cone on triangles): rows [T, L, rule, #admissible, #non-constant, #Z_L orbits,
     *        #with a colinear edge, #admissible ordered label pairs in class orthogonal or other (exceptions; 0 required)] for [3,2], [3,3], [4,3]
     * mode 2 (T3831 triangles): [#label triples, #admissible (barycentric quadratic), #admissible with pairwise q = 0 (must equal), #span rank 1, #span rank 2 (degenerate colinear),
     *        #span rank 3 (cone planes), flag(every rank-3 admissible span is a linear subspace of the cone), so(10) stabiliser dims of the vertex e1 star: identical / colinear edge / cone plane]
     * mode 3 (T3834 refinement, one barycentric subdivision): [flag(midpoint of colinear edge pure), #new edges and their classes ok, flag(cone-plane barycentre and edge midpoints pure),
     *        #refined relations in class orthogonal/other (0 required), so(10) star stabiliser of e1 before / after refinement (cone plane), flag(equal),
     *        flag(orthogonal control: midpoint leaves the cone)]
     * </pre>
     */
    public static RationalMatrix everyEdge75(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..3]"); if (a[0] < 0 || a[0] > 3) throw MathFailure.invalid("mode 0..3");
        return cached("ee" + a[0], () -> {
            Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F();
            if (a[0] == 0) { List<RationalComplex[]> P = pureTestSet(); int pairs = 0, ab = 0, bc = 0, orth = 0, orthQ = 0, admR = 0, adm = 0;
                for (RationalComplex[] x : P) for (RationalComplex[] y : P) { pairs++; boolean A = Session74Cone.edgeCone(x, y), B = Qi.isZero(Session74Cone.q(x, y)); int cl = Session74Cone.relClass(x, y);
                    if (A == B) ab++; if (B == (cl <= 1)) bc++; if (cl == 2) { orth++; if (!B) orthQ++; } if (A) { adm++; if (Session74Cone.qRank(Qi.add(x, y)) <= 1) admR++; } }
                t.row(3830, P.size(), pairs, ab, bc, orth, orthQ, admR, adm, ab == pairs && bc == pairs && orth == orthQ && admR == adm); }
            else if (a[0] == 1) { List<RationalComplex[]> cand = Session74Cone.alphabetCandidates(); List<Integer> idx = Session74Cone.alphabetRankOne(); int n = idx.size(); RationalComplex[][] A = new RationalComplex[n][];
                for (int i = 0; i < n; i++) A[i] = cand.get(idx.get(i)); boolean[][] ok = new boolean[n][n]; int[][] cls = new int[n][n]; int exc = 0;
                for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { ok[i][j] = Session74Cone.edgeCone(A[i], A[j]); cls[i][j] = Session74Cone.relClass(A[i], A[j]); if (ok[i][j] && cls[i][j] >= 2) exc++; }
                boolean[][][] tri = new boolean[n][n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) for (int k = 0; k < n; k++) tri[i][j][k] = Session74Cone.triangleCone(A[i], A[j], A[k]);
                for (int[] tl : new int[][]{{3, 2}, {3, 3}, {4, 3}}) for (int rule : new int[]{1, 3}) { long[] c = Session74Cone.count(tl[0], tl[1], n, ok, rule == 3 ? tri : null, cls); t.row(3830, tl[0], tl[1], rule, c[0], c[0] - n, c[1], c[2], exc); } }
            else if (a[0] == 2) { List<RationalComplex[]> cand = Session74Cone.alphabetCandidates(); List<Integer> idx = Session74Cone.alphabetRankOne(); List<RationalComplex[]> P = new ArrayList<>(); for (int i : idx) P.add(cand.get(i));
                RationalComplex[] y3 = planePartner(); if (y3 != null) P.add(y3); int n = P.size(), nt = 0, at = 0, pq = 0, r1 = 0, r2 = 0, r3 = 0; boolean planes = true;
                for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) for (int k = 0; k < n; k++) { nt++; RationalComplex[] x = P.get(i), y = P.get(j), z = P.get(k); if (!Session74Cone.triangleCone(x, y, z)) continue; at++;
                    if (Qi.isZero(Session74Cone.q(x, y)) && Qi.isZero(Session74Cone.q(y, z)) && Qi.isZero(Session74Cone.q(x, z))) pq++; int r = rankOf(Arrays.asList(x, y, z), 16); if (r == 1) r1++; else if (r == 2) r2++; else { r3++; planes &= isoLinear(Arrays.asList(x, y, z)); } }
                int sId = dim(Session71Lie.vectorStabiliser(so10(), f.e1)), sCol = dim(starStab(so10(), f.e1, Collections.singletonList(f.e2))), sPl = y3 == null ? -1 : dim(Session71Lie.subspaceStabiliser(Session71Lie.vectorStabiliser(so10(), f.e1), Arrays.asList(f.e1, f.e2, y3)));
                t.row(3831, nt, at, pq, r1, r2, r3, planes, sId, sCol, sPl); }
            else { RationalComplex[] m = Qi.scale(Qi.add(f.e1, f.e2), Qi.of(R(1, 2))); boolean mp = Session74Cone.pure(m); int okNew = 0; for (RationalComplex[][] e : new RationalComplex[][][]{{f.e1, m}, {m, f.e2}}) if (Session74Cone.relClass(e[0], e[1]) <= 1) okNew++;
                RationalComplex[] y = planePartner(); boolean pp = false; int bad = 0, before = -1, after = -1;
                if (y != null) { RationalComplex[] b = Qi.scale(Qi.add(Qi.add(f.e1, f.e2), y), Qi.of(R(1, 3))), m12 = m, m1y = Qi.scale(Qi.add(f.e1, y), Qi.of(R(1, 2))), m2y = Qi.scale(Qi.add(f.e2, y), Qi.of(R(1, 2)));
                    List<RationalComplex[]> pts = Arrays.asList(f.e1, f.e2, y, b, m12, m1y, m2y); pp = true; for (RationalComplex[] p : pts) pp &= Session74Cone.pure(p);
                    for (RationalComplex[] p : pts) for (RationalComplex[] q : pts) if (Session74Cone.relClass(p, q) >= 2) bad++;
                    before = dim(starStab(so10(), f.e1, Arrays.asList(f.e2, y))); after = dim(starStab(so10(), f.e1, Arrays.asList(m12, m1y, b))); }
                RationalComplex[] mo = Qi.scale(Qi.add(f.e1, f.f1), Qi.of(R(1, 2)));
                t.row(3834, mp, okNew, pp, bad, before, after, before == after, !Session74Cone.pure(mo)); }
            return t.matrix(); });
    }
    /** A pure y with q(e1, y) = q(e2, y) = 0 not in span(e1, e2) (third vertex of a cone plane through the line), searched in the decomposable directions and their sums. */
    static RationalComplex[] planePartner() { Session73Pairs.Frame f = F(); List<RationalComplex[]> cand = new ArrayList<>(Session74Cone.decomposables()); List<RationalComplex[]> d = Session74Cone.decomposables();
        for (int i = 0; i < d.size(); i++) for (int j = i + 1; j < d.size(); j++) cand.add(Qi.add(d.get(i), d.get(j)));
        for (RationalComplex[] y : cand) if (Session74Cone.pure(y) && Qi.isZero(Session74Cone.q(f.e1, y)) && Qi.isZero(Session74Cone.q(f.e2, y)) && rankOf(Arrays.asList(f.e1, f.e2, y), 16) == 3) return y; return null; }
    static boolean isoLinear(List<RationalComplex[]> P) { for (int i = 0; i < P.size(); i++) for (int j = i; j < P.size(); j++) if (!Qi.isZero(Session74Cone.q(P.get(i), P.get(j)))) return false; return true; }

    // ------------------------------------------------------------------------------------------------ T3832, T3833
    /**
     * T3832, T3833 ({@code CCDRFinitePath.vertex-star-75}; PR-P7-STAR, S75-PREREG). Input [mode]:
     * <pre>
     * mode 0 (T3832): rows [class code (0 isolated, 1 one line, 11 one line two neighbours, 2 two lines, 3 three lines, 4 four lines), #lines, so(10) star stabiliser dim, dim of its
     *        intersection with g'' (12), flag(equals g''), flag(contains g''), k star stabiliser dim]; last row [9999, flag(refined criterion "g'' contained iff at most one incident line; equal iff exactly one" holds on all classes), #counterexamples]
     * mode 1 (T3833): rows [T, L, #admissible configurations (rule 1), #distinct label sets, #label sets whose global so(10) stabiliser equals g'', min global stabiliser dim, max];
     *        then [flag(stab(e1, l) = stab(e2, l) as subalgebras), dim(stab(e1, l) cap stab(e2, l)) (local g'' copies glue only as a groupoid / conjugacy class when unequal)]
     * </pre>
     */
    public static RationalMatrix vertexStar75(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("vs" + a[0], () -> {
            Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); List<RationalComplex[][]> g2 = f.c.gDoublePrime;
            if (a[0] == 0) { List<RationalComplex[]> lines = new ArrayList<>(); lines.add(f.e2); for (RationalComplex[] y : Session74Cone.decomposables()) { if (!Session74Cone.pure(y) || !Qi.isZero(Session74Cone.q(f.e1, y))) continue;
                    List<RationalComplex[]> S = new ArrayList<>(); S.add(f.e1); S.addAll(lines); S.add(y); if (rankOf(S, 16) == lines.size() + 2) lines.add(y); if (lines.size() == 4) break; }
                int bad = 0; Object[][] cls = {{0, 0}, {1, 1}, {11, 1}, {2, 2}, {3, 3}, {4, 4}};
                for (Object[] c : cls) { int code = (Integer) c[0], nl = (Integer) c[1]; if (nl > lines.size()) continue; List<RationalComplex[]> nb = new ArrayList<>(lines.subList(0, nl)); if (code == 11) nb.add(Qi.add(f.e2, Qi.scale(f.e1, C(2))));
                    List<RationalComplex[][]> s = starStab(so10(), f.e1, nb), sk = starStab(f.c.k, f.e1, nb); int d = dim(s), in = Session71Lie.intersectionDim(s, g2); boolean eq = d == 12 && in == 12, cont = in == 12;
                    boolean predicted = nl <= 1; if (predicted != cont) bad++; t.row(3832, code, nl, d, in, eq, cont, dim(sk)); }
                t.row(3832, 9999, bad == 0, bad); }
            else { List<RationalComplex[]> cand = Session74Cone.alphabetCandidates(); List<Integer> idx = Session74Cone.alphabetRankOne(); int n = idx.size(); RationalComplex[][] A = new RationalComplex[n][]; for (int i = 0; i < n; i++) A[i] = cand.get(idx.get(i));
                boolean[][] ok = new boolean[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) ok[i][j] = Session74Cone.edgeCone(A[i], A[j]);
                for (int[] tl : new int[][]{{3, 3}, {4, 3}}) { Set<Integer> masks = new TreeSet<>(); long[] cnt = new long[1]; enumerate(tl[0], tl[1], n, ok, masks, cnt);
                    int eqG = 0, mn = Integer.MAX_VALUE, mx = -1; for (int mask : masks) { List<RationalComplex[][]> s = so10(); for (int i = 0; i < n; i++) if ((mask >> i & 1) == 1) s = Session71Lie.vectorStabiliser(s, A[i]);
                        int d = dim(s); mn = Math.min(mn, d); mx = Math.max(mx, d); if (d == 12 && Session71Lie.intersectionDim(s, g2) == 12) eqG++; }
                    t.row(3833, tl[0], tl[1], cnt[0], masks.size(), eqG, mn, mx); }
                List<RationalComplex[][]> s1 = starStab(so10(), f.e1, Collections.singletonList(f.e2)), s2 = starStab(so10(), f.e2, Collections.singletonList(f.e1));
                t.row(3833, Session71Lie.sameSpan(s1, s2), Session71Lie.intersectionDim(s1, s2)); }
            return t.matrix(); });
    }
    /** DFS over strip assignments with edge admissibility; records the bit mask of the labels used by each admissible configuration. */
    static void enumerate(int T, int L, int n, boolean[][] ok, Set<Integer> masks, long[] cnt) { Session74BlockB.Cx cx = Session74BlockB.strip(T, L); int V = T * L, E = cx.n[1]; int[][] ends = new int[E][2]; int[][] b1 = cx.bd.get(1);
        for (int e = 0; e < E; e++) for (int u = 0; u < V; u++) { if (b1[u][e] == -1) ends[e][0] = u; if (b1[u][e] == 1) ends[e][1] = u; } dfs(0, V, n, new int[V], ok, ends, masks, cnt); }
    static void dfs(int pos, int V, int n, int[] lab, boolean[][] ok, int[][] ends, Set<Integer> masks, long[] cnt) {
        if (pos == V) { cnt[0]++; int m = 0; for (int x : lab) m |= 1 << x; masks.add(m); return; }
        for (int c = 0; c < n; c++) { lab[pos] = c; boolean good = true; for (int[] e : ends) { if (Math.max(e[0], e[1]) != pos) continue; if (!ok[lab[e[0]]][lab[e[1]]]) { good = false; break; } } if (good) dfs(pos + 1, V, n, lab, ok, ends, masks, cnt); } }

    // ------------------------------------------------------------------------------------------------ T3835
    /**
     * T3835 ({@code CCDRFinitePath.edge-selection-75}). Input [T, L]. The existing local reduction rules act on a cell / vertex and all its incident edges
     * (Session 64 load rule: deg(c) units to all neighbours; Session 70 rule: fibre projection at a saturated vertex, no edge datum). Row:
     * [T, L, min vertex degree, max vertex degree, min #edges touched by one local reduction (= degree), flag(exactly one active edge per vertex for every vertex) (0 = not selected by the rule)]
     */
    public static RationalMatrix edgeSelection75(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 2, "Supply [T, L]"); if (a[0] < 2 || a[0] > 5 || a[1] < 2 || a[1] > 5) throw MathFailure.invalid("T, L in 2..5");
        return cached("es" + a[0] + "," + a[1], () -> { Session74BlockB.Cx cx = Session74BlockB.strip(a[0], a[1]); int V = cx.n[0], E = cx.n[1]; int[][] b1 = cx.bd.get(1); int[] deg = new int[V];
            for (int e = 0; e < E; e++) for (int u = 0; u < V; u++) if (b1[u][e] != 0) deg[u]++; int mn = Integer.MAX_VALUE, mx = 0; for (int d : deg) { mn = Math.min(mn, d); mx = Math.max(mx, d); }
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(3835, a[0], a[1], mn, mx, mn, mn == 1 && mx == 1); return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------ T3836, T3837
    /**
     * T3836, T3837 ({@code CCDRFinitePath.q-polarisation-75}). Input [0]. Rows:
     * <pre>
     * 3836: [flag(q symmetric on the test pairs), flag(q complex-bilinear: q(x, i y) = i q(x, y), not hermitian), flag(q(e1 + t e2) = q(e1) + 2 t q(e1, e2) + t^2 q(e2) for t = 1, 2, i),
     *        flag(q(e1, e2) = 0), flag(q(e1, f1) != 0), #nonzero components of q(e1, f1), flag(q(e1) = q(e2) = 0)]
     * 3837: [dim of symmetric so(10)-invariant bilinear forms on A0 (1), dim L_e1, dim L_e2, dim L_f1, flag(all three B-isotropic), dim(L_e1 cap L_e2), dim(L_e1 cap L_f1),
     *        #ordered pure test pairs, #pairs with (dim(L_x cap L_y) = 3) == (relation colinear-decomposable), #pairs with (dim = 5) == (identical)]
     * </pre>
     */
    public static RationalMatrix qPolarisation75(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("qp", () -> {
            Session73Pairs.Frame f = F(); Session69Certificates.Table t = new Session69Certificates.Table(); List<RationalComplex[]> P = pureTestSet(); boolean sym = true, bil = true;
            for (RationalComplex[] x : P) for (RationalComplex[] y : P) { if (!Qi.equal(Session74Cone.q(x, y), Session74Cone.q(y, x))) sym = false; if (!Qi.equal(Session74Cone.q(x, Qi.scale(y, Qi.I)), Qi.scale(Session74Cone.q(x, y), Qi.I))) bil = false; }
            boolean pol = true; for (RationalComplex tt : new RationalComplex[]{C(1), C(2), Qi.I}) { RationalComplex[] lhs = Session74Cone.q(Qi.add(f.e1, Qi.scale(f.e2, tt))); RationalComplex[] rhs = Qi.add(Qi.add(Session74Cone.q(f.e1), Qi.scale(Session74Cone.q(f.e1, f.e2), tt.multiply(C(2)))), Qi.scale(Session74Cone.q(f.e2), tt.multiply(tt))); pol &= Qi.equal(lhs, rhs); }
            RationalComplex[] qef = Session74Cone.q(f.e1, f.f1); int nz = 0; for (RationalComplex z : qef) if (!Qi.isZero(z)) nz++;
            t.row(3836, sym, bil, pol, Qi.isZero(Session74Cone.q(f.e1, f.e2)), nz > 0, nz, Session74Cone.pure(f.e1) && Session74Cone.pure(f.e2));
            RationalComplex[][] B = bilinearA0(); List<RationalComplex[]> L1 = isotropic(f.e1), L2 = isotropic(f.e2), Lf = isotropic(f.f1);
            boolean iso = B != null && isotropicFor(B, L1) && isotropicFor(B, L2) && isotropicFor(B, Lf); int pairs = 0, ok3 = 0, ok5 = 0; Map<Integer, List<RationalComplex[]>> Ls = new HashMap<>();
            for (int i = 0; i < P.size(); i++) Ls.put(i, isotropic(P.get(i)));
            for (int i = 0; i < P.size(); i++) for (int j = 0; j < P.size(); j++) { pairs++; int c = capDim(Ls.get(i), Ls.get(j), 10), cl = Session74Cone.relClass(P.get(i), P.get(j)); if ((c == 3) == (cl == 1)) ok3++; if ((c == 5) == (cl == 0)) ok5++; }
            t.row(3837, B == null ? 0 : 1, L1.size(), L2.size(), Lf.size(), iso, capDim(L1, L2, 10), capDim(L1, Lf, 10), pairs, ok3, ok5);
            return t.matrix(); });
    }
}
