package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.Sp;

/**
 * Session 95 Block F (T7316-T7325): orientation data of eigen-line distributions (w_1 by exact winding parity, Rule 103), reflections and their spinor lifts in Cl(10) acting on Lambda C^5,
 * a finite-dimensional self-adjoint graph Dirac operator D = [[0, d*], [d, 0]] built from the Kato transports on each complex (kernel by explicit rank and by holonomy fixed spaces), and the star quiver
 * representations of the 84 label configurations (End, Ext^1 by the Euler form, Ext^2 = 0 for the hereditary path algebra, multiplicity of the thin module S = (1; 1, ..., 1)).
 */
public final class Session95Family {
    private Session95Family() {}
    static int iv(Rational r) { return r.numerator().intValue(); }

    // ------------------------------------------------------------------------------------------------------------ orientation
    /** Winding number of the closed rational polygon pts around 0 (exact quadrant counting; returns Integer.MIN_VALUE if the polygon meets 0). */
    static int winding(List<Rational[]> pts) { int w2 = 0; for (int i = 0; i < pts.size(); i++) { Rational[] a = pts.get(i), b = pts.get((i + 1) % pts.size()); if (a[0].signum() == 0 && a[1].signum() == 0) return Integer.MIN_VALUE; int qa = quad(a), qb = quad(b); int d = ((qb - qa) % 4 + 4) % 4;
            if (d == 1) w2 += 1; else if (d == 3) w2 -= 1; else if (d == 2) { Rational cr = a[0].multiply(b[1]).subtract(a[1].multiply(b[0])); if (cr.signum() == 0) return Integer.MIN_VALUE; w2 += cr.signum() > 0 ? 2 : -2; } } return w2 / 4; }
    static int quad(Rational[] p) { int x = p[0].signum(), y = p[1].signum(); if (x > 0 && y >= 0) return 0; if (x <= 0 && y > 0) return 1; if (x < 0 && y <= 0) return 2; return 3; }
    /** Loop samples (Pythagorean rational points on a circle of radius rad around (cx, cy), or the boundary of a square). */
    static List<Rational[]> circle(Rational cx, Rational cy, Rational rad, int m) { List<Rational[]> o = new ArrayList<>(); for (int k = 0; k < 4 * m; k++) { int q = k / m, s = k % m; Rational t = Rational.of(s, m); Rational c = Rational.ONE.subtract(t.multiply(t)).divide(Rational.ONE.add(t.multiply(t))), sn = Rational.of(2).multiply(t).divide(Rational.ONE.add(t.multiply(t)));
            Rational x = c, y = sn; for (int r = 0; r < q; r++) { Rational nx = y.negate(), ny = x; x = nx; y = ny; } o.add(new Rational[]{cx.add(rad.multiply(x)), cy.add(rad.multiply(y))}); } return o; }
    /** Eigen-line field of U = [[a, b], [b, c]]: its line is orientable along a loop iff the winding of (a - c, 2b) is even (the line angle is half the angle of (a - c, 2b)). */
    static int w1(List<Rational[]> loop, int field) { List<Rational[]> img = new ArrayList<>(); for (Rational[] p : loop) { Rational x = p[0], y = p[1]; Rational a, b, c;
            if (field == 0) { a = Rational.of(2).add(x); b = y; c = Rational.of(-2); } else { a = x; b = y; c = x.negate(); } img.add(new Rational[]{a.subtract(c), Rational.of(2).multiply(b)}); } int w = winding(img); return w == Integer.MIN_VALUE ? -1 : Math.floorMod(w, 2); }
    /** Real Clifford generators on Lambda C^5 (32): gamma(e_a) = cre_a + ann_a, gamma(i e_a) = i (cre_a - ann_a). */
    static RationalComplex[][] gam(int r) { int a = r % 5; RationalComplex[][] c = Session95Tannakian.cre(a), n = Session95Tannakian.ann(a); return r < 5 ? Qi.add(c, n) : Qi.scale(Qi.sub(c, n), Qi.I); }
    static RationalComplex[][] parity(int[] idx) { RationalComplex[][] o = Qi.zero(32, 32); for (int m = 0; m < 32; m++) { int s = 0; for (int a : idx) if ((m >> a & 1) == 1) s++; o[m][m] = Qi.of(s % 2 == 0 ? 1 : -1, 0); } return o; }
    /** Scalar c with A = c B (or null). */
    static RationalComplex ratio(RationalComplex[][] A, RationalComplex[][] B) { RationalComplex c = null; for (int i = 0; i < A.length; i++) for (int j = 0; j < A.length; j++) { if (Qi.isZero(B[i][j])) { if (!Qi.isZero(A[i][j])) return null; continue; } RationalComplex x = A[i][j].divide(B[i][j]); if (c == null) c = x; else if (!c.equals(x)) return null; } return c; }
    static int code(RationalComplex c) { if (c == null) return 0; if (c.equals(Qi.ONE)) return 1; if (c.equals(Qi.of(-1, 0))) return 2; if (c.equals(Qi.I)) return 3; if (c.equals(Qi.of(0, -1))) return 4; return 5; }

    /**
     * T7316-T7319 ({@code CCDRFinitePath.orientation-95}). Input []. w_1 witnesses [7316, field (0 simple-spectrum box field [[2+x, y], [y, -2]], 1 Clifford-type field [[x, y], [y, -x]]), loop (0 square boundary of [-1,1]^2, 1 circle radius 1 about 0), winding parity w_1 (0 orientable, 1 not, -1 loop meets the degeneracy locus), #loop samples];
     * reflections [7317, n, r, det(1 - 2 P_E) sign (+1 / -1 as 1/0), involution (1/0), fixed-space dim, orientation-reversing iff r odd (1/0)]; native reflection [17317, native E_coll available from Block G (0)];
     * Clifford [7318, #anticommutation relations verified among the 10 real generators, all hold (1/0), volume element = c (-1)^deg with c code (1: 1, 2: -1, 3: i, 4: -i, 0: not proportional), product of the 4 Q-reflections = c' (-1)^{n_Q} with c' code,
     * single reflection odd (maps Lambda^even to Lambda^odd) (1/0)]; [17318, Gamma_pa realised by the volume element on 16 + 16' (1/0), Gamma_Q realised by -1_Q (1/0), Gamma_pa Gamma_Q by their product (1/0)];
     * terminal [7319, orientation sign selected by native data (0), spin lift sign carried (+1 premise)].
     */
    public static RationalMatrix orientation95(RationalVector v) { noArg(ints(v, "orientation-95 takes []"), "orientation-95"); return Session77Base.cached("s95ori", () -> { Session69Certificates.Table t = table();
        List<Rational[]> sq = new ArrayList<>(); int m = 6; for (int k = 0; k < m; k++) sq.add(new Rational[]{Rational.of(-1).add(Rational.of(2 * k, m)), Rational.of(-1)}); for (int k = 0; k < m; k++) sq.add(new Rational[]{Rational.ONE, Rational.of(-1).add(Rational.of(2 * k, m))});
        for (int k = 0; k < m; k++) sq.add(new Rational[]{Rational.ONE.subtract(Rational.of(2 * k, m)), Rational.ONE}); for (int k = 0; k < m; k++) sq.add(new Rational[]{Rational.of(-1), Rational.ONE.subtract(Rational.of(2 * k, m))});
        List<Rational[]> ci = circle(Rational.ZERO, Rational.ZERO, Rational.ONE, 4);
        List<List<Rational[]>> loops = Arrays.asList(sq, ci); for (int f = 0; f < 2; f++) for (int l = 0; l < loops.size(); l++) t.row(7316, f, l, w1(loops.get(l), f), loops.get(l).size());
        for (int n = 3; n <= 4; n++) for (int r = 1; r < n; r++) { RationalComplex[][] R = Qi.identity(n); for (int i = 0; i < r; i++) R[i][i] = Qi.of(-1, 0); RationalComplex det = Qi.ONE; for (int i = 0; i < n; i++) det = det.multiply(R[i][i]);
            int fix = n - Qi.rank(Qi.sub(R, Qi.identity(n))); t.row(7317, n, r, det.equals(Qi.ONE), Qi.equal(Qi.mul(R, R), Qi.identity(n)), fix, det.equals(Qi.ONE) == (r % 2 == 0)); }
        RationalMatrix trg = Session95Trigger.modes95(Session89Local.EMPTY); int nativeE = 0; for (int r = 0; r < trg.rows(); r++) if (trg.get(r, 0).equals(Rational.of(7336))) nativeE = iv(trg.get(r, 1)); t.row(17317, nativeE);
        int rel = 0; boolean ok = true; for (int a = 0; a < 10; a++) for (int b = a; b < 10; b++) { rel++; RationalComplex[][] ac = Qi.add(Qi.mul(gam(a), gam(b)), Qi.mul(gam(b), gam(a))); RationalComplex[][] want = a == b ? Qi.scale(Qi.identity(32), Qi.of(2, 0)) : Qi.zero(32, 32); if (!Qi.equal(ac, want)) ok = false; }
        RationalComplex[][] vol = Qi.identity(32); for (int a = 0; a < 10; a++) vol = Qi.mul(vol, gam(a)); RationalComplex cv = ratio(vol, parity(new int[]{0, 1, 2, 3, 4}));
        RationalComplex[][] q4 = Qi.mul(Qi.mul(gam(3), gam(8)), Qi.mul(gam(4), gam(9))); RationalComplex cq = ratio(q4, parity(new int[]{3, 4}));
        boolean odd = true; RationalComplex[][] g0 = gam(0); for (int i = 0; i < 32; i++) for (int j = 0; j < 32; j++) if (!Qi.isZero(g0[i][j]) && Integer.bitCount(i) % 2 == Integer.bitCount(j) % 2) odd = false;
        t.row(7318, rel, ok, code(cv), code(cq), odd); t.row(17318, cv != null, cq != null, cv != null && cq != null); t.row(7319, nativeE, cv != null && cq != null);
        return t.matrix(); }); }

    // ------------------------------------------------------------------------------------------------------------ graph Dirac operator
    /** dim of the holonomy-fixed subspace at the root of a component (exact over the component field K). */
    static int fixedDim(Session94Field K, Session94Kato.Comp c) { Session94Kato.Ech e = new Session94Kato.Ech(K); int d = 5; for (RationalComplex[][][] H : c.hol) { RationalComplex[][][] M = K.subM(H, K.idM(d)); for (RationalComplex[][] row : M) e.add(row); } return d - e.rows.size(); }
    /** Explicit d on the ambient C^10 per vertex / edge, restricted to the fibre bases; returns [rank d, 5|V|, 5|E|, d maps fibres into fibres (1/0)]. */
    static int[] explicitD(Session94Kato.Result r) { Session94Field K = r.K; int nv = r.g.L.size(); List<Session94Kato.Edge> E = new ArrayList<>(); for (Session94Kato.Edge e : r.edges) if (!e.singular) E.add(e);
        Session94Kato.Ech ech = new Session94Kato.Ech(K); boolean into = true;
        for (int x = 0; x < nv; x++) for (RationalComplex[] b : r.g.L.get(x).vecs()) { RationalComplex[][] col = new RationalComplex[10 * E.size()][]; for (int i = 0; i < col.length; i++) col[i] = K.zero();
                RationalComplex[][] bv = new RationalComplex[10][]; for (int i = 0; i < 10; i++) bv[i] = K.of(b[i]);
                for (int k = 0; k < E.size(); k++) { Session94Kato.Edge e = E.get(k); if (e.x != x && e.y != x) continue; RationalComplex[][][] U = Session94Kato.U(K, e); RationalComplex[][] img = e.x == x ? Session94Kato.mulV(K, U, bv) : bv; RationalComplex sgn = e.x == x ? Qi.ONE : Qi.of(-1, 0);
                    if (e.x == x && !inFibre(K, r.g.L.get(e.y), img)) into = false; for (int i = 0; i < 10; i++) col[10 * k + i] = K.add(col[10 * k + i], K.mul(img[i], K.of(sgn))); }
                ech.add(col); }
        return new int[]{ech.rows.size(), 5 * nv, 5 * E.size(), into ? 1 : 0}; }
    static List<RationalComplex[]> concat(List<RationalComplex[]> a, List<RationalComplex[]> b) { List<RationalComplex[]> o = new ArrayList<>(a); o.addAll(b); return o; }
    static boolean inFibre(Session94Field K, Sp L, RationalComplex[][] v) { Session94Kato.Ech e = new Session94Kato.Ech(K); for (RationalComplex[] b : L.vecs()) { RationalComplex[][] w = new RationalComplex[10][]; for (int i = 0; i < 10; i++) w[i] = K.of(b[i]); e.add(w); } return !e.add(v); }
    /**
     * T7320-T7322 ({@code CCDRFinitePath.dirac-95}). Input []. Declared data per complex: fibre graph (vertices, non-singular edges; singular edges excluded from the domain), H = (+)_x L_x (+) (+)_e L_{y(e)} with the ambient h,
     * (d psi)_e = U_e psi_x - psi_y (Kato polar transport U_e, curvature allowed), D = [[0, d*], [d, 0]], Gamma = diag(1, -1), finite-dimensional full domain (D = D* and D Gamma = -Gamma D hold by construction once d maps fibres to fibres);
     * [7320, complex, |V|, |E| non-singular, rank d (explicit), d maps fibres to fibres (1/0), #vertices with sigma(L_x) = L_x (a fibrewise reality datum J needs all; 0 = none)];
     * kernel [7321, complex, dim ker d (explicit), dim ker d from holonomy fixed spaces (sum over components), agree (1/0), dim ker d*, index 5(|V| - |E|), #edges between distinct fibres (no common G_T action on ker D)];
     * family [7322, #objects with a native 3-dim generation multiplicity space (0), FAMILY code (0 derived, 1 UNDERDETERMINED[missing multiplicity space])].
     */
    public static RationalMatrix dirac95(RationalVector v) { noArg(ints(v, "dirac-95 takes []"), "dirac-95"); return Session77Base.cached("s95dirac", () -> { Session69Certificates.Table t = table(); int nat3 = 0;
        RationalMatrix tan = Session95Tannakian.hiso95(Session89Local.EMPTY); for (int r = 0; r < tan.rows(); r++) if (tan.get(r, 0).equals(Rational.of(7291))) nat3 = iv(tan.get(r, 2));
        for (int ci = 0; ci < Session95Holonomy.ncx(); ci++) { Session94Kato.Result r = Session95Holonomy.cx(ci); int[] d = explicitD(r); int kerExplicit = d[1] - d[0]; int kerHol = 0; for (Session94Kato.Comp c : r.comps) kerHol += fixedDim(r.K, c);
            int kerStar = d[2] - d[0]; int realFib = 0; for (Sp L : r.g.L) { List<RationalComplex[]> sl = new ArrayList<>(); for (RationalComplex[] x : L.vecs()) sl.add(Session88Clifford.sigma(x)); if (Session86Base.span(10, sl).dim() == Session86Base.span(10, concat(sl, L.vecs())).dim()) realFib++; }
            int distinctFib = 0; for (Session94Kato.Edge e : r.edges) if (!e.singular && !r.g.L.get(e.x).key.equals(r.g.L.get(e.y).key)) distinctFib++;
            t.row(7320, ci, d[1] / 5, d[2] / 5, d[0], d[3], realFib); t.row(7321, ci, kerExplicit, kerHol, kerExplicit == kerHol, kerStar, d[1] - d[2], distinctFib); }
        t.row(7322, nat3, nat3 > 0 ? 0 : 1); return t.matrix(); }); }

    // ------------------------------------------------------------------------------------------------------------ star quiver
    /**
     * T7323-T7324 ({@code CCDRFinitePath.quiver-95}). Input []. Per star [7323, star, k arms, dim End(M) = dim {X in gl5 : X N_i in N_i}, Euler form 25 - 6k, dim Ext^1 = End - Euler (Ext^2 = 0: hereditary path algebra), multiplicity of S = (1; 1..1) = dim cap N_i, A3 (1/0)];
     * summary [17323, #stars, #with S-multiplicity 2, #A3, S-multiplicity 2 iff A3 on all stars (1/0: RESTATEMENT)]; forced module type [7324, #stars with S-multiplicity 2 that are not A3 (forcing beyond the restatement), restatement holds (1/0)]; theta-stability: no theta in CCDR/P7 data, CONDITIONAL[supplied theta] (documented).
     */
    public static RationalMatrix quiver95(RationalVector v) { noArg(ints(v, "quiver-95 takes []"), "quiver-95"); return Session77Base.cached("s95qui", () -> { Session69Certificates.Table t = table(); int ns = 0, s2 = 0, a3n = 0, agree = 0;
        for (Session84Base.Star s : Session84Base.tnat()) { List<Sp> L = Session94A3.labels(s); List<RationalComplex[]> P = new ArrayList<>(); for (Sp N : L) P.add(Session94A3.plucker(N)); int k = L.size(); int end = Session95Invariants.stabDim(P) + 1; int euler = 25 - 6 * k;
            Sp cap = L.get(0); for (Sp x : L) cap = Session86Base.cap(cap, x); boolean a3 = Session94A3.a3(L); ns++; if (cap.dim() == 2) s2++; if (a3) a3n++; if ((cap.dim() == 2) == a3) agree++;
            t.row(7323, s.idx, k, end, euler, end - euler, cap.dim(), a3); }
        t.row(17323, ns, s2, a3n, agree == ns); t.row(7324, s2 - a3n, agree == ns); return t.matrix(); }); }
}
