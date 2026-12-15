package algebra.concrete;

/**
 * Session 67 Part 1 (T2121-T2250, T2291-T2330: congruence-reduced M1 thresholds and unboundedness, comparator measures, all-layer M1 with flips, reflection /
 * transfer data, product-triple checks, species polarisation, typed six-path graph and extension register) registrations of the CCDR finite-path operations:
 * same algebra instance, same "CCDRFinitePath." prefix, registered from the {@link CCDRFinitePathAlgebra} constructor.
 */
final class CCDRFinitePathSession67Operations {
    private CCDRFinitePathSession67Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("m1-threshold-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Derivation.m1Threshold67(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [m]")));
        a.unary("measure-comparison-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Derivation.measureComparison67(CCDRFinitePathAlgebra.s45Array(v,5,"Supply [y, z, u, m, kind]")));
        a.unary("m1-all-layer-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Derivation.m1AllLayer67(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [m, u, flips]")));
        a.unary("reflection-transfer-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Derivation.reflectionTransfer67(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [m, u, T]")));
        a.unary("product-triple-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Derivation.productTriple67(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [face, alpha, T, m]")));
        a.unary("species-polarisation-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Derivation.speciesPolarisation67(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [alpha]")));
        a.unary("typed-graph-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67TypedGraph.typedGraph67(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [query, scenarioMask]")));
        a.unary("extension-register-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67TypedGraph.extensionRegister67(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [mode]")));
    }
}
