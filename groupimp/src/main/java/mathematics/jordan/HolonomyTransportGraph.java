package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.math.BigInteger;
import java.util.*;

/**
 * Concrete builder and carrier of {@code GraphHolonomyStarAlgebra} (Session 95, T7226-T7247): a finite native transport graph of the Session 94 projector field with its fibres L_x (10-dim ambient),
 * exact Kato transports U_yx = Pi_N + lambda^(-1/2) P_y Pi_Qx over the certified splitting field K, and singular-edge flags. Every operation is computed from this object and its argument with the
 * same primitives the CCDRFinitePath session operations use (Session94Kato analysis, Session95Wedderburn certificates, Rule 128 variety); nothing is read back from a certified table.
 * Graph-scoped (Rule 120): no continuum statement is made.
 */
public final class HolonomyTransportGraph implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    /** Index of the native finite complex (0 .. count() - 1). */
    public final int complex;
    private HolonomyTransportGraph(int complex) { this.complex = complex; }
    /** Number of native finite complexes of the projector field. */
    public static int count() { return Session95Holonomy.ncx(); }
    /** The native transport graph of complex {@code ci}. */
    public static HolonomyTransportGraph ofComplex(BigInteger ci) { if (ci.signum() < 0 || ci.compareTo(BigInteger.valueOf(count() - 1)) > 0) throw MathFailure.invalid("complex must lie in 0.." + (count() - 1)); return new HolonomyTransportGraph(ci.intValue()); }
    public static boolean valid(HolonomyTransportGraph g) { return g != null && g.complex >= 0 && g.complex < count(); }

    Session94Kato.Result r() { return Session95Holonomy.cx(complex); }
    private Session94Kato.Comp comp(BigInteger k) { List<Session94Kato.Comp> cs = r().comps; if (k.signum() < 0 || k.compareTo(BigInteger.valueOf(cs.size() - 1)) > 0) throw MathFailure.invalid("component must lie in 0.." + (cs.size() - 1)); return cs.get(k.intValue()); }
    private Session95Wedderburn.Cert cert(BigInteger k) { Session94Kato.Comp c = comp(k); Session95Wedderburn.Cert w = Session95Holonomy.cert(r(), c); if (w.blocked) throw MathFailure.undefined("Wedderburn certificate BLOCKED: " + w.reason); return w; }
    private static BigInteger nat(long x) { return BigInteger.valueOf(x); }
    private static RationalVector vec(long... xs) { Rational[] o = new Rational[xs.length]; for (int i = 0; i < xs.length; i++) o[i] = Rational.of(xs[i]); return new RationalVector(o); }
    private int[] path(RationalVector p) { int[] v = Session69Certificates.ints(p, -1, "path: vertex indices"); if (v.length < 2) throw MathFailure.invalid("a path needs at least two vertices"); int n = r().g.L.size();
        for (int x : v) if (x < 0 || x >= n) throw MathFailure.invalid("vertex must lie in 0.." + (n - 1)); return v; }
    private Session94Kato.Edge oriented(int x, int y) { Session94Kato.Edge e = r().byKey.get(Session94Kato.key(x, y)); if (e == null) throw MathFailure.invalid("no native edge " + x + "-" + y); return e; }
    private Session94Kato.Edge edge(BigInteger i) { List<int[]> E = r().g.edges; if (i.signum() < 0 || i.compareTo(BigInteger.valueOf(E.size() - 1)) > 0) throw MathFailure.invalid("edge must lie in 0.." + (E.size() - 1)); int[] e = E.get(i.intValue()); return oriented(e[0], e[1]); }
    /** Ambient transport along a vertex path (product of exact polar transports), applied to P_{v0}; undefined on singular edges. */
    private RationalComplex[][][] transport(int[] v) { Session94Field K = r().K; RationalComplex[][][] M = K.lift(Session94Kato.P(r().g.L.get(v[0])));
        for (int i = 0; i + 1 < v.length; i++) { Session94Kato.Edge e = oriented(v[i], v[i + 1]); if (e.singular) throw MathFailure.undefined("singular edge " + v[i] + "-" + v[i + 1] + ": no transport"); M = K.mulM(Session94Kato.U(K, e), M); } return M; }

    public BigInteger vertices() { return nat(r().g.L.size()); }
    public BigInteger edges() { return nat(r().g.edges.size()); }
    public BigInteger singularEdges() { return nat(r().singular); }
    public BigInteger triangles() { return nat(r().g.tri.size()); }
    public BigInteger fibreDimension(BigInteger x) { int n = r().g.L.size(); if (x.signum() < 0 || x.compareTo(nat(n - 1)) > 0) throw MathFailure.invalid("vertex must lie in 0.." + (n - 1)); return nat(r().g.L.get(x.intValue()).dim()); }
    /** Connected components of the groupoid (non-singular edges). */
    public BigInteger components() { return nat(r().comps.size()); }
    /** [#vertices, #independent cycles, root] of component k. */
    public RationalVector component(BigInteger k) { Session94Kato.Comp c = comp(k); return vec(c.verts.size(), c.cyc.size(), c.root); }
    /** Path transport along a vertex path is a partial isometry L_{v0} -&gt; L_{vn}: U* U = P_{v0} (exact over K). */
    public Boolean pathTransportIsometric(RationalVector p) { int[] v = path(p); Session94Field K = r().K; RationalComplex[][][] M = transport(v); return K.eqM(K.mulM(K.adj(M), M), K.lift(Session94Kato.P(r().g.L.get(v[0])))); }
    /** Path independence on a closed path: the loop holonomy is the identity on L_{v0}. */
    public Boolean pathIndependent(RationalVector loop) { int[] v = path(loop); if (v[0] != v[v.length - 1]) throw MathFailure.invalid("path-independence takes a closed path (first vertex = last vertex)"); Session94Field K = r().K;
        return K.eqM(transport(v), K.lift(Session94Kato.P(r().g.L.get(v[0])))); }
    /** Number of independent cycles (cycle basis) of component k. */
    public BigInteger cycleBasis(BigInteger k) { return nat(comp(k).cyc.size()); }
    /** Number of non-identity holonomy generators (one per cycle-basis element) of component k. */
    public BigInteger holonomyGenerators(BigInteger k) { Session94Kato.Comp c = comp(k); Session94Field K = r().K; int n = 0; for (RationalComplex[][][] H : c.hol) if (!K.eqM(H, K.idM(H.length))) n++; return nat(n); }
    /** dim_C of the *-algebra generated by the holonomy group (certified). */
    public BigInteger generatedStarAlgebra(BigInteger k) { return nat(cert(k).dimAstar); }
    public BigInteger centre(BigInteger k) { return nat(cert(k).dimZ); }
    public BigInteger commutant(BigInteger k) { return nat(cert(k).dimC); }
    /** Certified Wedderburn types: rows (n_i, m_i) = (block size, multiplicity). */
    public RationalMatrix wedderburn(BigInteger k) { List<int[]> t = cert(k).types(); Rational[][] o = new Rational[t.size()][2]; for (int i = 0; i < t.size(); i++) { o[i][0] = Rational.of(t.get(i)[0]); o[i][1] = Rational.of(t.get(i)[1]); }
        if (o.length == 0) throw MathFailure.undefined("empty Wedderburn decomposition"); return new RationalMatrix(o); }
    /** Central idempotent identities e^2 = e, central, orthogonal, sum 1, e* = e and matrix units certified. */
    public Boolean centralIdempotentsCertified(BigInteger k) { Session95Wedderburn.Cert w = cert(k); boolean u = true; for (Session95Wedderburn.Block b : w.blocks) u &= b.unitsOK; return w.idemOK && w.centralOK && w.orthoOK && w.sumOK && w.selfAdjOK && u; }
    /** Rule 128 invariant 2-plane variety from the certified types: [#components, maximal dimension (-1 empty), unique point (1/0)]. */
    public RationalVector invariantSubspaces(BigInteger k) { int[] c = Session95Wedderburn.classify(cert(k).types(), 2); return vec(c[0], c[1], c[2]); }
    /** Invariant subspaces of rank r: [#components, maximal dimension, unique point]. */
    public RationalVector projectorLattice(BigInteger k, BigInteger rank) { if (rank.signum() <= 0 || rank.compareTo(nat(cert(k).d)) > 0) throw MathFailure.invalid("rank must lie in 1..fibre dimension"); int[] c = Session95Wedderburn.classify(cert(k).types(), rank.intValue()); return vec(c[0], c[1], c[2]); }
    /** Unitarity of the exact transport on an edge: U* U = P_x (undefined on singular edges). */
    public Boolean unitarity(BigInteger i) { Session94Kato.Edge e = edge(i); if (e.singular) throw MathFailure.undefined("singular edge: no transport"); Session94Field K = r().K; RationalComplex[][][] U = K.mulM(Session94Kato.U(K, e), K.lift(Session94Kato.P(r().g.L.get(e.x))));
        return K.eqM(K.mulM(K.adj(U), U), K.lift(Session94Kato.P(r().g.L.get(e.x)))); }
    /** Groupoid inverse law on an edge: U_xy U_yx P_x = P_x. */
    public Boolean cocycle(BigInteger i) { Session94Kato.Edge e = edge(i); if (e.singular) throw MathFailure.undefined("singular edge: no transport"); return pathIndependent(vec(e.x, e.y, e.x)); }
    /** Re-rooting at vertex v of component k: dim A*, dim A', dim Z, types and the Rule 128 class are conjugation invariant (all equal). */
    public Boolean basepointConjugation(BigInteger k, BigInteger v) { Session94Kato.Comp c = comp(k); if (!c.verts.contains(v.intValue())) throw MathFailure.invalid("vertex not in component " + k); Session95Wedderburn.Cert w = cert(k);
        Session94Kato.Result r2 = Session94Kato.analyse(Session95Holonomy.reroot(r().g, v.intValue())); Session94Kato.Comp c2 = null; for (Session94Kato.Comp x : r2.comps) if (x.root == 0) c2 = x;
        if (c2 == null) throw MathFailure.undefined("re-rooted component not found"); Session95Wedderburn.Cert w2 = Session95Holonomy.cert(r2, c2); if (w2.blocked) throw MathFailure.undefined("re-rooted certificate BLOCKED");
        return w2.dimAstar == w.dimAstar && w2.dimC == w.dimC && w2.dimZ == w.dimZ && Session95Holonomy.typeCode(w2.types()) == Session95Holonomy.typeCode(w.types()) && Arrays.equals(Session95Wedderburn.classify(w2.types(), 2), Session95Wedderburn.classify(w.types(), 2)); }
    /** Kato Dirichlet label energy of the coordinate 2-plane (i, j) of L_root transported along the tree: E = sum_H tr((P_N - H P_N H*)^2) is zero (1/0). */
    public Boolean dirichletEnergyZero(BigInteger k, RationalVector plane) { int[] ij = Session69Certificates.ints(plane, -1, "coordinate plane (i, j)"); Session95Wedderburn.Cert w = cert(k); if (ij.length != 2 || ij[0] == ij[1] || Math.min(ij[0], ij[1]) < 0 || Math.max(ij[0], ij[1]) >= w.d) throw MathFailure.invalid("plane (i, j) with 0 <= i != j < " + w.d);
        Session94Field K = r().K; return K.isZero(Session95Holonomy.energy(K, w.G, comp(k).hol, Session95Holonomy.coordPlane(K, w.d, ij[0], ij[1]))); }
    /** Zero set of the Dirichlet energy on the coordinate 2-planes: [#tested, #zero, #holonomy-invariant, #where zero = invariant]. */
    public RationalVector dirichletZeroSet(BigInteger k) { Session95Wedderburn.Cert w = cert(k); Session94Field K = r().K; List<RationalComplex[][][]> hol = comp(k).hol; int t = 0, z = 0, inv = 0, ag = 0;
        for (int i = 0; i < w.d; i++) for (int j = i + 1; j < w.d; j++) { List<RationalComplex[][]> N = Session95Holonomy.coordPlane(K, w.d, i, j); t++; boolean zz = K.isZero(Session95Holonomy.energy(K, w.G, hol, N)), iv = Session95Holonomy.invariant(K, hol, N); if (zz) z++; if (iv) inv++; if (zz == iv) ag++; }
        return vec(t, z, inv, ag); }
    @Override public boolean equals(Object o) { return o instanceof HolonomyTransportGraph && ((HolonomyTransportGraph) o).complex == complex; }
    @Override public int hashCode() { return complex; }
    @Override public String toString() { return "HolonomyTransportGraph(" + Session91Base.cxs().get(complex).id + ")"; }
}
