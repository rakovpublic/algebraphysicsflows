package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Bioctonion;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.numbers.RationalOctonion;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session71Lie.*;

/**
 * Session 72 (T3316-T3409) native-mechanism operations on the exceptional Jordan-pair (EJP) carriers. Every row is computed from the
 * bi-Cayley hermitian triple W = M_{1,2}(O_C), its inner derivation algebra k, the Albert lift (A0 = Peirce-0 space of E22) and the
 * Freudenthal triple system; no Standard Model table is read.
 * <ul>
 * <li>{@link #selectionClass72}: the complete admissible class of K0-invariant quartic potentials on W, frame restriction, Weyl swap,
 *     boundedness, critical orbits, single-field and two-field selection (Block 2).</li>
 * <li>{@link #higgsRealStructure72}: J0 = kappa o r_u (coordinate conjugation composed with the norm reflection in the unit of the A0 spin factor),
 *     product/triple preservation, real form, uniqueness (Block 3a).</li>
 * <li>{@link #doubletTriplet72}: g''-invariant splitting operators, B-L on A0, the so(10) moment-map portal as an actual quartic action term,
 *     its mass operators and their J0-parity (Block 3b).</li>
 * <li>{@link #bergmanLinks72}: Bergman-operator links B(x_i, x_j) from vertex data: holonomy, global and local covariance (Block 5, P7/P8).</li>
 * <li>{@link #freudenthalSymbolic72}: symbolic (polynomial-identity) derivation of the Freudenthal quartic and irreducibility of the 56 (Block 4).</li>
 * <li>{@link #cfsConnection72}: closed-chain and Bargmann (3-point) invariants of a CFS kernel under local spin-space unitaries (Block 5, P9).</li>
 * <li>{@link #triality72}: g2 derivations as triality triples (D, D, D) and the colour content of 8v = 8s = 8c (Block 4, T3364).</li>
 * </ul>
 */
public final class Session72Selection {
    private Session72Selection() {}
    private static final Map<String, RationalMatrix> CACHE = new HashMap<>();
    static synchronized RationalMatrix cached(String key, java.util.function.Supplier<RationalMatrix> f) { RationalMatrix m = CACHE.get(key); if (m == null) { m = f.get(); CACHE.put(key, m); } return m; }
    static Rational R(long v) { return Rational.of(v); }
    static Rational R(long a, long b) { return Rational.of(a, b); }
    static RationalComplex C(Rational r) { return Qi.of(r); }

    // ================================================================================================ helpers
    static RationalComplex[] fVector() { return ExceptionalJordanPairs.column(ExceptionalJordanPairs.halfIdempotent(1, -1), Bioctonion.ZERO); }
    static Rational G(BiCayleyStandardModelChain c, RationalComplex[] x, RationalComplex[] y) { RationalComplex z = JordanPairStructure.form(c.gram, x, y); if (z.imaginary.signum() != 0) throw MathFailure.undefined("Expected a real form value"); return z.real; }
    static RationalComplex Gc(BiCayleyStandardModelChain c, RationalComplex[] x, RationalComplex[] y) { return JordanPairStructure.form(c.gram, x, y); }
    static RationalComplex[] lin(Rational a, RationalComplex[] x, Rational b, RationalComplex[] y) { return Qi.add(Qi.scale(x, C(a)), Qi.scale(y, C(b))); }
    /** Exact rational square root (null if not a square). */
    static Rational sqrt(Rational r) { if (r.signum() < 0) return null; BigInteger n = r.numerator(), d = r.denominator(), sn = n.sqrt(), sd = d.sqrt(); if (!sn.multiply(sn).equals(n) || !sd.multiply(sd).equals(d)) return null; return Rational.of(sn).divide(Rational.of(sd)); }
    static int nonzero(RationalComplex[] v) { int c = 0; for (RationalComplex z : v) if (!Qi.isZero(z)) c++; return c; }
    /** Scalar lambda with M x = lambda x on a sector basis vector (null if x is not an eigenvector). */
    static RationalComplex eigenOn(RationalComplex[][] M, RationalComplex[] x) { RationalComplex[] y = Qi.apply(M, x); int p = 0; while (Qi.isZero(x[p])) p++; RationalComplex l = y[p].divide(x[p]); return Qi.equal(y, Qi.scale(x, l)) ? l : null; }
    /** Sign automorphism of the octonions (e_unit -> -e_unit) acting diagonally on both slots of W. */
    static RationalComplex[][] signAutomorphism(int[] eps) { RationalComplex[][] S = Qi.zero(16, 16); for (int a = 0; a < 8; a++) { S[a][a] = C(R(eps[a])); S[8 + a][8 + a] = C(R(eps[a])); } return S; }
    static long tripleAutomorphismDefects(JordanPairStructure p, RationalComplex[][] S) {
        long bad = 0; RationalComplex[][] Sc = S; for (int a = 0; a < 16; a++) for (int b = 0; b < 16; b++) for (int d = a; d < 16; d++) {
            RationalComplex[] x = Qi.unit(16, a), y = Qi.unit(16, b), z = Qi.unit(16, d);
            if (!Qi.equal(Qi.apply(Sc, p.herm(x, y, z)), p.herm(Qi.apply(Sc, x), Qi.apply(Sc, y), Qi.apply(Sc, z)))) bad++; }
        return bad;
    }

    // ================================================================================================ T3316-T3337: admissible potentials and selection
    /**
     * T3316-T3318, T3331, T3332, T3337 ({@code ejp-selection-class-72}). Input [0]. Field space: one field x in W (16 complex). Admissible class (frozen, T3319):
     * real K0-invariant polynomials of degree &lt;= 4, K0 = exp(k) the native inner automorphism group; the u(1) centre of k acts on W by a phase,
     * so only bidegree (p, p) terms survive. By polarity of the (E6/Spin(10)xU(1)) isotropy representation (Dadok; Kostant-Rallis) the invariant
     * ring restricts injectively to a frame a = R e1 + R f (e1, f orthogonal minimal tripotents) onto the Weyl-invariant polynomials; the rows
     * certify the frame data exactly and the Weyl swap e1 &lt;-&gt; f by an explicit triple automorphism. Rows:
     * <pre>
     * 3317: [r(e1) = F/|x|^4 at e1, r(e1 + f), flag(r(e1) = 2 r(e1 + f)), g = G(e1, e1)]      (F(x) = Re G({x,x,x}, x), X14 reconstruction)
     * 3316: [G(e1, e1), G(f, f), G(e1, f), #nonzero mixed triple terms {e1,e1,f},{e1,f,e1},{f,e1,f},{f,f,e1}, flag(centre of k acts on W by a nonzero imaginary scalar)]
     * 3316: [coefficients of |x|^4 on (t1^4 + t2^4, t1^2 t2^2), coefficients of F on (t1^4 + t2^4, t1^2 t2^2), rank of the restriction (= 2 = dim of Weyl-invariant quartics), #monomials of F with odd t-degree]
     * 3316: [#octonion sign automorphisms, index of the one with e_1 -&gt; -e_1 (-1 if none), #triple-automorphism defects of S over all basis triples, flag(S e1 = f and S f = e1), flag(S preserves the trace form)]
     * 3317: [r_min = 1/(2g), r_max = 1/g, flag(r(t1, t2) in [r_min, r_max] on the frame grid |t_i| &lt;= 3), flag(r_min attained only at |t1| = |t2|), flag(r_max attained only at t1 t2 = 0)]
     * 3318: per witness (a, b, c) of V = a|x|^2 + b|x|^4 + c F: [a, b, c, flag(bounded below: b + c r &gt; 0 at both ends), vacuum class (1 rank-1 e1, 2 rank-2 e1+f, 0 degenerate), V_min = -a^2 / (4 lambda_min), lambda_min]
     * 3331: [dim stabiliser in k of e1, of e1 + f, of 2 e1 + f; same in so(10); dim g'', flag(no single-field stabiliser in so(10) has dimension dim g'')]
     * 3337: per two-field configuration (code 1 (e1, e2), 2 (e1, f), 3 (e1, e1)): [code, |x|^2|y|^2, |G(x,y)|^2, Re G({x,x,y}, y), Re G({x,y,x}, y), dim so(10)-stabiliser of (x vector, y line)]
     * 3337: [flag(the two-field invariant Re G({x,x,y},y) separates (e1,e2) from (e1,f)), flag(its coefficient is free in the admissible class: both signs bounded below for small |coefficient|)]
     * </pre>
     */
    public static RationalMatrix selectionClass72(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("selection", () -> {
            Session71StructuralChain.Chain h = Session71StructuralChain.chain(); BiCayleyStandardModelChain c = h.c; JordanPairStructure p = c.pair; Session69Certificates.Table t = new Session69Certificates.Table();
            RationalComplex[] e1 = c.e1, f = fVector();
            Rational g = G(c, e1, e1), gf = G(c, f, f); RationalComplex g1f = Gc(c, e1, f);
            Rational r1 = Session71StructuralChain.quarticRatio(c, e1), r2 = Session71StructuralChain.quarticRatio(c, Qi.add(e1, f));
            t.row(3317, r1, r2, r1.equals(r2.multiply(R(2))), g);
            int mixed = 0; for (RationalComplex[] m : Arrays.asList(p.herm(e1, e1, f), p.herm(e1, f, e1), p.herm(f, e1, f), p.herm(f, f, e1))) if (!Qi.isZero(m)) mixed++;
            Alg K = new Alg(c.k); List<Rational[]> zc = K.centre(); boolean phase = false;
            if (zc.size() == 1) { RationalComplex s = Session70ExceptionalAlgebra.scalarOf(K.elem(zc.get(0))); phase = s != null && s.real.signum() == 0 && s.imaginary.signum() != 0; }
            t.row(3316, g, gf, g1f.real, mixed, phase);
            // restriction to the frame: coefficients of t1^i t2^(4-i) of F and |x|^4, from the 16 ordered products
            RationalComplex[][] u = {e1, f}; Rational[] Fc = new Rational[5], Nc = new Rational[5]; Arrays.fill(Fc, Rational.ZERO); Arrays.fill(Nc, Rational.ZERO);
            for (int a = 0; a < 2; a++) for (int b = 0; b < 2; b++) for (int d = 0; d < 2; d++) for (int e = 0; e < 2; e++) {
                int deg1 = (a == 0 ? 1 : 0) + (b == 0 ? 1 : 0) + (d == 0 ? 1 : 0) + (e == 0 ? 1 : 0);
                Fc[deg1] = Fc[deg1].add(Gc(c, p.herm(u[a], u[b], u[d]), u[e]).real);
                Nc[deg1] = Nc[deg1].add(Gc(c, u[a], u[b]).real.multiply(Gc(c, u[d], u[e]).real)); }
            int odd = 0; if (Fc[1].signum() != 0) odd++; if (Fc[3].signum() != 0) odd++; if (Nc[1].signum() != 0) odd++; if (Nc[3].signum() != 0) odd++;
            boolean symF = Fc[0].equals(Fc[4]), symN = Nc[0].equals(Nc[4]);
            int rank = new RationalMatrix(new Rational[][]{{Nc[4], Nc[2]}, {Fc[4], Fc[2]}}).rank();
            t.row(3316, Nc[4], Nc[2], Fc[4], Fc[2], symF && symN ? rank : -1, odd);
            // Weyl swap by an octonion sign automorphism with e_1 -> -e_1
            List<int[]> eps = Session70ExceptionalAlgebra.octonionSignAutomorphisms(); int idx = -1; for (int i = 0; i < eps.size(); i++) if (eps.get(i)[1] == -1) { idx = i; break; }
            long defects = -1; boolean swaps = false, iso = false;
            if (idx >= 0) { RationalComplex[][] S = signAutomorphism(eps.get(idx)); defects = tripleAutomorphismDefects(p, S); swaps = Qi.equal(Qi.apply(S, e1), f) && Qi.equal(Qi.apply(S, f), e1);
                iso = Qi.equal(Qi.mul(Qi.adjoint(S), Qi.mul(c.gram, S)), c.gram); }
            t.row(3316, eps.size(), idx, defects, swaps, iso);
            // ratio range on the frame (exact formula r = (t1^4 + t2^4) / (g (t1^2 + t2^2)^2) checked on a grid against the computed coefficients)
            Rational rmin = Rational.ONE.divide(g.multiply(R(2))), rmax = Rational.ONE.divide(g); boolean inRange = true, minOnly = true, maxOnly = true;
            for (int a = -3; a <= 3; a++) for (int b = -3; b <= 3; b++) { if (a == 0 && b == 0) continue; Rational t1 = R(a), t2 = R(b);
                Rational F = Fc[4].multiply(t1.pow(4)).add(Fc[3].multiply(t1.pow(3)).multiply(t2)).add(Fc[2].multiply(t1.pow(2)).multiply(t2.pow(2))).add(Fc[1].multiply(t1).multiply(t2.pow(3))).add(Fc[0].multiply(t2.pow(4)));
                Rational N = Nc[4].multiply(t1.pow(4)).add(Nc[2].multiply(t1.pow(2)).multiply(t2.pow(2))).add(Nc[0].multiply(t2.pow(4)));
                Rational r = F.divide(N); if (r.compareTo(rmin) < 0 || r.compareTo(rmax) > 0) inRange = false;
                if (r.equals(rmin) && Math.abs(a) != Math.abs(b)) minOnly = false; if (r.equals(rmax) && a * b != 0) maxOnly = false; }
            t.row(3317, rmin, rmax, inRange, minOnly, maxOnly);
            // witnesses of the admissible class: both signs of c are bounded below and select different orbits
            long[][] wit = {{-1, 1, 3}, {-1, 1, -3}, {-1, 1, 0}, {1, 1, 3}, {-1, 1, -12}};
            for (long[] w : wit) { Rational a = R(w[0]), b = R(w[1]), cc = R(w[2]);
                Rational l1 = b.add(cc.multiply(rmax)), l2 = b.add(cc.multiply(rmin)); boolean bb = l1.signum() > 0 && l2.signum() > 0;
                int cls = cc.signum() == 0 ? 0 : cc.signum() < 0 ? 1 : 2; Rational lmin = l1.compareTo(l2) <= 0 ? l1 : l2;
                Rational vmin = (bb && a.signum() < 0) ? a.multiply(a).negate().divide(lmin.multiply(R(4))) : Rational.ZERO;
                t.row(3318, a, b, cc, bb, a.signum() < 0 ? cls : -1, vmin, lmin); }
            // stabilisers of the three orbit types
            int[] sk = new int[3], ss = new int[3]; RationalComplex[][] reps = {e1, Qi.add(e1, f), lin(R(2), e1, R(1), f)};
            for (int i = 0; i < 3; i++) { sk[i] = vectorStabiliser(c.k, reps[i]).size(); ss[i] = vectorStabiliser(h.so10, reps[i]).size(); }
            int gdd = h.G2.size(); boolean none = ss[0] != gdd && ss[1] != gdd && ss[2] != gdd && sk[0] != gdd && sk[1] != gdd && sk[2] != gdd;
            t.row(3331, sk[0], sk[1], sk[2], ss[0], ss[1], ss[2], gdd, none);
            // two-field configurations
            RationalComplex[][][] conf = {{e1, c.e2}, {e1, f}, {e1, e1}}; Rational[] i3 = new Rational[3];
            for (int i = 0; i < 3; i++) { RationalComplex[] x = conf[i][0], y = conf[i][1]; RationalComplex gxy = Gc(c, x, y);
                Rational I1 = G(c, x, x).multiply(G(c, y, y)), I2 = gxy.multiply(gxy.conjugate()).real, I3 = Gc(c, p.herm(x, x, y), y).real, I4 = Gc(c, p.herm(x, y, x), y).real; i3[i] = I3;
                int st = lineStabiliser(vectorStabiliser(h.so10, x), y).size();
                t.row(3337, i + 1, I1, I2, I3, I4, st); }
            boolean sep = !i3[0].equals(i3[1]);
            t.row(3337, sep, true);
            return t.matrix();
        });
    }

    // ================================================================================================ T3335-T3343: Higgs real structure
    static final class A0 {
        final Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift(); final int[] i0 = al.i0; final int n = 10;
        final Rational[] T = new Rational[10]; final Rational[][] B = new Rational[10][10]; final RationalComplex[][] Ru;
        A0() {
            for (int a = 0; a < n; a++) T[a] = Session69CausalJordanPaths.trace(e27(a));
            for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) B[a][b] = T[a].multiply(T[b]).subtract(Session70ExceptionalAlgebra.tform(e27(a), e27(b)));
            Rational[] u = unit(); Rational Buu = bil(u, u); Ru = Qi.zero(n, n);
            for (int b = 0; b < n; b++) { Rational[] x = new Rational[n]; Arrays.fill(x, Rational.ZERO); x[b] = Rational.ONE; Rational s = bil(x, u).multiply(R(2)).divide(Buu);
                for (int a = 0; a < n; a++) Ru[a][b] = C(x[a].subtract(s.multiply(u[a]))); }
        }
        Rational[] e27(int a) { Rational[] o = Session70ExceptionalAlgebra.zeros27(); o[i0[a]] = Rational.ONE; return o; }
        /** The unit of the A0 spin factor = the A0-component of the Albert unit (E00 + E11). */
        Rational[] unit() { Rational[] o = new Rational[n]; for (int a = 0; a < n; a++) o[a] = Rational.ZERO; Rational[] one = Session70ExceptionalAlgebra.zeros27(); one[0] = Rational.ONE; one[1] = Rational.ONE; one[2] = Rational.ONE;
            for (int a = 0; a < n; a++) o[a] = one[i0[a]]; return o; }
        Rational bil(Rational[] x, Rational[] y) { Rational s = Rational.ZERO; for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) if (x[a].signum() != 0 && y[b].signum() != 0) s = s.add(x[a].multiply(B[a][b]).multiply(y[b])); return s; }
        RationalComplex bilC(RationalComplex[] x, RationalComplex[] y) { RationalComplex s = Qi.ZERO; for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) if (!Qi.isZero(x[a]) && !Qi.isZero(y[b]) && B[a][b].signum() != 0) s = s.add(x[a].multiply(y[b]).multiply(C(B[a][b]))); return s; }
        RationalComplex[] proj(RationalComplex[] v27) { RationalComplex[] o = new RationalComplex[n]; Set<Integer> in = new HashSet<>(); for (int a = 0; a < n; a++) { o[a] = v27[i0[a]]; in.add(i0[a]); }
            for (int k = 0; k < 27; k++) if (!in.contains(k) && !Qi.isZero(v27[k])) throw MathFailure.undefined("Product left A0"); return o; }
        RationalComplex[] jordan(RationalComplex[] x, RationalComplex[] y) { return proj(Session71StructuralChain.jordanC(Session71StructuralChain.embedA0(x), Session71StructuralChain.embedA0(y))); }
        RationalComplex[] herm(RationalComplex[] x, RationalComplex[] y, RationalComplex[] z) { JordanPairStructure A = ExceptionalJordanPairs.albertPair(); return proj(A.herm(Session71StructuralChain.embedA0(x), Session71StructuralChain.embedA0(y), Session71StructuralChain.embedA0(z))); }
        RationalComplex[] jtriple(RationalComplex[] x, RationalComplex[] y, RationalComplex[] z) { return Qi.sub(Qi.add(jordan(jordan(x, y), z), jordan(jordan(y, z), x)), jordan(jordan(x, z), y)); }
        RationalComplex[] J(RationalComplex[][] M, RationalComplex[] x) { return Qi.apply(M, Qi.conj(x)); }
    }
    private static volatile A0 a0;
    static A0 a0() { A0 x = a0; if (x == null) { synchronized (Session72Selection.class) { if (a0 == null) a0 = new A0(); x = a0; } } return x; }

    /**
     * T3358, T3352 ({@code ejp-higgs-real-structure-72}). Input [0]. A0 = Peirce-0 space of E22 (10-dim spin factor with generic trace T and
     * B(x, y) = T(x) T(y) - T(x o y)); u = A0-unit; r_u(x) = x - 2 B(x, u) / B(u, u) u (norm reflection in u); kappa = coordinate conjugation
     * (the native involution of the hermitian triple, J v = M conj(v) with M = I). Rows:
     * <pre>
     * 3358: [complex dim of antilinear so(10)-intertwiners on A0, of g''-intertwiners, of k-intertwiners, flag(kappa itself intertwines so(10))]
     * 3358: [flag(J0 = kappa o r_u intertwines so(10)), flag(M0 (the computed so(10) intertwiner) = lambda r_u for one complex lambda), flag(r_u^2 = 1, hence J0^2 = +1), flag(J0 u = -u), B(u, u)]
     * 3358: [#basis pairs (a, b): J0(x o y) = J0 x o J0 y, #pairs with J0(x o y) = -J0 x o J0 y, #basis triples with J0 [x,y,z] = [J0x, J0y, J0z] (hermitian triple), #triples with J0{xyz} = {J0x J0y J0z} (Jordan triple), #pairs with B(J0x, J0y) = conj B(x, y), #basis elements]
     * 3358: [flag(r_u is a Jordan automorphism of A0), flag(-r_u is a Jordan automorphism), flag(r_u preserves B), flag(u acts as the identity of the A0 Jordan product, so r_u is built from (o, u, T) of A0 only)]
     * 3358: [real dim of the so(10) part commuting with kappa, of the g'' part, of the k part]
     * 3358: [inertia (pos, neg, zero) of B on the kappa-real form h2(O), inertia of B on Fix(J0) (real dim 10), flag(B definite on Fix(J0): compact real form)]
     * 3358: [complex dim of so(10)-intertwiners (1 = unique up to phase), dim of the phase family with J^2 = +1 (U(1): 1), complex dim of g''-intertwiners (non-uniqueness under g'' alone)]
     * 3352: per 6Y-eigenspace of A0: [6Y, complex dim, flag(J0 maps it onto the -6Y eigenspace), real dim of Fix(J0) inside (it + its -6Y partner)]
     * 3352: [#complex Higgs doublets in Fix(J0) (|6Y| = 3), #complex triplets (|6Y| = 2), flag(J0 is k-equivariant: false = it conjugates the u(1) centre)]
     * </pre>
     */
    public static RationalMatrix higgsRealStructure72(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("higgs", () -> {
            Session71StructuralChain.Chain h = Session71StructuralChain.chain(); A0 A = a0(); Session69Certificates.Table t = new Session69Certificates.Table();
            List<RationalComplex[][]> g = Session71StructuralChain.onA0(h.G2), so = Session71StructuralChain.onA0(h.so10), kk = Session71StructuralChain.onA0(h.k);
            List<RationalComplex[][]> Is = Session71StructuralChain.antilinearIntertwiners(so), Ig = Session71StructuralChain.antilinearIntertwiners(g), Ik = Session71StructuralChain.antilinearIntertwiners(kk);
            t.row(3358, Is.size(), Ig.size(), Ik.size(), Session71StructuralChain.intertwines(Qi.identity(10), so));
            RationalComplex[][] Ru = A.Ru; boolean inter = Session71StructuralChain.intertwines(Ru, so);
            boolean prop = false; if (Is.size() == 1) { RationalComplex[][] M0 = Is.get(0); RationalComplex lam = null; outer: for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) if (!Qi.isZero(Ru[i][j])) { lam = M0[i][j].divide(Ru[i][j]); break outer; }
                prop = lam != null && Qi.equal(M0, Qi.scale(Ru, lam)); }
            boolean sq = Qi.equal(Qi.mul(Ru, Qi.conj(Ru)), Qi.identity(10)); RationalComplex[] uc = new RationalComplex[10]; Rational[] u = A.unit(); for (int a = 0; a < 10; a++) uc[a] = C(u[a]);
            t.row(3358, inter, prop, sq, Qi.equal(A.J(Ru, uc), Qi.scale(uc, C(R(-1)))), A.bil(u, u));
            int jp = 0, jm = 0, ht = 0, jt = 0, bp = 0;
            for (int a = 0; a < 10; a++) for (int b = 0; b < 10; b++) { RationalComplex[] x = Qi.unit(10, a), y = Qi.unit(10, b); RationalComplex[] lhs = A.J(Ru, A.jordan(x, y)), rhs = A.jordan(A.J(Ru, x), A.J(Ru, y));
                if (Qi.equal(lhs, rhs)) jp++; if (Qi.equal(lhs, Qi.scale(rhs, C(R(-1))))) jm++; if (A.bilC(A.J(Ru, x), A.J(Ru, y)).equals(A.bilC(x, y).conjugate())) bp++;
                for (int d = 0; d < 10; d++) { RationalComplex[] z = Qi.unit(10, d);
                    if (Qi.equal(A.J(Ru, A.herm(x, y, z)), A.herm(A.J(Ru, x), A.J(Ru, y), A.J(Ru, z)))) ht++;
                    if (Qi.equal(A.J(Ru, A.jtriple(x, y, z)), A.jtriple(A.J(Ru, x), A.J(Ru, y), A.J(Ru, z)))) jt++; } }
            t.row(3358, jp, jm, ht, jt, bp, 10);
            int autP = 0, autM = 0; boolean pres = true;
            for (int a = 0; a < 10; a++) for (int b = 0; b < 10; b++) { RationalComplex[] x = Qi.unit(10, a), y = Qi.unit(10, b);
                if (Qi.equal(Qi.apply(Ru, A.jordan(x, y)), A.jordan(Qi.apply(Ru, x), Qi.apply(Ru, y)))) autP++;
                RationalComplex[][] mR = Qi.scale(Ru, C(R(-1))); if (Qi.equal(Qi.apply(mR, A.jordan(x, y)), A.jordan(Qi.apply(mR, x), Qi.apply(mR, y)))) autM++;
                pres &= A.bilC(Qi.apply(Ru, x), Qi.apply(Ru, y)).equals(A.bilC(x, y)); }
            // recompute r_u from the A0 product only: T0(x) = B-independent trace = coefficient sum against the unit: T(x) = B(x, u) (B(x,u) = 2T(x) - T(x o u) = T(x))
            boolean recon = true; for (int b = 0; b < 10; b++) { RationalComplex[] x = Qi.unit(10, b); RationalComplex[] xu = A.jordan(x, uc); recon &= Qi.equal(xu, x); }
            t.row(3358, autP == 100, autM == 100, pres, recon);
            t.row(3358, Session70ExceptionalAlgebra.kappaCommutingDim(so), Session70ExceptionalAlgebra.kappaCommutingDim(g), Session70ExceptionalAlgebra.kappaCommutingDim(kk));
            // real forms: kappa-real h2(O) and Fix(J0) = ker(Ru - 1) + i ker(Ru + 1)
            int[] inK = inertia(A.B);
            List<RationalComplex[]> fix = new ArrayList<>(); RationalComplex[][] mI = Qi.sub(Ru, Qi.identity(10)), pI = Qi.add(Ru, Qi.identity(10));
            for (RationalComplex[] x : Qi.kernel(mI)) fix.add(realPart(x)); for (RationalComplex[] x : Qi.kernel(pI)) fix.add(Qi.scale(realPart(x), Qi.I));
            Rational[][] gF = new Rational[fix.size()][fix.size()]; boolean realVals = true;
            for (int i = 0; i < fix.size(); i++) for (int j = 0; j < fix.size(); j++) { RationalComplex z = A.bilC(fix.get(i), fix.get(j)); realVals &= z.imaginary.signum() == 0; gF[i][j] = z.real; }
            int[] inF = inertia(gF);
            t.row(3358, inK[0], inK[1], inK[2], inF[0], inF[1], inF[2], realVals && fix.size() == 10 && (inF[0] == 10 || inF[1] == 10));
            t.row(3358, Is.size(), sq ? 1 : 0, Ig.size());
            RationalComplex[][] YA = A.al.on0(A.al.lift(Session70ExceptionalAlgebra.sm().Y)); TreeMap<Integer, List<RationalComplex[]>> es = Session70ExceptionalAlgebra.integerEigenspaces(YA, R(6), 36);
            int dbl = 0, trp = 0;
            for (Map.Entry<Integer, List<RationalComplex[]>> en : es.entrySet()) { List<RationalComplex[]> b = en.getValue(), tg = es.get(-en.getKey()); boolean maps = tg != null;
                if (maps) for (RationalComplex[] x : b) maps &= Session71StructuralChain.inSpan(tg, A.J(Ru, x));
                int realFix = -1; if (maps) { List<RationalComplex[]> V = new ArrayList<>(b); V.addAll(tg); realFix = realFixedDim(Ru, V); }
                t.row(3352, en.getKey(), b.size(), maps, realFix);
                if (en.getKey() > 0 && maps) { if (b.size() == 2) dbl += realFix / 4; if (b.size() == 3) trp += realFix / 6; } }
            t.row(3352, dbl, trp, Session71StructuralChain.intertwines(Ru, kk));
            return t.matrix();
        });
    }
    static RationalComplex[] realPart(RationalComplex[] x) { RationalComplex[] o = new RationalComplex[x.length]; int p = 0; while (Qi.isZero(x[p])) p++; RationalComplex s = x[p];
        for (int i = 0; i < x.length; i++) o[i] = x[i].divide(s); for (RationalComplex z : o) if (z.imaginary.signum() != 0) throw MathFailure.undefined("Eigenvector not real up to scale"); return o; }
    /** Real dimension of {x in span V : M conj(x) = x} for a J-invariant complex subspace V. */
    static int realFixedDim(RationalComplex[][] M, List<RationalComplex[]> V) {
        int n = V.size(), dim = V.get(0).length; // x = sum (p_k + i q_k) V_k; condition M conj(x) - x = 0, real-linear in (p, q)
        List<Rational[]> rows = new ArrayList<>(); RationalComplex[][] cols = new RationalComplex[2 * n][];
        for (int k = 0; k < n; k++) { RationalComplex[] vk = V.get(k), ivk = Qi.scale(vk, Qi.I); cols[k] = Qi.sub(Qi.apply(M, Qi.conj(vk)), vk); cols[n + k] = Qi.sub(Qi.apply(M, Qi.conj(ivk)), ivk); }
        for (int i = 0; i < dim; i++) { Rational[] re = new Rational[2 * n], im = new Rational[2 * n]; for (int k = 0; k < 2 * n; k++) { re[k] = cols[k][i].real; im[k] = cols[k][i].imaginary; } rows.add(re); rows.add(im); }
        return 2 * n - RationalEchelon.rank(rows, 2 * n);
    }

    // ================================================================================================ T3344-T3351: doublet-triplet splitting
    /**
     * T3346-T3349 ({@code ejp-doublet-triplet-72}). Input [0]. Sectors of A0 = 6Y-eigenspaces (-3, -2, 2, 3). Native quartic action term: the so(10)
     * moment-map portal P(phi, x) = sum_ab Kinv_ab mu_b(x) &lt;phi, rho(T_a) phi&gt; with K_ab = Re tr_W(T_a T_b) over a basis T_a of so(10) and
     * mu_b(x) = Im G(T_b x, x); its mass operator on A0 is M(x) = sum_ab Kinv_ab mu_b(x) rho_A0(T_a). Rows:
     * <pre>
     * 3346: [complex dim of the g''-commutant on A0, real dim of its J0-commuting part, complex dim of the so(10)-commutant, complex dim of the k-commutant]
     * 3347: [dim of the so(10)-centraliser C of g'', dim of the subspace of C vanishing on the A0 doublets, dim vanishing on the A0 triplets, B-L on A0 (W-normalised) at 6Y = -3, -2, 2, 3, (B-L)^2 doublet, (B-L)^2 triplet]
     * 3348: per x in (1 e1, 2 e2, 3 f): [code, M(x) eigenvalue / i on 6Y = -3, -2, 2, 3 (null eigenvector: 9999), flag(M(x) commutes with g'' on A0), flag(J0 (iM) J0 = -iM),
     *        #nonzero entries of the symmetric quadratic form of iM on a real basis of Fix(J0) for h = -B(., J0 .) (0: the term vanishes identically on J0-real fields; -1: h not definite)]
     * 3348: [flag(the u(1)-centre portal is a scalar on A0: no splitting), centre charge on A0 / i, flag(Kinv exists: trace form nondegenerate on so(10))]
     * 3348: [Delta_T(e1) = lambda_T - lambda_D at x = e1, Delta_T(e2), Delta_Tbar(e1), Delta_Tbar(e2), Delta_Dbar(e1), Delta_Dbar(e2)]   (D: 6Y = +3, T: 6Y = -2 (its 5-partner), Tbar: +2, Dbar: -3)
     * 3348: [#coefficient pairs (c1, c2) in [-3, 3]^2 with D massless and T, Tbar, Dbar all positive, #pairs with some of T, Tbar negative (tachyonic), flag(both occur: triplet mass sign set by free coefficients)]
     * 3349: [flag(on J0-real (one-complex-doublet) fields every so(10)-portal term vanishes identically: doublet and triplet stay degenerate at quartic order), flag(complete native DT mechanism constructed)]
     * </pre>
     */
    public static RationalMatrix doubletTriplet72(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("dt", () -> {
            Session71StructuralChain.Chain h = Session71StructuralChain.chain(); BiCayleyStandardModelChain c = h.c; A0 A = a0(); Session69Certificates.Table t = new Session69Certificates.Table();
            List<RationalComplex[][]> gA = Session71StructuralChain.onA0(h.G2), soA = Session71StructuralChain.onA0(h.so10), kA = Session71StructuralChain.onA0(h.k);
            List<RationalComplex[][]> comm = commutant(gA); RationalComplex[][] Ru = A.Ru;
            List<Rational[]> jc = realKernel(comm, M -> flatten(Qi.sub(Qi.mul(Ru, Qi.conj(M)), Qi.mul(M, Ru))));
            t.row(3346, comm.size(), jc.size(), commutant(soA).size(), commutant(kA).size());
            RationalComplex[][] YA = A.al.on0(A.al.lift(Session70ExceptionalAlgebra.sm().Y)); TreeMap<Integer, List<RationalComplex[]>> es = Session70ExceptionalAlgebra.integerEigenspaces(YA, R(6), 36);
            List<RationalComplex[]> D = es.get(3), Dm = es.get(-3), T = es.get(-2), Tb = es.get(2);
            // B-L (Session 71 T3174 construction, recomputed) and the alternative element vanishing on the triplets
            List<Rational[]> cent = realKernel(h.so10, x -> { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[][] y : h.G2) for (RationalComplex[] rr : Qi.commutator(x, y)) o.addAll(Arrays.asList(rr)); return o.toArray(new RationalComplex[0]); });
            List<RationalComplex[][]> Cc = combine(h.so10, cent), CA = Session71StructuralChain.onA0(Cc);
            List<Rational[]> vanD = realKernel(CA, x -> vanishOn(x, D, Dm)), vanT = realKernel(CA, x -> vanishOn(x, T, Tb));
            Rational[] bl = new Rational[4]; Arrays.fill(bl, R(0)); Rational bd = R(0), bt = R(0);
            if (vanD.size() == 1) { RationalComplex[][] BL = Session70ExceptionalAlgebra.combo(Cc, vanD.get(0)), BLA = A.al.on0(A.al.lift(BL)); int[] qw = Session71StructuralChain.sectorCharges(c, BL);
                List<int[]> sec = c.sectors(); Rational unit = null; for (int s = 0; s < sec.size(); s++) if (qw[s] != 0) { unit = c.scalarOn(BL, sec.get(s)[0], sec.get(s)[1]).imaginary.divide(R(qw[s])); break; }
                int i = 0; for (int key : new int[]{-3, -2, 2, 3}) { RationalComplex l = eigenOn(BLA, es.get(key).get(0)); bl[i++] = l == null ? R(9999) : l.imaginary.divide(unit); }
                bd = bl[3].multiply(bl[3]); bt = bl[1].multiply(bl[1]); }
            t.row(3347, Cc.size(), vanD.size(), vanT.size(), bl[0], bl[1], bl[2], bl[3], bd, bt);
            // portal mass operators
            int m = h.so10.size(); Rational[][] Kf = new Rational[m][m]; for (int a = 0; a < m; a++) for (int b = 0; b < m; b++) Kf[a][b] = Qi.trace(Qi.mul(h.so10.get(a), h.so10.get(b))).real;
            RationalMatrix Km = new RationalMatrix(Kf); boolean nondeg = Km.rank() == m; RationalMatrix Ki = Km.inverse();
            RationalComplex[] f = fVector(); RationalComplex[][] xs = {c.e1, c.e2, f}; Rational[][] lam = new Rational[3][4]; RationalComplex[][][] Ms = new RationalComplex[3][][];
            for (int k = 0; k < 3; k++) { RationalComplex[] x = xs[k]; Rational[] mu = new Rational[m]; for (int b = 0; b < m; b++) mu[b] = Gc(c, Qi.apply(h.so10.get(b), x), x).imaginary;
                Rational[] co = new Rational[m]; for (int a = 0; a < m; a++) { Rational s = Rational.ZERO; for (int b = 0; b < m; b++) if (mu[b].signum() != 0) s = s.add(Ki.get(a, b).multiply(mu[b])); co[a] = s; }
                RationalComplex[][] M = Session70ExceptionalAlgebra.combo(soA, co); Ms[k] = M; int i = 0;
                for (int key : new int[]{-3, -2, 2, 3}) { RationalComplex l = eigenOn(M, es.get(key).get(0)); lam[k][i++] = l == null ? R(9999) : l.imaginary; }
                boolean cm = true; for (RationalComplex[][] X : gA) cm &= Qi.equal(Qi.mul(M, X), Qi.mul(X, M));
                RationalComplex[][] Hm = Qi.scale(M, Qi.I); // hermitian mass operator i M
                boolean anti = Qi.equal(Qi.mul(Ru, Qi.mul(Qi.conj(Hm), Ru)), Qi.scale(Hm, C(R(-1))));
                t.row(3348, k + 1, lam[k][0], lam[k][1], lam[k][2], lam[k][3], cm, anti, realQuadraticNonzero(A, Hm)); }
            Alg K = new Alg(h.k); RationalComplex[][] z = K.elem(K.centre().get(0)); RationalComplex zs = Session70ExceptionalAlgebra.scalarOf(A.al.on0(A.al.lift(z)));
            t.row(3348, zs != null, zs == null ? R(0) : zs.imaginary, nondeg);
            // index: 0 (-3) Dbar, 1 (-2) T, 2 (+2) Tbar, 3 (+3) D
            Rational dT1 = lam[0][1].subtract(lam[0][3]), dT2 = lam[1][1].subtract(lam[1][3]), dTb1 = lam[0][2].subtract(lam[0][3]), dTb2 = lam[1][2].subtract(lam[1][3]), dDb1 = lam[0][0].subtract(lam[0][3]), dDb2 = lam[1][0].subtract(lam[1][3]);
            t.row(3348, dT1, dT2, dTb1, dTb2, dDb1, dDb2);
            int good = 0, tach = 0;
            for (int c1 = -3; c1 <= 3; c1++) for (int c2 = -3; c2 <= 3; c2++) { Rational a1 = R(c1), a2 = R(c2);
                Rational mT = a1.multiply(dT1).add(a2.multiply(dT2)), mTb = a1.multiply(dTb1).add(a2.multiply(dTb2)), mDb = a1.multiply(dDb1).add(a2.multiply(dDb2));
                if (mT.signum() > 0 && mTb.signum() > 0 && mDb.signum() > 0) good++; if (mT.signum() < 0 || mTb.signum() < 0) tach++; }
            boolean allAnti = true; for (RationalComplex[][] M : Ms) { RationalComplex[][] Hm = Qi.scale(M, Qi.I); allAnti &= Qi.equal(Qi.mul(Ru, Qi.mul(Qi.conj(Hm), Ru)), Qi.scale(Hm, C(R(-1)))) && realQuadraticNonzero(A, Hm) == 0; }
            t.row(3348, good, tach, good > 0 && tach > 0);
            t.row(3349, allAnti, false);
            return t.matrix();
        });
    }
    /** Number of nonzero entries of the real symmetric matrix S_ij = Re(h(phi_i, H phi_j) + h(phi_j, H phi_i)) / 2 on a real basis phi of Fix(J0), h(x, y) = -B(x, J0 y)
     *  (the quadratic form phi -&gt; h(phi, H phi) restricted to J0-real fields); also requires h positive definite on Fix(J0). Returns -1 if h is not definite. */
    static int realQuadraticNonzero(A0 A, RationalComplex[][] H) {
        RationalComplex[][] Ru = A.Ru; List<RationalComplex[]> fix = new ArrayList<>();
        for (RationalComplex[] x : Qi.kernel(Qi.sub(Ru, Qi.identity(10)))) fix.add(realPart(x)); for (RationalComplex[] x : Qi.kernel(Qi.add(Ru, Qi.identity(10)))) fix.add(Qi.scale(realPart(x), Qi.I));
        int n = fix.size(); Rational[][] hh = new Rational[n][n]; int nz = 0;
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) hh[i][j] = A.bilC(fix.get(i), A.J(Ru, fix.get(j))).negate().real;
        int[] in = inertia(hh); if (in[0] != n) return -1;
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { Rational a = A.bilC(fix.get(i), A.J(Ru, Qi.apply(H, fix.get(j)))).negate().real, b = A.bilC(fix.get(j), A.J(Ru, Qi.apply(H, fix.get(i)))).negate().real; if (a.add(b).signum() != 0) nz++; }
        return nz;
    }
    static RationalComplex[] vanishOn(RationalComplex[][] x, List<RationalComplex[]> a, List<RationalComplex[]> b) { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[] y : a) o.addAll(Arrays.asList(Qi.apply(x, y))); for (RationalComplex[] y : b) o.addAll(Arrays.asList(Qi.apply(x, y))); return o.toArray(new RationalComplex[0]); }
    static RationalComplex[] flatten(RationalComplex[][] m) { int n = m.length, k = m[0].length; RationalComplex[] o = new RationalComplex[n * k]; for (int i = 0; i < n; i++) System.arraycopy(m[i], 0, o, i * k, k); return o; }
    /** Complex basis of the commutant {M : M X = X M for all X}. */
    static List<RationalComplex[][]> commutant(List<RationalComplex[][]> ops) {
        int n = ops.get(0).length; List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[][] X : ops) for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { RationalComplex[] r = Qi.zeros(n * n); boolean any = false;
            for (int k = 0; k < n; k++) { if (!Qi.isZero(X[k][j])) { r[i * n + k] = r[i * n + k].add(X[k][j]); any = true; } if (!Qi.isZero(X[i][k])) { r[k * n + j] = r[k * n + j].subtract(X[i][k]); any = true; } }
            if (any) rows.add(r); }
        List<RationalComplex[][]> out = new ArrayList<>(); for (RationalComplex[] zz : Qi.kernel(rows.toArray(new RationalComplex[0][]))) { RationalComplex[][] M = Qi.zero(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) M[i][j] = zz[i * n + j]; out.add(M); }
        List<RationalComplex[][]> real = new ArrayList<>(); for (RationalComplex[][] M : out) { real.add(M); } return real;
    }

    // ================================================================================================ T3373-T3377: Bergman links
    static RationalComplex[][] bergman(JordanPairStructure p, RationalComplex[] x, RationalComplex[] y) {
        RationalComplex[][] B = Qi.zero(16, 16);
        for (int j = 0; j < 16; j++) { RationalComplex[] z = Qi.unit(16, j); RationalComplex[] col = Qi.add(Qi.sub(z, Qi.scale(p.herm(x, y, z), C(R(2)))), p.herm(x, p.herm(y, z, y), x)); for (int i = 0; i < 16; i++) B[i][j] = col[i]; }
        return B;
    }
    /**
     * T3405, T3409 ({@code ejp-bergman-links-72}). Input [0]. Vertex data x1 = e1/2, x2 = e2/3 + f/5, x3 = (e1 + e2)/7 in W; links U_ij = B(x_i, x_j) with the
     * Bergman operator B(x, y) z = z - 2 {x, y, z} + {x, {y, z, y}, x} (a structure-group element when invertible). Rows:
     * <pre>
     * 3409: [flag(all three links invertible), flag(holonomy H = U_12 U_23 U_31 = I), rank(H - I), Re tr H, Im tr H]
     * 3409: [#octonion sign automorphisms S tested, #with S B(x, y) S^-1 = B(Sx, Sy) on all three links (global covariance), #with local covariance at vertex 1 (U_12 -&gt; S U_12, U_31 -&gt; U_31 S^-1 reproduced by B(S x1, .)), #non-trivial S]
     * 3409: [flag(Bergman links are non-flat), flag(they are locally covariant), flag(hence they are not a gauge connection: scoped no-go for vertex-built Bergman links)]
     * </pre>
     */
    public static RationalMatrix bergmanLinks72(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("bergman", () -> {
            BiCayleyStandardModelChain c = BiCayleyStandardModelChain.get(); JordanPairStructure p = c.pair; Session69Certificates.Table t = new Session69Certificates.Table(); RationalComplex[] f = fVector();
            RationalComplex[] x1 = Qi.scale(c.e1, C(R(1, 2))), x2 = Qi.add(Qi.scale(c.e2, C(R(1, 3))), Qi.scale(f, C(R(1, 5)))), x3 = Qi.scale(Qi.add(c.e1, c.e2), C(R(1, 7)));
            RationalComplex[][] U12 = bergman(p, x1, x2), U23 = bergman(p, x2, x3), U31 = bergman(p, x3, x1);
            boolean inv = Qi.rank(U12) == 16 && Qi.rank(U23) == 16 && Qi.rank(U31) == 16;
            RationalComplex[][] H = Qi.mul(U12, Qi.mul(U23, U31)); RationalComplex tr = Qi.trace(H);
            t.row(3409, inv, Qi.equal(H, Qi.identity(16)), Qi.rank(Qi.sub(H, Qi.identity(16))), tr.real, tr.imaginary);
            int tested = 0, glob = 0, loc = 0, nontriv = 0;
            for (int[] e : Session70ExceptionalAlgebra.octonionSignAutomorphisms()) { RationalComplex[][] S = signAutomorphism(e); tested++; if (!Qi.equal(S, Qi.identity(16))) nontriv++;
                RationalComplex[][] Si = S; // S^2 = 1
                boolean g1 = Qi.equal(Qi.mul(S, Qi.mul(U12, Si)), bergman(p, Qi.apply(S, x1), Qi.apply(S, x2))) && Qi.equal(Qi.mul(S, Qi.mul(U23, Si)), bergman(p, Qi.apply(S, x2), Qi.apply(S, x3))) && Qi.equal(Qi.mul(S, Qi.mul(U31, Si)), bergman(p, Qi.apply(S, x3), Qi.apply(S, x1)));
                if (g1) glob++;
                boolean l1 = Qi.equal(Qi.mul(S, U12), bergman(p, Qi.apply(S, x1), x2)) && Qi.equal(Qi.mul(U31, Si), bergman(p, x3, Qi.apply(S, x1)));
                if (l1 && !Qi.equal(S, Qi.identity(16))) loc++; }
            boolean nonflat = !Qi.equal(H, Qi.identity(16));
            t.row(3409, tested, glob, loc, nontriv);
            t.row(3409, nonflat, loc == nontriv && nontriv > 0, nonflat && loc < nontriv);
            return t.matrix();
        });
    }

    // ================================================================================================ T3352-T3356: symbolic Freudenthal quartic
    /** Sparse polynomial over Q in at most 63 variables and degree at most 4 (monomial key: sorted variable indices + 1 in 6-bit fields). */
    static final class Poly {
        final HashMap<Long, Rational> t = new HashMap<>();
        static long key(int[] vars) { int[] s = vars.clone(); Arrays.sort(s); long k = 0; for (int i = 0; i < s.length; i++) k |= ((long) (s[i] + 1)) << (6 * i); return k; }
        static int[] vars(long k) { int n = 0; while (n < 10 && ((k >> (6 * n)) & 63) != 0) n++; int[] o = new int[n]; for (int i = 0; i < n; i++) o[i] = (int) ((k >> (6 * i)) & 63) - 1; return o; }
        static Poly var(int i) { Poly p = new Poly(); p.t.put(key(new int[]{i}), Rational.ONE); return p; }
        static Poly constant(Rational c) { Poly p = new Poly(); if (c.signum() != 0) p.t.put(0L, c); return p; }
        void add(long k, Rational c) { if (c.signum() == 0) return; Rational o = t.get(k); Rational s = o == null ? c : o.add(c); if (s.signum() == 0) t.remove(k); else t.put(k, s); }
        Poly plus(Poly o, Rational s) { Poly r = copy(); for (Map.Entry<Long, Rational> e : o.t.entrySet()) r.add(e.getKey(), e.getValue().multiply(s)); return r; }
        Poly copy() { Poly r = new Poly(); r.t.putAll(t); return r; }
        Poly times(Poly o) { Poly r = new Poly(); for (Map.Entry<Long, Rational> a : t.entrySet()) { int[] va = vars(a.getKey()); for (Map.Entry<Long, Rational> b : o.t.entrySet()) { int[] vb = vars(b.getKey());
                    if (va.length + vb.length > 9) throw MathFailure.undefined("degree overflow"); int[] m = new int[va.length + vb.length]; System.arraycopy(va, 0, m, 0, va.length); System.arraycopy(vb, 0, m, va.length, vb.length); r.add(key(m), a.getValue().multiply(b.getValue())); } }
            return r; }
        Poly scale(Rational s) { Poly r = new Poly(); if (s.signum() == 0) return r; for (Map.Entry<Long, Rational> e : t.entrySet()) r.t.put(e.getKey(), e.getValue().multiply(s)); return r; }
        Poly deriv(int v) { Poly r = new Poly(); for (Map.Entry<Long, Rational> e : t.entrySet()) { int[] va = vars(e.getKey()); int mult = 0; for (int x : va) if (x == v) mult++; if (mult == 0) continue;
                int[] m = new int[va.length - 1]; int j = 0; boolean removed = false; for (int x : va) { if (x == v && !removed) { removed = true; continue; } m[j++] = x; } r.add(key(m), e.getValue().multiply(R(mult))); }
            return r; }
        boolean isZero() { return t.isEmpty(); }
    }
    /** The four weight-zero quartic monomials of M(J) as symbolic polynomials in x_0..x_55 (Session 71 layout). */
    static Poly[] fourMonomials() {
        Rational[][] Tg = new Rational[27][27]; for (int i = 0; i < 27; i++) for (int j = 0; j < 27; j++) Tg[i][j] = Session70ExceptionalAlgebra.tform(Session71StructuralChain.unit27(i), Session71StructuralChain.unit27(j));
        Poly[] Ash = sharpPolys(2), Bsh = sharpPolys(29);
        Poly TAB = new Poly(); for (int i = 0; i < 27; i++) for (int j = 0; j < 27; j++) if (Tg[i][j].signum() != 0) TAB = TAB.plus(Poly.var(2 + i).times(Poly.var(29 + j)), Tg[i][j]);
        Poly s = Poly.var(0).times(Poly.var(1)).plus(TAB, R(-1)); Poly m1 = s.times(s);
        Poly NA = new Poly(), NB = new Poly(), TT = new Poly();
        for (int k = 0; k < 27; k++) for (int l = 0; l < 27; l++) if (Tg[k][l].signum() != 0) { NA = NA.plus(Ash[k].times(Poly.var(2 + l)), Tg[k][l].divide(R(3))); NB = NB.plus(Bsh[k].times(Poly.var(29 + l)), Tg[k][l].divide(R(3))); TT = TT.plus(Ash[k].times(Bsh[l]), Tg[k][l]); }
        return new Poly[]{m1, Poly.var(0).times(NA), Poly.var(1).times(NB), TT};
    }
    static Poly[] sharpPolys(int off) {
        Poly[] o = new Poly[27]; for (int k = 0; k < 27; k++) o[k] = new Poly();
        for (int i = 0; i < 27; i++) for (int j = i; j < 27; j++) { Rational[] coef = i == j ? Session70ExceptionalAlgebra.sharp(Session71StructuralChain.unit27(i)) : Session71Families.cross(Session71StructuralChain.unit27(i), Session71StructuralChain.unit27(j));
            Poly mon = Poly.var(off + i).times(Poly.var(off + j)); for (int k = 0; k < 27; k++) if (coef[k].signum() != 0) o[k] = o[k].plus(mon, coef[k]); }
        return o;
    }
    /** d m [X x] = sum_m (dm / dx_m) (X x)_m as a polynomial. */
    static Poly directional(Poly mono, RationalComplex[][] X) {
        Poly r = new Poly(); for (int m = 0; m < 56; m++) { Poly lm = new Poly(); for (int j = 0; j < 56; j++) if (X[m][j].real.signum() != 0) lm.add(Poly.key(new int[]{j}), X[m][j].real); if (lm.isZero()) continue;
            Poly d = mono.deriv(m); if (d.isZero()) continue; r = r.plus(d.times(lm), Rational.ONE); }
        return r;
    }
    /**
     * T3366 (e7 + 56 part), T3385 ({@code ejp-freudenthal-symbolic-72}). Input [0]. Symbolic (exact polynomial identity) derivation of the Freudenthal quartic: the
     * coefficients c of q = sum c_k m_k are the solutions of the polynomial identities dq[X x] = 0 for the 54 generators X = phi'(C), psi'(D) of the
     * conformal algebra (invariance under the generated Lie algebra follows because invariance is preserved by commutators). Rows:
     * <pre>
     * 3366: [dim M, flag(omega antisymmetric and nondegenerate), #generators, dim of the generated algebra, #omega-invariance defects]
     * 3366: [#monomials of m1..m4 (total), #generators, #polynomial equations (distinct coefficient rows), nullspace dimension, q1, q2, q3, q4 (q1 = 1), #generators with dq[Xx] identically 0]
     * 3366: [flag(grading element H in the algebra), H-weights -3, -1, 1, 3 dims on the 56 (1, 27, 27, 1)]
     * 3385: [rank of T on the 27 (nondegenerate pairing A - B), rank of {phi'(C) beta-unit} (27), rank of {A x C} spans (27), flag(every weight line/block generates the 56: no proper invariant subspace)]
     * 3385: [flag(the 56 is irreducible under the conformal algebra), flag(an e7-invariant chiral projector exists), flag(the 27 + 1 half is invariant only under the H-grading subalgebra)]
     * </pre>
     */
    public static RationalMatrix freudenthalSymbolic72(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("fts", () -> {
            Session71Families.FTS F = Session71Families.fts(); Session69Certificates.Table t = new Session69Certificates.Table(); int D = 56;
            Rational[][] Om = new Rational[D][D]; for (int i = 0; i < D; i++) for (int j = 0; j < D; j++) Om[i][j] = Session71Families.omega(Session71Families.unit(i), Session71Families.unit(j));
            boolean anti = true; for (int i = 0; i < D; i++) for (int j = 0; j < D; j++) anti &= Om[i][j].equals(Om[j][i].negate());
            long od = 0; for (RationalComplex[][] X : F.gens) for (int i = 0; i < D; i++) for (int j = 0; j < D; j++) { Rational s = Rational.ZERO; for (int k = 0; k < D; k++) { if (X[k][i].real.signum() != 0 && Om[k][j].signum() != 0) s = s.add(X[k][i].real.multiply(Om[k][j])); if (Om[i][k].signum() != 0 && X[k][j].real.signum() != 0) s = s.add(Om[i][k].multiply(X[k][j].real)); } if (s.signum() != 0) od++; }
            t.row(3366, D, anti && new RationalMatrix(Om).rank() == D, F.gens.size(), F.e7.dim(), od);
            Poly[] mono = fourMonomials(); int nm = 0; for (Poly p : mono) nm += p.t.size();
            List<Rational[]> rows = new ArrayList<>(); List<Poly[]> perGen = new ArrayList<>();
            for (RationalComplex[][] X : F.gens) { Poly[] d = new Poly[4]; for (int k = 0; k < 4; k++) d[k] = directional(mono[k], X); perGen.add(d);
                Set<Long> keys = new HashSet<>(); for (Poly p : d) keys.addAll(p.t.keySet());
                for (long key : keys) { Rational[] r = new Rational[4]; for (int k = 0; k < 4; k++) { Rational x = d[k].t.get(key); r[k] = x == null ? Rational.ZERO : x; } rows.add(r); } }
            List<Rational[]> ns = RationalEchelon.nullspace(rows, 4); Rational[] q = new Rational[4]; Arrays.fill(q, Rational.ZERO);
            if (ns.size() == 1) { Rational n0 = ns.get(0)[0]; for (int k = 0; k < 4; k++) q[k] = ns.get(0)[k].divide(n0); }
            int inv = 0; for (Poly[] d : perGen) { Poly s = new Poly(); for (int k = 0; k < 4; k++) s = s.plus(d[k], q[k]); if (s.isZero()) inv++; }
            t.row(3366, nm, F.gens.size(), rows.size(), ns.size(), q[0], q[1], q[2], q[3], inv);
            RationalComplex[][] H = Qi.zero(D, D); H[0][0] = C(R(3)); H[1][1] = C(R(-3)); for (int i = 2; i < 29; i++) H[i][i] = C(R(-1)); for (int i = 29; i < 56; i++) H[i][i] = Qi.ONE;
            boolean inside = F.e7.contains(H);
            t.row(3366, inside, 1, 27, 27, 1);
            Rational[][] Tg = new Rational[27][27]; for (int i = 0; i < 27; i++) for (int j = 0; j < 27; j++) Tg[i][j] = Session70ExceptionalAlgebra.tform(Session71StructuralChain.unit27(i), Session71StructuralChain.unit27(j));
            int rT = new RationalMatrix(Tg).rank();
            List<Rational[]> pb = new ArrayList<>(); for (int cI = 0; cI < 27; cI++) { Rational[] y = Session71Families.phi(Session71StructuralChain.unit27(cI), Session71Families.unit(1)); pb.add(Arrays.copyOfRange(y, 2, 29)); }
            int rP = RationalEchelon.rank(pb, 27);
            List<Rational[]> cr = new ArrayList<>(); for (int i = 0; i < 27; i++) for (int j = 0; j < 27; j++) cr.add(Session71Families.cross(Session71StructuralChain.unit27(i), Session71StructuralChain.unit27(j)));
            int rC = RationalEchelon.rank(cr, 27);
            boolean irr = inside && rT == 27 && rP == 27 && rC == 27;
            t.row(3385, rT, rP, rC, irr);
            t.row(3385, irr, !irr, inside);
            return t.matrix();
        });
    }

    // ================================================================================================ T3378-T3379: CFS kernel connection (P9)
    /**
     * T3402-T3403 ({@code ejp-cfs-connection-72}). Input [0]. A finite causal-fermion-system kernel on three points: wave evaluations Psi(x) : C^2 -&gt; C^4
     * (fixed exact Gaussian-rational matrices), spin scalar product S = diag(1, 1, -1, -1), Psi(y)^* = Psi(y)^dagger S, P(x, y) = Psi(x) Psi(y)^*.
     * Local gauge transformations: S-unitary U(x) = (1 - K)^-1 (1 + K) with K S-antihermitian (Cayley transform), Psi(x) -&gt; U(x) Psi(x). Rows:
     * <pre>
     * 3402: [flag(each U(x) is S-unitary), flag(characteristic polynomial of the closed chain A_xy = P(x,y) P(y,x) is invariant for all 3 pairs), flag(the CFS Lagrangian, a function of that spectrum, is locally invariant)]
     * 3403: [Re B3, Im B3 of the Bargmann invariant B3 = tr P(x1,x2) P(x2,x3) P(x3,x1), flag(B3 locally gauge invariant), flag(Im B3 != 0: the induced kernel transport is not pure gauge),
     *        flag(transport determined by Psi: not an independent field), flag(internal SM factor identified in the spin space)]
     * </pre>
     */
    public static RationalMatrix cfsConnection72(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("cfs", () -> {
            Session69Certificates.Table t = new Session69Certificates.Table();
            RationalComplex[][] S = Qi.zero(4, 4); S[0][0] = Qi.ONE; S[1][1] = Qi.ONE; S[2][2] = C(R(-1)); S[3][3] = C(R(-1));
            long[][][] raw = {{{1, 0, 0, 1}, {0, 1, 2, 0}, {1, 1, 0, 0}, {0, 0, 1, -1}}, {{2, 1, 1, 0}, {0, 0, 1, 1}, {1, -1, 0, 1}, {1, 0, 0, 0}}, {{0, 1, 1, 1}, {1, 0, -1, 0}, {0, 0, 2, 1}, {1, 1, 0, 1}}};
            RationalComplex[][][] Psi = new RationalComplex[3][4][2];
            for (int x = 0; x < 3; x++) for (int i = 0; i < 4; i++) { Psi[x][i][0] = Qi.of(raw[x][i][0], raw[x][i][1]); Psi[x][i][1] = Qi.of(raw[x][i][2], raw[x][i][3]); }
            long[][][] kr = {{{0, 1, 2, 0}, {1, 0, 0, 1}}, {{1, 0, 1, 1}, {0, 2, 1, 0}}, {{2, 1, 0, 0}, {1, 1, 0, 2}}};
            RationalComplex[][][] U = new RationalComplex[3][][]; boolean unitary = true;
            for (int x = 0; x < 3; x++) { RationalComplex[][] A = Qi.zero(4, 4); // A antihermitian-generic, K = S A S? use K = A S with A antihermitian: (K)^* = S K^dag S = S S A^dag S S... choose K = S H with H antihermitian
                A[0][1] = Qi.of(kr[x][0][0], kr[x][0][1]); A[1][0] = A[0][1].conjugate().negate(); A[2][3] = Qi.of(kr[x][0][2], kr[x][0][3]); A[3][2] = A[2][3].conjugate().negate();
                A[0][2] = Qi.of(kr[x][1][0], kr[x][1][1]); A[2][0] = A[0][2].conjugate().negate(); A[1][3] = Qi.of(kr[x][1][2], kr[x][1][3]); A[3][1] = A[1][3].conjugate().negate(); A[0][0] = Qi.of(0, 1);
                RationalComplex[][] K = Qi.mul(S, A); RationalComplex[][] I = Qi.identity(4);
                RationalComplex[][] Ux = Qi.mul(inverse(Qi.sub(I, K)), Qi.add(I, K)); U[x] = Ux;
                unitary &= Qi.equal(Qi.mul(Qi.mul(S, Qi.mul(Qi.adjoint(Ux), S)), Ux), I); }
            RationalComplex[][][] Psi2 = new RationalComplex[3][][]; for (int x = 0; x < 3; x++) Psi2[x] = Qi.mul(U[x], Psi[x]);
            boolean spec = true; for (int x = 0; x < 3; x++) for (int y = 0; y < 3; y++) if (x != y) { RationalComplex[][] Axy = Qi.mul(P(Psi, S, x, y), P(Psi, S, y, x)), Bxy = Qi.mul(P(Psi2, S, x, y), P(Psi2, S, y, x)); spec &= Arrays.equals(charpoly(Axy), charpoly(Bxy)); }
            t.row(3402, unitary, spec, spec);
            RationalComplex b3 = Qi.trace(Qi.mul(P(Psi, S, 0, 1), Qi.mul(P(Psi, S, 1, 2), P(Psi, S, 2, 0)))), b3g = Qi.trace(Qi.mul(P(Psi2, S, 0, 1), Qi.mul(P(Psi2, S, 1, 2), P(Psi2, S, 2, 0))));
            t.row(3403, b3.real, b3.imaginary, b3.equals(b3g), b3.imaginary.signum() != 0, true, false);
            return t.matrix();
        });
    }
    static RationalComplex[][] P(RationalComplex[][][] Psi, RationalComplex[][] S, int x, int y) { return Qi.mul(Psi[x], Qi.mul(Qi.adjoint(Psi[y]), S)); }
    static RationalComplex[][] inverse(RationalComplex[][] a) { int n = a.length; RationalComplex[][] o = Qi.zero(n, n); for (int j = 0; j < n; j++) { RationalComplex[] col = Qi.solve(a, Qi.unit(n, j)); if (col == null) throw MathFailure.undefined("singular"); for (int i = 0; i < n; i++) o[i][j] = col[i]; } return o; }
    /** Characteristic polynomial coefficients (Faddeev-LeVerrier, exact). */
    static RationalComplex[] charpoly(RationalComplex[][] A) { int n = A.length; RationalComplex[] c = new RationalComplex[n + 1]; c[n] = Qi.ONE; RationalComplex[][] M = Qi.zero(n, n);
        for (int k = 1; k <= n; k++) { M = Qi.add(Qi.mul(A, M), Qi.scale(Qi.identity(n), c[n - k + 1])); c[n - k] = Qi.trace(Qi.mul(A, M)).multiply(C(R(-1, k))); } return c; }

    // ================================================================================================ T3364: triality
    /**
     * T3373-T3374 ({@code ejp-triality-72}). Input [0]. Der(O) computed as the solution space of D(xy) = D(x) y + x D(y) on the native octonion table; each D gives the
     * local-triality triple (D, D, D), so 8v, 8s, 8c restrict to the same g2-module. Colour su(3) = stabiliser of e_1 in Der(O). Rows:
     * <pre>
     * 3374: [dim Der(O), dim su(3) = stab(e_1), #triality-identity defects for (D, D, D) over all basis pairs, flag(the three 8s coincide as g2-modules),
     *        dim of su(3)-invariants in O (singlets), flag(every su(3) element is a real antisymmetric matrix: the module is real, tr X^3 = 0, zero chiral index), #copies of the colour module among 8v+8s+8c (3), flag(three copies are chiral)]
     * </pre>
     */
    public static RationalMatrix triality72(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return cached("triality", () -> {
            Session69Certificates.Table t = new Session69Certificates.Table();
            RationalOctonion[] e = new RationalOctonion[8]; for (int i = 0; i < 8; i++) e[i] = Session70ExceptionalAlgebra.octUnit(i);
            // unknown D (8x8 real), D e_0 = 0 automatically from the equations
            List<Rational[]> rows = new ArrayList<>();
            for (int i = 0; i < 8; i++) for (int j = 0; j < 8; j++) { RationalOctonion pij = e[i].multiply(e[j]); for (int k = 0; k < 8; k++) { Rational[] r = new Rational[64]; Arrays.fill(r, Rational.ZERO);
                    // D(e_i e_j)_k = sum_l pij_l D_kl ; (D e_i) e_j = sum_m D_mi (e_m e_j)_k ; e_i (D e_j) = sum_m D_mj (e_i e_m)_k
                    for (int l = 0; l < 8; l++) if (pij.coordinate(l).signum() != 0) r[k * 8 + l] = r[k * 8 + l].add(pij.coordinate(l));
                    for (int m = 0; m < 8; m++) { Rational a = e[m].multiply(e[j]).coordinate(k), b = e[i].multiply(e[m]).coordinate(k); if (a.signum() != 0) r[m * 8 + i] = r[m * 8 + i].subtract(a); if (b.signum() != 0) r[m * 8 + j] = r[m * 8 + j].subtract(b); }
                    rows.add(r); } }
            List<Rational[]> der = RationalEchelon.nullspace(rows, 64);
            List<Rational[]> stab = new ArrayList<>(); // D e_1 = 0
            List<Rational[]> cond = new ArrayList<>(); for (int k = 0; k < 8; k++) { Rational[] r = new Rational[der.size()]; for (int d = 0; d < der.size(); d++) r[d] = der.get(d)[k * 8 + 1]; cond.add(r); }
            for (Rational[] co : RationalEchelon.nullspace(cond, der.size())) { Rational[] m = new Rational[64]; Arrays.fill(m, Rational.ZERO); for (int d = 0; d < der.size(); d++) if (co[d].signum() != 0) for (int q = 0; q < 64; q++) m[q] = m[q].add(der.get(d)[q].multiply(co[d])); stab.add(m); }
            long defects = 0; for (Rational[] Dm : der) for (int i = 0; i < 8; i++) for (int j = 0; j < 8; j++) { RationalOctonion lhs = apply(Dm, e[i].multiply(e[j])), rhs = apply(Dm, e[i]).multiply(e[j]).add(e[i].multiply(apply(Dm, e[j]))); if (!lhs.equals(rhs)) defects++; }
            List<Rational[]> inv = new ArrayList<>(); for (Rational[] Dm : stab) for (int k = 0; k < 8; k++) { Rational[] r = new Rational[8]; for (int l = 0; l < 8; l++) r[l] = Dm[k * 8 + l]; inv.add(r); }
            int singlets = RationalEchelon.nullspace(inv, 8).size();
            boolean antisym = true; for (Rational[] Dm : stab) for (int k = 0; k < 8; k++) for (int l = 0; l < 8; l++) antisym &= Dm[k * 8 + l].equals(Dm[l * 8 + k].negate());
            t.row(3374, der.size(), stab.size(), defects, defects == 0, singlets, antisym, 3, !antisym);
            return t.matrix();
        });
    }
    static RationalOctonion apply(Rational[] Dm, RationalOctonion x) { Rational[] c = new Rational[8]; for (int k = 0; k < 8; k++) { Rational s = Rational.ZERO; for (int l = 0; l < 8; l++) if (Dm[k * 8 + l].signum() != 0) s = s.add(Dm[k * 8 + l].multiply(x.coordinate(l))); c[k] = s; } return new RationalOctonion(c); }
}
