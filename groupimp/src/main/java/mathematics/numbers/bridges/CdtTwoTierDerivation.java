package mathematics.numbers.bridges;

import algebra.concrete.RationalDixonZ2Algebra;
import mathematics.numbers.*;
import mathematics.topology.FiniteCausalTriangulation;
import mathematics.structures.Permutation;
import java.math.BigInteger;

/**
 * Implements the bridge for Causal Dynamical Triangulations (CDT) to the Two-Tier
 * Hybrid Algebra.
 *
 * <p>The proxy is computed from triangulation-specific data: the canonical
 * spatial-volume profile, the vertex, triangle, edge, spatial-edge,
 * timelike-edge and boundary-edge counts, and the order-theoretic observables of
 * the induced causal set.  This is not a causal-set wrapper: the volume profile
 * and the simplicial counts are not determined by the induced order alone, and
 * two triangulations with the same vertex count but different volume profiles
 * yield different signatures.</p>
 *
 * <p>The signature selects one of four {@code S5} permutations whose images
 * under {@link SymmetryChainBridge} have distinct Dixon coordinates.  The
 * resulting map is a finite, non-faithful toy bridge.  It is not a derivation of
 * Standard Model structure, not an algebra homomorphism, and it has no continuum
 * limit.</p>
 */
public final class CdtTwoTierDerivation {
    private final RationalTwistedHahnSeries hmnTarget;
    private final RationalDixonZ2Algebra dixon;
    private final CCDRChiralFold chiralFold;

    private static final int[][] PROXY_PERMUTATIONS = {
            {0, 1, 2, 3, 4}, // identity            -> Dixon coordinate 0
            {1, 2, 0, 3, 4}, // 3-cycle (0 1 2)     -> Dixon coordinate 1
            {2, 0, 1, 3, 4}, // 3-cycle (0 2 1)     -> Dixon coordinate 2
            {1, 0, 2, 3, 4}  // transposition (0 1) -> Dixon coordinate 3
    };

    public CdtTwoTierDerivation(RationalTwistedHahnSeries hmnTarget,
                                RationalDixonZ2Algebra dixon,
                                CCDRChiralFold chiralFold) {
        this.hmnTarget = hmnTarget;
        this.dixon = dixon;
        this.chiralFold = chiralFold;
    }

    /**
     * Derives HMN coefficients from a finite causal triangulation.
     *
     * @param triangulation the finite causal triangulation
     * @param phase         the U(1) phase component
     * @return a represented HMN element from the non-faithful toy bridge
     */
    public RationalTwistedHahnSeries deriveFromTriangulation(FiniteCausalTriangulation triangulation,
                                                             RationalCyclotomic phase) {
        Permutation p = deriveSymmetryProxy(triangulation);

        algebra.concrete.ConcreteMathematics math = new algebra.concrete.ConcreteMathematics();
        SymmetryChainBridge symmetryBridge = new SymmetryChainBridge(
                new algebra.concrete.SymmetricGroup(5, math.naturals, math.integers, math.booleans),
                dixon, chiralFold);
        RationalDixonZ2 dixonCoord = symmetryBridge.mapSymmetryToDixon(p, phase);

        TwoTierBridge bridge = new TwoTierBridge(hmnTarget);
        return bridge.mapToHmn(dixonCoord);
    }

    private Permutation deriveSymmetryProxy(FiniteCausalTriangulation triangulation) {
        if (triangulation.vertexCount() < 5) {
            return new Permutation(new int[]{0, 1, 2, 3, 4});
        }
        int index = signature(triangulation).mod(BigInteger.valueOf(PROXY_PERMUTATIONS.length)).intValue();
        return new Permutation(PROXY_PERMUTATIONS[index].clone());
    }

    /**
     * Exact isomorphism-invariant fingerprint of the triangulation.
     *
     * <p>The mix is deterministic and uses only integers; no physical constant
     * enters.  The canonical volume profile is included so that two
     * triangulations with the same total size but a different distribution of
     * spatial volume are separated.</p>
     */
    public static BigInteger signature(FiniteCausalTriangulation triangulation) {
        BigInteger signature = BigInteger.valueOf(triangulation.vertexCount());
        signature = signature.multiply(BigInteger.valueOf(131)).add(BigInteger.valueOf(triangulation.triangleCount()));
        signature = signature.multiply(BigInteger.valueOf(131)).add(BigInteger.valueOf(triangulation.edgeCount()));
        signature = signature.multiply(BigInteger.valueOf(131)).add(BigInteger.valueOf(triangulation.spatialEdgeCount()));
        signature = signature.multiply(BigInteger.valueOf(131)).add(BigInteger.valueOf(triangulation.timelikeEdgeCount()));
        signature = signature.multiply(BigInteger.valueOf(131)).add(BigInteger.valueOf(triangulation.boundaryEdgeCount()));
        signature = signature.multiply(BigInteger.valueOf(131)).add(BigInteger.valueOf(triangulation.causalRelationCount()));
        signature = signature.multiply(BigInteger.valueOf(131)).add(BigInteger.valueOf(triangulation.linkCount()));
        signature = signature.multiply(BigInteger.valueOf(131)).add(BigInteger.valueOf(triangulation.chainCount(3)));
        signature = signature.multiply(BigInteger.valueOf(131)).add(BigInteger.valueOf(triangulation.layerCount()));
        for (int volume : triangulation.canonicalVolumeProfile()) {
            signature = signature.multiply(BigInteger.valueOf(131)).add(BigInteger.valueOf(volume));
        }
        return signature;
    }
}
