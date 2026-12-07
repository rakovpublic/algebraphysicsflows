package mathematics.numbers;

import mathematics.linear.RationalMatrix;

import java.io.Serializable;
import java.util.List;

/**
 * Exact audit of the finite spectral action built on the 128-coordinate
 * {@link FiniteDiracSpectralAction}.
 *
 * <p>The Dirac operator of that model is a signed permutation that swaps the two
 * {@code Z_2} blocks, hence {@code D^2 = I} and the kernel is trivial. The entire heat
 * kernel then follows deductively:</p>
 * <pre>
 *   Tr(e^{-t D^2}) = Tr(e^{-t} I) = 128 e^{-t}
 *                  = 128 sum_{n>=0} (-t)^n / n!.
 * </pre>
 * <p>The unweighted even spectral moments are 128; the actual Taylor coefficient
 * is {@code 128*(-1)^n/n!}, not a continuum Seeley-DeWitt coefficient. For a polynomial cutoff {@code f(x) = sum_k f_k x^k} the spectral action is</p>
 * <pre>
 *   Tr f(D^2 / Lambda^2) = 128 sum_k f_k Lambda^{-2k}.
 * </pre>
 *
 * <p>These are exact statements about this finite triple. They are <em>not</em> a
 * continuum heat-kernel expansion: the finite-dimensional heat trace is analytic
 * at zero (the series does not terminate), and its fixed-size four-dimensional
 * leading limit t^2 Tr(exp(-t D^2)) is zero. No continuum curvature invariants
 * are recovered without an additional refinement/scaling theorem. Orientability (a Hochschild cycle) and Poincar&eacute;
 * duality are not established by this class and are recorded as unimplemented in the
 * programme status rather than inferred from a green build.</p>
 */
public final class FiniteSpectralActionAudit implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final FiniteSpectralActionAudit MODEL =
            new FiniteSpectralActionAudit(FiniteDiracSpectralAction.model());

    private final FiniteDiracSpectralAction source;
    private final int dimension;
    private final RationalMatrix dirac;
    private final RationalMatrix diracSquared;
    private final RationalMatrix grading;
    private final RationalMatrix realStructure;

    private FiniteSpectralActionAudit(FiniteDiracSpectralAction source) {
        this.source = source;
        this.dimension = source.dimension();
        this.dirac = source.dirac();
        this.diracSquared = dirac.multiply(dirac);
        this.grading = source.gamma();
        this.realStructure = source.realStructure();
    }

    public static FiniteSpectralActionAudit model() { return MODEL; }
    public int dimension() { return dimension; }
    public RationalMatrix dirac() { return dirac; }
    public RationalMatrix diracSquared() { return diracSquared; }

    public boolean diracIsInvolution() { return diracSquared.equals(identity(dimension)); }

    public boolean diracIsSelfAdjoint() { return dirac.equals(dirac.transpose()); }

    public boolean gradingIsInvolution() {
        return grading.multiply(grading).equals(identity(dimension));
    }

    public boolean gradingAnticommutesWithDirac() {
        RationalMatrix sum = grading.multiply(dirac).add(dirac.multiply(grading));
        return sum.equals(zero(dimension));
    }

    public boolean realStructureIsInvolution() {
        return realStructure.multiply(realStructure).equals(identity(dimension));
    }

    public boolean realStructureCommutesWithDirac() {
        RationalMatrix difference = realStructure.multiply(dirac)
                .add(dirac.multiply(realStructure).scale(Rational.of(-1)));
        return difference.equals(zero(dimension));
    }

    public boolean realStructureAnticommutesWithGrading() {
        RationalMatrix sum = realStructure.multiply(grading).add(grading.multiply(realStructure));
        return sum.equals(zero(dimension));
    }

    /** Because {@code D^2 = I}, the only kernel vector is zero. */
    public boolean hasTrivialKernel() { return diracIsInvolution(); }

    /** {@code Tr(D^m)}: zero for odd m, 128 for even m. */
    public Rational traceOfPower(int exponent) {
        if (exponent < 0) throw new IllegalArgumentException("exponent must be non-negative");
        return exponent % 2 == 0 ? Rational.of(dimension) : Rational.ZERO;
    }

    /** Coefficient of {@code t^n} in {@code Tr(e^{-t D^2}) = 128 e^{-t}}. */
    public Rational heatTraceSeriesCoefficient(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        Rational value = Rational.of(dimension);
        for (int k = 1; k <= n; k++) {
            value = value.multiply(Rational.of(-1)).divide(Rational.of(k));
        }
        return value;
    }

    /**
     * Legacy name: returns the unweighted moment Tr(D^(2n)), NOT a Taylor or
     * continuum Seeley-DeWitt coefficient. Kept unchanged for API compatibility.
     * Use heatTraceSeriesCoefficient for the finite Taylor coefficient.
     */
    @Deprecated
    public Rational seeleyDeWittCoefficient(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        return Rational.of(dimension);
    }

    public double heatTrace(double t) { return dimension * Math.exp(-t); }

    /** Truncated exact heat trace at rational {@code t}, using {@code terms} terms. */
    public Rational truncatedHeatTrace(Rational t, int terms) {
        if (terms <= 0) throw new IllegalArgumentException("terms must be positive");
        Rational sum = Rational.ZERO;
        Rational term = Rational.of(dimension);
        for (int n = 0; n < terms; n++) {
            sum = sum.add(term);
            term = term.multiply(t.negate()).divide(Rational.of(n + 1));
        }
        return sum;
    }

    /**
     * {@code Tr f(D^2 / Lambda^2)} for a rational polynomial cutoff. The computation
     * multiplies the actual matrix {@code D^2} at every step; it does not replace it by
     * the identity by hand.
     */
    public Rational spectralAction(List<Rational> coefficients, Rational scale) {
        if (coefficients.isEmpty()) throw new IllegalArgumentException("a cutoff is required");
        if (scale.signum() == 0) throw new IllegalArgumentException("scale must be non-zero");
        Rational inverseScaleSquared = Rational.ONE.divide(scale.multiply(scale));
        RationalMatrix operator = identity(dimension).scale(coefficients.get(0));
        RationalMatrix power = identity(dimension);
        for (int k = 1; k < coefficients.size(); k++) {
            power = power.multiply(diracSquared).scale(inverseScaleSquared);
            if (coefficients.get(k).signum() != 0) {
                operator = operator.add(power.scale(coefficients.get(k)));
            }
        }
        return operator.trace();
    }

    /** The closed form {@code 128 sum_k f_k Lambda^{-2k}}. */
    public Rational spectralActionClosedForm(List<Rational> coefficients, Rational scale) {
        if (coefficients.isEmpty()) throw new IllegalArgumentException("a cutoff is required");
        if (scale.signum() == 0) throw new IllegalArgumentException("scale must be non-zero");
        Rational inverseScaleSquared = Rational.ONE.divide(scale.multiply(scale));
        Rational sum = Rational.ZERO;
        Rational power = Rational.ONE;
        for (int k = 0; k < coefficients.size(); k++) {
            sum = sum.add(coefficients.get(k).multiply(power));
            power = power.multiply(inverseScaleSquared);
        }
        return Rational.of(dimension).multiply(sum);
    }

    /** The spectral moment {@code Tr(D^{2n}) / Lambda^{2n}} of the finite operator. */
    public Rational moment(int n, Rational scale) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        if (scale.signum() == 0) throw new IllegalArgumentException("scale must be non-zero");
        Rational denominator = Rational.ONE;
        for (int k = 0; k < 2 * n; k++) denominator = denominator.multiply(scale);
        return traceOfPower(2 * n).divide(denominator);
    }

    /** Squared coordinate Frobenius norm of D_phi-D_phi^t, computed from the
     * actual legacy fluctuation. Zero is necessary for a real finite spectral
     * Dirac operator. The existing Higgs ansatz gives 512*phi^2, so its negative
     * quadratic trace term is not a physical self-adjoint spectral-action Higgs
     * derivation. Legacy matrices and trace APIs are not silently replaced.
     */
    public Rational fluctuationSelfAdjointDefect(Rational phi) {
        RationalMatrix a=source.fluctuated(phi),defect=a.subtract(a.transpose());
        Rational norm=Rational.ZERO;
        for(int r=0;r<dimension;r++) for(int c=0;c<dimension;c++) norm=norm.add(defect.get(r,c).pow(2));
        return norm;
    }
    public FiniteDiracSpectralAction source() { return source; }

    private static RationalMatrix identity(int size) {
        Rational[][] entries = new Rational[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                entries[i][j] = i == j ? Rational.ONE : Rational.ZERO;
            }
        }
        return new RationalMatrix(entries);
    }

    private static RationalMatrix zero(int size) {
        Rational[][] entries = new Rational[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) entries[i][j] = Rational.ZERO;
        }
        return new RationalMatrix(entries);
    }
}
