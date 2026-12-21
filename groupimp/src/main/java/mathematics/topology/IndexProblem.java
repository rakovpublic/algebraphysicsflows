package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.ExactMatrices;
import mathematics.linear.FiniteGroup;
import mathematics.numbers.Rational;

import java.io.Serializable;
import java.util.*;

/**
 * Carrier of EquivariantIndexAlgebra (Session 98, section 3.10, T7856): a declared finite spectral geometry - a finite oriented cell complex (graph: vertices, oriented edges) with
 * H = C^0 (+) C^1, chirality gamma = +1 on C^0 and -1 on C^1, and the exact Dirac-type operator D = [[0, d^T], [d, 0]] (d the coboundary) - optionally with a finite group action on the
 * geometry (vertex permutations), its lift to H (signed cochain permutations) and an operator-equivariance certificate. Validity: D symmetric, odd for gamma, cells consistent. A group action is
 * a certified datum; a fold quotient or a Z2 orientation label alone is not an action. Boundary data: an optional boundary vertex set (a genuine boundary only if declared by the source).
 */
public final class IndexProblem implements Serializable {
    private static final long serialVersionUID = 1L;
    public final String name, provenance; public final int vertices; final List<int[]> edges; final Rational[][] D; final int[] gamma; public final FiniteGroup group; final List<Rational[][]> lift; final List<int[]> edgeAction; final List<int[]> edgeSign;
    public final boolean actionOnGeometry, liftCertified, operatorEquivariant, freeAction; public final String actionSource; final Set<Integer> boundary; private final String invalid;

    private IndexProblem(String name, String provenance, int nv, List<int[]> edges, FiniteGroup g, String actionSource, Set<Integer> boundary, List<Rational[][]> declaredLift) {
        this.name = name; this.provenance = provenance; this.vertices = nv; this.edges = new ArrayList<>(); for (int[] e : edges) this.edges.add(e.clone()); this.actionSource = actionSource; this.boundary = boundary == null ? Collections.emptySet() : new TreeSet<>(boundary);
        int ne = edges.size(), N = nv + ne; D = ExactMatrices.zero(N, N); gamma = new int[N]; for (int i = 0; i < N; i++) gamma[i] = i < nv ? 1 : -1; String bad = null;
        for (int k = 0; k < ne; k++) { int[] e = edges.get(k); if (e.length != 2 || e[0] < 0 || e[1] < 0 || e[0] >= nv || e[1] >= nv) { bad = "edge endpoints out of range"; break; } D[nv + k][e[1]] = D[nv + k][e[1]].add(Rational.ONE); D[nv + k][e[0]] = D[nv + k][e[0]].subtract(Rational.ONE); D[e[1]][nv + k] = D[nv + k][e[1]]; D[e[0]][nv + k] = D[nv + k][e[0]]; }
        this.group = g; this.edgeAction = new ArrayList<>(); this.edgeSign = new ArrayList<>(); this.lift = new ArrayList<>(); boolean act = g != null, free = g != null;
        if (bad == null && g != null) { if (!g.isPermutationGroup() || g.degree != nv) { bad = "group action must permute the vertices"; act = false; }
            else for (int h = 0; h < g.order && act; h++) { int[] p = g.permutation(h); int[] ea = new int[ne], es = new int[ne]; for (int k = 0; k < ne; k++) { int[] e = edges.get(k); int a = p[e[0]], b = p[e[1]]; int found = -1, sg = 0;
                        for (int m = 0; m < ne && found < 0; m++) { int[] f = edges.get(m); if (f[0] == a && f[1] == b) { found = m; sg = 1; } } for (int m = 0; m < ne && found < 0; m++) { int[] f = edges.get(m); if (f[0] == b && f[1] == a) { found = m; sg = -1; } } if (found < 0) { act = false; break; } ea[k] = found; es[k] = sg; }
                    if (act) { boolean[] hit = new boolean[ne]; for (int x : ea) { if (hit[x]) act = false; hit[x] = true; } }
                    if (!act) break; edgeAction.add(ea); edgeSign.add(es); Rational[][] U = ExactMatrices.zero(N, N); for (int v = 0; v < nv; v++) U[p[v]][v] = Rational.ONE; for (int k = 0; k < ne; k++) U[nv + ea[k]][nv + k] = Rational.of(es[k]); lift.add(U);
                    if (h != g.identity) { for (int v = 0; v < nv; v++) if (p[v] == v) free = false; for (int k = 0; k < ne; k++) if (ea[k] == k) free = false; } } }
        this.actionOnGeometry = act; this.freeAction = act && free;
        boolean liftOk = act; List<Rational[][]> used = declaredLift == null ? lift : declaredLift; if (act && declaredLift != null) { if (declaredLift.size() != lift.size()) liftOk = false; else for (int h = 0; h < lift.size(); h++) if (!ExactMatrices.eq(lift.get(h), declaredLift.get(h))) liftOk = false; }
        this.liftCertified = liftOk; boolean eqv = act; if (act) for (Rational[][] U : used) if (!ExactMatrices.eq(ExactMatrices.mul(U, D), ExactMatrices.mul(D, U))) eqv = false; this.operatorEquivariant = eqv;
        if (bad == null && !ExactMatrices.symmetric(D)) bad = "D not symmetric"; this.invalid = bad; }

    public static IndexProblem graph(String name, String provenance, int nv, List<int[]> edges) { return new IndexProblem(name, provenance, nv, edges, null, "NONE", null, null); }
    public static IndexProblem withAction(String name, String provenance, int nv, List<int[]> edges, FiniteGroup g, String actionSource) { return new IndexProblem(name, provenance, nv, edges, g, actionSource, null, null); }
    /** Action with an explicitly declared lift (checked against the canonical cochain lift). */
    public static IndexProblem withDeclaredLift(String name, String provenance, int nv, List<int[]> edges, FiniteGroup g, String actionSource, List<Rational[][]> lift) { return new IndexProblem(name, provenance, nv, edges, g, actionSource, null, lift); }
    public static IndexProblem withBoundary(String name, String provenance, int nv, List<int[]> edges, Set<Integer> boundary) { return new IndexProblem(name, provenance, nv, edges, null, "NONE", boundary, null); }
    /** Figure-eight graph (one vertex, two loops) and its connected k-fold cyclic cover (Z_k acting freely by deck transformations). */
    public static IndexProblem figureEightCover(int k) { if (k < 1 || k > 12) throw MathFailure.invalid("1 <= k <= 12"); List<int[]> e = new ArrayList<>(); for (int i = 0; i < k; i++) { e.add(new int[]{i, (i + 1) % k}); e.add(new int[]{i, i}); }
        return k == 1 ? graph("figure-eight", "DECLARED_TEST_GEOMETRY", 1, e) : withAction("figure-eight " + k + "-cover", "DECLARED_TEST_GEOMETRY", k, e, FiniteGroup.cyclic(k), "DECK_TRANSFORMATIONS"); }
    public int dimension() { return D.length; } public int edgeCount() { return edges.size(); }
    public Rational[][] dirac() { return ExactMatrices.copy(D); } public int[] chirality() { return gamma.clone(); } public Set<Integer> boundaryVertices() { return Collections.unmodifiableSet(boundary); }
    public Rational[][] lift(int g) { return ExactMatrices.copy(lift.get(g)); }
    public int fixedVertices(int g) { int[] p = group.permutation(g); int c = 0; for (int v = 0; v < vertices; v++) if (p[v] == v) c++; return c; }
    /** Signed count of edges mapped to themselves (+1 orientation kept, -1 reversed). */
    public int fixedEdgesSigned(int g) { int s = 0; int[] ea = edgeAction.get(g), es = edgeSign.get(g); for (int k = 0; k < ea.length; k++) if (ea[k] == k) s += es[k]; return s; }
    public static boolean isValid(IndexProblem p) { return p != null && p.invalid == null; }
    public String invalidReason() { return invalid; }
    public String hash() { return Integer.toHexString(Objects.hash(name, vertices, Arrays.deepToString(edges.toArray()), group == null ? "" : group.tableHash(), actionSource, boundary.toString())); }
}
