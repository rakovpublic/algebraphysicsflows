package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.core.MathFailure;
import mathematics.linear.RationalVector;
import mathematics.topology.ConstrainedEvolutionSystem;
import mathematics.topology.ConstrainedEvolutionTheory;

/**
 * Session 99 (T7906-T7925, mandatory new algebra): ConstrainedEvolutionEventAlgebra. Carrier: {@link ConstrainedEvolutionSystem} - a typed constrained evolution system (configuration
 * variables, polynomial constraints, rational vector field with time form, kinetic metric, saturation functional, directional data, reset maps), every part with its own provenance; the
 * predicate checks dimensions, constraint/field consistency and that each weak provenance carries an assumption. Operations call {@link ConstrainedEvolutionTheory} (constraint manifold,
 * preservation certificates, kinetic metric, constrained linearisation, exact flow, saturation, trigger surface, spatial fibration, directional saturation, transversality, fold direction,
 * reset, post-fold carrier, relaxation, re-trigger, event sequence, simultaneous rank). Generic GR constructors only; no CCDR scenario is built here (the CCDR I3 builder is registered
 * in {@link CCDRFinitePathSession99Operations}).
 */
public final class ConstrainedEvolutionEventAlgebra extends ConcreteAlgebra<ConstrainedEvolutionSystem> {
    public final Algebra<ConstrainedEvolutionTheory.HitTangentRequest> hitTangentInputs;
    public final Algebra<ConstrainedEvolutionTheory.HitTangent> hitTangents;

    public ConstrainedEvolutionEventAlgebra(ConcreteMathematics m) {
        super(m.ccdrFinitePaths.session99.system, m.unit);
        CCDRFinitePathSession99Operations.Carriers c = m.ccdrFinitePaths.session99;
        // generic constructors (GR bulk / comparators): kind 1 K_{D,m}, kind 3 Bianchi II, kind 4 proper time
        unary("kasner-scalar-system", m.finiteVectors.algebra(), algebra(), true, v -> kind(v, 1));
        unary("bianchi-ii-system", m.finiteVectors.algebra(), algebra(), true, v -> kind(v, 3));
        unary("proper-time-system", m.finiteVectors.algebra(), algebra(), true, v -> kind(v, 4));
        unary("constraint-manifold", algebra(), c.manifold, true, s -> ConstrainedEvolutionTheory.constraintManifold("constraint-manifold", s));
        unary("constraint-preservation", algebra(), c.preservation, true, s -> ConstrainedEvolutionTheory.preservation("constraint-preservation", s));
        unary("kinetic-metric", algebra(), c.kinetic, true, s -> ConstrainedEvolutionTheory.kineticMetric("kinetic-metric", s));
        unary("constrained-hessian", algebra(), c.hessian, true, s -> ConstrainedEvolutionTheory.constrainedHessian("constrained-hessian", s));
        unary("flow", algebra(), c.flow, true, s -> ConstrainedEvolutionTheory.flow("flow", s));
        unary("saturation", algebra(), c.saturation, true, s -> ConstrainedEvolutionTheory.saturation("saturation", s));
        unary("trigger-surface", algebra(), c.trigger, true, s -> ConstrainedEvolutionTheory.triggerSurface("trigger-surface", s));
        unary("spatial-fibration", algebra(), c.fibration, true, s -> ConstrainedEvolutionTheory.spatialFibration("spatial-fibration", s));
        unary("directional-saturation", algebra(), c.directional, true, s -> ConstrainedEvolutionTheory.directionalSaturation("directional-saturation", s));
        unary("transversality", algebra(), c.transversality, true, s -> ConstrainedEvolutionTheory.transversality("transversality", s));
        unary("fold-direction", algebra(), c.direction, true, s -> ConstrainedEvolutionTheory.foldDirection("fold-direction", s));
        unary("reset-map", algebra(), c.reset, true, s -> ConstrainedEvolutionTheory.resetMap("reset-map", s));
        unary("post-fold-carrier", algebra(), c.postFold, true, s -> ConstrainedEvolutionTheory.postFoldCarrier("post-fold-carrier", s));
        unary("relaxation", algebra(), c.relaxation, true, s -> ConstrainedEvolutionTheory.relaxation("relaxation", s));
        unary("retrigger", algebra(), c.retrigger, true, s -> ConstrainedEvolutionTheory.retrigger("retrigger", s));
        unary("event-sequence", algebra(), c.sequence, true, s -> ConstrainedEvolutionTheory.eventSequence("event-sequence", s));
        unary("simultaneous-rank", algebra(), c.simultaneous, true, s -> ConstrainedEvolutionTheory.simultaneousRank("simultaneous-rank", s));
        // Session 100 groups (T8076-T8105): SpatialFibration, OccupancySelection, FirstHit, ResetMap, ConstraintPreservation (S99 operations unchanged)
        CCDRFinitePathSession100Operations.Carriers c100 = m.ccdrFinitePaths.session100;
        unary("product-region-decomposition", algebra(), c100.product, true, s -> mathematics.topology.S100SystemBridge.productRegion("product-region-decomposition", s));
        unary("fibre-volume-area", algebra(), c100.capacity, true, s -> mathematics.topology.S100SystemBridge.fibreVolumeArea("fibre-volume-area", s));
        unary("occupancy-tensor", algebra(), c100.occupancy, true, s -> mathematics.topology.S100SystemBridge.occupancy("occupancy-tensor", s));
        unary("selection-subspace", algebra(), c100.selection, true, s -> mathematics.topology.S100SystemBridge.selection("selection-subspace", s));
        unary("selection-codimension", algebra(), c100.codim, true, s -> mathematics.topology.S100SystemBridge.codimension("selection-codimension", s));
        unary("selection-rule-compare", algebra(), c100.rules, true, s -> mathematics.topology.S100SystemBridge.compare("selection-rule-compare", s));
        unary("event-transversality", algebra(), c100.firstHit, true, s -> mathematics.topology.OccupancySelectionTheory.firstHit("event-transversality", s));
        unary("first-hit", algebra(), c100.firstHit, true, s -> mathematics.topology.OccupancySelectionTheory.firstHit("first-hit", s));
        hitTangentInputs=carrier("OrbitFirstHitTangentInputS132",ConstrainedEvolutionTheory.HitTangentRequest.class,
                "Actual declared orbit with perturbation of the cleared trigger polynomial",x->x!=null&&x.valid());
        hitTangents=carrier("OrbitFirstHitTangentS132",ConstrainedEvolutionTheory.HitTangent.class,
                "Conditional derivative of the first isolated simple rational orbit root",x->x!=null&&x.valid());
        unary("orbit-first-hit-tangent-s132",hitTangentInputs,hitTangents,true,ConstrainedEvolutionTheory::differentiateHit);
        unary("trigger-reached", algebra(), c100.firstHit, true, s -> mathematics.topology.OccupancySelectionTheory.firstHit("trigger-reached", s));
        unary("fold-reset-map", algebra(), c.reset, true, s -> ConstrainedEvolutionTheory.resetMap("fold-reset-map", s));
        unary("metric-projection-reset", algebra(), c100.reset, true, s -> mathematics.topology.S100SystemBridge.metricReset("metric-projection-reset", s));
        unary("reset-constraint-transport", algebra(), c.preservation, true, s -> mathematics.topology.S100SystemBridge.resetConstraintTransport("reset-constraint-transport", s));
        law("Session 100: occupancy-tensor / selection-* read the extents L_a = basePoint[extents[a]] under the declared uniform-content hypothesis (content distribution SOURCE_INPUT_MISSING): CONDITIONAL; directional saturation data stay ABSENT.");
        law("Session 100: metric-projection-reset uses the SINGLE completion (q_metric = 1); the PROJECTOR completion is reported by fold-metric-reset; neither is adopted (AD-220).");
        law("Constraint preservation is certified only by exact ideal-membership certificates L_F h_j = sum c_jk h_k over Q; a failed certificate reports CONSTRAINT_NOT_PRESERVED.");
        law("Trigger crossings are isolated exactly (Sturm sequences on the orbit polynomial, rational bisection); no tolerance or floating-point root is used.");
        law("A reset map is NATIVE only when the system supplies one with native provenance; a comparator reset (e.g. KK circle) is EXTERNAL_COMPARATOR and never native.");
        law("The fold direction is derived only from native directional saturation data; a scalar saturation functional gives q_sat undefined and DIRECTION_RULE_NOT_DERIVED.");
        law("Every result carries the weakest provenance of the system parts it read (fixture content stays FIXTURE; source-declared stays SOURCE_CONDITIONAL).");
        law("Absent parts (field, metric, saturation, directional data, relaxation) return *_ABSENT statuses; no part is filled in by default.");
    }
    private static ConstrainedEvolutionSystem kind(RationalVector v, int k) { if (v.dimension() == 0 || !v.get(0).equals(mathematics.numbers.Rational.of(k))) throw MathFailure.invalid("system encoding of kind " + k + " expected"); return CCDRFinitePathSession99Operations.sys(v); }
}
