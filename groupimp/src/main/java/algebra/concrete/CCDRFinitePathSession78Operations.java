package algebra.concrete;

/**
 * Session 78 (T4321-T4490, structural mode AD-13, close-out of S74-S78) registrations on the existing CCDRFinitePath algebra (same instance, same "CCDRFinitePath." prefix).
 * Blocks A/B: line constancy (PR-LINE-2), line stabiliser conventions, octonionic unit (PR-OCT-1), maximal isotropy / fold (PR-MAXISO-1, PR-FOLD-1).
 * Block C: Whitney transport (PR-WPT-1). Block D: selector normal carrier (PR-NM-1, AD-14). Blocks E/F: fermionic MAP (PR-KD-1), family routes (PR-FAM-78).
 * Block H: typed graph v13 and STRUCT78 gate.
 * Rows begin with the certified task number.
 */
final class CCDRFinitePathSession78Operations {
    private CCDRFinitePathSession78Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("line-constancy-78",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session78Reduction.lineConstancy78(v));
        a.unary("line-stabiliser-78",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session78Reduction.lineStabiliser78(v));
        a.unary("octonion-unit-78",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session78Reduction.octonionUnit78(v));
        a.unary("maxiso-fold-78",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session78Reduction.maxisoFold78(v));
        a.unary("whitney-transport-78",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session78Transport.whitneyTransport78(v));
        a.unary("selector-normal-78",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session78Carrier.selectorNormal78(v));
        a.unary("fermionic-map-78",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session78Fermion.fermionicMap78(v));
        a.unary("family-routes-78",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session78Fermion.familyRoutes78(v));
        a.unary("typed-graph-78",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session78TypedGraph.typedGraph78(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [query, mode]")));
        a.unary("struct-gate-78",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session78StructGate.structGate78(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [path, mode]")));
    }
}
