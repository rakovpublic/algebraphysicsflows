package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Complete leakage test for supplied constant A partial-normal + M on local jets. */
public final class Session131NormalJetOperator {
    private Session131NormalJetOperator() {}

    public static final class Request implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session119SourceFoldJets.Result source, target;
        private final RationalComplex[][] derivative, constant;
        public Request(Session119SourceFoldJets.Result source, Session119SourceFoldJets.Result target,
                RationalComplex[][] derivative, RationalComplex[][] constant) {
            this.source = source;
            this.target = target;
            need(valid(), "actual signed local jet target one order below its source");
            int rows = source.gamma5().length;
            Session107TensorLaws.shape(derivative, rows, rows);
            Session107TensorLaws.shape(constant, rows, rows);
            this.derivative = Qi.copy(derivative);
            this.constant = Qi.copy(constant);
        }
        public boolean valid() {
            return source != null && source.valid() && target != null && target.valid()
                    && source.parents.order > 0 && target.parents.order == source.parents.order - 1
                    && Qi.equal(source.gamma5(), target.gamma5());
        }
    }

    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Request parents;
        public final boolean mapsAllJets, testedBothDegrees;
        public final String scope = "SUPPLIED_CONSTANT_NORMAL_JET_OPERATOR; no physical operator, boundary realization or selected sign";
        private final List<RationalComplex[][]> normalLeak, constantLeak;
        private Result(Request q) {
            parents = q;
            List<RationalComplex[][]> a = new ArrayList<>(), b = new ArrayList<>();
            boolean passes = true;
            var gamma = q.source.gamma5();
            var id = Qi.identity(gamma.length);
            testedBothDegrees = q.target.parents.order > 0;
            for (int k = 0; k <= Math.min(1, q.target.parents.order); k++) {
                var rejected = Qi.sub(id, q.target.projector(k));
                var al = Qi.mul(rejected, Qi.mul(q.derivative, q.source.inclusion(k + 1)));
                var bl = Qi.mul(rejected, Qi.mul(q.constant, q.source.inclusion(k)));
                a.add(al);
                b.add(bl);
                passes &= Qi.isZero(al) && Qi.isZero(bl);
            }
            mapsAllJets = passes;
            if (testedBothDegrees) {
                int s = q.source.parents.orientation * q.target.parents.orientation;
                var aLaw = Qi.add(Qi.mul(gamma, q.derivative), Qi.scale(Qi.mul(q.derivative, gamma), Qi.of(s, 0)));
                var bLaw = Qi.sub(Qi.mul(gamma, q.constant), Qi.scale(Qi.mul(q.constant, gamma), Qi.of(s, 0)));
                need(passes == (Qi.isZero(aLaw) && Qi.isZero(bLaw)), "exact two-chirality normal and constant coefficient equivalence");
            }
            normalLeak = List.copyOf(a);
            constantLeak = List.copyOf(b);
        }
        public boolean valid() { return parents.valid(); }
        public RationalComplex[][] normalLeak(int k) { return leak(normalLeak, k); }
        public RationalComplex[][] constantLeak(int k) { return leak(constantLeak, k); }
        private RationalComplex[][] leak(List<RationalComplex[][]> leaks, int k) {
            need(k >= 0 && k <= parents.target.parents.order, "actual target derivative degree");
            return Qi.copy(leaks.get(k & 1));
        }
        /** No projection: only apply a universally verified typed operator to an owned jet. */
        public Session119SourceFoldJets.Jet apply(Session119SourceFoldJets.Jet jet) {
            need(jet != null && jet.parent == parents.source && mapsAllJets, "actual source jet and verified universal target parity");
            var data = jet.derivatives();
            var out = new ArrayList<RationalComplex[][]>();
            for (int k = 0; k < data.size() - 1; k++) {
                out.add(Qi.add(Qi.mul(parents.derivative, data.get(k + 1)), Qi.mul(parents.constant, data.get(k))));
            }
            return parents.target.jet(out);
        }
    }

    public static Result construct(Request q) {
        need(q != null && q.valid(), "actual supplied normal coefficient and signed jet parents");
        return new Result(q);
    }
}
