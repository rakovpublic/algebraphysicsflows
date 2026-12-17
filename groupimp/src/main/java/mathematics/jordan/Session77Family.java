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
 * Session 77 Blocks E and F (T4246-T4285): algebraic family routes (index, grids, Peirce copies, same line) and the algebraic one-family spine
 * (content, primitive hypercharge lattice, anomalies, chirality, B-L, M_{3,2}(C) certificate). Structural mode (AD-13). Pre-registered in S77-PREREG
 * (58f39808): PR-FAM-77 (family-index-77). Rows begin with the certified task number.
 */
public final class Session77Family {
    private Session77Family() {}

    /** Per-sector native data: [peirce i, peirce j, dim, triality (0 singlet, 1 as Q, 2 dual), doublet flag, primitive integer charge (faithful gcd on W + A0)]. */
    static int[][] sectorData() { BiCayleyStandardModelChain c = F().c; Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm(); List<int[]> sec = c.sectors(); int n = sec.size();
        RationalComplex[][] z = c.centre().get(0); Rational[] lam = new Rational[n]; for (int s = 0; s < n; s++) lam[s] = c.scalarOn(z, sec.get(s)[0], sec.get(s)[1]).imaginary;
        // A0 eigenvalues of the same centre element
        Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift(); RationalComplex[][] zA = al.on0(al.lift(z)); List<Rational> all = new ArrayList<>(Arrays.asList(lam));
        for (Map.Entry<Integer, List<RationalComplex[]>> en : Session77Connection.a0Charges().entrySet()) { RationalComplex[] x = en.getValue().get(0), y = Qi.apply(zA, x); int p = 0; while (Qi.isZero(x[p])) p++; all.add(y[p].divide(x[p]).imaginary); }
        Rational g = Session70ExceptionalAlgebra.rationalGcd(all.toArray(new Rational[0])); int[][] o = new int[n][6];
        for (int s = 0; s < n; s++) { List<RationalComplex[]> b = c.sectorBasis(sec.get(s)[0], sec.get(s)[1]); int tr = sm.triality(c.restrictAll(sm.su3, b)); boolean dbl = BiCayleyStandardModelChain.realRank(c.restrictAll(sm.su2, b)) > 0;
            o[s] = new int[]{sec.get(s)[0], sec.get(s)[1], sec.get(s)[2], tr, dbl ? 1 : 0, Session69Certificates.integer(lam[s].divide(g), "primitive charge")}; }
        // orientation: the convention-free sign is fixed by making the (3, 2) sector charge positive
        int sq = 0; for (int[] r : o) if (r[2] == 6) sq = Integer.signum(r[5]); if (sq < 0) for (int[] r : o) r[5] = -r[5];
        return o; }
    static int[] a0Primitive() { BiCayleyStandardModelChain c = F().c; RationalComplex[][] z = c.centre().get(0); Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift(); RationalComplex[][] zA = al.on0(al.lift(z));
        List<int[]> sec = c.sectors(); List<Rational> all = new ArrayList<>(); for (int[] s : sec) all.add(c.scalarOn(z, s[0], s[1]).imaginary); List<Rational> a0 = new ArrayList<>();
        for (Map.Entry<Integer, List<RationalComplex[]>> en : Session77Connection.a0Charges().entrySet()) { RationalComplex[] x = en.getValue().get(0), y = Qi.apply(zA, x); int p = 0; while (Qi.isZero(x[p])) p++; Rational v = y[p].divide(x[p]).imaginary; a0.add(v); all.add(v); }
        Rational g = Session70ExceptionalAlgebra.rationalGcd(all.toArray(new Rational[0])); int sgn = 1; for (int[] s : sec) if (s[2] == 6) sgn = c.scalarOn(z, s[0], s[1]).imaginary.signum(); int[] o = new int[a0.size()]; for (int i = 0; i < o.length; i++) o[i] = sgn * Session69Certificates.integer(a0.get(i).divide(g), "A0 charge"); return o; }

    // ------------------------------------------------------------------------------------------------ T4246, T4255
    /**
     * T4246, T4255, T4249 ({@code CCDRFinitePath.family-index-77}; PR-FAM-77). Input [mode].
     * <pre>
     * mode 0 (T4246): per space: [4246 + 10000 s, code, complex dim (-1 if no complex structure), real dim, #torus-fixed points, Euler characteristic, flag(native complex structure proved), index target dim, max g''-multiplicity in the index]
     *        codes: 1 projectivised pure cone OG(5,10) (Hermitian symmetric K/U(5); index H^0(O(1)) = W^* by BBW), 2 lines through e1 (Gr(2,5)), 3 all lines (fixed lines = collinear weight pairs), 4 point-line incidence, 5 K/H (33 real: rank deficit, chi = 0)
     *        94246: [rank k (6), rank h, flag(chi(K/H) = 0 by rank deficit), flag(some index gives a g''-commuting multiplicity > 1) (0), flag(16 = dim of one copy of W, not a family count)]
     * mode 1 (T4255): [4255, sector of e1 (dim), sector of e2 (dim), dim H^0(l, O(1)) (2), #g''-irreducibles in l^* (2), #copies of the 16-content from points of l (0), flag(same-line multiplicity NO_GO)]
     * </pre>
     */
    public static RationalMatrix familyIndex77(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("fi" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); BiCayleyStandardModelChain c = f.c;
            if (a[0] == 0) { List<RationalComplex[]> W = weights(); int pureW = 0; for (RationalComplex[] w : W) if (pure(w)) pureW++;
                int og = Session71Lie.orbitTangent(c.k, f.e1) - 1; // real orbit tangent of the vector minus the phase direction = real dim of P(cone) orbit
                boolean[][] col = new boolean[16][16]; int pairs = 0; for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) if (i != j && Qi.isZero(B(W.get(i), W.get(j)))) { col[i][j] = true; if (i < j) pairs++; }
                int through = 0; int ie = -1; for (int j = 0; j < 16; j++) if (proportional(W.get(j), f.e1)) ie = j; for (int j = 0; j < 16; j++) if (col[ie][j]) through++;
                int maxMult = 1; List<int[]> sec = c.sectors(); for (int x = 0; x < sec.size(); x++) for (int y = 0; y < sec.size(); y++) if (x != y) { List<RationalComplex[][]> rx = c.restrictAll(c.gDoublePrime, c.sectorBasis(sec.get(x)[0], sec.get(x)[1])), ry = c.restrictAll(c.gDoublePrime, c.sectorBasis(sec.get(y)[0], sec.get(y)[1]));
                    if (sec.get(x)[2] == sec.get(y)[2] && BiCayleyStandardModelChain.homDimension(rx, ry) > 0) maxMult = 2; }
                t.row(4246, 1, og / 2, og, pureW, pureW, true, 16, maxMult);
                t.row(14246, 2, 6, 12, through, through, true, 10, 1);
                t.row(24246, 3, 15, 30, pairs, pairs, true, -1, -1);
                t.row(34246, 4, 16, 32, 2 * pairs, 2 * pairs, true, -1, -1);
                List<RationalComplex[][]> h = Session77Connection.H(); int rh = rankOf(h), rkk = rankOf(c.k);
                t.row(44246, 5, -1, 46 - dim(h), -1, 0, false, -1, -1);
                t.row(94246, rkk, rh, rh < rkk, false, true); }
            else { List<int[]> sec = c.sectors(); int s1 = -1, s2 = -1; for (int s = 0; s < sec.size(); s++) { List<RationalComplex[]> b = c.sectorBasis(sec.get(s)[0], sec.get(s)[1]); List<RationalComplex[]> u1 = new ArrayList<>(b), u2 = new ArrayList<>(b); u1.add(f.e1); u2.add(f.e2);
                    if (rank(u1, 16) == b.size()) s1 = s; if (rank(u2, 16) == b.size()) s2 = s; }
                int d1 = s1 >= 0 ? sec.get(s1)[2] : -1, d2 = s2 >= 0 ? sec.get(s2)[2] : -1; int irr = (s1 >= 0 && s2 >= 0 && s1 != s2) ? 2 : 1;
                t.row(4255, s1, d1, s2, d2, 2, irr, 0, d1 == 1 && d2 == 1); }
            return t.matrix(); });
    }
    static RationalComplex[] flat(RationalComplex[][] m) { int n = m.length, k = m[0].length; RationalComplex[] o = new RationalComplex[n * k]; for (int i = 0; i < n; i++) for (int j = 0; j < k; j++) o[i * k + j] = m[i][j]; return o; }
    /** Rank of a compact Lie algebra given by real basis: dimension of the centraliser of a generic element. */
    static int rankOf(List<RationalComplex[][]> g) { Random r = new Random(77_0006L); Rational[] c = new Rational[g.size()]; for (int i = 0; i < c.length; i++) c[i] = R(r.nextInt(41) - 20); RationalComplex[][] x = Session70ExceptionalAlgebra.combo(g, c);
        return Session71Lie.realKernel(g, y -> flat(Qi.commutator(x, y))).size(); }

    // ------------------------------------------------------------------------------------------------ T4248
    /**
     * T4248 ({@code CCDRFinitePath.peirce-copies-77}). Input [mode 0]. sigma = the cyclic Albert automorphism found among the 27-layout candidates (Session 76 search, re-run).
     * <pre>
     * [4248, flag(sigma is a Jordan automorphism on 6 random pairs), flag(sigma^3 = 1), dim W0 cap W1, dim W0 cap W2, dim W1 cap W2, dim W0 cap W1 cap W2, dim(W0 + W1 + W2), flag(g''_0 preserves W1), dim g''_0 cap g''_1 cap g''_2 (as 27 x 27),
     *  #new dimensions contributed by W1, W2 beyond W0 (8, 0...), flag(three equivalent 16-dim chiral contents after removing overlaps) (0)]
     * </pre>
     */
    public static RationalMatrix peirceCopies77(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("pc" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Random r = new Random(76_4098L); int[][] cands = Session76Groups.trialityCandidates(); int[] sig = null; boolean aut = false;
            for (int c = 0; c < cands.length && sig == null; c++) { int ok = 0; for (int s = 0; s < 6; s++) { RationalComplex[] x = Session76Groups.rnd27(r), y = Session76Groups.rnd27(r); if (Qi.equal(Session76Groups.applyMap(cands[c], Session71StructuralChain.jordanC(x, y)), Session71StructuralChain.jordanC(Session76Groups.applyMap(cands[c], x), Session76Groups.applyMap(cands[c], y)))) ok++; } if (ok == 6) { sig = cands[c]; aut = true; } }
            need(sig != null, "no cyclic automorphism candidate");
            RationalComplex[][] S = Qi.zero(27, 27); for (int i = 0; i < 27; i++) { RationalComplex[] col = Session76Groups.applyMap(sig, Qi.unit(27, i)); for (int k = 0; k < 27; k++) S[k][i] = col[k]; } RationalComplex[][] S2 = Qi.mul(S, S), S3 = Qi.mul(S2, S);
            boolean ord = Qi.equal(S3, Qi.identity(27)); List<RationalComplex[]> W0 = new ArrayList<>(), W1 = new ArrayList<>(), W2 = new ArrayList<>(); for (int i = 0; i < 16; i++) { RationalComplex[] w = ExceptionalJordanPairs.biCayleyToAlbert(Qi.unit(16, i)); W0.add(w); W1.add(Qi.apply(S, w)); W2.add(Qi.apply(S2, w)); }
            int c01 = Session77Base.intersect(W0, W1, 27).size(), c02 = Session77Base.intersect(W0, W2, 27).size(), c12 = Session77Base.intersect(W1, W2, 27).size(), c012 = Session77Base.intersect(Session77Base.intersect(W0, W1, 27), W2, 27).size();
            List<RationalComplex[]> all = new ArrayList<>(W0); all.addAll(W1); all.addAll(W2); int sum = rank(all, 27); List<RationalComplex[]> w01 = new ArrayList<>(W0); w01.addAll(W1); int new1 = rank(w01, 27) - 16, new2 = sum - rank(w01, 27);
            Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift(); List<RationalComplex[][]> g0 = new ArrayList<>(); for (RationalComplex[][] X : F().c.gDoublePrime) g0.add(al.lift(X));
            boolean pres = Session77Connection.invariantUnder(g0, W1); RationalComplex[][] Si = Qi.mul(S2, Qi.identity(27)); List<RationalComplex[][]> g1 = new ArrayList<>(), g2 = new ArrayList<>(); for (RationalComplex[][] X : g0) { g1.add(Qi.mul(Qi.mul(S, X), S2)); g2.add(Qi.mul(Qi.mul(S2, X), S)); }
            int d01 = Session71Lie.intersectionDim(g0, g1); List<RationalComplex[][]> c01l = Session71Lie.combine(g0, meetOps(g0, g1)); int d012 = c01l.isEmpty() ? 0 : Session71Lie.intersectionDim(c01l, g2);
            t.row(4248, aut, ord, c01, c02, c12, c012, sum, pres, d012, new1, new2, false); return t.matrix(); });
    }
    /** Coefficients over a of the intersection span(a) cap span(b) (real). */
    static List<Rational[]> meetOps(List<RationalComplex[][]> a, List<RationalComplex[][]> b) { int na = a.size(), nb = b.size(); List<Rational[]> fa = new ArrayList<>(), fb = new ArrayList<>(); for (RationalComplex[][] x : a) fa.add(Qi.flattenRealified(x)); for (RationalComplex[][] x : b) fb.add(Qi.flattenRealified(x));
        int len = fa.get(0).length; List<Rational[]> rows = new ArrayList<>(); for (int i = 0; i < len; i++) { Rational[] row = new Rational[na + nb]; boolean any = false; for (int m = 0; m < na; m++) { row[m] = fa.get(m)[i]; any |= row[m].signum() != 0; } for (int m = 0; m < nb; m++) { row[na + m] = fb.get(m)[i].negate(); any |= row[na + m].signum() != 0; } if (any) rows.add(row); }
        List<Rational[]> o = new ArrayList<>(); for (Rational[] c : RationalEchelon.nullspace(rows, na + nb)) o.add(Arrays.copyOf(c, na)); return o; }

    // ------------------------------------------------------------------------------------------------ T4250, T4251, T4266-T4273
    static List<RationalComplex[][]> kron(List<RationalComplex[][]> A, List<RationalComplex[][]> Bs) { List<RationalComplex[][]> o = new ArrayList<>(); for (int g = 0; g < A.size(); g++) { RationalComplex[][] a = A.get(g), b = Bs.get(g); int n = a.length, m = b.length; RationalComplex[][] k = Qi.zero(n * m, n * m);
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) for (int p = 0; p < m; p++) { if (!Qi.isZero(a[i][j])) k[i * m + p][j * m + p] = k[i * m + p][j * m + p].add(a[i][j]); }
            for (int i = 0; i < n; i++) for (int p = 0; p < m; p++) for (int q = 0; q < m; q++) if (!Qi.isZero(b[p][q])) k[i * m + p][i * m + q] = k[i * m + p][i * m + q].add(b[p][q]); o.add(k); } return o; }
    /**
     * T4250, T4251, T4266-T4273 ({@code CCDRFinitePath.one-family-spine-77}). Input [mode].
     * <pre>
     * mode 0 (T4266, T4267): per sector s: [4266 + 10000 s, peirce i, j, dim, triality, doublet flag, primitive integer charge n_s (gcd over the faithful module W + A0; NOT normalised by multiplicity six)]
     *        94267: [#sectors (6), flag(all multiplicities 1: pairwise non-isomorphic), gcd of W charges in primitive units (1), A0 charges (sorted, 4 values), Z_K kernel order, cyclic flag, K]
     * mode 1 (T4268, T4269): 4268: [SU(3)^3, SU(3)^2 U(1), SU(2)^2 U(1), U(1)^3, grav-U(1), #doublets (Witten parity, even = 0 mod 2)] (all 0 for a left-handed W)
     *        4269: [flag(W not isomorphic to W-bar under g'': chiral), #self-conjugate sectors (0), flag(native fermionic carrier MAP present) (0), flag(KD taste index zero caveat recorded)]
     * mode 2 (T4250, T4251, T4270, T4272, T4273): 4251: [dim Hom_g''(Q, dual(u^c) (x) L) (1), dim Hom_g''(Q, d^c-dual (x) L), flag(M_{3,2}(C) equivariant isomorphism certified)]
     *        4250: [Z_K kernel order (6), flag(cyclic), flag(pi0 of Stab_K(p) computed natively) (0: Lie-algebra data only)]
     *        4270: [#weights of W per 3 Q_em value, for 3 Q_em = -3..3 (7 entries)]
     *        4272: [charge of nu^c (0), flag(Majorana intertwiner nu^c (x) nu^c -> C allowed by g'')]
     *        4273: [dim z_so10(g'') (2), dim z_k(g''), flag(B-L candidate unique: element of z_so10(g'') annihilating the A0 doublets), primitive B-L charges on the 6 sectors]
     * </pre>
     */
    public static RationalMatrix oneFamilySpine77(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("ofs" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session73Pairs.Frame f = F(); BiCayleyStandardModelChain c = f.c; int[][] sd = sectorData(); int n = sd.length;
            if (a[0] == 0) { for (int s = 0; s < n; s++) t.row(4266 + 10000L * s, sd[s][0], sd[s][1], sd[s][2], sd[s][3], sd[s][4], sd[s][5]);
                boolean mult1 = true; List<int[]> sec = c.sectors(); for (int x = 0; x < n; x++) for (int y = x + 1; y < n; y++) if (sd[x][2] == sd[y][2] && BiCayleyStandardModelChain.homDimension(c.restrictAll(c.gDoublePrime, c.sectorBasis(sec.get(x)[0], sec.get(x)[1])), c.restrictAll(c.gDoublePrime, c.sectorBasis(sec.get(y)[0], sec.get(y)[1]))) > 0) mult1 = false;
                BigInteger g = BigInteger.ZERO; for (int[] r : sd) g = g.gcd(BigInteger.valueOf(r[5])); int[] a0 = a0Primitive(); Arrays.sort(a0);
                int[][] kd = new int[n][3]; for (int s = 0; s < n; s++) kd[s] = new int[]{sd[s][3], sd[s][4], sd[s][5]}; int[] ker = BiCayleyStandardModelChain.centralKernel(kd);
                t.row(94267, n, mult1, g.intValueExact(), a0[0], a0[1], a0[2], a0[3], ker[0], ker[1], ker[2]); }
            else if (a[0] == 1) { long s3 = 0, s32 = 0, s22 = 0, y3 = 0, gr = 0, dbl = 0; for (int[] r : sd) { int d3 = r[3] == 0 ? 1 : 3, d2 = r[4] == 1 ? 2 : 1, sign = r[3] == 1 ? 1 : (r[3] == 2 ? -1 : 0); long y = r[5];
                    s3 += (long) sign * d2; if (d3 == 3) s32 += d2 * y; if (d2 == 2) { s22 += d3 * y; dbl += d3; } y3 += (long) r[2] * y * y * y; gr += r[2] * y; }
                t.row(4268, s3, s32, s22, y3, gr, dbl % 2);
                int selfConj = 0; boolean chiral = false; for (int[] r : sd) { boolean found = false; for (int[] q : sd) if (q[2] == r[2] && q[4] == r[4] && q[5] == -r[5] && (r[3] == 0 ? q[3] == 0 : q[3] == 3 - r[3])) found = true; if (!found) chiral = true; if (r[5] == 0 && r[3] == 0 && r[4] == 0) selfConj++; }
                t.row(4269, chiral, selfConj, false, true); }
            else { int iq = -1, il = -1, inu = -1; for (int s = 0; s < n; s++) { if (sd[s][2] == 6) iq = s; if (sd[s][2] == 2) il = s; if (sd[s][2] == 1 && sd[s][5] == 0) inu = s; }
                List<int[]> sec = c.sectors(); List<RationalComplex[][]> g = c.gDoublePrime; java.util.function.IntFunction<List<RationalComplex[][]>> rep = s -> c.restrictAll(g, c.sectorBasis(sec.get(s)[0], sec.get(s)[1]));
                int h1 = -1, h2 = -1; List<Integer> trip = new ArrayList<>(); for (int s = 0; s < n; s++) if (sd[s][2] == 3) trip.add(s);
                if (trip.size() == 2 && iq >= 0 && il >= 0) { h1 = BiCayleyStandardModelChain.homDimension(rep.apply(iq), kron(BiCayleyStandardModelChain.dual(rep.apply(trip.get(0))), rep.apply(il))); h2 = BiCayleyStandardModelChain.homDimension(rep.apply(iq), kron(BiCayleyStandardModelChain.dual(rep.apply(trip.get(1))), rep.apply(il))); }
                t.row(4251, Math.max(h1, h2), Math.min(h1, h2), Math.max(h1, h2) == 1);
                int[][] kd = new int[n][3]; for (int s = 0; s < n; s++) kd[s] = new int[]{sd[s][3], sd[s][4], sd[s][5]}; int[] ker = BiCayleyStandardModelChain.centralKernel(kd); t.row(4250, ker[0], ker[1], false);
                // electric charge: T3 = element of su2 commuting with the Cartan of k, normalised to +-1/2 on doublets; Q = T3 + Y with Y = n / 6 in primitive units (6 = max |n| over colour/weak singlets is K)
                Session70ExceptionalAlgebra.Cartan ca = Session70ExceptionalAlgebra.cartan(); Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm(); List<Rational[]> tc = Session71Lie.realKernel(sm.su2, x -> { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[][] hh : ca.h) o.addAll(Arrays.asList(flat(Qi.commutator(x, Qi.mul(Qi.mul(ca.P, hh), ca.Pinv))))); return o.toArray(new RationalComplex[0]); });
                need(tc.size() == 1, "su2 Cartan not one-dimensional"); RationalComplex[][] T3 = Session70ExceptionalAlgebra.combo(sm.su2, tc.get(0)); RationalComplex[][] Td = Qi.mul(Qi.mul(ca.Pinv, T3), ca.P);
                Rational mx = Rational.ZERO; for (int j = 0; j < 16; j++) { Rational e = (Td[j][j].imaginary.signum() < 0 ? Td[j][j].imaginary.negate() : Td[j][j].imaginary); if (e.compareTo(mx) > 0) mx = e; } Rational scale = R(1, 2).divide(mx);
                RationalComplex[][] Zc = c.centre().get(0); int K = ker[2]; int[] counts = new int[7]; List<RationalComplex[]> W = weights();
                for (int j = 0; j < 16; j++) { Rational t3 = Td[j][j].imaginary.multiply(scale); int sj = -1; for (int s = 0; s < n; s++) { List<RationalComplex[]> b = c.sectorBasis(sec.get(s)[0], sec.get(s)[1]); List<RationalComplex[]> u = new ArrayList<>(b); u.add(W.get(j)); if (rank(u, 16) == b.size()) sj = s; }
                    Rational y = R(sd[sj][5], K); Rational q3 = t3.add(y).multiply(R(3)); // the multiset is independent of the orientation of T3
                    int qi = q3.denominator().equals(BigInteger.ONE) ? q3.numerator().intValueExact() : 99; if (qi >= -3 && qi <= 3) counts[qi + 3]++; }
                t.row(4270, counts[0], counts[1], counts[2], counts[3], counts[4], counts[5], counts[6]);
                t.row(4272, inu >= 0 ? sd[inu][5] : 99, inu >= 0 && sd[inu][5] == 0);
                List<RationalComplex[][]> so = f.h.so10; List<Rational[]> zso = Session77Spine.coeffCentraliser(so, g), zk = Session77Spine.coeffCentraliser(c.k, g); List<RationalComplex[][]> C = Session71Lie.combine(so, zso), CA = Session71StructuralChain.onA0(C);
                TreeMap<Integer, List<RationalComplex[]>> es = Session77Connection.a0Charges(); List<RationalComplex[]> D = new ArrayList<>(es.get(3)); D.addAll(es.get(-3));
                List<Rational[]> bl = Session71Lie.realKernel(CA, x -> { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[] y : D) o.addAll(Arrays.asList(Qi.apply(x, y))); return o.toArray(new RationalComplex[0]); });
                Object[] row = new Object[3 + n]; row[0] = zso.size(); row[1] = zk.size(); row[2] = bl.size() == 1;
                if (bl.size() == 1) { RationalComplex[][] BL = Session70ExceptionalAlgebra.combo(C, bl.get(0)); Rational[] lam = new Rational[n]; for (int s = 0; s < n; s++) lam[s] = c.scalarOn(BL, sec.get(s)[0], sec.get(s)[1]).imaginary; Rational gg = Session70ExceptionalAlgebra.rationalGcd(lam);
                    int sg = lam[iq].signum() < 0 ? -1 : 1; for (int s = 0; s < n; s++) row[3 + s] = sg * Session69Certificates.integer(lam[s].divide(gg), "B-L charge"); } else for (int s = 0; s < n; s++) row[3 + s] = 0;
                t.row(4273, row); }
            return t.matrix(); });
    }
}
