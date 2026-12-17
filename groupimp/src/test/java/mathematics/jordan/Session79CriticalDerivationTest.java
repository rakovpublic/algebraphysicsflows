package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.topology.Session71TypedGraph;
import mathematics.topology.Session79Premises;
import mathematics.topology.Session79StructGate;
import mathematics.topology.Session79TypedGraph;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static mathematics.jordan.Session77Base.*;
import static org.junit.Assert.*;

/**
 * Session 79 (T4491-T4660, structural mode AD-13, decisive structural SM derivation) focused test. Every operation is called through its registered
 * Algebra -&gt; AlgebraFlow transfer (DAOModuleFlow, "CCDRFinitePath.*-79"). Blocks A/B (pure subspaces, N-DIST PR-NDIST-1, global group, independence PR-IND-1),
 * Block C (S10-ALG / S10-COMP, PR-S10A-1), Block D (SEL-B, normal carrier, S9-ALG, S11-ALG, Yukawa space), Blocks E/F (X-TENSOR, MAP-L, families),
 * Block H (typed graph v14, gate antichains, premise classes PR-TS-1 / AD-22) and the pure-plane and Majorana mutation tests.
 */
public class Session79CriticalDerivationTest {
    static final ConcreteMathematics M = math();

    @Test public void blockAPureSubspaces() {                                                    // T4507, T4518
        RationalMatrix p = get(DAOModuleFlow.pureSubspaces79(M, v(0)));
        row(p, 4507, 16, 1, 80, 10, 11, 2); row(p, 14507, 56, 5, 16, 40, 0, 1, 15, 1); row(p, 24507, 5, 4, 6, 1);
        row(get(DAOModuleFlow.pureSubspaces79(M, v(1))), 34507, 0, 8, 3, 1, 1, 1, 9, 13, 1);
        rejects("mode", () -> get(DAOModuleFlow.pureSubspaces79(M, v(2))));
    }

    @Test public void blockBNdistCountermodelAndLineConstancy() {                               // T4506, T4508, T4510, T4518-T4520
        RationalMatrix n = get(DAOModuleFlow.ndistTest79(M, v(0)));
        rowAt(n, 4506, 0, 3, 3, 9, 21, 12, 1, 1, 1, 1, 3, 6, 9, 0, 0); rowAt(n, 4506, 1, 4, 3, 12, 30, 18, 1, 1, 1, 1, 3, 6, 12, 0, 0); rowAt(n, 4506, 2, 4, 4, 16, 40, 24, 1, 1, 1, 1, 3, 6, 16, 0, 0);
        RationalMatrix e = get(DAOModuleFlow.ndistTest79(M, v(1)));                               // exhaustive 8-label alphabet on [3,3] (~25 s)
        row(e, 4508, 1, 1, 1, 1, 1, 1, 2); row(e, 14508, 8, 402, 0, 0, 1118688, 1, 0);
        row(get(DAOModuleFlow.ndistTest79(M, v(2))), 4519, 1, 4, 1, 1, 0, 1);
        row(get(DAOModuleFlow.ndistTest79(M, v(3))), 4520, 0, 6, 1, 1, 1, 1);
    }

    @Test public void blockBGlobalGroupAndIndependence() {                                      // T4509, T4512-T4516
        RationalMatrix g = get(DAOModuleFlow.globalGroup79(M, v(0)));
        row(g, 4512, 5, 4, 8, 4, 1, 1, 1, 0, 6, 6, 1, 0); row(g, 4513, 2, 1, 1, 1, 1, 1);
        RationalMatrix c = get(DAOModuleFlow.globalGroup79(M, v(1)));
        row(c, 14514, -4, 3); row(c, 14517, 1, 6); row(c, 14519, 6, 1); row(c, 24514, -3, 2); row(c, 24517, 3, 2);
        row(c, 4514, 1, 6, 1, 1); row(c, 4516, 0, 0, 0, 0, 0, 4, 1); row(c, 14512, 1, 25, 24, 13, 12, 1, 11);
        RationalMatrix ind = get(DAOModuleFlow.premiseIndependence79(M, v(0)));
        for (int i = 0; i <= 5; i++) row(ind, 4509 + 10000 * i, i, 1, 1, 1);
    }

    @Test public void blockCGaugeStructureAndS10Comp() {                                         // T4536-T4545, T4539
        RationalMatrix g = get(DAOModuleFlow.gaugeStructure79(M, v(0)));
        row(g, 4538, 1, 1, 1, 1, 12, 11, 12); row(g, 14538, 1, 1, 1, 36); row(g, 4543, 9, 21, 12, 107, 252, 145, 1); row(g, 4544, 1, 4);
        RationalMatrix h = get(DAOModuleFlow.gaugeStructure79(M, v(1))); row(h, 4540, 1, 1, 1, 1); row(h, 4536, 0, 0, 1, 1); row(h, 4537, 1, 1, 1, 1);
        RationalMatrix s = get(DAOModuleFlow.s10Comp79(M, v(0)));
        row(s, 4539, 13, 33, 2, 16, 2, 2, 1, 1); for (int i = 0; i < 6; i++) rowAt(s, 14539, i, i, null, null, 1, 1); row(s, 24539, 1, 1, 1);
    }

    @Test public void blockDSelbNormalCarrierS9S11Yukawa() {                                    // T4561-T4573
        row(get(DAOModuleFlow.selbNormal79(M, v(0))), 4561, 216, 1, 1, 0, 2, 1, 0, 0, 1);
        RationalMatrix n = get(DAOModuleFlow.selbNormal79(M, v(1))); row(n, 4562, 11, 5, 2, 2, 1, 1); row(n, 14562, 0, "3/8", -3, 2); row(n, 24562, "2/3", 0, 2, 3);
        RationalMatrix q = get(DAOModuleFlow.selbNormal79(M, v(2))); row(q, 4564, 9, 1, 1, 8, 10, 3, 1, 3, 2, 1, 1);
        long[][] spec = {{-3, 1}, {-2, 3}, {-1, 3}, {0, 2}, {1, 3}, {2, 3}, {3, 1}}; for (int i = 0; i < 7; i++) row(q, 14573 + 10000 * i, spec[i][0], spec[i][1]);
        row(get(DAOModuleFlow.selbNormal79(M, v(3))), 4565, 3, 1, 1, 1, 1);
        RationalMatrix y = get(DAOModuleFlow.yukawaSpace79(M, v(0))); row(y, 4563, 8, 4, 4, 9, 5, 4, 1, 1);
        int nN = 0, nB = 0; for (int j = 0; j < 9; j++) { List<Integer> r = rows(y, 14563 + 10000 * j); assertEquals(1, r.size()); if (y.get(r.get(0), 1).signum() == 0) nN++; else nB++; }
        assertEquals(4, nN); assertEquals(5, nB);                                                   // 4 channel pairs for N_e, 5 for the conjugate
    }

    @Test public void blockEFXtensorMapLFamilies() {                                            // T4586-T4589, T4594, T4606-T4609
        row(get(DAOModuleFlow.xtensorChirality79(M, v(0))), 4586, 32, 1, 0, 0, 1, 1, 1);
        row(get(DAOModuleFlow.xtensorChirality79(M, v(1))), 4587, 1, 1, 1, 1, 1, 0, 1, 0);
        row(get(DAOModuleFlow.xtensorChirality79(M, v(2))), 4589, 3, 1, 2, 1, 0, 1, 3);
        RationalMatrix f = get(DAOModuleFlow.familyIndex79(M, v(0))); row(f, 4607, 1, 0, 1, 1920, 34, 6, 6, 6, 2); row(f, 4606, 1, 1);
    }

    /** Pure-plane mutation: the moment-curve labels satisfy A1 + N-DIST and violate A3; tilting the plane weight off the e1, e2 annihilator breaks A1; line labels satisfy A3. */
    @Test public void mutationPurePlane() {                                                     // T4506, T4507, T4528, T4531
        Session79Selection.Sx s = Session79Selection.strip(3, 3);
        List<RationalComplex[]> x = Session79Selection.momentLabels(s.V);
        assertTrue(Session79Selection.a1(s, x)); assertTrue(Session79Selection.ndist(s, x)); assertFalse(Session79Selection.a3(s, x)); assertFalse(Session79Selection.tcoll(s, x));
        List<RationalComplex[]> l = Session79Selection.lineLabels(s.V); assertTrue(Session79Selection.a1(s, l)); assertTrue(Session79Selection.a3(s, l));
        boolean[][] z = Session79Selection.zeroGraph(); Session73Pairs.Frame fr = F(); int i0 = Session79Selection.idx(fr.e1), i8 = Session79Selection.idx(fr.e2); int bad = -1;
        for (int c = 0; c < 16 && bad < 0; c++) if (c != i0 && c != i8 && !(z[c][i0] && z[c][i8])) bad = c;
        RationalComplex[] wb = Session79Selection.W().get(bad); List<RationalComplex[]> m = new ArrayList<>();
        for (int u = 0; u < s.V; u++) m.add(add(fr.e1, sc(fr.e2, C(u + 1)), sc(wb, C((long) (u + 1) * (u + 1)))));
        assertFalse(Session79Selection.a1(s, m));
    }

    /** Majorana mutation: the g''-invariant form on W is symmetric (Sym^2: 1, Lambda^2: 0); the Lorentz form on S_L is antisymmetric; k admits none. */
    @Test public void mutationMajorana() {                                                      // T4594, T4601
        List<RationalComplex[][]> g = F().c.gDoublePrime;
        assertEquals(1, Session79Fermion.formDim(g, 1, null)); assertEquals(0, Session79Fermion.formDim(g, -1, null)); assertEquals(0, Session79Fermion.formDim(F().c.k, 1, null));
        List<RationalComplex[][]> lo = Session79Fermion.lorentz(1, 0); assertEquals(0, Session79Fermion.formDim(lo, 1, null)); assertEquals(1, Session79Fermion.formDim(lo, -1, null));
    }

    @Test public void blockHTypedGraphV14GateAndPremiseClasses() {                              // T4500-T4503, T4628-T4648
        RationalMatrix g = get(DAOModuleFlow.typedGraph79(M, v(0, 1)));
        assertEquals(Rational.of(66), g.get(0, 2)); assertEquals(Rational.ZERO, g.get(0, 3)); assertEquals(Rational.of(44), g.get(0, 4)); assertEquals(Rational.ZERO, g.get(0, 7));   // 0 violations, 0 pre-79 status changes
        row(get(DAOModuleFlow.typedGraph79(M, v(2, 1))), 0, 0, 0, 0, 0, 0);                             // regression + antichain consistency all zero (first column is #mismatch = 0)
        RationalMatrix nts = get(DAOModuleFlow.structGate79(M, v(2)));
        row(nts, 7, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5);                                                   // P7: every component UNDERDETERMINED in the NTS column
        row(get(DAOModuleFlow.structGate79(M, v(1))), 7, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1);             // all extensions: CONDITIONAL
        row(get(DAOModuleFlow.structGate79(M, v(4))), 7, 1, 1, 1, 1, 1, 6, 1, 1, 1, 1, 1, 6);             // NTS + A3: all but S6 CONDITIONAL
        RationalMatrix a = get(DAOModuleFlow.gateAntichain79(M, v(7)));
        for (int s = 1; s <= 11; s++) { if (s == 6) row(a, 6, 1, 2, 0, 1, 0, 1, 1); else row(a, s, null, null, 0, 1, 1, 0, 1); }
        row(get(DAOModuleFlow.premiseClasses79(M, v(0))), 66, 30, 24, 10, 2, 0, 3, 0, 0, 1, 1, 1);           // first column (#EXT 66) is the row key
        assertEquals("TARGET_SHAPED", Session79Premises.classOf("X.T_COLL.P7")); assertEquals("GENERIC", Session79Premises.classOf("X.SEL_B.P7")); assertEquals("AUTHOR_DEFINITION", Session79Premises.classOf("X.X23a.P7"));
        Session71TypedGraph tg = Session79TypedGraph.spec(); Session71TypedGraph.Eval x = tg.eval(tg.enabled(1));
        assertEquals(3, x.status("SHARED.x14_content75_gap79")); assertEquals(4, x.status("SHARED.ndist_route79")); assertEquals(4, x.status("SHARED.s10comp79")); assertEquals(4, x.status("SHARED.mapl79")); assertEquals(4, x.status("SHARED.family79"));
        assertTrue(Session79TypedGraph.antichains().nts("P7.STRUCT79.GATE").isEmpty()); assertEquals(5, Session79StructGate.status("P7.STRUCT79.GATE", 2));
    }
}
