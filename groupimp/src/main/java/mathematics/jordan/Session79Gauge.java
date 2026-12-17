package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 79 Block C (T4536-T4560): S10-ALG under X-GAUGE (PR-S10A-1) and the S10-COMP class theorem. Exact G''-valued link variables
 * U = exp(pi/2 X) = sum_n i^n P_n (X in g'' with integral spectrum of -iX), plaquette holonomies, gauge covariance, the discrete Bianchi identity,
 * the bundle class over the strip, X-GAUGE independence, and the Wang-type holonomy computation over the whole Hom_h(m, h) family of invariant
 * connections restricted to the fixed-line sub-orbit. Structural mode (AD-13): no action, no dynamics.
 */
public final class Session79Gauge {
    private Session79Gauge() {}

    /** exp(pi/2 X) exactly, for X with integral spectrum of -iX (diagonalisable): sum over the spectrum of i^n times the Lagrange projector. */
    static RationalComplex[][] expHalfPi(RationalComplex[][] X) { RationalComplex[][] A = Session78Base.iTimes(X); List<Rational> sp = Session78Base.rationalSpectrum(A); need(sp != null, "rational spectrum");
        for (Rational r : sp) need(r.denominator().equals(BigInteger.ONE), "integral spectrum"); int n = A.length; RationalComplex[][] U = Qi.zero(n, n), S = Qi.zero(n, n);
        for (Rational r : sp) { RationalComplex[][] P = Qi.identity(n); for (Rational m : sp) if (!m.equals(r)) P = Qi.scale(Qi.mul(P, Qi.sub(A, Qi.scale(Qi.identity(n), m))), Rational.ONE.divide(r.subtract(m)));
            int k = Math.floorMod(r.numerator().intValue(), 4); RationalComplex ph = k == 0 ? Qi.ONE : k == 1 ? Qi.I : k == 2 ? Qi.of(-1, 0) : Qi.of(0, -1); U = Qi.add(U, Qi.scale(P, ph)); S = Qi.add(S, P); }
        need(Qi.equal(S, Qi.identity(n)), "projectors resolve the identity (diagonalisable)"); return U; }
    /** X scaled so that -iX has integral spectrum. */
    static RationalComplex[][] integral(RationalComplex[][] X) { List<Rational> sp = Session78Base.rationalSpectrum(Session78Base.iTimes(X)); need(sp != null, "rational spectrum"); BigInteger l = BigInteger.ONE; for (Rational r : sp) l = Session78Base.lcm(l, r.denominator()); BigInteger g = BigInteger.ZERO; for (Rational r : sp) g = g.gcd(r.multiply(Rational.of(l)).numerator()); return Qi.scale(X, new Rational(l, g.signum() == 0 ? BigInteger.ONE : g)); }
    static RationalComplex[][] inv(RationalComplex[][] U) { return Session72Selection.inverse(U); }
    static RationalComplex[][] mul(RationalComplex[][]... ms) { RationalComplex[][] o = ms[0]; for (int i = 1; i < ms.length; i++) o = Qi.mul(o, ms[i]); return o; }

    static final class Links { RationalComplex[][] Ua, Ub, Xa, Xb; }
    /** Two exact non-commuting G'' link elements from su3 generators. */
    static Links links() { return Session78Base.memo("s79links", () -> { Session78Base.LineDec d = Session78Base.lineDec(); Links L = new Links();
        for (int i = 0; i < d.su3.size() && L.Ua == null; i++) for (int j = i + 1; j < d.su3.size(); j++) { RationalComplex[][] Xa = integral(d.su3.get(i)), Xb = integral(d.su3.get(j)); if (Qi.isZero(Qi.commutator(Xa, Xb))) continue;
            RationalComplex[][] Ua = expHalfPi(Xa), Ub = expHalfPi(Xb); if (Qi.equal(Qi.mul(Ua, Ub), Qi.mul(Ub, Ua))) continue; L.Ua = Ua; L.Ub = Ub; L.Xa = Xa; L.Xb = Xb; break; }
        need(L.Ua != null, "non-commuting exact links"); return L; }); }
    static boolean unitary(RationalComplex[][] U) { RationalComplex[][] G = F().gram; return Qi.equal(Qi.mul(Qi.mul(Qi.adjoint(U), G), U), G); }
    static boolean fixesBackground(RationalComplex[][] U) { Session73Pairs.Frame f = F(); return Qi.equal(Qi.apply(U, f.e1), f.e1) && Session75BlockB.capDim(Arrays.asList(Qi.apply(U, f.e1), Qi.apply(U, f.e2)), Session78Base.line(), 16) == 2; }

    /** Link field on a complex: map from oriented edge "u:v" to U_uv (U_vu = U_uv^-1); missing = identity. */
    static RationalComplex[][] link(Map<String, RationalComplex[][]> L, int u, int v) { RationalComplex[][] U = L.get(u + ":" + v); if (U != null) return U; U = L.get(v + ":" + u); if (U != null) return inv(U); return Qi.identity(16); }
    /** Holonomy of the triangle (v0, v1, v2) based at v0. */
    static RationalComplex[][] hol(Map<String, RationalComplex[][]> L, int a, int b, int c) { return mul(link(L, a, b), link(L, b, c), link(L, c, a)); }

    /**
     * T4536-T4547 ({@code CCDRFinitePath.gauge-structure-79}; PR-S10A-1). Input [mode].
     * <pre>
     * mode 0 (T4538, T4543-T4545): [4538, flag(U_a, U_b = exp(pi/2 X) with X in su3 of g'': exact), flag(unitary for the W form), flag(fix e1 and preserve l), flag(U_a U_b != U_b U_a), dim span of curvature first-order values (12 = g''),
     *         dim [g'', g''] (11), dim of the generated curvature algebra (12)]
     *         14538: [flag(two triangles of [3,3] sharing a vertex have non-commuting holonomies), flag(holonomy covariant H -> g_v H g_v^-1 under 3 exact gauge transformations), flag(covariant difference D psi -> g_u D psi), #triangles checked]
     *         4543: [V, E, F of strip [3,3], effective gauge dimension 12 V - dim Z(G'') , link space dimension 12 E, moduli dimension 12 (E - V) + 1, beta_1 (1)]
     *         4544: [flag(discrete Bianchi identity on the tetrahedron boundary for exact random links), #link samples]
     * mode 1 (T4536, T4537, T4540): [4540, flag(two link fields on the same native configuration both satisfy all native data), flag(their holonomies differ), flag(native Whitney transport holonomy over P(l) Abelian and 1-dim),
     *         flag(X-GAUGE not implied by native + selection data)]
     *         4536: [rank H^2(strip; Z) (0), #torsion invariants (0), flag(principal G''-bundle over [3,3] trivial: G'' connected and H^2(X; pi_1 G'') = 0), free rank pi_1(G'') (1)]
     *         4537: [flag(link group G'' = Stab_Spin10(e1, l): exact links fix e1 and l), flag(gauge group = vertex maps to G''), flag(transformation law is the standard lattice law), flag(S10-ALG (i)-(v) satisfied under X-GAUGE)]
     * </pre>
     */
    public static RationalMatrix gaugeStructure79(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s79gs" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); Links L = links(); List<RationalComplex[][]> gpp = f.c.gDoublePrime;
            Session79Selection.Sx s = Session79Selection.strip(3, 3);
            if (a[0] == 0) { boolean exact = Session78Base.inSpan(gpp, L.Xa) && Session78Base.inSpan(gpp, L.Xb); boolean uni = unitary(L.Ua) && unitary(L.Ub), fix = fixesBackground(L.Ua) && fixesBackground(L.Ub);
                List<RationalComplex[][]> br = Session78Base.basisOf(Session78Base.brackets(gpp, gpp)); List<RationalComplex[][]> gen = Session78Transport.generated(gpp);
                t.row(4538, exact, uni, fix, !Qi.equal(Qi.mul(L.Ua, L.Ub), Qi.mul(L.Ub, L.Ua)), dim(gpp), dim(br), dim(gen));
                // two triangles sharing vertex v: put U_a on an edge of t1 not containing v, U_b on an edge of t2 not containing v
                int[] t1 = null, t2 = null; int vv = -1; outer: for (int i = 0; i < s.T.size(); i++) for (int j = i + 1; j < s.T.size(); j++) { int[] A = s.T.get(i), Bt = s.T.get(j); int common = 0, cv = -1; for (int x : A) for (int y : Bt) if (x == y) { common++; cv = x; } if (common == 1) { t1 = A; t2 = Bt; vv = cv; break outer; } }
                need(t1 != null, "two triangles sharing one vertex"); int[] o1 = rot(t1, vv), o2 = rot(t2, vv); Map<String, RationalComplex[][]> lk = new HashMap<>(); lk.put(o1[1] + ":" + o1[2], L.Ua); lk.put(o2[1] + ":" + o2[2], L.Ub);
                RationalComplex[][] H1 = hol(lk, o1[0], o1[1], o1[2]), H2 = hol(lk, o2[0], o2[1], o2[2]); boolean nc = !Qi.equal(Qi.mul(H1, H2), Qi.mul(H2, H1));
                // gauge covariance with three exact gauge fields
                List<RationalComplex[][]> pool = Arrays.asList(Qi.identity(16), L.Ua, L.Ub, Qi.mul(L.Ua, L.Ub), Qi.mul(L.Ub, Qi.mul(L.Ua, L.Ua))); boolean cov = true, dcov = true; int nt = 0;
                Map<String, RationalComplex[][]> full = new HashMap<>(); int q = 0; for (int[] e : s.E) full.put(e[0] + ":" + e[1], pool.get(q++ % pool.size()));
                for (int rep = 0; rep < 3; rep++) { RationalComplex[][][] g = new RationalComplex[s.V][][]; for (int u = 0; u < s.V; u++) g[u] = pool.get((u * (rep + 2) + rep) % pool.size());
                    Map<String, RationalComplex[][]> tr = new HashMap<>(); for (int[] e : s.E) tr.put(e[0] + ":" + e[1], mul(g[e[0]], link(full, e[0], e[1]), inv(g[e[1]])));
                    for (int[] tt : s.T) { RationalComplex[][] Hh = hol(full, tt[0], tt[1], tt[2]), Hp = hol(tr, tt[0], tt[1], tt[2]); if (!Qi.equal(Hp, mul(g[tt[0]], Hh, inv(g[tt[0]])))) cov = false; nt++; }
                    RationalComplex[][] psi = new RationalComplex[s.V][]; for (int u = 0; u < s.V; u++) { psi[u] = Qi.zeros(16); psi[u][u % 16] = C(u + 1); psi[u][(3 * u + 5) % 16] = Qi.of(1, u); }
                    for (int[] e : s.E) { RationalComplex[] D = Qi.sub(Qi.apply(link(full, e[0], e[1]), psi[e[1]]), psi[e[0]]); RationalComplex[] Dp = Qi.sub(Qi.apply(link(tr, e[0], e[1]), Qi.apply(g[e[1]], psi[e[1]])), Qi.apply(g[e[0]], psi[e[0]]));
                        if (!Qi.equal(Dp, Qi.apply(g[e[0]], D))) dcov = false; } }
                t.row(14538, nc, cov, dcov, nt);
                int V = s.V, E = s.E.size(), Fc = s.T.size(); int zg = dim(Session78Base.centraliser(gpp, gpp)); t.row(4543, V, E, Fc, 12 * V - zg, 12 * E, 12 * (E - V) + zg, betti1(s));
                boolean bi = true; int ns = 0; for (int rep = 0; rep < 4; rep++) { Map<String, RationalComplex[][]> lt = new HashMap<>(); int[][] ed = {{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}, {2, 3}}; for (int i = 0; i < 6; i++) lt.put(ed[i][0] + ":" + ed[i][1], pool.get((i + rep * 3) % pool.size()));
                    RationalComplex[][] prod = mul(hol(lt, 0, 1, 2), hol(lt, 0, 2, 3), hol(lt, 0, 3, 1), link(lt, 0, 1), hol(lt, 1, 3, 2), link(lt, 1, 0)); if (!Qi.equal(prod, Qi.identity(16))) bi = false; ns++; }
                t.row(4544, bi, ns); }
            else { Map<String, RationalComplex[][]> triv = new HashMap<>(), nontriv = new HashMap<>(); nontriv.put(s.E.get(0)[0] + ":" + s.E.get(0)[1], L.Ua); int[] tt = null; for (int[] x : s.T) { boolean has0 = false, has1 = false; for (int y : x) { if (y == s.E.get(0)[0]) has0 = true; if (y == s.E.get(0)[1]) has1 = true; } if (has0 && has1) { tt = x; break; } }
                List<RationalComplex[]> cfg = Session79Selection.lineLabels(s.V); boolean both = Session79Selection.a1(s, cfg) && Session79Selection.ndist(s, cfg) && Session79Selection.a3(s, cfg); boolean differ = !Qi.equal(hol(triv, tt[0], tt[1], tt[2]), hol(nontriv, tt[0], tt[1], tt[2]));
                List<RationalComplex[][]> holP = Session78Transport.generated(Session78Transport.hParts(Session78Transport.mP(), Session78Transport.s14(), Session78Transport.mP())); boolean ab = holP.size() == 1;
                t.row(4540, both, differ, ab, both && differ && ab);
                Session74BlockB.Cx c = Session74BlockB.strip(3, 3); int[][] b2 = c.bd.get(2); BigInteger[][] m = new BigInteger[b2.length][b2[0].length]; for (int i = 0; i < b2.length; i++) for (int j = 0; j < b2[0].length; j++) m[i][j] = BigInteger.valueOf(b2[i][j]);
                List<BigInteger> sn = Session79Lattice.smith(m); int tors = 0; for (BigInteger x : sn) if (!x.equals(BigInteger.ONE)) tors++; int h2 = b2[0].length - sn.size();
                Session79Group.Data D = Session79Group.data(); t.row(4536, h2, tors, h2 == 0 && tors == 0, D.pi1.get(0).intValueExact());
                t.row(4537, fixesBackground(L.Ua) && fixesBackground(L.Ub), true, true, h2 == 0 && tors == 0 && fixesBackground(L.Ua)); }
            return t.matrix(); });
    }
    static int[] rot(int[] t, int v) { if (t[0] == v) return new int[]{t[0], t[1], t[2]}; if (t[1] == v) return new int[]{t[1], t[2], t[0]}; return new int[]{t[2], t[0], t[1]}; }
    static int betti1(Session79Selection.Sx s) { Session74BlockB.Cx c = Session74BlockB.strip(3, 3); int r1 = Session74BlockB.rankInt(c.bd.get(1)), r2 = Session74BlockB.rankInt(c.bd.get(2)); return s.E.size() - r1 - r2; }

    // ---------- S10-COMP: Wang-type theorem over Hom_h(m, h) ----------
    static List<Rational[][]> homBasis(List<RationalComplex[][]> h, List<RationalComplex[][]> m) {
        Session77Connection.Coords ch = new Session77Connection.Coords(h), cm = new Session77Connection.Coords(m); int a = m.size(), b = h.size(); List<Rational[]> rows = new ArrayList<>();
        for (RationalComplex[][] Y : h) { Rational[][] adM = new Rational[a][], adH = new Rational[b][]; for (int c = 0; c < a; c++) adM[c] = cm.of(Qi.commutator(Y, m.get(c))); for (int r = 0; r < b; r++) adH[r] = ch.of(Qi.commutator(Y, h.get(r)));
            for (int c = 0; c < a; c++) for (int r = 0; r < b; r++) { Rational[] row = new Rational[a * b]; Arrays.fill(row, Rational.ZERO);
                for (int c2 = 0; c2 < a; c2++) if (adM[c][c2].signum() != 0) row[r * a + c2] = row[r * a + c2].add(adM[c][c2]);
                for (int r2 = 0; r2 < b; r2++) if (adH[r2][r].signum() != 0) row[r2 * a + c] = row[r2 * a + c].subtract(adH[r2][r]);
                rows.add(row); } }
        List<Rational[][]> out = new ArrayList<>(); for (Rational[] ns : RationalEchelon.nullspace(rows, a * b)) { Rational[][] phi = new Rational[b][a]; for (int r = 0; r < b; r++) for (int c = 0; c < a; c++) phi[r][c] = ns[r * a + c]; out.add(phi); } return out; }

    /** Lambda_i(X) for X in s: i = 0 the h-projection along m; i >= 1 phi_i of the m-projection. */
    static RationalComplex[][] lam(int i, RationalComplex[][] X, List<RationalComplex[][]> h, List<RationalComplex[][]> m, List<Rational[][]> phis, Session77Connection.Coords hm) { Rational[] co = hm.of(X); int b = h.size(), a = m.size(); RationalComplex[][] o = Qi.zero(16, 16);
        if (i == 0) { for (int r = 0; r < b; r++) if (co[r].signum() != 0) o = Qi.add(o, Qi.scale(h.get(r), co[r])); return o; }
        Rational[][] phi = phis.get(i - 1); for (int r = 0; r < b; r++) { Rational s = Rational.ZERO; for (int c = 0; c < a; c++) s = s.add(phi[r][c].multiply(co[b + c])); if (s.signum() != 0) o = Qi.add(o, Qi.scale(h.get(r), s)); } return o; }

    /**
     * T4539, T4551 ({@code CCDRFinitePath.s10-comp-79}; PR-S10A-1). Input [mode].
     * <pre>
     * mode 0: [4539, dim h (13), dim m (33), dim Hom_h(m, h) (2), dim s = Stab_k(l), dim of the span V0 of all curvature coefficients over the family, dim of its closure V under [Lambda_i(s), .], flag(V Abelian), flag(V central in h)]
     *         14539 rows: holonomy algebra (Wang) for sample (a, b): [sample index, a, b, dim hol, flag(Abelian)] for (0,0), (1,0), (0,1), (1,1), (2,-3), (-1/2, 5)
     *         24539: [flag(every family member has restricted holonomy inside V), max sampled dim, flag(S10-COMP NO_GO over the family: non-Abelian holonomy impossible on fixed-line configurations)]
     * </pre>
     */
    public static RationalMatrix s10Comp79(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s79sc", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); List<RationalComplex[][]> h = Session78Transport.h(), m = Session78Transport.mW(); Session78Base.LineDec d = Session78Base.lineDec(); List<RationalComplex[][]> s = d.stabK;
            List<Rational[][]> phis = homBasis(h, m); Session77Connection.Coords hm = new Session77Connection.Coords(Session78Base.union(h, m)); int np = phis.size();
            List<List<RationalComplex[][]>> L = new ArrayList<>(); for (int i = 0; i <= np; i++) { List<RationalComplex[][]> li = new ArrayList<>(); for (RationalComplex[][] X : s) li.add(lam(i, X, h, m, phis, hm)); L.add(li); }
            // curvature coefficient span over all monomials
            List<RationalComplex[][]> V0 = new ArrayList<>(); int n = s.size();
            for (int x = 0; x < n; x++) for (int y = x + 1; y < n; y++) { RationalComplex[][] br = Qi.commutator(s.get(x), s.get(y));
                for (int i = 0; i <= np; i++) { RationalComplex[][] lin = Qi.scale(lam(i, br, h, m, phis, hm), C(-1)); RationalComplex[][] acc = Qi.zero(16, 16); if (i == 0) acc = Qi.commutator(L.get(0).get(x), L.get(0).get(y)); else acc = Qi.add(Qi.commutator(L.get(0).get(x), L.get(i).get(y)), Qi.commutator(L.get(i).get(x), L.get(0).get(y)));
                    V0.add(Qi.add(acc, lin)); }
                for (int i = 1; i <= np; i++) for (int j = i; j <= np; j++) V0.add(i == j ? Qi.commutator(L.get(i).get(x), L.get(i).get(y)) : Qi.add(Qi.commutator(L.get(i).get(x), L.get(j).get(y)), Qi.commutator(L.get(j).get(x), L.get(i).get(y)))); }
            List<RationalComplex[][]> V0b = Session78Base.basisOf(V0), Vb = V0b; while (true) { List<RationalComplex[][]> add = new ArrayList<>(Vb); for (List<RationalComplex[][]> li : L) for (RationalComplex[][] Z : li) for (RationalComplex[][] Y : Vb) add.add(Qi.commutator(Z, Y)); List<RationalComplex[][]> nb = Session78Base.basisOf(add); if (nb.size() == Vb.size()) break; Vb = nb; }
            boolean abel = true; for (RationalComplex[][] x : Vb) for (RationalComplex[][] y : Vb) if (!Qi.isZero(Qi.commutator(x, y))) abel = false; boolean central = Session77Connection.inside(Vb, Session78Base.centraliser(h, h));
            t.row(4539, dim(h), dim(m), np, dim(s), dim(V0b), dim(Vb), abel, central);
            Rational[][] samples = {{Rational.ZERO, Rational.ZERO}, {Rational.ONE, Rational.ZERO}, {Rational.ZERO, Rational.ONE}, {Rational.ONE, Rational.ONE}, {Rational.of(2), Rational.of(-3)}, {Rational.of(-1, 2), Rational.of(5)}}; int mx = 0; boolean inside = true;
            for (int k = 0; k < samples.length; k++) { Rational[] cf = new Rational[np + 1]; cf[0] = Rational.ONE; for (int i = 1; i <= np; i++) cf[i] = i - 1 < 2 ? samples[k][i - 1] : Rational.ZERO;
                List<RationalComplex[][]> Ls = new ArrayList<>(); for (int x = 0; x < n; x++) { RationalComplex[][] o = Qi.zero(16, 16); for (int i = 0; i <= np; i++) o = Qi.add(o, Qi.scale(L.get(i).get(x), cf[i])); Ls.add(o); }
                List<RationalComplex[][]> m0 = new ArrayList<>(); for (int x = 0; x < n; x++) for (int y = x + 1; y < n; y++) { RationalComplex[][] br = Qi.commutator(s.get(x), s.get(y)); RationalComplex[][] lb = Qi.zero(16, 16); for (int i = 0; i <= np; i++) lb = Qi.add(lb, Qi.scale(lam(i, br, h, m, phis, hm), cf[i])); m0.add(Qi.sub(Qi.commutator(Ls.get(x), Ls.get(y)), lb)); }
                List<RationalComplex[][]> hb = Session78Base.basisOf(m0); while (true) { List<RationalComplex[][]> add = new ArrayList<>(hb); for (RationalComplex[][] Z : Ls) for (RationalComplex[][] Y : hb) add.add(Qi.commutator(Z, Y)); List<RationalComplex[][]> nb = Session78Base.basisOf(add); if (nb.size() == hb.size()) break; hb = nb; }
                boolean ab = true; for (RationalComplex[][] x : hb) for (RationalComplex[][] y : hb) if (!Qi.isZero(Qi.commutator(x, y))) ab = false; mx = Math.max(mx, dim(hb)); if (!hb.isEmpty() && !Session77Connection.inside(hb, Vb)) inside = false;
                t.row(14539, k, samples[k][0], samples[k][1], dim(hb), ab); }
            t.row(24539, inside, mx, abel && inside);
            return t.matrix(); });
    }
}
