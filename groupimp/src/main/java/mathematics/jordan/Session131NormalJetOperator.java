package mathematics.jordan;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.Rational;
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

    /** Actual boundary derivatives A^(k), B^(k), not Taylor coefficients. */
    public static final class VariableRequest implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session119SourceFoldJets.Result source, target;
        private final List<RationalComplex[][]> a, b;
        public VariableRequest(Session119SourceFoldJets.Result source, Session119SourceFoldJets.Result target,
                List<RationalComplex[][]> a, List<RationalComplex[][]> b) {
            this.source = source;
            this.target = target;
            need(valid(), "actual signed local jet target one order below its source");
            int n = source.gamma5().length;
            need(a != null && b != null && a.size() == source.parents.order && b.size() == a.size(),
                    "one derivative of each coefficient per target degree");
            for (var x : a) Session107TensorLaws.shape(x, n, n);
            for (var x : b) Session107TensorLaws.shape(x, n, n);
            this.a = Session119SourceFoldJets.copy(a);
            this.b = Session119SourceFoldJets.copy(b);
        }
        public boolean valid() {
            return source != null && source.valid() && target != null && target.valid()
                    && source.parents.order > 0 && target.parents.order == source.parents.order - 1
                    && Qi.equal(source.gamma5(), target.gamma5());
        }
    }

    public static final class VariableResult implements Serializable {
        private static final long serialVersionUID = 1L;
        public final VariableRequest parents;
        public final boolean mapsAllJets;
        public final String scope = "SUPPLIED_NORMAL_COEFFICIENT_JETS; no physical operator, boundary realization or selected sign";
        private final List<List<RationalComplex[][]>> blocks, leaks;
        private final RationalComplex[][] boundaryForm;
        private VariableResult(VariableRequest p) {
            parents = p;
            List<List<RationalComplex[][]>> cs = new ArrayList<>(), ls = new ArrayList<>();
            var id = Qi.identity(p.source.gamma5().length);
            boolean passes = true;
            for (int k = 0; k <= p.target.parents.order; k++) {
                var rejected = Qi.sub(id, p.target.projector(k));
                List<RationalComplex[][]> row = new ArrayList<>(), leak = new ArrayList<>();
                BigInteger left = BigInteger.ZERO, right = BigInteger.ONE;
                for (int j = 0; j <= k + 1; j++) {
                    var c = Qi.zero(id.length, id.length);
                    if (j > 0) c = Qi.scale(p.a.get(k - j + 1), exact(left));
                    if (j <= k) c = Qi.add(c, Qi.scale(p.b.get(k - j), exact(right)));
                    var ell = Qi.mul(rejected, Qi.mul(c, p.source.inclusion(j)));
                    row.add(c);
                    leak.add(ell);
                    passes &= Qi.isZero(ell);
                    left = right;
                    if (j <= k) right = right.multiply(BigInteger.valueOf(k - j)).divide(BigInteger.valueOf(j + 1L));
                }
                cs.add(List.copyOf(row));
                ls.add(List.copyOf(leak));
            }
            blocks = List.copyOf(cs);
            leaks = List.copyOf(ls);
            mapsAllJets = passes;
            boundaryForm = Qi.mul(Qi.adjoint(p.target.inclusion(0)), Qi.mul(p.a.get(0), p.source.inclusion(0)));
            // At k=1, the isolated A_0 block on u_2 sends epsilon to -delta.
            need(!passes || p.target.parents.order == 0 || Qi.isZero(boundaryForm),
                    "degree-one admission annihilates the standard Hermitian Green trace pairing");
        }
        /** Coefficient of the endpoint term v† A(0) u in the standard Hermitian
         * pairing and normal coordinate, expressed in actual target/source trace coordinates.
         * No boundary sign, other endpoint, Hilbert domain or adjoint realization is chosen. */
        public RationalComplex[][] standardGreenTracePairing() { return Qi.copy(boundaryForm); }
        private static RationalComplex exact(BigInteger x) {
            return new RationalComplex(new Rational(x, BigInteger.ONE), Rational.ZERO);
        }
        public boolean valid() { return parents.valid(); }
        public RationalComplex[][] leak(int outputDegree, int inputDegree) {
            need(outputDegree >= 0 && outputDegree <= parents.target.parents.order
                    && inputDegree >= 0 && inputDegree <= outputDegree + 1, "actual Leibniz block degrees");
            return Qi.copy(leaks.get(outputDegree).get(inputDegree));
        }
        public Session119SourceFoldJets.Jet apply(Session119SourceFoldJets.Jet jet) {
            need(jet != null && jet.parent == parents.source && mapsAllJets, "actual source jet and zero universal Leibniz leakage");
            var input = jet.derivatives();
            List<RationalComplex[][]> output = new ArrayList<>();
            for (var row : blocks) {
                var value = Qi.zero(row.get(0).length, jet.coefficientColumns);
                for (int j = 0; j < row.size(); j++) value = Qi.add(value, Qi.mul(row.get(j), input.get(j)));
                output.add(value);
            }
            return parents.target.jet(output);
        }
    }

    public static final class FrameRequest implements Serializable {
        private static final long serialVersionUID = 1L;
        public final VariableResult operator;
        public final Session131LorentzJetAction.Result source, target;
        public FrameRequest(VariableResult operator, Session131LorentzJetAction.Result source,
                Session131LorentzJetAction.Result target) {
            this.operator = operator;
            this.source = source;
            this.target = target;
            need(valid(), "same actual operator endpoints, Weyl parent and ordinary Spin change");
        }
        public boolean valid() {
            return operator != null && operator.valid() && source != null && source.valid() && target != null && target.valid()
                    && source.parents.jets == operator.parents.source && target.parents.jets == operator.parents.target
                    && source.parents.weyl == target.parents.weyl && Qi.equal(source.spin(), target.spin());
        }
    }

    public static final class FrameResult implements Serializable {
        private static final long serialVersionUID = 1L;
        public final FrameRequest parents;
        public final VariableResult transformed;
        private final RationalComplex[][] metric, green, standardPullback;
        public final String scope = "SUPPLIED_CONSTANT_ORDINARY_SPIN_COORDINATE_CHANGE; no physical metric, operator or domain";
        private FrameResult(FrameRequest q) {
            parents = q;
            var s = q.source.spin();
            var inv = Session107Effective.inverse(s);
            var p = q.operator.parents;
            metric = Qi.mul(Qi.adjoint(inv), inv);
            need(Qi.equal(Qi.mul(Qi.adjoint(s), Qi.mul(metric, s)), Qi.identity(s.length)), "transported standard metric square");
            transformed = constructVariable(new VariableRequest(p.source, p.target, conjugate(p.a, s, inv), conjugate(p.b, s, inv)));
            for (int k = 0; k <= p.target.parents.order; k++) {
                for (int j = 0; j <= k + 1; j++) {
                    need(Qi.equal(Qi.mul(transformed.blocks.get(k).get(j), s), Qi.mul(s, q.operator.blocks.get(k).get(j))),
                            "actual ambient Leibniz block square");
                    need(Qi.equal(Qi.mul(transformed.leak(k, j), q.source.block(j)), Qi.mul(s, q.operator.leak(k, j))),
                            "actual signed Leibniz defect square");
                }
            }
            need(transformed.mapsAllJets == q.operator.mapsAllJets, "unchanged universal parity admission");
            green = Qi.mul(Qi.adjoint(p.target.inclusion(0)), Qi.mul(metric,
                    Qi.mul(transformed.parents.a.get(0), p.source.inclusion(0))));
            var t = Qi.adjoint(q.target.block(0));
            var u = q.source.block(0);
            need(Qi.equal(Qi.mul(t, Qi.mul(green, u)), q.operator.standardGreenTracePairing()), "transported Green trace congruence");
            standardPullback = Qi.mul(t, Qi.mul(transformed.standardGreenTracePairing(), u));
        }
        public boolean valid() { return parents.valid(); }
        public RationalComplex[][] transportedMetric() { return Qi.copy(metric); }
        public RationalComplex[][] transportedGreenTracePairing() { return Qi.copy(green); }
        public RationalComplex[][] pulledBackUntransportedMetricPairing() { return Qi.copy(standardPullback); }
        private static List<RationalComplex[][]> conjugate(List<RationalComplex[][]> coefficients,
                RationalComplex[][] s, RationalComplex[][] inv) {
            var out = new ArrayList<RationalComplex[][]>();
            for (var c : coefficients) out.add(Qi.mul(s, Qi.mul(c, inv)));
            return out;
        }
    }

    public static FrameResult transportFrame(FrameRequest q) {
        need(q != null && q.valid(), "actual ordinary Spin frame and signed coefficient operator");
        return new FrameResult(q);
    }

    public static final class AdjointRequest implements Serializable {
        private static final long serialVersionUID = 1L;
        public final VariableResult primal;
        public final FrameResult frame;
        public final Session119SourceFoldJets.Result source, target;
        public AdjointRequest(VariableResult primal, FrameResult frame,
                Session119SourceFoldJets.Result source, Session119SourceFoldJets.Result target) {
            this.primal = primal;
            this.frame = frame;
            this.source = source;
            this.target = target;
            need(valid(), "actual primal with one extra coefficient derivative and swapped signed adjoint jet parents");
        }
        public boolean valid() {
            return primal != null && primal.valid() && (frame == null || frame.valid() && frame.parents.operator == primal)
                    && source != null && source.valid() && target != null && target.valid()
                    && primal.parents.target.parents.order > 0
                    && source.parents.order == primal.parents.target.parents.order
                    && target.parents.order == source.parents.order - 1
                    && source.parents.orientation == primal.parents.target.parents.orientation
                    && target.parents.orientation == primal.parents.source.parents.orientation
                    && Qi.equal(primal.parents.source.gamma5(), source.gamma5()) && Qi.equal(source.gamma5(), target.gamma5());
        }
    }

    public record LeakDegree(int output, int input) implements Serializable {}

    public static final class AdjointResult implements Serializable {
        private static final long serialVersionUID = 1L;
        public final AdjointRequest parents;
        public final VariableResult standardAdjoint, adjoint;
        public final boolean frontierApplies;
        public final List<LeakDegree> possibleAdjointLeakage;
        public final String scope = "SUPPLIED_FORMAL_HERMITIAN_ADJOINT_JETS; no densely defined domain, boundary realization or self-adjointness";
        private AdjointResult(AdjointRequest p) {
            parents = p;
            var id = Qi.identity(p.source.gamma5().length);
            standardAdjoint = adjointIn(p, p.primal.parents, id);
            if (p.frame == null) {
                adjoint = standardAdjoint;
            } else {
                adjoint = adjointIn(p, p.frame.transformed.parents, p.frame.metric);
                var s = p.frame.parents.source.spin();
                for (int k = 0; k <= p.target.parents.order; k++) {
                    need(Qi.equal(Qi.mul(adjoint.parents.a.get(k), s), Qi.mul(s, standardAdjoint.parents.a.get(k)))
                            && Qi.equal(Qi.mul(adjoint.parents.b.get(k), s), Qi.mul(s, standardAdjoint.parents.b.get(k))),
                            "constant metric formal adjoint commutes with supplied Spin coordinate transport");
                }
                need(adjoint.mapsAllJets == standardAdjoint.mapsAllJets, "unchanged formal adjoint parity admission");
            }
            frontierApplies = p.primal.mapsAllJets;
            var candidates = new ArrayList<LeakDegree>();
            if (frontierApplies) {
                int r = p.primal.parents.target.parents.order;
                for (int k = 0; k <= p.target.parents.order; k++) {
                    for (int j = 0; j <= k + 1; j++) {
                        int m = k - j + 1;
                        // The unwanted adjoint block is dual to primal input parity k+1.
                        // For even primal inputs use degrees 0,2; for odd inputs use 1,3.
                        long firstOrderSeparatingThePair = (long) m + ((k & 1) == 0 ? 2 : 1);
                        if (m > 0 && firstOrderSeparatingThePair > r) {
                            candidates.add(new LeakDegree(k, j));
                        } else {
                            need(Qi.isZero(standardAdjoint.leak(k, j)) && Qi.isZero(adjoint.leak(k, j)),
                                    "outside the sharp finite formal-adjoint frontier, primal admission forces zero leakage");
                        }
                    }
                }
            }
            possibleAdjointLeakage = List.copyOf(candidates);
        }
        private static VariableResult adjointIn(AdjointRequest p, VariableRequest q, RationalComplex[][] h) {
            var inverse = Session107Effective.inverse(h);
            var a = new ArrayList<RationalComplex[][]>();
            var b = new ArrayList<RationalComplex[][]>();
            for (int k = 0; k <= p.target.parents.order; k++) {
                a.add(Qi.scale(sharp(q.a.get(k), h, inverse), Qi.of(-1, 0)));
                b.add(sharp(Qi.sub(q.b.get(k), q.a.get(k + 1)), h, inverse));
            }
            return constructVariable(new VariableRequest(p.source, p.target, a, b));
        }
        private static RationalComplex[][] sharp(RationalComplex[][] x, RationalComplex[][] h, RationalComplex[][] inverse) {
            return Qi.mul(inverse, Qi.mul(Qi.adjoint(x), h));
        }
        public boolean valid() { return parents.valid(); }
    }

    public static AdjointResult formalAdjoint(AdjointRequest q) {
        need(q != null && q.valid(), "actual supplied formal adjoint request");
        return new AdjointResult(q);
    }

    public static final class MovingOperatorFrameRequest implements Serializable {
        private static final long serialVersionUID = 1L;
        public final VariableResult operator;
        public final Session131LorentzJetAction.MovingFrame source, target;
        public MovingOperatorFrameRequest(VariableResult operator, Session131LorentzJetAction.MovingFrame source,
                Session131LorentzJetAction.MovingFrame target) {
            this.operator = operator;
            this.source = source;
            this.target = target;
            need(valid(), "actual operator owners and same admitted moving Spin frame on overlapping derivatives");
        }
        public boolean valid() {
            if (operator == null || !operator.valid() || source == null || !source.valid() || target == null || !target.valid()
                    || !source.preservesSignedJets || !target.preservesSignedJets
                    || source.parents.value.parents.jets != operator.parents.source || target.parents.value.parents.jets != operator.parents.target
                    || source.parents.value.parents.weyl != target.parents.value.parents.weyl) return false;
            for (int k = 0; k <= operator.parents.target.parents.order; k++) {
                if (!Qi.equal(source.ordinaryDerivative(k),target.ordinaryDerivative(k))) return false;
            }
            return true;
        }
    }

    public static final class MovingOperatorFrame implements Serializable {
        private static final long serialVersionUID = 1L;
        public final MovingOperatorFrameRequest parents;
        public final VariableResult transformed;
        private final List<RationalComplex[][]> correction;
        public final String scope = "SUPPLIED_MOVING_SPIN_FRAME_COORDINATE_CONJUGACY; connection term is induced by the supplied frame, not a native gauge field";
        private MovingOperatorFrame(MovingOperatorFrameRequest q) {
            parents = q;
            var p = q.operator.parents;
            int r = p.target.parents.order;
            var s = new ArrayList<RationalComplex[][]>();
            var ds = new ArrayList<RationalComplex[][]>();
            var t = new ArrayList<RationalComplex[][]>();
            for (int k = 0; k <= r; k++) {
                s.add(q.source.ordinaryDerivative(k));
                ds.add(q.source.ordinaryDerivative(k+1));
            }
            t.add(Session107Effective.inverse(s.get(0)));
            for (int k = 1; k <= r; k++) {
                var sum = squareZero(s);
                for (int j = 1; j <= k; j++) sum = Qi.add(sum,Qi.scale(Qi.mul(s.get(j),t.get(k-j)),choose(k,j)));
                t.add(Qi.scale(Qi.mul(t.get(0),sum),Qi.of(-1,0)));
            }
            var id = multiply(s,t);
            for (int k = 0; k <= r; k++) {
                need(k == 0 ? Qi.equal(id.get(k),Qi.identity(s.get(0).length)) : Qi.isZero(id.get(k)), "actual inverse frame jet");
            }
            var a = multiply(multiply(s,p.a),t);
            var b = multiply(multiply(s,p.b),t);
            correction = List.copyOf(multiply(multiply(a,ds),t));
            for (int k = 0; k <= r; k++) b.set(k,Qi.sub(b.get(k),correction.get(k)));
            transformed = constructVariable(new VariableRequest(p.source,p.target,a,b));
            for (int k = 0; k <= r; k++) for (int j = 0; j <= k+1; j++) {
                var left = squareZero(s);
                var right = squareZero(s);
                for (int l = j; l <= k+1; l++) {
                    left = Qi.add(left,Qi.scale(Qi.mul(transformed.blocks.get(k).get(l),q.source.ordinaryDerivative(l-j)),choose(l,j)));
                }
                for (int l = Math.max(0,j-1); l <= k; l++) {
                    right = Qi.add(right,Qi.scale(Qi.mul(s.get(k-l),q.operator.blocks.get(l).get(j)),choose(k,l)));
                }
                need(Qi.equal(left,right), "actual ambient jet square for the moving-frame coefficient conjugacy");
            }
            need(transformed.mapsAllJets == q.operator.mapsAllJets, "same universal signed admission under the invertible even frame jet");
        }
        public boolean valid() { return parents.valid(); }
        /** The coefficient jet subtracted from plain conjugation of the value term. */
        public RationalComplex[][] frameCorrection(int degree) { return Qi.copy(correction.get(degree)); }
        private static RationalComplex[][] squareZero(List<RationalComplex[][]> x) { return Qi.zero(x.get(0).length,x.get(0).length); }
        private static List<RationalComplex[][]> multiply(List<RationalComplex[][]> x,List<RationalComplex[][]> y) {
            var out = new ArrayList<RationalComplex[][]>();
            for (int k = 0; k < x.size(); k++) {
                var d = squareZero(x);
                for (int j = 0; j <= k; j++) d = Qi.add(d,Qi.scale(Qi.mul(x.get(j),y.get(k-j)),choose(k,j)));
                out.add(d);
            }
            return out;
        }
        private static RationalComplex choose(int n,int k) {
            var c = BigInteger.ONE;
            for (int i = 0; i < Math.min(k,n-k); i++) c = c.multiply(BigInteger.valueOf(n-i)).divide(BigInteger.valueOf(i+1L));
            return new RationalComplex(new Rational(c,BigInteger.ONE),Rational.ZERO);
        }
    }

    public static MovingOperatorFrame transportMovingFrame(MovingOperatorFrameRequest q) {
        need(q != null && q.valid(), "actual moving ordinary Spin operator comparison");
        return new MovingOperatorFrame(q);
    }

    public static VariableResult constructVariable(VariableRequest q) {
        need(q != null && q.valid(), "actual supplied variable coefficient and signed jet parents");
        return new VariableResult(q);
    }

    public static Result construct(Request q) {
        need(q != null && q.valid(), "actual supplied normal coefficient and signed jet parents");
        return new Result(q);
    }
}
