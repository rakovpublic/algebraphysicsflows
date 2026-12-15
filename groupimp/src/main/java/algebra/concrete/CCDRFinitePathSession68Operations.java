package algebra.concrete;

/**
 * Session 68 (T2621-T2790) registrations of the CCDR finite-path operations: Whitney forms and refinement (Block B), the positivity/entropy trajectory and the
 * scenario matrix (Blocks A/B), Higgs selection (C), family commutant (D), local gauge (E), vacuum underdetermination (F), Z2 structural theorems (G) and the
 * adoption-aware typed graph / extension register (A). Same algebra instance, same "CCDRFinitePath." prefix, registered from the {@link CCDRFinitePathAlgebra} constructor.
 */
final class CCDRFinitePathSession68Operations {
    private CCDRFinitePathSession68Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("whitney-forms-68",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session68Derivation.whitneyForms68(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [mode, ...]")));
        a.unary("refinement-68",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session68Derivation.refinement68(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [mode, ...]")));
        a.unary("trajectory-68",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session68Derivation.trajectory68(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [mode, m, ...]")));
        a.unary("scenario-matrix-68",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session68Derivation.scenarioMatrix68(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [m, T, kind, x1a]")));
        a.unary("higgs-selection-68",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session68Part2Derivation.higgsSelection68(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [face, alpha, mode]")));
        a.unary("family-commutant-68",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session68Part2Derivation.familyCommutant68(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [face, alpha, mode, ...]")));
        a.unary("local-gauge-68",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session68Part2Derivation.localGauge68(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [mode, ...]")));
        a.unary("vacuum-68",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session68Part2Derivation.vacuum68(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [mode, ...]")));
        a.unary("z2-structural-68",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session68Part2Derivation.z2Structural68(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [mode, ...]")));
        a.unary("typed-graph-68",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session68TypedGraph.typedGraph68(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [query, mode]")));
        a.unary("extension-register-68",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session68TypedGraph.extensionRegister68(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [mode]")));
    }
}
