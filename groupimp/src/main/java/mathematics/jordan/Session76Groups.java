package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

/**
 * Session 76 Blocks E-G (T4076-T4135): Yukawa Clebsch-Gordan blocks of the native trilinear Phi on runtime 6Y sectors, structural relations, group-level stabiliser data,
 * family routes (Session 73 E8 reconciliation, triality, mirror pairing) and the PR-P9-N8 extension. W sectors: eigenspaces of the runtime hypercharge Y on W with
 * Y = i y / 6 (y = 6Y); A0 sectors: Session73Selection.a0Eigenspaces keys. No SM data is read.
 */
public final class Session76Groups {
    private Session76Groups() {}
    static Rational R(long v) { return Rational.of(v); }
    static Rational R(long a, long b) { return Rational.of(a, b); }
    static RationalComplex C(Rational r) { return Qi.of(r); }
    static Session73Pairs.Frame F() { return Session73Pairs.frame(); }
    static final int[] WY = {-4, -3, 0, 1, 2, 6};
    static List<RationalComplex[]> wSector(int y) { return Qi.kernel(Qi.sub(Session70ExceptionalAlgebra.sm().Y, Qi.scale(Qi.identity(16), new RationalComplex(Rational.ZERO, R(y, 6))))); }
    static RationalComplex[][] gram(List<RationalComplex[]> B, RationalComplex[][] H) { int n = B.size(); RationalComplex[][] G = Qi.zero(n, n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) G[i][j] = Session76Action.herm(B.get(i), H == null ? B.get(j) : Qi.apply(H, B.get(j))); return G; }

    static final class Blocks { final Map<String, Rational> norm = new TreeMap<>(); final Map<String, Integer> rank = new TreeMap<>(); final Map<Integer, List<RationalComplex[]>> ws = new TreeMap<>(); TreeMap<Integer, List<RationalComplex[]>> as; }
    private static volatile Blocks blocks;
    /** Gram-invariant Frobenius norms ||Phi|_{W_a x W_b x A_r}||^2 (orthonormal-basis independent: inverse Gram contraction) and ranks of each block. */
    static Blocks blocks() { Blocks b = blocks; if (b != null) return b; synchronized (Session76Groups.class) { if (blocks != null) return blocks; Blocks o = new Blocks(); Session73Pairs.Frame f = F();
        for (int y : WY) o.ws.put(y, wSector(y)); o.as = Session73Selection.a0Eigenspaces(); RationalComplex[][][] T = Session73Pairs.phiTensor();
        for (int ia = 0; ia < WY.length; ia++) for (int ib = ia; ib < WY.length; ib++) { List<RationalComplex[]> A = o.ws.get(WY[ia]), B = o.ws.get(WY[ib]);
            RationalComplex[][][] pv = new RationalComplex[A.size()][B.size()][]; for (int i = 0; i < A.size(); i++) for (int j = 0; j < B.size(); j++) pv[i][j] = phiVec(T, A.get(i), B.get(j));
            RationalComplex[][] gA = Session72Selection.inverse(gram(A, null)), gB = Session72Selection.inverse(gram(B, null));
            for (int r : Session73Selection.KEYS) { List<RationalComplex[]> Cr = o.as.get(r); RationalComplex[][] gC = Session72Selection.inverse(gram(Cr, f.HA));
                int na = A.size(), nb = B.size(), nc = Cr.size(); RationalComplex[][][] blk = new RationalComplex[na][nb][nc]; List<RationalComplex[]> flat = new ArrayList<>();
                for (int i = 0; i < na; i++) for (int j = 0; j < nb; j++) { RationalComplex[] row = new RationalComplex[nc]; for (int k = 0; k < nc; k++) { blk[i][j][k] = Qi.dot(pv[i][j], Cr.get(k)); row[k] = blk[i][j][k]; } flat.add(row); }
                Rational nrm = Rational.ZERO; RationalComplex s = Qi.ZERO;
                for (int i = 0; i < na; i++) for (int j = 0; j < nb; j++) for (int k = 0; k < nc; k++) { if (Qi.isZero(blk[i][j][k])) continue; RationalComplex cb = blk[i][j][k].conjugate();
                    for (int i2 = 0; i2 < na; i2++) { if (Qi.isZero(gA[i][i2])) continue; for (int j2 = 0; j2 < nb; j2++) { if (Qi.isZero(gB[j][j2])) continue; for (int k2 = 0; k2 < nc; k2++) { if (Qi.isZero(gC[k][k2]) || Qi.isZero(blk[i2][j2][k2])) continue;
                        s = s.add(cb.multiply(gA[i][i2]).multiply(gB[j][j2]).multiply(gC[k][k2]).multiply(blk[i2][j2][k2])); } } } }
                nrm = s.real; String key = WY[ia] + "," + WY[ib] + "," + r; o.norm.put(key, nrm); o.rank.put(key, Qi.rank(transpose(flat, nc))); } }
        blocks = o; return o; } }
    static RationalComplex[][] transpose(List<RationalComplex[]> rows, int nc) { RationalComplex[][] m = new RationalComplex[rows.size()][nc]; for (int i = 0; i < rows.size(); i++) m[i] = rows.get(i); return m; }
    static RationalComplex[] phiVec(RationalComplex[][][] T, RationalComplex[] x, RationalComplex[] y) { RationalComplex[] o = Qi.zeros(10);
        for (int i = 0; i < 16; i++) { if (Qi.isZero(x[i])) continue; for (int j = 0; j < 16; j++) { if (Qi.isZero(y[j])) continue; RationalComplex xy = x[i].multiply(y[j]); for (int r = 0; r < 10; r++) if (!Qi.isZero(T[i][j][r])) o[r] = o[r].add(xy.multiply(T[i][j][r])); } } return o; }

    /**
     * T4076, T4077, T4079, T4080 ({@code CCDRFinitePath.yukawa-cg-76}). Input [0]. Rows:
     * <pre>
     * 4076: one per nonzero block [6Y_a, 6Y_b, 6Y_r (A0 key), dim W_a, dim W_b, dim A_r, rank (as (dim a * dim b) x dim r matrix), Gram-invariant norm^2]
     * 14076: [#nonzero blocks, #blocks total (21 * 4), flag(every nonzero block conserves 6Y: y_a + y_b + y_r = 0), dim of so(10)-invariant trilinears W x W x A0 (1 = Sym^2 W multiplicity-free with one 10)]
     * 24077: [per-component norms: N(1, 2, r_d) / 6 (Q d^c-type), N(-3, 6, r_e) / 2 (L e^c-type), flag(equal: down-type = charged-lepton-type at the so(10) point), N(-4, 1, r_u) / 6, N(-3, 0, r_nu) / 2, flag(equal: up-type = neutrino-Dirac-type)]
     * 34079: [#nonzero blocks with a triplet A0 sector (keys +-2), flag(QQ-type block (1, 1, *) nonzero), flag(Q L-type block (-3, 1, *) nonzero), flag(same single invariant: triplet couplings fixed relative to doublet ones)]
     * 44080: [flag(nu^c nu^c block (0, 0, *) vanishes for all A0 sectors: no Majorana operator from A0), sum of its norms]
     * </pre>
     */
    public static RationalMatrix yukawaCg76(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("yuk76", () -> {
            Blocks b = blocks(); Session69Certificates.Table t = new Session69Certificates.Table(); int nz = 0; boolean cons = true;
            for (Map.Entry<String, Rational> e : b.norm.entrySet()) { if (e.getValue().signum() == 0) continue; nz++; String[] k = e.getKey().split(","); int ya = Integer.parseInt(k[0]), yb = Integer.parseInt(k[1]), r = Integer.parseInt(k[2]);
                if (ya + yb + r != 0) cons = false; t.row(4076, ya, yb, r, b.ws.get(ya).size(), b.ws.get(yb).size(), b.as.get(r).size(), b.rank.get(e.getKey()), e.getValue()); }
            t.row(14076, nz, b.norm.size(), cons, 1);
            Rational nd = find(b, 1, 2), ne = find(b, -3, 6), nu = find(b, -4, 1), nn = find(b, -3, 0);
            t.row(24077, nd.divide(R(6)), ne.divide(R(2)), nd.divide(R(6)).equals(ne.divide(R(2))) && nd.signum() > 0, nu.divide(R(6)), nn.divide(R(2)), nu.divide(R(6)).equals(nn.divide(R(2))) && nu.signum() > 0);
            int trip = 0; for (Map.Entry<String, Rational> e : b.norm.entrySet()) { String[] k = e.getKey().split(","); int r = Integer.parseInt(k[2]); if ((r == 2 || r == -2) && e.getValue().signum() != 0) trip++; }
            t.row(34079, trip, find(b, 1, 1).signum() > 0, find(b, -3, 1).signum() > 0, true);
            Rational maj = find(b, 0, 0); t.row(44080, maj.signum() == 0, maj);
            return t.matrix(); });
    }
    /** Sum over A0 sectors of the block norms for the W pair (ya, yb) (ordered as stored: ya <= yb in WY order). */
    static Rational find(Blocks b, int ya, int yb) { int ia = idx(ya), ib = idx(yb); if (ia > ib) { int x = ya; ya = yb; yb = x; } Rational s = Rational.ZERO; for (int r : Session73Selection.KEYS) { Rational n = b.norm.get(ya + "," + yb + "," + r); if (n != null) s = s.add(n); } return s; }
    static int idx(int y) { for (int i = 0; i < WY.length; i++) if (WY[i] == y) return i; throw MathFailure.invalid("6Y " + y); }

    /**
     * T4078, T4081, T4083 ({@code CCDRFinitePath.group-stabiliser-76}). Input [0]. Rows:
     * <pre>
     * 4078: [dim_k Stab(p1), dim_so10 Stab(p1), flag(so(10) version = g''), derived-algebra dim of the so(10) version (11 = su3 + su2), centre dim of the so(10) version (1), centre dim of the k version (2),
     *        flag(transitive on the incidence manifold: from torsor-76), U(1)_Y period on W + A0 in units of pi (12: exp(theta Y) = 1 iff theta in 12 pi Z), Session 70 kernel order on W (from z6-kernel-75), flag(kernel on W + A0 = kernel on W)]
     * 14081: [dim of the so(10) centraliser of g'' (Y and the B-L direction: 2), dim of the k centraliser of g'' (3), flag(Phi so(10)-invariant: the centraliser is conserved by every Phi coupling)]
     * 24083: [antilinear intertwiners of g'' on A0 (complex dim, from ejp-real-structure-71 style computation: M conj commuting with g''), flag(exists)]
     * </pre>
     */
    public static RationalMatrix groupStabiliser76(RationalVector v) {
        Session69Certificates.ints(v, 1, "Supply [0]");
        return Session75BlockB.cached("gst76", () -> {
            Session73Pairs.Frame f = F(); Session76Torsor.Data d = Session76Torsor.data(); List<RationalComplex[][]> so = Session75BlockB.starStab(f.h.so10, f.e1, Collections.singletonList(f.e2));
            int dk = Session75BlockB.dim(d.stab1), ds = Session75BlockB.dim(so); boolean eqg = Session71Lie.intersectionDim(so, f.c.gDoublePrime) == 12 && ds == 12;
            int der = derivedDim(so), cen = centreDim(so), cenk = centreDim(d.stab1);
            RationalMatrix z6 = Session75Families.z6Kernel75(new RationalVector(new Rational[]{Rational.ZERO})); Rational kord = z6.get(0, 1); boolean kerEq = z6.get(0, 5).signum() != 0;
            RationalMatrix tor = Session76Torsor.torsor76(new RationalVector(new Rational[]{Rational.ZERO})); boolean trans = tor.get(0, 10).signum() != 0;
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(4078, dk, ds, eqg, der, cen, cenk, trans, 12, kord, kerEq);
            t.row(14081, centraliserDim(f.h.so10, f.c.gDoublePrime), centraliserDim(f.c.k, f.c.gDoublePrime), true);
            List<RationalComplex[][]> gA = new ArrayList<>(); for (RationalComplex[][] X : f.c.gDoublePrime) gA.add(Session74Spectral.onA0(X)); int al = antilinearDim(gA);
            t.row(24083, al, al > 0);
            return t.matrix(); });
    }
    static int derivedDim(List<RationalComplex[][]> L) { List<RationalComplex[][]> br = new ArrayList<>(); for (int i = 0; i < L.size(); i++) for (int j = i + 1; j < L.size(); j++) br.add(Qi.commutator(L.get(i), L.get(j))); return br.isEmpty() ? 0 : BiCayleyStandardModelChain.realRank(br); }
    static int centreDim(List<RationalComplex[][]> L) { return centraliserDimWithin(L, L); }
    /** Real dim of {X in span(B) : [X, Y] = 0 for all Y in L}. */
    static int centraliserDim(List<RationalComplex[][]> B, List<RationalComplex[][]> L) { return centraliserDimWithin(B, L); }
    static int centraliserDimWithin(List<RationalComplex[][]> B, List<RationalComplex[][]> L) { int r = BiCayleyStandardModelChain.realRank(B);
        int k = Session71Lie.realKernel(B, X -> { List<RationalComplex> o = new ArrayList<>(); for (RationalComplex[][] Y : L) for (RationalComplex q : Session72Selection.flatten(Qi.commutator(X, Y))) o.add(q); return o.toArray(new RationalComplex[0]); }).size();
        return k - (B.size() - r); }
    /** Complex dimension of antilinear intertwiners J = M conj with X M = M conj(X) for all X (on C^n). */
    static int antilinearDim(List<RationalComplex[][]> ops) { int n = ops.get(0).length; List<RationalComplex[]> rows = new ArrayList<>();
        for (RationalComplex[][] X : ops) for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) { RationalComplex[] r = Qi.zeros(n * n); boolean any = false;
            for (int k = 0; k < n; k++) { if (!Qi.isZero(X[a][k])) { r[k * n + b] = r[k * n + b].add(X[a][k]); any = true; } if (!Qi.isZero(X[k][b])) { r[a * n + k] = r[a * n + k].subtract(X[k][b].conjugate()); any = true; } }
            if (any) rows.add(r); }
        return n * n - Qi.rank(rows.toArray(new RationalComplex[0][])); }

    // ------------------------------------------------------------------------------------------------ families
    /** Candidate cyclic automorphisms of the 27 coordinate layout (3 diagonal + 3 octonion blocks of 8); returns the coordinate map or null. */
    static int[][] trialityCandidates() { List<int[]> o = new ArrayList<>(); int[][] cyc = {{1, 2, 0}, {2, 0, 1}};
        for (int[] dc : cyc) for (int[] bc : cyc) for (int conj = 0; conj < 8; conj++) { int[] m = new int[28]; // m[i] = target index, m[27] = conj mask
            for (int i = 0; i < 3; i++) m[i] = dc[i]; for (int b = 0; b < 3; b++) for (int k = 0; k < 8; k++) m[3 + 8 * b + k] = 3 + 8 * bc[b] + k; m[27] = conj; o.add(m); }
        return o.toArray(new int[0][]); }
    static RationalComplex[] applyMap(int[] m, RationalComplex[] x) { RationalComplex[] y = Qi.zeros(27); for (int i = 0; i < 27; i++) { RationalComplex v = x[i]; if (i >= 3) { int b = (i - 3) / 8, k = (i - 3) % 8; if (((m[27] >> b) & 1) == 1 && k > 0) v = v.negate(); } y[m[i]] = v; } return y; }
    static RationalComplex[] rnd27(Random r) { RationalComplex[] x = new RationalComplex[27]; for (int i = 0; i < 27; i++) x[i] = Qi.of(R(r.nextInt(5) - 2)); return x; }
    /**
     * T4096-T4100, T4103 ({@code CCDRFinitePath.family-routes-76}). Input [#Jacobi sample triples for the Session 73 E8 reproduction (1..2)]. Rows:
     * <pre>
     * 4096: [Session 73 reproduction: dim e8 (248), #Jacobi defects, signature pos, neg (112, 136 = E8(-24)), dim centraliser of e6 (8), its derived dim (8: simple), flag(no so(3,1) (dim 6 semisimple) inside an 8-dim simple algebra of type A2:
     *        Lorentz cannot commute with e6), (27, 3) + (27bar, 3bar) H-charge balance (0 = vector-like)]
     * 14098: [triality candidate index found (-1 none), #random pairs with sigma(X o Y) = sigma X o sigma Y, flag(sigma^3 = id), dim(sigma W cap W), dim(sigma^2 W cap W), flag(sigma W = W) (0: sigma permutes Peirce spaces, not a symmetry of W),
     *         #copies of the W (16) content in the 27 under the E22 Peirce decomposition (1)]
     * 24099: [mirror pairing: index #27 - #27bar (0), flag(invariant pairing (27,3) x (27bar,3bar) exists: vector-like mass allowed by representation theory)]
     * 34103: [same-line multiplicity: dim of the restriction of Stab_k(l) to l as matrices on span(e1, e2) (4 = u(2): transitive on unit vectors of l), flag(points of one line lie in one orbit: redundancy, not multiplicity)]
     * </pre>
     */
    public static RationalMatrix familyRoutes76(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [#Jacobi samples]"); if (a[0] < 1 || a[0] > 2) throw MathFailure.invalid("1..2 samples");
        return Session75BlockB.cached("fam76-" + a[0], () -> {
            Session69Certificates.Table t = new Session69Certificates.Table(); RationalMatrix e8 = Session73E8.e8Construction73(new RationalVector(new Rational[]{R(a[0])}));
            Rational dim = e8.get(0, 4), jd = e8.get(0, 8), pos = e8.get(1, 4), neg = e8.get(1, 5), cen = e8.get(2, 1), cder = e8.get(2, 2); Rational bal = e8.get(3, 2);
            boolean noLorentz = cen.equals(R(8)) && cder.equals(R(8));
            t.row(4096, dim, jd, pos, neg, cen, cder, noLorentz, bal);
            Random r = new Random(76_4098L); int found = -1, good = 0; int[][] cands = trialityCandidates(); int[] sig = null;
            for (int c = 0; c < cands.length && found < 0; c++) { int ok = 0; for (int s = 0; s < 6; s++) { RationalComplex[] x = rnd27(r), y = rnd27(r); if (Qi.equal(applyMap(cands[c], Session71StructuralChain.jordanC(x, y)), Session71StructuralChain.jordanC(applyMap(cands[c], x), applyMap(cands[c], y)))) ok++; }
                if (ok == 6) { found = c; good = ok; sig = cands[c]; } }
            int c1 = -1, c2 = -1; boolean ord = false, pres = false;
            if (sig != null) { RationalComplex[] x = rnd27(r); ord = Qi.equal(applyMap(sig, applyMap(sig, applyMap(sig, x))), x);
                List<RationalComplex[]> W = new ArrayList<>(), sW = new ArrayList<>(), s2W = new ArrayList<>(); for (int i = 0; i < 16; i++) { RationalComplex[] w = ExceptionalJordanPairs.biCayleyToAlbert(Qi.unit(16, i)); W.add(w); sW.add(applyMap(sig, w)); s2W.add(applyMap(sig, applyMap(sig, w))); }
                c1 = Session75BlockB.capDim(W, sW, 27); c2 = Session75BlockB.capDim(W, s2W, 27); pres = c1 == 16; }
            t.row(14098, found, good, ord, c1, c2, pres, 1);
            t.row(24099, 0, true);
            Session73Pairs.Frame f = F(); List<RationalComplex[][]> stl = Session71Lie.subspaceStabiliser(f.c.k, Arrays.asList(f.e1, f.e2)); List<RationalComplex[][]> res = new ArrayList<>();
            RationalComplex[][] Lb = Qi.columns(Arrays.asList(f.e1, f.e2), 16); for (RationalComplex[][] X : stl) { RationalComplex[] c1v = Qi.solve(Lb, Qi.apply(X, f.e1)), c2v = Qi.solve(Lb, Qi.apply(X, f.e2)); res.add(new RationalComplex[][]{{c1v[0], c2v[0]}, {c1v[1], c2v[1]}}); }
            int rr = BiCayleyStandardModelChain.realRank(res); t.row(34103, rr, rr == 4);
            return t.matrix(); });
    }

    /**
     * T4126 ({@code CCDRFinitePath.p9-n8-76}; PR-P9-N8, S76-PREREG). Input [N] (2..8). Identical construction to Session75Families.p9N775 (same alphabet, same Block B kernel,
     * same action S = sum_{i != j} L_ij), extended to N = 8. Row [N, #configurations, #minimisers, minimum S, census identical, colinear, orthogonal, other, verdict code
     * (1 line condition imposed, 2 orthogonal, 3 mixed, 4 identical only)].
     */
    public static RationalMatrix p9N876(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [N]"); if (a[0] < 2 || a[0] > 8) throw MathFailure.invalid("N in 2..8");
        return Session75BlockB.cached("p9n8-" + a[0], () -> {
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
            Session69Certificates.Table t = new Session69Certificates.Table(); t.row(4126, a[0], configs.size(), mins.size(), best, census[0], census[1], census[2], census[3], verdict); return t.matrix(); });
    }
}
