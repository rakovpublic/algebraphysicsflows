package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Actual ordinary Spin action on supplied normal jets, not a physical source domain. */
public final class Session131LorentzJetAction {
    private Session131LorentzJetAction() {}

    public static final class Request implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session113Lorentz.Weyl weyl;
        public final Session119SourceFoldJets.Result jets;
        private final RationalComplex[][] g;
        public Request(Session113Lorentz.Weyl weyl, Session119SourceFoldJets.Result jets, RationalComplex[][] g) {
            this.weyl = weyl;
            this.jets = jets;
            need(weyl != null && weyl.valid() && jets != null && jets.valid(), "actual supplied Weyl and parity jet parents");
            Session107TensorLaws.shape(g, 2, 2);
            need(Session88Clifford.det(g).equals(Qi.ONE), "actual determinant-one ordinary Spin input");
            this.g = Qi.copy(g);
            need(valid(), "identical ordinary chirality convention on both supplied parents");
        }
        public boolean valid() {
            return weyl.valid() && jets.valid() && Qi.equal(weyl.gamma5(), jets.gamma5());
        }
        public RationalComplex[][] spinInput() { return Qi.copy(g); }
    }

    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Request parents;
        public final String scope = "SUPPLIED_CONSTANT_ORDINARY_SPIN_ON_FACTORED_LOCAL_NORMAL_JETS; no event normal, physical field, or Hilbert domain";
        private final RationalComplex[][] spin, charge;
        private final List<RationalComplex[][]> blocks;
        private Result(Request q) {
            parents = q;
            spin = q.weyl.spinLift(q.g);
            charge = q.weyl.chargeConjugation();
            var grading = q.jets.gamma5();
            need(Qi.equal(Qi.mul(spin, grading), Qi.mul(grading, spin)), "ordinary Spin preserves supplied spacetime chirality");
            need(Qi.equal(Qi.mul(charge, Qi.conj(spin)), Qi.mul(spin, charge)), "ordinary real structure intertwines Spin on the two signed jet spaces");
            var items = new ArrayList<RationalComplex[][]>();
            for (int k = 0; k <= Math.min(1, q.jets.parents.order); k++) {
                var i = q.jets.inclusion(k);
                var r = q.jets.retraction(k);
                var applied = Qi.mul(spin, i);
                var block = Qi.mul(r, applied);
                need(Qi.equal(Qi.mul(i, block), applied), "exact signed Weyl coefficient block");
                items.add(block);
            }
            blocks = List.copyOf(items);
        }
        public boolean valid() { return parents.valid(); }
        public RationalComplex[][] spin() { return Qi.copy(spin); }
        public RationalComplex[][] block(int degree) {
            need(degree >= 0 && degree <= parents.jets.parents.order, "actual derivative degree");
            return Qi.copy(blocks.get(degree & 1));
        }
        public Session119SourceFoldJets.Jet apply(Session119SourceFoldJets.Jet jet) {
            need(jet != null && jet.parent == parents.jets, "identical actual signed jet parent");
            var out = new ArrayList<RationalComplex[][]>();
            for (var d : jet.derivatives()) out.add(Qi.mul(spin, d));
            return parents.jets.jet(out);
        }
        /** Ordinary charge conjugation with coefficientwise conjugation of passive columns;
         * this is not the internal J or a physical charge-real domain. */
        public Session119SourceFoldJets.Jet charge(Session119SourceFoldJets.Jet jet,
                Session119SourceFoldJets.Result opposite) {
            var q = parents.jets;
            need(jet != null && jet.parent == q && opposite != null && opposite.valid()
                    && opposite.parents.orientation == -q.parents.orientation
                    && opposite.parents.order == q.parents.order, "actual opposite-sign same-order local jet target");
            var out = new ArrayList<RationalComplex[][]>();
            for (var d : jet.derivatives()) out.add(Qi.mul(charge, Qi.conj(d)));
            return opposite.jet(out);
        }
    }
    public static final class OppositeTraceRequest implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Result from, to;
        public OppositeTraceRequest(Result from, Result to) {
            this.from = from;
            this.to = to;
            need(valid(), "same actual supplied Weyl parent and Spin element, opposite trace signs");
        }
        public boolean valid() {
            return from != null && to != null && from.valid() && to.valid()
                    && from.parents.weyl == to.parents.weyl && Qi.equal(from.parents.g, to.parents.g)
                    && from.parents.jets.parents.orientation == -to.parents.jets.parents.orientation;
        }
    }

    /** Exact one-element Hom. Zero proves that no full ordinary Spin intertwiner can exist. */
    public static final class OppositeTrace implements Serializable {
        private static final long serialVersionUID = 1L;
        public final OppositeTraceRequest parents;
        public final int elementLinearHomDimension;
        public final boolean fullLinearHomVanishesByThisElement;
        private final RationalComplex[][] antiLinear;
        private OppositeTrace(OppositeTraceRequest q) {
            parents = q;
            var a = q.from.block(0);
            var b = q.to.block(0);
            int n = a.length, m = b.length;
            var defect = Qi.zero(n*m, n*m);
            for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) {
                var x = Qi.zero(m, n);
                x[i][j] = Qi.ONE;
                var y = Qi.sub(Qi.mul(x, a), Qi.mul(b, x));
                for (int r = 0; r < m; r++) for (int c = 0; c < n; c++) defect[r*n+c][i*n+j] = y[r][c];
            }
            elementLinearHomDimension = n*m - Qi.rank(defect);
            fullLinearHomVanishesByThisElement = elementLinearHomDimension == 0;
            var from = q.from.parents.jets;
            var to = q.to.parents.jets;
            var image = Qi.mul(q.from.charge, Qi.conj(from.inclusion(0)));
            antiLinear = Qi.mul(to.retraction(0), image);
            need(n == m && Qi.rank(antiLinear) == n && Qi.equal(Qi.mul(to.inclusion(0), antiLinear), image), "ordinary charge is an exact anti-linear trace isomorphism");
            need(Qi.equal(Qi.mul(antiLinear, Qi.conj(a)), Qi.mul(b, antiLinear)), "anti-linear trace action comparison");
        }
        public boolean valid() { return parents.valid(); }
        public RationalComplex[][] antiLinear() { return Qi.copy(antiLinear); }
    }

    public static OppositeTrace compareTraces(OppositeTraceRequest q) {
        need(q != null && q.valid(), "actual opposite trace comparison request");
        return new OppositeTrace(q);
    }
    public static Result construct(Request q) {
        need(q != null && q.valid(), "actual supplied Lorentz and parity jet request");
        return new Result(q);
    }
}
