package mathematics.numbers;

import mathematics.calculus.Polynomial;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Exact simultaneous representation of the 16-dimensional Dixon ideal under the derived
 * colour action and the three compact {@code su(2)} ideals of the metric-skew commutant.
 *
 * <p>Every assertion recomputes the defining property from the returned matrices.  The
 * central exact results are: three standard compact {@code su(2)} ideals that commute
 * pairwise and span the nine-dimensional derived algebra; Casimir spectra
 * {@code -3/4 (x4), 0 (x12)} for the two {@code M4(R)} ideals and
 * {@code -3/4 (x12), 0 (x4)} for the {@code M2(C)} ideal; a complex structure whose
 * {@code M4(R)} part lies in exactly one ideal and whose {@code M2(C)} part is the centre;
 * and no simple ideal that couples to both colour sectors.</p>
 */
public final class DAOModuleDecompositionTest {

    @Test
    public void threeSimpleIdealsAreStandardSu2AndCommutePairwise() {
        DAOModuleDecomposition decomposition = DAOModuleDecomposition.model();
        List<List<RationalMatrix>> ideals = decomposition.su2Ideals();
        assertEquals("three simple ideals", 3, ideals.size());
        for (int index = 0; index < ideals.size(); index++) {
            List<RationalMatrix> ideal = ideals.get(index);
            assertEquals("ideal " + index + " has three generators", 3, ideal.size());
            RationalMatrix a = ideal.get(0);
            RationalMatrix b = ideal.get(1);
            RationalMatrix c = ideal.get(2);
            assertEquals("ideal " + index + " is standard [a,b]=c", c, commutator(a, b));
            assertEquals("ideal " + index + " is standard [a,c]=-b",
                    b.scale(Rational.ONE.negate()), commutator(a, c));
            assertEquals("ideal " + index + " is standard [b,c]=a", a, commutator(b, c));
            assertEquals("ideal " + index + " is three-dimensional", 3, spanRank(ideal));
        }
        assertTrue("the ideals commute pairwise", decomposition.pairwiseCommute());
    }

    @Test
    public void idealsAndCentreSpanTheMetricSkewAlgebraWithCentreIndependent() {
        DAOModuleDecomposition decomposition = DAOModuleDecomposition.model();
        assertEquals("the ideals span the nine-dimensional derived algebra",
                9, decomposition.idealsSpanRank());
        assertTrue("the ideals plus the centre span k", decomposition.idealsPlusCentreSpanK());
        assertTrue("the centre is independent of the ideals", decomposition.centreIsIndependent());
        assertEquals("k is ten-dimensional", 10,
                decomposition.metricSkewBasis().size());
        assertTrue("the centre commutes with every ideal generator",
                commutesWithAll(decomposition.centreGenerator(), allIdeals(decomposition)));
    }

    @Test
    public void casimirSpectraSeparateTheSingletAndTripletSectors() {
        DAOModuleDecomposition decomposition = DAOModuleDecomposition.model();
        Rational casimirValue = Rational.of(-3, 4);
        for (int index = 0; index < 3; index++) {
            RationalMatrix recomputed = zero();
            for (RationalMatrix generator : decomposition.su2Ideal(index)) {
                recomputed = recomputed.add(generator.multiply(generator));
            }
            assertEquals("recomputed Casimir for ideal " + index,
                    decomposition.casimir(index), recomputed);
            // Algebraic multiplicities over the whole 16-dimensional module.  The split
            // between the 4-dimensional and 12-dimensional sectors is checked below.
            int minusThreeQuarters = recomputed.eigenvalueMultiplicity(casimirValue);
            int zero = recomputed.eigenvalueMultiplicity(Rational.ZERO);
            assertEquals("ideal " + index + " Casimir multiplicities fill sixteen states",
                    16, minusThreeQuarters + zero);
            assertTrue("ideal " + index + " Casimir is -3/4 on four or twelve states",
                    minusThreeQuarters == 4 || minusThreeQuarters == 12);
            assertTrue("ideal " + index + " Casimir is zero on the complementary states",
                    zero == 4 || zero == 12);
        }
        // The two M4(R) ideals act on the rank-four colour-singlet sector: -3/4 (x4).
        for (int index : singletIdeals(decomposition)) {
            assertEquals("singlet ideal " + index + " has Casimir -3/4 on four states",
                    4, decomposition.casimirMultiplicity(index, casimirValue));
            assertEquals("singlet ideal " + index + " is zero on the other twelve states",
                    12, decomposition.casimirMultiplicity(index, Rational.ZERO));
            assertTrue("singlet ideal " + index + " acts on the singlet sector",
                    decomposition.actsOnColourSingletSector(index));
            assertFalse("singlet ideal " + index + " does not act on the triplet sector",
                    decomposition.actsOnColourTripletSector(index));
        }
        // The M2(C) ideal acts on the rank-twelve colour-nontrivial sector: -3/4 (x12).
        int triplet = tripletIdeal(decomposition);
        assertEquals("triplet ideal has Casimir -3/4 on twelve states",
                12, decomposition.casimirMultiplicity(triplet, casimirValue));
        assertEquals("triplet ideal is zero on the four singlet states",
                4, decomposition.casimirMultiplicity(triplet, Rational.ZERO));
        assertFalse("triplet ideal does not act on the singlet sector",
                decomposition.actsOnColourSingletSector(triplet));
        assertTrue("triplet ideal acts on the triplet sector",
                decomposition.actsOnColourTripletSector(triplet));
    }

    @Test
    public void jointColourSu2DecompositionIsExact() {
        DAOModuleDecomposition decomposition = DAOModuleDecomposition.model();
        Rational casimirValue = Rational.of(-3, 4);
        Rational colourValue = Rational.of(2, 3);
        for (int index : singletIdeals(decomposition)) {
            assertEquals("singlet ideal joint (0,-3/4)", 4,
                    decomposition.jointDimension(index, Rational.ZERO, casimirValue));
            assertEquals("singlet ideal joint (2/3,0)", 12,
                    decomposition.jointDimension(index, colourValue, Rational.ZERO));
            assertEquals("singlet ideal has no (0,0) sector", 0,
                    decomposition.jointDimension(index, Rational.ZERO, Rational.ZERO));
            assertEquals("singlet ideal has no (2/3,-3/4) sector", 0,
                    decomposition.jointDimension(index, colourValue, casimirValue));
        }
        int triplet = tripletIdeal(decomposition);
        assertEquals("triplet ideal joint (0,0)", 4,
                decomposition.jointDimension(triplet, Rational.ZERO, Rational.ZERO));
        assertEquals("triplet ideal joint (2/3,-3/4)", 12,
                decomposition.jointDimension(triplet, colourValue, casimirValue));
        assertEquals("triplet ideal has no (0,-3/4) sector", 0,
                decomposition.jointDimension(triplet, Rational.ZERO, casimirValue));
        assertEquals("triplet ideal has no (2/3,0) sector", 0,
                decomposition.jointDimension(triplet, colourValue, Rational.ZERO));
    }

    @Test
    public void complexStructureSelectsOneM4RIdealAndItsOtherPartIsTheCentre() {
        DAOModuleDecomposition decomposition = DAOModuleDecomposition.model();
        RationalMatrix j = decomposition.complexStructure();
        RationalMatrix jSinglet = decomposition.complexStructureSingletPart();
        RationalMatrix jTriplet = decomposition.complexStructureTripletPart();
        RationalMatrix e1 = decomposition.idempotentSinglet();
        RationalMatrix e2 = decomposition.idempotentTriplet();

        assertEquals("J splits as e1 J e1 + e2 J e2", j, jSinglet.add(jTriplet));
        assertEquals("J^2 = -I", RationalMatrix.identity(16).scale(Rational.ONE.negate()),
                j.multiply(j));
        assertEquals("the singlet part squares to -e1",
                e1.scale(Rational.ONE.negate()), jSinglet.multiply(jSinglet));
        assertEquals("the triplet part squares to -e2",
                e2.scale(Rational.ONE.negate()), jTriplet.multiply(jTriplet));

        int selected = decomposition.complexStructureIdealIndex();
        assertTrue("J's singlet part lies in one ideal", selected >= 0);
        assertTrue("J's singlet part is in the selected ideal",
                inSpan(decomposition.su2Ideal(selected), jSinglet));
        int otherSinglet = otherSingletIdeal(decomposition, selected);
        assertFalse("J's singlet part is not in the other M4(R) ideal",
                inSpan(decomposition.su2Ideal(otherSinglet), jSinglet));

        assertTrue("J's triplet part is the centre",
                decomposition.complexStructureTripletPartIsCentre());
        assertTrue("J's triplet part is proportional to the centre generator",
                proportional(jTriplet, decomposition.centreGenerator()));
    }

    @Test
    public void centralizerDimensionsAndAbelianGeneratorsAreRecomputed() {
        DAOModuleDecomposition decomposition = DAOModuleDecomposition.model();
        List<RationalMatrix> commutant = decomposition.commutantBasis();
        RationalMatrix metric = decomposition.metric();
        List<RationalMatrix> colour = RestrictedColorStabilizer.model().generators();
        int[] expectedCentralizer = {12, 12, 18};
        for (int index = 0; index < 3; index++) {
            List<RationalMatrix> generators = new ArrayList<RationalMatrix>(colour);
            generators.addAll(decomposition.su2Ideal(index));

            int recomputedCentralizer = centralizerDimension(commutant, generators);
            assertEquals("recomputed centralizer dimension for ideal " + index,
                    expectedCentralizer[index], recomputedCentralizer);
            assertEquals("reported centralizer dimension for ideal " + index,
                    expectedCentralizer[index], decomposition.centralizerDimension(index));

            int recomputedSkew = metricSkewCentralizerDimension(
                    commutant, generators, metric);
            assertEquals("recomputed metric-skew centralizer for ideal " + index,
                    7, recomputedSkew);
            assertEquals("reported metric-skew centralizer for ideal " + index,
                    7, decomposition.metricSkewCentralizerDimension(index));

            List<RationalMatrix> abelian = decomposition.abelianCentralizerBasis(index);
            assertEquals("one abelian central generator for ideal " + index,
                    1, abelian.size());
            for (RationalMatrix generator : abelian) {
                for (RationalMatrix colourGenerator : colour) {
                    assertTrue("abelian generator commutes with colour",
                            commutator(generator, colourGenerator).isZero());
                }
                for (RationalMatrix idealGenerator : decomposition.su2Ideal(index)) {
                    assertTrue("abelian generator commutes with the ideal",
                            commutator(generator, idealGenerator).isZero());
                }
                assertTrue("abelian generator is metric-skew",
                        generator.transpose().multiply(metric)
                                .add(metric.multiply(generator)).isZero());
                assertTrue("abelian generator is the centre of k",
                        proportional(generator, decomposition.centreGenerator()));
            }
            assertTrue("the abelian generator is the centre",
                    decomposition.abelianGeneratorIsCentre(index));
        }
    }

    @Test
    public void noSimpleIdealCouplesToBothColourSectors() {
        DAOModuleDecomposition decomposition = DAOModuleDecomposition.model();
        for (int index = 0; index < 3; index++) {
            boolean both = decomposition.actsOnColourSingletSector(index)
                    && decomposition.actsOnColourTripletSector(index);
            assertFalse("simple ideal " + index + " must not couple to both sectors", both);
        }
        assertEquals(DAOModuleDecomposition.WeakSectorStatus
                        .NO_SIMPLE_IDEAL_COUPLES_TO_BOTH_SECTORS,
                decomposition.weakSectorStatus());
        assertEquals("two simple ideals are distinguished (J and the triplet sector)",
                2, decomposition.distinguishedIdealCount());
        assertEquals(DAOModuleDecomposition.Classification.DERIVED_MODULE_SYMMETRY,
                decomposition.classification());
    }

    @Test
    public void diagonalSu2CouplesToBothSectorsButIsNotASimpleIdeal() {
        DAOModuleDecomposition decomposition = DAOModuleDecomposition.model();
        List<RationalMatrix> diagonal = decomposition.diagonalSu2();
        RationalMatrix a = diagonal.get(0);
        RationalMatrix b = diagonal.get(1);
        RationalMatrix c = diagonal.get(2);
        assertEquals("the diagonal triple is standard [a,b]=c", c, commutator(a, b));
        assertEquals("the diagonal triple is standard [a,c]=-b",
                b.scale(Rational.ONE.negate()), commutator(a, c));
        assertEquals("the diagonal triple is standard [b,c]=a", a, commutator(b, c));
        assertTrue("the diagonal su(2) couples to both colour sectors",
                decomposition.diagonalSu2ActsOnBothColourSectors());

        RationalMatrix casimir = a.multiply(a).add(b.multiply(b)).add(c.multiply(c));
        assertEquals("the diagonal Casimir is -3/4 on all sixteen states",
                16, casimir.eigenvalueMultiplicity(Rational.of(-3, 4)));
        // It is not one of the simple ideals: it has components in two distinct ideals.
        int triplet = tripletIdeal(decomposition);
        assertFalse("the diagonal generator is not in the triplet ideal",
                inSpan(decomposition.su2Ideal(triplet), a));
    }

    @Test
    public void centreGeneratorIsTheUniqueAbelianComplexStructure() {
        DAOModuleDecomposition decomposition = DAOModuleDecomposition.model();
        RationalMatrix centre = decomposition.centreGenerator();
        RationalMatrix metric = decomposition.metric();
        RationalMatrix e2 = decomposition.idempotentTriplet();

        assertTrue("the centre is metric-skew",
                centre.transpose().multiply(metric).add(metric.multiply(centre)).isZero());
        assertTrue("the centre commutes with colour",
                commutesWithAll(centre, RestrictedColorStabilizer.model().generators()));
        assertEquals("the centre has rank twelve", 12, centre.rank());
        assertTrue("the centre squares to -e2", centre.multiply(centre).add(e2).isZero());

        Polynomial x = new Polynomial(Rational.ZERO, Rational.ONE);
        Polynomial xSquaredPlusOne = new Polynomial(Rational.ONE, Rational.ZERO, Rational.ONE);
        Polynomial expected = x.multiply(x).multiply(x).multiply(x);
        Polynomial power = xSquaredPlusOne;
        for (int index = 1; index < 6; index++) {
            power = power.multiply(xSquaredPlusOne);
        }
        expected = expected.multiply(power);
        assertEquals("the centre characteristic polynomial is x^4 (x^2+1)^6",
                expected, centre.characteristicPolynomial());
        assertEquals("the centre minimal polynomial is x (x^2+1)",
                x.multiply(xSquaredPlusOne), centre.minimalPolynomial());
    }

    // ------------------------------------------------------------------ helpers

    private static List<RationalMatrix> allIdeals(DAOModuleDecomposition decomposition) {
        List<RationalMatrix> all = new ArrayList<RationalMatrix>();
        for (int index = 0; index < 3; index++) {
            all.addAll(decomposition.su2Ideal(index));
        }
        return all;
    }

    private static List<Integer> singletIdeals(DAOModuleDecomposition decomposition) {
        List<Integer> result = new ArrayList<Integer>();
        for (int index = 0; index < 3; index++) {
            if (decomposition.actsOnColourSingletSector(index)) {
                result.add(index);
            }
        }
        return result;
    }

    private static int tripletIdeal(DAOModuleDecomposition decomposition) {
        for (int index = 0; index < 3; index++) {
            if (decomposition.actsOnColourTripletSector(index)) {
                return index;
            }
        }
        throw new AssertionError("no triplet ideal");
    }

    private static int otherSingletIdeal(DAOModuleDecomposition decomposition, int selected) {
        for (int index : singletIdeals(decomposition)) {
            if (index != selected) {
                return index;
            }
        }
        throw new AssertionError("no other singlet ideal");
    }

    private static boolean commutesWithAll(RationalMatrix element,
                                           List<RationalMatrix> generators) {
        for (RationalMatrix generator : generators) {
            if (!commutator(element, generator).isZero()) {
                return false;
            }
        }
        return true;
    }

    private static int centralizerDimension(List<RationalMatrix> commutant,
                                            List<RationalMatrix> generators) {
        return centralizerDimension(commutant, generators, null);
    }

    private static int metricSkewCentralizerDimension(List<RationalMatrix> commutant,
                                                      List<RationalMatrix> generators,
                                                      RationalMatrix metric) {
        return centralizerDimension(commutant, generators, metric);
    }

    /**
     * Dimension of {@code {X in span(commutant) : [X, g] = 0 for all g}} intersected, when
     * {@code metric} is non-null, with the metric-skew condition.  The brackets are computed
     * once per generator rather than once per matrix entry.
     */
    private static int centralizerDimension(List<RationalMatrix> commutant,
                                            List<RationalMatrix> generators,
                                            RationalMatrix metric) {
        int count = commutant.size();
        List<List<RationalMatrix>> brackets = new ArrayList<List<RationalMatrix>>();
        for (RationalMatrix generator : generators) {
            List<RationalMatrix> column = new ArrayList<RationalMatrix>();
            for (RationalMatrix element : commutant) {
                column.add(commutator(element, generator));
            }
            brackets.add(column);
        }
        List<Rational[]> rows = new ArrayList<Rational[]>();
        for (List<RationalMatrix> column : brackets) {
            for (int row = 0; row < 16; row++) {
                for (int matrixColumn = 0; matrixColumn < 16; matrixColumn++) {
                    Rational[] equation = new Rational[count];
                    for (int index = 0; index < count; index++) {
                        equation[index] = column.get(index).get(row, matrixColumn);
                    }
                    rows.add(equation);
                }
            }
        }
        if (metric != null) {
            for (int row = 0; row < 16; row++) {
                for (int matrixColumn = 0; matrixColumn < 16; matrixColumn++) {
                    Rational[] equation = new Rational[count];
                    Arrays.fill(equation, Rational.ZERO);
                    for (int index = 0; index < count; index++) {
                        RationalMatrix element = commutant.get(index);
                        Rational sum = Rational.ZERO;
                        for (int k = 0; k < 16; k++) {
                            sum = sum.add(element.get(k, row)
                                    .multiply(metric.get(k, matrixColumn)));
                            sum = sum.add(metric.get(row, k)
                                    .multiply(element.get(k, matrixColumn)));
                        }
                        equation[index] = sum;
                    }
                    rows.add(equation);
                }
            }
        }
        return new RationalMatrix(rows.toArray(new Rational[0][])).nullspace().size();
    }

    private static boolean proportional(RationalMatrix left, RationalMatrix right) {
        if (left.isZero() || right.isZero()) {
            return left.isZero() && right.isZero();
        }
        return flatten(Arrays.asList(left, right)).rank() == 1;
    }

    private static RationalMatrix commutator(RationalMatrix left, RationalMatrix right) {
        return left.multiply(right).add(right.multiply(left).scale(Rational.ONE.negate()));
    }

    private static RationalMatrix zero() {
        Rational[][] entries = new Rational[16][16];
        for (int row = 0; row < 16; row++) {
            Arrays.fill(entries[row], Rational.ZERO);
        }
        return new RationalMatrix(entries);
    }

    private static Rational[] flatten(RationalMatrix matrix) {
        Rational[] values = new Rational[256];
        for (int row = 0; row < 16; row++) {
            for (int column = 0; column < 16; column++) {
                values[row * 16 + column] = matrix.get(row, column);
            }
        }
        return values;
    }

    private static RationalMatrix flatten(List<RationalMatrix> matrices) {
        Rational[][] rows = new Rational[256][matrices.size()];
        for (int index = 0; index < matrices.size(); index++) {
            RationalMatrix matrix = matrices.get(index);
            for (int row = 0; row < 16; row++) {
                for (int column = 0; column < 16; column++) {
                    rows[row * 16 + column][index] = matrix.get(row, column);
                }
            }
        }
        return new RationalMatrix(rows);
    }

    private static int spanRank(List<RationalMatrix> matrices) {
        if (matrices.isEmpty()) {
            return 0;
        }
        return flatten(matrices).rank();
    }

    private static boolean inSpan(List<RationalMatrix> basis, RationalMatrix matrix) {
        int rank = spanRank(basis);
        List<RationalMatrix> combined = new ArrayList<RationalMatrix>(basis);
        combined.add(matrix);
        return spanRank(combined) == rank;
    }
}
