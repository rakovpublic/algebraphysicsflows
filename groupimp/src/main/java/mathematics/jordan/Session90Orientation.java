package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 90 Workstream D (T6431-T6450): the orientation object of the local SM edge.
 *
 * <p>Target (T6431): the LOCAL hypercharge cut is a ray in the Levi centre z_e of the edge stabiliser (real dim 2, basis X_x = i S_x, X_y = i S_y, S89 T6207). Choosing which endpoint
 * functional defines the cut = an orientation of the edge = a point of the two-point set Or(Lambda^2 z_e) (determinant line of the rank-two real bundle E_2 = z over the edge set).
 * The orientation of the fold plane Pi (order of (m, n)) is invisible: T(n, m) = -T(m, n) is projectively equal (T6432).
 */
public final class Session90Orientation {
    private Session90Orientation() {}
    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }

    /**
     * T6431-T6450 ({@code CCDRFinitePath.orientation-90}). Input []. Over the 129 unordered A1 edges (258 oriented, S89 orthogonal representatives):
     * [6431, #unordered edges, #oriented with dim z_e = 2, #oriented with (X_x, X_y) a basis of z_e modulo the derived algebra];
     * reversal element [6433, #oriented edges with T compact, T p_x ~ p_y, T^2 scalar and Ad_T swapping X_x and X_y, #with det(Ad_T | z_e) = -1];
     * fold-plane orientation [6432, #oriented edges with T(n, m) = -T(m, n), #with T(-m, n) = -T(m, n)];
     * local system [6437, #edges (objects), #overlaps (0: the edge set is discrete), log2 #global sections, #Spin(10)-equivariant global sections (edges without a reversal witness)];
     * edge list [6442, complex, x, y]; edge graph over F_2 [16442, #vertices, #edges, #components, b_1 = E - V + C]; S89 cover re-run [26442, line-graph edges, components, cycle rank, #odd SRC, #odd HT, #cascade edges, #consistent];
     * observables [6444, #edges with 4 cells changed by reversal, #with 2 nonzero cells fixed, #with the (dim, charge) multiset preserved, #with sum d y and sum d y^3 equal in both orientations];
     * classification [6449, code (3 = ORIENTATION_TORSOR: local system, no native section), native global orientation (0), local orientations exist (1)].
     */
    public static RationalMatrix orientation90(RationalVector v) { noArg(ints(v, "orientation-90 takes []"), "orientation-90"); return Session77Base.cached("s90or", () -> { Session69Certificates.Table t = table(); List<Session89Local.Edge> E = Session89Local.edges();
        int z2 = 0, xy = 0, wit = 0, detm = 0, ord = 0, flip = 0; for (Session89Local.Edge e : E) { if (e.zDim == 2) z2++; if (e.xyBasis) xy++; boolean w = e.tauCompact && e.tMapsPx && e.spinSquare && e.adSwapsX; if (w) { wit++; detm++; } if (e.orderSign) ord++; if (e.signFlip) flip++; }
        int U = E.size() / 2; t.row(6431, U, z2, xy); t.row(6433, wit, detm); t.row(6432, ord, flip); int noWit = 0; for (int i = 0; i < E.size(); i += 2) { Session89Local.Edge f = E.get(i), g = E.get(i + 1); if (!(f.adSwapsX && g.adSwapsX && f.tauCompact && g.tauCompact)) noWit++; }
        t.row(6437, U, 0, U, noWit);
        List<Session85Complex.Cx> A = Session86Selection.allCx(); int V = 0, En = 0, C = 0; for (int ci = 0; ci < A.size(); ci++) { Session85Complex.Cx c = A.get(ci); if (c.edges.isEmpty()) continue; int n = c.V.size(); int[] p = new int[n]; for (int i = 0; i < n; i++) p[i] = i;
            Set<Integer> touched = new TreeSet<>(); for (int[] e : c.edges) { t.row(6442, ci, e[0], e[1]); En++; touched.add(e[0]); touched.add(e[1]); p[Session89Selection.find(p, e[0])] = Session89Selection.find(p, e[1]); } V += touched.size(); Set<Integer> roots = new HashSet<>(); for (int x : touched) roots.add(Session89Selection.find(p, x)); C += roots.size(); }
        t.row(16442, V, En, C, En - V + C); Session89Selection.Cover cv = Session89Selection.cover(); t.row(26442, cv.lineGraphEdges, cv.components, cv.cyclesRank, cv.oddSRC[0], cv.oddHT[0], cv.cascadeEdges, cv.cascadeConflicts);
        int ch4 = 0, fix2 = 0, ms = 0, an = 0; for (int i = 0; i < E.size(); i += 2) { Session89Local.Edge f = E.get(i), g = E.get(i + 1); int swaps = 0, fixed = 0; List<String> a = new ArrayList<>(), b = new ArrayList<>(); long s1f = 0, s3f = 0, s1g = 0, s3g = 0;
            for (int k = 0; k < 9; k++) { int kk = 3 * (k % 3) + k / 3, d = f.jointDim[k / 3][k % 3]; if (d == 0) continue; if (f.yPrim[k] != g.yPrim[kk]) swaps++; else if (f.yPrim[k] != 0) fixed++; a.add(d + ":" + f.yPrim[k]); b.add(d + ":" + g.yPrim[kk]);
                long yf = f.yPrim[k], yg = g.yPrim[kk]; s1f += d * yf; s3f += d * yf * yf * yf; s1g += d * yg; s3g += d * yg * yg * yg; }
            Collections.sort(a); Collections.sort(b); if (swaps == 4) ch4++; if (fixed == 2) fix2++; if (a.equals(b)) ms++; if (s1f == s1g && s3f == s3g) an++; }
        t.row(6444, ch4, fix2, ms, an); t.row(6449, wit == E.size() ? 3 : 4, 0, 1); return t.matrix(); }); }
}
