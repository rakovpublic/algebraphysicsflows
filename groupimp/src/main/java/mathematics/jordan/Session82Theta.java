package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 82 Block B (T5016, T5023-T5025, T5028-T5040; PR-THETA-82, AD-36): the exact identification of the actual P7 action on K_p / p with the
 * theta-representation Lambda^2 C^5 of GL(5), and the orbit classification of Gr(k, Lambda^2 C^5).
 * <p><b>Identification.</b> With the native Clifford maps M (S+ -&gt; S-) and N (S- -&gt; S+) of Session 81, the map
 * Psi(a mod L_p, b mod L_p) = (N(a) M(b) - N(b) M(a)) p  mod C p  is well defined on Lambda^2(A0 / L_p) (M(l) p = 0 for l in L_p and N(l) M(b) p = 2 g(l, b) p),
 * lands in K_p = ker B(p, .), and intertwines Lambda^2 of the A0-action of Stab([p]) twisted by the character chi_p of [p] with the S+-action. All of this is
 * checked on every basis element of the 35-dimensional stabiliser, so Gr(k, K_p / p) = Gr(k, Lambda^2(A0 / L_p)) as Stab([p])-spaces for every k, with the
 * stabiliser acting through its image GL(A0 / L_p) (dim 25). The theta-group (Vinberg) statements are then about the actual P7 action, not an analogy.
 * <p><b>Orbits.</b> Normal forms are index tuples into the declared pool of {@link Session82Rho#pool()}, found by the exhaustive pool search (search modes) and
 * certified exactly over Q by the GL(5)-invariant fingerprint; distinct fingerprints prove distinct orbits. Completeness: k = 1, 9 rank theorem; k = 2, 8 the
 * Kronecker classification of skew pencils (cited theorem, block list enumerated here); k = 3, 4, 6, 7 the certified counts 17 and 38 equal the published
 * classification (Gauger 1973; Galitski-Timashev 1999) - complete only conditionally on that citation (AD-36: literature counts are labels).
 */
public final class Session82Theta {
    private Session82Theta() {}

    /** Normal forms (pool index tuples) per k = 1..4: the first lexicographic witness of each fingerprint class in the exhaustive pool search (modes 11-14). */
    static final int[][][] NF = {
        {},
        {{16}, {0}},
        {{0, 26}, {0, 7}, {0, 22}, {0, 1}, {16, 23}},
        {{0, 1, 44}, {0, 1, 47}, {0, 1, 9}, {0, 22, 30}, {0, 7, 22}, {0, 1, 30}, {0, 1, 5}, {0, 1, 28}, {0, 1, 2}, {0, 1, 4}, {16, 23, 32}, {0, 26, 47}, {0, 24, 44}, {0, 7, 38}, {0, 22, 32}, {0, 7, 23}, {0, 22, 37}},
        {{10, 14, 17, 18}, {0, 1, 5, 36}, {0, 1, 5, 37}, {0, 1, 28, 47}, {0, 1, 5, 30}, {0, 1, 28, 35}, {0, 1, 2, 44}, {0, 1, 5, 7}, {0, 1, 4, 9}, {0, 1, 2, 6}, {0, 1, 5, 28}, {0, 1, 4, 30}, {0, 1, 2, 34},
         {0, 1, 2, 4}, {0, 22, 25, 26}, {0, 1, 2, 3}, {0, 7, 23, 26}, {0, 22, 32, 37}, {0, 7, 23, 32}, {0, 22, 37, 51}, {0, 7, 23, 35}, {0, 22, 32, 49}, {0, 1, 44, 47}, {0, 1, 30, 53}, {0, 1, 9, 47},
         {0, 22, 30, 37}, {0, 7, 22, 38}, {0, 1, 5, 54}, {0, 1, 30, 37}, {0, 1, 30, 44}, {0, 7, 22, 30}, {0, 7, 23, 47}, {0, 1, 5, 32}, {0, 1, 9, 30}, {0, 1, 30, 47}, {0, 1, 5, 8}, {0, 1, 29, 49}, {0, 1, 9, 28}}};
    /** Published orbit counts of GL(5) x GL(k) on full-rank tensors in Lambda^2 C^5 (x) C^k, k = 1..4 (Galitski-Timashev 1999, Introduction; Gauger 1973): LABELS ONLY. */
    static final int[] CITED = {1, 2, 5, 17, 38};

    // ---------------------------------------------------------------------------------------------------------------- identification Psi
    static final class Ident { List<RationalComplex[]> Lp, comp; RationalComplex[] p; List<RationalComplex[]> psi = new ArrayList<>(); int rank, wellDefBad, inKBad, eqvBad, eigenBad, a0Bad, imageDim, kernelDim, kernelScalarBad, stabDim; }
    static RationalComplex[] psi(RationalComplex[] a, RationalComplex[] b, RationalComplex[] p) { return Qi.sub(Qi.apply(Session81Annihilator.N(a), Qi.apply(Session81Annihilator.M(b), p)), Qi.apply(Session81Annihilator.N(b), Qi.apply(Session81Annihilator.M(a), p))); }
    static Ident ident() { return Session78Base.memo("s82ident", () -> { Ident d = new Ident(); d.p = Session80Strata.W().get(Session80Strata.i0()); d.Lp = Session81Annihilator.L(d.p); need(d.Lp.size() == 5, "L_p maximal isotropic");
        d.comp = new ArrayList<>(); List<RationalComplex[]> acc = new ArrayList<>(d.Lp); for (int r = 0; r < 10 && d.comp.size() < 5; r++) { acc.add(Qi.unit(10, r)); if (rank(acc, 10) > 5 + d.comp.size()) d.comp.add(Qi.unit(10, r)); else acc.remove(acc.size() - 1); }
        need(d.comp.size() == 5, "complement of L_p");
        for (int t = 0; t < 10; t++) d.psi.add(psi(d.comp.get(Session82Rho.PAIR[t][0]), d.comp.get(Session82Rho.PAIR[t][1]), d.p));
        List<RationalComplex[]> withP = new ArrayList<>(d.psi); withP.add(d.p); d.rank = rank(withP, 16) - 1;
        for (RationalComplex[] l : d.Lp) for (int r = 0; r < 10; r++) if (!proportional(psi(l, Qi.unit(10, r), d.p), d.p) && !Qi.isZero(psi(l, Qi.unit(10, r), d.p))) d.wellDefBad++;
        for (RationalComplex[] y : d.psi) if (!Qi.isZero(B(d.p, y))) d.inKBad++;
        List<RationalComplex[]> st = Session81Strata.stabP(); d.stabDim = st.size(); List<RationalComplex[][]> so = F().h.so10, soA = F().so10A; need(so.size() == soA.size(), "aligned so(10) actions on S+ and A0");
        RationalComplex[][] Pm = Session80Strata.basis().P, Pinv = Session80Strata.basis().Pinv; List<RationalComplex[]> quot = new ArrayList<>(); List<RationalComplex[]> kerCoef = new ArrayList<>();
        List<RationalComplex[]> basisA = new ArrayList<>(d.Lp); basisA.addAll(d.comp); RationalComplex[][] BA = Qi.columns(basisA, 10);
        for (RationalComplex[] c : st) { RationalComplex[][] XS = Qi.mul(Qi.mul(Pm, Session81Strata.combo(c)), Pinv), XA = Qi.zero(10, 10); for (int j = 0; j < c.length; j++) if (!Qi.isZero(c[j])) XA = Qi.add(XA, Qi.scale(soA.get(j), c[j]));
            RationalComplex[] Xp = Qi.apply(XS, d.p); if (!proportional(Xp, d.p) && !Qi.isZero(Xp)) { d.eigenBad++; continue; } RationalComplex chi = eigen(Xp, d.p);
            for (RationalComplex[] l : d.Lp) { List<RationalComplex[]> t = new ArrayList<>(d.Lp); t.add(Qi.apply(XA, l)); if (rank(t, 10) != 5) d.a0Bad++; }
            RationalComplex[] q = new RationalComplex[25]; for (int i = 0; i < 5; i++) { RationalComplex[] co = Qi.solve(BA, Qi.apply(XA, d.comp.get(i))); for (int j = 0; j < 5; j++) q[5 * j + i] = co[5 + j]; } quot.add(q);
            for (int t = 0; t < 10; t++) { RationalComplex[] a = d.comp.get(Session82Rho.PAIR[t][0]), b = d.comp.get(Session82Rho.PAIR[t][1]);
                RationalComplex[] lhs = Qi.apply(XS, d.psi.get(t)), rhs = Qi.add(Qi.add(psi(Qi.apply(XA, a), b, d.p), psi(a, Qi.apply(XA, b), d.p)), Qi.scale(d.psi.get(t), chi));
                RationalComplex[] diff = Qi.sub(lhs, rhs); if (!Qi.isZero(diff) && !proportional(diff, d.p)) d.eqvBad++; } }
        d.imageDim = rank(quot, 25); d.kernelDim = st.size() - d.imageDim;
        // kernel of the image map: elements acting trivially on A0/L_p act on K_p/p by the scalar chi (Lambda^2(0) + chi) - checked directly
        List<RationalComplex[]> kc = Qi.kernel(Qi.columns(quot, 25)); for (RationalComplex[] w : kc) { RationalComplex[] c = Qi.zeros(st.get(0).length); for (int i = 0; i < st.size(); i++) if (!Qi.isZero(w[i])) c = Qi.add(c, Qi.scale(st.get(i), w[i]));
            RationalComplex[][] XS = Qi.mul(Qi.mul(Pm, Session81Strata.combo(c)), Pinv); RationalComplex chi = eigen(Qi.apply(XS, d.p), d.p);
            for (RationalComplex[] y : d.psi) { RationalComplex[] diff = Qi.sub(Qi.apply(XS, y), Qi.scale(y, chi)); if (!Qi.isZero(diff) && !proportional(diff, d.p)) d.kernelScalarBad++; } }
        need(kc.size() == d.kernelDim, "kernel dimension consistency");
        return d; }); }
    static RationalComplex eigen(RationalComplex[] Xp, RationalComplex[] p) { for (int i = 0; i < p.length; i++) if (!Qi.isZero(p[i])) return Xp[i].divide(p[i]); throw MathFailure.undefined("zero spinor"); }
    /** Image of a rho-model subspace (coordinates on e_i ^ e_j) in K_p / p: e_i -&gt; comp_i, e_i ^ e_j -&gt; Psi(comp_i, comp_j); returned in the Session 81 neighbour coordinates. */
    static List<RationalComplex[]> toKp(List<Rational[]> U) { Ident d = ident(); RationalComplex[][] Pinv = Session80Strata.basis().Pinv; List<Integer> nb = Session80Strata.nbrs(Session80Strata.i0()); List<RationalComplex[]> out = new ArrayList<>();
        for (Rational[] u : U) { RationalComplex[] y = Qi.zeros(16); for (int t = 0; t < 10; t++) if (u[t].signum() != 0) y = Qi.add(y, Qi.scale(d.psi.get(t), Qi.of(u[t]))); RationalComplex[] wc = Qi.apply(Pinv, y);
            for (int i = 0; i < 16; i++) if (i != Session80Strata.i0() && !nb.contains(i)) need(Qi.isZero(wc[i]), "Psi image lies in K_p"); RationalComplex[] t = new RationalComplex[nb.size()]; for (int a = 0; a < nb.size(); a++) t[a] = wc[nb.get(a)]; out.add(t); }
        return out; }

    static List<Rational[]> rat(int[] idx) { List<Rational[]> o = new ArrayList<>(); for (Object[] v : Session82Rho.subspace(Session82Rho.QQ, idx)) { Rational[] r = new Rational[10]; for (int i = 0; i < 10; i++) r[i] = (Rational) v[i]; o.add(r); } return o; }
    static List<Object[]> obj(List<Rational[]> U) { List<Object[]> o = new ArrayList<>(); for (Rational[] r : U) o.add(r.clone()); return o; }
    static int[] fpQ(List<Rational[]> U) { return Session82Rho.fingerprint(Session82Rho.QQ, obj(U)); }
    static int[] fpP(int[] idx) { List<long[]> P0 = Session82Rho.pool(), U = new ArrayList<>(); for (int i : idx) U.add(P0.get(i)); return Session82Rho.FastP.fp(U); }
    static long modP(Rational r) { java.math.BigInteger p = java.math.BigInteger.valueOf(Session82Rho.P); return r.numerator().mod(p).multiply(r.denominator().modInverse(p)).mod(p).longValue(); }

    /**
     * T5016, T5023, T5024, T5025, T5028 ({@code CCDRFinitePath.theta-identify-82}; PR-THETA-82). Input [mode].
     * <pre>
     * mode 0: 5016: [dim Stab_C([p]) (35), dim image in gl(A0 / L_p) (25), dim kernel (10), #kernel elements not scalar on K_p / p (0), flag(image = gl(5))]
     *         5023: [rank of Psi on Lambda^2(A0 / L_p) modulo p (10), #well-definedness defects Psi(L_p, A0) not in C p (0), #images outside K_p (0), #stabiliser elements not fixing [p] (0),
     *                #stabiliser elements not preserving L_p (0), #equivariance defects over 35 x 10 (0), flag(exact equivariant isomorphism Lambda^2(A0/L_p) (x) chi = K_p / p)]
     *         5024: [flag(Psi bijective), flag(identification valid for every k: the stabiliser acts on Gr(k, K_p/p) through GL(A0/L_p)), flag(theta-model Gr(k, Lambda^2 C^5) is the actual P7 action)]
     * mode 1 (k = 1..3 normal forms): cross-check through Psi against the Session 80/81 orbit engine: 15024: [k, i, 25 - dim stab_rho, pairOrbit(Psi U) - 10, flag(equal)]; 25024: [k, #reps, flag(all equal)]
     * </pre>
     */
    public static RationalMatrix thetaIdentify82(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s82theta" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            if (a[0] == 0) { Ident d = ident();
                t.row(5016, d.stabDim, d.imageDim, d.kernelDim, d.kernelScalarBad, d.imageDim == 25);
                boolean iso = d.rank == 10 && d.wellDefBad == 0 && d.inKBad == 0 && d.eigenBad == 0 && d.a0Bad == 0 && d.eqvBad == 0;
                t.row(5023, d.rank, d.wellDefBad, d.inKBad, d.eigenBad, d.a0Bad, d.eqvBad, iso);
                t.row(5024, iso, iso && d.imageDim == 25 && d.kernelScalarBad == 0, iso && d.imageDim == 25); }
            else { boolean all = true; int n = 0; for (int k = 1; k <= 3; k++) for (int i = 0; i < NF[k].length; i++) { List<Rational[]> U = rat(NF[k][i]); int rho = 25 - fpQ(U)[0]; int pair = Session81Strata.pairOrbit(toKp(U)) - 10; all &= rho == pair; n++; t.row(15024, k, i, rho, pair, rho == pair); }
                t.row(25024, 3, n, all); }
            return t.matrix(); });
    }

    // ---------------------------------------------------------------------------------------------------------------- Kronecker types (k = 2)
    /** Kronecker type of a 2-dimensional pencil of 5 x 5 skew forms from exact invariants: 0 = L2 (generic), 1 = L1 + J1, 2 = L1 + L0 + L0, 3 = L0 + J2(lambda), 4 = L0 + J1(lambda) + J1(mu), lambda != mu. */
    static int kronecker(List<Rational[]> U) { need(U.size() == 2, "pencil"); int[] f = fpQ(U); int rad = f[6], npf = f[11];
        if (rad == 0) return npf == 3 ? 0 : 1; if (rad == 2) return 2; if (rad != 1) throw MathFailure.undefined("unexpected radical");
        List<Object[]> q = Session82Rho.pfaffQuadrics(Session82Rho.QQ, obj(U)); for (Object[] c : q) { Rational A = (Rational) c[0], Bc = (Rational) c[1], Cc = (Rational) c[2]; if (A.signum() == 0 && Bc.signum() == 0 && Cc.signum() == 0) continue;
            Rational disc = Bc.multiply(Bc).subtract(Rational.of(4).multiply(A).multiply(Cc)); return disc.signum() == 0 ? 3 : 4; }
        throw MathFailure.undefined("no Pfaffian"); }
    /** Enumerate Kronecker block lists of a 5 x 5 skew pencil spanning a 2-dimensional space: minimal-index blocks L_e (size 2e + 1) and doubled Jordan blocks J_n (size 2n); returns textual types. */
    static List<String> kroneckerBlockLists() { List<String> out = new ArrayList<>(); enumBlocks(5, 2, new ArrayList<>(), out); return out; }
    private static void enumBlocks(int left, int maxE, List<Integer> eps, List<String> out) {
        if (left == 0) return; // handled by jordan completion below
        for (int e = maxE; e >= 0; e--) { int s = 2 * e + 1; if (s > left) continue; List<Integer> ne = new ArrayList<>(eps); ne.add(e); int rest = left - s; if (rest == 0) addType(ne, new ArrayList<>(), out); else { enumBlocks(rest, e, ne, out); for (List<Integer> js : jordanParts(rest)) addType(ne, js, out); } } }
    private static List<List<Integer>> jordanParts(int n) { List<List<Integer>> o = new ArrayList<>(); if (n % 2 != 0) return o; int m = n / 2; // Jordan pair sizes summing to m, with eigenvalue pattern: one eigenvalue (J_m) or two distinct (J_1 + J_1 when m = 2)
        o.add(Collections.singletonList(m)); if (m == 2) o.add(Arrays.asList(1, 1)); return o; }
    private static void addType(List<Integer> eps, List<Integer> js, List<String> out) {
        int dimSpan = 0; // a pencil spans a 2-dim space iff not every block is a zero block or a single 2x2 J1 pair (whose 2x2 skew forms span one dimension)
        int nonzeroEps = 0; for (int e : eps) if (e > 0) nonzeroEps++; boolean twoDim = nonzeroEps > 0 || js.size() >= 2 || (js.size() == 1 && js.get(0) >= 2);
        if (!twoDim) return; List<Integer> se = new ArrayList<>(eps); se.sort(Collections.reverseOrder()); String s = se.toString() + "|" + js.toString(); if (!out.contains(s)) out.add(s); }

    // ---------------------------------------------------------------------------------------------------------------- 1-PS limits
    /** Initial subspace in_w(U) = lim_{t -&gt; 0} diag(t^w) U for the weight w_ij = w_i + w_j (integer data). */
    static List<Rational[]> initial(List<Rational[]> U, int[] w) { int k = U.size(); Integer[] order = new Integer[10]; for (int i = 0; i < 10; i++) order[i] = i; int[] wt = new int[10]; for (int t = 0; t < 10; t++) wt[t] = w[Session82Rho.PAIR[t][0]] + w[Session82Rho.PAIR[t][1]];
        Arrays.sort(order, (x, y) -> wt[x] != wt[y] ? Integer.compare(wt[x], wt[y]) : Integer.compare(x, y));
        List<Object[]> rows = new ArrayList<>(); for (Rational[] u : U) { Object[] r = new Object[10]; for (int c = 0; c < 10; c++) r[c] = u[order[c]]; rows.add(r); }
        Object[][] m = Session82Rho.copy(rows); int[] piv = Session82Rho.rref(Session82Rho.QQ, m, 10); List<Rational[]> out = new ArrayList<>();
        for (int i = 0; i < piv.length; i++) { int pw = wt[order[piv[i]]]; Rational[] r = new Rational[10]; Arrays.fill(r, Rational.ZERO); for (int c = 0; c < 10; c++) if (wt[order[c]] == pw) r[order[c]] = (Rational) m[i][c]; out.add(r); }
        need(out.size() == k, "limit has the same dimension"); return out; }

    /**
     * T5029-T5038, T5040 ({@code CCDRFinitePath.dstrat-orbits-82}; PR-THETA-82). Input [mode].
     * <pre>
     * mode k = 1..4: exact certificate of the normal forms NF[k]: 15030: [k, i, 16 fingerprint components (dim stab first), orbit dim in Gr = 25 - dim stab];
     *        5030: [k, #normal forms, #distinct exact fingerprints, flag(all distinct), flag(F_p screening fingerprint = exact fingerprint for every form), cited count (label), flag(count = cited label),
     *               generic orbit dim (max), #orbits of codim 0]
     * mode 6..9: duality U -&gt; U^perp (coefficient pairing, rho(A)* = rho(A^T)): 15035: [10 - k, i, dim stab(U), dim stab(U^perp), flag(equal)];
     *        5035: [k, #images, #distinct exact fingerprints of the images, flag(all distinct), flag(every stabiliser dimension preserved)]
     * mode 11..14: exhaustive F_p screening search over all (k = mode - 10)-subsets of the 55-element pool: 5038: [k, #independent subsets, #fingerprint classes, flag(class set = NF[k] fingerprints)]
     * mode 20 (T5036): Kronecker types: 15036: [i, type code (0 L2, 1 L1+J1, 2 L1+2L0, 3 L0+J2, 4 L0+2J1), orbit dim]; 5036: [#block lists of 5 x 5 skew pencils spanning dim 2 (enumerated), #types realised, flag(bijection)]
     * mode 21..23 (T5037, k = mode - 19): closure certificates by one-parameter-subgroup limits, weights w in {0,1,2}^5: 15037: [k, i (higher orbit), j (limit orbit), weight code];
     *        5037: [k, #certified closure edges O_j in closure(O_i), #pairs allowed by the dimension condition, flag(every certified edge lowers the dimension)]
     * mode 5 (T5032): generic k = 5 witness: [5032, dim stab (scalars only = 1), orbit dim 24, Hilbert function of the restricted Pfaffian ideal in degrees 2, 3, 4 (10, 15, 20 = 5d: a degree-5 elliptic normal curve)]
     * </pre>
     */
    public static RationalMatrix dstratOrbits82(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode]"); int m = a[0];
        if (!((m >= 1 && m <= 9) || (m >= 11 && m <= 14) || (m >= 20 && m <= 23))) throw MathFailure.invalid("mode 1..9, 11..14, 20..23");
        return cached("s82dstrat" + m, () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            if (m >= 1 && m <= 4) { int k = m; Set<String> fps = new HashSet<>(); boolean screen = true; int gen = 0, top = 0;
                for (int i = 0; i < NF[k].length; i++) { int[] f = fpQ(rat(NF[k][i])); fps.add(Arrays.toString(f)); screen &= Arrays.equals(f, fpP(NF[k][i])); Object[] row = new Object[19]; row[0] = k; row[1] = i; for (int q = 0; q < 16; q++) row[2 + q] = f[q]; row[18] = 25 - f[0]; t.row(15030, row); gen = Math.max(gen, 25 - f[0]); }
                for (int[] nf : NF[k]) if (25 - fpQ(rat(nf))[0] == gen) top++;
                t.row(5030, k, NF[k].length, fps.size(), fps.size() == NF[k].length, screen, CITED[k], NF[k].length == CITED[k], gen, top); }
            else if (m == 5) { int[] w = generic5(); List<Rational[]> U = rat(w); int[] f = fpQ(U); t.row(5032, f[0], 25 - f[0], f[12], f[13], f[14]); }
            else if (m >= 6 && m <= 9) { int k = 10 - m; Set<String> fps = new HashSet<>(); boolean same = true;
                for (int i = 0; i < NF[k].length; i++) { List<Rational[]> U = rat(NF[k][i]); List<Object[]> Wp = Session82Rho.perp(Session82Rho.QQ, obj(U)); int[] f = Session82Rho.fingerprint(Session82Rho.QQ, Wp); int s0 = fpQ(U)[0]; fps.add(Arrays.toString(f)); same &= s0 == f[0]; t.row(15035, m, i, s0, f[0], s0 == f[0]); }
                t.row(5035, m, NF[k].length, fps.size(), fps.size() == NF[k].length, same); }
            else if (m >= 11 && m <= 14) { int k = m - 10; long[] cnt = new long[1]; Map<String, int[]> cls = Session82Rho.search(k, cnt); Set<String> nf = new HashSet<>(); for (int[] x : NF[k]) nf.add(Arrays.toString(fpP(x)));
                t.row(5038, k, cnt[0], cls.size(), nf.equals(cls.keySet())); }
            else if (m == 20) { Set<Integer> types = new TreeSet<>(); for (int i = 0; i < NF[2].length; i++) { List<Rational[]> U = rat(NF[2][i]); int ty = kronecker(U); types.add(ty); t.row(15036, i, ty, 25 - fpQ(U)[0]); }
                List<String> bl = kroneckerBlockLists(); t.row(5036, bl.size(), types.size(), bl.size() == types.size() && types.size() == NF[2].length); }
            else { int k = m - 19; int n = NF[k].length; int[][] F = new int[n][]; Map<String, Integer> byFp = new HashMap<>(); for (int i = 0; i < n; i++) { F[i] = fpP(NF[k][i]); byFp.put(Arrays.toString(F[i]), i); }
                boolean[][] edge = new boolean[n][n]; int certified = 0, allowed = 0; boolean lowers = true;
                for (int i = 0; i < n; i++) { List<Rational[]> U = rat(NF[k][i]);
                    for (int code = 0; code < 243; code++) { int[] w = new int[5]; int c = code; for (int q = 0; q < 5; q++) { w[q] = c % 3; c /= 3; }
                        List<Rational[]> L = initial(U, w); List<long[]> Lp = new ArrayList<>(); for (Rational[] r : L) { long[] o = new long[10]; for (int q = 0; q < 10; q++) o[q] = modP(r[q]); Lp.add(o); }
                        Integer j = byFp.get(Arrays.toString(Session82Rho.FastP.fp(Lp))); if (j == null || j == i || edge[i][j]) continue;
                        // exact confirmation of the limit's fingerprint
                        if (!Arrays.equals(fpQ(L), fpQ(rat(NF[k][j])))) continue; edge[i][j] = true; certified++; lowers &= F[j][0] > F[i][0]; t.row(15037, k, i, j, code); } }
                for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) if (F[j][0] > F[i][0]) allowed++;
                t.row(5037, k, certified, allowed, lowers); }
            return t.matrix(); });
    }
    /** First pool 5-subset with scalar-only stabiliser (deterministic lexicographic scan, F_p screening; certified exactly by the caller). */
    static int[] generic5() { return Session78Base.memo("s82gen5", () -> { int n = Session82Rho.pool().size(); int[] c = {0, 1, 2, 3, 4};
        List<long[]> P0 = Session82Rho.pool();
        while (true) { List<long[]> U = new ArrayList<>(); for (int i : c) U.add(P0.get(i)); if (Session82Rho.FastP.rank(U.toArray(new long[0][]), 10) == 5 && Session82Rho.FastP.fp(U)[0] == 1) return c.clone();
            int i = 4; while (i >= 0 && c[i] == n - 5 + i) i--; if (i < 0) throw MathFailure.undefined("no generic 5-subset in the pool"); c[i]++; for (int j = i + 1; j < 5; j++) c[j] = c[j - 1] + 1; } }); }
}
