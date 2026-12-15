package algebra.concrete;

/**
 * Session 59 (T1421-T1450, P1 CDT-DA/O derivation attack: derived colour identification over L, semilinear real structures, native square root,
 * hypercharge automorphism, B-L, Higgs fluctuations, compactified chirality, order three, all-degree BV, six independent paths, dependency graph)
 * registrations of the CCDR finite-path operations: same algebra instance, same "CCDRFinitePath." prefix, registered from the {@link CCDRFinitePathAlgebra} constructor.
 */
final class CCDRFinitePathSession59Operations {
    private CCDRFinitePathSession59Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("colour-identification-59",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session59P1Derivation.colourIdentification59(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("semilinear-real-structure-59",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session59P1Derivation.semilinearRealStructure59(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("native-square-root-59",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session59P1Derivation.nativeSquareRoot59(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("hypercharge-automorphism-59",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session59P1Derivation.hyperchargeAutomorphism59(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("majorana-selection-59",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session59P1Derivation.majoranaSelection59(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("higgs-fluctuation-59",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session59P1Derivation.higgsFluctuation59(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("compactified-chirality-59",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session59P1Derivation.compactifiedChirality59(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [n, q, kmax]")));
        a.unary("native-order-three-59",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session59P1Derivation.nativeOrderThree59(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("bv-all-degree-59",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session59P1Derivation.bvAllDegree59(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [face, alpha, subalgebra]")));
        a.unary("independent-paths-59",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session59P1Derivation.independentPaths59(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("p1-derivation-graph-59",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session59P1Derivation.p1DerivationGraph59(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
    }
}
