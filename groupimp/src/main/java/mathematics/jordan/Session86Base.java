package mathematics.jordan;

import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;

/**
 * Session 86 (T5681-T5850) shared exact helpers: canonical subspaces of Q(i)^n (reduced row echelon bases, canonical keys), the linear constructions used by the
 * frozen grammar G86 (PR-CL86) and the selection predicates (NPU, PR-SEL86). Star data are the U83 T_nat stars of Session84Base (vacuum centre p = 1,
 * labels y_i = s_i + Psi(u_i)). No CCDR output and no expected value.
 */
final class Session86Base {
    private Session86Base() {}

    // ------------------------------------------------------------------ canonical subspaces
    /** A subspace of Q(i)^n with its reduced row echelon basis (canonical). */
    static final class Sp implements java.io.Serializable {
        private static final long serialVersionUID = 1L;
        final int n; final RationalComplex[][] b; final String key; Sp(int n, RationalComplex[][] b) { this.n = n; this.b = b; this.key = n + ":" + Arrays.deepToString(b); }
        int dim() { return b.length; } List<RationalComplex[]> vecs() { return Arrays.asList(b); }
        @Override public boolean equals(Object o) { return o instanceof Sp && ((Sp) o).key.equals(key); } @Override public int hashCode() { return key.hashCode(); } }
    static Sp span(int n, List<RationalComplex[]> v) { if (v.isEmpty()) return new Sp(n, new RationalComplex[0][]); RationalComplex[][] m = new RationalComplex[v.size()][]; for (int i = 0; i < m.length; i++) { need(v.get(i).length == n, "vector length"); m[i] = v.get(i).clone(); }
        int r = Qi.rref(m).size(); return new Sp(n, Arrays.copyOf(m, r)); }
    static Sp whole(int n) { List<RationalComplex[]> v = new ArrayList<>(); for (int i = 0; i < n; i++) v.add(Qi.unit(n, i)); return span(n, v); }
    static Sp zero(int n) { return new Sp(n, new RationalComplex[0][]); }
    /** Kernel of a linear system given by coefficient rows (each of length n); no rows: the whole space. */
    static Sp ker(int n, List<RationalComplex[]> rows) { if (rows.isEmpty()) return whole(n); RationalComplex[][] m = rows.toArray(new RationalComplex[0][]); return span(n, Qi.kernel(m)); }
    /** Annihilator {xi : xi . u = 0 for all u in U} (bilinear pairing, no conjugation). */
    static Sp ann(Sp U) { return ker(U.n, U.vecs()); }
    static Sp sum(Sp A, Sp B) { List<RationalComplex[]> v = new ArrayList<>(A.vecs()); v.addAll(B.vecs()); return span(A.n, v); }
    static Sp cap(Sp A, Sp B) { List<RationalComplex[]> r = new ArrayList<>(ann(A).vecs()); r.addAll(ann(B).vecs()); return ker(A.n, r); }
    static Sp of(List<Object[]> rows, int n) { List<RationalComplex[]> v = new ArrayList<>(); for (Object[] o : rows) { RationalComplex[] x = new RationalComplex[n]; for (int i = 0; i < n; i++) x[i] = (RationalComplex) o[i]; v.add(x); } return span(n, v); }

    // ------------------------------------------------------------------ exterior / tensor data on V = C^5
    /** u ^ v in Lambda^2 coordinates (Session82Rho.PAIR order). */
    static RationalComplex[] wedge(RationalComplex[] u, RationalComplex[] v) { RationalComplex[] o = Qi.zeros(10); for (int t = 0; t < 10; t++) { int p = Session82Rho.PAIR[t][0], q = Session82Rho.PAIR[t][1]; o[t] = u[p].multiply(v[q]).subtract(u[q].multiply(v[p])); } return o; }
    /** Skew matrix of w in Lambda^2. */
    static RationalComplex[][] skew(RationalComplex[] w) { RationalComplex[][] s = Qi.zero(5, 5); for (int t = 0; t < 10; t++) { int p = Session82Rho.PAIR[t][0], q = Session82Rho.PAIR[t][1]; s[p][q] = w[t]; s[q][p] = w[t].negate(); } return s; }
    /** rho(E_ab) on Lambda^2 (10 x 10 integer, Session82Rho.rhoInt). */
    static final long[][][] RHO = new long[25][][];
    static { for (int a = 0; a < 5; a++) for (int b = 0; b < 5; b++) RHO[5 * a + b] = Session82Rho.rhoInt(a, b); }
    static RationalComplex[][] rho(RationalComplex[] X) { RationalComplex[][] m = Qi.zero(10, 10); for (int e = 0; e < 25; e++) { if (Qi.isZero(X[e])) continue; for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) if (RHO[e][i][j] != 0) m[i][j] = m[i][j].add(X[e].multiply(cq(RHO[e][i][j]))); } return m; }
    static RationalComplex[][] mat5(RationalComplex[] X) { RationalComplex[][] m = new RationalComplex[5][5]; for (int e = 0; e < 25; e++) m[e / 5][e % 5] = X[e]; return m; }
    static RationalComplex[] flat5(RationalComplex[][] m) { RationalComplex[] o = new RationalComplex[25]; for (int e = 0; e < 25; e++) o[e] = m[e / 5][e % 5]; return o; }
    static long binom(int n, int k) { return k < 0 || k > n ? 0 : Session84Base.binom(n, k); }

    // ------------------------------------------------------------------ stars and the NPU predicate (PR-SEL86)
    static List<Session84Base.Star> stars() { return Session84Base.tnat(); }
    /** Neighbour plane M(u) as a subspace of V. */
    static Sp plane(RationalComplex[] u) { return of(Session84Base.plane(u), 5); }
    /** NPU at the vacuum centre: all neighbour planes equal (r = 0 vacuous, r = 1 true). */
    static boolean npu(Session84Base.Star s) { if (s.u.size() <= 1) return true; Sp p0 = plane(s.u.get(0)); for (RationalComplex[] u : s.u) if (!plane(u).equals(p0)) return false; return true; }
    /** Native annihilators: L_x of the vacuum centre and L_y of each label (10 coordinates: w then xi). */
    static Sp Lvac() { return of(Session84Base.modelL(Session84Base.modelVec(Qi.ONE, Qi.zeros(10))), 10); }
    static Sp Ly(Session84Base.Star s, int i) { return of(Session84Base.modelL(Session84Base.modelVec(s.s.get(i), s.u.get(i))), 10); }
    /** 0 + M^0 inside V + V* (10 coordinates). */
    static Sp zeroPlusAnn(Sp M) { List<RationalComplex[]> v = new ArrayList<>(); for (RationalComplex[] x : ann(M).vecs()) { RationalComplex[] y = Qi.zeros(10); for (int i = 0; i < 5; i++) y[5 + i] = x[i]; v.add(y); } return span(10, v); }
    static String sha(String s) { return Long.toString(sha48(s)); }
    static RationalComplex[] cvec(long... x) { RationalComplex[] o = new RationalComplex[x.length]; for (int i = 0; i < x.length; i++) o[i] = cq(x[i]); return o; }
    static RationalComplex[] e2(int i, int j) { RationalComplex[] u = Qi.zeros(10); u[Session82Rho.IDX[i][j]] = i < j ? Qi.ONE : Qi.ONE.negate(); return u; }
}
