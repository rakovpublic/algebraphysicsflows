package mathematics.jordan;

import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 94 exact multiquadratic field K = Q(i)(sqrt p_1, ..., sqrt p_k) for distinct rational primes p_j (PR-CONN94 exactness rule, Rule 106/118).
 *
 * <p>An element is a vector of 2^k Gaussian-rational coefficients on the basis sqrt(prod_{j in mask} p_j). Because -1, p_1, ..., p_k are multiplicatively
 * independent modulo squares, [K : Q(i)] = 2^k and the basis is linearly independent over Q(i); hence an element is zero iff every coefficient is zero (exact zero test).
 * Inversion uses the Galois conjugations sqrt p_j -&gt; -sqrt p_j (a * conj_j(a) lies in the subfield without sqrt p_j). Complex conjugation acts on the Q(i) coefficients
 * only (every sqrt p_j is real). Floating point is never used.
 */
final class Session94Field {
    final BigInteger[] p; final int k, n;
    /** Generators s_j (squarefree, multiplicatively independent modulo squares) and, per generator, its F2 prime-support vector. */
    final List<Set<BigInteger>> supp = new ArrayList<>();
    Session94Field(Collection<BigInteger> primes) { TreeSet<BigInteger> s = new TreeSet<>(primes); p = s.toArray(new BigInteger[0]); k = p.length; n = 1 << k; for (BigInteger q : p) supp.add(new TreeSet<>(Collections.singleton(q))); }
    private Session94Field(List<BigInteger> gens, List<Set<BigInteger>> sup) { p = gens.toArray(new BigInteger[0]); k = p.length; n = 1 << k; supp.addAll(sup); }
    /** Smallest multiquadratic field containing sqrt(r) for every radicand r: generators = an F2-independent subset of the squarefree kernels (greedy, in input order). */
    static Session94Field fromRadicands(Collection<Rational> rs) { List<BigInteger> g = new ArrayList<>(); List<Set<BigInteger>> sup = new ArrayList<>();
        for (Rational r : rs) { Set<BigInteger> v = new TreeSet<>(oddPrimes(r)); if (v.isEmpty()) continue; if (express(sup, v) >= 0) continue; BigInteger m = BigInteger.ONE; for (BigInteger q : v) m = m.multiply(q); g.add(m); sup.add(v); }
        return new Session94Field(g, sup); }
    /** Mask of generators whose support sum (mod 2) equals v, or -1. */
    static int express(List<Set<BigInteger>> sup, Set<BigInteger> v) { int k = sup.size(); for (int mask = 0; mask < (1 << k); mask++) { Set<BigInteger> s = new TreeSet<>(); for (int j = 0; j < k; j++) if (((mask >> j) & 1) == 1) for (BigInteger q : sup.get(j)) if (!s.remove(q)) s.add(q); if (s.equals(v)) return mask; } return -1; }
    static final RationalComplex Z = Qi.ZERO, ONE = Qi.ONE;

    RationalComplex[] zero() { RationalComplex[] a = new RationalComplex[n]; Arrays.fill(a, Z); return a; }
    RationalComplex[] of(RationalComplex z) { RationalComplex[] a = zero(); a[0] = z; return a; }
    RationalComplex[] one() { return of(ONE); }
    boolean isZero(RationalComplex[] a) { for (RationalComplex z : a) if (!Qi.isZero(z)) return false; return true; }
    boolean inQi(RationalComplex[] a) { for (int m = 1; m < n; m++) if (!Qi.isZero(a[m])) return false; return true; }
    boolean eq(RationalComplex[] a, RationalComplex[] b) { return isZero(sub(a, b)); }
    RationalComplex[] add(RationalComplex[] a, RationalComplex[] b) { RationalComplex[] c = new RationalComplex[n]; for (int m = 0; m < n; m++) c[m] = a[m].add(b[m]); return c; }
    RationalComplex[] sub(RationalComplex[] a, RationalComplex[] b) { RationalComplex[] c = new RationalComplex[n]; for (int m = 0; m < n; m++) c[m] = a[m].subtract(b[m]); return c; }
    RationalComplex[] neg(RationalComplex[] a) { RationalComplex[] c = new RationalComplex[n]; for (int m = 0; m < n; m++) c[m] = a[m].negate(); return c; }
    RationalComplex[] conj(RationalComplex[] a) { RationalComplex[] c = new RationalComplex[n]; for (int m = 0; m < n; m++) c[m] = a[m].conjugate(); return c; }
    RationalComplex[] scale(RationalComplex[] a, RationalComplex s) { RationalComplex[] c = new RationalComplex[n]; for (int m = 0; m < n; m++) c[m] = a[m].multiply(s); return c; }
    Rational radProd(int mask) { BigInteger r = BigInteger.ONE; for (int j = 0; j < k; j++) if (((mask >> j) & 1) == 1) r = r.multiply(p[j]); return new Rational(r, BigInteger.ONE); }
    RationalComplex[] mul(RationalComplex[] a, RationalComplex[] b) { RationalComplex[] c = zero();
        for (int x = 0; x < n; x++) { if (Qi.isZero(a[x])) continue; for (int y = 0; y < n; y++) { if (Qi.isZero(b[y])) continue; RationalComplex t = a[x].multiply(b[y]); int both = x & y; if (both != 0) t = Qi.scale(t, radProd(both)); c[x ^ y] = c[x ^ y].add(t); } }
        return c; }
    RationalComplex[] galois(RationalComplex[] a, int j) { RationalComplex[] c = a.clone(); for (int m = 0; m < n; m++) if (((m >> j) & 1) == 1) c[m] = c[m].negate(); return c; }
    RationalComplex[] inv(RationalComplex[] a) { if (isZero(a)) throw new ArithmeticException("inverse of 0 in K");
        for (int j = k - 1; j >= 0; j--) { boolean has = false; for (int m = 0; m < n; m++) if (((m >> j) & 1) == 1 && !Qi.isZero(a[m])) { has = true; break; } if (has) { RationalComplex[] c = galois(a, j); return mul(c, inv(mul(a, c))); } }
        return of(ONE.divide(a[0])); }
    RationalComplex[] div(RationalComplex[] a, RationalComplex[] b) { return mul(a, inv(b)); }

    /** Squarefree odd-exponent prime support of a positive rational r = a/b (support of a*b). */
    static List<BigInteger> oddPrimes(Rational r) { BigInteger m = r.numerator().abs().multiply(r.denominator()); List<BigInteger> o = new ArrayList<>(); BigInteger q = BigInteger.valueOf(2);
        while (m.compareTo(BigInteger.ONE) > 0) { if (q.multiply(q).compareTo(m) > 0) { o.add(m); break; } int e = 0; while (m.mod(q).signum() == 0) { m = m.divide(q); e++; } if (e % 2 == 1) o.add(q); q = q.add(BigInteger.ONE); }
        return o; }
    /** sqrt(r) for a positive rational r whose odd primes all lie in this field. */
    RationalComplex[] sqrt(Rational r) { if (r.signum() <= 0) throw new ArithmeticException("sqrt of non-positive"); int mask = express(supp, new TreeSet<>(oddPrimes(r))); if (mask < 0) throw new ArithmeticException("radicand outside field: " + r);
        Rational rest = r.divide(radProd(mask)); BigInteger a = rest.numerator(), b = rest.denominator(), ra = a.sqrt(), rb = b.sqrt(); if (!ra.multiply(ra).equals(a) || !rb.multiply(rb).equals(b)) throw new ArithmeticException("not a square: " + rest);
        RationalComplex[] o = zero(); o[mask] = Qi.of(new Rational(ra, rb)); return o; }

    // ---------------------------------------------------------------------------------------------- matrices over K: [rows][cols][coeff]
    RationalComplex[][][] lift(RationalComplex[][] A) { RationalComplex[][][] M = new RationalComplex[A.length][A[0].length][]; for (int i = 0; i < A.length; i++) for (int j = 0; j < A[0].length; j++) M[i][j] = of(A[i][j]); return M; }
    RationalComplex[][][] zeroM(int r, int c) { RationalComplex[][][] M = new RationalComplex[r][c][]; for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) M[i][j] = zero(); return M; }
    RationalComplex[][][] idM(int d) { RationalComplex[][][] M = zeroM(d, d); for (int i = 0; i < d; i++) M[i][i] = one(); return M; }
    RationalComplex[][][] mulM(RationalComplex[][][] A, RationalComplex[][][] B) { int r = A.length, c = B[0].length, m = B.length; RationalComplex[][][] C = zeroM(r, c);
        for (int i = 0; i < r; i++) for (int t = 0; t < m; t++) { if (isZero(A[i][t])) continue; for (int j = 0; j < c; j++) if (!isZero(B[t][j])) C[i][j] = add(C[i][j], mul(A[i][t], B[t][j])); } return C; }
    RationalComplex[][][] addM(RationalComplex[][][] A, RationalComplex[][][] B) { RationalComplex[][][] C = new RationalComplex[A.length][A[0].length][]; for (int i = 0; i < A.length; i++) for (int j = 0; j < A[0].length; j++) C[i][j] = add(A[i][j], B[i][j]); return C; }
    RationalComplex[][][] subM(RationalComplex[][][] A, RationalComplex[][][] B) { RationalComplex[][][] C = new RationalComplex[A.length][A[0].length][]; for (int i = 0; i < A.length; i++) for (int j = 0; j < A[0].length; j++) C[i][j] = sub(A[i][j], B[i][j]); return C; }
    RationalComplex[][][] scaleM(RationalComplex[][][] A, RationalComplex[] s) { RationalComplex[][][] C = new RationalComplex[A.length][A[0].length][]; for (int i = 0; i < A.length; i++) for (int j = 0; j < A[0].length; j++) C[i][j] = mul(A[i][j], s); return C; }
    RationalComplex[][][] adj(RationalComplex[][][] A) { RationalComplex[][][] C = new RationalComplex[A[0].length][A.length][]; for (int i = 0; i < A.length; i++) for (int j = 0; j < A[0].length; j++) C[j][i] = conj(A[i][j]); return C; }
    boolean eqM(RationalComplex[][][] A, RationalComplex[][][] B) { for (int i = 0; i < A.length; i++) for (int j = 0; j < A[0].length; j++) if (!eq(A[i][j], B[i][j])) return false; return true; }
    boolean isZeroM(RationalComplex[][][] A) { for (RationalComplex[][] r : A) for (RationalComplex[] z : r) if (!isZero(z)) return false; return true; }
    RationalComplex[] trace(RationalComplex[][][] A) { RationalComplex[] t = zero(); for (int i = 0; i < A.length; i++) t = add(t, A[i][i]); return t; }

    /** Row reduction in place over K; returns pivot columns. */
    List<Integer> rref(RationalComplex[][][] a) { int rows = a.length, cols = rows == 0 ? 0 : a[0].length, r = 0; List<Integer> piv = new ArrayList<>();
        for (int c = 0; c < cols && r < rows; c++) { int s = -1; for (int i = r; i < rows; i++) if (!isZero(a[i][c])) { s = i; break; } if (s < 0) continue;
            RationalComplex[][] t = a[s]; a[s] = a[r]; a[r] = t; RationalComplex[] iv = inv(a[r][c]); for (int j = c; j < cols; j++) a[r][j] = mul(a[r][j], iv);
            for (int i = 0; i < rows; i++) if (i != r && !isZero(a[i][c])) { RationalComplex[] f = a[i][c]; for (int j = c; j < cols; j++) if (!isZero(a[r][j])) a[i][j] = sub(a[i][j], mul(f, a[r][j])); }
            piv.add(c); r++; }
        return piv; }
    RationalComplex[][][] copy(RationalComplex[][][] a) { RationalComplex[][][] c = new RationalComplex[a.length][][]; for (int i = 0; i < a.length; i++) c[i] = a[i].clone(); return c; }
    int rank(List<RationalComplex[][]> rowsList) { if (rowsList.isEmpty()) return 0; return rref(rowsList.toArray(new RationalComplex[0][][])).size(); }
    int rank(RationalComplex[][][] a) { return a.length == 0 ? 0 : rref(copy(a)).size(); }
    /** Kernel basis of a (rows x cols) over K. */
    List<RationalComplex[][]> kernel(RationalComplex[][][] a, int cols) { RationalComplex[][][] m = a.length == 0 ? new RationalComplex[0][][] : copy(a); List<Integer> piv = m.length == 0 ? new ArrayList<>() : rref(m); List<RationalComplex[][]> out = new ArrayList<>();
        for (int f = 0; f < cols; f++) { if (piv.contains(f)) continue; RationalComplex[][] v = new RationalComplex[cols][]; for (int j = 0; j < cols; j++) v[j] = zero(); v[f] = one();
            for (int i = 0; i < piv.size(); i++) v[piv.get(i)] = neg(m[i][f]); out.add(v); }
        return out; }
    RationalComplex[] det(RationalComplex[][][] A) { int d = A.length; RationalComplex[][][] m = copy(A); RationalComplex[] det = one();
        for (int c = 0; c < d; c++) { int s = -1; for (int i = c; i < d; i++) if (!isZero(m[i][c])) { s = i; break; } if (s < 0) return zero(); if (s != c) { RationalComplex[][] t = m[s]; m[s] = m[c]; m[c] = t; det = neg(det); }
            det = mul(det, m[c][c]); RationalComplex[] iv = inv(m[c][c]); for (int i = c + 1; i < d; i++) if (!isZero(m[i][c])) { RationalComplex[] f = mul(m[i][c], iv); for (int j = c; j < d; j++) m[i][j] = sub(m[i][j], mul(f, m[c][j])); } }
        return det; }
    /** Flatten a d x d matrix to a vector of length d^2 (row-major). */
    RationalComplex[][] flat(RationalComplex[][][] A) { int d = A.length; RationalComplex[][] v = new RationalComplex[d * d][]; for (int i = 0; i < d; i++) for (int j = 0; j < d; j++) v[i * d + j] = A[i][j]; return v; }
}
