package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 80 Block B (T4676-T4705; PR-DSTRAT-1, AD-23): the structural / orbit-type stratification of vertex stars ([x_v], S_v) in full W.
 * <p>All computations are exact (Q(i)) and use the registered Session 69-79 builders: W (16 weight vectors of multiplicity one), q / B, k = so(10)+u(1),
 * the torus t_so10 and the A0 weights (Session 79 global-group data). Nothing about the Standard Model is typed in: the line l = span(e1, e2) and its
 * stabiliser enter only as the comparator representative computed by the Session 73-79 frame.
 * <ul>
 * <li>Weyl group W(D5) on the weight indices, derived from the epsilon-coordinates of the W weights with respect to the A0 weights (no hardcoded table).</li>
 * <li>Fano varieties F_k of pure k-subspaces: complex orbit dimension (so(10)_C) versus Zariski tangent dimension at every torus-fixed point (Borel fixed-point
 * completeness criterion of PR-DSTRAT-1).</li>
 * <li>Marked pairs ([p], S) and the torus-stable star spans (p, J), J a subset of the 10 B-orthogonal neighbours of p.</li>
 * <li>Per-stratum comparator package P1-P7 and the invariance argument that determines Sigma_SM over all of U80.</li>
 * </ul>
 */
public final class Session80Strata {
    private Session80Strata() {}

    // ------------------------------------------------------------------------------------------------------------------------------ base data
    static List<RationalComplex[]> W() { return Session79Selection.W(); }
    static boolean[][] Z() { return Session79Selection.zeroGraph(); }
    static int i0() { return Session79Selection.idx(F().e1); }
    static int i8() { return Session79Selection.idx(F().e2); }
    static List<RationalComplex[][]> so10() { return F().h.so10; }
    static List<RationalComplex[][]> kk() { return F().c.k; }

    /** Change of basis to the weight basis: Y = P^{-1} X P with P = [w_0 .. w_15]. */
    static final class Basis { RationalComplex[][] P, Pinv; List<RationalComplex[][]> soY = new ArrayList<>(), kY = new ArrayList<>(); IdentityHashMap<RationalComplex[][], RationalComplex[][]> kMap = new IdentityHashMap<>(); RationalComplex[][][][] Bw; }
    static Basis basis() { return Session78Base.memo("s80basis", () -> { Basis b = new Basis(); b.P = Qi.columns(W(), 16); b.Pinv = Session72Selection.inverse(b.P);
        for (RationalComplex[][] X : so10()) b.soY.add(Qi.mul(Qi.mul(b.Pinv, X), b.P));
        for (RationalComplex[][] X : kk()) { RationalComplex[][] Y = Qi.mul(Qi.mul(b.Pinv, X), b.P); b.kY.add(Y); b.kMap.put(X, Y); }
        b.Bw = new RationalComplex[16][16][][]; List<RationalComplex[]> w = W(); for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) b.Bw[i][j] = new RationalComplex[][]{B(w.get(i), w.get(j))};
        return b; }); }
    static RationalComplex[] Bw(int i, int j) { return basis().Bw[i][j][0]; }

    // ------------------------------------------------------------------------------------------------------------------------------ Weyl group
    static final class Weyl { Rational[][] eps; List<int[]> perms = new ArrayList<>(); boolean halfIntegral = true; int a0Weights; }
    static Weyl weyl() { return Session78Base.memo("s80weyl", () -> { Weyl y = new Weyl(); Session79Group.Data D = Session79Group.data(); List<RationalComplex[]> w = W();
        Rational[][] wt = new Rational[16][]; for (int i = 0; i < 16; i++) wt[i] = Session79Group.weightOfVector(D.tso, w.get(i));
        List<Rational[]> eps = new ArrayList<>(); y.a0Weights = D.wSoA.size();
        for (Rational[] a : D.wSoA) { boolean seen = false; for (Rational[] e : eps) if (Arrays.equals(e, a) || Arrays.equals(e, Session79Group.neg(a))) seen = true; if (!seen) eps.add(a); }
        need(eps.size() == 5, "five epsilon directions");
        y.eps = new Rational[16][]; for (int i = 0; i < 16; i++) { y.eps[i] = solve(eps, wt[i]); for (Rational c : y.eps[i]) if (!(c.equals(Rational.of(1, 2)) || c.equals(Rational.of(-1, 2)))) y.halfIntegral = false; }
        need(y.halfIntegral, "W weights are (+-1/2)^5 in epsilon coordinates");
        Map<String, Integer> at = new HashMap<>(); for (int i = 0; i < 16; i++) at.put(Arrays.toString(y.eps[i]), i);
        for (int[] pm : permutations(5)) for (int s = 0; s < 32; s++) { if (Integer.bitCount(s) % 2 != 0) continue; int[] g = new int[16];
            for (int i = 0; i < 16; i++) { Rational[] v = new Rational[5]; for (int m = 0; m < 5; m++) { Rational c = y.eps[i][pm[m]]; v[m] = ((s >> m) & 1) == 1 ? c.negate() : c; } Integer j = at.get(Arrays.toString(v)); need(j != null, "Weyl image is a W weight"); g[i] = j; }
            y.perms.add(g); }
        return y; }); }
    /** Solve sum c_m eps_m = target (5 x 5 rational). */
    static Rational[] solve(List<Rational[]> cols, Rational[] t) { int n = cols.size(), d = t.length; Rational[][] a = new Rational[d][n + 1];
        for (int r = 0; r < d; r++) { for (int c = 0; c < n; c++) a[r][c] = cols.get(c)[r]; a[r][n] = t[r]; }
        int row = 0; int[] piv = new int[n]; Arrays.fill(piv, -1);
        for (int c = 0; c < n && row < d; c++) { int p = -1; for (int r = row; r < d; r++) if (a[r][c].signum() != 0) { p = r; break; } if (p < 0) continue; Rational[] tmp = a[p]; a[p] = a[row]; a[row] = tmp;
            Rational inv = Rational.ONE.divide(a[row][c]); for (int k = c; k <= n; k++) a[row][k] = a[row][k].multiply(inv);
            for (int r = 0; r < d; r++) if (r != row && a[r][c].signum() != 0) { Rational f = a[r][c]; for (int k = c; k <= n; k++) a[r][k] = a[r][k].subtract(f.multiply(a[row][k])); } piv[c] = row++; }
        Rational[] x = new Rational[n]; for (int c = 0; c < n; c++) { need(piv[c] >= 0, "independent epsilon basis"); x[c] = a[piv[c]][n]; }
        for (int r = row; r < d; r++) need(a[r][n].signum() == 0, "consistent"); return x; }
    static List<int[]> permutations(int n) { List<int[]> o = new ArrayList<>(); perm(new int[n], new boolean[n], 0, o); return o; }
    static void perm(int[] a, boolean[] used, int k, List<int[]> o) { if (k == a.length) { o.add(a.clone()); return; } for (int i = 0; i < a.length; i++) if (!used[i]) { used[i] = true; a[k] = i; perm(a, used, k + 1, o); used[i] = false; } }
    /** Canonical key of an index set (or a marked pair) under the Weyl group: lexicographically smallest image. */
    static String canon(int mark, Collection<Integer> set) { String best = null; for (int[] g : weyl().perms) { TreeSet<Integer> im = new TreeSet<>(); for (int i : set) im.add(g[i]); String k = (mark < 0 ? "" : g[mark] + "|") + im; if (best == null || k.compareTo(best) < 0) best = k; } return best; }

    // ------------------------------------------------------------------------------------------------------------------------------ cliques (torus-fixed pure subspaces)
    static List<List<Integer>> cliques(int k) { return Session78Base.memo("s80cl" + k, () -> { List<List<Integer>> o = new ArrayList<>(); grow(new ArrayList<>(), 0, k, o); return o; }); }
    static void grow(List<Integer> cur, int from, int k, List<List<Integer>> o) { if (cur.size() == k) { o.add(new ArrayList<>(cur)); return; } boolean[][] z = Z();
        for (int v = from; v < 16; v++) { boolean ok = true; for (int u : cur) if (!z[u][v]) { ok = false; break; } if (!ok) continue; cur.add(v); grow(cur, v + 1, k, o); cur.remove(cur.size() - 1); } }
    static boolean maximalClique(Collection<Integer> c) { boolean[][] z = Z(); for (int u = 0; u < 16; u++) { if (c.contains(u)) continue; boolean ext = true; for (int i : c) if (!z[u][i]) ext = false; if (ext) return false; } return true; }
    static boolean isClique(Collection<Integer> c) { boolean[][] z = Z(); for (int i : c) for (int j : c) if (i != j && !z[i][j]) return false; return true; }

    // ------------------------------------------------------------------------------------------------------------------------------ complex stabilisers, orbit and tangent dimensions
    /** Rank of c -> (sum c_j Y_j restricted to rows outside I, columns in I) plus, for mark >= 0, rows != mark in column mark: the complex orbit dimension of span(I) (resp. of ([w_mark], span(I))). */
    static int orbitDimT(Collection<Integer> I, int mark) { List<RationalComplex[][]> Y = basis().soY; List<RationalComplex[]> rows = new ArrayList<>();
        for (int r = 0; r < 16; r++) { if (I.contains(r)) continue; for (int c : I) { RationalComplex[] row = new RationalComplex[Y.size()]; boolean any = false; for (int j = 0; j < Y.size(); j++) { row[j] = Y.get(j)[r][c]; any |= !Qi.isZero(row[j]); } if (any) rows.add(row); } }
        if (mark >= 0) for (int r = 0; r < 16; r++) { if (r == mark) continue; RationalComplex[] row = new RationalComplex[Y.size()]; boolean any = false; for (int j = 0; j < Y.size(); j++) { row[j] = Y.get(j)[r][mark]; any |= !Qi.isZero(row[j]); } if (any) rows.add(row); }
        return rows.isEmpty() ? 0 : Qi.rank(rows.toArray(new RationalComplex[0][])); }
    /** Complex orbit dimension of ([p], S) for a general subspace S (weight coordinates, columns) containing the weight vector p = e_mark. */
    static int orbitDimGeneral(List<RationalComplex[]> S, int mark) { List<RationalComplex[][]> Y = basis().soY; List<RationalComplex[]> ann = Qi.kernel(Qi.transpose(Qi.columns(S, 16))); List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[] f : ann) for (RationalComplex[] s : S) { RationalComplex[] row = new RationalComplex[Y.size()]; for (int j = 0; j < Y.size(); j++) row[j] = Qi.dot(f, Qi.apply(Y.get(j), s)); rows.add(row); }
        for (int r = 0; r < 16; r++) { if (r == mark) continue; RationalComplex[] row = new RationalComplex[Y.size()]; for (int j = 0; j < Y.size(); j++) row[j] = Y.get(j)[r][mark]; rows.add(row); }
        return Qi.rank(rows.toArray(new RationalComplex[0][])); }
    /** Zariski tangent dimension of the Fano variety of pure |I|-subspaces at span(I): phi in Hom(P, W/P) with B(x, phi y) + B(phi x, y) = 0. */
    static int fanoTangent(List<Integer> I) { int k = I.size(); List<Integer> comp = new ArrayList<>(); for (int c = 0; c < 16; c++) if (!I.contains(c)) comp.add(c); int m = comp.size(), N = k * m; List<RationalComplex[]> rows = new ArrayList<>();
        for (int a = 0; a < k; a++) for (int b = a; b < k; b++) for (int comp10 = 0; comp10 < 10; comp10++) { RationalComplex[] row = Qi.zeros(N); boolean any = false;
            for (int ci = 0; ci < m; ci++) { RationalComplex x = Bw(I.get(a), comp.get(ci))[comp10]; if (!Qi.isZero(x)) { row[b * m + ci] = row[b * m + ci].add(x); any = true; } RationalComplex y = Bw(comp.get(ci), I.get(b))[comp10]; if (!Qi.isZero(y)) { row[a * m + ci] = row[a * m + ci].add(y); any = true; } }
            if (any) rows.add(row); }
        return N - (rows.isEmpty() ? 0 : Qi.rank(rows.toArray(new RationalComplex[0][]))); }
    /** Tangent dimension of the variety of marked pairs ([p] in P(S), S pure) at (w_mark, span(I)): tangent of F_k plus the tangent of P(S) at the point (k - 1). */
    static int pairTangent(List<Integer> I) { return fanoTangent(I) + I.size() - 1; }

    // ------------------------------------------------------------------------------------------------------------------------------ compact stabilisers and the comparator package
    /** Real subalgebra of k stabilising [w_mark] and span(I) (computed in the weight basis). */
    static List<RationalComplex[][]> stabK(Collection<Integer> I, int mark) { Basis b = basis(); List<Integer> In = new ArrayList<>(I);
        return Session71Lie.combine(kk(), Session71Lie.realKernel(kk(), a -> { RationalComplex[][] Y = b.kMap.get(a); List<RationalComplex> o = new ArrayList<>();
            for (int r = 0; r < 16; r++) { if (In.contains(r)) continue; for (int c : In) o.add(Y[r][c]); }
            if (mark >= 0) for (int r = 0; r < 16; r++) if (r != mark) o.add(Y[r][mark]);
            return o.toArray(new RationalComplex[0]); })); }
    /** Package P1-P7 of a stratum: [dim h, dim centre, dim [h,h], dim End_h0(W), dim Hom_h0(W,W*), Tr_W nonzero on h (scalar present), cubic anomaly of h0 zero, cubic anomaly of h zero]. */
    static int[] pkg(Collection<Integer> I, int mark) { List<RationalComplex[][]> h = stabK(I, mark), h0 = Session71Lie.traceless(h); Session79Group.Data D = Session79Group.data();
        boolean torus = true; for (RationalComplex[][] H : D.tso) if (!Session78Base.inSpan(h0, H)) torus = false; need(torus, "torus-stable stratum: t_so10 inside h0");
        int z = dim(Session78Base.centraliser(h, h)), der = dim(Session78Base.basisOf(Session78Base.brackets(h, h))), com = Session77Spine.commutantW(h0);
        int hom = 0; Weyl y = weyl(); for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) { boolean opp = true; for (int m = 0; m < 5; m++) if (!y.eps[i][m].equals(y.eps[j][m].negate())) opp = false; if (opp) hom++; }
        boolean tr = false; for (RationalComplex[][] X : h) if (!Qi.isZero(Qi.trace(X))) tr = true;
        return new int[]{dim(h), z, der, com, hom, tr ? 1 : 0, cubicZero(false) ? 1 : 0, (!tr && cubicZero(false)) ? 1 : 0}; }
    /** Cubic and linear anomaly of W on the torus t_so10 (or the full torus of k when withScalar): all coefficients of Tr_W(H) and Tr_W(H^3) as polynomials. By Chevalley restriction this decides vanishing on so(10). */
    static boolean cubicZero(boolean withScalar) { return Session78Base.memo("s80cubic" + withScalar, () -> { Session79Group.Data D = Session79Group.data(); List<RationalComplex[][]> t = new ArrayList<>(D.tso);
        if (withScalar) for (RationalComplex[][] H : D.tk) if (!Session78Base.inSpan(t, H)) t.add(H);
        List<Rational[]> wt = new ArrayList<>(); for (RationalComplex[] w : W()) wt.add(Session79Group.weightOfVector(t, w)); int r = t.size(); boolean zero = true;
        for (int a = 0; a < r; a++) { Rational s = Rational.ZERO; for (Rational[] l : wt) s = s.add(l[a]); if (s.signum() != 0) zero = false; }
        for (int a = 0; a < r; a++) for (int b = a; b < r; b++) for (int c = b; c < r; c++) { Rational s = Rational.ZERO; for (Rational[] l : wt) s = s.add(l[a].multiply(l[b]).multiply(l[c])); if (s.signum() != 0) zero = false; }
        return zero; }); }
    /** Is there a simple cycle of length n (n >= 3, distinct labels, consecutive B-orthogonal) inside the vertex set vs of the zero graph? */
    static boolean simpleCycle(List<Integer> vs, int n) { for (int s = 0; s < vs.size(); s++) { int[] path = new int[n]; path[0] = vs.get(s); if (dfs(vs, path, 1, n, s)) return true; } return false; }
    static boolean dfs(List<Integer> vs, int[] path, int k, int n, int minIdx) { boolean[][] z = Z(); if (k == n) return z[path[n - 1]][path[0]];
        for (int t = minIdx + 1; t < vs.size(); t++) { int u = vs.get(t); if (!z[path[k - 1]][u]) continue; boolean used = false; for (int q = 0; q < k; q++) if (path[q] == u) used = true; if (used) continue; path[k] = u; if (dfs(vs, path, k + 1, n, minIdx)) return true; } return false; }
    /** A closed walk with consecutive distinct B-orthogonal labels visiting every vertex of vs exists iff the induced zero graph is connected with an edge (doubled spanning tree). */
    static boolean closedCover(List<Integer> vs) { boolean[][] z = Z(); Set<Integer> seen = new HashSet<>(); Deque<Integer> st = new ArrayDeque<>(); st.push(vs.get(0)); seen.add(vs.get(0));
        while (!st.isEmpty()) { int u = st.pop(); for (int w : vs) if (z[u][w] && seen.add(w)) st.push(w); } return seen.size() == vs.size() && vs.size() >= 2; }
    /** Dimension of the image of Stab_{so10_C}([w_p]) in pgl(K_p / C w_p) (operators on the 10 neighbour weight lines modulo scalars): bounds the orbit dimension on Grassmannians of K_p / p. */
    static int leviImage(int p) { List<RationalComplex[][]> Y = basis().soY; List<Integer> nb = nbrs(p); List<RationalComplex[]> rows = new ArrayList<>();
        for (int r = 0; r < 16; r++) { if (r == p) continue; RationalComplex[] row = new RationalComplex[Y.size()]; for (int j = 0; j < Y.size(); j++) row[j] = Y.get(j)[r][p]; rows.add(row); }
        List<RationalComplex[]> stab = Qi.kernel(rows.toArray(new RationalComplex[0][])); int n = nb.size(); List<RationalComplex[]> img = new ArrayList<>();
        for (RationalComplex[] c : stab) { RationalComplex[] f = Qi.zeros(n * n); for (int j = 0; j < Y.size(); j++) { if (Qi.isZero(c[j])) continue; for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) f[a * n + b] = f[a * n + b].add(c[j].multiply(Y.get(j)[nb.get(a)][nb.get(b)])); } img.add(f); }
        int withScalar; RationalComplex[] id = Qi.zeros(n * n); for (int a = 0; a < n; a++) id[a * n + a] = Qi.ONE; List<RationalComplex[]> img2 = new ArrayList<>(img); img2.add(id); withScalar = Qi.rank(img2.toArray(new RationalComplex[0][]));
        return withScalar - 1; }
    static List<Integer> list(int... a) { List<Integer> o = new ArrayList<>(); for (int x : a) o.add(x); return o; }
    static List<Integer> nbrs(int i) { List<Integer> o = new ArrayList<>(); boolean[][] z = Z(); for (int j = 0; j < 16; j++) if (j != i && z[i][j]) o.add(j); return o; }

    /** Torus-stable star spans (p = w_i, J subset of N(i)): Weyl-orbit representatives with (i0, J), J encoded as a bitmask over nbrs(i0). */
    static final class TS { int mask, size, rank, edgesInJ, orbit; boolean pure; String key; List<Integer> I; }
    static List<TS> tsStrata() { return Session78Base.memo("s80ts", () -> { int p = i0(); List<Integer> nb = nbrs(p); boolean[][] z = Z(); Map<String, TS> rep = new LinkedHashMap<>();
        for (int mask = 0; mask < (1 << nb.size()); mask++) { List<Integer> I = new ArrayList<>(); I.add(p); for (int b = 0; b < nb.size(); b++) if (((mask >> b) & 1) == 1) I.add(nb.get(b));
            String key = canon(p, I); TS t = rep.get(key); if (t == null) { t = new TS(); t.mask = mask; t.key = key; t.I = I; t.rank = I.size(); t.pure = isClique(I); int e = 0; for (int a = 1; a < I.size(); a++) for (int c = a + 1; c < I.size(); c++) if (z[I.get(a)][I.get(c)]) e++; t.edgesInJ = e; rep.put(key, t); } t.orbit++; }
        List<TS> o = new ArrayList<>(rep.values()); o.sort(Comparator.comparingInt((TS t) -> t.rank).thenComparingInt(t -> t.edgesInJ).thenComparing(t -> t.key)); return o; }); }

    /**
     * T4676-T4690 ({@code CCDRFinitePath.dstrat-orbits-80}; PR-DSTRAT-1). Input [mode].
     * <pre>
     * mode 0 (T4676, T4681-T4684, T4689, T4690): Fano varieties F_k of pure k-subspaces, k = 1..5:
     *        [4681, k, #torus-fixed points (k-cliques), #Weyl orbits, flag(every orbit: complex orbit dim = Zariski tangent dim), flag(Weyl group: 1920 elements, W weights (+-1/2)^5)]
     *        14681: per orbit [k, j, orbit size, complex orbit dim, tangent dim, flag(clique maximal)]
     * mode 1 (T4679, T4685-T4687, T4689): marked pairs ([p], S pure): [4685, k, #torus-fixed pairs, #Weyl orbits, flag(all: pair orbit dim = pair tangent dim)]
     *        14685: per pair orbit [k, j, orbit size, pair orbit dim, F_k orbit dim, flag(Stab(S) transitive on P(S): difference = k - 1)]
     * mode 2 (T4677, T4683, T4688): star-rank theorem and the torus-stable star class (24677: [link size n, max star rank over simple cycles / closed covering walks, flag(= min(n + 1, 11))]):
     *        [4677, dim ker B(e1, .) (11), max star rank for every link size (11), #torus-stable star spans (p fixed: 2^10), #Weyl orbits (graph types), #pure, #non-pure, dim cone (affine), flag(cone homogeneous: orbit dim of [e1] = tangent dim)]
     *        14677: per type [index, rank, #edges of the zero graph inside J, pure flag, orbit size (of the 1024), complex orbit dim of (p, S), flag(S maximal pure)]
     * mode 3 (T4678): continuous moduli of non-pure spans at deterministic pseudo-random witnesses S (dim r) with e1 in S inside ker B(e1, .):
     *        14678: [r, dim of the ambient family (10 + (r-1)(11-r)), max complex orbit dim of ([e1], S) over the witnesses, upper bound for the generic moduli dimension (ambient - witness orbit),
     *                #witnesses, lower bound (dim Gr(r-1, 10) - dim image of Stab([e1]) in pgl(K/p)), flag(generic moduli dimension determined: lower = upper)]
     *        4678: [dim image of Stab_{so10_C}([e1]) in pgl(ker B(e1, .) / C e1), dim ker B(e1, .)]
     * </pre>
     */
    public static RationalMatrix dstratOrbits80(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..3]"); if (a[0] < 0 || a[0] > 3) throw MathFailure.invalid("mode 0..3");
        return cached("s80ds" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Weyl y = weyl();
            if (a[0] == 0) for (int k = 1; k <= 5; k++) { Map<String, List<List<Integer>>> orb = new TreeMap<>(); for (List<Integer> c : cliques(k)) orb.computeIfAbsent(canon(-1, c), q -> new ArrayList<>()).add(c);
                boolean all = true; int j = 0; List<Object[]> rows = new ArrayList<>();
                for (List<List<Integer>> o : orb.values()) { List<Integer> r = o.get(0); int od = orbitDimT(r, -1), td = fanoTangent(r); if (od != td) all = false; rows.add(new Object[]{k, j++, o.size(), od, td, maximalClique(r)}); }
                t.row(4681, k, cliques(k).size(), orb.size(), all, y.perms.size() == 1920 && y.halfIntegral); for (Object[] r : rows) t.row(14681, r); }
            else if (a[0] == 1) for (int k = 1; k <= 5; k++) { Map<String, List<Object[]>> orb = new TreeMap<>(); for (List<Integer> c : cliques(k)) for (int m : c) orb.computeIfAbsent(canon(m, c), q -> new ArrayList<>()).add(new Object[]{m, c});
                boolean all = true; int j = 0, np = 0; List<Object[]> rows = new ArrayList<>();
                for (List<Object[]> o : orb.values()) { np += o.size(); int m = (Integer) o.get(0)[0]; @SuppressWarnings("unchecked") List<Integer> c = (List<Integer>) o.get(0)[1]; int pd = orbitDimT(c, m), sd = orbitDimT(c, -1), td = pairTangent(c); if (pd != td) all = false;
                    rows.add(new Object[]{k, j++, o.size(), pd, sd, pd - sd == k - 1}); }
                t.row(4685, k, np, orb.size(), all); for (Object[] r : rows) t.row(14685, r); }
            else if (a[0] == 2) { int p = i0(); List<RationalComplex[]> w = W(); List<RationalComplex[]> Bimg = new ArrayList<>(); for (int j = 0; j < 16; j++) Bimg.add(Bw(p, j)); int rk = rank(Bimg, 10);
                List<TS> ts = tsStrata(); int pure = 0; for (TS s : ts) if (s.pure) pure++;
                int odCone = orbitDimT(list(p), -1), tdCone = fanoTangent(list(p));
                t.row(4677, 16 - rk, 16 - rk, 1 << nbrs(p).size(), ts.size(), pure, ts.size() - pure, tdCone + 1, odCone == tdCone);
                int j = 0; for (TS s : ts) t.row(14677, j++, s.rank, s.edgesInJ, s.pure, s.orbit, orbitDimT(s.I, p), s.pure && maximalClique(s.I));
                List<Integer> nb = nbrs(p); for (int n = 3; n <= 12; n++) { int best = n <= nb.size() ? (simpleCycle(nb, n) ? n : 0) + 1 : (closedCover(nb) ? nb.size() + 1 : 0); t.row(24677, n, best, best == Math.min(n + 1, 16 - rk)); } }
            else { int p = i0(); List<Integer> K = new ArrayList<>(); K.add(p); K.addAll(nbrs(p)); long seed = 80L; int levi = leviImage(p);
                for (int r = 3; r <= 11; r++) { int best = 0, amb = 10 + (r - 1) * (11 - r);
                    for (int wit = 0; wit < 3; wit++) { List<RationalComplex[]> S = new ArrayList<>(); S.add(Qi.unit(16, p));
                        for (int s = 1; s < r; s++) { RationalComplex[] x = Qi.zeros(16); for (int kk = 1; kk < K.size(); kk++) { seed = (seed * 6364136223846793005L + 1442695040888963407L); long c = ((seed >>> 33) % 7) - 3; x[K.get(kk)] = C(c); } S.add(x); }
                        need(rank(S, 16) == r, "witness rank"); best = Math.max(best, orbitDimGeneral(S, p)); }
                    int gr = (r - 1) * (11 - r), lower = Math.max(0, gr - levi), upper = amb - best; t.row(14678, r, amb, best, upper, 3, lower, lower == upper); }
                t.row(4678, levi, K.size()); }
            return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------------------------------------ Sigma_SM
    /** h(e1, l) = Stab_k([e1], l): the comparator stabiliser (g'' is its trace-free part; Session 79). */
    static List<RationalComplex[][]> hLine() { return Session78Base.memo("s80hline", () -> stabK(list(i0(), i8()), i0())); }
    /** Is span(I) invariant under every element of ops (weight basis via kMap)? */
    static boolean invariant(Collection<Integer> I, List<RationalComplex[][]> ops) { Basis b = basis(); for (RationalComplex[][] X : ops) { RationalComplex[][] Y = Qi.mul(Qi.mul(b.Pinv, X), b.P); for (int r = 0; r < 16; r++) { if (I.contains(r)) continue; for (int c : I) if (!Qi.isZero(Y[r][c])) return false; } } return true; }

    /**
     * T4680, T4698-T4702, T4714-T4716 ({@code CCDRFinitePath.sigma-sm-80}; PR-DSTRAT-1). Input [mode].
     * <pre>
     * mode 0 (T4698, T4699, T4714-T4716): property-by-stratum matrix on every torus-stable star type (index as in dstrat mode 2):
     *        14698: [index, rank, pure, P1 dim h, P2 dim centre, P3 dim [h,h], P4 dim End_h0(W), P5 dim Hom_h0(W, W*), P6a Tr_W nonzero on h (scalar u1 in h), P6b cubic anomaly of h0 zero, P6c anomaly of h zero, P7 package = line package]
     *        4698: [#types, #types with P5 = 0 (chiral), #types with P6b, #types with P6c, #types whose full package equals the line package, flag(so10 cubic and linear anomaly on W vanish), flag(k torus: anomaly nonzero)]
     * mode 1 (T4700-T4702): Sigma_SM over all of U80 by invariance: [4701, dim h(e1, l), #weights i with [w_i] h(e1,l)-invariant and pure, #h(e1,l)-invariant torus-stable spans S inside ker B(p, .) (over those p),
     *        #with Stab = h(e1,l) (Sigma_SM members), #Weyl types among them, flag(all are the line type), flag(Stab_k(l) acts on l through su(2): transitive on P(l)), dim of the image of Stab_k(l) in gl(l)]
     *        14701: per Sigma_SM candidate [p index, rank, flag(stab = h(e1,l)), flag(line type)]
     * </pre>
     */
    public static RationalMatrix sigmaSm80(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s80sg" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int p = i0();
            if (a[0] == 0) { List<TS> ts = tsStrata(); int[] line = pkg(list(p, i8()), p); String lineKey = canon(p, list(p, i8())); int chiral = 0, an0 = 0, an = 0, eq = 0, j = 0;
                for (TS s : ts) { int[] q = pkg(s.I, p); boolean same = Arrays.equals(q, line); if (q[4] == 0) chiral++; if (q[6] == 1) an0++; if (q[7] == 1) an++; if (same) eq++;
                    t.row(14698, j++, s.rank, s.pure, q[0], q[1], q[2], q[3], q[4], q[5], q[6], q[7], same && s.key.equals(lineKey) ? 1 : same ? 2 : 0); }
                t.row(4698, ts.size(), chiral, an0, an, eq, cubicZero(false), !cubicZero(true)); }
            else { List<RationalComplex[][]> h = hLine(); int pts = 0, inv = 0, mem = 0; Set<String> types = new TreeSet<>(); boolean allLine = true; String lineKey = canon(p, list(p, i8())); List<Object[]> rows = new ArrayList<>();
                for (int i = 0; i < 16; i++) { if (!invariant(list(i), h)) continue; pts++; List<Integer> nb = nbrs(i);
                    for (int mask = 0; mask < (1 << nb.size()); mask++) { List<Integer> I = new ArrayList<>(); I.add(i); for (int b = 0; b < nb.size(); b++) if (((mask >> b) & 1) == 1) I.add(nb.get(b)); if (!invariant(I, h)) continue; inv++;
                        List<RationalComplex[][]> st = stabK(I, i); if (dim(st) != dim(h)) continue; mem++; String key = canon(i, I); types.add(key); boolean isLine = key.equals(lineKey); if (!isLine) allLine = false; rows.add(new Object[]{i, I.size(), 1, isLine}); } }
                List<RationalComplex[][]> sl = Session71Lie.subspaceStabiliser(kk(), Session78Base.line()); // image in gl(l): restrict to l
                List<RationalComplex[]> l = Session78Base.line(); List<RationalComplex[][]> img = new ArrayList<>(); RationalComplex[][] L = Qi.columns(l, 16);
                for (RationalComplex[][] X : sl) { RationalComplex[] c0 = Qi.solve(L, Qi.apply(X, l.get(0))), c1 = Qi.solve(L, Qi.apply(X, l.get(1))); RationalComplex[][] m = Qi.zero(2, 2); m[0][0] = c0[0]; m[1][0] = c0[1]; m[0][1] = c1[0]; m[1][1] = c1[1]; img.add(m); }
                List<RationalComplex[][]> imgB = Session78Base.basisOf(img), img0 = Session71Lie.traceless(imgB);
                t.row(4701, dim(h), pts, inv, mem, types.size(), allLine, dim(img0) == 3, dim(imgB)); for (Object[] r : rows) t.row(14701, r); }
            return t.matrix(); });
    }
}
