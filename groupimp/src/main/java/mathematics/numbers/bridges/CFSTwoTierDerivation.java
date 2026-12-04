package mathematics.numbers.bridges;

import algebra.concrete.RationalDixonZ2Algebra;
import mathematics.numbers.*;
import mathematics.structures.Permutation;
import mathematics.topology.FiniteCausalSet;
import java.math.BigInteger;

/**
 * Implements the bridge for Causal Fermion Systems (CFS) to the Two-Tier Hybrid Algebra.
 *
 * <p>The proxy is computed from the actual CFS operator and spectral data:
 * the spacelike pair count, the causal action, the boundedness functional
 * {@code sum_ij w_i w_j Tr(|(x_i x_j)^2|)}, the trace constraint, and the
 * third-order trace {@code sum_ijk w_i w_j w_k Tr(x_i x_j x_k)}, which is not a
 * function of the pair spectra.  This distinguishes the map from the CST
 * bridge, which uses the causal order of a finite poset.  The resulting integer
 * is reduced modulo four to select one of four {@code S5} proxies for
 * {@link SymmetryChainBridge}.</p>
 *
 * <p>This is a finite, non-faithful toy bridge.  It is not a derivation of
 * Standard Model structure, not an algebra homomorphism, and it has no
 * continuum limit.  The spectral fingerprint is an invariant of the supplied
 * operator data, not a theorem that the CFS symmetry group is {@code S5}.</p>
 */
public final class CFSTwoTierDerivation {
    private final RationalTwistedHahnSeries hmnTarget;
    private final RationalDixonZ2Algebra dixon;
    private final CCDRChiralFold chiralFold;

    private static final int[][] PROXY_PERMUTATIONS = {
            {0, 1, 2, 3, 4}, // identity            -> Dixon coordinate 0
            {1, 2, 0, 3, 4}, // 3-cycle (0 1 2)     -> Dixon coordinate 1
            {2, 0, 1, 3, 4}, // 3-cycle (0 2 1)     -> Dixon coordinate 2
            {1, 0, 2, 3, 4}  // transposition (0 1) -> Dixon coordinate 3
    };

    public CFSTwoTierDerivation(RationalTwistedHahnSeries hmnTarget, 
                                 RationalDixonZ2Algebra dixon, 
                                 CCDRChiralFold chiralFold) {
        this.hmnTarget = hmnTarget;
        this.dixon = dixon;
        this.chiralFold = chiralFold;
    }

    /**
     * Derives HMN coefficients from a finite causal fermion system.
     * 
     * @param cfs The finite causal fermion system.
     * @param phase The U(1) phase component.
     * @return A RationalTwistedHahnSeries representing the non-faithful bridge.
     */
    public RationalTwistedHahnSeries deriveFromCfs(FiniteCausalFermionSystem cfs, RationalCyclotomic phase) {
        // 1. Extract a symmetry proxy from the CFS spectral data.
        Permutation p = deriveSymmetryProxy(cfs);
        return mapProxyToHmn(p, phase);
    }

    /**
     * Legacy source-compatibility overload.  This class previously exposed a
     * causal-set entry point that belonged to the CST bridge.  The method is
     * retained so that existing callers still compile, but it is not the CFS
     * derivation and it uses the old constant proxy.  Use
     * {@link CstTwoTierDerivation#deriveFromCset} for causal sets, or
     * {@link #deriveFromCfs} for causal fermion systems.
     *
     * @deprecated use {@link CstTwoTierDerivation#deriveFromCset} or
     *             {@link #deriveFromCfs}
     */
    @Deprecated
    public RationalTwistedHahnSeries deriveFromCset(FiniteCausalSet cset, RationalCyclotomic phase) {
        Permutation p = cset.size() < 5
                ? new Permutation(new int[]{0, 1, 2, 3, 4})
                : new Permutation(new int[]{1, 2, 3, 4, 0});
        return mapProxyToHmn(p, phase);
    }

    private RationalTwistedHahnSeries mapProxyToHmn(Permutation p, RationalCyclotomic phase) {
        // Map symmetry to Dixon coordinates via SymmetryChainBridge.
        algebra.concrete.ConcreteMathematics math = new algebra.concrete.ConcreteMathematics();
        SymmetryChainBridge symmetryBridge = new SymmetryChainBridge(new algebra.concrete.SymmetricGroup(5, math.naturals, math.integers, math.booleans), dixon, chiralFold);
        RationalDixonZ2 dixonCoord = symmetryBridge.mapSymmetryToDixon(p, phase);

        // Map Dixon coordinates to HMN target via TwoTierBridge.
        TwoTierBridge bridge = new TwoTierBridge(hmnTarget);
        return bridge.mapToHmn(dixonCoord);
    }

    /**
     * Derives a symmetry proxy from the CFS spectral and Lagrangian data.
     *
     * <p>Unlike a cardinality or pure order proxy, this fingerprint uses the
     * exact spectral invariants of the operator system.  The cancellation of
     * the diagonal counting term is deliberate: for a CFS every pair is either
     * spacelike or timelike, so a raw timelike-plus-spacelike count is always
     * {@code n^2} and carries no information.  The action and boundedness
     * functionals depend on the full operator products and therefore do.</p>
     */
    private Permutation deriveSymmetryProxy(FiniteCausalFermionSystem cfs) {
        if (cfs.size() < 5) {
            return new Permutation(new int[]{0, 1, 2, 3, 4});
        }
        int index = spectralSignature(cfs).mod(BigInteger.valueOf(PROXY_PERMUTATIONS.length)).intValue();
        return new Permutation(PROXY_PERMUTATIONS[index].clone());
    }

    /**
     * Exact finite invariant of the CFS spectral data, used only to select the
     * four-value toy proxy.  It combines the pair-product spectral functionals
     * (action, boundedness, trace constraint) with the third-order trace
     * {@link #thirdOrderTrace(FiniteCausalFermionSystem)}, which is not fixed by
     * the pair spectra.  The coefficients are a deterministic mixing of exact
     * numerators and denominators; no physical constant enters.
     */
    static BigInteger spectralSignature(FiniteCausalFermionSystem cfs) {
        Rational action = cfs.action();
        Rational boundedness = cfs.boundednessFunctional();
        Rational traceConstraint = cfs.traceConstraintValue();
        Rational thirdOrder = thirdOrderTrace(cfs);
        BigInteger signature = BigInteger.valueOf(cfs.spacelikePairCount());
        signature = signature.add(BigInteger.valueOf(31).multiply(action.numerator()));
        signature = signature.add(BigInteger.valueOf(37).multiply(action.denominator()));
        signature = signature.add(BigInteger.valueOf(17).multiply(boundedness.numerator()));
        signature = signature.add(BigInteger.valueOf(19).multiply(boundedness.denominator()));
        signature = signature.add(BigInteger.valueOf(7).multiply(traceConstraint.numerator()));
        signature = signature.add(BigInteger.valueOf(11).multiply(traceConstraint.denominator()));
        signature = signature.add(BigInteger.valueOf(13).multiply(thirdOrder.numerator()));
        signature = signature.add(BigInteger.valueOf(23).multiply(thirdOrder.denominator()));
        return signature;
    }

    /**
     * Exact unitary invariant of the operator family that is not a function of the
     * pair spectra alone: the weighted sum of the traces of all ordered triple
     * products.  The trace of a product is invariant under a change of orthonormal
     * basis, so this is genuine operator data, not a coordinate artefact.
     */
    static Rational thirdOrderTrace(FiniteCausalFermionSystem cfs) {
        Rational sum = Rational.ZERO;
        for (int i = 0; i < cfs.size(); i++) {
            for (int j = 0; j < cfs.size(); j++) {
                for (int k = 0; k < cfs.size(); k++) {
                    Rational weight = cfs.weight(i).multiply(cfs.weight(j)).multiply(cfs.weight(k));
                    sum = sum.add(weight.multiply(
                            cfs.operator(i).multiply(cfs.operator(j)).multiply(cfs.operator(k)).trace()));
                }
            }
        }
        return sum;
    }
}
