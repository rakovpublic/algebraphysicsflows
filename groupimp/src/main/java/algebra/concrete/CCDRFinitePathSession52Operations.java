package algebra.concrete;

/**
 * Session 52 (T1211-T1240) registrations of the CCDR finite-path operations (P1 CDT-DA/O Standard Model convergence campaign): same algebra instance,
 * same "CCDRFinitePath." prefix, registered from the {@link CCDRFinitePathAlgebra} constructor (companion class because of the JVM 64 KB lambda-deserialisation limit).
 */
final class CCDRFinitePathSession52Operations {
    private CCDRFinitePathSession52Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("dixon-input-origin-audit",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.numbers.DixonMinimalLeftIdeal.inputOriginAudit(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [q]")));
        a.unary("colour-representation-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.numbers.RestrictedColorStabilizer.representationCertificate(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [0]")));
        a.unary("independent-colour-commutant",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.numbers.DAOCommutantDerivation.independentCommutantCertificate(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [0]")));
        a.unary("cdt-dao-module-bridge",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.moduleBridgeCertificate(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face index, alpha]")));
        a.unary("weak-factor-selection",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.weakFactorSelectionCertificate(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face index, alpha]")));
        a.unary("p1-charge-ray-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.chargeRayCertificate(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [face index, alpha, p, q]")));
        a.unary("p1-higgs-yukawa-gauge",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.higgsYukawaGaugeCertificate(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [face index, alpha, p, q]")));
        a.unary("product-dirac-kk-derivation",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpinorCompactification.productDiracKKDerivation(CCDRFinitePathAlgebra.s45Array(v,20,"Supply [k, eps, m (6), A1 (6), A2 (6)]")));
        a.unary("fold-orientation-index-tower",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpinorCompactification.foldOrientationIndexTower(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [k, N_1..N_k, s_1..s_k]")));
        a.unary("flag-holonomy-exponent",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.crystallography.IntegralLatticeGroups.flagHolonomyExponent(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [r, B]")));
        a.unary("p1-fibre-algebra-flags",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.p1FibreAlgebraFlags(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [face, alpha, k]")));
        a.unary("area-law-entropy-release",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.areaLawEntropyRelease(CCDRFinitePathAlgebra.s45Array(v,7,"Supply [D, G, A, L, rho, V, k]")));
        a.unary("evolving-fibre-dynamics",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.evolvingFibreDynamics(CCDRFinitePathAlgebra.s45Array(v,10,"Supply [n, kappa, H, H_f, dH, dH_f, rho_m, p_m, Lambda, dLambda]")));
        a.unary("slice-spectral-scaling",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.sliceSpectralScaling(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [levels]")));
        a.unary("native-casimir-radion",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.nativeCasimirRadion(CCDRFinitePathAlgebra.s45Array(v,6,"Supply [face, alpha, d, Lambda, T, W]")));
        a.unary("p1-brst-cohomology",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.p1BRSTCohomology(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [face, alpha, p, q]")));
        a.unary("p1-derivation-graph",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.p1DerivationGraph(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("p1-effective-action",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.p1EffectiveAction(CCDRFinitePathAlgebra.s45Array(v,8,"Supply [face, alpha, p, q, n, H, dH, L]")));
    }
}
