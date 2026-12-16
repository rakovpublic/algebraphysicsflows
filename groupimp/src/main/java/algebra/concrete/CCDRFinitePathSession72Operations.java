package algebra.concrete;

/**
 * Session 72 (T3301-T3470) registrations on the existing CCDRFinitePath algebra (same instance, same "CCDRFinitePath." prefix): the m = 8 Collatz-Wielandt
 * certificate (P1 stack), the slab spin-lift topology and Dirac-Kaehler index, the spectral-action moment signs, the Session 72 typed graph (STRUCT72 tier,
 * register v7) and its gate evaluation with native witnesses. Rows begin with the certified task number.
 */
final class CCDRFinitePathSession72Operations {
    private CCDRFinitePathSession72Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("mtwo-certificate-72",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session72P1.mtwoCertificate72(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [m, c]")));
        a.unary("spin-topology-72",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session72P1.spinTopology72(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [0]")));
        a.unary("spectral-moments-72",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session72P1.spectralMoments72(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [a, e, b]")));
        a.unary("typed-graph-72",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session72TypedGraph.typedGraph72(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [query, mode]")));
        a.unary("struct-gate-72",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session72StructGate.structGate72(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [path, mode]")));
    }
}
