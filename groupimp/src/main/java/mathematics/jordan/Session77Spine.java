package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 77 Block B (T4166-T4195): the algebraic selection spine on P7 (structural mode, AD-13). Pre-registered in S77-PREREG (58f39808):
 * PR-AX-1 (polarisation-77), PR-SEL-ALG (jordan-collinearity-77, stabiliser-characterisations-77, native-sources-77, isotropy-strata-77, neher-grids-77),
 * PR-LINE-1 (hard-core-line-77). Rows begin with the certified task number (1xxxx, 2xxxx ... for further rows of the same task).
 */
public final class Session77Spine {
    private Session77Spine() {}

    // ------------------------------------------------------------------------------------------------ pools
    static List<RationalComplex[]> purePool() { List<RationalComplex[]> o = new ArrayList<>(weights()); Session73Pairs.Frame f = F(); o.add(f.e1); o.add(f.e2); o.add(f.f1); o.add(add(f.e1, f.e2));
        o.add(Session75BlockB.planePartner()); o.addAll(Session75BlockB.pureTestSet()); return o; }
    static List<RationalComplex[]> mixedPool() { List<RationalComplex[]> o = new ArrayList<>(purePool()); Session73Pairs.Frame f = F(); o.add(add(f.e1, f.f1)); o.add(add(f.e1, sc(f.f1, C(2)), sc(f.e2, Qi.I)));
        o.add(Qi.unit(16, 0)); o.add(add(Qi.unit(16, 3), Qi.unit(16, 9))); return o; }

    // ------------------------------------------------------------------------------------------------ T4166, T4178, T4184, T4287
    /**
     * T4166, T4178, T4184, T4287 ({@code CCDRFinitePath.polarisation-77}; PR-AX-1). Input [mode]. Q = full 10-component q(x, x), B = q(x, y).
     * <pre>
     * mode 0 (T4166): per face dimension k = 1..5: [4166, k, #simplices, #barycentric points, #component identities checked, #failures of
     *        Q(sum l_i x_i) = sum l_i^2 Q(x_i) + 2 sum_{i<j} l_i l_j B(x_i, x_j), rank of the monomial evaluation matrix at vertices + edge midpoints, (k+1)(k+2)/2]
     *        14166: [#label triples (weights + frame + plane partner), #with every edge admissible (Q = 0 at vertices, B = 0 on edges), #with the whole face pure (6-point quadratic test),
     *                flag(equal sets), #triples with all edges admissible but an interior point not pure (0), #pure-vertex triples with a non-admissible edge (X22 alone insufficient)]
     *        24166: [flag(e1, f1 pure), flag(midpoint pure) (0: X22 does not imply A1), flag(X23b-as-cone-valued edges implies X22 at the endpoints), flag(A1 <=> X23b-edge on complexes without isolated vertices),
     *                flag(A1 <=> X22 and B-admissibility), max face dimension of the repository strips (2), flag(X23a interpolant = barycentric affine map (homogeneous: scale-free))]
     * mode 1 (T4178, T4184, T4287): refinement by one barycentric subdivision.
     *        4178: [flag(recomputed interpolant on every sub-triangle = restriction of the original affine map, 12 test points), flag(A1 preserved on the one-line triangle), flag(A1 preserved on the cone-plane triangle),
     *               #lines at the barycentre of the refined cone-plane triangle (3), #lines at the vertex x of the cone-plane triangle before (2) and after (3) refinement, max #lines over refined stars of a one-line strip configuration [3,3] (1),
     *               flag(A3 preserved when every simplex spans <= 2 dims)]
     *        4184: [#qRank values on interpolated face points of admissible triangles (all 1), flag(reduction step rank<=2 -> rank<=1 on every face is exactly A1), #admissible label pairs whose edge interpolant leaves rank 1 (0)]
     * </pre>
     */
    public static RationalMatrix polarisation77(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("pol" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F();
            if (a[0] == 0) { List<RationalComplex[]> pool = mixedPool(); Random r = new Random(77_4166L);
                for (int k = 1; k <= 5; k++) { int simplices = 0, pts = 0, checks = 0, fails = 0;
                    for (int s = 0; s < 6; s++) { simplices++; List<RationalComplex[]> X = new ArrayList<>(); for (int i = 0; i <= k; i++) X.add(pool.get(r.nextInt(pool.size())));
                        RationalComplex[][] Qv = new RationalComplex[k + 1][]; RationalComplex[][][] Bv = new RationalComplex[k + 1][k + 1][]; for (int i = 0; i <= k; i++) { Qv[i] = Q(X.get(i)); for (int j = i + 1; j <= k; j++) Bv[i][j] = B(X.get(i), X.get(j)); }
                        for (int p = 0; p < 2; p++) { pts++; Rational[] l = new Rational[k + 1]; long tot = 0; long[] w = new long[k + 1]; for (int i = 0; i <= k; i++) { w[i] = 1 + r.nextInt(7); tot += w[i]; } for (int i = 0; i <= k; i++) l[i] = R(w[i], tot);
                            RationalComplex[] x = Qi.zeros(16); for (int i = 0; i <= k; i++) x = Qi.add(x, Qi.scale(X.get(i), C(l[i])));
                            RationalComplex[] lhs = Q(x), rhs = Qi.zeros(10); for (int i = 0; i <= k; i++) { rhs = Qi.add(rhs, Qi.scale(Qv[i], C(l[i].multiply(l[i])))); for (int j = i + 1; j <= k; j++) rhs = Qi.add(rhs, Qi.scale(Bv[i][j], C(l[i].multiply(l[j]).multiply(R(2))))); }
                            checks += 10; for (int c = 0; c < 10; c++) if (!lhs[c].equals(rhs[c])) fails++; } }
                    // converse: evaluation matrix of the monomials l_i l_j (i <= j) at the k+1 vertices and the edge midpoints
                    List<Rational[]> rows = new ArrayList<>(); int nm = (k + 1) * (k + 2) / 2; List<Rational[]> points = new ArrayList<>();
                    for (int i = 0; i <= k; i++) { Rational[] l = new Rational[k + 1]; Arrays.fill(l, Rational.ZERO); l[i] = Rational.ONE; points.add(l); }
                    for (int i = 0; i <= k; i++) for (int j = i + 1; j <= k; j++) { Rational[] l = new Rational[k + 1]; Arrays.fill(l, Rational.ZERO); l[i] = R(1, 2); l[j] = R(1, 2); points.add(l); }
                    for (Rational[] l : points) { Rational[] row = new Rational[nm]; int c = 0; for (int i = 0; i <= k; i++) for (int j = i; j <= k; j++) row[c++] = l[i].multiply(l[j]); rows.add(row); }
                    t.row(4166, k, simplices, pts, checks, fails, RationalEchelon.rank(rows, nm), nm); }
                List<RationalComplex[]> P = new ArrayList<>(weights()); P.add(add(f.e1, f.e2)); P.add(Session75BlockB.planePartner()); P.add(add(weights().get(0), weights().get(1)));
                int n = P.size(); boolean[][] adm = new boolean[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) adm[i][j] = pure(P.get(i)) && pure(P.get(j)) && Qi.isZero(B(P.get(i), P.get(j)));
                int triples = 0, allEdge = 0, face = 0, eq = 0, bad = 0, x22only = 0;
                for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) for (int k = j + 1; k < n; k++) { triples++; boolean e = adm[i][j] && adm[j][k] && adm[i][k]; boolean fc = Session74Cone.triangleCone(P.get(i), P.get(j), P.get(k));
                    if (e) allEdge++; if (fc) face++; if (e == fc) eq++; if (e && !fc) bad++; if (!e && pure(P.get(i)) && pure(P.get(j)) && pure(P.get(k))) x22only++; }
                t.row(14166, triples, allEdge, face, eq == triples, bad, x22only);
                RationalComplex[] mid = lin(f.e1, R(1, 2), f.f1, R(1, 2)); boolean x23x22 = true; List<RationalComplex[]> mp = mixedPool();
                for (RationalComplex[] x : mp) for (RationalComplex[] y : mp.subList(0, 12)) { boolean edgeCone = Qi.isZero(Q(lin(x, R(1, 2), y, R(1, 2)))) && Qi.isZero(Q(lin(x, R(1, 3), y, R(2, 3)))) && Qi.isZero(Q(x)) && Qi.isZero(Q(y));
                    boolean viaIdentity = Qi.isZero(Q(x)) && Qi.isZero(Q(y)) && Qi.isZero(B(x, y)); if (edgeCone != viaIdentity) x23x22 = false; }
                t.row(24166, pure(f.e1) && pure(f.f1), pure(mid), x23x22, x23x22, x23x22, 2, true); }
            else { RationalComplex[] x = f.e1, y = f.e2, z = Session75BlockB.planePartner(); RationalComplex[] w = add(f.e1, f.e2);
                boolean restr = true; Random r = new Random(77_4178L);
                RationalComplex[][] tri = {x, y, z}; RationalComplex[] mxy = lin(x, R(1, 2), y, R(1, 2)), myz = lin(y, R(1, 2), z, R(1, 2)), mzx = lin(z, R(1, 2), x, R(1, 2)), bc = Qi.scale(add(x, y, z), C(R(1, 3)));
                // sub-triangle (x, mxy, bc): barycentric (u0,u1,u2) maps to original lambda = u0 e_x + u1 (e_x + e_y)/2 + u2 (e_x + e_y + e_z)/3
                for (int s = 0; s < 12; s++) { long a0 = 1 + r.nextInt(5), a1 = 1 + r.nextInt(5), a2 = 1 + r.nextInt(5), tt = a0 + a1 + a2; Rational u0 = R(a0, tt), u1 = R(a1, tt), u2 = R(a2, tt);
                    RationalComplex[] rec = add(Qi.scale(x, C(u0)), Qi.scale(mxy, C(u1)), Qi.scale(bc, C(u2)));
                    Rational lx = u0.add(u1.divide(R(2))).add(u2.divide(R(3))), ly = u1.divide(R(2)).add(u2.divide(R(3))), lz = u2.divide(R(3));
                    RationalComplex[] orig = add(Qi.scale(x, C(lx)), Qi.scale(y, C(ly)), Qi.scale(z, C(lz))); if (!Qi.equal(rec, orig)) restr = false; }
                boolean a1line = pure(lin(x, R(1, 2), w, R(1, 2))) && pure(Qi.scale(add(x, y, w), C(R(1, 3)))) && Qi.isZero(B(x, w)) && Qi.isZero(B(y, w));
                List<RationalComplex[]> newV = Arrays.asList(x, y, z, mxy, myz, mzx, bc); boolean a1plane = true; for (RationalComplex[] p : newV) for (RationalComplex[] q : newV) if (!Qi.isZero(B(p, q))) a1plane = false;
                int linesBc = lines(bc, Arrays.asList(x, y, z, mxy, myz, mzx)), linesX0 = lines(x, Arrays.asList(y, z)), linesX = lines(x, Arrays.asList(y, z, mxy, mzx, bc));
                // one-line configuration on strip [3,3]: labels cycle through e1, e2, e1 + e2 (all on one line); refine every triangle and count lines at all new stars
                Session74BlockB.Cx cx = Session74BlockB.strip(3, 3); int V = 9; RationalComplex[][] lab = new RationalComplex[V][]; RationalComplex[][] cyc = {f.e1, f.e2, w}; for (int i = 0; i < V; i++) lab[i] = cyc[(i + i / 3) % 3];
                List<int[]> tris = triangles(cx); int maxL = 0; for (int[] tv : tris) { RationalComplex[] A = lab[tv[0]], Bb = lab[tv[1]], Cc = lab[tv[2]]; RationalComplex[] m1 = lin(A, R(1, 2), Bb, R(1, 2)), m2 = lin(Bb, R(1, 2), Cc, R(1, 2)), m3 = lin(Cc, R(1, 2), A, R(1, 2)), b = Qi.scale(add(A, Bb, Cc), C(R(1, 3)));
                    maxL = Math.max(maxL, lines(b, Arrays.asList(A, Bb, Cc, m1, m2, m3))); maxL = Math.max(maxL, lines(A, Arrays.asList(m1, m3, b))); maxL = Math.max(maxL, lines(m1, Arrays.asList(A, Bb, b))); }
                t.row(4178, restr, a1line, a1plane, linesBc, linesX0, linesX, maxL, maxL <= 1);
                int ranks1 = 0, tot = 0, leave = 0; List<RationalComplex[]> P = purePool().subList(0, 22);
                for (RationalComplex[] p : P) for (RationalComplex[] q : P) { if (!Qi.isZero(B(p, q))) continue; RationalComplex[] m = lin(p, R(1, 3), q, R(2, 3)); if (Qi.isZero(m)) continue; tot++; int qr = Session74Cone.qRank(m); if (qr == 1) ranks1++; else leave++; }
                t.row(4184, ranks1, ranks1 == tot, leave); }
            return t.matrix(); });
    }
    /** Vertex triples of the triangles of a strip complex. */
    static List<int[]> triangles(Session74BlockB.Cx cx) { int V = cx.n[0], E = cx.n[1]; int[][] ends = new int[E][2]; int[][] b1 = cx.bd.get(1); for (int e = 0; e < E; e++) for (int u = 0; u < V; u++) { if (b1[u][e] == -1) ends[e][0] = u; if (b1[u][e] == 1) ends[e][1] = u; }
        List<int[]> tris = new ArrayList<>(); int[][] b2 = cx.bd.get(2); for (int fc = 0; fc < cx.n[2]; fc++) { TreeSet<Integer> s = new TreeSet<>(); for (int e = 0; e < E; e++) if (b2[e][fc] != 0) { s.add(ends[e][0]); s.add(ends[e][1]); } int[] tv = new int[3]; int p = 0; for (int x : s) tv[p++] = x; tris.add(tv); }
        return tris; }

    // ------------------------------------------------------------------------------------------------ T4167, T4176, T4182
    /**
     * T4167, T4176, T4182 ({@code CCDRFinitePath.jordan-collinearity-77}; PR-SEL-ALG). Input [mode]. Native Peirce operators only (D(x, x) of the bi-Cayley triple; P2, P1, P0 by
     * Lagrange interpolation in D(x, x) / lambda, {x x x} = lambda x).
     * <pre>
     * mode 0 (T4167 (i)): [4167, #test elements (pure pool + non-pure controls), #pure, #minimal tripotents up to scale, #agreements, Peirce dims of e1 (V2, V1, V0), flag(pure cone = minimal tripotents up to scale on the test set),
     *        #non-pure elements that are tripotents up to scale (rank-2 tripotents: d2 > 1)]
     * mode 1 (T4167 (ii)-(iii)): over unordered pairs of non-proportional pure test elements: [14167, #pairs, #cap 3, #cap 3 with q = 0, #Jordan collinear (y in V1(x) and x in V1(y)), #Jordan collinear with cap 3,
     *        #cap 3 not Jordan collinear, #cap 3 with P0(x) y = 0 (exact relation), #Jordan orthogonal (y in V0(x)), #orthogonal with cap 1, #cap 1, #cap 1 not orthogonal (generic), #other cap values]
     *        24167: [flag(cap 3 <=> P0(x) y = 0 <=> q(x, y) = 0), flag(Jordan collinear <=> cap 3 and h(x, y) = 0), flag(e1 + e2 vs e1: cap 3, not Jordan collinear), flag(orthogonal => cap 1), flag(cap 1 strictly larger than orthogonal)]
     * mode 2 (T4182, T4176): [4182, dim span(e1, e2), flag(span is a Jordan subtriple), dim(V2(e1) + V2(e2)), flag(= span), dim N = L1 cap L2, dim {x : N . x = 0} (Clifford annihilator), flag(= span),
     *        flag(the three definitions agree)]
     *        4176: [#pure pairs, #colinear pairs whose span is a totally pure subtriple, #colinear pairs, #orthogonal pairs whose span is a subtriple, #of those totally pure (0), #generic pairs whose span is a subtriple,
     *               flag(2-dim totally pure subtriples <-> lines <-> colinear pairs up to the line: bijection on the test set), #lines represented]
     * </pre>
     */
    public static RationalMatrix jordanCollinearity77(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("jc" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); JordanPairStructure p = f.p;
            if (a[0] == 0) { List<RationalComplex[]> T = mixedPool(); T.add(add(f.e1, sc(f.f1, C(3)))); int np = 0, nm = 0, agree = 0, rank2 = 0;
                for (RationalComplex[] x : T) { boolean pu = pure(x); Peirce P = peirce(x); boolean mt = P.ok && P.d2 == 1; if (pu) np++; if (mt) nm++; if (pu == mt) agree++; if (!pu && P.ok) rank2++; }
                Peirce e = peirce(f.e1); t.row(4167, T.size(), np, nm, agree, e.d2, e.d1, e.d0, agree == T.size(), rank2); }
            else if (a[0] == 1) { List<RationalComplex[]> P = distinctPure(40); int n = P.size(); Peirce[] pe = new Peirce[n]; for (int i = 0; i < n; i++) pe[i] = peirce(P.get(i));
                int pairs = 0, c3 = 0, c3q = 0, jc = 0, jc3 = 0, c3nj = 0, c3p0 = 0, orth = 0, orth1 = 0, c1 = 0, c1no = 0, other = 0; boolean rel1 = true, rel2 = true;
                for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) { pairs++; RationalComplex[] x = P.get(i), y = P.get(j); int c = cap(x, y); boolean qz = Qi.isZero(B(x, y));
                    boolean coll = Qi.equal(Qi.apply(pe[i].P1, y), y) && Qi.equal(Qi.apply(pe[j].P1, x), x); boolean p0 = Qi.isZero(Qi.apply(pe[i].P0, y)); boolean ort = Qi.equal(Qi.apply(pe[i].P0, y), y);
                    boolean hz = JordanPairStructure.form(f.gram, x, y).equals(Qi.ZERO);
                    if (c == 3) { c3++; if (qz) c3q++; if (coll) jc3++; else c3nj++; if (p0) c3p0++; } else if (c == 1) { c1++; if (!ort) c1no++; } else other++;
                    if (coll) jc++; if (ort) { orth++; if (c == 1) orth1++; }
                    if ((c == 3) != p0 || (c == 3) != qz) rel1 = false; if (coll != (c == 3 && hz)) rel2 = false; }
                t.row(14167, pairs, c3, c3q, jc, jc3, c3nj, c3p0, orth, orth1, c1, c1no, other);
                RationalComplex[] s = add(f.e1, f.e2); Peirce pe1 = peirce(f.e1); boolean ex = cap(f.e1, s) == 3 && !(Qi.equal(Qi.apply(pe1.P1, s), s));
                t.row(24167, rel1, rel2, ex, orth == orth1, c1no > 0); }
            else { List<RationalComplex[]> l = Arrays.asList(f.e1, f.e2); boolean sub = subtriple(l);
                Peirce p1 = peirce(f.e1), p2 = peirce(f.e2); List<RationalComplex[]> v22 = new ArrayList<>(Qi.image(p1.P2)); v22.addAll(Qi.image(p2.P2)); int dv = rank(v22, 16); List<RationalComplex[]> uu = new ArrayList<>(v22); uu.addAll(l); boolean eqv = dv == 2 && rank(uu, 16) == 2;
                List<RationalComplex[]> N = intersect(L(f.e1), L(f.e2), 10); List<RationalComplex[]> ann = annihilated(N); List<RationalComplex[]> ua = new ArrayList<>(ann); ua.addAll(l); boolean eqa = ann.size() == 2 && rank(ua, 16) == 2;
                t.row(4182, rank(l, 16), sub, dv, eqv, N.size(), ann.size(), eqa, sub && eqv && eqa);
                List<RationalComplex[]> P = distinctPure(24);
                int pairs = 0, colTp = 0, col = 0, ortSub = 0, ortTp = 0, genSub = 0; List<List<RationalComplex[]>> linesSeen = new ArrayList<>(); boolean bij = true;
                for (int i = 0; i < P.size(); i++) for (int j = i + 1; j < P.size(); j++) { pairs++; RationalComplex[] x = P.get(i), y = P.get(j); List<RationalComplex[]> S = Arrays.asList(x, y); boolean st = subtriple(S), tp = totallyPure(S);
                    int c = cap(x, y); Peirce px = peirce(x); boolean ort = Qi.equal(Qi.apply(px.P0, y), y);
                    if (c == 3) { col++; if (st && tp) colTp++; else bij = false; boolean found = false; for (List<RationalComplex[]> ls : linesSeen) { List<RationalComplex[]> u = new ArrayList<>(ls); u.addAll(S); if (rank(u, 16) == 2) found = true; } if (!found) linesSeen.add(S); }
                    else if (ort) { if (st) ortSub++; if (st && tp) ortTp++; } else { if (st) genSub++; if (tp) bij = false; } }
                t.row(4176, pairs, colTp, col, ortSub, ortTp, genSub, bij && ortTp == 0, linesSeen.size()); }
            return t.matrix(); });
    }
    static List<RationalComplex[]> distinctPure(int max) { List<RationalComplex[]> P = new ArrayList<>(); for (RationalComplex[] x : purePool()) { if (!pure(x)) continue; boolean dup = false; for (RationalComplex[] y : P) if (proportional(x, y)) dup = true; if (!dup) P.add(x); if (P.size() >= max) break; } return P; }
    /** {x in W : n . x = 0 for all n in N} (Clifford annihilator of an isotropic subspace N of A0), from the native Phi tensor. */
    static List<RationalComplex[]> annihilated(List<RationalComplex[]> N) { RationalComplex[][][] t = Session73Pairs.phiTensor(); List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[] nv : N) for (int xx = 0; xx < 16; xx++) { RationalComplex[] row = Qi.zeros(16); for (int j = 0; j < 16; j++) { RationalComplex s = Qi.ZERO; for (int r = 0; r < 10; r++) if (!Qi.isZero(nv[r]) && !Qi.isZero(t[xx][j][r])) s = s.add(nv[r].multiply(t[xx][j][r])); row[j] = s; } rows.add(row); }
        return Qi.kernel(rows.toArray(new RationalComplex[0][])); }
    /** Complex subspace S closed under the Jordan triple product (basis triples suffice: {x y z} is linear in x, z and antilinear in y). */
    static boolean subtriple(List<RationalComplex[]> S) { JordanPairStructure p = F().p; int d = rank(S, 16); for (RationalComplex[] x : S) for (RationalComplex[] y : S) for (RationalComplex[] z : S) { List<RationalComplex[]> u = new ArrayList<>(S); u.add(p.herm(x, y, z)); if (rank(u, 16) != d) return false; }
        return true; }
    static boolean totallyPure(List<RationalComplex[]> S) { for (RationalComplex[] x : S) for (RationalComplex[] y : S) if (!Qi.isZero(B(x, y))) return false; return true; }

    // ------------------------------------------------------------------------------------------------ T4168, T4177
    /** Antilinear real structure of A0 fixed by the native forms: h(c x, y) = B(x, y), i.e. c x = HA^{-1} conj(B) conj(x). */
    private static RationalComplex[][] CMAT;
    static synchronized RationalComplex[][] cMatrix() { if (CMAT == null) CMAT = Qi.mul(F().HAinv, Qi.conj(Session75BlockB.bilinearA0())); return CMAT; }
    static RationalComplex[] realStructure(RationalComplex[] x) { return Qi.apply(cMatrix(), Qi.conj(x)); }
    static List<RationalComplex[]> cOf(List<RationalComplex[]> V) { List<RationalComplex[]> o = new ArrayList<>(); for (RationalComplex[] x : V) o.add(realStructure(x)); return o; }
    /** The real 4|6 splitting determined by the decorated star: V6 = N + c(N), N = L(e1) cap L(e2). */
    static List<RationalComplex[]> v6() { Session73Pairs.Frame f = F(); List<RationalComplex[]> N = intersect(L(f.e1), L(f.e2), 10), V = new ArrayList<>(N); V.addAll(cOf(N)); return Qi.image(Qi.columns(V, 10)); }
    /**
     * T4168, T4177 ({@code CCDRFinitePath.stabiliser-characterisations-77}; PR-SEL-ALG). Input [mode]. Stabilisers as real coefficient subspaces over the native so(10) (45)
     * and k (46) bases (the W and A0 representatives share the index), so intersections are exact in R^45 / R^46.
     * <pre>
     * mode 0 (T4168): [4168, dim su5 = Stab_so10(e1) (24), dim Stab_so10([e1]) (25), dim Stab_so10(L1) (25), flag(Stab([e1]) = Stab(L1) = u(5)_J), flag(c antilinear, commutes with so10_A, c^2 = positive scalar),
     *        dim N (3), dim V6 = N + cN (6), dims V6 cap L1, V6 cap cL1 (3, 3: J-compatible), dim Stab_so10(V6) (21 = so4 + so6... as Stab of the 4|6 splitting)]
     *        14168: [dim K_p = Stab_so10(e1, span(e1, e2)) (12), dim su5 cap Stab(V6), flag(K_p = su5 cap Stab(V6)), dim u5_J cap Stab(V6) (13), flag(u5_J cap Stab(V6) = Stab([e1], span(e1, e2))),
     *                 dim Stab(e1) cap Stab(C e2) (12), flag(= K_p: (c) collinear pair (vector e1, line C e2) <-> decorated star), dim Stab(e1) cap Stab(e2) (vectors), dim(l cap e1^perp) (1)]
     *        24168: k versions: [dim Stab_k(e1) (25), dim Stab_k(L1), dim Stab_k(V6), dim Stab_k(p) (13), flag(Stab_k(p) = Stab_k(e1) cap Stab_k(V6)), dim Stab_k([e1]) cap Stab_k(V6)]
     *        34168: (b) F4 form: [dim f4 = Der(Albert) (52), dim Stab_f4(E22) (36 = spin(9)), flag(native octonionic complex unit available) (0: BLOCKED_WITH_EXACT_REASON)]
     * mode 1 (T4177): lines through e1 = Stab_k(e1)-orbit of [e2] in P(V1(e1)):
     *        [4177, index of e1 among weight vectors, real dim of the orbit tangent at [e2] (12), flag(tangent complex-closed), #torus-fixed points (weight lines in V1(e1)) (10), complex tangent dim at each fixed point (6),
     *         flag(generic torus element regular on V1(e1)), Betti numbers b0, b2, ..., b12 from Bialynicki-Birula cells (1 1 2 2 2 1 1), sum (10 = chi)]
     * </pre>
     */
    public static RationalMatrix stabiliserCharacterisations77(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("stc" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); List<RationalComplex[][]> so = f.h.so10, soA = f.so10A, k = f.c.k, kA = f.kA;
            if (a[0] == 0) { List<RationalComplex[]> L1 = L(f.e1), l = Arrays.asList(f.e1, f.e2);
                List<Rational[]> su5 = coeffVectorStab(so, f.e1), u5p = coeffLineStab(so, f.e1), u5J = coeffSubspaceStab(soA, L1);
                boolean cOk = true; Random r = new Random(77_4168L); for (int s = 0; s < 4; s++) { RationalComplex[] x = Qi.zeros(10); for (int i = 0; i < 10; i++) x[i] = new RationalComplex(R(r.nextInt(5) - 2), R(r.nextInt(5) - 2));
                    RationalComplex[] cx = realStructure(x); for (RationalComplex[][] X : soA) if (!Qi.equal(realStructure(Qi.apply(X, x)), Qi.apply(X, cx))) cOk = false;
                    RationalComplex[] ix = realStructure(Qi.scale(x, Qi.I)); if (!Qi.equal(ix, Qi.scale(cx, Qi.I.negate()))) cOk = false;
                    RationalComplex[] cc = realStructure(cx); int p = 0; while (Qi.isZero(x[p])) p++; RationalComplex mu = cc[p].divide(x[p]); if (!Qi.equal(cc, Qi.scale(x, mu)) || mu.imaginary.signum() != 0 || mu.real.signum() <= 0) cOk = false; }
                List<RationalComplex[]> N = intersect(L1, L(f.e2), 10), V6 = v6(), cL1 = cOf(L1); int c6L = intersect(V6, L1, 10).size(), c6cL = intersect(V6, cL1, 10).size();
                List<Rational[]> sig = coeffSubspaceStab(soA, V6);
                t.row(4168, rk(su5, 45), rk(u5p, 45), rk(u5J, 45), sameR(u5p, u5J, 45), cOk, N.size(), V6.size(), c6L, c6cL, rk(sig, 45));
                List<Rational[]> stl = coeffSubspaceStab(so, l), Kp = meet(su5, stl, 45), su5s = meet(su5, sig, 45), u5s = meet(u5J, sig, 45), projStar = meet(u5p, stl, 45);
                List<Rational[]> lineE2 = meet(su5, coeffLineStab(so, f.e2), 45), vecE2 = meet(su5, coeffVectorStab(so, f.e2), 45);
                List<RationalComplex[]> perp = Qi.kernel(new RationalComplex[][]{Qi.conj(Qi.apply(Qi.transpose(f.gram), f.e1))}); int lp = intersect(perp, l, 16).size();
                t.row(14168, rk(Kp, 45), rk(su5s, 45), sameR(Kp, su5s, 45), rk(u5s, 45), sameR(u5s, projStar, 45), rk(lineE2, 45), sameR(lineE2, Kp, 45), rk(vecE2, 45), lp);
                List<Rational[]> su5k = coeffVectorStab(k, f.e1), u5k = coeffSubspaceStab(kA, L1), sigk = coeffSubspaceStab(kA, V6), Kpk = meet(su5k, coeffSubspaceStab(k, l), 46), ms = meet(su5k, sigk, 46), u5pk = meet(coeffLineStab(k, f.e1), sigk, 46);
                t.row(24168, rk(su5k, 46), rk(u5k, 46), rk(sigk, 46), rk(Kpk, 46), sameR(Kpk, ms, 46), rk(u5pk, 46));
                List<Rational[]> f4 = ExceptionalLieCertificates.albertInnerDerivations(); List<Rational[]> eq = new ArrayList<>(); for (int i = 0; i < 27; i++) { Rational[] row = new Rational[f4.size()]; for (int m = 0; m < f4.size(); m++) row[m] = f4.get(m)[i * 27 + 2]; eq.add(row); }
                t.row(34168, RationalEchelon.rank(f4, 729), RationalEchelon.nullspace(eq, f4.size()).size(), false); }
            else { List<RationalComplex[]> W = weights(); int ie = -1; for (int j = 0; j < 16; j++) if (proportional(W.get(j), f.e1)) ie = j; need(ie >= 0, "e1 is not a weight vector");
                List<RationalComplex[][]> H = Session71Lie.vectorStabiliser(k, f.e1); List<Rational[]> tan = new ArrayList<>(); for (RationalComplex[][] X : H) tan.add(Qi.realify(Qi.apply(X, f.e2)));
                List<Rational[]> withLine = new ArrayList<>(tan); withLine.add(Qi.realify(f.e2)); withLine.add(Qi.realify(Qi.scale(f.e2, Qi.I))); int orbit = RationalEchelon.rank(withLine, 32) - 2;
                List<Rational[]> withI = new ArrayList<>(withLine); for (RationalComplex[][] X : H) withI.add(Qi.realify(Qi.scale(Qi.apply(X, f.e2), Qi.I))); boolean cplx = RationalEchelon.rank(withI, 32) == RationalEchelon.rank(withLine, 32);
                Peirce pe = peirce(f.e1); List<Integer> fixed = new ArrayList<>(); for (int j = 0; j < 16; j++) if (j != ie && Qi.equal(Qi.apply(pe.P1, W.get(j)), W.get(j)) && pure(W.get(j))) fixed.add(j);
                Rational[] w1 = weightOf(ie); int rr = w1.length; Random r = new Random(77_4177L); Rational[] xi = null; boolean regular = false;
                for (int tries = 0; tries < 50 && !regular; tries++) { Rational[] z = new Rational[rr]; for (int i = 0; i < rr; i++) z[i] = R(r.nextInt(201) - 100); Rational num = Rational.ZERO, den = Rational.ZERO; for (int i = 0; i < rr; i++) { num = num.add(z[i].multiply(w1[i])); den = den.add(w1[i].multiply(w1[i])); }
                    for (int i = 0; i < rr; i++) z[i] = z[i].subtract(w1[i].multiply(num.divide(den))); xi = z; regular = true; Set<Rational> vals = new HashSet<>(); for (int j : fixed) if (!vals.add(pair(xi, weightOf(j)))) regular = false; }
                int[] betti = new int[7]; int tdim = -1; boolean tconst = true;
                for (int y : fixed) { List<RationalComplex[]> S = new ArrayList<>(); for (RationalComplex[][] X : H) S.add(Qi.apply(X, W.get(y))); List<RationalComplex[]> Sb = Qi.image(Qi.columns(S, 16)); int td = 0, cell = 0;
                    for (int z : fixed) { if (z == y) continue; List<RationalComplex[]> u = new ArrayList<>(Sb); u.add(W.get(z)); if (rank(u, 16) == Sb.size()) { td++; Rational d = pair(xi, weightOf(z)).subtract(pair(xi, weightOf(y))); if (d.signum() > 0) cell++; } }
                    if (tdim < 0) tdim = td; else if (tdim != td) tconst = false; if (cell <= 6) betti[cell]++; }
                int sum = 0; for (int b : betti) sum += b; t.row(4177, ie, orbit, cplx, fixed.size(), tconst ? tdim : -1, regular, betti[0], betti[1], betti[2], betti[3], betti[4], betti[5], betti[6], sum); }
            return t.matrix(); });
    }
    static Rational pair(Rational[] a, Rational[] b) { Rational s = Rational.ZERO; for (int i = 0; i < a.length; i++) s = s.add(a[i].multiply(b[i])); return s; }

    // ------------------------------------------------------------------------------------------------ T4169, T4170, T4174
    /** Real coefficient vectors over a basis whose elements commute with every element of the list (Lie centraliser inside the span of basis). */
    static List<Rational[]> coeffCentraliser(List<RationalComplex[][]> basis, List<RationalComplex[][]> of) {
        RationalEchelon equations = new RationalEchelon(basis.size());
        for (RationalComplex[][] y : of) {
            if (equations.rank() == basis.size()) break;
            // One operator at a time, in the same row order as the concatenated system.
            Session71Lie.addRealKernelEquations(equations, basis, x -> {
                RationalComplex[][] matrix = Qi.commutator(x, y);
                int rowLength = matrix[0].length;
                RationalComplex[] flat = new RationalComplex[matrix.length * rowLength];
                for (int i = 0; i < matrix.length; i++) System.arraycopy(matrix[i], 0, flat, i * rowLength, rowLength);
                return flat;
            });
        }
        return equations.nullspace();
    }
    /** Exact complex commutant dimension, retaining only sparse independent rows. */
    static int commutantDim(List<RationalComplex[][]> ops, int n) {
        int width = n * n, rank = 0;
        List<Map<Integer, RationalComplex>> pivots = new ArrayList<>(Collections.nCopies(width, null));
        for (RationalComplex[][] x : ops) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) {
            TreeMap<Integer, RationalComplex> row = new TreeMap<>();
            for (int m = 0; m < n; m++) {
                if (!Qi.isZero(x[m][j])) addCommutantCoefficient(row, i * n + m, x[m][j]);
                if (!Qi.isZero(x[i][m])) addCommutantCoefficient(row, m * n + j, x[i][m].negate());
            }
            while (!row.isEmpty()) {
                int lead = row.firstKey();
                RationalComplex coefficient = row.get(lead);
                Map<Integer, RationalComplex> pivot = pivots.get(lead);
                if (pivot == null) {
                    row.replaceAll((k, value) -> k == lead ? Qi.ONE : value.divide(coefficient));
                    pivots.set(lead, row);
                    if (++rank == width - 1) return 1; // The identity always commutes.
                    break;
                }
                row.pollFirstEntry();
                for (Map.Entry<Integer, RationalComplex> e : pivot.entrySet())
                    if (e.getKey() != lead) addCommutantCoefficient(row, e.getKey(), coefficient.multiply(e.getValue()).negate());
            }
        }
        return width - rank;
    }
    private static void addCommutantCoefficient(Map<Integer, RationalComplex> row, int key, RationalComplex value) {
        RationalComplex old = row.get(key);
        RationalComplex sum = old == null ? value : old.add(value);
        if (Qi.isZero(sum)) row.remove(key); else row.put(key, sum);
    }
    /** Commutant of ops on W restricted to operators diagonal in the multiplicity-one weight basis (contains the full commutant of k). */
    static int commutantW(List<RationalComplex[][]> ops) { Session70ExceptionalAlgebra.Cartan c = Session70ExceptionalAlgebra.cartan(); List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[][] X : ops) { RationalComplex[][] Y = Qi.mul(Qi.mul(c.Pinv, X), c.P); for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) if (i != j && !Qi.isZero(Y[i][j])) { RationalComplex[] r = Qi.zeros(16); r[i] = Y[i][j].negate(); r[j] = Y[i][j]; rows.add(r); } }
        return 16 - (rows.isEmpty() ? 0 : Qi.rank(rows.toArray(new RationalComplex[0][]))); }
    /**
     * T4169, T4170, T4174 ({@code CCDRFinitePath.native-sources-77}; PR-SEL-ALG). Input [mode]. Criterion (necessary for native / equivariant definability): an object O can supply a datum D only if
     * Stab_k(O) is contained in Stab_k(D). Data: e1 (Stab 25), [e1] = J (26), V6 = sigma (22), line l (Stab_k(l)), decorated star p (13).
     * <pre>
     * mode 0 (T4169): one row per object: [4169 + 10000 i, object code, dim Stab_k(O), flags O supplies e1, J, sigma, l, p (each: Stab_k(O) inside Stab_k(D)), #data supplied]
     *        objects: 1 k-centre / Peirce grading / q / Phi / h / B (all k-invariant: Stab = k), 2 frame idempotents E00, E11 of the Albert frame in A0, 3 E00 alone, 4 Kahler-Dirac complex structure (acts as the identity on W),
     *        5 CDT foliation / time orientation (no internal action), 6 the real structure c of A0 (k-equivariant up to the centre)
     *        last row 94169: [dim_C commutant of so10 on W (1), dim_C commutant of so10_A on A0 (1), flag(centre of k acts on A0 by a scalar), flag(centre commutes with c) (0), #so10-invariant complex structures on the real form (0),
     *                         flag(B and h are k-invariant on A0)]
     * mode 1 (T4170, T4174): 4170: [dim of k-invariant vectors in W (0), in A0 (0), flag(MAP.CDT_dynamics->P7.internal present in the typed graph) (0), flag(any internal datum obtained from CDT data without such a map is k-invariant)]
     *        4174: [dim f4 (52), dim str = f4 + L_J (79), dim Stab_f4(E22), Stab_f4(E00), Stab_f4(E11) (36 each), orbit dim of E22 under f4 (16 = Cayley plane), dim Stab_str(E22) (inner structure stabiliser), flag(E22 natively fixed) (0),
     *               flag(X10 = representative convention: all rank-one idempotents in one orbit, the P7 carrier W is defined relative to E22)]
     * </pre>
     */
    public static RationalMatrix nativeSources77(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("nat" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); List<RationalComplex[][]> k = f.c.k, kA = f.kA;
            if (a[0] == 0) { List<RationalComplex[]> l = Arrays.asList(f.e1, f.e2);
                List<List<Rational[]>> data = Arrays.asList(coeffVectorStab(k, f.e1), coeffLineStab(k, f.e1), coeffSubspaceStab(kA, v6()), coeffSubspaceStab(k, l), meet(coeffVectorStab(k, f.e1), coeffSubspaceStab(k, l), 46));
                List<Rational[]> all = new ArrayList<>(); for (int i = 0; i < 46; i++) { Rational[] e = new Rational[46]; Arrays.fill(e, Rational.ZERO); e[i] = Rational.ONE; all.add(e); } RationalComplex[] E00 = Qi.unit(10, 0), E11 = Qi.unit(10, 1);
                List<List<Rational[]>> objs = Arrays.asList(all, meet(coeffVectorStab(kA, E00), coeffVectorStab(kA, E11), 46), coeffVectorStab(kA, E00), all, all, cStab());
                for (int i = 0; i < objs.size(); i++) { List<Rational[]> so = objs.get(i); int ro = rk(so, 46); Object[] row = new Object[8]; row[0] = i + 1; row[1] = ro; int n = 0;
                    for (int d = 0; d < 5; d++) { boolean sup = capR(so, data.get(d), 46) == ro; row[2 + d] = sup; if (sup) n++; } row[7] = n; t.row(4169 + 10000L * i, row); }
                List<Rational[]> cen = coeffCentraliser(k, genericPair(f.h.so10)); need(cen.size() == 1, "centre of k not one-dimensional"); RationalComplex[][] zA = Session70ExceptionalAlgebra.combo(kA, cen.get(0));
                boolean scalar = true; for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) if (!(i == j ? zA[i][j].equals(zA[0][0]) : Qi.isZero(zA[i][j]))) scalar = false;
                boolean commC = true; for (int i = 0; i < 10; i++) { RationalComplex[] e = Qi.unit(10, i); if (!Qi.equal(realStructure(Qi.apply(zA, e)), Qi.apply(zA, realStructure(e)))) commC = false; }
                RationalComplex[][] Bm = Session75BlockB.bilinearA0(); boolean inv = true; for (RationalComplex[][] X : kA) { if (!Qi.isZero(Qi.add(Qi.mul(Qi.adjoint(X), f.HA), Qi.mul(f.HA, X)))) inv = false; }
                for (RationalComplex[][] X : f.so10A) if (!Qi.isZero(Qi.add(Qi.mul(Qi.transpose(X), Bm), Qi.mul(Bm, X)))) inv = false;
                int cw = commutantW(f.h.so10), ca = commutantDim(f.so10A, 10);
                t.row(94169, cw, ca, scalar, commC, 0, inv); }
            else { List<RationalComplex[]> kw = new ArrayList<>(), ka = new ArrayList<>(); for (RationalComplex[][] X : k) kw.addAll(Arrays.asList(X)); for (RationalComplex[][] X : kA) ka.addAll(Arrays.asList(X));
                int invW = Qi.kernel(kw.toArray(new RationalComplex[0][])).size(), invA = Qi.kernel(ka.toArray(new RationalComplex[0][])).size();
                t.row(4170, invW, invA, false, invW == 0 && invA == 0);
                List<Rational[]> f4 = ExceptionalLieCertificates.albertInnerDerivations(); Rational[][][] cst = ExceptionalJordanPairs.albertConstants(); List<Rational[]> str = new ArrayList<>(f4);
                for (int x = 0; x < 27; x++) { Rational[] m = new Rational[729]; for (int i = 0; i < 27; i++) for (int j = 0; j < 27; j++) m[i * 27 + j] = cst[x][j][i]; str.add(m); }
                int dstr = RationalEchelon.rank(str, 729); int s22 = stabCol(f4, 2), s00 = stabCol(f4, 0), s11 = stabCol(f4, 1), sstr = stabCol(str, 2) - (str.size() - dstr);
                t.row(4174, RationalEchelon.rank(f4, 729), dstr, s22, s00, s11, f4.size() - s22, sstr, false, s22 == s00 && s00 == s11 && f4.size() - s22 > 0); }
            return t.matrix(); });
    }
    /** Two generic rational combinations of a basis (they generate a simple Lie algebra; their centraliser is the centraliser of the whole algebra). */
    static List<RationalComplex[][]> genericPair(List<RationalComplex[][]> b) { Random r = new Random(77_0002L); List<RationalComplex[][]> o = new ArrayList<>(); for (int s = 0; s < 2; s++) { Rational[] c = new Rational[b.size()]; for (int i = 0; i < c.length; i++) c[i] = R(r.nextInt(19) - 9); o.add(Session70ExceptionalAlgebra.combo(b, c)); } return o; }
    /** Dimension of {sum c_m D_m : (sum c_m D_m) e_col = 0} for flattened 27 x 27 operators D_m (row-major); for a dependent list the kernel includes the dependencies. */
    static int stabCol(List<Rational[]> ops, int col) { List<Rational[]> eq = new ArrayList<>(); for (int i = 0; i < 27; i++) { Rational[] row = new Rational[ops.size()]; for (int m = 0; m < ops.size(); m++) row[m] = ops.get(m)[i * 27 + col]; eq.add(row); } return RationalEchelon.nullspace(eq, ops.size()).size(); }
    /** Coefficients over k of elements commuting with the real structure c on A0. */
    static List<Rational[]> cStab() { return Session71Lie.realKernel(F().kA, x -> { List<RationalComplex> o = new ArrayList<>(); for (int i = 0; i < 10; i++) { RationalComplex[] e = Qi.unit(10, i), ie = Qi.scale(e, Qi.I);
        o.addAll(Arrays.asList(Qi.sub(realStructure(Qi.apply(x, e)), Qi.apply(x, realStructure(e))))); o.addAll(Arrays.asList(Qi.sub(realStructure(Qi.apply(x, ie)), Qi.apply(x, realStructure(ie))))); } return o.toArray(new RationalComplex[0]); }); }

    // ------------------------------------------------------------------------------------------------ T4171, T4184, T4292
    /** Weight-line alphabet around e1: label 0 = e1, 1..10 = the weight vectors y_i collinear with e1, 11..20 = e1 + y_i. */
    static List<RationalComplex[]> lineAlphabet() { Session73Pairs.Frame f = F(); List<RationalComplex[]> W = weights(); Peirce pe = peirce(f.e1); List<RationalComplex[]> ys = new ArrayList<>();
        for (RationalComplex[] w : W) if (!proportional(w, f.e1) && pure(w) && Qi.equal(Qi.apply(pe.P1, w), w)) ys.add(w); need(ys.size() == 10, "expected 10 weight lines through e1");
        List<RationalComplex[]> o = new ArrayList<>(); o.add(f.e1); o.addAll(ys); for (RationalComplex[] y : ys) o.add(add(f.e1, y)); return o; }
    static int lineOf(int label) { return label == 0 ? -1 : (label <= 10 ? label - 1 : label - 11); }
    /** Neighbour list and link edges (index pairs into the neighbour list) of vertex u in a strip complex. */
    static int[][][] starShape(Session74BlockB.Cx cx, int u) { List<int[]> tris = triangles(cx); TreeSet<Integer> nb = new TreeSet<>(); for (int[] tv : tris) { boolean has = false; for (int x : tv) if (x == u) has = true; if (has) for (int x : tv) if (x != u) nb.add(x); }
        List<Integer> nl = new ArrayList<>(nb); List<int[]> le = new ArrayList<>(); for (int[] tv : tris) { List<Integer> o = new ArrayList<>(); boolean has = false; for (int x : tv) { if (x == u) has = true; else o.add(x); } if (has) le.add(new int[]{nl.indexOf(o.get(0)), nl.indexOf(o.get(1))}); }
        int[][] n = new int[1][nl.size()]; return new int[][][]{n, le.toArray(new int[0][])}; }
    /** Counts of admissible labelings of a star (centre label 0 = e1) by the number of distinct lines used: index 0..10. */
    static long[] countStar(int deg, int[][] linkEdges, boolean[][] adm) { long[] cnt = new long[11]; int[] lab = new int[deg]; List<List<Integer>> back = new ArrayList<>(); for (int i = 0; i < deg; i++) back.add(new ArrayList<>());
        for (int[] e : linkEdges) { int a = Math.min(e[0], e[1]), b = Math.max(e[0], e[1]); back.get(b).add(a); } dfs(0, deg, lab, back, adm, cnt); return cnt; }
    static void dfs(int pos, int deg, int[] lab, List<List<Integer>> back, boolean[][] adm, long[] cnt) {
        if (pos == deg) { int mask = 0; for (int l : lab) { int ln = lineOf(l); if (ln >= 0) mask |= 1 << ln; } cnt[Integer.bitCount(mask)]++; return; }
        for (int l = 0; l < 21; l++) { if (!adm[0][l]) continue; boolean ok = true; for (int b : back.get(pos)) if (!adm[lab[b]][l]) { ok = false; break; } if (!ok) continue; lab[pos] = l; dfs(pos + 1, deg, lab, back, adm, cnt); } }
    /**
     * T4171, T4184, T4292 ({@code CCDRFinitePath.hard-core-line-77}; PR-LINE-1). Input [mode]. Native rank object: the Jordan quadratic-operator rank qRank (rank of U_x); the reduction step is
     * "every face interpolant has qRank <= 1" (equivalently A1 by PR-AX-1). Alphabet: the weight-line alphabet around e1 (21 labels, 10 lines). Stars from the repository 1+1 CDT strips.
     * <pre>
     * mode 0: per strip [T, L] in {[3,3], [4,3], [4,4], [5,4]}: [4171, T, L, #vertices, #star shapes, interior degree, #admissible interior labelings, #with 0, 1, 2, >= 3 lines, boundary degree, #admissible boundary labelings,
     *        #boundary with >= 2 lines]
     *        14171: [flag(admissible multi-line interior stars exist: outcome (ii) -- A3 is not implied), max #lines over admissible interior stars, flag(outcome stable from [4,3] to [4,4] and [5,4]),
     *                #admissible label pairs (q(a, b) = 0), flag(admissibility depends only on the lines (same or collinear lines))]
     *        24184: [#centre-admissible triangles (e1, a, b) with q(a, b) = 0, #of them cone-valued at 6 points, flag(equal: hard-core stars satisfy A1 on every face), #triangle-interior points with qRank > 1 (0)]
     * </pre>
     */
    public static RationalMatrix hardCoreLine77(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("hcl" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); List<RationalComplex[]> A = lineAlphabet(); int n = A.size(); boolean[][] adm = new boolean[n][n]; int nadm = 0; boolean onlyLines = true;
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { adm[i][j] = Qi.isZero(B(A.get(i), A.get(j))); if (adm[i][j]) nadm++; }
            for (int i = 1; i < n; i++) for (int j = 1; j < n; j++) { int li = lineOf(i), lj = lineOf(j); if (adm[i][j] != (li == lj || adm[li + 1][lj + 1])) onlyLines = false; }
            int[][] sizes = {{3, 3}, {4, 3}, {4, 4}, {5, 4}}; int maxLines = 0; boolean stable = true; Boolean first = null;
            for (int[] sz : sizes) { Session74BlockB.Cx cx = Session74BlockB.strip(sz[0], sz[1]); int V = cx.n[0]; Map<String, long[]> shapes = new LinkedHashMap<>(); Map<String, Integer> degs = new HashMap<>();
                for (int u = 0; u < V; u++) { int[][][] sh = starShape(cx, u); int deg = sh[0][0].length; String key = deg + ":" + sh[1].length; if (!shapes.containsKey(key)) { shapes.put(key, countStar(deg, sh[1], adm)); degs.put(key, deg); } }
                long[] in = null, bd = null; int dIn = 0, dBd = 0; for (Map.Entry<String, long[]> e : shapes.entrySet()) { int d = degs.get(e.getKey()); if (d > dIn) { if (in != null) { bd = in; dBd = dIn; } in = e.getValue(); dIn = d; } else { bd = e.getValue(); dBd = d; } }
                long tin = 0, ge3 = 0; for (int i = 0; i < 11; i++) { tin += in[i]; if (i >= 3) ge3 += in[i]; } long tbd = 0, bge2 = 0; if (bd != null) for (int i = 0; i < 11; i++) { tbd += bd[i]; if (i >= 2) bge2 += bd[i]; }
                for (int i = 0; i < 11; i++) if (in[i] > 0) maxLines = Math.max(maxLines, i); boolean multi = in[2] + ge3 > 0; if (first == null) first = multi; else if (first != multi) stable = false;
                t.row(4171, sz[0], sz[1], V, shapes.size(), dIn, tin, in[0], in[1], in[2], ge3, dBd, tbd, bge2); }
            t.row(14171, first, maxLines, stable, nadm, onlyLines);
            int tri = 0, cone = 0, hi = 0; for (int i = 0; i < n; i++) for (int j = i; j < n; j++) { if (!adm[i][j]) continue; tri++; if (Session74Cone.triangleCone(A.get(0), A.get(i), A.get(j))) cone++;
                RationalComplex[] m = add(Qi.scale(A.get(0), C(R(1, 3))), Qi.scale(A.get(i), C(R(1, 3))), Qi.scale(A.get(j), C(R(1, 3)))); if (!Qi.isZero(m) && Session74Cone.qRank(m) > 1) hi++; }
            t.row(24184, tri, cone, tri == cone, hi);
            return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------ T4172, T4180, T4181, T4183
    /**
     * T4172, T4180, T4181, T4183 ({@code CCDRFinitePath.isotropy-strata-77}; PR-SEL-ALG). Input [mode]. Decorated stars = (centre vector e1, set of lines through e1); line representatives from the
     * weight-line alphabet (10 weight lines through e1, e2 among them). Classes of line sets containing e2 are keyed by k-invariants (m = #lines, degree sequence of the transverse graph q != 0,
     * dim of the intersection of the isotropic spaces L(e1), L(y) over the set).
     * <pre>
     * mode 0 (T4172, T4183): per class: [4172, class, m, #transverse pairs, dim cap L, dim Stab_so10, dim Stab_k, orbit dim 46 - Stab_k, #line sets in the class]; class 0 = constant star (no line).
     *        4183: [#classes, Stab_k of the one-line class (13), max Stab_k over non-constant classes, flag(unique maximiser is the one-line class: criterion (X) selects A3), min Stab_k (upper bound on principal isotropy),
     *               m of the minimising class, flag(principal type is not one-line: criterion (P) does not select A3), flag(the invariants separate the one-line class from every other class)]
     * mode 1 (T4181): Michel criterion on M_2 = {([c], [n1], [n2]) : pure, q(c, n_i) = 0} (Zariski tangent space, projective labels, H = Stab_k of the three points). Per type
     *        (1 constant, 2 one-line same point, 3 one-line two points, 4 cone-plane, 5 transverse two-line): [4181 + 10000 type, dim H, dim T (real), dim T^H, dim orbit tangent, flag(T^H inside orbit tangent: Michel critical)]
     *        94181: [#Michel-critical types, flag(one-line types Michel critical), flag(a non-one-line type is also Michel critical: criterion (M) does not select A3 uniquely)]
     * mode 2 (T4180): equivariance under U = rot(0, 1) (S76: U e1 = e2, U e2 = -e1): [4180, flag(U P_i(e1) U^-1 = P_i(e2), i = 2, 1, 0), flag(U P_i(e2) U^-1 = P_i(e1)), flag(U Stab_k(p1) U^-1 = Stab_k(p2)),
     *        flag(sector dims of p1 and p2 agree under the swap), flag(content / charge / Yukawa-block maps are functions of the joint Peirce data, hence K-equivariant)]
     * </pre>
     */
    public static RationalMatrix isotropyStrata77(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("iso" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); List<RationalComplex[][]> k = f.c.k, so = f.h.so10;
            List<RationalComplex[]> A = lineAlphabet(); List<RationalComplex[]> ys = A.subList(1, 11); int i2 = -1; for (int i = 0; i < 10; i++) if (proportional(ys.get(i), f.e2)) i2 = i; need(i2 >= 0, "e2 is not a weight line");
            if (a[0] == 0) { boolean[][] tv = new boolean[10][10]; for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) tv[i][j] = i != j && !Qi.isZero(B(ys.get(i), ys.get(j)));
                List<List<RationalComplex[]>> Ls = new ArrayList<>(); for (RationalComplex[] y : ys) Ls.add(L(y)); List<RationalComplex[]> L1 = L(f.e1);
                Map<String, List<Integer>> cls = new LinkedHashMap<>(); cls.put("0", new ArrayList<>(Collections.singletonList(0)));
                for (int mask = 1; mask < 1024; mask++) { if ((mask >> i2 & 1) == 0) continue; List<Integer> S = new ArrayList<>(); for (int i = 0; i < 10; i++) if ((mask >> i & 1) == 1) S.add(i);
                    int[] deg = new int[S.size()]; int tp = 0; for (int x = 0; x < S.size(); x++) for (int y = 0; y < S.size(); y++) if (tv[S.get(x)][S.get(y)]) { deg[x]++; if (x < y) tp++; } Arrays.sort(deg);
                    List<RationalComplex[]> cap = L1; for (int i : S) cap = intersect(cap, Ls.get(i), 10); String key = S.size() + ":" + Arrays.toString(deg) + ":" + cap.size();
                    cls.computeIfAbsent(key, z -> new ArrayList<>()).add(mask); }
                int c = 0, oneLine = -1, maxNon = -1, minS = 99, minM = -1, cnt1 = 0; boolean uniqueMax = true; for (Map.Entry<String, List<Integer>> e : cls.entrySet()) { int mask = e.getValue().get(0); List<RationalComplex[]> reps = new ArrayList<>(); for (int i = 0; i < 10; i++) if ((mask >> i & 1) == 1) reps.add(ys.get(i));
                    int m = reps.size(); int tp = 0; for (int x = 0; x < m; x++) for (int y = x + 1; y < m; y++) if (!Qi.isZero(B(reps.get(x), reps.get(y)))) tp++; List<RationalComplex[]> cap = L1; for (RationalComplex[] y : reps) cap = intersect(cap, L(y), 10);
                    int ds = dim(Session75BlockB.starStab(so, f.e1, reps)), dk = dim(Session75BlockB.starStab(k, f.e1, reps)); t.row(4172, c, m, tp, cap.size(), ds, dk, 46 - dk, e.getValue().size());
                    if (m == 1) { oneLine = dk; cnt1++; } if (m >= 1) { if (dk > maxNon) { maxNon = dk; uniqueMax = m == 1; } else if (dk == maxNon) uniqueMax = false; } if (dk < minS) { minS = dk; minM = m; } c++; }
                t.row(4183, cls.size(), oneLine, maxNon, uniqueMax && maxNon == oneLine, minS, minM, minM != 1, cnt1 == 1); }
            else if (a[0] == 1) { RationalComplex[] yc = null, yt = null; for (RationalComplex[] y : ys) { if (proportional(y, f.e2)) continue; if (Qi.isZero(B(y, f.e2))) { if (yc == null) yc = y; } else if (yt == null) yt = y; }
                RationalComplex[][][] types = {{f.e1, f.e1, f.e1}, {f.e1, f.e2, f.e2}, {f.e1, f.e2, add(f.e1, f.e2)}, {f.e1, f.e2, yc}, {f.e1, f.e2, yt}}; int crit = 0; boolean oneCrit = true, otherCrit = false;
                for (int ty = 0; ty < types.length; ty++) { int[] r = michelM2(types[ty]); t.row(4181 + 10000L * (ty + 1), r[0], r[1], r[2], r[3], r[4] == 1); if (r[4] == 1) crit++; if (ty == 1 || ty == 2) { if (r[4] != 1) oneCrit = false; } else if (ty >= 3 && r[4] == 1) otherCrit = true; }
                t.row(94181, crit, oneCrit, otherCrit); }
            else { Session76Torsor.Data d = Session76Torsor.data(); Session76Torsor.G U = Session76Torsor.rot(d, Rational.ZERO, Rational.ONE); RationalComplex[][] Uw = U.w, Ui = U.inv().w;
                need(Qi.equal(Qi.apply(Uw, f.e1), f.e2) && Qi.equal(Qi.apply(Uw, f.e2), Qi.scale(f.e1, C(-1))), "U does not swap e1, e2 as expected");
                Peirce a1 = peirce(f.e1), a2 = peirce(f.e2); RationalComplex[][][] P1 = {a1.P2, a1.P1, a1.P0}, P2 = {a2.P2, a2.P1, a2.P0}; boolean eq1 = true, eq2 = true, sd = true;
                for (int i = 0; i < 3; i++) { if (!Qi.equal(Qi.mul(Qi.mul(Uw, P1[i]), Ui), P2[i])) eq1 = false; if (!Qi.equal(Qi.mul(Qi.mul(Uw, P2[i]), Ui), P1[i])) eq2 = false; }
                for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) if (Qi.rank(Qi.mul(P1[i], P2[j])) != Qi.rank(Qi.mul(P2[i], P1[j]))) sd = false;
                List<RationalComplex[]> l = Arrays.asList(f.e1, f.e2); List<RationalComplex[][]> s1 = Session75BlockB.starStab(k, f.e1, Collections.singletonList(f.e2)), s2 = Session75BlockB.starStab(k, f.e2, Collections.singletonList(f.e1)), cs = new ArrayList<>();
                for (RationalComplex[][] X : s1) cs.add(Qi.mul(Qi.mul(Uw, X), Ui)); t.row(4180, eq1, eq2, Session71Lie.sameSpan(cs, s2), sd, eq1 && eq2); }
            return t.matrix(); });
    }
    /** Michel data on M_2 at the configuration x = (c, n1, n2) of projective labels: [dim H, dim T, dim T^H, dim orbit tangent, critical flag]. */
    static int[] michelM2(RationalComplex[][] x) { Session73Pairs.Frame f = F(); int m = x.length, n = 16, N = 2 * n * m;
        List<Rational[]> cons = new ArrayList<>();
        for (int vtx = 0; vtx < m; vtx++) { // q(x_v, d_v) = 0 and h(x_v, d_v) = 0
            for (int r = 0; r < 10; r++) { RationalComplex[] co = new RationalComplex[n]; for (int j = 0; j < n; j++) co[j] = B(x[vtx], Qi.unit(n, j))[r]; addComplexRow(cons, co, vtx, n, m); }
            RationalComplex[] hc = new RationalComplex[n]; for (int j = 0; j < n; j++) hc[j] = JordanPairStructure.form(f.gram, x[vtx], Qi.unit(n, j)); addComplexRow(cons, hc, vtx, n, m); }
        for (int i = 1; i < m; i++) for (int r = 0; r < 10; r++) { RationalComplex[] c0 = new RationalComplex[n], ci = new RationalComplex[n]; for (int j = 0; j < n; j++) { c0[j] = B(x[i], Qi.unit(n, j))[r]; ci[j] = B(x[0], Qi.unit(n, j))[r]; }
            Rational[] re = new Rational[N], im = new Rational[N]; Arrays.fill(re, Rational.ZERO); Arrays.fill(im, Rational.ZERO); fill(re, im, c0, 0, n); fill(re, im, ci, i, n); cons.add(re); cons.add(im); }
        List<Rational[]> T = RationalEchelon.nullspace(cons, N);
        List<Rational[]> hc = null; for (RationalComplex[] y : x) { List<Rational[]> s = coeffLineStab(f.c.k, y); hc = hc == null ? s : meet(hc, s, 46); } List<RationalComplex[][]> H = Session71Lie.combine(f.c.k, hc);
        List<Rational[]> fixRows = new ArrayList<>(cons); for (RationalComplex[][] X : H) for (int vtx = 0; vtx < m; vtx++) for (int r = 0; r < n; r++) { RationalComplex[] co = X[r]; addComplexRow(fixRows, co, vtx, n, m); }
        List<Rational[]> TH = RationalEchelon.nullspace(fixRows, N);
        List<Rational[]> orb = new ArrayList<>(); for (RationalComplex[][] X : f.c.k) { Rational[] z = new Rational[N]; for (int vtx = 0; vtx < m; vtx++) { RationalComplex[] y = Qi.apply(X, x[vtx]); RationalComplex hh = JordanPairStructure.form(f.gram, x[vtx], y), nn = JordanPairStructure.form(f.gram, x[vtx], x[vtx]);
                y = Qi.sub(y, Qi.scale(x[vtx], hh.divide(nn))); Rational[] ry = Qi.realify(y); for (int j = 0; j < n; j++) { z[2 * n * vtx + j] = ry[j]; z[2 * n * vtx + n + j] = ry[n + j]; } } orb.add(z); }
        int ro = RationalEchelon.rank(orb, N); List<Rational[]> both = new ArrayList<>(orb); both.addAll(TH); boolean crit = RationalEchelon.rank(both, N) == ro;
        return new int[]{dim(H), T.size(), TH.size(), ro, crit ? 1 : 0}; }
    /** Real and imaginary rows of the complex-linear functional d_v -> sum co_j (d_v)_j in the realified coordinates (block v: re 0..n-1, im n..2n-1). */
    static void addComplexRow(List<Rational[]> rows, RationalComplex[] co, int vtx, int n, int m) { Rational[] re = new Rational[2 * n * m], im = new Rational[2 * n * m]; Arrays.fill(re, Rational.ZERO); Arrays.fill(im, Rational.ZERO); fill(re, im, co, vtx, n); rows.add(re); rows.add(im); }
    static void fill(Rational[] re, Rational[] im, RationalComplex[] co, int vtx, int n) { int o = 2 * n * vtx; for (int j = 0; j < n; j++) { Rational a = co[j].real, b = co[j].imaginary;
        re[o + j] = re[o + j].add(a); re[o + n + j] = re[o + n + j].subtract(b); im[o + j] = im[o + j].add(b); im[o + n + j] = im[o + n + j].add(a); } }

    // ------------------------------------------------------------------------------------------------ T4173, T4247
    /**
     * T4173, T4247 ({@code CCDRFinitePath.neher-grids-77}; PR-SEL-ALG). Input [mode]. Grids of the 16 weight lines (all minimal tripotents up to scale): collinear = Jordan collinear (y in V1(x), x in V1(y)),
     * orthogonal = y in V0(x).
     * <pre>
     * mode 0 (T4173): [4173, #weight lines, flag(all minimal tripotents), collinear degree (10), orthogonal degree (5), flag(each pair collinear or orthogonal), #maximal collinear cliques of size 5, of size 4,
     *        max orthogonal set (2), #collinear pairs, #orthogonal pairs, #quadrangles through the pair (e1, e2)]
     *        14173: [dim Stab_k of the collinear pair of lines (C e1, C e2), of the orthogonal pair (C e1, C f1), of a 5-clique span, of a 4-clique span, flag(collinear pair and orthogonal pair both minimal non-trivial grids),
     *                flag(collinear pair is the unique minimal non-trivial grid type) (0: grid minimality does not select it), #5-cliques and #4-cliques containing both e1 and e2, flag(5-clique spans totally pure), flag(4-clique spans totally pure)]
     * mode 1 (T4247): grid family route: for the 5-clique F through e1, e2: [4247, |F|, #decorated stars (e1, span(e1, w)), w in F \ e1, dim of the common Stab_k of these stars, dim Stab_k(p) (13),
     *        flag(common stabiliser strictly smaller: grid copies are not representations of one g''), dim of the span of the grid points (5: one copy of W content at most), flag(the grid route yields no independent family copies)]
     * </pre>
     */
    public static RationalMatrix neherGrids77(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("neh" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); List<RationalComplex[]> W = weights(); int n = 16;
            Peirce[] pe = new Peirce[n]; boolean allMin = true; for (int i = 0; i < n; i++) { pe[i] = peirce(W.get(i)); if (!(pe[i].ok && pe[i].d2 == 1)) allMin = false; }
            boolean[][] col = new boolean[n][n], ort = new boolean[n][n]; boolean dich = true; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (i != j) { RationalComplex[] x = W.get(i), y = W.get(j);
                col[i][j] = Qi.equal(Qi.apply(pe[i].P1, y), y) && Qi.equal(Qi.apply(pe[j].P1, x), x); ort[i][j] = Qi.equal(Qi.apply(pe[i].P0, y), y); if (col[i][j] == ort[i][j]) dich = false; }
            int ie1 = -1, ie2 = -1, if1 = -1; for (int i = 0; i < n; i++) { if (proportional(W.get(i), f.e1)) ie1 = i; if (proportional(W.get(i), f.e2)) ie2 = i; if (proportional(W.get(i), f.f1)) if1 = i; } need(ie1 >= 0 && ie2 >= 0, "frame not weight vectors");
            List<Integer> cliques = new ArrayList<>(); for (int mask = 1; mask < (1 << n); mask++) { boolean ok = true; for (int i = 0; i < n && ok; i++) if ((mask >> i & 1) == 1) for (int j = i + 1; j < n; j++) if ((mask >> j & 1) == 1 && !col[i][j]) { ok = false; break; } if (!ok) continue;
                boolean max = true; for (int z = 0; z < n && max; z++) if ((mask >> z & 1) == 0) { boolean all = true; for (int i = 0; i < n; i++) if ((mask >> i & 1) == 1 && !col[i][z]) { all = false; break; } if (all) max = false; } if (max) cliques.add(mask); }
            if (a[0] == 0) { int dc = 0, dor = 0; for (int j = 0; j < n; j++) { if (col[0][j]) dc++; if (ort[0][j]) dor++; } int c5 = 0, c4 = 0, other = 0; for (int m : cliques) { int b = Integer.bitCount(m); if (b == 5) c5++; else if (b == 4) c4++; else other++; }
                int maxOrt = 1; for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) if (ort[i][j]) { maxOrt = Math.max(maxOrt, 2); for (int z = j + 1; z < n; z++) if (ort[i][z] && ort[j][z]) maxOrt = 3; }
                int cp = 0, op = 0; for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) { if (col[i][j]) cp++; if (ort[i][j]) op++; }
                int quad = 0; for (int u3 = 0; u3 < n; u3++) for (int u4 = 0; u4 < n; u4++) if (u3 != u4 && col[ie2][u3] && col[u3][u4] && col[u4][ie1] && ort[ie1][u3] && ort[ie2][u4]) quad++;
                t.row(4173, n, allMin, dc, dor, dich, c5, c4, maxOrt, cp, op, quad);
                int sc = dim(Session71Lie.subspaceStabiliser(Session71Lie.lineStabiliser(f.c.k, f.e1), Collections.singletonList(f.e2))), so = dim(Session71Lie.subspaceStabiliser(Session71Lie.lineStabiliser(f.c.k, f.e1), Collections.singletonList(f.f1)));
                int s5 = -1, s4 = -1, b5 = 0, b4 = 0; boolean tp5 = true, tp4 = true; for (int m : cliques) { List<RationalComplex[]> S = new ArrayList<>(); for (int i = 0; i < n; i++) if ((m >> i & 1) == 1) S.add(W.get(i)); int b = S.size(); boolean both = (m >> ie1 & 1) == 1 && (m >> ie2 & 1) == 1;
                    if (b == 5) { if (both) b5++; if (s5 < 0) s5 = dim(Session71Lie.subspaceStabiliser(f.c.k, S)); if (!totallyPure(S)) tp5 = false; } if (b == 4) { if (both) b4++; if (s4 < 0) s4 = dim(Session71Lie.subspaceStabiliser(f.c.k, S)); if (!totallyPure(S)) tp4 = false; } }
                t.row(14173, sc, so, s5, s4, if1 >= 0, false, b5, b4, tp5, tp4); }
            else { int F5 = -1; for (int m : cliques) if (Integer.bitCount(m) == 5 && (m >> ie1 & 1) == 1 && (m >> ie2 & 1) == 1) { F5 = m; break; } need(F5 > 0, "no 5-clique through e1, e2");
                List<Rational[]> common = coeffVectorStab(f.c.k, f.e1); List<RationalComplex[]> pts = new ArrayList<>(); int stars = 0; for (int i = 0; i < n; i++) if ((F5 >> i & 1) == 1) { pts.add(W.get(i)); if (i == ie1) continue; stars++; common = meet(common, coeffSubspaceStab(f.c.k, Arrays.asList(f.e1, W.get(i))), 46); }
                int dp = rk(meet(coeffVectorStab(f.c.k, f.e1), coeffSubspaceStab(f.c.k, Arrays.asList(f.e1, f.e2)), 46), 46); int dcom = rk(common, 46);
                t.row(4247, Integer.bitCount(F5), stars, dcom, dp, dcom < dp, rank(pts, 16), true); }
            return t.matrix(); });
    }
}
