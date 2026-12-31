package mathematics.topology;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import mathematics.core.MathFailure;
import mathematics.linear.ExactMatrices;
import mathematics.numbers.Rational;

/** Local-coefficient adapter to the existing graph equivariant-index calculation. */
public final class IndexLocalCoefficients {
    private IndexLocalCoefficients() {}
    private static void need(boolean b, String reason) { if (!b) throw MathFailure.invalid(reason); }

    public static final class Request implements Serializable {
        private static final long serialVersionUID = 1L;
        public final IndexProblem geometry;
        public final int rank;
        private final Rational[][][] transport, metric;
        private final Rational[][][][] vertexLift;
        /** Edge transport tail to head. vertexLift[g][v] maps the fibre at v to that at g v. */
        public Request(IndexProblem geometry, Rational[][][] transport, Rational[][][][] vertexLift) {
            this(geometry, transport, vertexLift, null);
        }
        /** metric[v] is the supplied positive symmetric pairing at v; null denotes Euclidean. */
        public Request(IndexProblem geometry, Rational[][][] transport, Rational[][][][] vertexLift, Rational[][][] metric) {
            this.geometry = geometry;
            need(valid(), "actual certified graph/cochain action and equivariance required");
            var p = geometry;
            need(p.vertices > 0 && transport != null && transport.length == p.edgeCount()
                    && vertexLift != null && vertexLift.length == p.group.order, "one transport per edge and one lift factor per group element and vertex");
            need(vertexLift[0] != null && vertexLift[0].length == p.vertices && vertexLift[0][0] != null
                    && vertexLift[0][0].length > 0, "positive supplied fibre rank");
            rank = vertexLift[0][0].length;
            this.transport = new Rational[transport.length][][];
            this.vertexLift = new Rational[p.group.order][p.vertices][][];
            this.metric = new Rational[p.vertices][][];
            need(metric == null || metric.length == p.vertices, "one actual metric per vertex");
            for (int v = 0; v < p.vertices; v++) {
                this.metric[v] = metric == null ? eye(rank) : copySquare(metric[v], rank);
                need(ExactMatrices.positiveDefinite(this.metric[v]), "actual positive symmetric fibre metric");
            }
            for (int e = 0; e < transport.length; e++) {
                int[] edge = p.edges.get(e);
                this.transport[e] = copySquare(transport[e], rank);
                isometry(this.transport[e], this.metric[edge[0]], this.metric[edge[1]]);
            }
            for (int g = 0; g < p.group.order; g++) {
                need(vertexLift[g] != null && vertexLift[g].length == p.vertices, "actual lift at every vertex");
                var perm = p.group.permutation(g);
                for (int v = 0; v < p.vertices; v++) {
                    this.vertexLift[g][v] = copySquare(vertexLift[g][v], rank);
                    isometry(this.vertexLift[g][v], this.metric[v], this.metric[perm[v]]);
                }
            }
        }
        public boolean valid() {
            return IndexProblem.isValid(geometry) && geometry.group != null && geometry.actionOnGeometry
                    && geometry.liftCertified && geometry.operatorEquivariant;
        }
    }

    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Request parents;
        public final int evenKernel, oddKernel, ordinaryIndex;
        public final String scope = "SUPPLIED_POSITIVE_METRIC_LOCAL_COEFFICIENTS_ON_CERTIFIED_GRAPH_ACTION; no native family selection or fold geometry";
        private final Rational[] characters, cellularCharacters;
        private Result(Request q) {
            parents = q;
            var p = q.geometry;
            int r = q.rank, gOrder = p.group.order, n = Math.multiplyExact(p.vertices, r), m = Math.multiplyExact(p.edgeCount(), r);
            var id = eye(r);
            var d = ExactMatrices.zero(m, n);
            var edgeMetric = ExactMatrices.zero(m, m);
            for (int e = 0; e < p.edgeCount(); e++) {
                int[] edge = p.edges.get(e);
                addBlock(d, e*r, edge[1]*r, id, 1);
                addBlock(d, e*r, edge[0]*r, q.transport[e], -1);
                addBlock(edgeMetric,e*r,e*r,q.metric[edge[1]],1);
            }
            List<Rational[]> k0 = m == 0 ? basis(n) : ExactMatrices.nullspace(d, n);
            List<Rational[]> k1 = m == 0 ? List.of() : ExactMatrices.nullspace(ExactMatrices.mul(ExactMatrices.tr(d), edgeMetric), m);
            evenKernel = k0.size(); oddKernel = k1.size(); ordinaryIndex = evenKernel - oddKernel;
            var perm = new int[gOrder][];
            var eLift = new Rational[gOrder][p.edgeCount()][][];
            for (int g = 0; g < gOrder; g++) {
                perm[g] = p.group.permutation(g);
                for (int e = 0; e < p.edgeCount(); e++) {
                    int f = p.edgeAction.get(g)[e], sign = p.edgeSign.get(g)[e];
                    int[] edge = p.edges.get(e);
                    var u = q.vertexLift[g][edge[0]];
                    var v = q.vertexLift[g][edge[1]];
                    var l = q.transport[e];
                    var lf = q.transport[f];
                    if (sign == 1) {
                        need(ExactMatrices.eq(ExactMatrices.mul(lf, u), ExactMatrices.mul(v, l)), "local coefficients covary on the actual oriented edge");
                        eLift[g][e] = v;
                    } else {
                        var le = ExactMatrices.mul(lf, v);
                        need(sign == -1 && ExactMatrices.eq(ExactMatrices.mul(le, l), u), "local coefficients covary on the actual reversed edge");
                        var neg = ExactMatrices.zero(r, r);
                        addBlock(neg, 0, 0, le, -1);
                        eLift[g][e] = neg;
                    }
                }
            }
            int identity = p.group.identity;
            for (var u : q.vertexLift[identity]) need(ExactMatrices.eq(u, id), "fibre action identity");
            for (int g = 0; g < gOrder; g++) for (int h = 0; h < gOrder; h++) {
                int gh = p.group.mul(g,h);
                for (int v = 0; v < p.vertices; v++) need(ExactMatrices.eq(ExactMatrices.mul(q.vertexLift[g][perm[h][v]], q.vertexLift[h][v]), q.vertexLift[gh][v]), "ordered vertex coefficient lift action");
                for (int e = 0; e < p.edgeCount(); e++) {
                    int f = p.edgeAction.get(h)[e];
                    need(p.edgeAction.get(g)[f] == p.edgeAction.get(gh)[e]
                            && ExactMatrices.eq(ExactMatrices.mul(eLift[g][f], eLift[h][e]), eLift[gh][e]), "ordered edge coefficient lift action");
                }
            }
            characters = new Rational[gOrder]; cellularCharacters = new Rational[gOrder];
            for (int g = 0; g < gOrder; g++) {
                var u = ExactMatrices.zero(n, n);
                var w = ExactMatrices.zero(m, m);
                Rational fixed = Rational.ZERO;
                for (int v = 0; v < p.vertices; v++) {
                    addBlock(u, perm[g][v]*r, v*r, q.vertexLift[g][v], 1);
                    if (perm[g][v] == v) fixed = fixed.add(trace(q.vertexLift[g][v]));
                }
                for (int e = 0; e < p.edgeCount(); e++) {
                    int f = p.edgeAction.get(g)[e];
                    addBlock(w, f*r, e*r, eLift[g][e], 1);
                    if (e == f) fixed = fixed.subtract(trace(eLift[g][e]));
                }
                if (m > 0) {
                    need(ExactMatrices.eq(ExactMatrices.mul(w, d), ExactMatrices.mul(d, u)), "actual coefficient coboundary equivariance");
                    isometry(w, edgeMetric, edgeMetric);
                }
                var chi = EquivariantIndexTheory.traceOn(u, k0).subtract(EquivariantIndexTheory.traceOn(w, k1));
                need(chi.equals(fixed), "exact Lefschetz comparison on the actual coefficient lift");
                characters[g] = chi; cellularCharacters[g] = fixed;
            }
            need(characters[identity].equals(Rational.of((long) n-m)), "local coefficient Euler identity");
        }
        public boolean valid() { return parents.valid(); }
        public Rational[] characters() { return characters.clone(); }
        public Rational[] cellularCharacters() { return cellularCharacters.clone(); }
    }

    private static Rational[][] copySquare(Rational[][] a, int r) {
        need(a != null && a.length == r, "actual coefficient matrix dimension");
        for (var row : a) {
            need(row != null && row.length == r, "square coefficient action");
            for (var x : row) need(x != null, "exact coefficient scalar");
        }
        return ExactMatrices.copy(a);
    }
    private static void isometry(Rational[][] a, Rational[][] from, Rational[][] to) {
        need(ExactMatrices.eq(ExactMatrices.mul(ExactMatrices.tr(a), ExactMatrices.mul(to, a)), from), "local coefficient map must be isometric in the actual endpoint metrics");
    }
    private static Rational[][] eye(int n) {
        var id = ExactMatrices.zero(n, n);
        for (int i = 0; i < n; i++) id[i][i] = Rational.ONE;
        return id;
    }
    private static List<Rational[]> basis(int n) { return new ArrayList<>(List.of(eye(n))); }
    private static Rational trace(Rational[][] m) {
        Rational sum = Rational.ZERO;
        for (int i = 0; i < m.length; i++) sum = sum.add(m[i][i]);
        return sum;
    }
    private static void addBlock(Rational[][] a, int r, int s, Rational[][] b, int sign) {
        for (int i = 0; i < b.length; i++) for (int j = 0; j < b[i].length; j++) {
            var x = b[i][j];
            a[r+i][s+j] = sign == 1 ? a[r+i][s+j].add(x) : a[r+i][s+j].subtract(x);
        }
    }
    public static Result construct(Request q) {
        need(q != null && q.valid(), "actual certified graph with supplied local coefficients");
        return new Result(q);
    }
}
