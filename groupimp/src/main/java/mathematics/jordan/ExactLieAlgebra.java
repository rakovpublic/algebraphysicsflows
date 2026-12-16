package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.structures.RootSystem;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 69 Blocks D/E (T2873-T2913): a finite-dimensional Lie algebra over Q given by exact sparse structure constants
 * [b_a, b_b] = sum_k c[a][b]_k b_k. Because the exceptional structure tensors are rational, the complex Lie algebras of the session are
 * complexifications of these Q-forms and all complex dimensions/ranks are computed over Q.
 * Certificates: exhaustive Jacobi (exact scaled long arithmetic), Killing form, centre, derived algebra, subalgebras, and an upper bound
 * on the rank from the nullity of ad(x) for an explicit element x (the nullity of ad x is >= rank for every x, = rank for regular x).
 */
public final class ExactLieAlgebra implements Serializable {
    private static final long serialVersionUID = 1L;
    public final String name;
    private final int n;
    private final int[][][] idx;
    private final Rational[][][] val;

    public ExactLieAlgebra(String name, int n, Rational[][][] dense) {
        this.name = name; this.n = n; idx = new int[n][n][]; val = new Rational[n][n][];
        for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) {
            Rational[] v = dense[a][b]; if (v.length != n) throw MathFailure.invalid("Structure constant vector has wrong length");
            int c = 0; for (Rational r : v) if (r.signum() != 0) c++;
            idx[a][b] = new int[c]; val[a][b] = new Rational[c]; int k = 0;
            for (int t = 0; t < n; t++) if (v[t].signum() != 0) { idx[a][b][k] = t; val[a][b][k] = v[t]; k++; }
        }
        for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) if (!Arrays.equals(bracket(a, b), neg(bracket(b, a)))) throw MathFailure.invalid(name + ": bracket is not antisymmetric at (" + a + "," + b + ")");
    }
    public int dimension() { return n; }
    public Rational[] bracket(int a, int b) { Rational[] o = zeros(n); for (int k = 0; k < idx[a][b].length; k++) o[idx[a][b][k]] = val[a][b][k]; return o; }
    public Rational[] bracket(Rational[] x, Rational[] y) {
        Rational[] o = zeros(n);
        for (int a = 0; a < n; a++) { if (x[a].signum() == 0) continue; for (int b = 0; b < n; b++) { if (y[b].signum() == 0) continue; Rational s = x[a].multiply(y[b]); for (int k = 0; k < idx[a][b].length; k++) o[idx[a][b][k]] = o[idx[a][b][k]].add(s.multiply(val[a][b][k])); } }
        return o;
    }
    static Rational[] zeros(int n) { Rational[] z = new Rational[n]; Arrays.fill(z, Rational.ZERO); return z; }
    static Rational[] neg(Rational[] v) { Rational[] o = new Rational[v.length]; for (int i = 0; i < v.length; i++) o[i] = v[i].negate(); return o; }
    private BigInteger denominator() { List<Rational> all = new ArrayList<>(); for (Rational[][] a : val) for (Rational[] b : a) all.addAll(Arrays.asList(b)); return RationalEchelon.lcmDenominators(all); }
    private long[][][] scaled(BigInteger d) {
        long[][][] s = new long[n][n][]; Rational D = Rational.of(d);
        for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) { s[a][b] = new long[val[a][b].length]; for (int k = 0; k < s[a][b].length; k++) s[a][b][k] = val[a][b][k].multiply(D).numerator().longValueExact(); }
        return s;
    }
    /** Exhaustive exact Jacobi identity on all basis triples a<b<c (T2897); returns {triples checked, failures}. */
    public long[] jacobi() {
        long[][][] s = scaled(denominator()); long[] acc = new long[n]; long checked = 0, bad = 0;
        for (int a = 0; a < n; a++) for (int b = a + 1; b < n; b++) for (int c = b + 1; c < n; c++) {
            Arrays.fill(acc, 0L);
            term(acc, s, a, b, c); term(acc, s, b, c, a); term(acc, s, c, a, b);
            checked++; for (long v : acc) if (v != 0) { bad++; break; }
        }
        return new long[]{checked, bad};
    }
    private void term(long[] acc, long[][][] s, int a, int b, int c) {
        int[] ix = idx[a][b]; long[] sx = s[a][b];
        for (int t = 0; t < ix.length; t++) { int m = ix[t]; int[] iy = idx[m][c]; long[] sy = s[m][c]; for (int u = 0; u < iy.length; u++) acc[iy[u]] = Math.addExact(acc[iy[u]], Math.multiplyExact(sx[t], sy[u])); }
    }
    /** ad(x) as an exact matrix (column b = [x, b_b]). */
    public Rational[][] ad(Rational[] x) {
        Rational[][] m = new Rational[n][n]; for (Rational[] r : m) Arrays.fill(r, Rational.ZERO);
        for (int a = 0; a < n; a++) { if (x[a].signum() == 0) continue; for (int b = 0; b < n; b++) for (int k = 0; k < idx[a][b].length; k++) m[idx[a][b][k]][b] = m[idx[a][b][k]][b].add(x[a].multiply(val[a][b][k])); }
        return m;
    }
    /** Killing form K[a][b] = tr(ad b_a ad b_b), exact (T2898). */
    public Rational[][] killing() {
        BigInteger d = denominator(); long[][][] s = scaled(d);
        long[][][] adm = new long[n][][]; // adm[a][k][b] = scaled c[a][b]_k
        for (int a = 0; a < n; a++) { adm[a] = new long[n][n]; for (int b = 0; b < n; b++) for (int t = 0; t < idx[a][b].length; t++) adm[a][idx[a][b][t]][b] = s[a][b][t]; }
        Rational[][] k = new Rational[n][n]; Rational d2 = Rational.of(d.multiply(d));
        for (int a = 0; a < n; a++) for (int b = a; b < n; b++) {
            long sum = 0; long[][] A = adm[a], B = adm[b];
            for (int j = 0; j < n; j++) { long[] Bj = B[j]; for (int i = 0; i < n; i++) { long x = A[i][j]; if (x != 0 && Bj[i] != 0) sum = Math.addExact(sum, Math.multiplyExact(x, Bj[i])); } }
            k[a][b] = k[b][a] = Rational.of(sum).divide(d2);
        }
        return k;
    }
    public int killingRank() { return new RationalMatrix(killing()).rank(); }
    /** Deterministic test element with small integer coordinates. */
    public static Rational[] testElement(int n, long seed) {
        Rational[] x = new Rational[n]; long s = seed * 6364136223846793005L + 1442695040888963407L;
        for (int i = 0; i < n; i++) { s = s * 6364136223846793005L + 1442695040888963407L; x[i] = Rational.of(((s >>> 33) % 7) - 3); }
        return x;
    }
    /** Nullity of ad(x): an exact upper bound for the rank (T2898). */
    public int adNullity(Rational[] x) { return n - new RationalMatrix(ad(x)).rank(); }
    /** Centre: kernel of x -> ([x,b_0],...,[x,b_{n-1}]). */
    public List<Rational[]> centre() {
        List<Rational[]> eq = new ArrayList<>();
        for (int b = 0; b < n; b++) for (int k = 0; k < n; k++) { Rational[] row = zeros(n); boolean any = false; for (int a = 0; a < n; a++) { Rational c = coeff(a, b, k); if (c.signum() != 0) { row[a] = c; any = true; } } if (any) eq.add(row); }
        return RationalEchelon.nullspace(eq, n);
    }
    private Rational coeff(int a, int b, int k) { int[] ix = idx[a][b]; for (int t = 0; t < ix.length; t++) if (ix[t] == k) return val[a][b][t]; return Rational.ZERO; }
    /** Echelon basis of the derived algebra [L,L]. */
    public RationalEchelon derived() { RationalEchelon e = new RationalEchelon(n); for (int a = 0; a < n; a++) for (int b = a + 1; b < n; b++) e.add(bracket(a, b)); return e; }
    /** The subalgebra spanned by the given vectors (must be closed), with structure constants in the given basis. */
    public ExactLieAlgebra subalgebra(String name, List<Rational[]> basis) {
        int m = basis.size(); Rational[][] B = new Rational[n][m];
        for (int j = 0; j < m; j++) for (int i = 0; i < n; i++) B[i][j] = basis.get(j)[i];
        Rational[][][] c = new Rational[m][m][];
        for (int a = 0; a < m; a++) for (int b = 0; b < m; b++) c[a][b] = solveColumns(B, bracket(basis.get(a), basis.get(b)));
        return new ExactLieAlgebra(name, m, c);
    }
    /** Solve B c = v exactly (B full column rank); throws if v not in span. */
    static Rational[] solveColumns(Rational[][] B, Rational[] v) {
        int rows = B.length, m = B[0].length; Rational[][] aug = new Rational[rows][m + 1];
        for (int i = 0; i < rows; i++) { System.arraycopy(B[i], 0, aug[i], 0, m); aug[i][m] = v[i]; }
        RationalMatrix r = new RationalMatrix(aug).rref(); List<Integer> piv = new RationalMatrix(aug).pivotColumns();
        if (piv.contains(m)) throw MathFailure.undefined("Bracket leaves the proposed subalgebra");
        if (piv.size() != m) throw MathFailure.invalid("Subalgebra basis is not independent");
        Rational[] c = zeros(m); for (int k = 0; k < piv.size(); k++) c[piv.get(k)] = r.get(k, m); return c;
    }

    /** Lie algebra of operators spanned by an independent list of square block matrices (flattened, block sizes given). */
    public static ExactLieAlgebra ofOperators(String name, List<Rational[]> basis, int[] blocks) {
        int len = 0; for (int b : blocks) len += b * b;
        RationalEchelon e = new RationalEchelon(len); for (Rational[] v : basis) if (!e.add(v)) throw MathFailure.invalid("Operator basis is not independent");
        int m = basis.size(); Rational[][][] c = new Rational[m][m][];
        // coordinates relative to the given basis: solve via the echelon (rows are a different basis), so express both
        Rational[][] toBasis = coordinateChange(e, basis);
        for (int a = 0; a < m; a++) for (int b = 0; b < m; b++) {
            if (b < a) { c[a][b] = neg(c[b][a]); continue; }
            Rational[] com = commutator(basis.get(a), basis.get(b), blocks);
            Rational[] rowCoords = e.coordinates(RationalEchelon.sparse(com));
            Rational[] co = zeros(m); for (int k = 0; k < m; k++) if (rowCoords[k].signum() != 0) for (int t = 0; t < m; t++) if (toBasis[k][t].signum() != 0) co[t] = co[t].add(rowCoords[k].multiply(toBasis[k][t]));
            c[a][b] = co;
        }
        return new ExactLieAlgebra(name, m, c);
    }
    /** Matrix T with echelon row k = sum_t T[k][t] basis_t. */
    private static Rational[][] coordinateChange(RationalEchelon e, List<Rational[]> basis) {
        int m = basis.size(); Rational[][] bp = new Rational[m][m];
        for (int t = 0; t < m; t++) bp[t] = e.coordinates(RationalEchelon.sparse(basis.get(t))); // basis_t = sum_k bp[t][k] row_k
        return invert(bp); // basis = BP rows, hence rows = BP^{-1} basis
    }
    static Rational[][] invert(Rational[][] a) {
        int m = a.length; Rational[][] aug = new Rational[m][2 * m];
        for (int i = 0; i < m; i++) for (int j = 0; j < 2 * m; j++) aug[i][j] = j < m ? a[i][j] : (j - m == i ? Rational.ONE : Rational.ZERO);
        RationalMatrix r = new RationalMatrix(aug).rref();
        Rational[][] o = new Rational[m][m]; for (int i = 0; i < m; i++) { if (!r.get(i, i).equals(Rational.ONE)) throw MathFailure.undefined("Singular change of basis"); for (int j = 0; j < m; j++) o[i][j] = r.get(i, m + j); }
        return o;
    }
    /** Blockwise commutator of flattened block matrices (sparse row-wise products, exact). */
    public static Rational[] commutator(Rational[] x, Rational[] y, int[] blocks) {
        Rational[] o = new Rational[x.length]; Arrays.fill(o, Rational.ZERO); int off = 0;
        for (int b : blocks) {
            int[][] xc = rowsNonzero(x, off, b), yc = rowsNonzero(y, off, b);
            for (int i = 0; i < b; i++) {
                for (int k : xc[i]) { Rational xa = x[off + i * b + k]; for (int j : yc[k]) o[off + i * b + j] = o[off + i * b + j].add(xa.multiply(y[off + k * b + j])); }
                for (int k : yc[i]) { Rational ya = y[off + i * b + k]; for (int j : xc[k]) o[off + i * b + j] = o[off + i * b + j].subtract(ya.multiply(x[off + k * b + j])); }
            }
            off += b * b;
        }
        return o;
    }
    private static int[][] rowsNonzero(Rational[] x, int off, int b) {
        int[][] r = new int[b][];
        for (int i = 0; i < b; i++) { int c = 0; for (int j = 0; j < b; j++) if (x[off + i * b + j].signum() != 0) c++; r[i] = new int[c]; c = 0; for (int j = 0; j < b; j++) if (x[off + i * b + j].signum() != 0) r[i][c++] = j; }
        return r;
    }

    // ---------- semisimple type catalogue ----------
    /**
     * All multisets of simple complex Lie types (A_n n>=1, B_n n>=2, C_n n>=3, D_n n>=4, E6-8, F4, G2) with total dimension d and total
     * rank at most r (T2898/T2902). Dimensions are computed from the native {@link RootSystem} (rank + number of roots), not tabulated.
     */
    public static List<String> semisimpleTypes(int d, int r) {
        List<String[]> simple = new ArrayList<>(); List<int[]> data = new ArrayList<>();
        String[] classical = {"A", "B", "C", "D"}; int[] minRank = {1, 2, 3, 4};
        for (int t = 0; t < 4; t++) for (int k = minRank[t]; k <= Math.min(r, RootSystem.MAX_RANK); k++) add(simple, data, classical[t], k);
        if (r >= 6) add(simple, data, "E", 6); if (r >= 7) add(simple, data, "E", 7); if (r >= 8) add(simple, data, "E", 8);
        if (r >= 4) add(simple, data, "F", 4); if (r >= 2) add(simple, data, "G", 2);
        List<String> out = new ArrayList<>(); search(simple, data, 0, d, r, new ArrayList<>(), out); return out;
    }
    private static void add(List<String[]> s, List<int[]> d, String t, int k) { s.add(new String[]{t + k}); d.add(new int[]{new RootSystem(t, k).dimensionOfLieAlgebra(), k}); }
    private static void search(List<String[]> s, List<int[]> d, int from, int dim, int rank, List<String> cur, List<String> out) {
        if (dim == 0) { out.add(cur.isEmpty() ? "0" : String.join("+", cur)); return; }
        for (int i = from; i < s.size(); i++) { int[] x = d.get(i); if (x[0] <= dim && x[1] <= rank) { cur.add(s.get(i)[0]); search(s, d, i, dim - x[0], rank - x[1], cur, out); cur.remove(cur.size() - 1); } }
    }
    /** Dominant weights (labels bounded by maxLabel) whose Weyl dimension equals dim, for the native root system (T2877/T2898). */
    public static List<int[]> irrepsOfDimension(String type, int rank, int dim, int maxLabel) {
        RootSystem rs = new RootSystem(type, rank); List<int[]> out = new ArrayList<>(); int[] w = new int[rank];
        enumerate(rs, w, 0, maxLabel, dim, out); return out;
    }
    private static void enumerate(RootSystem rs, int[] w, int pos, int max, int dim, List<int[]> out) {
        if (pos == w.length) { if (rs.weylDimension(w).equals(BigInteger.valueOf(dim))) out.add(w.clone()); return; }
        for (int a = 0; a <= max; a++) { w[pos] = a; enumerate(rs, w, pos + 1, max, dim, out); } w[pos] = 0;
    }
}
