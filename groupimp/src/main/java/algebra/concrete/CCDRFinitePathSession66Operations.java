package algebra.concrete;

/**
 * Session 66 (T1821-T2120: extended action rank, Schlaefli-exact Regge derivative, local layer orbits, non-stacked topology certificates, exact transfer inertia
 * and reflection positivity, slice curvature sign, simplex metrics / refinement obstruction, Kaehler-Dirac tastes, CCDR-RVM-KK radion, lens-space Dirac spectra,
 * monopole family index, doubled real structure, P2 sprinkling, P3 rank-one CFS action, Two-Tier operator algebras, crystallographic triality, anomaly ledger and
 * six-path graph) registrations of the CCDR finite-path operations: same algebra instance, same "CCDRFinitePath." prefix, registered from the
 * {@link CCDRFinitePathAlgebra} constructor.
 */
final class CCDRFinitePathSession66Operations {
    private CCDRFinitePathSession66Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("action-rank-extended-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.actionRankExtended66(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [m]")));
        a.unary("regge-schlaefli-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.reggeSchlaefli66(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [alpha]")));
        a.unary("layer-orbits-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.layerOrbits66(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [region]")));
        a.unary("nonstacked-topology-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.nonstackedTopology66(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [T, m]")));
        a.unary("transfer-inertia-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.transferInertia66(CCDRFinitePathAlgebra.s45Array(v,5,"Supply [y, z, u, m, kind]")));
        a.unary("slice-curvature-sign-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.sliceCurvatureSign66(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [m]")));
        a.unary("simplex-metric-refinement-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.simplexMetricRefinement66(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [alpha]")));
        a.unary("kahler-dirac-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.kahlerDirac66(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [T, m, alpha]")));
        a.unary("ccdr-rvm-kk-radion-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.ccdrRvmKkRadion66(CCDRFinitePathAlgebra.s45Array(v,7,"Supply [n, Lambda, k, g, f, chi, c]")));
        a.unary("lens-dirac-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.lensDirac66(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [p, q, eps]")));
        a.unary("monopole-family-index-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.monopoleFamilyIndex66(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [g, N]")));
        a.unary("doubled-species-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.doubledSpecies66(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [alpha]")));
        a.unary("cst-sprinkling-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.cstSprinkling66(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [N, kappa, S]")));
        a.unary("cfs-rank-one-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.cfsRankOne66(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [N]")));
        a.unary("two-tier-operator-algebra-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.twoTierOperatorAlgebra66(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [k]")));
        a.unary("crystal-triality-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.crystalTriality66(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [n]")));
        a.unary("anomaly-ledger-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.anomalyLedger66(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [alpha]")));
        a.unary("six-path-graph-66",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session66Derivation.sixPathGraph66(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
    }
}
