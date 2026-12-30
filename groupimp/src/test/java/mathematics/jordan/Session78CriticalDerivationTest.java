package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.topology.Session71StructGate;
import mathematics.topology.Session71TypedGraph;
import mathematics.topology.Session78StructGate;
import mathematics.topology.Session78TypedGraph;
import org.junit.Test;

import java.util.*;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 78 (T4321-T4490, structural mode AD-13, close-out of S74-S78) focused test. Every operation is called through its registered Algebra -&gt; AlgebraFlow
 * transfer (DAOModuleFlow, "CCDRFinitePath.*-78"). Blocks A/B (line constancy PR-LINE-2, line-stabiliser conventions, octonionic unit PR-OCT-1, maximal isotropy /
 * fold PR-MAXISO-1 / PR-FOLD-1), Block C (Whitney transport PR-WPT-1), Block D (selector normal carrier PR-NM-1, AD-14), Blocks E/F (fermionic MAP PR-KD-1,
 * family routes PR-FAM-78), Block H (typed graph v13, STRUCT78 gate). The [4,4] line-constancy strip (mode 2, ~4 min) is evidence only and not run here.
 */
public class Session78CriticalDerivationTest {
    static final ConcreteMathematics M = math();

    @Test public void streamedCentraliserIntersectsRealAndImaginaryEquationsExactly() {
        mathematics.numbers.RationalComplex[][] diagonal = {{Qi.ONE, Qi.ZERO}, {Qi.ZERO, Qi.ZERO}};
        mathematics.numbers.RationalComplex[][] upper = {{Qi.ZERO, Qi.ONE}, {Qi.ZERO, Qi.ZERO}};
        mathematics.numbers.RationalComplex[][] imaginaryUpper = {{Qi.ZERO, Qi.I}, {Qi.ZERO, Qi.ZERO}};
        List<mathematics.numbers.RationalComplex[][]> basis = Arrays.asList(Qi.identity(2), diagonal, upper, imaginaryUpper);
        List<Rational[]> onlyDiagonal = Session77Spine.coeffCentraliser(basis, Collections.singletonList(diagonal));
        assertEquals(2, onlyDiagonal.size());
        assertArrayEquals(new Rational[]{Rational.ONE, Rational.ZERO, Rational.ZERO, Rational.ZERO}, onlyDiagonal.get(0));
        assertArrayEquals(new Rational[]{Rational.ZERO, Rational.ONE, Rational.ZERO, Rational.ZERO}, onlyDiagonal.get(1));
        for (List<mathematics.numbers.RationalComplex[][]> of : Arrays.asList(Arrays.asList(diagonal, upper), Arrays.asList(upper, diagonal))) {
            List<Rational[]> intersection = Session77Spine.coeffCentraliser(basis, of);
            assertEquals(1, intersection.size());
            assertArrayEquals(onlyDiagonal.get(0), intersection.get(0));
        }
    }

    @Test public void sparseCommutantMatchesDirectDenseEquations() {
        RationalComplex[][] a = {{Qi.ONE, Qi.I}, {Qi.ZERO, Qi.ZERO}};
        RationalComplex[][] b = {{Qi.ZERO, Qi.ZERO}, {Qi.ONE, Qi.I}};
        assertEquals(4, Session77Spine.commutantDim(Collections.emptyList(), 2));
        for (List<RationalComplex[][]> ops : Arrays.asList(Collections.singletonList(a), Arrays.asList(a, b), Arrays.asList(b, a))) {
            RationalComplex[][] direct = Qi.zero(4 * ops.size(), 4);
            for (int k = 0; k < ops.size(); k++) for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) {
                RationalComplex[][] basis = Qi.zero(2, 2);
                basis[i][j] = Qi.ONE;
                RationalComplex[][] image = Qi.commutator(basis, ops.get(k));
                for (int r = 0; r < 2; r++) for (int s = 0; s < 2; s++) direct[4 * k + 2 * r + s][2 * i + j] = image[r][s];
            }
            assertEquals(4 - Qi.rank(direct), Session77Spine.commutantDim(ops, 2));
        }
    }

    @Test public void blockALineConstancy() {                                                    // T4336, T4337, T4349, T4350
        RationalMatrix c = get(DAOModuleFlow.lineConstancy78(M, v(0)));
        row(c, 4336, 3, 3, 9, 42061, 39365, 37068, 0, 0, 0, 1, 9, 3069);                           // 0 line-constancy violations
        row(c, 14336, 4, 3, 12, 1193953, 1064233, 997928, 0, 1352, 1352, 2, 12, 88092);             // multi-line only through equal-label edges
        row(c, 4337, 1, 5, 17); row(c, 4350, 5, 4, 20, 3486784401L, 0);
        RationalMatrix r = get(DAOModuleFlow.lineConstancy78(M, v(1)));
        row(r, 34337, 12, 144, 144, 1, 40, 40); row(r, 4349, 39365, 39365, 39365, 39365);
        rejects("mode", () -> get(DAOModuleFlow.lineConstancy78(M, v(3))));
    }

    @Test public void blockALineStabiliserConventions() {                                        // T4338, T4340, T4331, T4332
        row(get(DAOModuleFlow.lineStabiliser78(M, v(0))), 4338, 15, 16, 14, 1, 2, 11, 3, 3, 8, 1, 1, 1, 1, 0, 1);
        RationalMatrix d = get(DAOModuleFlow.lineStabiliser78(M, v(1)));
        row(d, 14338, 0, 2, 0, 0, "3/8", 1); row(d, 14339, 0, 2, 0, "3/8", 0, -1); row(d, 14340, 0, 6, "2/3", 0, "3/8", "-1/3"); row(d, 14341, 0, 6, "2/3", "3/8", 0, "1/3");
        row(d, 15338, 1, 4, 0, "3/8", "3/8", 0); row(d, 15339, 1, 3, "2/3", 0, 0, "-2/3"); row(d, 15340, 1, 3, "2/3", 0, 0, "2/3");
        RationalMatrix y = get(DAOModuleFlow.lineStabiliser78(M, v(2)));
        row(y, 4340, 1, -1, "1/2", 0, 1, 0, "1/2", 1, 1, "-1/2", 1); row(y, 14340, 2, 1, 1, 1);     // Y = -T3R + (B-L)/2 (S70 normalisation)
        RationalMatrix s = get(DAOModuleFlow.lineStabiliser78(M, v(3)));
        long[][] conv = {{24, 25}, {25, 26}, {15, 16}, {12, 13}, {13, 14}, {13, 14}, {11, 12}, {12, 13}};
        for (int i = 0; i < 8; i++) row(s, 4332 + 10000 * i, i + 1, conv[i][0], conv[i][1]);
        row(s, 94332, 12, 1, 1, 1, 1);
    }

    @Test public void blockAOctonionUnit() {                                                     // T4339, T4346, T4352
        RationalMatrix o = get(DAOModuleFlow.octonionUnit78(M, v(0)));
        row(o, 4339, 3, 6, 1, 2, 1, 1, 1); row(o, 14339, 2, 1, 1, 1, 1, 1, 13, 1);
        row(get(DAOModuleFlow.octonionUnit78(M, v(1))), 24339, 1, 1, 12, 0, 12, 1, 0, 0, 1, 11, 1, 0, 1);   // DVT-2: Stab(n, l) != g''
        row(get(DAOModuleFlow.octonionUnit78(M, v(2))), 4346, 10, 90, 90, 8, 8, 1, 1, 10);
        RationalMatrix c = get(DAOModuleFlow.octonionUnit78(M, v(3)));
        row(c, 4352, 1, 2); for (int m = 2; m <= 5; m++) row(c, 14352 + 1000 * m, m, 1 << m, 1 << (m - 1), 1 << (m - 1), 1, 1, 1, 2, 1);
    }

    @Test public void blockBMaxisoAndFold() {                                                    // T4341, T4342, T4343, T4344
        RationalMatrix a = get(DAOModuleFlow.maxisoFold78(M, v(0)));
        row(a, 4341, 16, 30, 30, 1, 14, 12, 12, 32, 1, 0); row(a, 14341, 2, 3, 2, 1, 1);
        RationalMatrix b = get(DAOModuleFlow.maxisoFold78(M, v(1)));
        row(b, 4342, 14, 3, 1, 13, 13, 1, 13, 26, 25);                                             // X-P max 14 by 3 sets, X-L max 13 by 13 sets: not unique
        row(b, 15342, 1, 13, 13, 14, 13, 13); row(b, 16342, 2, 51, 6, 10, 7, 9); row(b, 17342, 3, 63, 5, 8, 7, 7); row(b, 24342, 262144, 1024, 1024, 262144);
        RationalMatrix f = get(DAOModuleFlow.maxisoFold78(M, v(2)));
        row(f, 4343, 1, 36, 0); row(f, 14343, 2, 14, 2, 1, 0, 0, 0, 1); row(f, 24343, 3, 12, 0, 0, 1, 0); row(f, 4344, 1, 3, 1, 0, 1, -1);
    }

    @Test public void blockCWhitneyTransport() {                                                 // T4366-T4377
        row(get(DAOModuleFlow.whitneyTransport78(M, v(0))), 4366, 13, 33, 33, 33, 33, 0, 0, 0, 0, 1, 1, 0, 0, 2, 13, 13, 13);
        RationalMatrix p = get(DAOModuleFlow.whitneyTransport78(M, v(1)));
        row(p, 4367, 6, 5, 1, 1, 1, 0, 1, 1); row(p, 4375, 1, 1, 39365);
        RationalMatrix g = get(DAOModuleFlow.whitneyTransport78(M, v(2)));
        row(g, 4368, 2, 1, 1, 1, 1, 2, 0, 1, 0, 1); row(g, 4376, 1, 1);
        RationalMatrix h = get(DAOModuleFlow.whitneyTransport78(M, v(3)));
        row(h, 4369, 13, 13, 1, 1, 1, 0, 0, 0, 1, 1, 1); row(h, 14369, 1, "1/18", 1, "3/46", 1);   // fixed-line holonomy depends on the form
        row(h, 4371, 33, 2, 3, 30, 1); row(h, 4373, 216, 216, 1, 1); row(h, 4377, 0, 0, 0, 0, 0, 0, 1);
    }

    @Test public void blockDSelectorNormalCarrier() {                                            // T4391-T4402
        RationalMatrix a = get(DAOModuleFlow.selectorNormal78(M, v(0)));
        row(a, 4391, 16, 1, 1, 0, 11); row(a, 4392, 11, 11, 1, 5, 1, 0, 1, 5, 1, 1, 1); row(a, 4397, 21, 22, 1);
        RationalMatrix d = get(DAOModuleFlow.selectorNormal78(M, v(1)));
        row(d, 14393, 0, 2, 0, "3/8", -3, 0); row(d, 14394, 0, 3, "2/3", 0, 2, "2/3");             // q-image: H_d-like doublet + triplet
        row(d, 15393, 1, 1, 0, 0, 0, 1); row(d, 15394, 1, 1, 0, 0, 6, 1); row(d, 15395, 1, 3, "2/3", 0, -4, "-1/3"); row(d, 15396, 1, 6, "2/3", "3/8", 1, "1/3");
        row(d, 16393, 2, 2, 0, "3/8", -3, -1, 0); row(d, 16394, 2, 3, "2/3", 0, 2, "-1/3", "-1/2");  // quotient: L-like doublet + d^c-like triplet
        row(d, 4393, 1, -3, 1, 1, 2, 0, 0, 1, 1); row(d, 4398, 3, 7, 1, 0, "-1/2");
        RationalMatrix b = get(DAOModuleFlow.selectorNormal78(M, v(2)));
        row(b, 4395, 2, 1, 1, 1, 2, 1, 1); row(b, 4394, 1, 1, 0, 1, 1, 0); row(b, 4399, 1, 1, 5, 2, 1); row(b, 4402, 0, 6, 1, 0);
    }

    @Test public void blockEFFermionicMapAndFamilies() {                                         // T4416-T4421, T4436-T4441
        RationalMatrix m = get(DAOModuleFlow.fermionicMap78(M, v(0)));
        row(m, 4416, 6, 2, 3, 1, 1, 5, 10, 3); row(m, 4417, 32, 15, 0, 8, 8, 0, 32, 10, 1, 0, 1); row(m, 4418, 0, 0, 1, 0);
        row(get(DAOModuleFlow.fermionicMap78(M, v(1))), 4421, 4, 12, 2, 32, 16, 64, 1);
        RationalMatrix f = get(DAOModuleFlow.familyRoutes78(M, v(0)));
        row(f, 4436, 4, 0, 0, 1); row(f, 4437, 0, 3, 1, 2, 2, 1, 2, 2, 1, 2, 0); row(f, 4438, 3, 1, 0, 1);
        for (int d = -3; d <= 3; d++) row(f, 4441 + 1000 * (d + 3), d, Math.max(0, d + 1), Math.max(0, -d - 1));
        rejects("mode", () -> get(DAOModuleFlow.familyRoutes78(M, v(1))));
    }

    @Test public void blockHTypedGraphV13AndStruct78() {                                        // T4336, T4372, T4400, T4419, T4439, T4471
        RationalMatrix g = get(DAOModuleFlow.typedGraph78(M, v(0, 0)));
        for (int j = 0; j < 8; j++) assertEquals(Rational.of(new long[]{1091, 2304, 61, 0, 44, 4, 79, 0}[j]), g.get(0, j));   // 0 violations, no Session 77 status change
        assertTrue(Session78TypedGraph.changed(0).isEmpty());
        row(get(DAOModuleFlow.typedGraph78(M, v(2, 0))), 4, 1, 1, 1, 1, 1, 1, 1, 6, 0, 0, 0, 0, 0, 0, 1);
        for (int p : new int[]{1, 7, 8, 9}) { RationalMatrix s = get(DAOModuleFlow.structGate78(M, v(p, 0))); assertEquals(Rational.of(2), s.get(11, 1)); assertEquals(Rational.of(11), s.get(11, 2)); }
        Session71TypedGraph tg = Session78TypedGraph.spec(); Session71TypedGraph.Eval x = tg.eval(tg.enabled(1));
        assertEquals(new TreeSet<>(Arrays.asList("X20.P7:SCENARIO", "X22_BG.P7:SCENARIO")), x.tags("P7.L4.s11_bg78"));   // AD-14: S11-ALG via X22-BG is CONDITIONAL_ON[X22-BG, X20]
        assertEquals(4, x.status("SHARED.cfg_nogo78")); assertEquals(4, x.status("SHARED.holonomy78")); assertEquals(4, x.status("SHARED.family78")); assertEquals(4, x.status("SHARED.kd_map78"));
        assertEquals(1, x.status("P7.STRUCT78.S10"));
        Session71TypedGraph.Eval ev = tg.eval(tg.enabled(1));
        Map<String, String> wit = new TreeMap<>(Session72Witness.witnesses()), cmp = new TreeMap<>(); cmp.put("S1", wit.get("S1")); wit.put("S1", "tampered");
        Session71StructGate.Row bad = Session78StructGate.evaluate(tg, ev, "P7", wit, cmp); assertEquals(2, bad.comps[0].comparatorCode); assertTrue(bad.blocking.contains("S1"));
    }
}
