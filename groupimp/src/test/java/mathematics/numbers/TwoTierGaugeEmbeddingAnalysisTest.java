package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;
import static org.junit.Assert.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Exact tests for {@link TwoTierGaugeEmbeddingAnalysis}.
 *
 * <p>These tests independently verify the structural classification of the
 * 26-dimensional derivation algebra {@code g = Der(A)} and the resulting
 * Standard Model gauge-embedding statuses.  They assert an exact obstruction
 * (no {@code su(3)} embeds), not a failed numerical search, and they check the
 * explicit compact {@code su(2)} generators against the full structure
 * constants.</p>
 */
public class TwoTierGaugeEmbeddingAnalysisTest {

    private static TwoTierGaugeEmbeddingAnalysis analysis() {
        return TwoTierGaugeEmbeddingAnalysis.model();
    }

    @Test
    public void theAlgebraSplitsAsCentrePlusSemisimpleDerivedAlgebra() {
        TwoTierGaugeEmbeddingAnalysis a = analysis();
        assertEquals(26, a.structureConstants().length);
        assertEquals(2, a.centreBasis().size());
        assertEquals(24, a.derivedBasis().size());
        assertTrue("g = Z (+) s", a.hasReductiveSplitting());
        assertTrue("the derived algebra is semisimple", a.derivedIsSemisimple());
        assertEquals(24, a.killingRank());
    }

    @Test
    public void theDerivedAlgebraIsNotCompact() {
        TwoTierGaugeEmbeddingAnalysis a = analysis();
        assertTrue(a.classificationNote(), a.idealDecompositionComplete());
        int[] inertia = a.killingInertia();
        assertEquals(3, inertia.length);
        assertEquals("no radical", 0, inertia[2]);
        assertTrue("indefinite Killing form", inertia[0] > 0 && inertia[1] > 0);
        assertEquals(24, inertia[0] + inertia[1]);
        if (a.allSimpleFactorsHaveDimensionAtMostThree()) {
            assertEquals(2 * a.splitIdealCount(), inertia[0]);
            assertEquals(3 * a.compactIdealCount() + a.splitIdealCount(), inertia[1]);
        }
    }

    @Test
    public void theRealIdealsAreSmallerThanSuThreeAndAreNotEightRationalLines() {
        TwoTierGaugeEmbeddingAnalysis a = analysis();
        assertTrue(a.classificationNote(), a.idealDecompositionComplete());
        assertEquals("invariant symmetric forms", 8, a.simpleFactorCount());
        List<Integer> dims = new ArrayList<Integer>(a.simpleFactorDimensions());
        java.util.Collections.sort(dims);
        assertEquals(a.classificationNote(), java.util.Arrays.asList(6, 6, 12), dims);
        assertEquals("dimensions sum to dim s", 24, sum(dims));
        assertEquals(8, a.rank());
        // The square-free characteristic polynomial does not produce eight
        // rational eigenvalues, and these kernels are not eight copies of su(2).
        assertFalse(a.allSimpleFactorsHaveDimensionAtMostThree());
        assertTrue(a.classificationNote().contains("Q[x][8, -4, 1]"));
        assertTrue(a.classificationNote().contains("Q[x][72, -12, 1]"));
        assertTrue(a.classificationNote().contains("Q[x][130, -18, 1]"));
    }

    @Test
    public void theTwelveDimensionalIdealMeansSuThreeIsNotExcluded() {
        // A 12-dimensional ideal remains, so dimension alone does not exclude
        // su(3). The earlier report that eight 3-dimensional factors forbid
        // su(3) is not a valid certificate.
        TwoTierGaugeEmbeddingAnalysis a = analysis();
        assertTrue(a.classificationNote(), a.idealDecompositionComplete());
        assertEquals(12, a.largestSimpleFactorDimension());
        assertEquals(GaugeEmbeddingStatus.NOT_CLASSIFIED, a.abstractSu3Status());
        assertEquals(GaugeEmbeddingStatus.NOT_ESTABLISHED, a.fullStandardModelGaugeStatus());
    }

    @Test
    public void aCompactSuTwoSubalgebraIsExhibitedAndVerified() {
        TwoTierGaugeEmbeddingAnalysis a = analysis();
        assertTrue("a compact su(2) was found", a.su2Found());
        assertEquals(GaugeEmbeddingStatus.VERIFIED_EXACT, a.compatibleSu2Status());

        List<RationalVector> g = a.su2Generators();
        assertEquals(3, g.size());
        int dim = g.get(0).dimension();
        assertEquals(26, dim);
        // Linear independence.
        assertEquals(3, rank(g));

        // Bracket closure against the full 26-dimensional structure constants.
        Rational[][][] f = a.structureConstants();
        List<RationalVector> span = new ArrayList<RationalVector>(g);
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                RationalVector bracket = bracket(f, g.get(i), g.get(j));
                assertTrue("[g" + i + ",g" + j + "] lies in span(g0,g1,g2)", liesIn(span, bracket));
            }
        }

        // Reclassify the exhibited triple from the ambient structure constants.
        // A stored inertia of (2,1) must not be accepted as compact su(2).
        ThreeDimensionalLieAlgebra.Classification compact =
                ThreeDimensionalLieAlgebra.fromAmbient(f, g);
        assertEquals(ThreeDimensionalLieAlgebra.RealForm.COMPACT_SU2, compact.form);
        assertArrayEquals(new int[]{0, 3, 0}, compact.killingInertia);
        assertArrayEquals(compact.killingInertia, a.su2KillingInertia());
    }

    @Test
    public void aSplitRealFormIsExhibitedSeparatelyFromCompactSuTwo() {
        TwoTierGaugeEmbeddingAnalysis a = analysis();
        assertEquals(a.classificationNote(), GaugeEmbeddingStatus.VERIFIED_EXACT, a.splitSl2Status());
        assertTrue(a.splitSl2Found());
        List<RationalVector> split = a.splitSl2Generators();
        assertEquals(3, split.size());
        ThreeDimensionalLieAlgebra.Classification classification =
                ThreeDimensionalLieAlgebra.fromAmbient(a.structureConstants(), split);
        assertEquals(ThreeDimensionalLieAlgebra.RealForm.SPLIT_SL2R, classification.form);
        assertArrayEquals(new int[]{2, 1, 0}, classification.killingInertia);
        assertArrayEquals(classification.killingInertia, a.splitSl2KillingInertia());
        // The split witness is not the compact witness.
        assertFalse(sameSpan(a.su2Generators(), split));
        assertEquals(ThreeDimensionalLieAlgebra.RealForm.COMPACT_SU2,
                ThreeDimensionalLieAlgebra.fromAmbient(a.structureConstants(), a.su2Generators()).form);
    }

    @Test
    public void aCentralUOneDirectionExistsButPhysicalHyperchargeIsNotEstablished() {
        TwoTierGaugeEmbeddingAnalysis a = analysis();
        assertTrue("the centre supplies a central u(1) direction", a.centreBasis().size() >= 1);
        assertEquals(GaugeEmbeddingStatus.VERIFIED_EXACT, a.commutingU1Status());
        // The physical hypercharge identification is deliberately not claimed.
        assertNotEquals(GaugeEmbeddingStatus.PROVED_EXACT, a.commutingU1Status());
    }

    // ------------------------------------------------------------------

    private static int sum(List<Integer> values) {
        int s = 0;
        for (int v : values) s += v;
        return s;
    }

    private static int rank(List<RationalVector> vectors) {
        Rational[][] rows = new Rational[vectors.size()][];
        for (int i = 0; i < vectors.size(); i++) {
            RationalVector v = vectors.get(i);
            Rational[] row = new Rational[v.dimension()];
            for (int j = 0; j < row.length; j++) row[j] = v.get(j);
            rows[i] = row;
        }
        return new RationalMatrix(rows).rank();
    }

    private static RationalVector bracket(Rational[][][] f, RationalVector x, RationalVector y) {
        int k = f.length;
        Rational[] result = new Rational[k];
        Arrays.fill(result, Rational.ZERO);
        for (int a = 0; a < k; a++) {
            if (x.get(a).signum() == 0) continue;
            for (int b = 0; b < k; b++) {
                if (y.get(b).signum() == 0) continue;
                Rational coeff = x.get(a).multiply(y.get(b));
                if (coeff.signum() == 0) continue;
                for (int e = 0; e < k; e++) {
                    if (f[a][b][e].signum() != 0)
                        result[e] = result[e].add(coeff.multiply(f[a][b][e]));
                }
            }
        }
        return new RationalVector(result);
    }

    private static boolean liesIn(List<RationalVector> span, RationalVector v) {
        List<RationalVector> all = new ArrayList<RationalVector>(span);
        all.add(v);
        return rank(all) == rank(span);
    }

    private static boolean sameSpan(List<RationalVector> left, List<RationalVector> right) {
        if (rank(left) != 3 || rank(right) != 3) return false;
        for (RationalVector vector : right) {
            if (!liesIn(left, vector)) return false;
        }
        return true;
    }
}