package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 77 (T4151-T4320) shared exact helpers for the structural (algebraic) spine. Structural mode (AD-13): nothing here evaluates an action,
 * coefficient, sign, minimiser, regulator or induced action. Everything is exact Gaussian-rational linear algebra on the repository objects
 * (W = C^16 bi-Cayley Peirce-1/2 triple, k = so(10) + u(1) (46), A0 = C^10, q, Phi, the Session 70 Cartan / weight basis).
 */
final class Session77Base {
    private Session77Base() {}
    static Rational R(long v) { return Rational.of(v); }
    static Rational R(long a, long b) { return Rational.of(a, b); }
    static RationalComplex C(long v) { return Qi.of(Rational.of(v)); }
    static RationalComplex C(Rational v) { return Qi.of(v); }
    static Session73Pairs.Frame F() { return Session73Pairs.frame(); }
    private static final Map<String, RationalMatrix> CACHE = new HashMap<>();
    static synchronized RationalMatrix cached(String key, java.util.function.Supplier<RationalMatrix> f) { RationalMatrix m = CACHE.get(key); if (m == null) { m = f.get(); CACHE.put(key, m); } return m; }

    static RationalComplex[] Q(RationalComplex[] x) { return Session74Cone.q(x); }
    static RationalComplex[] B(RationalComplex[] x, RationalComplex[] y) { return Session74Cone.q(x, y); }
    static boolean pure(RationalComplex[] x) { return !Qi.isZero(x) && Qi.isZero(Q(x)); }
    static RationalComplex[] lin(RationalComplex[] x, Rational a, RationalComplex[] y, Rational b) { return Qi.add(Qi.scale(x, C(a)), Qi.scale(y, C(b))); }
    static RationalComplex[] add(RationalComplex[]... xs) { RationalComplex[] o = Qi.zeros(xs[0].length); for (RationalComplex[] x : xs) o = Qi.add(o, x); return o; }
    static RationalComplex[] sc(RationalComplex[] x, RationalComplex c) { return Qi.scale(x, c); }
    static int rank(List<RationalComplex[]> v, int n) { return v.isEmpty() ? 0 : Qi.rank(Qi.columns(v, n)); }
    static int dim(List<RationalComplex[][]> s) { return s.isEmpty() ? 0 : BiCayleyStandardModelChain.realRank(s); }
    static boolean proportional(RationalComplex[] x, RationalComplex[] y) { return rank(Arrays.asList(x, y), x.length) <= 1; }

    /** Weight vectors of W: columns of the Session 70 Cartan change of basis (simultaneous eigenvectors of a Cartan subalgebra of k). */
    static List<RationalComplex[]> weights() { Session70ExceptionalAlgebra.Cartan c = Session70ExceptionalAlgebra.cartan(); List<RationalComplex[]> o = new ArrayList<>();
        for (int j = 0; j < 16; j++) { RationalComplex[] w = new RationalComplex[16]; for (int i = 0; i < 16; i++) w[i] = c.P[i][j]; o.add(w); } return o; }
    /** Weight (imaginary parts of the Cartan eigenvalues) of weight vector j. */
    static Rational[] weightOf(int j) { return Session70ExceptionalAlgebra.cartan().w[j].clone(); }

    /** Peirce data of x up to scale: lambda with {x x x} = lambda x (null if x is not a tripotent up to scale), and projectors P2, P1, P0 of D(x, x) / lambda. */
    static final class Peirce { Rational lambda; RationalComplex[][] P2, P1, P0; int d2, d1, d0; boolean ok; }
    static Peirce peirce(RationalComplex[] x) {
        JordanPairStructure p = F().p; Peirce o = new Peirce(); RationalComplex[] t = p.herm(x, x, x); int k = 0; while (Qi.isZero(x[k])) k++; RationalComplex l = t[k].divide(x[k]);
        if (!Qi.equal(t, Qi.scale(x, l)) || l.imaginary.signum() != 0 || l.real.signum() <= 0) return o;
        o.lambda = l.real; RationalComplex[][] D = Qi.scale(p.hermD(x, x), C(Rational.ONE.divide(l.real))), I = Qi.identity(16);
        o.P2 = Qi.mul(D, Qi.sub(Qi.scale(D, C(2)), I)); o.P1 = Qi.scale(Qi.mul(D, Qi.sub(I, D)), C(4)); o.P0 = Qi.mul(Qi.sub(I, D), Qi.sub(I, Qi.scale(D, C(2))));
        o.ok = Qi.equal(Qi.add(Qi.add(o.P2, o.P1), o.P0), I) && Qi.equal(Qi.mul(o.P2, o.P2), o.P2) && Qi.equal(Qi.mul(o.P1, o.P1), o.P1) && Qi.equal(Qi.mul(o.P0, o.P0), o.P0);
        o.d2 = Qi.rank(o.P2); o.d1 = Qi.rank(o.P1); o.d0 = Qi.rank(o.P0); return o;
    }
    /** Minimal tripotent up to scale: {x x x} = lambda x with lambda > 0 and Peirce-2 space of dimension 1. */
    static boolean minimalTripotent(RationalComplex[] x) { Peirce P = peirce(x); return P.ok && P.d2 == 1; }

    /** Isotropic subspace L_x of A0 (Clifford annihilator) and the dimension of L_x cap L_y. */
    static List<RationalComplex[]> L(RationalComplex[] x) { return Session75BlockB.isotropic(x); }
    static int cap(RationalComplex[] x, RationalComplex[] y) { return Session75BlockB.capDim(L(x), L(y), 10); }
    static List<RationalComplex[]> intersect(List<RationalComplex[]> A, List<RationalComplex[]> Bs, int n) { int a = A.size(), b = Bs.size(); if (a == 0 || b == 0) return new ArrayList<>(); RationalComplex[][] M = Qi.zero(n, a + b);
        for (int i = 0; i < n; i++) { for (int m = 0; m < a; m++) M[i][m] = A.get(m)[i]; for (int m = 0; m < b; m++) M[i][a + m] = Bs.get(m)[i].negate(); }
        List<RationalComplex[]> o = new ArrayList<>(); for (RationalComplex[] c : Qi.kernel(M)) { RationalComplex[] v = Qi.zeros(n); for (int m = 0; m < a; m++) v = Qi.add(v, Qi.scale(A.get(m), c[m])); o.add(v); }
        return Qi.image(Qi.columns(o.isEmpty() ? Collections.singletonList(Qi.zeros(n)) : o, n)); }

    /** Real coefficient vectors over a basis of operators preserving the complex subspace V (V a list of vectors). */
    static List<Rational[]> coeffSubspaceStab(List<RationalComplex[][]> basis, List<RationalComplex[]> V) {
        int n = V.get(0).length; List<RationalComplex[]> ann = Qi.kernel(Qi.transpose(Qi.columns(V, n)));
        if (ann.isEmpty()) { List<Rational[]> all = new ArrayList<>(); for (int i = 0; i < basis.size(); i++) { Rational[] e = new Rational[basis.size()]; Arrays.fill(e, Rational.ZERO); e[i] = Rational.ONE; all.add(e); } return all; }
        return Session71Lie.realKernel(basis, a -> { RationalComplex[] o = new RationalComplex[ann.size() * V.size()]; int k = 0; for (RationalComplex[] v : V) { RationalComplex[] av = Qi.apply(a, v); for (RationalComplex[] f : ann) o[k++] = Qi.dot(f, av); } return o; });
    }
    static List<Rational[]> coeffVectorStab(List<RationalComplex[][]> basis, RationalComplex[] x) { return Session71Lie.realKernel(basis, a -> Qi.apply(a, x)); }
    static List<Rational[]> coeffLineStab(List<RationalComplex[][]> basis, RationalComplex[] x) { return coeffSubspaceStab(basis, Collections.singletonList(x)); }
    /** Real dimension of a span of coefficient vectors and of the intersection of two such spans (in R^d). */
    static int rk(List<Rational[]> a, int d) { return a.isEmpty() ? 0 : RationalEchelon.rank(a, d); }
    static int capR(List<Rational[]> a, List<Rational[]> b, int d) { List<Rational[]> u = new ArrayList<>(a); u.addAll(b); return rk(a, d) + rk(b, d) - rk(u, d); }
    /** Intersection of two real coefficient spans (basis of the intersection). */
    static List<Rational[]> meet(List<Rational[]> a, List<Rational[]> b, int d) {
        if (a.isEmpty() || b.isEmpty()) return new ArrayList<>(); int na = a.size(), nb = b.size(); List<Rational[]> rows = new ArrayList<>();
        for (int i = 0; i < d; i++) { Rational[] r = new Rational[na + nb]; for (int m = 0; m < na; m++) r[m] = a.get(m)[i]; for (int m = 0; m < nb; m++) r[na + m] = b.get(m)[i].negate(); rows.add(r); }
        List<Rational[]> ns = RationalEchelon.nullspace(rows, na + nb); List<Rational[]> o = new ArrayList<>();
        for (Rational[] c : ns) { Rational[] v = new Rational[d]; Arrays.fill(v, Rational.ZERO); for (int m = 0; m < na; m++) if (c[m].signum() != 0) for (int i = 0; i < d; i++) v[i] = v[i].add(a.get(m)[i].multiply(c[m])); o.add(v); }
        return o;
    }
    static boolean sameR(List<Rational[]> a, List<Rational[]> b, int d) { int ra = rk(a, d); return ra == rk(b, d) && capR(a, b, d) == ra; }

    /** Distinct projective lines span(c, n) through the centre c among the neighbours (non-proportional to c). */
    static int lines(RationalComplex[] c, List<RationalComplex[]> nb) { List<RationalComplex[]> reps = new ArrayList<>();
        for (RationalComplex[] n : nb) { if (proportional(c, n)) continue; boolean seen = false; for (RationalComplex[] r : reps) if (rank(Arrays.asList(c, r, n), c.length) == 2) { seen = true; break; } if (!seen) reps.add(n); }
        return reps.size(); }
    static List<RationalComplex[]> identityCols10() { List<RationalComplex[]> o = new ArrayList<>(); for (int i = 0; i < 10; i++) o.add(Qi.unit(10, i)); return o; }
    static void need(boolean b, String m) { if (!b) throw MathFailure.undefined(m); }
}
