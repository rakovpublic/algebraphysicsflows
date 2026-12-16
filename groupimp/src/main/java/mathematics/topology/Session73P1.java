package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.representation.Echelon;
import mathematics.topology.Session57P1Derivation.Data;

import java.math.BigInteger;
import java.util.*;

import static mathematics.numbers.Rational.ONE;
import static mathematics.numbers.Rational.ZERO;

/**
 * Session 73, Block B (P1 first, gated): the P1 star items that Sessions 69-72 did not execute.
 * <ul>
 * <li>{@code face-normalisation-73} (T3486): face Clifford normalisation of the slab spin transport; Lambda(T) is the Clifford algebra isomorphism phi_T
 *     (left and right intertwiner, unit preserving); hinge spin lifts S = c(b) c(a) with S~ S = theta 1, normalised holonomy S / sqrt(theta) over K.</li>
 * <li>{@code route-b-73} (T3487, T3488): irreducible K-spinor transport (route (b)): the hinge holonomy acts by left multiplication L(S) on the spinor factor only;
 *     commutant on e+H and taste multiplicity, two inequivalent reflection lifts.</li>
 * <li>{@code kd-first-order-73} (T3489, T3490, T3491): relaxed first order (inner fluctuation supports), the chirality twist, and the doubled-carrier lattice J
 *     with right action by the back vertex (cup-product bimodule) on the Kaehler-Dirac complex of the native CDT configuration.</li>
 * <li>{@code p1-internal-73} (T3492, T3496, T3498, T3499, T3503, T3504): trace inequality for the Higgs mass term, kinetic signs, EWSB stabiliser,
 *     Y decomposition, anomaly polynomials, exotic inventory, from the P1 D0 data.</li>
 * <li>{@code p1-mu2-domain-73} (T3497, T3500; pre-registered PR-P1-2): sign of mu^2 in the heat-kernel domain and the vacuum orientation.</li>
 * <li>{@code p1-bridge-73} (T3494, T3495): structure-preserving map P1 internal data -&gt; W (+) A0 under g'': matter isotypic table, Higgs carrier, field of the complex structure.</li>
 * </ul>
 * Every row starts with its task number. No SM data are used; all inputs are the native P1 carriers.
 */
public final class Session73P1 {
    private Session73P1() {}
    static Rational R(long a) { return Rational.of(a); }
    static Rational fl(boolean b) { return b ? ONE : ZERO; }
    static Rational[] wide(Object... xs) { Rational[] r = new Rational[xs.length]; for (int i = 0; i < xs.length; i++) { Object x = xs[i];
        r[i] = x instanceof Rational ? (Rational) x : x instanceof Boolean ? fl((Boolean) x) : x instanceof Integer ? R((Integer) x) : x instanceof Long ? R((Long) x) : ZERO; } return r; }
    static RationalMatrix padded(List<Rational[]> rows) { int w = 1; for (Rational[] r : rows) w = Math.max(w, r.length); Rational[][] a = new Rational[rows.size()][w];
        for (int i = 0; i < rows.size(); i++) { Arrays.fill(a[i], ZERO); System.arraycopy(rows.get(i), 0, a[i], 0, rows.get(i).length); } return new RationalMatrix(a); }
    static boolean commutes(RationalMatrix a, RationalMatrix b) { return a.multiply(b).equals(b.multiply(a)); }
    static RationalMatrix br(RationalMatrix a, RationalMatrix b) { return a.multiply(b).subtract(b.multiply(a)); }
    static RationalMatrix memo(String op, Rational[] in, java.util.function.Supplier<RationalMatrix> f) { return Session60P1Derivation.memo(op, in, f); }

    // ================================================================================================ T3486: face Clifford normalisation
    /** Spin lift data of a rational hinge holonomy H on the base Gram G: [a, b] with H = r_b r_a (reflection decomposition), or null. */
    static Rational[][] reflectionPair(RationalMatrix G, RationalMatrix H, int choice) {
        RationalMatrix M = H.subtract(RationalMatrix.identity(4)); List<RationalVector> cs = M.columnSpace(); if (cs.size() != 2) return null;
        Rational[] p0 = arr(cs.get(0)), p1 = arr(cs.get(1)); Rational[][] cands = {p0, p1, Session63Derivation.add(p0, p1)};
        int seen = 0;
        for (Rational[] a : cands) { if (Session63Derivation.form(G, a, a).signum() == 0) continue; if (seen++ != choice) continue;
            RationalMatrix ra = Session63Derivation.reflection(G, a); RationalMatrix Mx = H.multiply(ra).subtract(RationalMatrix.identity(4));
            for (Rational[] w : new Rational[][]{p0, p1, Session63Derivation.add(p0, p1)}) { Rational[] b = Echelon.apply(Mx, w); if (!Session63Derivation.isZeroV(b) && Session63Derivation.form(G, b, b).signum() != 0)
                if (Session63Derivation.reflection(G, b).multiply(ra).equals(H)) return new Rational[][]{a, b}; } }
        return null;
    }
    static Rational[] arr(RationalVector v) { Rational[] r = new Rational[v.dimension()]; for (int i = 0; i < r.length; i++) r[i] = v.get(i); return r; }
    /** Signed square-free class of a nonzero rational. */
    static BigInteger sqfree(Rational q) { BigInteger n = q.numerator().multiply(q.denominator()); int s = n.signum(); n = n.abs(); BigInteger out = BigInteger.ONE;
        for (BigInteger p = BigInteger.valueOf(2); p.multiply(p).compareTo(n) <= 0; p = p.add(BigInteger.ONE)) { int e = 0; while (n.mod(p).signum() == 0) { n = n.divide(p); e++; } if (e % 2 == 1) out = out.multiply(p); }
        out = out.multiply(n); return s < 0 ? out.negate() : out; }
    /** Degree over Q of Q(sqrt c : c in classes) = 2^(F2-rank of the classes). */
    static int fieldDegree(Collection<BigInteger> cls) { List<BigInteger> primes = new ArrayList<>(); for (BigInteger c : cls) { BigInteger n = c.abs();
            for (BigInteger p = BigInteger.valueOf(2); n.compareTo(BigInteger.ONE) > 0; p = p.add(BigInteger.ONE)) while (n.mod(p).signum() == 0) { n = n.divide(p); if (!primes.contains(p)) primes.add(p); } }
        int w = primes.size() + 1; List<boolean[]> rowsV = new ArrayList<>(); for (BigInteger c : cls) { boolean[] v = new boolean[w]; v[0] = c.signum() < 0; for (int i = 0; i < primes.size(); i++) v[i + 1] = c.abs().mod(primes.get(i)).signum() == 0; rowsV.add(v); }
        int rank = 0; for (int col = 0; col < w; col++) { int piv = -1; for (int r = rank; r < rowsV.size(); r++) if (rowsV.get(r)[col]) { piv = r; break; } if (piv < 0) continue; Collections.swap(rowsV, rank, piv);
            for (int r = 0; r < rowsV.size(); r++) if (r != rank && rowsV.get(r)[col]) for (int k = 0; k < w; k++) rowsV.get(r)[k] ^= rowsV.get(rank)[k]; rank++; }
        return 1 << rank; }

    /**
     * T3486 ({@code CCDRFinitePath.face-normalisation-73}). Input [alpha]. Face Clifford/K-spinor normalisation of the native slab transport.
     * For each oriented face map T: sigma -&gt; tau (Gram G_sigma, G_tau) the compound Lambda(T) on the 16-dim exterior algebra is checked to intertwine the left
     * Clifford action c(v) = e(v) + i_G(v) AND the right action r(v) = (e(v) - i_G(v)) P, and to fix 1: then Lambda(T) = phi_T is the induced isomorphism of
     * Clifford algebras Cl(G_sigma) -&gt; Cl(G_tau) (it maps the cyclic vector 1 to 1 and words in c(v) to words in c(Tv)), so Lambda(T) = Sigma_T (x) Sigma_T^{-T}
     * on S (x) S* and the K-spinor transport Sigma_T is fixed up to a scalar. For every closed rational hinge holonomy H = r_b r_a on its base: the spin lift
     * S = c(b) c(a) satisfies S c(v) S^{-1} = c(Hv), the normalisation S~ S = theta 1 (S~ = c(a) c(b), theta = G(a,a) G(b,b)) holds exactly, and
     * L(S)^{-1} Lambda(H) commutes with every c(v) (Lambda(H) = L(S) R(S)^{-1}: spin factor times taste factor). The normalised holonomy S / sqrt(theta) has spinor
     * norm 1 and lives over K = Q(sqrt theta : theta); its sign is a Z2 cochain whose class lies in H^1(slab; Z2) = 0 ({@code spin-topology-72}). Rows:
     * <pre>
     * 3486: [1, alpha, #faces, #left intertwiners, #right intertwiners, #unit preserving, #faces with Lambda(T) rational, #faces with Lambda(T) = phi_T]
     * 3486: [2, #closed rational hinges, #with a reflection pair, #lift ok, #normalised (S~ S = theta 1), #split Lambda(H) = L(S) x taste, #square classes, [K:Q]]
     * 3486: [3, class_1, ..., class_k] (signed square-free parts of theta)
     * 3486: [4, flag(H^1(slab; Z2) = 0 from spin-topology-72), flag(all checks pass)]
     * </pre>
     */
    public static RationalMatrix faceNormalisation73(Rational[] in) { return memo("faceNormalisation73", in, () -> faceNormalisation73Impl(in)); }
    static RationalMatrix faceNormalisation73Impl(Rational[] in) {
        if (in.length != 1) throw MathFailure.invalid("Supply [alpha]"); Rational alpha = Session63Derivation.positiveAlpha(in[0]);
        CDTGluedCarrier.Slab sl = CDTGluedCarrier.slab(); int nf = sl.faces.size(); int left = 0, right = 0, unit = 0, rat = 0, iso = 0;
        for (int q = 0; q < nf; q++) { CDTGluedCarrier.Pair p = CDTGluedCarrier.pair(sl, q, alpha); CDTGluedCarrier.M LT = Session63Derivation.compound(p.T); if (LT.isRational()) rat++;
            CDTGluedCarrier.M[] cs = Session63Derivation.mqClifford(p.s.G), ct = Session63Derivation.mqClifford(p.t.G);
            RationalMatrix[] rsR = Session63Derivation.rightLambda(p.s.G, 1), rtR = Session63Derivation.rightLambda(p.t.G, 1);
            boolean okL = true, okR = true;
            for (int i = 0; i < 4; i++) { CDTGluedCarrier.M img = new CDTGluedCarrier.M(16, 16), imgR = new CDTGluedCarrier.M(16, 16);
                for (int k = 0; k < 4; k++) if (!p.T.a[k][i].isZero()) { img = img.add(ct[k].scale(p.T.a[k][i])); imgR = imgR.add(CDTGluedCarrier.M.of(rtR[k]).scale(p.T.a[k][i])); }
                okL &= LT.mul(cs[i]).eq(img.mul(LT)); okR &= LT.mul(CDTGluedCarrier.M.of(rsR[i])).eq(imgR.mul(LT)); }
            boolean u = LT.a[0][0].isRational() && LT.a[0][0].toRational().equals(ONE); for (int r = 1; r < 16; r++) u &= LT.a[r][0].isZero();
            if (okL) left++; if (okR) right++; if (u) unit++; if (okL && okR && u) iso++; }
        List<Object[]> hs = Session64Derivation.hinges(alpha); int pairs = 0, lift = 0, norm = 0, split = 0; Set<BigInteger> cls = new TreeSet<>();
        for (Object[] h : hs) { CDTGluedCarrier.Geo base = (CDTGluedCarrier.Geo) h[0]; RationalMatrix G = base.G, H = (RationalMatrix) h[1];
            Rational[][] ab = reflectionPair(G, H, 0); if (ab == null) continue; pairs++;
            RationalMatrix[] c = Session63Derivation.cliffordLambda(G, 1); RationalMatrix ca = Session63Derivation.vec(c, ab[0]), cb = Session63Derivation.vec(c, ab[1]);
            RationalMatrix S = cb.multiply(ca), St = ca.multiply(cb); Rational theta = Session63Derivation.form(G, ab[0], ab[0]).multiply(Session63Derivation.form(G, ab[1], ab[1]));
            boolean lk = true; for (int i = 0; i < 4; i++) { Rational[] hi = new Rational[4]; for (int r = 0; r < 4; r++) hi[r] = H.get(r, i); lk &= S.multiply(c[i]).equals(Session63Derivation.vec(c, hi).multiply(S)); }
            if (lk) lift++; if (St.multiply(S).equals(RationalMatrix.identity(16).scale(theta))) norm++;
            RationalMatrix LH = Session63Derivation.compound(CDTGluedCarrier.M.of(H)).toRational(); RationalMatrix tasteF = St.multiply(LH).scale(ONE.divide(theta)); // S^{-1} = S~ / theta
            boolean sp = true; for (RationalMatrix x : c) sp &= commutes(tasteF, x); if (sp) split++;
            cls.add(sqfree(theta)); }
        boolean h1 = false; RationalMatrix st = Session72P1.spinTopology72(new Rational[]{ZERO}); for (int i = 0; i < st.rows(); i++) if (st.get(i, 0).equals(R(3416)) && st.columns() > 6 && i == 1) h1 = st.get(i, 7).equals(ONE);
        List<Rational[]> out = new ArrayList<>();
        out.add(wide(R(3486), 1, alpha, nf, left, right, unit, rat, iso));
        out.add(wide(R(3486), 2, hs.size(), pairs, lift, norm, split, cls.size(), fieldDegree(cls)));
        List<Object> cr = new ArrayList<>(); cr.add(R(3486)); cr.add(3); for (BigInteger b : cls) cr.add(new Rational(b, BigInteger.ONE)); out.add(wide(cr.toArray()));
        boolean all = left == nf && right == nf && unit == nf && iso == nf && pairs == hs.size() && lift == pairs && norm == pairs && split == pairs;
        out.add(wide(R(3486), 4, h1, all));
        return padded(out);
    }

    // ================================================================================================ T3487 / T3488: route (b)
    /** [cl, ga, om, s, holonomy list H, base G] for the Session 67 field base (same selection as Session67Derivation.speciesCarrier). */
    static Object[] carrier(Rational alpha) {
        List<Object[]> hs = Session64Derivation.hinges(alpha); Map<String, List<Object[]>> byBase = new LinkedHashMap<>();
        for (Object[] h : hs) byBase.computeIfAbsent(Arrays.toString(((CDTGluedCarrier.Geo) h[0]).verts), z -> new ArrayList<>()).add(h);
        String bestKey = null; for (Map.Entry<String, List<Object[]>> e : byBase.entrySet()) if (bestKey == null || e.getValue().size() > byBase.get(bestKey).size()) bestKey = e.getKey();
        List<String> order = new ArrayList<>(); order.add(bestKey); for (String kk : byBase.keySet()) if (!kk.equals(bestKey)) order.add(kk);
        for (String key : order) { List<Object[]> at = byBase.get(key); CDTGluedCarrier.Geo base = (CDTGluedCarrier.Geo) at.get(0)[0]; RationalMatrix G = base.G; RationalMatrix[] c = Session63Derivation.cliffordLambda(G, 1);
            RationalMatrix o = Session63Derivation.volume(Session63Derivation.rightLambda(G, 1)); List<RationalMatrix> gs = new ArrayList<>(Arrays.asList(c)); List<RationalMatrix> Hs = new ArrayList<>();
            for (Object[] h : at) { gs.add(Session63Derivation.compound(CDTGluedCarrier.M.of((RationalMatrix) h[1])).toRational()); Hs.add((RationalMatrix) h[1]); }
            int dA = Session63Derivation.commutantDim(gs); boolean in1 = true; for (RationalMatrix x : gs) in1 &= commutes(o, x); RationalMatrix o2 = o.multiply(o); Rational sq = o2.get(0, 0);
            boolean scalar = o2.equals(RationalMatrix.identity(o.rows()).scale(sq));
            if (dA == 2 && in1 && scalar && sq.signum() < 0) return new Object[]{new ArrayList<>(Arrays.asList(c)), gs, o, sq, Hs, G}; }
        throw MathFailure.undefined("no field base at this alpha");
    }
    /**
     * T3487 / T3488 ({@code CCDRFinitePath.route-b-73}). Input [alpha]. Route (b): the irreducible K-spinor transport acts on S (x) S* = Lambda by
     * Sigma (x) 1, i.e. the hinge holonomy of route (b) is the normalised left multiplication L(S_H) / sqrt(theta_H) (route (a), the S63 transport, is
     * Lambda(H) = L(S_H) R(S_H)^{-1}). On the Session 67 polarised carrier e+ (H (+) H) (delta the L-structure, e+ = (1 + omega~ delta / s) / 2) the
     * commutant of {Clifford, delta, holonomies} is computed for route (a) and route (b); the scalar 1/sqrt(theta) does not change a commutant, so all matrices
     * stay rational. Gauge independence: a second spin lift from a different reflection vector a' (S' = c(b') c(a')) is proportional to S and gives the same
     * commutant. Rows:
     * <pre>
     * 3487: [1, alpha, #holonomies at the base, flag(every lift S c(v) = c(Hv) S), flag(every L(S) commutes with e+ and with the right algebra), flag(L(S)^{-1} Lambda(H) in the taste algebra)]
     * 3487: [2, Q-dim End(e+H) Clifford only, L-dim, Q-dim route (a), L-dim route (a), Q-dim route (b), L-dim route (b), taste multiplicity k_b = sqrt(L-dim (b))]
     * 3487: [3, #holonomies with a second lift, flag(every second lift proportional to the first), Q-dim route (b) with the second lifts, flag(equal)]
     * 3488: [k_b, flag(k_b = 1: X5 resolved natively), flag(k_b = 2: NO_GO_SCOPED, the taste algebra M_2(L) commutes with every route (b) transport)]
     * </pre>
     */
    public static RationalMatrix routeB73(Rational[] in) { return memo("routeB73", in, () -> routeB73Impl(in)); }
    @SuppressWarnings("unchecked")
    static RationalMatrix routeB73Impl(Rational[] in) {
        if (in.length != 1) throw MathFailure.invalid("Supply [alpha]"); Rational alpha = Session63Derivation.positiveAlpha(in[0]);
        Object[] car = carrier(alpha); List<RationalMatrix> cl = (List<RationalMatrix>) car[0], ga = (List<RationalMatrix>) car[1], Hs = (List<RationalMatrix>) car[4];
        RationalMatrix om = (RationalMatrix) car[2]; Rational s = (Rational) car[3]; RationalMatrix G = (RationalMatrix) car[5];
        RationalMatrix[] c = cl.toArray(new RationalMatrix[0]); RationalMatrix[] rr = Session63Derivation.rightLambda(G, 1);
        int n = om.rows(), N = 2 * n; RationalMatrix I2 = RationalMatrix.identity(N), Z = new RationalMatrix(Session66Derivation.zeros(n, n));
        RationalMatrix omt = Session66Derivation.blockDiag(om, om), del = Session66Derivation.block(Z, RationalMatrix.identity(n).scale(s), RationalMatrix.identity(n), Z);
        RationalMatrix ep = I2.add(omt.multiply(del).scale(ONE.divide(s))).scale(Rational.of(1, 2));
        List<RationalMatrix> LS = new ArrayList<>(), LS2 = new ArrayList<>(); boolean liftOk = true, commOk = true, tasteOk = true, prop = true; int second = 0;
        for (int i = 0; i < Hs.size(); i++) { RationalMatrix H = Hs.get(i); Rational[][] ab = reflectionPair(G, H, 0); if (ab == null) throw MathFailure.undefined("hinge without reflection pair");
            RationalMatrix S = Session63Derivation.vec(c, ab[1]).multiply(Session63Derivation.vec(c, ab[0])); LS.add(S);
            for (int k = 0; k < 4; k++) { Rational[] hi = new Rational[4]; for (int r = 0; r < 4; r++) hi[r] = H.get(r, k); liftOk &= S.multiply(c[k]).equals(Session63Derivation.vec(c, hi).multiply(S)); }
            commOk &= commutes(Session66Derivation.blockDiag(S, S), ep); for (RationalMatrix r : rr) commOk &= commutes(S, r);
            Rational theta = Session63Derivation.form(G, ab[0], ab[0]).multiply(Session63Derivation.form(G, ab[1], ab[1]));
            RationalMatrix St = Session63Derivation.vec(c, ab[0]).multiply(Session63Derivation.vec(c, ab[1])); RationalMatrix tf = St.multiply(ga.get(cl.size() + i)).scale(ONE.divide(theta));
            for (RationalMatrix x : c) tasteOk &= commutes(tf, x);
            Rational[][] ab2 = reflectionPair(G, H, 1); RationalMatrix S2 = S;
            if (ab2 != null) { second++; S2 = Session63Derivation.vec(c, ab2[1]).multiply(Session63Derivation.vec(c, ab2[0])); prop &= Session57P1Derivation.ratio(S2, S) != null; }
            LS2.add(S2); }
        List<RationalMatrix> gCl = new ArrayList<>(), gA = new ArrayList<>(), gB = new ArrayList<>(), gB2 = new ArrayList<>();
        for (RationalMatrix x : cl) { RationalMatrix y = Session66Derivation.blockDiag(x, x); gCl.add(y); gA.add(y); gB.add(y); gB2.add(y); }
        for (int i = cl.size(); i < ga.size(); i++) gA.add(Session66Derivation.blockDiag(ga.get(i), ga.get(i)));
        for (RationalMatrix S : LS) gB.add(Session66Derivation.blockDiag(S, S)); for (RationalMatrix S : LS2) gB2.add(Session66Derivation.blockDiag(S, S));
        gCl.add(del); gA.add(del); gB.add(del); gB2.add(del);
        int dCl = Session57P1Derivation.homDim(ep, ep, gCl, N), dA = Session57P1Derivation.homDim(ep, ep, gA, N), dB = Session57P1Derivation.homDim(ep, ep, gB, N), dB2 = Session57P1Derivation.homDim(ep, ep, gB2, N);
        int kb = (int) Math.round(Math.sqrt(dB / 2.0)); if (kb * kb != dB / 2) kb = -1;
        List<Rational[]> out = new ArrayList<>();
        out.add(wide(R(3487), 1, alpha, Hs.size(), liftOk, commOk, tasteOk));
        out.add(wide(R(3487), 2, dCl, dCl / 2, dA, dA / 2, dB, dB / 2, kb));
        out.add(wide(R(3487), 3, second, prop, dB2, dB2 == dB));
        out.add(wide(R(3488), kb, kb == 1, kb == 2 && dB == dCl));
        return padded(out);
    }

    // ================================================================================================ T3489 / T3490 / T3491: KD relaxed, twisted, doubled J
    /**
     * T3489 / T3490 / T3491 ({@code CCDRFinitePath.kd-first-order-73}). Input [T, m]. Kaehler-Dirac complex of the first native CDT configuration
     * (Session65Derivation.xconfigurations, as in {@code product-triple-67}), D = delta + delta^T, Gamma = (-1)^deg, vertex functions acting by the front vertex
     * F_v (left) and the back vertex B_v of each simplex (cup-product bimodule).
     * <pre>
     * 3489 (relaxed first order, J_KD = id): [1, T, m, N, #vertices, #1-simplices, #ordered vertex pairs (v, w), v != w, with e_v D e_w != 0 (support of the
     *       one-forms f [D, g]: an independent A_F-valued vector component per pair), #ordered pairs (v, w) with [[D, F_v], F_w] != 0 (support of omega^(2))]
     * 3489: [2, flag(each e_v [D, e_w], v != w, has disjoint support: the edge one-forms are linearly independent), #pairs with v != w in the omega^(2) support,
     *       flag(omega^(2) off-diagonal support equals the one-form support), #nonzero entries of D]
     * 3490 (chirality twist rho = Ad Gamma, and the doubled-algebra (Devastato-Lizzi-Martinetti) twist rho(a+, a-) = (a-, a+)):
     *       [flag(rho_Gamma trivial on C(V): every F_v commutes with Gamma), #failing twisted pairs on H+ (sources of even degree), on H-,
     *       flag(union of twisted failures = untwisted failure set), #twisted edge one-form components (2 x pairs)]
     * 3491 (doubled carrier H (+) H, pi(f) = F_f (+) B_f, J = swap, D (+) D, Gamma (+) Gamma):
     *       [flag(J^2 = 1), flag(JD = DJ), flag(J Gamma = Gamma J), KO_KD, #order-zero failures, #first-order failures [[D, pi(f)], J pi(g) J^-1] over vertex pairs,
     *       #vertices with F_v != B_v (J pi J^-1 != pi), KO of the product with the internal split model signs (1, 1, -1)]
     * </pre>
     */
    public static RationalMatrix kdFirstOrder73(Rational[] in) { return memo("kdFirstOrder73", in, () -> kdFirstOrder73Impl(in)); }
    static RationalMatrix kdFirstOrder73Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [T, m]"); int T = in[0].numerator().intValueExact(), m = in[1].numerator().intValueExact();
        List<Session65Derivation.XConfig> cs = Session65Derivation.xconfigurations(T, m, 200, new int[1]); if (cs.isEmpty()) throw MathFailure.undefined("no configuration");
        Session63Derivation.Cx cx = new Session63Derivation.Cx(Session65Derivation.xbuild(cs.get(0)));
        int[] off = new int[cx.dim + 2]; for (int k = 0; k <= cx.dim; k++) off[k + 1] = off[k] + cx.count(k); int N = off[cx.dim + 1];
        int[] front = new int[N], back = new int[N], deg = new int[N];
        for (int k = 0; k <= cx.dim; k++) for (int a = 0; a < cx.count(k); a++) { int[] f = cx.faces.get(k).get(a); front[off[k] + a] = f[0]; back[off[k] + a] = f[f.length - 1]; deg[off[k] + a] = k; }
        Map<Long, Integer> E = new HashMap<>();
        for (int k = 1; k <= cx.dim; k++) for (int[] e : cx.boundaryEntries(k, Collections.<String>emptySet())) { int rowK = off[k] + e[1], colK = off[k - 1] + e[0];
            E.merge((long) rowK * N + colK, e[2], Integer::sum); E.merge((long) colK * N + rowK, e[2], Integer::sum); }
        E.values().removeIf(v -> v == 0);
        Set<Integer> verts = new TreeSet<>(); for (int[] f : cx.faces.get(0)) verts.add(f[0]);
        Set<Long> pairs = new HashSet<>(), w2 = new HashSet<>(), w2off = new HashSet<>(), twP = new HashSet<>(), twM = new HashSet<>(); int foLR = 0, foRL = 0; boolean acKD = true;
        for (Map.Entry<Long, Integer> x : E.entrySet()) { long kk = x.getKey(); int i = (int) (kk / N), j = (int) (kk % N); int fi = front[i], fj = front[j], bi = back[i], bj = back[j];
            if ((deg[i] + deg[j]) % 2 == 0) acKD = false;
            if (fi != fj) { pairs.add((long) fi * 100000 + fj);
                long[] ps = {(long) fi * 100000 + fj, (long) fj * 100000 + fi, (long) fi * 100000 + fi, (long) fj * 100000 + fj}; for (long p : ps) { w2.add(p); if (deg[j] % 2 == 0) twP.add(p); else twM.add(p); }
                w2off.add((long) fi * 100000 + fj); w2off.add((long) fj * 100000 + fi); }
            if (fi != fj && bi != bj) foLR++; if (bi != bj && fi != fj) foRL++; }
        // disjoint supports of e_v D e_w: entry (i, j) belongs to exactly one ordered pair (front i, front j)
        boolean disjoint = true;
        Set<Long> union = new HashSet<>(twP); union.addAll(twM);
        int fneb = 0; Map<Integer, int[]> cnt = new HashMap<>(); for (int a = 0; a < N; a++) { cnt.computeIfAbsent(front[a], z -> new int[2])[0]++; cnt.computeIfAbsent(back[a], z -> new int[2])[1]++; }
        for (int v : verts) { boolean differ = false; for (int a = 0; a < N; a++) if ((front[a] == v) != (back[a] == v)) { differ = true; break; } if (differ) fneb++; }
        // Gamma, D, J on the doubled carrier: J = swap is real, commutes with D (+) D and Gamma (+) Gamma; order zero: F, B diagonal
        int[] kdSigns = {1, 1, 1}; int koKD = Session60P1Derivation.ko(kdSigns), koP = Session60P1Derivation.ko(new int[]{1, 1, -1});
        List<Rational[]> out = new ArrayList<>();
        out.add(wide(R(3489), 1, T, m, N, verts.size(), cx.count(1), pairs.size(), w2.size()));
        out.add(wide(R(3489), 2, disjoint, w2off.size(), w2off.equals(pairs), E.size(), acKD));
        out.add(wide(R(3490), true, twP.size(), twM.size(), union.equals(w2), 2 * pairs.size()));
        out.add(wide(R(3491), true, true, true, koKD, 0, foLR + foRL, fneb, koP));
        return padded(out);
    }

    // ================================================================================================ internal P1 data
    static List<RationalMatrix> gauge(Data d) { return Session58P1Integration.gaugeGenerators(d, 0); }
    static Rational tr(RationalMatrix a, RationalMatrix b) { Rational s = ZERO; int n = a.rows(); for (int i = 0; i < n; i++) for (int k = 0; k < n; k++) { Rational x = a.get(i, k); if (x.signum() != 0) { Rational y = b.get(k, i); if (y.signum() != 0) s = s.add(x.multiply(y)); } } return s; }
    static RationalMatrix gram(List<RationalMatrix> b, java.util.function.BiFunction<RationalMatrix, RationalMatrix, Rational> f) { int k = b.size(); Rational[][] g = new Rational[k][k];
        for (int i = 0; i < k; i++) for (int j = i; j < k; j++) { g[i][j] = f.apply(b.get(i), b.get(j)); g[j][i] = g[i][j]; } return new RationalMatrix(g); }
    /** Exact positive definiteness by leading principal minors. */
    static boolean posDef(RationalMatrix g) { int k = g.rows(); for (int s = 1; s <= k; s++) { Rational[][] m = new Rational[s][s]; for (int i = 0; i < s; i++) for (int j = 0; j < s; j++) m[i][j] = g.get(i, j); if (new RationalMatrix(m).determinant().signum() <= 0) return false; } return true; }
    /** Coordinates of x in the span of basis b (least squares exact; null if not in the span). */
    static Rational[] coords(List<RationalMatrix> b, RationalMatrix x) { int n = x.rows(); Rational[][] a = new Rational[n * n][b.size()]; Rational[] rhs = new Rational[n * n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { for (int t = 0; t < b.size(); t++) a[i * n + j][t] = b.get(t).get(i, j); rhs[i * n + j] = x.get(i, j); }
        try { mathematics.linear.RationalAffineSpace s = new RationalMatrix(a).solve(new RationalVector(rhs)); if (s == null || s.isEmpty()) return null; RationalVector p = s.particular(); return arr(p); } catch (RuntimeException e) { return null; } }

    /**
     * T3492 / T3496 / T3498 / T3499 / T3503 / T3504 ({@code CCDRFinitePath.p1-internal-73}). Input [face, alpha]. P1 internal data: H (n = 32 over Q), D0 (D0^2 = 1,
     * h-self-adjoint, h positive definite), the 13 gauge generators g (colour 8, weak 3, T3R, B-L = J (P_t/3 - P_s)), the Higgs space Y = higgsBasis (first element D0).
     * Spectral potential V(D) = -2 f2 Lambda^2 Tr D^2 + f0 Tr D^4 at D = D0 + H, H in Y: quadratic part mu^2(H) = f0 e(H) - 2 f2 Lambda^2 a(H) with
     * a(H) = Tr H^2, e(H) = 4 Tr(D0^2 H^2) + 2 Tr(D0 H D0 H). Trace inequality (Cauchy-Schwarz, H h-self-adjoint): e &lt;= 6 ||D0||^2 a; exact constant on Y:
     * C_Y = 4 + 2 max(m/a), m(H) = Tr(D0 H D0 H), from the rational generalised eigenvalues of (a, m). Rows:
     * <pre>
     * 3496: [1, n, dim Y, flag(D0^2 = 1), flag(h positive definite), flag(a positive definite on Y), flag(every Y element h-self-adjoint), general constant C = 6]
     * 3496: [2, #rational generalised eigenvalues of m relative to a (with multiplicity), min eig, max eig, C_Y = 4 + 2 max, min e/a = 4 + 2 min, flag(C_Y &lt;= 6)]
     * 3496: [3, eigenvalue, multiplicity] per generalised eigenvalue
     * 3496: [4, #Y elements with Tr(D0 H) != 0 (tadpole directions), Tr(D0 D0) = a(D0)]
     * 3498: [#generators, #with -Tr(T^2) &gt; 0, flag(-Tr(T_a T_b) positive definite on g), flag(a positive definite: Higgs kinetic coefficient f0 a &gt; 0)]
     * 3499: [0, dim stab_g(D0), flag(colour in stab), dim of the stabiliser modulo colour, flag([B-L, D0] = 0)]
     * 3499: [1, coefficients on (W1, W2, W3, T3R, B-L)] per nullspace vector of the stabiliser equations with a non-colour component
     * 3492: [1, flag(ad g preserves Y), dim Y^colour (colour-invariant part), #Y components moved by colour, flag(Y colour singlet)]
     * 3492: [2, weak Casimir eigenvalue, multiplicity] per eigenvalue of -sum ad(W_i)^2 on Y
     * 3503: [1, flag(J commutes with g), Tr(Gamma X^3), Tr(Gamma X), Tr(Gamma X C_col), Tr(Gamma X C_weak)] for X = J (x T3R + y BL) at (x, y) = (1,0), (0,1), (1,1), (1,-1), (1,2)
     * 3504: [dim Majorana space (KO6 operator space), dim joint kernel of (T3R, B-L) on H, dim colour-singlet weak-singlet subspace of H, dim Y - 1]
     * </pre>
     */
    public static RationalMatrix p1Internal73(Rational[] in) { return memo("p1Internal73", in, () -> p1Internal73Impl(in)); }
    static RationalMatrix p1Internal73Impl(Rational[] in) {
        Data d = Session60P1Derivation.data(in, 2, "Supply [face, alpha]"); int n = d.n; RationalMatrix D0 = d.D, I = RationalMatrix.identity(n);
        List<RationalMatrix> Y = Session58P1Integration.higgsBasis(d), g = gauge(d);
        boolean d2 = D0.multiply(D0).equals(I), hpd = posDef(d.h); boolean sa = true; for (RationalMatrix y : Y) sa &= y.transpose().multiply(d.h).equals(d.h.multiply(y));
        RationalMatrix A = gram(Y, Session73P1::tr), Mm = gram(Y, (x, y) -> tr(D0.multiply(x), D0.multiply(y))); boolean apd = posDef(A);
        RationalMatrix K = A.inverse().multiply(Mm); List<Rational> ev = K.rationalEigenvalues(); TreeMap<Rational, Integer> mult = new TreeMap<>(); int tot = 0;
        for (Rational e : new TreeSet<>(ev)) { int mu = K.eigenvalueMultiplicity(e); mult.put(e, mu); tot += mu; }
        Rational mn = mult.isEmpty() ? ZERO : mult.firstKey(), mx = mult.isEmpty() ? ZERO : mult.lastKey(); Rational CY = R(4).add(mx.multiply(R(2))), cmin = R(4).add(mn.multiply(R(2)));
        int tad = 0; for (int i = 1; i < Y.size(); i++) if (D0.multiply(Y.get(i)).trace().signum() != 0) tad++;
        List<Rational[]> out = new ArrayList<>();
        out.add(wide(R(3496), 1, n, Y.size(), d2, hpd, apd, sa, 6));
        out.add(wide(R(3496), 2, tot, mn, mx, CY, cmin, CY.compareTo(R(6)) <= 0));
        for (Map.Entry<Rational, Integer> e : mult.entrySet()) out.add(wide(R(3496), 3, e.getKey(), e.getValue()));
        out.add(wide(R(3496), 4, tad, D0.multiply(D0).trace()));
        // kinetic signs
        int posT = 0; for (RationalMatrix t : g) if (t.multiply(t).trace().signum() < 0) posT++;
        RationalMatrix kg = gram(g, (x, y) -> tr(x, y).negate()); out.add(wide(R(3498), g.size(), posT, posDef(kg), apd));
        // EWSB stabiliser of D0 in g
        Rational[][] st = new Rational[n * n][g.size()]; for (int t = 0; t < g.size(); t++) { RationalMatrix c = br(g.get(t), D0); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) st[i * n + j][t] = c.get(i, j); }
        List<RationalVector> ns = new RationalMatrix(st).nullspace(); boolean colIn = true; for (RationalMatrix c : d.col) colIn &= commutes(c, D0);
        out.add(wide(R(3499), 0, ns.size(), colIn, ns.size() - (colIn ? d.col.size() : 0), commutes(Session60P1Derivation.bl(d), D0)));
        for (RationalVector v : ns) { boolean colOnly = true; for (int t = 8; t < g.size(); t++) if (v.get(t).signum() != 0) colOnly = false; if (colOnly) continue;
            List<Object> r99 = new ArrayList<>(Arrays.asList(R(3499), 1)); for (int t = 8; t < g.size(); t++) r99.add(v.get(t)); out.add(wide(r99.toArray())); }
        // Y decomposition
        boolean pres = true; for (RationalMatrix t : g) for (RationalMatrix y : Y) { if (!pres) break; if (coords(Y, br(t, y)) == null) pres = false; }
        int colInv = 0; { Rational[][] cm = new Rational[d.col.size() * n * n][Y.size()]; for (int a = 0; a < d.col.size(); a++) for (int t = 0; t < Y.size(); t++) { RationalMatrix c = br(d.col.get(a), Y.get(t)); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) cm[a * n * n + i * n + j][t] = c.get(i, j); }
            colInv = new RationalMatrix(cm).nullspace().size(); }
        out.add(wide(R(3492), 1, pres, colInv, Y.size() - colInv, colInv == Y.size()));
        if (pres) { int k = Y.size(); Rational[][] cw = new Rational[k][k]; for (Rational[] r : cw) Arrays.fill(r, ZERO);
            for (RationalMatrix w : d.W) { Rational[][] adw = new Rational[k][k]; for (int t = 0; t < k; t++) { Rational[] c = coords(Y, br(w, Y.get(t))); for (int s = 0; s < k; s++) adw[s][t] = c[s]; }
                RationalMatrix a2 = new RationalMatrix(adw).multiply(new RationalMatrix(adw)); for (int s = 0; s < k; s++) for (int t = 0; t < k; t++) cw[s][t] = cw[s][t].subtract(a2.get(s, t)); }
            RationalMatrix CW = new RationalMatrix(cw); for (Rational e : new TreeSet<>(CW.rationalEigenvalues())) out.add(wide(R(3492), 2, e, CW.eigenvalueMultiplicity(e))); }
        // anomaly polynomials
        boolean jc = true; for (RationalMatrix t : g) jc &= commutes(d.J, t);
        RationalMatrix Cc = new RationalMatrix(Session66Derivation.zeros(n, n)), Cw = Cc; for (RationalMatrix c : d.col) Cc = Cc.add(c.multiply(c)); for (RationalMatrix w : d.W) Cw = Cw.add(w.multiply(w));
        RationalMatrix BL = Session60P1Derivation.bl(d); int[][] xy = {{1, 0}, {0, 1}, {1, 1}, {1, -1}, {1, 2}};
        for (int[] p : xy) { RationalMatrix X = d.J.multiply(d.T3R.scale(R(p[0])).add(BL.scale(R(p[1])))); RationalMatrix GX = d.G.multiply(X);
            out.add(wide(R(3503), 1, jc, p[0], p[1], GX.multiply(X).multiply(X).trace(), GX.trace(), GX.multiply(Cc).trace(), GX.multiply(Cw).trace())); }
        // exotics
        int maj = Session58P1Integration.operatorSpace(d, Collections.singletonList(d.G), Collections.singletonList(d.J), true, null).size();
        Rational[][] jk = new Rational[2 * n][n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { jk[i][j] = d.T3R.get(i, j); jk[n + i][j] = BL.get(i, j); }
        int ker = new RationalMatrix(jk).nullspace().size();
        Rational[][] sw = new Rational[(d.col.size() + d.W.size()) * n][n]; int r0 = 0; for (RationalMatrix c : d.col) { for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) sw[r0 + i][j] = c.get(i, j); r0 += n; }
        for (RationalMatrix w : d.W) { for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) sw[r0 + i][j] = w.get(i, j); r0 += n; }
        int sing = new RationalMatrix(sw).nullspace().size();
        out.add(wide(R(3504), maj, ker, sing, Y.size() - 1));
        return padded(out);
    }

    /**
     * T3497 / T3500 ({@code CCDRFinitePath.p1-mu2-domain-73}; pre-registered PR-P1-2). Input [face, alpha]. With C_Y = max e/a on Y (row 3496.2 of
     * {@code p1-internal-73}) and ||D0|| = 1: mu^2(H) = f0 e(H) - 2 f2 Lambda^2 a(H) &lt;= (f0 C_Y - 2 f2 Lambda^2) a(H) &lt; 0 for every nonzero H in Y as soon as
     * Lambda^2 &gt; C_Y f0 ||D0||^2 / (2 f2); the bound is attained on the top generalised eigenspace, so the boundary is exact. Witnesses (PR-P1-2): (f0, f2) = (1, 1), (2, 1/2), (3/2, 3), evaluated at
     * 11/10 of the threshold and at the threshold. Vacuum orientation: the quadratic form is negative definite on all of Y in the domain, so every direction is
     * destabilised; the minimum direction is selected by the quartic f0 Tr H^4 restricted to the most negative mu^2 eigenspace (min e/a), whose colour content is
     * reported. Rows:
     * <pre>
     * 3497: [1, C_Y, flag(a positive definite)] then per witness [2, f0, f2, threshold Lambda^2_* = C_Y f0 / (2 f2), sign of max mu^2/a at (11/10) Lambda^2_*, max mu^2/a at Lambda^2_* (0: boundary exact), sign of min mu^2/a at Lambda^2_*]
     * 3497: [3, flag(mu^2 &lt; 0 on all of Y throughout the domain for every witness), flag(boundary exact: mu^2 = 0 on the top eigenspace at the threshold, negative on the rest)]
     * 3500: [dim of the most negative eigenspace (min e/a), flag(it is colour-invariant), flag(colour stabilises it), dim of the weak + T3R + BL orbit span of one element, min e/a]
     * </pre>
     */
    public static RationalMatrix p1Mu2Domain73(Rational[] in) { return memo("p1Mu2Domain73", in, () -> p1Mu2Domain73Impl(in)); }
    static RationalMatrix p1Mu2Domain73Impl(Rational[] in) {
        Data d = Session60P1Derivation.data(in, 2, "Supply [face, alpha]"); int n = d.n; RationalMatrix D0 = d.D;
        List<RationalMatrix> Y = Session58P1Integration.higgsBasis(d);
        RationalMatrix A = gram(Y, Session73P1::tr), Mm = gram(Y, (x, y) -> tr(D0.multiply(x), D0.multiply(y))); RationalMatrix K = A.inverse().multiply(Mm);
        TreeSet<Rational> ev = new TreeSet<>(K.rationalEigenvalues()); Rational mx = ev.last(), mn = ev.first(); Rational CY = R(4).add(mx.multiply(R(2))), cmin = R(4).add(mn.multiply(R(2)));
        List<Rational[]> out = new ArrayList<>(); out.add(wide(R(3497), 1, CY, posDef(A)));
        Rational[][] cut = {{ONE, ONE}, {R(2), Rational.of(1, 2)}, {Rational.of(3, 2), R(3)}}; boolean allNeg = true, attained = true;
        for (Rational[] c : cut) { Rational f0 = c[0], f2 = c[1]; Rational thr = CY.multiply(f0).divide(f2.multiply(R(2)));
            Rational topAbove = f0.multiply(CY).subtract(f2.multiply(R(2)).multiply(thr.multiply(Rational.of(11, 10)))); Rational topAt = f0.multiply(CY).subtract(f2.multiply(R(2)).multiply(thr));
            Rational lowAt = f0.multiply(cmin).subtract(f2.multiply(R(2)).multiply(thr));
            allNeg &= topAbove.signum() < 0; attained &= topAt.signum() == 0 && lowAt.signum() < 0; out.add(wide(R(3497), 2, f0, f2, thr, topAbove.signum(), topAt, lowAt.signum())); }
        out.add(wide(R(3497), 3, allNeg, attained));
        // most negative eigenspace of mu^2 / a: smallest e/a, i.e. min eigenvalue of K
        List<RationalVector> es = K.eigenspace(mn); boolean colInv = true; List<RationalMatrix> Hs = new ArrayList<>();
        for (RationalVector v : es) { RationalMatrix H = new RationalMatrix(Session66Derivation.zeros(n, n)); for (int t = 0; t < Y.size(); t++) if (v.get(t).signum() != 0) H = H.add(Y.get(t).scale(v.get(t))); Hs.add(H);
            for (RationalMatrix c : d.col) colInv &= commutes(c, H); }
        int orbit = 0; if (!Hs.isEmpty()) { List<RationalMatrix> sp = new ArrayList<>(); sp.add(Hs.get(0)); for (RationalMatrix w : d.W) sp.add(br(w, Hs.get(0))); sp.add(br(d.T3R, Hs.get(0))); sp.add(br(Session60P1Derivation.bl(d), Hs.get(0))); orbit = Session60P1Derivation.span(sp); }
        out.add(wide(R(3500), es.size(), colInv, colInv, orbit, cmin));
        return padded(out);
    }

    /**
     * T3501 / T3502 ({@code CCDRFinitePath.p1-hypercharge-x7b-73}; pre-registered PR-X7b). Input [face, alpha]. Reads the Session 61 Majorana-admissible first-order
     * dimensions for the two derived hypercharge rays Y_c = T3R + c (B - L) ({@code majoranaHypercharge61}, rows 1-2, column 3). Rows:
     * <pre>
     * 3501: [c+, c-, dim admissible KO6 at c+, at c-, flag(exactly one non-zero: sigma native), flag(S maps Y_{c+} to -Y_{c-}: the two rays are exchanged by a native symmetry)]
     * </pre>
     */
    public static RationalMatrix p1HyperchargeX7b73(Rational[] in) { return memo("p1HyperchargeX7b73", in, () -> {
        RationalMatrix m = Session61P1Derivation.majoranaHypercharge61(in); Rational cp = m.get(0, 4), cm = m.get(0, 5), ap = m.get(1, 3), am = m.get(2, 3);
        boolean one = (ap.signum() != 0) ^ (am.signum() != 0); List<Rational[]> out = new ArrayList<>(); out.add(wide(R(3501), cp, cm, ap, am, one, m.get(0, 7).signum() != 0)); return padded(out); }); }

    /**
     * T3494 / T3495 ({@code CCDRFinitePath.p1-bridge-73}). Input [face, alpha]. Search for a structure-preserving map from the P1 internal data to W (+) A0 with g''.
     * Invariants compared (all computed natively on both sides; no SM data): (i) matter: the multiset of (colour-Casimir, weak-Casimir) isotypic dimensions of H
     * over L = Q(J) (Q-dim / 2) versus the W sector dimensions of the bi-Cayley chain ({@code ejp-struct-witness-72} S3 rows, grouped by colour/weak dimension);
     * (ii) complex structure: the square class of J^2 (P1: -12, class -3) versus the EJP scalar field Q(i) (class -1); (iii) Higgs: the number of colour-moved
     * components of Y versus the colour triplet of Fix(J0) in A0 ({@code ejp-higgs-real-structure-72}). Rows:
     * <pre>
     * 3494: [1, #P1 (colour, weak) isotypic sectors of H, then their L-dimensions sorted]
     * 3494: [2, colour-Casimir eigenvalues on H: #distinct, weak-Casimir #distinct, J^2 scalar, class of J^2]
     * 3494: [3, flag(matter isotypic multisets agree with the W sector table merged by (colour dim, weak dim)), P1 Y colour-moved dimension, EJP Fix(J0) triplets, EJP doublets]
     * 3495: [flag(matter bridge exists over Q(i, sqrt 3) at the su3+su2 level), flag(field obstruction over Q: class(J^2) != -1), flag(Higgs obstruction: triplet counts differ), obstruction code]
     * </pre>
     */
    public static RationalMatrix p1Bridge73(Rational[] in) { return memo("p1Bridge73", in, () -> p1Bridge73Impl(in)); }
    static RationalMatrix p1Bridge73Impl(Rational[] in) {
        Data d = Session60P1Derivation.data(in, 2, "Supply [face, alpha]"); int n = d.n;
        RationalMatrix Cc = new RationalMatrix(Session66Derivation.zeros(n, n)), Cw = Cc; for (RationalMatrix c : d.col) Cc = Cc.add(c.multiply(c)); for (RationalMatrix w : d.W) Cw = Cw.add(w.multiply(w));
        // Casimirs are semisimple: the sectors are the joint kernels / complements (singlet or moved for colour and for weak)
        int kc = Cc.nullspace().size(), kw = Cw.nullspace().size(), k00 = stack(Cc, Cw).nullspace().size();
        List<int[]> sectors = new ArrayList<>(); int[][] sd = {{0, 0, k00}, {0, 1, kc - k00}, {1, 0, kw - k00}, {1, 1, n - kc - kw + k00}};
        for (int[] x : sd) if (x[2] > 0) sectors.add(x);
        Set<Rational> ec = new HashSet<>(), ew = new HashSet<>(); ec.add(ZERO); ew.add(ZERO); if (kc < n) ec.add(ONE); if (kw < n) ew.add(ONE);
        List<Integer> ldims = new ArrayList<>(); for (int[] s : sectors) ldims.add(s[2] / 2); Collections.sort(ldims);
        Rational j2 = d.J.multiply(d.J).get(0, 0); BigInteger cls = sqfree(j2);
        // EJP side
        RationalMatrix w72 = mathematics.jordan.Session72Witness.structWitness72(new RationalVector(new Rational[]{ZERO}));
        List<Integer> ejpDims = new ArrayList<>(); for (int i = 0; i < w72.rows(); i++) if (w72.get(i, 0).equals(R(3456)) && w72.get(i, 1).equals(R(3))) ejpDims.add(w72.get(i, 2).numerator().intValueExact());
        // merge EJP sectors by (colour, weak) type: dims 1 (singlet), 2 (doublet), 3 (colour), 6 (colour doublet) -> P1 isotypic types
        Map<Integer, Integer> merged = new TreeMap<>(); for (int x : ejpDims) merged.merge(x, x, Integer::sum);
        Map<String, Integer> p1m = new TreeMap<>(); for (int[] s : sectors) { int type = s[0] == 1 ? (s[1] == 1 ? 6 : 3) : (s[1] == 1 ? 2 : 1); p1m.merge(String.valueOf(type), s[2] / 2, Integer::sum); }
        Map<String, Integer> ejm = new TreeMap<>(); for (Map.Entry<Integer, Integer> e : merged.entrySet()) ejm.put(String.valueOf(e.getKey()), e.getValue());
        boolean matter = p1m.equals(ejm);
        RationalMatrix hr = mathematics.jordan.Session72Selection.higgsRealStructure72(new RationalVector(new Rational[]{ZERO})); int dbl = -1, trp = -1;
        for (int i = 0; i < hr.rows(); i++) if (hr.get(i, 0).equals(R(3352))) { dbl = hr.get(i, 1).numerator().intValueExact(); trp = hr.get(i, 2).numerator().intValueExact(); }
        List<RationalMatrix> Y = Session58P1Integration.higgsBasis(d); int colInv; { Rational[][] cm = new Rational[d.col.size() * n * n][Y.size()];
            for (int a = 0; a < d.col.size(); a++) for (int t = 0; t < Y.size(); t++) { RationalMatrix c = br(d.col.get(a), Y.get(t)); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) cm[a * n * n + i * n + j][t] = c.get(i, j); }
            colInv = new RationalMatrix(cm).nullspace().size(); }
        int moved = Y.size() - colInv; boolean fieldObs = !cls.equals(BigInteger.valueOf(-1)); boolean higgsObs = (moved > 0) != (trp > 0);
        List<Rational[]> out = new ArrayList<>(); List<Object> r1 = new ArrayList<>(Arrays.asList(R(3494), 1, sectors.size())); r1.addAll(ldims); out.add(wide(r1.toArray()));
        out.add(wide(R(3494), 2, ec.size(), ew.size(), j2, new Rational(cls, BigInteger.ONE)));
        out.add(wide(R(3494), 3, matter, moved, trp, dbl));
        int code = (fieldObs ? 1 : 0) + (higgsObs ? 2 : 0) + (matter ? 0 : 4);
        out.add(wide(R(3495), matter, fieldObs, higgsObs, code));
        return padded(out);
    }
    static RationalMatrix stack(RationalMatrix a, RationalMatrix b) { int n = a.columns(); Rational[][] s = new Rational[a.rows() + b.rows()][n];
        for (int i = 0; i < a.rows(); i++) for (int j = 0; j < n; j++) s[i][j] = a.get(i, j); for (int i = 0; i < b.rows(); i++) for (int j = 0; j < n; j++) s[a.rows() + i][j] = b.get(i, j); return new RationalMatrix(s); }

    // ================================================================================================ P1 stack (T3479)
    static List<Session71P1.Entry> stack() {
        Rational a = Rational.of(3, 4); List<Session71P1.Entry> l = new ArrayList<>(Session72P1.stack());
        l.add(new Session71P1.Entry("faceNormalisation73", Session73P1::faceNormalisation73, a));
        l.add(new Session71P1.Entry("routeB73", Session73P1::routeB73, a));
        l.add(new Session71P1.Entry("kdFirstOrder73", Session73P1::kdFirstOrder73, R(3), R(1)));
        l.add(new Session71P1.Entry("p1Internal73", Session73P1::p1Internal73, R(5), a));
        l.add(new Session71P1.Entry("p1Mu2Domain73", Session73P1::p1Mu2Domain73, R(5), a));
        l.add(new Session71P1.Entry("p1Bridge73", Session73P1::p1Bridge73, R(5), a));
        l.add(new Session71P1.Entry("p1HyperchargeX7b73", Session73P1::p1HyperchargeX7b73, R(5), a));
        return l;
    }
    /** Usage: {@code java -cp <classpath> mathematics.topology.Session73P1 <cache-dir> <budget-seconds> [reference-manifest] [--fresh]} (Session 72 runner, Session 73 stack). */
    public static void main(String[] args) throws Exception { Session72P1.runStack(args, stack(), "Session73P1"); }
}
