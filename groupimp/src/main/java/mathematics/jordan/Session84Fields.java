package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import java.util.*;
import static mathematics.jordan.Session77Base.*;
import static mathematics.jordan.Session84Base.*;

/**
 * Session 84 Stream C (T5426-T5446; PR-C84, AD-49): algebraic carriers only. The native Clifford module and chirality, the fermionic carrier U_fer = C^0(K; S+) = S+ (x) C^V
 * (d0 = m, so(10)-commutant End(C^V)), the normal quotient N_e = S+ / T_p(cone) and its P_p- and l_M-structure (SEL_B), chart transporters g_xy = exp(omega_y - omega_x)
 * and their holonomy (X_GAUGE), and the Clifford Yukawa map Sym^2 S+ -&gt; V. Lorentz, statistics and dynamics are not touched (AD-49).
 */
public final class Session84Fields {
    private Session84Fields() {}

    /**
     * T5426-T5428 ({@code CCDRFinitePath.clifford-carrier-84}). Input [mode 0].
     * <pre>15426: [model, |V| = n + 1, dim U_fer = 16 |V|, d0 (SL5-singlets: Lambda^0 copies), m (copies of S+), flag(d0 = m), dim so(10)-commutant = |V|^2]
     * 5426: [#complexes, #d0 = m, native Clifford defects (0), chirality omega on S+ (num), on S- (num), omega^2 (num), order of omega, #SL5-singlet weights per S+ copy (1)]</pre>
     */
    public static RationalMatrix cliffordCarrier84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84clf", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int cnt = 0, ok = 0; int singlets = 0; for (int S : EVEN) if (S == 0 || S == 31) singlets++; // gl5-weight 0 (trace-free) only for S = empty set
            int cs = Session84Family.commutantDim(Session84Family.so10());
            for (Star s : tnat()) { int V = s.n() + 1; cnt++; int d0 = singlets * V, m = V; if (d0 == m) ok++; t.row(15426, s.idx, V, 16 * V, d0, m, d0 == m, cs * V * V); }
            // chirality: omega = prod_i gamma(e_i + e*_i) gamma(e_i - e*_i) on Lambda C^5
            long[][] om = null; for (int i = 0; i < 5; i++) { long[][] gp = add(wedgeOp(i), contrOp(i), 1), gm = add(wedgeOp(i), contrOp(i), -1); long[][] f = mm(gp, gm); om = om == null ? f : mm(om, f); }
            long ep = om[EVEN[3]][EVEN[3]], op = om[ODD[3]][ODD[3]]; boolean scalar = true; for (int i = 0; i < 32; i++) for (int j = 0; j < 32; j++) { long want = i != j ? 0 : ((Integer.bitCount(i) & 1) == 0 ? ep : op); if (om[i][j] != want) scalar = false; }
            long[][] o2 = mm(om, om); int order = 1; long[][] pw = om; while (!isId(pw) && order < 8) { pw = mm(pw, om); order++; }
            t.row(5426, cnt, ok, Session81Annihilator.cliffordDefects(), scalar ? ep : 99, scalar ? op : 99, o2[0][0], order, singlets); return t.matrix(); });
    }
    static long[][] add(long[][] a, long[][] b, long s) { long[][] o = new long[a.length][a.length]; for (int i = 0; i < a.length; i++) for (int j = 0; j < a.length; j++) o[i][j] = a[i][j] + s * b[i][j]; return o; }
    static boolean isId(long[][] m) { for (int i = 0; i < m.length; i++) for (int j = 0; j < m.length; j++) if (m[i][j] != (i == j ? 1 : 0)) return false; return true; }

    /**
     * T5429, T5430, T5442 ({@code CCDRFinitePath.deform-labels-84}). Input [mode 0].
     * <pre>5429: [dim T_p(cone) native (rank of p and Psi(e_ij)), dim N_e = 16 - that, model: dim of the gl5-commutant on N_e (1 = irreducible), flag(Lambda^2 W* lowering maps Lambda^4 into T_p: acts trivially on N_e),
     *        #P_p-invariant proper non-zero subspaces (0), #l_M blocks, block dims (3, 2), Y eigenvalues on the blocks (2, -3), flag(matches (3bar,1)_2 + (1,2)_-3, conditional on [SEL])]</pre>
     */
    public static RationalMatrix deformLabels84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84dlb", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); List<RationalComplex[]> tp = new ArrayList<>(Session82Theta.ident().psi); tp.add(Session83Universe.p()); int dt = rank(tp, 16);
            int[] L4 = new int[5]; int q = 0; for (int S : EVEN) if (Integer.bitCount(S) == 4) L4[q++] = S;
            // gl5 on Lambda^4 (x) det^-1/2: commutant dimension (mod p, 5 x 5)
            List<long[]> rows = new ArrayList<>(); for (int x = 0; x < 5; x++) for (int y = 0; y < 5; y++) { long[][] g = mm(wedgeOp(x), contrOp(y)); long[][] A = new long[5][5]; for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) A[i][j] = g[L4[i]][L4[j]];
                    for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) { long[] r = new long[25]; for (int k = 0; k < 5; k++) { r[k * 5 + j] += A[i][k]; r[i * 5 + k] -= A[k][j]; } for (int k = 0; k < 25; k++) r[k] = Math.floorMod(r[k], Session84Chevalley.P); rows.add(r); } }
            int comm = 25 - Session84Chevalley.rankMod(rows.toArray(new long[0][]), 25);
            boolean lowerInTp = true; for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) { long[][] l = mm(contrOp(j), contrOp(i)); for (int S : L4) for (int T = 0; T < 32; T++) if (l[T][S] != 0 && Integer.bitCount(T) != 2) lowerInTp = false; }
            // l_M blocks and Y = diag(3,3,-2,-2,-2)
            Map<Integer, Integer> ev = new TreeMap<>(); for (int S : L4) { int y = 0; for (int i = 0; i < 5; i++) if ((S & (1 << i)) != 0) y += i < 2 ? 3 : -2; ev.merge(y, 1, Integer::sum); }
            List<Integer> keys = new ArrayList<>(ev.keySet()); Collections.reverse(keys); int b1 = ev.get(keys.get(0)), b2 = ev.get(keys.get(1));
            boolean match = keys.get(0) == 2 && b1 == 3 && keys.get(1) == -3 && b2 == 2;
            t.row(5429, dt, 16 - dt, comm, lowerInTp, comm == 1 ? 0 : -1, ev.size(), b1, b2, keys.get(0), keys.get(1), match); return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------ transport
    static RationalComplex[] omega(Star s, int i) { RationalComplex sv = s.s.get(i); if (Qi.isZero(sv)) return null; RationalComplex[] w = new RationalComplex[10]; for (int q = 0; q < 10; q++) w[q] = s.u.get(i)[q].divide(sv); return w; }
    /** exp(omega) acting on the model Lambda C^5 for a 2-form omega: 1 + w + w^2/2 + ... (nilpotent, exact). */
    static RationalComplex[][] expOp(RationalComplex[] w) { RationalComplex[][] W = Qi.zero(32, 32); for (int q = 0; q < 10; q++) { if (Qi.isZero(w[q])) continue; long[][] m = mm(wedgeOp(Session82Rho.PAIR[q][0]), wedgeOp(Session82Rho.PAIR[q][1])); for (int i = 0; i < 32; i++) for (int j = 0; j < 32; j++) if (m[i][j] != 0) W[i][j] = W[i][j].add(w[q].multiply(c(m[i][j]))); }
        RationalComplex[][] E = Qi.identity(32), term = Qi.identity(32); for (int k = 1; k <= 3; k++) { term = Qi.scale(Qi.mul(term, W), Qi.of(Rational.of(1, k))); E = Qi.add(E, term); } return E; }
    static RationalComplex[] apply(RationalComplex[][] M, RationalComplex[] v) { RationalComplex[] o = Qi.zeros(M.length); for (int i = 0; i < M.length; i++) { RationalComplex z = Qi.ZERO; for (int j = 0; j < v.length; j++) if (!Qi.isZero(M[i][j]) && !Qi.isZero(v[j])) z = z.add(M[i][j].multiply(v[j])); o[i] = z; } return o; }
    static RationalComplex[] sub(RationalComplex[] a, RationalComplex[] b) { RationalComplex[] o = new RationalComplex[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].subtract(b[i]); return o; }

    /**
     * T5431, T5439 ({@code CCDRFinitePath.unipotent-transport-84}). Input [mode 0].
     * <pre>15431: [model, #labels in the chart (s != 0), #outside (s = 0, reported, not transported), #A1 edges among {p} + chart labels, #edges with g_xy x ~ y, #edges with g_yx = g_xy^-1]
     * 5431: [#T_nat, #edges, #transport ok, #inverse ok, #labels outside the chart, dim of the ambiguity {n in Lambda^2 L_y : n x = 0} for the edge (p, e01) (model), flag(transporters pairwise commute)]</pre>
     */
    public static RationalMatrix unipotentTransport84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84ut", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int m = 0, E = 0, ok = 0, inv = 0, out = 0; boolean commute = true;
            for (Star s : tnat()) { m++; List<RationalComplex[]> om = new ArrayList<>(); om.add(Qi.zeros(10)); int o = 0; for (int i = 0; i < s.n(); i++) { RationalComplex[] w = omega(s, i); if (w == null) o++; else om.add(w); } out += o; int e = 0, k = 0, iv = 0;
                for (int i = 0; i < om.size(); i++) for (int j = i + 1; j < om.size(); j++) { RationalComplex[] d = sub(om.get(j), om.get(i)); if (!isZ(w22(d, d))) continue; e++;
                    RationalComplex[] x = modelVec(c(1), om.get(i)), y = modelVec(c(1), om.get(j)); RationalComplex[][] g = expOp(d), gi = expOp(sub(om.get(i), om.get(j)));
                    if (proportional(apply(g, x), y)) k++; if (Qi.isZero(sub(Qi.mul(g, gi)[0], Qi.unit(32, 0))) && isIdC(Qi.mul(g, gi))) iv++;
                    if (j == i + 1 && i + 2 < om.size()) { RationalComplex[][] h = expOp(sub(om.get(i + 2), om.get(i))); if (!Qi.isZero(Qi.commutator(g, h))) commute = false; } }
                E += e; ok += k; inv += iv; t.row(15431, s.idx, om.size() - 1, o, e, k, iv); }
            // ambiguity: x = 1, y = e01; L_y = span(e0, e1, e2*, e3*, e4*); Lambda^2 L_y acting on x = 1
            List<long[][]> Ly = new ArrayList<>(); Ly.add(wedgeOp(0)); Ly.add(wedgeOp(1)); for (int i = 2; i < 5; i++) Ly.add(contrOp(i)); List<Object[]> cols = new ArrayList<>();
            for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) { long[][] n = mm(Ly.get(i), Ly.get(j)); Object[] v = new Object[32]; for (int r = 0; r < 32; r++) v[r] = c(n[r][0]); cols.add(v); }
            int imgRank = rankF(cols, 32); t.row(5431, m, E, ok, inv, out, 10 - imgRank, commute); return t.matrix(); });
    }
    static boolean isIdC(RationalComplex[][] M) { for (int i = 0; i < M.length; i++) for (int j = 0; j < M.length; j++) if (!M[i][j].equals(i == j ? Qi.ONE : Qi.ZERO) && !(Qi.isZero(M[i][j]) && i != j)) { if (i == j && Qi.isZero(M[i][j].subtract(Qi.ONE))) continue; return false; } return true; }

    /**
     * T5432-T5433 ({@code CCDRFinitePath.holonomy-84}). Input [mode 0].
     * <pre>15432: [model, #A1 triangles among {p} + chart labels, #with trivial holonomy g_xy g_yz g_zx = 1, dim span{omega_y - omega_x}, dim of the span of their commutators (0: abelian)]
     * 5432: [#T_nat, #triangles, #trivial, max transporter-span dim, max commutator dim, holonomy Lie algebra dim (0), flag(G''-valued non-abelian link field produced) = 0]</pre>
     */
    public static RationalMatrix holonomy84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84hol", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int m = 0, T = 0, triv = 0, maxSpan = 0, maxComm = 0;
            for (Star s : tnat()) { m++; List<RationalComplex[]> om = new ArrayList<>(); om.add(Qi.zeros(10)); for (int i = 0; i < s.n(); i++) { RationalComplex[] w = omega(s, i); if (w != null) om.add(w); }
                int n = om.size(); boolean[][] A = new boolean[n][n]; List<RationalComplex[]> diffs = new ArrayList<>(); for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) { RationalComplex[] d = sub(om.get(j), om.get(i)); A[i][j] = A[j][i] = isZ(w22(d, d)) && !Qi.isZero(d); if (A[i][j]) diffs.add(d); }
                int tr = 0, tv = 0; for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) for (int k = j + 1; k < n; k++) if (A[i][j] && A[j][k] && A[i][k]) { tr++; RationalComplex[] tot = Qi.add(Qi.add(sub(om.get(j), om.get(i)), sub(om.get(k), om.get(j))), sub(om.get(i), om.get(k))); if (Qi.isZero(tot)) tv++; }
                int span = Session83Universe.rankQ(diffs); // commutators of wedge operators by 2-forms vanish identically (even forms commute)
                int comm = 0; for (int i = 0; i < Math.min(diffs.size(), 4); i++) for (int j = i + 1; j < Math.min(diffs.size(), 4); j++) if (!Qi.isZero(Qi.commutator(expOp(diffs.get(i)), expOp(diffs.get(j))))) comm++;
                T += tr; triv += tv; maxSpan = Math.max(maxSpan, span); maxComm = Math.max(maxComm, comm); t.row(15432, s.idx, tr, tv, span, comm); }
            t.row(5432, m, T, triv, maxSpan, maxComm, 0, false); return t.matrix(); });
    }

    /**
     * T5434, T5443 ({@code CCDRFinitePath.yukawa-clifford-84}). Input [mode 0].
     * <pre>5434: [mult of C in S+ (x) S+ (0: no scalar mass), mult of V in S+ (x) S+ (1), #labels and centres with Gamma(psi, psi) = 0 (pure), #labels checked, #label pairs with (Gamma(y_i, y_j) = 0 iff A1), #pairs]</pre>
     */
    public static RationalMatrix yukawaClifford84(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s84yuk", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int c1 = Session84Family.klimyk(Session84Family.SPLUS, Session84Family.weights("S+"), Session84Family.TRIV), cV = Session84Family.klimyk(Session84Family.SPLUS, Session84Family.weights("S+"), Session84Family.VEC);
            int pure = 0, tot = 0, pr = 0, pok = 0; for (Star s : tnat()) { for (RationalComplex[] y : s.y) { tot++; if (Qi.isZero(Q(y))) pure++; } for (int i = 0; i < s.n(); i++) for (int j = i + 1; j < s.n(); j++) { pr++; boolean g = Qi.isZero(B(s.y.get(i), s.y.get(j))); if (g == (adj(s.y.get(i), s.y.get(j)) || proportional(s.y.get(i), s.y.get(j)))) pok++; } }
            t.row(5434, c1, cV, pure, tot, pok, pr); return t.matrix(); });
    }
}
