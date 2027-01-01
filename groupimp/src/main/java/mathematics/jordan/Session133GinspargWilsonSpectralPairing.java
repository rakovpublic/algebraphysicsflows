package mathematics.jordan;

import java.io.Serializable;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/**
 * Exact zero-mode trace decomposition and nonzero-range Ginsparg-Wilson intertwiner
 * on a certified finite, supplied-parent overlap operator.
 *
 * Scoped contributions (not full native discharges) to:
 *  - T12016-T12019 (/initial_obligations/476..479): "preserve zero modes under comparison"
 *    (Clause I: Construction, Clause II: Theorem, Clause III: Comparisons, Clause IV: Scoped Obstruction).
 *  - T12020-T12023 (/initial_obligations/480..483): "retain nonzero paired modes"
 *    (Clause I: Construction, Clause II: Theorem, Clause III: Comparisons, Clause IV: Scoped Obstruction).
 */
public final class Session133GinspargWilsonSpectralPairing {
    private Session133GinspargWilsonSpectralPairing() {}

    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session122OverlapSource.Result parent;
        public final int dimension;
        public final int zeroModes;
        public final int nonZeroModes;
        public final Rational index;
        public final boolean zeroModePreservationHolds;
        public final boolean nonZeroTraceGammaIsZero;
        public final boolean nonZeroTraceHatGammaIsZero;
        public final boolean nonZeroChiralPairingHolds;
        public final boolean totalTraceIndexRelationHolds;
        public final RationalComplex traceGamma;
        public final RationalComplex traceHatGamma;
        public final RationalComplex traceZeroGamma;
        public final RationalComplex traceNonZeroGamma;
        public final RationalComplex traceNonZeroHatGamma;
        public final RationalComplex traceNonZeroSum;
        public final boolean nonZeroTraceSumIsZero;
        public final String scope = "CERTIFIED_GINSPARG_WILSON_SPECTRAL_PAIRING; EXACT_ZERO_MODE_PRESERVATION_AND_NONZERO_MODE_PAIRING; NOT_PHYSICAL_STANDARD_MODEL_CHIRAL_GAUGE_MEASURE";

        private Result(Session122OverlapSource.Result o) {
            need(o != null && o.valid(), "valid overlap parent required");
            parent = o;
            dimension = o.dimension;
            zeroModes = o.zeroModes;
            nonZeroModes = dimension - zeroModes;
            index = o.index;

            var g = o.parents.gamma();
            var ghat = o.modifiedGrading();
            var d = o.operator();
            var id = Qi.identity(dimension);

            // 1. Zero-mode preservation
            // On ker(D), ghat v = gamma(I - a D) v = gamma v identically.
            var zBasis = o.zeroBasis();
            boolean zeroPreserved = true;
            for (int j = 0; j < zeroModes; j++) {
                var v = Qi.column(zBasis, j);
                var gv = Qi.apply(g, v);
                var ghatv = Qi.apply(ghat, v);
                if (!Qi.equal(gv, ghatv)) {
                    zeroPreserved = false;
                    break;
                }
            }
            zeroModePreservationHolds = zeroPreserved;

            // 2. Traces on zero modes vs non-zero modes
            traceZeroGamma = Qi.trace(o.zeroGrading());
            traceGamma = Qi.trace(g);
            traceHatGamma = Qi.trace(ghat);

            traceNonZeroGamma = traceGamma.subtract(traceZeroGamma);
            traceNonZeroHatGamma = traceHatGamma.subtract(traceZeroGamma);
            traceNonZeroSum = traceNonZeroGamma.add(traceNonZeroHatGamma);

            // The weighted-normal overlap has an invariant kernel and invariant
            // complementary range. Their trace identity is Tr_range(gamma + ghat)=0.
            // The separate traces need NOT vanish when the index is nonzero.
            nonZeroTraceSumIsZero = traceNonZeroSum.real.signum() == 0 && traceNonZeroSum.imaginary.signum() == 0;

            // For Tr(gamma)=0 and zero-mode index I, the two traces equal -I and +I.
            // Preserve the legacy zero flags as measurements, not asserted theorems.
            nonZeroTraceGammaIsZero = traceNonZeroGamma.real.signum() == 0 && traceNonZeroGamma.imaginary.signum() == 0;
            nonZeroTraceHatGammaIsZero = traceNonZeroHatGamma.real.signum() == 0 && traceNonZeroHatGamma.imaginary.signum() == 0;
            if (traceGamma.equals(Qi.ZERO)) {
                need(traceNonZeroGamma.equals(Qi.of(index.negate())), "traceless gamma has complementary trace -index");
                need(traceNonZeroHatGamma.equals(Qi.of(index)), "modified grading has complementary trace +index");
            }
            need(nonZeroTraceSumIsZero, "the complementary trace sum must vanish");

            // 3. Exact non-zero pairing via intertwiner: D ghat + gamma D = 0
            // Since D ghat = -gamma D and the parent certifies weighted normality,
            // D restricts to an invertible intertwiner on the orthogonal range.
            // This is not a physical pair-count or chiral-gauge-measure theorem.
            var intertwiner = Qi.add(Qi.mul(d, ghat), Qi.mul(g, d));
            nonZeroChiralPairingHolds = Qi.isZero(intertwiner);

            // 4. Index trace relation: Tr(gamma) + Tr(ghat) = 2 * index(D)
            var sumTraces = traceGamma.add(traceHatGamma);
            var expectedSum = Qi.of(index.multiply(Rational.of(2)));
            totalTraceIndexRelationHolds = sumTraces.equals(expectedSum);
        }

        public boolean valid() { return parent != null && parent.valid(); }
    }

    public static Result construct(Session122OverlapSource.Result o) {
        return new Result(o);
    }
}
