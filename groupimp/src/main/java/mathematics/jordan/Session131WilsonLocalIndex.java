package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import mathematics.linear.ExactMatrices;
import mathematics.linear.FiniteGroup;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.topology.IndexLocalCoefficients;
import mathematics.topology.IndexProblem;
import static mathematics.jordan.Session107TensorLaws.need;

/** Connects actual S122 link/cochain data to the existing index on the real Euclidean slice. */
public final class Session131WilsonLocalIndex {
    private Session131WilsonLocalIndex() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session122ConnectionWilson.Result wilson;
        public final IndexLocalCoefficients.Request coefficients;
        public final boolean fixedRealForm;
        private final RationalComplex[][][] charts;
        public Request(Session122ConnectionWilson.Result w, FiniteGroup group, Rational[][][][] vertexLift) {
            this(w, group, complex(vertexLift), false);
        }
        public static Request onFixedRealForm(Session122ConnectionWilson.Result w, FiniteGroup group, RationalComplex[][][][] vertexLift) {
            return new Request(w,group,vertexLift,true);
        }
        private Request(Session122ConnectionWilson.Result w, FiniteGroup group, RationalComplex[][][][] vertexLift, boolean fixedRealForm) {
            need(w != null && w.valid() && group != null && group.isPermutationGroup() && group.degree == w.vertices,
                    "actual assembled S122 and explicit vertex group of the source graph");
            wilson = w;
            this.fixedRealForm = fixedRealForm;
            var p = w.parents.equipment;
            int r = w.coefficientDimension;
            charts = new RationalComplex[w.vertices][][];
            var inverses = new RationalComplex[w.vertices][][];
            var metrics = new Rational[w.vertices][][];
            for (int v = 0; v < w.vertices; v++) {
                var m = p.metric(v);
                if (fixedRealForm) charts[v] = fixedChart(p.real(v),m);
                else {
                    need(Qi.equal(m, Qi.identity(r)), "real Euclidean coefficient slice, no hidden metric replacement");
                    charts[v] = Qi.identity(r);
                }
                inverses[v] = Session107Effective.inverse(charts[v]);
                metrics[v] = real(Qi.mul(Qi.adjoint(charts[v]), Qi.mul(m,charts[v])));
            }
            need(vertexLift != null && vertexLift.length == group.order, "one actual coefficient lift per supplied group element");
            var lifts = new Rational[group.order][w.vertices][][];
            for (int g = 0; g < group.order; g++) {
                need(vertexLift[g] != null && vertexLift[g].length == w.vertices, "actual vertex lift at every retained vertex");
                var perm = group.permutation(g);
                for (int v = 0; v < w.vertices; v++) {
                    Session107TensorLaws.shape(vertexLift[g][v],r,r);
                    lifts[g][v] = real(Qi.mul(inverses[perm[v]],Qi.mul(vertexLift[g][v],charts[v])));
                }
            }
            var edges = w.parents.equipment.source.parent.parents.source.parent.edges;
            need(edges.size() == w.edgeCount, "actual retained edge list on assembled Wilson parent");
            var oriented = new ArrayList<int[]>();
            var links = new Rational[w.edgeCount][][];
            var inc = w.incidence();
            for (int k = 0; k < w.edgeCount; k++) {
                var e = edges.get(k);
                oriented.add(new int[]{e.source,e.target});
                var inverse = Session107Effective.inverse(w.parents.link(k));
                if (fixedRealForm) need(Qi.isZero(w.realDefect(k)), "actual S122 edge link must preserve the equipped real structure");
                links[k] = real(Qi.mul(inverses[e.target], Qi.mul(inverse, charts[e.source])));
                for (int v = 0; v < w.vertices; v++) {
                    var from = Session122OverlapSource.block(inc, k*r,r,v*r,r);
                    var expected = Qi.zero(r,r);
                    if (e.target == v) expected = Qi.add(expected, Qi.identity(r));
                    if (e.source == v) expected = Qi.sub(expected, inverse);
                    need(Qi.equal(Qi.scale(Qi.mul(inverse, from), Qi.ONE.negate()), expected), "actual S122 tail-based to head-based cochain incidence square");
                }
            }
            var graph = IndexProblem.withAction("actual S122 retained graph", fixedRealForm ? "S122_ACTUAL_FIXED_REAL_FORM" : "S122_GRAPH_SUPPLIED_REAL_EUCLIDEAN_LINKS", w.vertices,
                    oriented, group, "SUPPLIED_VERTEX_PERMUTATIONS_NOT_NATIVE_FAMILY");
            coefficients = new IndexLocalCoefficients.Request(graph, links, lifts, metrics);
        }
        public boolean valid() { return wilson.valid() && coefficients.valid(); }
        public RationalComplex[][] chart(int v) { return Qi.copy(charts[v]); }
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Request parents;
        public final IndexLocalCoefficients.Result index;
        public final String scope = "ACTUAL_S122_GRAPH_AND_LINKS; checked real slice and supplied group lift; no physical Wilson index or family";
        private Result(Request q) {
            parents = q;
            index = IndexLocalCoefficients.construct(q.coefficients);
            need(index.evenKernel == q.wilson.parallelDimension, "cochain parallel kernel agrees with actual positive-weight S122 holonomy kernel");
        }
        public boolean valid() { return parents.valid() && index.valid(); }
    }
    private static RationalComplex[][] fixedChart(RationalComplex[][] j, RationalComplex[][] metric) {
        int r = j.length;
        need(Qi.equal(Qi.mul(j,Qi.conj(j)),Qi.identity(r)), "actual J square +1 for a fixed real form");
        need(Qi.equal(Qi.mul(Qi.adjoint(j),Qi.mul(metric,j)),Qi.conj(metric)), "actual metric antiunitarity of the supplied J");
        var eq = Qi.realify(j);
        for (int i = 0; i < 2*r; i++) {
            for (int k = r; k < 2*r; k++) eq[i][k] = eq[i][k].negate();
            eq[i][i] = eq[i][i].subtract(Rational.ONE);
        }
        var basis = ExactMatrices.nullspace(eq,2*r);
        need(basis.size() == r, "complete fixed-real dimension, not selected rank");
        var chart = Qi.zero(r,r);
        for (int c = 0; c < r; c++) for (int a = 0; a < r; a++)
            chart[a][c] = new RationalComplex(basis.get(c)[a],basis.get(c)[a+r]);
        need(Qi.equal(Qi.mul(j,Qi.conj(chart)),chart) && Qi.rank(chart) == r, "actual fixed-real chart and complexification isomorphism");
        return chart;
    }
    private static RationalComplex[][][][] complex(Rational[][][][] lift) {
        need(lift != null, "actual supplied group fibre lifts");
        var out = new RationalComplex[lift.length][][][];
        for (int g = 0; g < lift.length; g++) {
            need(lift[g] != null, "actual supplied vertex lifts for each group element");
            out[g] = new RationalComplex[lift[g].length][][];
            for (int v = 0; v < lift[g].length; v++) out[g][v] = Qi.fromRational(lift[g][v]);
        }
        return out;
    }
    private static Rational[][] real(RationalComplex[][] z) {
        var a = ExactMatrices.zero(z.length,z.length);
        for (int i = 0; i < z.length; i++) for (int j = 0; j < z.length; j++) {
            need(z[i][j].imaginary.signum() == 0, "actual real coefficient slice; complex coefficients not silently projected");
            a[i][j] = z[i][j].real;
        }
        return a;
    }
    public static Result construct(Request q) {
        need(q != null && q.valid(), "actual S122/index comparison inputs");
        return new Result(q);
    }
}
