package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.List;

/** Session 97 (T7566-T7569, T7576-T7581): typed result of the chi_k dimension analysis for one reading and one k. */
public final class ChiDimensionResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public final ChiReading reading; public final int k, spatialDim, boundaryDim, measureDim;
    /** length exponents: G_k, boundary measure A, the content S (entropy or mass), chi, matter density, Weyl invariant C^2, required c_W. */
    public final int expG, expA, expContent, expChi, expMatterDensity, expWeyl, expCw;
    public final boolean chiDimensionless, matterSummandConsistent, sourceClaimsDimensionless, cwDimensionless;
    /** comparator only: c_W = c~ * G_k^{expCw/(k-2)} (Planck length l_k = G_k^{1/(k-2)}); EXTERNAL_COMPARATOR, never enters the status. */
    public final Rational comparatorGExponent;
    ChiDimensionResult(String op, DerivationProvenance p, String status, List<String> a, List<String> q, ChiReading reading, int k, int spatialDim, int boundaryDim, int measureDim,
                       int expG, int expA, int expContent, int expChi, int expMatterDensity, int expWeyl, int expCw, boolean matterOk, boolean claims) {
        super(op, p, status, a, q); this.reading = reading; this.k = k; this.spatialDim = spatialDim; this.boundaryDim = boundaryDim; this.measureDim = measureDim; this.expG = expG; this.expA = expA;
        this.expContent = expContent; this.expChi = expChi; this.expMatterDensity = expMatterDensity; this.expWeyl = expWeyl; this.expCw = expCw; this.chiDimensionless = expChi == 0;
        this.matterSummandConsistent = matterOk; this.sourceClaimsDimensionless = claims; this.cwDimensionless = expCw == 0; this.comparatorGExponent = Rational.of(expCw, k - 2); }
    public static boolean isValid(ChiDimensionResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { return baseValid() && k >= 4 && boundaryDim == spatialDim - 1 && expG == k - 2 && chiDimensionless == (expChi == 0) && expWeyl == -4
            && (!status().startsWith("DIMENSION_CONSISTENT") || chiDimensionless && matterSummandConsistent) && (expChi == 0 || !status().startsWith("DIMENSION_CONSISTENT")); }
    @Override protected void body(TypedJson j) { j.s("reading", reading.name()).i("k", k).i("spatial_dim", spatialDim).i("boundary_dim", boundaryDim).i("measure_dim", measureDim).i("exp_G", expG).i("exp_A", expA)
            .i("exp_content", expContent).i("exp_chi", expChi).i("exp_matter_density", expMatterDensity).i("exp_weyl", expWeyl).i("exp_cW", expCw).z("chi_dimensionless", chiDimensionless)
            .z("matter_summand_consistent", matterSummandConsistent).z("source_claims_dimensionless", sourceClaimsDimensionless).z("cW_dimensionless", cwDimensionless).r("comparator_G_exponent", comparatorGExponent); }
}
