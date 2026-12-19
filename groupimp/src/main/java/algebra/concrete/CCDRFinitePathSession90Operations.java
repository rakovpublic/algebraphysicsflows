package algebra.concrete;

/**
 * Session 90 (T6361-T6530) registrations on the existing CCDRFinitePath algebra (same instance, same "CCDRFinitePath." prefix).
 * B: cascade state and update law. C: spectral flag and A1 bridge. D: orientation. E: polar transport and edge intertwiner. F: family carrier.
 * G/H: ablation recount, topology, selection, typed outputs, diagram, SST-90 certificate, export. Rows begin with the certified task number.
 */
final class CCDRFinitePathSession90Operations {
    private CCDRFinitePathSession90Operations() {}
    static void register(CCDRFinitePathAlgebra a,ConcreteMathematics math) {
        a.unary("cascade-state-90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Update.cascadeState90(v));
        a.unary("update-candidates-90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Update.updateCandidates90(v));
        a.unary("update-axioms-90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Update.updateAxioms90(v));
        a.unary("update-theorem-90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Update.updateTheorem90(v));
        a.unary("spectral-flag-90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Spectral.spectralFlag90(v));
        a.unary("a1-bridge-90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Spectral.a1Bridge90(v));
        a.unary("orientation-90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Orientation.orientation90(v));
        a.unary("polar-transport-90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Transport.polarTransport90(v));
        a.unary("edge-intertwiner-90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Transport.edgeIntertwiner90(v));
        a.unary("family-carrier-90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Family.familyCarrier90(v));
        a.unary("ablation-recount-90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Terminal.ablationRecount90(v));
        a.unary("topology-90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Terminal.topology90(v));
        a.unary("selection-90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Terminal.selection90(v));
        a.unary("typed-output-90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Terminal.typedOutput90(v));
        a.unary("cascade-diagram-90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Terminal.cascadeDiagram90(v));
        a.unary("sst90-certificate",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Terminal.sst90Certificate(v));
        a.unary("export-session90",math.finiteVectors.algebra(),math.rectangularMatrices.algebra(),true,v->mathematics.jordan.Session90Terminal.exportSession90(v));
    }
}
