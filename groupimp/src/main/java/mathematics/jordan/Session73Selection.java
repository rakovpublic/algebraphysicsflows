package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 73 Blocks C, D, E (T3511-T3585): selector pairs, the finite Dirac operator D_EJP on Jordan-pair data with its spectral action, and the
 * doublet-triplet structure. Every selection operation evaluates a functional pre-registered in commit 642d0f2 ("prereg: ...", ledger
 * docs/audit/TASK3471_PLUS_PREREGISTRATION_LEDGER.json); the principle id is quoted in each operation's documentation. All arithmetic is exact over Q(i).
 * Statuses are assigned by the records, not here.
 */
public final class Session73Selection {
    private Session73Selection() {}
    static Rational R(long v) { return Rational.of(v); }
    static Rational R(long a, long b) { return Rational.of(a, b); }
    static RationalComplex C(Rational r) { return Qi.of(r); }
    static Session73Pairs.Frame F() { return Session73Pairs.frame(); }
    private static final Map<String, RationalMatrix> CACHE = new HashMap<>();
    static synchronized RationalMatrix cached(String key, java.util.function.Supplier<RationalMatrix> f) { RationalMatrix m = CACHE.get(key); if (m == null) { m = f.get(); CACHE.put(key, m); } return m; }

    static Rational reG(RationalComplex[] x, RationalComplex[] y) { return JordanPairStructure.form(F().gram, x, y).real; }
    static Rational norm2(RationalComplex[] x) { return reG(x, x); }
    /** Session 72 quartic F(x) = Re G({x, x, x}, x). */
    static Rational Fq(RationalComplex[] x) { return reG(F().p.herm(x, x, x), x); }
    static RationalComplex[] concat(RationalComplex[]... vs) { int n = 0; for (RationalComplex[] v : vs) n += v.length; RationalComplex[] o = new RationalComplex[n]; int p = 0; for (RationalComplex[] v : vs) { System.arraycopy(v, 0, o, p, v.length); p += v.length; } return o; }
    static List<RationalComplex[][]> stab(List<RationalComplex[][]> ops, RationalComplex[]... xs) { return Session71Lie.combine(ops, Session71Lie.realKernel(ops, a -> { RationalComplex[][] im = new RationalComplex[xs.length][]; for (int i = 0; i < xs.length; i++) im[i] = Qi.apply(a, xs[i]); return concat(im); })); }
    static int derivedDim(List<RationalComplex[][]> L) { if (L.isEmpty()) return 0; List<RationalComplex[][]> c = new ArrayList<>(); for (int i = 0; i < L.size(); i++) for (int j = i + 1; j < L.size(); j++) c.add(Qi.commutator(L.get(i), L.get(j))); return c.isEmpty() ? 0 : BiCayleyStandardModelChain.realRank(c); }
    static RationalComplex[] lin(Rational a, RationalComplex[] x, Rational b, RationalComplex[] y) { return Qi.add(Qi.scale(x, C(a)), Qi.scale(y, C(b))); }

    // ================================================================================================ T3511: cohomogeneity one (audit F5)
    /**
     * T3511 ({@code CCDRFinitePath.ejp-cohomogeneity-73}). Input [0]. K0 = exp(k), k = so(10) + u(1) (46), acting on W = C^16 = R^32; f = (u-bar, 0) in V0(e1).
     * Rows:
     * <pre>
     * 3511: [dim k, dim stab_k(e1), dim stab_k(e1 + f), dim stab_k(e1 + f/2) (generic), real orbit tangent dims at the three points, dim of the unit sphere (31), cohomogeneity 31 - generic tangent]
     * 3511: [dim of the normal space nu at the generic point (Re G-orthogonal complement of k.x in R^32), flag(e1, f in nu), Dadok defects (#(X, y, z) with y, z in {e1, f}, Re G(X y, z) != 0), flag(polar: nu = R e1 + R f meets every orbit orthogonally)]
     * 3511: [r = F/|x|^4 at e1, at e1 + f, min and max of r over the frame points a e1 + b f, (a, b) in {(1,0),(1,1),(3,4),(4,3),(1,2),(5,12),(0,1)}, flag(all in [1/12, 1/6]), flag(r(e1) = 1/6 and r(e1 + f) = 1/12)]
     * </pre>
     * Polarity (Dadok) plus generic tangent 30 = 31 - 1 proves that every unit vector is K0-conjugate to a frame point cos t e1 + sin t f, t in [0, pi/4], so the
     * single-field orbit space is that interval and r ranges exactly over [1/12, 1/6].
     */
    public static RationalMatrix cohomogeneity73(RationalVector v) { Session69Certificates.ints(v, 1, "Supply [0]"); return cached("coh", Session73Selection::cohomogeneityImpl); }
    static RationalMatrix cohomogeneityImpl() {
        Session73Pairs.Frame Fr = F(); List<RationalComplex[][]> k = Fr.c.k; RationalComplex[] e1 = Fr.e1, f = Fr.f1, xf = Qi.add(e1, f), xg = lin(R(1), e1, R(1, 2), f);
        Session69Certificates.Table t = new Session69Certificates.Table();
        int s1 = stab(k, e1).size(), s2 = stab(k, xf).size(), s3 = stab(k, xg).size(); int t1 = Session71Lie.orbitTangent(k, e1), t2 = Session71Lie.orbitTangent(k, xf), t3 = Session71Lie.orbitTangent(k, xg);
        t.row(3511, k.size(), s1, s2, s3, t1, t2, t3, 31, 31 - t3);
        // normal space at xg: real vectors z in R^32 with Re G(X xg, z) = 0 for all X
        List<Rational[]> rows = new ArrayList<>(); for (RationalComplex[][] X : k) { RationalComplex[] y = Qi.apply(X, xg); Rational[] r = new Rational[32];
            for (int b = 0; b < 16; b++) { RationalComplex gr = Qi.ZERO, gi = Qi.ZERO; RationalComplex[] ub = Qi.unit(16, b), ib = Qi.scale(ub, Qi.I); r[b] = reG(y, ub); r[16 + b] = reG(y, ib); } rows.add(r); }
        List<Rational[]> nu = RationalEchelon.nullspace(rows, 32);
        boolean in = true; for (RationalComplex[][] X : k) { RationalComplex[] y = Qi.apply(X, xg); in &= reG(y, e1).signum() == 0 && reG(y, f).signum() == 0; }
        int dad = 0; for (RationalComplex[][] X : k) for (RationalComplex[] y : new RationalComplex[][]{e1, f}) for (RationalComplex[] z : new RationalComplex[][]{e1, f}) if (reG(Qi.apply(X, y), z).signum() != 0) dad++;
        t.row(3511, nu.size(), in, dad, nu.size() == 2 && in && dad == 0);
        long[][] ab = {{1, 0}, {1, 1}, {3, 4}, {4, 3}, {1, 2}, {5, 12}, {0, 1}}; Rational mn = null, mx = null; boolean range = true;
        for (long[] q : ab) { RationalComplex[] x = lin(R(q[0]), e1, R(q[1]), f); Rational n2 = norm2(x), r = Fq(x).divide(n2.multiply(n2)); mn = mn == null || r.compareTo(mn) < 0 ? r : mn; mx = mx == null || r.compareTo(mx) > 0 ? r : mx;
            range &= r.compareTo(R(1, 12)) >= 0 && r.compareTo(R(1, 6)) <= 0; }
        Rational re1 = Fq(e1).divide(norm2(e1).multiply(norm2(e1))), ref = Fq(xf).divide(norm2(xf).multiply(norm2(xf)));
        t.row(3511, re1, ref, mn, mx, range, re1.equals(R(1, 6)) && ref.equals(R(1, 12)));
        return t.matrix();
    }

    // ================================================================================================ T3512-T3513, T3525-T3528: Peirce structure, PR-SEQ, PR-MIN, Pati-Salam
    static List<RationalComplex[]> image(RationalComplex[][] P) { return Qi.image(P); }
    static boolean inImage(RationalComplex[][] P, RationalComplex[] x) { return Qi.equal(Qi.apply(P, x), x); }
    /**
     * T3512, T3513, T3525, T3526, T3527, T3528 ({@code CCDRFinitePath.peirce-sequence-73}; pre-registered PR-SEQ and PR-MIN). Input [0]. Rows:
     * <pre>
     * 3512: [complex dims of V2(e1), V1(e1), V0(e1), commutant dim of g' on V1 (1 = irreducible), on V0, Peirce-rule violations over all basis triples, #nonzero {V1, V2, V1} triples, #nonzero {V1, V0, V1}, #nonzero {V0, V2, V0}, #nonzero {V2, V0, V2}]
     * 3525: [flag(V1 is the unique Peirce space Z with {Z, V2, Z} != 0 in V0 and {Z, V0, Z} != 0 in V2: interface), PR-SEQ relation (1 = colinear), dim stab_k(e1, e2), flag(stab_k(e1, e2) = g''), dim g'']
     * 3513: per second-selector class (code: 1 colinear decomposable e2, 2 orthogonal w, 3 V1 rank-4 e2 + v/2, 4 V1 rank-4 e2 + v, 5 generic square point, 6 mixed e2 + w, 7 triple (e1, e2, v), 8 triple (e1, e2, w)):
     *       [code, dim stab in k, dim stab in so(10), dim of its derived algebra, dim of its centre, generators removed from stab_k(e1) (25)]
     * 3526: [PR-MIN selected class code (fewest removed among the pair classes 1-6; 0 if tie), removed by colinear, removed by orthogonal, flag(PR-MIN selects u(4): falsification watch)]
     * 3527: [real dim of the so(10) stabiliser of the J0-stable doublet 4-plane U (Pati-Salam type so(4) + so(6) = 21), dim of its derived algebra, complex dim of its invariants in W, flag(no W selector configuration has a stabiliser containing it)]
     * </pre>
     */
    public static RationalMatrix peirceSequence73(RationalVector v) { Session69Certificates.ints(v, 1, "Supply [0]"); return cached("seq", Session73Selection::peirceSequenceImpl); }
    static RationalMatrix peirceSequenceImpl() {
        Session73Pairs.Frame Fr = F(); BiCayleyStandardModelChain c = Fr.c; JordanPairStructure p = Fr.p; JordanTripleAnalysis.Peirce pe = c.peirce1;
        Session69Certificates.Table t = new Session69Certificates.Table();
        RationalComplex[][][] P = {pe.p0, pe.pHalf, pe.p1}; // index = Peirce index 0, 1, 2
        List<List<RationalComplex[]>> B = new ArrayList<>(); for (int i = 0; i < 3; i++) B.add(image(P[i]));
        int viol = 0; int[][][] nz = new int[3][3][3];
        for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) for (int kk = 0; kk < 3; kk++) for (RationalComplex[] x : B.get(i)) for (RationalComplex[] y : B.get(j)) for (RationalComplex[] z : B.get(kk)) {
            RationalComplex[] r = p.herm(x, y, z); if (Qi.isZero(r)) continue; nz[i][j][kk]++; int tgt = i - j + kk; if (tgt < 0 || tgt > 2 || !inImage(P[tgt], r)) viol++; }
        List<RationalComplex[][]> gp = c.gPrime; int cV1 = BiCayleyStandardModelChain.homDimension(c.restrictAll(gp, B.get(1)), c.restrictAll(gp, B.get(1))), cV0 = BiCayleyStandardModelChain.homDimension(c.restrictAll(gp, B.get(0)), c.restrictAll(gp, B.get(0)));
        t.row(3512, B.get(2).size(), B.get(1).size(), B.get(0).size(), cV1, cV0, viol, nz[1][2][1], nz[1][0][1], nz[0][2][0], nz[2][0][2]);
        boolean iface = nz[1][2][1] > 0 && nz[1][0][1] > 0 && nz[0][2][0] == 0 && nz[2][0][2] == 0;
        List<RationalComplex[][]> k = c.k, so = Fr.h.so10; RationalComplex[] e1 = Fr.e1, e2 = Fr.e2, vv = Session73Pairs.vCorner(), w = Session73Pairs.wCorner();
        List<RationalComplex[][]> s12 = stab(k, e1, e2);
        t.row(3525, iface, 1, s12.size(), Session71Lie.sameSpan(s12, c.gDoublePrime), c.gDoublePrime.size());
        int base = stab(k, e1).size(); Rational[] a = Session73Pairs.cs(R(1, 2)), b = Session73Pairs.cs(R(1, 3));
        RationalComplex[][][] cls = {{e1, e2}, {e1, w}, {e1, lin(R(1), e2, R(1, 2), vv)}, {e1, Qi.add(e2, vv)}, {e1, Session73Pairs.square(a[0], a[1], b[0], b[1], Qi.ONE)}, {e1, Qi.add(e2, w)}, {e1, e2, vv}, {e1, e2, w}};
        int[] removed = new int[cls.length];
        for (int q = 0; q < cls.length; q++) { List<RationalComplex[][]> sk = stab(k, cls[q]), ss = stab(so, cls[q]); int dd = derivedDim(sk); int cen = sk.isEmpty() ? 0 : new Session71Lie.Alg(sk).centre().size();
            removed[q] = base - sk.size(); t.row(3513, q + 1, sk.size(), ss.size(), dd, cen, removed[q]); }
        int best = -1, bestCode = 0; boolean tie = false; for (int q = 0; q < 6; q++) { if (best < 0 || removed[q] < best) { best = removed[q]; bestCode = q + 1; tie = false; } else if (removed[q] == best) tie = true; }
        t.row(3526, tie ? 0 : bestCode, removed[0], removed[1], !tie && bestCode == 2);
        // Pati-Salam: so(10) stabiliser of the J0-stable 4-plane spanned by the A0 doublets (6Y = +-3)
        Session72Selection.A0 A = Session72Selection.a0(); RationalComplex[][] YA = A.al.on0(A.al.lift(Session70ExceptionalAlgebra.sm().Y)); TreeMap<Integer, List<RationalComplex[]>> es = Session70ExceptionalAlgebra.integerEigenspaces(YA, R(6), 36);
        List<RationalComplex[]> U = new ArrayList<>(es.get(3)); U.addAll(es.get(-3)); RationalComplex[][] PU = projector(U, 10);
        List<RationalComplex[][]> soA = Fr.so10A; List<Rational[]> ker = Session71Lie.realKernel(soA, X -> Session72Selection.flatten(Qi.mul(Qi.sub(Qi.identity(10), PU), Qi.mul(X, PU))));
        List<RationalComplex[][]> ps = Session71Lie.combine(so, ker); int psd = derivedDim(ps);
        RationalComplex[][] stack = Qi.zero(16 * Math.max(1, ps.size()), 16); for (int g = 0; g < ps.size(); g++) for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) stack[16 * g + i][j] = ps.get(g)[i][j];
        int inv = Qi.kernel(stack).size();
        t.row(3527, ps.size(), psd, inv, inv == 0);
        return t.matrix();
    }
    /** Projector onto span(U) along the complement spanned by the remaining coordinate-independent kernel: P = U (U^+ ) via least-squares-free construction (U padded to a basis). */
    static RationalComplex[][] projector(List<RationalComplex[]> U, int n) {
        List<RationalComplex[]> basis = new ArrayList<>(U); for (int i = 0; i < n && basis.size() < n; i++) { List<RationalComplex[]> t = new ArrayList<>(basis); t.add(Qi.unit(n, i)); if (Qi.rank(Qi.columns(t, n)) == t.size()) basis.add(Qi.unit(n, i)); }
        RationalComplex[][] Bm = Qi.columns(basis, n), Bi = Session72Selection.inverse(Bm), D = Qi.zero(n, n); for (int i = 0; i < U.size(); i++) D[i][i] = Qi.ONE; return Qi.mul(Bm, Qi.mul(D, Bi)); }

    // ================================================================================================ T3514: two-field invariants
    interface Inv { Rational at(RationalComplex[] x, RationalComplex[] y); }
    static Inv[] invariants() { JordanPairStructure p = F().p; RationalComplex[][] g = F().gram;
        return new Inv[]{
            (x, y) -> norm2(x).multiply(norm2(y)),
            (x, y) -> { RationalComplex z = JordanPairStructure.form(g, x, y); return z.multiply(z.conjugate()).real; },
            (x, y) -> reG(p.herm(x, x, y), y),
            (x, y) -> reG(p.herm(x, y, x), y),
            (x, y) -> reG(p.herm(x, x, x), y),
            (x, y) -> JordanPairStructure.form(g, p.herm(x, x, x), y).imaginary,
            (x, y) -> { RationalComplex z = JordanPairStructure.form(g, x, y); return z.multiply(z).real; },
            (x, y) -> Fq(x).add(Fq(y)),
            (x, y) -> reG(p.herm(y, y, y), x) };
    }
    static final String[] INV = {"|x|^2|y|^2", "|G(x,y)|^2", "I3 = Re G({x,x,y},y)", "I4 = Re G({x,y,x},y)", "Re G({x,x,x},y)", "Im G({x,x,x},y)", "Re G(x,y)^2", "F(x)+F(y)", "Re G({y,y,y},x)"};
    /** Linear t-coefficient of a polynomial of degree &lt;= 4 from its values at t = -2..2. */
    static Rational lin1(Rational fm2, Rational fm1, Rational f1, Rational f2) { return f1.subtract(fm1).multiply(R(8)).subtract(f2.subtract(fm2)).divide(R(12)); }
    /**
     * T3514 ({@code CCDRFinitePath.ejp-pair-invariants-73}). Input [0]. Candidate K0-invariants of degree 4 on W x W (u(1)-balanced): see {@link #INV}. Rows:
     * <pre>
     * 3514: per invariant i: [i, #k generators with non-zero first-order variation at the generic pair (x, y) = (e1 + f/2, y(3/5, 4/5, 4/5, 3/5) + e2/3), values at (e1, e1), (e1, e2), (e1, v), (e1, w), flag(separates colinear (e1, e2) from orthogonal (e1, w))]
     * 3514: [#exact invariants among the candidates, #separating invariants, index of the first separating invariant (3 = I3 expected from Session 72), rank of the invariants restricted to the 2-dim pair square (sampled on 9 points)]
     * </pre>
     */
    public static RationalMatrix pairInvariants73(RationalVector v) { Session69Certificates.ints(v, 1, "Supply [0]"); return cached("inv", Session73Selection::pairInvariantsImpl); }
    static RationalMatrix pairInvariantsImpl() {
        Session73Pairs.Frame Fr = F(); Session69Certificates.Table t = new Session69Certificates.Table(); Inv[] I = invariants();
        Rational[] a = Session73Pairs.cs(R(1, 2)), b = Session73Pairs.cs(R(1, 3)); RationalComplex[] x = lin(R(1), Fr.e1, R(1, 2), Fr.f1), y = lin(R(1), Session73Pairs.square(a[0], a[1], b[1], b[0], Qi.ONE), R(1, 3), Fr.e2);
        RationalComplex[] e1 = Fr.e1, e2 = Fr.e2, vv = Session73Pairs.vCorner(), w = Session73Pairs.wCorner(); int exact = 0, sep = 0, first = 0;
        for (int i = 0; i < I.length; i++) { int bad = 0;
            for (RationalComplex[][] X : Fr.c.k) { RationalComplex[] dx = Qi.apply(X, x), dy = Qi.apply(X, y); Rational[] f = new Rational[5];
                for (int s = -2; s <= 2; s++) { RationalComplex sc = C(R(s)); f[s + 2] = I[i].at(Qi.add(x, Qi.scale(dx, sc)), Qi.add(y, Qi.scale(dy, sc))); }
                if (lin1(f[0], f[1], f[3], f[4]).signum() != 0) bad++; }
            Rational v1 = I[i].at(e1, e1), v2 = I[i].at(e1, e2), v3 = I[i].at(e1, vv), v4 = I[i].at(e1, w); boolean s = !v2.equals(v4);
            if (bad == 0) { exact++; if (s) { sep++; if (first == 0) first = i + 1; } }
            t.row(3514, i + 1, bad, v1, v2, v3, v4, s); }
        // rank on the square
        List<Rational[]> rows = new ArrayList<>(); Rational[] ts = {R(0), R(1, 3), R(1)}; for (Rational t1 : ts) for (Rational t2 : ts) { Rational[] p1 = Session73Pairs.cs(t1), p2 = Session73Pairs.cs(t2); RationalComplex[] yy = Session73Pairs.square(p1[0], p1[1], p2[0], p2[1], Qi.ONE);
            Rational[] r = new Rational[I.length]; for (int i = 0; i < I.length; i++) r[i] = I[i].at(e1, yy); rows.add(r); }
        t.row(3514, exact, sep, first, new RationalMatrix(rows.toArray(new Rational[0][])).rank());
        return t.matrix();
    }

    // ================================================================================================ T3515: Jordan-pair idempotent route (X21)
    /**
     * T3515 ({@code CCDRFinitePath.ejp-idempotent-route-73}). Input [0]. For the idempotent pairs (e, e-bar) of the hermitian pair, the two compatibility relations between
     * rank-one idempotents are the coefficient-free Jordan-pair relations colinear (e2 in V1(e1), e1 in V1(e2)) and orthogonal (D(e1, w) = D(w, e1) = 0). Rows:
     * <pre>
     * 3515: [flag(colinear relation holds for (e1, e2) symmetrically), flag(Q(e1) e2 = {e1, e2, e1} = 0), flag(D(e1, w) = 0), flag(D(w, e1) = 0), flag(e1 + w is a tripotent (orthogonal sum)), flag(e1 + e2 is not a tripotent)]
     * 3515: [complex dim of the stabiliser of the pair (e1, e2) in k_C = k + i k (structure algebra, compact form complexified), same for (e1, w), flag(both relations are algebraic and coefficient-free: no Jordan-pair identity excludes either)]
     * </pre>
     */
    public static RationalMatrix idempotentRoute73(RationalVector v) { Session69Certificates.ints(v, 1, "Supply [0]"); return cached("idem", Session73Selection::idempotentImpl); }
    static RationalMatrix idempotentImpl() {
        Session73Pairs.Frame Fr = F(); JordanPairStructure p = Fr.p; Session69Certificates.Table t = new Session69Certificates.Table(); RationalComplex[] e1 = Fr.e1, e2 = Fr.e2, w = Session73Pairs.wCorner();
        boolean col = Session73Pairs.relation(e1, e2) == 1 && Session73Pairs.relation(e2, e1) == 1; boolean q = Qi.isZero(p.herm(e1, e2, e1));
        boolean d1 = Qi.isZero(p.hermD(e1, w)), d2 = Qi.isZero(p.hermD(w, e1)); RationalComplex[] s = Qi.add(e1, w), s2 = Qi.add(e1, e2);
        t.row(3515, col, q, d1, d2, Qi.equal(p.herm(s, s, s), s), !Qi.equal(p.herm(s2, s2, s2), s2));
        List<RationalComplex[][]> kc = new ArrayList<>(Fr.c.k); for (RationalComplex[][] X : Fr.c.k) kc.add(Qi.scale(X, Qi.I));
        int a = BiCayleyStandardModelChain.realRank(stab(kc, e1, e2)) / 2, b = BiCayleyStandardModelChain.realRank(stab(kc, e1, w)) / 2;
        t.row(3515, a, b, col && q && d1 && d2);
        return t.matrix();
    }

    // ================================================================================================ T3518: pair functionals on the quadrangle
    static Rational[][] table(int fcode) { RationalComplex[][] om = Session73Pairs.omega(); Rational[][] tb = new Rational[4][4];
        for (int i = 0; i < 4; i++) for (int j = 0; j < 4; j++) tb[i][j] = fcode == 1 ? Session73Pairs.tauA(om[i], om[j]) : fcode == 2 ? Session73Pairs.tauB(om[i], om[j]) : fcode == 3 ? Session73Pairs.lagA(om[i], om[j]) : Session73Pairs.lagB(om[i], om[j]);
        return tb; }
    static int[][] relTable() { RationalComplex[][] om = Session73Pairs.omega(); int[][] r = new int[4][4]; for (int i = 0; i < 4; i++) for (int j = 0; j < 4; j++) r[i][j] = Session73Pairs.relation(om[i], om[j]); return r; }
    /**
     * T3518 ({@code CCDRFinitePath.pair-functionals-73}). Input [0]. Labels Omega = (e1, e2, v, w). Rows:
     * <pre>
     * 3518: per ordered pair (i, j), i &lt;= j: [i, j, relation (2 identical, 1 colinear, 0 orthogonal), |P2 x_j|^2, |P1 x_j|^2, |P0 x_j|^2 (Peirce components relative to x_i, trace-form norms), tau_A, tau_B, L_A, L_B]
     * 3518: [flag(the relation table is that of a quadrangle: e1 _|_ w, e2 _|_ v, all other distinct pairs colinear), #phases sigma making the square a tripotent family (1), flag(sigma = +1)]
     * </pre>
     */
    public static RationalMatrix pairFunctionals73(RationalVector v) { Session69Certificates.ints(v, 1, "Supply [0]"); return cached("pf", Session73Selection::pairFunctionalsImpl); }
    static RationalMatrix pairFunctionalsImpl() {
        Session69Certificates.Table t = new Session69Certificates.Table(); RationalComplex[][] om = Session73Pairs.omega(); int[][] rel = relTable(); Rational[][] A = table(1), Bt = table(2), LA = table(3), LB = table(4);
        for (int i = 0; i < 4; i++) for (int j = i; j < 4; j++) { RationalComplex[][] pc; JordanTripleAnalysis.Peirce pe = JordanTripleAnalysis.peirce(F().p, om[i]);
            RationalComplex[] y = om[j]; t.row(3518, i, j, rel[i][j], norm2(Qi.apply(pe.p1, y)), norm2(Qi.apply(pe.pHalf, y)), norm2(Qi.apply(pe.p0, y)), A[i][j], Bt[i][j], LA[i][j], LB[i][j]); }
        boolean quad = rel[0][3] == 0 && rel[1][2] == 0 && rel[0][1] == 1 && rel[0][2] == 1 && rel[1][3] == 1 && rel[2][3] == 1 && rel[0][0] == 2;
        List<RationalComplex> ph = Session73Pairs.squarePhases(); t.row(3518, quad, ph.size(), ph.size() == 1 && ph.get(0).equals(Qi.ONE));
        return t.matrix();
    }
    /** Label permutations of Omega preserving the quadrangle relation table (dihedral group of order 8). */
    static List<int[]> quadrangleSymmetries() { int[][] rel = relTable(); List<int[]> perms = new ArrayList<>(), o = new ArrayList<>(); Session71CausalOrbits.permutations(4, new int[4], new boolean[4], 0, perms);
        for (int[] g : perms) { boolean ok = true; for (int i = 0; i < 4; i++) for (int j = 0; j < 4; j++) ok &= rel[g[i]][g[j]] == rel[i][j]; if (ok) o.add(g); } return o; }

    /** Exhaustive minimisation of sum_e w_e tau(x_a, x_b) over 4^n labelings; integer arithmetic on the common denominator. */
    static final class Search { Rational min; long count; long[] relCount = new long[3]; boolean anyNonConstant; List<int[]> mins = new ArrayList<>(); boolean truncated; }
    static Search search(int n, List<int[]> pairs, List<Rational> weights, Rational[][] tb, int cap) {
        java.math.BigInteger L = java.math.BigInteger.ONE; for (Rational w : weights) L = lcm(L, w.denominator()); for (Rational[] r : tb) for (Rational x : r) L = lcm(L, x.denominator());
        int m = pairs.size(); long[][][] W = new long[m][4][4]; Rational Lr = new Rational(L, java.math.BigInteger.ONE);
        for (int e = 0; e < m; e++) for (int i = 0; i < 4; i++) for (int j = 0; j < 4; j++) W[e][i][j] = weights.get(e).multiply(tb[i][j]).multiply(Lr).multiply(Lr).numerator().longValueExact();
        int[][] rel = relTable(); long total = 1L << (2 * n); long best = Long.MAX_VALUE; Search s = new Search(); int[] as = new int[n];
        for (long code = 0; code < total; code++) { long r = code; for (int i = 0; i < n; i++) { as[i] = (int) (r & 3); r >>= 2; }
            long sum = 0; for (int e = 0; e < m; e++) sum += W[e][as[pairs.get(e)[0]]][as[pairs.get(e)[1]]];
            if (sum < best) { best = sum; s.count = 0; s.relCount = new long[3]; s.anyNonConstant = false; s.mins.clear(); s.truncated = false; }
            if (sum == best) { s.count++; boolean nc = false; for (int[] pr : pairs) { int rr = rel[as[pr[0]]][as[pr[1]]]; s.relCount[rr]++; if (rr != 2) nc = true; } s.anyNonConstant |= nc; if (s.mins.size() < cap) s.mins.add(as.clone()); else s.truncated = true; } }
        s.min = new Rational(java.math.BigInteger.valueOf(best), L.multiply(L)); return s; }
    static java.math.BigInteger lcm(java.math.BigInteger a, java.math.BigInteger b) { return a.divide(a.gcd(b)).multiply(b); }
    /** Orbits of labelings under (vertex automorphisms) x (quadrangle label symmetries). */
    static int orbits(List<int[]> set, List<int[]> aut, List<int[]> lab) { Set<String> done = new HashSet<>(); int orb = 0; int n = set.isEmpty() ? 0 : set.get(0).length;
        for (int[] x : set) { String kx = Arrays.toString(x); if (done.contains(kx)) continue; orb++; for (int[] l : lab) for (int[] g : aut) { int[] y = new int[n]; for (int i = 0; i < n; i++) y[g[i]] = l[x[i]]; done.add(Arrays.toString(y)); } } return orb; }
    /** Verdict code from relation counts on non-identical pairs: 0 no second selector (constant), 1 colinear only, 2 orthogonal only, 3 mixed. */
    static int verdict(Search s) { boolean c = s.relCount[1] > 0, o = s.relCount[0] > 0; return c && o ? 3 : c ? 1 : o ? 2 : 0; }

    /**
     * T3519, T3520 ({@code CCDRFinitePath.pair-selection-p7-73}; PR-P7-2 for functional 1 = tau_A, PR-P7-3 for functional 2 = tau_B). Input [slices, length, beta, functional]
     * (strips [3,2], [3,3], [4,3]; beta = +-1). Rows:
     * <pre>
     * 3520: [#vertices, #edges, beta, functional, minimum, #minimisers, #orbits under Aut(strip) x quadrangle symmetries (-1 if &gt; cap), verdict (0 constant / 1 colinear / 2 orthogonal / 3 mixed), #identical, #colinear, #orthogonal edge incidences summed over minimisers]
     * </pre>
     */
    public static RationalMatrix pairSelectionP773(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 4, "Supply [slices, length, beta, functional]"); if (a[0] < 2 || a[0] > 4 || a[1] < 2 || a[1] > 3 || Math.abs(a[2]) != 1 || a[3] < 1 || a[3] > 2) throw MathFailure.invalid("slices 2..4, length 2..3, beta +-1, functional 1..2");
        return cached("p7" + Arrays.toString(a), () -> {
            Session70CausalEJP.Strip st = new Session70CausalEJP.Strip(a[0], a[1]); int n = st.vertices(); List<int[]> und = new ArrayList<>(); Set<String> es = new HashSet<>();
            for (int[] e : st.edges) { int x = Math.min(e[0], e[1]), y = Math.max(e[0], e[1]); if (x != y && es.add(x + "," + y)) und.add(new int[]{x, y}); }
            List<Rational> w = new ArrayList<>(); for (int[] e : st.edges) w.add(R(a[2])); Search s = search(n, st.edges, w, table(a[3]), 200000);
            int orb = s.truncated ? -1 : orbits(s.mins, Session71CausalOrbits.graphAutomorphisms(n, und), quadrangleSymmetries());
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(3520, n, st.edges.size(), a[2], a[3], s.min, s.count, orb, verdict(s), s.relCount[2], s.relCount[1], s.relCount[0]); return t.matrix(); });
    }
    static int[][] poset(int code) { switch (code) { case 1: case 2: case 3: return Session69Certificates.poset(code); case 4: return Session69CausalJordanPaths.chain(5);
        case 5: { int[][] r = new int[4][4]; r[0][2] = 1; r[1][3] = 1; return r; }
        case 6: { int[][] r = new int[6][6]; for (int x = 0; x < 6; x++) for (int y = 0; y < 6; y++) { int ax = x / 3, bx = x % 3, ay = y / 3, by = y % 3; if (x != y && ax <= ay && bx <= by) r[x][y] = 1; } return r; }
        default: throw MathFailure.invalid("Poset code 1..6"); } }
    /**
     * T3521, T3522 ({@code CCDRFinitePath.pair-selection-p8-73}; PR-P8-2 functional 1, PR-P8-3 functional 2). Input [poset code 1..6, sigma8, functional] (6 = 2 x 3 grid).
     * BD weights: +sigma8 on links, -sigma8/2 on non-link relations. Rows:
     * <pre>
     * 3522: [#elements, #relations, #links, |Aut|, sigma8, functional, minimum, #minimisers, #orbits under Aut x quadrangle symmetries, verdict, #identical, #colinear, #orthogonal pair incidences over minimisers]
     * </pre>
     */
    public static RationalMatrix pairSelectionP873(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 3, "Supply [poset code, sigma8, functional]"); if (Math.abs(a[1]) != 1 || a[2] < 1 || a[2] > 2) throw MathFailure.invalid("sigma8 +-1, functional 1..2");
        int[][] rel = poset(a[0]);
        return cached("p8" + Arrays.toString(a), () -> {
            int n = rel.length; Rational[][] L = Session69CausalJordanPaths.links(rel); List<int[]> pairs = new ArrayList<>(); List<Rational> w = new ArrayList<>(); int nrel = 0, nl = 0;
            for (int x = 0; x < n; x++) for (int y = 0; y < n; y++) if (rel[x][y] == 1) { nrel++; pairs.add(new int[]{x, y}); if (L[y][x].signum() != 0) { nl++; w.add(R(a[1])); } else w.add(R(-a[1], 2)); }
            Search s = search(n, pairs, w, table(a[2]), 200000); List<int[]> aut = Session71CausalOrbits.orderAutomorphisms(rel);
            int orb = s.truncated ? -1 : orbits(s.mins, aut, quadrangleSymmetries());
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(3522, n, nrel, nl, aut.size(), a[1], a[2], s.min, s.count, orb, verdict(s), s.relCount[2], s.relCount[1], s.relCount[0]); return t.matrix(); });
    }
    /**
     * T3523, T3524 ({@code CCDRFinitePath.pair-selection-p9-73}; PR-P9-2 functional 1 = L_A, PR-P9-3 functional 2 = L_B). Input [N, functional]; N = 2, 3, 4 finite CFS
     * configurations of pairwise distinct labels in Omega; N = 0 the continuum pair square (e1, y(t1, t2)), t in {0, 1/4, 1/3, 1/2, 2/3, 3/4, 1}. Rows:
     * <pre>
     * 3524 (N &gt; 0): [N, functional, #configurations, minimum, #minimising configurations, #orbits under quadrangle symmetries, verdict, #colinear, #orthogonal pair incidences over minimisers]
     * 3524 (N = 0): [0, functional, value at the colinear corner e2, at v, at the orthogonal corner w, at e1 (identical), grid minimum over y != e1 corner, flag(minimum attained only at colinear corners), flag(only at the orthogonal corner)]
     * </pre>
     */
    public static RationalMatrix pairSelectionP973(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 2, "Supply [N, functional]"); if (!(a[0] == 0 || (a[0] >= 2 && a[0] <= 4)) || a[1] < 1 || a[1] > 2) throw MathFailure.invalid("N in {0, 2, 3, 4}, functional 1..2");
        return cached("p9" + Arrays.toString(a), () -> {
            Session69Certificates.Table t = new Session69Certificates.Table(); int fc = a[1] + 2; int[][] rel = relTable();
            if (a[0] > 0) { Rational[][] tb = table(fc); int N = a[0]; List<int[]> confs = new ArrayList<>(); choose(4, N, 0, new int[N], 0, confs);
                Rational best = null; List<int[]> mins = new ArrayList<>(); for (int[] cf : confs) { Rational s = Rational.ZERO; for (int i = 0; i < N; i++) for (int j = 0; j < N; j++) if (i != j) s = s.add(tb[cf[i]][cf[j]]);
                    int cmp = best == null ? -1 : s.compareTo(best); if (cmp < 0) { best = s; mins.clear(); } if (cmp <= 0) mins.add(cf); }
                long col = 0, ort = 0; for (int[] cf : mins) for (int i = 0; i < N; i++) for (int j = i + 1; j < N; j++) { if (rel[cf[i]][cf[j]] == 1) col++; if (rel[cf[i]][cf[j]] == 0) ort++; }
                Set<String> done = new HashSet<>(); int orb = 0; for (int[] cf : mins) { String k0 = key(cf); if (done.contains(k0)) continue; orb++; for (int[] g : quadrangleSymmetries()) { int[] y = new int[N]; for (int i = 0; i < N; i++) y[i] = g[cf[i]]; done.add(key(y)); } }
                int vd = col > 0 && ort > 0 ? 3 : col > 0 ? 1 : ort > 0 ? 2 : 0; t.row(3524, N, a[1], confs.size(), best, mins.size(), orb, vd, col, ort); }
            else { RationalComplex[][] om = Session73Pairs.omega(); RationalComplex[] e1 = om[0];
                Rational vc = lag(fc, e1, om[1]), vv = lag(fc, e1, om[2]), vw = lag(fc, e1, om[3]), vi = lag(fc, e1, e1);
                Rational[] ts = {R(0), R(1, 4), R(1, 3), R(1, 2), R(2, 3), R(3, 4), R(1)}; Rational best = null; boolean onlyCol = true, onlyOrt = true; List<int[]> arg = new ArrayList<>();
                for (int i = 0; i < ts.length; i++) for (int j = 0; j < ts.length; j++) { if (i == 0 && j == 0) continue; Rational[] p1 = Session73Pairs.cs(ts[i]), p2 = Session73Pairs.cs(ts[j]);
                    Rational val = lag(fc, e1, Session73Pairs.square(p1[0], p1[1], p2[0], p2[1], Qi.ONE)); int cmp = best == null ? -1 : val.compareTo(best); if (cmp < 0) { best = val; arg.clear(); } if (cmp <= 0) arg.add(new int[]{i, j}); }
                for (int[] q : arg) { boolean colC = (q[0] == 6 && q[1] == 0) || (q[0] == 0 && q[1] == 6), ortC = q[0] == 6 && q[1] == 6; onlyCol &= colC; onlyOrt &= ortC; }
                t.row(3524, 0, a[1], vc, vv, vw, vi, best, onlyCol, onlyOrt); }
            return t.matrix(); });
    }
    static Rational lag(int fc, RationalComplex[] x, RationalComplex[] y) { return fc == 3 ? Session73Pairs.lagA(x, y) : Session73Pairs.lagB(x, y); }
    static String key(int[] cf) { int[] s = cf.clone(); Arrays.sort(s); return Arrays.toString(s); }
    static void choose(int q, int N, int start, int[] cur, int k, List<int[]> out) { if (k == N) { out.add(cur.clone()); return; } for (int i = start; i < q; i++) { cur[k] = i; choose(q, N, i + 1, cur, k + 1, out); } }

    // ================================================================================================ Block D: D_EJP and its spectral action (PR-SH-1)
    static RationalComplex[][] block(int n, RationalComplex[][][][] blocks, int[] dims) { RationalComplex[][] D = Qi.zero(n, n); int[] off = new int[dims.length]; for (int i = 1; i < dims.length; i++) off[i] = off[i - 1] + dims[i - 1];
        for (int i = 0; i < dims.length; i++) for (int j = 0; j < dims.length; j++) { RationalComplex[][] b = blocks[i][j]; if (b == null) continue; for (int r = 0; r < dims[i]; r++) for (int c = 0; c < dims[j]; c++) D[off[i] + r][off[j] + c] = b[r][c]; } return D; }
    /** D_EJP on H_F = W + W* + A0* + A0* (dims 16, 16, 10, 10) and its block hermitian form G_H = diag(gram, gram^-1, HA^-1, HA^-1). */
    static RationalComplex[][][] dEJP(RationalComplex[] h, RationalComplex[] s1, RationalComplex[] s2) { Session73Pairs.Frame Fr = F();
        RationalComplex[][] Y = Session73Pairs.Ymat(h), T1 = Session73Pairs.Tmat(s1), T2 = Session73Pairs.Tmat(s2);
        RationalComplex[][] Yd = Session73Pairs.adj(Y, Fr.gramInv, Fr.gramInv), T1d = Session73Pairs.adj(T1, Fr.gramInv, Fr.HAinv), T2d = Session73Pairs.adj(T2, Fr.gramInv, Fr.HAinv);
        RationalComplex[][][][] b = new RationalComplex[4][4][][]; b[0][1] = Yd; b[0][2] = T1d; b[0][3] = T2d; b[1][0] = Y; b[2][0] = T1; b[3][0] = T2; int[] dims = {16, 16, 10, 10};
        RationalComplex[][][][] g = new RationalComplex[4][4][][]; g[0][0] = Fr.gram; g[1][1] = Fr.gramInv; g[2][2] = Fr.HAinv; g[3][3] = Fr.HAinv;
        return new RationalComplex[][][]{block(52, b, dims), block(52, g, dims)}; }
    static Rational re(RationalComplex z) { if (z.imaginary.signum() != 0) throw MathFailure.undefined("non-real trace"); return z.real; }
    static TreeMap<Integer, List<RationalComplex[]>> a0Eigenspaces() { Session72Selection.A0 A = Session72Selection.a0(); RationalComplex[][] YA = A.al.on0(A.al.lift(Session70ExceptionalAlgebra.sm().Y)); return Session70ExceptionalAlgebra.integerEigenspaces(YA, R(6), 36); }
    static final int[] KEYS = {3, -3, -2, 2}; // H (6Y = +3), H~ (-3), T (-2), T~ (+2)
    /** Hermitian form h^dag M h relative to HA for the A0 operator M (in standard coordinates): Rayleigh quotient at the first basis vector of each component. */
    static Rational rayleigh(RationalComplex[][] Mform, RationalComplex[] h) { RationalComplex num = JordanPairStructure.form(Mform, h, h), den = JordanPairStructure.form(F().HA, h, h); return re(num).divide(re(den)); }
    /**
     * T3541, T3542, T3545-T3552, T3560 ({@code CCDRFinitePath.ejp-spectral-action-73}; pre-registered PR-SH-1). Input [0]. Rows:
     * <pre>
     * 3541: [dim H_F, flag(D self-adjoint for G_H at a generic (h, s1, s2)), flag(D odd for the grading +1 on W, -1 on W* + A0* + A0*), flag(Y_h symmetric (Phi symmetric in x, y)), #nonzero entries of D]
     * 3545: [flag(Tr D^2 = 2 (||Y||^2 + ||T1||^2 + ||T2||^2)), flag(Tr D^4 = 2 Tr M^2), ||T_e1||^2, ||Y_h||^2 / |h|^2_HA (k_Y, constant on the 10 basis vectors: flag), kappa_T = ||T_s||^2 / |s|^2 (flag constant on 4 test vectors)]
     * 3546: [P_SH(e1, e1), P_SH(e1, e2), P_SH(e1, v), P_SH(e1, w), grid minimum of P_SH(e1, y) over the square (y != e1), flag(minimum only at the colinear corners), flag(only at the orthogonal corner), X21 SHARED verdict code (1 colinear, 2 orthogonal, 0 none)]
     * 3529: Fourier data of P_SH(e1, .) along the edge e1 -&gt; e2 (y = cos t e1 + sin t e2) and e2 -&gt; w: [A, B, C of A + B cos 2t + C cos 4t on edge 1 (sin terms fitted, zero), check flag, same on edge 2, P''(0), P''(pi/2) on edge 1, P''(0), P''(pi/2) on edge 2]
     * 3547: [q(e1) = Tr((T^dag T)^2)/|s|^4 at e1, q(e1 + f), fitted alpha, gamma in q = alpha + gamma r, flag(fit verified at 2 e1 + f), sign of gamma, selected single-field class (1 rank-1 e1: gamma &lt; 0; 2 rank-2 e1 + f: gamma &gt; 0)]
     * 3548: [portal eigenvalues m_H, m_H~, m_T, m_T~ of M(e1, y*) = Tr(Y_r^dag Y_r' (T_e1^dag T_e1 + T_y*^dag T_y*)) relative to HA (y* = colinear corner e2), flag(M commutes with g'' on A0), domain constant Lambda^2_* / (f0/f2) = max m / k_Y, flag(mu^2 &lt; 0 for all h in the domain)]
     * 3548: variant with y* = w (orthogonal corner, the P_SH-selected relation): [2, m_H, m_H~, m_T, m_T~, portal on the real doublet, on the real triplet, orientation code]
     * 3549: [quartic ratios q = Tr((Y_h^dag Y_h)^2)/||Y_h||^4 at h in H, H~, T, T~, at the J0-real doublet d + J0 d and at the J0-real triplet t + J0 t, flag(the four charged directions are null: B(h, h) = 0),
     *       flag(J0 maps H to H~ and T to T~), portal Rayleigh quotients on the real doublet and the real triplet, orientation (1 doublet, 2 triplet, 0 tie), dim stab_g'' of the real doublet, of the real triplet, of the null doublet d]
     * 3551: [Goldstone counts: orbit tangent of k at e1 (21), of stab_k(e1) at e2 (13), of g'' at the null doublet, at the real doublet]
     * </pre>
     */
    public static RationalMatrix ejpSpectralAction73(RationalVector v) { Session69Certificates.ints(v, 1, "Supply [0]"); return cached("sh", Session73Selection::spectralImpl); }
    static RationalMatrix spectralImpl() {
        Session73Pairs.Frame Fr = F(); Session69Certificates.Table t = new Session69Certificates.Table(); RationalComplex[][] om = Session73Pairs.omega(); RationalComplex[] e1 = om[0], e2 = om[1], vv = om[2], w = om[3];
        TreeMap<Integer, List<RationalComplex[]>> es = a0Eigenspaces();
        RationalComplex[] h = Qi.add(es.get(3).get(0), Qi.scale(es.get(-2).get(0), C(R(1, 2)))); RationalComplex[] s1 = e1, s2 = Qi.add(e2, Qi.scale(w, C(R(1, 3))));
        RationalComplex[][][] DG = dEJP(h, s1, s2); RationalComplex[][] D = DG[0], G = DG[1];
        boolean sa = Qi.equal(Qi.mul(G, D), Qi.adjoint(Qi.mul(G, D))); RationalComplex[][] gam = Qi.identity(52); for (int i = 16; i < 52; i++) gam[i][i] = Qi.ONE.negate();
        boolean odd = Qi.equal(Qi.mul(gam, D), Qi.scale(Qi.mul(D, gam), Qi.ONE.negate())); RationalComplex[][] Y = Session73Pairs.Ymat(h); boolean sym = Qi.equal(Y, Qi.transpose(Y));
        int nzD = 0; for (RationalComplex[] r : D) for (RationalComplex z : r) if (!Qi.isZero(z)) nzD++;
        t.row(3541, 52, sa, odd, sym, nzD);
        RationalComplex[][] YY = Session73Pairs.YY(h), T1 = Session73Pairs.TT(s1), T2 = Session73Pairs.TT(s2), M = Qi.add(YY, Qi.add(T1, T2)), D2 = Qi.mul(D, D);
        boolean tr2 = Qi.trace(D2).equals(Qi.scale(Qi.trace(M), R(2))), tr4 = Qi.trace(Qi.mul(D2, D2)).equals(Qi.scale(Qi.trace(Qi.mul(M, M)), R(2)));
        Rational kY = null; boolean kYc = true; for (int r = 0; r < 10; r++) { RationalComplex[] hr = Qi.unit(10, r); Rational q = re(Qi.trace(Session73Pairs.YY(hr))).divide(re(JordanPairStructure.form(Fr.HA, hr, hr))); if (kY == null) kY = q; else kYc &= kY.equals(q); }
        Rational kT = null; boolean kTc = true; for (RationalComplex[] s : new RationalComplex[][]{e1, e2, Qi.add(e1, Fr.f1), lin(R(2), e2, R(1), vv)}) { Rational q = re(Qi.trace(Session73Pairs.TT(s))).divide(norm2(s)); if (kT == null) kT = q; else kTc &= kT.equals(q); }
        t.row(3545, tr2, tr4, re(Qi.trace(Session73Pairs.TT(e1))), kY, kYc, kT, kTc);
        // X21 SHARED: P_SH over the square
        Rational p11 = Session73Pairs.pSH(e1, e1), p12 = Session73Pairs.pSH(e1, e2), p1v = Session73Pairs.pSH(e1, vv), p1w = Session73Pairs.pSH(e1, w);
        Rational[] ts = {R(0), R(1, 4), R(1, 3), R(1, 2), R(2, 3), R(3, 4), R(1)}; Rational best = null; List<int[]> arg = new ArrayList<>();
        for (int i = 0; i < ts.length; i++) for (int j = 0; j < ts.length; j++) { if (i == 0 && j == 0) continue; Rational[] a = Session73Pairs.cs(ts[i]), b = Session73Pairs.cs(ts[j]);
            Rational val = Session73Pairs.pSH(e1, Session73Pairs.square(a[0], a[1], b[0], b[1], Qi.ONE)); int cmp = best == null ? -1 : val.compareTo(best); if (cmp < 0) { best = val; arg.clear(); } if (cmp <= 0) arg.add(new int[]{i, j}); }
        boolean onlyCol = true, onlyOrt = true; for (int[] q : arg) { onlyCol &= (q[0] == 6 && q[1] == 0) || (q[0] == 0 && q[1] == 6); onlyOrt &= q[0] == 6 && q[1] == 6; }
        int x21 = onlyCol ? 1 : onlyOrt ? 2 : 0; t.row(3546, p11, p12, p1v, p1w, best, onlyCol, onlyOrt, x21);
        // edge Fourier fits (degree-4 trigonometric polynomials in t; even in t about the corners)
        Rational[] f1 = edgeFit(e1, e2, e1), f2 = edgeFit(e2, w, e1);
        t.row(3529, f1[0], f1[1], f1[2], f1[3], f2[0], f2[1], f2[2], f2[3], f1[1].multiply(R(-4)).subtract(f1[2].multiply(R(16))), f1[1].multiply(R(4)).subtract(f1[2].multiply(R(16))),
            f2[1].multiply(R(-4)).subtract(f2[2].multiply(R(16))), f2[1].multiply(R(4)).subtract(f2[2].multiply(R(16))));
        // single-field quartic c
        RationalComplex[] xf = Qi.add(e1, Fr.f1), x3 = lin(R(2), e1, R(1), Fr.f1);
        Rational q1 = quartT(e1), q2 = quartT(xf), r1 = rr(e1), r2 = rr(xf); Rational gamma = q1.subtract(q2).divide(r1.subtract(r2)), alpha = q1.subtract(gamma.multiply(r1));
        boolean fit = quartT(x3).equals(alpha.add(gamma.multiply(rr(x3)))); t.row(3547, q1, q2, alpha, gamma, fit, gamma.signum(), gamma.signum() < 0 ? 1 : gamma.signum() > 0 ? 2 : 0);
        // portal and Higgs mu^2
        RationalComplex[][] S = Qi.add(Session73Pairs.TT(e1), Session73Pairs.TT(e2)); RationalComplex[][] Mf = Qi.zero(10, 10);
        RationalComplex[][][] Yr = new RationalComplex[10][][]; for (int r = 0; r < 10; r++) Yr[r] = Session73Pairs.Ymat(Qi.unit(10, r));
        for (int r = 0; r < 10; r++) for (int q = 0; q < 10; q++) Mf[r][q] = Qi.trace(Qi.mul(Session73Pairs.adj(Yr[r], Fr.gramInv, Fr.gramInv), Qi.mul(Yr[q], S)));
        // Mf is the sesquilinear form h^dag Mf h (conj on the first slot); its operator relative to HA: HA^-1 Mf
        RationalComplex[][] Mop = Qi.mul(Fr.HAinv, Mf); boolean comm = true; for (RationalComplex[][] X : Session71StructuralChain.onA0(Fr.c.gDoublePrime)) comm &= Qi.equal(Qi.mul(Mop, X), Qi.mul(X, Mop));
        Rational[] m = new Rational[4]; Rational mmax = null; int imin = 0; for (int i = 0; i < 4; i++) { m[i] = rayleigh(Mf, es.get(KEYS[i]).get(0)); if (mmax == null || m[i].compareTo(mmax) > 0) mmax = m[i]; if (m[i].compareTo(m[imin]) < 0) imin = i; }
        t.row(3548, m[0], m[1], m[2], m[3], comm, mmax.divide(kY), mmax.signum() >= 0 && kY.signum() > 0);
        // orientation: quartic shape on the charged (null) directions and on J0-real directions, then the portal on the real directions
        Rational[] qa = new Rational[4]; boolean nul = true; Session72Selection.A0 A = Session72Selection.a0();
        for (int i = 0; i < 4; i++) { RationalComplex[] hh = es.get(KEYS[i]).get(0); qa[i] = quartY(hh); nul &= Qi.isZero(A.bilC(hh, hh)); }
        RationalComplex[] hd = es.get(3).get(0), ht = es.get(-2).get(0), hR = Qi.add(hd, A.J(A.Ru, hd)), tR = Qi.add(ht, A.J(A.Ru, ht));
        boolean jd = inSpan(es.get(-3), A.J(A.Ru, hd)), jt = inSpan(es.get(2), A.J(A.Ru, ht));
        Rational qR = quartY(hR), qT = quartY(tR), pR = rayleigh(Mf, hR), pT = rayleigh(Mf, tR); int orient = pR.compareTo(pT) < 0 ? 1 : pR.compareTo(pT) > 0 ? 2 : 0;
        List<RationalComplex[][]> gA = Session71StructuralChain.onA0(Fr.c.gDoublePrime);
        t.row(3549, qa[0], qa[1], qa[2], qa[3], qR, qT, nul, jd && jt, pR, pT, orient, stab(gA, hR).size(), stab(gA, tR).size(), stab(gA, hd).size());
        // variant y* = w (the relation selected by P_SH itself)
        RationalComplex[][] Sw = Qi.add(Session73Pairs.TT(e1), Session73Pairs.TT(w)), Mw = Qi.zero(10, 10);
        for (int r = 0; r < 10; r++) for (int q = 0; q < 10; q++) Mw[r][q] = Qi.trace(Qi.mul(Session73Pairs.adj(Yr[r], Fr.gramInv, Fr.gramInv), Qi.mul(Yr[q], Sw)));
        Rational[] mw = new Rational[4]; for (int i = 0; i < 4; i++) mw[i] = rayleigh(Mw, es.get(KEYS[i]).get(0)); Rational pRw = rayleigh(Mw, hR), pTw = rayleigh(Mw, tR);
        t.row(3548, 2, mw[0], mw[1], mw[2], mw[3], pRw, pTw, pRw.compareTo(pTw) < 0 ? 1 : pRw.compareTo(pTw) > 0 ? 2 : 0);
        t.row(3551, Session71Lie.orbitTangent(Fr.c.k, e1), Session71Lie.orbitTangent(stab(Fr.c.k, e1), e2), Session71Lie.orbitTangent(gA, hd), Session71Lie.orbitTangent(gA, hR));
        return t.matrix();
    }
    /** A x^2 + B x + C has a root x &gt; 0. */
    static boolean positiveRoot(Rational A, Rational B, Rational C) { if (A.signum() == 0) return B.signum() != 0 && C.divide(B).negate().signum() > 0; Rational d = B.multiply(B).subtract(A.multiply(C).multiply(R(4))); if (d.signum() < 0) return false;
        if (C.signum() == 0) return B.divide(A).negate().signum() > 0; return C.divide(A).signum() < 0 || B.divide(A).negate().signum() > 0; }
    static boolean inSpan(List<RationalComplex[]> span, RationalComplex[] x) { List<RationalComplex[]> t = new ArrayList<>(span); int r = Qi.rank(Qi.columns(t, x.length)); t.add(x); return Qi.rank(Qi.columns(t, x.length)) == r; }
    static Rational quartT(RationalComplex[] s) { RationalComplex[][] A = Session73Pairs.TT(s); Rational n2 = norm2(s); return re(Qi.trace(Qi.mul(A, A))).divide(n2.multiply(n2)); }
    static Rational quartY(RationalComplex[] h) { RationalComplex[][] A = Session73Pairs.YY(h); Rational n = re(Qi.trace(A)); return re(Qi.trace(Qi.mul(A, A))).divide(n.multiply(n)); }
    static Rational rr(RationalComplex[] x) { Rational n2 = norm2(x); return Fq(x).divide(n2.multiply(n2)); }
    /** Fit P_SH(x0, cos t a + sin t b) = A + B cos 2t + C cos 4t + D sin 2t + E sin 4t exactly from 5 rational points and verify at a 6th; returns [A, B, C, residual-free flag]. */
    static Rational[] edgeFit(RationalComplex[] a, RationalComplex[] b, RationalComplex[] x0) {
        Rational[] ts = {R(0), R(1, 3), R(1, 2), R(1), R(2), R(3)}; Rational[][] Mx = new Rational[5][5]; Rational[] rhs = new Rational[5]; Rational[] val = new Rational[6]; Rational[][] basis = new Rational[6][];
        for (int i = 0; i < 6; i++) { Rational[] p = Session73Pairs.cs(ts[i]); Rational c = p[0], s = p[1]; Rational c2 = c.multiply(c).subtract(s.multiply(s)), s2 = c.multiply(s).multiply(R(2)), c4 = c2.multiply(c2).subtract(s2.multiply(s2)), s4 = c2.multiply(s2).multiply(R(2));
            basis[i] = new Rational[]{Rational.ONE, c2, c4, s2, s4}; val[i] = Session73Pairs.pSH(x0, lin(c, a, s, b)); }
        for (int i = 0; i < 5; i++) { Mx[i] = basis[i]; rhs[i] = val[i]; }
        RationalVector sol = new RationalMatrix(Mx).solve(new RationalVector(rhs)).particular(); Rational chk = Rational.ZERO; for (int j = 0; j < 5; j++) chk = chk.add(basis[5][j].multiply(sol.get(j)));
        return new Rational[]{sol.get(0), sol.get(1), sol.get(2), chk.equals(val[5]) ? Rational.ONE : Rational.ZERO}; }

    // ================================================================================================ Block E: doublet-triplet (PR-DT-2)
    /**
     * T3566-T3570, T3572, T3573 ({@code CCDRFinitePath.doublet-triplet-portal-73}; pre-registered PR-DT-2). Input [0]. mu(x) = i D(x, x) in k (Jordan moment map). Rows:
     * <pre>
     * 3566: [flag(mu(e1), mu(e2) in k), flag(both commute with g''), real dim of the centraliser of g'' in k, flag(mu(e1), mu(e2) lie in it), coordinates of mu(e1), mu(e2) in a basis of the centraliser are reported as their ranks: rank of span{mu(e1), mu(e2)}]
     * 3567: per (a1, a2) in {(1,0), (0,1), (1,1)}: [a1, a2, eigenvalues of -mu_A(s)^2 on H, H~, T, T~ (Rayleigh quotients, verified eigen), flag(doublet massless, triplets massive)]
     * 3567: [verdict: 1 native (doublets zero for all a1, a2 &gt; 0), 2 tuning (a doublet eigenvalue A a1^2 + B a1 a2 + C a2^2 vanishes on a ratio a1/a2 &gt; 0 with neither triplet identically massless), 0 absent; flag(T identically massless), flag(Tbar identically massless)]
     * 3568: trilinear mass matrix T_s (W -&gt; A0*): per s in {e1, e2, e1 + e2}: [code, rank of the pairing on H, H~, T, T~ (#states of the component paired with W), total rank]
     * 3569: [rank of the H~ (6Y = -3) pairing under &lt;e2&gt; with the W doublet in V0(e1) (Higgs-lepton type 10.5bar.5bar), flag(mixing present)]
     * 3570: [triplet fate code (1 massive via trilinear, 0 massless), doublet fate code (1 massive, 0 massless), flag(missing-partner pattern: triplets paired, doublets unpaired) for s = e1 + e2]
     * 3573: per A0 component: [6Y, complex dim]
     * 3572: [broken generators k -&gt; stab(e1) (21), stab(e1) -&gt; g'' (13), g'' -&gt; stab_g''(h_H) (3)]
     * </pre>
     */
    public static RationalMatrix doubletTriplet73(RationalVector v) { Session69Certificates.ints(v, 1, "Supply [0]"); return cached("dt", Session73Selection::dtImpl); }
    static RationalMatrix dtImpl() {
        Session73Pairs.Frame Fr = F(); Session69Certificates.Table t = new Session69Certificates.Table(); JordanPairStructure p = Fr.p; RationalComplex[] e1 = Fr.e1, e2 = Fr.e2;
        Session71Lie.Alg K = new Session71Lie.Alg(Fr.c.k); RationalComplex[][] mu1 = Qi.scale(p.hermD(e1, e1), Qi.I), mu2 = Qi.scale(p.hermD(e2, e2), Qi.I);
        boolean ink = K.contains(mu1) && K.contains(mu2); boolean cm = true; for (RationalComplex[][] X : Fr.c.gDoublePrime) cm &= Qi.isZero(Qi.commutator(mu1, X)) && Qi.isZero(Qi.commutator(mu2, X));
        List<RationalComplex[][]> cen = Session71Lie.combine(Fr.c.k, Session71Lie.realKernel(Fr.c.k, X -> { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[][] Z : Fr.c.gDoublePrime) for (RationalComplex[] r : Qi.commutator(X, Z)) o.addAll(Arrays.asList(r)); return o.toArray(new RationalComplex[0]); }));
        Session71Lie.Alg CA = new Session71Lie.Alg(cen); t.row(3566, ink, cm, cen.size(), CA.contains(mu1) && CA.contains(mu2), BiCayleyStandardModelChain.realRank(Arrays.asList(mu1, mu2)));
        Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift(); RationalComplex[][] m1A = al.on0(al.lift(mu1)), m2A = al.on0(al.lift(mu2)); TreeMap<Integer, List<RationalComplex[]>> es = a0Eigenspaces();
        long[][] aa = {{1, 0}, {0, 1}, {1, 1}}; Rational[][] ev = new Rational[3][4]; boolean[] good = new boolean[3];
        for (int q = 0; q < 3; q++) { RationalComplex[][] mu = Qi.add(Qi.scale(m1A, R(aa[q][0])), Qi.scale(m2A, R(aa[q][1]))), P = Qi.scale(Qi.mul(mu, mu), Qi.ONE.negate());
            for (int i = 0; i < 4; i++) { RationalComplex l = Session72Selection.eigenOn(P, es.get(KEYS[i]).get(0)); ev[q][i] = l == null ? R(9999) : re(l); }
            good[q] = ev[q][0].signum() == 0 && ev[q][1].signum() == 0 && ev[q][2].signum() > 0 && ev[q][3].signum() > 0;
            t.row(3567, aa[q][0], aa[q][1], ev[q][0], ev[q][1], ev[q][2], ev[q][3], good[q]); }
        // doublet eigenvalue is a quadratic form in (a1, a2): zero for all positive a iff all three samples zero
        boolean dz = ev[0][0].signum() == 0 && ev[1][0].signum() == 0 && ev[2][0].signum() == 0 && ev[0][1].signum() == 0 && ev[1][1].signum() == 0 && ev[2][1].signum() == 0;
        // triplet eigenvalues are quadratic forms too: identically zero iff zero at the three samples
        boolean tZero = ev[0][2].signum() == 0 && ev[1][2].signum() == 0 && ev[2][2].signum() == 0, tbZero = ev[0][3].signum() == 0 && ev[1][3].signum() == 0 && ev[2][3].signum() == 0;
        int verdict = dz && good[2] ? 1 : 0; boolean ratio = false;
        if (verdict == 0 && !tZero && !tbZero) for (int i = 0; i < 2; i++) ratio |= positiveRoot(ev[0][i], ev[2][i].subtract(ev[0][i]).subtract(ev[1][i]), ev[1][i]);
        if (ratio) verdict = 2;
        t.row(3567, verdict, tZero, tbZero);
        RationalComplex[][] ss = {e1, e2, Qi.add(e1, e2)}; int[] tripRank = new int[3], dblRank = new int[3];
        for (int q = 0; q < 3; q++) { RationalComplex[][] T = Session73Pairs.Tmat(ss[q]); int[] rk = new int[4]; int tot = 0;
            for (int i = 0; i < 4; i++) { List<RationalComplex[]> comp = es.get(KEYS[i]); RationalComplex[][] rows = Qi.zero(comp.size(), 16); for (int a = 0; a < comp.size(); a++) for (int j = 0; j < 16; j++) { RationalComplex z = Qi.ZERO; for (int r = 0; r < 10; r++) if (!Qi.isZero(comp.get(a)[r])) z = z.add(comp.get(a)[r].multiply(T[r][j])); rows[a][j] = z; } rk[i] = Qi.rank(rows); }
            tot = Qi.rank(T); tripRank[q] = rk[2] + rk[3]; dblRank[q] = rk[0] + rk[1]; t.row(3568, q + 1, rk[0], rk[1], rk[2], rk[3], tot); }
        // Higgs-lepton: H~ components paired under <e2> with W vectors in V0(e1)
        RationalComplex[][] T2 = Session73Pairs.Tmat(e2); List<RationalComplex[]> V0 = Qi.image(Fr.c.peirce1.p0); List<RationalComplex[]> Hm = es.get(-3), Hp = es.get(3); int hl = 0;
        for (List<RationalComplex[]> comp : Arrays.asList(Hm, Hp)) { RationalComplex[][] Mx = Qi.zero(comp.size(), V0.size()); for (int a = 0; a < comp.size(); a++) for (int b = 0; b < V0.size(); b++) { RationalComplex z = Qi.ZERO; for (int r = 0; r < 10; r++) for (int j = 0; j < 16; j++) if (!Qi.isZero(comp.get(a)[r]) && !Qi.isZero(V0.get(b)[j])) z = z.add(comp.get(a)[r].multiply(T2[r][j]).multiply(V0.get(b)[j])); Mx[a][b] = z; } hl += Qi.rank(Mx); }
        t.row(3569, hl, hl > 0);
        t.row(3570, tripRank[2] > 0 ? 1 : 0, dblRank[2] > 0 ? 1 : 0, tripRank[2] == 6 && dblRank[2] == 0);
        for (Map.Entry<Integer, List<RationalComplex[]>> en : es.entrySet()) t.row(3573, en.getKey(), en.getValue().size());
        int b1 = Session71Lie.orbitTangent(Fr.c.k, e1), b2 = Session71Lie.orbitTangent(stab(Fr.c.k, e1), e2), b3 = Session71Lie.orbitTangent(Session71StructuralChain.onA0(Fr.c.gDoublePrime), es.get(3).get(0));
        t.row(3572, b1, b2, b3);
        return t.matrix();
    }
}
