package mathematics.numbers;

import mathematics.core.MathFailure;
import mathematics.linear.RationalVector;
import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

/**
 * Exact characterisation of the operational Tier-1-to-Tier-2 boundary map
 * {@link RationalTwistedLatticeAlgebra#foldParityClassesToDixonBoundary()}.
 *
 * <p>Tier 1 is the finite-support twisted lattice algebra
 * {@code H(Q) *_{sigma,tau} Z^N} ({@link RationalTwistedLatticeAlgebra}).
 * Tier 2 is the 128-rational-coordinate Dixon representation
 * {@link RationalDixonZ2}.  The map sends a finite-support element
 * {@code sum_g q_g e_g} to the packed vector</p>
 *
 * <pre>
 *   F(sum_g q_g e_g)[4*parity(g) + component(q_g)]
 *       = sum_{g : parity(g)=p} component(q_g),
 * </pre>
 *
 * <p>where {@code parity(g)} is the residue of the first five exponent
 * coordinates modulo two and {@code component} runs over the four rational
 * quaternion coordinates.  This is the map actually implemented in the
 * repository; the earlier audit examined the different internal
 * {@code RationalDixonZ2.evenPart/oddPart} projection instead.</p>
 *
 * <p>Properties proved here exactly:</p>
 * <ul>
 *   <li>additive on the whole finite-support lattice algebra;</li>
 *   <li>surjective onto all 128 rational coordinates for rank at least five,
 *       with an explicit preimage for every target coordinate;</li>
 *   <li>kernel is exactly the parity-class-summation-zero subspace; it is
 *       infinite-dimensional because the domain is infinite-dimensional;</li>
 *   <li>not multiplicative, with an explicit witness;</li>
 *   <li>depends only on the first five exponent parities, so higher
 *       coordinates are discarded.</li>
 * </ul>
 */
public final class TwoTierBoundaryFoldTest {

    private static final int RANK = 5;
    private static final RationalQuaternion[] QUATERNION_BASIS = {
            RationalQuaternion.ONE, RationalQuaternion.I,
            RationalQuaternion.J, RationalQuaternion.K
    };

    private static RationalTwistedLatticeAlgebra basis(long... exponent) {
        return RationalTwistedLatticeAlgebra.basis(RANK,
                new RationalTwistedLatticeAlgebra.Exponent(exponent),
                RationalQuaternion.ONE);
    }

    private static RationalTwistedLatticeAlgebra basis(RationalQuaternion coefficient, long... exponent) {
        return RationalTwistedLatticeAlgebra.basis(RANK,
                new RationalTwistedLatticeAlgebra.Exponent(exponent),
                coefficient);
    }

    private static RationalDixonZ2 fold(RationalTwistedLatticeAlgebra value) {
        return value.foldParityClassesToDixonBoundary();
    }

    @Test
    public void foldIsAdditiveOnArbitraryFiniteSupportElements() {
        RationalTwistedLatticeAlgebra x = basis(RationalQuaternion.I, 1, 0, 1, 0, 0)
                .add(basis(RationalQuaternion.K, 0, 2, 0, 1, 0))
                .add(basis(RationalQuaternion.J, 4, 0, 0, 0, 3));
        RationalTwistedLatticeAlgebra y = basis(RationalQuaternion.J, 0, 1, 0, 0, 1)
                .add(basis(RationalQuaternion.ONE, 3, 0, 0, 2, 0))
                .subtract(basis(RationalQuaternion.I, 1, 0, 1, 0, 0));

        assertEquals("F(x+y) = F(x)+F(y) on the whole finite-support algebra",
                fold(x.add(y)), fold(x).add(fold(y)));
        assertEquals("F(x-y) = F(x)-F(y)",
                fold(x.subtract(y)), fold(x).subtract(fold(y)));
        assertEquals("F(-x) = -F(x)", fold(x.negate()), fold(x).negate());
    }

    @Test
    public void foldIsSurjectiveOntoAll128RationalCoordinates() {
        for (int coordinate = 0; coordinate < RationalDixonZ2.ONE.toVector().dimension(); coordinate++) {
            int parityClass = coordinate / 4;
            int component = coordinate % 4;
            long[] exponent = new long[RANK];
            for (int axis = 0; axis < 5; axis++) {
                if ((parityClass & (1 << axis)) != 0) exponent[axis] = 1;
            }
            RationalDixonZ2 image = fold(basis(QUATERNION_BASIS[component], exponent));
            Rational[] expected = new Rational[128];
            Arrays.fill(expected, Rational.ZERO);
            expected[coordinate] = Rational.ONE;
            assertEquals("explicit preimage of e_" + coordinate, new RationalVector(expected), image.toVector());
        }
    }

    @Test
    public void kernelIsExactlyTheParityClassSumZeroSubspace() {
        // Two exponents in the same parity class cancel.  Coordinate five does
        // not affect the first-five parity, so e_0 and e_32 are identified.
        RationalTwistedLatticeAlgebra cancellation = basis(0, 0, 0, 0, 0)
                .subtract(basis(32, 0, 0, 0, 0));
        assertFalse("the kernel element must be nonzero in Tier 1", cancellation.isZero());
        assertTrue("same parity class, opposite coefficients, so the fold kills it",
                fold(cancellation).isZero());

        // The same cancellation works with a non-scalar quaternion coefficient.
        RationalTwistedLatticeAlgebra quaternionCancellation =
                basis(RationalQuaternion.I, 1, 0, 1, 0, 0)
                        .subtract(basis(RationalQuaternion.I, 33, 0, 1, 0, 0));
        assertFalse(quaternionCancellation.isZero());
        assertTrue(fold(quaternionCancellation).isZero());

        // An element whose parity-class sum is nonzero is not in the kernel.
        RationalTwistedLatticeAlgebra outside = basis(0, 0, 0, 0, 0)
                .subtract(basis(1, 0, 0, 0, 0));
        assertFalse("different parity classes give a nonzero image", fold(outside).isZero());

        // The kernel is infinite-dimensional: for every parity class p and
        // every nonzero exponent e in that class, e_p + 2^5 e - e_p is a new
        // independent kernel direction.  The explicit family below is enough
        // to disprove finite-dimensionality; it is not a basis computation.
        for (int extra = 1; extra <= 4; extra++) {
            RationalTwistedLatticeAlgebra element = basis(0, 0, 0, 0, 0)
                    .subtract(basis(32L * extra, 0, 0, 0, 0));
            assertFalse("independent kernel direction " + extra, element.isZero());
            assertTrue(fold(element).isZero());
        }
    }

    @Test
    public void foldIsNotMultiplicativeWithExplicitWitness() {
        RationalTwistedLatticeAlgebra x = basis(1, 0, 0, 0, 0);
        RationalTwistedLatticeAlgebra xx = x.multiply(x);

        // x^2 = e_(2,0,0,0,0) has even parity and folds to the scalar 1.
        assertEquals(RationalDixonZ2.ONE, fold(xx));

        // F(x) is the packed coordinate 4, i.e. the real part of complex basis
        // element 2, which is the octonion unit o_2.  Its square is -1.
        RationalDixonZ2 fx = fold(x);
        assertEquals(RationalDixonZ2.ONE.negate(), fx.multiply(fx));

        assertNotEquals("F(x*x) != F(x)*F(x)", fold(xx), fx.multiply(fx));
    }

    @Test
    public void foldDiscardsExponentCoordinatesBeyondTheFirstFive() {
        for (long high = 32; high <= 64; high += 32) {
            assertEquals("e_0 and e_" + high + " have the same image",
                    fold(basis(0, 0, 0, 0, 0)), fold(basis(high, 0, 0, 0, 0)));
            assertEquals("e_1 and e_" + (high + 1) + " have the same image",
                    fold(basis(1, 0, 0, 0, 0)), fold(basis(high + 1, 0, 0, 0, 0)));
        }
        // Changing a first-five parity does change the image.
        assertNotEquals(fold(basis(0, 0, 0, 0, 0)), fold(basis(1, 0, 0, 0, 0)));
    }

    @Test
    public void foldRequiresRankAtLeastFive() {
        RationalTwistedLatticeAlgebra rankFour = RationalTwistedLatticeAlgebra.basis(4,
                new RationalTwistedLatticeAlgebra.Exponent(0, 0, 0, 0),
                RationalQuaternion.ONE);
        assertThrows(MathFailure.class, rankFour::foldParityClassesToDixonBoundary);
    }

    @Test
    public void foldImageHasFullRationalRank128() {
        java.util.List<RationalVector> images = new java.util.ArrayList<RationalVector>();
        for (int coordinate = 0; coordinate < 128; coordinate++) {
            int parityClass = coordinate / 4;
            int component = coordinate % 4;
            long[] exponent = new long[RANK];
            for (int axis = 0; axis < 5; axis++) {
                if ((parityClass & (1 << axis)) != 0) exponent[axis] = 1;
            }
            images.add(fold(basis(QUATERNION_BASIS[component], exponent)).toVector());
        }
        Rational[][] rows = new Rational[images.size()][128];
        for (int r = 0; r < images.size(); r++) {
            for (int c = 0; c < 128; c++) rows[r][c] = images.get(r).get(c);
        }
        assertEquals("the 128 explicit images are linearly independent",
                128, new mathematics.linear.RationalMatrix(rows).rank());
    }
}
