package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.core.MathFailure;
import mathematics.jordan.A3SpectralBridge;
import mathematics.jordan.E8SubsystemClassification;
import mathematics.jordan.QDescentTheory;
import mathematics.jordan.SST99Inputs;
import mathematics.jordan.SST99Result;
import mathematics.jordan.Session99Integration;
import mathematics.jordan.Session99Pipeline;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.BianchiCosmology;
import mathematics.topology.CascadeRecurrence;
import mathematics.topology.CertifiedResult;
import mathematics.topology.ChiralSectorTheory;
import mathematics.topology.ConstrainedEvolutionSystem;
import mathematics.topology.ConstrainedEvolutionTheory;
import mathematics.topology.EventResults.*;
import mathematics.topology.FoldEventTheory;
import mathematics.topology.KaluzaKleinReduction;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Session 99 (T7891-T8060): CCDRFinitePath registrations of the fold-event theorem E1-E6, the GR comparator layer, cascade dynamics, Q descent, the A3 selector / spectral-triple
 * constructor, the exhaustive E8 classification, the chiral sector and SST-99 orchestration. Every operation decodes its vector and calls a typed builder in mathematics.topology /
 * mathematics.jordan; no physical target, sample point, tolerance or q value is fixed here (standard pipeline inputs live in {@link Session99Pipeline}, fixtures in tests).
 *
 * <p>System encodings (fold-event-system and every op taking a system vector):
 * kind 1 (K_{D,m} Kasner + scalars, GR bulk) {@code [1, D, m, p_1..p_(D-1), v_1..v_m, G (m x m), a_1..a_(D-1), content, k, (f_i, gamma_i) x k]} (k = 0: no transport);
 * kind 2 (CCDR I3) {@code [2, D, L_1..L_(D-1), content]}; kind 3 (Bianchi II) {@code [3, h_1, h_2, h_3, n]}; kind 4 (proper-time Bianchi I) {@code [4, n, p_1..p_n, a_1..a_n]}.
 */
public final class CCDRFinitePathSession99Operations {
    private CCDRFinitePathSession99Operations() {}

    static final class Carriers implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        final Algebra<ConstrainedEvolutionSystem> system;
        final Algebra<ConstraintManifoldResult> manifold; final Algebra<ConstraintPreservationResult> preservation; final Algebra<KineticMetricResult> kinetic; final Algebra<ConstrainedHessianResult> hessian;
        final Algebra<FlowResult> flow; final Algebra<SaturationResult> saturation; final Algebra<TriggerSurfaceResult> trigger; final Algebra<SpatialFibrationResult> fibration; final Algebra<DirectionalSaturationResult> directional;
        final Algebra<TransversalityResult> transversality; final Algebra<FoldDirectionResult> direction; final Algebra<ResetMapResult> reset; final Algebra<PostFoldCarrierResult> postFold; final Algebra<RelaxationResult> relaxation;
        final Algebra<RetriggerResult> retrigger; final Algebra<EventSequenceResult> sequence; final Algebra<SimultaneousRankResult> simultaneous; final Algebra<EventTheoremResult> theorem; final Algebra<CompactificationAmountResult> amount;
        final Algebra<GenericityResult> genericity; final Algebra<TieOrbitResult> tie; final Algebra<ComparatorResult> comparator; final Algebra<GaugeSpectrumResult> gauge; final Algebra<NoMapResult> noMap;
        final Algebra<CascadeDynamicsResult> cascade; final Algebra<QDescentResult> qDescent; final Algebra<SelectorResult> selector; final Algebra<SpectralTripleConstructionResult> triple;
        final Algebra<E8ClassificationResult> e8; final Algebra<ChiralSectorResult> chiral; final Algebra<SST99Inputs> sstInputs; final Algebra<SST99Result> sst;
        Carriers() {
            system = ConcreteAlgebra.carrier("ConstrainedEvolutionSystem", ConstrainedEvolutionSystem.class, "Typed constrained evolution system (configuration, constraints, field, metric, saturation, reset data) with per-part provenance", s -> s != null && s.isValid());
            manifold = c("ConstraintManifoldResult", ConstraintManifoldResult.class, "Constraint manifold regularity (exact Jacobian rank)");
            preservation = c("ConstraintPreservationResult", ConstraintPreservationResult.class, "Constraint preservation by ideal-membership certificates");
            kinetic = c("KineticMetricResult", KineticMetricResult.class, "Kinetic (DeWitt) metric signature with derivation provenance");
            hessian = c("ConstrainedHessianResult", ConstrainedHessianResult.class, "Constrained linearisation on the tangent space of the constraint manifold");
            flow = c("FlowResult", FlowResult.class, "Exact flow (monomial / proper-time) or NOT_INTEGRABLE_EXACTLY");
            saturation = c("SaturationResult", SaturationResult.class, "Saturation functional chi with transformation law");
            trigger = c("TriggerSurfaceResult", TriggerSurfaceResult.class, "Trigger surface chi = 1 with exactly isolated crossings");
            fibration = c("SpatialFibrationResult", SpatialFibrationResult.class, "Spatial configuration and candidate quotient fibrations");
            directional = c("DirectionalSaturationResult", DirectionalSaturationResult.class, "Directional saturation data and q_sat");
            transversality = c("TransversalityResult", TransversalityResult.class, "Transversality of the orbit at the trigger surface (exact sign of chi')");
            direction = c("FoldDirectionResult", FoldDirectionResult.class, "Fold-direction rule or DIRECTION_RULE_NOT_DERIVED");
            reset = c("ResetMapResult", ResetMapResult.class, "Reset map (native or comparator) at the event");
            postFold = c("PostFoldCarrierResult", PostFoldCarrierResult.class, "Post-fold carrier after the reset");
            relaxation = c("RelaxationResult", RelaxationResult.class, "Relaxation law after the event or RELAXATION_LAW_ABSENT");
            retrigger = c("RetriggerResult", RetriggerResult.class, "Re-trigger of the post-fold carrier");
            sequence = c("EventSequenceResult", EventSequenceResult.class, "Event sequence of the constrained system");
            simultaneous = c("SimultaneousRankResult", SimultaneousRankResult.class, "Simultaneous-rank (q > 1 at one event) analysis");
            theorem = c("EventTheoremResult", EventTheoremResult.class, "Fold-event theorem E1-E6 with per-part verdicts");
            amount = c("CompactificationAmountResult", CompactificationAmountResult.class, "Compactification amount (D - 4) provenance");
            genericity = c("GenericityResult", GenericityResult.class, "Genericity of the rank-one event on a Kasner carrier");
            tie = c("TieOrbitResult", TieOrbitResult.class, "Tie orbit under the permutation group of tied extents");
            comparator = c("ComparatorResult", ComparatorResult.class, "GR comparator (BKL / billiard / quiescence / KK landing); never closes a native arrow");
            gauge = c("GaugeSpectrumResult", GaugeSpectrumResult.class, "Gauge-reduced linearised spectrum (H1) on the Kasner + scalar carrier");
            noMap = c("NoMapResult", NoMapResult.class, "Direct vs sequential fold: no-map theorem");
            cascade = c("CascadeDynamicsResult", CascadeDynamicsResult.class, "Cascade dynamics from typed event results with typed stop reason");
            qDescent = c("QGlobalDescentResult", QDescentResult.class, "Session 99 (class EventResults.QDescentResult; carrier name distinct from the S97 jordan QDescentResult) local Q fibres, plane transport, overlap intertwiners, cocycle and global descent");
            selector = c("SelectorResult", SelectorResult.class, "A3 selector from (event theorem, cascade, global Q) with fail-closed missing list");
            triple = c("SpectralTripleConstructionResult", SpectralTripleConstructionResult.class, "Spectral-triple construction / exact axiom check");
            e8 = c("E8ClassificationResult", E8ClassificationResult.class, "Exhaustive W(E8) closed-subsystem classification, carriers and graded chirality");
            chiral = c("ChiralSectorResult", ChiralSectorResult.class, "Native group action, spin lift, equivariant Dirac, index transport, graded anomaly");
            sstInputs = ConcreteAlgebra.carrier("SST99Inputs", SST99Inputs.class, "Same-run MathTool pipeline inputs of SST-99 with hashes", SST99Inputs::isValid);
            sst = ConcreteAlgebra.carrier("SST99Result", SST99Result.class, "SST-99 arrow certificate (verdict orchestration only)", SST99Result::isValid); }
        static <T extends CertifiedResult> Algebra<T> c(String name, Class<T> k, String d) { return ConcreteAlgebra.carrier(name, k, d, r -> r != null && r.valid()); } }

    // ---------------------------------------------------------------------------------------------------------------- decoding
    /** Decode a system vector starting at {@code p}; returns {system, end index}. */
    static Object[] system(RationalVector v, int p) { int kind = whole(at(v, p));
        switch (kind) {
            case 1: { int d = whole(at(v, p + 1)), m = whole(at(v, p + 2)); need(d >= 3 && m >= 0, "kind 1: D >= 3, m >= 0"); int n = d - 1, q = p + 3;
                Rational[] pp = slice(v, q, n); q += n; Rational[] vv = slice(v, q, m); q += m; Rational[][] G = matrix(v, q, m, m); q += m * m; Rational[] a = slice(v, q, n); q += n; Rational content = at(v, q++); int k = whole(at(v, q++)); need(k >= 0, "k >= 0");
                Rational[] tr = k == 0 ? null : slice(v, q, 2 * k); q += 2 * k; return new Object[]{BianchiCosmology.kasnerScalar(d, pp, vv, G, a, content, tr), q}; }
            case 2: { int d = whole(at(v, p + 1)); need(d >= 3, "kind 2: D >= 3"); Rational[] L = slice(v, p + 2, d - 1); return new Object[]{FoldEventTheory.ccdrI3(d, L, at(v, p + 1 + d)), p + 2 + d}; }
            case 3: return new Object[]{BianchiCosmology.bianchiII(slice(v, p + 1, 3), at(v, p + 4)), p + 5};
            case 4: { int n = whole(at(v, p + 1)); need(n >= 1, "kind 4: n >= 1"); return new Object[]{BianchiCosmology.properTime(slice(v, p + 2, n), slice(v, p + 2 + n, n)), p + 2 + 2 * n}; }
            default: throw MathFailure.invalid("system kind 1 (K_{D,m}), 2 (CCDR I3), 3 (Bianchi II) or 4 (proper time)"); } }
    /** A whole vector that is exactly one system encoding. */
    static ConstrainedEvolutionSystem sys(RationalVector v) { Object[] o = system(v, 0); need((Integer) o[1] == v.dimension(), "exactly one system encoding"); return (ConstrainedEvolutionSystem) o[0]; }
    /** Theorem encoding [D, L_1..L_(D-1), c3, p_1..p_(D-1), a_1..a_(D-1), c1] starting at p: {I3, I1 (m = 0, no transport), end}. */
    static Object[] pair(RationalVector v, int p) { int d = whole(at(v, p)); need(d >= 3, "D >= 3"); int n = d - 1; Rational[] L = slice(v, p + 1, n); Rational c3 = at(v, p + 1 + n);
        Rational[] pp = slice(v, p + 2 + n, n), a = slice(v, p + 2 + 2 * n, n); Rational c1 = at(v, p + 2 + 3 * n);
        return new Object[]{FoldEventTheory.ccdrI3(d, L, c3), BianchiCosmology.kasnerScalar(d, pp, new Rational[0], new Rational[0][0], a, c1, null), p + 3 + 3 * n}; }
    static KaluzaKleinReduction.Carrier kk(RationalVector v, int p, int d) { range(d, 3, 11); return KaluzaKleinReduction.vacuum(slice(v, p, d - 1)); }
    static CascadeRecurrence.Selection selection(int code) { return CascadeRecurrence.Selection.values()[range(code, 0, CascadeRecurrence.Selection.values().length - 1)]; }
    static FoldEventTheory.Timing timing(int code) { return FoldEventTheory.Timing.values()[range(code, 0, FoldEventTheory.Timing.values().length - 1)]; }
    static CascadeDynamicsResult cascade(String op, RationalVector v) { int sel = whole(at(v, 0)), tim = whole(at(v, 1)), nb = whole(at(v, 2)); need(nb >= 0, "nb >= 0"); int[] axes = wholes(v, 3, nb);
        Object[] s = system(v, 3 + nb); need((Integer) s[1] == v.dimension(), "[sel, timing, nb, axes, <system>]"); return FoldEventTheory.cascade(op, (ConstrainedEvolutionSystem) s[0], selection(sel), nb == 0 ? null : axes, timing(tim)); }

    static Carriers register(CCDRFinitePathAlgebra a, ConcreteMathematics math) { Carriers c = new Carriers(); Algebra<RationalVector> vec = math.finiteVectors.algebra();
        // 1 typed system and fold-event theorem (Blocks A-B)
        a.unary("fold-event-system", vec, c.system, true, CCDRFinitePathSession99Operations::sys);
        a.unary("fold-spatial-fibration", vec, c.fibration, true, v -> ConstrainedEvolutionTheory.spatialFibration("fold-spatial-fibration", sys(v)));
        a.unary("fold-directional-saturation", vec, c.directional, true, v -> ConstrainedEvolutionTheory.directionalSaturation("fold-directional-saturation", sys(v)));
        a.unary("fold-event-theorem", vec, c.theorem, true, v -> { Object[] o = pair(v, 0); need((Integer) o[2] == v.dimension(), "[D, L(D-1), c3, p(D-1), a(D-1), c1]"); return FoldEventTheory.theorem("fold-event-theorem", (ConstrainedEvolutionSystem) o[0], (ConstrainedEvolutionSystem) o[1]); });
        a.unary("fold-reset-map", vec, c.reset, true, v -> ConstrainedEvolutionTheory.resetMap("fold-reset-map", sys(v)));
        a.unary("fold-retrigger", vec, c.retrigger, true, v -> ConstrainedEvolutionTheory.retrigger("fold-retrigger", sys(v)));
        a.unary("fold-no-map", vec, c.noMap, true, v -> { int d = whole(at(v, 0)); need(v.dimension() == d + 2, "[d, p_1..p_(d-1), a, b]"); return FoldEventTheory.noMap("fold-no-map", kk(v, 1, d), whole(at(v, d)), whole(at(v, d + 1))); });
        a.unary("fold-compactification-amount", vec, c.amount, true, v -> { ints(v, 0, "[]"); return FoldEventTheory.amount("fold-compactification-amount"); });
        // 2 GR comparator layer (Block C)
        a.unary("fold-kinetic-metric", vec, c.kinetic, true, v -> { int n = whole(at(v, 0)), m = whole(at(v, 1)); need(v.dimension() == 2 + m * m, "[n, m, G (m x m)]"); return BianchiCosmology.dewitt("fold-kinetic-metric", n, matrix(v, 2, m, m)); });
        a.unary("fold-gauge-reduced-spectrum", vec, c.gauge, true, v -> { int n = whole(at(v, 0)), m = whole(at(v, 1)); need(v.dimension() == 2 + n + m + m * m, "[n, m, p (n), v (m), G (m x m)]");
            return BianchiCosmology.h1("fold-gauge-reduced-spectrum", slice(v, 2, n), slice(v, 2 + n, m), matrix(v, 2 + n + m, m, m)); });
        a.unary("fold-event-genericity", vec, c.genericity, true, v -> { int d = whole(at(v, 0)); need(v.dimension() == d, "[d, p_1..p_(d-1)]"); return BianchiCosmology.genericity("fold-event-genericity", kk(v, 1, d)); });
        a.unary("fold-tie-orbit", vec, c.tie, true, v -> { int d = whole(at(v, 0)); need(v.dimension() == d, "[d, p_1..p_(d-1)]"); return BianchiCosmology.tieOrbit("fold-tie-orbit", kk(v, 1, d)); });
        a.unary("fold-gr-comparator", vec, c.comparator, true, v -> { int kind = whole(at(v, 0));
            switch (kind) {
                case 1: need(v.dimension() == 4, "[1, p1, p2, p3]"); return BianchiCosmology.bkl("fold-gr-comparator", slice(v, 1, 3));
                case 2: { int n = whole(at(v, 1)); need(v.dimension() == 2 + n, "[2, n, witness (n)]"); return BianchiCosmology.billiard("fold-gr-comparator", slice(v, 2, n)); }
                case 3: need(v.dimension() == 2, "[3, d]"); return BianchiCosmology.comparator("fold-gr-comparator", "QUIESCENCE_COMPARATOR", BianchiCosmology.quiescence(whole(at(v, 1))));
                case 4: { int d = whole(at(v, 1)); need(v.dimension() == d + 2, "[4, d, p_1..p_(d-1), axis]"); return BianchiCosmology.comparator("fold-gr-comparator", "KK_LANDING_COMPARATOR", BianchiCosmology.kkLanding(kk(v, 2, d), whole(at(v, d + 1)))); }
                default: throw MathFailure.invalid("comparator kind 1 BKL, 2 billiard, 3 quiescence, 4 KK landing"); } });
        // 3 cascade dynamics (Block D)
        a.unary("fold-cascade-dynamics", vec, c.cascade, true, v -> cascade("fold-cascade-dynamics", v));
        // 4 Q descent (Block D/E)
        a.unary("q-local-fibre", vec, c.qDescent, true, v -> { int[] x = ints(v, 2, "[complex, vertex]"); return QDescentTheory.localFibre("q-local-fibre", x[0], x[1]); });
        a.unary("q-plane-transport", vec, c.qDescent, true, v -> { ints(v, 0, "[]"); return QDescentTheory.planeTransport("q-plane-transport"); });
        a.unary("q-overlap-intertwiner", vec, c.qDescent, true, v -> { ints(v, 0, "[]"); return QDescentTheory.overlapIntertwiner("q-overlap-intertwiner"); });
        a.unary("q-cocycle", vec, c.qDescent, true, v -> { ints(v, 0, "[]"); return QDescentTheory.cocycle("q-cocycle"); });
        a.unary("q-global-descent", vec, c.qDescent, true, v -> { ints(v, 0, "[]"); return QDescentTheory.globalDescent("q-global-descent"); });
        // 5 A3 selector and spectral-triple constructor (Block E)
        a.unary("a3-native-fold-q-selector", vec, c.selector, true, CCDRFinitePathSession99Operations::selector);
        a.unary("a3-equivariant-star-map", c.selector, c.selector, true, s -> A3SpectralBridge.equivariance("a3-equivariant-star-map", s));
        a.unary("a3-spectral-triple-constructor", c.selector, c.triple, true, s -> A3SpectralBridge.constructor("a3-spectral-triple-constructor", s));
        // 6 E8 (Block F)
        a.unary("e8-subsystem-parametrisation", vec, c.e8, true, v -> { ints(v, 0, "[]"); return E8SubsystemClassification.parametrisation("e8-subsystem-parametrisation"); });
        a.unary("e8-vinberg-closure", vec, c.e8, true, v -> { ints(v, 0, "[]"); return E8SubsystemClassification.carriers("e8-vinberg-closure"); });
        a.unary("e8-graded-chirality", vec, c.e8, true, v -> { ints(v, 0, "[]"); return E8SubsystemClassification.gradedChirality("e8-graded-chirality"); });
        // 7 chiral sector (Block G)
        a.unary("fold-kk-action", vec, c.chiral, true, v -> ChiralSectorTheory.kkAction("fold-kk-action", sys(v)));
        a.unary("fold-spin-lift", vec, c.chiral, true, v -> { need(v.dimension() == 1, "[radius]"); return ChiralSectorTheory.spinLift("fold-spin-lift", at(v, 0)); });
        a.unary("fold-equivariant-dirac", vec, c.chiral, true, v -> { need(v.dimension() == 1, "[radius]"); return ChiralSectorTheory.spinLift("fold-equivariant-dirac", at(v, 0)); });
        a.unary("fold-torus-gauge-index", vec, c.chiral, true, v -> { int[] x = ints(v, 2, "[D, q]"); return ChiralSectorTheory.torusIndex("fold-torus-gauge-index", x[0], x[1]); });
        // 8 integration (orchestration only)
        a.unary("sst99-inputs", vec, c.sstInputs, true, v -> Session99Pipeline.run(range(ints(v, 1, "[fixture 0/1]")[0], 0, 1) == 1));
        a.unary("sst99-arrow-certificate", c.sstInputs, c.sst, true, in -> Session99Integration.arrows(in, SST99Result.Mode.STRICT));
        a.unary("sst99-split-all", c.sstInputs, c.sst, true, in -> Session99Integration.arrows(in, SST99Result.Mode.SPLIT_ALL));
        a.unary("sst99-fixture-gate", c.sstInputs, c.sst, true, in -> Session99Integration.arrows(in, SST99Result.Mode.FIXTURE));
        a.unary("sst99-gate", c.sst, math.booleans.algebra(), false, Session99Integration::gate);
        a.law("Session 99: fold-event-theorem evaluates E1-E6 on the typed CCDR system I3 and the GR control I1; a part closes only from native typed data; q_fold = 1 stays HARD_CORE and the fold direction is NOT_DERIVED without native directional data.");
        a.law("Session 99: fold-gr-comparator, fold-gauge-reduced-spectrum and fold-kinetic-metric are GR-bulk comparators (EXTERNAL_COMPARATOR / SOURCE_CONDITIONAL); a comparator never closes a native arrow and never explains N <= 11.");
        a.law("Session 99: fold-cascade-dynamics derives every stage from typed event results (reset, post-fold carrier, re-trigger); stop reasons are typed (ENDPOINT, UNDERSHOOT, TIMING, RELAXATION_LAW_ABSENT, SELECTION); a declared selection rule keeps the result CONDITIONAL.");
        a.law("Session 99: q-global-descent is derived only when every component has local data, every overlap intertwiner is certified and the cocycle is trivial; absent local data is reported, never filled by clique closure.");
        a.law("Session 99: a3-native-fold-q-selector lists every missing input and selects nothing without native (event history, global Q) data; a3-spectral-triple-constructor never accepts a comparator as a construction.");
        a.law("Session 99: e8-* operations enumerate W(E8) classes of closed subsystems exhaustively (77 classes including 0) with conjugacy tests; SM data are never inserted; chirality is read from a derived grading only.");
        a.law("Session 99: sst99-* are orchestration only: inputs come from one MathTool pipeline run (run id, input/result/upstream hashes, selector upstream hashes equal to the run's own); STRICT, SPLIT_ALL and FIXTURE are separate; comparator results never close in STRICT.");
        Session99Pipeline.bind((name, v) -> { algebraflow.IAlgebraFlow<?> f = math.flow(math.finiteVectors, Collections.singletonList(v)); for (String n : name.split(">")) f = f.performAlgebraTransfer("CCDRFinitePath." + n); return f.collectAlgebraItems().get(0).getResult(); });
        return c; }

    /** Selector input [theorem encoding, sel, timing]: recomputes the event theorem, the cascade on I1 and the global Q verdict with the same builders and operation ids as the pipeline, so the recorded upstream hashes are comparable with the run's own entries. */
    static SelectorResult selector(RationalVector v) { Object[] o = pair(v, 0); int end = (Integer) o[2]; need(v.dimension() == end + 2, "[D, L(D-1), c3, p(D-1), a(D-1), c1, sel, timing]");
        ConstrainedEvolutionSystem i3 = (ConstrainedEvolutionSystem) o[0], i1 = (ConstrainedEvolutionSystem) o[1];
        EventTheoremResult ev = FoldEventTheory.theorem("fold-event-theorem", i3, i1);
        CascadeDynamicsResult cd = FoldEventTheory.cascade("fold-cascade-dynamics", i1, selection(whole(at(v, end))), null, timing(whole(at(v, end + 1))));
        QDescentResult qd = QDescentTheory.globalDescent("q-global-descent");
        return A3SpectralBridge.selector("a3-native-fold-q-selector", ev, cd, qd); }

    // ---------------------------------------------------------------------------------------------------------------- extensions of existing algebras (Session 99 section 6.5)
    /** (a) Q descent on TannakianReconstructionAlgebra (FiniteCategoryAlgebra is constructed before the CCDR registrars; its shared-vertex descent is exposed here). */
    static void extendTannakian(ConcreteAlgebra<?> a, ConcreteMathematics m) { Carriers c = m.ccdrFinitePaths.session99; Algebra<RationalVector> vec = m.finiteVectors.algebra();
        a.unary("local-q-fibre", vec, c.qDescent, true, v -> { int[] x = ints(v, 2, "[complex, vertex]"); return QDescentTheory.localFibre("local-q-fibre", x[0], x[1]); });
        a.unary("q-plane-transport", vec, c.qDescent, true, v -> { ints(v, 0, "[]"); return QDescentTheory.planeTransport("q-plane-transport"); });
        a.unary("overlap-intertwiner", vec, c.qDescent, true, v -> { ints(v, 0, "[]"); return QDescentTheory.overlapIntertwiner("overlap-intertwiner"); });
        a.unary("cocycle-obstruction", vec, c.qDescent, true, v -> { ints(v, 0, "[]"); return QDescentTheory.cocycle("cocycle-obstruction"); });
        a.unary("shared-vertex-descent", vec, c.qDescent, true, v -> { ints(v, 0, "[]"); return QDescentTheory.overlapIntertwiner("shared-vertex-descent"); });
        a.unary("global-q-descent", vec, c.qDescent, true, v -> { ints(v, 0, "[]"); return QDescentTheory.globalDescent("global-q-descent"); });
        a.unary("q-extension-with-descent", c.qDescent, c.qDescent, true, q -> A3SpectralBridge.qExtensionWithDescent("q-extension-with-descent", q));
        a.law("Session 99: global-q-descent glues local Q planes only along certified overlap intertwiners with trivial cocycle; LOCAL_DATA_ABSENT components keep the verdict obstructed."); }
    /** (b) A3 selector checks on ReductiveIncidenceInvariantAlgebra. */
    static void extendReductive(ConcreteAlgebra<?> a, ConcreteMathematics m) { Carriers c = m.ccdrFinitePaths.session99; Algebra<RationalVector> vec = m.finiteVectors.algebra();
        a.unary("native-fold-q-selector", vec, c.selector, true, CCDRFinitePathSession99Operations::selector);
        a.unary("equivariant-star-map", c.selector, c.selector, true, s -> A3SpectralBridge.equivariance("equivariant-star-map", s));
        a.unary("stable-orbit-uniqueness", c.selector, c.selector, true, s -> A3SpectralBridge.orbitUniqueness("stable-orbit-uniqueness", s));
        a.unary("hilbert-mumford-certificate", c.selector, c.selector, true, s -> A3SpectralBridge.hilbertMumford("hilbert-mumford-certificate", s));
        a.unary("kempf-optimality", c.selector, c.selector, true, s -> A3SpectralBridge.kempf("kempf-optimality", s));
        a.law("Session 99: equivariance / orbit uniqueness / Hilbert-Mumford / Kempf checks apply only to a selected configuration; on an unselected A3 they return *_NOT_APPLICABLE, never a selection."); }
    /** (c) exhaustive E8 classification on ExceptionalLieRepresentationAlgebra. */
    static void extendExceptional(ConcreteAlgebra<?> a, ConcreteMathematics m) { Carriers c = m.ccdrFinitePaths.session99; Algebra<RationalVector> vec = m.finiteVectors.algebra();
        a.unary("closed-subsystem-parametrisation", vec, c.e8, true, v -> { ints(v, 0, "[]"); return E8SubsystemClassification.parametrisation("closed-subsystem-parametrisation"); });
        a.unary("weyl-orbit-stabiliser", vec, c.e8, true, v -> E8SubsystemClassification.classData("weyl-orbit-stabiliser", ints(v, 1, "[class]")[0], false));
        a.unary("centraliser-classification", vec, c.e8, true, v -> E8SubsystemClassification.classData("centraliser-classification", ints(v, 1, "[class]")[0], true));
        a.unary("graded-embedding", vec, c.e8, true, v -> { ints(v, 0, "[]"); return E8SubsystemClassification.gradedChirality("graded-embedding"); });
        a.unary("exhaustive-coverage-certificate", vec, c.e8, true, v -> { ints(v, 0, "[]"); return E8SubsystemClassification.parametrisation("exhaustive-coverage-certificate"); });
        a.unary("vinberg-conjugacy", vec, c.e8, true, v -> { ints(v, 0, "[]"); return E8SubsystemClassification.carriers("vinberg-conjugacy"); });
        a.law("Session 99: closed-subsystem-parametrisation is exhaustive (every closed subsystem from a basis enumeration, classes separated by exact W(E8)-conjugacy tests); type names come from the Cartan matrix only."); }
    /** (d) chiral sector on EquivariantIndexAlgebra. */
    static void extendIndex(ConcreteAlgebra<?> a, ConcreteMathematics m) { Carriers c = m.ccdrFinitePaths.session99; Algebra<RationalVector> vec = m.finiteVectors.algebra();
        a.unary("native-group-action", c.system, c.chiral, true, s -> ChiralSectorTheory.kkAction("native-group-action", s));
        a.unary("spin-lift", vec, c.chiral, true, v -> { need(v.dimension() == 1, "[radius]"); return ChiralSectorTheory.spinLift("spin-lift", at(v, 0)); });
        a.unary("lift-cocycle", vec, c.chiral, true, v -> { need(v.dimension() == 1, "[radius]"); return ChiralSectorTheory.spinLift("lift-cocycle", at(v, 0)); });
        a.unary("equivariant-dirac", vec, c.chiral, true, v -> { need(v.dimension() == 1, "[radius]"); return ChiralSectorTheory.spinLift("equivariant-dirac", at(v, 0)); });
        a.unary("index-transport", c.system, c.chiral, true, s -> ChiralSectorTheory.indexTransport("index-transport", s));
        a.unary("derived-anomaly", vec, c.chiral, true, v -> { int g = ints(v, 1, "[grade]")[0]; E8ClassificationResult e = E8SubsystemClassification.gradedChirality("e8-graded-chirality");
            boolean complex = e.status().startsWith("CHIRAL_CANDIDATE"); return ChiralSectorTheory.anomalyOnGradedPiece("derived-anomaly", e.status().substring(0, Math.min(80, e.status().length())), complex, complex ? E8SubsystemClassification.gradeWeights(g) : null); });
        a.unary("fold-index-family-typed", c.postFold, math(m).index, true, p -> ChiralSectorTheory.foldIndexFamily("fold-index-family-typed", p));
        a.law("Session 99: native-group-action / index-transport read the action from the typed system only; an absent native action returns NATIVE_ACTION_ABSENT and no index is computed."); }
    static CCDRFinitePathSession98Operations.Carriers math(ConcreteMathematics m) { return m.ccdrFinitePaths.session98; }
    /** (e) native spectral-triple construction on SpectralTripleDeformationAlgebra. */
    static void extendSpectralTriple(ConcreteAlgebra<?> a, ConcreteMathematics m) { Carriers c = m.ccdrFinitePaths.session99; Algebra<RationalVector> vec = m.finiteVectors.algebra();
        a.unary("native-spectral-triple-constructor", c.selector, c.triple, true, s -> A3SpectralBridge.constructor("native-spectral-triple-constructor", s));
        a.unary("spectral-triple-axioms", vec, c.triple, true, CCDRFinitePathSession99Operations::axioms);
        a.unary("deformation-of-constructed", c.triple, c.triple, true, t -> A3SpectralBridge.deformationOfConstructed("deformation-of-constructed", t));
        a.unary("native-deformation-definition", vec, c.triple, true, v -> { ints(v, 0, "[]"); return A3SpectralBridge.nativeDeformationDefinition("native-deformation-definition"); });
        a.law("Session 99: spectral-triple-axioms checks the finite real spectral-triple axioms exactly on supplied matrices; a comparator triple is checked but never recorded as a construction."); }
    /** [n, k, A_1..A_k (n x n), D (n x n), J (n x n), Gamma (n x n), comparator 0/1]. */
    static SpectralTripleConstructionResult axioms(RationalVector v) { int n = whole(at(v, 0)), k = whole(at(v, 1)); need(n >= 1 && k >= 1 && v.dimension() == 2 + (k + 3) * n * n + 1, "[n, k, A_1..A_k, D, J, Gamma, comparator]");
        List<Rational[][]> gens = new ArrayList<>(); int p = 2; for (int i = 0; i < k; i++, p += n * n) gens.add(matrix(v, p, n, n));
        Rational[][] D = matrix(v, p, n, n), J = matrix(v, p + n * n, n, n), G = matrix(v, p + 2 * n * n, n, n); boolean cmp = range(whole(at(v, p + 3 * n * n)), 0, 1) == 1;
        return A3SpectralBridge.axioms("spectral-triple-axioms", "supplied", gens, D, J, G, cmp); }

    static void need(boolean b, String what) { if (!b) throw MathFailure.invalid("argument " + what); }
    static Rational at(RationalVector v, int i) { if (i < 0 || i >= v.dimension()) throw MathFailure.invalid("argument too short"); return v.get(i); }
    static int whole(Rational q) { if (!q.denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("integer entry expected"); return q.numerator().intValueExact(); }
    static int[] ints(RationalVector v, int n, String what) { need(v.dimension() == n, what); int[] o = new int[n]; for (int i = 0; i < n; i++) o[i] = whole(v.get(i)); return o; }
    static int range(int x, int lo, int hi) { need(x >= lo && x <= hi, "code " + lo + ".." + hi); return x; }
    static int[] wholes(RationalVector v, int from, int n) { int[] o = new int[n]; for (int i = 0; i < n; i++) o[i] = whole(at(v, from + i)); return o; }
    static Rational[] slice(RationalVector v, int from, int n) { need(n >= 0 && from + n <= v.dimension(), "length"); Rational[] o = new Rational[n]; for (int i = 0; i < n; i++) o[i] = v.get(from + i); return o; }
    static Rational[][] matrix(RationalVector v, int from, int r, int c) { Rational[][] o = new Rational[r][c]; for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) o[i][j] = at(v, from + i * c + j); return o; }
}
