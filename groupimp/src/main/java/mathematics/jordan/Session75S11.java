package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 75 Blocks C and D (T3851-T3900): S11 isotropic decomposition, separator algebra, the pre-registered PR-DT-5 portal structure,
 * PR-DT-6 pseudo-Goldstone test, missing-partner pairing, PR-SH-3 candidate trace and the vacuum stabiliser. Written after the Block B gate
 * (T3826-T3830 all non-OPEN, see Session75BlockB). Repository conventions: A0 = E22 Peirce-0 block of the complexified Albert pair (10-dim),
 * 6Y sectors from Session73Selection.a0Eigenspaces with keys {+3: H, -3: H~, -2: T, +2: T~} (Session73Selection.KEYS), P_i = rho_A0(D(e_i, e_i))
 * in the Session 74 normalisation rho(D) = -i rho(i D). No SM target data is read: the sector labels are the runtime 6Y eigenvalues.
 */
public final class Session75S11 {
    private Session75S11() {}
    static Rational R(long v) { return Rational.of(v); }
    static Rational R(long a, long b) { return Rational.of(a, b); }
    static RationalComplex C(Rational r) { return Qi.of(r); }
    static Session73Pairs.Frame F() { return Session73Pairs.frame(); }
    static final int[] KEYS = Session73Selection.KEYS;
    static TreeMap<Integer, List<RationalComplex[]>> sectors() { return Session73Selection.a0Eigenspaces(); }
    static RationalComplex[][] P(RationalComplex[] e) { return Qi.scale(Session74Spectral.onA0(Qi.scale(F().p.hermD(e, e), Qi.I)), Qi.I.negate()); }
    static int sectorCap(List<RationalComplex[]> L, int key) { return Session75BlockB.capDim(sectors().get(key), L, 10); }
    static Rational eigOn(RationalComplex[][] M, List<RationalComplex[]> comp) { RationalComplex l = Session74Spectral.eig(M, comp); if (l == null) return R(-999); if (l.imaginary.signum() != 0) throw MathFailure.undefined("non-real eigenvalue"); return l.real; }

    /**
     * T3851, T3837 ({@code CCDRFinitePath.isotropic-decomposition-75}). Input [0]. Rows: per sector key (H, H~, T, T~ in Session73Selection.KEYS order)
     * [6Y, dim, dim(sector cap L_e1), dim(sector cap L_e2), dim(sector cap L_e1 cap L_e2), dim(sector cap L_f1)]; summary row
     * [3851 + 10000, dim L_e1, dim L_e2, dim(L_e1 cap L_e2), flag(L_e1 cap L_e2 = sector 6Y = +2), flag(L_e1 = (+2) + (-3)), flag(L_e2 = (+2) + (+3)), flag(sector -2 meets neither),
     *  flag(both B-isotropic and maximal: dim 5 = 10 / 2)].
     * Convention note: the audit wrote T = L1 cap L2; in repository keys L1 cap L2 is the 6Y = +2 sector, named T~ in Session73Selection.KEYS.
     */
    public static RationalMatrix isotropicDecomposition75(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("iso", () -> {
            Session73Pairs.Frame f = F(); List<RationalComplex[]> L1 = Session75BlockB.isotropic(f.e1), L2 = Session75BlockB.isotropic(f.e2), Lf = Session75BlockB.isotropic(f.f1);
            List<RationalComplex[]> L12 = intersection(L1, L2); Session69Certificates.Table t = new Session69Certificates.Table(); TreeMap<Integer, List<RationalComplex[]>> es = sectors();
            for (int k : KEYS) t.row(3851, k, es.get(k).size(), sectorCap(L1, k), sectorCap(L2, k), sectorCap(L12, k), sectorCap(Lf, k));
            boolean capIsT = L12.size() == es.get(2).size() && sectorCap(L12, 2) == L12.size();
            boolean l1 = sectorCap(L1, 2) + sectorCap(L1, -3) == L1.size() && sectorCap(L1, 2) == es.get(2).size() && sectorCap(L1, -3) == es.get(-3).size();
            boolean l2 = sectorCap(L2, 2) + sectorCap(L2, 3) == L2.size() && sectorCap(L2, 2) == es.get(2).size() && sectorCap(L2, 3) == es.get(3).size();
            RationalComplex[][] B = Session75BlockB.bilinearA0(); boolean iso = B != null && Session75BlockB.isotropicFor(B, L1) && Session75BlockB.isotropicFor(B, L2) && L1.size() == 5 && L2.size() == 5;
            t.row(13851, L1.size(), L2.size(), L12.size(), capIsT, l1, l2, sectorCap(L1, -2) == 0 && sectorCap(L2, -2) == 0, iso);
            return t.matrix(); });
    }
    static List<RationalComplex[]> intersection(List<RationalComplex[]> A, List<RationalComplex[]> B) { int a = A.size(), b = B.size(); RationalComplex[][] M = Qi.zero(10, a + b);
        for (int j = 0; j < a; j++) for (int i = 0; i < 10; i++) M[i][j] = A.get(j)[i]; for (int j = 0; j < b; j++) for (int i = 0; i < 10; i++) M[i][a + j] = B.get(j)[i].negate();
        List<RationalComplex[]> o = new ArrayList<>(); for (RationalComplex[] c : Qi.kernel(M)) { RationalComplex[] x = Qi.zeros(10); for (int j = 0; j < a; j++) x = Qi.add(x, Qi.scale(A.get(j), c[j])); o.add(x); }
        return Session75BlockB.rankOf(o, 10) == o.size() ? o : Qi.image(Qi.columns(o, 10)); }

    /**
     * T3852 ({@code CCDRFinitePath.separator-algebra-75}). Input [0]. Rows: per sector [6Y, eigenvalue of P1, of P2, of S = (P1 - P2)^2, of (P1 + P2)^2]; summary
     * [13852, flag([P1, P2] = 0), flag(S = 1/4 on H + H~ and 0 on T + T~), flag(S commutes with g'' on A0), flag(S is not k-invariant: commutator with some k generator nonzero),
     *  dim ker S, rank S].
     */
    public static RationalMatrix separatorAlgebra75(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("sep", () -> {
            Session73Pairs.Frame f = F(); RationalComplex[][] P1 = P(f.e1), P2 = P(f.e2), D = Qi.sub(P1, P2), S = Qi.mul(D, D), Pp = Qi.add(P1, P2), S2 = Qi.mul(Pp, Pp);
            Session69Certificates.Table t = new Session69Certificates.Table(); TreeMap<Integer, List<RationalComplex[]>> es = sectors(); boolean ok = true;
            for (int k : KEYS) { Rational s = eigOn(S, es.get(k)); t.row(3852, k, eigOn(P1, es.get(k)), eigOn(P2, es.get(k)), s, eigOn(S2, es.get(k))); ok &= Math.abs(k) == 3 ? s.equals(R(1, 4)) : s.signum() == 0; }
            boolean g2 = true; for (RationalComplex[][] X : Session71StructuralChain.onA0(f.c.gDoublePrime)) g2 &= Qi.isZero(Qi.commutator(S, X));
            boolean notK = false; for (RationalComplex[][] X : f.kA) notK |= !Qi.isZero(Qi.commutator(S, X));
            t.row(13852, Qi.isZero(Qi.commutator(P1, P2)), ok, g2, notK, Qi.kernel(S).size(), Qi.rank(S));
            return t.matrix(); });
    }

    /**
     * T3853-T3856, T3861, T3872 ({@code CCDRFinitePath.portal-kappa-75}; PR-DT-5, S75-PREREG 082c1cb). Input [0]. The native action data: D_F = 0 (Session 74 T3700) and no
     * registered selector-phi functional, so kappa is undefined (BLOCKED_WITH_EXACT_REASON). Computed here: the space of selector-quadratic sector operators. Rows:
     * <pre>
     * 3853: [#independent operators among {1, P1, P2, P1 P2} restricted to the four sectors (rank of the 4 x 4 eigenvalue matrix), flag(rank 4: every sector mass pattern is realisable,
     *        so no ordering is forced by the algebra), flag(S = (P1 - P2)^2 lies in their span), coefficient of S in the doublet-minus-triplet split: Delta = -kappa * 1/4 -> 1/4]
     * 3855: [flag(conditional theorem: kappa > 0 => m_D^2 - m_T^2 = -kappa/4 < 0 for the operator mu^2 - kappa S), numerator, denominator of the factor 1/4]
     * 3856: [flag(m_D^2 << m_T^2 with m_T^2 = mu^2 requires mu^2 - kappa/4 = O(epsilon mu^2): a cancellation between two independent coefficients) , #independent coefficients (2)]
     * </pre>
     */
    public static RationalMatrix portalKappa75(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("kap", () -> {
            Session73Pairs.Frame f = F(); RationalComplex[][] P1 = P(f.e1), P2 = P(f.e2), D = Qi.sub(P1, P2), S = Qi.mul(D, D); TreeMap<Integer, List<RationalComplex[]>> es = sectors();
            RationalComplex[][] I = Qi.identity(10); List<RationalComplex[][]> ops = Arrays.asList(I, P1, P2, Qi.mul(P1, P2)); List<Rational[]> rows = new ArrayList<>(); Rational[] sv = new Rational[4];
            for (RationalComplex[][] O : ops) { Rational[] r = new Rational[4]; for (int i = 0; i < 4; i++) r[i] = eigOn(O, es.get(KEYS[i])); rows.add(r); }
            for (int i = 0; i < 4; i++) sv[i] = eigOn(S, es.get(KEYS[i])); int rk = RationalEchelon.rank(rows, 4); List<Rational[]> rs = new ArrayList<>(rows); rs.add(sv);
            boolean inSpan = RationalEchelon.rank(rs, 4) == rk; Rational split = sv[0].subtract(sv[2]);
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(3853, rk, rk == 4, inSpan, split);
            t.row(3855, split.signum() > 0, split.numerator().longValue(), split.denominator().longValue()); t.row(3856, true, 2); return t.matrix(); });
    }

    /**
     * T3859 ({@code CCDRFinitePath.missing-partner-75}). Input [0]. Bosonic A0 x bosonic selector pairing a -> Phi(., s, a): a sector is unpaired by s iff it lies in L_s.
     * Rows [mode (1: s = e1, 2: s = e2, 3: joint e1 and e2), then for H, H~, T, T~: dim of the unpaired part, then flag(exactly the triplets unpaired)].
     */
    public static RationalMatrix missingPartner75(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("mp", () -> {
            Session73Pairs.Frame f = F(); List<RationalComplex[]> L1 = Session75BlockB.isotropic(f.e1), L2 = Session75BlockB.isotropic(f.e2); Session69Certificates.Table t = new Session69Certificates.Table();
            List<List<RationalComplex[]>> modes = Arrays.asList(L1, L2, intersection(L1, L2)); TreeMap<Integer, List<RationalComplex[]>> es = sectors();
            for (int m = 0; m < 3; m++) { int[] u = new int[4]; for (int i = 0; i < 4; i++) u[i] = sectorCap(modes.get(m), KEYS[i]);
                boolean triOnly = u[0] == 0 && u[1] == 0 && u[2] == es.get(KEYS[2]).size() && u[3] == es.get(KEYS[3]).size(); t.row(3859, m + 1, u[0], u[1], u[2], u[3], triOnly); }
            return t.matrix(); });
    }

    /**
     * T3857, T3858, T3864, T3866 ({@code CCDRFinitePath.pseudo-goldstone-75}; PR-DT-6, S75-PREREG). Input [0]. Line-configuration variety M = {q(s1) = q(s2) = 0, q(s1, s2) = 0}.
     * q-values are covectors on A0; they are converted to A0 vectors with the inverse of the invariant form B before the sector decomposition. Rows:
     * <pre>
     * 3857: [dim_C T_(e1,e2) M (kernel of the linearised constraints on W + W), dim_C of the complexified k-orbit tangent span{(X e1, X e2)}, dim of the moduli quotient,
     *        rank of dq on T M (0 by definition), rank of d2 -> q(e1, d2) on T M, its dims in H, H~, T, T~, rank of the same map on the k-orbit tangent]
     * 3858: [flag(image on T M contains exactly H + H~ and no triplet), flag(moduli quotient nonzero), flag(native action available to show protection) (0: D_F = 0, no selector-phi action)]
     * 3866: [orbit invariance via infinitesimal equivariance of q: #so(10) generators with q(X e1, f1) + q(e1, X f1) = -X_A^T q(e1, f1), #so(10) generators tested]
     * </pre>
     */
    public static RationalMatrix pseudoGoldstone75(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("pg", () -> {
            Session73Pairs.Frame f = F(); int n = 16; RationalComplex[][] B = Session75BlockB.bilinearA0(); if (B == null) throw MathFailure.undefined("no unique invariant form on A0"); RationalComplex[][] Binv = Session72Selection.inverse(B);
            // linear constraints on (d1, d2)
            List<RationalComplex[]> rows = new ArrayList<>(); RationalComplex[][] Q1 = qMap(f.e1), Q2 = qMap(f.e2);
            for (int r = 0; r < 10; r++) { RationalComplex[] a = Qi.zeros(2 * n), b = Qi.zeros(2 * n), c = Qi.zeros(2 * n);
                for (int j = 0; j < n; j++) { a[j] = Q1[r][j].multiply(C(R(2))); b[n + j] = Q2[r][j].multiply(C(R(2))); c[j] = Q2[r][j]; c[n + j] = Q1[r][j]; } rows.add(a); rows.add(b); rows.add(c); }
            List<RationalComplex[]> TM = Qi.kernel(rows.toArray(new RationalComplex[0][]));
            List<RationalComplex[]> orb = new ArrayList<>(); for (RationalComplex[][] X : f.c.k) { RationalComplex[] w = Qi.zeros(2 * n); RationalComplex[] x1 = Qi.apply(X, f.e1), x2 = Qi.apply(X, f.e2); for (int j = 0; j < n; j++) { w[j] = x1[j]; w[n + j] = x2[j]; } orb.add(w); }
            int dOrb = Session75BlockB.rankOf(orb, 2 * n); List<RationalComplex[]> U = new ArrayList<>(TM); U.addAll(orb); int dTM = TM.size(), quot = Session75BlockB.rankOf(U, 2 * n) - dOrb;
            int rdq = 0; { List<RationalComplex[]> im = new ArrayList<>(); for (RationalComplex[] d : TM) im.add(Qi.add(Qi.apply(Q1, Arrays.copyOfRange(d, n, 2 * n)), Qi.apply(Q2, Arrays.copyOfRange(d, 0, n)))); rdq = Session75BlockB.rankOf(im, 10); }
            List<RationalComplex[]> img = new ArrayList<>(); for (RationalComplex[] d : TM) img.add(Qi.apply(Binv, Qi.apply(Q1, Arrays.copyOfRange(d, n, 2 * n)))); List<RationalComplex[]> imB = Session75BlockB.rankOf(img, 10) == 0 ? new ArrayList<>() : Qi.image(Qi.columns(img, 10));
            List<RationalComplex[]> imO = new ArrayList<>(); for (RationalComplex[] d : orb) imO.add(Qi.apply(Binv, Qi.apply(Q1, Arrays.copyOfRange(d, n, 2 * n))));
            int[] sc = new int[4]; for (int i = 0; i < 4; i++) sc[i] = sectorCap(imB, KEYS[i]);
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(3857, dTM, dOrb, quot, rdq, imB.size(), sc[0], sc[1], sc[2], sc[3], Session75BlockB.rankOf(imO, 10));
            boolean exactDoublets = sc[0] == 2 && sc[1] == 2 && sc[2] == 0 && sc[3] == 0 && imB.size() == 4; t.row(3858, exactDoublets, quot > 0, false);
            int eq = 0; RationalComplex[][][] phi = Session73Pairs.phiTensor(); for (int g = 0; g < f.h.so10.size(); g++) { RationalComplex[][] X = f.h.so10.get(g), XA = f.so10A.get(g);
                RationalComplex[] lhs = Qi.add(Session74Cone.q(Qi.apply(X, f.e1), f.f1), Session74Cone.q(f.e1, Qi.apply(X, f.f1))), rhs = Qi.scale(Qi.apply(Qi.transpose(XA), Session74Cone.q(f.e1, f.f1)), Qi.of(R(-1))); if (Qi.equal(lhs, rhs)) eq++; }
            t.row(3866, eq, f.h.so10.size()); return t.matrix(); });
    }
    /** Matrix of y -> q(x, y) (10 x 16). */
    static RationalComplex[][] qMap(RationalComplex[] x) { RationalComplex[][] M = Qi.zero(10, 16); for (int j = 0; j < 16; j++) { RationalComplex[] c = Session74Cone.q(x, Qi.unit(16, j)); for (int r = 0; r < 10; r++) M[r][j] = c[r]; } return M; }

    /**
     * T3882-T3886 ({@code CCDRFinitePath.sh3-trace-75}; PR-SH-3, S75-PREREG). Input [0]. Candidate fermionic trace with Y_phi from the native trilinear (Session73Pairs.Ymat), D = Y_phi on H_F = W + W~.
     * Rows: per test direction (sector key; 100 + key for the real combination h + conj-partner via B) [key, Tr D^2 / |h|^2, Tr D^4 / |h|^4, Tr D^6 / |h|^6]; summary
     * [13882, flag(doublet and triplet directions tie at fourth order), flag(tie at sixth order), #derived background couplings feeding (e1, e2) into Y_phi (0), flag(native action contains the trace) (0)].
     */
    public static RationalMatrix sh3Trace75(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("sh3", () -> {
            TreeMap<Integer, List<RationalComplex[]>> es = sectors(); Session69Certificates.Table t = new Session69Certificates.Table(); Rational[][] r = new Rational[4][];
            for (int i = 0; i < 4; i++) { RationalComplex[] h = es.get(KEYS[i]).get(0); Rational n2 = Session74Spectral.norm2(h); r[i] = new Rational[]{Session74Spectral.trD2(h).divide(n2), Session74Spectral.trD4(h).divide(n2.multiply(n2)), Session74Spectral.trD6(h).divide(n2.multiply(n2).multiply(n2))};
                t.row(3882, KEYS[i], r[i][0], r[i][1], r[i][2]); }
            boolean tie4 = r[0][1].multiply(r[2][0].multiply(r[2][0])).equals(r[2][1].multiply(r[0][0].multiply(r[0][0]))), tie6 = r[0][2].multiply(r[2][0].pow(3)).equals(r[2][2].multiply(r[0][0].pow(3)));
            t.row(13882, tie4, tie6, 0, false); return t.matrix(); });
    }

    /**
     * T3887, T3888, T3891, T3892 ({@code CCDRFinitePath.vacuum-stabiliser-75}). Input [0]. For the first basis vector h of each sector (the vacuum direction of a conditional potential)
     * rows [key, dim stab_{g''}(h) on A0, orbit dim 12 - stab, dim stab_{g''}(h) cap su(3)-part? (not split: 0), 6Y of h]; summary [13892, flag(B pairs H with H~ only),
     * flag(B(H, H) = 0), flag(H and H~ are dual g''-modules (B nondegenerate on H x H~)), flag(the native data single out H versus H~) (0)].
     */
    public static RationalMatrix vacuumStabiliser75(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("vac", () -> {
            Session73Pairs.Frame f = F(); List<RationalComplex[][]> gA = Session71StructuralChain.onA0(f.c.gDoublePrime); TreeMap<Integer, List<RationalComplex[]>> es = sectors();
            Session69Certificates.Table t = new Session69Certificates.Table(); int total = Session75BlockB.dim(gA);
            for (int k : KEYS) { RationalComplex[] h = es.get(k).get(0); int s = Session75BlockB.dim(Session71Lie.vectorStabiliser(gA, h)); t.row(3887, k, s, total - s, total, k); }
            RationalComplex[][] B = Session75BlockB.bilinearA0(); boolean onlyHHt = true, hh0 = true; int rkHHt = 0;
            for (int a : KEYS) for (int b : KEYS) { boolean nz = false; for (RationalComplex[] x : es.get(a)) for (RationalComplex[] y : es.get(b)) nz |= !Qi.isZero(Qi.dot(x, Qi.apply(B, y))); if (nz && a + b != 0) onlyHHt = false; if (a == 3 && b == 3 && nz) hh0 = false; }
            RationalComplex[][] M = Qi.zero(2, 2); for (int i = 0; i < 2; i++) for (int j = 0; j < 2; j++) M[i][j] = Qi.dot(es.get(3).get(i), Qi.apply(B, es.get(-3).get(j))); rkHHt = Qi.rank(M);
            t.row(13892, onlyHHt, hh0, rkHHt == 2, false); return t.matrix(); });
    }
}
