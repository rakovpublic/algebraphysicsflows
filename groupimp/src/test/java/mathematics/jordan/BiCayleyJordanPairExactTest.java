package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.RationalComplex;
import org.junit.Test;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 69 Block D (T2861-T2895) and the bi-Cayley / control parts of Block E (T2896-T2900, T2906-T2913), through the registered
 * ExceptionalJordanPair(Q(i)) operations. Representation-theoretic matches are checks only, not physical derivations.
 */
public class BiCayleyJordanPairExactTest {
    static final ConcreteMathematics M = math();

    @Test public void biCayleyPairAndHermitianTriple() {                            // T2861-T2872
        RationalMatrix p = get(DAOModuleFlow.ejpPairCertificate(M, v(3)));
        row(p, 2801, 16, 16); row(p, 2807, 8192);
        rowAt(p, 2809, 0, 1, 1048576, 0); rowAt(p, 2809, 1, -1, 1048576, 0);
        row(p, 2811, 46); row(p, 2818, 1, 0); row(p, 2824, 1, 1);
        JordanPairStructure bc = ExceptionalJordanPairs.biCayleyPair();
        long[] h = bc.hermitianIdentity(20000); assertEquals(0, h[1]); assertEquals(19785, h[0]);
        assertEquals(32, JordanPairStructure.realGram(bc.traceGram()).length);
    }

    @Test public void literalColumnReadingIsACounterexample() {                     // T2863-T2865 (FALSIFIED reading kept as regression)
        RationalMatrix p = get(DAOModuleFlow.ejpPairCertificate(M, v(4)));
        rowAt(p, 2809, 0, 1, 1048576, 100800); rowAt(p, 2809, 1, -1, 1048576, 245952, -1, 0, 1, 0, 2, 12);
        row(p, 2811, -1); row(p, 2818, 1, 1344); row(p, 2824, 1, 0);
    }

    @Test public void minimalTripotentsPeirceAndColinearity() {                     // T2828, T2829, T2882-T2886
        for (int code : new int[]{1, 2, 4, 5}) {
            RationalMatrix e = get(DAOModuleFlow.ejpPeirceCertificate(M, v(3, code)));
            row(e, 2827, 1); row(e, 2831, 1, 10, 5, 0); row(e, 2884, 0, 1);
        }
        RationalMatrix one = get(DAOModuleFlow.ejpPeirceCertificate(M, v(3, 3)));
        row(one, 2831, 8, 8, 0, 0); row(one, 2884, 0, 0);
        RationalMatrix f = get(DAOModuleFlow.ejpFrameCertificate(M, v(3)));
        row(f, 2829, 2, 2, 1, 0, 8, 8); row(f, 2885, 0, 10);
        JordanPairStructure bc = ExceptionalJordanPairs.biCayleyPair();
        RationalComplex[] e1 = Session69Certificates.tripotent(3, 1), e2 = Session69Certificates.tripotent(3, 2);
        JordanTripleAnalysis.Peirce p1 = JordanTripleAnalysis.peirce(bc, e1), p2 = JordanTripleAnalysis.peirce(bc, e2);
        assertArrayEquals(e2, Qi.apply(p1.pHalf, e2)); assertArrayEquals(e1, Qi.apply(p2.pHalf, e1));   // colinear: mutual Peirce-1/2 membership
        RationalComplex[][] g = bc.traceGram();
        assertEquals(0, JordanPairStructure.selfAdjointDefects(p1.p1, g)); assertEquals(0, JordanPairStructure.selfAdjointDefects(p1.pHalf, g)); assertEquals(0, JordanPairStructure.selfAdjointDefects(p1.p0, g));
        assertEquals(0, JordanTripleAnalysis.peirceRuleDefects(bc, p1));
    }

    @Test public void innerStructureIsD5PlusCentreWithCompactForm() {               // T2873-T2878
        RationalMatrix i = get(DAOModuleFlow.ejpInnerStructureCertificate(M, v(3)));
        rowAt(i, 2873, 0, 46, 1, 15180, 0); rowAt(i, 2873, 1, 1, 45, 45, 5);
        row(i, 2874, 1, 405); row(i, 2875, 36, 10, 1, 1);
        RationalMatrix s = get(DAOModuleFlow.ejpSo10SpinorCertificate(M, v(0)));
        rowAt(s, 2874, 0, 45, 0, 45, 5); rowAt(s, 2874, 1, 1, 405);
        row(s, 2877, 12, 12, 6, 6);                                                  // g'' inside so(10); W irreducible (sector graph connected)
        row(s, 2898, 2, 1);                                                          // D5: two 16-dim irreps; only the 10 among dims 2..13
    }

    @Test public void realFormChainHyperchargeRatiosAndZ6Kernel() {                 // T2876, T2879, T2887-T2892
        RationalMatrix c = get(DAOModuleFlow.ejpStandardModelChain(M, v(0)));
        row(c, 2876, 46, 46, 1, 1, 21);
        rowAt(c, 2888, 0, 25, 12, 11, 1, 1, 1);
        row(c, 2890, 6, 1);
        String[][] y = {{"0", "0", "2", "-1/2"}, {"0", "1", "3", "1/3"}, {"1", "0", "3", "-2/3"}, {"1", "1", "6", "1/6"}, {"1", "2", "1", "1"}, {"2", "1", "1", "0"}};
        for (int s = 0; s < 6; s++) rowAt(c, 2879, s, (Object[]) y[s]);
        rowAt(c, 2888, 1, 8, 3, 11);
        int[][] data = {{0, 1, -3}, {2, 0, 2}, {2, 0, -4}, {1, 1, 1}, {0, 0, 6}, {0, 0, 0}};
        for (int s = 0; s < 6; s++) rowAt(c, 2891, s, s, data[s][0], data[s][1], data[s][2]);
        rowAt(c, 2892, 0, 1, 0, 2); rowAt(c, 2892, 1, 2, 0, 2); rowAt(c, 2892, 2, 3, 4, 0);
        row(c, 2889, 6, 1, 6);                                                       // kernel order 6, cyclic, K = 6 (Z6 on the primitive lattice)
    }

    @Test public void tkkOfTheBiCayleyPairIsE6AndTheControlIsCompact() {           // T2896-T2898, T2900
        RationalMatrix t = get(DAOModuleFlow.ejpTkkCertificate(M, v(3)));
        row(t, 2896, 78, 16, 46, 16, 1, 0); row(t, 2897, 76076, 0);
        rowAt(t, 2898, 0, 78, 6); rowAt(t, 2898, 1, 3, 206, 306, 506);
        rowAt(t, 2900, 0, 1, 0, 52, 26, 0, 0); rowAt(t, 2900, 1, -1, 0, 52, 26, 1, 1);
        RationalMatrix m = get(DAOModuleFlow.ejpTkkCertificate(M, v(1, 2, 3)));
        row(m, 2896, 24, 6, 12, 6, 1, 0); row(m, 2897, 2024, 0); rowAt(m, 2898, 0, 24, 4);
        rowAt(m, 2900, 1, -1, 0, 10, 14, 1, 1);
    }
}
