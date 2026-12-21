package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.List;

/**
 * Session 97 (T7574-T7581, Rule 147): typed occupancy tensor U = matter + (c_W / G_k)-weighted Weyl part with explicit branch and chi reading, inertia, PSD status, frame covariance
 * and the four selectors (argmin lambda, argmax lambda, negative eigenspace, argmin |lambda|) computed in the eigenframe and in a rotated frame (exact rational rotation).
 */
public final class OccupancyTensorResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public final OccupancyBranch branch; public final ChiReading reading; public final Rational[] matter, weyl, total; public final int[] inertia; public final boolean psd, frameCovariant, selectorsEquivariant;
    public final int[] argminLambda, argmaxLambda, negativeSpace, argminAbs; public final boolean selectorsDisagree, matterArgminReversed;
    /** region / origin: parallel-axis identity M(o) = M(c) + W (c - o)(c - o)^T, uncentred moments additive over disjoint unions, centred moments not additive (built-in point fixture). */
    public final boolean parallelAxisHolds, uncentredAdditive, centredAdditive;
    OccupancyTensorResult(String op, DerivationProvenance p, String st, List<String> a, List<String> q, OccupancyBranch b, ChiReading r, Rational[] m, Rational[] w, Rational[] t, int[] in, boolean fc, boolean eq,
                          int[] amin, int[] amax, int[] neg, int[] aabs, boolean rev, boolean par, boolean unc, boolean cen) {
        super(op, p, st, a, q); this.branch = b; this.reading = r; this.matter = m; this.weyl = w; this.total = t; this.inertia = in; this.psd = in[1] == 0; this.frameCovariant = fc; this.selectorsEquivariant = eq;
        this.argminLambda = amin; this.argmaxLambda = amax; this.negativeSpace = neg; this.argminAbs = aabs; this.matterArgminReversed = rev;
        this.selectorsDisagree = !java.util.Arrays.equals(amin, amax) && !java.util.Arrays.equals(amin, aabs) && !java.util.Arrays.equals(amax, aabs) && neg.length > 0 && !java.util.Arrays.equals(neg, amin);
        this.parallelAxisHolds = par; this.uncentredAdditive = unc; this.centredAdditive = cen; }
    public static boolean isValid(OccupancyTensorResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { return baseValid() && branch != null && reading != null && total.length == matter.length && inertia[0] + inertia[1] + inertia[2] == total.length && frameCovariant && selectorsEquivariant
            && (branch != OccupancyBranch.POSITIVE_MEASURE || psd) && (branch != OccupancyBranch.SOURCE_FAITHFUL || provenance() != DerivationProvenance.NATIVE) && parallelAxisHolds && uncentredAdditive && !centredAdditive; }
    @Override protected void body(TypedJson j) { j.s("branch", branch.name()).s("reading", reading.name()).rr("matter", matter).rr("weyl", weyl).rr("total", total).ii("inertia", inertia).z("psd", psd).z("frame_covariant", frameCovariant)
            .z("selectors_equivariant", selectorsEquivariant).ii("argmin_lambda", argminLambda).ii("argmax_lambda", argmaxLambda).ii("negative_space", negativeSpace).ii("argmin_abs", argminAbs).z("selectors_disagree", selectorsDisagree)
            .z("matter_argmin_reversed", matterArgminReversed).z("parallel_axis_holds", parallelAxisHolds).z("uncentred_additive", uncentredAdditive).z("centred_additive", centredAdditive); }
}
