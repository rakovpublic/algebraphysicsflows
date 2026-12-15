package algebra.concrete;

/**
 * Session 60 (T1451-T1500: doubled real structure over the native field L, native origin of L from the CDT unit normal, root-stabiliser gauge reduction,
 * doubled order zero / first order and Majorana, Higgs-Yukawa spectral data, equal-type domain theorem, RVM-KK radion, six-path causal-to-algebra maps and
 * obstructions, Session 60 dependency graph) registrations of the CCDR finite-path operations: same algebra instance, same "CCDRFinitePath." prefix, registered
 * from the {@link CCDRFinitePathAlgebra} constructor.
 */
final class CCDRFinitePathSession60Operations {
    private CCDRFinitePathSession60Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("doubled-real-structure-60",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session60P1Derivation.doubledRealStructure60(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("doubled-order-zero-60",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session60P1Derivation.doubledOrderZero60(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("native-root-stabilizer-60",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session60P1Derivation.nativeRootStabilizer60(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("equal-type-domain-60",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session60P1Derivation.equalTypeDomain60(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [alpha, from, to]")));
        a.unary("higgs-yukawa-spectral-60",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session60P1Derivation.higgsYukawaSpectral60(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("rvm-kk-radion-60",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session60P1Derivation.rvmKKRadion60(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [n]")));
        a.unary("p1-derivation-graph-60",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session60P1Derivation.p1DerivationGraph60(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("cdt-dao-coupling-60",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session60CausalPaths.cdtDaoCoupling60(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("cfs-dao-representation-60",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session60CausalPaths.cfsDaoRepresentation60(CCDRFinitePathAlgebra.s45Array(v,0,"Supply []")));
        a.unary("cfs-two-tier-representation-60",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session60CausalPaths.cfsTwoTierRepresentation60(CCDRFinitePathAlgebra.s45Array(v,0,"Supply []")));
        a.unary("causal-incidence-obstruction-60",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session60CausalPaths.causalIncidenceObstruction60(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [r]")));
    }
}
