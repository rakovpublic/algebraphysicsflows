package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session77Base.*;
import static mathematics.jordan.Session81Annihilator.*;

/**
 * Session 81 Block B, Clifford-fold bridge (T4852-T4854, T4856, T4865-T4867; PR-CLF-1, PR-NATSRC-2). Four notions are kept apart: Clifford multiplication
 * M(n) : S+ -&gt; S- (a spinor map), the vector reflection r_n (only for g(n,n) != 0), Pin elements (invertible products of non-isotropic vectors) and Spin
 * elements (even products; a two-reflection lift acts on S+ by N(n2) M(n1)). An isotropic n gives nilpotent Clifford multiplication and is never a reflection.
 * <p>The fold plane is defined only for a valid non-isotropic pair. The native-map search is an invariant-theoretic computation (what K-equivariant data
 * can produce a vector, a 3-plane or a splitting of A0) plus the registered-source inventory scan done by the tests and the independent checker.
 */
public final class Session81Fold {
    private Session81Fold() {}

    /** A two-reflection realisation of the A1 edge (x, y): non-isotropic n1, n2 with N(n2) M(n1) x proportional to y (non-zero). Parameter lam rescales m1 -&gt; lam m1, m1' -&gt; m1'/lam. */
    static RationalComplex[][] realise(RationalComplex[] x, RationalComplex[] y, Rational lam) {
        List<RationalComplex[]> Lx = Session81Annihilator.L(x), Ly = Session81Annihilator.L(y), Nn = cap(Lx, Ly); need(Nn.size() == 3, "A1 edge: dim N = 3");
        List<RationalComplex[]> Mx = complement(Lx, Nn), My = complement(Ly, Nn); need(Mx.size() == 2 && My.size() == 2, "complements");
        RationalComplex[][] G = new RationalComplex[2][2]; for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) G[i][j] = gf(Mx.get(i), My.get(j));
        RationalComplex det = G[0][0].multiply(G[1][1]).subtract(G[0][1].multiply(G[1][0])); need(!Qi.isZero(det), "L_x / N and L_y / N paired by g");
        // dual basis m'_j with g(m_i, m'_j) = 1/2 delta_ij: m' = My * (G^{-1})^T / 2  -> column j of My G^{-1} scaled
        RationalComplex[][] Gi = {{G[1][1].divide(det), G[0][1].negate().divide(det)}, {G[1][0].negate().divide(det), G[0][0].divide(det)}};
        RationalComplex half = Qi.of(Rational.of(1, 2)); RationalComplex[][] md = new RationalComplex[2][];
        for (int j = 0; j < 2; j++) { RationalComplex[] v = Qi.zeros(10); for (int k = 0; k < 2; k++) v = Qi.add(v, Qi.scale(My.get(k), Gi[k][j])); md[j] = Qi.scale(v, half); }
        RationalComplex L = Qi.of(lam), Li = Qi.of(Rational.ONE.divide(lam));
        RationalComplex[] n1 = Qi.add(Qi.scale(Mx.get(0), L), Qi.scale(md[0], Li)), n2 = Qi.add(Mx.get(1), md[1]);
        return new RationalComplex[][]{n1, n2}; }
    static List<RationalComplex[]> complement(List<RationalComplex[]> big, List<RationalComplex[]> sub) { List<RationalComplex[]> o = new ArrayList<>(); List<RationalComplex[]> cur = new ArrayList<>(sub);
        for (RationalComplex[] v : big) { List<RationalComplex[]> t = new ArrayList<>(cur); t.add(v); if (rank(t, v.length) > rank(cur, v.length)) { cur = t; o.add(v); } } return o; }
    static List<RationalComplex[]> perp(List<RationalComplex[]> V) { RationalComplex[][] rows = new RationalComplex[V.size()][]; for (int i = 0; i < V.size(); i++) rows[i] = Qi.apply(Qi.transpose(cliff().g), V.get(i)); return Qi.kernel(rows); }
    /** [valid (g(n1,n1), g(n2,n2) != 0 and N(n2)M(n1)x = c y with c != 0), g(n1,n1), g(n2,n2), g(n1,n2), flag(L_x cap Pi^perp = N)] */
    static Object[] check(RationalComplex[] x, RationalComplex[] y, RationalComplex[][] n) { RationalComplex q1 = gf(n[0], n[0]), q2 = gf(n[1], n[1]); RationalComplex[] img = Qi.apply(Qi.mul(N(n[1]), M(n[0])), x);
        boolean ok = !Qi.isZero(q1) && !Qi.isZero(q2) && !Qi.isZero(img) && proportional(img, y);
        List<RationalComplex[]> Pi = Arrays.asList(n[0], n[1]); boolean nEq = same(cap(Session81Annihilator.L(x), perp(Pi)), cap(Session81Annihilator.L(x), Session81Annihilator.L(y)), 10);
        return new Object[]{ok, q1, q2, gf(n[0], n[1]), nEq}; }
    static Rational re(RationalComplex z) { need(z.imaginary.signum() == 0, "real value"); return z.real; }

    /**
     * T4852, T4853, T4856 ({@code CCDRFinitePath.clifford-fold-81}; PR-CLF-1). Input [mode].
     * <pre>
     * mode 0 (T4852, T4853): realisation of every A1 edge (w_p, w_j), j a neighbour, and of conjugated edges (g w_p, g w_j), g an even Clifford product:
     *        14852: [kind (0 weight edge, 1 conjugated edge), index, flag(valid two-reflection realisation), g(n1,n1), g(n2,n2), g(n1,n2), flag(L_x cap Pi^perp = N)]
     *        4852: [#edges, #valid, #with N = L_x cap Pi^perp, flag(non-unique: lam = 1 and lam = 2 give different planes, both valid), flag(both planes give the same N: converse N -&gt; Pi multivalued)]
     * mode 1 (T4852, T4853): obstruction for B != 0 pairs and the theorem's dimension count: [14853, #B != 0 pairs (Weyl representatives and conjugates), dim(L_x cap L_y) (1), lower bound dim(L_x cap Pi^perp) &gt;= 3,
     *          flag(no two-reflection realisation possible: 3 &gt; dim N)]
     *        24853: random pairs (n1, n2) of non-isotropic vectors acting on x: [#trials, #with L_x cap Pi^perp inside L_y for y = N(n2)M(n1)x (theorem: always), #pure images]
     * mode 2 (T4852): Spin norm identity on S+: (a + b N(n2)M(n1))(a + b N(n1)M(n2)) = (a^2 + 2ab g12 + b^2 q1 q2) I:
     *        34852: [#(a, b, n1, n2) samples, #identity holds]; 44852: zero divisor: orthonormal n1, n2 (g = 1, g12 = 0), a = 1, b = i: [norm value (0 flag), rank of (1 + i N(n2)M(n1)) on S+]
     *        54852: rotation lift cos t + sin t n2 n1 with Pythagorean (cos, sin) = (3/5, 4/5): [flag(norm = 1), flag(it maps L_x to r(L_x) : Pi-rotation acts on A0 as R = r_{n(t)} r_{n1})]
     * mode 3 (T4856): two-fold-plane stars: [4856, model (1 two-line star, 2 plane countermodel), #edges, #valid realisations, #distinct fold planes Pi (by span), #distinct N]
     * </pre>
     */
    public static RationalMatrix cliffordFold81(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..3]"); if (a[0] < 0 || a[0] > 3) throw MathFailure.invalid("mode 0..3");
        return cached("s81fold" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); List<RationalComplex[]> W = w(); int p = p(); RationalComplex[] x = W.get(p); List<Integer> nb = Session80Strata.nbrs(p);
            if (a[0] == 0) { int edges = 0, valid = 0, nEq = 0; Rng r = new Rng(4852);
                for (int j : nb) { RationalComplex[][] n = realise(x, W.get(j), Rational.ONE); Object[] c = check(x, W.get(j), n); edges++; if ((Boolean) c[0]) valid++; if ((Boolean) c[4]) nEq++; t.row(14852, 0, j, c[0], re((RationalComplex) c[1]), re((RationalComplex) c[2]), re((RationalComplex) c[3]), c[4]); }
                for (int s = 0; s < 3; s++) { RationalComplex[][] g = spin4(r); RationalComplex[] gx = Qi.apply(g, x), gy = Qi.apply(g, W.get(nb.get(s))); RationalComplex[][] n = realise(gx, gy, Rational.ONE); Object[] c = check(gx, gy, n); edges++; if ((Boolean) c[0]) valid++; if ((Boolean) c[4]) nEq++;
                    RationalComplex q1 = (RationalComplex) c[1], q2 = (RationalComplex) c[2], q12 = (RationalComplex) c[3]; t.row(14852, 1, s, c[0], Qi.isZero(q1) ? 0 : 1, Qi.isZero(q2) ? 0 : 1, Qi.isZero(q12) ? 0 : 1, c[4]); }
                RationalComplex[] y = W.get(nb.get(0)); RationalComplex[][] n1 = realise(x, y, Rational.ONE), n2 = realise(x, y, Rational.of(2)); Object[] c1 = check(x, y, n1), c2 = check(x, y, n2);
                boolean diff = !same(Arrays.asList(n1[0], n1[1]), Arrays.asList(n2[0], n2[1]), 10);
                t.row(4852, edges, valid, nEq, diff && (Boolean) c1[0] && (Boolean) c2[0], (Boolean) c1[4] && (Boolean) c2[4]); }
            else if (a[0] == 1) { int nfar = 0, capd = -1; boolean noReal = true; List<RationalComplex[]> Lx = Session81Annihilator.L(x);
                for (int j = 0; j < 16; j++) if (!Bzero(x, W.get(j))) { nfar++; int d = cap(Lx, Session81Annihilator.L(W.get(j))).size(); capd = Math.max(capd, d); if (3 <= d) noReal = false; }
                Rng r = new Rng(4853); for (int s = 0; s < 2; s++) { RationalComplex[][] g = spin4(r); RationalComplex[] gx = Qi.apply(g, x); for (int j = 0; j < 16; j++) if (!Bzero(x, W.get(j))) { nfar++; int d = cap(Session81Annihilator.L(gx), Session81Annihilator.L(Qi.apply(g, W.get(j)))).size(); capd = Math.max(capd, d); if (3 <= d) noReal = false; break; } }
                t.row(14853, nfar, capd, 3, noReal);
                int trials = 0, inside = 0, pureImg = 0; for (int s = 0; s < 6; s++) { RationalComplex[] n1 = randA0(r), n2 = randA0(r); RationalComplex[] yy = Qi.apply(Qi.mul(N(n2), M(n1)), x); trials++; if (pure(yy)) pureImg++;
                    if (contains(Session81Annihilator.L(yy), cap(Lx, perp(Arrays.asList(n1, n2))), 10)) inside++; }
                t.row(24853, trials, inside, pureImg); }
            else if (a[0] == 2) { Rng r = new Rng(4854); int ok = 0, n = 0;
                for (int s = 0; s < 4; s++) { RationalComplex[] n1 = randA0(r), n2 = randA0(r); RationalComplex al = Qi.of(r.next(-3, 3), r.next(-2, 2)), be = Qi.of(r.next(-3, 3), r.next(-2, 2));
                    RationalComplex[][] A = Qi.add(scalarI(al, 16), Qi.scale(Qi.mul(N(n2), M(n1)), be)), Bm = Qi.add(scalarI(al, 16), Qi.scale(Qi.mul(N(n1), M(n2)), be));
                    RationalComplex nv = al.multiply(al).add(C(2).multiply(al).multiply(be).multiply(gf(n1, n2))).add(be.multiply(be).multiply(gf(n1, n1)).multiply(gf(n2, n2))); n++; if (Qi.equal(Qi.mul(A, Bm), scalarI(nv, 16))) ok++; }
                t.row(34852, n, ok);
                RationalComplex[][] nn = realise(x, W.get(nb.get(0)), Rational.ONE); need(Qi.equal(new RationalComplex[]{gf(nn[0], nn[0]), gf(nn[1], nn[1]), gf(nn[0], nn[1])}, new RationalComplex[]{Qi.ONE, Qi.ONE, Qi.ZERO}), "orthonormal pair");
                RationalComplex[][] Z = Qi.add(Qi.identity(16), Qi.scale(Qi.mul(N(nn[1]), M(nn[0])), Qi.I)); RationalComplex norm = Qi.ONE.add(Qi.I.multiply(Qi.I));
                t.row(44852, Qi.isZero(norm), Qi.rank(Z));
                RationalComplex cs = Qi.of(Rational.of(3, 5)), sn = Qi.of(Rational.of(4, 5)); RationalComplex[][] R = Qi.add(scalarI(cs, 16), Qi.scale(Qi.mul(N(nn[1]), M(nn[0])), sn)), Rr = Qi.add(scalarI(cs, 16), Qi.scale(Qi.mul(N(nn[0]), M(nn[1])), sn));
                boolean unit = Qi.equal(Qi.mul(R, Rr), Qi.identity(16));
                // the rotation acts on A0 as r_m r_{n1} with m = cos(t/2)... here check the twisted action: R M(v) R^{-1} relation via L_{Rx} = rho(R) L_x where rho(R) = rotation in Pi by angle with cos 2t
                RationalComplex[] Rx = Qi.apply(R, x); List<RationalComplex[]> LRx = Session81Annihilator.L(Rx), img = new ArrayList<>(); RationalComplex c2 = cs.multiply(cs).subtract(sn.multiply(sn)), s2 = C(2).multiply(cs).multiply(sn);
                for (RationalComplex[] u : Session81Annihilator.L(x)) { RationalComplex u1 = gf(u, nn[0]), u2 = gf(u, nn[1]); RationalComplex[] perpPart = Qi.sub(Qi.sub(u, Qi.scale(nn[0], u1)), Qi.scale(nn[1], u2));
                    for (int sg = 0; sg < 2; sg++) { RationalComplex sgn = sg == 0 ? Qi.ONE : Qi.ONE.negate(); RationalComplex[] rot = Qi.add(perpPart, Qi.add(Qi.scale(nn[0], c2.multiply(u1).subtract(sgn.multiply(s2).multiply(u2))), Qi.scale(nn[1], sgn.multiply(s2).multiply(u1).add(c2.multiply(u2))))); if (sg == 0) img.add(rot); } }
                List<RationalComplex[]> img2 = new ArrayList<>(); for (RationalComplex[] u : Session81Annihilator.L(x)) { RationalComplex u1 = gf(u, nn[0]), u2 = gf(u, nn[1]); RationalComplex[] perpPart = Qi.sub(Qi.sub(u, Qi.scale(nn[0], u1)), Qi.scale(nn[1], u2));
                    img2.add(Qi.add(perpPart, Qi.add(Qi.scale(nn[0], c2.multiply(u1).add(s2.multiply(u2))), Qi.scale(nn[1], s2.negate().multiply(u1).add(c2.multiply(u2)))))); }
                t.row(54852, unit, same(LRx, img, 10) || same(LRx, img2, 10)); }
            else { int j1 = nb.get(0), j2 = -1, j3 = -1; for (int k : nb) if (k != j1 && Bzero(W.get(j1), W.get(k))) { j2 = k; break; } for (int k : nb) if (k != j1 && !Bzero(W.get(j1), W.get(k))) { j3 = k; break; }
                List<List<RationalComplex[]>> models = new ArrayList<>(); models.add(Arrays.asList(W.get(j1), Qi.add(x, W.get(j1)), W.get(j3), Qi.add(x, Qi.scale(W.get(j3), C(2)))));
                List<RationalComplex[]> plane = new ArrayList<>(); for (int s = 1; s <= 4; s++) plane.add(Qi.add(Qi.add(x, Qi.scale(W.get(j1), C(s))), Qi.scale(W.get(j2), C(s * s)))); models.add(plane);
                for (int m = 0; m < models.size(); m++) { int val = 0; List<List<RationalComplex[]>> planes = new ArrayList<>(), Ns = new ArrayList<>();
                    for (RationalComplex[] yy : models.get(m)) { RationalComplex[][] n = realise(x, yy, Rational.ONE); if ((Boolean) check(x, yy, n)[0]) val++; List<RationalComplex[]> Pi = Arrays.asList(n[0], n[1]); boolean f = false; for (List<RationalComplex[]> q : planes) if (same(q, Pi, 10)) f = true; if (!f) planes.add(Pi);
                        List<RationalComplex[]> Nv = cap(Session81Annihilator.L(x), Session81Annihilator.L(yy)); f = false; for (List<RationalComplex[]> q : Ns) if (same(q, Nv, 10)) f = true; if (!f) Ns.add(Nv); }
                    t.row(4856, m + 1, models.get(m).size(), val, planes.size(), Ns.size()); } }
            return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------------------------------------ native map search
    /** Complex dimension of the commutant End_G(A0) and of the G-fixed vectors in A0, for G given by a list of operators on A0. */
    /** dim of the commutant of a list of n x n operators. */
    static int a0InvariantsGeneric(List<RationalComplex[][]> ops, int n) { List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[][] A : ops) for (int i = 0; i < n; i++) for (int k = 0; k < n; k++) { RationalComplex[] row = Qi.zeros(n * n); for (int m = 0; m < n; m++) { row[i * n + m] = row[i * n + m].add(A[m][k]); row[m * n + k] = row[m * n + k].subtract(A[i][m]); } rows.add(row); }
        return Qi.kernel(rows.toArray(new RationalComplex[0][])).size(); }
    static int[] a0Invariants(List<RationalComplex[][]> ops) { int n = 10; List<RationalComplex[]> rows = new ArrayList<>(), fixRows = new ArrayList<>();
        for (RationalComplex[][] A : ops) { for (int i = 0; i < n; i++) { fixRows.add(A[i].clone()); for (int k = 0; k < n; k++) { RationalComplex[] row = Qi.zeros(n * n); for (int m = 0; m < n; m++) { row[i * n + m] = row[i * n + m].add(A[m][k]); row[m * n + k] = row[m * n + k].subtract(A[i][m]); } rows.add(row); } } }
        return new int[]{Qi.kernel(rows.toArray(new RationalComplex[0][])).size(), ops.isEmpty() ? n : Qi.kernel(fixRows.toArray(new RationalComplex[0][])).size()}; }

    /**
     * T4854, T4858, T4866 ({@code CCDRFinitePath.native-map-81}; PR-NATSRC-2). Input [mode].
     * <pre>
     * mode 0 (T4854): equivariance obstruction. For G in {so(10), Stab_k([p]) (compact), h(e1,l)} acting on A0:
     *        14854: [G (1 so10, 2 Stab([p]), 3 h(e1,l)), dim_R G, dim_C End_G(A0), dim of G-fixed vectors in A0, flag(L_p G-invariant), flag(N G-invariant), flag(M G-invariant)]
     *        4854: [flag(no K-invariant vector or 3-plane in A0: a native map from K-invariant data to A0 / Gr(3, L_p) is constant-free only after breaking Stab([p]) to h), flag(N and M are h-invariant), flag(N is not Stab([p])-invariant)]
     * mode 1 (T4866): portability of the annihilator route (each group its own output, computed from the builders): 24866: [group (1 U(5) = Stab_k([p]) on L_p = C^5, 2 so(10) on A0 = C^10,
     *          4 h(e1,l) on N = C^3, 5 so(10) on W = 16), dim of the module, dim of invariant symmetric bilinear forms, flag(an invariant quadric exists so that isotropic / annihilator geometry is defined)];
     *          for (Spin(10), 16) the scalar form count is 0 but the vector-valued quadric B : Sym^2 W -&gt; A0 defines purity (flag 1). (E6, 27) and (Spin(8), 8s) are not built by this operation.
     * </pre>
     */
    public static RationalMatrix nativeMap81(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s81nat" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int p = p(); int d = Session80Strata.kk().size();
            if (a[0] == 0) { List<List<RationalComplex[]>> nm = splitNM(); List<RationalComplex[]> Nn = nm.get(0), Mm = nm.get(1), Lp = Session81Annihilator.L(w().get(p));
                List<Rational[]> stP = coefW(Session80Strata.list(p), p), stH = coefW(Session80Strata.list(p, Session80Strata.i8()), p);
                List<List<RationalComplex[][]>> groups = Arrays.asList(F().so10A, Session71Lie.combine(F().kA, stP), Session71Lie.combine(F().kA, stH)); int[] dims = {45, rk(stP, d), rk(stH, d)};
                boolean noInv = true, nmH = false, nNotP = false;
                for (int gi = 0; gi < 3; gi++) { List<RationalComplex[][]> G = groups.get(gi); int[] inv = a0Invariants(G); boolean iL = invariantA0(G, Lp), iN = invariantA0(G, Nn), iM = invariantA0(G, Mm);
                    if (gi < 2 && (inv[1] > 0 || iN)) noInv = false; if (gi == 2) nmH = iN && iM; if (gi == 1) nNotP = !iN; t.row(14854, gi + 1, dims[gi], inv[0], inv[1], iL, iN, iM); }
                t.row(4854, noInv, nmH, nNotP); }
            else { List<List<RationalComplex[]>> nm = splitNM(); List<RationalComplex[]> Lp = Session81Annihilator.L(w().get(p)), Nn = nm.get(0); List<Rational[]> stP = coefW(Session80Strata.list(p), p);
                List<RationalComplex[][]> u5 = Session71Lie.combine(F().kA, stP), su3 = Session71Lie.combine(F().kA, coefW(Session80Strata.list(p, Session80Strata.i8()), p));
                int f1 = symForms(restrictTo(u5, Lp)), f2 = symForms(F().so10A), f4 = symForms(restrictTo(su3, Nn)), f5 = symForms(Session80Strata.so10());
                // Spin(10) on 16: the vector-valued invariant quadric B (image of Sym^2 W in A0) is the native datum defining purity
                t.row(24866, 1, Lp.size(), f1, f1 > 0 ? 1 : 0); t.row(24866, 2, 10, f2, f2 > 0 ? 1 : 0); t.row(24866, 4, Nn.size(), f4, f4 > 0 ? 1 : 0); t.row(24866, 5, 16, f5, 1); }
            return t.matrix(); });
    }
    static List<RationalComplex[][]> restrictTo(List<RationalComplex[][]> ops, List<RationalComplex[]> V) { int n = V.get(0).length, k = V.size(); RationalComplex[][] B = Qi.columns(V, n); List<RationalComplex[][]> o = new ArrayList<>();
        for (RationalComplex[][] X : ops) { RationalComplex[][] r = Qi.zero(k, k); for (int j = 0; j < k; j++) { RationalComplex[] c = Qi.solve(B, Qi.apply(X, V.get(j))); need(c != null, "invariant subspace"); for (int i = 0; i < k; i++) r[i][j] = c[i]; } o.add(r); } return o; }
    /** dim of symmetric bilinear forms S with X^T S + S X = 0 for all X. */
    static int symForms(List<RationalComplex[][]> ops) { int n = ops.get(0).length; List<int[]> idx = new ArrayList<>(); int[][] id = new int[n][n]; for (int i = 0; i < n; i++) for (int j = i; j < n; j++) { id[i][j] = id[j][i] = idx.size(); idx.add(new int[]{i, j}); }
        List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[][] X : ops) for (int i = 0; i < n; i++) for (int j = i; j < n; j++) { RationalComplex[] row = Qi.zeros(idx.size()); for (int m = 0; m < n; m++) { row[id[m][j]] = row[id[m][j]].add(X[m][i]); row[id[i][m]] = row[id[i][m]].add(X[m][j]); } rows.add(row); }
        return Qi.kernel(rows.toArray(new RationalComplex[0][])).size(); }
    static boolean invariantA0(List<RationalComplex[][]> G, List<RationalComplex[]> V) { for (RationalComplex[][] A : G) for (RationalComplex[] u : V) if (!contains(V, Collections.singletonList(Qi.apply(A, u)), 10)) return false; return true; }
}
