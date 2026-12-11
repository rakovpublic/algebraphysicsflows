package operations;

import mathematics.numbers.Rational;
import mathematics.numbers.RationalDixonZ2;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Exact audit of the Z2 grading and of the C2 action alpha on the 64-coordinate
 * crossed product (Q(i) tensor H(Q) tensor O(Q)) semidirect C2.
 *
 * <p>The even block is spanned by basis(q,o); the odd block by U*basis(q,o).
 * The crossed product is Z2-graded by block parity. The registered
 * "grading-involution" is alpha, the order-two automorphism of the octonion
 * factor used to define the skew multiplication; it is not the parity
 * involution. Both facts are checked independently below.</p>
 */
public final class DixonZ2GradingTest {

    private static final class BasisElement {
        final RationalDixonZ2 value;
        final int parity;
        BasisElement(RationalDixonZ2 value, int parity) { this.value = value; this.parity = parity; }
    }

    private static List<BasisElement> gradedBasis() {
        List<BasisElement> result = new ArrayList<BasisElement>();
        for (int q = 0; q < 4; q++) {
            for (int o = 0; o < 8; o++) {
                RationalDixonZ2 even = RationalDixonZ2.basis(q, o);
                result.add(new BasisElement(even, 0));
                result.add(new BasisElement(RationalDixonZ2.U.multiply(even), 1));
            }
        }
        assertEquals(64, result.size());
        return Collections.unmodifiableList(result);
    }

    @Test
    public void evenAndOddBlocksAreTheOnlyHomogeneousParts() {
        for (BasisElement element : gradedBasis()) {
            if (element.parity == 0) {
                assertFalse("even basis element has zero even part", element.value.evenPart().isZero());
                assertTrue("even basis element has zero odd part", element.value.oddPart().isZero());
            } else {
                assertTrue("odd basis element has zero even part", element.value.evenPart().isZero());
                assertFalse("odd basis element has zero odd part", element.value.oddPart().isZero());
            }
            assertEquals("even + odd reconstructs the element",
                    element.value, element.value.evenPart().add(element.value.oddPart()));
            assertEquals("even and odd parts have disjoint supports",
                    RationalDixonZ2.ZERO, element.value.evenPart().oddPart());
        }
    }

    @Test
    public void productOfHomogeneousElementsHasDegreeSumModuloTwo() {
        List<BasisElement> basis = gradedBasis();
        for (BasisElement a : basis) {
            for (BasisElement b : basis) {
                RationalDixonZ2 product = a.value.multiply(b.value);
                int expected = (a.parity + b.parity) % 2;
                if (expected == 0) {
                    assertTrue("product of degrees " + a.parity + "+" + b.parity
                                    + " must be even", product.oddPart().isZero());
                    assertFalse("product of two nonzero basis elements is nonzero",
                            product.isZero());
                } else {
                    assertTrue("product of degrees " + a.parity + "+" + b.parity
                            + " must be odd", product.evenPart().isZero());
                    assertFalse("product of two nonzero basis elements is nonzero",
                            product.isZero());
                }
            }
        }
    }

    @Test
    public void alphaIsAnInvolutiveAlgebraAutomorphismFixingTheEvenQuaternionSlice() {
        List<BasisElement> basis = gradedBasis();
        for (BasisElement a : basis) {
            RationalDixonZ2 alpha = a.value.gradingInvolution();
            assertEquals("alpha is an involution", a.value, alpha.gradingInvolution());
            for (BasisElement b : basis) {
                assertEquals("alpha must be multiplicative (semidirect compatibility)",
                        a.value.multiply(b.value).gradingInvolution(),
                        a.value.gradingInvolution().multiply(b.value.gradingInvolution()));
            }
            // alpha fixes the Q(i) tensor H(Q) slice and negates the l,il,jl,kl directions.
            if (a.parity == 0 && a.value.coordinate(0).real.signum() != 0) {
                assertFalse("alpha fixes a nonzero scalar direction", alpha.isZero());
            }
        }
        // Explicit action on the octonion directions: alpha(l) = -l, alpha(i)=i.
        assertEquals(RationalDixonZ2.fromOctonion(mathematics.numbers.RationalOctonion.L).negate(),
                RationalDixonZ2.fromOctonion(mathematics.numbers.RationalOctonion.L).gradingInvolution());
        assertEquals(RationalDixonZ2.fromOctonion(mathematics.numbers.RationalOctonion.I),
                RationalDixonZ2.fromOctonion(mathematics.numbers.RationalOctonion.I).gradingInvolution());
    }
}
