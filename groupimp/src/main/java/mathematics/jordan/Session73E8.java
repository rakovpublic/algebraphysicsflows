package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 73 Block F (T3586-T3592): e8 from the native Freudenthal triple system of Session 71 ({@link Session71Families}, M = 56, e7 = its
 * invariance algebra of dimension 133). Construction (equivalent to the 5-grading C + 56 + (e7 + C) + 56 + C, with sl2 = C + C + C in degrees -2, 0, 2):
 * g = e7 + sl2 + M (x) C^2 with
 * [X, m (x) u] = X m (x) u, [a, m (x) u] = m (x) a u, and [m (x) u, n (x) v] = c1 eps(u, v) Lambda(m, n) + c2 omega(m, n) S(u, v),
 * where Lambda(m, n) in e7 is defined by K(X, Lambda(m, n)) = omega(X m, n) (K = trace form of e7 on M), S(u, v) w = eps(v, w) u + eps(u, w) v.
 * The ratio c1 : c2 is not chosen: it is the unique solution of the odd-odd-odd Jacobi identity on sample triples (computed).
 */
public final class Session73E8 {
    private Session73E8() {}
    static Rational R(long v) { return Rational.of(v); }
    static final int E7 = 133, SL = 3, ODD = 112, DIM = E7 + SL + ODD;

    static final class Data {
        final Session71Families.FTS f = Session71Families.fts(); final Session71Lie.Alg e7 = f.e7; final Rational[][][] X = new Rational[E7][][]; final Rational[][] Om = new Rational[56][56]; final RationalMatrix Kinv;
        Rational c1 = Rational.ONE, c2 = Rational.ONE; int jacobiSolutions = -1;
        Data() {
            if (e7.dim() != E7) throw MathFailure.undefined("e7 dimension " + e7.dim());
            for (int a = 0; a < E7; a++) { RationalComplex[][] m = e7.b.get(a); X[a] = new Rational[56][56]; for (int i = 0; i < 56; i++) for (int j = 0; j < 56; j++) X[a][i][j] = m[i][j].real; }
            for (int i = 0; i < 56; i++) for (int j = 0; j < 56; j++) Om[i][j] = Session71Families.omega(Session71Families.unit(i), Session71Families.unit(j));
            Kinv = new RationalMatrix(e7.traceForm()).inverse();
        }
        Rational om(Rational[] m, Rational[] n) { Rational s = Rational.ZERO; for (int i = 0; i < 56; i++) if (m[i].signum() != 0) for (int j = 0; j < 56; j++) if (n[j].signum() != 0 && Om[i][j].signum() != 0) s = s.add(m[i].multiply(Om[i][j]).multiply(n[j])); return s; }
        Rational[] act(int a, Rational[] m) { Rational[] o = new Rational[56]; for (int i = 0; i < 56; i++) { Rational s = Rational.ZERO; for (int j = 0; j < 56; j++) if (m[j].signum() != 0 && X[a][i][j].signum() != 0) s = s.add(X[a][i][j].multiply(m[j])); o[i] = s; } return o; }
        Rational[] actE7(Rational[] c, Rational[] m) { Rational[] o = zeros(56); for (int a = 0; a < E7; a++) if (c[a].signum() != 0) { Rational[] y = act(a, m); for (int i = 0; i < 56; i++) o[i] = o[i].add(c[a].multiply(y[i])); } return o; }
        /** Lambda(m, n) in e7 coordinates. */
        Rational[] lambda(Rational[] m, Rational[] n) { Rational[] w = new Rational[E7]; for (int a = 0; a < E7; a++) w[a] = om(act(a, m), n);
            Rational[] o = zeros(E7); for (int b = 0; b < E7; b++) { Rational s = Rational.ZERO; for (int a = 0; a < E7; a++) if (w[a].signum() != 0) s = s.add(w[a].multiply(Kinv.get(a, b))); o[b] = s; } return o; }
    }
    private static volatile Data data;
    static Data data() { Data d = data; if (d == null) { synchronized (Session73E8.class) { if (data == null) { Data x = new Data(); solveRatio(x); data = x; } d = data; } } return d; }
    static Rational[] zeros(int n) { Rational[] z = new Rational[n]; Arrays.fill(z, Rational.ZERO); return z; }
    static Rational eps(int u, int v) { return u == v ? Rational.ZERO : (u == 0 ? Rational.ONE : Rational.ONE.negate()); }
    /** sl2 element (h, e, f) as a 2x2 matrix. */
    static Rational[][] sl(Rational[] a) { return new Rational[][]{{a[0], a[1]}, {a[2], a[0].negate()}}; }
    static Rational[] slCoords(Rational[][] m) { return new Rational[]{m[0][0], m[0][1], m[1][0]}; }
    static Rational[] S(int u, int v) { Rational[][] m = new Rational[2][2]; for (int i = 0; i < 2; i++) for (int w = 0; w < 2; w++) { Rational s = Rational.ZERO; if (i == u) s = s.add(eps(v, w)); if (i == v) s = s.add(eps(u, w)); m[i][w] = s; } return slCoords(m); }
    static Rational[] e7(Rational[] x) { return Arrays.copyOfRange(x, 0, E7); }
    static Rational[] slp(Rational[] x) { return Arrays.copyOfRange(x, E7, E7 + SL); }
    static Rational[] col(Rational[] x, int u) { Rational[] o = new Rational[56]; for (int i = 0; i < 56; i++) o[i] = x[E7 + SL + 2 * i + u]; return o; }

    /** Bracket with separately returned c1- and c2-parts of the odd-odd term (for the ratio solve); full bracket = base + c1 p1 + c2 p2. */
    static Rational[][] bracketParts(Data d, Rational[] x, Rational[] y) {
        Rational[] base = zeros(DIM), p1 = zeros(DIM), p2 = zeros(DIM);
        // e7 x e7
        Rational[] cx = e7(x), cy = e7(y); boolean ax = !allZero(cx), ay = !allZero(cy);
        if (ax && ay) { Rational[] c = d.e7.coords(Qi.commutator(d.e7.elem(cx), d.e7.elem(cy))); for (int a = 0; a < E7; a++) base[a] = base[a].add(c[a]); }
        // sl2 x sl2
        Rational[][] sx = sl(slp(x)), sy = sl(slp(y)); Rational[] cs = slCoords(sub(mul(sx, sy), mul(sy, sx))); for (int i = 0; i < 3; i++) base[E7 + i] = base[E7 + i].add(cs[i]);
        // even x odd and odd x even
        addOdd(d, base, cx, sx, y, Rational.ONE); addOdd(d, base, cy, sy, x, Rational.ONE.negate());
        // odd x odd
        for (int u = 0; u < 2; u++) for (int v = 0; v < 2; v++) { Rational[] m = col(x, u), n = col(y, v); if (allZero(m) || allZero(n)) continue;
            Rational e = eps(u, v); if (e.signum() != 0) { Rational[] l = d.lambda(m, n); for (int a = 0; a < E7; a++) p1[a] = p1[a].add(e.multiply(l[a])); }
            Rational o = d.om(m, n); if (o.signum() != 0) { Rational[] s = S(u, v); for (int i = 0; i < 3; i++) p2[E7 + i] = p2[E7 + i].add(o.multiply(s[i])); } }
        return new Rational[][]{base, p1, p2}; }
    static void addOdd(Data d, Rational[] out, Rational[] c, Rational[][] s, Rational[] z, Rational sign) {
        for (int u = 0; u < 2; u++) { Rational[] m = col(z, u); if (allZero(m)) continue; Rational[] xm = allZero(c) ? zeros(56) : d.actE7(c, m);
            for (int i = 0; i < 56; i++) out[E7 + SL + 2 * i + u] = out[E7 + SL + 2 * i + u].add(sign.multiply(xm[i]));
            for (int w = 0; w < 2; w++) { Rational a = s[w][u]; if (a.signum() == 0) continue; for (int i = 0; i < 56; i++) out[E7 + SL + 2 * i + w] = out[E7 + SL + 2 * i + w].add(sign.multiply(a).multiply(m[i])); } } }
    static Rational[] bracket(Data d, Rational[] x, Rational[] y) { Rational[][] p = bracketParts(d, x, y); Rational[] o = new Rational[DIM]; for (int i = 0; i < DIM; i++) o[i] = p[0][i].add(d.c1.multiply(p[1][i])).add(d.c2.multiply(p[2][i])); return o; }
    static boolean allZero(Rational[] v) { for (Rational r : v) if (r.signum() != 0) return false; return true; }
    static Rational[][] mul(Rational[][] a, Rational[][] b) { Rational[][] o = new Rational[2][2]; for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) o[i][j] = a[i][0].multiply(b[0][j]).add(a[i][1].multiply(b[1][j])); return o; }
    static Rational[][] sub(Rational[][] a, Rational[][] b) { Rational[][] o = new Rational[2][2]; for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) o[i][j] = a[i][j].subtract(b[i][j]); return o; }
    static Rational[] add(Rational[] a, Rational[] b) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].add(b[i]); return o; }

    static Rational[] oddSample(long seed) { Rational[] o = zeros(DIM); Rational[] m = Session71Families.sample(seed), n = Session71Families.sample(seed + 1000); for (int i = 0; i < 56; i++) { o[E7 + SL + 2 * i] = m[i]; o[E7 + SL + 2 * i + 1] = n[i]; } return o; }
    static Rational[] sample(Data d, long seed) { Rational[] o = oddSample(seed); Random r = new Random(seed); for (int a = 0; a < E7; a++) if (r.nextInt(9) == 0) o[a] = R(r.nextInt(5) - 2); for (int i = 0; i < 3; i++) o[E7 + i] = R(r.nextInt(5) - 2); return o; }
    /** Solve c1 : c2 from the odd-odd-odd Jacobi identity: J = c1 J1 + c2 J2 (J linear in (c1, c2) because [even, odd] does not involve c). */
    static void solveRatio(Data d) {
        List<Rational[]> rows = new ArrayList<>();
        for (long s = 1; s <= 2; s++) { Rational[] x = oddSample(10 * s), y = oddSample(10 * s + 3), z = oddSample(10 * s + 7); Rational[] J1 = zeros(DIM), J2 = zeros(DIM);
            Rational[][] trip = {x, y, z, x, y}; for (int k = 0; k < 3; k++) { Rational[][] p = bracketParts(d, trip[k], trip[k + 1]);
                // [p0 + c1 p1 + c2 p2, z]: p0 = 0 for odd x odd; the bracket of the even result with the odd third element has no c-dependence
                Rational[][] b1 = bracketParts(d, p[1], trip[k + 2]), b2 = bracketParts(d, p[2], trip[k + 2]); J1 = add(J1, b1[0]); J2 = add(J2, b2[0]); }
            for (int i = 0; i < DIM; i++) if (J1[i].signum() != 0 || J2[i].signum() != 0) rows.add(new Rational[]{J1[i], J2[i]}); }
        List<Rational[]> ns = RationalEchelon.nullspace(rows, 2); d.jacobiSolutions = ns.size(); if (ns.size() != 1) throw MathFailure.undefined("Jacobi ratio not unique: " + ns.size());
        Rational[] c = ns.get(0); if (c[1].signum() == 0) throw MathFailure.undefined("c2 = 0"); d.c1 = c[0].divide(c[1]); d.c2 = Rational.ONE; }

    /**
     * T3586-T3589 ({@code CCDRFinitePath.e8-construction-73}). Input [#Jacobi sample triples (1..6)]. Rows:
     * <pre>
     * 3586: [dim e7, dim sl2, dim odd part, total dimension (248), #solutions of the odd^3 Jacobi ratio (1), c1 / c2, #sample triples, #Jacobi defects (non-zero coordinates over all sampled triples), #antisymmetry defects]
     * 3587: [invariant-form ratios: lambda_sl2 / lambda_e7, lambda_odd / lambda_e7 (unique solution of K([x, y], z) = K(x, [y, z]) on samples, #solutions), signature (pos, neg) of K = lambda_e7 tr_56 + lambda_sl2 tr_2 + lambda_odd omega (x) eps, flag(= (112, 136): E8(-24), maximal compact e7 + su2 of dim 136 on the negative side), flag(compact: definite)]
     * 3588: [dim of the centraliser of e6 (= derived part of the e7 grade-0 algebra) in e8, its derived dimension (8 = simple su(3)-type), dims of the e7 / sl2 / odd parts of the centraliser (1, 3, 4)]
     * 3589: [#27-dim H-graded copies in the complement of e6 + centraliser (from dim e7[H = +-2] / 27 + 2 dim M[H = +-1] / 27), H-charge balance (#positive - #negative; 0 = vector-like), #W (16)-copies (one per 27 under so(10) + u(1)), dim e7[H = 2], dim e7[H = -2], dim M[H = 1], dim M[H = -1], flag(content (27, 3) + (27bar, 3bar): vector-like)]
     * </pre>
     */
    public static RationalMatrix e8Construction73(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [#Jacobi sample triples]"); if (a[0] < 1 || a[0] > 6) throw MathFailure.invalid("1..6 sample triples");
        return Session73Selection.cached("e8" + a[0], () -> {
            Data d = data(); Session69Certificates.Table t = new Session69Certificates.Table();
            long jd = 0, anti = 0;
            for (int s = 0; s < a[0]; s++) { Rational[] x = sample(d, 101 + 17 * s), y = sample(d, 203 + 17 * s), z = sample(d, 307 + 17 * s);
                Rational[] j = add(add(bracket(d, bracket(d, x, y), z), bracket(d, bracket(d, y, z), x)), bracket(d, bracket(d, z, x), y)); for (Rational r : j) if (r.signum() != 0) jd++;
                Rational[] ab = add(bracket(d, x, y), bracket(d, y, x)); for (Rational r : ab) if (r.signum() != 0) anti++; }
            t.row(3586, E7, SL, ODD, DIM, d.jacobiSolutions, d.c1, a[0], jd, anti);
            // invariant form ratios
            Rational[][] K7 = d.e7.traceForm(); List<Rational[]> rows = new ArrayList<>();
            for (int s = 0; s < 3; s++) { Rational[] x = oddSample(500 + s), y = oddSample(600 + s); Rational[] xy = bracket(d, x, y);
                for (Rational[] z : new Rational[][]{evenSample(d, 700 + s, true), evenSample(d, 800 + s, false)}) {
                    Rational[] yz = bracket(d, y, z); // odd
                    // K([x,y], z) = l7 K7(e7 parts) + lsl tr(sl parts); K(x, [y,z]) = lodd Omega(x, yz)
                    Rational k7 = form(K7, e7(xy), e7(z)), ksl = trsl(slp(xy), slp(z)), kod = oddForm(d, x, yz); rows.add(new Rational[]{k7, ksl, kod.negate()}); } }
            List<Rational[]> ns = RationalEchelon.nullspace(rows, 3); Rational lsl = R(0), lod = R(0); int pos = 0, neg = 0;
            if (ns.size() == 1) { Rational[] c = ns.get(0); lsl = c[1].divide(c[0]); lod = c[2].divide(c[0]);
                int[] i7 = Session71Lie.inertia(K7); Rational[][] slf = {{R(2), R(0), R(0)}, {R(0), R(0), R(1)}, {R(0), R(1), R(0)}}; int[] isl = Session71Lie.inertia(slf);
                Rational[][] of = new Rational[ODD][ODD]; for (int i = 0; i < ODD; i++) for (int j = 0; j < ODD; j++) { int mi = i / 2, ui = i % 2, mj = j / 2, uj = j % 2; of[i][j] = d.Om[mi][mj].multiply(eps(ui, uj)); }
                int[] iod = Session71Lie.inertia(of);
                pos = i7[0] + (lsl.signum() > 0 ? isl[0] : isl[1]) + (lod.signum() > 0 ? iod[0] : iod[1]); neg = i7[1] + (lsl.signum() > 0 ? isl[1] : isl[0]) + (lod.signum() > 0 ? iod[1] : iod[0]); }
            t.row(3587, lsl, lod, ns.size(), pos, neg, pos == 112 && neg == 136, pos == 0 || neg == 0);
            // e6 = derived part of the grade-0 algebra of the e7 3-grading by H
            RationalComplex[][] H = Qi.zero(56, 56); H[0][0] = Qi.of(R(3)); H[1][1] = Qi.of(R(-3)); for (int i = 2; i < 29; i++) H[i][i] = Qi.of(R(-1)); for (int i = 29; i < 56; i++) H[i][i] = Qi.ONE;
            List<RationalComplex[][]> g0 = Session71Lie.combine(d.e7.b, Session71Lie.realKernel(d.e7.b, Xm -> Session72Selection.flatten(Qi.commutator(Xm, H))));
            Session71Lie.Alg G0 = new Session71Lie.Alg(g0); List<RationalComplex[][]> e6 = G0.elems(G0.derived());
            // centraliser: e7 part commuting with e6, sl2 free, odd part = e6-invariant vectors of M (x) C^2
            List<Rational[]> e7c = centraliser(d, e6); int c7 = e7c.size();
            RationalComplex[][] st = Qi.zero(56 * e6.size(), 56); for (int g = 0; g < e6.size(); g++) for (int i = 0; i < 56; i++) for (int j = 0; j < 56; j++) st[56 * g + i][j] = e6.get(g)[i][j];
            List<RationalComplex[]> inv = Qi.kernel(st); int codd = 2 * inv.size();
            // derived dimension of the centraliser algebra
            List<Rational[]> cen = new ArrayList<>();
            for (Rational[] c : e7c) { Rational[] z = zeros(DIM); System.arraycopy(c, 0, z, 0, E7); cen.add(z); }
            for (int i = 0; i < 3; i++) { Rational[] z = zeros(DIM); z[E7 + i] = Rational.ONE; cen.add(z); }
            for (RationalComplex[] m : inv) for (int u = 0; u < 2; u++) { Rational[] z = zeros(DIM); for (int i = 0; i < 56; i++) z[E7 + SL + 2 * i + u] = m[i].real; cen.add(z); }
            mathematics.jordan.RationalEchelon ech = new mathematics.jordan.RationalEchelon(DIM); int der = 0; for (int i = 0; i < cen.size(); i++) for (int j = i + 1; j < cen.size(); j++) if (ech.add(bracket(d, cen.get(i), cen.get(j)))) der++;
            t.row(3588, cen.size(), der, c7, 3, codd);
            // 27-copies in the complement from the computed H-gradings: ad(H) on e7 and H on M (x) C^2
            int[] e7d = new int[2]; for (int k = 0; k < 2; k++) { final int lam = k == 0 ? 2 : -2; e7d[k] = Session71Lie.realKernel(d.e7.b, Xm -> Session72Selection.flatten(Qi.sub(Qi.commutator(H, Xm), Qi.scale(Xm, R(lam))))).size(); }
            int m1 = 0, mm1 = 0; for (int i = 0; i < 56; i++) { if (H[i][i].real.equals(R(1))) m1++; if (H[i][i].real.equals(R(-1))) mm1++; }
            int copies = (e7d[0] + e7d[1]) / 27 + 2 * (m1 + mm1) / 27, balance = (e7d[0] - e7d[1]) / 27 + 2 * (m1 - mm1) / 27;
            t.row(3589, copies, balance, copies, e7d[0], e7d[1], m1, mm1, copies == 6 && balance == 0 && der == 8);
            return t.matrix(); });
    }
    /** Centraliser of e6 in e7: kernel for a growing subset of e6, accepted once every kernel element commutes with all of e6 (exact check). */
    static List<Rational[]> centraliser(Data d, List<RationalComplex[][]> e6) {
        for (int size : new int[]{6, 12, 24, e6.size()}) { List<RationalComplex[][]> sub = e6.subList(0, Math.min(size, e6.size()));
            List<Rational[]> ker = Session71Lie.realKernel(d.e7.b, Xm -> { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[][] Z : sub) for (RationalComplex[] r : Qi.commutator(Xm, Z)) o.addAll(Arrays.asList(r)); return o.toArray(new RationalComplex[0]); });
            boolean ok = true; for (Rational[] c : ker) { RationalComplex[][] Xm = d.e7.elem(c); for (RationalComplex[][] Z : e6) if (!Qi.isZero(Qi.commutator(Xm, Z))) { ok = false; break; } if (!ok) break; }
            if (ok) return ker; }
        throw MathFailure.undefined("centraliser not reached"); }
    static Rational[] evenSample(Data d, long seed, boolean e7part) { Rational[] z = zeros(DIM); Random r = new Random(seed); if (e7part) { for (int a = 0; a < E7; a++) if (r.nextInt(7) == 0) z[a] = R(r.nextInt(5) - 2); } else for (int i = 0; i < 3; i++) z[E7 + i] = R(r.nextInt(5) - 2); return z; }
    static Rational form(Rational[][] K, Rational[] a, Rational[] b) { Rational s = Rational.ZERO; for (int i = 0; i < a.length; i++) if (a[i].signum() != 0) for (int j = 0; j < b.length; j++) if (b[j].signum() != 0 && K[i][j].signum() != 0) s = s.add(a[i].multiply(K[i][j]).multiply(b[j])); return s; }
    static Rational trsl(Rational[] a, Rational[] b) { Rational[][] m = mul(sl(a), sl(b)); return m[0][0].add(m[1][1]); }
    static Rational oddForm(Data d, Rational[] x, Rational[] y) { Rational s = Rational.ZERO; for (int u = 0; u < 2; u++) for (int v = 0; v < 2; v++) { Rational e = eps(u, v); if (e.signum() != 0) s = s.add(e.multiply(d.om(col(x, u), col(y, v)))); } return s; }
}
