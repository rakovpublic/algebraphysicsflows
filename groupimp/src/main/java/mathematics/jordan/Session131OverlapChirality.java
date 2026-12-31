package mathematics.jordan;

import java.io.Serializable;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Canonical finite GW grading comparison, including the actual cutoff defect. */
public final class Session131OverlapChirality {
    private Session131OverlapChirality() {}

    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session122OverlapSource.Result parent;
        public final int cutoffRank, cutoffPlus, cutoffMinus;
        public final boolean equalGradingMultiplicities;
        public final String scope = "ACTUAL_FINITE_OVERLAP_COEFFICIENT_GRADING; not ordinary spacetime Weyl, physical mirror removal or continuum limit";
        private final RationalComplex[][] comparison, inverseOnComplement, cutoffProjector;

        private Result(Session122OverlapSource.Result o) {
            parent = o;
            var id = Qi.identity(o.dimension);
            var gamma = o.parents.gamma();
            var modified = o.modifiedGrading();
            var g = o.metric();
            var a = o.parents.spacing;
            comparison = Qi.sub(id, Qi.scale(o.operator(), a.multiply(Rational.of(1, 2))));
            need(Qi.equal(Qi.mul(comparison, modified), Qi.mul(gamma, comparison)), "finite modified-to-ordinary coefficient grading square");
            var sharp = Qi.mul(Session107Effective.inverse(g), Qi.mul(Qi.adjoint(comparison), g));
            var gram = Qi.sub(id, Qi.scale(o.spectralSquare(), a.multiply(a).multiply(Rational.of(1, 4))));
            need(Qi.equal(Qi.mul(sharp, comparison), gram) && Qi.equal(Qi.mul(comparison, sharp), gram), "actual normal comparison and cutoff Gram identity");
            var kernel = Qi.kernel(comparison);
            cutoffRank = kernel.size();
            if (cutoffRank == 0) cutoffProjector = Qi.zero(o.dimension, o.dimension);
            else {
                var b = Qi.columns(kernel, o.dimension);
                var bg = Qi.mul(Qi.adjoint(b), g);
                cutoffProjector = Qi.mul(b, Qi.mul(Session107Effective.inverse(Qi.mul(bg, b)), bg));
            }
            var p = cutoffProjector;
            var pp = Qi.sub(id, p);
            need(Qi.equal(Qi.mul(p, p), p) && Qi.equal(Qi.mul(Qi.adjoint(p), g), Qi.mul(g, p)), "actual weighted cutoff projector");
            need(Qi.isZero(Qi.mul(comparison, p)) && Qi.isZero(Qi.mul(p, comparison)), "two-sided actual cutoff annihilation");
            need(Qi.isZero(Qi.commutator(gamma, p)) && Qi.isZero(Qi.mul(Qi.add(gamma, modified), p)), "exact cutoff chirality reversal; no deletion");
            inverseOnComplement = Qi.sub(Session107Effective.inverse(Qi.add(comparison, p)), p);
            var r = inverseOnComplement;
            need(Qi.equal(Qi.mul(comparison, r), pp) && Qi.equal(Qi.mul(r, comparison), pp), "inverse only on the orthogonal cutoff complement");
            need(Qi.equal(Qi.mul(r, gamma), Qi.mul(modified, r)), "inverse grading square on the complement");
            var gp = Qi.mul(gamma, p);
            cutoffPlus = Qi.rank(Qi.add(p, gp));
            cutoffMinus = Qi.rank(Qi.sub(p, gp));
            need(cutoffPlus + cutoffMinus == cutoffRank, "complete actual cutoff eigenspace partition");
            need(Qi.trace(Qi.sub(modified, gamma)).equals(Qi.of(2L * (cutoffMinus - cutoffPlus), 0)), "global trace difference is exactly the reversed cutoff signature");
            equalGradingMultiplicities = cutoffPlus == cutoffMinus;
        }

        public boolean valid() { return parent.valid(); }
        public RationalComplex[][] comparison() { return Qi.copy(comparison); }
        public RationalComplex[][] inverseOnComplement() { return Qi.copy(inverseOnComplement); }
        public RationalComplex[][] cutoffProjector() { return Qi.copy(cutoffProjector); }
    }

    public static Result construct(Session122OverlapSource.Result overlap) {
        need(overlap != null && overlap.valid(), "actual certified finite overlap parent");
        return new Result(overlap);
    }
}
