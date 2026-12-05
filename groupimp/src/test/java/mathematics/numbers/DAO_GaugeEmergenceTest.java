package mathematics.numbers;

import algebra.concrete.RationalDixonZ2Algebra;
import mathematics.linear.RationalMatrix;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Verifies the emergence of Standard Model gauge symmetries from the DA/O approach.
 */
public final class DAO_GaugeEmergenceTest {

    @Test
    public void testSu3CStabilizerDimension() {
        java.util.List<RationalMatrix> basis = RationalOctonionDerivations.su3StabilizerCandidates();
        assertEquals(8, basis.size());
    }

    @Test
    public void testSu2LGeneratorCount() {
        java.util.List<RationalMatrix> gens = RationalOctonionDerivations.quaternionAdjointGenerators();
        assertEquals(3, gens.size());
    }

    @Test
    public void testU1YGeneratorDimension() {
        RationalMatrix gen = RationalOctonionDerivations.complexPhaseGenerator();
        assertNotNull(gen);
        assertEquals(2, gen.rows());
        assertEquals(2, gen.columns());
    }

    @Test
    public void testJointCommutation() {
        java.util.List<RationalMatrix> su3 = RationalOctonionRepresentationLift.liftSu3(RationalOctonionDerivations.su3StabilizerCandidates());
        java.util.List<RationalMatrix> su2 = RationalOctonionRepresentationLift.liftSu2(RationalOctonionDerivations.quaternionAdjointGenerators());
        RationalMatrix u1 = RationalOctonionRepresentationLift.liftU1(RationalOctonionDerivations.complexPhaseGenerator());

        for (RationalMatrix g1 : su3) {
            for (RationalMatrix g2 : su2) {
                RationalMatrix bracket = g1.multiply(g2).subtract(g2.multiply(g1));
                assertTrue("su3 and su2 must commute", bracket.isZero());
            }
        }

        for (RationalMatrix g1 : su3) {
            RationalMatrix bracket = g1.multiply(u1).subtract(u1.multiply(g1));
            assertTrue("su3 and u1 must commute", bracket.isZero());
        }

        for (RationalMatrix g2 : su2) {
            RationalMatrix bracket = g2.multiply(u1).subtract(u1.multiply(g2));
            assertTrue("su2 and u1 must commute", bracket.isZero());
        }
    }

    @Test
    public void su2AdjointGeneratorsFormAClosedCompactLieAlgebra() {
        List<RationalMatrix> su2 = RationalOctonionDerivations.quaternionAdjointGenerators();
        assertEquals(3, su2.size());

        for (int a = 0; a < su2.size(); a++) {
            for (int b = a + 1; b < su2.size(); b++) {
                assertTrue("su2 must be closed under the commutator",
                        inSpan(su2, commutator(su2.get(a), su2.get(b))));
            }
        }
        for (int a = 0; a < su2.size(); a++) {
            for (int b = 0; b < su2.size(); b++) {
                for (int c = 0; c < su2.size(); c++) {
                    RationalMatrix jacobi = commutator(commutator(su2.get(a), su2.get(b)), su2.get(c))
                            .add(commutator(commutator(su2.get(b), su2.get(c)), su2.get(a)))
                            .add(commutator(commutator(su2.get(c), su2.get(a)), su2.get(b)));
                    assertTrue("su2 Jacobi", jacobi.isZero());
                }
            }
        }

        Rational[][] gram = new Rational[su2.size()][su2.size()];
        for (int a = 0; a < su2.size(); a++) {
            for (int b = 0; b < su2.size(); b++) {
                gram[a][b] = su2.get(a).multiply(su2.get(b)).trace();
            }
        }
        assertTrue("the su2 trace form is negative definite", negativeDefinite(new RationalMatrix(gram)));
    }

    @Test
    public void liftedGaugeGeneratorsLiveInTheDeclaredDisjointBlocks() {
        List<RationalMatrix> su3 = RationalOctonionRepresentationLift.liftSu3(
                RationalOctonionDerivations.su3StabilizerCandidates());
        List<RationalMatrix> su2 = RationalOctonionRepresentationLift.liftSu2(
                RationalOctonionDerivations.quaternionAdjointGenerators());
        RationalMatrix u1 = RationalOctonionRepresentationLift.liftU1(
                RationalOctonionDerivations.complexPhaseGenerator());

        for (RationalMatrix matrix : su3) assertBlockDiagonal(matrix, 0, 8);
        for (RationalMatrix matrix : su2) assertBlockDiagonal(matrix, 8, 12);
        assertBlockDiagonal(u1, 12, 16);
    }

    @Test
    public void suppliedSu3LiftCannotBeTheDerivationRestrictionImage() {
        List<RationalMatrix> su3 = RationalOctonionRepresentationLift.liftSu3(
                RationalOctonionDerivations.su3StabilizerCandidates());
        int restrictionImage = FullTwoTierDerivationAlgebra.model().octonionRestrictionImageDimension();
        assertEquals(8, su3.size());
        assertTrue("the restriction image of Der(A) on O has dimension " + restrictionImage
                        + ", so it cannot contain the supplied 8-dimensional su(3)",
                restrictionImage < su3.size());
    }

    @Test
    public void derivedColorActionIsDistinctFromTheSuppliedBlockLift() {
        // The derived object is the restriction of the eight octonion su(3)
        // generators to the 16-dimensional occupation ideal. The supplied
        // object places the same 8x8 generators in the first block of a 16x16
        // matrix by hand.
        List<RationalMatrix> derived = RestrictedColorStabilizer.model().generators();
        List<RationalMatrix> supplied = RationalOctonionRepresentationLift.liftSu3(
                RationalOctonionDerivations.su3StabilizerCandidates());
        assertEquals(8, derived.size());
        assertEquals(8, supplied.size());
        assertEquals("derived generators are independent", 8, rank(derived));
        assertEquals("supplied generators are independent", 8, rank(supplied));

        // The supplied block lift is supported entirely on indices 0..7.
        for (RationalMatrix matrix : supplied) {
            assertEquals(16, matrix.rows());
            assertEquals(16, matrix.columns());
            for (int r = 0; r < 16; r++) {
                for (int c = 0; c < 16; c++) {
                    if (r >= 8 || c >= 8) {
                        assertEquals("supplied lift is a block lift, entry (" + r + "," + c + ")",
                                Rational.ZERO, matrix.get(r, c));
                    }
                }
            }
        }

        // The derived restriction leaves that block, so it is not the supplied
        // lift under any relabelling of the same block.
        boolean leavesBlock = false;
        for (RationalMatrix matrix : derived) {
            for (int r = 0; r < 16; r++) {
                for (int c = 0; c < 16; c++) {
                    if ((r >= 8 || c >= 8) && matrix.get(r, c).signum() != 0) leavesBlock = true;
                }
            }
        }
        assertTrue("the derived colour restriction is not confined to the 0..7 block", leavesBlock);

        List<RationalMatrix> union = new ArrayList<RationalMatrix>(derived);
        union.addAll(supplied);
        assertEquals("the two 8-dimensional spans are distinct", 16, rank(union));

        // The derived 16-dimensional module is exactly two copies of the
        // 8-dimensional octonion module. The supplied block lift is not that
        // restriction; it is a consistency module placed by hand.
        RestrictedColorStabilizer color = RestrictedColorStabilizer.model();
        assertTrue("the derived colour module is two copies of the octonion module",
                color.twoCopiesOfOctonionModule());
        assertEquals(8, color.independentCount());
        assertTrue(color.closed());
        assertTrue(color.jacobi());
        assertTrue(color.compact());
    }

    private static int rank(List<RationalMatrix> matrices) {
        int size = matrices.get(0).rows();
        Rational[][] rows = new Rational[size * size][matrices.size()];
        for (int k = 0; k < matrices.size(); k++) {
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) rows[r * size + c][k] = matrices.get(k).get(r, c);
            }
        }
        return new RationalMatrix(rows).rank();
    }

    private static RationalMatrix commutator(RationalMatrix a, RationalMatrix b) {
        return a.multiply(b).subtract(b.multiply(a));
    }

    private static boolean inSpan(List<RationalMatrix> basis, RationalMatrix candidate) {
        int size = basis.get(0).rows();
        List<RationalMatrix> trial = new ArrayList<RationalMatrix>(basis);
        trial.add(candidate);
        return new RationalMatrix(flatten(trial, size)).rank()
                == new RationalMatrix(flatten(basis, size)).rank();
    }

    private static Rational[][] flatten(List<RationalMatrix> matrices, int size) {
        Rational[][] rows = new Rational[size * size][matrices.size()];
        for (int k = 0; k < matrices.size(); k++) {
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    rows[r * size + c][k] = matrices.get(k).get(r, c);
                }
            }
        }
        return rows;
    }

    private static boolean negativeDefinite(RationalMatrix form) {
        RationalMatrix negated = form.scale(Rational.of(-1));
        for (int k = 1; k <= negated.rows(); k++) {
            Rational[][] minor = new Rational[k][k];
            for (int r = 0; r < k; r++) {
                for (int c = 0; c < k; c++) minor[r][c] = negated.get(r, c);
            }
            if (new RationalMatrix(minor).determinant().signum() <= 0) return false;
        }
        return true;
    }

    private static void assertBlockDiagonal(RationalMatrix matrix, int start, int end) {
        assertEquals(16, matrix.rows());
        assertEquals(16, matrix.columns());
        for (int r = 0; r < 16; r++) {
            for (int c = 0; c < 16; c++) {
                boolean inBlock = r >= start && r < end && c >= start && c < end;
                if (!inBlock) {
                    assertEquals("entry (" + r + "," + c + ") must vanish outside the block",
                            Rational.ZERO, matrix.get(r, c));
                }
            }
        }
    }
}
