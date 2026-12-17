package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 76 Block D (T4051-T4075): anti-splitting over the selector-built operator classes C1-C3 (PR-REG-1), protected kernel / PR-DT-7, accidental-symmetry
 * pseudo-Goldstones and the carrier inventory. Sector keys as Session75S11 (Session73Selection.KEYS = {+3: H, -3: H~, -2: T, +2: T~}); P_i = Session75S11.P(e_i).
 * Classes: C1 = the full g''-commutant on A0 (computed dimension) = span{1, P1, P2, P1 P2}; C2 = non-negative combinations of the native edge-difference squares
 * {S = (P1 - P2)^2, (P1 + P2)^2, P1, P2, P1 P2} added to mu^2 (sign cone X26-conditional); C3 = mu^2 - kappa S.
 */
public final class Session76S11 {
    private Session76S11() {}
    static Rational R(long v) { return Rational.of(v); }
    static Rational R(long a, long b) { return Rational.of(a, b); }
    static RationalComplex C(Rational r) { return Qi.of(r); }
    static Session73Pairs.Frame F() { return Session73Pairs.frame(); }
    static final int[] KEYS = Session73Selection.KEYS;
    static Rational[] sv(RationalComplex[][] M) { TreeMap<Integer, List<RationalComplex[]>> es = Session73Selection.a0Eigenspaces(); Rational[] o = new Rational[4]; int i = 0; for (int k : KEYS) o[i++] = Session75S11.eigOn(M, es.get(k)); return o; }
    /** Complex dimension of the commutant of a list of operators on C^n. */
    static int commutantDim(List<RationalComplex[][]> ops, int n) { List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[][] X : ops) for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) { RationalComplex[] r = Qi.zeros(n * n); boolean any = false;
            // ([X, M])_{ab} = sum_k X_ak M_kb - M_ak X_kb
            for (int k = 0; k < n; k++) { if (!Qi.isZero(X[a][k])) { r[k * n + b] = r[k * n + b].add(X[a][k]); any = true; } if (!Qi.isZero(X[k][b])) { r[a * n + k] = r[a * n + k].subtract(X[k][b]); any = true; } }
            if (any) rows.add(r); }
        return n * n - Qi.rank(rows.toArray(new RationalComplex[0][])); }
    static int matRank(List<RationalComplex[][]> ms) { List<RationalComplex[]> v = new ArrayList<>(); for (RationalComplex[][] m : ms) { int n = m.length; RationalComplex[] x = new RationalComplex[n * n]; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) x[i * n + j] = m[i][j]; v.add(x); } return Qi.rank(Qi.columns(v, v.get(0).length)); }

    /**
     * T4051, T4052, T4059, T4060 ({@code CCDRFinitePath.anti-splitting-76}; PR-REG-1). Input [0]. Rows (sector values in order H, H~, T, T~):
     * <pre>
     * 4051: [operator index (0 = 1, 1 = P1, 2 = P2, 3 = P1 P2, 4 = S, 5 = (P1 + P2)^2, 6 = O* = -P1 - P2 + 4 P1 P2), values H, H~, T, T~]
     * 14051: [complex dim of the g''-commutant on A0, rank of span{1, P1, P2, P1 P2} (= C1 basis if equal), flag(C1 = commutant), flag(every C1 operator is a polynomial in P1, P2)]
     * 24052: [AS_univ in C1 refuted (O* puts T~ above both doublets), AS_both in C1 refuted (O*: both triplets above both doublets), flag(T = ker P1 cap ker P2: value 0 for every C2 generator),
     *         flag(every C2 generator >= 0 on all sectors), AS_both in C2 proven (T lightest-or-tied for every non-negative combination), AS_univ in C2 refuted by (P1 + P2)^2 (T~ = 1 > doublets 1/4),
     *         C3: kappa > 0 lowers doublets by kappa / 4, triplets unchanged (flag)]
     * </pre>
     */
    public static RationalMatrix antiSplitting76(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("as76", () -> {
            Session73Pairs.Frame f = F(); RationalComplex[][] P1 = Session75S11.P(f.e1), P2 = Session75S11.P(f.e2), I = Qi.identity(10), P12 = Qi.mul(P1, P2), D = Qi.sub(P1, P2), S = Qi.mul(D, D), Pp = Qi.mul(Qi.add(P1, P2), Qi.add(P1, P2));
            RationalComplex[][] Os = Qi.add(Qi.scale(Qi.add(P1, P2), C(R(-1))), Qi.scale(P12, C(R(4))));
            List<RationalComplex[][]> ops = Arrays.asList(I, P1, P2, P12, S, Pp, Os); Session69Certificates.Table t = new Session69Certificates.Table(); List<Rational[]> vals = new ArrayList<>();
            for (int i = 0; i < ops.size(); i++) { Rational[] x = sv(ops.get(i)); vals.add(x); t.row(4051, i, x[0], x[1], x[2], x[3]); }
            List<RationalComplex[][]> gA = new ArrayList<>(); for (RationalComplex[][] X : f.c.gDoublePrime) gA.add(Session74Spectral.onA0(X));
            int cd = commutantDim(gA, 10), rk = matRank(Arrays.asList(I, P1, P2, P12)); boolean poly = Qi.isZero(Qi.commutator(P1, P2));
            t.row(14051, cd, rk, cd == rk, poly);
            Rational[] o = vals.get(6); boolean univ = o[3].compareTo(o[0]) > 0 && o[3].compareTo(o[1]) > 0; boolean both = univ && o[2].compareTo(o[0]) > 0 && o[2].compareTo(o[1]) > 0;
            boolean tZero = true, nonneg = true; for (int i = 1; i <= 5; i++) { Rational[] x = vals.get(i); if (x[2].signum() != 0) tZero = false; for (Rational y : x) if (y.signum() < 0) nonneg = false; }
            Rational[] pp = vals.get(5); boolean univC2 = pp[3].compareTo(pp[0]) > 0 && pp[3].compareTo(pp[1]) > 0; Rational[] s = vals.get(4);
            boolean c3 = s[0].equals(R(1, 4)) && s[1].equals(R(1, 4)) && s[2].signum() == 0 && s[3].signum() == 0;
            t.row(24052, univ, both, tZero, nonneg, tZero && nonneg, univC2, c3);
            return t.matrix(); });
    }

    /**
     * T4003, T4004, T4005 ({@code CCDRFinitePath.portal-nolink-76}; PR-DT-8a, fixed convention M^2 = mu^2 I - kappa (P1 - P2)^2 + M^2_other). Input [0]. Rows:
     * <pre>
     * 4003: [S = (P1 - P2)^2 on H, H~, T, T~, doublet-minus-triplet shift per unit kappa (m_H^2 - m_T^2 = -kappa / 4), #independent selector-phi quartic invariants (X25-conditional, from invariant-algebra-76),
     *        flag(cubic Re Phi(x, x, phi) allowed: 0, centre-charged), flag(native principle fixes sign(kappa): 0 -> X26.P7.kappa), flag(native phi field: 0, X25 NONE)]
     * 14004: [flag(mu^2 natively determined: 0), flag(mu^2 sign regulator-independent under AD-10: 0, induced action needs phi and a regulator), #X26.P7 entries the portal needs (kappa, mu^2)]
     * 24005: [orientation: dim of B-pairing partner of H (H~: 2), of T (T~: 3), flag(an so(10) x centre invariant distinguishes the doublet direction without kappa: 0)]
     * </pre>
     */
    public static RationalMatrix portalNolink76(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("pnl76", () -> {
            Session73Pairs.Frame f = F(); RationalComplex[][] D = Qi.sub(Session75S11.P(f.e1), Session75S11.P(f.e2)); Rational[] s = sv(Qi.mul(D, D));
            RationalMatrix inv = Session76Action.invariantAlgebra76(new RationalVector(new Rational[]{Rational.ZERO})); Rational mixed = inv.get(3, 10); boolean charged = inv.get(2, 4).signum() != 0;
            TreeMap<Integer, List<RationalComplex[]>> es = Session73Selection.a0Eigenspaces();
            Session69Certificates.Table t = new Session69Certificates.Table();
            t.row(4003, s[0], s[1], s[2], s[3], s[0].subtract(s[2]).negate(), mixed, !charged, false, false);
            t.row(14004, false, false, 2);
            t.row(24005, es.get(-3).size(), es.get(2).size(), false);
            return t.matrix(); });
    }

    /**
     * T4053, T4054, T4057 ({@code CCDRFinitePath.protected-kernel-76}; PR-DT-7). Input [0]. Rows:
     * <pre>
     * 4053: [dim of the common kernel of {P1, P2, P(e1 + e2), P(e1 + i e2)} (selector operators of every point type on the line) on A0, its sector dims H, H~, T, T~, flag(no doublet in the common kernel: PR-DT-7 UNPROTECTED for the A0 carrier)]
     * 14054: [selector fluctuations around x0 = e1: 6Y of e1, complex dims per W 6Y-sector (-4, -3, 0, 1, 2, 6) of the orbit-tangent (complex span of k e1) and of its h-orthogonal complement,
     *         flag(the complement (massive transverse, mass^2 ~ gamma; pseudo-Goldstone at gamma -> 0) contains a doublet (6Y = -3) and a triplet (6Y = 2) together), flag(no doublet among the Goldstone directions)]
     * </pre>
     */
    public static RationalMatrix protectedKernel76(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("pk76", () -> {
            Session73Pairs.Frame f = F(); RationalComplex[][] P1 = Session75S11.P(f.e1), P2 = Session75S11.P(f.e2);
            RationalComplex[][] D12 = Session75S11.P(Qi.add(f.e1, f.e2)), D21 = Session75S11.P(Qi.add(f.e1, Qi.scale(f.e2, Qi.I)));
            RationalComplex[][] stack = Qi.zero(40, 10); RationalComplex[][][] L = {P1, P2, D12, D21}; for (int b = 0; b < 4; b++) for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) stack[10 * b + i][j] = L[b][i][j];
            List<RationalComplex[]> ker = Qi.kernel(stack); int[] sd = new int[4]; int i = 0; for (int k : KEYS) sd[i++] = Session75S11.sectorCap(ker, k);
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(4053, ker.size(), sd[0], sd[1], sd[2], sd[3], sd[0] == 0 && sd[1] == 0);
            Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm(); int[] ys = {-4, -3, 0, 1, 2, 6};
            List<RationalComplex[]> tang = new ArrayList<>(); for (RationalComplex[][] X : f.c.k) tang.add(Qi.apply(X, f.e1)); tang = Qi.image(Qi.columns(tang, 16));
            // h-orthogonal complement of the complex tangent span
            RationalComplex[][] Tm = Qi.zero(tang.size(), 16); for (int a = 0; a < tang.size(); a++) for (int b = 0; b < 16; b++) Tm[a][b] = tang.get(a)[b].conjugate(); List<RationalComplex[]> comp = Qi.kernel(Tm);
            int y0 = -99; for (int y : ys) if (Qi.equal(Qi.apply(sm.Y, f.e1), Qi.scale(f.e1, new RationalComplex(Rational.ZERO, R(y, 6))))) y0 = y;
            Object[] row = new Object[2 + 2 * ys.length + 2]; row[0] = y0; row[1] = tang.size(); int p = 2; int[] ct = new int[ys.length], cc = new int[ys.length];
            for (int a = 0; a < ys.length; a++) { List<RationalComplex[]> eig = Qi.kernel(Qi.sub(sm.Y, Qi.scale(Qi.identity(16), new RationalComplex(Rational.ZERO, R(ys[a], 6))))); ct[a] = Session75BlockB.capDim(eig, tang, 16); cc[a] = Session75BlockB.capDim(eig, comp, 16); }
            for (int a = 0; a < ys.length; a++) row[p++] = ct[a]; for (int a = 0; a < ys.length; a++) row[p++] = cc[a];
            row[p++] = cc[1] > 0 && cc[4] > 0; row[p] = ct[1] == 0;
            t.row(14054, row); return t.matrix(); });
    }

    /**
     * T4055, T4056, T4058, T4064 ({@code CCDRFinitePath.carriers-76}). Input [0]. Rows:
     * <pre>
     * 4055: [gauge-Higgs carrier: multiplicities of 6Y = -6..6 of ad(Y) on k (13 entries), flag(no 6Y = +-3 adjoint direction: no doublet among link/gauge directions), dim k / Stab(p) (33)]
     * 14056: [E6 27 carrier: dims 1 + 10 + 16 of the E22 Peirce decomposition (A0 = 10, W = 16), doublet count (A0: H, H~; W: 6Y = -3), triplet count (A0: T, T~; W: 6Y = 2 and -4 colour multiplets in units of 3),
     *         flag(e6 action native on the P7 carrier: no, AD-carrier rule)]
     * 24058: [two-star carrier: dim of the intersection of g'' with its conjugate by U_12 (Lie algebra of the common symmetry), flag(no doublet in the common kernel of P1, P2: unprotected)]
     * </pre>
     */
    public static RationalMatrix carriers76(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("car76", () -> {
            Session73Pairs.Frame f = F(); Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm();
            // ad(Y) on k: matrix in the k basis via real coordinates
            List<RationalComplex[][]> K = f.c.k; int m = K.size(); List<Rational[]> basis = new ArrayList<>(); for (RationalComplex[][] X : K) basis.add(Qi.flattenRealified(X));
            Rational[][] adY = new Rational[m][m]; for (int j = 0; j < m; j++) { Rational[] c = realCoords(basis, Qi.flattenRealified(Qi.commutator(sm.Y, K.get(j)))); for (int i = 0; i < m; i++) adY[i][j] = c[i]; }
            // eigenvalues of the real matrix adY are i*y/6; multiplicity of +-y: dim ker(adY^2 + (y/6)^2)
            int[] mult = new int[13]; RationalComplex[][] A = new RationalComplex[m][m]; for (int i = 0; i < m; i++) for (int j = 0; j < m; j++) A[i][j] = C(adY[i][j]);
            RationalComplex[][] A2 = Qi.mul(A, A); for (int y = 0; y <= 6; y++) { int k = m - Qi.rank(Qi.add(A2, Qi.scale(Qi.identity(m), C(R(y * y, 36))))); if (y == 0) mult[6] = k; else { mult[6 + y] = k / 2; mult[6 - y] = k / 2; } }
            Object[] row = new Object[15]; for (int i = 0; i < 13; i++) row[i] = mult[i]; row[13] = mult[3] == 0 && mult[9] == 0; row[14] = 46 - Session75BlockB.dim(Session76Torsor.data().stab1);
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(4055, row);
            TreeMap<Integer, List<RationalComplex[]>> es = Session73Selection.a0Eigenspaces(); int dbA = es.get(3).size() / 2 + es.get(-3).size() / 2, trA = es.get(2).size() / 3 + es.get(-2).size() / 3;
            int dbW = Qi.kernel(Qi.sub(sm.Y, Qi.scale(Qi.identity(16), new RationalComplex(Rational.ZERO, R(-3, 6))))).size() / 2;
            int trW = (Qi.kernel(Qi.sub(sm.Y, Qi.scale(Qi.identity(16), new RationalComplex(Rational.ZERO, R(2, 6))))).size() + Qi.kernel(Qi.sub(sm.Y, Qi.scale(Qi.identity(16), new RationalComplex(Rational.ZERO, R(-4, 6))))).size()) / 3;
            t.row(14056, 1, 10, 16, dbA + dbW, trA + trW, false);
            Session76Torsor.Data d = Session76Torsor.data(); Session76Torsor.G U = Session76Torsor.rot(d, Rational.ZERO, Rational.ONE); List<RationalComplex[][]> conj = new ArrayList<>(); for (RationalComplex[][] X : f.c.gDoublePrime) conj.add(Qi.mul(Qi.mul(U.w, X), Qi.adjoint(U.w)));
            int inter = Session71Lie.intersectionDim(f.c.gDoublePrime, conj);
            RationalComplex[][] P1 = Session75S11.P(f.e1), P2 = Session75S11.P(f.e2); RationalComplex[][] st = Qi.zero(20, 10); for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) { st[i][j] = P1[i][j]; st[10 + i][j] = P2[i][j]; }
            List<RationalComplex[]> ker = Qi.kernel(st); t.row(24058, inter, Session75S11.sectorCap(ker, 3) == 0 && Session75S11.sectorCap(ker, -3) == 0);
            return t.matrix(); });
    }
    static Rational[] realCoords(List<Rational[]> basis, Rational[] x) { int m = basis.size(), n = x.length; List<Rational[]> rows = new ArrayList<>();
        for (int i = 0; i < n; i++) { Rational[] r = new Rational[m + 1]; for (int j = 0; j < m; j++) r[j] = basis.get(j)[i]; r[m] = x[i].negate(); rows.add(r); }
        List<Rational[]> ns = RationalEchelon.nullspace(rows, m + 1); for (Rational[] s : ns) if (s[m].signum() != 0) { Rational[] o = new Rational[m]; for (int j = 0; j < m; j++) o[j] = s[j].divide(s[m]); return o; }
        throw MathFailure.undefined("not in span"); }
}
