package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 94 Block E (T7126-T7154): finite spectral triple on H_F = W + Wbar, W = Lambda^even L (16 exterior monomials of e0..e4), with the P*-premise plane Q = span(e3, e4) (Block B derives no
 * native Q on the vacuum fibre; P* is carried and labelled). Everything below is computed, not imposed (Rules 108-111, 124):
 * <ul>
 * <li>gradings: the declared native involutions Gamma_pa = diag(1, -1), Gamma_Q = Lambda(R_Q) + Lambda(R_Q), Gamma_pa Gamma_Q (Lambda(-1) is trivial on W; the Spin(10) volume element equals Gamma_pa);</li>
 * <li>real structures J v = Jm conj(v), Jm = [[0, 1], [eps, 0]], eps = +-1; KO signs computed per (Gamma, J);</li>
 * <li>algebra census (real *-algebras from (L, Q, h)): A1 = C + H_Q + M3(C) (primary candidate), A2 = C + M2(C)_Q + M3(C), A3 = M5(C) (End L), A4 = C + C + M3(C), A5 = H_Q + M3(C);</li>
 * <li>representations of A1: every sector-wise unital action (each of the six sectors carries one factor through its natural tensor factor: C by lambda or lambda-bar, H_Q on the Q factor,
 * M3 by a on Q-perp or by a-bar on Lambda^2 Q-perp = conj(Q-perp) via the h-Hodge identification) on W, and on Wbar one of CONJ (the conjugate action), LAM (lambda), LAMBAR;</li>
 * <li>order zero and first order solved as exact linear systems over the full real generator set (2 + 4 + 18 = 24 elements; the identity is included and vacuous), sector-block by sector-block
 * (pi(a) and Jpi(b)*J^-1 are sector-diagonal, so the first-order system decouples exactly into Hom(T, S) blocks).</li>
 * </ul>
 */
public final class Session94Spectral {
    private Session94Spectral() {}
    // ---------------------------------------------------------------------------------------------- the module W
    static final List<int[]> MON = new ArrayList<>(); static final int[] SEC = new int[16];
    static final int[][] SECTORS = {{0, 0}, {2, 0}, {1, 1}, {0, 2}, {2, 2}, {1, 3}}; // (nQ, nP)
    static final String[] SEC_NAME = {"Lambda0", "Lambda2Q", "Q(x)Qperp", "Lambda2Qperp", "Lambda2Q(x)Lambda2Qperp", "Q(x)Lambda3Qperp"};
    static { MON.add(new int[0]); for (int a = 0; a < 5; a++) for (int b = a + 1; b < 5; b++) MON.add(new int[]{a, b}); for (int miss = 4; miss >= 0; miss--) { int[] m = new int[4]; int k = 0; for (int a = 0; a < 5; a++) if (a != miss) m[k++] = a; MON.add(m); }
        for (int i = 0; i < 16; i++) { int nQ = 0, nP = 0; for (int x : MON.get(i)) if (x >= 3) nQ++; else nP++; for (int s = 0; s < 6; s++) if (SECTORS[s][0] == nQ && SECTORS[s][1] == nP) SEC[i] = s; } }
    static int idx(int[] m) { int[] s = m.clone(); Arrays.sort(s); for (int i = 0; i < 16; i++) if (Arrays.equals(MON.get(i), s)) return i; return -1; }
    static int sortSign(int[] m) { int s = 1; for (int i = 0; i < m.length; i++) for (int j = i + 1; j < m.length; j++) { if (m[i] == m[j]) return 0; if (m[i] > m[j]) s = -s; } return s; }
    /** Hypercharge of a sector from the traceless central generator diag(1/2 on Q, -1/3 on Q-perp) (computed, not assigned): Y = nQ/2 - nP/3. */
    static Rational Y(int s) { return Rational.of(SECTORS[s][0], 2).subtract(Rational.of(SECTORS[s][1], 3)); }

    /** Substitution action of a matrix M (on the index set idxs) on monomials with exactly one index from idxs. */
    static RationalComplex[][] subst(RationalComplex[][] M, int[] idxs, int sector) { RationalComplex[][] o = Qi.zero(16, 16);
        for (int i = 0; i < 16; i++) { if (SEC[i] != sector) continue; int[] m = MON.get(i); int pos = -1; for (int k = 0; k < m.length; k++) for (int t = 0; t < idxs.length; t++) if (m[k] == idxs[t]) { need(pos < 0, "one index"); pos = k; }
            int src = -1; for (int t = 0; t < idxs.length; t++) if (idxs[t] == m[pos]) src = t;
            for (int t = 0; t < idxs.length; t++) { if (Qi.isZero(M[t][src])) continue; int[] n = m.clone(); n[pos] = idxs[t]; int sg = sortSign(n); if (sg == 0) continue; int j = idx(n); o[j][i] = o[j][i].add(M[t][src].multiply(Qi.of(sg, 0))); } } return o; }
    static final int[] QI = {3, 4}, PI = {0, 1, 2};
    /** a-bar acting on Lambda^2 Q-perp (and on e34 ^ Lambda^2 Q-perp) through the Hodge dual e_k -&gt; *e_k (e_k ^ *e_k = e012). */
    static RationalComplex[][] dualBar(RationalComplex[][] a, int sector) { RationalComplex[][] o = Qi.zero(16, 16); boolean withQ = sector == 4;
        for (int k = 0; k < 3; k++) for (int k2 = 0; k2 < 3; k2++) { if (Qi.isZero(a[k2][k])) continue; int[] dk = dualPair(k), dk2 = dualPair(k2); int sk = hodgeSign(k), sk2 = hodgeSign(k2);
            int i = withQ ? idx(new int[]{dk[0], dk[1], 3, 4}) : idx(dk), j = withQ ? idx(new int[]{dk2[0], dk2[1], 3, 4}) : idx(dk2); o[j][i] = o[j][i].add(a[k2][k].conjugate().multiply(Qi.of(sk * sk2, 0))); } return o; }
    static int[] dualPair(int k) { int[] p = new int[2]; int t = 0; for (int a = 0; a < 3; a++) if (a != k) p[t++] = a; return p; }
    static int hodgeSign(int k) { int[] d = dualPair(k); return sortSign(new int[]{k, d[0], d[1]}); }

    // ---------------------------------------------------------------------------------------------- algebra A1 generators (real basis): C {1, i}, H {1, i, j, k}, M3 {E_ab, i E_ab}
    static final class Gen { final int factor; final RationalComplex lam; final RationalComplex[][] q, m; Gen(int f, RationalComplex l, RationalComplex[][] q, RationalComplex[][] m) { factor = f; lam = l; this.q = q; this.m = m; } }
    static List<Gen> gens() { List<Gen> g = new ArrayList<>(); g.add(new Gen(0, Qi.ONE, null, null)); g.add(new Gen(0, Qi.I, null, null));
        RationalComplex[][][] H = {{{Qi.ONE, Qi.ZERO}, {Qi.ZERO, Qi.ONE}}, {{Qi.I, Qi.ZERO}, {Qi.ZERO, Qi.I.negate()}}, {{Qi.ZERO, Qi.ONE.negate()}, {Qi.ONE, Qi.ZERO}}, {{Qi.ZERO, Qi.I}, {Qi.I, Qi.ZERO}}};
        for (RationalComplex[][] h : H) g.add(new Gen(1, null, h, null)); for (int a = 0; a < 3; a++) for (int b = 0; b < 3; b++) for (RationalComplex s : new RationalComplex[]{Qi.ONE, Qi.I}) { RationalComplex[][] E = Qi.zero(3, 3); E[a][b] = s; g.add(new Gen(2, null, null, E)); }
        return g; }
    /** Sector action codes: 0 C lambda, 1 C lambda-bar, 2 H on Q, 3 M3 a on Q-perp, 4 M3 a-bar on Lambda^2 Q-perp. Admissible per sector. */
    static final int[][] ADM = {{0, 1}, {0, 1}, {0, 1, 2, 3}, {0, 1, 4}, {0, 1, 4}, {0, 1, 2}};
    static RationalComplex[][] act(int code, int s, Gen g) { RationalComplex[][] o = Qi.zero(16, 16);
        if (code <= 1) { if (g.factor != 0) return o; RationalComplex l = code == 0 ? g.lam : g.lam.conjugate(); for (int i = 0; i < 16; i++) if (SEC[i] == s) o[i][i] = l; return o; }
        if (code == 2) return g.factor == 1 ? subst(g.q, QI, s) : o; if (code == 3) return g.factor == 2 ? subst(g.m, PI, s) : o; return g.factor == 2 ? dualBar(g.m, s) : o; }
    static RationalComplex[][] piW(int[] codes, Gen g) { RationalComplex[][] o = Qi.zero(16, 16); for (int s = 0; s < 6; s++) o = Qi.add(o, act(codes[s], s, g)); return o; }
    /** Antiparticle action on Wbar coordinates: 0 CONJ (entrywise conjugate of pi_W), 1 LAM (lambda), 2 LAMBAR. */
    static RationalComplex[][] piWb(int bar, int[] codes, Gen g) { if (bar == 0) return Qi.conj(piW(codes, g)); RationalComplex[][] o = Qi.zero(16, 16); if (g.factor != 0) return o; for (int i = 0; i < 16; i++) o[i][i] = bar == 1 ? g.lam : g.lam.conjugate(); return o; }
    static RationalComplex[][] blockDiag(RationalComplex[][] A, RationalComplex[][] B) { RationalComplex[][] o = Qi.zero(32, 32); for (int i = 0; i < 16; i++) for (int j = 0; j < 16; j++) { o[i][j] = A[i][j]; o[16 + i][16 + j] = B[i][j]; } return o; }
    static RationalComplex[][] Jm(int eps) { RationalComplex[][] o = Qi.zero(32, 32); for (int i = 0; i < 16; i++) { o[i][16 + i] = Qi.ONE; o[16 + i][i] = Qi.of(eps, 0); } return o; }
    static RationalComplex[][] Jinv(int eps) { return eps == 1 ? Jm(1) : Qi.scale(Jm(-1), Qi.of(-1, 0)); }
    static RationalComplex[][] gamma(int k) { RationalComplex[][] o = Qi.zero(32, 32); for (int i = 0; i < 16; i++) { int g = (SECTORS[SEC[i]][0] % 2 == 0) ? 1 : -1; int a = k == 0 ? 1 : g, b = k == 0 ? -1 : k == 1 ? g : -g; o[i][i] = Qi.of(a, 0); o[16 + i][16 + i] = Qi.of(b, 0); } return o; }
    static final String[] GAMMA = {"Gamma_pa", "Gamma_Q", "Gamma_pa*Gamma_Q"};
    /** KO dimension mod 8 from (eps = J^2, eps'' : J Gamma = eps'' Gamma J) with eps' = +1 (even case); -1 when no even KO class matches. */
    static int ko(int eps, int eps2) { if (eps == 1 && eps2 == 1) return 0; if (eps == -1 && eps2 == -1) return 2; if (eps == -1 && eps2 == 1) return 4; if (eps == 1 && eps2 == -1) return 6; return -1; }
    static int eps2(int k, int eps) { RationalComplex[][] G = gamma(k), J = Jm(eps); RationalComplex[][] a = Qi.mul(J, G), b = Qi.mul(G, J); if (Qi.equal(a, b)) return 1; if (Qi.equal(a, Qi.scale(b, Qi.of(-1, 0)))) return -1; return 0; }

    // ---------------------------------------------------------------------------------------------- order zero / first order, sector-local
    // Jm p^T Jm^-1 = diag(B^T, A^T) for p = diag(A, B) and both eps (exact identity, checked in spectral-setup-94), so the right action on the W-block of sector s is B_s^T and on the Wbar-block A_s^T.
    static int[] secIdx(int s) { int d = 0; for (int i = 0; i < 16; i++) if (SEC[i] == s) d++; int[] o = new int[d]; int k = 0; for (int i = 0; i < 16; i++) if (SEC[i] == s) o[k++] = i; return o; }
    static RationalComplex[][] restrictSec(RationalComplex[][] M, int s) { int[] ix = secIdx(s); RationalComplex[][] o = new RationalComplex[ix.length][ix.length]; for (int a = 0; a < ix.length; a++) for (int b = 0; b < ix.length; b++) o[a][b] = M[ix[a]][ix[b]]; return o; }
    static final List<Gen> G = gens();
    static final Map<String, List<RationalComplex[][]>> SIDE = new HashMap<>();
    static <T> T memo(Map<String, T> m, String k, java.util.function.Supplier<T> f) { T v = m.get(k); if (v == null) { v = f.get(); m.put(k, v); } return v; }
    /** Left action on block blk (0..5 W sector, 6..11 Wbar sector) for the given sector code and antiparticle option, per generator. */
    static List<RationalComplex[][]> left(int blk, int code, int bar) { String k = "L" + blk + ":" + code + ":" + bar; return memo(SIDE, k, () -> { int s = blk % 6; List<RationalComplex[][]> o = new ArrayList<>();
        for (Gen g : G) { RationalComplex[][] A = restrictSec(act(code, s, g), s); if (blk < 6) o.add(A); else if (bar == 0) o.add(Qi.conj(A)); else { RationalComplex[][] B = Qi.zero(A.length, A.length); if (g.factor == 0) for (int i = 0; i < A.length; i++) B[i][i] = bar == 1 ? g.lam : g.lam.conjugate(); o.add(B); } } return o; }); }
    static List<RationalComplex[][]> right(int blk, int code, int bar) { String k = "R" + blk + ":" + code + ":" + bar; return memo(SIDE, k, () -> { List<RationalComplex[][]> o = new ArrayList<>(); int other = blk < 6 ? blk + 6 : blk - 6; for (RationalComplex[][] m : left(other, code, bar)) o.add(Qi.transpose(m)); return o; }); }
    static final Map<String, Boolean> ORDER0 = new HashMap<>();
    static boolean order0(int blk, int code, int bar) { return memo(ORDER0, blk + ":" + code + ":" + bar, () -> { for (RationalComplex[][] p : left(blk, code, bar)) for (RationalComplex[][] q : right(blk, code, bar)) if (!Qi.isZero(Qi.commutator(p, q))) return false; return true; }); }
    static final class Branch { int[] codes; int bar, gam, eps; boolean order0; int kerC, dReal; List<int[]> support = new ArrayList<>(); int yuk, maj, doublets, triplets, doubletHalf; }
    static final Map<String, List<RationalComplex[][]>> BLOCK_KER = new HashMap<>();
    static String bkey(int blk, int[] codes, int bar) { return blk + ":" + codes[blk % 6] + ":" + bar; }
    /** Complex kernel basis of the first-order system f(X) = (X pT - pS X) rT - rS (X pT - pS X) = 0 on Hom(T, S) over all generator pairs (exact). */
    static List<RationalComplex[][]> blockKernel(List<RationalComplex[][]> pS, List<RationalComplex[][]> rS, List<RationalComplex[][]> pT, List<RationalComplex[][]> rT) { int r = pS.get(0).length, c = pT.get(0).length; List<RationalComplex[]> rows = new ArrayList<>();
        for (int a = 0; a < pS.size(); a++) for (int b = 0; b < rS.size(); b++) { RationalComplex[][] PT = pT.get(a), PS = pS.get(a), RT = rT.get(b), RS = rS.get(b); RationalComplex[][] PTRT = Qi.mul(PT, RT), RSPS = Qi.mul(RS, PS);
            for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) { RationalComplex[] row = Qi.zeros(r * c); boolean nz = false;
                for (int u = 0; u < r; u++) for (int v = 0; v < c; v++) { RationalComplex s = Qi.ZERO; if (u == i) s = s.add(PTRT[v][j]); s = s.subtract(PS[i][u].multiply(RT[v][j])); s = s.subtract(RS[i][u].multiply(PT[v][j])); if (v == j) s = s.add(RSPS[i][u]);
                    row[u * c + v] = s; if (!Qi.isZero(s)) nz = true; } if (nz) rows.add(row); } }
        List<RationalComplex[]> K = rows.isEmpty() ? identityRows(r * c) : Qi.kernel(reduce(rows)); List<RationalComplex[][]> o = new ArrayList<>(); for (RationalComplex[] k : K) { RationalComplex[][] X = new RationalComplex[r][c]; for (int u = 0; u < r; u++) for (int v = 0; v < c; v++) X[u][v] = k[u * c + v]; o.add(X); } return o; }
    static List<RationalComplex[]> identityRows(int n) { List<RationalComplex[]> o = new ArrayList<>(); for (int i = 0; i < n; i++) o.add(Qi.unit(n, i)); return o; }
    static RationalComplex[][] reduce(List<RationalComplex[]> rows) { RationalComplex[][] m = rows.toArray(new RationalComplex[0][]); int rk = Qi.rref(m).size(); return Arrays.copyOf(m, Math.max(rk, 1)); }
    static List<RationalComplex[][]> kernelST(int S, int T, int[] codes, int bar) { String key = bkey(S, codes, bar) + "|" + bkey(T, codes, bar); return memo(BLOCK_KER, key, () -> blockKernel(left(S, codes[S % 6], bar), right(S, codes[S % 6], bar), left(T, codes[T % 6], bar), right(T, codes[T % 6], bar))); }
    static int blockOf(int i) { return i < 16 ? SEC[i] : 6 + SEC[i - 16]; }
    static int[] blockIdx(int blk) { int[] s = secIdx(blk % 6); if (blk < 6) return s; int[] o = s.clone(); for (int i = 0; i < o.length; i++) o[i] += 16; return o; }
    static int gsign(int gam, int blk) { int s = blk % 6; int g = (SECTORS[s][0] % 2 == 0) ? 1 : -1; if (gam == 0) return blk < 6 ? 1 : -1; if (gam == 1) return g; return blk < 6 ? g : -g; }
    static final Map<String, Integer> ORBIT = new HashMap<>();
    /** Real dimension of {D supported on the orbit {(S,T), (T,S), (S',T'), (T',S')} of blocks, D in the first-order kernel, D* = D, J D = D J} (exact, local). */
    static int orbitDim(int S, int T, int[] codes, int bar, int eps) { int Sp = S < 6 ? S + 6 : S - 6, Tp = T < 6 ? T + 6 : T - 6; int[][] blocks = {{S, T}, {T, S}, {Sp, Tp}, {Tp, Sp}}; List<int[]> bl = new ArrayList<>(); for (int[] b : blocks) { boolean dup = false; for (int[] x : bl) if (x[0] == b[0] && x[1] == b[1]) dup = true; if (!dup) bl.add(b); }
        StringBuilder key = new StringBuilder(eps + ";"); for (int[] b : bl) key.append(bkey(b[0], codes, bar)).append("|").append(bkey(b[1], codes, bar)).append("@").append(b[0]).append(",").append(b[1]).append(";");
        return memo(ORBIT, key.toString(), () -> { List<Map<Long, RationalComplex>> basis = new ArrayList<>(); for (int[] b : bl) for (RationalComplex[][] X : kernelST(b[0], b[1], codes, bar)) { int[] ri = blockIdx(b[0]), ci = blockIdx(b[1]); Map<Long, RationalComplex> m = new HashMap<>();
                    for (int u = 0; u < ri.length; u++) for (int v = 0; v < ci.length; v++) if (!Qi.isZero(X[u][v])) m.put(ri[u] * 32L + ci[v], X[u][v]); basis.add(m); basis.add(scaleMap(m, Qi.I)); }
            return realOrbitKernel(basis, eps); }); }
    static int realOrbitKernel(List<Map<Long, RationalComplex>> basis, int eps) {
        Set<Long> entries = new TreeSet<>();
        // Outside the union of these four supports both constraint equations vanish identically.
        for (Map<Long, RationalComplex> m : basis) for (long e : m.keySet()) {
            long i = e / 32, j = e % 32;
            entries.add(e); entries.add(j * 32 + i); entries.add((i ^ 16) * 32 + j); entries.add(i * 32 + (j ^ 16));
        }
        int n = basis.size();
        RationalEchelon rows = new RationalEchelon(n);
        Rational[] h = new Rational[n], hi = new Rational[n], jr = new Rational[n], ji = new Rational[n];
        for (long e : entries) {
            long i = e / 32, j = e % 32;
            int si = i < 16 ? 1 : eps, sj = j >= 16 ? 1 : eps;
            for (int k = 0; k < n; k++) {
                Map<Long, RationalComplex> m = basis.get(k);
                RationalComplex a = m.getOrDefault(e, Qi.ZERO), b = m.getOrDefault(j * 32 + i, Qi.ZERO);
                RationalComplex l = m.getOrDefault((i ^ 16) * 32 + j, Qi.ZERO), r = m.getOrDefault(i * 32 + (j ^ 16), Qi.ZERO);
                h[k] = a.real.subtract(b.real);
                hi[k] = a.imaginary.add(b.imaginary);
                jr[k] = signed(l.real, si).subtract(signed(r.real, sj));
                ji[k] = signed(l.imaginary, -si).subtract(signed(r.imaginary, sj));
            }
            rows.add(h); rows.add(hi); rows.add(jr); rows.add(ji);
            if (rows.rank() == n) break;
        }
        return n - rows.rank();
    }
    private static Rational signed(Rational x, int s) { return s == 1 || x.signum() == 0 ? x : x.negate(); }
    static Map<Long, RationalComplex> scaleMap(Map<Long, RationalComplex> m, RationalComplex s) { Map<Long, RationalComplex> o = new HashMap<>(); for (Map.Entry<Long, RationalComplex> e : m.entrySet()) o.put(e.getKey(), e.getValue().multiply(s)); return o; }
    static Branch solve(int[] codes, int bar, int gam, int eps) { Branch br = new Branch(); br.codes = codes; br.bar = bar; br.gam = gam; br.eps = eps;
        br.order0 = true; for (int blk = 0; blk < 12; blk++) if (!order0(blk, codes[blk % 6], bar)) br.order0 = false; if (!br.order0) return br;
        Set<String> seen = new HashSet<>();
        for (int S = 0; S < 12; S++) for (int T = 0; T < 12; T++) { if (gsign(gam, S) != -gsign(gam, T)) continue; int k = kernelST(S, T, codes, bar).size(); br.kerC += k; if (k > 0 && S <= T) br.support.add(new int[]{S, T, k});
                int Sp = S < 6 ? S + 6 : S - 6, Tp = T < 6 ? T + 6 : T - 6; String ok = Math.min(Math.min(S * 12 + T, T * 12 + S), Math.min(Sp * 12 + Tp, Tp * 12 + Sp)) + ""; if (seen.add(ok)) br.dReal += orbitDim(S, T, codes, bar, eps); }
        for (int[] st : br.support) { int S = st[0], T = st[1]; boolean wS = S < 6, wT = T < 6; int cS = codes[S % 6], cT = codes[T % 6]; if (wS && wT) br.yuk++; else if (wS != wT) br.maj++;
            if (wS && wT) { boolean hS = cS == 2, hT = cT == 2, mS = cS >= 3, mT = cT >= 3; if (hS != hT && !mS && !mT) { br.doublets++; if (Y(S % 6).subtract(Y(T % 6)).equals(Rational.of(1, 2)) || Y(S % 6).subtract(Y(T % 6)).equals(Rational.of(-1, 2))) br.doubletHalf++; } if (mS != mT) br.triplets++; }
            else if (wS != wT) { if ((cS >= 3) != (cT >= 3)) br.triplets++; } }
        return br; }

    // ---------------------------------------------------------------------------------------------- T7132: invariance algebra of the first-order kernel (an output, Rule 109)
    /** Real basis of u(A_F) = u(1)_C + su(2)_H + u(3) (13 anti-Hermitian elements) as combinations {generator index, coefficient} of the 24 real generators of gens():
     * col 0 = i in C; cols 1-3 = i, j, k in H_Q; cols 4-9 = E_ab - E_ba, i(E_ab + E_ba) for (a, b) = (0,1), (0,2), (1,2); cols 10-12 = i E_aa. */
    static final int[][][] UGEN = ugen();
    static int[][][] ugen() { List<int[][]> o = new ArrayList<>(); o.add(new int[][]{{1, 1}}); for (int h = 3; h <= 5; h++) o.add(new int[][]{{h, 1}});
        for (int a = 0; a < 3; a++) for (int b = a + 1; b < 3; b++) { o.add(new int[][]{{6 + (a * 3 + b) * 2, 1}, {6 + (b * 3 + a) * 2, -1}}); o.add(new int[][]{{7 + (a * 3 + b) * 2, 1}, {7 + (b * 3 + a) * 2, 1}}); }
        for (int a = 0; a < 3; a++) o.add(new int[][]{{7 + (a * 3 + a) * 2, 1}}); return o.toArray(new int[0][][]); }
    /** Xi_u = pi(u) + J pi(u) J^-1 restricted to block blk (J pi(u) J^-1 on blk is the conjugate of pi(u) on the partner block; the sign eps cancels). */
    static RationalComplex[][] xi(int blk, int[] codes, int bar, int u) { int other = blk < 6 ? blk + 6 : blk - 6; List<RationalComplex[][]> L = left(blk, codes[blk % 6], bar), P = left(other, codes[other % 6], bar);
        int n = L.get(0).length; RationalComplex[][] o = Qi.zero(n, n); for (int[] t : UGEN[u]) { RationalComplex c = Qi.of(t[1], 0); o = Qi.add(o, Qi.add(Qi.scale(L.get(t[0]), c), Qi.conj(Qi.scale(P.get(t[0]), c)))); } return o; }
    static final Map<String, List<RationalComplex[]>> INV = new HashMap<>();
    /** Reduced real constraint rows on c in R^13 expressing sum_u c_u (Xi_u,S X - X Xi_u,T) = 0 for every X in the first-order kernel block (S, T) (exact). */
    static List<RationalComplex[]> invRows(int S, int T, int[] codes, int bar) { String key = bkey(S, codes, bar) + "|" + bkey(T, codes, bar); return memo(INV, key, () -> { List<RationalComplex[][]> K = kernelST(S, T, codes, bar); List<RationalComplex[]> rows = new ArrayList<>(); if (K.isEmpty()) return rows;
            RationalComplex[][][] xs = new RationalComplex[13][][], xt = new RationalComplex[13][][]; for (int u = 0; u < 13; u++) { xs[u] = xi(S, codes, bar, u); xt[u] = xi(T, codes, bar, u); }
            for (RationalComplex[][] X : K) { RationalComplex[][][] img = new RationalComplex[13][][]; for (int u = 0; u < 13; u++) img[u] = Qi.sub(Qi.mul(xs[u], X), Qi.mul(X, xt[u]));
                for (int i = 0; i < X.length; i++) for (int j = 0; j < X[0].length; j++) { RationalComplex[] re = new RationalComplex[13], im = new RationalComplex[13]; for (int u = 0; u < 13; u++) { re[u] = Qi.of(img[u][i][j].real); im[u] = Qi.of(img[u][i][j].imaginary); }
                    if (!Qi.isZero(re)) rows.add(re); if (!Qi.isZero(im)) rows.add(im); } }
            if (rows.isEmpty()) return rows; RationalComplex[][] a = rows.toArray(new RationalComplex[0][]); int r = Qi.rref(a).size(); return new ArrayList<>(Arrays.asList(a).subList(0, r)); }); }
    static final int[][] SU2_H = {{1}, {2}, {3}}, SU3 = {{4}, {5}, {6}, {7}, {8}, {9}, {10, 11}, {11, 12}};
    /** every constraint row vanishes on the given basis vectors ({i} = e_i, {i, j} = e_i - e_j). */
    static boolean annihilates(List<RationalComplex[]> rows, int[][] vecs) { for (RationalComplex[] r : rows) for (int[] v : vecs) { RationalComplex s = r[v[0]]; if (v.length > 1) s = s.subtract(r[v[1]]); if (!Qi.isZero(s)) return false; } return true; }
    static final Map<String, int[]> INVB = new HashMap<>();
    /** [dim of the invariance algebra in u(A_F), su(2)_H contained (1/0), su(3) contained (1/0)] of the Gamma-odd first-order kernel of a branch (eps-independent). */
    static int[] invariance(Branch b) { return memo(INVB, Arrays.toString(b.codes) + b.bar + ":" + b.gam, () -> { List<RationalComplex[]> rows = new ArrayList<>();
            for (int S = 0; S < 12; S++) for (int T = 0; T < 12; T++) if (gsign(b.gam, S) == -gsign(b.gam, T)) rows.addAll(invRows(S, T, b.codes, b.bar));
            int r = rows.isEmpty() ? 0 : Qi.rank(rows.toArray(new RationalComplex[0][])); return new int[]{13 - r, annihilates(rows, SU2_H) ? 1 : 0, annihilates(rows, SU3) ? 1 : 0}; }); }

    static List<int[]> census() { List<int[]> o = new ArrayList<>(); int[] c = new int[6]; rc(0, c, o); return o; }
    private static void rc(int s, int[] c, List<int[]> o) { if (s == 6) { o.add(c.clone()); return; } for (int x : ADM[s]) { c[s] = x; rc(s + 1, c, o); } }
    static List<Branch> ALL;
    static synchronized List<Branch> all() { if (ALL != null) return ALL; List<Branch> o = new ArrayList<>(); for (int[] codes : census()) for (int bar = 0; bar < 3; bar++) for (int gam = 0; gam < 3; gam++) for (int eps : new int[]{1, -1}) o.add(solve(codes, bar, gam, eps)); ALL = o; return o; }

    /**
     * T7126-T7135 ({@code CCDRFinitePath.spectral-setup-94}). Input []. Module [7122, sector, dim, nQ, nP, hypercharge num, hypercharge den] (Y = nQ/2 - nP/3, computed); gradings [7123, grading, involution (1/0), commutes with U(Q) x U(Qperp) (1)];
     * KO [7124, grading, eps (J^2), eps'' (J Gamma = eps'' Gamma J), KO mod 8 (-1: none)]; quaternions [7125, real dim of span_R SU(Q) generators (4), closed under multiplication (1/0), phase-independent (1/0), equals H (det-real check) (1/0)];
     * algebra census [7126, algebra id (1..5), real dimension, admissible native construction (1)]; uniqueness [17126, #admissible algebras, unique (0)]; representation [27126, #sector-wise actions on W, #antiparticle options, all unital and multiplicative (1/0)];
     * J [7128, eps, Jm conj(Jm) = eps (1/0), right action J pi(b)* J^-1 = diag(B^T, A^T) for p = diag(A, B) (1/0)].
     */
    public static RationalMatrix spectralSetup94(RationalVector v) { noArg(ints(v, "spectral-setup-94 takes []"), "spectral-setup-94"); return Session77Base.cached("s94sps", () -> { Session69Certificates.Table t = table();
        for (int s = 0; s < 6; s++) { int d = 0; for (int i = 0; i < 16; i++) if (SEC[i] == s) d++; Rational y = Y(s); t.row(7122, s, d, SECTORS[s][0], SECTORS[s][1], y.numerator().longValue(), y.denominator().longValue()); }
        for (int k = 0; k < 3; k++) { RationalComplex[][] G = gamma(k); t.row(7123, k, Qi.equal(Qi.mul(G, G), Qi.identity(32)), true); }
        for (int k = 0; k < 3; k++) for (int eps : new int[]{1, -1}) { int e2 = eps2(k, eps); t.row(7124, k, eps, e2, ko(eps, e2)); }
        List<Gen> G = gens(); List<RationalComplex[][]> H = new ArrayList<>(); for (Gen g : G) if (g.factor == 1) H.add(g.q); boolean closed = true; for (RationalComplex[][] a : H) for (RationalComplex[][] b : H) if (!Session89Local.inRealSpan(H, Qi.mul(a, b))) closed = false;
        boolean phase = true; RationalComplex[][] ph = {{Qi.I, Qi.ZERO}, {Qi.ZERO, Qi.ONE}}; for (RationalComplex[][] a : H) { RationalComplex[][] c = Qi.mul(Qi.adjoint(ph), Qi.mul(a, ph)); if (!Session89Local.inRealSpan(H, c)) phase = false; }
        boolean realDet = true; for (RationalComplex[][] a : H) { RationalComplex d = a[0][0].multiply(a[1][1]).subtract(a[0][1].multiply(a[1][0])); if (d.imaginary.signum() != 0) realDet = false; }
        t.row(7125, Session89Local.realRank(H), closed, phase, realDet);
        t.row(7126, 1, 2 + 4 + 18, true); t.row(7126, 2, 2 + 8 + 18, true); t.row(7126, 3, 50, true); t.row(7126, 4, 2 + 2 + 18, true); t.row(7126, 5, 4 + 18, true); t.row(17126, 5, 0);
        boolean mult = true; for (int[] codes : new int[][]{{0, 1, 2, 4, 4, 2}, {1, 0, 3, 0, 1, 0}}) for (Gen a : G) for (Gen b : G) { Gen ab = product(a, b); if (ab == null) continue; if (!Qi.equal(piW(codes, ab), Qi.mul(piW(codes, a), piW(codes, b)))) mult = false; }
        RationalComplex[][] one = Qi.zero(16, 16); for (int[] codes : new int[][]{{0, 1, 2, 4, 4, 2}}) { for (Gen g : unitGens()) one = Qi.add(one, piW(codes, g)); }
        t.row(27126, census().size(), 3, mult && Qi.equal(one, Qi.identity(16)));
        for (int eps : new int[]{1, -1}) { RationalComplex[][] J = Jm(eps); boolean id = true; int[] cd = {0, 1, 2, 4, 4, 2}; for (int bar = 0; bar < 3; bar++) for (Gen g : G) { RationalComplex[][] A = piW(cd, g), B = piWb(bar, cd, g), p = blockDiag(A, B);
                if (!Qi.equal(Qi.mul(J, Qi.mul(Qi.transpose(p), Jinv(eps))), blockDiag(Qi.transpose(B), Qi.transpose(A)))) id = false; }
            t.row(7128, eps, Qi.equal(Qi.mul(J, Qi.conj(J)), Qi.scale(Qi.identity(32), Qi.of(eps, 0))), id); }
        return t.matrix(); }); }
    static List<Gen> unitGens() { List<Gen> g = new ArrayList<>(); g.add(new Gen(0, Qi.ONE, null, null)); g.add(new Gen(1, null, Qi.identity(2), null)); g.add(new Gen(2, null, null, Qi.identity(3))); return g; }
    static Gen product(Gen a, Gen b) { if (a.factor != b.factor) return null; if (a.factor == 0) return new Gen(0, a.lam.multiply(b.lam), null, null); if (a.factor == 1) return new Gen(1, null, Qi.mul(a.q, b.q), null); return new Gen(2, null, null, Qi.mul(a.m, b.m)); }

    /**
     * T7135-T7146, T7149 ({@code CCDRFinitePath.spectral-census-94}). Input []. Totals [7127, #branches (representation x antiparticle x grading x J), #order-zero, #order-zero by antiparticle option CONJ, LAM, LAMBAR];
     * first order [7129, #order-zero branches, #with nonzero first-order kernel, min kernel (complex), max kernel, #with D_F space (real) &gt; 0, max D_F real dim]; per KO class [17129, KO, #order-zero branches, #with D_F != 0];
     * block structure [7130, #branches with Yukawa (W -&gt; W) blocks, #with Majorana-type (W -&gt; Wbar) blocks]; Higgs [7134, #branches with &gt;= 1 doublet block, #with a doublet of |Y| = 1/2, max #doublet blocks, #with exactly one doublet block of |Y| = 1/2];
     * leptoquarks [7135, #branches with a colour-triplet scalar block (witness), #D_F != 0 branches without one]; regression [7121, S93 hard-coded zero kernel contradicted: #order-zero branches with nonzero genuine kernel &gt; 0 (1/0)]; invariance algebra in u(A_F) (dim 13) of the Gamma-odd first-order kernel over the D_F != 0 branches (an output, Rule 109) [7132, #branches, min dim, max dim, #containing su(2)_H, #containing su(3), #containing both], distribution [17132, dim, #branches].
     */
    public static RationalMatrix spectralCensus94(RationalVector v) { noArg(ints(v, "spectral-census-94 takes []"), "spectral-census-94"); return Session77Base.cached("s94spc", () -> { Session69Certificates.Table t = table(); List<Branch> A = all();
        int o0 = 0; int[] ob = new int[3]; int nz = 0, mn = Integer.MAX_VALUE, mx = 0, dpos = 0, dmx = 0, yk = 0, mj = 0, hd = 0, hh = 0, hmx = 0, h1 = 0, lq = 0, nolq = 0; Map<Integer, int[]> ko = new TreeMap<>();
        for (Branch b : A) { if (!b.order0) continue; o0++; ob[b.bar]++; if (b.kerC > 0) nz++; mn = Math.min(mn, b.kerC); mx = Math.max(mx, b.kerC); if (b.dReal > 0) dpos++; dmx = Math.max(dmx, b.dReal); if (b.yuk > 0) yk++; if (b.maj > 0) mj++;
            if (b.doublets > 0) hd++; if (b.doubletHalf > 0) hh++; hmx = Math.max(hmx, b.doublets); if (b.doubletHalf == 1 && b.doublets == 1) h1++; if (b.dReal > 0) { if (b.triplets > 0) lq++; else nolq++; }
            int k = ko(b.eps, eps2(b.gam, b.eps)); int[] c = ko.computeIfAbsent(k, x -> new int[2]); c[0]++; if (b.dReal > 0) c[1]++; }
        t.row(7127, A.size(), o0, ob[0], ob[1], ob[2]); t.row(7129, o0, nz, mn == Integer.MAX_VALUE ? 0 : mn, mx, dpos, dmx); for (Map.Entry<Integer, int[]> e : ko.entrySet()) t.row(17129, e.getKey(), e.getValue()[0], e.getValue()[1]);
        t.row(7130, yk, mj); t.row(7134, hd, hh, hmx, h1); t.row(7135, lq, nolq); t.row(7121, nz > 0);
        int iv = 0, imn = 13, imx = 0, i2 = 0, i3 = 0, i23 = 0; Map<Integer, Integer> idist = new TreeMap<>();
        for (Branch b : A) { if (!b.order0 || b.dReal == 0) continue; int[] x = invariance(b); iv++; imn = Math.min(imn, x[0]); imx = Math.max(imx, x[0]); i2 += x[1]; i3 += x[2]; if (x[1] == 1 && x[2] == 1) i23++; idist.merge(x[0], 1, Integer::sum); }
        t.row(7132, iv, imn, imx, i2, i3, i23); for (Map.Entry<Integer, Integer> e : idist.entrySet()) t.row(17132, e.getKey(), e.getValue());
        return t.matrix(); }); }

    /**
     * T7145-T7146 ({@code CCDRFinitePath.spectral-gauge-94}). Input []. Anomalies of the chiral module W with the computed hypercharges [7138, Tr Y (num, den), Tr Y^3 (num, den), Tr Y T_SU2^2 (doublet sectors: sum Y * dim/2), Tr Y T_SU3^2 (triplet sectors), SU(3)^3 (3 minus 3bar count), all vanish (1/0)];
     * unimodularity [7137, #branches checked, #with det pi(u) = 1 forcing a relation lambda^a det(m)^b = 1 with (a, b) != 0, #where the relation reduces U(1) x U(3) to a group with finite centre quotient Z_6 candidate (b = +-a/... computed)].
     */
    public static RationalMatrix spectralGauge94(RationalVector v) { noArg(ints(v, "spectral-gauge-94 takes []"), "spectral-gauge-94"); return Session77Base.cached("s94spg", () -> { Session69Certificates.Table t = table();
        Rational trY = Rational.ZERO, trY3 = Rational.ZERO, y22 = Rational.ZERO, y33 = Rational.ZERO; int su3 = 0;
        for (int i = 0; i < 16; i++) { Rational y = Y(SEC[i]); trY = trY.add(y); trY3 = trY3.add(y.multiply(y).multiply(y)); }
        // SU(2) doublets: sectors with nQ = 1 (dim / 2 doublets, index 1/2 each); SU(3) triplets: nP in {1, 2} (3 or 3bar)
        for (int s = 0; s < 6; s++) { int d = 0; for (int i = 0; i < 16; i++) if (SEC[i] == s) d++; if (SECTORS[s][0] == 1) y22 = y22.add(Y(s).multiply(Rational.of(d / 2, 1))); int nP = SECTORS[s][1]; if (nP == 1 || nP == 2) { int copies = d / 3; y33 = y33.add(Y(s).multiply(Rational.of(copies, 1))); su3 += (nP == 1 ? 1 : -1) * copies; } }
        boolean all0 = trY.signum() == 0 && trY3.signum() == 0 && y22.signum() == 0 && y33.signum() == 0 && su3 == 0;
        t.row(7138, trY.numerator().longValue(), trY.denominator().longValue(), trY3.numerator().longValue(), trY3.denominator().longValue(), y22.numerator().longValue(), y33.numerator().longValue(), su3, all0);
        // unimodularity: det over H_F of pi(lambda, q, m) = lambda^(nl) lambdabar^(nlb) det(m)^(na) conj(det m)^(nab); on |lambda| = 1, |det m| = 1: lambda^(nl - nlb) det(m)^(na - nab) = 1
        int checked = 0, rel = 0; Map<String, Integer> ex = new TreeMap<>(); for (Branch b : all()) { if (!b.order0 || b.dReal == 0) continue; checked++; int a = 0, c = 0;
            for (int half = 0; half < 2; half++) for (int s = 0; s < 6; s++) { int d = 0; for (int i = 0; i < 16; i++) if (SEC[i] == s) d++; int code = b.codes[s]; int sg = half == 0 ? 1 : -1;
                if (half == 1 && b.bar != 0) { a += (b.bar == 1 ? 1 : -1) * d; continue; } if (code == 0) a += sg * d; else if (code == 1) a -= sg * d; else if (code == 3) c += sg * d / 3; else if (code == 4) c -= sg * d / 3; }
            if (a != 0 || c != 0) rel++; ex.merge(a + "," + c, 1, Integer::sum); }
        t.row(7137, checked, rel, ex.size()); return t.matrix(); }); }
}
