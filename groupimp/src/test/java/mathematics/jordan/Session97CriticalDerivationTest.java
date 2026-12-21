package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import org.junit.AfterClass;
import org.junit.Test;

import java.io.*;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 97 (T7551-T7720) focused test. Every family is exercised end to end (prompt section 6.7): production ConcreteMathematics wiring, discovery of the registered operation,
 * execution through MathTool (DAOModuleFlow -&gt; AlgebraFlow.performAlgebraTransfer), the Session 97 typed graph (declared output types, admission rules R1-R8), typed results with provenance,
 * comparison with an exact reference computed independently in the test, and typed failures on invalid input. Every result is appended as JSON to target/session97-evidence.jsonl.
 */
public class Session97CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static final List<String> EVIDENCE = Collections.synchronizedList(new ArrayList<>());
    static <T extends TypedDerivationResult> T ev(T r) { assertTrue("valid " + r, r.valid()); assertFalse(r.operation().isEmpty()); EVIDENCE.add(r.json()); return r; }
    static Rational q(String s) { return parse(s); }
    static RationalVector vq(String... x) { Rational[] r = new Rational[x.length]; for (int i = 0; i < x.length; i++) r[i] = q(x[i]); return new RationalVector(r); }
    static final String[] P = {"-2/7", "3/7", "6/7"};
    static RationalVector withP(String head) { String[] a = new String[P.length + 1]; a[0] = head; System.arraycopy(P, 0, a, 1, P.length); return vq(a); }

    @AfterClass public static void export() throws IOException { File d = new File("target"); d.mkdirs(); try (Writer w = new OutputStreamWriter(new FileOutputStream(new File(d, "session97-evidence.jsonl")), StandardCharsets.UTF_8)) { for (String s : EVIDENCE) w.write(s + "\n"); } }

    @Test public void architectureEveryS97OperationIsRegisteredDiscoverableAndTyped() {                         // T7704-T7710
        Map<String, Session97TypedGraph.Node> g = Session97TypedGraph.nodes(); int ops = 0;
        for (Session97TypedGraph.Node n : g.values()) { if (!n.kind.equals("OP")) continue; ops++; String id = n.algebra + "." + n.id; assertNotNull("registered " + id, M.operations().get(id)); }
        assertEquals(26, ops); assertEquals(8, g.size() - ops);
        int dep = 0; for (String l : M.ccdrFinitePaths.laws()) if (l.startsWith("DEPRECATED adapter (S97)")) dep++; assertEquals(20, dep);
        rejects("not in the S97 typed graph", () -> Session97TypedGraph.node("fold-occupancy-96"));
    }

    @Test public void family1OccupancyTyping() {                                                              // T7566-T7590
        for (int k = 4; k <= 7; k++) { ChiDimensionResult r = ev(DAOModuleFlow.chiDimension97(M, v(ChiReading.R_ENT.ordinal(), k)));
            assertTrue(r.status().startsWith("DIMENSION_CONSISTENT")); assertEquals(0, r.expChi); assertEquals(-(k - 1) + (k - 2) + 4, r.expCw); assertEquals(DerivationProvenance.SOURCE_CONDITIONAL, r.provenance()); }
        assertTrue(ev(DAOModuleFlow.chiDimension97(M, v(ChiReading.LITERAL_1_1.ordinal(), 5))).status().startsWith("SOURCE_INCONSISTENT"));
        assertTrue(ev(DAOModuleFlow.chiDimension97(M, v(ChiReading.R_MASS.ordinal(), 5))).status().startsWith("SOURCE_CONFLICT"));
        OccupancyTensorResult s = ev(DAOModuleFlow.occupancyBranch97(M, v(OccupancyBranch.SIGNED.ordinal(), ChiReading.R_ENT.ordinal(), 3, 1, 2, 3, 4, -3, 0)));
        assertArrayEquals(new Rational[]{q("5"), q("-1"), q("3")}, s.total); assertFalse(s.psd); assertEquals(OccupancyBranch.SIGNED, s.branch);
        assertTrue(ev(DAOModuleFlow.occupancyBranch97(M, v(OccupancyBranch.POSITIVE_MEASURE.ordinal(), ChiReading.R_ENT.ordinal(), 3, 1, 2, 3, 4, -3, 0))).psd);
        OccupancyTensorResult sf = ev(DAOModuleFlow.occupancyBranch97(M, v(OccupancyBranch.SOURCE_FAITHFUL.ordinal(), ChiReading.R_ENT.ordinal(), 3, 1, 2, 3, 4, -3, 0)));
        assertTrue(sf.status().startsWith("SOURCE_SPECIFICATION_INCOMPLETE")); assertNotEquals(sf.branch, s.branch);
        WeylDecompositionResult w = ev(DAOModuleFlow.weylSplit97(M, v(4, 0))); assertTrue(w.identityHolds && w.c2Invariant && w.frameDependentSplit); assertEquals(w.c2, q("8").multiply(w.e2.subtract(w.b2)));
        WeylDecompositionResult w5 = ev(DAOModuleFlow.weylSplit97(M, v(5, 1))); assertEquals(w5.c2, q("4").multiply(w5.e2).subtract(q("4").multiply(w5.h2)).add(w5.d2));
        assertTrue(Session97TypedGraph.admit("C-OCCUPANCY-TYPED", s).accepted);
        rejects("chi reading code", () -> DAOModuleFlow.chiDimension97(M, v(9, 5))); rejects("occupancy branch code", () -> DAOModuleFlow.occupancyBranch97(M, v(7, 2, 2, 1, 2, 3, 4)));
        rejects("argument", () -> DAOModuleFlow.occupancyBranch97(M, v(1, 2, 3, 1, 2))); rejects("fixture", () -> DAOModuleFlow.weylSplit97(M, v(6, 0)));
    }

    @Test public void family2UpdateAndDynamicsSelectionIsNotDynamics() {                                      // T7591-T7620
        KasnerClassificationResult k = ev(DAOModuleFlow.kasner97(M, v(3))); assertEquals(q("-2/3"), k.tieDerivative); assertTrue(k.everyFeasiblePatternWitnessed && k.multiplicityNImpossible);
        TidalOperatorResult t = ev(DAOModuleFlow.tidal97(M, vq(P)));
        // independent reference: Kasner tidal eigenvalues proportional to p_a (1 - p_a); argmax at the middle exponent, S50 selection = argmin p
        Rational[] e = new Rational[3]; for (int i = 0; i < 3; i++) e[i] = q(P[i]).multiply(Rational.ONE.subtract(q(P[i]))); int am = 0; for (int i = 1; i < 3; i++) if (e[i].compareTo(e[am]) > 0) am = i;
        assertArrayEquals(new int[]{am}, t.argmaxTidal); assertArrayEquals(new int[]{0}, t.s50Selection); assertTrue(t.extremaDisagree); assertTrue(t.raychaudhuriHolds);
        UpdateOperatorResult u = ev(DAOModuleFlow.bianchi1Flow97(M, vq(P))); assertArrayEquals(new int[]{3, 2, 1}, u.algebraicMult); assertArrayEquals(new int[]{3, 1, 1}, u.constraintMult); assertFalse(u.normal); assertEquals(0, u.qModeForward); assertEquals(2, u.qModeBackward);
        InstabilityEigenspaceResult ib = ev(DAOModuleFlow.instability97(M, withP("0"))); assertEquals(2, ib.qMode); assertArrayEquals(new Rational[]{q("1"), q("2")}, ib.unstableEigenvalues); assertEquals(q("1"), ib.gap);
        assertEquals(0, ev(DAOModuleFlow.instability97(M, withP("1"))).qMode);
        ModeDirectionResult md = ev(DAOModuleFlow.dynamicsTheorem97(M, withP("0"))); assertEquals(ModeDirectionResult.Dynamics.DYNAMICS_NOT_DERIVED, md.dynamicsVerdict); assertEquals(-1, md.qFold);
        assertEquals(ModeDirectionResult.Selection.SELECTION_THEOREM_TIME_ORIENTATION_DEPENDENT, md.selectionVerdict);
        for (int d = 4; d <= 11; d++) { SignReconciliationResult s = ev(DAOModuleFlow.signReconcile97(M, v(d))); assertEquals(Rational.of(d - 3, d - 2), s.grResponse); assertEquals(Rational.of(1, d - 2).subtract(Rational.ONE), s.s50Response); assertTrue(s.erratum); }
        assertFalse(Session97TypedGraph.admit("C-DYNAMICS", t).accepted); assertFalse(Session97TypedGraph.admit("C-DYNAMICS", md).accepted); assertTrue(Session97TypedGraph.admit("C-UPDATE-LAW", u).accepted);
        rejects("Kasner", () -> DAOModuleFlow.tidal97(M, vq("1/2", "1/2", "1/2"))); rejects("code 0..1", () -> DAOModuleFlow.instability97(M, withP("2"))); rejects("D in 4..12", () -> DAOModuleFlow.signReconcile97(M, v(3)));
    }

    @Test public void family3TriggerQuotientEventRank() {                                                    // T7621-T7650
        TriggerTimeResult tr = ev(DAOModuleFlow.trigger97(M, vq("7", "3", P[0], P[1], P[2], "1", "2", "50", "30"))); assertTrue(tr.uniqueRoot && tr.strictlyIncreasing);
        QuotientLawResult b = ev(DAOModuleFlow.quotient97(M, "fold-quotient-rank-q", v(4, 1, 2, 3, 5, 2, 0, 2)));
        Rational[] l = {q("1"), q("2"), q("3"), q("5")}; Rational all = Rational.ZERO, rest = Rational.ZERO; for (int i = 0; i < 4; i++) { all = all.add(Rational.ONE.divide(l[i])); if (i != 0 && i != 2) rest = rest.add(Rational.ONE.divide(l[i])); }
        assertEquals(l[0].multiply(l[2]).multiply(all).divide(rest), b.areaRatio); assertEquals(q("61/7"), b.areaRatio); assertTrue(b.closedFormHolds);
        QuotientLawResult z = ev(DAOModuleFlow.quotient97(M, "fold-polytope-quotient", v(3, 3, 1, 0, 0, 0, 2, 0, 0, 0, 3, 1, 0))); assertTrue(z.areaExact && z.closedFormHolds);
        QuotientLawResult el = ev(DAOModuleFlow.quotient97(M, "fold-ellipsoid-projection-q", v(3, 1, 0, 0, 0, 4, 0, 0, 0, 9, 1, 0, 0, 0, 1, 0, 0, 0, 1, 1))); assertTrue(el.determinantIdentityHolds);
        EventRankResult er = ev(DAOModuleFlow.eventRank97(M, vq(P))); assertEquals(2, er.qModeBackward); assertEquals(EventRankResult.Case.CASE_3_HIGHER_RANK_NO_MAP, er.caseBackward); assertFalse(er.modeToFoldMapPresent);
        SequentialDirectResult sd = ev(DAOModuleFlow.directVsSequential97(M, v(4, 1, 2, 3, 5, 2, 0, 2))); assertTrue(sd.everyProductEqualsDirect); assertEquals(q("61/7"), sd.directRatio); assertFalse(sd.residueCompositionDerived);
        AvalancheResult av = ev(DAOModuleFlow.avalanche97(M, v(7, 1, 2, 3, 4, 5, 6, 100, 0, 1))); assertTrue(av.qEff <= 7 - 4 && av.boundHolds);
        assertFalse(Session97TypedGraph.admit("C-EVENT", er).accepted); assertFalse(Session97TypedGraph.admit("C-SEQUENTIAL-EQUIVALENCE", sd).accepted);
        rejects("argument", () -> DAOModuleFlow.quotient97(M, "fold-quotient-rank-q", v(4, 1, 2, 3))); rejects("orthogonal", () -> DAOModuleFlow.quotient97(M, "fold-ellipsoid-projection-q", v(2, 1, 0, 0, 1, 1, 1, 0, 1, 1)));
        rejects("avalanche", () -> DAOModuleFlow.avalanche97(M, v(4, 1, 2, 3, 100, 0, 1)));
    }

    @Test public void family4QTransportAndDescentLocalIsNotGlobal() {                                        // T7651-T7670
        QTransportResult c = ev(DAOModuleFlow.qTransportCensus97(M));
        assertEquals(92, c.definedTriangles); assertEquals(58, c.flatTriangles); assertEquals(63, c.cycles); assertEquals(39, c.identityHolonomies); assertEquals(17, c.components);   // S96 recorded totals
        assertTrue(c.intertwining && c.isometric && c.groupoidInverse && !c.katoApplicable);
        QTransportResult t7 = ev(DAOModuleFlow.<QTransportResult>graph97(M, BigInteger.valueOf(7), "q-kato-transport")); assertTrue(t7.intertwining);
        QDescentResult d7 = ev(DAOModuleFlow.<QDescentResult>graph97(M, BigInteger.valueOf(7), "q-descent-object")); assertEquals(1, d7.uniquePlane); assertTrue(d7.globalDescent);
        QDescentResult all = ev(DAOModuleFlow.qIntercomponent97(M)); assertEquals(17, all.components); assertEquals(0, all.transitions); assertEquals(2, all.uniquePlane);
        int u = 0; for (int i = 0; i < ProjectorTransportDescent.complexes(); i++) u += DAOModuleFlow.<QDescentResult>graph97(M, BigInteger.valueOf(i), "q-descent-object").uniquePlane; assertEquals(all.uniquePlane, u);
        assertFalse(Session97TypedGraph.admit("C-GLOBAL-Q", d7).accepted); assertFalse(Session97TypedGraph.admit("C-GLOBAL-Q", all).accepted);
        rejects("complex must lie", () -> DAOModuleFlow.graph97(M, BigInteger.valueOf(16), "q-kato-transport"));
    }

    @Test public void family5MumfordHNKempf() {                                                               // T7671-T7690
        for (int s : new int[]{15, 16, 61}) { MumfordCertificateResult m = ev(DAOModuleFlow.<MumfordCertificateResult>star97(M, BigInteger.valueOf(s), "a3-mumford-certificate"));
            assertEquals(MumfordCertificateResult.Verdict.UNSTABLE, m.verdict); assertArrayEquals(new int[]{1, 3, 4, 5}, m.maxIncidence); assertEquals(5 * 3 - 2 * m.k * 2, m.excess); assertTrue(m.witnessRational && m.hilbertMumfordAgrees);
            HNFiltrationResult h = ev(DAOModuleFlow.<HNFiltrationResult>star97(M, BigInteger.valueOf(s), "a3-hn-filtration")); assertArrayEquals(new int[]{2, 3}, h.blocks);
            assertArrayEquals(new Rational[]{q("3/10"), q("3/10"), q("-1/5"), q("-1/5"), q("-1/5")}, h.kempfWeights); assertFalse(Session97TypedGraph.admit("C-KEMPF-HN", h).accepted); }
        MumfordCertificateResult st = ev(DAOModuleFlow.<MumfordCertificateResult>star97(M, BigInteger.valueOf(71), "a3-mumford-certificate")); assertEquals(MumfordCertificateResult.Verdict.STABLE, st.verdict);
        for (int d = 1; d <= 4; d++) assertTrue(5 * st.maxIncidence[d - 1] < 2 * st.k * d);
        MumfordCertificateResult s37 = ev(DAOModuleFlow.<MumfordCertificateResult>star97(M, BigInteger.valueOf(37), "a3-mumford-certificate")); assertEquals(0, s37.s96Class); assertEquals(MumfordCertificateResult.Verdict.UNSTABLE, s37.verdict); assertFalse(s37.agreesWithS96);
        HNCensusResult a = ev(DAOModuleFlow.a3Audit97(M)); assertEquals(84, a.stars); assertEquals(83, a.unstable); assertEquals(1, a.stable); assertEquals(16, a.s96Disagreements); assertEquals(13, a.kempfOptimaCompared); assertEquals(13, a.kempfAgree);
        Object ring = M.flow(M.naturals, Collections.singletonList(BigInteger.ONE)).performAlgebraTransfer("ReductiveIncidenceInvariant(Q).plucker-ring").collectAlgebraItems().get(0).getResult(); assertNotNull(ring);
        rejects("native star point", () -> M.flow(M.naturals, Collections.singletonList(BigInteger.ONE)).performAlgebraTransfer("ReductiveIncidenceInvariant(Q).plucker-ring").performAlgebraTransfer("a3-mumford-certificate").collectAlgebraItems());
    }

    @Test public void family6E8CarriersSupportIsNotCarrier() {                                               // T7691-T7702
        VinbergCarrierResult c = ev(DAOModuleFlow.e8Carrier97(M, -1)); assertEquals(88, c.carriers); assertEquals(87, c.distinctCarriers); assertTrue(c.status().contains("PARTIAL"));
        int carriers = 0, rejected = 0; for (int r = 0; r < VinbergCarrierBuilder.representatives(); r++) { VinbergCarrierResult x = ev(DAOModuleFlow.e8Carrier97(M, r)); assertTrue(x.regular); if (x.carrier()) carriers++;
            boolean adm = Session97TypedGraph.admit("C-E8-CARRIER", x).accepted; assertEquals(x.carrier(), adm); if (!adm) rejected++; if (x.locallyFlat) assertEquals(x.dimC0, x.dimC1); }
        assertEquals(107, VinbergCarrierBuilder.representatives()); assertEquals(88, carriers); assertEquals(19, rejected); assertEquals(14400, VinbergCarrierBuilder.w0Order());   // |W(A4 x A4)| = 120^2
        assertFalse(Session97TypedGraph.admit("C-E8-CARRIER", c).accepted); rejects("representative must lie", () -> DAOModuleFlow.e8Carrier97(M, 107));
    }

    @Test public void family7IntegrationStrictAndSplitAll() {                                                // T7703-T7709
        SST97Result s = ev(DAOModuleFlow.sst97(M, 0)), a = ev(DAOModuleFlow.sst97(M, 1)); assertEquals("SM_STRUCT_CONDITIONAL_GRAPH_ONLY[P*]", s.terminal); assertEquals(s.terminal, a.terminal);
        assertEquals(SST97Result.Mode.STRICT, s.mode); assertEquals(9, s.arrows.size()); assertEquals(0, s.closedCount); assertTrue(a.closedCount >= s.closedCount);
        assertTrue(DAOModuleFlow.sst97Gate(M, 0)); assertTrue(DAOModuleFlow.sst97Gate(M, 1)); rejects("code 0..1", () -> DAOModuleFlow.sst97(M, 2));
    }

    @Test public void remediationS96CarriersHaveRealPredicates() {                                           // T7710
        OccupancyTensor t = OccupancyTensor.of(new mathematics.linear.RationalMatrix(new Rational[][]{{q("1"), q("0")}, {q("0"), q("2")}})); assertTrue(OccupancyTensor.valid(t)); assertFalse(OccupancyTensor.valid(null));
        FoldDirection d = t.directionLine(); assertTrue(FoldDirection.valid(d)); assertFalse(FoldDirection.valid(null));
    }
}
