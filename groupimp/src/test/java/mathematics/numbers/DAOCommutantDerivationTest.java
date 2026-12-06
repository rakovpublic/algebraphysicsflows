package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Exact verification of the colour-module commutant on the 16-dimensional Dixon ideal.
 *
 * <p>The tests recompute every defining property from the returned bases; they do not
 * merely restate the implementation's own flags.  The central regression is that the
 * metric-skew algebra {@code k} is computed from the combined commutator + skew system,
 * not by filtering an arbitrary nullspace basis of the commutant.</p>
 */
public final class DAOCommutantDerivationTest {

    @Test
    public void commutantHasRecomputedDimensionAndEveryBasisVectorCommutesWithColour() {
        DAOCommutantDerivation derivation = DAOCommutantDerivation.model();
        List<RationalMatrix> commutant = derivation.commutantBasis();
        assertEquals("recomputed commutant dimension", 24, derivation.commutantDimension());
        assertEquals("commutant basis is independent", 24, spanRank(commutant));

        List<RationalMatrix> colour = RestrictedColorStabilizer.model().generators();
        for (int index = 0; index < commutant.size(); index++) {
            for (int generator = 0; generator < colour.size(); generator++) {
                assertTrue("C[" + index + "] must commute with colour[" + generator + "]",
                        commutator(commutant.get(index), colour.get(generator)).isZero());
            }
        }
        assertTrue("the identity belongs to the commutant",
                inSpan(commutant, RationalMatrix.identity(16)));
    }

    @Test
    public void metricSkewAlgebraHasRecomputedDimensionAndEveryBasisVectorIsSkew() {
        DAOCommutantDerivation derivation = DAOCommutantDerivation.model();
        List<RationalMatrix> metricSkew = derivation.metricSkewBasis();
        assertEquals("recomputed metric-skew dimension", 10, derivation.metricSkewDimension());
        assertEquals("metric-skew basis is independent", 10, spanRank(metricSkew));

        RationalMatrix gram = gram();
        List<RationalMatrix> colour = RestrictedColorStabilizer.model().generators();
        for (int index = 0; index < metricSkew.size(); index++) {
            RationalMatrix element = metricSkew.get(index);
            assertTrue("k[" + index + "] must be metric-skew",
                    element.transpose().multiply(gram).add(gram.multiply(element)).isZero());
            for (RationalMatrix generator : colour) {
                assertTrue("k[" + index + "] must commute with colour",
                        commutator(element, generator).isZero());
            }
        }
    }

    @Test
    public void metricSkewAlgebraIsNotObtainedByFilteringAnArbitraryCommutantBasis() {
        DAOCommutantDerivation derivation = DAOCommutantDerivation.model();
        RationalMatrix gram = gram();
        List<RationalMatrix> individuallySkew = new ArrayList<RationalMatrix>();
        for (RationalMatrix element : derivation.commutantBasis()) {
            if (element.transpose().multiply(gram).add(gram.multiply(element)).isZero()) {
                individuallySkew.add(element);
            }
        }
        assertTrue("filtering the nullspace basis loses most of k",
                spanRank(individuallySkew) < derivation.metricSkewDimension());
        // The complex structure J is in k but is not one of the few individually skew
        // nullspace vectors, so the old filtering construction cannot recover k.
        assertTrue("J belongs to k", inSpan(derivation.metricSkewBasis(),
                derivation.complexStructure()));
    }

    @Test
    public void complexStructureJIsInBothTheCommutantAndTheMetricSkewAlgebra() {
        DAOCommutantDerivation derivation = DAOCommutantDerivation.model();
        RationalMatrix complexStructure = derivation.complexStructure();
        RationalMatrix gram = gram();

        assertTrue("J commutes with the derived colour generators",
                derivation.complexStructureCommutesWithColour());
        assertTrue("J is metric-skew",
                complexStructure.transpose().multiply(gram)
                        .add(gram.multiply(complexStructure)).isZero());
        assertEquals("J^2 = -I", RationalMatrix.identity(16).scale(Rational.of(-1)),
                complexStructure.multiply(complexStructure));
        assertEquals("J has full rank", 16, complexStructure.rank());
        assertTrue("J is in the commutant",
                inSpan(derivation.commutantBasis(), complexStructure));
        assertTrue("J is in k", inSpan(derivation.metricSkewBasis(), complexStructure));
    }

    @Test
    public void suppliedWeakAndHyperchargeAreNotInTheColourCommutant() {
        DAOCommutantDerivation derivation = DAOCommutantDerivation.model();
        WittGaugeAction gauge = WittGaugeAction.model();

        assertFalse("the supplied weak pair does not commute with colour",
                derivation.suppliedWeakInCommutant());
        assertFalse("the supplied hypercharge does not commute with colour",
                derivation.suppliedHyperchargeInCommutant());
        assertFalse("supplied weakSwap is outside C",
                inSpan(derivation.commutantBasis(), gauge.weakSwap()));
        assertFalse("supplied isospin is outside C",
                inSpan(derivation.commutantBasis(), gauge.isospin()));
        assertFalse("supplied weak third generator is outside C",
                inSpan(derivation.commutantBasis(), gauge.weakThirdGenerator()));
        assertFalse("supplied hypercharge is outside C",
                inSpan(derivation.commutantBasis(), gauge.hypercharge()));
    }

    private static RationalMatrix gram() {
        RationalMatrix basis = HistoricalIdealInvariance.model().basis();
        return basis.transpose().multiply(basis);
    }

    private static RationalMatrix commutator(RationalMatrix left, RationalMatrix right) {
        return left.multiply(right).add(right.multiply(left).scale(Rational.ONE.negate()));
    }

    private static int spanRank(List<RationalMatrix> matrices) {
        if (matrices.isEmpty()) {
            return 0;
        }
        Rational[][] rows = new Rational[256][matrices.size()];
        for (int index = 0; index < matrices.size(); index++) {
            RationalMatrix matrix = matrices.get(index);
            for (int row = 0; row < 16; row++) {
                for (int column = 0; column < 16; column++) {
                    rows[row * 16 + column][index] = matrix.get(row, column);
                }
            }
        }
        return new RationalMatrix(rows).rank();
    }

    private static boolean inSpan(List<RationalMatrix> basis, RationalMatrix matrix) {
        List<RationalMatrix> combined = new ArrayList<RationalMatrix>(basis);
        combined.add(matrix);
        return spanRank(combined) == spanRank(basis);
    }
}
