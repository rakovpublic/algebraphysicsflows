package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 78 (T4321-T4490) shared exact helpers: the line l = span(e1, e2) of the repository frame, its stabiliser and the canonical
 * decomposition of Stab(l) into ideals, exact eigen-decomposition of rational-spectrum operators (Krylov minimal polynomial plus a rational root
 * scan), and Casimir operators from the inverse trace Gram. Structural mode (AD-13): no action, sign, coefficient, minimiser, regulator or
 * induced action is evaluated here. Everything is exact Gaussian-rational linear algebra on repository objects.
 */
final class Session78Base {
    private Session78Base() {}
    private static final Map<String, Object> MEMO = new HashMap<>();
    @SuppressWarnings("unchecked") static synchronized <T> T memo(String k, java.util.function.Supplier<T> s) { Object o = MEMO.get(k); if (o == null) { o = s.get(); MEMO.put(k, o); } return (T) o; }

    /** Hermitian frame form h(x, y) = x^dagger G y on W (G = repository gram). */
    static RationalComplex h(RationalComplex[] x, RationalComplex[] y) { return Qi.dot(Qi.conj(x), Qi.apply(F().gram, y)); }
    static List<RationalComplex[]> line() { Session73Pairs.Frame f = F(); return Arrays.asList(f.e1, f.e2); }
    static List<RationalComplex[][]> onA0(List<RationalComplex[][]> ops) { return Session71StructuralChain.onA0(ops); }
    static RationalComplex[][] onA0(RationalComplex[][] x) { Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift(); return al.on0(al.lift(x)); }
    static List<RationalComplex[][]> comb(List<RationalComplex[][]> b, List<Rational[]> c) { return Session71Lie.combine(b, c); }
    static List<RationalComplex[][]> centraliser(List<RationalComplex[][]> basis, List<RationalComplex[][]> of) { return comb(basis, Session77Spine.coeffCentraliser(basis, of)); }
    static List<RationalComplex[][]> brackets(List<RationalComplex[][]> a, List<RationalComplex[][]> b) { return Session77Connection.brackets(a, b); }
    /** A real basis of the real span of the given operators (realified echelon). */
    static List<RationalComplex[][]> basisOf(List<RationalComplex[][]> ops) { List<RationalComplex[][]> o = new ArrayList<>(); int r = 0;
        for (RationalComplex[][] x : ops) { List<RationalComplex[][]> u = new ArrayList<>(o); u.add(x); int d = dim(u); if (d > r) { o.add(x); r = d; } } return o; }
    static boolean same(List<RationalComplex[][]> a, List<RationalComplex[][]> b) { return Session71Lie.sameSpan(a, b); }
    static int meetDim(List<RationalComplex[][]> a, List<RationalComplex[][]> b) { return Session71Lie.intersectionDim(a, b); }
    static List<RationalComplex[][]> meetOps(List<RationalComplex[][]> a, List<RationalComplex[][]> b) { return comb(a, Session77Family.meetOps(a, b)); }
    static List<RationalComplex[]> union0(List<RationalComplex[]> a, List<RationalComplex[]> b) { List<RationalComplex[]> u = new ArrayList<>(a); u.addAll(b); return u; }
    static List<RationalComplex[][]> union(List<RationalComplex[][]> a, List<RationalComplex[][]> b) { List<RationalComplex[][]> u = new ArrayList<>(a); u.addAll(b); return u; }

    /** Decomposition of Stab_so10(l) (on W) into its canonical ideals and centre. */
    static final class LineDec {
        List<RationalComplex[][]> stabSo10, stabK, der, centre, centreK, idealTriv, su2R, su2L, su3;
    }
    static LineDec lineDec() { return memo("lineDec", () -> {
        Session73Pairs.Frame f = F(); LineDec d = new LineDec(); List<RationalComplex[]> l = line();
        need(Qi.isZero(h(f.e1, f.e2)), "e1, e2 h-orthogonal"); need(h(f.e1, f.e1).real.signum() > 0 && h(f.e2, f.e2).real.signum() > 0, "h positive on l");
        d.stabSo10 = comb(f.h.so10, coeffSubspaceStab(f.h.so10, l)); d.stabK = comb(f.c.k, coeffSubspaceStab(f.c.k, l));
        d.der = basisOf(brackets(d.stabSo10, d.stabSo10)); d.centre = centraliser(d.stabSo10, d.stabSo10); d.centreK = centraliser(d.stabK, d.stabK);
        // idealTriv: elements of the derived algebra acting on l by a scalar (projectively trivially): X e_i in l, coefficient matrix scalar
        RationalComplex n1 = h(f.e1, f.e1), n2 = h(f.e2, f.e2);
        d.idealTriv = comb(d.der, Session71Lie.realKernel(d.der, X -> { RationalComplex[] a = Qi.apply(X, f.e1), b = Qi.apply(X, f.e2);
            RationalComplex m11 = h(f.e1, a).divide(n1), m21 = h(f.e2, a).divide(n2), m12 = h(f.e1, b).divide(n1), m22 = h(f.e2, b).divide(n2);
            return new RationalComplex[]{m21, m12, m11.subtract(m22)}; }));
        d.su2R = basisOf(centraliser(d.der, d.idealTriv));
        List<RationalComplex[]> N = intersect(L(f.e1), L(f.e2), 10);
        d.su2L = basisOf(comb(d.idealTriv, Session71Lie.realKernel(d.idealTriv, X -> { RationalComplex[][] XA = onA0(X); List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[] n : N) o.addAll(Arrays.asList(Qi.apply(XA, n))); return o.toArray(new RationalComplex[0]); })));
        d.su3 = basisOf(centraliser(d.der, union(d.su2L, d.su2R)));
        return d; }); }

    // ---------- exact spectra ----------
    /** Minimal polynomial (monic, ascending coefficients) of M over Q(i), via linear dependence of I, M, M^2, ... */
    static RationalComplex[] minPoly(RationalComplex[][] M) { int n = M.length; List<RationalComplex[]> pw = new ArrayList<>(); RationalComplex[][] P = Qi.identity(n);
        for (int k = 0; k <= n; k++) { RationalComplex[] fl = Session77Family.flat(P); if (k > 0) { RationalComplex[][] A = Qi.columns(pw, n * n); if (Qi.rank(A) == pw.size()) { try { RationalComplex[] c = Qi.solve(A, fl);
                        RationalComplex[] o = new RationalComplex[k + 1]; for (int i = 0; i < k; i++) o[i] = c[i].negate(); o[k] = Qi.ONE; return o; } catch (MathFailure e) { /* independent */ } } }
            pw.add(fl); P = Qi.mul(P, M); }
        throw MathFailure.undefined("minimal polynomial"); }
    static RationalComplex evalPoly(RationalComplex[] c, RationalComplex x) { RationalComplex s = Qi.ZERO; for (int i = c.length - 1; i >= 0; i--) s = s.multiply(x).add(c[i]); return s; }
    /** Distinct rational eigenvalues of M (whose minimal polynomial splits over Q with simple roots, e.g. a Casimir); null if they are not all rational. */
    static List<Rational> rationalSpectrum(RationalComplex[][] M) { RationalComplex[] c = minPoly(M); int d = c.length - 1;
        for (RationalComplex z : c) if (z.imaginary.signum() != 0) return null;
        BigInteger L = BigInteger.ONE; for (RationalComplex z : c) L = lcm(L, z.real.denominator()); BigInteger[] a = new BigInteger[d + 1]; for (int i = 0; i <= d; i++) a[i] = c[i].real.multiply(Rational.of(L)).numerator();
        List<Rational> roots = new ArrayList<>(); int shift = 0; while (shift <= d && a[shift].signum() == 0) shift++; if (shift > 0) roots.add(Rational.ZERO);
        BigInteger a0 = a[shift].abs(), ad = a[d].abs(); List<BigInteger> P = divisors(a0), Qd = divisors(ad);
        Set<Rational> seen = new HashSet<>(roots);
        for (BigInteger p : P) for (BigInteger q : Qd) for (int s = -1; s <= 1; s += 2) { Rational r = Rational.of(p.multiply(BigInteger.valueOf(s))).divide(Rational.of(q)); if (seen.contains(r)) continue; if (Qi.isZero(evalPoly(c, Qi.of(r)))) { roots.add(r); seen.add(r); } }
        if (roots.size() != d) return null; Collections.sort(roots); return roots; }
    static BigInteger lcm(BigInteger a, BigInteger b) { return a.divide(a.gcd(b)).multiply(b); }
    static List<BigInteger> divisors(BigInteger n) { List<BigInteger> o = new ArrayList<>(); if (n.signum() == 0) { o.add(BigInteger.ONE); return o; }
        need(n.bitLength() < 62, "divisor scan bound"); long m = n.longValue(); for (long i = 1; i * i <= m; i++) if (m % i == 0) { o.add(BigInteger.valueOf(i)); if (i != m / i) o.add(BigInteger.valueOf(m / i)); } return o; }
    /** Exact eigenspace decomposition of a diagonalisable operator with rational spectrum. */
    static TreeMap<Rational, List<RationalComplex[]>> eigen(RationalComplex[][] M) { List<Rational> sp = rationalSpectrum(M); need(sp != null, "spectrum not rational"); int n = M.length; TreeMap<Rational, List<RationalComplex[]>> o = new TreeMap<>(); int tot = 0;
        for (Rational r : sp) { List<RationalComplex[]> k = Qi.kernel(Qi.sub(M, Qi.scale(Qi.identity(n), r))); o.put(r, k); tot += k.size(); } need(tot == n, "not diagonalisable"); return o; }
    /** Joint decomposition of C^n by a commuting family of diagonalisable rational-spectrum operators: list of (eigenvalue tuple, subspace). */
    static List<Object[]> joint(List<RationalComplex[][]> ops, int n) { List<Object[]> parts = new ArrayList<>(); parts.add(new Object[]{new Rational[0], Session77Connection.identityCols(n)});
        for (RationalComplex[][] M : ops) { TreeMap<Rational, List<RationalComplex[]>> es = eigen(M); List<Object[]> np = new ArrayList<>();
            for (Object[] P : parts) for (Map.Entry<Rational, List<RationalComplex[]>> e : es.entrySet()) { @SuppressWarnings("unchecked") List<RationalComplex[]> S = (List<RationalComplex[]>) P[1]; List<RationalComplex[]> c = intersect(S, e.getValue(), n); if (c.isEmpty() || Qi.isZero(c.get(0))) continue;
                Rational[] old = (Rational[]) P[0], t = Arrays.copyOf(old, old.length + 1); t[old.length] = e.getKey(); np.add(new Object[]{t, c}); }
            parts = np; }
        int tot = 0; for (Object[] P : parts) tot += ((List<?>) P[1]).size(); need(tot == n, "joint decomposition incomplete"); return parts; }
    /** Casimir sum_ab (G^-1)_ab rho(X_a) rho(X_b) of a simple (or reductive with non-degenerate form) algebra, G_ab = Re tr_W(X_a X_b). */
    static RationalComplex[][] casimir(List<RationalComplex[][]> g, List<RationalComplex[][]> rho) { int m = g.size(); Rational[][] G = new Rational[m][m];
        for (int a = 0; a < m; a++) for (int b = 0; b < m; b++) G[a][b] = Qi.trace(Qi.mul(g.get(a), g.get(b))).real; Rational[][] Gi = Session77Connection.invert(G); int n = rho.get(0).length; RationalComplex[][] C = Qi.zero(n, n);
        for (int a = 0; a < m; a++) for (int b = 0; b < m; b++) if (Gi[a][b].signum() != 0) C = Qi.add(C, Qi.scale(Qi.mul(rho.get(a), rho.get(b)), Gi[a][b])); return C; }
    /** Charge operator -i X of a u(1)-type generator X: eigenvalue y where X acts as i y (the Session 70 / 77 labelling, 6Y = 6 y). */
    static RationalComplex[][] iTimes(RationalComplex[][] X) { return Qi.scale(X, Qi.I.negate()); }
    static Rational[] coords(List<RationalComplex[][]> basis, RationalComplex[][] x) { return Session70ExceptionalAlgebra.realSolve(basis, x); }
    static boolean inSpan(List<RationalComplex[][]> basis, RationalComplex[][] x) { return Session77Connection.inside(Collections.singletonList(x), basis); }
    static int fixedDim(List<RationalComplex[][]> ops, int n) { List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[][] X : ops) rows.addAll(Arrays.asList(X)); return n - (rows.isEmpty() ? 0 : Qi.rank(rows.toArray(new RationalComplex[0][]))); }
    static RationalMatrix table(Session69Certificates.Table t) { return t.matrix(); }
}
