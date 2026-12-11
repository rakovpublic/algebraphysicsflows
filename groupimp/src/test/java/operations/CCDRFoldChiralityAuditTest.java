package operations;

import mathematics.linear.RationalMatrix;
import mathematics.numbers.CCDRChiralFold;
import mathematics.numbers.FiniteDiracSpectralAction;
import mathematics.numbers.RationalDixonZ2;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

/**
 * Audit of the only implemented chirality device, {@link CCDRChiralFold}.
 *
 * <p>Findings recorded as exact finite facts:</p>
 * <ul>
 *   <li>The fold projection is an idempotent projection onto one crossed-product
 *       parity block. That much is exact.</li>
 *   <li>The fold parity (crossed-product block) is <em>not</em> the octonion-grade
 *       parity used by the finite Dirac grading gamma. The even fold block contains
 *       both gamma-positive and gamma-negative directions.</li>
 *   <li>The chirality sign is therefore an input sign product, not a zero-mode or
 *       spectral-flow result. No CDT/CST/CFS geometric operator exists in source.</li>
 * </ul>
 */
public final class CCDRFoldChiralityAuditTest {

    @Test
    public void foldProjectionIsIdempotentAndSelectsOneCrossedProductBlock() {
        RationalDixonZ2 even = RationalDixonZ2.basis(0, 0);
        RationalDixonZ2 odd = RationalDixonZ2.U.multiply(RationalDixonZ2.basis(0, 0));
        CCDRChiralFold left = new CCDRChiralFold(1, 1, 1, 1);
        CCDRChiralFold right = new CCDRChiralFold(-1, 1, -1, -1);

        assertTrue(left.isLeftChiral());
        assertTrue(right.isRightChiral());

        assertEquals("left fold keeps the even block", even, left.projectDixonParity(even));
        assertEquals("left fold kills the odd block", RationalDixonZ2.ZERO, left.projectDixonParity(odd));
        assertEquals("right fold keeps the odd block", odd, right.projectDixonParity(odd));
        assertEquals("right fold kills the even block", RationalDixonZ2.ZERO, right.projectDixonParity(even));

        for (RationalDixonZ2 value : new RationalDixonZ2[]{even, odd, even.add(odd)}) {
            assertEquals("the fold projection must be idempotent",
                    left.projectDixonParity(value), left.projectDixonParity(left.projectDixonParity(value)));
            assertEquals("the fold projection must be idempotent",
                    right.projectDixonParity(value), right.projectDixonParity(right.projectDixonParity(value)));
        }
    }

    @Test
    public void foldParityIsNotTheDiracGradingParity() {
        FiniteDiracSpectralAction action = FiniteDiracSpectralAction.model();
        RationalMatrix gamma = action.gamma();

        // Both directions lie in the even crossed-product block selected by the left fold.
        RationalDixonZ2 gammaPositive = RationalDixonZ2.basis(0, 0); // octonion index 0
        RationalDixonZ2 gammaNegative = RationalDixonZ2.basis(0, 4); // octonion index 4
        CCDRChiralFold left = new CCDRChiralFold(1, 1, 1, 1);
        assertFalse(left.projectDixonParity(gammaPositive).isZero());
        assertFalse(left.projectDixonParity(gammaNegative).isZero());

        assertEquals("gamma is +1 on the even-fold, grade-0 direction",
                gammaPositive.toVector(), gamma.multiply(gammaPositive.toVector()));
        assertEquals("gamma is -1 on the even-fold, grade-4 direction",
                gammaNegative.toVector().scale(mathematics.numbers.Rational.of(-1)),
                gamma.multiply(gammaNegative.toVector()));

        // The two Z2 structures are distinct: the fold block contains both gamma signs.
        assertNotEquals("fold parity must not be identified with gamma parity",
                gamma.multiply(gammaNegative.toVector()), gammaNegative.toVector());
    }

    @Test
    public void chiralitySignCarriesNoIndependentGeometricDetermination() {
        // Same chirality, opposite factorizations of the product.
        CCDRChiralFold a = new CCDRChiralFold(1, 1, 1, 1);
        CCDRChiralFold b = new CCDRChiralFold(-1, -1, 1, 1);
        assertEquals(a.chiralitySign(), b.chiralitySign());
        assertNotEquals(a.epsilon5(), b.epsilon5());
        assertNotEquals(a.foliationArrow(), b.foliationArrow());

        // Same chirality, but arbitrary simplex/CMB agreement labels.
        CCDRChiralFold consistent = new CCDRChiralFold(1, 1, 1, 1);
        CCDRChiralFold inconsistent = new CCDRChiralFold(1, 1, -1, -1);
        assertEquals(consistent.chiralitySign(), inconsistent.chiralitySign());
        assertTrue(consistent.cl9Consistent());
        assertFalse(inconsistent.cl9Consistent());
    }
}
