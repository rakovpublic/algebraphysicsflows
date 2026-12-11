package operations;

import mathematics.linear.RationalMatrix;
import mathematics.numbers.FiniteDiracSpectralAction;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * Exact zero-mode audit of the implemented finite Dirac operator.
 *
 * <p>{@link FiniteDiracSpectralAction} defines D as a sign-one permutation that
 * swaps the two crossed-product blocks and the two octonion grades. Applying it
 * twice restores every coordinate, so D^2 = I exactly. A square-zero-free
 * involution has no kernel. Hence this finite Dirac operator produces no zero
 * modes and no chiral zero modes. Any chirality claim must therefore come from
 * the separate sign bookkeeping of {@code CCDRChiralFold}, not from an index of D.</p>
 */
public final class FiniteDiracZeroModeAuditTest {

    @Test
    public void diracOperatorIsAnInvolutionWithTrivialKernel() {
        FiniteDiracSpectralAction action = FiniteDiracSpectralAction.model();
        RationalMatrix dirac = action.dirac();
        RationalMatrix identity = RationalMatrix.identity(action.dimension());

        assertEquals("D^2 must equal the identity", identity, dirac.multiply(dirac));
        assertEquals("an involution has full rank", action.dimension(), dirac.rank());
        assertTrue("the kernel of D must be trivial", dirac.nullspace().isEmpty());
    }

    @Test
    public void gammaSplitsTheModuleButTheDiracOperatorHasNoChiralKernel() {
        FiniteDiracSpectralAction action = FiniteDiracSpectralAction.model();
        RationalMatrix gamma = action.gamma();
        RationalMatrix dirac = action.dirac();

        assertEquals("gamma is an involution", RationalMatrix.identity(action.dimension()),
                gamma.multiply(gamma));
        // gamma is diagonal in the coordinate basis; count its signs directly
        // (the general eigenspace routine is capped at dimension 32).
        int positive = 0, negative = 0;
        for (int i = 0; i < action.dimension(); i++) {
            mathematics.numbers.Rational[] entries = new mathematics.numbers.Rational[action.dimension()];
            java.util.Arrays.fill(entries, mathematics.numbers.Rational.ZERO);
            entries[i] = mathematics.numbers.Rational.ONE;
            mathematics.linear.RationalVector image = gamma.multiply(new mathematics.linear.RationalVector(entries));
            if (image.equals(new mathematics.linear.RationalVector(entries))) positive++;
            else {
                assertEquals("gamma must act as a signed permutation on the basis",
                        new mathematics.linear.RationalVector(entries).scale(mathematics.numbers.Rational.of(-1)), image);
                negative++;
            }
        }
        assertEquals("gamma must have 64 positive directions", 64, positive);
        assertEquals("gamma must have 64 negative directions", 64, negative);
        // D anticommutes with gamma and has no kernel, so each chiral half has no zero modes.
        RationalMatrix anticommutator = dirac.multiply(gamma).add(gamma.multiply(dirac));
        assertEquals(anticommutator.scale(mathematics.numbers.Rational.ZERO), anticommutator);
        assertTrue("D has no kernel, hence no chiral zero modes", dirac.nullspace().isEmpty());
    }
}
