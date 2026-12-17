package algebra.concrete;

/**
 * Session 80 (T4661-T4830, structural mode, structural SM stratification) registrations on the existing CCDRFinitePath algebra (same instance, same "CCDRFinitePath." prefix).
 * Block B: D-STRAT orbit types and Sigma_SM (PR-DSTRAT-1). Block C: selection panel SP-1..SP-9 and native sources (PR-SELP-1, PR-NATSRC-1).
 * Block D: sector-wise family schema, anomaly lattice, mass bilinears (PR-FAM-80). Block F: projector collapse / hard-core audit (PR-PROJ-80).
 * Block H: typed graph v15, STRUCT80 gate, antichains and premise classes (PR-GATE-15, PR-TS-1).
 * Rows begin with the certified task number.
 */
final class CCDRFinitePathSession80Operations {
    private CCDRFinitePathSession80Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("dstrat-orbits-80",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session80Strata.dstratOrbits80(v));
        a.unary("sigma-sm-80",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session80Strata.sigmaSm80(v));
        a.unary("selection-panel-80",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session80Selection.selectionPanel80(v));
        a.unary("native-sources-80",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session80Selection.nativeSources80(v));
        a.unary("family-schema-80",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session80Family.familySchema80(v));
        a.unary("mass-bilinear-80",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session80Family.massBilinear80(v));
        a.unary("projector-collapse-80",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session80Collapse.projectorCollapse80(v));
        a.unary("typed-graph-80",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session80TypedGraph.typedGraph80(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [query, mode]")));
        a.unary("struct-gate-80",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session80StructGate.structGate80(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [column]")));
        a.unary("gate-antichain-80",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session80StructGate.gateAntichain80(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [path]")));
        a.unary("premise-classes-80",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session80Premises.premiseClasses80(CCDRFinitePathAlgebra.s45Array(v,1,"Supply [mode]")));
    }
}
