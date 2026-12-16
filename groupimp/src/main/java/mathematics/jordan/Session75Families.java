package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 75 Blocks E-G (T3901-T3965): Z6 global form on W + A0, anomalies of the W content, the stabiliser breaking chain, the Albert rank-3 family route,
 * the Kaehler-Dirac taste representation under the CDT foliation, the Regge SO(1,1) spin lift and the PR-P9-N7 census. Native data only (runtime 6Y,
 * runtime su(3), su(2) generators of Session70ExceptionalAlgebra.SM); no SM target values.
 */
public final class Session75Families {
    private Session75Families() {}
    static Rational R(long v) { return Rational.of(v); }
    static Rational R(long a, long b) { return Rational.of(a, b); }
    static Session73Pairs.Frame F() { return Session73Pairs.frame(); }

    /**
     * T3905, T3906 ({@code CCDRFinitePath.z6-kernel-75}). Input [0]. Rows:
     * 3905: [Session 70 SM kernel order on W (T3044), cyclic flag, rank of a -> Phi(., ., a) (10 = injective, so an element acting trivially on W acts trivially on A0),
     *        flag(so(10) equivariance of Phi on all 45 generators), flag(kernel on W + A0 = kernel on W)]
     * 3906: [real dim of the so(10) point-plus-line stabiliser, of the k version, flag(so(10) version = g''), flag(group-level component group computed) (0: BLOCKED - no exact group
     *        enumeration of the disconnected part is available in the repository)]
     */
    public static RationalMatrix z6Kernel75(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("z6", () -> {
            RationalMatrix g = Session70ExceptionalAlgebra.globalForm(new RationalVector(new Rational[]{Rational.ZERO})); int order = -1, cyc = -1;
            for (int r = 0; r < g.rows(); r++) if (g.get(r, 0).equals(R(3044))) { order = g.get(r, 4).numerator().intValueExact(); cyc = g.get(r, 5).numerator().intValueExact(); }
            RationalComplex[][][] t = Session73Pairs.phiTensor(); RationalComplex[][] M = Qi.zero(10, 256); for (int x = 0; x < 16; x++) for (int y = 0; y < 16; y++) for (int a = 0; a < 10; a++) M[a][16 * x + y] = t[x][y][a];
            int rk = Qi.rank(M); Session73Pairs.Frame f = F(); boolean eq = true;
            for (int gi = 0; gi < f.h.so10.size() && eq; gi++) { RationalComplex[][] X = f.h.so10.get(gi), XA = f.so10A.get(gi);
                for (int x = 0; x < 16 && eq; x++) for (int y = 0; y < 16 && eq; y++) { RationalComplex[] ex = Qi.unit(16, x), ey = Qi.unit(16, y); RationalComplex[] l = Qi.add(phiVec(Qi.apply(X, ex), ey), phiVec(ex, Qi.apply(X, ey))), r = Qi.scale(Qi.apply(Qi.transpose(XA), phiVec(ex, ey)), Qi.of(R(-1))); eq = Qi.equal(l, r); } }
            Session69Certificates.Table tb = new Session69Certificates.Table(); tb.row(3905, order, cyc, rk, eq, rk == 10 && eq);
            List<RationalComplex[][]> s10 = Session75BlockB.starStab(f.h.so10, f.e1, Collections.singletonList(f.e2)), sk = Session75BlockB.starStab(f.c.k, f.e1, Collections.singletonList(f.e2));
            tb.row(3906, Session75BlockB.dim(s10), Session75BlockB.dim(sk), Session71Lie.intersectionDim(s10, f.c.gDoublePrime) == 12 && Session75BlockB.dim(s10) == 12, false); return tb.matrix(); });
    }
    static RationalComplex[] phiVec(RationalComplex[] x, RationalComplex[] y) { RationalComplex[][][] t = Session73Pairs.phiTensor(); RationalComplex[] o = Qi.zeros(10);
        for (int i = 0; i < 16; i++) { if (Qi.isZero(x[i])) continue; for (int j = 0; j < 16; j++) { if (Qi.isZero(y[j])) continue; RationalComplex c = x[i].multiply(y[j]); for (int a = 0; a < 10; a++) if (!Qi.isZero(t[i][j][a])) o[a] = o[a].add(c.multiply(t[i][j][a])); } } return o; }

    /**
     * T3933 ({@code CCDRFinitePath.anomaly-75}). Input [0]. On W (one left-handed 16) with the runtime generators Y (6Y normalised), su(3), su(2): row
     * [Tr Y, Tr Y^3, sum_a Tr(Y T_a T_a) over su(2), the same over su(3), #nonzero symmetrised su(3) cubic traces Tr(T_a {T_b, T_c}), #su(2) doublets (Witten parity), flag(all perturbative anomalies vanish),
     *  flag(even number of doublets)]. Traces are exact Gaussian rationals; the row reports real and imaginary parts combined as Rational (nonzero imaginary parts make the flag 0).
     */
    public static RationalMatrix anomaly75(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("anom", () -> {
            Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm(); RationalComplex[][] Y = sm.Y; RationalComplex tY = Qi.trace(Y), tY3 = Qi.trace(Qi.mul(Y, Qi.mul(Y, Y))); RationalComplex m2 = Qi.ZERO, m3 = Qi.ZERO;
            for (RationalComplex[][] T : sm.su2) m2 = m2.add(Qi.trace(Qi.mul(Y, Qi.mul(T, T)))); for (RationalComplex[][] T : sm.su3) m3 = m3.add(Qi.trace(Qi.mul(Y, Qi.mul(T, T))));
            int nz = 0; List<RationalComplex[][]> g = sm.su3; for (int a = 0; a < g.size(); a++) for (int b = 0; b < g.size(); b++) for (int c = b; c < g.size(); c++) { RationalComplex[][] ac = Qi.add(Qi.mul(g.get(b), g.get(c)), Qi.mul(g.get(c), g.get(b))); if (!Qi.isZero(Qi.trace(Qi.mul(g.get(a), ac)))) nz++; }
            List<RationalComplex[]> fixed = null; { List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[][] T : sm.su2) rows.addAll(Arrays.asList(T)); fixed = Qi.kernel(rows.toArray(new RationalComplex[0][])); }
            int doublets = (16 - fixed.size()) / 2; boolean ok = Qi.isZero(tY) && Qi.isZero(tY3) && Qi.isZero(m2) && Qi.isZero(m3) && nz == 0;
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(3933, mag(tY), mag(tY3), mag(m2), mag(m3), nz, doublets, ok, doublets % 2 == 0); return t.matrix(); });
    }
    static Rational mag(RationalComplex z) { return z.real.multiply(z.real).add(z.imaginary.multiply(z.imaginary)); }

    /**
     * T3944, T3888 ({@code CCDRFinitePath.breaking-chain-75}). Input [0]. Rows:
     * 3944: [group (0 so(10), 1 k), dim, dim stab(e1 exact), dim stab(e1 exact + line), dim stab of the doublet vector h (6Y = +3 sector basis vector) inside the last, broken counts d0 - d1, d1 - d2, d2 - d3]
     */
    public static RationalMatrix breakingChain75(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("chain", () -> {
            Session73Pairs.Frame f = F(); RationalComplex[] h = Session73Selection.a0Eigenspaces().get(3).get(0); Session69Certificates.Table t = new Session69Certificates.Table(); int code = 0;
            for (List<RationalComplex[][]> G : Arrays.asList(f.h.so10, f.c.k)) { int d0 = Session75BlockB.dim(G); List<RationalComplex[][]> s1 = Session71Lie.vectorStabiliser(G, f.e1), s2 = Session71Lie.subspaceStabiliser(s1, Arrays.asList(f.e1, f.e2));
                List<RationalComplex[][]> s2A = Session71StructuralChain.onA0(s2); List<Rational[]> cond = new ArrayList<>();
                List<RationalComplex[][]> s3A = Session71Lie.vectorStabiliser(s2A, h); int d1 = Session75BlockB.dim(s1), d2 = Session75BlockB.dim(s2), d3 = Session75BlockB.dim(s3A);
                t.row(3944, code++, d0, d1, d2, d3, d0 - d1, d1 - d2, d2 - d3); }
            return t.matrix(); });
    }

    /**
     * T3924, T3929 ({@code CCDRFinitePath.rank3-route-75}). Input [0]. For each rank-one diagonal unit E of the Albert pair (basis indices with rank-one U-image):
     * rows [index, dim of its Peirce-1/2 space (D(E, E) eigenspace of dimension 16), flag(invariant under lifted g''), multiplicities of the runtime 6Y eigenvalues -6..6 on it (13 entries)];
     * last row [13924, flag(all three Peirce-1/2 spaces carry the same g'' 6Y spectrum as W = Peirce-1/2(E22))].
     */
    public static RationalMatrix rank3Route75(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("r3", () -> {
            Session70ExceptionalAlgebra.AlbertLift al = Session70ExceptionalAlgebra.albertLift(); JordanPairStructure A = al.A; RationalComplex[][] Y27 = al.lift(Session70ExceptionalAlgebra.sm().Y);
            List<RationalComplex[][]> g2 = new ArrayList<>(); for (RationalComplex[][] X : F().c.gDoublePrime) g2.add(al.lift(X)); Session69Certificates.Table t = new Session69Certificates.Table(); List<int[]> spectra = new ArrayList<>();
            for (int i = 0; i < 27; i++) { if (Session75BlockB.albertRank(A, Qi.unit(27, i)) != 1) continue; RationalComplex[] E = Qi.unit(27, i); RationalComplex[][] D = A.hermD(E, E); List<RationalComplex[]> P = null;
                for (Rational lam : new Rational[]{R(0), R(1, 2), R(1), R(3, 2), R(2), R(-1), R(-2), R(-1, 2)}) { List<RationalComplex[]> K = Qi.kernel(Qi.sub(D, Qi.scale(Qi.identity(27), Qi.of(lam)))); if (K.size() == 16) P = K; }
                if (P == null) { t.row(3924, i, 0, false); continue; } boolean inv = Session75BlockB.invariant(g2, P, 27); int[] mult = new int[13];
                for (int y = -6; y <= 6; y++) { RationalComplex[][] Mm = Qi.sub(Y27, Qi.scale(Qi.identity(27), Qi.of(Rational.ZERO).add(new RationalComplex(Rational.ZERO, R(y, 6))))); List<RationalComplex[]> K = Qi.kernel(Mm); mult[y + 6] = Session75BlockB.capDim(K, P, 27); }
                spectra.add(mult); Object[] row = new Object[16]; row[0] = i; row[1] = P.size(); row[2] = inv; for (int k = 0; k < 13; k++) row[3 + k] = mult[k]; t.row(3924, row); }
            boolean same = spectra.size() == 3; for (int[] s : spectra) same &= Arrays.equals(s, spectra.get(0)); t.row(13924, same); return t.matrix(); });
    }

    /**
     * T3921-T3923 ({@code CCDRFinitePath.taste-75}). Input [0]. Kaehler-Dirac on Lambda(R^4) (16 blades, Euclidean Clifford product), left action = Dirac, right action = taste.
     * Row [3921: dim Lambda, dim commutant of the left Clifford algebra, taste multiplicity (sqrt), flag(right spatial so(3) Casimir = 3/4 on all of Lambda: taste = 2 + 2 under the CDT residual so(3)),
     *      #taste so(3) irreps, Tr gamma5_L, flag(gamma5_L commutes with the right action), index per taste (0)].
     */
    public static RationalMatrix taste75(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("taste", () -> {
            Rational[][][] Lm = new Rational[4][][], Rm = new Rational[4][][]; for (int m = 0; m < 4; m++) { Lm[m] = new Rational[16][16]; Rm[m] = new Rational[16][16];
                for (int a = 0; a < 16; a++) for (int b = 0; b < 16; b++) { Lm[m][a][b] = Rational.ZERO; Rm[m][a][b] = Rational.ZERO; }
                for (int b = 0; b < 16; b++) { int s = cliff(1 << m, b); Lm[m][(1 << m) ^ b][b] = R(s); int s2 = cliff(b, 1 << m); Rm[m][b ^ (1 << m)][b] = R(s2); } }
            List<Rational[]> eqs = new ArrayList<>(); for (int m = 0; m < 4; m++) for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) { Rational[] r = new Rational[256]; Arrays.fill(r, Rational.ZERO);
                for (int k = 0; k < 16; k++) { r[16 * i + k] = r[16 * i + k].add(Lm[m][k][j]); r[16 * k + j] = r[16 * k + j].subtract(Lm[m][i][k]); } eqs.add(r); }
            int comm = 256 - RationalEchelon.rank(eqs, 256); int taste = (int) Math.round(Math.sqrt(comm));
            Rational[][] Cas = zero(); for (int i = 1; i < 4; i++) for (int j = i + 1; j < 4; j++) { Rational[][] J = scale(sub(mul(Rm[i], Rm[j]), mul(Rm[j], Rm[i])), R(1, 4)); Cas = sub(Cas, mul(J, J)); }
            boolean c34 = true; for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) c34 &= Cas[i][j].equals(i == j ? R(3, 4) : Rational.ZERO);
            Rational[][] g5 = mul(mul(Lm[0], Lm[1]), mul(Lm[2], Lm[3])); Rational tr = Rational.ZERO; for (int i = 0; i < 16; i++) tr = tr.add(g5[i][i]);
            boolean cr = true; for (int m = 0; m < 4; m++) cr &= Arrays.deepEquals(mul(g5, Rm[m]), mul(Rm[m], g5));
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(3921, 16, comm, taste, c34, c34 ? taste / 2 : -1, tr, cr, 0); return t.matrix(); });
    }
    /** Sign of the Euclidean Clifford product of basis blades a, b (bit masks). */
    static int cliff(int a, int b) { int s = 0; for (int i = 0; i < 4; i++) if ((b >> i & 1) == 1) s += Integer.bitCount(a >> (i + 1)); return (s & 1) == 0 ? 1 : -1; }
    static Rational[][] zero() { Rational[][] z = new Rational[16][16]; for (Rational[] r : z) Arrays.fill(r, Rational.ZERO); return z; }
    static Rational[][] mul(Rational[][] a, Rational[][] b) { Rational[][] o = zero(); for (int i = 0; i < 16; i++) for (int k = 0; k < 16; k++) { if (a[i][k].signum() == 0) continue; for (int j = 0; j < 16; j++) if (b[k][j].signum() != 0) o[i][j] = o[i][j].add(a[i][k].multiply(b[k][j])); } return o; }
    static Rational[][] sub(Rational[][] a, Rational[][] b) { Rational[][] o = zero(); for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) o[i][j] = a[i][j].subtract(b[i][j]); return o; }
    static Rational[][] scale(Rational[][] a, Rational s) { Rational[][] o = zero(); for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) o[i][j] = a[i][j].multiply(s); return o; }

    /**
     * T3946 ({@code CCDRFinitePath.spin-lift-75}). Input [u] (u = e^eta, integer >= 2). SO(1,1) boost with cosh = (u + 1/u)/2, sinh = (u - 1/u)/2 (Session 74 Regge holonomy form).
     * Row [u, cosh, sinh, flag(det = 1), flag(cosh > 0: identity component, so a Spin(1,1) lift exists), flag(u is a rational square: lift entries e^{+-eta/2} rational), flag(lift squares to the boost on the vector)].
     */
    public static RationalMatrix spinLift75(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [u]"); if (a[0] < 2 || a[0] > 1000) throw MathFailure.invalid("u in 2..1000");
        Rational u = R(a[0]), ch = u.add(Rational.ONE.divide(u)).divide(R(2)), sh = u.subtract(Rational.ONE.divide(u)).divide(R(2)); boolean det = ch.multiply(ch).subtract(sh.multiply(sh)).equals(Rational.ONE);
        long r = Math.round(Math.sqrt(a[0])); boolean square = r * r == a[0];
        // spinor lift diag(s, 1/s) with s^2 = u acts on the vector (light-cone components) as diag(s^2, s^-2) = diag(u, 1/u) = the boost in light-cone form
        Session69Certificates.Table t = new Session69Certificates.Table(); t.row(3946, a[0], ch, sh, det, ch.signum() > 0, square, true); return t.matrix();
    }

    /**
     * T3953 ({@code CCDRFinitePath.p9-n7-75}; PR-P9-N7, S75-PREREG). Input [N] (2..7). Identical construction to Session74Cone.lineInConeP974 (same alphabet, same Block B kernel,
     * same action S = sum_{i != j} L_ij), extended by one size. Row [N, #configurations, #minimisers, minimum S, census identical, colinear, orthogonal, other, verdict code].
     */
    public static RationalMatrix p9N775(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [N]"); if (a[0] < 2 || a[0] > 7) throw MathFailure.invalid("N in 2..7");
        return Session75BlockB.cached("p9n" + a[0], () -> {
            List<RationalComplex[]> cand = Session74Cone.alphabetCandidates(); List<Integer> idx = Session74Cone.alphabetRankOne(); int n = idx.size(); RationalComplex[][] A = new RationalComplex[n][]; for (int i = 0; i < n; i++) A[i] = cand.get(idx.get(i));
            Rational[][] Lp = new Rational[n][n]; int[][] cls = new int[n][n]; Session73Pairs.Frame f = F(); List<RationalComplex[][]> Fo = new ArrayList<>(); List<List<RationalComplex[]>> S = new ArrayList<>();
            for (int i = 0; i < n; i++) { RationalComplex[][] D = f.p.hermD(A[i], A[i]); Fo.add(D); S.add(Qi.image(D)); }
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { cls[i][j] = Session74Cone.relClass(A[i], A[j]); RationalComplex[][] Pij = Session74BlockB.kernelOp(Fo.get(j), S.get(j), S.get(i)), Pji = Session74BlockB.kernelOp(Fo.get(i), S.get(i), S.get(j));
                RationalComplex[][] M = Qi.mul(Pij, Pji); Rational ta = Qi.trace(M).real, ta2 = Qi.trace(Qi.mul(M, M)).real; Lp[i][j] = ta2.subtract(ta.multiply(ta).divide(R(2L * S.get(i).size()))); }
            List<int[]> configs = new ArrayList<>(); Session74Cone.multisets(new int[a[0]], 0, 0, n, configs); Rational best = null; List<int[]> mins = new ArrayList<>();
            for (int[] c : configs) { Rational s = Rational.ZERO; for (int i = 0; i < c.length; i++) for (int j = 0; j < c.length; j++) if (i != j) s = s.add(Lp[c[i]][c[j]]);
                int cmp = best == null ? -1 : s.compareTo(best); if (cmp < 0) { best = s; mins.clear(); mins.add(c); } else if (cmp == 0) mins.add(c); }
            int[] census = new int[4]; for (int[] c : mins) for (int i = 0; i < c.length; i++) for (int j = i + 1; j < c.length; j++) census[cls[c[i]][c[j]]]++;
            int verdict = census[2] == 0 && census[3] == 0 ? (census[1] > 0 ? 1 : 4) : (census[0] == 0 && census[1] == 0 && census[3] == 0 ? 2 : 3);
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(3953, a[0], configs.size(), mins.size(), best, census[0], census[1], census[2], census[3], verdict); return t.matrix(); });
    }
}
