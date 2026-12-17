package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.topology.Session71TypedGraph;
import mathematics.topology.Session82Premises;
import mathematics.topology.Session82StructGate;
import mathematics.topology.Session82TypedGraph;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 82 (T5001-T5170, structural mode, AD-34..AD-39) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow transfer
 * (DAOModuleFlow, "CCDRFinitePath.*-82"). Block B (root gradings, theta identification, D-STRAT orbit certificates, Kronecker pencils, duality),
 * Block C (tau pairing, transport ladder), Block D (selector census, Curie), Block E (Spin-Z4 bookkeeping, tau-bundle, family census),
 * Blocks F-H (typed graph v17, STRUCT82 gate, antichains, premise classes, MCDT endpoint) and mutation tests. The exhaustive k = 3, 4 pool screens,
 * the generic k = 5 witness and the degeneration closures are exported (Session82Export), not tested (runtime).
 */
public class Session82CriticalDerivationTest {
    static final ConcreteMathematics M = math();

    @Test public void blockBRootGradings() {                                                      // T5017-T5022, T5026
        RationalMatrix r = get(DAOModuleFlow.rootGrading82(M, v(0)));
        rowAt(r, 5017, 0, 5, 45, 20, 2, 3, 1); rowAt(r, 5017, 1, 6, 78, 36, 2, 2, 2); rowAt(r, 5017, 2, 7, 133, 63, 1, 4, 3); rowAt(r, 5017, 3, 8, 248, 120, 1, 4, 5);
        rowAt(r, 15017, 22, 8, 4, 5, 40, 40, 30, 20, 10, 4, 0, 16, 1);                                       // E8 node 4: (40, 40, 30, 20, 10, 4)
        row(get(DAOModuleFlow.rootGrading82(M, v(1))), 5022, 4, 48, 50, 50, 50, 50, 20, 1, 1);
        row(get(DAOModuleFlow.rootGrading82(M, v(2))), 5026, 600, 48, 48, 10, 20, 30, 1);
        rejects("mode", () -> get(DAOModuleFlow.rootGrading82(M, v(3))));
    }

    @Test public void blockBThetaIdentification() {                                               // T5016, T5023, T5024
        RationalMatrix t = get(DAOModuleFlow.thetaIdentify82(M, v(0)));
        row(t, 5016, 35, 25, 10, 0, 1); row(t, 5023, 10, 0, 0, 0, 0, 0, 1); row(t, 5024, 1, 1, 1);
        RationalMatrix s = get(DAOModuleFlow.thetaIdentify82(M, v(1))); assertEquals(24, rows(s, 15024).size()); row(s, 25024, 3, 24, 1);
    }

    @Test public void blockBDstratCertificates() {                                                // T5029-T5038
        int[] cnt = {0, 2, 5, 17, 38}, gen = {0, 9, 16, 21, 24};
        for (int k = 1; k <= 4; k++) { RationalMatrix d = get(DAOModuleFlow.dstratOrbits82(M, v(k))); row(d, 5030, k, cnt[k], cnt[k], 1, 1, cnt[k], 1, gen[k], 1); }
        for (int k = 6; k <= 9; k++) row(get(DAOModuleFlow.dstratOrbits82(M, v(k))), 5035, k, cnt[10 - k], cnt[10 - k], 1, 1);
        RationalMatrix kr = get(DAOModuleFlow.dstratOrbits82(M, v(20))); row(kr, 5036, 5, 5, 1);
        row(get(DAOModuleFlow.dstratOrbits82(M, v(11))), 5038, 1, 55, 2, 1); row(get(DAOModuleFlow.dstratOrbits82(M, v(12))), 5038, 2, 1485, 5, 1);
        row(get(DAOModuleFlow.dstratOrbits82(M, v(21))), 5037, 2, 7, 10, 1);
        rejects("mode", () -> get(DAOModuleFlow.dstratOrbits82(M, v(10))));
    }

    @Test public void blockCTauPairingAndTransport() {                                            // T5041-T5058
        RationalMatrix p = get(DAOModuleFlow.tauPairing82(M, v(0))); row(p, 5042, 15, 15, 3, 1);
        for (int i : rows(p, 15042)) if (p.get(i, 2).toString().equals("1")) { assertEquals("radical = N", "1", p.get(i, 7).toString()); assertEquals("perfect", "1", p.get(i, 9).toString()); assertEquals("reverse = transpose", "1", p.get(i, 10).toString()); }
        RationalMatrix e = get(DAOModuleFlow.tauPairing82(M, v(1))); row(e, 25044, 28, 0, 0, 1);                // dual obstruction: Hom_h(L_x/N, L_y/N) = 0, Hom_h(L_x/N, (L_y/N)*) = 1
        for (int i : rows(e, 15044)) assertEquals("equivariant", "1", e.get(i, 2).toString());
        RationalMatrix t = get(DAOModuleFlow.tauTransport82(M, v(0))); for (int i : rows(t, 5049)) assertEquals("transport defined iff N equal", "1", t.get(i, 5).toString());
        for (int i : rows(t, 15049)) assertEquals("equivariant same-type map exists iff N equal", t.get(i, 5).toString(), t.get(i, 6).toString());
        RationalMatrix h = get(DAOModuleFlow.tauTransport82(M, v(1))); row(h, 5055, 24, 24, 1); row(h, 15055, 1, 1, -1, 1, 1);
    }

    @Test public void blockDSelectorAndCurie() {                                                  // T5061-T5083
        RationalMatrix s = get(DAOModuleFlow.selectorGrammar82(M, v(0)));
        rowAt(s, 5062, 0, 56, 3, 50083, 3318, 60, 128); row(s, 5064, 7, 0, 0, 0, 1, 4);
        assertEquals("Gamma classes", "7", s.get(rows(s, 5062).get(0), 8).toString()); assertEquals("all separated", s.get(rows(s, 5062).get(0), 9).toString(), s.get(rows(s, 5062).get(0), 10).toString());
        row(get(DAOModuleFlow.selectorGrammar82(M, v(2))), 5083, 8, 0, 1, 1);
        row(get(DAOModuleFlow.selectorGrammar82(M, v(1))), 5082, 0);
        RationalMatrix c = get(DAOModuleFlow.curieSelector82(M, v(0))); row(c, 5066, 35, 25, 1); row(c, 5067, 7, 1, 4);
        RationalMatrix r = get(DAOModuleFlow.curieSelector82(M, v(1))); row(r, 5070, 28, 28);
    }

    @Test public void blockEFamilies() {                                                          // T5086-T5107
        RationalMatrix z = get(DAOModuleFlow.spinZ4Anomaly82(M, v(0))); row(z, 5094, 1, 1, 1, 1, 1, 1, 16);
        RationalMatrix a = get(DAOModuleFlow.spinZ4Anomaly82(M, v(1))); row(a, 5097, 15, 1, 1);
        for (int m = 0; m <= 6; m++) rowAt(a, 25098, m, m, m, 1, 1, 0);                                       // d0 = m mod 16 for every m: no count selected
        row(a, 5099, 1, 16, 0);
        RationalMatrix b = get(DAOModuleFlow.familyCensus82(M, v(0))); row(b, 15088, 2, 2, -2, 1, -1, -1); row(b, 5088, 1, 0);
        RationalMatrix f = get(DAOModuleFlow.familyCensus82(M, v(1))); row(f, 5086, 7, 5, 0); row(f, 5104, 1, 1, 1);
    }

    @Test public void blockFGHGraphGateMcdt() {                                                    // T5115-T5154
        RationalMatrix g = get(DAOModuleFlow.typedGraph82(M, v(0, 0)));
        long[] t = {1452, 3260, 94, 0, 44, 4, 88, 0, 12}; for (int j = 0; j < t.length; j++) assertEquals("typed graph column " + j, String.valueOf(t[j]), g.get(0, j).toString());
        RationalMatrix r = get(DAOModuleFlow.typedGraph82(M, v(2, 0)));
        for (int j = 0; j < 6; j++) assertEquals("regression column " + j, "0", r.get(0, j).toString()); assertEquals("1", r.get(0, 6).toString()); assertEquals("0", r.get(0, 7).toString());
        RationalMatrix au = get(DAOModuleFlow.structGate82(M, v(0))), all = get(DAOModuleFlow.structGate82(M, v(1))), tau = get(DAOModuleFlow.structGate82(M, v(6))), z4 = get(DAOModuleFlow.structGate82(M, v(7)));
        for (int i = 0; i < 4; i++) for (int s = 1; s <= 15; s++) assertEquals("author BLOCKED", "6", au.get(i, s).toString());
        for (int s = 1; s <= 15; s++) assertEquals("P7 all-extensions CONDITIONAL", "1", all.get(1, s).toString());
        for (int s : new int[]{1, 2, 3, 4, 5, 7}) assertEquals("NTS + tau transport recovers selection components", "1", tau.get(1, s).toString());
        for (int s = 1; s <= 15; s++) assertEquals("NTS + Spin-Z4 alone derives nothing on P7", "6", z4.get(1, s).toString());
        RationalMatrix ac = get(DAOModuleFlow.gateAntichain82(M, v(7))); rowAt(ac, 12, 0, 20, 6, 0, 2, 0, 1, 1, 0, 0); rowAt(ac, 18, 0, 1, 1, 1, 0, 0, 0, 0, 0, 0);
        RationalMatrix pc = get(DAOModuleFlow.premiseClasses82(M, v(0)));
        long[] e = {94, 34, 48, 10, 2, 0, 6, 0, 4, 1, 0, 1, 1, 1, 0}; for (int j = 0; j < e.length; j++) assertEquals("premise classes column " + j, String.valueOf(e[j]), pc.get(0, j).toString());
        RationalMatrix m0 = get(DAOModuleFlow.mcdtEndpoint82(M, v(0))); long[] mc = {20, 12, 2, 3, 0, 8, 0, 12, 12}; for (int j = 0; j < mc.length; j++) assertEquals("MCDT column " + j, String.valueOf(mc[j]), m0.get(0, j).toString());
        RationalMatrix m2 = get(DAOModuleFlow.mcdtEndpoint82(M, v(2))); long[] ep = {1, 1, 1, 0, 0}; for (int j = 0; j < ep.length; j++) assertEquals("MCDT endpoint column " + j, String.valueOf(ep[j]), m2.get(0, j).toString());
        assertEquals("TARGET_SHAPED", Session82Premises.classOf("X.SPINZ4.P7")); assertEquals("GENERIC", Session82Premises.classOf("X.CITED_GR_CLASS.P7"));
        rejects("query", () -> get(DAOModuleFlow.typedGraph82(M, v(3, 0))));
    }

    @Test public void mutationTests() {                                                           // T5160
        Session71TypedGraph g = Session82TypedGraph.spec(); Set<String> E = g.enabled(1);
        Set<String> noTau = new HashSet<>(Session82StructGate.ntsPlusPublic("X.TAU_TRANSPORT.P7")); noTau.remove("X.N_DIST.P7"); assertTrue("tau transport without N-DIST does not select", g.eval(noTau).status("P7.L4.tau_route82") > 1);
        Set<String> noZ4 = new HashSet<>(E); noZ4.remove("X.SPINZ4.P7"); assertTrue("Spin-Z4 route needs its premise", g.eval(noZ4).status("P7.L5.s6_completew_z4_82") > 1);
        assertTrue("k = 5 special strata OPEN: full D-STRAT not derived", g.eval(E).status("P7.DSTRAT82_FULL") > 1 && g.eval(E).status("P7.DSTRAT82") == 0);
        Set<String> noCite = new HashSet<>(E); noCite.remove("X.CITED_GR_CLASS.P7"); assertTrue("k = 3, 4 completeness needs the cited classification", g.eval(noCite).status("P7.DSTRAT82_K34") > 1);
        assertTrue("no Session 82 premise adopted", Session82Premises.isNew("X.SPINZ4.P7") && !g.author().contains("X.SPINZ4.P7") && !g.author().contains("X.TAU_TRANSPORT.P7"));
        for (TreeSet<String> part : Session82StructGate.pmin("P7.STRUCT82.GATE")) assertFalse("new S82 routes are never minimal", part.contains("X.TAU_TRANSPORT.P7") || part.contains("X.CURIE.P7") || part.contains("X.SPINZ4.P7"));
    }
}
