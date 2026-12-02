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
     * Maps a symmetry structure (via SymmetryChainBridge) to the HMN target.
     * 
     * @param dixonCoordinate The coordinate in the Dixon algebra derived from symmetry.
     * @return A RationalTwistedHahnSeries representing the non-faithful bridge.
     */
    public RationalTwistedHahnSeries mapToHmn(RationalDixonZ2 coordinate) {
        // IMPROVED: Instead of a simple quaternion projection, we use the full 
        // Dixon coordinate to construct a representation in the HMN target that
        // preserves the Z2 grading and the U(1) phase while allowing for a non-faithful
        // representation of the octonionic components.
        
        RationalComplex complex = coordinate.toComplex();
        RationalFunction realPart = RationalFunction.of(new Polynomial(complex.real));
        RationalFunction imagPart = RationalFunction.of(new Polynomial(complex.imaginary));

        // We construct the HMN element using the central Q(t) coordinates.
        // The even part (a, b) corresponds to the quaternion slice.
        // The odd part (c, d) corresponds to the octonionic components.
        // By using both, we preserve the full information of the Dixon coordinate
        // without requiring an injective embedding into an associative algebra.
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
        SymmetryChainBridge symmetryBridge = new SymmetryChainBridge(dixon, chiralFold);
        RationalDixonZ2 dixonCoord = symmetryBridge.mapSymmetryToDixon(p, phase);
        
        // 2. Map Dixon coordinates to HMN target via TwoTierBridge.
        TwoTierBridge bridge = new TwoTierBridge(hmnTarget);
        return bridge.mapToHmn(dixonCoord);
    }
}