package algebra.concrete;

/**
 * Session 71 (T3131-T3300) registrations on the existing CCDRFinitePath algebra (same instance, same "CCDRFinitePath." prefix): the exact u*(6), u*(7)
 * certificates (P1), the section-0.9 orbit checker, the P7/P8/P9 selector orbit, connection and CFS isotropy certificates, and the Java typed graph with the
 * STRUCT tier (S1-S11), its gate evaluator and extension register v6. Rows begin with the certified task number (graph rows as documented).
 */
final class CCDRFinitePathSession71Operations {
    private CCDRFinitePathSession71Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("mtwo-certificate-71",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session71P1.mtwoCertificate71(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [m, c]")));
        a.unary("orbit-checker-71",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.jordan.Session71CausalOrbits::orbitChecker);
        a.unary("selector-orbits-71",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.jordan.Session71CausalOrbits::selectorOrbits);
        a.unary("bd-orbits-71",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.jordan.Session71CausalOrbits::bdOrbits);
        a.unary("vertex-connection-71",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.jordan.Session71CausalOrbits::vertexConnection);
        a.unary("cfs-isotropy-71",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,mathematics.jordan.Session71CausalOrbits::cfsIsotropy);
        a.unary("typed-graph-71",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session71TypedGraph.typedGraph71(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [query, mode]")));
        a.unary("struct-gate-71",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session71StructGate.structGate71(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [path, mode]")));
        a.unary("extension-register-71",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session71TypedGraph.extensionRegister71(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [mode]")));
    }
}
