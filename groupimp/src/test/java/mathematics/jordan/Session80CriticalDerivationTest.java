package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.topology.Session71TypedGraph;
import mathematics.topology.Session80Premises;
import mathematics.topology.Session80TypedGraph;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 80 (T4661-T4830, structural mode, AD-23..AD-27) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow
 * transfer (DAOModuleFlow, "CCDRFinitePath.*-80"). Block B (D-STRAT orbit types, PR-DSTRAT-1; Sigma_SM), Block C (selection panel PR-SELP-1, native
 * sources PR-NATSRC-1, portability panel), Block D (sector-wise family schema, anomaly lattice, MULT-F(m), mass bilinears, PR-FAM-80), Block F
 * (projector collapse, PR-PROJ-80), Block H (typed graph v15, STRUCT80 gate, antichains, premise classes PR-TS-1 / PR-GATE-15) and mutation tests.
 */
public class Session80CriticalDerivationTest {
    static final ConcreteMathematics M = math();

    @Test public void blockBPureStrataAndPairs() {                                                // T4681-T4685, T4689
        RationalMatrix d = get(DAOModuleFlow.dstratOrbits80(M, v(0)));
        row(d, 4681, 1, 16, 1, 1, 1, 0); rowAt(d, 4681, 1, 2, 80, 1, 1, 1, 0); rowAt(d, 4681, 2, 3, 160, 1, 1, 1, 0); rowAt(d, 4681, 3, 4, 120, 2, 1, 1, 0); rowAt(d, 4681, 4, 5, 16, 1, 1, 1, 0);
        rowAt(d, 14681, 3, 4, 0, 80, 14, 14, 0); rowAt(d, 14681, 4, 4, 1, 40, 13, 13, 1);                    // k = 4: non-maximal and maximal P^3 orbits
        RationalMatrix p = get(DAOModuleFlow.dstratOrbits80(M, v(1)));
        row(p, 4685, 1, 16, 1, 1, 0, 0); rowAt(p, 4685, 1, 2, 160, 1, 1, 0, 0); rowAt(p, 4685, 2, 3, 480, 1, 1, 0, 0); rowAt(p, 4685, 3, 4, 480, 2, 1, 0, 0); rowAt(p, 4685, 4, 5, 80, 1, 1, 0, 0);
        rowAt(p, 14685, 1, 2, 0, 160, 16, 15, 1); rowAt(p, 14685, 4, 4, 1, 160, 16, 13, 1);                   // pair orbit dim - stratum dim = k - 1
        rejects("mode", () -> get(DAOModuleFlow.dstratOrbits80(M, v(4))));
    }

    @Test public void blockBTorusStableTypesAndModuli() {                                         // T4677-T4679, T4686-T4688
        RationalMatrix t = get(DAOModuleFlow.dstratOrbits80(M, v(2)));
        row(t, 4677, 11, 11, 1024, 34, 6, 28, 11, 1);
        row(t, 14677, 0, 1, 0, 1, 1, 10, 0, 0); rowAt(t, 14677, 7, 7, 4, 3, 1, 10, 16, 1, 0); rowAt(t, 14677, 33, 33, 11, 30, 0, 1, 10, 0, 0);
        RationalMatrix m = get(DAOModuleFlow.dstratOrbits80(M, v(3)));
        row(m, 4678, 24, 11);                                                                       // Levi image of Stab([e1]) in pgl(K/p)
        int[][] exp = {{3, 26, 26, 0, 3, 0, 1}, {4, 31, 31, 0, 3, 0, 1}, {5, 34, 34, 0, 3, 0, 1}, {6, 35, 34, 1, 3, 1, 1}, {7, 34, 34, 0, 3, 0, 1}, {8, 31, 31, 0, 3, 0, 1}, {9, 26, 26, 0, 3, 0, 1}, {10, 19, 19, 0, 3, 0, 1}, {11, 10, 10, 0, 3, 0, 1}};
        for (int i = 0; i < exp.length; i++) { Object[] o = new Object[exp[i].length]; for (int j = 0; j < o.length; j++) o[j] = exp[i][j]; rowAt(m, 14678, i, o); }
    }

    @Test public void blockBSigmaSmMultiple() {                                                   // T4698-T4702
        RationalMatrix s = get(DAOModuleFlow.sigmaSm80(M, v(0)));
        row(s, 4698, 34, 34, 34, 0, 6, 1, 1, 0, 0, 0, 0, 0);
        rowAt(s, 14698, 1, 1, 2, 1, 14, 3, 11, 6, 0, 1, 1, 0, 1);                                          // the line: package 14 / 3 / 11 / 6, chiral, h0 anomaly-free
        for (int i : new int[]{7, 9, 20, 29, 32}) rowAt(s, 14698, i, i, null, null, 14, 3, 11, 6, 0, 1, 1, 0, 2);   // five further types with the line package
        RationalMatrix g = get(DAOModuleFlow.sigmaSm80(M, v(1)));
        row(g, 4701, 14, 2, 16, 12, 6, 0, 1, 4);                                                       // dim h(e1,l) 14; 12 Sigma_SM members, 6 Weyl types; su(2) image 4
    }

    @Test public void blockCSelectionPanel() {                                                     // T4721-T4729
        RationalMatrix s = get(DAOModuleFlow.selectionPanel80(M, v(0)));
        row(s, 4723, 6, 1, 1, 0, 0, 0);
        row(s, 14723, 1, 0, 2, 0, 0, 0); rowAt(s, 14723, 4, 2, 1, 1, 1, 1, 1);                              // SP-1 never selects the line; SP-2 + N-DIST = line = A3
        RationalMatrix w = get(DAOModuleFlow.selectionPanel80(M, v(1)));
        row(w, 4725, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
        row(w, 14725, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 1); rowAt(w, 14725, 2, 2, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1);   // plane: A1, N-DIST, SP-3..6 hold; A3 fails
        RationalMatrix q = get(DAOModuleFlow.selectionPanel80(M, v(2)));
        row(q, 14722, 0, 45, 16, 11, 16, 34, 29, 1, 0, 0); rowAt(q, 14722, 1, 1, 24, 5, 5, 5, 19, 19, 1, 1, 0); rowAt(q, 14722, 5, 5, 79, 27, 17, 27, 62, 52, 0, 0, 0);
    }

    @Test public void blockCNativeSources() {                                                      // T4703, T4740-T4743, T4749
        RationalMatrix n = get(DAOModuleFlow.nativeSources80(M, v(0)));
        row(n, 4703, 1, 1, 4, 0, 0); row(n, 14703, 1, 11, 1, 1, 0); rowAt(n, 14703, 3, 4, 7, 6, 0, 1);
        RationalMatrix c = get(DAOModuleFlow.nativeSources80(M, v(1)));
        row(c, 4743, 1, 1, 0, 0, 0, 0); rowAt(c, 14740, 2, 3, 20, 0, 3, 3, 1);
        row(get(DAOModuleFlow.nativeSources80(M, v(2))), 4749, 1, 1, 1);
    }

    @Test public void blockDFamilyMultiplicityAndMass() {                                          // T4707-T4713, T4735-T4738, T4744-T4754
        RationalMatrix f = get(DAOModuleFlow.familySchema80(M, v(0)));
        row(f, 4707, 6, 1, 6, 1, 1, 9, 1); row(f, 14707, 0, 6, "2/3", "3/8", 1, 1, 0); rowAt(f, 14707, 5, 5, 1, 0, 0, 6, 1, 0); rowAt(f, 24707, 2, 3, 54, 9, 1);
        RationalMatrix a = get(DAOModuleFlow.familySchema80(M, v(1)));
        row(a, 4744, 4, 2, 1, 1, 4, 0, 0); row(a, 34744, 0, 1, 1, 1, 1, 0, 1); row(a, 4753, 1, 1, 0);
        for (int m = 0; m <= 6; m++) rowAt(a, 24752, m, m, 1, 1, 0);
        RationalMatrix b = get(DAOModuleFlow.massBilinear80(M, v(0)));
        row(b, 4735, 1, 1, 0, 1, 6, 15, 1);
    }

    @Test public void blockFProjectorCollapse() {                                                  // T4777-T4787
        row(get(DAOModuleFlow.projectorCollapse80(M, v(0))), 4777, 1, 1, 1, 3, 1, 1, 1, 1, 1, 1);
        row(get(DAOModuleFlow.projectorCollapse80(M, v(1))), 4780, 1, 1, 2, 2, 1);
        row(get(DAOModuleFlow.projectorCollapse80(M, v(2))), 4781, 1, 1, 1, 1);
        row(get(DAOModuleFlow.projectorCollapse80(M, v(3))), 4783, 1, 1, 1, 1, 1);
        row(get(DAOModuleFlow.projectorCollapse80(M, v(4))), 4787, 2, 3, 1, 1);
    }

    @Test public void blockHTypedGraphGateAndClasses() {                                           // T4674, T4758-T4775, T4796-T4815
        RationalMatrix g = get(DAOModuleFlow.typedGraph80(M, v(0, 0)));
        long[] t = {1261, 2770, 78, 0, 44, 4, 84, 0}; for (int j = 0; j < t.length; j++) assertEquals("typed graph column " + j, String.valueOf(t[j]), g.get(0, j).toString());
        RationalMatrix r = get(DAOModuleFlow.typedGraph80(M, v(2, 0)));
        for (int j = 0; j < 6; j++) assertEquals("regression column " + j, "0", r.get(0, j).toString()); assertEquals("1", r.get(0, 6).toString());
        RationalMatrix au = get(DAOModuleFlow.structGate80(M, v(0))), all = get(DAOModuleFlow.structGate80(M, v(1))), nts = get(DAOModuleFlow.structGate80(M, v(2))), a3 = get(DAOModuleFlow.structGate80(M, v(4)));
        for (int i = 0; i < 4; i++) for (int s = 1; s <= 12; s++) assertEquals("author BLOCKED", "6", au.get(i, s).toString());
        for (int s = 1; s <= 12; s++) { assertEquals("P7 all-extensions CONDITIONAL", "1", all.get(1, s).toString()); assertEquals("P7 NTS UNDERDETERMINED", "5", nts.get(1, s).toString()); }
        assertEquals("P7 NTS+A3 S6 BLOCKED", "6", a3.get(1, 6).toString()); assertEquals("P7 NTS+A3 S1 CONDITIONAL", "1", a3.get(1, 1).toString());
        RationalMatrix ac = get(DAOModuleFlow.gateAntichain80(M, v(7)));
        rowAt(ac, 6, 0, 2, 2, 0, 1, 0, 1, 1, 0);                                                             // S6 needs MULT-F(3) or X16
        rowAt(ac, 14, 0, 7, 2, 0, 1, 1, 0, 1, 1);                                                            // D-AX-1F: minimal TARGET_SHAPED = {A3}; SP-2 route present
        rowAt(ac, 15, 0, 1, 0, 1, 0, 0, 0, 0, 0); rowAt(ac, 16, 0, 0, -1, 0, -1, 0, 0, 0, 0);                    // D-STRAT scoped DERIVED; complete classification OPEN
        RationalMatrix pc = get(DAOModuleFlow.premiseClasses80(M, v(0)));
        long[] e = {78, 33, 33, 10, 2, 0, 6, 0, 12, 3, 0, 1, 1, 1}; for (int j = 0; j < e.length; j++) assertEquals("premise classes column " + j, String.valueOf(e[j]), pc.get(0, j).toString());
        assertEquals("GENERIC", Session80Premises.classOf("X.SP_3.P7")); assertEquals("TARGET_SHAPED", Session80Premises.classOf("X.SP_6.P7")); assertEquals("TARGET_SHAPED", Session80Premises.classOf("X.F_ALIGN.P7"));
        rejects("query", () -> get(DAOModuleFlow.typedGraph80(M, v(3, 0))));
    }

    @Test public void mutationRemovingTargetShapedPremisesBlocksSelection() {                      // T4719-T4721, T4810
        Session71TypedGraph g = Session80TypedGraph.spec(); Set<String> E = g.enabled(1);
        assertTrue(g.eval(E).status("P7.L4.sp2_route80") <= 1); assertEquals(6, g.eval(E).status("P7.L4.sp_generic_route80"));
        Set<String> generic = new HashSet<>(); for (String x : E) if (!"TARGET_SHAPED".equals(Session80Premises.classOf(x))) generic.add(x);
        assertTrue("selection without TARGET_SHAPED premises must fail", g.eval(generic).status("P7.L4.selection_chain80") > 1);
        generic.add("X.SP_2.P7"); assertTrue("SP-2 with the GENERIC N-DIST restores selection (relabelling of A3)", g.eval(generic).status("P7.L4.selection_chain80") <= 1);
        Set<String> noMult = new HashSet<>(E); noMult.remove("X.MULT_F_3.P7"); noMult.remove("X.X16.P7"); assertTrue(g.eval(noMult).status("P7.STRUCT80.S6") > 1);
    }
}
