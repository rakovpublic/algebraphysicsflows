package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 81 Block B (T4846-T4851, T4868-T4878; PR-CA-1): the Clifford action of A0 on S+ (+) S-, the annihilator map x -&gt; L_x, the pairwise
 * intersection theorem for pure spinors, CA-A3, the annihilator profile of the D-STRAT strata and CA-Sigma.
 * <p>Everything is computed exactly over Q(i) from the registered builders: the native trilinear Phi (Session 73), M(a) = Phi(., ., a) : W -&gt; W*,
 * the so(10)-invariant bilinear form g on A0 (Session 75), the weight basis, Weyl group and torus-stable strata (Session 80) and k = so(10) + u(1).
 * N(a) : W* -&gt; W is not typed in: it is built as N(u) = g(u,u) M(u)^{-1} on a g-orthogonal basis u_1..u_10 of A0 (found by projection) and extended
 * linearly; the Clifford relations are then verified exactly. No Standard-Model datum enters; the line l = span(e1, e2) is used only as the
 * comparator representative (Sigma_SM types are recomputed from the Session 80 package).
 */
public final class Session81Annihilator {
    private Session81Annihilator() {}

    // ------------------------------------------------------------------------------------------------------------------------------ Clifford action
    static final class Cliff { RationalComplex[][] g; List<RationalComplex[]> u = new ArrayList<>(); RationalComplex[] gu = new RationalComplex[10]; RationalComplex[][][] Mu = new RationalComplex[10][][], Nu = new RationalComplex[10][][]; RationalComplex[][] U; }
    static RationalComplex gf(RationalComplex[] a, RationalComplex[] b) { return Qi.dot(a, Qi.apply(cliff().g, b)); }
    static Cliff cliff() { return Session78Base.memo("s81cliff", () -> { Cliff c = new Cliff(); c.g = Session75BlockB.bilinearA0(); need(c.g != null, "unique invariant bilinear form on A0");
        List<RationalComplex[]> cand = new ArrayList<>(); for (int r = 0; r < 10; r++) cand.add(Qi.unit(10, r));
        for (int r = 0; r < 10; r++) for (int s = r + 1; s < 10; s++) { cand.add(Qi.add(Qi.unit(10, r), Qi.unit(10, s))); cand.add(Qi.add(Qi.unit(10, r), Qi.scale(Qi.unit(10, s), Qi.I))); }
        for (RationalComplex[] v0 : cand) { if (c.u.size() == 10) break; RationalComplex[] v = v0.clone();
            for (int k = 0; k < c.u.size(); k++) v = Qi.sub(v, Qi.scale(c.u.get(k), Qi.dot(v, Qi.apply(c.g, c.u.get(k))).divide(c.gu[k])));
            RationalComplex n = Qi.dot(v, Qi.apply(c.g, v)); if (Qi.isZero(v) || Qi.isZero(n)) continue; c.gu[c.u.size()] = n; c.u.add(v); }
        need(c.u.size() == 10, "g-orthogonal basis of A0");
        for (int k = 0; k < 10; k++) { c.Mu[k] = Session73Pairs.Ymat(c.u.get(k)); c.Nu[k] = Qi.scale(Session72Selection.inverse(c.Mu[k]), c.gu[k]); }
        c.U = Qi.columns(c.u, 10); return c; }); }
    /** Clifford multiplication S+ -&gt; S- (native: M(a) x = Phi(., x, a)). */
    static RationalComplex[][] M(RationalComplex[] a) { return Session73Pairs.Ymat(a); }
    /** Clifford multiplication S- -&gt; S+ (built from M on the orthogonal basis). */
    static RationalComplex[][] N(RationalComplex[] a) { Cliff c = cliff(); RationalComplex[] co = Qi.solve(c.U, a); RationalComplex[][] o = Qi.zero(16, 16); for (int k = 0; k < 10; k++) if (!Qi.isZero(co[k])) o = Qi.add(o, Qi.scale(c.Nu[k], co[k])); return o; }
    static RationalComplex[][] scalarI(RationalComplex s, int n) { return Qi.scale(Qi.identity(n), s); }
    /** #basis pairs (r <= s) violating N(a)M(b) + N(b)M(a) = 2 g(a,b) I or M(a)N(b) + M(b)N(a) = 2 g(a,b) I. */
    static int cliffordDefects() { int bad = 0; RationalComplex[][][] Ms = new RationalComplex[10][][], Ns = new RationalComplex[10][][]; for (int r = 0; r < 10; r++) { Ms[r] = M(Qi.unit(10, r)); Ns[r] = N(Qi.unit(10, r)); }
        for (int r = 0; r < 10; r++) for (int s = r; s < 10; s++) { RationalComplex[][] two = scalarI(cliff().g[r][s].multiply(C(2)), 16);
            if (!Qi.equal(Qi.add(Qi.mul(Ns[r], Ms[s]), Qi.mul(Ns[s], Ms[r])), two)) bad++; if (!Qi.equal(Qi.add(Qi.mul(Ms[r], Ns[s]), Qi.mul(Ms[s], Ns[r])), two)) bad++; }
        return bad; }
    /** Reflection r_n(v) = v - 2 g(v,n)/g(n,n) n. */
    static RationalComplex[] reflect(RationalComplex[] n, RationalComplex[] v) { return Qi.sub(v, Qi.scale(n, C(2).multiply(gf(v, n)).divide(gf(n, n)))); }
    /** Twisted-adjoint check for a non-isotropic n on all basis vectors: M(n)N(v)M(n) = -g(n,n) M(r_n v) and N(n)M(v)N(n) = -g(n,n) N(r_n v). Returns #defects. */
    static int twistedAdjointDefects(RationalComplex[] n) { int bad = 0; RationalComplex q = gf(n, n); need(!Qi.isZero(q), "non-isotropic normal"); RationalComplex[][] Mn = M(n), Nn = N(n);
        for (int r = 0; r < 10; r++) { RationalComplex[] v = Qi.unit(10, r), rv = reflect(n, v);
            if (!Qi.equal(Qi.mul(Qi.mul(Mn, N(v)), Mn), Qi.scale(M(rv), q.negate()))) bad++; if (!Qi.equal(Qi.mul(Qi.mul(Nn, M(v)), Nn), Qi.scale(N(rv), q.negate()))) bad++; }
        return bad; }

    // ------------------------------------------------------------------------------------------------------------------------------ annihilators
    static List<RationalComplex[]> L(RationalComplex[] x) { return Session75BlockB.isotropic(x); }
    static boolean gIsotropic(List<RationalComplex[]> V) { for (RationalComplex[] a : V) for (RationalComplex[] b : V) if (!Qi.isZero(gf(a, b))) return false; return true; }
    /** Ann_{S+}(V) = {y : M(a) y = 0 for all a in V}. */
    static List<RationalComplex[]> annS(List<RationalComplex[]> V) { RationalComplex[][] st = Qi.zero(16 * V.size(), 16); int r = 0; for (RationalComplex[] a : V) { RationalComplex[][] m = M(a); for (int i = 0; i < 16; i++) st[r++] = m[i].clone(); } return Qi.kernel(st); }
    static List<RationalComplex[]> cap(List<RationalComplex[]> A, List<RationalComplex[]> B) { return Session77Base.intersect(A, B, 10); }
    static boolean same(List<RationalComplex[]> A, List<RationalComplex[]> B, int n) { List<RationalComplex[]> u = new ArrayList<>(A); u.addAll(B); int ra = rank(A, n); return ra == rank(B, n) && rank(u, n) == ra; }
    static boolean contains(List<RationalComplex[]> big, List<RationalComplex[]> small, int n) { List<RationalComplex[]> u = new ArrayList<>(big); u.addAll(small); return rank(u, n) == rank(big, n); }
    static List<RationalComplex[]> w() { return Session80Strata.W(); }
    static int p() { return Session80Strata.i0(); }
    static boolean Bzero(RationalComplex[] x, RationalComplex[] y) { return Qi.isZero(B(x, y)); }

    /** Deterministic pseudo-random small-integer generator (LCG). */
    static final class Rng { long s; Rng(long s) { this.s = s; } int next(int lo, int hi) { s = s * 6364136223846793005L + 1442695040888963407L; return lo + (int) ((s >>> 33) % (hi - lo + 1)); } }
    static RationalComplex[] randA0(Rng r) { while (true) { RationalComplex[] a = new RationalComplex[10]; for (int i = 0; i < 10; i++) a[i] = Qi.of(r.next(-2, 2), r.next(-1, 1)); if (!Qi.isZero(gf(a, a))) return a; } }
    /** Spin element on S+: the even product N(b2)M(a2)N(b1)M(a1) of four non-isotropic vectors. */
    static RationalComplex[][] spin4(Rng r) { RationalComplex[] a1 = randA0(r), b1 = randA0(r), a2 = randA0(r), b2 = randA0(r); return Qi.mul(Qi.mul(N(b2), M(a2)), Qi.mul(N(b1), M(a1))); }

    /**
     * T4846, T4847, T4870 ({@code CCDRFinitePath.annihilator-81}; PR-CA-1, PR-CLF-1). Input [mode].
     * <pre>
     * mode 0 (T4846): Clifford action and annihilator map:
     *        [4846, #Clifford-relation defects over all basis pairs (0), dim A0 (10), flag(g-orthogonal basis non-isotropic), #twisted-adjoint defects over 3 normals (0),
     *         flag(every weight vector: dim L = 5 and L g-isotropic), flag(every weight vector: dim Ann_{S+}(L_x) = 1 and it contains x), so(10)-invariance defects of Phi (0)]
     *        14846: non-pure labels [kind (1 = w_p + w_q with B != 0, 2 = generic integer vector, 3 = sum of all weights), flag(pure), dim L_x, dim Ann_{S+}(L_x)]
     *        24846: isotropic normal n in L_{w_p}: [g(n,n) = 0 flag, rank M(n), flag(N(n)M(n) = 0), flag(M(n)N(n) = 0), flag(M(n) not invertible: no Pin reflection)]
     * mode 1 (T4847): pair theorem certificate on Weyl-orbit representatives:
     *        [4847, #weights, Weyl transitive on weights (flag), #orbits of Stab_W(p) on weights, flag(dim set = {5,3,1}), flag(dim 5 iff equal), flag(B = 0 iff dim >= 3)]
     *        14847: per orbit [orbit size, representative, dim(L_p cap L_j), flag(B(w_p, w_j) = 0), flag(j = p)]
     * mode 2 (T4847, T4870): exact random pairs from even Clifford products (support evidence only): [24847, #pairs, #pure, #violations of {5,3,1}, #violations of B criterion, #violations of dim 5 iff proportional,
     *         #pairs with dim 5, 3, 1]
     * </pre>
     */
    public static RationalMatrix annihilator81(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("s81ann" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); List<RationalComplex[]> W = w(); int p = p();
            if (a[0] == 0) { Cliff c = cliff(); boolean nonIso = true; for (RationalComplex z : c.gu) if (Qi.isZero(z)) nonIso = false;
                int tw = twistedAdjointDefects(c.u.get(0)) + twistedAdjointDefects(Qi.add(c.u.get(1), c.u.get(2))) + twistedAdjointDefects(randA0(new Rng(81)));
                boolean five = true, ann1 = true; for (RationalComplex[] x : W) { List<RationalComplex[]> Lx = L(x); if (Lx.size() != 5 || !gIsotropic(Lx)) five = false; List<RationalComplex[]> an = annS(Lx); if (an.size() != 1 || !proportional(an.get(0), x)) ann1 = false; }
                int inv = Session73Pairs.invarianceDefects(Session80Strata.so10(), F().so10A);
                t.row(4846, cliffordDefects(), 10, nonIso, tw, five, ann1, inv);
                int q = -1; for (int j = 0; j < 16; j++) if (!Bzero(W.get(p), W.get(j))) { q = j; break; } need(q >= 0, "non-orthogonal weight");
                RationalComplex[] gen = Qi.zeros(16); for (int j = 0; j < 16; j++) gen[j] = C(((j * 7 + 3) % 5) - 2); RationalComplex[] all = Qi.zeros(16); for (RationalComplex[] x : W) all = Qi.add(all, x);
                RationalComplex[][] np = {Qi.add(W.get(p), W.get(q)), gen, all}; for (int k = 0; k < 3; k++) { List<RationalComplex[]> Lx = L(np[k]); t.row(14846, k + 1, pure(np[k]), Lx.size(), annS(Lx).size()); }
                RationalComplex[] n = L(W.get(p)).get(0); RationalComplex[][] Mn = M(n), Nn = N(n);
                t.row(24846, Qi.isZero(gf(n, n)), Qi.rank(Mn), Qi.isZero(Qi.mul(Nn, Mn)), Qi.isZero(Qi.mul(Mn, Nn)), Qi.rank(Mn) < 16); }
            else if (a[0] == 1) { Session80Strata.Weyl y = Session80Strata.weyl(); Set<Integer> orb0 = new TreeSet<>(); for (int[] g : y.perms) orb0.add(g[p]);
                Map<Integer, TreeSet<Integer>> orbits = new TreeMap<>(); boolean[] seen = new boolean[16];
                for (int j = 0; j < 16; j++) { if (seen[j]) continue; TreeSet<Integer> o = new TreeSet<>(); for (int[] g : y.perms) if (g[p] == p) o.add(g[j]); for (int k : o) seen[k] = true; orbits.put(j, o); }
                Set<Integer> dims = new TreeSet<>(); boolean eq5 = true, bcrit = true; List<RationalComplex[]> Lp = L(W.get(p)); List<Object[]> rows = new ArrayList<>();
                for (Map.Entry<Integer, TreeSet<Integer>> e : orbits.entrySet()) { int j = e.getKey(); int d = cap(Lp, L(W.get(j))).size(); boolean bz = Bzero(W.get(p), W.get(j)); dims.add(d);
                    if ((d == 5) != (j == p)) eq5 = false; if (bz != (d >= 3)) bcrit = false; rows.add(new Object[]{e.getValue().size(), j, d, bz, j == p}); }
                t.row(4847, 16, orb0.size() == 16, orbits.size(), dims.equals(new TreeSet<>(Arrays.asList(1, 3, 5))), eq5, bcrit); for (Object[] r : rows) t.row(14847, r); }
            else { Rng r = new Rng(4847); int pairs = 0, pureN = 0, v1 = 0, v2 = 0, v3 = 0, d5 = 0, d3 = 0, d1 = 0; List<RationalComplex[][]> G = new ArrayList<>(); for (int s = 0; s < 3; s++) G.add(spin4(r));
                List<Integer> nb = Session80Strata.nbrs(p); int far = -1; for (int j = 0; j < 16; j++) if (!Bzero(W.get(p), W.get(j))) { far = j; break; }
                List<RationalComplex[][]> pr = new ArrayList<>();
                for (int s = 0; s < G.size(); s++) { RationalComplex[][] g = G.get(s); RationalComplex[] x = Qi.apply(g, W.get(p));
                    pr.add(new RationalComplex[][]{x, Qi.scale(x, Qi.of(2, 1))}); pr.add(new RationalComplex[][]{x, Qi.apply(g, Qi.add(W.get(p), Qi.scale(W.get(nb.get(s)), C(s + 2))))});
                    pr.add(new RationalComplex[][]{x, Qi.apply(g, W.get(nb.get(s + 3)))}); pr.add(new RationalComplex[][]{x, Qi.apply(g, W.get(far))});
                    pr.add(new RationalComplex[][]{x, Qi.apply(G.get((s + 1) % G.size()), W.get(nb.get(s)))}); }
                for (RationalComplex[][] q : pr) { pairs++; boolean pu = pure(q[0]) && pure(q[1]); if (pu) pureN++; int d = cap(L(q[0]), L(q[1])).size();
                    if (d != 5 && d != 3 && d != 1) v1++; if (Bzero(q[0], q[1]) != (d >= 3)) v2++; if ((d == 5) != proportional(q[0], q[1])) v3++; if (d == 5) d5++; else if (d == 3) d3++; else if (d == 1) d1++; }
                t.row(24847, pairs, pureN, v1, v2, v3, d5, d3, d1); }
            return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------------------------------------ CA-A3 and profiles
    /** Typed edge profile of a star centred at x with neighbour labels ys: [#non-degenerate A1 edges, #equal-label edges, #other edges (non-pure / B != 0), dim of the common intersection of non-degenerate N (-1 if none),
     *  flag(all non-degenerate N equal), flag(all non-degenerate labels on one projective line through [x])]. */
    static int[] profile(RationalComplex[] x, List<RationalComplex[]> ys) { List<RationalComplex[]> Lx = L(x); List<List<RationalComplex[]>> Ns = new ArrayList<>(); List<RationalComplex[]> labs = new ArrayList<>(); int eq = 0, other = 0;
        for (RationalComplex[] y : ys) { if (proportional(x, y)) { eq++; continue; } if (!pure(y) || !Bzero(x, y)) { other++; continue; } List<RationalComplex[]> Nv = cap(Lx, L(y)); need(Nv.size() == 3, "A1 edge annihilator is a 3-plane"); Ns.add(Nv); labs.add(y); }
        int common = -1; boolean allEq = true; if (!Ns.isEmpty()) { List<RationalComplex[]> c = Ns.get(0); for (List<RationalComplex[]> Nv : Ns) { c = cap(c, Nv); if (!same(Nv, Ns.get(0), 10)) allEq = false; } common = c.size(); }
        List<RationalComplex[]> span = new ArrayList<>(labs); span.add(x); boolean oneLine = rank(span, 16) <= 2;
        return new int[]{Ns.size(), eq, other, common, allEq ? 1 : 0, oneLine ? 1 : 0}; }
    /** Levi root vectors of Stab([w_p]) in the weight basis (nilpotent, square zero on W). */
    static List<RationalComplex[][]> leviRoots() { return Session78Base.memo("s81levi", () -> { Session80Strata.Weyl y = Session80Strata.weyl(); List<RationalComplex[][]> soY = Session80Strata.basis().soY; int p = p(); List<RationalComplex[][]> o = new ArrayList<>();
        Set<String> roots = new TreeSet<>(); for (int i = 0; i < 16; i++) for (int k = 0; k < 16; k++) { Rational[] d = new Rational[5]; int nz = 0; for (int m = 0; m < 5; m++) { d[m] = y.eps[i][m].subtract(y.eps[k][m]); if (d[m].signum() != 0) nz++; } if (nz == 2) roots.add(Arrays.toString(d)); }
        List<Integer> nb = Session80Strata.nbrs(p);
        for (String rt : roots) { List<RationalComplex[]> rows = new ArrayList<>();
            for (int i = 0; i < 16; i++) for (int k = 0; k < 16; k++) { Rational[] d = new Rational[5]; for (int m = 0; m < 5; m++) d[m] = y.eps[i][m].subtract(y.eps[k][m]); if (Arrays.toString(d).equals(rt)) continue;
                RationalComplex[] row = new RationalComplex[soY.size()]; boolean any = false; for (int j = 0; j < soY.size(); j++) { row[j] = soY.get(j)[i][k]; any |= !Qi.isZero(row[j]); } if (any) rows.add(row); }
            List<RationalComplex[]> ker = Qi.kernel(rows.toArray(new RationalComplex[0][])); need(ker.size() == 1, "one-dimensional root space");
            RationalComplex[][] X = Qi.zero(16, 16); for (int j = 0; j < soY.size(); j++) if (!Qi.isZero(ker.get(0)[j])) X = Qi.add(X, Qi.scale(soY.get(j), ker.get(0)[j]));
            need(Qi.isZero(Qi.mul(X, X)), "root vector squares to zero on W"); boolean fixesP = Qi.isZero(Qi.column(X, p)); boolean levi = false;
            for (int j : nb) for (int k : nb) if (k != j && !Qi.isZero(X[k][j])) levi = true; if (fixesP && levi) o.add(X); }
        return o; }); }
    /** A generic pure label in K = ker B(w_p, .): the image of a neighbour weight vector under a product of Levi root exponentials (I + t X). */
    static RationalComplex[] genericPure(Rng r) { List<RationalComplex[][]> R = leviRoots(); List<Integer> nb = Session80Strata.nbrs(p()); RationalComplex[] z = Qi.unit(16, nb.get(r.next(0, nb.size() - 1)));
        for (int pass = 0; pass < 2; pass++) for (RationalComplex[][] X : R) { int tt = r.next(-2, 2); if (tt != 0) z = Qi.add(z, Qi.scale(Qi.apply(X, z), C(tt))); } return Qi.apply(Session80Strata.basis().P, z); }

    /**
     * T4848, T4849, T4851, T4859, T4870 ({@code CCDRFinitePath.ca-a3-81}; PR-CA-1, PR-DESC-1). Input [mode].
     * <pre>
     * mode 0 (T4848): CA-A3 certificates. (=&gt;) per neighbour j: [4848, j, flag(every z = w_p + t w_j, t = 1..3, and z = w_j is pure with L_p cap L_z = L_p cap L_j)];
     *        (&lt;=) 14848: per neighbour j [j, dim Ann_{S+}(N_j) (2), flag(Ann(N_j) = span(w_p, w_j))]; 24848: conjugated 3-planes g N (g even Clifford product) [#samples, #with dim Ann = 2]
     * mode 1 (T4848, T4851): typed star models (profile = [#non-degenerate, #equal-label, #other, dim common N (-1 none), all N equal, labels on one line]):
     *        34848: [model (1 line star with equal-label and non-pure edges, 2 two-line star = disconnected link, 3 vacuous star, 4 plane countermodel), profile..., flag(CA-A3: all-equal iff one-line)]
     *        14851: plane countermodel [#labels, dim pairwise intersections (min), dim pairwise intersections (max), dim common intersection, flag(common = L_p cap L_j cap L_k), rank of the union of all N_t, rank of the points N_t / M' in L_p / M' (2 = a pencil)]
     * mode 2 (T4849): profile of the 34 torus-stable types (labels = the weight vectors of J): 14849: [index, rank, dim common N, flag(common 3-plane), flag(common 2-plane), flag(no common plane)]
     *        4849: [#types, #common 3-plane, #common 2-plane, #dim 1, #dim 0]
     * mode 3 (T4849): generic pure labels (Levi root exponentials): 24849: [#labels k, rank of span(p, labels), dim common N, #samples]
     * mode 4 (T4859): refinement of the plane / two-line / line stars by edge subdivision with the new vertex labelled (1) by the centre label (X23a inheritance), (2) by the neighbour label, (3) by a combination on the edge line:
     *        44859: [model, rule, #non-degenerate N before, after, flag(every non-degenerate N after refinement occurs before), #equal-label edges at the centre after, flag(A3 status at the centre unchanged; vacuous counts as holding)]
     * </pre>
     */
    public static RationalMatrix caA381(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..4]"); if (a[0] < 0 || a[0] > 4) throw MathFailure.invalid("mode 0..4");
        return cached("s81caa3" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); List<RationalComplex[]> W = w(); int p = p(); RationalComplex[] x = W.get(p); List<Integer> nb = Session80Strata.nbrs(p); List<RationalComplex[]> Lp = L(x);
            if (a[0] == 0) { for (int j : nb) { List<RationalComplex[]> Nj = cap(Lp, L(W.get(j))); boolean ok = true; for (int s = 0; s <= 3; s++) { RationalComplex[] z = s == 0 ? W.get(j) : Qi.add(x, Qi.scale(W.get(j), C(s))); if (!pure(z) || !same(cap(Lp, L(z)), Nj, 10)) ok = false; } t.row(4848, j, ok); }
                for (int j : nb) { List<RationalComplex[]> an = annS(cap(Lp, L(W.get(j)))); t.row(14848, j, an.size(), same(an, Arrays.asList(x, W.get(j)), 16)); }
                Rng r = new Rng(4848); int ok2 = 0, n = 0; for (int s = 0; s < 3; s++) { RationalComplex[][] g = spin4(r); RationalComplex[] gx = Qi.apply(g, x), gy = Qi.apply(g, W.get(nb.get(s))); List<RationalComplex[]> N3 = cap(L(gx), L(gy)); n++; if (N3.size() == 3 && annS(N3).size() == 2) ok2++; }
                t.row(24848, n, ok2); }
            else if (a[0] == 1) { int j1 = nb.get(0), j2 = -1, j3 = -1; for (int k : nb) if (k != j1 && Bzero(W.get(j1), W.get(k))) { j2 = k; break; } for (int k : nb) if (k != j1 && !Bzero(W.get(j1), W.get(k))) { j3 = k; break; }
                need(j2 >= 0 && j3 >= 0, "neighbour pattern"); int far = -1; for (int j = 0; j < 16; j++) if (!Bzero(x, W.get(j))) { far = j; break; }
                List<List<RationalComplex[]>> models = new ArrayList<>();
                models.add(Arrays.asList(W.get(j1), Qi.add(x, W.get(j1)), Qi.add(x, Qi.scale(W.get(j1), C(3))), Qi.scale(x, C(2)), Qi.add(x, W.get(far))));
                models.add(Arrays.asList(W.get(j1), Qi.add(x, W.get(j1)), W.get(j3), Qi.add(x, Qi.scale(W.get(j3), C(2)))));
                models.add(Arrays.asList(Qi.scale(x, C(2)), Qi.scale(x, C(-1))));
                List<RationalComplex[]> plane = new ArrayList<>(); for (int s = 1; s <= 4; s++) plane.add(Qi.add(Qi.add(x, Qi.scale(W.get(j1), C(s))), Qi.scale(W.get(j2), C(s * s)))); models.add(plane);
                for (int m = 0; m < models.size(); m++) { int[] pf = profile(x, models.get(m)); boolean ca = pf[0] == 0 || (pf[4] == 1) == (pf[5] == 1); t.row(34848, m + 1, pf[0], pf[1], pf[2], pf[3], pf[4], pf[5], ca); }
                List<List<RationalComplex[]>> Ns = new ArrayList<>(); for (RationalComplex[] z : plane) Ns.add(cap(Lp, L(z))); int mn = 99, mx = -1; List<RationalComplex[]> common = Ns.get(0), union = new ArrayList<>();
                for (int s = 0; s < Ns.size(); s++) { common = cap(common, Ns.get(s)); union.addAll(Ns.get(s)); for (int u = s + 1; u < Ns.size(); u++) { int d = cap(Ns.get(s), Ns.get(u)).size(); mn = Math.min(mn, d); mx = Math.max(mx, d); } }
                List<RationalComplex[]> Mp = cap(cap(Lp, L(W.get(j1))), L(W.get(j2)));
                // points N_t / M' in L_p / M': pick for each N_t a vector outside M'
                List<RationalComplex[]> pts = new ArrayList<>(); for (List<RationalComplex[]> Nt : Ns) for (RationalComplex[] u : Nt) if (!contains(Mp, Collections.singletonList(u), 10)) { pts.add(u); break; }
                List<RationalComplex[]> withM = new ArrayList<>(Mp); withM.addAll(pts);
                t.row(14851, plane.size(), mn, mx, common.size(), same(common, Mp, 10), rank(union, 10), rank(withM, 10) - Mp.size()); }
            else if (a[0] == 2) { List<Session80Strata.TS> ts = Session80Strata.tsStrata(); int[] c = new int[6]; int j = 0;
                for (Session80Strata.TS s : ts) { List<RationalComplex[]> ys = new ArrayList<>(); for (int i : s.I) if (i != p) ys.add(W.get(i)); int[] pf = ys.isEmpty() ? new int[]{0, 0, 0, -1, 1, 1} : profile(x, ys); int d = pf[3];
                    if (d >= 0) c[d]++; t.row(14849, j++, s.rank, d, d == 3, d == 2, d >= 0 && d < 2); }
                t.row(4849, ts.size(), c[3], c[2], c[1], c[0]); }
            else if (a[0] == 3) { Rng r = new Rng(4849); for (int k = 1; k <= 5; k++) { int samples = 3; Set<Integer> dims = new TreeSet<>(); int rk = 0;
                    for (int s = 0; s < samples; s++) { List<RationalComplex[]> ys = new ArrayList<>(); for (int i = 0; i < k; i++) ys.add(genericPure(r)); for (RationalComplex[] y : ys) need(pure(y) && Bzero(x, y), "generic label pure and B-orthogonal to p");
                        int[] pf = profile(x, ys); dims.add(pf[3]); List<RationalComplex[]> sp = new ArrayList<>(ys); sp.add(x); rk = Math.max(rk, rank(sp, 16)); }
                    need(dims.size() == 1, "generic common dimension constant over samples"); t.row(24849, k, rk, dims.iterator().next(), samples); } }
            else { int j1 = nb.get(0), j2 = -1, j3 = -1; for (int k : nb) if (k != j1 && Bzero(W.get(j1), W.get(k))) { j2 = k; break; } for (int k : nb) if (k != j1 && !Bzero(W.get(j1), W.get(k))) { j3 = k; break; }
                List<List<RationalComplex[]>> models = new ArrayList<>(); models.add(Arrays.asList(W.get(j1), Qi.add(x, W.get(j1)))); models.add(Arrays.asList(W.get(j1), W.get(j3)));
                List<RationalComplex[]> plane = new ArrayList<>(); for (int s = 1; s <= 3; s++) plane.add(Qi.add(Qi.add(x, Qi.scale(W.get(j1), C(s))), Qi.scale(W.get(j2), C(s * s)))); models.add(plane);
                for (int m = 0; m < models.size(); m++) for (int rule = 1; rule <= 3; rule++) { List<RationalComplex[]> before = models.get(m), after = new ArrayList<>();
                        for (RationalComplex[] y : before) after.add(rule == 1 ? x : rule == 2 ? y : Qi.add(Qi.scale(x, C(2)), y));
                        int[] pb = profile(x, before), pa = profile(x, after); boolean sameSet = true;
                        List<List<RationalComplex[]>> nB = new ArrayList<>(), nA = new ArrayList<>(); for (RationalComplex[] y : before) if (!proportional(x, y) && pure(y) && Bzero(x, y)) nB.add(cap(Lp, L(y))); for (RationalComplex[] y : after) if (!proportional(x, y) && pure(y) && Bzero(x, y)) nA.add(cap(Lp, L(y)));
                        for (List<RationalComplex[]> q : nA) { boolean f = false; for (List<RationalComplex[]> q0 : nB) if (same(q, q0, 10)) f = true; if (!f) sameSet = false; }
                        boolean a3b = pb[0] == 0 || pb[5] == 1, a3a = pa[0] == 0 || pa[5] == 1;
                        t.row(44859, m + 1, rule, pb[0], pa[0], sameSet, pa[1], a3b == a3a); } }
            return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------------------------------------ CA-Sigma
    /** Real coefficient vectors (over kk) stabilising [w_mark] and span(I) on W (weight basis). */
    static List<Rational[]> coefW(Collection<Integer> I, int mark) { Session80Strata.Basis b = Session80Strata.basis(); List<Integer> In = new ArrayList<>(I);
        return Session71Lie.realKernel(Session80Strata.kk(), q -> { RationalComplex[][] Y = b.kMap.get(q); List<RationalComplex> o = new ArrayList<>(); for (int r = 0; r < 16; r++) { if (In.contains(r)) continue; for (int c : In) o.add(Y[r][c]); }
            if (mark >= 0) for (int r = 0; r < 16; r++) if (r != mark) o.add(Y[r][mark]); return o.toArray(new RationalComplex[0]); }); }
    /** Complex coefficient vectors (over kk (x) C) stabilising [w_mark], span(I) on W and (optionally) subspaces of A0. */
    static List<RationalComplex[]> coefC(Collection<Integer> I, int mark, List<List<RationalComplex[]>> a0spaces) { Session80Strata.Basis b = Session80Strata.basis(); List<RationalComplex[][]> K = Session80Strata.kk(); int d = K.size(); List<RationalComplex[]> rows = new ArrayList<>();
        for (int r = 0; r < 16; r++) { boolean inI = I.contains(r); for (int c = 0; c < 16; c++) { boolean need1 = (!inI && I.contains(c)) || (mark >= 0 && c == mark && r != mark); if (!need1) continue;
                RationalComplex[] row = new RationalComplex[d]; boolean any = false; for (int j = 0; j < d; j++) { row[j] = b.kMap.get(K.get(j))[r][c]; any |= !Qi.isZero(row[j]); } if (any) rows.add(row); } }
        List<RationalComplex[][]> kA = F().kA;
        for (List<RationalComplex[]> V : a0spaces) { List<RationalComplex[]> ann = Qi.kernel(Qi.transpose(Qi.columns(V, 10)));
            for (RationalComplex[] f : ann) for (RationalComplex[] vv : V) { RationalComplex[] row = new RationalComplex[d]; for (int j = 0; j < d; j++) row[j] = Qi.dot(f, Qi.apply(kA.get(j), vv)); rows.add(row); } }
        return rows.isEmpty() ? identityRows(d) : Qi.kernel(rows.toArray(new RationalComplex[0][])); }
    static List<RationalComplex[]> identityRows(int d) { List<RationalComplex[]> o = new ArrayList<>(); for (int i = 0; i < d; i++) o.add(Qi.unit(d, i)); return o; }
    static boolean sameC(List<RationalComplex[]> A, List<RationalComplex[]> B, int d) { return same(A, B, d); }
    /** Indices of the six Sigma_SM types (package equal to the line package) among the Session 80 torus-stable types. */
    static List<Session80Strata.TS> sigmaTypes() { return Session78Base.memo("s81sig", () -> { int p = p(); int[] line = Session80Strata.pkg(Session80Strata.list(p, Session80Strata.i8()), p); List<Session80Strata.TS> o = new ArrayList<>();
        for (Session80Strata.TS s : Session80Strata.tsStrata()) if (Arrays.equals(Session80Strata.pkg(s.I, p), line)) o.add(s); return o; }); }
    /** The Sigma_SM spans in the position aligned with l = span(e1, e2): subsets I (p in I, I - p in nbrs(p)) whose span is h(e1,l)-invariant with Stab_k([p], S) of dimension dim h. */
    static List<List<Integer>> alignedSigma() { return Session78Base.memo("s81alsig", () -> { int p = p(); List<RationalComplex[][]> h = Session80Strata.hLine(); List<Integer> nb = Session80Strata.nbrs(p); List<List<Integer>> o = new ArrayList<>();
        for (int mask = 0; mask < (1 << nb.size()); mask++) { List<Integer> I = new ArrayList<>(); I.add(p); for (int b = 0; b < nb.size(); b++) if (((mask >> b) & 1) == 1) I.add(nb.get(b));
            if (Session80Strata.invariant(I, h) && dim(Session80Strata.stabK(I, p)) == dim(h)) o.add(I); }
        o.sort(Comparator.comparingInt(List::size)); return o; }); }
    /** N = L_p cap L_{w8} (the line's common 3-plane) and its HA-orthogonal complement M in L_p. */
    static List<List<RationalComplex[]>> splitNM() { return Session78Base.memo("s81nm", () -> { List<RationalComplex[]> W = w(); int p = p(); List<RationalComplex[]> Lp = L(W.get(p)), Nn = cap(Lp, L(W.get(Session80Strata.i8())));
        RationalComplex[][] H = F().HA; RationalComplex[][] Lm = Qi.columns(Lp, 10); RationalComplex[][] rows = new RationalComplex[Nn.size()][]; for (int i = 0; i < Nn.size(); i++) rows[i] = Qi.apply(Qi.transpose(Lm), Qi.apply(Qi.transpose(H), Qi.conj(Nn.get(i))));
        List<RationalComplex[]> Mm = new ArrayList<>(); for (RationalComplex[] c : Qi.kernel(rows)) Mm.add(Qi.apply(Lm, c)); return Arrays.asList(Nn, Mm); }); }

    /**
     * T4850, T4878, T4872 ({@code CCDRFinitePath.ca-sigma-81}; PR-CA-1). Ambient group K = Spin(10) x U(1) (Lie algebra k, 46 real generators); stabilisers compared as
     * coefficient subspaces of k (compact) and of k (x) C (complex). N = L_p cap L_{e2}, M = its H_A-orthogonal complement in L_p. Input [mode].
     * <pre>
     * mode 0 (T4850): per Sigma_SM type: 14850: [index, rank, dim_R Stab_k([p], S), flag(= Stab_k([p], N)), flag(= Stab_k([p], M)), flag(= Stab_k([p], N, M)),
     *          dim_C Stab_kC([p], S), flag(= Stab_kC([p], N)), flag(= Stab_kC([p], M)), flag(= Stab_kC([p], N, M)), encoded datum (1 N, 2 M, 3 split, 0 none)]
     *        4850: [#Sigma_SM types, dim N, dim M, flag(N, M H_A-orthogonal, L_p = N + M), dim_R Stab([p],N), dim_R Stab([p],M), dim_R Stab([p],N,M), dim_C of the three complex stabilisers (3 entries),
     *          #types encoding N, #encoding M, #encoding the split, flag(e1-fixing part of Stab([p],N,M) = g'' (builders)), dim of the e1-fixing part, dim g'', flag(g'' inside it),
     *          dim of its Tr_W-free part, flag(Tr_W-free part of the e1-fixing part = g'')]
     *        The six Sigma_SM spans are taken in the position aligned with the line (the h(e1,l)-invariant spans with stabiliser h(e1,l), recomputed), not as Weyl representatives.
     * mode 1 (T4878): Sigma_SM on marked pairs (stabiliser-conjugacy version): [4878, dim h(e1,l), dim [h,h], rank of h (centraliser of a generic element), dim End_h(K/p) (= #irreducible summands if multiplicity free),
     *          #h-invariant subspaces S with p in S inside ker B(p,.), #with Stab = h, flag(every h-invariant subspace is torus-stable), flag(no remainder type)]
     *        14878: per h-invariant subspace [rank, flag(Stab = h), flag(Sigma_SM type)]
     * </pre>
     */
    public static RationalMatrix caSigma81(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s81casig" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int p = p(); int d = Session80Strata.kk().size(); List<RationalComplex[]> W = w();
            List<List<RationalComplex[]>> nm = splitNM(); List<RationalComplex[]> Nn = nm.get(0), Mm = nm.get(1), Lp = L(W.get(p));
            if (a[0] == 0) { List<Rational[]> cP = coefW(Session80Strata.list(p), p), gN = meet(cP, coeffSubspaceStab(F().kA, Nn), d), gM = meet(cP, coeffSubspaceStab(F().kA, Mm), d), gNM = meet(gN, coeffSubspaceStab(F().kA, Mm), d);
                List<RationalComplex[]> cN = coefC(Session80Strata.list(p), p, Collections.singletonList(Nn)), cM = coefC(Session80Strata.list(p), p, Collections.singletonList(Mm)), cNM = coefC(Session80Strata.list(p), p, Arrays.asList(Nn, Mm));
                int eN = 0, eM = 0, eS = 0; int j = 0;
                for (List<Integer> sI : alignedSigma()) { List<Rational[]> st = coefW(sI, p); List<RationalComplex[]> sc = coefC(sI, p, Collections.<List<RationalComplex[]>>emptyList());
                    boolean fN = sameC(sc, cN, d), fM = sameC(sc, cM, d), fS = sameC(sc, cNM, d); int datum = fN ? 1 : fM ? 2 : fS ? 3 : 0; if (datum == 1) eN++; if (datum == 2) eM++; if (datum == 3) eS++;
                    t.row(14850, j++, sI.size(), rk(st, d), sameR(st, gN, d), sameR(st, gM, d), sameR(st, gNM, d), sc.size(), fN, fM, fS, datum); }
                boolean orth = true; for (RationalComplex[] n : Nn) for (RationalComplex[] m : Mm) if (!Qi.isZero(Qi.dot(Qi.conj(n), Qi.apply(F().HA, m)))) orth = false; List<RationalComplex[]> u = new ArrayList<>(Nn); u.addAll(Mm);
                List<Rational[]> fix = meet(gNM, coeffVectorStab(Session80Strata.kk(), F().e1), d); List<RationalComplex[][]> fixOps = Session71Lie.combine(Session80Strata.kk(), fix), gpp = F().c.gDoublePrime;
                boolean eqG = dim(fixOps) == dim(gpp); for (RationalComplex[][] X : fixOps) if (!Session78Base.inSpan(gpp, X)) eqG = false; for (RationalComplex[][] X : gpp) if (!Session78Base.inSpan(fixOps, X)) eqG = false;
                boolean gIn = true; for (RationalComplex[][] X : gpp) if (!Session78Base.inSpan(fixOps, X)) gIn = false; List<RationalComplex[][]> fix0 = fixOps.isEmpty() ? fixOps : Session71Lie.traceless(fixOps);
                boolean eq0 = dim(fix0) == dim(gpp); for (RationalComplex[][] X : fix0) if (!Session78Base.inSpan(gpp, X)) eq0 = false; for (RationalComplex[][] X : gpp) if (!Session78Base.inSpan(fix0, X)) eq0 = false;
                t.row(4850, alignedSigma().size(), Nn.size(), Mm.size(), orth && same(u, Lp, 10), rk(gN, d), rk(gM, d), rk(gNM, d), cN.size(), cM.size(), cNM.size(), eN, eM, eS, eqG, dim(fixOps), dim(gpp), gIn, dim(fix0), eq0); }
            else { List<RationalComplex[][]> h = Session80Strata.hLine(); List<RationalComplex[][]> der = Session78Base.basisOf(Session78Base.brackets(h, h));
                Rational[] gen = new Rational[h.size()]; for (int i = 0; i < gen.length; i++) gen[i] = Rational.of((i * 37 + 11) % 13 - 6, 1 + i % 3); RationalComplex[][] X = Session70ExceptionalAlgebra.combo(h, gen);
                int rankH = dim(Session78Base.centraliser(h, Collections.singletonList(X)));
                Session80Strata.Basis b = Session80Strata.basis(); List<Integer> nb = Session80Strata.nbrs(p); int n = nb.size();
                // commutant of h acting on K/p (weight coordinates of the neighbours)
                List<RationalComplex[][]> acts = new ArrayList<>(); for (RationalComplex[][] Hh : h) { RationalComplex[][] Y = Qi.mul(Qi.mul(b.Pinv, Hh), b.P), m = Qi.zero(n, n); for (int i = 0; i < n; i++) for (int k = 0; k < n; k++) m[i][k] = Y[nb.get(i)][nb.get(k)]; acts.add(m); }
                List<RationalComplex[]> crow = new ArrayList<>(); for (RationalComplex[][] A : acts) for (int i = 0; i < n; i++) for (int k = 0; k < n; k++) { RationalComplex[] row = Qi.zeros(n * n); for (int m = 0; m < n; m++) { row[i * n + m] = row[i * n + m].add(A[m][k]); row[m * n + k] = row[m * n + k].subtract(A[i][m]); } crow.add(row); }
                int comm = Qi.kernel(crow.toArray(new RationalComplex[0][])).size();
                int inv = 0, mem = 0; boolean allTs = true; Set<String> sig = new HashSet<>(); for (Session80Strata.TS s : sigmaTypes()) sig.add(s.key); List<Object[]> rows = new ArrayList<>();
                for (int mask = 0; mask < (1 << n); mask++) { List<Integer> I = new ArrayList<>(); I.add(p); for (int bb = 0; bb < n; bb++) if (((mask >> bb) & 1) == 1) I.add(nb.get(bb)); if (!Session80Strata.invariant(I, h)) continue; inv++;
                    boolean st = dim(Session80Strata.stabK(I, p)) == dim(h); if (st) mem++; rows.add(new Object[]{I.size(), st, sig.contains(Session80Strata.canon(p, I))}); }
                allTs = inv == (1 << comm); t.row(4878, dim(h), dim(der), rankH, comm, inv, mem, allTs, mem == sigmaTypes().size()); for (Object[] r : rows) t.row(14878, r); }
            return t.matrix(); });
    }
}
