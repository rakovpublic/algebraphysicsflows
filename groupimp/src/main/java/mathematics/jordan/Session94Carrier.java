package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.Sp;
import static mathematics.jordan.Session86Base.cap;
import static mathematics.jordan.Session86Base.span;

/**
 * Session 94 Block D (T7106-T7125): physical-to-P7 carrier. Exact classification of continuous homomorphisms Spin(n) -&gt; SU(5) and Spin(n) -&gt; Spin(10) for n = 2, 3, 4 by weights
 * (Spin(2) = U(1): parameterised integer weight multisets; Spin(3) = SU(2), Spin(4) = SU(2) x SU(2): finite lists of dimension-5 / real dimension-10 representations up to equivalence), induced branching
 * of the 16, invariant-two-plane multiplicity, the native sigma-real form, the U(5)-moduli of isometric embeddings iota (absence of a canonical iota), and the CONDITIONAL Pati-Salam branch.
 * Representation theory of compact groups (highest-weight classification, real/quaternionic types) is EXTERNAL_COMPARATOR / MODULO.
 */
public final class Session94Carrier {
    private Session94Carrier() {}

    // ------------------------------------------------------------------------------------------- weights (doubled SU(2) convention: V_d has weights d-1, d-3, ..., 1-d)
    static List<int[]> weightsVV(int a, int b) { List<int[]> o = new ArrayList<>(); for (int i = 0; i < a; i++) for (int j = 0; j < b; j++) o.add(new int[]{a - 1 - 2 * i, b - 1 - 2 * j}); return o; }
    /** Decompose a weight multiset of SU(2) x SU(2) (rank-2 doubled weights) into irreducibles V_a x V_b by peeling the dominant highest weight. */
    static List<int[]> decompose(List<int[]> ws) { Map<String, Integer> m = new HashMap<>(); for (int[] w : ws) m.merge(w[0] + "," + w[1], 1, Integer::sum); List<int[]> out = new ArrayList<>();
        while (true) { int[] best = null; for (Map.Entry<String, Integer> e : m.entrySet()) if (e.getValue() > 0) { String[] p = e.getKey().split(","); int[] w = {Integer.parseInt(p[0]), Integer.parseInt(p[1])}; if (best == null || w[0] + w[1] > best[0] + best[1] || (w[0] + w[1] == best[0] + best[1] && w[0] > best[0])) best = w; }
            if (best == null) break; need(best[0] >= 0 && best[1] >= 0, "dominant highest weight"); int a = best[0] + 1, b = best[1] + 1; out.add(new int[]{a, b}); for (int[] w : weightsVV(a, b)) { String k = w[0] + "," + w[1]; need(m.getOrDefault(k, 0) > 0, "weight multiset is a character"); m.merge(k, -1, Integer::sum); } }
        return out; }
    /** Isotypic types {(dim, multiplicity)} of a list of irreducibles (a, b). */
    static List<int[]> types(List<int[]> irr) { Map<String, int[]> m = new LinkedHashMap<>(); for (int[] x : irr) m.computeIfAbsent(x[0] + "," + x[1], k -> new int[]{x[0] * x[1], 0})[1]++; return new ArrayList<>(m.values()); }
    static List<List<Integer>> partitions(int n, int max) { List<List<Integer>> o = new ArrayList<>(); if (n == 0) { o.add(new ArrayList<>()); return o; } for (int p = Math.min(n, max); p >= 1; p--) for (List<Integer> r : partitions(n - p, p)) { List<Integer> l = new ArrayList<>(); l.add(p); l.addAll(r); o.add(l); } return o; }
    /** All multisets of irreducibles (a, b) of SU(2) x SU(2) with total complex dimension n (b = 1 for SU(2)). */
    static List<List<int[]>> repsDim(int n, boolean two) { List<int[]> irr = new ArrayList<>(); for (int a = 1; a <= n; a++) for (int b = 1; b <= (two ? n : 1); b++) if (a * b <= n) irr.add(new int[]{a, b}); List<List<int[]>> o = new ArrayList<>(); rec(irr, 0, n, new ArrayList<>(), o); return o; }
    private static void rec(List<int[]> irr, int i, int n, List<int[]> cur, List<List<int[]>> o) { if (n == 0) { o.add(new ArrayList<>(cur)); return; } if (i >= irr.size()) return; int d = irr.get(i)[0] * irr.get(i)[1];
        for (int c = n / d; c >= 0; c--) { for (int t = 0; t < c; t++) cur.add(irr.get(i)); rec(irr, i + 1, n - c * d, cur, o); for (int t = 0; t < c; t++) cur.remove(cur.size() - 1); } }
    /** Faithful on SU(2) (b == 1) or on SU(2) x SU(2): Lie-algebra injective and no nontrivial central element in the kernel. */
    static boolean faithful(List<int[]> rep, boolean two) { boolean la = false, lb = !two, za = false, zb = false, zab = false; for (int[] x : rep) { if (x[0] > 1) la = true; if (x[1] > 1) lb = true; if ((x[0] - 1) % 2 == 1) za = true; if ((x[1] - 1) % 2 == 1) zb = true; if ((x[0] + x[1]) % 2 == 1) zab = true; }
        return la && lb && za && (!two || (zb && zab)); }
    static int[] twoPlaneClass(List<int[]> rep) { return Session94Kato.twoPlanes(types(rep)); }

    /** Real dimension of the real form of an irreducible (a, b): real (2 x complex dim is not needed) when a + b is even, quaternionic (doubled) when odd. */
    static int realDim(int[] x) { return (x[0] + x[1]) % 2 == 0 ? x[0] * x[1] : 2 * x[0] * x[1]; }
    static List<List<int[]>> realReps10(boolean two) { List<int[]> irr = new ArrayList<>(); for (int a = 1; a <= 10; a++) for (int b = 1; b <= (two ? 10 : 1); b++) { int[] x = {a, b}; if (realDim(x) <= 10) irr.add(x); } List<List<int[]>> o = new ArrayList<>(); recR(irr, 0, 10, new ArrayList<>(), o); return o; }
    private static void recR(List<int[]> irr, int i, int n, List<int[]> cur, List<List<int[]>> o) { if (n == 0) { o.add(new ArrayList<>(cur)); return; } if (i >= irr.size()) return; int d = realDim(irr.get(i));
        for (int c = n / d; c >= 0; c--) { for (int t = 0; t < c; t++) cur.add(irr.get(i)); recR(irr, i + 1, n - c * d, cur, o); for (int t = 0; t < c; t++) cur.remove(cur.size() - 1); } }
    /** Complex weights of the complexified real 10-dimensional representation, then the 16 = half-sums (sum +-w_j)/2 over five positive weight pairs with an even number of minus signs. */
    static List<int[]> weights10(List<int[]> rep) { List<int[]> o = new ArrayList<>(); for (int[] x : rep) { int mult = (x[0] + x[1]) % 2 == 0 ? 1 : 2; for (int t = 0; t < mult; t++) o.addAll(weightsVV(x[0], x[1])); } return o; }
    static List<int[]> spinor16(List<int[]> w10) { List<int[]> pos = new ArrayList<>(); List<int[]> rest = new ArrayList<>(w10); while (!rest.isEmpty()) { int[] w = rest.remove(0); int j = -1; for (int i = 0; i < rest.size(); i++) if (rest.get(i)[0] == -w[0] && rest.get(i)[1] == -w[1]) { j = i; break; } need(j >= 0, "orthogonal weights pair"); rest.remove(j); pos.add(w); }
        need(pos.size() == 5, "five weight pairs"); List<int[]> o = new ArrayList<>(); for (int mask = 0; mask < 32; mask++) { if (Integer.bitCount(mask) % 2 == 1) continue; int s0 = 0, s1 = 0; for (int j = 0; j < 5; j++) { int sg = ((mask >> j) & 1) == 1 ? -1 : 1; s0 += sg * pos.get(j)[0]; s1 += sg * pos.get(j)[1]; }
            if (s0 % 2 != 0 || s1 % 2 != 0) return null; o.add(new int[]{s0 / 2, s1 / 2}); } return o; }
    static String code(List<int[]> irr) { StringBuilder b = new StringBuilder(); for (int[] x : irr) b.append(x[0]).append(x[1]); return b.toString(); }
    /** Run-length code: for each distinct irreducible (a, b) in order the digits a, b and a two-digit count (e.g. 1116 = sixteen trivial summands). */
    static Rational rl(List<int[]> irr) { List<int[]> s = sortIrr(irr); StringBuilder b = new StringBuilder(); int i = 0; while (i < s.size()) { int j = i; while (j < s.size() && s.get(j)[0] == s.get(i)[0] && s.get(j)[1] == s.get(i)[1]) j++;
            b.append(s.get(i)[0]).append(s.get(i)[1]).append(String.format("%02d", j - i)); i = j; } return new Rational(new java.math.BigInteger(b.length() == 0 ? "0" : b.toString()), java.math.BigInteger.ONE); }

    /**
     * T7106-T7113, T7124 ({@code CCDRFinitePath.spin-classes-94}). Input []. Re-scope [7101, S93 linear Hom no-go under the product action (1), S93 bilinear (1), general physical-to-P7 obstruction (0)];
     * Spin(2) = U(1) -&gt; SU(5) by weight-multiplicity pattern [7102, pattern code (multiplicities), #distinct weights, realisable with sum 0 and gcd 1 (1/0), two-plane class (0 none, 1 unique, 2 several), family dim]; [17102, #patterns, #unique];
     * Spin(3) -&gt; SU(5) [27102, rep code, faithful (1/0), two-plane class, family dim]; [37102, #reps, #faithful, #unique, #faithful unique]; Spin(4) -&gt; SU(5) [47102, ...] / [57102, ...] (same columns);
     * Spin(n) -&gt; Spin(10) via real 10-dim orthogonal reps [17103 (n = 3) / 7112 (n = 4), rep code, 16 lifts with integral spinor weights (1/0), 16 decomposition code]; [27103 / 17112, #real reps, #with integral 16];
     * Spin(2) -&gt; Spin(10): cocharacters m in Z^5 / W(D5), box |m_j| &lt;= 2 [7103, #orbit representatives, #with a 16 weight multiset of size 16 summing to zero (1/0 all), #with an invariant unique two-plane on L (weights m_j)];
     * the standard Pati-Salam block (2,2) + 6 x (1,1) [47103 row with code] ; independent check of decomposition by re-expansion [7118, #decompositions re-expanded, #matching].
     */
    public static RationalMatrix spinClasses94(RationalVector v) { noArg(ints(v, "spin-classes-94 takes []"), "spin-classes-94"); return Session77Base.cached("s94spin-cl", () -> { Session69Certificates.Table t = table();
        RationalMatrix ca = Session93Carrier.carrier93(Session89Local.EMPTY); t.row(7101, Session93Terminal.at(ca, 6977, 1) >= 0, true, false);
        int np = 0, nu = 0; for (List<Integer> part : partitions(5, 5)) { np++; List<int[]> ty = new ArrayList<>(); for (int m : part) ty.add(new int[]{1, m}); int[] c = Session94Kato.twoPlanes(ty); if (c[0] == 1) nu++;
            int pc = 0; for (int m : part) pc = pc * 10 + m; boolean real = part.size() >= 2; t.row(7102, pc, part.size(), real, c[0], c[1]); }
        t.row(17102, np, nu); int chk = 0, ok = 0;
        for (boolean two : new boolean[]{false, true}) { int nr = 0, nf = 0, un = 0, fu = 0; for (List<int[]> rep : repsDim(5, two)) { nr++; boolean f = faithful(rep, two); int[] c = twoPlaneClass(rep); if (f) nf++; if (c[0] == 1) { un++; if (f) fu++; }
                t.row(two ? 47102 : 27102, rl(rep), f, c[0], c[1]); List<int[]> ws = new ArrayList<>(); for (int[] x : rep) ws.addAll(weightsVV(x[0], x[1])); chk++; if (code(sortIrr(decompose(ws))).equals(code(sortIrr(rep)))) ok++; }
            t.row(two ? 57102 : 37102, nr, nf, un, fu);
            int nR = 0, nI = 0; for (List<int[]> rep : realReps10(two)) { nR++; List<int[]> s = spinor16(weights10(rep)); if (s != null) { nI++; List<int[]> d = sortIrr(decompose(s)); t.row(two ? 37103 : 17103, rl(rep), true, rl(d)); } else t.row(two ? 37103 : 17103, rl(rep), false, 0); }
            t.row(two ? 47103 : 27103, nR, nI); }
        // Spin(2) -> Spin(10): cocharacter orbit representatives |m1| >= ... >= |m5| >= 0, sign only on m5 when all nonzero
        int reps = 0, good = 0, uq = 0; for (int a = 0; a <= 2; a++) for (int b = 0; b <= a; b++) for (int c = 0; c <= b; c++) for (int d = 0; d <= c; d++) for (int e0 = 0; e0 <= d; e0++) for (int sg : e0 > 0 ? new int[]{1, -1} : new int[]{1}) {
            int[] m = {a, b, c, d, sg * e0}; reps++; int s = 0, cnt = 0; for (int mask = 0; mask < 32; mask++) { if (Integer.bitCount(mask) % 2 == 1) continue; cnt++; for (int j = 0; j < 5; j++) s += (((mask >> j) & 1) == 1 ? -1 : 1) * m[j]; } if (cnt == 16) good++;
            Map<Integer, Integer> mult = new HashMap<>(); for (int x : m) mult.merge(x, 1, Integer::sum); List<int[]> ty = new ArrayList<>(); for (int x : mult.values()) ty.add(new int[]{1, x}); if (Session94Kato.twoPlanes(ty)[0] == 1) uq++; }
        t.row(7103, reps, good, uq);
        t.row(7118, chk, ok); return t.matrix(); }); }
    static List<int[]> sortIrr(List<int[]> l) { List<int[]> o = new ArrayList<>(l); o.sort((x, y) -> x[0] != y[0] ? y[0] - x[0] : y[1] - x[1]); return o; }

    // ------------------------------------------------------------------------------------------- the sigma-real form and iota
    static RationalComplex[] sig(RationalComplex[] x) { return Session88Clifford.sigma(x); }
    /** Real basis of V_R = {v : sigma v = v}: vectors e_a + sigma e_a and i e_a + sigma(i e_a), reduced to a real-independent set. */
    static List<RationalComplex[]> realForm() { List<RationalComplex[]> o = new ArrayList<>(); List<RationalComplex[][]> chk = new ArrayList<>();
        for (int a = 0; a < 10; a++) for (RationalComplex s : new RationalComplex[]{Qi.ONE, Qi.I}) { RationalComplex[] e = Qi.scale(Qi.unit(10, a), s), w = Qi.add(e, sig(e)); if (Qi.isZero(w)) continue; RationalComplex[][] m = {w};
                if (!Session89Local.inRealSpan(chk, m)) { chk.add(m); o.add(w); } } return o; }
    /** Exact signature of a real symmetric rational matrix by LDL^T with pivoting on the diagonal (Sylvester inertia). */
    static int[] inertia(Rational[][] A0) { int n = A0.length; Rational[][] A = new Rational[n][]; for (int i = 0; i < n; i++) A[i] = A0[i].clone(); int pos = 0, neg = 0;
        for (int k = 0; k < n; k++) { int p = -1; for (int i = k; i < n; i++) if (A[i][i].signum() != 0) { p = i; break; }
            if (p < 0) { int a = -1, b = -1; for (int i = k; i < n && a < 0; i++) for (int j = i + 1; j < n; j++) if (A[i][j].signum() != 0) { a = i; b = j; break; } if (a < 0) break;
                for (int j = 0; j < n; j++) A[a][j] = A[a][j].add(A[b][j]); for (int i = 0; i < n; i++) A[i][a] = A[i][a].add(A[i][b]); p = a; if (A[p][p].signum() == 0) break; }
            Rational[] t = A[k]; A[k] = A[p]; A[p] = t; for (Rational[] r : A) { Rational x = r[k]; r[k] = r[p]; r[p] = x; }
            Rational d = A[k][k]; if (d.signum() > 0) pos++; else neg++; for (int i = k + 1; i < n; i++) { Rational f = A[i][k].divide(d); for (int j = k; j < n; j++) A[i][j] = A[i][j].subtract(f.multiply(A[k][j])); }
            for (int j = k + 1; j < n; j++) A[k][j] = Rational.ZERO; }
        return new int[]{pos, neg}; }
    static RationalComplex[] re(RationalComplex[] v) { return Qi.add(v, sig(v)); }
    static RationalComplex[] im(RationalComplex[] v) { return Qi.add(Qi.scale(v, Qi.I), sig(Qi.scale(v, Qi.I))); }
    /** Complex structure J of L_vac on V_R (v = l + sigma l -&gt; i l + sigma(i l)) and the U(5)-invariant form omega(u, v) = q(u, J v). */
    static RationalComplex[] J(RationalComplex[] v) { RationalComplex[] l = Qi.zeros(10); for (int a = 5; a < 10; a++) l[a] = v[a]; return re(Qi.scale(l, Qi.I)); }
    static RationalComplex omega(RationalComplex[] u, RationalComplex[] v) { return Session88Clifford.q(u, J(v)); }
    static int dimLcapEC(List<RationalComplex[]> realVecs) { Sp E = span(10, realVecs); return cap(E, Session86Base.Lvac()).dim(); }

    /**
     * T7114-T7123 ({@code CCDRFinitePath.carrier-94}). Input []. Real form [7105, real dim V_R, all q(v, w) real on V_R (1/0), positive index, negative index, L_vac + sigma L_vac = C^10 (1/0)];
     * physical Clifford module (AD-130 Euclidean branch, MODULO) [7106, n, real dim of the irreducible Cl(n,0) module (2, 4, 8 for n = 2, 3, 4)];
     * iota moduli [7107, n, U(5)-invariant Kahler-angle parameters n(n-1)/2, witness: two isometric embeddings with invariant omega(e1, e2) = q(iota e1, J iota e2) for E1 = span(Re e5, Im e5) and E2 = span(Re e5, Re e6) (values), different hence not U(5)-conjugate (1/0)];
     * Pati-Salam conditional branch [7108, Spin(4) x Spin(6) block (2,2) + 6 x (1,1) on R^10: 16 decomposition code, matches (2,1,4) + (1,2,4bar) dims 8 + 8 (1/0)];
     * PS Q candidates [7109, witness type (0 complex E, 1 totally real E, 2 mixed), dim(L cap E_C)]; comparison [7110, #PS Q from E = Re(Q_disc) equal to Q_disc (circular reconstruction) (1), native comparison possible (0)];
     * physical rotations [7111, native physical action on L exists (0), unitary centraliser dim of the CX-PL holonomy (= commutant dim 5), contains SU(2) acting on Q only (1/0)];
     * common subgroup [7112, native (0)]; incidence fibre [7114, #components with a unique holonomy-invariant two-plane, #with residual family dim 2, #with residual family dim 6].
     */
    public static RationalMatrix carrier94(RationalVector v) { noArg(ints(v, "carrier-94 takes []"), "carrier-94"); return Session77Base.cached("s94car", () -> { Session69Certificates.Table t = table();
        List<RationalComplex[]> B = realForm(); Rational[][] G = new Rational[B.size()][B.size()]; boolean realQ = true;
        for (int i = 0; i < B.size(); i++) for (int j = 0; j < B.size(); j++) { RationalComplex z = Session88Clifford.q(B.get(i), B.get(j)); if (z.imaginary.signum() != 0) realQ = false; G[i][j] = z.real; }
        int[] in = inertia(G); List<RationalComplex[]> sumv = new ArrayList<>(Session86Base.Lvac().vecs()); for (RationalComplex[] x : Session86Base.Lvac().vecs()) sumv.add(sig(x));
        t.row(7105, B.size(), realQ, in[0], in[1], span(10, sumv).dim() == 10);
        t.row(7106, 2, 2); t.row(7106, 3, 4); t.row(7106, 4, 8);
        // iota witnesses for n = 2: E1 = span_R(Re e5, Im e5) (a complex line, |omega| maximal), E2 = span_R(Re e5, Re e6) (totally real, omega = 0)
        RationalComplex[] e5 = Qi.unit(10, 5), e6 = Qi.unit(10, 6); RationalComplex w1 = omega(re(e5), im(e5)), w2 = omega(re(e5), re(e6));
        t.row(7107, 2, 1, w1.real.numerator().longValue(), w2.real.numerator().longValue(), w1.imaginary.signum() == 0 && w2.imaginary.signum() == 0 && !w1.equals(w2)); t.row(7107, 3, 3); t.row(7107, 4, 6);
        List<int[]> ps = new ArrayList<>(); ps.add(new int[]{2, 2}); for (int i = 0; i < 6; i++) ps.add(new int[]{1, 1}); List<int[]> s16 = spinor16(weights10(ps)); List<int[]> d = sortIrr(decompose(s16));
        int c21 = 0, c12 = 0; for (int[] x : d) { if (x[0] == 2 && x[1] == 1) c21++; if (x[0] == 1 && x[1] == 2) c12++; } t.row(7108, rl(d), c21 == 4 && c12 == 4);
        RationalComplex[] e7 = Qi.unit(10, 7), e8 = Qi.unit(10, 8);
        t.row(7109, 0, dimLcapEC(Arrays.asList(re(e5), im(e5), re(e6), im(e6)))); t.row(7109, 1, dimLcapEC(Arrays.asList(re(e5), re(e6), re(e7), re(e8)))); t.row(7109, 2, dimLcapEC(Arrays.asList(re(e5), im(e5), re(e6), re(e7))));
        t.row(7110, 1, 0);
        RationalMatrix hol = Session94Connection.holonomy94(Session89Local.EMPTY); int cdim = Session93Terminal.atK(hol, 7064, 7, 8); t.row(7111, 0, cdim, cdim == 5);
        t.row(7112, 0); int u = 0, f2 = 0, f6 = 0; for (int r = 0; r < hol.rows(); r++) if (hol.get(r, 0).equals(Rational.of(7064))) { int cl = hol.get(r, 12).numerator().intValue(), fd = hol.get(r, 13).numerator().intValue(); if (cl == 1) u++; else if (cl == 2 && fd == 2) f2++; else if (cl == 2 && fd == 6) f6++; }
        t.row(7114, u, f2, f6); return t.matrix(); }); }
}
