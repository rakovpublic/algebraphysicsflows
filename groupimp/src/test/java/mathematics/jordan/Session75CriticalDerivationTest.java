package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.topology.Session71StructGate;
import mathematics.topology.Session71TypedGraph;
import mathematics.topology.Session75StructGate;
import mathematics.topology.Session75TypedGraph;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 75 (T3811-T3980) focused test (fast exact checks). Every operation is called through its registered Algebra -&gt; AlgebraFlow transfer
 * (DAOModuleFlow, "CCDRFinitePath.*-75"). Block B (gated nativeness of X22 / X23a / X23b, every-edge, triangles, vertex stars, refinement, q polarisation),
 * Block C (isotropic decomposition, separator, PR-DT-5 structure, PR-DT-6, missing partner), Block D (PR-SH-3 trace, vacuum stabiliser), Block E-G (Z6 on W + A0,
 * anomalies, breaking chain, rank-3 route, KD taste, spin lift, PR-P9-N7), Block H (typed graph v10, STRUCT75 gate, author adoption AD-2, no double counting).
 */
public class Session75CriticalDerivationTest {
    static final ConcreteMathematics M = math();

    @Test public void blockBGatedNativeness() {                                               // T3826-T3830, T3835, T3836-T3837, T3839
        for (int n = 1; n <= 4; n++) row(get(DAOModuleFlow.whitneyProvenance75(M, v(n))), 3826, n, n + 1, 1, 1);
        RationalMatrix a = get(DAOModuleFlow.affineGeodesic75(M, v(0)));
        row(a, 3827, 21, 22, 1, 0, 8, 1); row(a, 3839, 10, 39, 8, 1, 1);
        RationalMatrix s = get(DAOModuleFlow.saturationPurity75(M, v(0)));
        row(s, 3828, 3, 1, 1, 1, 10, 1, 1, 8); row(s, 3829, 1, 324, 42, 1, 8);
        RationalMatrix q = get(DAOModuleFlow.qPolarisation75(M, v(0)));
        row(q, 3836, 1, 1, 1, 1, 1, 1, 1); row(q, 3837, 1, 5, 5, 5, 1, 3, 1, 324, 324, 324);
        row(get(DAOModuleFlow.edgeSelection75(M, v(3, 3))), 3835, 3, 3, 4, 6, 4, 0);
        rejects("", () -> get(DAOModuleFlow.edgeSelection75(M, v(1, 3))));
    }

    @Test public void blockBEdgesTrianglesStars() {                                           // T3830-T3834
        row(get(DAOModuleFlow.everyEdge75(M, v(0))), 3830, 18, 324, 324, 324, 42, 42, 240, 240, 1);
        RationalMatrix e = get(DAOModuleFlow.everyEdge75(M, v(1)));
        row(e, 3830, 3, 2, 1, 2599, 2592, 1354, 2592, 0); rowAt(e, 3830, 4, 4, 3, 1, 1920367, 1920360, 640415, 1920360, 0);
        row(get(DAOModuleFlow.everyEdge75(M, v(2))), 3831, 512, 122, 122, 8, 90, 24, 1, 24, 12, 8);
        row(get(DAOModuleFlow.everyEdge75(M, v(3))), 3834, 1, 2, 1, 0, 6, 5, 0, 1);
        RationalMatrix st = get(DAOModuleFlow.vertexStar75(M, v(0)));
        row(st, 3832, 0, 0, 24, 12, 0, 1, 25); rowAt(st, 3832, 1, 1, 1, 12, 12, 1, 1, 13); rowAt(st, 3832, 3, 2, 2, 6, 6, 0, 0, 7); rowAt(st, 3832, 6, 9999, 1, 0);
        RationalMatrix gl = get(DAOModuleFlow.vertexStar75(M, v(1)));
        row(gl, 3833, 3, 3, 66553, 44, 0, 3, 24); rowAt(gl, 3833, 1, 4, 3, 1920367, 70, 0, 3, 24); rowAt(gl, 3833, 2, 0, 11);
    }

    @Test public void blockCIsotropicSeparatorPortal() {                                       // T3851-T3859
        RationalMatrix i = get(DAOModuleFlow.isotropicDecomposition75(M, v(0)));
        row(i, 3851, 3, 2, 0, 2, 0, 1); rowAt(i, 3851, 1, -3, 2, 2, 0, 0, 1); rowAt(i, 3851, 2, -2, 3, 0, 0, 0, 3); rowAt(i, 3851, 3, 2, 3, 3, 3, 3, 0);
        row(i, 13851, 5, 5, 3, 1, 1, 1, 1, 1);
        RationalMatrix s = get(DAOModuleFlow.separatorAlgebra75(M, v(0)));
        row(s, 3852, 3, 0, "1/2", "1/4", "1/4"); rowAt(s, 3852, 1, -3, "1/2", 0, "1/4", "1/4"); rowAt(s, 3852, 2, -2, 0, 0, 0, 0); rowAt(s, 3852, 3, 2, "1/2", "1/2", 0, 1);
        row(s, 13852, 1, 1, 1, 1, 6, 4);
        RationalMatrix k = get(DAOModuleFlow.portalKappa75(M, v(0))); row(k, 3853, 4, 1, 1, "1/4"); row(k, 3855, 1, 1, 4);
        RationalMatrix m = get(DAOModuleFlow.missingPartner75(M, v(0))); rowAt(m, 3859, 2, 3, 0, 0, 0, 3, 0);
        RationalMatrix p = get(DAOModuleFlow.pseudoGoldstone75(M, v(0)));
        row(p, 3857, 19, 19, 0, 0, 3, 0, 0, 0, 3, 3); row(p, 3858, 0, 0, 0); row(p, 3866, 45, 45);
    }

    @Test public void blockDTraceAndVacuum() {                                                 // T3882-T3892
        RationalMatrix t = get(DAOModuleFlow.sh3Trace75(M, v(0)));
        for (int j = 0; j < 4; j++) rowAt(t, 3882, j, new long[]{3, -3, -2, 2}[j], "8/9", "4/81", "2/729");
        row(t, 13882, 1, 1, 0, 0);
        RationalMatrix vac = get(DAOModuleFlow.vacuumStabiliser75(M, v(0)));
        row(vac, 3887, 3, 9, 3, 12, 3); rowAt(vac, 3887, 2, -2, 7, 5, 12, -2); row(vac, 13892, 1, 1, 1, 0);
    }

    @Test public void blocksEFGGroupFamiliesPaths() {                                          // T3905-T3953
        RationalMatrix z = get(DAOModuleFlow.z6Kernel75(M, v(0))); row(z, 3905, 6, 1, 10, 1, 1); row(z, 3906, 12, 13, 1, 0);
        row(get(DAOModuleFlow.anomaly75(M, v(0))), 3933, 0, 0, 0, 0, 0, 4, 1, 1);
        RationalMatrix b = get(DAOModuleFlow.breakingChain75(M, v(0))); row(b, 3944, 0, 45, 24, 12, 9, 21, 12, 3); rowAt(b, 3944, 1, 1, 46, 25, 13, 10, 21, 12, 3);
        RationalMatrix r = get(DAOModuleFlow.rank3Route75(M, v(0))); rowAt(r, 3924, 2, 2, 16, 1); row(r, 3924, 0, 16, 0); row(r, 13924, 0);
        row(get(DAOModuleFlow.taste75(M, v(0))), 3921, 16, 16, 4, 1, 2, 0, 1, 0);
        row(get(DAOModuleFlow.spinLift75(M, v(2))), 3946, 2, "5/4", "3/4", 1, 1, 0, 1);
        row(get(DAOModuleFlow.p9N775(M, v(6))), 3953, 6, 924, 2, "160/11", 4, 10, 16, 0, 3);           // reproduces the Session 74 N = 6 census input
        row(get(DAOModuleFlow.p9N775(M, v(7))), 3953, 7, 1716, 2, 21, 4, 20, 18, 0, 3);
    }

    @Test public void blockHTypedGraphV10AndStruct75() {                                      // T3816, T3848, T3966-T3968
        RationalMatrix g = get(DAOModuleFlow.typedGraph75(M, v(0, 0)));
        for (int j = 0; j < 8; j++) assertEquals(Rational.of(new long[]{862, 1646, 52, 0, 44, 4, 79, 1}[j]), g.get(0, j));   // 0 violations; one authorised change (X23a.P7)
        assertEquals(Collections.singletonMap("X.X23a.P7", "OPEN->CONDITIONAL"), Session75TypedGraph.changed(0));
        assertTrue(Session75TypedGraph.changed(1).isEmpty());
        RationalMatrix x = get(DAOModuleFlow.typedGraph75(M, v(2, 0))); row(x, 4, 1, 1, 1, 0, 0, 0, 0, 0);
        for (int p : new int[]{1, 7, 8, 9}) { RationalMatrix s = get(DAOModuleFlow.structGate75(M, v(p, 0))); assertEquals(Rational.of(2), s.get(11, 1)); assertEquals(Rational.of(11), s.get(11, 2)); }
        RationalMatrix p7x = get(DAOModuleFlow.structGate75(M, v(7, 1)));
        assertEquals(Rational.of(2), p7x.get(0, 1)); assertEquals(Rational.of(2), p7x.get(1, 1)); assertEquals(Rational.of(3), p7x.get(10, 1)); assertEquals(Rational.of(2), p7x.get(11, 1));
        Session71TypedGraph tg = Session75TypedGraph.spec(); Session71TypedGraph.Eval ev = tg.eval(tg.enabled(1));
        Map<String, String> wit = new TreeMap<>(Session72Witness.witnesses()), cmp = new TreeMap<>(); cmp.put("S1", wit.get("S1")); wit.put("S1", "tampered");
        Session71StructGate.Row bad = Session75StructGate.evaluate(tg, ev, "P7", wit, cmp); assertEquals(2, bad.comps[0].comparatorCode); assertTrue(bad.blocking.contains("S1"));
    }
}
