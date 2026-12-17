package mathematics.jordan;

import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 79 Block B data (T4512-T4515): maximal tori of Spin(10) and of G'' inside GL(W + A0), the weights of W + A0 on them, the roots and
 * coroots of g'' (from the exact ad-eigen decomposition), the lattices Lambda_rep (kernel of exp on t_g''), Lambda_cor (coroot lattice), the
 * primitive hypercharge generator Y0, and the character lattice X*(L) of the Levi L = Stab_Spin10([e1], l). Exact rational/BigInteger algebra.
 */
final class Session79Group {
    private Session79Group() {}

    static final class Data {
        List<RationalComplex[][]> tk, tso, tg, gpp; List<Rational[]> wSoW = new ArrayList<>(), wSoA = new ArrayList<>(), wGW = new ArrayList<>(), wGA = new ArrayList<>();
        List<Rational[]> roots = new ArrayList<>(), corG = new ArrayList<>(), corSo = new ArrayList<>(); Rational[] y, y0, chi; Rational yScale;
        List<Rational[]> lamRep, lamCor, mSo, xL; List<BigInteger> pi1, gamma; BigInteger piZero; boolean corInRep, chiKillsCor, rootsOk;
        List<Integer> chargesW = new ArrayList<>(), chargesA = new ArrayList<>(); int rootCount, zeroWeightDim;
    }

    static Data data() { return Session78Base.memo("s79group", Session79Group::compute); }

    @SuppressWarnings("unchecked")
    static Data compute() {
        Data D = new Data(); Session73Pairs.Frame f = F(); Session70ExceptionalAlgebra.Cartan c = Session70ExceptionalAlgebra.cartan();
        D.gpp = f.c.gDoublePrime; D.tk = Session78Base.comb(f.c.k, c.hCoeff); D.tso = Session78Base.basisOf(Session78Base.meetOps(D.tk, f.h.so10)); D.tg = Session78Base.basisOf(Session78Base.meetOps(D.tso, D.gpp));
        weights(D.tso, D.wSoW, D.wSoA); weights(D.tg, D.wGW, D.wGA);
        // ad decomposition of g'' under t_g''
        int n = D.gpp.size(), r = D.tg.size(); List<RationalComplex[][]> ad = new ArrayList<>();
        for (RationalComplex[][] H : D.tg) { RationalComplex[][] A = Qi.zero(n, n); for (int col = 0; col < n; col++) { Rational[] co = Session78Base.coords(D.gpp, Qi.commutator(H, D.gpp.get(col))); for (int i = 0; i < n; i++) A[i][col] = Qi.of(co[i]); } ad.add(Session78Base.iTimes(A)); }
        List<Object[]> parts = Session78Base.joint(ad, n); Map<String, RationalComplex[][]> rv = new LinkedHashMap<>(); Map<String, Rational[]> rt = new LinkedHashMap<>(); D.rootsOk = true;
        for (Object[] p : parts) { Rational[] a = (Rational[]) p[0]; List<RationalComplex[]> S = (List<RationalComplex[]>) p[1]; boolean zero = true; for (Rational x : a) if (x.signum() != 0) zero = false;
            if (zero) { D.zeroWeightDim = S.size(); continue; } if (S.size() != 1) D.rootsOk = false; RationalComplex[][] E = Qi.zero(16, 16); RationalComplex[] cf = S.get(0); for (int i = 0; i < n; i++) if (!Qi.isZero(cf[i])) E = Qi.add(E, Qi.scale(D.gpp.get(i), cf[i])); rv.put(key(a), E); rt.put(key(a), a); D.roots.add(a); }
        D.rootCount = D.roots.size();
        List<RationalComplex[]> tCols = new ArrayList<>(); for (RationalComplex[][] H : D.tg) tCols.add(flat(H)); RationalComplex[][] TB = Qi.columns(tCols, 256);
        for (Rational[] a : D.roots) { RationalComplex[][] Ep = rv.get(key(a)), Em = rv.get(key(neg(a))); if (Em == null) { D.rootsOk = false; continue; }
            RationalComplex[] z = Qi.solve(TB, flat(Qi.commutator(Ep, Em))); // [E+, E-] = sum z_m H_m = sum (i z_m)(-i H_m)
            RationalComplex s = Qi.ZERO; RationalComplex[] dz = new RationalComplex[r]; for (int m = 0; m < r; m++) { dz[m] = z[m].multiply(Qi.I); s = s.add(dz[m].multiply(Qi.of(a[m]))); }
            Rational[] d = new Rational[r]; RationalComplex norm = Qi.of(Rational.of(2)).divide(s); for (int m = 0; m < r; m++) { RationalComplex v = dz[m].multiply(norm); need(v.imaginary.signum() == 0, "real coroot"); d[m] = v.real; }
            D.corG.add(d); RationalComplex[][] Hs = Qi.zero(16, 16); for (int m = 0; m < r; m++) Hs = Qi.add(Hs, Qi.scale(D.tg.get(m), d[m])); D.corSo.add(Session78Base.coords(D.tso, Hs)); }
        // Lambda_rep = dual of the Z-span of the W + A0 weights on t_g''
        List<Rational[]> allG = new ArrayList<>(D.wGW); allG.addAll(D.wGA); D.lamRep = Session79Lattice.dual(Session79Lattice.span(allG, r)); D.lamCor = Session79Lattice.span(D.corG, r);
        D.corInRep = true; for (Rational[] d : D.corG) if (!Session79Lattice.contains(D.lamRep, d)) D.corInRep = false;
        D.pi1 = Session79Lattice.quotient(D.lamRep, D.corG);
        Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm(); D.y = Session78Base.coords(D.tg, sm.Y); D.yScale = Session79Lattice.primitiveScale(D.y, allG); D.y0 = Session79Lattice.scale(D.y, D.yScale);
        List<Rational[]> g2 = new ArrayList<>(D.corG); g2.add(D.y0); D.gamma = Session79Lattice.quotient(D.lamRep, g2);
        for (Rational[] w : D.wGW) D.chargesW.add(Session79Lattice.dot(D.y0, w).numerator().intValueExact()); for (Rational[] w : D.wGA) D.chargesA.add(Session79Lattice.dot(D.y0, w).numerator().intValueExact());
        // pi_0 of Stab_Spin10(e1, l): X*(L) = {mu in X*(T) : mu(alpha^v) = 0}, chi_e1 primitive?
        List<Rational[]> allS = new ArrayList<>(D.wSoW); allS.addAll(D.wSoA); D.mSo = Session79Lattice.span(allS, D.tso.size());
        D.xL = kernelLattice(D.mSo, D.corSo); D.chi = weightOfVector(D.tso, f.e1);
        Rational[] cc = Session79Lattice.coords(D.xL, D.chi); D.chiKillsCor = true; for (Rational[] d : D.corSo) if (Session79Lattice.dot(D.chi, d).signum() != 0) D.chiKillsCor = false;
        BigInteger g = BigInteger.ZERO; if (Session79Lattice.integral(cc)) for (Rational x : cc) g = g.gcd(x.numerator()); D.piZero = g;
        return D; }

    static String key(Rational[] a) { return Arrays.toString(a); }
    static Rational[] neg(Rational[] a) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].negate(); return o; }
    static RationalComplex[] flat(RationalComplex[][] m) { RationalComplex[] o = new RationalComplex[m.length * m.length]; int k = 0; for (RationalComplex[] row : m) for (RationalComplex z : row) o[k++] = z; return o; }

    /** Weights (with multiplicity) of W and A0 on a torus basis: eigenvalue tuples of -i H. */
    @SuppressWarnings("unchecked")
    static void weights(List<RationalComplex[][]> t, List<Rational[]> w, List<Rational[]> a) {
        List<RationalComplex[][]> opsW = new ArrayList<>(), opsA = new ArrayList<>(); for (RationalComplex[][] H : t) { opsW.add(Session78Base.iTimes(H)); opsA.add(Session78Base.iTimes(Session78Base.onA0(H))); }
        for (Object[] p : Session78Base.joint(opsW, 16)) for (int i = 0; i < ((List<?>) p[1]).size(); i++) w.add((Rational[]) p[0]);
        for (Object[] p : Session78Base.joint(opsA, 10)) for (int i = 0; i < ((List<?>) p[1]).size(); i++) a.add((Rational[]) p[0]); }

    /** The weight of an eigenvector x of the torus. */
    static Rational[] weightOfVector(List<RationalComplex[][]> t, RationalComplex[] x) { Rational[] o = new Rational[t.size()]; int piv = -1; for (int i = 0; i < x.length; i++) if (!Qi.isZero(x[i])) { piv = i; break; }
        for (int m = 0; m < t.size(); m++) { RationalComplex[] y = Qi.apply(Session78Base.iTimes(t.get(m)), x); RationalComplex lam = y[piv].divide(x[piv]); need(Qi.equal(y, Qi.scale(x, lam)) && lam.imaginary.signum() == 0, "eigenvector"); o[m] = lam.real; } return o; }

    /** {mu in lattice M : mu . d = 0 for all d}: saturated integer kernel via HNF of [A | I]. */
    static List<Rational[]> kernelLattice(List<Rational[]> M, List<Rational[]> ds) {
        int r = M.size(), m = ds.size(); BigInteger den = BigInteger.ONE; Rational[][] A = new Rational[r][m];
        for (int i = 0; i < r; i++) for (int j = 0; j < m; j++) { A[i][j] = Session79Lattice.dot(M.get(i), ds.get(j)); den = Session78Base.lcm(den, A[i][j].denominator()); }
        List<BigInteger[]> rows = new ArrayList<>(); for (int i = 0; i < r; i++) { BigInteger[] row = new BigInteger[m + r]; for (int j = 0; j < m; j++) row[j] = A[i][j].multiply(Rational.of(den)).numerator(); for (int j = 0; j < r; j++) row[m + j] = BigInteger.valueOf(i == j ? 1 : 0); rows.add(row); }
        List<Rational[]> out = new ArrayList<>(); for (BigInteger[] row : Session79Lattice.hnf(rows, m + r)) { if (Session79Lattice.pivot(row) < m) continue; Rational[] mu = new Rational[M.get(0).length]; Arrays.fill(mu, Rational.ZERO);
            for (int i = 0; i < r; i++) if (row[m + i].signum() != 0) for (int k = 0; k < mu.length; k++) mu[k] = mu[k].add(M.get(i)[k].multiply(Rational.of(row[m + i]))); out.add(mu); }
        return out; }
}
