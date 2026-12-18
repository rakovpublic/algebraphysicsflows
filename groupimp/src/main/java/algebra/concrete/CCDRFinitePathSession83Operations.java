package algebra.concrete;

/**
 * Session 83 (T5171-T5340, structural mode) registrations on the existing CCDRFinitePath algebra (same instance, same "CCDRFinitePath." prefix).
 * Block B: U83 universe, line-span theorem, Gamma / R1 analysis, Curie (PR-U83). Block C: Levi summands, tau ladder, folds, dictionary search, CHR readings (PR-CHR-83).
 * Block E: G_fam grammar, family census and carrier test (PR-GFAM-83, PR-NUM-3). Block F: theta character and characteristics (AD-42).
 * Blocks D/G: typed graph v18, STRUCT83 gate matrix, premise ledger, SST-83 certificate and premise classes (PR-GATE-18, PR-LEDGER-83, PR-SST-83).
 * Rows begin with the certified task number.
 */
final class CCDRFinitePathSession83Operations {
    private CCDRFinitePathSession83Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("universe-u83-finite-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session83Universe.universeU83Finite83(v));
        a.unary("sigma-summand-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session83Geometry.sigmaSummand83(v));
        a.unary("fold-reflect-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session83Geometry.foldReflect83(v));
        a.unary("fold-pair-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session83Geometry.foldPair83(v));
        a.unary("fold-star-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session83Geometry.foldStar83(v));
        a.unary("dictionary-search-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session83Geometry.dictionarySearch83(v));
        a.unary("chr-reading-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session83Geometry.chrReading83(v));
        a.unary("gfam-grammar-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session83Family.gfamGrammar83(v));
        a.unary("family-census-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session83Family.familyCensus83(v));
        a.unary("theta-character-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session83Theta.thetaCharacter83(v));
        a.unary("theta-characteristic-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session83Theta.thetaCharacteristic83(v));
        a.unary("typed-graph-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session83TypedGraph.typedGraph83(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [query, mode]")));
        a.unary("struct-gate-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session83StructGate.struct83Gate(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [column]")));
        a.unary("ledger-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session83StructGate.ledger83(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [mode]")));
        a.unary("sst83-certificate-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session83StructGate.sst83Certificate(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [mode]")));
        a.unary("premise-classes-83",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session83Premises.premiseClasses83(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [mode]")));
    }
}
