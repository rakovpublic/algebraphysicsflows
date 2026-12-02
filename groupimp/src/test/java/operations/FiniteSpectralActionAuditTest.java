package operations;

import mathematics.numbers.FiniteSpectralActionAudit;
import mathematics.numbers.Rational;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Exact audit of the finite spectral action. The heat-kernel series is derived from
 * {@code D^2 = I}; the test verifies both the operator identity and the resulting
 * coefficients, and it checks that the matrix computation of the spectral action agrees
 * with the closed form.
 */
public final class FiniteSpectralActionAuditTest {

    @Test
    public void theDiracOperatorIsASelfAdjointInvolution() {
        FiniteSpectralActionAudit audit = FiniteSpectralActionAudit.model();
        assertEquals(128, audit.dimension());
        assertTrue("D^2 = I", audit.diracIsInvolution());
        assertTrue("D = D^T", audit.diracIsSelfAdjoint());
        assertEquals(Rational.ZERO, audit.dirac().trace());
        assertTrue("the kernel is trivial when D is an involution", audit.hasTrivialKernel());
    }

    @Test
    public void theGradingAndRealStructureHaveTheExpectedSigns() {
        FiniteSpectralActionAudit audit = FiniteSpectralActionAudit.model();
        assertTrue("gamma^2 = I", audit.gradingIsInvolution());
        assertTrue("gamma D + D gamma = 0", audit.gradingAnticommutesWithDirac());
        assertTrue("J^2 = I", audit.realStructureIsInvolution());
        assertTrue("J D = D J", audit.realStructureCommutesWithDirac());
        assertTrue("J gamma = -gamma J", audit.realStructureAnticommutesWithGrading());
    }

    @Test
    public void everyTraceOfAnEvenPowerIsTheDimensionAndEveryOddPowerVanishes() {
        FiniteSpectralActionAudit audit = FiniteSpectralActionAudit.model();
        for (int exponent = 0; exponent <= 8; exponent++) {
            Rational expected = exponent % 2 == 0 ? Rational.of(128) : Rational.ZERO;
            assertEquals("Tr(D^" + exponent + ")", expected, audit.traceOfPower(exponent));
        }
        for (int n = 0; n <= 6; n++) {
            assertEquals("a_2n = 128", Rational.of(128), audit.seeleyDeWittCoefficient(n));
        }
    }

    @Test
    public void theHeatTraceSeriesIsTheExponentialOfMinusT() {
        FiniteSpectralActionAudit audit = FiniteSpectralActionAudit.model();
        assertEquals(Rational.of(128), audit.heatTraceSeriesCoefficient(0));
        assertEquals(Rational.of(-128), audit.heatTraceSeriesCoefficient(1));
        assertEquals(Rational.of(64), audit.heatTraceSeriesCoefficient(2));
        assertEquals(Rational.of(-64, 3), audit.heatTraceSeriesCoefficient(3));
        assertEquals(Rational.of(16, 3), audit.heatTraceSeriesCoefficient(4));
        for (int n = 0; n <= 10; n++) {
            Rational expected = Rational.of(128);
            for (int k = 1; k <= n; k++) expected = expected.multiply(Rational.of(-1)).divide(Rational.of(k));
            assertEquals("coefficient of t^" + n, expected, audit.heatTraceSeriesCoefficient(n));
        }
        assertEquals(Rational.of(128), audit.truncatedHeatTrace(Rational.ZERO, 5));
        // exp(-1) truncated to five terms is 1 - 1 + 1/2 - 1/6 + 1/24 = 3/8.
        assertEquals(Rational.of(48), audit.truncatedHeatTrace(Rational.ONE, 5));
        assertEquals(128.0 * Math.exp(-2.0), audit.heatTrace(2.0), 1e-10);
    }

    @Test
    public void theSpectralActionAgreesWithItsClosedForm() {
        FiniteSpectralActionAudit audit = FiniteSpectralActionAudit.model();
        List<Rational> cutoff = new ArrayList<Rational>(Arrays.asList(
                Rational.ONE, Rational.ONE, Rational.of(1, 2)));
        Rational scale = Rational.of(2);
        // 128 * (1 + 1/4 + (1/2)*(1/16)) = 164.
        assertEquals(Rational.of(164), audit.spectralAction(cutoff, scale));
        assertEquals(Rational.of(164), audit.spectralActionClosedForm(cutoff, scale));

        assertEquals(Rational.of(128), audit.moment(0, scale));
        assertEquals(Rational.of(32), audit.moment(1, scale));
        assertEquals(Rational.of(8), audit.moment(2, scale));
        assertEquals(Rational.of(2), audit.moment(3, scale));
    }
}
