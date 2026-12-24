package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.core.MathFailure;
import mathematics.jordan.*;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.*;

import java.math.BigInteger;

/**
 * Session 97 (T7551-T7720) registrations on the existing CCDRFinitePath algebra (same instance, "CCDRFinitePath." prefix). Every family returns a named immutable typed result built by a
 * concrete builder (mathematics.topology / mathematics.jordan); every carrier has the result's own validity predicate. Families: occupancy typing, update/dynamics, trigger/event rank,
 * Q descent (census; per-complex operations live on GraphHolonomyStarAlgebra), Kempf/HN (census; per-star operations live on ReductiveIncidenceInvariantAlgebra), E8 carriers, integration.
 */
final class CCDRFinitePathSession97Operations {
    private CCDRFinitePathSession97Operations() {}
    /** The S97 typed carriers; one instance per MathTool, shared with GraphHolonomyStarAlgebra and ReductiveIncidenceInvariantAlgebra. */
    static final class Carriers implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        final Algebra<ChiDimensionResult> chi; final Algebra<OccupancyTensorResult> occupancy; final Algebra<WeylDecompositionResult> weyl; final Algebra<KasnerClassificationResult> kasner; final Algebra<TidalOperatorResult> tidal;
        final Algebra<UpdateOperatorResult> update; final Algebra<InstabilityEigenspaceResult> instability; final Algebra<ModeDirectionResult> modeDirection; final Algebra<SignReconciliationResult> sign; final Algebra<TriggerTimeResult> trigger;
        final Algebra<QuotientLawResult> quotient; final Algebra<EventRankResult> eventRank; final Algebra<SequentialDirectResult> sequential; final Algebra<AvalancheResult> avalanche;
        final Algebra<QTransportResult> qTransport; final Algebra<QDescentResult> qDescent; final Algebra<MumfordCertificateResult> mumford; final Algebra<HNFiltrationResult> hn; final Algebra<HNCensusResult> hnCensus;
        final Algebra<VinbergCarrierResult> vinberg; final Algebra<SST97Result> sst;
        Carriers() {
            chi = ConcreteAlgebra.carrier("ChiDimensionResult", ChiDimensionResult.class, "Dimension analysis of the trigger chi_k under one reading (S97 Rule 148)", ChiDimensionResult::isValid);
            occupancy = ConcreteAlgebra.carrier("OccupancyTensorResult", OccupancyTensorResult.class, "Typed occupancy tensor with branch and reading (S97 Rule 147)", OccupancyTensorResult::isValid);
            weyl = ConcreteAlgebra.carrier("WeylDecompositionResult", WeylDecompositionResult.class, "Frame E/B(/H, D) split of the Weyl tensor with superenergy fit", WeylDecompositionResult::isValid);
            kasner = ConcreteAlgebra.carrier("KasnerClassificationResult", KasnerClassificationResult.class, "Kasner-sphere sign/multiplicity classification", KasnerClassificationResult::isValid);
            tidal = ConcreteAlgebra.carrier("TidalOperatorResult", TidalOperatorResult.class, "Jacobi/tidal operator on separation vectors (not the ADM linearisation)", TidalOperatorResult::isValid);
            update = ConcreteAlgebra.carrier("UpdateOperatorResult", UpdateOperatorResult.class, "Bianchi-I ADM update generator (GR-bulk SOURCE_CONDITIONAL branch)", UpdateOperatorResult::isValid);
            instability = ConcreteAlgebra.carrier("InstabilityEigenspaceResult", InstabilityEigenspaceResult.class, "Unstable generalised eigenspace for a declared time orientation", InstabilityEigenspaceResult::isValid);
            modeDirection = ConcreteAlgebra.carrier("ModeDirectionResult", ModeDirectionResult.class, "Mode space to fold direction with separate SELECTION and DYNAMICS verdicts", ModeDirectionResult::isValid);
            sign = ConcreteAlgebra.carrier("SignReconciliationResult", SignReconciliationResult.class, "S50 T1166 sign reconciliation against GR", SignReconciliationResult::isValid);
            trigger = ConcreteAlgebra.carrier("TriggerTimeResult", TriggerTimeResult.class, "Kasner trigger-time predicate (geometry only; content law conditional)", TriggerTimeResult::isValid);
            quotient = ConcreteAlgebra.carrier("QuotientLawResult", QuotientLawResult.class, "Rank-q quotient law (box, zonotope, ellipsoid)", QuotientLawResult::isValid);
            eventRank = ConcreteAlgebra.carrier("EventRankResult", EventRankResult.class, "Event rank q_mode / q_fold and q_max verdict", EventRankResult::isValid);
            sequential = ConcreteAlgebra.carrier("SequentialDirectResult", SequentialDirectResult.class, "Direct rank-q versus sequential rank-one folds with residues and legality", SequentialDirectResult::isValid);
            avalanche = ConcreteAlgebra.carrier("AvalancheResult", AvalancheResult.class, "Avalanche chain with q_eff and timing branch", AvalancheResult::isValid);
            qTransport = ConcreteAlgebra.carrier("QTransportResult", QTransportResult.class, "Discrete projector transport on a native complex (not Kato adiabatic transport)", QTransportResult::isValid);
            qDescent = ConcreteAlgebra.carrier("QDescentResult", QDescentResult.class, "Descent of an invariant 2-plane Q; local is not global", QDescentResult::isValid);
            mumford = ConcreteAlgebra.carrier("MumfordCertificateResult", MumfordCertificateResult.class, "Mumford subspace criterion for SL5 on Gr(2,5)^k, O(1,...,1)", MumfordCertificateResult::isValid);
            hn = ConcreteAlgebra.carrier("HNFiltrationResult", HNFiltrationResult.class, "Incidence-polygon HN filtration and direct Kempf weights", HNFiltrationResult::isValid);
            hnCensus = ConcreteAlgebra.carrier("HNCensusResult", HNCensusResult.class, "HN-type census and label-plane selection audit", HNCensusResult::isValid);
            vinberg = ConcreteAlgebra.carrier("VinbergCarrierResult", VinbergCarrierResult.class, "Vinberg carrier criteria for an E8 Z5 support (support is not a carrier)", VinbergCarrierResult::isValid);
            sst = ConcreteAlgebra.carrier("SST97Result", SST97Result.class, "SST-97 arrow certificate (verdict orchestration only)", SST97Result::isValid); } }

    /** Session 99 (E28): MathTool runner of CCDRFinitePath.fold-cascade-recurrence, bound at registration (static, so the serialisable operation lambda captures no MathTool). */
    private static volatile java.util.function.Function<RationalVector, Object> CASCADE_RUN;
    static Object cascadeRun(RationalVector x) { java.util.function.Function<RationalVector, Object> f = CASCADE_RUN; if (f == null) throw MathFailure.undefined("fold-avalanche runs fold-cascade-recurrence through the MathTool; construct ConcreteMathematics"); return f.apply(x); }
    static Carriers register(CCDRFinitePathAlgebra a, ConcreteMathematics math) { Carriers c = new Carriers();
        synchronized (CCDRFinitePathSession97Operations.class) { if (CASCADE_RUN == null) CASCADE_RUN = x -> math.flow(math.finiteVectors, java.util.Collections.singletonList(x)).performAlgebraTransfer("CCDRFinitePath.fold-cascade-recurrence").collectAlgebraItems().get(0).getResult(); } Algebra<RationalVector> vec = math.finiteVectors.algebra();
        // 1 occupancy typing
        a.unary("fold-chi-dimension", vec, c.chi, true, v -> { int[] x = ints(v, 2, "[reading code, k]"); return ChiDimensionAnalysis.analyse(ChiReading.of(x[0]), x[1]); });
        a.unary("fold-occupancy-branch", vec, c.occupancy, true, v -> { int n = whole(at(v, 2)); need(v.dimension() == 3 + 2 * n, "[branch, reading, n, matter_1..n, weyl_1..n]");
            return OccupancyBranchAnalysis.analyse(OccupancyBranch.of(whole(at(v, 0))), ChiReading.of(whole(at(v, 1))), slice(v, 3, n), slice(v, 3 + n, n)); });
        a.unary("fold-weyl-eb-split", vec, c.weyl, true, v -> { int[] x = ints(v, 2, "[k, fixture]"); return WeylFrameDecomposition.decompose(x[0], x[1]); });
        // 2 update / dynamics (GR-bulk SOURCE_CONDITIONAL branch)
        a.unary("fold-kasner-classify", vec, c.kasner, true, v -> KasnerBianchiModel.classify(ints(v, 1, "[n]")[0]));
        a.unary("fold-tidal-operator", vec, c.tidal, true, v -> KasnerBianchiModel.tidal(slice(v, 0, v.dimension())));
        a.unary("fold-bianchi1-flow", vec, c.update, true, v -> KasnerBianchiModel.update(slice(v, 0, v.dimension())));
        a.unary("fold-instability-eigenspace", vec, c.instability, true, v -> ModeDirectionAnalysis.instability(KasnerBianchiModel.update(slice(v, 1, v.dimension() - 1)), orientation(v)));
        a.unary("fold-dynamics-theorem", vec, c.modeDirection, true, v -> { Rational[] p = slice(v, 1, v.dimension() - 1);
            return ModeDirectionAnalysis.direction(ModeDirectionAnalysis.instability(KasnerBianchiModel.update(p), orientation(v)), KasnerBianchiModel.tidal(p), null); });
        a.unary("fold-sign-reconcile", vec, c.sign, true, v -> KasnerBianchiModel.reconcile(ints(v, 1, "[D]")[0]));
        // 3 trigger / event rank
        a.unary("fold-trigger-predicate", vec, c.trigger, true, v -> { int n = whole(at(v, 1)); need(v.dimension() == 3 + 2 * n, "[denominator, n, p_1..n, l_1..n, 4 G S]");
            return KasnerBianchiModel.trigger(whole(at(v, 0)), slice(v, 2, n), slice(v, 2 + n, n), at(v, 2 + 2 * n)); });
        a.unary("fold-quotient-rank-q", vec, c.quotient, true, v -> { int n = whole(at(v, 0)); int q = whole(at(v, 1 + n)); need(v.dimension() == 2 + n + q, "[n, l_1..n, q, s_1..q]"); return ConvexQuotientGeometry.box(slice(v, 1, n), wholes(v, 2 + n, q)); });
        a.unary("fold-polytope-quotient", vec, c.quotient, true, v -> { int n = whole(at(v, 0)), m = whole(at(v, 1)); int q = whole(at(v, 2 + m * n)); need(v.dimension() == 3 + m * n + q, "[n, m, generators (m x n row-major), q, s_1..q]");
            return ConvexQuotientGeometry.zonotope(matrix(v, 2, m, n), wholes(v, 3 + m * n, q)); });
        a.unary("fold-ellipsoid-projection-q", vec, c.quotient, true, v -> { int n = whole(at(v, 0)); need(v.dimension() == 2 + 2 * n * n, "[n, A (n x n), orthogonal basis (n x n), q]");
            return ConvexQuotientGeometry.ellipsoid(matrix(v, 1, n, n), matrix(v, 1 + n * n, n, n), whole(at(v, 1 + 2 * n * n))); });
        a.unary("fold-event-rank", c.update, c.eventRank, true, FoldEventRankAnalysis::eventRank);
        a.unary("fold-direct-vs-sequential", vec, c.sequential, true, v -> { int n = whole(at(v, 0)); int q = whole(at(v, 1 + n)); int base = 2 + n + q; need(v.dimension() == base || v.dimension() == base + 1 + 2 * q, "[n, l_1..n, q, s_1..q] or + [chi0, f_1..f_q, gamma_1..gamma_q] (FIXTURE)");
            return FoldEventRankAnalysis.sequentialVersusDirect(slice(v, 1, n), wholes(v, 2 + n, q), v.dimension() == base ? null : slice(v, base, 1 + 2 * q)); });
        a.unary("fold-avalanche", vec, c.avalanche, true, v -> { int d = whole(at(v, 0)); need(v.dimension() == d + 3, "[D, l_1..l_(D-1), chi0, f, gamma] (FIXTURE)"); if (d < 5 || d > 11) throw MathFailure.invalid("avalanche: 5 <= D <= 11 with D - 1 spatial extents");
            // Session 99 E28 / AD-205: reroute through the registered fold-cascade-recurrence (SHORTEST_EXTENT, RETRIGGER_BEFORE_RELAX, constant FIXTURE couplings), executed by the MathTool flow.
            int m = d - 4; Rational[] x = new Rational[d + 6 + 2 * m]; int p = 0; x[p++] = Rational.of(d); for (int i = 1; i < d; i++) x[p++] = at(v, i); x[p++] = Rational.ZERO; x[p++] = Rational.ZERO; x[p++] = Rational.ZERO; x[p++] = Rational.ZERO; x[p++] = Rational.ONE; x[p++] = at(v, d);
            for (int i = 0; i < m; i++) x[p++] = at(v, d + 1); for (int i = 0; i < m; i++) x[p++] = at(v, d + 2);
            Object r = cascadeRun(new RationalVector(x));
            return FoldEventRankAnalysis.fromCascade(d, slice(v, 1, d - 1), slice(v, d, 3), (mathematics.topology.StructuralResults.CascadeResult) r); });
        // 4 Q descent census (per complex: GraphHolonomyStar q-kato-transport / q-descent-object)
        a.unary("q-transport-census", vec, c.qTransport, true, v -> { ints(v, 0, "[]"); return ProjectorTransportDescent.transport(-1); });
        a.unary("q-intercomponent-probe", vec, c.qDescent, true, v -> { ints(v, 0, "[]"); return ProjectorTransportDescent.descent(-1); });
        // 5 Kempf/HN census (per star: ReductiveIncidenceInvariant a3-mumford-certificate / a3-hn-filtration)
        a.unary("a3-selection-audit", vec, c.hnCensus, true, v -> { ints(v, 0, "[]"); return SubspaceConfigurationStability.audit(); });
        // 6 E8
        a.unary("e8-carrier-closure", vec, c.vinberg, true, v -> VinbergCarrierBuilder.carrier(intAt(v, 1, "[representative] (-1 = census)")));
        // 7 integration (orchestration only)
        a.unary("sst97-arrow-certificate", vec, c.sst, true, v -> Session97Integration.arrows(Session97Integration.standardInputs(), SST97Result.Mode.values()[range(intAt(v, 1, "[mode: 0 STRICT, 1 SPLIT_ALL]"), 0, 1)]));
        a.unary("sst97-gate", c.sst, math.booleans.algebra(), false, r -> r.valid() && r.terminal.equals(Session97Integration.arrows(Session97Integration.standardInputs(), r.mode == SST97Result.Mode.STRICT ? SST97Result.Mode.SPLIT_ALL : SST97Result.Mode.STRICT).terminal));
        a.law("S97 families return named immutable typed results; row tables are only deprecated S96 adapters. Carrier predicates are the results' own validity checks (no x -> true).");
        a.law("fold-tidal-operator is the Jacobi/geodesic-deviation operator on separation vectors; fold-bianchi1-flow is the (homogeneous) ADM update generator; neither is the other (Rule 149/151).");
        a.law("Local Q (q-kato-transport/q-descent-object per complex) is never global: q-intercomponent-probe records GLUING_ABSENT across components (Rule 153).");
        a.law("Kempf = HN is EXTERNAL_COMPARATOR_ONLY (model equivalence unproved); a3-hn-filtration gives direct Kempf weights from the incidence polygon (Rule 156).");
        a.law("A support is not an E8 carrier: e8-carrier-closure tests semisimple, complete, locally flat and regular separately (Rule 157).");
        return c; }

    static void need(boolean b, String what) { if (!b) throw MathFailure.invalid("argument " + what); }
    static Rational at(RationalVector v, int i) { if (i < 0 || i >= v.dimension()) throw MathFailure.invalid("argument too short"); return v.get(i); }
    static int whole(Rational q) { if (!q.denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("integer entry expected"); return q.numerator().intValueExact(); }
    static int[] ints(RationalVector v, int n, String what) { need(v.dimension() == n, what); int[] o = new int[n]; for (int i = 0; i < n; i++) o[i] = whole(v.get(i)); return o; }
    static int intAt(RationalVector v, int n, String what) { return ints(v, n, what)[0]; }
    static int range(int x, int lo, int hi) { need(x >= lo && x <= hi, "code " + lo + ".." + hi); return x; }
    static int[] wholes(RationalVector v, int from, int n) { int[] o = new int[n]; for (int i = 0; i < n; i++) o[i] = whole(at(v, from + i)); return o; }
    static Rational[] slice(RationalVector v, int from, int n) { need(n >= 0 && from + n <= v.dimension(), "length"); Rational[] o = new Rational[n]; for (int i = 0; i < n; i++) o[i] = v.get(from + i); return o; }
    static Rational[][] matrix(RationalVector v, int from, int r, int c) { Rational[][] o = new Rational[r][c]; for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) o[i][j] = at(v, from + i * c + j); return o; }
    static boolean orientation(RationalVector v) { return range(whole(at(v, 0)), 0, 1) == 1; }
}
