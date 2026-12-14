package algebra.concrete;

/**
 * Session 57 (T1361-T1390, P1 CDT-DA/O derivation campaign: native scalar field, compact commutant, isotype Hom spaces, weak orbit theorem, Higgs gauge
 * orbit, hypercharge/anomaly plane and the extended dependency graph) registrations of the CCDR finite-path operations: same algebra instance, same
 * "CCDRFinitePath." prefix, registered from the {@link CCDRFinitePathAlgebra} constructor.
 */
final class CCDRFinitePathSession57Operations {
    private CCDRFinitePathSession57Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("native-scalar-field-theorem",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session57P1Derivation.nativeScalarFieldTheorem57(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("compact-commutant-decomposition",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session57P1Derivation.compactCommutantDecomposition57(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("isotype-hom-classification",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session57P1Derivation.isotypeHomClassification57(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("weak-orbit-theorem",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session57P1Derivation.weakOrbitTheorem57(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [face, alpha, p, q]")));
        a.unary("higgs-gauge-orbit",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session57P1Derivation.higgsGaugeOrbit57(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("hypercharge-anomaly-plane",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session57P1Derivation.hyperchargeAnomalyPlane57(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("p1-derivation-graph-57",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session57P1Derivation.p1DerivationGraph57(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
    }
}
