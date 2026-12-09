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
    public void theDerivedAlgebraDecomposesIntoFourSixDimensionalIdeals() {
        TwoTierGaugeEmbeddingAnalysis a = analysis();
        assertTrue(a.classificationNote(), a.idealDecompositionComplete());
        assertEquals("invariant symmetric forms = absolutely simple factors",
                8, a.simpleFactorCount());
        List<Integer> dims = new ArrayList<Integer>(a.rationalIdealDimensions());
        java.util.Collections.sort(dims);
        assertEquals(a.classificationNote(), java.util.Arrays.asList(6, 6, 6, 6), dims);
        assertEquals("dimensions sum to dim s", 24, sum(dims));
        assertEquals(8, a.rank());
        assertEquals(6, a.largestSimpleFactorDimension());
        assertTrue("every rational ideal is smaller than 8", a.decomposesIntoIdealsBelowDimensionEight());
        // A 6-dimensional ideal is 3-dimensional over a quadratic centroid field,
        // so it is not an eight-dimensional su(3).
        assertFalse(a.allSimpleFactorsHaveDimensionAtMostThree());
    }

    @Test
    public void theFourIdealsAreExactDirectSummandsAndEachIsAFormOfSlTwo() {
        TwoTierGaugeEmbeddingAnalysis a = analysis();
        Rational[][][] f = a.structureConstants();
        List<RationalVector> derived = a.derivedBasis();
        List<List<RationalVector>> bases = a.idealBases();
        assertEquals(4, bases.size());

        List<RationalVector> union = new ArrayList<RationalVector>();
        for (int i = 0; i < bases.size(); i++) {
            List<RationalVector> ideal = lift(bases.get(i), derived);
            assertEquals(6, ideal.size());
            union.addAll(ideal);
            // Closed under the ambient bracket.
            for (RationalVector x : ideal) {
                for (RationalVector y : ideal) {
                    assertTrue("ideal " + i + " is closed", liesIn(ideal, bracket(f, x, y)));
                }
            }
            // Each ideal is a form of sl(2) over a degree-2 field.
            Rational[][][] local = TwoTierDerivedIdealStructure.structureOn(f, ideal);
            TwoTierDerivedIdealStructure.Report report = TwoTierDerivedIdealStructure.analyze(local);
            assertEquals(6, report.dimension);
            assertTrue(report.reason, report.semisimple);
            assertTrue(report.reason, report.centroidIsAField);
            assertEquals(GaugeEmbeddingStatus.PROVED_EXACT, report.centroidFieldStatus);
            assertEquals(PolynomialIrreducibility.Status.IRREDUCIBLE, report.centroidIrreducibility);
            assertEquals(2, report.centroidDimension);
            assertEquals(2, report.centroidMinimalDegree);
            assertTrue(report.reason, report.simple);
            assertTrue(report.reason, report.formOfSl2);
            assertTrue(report.reason, report.blocksAbstractSu3);
        }
        assertEquals("the four ideals span the derived algebra", 24, rank(union));

        // Distinct ideals commute: their brackets vanish.
        for (int i = 0; i < bases.size(); i++) {
            List<RationalVector> left = lift(bases.get(i), derived);
            for (int j = i + 1; j < bases.size(); j++) {
                List<RationalVector> right = lift(bases.get(j), derived);
                for (RationalVector x : left) {
                    for (RationalVector y : right) {
                        assertTrue("[I" + i + ",I" + j + "] = 0", isZero(bracket(f, x, y)));
                    }
                }
            }
        }
    }

    @Test
    public void theUnionOfTwoSixDimensionalIdealsHasNoDegreeFourFieldCentroid() {
        // The withdrawn checkpoint claim was that a 12-dimensional ideal has a
        // degree-four field centroid. Its union with another 6-dimensional ideal
        // is exactly such a 12-dimensional ideal, and its centroid is Q(i) x Q(i),
        // not a field.
        TwoTierGaugeEmbeddingAnalysis a = analysis();
        Rational[][][] f = a.structureConstants();
        List<RationalVector> derived = a.derivedBasis();
        List<List<RationalVector>> bases = a.idealBases();
        List<RationalVector> twelve = new ArrayList<RationalVector>();
        twelve.addAll(lift(bases.get(0), derived));
        twelve.addAll(lift(bases.get(1), derived));
        assertEquals(12, twelve.size());
        Rational[][][] local = TwoTierDerivedIdealStructure.structureOn(f, twelve);
        TwoTierDerivedIdealStructure.Report report = TwoTierDerivedIdealStructure.analyze(local);
        assertEquals(12, report.dimension);
        assertEquals(4, report.centroidDimension);
        assertFalse("centroid is Q(i) x Q(i), not a field", report.centroidIsAField);
        assertEquals(GaugeEmbeddingStatus.FALSIFIED, report.centroidFieldStatus);
        assertEquals(PolynomialIrreducibility.Status.REDUCIBLE, report.centroidIrreducibility);
        assertTrue(report.hasNontrivialIdempotent);
        assertEquals(6, report.idempotentImageDimension);
        assertFalse(report.simple);
        assertFalse(report.formOfSl2);
    }

    @Test
    public void noAbstractSuThreeEmbedsInTheDerivedAlgebra() {
        TwoTierGaugeEmbeddingAnalysis a = analysis();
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

    /** Lifts coordinates in the derived basis to ambient vectors. */
    private static List<RationalVector> lift(List<RationalVector> coordinates,
            List<RationalVector> derivedBasis) {
        int dimension = derivedBasis.get(0).dimension();
        List<RationalVector> result = new ArrayList<RationalVector>();
        for (RationalVector coordinate : coordinates) {
            Rational[] values = new Rational[dimension];
            Arrays.fill(values, Rational.ZERO);
            for (int i = 0; i < coordinate.dimension(); i++) {
                if (coordinate.get(i).signum() == 0) continue;
                for (int j = 0; j < dimension; j++) {
                    if (derivedBasis.get(i).get(j).signum() != 0) {
                        values[j] = values[j].add(
                                coordinate.get(i).multiply(derivedBasis.get(i).get(j)));
                    }
                }
            }
            result.add(new RationalVector(values));
        }
        return result;
    }

    private static boolean isZero(RationalVector vector) {
        for (int i = 0; i < vector.dimension(); i++) {
            if (vector.get(i).signum() != 0) return false;
        }
        return true;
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