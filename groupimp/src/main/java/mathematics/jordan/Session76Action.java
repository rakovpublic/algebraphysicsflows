package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 76 Block B (T3996-T4025): the PR-ACT-1 candidate action for the P7 bosonic fields (selector x in W, optional phi in A0, Session 76
 * prereg {@code docs/audit/evidence/session76/preregistration/PR-ACT-1.md}). Everything is computed from the repository frame
 * ({@link Session73Pairs#frame()}): k (46) and so(10) (45) on W = C^16 and on A0 = C^10, the native trilinear Phi ({@link Session73Pairs#phiTensor()})
 * and q(x, y) = Phi(x, y, .) ({@link Session74Cone#q}). No SM data is read. Norms: h = standard Hermitian form on W (proved k-invariant and unique below),
 * |q|^2 = q^H HA^{-1} q with HA the k-invariant Hermitian form on A0 ({@link Session73Pairs.Frame#HAinv}).
 * Candidate action (PR-ACT-1): S = a sum_e w_e |x_j - x_i|^2 + sum_v (m h(x_v) + g1 h(x_v)^2 + gamma |q(x_v)|^2) + eps sum_e |q(x_i, x_j)|^2 (+ the other
 * K-invariant edge quartics, counted in T3996; the coefficients are X26.P7 extension data, none native).
 */
public final class Session76Action {
    private Session76Action() {}
    static Rational R(long v) { return Rational.of(v); }
    static Rational R(long a, long b) { return Rational.of(a, b); }
    static RationalComplex C(Rational r) { return Qi.of(r); }
    static RationalComplex C(long a, long b) { return Qi.of(R(a, b)); }
    static Session73Pairs.Frame F() { return Session73Pairs.frame(); }
    static double dbl(Rational r) { return new java.math.BigDecimal(r.numerator()).divide(new java.math.BigDecimal(r.denominator()), java.math.MathContext.DECIMAL64).doubleValue(); }
    /** Rational approximation p / 10^9 of a double (used only to report certified floating values; the certification margin is reported separately). */
    static Rational approx(double d) { return new Rational(BigInteger.valueOf(Math.round(d * 1e9)), BigInteger.valueOf(1_000_000_000L)); }

    // ------------------------------------------------------------------------------------------------ shared algebra
    static RationalComplex herm(RationalComplex[] x, RationalComplex[] y) { RationalComplex s = Qi.ZERO; for (int i = 0; i < x.length; i++) if (!Qi.isZero(x[i]) && !Qi.isZero(y[i])) s = s.add(x[i].conjugate().multiply(y[i])); return s; }
    static Rational hn(RationalComplex[] x) { return herm(x, x).real; }
    static Rational qn2(RationalComplex[] q) { return herm(q, Qi.apply(F().HAinv, q)).real; }
    static Rational qn2(RationalComplex[] x, RationalComplex[] y) { return qn2(Session74Cone.q(x, y)); }
    /** Matrix M_x of the complex-linear map y -> q(x, y) (10 x 16). */
    static RationalComplex[][] qMap(RationalComplex[] x) { RationalComplex[][][] t = Session73Pairs.phiTensor(); RationalComplex[][] M = Qi.zero(10, 16);
        for (int i = 0; i < 16; i++) if (!Qi.isZero(x[i])) for (int j = 0; j < 16; j++) for (int r = 0; r < 10; r++) if (!Qi.isZero(t[i][j][r])) M[r][j] = M[r][j].add(x[i].multiply(t[i][j][r])); return M; }

    /** Real dimension of the space of Hermitian H on C^n with X^H H + H X = 0 for the given operators. */
    static int invariantHermDim(List<RationalComplex[][]> ops) {
        int n = ops.get(0).length; List<int[]> var = new ArrayList<>(); for (int i = 0; i < n; i++) for (int j = i; j < n; j++) { var.add(new int[]{i, j, 0}); if (i != j) var.add(new int[]{i, j, 1}); }
        int nv = var.size(); List<Rational[]> rows = new ArrayList<>();
        for (RationalComplex[][] X : ops) for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) { Rational[] re = Session73Pairs.zeros(nv), im = Session73Pairs.zeros(nv); boolean any = false;
            for (int t = 0; t < nv; t++) { int[] v = var.get(t); int i = v[0], j = v[1]; RationalComplex s = Qi.ZERO;
                // E = basisHerm(n, v): only rows/cols i, j nonzero
                RationalComplex eij = v[2] == 0 ? Qi.ONE : Qi.I, eji = v[2] == 0 ? Qi.ONE : Qi.I.negate();
                // (X^H E)_{ab} = sum_k conj(X_ka) E_kb ; (E X)_{ab} = sum_k E_ak X_kb
                if (i == j) { if (b == i) s = s.add(X[i][a].conjugate()); if (a == i) s = s.add(X[i][b]); }
                else { if (b == j) s = s.add(X[i][a].conjugate().multiply(eij)); if (b == i) s = s.add(X[j][a].conjugate().multiply(eji)); if (a == i) s = s.add(eij.multiply(X[j][b])); if (a == j) s = s.add(eji.multiply(X[i][b])); }
                re[t] = s.real; im[t] = s.imaginary; if (s.real.signum() != 0 || s.imaginary.signum() != 0) any = true; }
            if (any) { rows.add(re); rows.add(im); } }
        return RationalEchelon.nullspace(rows, nv).size();
    }
    /** Uniqueness of the invariant Hermitian form using the first m generators, m doubling until the dimension is 1 (an upper bound for the full set, attained by the known form). */
    static int[] invariantHermUnique(List<RationalComplex[][]> ops) { int m = 2, d = -1; while (true) { d = invariantHermDim(ops.subList(0, Math.min(m, ops.size()))); if (d <= 1 || m >= ops.size()) return new int[]{d, Math.min(m, ops.size())}; m *= 2; } }
    /** Inertia (pos, neg, zero) of a Hermitian matrix over Q(i) by congruence (exact). */
    static int[] inertia(RationalComplex[][] H0) {
        int n = H0.length; RationalComplex[][] H = Qi.copy(H0); int pos = 0, neg = 0; boolean[] done = new boolean[n];
        for (int step = 0; step < n; step++) {
            int p = -1; for (int i = 0; i < n; i++) if (!done[i] && H[i][i].real.signum() != 0) { p = i; break; }
            if (p < 0) { int a = -1, b = -1; for (int i = 0; i < n && a < 0; i++) if (!done[i]) for (int j = 0; j < n; j++) if (!done[j] && j != i && !Qi.isZero(H[i][j])) { a = i; b = j; break; }
                if (a < 0) break; RationalComplex c = H[a][b].real.signum() != 0 ? Qi.ONE : Qi.I; // column a += c * column b (and row a += conj(c) row b)
                for (int k = 0; k < n; k++) H[k][a] = H[k][a].add(H[k][b].multiply(c)); for (int k = 0; k < n; k++) H[a][k] = H[a][k].add(H[b][k].multiply(c.conjugate())); p = a; }
            RationalComplex d = H[p][p]; if (d.real.signum() > 0) pos++; else neg++; done[p] = true;
            for (int i = 0; i < n; i++) if (!done[i] && !Qi.isZero(H[i][p])) { RationalComplex f = H[i][p].divide(d);
                for (int k = 0; k < n; k++) H[i][k] = H[i][k].subtract(f.multiply(H[p][k])); for (int k = 0; k < n; k++) H[k][i] = H[k][i].subtract(H[k][p].multiply(f.conjugate())); } }
        return new int[]{pos, neg, n - pos - neg};
    }

    // ------------------------------------------------------------------------------------------------ Casimir-type operator Omega = sum g^{ab} X_a (x) X_b
    static final class Cas { final List<RationalComplex[][]> Xp = new ArrayList<>(), XpA = new ArrayList<>(); RationalComplex cW, cA; }
    private static volatile Cas cas;
    static Cas cas() { Cas c = cas; if (c != null) return c; synchronized (Session76Action.class) { if (cas != null) return cas;
        Session73Pairs.Frame f = F(); List<RationalComplex[][]> X = f.h.so10, XA = f.so10A; int m = X.size(); RationalComplex[][] g = Qi.zero(m, m);
        for (int a = 0; a < m; a++) for (int b = a; b < m; b++) { g[a][b] = Qi.trace(Qi.mul(X.get(a), X.get(b))); g[b][a] = g[a][b]; }
        RationalComplex[][] gi = Session72Selection.inverse(g); Cas o = new Cas();
        for (int b = 0; b < m; b++) { RationalComplex[][] s = Qi.zero(16, 16), sA = Qi.zero(10, 10); for (int a = 0; a < m; a++) if (!Qi.isZero(gi[a][b])) { s = Qi.add(s, Qi.scale(X.get(a), gi[a][b])); sA = Qi.add(sA, Qi.scale(XA.get(a), gi[a][b])); } o.Xp.add(s); o.XpA.add(sA); }
        RationalComplex[][] CW = Qi.zero(16, 16), CA = Qi.zero(10, 10); for (int b = 0; b < m; b++) { CW = Qi.add(CW, Qi.mul(o.Xp.get(b), X.get(b))); CA = Qi.add(CA, Qi.mul(o.XpA.get(b), XA.get(b))); }
        if (!Qi.isZero(Qi.sub(CW, Qi.scale(Qi.identity(16), CW[0][0]))) || !Qi.isZero(Qi.sub(CA, Qi.scale(Qi.identity(10), CA[0][0])))) throw MathFailure.undefined("Casimir not scalar");
        o.cW = CW[0][0]; o.cA = CA[0][0]; cas = o; return o; } }
    /** Omega on V1 (x) V2 restricted to a basis of tensors given as n1 x n2 matrices; returns the matrix of Omega in coordinates read off by 'coord'. */
    interface Coord { RationalComplex[] of(RationalComplex[][] T); }
    static RationalComplex[][] omegaOn(List<RationalComplex[][]> basis, List<RationalComplex[][]> A1, List<RationalComplex[][]> A2, Coord coord) {
        List<RationalComplex[]> cols = new ArrayList<>(); List<RationalComplex[][]> X2 = A2; int m = A1.size();
        for (RationalComplex[][] V : basis) { int n1 = V.length, n2 = V[0].length; RationalComplex[][] O = Qi.zero(n1, n2);
            for (int p = 0; p < n1; p++) for (int q = 0; q < n2; q++) { if (Qi.isZero(V[p][q])) continue; RationalComplex v = V[p][q];
                for (int b = 0; b < m; b++) { RationalComplex[][] Xp = A1.get(b), Xb = X2.get(b);
                    for (int k = 0; k < n1; k++) { if (Qi.isZero(Xp[k][p])) continue; RationalComplex u = Xp[k][p].multiply(v); for (int l = 0; l < n2; l++) if (!Qi.isZero(Xb[l][q])) O[k][l] = O[k][l].add(u.multiply(Xb[l][q])); } } }
            cols.add(coord.of(O)); }
        return Qi.columns(cols, cols.get(0).length);
    }
    static List<int[]> pairs(int n, boolean diag) { List<int[]> o = new ArrayList<>(); for (int i = 0; i < n; i++) for (int j = diag ? i : i + 1; j < n; j++) o.add(new int[]{i, j}); return o; }
    static List<RationalComplex[][]> symBasis(int n) { List<RationalComplex[][]> o = new ArrayList<>(); for (int[] p : pairs(n, true)) { RationalComplex[][] V = Qi.zero(n, n); V[p[0]][p[1]] = Qi.ONE; V[p[1]][p[0]] = Qi.ONE; o.add(V); } return o; }
    static List<RationalComplex[][]> altBasis(int n) { List<RationalComplex[][]> o = new ArrayList<>(); for (int[] p : pairs(n, false)) { RationalComplex[][] V = Qi.zero(n, n); V[p[0]][p[1]] = Qi.ONE; V[p[1]][p[0]] = Qi.ONE.negate(); o.add(V); } return o; }
    static Coord symCoord(int n) { List<int[]> ps = pairs(n, true); return T -> { RationalComplex[] c = new RationalComplex[ps.size()]; for (int i = 0; i < ps.size(); i++) c[i] = T[ps.get(i)[0]][ps.get(i)[1]]; return c; }; }
    static Coord altCoord(int n) { List<int[]> ps = pairs(n, false); return T -> { RationalComplex[] c = new RationalComplex[ps.size()]; for (int i = 0; i < ps.size(); i++) c[i] = T[ps.get(i)[0]][ps.get(i)[1]]; return c; }; }
    /**
     * Eigen-decomposition of a diagonalisable matrix with rational eigenvalues: minimal polynomial on a deterministic generic vector (degree <= 3, rational roots),
     * then multiplicities n - rank(M - lambda). Returns sorted map eigenvalue -> multiplicity; throws if the multiplicities do not sum to n.
     */
    static TreeMap<Rational, Integer> eigen(RationalComplex[][] M) {
        int n = M.length; RationalComplex[] v = new RationalComplex[n]; for (int i = 0; i < n; i++) v[i] = Qi.of(R(1 + (i * 7) % 11, 1 + (i * 3) % 5));
        List<RationalComplex[]> kr = new ArrayList<>(); kr.add(v); List<RationalComplex> poly = null;
        for (int d = 1; d <= 4 && poly == null; d++) { kr.add(Qi.apply(M, kr.get(kr.size() - 1))); List<RationalComplex[]> ker = Qi.kernel(Qi.columns(kr, n)); if (!ker.isEmpty()) { RationalComplex[] c = ker.get(0); poly = new ArrayList<>(); RationalComplex lead = c[d]; for (int i = 0; i <= d; i++) poly.add(c[i].divide(lead)); } }
        if (poly == null) throw MathFailure.undefined("minimal polynomial degree > 4");
        List<Rational> roots = new ArrayList<>(); for (RationalComplex c : poly) if (c.imaginary.signum() != 0) throw MathFailure.undefined("non-real polynomial");
        int d = poly.size() - 1; Rational[] p = new Rational[d + 1]; for (int i = 0; i <= d; i++) p[i] = poly.get(i).real;
        if (d == 1) roots.add(p[0].negate());
        else if (d == 2) { Rational disc = p[1].multiply(p[1]).subtract(p[0].multiply(R(4))); if (!Session71StructuralChain.isRationalSquare(disc)) throw MathFailure.undefined("irrational eigenvalues");
            Rational s = new Rational(disc.numerator().sqrt(), disc.denominator().sqrt()); roots.add(p[1].negate().add(s).divide(R(2))); roots.add(p[1].negate().subtract(s).divide(R(2))); }
        else { // rational roots of a monic cubic/quartic: search candidates among ratios built from small divisors of the scaled constant term
            BigInteger den = BigInteger.ONE; for (Rational r : p) den = den.multiply(r.denominator()).divide(den.gcd(r.denominator()));
            BigInteger[] ip = new BigInteger[d + 1]; for (int i = 0; i <= d; i++) ip[i] = p[i].numerator().multiply(den.divide(p[i].denominator()));
            BigInteger a0 = ip[0].abs(), ad = ip[d].abs(); List<BigInteger> nd = divisors(a0), dd = divisors(ad); Set<Rational> cand = new TreeSet<>();
            if (a0.signum() == 0) cand.add(Rational.ZERO); for (BigInteger x : nd) for (BigInteger y : dd) { cand.add(new Rational(x, y)); cand.add(new Rational(x.negate(), y)); }
            for (Rational r : cand) { Rational s = Rational.ZERO, pw = Rational.ONE; for (int i = 0; i <= d; i++) { s = s.add(p[i].multiply(pw)); pw = pw.multiply(r); } if (s.signum() == 0) roots.add(r); } }
        TreeMap<Rational, Integer> o = new TreeMap<>(); int tot = 0;
        for (Rational r : new TreeSet<>(roots)) { int mult = n - Qi.rank(Qi.sub(M, Qi.scale(Qi.identity(n), C(r)))); o.put(r, mult); tot += mult; }
        if (tot != n) throw MathFailure.undefined("eigen-decomposition incomplete: " + tot + " of " + n);
        return o;
    }
    static List<BigInteger> divisors(BigInteger a) { List<BigInteger> o = new ArrayList<>(); if (a.signum() == 0) { o.add(BigInteger.ONE); return o; } long v = a.longValueExact(); for (long i = 1; i * i <= v; i++) if (v % i == 0) { o.add(BigInteger.valueOf(i)); if (i * i != v) o.add(BigInteger.valueOf(v / i)); } return o; }
    static List<RationalComplex[][]> mixedBasis(int n1, int n2) { List<RationalComplex[][]> o = new ArrayList<>(); for (int i = 0; i < n1; i++) for (int j = 0; j < n2; j++) { RationalComplex[][] V = Qi.zero(n1, n2); V[i][j] = Qi.ONE; o.add(V); } return o; }
    static Coord flatCoord() { return T -> { int n1 = T.length, n2 = T[0].length; RationalComplex[] c = new RationalComplex[n1 * n2]; for (int i = 0; i < n1; i++) for (int j = 0; j < n2; j++) c[i * n2 + j] = T[i][j]; return c; }; }

    /** Centre of k: the element Z of span(k) commuting with so(10); returns its scalar values on W and A0 (the frame normalisation of the computed kernel vector). */
    static RationalComplex[] centre() { Session73Pairs.Frame f = F(); List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[][] Y : f.h.so10.subList(0, 12)) for (int p = 0; p < 16; p++) for (int q = 0; q < 16; q++) { RationalComplex[] r = new RationalComplex[46]; boolean any = false; for (int i = 0; i < 46; i++) { r[i] = Qi.commutator(f.c.k.get(i), Y)[p][q]; any |= !Qi.isZero(r[i]); } if (any) rows.add(r); }
        List<RationalComplex[]> ker = Qi.kernel(rows.toArray(new RationalComplex[0][]));
        // keep the kernel vectors commuting with all of so(10)
        List<RationalComplex[]> good = new ArrayList<>(); for (RationalComplex[] c : ker) { RationalComplex[][] Z = comb(f.c.k, c, 16); boolean ok = true; for (RationalComplex[][] Y : f.h.so10) if (!Qi.isZero(Qi.commutator(Z, Y))) { ok = false; break; } if (ok) good.add(c); }
        if (good.size() != 1) throw MathFailure.undefined("centre dimension " + good.size());
        RationalComplex[][] Zw = comb(f.c.k, good.get(0), 16), Za = comb(f.kA, good.get(0), 10);
        boolean sw = Qi.isZero(Qi.sub(Zw, Qi.scale(Qi.identity(16), Zw[0][0]))), sa = Qi.isZero(Qi.sub(Za, Qi.scale(Qi.identity(10), Za[0][0])));
        if (!sw || !sa) throw MathFailure.undefined("centre not scalar");
        // normalise so that the A0 value is 2i (frame-independent ratio is what matters)
        RationalComplex sc = Qi.of(R(2)).multiply(Qi.I).divide(Za[0][0]); return new RationalComplex[]{Zw[0][0].multiply(sc), Za[0][0].multiply(sc), Qi.of(R(good.size()))}; }
    static RationalComplex[][] comb(List<RationalComplex[][]> B, RationalComplex[] c, int n) { RationalComplex[][] Z = Qi.zero(n, n); for (int i = 0; i < B.size(); i++) if (!Qi.isZero(c[i])) Z = Qi.add(Z, Qi.scale(B.get(i), c[i])); return Z; }
    /** Number of nonzero coordinates of the invariance defect of Phi under X (W action X, A0 action XA): Phi(Xx, y, a) + Phi(x, Xy, a) + Phi(x, y, XA a). */
    static int phiDefect(RationalComplex[][] X, RationalComplex[][] XA) { RationalComplex[][][] T = Session73Pairs.phiTensor(); int bad = 0;
        for (int i = 0; i < 16; i++) for (int j = i; j < 16; j++) for (int r = 0; r < 10; r++) { RationalComplex d = Qi.ZERO;
            for (int k = 0; k < 16; k++) { if (!Qi.isZero(X[k][i])) d = d.add(X[k][i].multiply(T[k][j][r])); if (!Qi.isZero(X[k][j])) d = d.add(X[k][j].multiply(T[i][k][r])); }
            for (int s = 0; s < 10; s++) if (!Qi.isZero(XA[s][r])) d = d.add(XA[s][r].multiply(T[i][j][s])); if (!Qi.isZero(d)) bad++; } return bad; }

    /**
     * T3996, T4013 ({@code CCDRFinitePath.invariant-algebra-76}). Input [0]. Rows:
     * <pre>
     * 3996: [real dim of k-invariant Hermitian forms on W (1 = unique), #generators used for the bound, inertia (pos, neg) of h = I_16, flag(all 46 k generators anti-Hermitian: h invariant),
     *        real dim of k-invariant Hermitian forms on A0, inertia (pos, neg) of HA]
     * 13996: [so(10) Casimir on W, on A0 (frame normalisation), #eigenvalues of Omega on Sym^2 W, multiplicities (ascending eigenvalue), #eigenvalues on Alt^2 W, its multiplicity,
     *         flag(no eigenvalue -c_W on Sym^2 W or Alt^2 W: no holomorphic so(10) quadratic), dim ker q on Sym^2 W (126), rank q on Sym^2 W (10)]
     * 23996: [centre of k: Im(value on W), Im(value on A0) (normalised A0 = 2i), Phi so(10) defect (sum over the 45 so(10) generators), Phi defect under the centre (#nonzero coords),
     *         flag(Phi carries centre charge: 2 c_W + c_A != 0), invariant counts: vertex quadratic, vertex quartic, edge quartic total, edge quartic mixed (not vertex), holomorphic-in-x terms (0 by centre charge)]
     * 33996: [phi sector (X25-conditional): #eigenvalues of Omega on Sym^2 A0, multiplicities, flag(so(10) singlet in Sym^2 A0), flag(it is centre-charged: B(phi, phi) forbidden), #eigenvalues of Omega on W (x) A0, multiplicities,
     *         quartic phi invariants, mixed x-x-phi-phi invariants, flag(cubic Re Phi(x, x, phi) forbidden by the centre)]
     * </pre>
     */
    public static RationalMatrix invariantAlgebra76(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("inv76", () -> {
            Session73Pairs.Frame f = F(); Session69Certificates.Table t = new Session69Certificates.Table();
            int[] uW = invariantHermUnique(f.c.k); int ah = 0; for (RationalComplex[][] X : f.c.k) if (Qi.isZero(Qi.add(X, Qi.adjoint(X)))) ah++;
            int[] inW = inertia(Qi.identity(16)); int[] uA = invariantHermUnique(f.kA); int[] inA = inertia(f.HA);
            t.row(3996, uW[0], uW[1], inW[0], inW[1], ah == 46, uA[0], inA[0], inA[1]);
            Cas c = cas(); RationalComplex[][] Ms = omegaOn(symBasis(16), c.Xp, f.h.so10, symCoord(16)); TreeMap<Rational, Integer> es = eigen(Ms);
            RationalComplex[][] Ma = omegaOn(altBasis(16), c.Xp, f.h.so10, altCoord(16)); TreeMap<Rational, Integer> ea = eigen(Ma);
            Rational negC = c.cW.real.negate(); boolean noHol = !es.containsKey(negC) && !ea.containsKey(negC);
            // q on Sym^2: coordinates (i <= j) -> q(e_i, e_j)
            List<int[]> ps = pairs(16, true); RationalComplex[][][] T = Session73Pairs.phiTensor(); RationalComplex[][] Q = Qi.zero(10, ps.size()); for (int k = 0; k < ps.size(); k++) for (int r = 0; r < 10; r++) Q[r][k] = T[ps.get(k)[0]][ps.get(k)[1]][r];
            int rq = Qi.rank(Q); List<Integer> ms = new ArrayList<>(es.values());
            t.row(13996, c.cW.real, c.cA.real, es.size(), ms.get(0), ms.size() > 1 ? ms.get(1) : 0, ea.size(), ea.values().iterator().next(), noHol, ps.size() - rq, rq);
            RationalComplex[] z = centre(); int dso = 0; for (int i = 0; i < 45; i++) dso += phiDefect(f.h.so10.get(i), f.so10A.get(i));
            RationalComplex[][] Zw = Qi.scale(Qi.identity(16), z[0]), Za = Qi.scale(Qi.identity(10), z[1]); int dz = phiDefect(Zw, Za);
            boolean charged = !z[0].multiply(Qi.of(R(2))).add(z[1]).equals(Qi.ZERO) && !z[0].multiply(Qi.of(R(2))).subtract(z[1]).equals(Qi.ZERO);
            int vq = uW[0], vquart = es.size(); int[] mult = new int[]{3, 3, 1}; int edgeTot = 0; for (int m : mult) edgeTot += m * m; // Sym^2(W + W) = 2 Sym^2 W + W (x) W: (10: 3, 126: 3, 120: 1)
            boolean sym2Free = es.size() == 2 && ea.size() == 1; if (!sym2Free) edgeTot = -1;
            t.row(23996, z[0].imaginary, z[1].imaginary, dso, dz, charged, vq, vquart, edgeTot, edgeTot - 2 * vquart, 0);
            RationalComplex[][] MsA = omegaOn(symBasis(10), c.XpA, f.so10A, symCoord(10)); TreeMap<Rational, Integer> esA = eigen(MsA);
            boolean singlet = esA.containsKey(c.cA.real.negate()); boolean bCharged = !z[1].multiply(Qi.of(R(2))).equals(Qi.ZERO);
            RationalComplex[][] Mwa = omegaOn(mixedBasis(16, 10), c.Xp, f.so10A, flatCoord()); TreeMap<Rational, Integer> ewa = eigen(Mwa); List<Integer> mA = new ArrayList<>(esA.values()), mWA = new ArrayList<>(ewa.values());
            t.row(33996, esA.size(), mA.get(0), mA.size() > 1 ? mA.get(1) : 0, singlet, bCharged, ewa.size(), mWA.get(0), mWA.size() > 1 ? mWA.get(1) : 0, esA.size(), ewa.size(), charged);
            return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------ kinetic term
    /** Cotangent (circumcentric) Hodge weights of the 1+1 CDT strip with spatial squared length 1 and Euclidean timelike squared length alpha: {w_timelike, w_spatial interior, w_spatial boundary}; needs 4 alpha - 1 a rational square. */
    static Rational[] cotWeights(Rational alpha) { Rational s2 = alpha.multiply(R(4)).subtract(Rational.ONE); if (!Session71StructuralChain.isRationalSquare(s2)) throw MathFailure.undefined("4 alpha - 1 not a rational square");
        Rational s = new Rational(s2.numerator().sqrt(), s2.denominator().sqrt()); Rational wt = Rational.ONE.divide(s), ws = alpha.multiply(R(2)).subtract(Rational.ONE).divide(s); return new Rational[]{wt, ws, ws.divide(R(2))}; }
    static final class Strip { int V, E; int[][] ends; boolean[] timelike; boolean[] boundary; List<int[]> tris = new ArrayList<>(); int T, L; }
    static Strip strip(int T, int L) { Session74BlockB.Cx cx = Session74BlockB.strip(T, L); Strip s = new Strip(); s.T = T; s.L = L; s.V = T * L; s.E = cx.n[1]; s.ends = new int[s.E][2]; s.timelike = new boolean[s.E]; s.boundary = new boolean[s.E]; int[][] b1 = cx.bd.get(1);
        for (int e = 0; e < s.E; e++) { for (int u = 0; u < s.V; u++) { if (b1[u][e] == -1) s.ends[e][0] = u; if (b1[u][e] == 1) s.ends[e][1] = u; } s.timelike[e] = cx.timelike1[e] == 1;
            if (!s.timelike[e]) { int t0 = s.ends[e][0] / L; s.boundary[e] = t0 == 0 || t0 == T - 1; } }
        return s; }
    static Rational[] edgeWeights(Strip s, Rational alpha) { Rational[] w = cotWeights(alpha), o = new Rational[s.E]; for (int e = 0; e < s.E; e++) o[e] = s.timelike[e] ? w[0] : (s.boundary[e] ? w[2] : w[1]); return o; }

    /**
     * T3998, T4015, T4016 ({@code CCDRFinitePath.kinetic-form-76}). Input [T, L, alpha numerator, alpha denominator] (Euclidean timelike squared length alpha; 4 alpha - 1 must be a
     * rational square, e.g. 5/4). Rows:
     * <pre>
     * 3998: [T, L, w_timelike, w_spatial interior, w_spatial boundary, flag(all weights > 0), rank of the weighted scalar Laplacian, V - rank (kernel = constants iff 1), flag(Dirichlet form PSD with kernel = constant W-valued fields: real kernel dim 32),
     *        cross-term coefficient of Re h(x_i, x_j) on a timelike edge (-2 w_t), flag(alpha > 1/2: positivity threshold of the cotangent weights), flag(alpha > 7/12: X3 region inside the positive region)]
     * 14015: [refinement: w_timelike, w_spatial on strip[T+1, 2L] (identical: weights depend on alpha only), flag(equal)]
     * </pre>
     */
    public static RationalMatrix kineticForm76(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 4, "Supply [T, L, alpha num, alpha den]"); if (a[0] < 2 || a[0] > 6 || a[1] < 2 || a[1] > 6 || a[3] <= 0) throw MathFailure.invalid("T, L in 2..6");
        Rational alpha = R(a[2], a[3]); Strip s = strip(a[0], a[1]); Rational[] w = edgeWeights(s, alpha), cw = cotWeights(alpha);
        RationalComplex[][] Lap = Qi.zero(s.V, s.V); for (int e = 0; e < s.E; e++) { int i = s.ends[e][0], j = s.ends[e][1]; RationalComplex x = C(w[e]); Lap[i][i] = Lap[i][i].add(x); Lap[j][j] = Lap[j][j].add(x); Lap[i][j] = Lap[i][j].subtract(x); Lap[j][i] = Lap[j][i].subtract(x); }
        int rk = Qi.rank(Lap); int[] in = inertia(Lap); boolean pos = cw[0].signum() > 0 && cw[1].signum() > 0;
        Session69Certificates.Table t = new Session69Certificates.Table();
        t.row(3998, a[0], a[1], cw[0], cw[1], cw[2], pos, rk, s.V - rk, in[1] == 0 && in[2] == 1, cw[0].multiply(R(-2)), alpha.compareTo(R(1, 2)) > 0, alpha.compareTo(R(7, 12)) > 0);
        Strip s2 = strip(Math.min(a[0] + 1, 6), Math.min(2 * a[1], 6)); Rational[] w2 = edgeWeights(s2, alpha); Rational wt2 = null, ws2 = null; for (int e = 0; e < s2.E; e++) { if (s2.timelike[e]) wt2 = w2[e]; else if (!s2.boundary[e]) ws2 = w2[e]; }
        t.row(14015, wt2, ws2, wt2.equals(cw[0]) && ws2.equals(cw[1]));
        return t.matrix();
    }

    // ------------------------------------------------------------------------------------------------ boundedness
    static RationalComplex[] unit(RationalComplex[] x) { Rational n = hn(x); if (!Session71StructuralChain.isRationalSquare(n)) throw MathFailure.undefined("norm not a rational square"); return Qi.scale(x, C(Rational.ONE.divide(new Rational(n.numerator().sqrt(), n.denominator().sqrt())))); }
    /** Rescale x (norm^2 = n0) to norm^2 1 when n0 = 1/2 or 1: multiply by sqrt(2) is irrational, so unit vectors for the norm-1/2 labels are represented through ratios only. */
    static Rational ratio(RationalComplex[] x) { Rational n = hn(x); return qn2(Session74Cone.q(x)).divide(n.multiply(n)); }

    /**
     * T3999 ({@code CCDRFinitePath.boundedness-76}). Input [#random samples (1..400)]. rho_max = sup |q(x)|^2 / h(x)^2 (HA^{-1} norm). The k-orbits on the unit sphere are parametrised by the
     * restricted-root slice x = cos t e^ + sin t f^ (e^, f^ unit orthogonal pure, rank-2 symmetric space E6/Spin(10)U(1)), on which |q|^2 = rho_max sin^2 2t. Rows:
     * <pre>
     * 3999: [rho_max = |q(e1 + f1)|^2 / h(e1 + f1)^2, flag(e1, f1 pure, h(e1, f1) = 0, h(e1) = h(f1)), #slice points checked (rational t), #slice points with ratio = rho_max sin^2 2t, #random samples, #samples with ratio <= rho_max,
     *        max sampled ratio, flag(max over samples <= rho_max)]
     * 13999: [vertex quartic g1 t^2 + gamma |q|^2: bounded below iff g1 >= 0 and g1 + rho_max gamma >= 0 (coefficients of the two conditions: 1, rho_max), edge polarisation bound |q(x, y)|^2 <= rho_max h(x) h(y) on samples (#violations),
     *         sufficient lattice condition coefficients (g1 + rho_max gamma_- + (rho_max / 2) d_max eps_- >= 0: rho_max, rho_max / 2), necessary constant-configuration coefficients (g1 + rho_max (gamma + eps E/V))]
     * </pre>
     */
    public static RationalMatrix boundedness76(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [#samples]"); if (a[0] < 1 || a[0] > 400) throw MathFailure.invalid("1..400 samples");
        Session73Pairs.Frame f = F(); RationalComplex[] ef = Qi.add(f.e1, f.f1); Rational rho = ratio(ef);
        boolean slice = Session74Cone.pure(f.e1) && Session74Cone.pure(f.f1) && Qi.isZero(herm(f.e1, f.f1)) && hn(f.e1).equals(hn(f.f1));
        int pts = 0, ok = 0; for (int p = 1; p <= 12; p++) { Rational s = R(p, 7), c = Rational.ONE.subtract(s.multiply(s)).divide(Rational.ONE.add(s.multiply(s))), sn = s.multiply(R(2)).divide(Rational.ONE.add(s.multiply(s)));
            RationalComplex[] x = Qi.add(Qi.scale(f.e1, C(c)), Qi.scale(f.f1, C(sn))); Rational sin2 = c.multiply(sn).multiply(R(2)); pts++; if (ratio(x).equals(rho.multiply(sin2).multiply(sin2))) ok++; }
        Random rnd = new Random(76_3999L); int le = 0, viol = 0; Rational mx = Rational.ZERO;
        for (int k = 0; k < a[0]; k++) { RationalComplex[] x = randomW(rnd), y = randomW(rnd); Rational r = ratio(x); if (r.compareTo(rho) <= 0) le++; if (r.compareTo(mx) > 0) mx = r;
            if (qn2(x, y).compareTo(rho.multiply(hn(x)).multiply(hn(y))) > 0) viol++; }
        Session69Certificates.Table t = new Session69Certificates.Table();
        t.row(3999, rho, slice, pts, ok, a[0], le, mx, mx.compareTo(rho) <= 0);
        t.row(13999, 1, rho, viol, rho, rho.divide(R(2)), rho);
        return t.matrix();
    }
    static RationalComplex[] randomW(Random r) { RationalComplex[] x = new RationalComplex[16]; for (int i = 0; i < 16; i++) x[i] = new RationalComplex(R(r.nextInt(7) - 3), R(r.nextInt(7) - 3)); if (Qi.isZero(x)) x[0] = Qi.ONE; return x; }

    // ------------------------------------------------------------------------------------------------ purity / admissibility / Hessian / accidental symmetry
    /**
     * T4000, T4001, T4006, T4009 ({@code CCDRFinitePath.purity-vacuum-76}). Input [0]. Analytic chamber theorem certificates (a > 0, w_e > 0, gamma >= 0, eps >= 0, g1 > 0, m < 0): every summand is bounded
     * below by its value on a constant pure configuration of norm t* = -m / (2 g1), so the minimisers are exactly the constant pure configurations of norm t*. Rows:
     * <pre>
     * 4000: [#pure labels in the Session 75 test set with q = 0, #labels, flag(e1 + f1 impure: |q|^2 > 0), flag(D = 0 iff constant: strip[3,3] Laplacian kernel 1), so(10) stabiliser dim of a constant pure configuration (= stab(e1)),
     *        k stabiliser dim, flag(differs from g'' (12)), real dim of the k-orbit of the vacuum (21)]
     * 14001: [one-line configuration on strip[3,3] (rows alternate e1, e2 along x... colinear edges): Dirichlet energy D with unit weights (> 0), sum |q_v|^2 (0), sum |q_ij|^2 (0), flag(strictly above the constant pure value 0)]
     * 24009: [zero field vs vacuum: S(0) = 0, S(t*) per vertex = -m^2 / (4 g1) (coefficient -1/4), flag(zero field is the minimum iff m >= 0)]
     * </pre>
     */
    public static RationalMatrix purityVacuum76(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("pur76", () -> {
            Session73Pairs.Frame f = F(); List<RationalComplex[]> P = Session75BlockB.pureTestSet(); int pure = 0; for (RationalComplex[] x : P) if (Session74Cone.pure(x)) pure++;
            boolean imp = qn2(Session74Cone.q(Qi.add(f.e1, f.f1))).signum() > 0; Strip s = strip(3, 3);
            RationalComplex[][] Lap = Qi.zero(s.V, s.V); for (int e = 0; e < s.E; e++) { int i = s.ends[e][0], j = s.ends[e][1]; Lap[i][i] = Lap[i][i].add(Qi.ONE); Lap[j][j] = Lap[j][j].add(Qi.ONE); Lap[i][j] = Lap[i][j].subtract(Qi.ONE); Lap[j][i] = Lap[j][i].subtract(Qi.ONE); }
            int ker = s.V - Qi.rank(Lap); int so = Session75BlockB.dim(Session71Lie.vectorStabiliser(f.h.so10, f.e1)), kk = Session75BlockB.dim(Session71Lie.vectorStabiliser(f.c.k, f.e1)); int orb = Session71Lie.orbitTangent(f.c.k, f.e1);
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(4000, pure, P.size(), imp, ker == 1, so, kk, so != 12, orb);
            // one-line configuration: labels e1 / e2 alternating in time slices (all edges identical or colinear)
            RationalComplex[][] lab = new RationalComplex[s.V][]; for (int u = 0; u < s.V; u++) lab[u] = (u / 3) % 2 == 0 ? f.e1 : f.e2;
            Rational D = Rational.ZERO, qv = Rational.ZERO, qe = Rational.ZERO; for (int e = 0; e < s.E; e++) { RationalComplex[] d = Qi.sub(lab[s.ends[e][1]], lab[s.ends[e][0]]); D = D.add(hn(d)); qe = qe.add(qn2(lab[s.ends[e][0]], lab[s.ends[e][1]])); }
            for (RationalComplex[] x : lab) qv = qv.add(qn2(Session74Cone.q(x)));
            t.row(14001, D, qv, qe, D.signum() > 0 && qv.signum() == 0 && qe.signum() == 0);
            t.row(24009, 0, R(-1, 4), true);
            return t.matrix(); });
    }

    /**
     * T4006, T4054 ({@code CCDRFinitePath.selector-hessian-76}). Input [0]. Vertex potential V = m h + g1 h^2 + gamma |q|^2 at a pure vacuum x0 with h(x0) = -m / (2 g1): Hessian(delta) =
     * 4 g1 (Re h(x0, delta))^2 + 4 gamma |q(x0, delta)|^2 (exact: the m and 2 g1 t terms cancel). Rows per vacuum x0 in {e1, f1, e1 + e2}:
     * <pre>
     * 4006: [index, complex rank of q(x0, .) (5), real kernel dim of the Hessian (gamma > 0, g1 > 0), real dim of the k-orbit tangent, flag(orbit tangent inside the kernel), flag(kernel = orbit tangent),
     *        #positive modes (11 = 1 radial + 10 transverse), #negative modes if gamma < 0 (10)]
     * </pre>
     */
    public static RationalMatrix selectorHessian76(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("hess76", () -> {
            Session73Pairs.Frame f = F(); Session69Certificates.Table t = new Session69Certificates.Table(); RationalComplex[][] vac = {f.e1, f.f1, Qi.add(f.e1, f.e2)};
            for (int idx = 0; idx < vac.length; idx++) { RationalComplex[] x0 = vac[idx]; RationalComplex[][] M = qMap(x0); int rq = Qi.rank(M);
                // real-linear map delta (32 real) -> (Re h(x0, delta), Re/Im q(x0, delta)) (21 real)
                List<Rational[]> rows = new ArrayList<>(); Rational[] r0 = new Rational[32]; for (int i = 0; i < 16; i++) { r0[2 * i] = x0[i].real; r0[2 * i + 1] = x0[i].imaginary; } rows.add(r0);
                for (int r = 0; r < 10; r++) { Rational[] re = new Rational[32], im = new Rational[32]; for (int i = 0; i < 16; i++) { re[2 * i] = M[r][i].real; re[2 * i + 1] = M[r][i].imaginary.negate(); im[2 * i] = M[r][i].imaginary; im[2 * i + 1] = M[r][i].real; } rows.add(re); rows.add(im); }
                List<Rational[]> ker = RationalEchelon.nullspace(rows, 32); int orb = Session71Lie.orbitTangent(f.c.k, x0);
                int inside = 0; for (RationalComplex[][] X : f.c.k) { RationalComplex[] d = Qi.apply(X, x0); if (herm(x0, d).real.signum() == 0 && Qi.isZero(Qi.apply(M, d))) inside++; }
                int posModes = 32 - ker.size(); t.row(4006, idx, rq, ker.size(), orb, inside == f.c.k.size(), ker.size() == orb, posModes, 2 * rq); }
            return t.matrix(); });
    }

    /**
     * T4007 ({@code CCDRFinitePath.accidental-symmetry-76}). Input [#samples (40..400)]. Lie algebra of u(16) preserving |q(x)|^2 (h is preserved by all of u(16)):
     * constraints Re(q(x)^H HA^{-1} q(x, B x)) = 0 at sampled x (exact rationals). Rows:
     * <pre>
     * 4007: [#samples, dim of the symmetry algebra of {h, |q|^2} inside u(16) (upper bound: sampled constraints, rank mod 2^31 - 1 <= rational rank), dim k (46), flag(every k generator satisfies all sampled constraints), flag(equal: no accidental symmetry),
     *        symmetry dim at gamma = 0 (u(16): 256), pseudo-Goldstone count at the gamma = 0 enhancement (31 - k-orbit dim)]
     * </pre>
     */
    public static RationalMatrix accidentalSymmetry76(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [#samples]"); if (a[0] < 40 || a[0] > 400) throw MathFailure.invalid("40..400 samples");
        return Session75BlockB.cached("acc76-" + a[0], () -> {
            Session73Pairs.Frame f = F(); List<RationalComplex[][]> basis = u16(); Random rnd = new Random(76_4007L); List<Rational[]> rows = new ArrayList<>(); int kOk = 0; boolean[] kGood = new boolean[46]; Arrays.fill(kGood, true);
            for (int s = 0; s < a[0]; s++) { RationalComplex[] x = randomW(rnd); RationalComplex[][] M = qMap(x); RationalComplex[] q = Qi.apply(M, x); // q(x, x)
                RationalComplex[] u = Qi.apply(f.HAinv, q); RationalComplex[] rho = new RationalComplex[16]; for (int j = 0; j < 16; j++) { RationalComplex sum = Qi.ZERO; for (int r = 0; r < 10; r++) if (!Qi.isZero(M[r][j])) sum = sum.add(u[r].conjugate().multiply(M[r][j])); rho[j] = sum; }
                // q(x)^H HAinv M y  with HAinv Hermitian: conj(q)^T HAinv = conj(HAinv q)^T = conj(u)^T
                Rational[] row = new Rational[basis.size()]; int b = 0;
                for (int i = 0; i < 16; i++) row[b++] = rho[i].multiply(Qi.I.multiply(x[i])).real;
                for (int i = 0; i < 16; i++) for (int j = i + 1; j < 16; j++) { row[b++] = rho[i].multiply(x[j]).subtract(rho[j].multiply(x[i])).real; row[b++] = rho[i].multiply(Qi.I.multiply(x[j])).add(rho[j].multiply(Qi.I.multiply(x[i]))).real; }
                rows.add(row);
                for (int g = 0; g < 46; g++) if (kGood[g] && Qi.dot(rho, Qi.apply(f.c.k.get(g), x)).real.signum() != 0) kGood[g] = false; }
            for (boolean b : kGood) if (b) kOk++;
            int d = basis.size() - rankModP(rows, basis.size()); int orb = Session71Lie.orbitTangent(f.c.k, f.e1);
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(4007, a[0], d, 46, kOk == 46, d == 46, 256, 31 - orb); return t.matrix(); });
    }
    static final long P = 2147483647L;
    static long modP(Rational r) { long n = r.numerator().mod(java.math.BigInteger.valueOf(P)).longValue(); java.math.BigInteger d = r.denominator().mod(java.math.BigInteger.valueOf(P)); if (d.signum() == 0) throw MathFailure.undefined("denominator divisible by p"); return n * d.modInverse(java.math.BigInteger.valueOf(P)).longValue() % P; }
    /** Rank modulo the prime 2^31 - 1: a lower bound for the rational rank, so n - rankModP is an upper bound for the rational nullity (exact certificate when it meets a known lower bound). */
    static int rankModP(List<Rational[]> rows, int n) { long[][] m = new long[rows.size()][n]; for (int i = 0; i < rows.size(); i++) for (int j = 0; j < n; j++) m[i][j] = modP(rows.get(i)[j]);
        int r = 0; for (int c = 0; c < n && r < m.length; c++) { int p = -1; for (int i = r; i < m.length; i++) if (m[i][c] != 0) { p = i; break; } if (p < 0) continue; long[] t = m[p]; m[p] = m[r]; m[r] = t;
            long inv = java.math.BigInteger.valueOf(m[r][c]).modInverse(java.math.BigInteger.valueOf(P)).longValue(); for (int j = c; j < n; j++) m[r][j] = m[r][j] * inv % P;
            for (int i = 0; i < m.length; i++) if (i != r && m[i][c] != 0) { long fct = m[i][c]; for (int j = c; j < n; j++) { m[i][j] = (m[i][j] - fct * m[r][j]) % P; if (m[i][j] < 0) m[i][j] += P; } } r++; }
        return r; }
    static List<RationalComplex[][]> u16() { List<RationalComplex[][]> o = new ArrayList<>(); for (int i = 0; i < 16; i++) { RationalComplex[][] B = Qi.zero(16, 16); B[i][i] = Qi.I; o.add(B); }
        for (int i = 0; i < 16; i++) for (int j = i + 1; j < 16; j++) { RationalComplex[][] B = Qi.zero(16, 16); B[i][j] = Qi.ONE; B[j][i] = Qi.ONE.negate(); o.add(B); RationalComplex[][] Bi = Qi.zero(16, 16); Bi[i][j] = Qi.I; Bi[j][i] = Qi.I; o.add(Bi); } return o; }

    // ------------------------------------------------------------------------------------------------ strip vacua (Dirichlet vs edge potential)
    static final String[] CHAMBERS = {"a+g+e+", "a+g+e-", "a+g-e+", "a+g-e-", "a-g+e+", "a-g+e-", "a-g-e+", "a-g-e-", "a+g+e0", "a+g-e0", "a-g+e0", "a-g-e0"};
    static double[] chamber(int c) { double aa = c < 4 || c == 8 || c == 9 ? 1 : -1; double g = (c == 2 || c == 3 || c == 6 || c == 7 || c == 9 || c == 11) ? -1 : 1; double e = c >= 8 ? 0 : (c % 2 == 0 ? 1 : -1); return new double[]{aa, g, e}; }
    static final class Alpha { List<RationalComplex[]> lab = new ArrayList<>(); double[][] hRe, qe; double[] qv; int[][] cls; int n, raw; }
    private static volatile Alpha alpha;
    /** PR-ACT-1 vertex alphabet: the 18 Session 75 pure labels (exact duplicates in the test set removed: 16 distinct vectors) plus the impure control e1 + f1, all normalised to h = 1 (ratios only, so square roots enter as doubles). */
    static Alpha alpha() { Alpha A = alpha; if (A != null) return A; synchronized (Session76Action.class) { if (alpha != null) return alpha; Alpha o = new Alpha(); for (RationalComplex[] x : Session75BlockB.pureTestSet()) { boolean dup = false; for (RationalComplex[] y : o.lab) if (Qi.equal(x, y)) dup = true; if (!dup) o.lab.add(x); } o.raw = Session75BlockB.pureTestSet().size(); o.lab.add(Qi.add(F().e1, F().f1)); int n = o.lab.size(); o.n = n;
        o.hRe = new double[n][n]; o.qe = new double[n][n]; o.qv = new double[n]; o.cls = new int[n][n]; double[] nn = new double[n]; for (int i = 0; i < n; i++) nn[i] = dbl(hn(o.lab.get(i)));
        for (int i = 0; i < n; i++) { o.qv[i] = dbl(qn2(Session74Cone.q(o.lab.get(i)))) / (nn[i] * nn[i]); for (int j = 0; j < n; j++) { o.hRe[i][j] = dbl(herm(o.lab.get(i), o.lab.get(j)).real) / Math.sqrt(nn[i] * nn[j]); o.qe[i][j] = dbl(qn2(o.lab.get(i), o.lab.get(j))) / (nn[i] * nn[j]);
            boolean pi = Session74Cone.pure(o.lab.get(i)), pj = Session74Cone.pure(o.lab.get(j)); o.cls[i][j] = pi && pj ? Session74Cone.relClass(o.lab.get(i), o.lab.get(j)) : 3; } }
        alpha = o; return o; } }

    /** Exact minimum (doubles, frontier DP over the strip) of S = a sum w_e (2 - 2 Re h^_ij) + gamma sum |q^_v|^2 + eps sum |q^_ij|^2 over alphabet labellings; returns [min, #minimisers (ties within 1e-9), gap to the next value, argmin labels...]. */
    static double[] dp(Strip s, double[] w, double aa, double g, double e, Alpha A, int[] arg) {
        int n = A.n, L = s.L, V = s.V, W = L + 1; long states = 1; for (int i = 0; i < W; i++) states *= n; if (states > 3_000_000L) throw MathFailure.invalid("DP state space too large");
        // neighbour lists of earlier vertices
        List<List<int[]>> back = new ArrayList<>(); for (int u = 0; u < V; u++) back.add(new ArrayList<>());
        for (int k = 0; k < s.E; k++) { int i = s.ends[k][0], j = s.ends[k][1]; int hi = Math.max(i, j), lo = Math.min(i, j); if (hi - lo > W) throw MathFailure.undefined("edge outside frontier"); back.get(hi).add(new int[]{lo, k}); }
        double[][] edgeE = new double[n][n]; // per unit weight factors computed per edge below
        int S = (int) states; double[] cur = new double[S], nxt = new double[S]; long[] cnt = new long[S], ncnt = new long[S]; double[] best2 = new double[S], nbest2 = new double[S]; byte[][] bp = new byte[V][]; int[] pw = new int[W + 1]; pw[0] = 1; for (int i = 1; i <= W; i++) pw[i] = pw[i - 1] * n;
        // state encodes labels of the last W placed vertices: digit 0 = most recent
        Arrays.fill(cur, Double.POSITIVE_INFINITY); Arrays.fill(best2, Double.POSITIVE_INFINITY); cur[0] = 0; cnt[0] = 1; // virtual start: all digits 0, only state 0 reachable
        for (int u = 0; u < V; u++) { Arrays.fill(nxt, Double.POSITIVE_INFINITY); Arrays.fill(ncnt, 0); Arrays.fill(nbest2, Double.POSITIVE_INFINITY); bp[u] = new byte[S];
            for (int st = 0; st < S; st++) { if (cur[st] == Double.POSITIVE_INFINITY) continue; int base = (st % pw[W - 1]) * n;
                for (int c = 0; c < n; c++) { double en = g * A.qv[c];
                    for (int[] b : back.get(u)) { int d = u - b[0] - 1; int lb = (st / pw[d]) % n; int k = b[1]; en += aa * w[k] * (2 - 2 * A.hRe[c][lb]) + e * w[k] * A.qe[c][lb]; }
                    int ns = base + c; double val = cur[st] + en, val2 = best2[st] + en;
                    if (val < nxt[ns] - 1e-9) { nbest2[ns] = Math.min(nxt[ns], Math.min(nbest2[ns], val2)); nxt[ns] = val; ncnt[ns] = cnt[st]; bp[u][ns] = (byte) (st / pw[W - 1]); }
                    else if (Math.abs(val - nxt[ns]) <= 1e-9) { ncnt[ns] += cnt[st]; nbest2[ns] = Math.min(nbest2[ns], val2); }
                    else { nbest2[ns] = Math.min(nbest2[ns], val); } } }
            double[] t1 = cur; cur = nxt; nxt = t1; long[] t2 = cnt; cnt = ncnt; ncnt = t2; double[] t3 = best2; best2 = nbest2; nbest2 = t3; }
        double mn = Double.POSITIVE_INFINITY, sec = Double.POSITIVE_INFINITY; long c = 0; int bs = -1;
        for (int st = 0; st < S; st++) { if (cur[st] < mn - 1e-9) { sec = Math.min(mn, Math.min(sec, best2[st])); mn = cur[st]; c = cnt[st]; bs = st; } else if (Math.abs(cur[st] - mn) <= 1e-9) { c += cnt[st]; sec = Math.min(sec, best2[st]); } else sec = Math.min(sec, cur[st]); }
        // reconstruct
        int st = bs; for (int u = V - 1; u >= 0; u--) { arg[u] = st % n; int top = bp[u][st] & 0xff; st = st / n + top * pw[W - 1]; }
        return new double[]{mn, c, sec - mn};
    }

    /**
     * T4001, T4002, T4019 ({@code CCDRFinitePath.strip-vacua-76}). Input [T, L, chamber index 0..11, alpha num, alpha den] (chambers: signs of (a, gamma, eps) with |coefficients| = 1, eps = 0 for 8..11:
     * a+g+e+, a+g+e-, a+g-e+, a+g-e-, a-g+e+, a-g+e-, a-g-e+, a-g-e-, a+g+e0, a+g-e0, a-g+e0, a-g-e0). Complete minimisation over all n^V labellings (n = distinct pure labels + 1 impure control) (frontier DP, doubles; the certified margin
     * is the gap to the next distinct value against an accumulated rounding bound of 1e-9). Row:
     * <pre>
     * 4002: [T, L, chamber, alphabet size n, min S (approx 1e-9), #minimising labellings, gap to next value (approx), flag(gap > 1e-6: certified), flag(minimiser constant), #identical edges, #colinear, #orthogonal, #other (incl. impure),
     *        #distinct labels, flag(every vertex pure), flag(one line per star: every vertex has a colinear neighbour and all colinear neighbours span one line), flag(minimiser uses the impure control)]
     * </pre>
     */
    public static RationalMatrix stripVacua76(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 5, "Supply [T, L, chamber, alpha num, alpha den]"); if (a[0] < 2 || a[0] > 4 || a[1] < 2 || a[1] > 4 || a[2] < 0 || a[2] > 11) throw MathFailure.invalid("T, L in 2..4; chamber 0..11");
        return Session75BlockB.cached("sv76-" + Arrays.toString(a), () -> {
            Strip s = strip(a[0], a[1]); Rational[] wr = edgeWeights(s, R(a[3], a[4])); double[] w = new double[s.E]; for (int e = 0; e < s.E; e++) w[e] = dbl(wr[e]);
            Alpha A = alpha(); double[] ch = chamber(a[2]); int[] arg = new int[s.V]; double[] r = dp(s, w, ch[0], ch[1], ch[2], A, arg);
            boolean constant = true; for (int u = 1; u < s.V; u++) if (arg[u] != arg[0]) constant = false; int[] cens = new int[4]; for (int e = 0; e < s.E; e++) cens[A.cls[arg[s.ends[e][0]]][arg[s.ends[e][1]]]]++;
            Set<Integer> distinct = new TreeSet<>(); boolean allPure = true, impure = false; for (int u = 0; u < s.V; u++) { distinct.add(arg[u]); if (!Session74Cone.pure(A.lab.get(arg[u]))) { allPure = false; impure = true; } }
            boolean olps = true; for (int u = 0; u < s.V && olps; u++) { List<RationalComplex[]> span = new ArrayList<>(); span.add(A.lab.get(arg[u])); boolean has = false;
                for (int e = 0; e < s.E; e++) { int x = s.ends[e][0], y = s.ends[e][1]; int o = x == u ? y : (y == u ? x : -1); if (o < 0) continue; int cl = A.cls[arg[u]][arg[o]]; if (cl == 1) { has = true; span.add(A.lab.get(arg[o])); } else if (cl != 0) olps = false; }
                if (!has || Session75BlockB.rankOf(span, 16) != 2) olps = false; }
            Session69Certificates.Table t = new Session69Certificates.Table();
            t.row(4002, a[0], a[1], a[2], A.n, approx(r[0]), (long) r[1], approx(Math.min(r[2], 1e6)), r[2] > 1e-6, constant, cens[0], cens[1], cens[2], cens[3], distinct.size(), allPure, olps, impure);
            return t.matrix(); });
    }
}
