package operations;

import mathematics.numbers.Rational;
import mathematics.numbers.RationalDixonZ2;
import mathematics.numbers.RationalOctonion;
import mathematics.numbers.RationalQuaternion;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

/**
 * Exact witness for the critical embedding obstruction between the two tiers.
 *
 * <p>Tier 1 is the Z2-crossed product (Q(i) tensor H(Q) tensor O(Q)) semidirect C2.
 * Tier 2 is an associative Hahn-Mal'cev-Neumann-type division ring. Annexact
 * injective multiplicative map from a nonassociative algebra into an associative
 * one cannot exist: f((ab)c)=f(a)f(b)f(c)=f(a(bc)) forces (ab)c=a(bc).</p>
 *
 * <p>This test exhibits the nonzero associator in Tier 1 and verifies that the
 * quaternion slice, which is the part actually connected to Tier 2, is
 * associative. It does not claim a full embedding.</p>
 */
public final class TwoTierEmbeddingObstructionTest {

    private static Rational r(long n) { return Rational.of(n); }

    @Test
    public void tierOneHasAnExactNonzeroAssociator() {
        RationalDixonZ2 i = RationalDixonZ2.fromOctonion(RationalOctonion.I);
        RationalDixonZ2 j = RationalDixonZ2.fromOctonion(RationalOctonion.J);
        RationalDixonZ2 l = RationalDixonZ2.fromOctonion(RationalOctonion.L);

        RationalDixonZ2 leftAssociated = i.multiply(j).multiply(l);
        RationalDixonZ2 rightAssociated = i.multiply(j.multiply(l));
        RationalDixonZ2 associator = leftAssociated.subtract(rightAssociated);

        assertNotEquals("the associator must be nonzero", RationalDixonZ2.ZERO, associator);
        assertEquals("exact associator [i,j,l] = 2*KL",
                RationalDixonZ2.fromOctonion(RationalOctonion.KL).scale(r(2)), associator);
    }

    @Test
    public void quaternionSliceIsAssociativeAndIsTheOnlyRegisteredTargetConnection() {
        RationalDixonZ2 a = RationalDixonZ2.fromQuaternion(new RationalQuaternion(r(2), r(3), r(5), r(7)));
        RationalDixonZ2 b = RationalDixonZ2.fromQuaternion(new RationalQuaternion(r(-1), r(4), r(2), r(6)));
        RationalDixonZ2 c = RationalDixonZ2.fromQuaternion(new RationalQuaternion(r(3), r(-2), r(1), r(5)));
        assertEquals("the embedded quaternion slice is associative",
                a.multiply(b).multiply(c), a.multiply(b.multiply(c)));

        // The H(Q) slice really is closed under the Tier-1 product.
        RationalQuaternion product = a.multiply(b).toQuaternion();
        assertEquals(new RationalQuaternion(r(2), r(3), r(5), r(7))
                        .multiply(new RationalQuaternion(r(-1), r(4), r(2), r(6))),
                product);
    }
}
