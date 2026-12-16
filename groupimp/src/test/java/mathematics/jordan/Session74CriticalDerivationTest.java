package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.Session71StructGate;
import mathematics.topology.Session71TypedGraph;
import mathematics.topology.Session74StructGate;
import mathematics.topology.Session74TypedGraph;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 74 (T3641-T3810) focused test (fast exact checks; the P1 stack runs standalone). Every operation is called through its registered
 * Algebra -&gt; AlgebraFlow transfer (DAOModuleFlow, "CCDRFinitePath.*-74"). Block B (gated foundations), Block C (pure-spinor cone, point + line
 * stabilisers, PR-P7/P8/P9-LIN, overlap), Block D/E (statistics-consistent spectral triple, PR-SH-2, PR-DT-3, Yukawa CG), Block F (families),
 * Block G (boundary, PR-P1-BR2), Block H (typed graph v9, STRUCT74, statistics exclusion, gate semantics with tampered witness / missing comparator).
 */
public class Session74CriticalDerivationTest {
    static final ConcreteMathematics M = math();
    static RationalVector q(String... x) { Rational[] r = new Rational[x.length]; for (int i = 0; i < x.length; i++) r[i] = parse(x[i]); return new RationalVector(r); }

    @Test public void blockBGatedFoundations() {                                              // T3656-T3667
        RationalMatrix k = get(DAOModuleFlow.kdWValued74(M, v(1, 3, 2)));
        row(k, 3656, 2, 6, 14, 8, 448, 0); row(k, 3657, 0, 1, 0, 46, 0, 1); row(k, 3658, 1, 1, 0, 2, 32, 0, 0, 8, 6);
        RationalMatrix s = get(DAOModuleFlow.kdWValued74(M, v(2, 0, 0)));
        row(s, 3656, 4, 10, 35, 60, 55, 20, 2880, 0); row(s, 3658, 1, 0, 0, 1, 0, 2, 32, 0, 0, 15, 20);
        row(get(DAOModuleFlow.kdBackground74(M, v(2, 1))), 3659, 2, 1, 48, 1, 46, 2, 74, "6665/32", 64, 0, 1);
        row(get(DAOModuleFlow.reggeHolonomy74(M, v(1, 2))), 3660, 1, 2, 5, "5/3", "-4/3", "-4/3", "5/3", 1, 1, "10/3", 0, 1);
        RationalMatrix r = get(DAOModuleFlow.reductionResidual74(M, v(3, 2))); row(r, 3662, 14, 8, 0, 4, 0, 4, 0, 0, 1); row(r, 3663, 25, 12, 14, 13);
        RationalMatrix e = get(DAOModuleFlow.edgeFrameTransport74(M, v(1, 0))); row(e, 3664, 1, 0, 3, 0, 1, 1, 0, 1, 2, 1, 17); row(e, 3665, 1, 1, 12, 1, 26);
        RationalMatrix c = get(DAOModuleFlow.cfsSpinW74(M, v(3))); row(c, 3666, 3, 11, 11, 11, 6, 48, 57, "411/11", 0, 0); row(c, 3667, 3, 2, 13, 0, 1);
        rejects("", () -> get(DAOModuleFlow.kdWValued74(M, v(1, 9, 2))));
    }

    @Test public void blockCConeLineAndStabilisers() {                                        // T3681-T3686, T3694
        RationalMatrix p = get(DAOModuleFlow.pureSpinorCone74(M, v(0)));
        row(p, 3681, 5, 0, 5, 11, 11, 224, 224, 1, 5, 1); row(p, 3682, 224, 224, 1, 1, 1, 1, 1, 8, 1, 8, 0); row(p, 3694, 11, 10, 4, 8, 1);
        row(get(DAOModuleFlow.pointLineStabiliser74(M, v(9))), 3684, 9, 12, 12, 1, 11, 1);           // so(10): exact point + projective line = g''
        row(get(DAOModuleFlow.pointLineStabiliser74(M, v(2))), 3684, 2, 13, 12, 0, 11, 2);           // k: g'' + u(1)
    }

    @Test public void blockCPathRules() {                                                     // T3688-T3698, T3700-T3701 (PR-P7/P9/P8-LIN)
        RationalMatrix w = get(DAOModuleFlow.lineInConeP774(M, v(3, 2, 1)));
        row(w, 3688, 1, 7, 27, 7, 20, 0, 0, 1, 1); row(w, 3693, 3, 2, 1, 6, 2599, 2592, 1354, 2592, 0);
        row(get(DAOModuleFlow.lineInConeP774(M, v(3, 2, 2))), 3688, 2, 7, 49, 7, 20, 10, 12, 0, 1);   // geodesic interpolation admits every relation
        row(get(DAOModuleFlow.lineInConeP974(M, v(3))), 3696, 3, 84, 3, "25/11", 0, 3, 6, 0, 3);
        row(get(DAOModuleFlow.lineInConeP874(M, v(1))), 3698, 1, 4, 3, 0, 439, 432, 432, 0, 1);
        row(get(DAOModuleFlow.overlapFrustration74(M, v(1, 2))), 3700, 1, 2, 343, 1, 2, 0, 0, 2, 4);
    }

    @Test public void blockDESpectralTripleActionDoubletTripletYukawa() {                     // T3711-T3740
        RationalMatrix t = get(DAOModuleFlow.spectralTripleSc74(M, v(0)));
        row(t, 3711, 32, 0, 1, 1, 0); row(t, 3712, 3, 0, 0, 12, 0, 72); row(t, 3713, 1, 1, 1, 6); row(t, 3714, 0, 16, 0, 1); row(t, 3715, 0, 0, 0, 1); row(t, 3716, 0, 0, 1);
        RationalMatrix a = get(DAOModuleFlow.spectralActionSc74(M, v(0)));
        rowAt(a, 3718, 4, 5, 1, "8/9", "2/81", "1/1458"); rowAt(a, 3718, 5, 6, 4, "8/9", "2/81", "1/1458"); row(a, 3719, 1, "2/81", 2, 1, 1, 0, 1, 1, 1); row(a, 3720, 17, 29, 17, 1);
        RationalMatrix d = get(DAOModuleFlow.dtJointPeirce74(M, v(0)));
        rowAt(d, 3733, 0, 3, 2, 0, "1/2", 1); rowAt(d, 3733, 2, -2, 3, 0, 0, 1); row(d, 3734, 4, 2, 0, 0, 0, 0, 0); rowAt(d, 3732, 2, 3, "9/20", "9/20", "7/10", "7/10");
        rowAt(d, 3736, 2, 1, 1, "-1/4", "-1/4", 0, -1, 1); row(d, 3737, 4, 1);
        RationalMatrix y = get(DAOModuleFlow.yukawaCG74(M, v(0)));
        row(y, 3739, 9, 4, 5, 0); for (int i : rows(y, 3740)) { assertEquals(Rational.ONE, y.get(i, 6)); assertEquals(Rational.ONE, y.get(i, 7)); }
    }

    @Test public void blockFGFamiliesBoundaryBridge() {                                       // T3751-T3753, T3771-T3774
        for (int i : rows(get(DAOModuleFlow.families74(M, v(1))), 3751)) assertEquals(Rational.ZERO, get(DAOModuleFlow.families74(M, v(1))).get(i, 3));
        row(get(DAOModuleFlow.families74(M, v(2))), 3752, 10, 120, 120, 0, 5, 4, -1, -1);
        RationalMatrix b = get(DAOModuleFlow.p1Boundary74(M, v(1))); rowAt(b, 3774, 3, 1, 3, 0, 1, 0, 0, 1, 2, 0, 1); rowAt(b, 3774, 4, 1, 9, 0);
        RationalMatrix br = get(DAOModuleFlow.p1BridgeExt74(M, q("5", "3/4")));
        rowAt(br, 3771, 0, 1, -12, -3, -1, 1, 1); rowAt(br, 3771, 1, 4, 12, 0, 1, 0, 0, 0, 2, 0); rowAt(br, 3771, 2, 5, 0, 1, 1, 0, 1); row(br, 3772, 1, 2, 2, 1, 0, 2, 2, 2, 0, 0);
    }

    @Test public void blockHTypedGraphV9AndStruct74() {                                       // T3801-T3803
        RationalMatrix g = get(DAOModuleFlow.typedGraph74(M, v(0, 0)));
        for (int j = 0; j < 8; j++) assertEquals(Rational.of(new long[]{783, 1432, 50, 0, 44, 4, 92, 1}[j]), g.get(0, j));   // 0 violations; Session 73 statuses unchanged
        assertEquals(0, Session74TypedGraph.statisticsLeaks());
        for (int p : new int[]{1, 7, 8, 9}) { RationalMatrix s = get(DAOModuleFlow.structGate74(M, v(p, 0))); assertEquals(Rational.of(2), s.get(11, 1)); assertEquals(Rational.of(11), s.get(11, 2)); }
        RationalMatrix p7x = get(DAOModuleFlow.structGate74(M, v(7, 1))), p8x = get(DAOModuleFlow.structGate74(M, v(8, 1)));
        assertEquals(Rational.of(2), p7x.get(0, 1)); assertEquals(Rational.of(2), p7x.get(1, 1));             // P7 S1, S2 CONDITIONAL (X22, X23a, X23b)
        assertEquals(Rational.of(3), p8x.get(0, 1)); assertEquals(Rational.of(2), p7x.get(11, 1));            // P8 S1 NO_GO; gate stays BLOCKED
        Session71TypedGraph tg = Session74TypedGraph.spec(); Session71TypedGraph.Eval ev = tg.eval(tg.enabled(1));
        Map<String, String> wit = new TreeMap<>(Session72Witness.witnesses()), cmp = new TreeMap<>(); cmp.put("S1", wit.get("S1")); wit.put("S1", "tampered");
        Session71StructGate.Row bad = Session74StructGate.evaluate(tg, ev, "P7", wit, cmp); assertEquals(2, bad.comps[0].comparatorCode); assertTrue(bad.blocking.contains("S1"));
        Session71StructGate.Row none = Session74StructGate.evaluate(tg, ev, "P7", Session72Witness.witnesses(), new TreeMap<>()); assertEquals(3, none.comps[0].comparatorCode); assertEquals(2, none.outcome);
    }
}
