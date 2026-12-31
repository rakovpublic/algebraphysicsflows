package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.jordan.A3SpectralBridge;
import mathematics.jordan.E8KacGradings;
import mathematics.jordan.LocalCarrierDescentTheory;
import mathematics.jordan.QStarStructureAnalysis;
import mathematics.jordan.SST100Inputs;
import mathematics.jordan.SST100Result;
import mathematics.jordan.SST101Result;
import mathematics.jordan.Session100Integration;
import mathematics.jordan.Session100Pipeline;
import mathematics.jordan.Session101CurrentFlow;
import mathematics.linear.RationalVector;
import mathematics.linear.SymmetricTensorSelection;
import mathematics.numbers.Rational;
import mathematics.topology.CascadeHistory;
import mathematics.topology.CertifiedResult;
import mathematics.topology.CompactificationCascadeTheory;
import mathematics.topology.EventResults;
import mathematics.topology.FermionicRealizationTheory;
import mathematics.topology.LocalCarrierAtlas;
import mathematics.topology.OccupancySelectionTheory;
import mathematics.topology.S100Results.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static algebra.concrete.CCDRFinitePathSession99Operations.*;

/**
 * Session 100 (T8061-T8230): CCDRFinitePath registrations of the occupancy-tensor selection theory (OT1-OT4, SF1), metric reset and hard-core test, first hit, the compactification
 * cascade (CD1-CD4, histories), P7 local-carrier descent and Q gluing, the A3 selector theorem, the E8 Kac scan, the KK-action quote criterion (KA1), the fermionic realisation record,
 * spin lifts / burst index and SST-100 orchestration; plus the Session 100 extensions of six existing algebras (section 6.5). Every operation decodes its vector and calls a typed builder;
 * standard pipeline inputs live in {@link Session100Pipeline}.
 *
 * <p>Encodings. Content model {@code [n, kernel, L_1..L_n, k, (rho, lo_1..lo_n, hi_1..hi_n) x k]} (kernel 0 UNIFORM_PIECE_MOMENT, 1 SOURCE_FAITHFUL, 2 EVEN_ISOTROPIC; k = 0: one
 * uniform piece on [0, L]); box {@code [n, L_1..L_n]}; Kac coordinates {@code [s_0..s_8]}; atlas {@code []} (all S99 P7 complexes) or {@code [k, c_1..c_k]}.
 */
public final class CCDRFinitePathSession100Operations {
    private CCDRFinitePathSession100Operations() {}

    static final class Carriers implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        final Algebra<OccupancyTensorResult> occupancy; final Algebra<SelectionSubspaceResult> selection; final Algebra<SourceFrameSelectionResult> frame; final Algebra<SelectionCodimensionResult> codim;
        final Algebra<SelectionRuleComparison> rules; final Algebra<ProductRegionResult> product; final Algebra<CapacityRatioResult> capacity; final Algebra<TimingBranchResult> timing; final Algebra<BurstResult> burst;
        final Algebra<MetricResetResult> reset; final Algebra<FirstHitResult> firstHit; final Algebra<HardCoreTestResult> hardCore; final Algebra<CompactificationAmountTable> amount; final Algebra<CompressionResult> compression;
        final Algebra<DirectBurstResult> directBurst; final Algebra<EndpointResult> endpoint; final Algebra<InvariantPlaneVariety> inv2; final Algebra<QExtensionResult> qExt; final Algebra<PathIndependenceResult> paths;
        final Algebra<DescentResult> descent; final Algebra<A3SelectorTheoremResult> a3; final Algebra<FermionicRealizationResult> fermion; final Algebra<KacGradingResult> kac; final Algebra<QuoteCriterionResult> quote;
        final Algebra<SpinIndexResult> spin; final Algebra<CascadeHistory> history; final Algebra<LocalCarrierAtlas> atlas; final Algebra<SST100Inputs> sstInputs; final Algebra<SST100Result> sst;final Algebra<SST101Result> sst101;
        final Algebra<Session101CurrentFlow.Request> currentInputs;
        final Algebra<Session101CurrentFlow.Result> currentResults;
        final Algebra<OccupancySelectionTheory.UniformRefinement> occupancyRefinements;
        Carriers() {
            currentInputs=ConcreteAlgebra.carrier("SST101CurrentRequest",Session101CurrentFlow.Request.class,"Explicit current branch inputs;no hidden update/reset/queue or physical premises",x->x!=null&&x.isValid());
            currentResults=ConcreteAlgebra.carrier("SST101CurrentFlow",Session101CurrentFlow.Result.class,"Actual current MathTool routes with consumed typed parents;not full current graph or physical gate",x->x!=null&&x.isValid());
            occupancy = c("S100OccupancyTensorResult", OccupancyTensorResult.class, "Session 100 (class S100Results.OccupancyTensorResult; carrier name distinct from the S97 topology OccupancyTensorResult) occupancy tensor U with kernel class, measure branch and trace identity");
            occupancyRefinements = ConcreteAlgebra.carrier("UniformOccupancyRefinementS132",OccupancySelectionTheory.UniformRefinement.class,"Same homogeneous box across declared normalized-piece partitions; not native OP19",x->x!=null&&x.valid());
            selection = c("SelectionSubspaceResult", SelectionSubspaceResult.class, "Lowest eigenspace E_min of U# = g^-1 U with exact multiplicity q_sel");
            frame = c("SourceFrameSelectionResult", SourceFrameSelectionResult.class, "Source-frame selection (fixed frame / all unit directions / eigenframe) with q_frame");
            codim = c("SelectionCodimensionResult", SelectionCodimensionResult.class, "Codimension of the multiplicity strata of symmetric tensors (general and diagonal)");
            rules = c("SelectionRuleComparison", SelectionRuleComparison.class, "Least occupancy vs isoperimetric (literal and scale-invariant) selection rules");
            product = c("ProductRegionResult", ProductRegionResult.class, "Exact product-region certificate and phi = 2 V_r / A");
            capacity = c("CapacityRatioResult", CapacityRatioResult.class, "Capacity drop C_post / C_pre = 1 - phi with symbolic content transfer f");
            timing = c("TimingBranchResult", TimingBranchResult.class, "Timing trichotomy sign(chi+ - 1) = sign(phi - f)");
            burst = c("BurstResult", BurstResult.class, "Conditional burst word of rank-one events (q_burst never stored as an event rank)");
            reset = c("MetricResetResult", MetricResetResult.class, "Metric-projection reset with completion SINGLE / PROJECTOR and q_metric");
            firstHit = c("FirstHitResult", FirstHitResult.class, "First hit of the trigger surface along an exact orbit");
            hardCore = c("HardCoreTestResult", HardCoreTestResult.class, "q_source = 1 HARD_CORE tested against q_sel / q_metric (never derived)");
            amount = c("CompactificationAmountTable", CompactificationAmountTable.class, "Compactification amount table v2 with separate rank quantities");
            compression = c("CompressionResult", CompressionResult.class, "Compression-order lemma with exact H-hom check");
            directBurst = c("DirectBurstResult", DirectBurstResult.class, "Direct T^q vs q sequential circle reductions: carrier field content");
            endpoint = c("EndpointResult", EndpointResult.class, "Endpoint stop condition f >= phi at the terminal step");
            inv2 = c("InvariantPlaneVariety", InvariantPlaneVariety.class, "Inv_2 per P7 component from the native holonomy algebra");
            qExt = c("QExtensionResult", QExtensionResult.class, "Q extension / fibre product of local Q data (no local choice)");
            paths = c("PathIndependenceResult", PathIndependenceResult.class, "Path independence on the complete path groupoid (cycle basis)");
            descent = c("DescentResult", DescentResult.class, "Global Q descent on the glued P7 atlas with obstruction witness");
            a3 = c("A3SelectorTheoremResult", A3SelectorTheoremResult.class, "A3 selector theorem: candidate selectors with equivariance / existence / uniqueness / compatibility");
            fermion = c("FermionicRealizationResult", FermionicRealizationResult.class, "Five-component fermionic realisation record");
            kac = c("KacGradingResult", KacGradingResult.class, "E8 finite-order gradings by Kac coordinates (SCAN)");
            quote = c("QuoteCriterionResult", QuoteCriterionResult.class, "Source quote evaluated against explicit criteria (adoption unchanged)");
            spin = c("SpinIndexResult", SpinIndexResult.class, "Spin lifts / index records (chirality never claimed native)");
            history = ConcreteAlgebra.carrier("CascadeHistory", CascadeHistory.class, "Cascade history: word of elementary events with region, ordinal, rank kind and reset / capacity references", h -> h != null && h.isValid());
            atlas = ConcreteAlgebra.carrier("LocalCarrierAtlas", LocalCarrierAtlas.class, "P7 local-carrier atlas over the S99 complexes (no stored Q data)", x -> x != null && x.isValid());
            sstInputs = ConcreteAlgebra.carrier("SST100Inputs", SST100Inputs.class, "Same-run MathTool pipeline inputs of SST-100 with hashes", SST100Inputs::isValid);
            sst = ConcreteAlgebra.carrier("SST100Result", SST100Result.class, "SST-100 arrow certificate (verdict orchestration only)", SST100Result::isValid);
            sst101=ConcreteAlgebra.carrier("SST101Result",SST101Result.class,"Current registered-flow trace with separate historical result;not native physical closure",SST101Result::isValid); }
        static <T extends CertifiedResult> Algebra<T> c(String name, Class<T> k, String d) { return ConcreteAlgebra.carrier(name, k, d, r -> r != null && r.valid()); } }

    // ---------------------------------------------------------------------------------------------------------------- decoding
    /** Content model starting at p: {Model, end}. */
    static Object[] model(RationalVector v, int p) { int n = whole(at(v, p)), kernel = range(whole(at(v, p + 1)), 0, 2); need(n >= 1 && n <= 8, "1 <= n <= 8"); Rational[] L = slice(v, p + 2, n); int k = whole(at(v, p + 2 + n)); need(k >= 0, "k >= 0"); int q = p + 3 + n;
        List<OccupancySelectionTheory.Piece> ps = new ArrayList<>(); if (k == 0) { Rational[] lo = new Rational[n]; java.util.Arrays.fill(lo, Rational.ZERO); ps.add(new OccupancySelectionTheory.Piece(Rational.ONE, lo, L)); }
        for (int i = 0; i < k; i++) { Rational rho = at(v, q); Rational[] lo = slice(v, q + 1, n), hi = slice(v, q + 1 + n, n); ps.add(new OccupancySelectionTheory.Piece(rho, lo, hi)); q += 1 + 2 * n; }
        return new Object[]{new OccupancySelectionTheory.Model(L, kernel, ps), q}; }
    static OccupancySelectionTheory.Model modelOnly(RationalVector v) { Object[] o = model(v, 0); need((Integer) o[1] == v.dimension(), "exactly one content model"); return (OccupancySelectionTheory.Model) o[0]; }
    static Rational[] box(RationalVector v, int p) { int n = whole(at(v, p)); need(n >= 1 && n <= 10, "1 <= n <= 10"); return slice(v, p + 1, n); }
    static int[] kac(RationalVector v) { return ints(v, 9, "[s_0..s_8]"); }
    static LocalCarrierAtlas atlas(RationalVector v) { if (v.dimension() == 0) return LocalCarrierDescentTheory.atlas(); int k = whole(at(v, 0)); need(v.dimension() == k + 1 && k >= 1, "[k, c_1..c_k]"); return LocalCarrierDescentTheory.atlas(wholes(v, 1, k)); }
    static Rational[][] I(int n) { return SymmetricTensorSelection.identity(n); }

    static Carriers register(CCDRFinitePathAlgebra a, ConcreteMathematics math) { Carriers c = new Carriers(); Algebra<RationalVector> vec = math.finiteVectors.algebra();Session100Pipeline.Executor executor=Session100Pipeline.executor(math);
        // 1 occupancy tensor and selection (Block B)
        a.unary("fold-occupancy-tensor-v2", vec, c.occupancy, true, v -> OccupancySelectionTheory.occupancy("fold-occupancy-tensor-v2", modelOnly(v)));
        a.unary("fold-uniform-occupancy-refinement-s132", vec, c.occupancyRefinements, true, v -> {
            var lengths=box(v,0); int n=lengths.length;
            need(v.dimension()==2*n+2,"[n, L_1..L_n, positive density, m_1..m_n]");
            return OccupancySelectionTheory.uniformRefinement(lengths,at(v,n+1),wholes(v,n+2,n));
        });
        a.unary("fold-selection-subspace", vec, c.selection, true, v -> { OccupancySelectionTheory.Model m = modelOnly(v); return OccupancySelectionTheory.selection("fold-selection-subspace", I(m.n), OccupancySelectionTheory.tensor(m), "content model declared (hypothesis)", m.signed()); });
        a.unary("fold-source-frame-selection", vec, c.frame, true, v -> { Object[] o = model(v, 0); OccupancySelectionTheory.Model m = (OccupancySelectionTheory.Model) o[0]; int p = (Integer) o[1]; int flag = range(whole(at(v, p)), 0, 1);
            need(v.dimension() == p + 1 + flag * m.n * m.n, "[model, 0] or [model, 1, frame (n x n)]"); return OccupancySelectionTheory.sourceFrame("fold-source-frame-selection", I(m.n), OccupancySelectionTheory.tensor(m), flag == 0 ? null : matrix(v, p + 1, m.n, m.n), flag == 0 ? "ABSENT" : "declared frame (hypothesis)"); });
        a.unary("fold-selection-codimension", vec, c.codim, true, v -> { int[] x = ints(v, 2, "[nMin, nMax]"); return OccupancySelectionTheory.codimension("fold-selection-codimension", x[0], x[1]); });
        a.unary("fold-selection-rules", vec, c.rules, true, v -> { int mode = range(whole(at(v, 0)), 0, 1); if (mode == 1) { int[] x = ints(v, 3, "[1, n, maxL]"); return OccupancySelectionTheory.grid("fold-selection-rules", x[1], x[2]); }
            Object[] o = model(v, 1); need((Integer) o[1] == v.dimension(), "[0, model]"); return OccupancySelectionTheory.compare("fold-selection-rules", (OccupancySelectionTheory.Model) o[0]); });
        a.unary("fold-hard-core-test", vec, c.hardCore, true, v -> { OccupancySelectionTheory.Model m = modelOnly(v); return OccupancySelectionTheory.hardCore("fold-hard-core-test", I(m.n), OccupancySelectionTheory.tensor(m)); });
        a.unary("fold-compactification-amount-v2", vec, c.amount, true, v -> { int[] x = ints(v, 3, "[Dmin, Dmax, endpoint]"); return OccupancySelectionTheory.amountTable("fold-compactification-amount-v2", x[0], x[1], x[2]); });
        a.unary("fold-product-region", vec, c.product, true, v -> { Rational[] L = box(v, 0); int p = 1 + L.length; if (v.dimension() == p + 1) return OccupancySelectionTheory.productBox("fold-product-region", L, whole(at(v, p)));
            need(v.dimension() == p + 3, "[n, L, axis] or [n, L, axis, split, fibre2]"); return OccupancySelectionTheory.productStep("fold-product-region", L, whole(at(v, p)), whole(at(v, p + 1)), at(v, p + 2)); });
        a.unary("fold-metric-reset", vec, c.reset, true, v -> { Object[] o = model(v, 0); OccupancySelectionTheory.Model m = (OccupancySelectionTheory.Model) o[0]; int p = (Integer) o[1]; need(v.dimension() == p + 1, "[model, completion 0/1]");
            return OccupancySelectionTheory.metricReset("fold-metric-reset", I(m.n), OccupancySelectionTheory.tensor(m), range(whole(at(v, p)), 0, 1)); });
        a.unary("fold-first-hit", vec, c.firstHit, true, v -> OccupancySelectionTheory.firstHit("fold-first-hit", sys(v)));
        a.unary("fold-trigger-reached", vec, c.firstHit, true, v -> OccupancySelectionTheory.firstHit("fold-trigger-reached", sys(v)));
        // 2 compactification cascade (Block C)
        a.unary("cascade-capacity-ratio", vec, c.capacity, true, v -> { Rational[] L = box(v, 0); int p = 1 + L.length; need(v.dimension() == p + 2, "[n, L, axis, fCode]"); return CompactificationCascadeTheory.capacityRatio("cascade-capacity-ratio", L, whole(at(v, p)), whole(at(v, p + 1))); });
        a.unary("cascade-timing-branch", vec, c.timing, true, v -> { Rational[] L = box(v, 0); int p = 1 + L.length; need(v.dimension() == p + 1, "[n, L, axis]"); return CompactificationCascadeTheory.timing("cascade-timing-branch", L, whole(at(v, p))); });
        a.unary("cascade-burst", vec, c.burst, true, v -> { Rational[] L = box(v, 0); int p = 1 + L.length; need(v.dimension() == p + 2, "[n, L, endpoint, queue 0/1]"); return CompactificationCascadeTheory.burst("cascade-burst", L, whole(at(v, p)), range(whole(at(v, p + 1)), 0, 1) == 1); });
        a.unary("cascade-endpoint", vec, c.endpoint, true, v -> { Rational[] L = box(v, 0); int p = 1 + L.length; need(v.dimension() == p + 1, "[n, L, endpoint]"); return CompactificationCascadeTheory.endpoint("cascade-endpoint", L, whole(at(v, p))); });
        a.unary("cascade-direct-vs-burst", vec, c.directBurst, true, v -> { int[] x = ints(v, 2, "[D, q]"); return CompactificationCascadeTheory.directVsBurst("cascade-direct-vs-burst", x[0], x[1]); });
        a.unary("cascade-history", vec, c.history, true, v -> { Rational[] L = box(v, 0); int p = 1 + L.length; need(v.dimension() == p + 1, "[n, L, endpoint]"); return CompactificationCascadeTheory.burstHistory(L, whole(at(v, p))); });
        // 3 P7 descent and Q gluing (Block E)
        a.unary("p7-local-atlas", vec, c.atlas, true, CCDRFinitePathSession100Operations::atlas);
        a.unary("p7-path-independence", vec, c.paths, true, v -> LocalCarrierDescentTheory.pathIndependence("p7-path-independence", atlas(v)));
        a.unary("p7-descent", vec, c.descent, true, v -> LocalCarrierDescentTheory.descent("p7-descent", atlas(v)));
        a.unary("q-invariant-plane-variety", vec, c.inv2, true, v -> LocalCarrierDescentTheory.invariantPlaneVariety("q-invariant-plane-variety", LocalCarrierDescentTheory.atlas(), range(ints(v, 1, "[perVertex 0/1]")[0], 0, 1) == 1));
        a.unary("q-extension", vec, c.qExt, true, v -> LocalCarrierDescentTheory.qExtension("q-extension", atlas(v)));
        a.unary("q-fibre-product", vec, c.qExt, true, v -> LocalCarrierDescentTheory.fibreProduct("q-fibre-product", atlas(v)));
        a.unary("q-descent-determined", vec, c.qExt, true, v -> LocalCarrierDescentTheory.fibreProduct("q-descent-determined", atlas(v)));
        a.unary("a3-selector-theorem", vec, c.a3, true, CCDRFinitePathSession100Operations::a3Theorem);
        // 4 E8 Kac scan (Block G)
        a.unary("e8-kac-scan", vec, c.kac, true, v -> { int[] x = ints(v, 3, "[mMin, mMax, cap]"); return E8KacGradings.scan("e8-kac-scan", x[0], x[1], x[2]); });
        a.unary("e8-graded-constituents", vec, c.kac, true, v -> E8KacGradings.single("e8-graded-constituents", kac(v)));
        a.unary("e8-graded-anomaly", vec, c.kac, true, v -> E8KacGradings.anomalyBlocks("e8-graded-anomaly", kac(v)));
        // 5 KK action criterion, spin, fermionic realisation (Blocks F/H)
        a.unary("fold-kk-action-criterion", vec, c.quote, true, v -> { ints(v, 0, "[]"); return FermionicRealizationTheory.ka1("fold-kk-action-criterion"); });
        a.unary("fold-fibre-spin-lift", vec, c.spin, true, v -> FermionicRealizationTheory.spinLift("fold-fibre-spin-lift", ints(v, 1, "[q]")[0]));
        a.unary("fold-burst-index", vec, c.spin, true, v -> FermionicRealizationTheory.burstIndex("fold-burst-index", ints(v, 1, "[q]")[0]));
        a.unary("declared-circle-spin-spectrum",vec,c.spin,true,v->FermionicRealizationTheory.circleModes("CCDRFinitePath.declared-circle-spin-spectrum",v));
        a.unary("declared-orbifold-parity-spectrum",vec,c.spin,true,v->FermionicRealizationTheory.orbifoldModes("CCDRFinitePath.declared-orbifold-parity-spectrum",v));
        a.unary("p7-fermionic-realization", vec, c.fermion, true, v -> { ints(v, 0, "[]"); return FermionicRealizationTheory.realization("p7-fermionic-realization"); });
        a.unary("p7-lorentz-compatibility", vec, c.fermion, true, v -> { ints(v, 0, "[]"); return FermionicRealizationTheory.lorentz("p7-lorentz-compatibility"); });
        // 6 integration (orchestration only)
        a.unary("sst101-compactification-inputs",vec,c.sstInputs,true,v->{ints(v,0,"[]");return Session100Pipeline.runBranch(Session100Pipeline.Branch.COMPACTIFICATION,executor);});
        a.unary("sst101-p7-inputs",vec,c.sstInputs,true,v->{ints(v,0,"[]");return Session100Pipeline.runBranch(Session100Pipeline.Branch.P7,executor);});
        a.unary("sst100-inputs", vec, c.sstInputs, true, v -> Session100Pipeline.run(range(ints(v, 1, "[fixture 0/1]")[0], 0, 1) == 1,executor));
        a.unary("sst100-arrow-certificate", c.sstInputs, c.sst, true, in -> Session100Integration.arrows(in, SST100Result.Mode.STRICT));
        a.unary("sst100-split-all", c.sstInputs, c.sst, true, in -> Session100Integration.arrows(in, SST100Result.Mode.SPLIT_ALL));
        a.unary("sst100-fixture-gate", c.sstInputs, c.sst, true, in -> Session100Integration.arrows(in, SST100Result.Mode.FIXTURE));
        a.unary("sst100-gate", c.sst, math.booleans.algebra(), false, Session100Integration::gate);
        a.unary("sst101-current-strict",c.currentInputs,c.currentResults,true,in->Session101CurrentFlow.run(math,in,Session101CurrentFlow.Mode.STRICT));
        a.unary("sst101-current-split-all",c.currentInputs,c.currentResults,true,in->Session101CurrentFlow.run(math,in,Session101CurrentFlow.Mode.SPLIT_ALL));
        a.unary("sst101-current-fixture",c.currentInputs,c.currentResults,true,in->Session101CurrentFlow.run(math,in,Session101CurrentFlow.Mode.FIXTURE));
        a.unary("sst101-current-valid",c.currentResults,math.booleans.algebra(),false,Session101CurrentFlow.Result::isValid);
        a.law("Current flow routes execute each chosen branch through this actual MathTool owner and retain consumed parent objects. Q/A3/fermion audits consume the traced Q/A3/reference,not hidden reconstructions. Reset consumes the actual transition post-state,including null when absent;no pre-state fallback. Current route validity is diagnostic,not complete S101 graph or native physics admission. STRICT/SPLIT_ALL/FIXTURE are separately executed;historical ten-arrow gate unchanged.");
        a.unary("sst101-trace-strict",c.sstInputs,c.sst101,true,in->SST101Result.compute(in,SST100Result.Mode.STRICT));
        a.unary("sst101-trace-split-all",c.sstInputs,c.sst101,true,in->SST101Result.compute(in,SST100Result.Mode.SPLIT_ALL));
        a.unary("sst101-trace-fixture",c.sstInputs,c.sst101,true,in->SST101Result.compute(in,SST100Result.Mode.FIXTURE));
        a.unary("sst101-trace-valid",c.sst101,math.booleans.algebra(),false,SST101Result::isValid);
        a.law("S101 trace:retain actual certificate and atlas outputs,canonical full-content hashes and preceding prerequisite bindings;explicit owner executor,no first-instance global callback. Legacy10-arrow gate is separate;trace validity never certifies native S101 physics or a new denominator.");
        a.law("Session 100: fold-occupancy-tensor computes U = sum rho_i |P_i| Mhat(P_i) exactly for a declared content model; the SOURCE_FAITHFUL kernel is NOT_COMPUTABLE; tr U = S_total on the positive-measure branch; q_sat is never stored.");
        a.law("Session 100: fold-selection-subspace returns E_min of U# = g^-1 U with q_sel from the exact gcd chain of the characteristic polynomial; q_sel, q_frame, q_metric, q_source and q_event^native are separate fields.");
        a.law("Session 100: fold-metric-reset reports both completions (SINGLE q_metric = 1, PROJECTOR q_metric = q_sel) and adopts neither (AD-220); q_event^native stays NOT_COMPUTABLE; q_source = 1 stays HARD_CORE.");
        a.law("Session 100: cascade-* operations keep the content-transfer fraction f symbolic (only the typed hypothesis f = 0 NO_TRANSFER is admitted); the KK relation is SOURCE_CONDITIONAL (AD-221); q_burst is a count of rank-one events, never an event rank.");
        a.law("Session 100: p7-* / q-* operations read only native holonomy; a local Q datum is DETERMINED only when Inv_2 is a point; MODULI / OBSTRUCTED are typed statuses never filled by a choice; descent uses the glued atlas and no Cech H^1 without a cover.");
        a.law("Session 100: a3-selector-theorem evaluates equivariance, existence, uniqueness and compatibility per candidate; an invariant is never a selector; E_min is excluded without a GeometricToCarrierMap (C60).");
        a.law("Session 100: e8-kac-* operations are SCAN entries (no native datum induces Kac coordinates); multiplicities are never read as a family number; cap hit <-> SEARCH_INCOMPLETE.");
        a.law("Session 100: sst100-* are orchestration only: same-run, hash-consistent pipeline inputs; STRICT, SPLIT_ALL and FIXTURE separate; comparator / fixture results never close an arrow; AD-97 NOT YET.");
        return c; }

    /** A3 selector theorem input [theorem encoding, sel, timing] (same upstream recomputation as the S99 selector). */
    static A3SelectorTheoremResult a3Theorem(RationalVector v) { EventResults.SelectorResult s = selector(v); EventResults.SpectralTripleConstructionResult ctor = A3SpectralBridge.constructor("a3-spectral-triple-constructor", s);
        LocalCarrierAtlas at = LocalCarrierDescentTheory.atlas(); return LocalCarrierDescentTheory.a3Theorem("a3-selector-theorem", LocalCarrierDescentTheory.descent("p7-descent", at), LocalCarrierDescentTheory.invariantPlaneVariety("q-invariant-plane-variety", at, false),
                QStarStructureAnalysis.star71("a3-star71-analysis"), s, ctor); }

    // ---------------------------------------------------------------------------------------------------------------- extensions of existing algebras (Session 100 section 6.5)
    static Carriers carriers(ConcreteMathematics m) { return m.ccdrFinitePaths.session100; }
    /** FiniteCategoryAlgebra: invariant-plane variety and fibre product on the P7 transport groupoid. */
    static void extendCategory(ConcreteAlgebra<?> a, ConcreteMathematics m) { Carriers c = carriers(m); Algebra<RationalVector> vec = m.finiteVectors.algebra();
        a.unary("invariant-plane-variety", vec, c.inv2, true, v -> LocalCarrierDescentTheory.invariantPlaneVariety("invariant-plane-variety", LocalCarrierDescentTheory.atlas(), range(ints(v, 1, "[perVertex 0/1]")[0], 0, 1) == 1));
        a.unary("q-fibre-product", vec, c.qExt, true, v -> LocalCarrierDescentTheory.fibreProduct("q-fibre-product", atlas(v)));
        a.law("Session 100: invariant-plane-variety / q-fibre-product compute Inv_2 of the transport groupoid's holonomy algebra (per component / per shared fibre); no local choice is made."); }
    /** RootSystemAlgebra: Kac coordinates and gradings by labels. */
    static void extendRootSystem(ConcreteAlgebra<?> a, ConcreteMathematics m) { Carriers c = carriers(m); Algebra<RationalVector> vec = m.finiteVectors.algebra();
        a.unary("kac-coordinates", vec, c.kac, true, v -> E8KacGradings.kacCoordinates("kac-coordinates", ints(v, 1, "[m]")[0]));
        a.unary("grading-by-labels", vec, c.kac, true, v -> E8KacGradings.single("grading-by-labels", kac(v)));
        a.law("Session 100: kac-coordinates enumerates s_0 + sum a_i s_i = m for the E8 marks; grading-by-labels reads g_0 from the indecomposable degree-0 roots and cross-checks against the extended diagram."); }
    /** MatrixLieRepresentationAlgebra: graded constituents of g_1. */
    static void extendMatrixLie(ConcreteAlgebra<?> a, ConcreteMathematics m) { Carriers c = carriers(m); Algebra<RationalVector> vec = m.finiteVectors.algebra();
        a.unary("graded-constituents", vec, c.kac, true, v -> E8KacGradings.single("graded-constituents", kac(v)));
        a.law("Session 100: graded-constituents decomposes g_1 by highest weights and the Weyl dimension formula; the sum of the dimensions equals the number of degree-1 roots."); }
    /** SpinGeometryAlgebra: spin lifts of the fold fibre. */
    static void extendSpin(ConcreteAlgebra<?> a, ConcreteMathematics m) { Carriers c = carriers(m); Algebra<RationalVector> vec = m.finiteVectors.algebra();
        a.unary("fold-fibre-spin-lift", vec, c.spin, true, v -> FermionicRealizationTheory.spinLift("fold-fibre-spin-lift", ints(v, 1, "[q]")[0]));
        a.law("Session 100: fold-fibre-spin-lift lists all 2^q spin structures of T^q; none is selected without native data."); }
    /** LocalBRSTCohomologyAlgebra: anomaly descent on a graded piece. */
    static void extendBRST(ConcreteAlgebra<?> a, ConcreteMathematics m) { Carriers c = carriers(m); Algebra<RationalVector> vec = m.finiteVectors.algebra();
        a.unary("anomaly-descent", vec, c.kac, true, v -> E8KacGradings.anomalyBlocks("anomaly-descent", kac(v)));
        a.law("Session 100: anomaly-descent evaluates the exact cubic anomaly tensor of g_1 on the factor and center subspaces of the Cartan (SCAN diagnostic)."); }
    /** FiniteDiracModuliAlgebra: J / gamma / D constructor input. */
    static void extendDirac(ConcreteAlgebra<?> a, ConcreteMathematics m) { Carriers c = carriers(m); Algebra<RationalVector> vec = m.finiteVectors.algebra();
        a.unary("jgammad-constructor-input", vec, c.spin, true, v -> { ints(v, 0, "[]"); return FermionicRealizationTheory.jgdConstructorInput("jgammad-constructor-input"); });
        a.law("Session 100: jgammad-constructor-input requires a typed construction from a native A3 finite map; without it the input is NOT_APPLICABLE."); }
}
