package algebra.concrete;

/**
 * Session 54 (T1271-T1300, mathematical revision and consistency audit) registrations of the CCDR finite-path operations: same algebra instance, same
 * "CCDRFinitePath." prefix, registered from the {@link CCDRFinitePathAlgebra} constructor (companion class because of the JVM 64 KB lambda-deserialisation limit).
 */
final class CCDRFinitePathSession54Operations {
    private CCDRFinitePathSession54Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("historical-span-semantics",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.numbers.DixonMinimalLeftIdeal.historicalSpanSemantics54(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [0]")));
        a.unary("bridge-scalar-field-audit",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.bridgeScalarFieldAudit54(CCDRFinitePathAlgebra.s45Array(v,3,"Supply [k, alpha, d]")));
        a.unary("orientation-odd-invariant-theorem",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CDTChiralCompletion.orientationOddInvariantTheorem54(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face index, alpha]")));
        a.unary("p1-higgs-full-fluctuation-form",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.p1HiggsFullFluctuationForm54(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [face, alpha, f2, f0]")));
        a.unary("p1-derivation-graph-54",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.CompactificationAnomaly.p1DerivationGraph54(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
    }
}
