package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.numbers.RationalOctonion;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 70 Block E (T3041-T3065): exact exceptional-Jordan algebra shared by the paths P7-P9.
 * <ul>
 * <li>An explicit Cartan subalgebra of inn(bi-Cayley) = so(10)+u(1) over Q(i): the diagonal part of k in the basis f(+-) = e_a +- i e_b
 * (pairs (0,1),(2,3),(4,5),(6,7) in each slot); weights, roots, simple roots, Cartan matrix, Dynkin labels of W and of V^-.</li>
 * <li>The centre of Spin(10) from coweights and the global form of the group generated on W + V^- (kernel of Spin(10) x U(1)).</li>
 * <li>The convention-free Z6 of the SM chain (faithful circle of the g'' centre).</li>
 * <li>The Albert extension: inn of the bi-Cayley Peirce-1/2 space of E22 inside h3(O_C), the lift of k, g'' and Y, the Peirce-0 sector
 * (Higgs-type carrier), the 27 = 16 + 10 + 1 decomposition, kappa on the Peirce-0 sector, families, chirality, anomaly traces, Yukawa-type
 * invariants, the 6-dim colinear subtriple, structure-group covariance, tripotent order and frame automorphisms.</li>
 * </ul>
 * Every statement is an exact computation over Q or Q(i); interpretations (status labels) are fixed by the caller.
 */
public final class Session70ExceptionalAlgebra {
    private Session70ExceptionalAlgebra() {}
    private static final Map<String, RationalMatrix> CACHE = new HashMap<>();
    static synchronized RationalMatrix cached(String key, java.util.function.Supplier<RationalMatrix> f) {
        RationalMatrix m = CACHE.get(key); if (m == null) { m = f.get(); CACHE.put(key, m); } return m;
    }
    static final int N = 16;
    static final Rational HALF = Rational.of(1, 2);

    // ------------------------------------------------------------------ generic helpers
    static String key(Rational[] v) { StringBuilder b = new StringBuilder(); for (Rational r : v) b.append(r).append(','); return b.toString(); }
    static Rational dot(Rational[] a, Rational[] b) { Rational s = Rational.ZERO; for (int i = 0; i < a.length; i++) s = s.add(a[i].multiply(b[i])); return s; }
    static Rational[] sub(Rational[] a, Rational[] b) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].subtract(b[i]); return o; }
    static Rational[] addv(Rational[] a, Rational[] b) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].add(b[i]); return o; }
    static Rational[] neg(Rational[] a) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].negate(); return o; }
    static Rational frac(Rational r) { BigInteger[] qr = r.numerator().divideAndRemainder(r.denominator()); Rational f = new Rational(qr[1], r.denominator()); return f.signum() < 0 ? f.add(Rational.ONE) : f; }
    static RationalComplex[][] sub(RationalComplex[][] a, int[] rows, int[] cols) { RationalComplex[][] o = Qi.zero(rows.length, cols.length); for (int i = 0; i < rows.length; i++) for (int j = 0; j < cols.length; j++) o[i][j] = a[rows[i]][cols[j]]; return o; }
    static int[] range(int a, int b) { int[] o = new int[b - a]; for (int i = a; i < b; i++) o[i - a] = i; return o; }
    static RationalComplex[][] combo(List<RationalComplex[][]> basis, Rational[] c) { RationalComplex[][] s = Qi.zero(basis.get(0).length, basis.get(0)[0].length); for (int m = 0; m < c.length; m++) if (c[m].signum() != 0) s = Qi.add(s, Qi.scale(basis.get(m), c[m])); return s; }
    static RationalComplex[][] inverse(RationalComplex[][] a) { int n = a.length; RationalComplex[][] o = Qi.zero(n, n); for (int j = 0; j < n; j++) { RationalComplex[] c = Qi.solve(a, Qi.unit(n, j)); for (int i = 0; i < n; i++) o[i][j] = c[i]; } return o; }
    /** Real coefficients c with sum c_m basis_m = target (realified exact solve); null if target is not in the real span. */
    static Rational[] realSolve(List<RationalComplex[][]> basis, RationalComplex[][] target) {
        int n = basis.size(); List<Rational[]> f = new ArrayList<>(); for (RationalComplex[][] b : basis) f.add(Qi.flattenRealified(b)); Rational[] t = Qi.flattenRealified(target);
        List<Rational[]> rows = new ArrayList<>();
        for (int e = 0; e < t.length; e++) { Rational[] r = new Rational[n + 1]; boolean any = t[e].signum() != 0; for (int m = 0; m < n; m++) { r[m] = f.get(m)[e]; any |= r[m].signum() != 0; } r[n] = t[e].negate(); if (any) rows.add(r); }
        List<Rational[]> ns = RationalEchelon.nullspace(rows, n + 1);
        for (Rational[] v : ns) if (v[n].signum() != 0) { Rational[] c = new Rational[n]; for (int m = 0; m < n; m++) c[m] = v[m].divide(v[n]); return c; }
        return null;
    }
    static RationalComplex scalarOf(RationalComplex[][] a) { int n = a.length; RationalComplex l = a[0][0]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (!a[i][j].equals(i == j ? l : Qi.ZERO)) return null; return l; }
    /** Eigenspaces of -i*scale*M for integer eigenvalues in [-B,B]; returns null unless the eigenspaces exhaust the space (certifies diagonalisability with that spectrum). */
    static TreeMap<Integer, List<RationalComplex[]>> integerEigenspaces(RationalComplex[][] m, Rational scale, int bound) {
        int n = m.length; RationalComplex[][] h = Qi.scale(m, new RationalComplex(Rational.ZERO, scale.negate()));
        TreeMap<Integer, List<RationalComplex[]>> out = new TreeMap<>(); int total = 0;
        for (int e = -bound; e <= bound && total < n; e++) { RationalComplex[][] s = Qi.sub(h, Qi.scale(Qi.identity(n), Rational.of(e))); List<RationalComplex[]> k = Qi.kernel(s); if (!k.isEmpty()) { out.put(e, k); total += k.size(); } }
        return total == n ? out : null;
    }
    static int complexRank(List<RationalComplex[]> vs, int n) { if (vs.isEmpty()) return 0; return Qi.rank(Qi.columns(vs, n)); }

    // ------------------------------------------------------------------ T3041-T3043: Cartan, roots, centre, global form
    public static final class Cartan {
        public final RationalComplex[][] P, Pinv;
        public final List<RationalComplex[][]> kw = new ArrayList<>(), h = new ArrayList<>();
        public final List<Rational[]> hCoeff;
        public final Rational[][] w;                     // N x r weights (imaginary parts)
        public final List<Rational[]> roots = new ArrayList<>(), positive = new ArrayList<>(), simple = new ArrayList<>();
        public final Rational[][] gram, gramInv; public final Rational[] functional; public final int[][] cartanMatrix;
        public final Rational[] zc; public final Rational zCharge; public final List<Rational[]> coweights = new ArrayList<>();
        public final boolean diagonalOk, multiplicityOne;
        Cartan(BiCayleyStandardModelChain c) {
            P = Qi.zero(N, N); int col = 0;
            for (int s = 0; s < 2; s++) for (int a = 0; a < 8; a += 2) for (int sg : new int[]{1, -1}) { P[8 * s + a][col] = Qi.ONE; P[8 * s + a + 1][col] = new RationalComplex(Rational.ZERO, Rational.of(sg)); col++; }
            Pinv = inverse(P);
            for (RationalComplex[][] x : c.k) kw.add(Qi.mul(Pinv, Qi.mul(x, P)));
            List<Rational[]> rows = new ArrayList<>();
            for (int p = 0; p < N; p++) for (int q = 0; q < N; q++) if (p != q) { Rational[] re = new Rational[kw.size()], im = new Rational[kw.size()]; boolean any = false;
                for (int m = 0; m < kw.size(); m++) { re[m] = kw.get(m)[p][q].real; im[m] = kw.get(m)[p][q].imaginary; any |= re[m].signum() != 0 || im[m].signum() != 0; }
                if (any) { rows.add(re); rows.add(im); } }
            hCoeff = RationalEchelon.nullspace(rows, kw.size()); int r = hCoeff.size();
            boolean dOk = true; w = new Rational[N][r];
            for (int a = 0; a < r; a++) { RationalComplex[][] x = combo(kw, hCoeff.get(a)); h.add(x); for (int p = 0; p < N; p++) { if (x[p][p].real.signum() != 0) dOk = false; w[p][a] = x[p][p].imaginary; } }
            diagonalOk = dOk;
            Map<String, Rational[]> rootMap = new LinkedHashMap<>();
            for (int p = 0; p < N; p++) for (int q = 0; q < N; q++) if (p != q) { boolean nz = false; for (RationalComplex[][] x : kw) if (!Qi.isZero(x[p][q])) { nz = true; break; } if (nz) { Rational[] d = sub(w[p], w[q]); rootMap.put(key(d), d); } }
            roots.addAll(rootMap.values()); multiplicityOne = roots.size() == kw.size() - r;
            gram = new Rational[r][r]; for (int a = 0; a < r; a++) for (int b = 0; b < r; b++) { Rational s = Rational.ZERO; for (int p = 0; p < N; p++) s = s.add(w[p][a].multiply(w[p][b])); gram[a][b] = s; }
            RationalMatrix gi = new RationalMatrix(gram).inverse(); gramInv = new Rational[r][r]; for (int a = 0; a < r; a++) for (int b = 0; b < r; b++) gramInv[a][b] = gi.get(a, b);
            long[][] cands = {{1, 3, 7, 19, 53, 131}, {2, 5, 11, 29, 71, 173}, {1, 10, 100, 1000, 10000, 100000}, {3, 17, 61, 227, 811, 2999}};
            Rational[] fn = null;
            for (long[] cand : cands) { Rational[] f = new Rational[r]; for (int a = 0; a < r; a++) f[a] = Rational.of(cand[a % cand.length] + a); boolean ok = true; for (Rational[] al : roots) if (dot(f, al).signum() == 0) ok = false; if (ok) { fn = f; break; } }
            if (fn == null) throw MathFailure.undefined("No regular functional found");
            functional = fn;
            Set<String> pos = new HashSet<>(); for (Rational[] al : roots) if (dot(fn, al).signum() > 0) { positive.add(al); pos.add(key(al)); }
            for (Rational[] al : positive) { boolean dec = false; for (Rational[] be : positive) { Rational[] g = sub(al, be); if (pos.contains(key(g))) { dec = true; break; } } if (!dec) simple.add(al); }
            int l = simple.size(); cartanMatrix = new int[l][l];
            for (int i = 0; i < l; i++) for (int j = 0; j < l; j++) { Rational v = ip(simple.get(i), simple.get(j)).multiply(Rational.of(2)).divide(ip(simple.get(j), simple.get(j))); cartanMatrix[i][j] = Session69Certificates.integer(v, "Cartan integer"); }
            // centre direction: alpha . zc = 0 for every simple root
            List<Rational[]> zr = new ArrayList<>(simple); List<Rational[]> zn = RationalEchelon.nullspace(zr, r); if (zn.size() != 1) throw MathFailure.undefined("Centre of the Cartan is not one-dimensional");
            Rational[] z0 = zn.get(0); Rational q = dot(w[0], z0); for (int p = 0; p < N; p++) if (!dot(w[p], z0).equals(q)) throw MathFailure.undefined("Centre does not act by a scalar on W");
            zCharge = q; zc = new Rational[r]; for (int a = 0; a < r; a++) zc[a] = z0[a].divide(q);
            // coweights: alpha_i . c = delta_ij, c^T G zc = 0
            Rational[][] sys = new Rational[r][r]; for (int i = 0; i < l; i++) sys[i] = simple.get(i).clone();
            Rational[] gz = new Rational[r]; for (int a = 0; a < r; a++) { Rational s = Rational.ZERO; for (int b = 0; b < r; b++) s = s.add(gram[a][b].multiply(zc[b])); gz[a] = s; } sys[l] = gz;
            RationalMatrix inv = new RationalMatrix(sys).inverse();
            for (int j = 0; j < l; j++) { Rational[] cw = new Rational[r]; for (int a = 0; a < r; a++) cw[a] = inv.get(a, j); coweights.add(cw); }
        }
        public Rational ip(Rational[] a, Rational[] b) { Rational s = Rational.ZERO; for (int i = 0; i < a.length; i++) for (int j = 0; j < b.length; j++) s = s.add(a[i].multiply(gramInv[i][j]).multiply(b[j])); return s; }
        public int[] dynkin(Rational[] lambda) { int[] o = new int[simple.size()]; for (int i = 0; i < o.length; i++) o[i] = Session69Certificates.integer(ip(lambda, simple.get(i)).multiply(Rational.of(2)).divide(ip(simple.get(i), simple.get(i))), "Dynkin label"); return o; }
        public Rational[] highest(Rational[][] weights) { Rational[] best = null; Rational bv = null; int count = 0; for (Rational[] x : weights) { Rational v = dot(functional, x); if (bv == null || v.compareTo(bv) > 0) { bv = v; best = x; count = 1; } else if (v.equals(bv)) count++; } if (count != 1) throw MathFailure.undefined("Highest weight not unique"); return best; }
        /** D5 node roles: [trivalent, spinorA, spinorB, vector-end, middle] indices into simple roots; null if not D5. */
        public int[] d5Roles() {
            int l = cartanMatrix.length; if (l != 5) return null; int[] deg = new int[l];
            for (int i = 0; i < l; i++) for (int j = 0; j < l; j++) if (i != j) { if (cartanMatrix[i][j] != 0 && cartanMatrix[i][j] != -1) return null; if (cartanMatrix[i][j] == -1) { if (cartanMatrix[j][i] != -1) return null; deg[i]++; } }
            int t = -1; for (int i = 0; i < l; i++) if (deg[i] == 3) t = i; if (t < 0) return null;
            List<Integer> leaves = new ArrayList<>(); int mid = -1; for (int j = 0; j < l; j++) if (cartanMatrix[t][j] == -1) { if (deg[j] == 1) leaves.add(j); else if (deg[j] == 2) mid = j; }
            if (leaves.size() != 2 || mid < 0) return null; int vec = -1; for (int j = 0; j < l; j++) if (j != t && cartanMatrix[mid][j] == -1) vec = j; if (vec < 0 || deg[vec] != 1) return null;
            return new int[]{t, leaves.get(0), leaves.get(1), vec, mid};
        }
    }
    private static volatile Cartan cartan;
    public static Cartan cartan() { Cartan c = cartan; if (c == null) { synchronized (Session70ExceptionalAlgebra.class) { if (cartan == null) cartan = new Cartan(BiCayleyStandardModelChain.get()); c = cartan; } } return c; }

    /**
     * T3041-T3044 ({@code ejp-global-form-70}). Rows (first entry = task):
     * 3041: [cartan dim, diagonal flag, #roots, multiplicity-one flag, #positive, #simple, D5 flag]
     * 3041: Dynkin labels of the highest weight of W ordered [spinorA, spinorB, vector-end, middle, trivalent]
     * 3041: Dynkin labels of the highest weight of V^- (weights negated), same order
     * 3042: [denominator, numerator of w.c mod 1 on W for coweight spinorA, spinorB, vector-end; scalar flag (each acts by a scalar), order of the generated group]
     * 3043: [kernel order of Spin(10) x U(1) -> GL(W + V^-), cyclic flag, centre-of-image connected flag, (Spin(10)xU(1))/Z2 possible flag]
     * 3044: [#sectors, gcd of primitive faithful-circle charges, flag(faithful charges = S69 primitive charges up to sign), SM kernel order, cyclic, K]
     */
    public static RationalMatrix globalForm(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("global", () -> {
            Cartan c = cartan(); Session69Certificates.Table t = new Session69Certificates.Table();
            int[] roles = c.d5Roles();
            t.row(3041, c.h.size(), c.diagonalOk, c.roots.size(), c.multiplicityOne, c.positive.size(), c.simple.size(), roles != null);
            if (roles == null) throw MathFailure.undefined("Root system is not D5");
            int[] order = {roles[1], roles[2], roles[3], roles[4], roles[0]};
            int[] dw = c.dynkin(c.highest(c.w)); Object[] o1 = new Object[5]; for (int i = 0; i < 5; i++) o1[i] = dw[order[i]]; t.row(3041, o1);
            Rational[][] wm = new Rational[N][]; for (int p = 0; p < N; p++) wm[p] = neg(c.w[p]);
            int[] dv = c.dynkin(c.highest(wm)); Object[] o2 = new Object[5]; for (int i = 0; i < 5; i++) o2[i] = dv[order[i]]; t.row(3041, o2);
            // centre action
            boolean scalar = true; int[] num = new int[3]; int den = 4; int[] nodes = {roles[1], roles[2], roles[3]}; BigInteger lcm = BigInteger.ONE;
            for (int k = 0; k < 3; k++) { Rational[] cw = c.coweights.get(nodes[k]); Rational f0 = frac(dot(c.w[0], cw)); for (int p = 0; p < N; p++) if (!frac(dot(c.w[p], cw)).equals(f0)) scalar = false;
                lcm = lcm.divide(lcm.gcd(f0.denominator())).multiply(f0.denominator()); num[k] = f0.multiply(Rational.of(den)).numerator().intValueExact(); }
            t.row(3042, den, num[0], num[1], num[2], scalar, lcm.intValueExact());
            // global form: Z(Spin(10)) acts on W by scalars i^a (generated by the spinor coweight), on V^- by the conjugate; U(1) = exp(2 pi t zc) acts by e^{2 pi i t} on W, e^{-2 pi i t} on V^-.
            // kernel = {(g, t) : g acts on W by e^{-2 pi i t}} -> isomorphic to the image of Z(Spin(10)) in the scalars, provided Z(Spin(10)) acts faithfully.
            Set<String> scalars = new HashSet<>(); for (int a = 0; a < 4; a++) for (int b = 0; b < 4; b++) { Rational s = frac(Rational.of(a * num[0] + b * num[1], den)); scalars.add(s.toString()); }
            int kernel = scalars.size(); boolean cyclic = true; // subgroup of R/Z is cyclic
            boolean connected = true; // centre of image = (Z(Spin10) x U(1))/kernel = U(1) because the kernel surjects onto Z(Spin10)
            if (kernel != lcm.intValueExact()) connected = false;
            t.row(3043, kernel, cyclic, connected, kernel == 2);
            // Z6 convention-free: faithful circle of the g'' centre
            BiCayleyStandardModelChain ch = BiCayleyStandardModelChain.get(); List<int[]> sec = ch.sectors(); RationalComplex[][] z = ch.centre().get(0);
            Rational[] lam = new Rational[sec.size()]; for (int s = 0; s < sec.size(); s++) lam[s] = ch.scalarOn(z, sec.get(s)[0], sec.get(s)[1]).imaginary;
            Rational g = rationalGcd(lam); int[] faithful = new int[sec.size()]; BigInteger gg = BigInteger.ZERO; for (int s = 0; s < sec.size(); s++) { faithful[s] = Session69Certificates.integer(lam[s].divide(g), "faithful charge"); gg = gg.gcd(BigInteger.valueOf(faithful[s])); }
            RationalMatrix sm = Session69Certificates.standardModelChain(new RationalVector(new Rational[]{Rational.ZERO}));
            List<int[]> data = new ArrayList<>(); for (int r = 0; r < sm.rows(); r++) if (sm.get(r, 0).equals(Rational.of(2891))) data.add(new int[]{sm.get(r, 2).numerator().intValueExact(), sm.get(r, 3).numerator().intValueExact(), sm.get(r, 4).numerator().intValueExact()});
            boolean same = data.size() == sec.size(); int sign = 0;
            for (int s = 0; s < sec.size() && same; s++) { int a = faithful[s], b = data.get(s)[2]; if (b == 0 && a == 0) continue; if (Math.abs(a) != Math.abs(b)) { same = false; break; } int sg = a == b ? 1 : -1; if (sign == 0) sign = sg; else if (sign != sg) same = false; }
            int[][] sd = new int[sec.size()][3]; for (int s = 0; s < sec.size(); s++) sd[s] = new int[]{data.get(s)[0], data.get(s)[1], faithful[s]};
            int[] ker = BiCayleyStandardModelChain.centralKernel(sd);
            t.row(3044, sec.size(), gg.intValueExact(), same, ker[0], ker[1], ker[2]);
            return t.matrix();
        });
    }
    static Rational rationalGcd(Rational[] v) { BigInteger num = BigInteger.ZERO, den = BigInteger.ONE; for (Rational r : v) { if (r.signum() == 0) continue; num = num.gcd(r.numerator().abs()); den = den.divide(den.gcd(r.denominator())).multiply(r.denominator()); } return new Rational(num, den); }

    // ------------------------------------------------------------------ Albert lift (T3047-T3050, T3058, T3060)
    public static final class AlbertLift {
        public final JordanPairStructure A = ExceptionalJordanPairs.albertPair();
        public final int[] i2 = {2}, i0 = {0, 1, 3, 4, 5, 6, 7, 8, 9, 10}, i1 = range(11, 27);
        public final List<RationalComplex[][]> L = new ArrayList<>(), R1 = new ArrayList<>();
        public final boolean blockDiagonal; public final int spanCheck;
        AlbertLift(BiCayleyStandardModelChain c) {
            RationalEchelon e = new RationalEchelon(2 * 27 * 27);
            for (int a = 0; a < N; a++) for (int b = 0; b < N; b++) {
                RationalComplex[] x = ExceptionalJordanPairs.biCayleyToAlbert(Qi.unit(N, a)), y = ExceptionalJordanPairs.biCayleyToAlbert(Qi.unit(N, b));
                RationalComplex[][] dab = A.hermD(x, y), dba = A.hermD(y, x), p = Qi.sub(dab, dba), q = Qi.scale(Qi.add(dab, dba), Qi.I);
                if (e.add(Qi.flattenRealified(p))) L.add(p); if (e.add(Qi.flattenRealified(q))) L.add(q);
            }
            boolean bd = true; int[] blk = new int[27]; for (int i : i0) blk[i] = 0; for (int i : i1) blk[i] = 1; blk[2] = 2;
            for (RationalComplex[][] x : L) for (int i = 0; i < 27; i++) for (int j = 0; j < 27; j++) if (blk[i] != blk[j] && !Qi.isZero(x[i][j])) bd = false;
            blockDiagonal = bd;
            for (RationalComplex[][] x : L) R1.add(sub(x, i1, i1));
            List<RationalComplex[][]> both = new ArrayList<>(R1); both.addAll(c.k);
            spanCheck = 100 * BiCayleyStandardModelChain.realRank(R1) + BiCayleyStandardModelChain.realRank(both);
        }
        public RationalComplex[][] lift(RationalComplex[][] x16) { Rational[] co = realSolve(R1, x16); if (co == null) throw MathFailure.undefined("Operator is not in the restriction of inn(Albert sub-pair)"); return combo(L, co); }
        public List<RationalComplex[][]> liftAll(List<RationalComplex[][]> xs) { List<RationalComplex[][]> o = new ArrayList<>(); for (RationalComplex[][] x : xs) o.add(lift(x)); return o; }
        public RationalComplex[][] on0(RationalComplex[][] x) { return sub(x, i0, i0); }
    }
    private static volatile AlbertLift albertLift;
    public static AlbertLift albertLift() { AlbertLift a = albertLift; if (a == null) { synchronized (Session70ExceptionalAlgebra.class) { if (albertLift == null) albertLift = new AlbertLift(BiCayleyStandardModelChain.get()); a = albertLift; } } return a; }

    /** S69-normalised hypercharge on W (eigenvalue i on the charged one-dimensional sector) and the sector data used throughout. */
    static final class SM {
        final BiCayleyStandardModelChain c = BiCayleyStandardModelChain.get();
        final List<int[]> sec = c.sectors(); final RationalComplex[][] Y; final Rational[] y; final List<RationalComplex[][]> su3, su2, der; final List<RationalComplex[][]> q6; final int two, three, six;
        SM() {
            RationalComplex[][] z = c.centre().get(0); int ref = -1; RationalComplex[] ev = new RationalComplex[sec.size()];
            for (int s = 0; s < sec.size(); s++) { ev[s] = c.scalarOn(z, sec.get(s)[0], sec.get(s)[1]); if (sec.get(s)[2] == 1 && ev[s].imaginary.signum() != 0) ref = s; }
            Rational norm = ev[ref].imaginary; Y = Qi.scale(z, Rational.ONE.divide(norm)); y = new Rational[sec.size()]; for (int s = 0; s < sec.size(); s++) y[s] = ev[s].imaginary.divide(norm);
            int tw = -1, th = -1, sx = -1; for (int s = 0; s < sec.size(); s++) { if (sec.get(s)[2] == 2) tw = s; if (sec.get(s)[2] == 3 && th < 0) th = s; if (sec.get(s)[2] == 6) sx = s; } two = tw; three = th; six = sx;
            der = c.derived(); su3 = c.kernelOnSector(der, sec.get(two)[0], sec.get(two)[1]); su2 = c.kernelOnSector(der, sec.get(three)[0], sec.get(three)[1]);
            q6 = c.restrictAll(su3, c.sectorBasis(sec.get(six)[0], sec.get(six)[1]));
        }
        int triality(List<RationalComplex[][]> r3) { if (BiCayleyStandardModelChain.realRank(r3) == 0) return 0; int same = BiCayleyStandardModelChain.homDimension(r3, q6), du = BiCayleyStandardModelChain.homDimension(BiCayleyStandardModelChain.dual(r3), q6); return same > 0 ? 1 : (du > 0 ? 2 : -1); }
    }
    private static volatile SM sm;
    static SM sm() { SM s = sm; if (s == null) { synchronized (Session70ExceptionalAlgebra.class) { if (sm == null) sm = new SM(); s = sm; } } return s; }

    static List<RationalComplex[][]> restrictTo(List<RationalComplex[][]> ops, List<RationalComplex[]> basis) { List<RationalComplex[][]> o = new ArrayList<>(); for (RationalComplex[][] a : ops) o.add(BiCayleyStandardModelChain.restrict(a, basis)); return o; }

    /**
     * T3047-T3050, T3058 ({@code ejp-albert-higgs-70}). Rows:
     * 3047: [dim L = inn of the bi-Cayley Peirce-1/2 sub-pair of h3(O_C), block-diagonal flag (preserves the E22 Peirce spaces), 100*rank R1 + rank(R1 + k)]
     * 3047: per Peirce-0 sector: [complex dim, triality, doublet flag, 6Y]  (one row per sector)
     * 3050: [charge of the lifted k-centre on A2, A0 relative to A1 (A1 = 1), A0 irreducible under so(10)+u(1) flag, dim A0, dim A2, e6-traceless charges A2, A0 relative to A1, Im tr lift(Y)]
     * 3048: [dim g'', dim of its kappa-commuting subalgebra on A0, kappa commutes with all of g''_A, kappa(D) = D for the doublet span D, real dim of D^kappa, D^kappa / 4, dim k, dim kappa-commuting part of k on A0]
     * 3049: [dim Hom_g''(A0,A0), dim Hom_L(A0,A0)]
     * 3058: [dim A1(E00), A1(E11), A1(E22), dim pairwise intersections (3 entries), dim of the sum, #g''_A generators preserving A1(E00)]
     */
    public static RationalMatrix albertHiggs(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("albert", () -> {
            AlbertLift al = albertLift(); SM s = sm(); Cartan ca = cartan(); Session69Certificates.Table t = new Session69Certificates.Table();
            t.row(3047, al.L.size(), al.blockDiagonal, al.spanCheck);
            RationalComplex[][] YA = al.on0(al.lift(s.Y));
            TreeMap<Integer, List<RationalComplex[]>> es = integerEigenspaces(YA, Rational.of(6), 36);
            if (es == null) throw MathFailure.undefined("Hypercharge on the Peirce-0 sector is not diagonalisable with integer 6Y");
            List<RationalComplex[][]> su3A = new ArrayList<>(), su2A = new ArrayList<>(); for (RationalComplex[][] x : al.liftAll(s.su3)) su3A.add(al.on0(x)); for (RationalComplex[][] x : al.liftAll(s.su2)) su2A.add(al.on0(x));
            List<Integer> doubletKeys = new ArrayList<>();
            for (Map.Entry<Integer, List<RationalComplex[]>> en : es.entrySet()) {
                List<RationalComplex[]> b = en.getValue(); List<RationalComplex[][]> r3 = restrictTo(su3A, b), r2 = restrictTo(su2A, b);
                int tri = s.triality(r3); boolean weak = BiCayleyStandardModelChain.realRank(r2) != 0; if (weak) doubletKeys.add(en.getKey());
                t.row(3047, b.size(), tri, weak, en.getKey());
            }
            // k-centre charges
            Rational[] zco = new Rational[ca.kw.size()]; Arrays.fill(zco, Rational.ZERO); for (int a = 0; a < ca.h.size(); a++) for (int m = 0; m < zco.length; m++) zco[m] = zco[m].add(ca.zc[a].multiply(ca.hCoeff.get(a)[m]));
            RationalComplex[][] Zk = combo(s.c.k, zco); RationalComplex[][] ZA = al.lift(Zk);
            RationalComplex l1 = scalarOf(sub(ZA, al.i1, al.i1)), l0 = scalarOf(sub(ZA, al.i0, al.i0)), l2 = scalarOf(sub(ZA, al.i2, al.i2));
            if (l1 == null || l0 == null || l2 == null) throw MathFailure.undefined("k-centre not scalar on a Peirce space");
            List<RationalComplex[][]> LA0 = new ArrayList<>(); for (RationalComplex[][] x : al.L) LA0.add(al.on0(x));
            int comm = BiCayleyStandardModelChain.homDimension(LA0, LA0);
            Rational avg = l1.imaginary.multiply(Rational.of(16)).add(l0.imaginary.multiply(Rational.of(10))).add(l2.imaginary).divide(Rational.of(27)); Rational t1 = l1.imaginary.subtract(avg);
            t.row(3050, l2.divide(l1).real, l0.divide(l1).real, comm == 1, al.i0.length, al.i2.length, l2.imaginary.subtract(avg).divide(t1), l0.imaginary.subtract(avg).divide(t1), Qi.trace(al.lift(s.Y)).imaginary);
            // kappa = complex conjugation of Albert coordinates
            List<RationalComplex[][]> gA = new ArrayList<>(); for (RationalComplex[][] x : al.liftAll(s.c.gDoublePrime)) gA.add(al.on0(x));
            int real = kappaCommutingDim(gA); List<RationalComplex[][]> kA = new ArrayList<>(); for (RationalComplex[][] x : al.liftAll(s.c.k)) kA.add(al.on0(x)); int realK = kappaCommutingDim(kA);
            List<RationalComplex[]> D = new ArrayList<>(); for (int kk : doubletKeys) D.addAll(es.get(kk));
            List<RationalComplex[]> DD = new ArrayList<>(D); for (RationalComplex[] x : D) DD.add(Qi.conj(x));
            boolean stable = complexRank(DD, 10) == complexRank(D, 10);
            // real dimension of the kappa-fixed part: real span of {x + conj x, i(x - conj x)}
            List<Rational[]> fixed = new ArrayList<>(); for (RationalComplex[] x : D) { fixed.add(Qi.realify(Qi.add(x, Qi.conj(x)))); fixed.add(Qi.realify(Qi.scale(Qi.sub(x, Qi.conj(x)), Qi.I))); }
            int fixedDim = RationalEchelon.rank(fixed, 20);
            t.row(3048, gA.size(), real, real == gA.size(), stable, fixedDim, fixedDim / 4, kA.size(), realK);
            int homG = BiCayleyStandardModelChain.homDimension(gA, gA);
            t.row(3049, homG, comm);
            // families
            JordanTripleAnalysis.Peirce p0 = Session69CausalJordanPaths.peirceCache(0), p1 = Session69CausalJordanPaths.peirceCache(1), p2 = Session69CausalJordanPaths.peirceCache(2);
            List<RationalComplex[]> a0 = p0.basis(1), a1 = p1.basis(1), a2 = p2.basis(1);
            int s01 = union(a0, a1), s02 = union(a0, a2), s12 = union(a1, a2); List<RationalComplex[]> all = new ArrayList<>(a0); all.addAll(a1); all.addAll(a2);
            int pres = 0; RationalComplex[][] Ph = p0.pHalf; RationalComplex[][] Q = Qi.sub(Qi.identity(27), Ph);
            for (RationalComplex[][] x : al.liftAll(s.c.gDoublePrime)) if (Qi.isZero(Qi.mul(Q, Qi.mul(x, Ph)))) pres++;
            t.row(3058, a0.size(), a1.size(), a2.size(), a0.size() + a1.size() - s01, a0.size() + a2.size() - s02, a1.size() + a2.size() - s12, complexRank(all, 27), pres);
            return t.matrix();
        });
    }
    /** Real dimension of {X in span ops : conj(X) = X} (operators commuting with coordinate complex conjugation). */
    static int kappaCommutingDim(List<RationalComplex[][]> ops) {
        int n = ops.size(); List<Rational[]> f = new ArrayList<>(); for (RationalComplex[][] x : ops) f.add(Qi.flattenRealified(Qi.sub(Qi.conj(x), x)));
        List<Rational[]> rows = new ArrayList<>(); for (int e = 0; e < f.get(0).length; e++) { Rational[] r = new Rational[n]; boolean any = false; for (int m = 0; m < n; m++) { r[m] = f.get(m)[e]; any |= r[m].signum() != 0; } if (any) rows.add(r); }
        return RationalEchelon.nullspace(rows, n).size();
    }
    static int union(List<RationalComplex[]> a, List<RationalComplex[]> b) { List<RationalComplex[]> x = new ArrayList<>(a); x.addAll(b); return complexRank(x, a.get(0).length); }

    /**
     * T3045-T3046, T3051-T3052 ({@code ejp-chirality-anomaly-70}). Rows:
     * 3046: [dim of the 6-dim colinear sector, closed under the triple flag, dim inn(sector), commutant dim (irreducible), trace form positive]
     * 3045: [classification candidates of dim 6 with inn dim 12 among I_{6,1}, I_{3,2}, II_4, III_3, IV_6 (count), flag(unique = I_{3,2})]
     * 3051: [dim Hom_g''(W, W*), #irreducible sectors, chiral flag (W not isomorphic to W*: Hom dim &lt; #sectors for a multiplicity-free W)]
     * 3052: [Tr Y, Tr Y^3, Tr(C3 Y), Tr(C2 Y), #doublets, Witten parity even flag]
     */
    public static RationalMatrix chiralityAnomaly(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("chiral", () -> {
            SM s = sm(); BiCayleyStandardModelChain c = s.c; Session69Certificates.Table t = new Session69Certificates.Table();
            int[] sx = c.sectors().get(s.six); List<RationalComplex[]> b = c.sectorBasis(sx[0], sx[1]); int d = b.size();
            boolean closed = true; RationalComplex[][] Pr = c.sectorProjector(sx[0], sx[1]);
            for (RationalComplex[] x : b) for (RationalComplex[] y : b) for (RationalComplex[] z : b) { RationalComplex[] w = c.pair.herm(x, y, z); if (!Qi.equal(Qi.apply(Pr, w), w)) closed = false; }
            RationalEchelon e = new RationalEchelon(2 * d * d); List<RationalComplex[][]> inn = new ArrayList<>();
            for (RationalComplex[] x : b) for (RationalComplex[] y : b) { RationalComplex[][] dxy = BiCayleyStandardModelChain.restrict(c.pair.hermD(x, y), b), dyx = BiCayleyStandardModelChain.restrict(c.pair.hermD(y, x), b);
                RationalComplex[][] p = Qi.sub(dxy, dyx), q = Qi.scale(Qi.add(dxy, dyx), Qi.I); if (e.add(Qi.flattenRealified(p))) inn.add(p); if (e.add(Qi.flattenRealified(q))) inn.add(q); }
            int comm = BiCayleyStandardModelChain.homDimension(inn, inn);
            Rational[][] g = new Rational[d][d]; for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) g[i][j] = Qi.dot(Qi.conj(b.get(i)), Qi.apply(c.gram, b.get(j))).real;
            t.row(3046, d, closed, inn.size(), comm, RationalEchelon.positiveDefinite(g));
            // Cartan classification of irreducible positive hermitian Jordan triples of complex dimension 6 and their inn dimensions
            int[][] cls = {{6, 36}, {6, 12}, {6, 16}, {6, 9}, {6, 16}}; int cnt = 0, idx = -1; for (int i = 0; i < cls.length; i++) if (cls[i][0] == d && cls[i][1] == inn.size()) { cnt++; idx = i; }
            t.row(3045, cnt, cnt == 1 && idx == 1);
            int hd = BiCayleyStandardModelChain.homDimension(c.gDoublePrime, BiCayleyStandardModelChain.dual(c.gDoublePrime));
            t.row(3051, hd, s.sec.size(), hd < s.sec.size());
            RationalComplex[][] Yh = Qi.scale(s.Y, new RationalComplex(Rational.ZERO, Rational.of(-1)));
            Rational trY = Qi.trace(Yh).real, trY3 = Qi.trace(Qi.mul(Yh, Qi.mul(Yh, Yh))).real;
            Rational c3 = casimirTrace(s.su3, Yh), c2 = casimirTrace(s.su2, Yh);
            int doubletDim = 0; for (int sc = 0; sc < s.sec.size(); sc++) { List<RationalComplex[][]> r2 = c.restrictAll(s.su2, c.sectorBasis(s.sec.get(sc)[0], s.sec.get(sc)[1])); if (BiCayleyStandardModelChain.realRank(r2) != 0) doubletDim += s.sec.get(sc)[2]; }
            t.row(3052, trY, trY3, c3, c2, doubletDim / 2, (doubletDim / 2) % 2 == 0);
            return t.matrix();
        });
    }
    static Rational casimirTrace(List<RationalComplex[][]> basis, RationalComplex[][] y) {
        int n = basis.size(); Rational[][] k = new Rational[n][n]; for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) k[a][b] = Qi.trace(Qi.mul(basis.get(a), basis.get(b))).real;
        RationalMatrix ki = new RationalMatrix(k).inverse(); RationalComplex[][] C = Qi.zero(N, N);
        for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) if (ki.get(a, b).signum() != 0) C = Qi.add(C, Qi.scale(Qi.mul(basis.get(a), basis.get(b)), ki.get(a, b)));
        return Qi.trace(Qi.mul(C, y)).real;
    }

    /**
     * T3059-T3060 ({@code ejp-yukawa-70}). Symmetric trilinear invariants W x W x A0 -> C. Rows:
     * 3060: [#unknowns (zero-Y symmetric triples), dim g''-invariants, so(10): #extra generators, dim generated, dim invariants; k = so(10)+u(1): #extra, dim generated, dim invariants]
     * 3059: per g''-invariant support pattern: [sector a, sector b, A0 sector 6Y] for each independent invariant's leading support (one row each)
     */
    public static RationalMatrix yukawa(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("yukawa", () -> {
            AlbertLift al = albertLift(); SM s = sm(); BiCayleyStandardModelChain c = s.c; Session69Certificates.Table t = new Session69Certificates.Table();
            List<RationalComplex[]> wb = new ArrayList<>(); List<Integer> wn = new ArrayList<>(), wsec = new ArrayList<>();
            for (int sc = 0; sc < s.sec.size(); sc++) { for (RationalComplex[] x : c.sectorBasis(s.sec.get(sc)[0], s.sec.get(sc)[1])) { wb.add(x); wn.add(Session69Certificates.integer(s.y[sc].multiply(Rational.of(6)), "6Y")); wsec.add(sc); } }
            RationalComplex[][] YA = al.on0(al.lift(s.Y)); TreeMap<Integer, List<RationalComplex[]>> es = integerEigenspaces(YA, Rational.of(6), 36);
            List<RationalComplex[]> ab = new ArrayList<>(); List<Integer> an = new ArrayList<>(); for (Map.Entry<Integer, List<RationalComplex[]>> en : es.entrySet()) for (RationalComplex[] x : en.getValue()) { ab.add(x); an.add(en.getKey()); }
            int nw = wb.size(), na = ab.size();
            Map<Long, Integer> var = new LinkedHashMap<>();
            for (int i = 0; i < nw; i++) for (int j = i; j < nw; j++) for (int r = 0; r < na; r++) if (wn.get(i) + wn.get(j) + an.get(r) == 0) var.put(code(i, j, r), var.size());
            int nv = var.size();
            List<RationalComplex[][]> gW = new ArrayList<>(), gA = new ArrayList<>();
            for (RationalComplex[][] x : c.gDoublePrime) { gW.add(BiCayleyStandardModelChain.restrict(x, wb)); gA.add(BiCayleyStandardModelChain.restrict(al.on0(al.lift(x)), ab)); }
            List<RationalComplex[]> eqs = new ArrayList<>();
            for (int gidx = 0; gidx < gW.size(); gidx++) { RationalComplex[][] X = gW.get(gidx), Xa = gA.get(gidx);
                for (int i = 0; i < nw; i++) for (int j = i; j < nw; j++) for (int r = 0; r < na; r++) { if (wn.get(i) + wn.get(j) + an.get(r) != 0) continue;
                    RationalComplex[] row = Qi.zeros(nv); boolean any = false;
                    for (int k = 0; k < nw; k++) { if (!Qi.isZero(X[k][i])) { Integer vi = var.get(code(Math.min(k, j), Math.max(k, j), r)); if (vi != null) { row[vi] = row[vi].add(X[k][i]); any = true; } }
                        if (!Qi.isZero(X[k][j])) { Integer vi = var.get(code(Math.min(i, k), Math.max(i, k), r)); if (vi != null) { row[vi] = row[vi].add(X[k][j]); any = true; } } }
                    for (int k = 0; k < na; k++) if (!Qi.isZero(Xa[k][r])) { Integer vi = var.get(code(i, j, k)); if (vi != null) { row[vi] = row[vi].add(Xa[k][r]); any = true; } }
                    if (any) eqs.add(row); } }
            List<RationalComplex[]> sol = eqs.isEmpty() ? identityBasis(nv) : Qi.kernel(eqs.toArray(new RationalComplex[0][]));
            int ns = sol.size();
            List<RationalComplex[][]> so10 = tracelessPart(c.k);
            int[] r1 = invariantsUnder(c, al, so10, sol, var, wb, ab, nw, na), r2 = invariantsUnder(c, al, c.k, sol, var, wb, ab, nw, na);
            t.row(3060, nv, ns, r1[0], r1[1], r1[2], r2[0], r2[1], r2[2]);
            for (RationalComplex[] f : sol) { int lead = 0; while (Qi.isZero(f[lead])) lead++; long cd = -1; for (Map.Entry<Long, Integer> en : var.entrySet()) if (en.getValue() == lead) cd = en.getKey();
                int i = (int) (cd / 1000000), j = (int) ((cd / 1000) % 1000), r = (int) (cd % 1000); t.row(3059, wsec.get(i), wsec.get(j), an.get(r)); }
            return t.matrix();
        });
    }
    static List<RationalComplex[][]> tracelessPart(List<RationalComplex[][]> k) {
        List<Rational[]> rows = new ArrayList<>(); Rational[] re = new Rational[k.size()], im = new Rational[k.size()];
        for (int m = 0; m < k.size(); m++) { RationalComplex tr = Qi.trace(k.get(m)); re[m] = tr.real; im[m] = tr.imaginary; } rows.add(re); rows.add(im);
        List<RationalComplex[][]> out = new ArrayList<>(); for (Rational[] x : RationalEchelon.nullspace(rows, k.size())) out.add(combo(k, x)); return out;
    }
    /** [#extra generators used (outside g''), dim of the Lie algebra they generate with g'', dim of invariants among the g''-invariant solutions]. */
    static int[] invariantsUnder(BiCayleyStandardModelChain c, AlbertLift al, List<RationalComplex[][]> algebra, List<RationalComplex[]> sol, Map<Long, Integer> var, List<RationalComplex[]> wb, List<RationalComplex[]> ab, int nw, int na) {
        List<RationalComplex[][]> gens = new ArrayList<>(c.gDoublePrime), extras = new ArrayList<>();
        RationalEchelon ge = new RationalEchelon(2 * N * N); for (RationalComplex[][] x : c.gDoublePrime) ge.add(Qi.flattenRealified(x));
        boolean inside = true; RationalEchelon ae = new RationalEchelon(2 * N * N); for (RationalComplex[][] x : algebra) ae.add(Qi.flattenRealified(x));
        for (RationalComplex[][] x : algebra) { if (extras.size() >= 4) break; if (ge.add(Qi.flattenRealified(x))) extras.add(x); }
        // use only the part of g'' inside the algebra when the algebra does not contain g'' (so(10) case): the invariants must then be recomputed; here we
        // restrict to the g''-invariant solutions only if g'' is contained in the algebra.
        for (RationalComplex[][] x : c.gDoublePrime) if (!ae.contains(RationalEchelon.sparse(Qi.flattenRealified(x)))) inside = false;
        gens.addAll(extras); int gen = lieClosureDim(inside ? gens : extrasPlus(algebra));
        List<RationalComplex[][]> act = inside ? extras : algebra;
        List<RationalComplex[][]> eW = new ArrayList<>(), eA = new ArrayList<>(); for (RationalComplex[][] x : act) { eW.add(BiCayleyStandardModelChain.restrict(x, wb)); eA.add(BiCayleyStandardModelChain.restrict(al.on0(al.lift(x)), ab)); }
        int ns = sol.size(); List<RationalComplex[]> images = new ArrayList<>();
        for (int e = 0; e < act.size(); e++) for (RationalComplex[] f : sol) images.add(act(eW.get(e), eA.get(e), f, var, nw, na));
        List<RationalComplex[]> cond = new ArrayList<>(); int len = nw * nw * na;
        for (int e = 0; e < act.size(); e++) for (int ent = 0; ent < len; ent++) { RationalComplex[] row = Qi.zeros(ns); boolean any = false; for (int j = 0; j < ns; j++) { RationalComplex z = images.get(e * ns + j)[ent]; if (!Qi.isZero(z)) { row[j] = z; any = true; } } if (any) cond.add(row); }
        int full = cond.isEmpty() ? ns : ns - Qi.rank(cond.toArray(new RationalComplex[0][]));
        return new int[]{act.size(), gen, inside ? full : -full - 1};
    }
    static List<RationalComplex[][]> extrasPlus(List<RationalComplex[][]> a) { return a; }
    static long code(int i, int j, int r) { return i * 1000000L + j * 1000L + r; }
    static List<RationalComplex[]> identityBasis(int n) { List<RationalComplex[]> o = new ArrayList<>(); for (int i = 0; i < n; i++) o.add(Qi.unit(n, i)); return o; }
    static RationalComplex[] act(RationalComplex[][] X, RationalComplex[][] Xa, RationalComplex[] f, Map<Long, Integer> var, int nw, int na) {
        RationalComplex[] o = Qi.zeros(nw * nw * na);
        for (Map.Entry<Long, Integer> en : var.entrySet()) { RationalComplex val = f[en.getValue()]; if (Qi.isZero(val)) continue; long cd = en.getKey(); int i = (int) (cd / 1000000), j = (int) ((cd / 1000) % 1000), r = (int) (cd % 1000);
            // f is symmetric: contributes at (i,j,r) and (j,i,r). (X.f)(a,b,r') = sum_k X[k][a] f(k,b,r') + X[k][b] f(a,k,r') + Xa[k][r'] f(a,b,k)
            int[][] pairs = i == j ? new int[][]{{i, j}} : new int[][]{{i, j}, {j, i}};
            for (int[] pq : pairs) { int p = pq[0], q = pq[1];
                for (int a = 0; a < nw; a++) if (!Qi.isZero(X[p][a])) { int idx = (a * nw + q) * na + r; o[idx] = o[idx].add(X[p][a].multiply(val)); }
                for (int b = 0; b < nw; b++) if (!Qi.isZero(X[q][b])) { int idx = (p * nw + b) * na + r; o[idx] = o[idx].add(X[q][b].multiply(val)); }
                for (int r2 = 0; r2 < na; r2++) if (!Qi.isZero(Xa[r][r2])) { int idx = (p * nw + q) * na + r2; o[idx] = o[idx].add(Xa[r][r2].multiply(val)); } } }
        return o;
    }
    static int lieClosureDim(List<RationalComplex[][]> gens) {
        int n = gens.get(0).length; RationalEchelon e = new RationalEchelon(2 * n * n); List<RationalComplex[][]> basis = new ArrayList<>();
        for (RationalComplex[][] x : gens) if (e.add(Qi.flattenRealified(x))) basis.add(x);
        for (int i = 0; i < basis.size(); i++) for (int j = 0; j < i; j++) { RationalComplex[][] c = Qi.commutator(basis.get(i), basis.get(j)); if (e.add(Qi.flattenRealified(c))) basis.add(c); if (basis.size() > 200) return basis.size(); }
        return basis.size();
    }

    // ------------------------------------------------------------------ T3053: structure group (real Albert)
    static Rational[] unitA() { Rational[] o = zeros27(); o[0] = o[1] = o[2] = Rational.ONE; return o; }
    static Rational[] zeros27() { Rational[] o = new Rational[27]; Arrays.fill(o, Rational.ZERO); return o; }
    static Rational[] scale(Rational[] x, Rational s) { Rational[] o = new Rational[x.length]; for (int i = 0; i < x.length; i++) o[i] = x[i].multiply(s); return o; }
    public static Rational[] sharp(Rational[] x) { Rational[] x2 = ExceptionalJordanPairs.jordan(x, x); Rational t = Session69CausalJordanPaths.trace(x); return addv(sub(x2, scale(x, t)), scale(unitA(), Session69CausalJordanPaths.albertS(x))); }
    public static Rational tform(Rational[] x, Rational[] y) { return Session69CausalJordanPaths.trace(ExceptionalJordanPairs.jordan(x, y)); }
    static Rational[] sample(long seed) { Rational[] o = zeros27(); long s = seed * 2654435761L + 97; for (int i = 0; i < 27; i++) { s = (s * 6364136223846793005L + 1442695040888963407L); int v = (int) ((s >>> 33) % 7) - 3; o[i] = Rational.of(v); } o[0] = o[0].add(Rational.of(5)); o[1] = o[1].add(Rational.of(4)); o[2] = o[2].add(Rational.of(3)); return o; }
    /** T3053 ({@code ejp-structure-group-70}): rows [3053, #samples, failures N(U_s x) = N(s)^2 N(x), failures (U_s x)^# = U_{s#} x^#, failures x^# o x = N(x) 1,
     *  failures T(x^#, a o x) = T(a) N(x) (L_a in str with character T), failures T(x^#, [L_a,L_b] x) = 0 (Der), failures U_s U_{s^-1} = 1 on samples]. */
    public static RationalMatrix structureGroup(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [samples]"); int n = a[0]; if (n < 1 || n > 40) throw MathFailure.invalid("samples in 1..40");
        Session69Certificates.Table t = new Session69Certificates.Table(); int f1 = 0, f2 = 0, f3 = 0, f4 = 0, f5 = 0, f6 = 0;
        for (int k = 0; k < n; k++) { Rational[] s = sample(3 * k + 1), x = sample(3 * k + 2), b = sample(3 * k + 3), c = sample(7 * k + 11);
            Rational Ns = Session69CausalJordanPaths.norm(s), Nx = Session69CausalJordanPaths.norm(x);
            Rational[] usx = Session69CausalJordanPaths.quadraticRep(s, x);
            if (!Session69CausalJordanPaths.norm(usx).equals(Ns.multiply(Ns).multiply(Nx))) f1++;
            if (!Arrays.equals(sharp(usx), Session69CausalJordanPaths.quadraticRep(sharp(s), sharp(x)))) f2++;
            if (!Arrays.equals(ExceptionalJordanPairs.jordan(sharp(x), x), scale(unitA(), Nx))) f3++;
            if (!tform(sharp(x), ExceptionalJordanPairs.jordan(b, x)).equals(Session69CausalJordanPaths.trace(b).multiply(Nx))) f4++;
            Rational[] dx = sub(ExceptionalJordanPairs.jordan(b, ExceptionalJordanPairs.jordan(c, x)), ExceptionalJordanPairs.jordan(c, ExceptionalJordanPairs.jordan(b, x)));
            if (tform(sharp(x), dx).signum() != 0) f5++;
            if (Ns.signum() != 0) { Rational[] sinv = scale(sharp(s), Rational.ONE.divide(Ns)); if (!Arrays.equals(Session69CausalJordanPaths.quadraticRep(s, Session69CausalJordanPaths.quadraticRep(sinv, x)), x)) f6++; } }
        t.row(3053, n, f1, f2, f3, f4, f5, f6); return t.matrix();
    }

    // ------------------------------------------------------------------ T3055-T3057: reverse construction, tripotent order, frame automorphisms
    /** Octonion sign automorphisms: diag(1, eps_1..eps_7) preserving the native multiplication table; returns the list of sign vectors. */
    public static List<int[]> octonionSignAutomorphisms() {
        List<int[]> out = new ArrayList<>();
        for (int mask = 0; mask < 128; mask++) { int[] eps = new int[8]; eps[0] = 1; for (int i = 1; i < 8; i++) eps[i] = ((mask >> (i - 1)) & 1) == 1 ? -1 : 1; boolean ok = true;
            for (int i = 0; i < 8 && ok; i++) for (int j = 0; j < 8 && ok; j++) { RationalOctonion p = octUnit(i).multiply(octUnit(j)); for (int k = 0; k < 8; k++) { Rational c = p.coordinate(k); if (c.signum() != 0 && eps[i] * eps[j] != eps[k]) { ok = false; break; } } }
            if (ok) out.add(eps); }
        return out;
    }
    static RationalOctonion octUnit(int i) { Rational[] c = new Rational[8]; Arrays.fill(c, Rational.ZERO); c[i] = Rational.ONE; return new RationalOctonion(c); }
    static long realTripleDefects(JordanPairStructure p, Rational[][] gp, Rational[][] gm) {
        long bad = 0;
        for (int sg : new int[]{1, -1}) { int n = p.dimension(sg), m = p.dimension(-sg); Rational[][] G = sg > 0 ? gp : gm, H = sg > 0 ? gm : gp;
            for (int i = 0; i < n; i++) for (int j = 0; j < m; j++) for (int l = 0; l < n; l++) {
                Rational[] lhs = JordanPairStructure.mulVec(G, p.basisTriple(sg, i, j, l)); Rational[] rhs = new Rational[n]; Arrays.fill(rhs, Rational.ZERO);
                for (int a = 0; a < n; a++) { if (G[a][i].signum() == 0) continue; for (int b = 0; b < m; b++) { if (H[b][j].signum() == 0) continue; for (int c = 0; c < n; c++) { if (G[c][l].signum() == 0) continue; JordanPairStructure.axpy(rhs, G[a][i].multiply(H[b][j]).multiply(G[c][l]), p.basisTriple(sg, a, b, c)); } } }
                if (!Arrays.equals(lhs, rhs)) bad++; } }
        return bad;
    }
    public static Rational[][] albertPermutation(int[] sigma) {
        Rational[][] m = new Rational[27][27];
        for (int j = 0; j < 27; j++) { Rational[] e = zeros27(); e[j] = Rational.ONE; RationalOctonion[][] x = ExceptionalJordanPairs.albertMatrix(e), y = new RationalOctonion[3][3];
            for (int r = 0; r < 3; r++) for (int c = 0; c < 3; c++) y[sigma[r]][sigma[c]] = x[r][c]; Rational[] o = ExceptionalJordanPairs.albertCoordinates(y); for (int i = 0; i < 27; i++) m[i][j] = o[i]; }
        return m;
    }
    /**
     * T3055-T3057 ({@code ejp-tripotent-order-70}). Rows:
     * 3055: [round-trip failures pair -> hermitian triple -> pair (matrix control 2x3, bi-Cayley, Albert) on basis triples (3 entries)]
     * 3056: [#tripotents among the 15 nonempty sums of {(u,0),(u*,0),(0,u),(0,u*)}, #minimal (Peirce-1 dim 1), #maximal (no tripotent above), #strict order relations, max frame size (rank)]
     * 3057: [Albert cyclic permutation: Jordan-automorphism defects on basis pairs, maps E00->E11->E22->E00 flag; #octonion sign automorphisms with eps_1 = -1;
     *        bi-Cayley slot swap triple defects, sign automorphism triple defects, orbit size of (u,0) under the group generated]
     */
    public static RationalMatrix tripotentOrder(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("tripotent", () -> {
            Session69Certificates.Table t = new Session69Certificates.Table();
            // reverse construction: herm(x, y, z) = {x, kappa y, z}; the reconstructed pair product is {x, w, z} = herm(x, kappa^-1 w, z)
            JordanPairStructure[] ps = {ExceptionalJordanPairs.matrixPair(2, 3), ExceptionalJordanPairs.biCayleyPair(), ExceptionalJordanPairs.albertPair()}; long[] rt = new long[3];
            for (int q = 0; q < 3; q++) { JordanPairStructure p = ps[q]; int n = p.dimension(-1), m = p.dimension(1); long bad = 0;
                if (!p.hasKappa()) { rt[q] = -1; continue; }
                for (int i = 0; i < n; i++) for (int j = 0; j < m; j++) for (int l = 0; l < n; l++) { RationalComplex[] w = Qi.unit(m, j); RationalComplex[] yv = p.kappa(1, w); // kappa_+: V+ -> V-; herm uses kappa_-: V- -> V+
                    RationalComplex[] back = p.herm(Qi.unit(n, i), yv, Qi.unit(n, l)); RationalComplex[] direct = p.triple(-1, Qi.unit(n, i), w, Qi.unit(n, l));
                    if (!Qi.equal(back, direct)) bad++; if (!Qi.equal(p.kappa(-1, p.kappa(1, w)), w)) bad++; }
                rt[q] = bad; }
            t.row(3055, rt[0], rt[1], rt[2]);
            JordanPairStructure b = ExceptionalJordanPairs.biCayleyPair(); mathematics.numbers.Bioctonion Z = mathematics.numbers.Bioctonion.ZERO;
            RationalComplex[][] gen = {ExceptionalJordanPairs.column(ExceptionalJordanPairs.halfIdempotent(1, 1), Z), ExceptionalJordanPairs.column(ExceptionalJordanPairs.halfIdempotent(1, -1), Z),
                    ExceptionalJordanPairs.column(Z, ExceptionalJordanPairs.halfIdempotent(1, 1)), ExceptionalJordanPairs.column(Z, ExceptionalJordanPairs.halfIdempotent(1, -1))};
            List<RationalComplex[]> trip = new ArrayList<>(); List<Integer> masks = new ArrayList<>();
            for (int mask = 1; mask < 16; mask++) { RationalComplex[] e = Qi.zeros(N); for (int i = 0; i < 4; i++) if (((mask >> i) & 1) == 1) e = Qi.add(e, gen[i]); if (JordanTripleAnalysis.isTripotent(b, e)) { trip.add(e); masks.add(mask); } }
            int minimal = 0, rel = 0; boolean[] hasAbove = new boolean[trip.size()];
            for (int i = 0; i < trip.size(); i++) { if (JordanTripleAnalysis.peirce(b, trip.get(i)).dim1 == 1) minimal++;
                for (int j = 0; j < trip.size(); j++) if (i != j) { RationalComplex[] d = Qi.sub(trip.get(j), trip.get(i)); if (JordanTripleAnalysis.isTripotent(b, d) && JordanTripleAnalysis.orthogonal(b, trip.get(i), d)) { rel++; hasAbove[i] = true; } } }
            int maximal = 0; for (boolean h : hasAbove) if (!h) maximal++;
            int rank = 0; for (int i = 0; i < 4; i++) for (int j = i + 1; j < 4; j++) if (JordanTripleAnalysis.orthogonal(b, gen[i], gen[j])) rank = 2; if (rank == 0) rank = 1;
            t.row(3056, trip.size(), minimal, maximal, rel, rank);
            // frame automorphisms
            Rational[][] S = albertPermutation(new int[]{1, 2, 0}); long jd = 0;
            for (int i = 0; i < 27; i++) for (int j = i; j < 27; j++) { Rational[] ei = zeros27(), ej = zeros27(); ei[i] = Rational.ONE; ej[j] = Rational.ONE;
                if (!Arrays.equals(JordanPairStructure.mulVec(S, ExceptionalJordanPairs.jordan(ei, ej)), ExceptionalJordanPairs.jordan(col(S, i), col(S, j)))) jd++; }
            boolean cyc = col(S, 0)[1].equals(Rational.ONE) && col(S, 1)[2].equals(Rational.ONE) && col(S, 2)[0].equals(Rational.ONE);
            List<int[]> sa = octonionSignAutomorphisms(); int[] eps = null; int withE1 = 0; for (int[] e : sa) if (e[1] == -1) { withE1++; if (eps == null) eps = e; }
            Rational[][] swap = new Rational[N][N], sg = new Rational[N][N]; for (Rational[] r : swap) Arrays.fill(r, Rational.ZERO); for (Rational[] r : sg) Arrays.fill(r, Rational.ZERO);
            for (int a = 0; a < 8; a++) { swap[a][8 + a] = Rational.ONE; swap[8 + a][a] = Rational.ONE; if (eps != null) { sg[a][a] = Rational.of(eps[a]); sg[8 + a][8 + a] = Rational.of(eps[a]); } }
            long sd = realTripleDefects(b, swap, swap), gd = eps == null ? -1 : realTripleDefects(b, sg, sg);
            Set<String> orbit = new HashSet<>(); Deque<RationalComplex[]> st = new ArrayDeque<>(); st.push(gen[0]); orbit.add(Arrays.toString(gen[0]));
            while (!st.isEmpty()) { RationalComplex[] x = st.pop(); for (Rational[][] g : new Rational[][][]{swap, sg}) { RationalComplex[] y = Qi.apply(Qi.fromRational(g), x); if (orbit.add(Arrays.toString(y))) st.push(y); } }
            t.row(3057, jd, cyc, withE1, sd, gd, orbit.size());
            return t.matrix();
        });
    }
    static Rational[] col(Rational[][] m, int j) { Rational[] o = new Rational[m.length]; for (int i = 0; i < m.length; i++) o[i] = m[i][j]; return o; }
}
