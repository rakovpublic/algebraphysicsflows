package mathematics.jordan;

import mathematics.topology.DerivationProvenance;
import mathematics.topology.TypedDerivationResult;
import mathematics.topology.TypedJson;

import java.util.List;

/**
 * Session 97 (T7641-T7646, Rule 153): discrete projector transport on a native finite complex. Edge transports are the exact polar maps U_e = Pi_N + T / sqrt(lambda) of S94;
 * they intertwine the vertex projectors (P_y U_e P_x = U_e P_x, isometric on L_x) and compose along paths. This is DISCRETE_PROJECTOR_TRANSPORT, not Kato's adiabatic transport
 * (no differentiable projector family on a finite complex). complex = -1 is the census over all native complexes.
 */
public final class QTransportResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public final int complex, vertices, edges, singularEdges, triangles, definedTriangles, flatTriangles, components, cycles, identityHolonomies; public final boolean intertwining, isometric, groupoidInverse, katoApplicable;
    QTransportResult(String op, DerivationProvenance p, String st, List<String> a, List<String> q, int cx, int v, int e, int se, int t, int dt, int ft, int c, int cy, int idh, boolean in, boolean iso, boolean gi) {
        super(op, p, st, a, q); complex = cx; vertices = v; edges = e; singularEdges = se; triangles = t; definedTriangles = dt; flatTriangles = ft; components = c; cycles = cy; identityHolonomies = idh; intertwining = in; isometric = iso; groupoidInverse = gi; katoApplicable = false; }
    public static boolean isValid(QTransportResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { return baseValid() && intertwining && isometric && groupoidInverse && !katoApplicable && flatTriangles <= definedTriangles && definedTriangles <= triangles && identityHolonomies <= cycles && singularEdges <= edges; }
    @Override protected void body(TypedJson j) { j.i("complex", complex).i("vertices", vertices).i("edges", edges).i("singular_edges", singularEdges).i("triangles", triangles).i("defined_triangles", definedTriangles).i("flat_triangles", flatTriangles)
            .i("components", components).i("cycles", cycles).i("identity_holonomies", identityHolonomies).z("intertwining", intertwining).z("isometric", isometric).z("groupoid_inverse", groupoidInverse).z("kato_applicable", katoApplicable); }
}
