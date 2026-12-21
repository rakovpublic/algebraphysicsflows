package mathematics.topology;

import mathematics.calculus.MultivariatePolynomial;
import mathematics.core.MathFailure;
import mathematics.jordan.PolynomialIdealCertificates;
import mathematics.linear.ExactMatrices;
import mathematics.numbers.Rational;

import java.io.Serializable;
import java.util.*;

/**
 * Session 99 (AD-206, T7906/T7907): carrier of ConstrainedEvolutionEventAlgebra. An exact constrained evolution system over Q:
 * state coordinates with dimension labels K_{d,m}; the spatial configuration X_D (extent coordinates) with its fibration and provenance, or ABSENT; polynomial constraints h_j with
 * provenance; a polynomial vector field F (autonomous in log time, or non-autonomous with the time as the last variable and an explicit denominator) with provenance, or ABSENT;
 * a kinetic metric on the rate coordinates with provenance; a saturation functional chi = N/Dn (rational) with provenance; optional source-defined directional saturation data;
 * candidate reset maps R_{D,q} (each with provenance; comparators are never the native reset); the source rank rule q_source (HARD_CORE, a source assertion) or NOT_APPLICABLE;
 * the relaxation datum; an admissible base point. The constraint-preservation certificates L_F h_j in (h) are computed at construction (cofactors / Groebner normal form, or an explicit
 * failure record). The domain predicate {@link #isValid} is executable: dimensions, polynomial constraints over Q, provenance on every component, F defined (or typed ABSENT), the base
 * point on C_D, preservation certificates present.
 */
public final class ConstrainedEvolutionSystem implements Serializable {
    private static final long serialVersionUID = 1L;

    /** One component with its provenance (null provenance = typed ABSENT with a reason in status). */
    public static final class Part implements Serializable { private static final long serialVersionUID = 1L;
        public final DerivationProvenance provenance; public final String status; public final List<String> quotes;
        public Part(DerivationProvenance p, String status, String... quotes) { if (status == null || status.isEmpty()) throw MathFailure.invalid("component status required"); this.provenance = p; this.status = status; this.quotes = Collections.unmodifiableList(Arrays.asList(quotes)); }
        public static Part absent(String reason, String... quotes) { return new Part(null, "ABSENT[" + reason + "]", quotes); }
        public boolean absent() { return provenance == null; }
        public String label() { return absent() ? status : provenance + ":" + status; }
        @Override public String toString() { return label(); } }

    /** Flow structure read off F (verified, not supplied): rates constant on C_D and extents with a_i' = h_i a_i. */
    public enum TimeForm { LOG_TIME_AUTONOMOUS, PROPER_TIME_NONAUTONOMOUS, NONE }

    /** Candidate reset / quotient map R_{D,q}: Sigma_D -> C_{D-q}. The spatial part is a rational linear map on spatial log-coordinates (rows = codomain spatial coordinates);
     *  q_event is computed from it as the fibre dimension n - rank (coordinate-free). The full map on Kasner data is given by the axes of a circle/torus reduction (KK comparator). */
    public static final class ResetMap implements Serializable { private static final long serialVersionUID = 1L;
        public final String name; public final Part part; public final int domainSpatialDim; public final Rational[][] spatialJacobian; public final int[] foldedAxes; public final List<Rational[][]> strata;
        public ResetMap(String name, Part part, int domainSpatialDim, Rational[][] spatialJacobian, int[] foldedAxes, List<Rational[][]> strata) {
            if (part == null) throw MathFailure.invalid("reset map provenance required"); this.name = name; this.part = part; this.domainSpatialDim = domainSpatialDim; this.spatialJacobian = spatialJacobian == null ? null : ExactMatrices.copy(spatialJacobian);
            this.foldedAxes = foldedAxes == null ? null : foldedAxes.clone(); List<Rational[][]> s = new ArrayList<>(); if (strata != null) for (Rational[][] m : strata) s.add(ExactMatrices.copy(m)); this.strata = Collections.unmodifiableList(s);
            if (spatialJacobian != null) for (Rational[] r : spatialJacobian) if (r.length != domainSpatialDim) throw MathFailure.invalid("spatial Jacobian columns = domain spatial dimension"); }
        public boolean present() { return !part.absent() && spatialJacobian != null; } }

    /** Source-defined directional saturation data: per-direction functionals chi_a = num_a / den_a (rational in the state) with a transformation law. */
    public static final class DirectionalData implements Serializable { private static final long serialVersionUID = 1L;
        public final List<MultivariatePolynomial> num, den; public final String transformationLaw;
        public DirectionalData(List<MultivariatePolynomial> num, List<MultivariatePolynomial> den, String law) { if (num.size() != den.size() || num.isEmpty()) throw MathFailure.invalid("directional data: one functional per direction"); if (law == null || law.isEmpty()) throw MathFailure.invalid("transformation law required");
            this.num = Collections.unmodifiableList(new ArrayList<>(num)); this.den = Collections.unmodifiableList(new ArrayList<>(den)); this.transformationLaw = law; } }

    public final String name; public final int d, m; public final List<String> variables;
    public final int[] extents, rates, scalarRates; public final Part spatial;
    public final List<MultivariatePolynomial> constraints; public final List<String> constraintNames; public final List<Part> constraintParts;
    public final MultivariatePolynomial[] field; public final MultivariatePolynomial fieldDenominator; public final TimeForm timeForm; public final Part fieldPart;
    public final Rational[][] kineticMetric; public final Part metricPart; public final String metricDerivation;
    public final MultivariatePolynomial chiNum, chiDen; public final Part chiPart;
    public final DirectionalData directional; public final Part directionalPart;
    public final List<ResetMap> resets; public final ResetMap nativeReset;
    public final Integer qSource; public final Part qSourcePart; public final Part relaxationPart;
    public final Rational[] basePoint;
    /** Family tag used by builders to construct reset images (e.g. KASNER_SCALAR for the GR_BULK Bianchi-I/Kasner-scalar system); content transport f_i, gamma_i per stage (FIXTURE) or null. */
    public final String family; public final Rational[] contentTransport; public final Part contentTransportPart;
    public final List<PolynomialIdealCertificates.Certificate> preservation;

    private ConstrainedEvolutionSystem(Builder b) {
        name = b.name; d = b.d; m = b.m; variables = Collections.unmodifiableList(new ArrayList<>(b.variables)); extents = b.extents == null ? null : b.extents.clone(); rates = b.rates == null ? null : b.rates.clone(); scalarRates = b.scalarRates == null ? new int[0] : b.scalarRates.clone(); spatial = b.spatial;
        constraints = Collections.unmodifiableList(new ArrayList<>(b.constraints)); constraintNames = Collections.unmodifiableList(new ArrayList<>(b.constraintNames)); constraintParts = Collections.unmodifiableList(new ArrayList<>(b.constraintParts));
        field = b.field == null ? null : b.field.clone(); fieldDenominator = b.fieldDenominator; timeForm = b.timeForm; fieldPart = b.fieldPart;
        kineticMetric = b.kineticMetric == null ? null : ExactMatrices.copy(b.kineticMetric); metricPart = b.metricPart; metricDerivation = b.metricDerivation;
        chiNum = b.chiNum; chiDen = b.chiDen; chiPart = b.chiPart; directional = b.directional; directionalPart = b.directionalPart;
        resets = Collections.unmodifiableList(new ArrayList<>(b.resets)); nativeReset = b.nativeReset; qSource = b.qSource; qSourcePart = b.qSourcePart; relaxationPart = b.relaxationPart; basePoint = b.basePoint == null ? null : b.basePoint.clone(); family = b.family == null ? "DECLARED" : b.family; contentTransport = b.contentTransport == null ? null : b.contentTransport.clone(); contentTransportPart = b.contentTransportPart;
        preservation = Collections.unmodifiableList(certify()); }

    public int n() { return extents == null ? 0 : extents.length; }
    public int nvars() { return variables.size(); }
    /** Number of polynomial variables (state plus time for a non-autonomous field). */
    public int polyVars() { return timeForm == TimeForm.PROPER_TIME_NONAUTONOMOUS ? nvars() + 1 : nvars(); }
    public String label() { return "K_{" + d + "," + m + "}"; }

    /** Lie derivative L_F f (numerator over the field denominator). */
    public MultivariatePolynomial lie(MultivariatePolynomial f) { if (field == null) throw MathFailure.undefined("vector field ABSENT: " + fieldPart.status); MultivariatePolynomial s = MultivariatePolynomial.constant(polyVars(), Rational.ZERO);
        for (int i = 0; i < nvars(); i++) s = s.add(f.partial(i).multiply(field[i])); if (timeForm == TimeForm.PROPER_TIME_NONAUTONOMOUS) s = s.add(f.partial(nvars()).multiply(fieldDenominator)); return s; }
    MultivariatePolynomial lift(MultivariatePolynomial h) { if (h.variableCount() == polyVars()) return h; Map<List<Integer>, Rational> o = new LinkedHashMap<>(); for (Map.Entry<List<Integer>, Rational> e : h.coefficients().entrySet()) { List<Integer> k = new ArrayList<>(e.getKey()); while (k.size() < polyVars()) k.add(0); o.put(k, e.getValue()); } return new MultivariatePolynomial(polyVars(), o); }
    private List<PolynomialIdealCertificates.Certificate> certify() { List<PolynomialIdealCertificates.Certificate> o = new ArrayList<>(); if (field == null) return o; List<MultivariatePolynomial> gens = new ArrayList<>(); for (MultivariatePolynomial h : constraints) gens.add(lift(h));
        for (MultivariatePolynomial h : constraints) o.add(PolynomialIdealCertificates.certify(gens, lie(lift(h)))); return o; }
    public boolean preserved() { if (field == null) return false; for (PolynomialIdealCertificates.Certificate c : preservation) if (!c.member) return false; return true; }
    public boolean onConstraints(Rational[] x) { for (MultivariatePolynomial h : constraints) if (h.evaluate(new mathematics.linear.RationalVector(x)).signum() != 0) return false; return true; }

    /** Executable domain predicate (never trivially true). */
    public boolean isValid() { return invalidReason() == null; }
    public String invalidReason() {
        if (name == null || variables.isEmpty()) return "no state"; if (d < 2 || m < 0) return "dimension labels";
        if (spatial == null || fieldPart == null || metricPart == null || chiPart == null || directionalPart == null || qSourcePart == null || relaxationPart == null) return "provenance missing for a component";
        if (constraints.size() != constraintParts.size() || constraints.size() != constraintNames.size()) return "constraint provenance missing";
        for (Part p : constraintParts) if (p == null || p.absent()) return "constraint without provenance";
        for (MultivariatePolynomial h : constraints) if (h.variableCount() != nvars()) return "constraint not polynomial in the state variables";
        if (!spatial.absent()) { if (extents == null || extents.length != d - 1) return "spatial extents must be d - 1 coordinates"; for (int i : extents) if (i < 0 || i >= nvars()) return "extent index"; }
        if (rates != null) { if (extents == null || rates.length != extents.length) return "rates pair with extents"; for (int i : rates) if (i < 0 || i >= nvars()) return "rate index"; }
        if (scalarRates.length != m) return "scalar rates = m"; for (int i : scalarRates) if (i < 0 || i >= nvars()) return "scalar rate index";
        if (field == null) { if (!fieldPart.absent()) return "vector field present in provenance but missing"; }
        else { if (fieldPart.absent()) return "vector field marked ABSENT but supplied"; if (field.length != nvars()) return "vector field dimension"; for (MultivariatePolynomial f : field) if (f.variableCount() != polyVars()) return "vector field variables";
            if (timeForm == TimeForm.NONE) return "time form"; if (fieldDenominator == null || fieldDenominator.isZero() || fieldDenominator.variableCount() != polyVars()) return "field denominator"; if (preservation.size() != constraints.size()) return "preservation certificates missing"; }
        if (kineticMetric != null) { if (metricPart.absent()) return "metric without provenance"; if (!ExactMatrices.symmetric(kineticMetric)) return "metric not symmetric"; int k = (rates == null ? 0 : rates.length) + m; if (kineticMetric.length != k) return "metric acts on the rate coordinates (h, w)"; }
        else if (!metricPart.absent()) return "metric provenance without metric";
        if (chiNum == null) { if (!chiPart.absent()) return "saturation functional missing"; } else if (chiPart.absent() || chiDen == null || chiDen.isZero() || chiNum.variableCount() != nvars() || chiDen.variableCount() != nvars()) return "saturation functional";
        if (directional == null) { if (!directionalPart.absent()) return "directional data missing"; } else if (directionalPart.absent()) return "directional data without provenance";
        if (qSource != null && (qSource < 1 || qSourcePart.provenance != DerivationProvenance.HARD_CORE)) return "q_source must be a HARD_CORE source assertion";
        for (ResetMap r : resets) if (r == null || r.part == null) return "reset map provenance"; else if (r.spatialJacobian != null && (extents == null || r.domainSpatialDim != extents.length)) return "reset map domain";
        if (nativeReset != null && nativeReset.present() && nativeReset.part.provenance != DerivationProvenance.NATIVE && nativeReset.part.provenance != DerivationProvenance.DERIVED) return "native reset must be NATIVE/DERIVED (comparators are separate)";
        if (contentTransport != null && (contentTransportPart == null || contentTransport.length % 2 != 0)) return "content transport (f_i, gamma_i) pairs with provenance";
        if (basePoint != null) { if (basePoint.length != nvars()) return "base point dimension"; if (!onConstraints(basePoint)) return "base point not on C_D"; }
        return null; }

    // --------------------------------------------------------------------------------------------------- builder
    public static Builder builder(String name, int d, int m, List<String> variables) { return new Builder(name, d, m, variables); }
    public static final class Builder {
        final String name; final int d, m; final List<String> variables; int[] extents, rates, scalarRates; Part spatial;
        final List<MultivariatePolynomial> constraints = new ArrayList<>(); final List<String> constraintNames = new ArrayList<>(); final List<Part> constraintParts = new ArrayList<>();
        MultivariatePolynomial[] field; MultivariatePolynomial fieldDenominator; TimeForm timeForm = TimeForm.NONE; Part fieldPart; Rational[][] kineticMetric; Part metricPart; String metricDerivation;
        MultivariatePolynomial chiNum, chiDen; Part chiPart; DirectionalData directional; Part directionalPart; final List<ResetMap> resets = new ArrayList<>(); ResetMap nativeReset; Integer qSource; Part qSourcePart, relaxationPart; Rational[] basePoint; String family; Rational[] contentTransport; Part contentTransportPart;
        Builder(String name, int d, int m, List<String> variables) { this.name = name; this.d = d; this.m = m; this.variables = new ArrayList<>(variables); }
        public Builder spatial(int[] extents, int[] rates, int[] scalarRates, Part p) { this.extents = extents; this.rates = rates; this.scalarRates = scalarRates; this.spatial = p; return this; }
        public Builder constraint(String nm, MultivariatePolynomial h, Part p) { constraintNames.add(nm); constraints.add(h); constraintParts.add(p); return this; }
        public Builder field(MultivariatePolynomial[] f, MultivariatePolynomial denominator, TimeForm form, Part p) { field = f; fieldDenominator = denominator; timeForm = form; fieldPart = p; return this; }
        public Builder metric(Rational[][] g, Part p, String derivation) { kineticMetric = g; metricPart = p; metricDerivation = derivation; return this; }
        public Builder chi(MultivariatePolynomial num, MultivariatePolynomial den, Part p) { chiNum = num; chiDen = den; chiPart = p; return this; }
        public Builder directional(DirectionalData dd, Part p) { directional = dd; directionalPart = p; return this; }
        public Builder reset(ResetMap r) { resets.add(r); return this; }
        public Builder nativeReset(ResetMap r) { nativeReset = r; return this; }
        public Builder qSource(Integer q, Part p) { qSource = q; qSourcePart = p; return this; }
        public Builder relaxation(Part p) { relaxationPart = p; return this; }
        public Builder base(Rational[] x) { basePoint = x; return this; }
        public Builder family(String f) { family = f; return this; }
        public Builder contentTransport(Rational[] fg, Part p) { contentTransport = fg; contentTransportPart = p; return this; }
        public ConstrainedEvolutionSystem build() { return new ConstrainedEvolutionSystem(this); } }
    @Override public String toString() { return "ConstrainedEvolutionSystem[" + name + ", " + label() + ", vars " + variables.size() + "]"; }
}
