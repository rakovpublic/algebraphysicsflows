package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 71 exact real-Lie-algebra toolkit for algebras of complex n x n matrices (real span of a list of generators).
 * Coordinates are computed from an invertible pivot minor of the realified basis, so structure constants, centres, normalisers,
 * derived algebras, generic ranks and trace-form inertia are exact rational computations in the d-dimensional coordinate space.
 * Every routine is a finite exact computation; interpretation (status labels) is left to the callers.
 */
public final class Session71Lie {
    private Session71Lie() {}

    /** A real Lie algebra of complex n x n matrices with a fixed real basis. */
    public static final class Alg {
        public final int n; public final List<RationalComplex[][]> b = new ArrayList<>();
        final int[] piv; final RationalMatrix inv; private Rational[][][] C;
        public Alg(List<RationalComplex[][]> gens) {
            if (gens.isEmpty()) throw MathFailure.invalid("Empty generator list");
            n = gens.get(0).length; RationalEchelon e = new RationalEchelon(2 * n * n);
            for (RationalComplex[][] g : gens) if (e.add(flat(g))) b.add(g);
            List<Integer> p = e.pivots(); piv = new int[p.size()]; for (int i = 0; i < piv.length; i++) piv[i] = p.get(i);
            int d = b.size(); Rational[][] m = new Rational[d][d];
            for (int r = 0; r < d; r++) { Rational[] f = flat(b.get(r)); for (int c = 0; c < d; c++) m[r][c] = f[piv[c]]; }
            inv = d == 0 ? null : new RationalMatrix(m).inverse();
        }
        public int dim() { return b.size(); }
        /** Real coordinates of x (assumed in the span; use {@link #contains} to check). */
        public Rational[] coords(RationalComplex[][] x) { Rational[] f = flat(x); return coordsFromPivots(f); }
        Rational[] coordsFromPivots(Rational[] f) { int d = dim(); Rational[] c = new Rational[d];
            for (int j = 0; j < d; j++) { Rational s = Rational.ZERO; for (int k = 0; k < d; k++) { Rational v = f[piv[k]]; if (v.signum() != 0) s = s.add(v.multiply(inv.get(k, j))); } c[j] = s; } return c; }
        public RationalComplex[][] elem(Rational[] c) { RationalComplex[][] s = Qi.zero(n, n); for (int m = 0; m < c.length; m++) if (c[m].signum() != 0) s = Qi.add(s, Qi.scale(b.get(m), c[m])); return s; }
        public boolean contains(RationalComplex[][] x) { return Qi.equal(elem(coords(x)), x); }
        public boolean containsAll(List<RationalComplex[][]> xs) { for (RationalComplex[][] x : xs) if (!contains(x)) return false; return true; }
        /** Structure constants C[m][l] = coords([b_m, b_l]) (only the pivot entries of each commutator are formed). */
        public synchronized Rational[][][] struct() {
            if (C != null) return C; int d = dim(); C = new Rational[d][d][];
            for (int m = 0; m < d; m++) for (int l = 0; l < d; l++) {
                if (l < m) { C[m][l] = negate(C[l][m]); continue; }
                Rational[] f = new Rational[2 * n * n]; Arrays.fill(f, Rational.ZERO);
                for (int k = 0; k < d; k++) { int pos = piv[k]; boolean im = pos >= n * n; int q = im ? pos - n * n : pos; int i = q / n, j = q % n; RationalComplex z = Qi.ZERO;
                    for (int t = 0; t < n; t++) { RationalComplex a1 = b.get(m)[i][t], b1 = b.get(l)[t][j], a2 = b.get(l)[i][t], b2 = b.get(m)[t][j];
                        if (!Qi.isZero(a1) && !Qi.isZero(b1)) z = z.add(a1.multiply(b1)); if (!Qi.isZero(a2) && !Qi.isZero(b2)) z = z.subtract(a2.multiply(b2)); }
                    f[pos] = im ? z.imaginary : z.real; }
                C[m][l] = coordsFromPivots(f); }
            return C;
        }
        public List<RationalComplex[][]> elems(List<Rational[]> cs) { List<RationalComplex[][]> o = new ArrayList<>(); for (Rational[] c : cs) o.add(elem(c)); return o; }
        /** Coordinates of the centre. */
        public List<Rational[]> centre() { int d = dim(); Rational[][][] c = struct(); List<Rational[]> rows = new ArrayList<>();
            for (int l = 0; l < d; l++) for (int k = 0; k < d; k++) { Rational[] r = new Rational[d]; boolean any = false; for (int m = 0; m < d; m++) { r[m] = c[m][l][k]; any |= r[m].signum() != 0; } if (any) rows.add(r); }
            return RationalEchelon.nullspace(rows, d); }
        /** Coordinates of a basis of the derived algebra. */
        public List<Rational[]> derived() { int d = dim(); Rational[][][] c = struct(); RationalEchelon e = new RationalEchelon(d); List<Rational[]> o = new ArrayList<>();
            for (int m = 0; m < d; m++) for (int l = m + 1; l < d; l++) if (e.add(c[m][l])) o.add(c[m][l]); return o; }
        /** ad_x in coordinates: row l = coords([x, b_l]). */
        public Rational[][] ad(Rational[] x) { int d = dim(); Rational[][][] c = struct(); Rational[][] a = new Rational[d][d];
            for (int l = 0; l < d; l++) for (int k = 0; k < d; k++) { Rational s = Rational.ZERO; for (int m = 0; m < d; m++) if (x[m].signum() != 0 && c[m][l][k].signum() != 0) s = s.add(x[m].multiply(c[m][l][k])); a[l][k] = s; } return a; }
        /** Rank = min over several pseudo-random elements of dim of the centraliser (an upper bound that is exact for regular elements). */
        public int genericRank() { int d = dim(); int best = d; long[] seeds = {7, 13, 101};
            for (long sd : seeds) { Rational[] x = new Rational[d]; long s = sd; for (int m = 0; m < d; m++) { s = s * 6364136223846793005L + 1442695040888963407L; x[m] = Rational.of((int) ((s >>> 35) % 19) - 9); }
                Rational[][] a = ad(x); List<Rational[]> rows = new ArrayList<>(); for (int k = 0; k < d; k++) { Rational[] r = new Rational[d]; for (int l = 0; l < d; l++) r[l] = a[l][k]; rows.add(r); }
                best = Math.min(best, RationalEchelon.nullspace(rows, d).size()); }
            return best; }
        /** Normaliser in this algebra of the subspace spanned by the coordinate vectors s. */
        public List<Rational[]> normaliser(List<Rational[]> s) { int d = dim(); Rational[][][] c = struct(); List<Rational[]> ann = RationalEchelon.nullspace(s, d); List<Rational[]> rows = new ArrayList<>();
            for (Rational[] sj : s) { Rational[][] w = new Rational[d][d]; for (int m = 0; m < d; m++) for (int k = 0; k < d; k++) { Rational t = Rational.ZERO; for (int l = 0; l < d; l++) if (sj[l].signum() != 0 && c[m][l][k].signum() != 0) t = t.add(sj[l].multiply(c[m][l][k])); w[m][k] = t; }
                for (Rational[] phi : ann) { Rational[] r = new Rational[d]; boolean any = false; for (int m = 0; m < d; m++) { Rational t = Rational.ZERO; for (int k = 0; k < d; k++) if (phi[k].signum() != 0 && w[m][k].signum() != 0) t = t.add(phi[k].multiply(w[m][k])); r[m] = t; any |= t.signum() != 0; } if (any) rows.add(r); } }
            return RationalEchelon.nullspace(rows, d); }
        /** Gram matrix of the real trace form Re tr(XY). */
        public Rational[][] traceForm() { int d = dim(); Rational[][] g = new Rational[d][d];
            for (int a = 0; a < d; a++) for (int c = a; c < d; c++) { g[a][c] = Qi.trace(Qi.mul(b.get(a), b.get(c))).real; g[c][a] = g[a][c]; } return g; }
    }

    // ------------------------------------------------------------------ helpers
    /** Realified flattening: entry (i,j) real part at i*n+j, imaginary part at n*n + i*n + j. */
    public static Rational[] flat(RationalComplex[][] m) { int n = m.length, c = m[0].length; Rational[] o = new Rational[2 * n * c]; for (int i = 0; i < n; i++) for (int j = 0; j < c; j++) { o[i * c + j] = m[i][j].real; o[n * c + i * c + j] = m[i][j].imaginary; } return o; }
    static Rational[] negate(Rational[] v) { Rational[] o = new Rational[v.length]; for (int i = 0; i < v.length; i++) o[i] = v[i].negate(); return o; }
    public interface VectorMap { RationalComplex[] apply(RationalComplex[][] a); }
    /** Real coefficient vectors c (relative to basis) with f(sum c_m basis_m) = 0, f complex-valued and real-linear. */
    public static List<Rational[]> realKernel(List<RationalComplex[][]> basis, VectorMap f) {
        RationalEchelon equations = new RationalEchelon(basis.size());
        addRealKernelEquations(equations, basis, f);
        return equations.nullspace();
    }
    static void addRealKernelEquations(RationalEchelon equations, List<RationalComplex[][]> basis, VectorMap f) {
        int d = basis.size();
        if (equations.rank() == d) return;
        List<RationalComplex[]> vals = new ArrayList<>();
        for (RationalComplex[][] a : basis) vals.add(f.apply(a));
        Rational[] re = new Rational[d], im = new Rational[d];
        for (int i = 0; i < vals.get(0).length && equations.rank() != d; i++) {
            boolean nonzeroRe = false, nonzeroIm = false;
            for (int m = 0; m < d; m++) {
                RationalComplex value = vals.get(m)[i];
                re[m] = value.real;
                im[m] = value.imaginary;
                nonzeroRe |= re[m].signum() != 0;
                nonzeroIm |= im[m].signum() != 0;
            }
            if (nonzeroRe) equations.add(re);
            if (nonzeroIm) equations.add(im);
        }
    }
    public static List<RationalComplex[][]> combine(List<RationalComplex[][]> basis, List<Rational[]> cs) { List<RationalComplex[][]> o = new ArrayList<>(); for (Rational[] c : cs) o.add(Session70ExceptionalAlgebra.combo(basis, c)); return o; }
    /** Sub-list {A in span basis : A x = 0}. */
    public static List<RationalComplex[][]> vectorStabiliser(List<RationalComplex[][]> basis, RationalComplex[] x) { return combine(basis, realKernel(basis, a -> Qi.apply(a, x))); }
    /** Sub-list {A in span basis : A x in C x}. */
    public static List<RationalComplex[][]> lineStabiliser(List<RationalComplex[][]> basis, RationalComplex[] x) {
        int p = 0; while (Qi.isZero(x[p])) p++; final int j0 = p;
        return combine(basis, realKernel(basis, a -> { RationalComplex[] ax = Qi.apply(a, x); RationalComplex[] o = new RationalComplex[x.length]; for (int i = 0; i < x.length; i++) o[i] = ax[i].multiply(x[j0]).subtract(ax[j0].multiply(x[i])); return o; }));
    }
    /** Sub-list {A in span basis : A V in V} for a complex subspace V (basis list). */
    public static List<RationalComplex[][]> subspaceStabiliser(List<RationalComplex[][]> basis, List<RationalComplex[]> V) {
        int n = V.get(0).length; List<RationalComplex[]> ann = Qi.kernel(Qi.transpose(Qi.columns(V, n))); // ann_i . v = 0 for v in V (bilinear)
        return combine(basis, realKernel(basis, a -> { RationalComplex[] o = new RationalComplex[ann.size() * V.size()]; int k = 0; for (RationalComplex[] v : V) { RationalComplex[] av = Qi.apply(a, v); for (RationalComplex[] f : ann) o[k++] = Qi.dot(f, av); } return o; }));
    }
    public static List<RationalComplex[][]> traceless(List<RationalComplex[][]> basis) { return combine(basis, realKernel(basis, a -> new RationalComplex[]{Qi.trace(a)})); }
    /** Real dimension of the intersection of the real spans. */
    public static int intersectionDim(List<RationalComplex[][]> a, List<RationalComplex[][]> b) { List<RationalComplex[][]> u = new ArrayList<>(a); u.addAll(b); return BiCayleyStandardModelChain.realRank(a) + BiCayleyStandardModelChain.realRank(b) - BiCayleyStandardModelChain.realRank(u); }
    public static boolean sameSpan(List<RationalComplex[][]> a, List<RationalComplex[][]> b) { int ra = BiCayleyStandardModelChain.realRank(a); return ra == BiCayleyStandardModelChain.realRank(b) && intersectionDim(a, b) == ra; }
    /** Complex rank of the flattened matrices. */
    public static int complexRankOps(List<RationalComplex[][]> ops) { if (ops.isEmpty()) return 0; int n = ops.get(0).length; RationalComplex[][] m = Qi.zero(ops.size(), n * n); for (int t = 0; t < ops.size(); t++) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) m[t][i * n + j] = ops.get(t)[i][j]; return Qi.rank(m); }
    /** Inertia [positive, negative, zero] of a symmetric rational matrix by exact congruence diagonalisation. */
    public static int[] inertia(Rational[][] g0) {
        int n = g0.length; Rational[][] a = new Rational[n][]; for (int i = 0; i < n; i++) a[i] = g0[i].clone(); int pos = 0, neg = 0, zero = 0; boolean[] done = new boolean[n];
        for (int step = 0; step < n; step++) {
            int p = -1; for (int i = 0; i < n; i++) if (!done[i] && a[i][i].signum() != 0) { p = i; break; }
            if (p < 0) { int pi = -1, pj = -1; outer: for (int i = 0; i < n; i++) if (!done[i]) for (int j = 0; j < n; j++) if (!done[j] && j != i && a[i][j].signum() != 0) { pi = i; pj = j; break outer; }
                if (pi < 0) { for (int i = 0; i < n; i++) if (!done[i]) { zero++; done[i] = true; } break; }
                // row/col pi += row/col pj  => a[pi][pi] becomes 2 a[pi][pj] (+ a[pj][pj] = 0)
                for (int k = 0; k < n; k++) a[pi][k] = a[pi][k].add(a[pj][k]); for (int k = 0; k < n; k++) a[k][pi] = a[k][pi].add(a[k][pj]); p = pi; }
            Rational d = a[p][p]; if (d.signum() > 0) pos++; else neg++; done[p] = true;
            for (int i = 0; i < n; i++) if (!done[i] && a[i][p].signum() != 0) { Rational f = a[i][p].divide(d); for (int k = 0; k < n; k++) if (a[p][k].signum() != 0) a[i][k] = a[i][k].subtract(f.multiply(a[p][k])); }
            for (int i = 0; i < n; i++) if (!done[i]) a[p][i] = Rational.ZERO; for (int i = 0; i < n; i++) if (!done[i]) a[i][p] = Rational.ZERO;
        }
        return new int[]{pos, neg, zero};
    }
    /** Nilpotency of a complex matrix (X^n = 0). */
    public static boolean nilpotent(RationalComplex[][] x) { RationalComplex[][] p = x; for (int i = 1; i < x.length; i++) p = Qi.mul(p, x); return Qi.isZero(p); }

    /**
     * Michel isolation certificate (sufficient condition) for the orbit of x under the compact algebra K acting by skew-hermitian operators for the hermitian gram G:
     * h = stab(x), F = real fixed space of h, T = F cap x^perp (Re G-form), and n(h) x; isolated if T is contained in the real span of n(h) x.
     * Returns [dim h, dim F, dim T, dim n(h), dim n(h) x, flag(T in n(h) x)].
     */
    public static int[] michel(Alg K, RationalComplex[] x, RationalComplex[][] G) {
        int n = x.length; List<Rational[]> hc = realKernel(K.b, a -> Qi.apply(a, x)); List<RationalComplex[][]> h = K.elems(hc);
        // F: v with A v = 0 for A in h, as a real subspace of R^{2n}
        List<Rational[]> rows = new ArrayList<>();
        for (RationalComplex[][] a : h) { Rational[][] r = Qi.realify(a); rows.addAll(Arrays.asList(r)); }
        List<Rational[]> F = rows.isEmpty() ? identityReal(2 * n) : RationalEchelon.nullspace(rows, 2 * n);
        // Re <x, v>_G as a real functional on R^{2n}
        Rational[] phi = new Rational[2 * n]; for (int i = 0; i < n; i++) { RationalComplex[] ei = Qi.unit(n, i), eii = Qi.scale(Qi.unit(n, i), Qi.I); phi[i] = JordanPairStructure.form(G, ei, x).real; phi[n + i] = JordanPairStructure.form(G, eii, x).real; }
        List<Rational[]> Tb = new ArrayList<>(); { List<Rational[]> eq = new ArrayList<>(); Rational[] r = new Rational[F.size()]; for (int a = 0; a < F.size(); a++) r[a] = Session70ExceptionalAlgebra.dot(phi, F.get(a)); eq.add(r);
            for (Rational[] c : RationalEchelon.nullspace(eq, F.size())) { Rational[] v = new Rational[2 * n]; Arrays.fill(v, Rational.ZERO); for (int a = 0; a < F.size(); a++) if (c[a].signum() != 0) v = Session70ExceptionalAlgebra.addv(v, Session70ExceptionalAlgebra.scale(F.get(a), c[a])); Tb.add(v); } }
        List<Rational[]> nc = K.normaliser(hc); List<Rational[]> tan = new ArrayList<>(); for (Rational[] c : nc) tan.add(Qi.realify(Qi.apply(K.elem(c), x)));
        int rt = RationalEchelon.rank(tan, 2 * n); List<Rational[]> both = new ArrayList<>(tan); both.addAll(Tb); boolean in = RationalEchelon.rank(both, 2 * n) == rt;
        return new int[]{h.size(), F.size(), Tb.size(), nc.size(), rt, in ? 1 : 0};
    }
    static List<Rational[]> identityReal(int n) { List<Rational[]> o = new ArrayList<>(); for (int i = 0; i < n; i++) { Rational[] v = new Rational[n]; Arrays.fill(v, Rational.ZERO); v[i] = Rational.ONE; o.add(v); } return o; }
    /** Real dimension of the orbit tangent K x. */
    public static int orbitTangent(List<RationalComplex[][]> K, RationalComplex[] x) { List<Rational[]> t = new ArrayList<>(); for (RationalComplex[][] a : K) t.add(Qi.realify(Qi.apply(a, x))); return RationalEchelon.rank(t, 2 * x.length); }
}
