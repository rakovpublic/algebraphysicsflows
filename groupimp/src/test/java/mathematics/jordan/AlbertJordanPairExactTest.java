package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import org.junit.Test;

import java.util.Arrays;

import static mathematics.jordan.Session69Rows.*;
import static org.junit.Assert.*;

/**
 * Session 69 Block C (T2836-T2860) and the Albert parts of Block E (T2859, T2896-T2904): every certificate is computed by the registered
 * ExceptionalJordanPair(Q(i)) operations through DAOModuleFlow; values are exact.
 */
public class AlbertJordanPairExactTest {
    static final ConcreteMathematics M = math();

    @Test public void realAlbertBasisAxioms() {                                         // T2836, T2837
        Rational[][][] c = ExceptionalJordanPairs.albertConstants();
        Rational[] one = new Rational[27]; Arrays.fill(one, Rational.ZERO); one[0] = one[1] = one[2] = Rational.ONE;
        for (int i = 0; i < 27; i++) {
            Rational[] e = new Rational[27]; Arrays.fill(e, Rational.ZERO); e[i] = Rational.ONE;
            assertArrayEquals(e, ExceptionalJordanPairs.jordan(one, e));
            for (int j = 0; j < 27; j++) assertArrayEquals(c[i][j], c[j][i]);
        }
    }

    @Test public void albertPairAndHermitianTriple() {                                 // T2838, T2839, T2845, T2846, T2847
        RationalMatrix p = get(DAOModuleFlow.ejpPairCertificate(M, v(2)));
        row(p, 2801, 27, 27); row(p, 2807, 39366);
        rowAt(p, 2809, 0, 1, 14348907, 0); rowAt(p, 2809, 1, -1, 14348907, 0);
        row(p, 2811, 79); row(p, 2818, 1, 0); row(p, 2824, 1, 1);
        JordanPairStructure a = ExceptionalJordanPairs.albertPair();
        assertEquals(54, JordanPairStructure.realGram(a.traceGram()).length);          // 27 complex = 54 rational coordinates
    }

    @Test public void literalMatrixFormulaIsFalsifiedAsWritten() {                   // T2844, T2863 (counterexamples kept)
        RationalMatrix l = get(DAOModuleFlow.ejpLiteralFormulaAudit(M, v(0)));
        row(l, 2844, 10206, 1512, 0, 4, 5, 15);
        row(l, 2863, 1048576, 245952, 0, 1, 0, 2, 12);
    }

    @Test public void albertPeirceFrameAndRank() {                                    // T2829-T2832, T2848-T2851, T2855, T2856
        RationalMatrix e = get(DAOModuleFlow.ejpPeirceCertificate(M, v(2, 0)));
        row(e, 2827, 1); row(e, 2831, 1, 16, 10, 0); row(e, 2884, 0, 1);
        RationalMatrix f = get(DAOModuleFlow.ejpFrameCertificate(M, v(2)));
        row(f, 2829, 3, 3, 1, 0, 27, 0);
        RationalMatrix r = get(DAOModuleFlow.ejpAlbertRankCertificate(M, v(0)));
        row(r, 2849, 10, 16, 1, 1, 0);                                              // real L_E00: eigenvalues 0,1/2,1 with dims 10,16,1
        row(r, 2856, 3654, 0, 3, 0);                                                // cubic identity, degree 3: rank 3
        row(r, 2851, 55, 0, 1, 2, 2);                                               // Peirce-0 corner H2(O): closed, rank 2
    }

    @Test public void peirceProjectorsAreSelfAdjointAndKappaCompatible() {          // T2833
        JordanPairStructure a = ExceptionalJordanPairs.albertPair();
        JordanTripleAnalysis.Peirce pc = JordanTripleAnalysis.peirce(a, ExceptionalJordanPairs.albertDiagonal(0));
        RationalComplex[][] g = a.traceGram();
        assertEquals(0, JordanPairStructure.selfAdjointDefects(pc.p1, g));
        assertEquals(0, JordanPairStructure.selfAdjointDefects(pc.pHalf, g));
        assertEquals(0, JordanPairStructure.selfAdjointDefects(pc.p0, g));
        assertEquals(0, JordanTripleAnalysis.projectorDefects(pc));
    }

    @Test public void biCayleyEmbedsOntoThePeirceHalfSpace() {                       // T2852-T2854, T2911
        RationalMatrix b = get(DAOModuleFlow.ejpBiCayleyEmbeddingCertificate(M, v(0)));
        row(b, 2853, 2176, 0); row(b, 2852, 16, 16, 1, 10);
        RationalMatrix n = get(DAOModuleFlow.ejpNestedPeirceFlag(M, v(0)));
        row(n, 2911, 27, 16, 10, 6, 0);
    }

    @Test public void f4IsTheDerivationAlgebraAndE6ResolvesTheStructureAlgebra() {   // T2859, T2898, T2901, T2903, T2904, T2907
        RationalMatrix f = get(DAOModuleFlow.ejpF4Certificate(M, v(0)));
        rowAt(f, 2859, 0, 52, 0, 52); rowAt(f, 2859, 1, 0, 52, 4); row(f, 2903, 1, 604); row(f, 2904, 0, 0);
        RationalMatrix d = get(DAOModuleFlow.ejpE6Discriminator(M, v(0)));
        row(d, 2898, 0, 0, 2); row(d, 2901, 1); row(d, 2907, 1, 45, 54);
        RationalMatrix i = get(DAOModuleFlow.ejpInnerStructureCertificate(M, v(2)));
        rowAt(i, 2873, 0, 79, 1, 79079, 0); rowAt(i, 2873, 1, 1, 78, 78, 6);
        row(i, 2874, 3, 206, 306, 506); row(i, 2875, 52, 27, 1, 1);
    }

    @Test public void tkkOfTheAlbertPairIsE7WithCompactForm() {                      // T2896, T2897, T2899, T2900
        RationalMatrix t = get(DAOModuleFlow.ejpTkkCertificate(M, v(2)));
        row(t, 2896, 133, 27, 79, 27, 1, 0); row(t, 2897, 383306, 0);
        rowAt(t, 2898, 0, 133, 7); rowAt(t, 2898, 1, 1, 507);
        rowAt(t, 2900, 0, 1, 0, 79, 54, 0, 0); rowAt(t, 2900, 1, -1, 0, 79, 54, 1, 1);
    }
}
