package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.topology.Session71StructGate;
import mathematics.topology.Session71TypedGraph;
import mathematics.topology.Session76StructGate;
import mathematics.topology.Session76TypedGraph;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 76 (T3981-T4150) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow transfer (DAOModuleFlow, "CCDRFinitePath.*-76").
 * Block B (invariant algebra, kinetic sign, boundedness, purity vacuum, strip vacua under PR-ACT-1, no-link portal, Hessian, accidental symmetry), Block C (torsors,
 * groupoid, Wilson, covariant portal PR-DT-8b), Block D (anti-splitting PR-REG-1, protected kernel PR-DT-7, carriers), Blocks E-G (Yukawa CG, group stabiliser,
 * family routes, PR-P9-N8), Block H (typed graph v11, STRUCT76 gate, no Session 75 status change, comparator tamper detection).
 */
public class Session76CriticalDerivationTest {
    static final ConcreteMathematics M = math();

    @Test public void blockBInvariantAlgebraKineticBoundedness() {                            // T3996, T3998, T3999
        RationalMatrix a = get(DAOModuleFlow.invariantAlgebra76(M, v(0)));
        row(a, 3996, 1, 16, 16, 0, 1, 1, 10, 0);
        row(a, 13996, "45/16", "9/4", 2, 10, 126, 1, 120, 1, 126, 10, 0);
        row(a, 23996, 3, 2, 0, 80, 1, 1, 2, 19, 15);
        row(a, 33996, 2, 1, 54, 1, 1, 2, 16, 144, 2, 2, 1);
        RationalMatrix k = get(DAOModuleFlow.kineticForm76(M, v(3, 3, 5, 4)));
        row(k, 3998, 3, 3, "1/2", "3/4", "3/8", 1, 8, 1, 1); row(k, 14015, "1/2", "3/4", 1);
        rejects("", () -> get(DAOModuleFlow.kineticForm76(M, v(3, 3, 1, 4))));                    // alpha = 1/4 <= 1/2: weights not positive
        RationalMatrix b = get(DAOModuleFlow.boundedness76(M, v(60)));
        row(b, 3999, 8, 1, 12, 12, 60, 60); row(b, 13999, 1, 8, 0);
    }

    @Test public void blockBPurityHessianSymmetry() {                                          // T4000, T4001, T4006, T4007, T4009
        RationalMatrix p = get(DAOModuleFlow.purityVacuum76(M, v(0)));
        row(p, 4000, 18, 18, 1, 1, 24, 25, 1, 21); row(p, 14001, 12, 0, 0, 1); row(p, 24009, 0, "-1/4", 1);
        RationalMatrix h = get(DAOModuleFlow.selectorHessian76(M, v(0)));
        for (int i = 0; i < 3; i++) rowAt(h, 4006, i, i, 5, 21, 21, 1, 1, 11, 10);
        row(get(DAOModuleFlow.accidentalSymmetry76(M, v(320))), 4007, 320, 46, 46, 1, 1, 256, 10);
    }

    @Test public void blockBStripVacua() {                                                     // T4002, T4010, T4011 (PR-ACT-1)
        row(get(DAOModuleFlow.stripVacua76(M, v(3, 3, 0, 5, 4))), 4002, 3, 3, 0, 17, 0, 16, null, 1, 1, 21, 0, 0, 0, 1, 1, 0, 0);
        row(get(DAOModuleFlow.stripVacua76(M, v(3, 3, 1, 5, 4))), 4002, 3, 3, 1, 17, -42, null, null, 1, 0, 7, 0, 14, 0, 2, 1, 0, 0);
        row(get(DAOModuleFlow.stripVacua76(M, v(3, 3, 2, 5, 4))), 4002, 3, 3, 2, 17, -18, 1, "3/2", 1, 0, 3, 0, 0, 18, 2, 0, 0, 1);
        row(get(DAOModuleFlow.stripVacua76(M, v(3, 3, 4, 5, 4))), 4002, 3, 3, 4, 17, -21, null, "3/8", 1, 0, 0, 21, 0, 0, 3, 1, 0, 0);
        row(get(DAOModuleFlow.stripVacua76(M, v(4, 3, 0, 5, 4))), 4002, 4, 3, 0, 17, 0, 16, null, 1, 1, 30, 0, 0, 0, 1, 1, 0, 0);
        row(get(DAOModuleFlow.stripVacua76(M, v(4, 3, 1, 5, 4))), 4002, 4, 3, 1, 17, -63, null, null, 1, 0, 10, 0, 20, 0, 2, 1, 0, 0);
    }

    @Test public void blockBPortalNoLink() {                                                   // T4003, T4004, T4005
        RationalMatrix p = get(DAOModuleFlow.portalNolink76(M, v(0)));
        row(p, 4003, "1/4", "1/4", 0, 0, "-1/4", 2, 0, 0, 0); row(p, 14004, 0, 0, 2); row(p, 24005, 2, 3, 0);
    }

    @Test public void blockCTorsorGroupoidWilson() {                                           // T4026-T4033
        RationalMatrix t = get(DAOModuleFlow.torsor76(M, v(0)));
        row(t, 4026, 10, 1, 1, 13, 13, 12, 33, 21, 12, 1, 1, 1); row(t, 14026, 9, 1, 17); row(t, 24032, 33, 13, 1);
        RationalMatrix g = get(DAOModuleFlow.groupoid76(M, v(0)));
        row(g, 4027, 1, 1, 1, 1, 1, 1, 1); row(g, 14029, 1, 1, 1, 1, 0, 8, -6); row(g, 24033, 1, 1);
        row(get(DAOModuleFlow.wilson76(M, v(0))), 4028, 1, "8/5", 1, 1, "2/5", 1, "1/2", 0);
        row(get(DAOModuleFlow.covariantPortal76(M, v(10))), 4031, 1, 10, 10, 0, 1, "1/4", "1/4", 0, 0, -1);
    }

    @Test public void blockDAntiSplittingCarriers() {                                          // T4051-T4058
        RationalMatrix a = get(DAOModuleFlow.antiSplitting76(M, v(0)));
        rowAt(a, 4051, 4, 4, "1/4", "1/4", 0, 0); rowAt(a, 4051, 5, 5, "1/4", "1/4", 0, 1); rowAt(a, 4051, 6, 6, "-1/2", "-1/2", 0, 0);
        row(a, 14051, 4, 4, 1, 1); row(a, 24052, 1, 1, 1, 1, 1, 1, 1);
        RationalMatrix k = get(DAOModuleFlow.protectedKernel76(M, v(0)));
        row(k, 4053, 3, 0, 0, 3, 0, 1); row(k, 14054, 0, 11, 3, 0, 1, 6, 0, 1, 0, 2, 0, 0, 3, 0, 1, 1);
        RationalMatrix c = get(DAOModuleFlow.carriers76(M, v(0)));
        row(c, 4055, 1, 6, 3, 0, 0, 6, 14, 6, 0, 0, 3, 6, 1, 1, 33); row(c, 14056, 1, 10, 16, 3, 4); row(c, 24058, 11, 1);
    }

    @Test public void blocksEFGYukawaGroupFamiliesP9() {                                       // T4076-T4103, T4126
        RationalMatrix y = get(DAOModuleFlow.yukawaCg76(M, v(0)));
        row(y, 14076, 9, 84, 1, 1); row(y, 24077, 8, 8, 1, 8, 8, 1); row(y, 34079, 5, 1, 1, 1); row(y, 44080, 1, 0);
        rowAt(y, 4076, 7, 1, 1, -2, 6, 6, 3, 3, 96);
        RationalMatrix s = get(DAOModuleFlow.groupStabiliser76(M, v(0)));
        row(s, 4078, 13, 12, 1, 11, 1, 2, 1, 12, 6, 1); row(s, 14081, 2, 3, 1); row(s, 24083, 4, 1);
        RationalMatrix f = get(DAOModuleFlow.familyRoutes76(M, v(1)));
        row(f, 4096, 248, 0, 112, 136, 8, 8, 1, 0); row(f, 14098, 14, 6, 1, 8, 8, 0, 1); row(f, 24099, 0, 1); row(f, 34103, 4, 1);
        row(get(DAOModuleFlow.p9N876(M, v(7))), 4126, 7, 1716, 2, 21, 4, 20, 18, 0, 3);              // reproduces Session 75 PR-P9-N7
        row(get(DAOModuleFlow.p9N876(M, v(8))), 4126, 8, 3003, 1, "623/22", 3, 13, 12, 0, 3);
        rejects("", () -> get(DAOModuleFlow.p9N876(M, v(9))));
    }

    @Test public void blockHTypedGraphV11AndStruct76() {                                      // T4017, T4136, T4138
        RationalMatrix g = get(DAOModuleFlow.typedGraph76(M, v(0, 0)));
        for (int j = 0; j < 8; j++) assertEquals(Rational.of(new long[]{940, 1864, 53, 0, 44, 4, 78, 0}[j]), g.get(0, j));   // 0 violations, no Session 75 status change
        assertTrue(Session76TypedGraph.changed(0).isEmpty()); assertTrue(Session76TypedGraph.changed(1).isEmpty());
        row(get(DAOModuleFlow.typedGraph76(M, v(2, 0))), 4, 1, 1, 1, 0, 0, 0, 0, 0);
        for (int p : new int[]{1, 7, 8, 9}) { RationalMatrix s = get(DAOModuleFlow.structGate76(M, v(p, 0))); assertEquals(Rational.of(2), s.get(11, 1)); assertEquals(Rational.of(11), s.get(11, 2)); }
        RationalMatrix p7x = get(DAOModuleFlow.structGate76(M, v(7, 1)));
        assertEquals(Rational.of(2), p7x.get(0, 1)); assertEquals(Rational.of(2), p7x.get(9, 1)); assertEquals(Rational.of(3), p7x.get(10, 1)); assertEquals(Rational.of(2), p7x.get(11, 1));
        Session71TypedGraph tg = Session76TypedGraph.spec(); Session71TypedGraph.Eval ev = tg.eval(tg.enabled(1));
        Map<String, String> wit = new TreeMap<>(Session72Witness.witnesses()), cmp = new TreeMap<>(); cmp.put("S1", wit.get("S1")); wit.put("S1", "tampered");
        Session71StructGate.Row bad = Session76StructGate.evaluate(tg, ev, "P7", wit, cmp); assertEquals(2, bad.comps[0].comparatorCode); assertTrue(bad.blocking.contains("S1"));
    }
}
