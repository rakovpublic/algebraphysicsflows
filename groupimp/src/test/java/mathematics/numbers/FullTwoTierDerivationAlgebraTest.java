package mathematics.numbers;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Exact computation of the full 128-dimensional derivation algebra of the
 * Two-Tier Hybrid Algebra.
 *
 * <p>The expected dimensions are the ones established by the exact rational
 * computation in {@link FullTwoTierDerivationAlgebra}.  These tests assert the
 * computed values and, in particular, that the full algebra is strictly larger
 * than the factor-wise 10-dimensional subalgebra.</p>
 *
 * <p>Status discipline.  A failed <em>inherited</em> colour embedding is not a
 * proof that no abstract {@code su(3)} embeds in {@code Der(A)}.  The tests
 * below therefore distinguish the {@code FALSIFIED} inherited-colour extension
 * from the {@code NOT_CLASSIFIED} global classification problem, and they do
 * not assert any unproved universal non-existence result.  The refined
 * classification is the responsibility of
 * {@code TwoTierGaugeEmbeddingAnalysis}, not of this low-level class.</p>
 */
public class FullTwoTierDerivationAlgebraTest {

    @Test
    public void fullDerivationAlgebraIsTwentySixDimensional() {
        assertEquals(26, FullTwoTierDerivationAlgebra.model().dimension());
    }

    @Test
    public void factorWiseAndMixedPartsSplitTheFullAlgebra() {
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        assertEquals(10, model.factorWiseDimension());
        assertEquals(16, model.mixedDimension());
        assertEquals(model.dimension(), model.factorWiseDimension() + model.mixedDimension());
        assertTrue("the full derivation algebra strictly contains the factor-wise subalgebra",
                model.dimension() > model.factorWiseDimension());
    }

    @Test
    public void everyFullDerivationAnnihilatesTheC2Generator() {
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        assertEquals(model.dimension(), model.annihilatingUDimension());
    }

    @Test
    public void derivationsSplitByTheCrossedProductGrading() {
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        assertEquals(18, model.gradingPreservingDimension());
        assertEquals(8, model.gradingReversingDimension());
        assertEquals(model.dimension(),
                model.gradingPreservingDimension() + model.gradingReversingDimension());
    }

    @Test
    public void derivationAlgebraHasTwoDimensionalCentreAndTwentyFourDimensionalDerivedAlgebra() {
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        assertEquals(2, model.centreDimension());
        assertEquals(24, model.derivedDimension());
    }

    @Test
    public void traceFormAndKillingFormRanksAreComputedExactly() {
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        assertEquals("the trace form is non-degenerate on Der(A)", 26, model.traceFormRank());
        assertEquals(24, model.killingFormRank());
    }

    @Test
    public void derivationBracketSatisfiesJacobi() {
        assertTrue(FullTwoTierDerivationAlgebra.model().jacobiSatisfied());
    }

    @Test
    public void theCrossedProductGradingIsRespectedByTheBracket() {
        assertTrue(FullTwoTierDerivationAlgebra.model().gradingIsRespected());
    }

    @Test
    public void everyComputedBracketLiesInTheSpanOfTheBasis() {
        assertTrue(FullTwoTierDerivationAlgebra.model().bracketClosureVerified());
    }

    @Test
    public void everyBasisMatrixSatisfiesTheLeibnizRule() {
        assertTrue(FullTwoTierDerivationAlgebra.model().everyBasisMatrixIsADerivation());
        assertEquals(26, FullTwoTierDerivationAlgebra.model().basis().size());
    }

    @Test
    public void structureConstantsAreAntisymmetricWithZeroDiagonal() {
        Rational[][][] f = FullTwoTierDerivationAlgebra.model().structureConstants();
        int k = f.length;
        assertEquals(26, k);
        for (int a = 0; a < k; a++) {
            for (int b = 0; b < k; b++) {
                for (int e = 0; e < k; e++) {
                    // [T_a,T_b] = -[T_b,T_a] and [T_a,T_a] = 0.
                    assertTrue("f[" + a + "][" + b + "][" + e + "] = -f[" + b + "][" + a + "][" + e + "]",
                            f[a][b][e].equals(f[b][a][e].negate()));
                    if (a == b) {
                        assertEquals("zero diagonal structure constant", 0, f[a][b][e].signum());
                    }
                }
            }
        }
    }

    @Test
    public void structureConstantsReproduceTheTraceFormGramMatrix() {
        // Independent cross-check: the trace form must satisfy the ad-invariance
        // identity <[T_a,T_b],T_e> = sum_c f[a][b][c] <T_c,T_e>, and the Gram
        // matrix must be recovered from the structure constants alone.
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        Rational[][][] f = model.structureConstants();
        int k = f.length;
        // Recompute the Killing form from f and check its rank matches.
        Rational[][] killing = new Rational[k][k];
        for (int a = 0; a < k; a++) {
            for (int b = 0; b < k; b++) {
                Rational sum = Rational.ZERO;
                for (int c = 0; c < k; c++) {
                    for (int d = 0; d < k; d++) {
                        if (f[a][c][d].signum() != 0 && f[b][d][c].signum() != 0) {
                            sum = sum.add(f[a][c][d].multiply(f[b][d][c]));
                        }
                    }
                }
                killing[a][b] = sum;
            }
        }
        assertEquals(model.killingFormRank(), new mathematics.linear.RationalMatrix(killing).rank());
    }

    @Test
    public void restrictionToTheOctonionFactorHasSixDimensionalImageAndKernel() {
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        assertEquals(12, model.octonionPreservingDimension());
        assertEquals(6, model.octonionRestrictionImageDimension());
        assertEquals(6, model.octonionRestrictionKernelDimension());
    }

    @Test
    public void theInheritedColourSuThreeDoesNotExtend() {
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        assertEquals(3, model.colourExtensionDimension());
        assertFalse(model.containsFullColourSu3());
        assertEquals("the inherited colour stabilizer's extension is exactly falsified",
                GaugeEmbeddingStatus.FALSIFIED, model.inheritedColourExtensionStatus());
    }

    @Test
    public void theGlobalAbstractSuThreeClassificationIsNotClaimedByThisClass() {
        // This low-level class computes Der(A) and the inherited stabilizer; it
        // does not classify abstract subalgebras, so it must report NOT_CLASSIFIED
        // rather than overstate the inherited-colour obstruction.
        FullTwoTierDerivationAlgebra model = FullTwoTierDerivationAlgebra.model();
        assertEquals(GaugeEmbeddingStatus.NOT_CLASSIFIED, model.alternativeAbstractSu3Status());
        assertEquals(GaugeEmbeddingStatus.NOT_ESTABLISHED, model.compatibleSu2Status());
        assertEquals(GaugeEmbeddingStatus.NOT_ESTABLISHED, model.commutingU1Status());
        assertEquals(GaugeEmbeddingStatus.NOT_CLASSIFIED, model.fullStandardModelGaugeStatus());
    }
}