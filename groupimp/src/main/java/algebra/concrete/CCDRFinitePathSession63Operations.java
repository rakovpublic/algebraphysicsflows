package algebra.concrete;

/**
 * Session 63 (T1601-T1678: spin structures of the actual CDT complexes, native Clifford fibres and Hilbert-symbol splitting, Dirac-Kahler spin transport and
 * spinor-norm obstruction of hinge holonomies, endpoint domains of the Dirac-Kahler operator, combined spacetime/internal fibre and chirality transfer,
 * Majorana vacuum of the spectral potential (axiom A_M), Higgs invariant forms and weighted functionals, family multiplicity algebra, complete alpha conic,
 * causal configuration class and spectral dimension, native B-L threshold and the B-test, positivity/BRST hypotheses/theta structure, Session 63 dependency
 * graph) registrations of the CCDR finite-path operations: same algebra instance, same "CCDRFinitePath." prefix, registered from the
 * {@link CCDRFinitePathAlgebra} constructor.
 */
final class CCDRFinitePathSession63Operations {
    private CCDRFinitePathSession63Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("spin-structure-63",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session63Derivation.spinStructure63(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [k, L, periodic]")));
        a.unary("clifford-fibre-63",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session63Derivation.cliffordFibre63(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [alpha]")));
        a.unary("spin-transport-63",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session63Derivation.spinTransport63(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [alpha]")));
        a.unary("dirac-kahler-boundary-63",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session63Derivation.diracKahlerBoundary63(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [d, L]")));
        a.unary("combined-carrier-63",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session63Derivation.combinedCarrier63(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("majorana-vacuum-63",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session63Derivation.majoranaVacuum63(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("higgs-invariants-63",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session63Derivation.higgsInvariants63(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("family-multiplicity-63",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session63Derivation.familyMultiplicity63(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("alpha-conic-63",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session63Derivation.alphaConic63(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [H]")));
        a.unary("cdt-ensemble-63",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session63Derivation.cdtEnsemble63(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [L]")));
        a.unary("rg-threshold-63",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session63Derivation.rgThreshold63(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("hilbert-brst-63",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session63Derivation.hilbertBrst63(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("p1-derivation-graph-63",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session63Derivation.p1DerivationGraph63(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
    }
}
