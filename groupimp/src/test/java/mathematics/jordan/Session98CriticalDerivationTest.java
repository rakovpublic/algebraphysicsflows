package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.AdvancedNativeTestSupport;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import mathematics.topology.StructuralResults.*;
import org.junit.AfterClass;
import org.junit.Test;

import java.io.*;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 98 (T7721-T7890) focused test. Every family runs end to end (prompt section 6): production ConcreteMathematics wiring, discovery of the registered operation, execution through
 * MathTool (DAOModuleFlow typed98 / algebra98 / sst98 -&gt; AlgebraFlow.performAlgebraTransfer, or AdvancedNativeTestSupport.run for binary operations), the S98 typed graph, typed certified
 * results (status, provenance, SHA-256 result hash) compared with exact references computed independently here, typed failures on invalid input, and the mutants of section 7.
 * Every result is appended as JSON to target/session98-evidence.jsonl.
 */
public class Session98CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static final List<String> EVIDENCE = Collections.synchronizedList(new ArrayList<>());
    static <T extends CertifiedResult> T ev(T r) { assertTrue("valid " + r, r.valid()); assertFalse(r.operation().isEmpty()); assertEquals(64, r.resultHash().length()); EVIDENCE.add(r.json()); return r; }
    static Rational q(String s) { return parse(s); }
    static RationalVector e() { return new RationalVector(new Rational[0]); }
    static Rational r(long a, long b) { return Rational.of(a, b); }
    static RationalVector vr(Rational... x) { return new RationalVector(x); }
    static <T> T op(String id, RationalVector v) { return DAOModuleFlow.typed98(M, id, v); }
    static Object run(algebra.concrete.ConcreteAlgebra<?> a, String n, Object x, Object y) { return AdvancedNativeTestSupport.run(M, a, n, x, y); }
    static SST98Inputs STRICT_INPUTS; static SST98Result STRICT;
    static synchronized SST98Result strict() { if (STRICT == null) { STRICT = DAOModuleFlow.sst98(M, false, "sst98-arrow-certificate"); STRICT_INPUTS = STRICT.inputs; } return STRICT; }

    @AfterClass public static void export() throws IOException { File d = new File("target"); d.mkdirs(); try (Writer w = new OutputStreamWriter(new FileOutputStream(new File(d, "session98-evidence.jsonl")), StandardCharsets.UTF_8)) { for (String s : EVIDENCE) w.write(s + "\n"); } }

    @Test public void architectureFourAlgebrasInOrderAndTypedGraph() {                                       // T7721-T7740, T7871
        List<algebra.concrete.ConcreteAlgebra<?>> all = M.algebras(); int a = all.indexOf(M.equivariantBifurcation), b = all.indexOf(M.spectralTripleDeformation), c = all.indexOf(M.exceptionalLieRepresentation), d = all.indexOf(M.equivariantIndex);
        assertTrue(a >= 0 && a < b && b < c && c < d);                                                       // AD-194 order
        assertEquals("EquivariantBifurcation(Q)", M.equivariantBifurcation.algebra().getAlgebraName()); assertEquals("EquivariantIndex(Q)", M.equivariantIndex.algebra().getAlgebraName());
        Map<String, Session98TypedGraph.Node> g = Session98TypedGraph.nodes(); int ops = 0, orch = 0, alg = 0;
        for (Session98TypedGraph.Node n : g.values()) { String id = n.kind.equals("ALGEBRA_OP") ? n.id : n.algebra + "." + n.id; assertNotNull("registered " + id, M.operations().get(id));
            if (n.kind.equals("OP")) ops++; else if (n.kind.equals("ORCH")) orch++; else alg++; }
        assertEquals(23, ops); assertEquals(5, orch); assertEquals(14, alg);
        for (algebra.concrete.ConcreteAlgebra<?> x : Arrays.asList(M.equivariantBifurcation, M.spectralTripleDeformation, M.exceptionalLieRepresentation, M.equivariantIndex)) assertTrue(x.laws().size() >= 3);
        int s98 = 0; for (String l : M.ccdrFinitePaths.laws()) if (l.startsWith("Session 98")) s98++; assertTrue(s98 >= 5);
        rejects("not in the S98 typed graph", () -> Session98TypedGraph.node("fold-avalanche"));
    }

    @Test public void bifurcationAlgebraSpectralFlowMorseIsotropyBranching() {                                 // T7741-T7760
        EquivariantOperatorFamily f = BifurcationExamples.symmetricStandard(3);
        // L(lambda) = -P + lambda (I - P), P the projector on the diagonal: eigenvalues -1 (diagonal) and lambda (standard, multiplicity 2) - computed independently here.
        SpectralFlowResult sf = ev((SpectralFlowResult) run(M.equivariantBifurcation, "spectral-flow", f, v(-1, 1))); assertEquals(2, sf.i("spectral_flow"));
        MorseIndexResult gen = ev((MorseIndexResult) run(M.equivariantBifurcation, "morse-index", f, v(1, 1, 0))), hes = ev((MorseIndexResult) run(M.equivariantBifurcation, "morse-index", f, v(1, 1, 1)));
        assertEquals(2, gen.i("index")); assertEquals(1, hes.i("index")); MorseIndexResult back = ev((MorseIndexResult) run(M.equivariantBifurcation, "morse-index", f, v(1, 0, 0)));
        assertNotEquals(gen.s("orientation"), back.s("orientation"));                                         // both time orientations recorded
        IsotypicResult iso = ev(DAOModuleFlow.algebra98(M, M.naturals, BigInteger.valueOf(3), "EquivariantBifurcation(Q).symmetric-standard-family", "EquivariantBifurcation(Q).isotypic-decomposition")); assertEquals(3, iso.i("dimension"));
        IsotropyResult it = ev(DAOModuleFlow.algebra98(M, M.naturals, BigInteger.valueOf(3), "EquivariantBifurcation(Q).symmetric-standard-family", "EquivariantBifurcation(Q).isotropy-lattice"));
        assertEquals(6, it.i("subgroups")); assertEquals(4, it.list("classes").size());                        // S3: {e}, 3 x Z2, A3, S3
        CrossingResult cr = ev((CrossingResult) run(M.equivariantBifurcation, "crossing-classify", f, Rational.ZERO)); assertTrue(cr.status().length() > 0);
        BifurcationResult br = ev(op("fold-bifurcation-cluster", v(3))); assertTrue(br.status().startsWith("EQUIVARIANT_BRANCHING")); assertEquals(DerivationProvenance.EXTERNAL_THEOREM, br.provenance());
        BifurcationResult adm = ev(op("fold-bifurcation-adm", e())); assertTrue(adm.status().startsWith("REDUCTION_LINEAR_ONLY")); assertTrue(adm.list("branches").isEmpty());
        StabilityOperatorResult occ = ev(op("fold-bifurcation-occupancy", vr(Rational.ONE, q("3"), q("1"), q("2"), q("3"), q("1"), q("-5"), q("-6"), Rational.ZERO, Rational.ONE))); assertTrue(occ.status().startsWith("NATIVE_ROUTE_UNDERDETERMINED"));
        rejects("", () -> DAOModuleFlow.typed98(M, "fold-bifurcation-cluster", v(9)));
        rejects("", () -> run(M.equivariantBifurcation, "operator-family", v(2, 1, 1, 0, 1, 1, 0, 0, 2), null));  // diag(1,2) does not commute with the swap
    }

    @Test public void rankKaluzaKleinNuAndCascade() {                                                          // T7761-T7795
        RankTheoremResult rk = ev(op("fold-rank-theorem", v(3))); assertTrue(rk.status().startsWith("RANK_THEOREM")); assertEquals("HARD_CORE", rk.s("q_fold_provenance"));
        assertTrue(rk.status().contains("q_shrink_fwd") && rk.status().contains("q_shrink_bwd"));            // both time orientations
        CarrierTransitionResult kk = ev(op("fold-kk-reduce", vr(q("5"), r(-1, 2), r(1, 2), r(1, 2), r(1, 2), Rational.ONE, Rational.ZERO)));
        assertTrue(kk.status().startsWith("CARRIER_PRESERVED[K_{4,1}")); assertEquals(DerivationProvenance.SOURCE_CONDITIONAL, kk.provenance()); assertEquals(4, kk.i("d_out"));
        assertTrue(KaluzaKleinReduction.constraintIdentity() && KaluzaKleinReduction.sumIdentity());
        NuTriggerBridgeResult nu = ev(op("fold-nu-bridge", v(4, 0))); assertTrue(nu.status().startsWith("NU_TRIGGER_CONDITIONAL")); assertFalse(nu.z("numeric_nu_in_trigger"));
        rejects("NUMERIC_NU_FORBIDDEN", () -> DAOModuleFlow.typed98(M, "fold-nu-bridge", v(4, 1)));           // mutant: numeric nu
        CascadeResult cs = ev(op("fold-cascade-recurrence", v(7, 1, 2, 3, 5, 7, 11, 0, 0, 0, 0, 0))); assertEquals(DerivationProvenance.DERIVED, cs.provenance()); assertEquals("A_pre/A_post", cs.s("ratio_orientation"));
        CascadeResult sel = ev(op("fold-cascade-recurrence", v(7, 1, 2, 3, 5, 7, 11, 4, 0, 0, 0, 0))); assertTrue(sel.s("stop").startsWith("SELECTION_RULE_NOT_DEFINED"));
        CascadeResult swapped = CascadeRecurrence.run("fold-cascade-recurrence", 7, new Rational[]{q("1"), q("2"), q("3"), q("5"), q("7"), q("11")}, CascadeRecurrence.Selection.SHORTEST_EXTENT, null, CascadeRecurrence.Timing.RETRIGGER_BEFORE_RELAX, null, true);
        assertFalse("mutant: swapped cascade ratio", swapped.valid());
        rejects("", () -> DAOModuleFlow.typed98(M, "fold-cascade-recurrence", v(7, 1, 2, 3, 5, 7, 11, 0, 0, 0, 0, 1)));   // fixture flag without values
    }

    @Test public void deformationAlgebraAndComparators() {                                                     // T7811-T7825
        DeformationResult two = ev(DAOModuleFlow.algebra98(M, M.rationals, Rational.ONE, "SpectralTripleDeformation(Q).two-point-problem", "SpectralTripleDeformation(Q).deformation-cohomology"));
        assertEquals(1, two.i("H1")); assertEquals(0, two.i("H2")); assertFalse(two.z("family_count_from_cohomology"));
        DeformationResult dual = ev(DAOModuleFlow.algebra98(M, M.naturals, BigInteger.ONE, "SpectralTripleDeformation(Q).algebra-problem", "SpectralTripleDeformation(Q).hochschild-cohomology"));
        assertEquals(1, dual.i("H1")); assertEquals(1, dual.i("H2"));                                       // Q[e]/e^2: Der = <e d/de>, HH^2 = 1
        for (int k = 2; k <= 3; k++) { DeformationResult h = ev(DAOModuleFlow.algebra98(M, M.naturals, BigInteger.valueOf(k), "SpectralTripleDeformation(Q).algebra-problem", "SpectralTripleDeformation(Q).hochschild-cohomology")); assertEquals(0, h.i("H1")); assertEquals(0, h.i("H2")); }
        DeformationResult rep = ev(DAOModuleFlow.algebra98(M, M.naturals, BigInteger.valueOf(3), "SpectralTripleDeformation(Q).representation-problem", "SpectralTripleDeformation(Q).representation-deformation")); assertEquals(0, rep.i("H1"));
        DeformationResult af = ev(op("sm-deformation-comparator", v(4))); assertTrue(af.status().startsWith("SEPARABLE")); assertEquals(DerivationProvenance.EXTERNAL_THEOREM, af.provenance());
        DeformationResult nat = ev(op("sm-deformation-native", e())); assertTrue(nat.status().startsWith("NATIVE_DEFORMATION_NOT_DEFINED"));
        DeformationResult qx = ev(op("q-extension-uniqueness", e())); assertTrue(qx.status().startsWith("Q_EXTENSION_NOT_DEFINED"));
        rejects("", () -> run(M.spectralTripleDeformation, "two-point-problem", Rational.ZERO, null));
    }

    @Test public void qMorphismsHolonomyAndA3Star() {                                                          // T7796-T7810, T7826-T7835
        QMorphismResult qm = ev(op("q-shared-vertex-morphism", e())); assertTrue(qm.status().startsWith("GLUING_ABSENT")); assertFalse(qm.z("clique_closure"));
        assertEquals(16, qm.i("complexes")); assertEquals(qm.i("candidates"), qm.i("certified") + qm.i("failing") + qm.i("undecided"));
        QMorphismResult h = ev(op("q-groupoid-holonomy", e())); assertTrue(h.status().startsWith("GROUPOID_NOT_CONNECTED"));
        StarAnalysisResult s = ev(op("a3-star71-analysis", e())); assertTrue(s.status().startsWith("A3_NOT_SELECTED")); assertTrue(s.status().contains("separated by its invariant tuple"));
        StarAnalysisResult sel = ev(op("a3-native-selector", e())); assertFalse(sel.z("native_discriminator"));
        StarAnalysisResult fm = ev(op("a3-finite-map", e())); assertTrue(fm.status().startsWith("A3_FINITE_MAP_NOT_DERIVED"));
    }

    @Test public void exceptionalLieJacobiWeylFreudenthalAndCarriers() {                                      // T7836-T7855
        ExceptionalRepresentationResult jac = ev(DAOModuleFlow.algebra98(M, M.naturals, BigInteger.valueOf(2), "ExceptionalLieRepresentation(Q).exceptional-type", "ExceptionalLieRepresentation(Q).jacobi-certificate"));
        assertEquals(2511496, jac.i("triples")); assertEquals(0, jac.i("failures")); assertEquals(0, jac.i("antisymmetry_failures"));
        int[] mp = ExceptionalLieAlgorithms.mutantPair(); long[] bad = ExceptionalLieAlgorithms.jacobi(mp[0], mp[1]); assertTrue("mutant: Jacobi sign flip detected", bad[1] > 0);
        ExceptionalLieData e8 = ExceptionalLieData.of("E8"), g2 = ExceptionalLieData.of("G2"), f4 = ExceptionalLieData.of("F4");
        assertEquals(248, e8.dimension()); assertEquals(14, g2.dimension()); assertEquals(52, f4.dimension());
        long[] adjW = new long[8]; adjW[ExceptionalLieAlgorithms.fundamentalOfDimension(e8, 248).get(0)] = 1;
        ExceptionalRepresentationResult adj = ev((ExceptionalRepresentationResult) run(M.exceptionalLieRepresentation, "highest-weight-module", e8, v(adjW)));
        assertEquals(adj.i("weyl_dimension"), adj.i("freudenthal_total"));
        for (Object[] t : new Object[][]{{g2, 7}, {f4, 26}, {e8, 248}, {e8, 3875}}) { ExceptionalLieData L = (ExceptionalLieData) t[0]; int dim = (Integer) t[1]; List<Integer> w = ExceptionalLieAlgorithms.fundamentalOfDimension(L, dim);
            assertFalse(L.type + " " + dim, w.isEmpty()); int[] lam = new int[L.rank]; lam[w.get(0)] = 1; assertEquals(Rational.of(dim), ExceptionalLieAlgorithms.weylDimension(L, lam));
            int tot = 0; for (int m : ExceptionalLieAlgorithms.freudenthal(L, lam).values()) { assertTrue(m > 0); tot += m; } assertEquals(dim, tot); }
        EmbeddingResult sub = ev(op("e8-carrier-subalgebra", v(2))); assertTrue(sub.z("derived_from_carrier")); assertFalse(sub.z("hard_coded_subgroup")); assertEquals(6, sub.i("psi_roots")); assertEquals(72, sub.i("perp_roots"));
        BranchingResult bb = ev(op("e8-carrier-branching", v(2))); assertEquals(248, bb.i("total_dimension")); assertTrue(bb.z("self_conjugate")); assertFalse(bb.z("hypercharge_inserted"));
        EmbeddingResult sm = ev(op("e8-sm-chain", e())); assertTrue(sm.status().startsWith("EMBEDDING_NOT_DERIVED")); assertEquals(0, sm.i("chiral"));
        ConjugacyResult cj = ev(op("e8-g0-conjugacy", v(4000))); assertTrue(cj.status().startsWith("E8_CARRIER_CLASSIFICATION_PARTIAL")); assertTrue(cj.i("lower_bound") <= cj.i("upper_bound"));
        assertEquals(ExceptionalLieAlgorithms.carrierClassCount(), cj.i("upper_bound"));
        rejects("", () -> run(M.exceptionalLieRepresentation, "carrier-subalgebra", g2, BigInteger.ONE));     // E8 only
    }

    @Test public void equivariantIndexLocalisationEtaAndFoldScope() {                                         // T7856-T7870
        IndexResult fe = ev(DAOModuleFlow.algebra98(M, M.naturals, BigInteger.valueOf(3), "EquivariantIndex(Q).figure-eight-cover", "EquivariantIndex(Q).equivariant-index"));
        assertTrue(fe.status().startsWith("EQUIVARIANT_INDEX_REGULAR_REPRESENTATION")); assertEquals(-3, fe.i("ordinary_index")); assertEquals(-1, fe.i("regular_coefficient")); assertFalse(fe.z("chirality_absence_implied"));
        RationalVector cyc = v(4, 4, 0, 1, 1, 2, 2, 3, 3, 0);
        IndexProblem rot = (IndexProblem) run(M.equivariantIndex, "graph-with-action", v(4, 4, 0, 1, 1, 2, 2, 3, 3, 0, 1, 1, 2, 3, 0), null);
        IndexResult r0 = ev((IndexResult) run(M.equivariantIndex, "equivariant-index", rot, null)); assertEquals(0, r0.i("ordinary_index")); assertTrue(r0.status().startsWith("EQUIVARIANT_INDEX_REGULAR_REPRESENTATION"));
        IndexProblem ref = (IndexProblem) run(M.equivariantIndex, "graph-with-action", v(4, 4, 0, 1, 1, 2, 2, 3, 3, 0, 1, 0, 3, 2, 1), null);
        IndexResult rr = ev((IndexResult) run(M.equivariantIndex, "equivariant-index", ref, null)); assertArrayEquals(new int[]{0, 2}, rr.ints("characters")); assertTrue(rr.z("localisation_verified"));
        IndexProblem plain = (IndexProblem) run(M.equivariantIndex, "graph-geometry", cyc, null); IndexResult di = ev((IndexResult) run(M.equivariantIndex, "dirac-index", plain, null)); assertEquals(0, di.i("index"));
        List<int[]> E = Arrays.asList(new int[]{0, 1}, new int[]{1, 2}, new int[]{2, 3}, new int[]{3, 0}); List<Rational[][]> badLift = new ArrayList<>(); FiniteGroup c2 = FiniteGroup.ofPermutations(4, Collections.singletonList(new int[]{0, 3, 2, 1}), FiniteGroup.MAX_ORDER);
        for (int g = 0; g < c2.order; g++) badLift.add(ExactMatrices.id(8));
        IndexResult bl = ev(EquivariantIndexTheory.equivariantIndex("equivariant-index", IndexProblem.withDeclaredLift("bad lift", "DECLARED_TEST_GEOMETRY", 4, E, c2, "DECLARED", badLift)));
        assertTrue("mutant: bad lift", bl.status().startsWith("INDEX_ACTION_NOT_DEFINED"));
        IndexProblem path = (IndexProblem) run(M.equivariantIndex, "graph-with-boundary", v(3, 2, 0, 1, 1, 2, 1, 0), null); IndexResult eta = ev((IndexResult) run(M.equivariantIndex, "eta-boundary", path, v(1)));
        assertEquals(1, eta.i("bulk_index")); IndexResult nob = ev((IndexResult) run(M.equivariantIndex, "eta-boundary", plain, e())); assertTrue(nob.status().startsWith("BOUNDARY_INDEX_NOT_DEFINED"));
        IndexResult sfi = ev((IndexResult) run(M.equivariantIndex, "spectral-flow-index", BifurcationExamples.symmetricStandard(3), v(-1, 1))); assertEquals(2, sfi.i("spectral_flow"));
        assertTrue(ev(op("fold-index-free-quotient", e())).status().startsWith("INDEX_ACTION_NOT_DEFINED")); assertTrue(ev(op("fold-index-boundary", e())).status().startsWith("BOUNDARY_INDEX_NOT_DEFINED"));
        assertTrue(ev((IndexResult) DAOModuleFlow.typed98Chain(M, vr(r(5, 1), r(-1, 2), r(1, 2), r(1, 2), r(1, 2), Rational.ONE, Rational.ZERO), "fold-kk-reduce", "fold-index-family")).status().startsWith("INDEX_FAMILY_NOT_DEFINED")); // S99 E24: typed carrier; the point lives in the test
        AnomalyResult an = ev(op("sm-anomaly-derived", v(2))); assertTrue(an.status().startsWith("ANOMALY_TRACES_VECTOR_LIKE")); assertFalse(an.z("chirality_derived"));
    }

    @Test public void extensionsOfSixExistingAlgebras() {                                                     // T7732, T7862, T7863
        ExtensionResult t = ev((ExtensionResult) run(M.tannakianReconstruction, "native-descent-scope", e(), null)); assertFalse(t.z("glued"));
        ExtensionResult ml = ev((ExtensionResult) run(M.matrixLie, "carrier-embedding-branching", BigInteger.valueOf(2), null)); assertEquals(2, ml.i("class"));
        ExtensionResult dm = ev((ExtensionResult) run(M.diracModuli, "derived-carrier-constraints", e(), null)); assertEquals(0, dm.i("constraints"));
        ExtensionResult sp = ev((ExtensionResult) run(M.spinAtlases, "post-fold-spin-support", vr(q("5"), r(-1, 2), r(1, 2), r(1, 2), r(1, 2), Rational.ONE, Rational.ZERO), null)); assertEquals(2, sp.i("spin_structures"));
        AnomalyResult ba = ev((AnomalyResult) run(M.localBRST, "derived-mixed-anomaly", BigInteger.valueOf(2), null)); assertTrue(ba.status().startsWith("ANOMALY_TRACES_VECTOR_LIKE"));
        ExtensionResult ks = ev(AlgebraExtensionScopes.kempfScope(71)); assertFalse(ks.z("model_equivalence"));
        assertNotNull(M.operations().get("ReductiveIncidenceInvariant(Q).kempf-certification-scope"));
    }

    @Test public void sst98StrictSplitFixtureAndGate() {                                                      // T7871-T7890
        SST98Result s = strict(); assertTrue(SST98Result.isValid(s)); assertEquals(SST98Result.Mode.STRICT, s.mode); assertEquals(9, s.arrows.size()); assertEquals(0, s.closedCount);
        assertTrue(s.terminal.startsWith("SM_STRUCT_CONDITIONAL_GRAPH_ONLY")); assertTrue(s.commonOrigin.startsWith("COMMON_ORIGIN_NOT_DERIVED")); assertTrue(s.status().contains("AD-97 NOT YET") && s.status().contains("AD-85 pending"));
        assertTrue(s.inputs.pipelineBuilt && s.inputs.sameRun() && s.inputs.hashConsistent() && !s.inputs.containsFixture());
        for (SST98Inputs.Entry en : s.inputs.entries().values()) { assertTrue(en.op, en.result.valid()); EVIDENCE.add(en.result.json()); }
        SST98Result sp = DAOModuleFlow.sst98(M, false, "sst98-split-all"); assertEquals(1, sp.closedCount); assertTrue(sp.closed[1]);   // KK carrier only (SOURCE_CONDITIONAL)
        SST98Result fx = DAOModuleFlow.sst98(M, true, "sst98-fixture-gate"); assertEquals(0, fx.closedCount); assertTrue(fx.terminal.startsWith("FIXTURE_ONLY"));
        rejects("FIXTURE", () -> DAOModuleFlow.sst98(M, true, "sst98-arrow-certificate"));                    // mutant: fixture in STRICT
        rejects("FIXTURE", () -> DAOModuleFlow.sst98(M, true, "sst98-split-all"));                            // mutant: fixture in SPLIT_ALL
        assertTrue(DAOModuleFlow.sst98Gate(M)); assertFalse(Session98Integration.gate(fx));
        Map<String, CertifiedResult> copy = new LinkedHashMap<>(); for (SST98Inputs.Entry en : s.inputs.entries().values()) copy.put(en.op, en.result);
        rejects("manually assembled", () -> Session98Integration.arrows(SST98Inputs.manual("manual", copy), SST98Result.Mode.STRICT));   // mutant: manual inputs
        rejects("stale-run", () -> Session98Integration.arrows(s.inputs.withStaleEntry("e8-sm-chain"), SST98Result.Mode.STRICT));        // mutant: stale run
        rejects("hash-mismatched", () -> Session98Integration.arrows(s.inputs.withSwappedResult("e8-sm-chain", s.inputs.result("a3-finite-map")), SST98Result.Mode.STRICT)); // mutant: swapped hash
    }
}
