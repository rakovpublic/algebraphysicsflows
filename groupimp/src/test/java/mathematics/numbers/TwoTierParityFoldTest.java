package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Exact characterisation of the only implemented "parity fold" in the source,
 * {@link CCDRChiralFold#projectDixonParity(RationalDixonZ2)}, realised as the
 * crossed-product block projection {@code evenPart}/{@code oddPart} of the
 * 128-dimensional {@link RationalDixonZ2} representation.
 *
 * <p>This is the operational Tier-1-to-Tier-2 boundary/parity map. The
 * directive's intended properties are verified here exactly:</p>
 * <ul>
 *   <li><b>Additive:</b> {@code F(x+y) = F(x)+F(y)} (the projection is
 *       coordinate-linear).</li>
 *   <li><b>Kernel:</b> the complementary crossed-product block, dimension 64
 *       over {@code Q}.</li>
 *   <li><b>Image:</b> one crossed-product block, dimension 64 over
 *       {@code Q}.</li>
 *   <li><b>Not surjective onto the 128-coordinate target:</b> the image is a
 *       proper 64-dimensional subspace; the 128 coordinates are the dimension
 *       of the <em>representation</em>, not of the image.</li>
 *   <li><b>Not multiplicative:</b> {@code F(U*U) = 1} while
 *       {@code F(U)*F(U) = 0}, with {@code U} the odd crossed-product
 *       generator.</li>
 * </ul>
 *
 * <p>The fold is therefore an additive, idempotent, non-multiplicative block
 * projection of the 128-coordinate algebra onto one of its 64-coordinate
 * crossed-product blocks. It is <em>not</em> the operational Tier-1-to-Tier-2
 * map: that map is
 * {@link RationalTwistedLatticeAlgebra#foldParityClassesToDixonBoundary()},
 * which sends the finite-support twisted lattice algebra onto all 128 rational
 * coordinates. It is additive and surjective for rank at least five, and it is
 * not multiplicative; see {@link TwoTierBoundaryFoldTest} for the exact
 * characterisation. The {@code TwoTierBridge} is a different, restricted map
 * that runs in the opposite direction and only on the complex scalar slice.</p>
 */
public final class TwoTierParityFoldTest {

    private static final int DIM = TwoTierAlgebra.DIMENSION;      // 128
    private static final int HALF = DIM / 2;                      // 64

    private static CCDRChiralFold leftFold() {
        return new CCDRChiralFold(1, 1, 1, 1);   // chiralitySign > 0 -> evenPart
    }

    private static CCDRChiralFold rightFold() {
        return new CCDRChiralFold(-1, 1, -1, -1); // chiralitySign < 0 -> oddPart
    }

    private static RationalDixonZ2 basis(int index) {
        return TwoTierAlgebra.basisElement(index);
    }

    private static RationalVector flatten(RationalDixonZ2 value) {
        return value.toVector();
    }

    private static int rank(List<RationalVector> vectors) {
        if (vectors.isEmpty()) return 0;
        int columns = vectors.get(0).dimension();
        Rational[][] rows = new Rational[vectors.size()][columns];
        for (int r = 0; r < vectors.size(); r++) {
            RationalVector v = vectors.get(r);
            for (int c = 0; c < columns; c++) rows[r][c] = v.get(c);
        }
        return new RationalMatrix(rows).rank();
    }

    @Test
    public void foldIsAdditiveOnTheWholeAlgebra() {
        CCDRChiralFold left = leftFold();
        CCDRChiralFold right = rightFold();
        // A spread of basis pairs, including even+odd mixtures.
        int[][] pairs = {{0, 0}, {0, 64}, {5, 70}, {63, 64}, {127, 127}, {10, 20}, {100, 30}};
        for (int[] pair : pairs) {
            RationalDixonZ2 x = basis(pair[0]);
            RationalDixonZ2 y = basis(pair[1]);
            RationalDixonZ2 sum = x.add(y);
            assertEquals("left fold must be additive on e" + pair[0] + " + e" + pair[1],
                    left.projectDixonParity(sum),
                    left.projectDixonParity(x).add(left.projectDixonParity(y)));
            assertEquals("right fold must be additive on e" + pair[0] + " + e" + pair[1],
                    right.projectDixonParity(sum),
                    right.projectDixonParity(x).add(right.projectDixonParity(y)));
        }
    }

    @Test
    public void leftFoldHasSixtyFourDimensionalKernelAndImage() {
        CCDRChiralFold left = leftFold();
        List<RationalVector> image = new ArrayList<RationalVector>();
        List<RationalVector> kernel = new ArrayList<RationalVector>();
        for (int i = 0; i < DIM; i++) {
            RationalDixonZ2 imageVector = left.projectDixonParity(basis(i));
            if (imageVector.isZero()) {
                kernel.add(flatten(basis(i)));
            } else {
                image.add(flatten(imageVector));
            }
        }
        assertEquals("kernel dimension over Q", HALF, rank(kernel));
        assertEquals("image dimension over Q", HALF, rank(image));
        // Rank-nullity: kernel + image = 128.
        assertEquals(DIM, rank(kernel) + rank(image));
    }

    @Test
    public void rightFoldHasSixtyFourDimensionalKernelAndImage() {
        CCDRChiralFold right = rightFold();
        List<RationalVector> image = new ArrayList<RationalVector>();
        List<RationalVector> kernel = new ArrayList<RationalVector>();
        for (int i = 0; i < DIM; i++) {
            RationalDixonZ2 imageVector = right.projectDixonParity(basis(i));
            if (imageVector.isZero()) {
                kernel.add(flatten(basis(i)));
            } else {
                image.add(flatten(imageVector));
            }
        }
        assertEquals("kernel dimension over Q", HALF, rank(kernel));
        assertEquals("image dimension over Q", HALF, rank(image));
        assertEquals(DIM, rank(kernel) + rank(image));
    }

    @Test
    public void foldIsNotSurjectiveOntoTheHundredTwentyEightCoordinateTarget() {
        CCDRChiralFold left = leftFold();
        // The image is contained in the even block (rational indices < 64).
        // The odd basis vector e_64 is therefore not in the image.
        RationalDixonZ2 oddGenerator = basis(HALF); // e_64, first odd-block vector
        assertFalse("the odd generator must be nonzero", oddGenerator.isZero());
        assertEquals("the left fold kills the odd generator", RationalDixonZ2.ZERO,
                left.projectDixonParity(oddGenerator));

        // Build the image and confirm its rank is 64 < 128, so the fold is not onto.
        List<RationalVector> image = new ArrayList<RationalVector>();
        for (int i = 0; i < DIM; i++) {
            RationalDixonZ2 imageVector = left.projectDixonParity(basis(i));
            if (!imageVector.isZero()) image.add(flatten(imageVector));
        }
        assertTrue("image rank 64 must be strictly below the 128-dimensional target",
                rank(image) < DIM);
        assertEquals(HALF, rank(image));
    }

    @Test
    public void foldIsNotMultiplicativeWithExplicitWitness() {
        CCDRChiralFold left = leftFold();
        RationalDixonZ2 u = RationalDixonZ2.U;      // odd crossed-product generator
        RationalDixonZ2 uu = u.multiply(u);         // u^2 = 1 (even scalar)

        assertEquals("u^2 must be the identity", RationalDixonZ2.ONE, uu);
        assertEquals("F(u^2) = F(1) = 1", RationalDixonZ2.ONE, left.projectDixonParity(uu));

        RationalDixonZ2 fu = left.projectDixonParity(u);
        assertEquals("F(u) = 0 because u is odd", RationalDixonZ2.ZERO, fu);
        RationalDixonZ2 fufu = fu.multiply(fu);
        assertEquals("F(u)*F(u) = 0", RationalDixonZ2.ZERO, fufu);

        assertFalse("F is not multiplicative: F(u*u) != F(u)*F(u)",
                left.projectDixonParity(uu).equals(fufu));
    }

    @Test
    public void foldIsIdempotentProjection() {
        CCDRChiralFold left = leftFold();
        int[] samples = {0, 1, 31, 32, 63, 64, 65, 127};
        for (int i : samples) {
            RationalDixonZ2 once = left.projectDixonParity(basis(i));
            RationalDixonZ2 twice = left.projectDixonParity(once);
            assertEquals("idempotence on e" + i, once, twice);
        }
    }
}