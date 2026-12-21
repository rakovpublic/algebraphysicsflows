package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.List;

/**
 * Session 97 (T7609-T7612, Rule 149): unstable generalised eigenspace of the Bianchi-I ADM update generator for a declared time orientation. q_mode counts constraint-surface modes with
 * Re lambda &gt; 0 in that orientation; Jordan defects (algebraic - geometric) are reported for every eigenvalue because the generator is non-normal.
 */
public final class InstabilityEigenspaceResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public final boolean forward; public final Rational[] unstableEigenvalues; public final int qMode; public final int[] jordanDefect; public final Rational gap; public final boolean equivariant, nonNormal;
    InstabilityEigenspaceResult(String op, DerivationProvenance p, String st, List<String> a, List<String> q, boolean fw, Rational[] ue, int qm, int[] jd, Rational gap, boolean eq, boolean nn) {
        super(op, p, st, a, q); forward = fw; unstableEigenvalues = ue; qMode = qm; jordanDefect = jd; this.gap = gap; equivariant = eq; nonNormal = nn; }
    public static boolean isValid(InstabilityEigenspaceResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { if (!baseValid() || qMode < 0) return false; for (Rational x : unstableEigenvalues) if (x.signum() <= 0) return false; for (int d : jordanDefect) if (d < 0) return false; return (qMode == 0) == (unstableEigenvalues.length == 0) && (gap == null || gap.signum() > 0); }
    @Override protected void body(TypedJson j) { j.z("forward", forward).rr("unstable_eigenvalues", unstableEigenvalues).i("q_mode", qMode).ii("jordan_defect", jordanDefect).r("gap", gap).z("equivariant", equivariant).z("non_normal", nonNormal); }
}
