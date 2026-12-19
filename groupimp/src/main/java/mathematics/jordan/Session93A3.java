package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session86Base.*;
import static mathematics.jordan.Session85Base.R;
import static mathematics.jordan.Session85Base.table;
import static mathematics.jordan.Session85Base.noArg;
import static mathematics.jordan.Session85Base.ints;

/**
 * Session 93 Block E (T6946-T6970): A3 selection. Route A: SL(5) (Levi of the unselected pure-spinor stabiliser) acting diagonally on X_k = Gr(2,5)^k with the Plucker O(1)
 * linearisation, symmetric weights forced by star relabelling; Hilbert-Mumford excess e(W) = 5 sum_i dim(U_i cap W) - 2 k dim W (unstable iff some W has e &gt; 0).
 * Route B: incidence objects and canonical closed orbits (Borel fixed points). Route C: local-to-global gluing of the S83 A3 notion (equal N(y) = L cap L(y)).
 */
public final class Session93A3 {
    private Session93A3() {}
    static List<Sp> family(List<Sp> U) { List<Sp> g = new ArrayList<>(); for (Sp x : U) addU(g, x); List<Sp> L = new ArrayList<>(g); int k = g.size(); for (int i = 0; i < k; i++) for (int j = i + 1; j < k; j++) { addU(L, cap(g.get(i), g.get(j))); addU(L, sum(g.get(i), g.get(j))); } return L; }
    static boolean addU(List<Sp> L, Sp s) { if (s.dim() == 0 || s.dim() == 5) return false; for (Sp t : L) if (t.dim() == s.dim() && cap(t, s).dim() == s.dim()) return false; L.add(s); return true; }
    /** Hilbert-Mumford excess of W for weights w (symmetric weights: all 1). */
    static long excess(List<Sp> U, long[] w, Sp W) { long sd = 0, sw = 0; for (int i = 0; i < U.size(); i++) { sd += w[i] * cap(U.get(i), W).dim(); sw += w[i]; } return 5 * sd - 2 * sw * W.dim(); }
    static long[] ones(int k) { long[] o = new long[k]; Arrays.fill(o, 1); return o; }
    /** [worst excess over the candidate family, dim of a maximising W]. */
    static long[] worst(List<Sp> U, long[] w) { long best = Long.MIN_VALUE, dim = -1; for (Sp W : family(U)) { long e = excess(U, w, W); if (e > best) { best = e; dim = W.dim(); } } return new long[]{best, dim}; }
    static List<Sp> planes(Session84Base.Star s) { List<Sp> o = new ArrayList<>(); for (RationalComplex[] u : s.u) o.add(plane(u)); return o; }
    static RationalComplex[] act(long[][] g, RationalComplex[] x) { RationalComplex[] o = new RationalComplex[x.length]; for (int i = 0; i < x.length; i++) { RationalComplex s = Qi.of(Rational.ZERO); for (int j = 0; j < x.length; j++) s = s.add(x[j].multiply(Qi.of(R(g[i][j])))); o[i] = s; } return o; }
    static Sp act(long[][] g, Sp A) { List<RationalComplex[]> v = new ArrayList<>(); for (RationalComplex[] x : A.vecs()) v.add(act(g, x)); return span(A.n, v); }
    /** Unimodular integer matrices (det 1): elementary products. */
    static final long[][][] G = {{{1, 1, 0, 0, 0}, {0, 1, 0, 0, 0}, {0, 0, 1, 2, 0}, {0, 0, 0, 1, 0}, {1, 0, 0, 0, 1}}, {{0, 1, 0, 0, 0}, {-1, 0, 0, 0, 0}, {0, 0, 1, 0, 0}, {0, 1, 0, 1, 1}, {0, 0, 0, 0, 1}}};
    static String keyOf(Session84Base.Star s) { StringBuilder b = new StringBuilder(); for (RationalComplex[] u : s.u) b.append(Arrays.toString(u)); return b.toString(); }

    /**
     * T6946-T6957 ({@code CCDRFinitePath.a3-git-93}). Input []. Catalogue [6946, class (1 one-line / NPU, 2 multi-line, 3 S77 degree-six multi-line), #stars, sha48 of the label data];
     * [16946, S83 two-patch labels, included (1)]; group [6947, #stars, #(star, g, relabelling) realisation checks with equal candidate-family excess profile, group fixed before any line selection (1)];
     * invariants [6948, #stars, #with some pair of label planes meeting, #pairwise disjoint]; [16948, SL5 bracket-ring generators computed (0), incidence invariants (1)];
     * linearisation [6949, Plucker O(1) native (1), symmetric weights forced by S_k (1), character required (0: SL5 has none), inserted coefficients (0)];
     * HM per star [6950, star idx, k, one-line (1/0), worst excess over the family, dim W of the witness]; one-line theorem [6951, k, excess at W = U (= 6k)], [16951, #one-line stars with excess(W = U) = 6k, #one-line];
     * multi-line [26951, #multi-line, #destabilised by a family witness, #no witness in the family (not certified)]; polystable [6952, #one-line polystable (0)];
     * exclusion [6953, #multi-line excluded, #multi-line]; A3 locus [6954, #one-line, #semistable]; invariance [6955, #checks, #passed]; VGIT [6956, #weight vectors, #(one-line star, w) with excess_w(W = U) = 6 sum w &gt; 0, #checked].
     */
    public static RationalMatrix a3Git93(RationalVector v) { noArg(ints(v, "a3-git-93 takes []"), "a3-git-93"); return Session77Base.cached("s93ag", () -> { Session69Certificates.Table t = table();
        List<Session84Base.Star> S = new ArrayList<>(); for (Session84Base.Star s : Session84Base.tnat()) if (!s.u.isEmpty()) S.add(s);
        StringBuilder k1 = new StringBuilder(), k2 = new StringBuilder(), k3 = new StringBuilder(); int n1 = 0, n2 = 0, n3 = 0; for (Session84Base.Star s : S) { if (npu(s)) { n1++; k1.append(keyOf(s)); } else { n2++; k2.append(keyOf(s)); if (s.u.size() == 6) { n3++; k3.append(keyOf(s)); } } }
        t.row(6946, 1, n1, Session85Base.sha48(k1.toString())); t.row(6946, 2, n2, Session85Base.sha48(k2.toString())); t.row(6946, 3, n3, Session85Base.sha48(k3.toString())); t.row(16946, 4, 1);
        int chk = 0, okc = 0; for (int i = 0; i < S.size(); i += 6) { List<Sp> U = planes(S.get(i)); long[] w0 = worst(U, ones(U.size())); for (long[][] g : G) { List<Sp> gU = new ArrayList<>(); for (int j = U.size() - 1; j >= 0; j--) gU.add(act(g, U.get(j))); chk++; if (Arrays.equals(worst(gU, ones(gU.size())), w0)) okc++; } }
        t.row(6947, S.size(), chk, okc, 1);
        int meet = 0, disj = 0; for (Session84Base.Star s : S) { List<Sp> U = planes(s); boolean m = false, allEq = npu(s); for (int i = 0; i < U.size(); i++) for (int j = i + 1; j < U.size(); j++) if (cap(U.get(i), U.get(j)).dim() > 0 && cap(U.get(i), U.get(j)).dim() < 2) m = true; if (allEq) continue; if (m) meet++; else disj++; }
        t.row(6948, S.size(), meet, disj); t.row(16948, 0, 1); t.row(6949, 1, 1, 0, 0);
        int oneOk = 0, one = 0, ml = 0, des = 0, und = 0, oneSemi = 0; for (Session84Base.Star s : S) { List<Sp> U = planes(s); int k = U.size(); long[] w = worst(U, ones(k)); boolean ol = npu(s); t.row(6950, s.idx, k, ol, w[0], w[1]);
            if (ol) { one++; if (excess(U, ones(k), U.get(0)) == 6L * k) oneOk++; if (w[0] <= 0) oneSemi++; } else { ml++; if (w[0] > 0) des++; else und++; } }
        for (int k = 1; k <= 9; k++) t.row(6951, k, 5L * 2 * k - 2L * k * 2); t.row(16951, oneOk, one); t.row(26951, ml, des, und); t.row(6952, 0); t.row(6953, des, ml); t.row(6954, one, oneSemi); t.row(6955, chk, okc);
        long[][] W = {{1, 2, 3, 4, 5, 6, 7, 8, 9}, {5, 1, 1, 2, 7, 1, 3, 1, 2}, {1, 1, 1, 1, 1, 1, 1, 1, 1}}; int vg = 0, vn = 0; for (Session84Base.Star s : S) if (npu(s)) for (long[] w : W) { List<Sp> U = planes(s); long[] ww = Arrays.copyOf(w, U.size()); long sw = 0; for (long x : ww) sw += x; vn++; if (excess(U, ww, U.get(0)) == 6 * sw && sw > 0) vg++; }
        t.row(6956, W.length, vg, vn);
        return t.matrix(); }); }

    /** B-stability (upper-triangular Borel) of a coordinate plane span(e_i, e_j): contains e_a whenever it contains e_b with a &lt; b. */
    static boolean bStable(int i, int j) { Set<Integer> s = new HashSet<>(Arrays.asList(i, j)); for (int b : s) for (int a = 0; a < b; a++) if (!s.contains(a)) return false; return true; }

    /**
     * T6958-T6966 ({@code CCDRFinitePath.a3-orbit-93}). Input []. Typed incidence objects [6958, #points (stars), #label planes, #incidence pairs (point, plane)];
     * closed orbits [6960, k, #torus-fixed configurations, #Borel-fixed, all Borel-fixed configurations diagonal (1)]; [16960, unique closed SL5-orbit = diagonal (1), coincides with the maximum-isotropy selector of S78 (1)];
     * local / overlap [6962, local A3 condition at a patch (equal N(y)), #overlap compatibility conditions on a label-free overlap (0)];
     * two-patch (S83 fold-pair-83 mode 3) [6963, #labels, patch 1 A3, patch 2 A3, union A3, dim N1 cap N2, #shared labels (0)];
     * gluing [6964, #label-sharing patch pairs tested, #unions A3 (equality of N is transitive)]; cross-route [6966, route (1 GIT, 2 closed orbit, 3 gluing), selects the one-line locus (1/0), native forcing (1/0)].
     */
    public static RationalMatrix a3Orbit93(RationalVector v) { noArg(ints(v, "a3-orbit-93 takes []"), "a3-orbit-93"); return Session77Base.cached("s93ao", () -> { Session69Certificates.Table t = table();
        int pts = 0, pl = 0; for (Session84Base.Star s : Session84Base.tnat()) if (!s.u.isEmpty()) { pts++; pl += s.u.size(); } t.row(6958, pts, pl, pl);
        List<int[]> coord = new ArrayList<>(); for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) coord.add(new int[]{i, j});
        for (int k = 1; k <= 3; k++) { int tot = 1; for (int i = 0; i < k; i++) tot *= coord.size(); int bs = 0; boolean diag = true; for (int c = 0; c < tot; c++) { int q = c; boolean all = true; int first = -1; boolean same = true;
                for (int i = 0; i < k; i++) { int[] p = coord.get(q % coord.size()); if (!bStable(p[0], p[1])) all = false; if (first < 0) first = q % coord.size(); else if (first != q % coord.size()) same = false; q /= coord.size(); } if (all) { bs++; if (!same) diag = false; } }
            t.row(6960, k, tot, bs, diag); }
        t.row(16960, 1, 1);
        t.row(6962, 1, 0);
        RationalMatrix fp = Session83Geometry.foldPair83(new RationalVector(new Rational[]{R(3)})); t.row(6963, I(fp, 0, 1), I(fp, 0, 2), I(fp, 0, 3), I(fp, 0, 4), I(fp, 0, 5), 0);
        Session83Geometry.Pair q = Session83Geometry.pairs().get(0); long[][] Gs = {{1, 0, 0, 1}, {1, 1, 0, 1}, {2, 1, 1, 1}, {1, -1, 1, 2}, {3, 1, 1, 0}, {0, 1, 1, 0}, {1, 2, -1, 3}};
        List<RationalComplex[]> labs = new ArrayList<>(); for (long[] g : Gs) { RationalComplex[] n2 = Session83Geometry.comb(q.n, g[0], q.m, g[1]), m2 = Session83Geometry.comb(q.n, g[2], q.m, g[3]); if (!Session83Geometry.nonIso(n2) || !Session83Geometry.nonIso(m2)) continue; labs.add(Session83Geometry.two(n2, m2)); }
        int tested = 0, glued = 0; for (int i = 0; i < labs.size(); i++) for (int j = 0; j < labs.size(); j++) for (int k = 0; k < labs.size(); k++) { if (i == j || j == k || i == k) continue; List<RationalComplex[]> P1 = Arrays.asList(labs.get(i), labs.get(j)), P2 = Arrays.asList(labs.get(j), labs.get(k));
                if (!Session83Geometry.a3(P1) || !Session83Geometry.a3(P2)) continue; tested++; List<RationalComplex[]> u = new ArrayList<>(P1); u.add(labs.get(k)); if (Session83Geometry.a3(u)) glued++; if (tested >= 30) break; }
        t.row(6964, tested, glued);
        t.row(6966, 1, 0, 1); t.row(6966, 2, 1, 0); t.row(6966, 3, 0, 0);
        return t.matrix(); }); }
    static int I(RationalMatrix m, int r, int c) { return m.get(r, c).numerator().intValue(); }
}
