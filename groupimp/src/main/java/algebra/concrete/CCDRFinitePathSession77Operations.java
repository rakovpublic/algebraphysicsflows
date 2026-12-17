package algebra.concrete;

/**
 * Session 77 (T4151-T4320, structural mode AD-13) registrations on the existing CCDRFinitePath algebra (same instance, same "CCDRFinitePath." prefix).
 * Blocks A/B: Whitney polarisation (PR-AX-1), Jordan collinearity, stabilisers, native sources, hard-core line census (PR-LINE-1), isotropy strata, Neher grids.
 * Block C: composite connection (X17-min only). Block D: composite carriers, S11-ALG separation (AD-11). Blocks E/F: family index (PR-FAM-77), Peirce copies,
 * algebraic one-family spine. Block H: typed graph v12 and STRUCT77 gate.
 * Rows begin with the certified task number.
 */
final class CCDRFinitePathSession77Operations {
    private CCDRFinitePathSession77Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("polarisation-77",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session77Spine.polarisation77(v));
        a.unary("jordan-collinearity-77",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session77Spine.jordanCollinearity77(v));
        a.unary("stabiliser-characterisations-77",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session77Spine.stabiliserCharacterisations77(v));
        a.unary("native-sources-77",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session77Spine.nativeSources77(v));
        a.unary("hard-core-line-77",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session77Spine.hardCoreLine77(v));
        a.unary("isotropy-strata-77",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session77Spine.isotropyStrata77(v));
        a.unary("neher-grids-77",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session77Spine.neherGrids77(v));
        a.unary("composite-connection-77",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session77Connection.compositeConnection77(v));
        a.unary("composite-carriers-77",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session77Connection.compositeCarriers77(v));
        a.unary("family-index-77",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session77Family.familyIndex77(v));
        a.unary("peirce-copies-77",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session77Family.peirceCopies77(v));
        a.unary("one-family-spine-77",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session77Family.oneFamilySpine77(v));
        a.unary("typed-graph-77",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session77TypedGraph.typedGraph77(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [query, mode]")));
        a.unary("struct-gate-77",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.topology.Session77StructGate.structGate77(CCDRFinitePathAlgebra.s45Array(v,2,"Supply [path, mode]")));
    }
}
