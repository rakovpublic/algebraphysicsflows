package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.List;

/**
 * Session 97 (T7598-T7616): typed result of the GR-bulk Kasner tidal / selection analysis at one Kasner point. tidal[i] = t^2 E_i = p_i (1 - p_i) with
 * E^i_j = R^i_{0j0} (geodesic deviation: positive = focusing); every axis index list is a tie set (size > 1 = degenerate).
 */
public final class TidalOperatorResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public final Rational[] p, tidal; public final int[] argminP, argmaxP, argminTidal, argmaxTidal, s50Selection;
    public final boolean s50EqualsArgminP, s50EqualsArgminTidal, extremaDisagree, raychaudhuriHolds, vacuumTraceZero, sharedEigenframe, rotationEquivariant, orientationFlipInvariant;
    /** reduced exponents after folding axis a: (sum, sum of squares) and whether the reduced data are again vacuum Kasner; effective t^2 rho_eff = ((sum)^2 - sum sq) / 2. */
    public final Rational[][] reducedSums; public final boolean[] reducedVacuum; public final Rational[] effectiveDensity;
    TidalOperatorResult(String op, DerivationProvenance pv, String st, List<String> a, List<String> q, Rational[] p, Rational[] tidal, int[] aminP, int[] amaxP, int[] aminT, int[] amaxT, int[] s50,
                        boolean ray, boolean vac, boolean frame, boolean rot, boolean flip, Rational[][] red, boolean[] redVac, Rational[] eff) {
        super(op, pv, st, a, q); this.p = p; this.tidal = tidal; this.argminP = aminP; this.argmaxP = amaxP; this.argminTidal = aminT; this.argmaxTidal = amaxT; this.s50Selection = s50;
        this.s50EqualsArgminP = java.util.Arrays.equals(s50, aminP); this.s50EqualsArgminTidal = java.util.Arrays.equals(s50, aminT);
        this.extremaDisagree = !java.util.Arrays.equals(amaxP, amaxT) || !java.util.Arrays.equals(amaxP, aminP); this.raychaudhuriHolds = ray; this.vacuumTraceZero = vac; this.sharedEigenframe = frame;
        this.rotationEquivariant = rot; this.orientationFlipInvariant = flip; this.reducedSums = red; this.reducedVacuum = redVac; this.effectiveDensity = eff; }
    public static boolean isValid(TidalOperatorResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { return baseValid() && KasnerClassificationResult.isKasner(p) && tidal.length == p.length && raychaudhuriHolds && vacuumTraceZero && s50EqualsArgminTidal && s50EqualsArgminP && rotationEquivariant && orientationFlipInvariant; }
    @Override protected void body(TypedJson j) { j.rr("p", p).rr("tidal_t2", tidal).ii("argmin_p", argminP).ii("argmax_p", argmaxP).ii("argmin_tidal", argminTidal).ii("argmax_tidal", argmaxTidal).ii("s50_selection", s50Selection)
            .z("s50_equals_argmin_p", s50EqualsArgminP).z("s50_equals_argmin_tidal", s50EqualsArgminTidal).z("extrema_disagree", extremaDisagree).z("raychaudhuri_holds", raychaudhuriHolds).z("vacuum_trace_zero", vacuumTraceZero)
            .z("shared_eigenframe", sharedEigenframe).z("rotation_equivariant", rotationEquivariant).z("orientation_flip_invariant", orientationFlipInvariant).rm("reduced_sums", reducedSums);
        int[] rv = new int[reducedVacuum.length]; for (int i = 0; i < rv.length; i++) rv[i] = reducedVacuum[i] ? 1 : 0; j.ii("reduced_vacuum", rv).rr("effective_density_t2", effectiveDensity); }
}
