package algebra.concrete;

/**
 * Session 53 (T1241-T1270) registrations of the CCDR finite-path operations (P1 CDT-DA/O derivation campaign): same algebra instance,
 * same "CCDRFinitePath." prefix, registered from the {@link CCDRFinitePathAlgebra} constructor (companion class because of the JVM 64 KB lambda-deserialisation limit).
 */
final class CCDRFinitePathSession53Operations {
    private CCDRFinitePathSession53Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("native-graded-carrier",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.numbers.DixonMinimalLeftIdeal.nativeGradedCarrier(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [0]")));
        a.unary("joint-commutant-intersection",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.numbers.DAOIntrinsicChargeSpace.jointCommutantCertificate(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [index]")));
        a.unary("bridge-arithmetic-classification",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.bridgeArithmeticClassification(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [causal type k, alpha]")));
        a.unary("diagonal-weak-graph",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.diagonalWeakGraph(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face index, alpha]")));
        a.unary("native-weak-covariance",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.nativeWeakCovariance(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face index, alpha]")));
        a.unary("p1-chiral-spectrum-tensors",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.chiralSpectrumTensors(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [face index, alpha, p, q]")));
        a.unary("hypercharge-ray-selector",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.hyperchargeRaySelector(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face index, alpha]")));
        a.unary("orientation-eta-invariant",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.orientationEtaInvariant(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [theta, face index, alpha]")));
        a.unary("recursive-kk-dirac",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpinorCompactification.recursiveKKDirac(CCDRFinitePathAlgebra.s45Array(v,41,"Supply [k1, k2, eps1, eps2, C, m1 (6), m2 (6), A1 (6), A2 (6), B1 (6), B2 (6)]")));
        a.unary("radion-potential-classification",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.radionPotentialClassification(CCDRFinitePathAlgebra.s45Array(v,5,"Supply [face, alpha, d, Lambda, kappa]")));
        a.unary("fibre-freezing-condition",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.fibreFreezingCondition(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [n, kappa, Lambda, rho_C]")));
        a.unary("cascade-entropy-release",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.cascadeEntropyRelease(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [chi, Lambda, L_1, ..., L_k]")));
        a.unary("centroid-unit-holonomy",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.centroidUnitHolonomy(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face index, alpha]")));
        a.unary("equivariant-family-index",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.crystallography.IntegralLatticeGroups.equivariantFamilyIndex(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [n, m, M]")));
        a.unary("p1-flavour-structure",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.p1FlavourStructure(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face index, alpha]")));
        a.unary("cdt2d-slice-ensemble",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.cdt2dSliceEnsemble(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [delta, L]")));
        a.unary("causal-torus-continuum",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.causalTorusContinuum(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [N, T, seeds]")));
        a.unary("p1-bv-antifield-nonabelian",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.p1BVAntifieldNonAbelian(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [face, alpha, p, q]")));
        a.unary("p1-higgs-spectral-potential",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.p1HiggsSpectralPotential(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [face, alpha, f2, f0]")));
        a.unary("p1-gauge-coupling-flow",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.p1GaugeCouplingFlow(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("p1-derivation-graph-53",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.p1DerivationGraph53(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
    }
}
