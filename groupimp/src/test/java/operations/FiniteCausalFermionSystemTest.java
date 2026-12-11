package operations;

import mathematics.linear.RationalMatrix;
import mathematics.numbers.FiniteCausalFermionSystem;
import mathematics.numbers.Rational;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * Exact checks of the finite causal fermion system in the 2x2, n = 1 case.
 *
 * <p>Every expected value below is derived from Finster's spectral definition
 * {@code L(x,y) = (1/(4n)) sum_{i,j} (|lambda_i| - |lambda_j|)^2} using only the trace
 * and determinant of {@code x y}; nothing is copied from the implementation. The test
 * therefore checks the closed-form branches, including the complex-eigenvalue branch
 * that a naive {@code T^2 - 2det} shortcut would get wrong.</p>
 */
public final class FiniteCausalFermionSystemTest {

    @Test
    public void theModelSatisfiesTheCausalFermionSystemAxioms() {
        FiniteCausalFermionSystem system = FiniteCausalFermionSystem.model();
        assertEquals(5, system.size());
        assertEquals(1, system.spinDimension());
        for (int i = 0; i < system.size(); i++) {
            RationalMatrix operator = system.operator(i);
            assertEquals("operators are self-adjoint", operator, operator.transpose());
            assertTrue("each operator has one positive and one negative eigenvalue",
                    operator.determinant().signum() < 0);
            assertEquals(Rational.of(1, 5), system.weight(i));
        }
        Rational total = Rational.ZERO;
        for (Rational weight : system.weights()) total = total.add(weight);
        assertEquals(Rational.ONE, total);
    }

    @Test
    public void theCausalLagrangianMatchesTheSpectralFormulaOnEachBranch() {
        FiniteCausalFermionSystem system = FiniteCausalFermionSystem.model();

        // Direct diagonal products: L = (1/2)(|lambda_1| - |lambda_2|)^2.
        assertEquals("diag(2,-1) squared has eigenvalues 4,1", Rational.of(9, 2), system.lagrangian(0, 0));
        assertEquals("diag(2,-1)*diag(1,-1) has eigenvalues 2,1",
                Rational.of(1, 2), system.lagrangian(0, 1));
        assertEquals("diag(2,-1)*diag(3,-1) has eigenvalues 6,1",
                Rational.of(25, 2), system.lagrangian(0, 4));

        // Complex-conjugate pair: sigma_x-like product has eigenvalues +/- i sqrt 2,
        // equal moduli, so the causal Lagrangian vanishes.
        assertEquals("equal-modulus pair is spacelike", Rational.ZERO, system.lagrangian(0, 3));
        assertEquals(Rational.ZERO, system.lagrangian(3, 3));

        // Real eigenvalues of opposite sign: L = T^2 / 2.
        assertEquals(Rational.of(23, 50), system.lagrangian(0, 2));
        assertEquals(Rational.of(97, 50), system.lagrangian(2, 4));

        for (int i = 0; i < system.size(); i++) {
            for (int j = 0; j < system.size(); j++) {
                assertEquals("L is symmetric", system.lagrangian(i, j), system.lagrangian(j, i));
                assertFalse("L must be non-negative", system.lagrangian(i, j).signum() < 0);
            }
        }
        assertTrue(system.everyTermIsNonNegative());
    }

    @Test
    public void spectralWeightsUseModuliSoTheComplexBranchIsPositive() {
        FiniteCausalFermionSystem system = FiniteCausalFermionSystem.model();
        // x_0^2 = diag(4,1): real eigenvalues, 16 + 1 = 17.
        assertEquals(Rational.of(17), system.spectralWeightSquared(0, 0));
        // x_3^2 = I: 1 + 1 = 2.
        assertEquals(Rational.of(2), system.spectralWeightSquared(3, 3));
        // x_0 x_3 has eigenvalues +/- i sqrt 2: |lambda|^2 + |conj lambda|^2 = 2 + 2 = 4.
        assertEquals("complex eigenvalues must contribute 2*det = 4, not T^2-2det = -4",
                Rational.of(4), system.spectralWeightSquared(0, 3));
        // x_2 x_3 has eigenvalues a +/- i, so the modulus squared sum is 2(a^2+1).
        assertEquals(Rational.of(101, 50), system.spectralWeightSquared(2, 3));
        for (int i = 0; i < system.size(); i++) {
            for (int j = 0; j < system.size(); j++) {
                assertFalse("a spectral weight is a sum of squared moduli",
                        system.spectralWeightSquared(i, j).signum() < 0);
            }
        }
    }

    @Test
    public void theActionAndConstraintsAreExact() {
        FiniteCausalFermionSystem system = FiniteCausalFermionSystem.model();
        assertEquals("trace constraint sum_i rho_i tr(x_i)", Rational.of(3, 5),
                system.traceConstraintValue());
        assertEquals(Rational.of(713, 250), system.action());
        // Independently sum (|lambda_1|+|lambda_2|)^2, NOT |lambda_1|^2+|lambda_2|^2.
        assertEquals(Rational.of(998101, 62500), system.boundednessFunctional());
        assertTrue(system.action().signum() > 0);
        assertEquals(13, system.spacelikePairCount());
        assertEquals(FiniteCausalFermionSystem.CausalType.SPACELIKE, system.causalType(0, 3));
        assertEquals(FiniteCausalFermionSystem.CausalType.TIMELIKE, system.causalType(0, 4));
    }

    @Test
    public void invalidDataIsRejectedRatherThanSilentlyAccepted() {
        RationalMatrix identity = matrix(1, 0, 0, 1);
        try {
            FiniteCausalFermionSystem.of(list(identity), list(Rational.ONE));
            org.junit.Assert.fail("two positive eigenvalues violate spin dimension n = 1");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("spin dimension"));
        }

        RationalMatrix notSymmetric = matrix(0, 1, 0, 0);
        try {
            FiniteCausalFermionSystem.of(list(notSymmetric), list(Rational.ONE));
            org.junit.Assert.fail("a causal fermion operator must be self-adjoint");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("self-adjoint"));
        }

        try {
            FiniteCausalFermionSystem.of(list(matrix(2, 0, 0, -1)), list(Rational.of(-1)));
            org.junit.Assert.fail("negative weights are not a positive measure");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("non-negative"));
        }

        try {
            FiniteCausalFermionSystem.of(list(matrix(2, 0, 0, -1), matrix(1, 0, 0, -1)),
                    list(Rational.ONE));
            org.junit.Assert.fail("one weight per operator is required");
        } catch (IllegalArgumentException expected) {
            assertTrue(expected.getMessage().contains("one weight per operator"));
        }
    }

    private static RationalMatrix matrix(long a, long b, long c, long d) {
        return new RationalMatrix(new Rational[][]{
                {Rational.of(a), Rational.of(b)},
                {Rational.of(c), Rational.of(d)}
        });
    }

    private static List<RationalMatrix> list(RationalMatrix... values) {
        return new ArrayList<RationalMatrix>(Arrays.asList(values));
    }

    private static List<Rational> list(Rational... values) {
        return new ArrayList<Rational>(Arrays.asList(values));
    }
}
