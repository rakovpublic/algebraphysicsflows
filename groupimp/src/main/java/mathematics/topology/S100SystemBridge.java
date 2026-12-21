package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.SymmetricTensorSelection;
import mathematics.numbers.Rational;
import mathematics.topology.EventResults.ConstraintPreservationResult;
import mathematics.topology.S100Results.*;

import java.util.*;

/**
 * Session 100 (T8076-T8105): reads the S100 occupancy / selection / product-region / reset objects off a typed {@link ConstrainedEvolutionSystem}. The spatial extents are the base-point
 * values of the extent variables (L_a = basePoint[extents[a]]); the content distribution of the source is SOURCE_INPUT_MISSING, so every occupancy object built from a system uses the
 * declared uniform-content hypothesis and is CONDITIONAL. Box coordinates are declared orthonormal for the spatial metric (g = I on the slice).
 */
public final class S100SystemBridge {
    private S100SystemBridge() {}
    public static final String UNIFORM = "uniform-content hypothesis (content distribution SOURCE_INPUT_MISSING)";
    public static Rational[] lengths(ConstrainedEvolutionSystem s) { if (!s.isValid()) throw MathFailure.invalid("system invalid: " + s.invalidReason());
        if (s.basePoint == null || s.extents == null || s.extents.length == 0) throw MathFailure.invalid("OCCUPANCY_DATA_ABSENT: the system has no extent base point");
        Rational[] L = new Rational[s.extents.length]; for (int a = 0; a < L.length; a++) { L[a] = s.basePoint[s.extents[a]]; if (L[a].signum() <= 0) throw MathFailure.invalid("OCCUPANCY_DATA_ABSENT: extent " + a + " not positive at the base point"); } return L; }
    static OccupancySelectionTheory.Model model(ConstrainedEvolutionSystem s) { return OccupancySelectionTheory.uniformBox(lengths(s)); }
    static int shortest(Rational[] L) { int a = 0; for (int i = 1; i < L.length; i++) if (L[i].compareTo(L[a]) < 0) a = i; return a; }

    public static S100Results.OccupancyTensorResult occupancy(String op, ConstrainedEvolutionSystem s) { return OccupancySelectionTheory.occupancy(op, model(s)); }
    public static SelectionSubspaceResult selection(String op, ConstrainedEvolutionSystem s) { Rational[] L = lengths(s); return OccupancySelectionTheory.selection(op, SymmetricTensorSelection.identity(L.length), OccupancySelectionTheory.tensor(model(s)), UNIFORM + " on system " + s.name, false); }
    public static SelectionCodimensionResult codimension(String op, ConstrainedEvolutionSystem s) { int n = lengths(s).length; return OccupancySelectionTheory.codimension(op, Math.min(2, n), Math.max(2, n)); }
    public static SelectionRuleComparison compare(String op, ConstrainedEvolutionSystem s) { return OccupancySelectionTheory.compare(op, model(s)); }
    public static ProductRegionResult productRegion(String op, ConstrainedEvolutionSystem s) { Rational[] L = lengths(s); return OccupancySelectionTheory.productBox(op, L, shortest(L)); }
    public static CapacityRatioResult fibreVolumeArea(String op, ConstrainedEvolutionSystem s) { Rational[] L = lengths(s); return CompactificationCascadeTheory.capacityRatio(op, L, shortest(L), 0); }
    public static MetricResetResult metricReset(String op, ConstrainedEvolutionSystem s) { Rational[] L = lengths(s); return OccupancySelectionTheory.metricReset(op, SymmetricTensorSelection.identity(L.length), OccupancySelectionTheory.tensor(model(s)), 0); }
    /** Constraint transport through the reset: preservation certificate on the post-fold carrier when one exists, otherwise the pre-fold certificate with the absence recorded. */
    public static ConstraintPreservationResult resetConstraintTransport(String op, ConstrainedEvolutionSystem s) { Object[] o = ConstrainedEvolutionTheory.postFold(s);
        ConstrainedEvolutionSystem target = o[0] == null ? s : (ConstrainedEvolutionSystem) o[0]; ConstraintPreservationResult r = ConstrainedEvolutionTheory.preservation(op, target);
        List<String> as = new ArrayList<>(r.assumptions()); as.add(o[0] == null ? "post-fold carrier absent (" + o[1] + "): certificate on the pre-fold system only; transport NOT_DERIVED" : "certificate on the post-fold carrier produced by the reset");
        Map<String, Object> c = new LinkedHashMap<>(r.certificate()); c.put("post_fold_carrier", o[0] != null); c.put("transport_derived", o[0] != null && r.z("preserved"));
        return new ConstraintPreservationResult(op, r.provenance(), r.status(), as, r.sourceQuotes(), c, r.hypotheses()); }
}
