package mathematics.numbers.bridges;

import algebra.concrete.RationalDixonZ2Algebra;
import mathematics.calculus.Polynomial;
import mathematics.calculus.RationalFunction;
import mathematics.numbers.*;
import mathematics.structures.Permutation;
import java.math.BigInteger;

/**
 * Bridges the causal/symmetry structures to the Two-Tier Hybrid Algebra target.
 * 
 * This class provides a non-faithful representation of symmetry structures 
 * (from CST or CFS) into the HMN target by mapping them through the Dixon algebra.
 * 
 * Mapping: Causal/Symmetry -> SymmetryChainBridge -> DixonZ2 -> HMN Target
 */
public final class TwoTierBridge {
    private final RationalTwistedHahnSeries hmnTarget;

    public TwoTierBridge(RationalTwistedHahnSeries hmnTarget) {
        this.hmnTarget = hmnTarget;
    }

    /**
     * Restricted non-faithful map from the complex scalar slice of the Dixon
     * algebra to the represented HMN subring.
     *
     * <p>This is <em>not</em> the falsified full embedding.  It is defined only
     * when {@code coordinate.toComplex()} succeeds, i.e. on the complex scalar
     * subalgebra.  A coordinate with octonion or crossed-product content is
     * rejected by {@link RationalDixonZ2#toComplex()} rather than silently
     * projected.</p>
     *
     * @param coordinate a Dixon coordinate in the complex scalar slice
     * @return a represented HMN element built from the real and imaginary parts
     */
    public RationalTwistedHahnSeries mapToHmn(RationalDixonZ2 coordinate) {
        RationalComplex complex = coordinate.toComplex();
        RationalFunction realPart = RationalFunction.of(new Polynomial(complex.real));
        RationalFunction imagPart = RationalFunction.of(new Polynomial(complex.imaginary));
        return new RationalTwistedHahnSeries(realPart, imagPart, imagPart, realPart);
    }

    /**
     * Helper to construct the bridge from a symmetry permutation.
     */
    public static RationalTwistedHahnSeries bridgeSymmetry(Permutation p, 
                                                            RationalCyclotomic phase, 
                                                            RationalDixonZ2Algebra dixon, 
                                                            RationalTwistedHahnSeries hmnTarget,
                                                            CCDRChiralFold chiralFold) {
        // 1. Map symmetry to Dixon coordinates via SymmetryChainBridge.
        algebra.concrete.ConcreteMathematics math = new algebra.concrete.ConcreteMathematics();
        SymmetryChainBridge symmetryBridge = new SymmetryChainBridge(new algebra.concrete.SymmetricGroup(5, math.naturals, math.integers, math.booleans), dixon, chiralFold);
        RationalDixonZ2 dixonCoord = symmetryBridge.mapSymmetryToDixon(p, phase);
        
        // 2. Map Dixon coordinates to HMN target via TwoTierBridge.
        TwoTierBridge bridge = new TwoTierBridge(hmnTarget);
        return bridge.mapToHmn(dixonCoord);
    }
}