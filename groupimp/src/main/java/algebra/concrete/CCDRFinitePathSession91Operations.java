package algebra.concrete;

/**
 * Session 91 (T6531-T6700) registrations on the existing CCDRFinitePath algebra (same instance, same "CCDRFinitePath." prefix).
 * B: cascade state, barycentric update, countermodels, update class, selectors. C: tensor catalogue, star frame, matching. D: vertex transport, holonomy, Fock model, gauge residual.
 * E: orientation. F: family over the frame space. G: provenance, gate v26, diagram, export. Rows begin with the certified task number.
 */
final class CCDRFinitePathSession91Operations {
    private CCDRFinitePathSession91Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("cascade-state-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91State.cascadeState91(v));
        a.unary("barycentric-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91State.barycentric91(v));
        a.unary("countermodels-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91State.countermodels91(v));
        a.unary("update-class-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91State.updateClass91(v));
        a.unary("selector-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91State.selector91(v));
        a.unary("tensor-catalogue-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91Selection.tensorCatalogue91(v));
        a.unary("star-frame-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91Selection.starFrame91(v));
        a.unary("matching-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91Selection.matching91(v));
        a.unary("vertex-transport-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91Transport.vertexTransport91(v));
        a.unary("holonomy-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91Transport.holonomy91(v));
        a.unary("fock-holonomy-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91Transport.fockHolonomy91(v));
        a.unary("gauge-residual-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91Transport.gaugeResidual91(v));
        a.unary("orientation-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91Orientation.orientation91(v));
        a.unary("family-frame-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91Family.familyFrame91(v));
        a.unary("provenance-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91Terminal.provenance91(v));
        a.unary("gate-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91Terminal.gate91(v));
        a.unary("diagram-91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91Terminal.diagram91(v));
        a.unary("export-session91",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session91Terminal.exportSession91(v));
    }
}
