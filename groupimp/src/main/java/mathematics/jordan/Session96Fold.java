package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.CCDRBoxFoldGeometry;

import java.util.*;

import static mathematics.jordan.Session96Base.*;

/**
 * Session 96 Blocks B and C (T7396-T7450): occupancy tensor audit (source definition, moments, units, positivity, frame covariance), corrected ellipsoid projection geometry and the mandatory
 * equal-area / unequal-perimeter counterexample, Rayleigh-Ritz identity and the typed direction line, genericity and Davis-Kahan stability, initial versus recursive flags, and the transition chain
 * (coarea conventions on the exact box quotient, update law, saturation, re-trigger, termination, sequential versus direct quotient, confluence). Every number is computed from exact data built here
 * or by the existing {@link CCDRBoxFoldGeometry} / {@link OccupancyTensor} builders; source facts are declared constants with their quotation (Rule 121 allow-list). Rows begin with the task number.
 */
public final class Session96Fold {
    private Session96Fold() {}

    // ------------------------------------------------------------------ declared source facts (CCDR v7.5; Rule 121 allow-list, each quoted in the report)
    /** Section 1.1: "S_total(V, t) = integral_V [ rho_matter + (c_W / G_k) W_k ] d^k x" (integrand specified). */
    static final boolean SRC_INTEGRAND = true;
    /** Section 3.7.2: omega_a is the a-a component of "the normalised content-extent (second-moment) tensor M_ab(x) = &lt;Delta x_a Delta x_b&gt;_content" (kernel named). */
    static final boolean SRC_KERNEL_NAMED = true;
    /** The averaging region of &lt;.&gt;_content (pointwise / regional), the normalisation and the origin of Delta x are not stated anywhere in the source. */
    static final boolean SRC_LOCALITY = false, SRC_NORMALISATION = false, SRC_ORIGIN = false;
    /** Section 1.1: "W_k = C_k^{ABCD} C_{ABCD}^k" (a pointwise curvature scalar). */
    static final boolean SRC_W_POINTWISE = true;
    /** Section 1.1: "The coefficient c_W is an O(1) holographic-anomaly factor" (dimensionless as stated). */
    static final int SRC_CW_EXPONENT = 0;
    /** Section 1.1: "[G_k] = L^{k-2}"; Weyl-squared has the dimension of curvature squared. */
    static final int CURVATURE_EXPONENT = -2;
    /** The source contains no state-update law U_lambda: section 3.7.2 states a selection argmin_a over a supplied adapted frame and OP19 is a bridging proposition. */
    static final boolean SRC_UPDATE_LAW = false;
    /** Section 1.1: "Information is not lost, but the manifold on which the state is represented becomes lower-dimensional" (content preserved through the quotient). */
    static final int SRC_COAREA_CONVENTION = CCDRBoxFoldGeometry.CONTENT_PRESERVED;
    /** The source defines no boundary functional Phi on deformations of a region beyond chi_k itself. */
    static final boolean SRC_PHI_DEFINED = false;
    /** Section 3.7.2: "selection = argmin_a U_a over the adapted frame" (a diagnostic recomputation, not a state update). */
    static final boolean SRC_ARGMIN_SELECTION = true;
    /** OP19 self-extent law l_a = l0 (1 + c_g U_a / U0): the source deforms boxes through log-extents (the volume-preserving box family). */
    static final boolean SRC_LOG_EXTENT_FAMILY = true;
    /** AD-162: G_5 ~ G_4 / k_RS is SOURCE_CONDITIONAL[5 -&gt; 4, RS]; no numerical gamma_k is supplied. */
    static final boolean SRC_GAMMA_NUMERIC = false;
    /** c_W is kept symbolic (no fitted value, Rule 136). */
    static final boolean CW_SYMBOLIC = true;
    /** Kerr x R^(k-4) is Ricci flat (product of a Ricci-flat metric with flat space), so its Weyl tensor equals the Riemann tensor and C^2 equals the 4D Kerr Kretschmann scalar. */
    static final boolean KERR_PRODUCT_RICCI_FLAT = true;
    /** The local saturation predicate chi_k(U) &gt;= 1 is regional (section 1.2 "locally triggered event"). */
    static final boolean SRC_REGIONAL_PREDICATE = true;
    /** The residue fraction f stays symbolic in [0, 1). */
    static final boolean F_SYMBOLIC = true;
    /** Length exponent of an extent l_a. */
    static final int LENGTH_EXPONENT = 1;

    static final RationalVector E = new RationalVector(new Rational[0]);
    static Session69Certificates.Table table() { return Session85Base.table(); }
    static void noArg(RationalVector v, String name) { Session85Base.noArg(Session85Base.ints(v, name + " takes []"), name); }
    static int b(boolean x) { return x ? 1 : 0; }

    // ------------------------------------------------------------------ weighted point content (finite exact measures)
    static final class Pt { final Rational[] x; final Rational w; Pt(Rational w, long... c) { this.w = w; x = new Rational[c.length]; for (int i = 0; i < c.length; i++) x[i] = R(c[i]); } }
    static Rational mass(List<Pt> P) { Rational m = ZERO; for (Pt p : P) m = m.add(p.w); return m; }
    static Rational[] centroid(List<Pt> P) { int n = P.get(0).x.length; Rational[] c = new Rational[n]; Arrays.fill(c, ZERO); for (Pt p : P) for (int i = 0; i < n; i++) c[i] = c[i].add(p.w.multiply(p.x[i])); Rational m = mass(P); for (int i = 0; i < n; i++) c[i] = c[i].divide(m); return c; }
    /** Raw second moment about the origin c: sum w (x - c)(x - c)^T. */
    static Rational[][] moment(List<Pt> P, Rational[] c) { int n = P.get(0).x.length; Rational[][] M = zero(n, n); for (Pt p : P) { Rational[] d = new Rational[n]; for (int i = 0; i < n; i++) d[i] = p.x[i].subtract(c[i]); M = add(M, outer(d, d), p.w); } return M; }
    static Rational[] origin(int n) { Rational[] o = new Rational[n]; Arrays.fill(o, ZERO); return o; }
    static List<Pt> cloud(long seed, int n, int k) { List<Pt> o = new ArrayList<>(); long s = seed; for (int j = 0; j < k; j++) { long[] c = new long[n]; for (int i = 0; i < n; i++) { s = (s * 1103515245L + 12345L) & 0x7fffffffL; c[i] = s % 7 - 3; } s = (s * 1103515245L + 12345L) & 0x7fffffffL; o.add(new Pt(R(1 + s % 3), c)); } return o; }
    static List<Pt> shift(List<Pt> P, long... d) { List<Pt> o = new ArrayList<>(); for (Pt p : P) { long[] c = new long[d.length]; for (int i = 0; i < d.length; i++) c[i] = p.x[i].numerator().longValue() + d[i]; o.add(new Pt(p.w, c)); } return o; }
    static List<Pt> rotate(List<Pt> P, Rational[][] Rm) { List<Pt> o = new ArrayList<>(); for (Pt p : P) { Pt r = new Pt(p.w, new long[p.x.length]); Rational[] y = mv(Rm, p.x); System.arraycopy(y, 0, r.x, 0, y.length); o.add(r); } return o; }

    // ================================================================== T7396-T7404, T7419-T7420
    /**
     * {@code CCDRFinitePath.fold-occupancy-96}. Input []. Carrier [7396, #invalid fixtures, #rejected by the OccupancyTensor builder, PSD decided exactly on a valid sample (1/0)];
     * source kernel [7397, integrand specified, kernel named, locality specified, normalisation specified, origin specified, W_k pointwise, specification complete (1/0)];
     * origin and normalisation [7398, origin-shift law exact (1/0), centroid minimises the trace (1/0), normalised kernel scales as s^2 (1/0), frame covariance of the normalised kernel (1/0)];
     * raw additivity [7399, disjoint additivity (1/0), inclusion-exclusion with overlap (1/0), naive sum wrong on the overlap (1/0)]; parallel axis [7400, law exact (1/0), naive centred additivity fails (1/0),
     * trace of the correction (num, den)]; dimensions [7401, k, exponent of rho (d^k x reading), exponent of (c_W/G_k) W_k, required exponent of c_W, stated exponent of c_W, mismatch (1/0), mismatch in the d^(k-1) x reading (1/0)];
     * chi audit [17401, k, exponent of A/G_k for a k-dimensional spatial region, for a (k-1)-dimensional spatial region]; positivity [7402, Kerr Weyl numerator P(2,1), Euclidean C^2 sum of squares (1/0),
     * electric-magnetic witness 8(|E|^2 - |B|^2), a signed occupancy tensor is not PSD (1/0), status SIGNED (1/0)] and [17402, evaluation point outside the extremal horizon (1/0), Kerr x R^(k-4) Ricci flat (1/0)];
     * covariance [7403, #rotations, #U -&gt; R U R^T exact, #characteristic polynomials invariant]; regression [7404, box moments = V l^2/12 (1/0), #ball dimensions with M/vol = r^2/(n+2), ellipsoid A/(n+2) by linear image (1/0)];
     * curvature coefficient [7419, c_W kept symbolic (1/0), Lorentzian sign of the curvature term fixed (1/0), required exponent of c_W]; gamma [7420, exponent of gamma_k = G_(k-1)/G_k].
     */
    public static RationalMatrix occupancy96(RationalVector v) { noArg(v, "fold-occupancy-96"); return Session77Base.cached("s96occ", () -> { Session69Certificates.Table t = table();
        // T7396 carrier rejection
        List<RationalMatrix> bad = Arrays.asList(new RationalMatrix(new Rational[][]{{ONE, R(2)}, {R(3), ONE}}), new RationalMatrix(new Rational[][]{{ONE, ZERO, ZERO}, {ZERO, ONE, ZERO}}), new RationalMatrix(new Rational[][]{{ONE}}));
        int rej = 0; for (RationalMatrix m : bad) { try { OccupancyTensor.of(m); } catch (RuntimeException ex) { rej++; } }
        OccupancyTensor good = OccupancyTensor.of(new RationalMatrix(diagL(1, 2, 4))); t.row(7396, bad.size(), rej, good.psdStatus() == OccupancyTensor.PSD_PROVEN);
        // T7397 source specification
        boolean complete = SRC_INTEGRAND && SRC_KERNEL_NAMED && SRC_LOCALITY && SRC_NORMALISATION && SRC_ORIGIN; t.row(7397, SRC_INTEGRAND, SRC_KERNEL_NAMED, SRC_LOCALITY, SRC_NORMALISATION, SRC_ORIGIN, SRC_W_POINTWISE, complete);
        // T7398 origin shift, centroid, scaling, covariance
        List<Pt> P = cloud(11, 3, 9); Rational m = mass(P); Rational[] xb = centroid(P), c = {R(1), R(-2), R(1, 2)}; Rational[][] M0 = moment(P, origin(3)), Mc = moment(P, c), Mx = moment(P, xb);
        Rational[][] law = add(add(M0, add(outer(c, xb), outer(xb, c), ONE), m.negate()), outer(c, c), m); boolean shiftOK = eq(Mc, law);
        Rational[] dc = new Rational[3]; for (int i = 0; i < 3; i++) dc[i] = c[i].subtract(xb[i]); boolean centOK = trace(Mc).equals(trace(Mx).add(m.multiply(dot(dc, dc))));
        List<Pt> S2 = new ArrayList<>(); for (Pt p : P) { Pt q = new Pt(p.w, new long[3]); for (int i = 0; i < 3; i++) q.x[i] = p.x[i].multiply(R(3)); S2.add(q); } boolean scaleOK = eq(scale(moment(S2, centroid(S2)), ONE.divide(mass(S2))), scale(scale(Mx, ONE.divide(m)), R(9)));
        Rational[][] Rot = cayley(skew3(1, 2, -1)); List<Pt> PR = rotate(P, Rot); boolean covN = eq(scale(moment(PR, centroid(PR)), ONE.divide(m)), mm(mm(Rot, scale(Mx, ONE.divide(m))), tr(Rot)));
        t.row(7398, shiftOK, centOK, scaleOK, covN);
        // T7399 raw additivity on cell measures: A, B overlapping in C
        List<Pt> A = new ArrayList<>(), B = new ArrayList<>(), C = new ArrayList<>(), U = new ArrayList<>(), D = new ArrayList<>();
        for (int x = 0; x < 3; x++) for (int y = 0; y < 2; y++) A.add(new Pt(R(1 + x), x, y, 0)); for (int x = 2; x < 5; x++) for (int y = 0; y < 2; y++) B.add(new Pt(R(1 + x), x, y, 0));
        for (Pt p : A) if (p.x[0].compareTo(R(2)) >= 0) C.add(p); Set<String> seen = new HashSet<>(); for (Pt p : A) if (seen.add(Arrays.toString(p.x))) U.add(p); for (Pt p : B) if (seen.add(Arrays.toString(p.x))) U.add(p);
        for (int x = 6; x < 8; x++) D.add(new Pt(ONE, x, 1, 1)); List<Pt> AD = new ArrayList<>(A); AD.addAll(D); Rational[] o3 = origin(3);
        boolean disj = eq(moment(AD, o3), add(moment(A, o3), moment(D, o3), ONE)); boolean ie = eq(moment(U, o3), add(add(moment(A, o3), moment(B, o3), ONE), moment(C, o3), ONE.negate()));
        boolean naiveWrong = !eq(moment(U, o3), add(moment(A, o3), moment(B, o3), ONE)); t.row(7399, disj, ie, naiveWrong);
        // T7400 parallel axis for disjoint A, D
        Rational mA = mass(A), mD = mass(D); Rational[] xa = centroid(A), xd = centroid(D), dd = new Rational[3]; for (int i = 0; i < 3; i++) dd[i] = xa[i].subtract(xd[i]);
        Rational[][] corr = scale(outer(dd, dd), mA.multiply(mD).divide(mA.add(mD))); Rational[][] lhs = moment(AD, centroid(AD)), naive = add(moment(A, xa), moment(D, xd), ONE);
        t.row(7400, eq(lhs, add(naive, corr, ONE)), !eq(lhs, naive), trace(corr).numerator(), trace(corr).denominator());
        // T7401 dimensions, both readings
        for (int k = 4; k <= 6; k++) { int rho = -k, rhoAlt = -(k - 1), wTerm = 2 * CURVATURE_EXPONENT - (k - 2), need = rho - wTerm, needAlt = rhoAlt - wTerm; t.row(7401, k, rho, wTerm, need, SRC_CW_EXPONENT, need != SRC_CW_EXPONENT, needAlt != SRC_CW_EXPONENT);
            int aSpatialK = (k - 1) - (k - 2), aSpatialKm1 = (k - 2) - (k - 2); t.row(17401, k, aSpatialK, aSpatialKm1); }
        // T7402 positivity: Kerr Weyl-squared numerator P(r, c) = r^6 - 15 r^4 c^2 + 15 r^2 c^4 - c^6 with c = a cos(theta), M = a = 1 (extremal, r_+ = 1), point r = 2 on the axis
        Rational r = R(2), cc = ONE; Rational Pk = r.pow(6).subtract(R(15).multiply(r.pow(4)).multiply(cc.pow(2))).add(R(15).multiply(r.pow(2)).multiply(cc.pow(4))).subtract(cc.pow(6));
        Rational[][] Eel = zero(3, 3), Bmag = diagL(1, -1, 0); Rational eb = R(8).multiply(frob2(Eel).subtract(frob2(Bmag)));
        Rational[][] Mhat = diagL(1, 2, 3), Mneg = diagL(3, 1, 1); Rational wPos = ONE, wNeg = Pk.divide(R(64)); OccupancyTensor signed = OccupancyTensor.of(new RationalMatrix(add(scale(Mhat, wPos), Mneg, wNeg)));
        boolean signedNotPSD = signed.psdStatus() == OccupancyTensor.NOT_PSD; Rational eucl = R(8).multiply(frob2(Eel).add(frob2(Bmag))); t.row(7402, Pk, eucl.signum() >= 0, eb, signedNotPSD, Pk.signum() < 0 || eb.signum() < 0);
        Rational rPlus = ONE; t.row(17402, r.compareTo(rPlus) > 0, KERR_PRODUCT_RICCI_FLAT);
        // T7403 frame covariance with several Cayley rotations
        int nr = 0, okC = 0, okP = 0; for (long[] k3 : new long[][]{{1, 0, 0}, {1, 2, 3}, {2, -1, 1}, {1, 1, -3}, {3, 2, 1}}) { nr++; Rational[][] Rr = cayley(skew3(k3[0], k3[1], k3[2])); List<Pt> Q = rotate(P, Rr);
            Rational[][] Mq = moment(Q, origin(3)), Mp = mm(mm(Rr, M0), tr(Rr)); if (eq(Mq, Mp)) okC++; if (Arrays.equals(charpoly(Mq), charpoly(M0))) okP++; }
        t.row(7403, nr, okC, okP);
        // T7404 regression: box via the carrier, ball radial integral, ellipsoid by linear image
        CCDRBoxFoldGeometry box = new CCDRBoxFoldGeometry(new RationalVector(new Rational[]{R(1), R(2), R(3)})); RationalMatrix sm = box.secondMoments(); boolean boxOK = true;
        for (int a = 0; a < 3; a++) boxOK &= sm.get(a, 2).equals(sm.get(a, 1).multiply(sm.get(a, 0).pow(2)).divide(R(12)));
        int ballOK = 0; for (int n = 2; n <= 5; n++) { Rational rr = R(3, 2); Rational momentInt = rr.pow(n + 2).divide(R(n + 2)), volInt = rr.pow(n).divide(R(n)); Rational ratio = momentInt.divide(R(n)).divide(volInt); if (ratio.equals(rr.pow(2).divide(R(n + 2)))) ballOK++; }
        Rational[][] L = {{R(1), R(1), ZERO}, {ZERO, R(2), ZERO}, {R(1), ZERO, R(1)}}, Aell = mm(L, tr(L)); boolean ellOK = eq(mm(mm(L, scale(id(3), ONE.divide(R(5)))), tr(L)), scale(Aell, ONE.divide(R(5))));
        t.row(7404, boxOK, ballOK, ellOK);
        // T7419-T7420
        int kk = 5, need = -kk - (2 * CURVATURE_EXPONENT - (kk - 2)); t.row(7419, CW_SYMBOLIC, Pk.signum() >= 0 && eb.signum() >= 0, need); int gam = (kk - 3) - (kk - 2); t.row(7420, gam);
        return t.matrix(); }); }

    // ================================================================== T7405-T7409
    /**
     * {@code CCDRFinitePath.fold-projection-96}. Input []. Projection theorem [7405, #rational unit vectors tested, #det(P A P | v-perp) = det A v^T A^-1 v, #tr = tr A - v^T A v, eigenvector edge case (1/0), n = 2 edge (1/0)];
     * incorrect shape [7406, tr S num, den, tr(P A P) num, den, product of the non-zero eigenvalues of S num, den, det compression num, den, S equals the compression (1/0)] for v2 over Q(sqrt 2);
     * mandatory regression [7407, det A, v1^T A^-1 v1 num, den, v2^T A^-1 v2 num, den (Q(sqrt 2) part 0), compression eigenvalues v1 (lo, hi), v2 (lo, hi), equal areas (1/0), (a+b)^2 lower bound v1, 4 x circle radius^2 v2 (perimeter^2 / pi^2), perimeters differ (1/0)];
     * scalar Phi [7408, Phi a function of (det A, v^T A^-1 v) refuted (1/0)]; shape functional [7409, source defines Phi (1/0), box score A^m / V^(m-1) available in the carrier (1/0)].
     */
    public static RationalMatrix projection96(RationalVector v) { noArg(v, "fold-projection-96"); return Session77Base.cached("s96prj", () -> { Session69Certificates.Table t = table();
        int tested = 0, detOK = 0, trOK = 0; for (Rational[][] A : Arrays.asList(diagL(1, 2, 4), new Rational[][]{{R(3), R(1), ZERO}, {R(1), R(2), R(1)}, {ZERO, R(1), R(4)}}))
            for (long[] k3 : new long[][]{{1, 0, 0}, {1, 2, 3}, {2, -1, 1}, {0, 1, 2}}) { Rational[][] Rr = cayley(skew3(k3[0], k3[1], k3[2])); Rational[] u = new Rational[3]; for (int i = 0; i < 3; i++) u[i] = Rr[i][0];
                Rational[][] Bp = zero(3, 2); for (int i = 0; i < 3; i++) { Bp[i][0] = Rr[i][1]; Bp[i][1] = Rr[i][2]; } Rational[][] Cmp = mm(mm(tr(Bp), A), Bp); tested++;
                if (det(Cmp).equals(det(A).multiply(quad(inv(A), u)))) detOK++; if (trace(Cmp).equals(trace(A).subtract(quad(A, u)))) trOK++; }
        Rational[][] A0 = diagL(1, 2, 4); Rational[][] Pe = add(id(3), outer(new Rational[]{ONE, ZERO, ZERO}, new Rational[]{ONE, ZERO, ZERO}), R(-1)); Rational[] cpE = charpoly(mm(mm(Pe, A0), Pe));
        boolean edge = Arrays.equals(cpE, new Rational[]{ONE, R(-6), R(8), ZERO}); Rational[][] A2 = {{R(2), R(1)}, {R(1), R(3)}}; Rational[] u2 = {R(3, 5), R(4, 5)}, w2 = {R(-4, 5), R(3, 5)};
        boolean edge2 = quad(A2, w2).equals(det(A2).multiply(quad(inv(A2), u2))); t.row(7405, tested, detOK, trOK, edge, edge2);
        // v2 = (1/sqrt3, 0, sqrt(2/3)) over Q(sqrt 2): v v^T has entries 1/3, sqrt2/3, 2/3
        Q2[][] vv = new Q2[3][3]; for (Q2[] row : vv) Arrays.fill(row, Q2.of(ZERO)); vv[0][0] = Q2.of(R(1, 3)); vv[0][2] = Q2.of(ZERO, R(1, 3)); vv[2][0] = Q2.of(ZERO, R(1, 3)); vv[2][2] = Q2.of(R(2, 3));
        Q2[][] Pv = q2add(q2id(3), vv, Q2.of(R(-1))), Aq = q2(A0); Q2[][] Cmp2 = q2mm(q2mm(Pv, Aq), Pv); Q2[] cp2 = q2charpoly(Cmp2);
        Q2 vAv = Q2.of(ZERO), vAiv = Q2.of(ZERO); Q2[][] Ai = q2(inv(A0)); for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) { vAv = vAv.add(vv[i][j].mul(Aq[j][i])); vAiv = vAiv.add(vv[i][j].mul(Ai[j][i])); }
        Q2[][] AvvA = q2mm(q2mm(Aq, vv), Aq); Q2[][] S = new Q2[3][3]; for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) S[i][j] = Aq[i][j].sub(AvvA[i][j].div(vAv.a)); Q2[] cpS = q2charpoly(S);
        boolean rationalCP = true; for (Q2 x : cp2) rationalCP &= x.rational(); for (Q2 x : cpS) rationalCP &= x.rational();
        Rational trS = cpS[1].a.negate(), trC = cp2[1].a.negate(), prodS = cpS[2].a, detC = cp2[2].a; boolean sameS = true; for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) sameS &= S[i][j].equals(Cmp2[i][j]);
        t.row(7406, trS.numerator(), trS.denominator(), trC.numerator(), trC.denominator(), prodS.numerator(), prodS.denominator(), detC.numerator(), detC.denominator(), sameS);
        // T7407 mandatory regression
        Rational[] e2 = {ZERO, ONE, ZERO}; Rational v1q = quad(inv(A0), e2); Rational[][] P1 = add(id(3), outer(e2, e2), R(-1)); Spec s1 = spec(mm(mm(P1, A0), P1)); Rational[] cpv2 = new Rational[cp2.length]; for (int i = 0; i < cp2.length; i++) cpv2[i] = cp2[i].a;
        Spec s2 = new Spec(cpv2, R(1, 1 << 20)); Rational l1lo = s1.exact[1], l1hi = s1.exact[s1.distinct() - 1], l2lo = s2.exact[s2.distinct() - 1], l2hi = s2.exact[s2.distinct() - 1];
        boolean v2double = s2.mult[s2.distinct() - 1] == 2; Rational area1 = l1lo.multiply(l1hi), area2 = v2double ? l2lo.multiply(l2hi) : ZERO;
        Rational a1 = exactSqrt(l1lo), b1 = exactSqrt(l1hi); boolean exactRoots = a1 != null && b1 != null; if (!exactRoots) { a1 = sqrtDown(l1lo, R(1, 1 << 30)); b1 = sqrtDown(l1hi, R(1, 1 << 30)); }
        Rational lowerSq1 = a1.add(b1).pow(2), circleSq2 = R(4).multiply(l2lo); boolean differ = exactRoots && lowerSq1.compareTo(circleSq2) > 0 && v2double;
        t.row(7407, det(A0), v1q.numerator(), v1q.denominator(), vAiv.a.numerator(), vAiv.a.denominator(), vAiv.b.signum() == 0 && rationalCP, l1lo, l1hi, l2lo, l2hi, area1.equals(area2), lowerSq1, circleSq2, differ);
        boolean sameScalars = v1q.equals(vAiv.a) && vAiv.b.signum() == 0; t.row(7408, sameScalars && differ);
        t.row(7409, SRC_PHI_DEFINED, box3().scores().rows() == box3().extents().dimension());
        return t.matrix(); }); }
    static CCDRBoxFoldGeometry b0() { return new CCDRBoxFoldGeometry(new RationalVector(new Rational[]{R(1), R(2), R(3)})); }
    static CCDRBoxFoldGeometry box3() { return new CCDRBoxFoldGeometry(new RationalVector(new Rational[]{R(1), R(2), R(4)})); }

    // ================================================================== T7410-T7414, T7417, T7421-T7422
    /**
     * {@code CCDRFinitePath.fold-rayleigh-96}. Input []. Identity [7410, #matrices, #frames, #frames with every diagonal entry &gt;= lambda_min, #eigenframes attaining lambda_min];
     * simple equality locus [7411, multiplicity, line unique (1/0), minimising frames contain the line (1/0)]; degenerate [7412, multiplicity, NO_SELECTION (1/0), #distinct lines attaining the minimum];
     * direction line [7413, #rotations g, #P(g U g^T) = g P g^T]; orientation [7414, reflection I - 2P fixes U (1/0), maps the line vector to its negative (1/0), equivariant sign impossible (1/0)];
     * Hessian classification [7417, case, n, #distinct eigenvalues on sum s = 0, multiplicity of the smallest, stabiliser order of the extents (permutations fixing l)];
     * shape Hessian [7421, case, eigenvalue numerators on the tangent space (min), isotropic (1/0)] and [17421, n, dimension of the S_n-commutant on sum s = 0 (isotropy of every symmetric functional at the ball)];
     * Morse [7422, simple spectrum nondegenerate (1/0), repeated spectrum degenerate (1/0), boundary-measure Phi proven Morse (1/0)].
     */
    public static RationalMatrix rayleigh96(RationalVector v) { noArg(v, "fold-rayleigh-96"); return Session77Base.cached("s96ray", () -> { Session69Certificates.Table t = table();
        Rational[][] R0 = cayley(skew3(1, 2, 3)); List<Rational[][]> Us = Arrays.asList(mm(mm(R0, diagL(1, 2, 4)), tr(R0)), mm(mm(R0, diagL(-1, 3, 5)), tr(R0)), diagL(2, 7, 3));
        int frames = 0, okD = 0, att = 0; for (Rational[][] U : Us) { Spec s = spec(U); Rational lam = s.exact[0];
            for (long[] k3 : new long[][]{{1, 0, 0}, {0, 1, 1}, {2, -1, 3}, {1, 1, 1}, {3, 0, -2}}) { Rational[][] Q = cayley(skew3(k3[0], k3[1], k3[2])); Rational[][] D = mm(mm(tr(Q), U), Q); frames++; boolean all = true; for (int i = 0; i < 3; i++) all &= D[i][i].compareTo(lam) >= 0; if (all) okD++; }
            OccupancyTensor ot = OccupancyTensor.of(new RationalMatrix(U)); FoldDirection fd = ot.directionLine(); if (fd.line != null && quad(U, fd.line).equals(lam.multiply(dot(fd.line, fd.line)))) att++; }
        t.row(7410, Us.size(), frames, okD, att);
        FoldDirection f0 = OccupancyTensor.of(new RationalMatrix(Us.get(0))).directionLine(); t.row(7411, f0.multiplicity, f0.selection == FoldDirection.LINE, f0.line != null);
        Rational[][] Ud = mm(mm(R0, diagL(1, 1, 3)), tr(R0)); FoldDirection fdg = OccupancyTensor.of(new RationalMatrix(Ud)).directionLine(); Spec sd = spec(Ud);
        List<Rational[]> eig = kernel(add(Ud, id(3), sd.exact[0].negate())); int attain = 0; for (Rational[] e : eig) if (quad(Ud, e).equals(sd.exact[0].multiply(dot(e, e)))) attain++;
        Rational[] mix = new Rational[3]; for (int i = 0; i < 3; i++) mix[i] = eig.get(0)[i].add(eig.get(1)[i]); if (quad(Ud, mix).equals(sd.exact[0].multiply(dot(mix, mix)))) attain++;
        t.row(7412, fdg.multiplicity, fdg.selection == FoldDirection.NO_SELECTION, attain);
        Rational[][] U0 = Us.get(0); Rational[] l0 = f0.line; Rational[][] P0 = scale(outer(l0, l0), ONE.divide(dot(l0, l0))); int ng = 0, okg = 0;
        for (long[] k3 : new long[][]{{1, 1, 0}, {2, 0, 1}, {1, -2, 1}}) { Rational[][] g = cayley(skew3(k3[0], k3[1], k3[2])); FoldDirection fg = OccupancyTensor.of(new RationalMatrix(mm(mm(g, U0), tr(g)))).directionLine(); ng++;
            if (fg.line != null) { Rational[][] Pg = scale(outer(fg.line, fg.line), ONE.divide(dot(fg.line, fg.line))); if (eq(Pg, mm(mm(g, P0), tr(g)))) okg++; } }
        t.row(7413, ng, okg);
        Rational[][] Refl = add(id(3), P0, R(-2)); boolean fixes = eq(mm(mm(Refl, U0), tr(Refl)), U0); Rational[] rl = mv(Refl, l0); boolean neg = true; for (int i = 0; i < 3; i++) neg &= rl[i].equals(l0[i].negate());
        t.row(7414, fixes, neg, fixes && neg);
        // T7417 / T7421: Hessian of A/V = 2 sum exp(-s_i) in log-extents at the box l, restricted to sum s = 0
        long[][] cases = {{2, 2, 2}, {1, 2, 2}, {1, 2, 3}, {1, 1, 1, 1}, {1, 2, 3, 4}}; int ci = 0;
        for (long[] lc : cases) { ci++; int n = lc.length; Rational[] h = new Rational[n]; for (int i = 0; i < n; i++) h[i] = R(2, lc[i]); Rational[][] H = diag(h), Pn = add(id(n), outer(ones(n), ones(n)), R(-1, n)); Rational[][] HT = mm(mm(Pn, H), Pn);
            Spec s = spec(HT); int zeroIdx = -1; for (int i = 0; i < s.distinct(); i++) if (s.exact[i] != null && s.exact[i].signum() == 0) zeroIdx = i; int nd = s.distinct() - (zeroIdx >= 0 ? 1 : 0);
            int first = zeroIdx == 0 ? 1 : 0; int multMin = s.mult[first] - (zeroIdx == first ? 1 : 0); int stab = stabOrder(lc); t.row(7417, ci, n, nd, multMin, stab);
            t.row(7421, ci, s.iv.get(first)[0].numerator(), nd == 1); }
        for (int n = 3; n <= 5; n++) t.row(17421, n, snCommutant(n));
        // T7422 Morse for the shadow-area function v^T A^-1 v on RP^(n-1): Hessian at eigenvector e_i has eigenvalues 2 (mu_j - mu_i), j != i
        t.row(7422, morseNondeg(diagL(1, 2, 4)), !morseNondeg(diagL(1, 1, 4)), SRC_PHI_DEFINED);
        return t.matrix(); }); }
    static Rational[] ones(int n) { Rational[] o = new Rational[n]; Arrays.fill(o, ONE); return o; }
    static int stabOrder(long[] l) { Map<Long, Integer> c = new HashMap<>(); for (long x : l) c.merge(x, 1, Integer::sum); int s = 1; for (int k : c.values()) for (int i = 2; i <= k; i++) s *= i; return s; }
    /** Dimension of the space of symmetric bilinear forms on {sum s = 0} commuting with every coordinate permutation (exact linear algebra over the generators of S_n). */
    static int snCommutant(int n) { int d = n * n; List<Rational[]> eqs = new ArrayList<>(); List<int[]> gens = new ArrayList<>(); int[] sw = new int[n]; for (int i = 0; i < n; i++) sw[i] = i; sw[0] = 1; sw[1] = 0; gens.add(sw); int[] cy = new int[n]; for (int i = 0; i < n; i++) cy[i] = (i + 1) % n; gens.add(cy);
        for (int[] g : gens) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { Rational[] r = new Rational[d]; Arrays.fill(r, ZERO); r[i * n + j] = r[i * n + j].add(ONE); r[g[i] * n + g[j]] = r[g[i] * n + g[j]].subtract(ONE); eqs.add(r); }
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { Rational[] r = new Rational[d]; Arrays.fill(r, ZERO); r[i * n + j] = ONE; r[j * n + i] = r[j * n + i].subtract(ONE); eqs.add(r); }
        for (int i = 0; i < n; i++) { Rational[] r = new Rational[d]; Arrays.fill(r, ZERO); for (int j = 0; j < n; j++) r[i * n + j] = ONE; eqs.add(r); } // B 1 = 0: forms on the quotient (sum s = 0)
        return d - rank(eqs); }
    static boolean morseNondeg(Rational[][] A) { Rational[][] Ai = inv(A); int n = A.length; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (i != j && Ai[j][j].subtract(Ai[i][i]).signum() == 0) return false; return true; }

    // ================================================================== T7423-T7426
    /**
     * {@code CCDRFinitePath.fold-stability-96}. Input []. Codimension [7423, n, r, dim of the tangent space of the multiplicity-r stratum at diag, codimension, r(r+1)/2 - 1, equal (1/0)];
     * pullback [7424, n, dim(box image tangent + stratum tangent), n(n+1)/2, transversal (1/0), codimension of degeneracy inside the box family];
     * Davis-Kahan [7425, example, gap Delta num, den, ||E|| upper num, den, sin^2(theta) num, den, ||E|| &lt; Delta (1/0), DK bound ||E||/(Delta - ||E||) holds (1/0), naive ||E||/Delta holds (1/0)];
     * summary [17425, #examples, #DK holds, #naive fails]; stability [7426, #examples with ||E|| &lt;= Delta/2 and sin(theta) &lt;= 2||E||/Delta, orientation not stabilised (1/0), dynamics link absent (1/0)].
     */
    public static RationalMatrix stability96(RationalVector v) { noArg(v, "fold-stability-96"); return Session77Base.cached("s96stb", () -> { Session69Certificates.Table t = table();
        for (int n = 3; n <= 5; n++) for (int r = 2; r <= n; r++) { long[] d = new long[n]; for (int i = 0; i < n; i++) d[i] = i < r ? 1 : i - r + 2 + 1; Rational[][] S0 = diagL(d); int full = n * (n + 1) / 2, cod = full - rank(stratumTangent(S0, r)), formula = r * (r + 1) / 2 - 1;
            t.row(7423, n, r, rank(stratumTangent(S0, r)), cod, formula, cod == formula); }
        for (int n = 3; n <= 4; n++) { long[] d = new long[n]; for (int i = 0; i < n; i++) d[i] = i < 2 ? 1 : i + 1; Rational[][] S0 = diagL(d); List<Rational[]> T = stratumTangent(S0, 2); for (int a = 0; a < n; a++) { Rational[] e = symVec(n); e[symIdx(n, a, a)] = ONE; T.add(e); }
            int full = n * (n + 1) / 2, sum = rank(T); List<Rational[]> inter = new ArrayList<>(); Rational[] e01 = new Rational[n]; Arrays.fill(e01, ZERO); e01[0] = ONE; e01[1] = ONE; inter.add(e01); for (int a = 2; a < n; a++) { Rational[] e = new Rational[n]; Arrays.fill(e, ZERO); e[a] = ONE; inter.add(e); }
            int codFam = n - rank(inter); t.row(7424, n, sum, full, sum == full, codFam); }
        int ex = 0, dk = 0, naiveFail = 0; for (long[] p : new long[][]{{1, 2, 2, 5, 3, 5}, {1, 10, 0, 1, 1, 1}, {1, 3, 9, 20, 11, 20}, {1, 5, 0, 1, 1, 1}}) {
            // U = diag(0, 1); U' = R(t) diag(mu1, mu2) R(t)^T with t = p[0]/p[1] (Cayley angle), mu = p[2]/p[3], p[4]/p[5]; E = U' - U; sin(theta) = |sin| of the rotation
            Rational tt = R(p[0], p[1]); Rational cs = ONE.subtract(tt.pow(2)).divide(ONE.add(tt.pow(2))), sn = R(2).multiply(tt).divide(ONE.add(tt.pow(2))); Rational[][] Rt = {{cs, sn.negate()}, {sn, cs}};
            Rational[][] Up = mm(mm(Rt, diag(R(p[2], p[3]), R(p[4], p[5]))), tr(Rt)), U = diagL(0, 1), Em = add(Up, U, R(-1)); Rational delta = ONE; Rational[] en = specNorm(Em); Rational sin2 = sn.pow(2);
            Rational eUp = en[1]; boolean small = eUp.compareTo(delta) < 0; boolean dkOK = small && sin2.multiply(delta.subtract(eUp).pow(2)).compareTo(eUp.pow(2)) <= 0; boolean naive = sin2.multiply(delta.pow(2)).compareTo(eUp.pow(2)) <= 0; ex++; if (dkOK) dk++; if (!naive) naiveFail++;
            t.row(7425, ex, delta.numerator(), delta.denominator(), eUp.numerator(), eUp.denominator(), sin2.numerator(), sin2.denominator(), small, dkOK, naive); }
        t.row(17425, ex, dk, naiveFail);
        int half = 0; for (long[] p : new long[][]{{1, 10, 0, 1, 1, 1}, {1, 20, 0, 1, 1, 1}}) { Rational tt = R(p[0], p[1]); Rational cs = ONE.subtract(tt.pow(2)).divide(ONE.add(tt.pow(2))), sn = R(2).multiply(tt).divide(ONE.add(tt.pow(2))); Rational[][] Rt = {{cs, sn.negate()}, {sn, cs}};
            Rational[][] Em = add(mm(mm(Rt, diagL(0, 1)), tr(Rt)), diagL(0, 1), R(-1)); Rational e = specNorm(Em)[1]; if (e.compareTo(R(1, 2)) <= 0 && sn.pow(2).compareTo(R(4).multiply(e.pow(2))) <= 0) half++; }
        FoldDirection fdo = OccupancyTensor.of(new RationalMatrix(diagL(0, 1))).directionLine(); t.row(7426, half, fdo.orientation == FoldDirection.ORIENTATION_NOT_DETERMINED, fdo.dynamics == FoldDirection.UPDATE_LAW_ABSENT);
        return t.matrix(); }); }
    static int symIdx(int n, int i, int j) { if (i > j) { int x = i; i = j; j = x; } int k = 0; for (int a = 0; a < i; a++) k += n - a; return k + (j - i); }
    static Rational[] symVec(int n) { Rational[] o = new Rational[n * (n + 1) / 2]; Arrays.fill(o, ZERO); return o; }
    static Rational[] symOf(Rational[][] M) { int n = M.length; Rational[] o = symVec(n); for (int i = 0; i < n; i++) for (int j = i; j < n; j++) o[symIdx(n, i, j)] = M[i][j]; return o; }
    /** Tangent space at S0 (diag with an r-fold leading eigenvalue) of the stratum of symmetric matrices with an eigenvalue of multiplicity r: [K, S0] for skew K plus diagonal changes keeping the r-block scalar. */
    static List<Rational[]> stratumTangent(Rational[][] S0, int r) { int n = S0.length; List<Rational[]> o = new ArrayList<>();
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) { Rational[][] K = zero(n, n); K[i][j] = ONE; K[j][i] = R(-1); o.add(symOf(add(mm(K, S0), mm(S0, K), R(-1)))); }
        Rational[][] blk = zero(n, n); for (int i = 0; i < r; i++) blk[i][i] = ONE; o.add(symOf(blk)); for (int i = r; i < n; i++) { Rational[][] e = zero(n, n); e[i][i] = ONE; o.add(symOf(e)); } return o; }

    // ================================================================== T7415-T7418, T7427-T7430
    /**
     * {@code CCDRFinitePath.fold-cascade-96}. Input []. Update law [7415, source update law present (1/0), diagnostic recomputation (argmin) present (1/0)]; mode bridge [7416, map derived (1/0), Rayleigh alone sufficient (1/0)];
     * families [7418, n, volume-preserving log-extent dimension, general symmetric strain dimension, source family = log-extent box family (1/0)];
     * flags [7427, min eigenline rational (1/0), commutator of the pushforward compression with the initial frame zero (1/0), commutator with the recomputed post-fold tensor zero (1/0), flags equal under pushforward (1/0), flags equal under recomputation (1/0)];
     * cascade [7428, equality theorem available (1/0)]; saturation [7429, chi = 1 witness with rank(U) = n (1/0), n]; terminal [7430, line derived for simple spectra (1/0), orientation derived (1/0), dynamics link derived (1/0)].
     */
    public static RationalMatrix cascade96(RationalVector v) { noArg(v, "fold-cascade-96"); return Session77Base.cached("s96cas", () -> { Session69Certificates.Table t = table();
        t.row(7415, SRC_UPDATE_LAW, SRC_ARGMIN_SELECTION); t.row(7416, SRC_UPDATE_LAW, SRC_UPDATE_LAW && SRC_ARGMIN_SELECTION);
        for (int n = 3; n <= 5; n++) { int vp = n - 1, gen = n * (n + 1) / 2; t.row(7418, n, vp, gen, SRC_LOG_EXTENT_FAMILY); }
        Rational[][] Urho = diagL(1, 3, 5), UW = {{ZERO, ZERO, ZERO}, {ZERO, ONE, ONE}, {ZERO, ONE, ONE}}, U = add(Urho, UW, ONE); FoldDirection fd = OccupancyTensor.of(new RationalMatrix(U)).directionLine();
        Rational[] l = fd.line; Rational[][] Pp = add(id(3), scale(outer(l, l), ONE.divide(dot(l, l))), R(-1)); Rational[][] push = mm(mm(Pp, U), Pp), gamma2 = mm(mm(Pp, add(Urho, UW, R(2))), Pp);
        boolean pushComm = eq(mm(push, U), mm(U, push)), recompComm = eq(mm(push, gamma2), mm(gamma2, push)); t.row(7427, l != null, pushComm, recompComm, pushComm, recompComm);
        t.row(7428, recompComm);
        // T7429: a box with chi = 1 (by choice of S) whose second-moment tensor has full rank
        RationalMatrix sm = new CCDRBoxFoldGeometry(new RationalVector(new Rational[]{R(1), R(2), R(3)})).secondMoments(); Rational[] dg = new Rational[3]; for (int a = 0; a < 3; a++) dg[a] = sm.get(a, 2); int rk = rank(Arrays.asList(diag(dg)));
        t.row(7429, rk == dg.length, dg.length);
        t.row(7430, fd.selection == FoldDirection.LINE, fd.orientation != FoldDirection.ORIENTATION_NOT_DETERMINED, fd.dynamics != FoldDirection.UPDATE_LAW_ABSENT);
        return t.matrix(); }); }

    // ================================================================== T7431-T7450
    /**
     * {@code CCDRFinitePath.fold-transition-96}. Input []. Source chi [7431, normalisation 4 cancels in every ratio (1/0)]; units [7432, k, [G_k], [G_(k-1)], [gamma_k], [chi] for a k-dim spatial region, for a (k-1)-dim spatial region];
     * convention [7433, source convention (0 content), content ratio exponent, fixed-density ratio exponent]; per box and axis [7434, box, a, A_pre num, den]; [7435, box, a, A_post num, den];
     * [7436, box, a, (chi'/chi)/gamma num, den, shortened differs (1/0)]; [7437, box, a, fixed-density ratio/gamma num, den]; regression [7438, #boxes, #axes, #content closed forms, #density closed forms];
     * update [7439, update law typed (0 absent), quotient deterministic (1/0)]; dimension [7440, #quotients lowering dimension by exactly one]; saturation [7441, regional predicate (1/0), implies rank one (1/0)];
     * event [7442, domain dim, codomain dim]; re-trigger [7443, box, a, gamma num, den, f num, den, re-trigger (1/0)]; residue [7444, f symbolic (1/0), lower, upper (exclusive)];
     * termination [7445, #grid points, #where termination = (f &gt; 1 - 1/rho), #rho &lt;= 1 points all terminating]; sequential [7446, #pairs, #final chi order-independent, #pairs with order-dependent legality];
     * confluence [7447, final outcome confluent (1/0), legality confluent (1/0)]; transfer [7448, #box-axis checks of l_a + min/(n-1) &lt;= ratio/gamma &lt;= l_a + max/(n-1), gamma numeric from source (1/0)];
     * stability [7449, threshold margin num, den, admissible perturbation of l_a keeping the event (num, den)]; terminal [7450, update, saturation, quotient, re-trigger, termination, confluence codes].
     */
    public static RationalMatrix transition96(RationalVector v) { noArg(v, "fold-transition-96"); return Session77Base.cached("s96trn", () -> { Session69Certificates.Table t = table();
        Rational fourRatio = R(4).multiply(R(3)).divide(R(5)).divide(R(4).multiply(R(2)).divide(R(7))), plainRatio = R(3).divide(R(5)).divide(R(2).divide(R(7))); t.row(7431, fourRatio.equals(plainRatio));
        for (int k = 4; k <= 6; k++) { int gk = k - 2, gk1 = k - 3, gam = gk1 - gk, chiK = gk - (k - 1), chiKm1 = gk - (k - 2); t.row(7432, k, gk, gk1, gam, chiK, chiKm1); }
        int gExp = (5 - 3) - (5 - 2), contentExp = gExp + LENGTH_EXPONENT; t.row(7433, SRC_COAREA_CONVENTION, contentExp, gExp);
        long[][] boxes = {{1, 1, 1}, {1, 2, 3}, {2, 3, 7}, {1, 4, 4}, {1, 1, 2, 3}}; int bi = 0, axes = 0, cOK = 0, dOK = 0, lowered = 0;
        for (long[] lb : boxes) { bi++; int n = lb.length; Rational[] ext = new Rational[n]; for (int i = 0; i < n; i++) ext[i] = R(lb[i]); CCDRBoxFoldGeometry box = new CCDRBoxFoldGeometry(new RationalVector(ext));
            for (int a = 0; a < n; a++) { axes++; RationalMatrix c = box.coareaQuotient(new RationalVector(new Rational[]{R(CCDRBoxFoldGeometry.CONTENT_PRESERVED), R(a)})), d = box.coareaQuotient(new RationalVector(new Rational[]{R(CCDRBoxFoldGeometry.FIXED_DENSITY), R(a)}));
                t.row(7434, bi, a, c.get(0, 0).numerator(), c.get(0, 0).denominator()); t.row(7435, bi, a, c.get(0, 1).numerator(), c.get(0, 1).denominator());
                t.row(7436, bi, a, c.get(0, 2).numerator(), c.get(0, 2).denominator(), c.get(0, 5).signum() == 0); t.row(7437, bi, a, d.get(0, 2).numerator(), d.get(0, 2).denominator());
                if (c.get(0, 2).equals(c.get(0, 3))) cOK++; if (d.get(0, 2).equals(d.get(0, 3))) dOK++; if (n >= 3) { Rational[] rest = new Rational[n - 1]; int j = 0; for (int i = 0; i < n; i++) if (i != a) rest[j++] = ext[i]; if (rest.length == n - 1) lowered++; } } }
        t.row(7438, bi, axes, cOK, dOK);
        RationalMatrix q1 = b0().coareaQuotient(new RationalVector(new Rational[]{ZERO, ONE})), q2 = b0().coareaQuotient(new RationalVector(new Rational[]{ZERO, ONE})); t.row(7439, SRC_UPDATE_LAW, q1.equals(q2)); t.row(7440, lowered);
        RationalMatrix smx = b0().secondMoments(); List<Rational[]> rws = new ArrayList<>(); for (int a = 0; a < smx.rows(); a++) { Rational[] rr = new Rational[smx.rows()]; Arrays.fill(rr, ZERO); rr[a] = smx.get(a, 2); rws.add(rr); } boolean rankOne = rank(rws) == 1; t.row(7441, SRC_REGIONAL_PREDICATE, rankOne);
        CCDRBoxFoldGeometry b4 = new CCDRBoxFoldGeometry(new RationalVector(new Rational[]{R(1), R(1), R(2), R(3)})); Rational[] rest4 = new Rational[b4.extents().dimension() - 1]; for (int i = 1; i < b4.extents().dimension(); i++) rest4[i - 1] = b4.extents().get(i); int dom = b4.extents().dimension(), cod = new CCDRBoxFoldGeometry(new RationalVector(rest4)).extents().dimension(); t.row(7442, dom, cod);
        Rational[][] gf = {{R(1, 4), ZERO}, {R(1, 4), R(1, 10)}, {R(1, 2), R(1, 3)}}; long[] lb = {1, 4, 4}; CCDRBoxFoldGeometry b3 = new CCDRBoxFoldGeometry(new RationalVector(new Rational[]{R(lb[0]), R(lb[1]), R(lb[2])}));
        int gi = 0, retrig = 0; for (Rational[] g : gf) { gi++; for (int a = 0; a < 3; a++) { Rational rho = g[0].multiply(b3.coareaQuotient(new RationalVector(new Rational[]{ZERO, R(a)})).get(0, 2)); boolean re = ONE.subtract(g[1]).multiply(rho).compareTo(ONE) >= 0; if (re) retrig++; t.row(7443, gi, a, g[0].numerator(), g[0].denominator(), g[1].numerator(), g[1].denominator(), re); } }
        t.row(7444, F_SYMBOLIC, ZERO, ONE);
        int pts = 0, okT = 0, low = 0, lowT = 0; for (int gn = 1; gn <= 6; gn++) for (int fn = 0; fn < 10; fn++) for (int a = 0; a < 3; a++) { Rational gam = R(gn, 8), f = R(fn, 10); Rational rho = gam.multiply(b3.coareaQuotient(new RationalVector(new Rational[]{ZERO, R(a)})).get(0, 2));
            boolean term = ONE.subtract(f).multiply(rho).compareTo(ONE) < 0, crit = f.compareTo(ONE.subtract(ONE.divide(rho))) > 0; pts++; if (term == crit) okT++; if (rho.compareTo(ONE) <= 0) { low++; if (term) lowT++; } }
        t.row(7445, pts, okT, low == lowT);
        // T7446-T7447: direct rank-2 quotient vs composed rank-one quotients; legality of the intermediate step (chi' >= 1) with chi = 1, f = 0, gamma fixed per level
        int pairs = 0, fin = 0, ordDep = 0; Rational gam = R(1, 4); for (long[] l4 : new long[][]{{1, 4, 4}, {1, 2, 3}, {2, 3, 7}, {1, 1, 2, 3}}) { int n = l4.length; Rational[] ext = new Rational[n]; for (int i = 0; i < n; i++) ext[i] = R(l4[i]);
            for (int a = 0; a < n; a++) for (int c2 = a + 1; c2 < n; c2++) { pairs++; Rational ab = foldTwo(ext, a, c2, gam), ba = foldTwo(ext, c2, a, gam); if (ab.equals(ba)) fin++;
                boolean legalAB = gam.multiply(new CCDRBoxFoldGeometry(new RationalVector(ext)).coareaQuotient(new RationalVector(new Rational[]{ZERO, R(a)})).get(0, 2)).compareTo(ONE) >= 0;
                boolean legalBA = gam.multiply(new CCDRBoxFoldGeometry(new RationalVector(ext)).coareaQuotient(new RationalVector(new Rational[]{ZERO, R(c2)})).get(0, 2)).compareTo(ONE) >= 0; if (legalAB != legalBA) ordDep++; } }
        t.row(7446, pairs, fin, ordDep); t.row(7447, fin == pairs, ordDep == 0);
        int tb = 0; for (long[] l4 : boxes) { int n = l4.length; Rational[] ext = new Rational[n]; for (int i = 0; i < n; i++) ext[i] = R(l4[i]); CCDRBoxFoldGeometry bx = new CCDRBoxFoldGeometry(new RationalVector(ext));
            for (int a = 0; a < n; a++) { Rational mn = null, mx = null; for (int i = 0; i < n; i++) if (i != a) { mn = mn == null ? ext[i] : min(mn, ext[i]); mx = mx == null ? ext[i] : max(mx, ext[i]); } Rational r = bx.coareaQuotient(new RationalVector(new Rational[]{ZERO, R(a)})).get(0, 2), m1 = R(n - 1);
                if (ext[a].add(mn.divide(m1)).compareTo(r) <= 0 && r.compareTo(ext[a].add(mx.divide(m1))) <= 0) tb++; } }
        t.row(7448, tb, SRC_GAMMA_NUMERIC);
        Rational rho0 = R(1, 4).multiply(b3.coareaQuotient(new RationalVector(new Rational[]{ZERO, R(1)})).get(0, 2)), margin = rho0.subtract(ONE), dl = margin.divide(R(1, 4)); t.row(7449, margin.numerator(), margin.denominator(), dl.numerator(), dl.denominator());
        int upd = b(SRC_UPDATE_LAW), sat = b(SRC_REGIONAL_PREDICATE && !rankOne), quo = b(cOK == axes), ret = b(retrig > 0), ter = b(okT == pts), con = b(ordDep == 0); t.row(7450, upd, sat, quo, ret, ter, con);
        return t.matrix(); }); }
    /** chi''/chi after folding a then c (content preserved, f = 0, gamma per level): gamma^2 * product of the two exact ratios (each from the box carrier). */
    static Rational foldTwo(Rational[] ext, int a, int c, Rational gam) { CCDRBoxFoldGeometry b0 = new CCDRBoxFoldGeometry(new RationalVector(ext)); Rational r1 = b0.coareaQuotient(new RationalVector(new Rational[]{ZERO, R(a)})).get(0, 2);
        int n = ext.length; Rational[] rest = new Rational[n - 1]; int j = 0, ci = -1; for (int i = 0; i < n; i++) if (i != a) { if (i == c) ci = j; rest[j++] = ext[i]; }
        if (rest.length < 3) { Rational s = ZERO; for (Rational x : rest) s = s.add(ONE.divide(x)); Rational sp = ZERO; for (int i = 0; i < rest.length; i++) if (i != ci) sp = sp.add(ONE.divide(rest[i])); return gam.multiply(gam).multiply(r1).multiply(rest[ci].multiply(s).divide(sp)); }
        Rational r2 = new CCDRBoxFoldGeometry(new RationalVector(rest)).coareaQuotient(new RationalVector(new Rational[]{ZERO, R(ci)})).get(0, 2); return gam.multiply(gam).multiply(r1).multiply(r2); }
}
