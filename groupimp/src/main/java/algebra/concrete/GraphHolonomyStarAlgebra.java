package algebra.concrete;

import mathematics.core.MathFailure;
import mathematics.jordan.HolonomyTransportGraph;
import mathematics.jordan.ProjectorTransportDescent;
import mathematics.linear.RationalVector;
import java.math.BigInteger;

/**
 * Session 95 / T7226-T7247: GraphHolonomyStarAlgebra. Carrier: {@link HolonomyTransportGraph}, a native transport graph of the Session 94 projector field (fibres L_x, exact Kato transports,
 * singular-edge flags). Every operation is computed by the concrete builder from the carrier and its argument (Algebra -&gt; concrete builder); results are typed (N, Bool, Vec(Q), Mat(Q)).
 */
public final class GraphHolonomyStarAlgebra extends ConcreteAlgebra<HolonomyTransportGraph> {
    public GraphHolonomyStarAlgebra(ConcreteMathematics m) {
        super(carrier("GraphHolonomyStar(K)",HolonomyTransportGraph.class,"A native finite transport graph of the Session 94 projector field: fibres L_x in C^10, exact Kato transports over the splitting field K, singular-edge flags; path groupoid, holonomy *-algebras, certified Wedderburn data, Rule 128 invariant planes and Kato Dirichlet energy (graph-scoped, Rule 120)",HolonomyTransportGraph::valid),m.unit);
        unary("complex",m.naturals.algebra(),algebra(),true,HolonomyTransportGraph::ofComplex);
        unary("index",algebra(),m.naturals.algebra(),false,g->BigInteger.valueOf(g.complex));
        unary("vertices",algebra(),m.naturals.algebra(),false,HolonomyTransportGraph::vertices);
        unary("edges",algebra(),m.naturals.algebra(),false,HolonomyTransportGraph::edges);
        unary("singular-edges",algebra(),m.naturals.algebra(),false,HolonomyTransportGraph::singularEdges);
        unary("triangles",algebra(),m.naturals.algebra(),false,HolonomyTransportGraph::triangles);
        binary("fibre-dimension",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,HolonomyTransportGraph::fibreDimension);
        unary("path-groupoid",algebra(),m.naturals.algebra(),false,HolonomyTransportGraph::components);
        binary("components",algebra(),m.naturals.algebra(),m.finiteVectors.algebra(),true,HolonomyTransportGraph::component);
        binary("path-transport",algebra(),m.finiteVectors.algebra(),m.booleans.algebra(),true,HolonomyTransportGraph::pathTransportIsometric);
        binary("path-independence",algebra(),m.finiteVectors.algebra(),m.booleans.algebra(),true,HolonomyTransportGraph::pathIndependent);
        binary("cycle-basis",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,HolonomyTransportGraph::cycleBasis);
        binary("holonomy-group-generators",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,HolonomyTransportGraph::holonomyGenerators);
        binary("generated-star-algebra",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,HolonomyTransportGraph::generatedStarAlgebra);
        binary("centre",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,HolonomyTransportGraph::centre);
        binary("commutant",algebra(),m.naturals.algebra(),m.naturals.algebra(),true,HolonomyTransportGraph::commutant);
        binary("wedderburn",algebra(),m.naturals.algebra(),m.rectangularMatrices.algebra(),true,HolonomyTransportGraph::wedderburn);
        binary("central-idempotents",algebra(),m.naturals.algebra(),m.booleans.algebra(),true,HolonomyTransportGraph::centralIdempotentsCertified);
        binary("invariant-subspaces",algebra(),m.naturals.algebra(),m.finiteVectors.algebra(),true,HolonomyTransportGraph::invariantSubspaces);
        binary("projector-lattice",algebra(),m.finiteVectors.algebra(),m.finiteVectors.algebra(),true,(g,v)->{ BigInteger[] a=pair(v,"(component, rank)"); return g.projectorLattice(a[0],a[1]); });
        binary("unitarity-check",algebra(),m.naturals.algebra(),m.booleans.algebra(),true,HolonomyTransportGraph::unitarity);
        binary("cocycle-check",algebra(),m.naturals.algebra(),m.booleans.algebra(),true,HolonomyTransportGraph::cocycle);
        binary("basepoint-conjugation",algebra(),m.finiteVectors.algebra(),m.booleans.algebra(),true,(g,v)->{ BigInteger[] a=pair(v,"(component, vertex)"); return g.basepointConjugation(a[0],a[1]); });
        binary("dirichlet-label-energy",algebra(),m.finiteVectors.algebra(),m.booleans.algebra(),true,(g,v)->{ if(v.dimension()!=3) throw MathFailure.invalid("argument (component, i, j)");
            BigInteger k=whole(v.get(0)); return g.dirichletEnergyZero(k,new RationalVector(v.get(1),v.get(2))); });
        binary("dirichlet-zero-set",algebra(),m.naturals.algebra(),m.finiteVectors.algebra(),true,HolonomyTransportGraph::dirichletZeroSet);
        CCDRFinitePathSession97Operations.Carriers s97=m.ccdrFinitePaths.session97;
        unary("q-kato-transport",algebra(),s97.qTransport,true,g->ProjectorTransportDescent.transport(g.complex));
        unary("q-descent-object",algebra(),s97.qDescent,true,g->ProjectorTransportDescent.descent(g.complex));
        law("Session 97: q-kato-transport certifies the discrete projector transport of the complex (intertwining P_y U P_x = U P_x, isometry, groupoid inverse, flat triangles, identity holonomies); Kato adiabatic transport is NOT_APPLICABLE on a finite complex.");
        law("Session 97: q-descent-object is LOCAL_DESCENT on components with a unique invariant 2-plane; no transition maps exist between components (GLUING_ABSENT); local Q is never global.");
        law("The carrier is graph-scoped (Rule 120): finite complexes of the native projector field only; no continuum connection is asserted.");
        law("Transports are Kato transports U_yx = Pi_N + lambda^(-1/2) P_y Pi_Qx, exact over the splitting field K; singular edges are excluded from the groupoid and operations on them are undefined.");
        law("path-transport(g, path) holds iff the transport is a partial isometry L_x0 -> L_xn; path-independence(g, loop) holds iff the loop holonomy is the identity on L_x0.");
        law("Wedderburn data are certified by central idempotents and matrix units; invariant-subspaces and projector-lattice follow Rule 128 from the certified (n_i, m_i).");
        law("basepoint-conjugation(g, (k, v)) re-roots component k at v and holds iff dim A*, dim A', dim Z, the certified types and the Rule 128 class are unchanged.");
    }
    static BigInteger whole(mathematics.numbers.Rational q) { if(!q.denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("integer entries expected"); return q.numerator(); }
    static BigInteger[] pair(RationalVector v,String what) { if(v.dimension()!=2) throw MathFailure.invalid("argument "+what); return new BigInteger[]{whole(v.get(0)),whole(v.get(1))}; }
}
