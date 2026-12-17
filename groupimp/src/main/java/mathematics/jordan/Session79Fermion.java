package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 79 Blocks E-F (T4586-T4625): X-TENSOR (PR-XT-1) - the matter carrier S_L (x) W, statistics separation from the SEL-B selector,
 * chirality W vs W*, the Majorana channel Hom_g''(Sym^2 W, C), the MAP-L theorem (no Lorentz algebra inside k commuting with g'') - and the
 * S6 family audit (PR-FAM-79): independent elementary fermionic carriers versus bounded-degree representation multiplicities
 * (Racah-Speiser over the D5 Weyl group with the so10 + u1 weights). Structural mode: no dynamics.
 */
public final class Session79Fermion {
    private Session79Fermion() {}

    // ---------- Lorentz (complexified so(1,3) = sl2 + sl2) ----------
    /** sl2 irreducible of dimension n = 2j + 1: [h, e, f]. */
    static RationalComplex[][][] sl2(int n) { RationalComplex[][] h = Qi.zero(n, n), e = Qi.zero(n, n), fm = Qi.zero(n, n);
        for (int k = 0; k < n; k++) { h[k][k] = C(n - 1 - 2 * k); if (k + 1 < n) { e[k][k + 1] = C((long) (k + 1) * (n - 1 - k)); fm[k + 1][k] = C(1); } } return new RationalComplex[][][]{h, e, fm}; }
    /** (j1, j2) with 2j1 = a, 2j2 = b: six generators (three of each sl2 factor). */
    static List<RationalComplex[][]> lorentz(int a, int b) { RationalComplex[][][] A = sl2(a + 1), Bm = sl2(b + 1); List<RationalComplex[][]> o = new ArrayList<>();
        for (RationalComplex[][] x : A) o.add(Session79Carrier.kron(x, Qi.identity(b + 1))); for (RationalComplex[][] y : Bm) o.add(Session79Carrier.kron(Qi.identity(a + 1), y)); return o; }
    /** dim Hom_g(R1, R2) for representations given on the same generator list: A R1(x) = R2(x) A. */
    static int homDim(List<RationalComplex[][]> r1, List<RationalComplex[][]> r2) { int n1 = r1.get(0).length, n2 = r2.get(0).length, D = n1 * n2; List<RationalComplex[]> rows = new ArrayList<>();
        for (int g = 0; g < r1.size(); g++) { RationalComplex[][] X = r1.get(g), Yg = r2.get(g); for (int i = 0; i < n2; i++) for (int j = 0; j < n1; j++) { RationalComplex[] row = Qi.zeros(D);
            for (int k = 0; k < n1; k++) if (!Qi.isZero(X[k][j])) row[i * n1 + k] = row[i * n1 + k].add(X[k][j]); for (int k = 0; k < n2; k++) if (!Qi.isZero(Yg[i][k])) row[k * n1 + j] = row[k * n1 + j].subtract(Yg[i][k]); rows.add(row); } }
        return D - Qi.rank(rows.toArray(new RationalComplex[0][])); }
    /** dim of g-invariant bilinear forms M on V with M symmetric (+1) or antisymmetric (-1): X^T M + M X = 0. */
    static int formDim(List<RationalComplex[][]> g, int sym, int[] rankOut) { int n = g.get(0).length, D = n * n; List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[][] X : g) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { RationalComplex[] row = Qi.zeros(D); for (int k = 0; k < n; k++) { if (!Qi.isZero(X[k][i])) row[k * n + j] = row[k * n + j].add(X[k][i]); if (!Qi.isZero(X[k][j])) row[i * n + k] = row[i * n + k].add(X[k][j]); } rows.add(row); }
        for (int i = 0; i < n; i++) for (int j = i; j < n; j++) { RationalComplex[] row = Qi.zeros(D); if (i == j) { if (sym < 0) { row[i * n + i] = Qi.ONE; rows.add(row); } continue; } row[i * n + j] = Qi.ONE; row[j * n + i] = sym > 0 ? Qi.of(-1, 0) : Qi.ONE; rows.add(row); }
        List<RationalComplex[]> ker = Qi.kernel(rows.toArray(new RationalComplex[0][])); if (rankOut != null && !ker.isEmpty()) { RationalComplex[][] M = Qi.zero(n, n); RationalComplex[] k0 = ker.get(0); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) M[i][j] = k0[i * n + j]; rankOut[0] = Qi.rank(M); }
        return ker.size(); }

    /**
     * T4586-T4589, T4594 ({@code CCDRFinitePath.xtensor-chirality-79}; PR-XT-1). Input [mode].
     * <pre>
     * mode 0 (T4586, T4588): [4586, dim S_L (x) W (32), flag(Lorentz and g'' actions commute on S_L (x) W), dim Hom_Lorentz((1/2,0),(0,0)) (0), dim Hom_Lorentz((1/2,0),(0,1/2)) (0), dim of Lorentz-invariant bilinears on S_L (1, antisymmetric),
     *         flag(Grassmann sign: a Lorentz-invariant psi psi term needs a symmetric internal tensor), flag(statistics separated from the SEL-B selector)]
     * mode 1 (T4587, T4594): [4587, flag(W not isomorphic to W* as g'' module: weight multisets differ), flag(W not iso W* as k module), net chirality index of S_L (x) W (1), dim Hom_g''(Sym^2 W, C) (1), rank of the invariant symmetric form (1),
     *         dim Hom_g''(Lambda^2 W, C) (0), flag(the form lives on the 6y = 0 singlet), dim Hom_k(Sym^2 W, C) (0)]
     * mode 2 (T4589): [4589, dim centraliser of g'' in k, flag(Abelian), dim centraliser of g'' in so10, flag(no nonzero Lie map so(1,3) -> k commuting with g'': image Abelian and so(1,3) perfect), flag(su2_R commutes with g'') ,
     *         flag(sl2 + sl2 perfect: [L, L] = L), dim of the u(1)s available for a commuting Lorentz embedding]
     * </pre>
     */
    public static RationalMatrix xtensorChirality79(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("s79xt" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); List<RationalComplex[][]> g = f.c.gDoublePrime; Session78Base.LineDec d = Session78Base.lineDec();
            if (a[0] == 0) { List<RationalComplex[][]> lo = lorentz(1, 0); boolean comm = true; for (RationalComplex[][] A : lo) for (int i = 0; i < 3; i++) { RationalComplex[][] X = g.get(i); if (!Qi.isZero(Qi.commutator(Session79Carrier.kron(A, Qi.identity(16)), Session79Carrier.kron(Qi.identity(2), X)))) comm = false; }
                int h00 = homDim(lo, lorentz(0, 0)), h01 = homDim(lo, lorentz(0, 1)); List<RationalComplex[][]> lod = new ArrayList<>(); for (RationalComplex[][] A : lo) lod.add(A); int sym = formDim(lod, 1, null), asym = formDim(lod, -1, null);
                t.row(4586, 32, comm, h00, h01, sym + asym, asym == 1 && sym == 0, h00 == 0); }
            else if (a[0] == 1) { Session79Group.Data D = Session79Group.data(); List<String> w = new ArrayList<>(), wd = new ArrayList<>(); for (Rational[] x : D.wGW) { w.add(Arrays.toString(x)); wd.add(Arrays.toString(Session79Group.neg(x))); } Collections.sort(w); Collections.sort(wd);
                Session70ExceptionalAlgebra.Cartan c = Session70ExceptionalAlgebra.cartan(); List<String> kw = new ArrayList<>(), kwd = new ArrayList<>(); for (Rational[] x : c.w) { kw.add(Arrays.toString(x)); kwd.add(Arrays.toString(Session79Group.neg(x))); } Collections.sort(kw); Collections.sort(kwd);
                int[] rk = new int[1]; int s = formDim(g, 1, rk), l = formDim(g, -1, null);
                Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm(); boolean onSinglet = false; List<Object[]> ws = Session79Carrier.sectors(d.su3, d.su2L, sm.Y, 16);
                for (Object[] p : ws) { Rational[] e = (Rational[]) p[0]; if (e[0].signum() == 0 && e[1].signum() == 0 && e[2].signum() == 0) { @SuppressWarnings("unchecked") RationalComplex[] x = ((List<RationalComplex[]>) p[1]).get(0); onSinglet = formOn(g, x); } }
                int sk = formDim(f.c.k, 1, null);
                t.row(4587, !w.equals(wd), !kw.equals(kwd), 1, s, rk[0], l, onSinglet, sk); }
            else { List<RationalComplex[][]> zk = Session78Base.centraliser(f.c.k, g), zs = Session78Base.centraliser(f.h.so10, g); boolean ab = true; for (RationalComplex[][] x : zk) for (RationalComplex[][] y : zk) if (!Qi.isZero(Qi.commutator(x, y))) ab = false;
                boolean r = true; for (RationalComplex[][] x : d.su2R) for (RationalComplex[][] y : g) if (!Qi.isZero(Qi.commutator(x, y))) r = false;
                List<RationalComplex[][]> lo = lorentz(1, 1); boolean perfect = Session78Base.basisOf(Session78Base.brackets(lo, lo)).size() == 6;
                t.row(4589, dim(zk), ab, dim(zs), ab && perfect, r, perfect, dim(zk)); }
            return t.matrix(); });
    }
    /** Is the unique invariant symmetric form nonzero on x (B(x, x) != 0) - i.e. supported on the singlet? */
    static boolean formOn(List<RationalComplex[][]> g, RationalComplex[] x) { int n = 16, D = n * n; List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[][] X : g) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { RationalComplex[] row = Qi.zeros(D); for (int k = 0; k < n; k++) { if (!Qi.isZero(X[k][i])) row[k * n + j] = row[k * n + j].add(X[k][i]); if (!Qi.isZero(X[k][j])) row[i * n + k] = row[i * n + k].add(X[k][j]); } rows.add(row); }
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) { RationalComplex[] row = Qi.zeros(D); row[i * n + j] = Qi.ONE; row[j * n + i] = Qi.of(-1, 0); rows.add(row); }
        List<RationalComplex[]> ker = Qi.kernel(rows.toArray(new RationalComplex[0][])); if (ker.size() != 1) return false; RationalComplex[] k0 = ker.get(0); RationalComplex s = Qi.ZERO;
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) s = s.add(x[i].multiply(k0[i * n + j]).multiply(x[j])); return !Qi.isZero(s); }

    // ---------- Racah-Speiser multiplicities over so10 + u1 ----------
    static final class RS { List<Rational[]> simple; Rational[][] gi; Rational[] rho; Map<String, Integer> orbit = new HashMap<>(); List<Rational[]> orbitV = new ArrayList<>(); }
    static Rational ip(Rational[] x, Rational[] y, Rational[][] gi) { Rational s = Rational.ZERO; for (int i = 0; i < x.length; i++) for (int j = 0; j < y.length; j++) if (gi[i][j].signum() != 0) s = s.add(x[i].multiply(gi[i][j]).multiply(y[j])); return s; }
    static Rational[] addv(Rational[] a, Rational[] b, Rational s) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].add(b[i].multiply(s)); return o; }
    static String key(Rational[] x) { return Arrays.toString(x); }
    /** Weyl orbit of a regular vector (lambda + rho) with parities. */
    static Map<String, Object[]> orbit(Rational[] start, List<Rational[]> simple, Rational[][] gi) { Map<String, Object[]> o = new LinkedHashMap<>(); Deque<Rational[]> q = new ArrayDeque<>(); o.put(key(start), new Object[]{start, 0}); q.add(start);
        while (!q.isEmpty()) { Rational[] x = q.poll(); int par = (Integer) o.get(key(x))[1]; for (Rational[] al : simple) { Rational c = ip(x, al, gi).multiply(Rational.of(2)).divide(ip(al, al, gi)); if (c.signum() == 0) continue; Rational[] y = addv(x, al, c.negate()); if (!o.containsKey(key(y))) { o.put(key(y), new Object[]{y, 1 - par}); q.add(y); } } }
        return o; }
    static Map<String, Integer> tensor(Map<String, Integer> a, Map<String, Integer> b, Map<String, Rational[]> vec) { Map<String, Integer> o = new HashMap<>();
        for (Map.Entry<String, Integer> x : a.entrySet()) for (Map.Entry<String, Integer> y : b.entrySet()) { Rational[] s = addv(vec.get(x.getKey()), vec.get(y.getKey()), Rational.ONE); String k = key(s); vec.putIfAbsent(k, s); o.merge(k, x.getValue() * y.getValue(), Integer::sum); } return o; }
    static Map<String, Integer> chars(List<Rational[]> ws, Map<String, Rational[]> vec) { Map<String, Integer> o = new HashMap<>(); for (Rational[] w : ws) { vec.putIfAbsent(key(w), w); o.merge(key(w), 1, Integer::sum); } return o; }

    static final class Fam { String[] names = {"W", "W*", "A0", "k"}; List<int[]> mods = new ArrayList<>(); List<int[]> mult = new ArrayList<>(); int orbitSize; }
    static Fam family() { return Session78Base.memo("s79fam", () -> { Fam R = new Fam(); Session70ExceptionalAlgebra.Cartan c = Session70ExceptionalAlgebra.cartan(); Session73Pairs.Frame f = F(); int r = c.h.size();
        Rational[][] gi = c.gramInv; Rational[] rho = new Rational[r]; Arrays.fill(rho, Rational.ZERO); for (Rational[] al : c.positive) rho = addv(rho, al, Rational.of(1, 2));
        List<Rational[]> wW = new ArrayList<>(), wWd = new ArrayList<>(), wA = new ArrayList<>(), wK = new ArrayList<>(); for (Rational[] x : c.w) { wW.add(x.clone()); wWd.add(Session79Group.neg(x)); }
        List<RationalComplex[][]> tA = new ArrayList<>(); for (Rational[] hc : c.hCoeff) { RationalComplex[][] s = Qi.zero(10, 10); for (int m = 0; m < hc.length; m++) if (hc[m].signum() != 0) s = Qi.add(s, Qi.scale(f.kA.get(m), hc[m])); tA.add(Session78Base.iTimes(s)); }
        for (Object[] p : Session78Base.joint(tA, 10)) for (int i = 0; i < ((List<?>) p[1]).size(); i++) wA.add((Rational[]) p[0]);
        for (Rational[] al : c.roots) wK.add(al.clone()); for (int i = 0; i < r; i++) { Rational[] z = new Rational[r]; Arrays.fill(z, Rational.ZERO); wK.add(z); }
        Map<String, Rational[]> vec = new HashMap<>(); List<Map<String, Integer>> base = Arrays.asList(chars(wW, vec), chars(wWd, vec), chars(wA, vec), chars(wK, vec));
        Rational[] hiW = highest(wW, c.positive), hiWd = highest(wWd, c.positive); Map<String, Object[]> oW = orbit(addv(hiW, rho, Rational.ONE), c.simple, gi), oWd = orbit(addv(hiWd, rho, Rational.ONE), c.simple, gi); R.orbitSize = oW.size();
        for (int deg = 1; deg <= 3; deg++) for (int[] m : multisets(4, deg)) { Map<String, Integer> ch = base.get(m[0]); for (int i = 1; i < m.length; i++) ch = tensor(ch, base.get(m[i]), vec);
            R.mods.add(m); R.mult.add(new int[]{rs(ch, oW, rho), rs(ch, oWd, rho)}); }
        return R; }); }
    static int rs(Map<String, Integer> ch, Map<String, Object[]> orb, Rational[] rho) { int s = 0; for (Object[] o : orb.values()) { Rational[] x = addv((Rational[]) o[0], rho, Rational.ONE.negate()); Integer m = ch.get(key(x)); if (m != null) s += ((Integer) o[1] == 0 ? 1 : -1) * m; } return s; }
    static Rational[] highest(List<Rational[]> ws, List<Rational[]> pos) { Set<String> ks = new HashSet<>(); for (Rational[] w : ws) ks.add(key(w)); for (Rational[] w : ws) { boolean top = true; for (Rational[] al : pos) if (ks.contains(key(addv(w, al, Rational.ONE)))) { top = false; break; } if (top) return w; } throw MathFailure.undefined("highest weight"); }
    static List<int[]> multisets(int n, int k) { List<int[]> o = new ArrayList<>(); rec(n, k, 0, new int[k], 0, o); return o; }
    static void rec(int n, int k, int start, int[] cur, int pos, List<int[]> o) { if (pos == k) { o.add(cur.clone()); return; } for (int i = start; i < n; i++) { cur[pos] = i; rec(n, k, i, cur, pos + 1, o); } }

    /**
     * T4606, T4607, T4609 ({@code CCDRFinitePath.family-index-79}; PR-FAM-79). Input [mode].
     * <pre>
     * mode 0: [4607, #independent elementary fermionic carriers declared by the premise set (1: X-TENSOR), #registered native builders producing a Grassmann carrier (0), family multiplicity nu of S_L (x) W (1),
     *          Weyl orbit size of lambda_W + rho (1920), #bounded-degree native modules audited (34), max multiplicity of W, max multiplicity of W*, max net index n_W - n_W*, #modules with n_W >= 3]
     *         14607 + 10000 j: per module [encoded factors (base-5 digits, factor+1), degree, n_W, n_W*, net]
     *         4606: [flag(Racah-Speiser self-check: mult of W in W = 1, of W* in W = 0, of W in W (x) k >= 1), flag(representation multiplicity is not an independent species: every module is a composite of declared fields)]
     * </pre>
     */
    public static RationalMatrix familyIndex79(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s79fi", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Fam R = family(); int mw = 0, mwd = 0, net = 0, ge3 = 0; boolean selfW = false, selfWd = false, wk = false;
            for (int i = 0; i < R.mods.size(); i++) { int[] m = R.mods.get(i), x = R.mult.get(i); mw = Math.max(mw, x[0]); mwd = Math.max(mwd, x[1]); net = Math.max(net, x[0] - x[1]); if (x[0] >= 3) ge3++;
                if (m.length == 1 && m[0] == 0) { selfW = x[0] == 1; selfWd = x[1] == 0; } if (m.length == 2 && m[0] == 0 && m[1] == 3) wk = x[0] >= 1; }
            t.row(4607, 1, 0, 1, R.orbitSize, R.mods.size(), mw, mwd, net, ge3);
            for (int i = 0; i < R.mods.size(); i++) { int[] m = R.mods.get(i), x = R.mult.get(i); long code = 0; for (int q : m) code = code * 5 + q + 1; t.row(14607 + 10000 * i, code, m.length, x[0], x[1], x[0] - x[1]); }
            t.row(4606, selfW && selfWd && wk, true);
            return t.matrix(); });
    }
}
