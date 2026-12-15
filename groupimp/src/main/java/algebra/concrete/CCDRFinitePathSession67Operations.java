package algebra.concrete;

/**
 * Session 67 Part 1 (T2121-T2250, T2291-T2330: congruence-reduced M1 thresholds and unboundedness, comparator measures, all-layer M1 with flips, reflection /
 * transfer data, product-triple checks, species polarisation, typed six-path graph and extension register) and Part 2 (Blocks D, F, G, H, K: CDT action map and
 * finite branch, Majorana sigma on the product triple, family flux and lattice index, radion classification, extension independence) and Part 3 (Blocks I, J, L, M, N:
 * Higgs/Yukawa on the product triple, FEM refinement, causal-set order data, CFS spin dimension 2 / octonionic fibre / P6 fold, Two-Tier modules) registrations of the CCDR finite-path operations:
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
        a.unary("higgs-product-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Part3Derivation.higgsProduct67(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("fem-refinement-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Part3Derivation.femRefinement67(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [geom, size]")));
        a.unary("cst-order-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Part3Derivation.cstOrder67(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [mode, N, d, S]")));
        a.unary("cfs-spin2-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Part3Derivation.cfsSpin267(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [mode, N]")));
        a.unary("two-tier-module-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Part3Derivation.twoTierModule67(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [r]")));
        a.unary("typed-graph-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67TypedGraph.typedGraph67(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [query, scenarioMask]")));
        a.unary("extension-register-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67TypedGraph.extensionRegister67(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [mode]")));
        a.unary("cdt-action-map-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Part2Derivation.cdtActionMap67(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [kappa0, Delta, kappa4, alpha]")));
        a.unary("cdt-branch-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Part2Derivation.cdtBranch67(CCDRFinitePathAlgebra.s45Array(v,6,"Supply [y, z, u, m, T, meas]")));
        a.unary("majorana-product-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Part2Derivation.majoranaProduct67(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [face, alpha, w]")));
        a.unary("family-flux-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Part2Derivation.familyFlux67(CCDRFinitePathAlgebra.s45Array(v,5,"Supply [face, alpha, a, b, q]")));
        a.unary("lattice-twisted-index-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Part2Derivation.latticeTwistedIndex67(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [L, k]")));
        a.unary("radion-classify-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Part2Derivation.radionClassify67(CCDRFinitePathAlgebra.s45Array(v,6,"Supply [n, Lambda, B, C, F, p]")));
        a.unary("extension-independence-67",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session67Part2Derivation.extensionIndependence67(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [mode]")));
    }
}
