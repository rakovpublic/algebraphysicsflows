package algebra.concrete;

/**
 * Session 65 (T1745-T1820: native action and measure identifiability, exact Regge family, exact local move layers, non-stacked causal ensemble,
 * extended transfer matrix, refinement / metric audit, radion stability criterion, global species obstruction, P1 derivation graph and six-path ledger)
 * registrations of the CCDR finite-path operations: same algebra instance, same "CCDRFinitePath." prefix, registered from the
 * {@link CCDRFinitePathAlgebra} constructor.
 */
final class CCDRFinitePathSession65Operations {
    private CCDRFinitePathSession65Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("action-identifiability-65",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session65Derivation.actionIdentifiability65(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [m]")));
        a.unary("regge-exact-65",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session65Derivation.reggeExact65(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [alpha]")));
        a.unary("measure-identifiability-65",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session65Derivation.measureIdentifiability65(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [y, z, u, m]")));
        a.unary("local-move-layers-65",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session65Derivation.localMoveLayers65(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [region]")));
        a.unary("nonstacked-ensemble-65",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session65Derivation.nonstackedEnsemble65(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [T, m]")));
        a.unary("extended-transfer-65",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session65Derivation.extendedTransfer65(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [y, z, u, m]")));
        a.unary("refinement-metric-65",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session65Derivation.refinementMetric65(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [alpha]")));
        a.unary("radion-stability-65",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session65Derivation.radionStability65(CCDRFinitePathAlgebra.s45Array(v,5,"Supply [nInt, p1, p2, s1, s2]")));
        a.unary("species-global-65",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session65Derivation.speciesGlobal65(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [alpha]")));
        a.unary("p1-derivation-graph-65",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session65Derivation.p1DerivationGraph65(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
    }
}
