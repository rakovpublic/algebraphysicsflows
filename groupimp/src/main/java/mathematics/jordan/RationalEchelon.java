package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 69 (T2803, T2826): incremental exact reduced row echelon form over Q for sparse rational vectors of a fixed length.
 * Rows are kept fully reduced (every pivot column is zero in every other row), so membership, coordinates and rank are exact.
 * Because every Session-69 structure tensor is rational, ranks over Q equal complex ranks over Q(i) (rank is invariant under field
 * extension); this is the reason complex dimensions of rational spans are computed here over Q.
 */
public final class RationalEchelon implements Serializable {
    private static final long serialVersionUID = 1L;
    private final int length;
    private final List<TreeMap<Integer, Rational>> rows = new ArrayList<>();
    private final List<Integer> pivots = new ArrayList<>();
    private final Map<Integer, Integer> pivotRow = new HashMap<>();

    public RationalEchelon(int length) { if (length < 0) throw MathFailure.invalid("Negative echelon length"); this.length = length; }
    public int length() { return length; }
    public int rank() { return rows.size(); }
    public List<Integer> pivots() { return Collections.unmodifiableList(pivots); }

    public static TreeMap<Integer, Rational> sparse(Rational[] v) {
        TreeMap<Integer, Rational> m = new TreeMap<>();
        for (int i = 0; i < v.length; i++) if (v[i].signum() != 0) m.put(i, v[i]);
        return m;
    }
    public static Rational[] dense(Map<Integer, Rational> v, int n) {
        Rational[] o = new Rational[n]; Arrays.fill(o, Rational.ZERO);
        for (Map.Entry<Integer, Rational> e : v.entrySet()) o[e.getKey()] = e.getValue();
        return o;
    }
    /** Residual of v after reduction by the current rows (a new map; v is not changed). */
    public TreeMap<Integer, Rational> reduce(Map<Integer, Rational> v) {
        TreeMap<Integer, Rational> r = new TreeMap<>(v);
        for (int k = 0; k < pivots.size(); k++) {
            int p = pivots.get(k);
            Rational c = r.get(p);
            if (c == null) continue;
            for (Map.Entry<Integer, Rational> e : rows.get(k).entrySet()) {
                Rational nv = r.getOrDefault(e.getKey(), Rational.ZERO).subtract(c.multiply(e.getValue()));
                if (nv.signum() == 0) r.remove(e.getKey()); else r.put(e.getKey(), nv);
            }
        }
        return r;
    }
    /** Adds v; returns true iff v was independent of the current rows. */
    public boolean add(Map<Integer, Rational> v) {
        TreeMap<Integer, Rational> r = reduce(v);
        if (r.isEmpty()) return false;
        int p = r.firstKey();
        Rational inv = Rational.ONE.divide(r.get(p));
        TreeMap<Integer, Rational> n = new TreeMap<>();
        for (Map.Entry<Integer, Rational> e : r.entrySet()) n.put(e.getKey(), e.getValue().multiply(inv));
        for (TreeMap<Integer, Rational> row : rows) {
            Rational c = row.get(p);
            if (c == null) continue;
            for (Map.Entry<Integer, Rational> e : n.entrySet()) {
                Rational nv = row.getOrDefault(e.getKey(), Rational.ZERO).subtract(c.multiply(e.getValue()));
                if (nv.signum() == 0) row.remove(e.getKey()); else row.put(e.getKey(), nv);
            }
        }
        pivotRow.put(p, rows.size()); rows.add(n); pivots.add(p);
        return true;
    }
    public boolean add(Rational[] v) { return add(sparse(v)); }
    public boolean contains(Map<Integer, Rational> v) { return reduce(v).isEmpty(); }
    /** Coordinates of v (which must lie in the span) with respect to the reduced rows, read from the pivot columns. */
    public Rational[] coordinates(Map<Integer, Rational> v) {
        if (!contains(v)) throw MathFailure.undefined("Vector is not in the echelon span");
        Rational[] c = new Rational[rows.size()];
        for (int k = 0; k < rows.size(); k++) c[k] = v.getOrDefault(pivots.get(k), Rational.ZERO);
        return c;
    }
    public TreeMap<Integer, Rational> row(int k) { return new TreeMap<>(rows.get(k)); }
    public Rational[] denseRow(int k) { return dense(rows.get(k), length); }

    /** Exact nullspace of the rows of a dense rational matrix (columns = unknowns). */
    public static List<Rational[]> nullspace(List<Rational[]> equations, int unknowns) {
        RationalEchelon e = new RationalEchelon(unknowns);
        for (Rational[] row : equations) e.add(row);
        return e.nullspace();
    }

    /** Exact nullspace of the equations added so far, in increasing free-column order. */
    public List<Rational[]> nullspace() {
        Set<Integer> piv = new HashSet<>(pivots);
        List<Rational[]> out = new ArrayList<>();
        for (int f = 0; f < length; f++) {
            if (piv.contains(f)) continue;
            Rational[] x = new Rational[length]; Arrays.fill(x, Rational.ZERO); x[f] = Rational.ONE;
            for (int k = 0; k < rows.size(); k++) { Rational c = rows.get(k).get(f); if (c != null) x[pivots.get(k)] = c.negate(); }
            out.add(x);
        }
        return out;
    }
    /** Exact rank of a list of dense rational vectors. */
    public static int rank(List<Rational[]> vectors, int n) { RationalEchelon e = new RationalEchelon(n); for (Rational[] v : vectors) e.add(v); return e.rank(); }

    /** Exact positive-definiteness of a symmetric rational matrix by symmetric Gaussian elimination: all pivots must be positive (T2825). */
    public static Rational[] positivePivots(Rational[][] g) {
        int n = g.length; Rational[][] a = new Rational[n][];
        for (int i = 0; i < n; i++) { if (g[i].length != n) throw MathFailure.invalid("Gram matrix must be square"); a[i] = g[i].clone(); }
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (!a[i][j].equals(a[j][i])) throw MathFailure.invalid("Gram matrix must be symmetric");
        Rational[] piv = new Rational[n];
        for (int k = 0; k < n; k++) {
            piv[k] = a[k][k];
            if (piv[k].signum() <= 0) return Arrays.copyOf(piv, k + 1);
            for (int i = k + 1; i < n; i++) {
                if (a[i][k].signum() == 0) continue;
                Rational f = a[i][k].divide(piv[k]);
                for (int j = k; j < n; j++) if (a[k][j].signum() != 0) a[i][j] = a[i][j].subtract(f.multiply(a[k][j]));
            }
        }
        return piv;
    }
    public static boolean positiveDefinite(Rational[][] g) { Rational[] p = positivePivots(g); if (p.length != g.length) return false; for (Rational x : p) if (x.signum() <= 0) return false; return true; }

    /** Least common multiple of denominators (used to move exact identity checks into exact long arithmetic). */
    public static BigInteger lcmDenominators(Iterable<Rational> values) {
        BigInteger l = BigInteger.ONE;
        for (Rational r : values) { BigInteger d = r.denominator(); l = l.divide(l.gcd(d)).multiply(d); }
        return l;
    }
}
