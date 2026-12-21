package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.topology.DerivationProvenance;

import java.util.*;

import static mathematics.jordan.Session86Base.Sp;

/**
 * Session 97 Block F builder (T7671-T7690): exact Mumford numerical criterion and incidence (HN) polygon for the label configurations of the 84 native vertex stars
 * (planes N_i in C^5 over Q(i), diagonal SL5, linearisation O(1, ..., 1)). For each d = dim U the maximum D(d) of sum_i dim(N_i cap U) is decided exactly:
 * d = 1 lines in pairwise intersections; d = 4 hyperplanes containing a maximal family with dim(sum N_J) <= 4; d = 3 three-spaces containing some N_a (quotient line candidates);
 * d = 2: U = N_a, U through a common intersection line, or U = span(x, y), x in N_a, y in N_b, meeting every N_j of a family J (bilinear forms in (s, t) in P^1 x P^1; 2 x 2 minors give binary
 * quadratic forms over Q(i), common roots decided exactly; the spurious point x || y is excluded). Supermodularity of U -> sum dim(N_i cap U) makes vertex realisers unique, hence rational.
 */
public final class SubspaceConfigurationStability {
    private SubspaceConfigurationStability() {}
    static final RationalComplex Z = Qi.ZERO, ONE = Qi.ONE;
    static Sp cap(Sp a, Sp b) { return Session86Base.cap(a, b); }
    static Sp sum(Sp a, Sp b) { return Session86Base.sum(a, b); }
    static Sp span(List<RationalComplex[]> v) { return Session86Base.span(5, v); }
    static int incidence(List<Sp> N, Sp U) { int s = 0; for (Sp x : N) s += cap(x, U).dim(); return s; }
    static final class Best { int val = -1; Sp U; boolean rational = true; void offer(int v, Sp u, boolean rat) { if (v > val || (v == val && U == null && u != null)) { val = v; U = u; rational = rat; } } }
    static Sp line(RationalComplex[] v) { return span(Collections.singletonList(v)); }
    static Best d1(List<Sp> N) { Best b = new Best(); for (Sp a : N) { Sp l = line(a.b[0]); b.offer(incidence(N, l), l, true); }
        for (int i = 0; i < N.size(); i++) for (int j = i + 1; j < N.size(); j++) { Sp c = cap(N.get(i), N.get(j)); if (c.dim() == 1) b.offer(incidence(N, c), c, true); } return b; }
    static Best d4(List<Sp> N) { Best b = new Best(); int k = N.size(); for (int m = 1; m < (1 << k); m++) { Sp s = Session86Base.zero(5); for (int i = 0; i < k; i++) if ((m >> i & 1) == 1) s = sum(s, N.get(i)); if (s.dim() > 4) continue;
            for (int e = 0; e < 5 && s.dim() < 4; e++) { Sp t = sum(s, line(Qi.unit(5, e))); if (t.dim() > s.dim()) s = t; } b.offer(incidence(N, s), s, true); } return b; }
    static Best d3(List<Sp> N) { Best b = new Best(); int k = N.size();
        for (int a = 0; a < k; a++) { Sp A = N.get(a); List<Sp> c = new ArrayList<>();
            for (int i = 0; i < k; i++) { Sp s = sum(A, N.get(i)); if (s.dim() == 3) c.add(s); for (RationalComplex[] v : N.get(i).b) { Sp t = sum(A, line(v)); if (t.dim() == 3) c.add(t); }
                for (int j = i + 1; j < k; j++) { Sp t = cap(sum(A, N.get(i)), sum(A, N.get(j))); if (t.dim() == 3) c.add(t); } }
            for (int e = 0; e < 5; e++) { Sp t = sum(A, line(Qi.unit(5, e))); if (t.dim() == 3) c.add(t); }
            for (Sp U : c) b.offer(incidence(N, U), U, true); } return b; }
    // ---------- d = 2
    static RationalComplex det(RationalComplex[][] m0) { int n = m0.length; RationalComplex[][] m = Qi.copy(m0); RationalComplex d = ONE;
        for (int c = 0; c < n; c++) { int p = -1; for (int r = c; r < n; r++) if (!Qi.isZero(m[r][c])) { p = r; break; } if (p < 0) return Z; if (p != c) { RationalComplex[] t = m[p]; m[p] = m[c]; m[c] = t; d = d.negate(); } d = d.multiply(m[c][c]);
            for (int r = c + 1; r < n; r++) { if (Qi.isZero(m[r][c])) continue; RationalComplex f = m[r][c].divide(m[c][c]); for (int x = c; x < n; x++) m[r][x] = m[r][x].subtract(f.multiply(m[c][x])); } } return d; }
    static RationalComplex[] lin(RationalComplex[] u, RationalComplex[] v, RationalComplex a, RationalComplex b) { RationalComplex[] o = new RationalComplex[u.length]; for (int i = 0; i < u.length; i++) o[i] = a.multiply(u[i]).add(b.multiply(v[i])); return o; }
    /** rows (P_m, Q_m): r_m(s) = s0 P_m + s1 Q_m in Q(i)^2, from the 5 maximal minors of [x(s); y(t); c0; c1]. */
    static List<RationalComplex[][]> rows(Sp A, Sp B, Sp C) { List<RationalComplex[][]> out = new ArrayList<>();
        for (int drop = 0; drop < 5; drop++) { RationalComplex[][] bm = new RationalComplex[2][2];
            for (int al = 0; al < 2; al++) for (int be = 0; be < 2; be++) { RationalComplex[][] m = new RationalComplex[4][4]; RationalComplex[][] src = {A.b[al], B.b[be], C.b[0], C.b[1]};
                for (int r = 0; r < 4; r++) { int c = 0; for (int x = 0; x < 5; x++) if (x != drop) m[r][c++] = src[r][x]; } bm[al][be] = det(m); }
            RationalComplex[][] pq = {{bm[0][0], bm[0][1]}, {bm[1][0], bm[1][1]}}; if (!(Qi.isZero(pq[0]) && Qi.isZero(pq[1]))) out.add(pq); } return out; }
    static RationalComplex[] at(RationalComplex[][] pq, RationalComplex s0, RationalComplex s1) { return new RationalComplex[]{s0.multiply(pq[0][0]).add(s1.multiply(pq[1][0])), s0.multiply(pq[0][1]).add(s1.multiply(pq[1][1]))}; }
    static RationalComplex cr(RationalComplex[] a, RationalComplex[] b) { return a[0].multiply(b[1]).subtract(a[1].multiply(b[0])); }
    /** binary quadratic form det[r1(s); rm(s)] = c0 s0^2 + c1 s0 s1 + c2 s1^2. */
    static RationalComplex[] form(RationalComplex[][] r1, RationalComplex[][] rm) { return new RationalComplex[]{cr(r1[0], rm[0]), cr(r1[0], rm[1]).add(cr(r1[1], rm[0])), cr(r1[1], rm[1])}; }
    static boolean zero(RationalComplex[] f) { return Qi.isZero(f); }
    static RationalComplex ev(RationalComplex[] f, RationalComplex s0, RationalComplex s1) { return f[0].multiply(s0).multiply(s0).add(f[1].multiply(s0).multiply(s1)).add(f[2].multiply(s1).multiply(s1)); }
    static Rational rsqrt(Rational x) { if (x.signum() < 0) return null; java.math.BigInteger a = x.numerator().sqrt(), b = x.denominator().sqrt(); return a.multiply(a).equals(x.numerator()) && b.multiply(b).equals(x.denominator()) ? Rational.of(a).divide(Rational.of(b)) : null; }
    /** square root in Q(i), or null. */
    static RationalComplex csqrt(RationalComplex z) { Rational r = rsqrt(z.normSquared()); if (r == null) return null; Rational two = Rational.of(2); Rational u2 = z.real.add(r).divide(two); Rational u = rsqrt(u2);
        if (u == null) return null; RationalComplex w; if (u.signum() != 0) w = new RationalComplex(u, z.imaginary.divide(two.multiply(u))); else { Rational v = rsqrt(r.subtract(z.real).divide(two)); if (v == null) return null; w = new RationalComplex(Rational.ZERO, v); }
        return w.multiply(w).equals(z) ? w : null; }
    /** projective roots over Q(i) of a non-zero binary quadratic form; null if irreducible over Q(i). */
    static List<RationalComplex[]> roots(RationalComplex[] f) { List<RationalComplex[]> o = new ArrayList<>();
        if (Qi.isZero(f[2])) { o.add(new RationalComplex[]{Z, ONE}); if (!(Qi.isZero(f[0]) && Qi.isZero(f[1]))) { if (Qi.isZero(f[0])) o.add(new RationalComplex[]{Z, ONE}); else o.add(new RationalComplex[]{f[1].negate(), f[0]}); } return o; }
        if (Qi.isZero(f[0]) && Qi.isZero(f[1])) { o.add(new RationalComplex[]{ONE, Z}); return o; }
        RationalComplex disc = f[1].multiply(f[1]).subtract(Qi.of(4, 0).multiply(f[0]).multiply(f[2])); RationalComplex sq = csqrt(disc); if (sq == null) return null;
        RationalComplex den = Qi.of(2, 0).multiply(f[2]); o.add(new RationalComplex[]{ONE, f[1].negate().add(sq).divide(den)}); o.add(new RationalComplex[]{ONE, f[1].negate().subtract(sq).divide(den)}); return o; }
    static final int INFEASIBLE = 0, RATIONAL = 1, IRRATIONAL = 2;
    static final class Sol { int kind; Sp U; }
    static Sol tryS(Sp A, Sp B, List<RationalComplex[][]> R, RationalComplex s0, RationalComplex s1) { Sol o = new Sol(); RationalComplex[] x = lin(A.b[0], A.b[1], s0, s1); if (Qi.isZero(x)) return o;
        RationalComplex[] nz = null; for (RationalComplex[][] r : R) { RationalComplex[] v = at(r, s0, s1); if (Qi.isZero(v)) continue; if (nz == null) nz = v; else if (!Qi.isZero(cr(nz, v))) return o; }
        List<RationalComplex[]> ts = new ArrayList<>(); if (nz != null) ts.add(new RationalComplex[]{nz[1], nz[0].negate()}); else { ts.add(new RationalComplex[]{ONE, Z}); ts.add(new RationalComplex[]{Z, ONE}); ts.add(new RationalComplex[]{ONE, ONE}); }
        for (RationalComplex[] t : ts) { RationalComplex[] y = lin(B.b[0], B.b[1], t[0], t[1]); Sp U = span(Arrays.asList(x, y)); if (U.dim() == 2) { o.kind = RATIONAL; o.U = U; return o; } } return o; }
    /** does a 2-plane span(x, y), x in A, y in B, x not parallel to y, meet every plane of J? */
    static Sol feasible(Sp A, Sp B, List<Sp> J) { List<RationalComplex[][]> R = new ArrayList<>(); for (Sp c : J) R.addAll(rows(A, B, c));
        RationalComplex[][] samples = {{ONE, Z}, {Z, ONE}, {ONE, ONE}, {ONE, Qi.of(2, 0)}, {ONE, Qi.of(-1, 0)}, {Qi.of(2, 0), ONE}, {ONE, Qi.of(3, 0)}};
        if (R.isEmpty()) { for (RationalComplex[] s : samples) { Sol o = tryS(A, B, R, s[0], s[1]); if (o.kind != INFEASIBLE) return o; } return new Sol(); }
        RationalComplex[][] r1 = R.get(0); List<RationalComplex[]> F = new ArrayList<>(); for (int m = 1; m < R.size(); m++) { RationalComplex[] f = form(r1, R.get(m)); if (!zero(f)) F.add(f); }
        List<RationalComplex[]> cand = new ArrayList<>();
        // the point where r1(s) vanishes (P1, Q1 dependent)
        if (Qi.isZero(cr(r1[0], r1[1]))) { if (Qi.isZero(r1[0])) cand.add(new RationalComplex[]{ONE, Z}); else { RationalComplex mu = Qi.isZero(r1[0][0]) ? r1[1][1].divide(r1[0][1]) : r1[1][0].divide(r1[0][0]); cand.add(new RationalComplex[]{mu.negate(), ONE}); } }
        if (F.isEmpty()) { for (RationalComplex[] s : samples) cand.add(s); }
        else { List<RationalComplex[]> rt = roots(F.get(0));
            if (rt == null) { boolean prop = true; for (RationalComplex[] f : F) prop &= Qi.isZero(cr(new RationalComplex[]{F.get(0)[0], F.get(0)[1]}, new RationalComplex[]{f[0], f[1]})) && Qi.isZero(cr(new RationalComplex[]{F.get(0)[1], F.get(0)[2]}, new RationalComplex[]{f[1], f[2]}))
                    && Qi.isZero(cr(new RationalComplex[]{F.get(0)[0], F.get(0)[2]}, new RationalComplex[]{f[0], f[2]}));
                if (prop) { Sol o = new Sol(); o.kind = IRRATIONAL; return o; } }
            else for (RationalComplex[] s : rt) { boolean all = true; for (RationalComplex[] f : F) all &= Qi.isZero(ev(f, s[0], s[1])); if (all) cand.add(s); } }
        for (RationalComplex[] s : cand) { Sol o = tryS(A, B, R, s[0], s[1]); if (o.kind != INFEASIBLE) return o; } return new Sol(); }
    static Best d2(List<Sp> N) { Best b = new Best(); int k = N.size(); for (Sp a : N) b.offer(incidence(N, a), a, true);
        for (int i = 0; i < k; i++) for (int j = i + 1; j < k; j++) { Sp l = cap(N.get(i), N.get(j)); if (l.dim() != 1) continue;
            for (int c = 0; c < k; c++) { for (RationalComplex[] v : N.get(c).b) { Sp u = sum(l, line(v)); if (u.dim() == 2) b.offer(incidence(N, u), u, true); }
                for (int e = c + 1; e < k; e++) { Sp u = cap(sum(l, N.get(c)), sum(l, N.get(e))); if (u.dim() == 2) b.offer(incidence(N, u), u, true); } } }
        for (int a = 0; a < k; a++) for (int c = a + 1; c < k; c++) { if (N.get(a).equals(N.get(c))) continue; List<Integer> others = new ArrayList<>(); for (int x = 0; x < k; x++) if (x != a && x != c) others.add(x);
            dfs(N, N.get(a), N.get(c), others, 0, new ArrayList<>(), b); } return b; }
    static void dfs(List<Sp> N, Sp A, Sp B, List<Integer> others, int start, List<Integer> cur, Best b) {
        List<Sp> J = new ArrayList<>(); for (int x : cur) J.add(N.get(x)); Sol s = feasible(A, B, J); if (s.kind == INFEASIBLE) return;
        int lower = 2 + cur.size(); if (s.kind == RATIONAL) b.offer(Math.max(lower, incidence(N, s.U)), s.U, true); else b.offer(lower, null, false);
        if (lower + (others.size() - start) <= b.val) return;
        for (int i = start; i < others.size(); i++) { cur.add(others.get(i)); dfs(N, A, B, others, i + 1, cur, b); cur.remove(cur.size() - 1); } }
    // ---------- census and per-star results
    static final class Data { int star, k, s96; Best[] best = new Best[4]; Session96Kempf.K kk; }
    static Map<Integer, Data> census() { return Session78Base.memo("s97mumford", () -> { Map<Integer, Data> out = new LinkedHashMap<>();
        for (Session96Kempf.K kk : Session96Kempf.census()) { Data d = new Data(); d.star = kk.idx; d.kk = kk; List<Sp> N = Session94A3.labels(kk.s); d.k = N.size(); d.s96 = kk.beta != null ? 1 : kk.semi ? 0 : -1;
            d.best[0] = d1(N); d.best[1] = d2(N); d.best[2] = d3(N); d.best[3] = d4(N); out.put(kk.idx, d); } return out; }); }
    static Data data(int star) { Data d = census().get(star); if (d == null) throw MathFailure.invalid("unknown native star " + star); return d; }
    /** Raw exact input of a star for independent re-checking (T7699-style): label planes N_i and the best witness subspace per d = 1..4, entries "(re)+(im)i" over Q(i). */
    public static String rawData(int star) { Data d = data(star); StringBuilder b = new StringBuilder("{\"star\": ").append(star).append(", \"k\": ").append(d.k).append(", \"planes\": [");
        List<Sp> N = Session94A3.labels(d.kk.s); for (int i = 0; i < N.size(); i++) b.append(i == 0 ? "" : ", ").append(sp(N.get(i))); b.append("], \"witness\": [");
        for (int i = 0; i < 4; i++) b.append(i == 0 ? "" : ", ").append(d.best[i].U == null ? "null" : sp(d.best[i].U)); return b.append("]}").toString(); }
    static String sp(Sp s) { StringBuilder b = new StringBuilder("["); for (int r = 0; r < s.b.length; r++) { b.append(r == 0 ? "[" : ", ["); for (int c = 0; c < s.b[r].length; c++) b.append(c == 0 ? "" : ", ").append('"').append(s.b[r][c]).append('"'); b.append(']'); } return b.append(']').toString(); }
    public static List<Integer> starIndices() { return new ArrayList<>(census().keySet()); }
    static final List<String> QS = Collections.singletonList("Q-3.7.1");
    public static MumfordCertificateResult mumford(int star) { Data d = data(star); int[] D = new int[4]; int ex = Integer.MIN_VALUE, wd = 0; boolean wr = true;
        for (int i = 0; i < 4; i++) { D[i] = d.best[i].val; int e = 5 * D[i] - 2 * d.k * (i + 1); if (e > ex) { ex = e; wd = i + 1; wr = d.best[i].U != null; } }
        MumfordCertificateResult.Verdict v = ex > 0 ? MumfordCertificateResult.Verdict.UNSTABLE : ex == 0 ? MumfordCertificateResult.Verdict.STRICTLY_SEMISTABLE : MumfordCertificateResult.Verdict.STABLE;
        // Hilbert-Mumford check: the 1-PS with weights 5 - d on the witness U and -d on a complement has Pluecker minimum weight sum over labels (5 j_i - 2d), j_i = dim(N_i cap U)
        boolean hm = true; if (v == MumfordCertificateResult.Verdict.UNSTABLE) { Sp U = d.best[wd - 1].U; List<Sp> N = Session94A3.labels(d.kk.s); int s = 0; for (Sp x : N) { int j = cap(x, U).dim(); s += j == 2 ? 2 * (5 - wd) : j == 1 ? 5 - 2 * wd : -2 * wd; } hm = s == ex && s > 0; }
        String st = "MUMFORD_" + v + "[star " + star + ", k = " + d.k + ": D(1..4) = " + Arrays.toString(D) + ", max excess 5D - 2kd = " + ex + " at d = " + wd + "; S96 class " + d.s96 + "]";
        return new MumfordCertificateResult("a3-mumford-certificate", v == MumfordCertificateResult.Verdict.UNSTABLE ? DerivationProvenance.NATIVE : DerivationProvenance.DERIVED, st, Collections.emptyList(), QS, star, d.k, D, v, wd, ex, wr, hm, d.s96); }
    public static HNFiltrationResult hn(int star) { Data d = data(star); int k = d.k; int[] xs = {0, 1, 2, 3, 4, 5}; long[] ys = {0, d.best[0].val, d.best[1].val, d.best[2].val, d.best[3].val, 2L * k};
        List<Integer> hull = new ArrayList<>(); for (int i = 0; i < 6; i++) { while (hull.size() >= 2) { int a = hull.get(hull.size() - 2), b = hull.get(hull.size() - 1); long cross = (xs[b] - xs[a]) * (ys[i] - ys[a]) - (ys[b] - ys[a]) * (long) (xs[i] - xs[a]); if (cross >= 0) hull.remove(hull.size() - 1); else break; } hull.add(i); }
        List<Integer> vd = new ArrayList<>(); for (int h : hull) if (h != 0 && h != 5) vd.add(h);
        Rational[] sl = new Rational[hull.size() - 1]; Rational base = Rational.of(2L * k, 5); List<Rational> w = new ArrayList<>(); List<Integer> bl = new ArrayList<>();
        for (int i = 0; i + 1 < hull.size(); i++) { int a = hull.get(i), b = hull.get(i + 1); sl[i] = Rational.of(ys[b] - ys[a], b - a); for (int r = 0; r < b - a; r++) w.add(sl[i].subtract(base)); bl.add(b - a); }
        boolean rr = true, nested = true; Sp prev = Session86Base.zero(5); for (int x : vd) { Sp U = d.best[x - 1].U; if (U == null) { rr = false; continue; } nested &= cap(prev, U).dim() == prev.dim(); prev = U; }
        Rational[] kw = w.toArray(new Rational[0]); int[] blocks = bl.stream().mapToInt(Integer::intValue).toArray(); int[] s96b = d.kk.blocks; boolean ba = false, wp = false;
        if (s96b != null && blocks.length > 1) { int[] rev = blocks.clone(); for (int i = 0; i < rev.length / 2; i++) { int t = rev[i]; rev[i] = rev[rev.length - 1 - i]; rev[rev.length - 1 - i] = t; } ba = Arrays.equals(s96b, blocks) || Arrays.equals(s96b, rev);
            Rational[] sb = d.kk.beta.clone(); Arrays.sort(sb, Collections.reverseOrder()); Rational[] ours = kw.clone(); Arrays.sort(ours, Collections.reverseOrder()); wp = prop(sb, ours); if (!wp) { Rational[] neg = new Rational[ours.length]; for (int i = 0; i < ours.length; i++) neg[i] = ours[ours.length - 1 - i].negate(); wp = prop(sb, neg); } }
        int[] vv = new int[vd.size()]; for (int i = 0; i < vv.length; i++) vv[i] = (int) ys[vd.get(i)];
        String st = (vd.isEmpty() ? "HN_TRIVIAL[semistable: no vertex above the line 2k d / 5]" : "HN_FLAG_CERTIFIED[vertex dims " + vd + ", blocks " + Arrays.toString(blocks) + ", Kempf weights " + Arrays.toString(kw) + "; S96 optimum blocks " + Arrays.toString(s96b) + " agree " + ba + ", proportional " + wp + "]")
                + "; quiver HN equivalence EXTERNAL_COMPARATOR_ONLY";
        return new HNFiltrationResult("a3-hn-filtration", DerivationProvenance.NATIVE, st, Collections.emptyList(), QS, star, k, vd.stream().mapToInt(Integer::intValue).toArray(), vv, sl, kw, rr, nested, s96b, blocks, d.kk.optimal, ba, wp); }
    /** T7683-T7686: HN-type census and label-plane audit over all native stars. */
    public static HNCensusResult audit() { int un = 0, ss = 0, st = 0, dis = 0, one = 0, t23 = 0, lp = 0, ov = 0, kc = 0, ka = 0; Map<Integer, Integer> types = new TreeMap<>();
        for (int s : starIndices()) { Data d = data(s); MumfordCertificateResult m = mumford(s); HNFiltrationResult h = hn(s); if (!m.agreesWithS96) dis++; if (d.kk.oneLine) one++;
            if (m.verdict == MumfordCertificateResult.Verdict.UNSTABLE) { un++; int code = 0; for (int b : h.blocks) code = code * 10 + b; types.merge(code, 1, Integer::sum);
                if (code == 23) { t23++; Sp U = d.best[1].U; boolean isLabel = false; if (U != null) for (Sp x : Session94A3.labels(d.kk.s)) isLabel |= x.equals(U); if (isLabel) { lp++; if (d.kk.oneLine) ov++; } } }
            else if (m.verdict == MumfordCertificateResult.Verdict.STRICTLY_SEMISTABLE) ss++; else st++;
            if (h.s96Optimal) { kc++; if (h.blocksAgree && h.weightsProportional) ka++; } }
        int[] tc = new int[types.size()], tn = new int[types.size()]; int i = 0; for (Map.Entry<Integer, Integer> e : types.entrySet()) { tc[i] = e.getKey(); tn[i++] = e.getValue(); }
        String status = "HN_CENSUS[" + starIndices().size() + " stars: unstable " + un + ", strictly semistable " + ss + ", stable " + st + "; HN types " + types + "; type (2,3) " + t23 + ", with label-plane piece " + lp + " (one-line " + ov + " of " + one
                + "); S96 classification disagreements " + dis + " (S96 semistability = single-vector model, MODEL_DISTINCTION); Kempf optima agree " + ka + "/" + kc + "; label-type selector is DECLARED, not native; Kempf=HN EXTERNAL_COMPARATOR_ONLY]";
        return new HNCensusResult("a3-selection-audit", DerivationProvenance.NATIVE, status, Collections.emptyList(), QS, starIndices().size(), un, ss, st, dis, one, t23, lp, ov, kc, ka, tc, tn); }
    static boolean prop(Rational[] a, Rational[] b) { if (a.length != b.length) return false; Rational f = null; for (int i = 0; i < a.length; i++) { if (b[i].signum() == 0) { if (a[i].signum() != 0) return false; continue; } Rational r = a[i].divide(b[i]); if (r.signum() <= 0) return false; if (f == null) f = r; else if (!f.equals(r)) return false; } return true; }
}
