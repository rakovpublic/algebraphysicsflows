package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.List;

/** Session 97 (T7624-T7630): typed result of a rank-q quotient of a convex region (box, zonotope, ellipsoid) along a q-dimensional subspace W. */
public final class QuotientLawResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public enum Shape { BOX, ZONOTOPE, ELLIPSOID }
    public final Shape shape; public final int n, q; public final int[] subspace;
    /** box / zonotope: n- and (n - q)-volumes; ellipsoid: det A and det(U^T A U) (volumes up to the unit-ball constants omega_n, omega_{n-q}, squared). */
    public final Rational preVolume, postVolume; public final Rational areaPre, areaPost, areaRatio; public final boolean areaExact, closedFormHolds, determinantIdentityHolds;
    /** zonotope boundary measures as 2 * sum sqrt(radicand); the radicands of the pre (n) and post (n - q) regions. */
    public final Rational[] radicandsPre, radicandsPost;
    QuotientLawResult(String op, DerivationProvenance p, String st, List<String> a, List<String> qs, Shape shape, int n, int q, int[] w, Rational v, Rational vp, Rational ap, Rational app, Rational ar, boolean exact, boolean closed, boolean det, Rational[] rp, Rational[] rpp) {
        super(op, p, st, a, qs); this.shape = shape; this.n = n; this.q = q; this.subspace = w; this.preVolume = v; this.postVolume = vp; this.areaPre = ap; this.areaPost = app; this.areaRatio = ar; this.areaExact = exact;
        this.closedFormHolds = closed; this.determinantIdentityHolds = det; this.radicandsPre = rp; this.radicandsPost = rpp; }
    public static boolean isValid(QuotientLawResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { if (!baseValid() || q < 1 || q > n - 1) return false; switch (shape) { case BOX: return areaExact && closedFormHolds && areaRatio.equals(areaPre.divide(areaPost));
        case ZONOTOPE: return preVolume.signum() > 0 && (!areaExact || areaRatio.equals(areaPre.divide(areaPost))); default: return determinantIdentityHolds && !areaExact; } }
    @Override protected void body(TypedJson j) { j.s("shape", shape.name()).i("n", n).i("q", q).ii("subspace", subspace).r("pre_volume", preVolume).r("post_volume", postVolume).r("area_pre", areaPre).r("area_post", areaPost)
            .r("area_ratio", areaRatio).z("area_exact", areaExact).z("closed_form_holds", closedFormHolds).z("determinant_identity_holds", determinantIdentityHolds).rr("radicands_pre", radicandsPre).rr("radicands_post", radicandsPost); }
}
