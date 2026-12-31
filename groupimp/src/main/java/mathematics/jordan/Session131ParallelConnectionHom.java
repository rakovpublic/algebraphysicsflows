package mathematics.jordan;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import mathematics.linear.ExactMatrices;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** All equipped parallel maps between two actual supplied S122 connections on the identical source. */
public final class Session131ParallelConnectionHom {
    private Session131ParallelConnectionHom() {}
    public static final class Request implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session122ConnectionWilson.Result from, to;
        public final boolean semilinear;
        public Request(Session122ConnectionWilson.Result from, Session122ConnectionWilson.Result to, boolean semilinear) {
            this.from = from;
            this.to = to;
            this.semilinear = semilinear;
            need(valid(), "same actual retained S122 source and rooted component decomposition");
        }
        public boolean valid() {
            return from != null && to != null && from.valid() && to.valid()
                    && from.parents.equipment.source == to.parents.equipment.source
                    && Arrays.equals(from.roots(),to.roots()) && Arrays.equals(from.componentOf(),to.componentOf());
        }
        private RationalComplex[][] variance(RationalComplex[][] a) { return semilinear ? Qi.conj(a) : a; }
    }
    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Request parents;
        public final int realDimension;
        public final String scope = "ACTUAL_EQUIPPED_PARALLEL_HOM_ON_SUPPLIED_S122_LINKS; not a native fold-to-gauge or family map";
        private final List<Rational[]> kernel;
        private final RationalComplex[][][] changeTo, inverseFrom;
        private final int[] component;
        private final int m,n,width;
        private Result(Request q) {
            parents = q;
            n = q.from.coefficientDimension;
            m = q.to.coefficientDimension;
            width = Math.multiplyExact(2,Math.multiplyExact(m,n));
            component = q.from.componentOf();
            int comps = q.from.components, vertices = q.from.vertices;
            changeTo = new RationalComplex[vertices][][];
            inverseFrom = new RationalComplex[vertices][][];
            var fa = q.from.forestEmbedding();
            var fb = q.to.forestEmbedding();
            for (int v = 0; v < vertices; v++) {
                int c = component[v];
                inverseFrom[v] = Session107Effective.inverse(q.variance(Session122OverlapSource.block(fa,v*n,n,c*n,n)));
                changeTo[v] = Session122OverlapSource.block(fb,v*m,m,c*m,m);
            }
            var edges = q.from.parents.equipment.source.parent.parents.source.parent.edges;
            int rows = Math.multiplyExact(width,Math.addExact(edges.size(),Math.multiplyExact(2,vertices)));
            int cols = Math.multiplyExact(width,comps);
            var eq = ExactMatrices.zero(rows,cols);
            var ha = new RationalComplex[edges.size()][][];
            var hb = new RationalComplex[edges.size()][][];
            for (int e = 0; e < edges.size(); e++) { ha[e] = q.variance(q.from.holonomy(e)); hb[e] = q.to.holonomy(e); }
            for (int j = 0; j < width; j++) {
                var x = Qi.zero(m,n);
                int slot = j % (m*n);
                x[slot/n][slot%n] = j < m*n ? Qi.ONE : Qi.I;
                for (int e = 0; e < edges.size(); e++)
                    putColumn(eq,e*width,component[edges.get(e).source]*width+j,Qi.sub(Qi.mul(hb[e],x),Qi.mul(x,ha[e])));
                for (int v = 0; v < vertices; v++) {
                    var xv = Qi.mul(changeTo[v],Qi.mul(x,inverseFrom[v]));
                    var jDefect = Qi.sub(Qi.mul(xv,q.variance(q.from.parents.equipment.real(v))),Qi.mul(q.to.parents.equipment.real(v),Qi.conj(xv)));
                    var degreeDefect = Qi.sub(Qi.mul(xv,q.variance(q.from.parents.gamma(v))),Qi.mul(q.to.parents.gamma(v),xv));
                    int at = (edges.size()+2*v)*width;
                    putColumn(eq,at,component[v]*width+j,jDefect);
                    putColumn(eq,at+width,component[v]*width+j,degreeDefect);
                }
            }
            kernel = List.copyOf(ExactMatrices.nullspace(eq,cols));
            realDimension = kernel.size();
            for (var b : kernel) verify(reconstruct(b));
        }
        public boolean valid() { return parents.valid(); }
        public List<RationalComplex[][]> map(Rational[] coordinates) {
            need(coordinates != null && coordinates.length == realDimension, "actual real parallel Hom coordinates");
            var x = new Rational[width*parents.from.components];
            Arrays.fill(x,Rational.ZERO);
            for (int j = 0; j < coordinates.length; j++) {
                need(coordinates[j] != null, "exact real parallel Hom coordinate");
                for (int i = 0; i < x.length; i++) x[i] = x[i].add(kernel.get(j)[i].multiply(coordinates[j]));
            }
            List<RationalComplex[][]> maps = reconstruct(x);
            verify(maps);
            return maps;
        }
        public boolean isIsometry(Rational[] coordinates) {
            var maps = map(coordinates);
            for (int v = 0; v < maps.size(); v++) {
                var x = maps.get(v);
                if (!Qi.equal(Qi.mul(Qi.adjoint(x),Qi.mul(parents.to.parents.equipment.metric(v),x)),
                        parents.variance(parents.from.parents.equipment.metric(v)))) return false;
            }
            return true;
        }
        private List<RationalComplex[][]> reconstruct(Rational[] x) {
            var root = new RationalComplex[parents.from.components][][];
            for (int c = 0; c < root.length; c++) root[c] = Qi.unflattenRealified(Arrays.copyOfRange(x,c*width,(c+1)*width),m,n);
            var maps = new ArrayList<RationalComplex[][]>();
            for (int v = 0; v < component.length; v++) maps.add(Qi.mul(changeTo[v],Qi.mul(root[component[v]],inverseFrom[v])));
            return List.copyOf(maps);
        }
        private void verify(List<RationalComplex[][]> maps) {
            var p = parents;
            var edges = p.from.parents.equipment.source.parent.parents.source.parent.edges;
            for (int i = 0; i < edges.size(); i++) {
                var e = edges.get(i);
                need(Qi.equal(Qi.mul(p.to.parents.link(i),maps.get(e.target)),Qi.mul(maps.get(e.source),p.variance(p.from.parents.link(i)))), "actual parallel link square on every retained edge");
            }
            for (int v = 0; v < component.length; v++) {
                var x = maps.get(v);
                need(Qi.equal(Qi.mul(x,p.variance(p.from.parents.equipment.real(v))),Qi.mul(p.to.parents.equipment.real(v),Qi.conj(x))), "actual equipped J square");
                need(Qi.equal(Qi.mul(x,p.variance(p.from.parents.gamma(v))),Qi.mul(p.to.parents.gamma(v),x)), "actual equipped grading square");
            }
        }
    }
    private static void putColumn(Rational[][] eq, int at, int j, RationalComplex[][] a) {
        var v = Qi.flattenRealified(a);
        for (int i = 0; i < v.length; i++) eq[at+i][j] = v[i];
    }
    public static Result construct(Request q) {
        need(q != null && q.valid(), "actual two-connection parallel Hom input");
        return new Result(q);
    }
}
