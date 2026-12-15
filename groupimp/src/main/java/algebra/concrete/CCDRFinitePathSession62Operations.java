package algebra.concrete;

/**
 * Session 62 (T1551-T1600: electromagnetic closure of the root class and central realisation of L, rational complex structures of the partial algebras,
 * Majorana criterion and B-L order parameter, KO6 selection from the chiral Pfaffian form, spectral Higgs vacuum, native gauge normalisation and one-loop
 * B-test, global group and anomaly traces, family-universal flux, one-loop root modulus, flux/radion dimension scan, alpha domain, complex indefinite CFS
 * sphere minimiser, finite-window reduction, Session 62 dependency graph) registrations of the CCDR finite-path operations: same algebra instance, same
 * "CCDRFinitePath." prefix, registered from the {@link CCDRFinitePathAlgebra} constructor.
 */
final class CCDRFinitePathSession62Operations {
    private CCDRFinitePathSession62Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("root-em-closure-62",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session62Derivation.rootEmClosure62(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("rational-complex-partial-62",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session62Derivation.rationalComplexPartial62(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("majorana-order-parameter-62",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session62Derivation.majoranaOrderParameter62(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("ko-pfaffian-62",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session62Derivation.koPfaffian62(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("higgs-spectral-vacuum-62",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session62Derivation.higgsSpectralVacuum62(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("gauge-normalization-62",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session62Derivation.gaugeNormalization62(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("global-group-62",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session62Derivation.globalGroup62(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("family-flux-62",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session62Derivation.familyFlux62(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("root-modulus-loop-62",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session62Derivation.rootModulusLoop62(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("flux-dimension-62",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session62Derivation.fluxDimension62(CCDRFinitePathAlgebra.s45Array(v,0,"Supply []")));
        a.unary("alpha-domain-62",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session62Derivation.alphaDomain62(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [H]")));
        a.unary("cfs-sphere-minimizer-62",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session62Derivation.cfsSphereMinimizer62(CCDRFinitePathAlgebra.s45Array(v,0,"Supply []")));
        a.unary("window-reduction-62",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session62Derivation.windowReduction62(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [k]")));
        a.unary("p1-derivation-graph-62",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session62Derivation.p1DerivationGraph62(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
    }
}
