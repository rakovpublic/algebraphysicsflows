package mathematics.jordan;

import mathematics.topology.DerivationProvenance;
import mathematics.topology.TypedDerivationResult;
import mathematics.topology.TypedJson;

import java.util.List;

/**
 * Session 97 (T7647-T7650, Rule 153): descent of an invariant 2-plane Q along the transport groupoid. On a component whose holonomy has a unique invariant 2-plane Q_root, the plane
 * transported along a spanning tree is a well-defined (path-independent) plane field: a LOCAL_DESCENT object. Distinct components carry no transition maps (no transport across singular
 * edges), so descent objects are not glued: GLUING_ABSENT; a global Q exists only on a complex with a single component carrying a unique invariant plane.
 */
public final class QDescentResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    public final int complex, components, uniquePlane, familyPlanes, noPlane, descentObjects, transitions, irreducibleHolonomy; public final boolean globalDescent;
    QDescentResult(String op, DerivationProvenance p, String st, List<String> a, List<String> q, int cx, int c, int u, int f, int n, int d, int tr, int irr, boolean g) {
        super(op, p, st, a, q); complex = cx; components = c; uniquePlane = u; familyPlanes = f; noPlane = n; descentObjects = d; transitions = tr; irreducibleHolonomy = irr; globalDescent = g; }
    public static boolean isValid(QDescentResult r) { return r != null && r.valid(); }
    @Override public boolean valid() { return baseValid() && uniquePlane + familyPlanes + noPlane == components && descentObjects == uniquePlane && transitions == 0 && (!globalDescent || (complex >= 0 && components == 1 && uniquePlane == 1)); }
    @Override protected void body(TypedJson j) { j.i("complex", complex).i("components", components).i("unique_plane", uniquePlane).i("family_planes", familyPlanes).i("no_plane", noPlane).i("descent_objects", descentObjects)
            .i("transitions", transitions).i("irreducible_holonomy", irreducibleHolonomy).z("global_descent", globalDescent); }
}
