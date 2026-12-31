package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.topology.EquivariantIndexTheory;
import mathematics.topology.IndexProblem;
import mathematics.topology.IndexLocalCoefficients;
import algebra.imp.Algebra;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 98 / section 3.10 (T7856-T7870): EquivariantIndexAlgebra. Carrier: {@link IndexProblem} - a declared finite spectral geometry (oriented cell complex, H = C^0 + C^1, chirality,
 * exact Dirac-type operator) with an optional finite group action, its cochain lift and operator-equivariance certificate, and an optional declared boundary. Operations: Dirac index,
 * equivariant index with Lefschetz localisation at actual fixed cells and the free-action regular-representation theorem, eta / boundary correction, spectral-flow index.
 */
public final class EquivariantIndexAlgebra extends ConcreteAlgebra<IndexProblem> {
    public final Algebra<IndexLocalCoefficients.Request> localCoefficientInputs;
    public final Algebra<IndexLocalCoefficients.Result> localCoefficientIndices;
    public EquivariantIndexAlgebra(ConcreteMathematics m, EquivariantBifurcationAlgebra bifurcation) {
        super(carrier("EquivariantIndex(Q)", IndexProblem.class, "Finite spectral geometry (oriented cell complex, D = d + d^T, chirality) with optional certified finite action and declared boundary", IndexProblem::isValid), m.unit);
        CCDRFinitePathSession98Operations.Carriers c = m.ccdrFinitePaths.session98;
        unary("figure-eight-cover", m.naturals.algebra(), algebra(), true, k -> IndexProblem.figureEightCover(k.intValueExact()));
        unary("graph-geometry", m.finiteVectors.algebra(), algebra(), true, v -> { Object[] g = graph(v, 0); return IndexProblem.graph("declared graph", "DECLARED_TEST_GEOMETRY", (Integer) g[0], cast(g[1])); });
        unary("graph-with-action", m.finiteVectors.algebra(), algebra(), true, v -> { Object[] g = graph(v, 0); int p = (Integer) g[2], nv = (Integer) g[0]; int k = whole(v, p++); if (k < 1 || k > 3) throw MathFailure.invalid("1..3 generators"); List<int[]> gens = new ArrayList<>();
            for (int i = 0; i < k; i++) { int[] x = new int[nv]; for (int j = 0; j < nv; j++) x[j] = whole(v, p++); gens.add(x); } if (p != v.dimension()) throw MathFailure.invalid("argument [nv, ne, edges, k, generators]");
            return IndexProblem.withAction("declared graph with action", "DECLARED_TEST_GEOMETRY", nv, cast(g[1]), FiniteGroup.ofPermutations(nv, gens, FiniteGroup.MAX_ORDER), "DECLARED"); });
        unary("graph-with-boundary", m.finiteVectors.algebra(), algebra(), true, v -> { Object[] g = graph(v, 0); int p = (Integer) g[2]; int b = whole(v, p++); Set<Integer> B = new TreeSet<>(); for (int i = 0; i < b; i++) B.add(whole(v, p++)); if (p != v.dimension() || B.isEmpty()) throw MathFailure.invalid("argument [nv, ne, edges, nb, boundary vertices]");
            return IndexProblem.withBoundary("declared graph with boundary", "DECLARED_TEST_GEOMETRY", (Integer) g[0], cast(g[1]), B); });
        unary("dirac-index", algebra(), c.index, true, p -> EquivariantIndexTheory.diracIndex("dirac-index", p));
        unary("equivariant-index", algebra(), c.index, true, p -> EquivariantIndexTheory.equivariantIndex("equivariant-index", p));
        localCoefficientInputs=carrier("IndexLocalCoefficientInputS131",IndexLocalCoefficients.Request.class,"Actual certified graph action and explicit positive-metric coefficient links and fibre lifts",x->x!=null&&x.valid());
        localCoefficientIndices=carrier("IndexLocalCoefficientsS131",IndexLocalCoefficients.Result.class,"Actual local-coefficient kernel characters and weighted fixed-cell formula; no physical family",x->x!=null&&x.valid());
        unary("equivariant-index-local-coefficients-s131",localCoefficientInputs,localCoefficientIndices,true,IndexLocalCoefficients::construct);
        binary("eta-boundary", algebra(), m.finiteVectors.algebra(), c.index, true, (p, v) -> { int b = p.boundaryVertices().size(); if (b == 0) return EquivariantIndexTheory.etaBoundary("eta-boundary", p, null); if (v.dimension() != b * b) throw MathFailure.invalid("boundary operator " + b + " x " + b);
            Rational[][] A = new Rational[b][b]; for (int i = 0; i < b; i++) for (int j = 0; j < b; j++) A[i][j] = v.get(i * b + j); return EquivariantIndexTheory.etaBoundary("eta-boundary", p, A); });
        binary("spectral-flow-index", bifurcation.algebra(), m.finiteVectors.algebra(), c.index, true, (f, v) -> { if (v.dimension() != 2) throw MathFailure.invalid("argument [a, b]"); return EquivariantIndexTheory.spectralFlowIndex("spectral-flow-index", f, v.get(0), v.get(1)); });
        law("dirac-index: index D+ = dim ker d - dim ker d^T = V - E (combinatorial Gauss-Bonnet), exact.");
        law("equivariant-index is defined only for a certified action on the cells, its canonical cochain lift and an equivariant operator (else INDEX_ACTION_NOT_DEFINED); characters equal the Lefschetz numbers at actual fixed cells; for a free action they vanish off the identity and the virtual index is (index/|G|) x Reg, which neither forces a zero ordinary index nor removes chirality.");
        law("eta-boundary: eta = signature of the declared symmetric boundary operator, h = dim ker, correction -(eta + h)/2; without a declared boundary BOUNDARY_INDEX_NOT_DEFINED.");
        law("spectral-flow-index is the spectral flow of a bifurcation-algebra family (no index without a native family).");
            CCDRFinitePathSession99Operations.extendIndex(this, m); // Session 99 section 6.5 extension
    }
    @SuppressWarnings("unchecked") static List<int[]> cast(Object o) { return (List<int[]>) o; }
    static int whole(RationalVector v, int i) { if (i >= v.dimension()) throw MathFailure.invalid("argument too short"); Rational q = v.get(i); if (!q.denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("integer entry expected"); return q.numerator().intValueExact(); }
    /** [nv, ne, (tail, head) x ne, ...] -> {nv, edges, next position}. */
    static Object[] graph(RationalVector v, int p) { int nv = whole(v, p++), ne = whole(v, p++); if (nv < 1 || nv > 24 || ne < 0 || ne > 48) throw MathFailure.invalid("1 <= nv <= 24, 0 <= ne <= 48"); List<int[]> e = new ArrayList<>(); for (int i = 0; i < ne; i++) e.add(new int[]{whole(v, p++), whole(v, p++)}); return new Object[]{nv, e, p}; }
}
