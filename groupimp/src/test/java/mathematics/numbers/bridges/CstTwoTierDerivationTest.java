package mathematics.numbers.bridges;

import algebra.concrete.ConcreteMathematics;
import mathematics.calculus.Polynomial;
import mathematics.calculus.RationalFunction;
import mathematics.numbers.CCDRChiralFold;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalCyclotomic;
import mathematics.numbers.RationalTwistedHahnSeries;
import mathematics.topology.FiniteCausalSet;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;

/**
 * Verifies that {@link CstTwoTierDerivation} depends on the causal <em>order</em>
 * of the finite causal set, not merely on its cardinality.
 *
 * <p>The two test causal sets have the same cardinality (5) but are not
 * isomorphic: {@code chain(5)} is a total order, whereas the second poset is a
 * 4-chain together with an isolated point. Their order signatures
 * {@code (relationCount, linkCount, chainCount(3))} are {@code (10,4,10)} and
 * {@code (6,3,4)}, which select different S5 proxies and therefore different
 * Dixon coordinates. The resulting HMN coefficients must differ.</p>
 */
public final class CstTwoTierDerivationTest {

    private static RationalTwistedHahnSeries target() {
        return new RationalTwistedHahnSeries(
                RationalFunction.of(new Polynomial(Rational.ONE)),
                RationalFunction.of(new Polynomial(Rational.ONE)),
                RationalFunction.of(new Polynomial(Rational.ONE)),
                RationalFunction.of(new Polynomial(Rational.ONE)));
    }

    private static CstTwoTierDerivation derivation() {
        ConcreteMathematics math = new ConcreteMathematics();
        return new CstTwoTierDerivation(target(), math.dixonZ2, new CCDRChiralFold(1, 1, 1, 1));
    }

    private static RationalCyclotomic phase() {
        // Q(i) = Q(zeta_4); the phase must lie in the selected Q(i) subfield.
        return RationalCyclotomic.zeta(4);
    }

    @Test
    public void equalCardinalityNonIsomorphicCausalSetsGiveDifferentCoefficients() {
        CstTwoTierDerivation derivation = derivation();

        FiniteCausalSet chain = FiniteCausalSet.chain(5);
        FiniteCausalSet chainPlusIsolated = FiniteCausalSet.fromStrictRelations(5,
                new int[][]{{0, 1}, {1, 2}, {2, 3}});

        assertEquals("both causal sets must have the same cardinality", chain.size(), chainPlusIsolated.size());
        assertFalse("the two causal sets must not be isomorphic",
                chain.isChain() && chainPlusIsolated.isChain());

        RationalTwistedHahnSeries fromChain = derivation.deriveFromCset(chain, phase());
        RationalTwistedHahnSeries fromOther = derivation.deriveFromCset(chainPlusIsolated, phase());

        assertFalse("the derivation must be well defined (nonzero)", fromChain.isZero());
        assertFalse("the derivation must be well defined (nonzero)", fromOther.isZero());
        assertNotEquals("causal-order dependence: equal-size non-isomorphic causal sets must differ",
                fromChain, fromOther);
    }

    @Test
    public void derivationIsDeterministicForAFixedCausalSet() {
        CstTwoTierDerivation derivation = derivation();
        FiniteCausalSet chain = FiniteCausalSet.chain(5);
        assertEquals(derivation.deriveFromCset(chain, phase()),
                derivation.deriveFromCset(chain, phase()));
    }

    @Test
    public void orderSignatureDistinguishesTheTwoTestPosets() {
        FiniteCausalSet chain = FiniteCausalSet.chain(5);
        FiniteCausalSet chainPlusIsolated = FiniteCausalSet.fromStrictRelations(5,
                new int[][]{{0, 1}, {1, 2}, {2, 3}});

        long chainSignature = chain.relationCount() + chain.linkCount() + chain.chainCount(3);
        long otherSignature = chainPlusIsolated.relationCount()
                + chainPlusIsolated.linkCount() + chainPlusIsolated.chainCount(3);
        assertNotEquals("the order signatures must differ", chainSignature, otherSignature);
        // The signatures select different proxies modulo four.
        assertNotEquals(Math.floorMod(chainSignature, 4), Math.floorMod(otherSignature, 4));
    }
}