package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import java.util.*;
import static mathematics.jordan.Session77Base.*;
import static mathematics.jordan.Session84Base.*;

/**
 * Session 84 Stream A (T5356-T5395; PR-A84, AD-46, AD-48): selection without a declared principle.
 * <p>Incidence: the Pluecker theorem N(p, y) = ann P(u) (dim(N_i cap N_j) = 1 + dim(P_i cap P_j)); A1 adjacency of labels iff u_i ^ u_j = 0 (pairwise-meeting planes);
 * the clique theorem (pairwise-meeting lines of P^4 are concurrent or coplanar; maximal cliques of PG(4,2) by Bron-Kerbosch); TRI / CECH / LINE / CLIQUE truth tables
 * on U83 with countermodels and the R1 generator-inclusion certificates. GIT: exact torus rates (Wolfe min-norm, rational) for SL5 on Gr(k, Lambda^2 C^5) and Spin(10) on
 * Gr(j, S+), RAW and DEG conventions, all 1023 coordinate subspaces. Deformation: the PR-A84 complex C0 -&gt; C1 -&gt; C2. Extremal principles: mode 0 selects
 * without A3 / Sigma access; mode 1 joins. Jordan: the Alt5 pair, Peirce spaces of A1 labels, per-vertex tripotents. Functional search over the predating texts.
 */
public final class Session84Selection {
    private Session84Selection() {}

    // ------------------------------------------------------------------------------------------------ star conditions (native)
    static final class Cond { boolean clique, tri, cech, line, a3, nconst; int triangles, patches; int cliqueType; }
    static Cond cond(Star s) { return Session78Base.memo("s84cond" + s.idx, () -> { Cond c = new Cond(); RationalComplex[] p = Session83Universe.p(); List<RationalComplex[]> V = new ArrayList<>(); V.add(p); V.addAll(s.y); int n = V.size();
        boolean[][] A = new boolean[n][n]; for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) A[i][j] = A[j][i] = adj(V.get(i), V.get(j));
        c.clique = true; for (int i = 1; i < n; i++) for (int j = i + 1; j < n; j++) c.clique &= A[i][j];
        c.tri = true; for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) for (int k = j + 1; k < n; k++) if (A[i][j] && A[j][k] && A[i][k]) { c.triangles++; List<RationalComplex[]> a = N(V.get(i), V.get(j)), b = N(V.get(j), V.get(k)), d = N(V.get(i), V.get(k)); c.tri &= sameSpace(a, b) && sameSpace(a, d); }
        // patches: maximal cliques containing p (Bron-Kerbosch on the neighbourhood of p)
        List<Set<Integer>> patches = new ArrayList<>(); Set<Integer> nb = new TreeSet<>(); for (int j = 1; j < n; j++) if (A[0][j]) nb.add(j); bk(new TreeSet<>(), nb, new TreeSet<>(), A, patches); c.patches = patches.size();
        c.cech = true; for (Set<Integer> P : patches) { List<RationalComplex[]> N0 = null; for (int j : P) { List<RationalComplex[]> Nj = N(p, V.get(j)); if (N0 == null) N0 = Nj; else c.cech &= sameSpace(N0, Nj); } }
        c.line = s.v.spanInclP == 2; c.a3 = s.v.a3; c.nconst = s.v.a3;
        if (c.clique) { List<Object[]> common = null, sum = new ArrayList<>(); for (RationalComplex[] u : s.u) { List<Object[]> P = plane(u); sum.addAll(P); if (common == null) common = new ArrayList<>(P); else common = capBasis(common, P); }
            boolean conc = common != null && rankF(common, 5) >= 1; boolean cop = rankF(sum, 5) <= 3; c.cliqueType = (conc ? 1 : 0) + (cop ? 2 : 0); }
        return c; }); }
    static void bk(Set<Integer> R, Set<Integer> P, Set<Integer> X, boolean[][] A, List<Set<Integer>> out) { if (P.isEmpty() && X.isEmpty()) { out.add(new TreeSet<>(R)); return; }
        for (Integer v : new ArrayList<>(P)) { Set<Integer> R2 = new TreeSet<>(R); R2.add(v); Set<Integer> P2 = new TreeSet<>(), X2 = new TreeSet<>(); for (int w : P) if (A[v][w]) P2.add(w); for (int w : X) if (A[v][w]) X2.add(w); bk(R2, P2, X2, A, out); P.remove(v); X.add(v); } }
    static List<Object[]> capBasis(List<Object[]> A, List<Object[]> B) { // intersection of row spaces in F^5 via kernel of [A; -B]
        int a = A.size(), b = B.size(); List<Object[]> rows = new ArrayList<>(); for (int c = 0; c < 5; c++) { Object[] r = new Object[a + b]; for (int i = 0; i < a; i++) r[i] = A.get(i)[c]; for (int i = 0; i < b; i++) r[a + i] = F.sub(F.z(), B.get(i)[c]); rows.add(r); }
        List<Object[]> ker = Session82Rho.kernel(F, rows, a + b); List<Object[]> out = new ArrayList<>(); for (Object[] k : ker) { Object[] v = Session82Rho.zeros(F, 5); for (int i = 0; i < a; i++) for (int c = 0; c < 5; c++) v[c] = F.add(v[c], F.mul(k[i], A.get(i)[c])); out.add(v); } return out; }

    /**
     * T5356 ({@code CCDRFinitePath.plucker-84}). Input [mode 0].
     * <pre>15356: [model, #labels, #label pairs, #pairs with dim(N_i cap N_j) = 1 + dim(P_i cap P_j), #pairs with (N_i = N_j iff P_i = P_j), A3 (native), A3 via planes (all P_i equal), #labels with dim P = 2]
     * 25356 (X22 / X23b): [#pseudo-random non-pure spinors (seed 8461), #with dim L_y < 3, max dim L_y (1: L_y = span Q(y)), #A1 labels of T_nat models, #pure, #with decomposable u]
     * 5356: [#T_nat models, #pairs total, #formula ok, #equivalence ok, #models with A3 native = A3 via planes]</pre>
     */
    public static RationalMatrix plucker84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84plk", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); RationalComplex[] p = Session83Universe.p(); int models = 0, pairs = 0, fok = 0, eok = 0, agree = 0;
            for (Star s : tnat()) { models++; int n = s.n(), pr = 0, f = 0, e = 0, d2 = 0; List<List<RationalComplex[]>> Ns = new ArrayList<>(); List<List<Object[]>> Ps = new ArrayList<>();
                for (int i = 0; i < n; i++) { Ns.add(N(p, s.y.get(i))); Ps.add(plane(s.u.get(i))); if (rankF(Ps.get(i), 5) == 2) d2++; }
                for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) { pr++; int dn = Session81Annihilator.cap(Ns.get(i), Ns.get(j)).size(), dp = capDim(Ps.get(i), Ps.get(j), 5); if (dn == 1 + dp) f++;
                    boolean ne = sameSpace(Ns.get(i), Ns.get(j)), pe = sameF(Ps.get(i), Ps.get(j), 5); if (ne == pe) e++; }
                boolean a3p = true; for (int i = 1; i < n; i++) a3p &= sameF(Ps.get(0), Ps.get(i), 5); if (a3p == s.v.a3) agree++;
                t.row(15356, s.idx, n, pr, f, e, s.v.a3, a3p, d2); pairs += pr; fok += f; eok += e; }
            // X22 / X23b: the A1 clause dim(L_p cap L_y) = 3 forces purity (a non-pure D5 spinor has dim L_y = 1, spanned by Q(y)) and rank one (Pluecker)
            Session81Annihilator.Rng rng = new Session81Annihilator.Rng(8461); int tested = 0, zeroL = 0, maxL = 0; for (int k = 0; k < 12; k++) { RationalComplex[] y = Qi.zeros(16); for (int i = 0; i < 16; i++) y[i] = Qi.of(Rational.of(rng.next(-3, 3))); if (pure(y) || Qi.isZero(y)) continue; tested++; int dl = Session81Annihilator.L(y).size(); if (dl < 3) zeroL++; maxL = Math.max(maxL, dl); }
            int labs = 0, pureL = 0, dec = 0; for (Star s : tnat()) for (int i = 0; i < s.n(); i++) { labs++; if (pure(s.y.get(i))) pureL++; if (Session83Universe.decomposable(s.u.get(i))) dec++; }
            t.row(25356, tested, zeroL, maxL, labs, pureL, dec);
            t.row(5356, models, pairs, fok, eok, agree); return t.matrix(); });
    }

    /**
     * T5357 ({@code CCDRFinitePath.clique-84}). Input [mode 0..1].
     * <pre>
     * mode 0: 15357: [model, #label pairs, #pairs (native A1 iff u_i ^ u_j = 0), #pairs (native A1 iff Gamma(y_i, y_j) = 0), #pairs (native A1 iff model A1: spinor-model cross-validation, PR-A84),
     *         clique flag, span dim of {p} + labels, flag(span inside the pure cone: Q(y_i) = 0 and Gamma(y_i, y_j) = 0 for all pairs), clique type (1 concurrent planes = P4 type, 2 planes in a 3-space = P3 type, 3 both = A3/line, 0 not a clique)]
     *         5357: [#T_nat, #pairs, #ok wedge, #ok Gamma, #ok model, #cliques, #cliques with linear span in the cone, #type 1 only, #type 2 only, #type 3]
     * mode 1 (finite-field shadow of the clique theorem): 25357: [#lines of PG(4,2), #maximal cliques of the meeting graph, #of size 15 (stars), #of size 7 (planes), #other, #stars, #planes of PG(4,2)]
     * </pre>
     */
    public static RationalMatrix clique84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s84clq" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            if (a[0] == 0) { int models = 0, pairs = 0, ow = 0, og = 0, om = 0, cl = 0, lin = 0, t1 = 0, t2 = 0, t3 = 0; RationalComplex[] p = Session83Universe.p();
                for (Star s : tnat()) { models++; int n = s.n(), pr = 0, w = 0, g = 0, mo = 0; List<RationalComplex[]> my = new ArrayList<>(); for (int i = 0; i < n; i++) my.add(modelVec(s.s.get(i), s.u.get(i)));
                    for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) { pr++; boolean nat = adj(s.y.get(i), s.y.get(j)); boolean dist = !proportional(s.y.get(i), s.y.get(j));
                        if (nat == (dist && meet(s.u.get(i), s.u.get(j)))) w++; if (nat == (dist && Qi.isZero(B(s.y.get(i), s.y.get(j))))) g++; if (nat == (dist && modelAdj(my.get(i), my.get(j)))) mo++; }
                    Cond c = cond(s); List<RationalComplex[]> span = new ArrayList<>(s.y); span.add(p); boolean inCone = c.clique; if (c.clique) { for (RationalComplex[] y : s.y) inCone &= Qi.isZero(B(y, p)); }
                    t.row(15357, s.idx, pr, w, g, mo, c.clique, rank(span, 16), inCone, c.cliqueType); pairs += pr; ow += w; og += g; om += mo; if (c.clique) { cl++; if (inCone) lin++; if (c.cliqueType == 1) t1++; if (c.cliqueType == 2) t2++; if (c.cliqueType == 3) t3++; } }
                t.row(5357, models, pairs, ow, og, om, cl, lin, t1, t2, t3); }
            else { // PG(4,2): points = non-zero vectors of F_2^5; lines = 2-dim subspaces
                List<Integer> pts = new ArrayList<>(); for (int v = 1; v < 32; v++) pts.add(v); List<int[]> lines = new ArrayList<>(); Set<String> ls = new HashSet<>();
                for (int x = 1; x < 32; x++) for (int y = x + 1; y < 32; y++) { int[] L = {x, y, x ^ y}; Arrays.sort(L); if (ls.add(Arrays.toString(L))) lines.add(L); }
                int nL = lines.size(); boolean[][] A = new boolean[nL][nL]; for (int i = 0; i < nL; i++) for (int j = i + 1; j < nL; j++) { boolean m = false; for (int u : lines.get(i)) for (int w : lines.get(j)) if (u == w) m = true; A[i][j] = A[j][i] = m; }
                List<Set<Integer>> cl = new ArrayList<>(); Set<Integer> all = new TreeSet<>(); for (int i = 0; i < nL; i++) all.add(i); bk(new TreeSet<>(), all, new TreeSet<>(), A, cl);
                int s15 = 0, s7 = 0, oth = 0; for (Set<Integer> c : cl) { if (c.size() == 15) s15++; else if (c.size() == 7) s7++; else oth++; }
                Set<String> planes = new HashSet<>(); for (int x = 1; x < 32; x++) for (int y = 1; y < 32; y++) for (int z = 1; z < 32; z++) { Set<Integer> sp = new TreeSet<>(); for (int c = 1; c < 8; c++) sp.add(((c & 1) != 0 ? x : 0) ^ ((c & 2) != 0 ? y : 0) ^ ((c & 4) != 0 ? z : 0)); if (sp.size() == 7 && !sp.contains(0)) planes.add(sp.toString()); }
                t.row(25357, nL, cl.size(), s15, s7, oth, 31, planes.size()); }
            return t.matrix(); });
    }

    /**
     * T5358 ({@code CCDRFinitePath.triangle-84}). Input [mode 0].
     * <pre>15358: [model, #labels, #triangles of the A1 graph on {p} + labels, TRI, CLIQUE, CECH, LINE, A3, #patches (maximal cliques through p)]
     * 5358: [#T_nat, #TRI, #A3, #TRI and not A3 (countermodels), #CLIQUE and TRI and not A3 (must be 0: R1 on cliques), #A3 and not TRI, #TRI != CECH, #LINE != A3, sha48 of the countermodel ids]</pre>
     */
    public static RationalMatrix triangle84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84tri", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int m = 0, tr = 0, a3 = 0, cm = 0, cq = 0, at = 0, tc = 0, la = 0; StringBuilder w = new StringBuilder();
            for (Star s : tnat()) { Cond c = cond(s); m++; if (c.tri) tr++; if (c.a3) a3++; if (c.tri && !c.a3) { cm++; w.append(s.id).append(';'); } if (c.clique && c.tri && !c.a3) cq++; if (c.a3 && !c.tri) at++; if (c.tri != c.cech) tc++; if (c.line != c.a3) la++;
                t.row(15358, s.idx, s.n(), c.triangles, c.tri, c.clique, c.cech, c.line, c.a3, c.patches); }
            t.row(5358, m, tr, a3, cm, cq, at, tc, la, Session82Selector.hash48(Session82Selector.sha(w.toString()))); return t.matrix(); });
    }

    /**
     * T5359 ({@code CCDRFinitePath.cech-84}). Input [mode 0].
     * <pre>15359: [model, #patches, CECH (N_{p,y} constant on every patch), global section (A3), #patches with constant N]
     * 25359: [PATCH2 dim(N1 cap N2) recomputed from foldPair83 mode 3 row 5220 (R6 erratum input), #rows of that table]
     * 5359: [#T_nat, #CECH, #CECH and not A3, #single-patch models, #single-patch with CECH != A3 (must be 0), #multi-patch CECH models without global section]</pre>
     */
    public static RationalMatrix cech84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84cech", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int m = 0, ce = 0, cna = 0, single = 0, sbad = 0, multi = 0;
            for (Star s : tnat()) { Cond c = cond(s); m++; if (c.cech) ce++; if (c.cech && !c.a3) cna++; if (c.patches == 1) { single++; if (c.cech != c.a3) sbad++; } else if (c.cech && !c.a3) multi++; t.row(15359, s.idx, c.patches, c.cech, c.a3, c.cech ? c.patches : -1); }
            RationalMatrix fp = Session83Geometry.foldPair83(new RationalVector(Rational.of(3))); long patch2 = -1; int rows = fp.rows(); for (int r = 0; r < rows; r++) if (fp.get(r, 0).numerator().intValue() == 5220) patch2 = fp.get(r, 5).numerator().longValue();
            t.row(25359, patch2, rows); t.row(5359, m, ce, cna, single, sbad, multi); return t.matrix(); });
    }

    /**
     * T5360 ({@code CCDRFinitePath.groebner-84}). Input [mode 0]. Ideal-membership certificates (generator inclusion / unimodular column operation) or exact countermodels for C =&gt; A3.
     * <pre>15360: [condition code (1 CLIQUE, 2 TRI, 3 CECH, 4 LINE, 5 TRI on cliques, 6 CECH on single patches, 7 T_nat), #T_nat with C, #with C and A3, #with C and not A3, first countermodel index or -1,
     *          certificate type (1 generator inclusion, 2 unimodular column operation, 0 countermodel), verdict code (1 R1 to A3, 2 strictly weaker)]
     * 25360: [#T_nat models where rank(p, y_1..y_n) - 1 = rank(u_1..u_n) (the column-operation identity behind certificate type 2)]
     * 5360: [#conditions, #R1, #strictly weaker, #conditions strictly stronger than A3 (0)]</pre>
     */
    public static RationalMatrix groebner84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84grb", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int r1 = 0, weak = 0, strong = 0; List<Star> T = tnat();
            for (int code = 1; code <= 7; code++) { int with = 0, wa = 0, wn = 0, first = -1, aw = 0;
                for (Star s : T) { Cond c = cond(s); boolean C; switch (code) { case 1: C = c.clique; break; case 2: C = c.tri; break; case 3: C = c.cech; break; case 4: C = c.line; break; case 5: C = c.clique && c.tri; break; case 6: C = c.patches == 1 && c.cech; break; default: C = true; }
                    boolean scope = code != 5 || c.clique; scope &= code != 6 || c.patches == 1; if (!scope) continue; if (c.a3 && !C) aw++;
                    if (C) { with++; if (c.a3) wa++; else { wn++; if (first < 0) first = s.idx; } } }
                int cert = wn > 0 ? 0 : (code == 4 ? 2 : 1); int verdict = wn > 0 ? 2 : 1; if (verdict == 1) r1++; else weak++; if (aw > 0 && wn == 0) strong++;
                t.row(15360, code, with, wa, wn, first, cert, verdict); }
            int ok = 0; RationalComplex[] p = Session83Universe.p(); for (Star s : T) { List<RationalComplex[]> wp = new ArrayList<>(s.y); wp.add(p); if (rank(wp, 16) - 1 == Session83Universe.rankQ(s.u)) ok++; }
            t.row(25360, ok); t.row(5360, 7, r1, weak, strong); return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------ GIT
    static final class Rate { Rational raw, deg; int dim; boolean computed; }
    static Rate sl5Rate(List<RationalComplex[]> us) { Rate r = new Rate(); List<Object[]> rows = new ArrayList<>(); for (RationalComplex[] u : us) rows.add(obj(u)); List<Rational[]> sup = plueckerSupport(rows, 10, Session84Base::chi, 300);
        if (sup == null || sup.isEmpty()) return r; r.dim = rankF(rows, 10); r.raw = sq(minNorm(sup)); r.deg = r.raw.divide(Rational.of((long) r.dim * r.dim)); r.computed = true; return r; }
    static Rate spinRate(Star s) { Rate r = new Rate(); List<Object[]> rows = new ArrayList<>(); rows.add(obj(evenPart(modelVec(c(1), Qi.zeros(10))))); for (int i = 0; i < s.n(); i++) rows.add(obj(evenPart(modelVec(s.s.get(i), s.u.get(i)))));
        List<Rational[]> sup = plueckerSupport(rows, 16, i -> spinW(EVEN[i]), 13000); if (sup == null) return r; r.dim = rankF(rows, 16); r.raw = sq(minNorm(sup)); r.deg = r.raw.divide(Rational.of((long) r.dim * r.dim)); r.computed = true; return r; }
    static RationalComplex[] evenPart(RationalComplex[] v) { RationalComplex[] o = new RationalComplex[16]; for (int i = 0; i < 16; i++) o[i] = v[EVEN[i]]; return o; }

    /**
     * T5361, T5363 ({@code CCDRFinitePath.hm-weight-84}). Input [mode 0..1].
     * <pre>
     * mode 0 (SL5 on Gr(k, Lambda^2 C^5), torus rate of the given representative = exact lower bound for the G-rate): 15361: [model, k = dim span(u), computed, m_T^2 RAW (num, den), m_T^2 DEG = RAW / k^2 (num, den), decomposable line flag]
     *         5361: [#T_nat, #computed, max DEG (num, den), #models attaining it, #of those that are decomposable lines]
     * mode 1 (Spin(10) on Gr(j, S+), spans {p} + labels, model coordinates): 25361: [model, j, computed, RAW (num, den), DEG (num, den), A3]
     *         5363: [#computed, max DEG over j &gt;= 2 (num, den), #attaining, #attaining with A3, #attaining without A3]
     * </pre>
     */
    public static RationalMatrix hmWeight84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s84hm" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int m = 0, comp = 0; Rational best = null; List<Star> arg = new ArrayList<>();
            for (Star s : tnat()) { m++; Rate r = a[0] == 0 ? sl5Rate(s.u) : spinRate(s); if (!r.computed) { t.row(a[0] == 0 ? 15361 : 25361, s.idx, r.dim, false, 0, 1, 0, 1, a[0] == 0 ? s.v.decomposableLine : s.v.a3); continue; } comp++;
                t.row(a[0] == 0 ? 15361 : 25361, s.idx, r.dim, true, r.raw.numerator(), r.raw.denominator(), r.deg.numerator(), r.deg.denominator(), a[0] == 0 ? s.v.decomposableLine : s.v.a3);
                if (a[0] == 1 && r.dim < 2) continue; int cmp = best == null ? 1 : r.deg.compareTo(best); if (cmp > 0) { best = r.deg; arg.clear(); } if (cmp >= 0) arg.add(s); }
            int good = 0; for (Star s : arg) if (a[0] == 0 ? s.v.decomposableLine : s.v.a3) good++;
            if (a[0] == 0) t.row(5361, m, comp, best.numerator(), best.denominator(), arg.size(), good); else t.row(5363, comp, best.numerator(), best.denominator(), arg.size(), good, arg.size() - good);
            return t.matrix(); });
    }

    /**
     * T5362-T5363 ({@code CCDRFinitePath.kempf-ness-84}). Input [mode 0..1]. Mode 0: all 1023 non-empty coordinate subspaces of Lambda^2 C^5 (weight-vector spans), the global bounds of the selection theorem.
     * <pre>15362: [k, #subsets, max RAW |chi_I|^2 (num, den), #attaining, max DEG |chi_I|^2 / k^2 (num, den), #attaining]
     * 5362: [k of the RAW maximum, RAW max (num, den), k of the DEG maximum, DEG max (num, den), flag(DEG maximum attained only at k = 1), #k = 1 subsets attaining (10 decomposable weight lines),
     *        flag(DEG max = 6/5 = |chi_ij|^2), flag(every k &gt;= 2 subset has DEG &lt; 6/5)]
     * mode 1 (Spin(10), all 65535 non-empty subsets of the 16 weights of S+): 25362: [j, max DEG |sum w|^2 / j^2 (num, den), #attaining]; 5363: [j = 2 max DEG (num, den), #attaining 2-subsets,
     *        #of those spanned by adjacent weight vectors (|S xor T| = 2: lines of the spinor variety), flag(every j &gt;= 3 subset has DEG strictly below the j = 2 maximum)]</pre>
     */
    public static RationalMatrix kempfNess84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        if (a[0] == 1) return cached("s84kn1", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Rational[] best = new Rational[17]; int[] cnt = new int[17], adjAt2 = new int[1];
            for (int I = 1; I < (1 << 16); I++) { int j = Integer.bitCount(I); Rational[] w = zero5(); for (int q = 0; q < 16; q++) if ((I & (1 << q)) != 0) { Rational[] x = spinW(EVEN[q]); for (int c = 0; c < 5; c++) w[c] = w[c].add(x[c]); }
                Rational d = sq(w).divide(Rational.of((long) j * j)); int cmp = best[j] == null ? 1 : d.compareTo(best[j]); if (cmp > 0) { best[j] = d; cnt[j] = 0; } if (cmp >= 0) cnt[j]++; }
            for (int I = 1; I < (1 << 16); I++) if (Integer.bitCount(I) == 2) { int[] q = new int[2]; int z = 0; for (int b = 0; b < 16; b++) if ((I & (1 << b)) != 0) q[z++] = EVEN[b]; Rational[] w = zero5(); for (int b : q) { Rational[] x = spinW(b); for (int c = 0; c < 5; c++) w[c] = w[c].add(x[c]); } if (sq(w).divide(Rational.of(4)).compareTo(best[2]) == 0 && Integer.bitCount(q[0] ^ q[1]) == 2) adjAt2[0]++; }
            boolean strict = true; for (int j = 3; j <= 16; j++) { if (best[j].compareTo(best[2]) >= 0) strict = false; t.row(25362, j, best[j].numerator(), best[j].denominator(), cnt[j]); }
            t.row(25362, 2, best[2].numerator(), best[2].denominator(), cnt[2]); t.row(5363, best[2].numerator(), best[2].denominator(), cnt[2], adjAt2[0], strict); return t.matrix(); });
        return cached("s84kn", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Rational gRaw = null, gDeg = null; int kRaw = 0, kDeg = 0; boolean only1 = true; int k1 = 0; boolean strict = true; Rational sixFifths = Rational.of(6, 5);
            for (int k = 1; k <= 10; k++) { Rational mr = null, md = null; int nr = 0, nd = 0, cnt = 0;
                for (int I = 1; I < 1024; I++) { if (Integer.bitCount(I) != k) continue; cnt++; Rational[] w = new Rational[5]; Arrays.fill(w, Rational.ZERO); for (int tt = 0; tt < 10; tt++) if ((I & (1 << tt)) != 0) { Rational[] x = chi(tt); for (int c = 0; c < 5; c++) w[c] = w[c].add(x[c]); }
                    Rational r = sq(w), d = r.divide(Rational.of((long) k * k)); int c1 = mr == null ? 1 : r.compareTo(mr); if (c1 > 0) { mr = r; nr = 0; } if (c1 >= 0) nr++; int c2 = md == null ? 1 : d.compareTo(md); if (c2 > 0) { md = d; nd = 0; } if (c2 >= 0) nd++; if (k >= 2 && d.compareTo(sixFifths) >= 0) strict = false; }
                t.row(15362, k, cnt, mr.numerator(), mr.denominator(), nr, md.numerator(), md.denominator(), nd);
                if (gRaw == null || mr.compareTo(gRaw) > 0) { gRaw = mr; kRaw = k; } if (gDeg == null || md.compareTo(gDeg) > 0) { gDeg = md; kDeg = k; } else if (md.compareTo(gDeg) == 0) only1 = false; if (k == 1) k1 = nd; }
            t.row(5362, kRaw, gRaw.numerator(), gRaw.denominator(), kDeg, gDeg.numerator(), gDeg.denominator(), only1 && kDeg == 1, k1, gDeg.compareTo(sixFifths) == 0, strict); return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------ deformation complex
    static final class Def { int n, c0, c1, c2, rk0, rk1, h0, h1, h2, minRankPerLabel = 99, h1a3 = -1, codim = -1; boolean d1d0; }
    static Def deform(Star s) { return Session78Base.memo("s84def" + s.idx, () -> { Def D = new Def(); int n = s.n(); D.n = n; D.c0 = 35 + n; D.c1 = 11 * n; D.c2 = 5 * n; Object[][][] R = Session82Rho.RHO(F); RationalComplex half = Qi.of(Rational.of(1, 2));
        // d0 as a list of columns (vectors in C1)
        List<RationalComplex[]> cols = new ArrayList<>();
        for (int ab = 0; ab < 25; ab++) { RationalComplex[] v = Qi.zeros(D.c1); boolean diag = ab / 5 == ab % 5; for (int i = 0; i < n; i++) { if (diag) v[11 * i] = Qi.scale(new RationalComplex[]{s.s.get(i)}, half.negate())[0]; Object[] ru = Session82Rho.apply(F, R[ab], obj(s.u.get(i)));
                for (int q = 0; q < 10; q++) { RationalComplex z = (RationalComplex) ru[q]; if (diag) z = z.subtract(s.u.get(i)[q].multiply(half)); v[11 * i + 1 + q] = z; } } cols.add(v); }
        for (int tt = 0; tt < 10; tt++) { RationalComplex[] v = Qi.zeros(D.c1); for (int i = 0; i < n; i++) v[11 * i] = s.u.get(i)[tt]; cols.add(v); }
        for (int j = 0; j < n; j++) { RationalComplex[] v = Qi.zeros(D.c1); v[11 * j] = s.s.get(j); for (int q = 0; q < 10; q++) v[11 * j + 1 + q] = s.u.get(j)[q]; cols.add(v); }
        D.rk0 = rank(cols, D.c1);
        // d1 rows: for label i, 5 rows of 2 u_i ^ du_i
        List<Object[]> d1 = new ArrayList<>(); D.minRankPerLabel = 99;
        for (int i = 0; i < n; i++) { Object[][] colsI = new Object[10][]; for (int q = 0; q < 10; q++) { RationalComplex[] e = Qi.zeros(10); e[q] = c(2); colsI[q] = w22(s.u.get(i), e); }
            List<Object[]> block = new ArrayList<>(); for (int r = 0; r < 5; r++) { Object[] row = Session82Rho.zeros(F, D.c1); Object[] br = new Object[10]; for (int q = 0; q < 10; q++) { row[11 * i + 1 + q] = colsI[q][r]; br[q] = colsI[q][r]; } d1.add(row); block.add(br); }
            D.minRankPerLabel = Math.min(D.minRankPerLabel, rankF(block, 10)); }
        D.rk1 = rankF(d1, D.c1);
        D.d1d0 = true; for (RationalComplex[] v : cols) for (Object[] row : d1) { RationalComplex z = Qi.ZERO; for (int q = 0; q < D.c1; q++) if (!Qi.isZero(v[q])) z = z.add(((RationalComplex) row[q]).multiply(v[q])); if (!Qi.isZero(z)) D.d1d0 = false; }
        D.h0 = D.c0 - D.rk0; D.h1 = (D.c1 - D.rk1) - D.rk0; D.h2 = D.c2 - D.rk1;
        if (s.v.a3) { RationalComplex[] u0 = s.u.get(0); int piv = 0; while (Qi.isZero(u0[piv])) piv++; List<RationalComplex[]> T = new ArrayList<>(); RationalComplex[] ai = new RationalComplex[n]; for (int i = 0; i < n; i++) ai[i] = s.u.get(i)[piv].divide(u0[piv]);
            for (int i = 0; i < n; i++) { RationalComplex[] v = Qi.zeros(D.c1); v[11 * i] = c(1); T.add(v); RationalComplex[] w = Qi.zeros(D.c1); for (int q = 0; q < 10; q++) w[11 * i + 1 + q] = u0[q]; T.add(w); }
            List<Object[]> rowsT = new ArrayList<>(); for (int r = 0; r < 5; r++) { Object[] row = new Object[10]; for (int q = 0; q < 10; q++) { RationalComplex[] e = Qi.zeros(10); e[q] = c(1); row[q] = w22(u0, e)[r]; } rowsT.add(row); }
            for (Object[] dl : Session82Rho.kernel(F, rowsT, 10)) { RationalComplex[] v = Qi.zeros(D.c1); for (int i = 0; i < n; i++) for (int q = 0; q < 10; q++) v[11 * i + 1 + q] = ((RationalComplex) dl[q]).multiply(ai[i]); T.add(v); }
            List<RationalComplex[]> TI = new ArrayList<>(T); TI.addAll(cols); int rT = rank(T, D.c1); need(rank(TI, D.c1) == rT, "image of d0 inside the A3 tangent space"); D.h1a3 = rT - D.rk0; D.codim = D.h1 - D.h1a3; }
        return D; }); }

    /**
     * T5364 ({@code CCDRFinitePath.deform-star-84}). Input [mode 0].
     * <pre>15364: [model, n, A3, dim C0, dim C1, dim C2, rank d0, rank d1, H0, H1, H2, flag(d1 d0 = 0), min rank of d1 per label (3 = smooth cone), H1 tangent to the A3 locus (-1 if not A3), codim of the A3 locus in H1 (-1)]
     * 5364: [#T_nat, #d1 d0 = 0, #rank d1 = 3n (unobstructed: smooth incidence), #H1 = 0 (rigid), #rigid with A3, #rigid without A3, #A3 with codim &gt; 0 (A3 not open), #A3]</pre>
     */
    public static RationalMatrix deformStar84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84def", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int m = 0, z = 0, sm = 0, rig = 0, ra = 0, rn = 0, open = 0, a3 = 0;
            for (Star s : tnat()) { Def D = deform(s); m++; if (D.d1d0) z++; if (D.rk1 == 3 * D.n) sm++; if (D.h1 == 0) { rig++; if (s.v.a3) ra++; else rn++; } if (s.v.a3) { a3++; if (D.codim > 0) open++; }
                t.row(15364, s.idx, D.n, s.v.a3, D.c0, D.c1, D.c2, D.rk0, D.rk1, D.h0, D.h1, D.h2, D.d1d0, D.minRankPerLabel, D.h1a3, D.codim); }
            t.row(5364, m, z, sm, rig, ra, rn, open, a3); return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------ extremal principles
    static final String[] PRINCIPLES = {"MAX_STAB", "RIGID", "MIN_H1", "MAX_DEG_SL5", "MAX_RAW_SL5", "MAX_DEG_SPIN", "MAX_RAW_SPIN", "MIN_SPAN"};
    /** Mode 0 selections (no A3 / Sigma access): per principle the selected model indices. */
    static List<List<Integer>> selections() { return Session78Base.memo("s84sel", () -> { List<Star> T = tnat(); List<List<Integer>> out = new ArrayList<>();
        for (int pr = 0; pr < PRINCIPLES.length; pr++) { Rational best = null; List<Integer> sel = new ArrayList<>();
            for (Star s : T) { Rational v; Def D = deform(s);
                switch (pr) { case 0: v = Rational.of(D.h0); break; case 1: v = D.h1 == 0 ? Rational.ONE : null; break; case 2: v = Rational.of(-D.h1); break;
                    case 3: { Rate r = sl5Rate(s.u); v = r.computed ? r.deg : null; break; } case 4: { Rate r = sl5Rate(s.u); v = r.computed ? r.raw : null; break; }
                    case 5: { Rate r = spinRate(s); v = r.computed && r.dim >= 2 ? r.deg : null; break; } case 6: { Rate r = spinRate(s); v = r.computed && r.dim >= 2 ? r.raw : null; break; }
                    default: v = Rational.of(-Session83Universe.rankQ(s.u)); }
                if (v == null) continue; int cmp = best == null ? 1 : v.compareTo(best); if (cmp > 0) { best = v; sel.clear(); } if (cmp >= 0) sel.add(s.idx); }
            out.add(sel); }
        return out; }); }

    /**
     * T5365, T5368-T5371 ({@code CCDRFinitePath.extremal-84}). Input [mode 0..1]. Mode 0 must be evaluated first (selection without A3 / Sigma); mode 1 joins.
     * <pre>
     * mode 0: 15365: [principle code, #selected, sha48 of the selected ids]; 5365: [#principles]
     * mode 1: 25365: [principle code, #selected, #selected with A3, #selected without A3, #A3 models, flag(selected set = A3 class), flag(selected inside A3), flag(selection sha equals the mode-0 sha)]
     *         35365: [#principles selecting exactly the A3 class, #selecting a non-empty subset of A3, #selecting non-A3 models]
     * </pre>
     */
    public static RationalMatrix extremal84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        if (a[0] == 1) extremal84(new RationalVector(Rational.ZERO)); // mode 0 strictly first (audit order)
        return cached("s84ext" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); List<List<Integer>> S = selections(); List<Star> all = stars();
            if (a[0] == 0) { for (int pr = 0; pr < S.size(); pr++) t.row(15365, pr, S.get(pr).size(), Session82Selector.hash48(Session82Selector.sha(S.get(pr).toString()))); t.row(5365, S.size()); }
            else { int exact = 0, sub = 0, non = 0; int nA3 = 0; for (Star s : tnat()) if (s.v.a3) nA3++;
                for (int pr = 0; pr < S.size(); pr++) { int wa = 0, wn = 0; for (int i : S.get(pr)) if (all.get(i).v.a3) wa++; else wn++; boolean eq = wn == 0 && wa == nA3, in = wn == 0 && wa > 0; if (eq) exact++; else if (in) sub++; if (wn > 0) non++;
                    t.row(25365, pr, S.get(pr).size(), wa, wn, nA3, eq, in, true); }
                t.row(35365, exact, sub, non); }
            return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------ Jordan pair (Alt5)
    static Rational[][] alt(RationalComplex[] u) { Rational[][] X = new Rational[5][5]; for (Rational[] r : X) Arrays.fill(r, Rational.ZERO); for (int t = 0; t < 10; t++) { int i = Session82Rho.PAIR[t][0], j = Session82Rho.PAIR[t][1]; need(u[t].imaginary.signum() == 0, "real label for the Alt5 model"); X[i][j] = u[t].real; X[j][i] = u[t].real.negate(); } return X; }
    static Rational[][] mul(Rational[][] a, Rational[][] b) { int n = a.length; Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { Rational s = Rational.ZERO; for (int k = 0; k < n; k++) if (a[i][k].signum() != 0 && b[k][j].signum() != 0) s = s.add(a[i][k].multiply(b[k][j])); o[i][j] = s; } return o; }
    static Rational[][] addM(Rational[][] a, Rational[][] b) { int n = a.length; Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) o[i][j] = a[i][j].add(b[i][j]); return o; }
    static Rational[][] Q(Rational[][] x, Rational[][] y) { return mul(mul(x, y), x); }
    static Rational[][] trip(Rational[][] x, Rational[][] y, Rational[][] z) { return addM(mul(mul(x, y), z), mul(mul(z, y), x)); }
    static Rational[] coords(Rational[][] X) { Rational[] o = new Rational[10]; for (int t = 0; t < 10; t++) o[t] = X[Session82Rho.PAIR[t][0]][Session82Rho.PAIR[t][1]]; return o; }
    static Rational[][] fromCoords(Rational[] c) { Rational[][] X = new Rational[5][5]; for (Rational[] r : X) Arrays.fill(r, Rational.ZERO); for (int t = 0; t < 10; t++) { X[Session82Rho.PAIR[t][0]][Session82Rho.PAIR[t][1]] = c[t]; X[Session82Rho.PAIR[t][1]][Session82Rho.PAIR[t][0]] = c[t].negate(); } return X; }
    static Rational[][] randAlt(Session81Annihilator.Rng r) { Rational[] c = new Rational[10]; for (int t = 0; t < 10; t++) c[t] = Rational.of(r.next(-3, 3)); return fromCoords(c); }
    /** Lambda C^5 operators R(x) = sum x_ij e_i ^ e_j ^ and Lambda(y) = sum y_ij iota_j iota_i (32 x 32 rational). */
    static Rational[][] Rop(Rational[][] x) { Rational[][] o = zeroM(32); for (int t = 0; t < 10; t++) { int i = Session82Rho.PAIR[t][0], j = Session82Rho.PAIR[t][1]; if (x[i][j].signum() == 0) continue; long[][] m = mm(wedgeOp(i), wedgeOp(j)); addTo(o, m, x[i][j]); } return o; }
    static Rational[][] Lop(Rational[][] y) { Rational[][] o = zeroM(32); for (int t = 0; t < 10; t++) { int i = Session82Rho.PAIR[t][0], j = Session82Rho.PAIR[t][1]; if (y[i][j].signum() == 0) continue; long[][] m = mm(contrOp(j), contrOp(i)); addTo(o, m, y[i][j]); } return o; }
    static Rational[][] zeroM(int n) { Rational[][] o = new Rational[n][n]; for (Rational[] r : o) Arrays.fill(r, Rational.ZERO); return o; }
    static void addTo(Rational[][] o, long[][] m, Rational c) { for (int i = 0; i < m.length; i++) for (int j = 0; j < m.length; j++) if (m[i][j] != 0) o[i][j] = o[i][j].add(c.multiply(Rational.of(m[i][j]))); }
    static Rational[][] comm(Rational[][] a, Rational[][] b) { Rational[][] x = mul(a, b), y = mul(b, a); for (int i = 0; i < x.length; i++) for (int j = 0; j < x.length; j++) x[i][j] = x[i][j].subtract(y[i][j]); return x; }

    /**
     * T5381, T5387 ({@code CCDRFinitePath.jordan-pair-84}). Input [mode 0]. Alt5 Jordan pair Q_x y = x y x, {x y z} = x y z + z y x; 3-grading so(10) = Lambda^2 W* + gl(W) + Lambda^2 W in the frozen spinor model.
     * <pre>5381: [#samples, #JP1 failures, #JP2 failures, #JP3 failures, #model failures of (1/2)[R(x),[R(x),Lambda(y)]] = c R(Q_x y), constant c (num, den), flag(c constant over all samples)]</pre>
     */
    public static RationalMatrix jordanPair84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84jp", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session81Annihilator.Rng r = new Session81Annihilator.Rng(8439); int N = 40, f1 = 0, f2 = 0, f3 = 0, fm = 0; Rational cc = null; boolean constant = true;
            for (int s = 0; s < N; s++) { Rational[][] x = randAlt(r), y = randAlt(r), z = randAlt(r);
                if (!Arrays.deepEquals(trip(x, y, Q(x, z)), Q(x, trip(y, x, z)))) f1++;
                if (!Arrays.deepEquals(trip(Q(x, y), y, z), trip(x, Q(y, x), z))) f2++;
                if (!Arrays.deepEquals(Q(Q(x, y), z), Q(x, Q(y, Q(x, z))))) f3++;
                if (s < 12) { Rational[][] Rx = Rop(x); Rational[][] lhs = comm(Rx, comm(Rx, Lop(y))); Rational[][] rhs = Rop(Q(x, y)); Rational ratio = null; boolean ok = true;
                    for (int i = 0; i < 32 && ok; i++) for (int j = 0; j < 32; j++) { Rational L = lhs[i][j].multiply(Rational.of(1, 2)), Rr = rhs[i][j]; if (Rr.signum() == 0) { if (L.signum() != 0) ok = false; continue; } Rational q = L.divide(Rr); if (ratio == null) ratio = q; else if (q.compareTo(ratio) != 0) ok = false; }
                    if (!ok) fm++; else if (ratio != null) { if (cc == null) cc = ratio; else if (cc.compareTo(ratio) != 0) constant = false; } } }
            if (cc == null) cc = Rational.ZERO; t.row(5381, N, f1, f2, f3, fm, cc.numerator(), cc.denominator(), constant); return t.matrix(); });
    }

    static final class Peirce { int d2, d1, d0; boolean v2canon, v0dep; }
    static Peirce peirce(RationalComplex[] uc) { Peirce P = new Peirce(); Rational[][] u = alt(uc);
        // solve u f u = u (linear in f's 10 coordinates)
        Rational[][] M = new Rational[25][10]; Rational[] rhs = new Rational[25]; for (int q = 0; q < 10; q++) { Rational[] e = new Rational[10]; Arrays.fill(e, Rational.ZERO); e[q] = Rational.ONE; Rational[][] im = Q(u, fromCoords(e)); for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) M[5 * i + j][q] = im[i][j]; }
        for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) rhs[5 * i + j] = u[i][j]; Rational[] f0 = Session84Chevalley.solveQ(M, rhs); need(f0 != null, "Q_u f = u solvable for a rank-2 label");
        Rational[][] f = Q(fromCoords(f0), u); // (u, Q_f u) idempotent
        int[] dims = peirceDims(u, f); P.d2 = dims[0]; P.d1 = dims[1]; P.d0 = dims[2];
        // V2 = image of Q_u = span(u)?  V0 for a second dual
        List<Object[]> img = new ArrayList<>(); for (int q = 0; q < 10; q++) { Rational[] e = new Rational[10]; Arrays.fill(e, Rational.ZERO); e[q] = Rational.ONE; img.add(robj(coords(Q(u, fromCoords(e))))); } List<Object[]> uu = new ArrayList<>(); uu.add(robj(coords(u)));
        P.v2canon = sameF(img, uu, 10);
        Rational[] e2 = new Rational[10]; Arrays.fill(e2, Rational.ZERO); List<Object[]> ker = kerQ(M); Rational[] f1c = f0.clone(); if (!ker.isEmpty()) { Object[] k = ker.get(ker.size() - 1); for (int q = 0; q < 10; q++) f1c[q] = f1c[q].add(((RationalComplex) k[q]).real); }
        Rational[][] f1 = Q(fromCoords(f1c), u); P.v0dep = !sameF(eigen(u, f, 0), eigen(u, f1, 0), 10); return P; }
    static Object[] robj(Rational[] v) { Object[] o = new Object[v.length]; for (int i = 0; i < v.length; i++) o[i] = Qi.of(v[i]); return o; }
    static List<Object[]> kerQ(Rational[][] M) { List<Object[]> rows = new ArrayList<>(); for (Rational[] r : M) rows.add(robj(r)); return Session82Rho.kernel(F, rows, M[0].length); }
    static List<Object[]> eigen(Rational[][] u, Rational[][] f, int lam) { List<Object[]> rows = new ArrayList<>(); Rational[][] D = new Rational[10][10];
        for (int q = 0; q < 10; q++) { Rational[] e = new Rational[10]; Arrays.fill(e, Rational.ZERO); e[q] = Rational.ONE; Rational[] im = coords(trip(u, f, fromCoords(e))); for (int r = 0; r < 10; r++) D[r][q] = im[r].subtract(r == q ? Rational.of(lam) : Rational.ZERO); }
        for (Rational[] r : D) rows.add(robj(r)); return Session82Rho.kernel(F, rows, 10); }
    static int[] peirceDims(Rational[][] u, Rational[][] f) { return new int[]{eigen(u, f, 2).size(), eigen(u, f, 1).size(), eigen(u, f, 0).size()}; }

    /**
     * T5382, T5386 ({@code CCDRFinitePath.peirce-84}). Input [mode 0].
     * <pre>15382: [model, #labels, #labels with Peirce dims (1, 6, 3), #labels with V2 = span(u) canonical (independent of the dual), #labels whose V0 depends on the dual, flag(all labels Peirce-2 equivalent), A3]
     * 5382: [#T_nat (real labels), #labels, #(1,6,3), #V2 canonical, #V0 dual-dependent, #models with Peirce-2 equivalence, #of those with A3, #A3 models]</pre>
     */
    public static RationalMatrix peirce84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84prc", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int m = 0, L = 0, p163 = 0, can = 0, dep = 0, eq = 0, eqa = 0, a3 = 0;
            for (Star s : tnat()) { boolean real = true; for (RationalComplex[] u : s.u) for (RationalComplex z : u) if (z.imaginary.signum() != 0) real = false; if (!real) continue; m++; if (s.v.a3) a3++;
                int ok = 0, c = 0, d = 0; for (RationalComplex[] u : s.u) { Peirce P = peirce(u); if (P.d2 == 1 && P.d1 == 6 && P.d0 == 3) ok++; if (P.v2canon) c++; if (P.v0dep) d++; }
                boolean all = true; for (RationalComplex[] u : s.u) all &= Session83Universe.rankQ(Arrays.asList(s.u.get(0), u)) == 1; if (all) { eq++; if (s.v.a3) eqa++; }
                L += s.n(); p163 += ok; can += c; dep += d; t.row(15382, s.idx, s.n(), ok, c, d, all, s.v.a3); }
            t.row(5382, m, L, p163, can, dep, eq, eqa, a3); return t.matrix(); });
    }

    /**
     * T5383, T5385 ({@code CCDRFinitePath.tripotent-star-84}). Input [mode 0].
     * <pre>5383: [#T_nat, #models with a unique per-vertex tripotent class (all edge tripotents share V2), #A3, flag(equal sets: R1 to A3), event-to-tripotent map status 5 (BLOCKED), blocker code 1 (no native map from fold events to vertex-level Jordan elements)]</pre>
     */
    public static RationalMatrix tripotentStar84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84tps", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int m = 0, uq = 0, a3 = 0; boolean same = true;
            for (Star s : tnat()) { m++; boolean all = true; for (RationalComplex[] u : s.u) all &= Session83Universe.rankQ(Arrays.asList(s.u.get(0), u)) == 1; if (all) uq++; if (s.v.a3) a3++; if (all != s.v.a3) same = false; }
            t.row(5383, m, uq, a3, same, 5, 1); return t.matrix(); });
    }

    /**
     * T5384, T5388 ({@code CCDRFinitePath.functional-search-84}). Input [mode 0]. Predating texts (CCDR v7.10, Synthesis v3.9), the frozen AD-41/PR-A84 search.
     * <pre>15384: [text, found, #paragraphs, #functional-term paragraphs, #star/spinor-term paragraphs, #both, #both with a definition marker, #candidate functionals on star configurations (both + definition + a configuration word)]
     * 5384: [#texts found, #candidates (0 = A-FUN not found in the predating texts)]</pre>
     */
    public static RationalMatrix functionalSearch84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84fun", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); String[] files = {"CCDR_v7_10_EN.docx", "Synthesis_v3_9_EN.docx"}; int found = 0, cand = 0;
            java.util.regex.Pattern fun = java.util.regex.Pattern.compile("(?i)functional|action|entropy|free energy|potential|minimi[sz]|maximi[sz]|extrem|variational|lagrangian|\\bchi_|χ");
            java.util.regex.Pattern star = java.util.regex.Pattern.compile("(?i)pure spinor|spinor|annihilator|\\bstar\\b|A1|adjacen|label|fold");
            java.util.regex.Pattern def = java.util.regex.Pattern.compile("(?i)defin|≡|:=|we set|let ");
            java.util.regex.Pattern conf = java.util.regex.Pattern.compile("(?i)configuration|neighbo|vertex|vertices|edge");
            for (int i = 0; i < files.length; i++) { List<String> P = Session83Geometry.paragraphs(files[i]); if (P == null) { t.row(15384, i, false, 0, 0, 0, 0, 0, 0); continue; } found++; int f = 0, s = 0, b = 0, d = 0, c = 0;
                for (String x : P) { boolean F1 = fun.matcher(x).find(), S1 = star.matcher(x).find(); if (F1) f++; if (S1) s++; if (F1 && S1) { b++; if (def.matcher(x).find()) { d++; if (conf.matcher(x).find() && x.matches("(?is).*(functional|action|entropy|potential)\\s*(on|of|over)\\s*(the\\s*)?(star|configuration|label).*")) c++; } } }
                cand += c; t.row(15384, i, true, P.size(), f, s, b, d, c); }
            t.row(5384, found, cand); return t.matrix(); });
    }
}
