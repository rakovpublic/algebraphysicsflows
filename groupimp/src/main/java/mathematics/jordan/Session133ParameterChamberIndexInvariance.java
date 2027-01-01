package mathematics.jordan;

import java.io.Serializable;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/**
 * Pointwise, exact rational spectral-gap lower certificate on a supplied finite overlap.
 * This operation receives ONE parent, not a connected continuous parameter family.
 * A gap closing permits but does not force an index jump; physical chamber claims
 * and the complete original T12036-T12039 contract remain open.
 */
public final class Session133ParameterChamberIndexInvariance {
    private Session133ParameterChamberIndexInvariance() {}

    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session122OverlapSource.Result parent;
        public final int dimension;
        public final Rational topologicalIndex;
        public final int zeroModes;
        public final Rational spectralGapLowerBound;
        public final boolean spectralGapStrictlyPositive;
        public final boolean indexIsLocallyConstant;
        public final boolean signCertificateSelfAdjoint;
        public final boolean chamberInvarianceHolds;
        public final boolean parameterFamilySupplied = false;
        public final String scope = "POINTWISE_CERTIFIED_FINITE_SPECTRAL_GAP; NO_PARAMETER_FAMILY_OR_INDEX_JUMP_THEOREM";

        private Result(Session122OverlapSource.Result o) {
            need(o != null && o.valid(), "valid overlap parent required");
            parent = o;
            dimension = o.dimension;
            topologicalIndex = o.index;
            zeroModes = o.zeroModes;

            var d = o.operator();
            var g = o.parents.gamma();
            var ghat = o.modifiedGrading();
            var sign = o.sign();
            var h = o.kernel();
            var G = o.metric();
            var id = Qi.identity(dimension);

            // 1. Verify sign matrix is G-self-adjoint involution: sign^2 == I, sign^\dagger G == G sign
            var signSq = Qi.mul(sign, sign);
            need(Qi.equal(signSq, id), "sign matrix must square to identity");
            signCertificateSelfAdjoint = Qi.equal(Qi.mul(Qi.adjoint(sign), G), Qi.mul(G, sign));
            need(signCertificateSelfAdjoint, "sign matrix must be G-self-adjoint");

            // Every eigenvalue lambda of invertible H satisfies
            // |lambda| >= 1/||H^{-1}||_infinity. The rational row sum of
            // |Re z|+|Im z| majorizes the complex matrix infinity norm;
            // no diagonal of H^2 is mistaken for its smallest eigenvalue.
            var inverse = Session107Effective.inverse(h);
            Rational maxRowSum = Rational.ZERO;
            for (int i = 0; i < dimension; i++) {
                Rational rowSum = Rational.ZERO;
                for (int j = 0; j < dimension; j++) {
                    var x = inverse[i][j];
                    rowSum = rowSum.add(x.real.signum() < 0 ? x.real.negate() : x.real);
                    rowSum = rowSum.add(x.imaginary.signum() < 0 ? x.imaginary.negate() : x.imaginary);
                }
                if (rowSum.compareTo(maxRowSum) > 0) maxRowSum = rowSum;
            }
            need(maxRowSum.signum() > 0, "invertible H has positive inverse norm");
            spectralGapLowerBound = Rational.ONE.divide(maxRowSum);
            spectralGapStrictlyPositive = spectralGapLowerBound.signum() > 0;

            // 3. Exact index formula: index(D) = (1/2) Tr(hat(gamma) + gamma)
            RationalComplex trSum = Qi.ZERO;
            for (int i = 0; i < dimension; i++) {
                trSum = trSum.add(ghat[i][i]).add(g[i][i]);
            }
            Rational computedIndex = trSum.real.multiply(Rational.of(1, 2));
            need(computedIndex.equals(topologicalIndex), "computed trace index must match topological index");

            // This single parent certifies NO path, continuity, connected chamber,
            // or spectral flow. The flags indicate certification, not the abstract
            // conditional theorem for an additional supplied continuous family.
            indexIsLocallyConstant = false;
            chamberInvarianceHolds = false;
        }

        public boolean valid() { return parent != null && parent.valid(); }
    }

    public static Result construct(Session122OverlapSource.Result o) {
        return new Result(o);
    }
}
