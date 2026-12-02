package operations;

import mathematics.calculus.Polynomial;
import mathematics.calculus.RationalFunction;
import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalDixonZ2;
import mathematics.numbers.RationalOctonion;
import mathematics.numbers.RationalQuaternion;
import mathematics.numbers.RationalTwistedHahnSeries;
import org.junit.Test;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

/**
 * Exact structural audit of the represented rational-function subring of
 * H(Q)((Z; sigma, 1)). Verifies, on exact non-trivial samples, associativity of
 * the twisted product, that sigma is an involutive algebra automorphism, the
 * skew commutation law X*q = sigma(q)*X, two-sided inverses, and the failure of
 * the full nonassociative carriers to embed in this associative target.
 */
public final class TwistedHahnMalcevNeumannStructureTest {

    private static Rational r(long n) { return Rational.of(n); }

    private static List<RationalTwistedHahnSeries> samples() {
        RationalFunction t = RationalFunction.of(new Polynomial(Rational.ZERO, Rational.ONE));
        RationalFunction tInv = t.inverse();
        RationalFunction one = RationalFunction.ONE;
        List<RationalTwistedHahnSeries> values = new ArrayList<RationalTwistedHahnSeries>();
        values.add(RationalTwistedHahnSeries.GROUP_GENERATOR);
        values.add(RationalTwistedHahnSeries.fromQuaternion(new RationalQuaternion(r(2), r(3), r(5), r(7))));
        values.add(RationalTwistedHahnSeries.fromRationalFunction(t));
        values.add(RationalTwistedHahnSeries.fromRationalFunction(tInv));
        // Generic element with four distinct rational-function coordinates.
        values.add(new RationalTwistedHahnSeries(t.add(one), tInv.subtract(one),
                t.multiply(t).add(one), tInv.multiply(tInv).add(one)));
        values.add(RationalTwistedHahnSeries.groupElement(BigInteger.valueOf(-3))
                .add(RationalTwistedHahnSeries.fromQuaternion(new RationalQuaternion(r(1), r(-2), r(4), r(0)))));
        return values;
    }

    @Test
    public void multiplicationIsAssociativeOnExactRationalFunctionSamples() {
        List<RationalTwistedHahnSeries> values = samples();
        for (RationalTwistedHahnSeries a : values) {
            for (RationalTwistedHahnSeries b : values) {
                for (RationalTwistedHahnSeries c : values) {
                    assertEquals("(ab)c must equal a(bc) in the represented subring",
                            a.multiply(b).multiply(c), a.multiply(b.multiply(c)));
                }
            }
        }
    }

    @Test
    public void sigmaIsAnInvolutiveAlgebraAutomorphismAndTheSkewLawHolds() {
        List<RationalTwistedHahnSeries> values = samples();
        for (RationalTwistedHahnSeries a : values) {
            assertEquals("sigma(sigma(a)) must equal a", a, a.applySigma().applySigma());
            for (RationalTwistedHahnSeries b : values) {
                assertEquals("sigma must be multiplicative",
                        a.multiply(b).applySigma(), a.applySigma().multiply(b.applySigma()));
            }
        }
        RationalTwistedHahnSeries q = RationalTwistedHahnSeries.fromQuaternion(
                new RationalQuaternion(r(2), r(3), r(5), r(7)));
        RationalTwistedHahnSeries x = RationalTwistedHahnSeries.GROUP_GENERATOR;
        assertEquals("X*q must equal sigma(q)*X", x.multiply(q), q.applySigma().multiply(x));
        assertEquals("sigma fixes the group generator's square",
                x.multiply(x).applySigma(), x.multiply(x));
    }

    @Test
    public void groupExponentsAddAndTwoSidedInversesHold() {
        for (long m = -4; m <= 4; m++) {
            for (long n = -4; n <= 4; n++) {
                assertEquals("X^m X^n = X^(m+n) with tau normalized to one",
                        RationalTwistedHahnSeries.groupElement(BigInteger.valueOf(m + n)),
                        RationalTwistedHahnSeries.groupElement(BigInteger.valueOf(m))
                                .multiply(RationalTwistedHahnSeries.groupElement(BigInteger.valueOf(n))));
            }
        }
        for (RationalTwistedHahnSeries value : samples()) {
            assertEquals("left inverse must hold", RationalTwistedHahnSeries.ONE_VALUE,
                    value.inverse().multiply(value));
            assertEquals("right inverse must hold", RationalTwistedHahnSeries.ONE_VALUE,
                    value.multiply(value.inverse()));
        }
    }

    @Test
    public void fullOctonionAndOddDixonCarriersCannotEmbedInTheAssociativeTarget() {
        // The target is associative and its quaternion slice has no room for the
        // nonassociative octonion directions l, il, jl, kl.
        assertThrows(MathFailure.class, () -> RationalTwistedHahnSeries.fromOctonion(RationalOctonion.L));
        assertThrows(MathFailure.class, () -> RationalTwistedHahnSeries.fromOctonion(RationalOctonion.IL));
        // The odd crossed-product block is likewise outside the quaternion slice.
        assertThrows(MathFailure.class, () -> RationalTwistedHahnSeries.fromDixonZ2(RationalDixonZ2.U));
    }
}
