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
    /** Only the declared uniform-box comparator may infer an occupancy axis from extents. No tied choice. */
    static int uniformBoxComparatorAxis(Rational[] L) { int a = 0; boolean tie = false;
        for (int i = 1; i < L.length; i++) { int cmp = L[i].compareTo(L[a]); if (cmp < 0) { a = i; tie = false; } else if (cmp == 0) tie = true; }
        if (tie) throw MathFailure.invalid("SELECTION_UNDERDETERMINED[uniform-box comparator has tied shortest axes; no source tie-break]");
        return a; }

    public static S100Results.OccupancyTensorResult occupancy(String op, ConstrainedEvolutionSystem s) { return OccupancySelectionTheory.occupancy(op, model(s)); }
    public static SelectionSubspaceResult selection(String op, ConstrainedEvolutionSystem s) { Rational[] L = lengths(s); return OccupancySelectionTheory.selection(op, SymmetricTensorSelection.identity(L.length), OccupancySelectionTheory.tensor(model(s)), UNIFORM + " on system " + s.name, false); }
    public static SelectionCodimensionResult codimension(String op, ConstrainedEvolutionSystem s) { int n = lengths(s).length; return OccupancySelectionTheory.codimension(op, Math.min(2, n), Math.max(2, n)); }
    public static SelectionRuleComparison compare(String op, ConstrainedEvolutionSystem s) { return OccupancySelectionTheory.compare(op, model(s)); }
    public static ProductRegionResult productRegion(String op, ConstrainedEvolutionSystem s) { Rational[] L = lengths(s);
        ProductRegionResult r = OccupancySelectionTheory.productBox(op, L, uniformBoxComparatorAxis(L));
        Map<String, Object> c = new LinkedHashMap<>(r.certificate()); c.put("selector_kind", "UNIFORM_BOX_COMPARATOR"); c.put("source_axis_derived", false);
        List<String> as = new ArrayList<>(r.assumptions()); as.add(UNIFORM + "; uniform central second-moment kernel; shortest axis is comparator-only");
        return new ProductRegionResult(op, DerivationProvenance.EXTERNAL_COMPARATOR, "UNIFORM_BOX_COMPARATOR[" + r.status() + "]", as, r.sourceQuotes(), c, r.hypotheses()); }
    public static CapacityRatioResult fibreVolumeArea(String op, ConstrainedEvolutionSystem s) { Rational[] L = lengths(s);
        CapacityRatioResult r = CompactificationCascadeTheory.capacityRatio(op, L, uniformBoxComparatorAxis(L), 0);
        Map<String, Object> c = new LinkedHashMap<>(r.certificate()); c.put("selector_kind", "UNIFORM_BOX_COMPARATOR"); c.put("source_axis_derived", false);
        List<String> as = new ArrayList<>(r.assumptions()); as.add(UNIFORM + "; uniform central second-moment kernel; shortest axis is comparator-only");
        return new CapacityRatioResult(op, DerivationProvenance.EXTERNAL_COMPARATOR, "UNIFORM_BOX_COMPARATOR[" + r.status() + "]", as, r.sourceQuotes(), c, r.hypotheses()); }
    public static MetricResetResult metricReset(String op, ConstrainedEvolutionSystem s) { Rational[] L = lengths(s); return OccupancySelectionTheory.metricReset(op, SymmetricTensorSelection.identity(L.length), OccupancySelectionTheory.tensor(model(s)), 0); }
    /** S101 C71: no pre-state fallback; post-state vector-field tangency is not reset-ideal transport. */
    public static ConstraintPreservationResult resetConstraintTransport(String op, ConstrainedEvolutionSystem s) { Object[] o = ConstrainedEvolutionTheory.postFold(s);
        CertifiedResult.C c = CertifiedResult.c().put("post_fold_carrier", o[0] != null).put("pre_fold_used_as_post_fold", false).put("transport_derived", false).put("preserved", false);
        List<String> as = new ArrayList<>(); as.add("reset pullback/constraint-module transport certificate required independently of between-event tangency");
        if (o[0] == null) as.add("post-fold carrier absent: " + o[1]);
        else { ConstraintPreservationResult post = ConstrainedEvolutionTheory.preservation(op, (ConstrainedEvolutionSystem) o[0]);
            c.put("post_fold_tangency_status", post.status()).put("post_fold_tangency_preserved", post.z("preserved")).put("post_fold_tangency_hash", post.resultHash());
            as.add("post-fold comparator tangency tested only on the actual post-fold carrier; not an ideal pullback certificate"); }
        return new ConstraintPreservationResult(op, DerivationProvenance.CONDITIONAL, "RESET_TRANSPORT_NOT_DERIVED[" + (o[0] == null ? "post-fold carrier absent" : "post-fold comparator exists, but reset ideal/module transport is absent") + "]",
                as, Collections.singletonList("Q99-3.7.1b"), c.map(), CertifiedResult.h().na("reset ideal/module transport").map()); }
}
