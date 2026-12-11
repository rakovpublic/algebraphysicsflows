package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

/**
 * Independent exact tests for real forms of three-dimensional Lie algebras and
 * for the symmetric inertia algorithm. None of these inputs is taken from the
 * Two-Tier derivation algebra.
 */
public class ThreeDimensionalLieAlgebraTest {

    @Test
    public void compactSuTwoHasNegativeDefiniteKillingForm() {
        // so(3) relations [e_i, e_j] = epsilon_ijk e_k.
        Rational[][][] structure = skew(new int[][][]{
                {{0, 0, 0}, {0, 0, 1}, {0, -1, 0}},
                {{0, 0, -1}, {0, 0, 0}, {1, 0, 0}},
                {{0, 1, 0}, {-1, 0, 0}, {0, 0, 0}}
        });
        RationalMatrix killing = ThreeDimensionalLieAlgebra.killingMatrix(structure);
        // ad(e_0)^2 has trace -2, and the basis is Killing-orthogonal.
        assertEquals(Rational.of(-2), killing.get(0, 0));
        assertEquals(Rational.of(-2), killing.get(1, 1));
        assertEquals(Rational.of(-2), killing.get(2, 2));
        assertEquals(Rational.ZERO, killing.get(0, 1));
        ThreeDimensionalLieAlgebra.Classification classification = ThreeDimensionalLieAlgebra.inspect(structure);
        assertEquals(ThreeDimensionalLieAlgebra.RealForm.COMPACT_SU2, classification.form);
        assertArrayEquals(new int[]{0, 3, 0}, classification.killingInertia);
    }

    @Test
    public void splitSlTwoIsNotCompactSuTwo() {
        // [H,E]=2E, [H,F]=-2F, [E,F]=H.
        Rational[][][] structure = zero();
        structure[0][1][1] = Rational.of(2);
        structure[1][0][1] = Rational.of(-2);
        structure[0][2][2] = Rational.of(-2);
        structure[2][0][2] = Rational.of(2);
        structure[1][2][0] = Rational.ONE;
        structure[2][1][0] = Rational.ONE.negate();
        RationalMatrix killing = ThreeDimensionalLieAlgebra.killingMatrix(structure);
        assertEquals(Rational.of(8), killing.get(0, 0));
        assertEquals(Rational.of(4), killing.get(1, 2));
        assertEquals(Rational.of(4), killing.get(2, 1));
        assertEquals(Rational.ZERO, killing.get(1, 1));
        // The standard Killing matrix has a zero diagonal block. A one-by-one
        // off-diagonal pivot would divide by zero here.
        assertArrayEquals(new int[]{2, 1, 0}, RationalSymmetricInertia.of(killing));
        ThreeDimensionalLieAlgebra.Classification classification = ThreeDimensionalLieAlgebra.inspect(structure);
        assertEquals(ThreeDimensionalLieAlgebra.RealForm.SPLIT_SL2R, classification.form);
        assertArrayEquals(new int[]{2, 1, 0}, classification.killingInertia);
    }

    @Test
    public void heisenbergAlgebraIsNotSemisimple() {
        Rational[][][] structure = zero();
        structure[0][1][2] = Rational.ONE;
        structure[1][0][2] = Rational.ONE.negate();
        ThreeDimensionalLieAlgebra.Classification classification = ThreeDimensionalLieAlgebra.inspect(structure);
        assertEquals(ThreeDimensionalLieAlgebra.RealForm.NON_SEMISIMPLE, classification.form);
        assertArrayEquals(new int[]{0, 0, 3}, classification.killingInertia);
    }

    @Test
    public void solvableAffineAlgebraHasDegenerateKillingForm() {
        // [e0,e1]=e1, [e0,e2]=e2. The derived algebra is abelian, so this is not sl(2).
        Rational[][][] structure = zero();
        structure[0][1][1] = Rational.ONE;
        structure[1][0][1] = Rational.ONE.negate();
        structure[0][2][2] = Rational.ONE;
        structure[2][0][2] = Rational.ONE.negate();
        ThreeDimensionalLieAlgebra.Classification classification = ThreeDimensionalLieAlgebra.inspect(structure);
        assertEquals(ThreeDimensionalLieAlgebra.RealForm.NON_SEMISIMPLE, classification.form);
        assertEquals(0, classification.killingInertia[0] + classification.killingInertia[1] == 0
                ? classification.killingInertia[2] : 0);
        assertTrueDegenerate(classification.killingInertia);
    }

    @Test
    public void aNonSkewBracketIsNotALieAlgebra() {
        Rational[][][] structure = zero();
        structure[0][1][2] = Rational.ONE;
        structure[1][0][2] = Rational.ONE;
        assertEquals(ThreeDimensionalLieAlgebra.RealForm.NOT_A_LIE_ALGEBRA,
                ThreeDimensionalLieAlgebra.inspect(structure).form);
    }

    @Test
    public void aJacobiFailureIsNotALieAlgebra() {
        // Skew, but [e0,[e1,e2]] + cycl. does not vanish: the brackets are the
        // so(3) brackets with [e2,e0] changed from e1 to e0.
        Rational[][][] structure = skew(new int[][][]{
                {{0, 0, 0}, {0, 0, 1}, {1, 0, 0}},
                {{0, 0, -1}, {0, 0, 0}, {1, 0, 0}},
                {{-1, 0, 0}, {-1, 0, 0}, {0, 0, 0}}
        });
        assertEquals(ThreeDimensionalLieAlgebra.RealForm.NOT_A_LIE_ALGEBRA,
                ThreeDimensionalLieAlgebra.inspect(structure).form);
    }

    @Test
    public void hyperbolicPlaneAndDiagonalInertia() {
        assertArrayEquals(new int[]{1, 1, 0}, RationalSymmetricInertia.of(matrix(new long[][]{
                {0, 1},
                {1, 0}
        })));
        assertArrayEquals(new int[]{1, 1, 1}, RationalSymmetricInertia.of(matrix(new long[][]{
                {1, 0, 0},
                {0, -1, 0},
                {0, 0, 0}
        })));
        assertArrayEquals(new int[]{0, 3, 0}, RationalSymmetricInertia.of(matrix(new long[][]{
                {-2, 0, 0},
                {0, -2, 0},
                {0, 0, -2}
        })));
        assertArrayEquals(new int[]{2, 1, 0}, RationalSymmetricInertia.of(matrix(new long[][]{
                {8, 0, 0},
                {0, 0, 4},
                {0, 4, 0}
        })));
    }

    @Test
    public void inertiaIsInvariantUnderCongruence() {
        RationalMatrix form = matrix(new long[][]{
                {0, 1, 0},
                {1, 0, 0},
                {0, 0, -3}
        });
        RationalMatrix change = matrix(new long[][]{
                {1, 2, 0},
                {0, 1, 1},
                {1, 0, 1}
        });
        RationalMatrix transformed = change.transpose().multiply(form).multiply(change);
        assertArrayEquals(RationalSymmetricInertia.of(form), RationalSymmetricInertia.of(transformed));
    }

    private static void assertTrueDegenerate(int[] inertia) {
        org.junit.Assert.assertTrue(inertia[2] > 0);
    }

    private static Rational[][][] zero() {
        Rational[][][] structure = new Rational[3][3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) structure[i][j][k] = Rational.ZERO;
            }
        }
        return structure;
    }

    private static Rational[][][] skew(int[][][] upper) {
        Rational[][][] structure = zero();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 3; k++) structure[i][j][k] = Rational.of(upper[i][j][k]);
            }
        }
        return structure;
    }

    private static RationalMatrix matrix(long[][] rows) {
        Rational[][] values = new Rational[rows.length][rows[0].length];
        for (int i = 0; i < rows.length; i++) {
            for (int j = 0; j < rows[i].length; j++) values[i][j] = Rational.of(rows[i][j]);
        }
        return new RationalMatrix(values);
    }
}
