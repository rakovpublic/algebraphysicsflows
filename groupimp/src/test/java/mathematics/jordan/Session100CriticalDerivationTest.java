package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import mathematics.topology.S100Results.*;
import mathematics.topology.EventResults.ConstraintPreservationResult;
import org.junit.AfterClass;
import org.junit.Test;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

import static org.junit.Assert.*;

/**
 * Session 100 (T8061-T8230) focused test. Every family runs end to end through production ConcreteMathematics wiring and MathTool execution (DAOModuleFlow typed100 / typed100Chain /
 * algebra100 / sst100), the S100 typed graph, typed certified results with exact references, typed failures on invalid input, the required graph rejections (invalid typed results or
 * thrown typed failures) and the AD-205 hash. Every certified result is appended as JSON to target/session100-evidence.jsonl.
 */
public class Session100CriticalDerivationTest {
    static final ConcreteMathematics M = new ConcreteMathematics();
    static final List<String> EVIDENCE = Collections.synchronizedList(new ArrayList<>());
    static <T extends CertifiedResult> T ev(T r) { assertTrue("valid " + r.status(), r.valid()); assertEquals(64, r.resultHash().length()); EVIDENCE.add(r.json()); return r; }
    static Rational r(long a, long b) { return Rational.of(a, b); }
    static RationalVector v(long... x) { Rational[] o = new Rational[x.length]; for (int i = 0; i < x.length; i++) o[i] = Rational.of(x[i]); return new RationalVector(o); }
    static RationalVector vr(Rational... x) { return new RationalVector(x); }
    static RationalVector e() { return new RationalVector(new Rational[0]); }
    static <T> T op(String id, RationalVector x) { return DAOModuleFlow.typed100(M, id, x); }
    @SuppressWarnings("unchecked") static <T> T alg(RationalVector x, String... t) { return (T) DAOModuleFlow.algebra100(M, M.finiteVectors, x, t); }
    static void rejects(String why, Runnable r) { try { r.run(); fail("expected rejection: " + why); } catch (RuntimeException ex) { /* typed failure */ } }
    static boolean rejected(java.util.function.Supplier<CertifiedResult> f) { try { return !f.get().valid(); } catch (RuntimeException ex) { return true; } }
    static Map<String, Object> cert(Object... kv) { Map<String, Object> m = new LinkedHashMap<>(); for (int i = 0; i < kv.length; i += 2) m.put((String) kv[i], kv[i + 1]); return m; }
    static final RationalVector MODEL = Session100Pipeline.model(), BOX = Session100Pipeline.box(), BURST = Session100Pipeline.burstBox(), CUBE3 = v(4, 0, 1, 1, 1, 3, 0);
    static SST100Result STRICT;
    static synchronized SST100Result strict() { if (STRICT == null) STRICT = DAOModuleFlow.sst100(M, false, "sst100-arrow-certificate"); return STRICT; }

    @AfterClass public static void export() throws IOException { File d = new File("target"); d.mkdirs(); try (Writer w = new OutputStreamWriter(new FileOutputStream(new File(d, "session100-evidence.jsonl")), StandardCharsets.UTF_8)) { for (String s : EVIDENCE) w.write(s + "\n"); } }

    // ------------------------------------------------------------------------------------------------ Block B: occupancy tensor and selection (OT1-OT4, SF1)
    @Test public void occupancyTensorAndSelection() {
        S100Results.OccupancyTensorResult u = ev(op("fold-occupancy-tensor-v2", MODEL)); assertTrue(u.status().contains("tr U = S_total = 30")); assertFalse("no q_sat", u.has("q_sat"));
        SelectionSubspaceResult s = ev(op("fold-selection-subspace", MODEL)); assertEquals(1, s.i("q_sel")); assertEquals("10/13", s.s("lambda_min")); assertTrue(s.z("metric_sharp_used"));
        SelectionSubspaceResult c = ev(op("fold-selection-subspace", CUBE3)); assertEquals(3, c.i("q_sel")); assertEquals("1/4", c.s("lambda_min")); assertEquals(3, c.i("e_min_dimension"));
        S100Results.OccupancyTensorResult u3 = ev(op("fold-occupancy-tensor-v2", CUBE3)); assertTrue(u3.status().contains("tr U = S_total = 3"));
        SourceFrameSelectionResult f = ev(op("fold-source-frame-selection", Session100Pipeline.cat(MODEL, v(0)))); assertTrue(f.status().startsWith("SOURCE_FRAME_DATA_ABSENT")); assertFalse(f.has("q_frame"));
        SelectionCodimensionResult cd = ev(op("fold-selection-codimension", v(2, 6))); assertEquals(DerivationProvenance.DERIVED, cd.provenance()); assertFalse(cd.z("first_hit_transversality_certified"));
        HardCoreTestResult hc = ev(op("fold-hard-core-test", MODEL)); assertEquals(DerivationProvenance.HARD_CORE, hc.provenance()); assertEquals(1, hc.i("q_source")); assertFalse(hc.z("hard_core_derived"));
        CompactificationAmountTable am = ev(op("fold-compactification-amount-v2", v(5, 11, 4))); assertFalse(am.z("hardcoded_D_minus_4")); assertTrue(am.status().contains("native q_eff NOT_COMPUTABLE"));
        rejects("zero extent", () -> op("fold-occupancy-tensor-v2", v(4, 0, 1, 0, 3, 5, 0)));
        rejects("trailing data", () -> op("fold-selection-subspace", Session100Pipeline.cat(MODEL, v(9))));
        rejects("SOURCE_FAITHFUL kernel has no computable U", () -> ev(op("fold-selection-subspace", v(4, 1, 1, 2, 3, 5, 0))).i("q_sel"));
    }
    @Test public void selectionRulesSF1() {
        SelectionRuleComparison a = ev(op("fold-selection-rules", Session100Pipeline.cat(v(0), MODEL))); assertTrue(a.status().startsWith("SELECTION_RULES_AGREE")); assertFalse(a.z("bridge_silently_resolved"));
        SelectionRuleComparison g = ev(op("fold-selection-rules", v(1, 3, 3))); assertTrue(g.status().startsWith("SELECTION_RULES_DISTINCT")); assertFalse(g.z("all_rules_agree"));
        rejects("mode", () -> op("fold-selection-rules", v(2, 3, 3)));
    }
    // ------------------------------------------------------------------------------------------------ Block B/C: metric reset (NR1), first hit
    @Test public void metricResetBothCompletions() {
        MetricResetResult s = ev(op("fold-metric-reset", Session100Pipeline.cat(CUBE3, v(0)))); assertEquals(1, s.i("q_metric")); assertEquals(DerivationProvenance.SOURCE_CONDITIONAL, s.provenance());
        MetricResetResult p = ev(op("fold-metric-reset", Session100Pipeline.cat(CUBE3, v(1)))); assertEquals(3, p.i("q_metric")); assertTrue(p.status().contains("NOT_COMPUTABLE (AD-214)"));
        assertTrue("neither adopted (AD-220)", s.assumptions().get(0).contains("not adopted") && p.assumptions().get(0).contains("not adopted"));
        assertTrue(s.s("q_event_native").startsWith("NOT_COMPUTABLE"));
        rejects("completion code", () -> op("fold-metric-reset", Session100Pipeline.cat(CUBE3, v(2))));
    }
    @Test public void rankOneMetricDoesNotChooseAQuotientOrientation() {
        MetricResetResult cut = ev(op("fold-metric-reset", Session100Pipeline.cat(v(3,0,1,2,3,0), v(0))));
        Rational z = Rational.ZERO, u = Rational.ONE;
        RationalMatrix lifts = new RationalMatrix(new Rational[][]{{z,z},{u,z},{z,u}});
        RationalMatrix sheared = new RationalMatrix(new Rational[][]{{r(3,2),r(-5,3)},{u,z},{z,u}});
        RationalMatrix reversed = new RationalMatrix(new Rational[][]{{z,z},{z,u},{u,z}});
        String before = cut.json();
        assertEquals(1, cut.declaredQuotientOrientationSign(v(1,0,0), lifts, 1));
        assertEquals(-1, cut.declaredQuotientOrientationSign(v(-2,0,0), lifts, 1));
        assertEquals(-1, cut.declaredQuotientOrientationSign(v(1,0,0), lifts, -1));
        assertEquals(1, cut.declaredQuotientOrientationSign(v(2,0,0), sheared, 1));
        assertEquals(-1, cut.declaredQuotientOrientationSign(v(1,0,0), reversed, 1));
        rejects("foreign normal", () -> cut.declaredQuotientOrientationSign(v(0,1,0), lifts, 1));
        rejects("zero normal", () -> cut.declaredQuotientOrientationSign(v(0,0,0), lifts, 1));
        rejects("invalid ambient sign", () -> cut.declaredQuotientOrientationSign(v(1,0,0), lifts, 0));
        RationalMatrix dependent = new RationalMatrix(new Rational[][]{{u,z},{z,u},{z,z}});
        rejects("dependent quotient lifts", () -> cut.declaredQuotientOrientationSign(v(1,0,0), dependent, 1));
        MetricResetResult higher = ev(op("fold-metric-reset", Session100Pipeline.cat(CUBE3, v(1))));
        rejects("higher-rank cut", () -> higher.declaredQuotientOrientationSign(v(1,0,0), lifts, 1));
        assertEquals(before, cut.json());
        assertTrue(cut.s("q_event_native").startsWith("NOT_COMPUTABLE"));
    }
    @Test public void firstHitAndTrigger() {
        FirstHitResult t = ev(op("fold-trigger-reached", Session99Pipeline.i3())); assertTrue(t.status().startsWith("VECTOR_FIELD_ABSENT")); assertFalse(t.has("first_hit"));
        FirstHitResult f = ev(op("fold-first-hit", Session100Pipeline.i1off())); assertTrue(f.status().startsWith("FIRST_HIT_BACKWARD_ONLY")); assertEquals(DerivationProvenance.FIXTURE, f.provenance());
        FirstHitResult b = ev(op("fold-first-hit", Session99Pipeline.i1())); assertTrue(b.status().startsWith("BY_CONSTRUCTION")); assertTrue(b.z("initial_on_sigma"));
    }
    // ------------------------------------------------------------------------------------------------ Block C: cascade CD1-CD4
    @Test public void capacityTimingBurst() {
        ProductRegionResult pr = ev(op("fold-product-region", Session100Pipeline.cat(BOX, v(0)))); assertTrue(pr.status().contains("A_pre = 122 = 1 * 62 + 2 * 30")); assertTrue(pr.status().contains("phi = 30/61"));
        CapacityRatioResult cr = ev(op("cascade-capacity-ratio", Session100Pipeline.cat(BOX, v(0, 0)))); assertTrue(cr.status().contains("31/61")); assertFalse(cr.z("f_numeric_production"));
        CapacityRatioResult c0 = ev(op("cascade-capacity-ratio", Session100Pipeline.cat(BOX, v(0, 1)))); assertTrue(c0.status().contains("chi+ = 61/31 (f = 0 NO_TRANSFER)"));
        rejects("numeric content-transfer fraction (Rule 187)", () -> op("cascade-capacity-ratio", Session100Pipeline.cat(BOX, v(0, 5))));
        TimingBranchResult tb = ev(op("cascade-timing-branch", Session100Pipeline.cat(BOX, v(0)))); assertEquals(3, tb.list("branches").size()); assertFalse(tb.z("fixture_decides_timing"));
        BurstResult b0 = ev(op("cascade-burst", Session100Pipeline.cat(BURST, v(4, 0)))); assertTrue(b0.status().startsWith("BURST_NOT_ESTABLISHED"));
        BurstResult b1 = ev(op("cascade-burst", Session100Pipeline.cat(BURST, v(4, 1)))); assertEquals(0, b1.i("q_burst")); assertEquals(4, b1.i("candidate_word_length")); assertFalse(b1.z("queue_semantics_complete")); assertFalse(b1.z("stored_as_event_rank"));
        BurstResult tie = ev(op("cascade-burst", v(4, 1, 1, 2, 3, 3, 1))); assertTrue(tie.status().startsWith("BURST_NOT_ESTABLISHED")); assertTrue(tie.status().contains("TIE")); assertEquals(0, tie.i("candidate_word_length"));
        EndpointResult en = ev(op("cascade-endpoint", Session100Pipeline.cat(BURST, v(4)))); assertEquals("1001/2556", String.valueOf(en.certificate().get("phi_terminal"))); assertFalse(en.z("physical_identification"));
        DirectBurstResult db = ev(op("cascade-direct-vs-burst", v(10, 6))); assertTrue(db.status().contains("6 vectors, 21 scalars")); assertTrue(db.z("field_content_equal"));
        rejects("endpoint out of range", () -> op("cascade-endpoint", Session100Pipeline.cat(BURST, v(40))));
    }
    @Test public void cascadeHistoryLaws() {
        // S101 replaces the historical hidden-policy positive with fail-closed production regressions.
        // Original S100 behavior/tests remain available on the immutable S100-FINAL tag.
        rejects("legacy history lacks complete queue policy", () -> op("cascade-history", Session100Pipeline.cat(BURST, v(4))));
        rejects("algebra history wrapper cannot silently declare policy", () -> alg(Session100Pipeline.cat(BURST, v(4)), "CascadeHistory.burst-history", "q-eff"));
        CompressionResult cmp = ev((CompressionResult) alg(Session100Pipeline.cat(MODEL, v(0)), "CascadeHistory.compression-order")); assertTrue(cmp.status().contains("39/38"));
    }
    // ------------------------------------------------------------------------------------------------ Block D: P7 local carrier descent
    @Test public void p7InvariantPlanesAndExtension() {
        InvariantPlaneVariety iv = ev(op("q-invariant-plane-variety", v(0))); assertTrue(iv.status().startsWith("INV2_VARIETY[17 components: 2 DETERMINED, 14 MODULI, 1 OBSTRUCTED"));
        QExtensionResult x = ev(op("q-extension", e())); assertTrue(x.status().startsWith("Q_EXTENSION[8 of 81 vertices determined"));
        QExtensionResult fp = ev(op("q-fibre-product", e())); assertTrue(fp.status().startsWith("Q_FIBRE_PRODUCT_EMPTY[13 shared fibres: 6 empty, 1 unique, 6 moduli]")); assertFalse(fp.z("local_choice_made"));
        QExtensionResult ov = ev((QExtensionResult) alg(e(), "LocalCarrierAtlas.p7-atlas", "overlap-compare")); assertTrue(ov.status().contains("277 pairs"));
        assertTrue(ov.status().contains("BOTH_MODULI=197, BOTH_UNIQUE=1, ONE_EMPTY_INV2=34, UNIQUE_AND_MODULI=45"));
    }
    @Test public void p7PathIndependenceAndDescent() {
        PathIndependenceResult pi = ev(op("p7-path-independence", e())); assertTrue(pi.status().startsWith("PATH_INDEPENDENCE[10 of 17")); assertTrue(pi.z("cycle_basis_complete")); assertFalse(pi.z("sampled_walks"));
        DescentResult d = ev(op("p7-descent", e())); assertTrue(d.status().startsWith("Q_DESCENT_OBSTRUCTED")); assertFalse(d.z("existence")); assertFalse(d.z("cech_h1_used_without_cover"));
        assertEquals(28, d.i("glued_vertices")); assertEquals(67, d.i("glued_edges")); assertTrue(d.has("witness"));
        DescentResult d15 = ev((DescentResult) alg(v(15, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14), "LocalCarrierAtlas.p7-atlas", "descent-existence")); assertTrue("without cx15 retain certified obstruction or an honest exact-engine frontier", d15.status().startsWith("Q_DESCENT_OBSTRUCTED")||d15.status().startsWith("Q_DESCENT_UNDERDETERMINED")); if(d15.status().startsWith("Q_DESCENT_UNDERDETERMINED"))assertEquals("UNDETERMINED",d15.certificate().get("existence"));
        DescentResult pw = ev((DescentResult) alg(e(), "LocalCarrierAtlas.p7-atlas", "obstruction-witness")); assertEquals(120,pw.i("pairs"));assertEquals(120,pw.list("obstructed_pairs").size()+pw.i("descending_pairs")+pw.list("unknown_pairs").size());
        DescentResult co = ev((DescentResult) alg(e(), "LocalCarrierAtlas.p7-atlas", "cocycle")); assertTrue(co.status().startsWith("GROUPOID_COCYCLE_NONTRIVIAL[16 of 39"));
        DescentResult es = ev((DescentResult) alg(e(), "LocalCarrierAtlas.p7-atlas", "edge-selector-compatibility")); assertTrue(es.status().startsWith("EDGE_SELECTOR_DATA_ABSENT"));
        rejects("complex id out of range", () -> op("p7-descent", v(1, 16)));
    }
    // ------------------------------------------------------------------------------------------------ Block E: A3 selector theorem
    @Test public void a3SelectorTheorem() {
        RationalVector in = Session99Pipeline.cat(Session99Pipeline.theoremInput(), v(Session99Pipeline.SELECTION, Session99Pipeline.TIMING));
        A3SelectorTheoremResult t = ev(op("a3-selector-theorem", in)); assertTrue(t.status().startsWith("A3_NOT_SELECTED[5 candidate selectors")); assertEquals(5, t.list("candidates").size());
        for (Map<String, Object> c : t.<Map<String, Object>>list("candidates")) assertTrue(String.valueOf(c.get("verdict")).startsWith("A3_TARGET_SHAPED"));
        Map<String, Object> star = t.<Map<String, Object>>list("candidates").get(0); assertTrue(String.valueOf(star.get("verdict")).contains("Rule 194"));
        String descentHash = ((CertifiedResult) op("p7-descent", e())).resultHash(); assertEquals(descentHash, t.<Map<String, Object>>list("candidates").get(1).get("evidence_hash"));
        rejects("invariant is not a selector input (Rule 194)", () -> A3SpectralBridge.fromInvariant("x", null));
    }
    // ------------------------------------------------------------------------------------------------ Block F: E8 Kac scan
    @Test public void e8KacScan() {
        KacGradingResult s = ev(op("e8-kac-scan", v(2, 16, 4000))); assertEquals(3285, s.i("raw")); assertEquals(3080, s.i("primitive")); assertFalse(s.z("cap_hit"));
        assertTrue(s.status().contains("56 g0 types")); assertTrue(s.status().contains("163 with g1 = 0")); assertTrue(s.status().contains("561 self-conjugate")); assertTrue(s.status().contains("2 anomaly-free"));
        assertTrue(s.status().contains("consistency failures 0")); assertEquals(0, s.i("native_induced")); assertEquals("SCAN", s.s("label"));
        KacGradingResult capped = ev(op("e8-kac-scan", v(2, 16, 100))); assertTrue("cap reached iff incomplete", capped.status().startsWith("SEARCH_INCOMPLETE")); assertTrue(capped.z("cap_hit"));
        KacGradingResult d8 = ev((KacGradingResult) alg(v(0, 1, 0, 0, 0, 0, 0, 0, 0), "RootSystem(A-G).grading-by-labels")); assertEquals("D8", d8.s("g0_type")); assertEquals(128, d8.i("dim_g1"));
        KacGradingResult e7 = ev((KacGradingResult) alg(v(0, 0, 0, 0, 0, 0, 0, 0, 1), "MatrixLie(Q).graded-constituents")); assertEquals(112, e7.i("dim_g1"));
        KacGradingResult e7u = ev((KacGradingResult) alg(v(1, 0, 0, 0, 0, 0, 0, 0, 1), "MatrixLie(Q).graded-constituents")); assertEquals(57, e7u.i("dim_g1")); assertEquals(1, e7u.i("center_rank"));
        KacGradingResult a44 = ev(op("e8-graded-anomaly", v(0, 0, 0, 0, 0, 1, 0, 0, 0))); assertTrue(a44.status().startsWith("ANOMALOUS_SCAN[m = 5, g0 = A4+A4")); assertFalse(a44.z("factor_cubic_zero"));
        KacGradingResult kc = ev((KacGradingResult) alg(v(2), "RootSystem(A-G).kac-coordinates")); assertEquals(3, kc.i("raw")); assertEquals(2, kc.i("primitive"));
        assertFalse(s.z("multiplicity_read_as_family_number"));
        rejects("labels length", () -> op("e8-graded-constituents", v(1, 1)));
        rejects("zero grading", () -> op("e8-graded-constituents", v(0, 0, 0, 0, 0, 0, 0, 0, 0)));
    }
    // ------------------------------------------------------------------------------------------------ Block G: fermionic realisation, KA1, spin lifts
    @Test public void fermionicRealizationAndChiral() {
        FermionicRealizationResult fr = ev(op("p7-fermionic-realization", e())); assertEquals(5, fr.list("components").size()); assertTrue(fr.status().startsWith("FERMIONIC_REALIZATION_NOT_DERIVED"));
        @SuppressWarnings("unchecked") Map<String, Object> lemma = (Map<String, Object>) fr.certificate().get("product_lemma"); assertEquals(Boolean.TRUE, lemma.get("clifford_relations")); assertEquals(Boolean.TRUE, lemma.get("commutes_with_internal"));
        FermionicRealizationResult lo = ev(op("p7-lorentz-compatibility", e())); assertTrue(lo.status().startsWith("LORENTZ_BLOCKED"));
        QuoteCriterionResult ka = ev(op("fold-kk-action-criterion", e())); assertEquals(2, ka.i("met")); assertEquals(6, ka.list("criteria").size()); assertEquals("NOT YET", ka.s("adoption"));
        for (int q = 1; q <= 4; q++) { SpinIndexResult sp = ev(op("fold-fibre-spin-lift", v(q))); assertTrue(sp.status().contains((1 << q) + " spin structures")); }
        SpinIndexResult bi = ev(op("fold-burst-index", v(6))); assertTrue(bi.status().startsWith("BURST_INDEX[T^6: 0")); assertEquals(DerivationProvenance.EXTERNAL_THEOREM, bi.provenance());
        SpinIndexResult jg = ev((SpinIndexResult) alg(e(), "FiniteDiracModuli(Q(i)).jgammad-constructor-input")); assertTrue(jg.status().startsWith("NOT_APPLICABLE"));
        rejects("torus dimension", () -> op("fold-fibre-spin-lift", v(0)));
    }
    // ------------------------------------------------------------------------------------------------ algebra level: ConstrainedEvolutionSystem additions, extensions
    @Test public void constrainedEvolutionSystemAdditions() {
        String[] ops = {"occupancy-tensor", "selection-subspace", "selection-codimension", "selection-rule-compare", "event-transversality", "first-hit", "trigger-reached", "metric-projection-reset", "reset-constraint-transport", "product-region-decomposition", "fibre-volume-area"};
        for (String o : ops) { Object x = alg(Session99Pipeline.i1(), "ConstrainedEvolutionSystem.kasner-scalar-system", o); assertTrue(o, x instanceof CertifiedResult); ev((CertifiedResult) x); }
        SelectionSubspaceResult s = alg(Session99Pipeline.i1(), "ConstrainedEvolutionSystem.kasner-scalar-system", "selection-subspace"); assertEquals(1, s.i("q_sel"));
        ConstraintPreservationResult cp = alg(Session99Pipeline.i1(), "ConstrainedEvolutionSystem.kasner-scalar-system", "reset-constraint-transport"); assertTrue(cp.status().startsWith("RESET_TRANSPORT_NOT_DERIVED")); assertFalse(cp.z("transport_derived")); assertFalse(cp.z("pre_fold_used_as_post_fold"));
        InvariantPlaneVariety fc = ev((InvariantPlaneVariety) alg(v(0), "FiniteCategory.invariant-plane-variety")); assertTrue(fc.status().startsWith("INV2_VARIETY[17"));
        KacGradingResult br = ev((KacGradingResult) alg(v(0, 0, 0, 0, 0, 1, 0, 0, 0), "LocalBRSTComplex(Q).anomaly-descent")); assertTrue(br.status().startsWith("ANOMALOUS_SCAN"));
        SpinIndexResult sp = ev((SpinIndexResult) alg(v(2), "SpinAtlas(Q).fold-fibre-spin-lift")); assertTrue(sp.status().contains("4 spin structures"));
        // E33 completion (T8199): the remaining three extensions answer through MathTool as well
        KacGradingResult kc = ev((KacGradingResult) alg(v(5), "RootSystem(A-G).kac-coordinates")); assertTrue(kc.status().startsWith("KAC_COORDINATES[m = 5: 15 solutions"));
        KacGradingResult gl = ev((KacGradingResult) alg(v(0, 0, 0, 0, 0, 1, 0, 0, 0), "RootSystem(A-G).grading-by-labels")); assertTrue(gl.status().contains("g0 = A4+A4"));
        KacGradingResult ml = ev((KacGradingResult) alg(v(0, 0, 0, 0, 0, 1, 0, 0, 0), "MatrixLie(Q).graded-constituents")); assertEquals(gl.status(), ml.status());
        Object dm = alg(e(), "FiniteDiracModuli(Q(i)).jgammad-constructor-input"); assertTrue(dm instanceof CertifiedResult); assertTrue(((CertifiedResult) dm).status().startsWith("NOT_APPLICABLE[J / gamma / D constructor input absent"));
    }
    // ------------------------------------------------------------------------------------------------ Block H: SST-100
    @Test public void sst100ModesAndGate() {
        SST100Result s = strict(); assertEquals(0, s.closedCount); assertEquals(10, s.arrows.size()); assertTrue(s.status().startsWith("SST100_STRICT[0/10"));
        SST100Result sp = DAOModuleFlow.sst100(M, false, "sst100-split-all"); CertifiedResult capacity=sp.inputs.result("cascade-capacity-ratio"); assertTrue(capacity.valid()); assertEquals("NOT_CHECKED",capacity.hypotheses().get("KK relation (source-conditional)")); assertFalse(capacity.allHypothesesPass()); assertEquals("S101 strengthens admission:unchecked KK premise cannot close an arrow",0, sp.closedCount); assertFalse(sp.closed[3]);
        SST100Result fx = DAOModuleFlow.sst100(M, true, "sst100-fixture-gate"); assertEquals(0, fx.closedCount); assertTrue(fx.terminal.startsWith("FIXTURE_ONLY"));
        assertTrue(DAOModuleFlow.sst100Gate(M)); assertFalse("fixture certificate never passes the gate", Session100Integration.gate(fx));
        assertTrue(s.status().contains("AD-97 NOT YET")); assertTrue(s.status().contains("COMMON_ORIGIN_NOT_DERIVED"));
    }
    @Test public void sst100Rejections() {
        SST100Inputs in = strict().inputs;
        rejects("manual inputs", () -> Session100Integration.arrows(SST100Inputs.manual("x", Collections.singletonMap("p7-descent", in.result("p7-descent"))), SST100Result.Mode.STRICT));
        rejects("stale run", () -> Session100Integration.arrows(in.withStaleEntry("p7-descent"), SST100Result.Mode.STRICT));
        rejects("hash mismatch", () -> Session100Integration.arrows(in.withSwappedResult("p7-descent", in.result("q-fibre-product")), SST100Result.Mode.STRICT));
        rejects("missing producer", () -> Session100Integration.arrows(in.without("e8-kac-scan"), SST100Result.Mode.STRICT));
        SST100Inputs fixture = DAOModuleFlow.sst100(M, true, "sst100-fixture-gate").inputs;
        rejects("fixture in STRICT", () -> Session100Integration.arrows(fixture, SST100Result.Mode.STRICT));
        rejects("fixture in SPLIT_ALL", () -> Session100Integration.arrows(fixture, SST100Result.Mode.SPLIT_ALL));
        // A3 theorem computed against a different descent result (the 15-complex atlas): consistent entry hash, foreign upstream
        DescentResult other = op("p7-descent", v(15, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14)); Map<String, SST100Inputs.Entry> m = new LinkedHashMap<>(in.entries());
        SST100Inputs.Entry old = m.get("p7-descent"); m.put("p7-descent", new SST100Inputs.Entry(old.runId, old.op, "OTHER", other, old.upstream));
        rejects("A3 theorem upstream mismatch", () -> Session100Integration.arrows(new SST100Inputs(in.runId, m, true), SST100Result.Mode.STRICT));
    }
    // ------------------------------------------------------------------------------------------------ required graph rejections as invalid typed results
    @Test public void requiredGraphRejections() {
        List<String> q = Collections.emptyList(); Map<String, String> h = Collections.emptyMap(); DerivationProvenance C = DerivationProvenance.CONDITIONAL, N = DerivationProvenance.NATIVE;
        assertTrue("q_sat stored in occupancy", rejected(() -> new S100Results.OccupancyTensorResult("x", C, "OCCUPANCY_TENSOR[x]", q, q, cert("U", "u", "trace_identity", true, "measure_branch", "P", "kernel", "K", "symmetric", true, "q_sat", 2), h)));
        assertTrue("q_sel without exact multiplicity", rejected(() -> new SelectionSubspaceResult("x", C, "E_MIN[x]", q, q, cert("q_sel", 1, "multiplicity_exact", false, "metric_sharp_used", true, "lambda_min_rational", false), h)));
        assertTrue("q_sel without metric sharp", rejected(() -> new SelectionSubspaceResult("x", C, "E_MIN[x]", q, q, cert("q_sel", 1, "multiplicity_exact", true, "metric_sharp_used", false, "lambda_min_rational", false), h)));
        assertTrue("selection bridge silently resolved", rejected(() -> new SelectionRuleComparison("x", C, "SELECTION_RULES_AGREE", q, q, cert("argmin_U", 0, "isoperimetric", "i", "all_rules_agree", true, "bridge_silently_resolved", true), h)));
        assertTrue("numeric f in production (Rule 187)", rejected(() -> new CapacityRatioResult("x", C, "CAPACITY_RATIO", q, q, cert("phi", r(30, 61), "capacity_ratio", r(31, 61), "f", "1/2", "f_numeric_production", true, "premises", q), h)));
        assertTrue("capacity ratio inconsistent with phi", rejected(() -> new CapacityRatioResult("x", C, "CAPACITY_RATIO", q, q, cert("phi", r(30, 61), "capacity_ratio", r(1, 2), "f", "f", "f_numeric_production", false, "premises", q), h)));
        assertTrue("fixture decides timing", rejected(() -> new TimingBranchResult("x", C, "TIMING", q, q, cert("branches", Arrays.asList("a", "b", "c"), "fixture_decides_timing", true, "equality_semantics", "U"), h)));
        assertTrue("q_burst stored as event rank", rejected(() -> new BurstResult("x", C, "BURST", q, q, cert("q_burst", 1, "events", Collections.singletonList("e"), "stored_as_event_rank", true, "hypotheses", q), h)));
        assertTrue("native q_event claimed by the metric reset", rejected(() -> new MetricResetResult("x", C, "R", q, q, cert("completion", "SINGLE", "q_metric", 1, "q_event_native", "1", "kernel_dimension", 1, "choice_space", "c"), h)));
        assertTrue("hard core derived", rejected(() -> new HardCoreTestResult("x", DerivationProvenance.HARD_CORE, "H", q, q, cert("q_source", 1, "q_source_provenance", "HARD_CORE", "rows", Collections.singletonList("r"), "hard_core_derived", true), h)));
        assertTrue("hard-coded D - 4", rejected(() -> new CompactificationAmountTable("x", C, "A", q, q, cert("rows", Collections.singletonList("r"), "hardcoded_D_minus_4", true), h)));
        assertTrue("endpoint physically identified (C48)", rejected(() -> new EndpointResult("x", C, "E", q, q, cert("endpoint", 4, "stop_condition", "s", "physical_identification", true), h)));
        assertTrue("local choice at a MODULI vertex (AD-215)", rejected(() -> new InvariantPlaneVariety("x", N, "I", q, q, cert("components", Collections.singletonList("c"), "local_choice_made", true), h)));
        assertTrue("Q_DETERMINED without fibre-product certificate", rejected(() -> new QExtensionResult("x", N, "Q_DETERMINED", q, q, cert("local_choice_made", false, "rows", q, "fibre_product_certificate", false), h)));
        assertTrue("sampled walks as path independence", rejected(() -> new PathIndependenceResult("x", N, "P", q, q, cert("cycle_basis_complete", true, "sampled_walks", true, "components", Collections.singletonList("c")), h)));
        assertTrue("Cech H^1 without cover", rejected(() -> new DescentResult("x", N, "D", q, q, cert("existence", false, "uniqueness", "N", "cech_h1_used_without_cover", true, "local_choice_made", false), h)));
        assertTrue("obstruction without witness", rejected(() -> new DescentResult("x", N, "Q_DESCENT_OBSTRUCTED", q, q, cert("existence", false, "uniqueness", "N", "cech_h1_used_without_cover", false, "local_choice_made", false), h)));
        Map<String, Object> cand = cert("candidate", "c", "equivariance", true, "existence", true, "uniqueness", true, "compatibility", false);
        assertTrue("A3_SELECTED without a fully certified candidate", rejected(() -> new A3SelectorTheoremResult("x", N, "A3_SELECTED", q, q, cert("candidates", Collections.singletonList(cand), "invariant_used_as_selector", false), h)));
        assertTrue("invariant used as selector (Rule 194)", rejected(() -> new A3SelectorTheoremResult("x", N, "A3_NOT_SELECTED", q, q, cert("candidates", Collections.singletonList(cand), "invariant_used_as_selector", true), h)));
        assertTrue("gauge representation certifying fermions (Rule 195)", rejected(() -> new FermionicRealizationResult("x", C, "F", q, q, cert("components", Arrays.asList(1, 2, 3, 4, 5), "gauge_rep_certifies_fermions", true, "dimension_match_certifies_carrier", false), h)));
        assertTrue("E8 multiplicity read as family number", rejected(() -> new KacGradingResult("x", C, "K", q, q, cert("label", "SCAN", "cap_hit", false, "multiplicity_read_as_family_number", true), h)));
        assertTrue("cap reached but complete (Rule 190)", rejected(() -> new KacGradingResult("x", C, "KAC_SCAN_COMPLETE", q, q, cert("label", "SCAN", "cap_hit", true, "multiplicity_read_as_family_number", false), h)));
        assertTrue("quote criterion changing adoption (Rule 193)", rejected(() -> new QuoteCriterionResult("x", C, "C", q, q, cert("criteria", Collections.singletonList("c"), "adoption_changed", true, "adoption", "NOT YET"), h)));
        assertTrue("native chirality claimed", rejected(() -> new SpinIndexResult("x", C, "S", q, q, cert("record", "r", "chirality_claimed_native", true), h)));
    }
    // ------------------------------------------------------------------------------------------------ typed graph, AD-205
    @Test public void typedGraph() { Map<String, Session100TypedGraph.Node> g = Session100TypedGraph.nodes();
        String[][] edges = {{"fold-occupancy-tensor-v2", "fold-selection-subspace"}, {"fold-selection-subspace", "fold-metric-reset"}, {"fold-product-region", "cascade-capacity-ratio"}, {"cascade-capacity-ratio", "cascade-burst"},
            {"fold-metric-reset", "cascade-burst"}, {"q-fibre-product", "p7-descent"}, {"p7-descent", "a3-selector-theorem"}, {"e8-kac-scan", "e8-graded-constituents"}, {"a3-selector-theorem", "p7-fermionic-realization"}};
        for (String[] ed : edges) assertTrue(ed[0] + "->" + ed[1], g.get(ed[1]).prerequisites.contains(ed[0]));
        int op = 0, orch = 0, alg = 0, rej = 0; for (Session100TypedGraph.Node n : g.values()) { if (n.kind.equals("OP")) op++; else if (n.kind.equals("ORCH")) orch++; else if (n.kind.equals("REJECT")) rej++; else alg++; }
        assertEquals(34, op); assertEquals(5, orch); assertEquals(43, alg); assertEquals(12, rej);
        rejects("unknown op in typed graph", () -> op("fold-occupancy-tensorX", MODEL)); }
    static final String AVALANCHE_S97_SHA256 = "b9518643686e3e941bca2d0ccce87d59f87ef455b278a0d54983ae42f9aa652d";
    static RationalVector avalancheInput() { return vr(Rational.of(7), Rational.of(1), Rational.of(2), Rational.of(3), Rational.of(5), Rational.of(7), Rational.of(11), Rational.of(3), r(1, 10), r(1, 2)); }
    @Test public void ad205HashPreserved() { Object a = M.flow(M.finiteVectors, Collections.singletonList(avalancheInput())).performAlgebraTransfer("CCDRFinitePath.fold-avalanche").collectAlgebraItems().get(0).getResult();
        assertEquals(AVALANCHE_S97_SHA256, CertifiedResult.sha256(((AvalancheResult) a).json())); }
}
