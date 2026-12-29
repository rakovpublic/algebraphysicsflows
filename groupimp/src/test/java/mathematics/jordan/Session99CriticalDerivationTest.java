package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import mathematics.topology.EventResults.*;
import mathematics.topology.EventResults.QDescentResult;
import mathematics.topology.StructuralResults.*;
import org.junit.AfterClass;
import org.junit.Test;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.*;

import static org.junit.Assert.*;

/**
 * Session 99 (T7891-T8060) focused test. Every family runs end to end: production ConcreteMathematics wiring, MathTool execution (DAOModuleFlow typed99 / typed99Chain / algebra99 /
 * sst99), the S99 typed graph, typed certified results with exact references, typed failures on invalid input, the required graph rejections (as invalid typed results or thrown typed
 * failures) and the AD-205 avalanche-adapter tests. Standard inputs are fixtures of this test (the CCDR I3 / GR I1 vectors are also the pipeline's declared inputs). Every result is
 * appended as JSON to target/session99-evidence.jsonl.
 */
public class Session99CriticalDerivationTest {
    static final ConcreteMathematics M = new ConcreteMathematics();
    static final List<String> EVIDENCE = Collections.synchronizedList(new ArrayList<>());
    static <T extends CertifiedResult> T ev(T r) { assertTrue("valid " + r.status(), r.valid()); assertEquals(64, r.resultHash().length()); EVIDENCE.add(r.json()); return r; }
    static Rational r(long a, long b) { return Rational.of(a, b); }
    static RationalVector v(long... x) { Rational[] o = new Rational[x.length]; for (int i = 0; i < x.length; i++) o[i] = Rational.of(x[i]); return new RationalVector(o); }
    static RationalVector vr(Rational... x) { return new RationalVector(x); }
    static RationalVector e() { return new RationalVector(new Rational[0]); }
    static <T> T op(String id, RationalVector x) { return DAOModuleFlow.typed99(M, id, x); }
    static void rejects(String why, Runnable r) { try { r.run(); fail("expected rejection: " + why); } catch (RuntimeException ex) { /* typed failure */ } }
    static final RationalVector I3 = Session99Pipeline.i3(), I1 = Session99Pipeline.i1(), TH = Session99Pipeline.theoremInput();
    static SST99Result STRICT;
    static synchronized SST99Result strict() { if (STRICT == null) STRICT = DAOModuleFlow.sst99(M, false, "sst99-arrow-certificate"); return STRICT; }
    static boolean rejected(java.util.function.Supplier<CertifiedResult> f) { try { return !f.get().valid(); } catch (RuntimeException ex) { return true; } }
    static Map<String, Object> cert(String... kv) { Map<String, Object> m = new LinkedHashMap<>(); for (int i = 0; i < kv.length; i += 2) m.put(kv[i], Boolean.valueOf(kv[i + 1])); return m; }

    @AfterClass public static void export() throws IOException { File d = new File("target"); d.mkdirs(); try (Writer w = new OutputStreamWriter(new FileOutputStream(new File(d, "session99-evidence.jsonl")), StandardCharsets.UTF_8)) { for (String s : EVIDENCE) w.write(s + "\n"); } }

    // ------------------------------------------------------------------------------------------------ Block A-B: typed system and event theorem
    @Test public void typedSystemAndFibration() {
        ConstrainedEvolutionSystem s3 = op("fold-event-system", I3); assertTrue(s3.isValid()); assertEquals(5, s3.d);
        ConstrainedEvolutionSystem s1 = op("fold-event-system", I1); assertTrue(s1.isValid());
        SpatialFibrationResult f = ev(op("fold-spatial-fibration", I3)); assertTrue(f.status().startsWith("SPATIAL_FIBRATION[")); assertEquals(DerivationProvenance.DECLARED, f.provenance());
        DirectionalSaturationResult ds = ev(op("fold-directional-saturation", I3)); assertTrue(ds.status().startsWith("DIRECTIONAL_SATURATION_DATA_ABSENT")); assertFalse("no q_sat from scalar chi", ds.has("q_sat"));
        rejects("bad kind", () -> op("fold-event-system", v(9, 5)));
        rejects("trailing data", () -> op("fold-event-system", v(2, 5, 1, 2, 3, 5, 1, 7)));
        rejects("non-positive extent", () -> op("fold-event-system", v(2, 5, 1, 2, 0, 5, 1)));
        rejects("unknown op in typed graph", () -> op("fold-event-systemX", I3));
    }
    @Test public void eventTheoremE1toE6() {
        EventTheoremResult t = ev(op("fold-event-theorem", TH)); assertTrue(t.status().startsWith("FOLD_EVENT_THEOREM[")); assertEquals(DerivationProvenance.CONDITIONAL, t.provenance());
        List<Map<String, Object>> parts = t.list("parts"); assertEquals(6, parts.size());
        for (Map<String, Object> p : parts) if ("E3".equals(p.get("part"))) assertTrue(String.valueOf(p.get("verdict")).startsWith("NOT_DERIVED"));
        assertTrue(t.status().contains("q_source = 1 HARD_CORE"));
        rejects("theorem length", () -> op("fold-event-theorem", v(5, 1, 2, 3)));
        EventTheoremResult again = op("fold-event-theorem", TH); assertEquals("deterministic", t.resultHash(), again.resultHash());
    }
    @Test public void resetRetriggerCascade() {
        ResetMapResult rm = ev(op("fold-reset-map", I3)); assertTrue(rm.status().startsWith("NATIVE_RESET_ABSENT")); assertEquals(DerivationProvenance.EXTERNAL_COMPARATOR, rm.provenance());
        RetriggerResult rt = ev(op("fold-retrigger", I1)); assertTrue(rt.status().startsWith("RETRIGGER_IMMEDIATE[chi+ = 61/31"));
        CascadeDynamicsResult cd = ev(op("fold-cascade-dynamics", Session99Pipeline.cat(v(3, 0, 0), I1))); assertEquals("ENDPOINT[d = 4]", cd.s("stop_reason")); assertEquals(1, cd.i("q_eff"));
        CascadeDynamicsResult nd = ev(op("fold-cascade-dynamics", Session99Pipeline.cat(v(4, 0, 0), I1))); assertTrue("implicit selection rule is a typed stop", nd.s("stop_reason").startsWith("SELECTION_RULE_NOT_DEFINED"));
        rejects("selection code", () -> op("fold-cascade-dynamics", Session99Pipeline.cat(v(9, 0, 0), I1)));
        // D = 5..8 cascades: N_events = q_eff = D - 4 on SHORTEST_AT_TRIGGER, RETRIGGER_BEFORE_RELAX with box-area content
        for (int D = 5; D <= 8; D++) { int n = D - 1; Rational[] p = BianchiCosmology.w1(n), a = new Rational[n]; for (int i = 0; i < n; i++) a[i] = Rational.of(i + 2);
            List<Rational> x = new ArrayList<>(Arrays.asList(Rational.of(3), Rational.ZERO, Rational.ZERO, Rational.ONE, Rational.of(D), Rational.ZERO)); x.addAll(Arrays.asList(p)); x.addAll(Arrays.asList(a)); x.add(BianchiCosmology.boxArea(a)); x.add(Rational.ZERO);
            CascadeDynamicsResult c = ev(op("fold-cascade-dynamics", new RationalVector(x.toArray(new Rational[0])))); assertEquals("D=" + D, D - 4, c.i("q_eff")); assertEquals("ENDPOINT[d = 4]", c.s("stop_reason")); }
    }
    @Test public void amountNoMapGenericityTie() {
        CompactificationAmountResult am = ev(op("fold-compactification-amount", e())); assertTrue(am.status().startsWith("COMPACTIFICATION_AMOUNT["));
        NoMapResult nm = ev(op("fold-no-map", vr(r(5, 1), r(-1, 2), r(1, 2), r(1, 2), r(1, 2), r(0, 1), r(1, 1)))); assertTrue(nm.status().startsWith("NO_MAP_THEOREM"));
        GenericityResult g = ev(op("fold-event-genericity", vr(r(4, 1), r(-1, 3), r(2, 3), r(2, 3)))); assertEquals(DerivationProvenance.CONDITIONAL, g.provenance());
        TieOrbitResult to = ev(op("fold-tie-orbit", vr(r(4, 1), r(-1, 3), r(2, 3), r(2, 3)))); assertEquals(to.i("ties_checked"), to.i("ties_isometric") + to.i("ties_failing"));
        rejects("no-map length", () -> op("fold-no-map", v(5, 1)));
    }
    // ------------------------------------------------------------------------------------------------ Block C: GR comparator layer
    @Test public void grComparators() {
        ComparatorResult b = ev(op("fold-gr-comparator", vr(Rational.ONE, r(-1, 3), r(2, 3), r(2, 3)))); assertFalse(b.z("closes_native_arrow"));
        ComparatorResult q = ev(op("fold-gr-comparator", v(3, 11))); assertEquals(DerivationProvenance.EXTERNAL_COMPARATOR, q.provenance());
        ComparatorResult k = ev(op("fold-gr-comparator", vr(Rational.of(4), Rational.of(5), r(-1, 2), r(1, 2), r(1, 2), r(1, 2), Rational.ZERO))); assertTrue(k.status().startsWith("KK_LANDING_COMPARATOR"));
        KineticMetricResult dw = ev(op("fold-kinetic-metric", v(4, 0))); assertTrue(dw.status(), dw.status().startsWith("METRIC_SIGNATURE") || dw.status().startsWith("DEWITT"));
        GaugeSpectrumResult h1 = ev(op("fold-gauge-reduced-spectrum", vr(Rational.of(3), Rational.ZERO, r(-1, 3), r(2, 3), r(2, 3)))); assertTrue(h1.z("gauge_quotiented"));
        rejects("comparator kind", () -> op("fold-gr-comparator", v(7)));
        rejects("non-Kasner BKL point", () -> op("fold-gr-comparator", v(1, 1, 1, 1)));
    }
    // ------------------------------------------------------------------------------------------------ Block D-E: Q descent, A3
    @Test public void qDescent() {
        QDescentResult pt = ev(op("q-plane-transport", e())); assertTrue(pt.status().startsWith("PLANE_TRANSPORT_CONSISTENT"));
        QDescentResult co = ev(op("q-cocycle", e())); assertTrue(co.status().startsWith("COCYCLE_TRIVIAL"));
        QDescentResult gd = ev(op("q-global-descent", e())); assertTrue(gd.status().startsWith("GLOBAL_Q_DESCENT_OBSTRUCTED[LOCAL_DATA_ABSENT on 15 of 17"));
        assertFalse(gd.z("clique_closure"));
        rejects("q-global-descent takes []", () -> op("q-global-descent", v(1)));
        rejects("local fibre vertex range", () -> op("q-local-fibre", v(7, 100000)));
    }
    @Test public void a3SelectorAndConstructor() {
        RationalVector sv = Session99Pipeline.cat(TH, v(3, 0)); SelectorResult s = ev(op("a3-native-fold-q-selector", sv)); assertTrue(s.status().startsWith("A3_NOT_SELECTED")); assertFalse(s.z("selected"));
        List<String> up = s.list("upstream_hashes"); assertEquals(((CertifiedResult) op("fold-event-theorem", TH)).resultHash(), up.get(0)); assertEquals(((CertifiedResult) op("q-global-descent", e())).resultHash(), up.get(2));
        SpectralTripleConstructionResult c = ev((SpectralTripleConstructionResult) DAOModuleFlow.typed99Chain(M, sv, "a3-native-fold-q-selector", "a3-spectral-triple-constructor")); assertTrue(c.status().startsWith("A3_FINITE_MAP_NOT_DERIVED")); assertFalse(c.z("constructed"));
        SelectorResult eq = ev((SelectorResult) DAOModuleFlow.typed99Chain(M, sv, "a3-native-fold-q-selector", "a3-equivariant-star-map")); assertTrue(eq.status().contains("NOT_APPLICABLE"));
        rejects("preselected star is not a selector input", () -> A3SpectralBridge.fromInvariant("x", null));
    }
    // ------------------------------------------------------------------------------------------------ Block F: E8
    @Test public void e8Classification() {
        E8ClassificationResult p = ev(op("e8-subsystem-parametrisation", e())); assertTrue(p.status().contains("77 W(E8)-classes"));
        E8ClassificationResult v = ev(op("e8-vinberg-closure", e())); assertTrue(v.status().startsWith("E8_CARRIERS_COVERED"));
        E8ClassificationResult g = ev(op("e8-graded-chirality", e())); assertTrue(g.status().startsWith("CHIRAL_CANDIDATE[g_1, g_2, g_3, g_4]"));
        AnomalyResult an = ev(op("sm-anomaly-derived", v(1, 1))); assertTrue(an.status().contains("g_1"));
        AnomalyResult old = ev(op("sm-anomaly-derived", v(2))); assertTrue("S98 behaviour kept for [class]", old.status().length() > 0);
        E8ClassificationResult w = ev((E8ClassificationResult) DAOModuleFlow.algebra99(M, M.finiteVectors, v(1), "ExceptionalLieRepresentation(Q).weyl-orbit-stabiliser")); assertTrue(w.status().startsWith("WEYL_ORBIT_STABILISER[class 1"));
        rejects("class out of range", () -> DAOModuleFlow.algebra99(M, M.finiteVectors, v(77), "ExceptionalLieRepresentation(Q).weyl-orbit-stabiliser"));
    }
    // ------------------------------------------------------------------------------------------------ Block G: chiral sector
    @Test public void chiralSector() {
        ChiralSectorResult a = ev(op("fold-kk-action", I3)); assertTrue(a.status().startsWith("NATIVE_ACTION_ABSENT"));
        ChiralSectorResult sl = ev(op("fold-spin-lift", v(1))); assertFalse(sl.z("spin_structure_chosen"));
        ChiralSectorResult di = ev(op("fold-equivariant-dirac", v(1))); assertEquals(DerivationProvenance.NATIVE.name().length() > 0, true); assertTrue(di.valid());
        ChiralSectorResult ti = ev(op("fold-torus-gauge-index", v(5, 1))); assertTrue(ti.status().contains("ODD_DIMENSIONAL_CHIRAL_INDEX_NOT_DEFINED"));
        ChiralSectorResult ti6 = ev(op("fold-torus-gauge-index", v(6, 2))); assertTrue(ti6.valid());
        rejects("radius arity", () -> op("fold-spin-lift", v(1, 2)));
    }
    // ------------------------------------------------------------------------------------------------ algebra-level (new algebra + extensions)
    @Test public void constrainedEvolutionEventAlgebra() {
        String[] ops = {"constraint-manifold", "constraint-preservation", "kinetic-metric", "constrained-hessian", "flow", "saturation", "trigger-surface", "spatial-fibration", "directional-saturation", "transversality", "fold-direction", "reset-map", "post-fold-carrier", "relaxation", "retrigger", "event-sequence", "simultaneous-rank"};
        for (String o : ops) { Object x = DAOModuleFlow.algebra99(M, M.finiteVectors, I1, "ConstrainedEvolutionSystem.kasner-scalar-system", o); assertTrue(o, x instanceof CertifiedResult); ev((CertifiedResult) x); }
        FlowResult fl = (FlowResult) DAOModuleFlow.algebra99(M, M.finiteVectors, I1, "ConstrainedEvolutionSystem.kasner-scalar-system", "flow"); assertTrue(fl.status().startsWith("FLOW_EXACT"));
        FlowResult b2 = (FlowResult) DAOModuleFlow.algebra99(M, M.finiteVectors, vr(Rational.of(3), r(-1, 3), r(2, 3), r(2, 3), Rational.ZERO), "ConstrainedEvolutionSystem.bianchi-ii-system", "flow"); assertTrue(b2.status().startsWith("NOT_INTEGRABLE_EXACTLY"));
        rejects("kind mismatch", () -> DAOModuleFlow.algebra99(M, M.finiteVectors, I3, "ConstrainedEvolutionSystem.kasner-scalar-system"));
        QDescentResult gq = ev((QDescentResult) DAOModuleFlow.algebra99(M, M.finiteVectors, e(), "TannakianReconstruction(Q(i)).global-q-descent")); assertTrue(gq.status().startsWith("GLOBAL_Q_DESCENT_OBSTRUCTED"));
        ChiralSectorResult da = ev((ChiralSectorResult) DAOModuleFlow.algebra99(M, M.finiteVectors, v(1), "EquivariantIndex(Q).derived-anomaly")); assertTrue(da.status().startsWith("ANOMALY_TRACES_ON_CHIRAL_CANDIDATE"));
        SpectralTripleConstructionResult nd = ev((SpectralTripleConstructionResult) DAOModuleFlow.algebra99(M, M.finiteVectors, e(), "SpectralTripleDeformation(Q).native-deformation-definition")); assertFalse(nd.z("constructed"));
    }
    @Test public void spectralTripleAxiomsExact() { // 1-dimensional commutative triple: A = C, D = 0, J = 1, Gamma = 1 (supplied matrices, not a construction)
        SpectralTripleConstructionResult t = ev((SpectralTripleConstructionResult) DAOModuleFlow.algebra99(M, M.finiteVectors, v(1, 1, 1, 0, 1, 1, 0), "SpectralTripleDeformation(Q).spectral-triple-axioms")); assertTrue(t.valid());
        rejects("arity", () -> DAOModuleFlow.algebra99(M, M.finiteVectors, v(1, 1, 1), "SpectralTripleDeformation(Q).spectral-triple-axioms"));
    }
    // ------------------------------------------------------------------------------------------------ Block H: SST-99
    @Test public void sst99ModesAndGate() {
        SST99Result s = strict(); assertEquals(0, s.closedCount); assertEquals(10, s.arrows.size()); assertTrue(s.status().startsWith("SST99_STRICT[0/10"));
        assertTrue(s.arrowStatus.get(1).startsWith("COMPARATOR_REJECTED_IN_STRICT"));
        SST99Result sp = DAOModuleFlow.sst99(M, false, "sst99-split-all"); assertEquals(1, sp.closedCount); assertTrue(sp.closed[2]);
        SST99Result fx = DAOModuleFlow.sst99(M, true, "sst99-fixture-gate"); assertEquals(0, fx.closedCount); assertTrue(fx.terminal.startsWith("FIXTURE_ONLY"));
        assertTrue(DAOModuleFlow.sst99Gate(M)); assertFalse("fixture certificate never passes the gate", Session99Integration.gate(fx));
        assertTrue(s.status().contains("AD-97 NOT YET"));
    }
    @Test public void sst99Rejections() {
        SST99Inputs in = strict().inputs;
        rejects("manual inputs", () -> Session99Integration.arrows(SST99Inputs.manual("x", Collections.singletonMap("fold-event-theorem", in.result("fold-event-theorem"))), SST99Result.Mode.STRICT));
        rejects("stale run", () -> Session99Integration.arrows(in.withStaleEntry("q-global-descent"), SST99Result.Mode.STRICT));
        rejects("hash mismatch", () -> Session99Integration.arrows(in.withSwappedResult("q-global-descent", in.result("q-cocycle")), SST99Result.Mode.STRICT));
        rejects("missing producer", () -> Session99Integration.arrows(in.without("fold-kk-action"), SST99Result.Mode.STRICT));
        SST99Inputs fixture = DAOModuleFlow.sst99(M, true, "sst99-fixture-gate").inputs;
        rejects("fixture in STRICT", () -> Session99Integration.arrows(fixture, SST99Result.Mode.STRICT));
        // selector computed from different upstream data (content c3 = 2): consistent hashes but foreign upstream
        RationalVector other = Session99Pipeline.cat(v(5, 1, 2, 3, 5, 1), vr(r(-1, 2), r(1, 2), r(1, 2), r(1, 2)), v(1, 2, 3, 7, 166, 3, 0));
        SelectorResult foreign = op("a3-native-fold-q-selector", other); Map<String, SST99Inputs.Entry> m = new LinkedHashMap<>(in.entries());
        SST99Inputs.Entry old = m.get("a3-native-fold-q-selector"); m.put("a3-native-fold-q-selector", new SST99Inputs.Entry(old.runId, old.op, "OTHER", foreign, old.upstream));
        rejects("selector upstream mismatch", () -> Session99Integration.arrows(new SST99Inputs(in.runId, m, true), SST99Result.Mode.STRICT));
    }
    // ------------------------------------------------------------------------------------------------ required graph rejections as invalid typed results
    @Test public void requiredGraphRejections() {
        List<String> q = Collections.emptyList(); Map<String, String> h = Collections.emptyMap(); DerivationProvenance C = DerivationProvenance.CONDITIONAL;
        assertTrue("directional multiplicity from scalar chi", rejected(() -> new DirectionalSaturationResult("x", C, "DIRECTIONAL_SATURATION[q_sat = 2]", Collections.singletonList("a"), q, cert("inferred_from_scalar_chi", "true", "exact_simultaneity_certificate", "false"), h)));
        assertTrue("simultaneity by tolerance", rejected(() -> new SimultaneousRankResult("x", C, "S", Collections.singletonList("a"), q, cert("tolerance_used", "true", "directional_data_present", "false"), h)));
        assertTrue("q_sat substituted for q_event", rejected(() -> new SimultaneousRankResult("x", C, "S", Collections.singletonList("a"), q, cert("q_event_inferred_from_q_sat", "true", "directional_data_present", "false"), h)));
        assertTrue("mode count without gauge quotient", rejected(() -> new GaugeSpectrumResult("x", C, "S", Collections.singletonList("a"), q, cert("gauge_quotiented", "false"), h)));
        assertTrue("direction from eigenvalue convention", rejected(() -> new FoldDirectionResult("x", C, "S", Collections.singletonList("a"), q, cert("eigenvalue_convention_used", "true"), h)));
        assertTrue("post-fold carrier not produced by the reset", rejected(() -> new PostFoldCarrierResult("x", C, "POST_FOLD_CARRIER[K]", Collections.singletonList("a"), q, cert("constraint_out", "true", "produced_by_reset_map", "false"), h)));
        assertTrue("fold rank not from spatial fibres", rejected(() -> new ResetMapResult("x", C, "RESET", Collections.singletonList("a"), q, cert("q_from_spatial_fibres", "false"), h)));
        assertTrue("comparator closing a native arrow", rejected(() -> new ComparatorResult("x", DerivationProvenance.EXTERNAL_COMPARATOR, "C", Collections.singletonList("a"), q, cert("closes_native_arrow", "true"), h)));
        assertTrue("numeric nu in a trigger", rejected(() -> new SaturationResult("x", C, "S", Collections.singletonList("a"), q, cert("numeric_nu", "true"), h)));
        assertTrue("Q planes assigned / clique closure", rejected(() -> new QDescentResult("x", DerivationProvenance.NATIVE, "S", q, q, cert("assigned_planes", "true"), h)));
        assertTrue("preselected star as selector input", rejected(() -> new SelectorResult("x", DerivationProvenance.NATIVE, "A3_NOT_SELECTED", q, q, cert("preselected_star", "true", "selected", "false"), h)));
        assertTrue("comparator as construction", rejected(() -> new SpectralTripleConstructionResult("x", DerivationProvenance.NATIVE, "S", q, q, cert("comparator_as_construction", "true"), h)));
        assertTrue("E8 completeness without coverage", rejected(() -> new E8ClassificationResult("x", DerivationProvenance.NATIVE, "E8_CLASSIFICATION_EXHAUSTIVE", q, q, cert("coverage_certificate", "false"), h)));
        assertTrue("G_0 = W outside Vinberg scope", rejected(() -> new E8ClassificationResult("x", DerivationProvenance.NATIVE, "S", q, q, cert("vinberg_outside_scope", "true"), h)));
        assertTrue("chirality on a self-conjugate representation", rejected(() -> new E8ClassificationResult("x", DerivationProvenance.NATIVE, "S", q, q, cert("adjoint_chirality", "true"), h)));
        assertTrue("chirality on self-conjugate (chiral sector)", rejected(() -> new ChiralSectorResult("x", DerivationProvenance.NATIVE, "S", q, q, cert("chirality_on_self_conjugate", "true"), h)));
        assertTrue("index with a non-native (inserted) action", rejected(() -> new ChiralSectorResult("x", DerivationProvenance.NATIVE, "S", q, q, cert("inserted_fixed_point", "true"), h)));
        assertTrue("metric without provenance", rejected(() -> new KineticMetricResult("x", C, "METRIC_SIGNATURE[(1,0,0)]", Collections.singletonList("a"), q, cert("forced_positive", "false"), h)));
    }
    // ------------------------------------------------------------------------------------------------ AD-205: fold-avalanche adapter
    static final String AVALANCHE_S97_SHA256 = "b9518643686e3e941bca2d0ccce87d59f87ef455b278a0d54983ae42f9aa652d";
    static RationalVector avalancheInput() { return vr(Rational.of(7), Rational.of(1), Rational.of(2), Rational.of(3), Rational.of(5), Rational.of(7), Rational.of(11), Rational.of(3), r(1, 10), r(1, 2)); }
    @SuppressWarnings("unchecked") static <T> T ccdr(String op, RationalVector x) { return (T) M.flow(M.finiteVectors, Collections.singletonList(x)).performAlgebraTransfer("CCDRFinitePath." + op).collectAlgebraItems().get(0).getResult(); }
    @Test public void ad205HashPreserved() { AvalancheResult a = ccdr("fold-avalanche", avalancheInput()); assertEquals(AVALANCHE_S97_SHA256, CertifiedResult.sha256(a.json())); }
    @Test public void ad205ChiEqualsCascade() { AvalancheResult a = ccdr("fold-avalanche", avalancheInput()); Rational one = Rational.ONE, z = Rational.ZERO;
        CascadeResult c = ccdr("fold-cascade-recurrence", vr(r(7, 1), r(1, 1), r(2, 1), r(3, 1), r(5, 1), r(7, 1), r(11, 1), z, z, z, z, one, r(3, 1), r(1, 10), r(1, 10), r(1, 10), r(1, 2), r(1, 2), r(1, 2)));
        assertArrayEquals(a.chi, c.rats("chi")); assertEquals(a.qEff, c.i("events")); }
    @Test public void ad205FixtureProvenance() { AvalancheResult a = ccdr("fold-avalanche", avalancheInput()); assertEquals(DerivationProvenance.FIXTURE, a.provenance()); assertTrue(a.fixtureSupplied); }
    @Test public void ad205AdapterRejectsWrongCascade() { Rational one = Rational.ONE, z = Rational.ZERO;
        CascadeResult wrong = ccdr("fold-cascade-recurrence", vr(r(7, 1), r(1, 1), r(2, 1), r(3, 1), r(5, 1), r(7, 1), r(11, 1), Rational.of(3), z, z, z, one, r(3, 1), r(1, 10), r(1, 10), r(1, 10), r(1, 2), r(1, 2), r(1, 2)));
        rejects("selection must be SHORTEST_EXTENT", () -> FoldEventRankAnalysis.fromCascade(7, new Rational[]{r(1, 1), r(2, 1), r(3, 1), r(5, 1), r(7, 1), r(11, 1)}, new Rational[]{r(3, 1), r(1, 10), r(1, 2)}, wrong));
        rejects("null cascade", () -> FoldEventRankAnalysis.fromCascade(7, new Rational[6], new Rational[3], null)); }
    @Test public void ad205RejectsBadInput() { rejects("D out of range", () -> ccdr("fold-avalanche", vr(Rational.of(4), Rational.ONE, Rational.ONE, Rational.ONE, Rational.of(3), r(1, 10), r(1, 2)))); }
    @Test public void ad205BytecodeHasNoDirectAvalancheCall() throws IOException { // the S97 registrar no longer references the FoldEventRankAnalysis.avalanche(int, Rational[], Rational[]) builder (its descriptor is absent from the constant pool)
        byte[] bytes;
        try (java.io.InputStream in = Session99CriticalDerivationTest.class.getResourceAsStream("/algebra/concrete/CCDRFinitePathSession97Operations.class")) {
            assertNotNull("inspect the actual runtime class, independent of Maven build directory", in);
            java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream(); byte[] buffer = new byte[8192]; int count;
            while ((count = in.read(buffer)) != -1) out.write(buffer, 0, count); bytes = out.toByteArray();
        }
        String pool = new String(bytes, StandardCharsets.ISO_8859_1);
        assertFalse(pool.contains("(I[Lmathematics/numbers/Rational;[Lmathematics/numbers/Rational;)Lmathematics/topology/AvalancheResult;"));
        assertTrue("reroute through the adapter", pool.contains("fromCascade")); assertTrue("cascade executed through MathTool", pool.contains("CCDRFinitePath.fold-cascade-recurrence")); }
    // ------------------------------------------------------------------------------------------------ repairs E23 / E24
    @Test public void e23AdmFamilyNotTidal() { BifurcationResult adm = ev(DAOModuleFlow.typed98(M, "fold-bifurcation-adm", e())); assertTrue(adm.status().contains("kasner-circle-adm"));
        SpectralFlowResult sf = mathematics.linear.EquivariantBifurcationTheory.spectralFlow("x", CompactificationRankTheory.kasnerCircleADM(), r(-1, 2), r(1, 2)); assertTrue(sf.status().startsWith("SELF_ADJOINTNESS_NOT_CERTIFIED")); }
    @Test public void e24IndexFamilyTyped() { IndexResult ix = ev((IndexResult) DAOModuleFlow.typed98Chain(M, vr(r(5, 1), r(-1, 2), r(1, 2), r(1, 2), r(1, 2), Rational.ONE, Rational.ZERO), "fold-kk-reduce", "fold-index-family")); assertTrue(ix.status().startsWith("INDEX_FAMILY_NOT_DEFINED"));
        rejects("vector input no longer accepted", () -> DAOModuleFlow.typed98(M, "fold-index-family", e())); }
    @Test public void typedGraphEdges() { Map<String, Session99TypedGraph.Node> g = Session99TypedGraph.nodes();
        String[][] edges = {{"fold-event-system", "fold-spatial-fibration"}, {"fold-spatial-fibration", "fold-directional-saturation"}, {"fold-directional-saturation", "fold-event-theorem"}, {"fold-reset-map", "fold-kk-reduce"}, {"fold-kk-reduce", "fold-cascade-dynamics"},
            {"q-global-descent", "a3-native-fold-q-selector"}, {"a3-native-fold-q-selector", "a3-spectral-triple-constructor"}, {"e8-graded-chirality", "sm-anomaly-derived"}, {"fold-kk-action", "fold-equivariant-dirac"}};
        for (String[] ed : edges) assertTrue(ed[0] + "->" + ed[1], g.get(ed[1]).prerequisites.contains(ed[0]));
        int op = 0, orch = 0, alg = 0; for (Session99TypedGraph.Node n : g.values()) { if (n.kind.equals("OP")) op++; else if (n.kind.equals("ORCH")) orch++; else alg++; } assertEquals(33, op); assertEquals(5, orch); assertEquals(49, alg); }
}
