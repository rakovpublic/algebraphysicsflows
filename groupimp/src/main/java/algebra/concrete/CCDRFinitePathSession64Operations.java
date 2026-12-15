package algebra.concrete;

/**
 * Session 64 (T1679-T1744: native CDT dynamics - spectral-dimension re-audit, bistellar slice catalogue and superselection, layered variable-slice
 * configurations and Regge data, slice-class transfer matrix and measures, finite-volume phase diagnostics, temporal order, separate dimensional observables,
 * local asynchronous reduction law, RVM / chi_D / radion coupling, holonomy-invariant species projector, metric control of refinements and Wick ambiguity,
 * full first-order Majorana vacuum, six-path ledger and the Session 64 dependency graph) registrations of the CCDR finite-path operations: same algebra
 * instance, same "CCDRFinitePath." prefix, registered from the {@link CCDRFinitePathAlgebra} constructor.
 */
final class CCDRFinitePathSession64Operations {
    private CCDRFinitePathSession64Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("spectral-audit-64",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session64Derivation.spectralAudit64(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [L]")));
        a.unary("slice-catalogue-64",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session64Derivation.sliceCatalogue64(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [d, nmax]")));
        a.unary("layered-ensemble-64",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session64Derivation.layeredEnsemble64(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [T, m, alpha]")));
        a.unary("transfer-matrix-64",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session64Derivation.transferMatrix64(CCDRFinitePathAlgebra.s45Array(v,5,"Supply [y, z, u, m, meas]")));
        a.unary("phase-diagnostics-64",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session64Derivation.phaseDiagnostics64(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [z, u, m, meas]")));
        a.unary("temporal-order-64",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session64Derivation.temporalOrder64(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [y, z, u, m]")));
        a.unary("dimension-observables-64",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session64Derivation.dimensionObservables64(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [L]")));
        a.unary("reduction-law-64",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session64Derivation.reductionLaw64(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [Dp, L]")));
        a.unary("rvm-chi-radion-64",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session64Derivation.rvmChiRadion64(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [D, nInt]")));
        a.unary("species-projector-64",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session64Derivation.speciesProjector64(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [alpha]")));
        a.unary("refinement-control-64",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session64Derivation.refinementControl64(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [alpha]")));
        a.unary("matter-vacuum-64",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session64Derivation.matterVacuum64(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("six-path-64",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session64Derivation.sixPath64(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [r]")));
        a.unary("p1-derivation-graph-64",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session64Derivation.p1DerivationGraph64(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
    }
}
