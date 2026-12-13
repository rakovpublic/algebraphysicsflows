package algebra.concrete;

/**
 * Session 51 (T1181-T1210) registrations of the CCDR finite-path operations. They live in this companion class because the serialisable lambdas of
 * {@link CCDRFinitePathAlgebra} reached the JVM 64 KB limit of the generated lambda-deserialisation method; the operations are registered on the same
 * algebra instance (same names, same "CCDRFinitePath." prefix) from its constructor.
 */
final class CCDRFinitePathSession51Operations {
    private CCDRFinitePathSession51Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        // Session 51 (T1181-T1210): crystallography x RVM x recursive one-dimension-at-a-time compactification: slice automorphisms and equivariant refinement,
        // integral lattice / space / Pin groups, crystal equivariant indices, defect fibres, BV antifield cohomology and the independent paths P2-P6.
        a.unary("session51-audit-dependency-graph",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.session51AuditDependencyGraph(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [J, d]")));
        a.unary("one-dimensional-transition-flags",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.oneDimensionalTransitionFlags(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [D0, m, c_ij^k]")));
        a.unary("trigger-kk-invariance",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.triggerKKInvariance(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [D, G, S, A, L, k, dS_1..dS_k]")));
        a.unary("rvm-transition-variable-map",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.rvmTransitionVariableMap(CCDRFinitePathAlgebra.s45Array(v,9,"Supply [D, kappa, c0, nu, L, H, Hf, rho, w]")));
        a.unary("rvm-kk-chain-matching",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.rvmKKChainMatching(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [D, k]")));
        a.unary("op11-refit-interface",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.op11RefitInterface(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [Om0, nu0, n, (z, y) x n, C (n x n), iters]")));
        a.unary("cdt-intrinsic-scale",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.cdtIntrinsicScale(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [n, N, N0]")));
        a.unary("radion-quantum-classification",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.radionQuantumClassification(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [m, (p, c) x m]")));
        a.unary("slice-symmetry-audit",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpatialSliceSymmetry.sliceSymmetryAudit(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [which]")));
        a.unary("crystallographic-restriction",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.crystallography.IntegralLatticeGroups.crystallographicRestriction(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [r, nmax]")));
        a.unary("integral-point-group-admissibility",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.crystallography.IntegralLatticeGroups.pointGroupAdmissibility(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [r, k, A_1..A_k, Gram]")));
        a.unary("bieberbach-torsion-free",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.crystallography.IntegralLatticeGroups.bieberbachTorsionFree(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [r, k, (A, t) x k]")));
        a.unary("slice-automorphism-census",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpatialSliceSymmetry.sliceAutomorphismCensus(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [code, p, q]")));
        a.unary("refinement-equivariant-representation",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpatialSliceSymmetry.refinementEquivariantRepresentation(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [code, move]")));
        a.unary("slice-order-parameter-invariants",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpatialSliceSymmetry.sliceOrderParameterInvariants(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [code, p, q]")));
        a.unary("order-parameter-fold-coupling",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FoldTransportDynamics.orderParameterFoldCoupling(CCDRFinitePathAlgebra.s45Array(v,6,"Supply [a, b, c, q, e, code]")));
        a.unary("rvm-crystal-covariant-coupling",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.RunningVacuumDynamics.rvmCrystalCovariantCoupling(CCDRFinitePathAlgebra.s45Array(v,5,"Supply [n, a2, a3, a4, xi]")));
        a.unary("product-dirac-pythagorean",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpinorCompactification.productDiracPythagorean(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [a, b, face index, alpha]")));
        a.unary("pin-lift-classification",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.crystallography.IntegralLatticeGroups.pinLiftClassification(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [r, pin, k, masks]")));
        a.unary("crystal-equivariant-index",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.crystallography.IntegralLatticeGroups.crystalEquivariantIndex(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [r, mask, h_1..h_r]")));
        a.unary("defect-kahler-dirac-index",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.defectKahlerDiracIndex(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [type, n, m]")));
        a.unary("flag-compatible-holonomy-census",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.crystallography.IntegralLatticeGroups.flagCompatibleHolonomyCensus(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [rmax, pin]")));
        a.unary("defect-yukawa-overlap",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.defectYukawaOverlap(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [n, m, flip]")));
        a.unary("slice-spectral-geometry",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.SpatialSliceSymmetry.sliceSpectralGeometry(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [code, p, q]")));
        a.unary("discrete-fold-kk-transition",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.discreteFoldKKTransition(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [N, h, M, hb]")));
        a.unary("crystal-trigger-cascade",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationHierarchy.crystalTriggerCascade(CCDRFinitePathAlgebra.s45Array(v,5,"Supply [code, rule, D0, Dfloor, seed]")));
        a.unary("crystal-fibre-casimir",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.FibreDiracSpectrum.crystalFibreCasimir(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [D]")));
        a.unary("bv-antifield-jet-cohomology",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.bvAntifieldJetCohomology(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [n, N, w, g]")));
        a.unary("p1-integration-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.p1IntegrationCertificate(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face index, alpha]")));
        a.unary("bd-layer-coefficients",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.IndependentPathsSession49.bdLayerCoefficients(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [d]")));
        a.unary("cst-sprinkling-automorphisms",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.IndependentPathsSession49.cstSprinklingAutomorphisms(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply a permutation")));
        a.unary("two-tier-relative-grading",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.IndependentPathsSession49.twoTierRelativeGrading(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [k]")));
        a.unary("cst-incidence-patch-capacity",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.IndependentPathsSession49.cstIncidencePatchCapacity(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply a permutation")));
        a.unary("cfs-two-tier-normalised-coupling",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.representation.CFSTailAndCarrier.cfsTwoTierNormalisedCoupling(CCDRFinitePathAlgebra.s45Array(v,-1,"Supply [bobs, J, a, b, g0, N, (u+, u-, w) x N]")));
    }
}
