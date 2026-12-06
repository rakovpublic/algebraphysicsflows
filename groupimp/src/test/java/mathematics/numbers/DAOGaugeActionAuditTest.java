package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;

import java.util.Arrays;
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

    @Test
    public void theSuppliedWeakTripleIsARealNonCompactSl2NotTheComplexHermitianSu2() {
        WittGaugeAction gauge = WittGaugeAction.model();
        RationalMatrix t1 = gauge.weakSwap();
        RationalMatrix t2 = gauge.weakThirdGenerator();
        RationalMatrix t3 = gauge.isospin();

        assertEquals("T2 = [T3,T1]", commutator(t3, t1), t2);
        assertEquals("[T1,T2] = -T3", t3.scale(Rational.of(-1)), commutator(t1, t2));
        assertEquals("[T2,T3] = -T1", t1.scale(Rational.of(-1)), commutator(t2, t3));

        // Three distinct exact numbers must not be conflated:
        //  - the supplied complex SU(2) Casimir (T1^2+T2^2+T3^2 with the complex T2)
        //    is 3/4 on a doublet;
        //  - the unweighted square sum with the real commutator T2=[T3,T1] is 1/4;
        //  - the invariant Casimir of the real sl(2,R), using the inverse Killing form,
        //    is 3/8.
        RationalMatrix realSquareSum = t1.multiply(t1)
                .add(t2.multiply(t2)).add(t3.multiply(t3));
        for (int state = 0; state < 16; state++) {
            RationalVector basis = unit(state);
            boolean singlet = DixonMinimalLeftIdeal.model().states().get(state)
                    .t3().signum() == 0;

            assertEquals("realWeakGeneratorSquareSum(" + state + ") equals T1^2+T2^2+T3^2",
                    basis.dot(realSquareSum.multiply(basis)),
                    gauge.realWeakGeneratorSquareSum(state));
            assertEquals("unweighted real square sum on state " + state,
                    singlet ? Rational.ZERO : Rational.of(1, 4),
                    gauge.realWeakGeneratorSquareSum(state));

            assertEquals("supplied complex SU(2) Casimir on state " + state,
                    singlet ? Rational.ZERO : Rational.of(3, 4),
                    gauge.su2Casimir(state));
        }

        // The real triple has an indefinite Killing form, so its real form is sl(2,R),
        // not the compact su(2) of the complex Hermitian normalization.
        RationalMatrix killing = killing(structureConstants(Arrays.asList(t1, t2, t3)));
        Rational[][] expectedKilling = new Rational[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                expectedKilling[i][j] = Rational.ZERO;
            }
        }
        expectedKilling[0][0] = Rational.of(2);
        expectedKilling[1][1] = Rational.of(-2);
        expectedKilling[2][2] = Rational.of(2);
        assertEquals("real weak Killing form diag(2,-2,2)",
                new RationalMatrix(expectedKilling), killing);
        boolean positive = false;
        boolean negative = false;
        for (int index = 0; index < 3; index++) {
            if (killing.get(index, index).signum() > 0) positive = true;
            if (killing.get(index, index).signum() < 0) negative = true;
        }
        assertTrue("the supplied weak triple is non-compact", positive && negative);

        // The invariant Casimir with respect to the (indefinite) Killing form is
        // sum_{ab} K^{ab} T_a T_b, which is 3/8 on a doublet and 0 on a singlet.
        RationalMatrix inverseKilling = killing.inverse();
        List<RationalMatrix> triple = Arrays.asList(t1, t2, t3);
        RationalMatrix invariant = RationalMatrix.identity(16).scale(Rational.ZERO);
        for (int a = 0; a < 3; a++) {
            for (int b = 0; b < 3; b++) {
                if (inverseKilling.get(a, b).signum() == 0) continue;
                invariant = invariant.add(triple.get(a).multiply(triple.get(b))
                        .scale(inverseKilling.get(a, b)));
            }
        }
        for (int state = 0; state < 16; state++) {
            boolean singlet = DixonMinimalLeftIdeal.model().states().get(state)
                    .t3().signum() == 0;
            assertEquals("real invariant Casimir on state " + state,
                    singlet ? Rational.ZERO : Rational.of(3, 8),
                    unit(state).dot(invariant.multiply(unit(state))));
        }
    }

    private static int countStates(WittGaugeAction gauge, Rational value) {
        int count = 0;
        for (int state = 0; state < 16; state++) if (gauge.su3Casimir(state).equals(value)) count++;
        return count;
    }

    private static RationalVector unit(int state) {
        Rational[] values = new Rational[16];
        Arrays.fill(values, Rational.ZERO);
        values[state] = Rational.ONE;
        return new RationalVector(values);
    }

    private static RationalMatrix commutator(RationalMatrix left, RationalMatrix right) {
        return left.multiply(right).add(right.multiply(left).scale(Rational.ONE.negate()));
    }

    private static Rational[][][] structureConstants(List<RationalMatrix> basis) {
        int count = basis.size();
        RationalMatrix span = flatten(basis);
        RationalMatrix leftInverse = span.transpose().multiply(span).inverse()
                .multiply(span.transpose());
        Rational[][][] constants = new Rational[count][count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                RationalVector coefficients = leftInverse.multiply(
                        new RationalVector(flatten(commutator(basis.get(a), basis.get(b)))));
                for (int c = 0; c < count; c++) {
                    constants[a][b][c] = coefficients.get(c);
                }
            }
        }
        return constants;
    }

    private static RationalMatrix killing(Rational[][][] constants) {
        int count = constants.length;
        Rational[][] form = new Rational[count][count];
        for (int a = 0; a < count; a++) {
            for (int b = 0; b < count; b++) {
                Rational sum = Rational.ZERO;
                for (int c = 0; c < count; c++) {
                    for (int d = 0; d < count; d++) {
                        sum = sum.add(constants[a][c][d].multiply(constants[b][d][c]));
                    }
                }
                form[a][b] = sum;
            }
        }
        return new RationalMatrix(form);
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
}