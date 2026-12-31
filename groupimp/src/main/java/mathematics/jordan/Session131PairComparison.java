package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Relative pair/line comparison on two supplied, root-stamped S115 paths. */
public final class Session131PairComparison {
    private Session131PairComparison() {}

    public static final class Request implements Serializable {
        private static final long serialVersionUID = 1L;
        public final List<Session115PairTransport.Arrow> from, to;
        public Request(List<Session115PairTransport.Arrow> from, List<Session115PairTransport.Arrow> to) {
            need(from != null && to != null && path(from) && path(to), "nonempty supplied rooted pair paths with identical actual internal endpoints");
            this.from = List.copyOf(from);
            this.to = List.copyOf(to);
            need(valid(), "same actual pair root and source interaction, not coordinate equality");
        }
        private static boolean path(List<Session115PairTransport.Arrow> arrows) {
            if (arrows.isEmpty()) return false;
            for (int i = 0; i < arrows.size(); i++) {
                var a = arrows.get(i);
                if (a == null || !a.valid() || (i > 0 && arrows.get(i - 1).target != a.source)) return false;
            }
            return arrows.get(0).source.parents.flag.sourceArrow == null;
        }
        public boolean valid() {
            return path(from) && path(to) && from.get(0).source == to.get(0).source
                    && last(from).parents.sourceArrow.parents.source == last(to).parents.sourceArrow.parents.source;
        }
    }

    private static Session115PairTransport.Arrow last(List<Session115PairTransport.Arrow> path) {
        return path.get(path.size() - 1);
    }
    private static RationalComplex[][] relative(RationalComplex[][] from, RationalComplex[][] to) {
        return Qi.mul(to, Session107Effective.inverse(from));
    }
    private static RationalComplex[][] pathCreator(List<Session115PairTransport.Arrow> path) {
        var value = path.get(0).creatorCoordinates();
        for (int i = 1; i < path.size(); i++) value = Qi.mul(path.get(i).creatorCoordinates(), value);
        return value;
    }
    private static List<RationalComplex[][]> dual(List<Session115PairTransport.Arrow> path) {
        List<RationalComplex[][]> value = new ArrayList<>(path.get(0).covectorSectors());
        for (int i = 1; i < path.size(); i++) {
            var step = path.get(i).covectorSectors();
            for (int k = 0; k < value.size(); k++) value.set(k, Qi.mul(step.get(k), value.get(k)));
        }
        return value;
    }

    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Request parents;
        public final Session131MarkingComparison.Result marks;
        public final RationalComplex determinantLine;
        public final String scope = "SUPPLIED_S111_S112_S115; no physical gauge, event or Lorentz/boundary arrow";
        private final RationalComplex[][] creator, adaptedSpin;
        private final List<RationalComplex[][]> sectors, covectors;
        private Result(Request q) {
            parents = q;
            var a = last(q.from).target;
            var b = last(q.to).target;
            marks = Session131MarkingComparison.compare(new Session131MarkingComparison.Request(a.parents.flag, b.parents.flag));
            var s = marks.relativeSpin();
            var u = pathCreator(q.from);
            var v = pathCreator(q.to);
            creator = relative(u, v);
            determinantLine = Session88Clifford.det(creator);
            need(determinantLine.multiply(Session88Clifford.det(u)).equals(Session88Clifford.det(v)), "relative determinant-line composition");
            adaptedSpin = Session114SourcePairStandardModel.evenExterior(creator);
            need(Qi.equal(Qi.mul(b.fock(), adaptedSpin), Qi.mul(s, a.fock())), "exact relative Fock square, not equality of ambient and adapted maps");
            var bridge = a.parents.source.fockToMinus();
            var nativeSpin = Qi.mul(bridge, Qi.mul(s, Session107Effective.inverse(bridge)));
            need(Qi.equal(Qi.mul(b.nativeFock(), adaptedSpin), Qi.mul(nativeSpin, a.nativeFock())), "same actual Clifford bridge relative Fock square");
            var da = dual(q.from);
            var db = dual(q.to);
            List<RationalComplex[][]> ss = new ArrayList<>(), dd = new ArrayList<>();
            need(a.branches.size() == b.branches.size(), "same ordered exterior sector domain");
            for (int k = 0; k < a.branches.size(); k++) {
                var x = a.branches.get(k);
                var y = b.branches.get(k);
                need(x.eDegree == y.eDegree && x.nDegree == y.nDegree, "same actual sector bidegree");
                var applied = Qi.mul(s, x.inclusion());
                var m = Qi.mul(y.projection(), applied);
                need(Qi.equal(Qi.mul(y.inclusion(), m), applied), "relative sector action square");
                var d = Session115PairTransport.complementaryCovector(creator, x.eDegree, x.nDegree, m);
                need(Qi.equal(Qi.mul(d, da.get(k)), db.get(k)), "relative forward dual composition on shared actual source pair");
                ss.add(m);
                dd.add(d);
            }
            sectors = List.copyOf(ss);
            covectors = List.copyOf(dd);
        }
        public boolean valid() { return parents.valid() && marks.valid(); }
        public RationalComplex[][] creator() { return Qi.copy(creator); }
        public RationalComplex[][] adaptedSpin() { return Qi.copy(adaptedSpin); }
        public List<RationalComplex[][]> sectors() { return Session107Operator.copy(sectors); }
        public List<RationalComplex[][]> covectors() { return Session107Operator.copy(covectors); }
    }
    public static Result compare(Request q) {
        need(q != null && q.valid(), "actual common-root supplied pair comparison");
        return new Result(q);
    }
}
