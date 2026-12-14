package algebra.concrete;

/**
 * Session 58 (T1391-T1420, P1 CDT-DA/O integration of the exact scalar-extension, graded spectral, Lie representation, invariant theory, antifield BV and
 * equivariant index capabilities) registrations of the CCDR finite-path operations: same algebra instance, same "CCDRFinitePath." prefix, registered from
 * the {@link CCDRFinitePathAlgebra} constructor.
 */
final class CCDRFinitePathSession58Operations {
    private CCDRFinitePathSession58Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("native-bridge-extension-58",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session58P1Integration.nativeBridgeExtension58(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("graded-real-spectral-p1-58",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session58P1Integration.gradedRealSpectralP1_58(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("commutant-chain-58",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session58P1Integration.commutantChain58(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("rank-jump-classification-58",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session58P1Integration.rankJumpClassification58(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("weak-domain-audit-58",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session58P1Integration.weakDomainAudit58(CCDRFinitePathAlgebra.s45Array(v,4,"Supply [face, alpha, p, q]")));
        a.unary("gauge-group-charge-lattice-58",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session58P1Integration.gaugeGroupChargeLattice58(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("anomaly-character-audit-58",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session58P1Integration.anomalyCharacterAudit58(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("s-odd-selector-search-58",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session58P1Integration.sOddSelectorSearch58(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("higgs-orbit-invariants-58",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session58P1Integration.higgsOrbitInvariants58(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("b-minus-l-majorana-audit-58",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session58P1Integration.bMinusLMajoranaAudit58(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("yukawa-flavour-audit-58",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session58P1Integration.yukawaFlavourAudit58(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("bv-p1-sector-58",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session58P1Integration.bvP1Sector58(CCDRFinitePathAlgebra.s45Array(v,5,"Supply [face, alpha, n, w, subalgebra]")));
        a.unary("equivariant-index-p1-58",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session58P1Integration.equivariantIndexP1_58(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("carrier-scan-58",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session58P1Integration.carrierScan58(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
        a.unary("p1-derivation-graph-58",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session58P1Integration.p1DerivationGraph58(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [face, alpha]")));
    }
}
