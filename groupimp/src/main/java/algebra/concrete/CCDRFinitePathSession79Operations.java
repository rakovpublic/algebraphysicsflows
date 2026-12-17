package algebra.concrete;

/**
 * Session 79 (T4491-T4660, structural mode AD-13, decisive structural SM derivation) registrations on the existing CCDRFinitePath algebra (same instance, same "CCDRFinitePath." prefix).
 * Blocks A/B: full-W pure subspaces, N-DIST test (PR-NDIST-1), global group / Z6, premise independence (PR-IND-1).
 * Block C: S10-ALG under X-GAUGE and S10-COMP (PR-S10A-1). Block D: SEL-B, normal carrier, S9-ALG / S11-ALG, Yukawa space (PR-SELB-1, PR-S9A-1, PR-YUK-1). Blocks E/F: X-TENSOR chirality, MAP-L, family index (PR-XT-1, PR-FAM-79).
 * Block H: typed graph v14, STRUCT79 gate, antichains and premise classes (PR-GATE-14, PR-TS-1).
 * Rows begin with the certified task number.
 */
final class CCDRFinitePathSession79Operations {
    private CCDRFinitePathSession79Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("pure-subspaces-79",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session79Selection.pureSubspaces79(v));
        a.unary("ndist-test-79",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session79Selection.ndistTest79(v));
        a.unary("global-group-79",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session79Selection.globalGroup79(v));
        a.unary("premise-independence-79",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session79Selection.premiseIndependence79(v));
        a.unary("gauge-structure-79",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session79Gauge.gaugeStructure79(v));
        a.unary("s10-comp-79",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session79Gauge.s10Comp79(v));
        a.unary("selb-normal-79",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session79Carrier.selbNormal79(v));
        a.unary("yukawa-space-79",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session79Carrier.yukawaSpace79(v));
        a.unary("xtensor-chirality-79",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session79Fermion.xtensorChirality79(v));
        a.unary("family-index-79",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session79Fermion.familyIndex79(v));
        a.unary("typed-graph-79",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session79TypedGraph.typedGraph79(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [query, mode]")));
        a.unary("struct-gate-79",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session79StructGate.structGate79(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [column]")));
        a.unary("gate-antichain-79",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session79StructGate.gateAntichain79(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [path]")));
        a.unary("premise-classes-79",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session79Premises.premiseClasses79(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [mode]")));
    }
}
