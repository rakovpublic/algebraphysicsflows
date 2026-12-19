package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;
import static mathematics.jordan.Session91Base.*;

/**
 * Session 91 Block E (T6621-T6640): orientation over non-vacuous overlaps.
 *
 * <p>Orientation variable o_e in {0 : min -&gt; max, 1 : max -&gt; min} per unordered A1 edge; out(e, v) says whether e leaves v. Frozen rules (PR-ORI91) on two edges e, f sharing v:
 * SAME_ROLE out(e, v) = out(f, v) (S89 SRC; equivalently a vertex role u_v with u_x + u_y = 1 on every edge, a 2-colouring of the vertices); ALTERNATING out(e, v) != out(f, v) (S89 HT, head-to-tail);
 * CENTRE_TRANSPORT: Ad Phi_xy carries X_x|L_x = i to X_y|L_y = i (both scalar), so the centre carries no sign and the rule reduces to the choice of SAME_ROLE or ALTERNATING; TRANSPORT: the Segre
 * transport is reverse-symmetric (T_yx T_xy is a positive scalar on Q_x), so Phi carries no orientation datum (transition sign undefined).
 * Monodromy of SAME_ROLE around a closed walk of length l is (-1)^l: Z2 on every triangle. ALTERNATING is inconsistent at every vertex of degree &gt;= 3.
 */
public final class Session91Orientation {
    private Session91Orientation() {}

    /** Line graph pairs of a complex: {i, j, shared vertex}. */
    static List<int[]> lineGraph(List<int[]> E) { List<int[]> L = new ArrayList<>(); for (int i = 0; i < E.size(); i++) for (int j = i + 1; j < E.size(); j++) { int[] a = E.get(i), b = E.get(j); int s = a[0] == b[0] || a[0] == b[1] ? a[0] : a[1] == b[0] || a[1] == b[1] ? a[1] : -1; if (s >= 0) L.add(new int[]{i, j, s}); } return L; }
    /** Vertex 2-colouring (SAME_ROLE) consistent on the complex. */
    static boolean bipartite(int ci) { int n = cxs().get(ci).V.size(); int[] col = new int[n]; Arrays.fill(col, -1); for (int s = 0; s < n; s++) { if (col[s] >= 0) continue; col[s] = 0; Deque<Integer> q = new ArrayDeque<>(); q.add(s);
            while (!q.isEmpty()) { int u = q.poll(); for (int w : nbrs(ci, u)) { if (col[w] < 0) { col[w] = 1 - col[u]; q.add(w); } else if (col[w] == col[u]) return false; } } } return true; }
    static int maxDeg(int ci) { int m = 0; for (int x = 0; x < cxs().get(ci).V.size(); x++) m = Math.max(m, nbrs(ci, x).size()); return m; }
    /** ALTERNATING consistent: every vertex has degree &lt;= 2 (then paths and cycles orient head-to-tail). */
    static boolean alternatingOk(int ci) { return maxDeg(ci) <= 2; }

    /**
     * T6621-T6639 ({@code CCDRFinitePath.orientation-91}). Input []. Overlaps [6621, #oriented-edge pairs sharing a vertex (4 x line-graph pairs), #line-graph pairs, #non-empty star intersections (distance &lt;= 2),
     * #transport-related consecutive traversals x -&gt; y -&gt; z (z != x), #S89 chart domains carrying z_e of dim 2 with basis X_x, X_y (orientation and centre data), #empty overlap sets used (0)];
     * centre transport [6622, #traversals with Phi X_x|L_x Phi^-1 = X_y|L_y, #edges, centre carries a sign (0)];
     * orientation transport [6623, #edges with T_yx T_xy = c id on Q_x, #with c &gt; 0 rational, transition sign defined by Phi (0)];
     * monodromy [6624, rule (1 SAME_ROLE, 2 ALTERNATING, 3 TRANSPORT), #triangles, #triangles with Z2 monodromy -1, #fundamental cycles (b_1), #odd fundamental cycles, #vertices of degree &gt;= 3, class (1 trivial, 2 Z2, 3 undefined)];
     * SRC / HT [6625, ci, SAME_ROLE consistent (1/0), ALTERNATING consistent (1/0), max degree]; totals [16625, #complexes inconsistent SAME_ROLE, #inconsistent ALTERNATING, S89 oddSRC, S89 oddHT, map exists (1: identical constraint systems on the line graph)];
     * cascade [6626, S89 cascade edges, S89 cascade conflicts, explained by Session 91 transport (0)];
     * chirality [6627, rule, #non-empty overlaps checked, #complexes with a failure under the rule];
     * flip [6628, #DF-WITT pairs with rho(tau) L_x = L_y and rho(tau) L_y = L_x, #rho(tau)^2 = id, #rho(tau) fixing L_x (edge Levi) (0)]; [6629, in ambient Spin(10) (1), in the star stabiliser (0), in the native holonomy (0: maps L_x to L_y, not an endomorphism of a fibre)];
     * regression [6630, S90 typed classifier rows 6431 reproduced: #unordered, #oriented]; comparator [6631, #trivialisations (oriented traversals), #overlaps (pairs), orientation_assignment defined natively (0)]; provenance [6632, ORIENT stays DECLARED (1)];
     * one-fold [6633, S83 T5215 cited (1), scope = first fold fixed (1)]; normaliser [6634, #DF-WITT pairs where rho(tau) normalises the pair {L_x, L_y}, ambient (1), derived gauge action (0)];
     * star [6635, ci, x, |Pi|, #star lines fixed by Pi (an ordered folded pair needs 2 lines fixed individually), native ordered pair (1/0)];
     * update [6636, #oriented S89 cascade edges, #reverse cascade returns, consistent over all overlaps (0)]; six quantities [6638, unchanged (1), separate (1)];
     * terminal [6639, code (5 = MONODROMY_OBSTRUCTED[Z2]), overlaps non-vacuous (1)].
     */
    public static RationalMatrix orientation91(RationalVector v) { noArg(ints(v, "orientation-91 takes []"), "orientation-91"); return Session77Base.cached("s91or", () -> { Session69Certificates.Table t = table();
        int lg = 0, trans = 0; for (int ci = 0; ci < cxs().size(); ci++) { lg += lineGraph(edges(ci)).size(); for (int y = 0; y < cxs().get(ci).V.size(); y++) { int d = nbrs(ci, y).size(); trans += d * (d - 1); } }
        RationalMatrix ma = Session91Selection.matching91(Session89Local.EMPTY); int reg = 0; for (int i = 0; i < ma.rows(); i++) if (ma.get(i, 0).equals(R(6587))) reg = ma.get(i, 2).numerator().intValueExact();
        int chart = 0; for (Session89Local.Edge e : Session89Local.edges()) if (e.zDim == 2 && e.xyBasis) chart++;
        t.row(6621, 4 * lg, lg, reg, trans, chart, 0);
        int ct = 0, ne = 0; for (int ci = 0; ci < cxs().size(); ci++) for (int[] ed : edges(ci)) { ne++; for (int d = 0; d < 2; d++) { int x = d == 0 ? ed[0] : ed[1], y = d == 0 ? ed[1] : ed[0]; RationalComplex[][] P = phi(ci, x, y), Pr = phi(ci, y, x);
                RationalComplex[][] lhs = restrict(Qi.mul(P, Qi.mul(Session91Transport.centreX(L(ci, x)), Pr)), LB(ci, y), LB(ci, y)), rhs = restrict(Session91Transport.centreX(L(ci, y)), LB(ci, y), LB(ci, y)); if (Qi.equal(lhs, rhs)) ct++; } }
        t.row(6622, ct, ne, 0);
        int sc = 0, pos = 0; for (int ci = 0; ci < cxs().size(); ci++) for (int[] ed : edges(ci)) { EdgeT a = edge(ci, ed[0], ed[1]), b = buildFrom(L(ci, ed[1]), L(ci, ed[0])); RationalComplex[][] TT = restrict(Qi.mul(b.PhiQ, a.PhiQ), a.qx, a.qx);
            if (Qi.isZero(TT[0][1]) && Qi.isZero(TT[1][0]) && TT[0][0].equals(TT[1][1])) { sc++; if (TT[0][0].imaginary.signum() == 0 && TT[0][0].real.signum() > 0) pos++; } }
        t.row(6623, sc, pos, 0);
        int ntri = 0, b1 = 0, odd = 0, deg3 = 0; for (int ci = 0; ci < cxs().size(); ci++) { ntri += cxs().get(ci).tri.size(); if (edges(ci).isEmpty()) continue; Forest f = forest(ci); for (int[] e : f.nonTree) { b1++; if ((loopOf(f, e[0], e[1]).size() - 1) % 2 == 1) odd++; } for (int x = 0; x < cxs().get(ci).V.size(); x++) if (nbrs(ci, x).size() >= 3) deg3++; }
        t.row(6624, 1, ntri, ntri, b1, odd, deg3, 2); t.row(6624, 2, ntri, 0, b1, odd, deg3, 3); t.row(6624, 3, ntri, 0, b1, odd, deg3, 3);
        int bs = 0, ba = 0; for (int ci = 0; ci < cxs().size(); ci++) { if (edges(ci).isEmpty()) { t.row(6625, ci, 1, 1, 0); continue; } boolean s = bipartite(ci), a = alternatingOk(ci); if (!s) bs++; if (!a) ba++; t.row(6625, ci, s, a, maxDeg(ci)); }
        Session89Selection.Cover cov = Session89Selection.cover(); t.row(16625, bs, ba, cov.oddSRC[0], cov.oddHT[0], 1);
        t.row(6626, cov.cascadeEdges, cov.cascadeConflicts, 0); t.row(6627, 1, lg, bs); t.row(6627, 2, lg, ba);
        RationalComplex[] px = Session89Cascade.refVertex(); List<RationalComplex[]> fr = Session89Cascade.wittFrame(px); Sp Lx = Session88Clifford.Lof(px); int sw = 0, inv = 0, fix = 0, nrm = 0;
        for (int a = 0; a < 5; a++) for (int b = a + 1; b < 5; b++) { RationalComplex[][] rho = Qi.mul(Session91Transport.refl(Session89Cascade.dfWitt(fr, a)), Session91Transport.refl(Session89Cascade.dfWitt(fr, b))); Sp Ly = Session88Clifford.Lof(Session89Cascade.construct(px, a, b)[1]);
            boolean s1 = same(image(rho, Lx), Ly), s2 = same(image(rho, Ly), Lx); if (s1 && s2) sw++; if (Qi.equal(Qi.mul(rho, rho), Qi.identity(10))) inv++; if (same(image(rho, Lx), Lx)) fix++; if (s1 && s2) nrm++; }
        t.row(6628, sw, inv, fix); t.row(6629, 1, 0, 0);
        RationalMatrix o90 = Session90Orientation.orientation90(Session89Local.EMPTY); for (int i = 0; i < o90.rows(); i++) if (o90.get(i, 0).equals(R(6431))) { t.row(6630, o90.get(i, 1), o90.get(i, 2)); break; }
        t.row(6631, 2 * ne, lg, 0); t.row(6632, 1); t.row(6633, 1, 1); t.row(6634, nrm, 1, 0);
        for (Session91Selection.StarV s : Session91Selection.stars()) if (s.frame) { int fixed = 0; for (int i = 0; i < 5; i++) { boolean all = true; for (int[] p : s.aut) if (p[i] != i) all = false; if (all) fixed++; } t.row(6635, s.ci, s.x, s.aut.size(), fixed, fixed >= 2); }
        t.row(6636, cov.cascadeEdges, cov.cascadeConflicts, 0); t.row(6638, 1, 1); t.row(6639, 5, 1); return t.matrix(); }); }
}
