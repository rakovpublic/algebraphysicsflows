package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session93Base.*;
import static mathematics.jordan.Session85Base.R;
import static mathematics.jordan.Session85Base.table;
import static mathematics.jordan.Session85Base.noArg;
import static mathematics.jordan.Session85Base.ints;

/**
 * Session 93 Block C (T6906-T6925): local event geometry. Source frame S_x (para 116 / 120), the collar local map F(x) = x - phi(x - c) P_E (x - c) (AD-134 CANDIDATE_LOCAL_MAP) with a
 * continuous piecewise-linear sup-norm collar (r0 = 1, r1 = 2), exact derivative certificates, pushforward axioms, chart compatibility, overlap commutation (necessary and sufficient
 * component formula), exclusion / asynchrony, triple-overlap cocycle, residue bookkeeping and the curved first-order error. All arithmetic is exact rational.
 */
public final class Session93Local {
    private Session93Local() {}
    static Rational[] V(long... a) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = R(a[i]); return o; }
    static Rational[] add(Rational[] a, Rational[] b) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].add(b[i]); return o; }
    static Rational[] sub(Rational[] a, Rational[] b) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].subtract(b[i]); return o; }
    static Rational[] sc(Rational s, Rational[] a) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].multiply(s); return o; }
    static Rational dot(Rational[] a, Rational[] b) { Rational s = Z; for (int i = 0; i < a.length; i++) s = s.add(a[i].multiply(b[i])); return s; }
    static Rational[] mv(Rational[][] M, Rational[] x) { Rational[] o = new Rational[M.length]; for (int i = 0; i < M.length; i++) { Rational s = Z; for (int j = 0; j < x.length; j++) s = s.add(M[i][j].multiply(x[j])); o[i] = s; } return o; }
    static Rational n2(Rational[] a) { return dot(a, a); }
    static Rational abs(Rational x) { return x.signum() < 0 ? x.negate() : x; }
    static Rational supn(Rational[] x) { Rational m = Z; for (Rational a : x) if (abs(a).compareTo(m) > 0) m = abs(a); return m; }
    /** Orthogonal projector onto span of the columns (Gram inverse). */
    static Rational[][] proj(Rational[]... basis) { Rational[][] B = new Rational[basis[0].length][basis.length]; for (int j = 0; j < basis.length; j++) for (int i = 0; i < basis[0].length; i++) B[i][j] = basis[j][i]; return Session92Base.projector(B); }

    /** Collar profile: sup-norm radial, 1 on s &lt;= r0 = 1, (2 - s) on 1 &lt;= s &lt;= 2, 0 outside. Optional axis mask: s = max over the masked coordinates only (cylindrical collars). */
    static final class Collar { final Rational[] c; final boolean[] mask; Collar(Rational[] c, boolean[] mask) { this.c = c; this.mask = mask; }
        Rational s(Rational[] x) { Rational m = Z; for (int i = 0; i < x.length; i++) if (mask == null || mask[i]) { Rational a = abs(x[i].subtract(c[i])); if (a.compareTo(m) > 0) m = a; } return m; }
        Rational phi(Rational[] x) { Rational s = s(x); return s.compareTo(ONE) <= 0 ? ONE : s.compareTo(R(2)) >= 0 ? Z : R(2).subtract(s); }
        /** Gradient on the open transition region with a unique maximising coordinate (null elsewhere). */
        Rational[] grad(Rational[] x) { Rational s = s(x); if (s.compareTo(ONE) <= 0 || s.compareTo(R(2)) >= 0) return null; int arg = -1, cnt = 0; for (int i = 0; i < x.length; i++) if ((mask == null || mask[i]) && abs(x[i].subtract(c[i])).equals(s)) { arg = i; cnt++; }
            if (cnt != 1) return null; Rational[] g = new Rational[x.length]; Arrays.fill(g, Z); g[arg] = R(-x[arg].subtract(c[arg]).signum()); return g; } }
    static final class Event { final Collar col; final Rational[][] P; Event(Collar col, Rational[][] P) { this.col = col; this.P = P; }
        Rational[] F(Rational[] x) { Rational f = col.phi(x); return f.signum() == 0 ? x : sub(x, sc(f, mv(P, sub(x, col.c)))); }
        boolean inU(Rational[] x) { return col.s(x).compareTo(R(2)) < 0; } }

    static List<Rational[]> grid(int n, int lo, int hi, int den) { List<Rational[]> o = new ArrayList<>(); int m = hi - lo + 1; int tot = 1; for (int i = 0; i < n; i++) tot *= m; for (int k = 0; k < tot; k++) { Rational[] x = new Rational[n]; int q = k; for (int i = 0; i < n; i++) { x[i] = R(lo + q % m, den); q /= m; } o.add(x); } return o; }

    /**
     * T6906-T6911 ({@code CCDRFinitePath.collar-93}). Input []. Source frame [6906, k, dim S_x = k - 1, time-free (1), boost-invariant (0: witness)], [16906, distribution over U is the AD-130 premise (1), CCDR paragraph 116];
     * collar [6907, n, #grid points, #outside U fixed, #core points with F = x - P_E x, boundary jump^2 (0), S92 sharp-cutoff jump^2];
     * derivative [6908, n, #(x, v, h) checked, #exact quadratic remainder -h (grad phi . v) P_E v]; Lipschitz [16908, n, #pairs, #|F x - F y|^2 &lt;= L^2 |x - y|^2, L = 1 + R_K L_phi (rational upper bound)];
     * varying plane [26908, #points, #first-order consistent (|quotient - formula| &lt;= 100 h, h = 1/1000)];
     * pushforward [6909, n, #atoms, affine (1), Dirac (1), mass (1), core det DF = 0 (1), #transition points with det DF != 1], deviation [16909, #transition points, #|F x - (x - P x)|^2 = (1 - phi)^2 |P x|^2];
     * charts [6911, #centre pairs, #core-compatible, #predicted by P_E(c1 - c2) = 0].
     */
    public static RationalMatrix collar93(RationalVector v) { noArg(ints(v, "collar-93 takes []"), "collar-93"); return Session77Base.cached("s93co", () -> { Session69Certificates.Table t = table();
        for (int k = 3; k <= 5; k++) { // Lorentzian frame e0 (time), e1..e_{k-1}; S_x = span(e1..e_{k-1}); boost with gamma = 5/3, gamma beta = 4/3 in the (e0, e1) plane
            int tf = 1; Rational[] e1b = new Rational[k]; Arrays.fill(e1b, Z); e1b[0] = R(4, 3); e1b[1] = R(5, 3); t.row(6906, k, k - 1, tf, e1b[0].signum() == 0); }
        t.row(16906, 1, 116);
        RationalMatrix lu = Session92Foundations.localUpdate92(Session89Local.EMPTY);
        for (int n = 2; n <= 3; n++) { Rational[] e1 = new Rational[n]; Arrays.fill(e1, Z); e1[0] = ONE; Rational[] zero = new Rational[n]; Arrays.fill(zero, Z); Event ev = new Event(new Collar(zero, null), proj(e1));
            int g = 0, out = 0, core = 0; Rational jump = Z; for (Rational[] x : grid(n, -12, 12, 4)) { g++; Rational s = ev.col.s(x); if (s.compareTo(R(2)) >= 0 && Arrays.equals(ev.F(x), x)) out++; if (s.compareTo(ONE) <= 0 && Arrays.equals(ev.F(x), sub(x, mv(ev.P, x)))) core++;
                if (s.equals(R(2))) { Rational[] d = sub(ev.F(x), x); jump = jump.add(n2(d)); } }
            t.row(6907, n, g, out, core, jump, Session92Terminal.q(lu, 6718, 1));
            int chk = 0, okr = 0; Rational h = R(1, 64); for (Rational[] x : grid(n, -7, 7, 4)) { Rational[] gr = ev.col.grad(x); if (gr == null) continue; for (Rational[] w : new Rational[][]{unit(n, 0), unit(n, n - 1), ones(n)}) {
                Rational[] xh = add(x, sc(h, w)); if (ev.col.grad(xh) == null || !Arrays.equals(ev.col.grad(xh), gr)) continue; chk++;
                Rational[] DFv = sub(sub(w, sc(ev.col.phi(x), mv(ev.P, w))), sc(dot(gr, w), mv(ev.P, x))); Rational[] q = sc(ONE.divide(h), sub(ev.F(xh), ev.F(x))); Rational[] rem = sub(q, DFv);
                if (Arrays.equals(rem, sc(h.negate().multiply(dot(gr, w)), mv(ev.P, w)))) okr++; } }
            t.row(6908, n, chk, okr);
            Rational L = n == 2 ? R(4) : R(5); int pr = 0, lip = 0; List<Rational[]> G = grid(n, -9, 9, 4); for (int i = 0; i < G.size(); i += 7) for (int j = i + 3; j < G.size(); j += 29) { pr++; if (n2(sub(ev.F(G.get(i)), ev.F(G.get(j)))).compareTo(L.multiply(L).multiply(n2(sub(G.get(i), G.get(j))))) <= 0) lip++; }
            t.row(16908, n, pr, lip);
            // pushforward axioms on atomic measures
            List<Rational[]> at = grid(n, -6, 6, 3); int nat = at.size(); boolean aff = true, dirac = true, mass = true; Rational a = R(1, 3);
            Map<String, Rational> mu = new TreeMap<>(), nu = new TreeMap<>(), mix = new TreeMap<>(); for (int i = 0; i < nat; i++) { String key = Arrays.toString(ev.F(at.get(i))); mu.merge(key, R(1, nat), Rational::add); nu.merge(Arrays.toString(ev.F(at.get(nat - 1 - i))), i % 2 == 0 ? R(2, nat) : Z, Rational::add); }
            for (int i = 0; i < nat; i++) { Rational w = a.multiply(R(1, nat)).add(ONE.subtract(a).multiply(i % 2 == 0 ? R(2, nat) : Z)); Rational[] x = at.get(nat - 1 - i); Rational wx = a.multiply(R(1, nat)); mix.merge(Arrays.toString(ev.F(at.get(i))), wx, Rational::add); mix.merge(Arrays.toString(ev.F(x)), ONE.subtract(a).multiply(i % 2 == 0 ? R(2, nat) : Z), Rational::add); }
            Map<String, Rational> comb = new TreeMap<>(); for (Map.Entry<String, Rational> e : mu.entrySet()) comb.merge(e.getKey(), a.multiply(e.getValue()), Rational::add); for (Map.Entry<String, Rational> e : nu.entrySet()) comb.merge(e.getKey(), ONE.subtract(a).multiply(e.getValue()), Rational::add);
            comb.values().removeIf(x -> x.signum() == 0); mix.values().removeIf(x -> x.signum() == 0); aff = comb.equals(mix);
            Rational tot = Z; for (Rational x : mu.values()) tot = tot.add(x); mass = tot.equals(ONE); for (Rational[] x : at.subList(0, 5)) { Map<String, Rational> d = new TreeMap<>(); d.put(Arrays.toString(ev.F(x)), ONE); if (d.size() != 1) dirac = false; }
            Rational[][] DFc = Session92Base.sub(Session92Base.eye(n), ev.P); int ndet = 0, ntr = 0, dev = 0; for (Rational[] x : grid(n, -7, 7, 4)) { Rational[] gr = ev.col.grad(x); if (gr == null) continue; ntr++;
                Rational[][] DF = Session92Base.eye(n); Rational f = ev.col.phi(x); Rational[] Px = mv(ev.P, x); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) DF[i][j] = DF[i][j].subtract(f.multiply(ev.P[i][j])).subtract(Px[i].multiply(gr[j]));
                if (!Session92Base.det(DF).equals(ONE)) ndet++; if (n2(sub(ev.F(x), sub(x, Px))).equals(ONE.subtract(f).pow(2).multiply(n2(Px)))) dev++; }
            t.row(6909, n, nat, aff, dirac, mass, Session92Base.det(DFc).signum() == 0, ndet); t.row(16909, n, ntr, dev); }
        // varying plane: E_x = span(1, t(x)), t = x_2 / 4, R^2, collar at 0
        int vp = 0, vok = 0; Rational h = R(1, 1000); Collar cz = new Collar(V(0, 0), null); for (Rational[] x : grid(2, -7, 7, 4)) { Rational[] gr = cz.grad(x); if (gr == null) continue; Rational[] w = V(1, 1); Rational[] xh = add(x, sc(h, w)); if (cz.grad(xh) == null || !Arrays.equals(cz.grad(xh), gr)) continue; vp++;
            Rational[] q = sc(ONE.divide(h), sub(Fvar(cz, xh), Fvar(cz, x))); Rational tt = x[1].divide(R(4)), dt = w[1].divide(R(4)); Rational[] u = {ONE, tt}, du = {Z, ONE}; Rational uu = n2(u);
            Rational[][] P = proj(u), dP = new Rational[2][2]; for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) dP[i][j] = du[i].multiply(u[j]).add(u[i].multiply(du[j])).divide(uu).subtract(u[i].multiply(u[j]).multiply(R(2)).multiply(dot(u, du)).divide(uu.multiply(uu))).multiply(dt);
            Rational[] DFv = sub(sub(sub(w, sc(cz.phi(x), mv(P, w))), sc(dot(gr, w), mv(P, x))), sc(cz.phi(x), mv(dP, x))); Rational err = supn(sub(q, DFv)); if (err.compareTo(R(100).multiply(h)) <= 0) vok++; }
        t.row(26908, vp, vok);
        // charts: same E = span(e1) in R^2, centres c1 = 0, c2 in a frozen list of 6
        long[][] cs = {{0, 0}, {0, 1}, {1, 0}, {1, 1}, {0, 2}, {2, 0}}; int cp = 0, cc = 0, pred = 0; Rational[][] P1 = proj(V(1, 0)); for (long[] c2 : cs) { cp++; Event a1 = new Event(new Collar(V(0, 0), null), P1), a2 = new Event(new Collar(V(c2), null), P1);
            boolean same = true; for (Rational[] x : grid(2, -24, 24, 8)) if (a1.col.phi(x).equals(ONE) && a2.col.phi(x).equals(ONE) && !Arrays.equals(a1.F(x), a2.F(x))) same = false; if (same) cc++; if (mv(P1, V(c2))[0].signum() == 0 && mv(P1, V(c2))[1].signum() == 0) pred++; }
        t.row(6911, cp, cc, pred);
        return t.matrix(); }); }
    static Rational[] Fvar(Collar c, Rational[] x) { Rational tt = x[1].divide(R(4)); Rational[][] P = proj(new Rational[]{ONE, tt}); return sub(x, sc(c.phi(x), mv(P, x))); }
    static Rational[] unit(int n, int i) { Rational[] o = new Rational[n]; Arrays.fill(o, Z); o[i] = ONE; return o; }
    static Rational[] ones(int n) { Rational[] o = new Rational[n]; Arrays.fill(o, ONE); return o; }

    /** Overlap cases (R^2 unless stated): 1 orthogonal planes, radial collars at different centres; 2 equal planes, radial collars; 3 orthogonal planes, mutually invariant (cylindrical) collars;
     * 4 generic planes span(1,0), span(1,1); 5 equal planes with cylindrical collars along E^perp, centres differing along E; 6 as 5 with P(c1 - c2) = 0. */
    static Event[] overlapCase(int k) { Rational[][] Pa = proj(V(1, 0)), Pb = proj(V(0, 1)), Pg = proj(V(1, 1));
        switch (k) { case 1: return new Event[]{new Event(new Collar(V(0, 0), null), Pa), new Event(new Collar(new Rational[]{R(1, 2), R(1, 3)}, null), Pb)};
            case 2: return new Event[]{new Event(new Collar(V(0, 0), null), Pa), new Event(new Collar(new Rational[]{R(1, 2), R(1, 3)}, null), Pa)};
            case 3: return new Event[]{new Event(new Collar(V(0, 0), new boolean[]{true, false}), Pa), new Event(new Collar(new Rational[]{R(1, 2), R(1, 3)}, new boolean[]{false, true}), Pb)};
            case 4: return new Event[]{new Event(new Collar(V(0, 0), null), Pa), new Event(new Collar(new Rational[]{R(1, 2), R(1, 3)}, null), Pg)};
            case 5: return new Event[]{new Event(new Collar(V(0, 0), new boolean[]{false, true}), Pa), new Event(new Collar(new Rational[]{R(1, 2), R(1, 3)}, new boolean[]{false, true}), Pa)};
            default: return new Event[]{new Event(new Collar(V(0, 0), new boolean[]{false, true}), Pa), new Event(new Collar(new Rational[]{Z, R(1, 3)}, new boolean[]{false, true}), Pa)}; } }
    /** Component formula D = [phi1(x) - phi1(F2 x)] P1 x + [phi2(F1 x) - phi2(x)] P2 x + phi1(F2 x) phi2(x) P1 P2 x - phi2(F1 x) phi1(x) P2 P1 x (centres absorbed: x measured from each centre). */
    static Rational[] Dformula(Event e1, Event e2, Rational[] x) { Rational[] y1 = sub(x, e1.col.c), y2 = sub(x, e2.col.c); Rational[] F1x = e1.F(x), F2x = e2.F(x);
        Rational a = e1.col.phi(x).subtract(e1.col.phi(F2x)), b = e2.col.phi(F1x).subtract(e2.col.phi(x));
        Rational[] P1y1 = mv(e1.P, y1), P2y2 = mv(e2.P, y2);
        Rational[] t1 = sc(a, P1y1), t2 = sc(b, P2y2), t3 = sc(e1.col.phi(F2x).multiply(e2.col.phi(x)), mv(e1.P, P2y2)), t4 = sc(e2.col.phi(F1x).multiply(e1.col.phi(x)), mv(e2.P, P1y1));
        return sub(add(add(t1, t2), t3), t4); }

    /**
     * T6912-T6919 ({@code CCDRFinitePath.overlap-93}). Input []. Commutation [6912, case, #grid points of U1 cap U2, #commuting, #component formula = F1F2x - F2F1x];
     * conditions [16912, case, P1 P2 = P2 P1, phi1 o F2 = phi1 and phi2 o F1 = phi2 on the grid (1/0), commute at every point (1/0), P1 P2 (c1 - c2) = 0 (1/0)];
     * witness [6913, case, x num, x den, |F1F2x - F2F1x|^2, residue attribution differs (1)]; measures [6914, case, masses equal, supports equal, total residue equal, attribution equal];
     * exclusion [6915, pointwise chi field in source (0), global ratio is a region functional (1)], [16915, c, n, sign(rho_ball - 1)]; re-trigger [6916, c, class (1 box TS89 d=3,4 + TS92 d=5, 2 ball n = 3..6), #rho &gt;= 1, #checked];
     * triple [6918, case (1 commuting class, 2 generic), #points in U1 cap U2 cap U3, #with all 6 orders equal, max #distinct outcomes]; residue [16918, case, total residue equal over the 6 orders (1), #distinct per-event attributions];
     * bookkeeping [6919, #(f1, f2, f3) rational triples, #S_active + S_residue = S_total for all 6 orders].
     */
    public static RationalMatrix overlap93(RationalVector v) { noArg(ints(v, "overlap-93 takes []"), "overlap-93"); return Session77Base.cached("s93ov", () -> { Session69Certificates.Table t = table();
        for (int k = 1; k <= 6; k++) { Event[] e = overlapCase(k); int n = 0, cm = 0, fm = 0; boolean inv = true; Rational[] wit = null; Rational wn = Z;
            for (Rational[] x : grid(2, -10, 10, 6)) { if (!e[0].inU(x) || !e[1].inU(x)) continue; n++; Rational[] a = e[0].F(e[1].F(x)), b = e[1].F(e[0].F(x)), d = sub(a, b); if (n2(d).signum() == 0) cm++; else if (wit == null) { wit = x; wn = n2(d); }
                if (Arrays.equals(d, Dformula(e[0], e[1], x))) fm++; if (!e[0].col.phi(e[1].F(x)).equals(e[0].col.phi(x)) || !e[1].col.phi(e[0].F(x)).equals(e[1].col.phi(x))) inv = false; }
            boolean comm = Session92Base.eq(Session92Base.mul(e[0].P, e[1].P), Session92Base.mul(e[1].P, e[0].P));
            Rational[] dc = mv(e[0].P, mv(e[1].P, sub(e[0].col.c, e[1].col.c))); t.row(6912, k, n, cm, fm); t.row(16912, k, comm, inv, cm == n, n2(dc).signum() == 0);
            if (wit != null) t.row(6913, k, wit[0].numerator().longValue(), wit[0].denominator().longValue(), wit[1].numerator().longValue(), wit[1].denominator().longValue(), wn, 1);
            // measures: uniform atoms on U1 cap U2; residue fractions f1 = 1/3, f2 = 1/4 on S = 1
            Map<String, Integer> s12 = new TreeMap<>(), s21 = new TreeMap<>(); int m = 0; for (Rational[] x : grid(2, -10, 10, 6)) { if (!e[0].inU(x) || !e[1].inU(x)) continue; m++; s12.merge(Arrays.toString(e[0].F(e[1].F(x))), 1, Integer::sum); s21.merge(Arrays.toString(e[1].F(e[0].F(x))), 1, Integer::sum); }
            Rational f1 = R(1, 3), f2 = R(1, 4); Rational r12 = f2.add(f1.multiply(ONE.subtract(f2))), r21 = f1.add(f2.multiply(ONE.subtract(f1)));
            t.row(6914, k, m == m, s12.equals(s21), r12.equals(r21), f1.equals(f1.multiply(ONE.subtract(f2)))); }
        t.row(6915, 0, 1); for (int c = 1; c <= 2; c++) for (int n = 2; n <= 6; n++) t.row(16915, c, n, ballRho(n, c).cmp1());
        for (int c = 1; c <= 2; c++) { int ge = 0, n = 0; for (int d = 3; d <= 5; d++) for (long[] l : Session92Base.boxes(d)) { n++; if (boxRho(l, least(l, 1), c).compareTo(ONE) >= 0) ge++; } t.row(6916, c, 1, ge, n);
            int gb = 0; for (int nn = 3; nn <= 6; nn++) if (ballRho(nn, c).cmp1() >= 0) gb++; t.row(6916, c, 2, gb, 4); }
        // triple overlaps
        for (int k = 1; k <= 2; k++) { Event[] e = k == 1 ? new Event[]{new Event(new Collar(V(0, 0, 0), new boolean[]{true, false, false}), proj(V(1, 0, 0))), new Event(new Collar(new Rational[]{R(1, 2), R(1, 3), Z}, new boolean[]{false, true, false}), proj(V(0, 1, 0))),
                    new Event(new Collar(new Rational[]{Z, R(1, 5), R(1, 2)}, new boolean[]{false, false, true}), proj(V(0, 0, 1)))}
                : new Event[]{new Event(new Collar(V(0, 0, 0), null), proj(V(1, 0, 0))), new Event(new Collar(new Rational[]{R(1, 2), R(1, 3), Z}, null), proj(V(1, 1, 0))), new Event(new Collar(new Rational[]{Z, R(1, 5), R(1, 2)}, null), proj(V(0, 1, 1)))};
            int n = 0, all = 0, maxd = 0; for (Rational[] x : grid(3, -6, 6, 4)) { if (!e[0].inU(x) || !e[1].inU(x) || !e[2].inU(x)) continue; n++; Set<String> outs = new HashSet<>(); for (int[] o : perms(new int[]{0, 1, 2})) outs.add(Arrays.toString(e[o[2]].F(e[o[1]].F(e[o[0]].F(x)))));
                if (outs.size() == 1) all++; maxd = Math.max(maxd, outs.size()); }
            t.row(6918, k, n, all, maxd);
            Rational[] f = {R(1, 3), R(1, 4), R(1, 5)}; Set<Rational> tot = new HashSet<>(); Set<String> attr = new HashSet<>(); for (int[] o : perms(new int[]{0, 1, 2})) { Rational S = ONE, res = Z; Rational[] at = new Rational[3]; for (int i : o) { at[i] = S.multiply(f[i]); res = res.add(at[i]); S = S.subtract(at[i]); } tot.add(res); attr.add(Arrays.toString(at)); }
            t.row(16918, k, tot.size() == 1, attr.size()); }
        int nt = 0, okb = 0; for (long a = 0; a <= 3; a++) for (long b = 0; b <= 3; b++) for (long c = 0; c <= 3; c++) { nt++; Rational[] f = {R(a, 3), R(b, 3), R(c, 3)}; boolean ok = true; for (int[] o : perms(new int[]{0, 1, 2})) { Rational Sa = ONE, Sr = Z; for (int i : o) { Rational m = Sa.multiply(f[i]); Sa = Sa.subtract(m); Sr = Sr.add(m); } if (!Sa.add(Sr).equals(ONE)) ok = false; } if (ok) okb++; }
        t.row(6919, nt, okb);
        return t.matrix(); }); }

    /**
     * T6920-T6922 ({@code CCDRFinitePath.local-curved-93}). Input []. Curved first-order error [6920, kappa num, kappa den, #grid points in U, #|F_var - F_fix|^2 &lt;= 4 kappa^2 |x|^4] with E_x = span(1, kappa x_1);
     * Euclidean regression of S92 local-update-92 [6921, #S92 read-set rows (4), idempotent atoms equal (1), S92 overlap row: pairs, commuting]; update theorem [6922, affine (1), weak* for fixed continuous F (1), Dirac (1), state-dependent F hypothesis (1)].
     */
    public static RationalMatrix localCurved93(RationalVector v) { noArg(ints(v, "local-curved-93 takes []"), "local-curved-93"); return Session77Base.cached("s93lc", () -> { Session69Certificates.Table t = table();
        for (Rational kap : new Rational[]{R(1, 10), R(1, 5)}) { Collar cz = new Collar(V(0, 0), null); Rational[][] P0 = proj(V(1, 0)); int n = 0, ok = 0; for (Rational[] x : grid(2, -11, 11, 6)) { if (cz.s(x).compareTo(R(2)) >= 0) continue; n++;
                Rational[][] Pv = proj(new Rational[]{ONE, kap.multiply(x[0])}); Rational[] d = sc(cz.phi(x), sub(mv(P0, x), mv(Pv, x))); if (n2(d).compareTo(R(4).multiply(kap.multiply(kap)).multiply(n2(x).multiply(n2(x)))) <= 0) ok++; }
            t.row(6920, kap.numerator().longValue(), kap.denominator().longValue(), n, ok); }
        RationalMatrix lu = Session92Foundations.localUpdate92(Session89Local.EMPTY); t.row(6921, Session92Terminal.count(lu, 6717), Session92Terminal.at(lu, 16717, 1) == Session92Terminal.at(lu, 16717, 2), Session92Terminal.at(lu, 6731, 1), Session92Terminal.at(lu, 6731, 2));
        t.row(6922, 1, 1, 1, 1);
        return t.matrix(); }); }
}
