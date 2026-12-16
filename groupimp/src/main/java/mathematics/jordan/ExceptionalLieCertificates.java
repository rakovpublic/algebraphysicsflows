package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.io.Serializable;
import java.util.*;

/**
 * Session 69 Blocks C-E (T2859, T2873-T2875, T2896-T2908): inner structure algebras, Tits-Kantor-Koecher (TKK) algebras, Killing forms, rank
 * bounds, the f4 derivation algebra of the Albert algebra, and compact real forms, all computed from the native Jordan-pair tensors.
 * Type identifications are certificates of the form: Killing form nondegenerate (semisimple, Cartan) + exact dimension + exact rank
 * upper bound + enumeration of all semisimple types with that dimension and rank bound (from native root systems) + representation
 * discriminators where several types share the dimension. Nothing here copies a dimension from the literature.
 */
public final class ExceptionalLieCertificates {
    private ExceptionalLieCertificates() {}

    /** inn(V) with a basis made of generators delta(e_i,f_j) themselves (sparse), plus the echelon for coordinates. */
    public static final class Inner implements Serializable {
        private static final long serialVersionUID = 1L;
        public final JordanPairStructure pair; public final List<Rational[]> basis; public final List<int[]> generators;
        public final RationalEchelon echelon; final Rational[][] rowsToBasis;
        Inner(JordanPairStructure v) {
            pair = v; basis = new ArrayList<>(); generators = new ArrayList<>(); echelon = new RationalEchelon(v.innerDerivationLength());
            int nP = v.dimension(1), nM = v.dimension(-1);
            for (int i = 0; i < nP; i++) for (int j = 0; j < nM; j++) { Rational[] d = v.innerDerivationVector(i, j); if (echelon.add(d)) { basis.add(d); generators.add(new int[]{i, j}); } }
            Rational[][] bp = new Rational[basis.size()][]; for (int t = 0; t < basis.size(); t++) bp[t] = echelon.coordinates(RationalEchelon.sparse(basis.get(t)));
            rowsToBasis = ExactLieAlgebra.invert(bp);
        }
        public int dimension() { return basis.size(); }
        public int[] blocks() { return new int[]{pair.dimension(1), pair.dimension(-1)}; }
        /** Coordinates of an operator (in the span) with respect to {@link #basis}. */
        public Rational[] coordinates(Rational[] op) {
            Rational[] r = echelon.coordinates(RationalEchelon.sparse(op)); int m = basis.size(); Rational[] c = ExactLieAlgebra.zeros(m);
            for (int k = 0; k < m; k++) if (r[k].signum() != 0) for (int t = 0; t < m; t++) if (rowsToBasis[k][t].signum() != 0) c[t] = c[t].add(r[k].multiply(rowsToBasis[k][t]));
            return c;
        }
        public Rational[] operator(Rational[] coords) { Rational[] o = ExactLieAlgebra.zeros(pair.innerDerivationLength()); for (int t = 0; t < coords.length; t++) if (coords[t].signum() != 0) JordanPairStructure.axpy(o, coords[t], basis.get(t)); return o; }
        public ExactLieAlgebra algebra() { return ExactLieAlgebra.ofOperators("inn(" + pair.name + ")", basis, blocks()); }
        /** The grading element (1 on V+, -1 on V-), if it is inner. */
        public boolean containsGradingElement() { return echelon.contains(RationalEchelon.sparse(gradingOperator(pair))); }
    }
    public static Inner inner(JordanPairStructure v) { return new Inner(v); }
    public static Rational[] gradingOperator(JordanPairStructure v) {
        int nP = v.dimension(1), nM = v.dimension(-1); Rational[][] p = JordanPairStructure.id(nP), m = JordanPairStructure.id(nM);
        for (int i = 0; i < nM; i++) m[i][i] = Rational.of(-1);
        return v.fromBlocks(p, m);
    }

    /** The TKK algebra V- (+) inn(V) (+) V+ with [x+,y-] = delta(x,y), [X,x+] = X+ x, [X,y-] = X- y (T2896). Basis order: V-, inn, V+. */
    public static final class TKK implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Inner inner; public final ExactLieAlgebra innAlgebra, algebra; public final int nP, nM, d;
        TKK(JordanPairStructure v) {
            inner = new Inner(v); innAlgebra = inner.algebra(); nP = v.dimension(1); nM = v.dimension(-1); d = inner.dimension();
            int n = nM + d + nP; Rational[][][] c = new Rational[n][n][];
            for (Rational[][] r : c) for (int j = 0; j < n; j++) r[j] = ExactLieAlgebra.zeros(n);
            for (int p = 0; p < d; p++) {
                for (int q = 0; q < d; q++) { Rational[] b = innAlgebra.bracket(p, q); for (int t = 0; t < d; t++) c[nM + p][nM + q][nM + t] = b[t]; }
                Rational[][] xp = v.plusBlock(inner.basis.get(p)), xm = v.minusBlock(inner.basis.get(p));
                for (int i = 0; i < nP; i++) for (int k = 0; k < nP; k++) { c[nM + p][nM + d + i][nM + d + k] = xp[k][i]; c[nM + d + i][nM + p][nM + d + k] = xp[k][i].negate(); }
                for (int j = 0; j < nM; j++) for (int k = 0; k < nM; k++) { c[nM + p][j][k] = xm[k][j]; c[j][nM + p][k] = xm[k][j].negate(); }
            }
            for (int i = 0; i < nP; i++) for (int j = 0; j < nM; j++) {
                Rational[] co = inner.coordinates(v.innerDerivationVector(i, j));
                for (int t = 0; t < d; t++) { c[nM + d + i][j][nM + t] = co[t]; c[j][nM + d + i][nM + t] = co[t].negate(); }
            }
            algebra = new ExactLieAlgebra("TKK(" + v.name + ")", n, c);
        }
        public int dimension() { return nM + d + nP; }
        /** TKK coordinates of the grading element (in the inn slot). */
        public Rational[] gradingElement() { Rational[] o = ExactLieAlgebra.zeros(dimension()); Rational[] g = inner.coordinates(gradingOperator(inner.pair)); for (int t = 0; t < d; t++) o[nM + t] = g[t]; return o; }
        /** Exact check that ad(E) is -1 on V-, 0 on inn, +1 on V+. */
        public boolean gradingEigenvalues() {
            Rational[][] ad = algebra.ad(gradingElement()); int n = dimension();
            for (int b = 0; b < n; b++) { Rational ev = b < nM ? Rational.of(-1) : (b < nM + d ? Rational.ZERO : Rational.ONE);
                for (int k = 0; k < n; k++) { Rational want = k == b ? ev : Rational.ZERO; if (!ad[k][b].equals(want)) return false; } }
            return true;
        }
        /**
         * The grade-reversing involution theta(a, X, b) = (s kappa b, kappa X kappa, s kappa a) written as the rational matrix Theta with
         * theta(u) = Theta conj(u) (T2900). Theta is checked to be an involutive automorphism of the rational structure constants.
         */
        public Rational[][] theta(int s) {
            int n = dimension(); Rational[][] t = new Rational[n][n]; for (Rational[] r : t) Arrays.fill(r, Rational.ZERO);
            JordanPairStructure v = inner.pair; Rational[][] kp = v.kappaMatrix(1), km = v.kappaMatrix(-1); Rational S = Rational.of(s);
            for (int i = 0; i < nP; i++) for (int j = 0; j < nM; j++) if (kp[j][i].signum() != 0) t[j][nM + d + i] = kp[j][i].multiply(S);
            for (int j = 0; j < nM; j++) for (int i = 0; i < nP; i++) if (km[i][j].signum() != 0) t[nM + d + i][j] = km[i][j].multiply(S);
            for (int p = 0; p < d; p++) {
                Rational[][] xp = v.plusBlock(inner.basis.get(p)), xm = v.minusBlock(inner.basis.get(p));
                Rational[] img = v.fromBlocks(JordanPairStructure.mul(JordanPairStructure.mul(km, xm), kp), JordanPairStructure.mul(JordanPairStructure.mul(kp, xp), km));
                Rational[] co = inner.coordinates(img); for (int q = 0; q < d; q++) t[nM + q][nM + p] = co[q];
            }
            return t;
        }
    }
    public static TKK tkk(JordanPairStructure v) { return new TKK(v); }

    /** Theta is an automorphism of the structure constants and Theta^2 = 1. Returns number of failing basis pairs (+1 if not involutive). */
    public static long automorphismDefects(ExactLieAlgebra g, Rational[][] theta) {
        int n = g.dimension(); long bad = 0;
        if (!Arrays.deepEquals(JordanPairStructure.mul(theta, theta), JordanPairStructure.id(n))) bad++;
        Rational[][] cols = new Rational[n][]; for (int b = 0; b < n; b++) { cols[b] = new Rational[n]; for (int k = 0; k < n; k++) cols[b][k] = theta[k][b]; }
        for (int a = 0; a < n; a++) for (int b = a + 1; b < n; b++) if (!Arrays.equals(JordanPairStructure.mulVec(theta, g.bracket(a, b)), g.bracket(cols[a], cols[b]))) bad++;
        return bad;
    }
    /**
     * Compactness of the real form fixed by theta(u) = Theta conj(u): the real form is E+ (+) i E- with E+- the +-1 eigenspaces of Theta,
     * and the given invariant symmetric form B restricts to B|E+ (+) (-B|E-). Returns {dim E+, dim E-, B|E+ negative definite, B|E- positive definite}.
     */
    public static int[] compactness(Rational[][] form, Rational[][] theta) {
        int n = theta.length; List<Rational[]> ep = eigen(theta, Rational.ONE), em = eigen(theta, Rational.of(-1));
        Rational[][] gp = restrict(form, ep, Rational.of(-1)), gm = restrict(form, em, Rational.ONE);
        return new int[]{ep.size(), em.size(), ep.isEmpty() || RationalEchelon.positiveDefinite(gp) ? 1 : 0, em.isEmpty() || RationalEchelon.positiveDefinite(gm) ? 1 : 0};
    }
    static List<Rational[]> eigen(Rational[][] t, Rational ev) {
        int n = t.length; List<Rational[]> eq = new ArrayList<>(); for (int i = 0; i < n; i++) { Rational[] r = t[i].clone(); r[i] = r[i].subtract(ev); eq.add(r); }
        return RationalEchelon.nullspace(eq, n);
    }
    static Rational[][] restrict(Rational[][] form, List<Rational[]> basis, Rational sign) {
        int m = basis.size(); Rational[][] g = new Rational[m][m];
        for (int a = 0; a < m; a++) { Rational[] fa = JordanPairStructure.mulVec(form, basis.get(a)); for (int b = 0; b < m; b++) { Rational s = Rational.ZERO; for (int k = 0; k < fa.length; k++) if (fa[k].signum() != 0 && basis.get(b)[k].signum() != 0) s = s.add(fa[k].multiply(basis.get(b)[k])); g[b][a] = s.multiply(sign); } }
        return g;
    }
    /** Trace form tr(XY) on V+ (+) V- for the inner algebra (invariant, nondegenerate on the compact reductive algebra). */
    public static Rational[][] innTraceForm(Inner inn) {
        int m = inn.dimension(); Rational[][] g = new Rational[m][m]; int[] bl = inn.blocks();
        for (int a = 0; a < m; a++) for (int b = a; b < m; b++) { Rational s = traceProduct(inn.basis.get(a), inn.basis.get(b), bl); g[a][b] = g[b][a] = s; }
        return g;
    }
    static Rational traceProduct(Rational[] x, Rational[] y, int[] blocks) {
        Rational s = Rational.ZERO; int off = 0;
        for (int b : blocks) { for (int i = 0; i < b; i++) for (int k = 0; k < b; k++) { Rational a = x[off + i * b + k]; if (a.signum() == 0) continue; Rational c = y[off + k * b + i]; if (c.signum() != 0) s = s.add(a.multiply(c)); } off += b * b; }
        return s;
    }
    /** Theta restricted to inn: X -> kappa X kappa, in inner coordinates. */
    public static Rational[][] innTheta(Inner inn) {
        JordanPairStructure v = inn.pair; int d = inn.dimension(); Rational[][] kp = v.kappaMatrix(1), km = v.kappaMatrix(-1); Rational[][] t = new Rational[d][d];
        for (int p = 0; p < d; p++) { Rational[][] xp = v.plusBlock(inn.basis.get(p)), xm = v.minusBlock(inn.basis.get(p));
            Rational[] img = v.fromBlocks(JordanPairStructure.mul(JordanPairStructure.mul(km, xm), kp), JordanPairStructure.mul(JordanPairStructure.mul(kp, xp), km));
            Rational[] co = inn.coordinates(img); for (int q = 0; q < d; q++) t[q][p] = co[q]; }
        return t;
    }

    /** Summary of a Lie type certificate. */
    public static final class TypeCertificate implements Serializable {
        private static final long serialVersionUID = 1L;
        public final int dimension, killingRank, rankBound, centreDimension, derivedDimension; public final long jacobiTriples, jacobiFailures; public final List<String> candidates;
        TypeCertificate(int dim, int kr, int rb, int cd, int dd, long jt, long jf, List<String> cand) { dimension = dim; killingRank = kr; rankBound = rb; centreDimension = cd; derivedDimension = dd; jacobiTriples = jt; jacobiFailures = jf; candidates = Collections.unmodifiableList(new ArrayList<>(cand)); }
    }
    /** Semisimple certificate: Jacobi, Killing nondegenerate, rank bound from ad(x) nullity, candidate types. */
    public static TypeCertificate semisimpleCertificate(ExactLieAlgebra g, boolean jacobi) {
        long[] j = jacobi ? g.jacobi() : new long[]{0, 0};
        int kr = g.killingRank(), rb = g.adNullity(ExactLieAlgebra.testElement(g.dimension(), 69));
        List<String> cand = kr == g.dimension() ? ExactLieAlgebra.semisimpleTypes(g.dimension(), rb) : Collections.emptyList();
        return new TypeCertificate(g.dimension(), kr, rb, g.dimension() - kr == 0 ? 0 : g.centre().size(), g.derived().rank(), j[0], j[1], cand);
    }
    /** Reductive certificate: centre, derived algebra (as subalgebra) and its semisimple certificate. */
    public static TypeCertificate reductiveCertificate(ExactLieAlgebra g) {
        List<Rational[]> z = g.centre(); RationalEchelon der = g.derived(); List<Rational[]> db = new ArrayList<>(); for (int k = 0; k < der.rank(); k++) db.add(der.denseRow(k));
        ExactLieAlgebra dg = g.subalgebra("[" + g.name + "," + g.name + "]", db);
        TypeCertificate s = semisimpleCertificate(dg, false);
        long[] j = g.jacobi();
        return new TypeCertificate(g.dimension(), s.killingRank, s.rankBound, z.size(), der.rank(), j[0], j[1], s.candidates);
    }

    // ---------- f4 = Der(Albert) ----------
    /** Inner derivations [L_a, L_b] of the real rational Albert algebra (independent subset, 27x27 flattened). */
    public static List<Rational[]> albertInnerDerivations() {
        Rational[][][] c = ExceptionalJordanPairs.albertConstants();
        Rational[][] L[] = new Rational[27][][];
        for (int a = 0; a < 27; a++) { L[a] = new Rational[27][27]; for (int j = 0; j < 27; j++) for (int i = 0; i < 27; i++) L[a][i][j] = c[a][j][i]; }
        RationalEchelon e = new RationalEchelon(729); List<Rational[]> basis = new ArrayList<>();
        for (int a = 0; a < 27; a++) for (int b = a + 1; b < 27; b++) {
            Rational[][] m = JordanPairStructure.mul(L[a], L[b]), n = JordanPairStructure.mul(L[b], L[a]); Rational[] f = new Rational[729];
            for (int i = 0; i < 27; i++) for (int j = 0; j < 27; j++) f[i * 27 + j] = m[i][j].subtract(n[i][j]);
            if (e.add(f)) basis.add(f);
        }
        return basis;
    }
    /** Number of (operator, basis pair) failures of D(xy) = (Dx)y + x(Dy) on all basis pairs. */
    public static long albertDerivationDefects(List<Rational[]> ops) {
        long bad = 0; Rational[][][] c = ExceptionalJordanPairs.albertConstants();
        for (Rational[] f : ops) { Rational[][] D = new Rational[27][27]; for (int i = 0; i < 27; i++) for (int j = 0; j < 27; j++) D[i][j] = f[i * 27 + j];
            for (int i = 0; i < 27; i++) for (int j = i; j < 27; j++) {
                Rational[] lhs = JordanPairStructure.mulVec(D, c[i][j]);
                Rational[] rhs = ExactLieAlgebra.zeros(27);
                for (int k = 0; k < 27; k++) { if (D[k][i].signum() != 0) JordanPairStructure.axpy(rhs, D[k][i], c[k][j]); if (D[k][j].signum() != 0) JordanPairStructure.axpy(rhs, D[k][j], c[i][k]); }
                if (!Arrays.equals(lhs, rhs)) bad++;
            } }
        return bad;
    }
    /**
     * Exact upper bound on dim Der(Albert) (T2859): nullity mod p of 760 pseudo-random combinations of the 10206 derivation equations.
     * nullity_Q <= nullity_Fp(all equations) <= nullity_Fp(combinations). Together with the 52 explicit inner derivations this pins dim Der = 52
     * when the returned bound is 52.
     */
    public static int albertDerivationUpperBound() {
        Rational[][][] c = ExceptionalJordanPairs.albertConstants();
        List<long[]> eqs = new ArrayList<>();
        // unknown D[p][q] at index p*27+q; equation (i<=j, k): sum_m c[i][j]_m D[k][m] - sum_p c[p][j]_k D[p][i] - sum_p c[i][p]_k D[p][j] = 0
        List<long[]> rows = new ArrayList<>();
        for (int i = 0; i < 27; i++) for (int j = i; j < 27; j++) for (int k = 0; k < 27; k++) {
            long[] r = new long[729];
            for (int m = 0; m < 27; m++) if (c[i][j][m].signum() != 0) r[k * 27 + m] = Math.floorMod(r[k * 27 + m] + ModPrimeRank.reduce(c[i][j][m]), ModPrimeRank.P);
            for (int p = 0; p < 27; p++) {
                if (c[p][j][k].signum() != 0) r[p * 27 + i] = Math.floorMod(r[p * 27 + i] - ModPrimeRank.reduce(c[p][j][k]), ModPrimeRank.P);
                if (c[i][p][k].signum() != 0) r[p * 27 + j] = Math.floorMod(r[p * 27 + j] - ModPrimeRank.reduce(c[i][p][k]), ModPrimeRank.P);
            }
            rows.add(r);
        }
        int combos = 760;
        for (int t = 0; t < combos; t++) {
            long[] co = ModPrimeRank.randomCoefficients(rows.size(), 2894L + 31L * t); long[] r = new long[729];
            for (int q = 0; q < rows.size(); q++) { long a = co[q]; if (a == 0) continue; long[] row = rows.get(q); for (int u = 0; u < 729; u++) if (row[u] != 0) r[u] = (r[u] + a * row[u]) % ModPrimeRank.P; }
            eqs.add(r);
        }
        return 729 - ModPrimeRank.rank(eqs, 729);
    }
    /** Commutant dimension bound mod p for a list of square rational operators of size n (upper bound on the Q-commutant). */
    public static int commutantUpperBound(List<Rational[][]> ops, int n) {
        List<long[]> eqs = new ArrayList<>();
        for (Rational[][] x : ops) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) {
            long[] r = new long[n * n]; // ([X,C])_{ij} = sum_k X_ik C_kj - C_ik X_kj
            for (int k = 0; k < n; k++) { if (x[i][k].signum() != 0) r[k * n + j] = Math.floorMod(r[k * n + j] + ModPrimeRank.reduce(x[i][k]), ModPrimeRank.P); if (x[k][j].signum() != 0) r[i * n + k] = Math.floorMod(r[i * n + k] - ModPrimeRank.reduce(x[k][j]), ModPrimeRank.P); }
            eqs.add(r);
        }
        return n * n - ModPrimeRank.rank(eqs, n * n);
    }
    /** Dense square operator from a flattened block (offset, size). */
    public static Rational[][] block(Rational[] f, int off, int b) { Rational[][] m = new Rational[b][b]; for (int i = 0; i < b; i++) for (int j = 0; j < b; j++) m[i][j] = f[off + i * b + j]; return m; }
    /** Linear combination of operators with test coefficients. */
    public static Rational[] combination(List<Rational[]> ops, long seed) { Rational[] x = ExactLieAlgebra.testElement(ops.size(), seed); Rational[] o = ExactLieAlgebra.zeros(ops.get(0).length); for (int t = 0; t < ops.size(); t++) if (x[t].signum() != 0) JordanPairStructure.axpy(o, x[t], ops.get(t)); return o; }
    public static void require(boolean b, String m) { if (!b) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE, m); }
    public static int rank(Rational[][] m) { return new RationalMatrix(m).rank(); }
}
