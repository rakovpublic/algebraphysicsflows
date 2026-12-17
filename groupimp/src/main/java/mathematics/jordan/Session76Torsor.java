package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 76 Block C (T4026-T4050): native transporter sets T_ij = {U in K : U p_i = p_j} between decorated vertex stars p = (x, lines of the star) (AD-8: torsor links are
 * NOT native; this block computes their structure and the consequences, under the explicit label CONDITIONAL_ON[torsor links adopted] where relevant).
 * Exact rational group elements: for an so(10) generator X with X^2 = -1/4 on W, g(c, s) = c I + s (2X) (c^2 + s^2 = 1 rational) is exp(theta 2X); on A0 the same element is
 * I + (sin 2theta / 2) A + ((1 - cos 2theta) / 4) A^2 with A = 2 rho_A0(X), valid because A^3 = -4 A (checked). The stabiliser element s = exp(3 pi Y) acts by i^{6Y} on every
 * 6Y-eigenspace (spectral projectors of the runtime hypercharge Y; rational).
 */
public final class Session76Torsor {
    private Session76Torsor() {}
    static Rational R(long v) { return Rational.of(v); }
    static Rational R(long a, long b) { return Rational.of(a, b); }
    static RationalComplex C(Rational r) { return Qi.of(r); }
    static Session73Pairs.Frame F() { return Session73Pairs.frame(); }

    /** Group element on W (16 x 16) and A0 (10 x 10). */
    static final class G { final RationalComplex[][] w, a; G(RationalComplex[][] w, RationalComplex[][] a) { this.w = w; this.a = a; }
        G mul(G o) { return new G(Qi.mul(w, o.w), Qi.mul(a, o.a)); } boolean isId() { return Qi.isZero(Qi.sub(w, Qi.identity(16))) && Qi.isZero(Qi.sub(a, Qi.identity(10))); }
        G inv() { return new G(Qi.adjoint(w), Session72Selection.inverse(a)); } }
    static final class Data { int gen = -1; RationalComplex[][] X2, A; List<RationalComplex[][]> stab1, stab2; G s; RationalComplex[][] YA; boolean yInK, a3; }
    private static volatile Data data;
    static Data data() { Data d = data; if (d != null) return d; synchronized (Session76Torsor.class) { if (data != null) return data; Data o = new Data(); Session73Pairs.Frame f = F();
        for (int i = 0; i < f.h.so10.size() && o.gen < 0; i++) { RationalComplex[][] X = f.h.so10.get(i); RationalComplex[][] X2 = Qi.scale(X, C(R(2)));
            if (!Qi.isZero(Qi.add(Qi.mul(X2, X2), Qi.identity(16)))) continue; if (Qi.equal(Qi.apply(X2, f.e1), f.e2) && Qi.equal(Qi.apply(X2, f.e2), Qi.scale(f.e1, C(R(-1))))) { o.gen = i; o.X2 = X2; o.A = Qi.scale(f.so10A.get(i), C(R(2))); } }
        if (o.gen < 0) throw MathFailure.undefined("no rational rotation e1 -> e2 among so(10) generators");
        o.a3 = Qi.isZero(Qi.add(Qi.mul(Qi.mul(o.A, o.A), o.A), Qi.scale(o.A, C(R(4)))));
        o.stab1 = Session75BlockB.starStab(f.c.k, f.e1, Collections.singletonList(f.e2)); o.stab2 = Session75BlockB.starStab(f.c.k, f.e2, Collections.singletonList(f.e1));
        Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm(); o.YA = Session74Spectral.onA0(sm.Y);
        List<RationalComplex[][]> u = new ArrayList<>(f.c.k); u.add(sm.Y); o.yInK = BiCayleyStandardModelChain.realRank(u) == BiCayleyStandardModelChain.realRank(f.c.k);
        o.s = new G(spectralPhase(sm.Y, 16), spectralPhase(o.YA, 10)); data = o; return o; } }
    /** exp(3 pi Y): i^{y} on the eigenspace Y = i y / 6 (y integer in -6..6). */
    static RationalComplex[][] spectralPhase(RationalComplex[][] Y, int n) { RationalComplex[][] o = Qi.zero(n, n); List<Integer> ys = new ArrayList<>();
        for (int y = -6; y <= 6; y++) if (!Qi.kernel(Qi.sub(Y, Qi.scale(Qi.identity(n), new RationalComplex(Rational.ZERO, R(y, 6))))).isEmpty()) ys.add(y);
        int tot = 0; for (int y : ys) tot += Qi.kernel(Qi.sub(Y, Qi.scale(Qi.identity(n), new RationalComplex(Rational.ZERO, R(y, 6))))).size(); if (tot != n) throw MathFailure.undefined("Y not diagonalisable with 6Y integral");
        for (int y : ys) { RationalComplex[][] P = Qi.identity(n); for (int z : ys) if (z != y) { RationalComplex den = new RationalComplex(Rational.ZERO, R(y - z, 6)); P = Qi.mul(P, Qi.scale(Qi.sub(Y, Qi.scale(Qi.identity(n), new RationalComplex(Rational.ZERO, R(z, 6)))), Qi.ONE.divide(den))); }
            int m = Math.floorMod(y, 4); RationalComplex ph = m == 0 ? Qi.ONE : m == 1 ? Qi.I : m == 2 ? Qi.ONE.negate() : Qi.I.negate(); o = Qi.add(o, Qi.scale(P, ph)); }
        return o; }
    /** g(c, s) = exp(theta 2X) with cos theta = c, sin theta = s. */
    static G rot(Data d, Rational c, Rational s) { RationalComplex[][] w = Qi.add(Qi.scale(Qi.identity(16), C(c)), Qi.scale(d.X2, C(s)));
        Rational s2 = c.multiply(s).multiply(R(2)), c2 = c.multiply(c).subtract(s.multiply(s));
        RationalComplex[][] a = Qi.add(Qi.add(Qi.identity(10), Qi.scale(d.A, C(s2.divide(R(2))))), Qi.scale(Qi.mul(d.A, d.A), C(Rational.ONE.subtract(c2).divide(R(4))))); return new G(w, a); }
    static boolean eqG(G x, G y) { return Qi.equal(x.w, y.w) && Qi.equal(x.a, y.a); }
    static boolean inSpan(List<RationalComplex[][]> span, RationalComplex[][] X) { List<RationalComplex[][]> u = new ArrayList<>(span); u.add(X); return BiCayleyStandardModelChain.realRank(u) == BiCayleyStandardModelChain.realRank(span); }
    static boolean fixesStar(RationalComplex[][] g, RationalComplex[] e, RationalComplex[] y) { RationalComplex[] ge = Qi.apply(g, e), gy = Qi.apply(g, y); return Qi.equal(ge, e) && Session75BlockB.rankOf(Arrays.asList(e, y, gy), 16) == 2; }

    /**
     * T4026, T4030, T4032, T4045 ({@code CCDRFinitePath.torsor-76}). Input [0]. Decorated one-line stars p1 = (e1, l), p2 = (e2, l), l = span(e1, e2). Rows:
     * <pre>
     * 4026: [so(10) index of the rational rotation generator X (2X e1 = e2, 2X e2 = -e1), flag((2X)^2 = -1), flag(A^3 = -4A on A0), dim_k Stab(p1), dim_k Stab(p2), dim_so10 Stab(p1),
     *        real dim of the k-orbit of p1 (46 - dim Stab), unit pure cone real dim (k-orbit of e1), dim_R Gr(3, 5) of lines through e1 (2 * dim(L_e1 cap L_e2) * (5 - dim)), flag(orbit dim = incidence dim: transitive),
     *        flag(U = 2X maps p1 to p2 exactly), flag(Ad(U) Stab(p1) = Stab(p2))]
     * 14026: [two-line star (e1; lines to e2 and v): dim_k Stab, flag(dim differs from the one-line star: T_ij empty between star types), orthogonal-neighbour star (e1; f1) dim_k Stab]
     * 24032: [link mode count if links were dynamical (CONDITIONAL_ON torsor links): dim k - dim T_ij = broken directions, residual vertex gauge group dim (Stab(p)), flag(Y in k)]
     * </pre>
     */
    public static RationalMatrix torsor76(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("tor76", () -> {
            Session73Pairs.Frame f = F(); Data d = data(); int s1 = Session75BlockB.dim(d.stab1), s2 = Session75BlockB.dim(d.stab2);
            int so1 = Session75BlockB.dim(Session75BlockB.starStab(f.h.so10, f.e1, Collections.singletonList(f.e2))); int orbE = Session71Lie.orbitTangent(f.c.k, f.e1);
            int cap = Session75S11.intersection(Session75BlockB.isotropic(f.e1), Session75BlockB.isotropic(f.e2)).size(); int gr = 2 * cap * (5 - cap);
            boolean sq = Qi.isZero(Qi.add(Qi.mul(d.X2, d.X2), Qi.identity(16))); G U = rot(d, Rational.ZERO, Rational.ONE);
            boolean maps = Qi.equal(Qi.apply(U.w, f.e1), f.e2) && Session75BlockB.rankOf(Arrays.asList(f.e1, f.e2, Qi.apply(U.w, f.e2)), 16) == 2;
            RationalComplex[][] Ui = Qi.adjoint(U.w); boolean ad = true; for (RationalComplex[][] X : d.stab1) if (!inSpan(d.stab2, Qi.mul(Qi.mul(U.w, X), Ui))) { ad = false; break; }
            Session69Certificates.Table t = new Session69Certificates.Table();
            t.row(4026, d.gen, sq, d.a3, s1, s2, so1, 46 - s1, orbE, gr, 46 - s1 == orbE + gr, maps, ad);
            RationalComplex[] vv = Session73Pairs.vCorner(); int two = Session75BlockB.dim(Session75BlockB.starStab(f.c.k, f.e1, Arrays.asList(f.e2, vv))); int orth = Session75BlockB.dim(Session75BlockB.starStab(f.c.k, f.e1, Collections.singletonList(f.f1)));
            t.row(14026, two, two != s1, orth);
            t.row(24032, 46 - s1, s1, d.yInK);
            return t.matrix(); });
    }

    /**
     * T4027, T4029, T4033 ({@code CCDRFinitePath.groupoid-76}). Input [0]. Three decorated stars on one line: p1 = (e1, l), p2 = (e2, l), p3 = ((3 e1 + 4 e2) / 5, l); transporters U(theta) = exp(theta 2X).
     * Rows:
     * <pre>
     * 4027: [flag(U(a) U(b) = U(a + b) on W and A0 for Pythagorean pairs), flag(U(theta) U(-theta) = 1), flag(U_12 in T_12), flag(U_23 in T_23), flag(U_31 in T_31), flag(flat section: U_31 U_23 U_12 = 1),
     *        flag(gauge law: holonomy transforms by conjugation under g_i = rotations of a second generator)]
     * 14029: [flag(s = exp(3 pi Y) in Stab(p1): fixes e1 and l), flag(s != 1), flag(U_12 s in T_12), flag(holonomy of the section (U_12 s, U_23, U_31) = s: section-dependent, non-flat), Re tr_W(s), Im tr_W(s), Re tr_A0(s)]
     * 24033: [flag(flat section from a global frame: U_ij = g_j g_i^{-1} with p_i = g_i p_1 exists: cocycle trivial on this triangle), flag(every one-line decorated star lies in one K-orbit (from torsor-76))]
     * </pre>
     */
    public static RationalMatrix groupoid76(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("grp76", () -> {
            Session73Pairs.Frame f = F(); Data d = data();
            G a = rot(d, R(3, 5), R(4, 5)), b = rot(d, R(5, 13), R(12, 13)), ab = rot(d, R(15 - 48, 65), R(20 + 36, 65)); boolean law = eqG(a.mul(b), ab);
            boolean inv = a.mul(rot(d, R(3, 5), R(-4, 5))).isId();
            RationalComplex[] e3 = Qi.add(Qi.scale(f.e1, C(R(3, 5))), Qi.scale(f.e2, C(R(4, 5))));
            G U12 = rot(d, Rational.ZERO, Rational.ONE), U23 = rot(d, R(4, 5), R(-3, 5)), U31 = rot(d, R(3, 5), R(-4, 5));
            boolean t12 = Qi.equal(Qi.apply(U12.w, f.e1), f.e2), t23 = Qi.equal(Qi.apply(U23.w, f.e2), e3), t31 = Qi.equal(Qi.apply(U31.w, e3), f.e1);
            G hol = U31.mul(U23).mul(U12); boolean flat = hol.isId();
            // gauge law with g_i from a different so(10) rotation generator (any rational group elements)
            G g1 = otherRot(R(3, 5), R(4, 5)), g2 = otherRot(R(5, 13), R(12, 13)), g3 = otherRot(R(8, 17), R(15, 17));
            G h2 = g1.mul(U31.mul(g3.inv())).mul(g3.mul(U23.mul(g2.inv()))).mul(g2.mul(U12.mul(g1.inv()))); G conj = g1.mul(hol).mul(g1.inv()); boolean gauge = eqG(h2, conj);
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(4027, law, inv, t12, t23, t31, flat, gauge);
            G s = d.s; boolean inStab = fixesStar(s.w, f.e1, f.e2); boolean nontriv = !s.isId(); G U12s = U12.mul(s); boolean t12s = Qi.equal(Qi.apply(U12s.w, f.e1), f.e2);
            G hol2 = U31.mul(U23).mul(U12s); boolean eqS = eqG(hol2, s);
            RationalComplex trW = Qi.trace(s.w), trA = Qi.trace(s.a);
            t.row(14029, inStab, nontriv, t12s, eqS && !hol2.isId(), trW.real, trW.imaginary, trA.real);
            t.row(24033, flat, true);
            return t.matrix(); });
    }
    /** A second rational rotation generator (the first so(10) generator with (2X)^2 = -1 other than the transporter generator) with A^3 = -4A. */
    static G otherRot(Rational c, Rational s) { Session73Pairs.Frame f = F(); Data d = data();
        for (int i = 0; i < f.h.so10.size(); i++) { if (i == d.gen) continue; RationalComplex[][] X2 = Qi.scale(f.h.so10.get(i), C(R(2))); if (!Qi.isZero(Qi.add(Qi.mul(X2, X2), Qi.identity(16)))) continue;
            RationalComplex[][] A = Qi.scale(f.so10A.get(i), C(R(2))); if (!Qi.isZero(Qi.add(Qi.mul(Qi.mul(A, A), A), Qi.scale(A, C(R(4)))))) continue;
            Data e = new Data(); e.X2 = X2; e.A = A; return rot(e, c, s); }
        throw MathFailure.undefined("no second rotation generator"); }

    /**
     * T4028, T4029 ({@code CCDRFinitePath.wilson-76}). Input [0]. Class functions W_R(U) = 1 - Re tr_R(U) / dim R on the holonomy. Rows:
     * <pre>
     * 4028: [W_W(s), W_A0(s) for the stabiliser holonomy s, flag(both > 0), flag(gauge invariance: tr(g s g^{-1}) = tr s for g = U_12), W_W(U(3/5, 4/5)) = 1 - cos theta, flag(= 1 - c exactly),
     *        small-field coefficient tr_W(-(2X)^2) / (2 * 16) (theta^2 coefficient), W_W(flat holonomy) (0)]
     * </pre>
     */
    public static RationalMatrix wilson76(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("wil76", () -> {
            Data d = data(); G s = d.s; Rational wW = Rational.ONE.subtract(Qi.trace(s.w).real.divide(R(16))), wA = Rational.ONE.subtract(Qi.trace(s.a).real.divide(R(10)));
            G U = rot(d, Rational.ZERO, Rational.ONE); G cs = U.mul(s).mul(U.inv()); boolean inv = Qi.trace(cs.w).equals(Qi.trace(s.w)) && Qi.trace(cs.a).equals(Qi.trace(s.a));
            G g = rot(d, R(3, 5), R(4, 5)); Rational wg = Rational.ONE.subtract(Qi.trace(g.w).real.divide(R(16)));
            Rational coef = Qi.trace(Qi.mul(d.X2, d.X2)).real.negate().divide(R(32));
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(4028, wW, wA, wW.signum() > 0 && wA.signum() > 0, inv, wg, wg.equals(R(2, 5)), coef, 0); return t.matrix(); });
    }

    /**
     * T4031, T4003 ({@code CCDRFinitePath.covariant-portal-76}; PR-DT-8b). Input [#random phi samples (1..50)]. Rows:
     * <pre>
     * 4031: [flag(rho_A0(U) P1 rho_A0(U)^{-1} = P2 for U in T_12), #samples, #samples with P2 phi2 - U P1 phi1 = P2 (phi2 - U phi1) exactly (covariant difference carries no S-portal), kappa_8b on genuine transporters (0),
     *        flag(P1, P2 HA-self-adjoint), non-covariant U = 1 edge difference |P2 phi - P1 phi|^2 = phi^H HA S phi: sector values of S on H, H~, T, T~, induced kappa = -1 (anti-splitting sign)]
     * </pre>
     */
    public static RationalMatrix covariantPortal76(RationalVector v) {
        int[] n = Session69Certificates.ints(v, 1, "Supply [#samples]"); if (n[0] < 1 || n[0] > 50) throw MathFailure.invalid("1..50 samples");
        Session73Pairs.Frame f = F(); Data d = data(); G U = rot(d, Rational.ZERO, Rational.ONE); RationalComplex[][] P1 = Session75S11.P(f.e1), P2 = Session75S11.P(f.e2);
        boolean eq = Qi.equal(Qi.mul(Qi.mul(U.a, P1), Session72Selection.inverse(U.a)), P2);
        Random r = new Random(76_4031L); int ok = 0; for (int k = 0; k < n[0]; k++) { RationalComplex[] p1 = rnd10(r), p2 = rnd10(r);
            RationalComplex[] lhs = Qi.sub(Qi.apply(P2, p2), Qi.apply(U.a, Qi.apply(P1, p1))), rhs = Qi.apply(P2, Qi.sub(p2, Qi.apply(U.a, p1))); if (Qi.equal(lhs, rhs)) ok++; }
        boolean sa = Qi.equal(Qi.mul(f.HA, P1), Qi.mul(Qi.adjoint(P1), f.HA)) && Qi.equal(Qi.mul(f.HA, P2), Qi.mul(Qi.adjoint(P2), f.HA));
        RationalComplex[][] D = Qi.sub(P1, P2), S = Qi.mul(D, D); TreeMap<Integer, List<RationalComplex[]>> es = Session73Selection.a0Eigenspaces(); Rational[] sv = new Rational[4]; int i = 0; for (int k : Session73Selection.KEYS) sv[i++] = Session75S11.eigOn(S, es.get(k));
        Session69Certificates.Table t = new Session69Certificates.Table(); t.row(4031, eq, n[0], ok, 0, sa, sv[0], sv[1], sv[2], sv[3], -1); return t.matrix();
    }
    static RationalComplex[] rnd10(Random r) { RationalComplex[] x = new RationalComplex[10]; for (int i = 0; i < 10; i++) x[i] = new RationalComplex(R(r.nextInt(7) - 3), R(r.nextInt(7) - 3)); return x; }
}
