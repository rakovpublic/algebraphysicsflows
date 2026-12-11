package operations;

import mathematics.linear.RationalMatrix;
import mathematics.numbers.OctonionDerivationAlgebra;
import mathematics.numbers.Rational;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Exact audit of the octonion derivation algebra.
 *
 * <p>This is the mathematically valid replacement for the raw Dixon commutator, which
 * is closed but fails Jacobi. The derivation algebra is derived here from the Leibniz
 * rule and the multiplication table, and its Lie-theoretic properties are checked
 * exactly.</p>
 */
public final class OctonionDerivationAlgebraTest {

    private static RationalMatrix commutator(RationalMatrix a, RationalMatrix b) {
        return a.multiply(b).add(b.multiply(a).scale(Rational.of(-1)));
    }

    @Test
    public void everyInnerDerivationSatisfiesTheLeibnizRule() {
        OctonionDerivationAlgebra algebra = OctonionDerivationAlgebra.model();
        assertEquals("all C(7,2) inner derivations", 21, algebra.innerGenerators().size());
        assertTrue("D(xy) = D(x)y + xD(y) on all 8x8 basis products",
                algebra.everyInnerGeneratorIsADerivation());
    }

    @Test
    public void theDerivationSpanIsFourteenDimensionalClosedAndACompactLieAlgebra() {
        OctonionDerivationAlgebra algebra = OctonionDerivationAlgebra.model();
        assertEquals("dim g2 = 14", 14, algebra.dimension());
        assertEquals("the extracted basis has one matrix per dimension", 14, algebra.generators().size());
        assertTrue("the derivation space is closed under the commutator", algebra.closed());
        assertTrue("the closed commutator bracket satisfies Jacobi", algebra.jacobi());
        assertTrue("the trace form is negative definite (compact real form)", algebra.compact());

        // The trace form really is the Gram matrix of the extracted basis.
        List<RationalMatrix> basis = algebra.generators();
        for (int a = 0; a < basis.size(); a++) {
            for (int b = 0; b < basis.size(); b++) {
                assertEquals("Gram entry (" + a + "," + b + ")",
                        basis.get(a).multiply(basis.get(b)).trace(), algebra.traceForm().get(a, b));
            }
        }
    }

    @Test
    public void structureConstantsReproduceEveryCommutator() {
        OctonionDerivationAlgebra algebra = OctonionDerivationAlgebra.model();
        List<RationalMatrix> basis = algebra.generators();
        Rational[][][] f = algebra.structureConstants();
        for (int a = 0; a < basis.size(); a++) {
            for (int b = 0; b < basis.size(); b++) {
                RationalMatrix rebuilt = scaleZero(basis.get(0));
                for (int c = 0; c < basis.size(); c++) {
                    rebuilt = rebuilt.add(basis.get(c).scale(f[a][b][c]));
                }
                assertEquals("[" + a + "," + b + "] must equal sum f_c T_c",
                        commutator(basis.get(a), basis.get(b)), rebuilt);
                for (int c = 0; c < basis.size(); c++) {
                    assertEquals("antisymmetry of f in the first two indices",
                            f[a][b][c].negate(), f[b][a][c]);
                }
            }
        }
    }

    @Test
    public void theColorStabilizerIsAnEightDimensionalCompactSubalgebra() {
        OctonionDerivationAlgebra algebra = OctonionDerivationAlgebra.model();
        assertEquals("dim su(3) = 8", 8, algebra.colorDimension());
        assertTrue("the stabilizer is closed", algebra.colorClosed());
        assertTrue("the stabilizer bracket satisfies Jacobi", algebra.colorJacobi());
        assertTrue("the stabilizer trace form is negative definite", algebra.colorCompact());
        assertFalse("g2 is simple, so su(3) is not an ideal of g2", algebra.colorIsAnIdeal());

        // Each stabilizer generator really annihilates l = e_4.
        for (RationalMatrix generator : algebra.colorGenerators()) {
            Rational[] l = new Rational[]{Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO,
                    Rational.ONE, Rational.ZERO, Rational.ZERO, Rational.ZERO};
            mathematics.linear.RationalVector image = generator.multiply(
                    new mathematics.linear.RationalVector(l));
            for (int i = 0; i < 8; i++) {
                assertEquals("stabilizer must fix l", Rational.ZERO, image.get(i));
            }
        }
    }

    @Test
    public void theInverseTraceFormCasimirDerivesTheFundamentalValueFourThirds() {
        OctonionDerivationAlgebra algebra = OctonionDerivationAlgebra.model();
        RationalMatrix casimir = algebra.colorCasimir();

        // Tr(C) = dim(algebra) for the inverse-trace-form Casimir.
        assertEquals("Tr(Casimir) = dim su(3)", Rational.of(8), casimir.trace());
        assertEquals("two singlets (1 and l) are annihilated", 2, algebra.colorCasimirZeroMultiplicity());
        assertEquals("the 3 + 3bar directions have multiplicity six", 6,
                algebra.colorCasimirFundamentalMultiplicity());
        assertEquals("6 * 4/3 = 8 derives the fundamental Casimir value",
                Rational.of(4, 3), algebra.colorCasimirValue());

        // The Casimir is central: it commutes with every colour generator.
        for (RationalMatrix generator : algebra.colorGenerators()) {
            assertEquals(scaleZero(casimir), commutator(casimir, generator));
        }
    }

    private static RationalMatrix scaleZero(RationalMatrix template) {
        Rational[][] entries = new Rational[template.rows()][template.columns()];
        for (int r = 0; r < template.rows(); r++) {
            for (int c = 0; c < template.columns(); c++) entries[r][c] = Rational.ZERO;
        }
        return new RationalMatrix(entries);
    }
}
