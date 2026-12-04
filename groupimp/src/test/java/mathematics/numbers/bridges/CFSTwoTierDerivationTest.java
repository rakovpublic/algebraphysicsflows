package mathematics.numbers.bridges;

import algebra.concrete.RationalDixonZ2Algebra;
import algebra.concrete.ConcreteMathematics;
import mathematics.numbers.*;
import mathematics.linear.RationalMatrix;
import mathematics.structures.Permutation;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests for the CFS to Two-Tier Hybrid Algebra bridge.
 * Verifies that the derivation is sensitive to the spectral data of the CFS.
 */
public final class CFSTwoTierDerivationTest {

    private static final ConcreteMathematics math = new ConcreteMathematics();

    @Test
    public void testOperatorDependence() {
        // Use a simple constant HMN target.
        RationalTwistedHahnSeries hmnTarget = RationalTwistedHahnSeries.fromRational(Rational.ONE);
        
        RationalDixonZ2Algebra dixon = math.dixonZ2;
        CCDRChiralFold chiralFold = new CCDRChiralFold(1, 1, 1, 1);

        CFSTwoTierDerivation derivation = new CFSTwoTierDerivation(hmnTarget, dixon, chiralFold);

        // Create two different CFS models with the same cardinality but different operators.
        java.util.ArrayList<RationalMatrix> ops1 = new java.util.ArrayList<>();
        RationalMatrix m1_1 = new RationalMatrix(new Rational[][]{{Rational.of(2), Rational.ZERO}, {Rational.ZERO, Rational.of(-1)}});
        ops1.add(m1_1);
        RationalMatrix m1_2 = new RationalMatrix(new Rational[][]{{Rational.of(1), Rational.ZERO}, {Rational.ZERO, Rational.of(-1)}});
        ops1.add(m1_2);
        RationalMatrix m1_3 = new RationalMatrix(new Rational[][]{{Rational.of(1), Rational.of(1, 10)}, {Rational.of(1, 10), Rational.of(-1)}});
        ops1.add(m1_3);
        RationalMatrix m1_4 = new RationalMatrix(new Rational[][]{{Rational.ZERO, Rational.of(1)}, {Rational.of(1), Rational.ZERO}});
        ops1.add(m1_4);
        RationalMatrix m1_5 = new RationalMatrix(new Rational[][]{{Rational.of(3), Rational.ZERO}, {Rational.ZERO, Rational.of(-1)}});
        ops1.add(m1_5);
        java.util.ArrayList<Rational> weights1 = new java.util.ArrayList<>();
        for (int i = 0; i < 5; i++) weights1.add(Rational.of(1, 5));
        FiniteCausalFermionSystem cfs1 = FiniteCausalFermionSystem.of(ops1, weights1);

        java.util.ArrayList<RationalMatrix> ops2 = new java.util.ArrayList<>();
        RationalMatrix m2_1 = new RationalMatrix(new Rational[][]{{Rational.of(4), Rational.ZERO}, {Rational.ZERO, Rational.of(-2)}});
        ops2.add(m2_1);
        RationalMatrix m2_2 = new RationalMatrix(new Rational[][]{{Rational.of(2), Rational.ZERO}, {Rational.ZERO, Rational.of(-2)}});
        ops2.add(m2_2);
        RationalMatrix m2_3 = new RationalMatrix(new Rational[][]{{Rational.of(2), Rational.of(1, 10)}, {Rational.of(1, 10), Rational.of(-2)}});
        ops2.add(m2_3);
        RationalMatrix m2_4 = new RationalMatrix(new Rational[][]{{Rational.ZERO, Rational.of(2)}, {Rational.of(2), Rational.ZERO}});
        ops2.add(m2_4);
        RationalMatrix m2_5 = new RationalMatrix(new Rational[][]{{Rational.of(6), Rational.ZERO}, {Rational.ZERO, Rational.of(-2)}});
        ops2.add(m2_5);
        java.util.ArrayList<Rational> weights2 = new java.util.ArrayList<>();
        for (int i = 0; i < 5; i++) weights2.add(Rational.of(1, 5));
        FiniteCausalFermionSystem cfs2 = FiniteCausalFermionSystem.of(ops2, weights2);

        RationalTwistedHahnSeries result1 = derivation.deriveFromCfs(cfs1, RationalCyclotomic.one(4));
        RationalTwistedHahnSeries result2 = derivation.deriveFromCfs(cfs2, RationalCyclotomic.one(4));

        assertNotEquals(result1.toString(), result2.toString());
    }

    @Test
    public void testOffDiagonalOperatorDependenceAtFixedTraceAndDeterminant() {
        java.util.ArrayList<RationalMatrix> opsA = new java.util.ArrayList<>();
        java.util.ArrayList<RationalMatrix> opsB = new java.util.ArrayList<>();
        opsA.add(new RationalMatrix(new Rational[][]{{Rational.of(2), Rational.ZERO}, {Rational.ZERO, Rational.of(-1)}}));
        opsB.add(new RationalMatrix(new Rational[][]{{Rational.of(2), Rational.ZERO}, {Rational.ZERO, Rational.of(-1)}}));
        opsA.add(new RationalMatrix(new Rational[][]{{Rational.of(1), Rational.ZERO}, {Rational.ZERO, Rational.of(-1)}}));
        opsB.add(new RationalMatrix(new Rational[][]{{Rational.of(1), Rational.ZERO}, {Rational.ZERO, Rational.of(-1)}}));
        // Same trace 0, same determinant -101/100, same Frobenius norm;
        // only the off-diagonal sign differs.
        opsA.add(new RationalMatrix(new Rational[][]{{Rational.of(1), Rational.of(1, 10)}, {Rational.of(1, 10), Rational.of(-1)}}));
        opsB.add(new RationalMatrix(new Rational[][]{{Rational.of(1), Rational.of(-1, 10)}, {Rational.of(-1, 10), Rational.of(-1)}}));
        opsA.add(new RationalMatrix(new Rational[][]{{Rational.ZERO, Rational.ONE}, {Rational.ONE, Rational.ZERO}}));
        opsB.add(new RationalMatrix(new Rational[][]{{Rational.ZERO, Rational.ONE}, {Rational.ONE, Rational.ZERO}}));
        opsA.add(new RationalMatrix(new Rational[][]{{Rational.of(3), Rational.ZERO}, {Rational.ZERO, Rational.of(-1)}}));
        opsB.add(new RationalMatrix(new Rational[][]{{Rational.of(3), Rational.ZERO}, {Rational.ZERO, Rational.of(-1)}}));

        java.util.ArrayList<Rational> weights = new java.util.ArrayList<>();
        for (int i = 0; i < 5; i++) weights.add(Rational.of(1, 5));
        FiniteCausalFermionSystem a = FiniteCausalFermionSystem.of(opsA, weights);
        FiniteCausalFermionSystem b = FiniteCausalFermionSystem.of(opsB, weights);

        // The pair-product spectral functionals cannot see the off-diagonal sign:
        // they are functions of the spectra of x_i x_j only, and those coincide.
        assertEquals("same cardinality", a.size(), b.size());
        assertEquals("same trace constraint", a.traceConstraintValue(), b.traceConstraintValue());
        assertEquals("same causal action", a.action(), b.action());
        assertEquals("same boundedness functional", a.boundednessFunctional(), b.boundednessFunctional());
        assertEquals("same spacelike pair count", a.spacelikePairCount(), b.spacelikePairCount());

        // Third-order traces are not fixed by the pair spectra and do see it.
        assertNotEquals("the third-order trace must see the off-diagonal sign",
                CFSTwoTierDerivation.thirdOrderTrace(a), CFSTwoTierDerivation.thirdOrderTrace(b));
        assertNotEquals("the exact CFS spectral fingerprint must see the off-diagonal data",
                CFSTwoTierDerivation.spectralSignature(a), CFSTwoTierDerivation.spectralSignature(b));

        // The toy bridge itself is only four-valued (the S5 -> V4 quotient), so two
        // fingerprints in the same residue class produce the same HMN image.  That
        // coarseness is a property of the toy, not evidence of operator independence.
    }

    @Test
    public void testCardinalityIndependence() {
        RationalTwistedHahnSeries hmnTarget = RationalTwistedHahnSeries.fromRational(Rational.ONE);
        
        RationalDixonZ2Algebra dixon = math.dixonZ2;
        CCDRChiralFold chiralFold = new CCDRChiralFold(1, 1, 1, 1);

        CFSTwoTierDerivation derivation = new CFSTwoTierDerivation(hmnTarget, dixon, chiralFold);

        java.util.ArrayList<RationalMatrix> ops = new java.util.ArrayList<>();
        RationalMatrix m_1 = new RationalMatrix(new Rational[][]{{Rational.of(2), Rational.ZERO}, {Rational.ZERO, Rational.of(-1)}});
        ops.add(m_1);
        RationalMatrix m_2 = new RationalMatrix(new Rational[][]{{Rational.of(1), Rational.ZERO}, {Rational.ZERO, Rational.of(-1)}});
        ops.add(m_2);
        RationalMatrix m_3 = new RationalMatrix(new Rational[][]{{Rational.of(1), Rational.of(1, 10)}, {Rational.of(1, 10), Rational.of(-1)}});
        ops.add(m_3);
        RationalMatrix m_4 = new RationalMatrix(new Rational[][]{{Rational.ZERO, Rational.of(1)}, {Rational.of(1), Rational.ZERO}});
        ops.add(m_4);
        RationalMatrix m_5 = new RationalMatrix(new Rational[][]{{Rational.of(3), Rational.ZERO}, {Rational.ZERO, Rational.of(-1)}});
        ops.add(m_5);
        
        java.util.ArrayList<Rational> weights1 = new java.util.ArrayList<>();
        for (int i = 0; i < 5; i++) weights1.add(Rational.of(1, 5));
        FiniteCausalFermionSystem cfs1 = FiniteCausalFermionSystem.of(ops, weights1);

        java.util.ArrayList<Rational> weights2 = new java.util.ArrayList<>();
        for (int i = 0; i < 5; i++) weights2.add(Rational.of(2, 5));
        FiniteCausalFermionSystem cfs2 = FiniteCausalFermionSystem.of(ops, weights2);

        RationalTwistedHahnSeries result1 = derivation.deriveFromCfs(cfs1, RationalCyclotomic.one(4));
        RationalTwistedHahnSeries result2 = derivation.deriveFromCfs(cfs2, RationalCyclotomic.one(4));

        assertNotEquals(result1.toString(), result2.toString());
    }
}