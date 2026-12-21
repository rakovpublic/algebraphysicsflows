package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.RationalComplex;
import mathematics.topology.DerivationProvenance;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 97 Block E builder (T7651-T7670): typed transport and descent of the native projector field on the S94/S95 finite complexes, through {@link HolonomyTransportGraph}.
 * Every count is computed from the exact transport data; the Rule 128 invariant-plane class of each component comes from its certified Wedderburn types.
 */
public final class ProjectorTransportDescent {
    private ProjectorTransportDescent() {}
    static final List<String> QS = Collections.singletonList("Q-3.7.1");
    static int check(int ci) { if (ci < -1 || ci >= HolonomyTransportGraph.count()) throw MathFailure.invalid("complex must lie in -1.." + (HolonomyTransportGraph.count() - 1)); return ci; }
    public static int complexes() { return HolonomyTransportGraph.count(); }
    static QTransportResult one(int ci) { HolonomyTransportGraph g = HolonomyTransportGraph.ofComplex(BigInteger.valueOf(ci)); Session94Kato.Result r = g.r(); Session94Field K = r.K;
        boolean in = true, iso = true, gi = true; int se = 0;
        for (Session94Kato.Edge e : r.edges) { if (e.singular) { se++; continue; } RationalComplex[][][] Px = K.lift(Session94Kato.P(r.g.L.get(e.x))), Py = K.lift(Session94Kato.P(r.g.L.get(e.y))); RationalComplex[][][] UP = K.mulM(Session94Kato.U(K, e), Px);
            in &= K.eqM(K.mulM(Py, UP), UP); iso &= K.eqM(K.mulM(K.adj(UP), UP), Px); }
        for (int i = 0; i < r.g.edges.size(); i++) { int[] e = r.g.edges.get(i); Session94Kato.Edge ed = r.byKey.get(Session94Kato.key(e[0], e[1])); if (ed != null && !ed.singular) gi &= g.cocycle(BigInteger.valueOf(i)); }
        int dt = 0, ft = 0; for (int t = 0; t < r.triHol.size(); t++) { if (!r.triDefined.get(t)) continue; dt++; RationalComplex[][][] H = r.triHol.get(t); if (K.eqM(H, K.idM(H.length))) ft++; }
        int cy = 0, idh = 0; for (Session94Kato.Comp c : r.comps) for (RationalComplex[][][] H : c.hol) { cy++; if (K.eqM(H, K.idM(H.length))) idh++; }
        String st = "DISCRETE_PROJECTOR_TRANSPORT[complex " + ci + ": " + r.g.L.size() + " vertices, " + r.g.edges.size() + " edges (" + se + " singular), triangles " + r.g.tri.size() + " (" + dt + " defined, " + ft + " flat), components " + r.comps.size()
                + ", cycles " + cy + " (" + idh + " identity holonomy); intertwining " + in + ", isometric " + iso + ", groupoid inverse " + gi + "; Kato adiabatic transport NOT_APPLICABLE]";
        return new QTransportResult("q-kato-transport", DerivationProvenance.NATIVE, st, Collections.emptyList(), QS, ci, r.g.L.size(), r.g.edges.size(), se, r.g.tri.size(), dt, ft, r.comps.size(), cy, idh, in, iso, gi); }
    public static QTransportResult transport(int ci) { check(ci); if (ci >= 0) return Session78Base.memo("s97qt" + ci, () -> one(ci));
        int v = 0, e = 0, se = 0, t = 0, dt = 0, ft = 0, c = 0, cy = 0, idh = 0; boolean in = true, iso = true, gi = true;
        for (int i = 0; i < complexes(); i++) { QTransportResult x = transport(i); v += x.vertices; e += x.edges; se += x.singularEdges; t += x.triangles; dt += x.definedTriangles; ft += x.flatTriangles; c += x.components; cy += x.cycles; idh += x.identityHolonomies; in &= x.intertwining; iso &= x.isometric; gi &= x.groupoidInverse; }
        String st = "DISCRETE_PROJECTOR_TRANSPORT_CENSUS[" + complexes() + " complexes: triangles " + t + " (" + dt + " defined, " + ft + " flat), components " + c + ", cycles " + cy + " (" + idh + " identity); intertwining " + in + ", isometric " + iso + ", groupoid inverse " + gi + "]";
        return new QTransportResult("q-kato-transport", DerivationProvenance.NATIVE, st, Collections.emptyList(), QS, -1, v, e, se, t, dt, ft, c, cy, idh, in, iso, gi); }
    static QDescentResult descentOne(int ci) { HolonomyTransportGraph g = HolonomyTransportGraph.ofComplex(BigInteger.valueOf(ci)); int nc = g.r().comps.size(); int u = 0, f = 0, n = 0, irr = 0;
        for (int k = 0; k < nc; k++) { BigInteger K = BigInteger.valueOf(k); int[] c = ints(g.invariantSubspaces(K)); if (c[2] == 1) u++; else if (c[0] > 0) f++; else n++; if (g.commutant(K).intValue() == 1) irr++; }
        boolean glob = nc == 1 && u == 1;
        String st = (u > 0 ? "LOCAL_DESCENT" : "NO_DESCENT") + "[complex " + ci + ": " + nc + " components; unique invariant plane " + u + ", plane family " + f + ", none " + n + "; transitions 0 -> " + (glob ? "GLOBAL_Q_ON_SINGLE_COMPONENT" : nc > 1 ? "GLUING_ABSENT" : "NO_CANONICAL_PLANE") + "]";
        return new QDescentResult("q-descent-object", DerivationProvenance.NATIVE, st, Collections.emptyList(), QS, ci, nc, u, f, n, u, 0, irr, glob); }
    static int[] ints(mathematics.linear.RationalVector v) { int[] o = new int[v.dimension()]; for (int i = 0; i < o.length; i++) o[i] = v.get(i).numerator().intValueExact(); return o; }
    public static QDescentResult descent(int ci) { check(ci); if (ci >= 0) return Session78Base.memo("s97qd" + ci, () -> descentOne(ci));
        int c = 0, u = 0, f = 0, n = 0, irr = 0, glob = 0; for (int i = 0; i < complexes(); i++) { QDescentResult x = descent(i); c += x.components; u += x.uniquePlane; f += x.familyPlanes; n += x.noPlane; irr += x.irreducibleHolonomy; if (x.globalDescent) glob++; }
        String st = "Q_DESCENT_CENSUS[" + complexes() + " complexes, " + c + " components: unique invariant plane " + u + ", family " + f + ", none " + n + "; complexes with a global Q " + glob + "; inter-component transitions 0 -> GLUING_ABSENT; local Q is not global]";
        return new QDescentResult("q-descent-object", DerivationProvenance.NATIVE, st, Collections.emptyList(), QS, -1, c, u, f, n, u, 0, irr, false); }
}
