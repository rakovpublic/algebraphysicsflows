package mathematics.topology;

import mathematics.calculus.MultivariatePolynomial;
import mathematics.core.MathFailure;
import mathematics.linear.ExactMatrices;
import mathematics.numbers.Rational;
import mathematics.topology.ConstrainedEvolutionSystem.Part;
import mathematics.topology.EventResults.*;

import java.util.*;

/**
 * Session 99 (T7907-T7939, T7950-T7960): exact GR_BULK homogeneous cosmology on ConstrainedEvolutionSystem carriers and the GR comparator suite.
 * <ul>
 * <li>Kasner-scalar / Bianchi-I system K_{d,m} in log time s = ln t with h_i = t H_i, w_A = t phi_A': a_i' = h_i a_i, h_i' = h_i (1 - sigma), w_A' = w_A (1 - sigma); constraints
 * sigma - 1 (time origin t0 = 0; L_F = -sigma (sigma - 1)) and the Hamiltonian constraint sigma^2 - sum h^2 - (1/2) w^T G w (L_F = 2 (1 - sigma) C) - SOURCE_CONDITIONAL[GR_BULK].</li>
 * <li>Kinetic metric: DeWitt supermetric I - 1 1^T on log-scale velocities (+ (1/2) G on scalars) from the Einstein-Hilbert action on diagonal metrics; Lorentzian; constraint = null cone.</li>
 * <li>H1: lapse-1 linearisation t dH' = (-I - p 1^T) dH with constraint (1 - p)^T dH = 0 (common 1/t kept); p-mode = time translation; c/t sphere moves; physical growing modes 0.</li>
 * <li>Bianchi II in Hubble-normalised (Wainwright-Hsu) form on (h_1, h_2, h_3, n): first integral Sigma_- / (2 - Sigma_+); exact BKL map; DeWitt wall reflection in general n.</li>
 * <li>Billiard walls, D = 11 rational witness (firewalled), quiescence, KK landing lemma, direct T^q versus sequential circle reductions, G1 genericity and G2 tie orbits.</li>
 * </ul>
 * All provenance is SOURCE_CONDITIONAL[GR_BULK] or EXTERNAL_COMPARATOR / EXTERNAL_THEOREM; none of it is CCDR-native.
 */
public final class BianchiCosmology {
    private BianchiCosmology() {}
    static final Rational ZERO = Rational.ZERO, ONE = Rational.ONE, TWO = Rational.of(2), HALF = Rational.of(1, 2);
    static Rational r(long a) { return Rational.of(a); } static Rational r(long a, long b) { return Rational.of(a, b); }
    static List<String> L(String... s) { return Arrays.asList(s); }
    public static final String GR = "GR_BULK";
    static Part gr(String what) { return new Part(DerivationProvenance.SOURCE_CONDITIONAL, "SOURCE_CONDITIONAL[" + GR + ": " + what + "]"); }
    static MultivariatePolynomial var(int n, int i) { return MultivariatePolynomial.variable(n, i); }
    static MultivariatePolynomial cst(int n, Rational c) { return MultivariatePolynomial.constant(n, c); }

    /** Box boundary area A = 2 sum_i prod_{j != i} a_j as a polynomial in the extent variables. */
    public static MultivariatePolynomial boxArea(int nv, int[] ext) { MultivariatePolynomial s = cst(nv, ZERO); for (int i = 0; i < ext.length; i++) { MultivariatePolynomial p = cst(nv, ONE); for (int j = 0; j < ext.length; j++) if (j != i) p = p.multiply(var(nv, ext[j])); s = s.add(p); } return s.scale(TWO); }
    public static Rational boxArea(Rational[] a) { Rational s = ZERO; for (int i = 0; i < a.length; i++) { Rational p = ONE; for (int j = 0; j < a.length; j++) if (j != i) p = p.multiply(a[j]); s = s.add(p); } return s.multiply(TWO); }

    /** KK circle reset on log-extents: beta'_j = beta_j + beta_a / (d - 3) for j != a (Einstein frame); fibre dimension 1. */
    public static Rational[][] kkJacobian(int d, int a) { int n = d - 1; Rational[][] J = ExactMatrices.zero(n - 1, n); for (int j = 0, k = 0; j < n; j++) if (j != a) { J[k][j] = ONE; J[k][a] = r(1, d - 3); k++; } return J; }

    /**
     * The Kasner-scalar event system K_{d,m} at the base point (a, p, v) (p, v on the Kasner constraint: sum p = 1, sum p^2 + (1/2) v^T G v = 1). If {@code content} is non-null,
     * chi = content / A(a) (FIXTURE uniform box content over boundary area; the CCDR scalar trigger Q99-1.1a with its content law supplied as a fixture), q_source = 1 (HARD_CORE, Q99-3.7.1a).
     * {@code transport}: per-stage (f_i, gamma_i) pairs (FIXTURE) or null for f = 0, gamma = 1.
     */
    public static ConstrainedEvolutionSystem kasnerScalar(int d, Rational[] p, Rational[] v, Rational[][] G, Rational[] a, Rational content, Rational[] transport) {
        int n = d - 1, m = v.length; if (p.length != n || a.length != n || G.length != m) throw MathFailure.invalid("K_{d,m}: p, a of length d - 1, G m x m"); for (Rational x : a) if (x.signum() <= 0) throw MathFailure.invalid("positive extents");
        if (m > 0 && !ExactMatrices.positiveDefinite(G)) throw MathFailure.invalid("field metric G positive definite");
        int nv = 2 * n + m; List<String> vars = new ArrayList<>(); for (int i = 0; i < n; i++) vars.add("a_" + (i + 1)); for (int i = 0; i < n; i++) vars.add("h_" + (i + 1)); for (int A = 0; A < m; A++) vars.add("w_" + (A + 1));
        int[] ext = new int[n], rt = new int[n], sc = new int[m]; for (int i = 0; i < n; i++) { ext[i] = i; rt[i] = n + i; } for (int A = 0; A < m; A++) sc[A] = 2 * n + A;
        MultivariatePolynomial sigma = cst(nv, ZERO), sq = cst(nv, ZERO), kin = cst(nv, ZERO); for (int i = 0; i < n; i++) { sigma = sigma.add(var(nv, rt[i])); sq = sq.add(var(nv, rt[i]).multiply(var(nv, rt[i]))); }
        for (int A = 0; A < m; A++) for (int B = 0; B < m; B++) kin = kin.add(var(nv, sc[A]).multiply(var(nv, sc[B])).scale(G[A][B].multiply(HALF)));
        MultivariatePolynomial oneMinus = cst(nv, ONE).subtract(sigma), C = sigma.multiply(sigma).subtract(sq).subtract(kin);
        MultivariatePolynomial[] F = new MultivariatePolynomial[nv]; for (int i = 0; i < n; i++) { F[ext[i]] = var(nv, rt[i]).multiply(var(nv, ext[i])); F[rt[i]] = var(nv, rt[i]).multiply(oneMinus); } for (int A = 0; A < m; A++) F[sc[A]] = var(nv, sc[A]).multiply(oneMinus);
        Rational[][] M = ExactMatrices.zero(n + m, n + m); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) M[i][j] = (i == j ? ONE : ZERO).subtract(ONE); for (int A = 0; A < m; A++) for (int B = 0; B < m; B++) M[n + A][n + B] = G[A][B].multiply(HALF);
        Rational[] x0 = new Rational[nv]; for (int i = 0; i < n; i++) { x0[ext[i]] = a[i]; x0[rt[i]] = p[i]; } for (int A = 0; A < m; A++) x0[sc[A]] = v[A];
        ConstrainedEvolutionSystem.Builder b = ConstrainedEvolutionSystem.builder("kasner-scalar K_{" + d + "," + m + "}", d, m, vars).family("KASNER_SCALAR")
                .spatial(ext, rt, sc, gr("Bianchi-I torus T^" + n + ", extents = scale factors"))
                .constraint("sigma - 1", cst(nv, ONE).negate().add(sigma), gr("time origin t0 = 0 (sigma = t Theta = 1 is flow-invariant)"))
                .constraint("hamiltonian", C, gr("Hamiltonian constraint Theta^2 - sum H^2 - (1/2) phi'^T G phi' = 0 times t^2"))
                .field(F, cst(nv, ONE), ConstrainedEvolutionSystem.TimeForm.LOG_TIME_AUTONOMOUS, gr("Einstein-scalar equations H_i' = -Theta H_i, phi'' = -Theta phi' in s = ln t"))
                .metric(M, gr("DeWitt supermetric from the Einstein-Hilbert action on diagonal metrics; scalar block (1/2) G (C14)"), "L = (1/2) N^-1 V [sum beta_i'^2 - (sum beta_i')^2 + (1/2) phi'^T G phi'] up to sign; Hamiltonian constraint = null cone")
                .directional(null, Part.absent("DIRECTIONAL_SATURATION_DATA_ABSENT: CCDR supplies only the scalar chi_k", "Q99-1.1a", "Q99-3.7.2t"))
                .relaxation(Part.absent("RELAXATION_LAW_ABSENT: no relaxation criterion in the source", "Q99-311"))
                .nativeReset(new ConstrainedEvolutionSystem.ResetMap("R_native", Part.absent("NATIVE_RESET_ABSENT: the source gives no reset/quotient map on states", "Q99-3.7.1a"), n, null, null, null)).base(x0);
        for (int ax = 0; ax < n && d >= 5; ax++) b.reset(new ConstrainedEvolutionSystem.ResetMap("KK_CIRCLE[axis " + (ax + 1) + "]", new Part(DerivationProvenance.EXTERNAL_COMPARATOR, "EXTERNAL_COMPARATOR[" + KaluzaKleinReduction.CONDITION + "]"), n, kkJacobian(d, ax), new int[]{ax}, Collections.singletonList(kkJacobian(d, ax))));
        if (content != null) { b.chi(cst(nv, content), boxArea(nv, ext), new Part(DerivationProvenance.FIXTURE, "FIXTURE[chi = c / A(a): uniform box content c (AD-189 content law) over the boundary area; scalar trigger of Q99-1.1a]", "Q99-1.1a", "Q99-1.1b"));
            b.qSource(1, new Part(DerivationProvenance.HARD_CORE, "HARD_CORE[q_source = 1: one spatial direction per elementary event, a source assertion]", "Q99-3.7.1a")); }
        else { b.chi(null, null, Part.absent("no saturation functional (pure GR system)")); b.qSource(null, Part.absent("NOT_APPLICABLE: GR system without CCDR trigger")); }
        if (transport != null) b.contentTransport(transport, new Part(DerivationProvenance.FIXTURE, "FIXTURE[stage content transport (f_i, gamma_i)]", "Q99-311"));
        return b.build(); }
    /** Base-point Kasner data (p, v, G) of a KASNER_SCALAR system. */
    public static KaluzaKleinReduction.Carrier carrierOf(ConstrainedEvolutionSystem s) { if (!"KASNER_SCALAR".equals(s.family)) throw MathFailure.invalid("KASNER_SCALAR system required"); int n = s.n(); Rational[] p = new Rational[n], v = new Rational[s.m]; for (int i = 0; i < n; i++) p[i] = s.basePoint[s.rates[i]]; for (int A = 0; A < s.m; A++) v[A] = s.basePoint[s.scalarRates[A]];
        Rational[][] G = new Rational[s.m][s.m]; for (int A = 0; A < s.m; A++) for (int B = 0; B < s.m; B++) G[A][B] = s.kineticMetric[n + A][n + B].multiply(TWO); return new KaluzaKleinReduction.Carrier(s.d, p, v, G); }
    /** Reset image of the KK circle comparator on axis a at the base point (base on Sigma): K_{d,m} -> K_{d-1,m+1}; Einstein frame normalised at the fold, content transported. */
    public static Object[] kkPostFold(ConstrainedEvolutionSystem s, int a, List<Integer> ties) { KaluzaKleinReduction.Carrier c = carrierOf(s), c2 = KaluzaKleinReduction.reduce(c, a); int n = s.n();
        Rational[] ext = new Rational[n - 1]; for (int i = 0, k = 0; i < n; i++) if (i != a) ext[k++] = s.basePoint[s.extents[i]];
        Rational content = s.chiNum.constantPart(); Rational[] tr = s.contentTransport; Rational f = ZERO, g = ONE; Rational[] rest = null; if (tr != null && tr.length >= 2) { f = tr[0]; g = tr[1]; rest = tr.length > 2 ? Arrays.copyOfRange(tr, 2, tr.length) : null; }
        ConstrainedEvolutionSystem p = kasnerScalar(s.d - 1, c2.p, c2.v, c2.G, ext, content.multiply(ONE.subtract(f)).multiply(g), rest);
        return new Object[]{p, "KK_CIRCLE[axis " + (a + 1) + "]", ties.toString()}; }

    // ------------------------------------------------------------------------------------------------ non-autonomous proper-time form and Bianchi II
    /** Proper-time Kasner form a_i' = (p_i / t) a_i, p constant (C39 test system); variables a_1..a_n, h_1..h_n, then t. */
    public static ConstrainedEvolutionSystem properTime(Rational[] p, Rational[] a) { int n = p.length, nv = 2 * n; List<String> vars = new ArrayList<>(); for (int i = 0; i < n; i++) vars.add("a_" + (i + 1)); for (int i = 0; i < n; i++) vars.add("h_" + (i + 1));
        int[] ext = new int[n], rt = new int[n]; for (int i = 0; i < n; i++) { ext[i] = i; rt[i] = n + i; } MultivariatePolynomial[] F = new MultivariatePolynomial[nv]; for (int i = 0; i < n; i++) { F[i] = var(nv + 1, rt[i]).multiply(var(nv + 1, ext[i])); F[n + i] = cst(nv + 1, ZERO); }
        MultivariatePolynomial sigma = cst(nv, ZERO), sq = cst(nv, ZERO); for (int i = 0; i < n; i++) { sigma = sigma.add(var(nv, rt[i])); sq = sq.add(var(nv, rt[i]).multiply(var(nv, rt[i]))); }
        Rational[] x0 = new Rational[nv]; for (int i = 0; i < n; i++) { x0[i] = a[i]; x0[n + i] = p[i]; }
        return ConstrainedEvolutionSystem.builder("kasner proper-time form", n + 1, 0, vars).family("PROPER_TIME_KASNER").spatial(ext, rt, new int[0], gr("Bianchi-I torus")).constraint("sum p - 1", sigma.subtract(cst(nv, ONE)), gr("Kasner sum rule")).constraint("sum p^2 - 1", sq.subtract(cst(nv, ONE)), gr("Kasner vacuum constraint"))
                .field(F, var(nv + 1, nv), ConstrainedEvolutionSystem.TimeForm.PROPER_TIME_NONAUTONOMOUS, gr("a_i' = (p_i / t) a_i in proper time")).metric(null, Part.absent("not used"), null).chi(null, null, Part.absent("no chi"))
                .directional(null, Part.absent("none")).qSource(null, Part.absent("NOT_APPLICABLE")).relaxation(Part.absent("none")).base(x0).build(); }
    /** Bianchi II (vacuum) in Hubble-normalised variables (h_1, h_2, h_3, n): Sigma_+ = (1 - 3 h_1)/2, D = h_2 - h_3 (Sigma_- = sqrt(3) D / 2), q = 2 (Sigma_+^2 + 3 D^2 / 4). */
    public static ConstrainedEvolutionSystem bianchiII(Rational[] h, Rational nn) { int nv = 4; MultivariatePolynomial h1 = var(nv, 0), h2 = var(nv, 1), h3 = var(nv, 2), N = var(nv, 3), one = cst(nv, ONE);
        MultivariatePolynomial Sp = one.subtract(h1.scale(r(3))).scale(HALF), D = h2.subtract(h3), S2 = Sp.multiply(Sp).add(D.multiply(D).scale(r(3, 4))), q = S2.scale(TWO), twoMinusQ = cst(nv, TWO).subtract(q);
        MultivariatePolynomial Spd = twoMinusQ.multiply(Sp).negate().add(N.multiply(N).scale(r(1, 3))), Dd = twoMinusQ.multiply(D).negate(), h1d = Spd.scale(r(-2, 3)), Nd = q.subtract(Sp.scale(r(4))).multiply(N);
        MultivariatePolynomial h2d = h1d.negate().add(Dd).scale(HALF), h3d = h1d.negate().subtract(Dd).scale(HALF);
        MultivariatePolynomial con = S2.add(N.multiply(N).scale(r(1, 12))).subtract(one), sum = h1.add(h2).add(h3).subtract(one);
        Rational[] x0 = {h[0], h[1], h[2], nn};
        return ConstrainedEvolutionSystem.builder("bianchi-II (Wainwright-Hsu)", 4, 0, L("h_1", "h_2", "h_3", "n_1")).family("BIANCHI_II").spatial(null, null, new int[0], Part.absent("extents eliminated by Hubble normalisation"))
                .constraint("sum h - 1", sum, new Part(DerivationProvenance.EXTERNAL_COMPARATOR, "EXTERNAL_COMPARATOR[GR Bianchi II, Hubble-normalised]")).constraint("Gauss", con, new Part(DerivationProvenance.EXTERNAL_COMPARATOR, "EXTERNAL_COMPARATOR[Sigma^2 + n^2/12 = 1]"))
                .field(new MultivariatePolynomial[]{h1d, h2d, h3d, Nd}, one, ConstrainedEvolutionSystem.TimeForm.LOG_TIME_AUTONOMOUS, new Part(DerivationProvenance.EXTERNAL_COMPARATOR, "EXTERNAL_COMPARATOR[Wainwright-Hsu vacuum Bianchi II]"))
                .metric(null, Part.absent("not used"), null).chi(null, null, Part.absent("no chi")).directional(null, Part.absent("none")).qSource(null, Part.absent("NOT_APPLICABLE")).relaxation(Part.absent("none")).base(x0).build(); }
    /** First integral Sigma_- / (2 - Sigma_+): numerator of its Lie derivative D'(2 - Sigma_+) + D Sigma_+' lies in the constraint ideal. */
    public static mathematics.jordan.PolynomialIdealCertificates.Certificate bianchiIIFirstIntegral(ConstrainedEvolutionSystem b) { int nv = 4; MultivariatePolynomial h1 = var(nv, 0), D = var(nv, 1).subtract(var(nv, 2)), Sp = cst(nv, ONE).subtract(h1.scale(r(3))).scale(HALF);
        MultivariatePolynomial num = b.lie(D).multiply(cst(nv, TWO).subtract(Sp)).add(D.multiply(b.lie(Sp))); return mathematics.jordan.PolynomialIdealCertificates.certify(b.constraints, num); }
    /** BKL map from the Bianchi II orbit: the line through (Sigma_+, Sigma_-) = (2, 0) meets the Kasner circle again (exact rational). */
    public static Rational[] bklFromOrbit(Rational[] p) { Rational x = ONE.subtract(p[0].multiply(r(3))).multiply(HALF), y = p[1].subtract(p[2]); Rational den = x.subtract(TWO).multiply(x.subtract(TWO)).add(y.multiply(y).multiply(r(3, 4))); Rational l2 = r(3).divide(den);
        Rational x2 = TWO.add(l2.multiply(x.subtract(TWO))), y2 = l2.multiply(y); Rational p1 = ONE.subtract(x2.multiply(TWO)).divide(r(3)), s23 = ONE.subtract(p1); return new Rational[]{p1, s23.add(y2).multiply(HALF), s23.subtract(y2).multiply(HALF)}; }
    /** DeWitt reflection of the Kasner velocity p in the wall form alpha (coefficients on beta), renormalised to sum 1. */
    public static Rational[] wallReflection(Rational[] p, Rational[] alpha) { int n = p.length; Rational[][] Gi = ExactMatrices.zero(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) Gi[i][j] = (i == j ? ONE : ZERO).subtract(r(1, n - 1));
        Rational[] as = ExactMatrices.apply(Gi, alpha); Rational aa = ZERO, ap = ZERO; for (int i = 0; i < n; i++) { aa = aa.add(alpha[i].multiply(as[i])); ap = ap.add(alpha[i].multiply(p[i])); }
        Rational[] v = new Rational[n]; Rational s = ZERO; for (int i = 0; i < n; i++) { v[i] = p[i].subtract(TWO.multiply(ap).divide(aa).multiply(as[i])); s = s.add(v[i]); } for (int i = 0; i < n; i++) v[i] = v[i].divide(s); return v; }
    public static Rational[] gravWall(int n, int a, int b, int c) { Rational[] w = new Rational[n]; for (int e = 0; e < n; e++) w[e] = e == a ? TWO : (e == b || e == c) ? ZERO : ONE; return w; }
    public static boolean kasner(Rational[] p, Rational scalarEnergy) { Rational s = ZERO, q = ZERO; for (Rational x : p) { s = s.add(x); q = q.add(x.multiply(x)); } return s.equals(ONE) && q.add(scalarEnergy).equals(ONE); }

    public static ComparatorResult bkl(String op, Rational[] p) { if (p.length != 3 || !kasner(p, ZERO)) throw MathFailure.invalid("vacuum Kasner point in n = 3"); int a = 0; for (int i = 1; i < 3; i++) if (p[i].compareTo(p[a]) < 0) a = i;
        if (p[a].signum() >= 0) throw MathFailure.invalid("a negative exponent is required");
        Rational[] q = p.clone(); if (a != 0) { Rational t = q[0]; q[0] = q[a]; q[a] = t; } Rational[] bkl = {q[0].negate().divide(ONE.add(TWO.multiply(q[0]))), q[1].add(TWO.multiply(q[0])).divide(ONE.add(TWO.multiply(q[0]))), q[2].add(TWO.multiply(q[0])).divide(ONE.add(TWO.multiply(q[0])))};
        Rational[] orbit = bklFromOrbit(q), refl = wallReflection(q, new Rational[]{TWO, ZERO, ZERO}); ConstrainedEvolutionSystem b2 = bianchiII(q, ZERO); mathematics.jordan.PolynomialIdealCertificates.Certificate fi = bianchiIIFirstIntegral(b2);
        boolean eq = Arrays.equals(bkl, orbit) && Arrays.equals(bkl, refl), con = kasner(bkl, ZERO);
        return new ComparatorResult(op, DerivationProvenance.EXTERNAL_COMPARATOR, "BKL_BOUNCE[axis " + (a + 1) + " (p_a < 0): p' = " + Arrays.toString(bkl) + "; constraints preserved " + con + "; formula = Bianchi-II orbit endpoint = DeWitt wall reflection: " + eq + "; bounce (dimension unchanged)]",
                L("vacuum Bianchi II (Taub) transition, GR nonlinear comparator", "Hubble-normalised Wainwright-Hsu variables"), L(),
                CertifiedResult.c().put("p", p.clone()).put("selected_axis", a + 1).put("p_prime", bkl).put("orbit_endpoint", orbit).put("dewitt_reflection", refl).put("first_integral", fi.status).put("bianchi_II_valid", b2.isValid()).put("bianchi_II_preserved", b2.preserved()).put("dimension_removed", 0).put("event_type", "BOUNCE")
                        .put("supplies", "E2/E3 analogue for bounces (transverse wall crossing; axis = the negative exponent), not a fold").put("closes_native_arrow", false).put("explains_N_le_11", false).map(),
                CertifiedResult.h().put("constraints preserved", con).put("three routes agree", eq).put("first integral certified", fi.member).put("Bianchi II constraint preserved", b2.preserved()).map()); }
    /** General-n wall reflection check: every gravitational wall with alpha(p) < 0 maps p to a Kasner point. */
    public static Map<String, Object> wallReflectionTable(Rational[] p) { int n = p.length; List<String> rows = new ArrayList<>(); boolean ok = true; for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) for (int c = b + 1; c < n; c++) { if (b == a || c == a) continue; Rational[] w = gravWall(n, a, b, c); Rational val = ZERO; for (int i = 0; i < n; i++) val = val.add(w[i].multiply(p[i]));
            if (val.signum() >= 0) continue; Rational[] q = wallReflection(p, w); boolean k = kasner(q, ZERO); ok &= k; rows.add("wall (" + (a + 1) + ";" + (b + 1) + "," + (c + 1) + ") value " + val + " -> " + Arrays.toString(q) + (k ? " Kasner" : " NOT Kasner")); }
        Map<String, Object> o = new LinkedHashMap<>(); o.put("reflections", rows); o.put("all_land_on_kasner", ok); return o; }

    // ------------------------------------------------------------------------------------------------ H1 gauge-reduced spectrum
    public static GaugeSpectrumResult h1(String op, Rational[] p, Rational[] v, Rational[][] G) { int n = p.length, m = v.length, N = n + m; Rational se = ZERO; for (int A = 0; A < m; A++) for (int B = 0; B < m; B++) se = se.add(v[A].multiply(G[A][B]).multiply(v[B])); se = se.multiply(HALF);
        if (!kasner(p, se)) throw MathFailure.invalid("(p, v) must satisfy the Kasner-scalar constraints");
        Rational[] pv = new Rational[N]; for (int i = 0; i < n; i++) pv[i] = p[i]; for (int A = 0; A < m; A++) pv[n + A] = v[A];
        Rational[][] A = ExactMatrices.zero(N, N); for (int i = 0; i < N; i++) for (int j = 0; j < n; j++) A[i][j] = pv[i].negate(); for (int i = 0; i < N; i++) A[i][i] = A[i][i].subtract(ONE);
        Rational[][] L1 = new Rational[1][N]; for (int i = 0; i < n; i++) L1[0][i] = ONE.subtract(p[i]); for (int B = 0; B < m; B++) { Rational s = ZERO; for (int C2 = 0; C2 < m; C2++) s = s.add(v[C2].multiply(G[C2][B])); L1[0][n + B] = s.multiply(HALF).negate(); }
        List<Rational[]> e1 = ExactMatrices.nullspace(ExactMatrices.shift(A, ONE.negate()), N), e2 = ExactMatrices.nullspace(ExactMatrices.shift(A, TWO.negate()), N);
        boolean pIsE2 = e2.size() == 1 && ExactMatrices.rank(new Rational[][]{e2.get(0), pv}) == 1; Rational lp = ZERO; for (int i = 0; i < N; i++) lp = lp.add(L1[0][i].multiply(pv[i]));
        // constrained lambda = -1 modes: E1 intersect ker(L1)
        Rational[][] B = ExactMatrices.tr(ExactMatrices.rows(e1, N)); Rational[][] LB = ExactMatrices.mul(L1, B); int sphere = e1.size() - ExactMatrices.rank(LB);
        int total = sphere + (lp.signum() == 0 ? 1 : 0); boolean diag = e1.size() + e2.size() == N;
        // gauge-invariant relative variables: delta H / H_background ~ t^{lambda + 1}: sphere moves t^0 (neutral), time translation t^{-1} (pure gauge); constant delta beta = coordinate rescalings
        return new GaugeSpectrumResult(op, DerivationProvenance.SOURCE_CONDITIONAL, "NO_GO_SCOPED[homogeneous Bianchi-I" + (m > 0 ? " + " + m + " scalars" : "") + ": constrained modes = 1 time translation (p-mode, -eps p / t^2) + " + sphere + " neutral Kasner-sphere moves (c / t); constant delta beta are rescalings; physical growing modes 0 in both orientations; a fold instability, if any, is inhomogeneous, curvature-driven (walls) or nonlinear]",
                L("lapse 1, homogeneous perturbations", "linearised constraint (1 - p)^T dH - (1/2) v^T G dphi' = 0 with the common 1/t kept", "SOURCE_CONDITIONAL[GR_BULK]"), L(),
                CertifiedResult.c().put("n", n).put("m", m).put("operator", A).put("constraint_row", L1[0]).put("eigenspace_minus1_dim", e1.size()).put("eigenspace_minus2_dim", e2.size()).put("p_mode_is_minus2_eigenvector", pIsE2).put("p_mode_satisfies_constraint", lp.signum() == 0)
                        .put("time_translation", lp.signum() == 0 ? 1 : 0).put("sphere_moves", sphere).put("constrained_solution_dimension", total).put("rescalings", n).put("physical_growing_forward", 0).put("physical_growing_backward", 0).put("gauge_quotiented", true).put("diagonalisable", diag).map(),
                CertifiedResult.h().put("A diagonalisable with eigenvalues -1, -2", diag).put("p-mode = time translation", pIsE2 && lp.signum() == 0).put("sphere moves = n + m - 2", sphere == N - 2).map()); }

    // ------------------------------------------------------------------------------------------------ DeWitt metric
    public static KineticMetricResult dewitt(String op, int n, Rational[][] G) { int m = G.length; Rational[][] M = ExactMatrices.zero(n + m, n + m); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) M[i][j] = (i == j ? ONE : ZERO).subtract(ONE); for (int A = 0; A < m; A++) for (int B = 0; B < m; B++) M[n + A][n + B] = G[A][B].multiply(HALF);
        int[] in = ExactMatrices.inertia(M); int nv = n + m; MultivariatePolynomial q = cst(nv, ZERO), C = cst(nv, ZERO), sig = cst(nv, ZERO), sq = cst(nv, ZERO), kin = cst(nv, ZERO);
        for (int i = 0; i < nv; i++) for (int j = 0; j < nv; j++) q = q.add(var(nv, i).multiply(var(nv, j)).scale(M[i][j])); for (int i = 0; i < n; i++) { sig = sig.add(var(nv, i)); sq = sq.add(var(nv, i).multiply(var(nv, i))); }
        for (int A = 0; A < m; A++) for (int B = 0; B < m; B++) kin = kin.add(var(nv, n + A).multiply(var(nv, n + B)).scale(G[A][B].multiply(HALF))); C = sig.multiply(sig).subtract(sq).subtract(kin); boolean nullCone = C.add(q).isZero();
        Rational[][] Bv = ExactMatrices.zero(n, n - 1); for (int k = 0; k < n - 1; k++) { Bv[k][k] = ONE; Bv[n - 1][k] = ONE.negate(); } Rational[][] Mh = ExactMatrices.zero(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) Mh[i][j] = M[i][j];
        Rational[][] R = ExactMatrices.mul(ExactMatrices.tr(Bv), ExactMatrices.mul(Mh, Bv)); boolean euclid = ExactMatrices.positiveDefinite(R); boolean s98 = ExactMatrices.eq(R, OccupancyHessianAnalysis.tangentGram(n));
        return new KineticMetricResult(op, DerivationProvenance.SOURCE_CONDITIONAL, "DEWITT[signature (" + in[0] + "," + in[1] + "," + in[2] + ") Lorentzian; Hamiltonian constraint = -(null cone form): " + nullCone + "; volume-preserving restriction Euclidean: " + euclid + "; S98 log-extent Gram = DeWitt restriction exactly: " + s98 + " -> relabel SOURCE_CONDITIONAL[GR_BULK]; native metric NATIVE_ROUTE_UNDERDETERMINED]",
                L("Einstein-Hilbert action on diagonal metrics g = diag(e^{2 beta_i}): kinetic term proportional to sum beta_i'^2 - (sum beta_i')^2 (+ (1/2) phi'^T G phi')", "SOURCE_CONDITIONAL[GR_BULK]"), L(),
                CertifiedResult.c().put("n", n).put("m", m).put("metric", M).put("signature", in).put("metric_provenance", "SOURCE_CONDITIONAL[GR_BULK]").put("constraint_is_null_cone", nullCone).put("volume_preserving_gram", R).put("volume_preserving_euclidean", euclid).put("equals_S98_tangentGram", s98)
                        .put("S98_relabel", s98 ? "DECLARED_COMPARATOR -> SOURCE_CONDITIONAL[GR_BULK]" : "NO_RELABEL").put("native_metric", "NATIVE_ROUTE_UNDERDETERMINED").put("forced_positive", false).map(),
                CertifiedResult.h().put("Lorentzian", in[1] == 1 && in[2] == 0).put("C = -G(h,h)", nullCone).put("restriction positive definite", euclid).map()); }

    // ------------------------------------------------------------------------------------------------ billiards, quiescence, KK landing
    public static Rational minWall(Rational[] p) { Rational best = null; int n = p.length; for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) for (int c = b + 1; c < n; c++) { if (b == a || c == a) continue; Rational w = ONE.add(p[a]).subtract(p[b]).subtract(p[c]); if (best == null || w.compareTo(best) < 0) best = w; } return best; }
    public static ComparatorResult billiard(String op, Rational[] witness) { int n = witness.length, D = n + 1; boolean k = kasner(witness, ZERO); Rational w = minWall(witness); boolean stable = k && w.signum() > 0;
        return new ComparatorResult(op, DerivationProvenance.EXTERNAL_THEOREM, "BILLIARD[D = " + D + ": witness " + (stable ? "STABLE (min gravitational wall " + w + " > 0)" : "not stable (min wall " + w + ")") + "; D <= 10: no stable vacuum Kasner point (Demaret-Henneaux-Spindel, EXTERNAL_THEOREM); FIREWALL: not an explanation of N <= 11]",
                L("vacuum pure gravity, symmetry walls beta_b - beta_a, gravitational walls alpha_abc = 2 beta_a + sum_{e not in {a,b,c}} beta_e; on Kasner alpha_abc = 1 + p_a - p_b - p_c", "D <= 10 non-existence quoted with its hypotheses (vacuum, diagonal, no p-forms)"), L("Q99-729"),
                CertifiedResult.c().put("D", D).put("witness", witness.clone()).put("on_kasner", k).put("min_wall", w).put("stable", stable).put("walls_checked", n * (n - 1) * (n - 2) / 2).put("D_le_10", "EXTERNAL_THEOREM[Demaret-Henneaux-Spindel 1985: no stable Kasner region for D <= 10 vacuum]")
                        .put("firewall", "the D = 11 threshold coincides numerically with the CCDR bound N <= 11 (Q99-729); no inference is drawn").put("closes_native_arrow", false).put("explains_N_le_11", false).map(),
                CertifiedResult.h().put("witness on Kasner", k).put("all walls positive", w.signum() > 0).map()); }
    public static Map<String, Object> quiescence(int d) { int n = d - 1; Rational[] p = new Rational[n]; Arrays.fill(p, r(1, n)); Rational S = ONE.subtract(r(1, n)); Rational w = minWall(p); Map<String, Object> o = new LinkedHashMap<>();
        o.put("d", d); o.put("isotropic_point", Arrays.asList(p)); o.put("scalar_energy", S); o.put("min_wall", w); o.put("quiescent", w.signum() > 0 && kasner(p, S)); o.put("provenance", "EXTERNAL_COMPARATOR[Andersson-Rendall (d = 4 scalar / stiff fluid); minimally coupled massless scalars: walls 1 + p_a - p_b - p_c with sum p^2 = 1 - S < 1]");
        o.put("truncation_caveat", "KK-reduced theories carry KK-vector (electric) walls absent from the truncated sector; quiescence after a fold holds only in the truncated sector"); return o; }
    public static Map<String, Object> kkLanding(KaluzaKleinReduction.Carrier c, int a) { KaluzaKleinReduction.Carrier c2 = KaluzaKleinReduction.reduce(c, a); boolean allPos = true, region = true; for (Rational x : c2.p) if (x.signum() <= 0) allPos = false;
        for (int i = 0; i < c.n(); i++) if (i != a && c.p[i].compareTo(c.p[a].negate().divide(r(c.d - 3))) <= 0) region = false; Map<String, Object> o = new LinkedHashMap<>(); o.put("d", c.d); o.put("axis", a + 1); o.put("p_out", Arrays.asList(c2.p)); o.put("all_positive_out", allPos); o.put("region_condition", region); o.put("equivalence_holds", allPos == region);
        o.put("proof", "p'_i = ((d - 3) p_i + p_a) / (d - 3 + p_a) with d - 3 + p_a > 0 (constraint), so p'_i > 0 iff p_i > -p_a / (d - 3)"); return o; }
    /** W1(n) = ((2 - n)/n, 2/n, ..., 2/n): vacuum Kasner with a unique negative axis. */
    public static Rational[] w1(int n) { Rational[] p = new Rational[n]; Arrays.fill(p, r(2, n)); p[0] = r(2 - n, n); return p; }

    // ------------------------------------------------------------------------------------------------ direct T^q versus sequential
    public static Map<String, Object> directVsSequential(KaluzaKleinReduction.Carrier c, int[] axes) { int d = c.d, q = axes.length; if (q < 1 || q > d - 4) throw MathFailure.invalid("1 <= q <= d - 4");
        KaluzaKleinReduction.Carrier s = c; List<Integer> remaining = new ArrayList<>(); for (int i = 0; i < c.n(); i++) remaining.add(i); for (int k = 0; k < q; k++) { int idx = remaining.indexOf(axes[k]); s = KaluzaKleinReduction.reduce(s, idx); remaining.remove(idx); }
        int dp = d - q; Rational sumA = ZERO; for (int a : axes) sumA = sumA.add(c.p[a]); Rational[] direct = new Rational[remaining.size()]; for (int k = 0; k < direct.length; k++) direct[k] = r(dp - 2).multiply(c.p[remaining.get(k)]).add(sumA).divide(r(dp - 2).add(sumA));
        boolean expEq = Arrays.equals(direct, s.p); int m = c.m(); Rational[][] Gseq = ExactMatrices.zero(q, q); for (int k = 0; k < q; k++) Gseq[k][k] = s.G[m + k][m + k];
        Rational[][] T = ExactMatrices.id(q); for (int j = 0; j < q; j++) for (int i = 0; i < j; i++) { Rational f = r(1, d - 3 - i); for (int l = 0; l < q; l++) T[j][l] = T[j][l].add(f.multiply(T[i][l])); }
        Rational[][] Gdir = ExactMatrices.zero(q, q); for (int a = 0; a < q; a++) for (int b = 0; b < q; b++) Gdir[a][b] = TWO.multiply((a == b ? ONE : ZERO).add(r(1, dp - 2)));
        boolean metricEq = ExactMatrices.eq(ExactMatrices.mul(ExactMatrices.tr(T), ExactMatrices.mul(Gseq, T)), Gdir);
        Map<String, Object> o = new LinkedHashMap<>(); o.put("d", d); o.put("q", q); o.put("sequential_p", Arrays.asList(s.p)); o.put("direct_p", Arrays.asList(direct)); o.put("exponents_equal", expEq); o.put("sequential_radion_metric", Gseq); o.put("direct_radion_metric", Gdir); o.put("field_redefinition", T); o.put("metrics_equal_after_redefinition", metricEq);
        o.put("vectors", q); o.put("axions_sequential", q * (q - 1) / 2); o.put("offdiagonal_moduli_direct", q * (q - 1) / 2); o.put("truncation", "diagonal truncation (vectors and off-diagonal moduli zero) consistent: fixed set of the Z2^q reflections x_a -> -x_a");
        o.put("sequential_carrier_valid", s.valid()); return o; }

    // ------------------------------------------------------------------------------------------------ G1 genericity, G2 tie orbit
    public static GenericityResult genericity(String op, KaluzaKleinReduction.Carrier c) { int n = c.n(); List<String> ties = new ArrayList<>(); for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) if (c.p[i].equals(c.p[j])) ties.add((i + 1) + "=" + (j + 1));
        return new GenericityResult(op, DerivationProvenance.CONDITIONAL, "GENERICITY[tie locus {p_a = p_b} (and equal extents at the trigger) is a proper algebraic subset of C_D, invariant under the flow (rates constant on C_D); generic data have a unique shortest axis; supports, never derives, q = 1; ties at this point " + ties + "]",
                L("flow-invariant tie strata", "measure-zero simultaneity is not a derivation of q_event = 1 (C31)"), L(), CertifiedResult.c().put("ties", ties).put("derives_q_event", false).put("selection_rule", false).put("flow_invariant", true).map(), CertifiedResult.h().put("tie locus proper", n >= 2).map()); }
    public static TieOrbitResult tieOrbit(String op, KaluzaKleinReduction.Carrier c) { int n = c.n(); int checked = 0, iso = 0, fail = 0; List<String> rows = new ArrayList<>();
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) { if (!c.p[i].equals(c.p[j]) || c.d < 5) continue; checked++; KaluzaKleinReduction.Carrier a = KaluzaKleinReduction.reduce(c, i), b = KaluzaKleinReduction.reduce(c, j);
            Rational[] pa = a.p.clone(), pb = b.p.clone(); Arrays.sort(pa); Arrays.sort(pb); boolean same = Arrays.equals(pa, pb) && Arrays.equals(a.v, b.v) && ExactMatrices.eq(a.G, b.G); if (same) iso++; else fail++; rows.add("axes " + (i + 1) + "," + (j + 1) + ": post-fold carriers " + (same ? "isometric (permutation)" : "DIFFER")); }
        return new TieOrbitResult(op, DerivationProvenance.CONDITIONAL, "TIE_ORBIT[" + checked + " tied pairs; isometric " + iso + "; failing " + fail + ": the post-fold state is unique up to isometry, so a tie does not need a selection rule; G2 is not a selection rule]",
                L("S_m tie: equal exponents (equal extents at the trigger assumed for the conditional SHORTEST_AT_TRIGGER branch)"), L(), CertifiedResult.c().put("rows", rows).put("ties_checked", checked).put("ties_isometric", iso).put("ties_failing", fail).put("selection_rule", false).map(), CertifiedResult.h().put("all tied folds isometric", fail == 0).map()); }

    /** Session 99 (T7936-T7940): typed wrapper of the map-valued comparator records (quiescence, KK landing) as EXTERNAL_COMPARATOR results; never closes a native arrow. */
    public static ComparatorResult comparator(String op, String label, Map<String, Object> rec) { if (rec == null || rec.isEmpty()) throw MathFailure.invalid("comparator record required");
        return new ComparatorResult(op, DerivationProvenance.EXTERNAL_COMPARATOR, label + "[" + show(rec) + "]", Arrays.asList("GR_BULK comparator (EXTERNAL_COMPARATOR, truncated sector)"), Collections.emptyList(),
                CertifiedResult.c().putAll(rec).put("closes_native_arrow", false).put("explains_N_le_11", false).map(), CertifiedResult.h().map()); }
    /** Deterministic rendering of a comparator record (arrays rendered element-wise, never by identity). */
    static String show(Map<String, Object> rec) { StringBuilder b = new StringBuilder("{"); for (Map.Entry<String, Object> e : rec.entrySet()) { if (b.length() > 1) b.append(", "); Object x = e.getValue();
            b.append(e.getKey()).append('=').append(x instanceof Object[] ? Arrays.deepToString((Object[]) x) : String.valueOf(x)); } return b.append('}').toString(); }
}
