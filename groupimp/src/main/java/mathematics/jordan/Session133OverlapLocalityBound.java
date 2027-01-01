package mathematics.jordan;

import java.io.Serializable;
import java.util.Arrays;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import static mathematics.jordan.Session107TensorLaws.need;

/** Exact graph-range certificate for a supplied finite overlap parent. The graph is
 * computed from the actual nonzero H vertex blocks. This does not establish a
 * physical continuum limit, absence of fermion doublers, or a native CCDR graph. */
public final class Session133OverlapLocalityBound {
    private Session133OverlapLocalityBound() {}

    public static final class Result implements Serializable {
        private static final long serialVersionUID = 1L;
        public final Session122OverlapSource.Result parent;
        public final int dimension, vertices, blockSize, polynomialDegree;
        public final boolean componentPreservationHolds, spectralGapPositive, signInvolutionHolds;
        public final boolean gradingIsVertexLocal, rangeBoundHolds, naiveAnticommutationNotAssumed;
        public final Rational maxAdjacentNorm, crossComponentLeakage;
        public final String scope = "EXACT_FINITE_GRAPH_RANGE_ON_CERTIFIED_SUPPLIED_OVERLAP; NOT_A_PHYSICAL_SPECIES_COUNT";
        private final int[][] graphDistances;

        private Result(Session122OverlapSource.Result o) {
            need(o != null && o.valid(), "valid certified overlap parent required");
            parent = o;
            dimension = o.dimension;
            vertices = o.action.labels;
            blockSize = o.action.coefficientDimension;
            Rational[] coefficients = o.parents.polynomial();
            int k = coefficients.length - 1;
            while (k > 0 && coefficients[k].signum() == 0) k--;
            polynomialDegree = k;
            var d = o.operator();
            var h = o.kernel();
            var g = o.parents.gamma();
            var sign = o.sign();
            signInvolutionHolds = Qi.equal(Qi.mul(sign, sign), Qi.identity(dimension));
            need(signInvolutionHolds, "sign certificate must be an exact involution");
            // Recheck the actual weighted-positive sign certificate used by the parent.
            Session122OverlapSource.requirePositive(
                    Qi.mul(o.metric(), Qi.mul(h, sign)), "positive spectral gap certificate");
            spectralGapPositive = true;

            boolean local = true;
            for (int v = 0; v < vertices; v++) {
                for (int w = 0; w < vertices; w++) {
                    if (v != w && !Qi.isZero(block(g, v, w))) local = false;
                }
            }
            gradingIsVertexLocal = local;
            need(local, "gamma must be vertex-block-diagonal for this graph-range theorem");

            boolean[][] edge = new boolean[vertices][vertices];
            for (int v = 0; v < vertices; v++) for (int w = v + 1; w < vertices; w++) {
                edge[v][w] = edge[w][v] = !Qi.isZero(block(h, v, w)) || !Qi.isZero(block(h, w, v));
            }
            graphDistances = new int[vertices][vertices];
            for (int v = 0; v < vertices; v++) {
                Arrays.fill(graphDistances[v], -1);
                graphDistances[v][v] = 0;
                int[] queue = new int[vertices];
                int head = 0, tail = 0;
                queue[tail++] = v;
                while (head < tail) {
                    int x = queue[head++];
                    for (int y = 0; y < vertices; y++) {
                        if (edge[x][y] && graphDistances[v][y] < 0) {
                            graphDistances[v][y] = graphDistances[v][x] + 1;
                            queue[tail++] = y;
                        }
                    }
                }
            }
            Rational maxAdj = Rational.ZERO, cross = Rational.ZERO;
            boolean components = true, range = true;
            for (int v = 0; v < vertices; v++) for (int w = 0; w < vertices; w++) {
                var b = block(d, v, w);
                Rational norm = norm(b);
                int distance = graphDistances[v][w];
                if (distance <= 1 && distance >= 0 && norm.compareTo(maxAdj) > 0) maxAdj = norm;
                if (distance < 0 && norm.signum() != 0) {
                    cross = cross.add(norm);
                    components = false;
                }
                if ((distance < 0 || distance > polynomialDegree) && !Qi.isZero(b)) range = false;
            }
            maxAdjacentNorm = maxAdj;
            crossComponentLeakage = cross;
            componentPreservationHolds = components;
            rangeBoundHolds = range;
            need(range && components, "actual D blocks violate polynomial graph-range/component bound");
            // GW replaces strict naive anticommutation, but is NOT a no-doubling theorem.
            naiveAnticommutationNotAssumed = Qi.equal(
                    Qi.add(Qi.mul(g, d), Qi.mul(d, g)),
                    Qi.scale(Qi.mul(d, Qi.mul(g, d)), o.parents.spacing));
            need(naiveAnticommutationNotAssumed, "certified GW relation required");
        }

        private RationalComplex[][] block(RationalComplex[][] matrix, int v, int w) {
            return Session122OverlapSource.block(matrix, v * blockSize, blockSize, w * blockSize, blockSize);
        }

        private static Rational norm(RationalComplex[][] b) {
            Rational value = Rational.ZERO;
            for (var row : b) for (var x : row) {
                value = value.add(x.real.signum() < 0 ? x.real.negate() : x.real);
                value = value.add(x.imaginary.signum() < 0 ? x.imaginary.negate() : x.imaginary);
            }
            return value;
        }

        /** -1 means the vertices lie in different H-support components. */
        public int graphDistance(int v, int w) {
            need(v >= 0 && v < vertices && w >= 0 && w < vertices, "actual vertex indices required");
            return graphDistances[v][w];
        }
        public boolean valid() { return parent != null && parent.valid(); }
    }

    public static Result construct(Session122OverlapSource.Result o) { return new Result(o); }
}
