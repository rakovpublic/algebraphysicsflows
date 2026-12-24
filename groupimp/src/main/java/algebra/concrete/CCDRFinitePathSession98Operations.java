package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.core.MathFailure;
import mathematics.jordan.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import mathematics.topology.StructuralResults.*;

import java.math.BigInteger;

/**
 * Session 98 (prompt section 6.3): CCDR registrations of the typed S98 families. Every operation decodes a typed vector, calls one concrete builder of the four new algebras
 * (EquivariantBifurcation, SpectralTripleDeformation, ExceptionalLieRepresentation, EquivariantIndex) or of the S98 topology/jordan builders, and returns a typed CertifiedResult.
 * The sst98-* operations are verdict orchestration only (Session98Integration) and consume SST98Inputs produced by the MathTool pipeline (Session98Pipeline).
 */
final class CCDRFinitePathSession98Operations {
    private CCDRFinitePathSession98Operations() {}
    static final class Carriers implements java.io.Serializable {
        private static final long serialVersionUID=1L;
        final Algebra<SpectralDecompositionResult> spectral; final Algebra<IsotypicResult> isotypic; final Algebra<SpectralFlowResult> flow; final Algebra<MorseIndexResult> morse; final Algebra<CrossingResult> crossing;
        final Algebra<IsotropyResult> isotropy; final Algebra<BifurcationResult> bifurcation; final Algebra<PersistenceResult> persistence; final Algebra<RankTheoremResult> rank; final Algebra<CarrierTransitionResult> carrier;
        final Algebra<StabilityOperatorResult> stability; final Algebra<NuTriggerBridgeResult> nu; final Algebra<CascadeResult> cascade; final Algebra<DeformationResult> deformation; final Algebra<QMorphismResult> qMorphism;
        final Algebra<StarAnalysisResult> star; final Algebra<ExceptionalRepresentationResult> exceptional; final Algebra<EmbeddingResult> embedding; final Algebra<BranchingResult> branching; final Algebra<ConjugacyResult> conjugacy;
        final Algebra<IndexResult> index; final Algebra<AnomalyResult> anomaly; final Algebra<ExtensionResult> extension; final Algebra<SST98Inputs> sstInputs; final Algebra<SST98Result> sst;
        Carriers() {
            spectral = c("SpectralDecompositionResult", SpectralDecompositionResult.class, "Exact spectral decomposition with characteristic polynomial and inner-product provenance");
            isotypic = c("IsotypicResult", IsotypicResult.class, "Isotypic decomposition of a finite-group representation (character projectors)");
            flow = c("SpectralFlowResult", SpectralFlowResult.class, "Signed spectral flow of a self-adjoint family on an interval with crossing forms");
            morse = c("MorseIndexResult", MorseIndexResult.class, "Morse index with sign convention and orientation");
            crossing = c("CrossingResult", CrossingResult.class, "Crossing classification (regular / degenerate) at a parameter");
            isotropy = c("IsotropyResult", IsotropyResult.class, "Isotropy lattice and axial subgroups of a finite-group representation");
            bifurcation = c("BifurcationResult", BifurcationResult.class, "Equivariant branching / Lyapunov-Schmidt reduction / admissibility");
            persistence = c("PersistenceResult", PersistenceResult.class, "Persistence of a kernel along a parameter interval");
            rank = c("RankTheoremResult", RankTheoremResult.class, "Compactification-rank theorem R1-R5 with identification lemmas");
            carrier = c("CarrierTransitionResult", CarrierTransitionResult.class, "Post-fold carrier transition K_{d,m} -> K_{d-1,m+1} (Kaluza-Klein)");
            stability = c("StabilityOperatorResult", StabilityOperatorResult.class, "Occupancy Hessian / stability operator with branch and norm provenance");
            nu = c("NuTriggerBridgeResult", NuTriggerBridgeResult.class, "Running-vacuum nu-trigger bridge (symbolic nu only)");
            cascade = c("CascadeResult", CascadeResult.class, "Stage-indexed re-trigger cascade with q_eff bound");
            deformation = c("DeformationResult", DeformationResult.class, "Deformation cohomology (D-moduli / representation / Hochschild / Q-carrier)");
            qMorphism = c("QMorphismResult", QMorphismResult.class, "Shared-vertex Q morphisms and groupoid holonomy (no clique closure)");
            star = c("StarAnalysisResult", StarAnalysisResult.class, "A3 star-71 structure, selector search and A3 -> finite map");
            exceptional = c("ExceptionalRepresentationResult", ExceptionalRepresentationResult.class, "Exceptional Lie data: Jacobi certificate, Weyl / Freudenthal modules");
            embedding = c("EmbeddingResult", EmbeddingResult.class, "Subalgebra derived from an E8 carrier (types from invariants)");
            branching = c("BranchingResult", BranchingResult.class, "Branching of an E8 module along a carrier torus");
            conjugacy = c("ConjugacyResult", ConjugacyResult.class, "E8 carrier G_0-class bounds and bounded classification scope");
            index = c("IndexResult", IndexResult.class, "Ordinary / equivariant / boundary / spectral-flow index");
            anomaly = c("AnomalyResult", AnomalyResult.class, "Anomaly traces on derived representation weights");
            extension = c("ExtensionResult", ExtensionResult.class, "Session 98 extension of an existing algebra (scope recorded)");
            sstInputs = ConcreteAlgebra.carrier("SST98Inputs", SST98Inputs.class, "Same-run MathTool pipeline inputs of SST-98 with hashes", SST98Inputs::isValid);
            sst = ConcreteAlgebra.carrier("SST98Result", SST98Result.class, "SST-98 arrow certificate (verdict orchestration only)", SST98Result::isValid); }
        static <T extends CertifiedResult> Algebra<T> c(String name, Class<T> k, String d) { return ConcreteAlgebra.carrier(name, k, d, r -> r != null && r.valid()); } }

    static Carriers register(CCDRFinitePathAlgebra a, ConcreteMathematics math) { Carriers c = new Carriers(); Algebra<RationalVector> vec = math.finiteVectors.algebra();
        // 1 bifurcation / rank
        a.unary("fold-bifurcation-adm", vec, c.bifurcation, true, v -> { need(v.dimension() == 0, "[]"); return EquivariantBifurcationTheory.linearOnly("fold-bifurcation-adm", CompactificationRankTheory.kasnerCircleADM(), "no native nonlinear ADM update equation beyond the linearised Bianchi I generator (S97 E22)", false); });
        a.unary("fold-bifurcation-occupancy", vec, c.stability, true, v -> { int n = whole(at(v, 1)); need(v.dimension() == 4 + 2 * n, "[branch, n, matter_1..n, weyl_1..n, axis, declared inner product 0/1]");
            return OccupancyHessianAnalysis.analyse("fold-bifurcation-occupancy", OccupancyBranch.of(whole(at(v, 0))), slice(v, 2, n), slice(v, 2 + n, n), whole(at(v, 2 + 2 * n)), range(whole(at(v, 3 + 2 * n)), 0, 1) == 1); });
        a.unary("fold-bifurcation-cluster", vec, c.bifurcation, true, v -> EquivariantBifurcationTheory.branching("fold-bifurcation-cluster", BifurcationExamples.symmetricStandardEquation(range(ints(v, 1, "[n]")[0], 2, 5))));
        a.unary("fold-rank-theorem", vec, c.rank, true, v -> { int n = whole(at(v, 0)); range(n, 3, 10); need(v.dimension() == 1 || v.dimension() == 1 + n, "[n] or [n, p_1..p_n]"); return CompactificationRankTheory.theorem("fold-rank-theorem", n, v.dimension() == 1 ? null : slice(v, 1, n)); });
        // 2 carrier
        a.unary("fold-kk-reduce", vec, c.carrier, true, v -> { int d = whole(at(v, 0)); range(d, 5, 11); int s = whole(at(v, d)); need(v.dimension() == d + 1 + s, "[d, p_1..p_(d-1), s, axes_1..s]");
            return KaluzaKleinReduction.transition("fold-kk-reduce", KaluzaKleinReduction.vacuum(slice(v, 1, d - 1)), wholes(v, d + 1, s)); });
        // 3 trigger
        a.unary("fold-nu-bridge", vec, c.nu, true, v -> { int[] x = ints(v, 2, "[k, numeric nu 0/1]"); return RunningVacuumBridge.bridge("fold-nu-bridge", x[0], range(x[1], 0, 1) == 1); });
        // 4 cascade
        a.unary("fold-cascade-recurrence", vec, c.cascade, true, v -> { int D = whole(at(v, 0)); range(D, 5, 11); int p = D; int sel = range(whole(at(v, p)), 0, 4), tim = range(whole(at(v, p + 1)), 0, 2); boolean swap = range(whole(at(v, p + 2)), 0, 1) == 1; int na = whole(at(v, p + 3));
            int[] axes = na == 0 ? null : wholes(v, p + 4, na); int q = p + 4 + na; boolean fx = range(whole(at(v, q)), 0, 1) == 1; int fl = 1 + 2 * (D - 4); need(v.dimension() == q + 1 + (fx ? fl : 0), "[D, ext_1..ext_(D-1), selection, timing, swap, nAxes, axes.., fixture flag, (chi0, f_1..f_(D-4), gamma_1..gamma_(D-4))]");
            return CascadeRecurrence.run("fold-cascade-recurrence", D, slice(v, 1, D - 1), CascadeRecurrence.Selection.values()[sel], axes, CascadeRecurrence.Timing.values()[tim], fx ? slice(v, q + 1, fl) : null, swap); });
        // 5 deformation
        a.unary("sm-deformation-comparator", vec, c.deformation, true, v -> { int code = range(ints(v, 1, "[algebra code 1..4]")[0], 1, 4); DeformationProblem pr = SpectralTripleDeformationTheory.named(code, DeformationProblem.Type.ALGEBRA_HOCHSCHILD);
            return code == 4 ? SpectralTripleDeformationTheory.separability("sm-deformation-comparator", pr) : SpectralTripleDeformationTheory.hochschild("sm-deformation-comparator", pr); });
        a.unary("sm-deformation-native", vec, c.deformation, true, v -> { need(v.dimension() == 0, "[]"); return SpectralTripleDeformationTheory.nativeFinite("sm-deformation-native", QStarStructureAnalysis.finiteMap("a3-finite-map").status()); });
        a.unary("q-extension-uniqueness", vec, c.deformation, true, v -> { need(v.dimension() == 0, "[]"); return SpectralTripleDeformationTheory.qCarrier("q-extension-uniqueness"); });
        // 6 Q / A3
        a.unary("q-shared-vertex-morphism", vec, c.qMorphism, true, v -> { need(v.dimension() == 0, "[]"); return QStarStructureAnalysis.qMorphisms("q-shared-vertex-morphism"); });
        a.unary("q-groupoid-holonomy", vec, c.qMorphism, true, v -> { need(v.dimension() == 0, "[]"); return QStarStructureAnalysis.holonomy("q-groupoid-holonomy"); });
        a.unary("a3-star71-analysis", vec, c.star, true, v -> { need(v.dimension() == 0, "[]"); return QStarStructureAnalysis.star71("a3-star71-analysis"); });
        a.unary("a3-native-selector", vec, c.star, true, v -> { need(v.dimension() == 0, "[]"); return QStarStructureAnalysis.selector("a3-native-selector"); });
        a.unary("a3-finite-map", vec, c.star, true, v -> { need(v.dimension() == 0, "[]"); return QStarStructureAnalysis.finiteMap("a3-finite-map"); });
        // 7 exceptional
        a.unary("e8-carrier-subalgebra", vec, c.embedding, true, v -> ExceptionalLieAlgorithms.subalgebra("e8-carrier-subalgebra", ints(v, 1, "[carrier class]")[0]));
        a.unary("e8-carrier-branching", vec, c.branching, true, v -> ExceptionalLieAlgorithms.branching("e8-carrier-branching", ints(v, 1, "[carrier class]")[0]));
        a.unary("e8-g0-conjugacy", vec, c.conjugacy, true, v -> ExceptionalLieAlgorithms.classification("e8-g0-conjugacy", range(ints(v, 1, "[cap <= 4000]")[0], 1, 4000)));
        a.unary("e8-sm-chain", vec, c.embedding, true, v -> { need(v.dimension() == 0, "[]"); return ExceptionalLieAlgorithms.smChain("e8-sm-chain"); });
        // 8 index
        a.unary("fold-index-free-quotient", vec, c.index, true, v -> { need(v.dimension() == 0, "[]"); return EquivariantIndexTheory.foldFreeQuotient("fold-index-free-quotient"); });
        a.unary("fold-index-boundary", vec, c.index, true, v -> { need(v.dimension() == 0, "[]"); return EquivariantIndexTheory.foldBoundary("fold-index-boundary"); });
        a.unary("fold-index-family", c.carrier, c.index, true, t -> EquivariantIndexTheory.foldFamily("fold-index-family", t.status() + "; upstream " + t.resultHash().substring(0, 12))); // Session 99 E24 repair: typed carrier input, no hard-coded point
        a.unary("sm-anomaly-derived", vec, c.anomaly, true, v -> { if (v.dimension() == 2) { int[] gx = ints(v, 2, "[1, grade]"); need(gx[0] == 1, "[1, grade] (Session 99 graded piece)"); // Session 99 (T8038): anomaly on a derived complex graded piece
                java.util.List<Rational[]> gw = mathematics.jordan.E8SubsystemClassification.gradeWeights(gx[1]); int[] gc = new int[gw.size()], gm = new int[gw.size()]; java.util.Arrays.fill(gc, 1); java.util.Arrays.fill(gm, 1);
                return EquivariantIndexTheory.anomaly("sm-anomaly-derived", "E8 graded piece g_" + gx[1] + " of the derived Z-grading (E8ClassificationResult CHIRAL_CANDIDATE; 4D Weyl assignment NOT_DERIVED)", gw, gc, gm, true, false); }
            int cls = ints(v, 1, "[carrier class] or [1, grade]")[0]; java.util.List<Rational[]> w = new java.util.ArrayList<>(); java.util.List<Integer> m = new java.util.ArrayList<>(); ExceptionalLieAlgorithms.adjointTorusWeights(cls, w, m);
            int[] ch = new int[w.size()]; java.util.Arrays.fill(ch, 1); int[] mm = new int[m.size()]; for (int i = 0; i < mm.length; i++) mm[i] = m.get(i);
            return EquivariantIndexTheory.anomaly("sm-anomaly-derived", "E8 carrier class " + cls + " adjoint 248 on the carrier torus", w, ch, mm, true, false); });
        // 9 integration (orchestration only)
        a.unary("sst98-inputs", vec, c.sstInputs, true, v -> Session98Pipeline.run(range(ints(v, 1, "[fixture 0/1]")[0], 0, 1) == 1));
        a.unary("sst98-arrow-certificate", c.sstInputs, c.sst, true, in -> Session98Integration.arrows(in, SST98Result.Mode.STRICT));
        a.unary("sst98-split-all", c.sstInputs, c.sst, true, in -> Session98Integration.arrows(in, SST98Result.Mode.SPLIT_ALL));
        a.unary("sst98-fixture-gate", c.sstInputs, c.sst, true, in -> Session98Integration.arrows(in, SST98Result.Mode.FIXTURE));
        a.unary("sst98-gate", c.sst, math.booleans.algebra(), false, Session98Integration::gate);
        a.law("Session 98: fold-rank-theorem proves R1 (2 <= q_shrink_fwd <= n-1, 1 <= q_shrink_bwd <= n-2 on nontrivial Kasner points), derives the ADM operator (R2), quotes q_fold = 1 as HARD_CORE (R3) and q_eff <= D-4 as a source endpoint rule (R4); identification lemmas are NOT_IDENTIFIED.");
        a.law("Session 98: fold-kk-reduce maps the vacuum Kasner carrier K_{d,m} to K_{d-1,m+1} by circle Kaluza-Klein reduction (SOURCE_CONDITIONAL on GR bulk, KK, circle, isometry, truncation); the reduced data satisfy the reduced Hamiltonian constraint exactly.");
        a.law("Session 98: fold-nu-bridge never takes a numeric nu (NUMERIC_NU_FORBIDDEN); nu_eff = (8 pi G / 3)(c + 2 alpha H^2/H_I^2) is symbolic and the trigger is CONDITIONAL on a local collapse law.");
        a.law("Session 98: fold-cascade-recurrence with a FIXTURE reproduces fold-avalanche's chi sequence exactly (adapter hash identity); symbolic runs give the q_eff upper count only; a declared selection rule never closes an arrow.");
        a.law("Session 98: q-shared-vertex-morphism certifies intertwiners only where both local Q planes are known at a shared fibre; no clique closure; global gluing requires a connected certified morphism graph.");
        a.law("Session 98: e8-* operations name subalgebra types only from (rank, #roots) per component; the adjoint branching is self-conjugate, so chirality is not derived; hypercharge is never inserted.");
        a.law("Session 98: fold-index-free-quotient / fold-index-boundary / fold-index-family return INDEX_ACTION_NOT_DEFINED / BOUNDARY_INDEX_NOT_DEFINED / INDEX_FAMILY_NOT_DEFINED: no native action, boundary problem or Dirac family is supplied by the source.");
        a.law("Session 98: sst98-* are orchestration only: inputs come from one MathTool pipeline run (run id, input/result/upstream hashes); STRICT, SPLIT_ALL and FIXTURE are separate; fixture, manual, stale and hash-mismatched inputs are rejected; a fixture never closes an arrow.");
        Session98Pipeline.bind((name, v) -> { algebraflow.IAlgebraFlow<?> f = math.flow(math.finiteVectors, java.util.Collections.singletonList(v)); for (String n : name.split(">")) f = f.performAlgebraTransfer("CCDRFinitePath." + n); return f.collectAlgebraItems().get(0).getResult(); });
        return c; }

    static void need(boolean b, String what) { if (!b) throw MathFailure.invalid("argument " + what); }
    static Rational at(RationalVector v, int i) { if (i < 0 || i >= v.dimension()) throw MathFailure.invalid("argument too short"); return v.get(i); }
    static int whole(Rational q) { if (!q.denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("integer entry expected"); return q.numerator().intValueExact(); }
    static int[] ints(RationalVector v, int n, String what) { need(v.dimension() == n, what); int[] o = new int[n]; for (int i = 0; i < n; i++) o[i] = whole(v.get(i)); return o; }
    static int range(int x, int lo, int hi) { need(x >= lo && x <= hi, "code " + lo + ".." + hi); return x; }
    static int[] wholes(RationalVector v, int from, int n) { int[] o = new int[n]; for (int i = 0; i < n; i++) o[i] = whole(at(v, from + i)); return o; }
    static Rational[] slice(RationalVector v, int from, int n) { need(n >= 0 && from + n <= v.dimension(), "length"); Rational[] o = new Rational[n]; for (int i = 0; i < n; i++) o[i] = v.get(from + i); return o; }
    static Rational[][] matrix(RationalVector v, int from, int r, int c) { Rational[][] o = new Rational[r][c]; for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) o[i][j] = at(v, from + i * c + j); return o; }
}
