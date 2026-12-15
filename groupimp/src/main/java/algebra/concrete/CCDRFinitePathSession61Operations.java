package algebra.concrete;

/**
 * Session 61 (T1501-T1550: unit-normal class on the admissible CDT domain, root modulus / spectral flatness / U(1)_em obstruction, rational descent of the
 * chiral bimodule, Majorana-selected hypercharge rays, electroweak vacuum, B-L flux index, incidence-algebra target degree, CFS orbit selection, Session 61
 * dependency graph) registrations of the CCDR finite-path operations: same algebra instance, same "CCDRFinitePath." prefix, registered from the
 * {@link CCDRFinitePathAlgebra} constructor.
 */
final class CCDRFinitePathSession61Operations {
    private CCDRFinitePathSession61Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("unit-normal-domain-61",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session61P1Derivation.unitNormalDomain61(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [alpha]")));
        a.unary("root-moduli-61",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session61P1Derivation.rootModuli61(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("chiral-descent-61",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session61P1Derivation.chiralDescent61(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("majorana-hypercharge-61",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session61P1Derivation.majoranaHypercharge61(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("electroweak-vacuum-61",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session61P1Derivation.electroweakVacuum61(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("flux-index-61",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session61P1Derivation.fluxIndex61(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [face, alpha, A kappa]")));
        a.unary("incidence-target-degree-61",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session61P1Derivation.incidenceTargetDegree61(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [r, face, alpha]")));
        a.unary("cfs-orbit-selection-61",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session61P1Derivation.cfsOrbitSelection61(CCDRFinitePathAlgebra.s45Array(v,0,"Supply []")));
        a.unary("p1-derivation-graph-61",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session61P1Derivation.p1DerivationGraph61(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
    }
}
