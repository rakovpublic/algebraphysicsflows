package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import org.junit.Test;

import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

/**
 * Audit of the DA/O gauge action on the 16-state Dixon occupation module.
 *
 * <p>These tests separate genuine algebraic derivation from supplied input.  They
 * verify that the colour su(3) Casimir is now computed from the restricted
 * octonion-stabilizer generators (not hard-coded), that the weak su(2) action on
 * the ideal is supplied rather than derived, that the 16-dimensional Witt ideal is
 * a genuine idempotent-generated independent span, and that the historical gauge
 * generators fail to preserve that span.</p>
 */
public final class DAOGaugeActionAuditTest {

    @Test
    public void wittVacuumIsAnIdempotentAndTheIdealHasSixteenIndependentStates() {
        assertTrue("the Witt vacuum is idempotent", DixonMinimalLeftIdeal.wittVacuum().isIdempotent());
        assertEquals("the occupation ideal has 16 states", 16, DixonMinimalLeftIdeal.model().rank());
        assertEquals(16, DixonMinimalLeftIdeal.model().states().size());
    }

    @Test
    public void theColourCasimirIsComputedFromTheRestrictedGeneratorsNotHardCoded() {
        WittGaugeAction gauge = WittGaugeAction.model();
        RestrictedColorStabilizer color = RestrictedColorStabilizer.model();
        RationalMatrix casimir = color.casimir();
        // su3Casimir(state) must equal the diagonal of the computed Casimir matrix.
        for (int state = 0; state < 16; state++) {
            Rational expected = casimir.get(state, state);
            assertEquals("su3Casimir(" + state + ") equals the computed Casimir diagonal",
                    expected, gauge.su3Casimir(state));
        }
        // The computed Casimir (trace-form normalization) has value 2/3 on the
        // fundamental and 0 on the singlets; the familiar 4/3 is a rescaling.
        List<Rational> eigenvalues = color.casimirEigenvalues();
        assertTrue("2/3 is a Casimir eigenvalue", eigenvalues.contains(Rational.of(2, 3)));
        assertTrue("0 is a Casimir eigenvalue", eigenvalues.contains(Rational.ZERO));
        assertEquals("2/3 on the 12 colour states", 12, countStates(gauge, Rational.of(2, 3)));
        assertEquals("0 on the 4 colour singlets", 4, countStates(gauge, Rational.ZERO));
    }

    @Test
    public void theWeakSu2ActionOnTheIdealIsSuppliedNotFullyDerived() {
        WittGaugeAction gauge = WittGaugeAction.model();
        assertFalse("the three-generator su(2) is not derived on the ideal", gauge.su2IsDerivedOnIdeal());
        // The genuine quaternion-adjoint su(2) does not fully preserve the occupation
        // span: of its three generators, two (the I and K adjoints) have nonzero
        // residual, so the weak action is only a partial/supplied module.
        HistoricalIdealInvariance invariance = HistoricalIdealInvariance.model();
        int quaternionFailures = 0;
        for (HistoricalIdealInvariance.GeneratorResidual residual : invariance.residuals()) {
            if (residual.family().equals("quaternion-adjoint") && !residual.invariant()) quaternionFailures++;
        }
        assertEquals("two of the three quaternion-adjoint generators fail", 2, quaternionFailures);
        assertFalse("the gauge action is not historically invariant", gauge.historicallyInvariant());
    }

    @Test
    public void theHistoricalGaugeGeneratorsFailToPreserveTheIdeal() {
        HistoricalIdealInvariance invariance = HistoricalIdealInvariance.model();
        assertTrue("at least one generator has a nonzero residual",
                invariance.invariantGeneratorCount() < invariance.residuals().size());
        assertNotNull("a concrete counterexample exists", invariance.firstCounterexample());
    }

    @Test
    public void theGenuineColourStabilizerIsAClosedCompactSu3() {
        RestrictedColorStabilizer color = RestrictedColorStabilizer.model();
        assertEquals("eight restricted colour generators", 8, color.generators().size());
        assertEquals("the restricted generators are independent", 8, color.independentCount());
        assertTrue("the restricted colour algebra is closed", color.closed());
        assertTrue("the restricted colour algebra satisfies Jacobi", color.jacobi());
        assertTrue("the trace form is negative definite (compact)", color.compact());
    }

    @Test
    public void derivedAndSuppliedDataAreClassifiedSeparately() {
        Map<String, WittGaugeAction.Origin> origin = WittGaugeAction.model().classification();
        assertEquals(WittGaugeAction.Origin.SUPPLIED_INPUT, origin.get("isospin"));
        assertEquals(WittGaugeAction.Origin.SUPPLIED_INPUT, origin.get("hypercharge"));
        assertEquals(WittGaugeAction.Origin.SUPPLIED_INPUT, origin.get("weakSwap"));
        assertEquals(WittGaugeAction.Origin.SUPPLIED_INPUT, origin.get("colorCycle"));
        assertEquals(WittGaugeAction.Origin.DERIVED_FROM_IDEAL_ACTION, origin.get("su3Casimir"));
        assertEquals(WittGaugeAction.Origin.DERIVED_FROM_IDEAL_ACTION, origin.get("historicalResidual"));
    }

    private static int countStates(WittGaugeAction gauge, Rational value) {
        int count = 0;
        for (int state = 0; state < 16; state++) if (gauge.su3Casimir(state).equals(value)) count++;
        return count;
    }
}