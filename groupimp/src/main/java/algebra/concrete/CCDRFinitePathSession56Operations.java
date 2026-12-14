package algebra.concrete;

/**
 * Session 56 (T1331-T1360, P1 CDT-DA/O audit: native commutant, full-field Higgs and weak-algebra family) registrations of the CCDR finite-path
 * operations: same algebra instance, same "CCDRFinitePath." prefix, registered from the {@link CCDRFinitePathAlgebra} constructor.
 */
final class CCDRFinitePathSession56Operations {
    private CCDRFinitePathSession56Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("native-commutant-audit",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session56P1Audit.nativeCommutantAudit56(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face index, alpha]")));
        a.unary("higgs-full-field-audit",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session56P1Audit.higgsFullFieldAudit56(CCDRFinitePathAlgebra.s45Array(v,5,"Supply [face, alpha, f2, f0, L^2]")));
        a.unary("weak-algebra-family-audit",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session56P1Audit.weakAlgebraFamilyAudit56(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [face, alpha, #parameters]")));
    }
}
