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
        // A compact semisimple algebra has negative-definite Killing form.
        // Inertia (12,12,0) is indefinite, so s is a non-compact real form.
        int[] inertia = analysis().killingInertia();
        assertEquals(3, inertia.length);
        assertEquals("no radical", 0, inertia[2]);
        assertTrue("indefinite Killing form", inertia[0] > 0 && inertia[1] > 0);
        assertEquals(12, inertia[0]);
        assertEquals(12, inertia[1]);
    }

    @Test
    public void theDerivedAlgebraHasEightSimpleFactorsEachOfDimensionThree() {
        TwoTierGaugeEmbeddingAnalysis a = analysis();
        assertEquals("eight simple factors", 8, a.simpleFactorCount());
        assertEquals("generic centroid element has eight distinct eigenvalues",
                8, a.distinctEigenvalueCount());
        List<Integer> dims = a.simpleFactorDimensions();
        assertEquals(8, dims.size());
        for (int d : dims) assertEquals("each simple factor is 3-dimensional", 3, d);
        assertEquals("dimensions sum to dim s", 24, sum(dims));
        assertEquals(3, a.largestSimpleFactorDimension());
        assertTrue(a.allSimpleFactorsHaveDimensionAtMostThree());
        assertEquals(8, a.rank());
    }

    @Test
    public void noAbstractSuThreeEmbedsInTheFullDerivationAlgebra() {
        // su(3) is absolutely simple of dimension 8; s is a sum of 3-dimensional
        // simple factors, so su(3) cannot embed.  This is an exact obstruction.
        TwoTierGaugeEmbeddingAnalysis a = analysis();
        assertTrue(a.allSimpleFactorsHaveDimensionAtMostThree());
        assertEquals(GaugeEmbeddingStatus.FALSIFIED, a.abstractSu3Status());
        assertEquals(GaugeEmbeddingStatus.FALSIFIED, a.fullStandardModelGaugeStatus());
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

        // The Killing form on the candidate is negative definite (compact su(2)).
        int[] inertia = a.su2KillingInertia();
        assertEquals(0, inertia[0]);
        assertEquals(3, inertia[1]);
        assertEquals(0, inertia[2]);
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
}