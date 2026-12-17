package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 79 (T4491-T4660) exact integer-lattice helper for the global-group certificates of Block B (T4512-T4515): Z-spans of rational
 * vectors (Hermite normal form over BigInteger), dual lattices, coordinates in a lattice basis and Smith invariants of quotients.
 * Everything is exact; no floating point.
 */
public final class Session79Lattice {
    private Session79Lattice() {}

    static BigInteger lcmDen(List<Rational[]> v) { BigInteger d = BigInteger.ONE; for (Rational[] x : v) for (Rational r : x) d = Session78Base.lcm(d, r.denominator()); return d; }

    /** Row Hermite normal form of an integer matrix (rows generate the lattice); zero rows removed. */
    static List<BigInteger[]> hnf(List<BigInteger[]> rows, int n) {
        List<BigInteger[]> a = new ArrayList<>(); for (BigInteger[] r : rows) a.add(r.clone());
        List<BigInteger[]> out = new ArrayList<>(); int col = 0;
        while (col < n && !a.isEmpty()) {
            while (true) { int piv = -1; for (int i = 0; i < a.size(); i++) if (a.get(i)[col].signum() != 0 && (piv < 0 || a.get(i)[col].abs().compareTo(a.get(piv)[col].abs()) < 0)) piv = i;
                if (piv < 0) break; BigInteger[] p = a.get(piv); boolean done = true;
                for (int i = 0; i < a.size(); i++) { if (i == piv || a.get(i)[col].signum() == 0) continue; BigInteger q = a.get(i)[col].divide(p[col]); BigInteger[] r = a.get(i); for (int j = 0; j < n; j++) r[j] = r[j].subtract(q.multiply(p[j])); if (r[col].signum() != 0) done = false; }
                if (done) { a.remove(piv); if (p[col].signum() < 0) for (int j = 0; j < n; j++) p[j] = p[j].negate(); out.add(p); break; } }
            col++; a.removeIf(r -> { for (BigInteger x : r) if (x.signum() != 0) return false; return true; }); }
        // reduce entries above pivots
        for (int i = 0; i < out.size(); i++) { int c = pivot(out.get(i)); for (int k = 0; k < i; k++) { BigInteger[] r = out.get(k); BigInteger q = floorDiv(r[c], out.get(i)[c]); if (q.signum() != 0) for (int j = 0; j < n; j++) r[j] = r[j].subtract(q.multiply(out.get(i)[j])); } }
        return out; }
    static int pivot(BigInteger[] r) { for (int j = 0; j < r.length; j++) if (r[j].signum() != 0) return j; return -1; }
    static BigInteger floorDiv(BigInteger a, BigInteger b) { BigInteger[] qr = a.divideAndRemainder(b); if (qr[1].signum() != 0 && (qr[1].signum() != b.signum())) return qr[0].subtract(BigInteger.ONE); return qr[0]; }

    /** A Z-basis (rows) of the Z-span of the given rational vectors. */
    static List<Rational[]> span(List<Rational[]> gens, int n) {
        BigInteger D = lcmDen(gens); List<BigInteger[]> rows = new ArrayList<>();
        for (Rational[] g : gens) { BigInteger[] r = new BigInteger[n]; for (int j = 0; j < n; j++) r[j] = g[j].multiply(Rational.of(D)).numerator(); rows.add(r); }
        List<Rational[]> o = new ArrayList<>(); for (BigInteger[] r : hnf(rows, n)) { Rational[] x = new Rational[n]; for (int j = 0; j < n; j++) x[j] = new Rational(r[j], D); o.add(x); } return o; }

    /** Dual basis of a full-rank lattice in Q^n (basis rows b_i): rows d_j with b_i . d_j = delta_ij. */
    static List<Rational[]> dual(List<Rational[]> basis) { int n = basis.size(); if (n == 0 || basis.get(0).length != n) throw MathFailure.invalid("dual needs a full-rank lattice");
        Rational[][] M = new Rational[n][n]; for (int i = 0; i < n; i++) M[i] = basis.get(i).clone(); Rational[][] inv = inverse(M);
        List<Rational[]> o = new ArrayList<>(); for (int j = 0; j < n; j++) { Rational[] d = new Rational[n]; for (int k = 0; k < n; k++) d[k] = inv[k][j]; o.add(d); } return o; }
    static Rational[][] inverse(Rational[][] M) { int n = M.length; Rational[][] a = new Rational[n][2 * n];
        for (int i = 0; i < n; i++) for (int j = 0; j < 2 * n; j++) a[i][j] = j < n ? M[i][j] : (j - n == i ? Rational.ONE : Rational.ZERO);
        for (int c = 0; c < n; c++) { int p = -1; for (int i = c; i < n; i++) if (a[i][c].signum() != 0) { p = i; break; } if (p < 0) throw MathFailure.undefined("singular lattice basis");
            Rational[] t = a[p]; a[p] = a[c]; a[c] = t; Rational iv = Rational.ONE.divide(a[c][c]); for (int j = 0; j < 2 * n; j++) a[c][j] = a[c][j].multiply(iv);
            for (int i = 0; i < n; i++) if (i != c && a[i][c].signum() != 0) { Rational f = a[i][c]; for (int j = 0; j < 2 * n; j++) a[i][j] = a[i][j].subtract(f.multiply(a[c][j])); } }
        Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) System.arraycopy(a[i], n, o[i], 0, n); return o; }

    /** Coordinates of v in a basis of a lattice of full rank in its span (exact solve; null if v is not in the rational span). */
    static Rational[] coords(List<Rational[]> basis, Rational[] v) { int r = basis.size(), n = v.length; List<Rational[]> rows = new ArrayList<>();
        for (int j = 0; j < n; j++) { Rational[] row = new Rational[r + 1]; for (int i = 0; i < r; i++) row[i] = basis.get(i)[j]; row[r] = v[j]; rows.add(row); }
        // Gaussian elimination
        Rational[][] a = rows.toArray(new Rational[0][]); int pr = 0; int[] pc = new int[r]; Arrays.fill(pc, -1);
        for (int c = 0; c < r && pr < n; c++) { int p = -1; for (int i = pr; i < n; i++) if (a[i][c].signum() != 0) { p = i; break; } if (p < 0) continue; Rational[] t = a[p]; a[p] = a[pr]; a[pr] = t;
            Rational iv = Rational.ONE.divide(a[pr][c]); for (int j = 0; j <= r; j++) a[pr][j] = a[pr][j].multiply(iv);
            for (int i = 0; i < n; i++) if (i != pr && a[i][c].signum() != 0) { Rational f = a[i][c]; for (int j = 0; j <= r; j++) a[i][j] = a[i][j].subtract(f.multiply(a[pr][j])); } pc[c] = pr; pr++; }
        for (int i = pr; i < n; i++) if (a[i][r].signum() != 0) return null;
        Rational[] x = new Rational[r]; for (int c = 0; c < r; c++) x[c] = pc[c] < 0 ? Rational.ZERO : a[pc[c]][r]; return x; }
    static boolean integral(Rational[] x) { if (x == null) return false; for (Rational r : x) if (!r.denominator().equals(BigInteger.ONE)) return false; return true; }
    static boolean contains(List<Rational[]> basis, Rational[] v) { return integral(coords(basis, v)); }

    /** Smith invariants (nonzero diagonal entries) of an integer matrix. */
    static List<BigInteger> smith(BigInteger[][] m) {
        int r = m.length, c = r == 0 ? 0 : m[0].length; BigInteger[][] a = new BigInteger[r][]; for (int i = 0; i < r; i++) a[i] = m[i].clone(); List<BigInteger> d = new ArrayList<>(); int t = 0;
        while (t < Math.min(r, c)) {
            int pi = -1, pj = -1; for (int i = t; i < r; i++) for (int j = t; j < c; j++) if (a[i][j].signum() != 0 && (pi < 0 || a[i][j].abs().compareTo(a[pi][pj].abs()) < 0)) { pi = i; pj = j; }
            if (pi < 0) break; BigInteger[] tmp = a[pi]; a[pi] = a[t]; a[t] = tmp; for (int i = 0; i < r; i++) { BigInteger x = a[i][pj]; a[i][pj] = a[i][t]; a[i][t] = x; }
            boolean clean = true; BigInteger p = a[t][t];
            for (int i = t + 1; i < r; i++) { BigInteger q = a[i][t].divide(p); for (int j = t; j < c; j++) a[i][j] = a[i][j].subtract(q.multiply(a[t][j])); if (a[i][t].signum() != 0) clean = false; }
            for (int j = t + 1; j < c; j++) { BigInteger q = a[t][j].divide(p); for (int i = t; i < r; i++) a[i][j] = a[i][j].subtract(q.multiply(a[i][t])); if (a[t][j].signum() != 0) clean = false; }
            if (!clean) continue;
            boolean div = true; for (int i = t + 1; i < r && div; i++) for (int j = t + 1; j < c; j++) if (a[i][j].mod(p.abs()).signum() != 0) { for (int k = t; k < c; k++) a[t][k] = a[t][k].add(a[i][k]); div = false; break; }
            if (!div) continue; d.add(p.abs()); t++; }
        return d; }

    /** Invariants of the quotient M / L (L generated by gens inside the lattice with basis M): [free rank, torsion invariants > 1 ...]; null if L is not inside M. */
    static List<BigInteger> quotient(List<Rational[]> M, List<Rational[]> gens) {
        BigInteger[][] a = new BigInteger[gens.size()][]; for (int i = 0; i < gens.size(); i++) { Rational[] x = coords(M, gens.get(i)); if (!integral(x)) return null; a[i] = new BigInteger[x.length]; for (int j = 0; j < x.length; j++) a[i][j] = x[j].numerator(); }
        List<BigInteger> s = smith(a); List<BigInteger> o = new ArrayList<>(); o.add(BigInteger.valueOf(M.size() - s.size())); for (BigInteger x : s) if (!x.equals(BigInteger.ONE)) o.add(x); return o; }

    /** Smallest positive s with s y in the lattice dual to the Z-span of the weights, i.e. s (y . lambda) integral for all lambda. */
    static Rational primitiveScale(Rational[] y, List<Rational[]> weights) { BigInteger den = BigInteger.ONE; List<Rational> vals = new ArrayList<>();
        for (Rational[] w : weights) { Rational s = dot(y, w); vals.add(s); den = Session78Base.lcm(den, s.denominator()); }
        BigInteger g = BigInteger.ZERO; for (Rational s : vals) g = g.gcd(s.multiply(Rational.of(den)).numerator()); if (g.signum() == 0) throw MathFailure.undefined("y acts trivially");
        return new Rational(den, g); }
    static Rational dot(Rational[] a, Rational[] b) { Rational s = Rational.ZERO; for (int i = 0; i < a.length; i++) s = s.add(a[i].multiply(b[i])); return s; }
    static Rational[] scale(Rational[] a, Rational s) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].multiply(s); return o; }
}
