package mathematics.jordan;

import java.util.List;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Compares two supplied source histories without choosing a lift or identifying physical events. */
public final class Session131MarkingComparison {
    private Session131MarkingComparison() {}

    private static Session112SourceFlag.Flag root(Session112SourceFlag.Flag f) {
        while (f.sourceArrow != null) {
            need(f.previous != null && f.sourceArrow.parents.previous == f.previous.sourceArrow,
                    "actual preceding flag and source-arrow parents");
            f = f.previous;
        }
        return f;
    }

    public static final class Request implements java.io.Serializable {
        private static final long serialVersionUID = 1L;
        public final Session112SourceFlag.Flag from, to, root;
        public Request(Session112SourceFlag.Flag from, Session112SourceFlag.Flag to) {
            need(from != null && from.valid() && to != null && to.valid()
                    && from.sourceArrow != null && to.sourceArrow != null, "two supplied nonempty marking histories");
            root = root(from);
            need(root == root(to), "same actual marking root, not coordinate equality");
            need(from.sourceArrow.parents.source == to.sourceArrow.parents.source,
                    "same actual equipped source interaction, not an isomorphic lift");
            this.from = from;
            this.to = to;
        }
        public boolean valid() { return from.valid() && to.valid(); }
    }

    private static RationalComplex[][] marks(Session112SourceFlag.Flag f) {
        return new RationalComplex[][] {Session88Clifford.even(f.first()),
                Session88Clifford.even(f.originalSecond()), Session88Clifford.even(f.orthogonalSecond())};
    }

    /** Returns the unique multiplier for a nonzero mark, or null for distinct rays. */
    private static RationalComplex rayMultiplier(RationalComplex[] x, RationalComplex[] y) {
        int i = 0;
        while (i < x.length && Qi.isZero(x[i])) i++;
        need(i < x.length, "nonzero admitted source mark");
        RationalComplex t = y[i].divide(x[i]);
        return !Qi.isZero(t) && Qi.equal(Qi.scale(x, t), y) ? t : null;
    }

    private static int checkIntertwiners(RationalComplex[][] map, List<RationalComplex[][]> from,
            List<RationalComplex[][]> to, String law) {
        need(from.size() == to.size(), law + " label domain");
        for (int i = 0; i < from.size(); i++)
            need(Qi.equal(Qi.mul(map, from.get(i)), Qi.mul(to.get(i), map)), law);
        return from.size();
    }

    public static final class Result implements java.io.Serializable {
        private static final long serialVersionUID = 1L;
        public final Request parents;
        public final boolean sameVectorTransport, sameSpinTransport, sameEquippedTransport;
        public final boolean sameProjectiveMarks, sameExactMarks, sameAnnihilatorFlag;
        public final int leftSquares, rightSquares, familySquares;
        public final String scope = "SUPPLIED_COMMON_ROOT_CHART_COMPARISON; no native event, physical gauge, or lift selector";
        private final RationalMatrix vector;
        private final RationalComplex[][] spin, equipped;
        private final RationalComplex[] multipliers;

        private Result(Request q) {
            parents = q;
            var a = q.from.sourceArrow;
            var b = q.to.sourceArrow;
            var as = a.spin();
            var bs = b.spin();
            var ap = a.physical();
            var bp = b.physical();
            sameVectorTransport = a.vector().equals(b.vector());
            sameSpinTransport = Qi.equal(as, bs);
            sameEquippedTransport = Qi.equal(ap, bp);
            vector = b.vector().multiply(a.vector().transpose());
            spin = Qi.mul(bs, Qi.adjoint(as));
            var apInv = Session107Effective.inverse(ap);
            var bpInv = Session107Effective.inverse(bp);
            equipped = Qi.mul(bp, apInv);
            var equippedInv = Qi.mul(ap, bpInv);
            need(vector.multiply(a.vector()).equals(b.vector()) && Qi.equal(Qi.mul(spin, as), bs)
                    && Qi.equal(Qi.mul(equipped, ap), bp), "actual relative vector/Spin/equipped composition");
            need(Qi.equal(Qi.mul(Qi.adjoint(equippedInv), Qi.mul(a.frame.metric(), equippedInv)), b.frame.metric()),
                    "relative equipped kinetic metric square");
            need(Qi.equal(Qi.mul(equipped, a.frame.realStructure()), Qi.mul(b.frame.realStructure(), Qi.conj(equipped))),
                    "relative equipped anti-linear J square");
            need(Qi.equal(Qi.mul(equipped, a.frame.grading()), Qi.mul(b.frame.grading(), equipped)),
                    "relative equipped grading square");
            leftSquares = checkIntertwiners(equipped, a.frame.left(), b.frame.left(), "relative labelled left action");
            rightSquares = checkIntertwiners(equipped, a.frame.right(), b.frame.right(), "relative labelled right action");
            familySquares = checkIntertwiners(equipped, a.rawFamily(), b.rawFamily(), "relative whole-family operator");
            var leftBasis = q.from.compactBasis();
            need(vector.multiply(leftBasis).columnProjector().equals(q.to.compactBasis().columnProjector()),
                    "actual relative compact plane square");
            var c = Session112SourceFlag.compactCoordinateMap();
            var ambient = Qi.mul(c, Qi.mul(Session107FluctuationMap.realMatrix(vector), Session107Effective.inverse(c)));
            need(Qi.equal(Qi.mul(ambient, q.from.complexStructure()), Qi.mul(q.to.complexStructure(), ambient)),
                    "actual relative source complex structure square");
            var x = marks(q.from);
            var y = marks(q.to);
            multipliers = new RationalComplex[x.length];
            boolean rays = true, exact = true;
            for (int i = 0; i < x.length; i++) {
                need(Qi.equal(Qi.apply(spin, x[i]), y[i]), "actual relative Spin representative square");
                multipliers[i] = rayMultiplier(x[i], y[i]);
                rays &= multipliers[i] != null;
                exact &= Qi.equal(x[i], y[i]);
            }
            sameProjectiveMarks = rays;
            sameExactMarks = exact;
            sameAnnihilatorFlag = Qi.equal(Session112SourceFlag.projector(q.from.firstAnnihilator()),
                    Session112SourceFlag.projector(q.to.firstAnnihilator()))
                    && Qi.equal(Session112SourceFlag.projector(q.from.intersection()),
                    Session112SourceFlag.projector(q.to.intersection()));
        }

        public boolean valid() { return parents.valid(); }
        public RationalMatrix relativeVector() { return vector; }
        public RationalComplex[][] relativeSpin() { return Qi.copy(spin); }
        public RationalComplex[][] relativeEquipped() { return Qi.copy(equipped); }
        /** In order: first, raw second, orthogonalized second, in the existing common coordinate model. */
        public RationalComplex[] rayMultipliers() { return multipliers.clone(); }
    }

    public static Result compare(Request q) {
        need(q != null && q.valid(), "actual common-root supplied marking comparison");
        return new Result(q);
    }
}
