package operations;

import mathematics.linear.ComplexRationalMatrix;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.numbers.StandardModelGaugeModule;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Exact verification of the supplied one-generation Standard Model gauge content.
 *
 * <p>This does not claim that CCDR derives the gauge group. It verifies that the
 * supplied 16 Weyl states carry a genuine anomaly-free representation, with the
 * correct Hermitian generators, structure constants, Casimir values and chirality
 * properties. Those are mathematical facts independent of the origin of the input.</p>
 */
public final class StandardModelGaugeModuleTest {

    private static RationalComplex zero() {
        return new RationalComplex(Rational.ZERO, Rational.ZERO);
    }

    @Test
    public void theModuleHasSixteenWeylStatesWithTheExpectedCharges() {
        StandardModelGaugeModule module = StandardModelGaugeModule.model();
        assertEquals(16, module.complexDimension());
        String[] expectedNames = {"nu_L", "e_L", "u_L^r", "u_L^g", "u_L^b", "d_L^r", "d_L^g", "d_L^b",
                "e_R^c", "nu_R^c", "u_R^{c,r}", "u_R^{c,g}", "u_R^{c,b}",
                "d_R^{c,r}", "d_R^{c,g}", "d_R^{c,b}"};
        for (int i = 0; i < expectedNames.length; i++) {
            assertEquals(expectedNames[i], module.states().get(i).name());
        }
        Rational[] charges = {Rational.ZERO, Rational.of(-1),
                Rational.of(2, 3), Rational.of(2, 3), Rational.of(2, 3),
                Rational.of(-1, 3), Rational.of(-1, 3), Rational.of(-1, 3),
                Rational.ONE, Rational.ZERO,
                Rational.of(-2, 3), Rational.of(-2, 3), Rational.of(-2, 3),
                Rational.of(1, 3), Rational.of(1, 3), Rational.of(1, 3)};
        for (int i = 0; i < charges.length; i++) {
            assertEquals("Q = T3 + Y for " + expectedNames[i], charges[i],
                    module.states().get(i).electricCharge());
        }
        assertTrue("all charges are integral multiples of 1/3", module.chargesAreQuantisedInThirds());
    }

    @Test
    public void generatorsAreHermitianAndFormALieAlgebraRepresentation() {
        StandardModelGaugeModule module = StandardModelGaugeModule.model();
        assertEquals(8, module.colorGenerators().size());
        assertEquals(3, module.weakGenerators().size());
        assertTrue("all gauge generators are Hermitian", module.allGeneratorsAreHermitian());
        assertTrue("[rho(Xa),rho(Xb)] = rho([Xa,Xb]) exactly",
                module.representationIsALieAlgebraHomomorphism());
        assertTrue("the three factors commute on the module", module.factorsCommute());
    }

    @Test
    public void theRationalCartanBasisHasTheCorrectTraceForm() {
        StandardModelGaugeModule module = StandardModelGaugeModule.model();
        for (int a = 0; a < 8; a++) {
            for (int b = 0; b < 8; b++) {
                Rational expected = a == b ? (a < 7 ? Rational.of(1, 2) : Rational.of(3, 2)) : Rational.ZERO;
                assertEquals("colour Gram (" + a + "," + b + ")", expected,
                        module.colorGram().get(a, b));
            }
        }
        for (int a = 0; a < 3; a++) {
            for (int b = 0; b < 3; b++) {
                assertEquals("weak Gram (" + a + "," + b + ")",
                        a == b ? Rational.of(1, 2) : Rational.ZERO, module.weakGram().get(a, b));
            }
        }
    }

    @Test
    public void casimirValuesAreDerivedFromTheTraceFormAndIndices() {
        StandardModelGaugeModule module = StandardModelGaugeModule.model();
        // Tr_fund(C) = T(fund) * dim(g): 4 for SU(3), 3/2 for SU(2).
        assertEquals(Rational.of(4), module.colorFundamentalCasimirTrace());
        assertEquals(Rational.of(3, 2), module.weakFundamentalCasimirTrace());
        assertEquals("SU(3) fundamental Casimir = 4/3", Rational.of(4, 3),
                module.colorFundamentalCasimirValue());
        assertEquals("SU(2) fundamental Casimir = 3/4", Rational.of(3, 4),
                module.weakFundamentalCasimirValue());

        // On the module: 4/3 on triplets and antitriplets, 0 on colour singlets.
        for (int i = 0; i < module.complexDimension(); i++) {
            RationalComplex colorDiagonal = module.colorCasimir().get(i, i);
            Rational expected = module.states().get(i).colorRep()
                    == StandardModelGaugeModule.ColorRep.SINGLET ? Rational.ZERO : Rational.of(4, 3);
            assertEquals("colour Casimir on " + module.states().get(i).name(), expected, colorDiagonal.real);
            assertEquals(zero().imaginary, colorDiagonal.imaginary);

            RationalComplex weakDiagonal = module.weakCasimir().get(i, i);
            Rational expectedWeak = module.states().get(i).weakRep()
                    == StandardModelGaugeModule.WeakRep.DOUBLET ? Rational.of(3, 4) : Rational.ZERO;
            assertEquals("weak Casimir on " + module.states().get(i).name(), expectedWeak, weakDiagonal.real);
        }
    }

    @Test
    public void everyAnomalyCoefficientVanishesExactly() {
        StandardModelGaugeModule module = StandardModelGaugeModule.model();
        assertEquals("Tr(Y) = 0", Rational.ZERO, module.hyperchargeTrace());
        assertEquals("Tr(Y^3) = 0", Rational.ZERO, module.cubicHyperchargeTrace());
        assertEquals("four SU(2) doublets: no Witten anomaly", 4, module.weakDoubletCount());
        assertEquals(0, module.wittenAnomalyParity());
        assertTrue("all anomaly coefficients vanish", module.allAnomalyCoefficientsVanish());
    }

    @Test
    public void theRepresentationIsComplexAndHasNoChargedMassTerm() {
        StandardModelGaugeModule module = StandardModelGaugeModule.model();
        assertTrue("the gauge representation is not self-conjugate", module.isComplexRepresentation());

        List<int[]> pairs = module.gaugeInvariantBilinearPairs();
        assertEquals("the only gauge-invariant bilinear is the sterile Majorana mass", 1, pairs.size());
        assertEquals(9, pairs.get(0)[0]);
        assertEquals(9, pairs.get(0)[1]);
        assertEquals("nu_R^c", module.states().get(9).name());
        assertEquals("no charged Dirac mass term exists before symmetry breaking", 0,
                module.chargedDiracMassTermCount());
    }

    @Test
    public void gutNormalisationHoldsExactly() {
        StandardModelGaugeModule module = StandardModelGaugeModule.model();
        // 3 Tr(Y^2) = 5 Tr(T3^2) = 10 for one generation.
        assertEquals(Rational.of(10), module.gutNormalisationCommonValue());
        Rational y2 = module.hyperchargeGenerator().multiply(module.hyperchargeGenerator()).trace().real;
        assertEquals(Rational.of(10, 3), y2);
        assertFalse("the representable module is not derived by this class", module.stateNames().isEmpty());
    }
}
