package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.List;

/**
 * Session 97 (T7594-T7597, T7609-T7612, T7631-T7633): the GR-bulk update operator actually available: the ADM linearisation of the homogeneous (Bianchi-I minisuperspace) vacuum
 * evolution in synchronous gauge (lapse 1, shift 0) about a Kasner point, state (delta alpha_i, delta H_i), generator J = [[0, I], [0, A]], A = -theta I - H 1^T. Eigenvalues are
 * stored scaled by t (theta t = 1). The inhomogeneous linearisation is ABSENT (no native operator).
 */
public final class UpdateOperatorResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public final Rational[] p; public final Rational[] eigenvalues; public final int[] algebraicMult, geometricMult, constraintMult; public final boolean normal, directionBlind, timeDependent, inhomogeneousAbsent;
    /** e_i^T (t A) e_i = -1 - p_i: axis-dependent Rayleigh values of a non-normal generator (an artefact: the spectrum is axis-blind). */
    public final Rational[] rayleighOnAxes; public final int[] rayleighArgmin;
    /** growing-mode counts (Re lambda > 0) on the constraint surface for the forward (t increasing) and backward (t decreasing) orientations under the declared sign convention. */
    public final int qModeForward, qModeBackward;
    UpdateOperatorResult(String op, DerivationProvenance pv, String st, List<String> a, List<String> q, Rational[] p, Rational[] ev, int[] am, int[] gm, int[] cm, boolean normal, boolean blind, Rational[] ray, int[] rayMin, int qf, int qb) {
        super(op, pv, st, a, q); this.p = p; this.eigenvalues = ev; this.algebraicMult = am; this.geometricMult = gm; this.constraintMult = cm; this.normal = normal; this.directionBlind = blind; this.timeDependent = true; this.inhomogeneousAbsent = true;
        this.rayleighOnAxes = ray; this.rayleighArgmin = rayMin; this.qModeForward = qf; this.qModeBackward = qb; }
    public static boolean isValid(UpdateOperatorResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { int s = 0; for (int x : algebraicMult) s += x; return baseValid() && s == 2 * p.length && !normal && directionBlind && inhomogeneousAbsent && qModeForward == 0 && qModeBackward == p.length - 1; }
    @Override protected void body(TypedJson j) { j.rr("p", p).rr("eigenvalues_t", eigenvalues).ii("algebraic_mult", algebraicMult).ii("geometric_mult", geometricMult).ii("constraint_mult", constraintMult).z("normal", normal)
            .z("direction_blind", directionBlind).z("time_dependent", timeDependent).z("inhomogeneous_absent", inhomogeneousAbsent).rr("rayleigh_on_axes", rayleighOnAxes).ii("rayleigh_argmin", rayleighArgmin)
            .i("q_mode_forward", qModeForward).i("q_mode_backward", qModeBackward); }
}
