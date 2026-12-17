package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 77 Blocks C and D (T4196-T4245): composite connection on the decorated-star orbit K/H (H = Stab_k(p), dim 13) and composite bosonic carriers
 * (structural mode, AD-13: no action, coefficient or dynamics). Pre-registered in S77-PREREG (58f39808): PR-CONN-1 (composite-connection-77) and
 * PR-HC-1 (composite-carriers-77).
 */
public final class Session77Connection {
    private Session77Connection() {}

    /** Real coordinates over a basis of real-independent complex matrices: pivot entries of the realified flattening and the inverse of the pivot block. */
    static final class Coords {
        final List<RationalComplex[][]> b; final int[] piv; final Rational[][] inv; final int n;
        Coords(List<RationalComplex[][]> basis) { b = basis; n = basis.size(); List<Rational[]> f = new ArrayList<>(); for (RationalComplex[][] m : basis) f.add(Qi.flattenRealified(m));
            int len = f.get(0).length; int[] p = new int[n]; RationalEchelon e = new RationalEchelon(n); int c = 0;
            for (int i = 0; i < len && c < n; i++) { Rational[] col = new Rational[n]; for (int m = 0; m < n; m++) col[m] = f.get(m)[i]; if (e.add(col)) p[c++] = i; }
            need(c == n, "basis not real-independent"); piv = p; Rational[][] M = new Rational[n][n]; for (int i = 0; i < n; i++) for (int m = 0; m < n; m++) M[i][m] = f.get(m)[piv[i]]; inv = invert(M); }
        Rational[] of(RationalComplex[][] x) { Rational[] fx = Qi.flattenRealified(x); Rational[] o = new Rational[n]; for (int m = 0; m < n; m++) { Rational s = Rational.ZERO; for (int i = 0; i < n; i++) if (inv[m][i].signum() != 0 && fx[piv[i]].signum() != 0) s = s.add(inv[m][i].multiply(fx[piv[i]])); o[m] = s; } return o; }
    }
    static Rational[][] invert(Rational[][] a) { int n = a.length; Rational[][] m = new Rational[n][2 * n]; for (int i = 0; i < n; i++) for (int j = 0; j < 2 * n; j++) m[i][j] = j < n ? a[i][j] : (j - n == i ? Rational.ONE : Rational.ZERO);
        for (int c = 0; c < n; c++) { int p = c; while (m[p][c].signum() == 0) p++; Rational[] t = m[p]; m[p] = m[c]; m[c] = t; Rational d = m[c][c]; for (int j = 0; j < 2 * n; j++) m[c][j] = m[c][j].divide(d);
            for (int i = 0; i < n; i++) if (i != c && m[i][c].signum() != 0) { Rational f = m[i][c]; for (int j = 0; j < 2 * n; j++) if (m[c][j].signum() != 0) m[i][j] = m[i][j].subtract(f.multiply(m[c][j])); } }
        Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = m[i][n + j]; return o; }

    /** Decorated-star stabiliser H = Stab_k(e1, span(e1, e2)) (13). */
    static List<RationalComplex[][]> H() { Session73Pairs.Frame f = F(); return Session75BlockB.starStab(f.c.k, f.e1, Collections.singletonList(f.e2)); }
    /** Orthogonal complement of sub inside the span of basis for the real form (X, Y) -> Re tr(form(X) form(Y)), form = identity (W) or the A0 representative. */
    static List<RationalComplex[][]> complement(List<RationalComplex[][]> basis, List<RationalComplex[][]> sub, int form) {
        Session73Pairs.Frame f = F(); List<RationalComplex[][]> bW = basis, sW = sub;
        return Session71Lie.combine(basis, Session71Lie.realKernel(basis, x -> { RationalComplex[] o = new RationalComplex[sW.size()]; for (int i = 0; i < sW.size(); i++) o[i] = Qi.of(traceForm(x, sW.get(i), form)); return o; }));
    }
    static Rational traceForm(RationalComplex[][] x, RationalComplex[][] y, int form) { Rational s = Rational.ZERO;
        if (form == 0 || form == 2) s = s.add(Qi.trace(Qi.mul(x, y)).real);
        if (form == 1 || form == 2) { Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift(); s = s.add(Qi.trace(Qi.mul(al.on0(al.lift(x)), al.on0(al.lift(y)))).real); }
        return s; }
    static List<RationalComplex[][]> brackets(List<RationalComplex[][]> a, List<RationalComplex[][]> b) { List<RationalComplex[][]> o = new ArrayList<>(); for (RationalComplex[][] x : a) for (RationalComplex[][] y : b) o.add(Qi.commutator(x, y)); return o; }
    static boolean inside(List<RationalComplex[][]> x, List<RationalComplex[][]> space) { int r = dim(space); List<RationalComplex[][]> u = new ArrayList<>(space); u.addAll(x); return dim(u) == r; }
    /** Real dimension of Hom_h(m, h) for h acting by ad on m (an invariant complement) and on h. */
    static int homDim(List<RationalComplex[][]> h, List<RationalComplex[][]> m) {
        Coords ch = new Coords(h), cm = new Coords(m); int a = m.size(), b = h.size(); List<Rational[]> rows = new ArrayList<>();
        // phi: m -> h as a b x a real matrix phi[r][c]; condition phi(ad_Y X_c) = ad_Y phi(X_c) for Y in h (generic pair + centre suffice? use all basis elements)
        for (RationalComplex[][] Y : h) { Rational[][] adM = new Rational[a][], adH = new Rational[b][]; for (int c = 0; c < a; c++) adM[c] = cm.of(Qi.commutator(Y, m.get(c))); for (int r = 0; r < b; r++) adH[r] = ch.of(Qi.commutator(Y, h.get(r)));
            for (int c = 0; c < a; c++) for (int r = 0; r < b; r++) { Rational[] row = new Rational[a * b]; Arrays.fill(row, Rational.ZERO);
                for (int c2 = 0; c2 < a; c2++) if (adM[c][c2].signum() != 0) row[r * a + c2] = row[r * a + c2].add(adM[c][c2]);
                for (int r2 = 0; r2 < b; r2++) if (adH[r2][r].signum() != 0) row[r2 * a + c] = row[r2 * a + c].subtract(adH[r2][r]);
                rows.add(row); } }
        return RationalEchelon.nullspace(rows, a * b).size(); }

    /**
     * T4196-T4199, T4201, T4202, T4206, T4212, T4213 ({@code CCDRFinitePath.composite-connection-77}; PR-CONN-1). Input [mode].
     * <pre>
     * mode 0 (T4196): [4196, dim k (46), dim h = Stab_k(p) (13), dim m_W (tr_W complement), flag(Ad(h)-invariant), flag(m_W = m_A0 = m_{W+A0}), dim Hom_h(m, h) (0: the invariant complement is unique),
     *        flag([m, m] inside h: (k, h) symmetric), dim u5 = Stab_k([e1]), flag((k, u5) symmetric), flag((u5, h) symmetric), dim of the h-component span of [m, m] (curvature rank),
     *        dim(m_A0 cap h) (> 0: tr_A0 is degenerate on h, so its orthogonal is not a complement)] (column 5 = flag(m_W = m_{W+A0}))
     * mode 1 (T4197-T4199, T4202): [4197, flag(S76 X2 in k), flag(X2 has zero h-component, i.e. X2 in m) (0: the S76 path exp(tX) is not a transvection of the canonical connection), flag(U maps e1 to e2),
     *        dim [h12, X2], dim [h12, X_m] (h12 = Stab(p1) cap Stab(p2), X_m = m-part of X2), flag(> 0: Ad(h12) moves the transvection direction, so equal-length transvections p1 -> p2 form a continuum),
     *        flag(native edge path supplied by the configuration) (0), flag(endpoint data determine the transport) (0)]
     *        4199: [rank of the curvature [m, m]_h, flag(curvature non-zero), flag(graph holonomy computable without a path choice) (0), flag(vertex-section links g_j g_i^-1 have trivial plaquette holonomy: S71 T3251 pure gauge)]
     * mode 2 (T4201, T4206): 4201: [dim [h, h] (11 = su3 + su2), dim centre of h (2), complex dims of the joint eigenspaces of the centre on m_C sorted descending (8 entries max), #distinct central characters on m]
     *        4206: [dim of ad-invariant symmetric forms on h (5 = 2 simple + 3 on the 2-dim centre), on g'' (3), on m under h (number of real isotypic blocks of m)]
     * </pre>
     */
    public static RationalMatrix compositeConnection77(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("cc" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); List<RationalComplex[][]> k = f.c.k, h = H();
            List<RationalComplex[][]> m = complement(k, h, 0);
            if (a[0] == 0) { boolean inv = inside(brackets(h, m), m); List<RationalComplex[][]> mA = complement(k, h, 1), mWA = complement(k, h, 2); 
                int hom = homDim(h, m); List<RationalComplex[][]> mm = brackets(m, m); boolean sym = inside(mm, h);
                List<RationalComplex[][]> u5 = Session71Lie.lineStabiliser(k, f.e1), m5 = complement(k, u5, 0), n5 = complement(u5, h, 0); boolean sym5 = inside(brackets(m5, m5), u5), symU = inside(brackets(n5, n5), h);
                List<RationalComplex[][]> mAh = new ArrayList<>(mA); int capAh = dim(mA) + dim(h) - dim(union(mA, h));
                t.row(4196, dim(k), dim(h), dim(m), inv, Session71Lie.sameSpan(m, mWA), hom, sym, dim(u5), sym5, symU, curvatureRank(h, m), capAh); }
            else if (a[0] == 1) { Session76Torsor.Data d = Session76Torsor.data(); RationalComplex[][] X2 = d.X2; boolean inM = inside(Collections.singletonList(X2), m);
                Session76Torsor.G U = Session76Torsor.rot(d, Rational.ZERO, Rational.ONE); boolean maps = Qi.equal(Qi.apply(U.w, f.e1), f.e2) && Session74Cone.pure(f.e2);
                List<RationalComplex[][]> h2 = Session75BlockB.starStab(k, f.e2, Collections.singletonList(f.e1)), h12 = Session71Lie.combine(k, meet(coords(k, h), coords(k, h2), 46));
                List<RationalComplex[][]> br = new ArrayList<>(); for (RationalComplex[][] Y : h12) br.add(Qi.commutator(Y, X2)); int cont = dim(br);
                boolean inK = inside(Collections.singletonList(X2), k); List<RationalComplex[][]> hm = new ArrayList<>(h); hm.addAll(m); Rational[] co = new Coords(hm).of(X2); boolean hPartZero = true; for (int i = 0; i < h.size(); i++) if (co[i].signum() != 0) hPartZero = false;
                RationalComplex[][] Xm = X2; for (int i = 0; i < h.size(); i++) if (co[i].signum() != 0) Xm = Qi.sub(Xm, Qi.scale(h.get(i), Qi.of(co[i])));
                List<RationalComplex[][]> brm = new ArrayList<>(); for (RationalComplex[][] Y : h12) brm.add(Qi.commutator(Y, Xm)); int contM = dim(brm);
                t.row(4197, inK, hPartZero, maps, cont, contM, contM > 0, false, false);
                int cr = curvatureRank(h, m); t.row(4199, cr, cr > 0, false, true); }
            else { List<RationalComplex[][]> dh = brackets(h, h); int ddh = dim(dh); List<Rational[]> zc = Session77Spine.coeffCentraliser(h, h); List<RationalComplex[][]> z = Session71Lie.combine(h, zc);
                // joint eigenspaces of ad(z_1), ad(z_2) on m_C
                Coords cm = new Coords(m); int n = m.size(); List<RationalComplex[][]> ads = new ArrayList<>(); for (RationalComplex[][] Z : z) { RationalComplex[][] ad = Qi.zero(n, n); for (int c = 0; c < n; c++) { Rational[] co = cm.of(Qi.commutator(Z, m.get(c))); for (int i = 0; i < n; i++) ad[i][c] = Qi.of(co[i]); } ads.add(ad); }
                List<List<RationalComplex[]>> parts = new ArrayList<>(); parts.add(identityCols(n));
                for (RationalComplex[][] ad : ads) { List<List<RationalComplex[]>> np = new ArrayList<>(); for (RationalComplex ev : imaginaryEigenvalues(ad)) { List<RationalComplex[]> ker = Qi.kernel(Qi.sub(ad, Qi.scale(Qi.identity(n), ev))); for (List<RationalComplex[]> P : parts) { List<RationalComplex[]> c = Session77Base.intersect(P, ker, n); if (!c.isEmpty() && !Qi.isZero(c.get(0))) np.add(c); } } parts = np; }
                int tot = 0; List<Integer> dims = new ArrayList<>(); for (List<RationalComplex[]> P : parts) { dims.add(P.size()); tot += P.size(); } need(tot == n, "centre not diagonalisable on m"); dims.sort(Collections.reverseOrder()); Map<Integer, Integer> eig = new HashMap<>(); for (int i = 0; i < parts.size(); i++) eig.put(i, parts.get(i).size()); Object[] row = new Object[3 + 8]; row[0] = ddh; row[1] = z.size(); for (int i = 0; i < 8; i++) row[2 + i] = i < dims.size() ? dims.get(i) : 0; row[10] = eig.size();
                t.row(4201, row);
                t.row(4206, invariantForms(h, h), invariantForms(f.c.gDoublePrime, f.c.gDoublePrime), invariantForms(h, m)); }
            return t.matrix(); });
    }
    static List<RationalComplex[]> identityCols(int n) { List<RationalComplex[]> o = new ArrayList<>(); for (int i = 0; i < n; i++) o.add(Qi.unit(n, i)); return o; }
    static List<RationalComplex[][]> union(List<RationalComplex[][]> a, List<RationalComplex[][]> b) { List<RationalComplex[][]> u = new ArrayList<>(a); u.addAll(b); return u; }
    static List<Rational[]> coords(List<RationalComplex[][]> basis, List<RationalComplex[][]> sub) { List<Rational[]> o = new ArrayList<>(); for (RationalComplex[][] x : sub) o.add(Session70ExceptionalAlgebra.realSolve(basis, x)); return o; }
    /** Real dimension of the span of the h-components of [m, m] (h + m direct, m invariant). */
    static int curvatureRank(List<RationalComplex[][]> h, List<RationalComplex[][]> m) { List<RationalComplex[][]> hm = new ArrayList<>(h); hm.addAll(m); Coords c = new Coords(hm); List<Rational[]> comp = new ArrayList<>();
        for (int i = 0; i < m.size(); i++) for (int j = i + 1; j < m.size(); j++) { Rational[] co = c.of(Qi.commutator(m.get(i), m.get(j))); comp.add(Arrays.copyOf(co, h.size())); } return rk(comp, h.size()); }
    /** Distinct purely imaginary eigenvalues i*lambda (lambda rational, small height) of a real matrix given as complex entries with zero imaginary part. */
    static List<RationalComplex> imaginaryEigenvalues(RationalComplex[][] ad) { int n = ad.length; Rational[][] A = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { need(ad[i][j].imaginary.signum() == 0, "complex entries"); A[i][j] = ad[i][j].real; }
        Rational[] cp = charPoly(A); List<RationalComplex> o = new ArrayList<>(); if (cp[0].signum() == 0) o.add(Qi.ZERO);
        for (int b = 1; b <= 12; b++) for (int aa = -600; aa <= 600; aa++) { if (aa == 0) continue; RationalComplex x = new RationalComplex(Rational.ZERO, Rational.of(aa, b)); boolean dup = false; for (RationalComplex y : o) if (y.equals(x)) dup = true; if (dup) continue;
            RationalComplex s = Qi.ZERO, pw = Qi.ONE; for (int i = 0; i <= n; i++) { if (cp[i].signum() != 0) s = s.add(pw.multiply(Qi.of(cp[i]))); pw = pw.multiply(x); } if (Qi.isZero(s)) o.add(x); }
        return o; }
    static Rational[] charPoly(Rational[][] A) { int n = A.length; Rational[] c = new Rational[n + 1]; c[n] = Rational.ONE; Rational[][] Mk = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) Mk[i][j] = Rational.ZERO;
        for (int k = 1; k <= n; k++) { Rational[][] AM = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { Rational s = Rational.ZERO; for (int l = 0; l < n; l++) if (A[i][l].signum() != 0) s = s.add(A[i][l].multiply(Mk[l][j].add(l == j ? c[n - k + 1] : Rational.ZERO))); AM[i][j] = s; }
            Rational tr = Rational.ZERO; for (int i = 0; i < n; i++) tr = tr.add(AM[i][i]); c[n - k] = tr.negate().divide(Rational.of(k)); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) Mk[i][j] = AM[i][j]; }
        return c; }
    /** Dimension of the space of symmetric bilinear forms on the span of m invariant under ad(g) (g acts on m by commutators, m invariant). */
    static int invariantForms(List<RationalComplex[][]> g, List<RationalComplex[][]> m) { Coords c = new Coords(m); int n = m.size(); int nv = n * (n + 1) / 2; int[][] id = new int[n][n]; int q = 0; for (int i = 0; i < n; i++) for (int j = i; j < n; j++) { id[i][j] = q; id[j][i] = q; q++; }
        List<Rational[]> rows = new ArrayList<>(); for (RationalComplex[][] Y : g) { Rational[][] ad = new Rational[n][]; for (int i = 0; i < n; i++) ad[i] = c.of(Qi.commutator(Y, m.get(i)));
            for (int i = 0; i < n; i++) for (int j = i; j < n; j++) { Rational[] row = new Rational[nv]; Arrays.fill(row, Rational.ZERO); for (int l = 0; l < n; l++) { if (ad[i][l].signum() != 0) row[id[l][j]] = row[id[l][j]].add(ad[i][l]); if (ad[j][l].signum() != 0) row[id[i][l]] = row[id[i][l]].add(ad[j][l]); } rows.add(row); } }
        return RationalEchelon.nullspace(rows, nv).size(); }

    // ------------------------------------------------------------------------------------------------ Block D
    /** A0 eigenspaces of 6Y (Y = the native central u(1) of g'', normalised on the singlet sector as in Session 70/71). */
    static TreeMap<Integer, List<RationalComplex[]>> a0Charges() { Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift(); RationalComplex[][] YA = al.on0(al.lift(Session70ExceptionalAlgebra.sm().Y));
        return Session70ExceptionalAlgebra.integerEigenspaces(YA, Rational.of(6), 36); }
    /** q(x, y)_r = Phi(x, y, e_r) is a covector on A0 (T_s : W -&gt; A0*): the native action on q-values is the dual action -X^T. Charge eigenspaces of -Y_A^T on A0*,
     *  labelled by 6Y in the Session 70 normalisation (equal to the primitive-lattice charge of T4267); the invariant bilinear form identifies label n on A0* with n on A0. */
    static TreeMap<Integer, List<RationalComplex[]>> a0DualCharges() { Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift(); RationalComplex[][] YA = al.on0(al.lift(Session70ExceptionalAlgebra.sm().Y));
        return Session70ExceptionalAlgebra.integerEigenspaces(Qi.scale(Qi.transpose(YA), Qi.of(Rational.of(-1))), Rational.of(6), 36); }
    static List<RationalComplex[][]> dual(List<RationalComplex[][]> ops) { List<RationalComplex[][]> o = new ArrayList<>(); for (RationalComplex[][] X : ops) o.add(Qi.scale(Qi.transpose(X), Qi.of(Rational.of(-1)))); return o; }
    static boolean invariantUnder(List<RationalComplex[][]> ops, List<RationalComplex[]> S) { int n = S.get(0).length; for (RationalComplex[][] X : ops) for (RationalComplex[] x : S) { List<RationalComplex[]> u = new ArrayList<>(S); u.add(Qi.apply(X, x)); if (rank(u, n) != S.size()) return false; } return true; }
    static List<RationalComplex[]> span(List<RationalComplex[]> v, int n) { List<RationalComplex[]> nz = new ArrayList<>(); for (RationalComplex[] x : v) if (!Qi.isZero(x)) nz.add(x); return nz.isEmpty() ? new ArrayList<>() : Qi.image(Qi.columns(nz, n)); }
    /** Content of a subspace S of A0: dims of S cap (6Y = key) for keys -3, -2, 2, 3, and the doublet dimension. */
    static int[] content(List<RationalComplex[]> S, TreeMap<Integer, List<RationalComplex[]>> es) { int[] o = new int[5]; int[] keys = {-3, -2, 2, 3}; for (int i = 0; i < 4; i++) { List<RationalComplex[]> E = es.get(keys[i]); o[i] = S.isEmpty() || E == null ? 0 : Session77Base.intersect(S, E, 10).size(); }
        o[4] = o[0] + o[3]; return o; }
    /**
     * T4221-T4227, T4229, T4230, T4240 ({@code CCDRFinitePath.composite-carriers-77}; PR-HC-1). Input [mode]. Composite A0-valued carriers built only from native operations (q) on bosonic selector data.
     * <pre>
     * mode 0 (T4221-T4224): per composite (q-values are covectors on A0: invariance and content use the dual action -X^T, a0DualCharges): [4221 + 10000 c, code, dim, flag(g''-invariant), dims of (6Y = -3, -2, 2, 3) parts, doublet dim]
     *        codes: 1 q(e1, W) (needs an independent W-valued bosonic field), 2 q(l, W), 3 q(e1, W) cap q(e2, W), 4 edge composites q(x_i, x_j) on one-line A1 configurations (0),
     *               5 q(l, T) with T the cone tangent spaces at points of l (selector fluctuations), 6 q(l, k.l) (orbit-tangent fluctuations of the decorated star), 7 multi-line edge composites q(y_a, y_b) over transverse lines
     *        94221: [A0 sector dims (6Y = -3, -2, 2, 3), flag(no composite built from selector values alone has a doublet), flag(fluctuation composite 5 contains a doublet), flag(composite 6 contains a doublet), X25 code (0 NONE)]
     * mode 1 (T4225-T4227, T4229): 4225: [dim_C commutant of g'' on A0 (4), flag(doublet projector P_D is a polynomial in Y_A, idempotent, g''-equivariant, rank 4), flag(P_D unique: the only equivariant idempotent with image exactly the doublets),
     *                 flag(S11-ALG: native algebraic separation exists), flag(applies to a native carrier) (0: CONDITIONAL_ON[X25])]
     *        4226: [#native equivariant operators on A0 (commutant dim), flag(an equivariant operator kills the triplets and not the doublets: algebraic protection), flag(native dynamical protection evaluated) (0: S11-DYN deferred, structural mode)]
     *        4229: [#ordered W sector pairs (a, b) with q(W_a, W_b) meeting the doublet part (Yukawa blocks through q), #meeting the triplet part, flag(q(Q, u^c)-type and q(Q, d^c)/(L, e^c)-type blocks present)]
     * </pre>
     */
    public static RationalMatrix compositeCarriers77(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("car" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); TreeMap<Integer, List<RationalComplex[]>> es = a0Charges(), esD = a0DualCharges();
            Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift(); List<RationalComplex[][]> gA = Session71StructuralChain.onA0(f.c.gDoublePrime), gAd = dual(gA);
            if (a[0] == 0) { List<RationalComplex[]> k1 = new ArrayList<>(), k2 = new ArrayList<>(); for (int j = 0; j < 16; j++) { k1.add(B(f.e1, Qi.unit(16, j))); k2.add(B(f.e2, Qi.unit(16, j))); }
                List<RationalComplex[]> K1 = span(k1, 10), K2 = span(k2, 10), K12 = new ArrayList<>(K1); K12.addAll(K2); List<RationalComplex[]> K3 = span(K12, 10), K4 = Session77Base.intersect(K1, K2, 10);
                List<RationalComplex[]> line = Arrays.asList(f.e1, f.e2, add(f.e1, f.e2)); List<RationalComplex[]> k5 = new ArrayList<>(), k7 = new ArrayList<>(), k4 = new ArrayList<>();
                for (RationalComplex[] y : line) for (RationalComplex[] z : line) { k4.add(B(y, z)); List<RationalComplex[]> rows = new ArrayList<>(); for (int r = 0; r < 10; r++) { RationalComplex[] row = new RationalComplex[16]; for (int j = 0; j < 16; j++) row[j] = B(z, Qi.unit(16, j))[r]; rows.add(row); }
                    for (RationalComplex[] d : Qi.kernel(rows.toArray(new RationalComplex[0][]))) k5.add(B(y, d)); }
                List<RationalComplex[]> k6 = new ArrayList<>(); for (RationalComplex[][] X : f.c.k) { k6.add(B(f.e1, Qi.apply(X, f.e2))); k6.add(B(f.e2, Qi.apply(X, f.e1))); k6.add(B(f.e1, Qi.apply(X, add(f.e1, f.e2)))); }
                List<RationalComplex[]> ys = Session77Spine.lineAlphabet().subList(1, 11); for (RationalComplex[] y : ys) for (RationalComplex[] z : ys) k7.add(B(y, z));
                List<List<RationalComplex[]>> comps = Arrays.asList(K1, K3, K4, span(k4, 10), span(k5, 10), span(k6, 10), span(k7, 10)); int[][] cs = new int[comps.size()][];
                for (int c = 0; c < comps.size(); c++) { List<RationalComplex[]> S = comps.get(c); cs[c] = content(S, esD); boolean inv = S.isEmpty() || invariantUnder(gAd, S); t.row(4221 + 10000L * c, c + 1, S.size(), inv, cs[c][0], cs[c][1], cs[c][2], cs[c][3], cs[c][4]); }
                int[] sec = content(Session77Base.identityCols10(), esD); t.row(94221, sec[0], sec[1], sec[2], sec[3], cs[3][4] == 0, cs[4][4] > 0, cs[5][4] > 0, 0); }
            else { int comm = Session77Spine.commutantDim(gA, 10); List<RationalComplex[]> D = new ArrayList<>(es.get(3)); D.addAll(es.get(-3)); List<RationalComplex[]> Tt = new ArrayList<>(es.get(2)); Tt.addAll(es.get(-2));
                RationalComplex[][] YA = al.on0(al.lift(Session70ExceptionalAlgebra.sm().Y)); RationalComplex[][] I = Qi.identity(10);
                // P_D = (36 Y^2 - 4)/(9 - 4) on eigenvalues 6Y in {+-3, +-2}: (6Y)^2 = 9 -> 1, 4 -> 0; YA has eigenvalues i * y
                RationalComplex[][] Y6 = Qi.scale(YA, Qi.of(Rational.of(6))); RationalComplex[][] Ysq = Qi.scale(Qi.mul(Y6, Y6), Qi.of(Rational.of(-1))); RationalComplex[][] PD = Qi.scale(Qi.sub(Ysq, Qi.scale(I, Qi.of(Rational.of(4)))), Qi.of(Rational.of(1, 5)));
                boolean idem = Qi.equal(Qi.mul(PD, PD), PD), eqv = true; for (RationalComplex[][] X : gA) if (!Qi.isZero(Qi.commutator(X, PD))) eqv = false; int rkD = Qi.rank(PD); boolean imgD = rkD == 4 && Session77Base.intersect(Qi.image(PD), D, 10).size() == 4;
                t.row(4225, comm, idem && eqv && imgD, comm == 4 && imgD, idem && eqv && imgD, false);
                t.row(4226, comm, idem && eqv && imgD, false);
                List<int[]> sec = f.c.sectors(); int nd = 0, nt = 0; Set<String> pairs = new TreeSet<>(); D = new ArrayList<>(esD.get(3)); D.addAll(esD.get(-3)); Tt = new ArrayList<>(esD.get(2)); Tt.addAll(esD.get(-2));
                for (int x = 0; x < sec.size(); x++) for (int y = 0; y < sec.size(); y++) { List<RationalComplex[]> bx = f.c.sectorBasis(sec.get(x)[0], sec.get(x)[1]), by = f.c.sectorBasis(sec.get(y)[0], sec.get(y)[1]); List<RationalComplex[]> img = new ArrayList<>();
                    for (RationalComplex[] u : bx) for (RationalComplex[] w : by) img.add(B(u, w)); List<RationalComplex[]> S = span(img, 10); if (S.isEmpty()) continue;
                    if (Session77Base.intersect(S, D, 10).size() > 0) { nd++; pairs.add(Math.min(sec.get(x)[2], sec.get(y)[2]) + "x" + Math.max(sec.get(x)[2], sec.get(y)[2])); } if (Session77Base.intersect(S, Tt, 10).size() > 0) nt++; }
                t.row(4229, nd, nt, pairs.contains("3x6") || pairs.contains("6x3")); }
            return t.matrix(); });
    }
}
