package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.io.Serializable;
import java.util.List;

/**
 * Session 96 carrier (Rule 136/137, AD-166): an exact real symmetric n x n tensor U offered as occupancy data. The source definition of U_ab (CCDR v7.5 section 3.7.2) leaves the moment kernel's
 * locality, normalisation and reference point unspecified, so every instance carries the source status {@link #SOURCE_SPECIFICATION_INCOMPLETE} and the provenance SUPPLIED (a caller-supplied
 * symmetric matrix, never a derived CCDR occupancy). Positive semidefiniteness is decided exactly for the instance (all principal minors), never assumed. Frame law: U -&gt; R U R^T for R in O(n).
 */
public final class OccupancyTensor implements Serializable {
    private static final long serialVersionUID = 1L;
    /** Source status: the CCDR text fixes the integrand (rho + (c_W / G_k) W_k) omega_a but not the kernel's locality, normalisation or origin. */
    public static final int SOURCE_SPECIFICATION_INCOMPLETE = 0;
    /** Provenance: caller-supplied symmetric data (test or comparator fixture). */
    public static final int PROVENANCE_SUPPLIED = 3;
    public static final int PSD_PROVEN = 1, NOT_PSD = -1;
    final Rational[][] u;
    final int n, psd, sourceStatus = SOURCE_SPECIFICATION_INCOMPLETE, provenance = PROVENANCE_SUPPLIED;

    private OccupancyTensor(Rational[][] u) { this.u = u; this.n = u.length; this.psd = psdExact(u) ? PSD_PROVEN : NOT_PSD; }
    /** Builder: rejects non-square, non-symmetric or n &lt; 2 data (typed failure). */
    public static OccupancyTensor of(RationalMatrix m) {
        if (m.rows() != m.columns() || m.rows() < 2) throw MathFailure.invalid("Occupancy tensor: square n x n data with n >= 2 required");
        Rational[][] a = new Rational[m.rows()][m.columns()]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a.length; j++) a[i][j] = m.get(i, j);
        if (!Session96Base.symmetric(a)) throw MathFailure.invalid("Occupancy tensor: U must be symmetric (U_ab = U_ba)");
        return new OccupancyTensor(a); }
    /** PSD iff every principal minor is non-negative (exact). */
    static boolean psdExact(Rational[][] a) { int n = a.length; for (int mask = 1; mask < (1 << n); mask++) { int k = Integer.bitCount(mask); Rational[][] s = new Rational[k][k]; int r = 0;
            for (int i = 0; i < n; i++) if ((mask >> i & 1) == 1) { int c = 0; for (int j = 0; j < n; j++) if ((mask >> j & 1) == 1) s[r][c++] = a[i][j]; r++; } if (Session96Base.det(s).signum() < 0) return false; } return true; }
    /** Session 97 predicate (replaces the S96 x -&gt; true carrier rule): square, symmetric, n &gt;= 2, exact PSD flag consistent with the data. */
    public static boolean valid(OccupancyTensor t) { if (t == null || t.u == null || t.n < 2 || t.u.length != t.n) return false; for (Rational[] r : t.u) if (r == null || r.length != t.n) return false;
        return Session96Base.symmetric(t.u) && t.psd == (psdExact(t.u) ? PSD_PROVEN : NOT_PSD); }
    public int dimension() { return n; }
    public int psdStatus() { return psd; }
    Rational[][] matrix() { return u; }
    /**
     * Rayleigh-Ritz certificate (Rule 141): one row [n, #distinct eigenvalues, lambda_min lo, lambda_min hi, multiplicity of lambda_min, lambda_min rational (1/0), certified gap lower bound to the next
     * eigenvalue (0 when n distinct = 1), PSD status (1 proven / -1 not PSD), source status (0 = SPECIFICATION_INCOMPLETE), provenance (3 = SUPPLIED)].
     */
    public RationalMatrix rayleighCertificate() { Session96Base.Spec s = Session96Base.spec(u); Rational[] iv = s.iv.get(0); Rational gap = s.distinct() > 1 ? s.gapLo(0) : Rational.ZERO;
        return new RationalMatrix(new Rational[][]{{Rational.of(n), Rational.of(s.distinct()), iv[0], iv[1], Rational.of(s.mult[0]), s.exact[0] != null ? Rational.ONE : Rational.ZERO, gap, Rational.of(psd), Rational.of(sourceStatus), Rational.of(provenance)}}); }
    /** Candidate direction object (AD-167): unoriented line from a simple minimum eigenspace, else NO_SELECTION. */
    public FoldDirection directionLine() { Session96Base.Spec s = Session96Base.spec(u); int m = s.mult[0]; Rational gap = s.distinct() > 1 ? s.gapLo(0) : Rational.ZERO; Rational[] line = null;
        if (m == 1 && s.exact[0] != null) { Rational[][] a = Session96Base.add(u, Session96Base.id(n), s.exact[0].negate()); List<Rational[]> k = Session96Base.kernel(a); if (k.size() == 1) line = k.get(0); }
        return new FoldDirection(n, m, s.iv.get(0), gap, line, psd); }
}
