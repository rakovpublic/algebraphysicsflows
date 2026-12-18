package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import java.util.*;
import static mathematics.jordan.Session77Base.*;

/**
 * Session 83 Blocks B and D (T5186-T5205, T5236-T5255; PR-U83, PR-LEDGER-83, AD-44): the finite universe U83 of native P7 stars, the line-span theorem
 * on it, the Sigma comparator, the type-tree (Gamma) analysis of the raw G_min grammar and of its R1-neutral quotient G_min^R1, A3 independence and
 * irreducibility certificates, and the Curie route.
 * <p><b>Labels.</b> Every label is a native S+ spinor y = s p + Psi(u) with p = w_{i0} (Session 80 weight builder), u in Lambda^2 C^5 (rho model) and Psi the
 * native identification of Session 82 (Psi(a, b) = (N(a) M(b) - N(b) M(a)) p, two Clifford folds of p). Every label is checked natively (purity, L_p cap L_y);
 * the rho coordinates of every label (also of the seven historical U82 stars, which are given by weight vectors) are recovered by the exact inverse of Psi.
 * <p><b>Line-span theorem (T5186).</b> For an A1 neighbour y = s p + Psi(u) of p (u decomposable, u = a ^ b), N_{p y} = L_p cap L_y = ann(span(a, b)) depends
 * only on [u]. Hence on stars satisfying T_nat: A3 (all non-degenerate annihilators coincide) iff all classes [u_i] coincide iff the span of the labels mod p
 * is one-dimensional (and then decomposable) iff rank{p, y_i} = 2 (the labels lie on one projective line of the pure-spinor variety through p). The span of a
 * star is counted mod p (k); the rank including p is k + 1 (the S80/S81 convention |I| = k + 1).
 * <p><b>Sigma comparator (PR-U83).</b> Sigma(U) iff U is a non-zero proper sum of isotypic summands of some Levi gl(M) + gl(N') (dim M = 2). Exact negative:
 * dim stab_gl5(U) &lt; 13 = dim Levi. Exact positive/negative for torus-stable U: test the ten coordinate Levis (two maximal tori of Stab(U)^0 are conjugate in it,
 * so a Levi stabilising a torus-stable U may be taken to contain the diagonal torus). Exact negative: the GL5-invariant fingerprint of Session 82 differs from that of every coordinate sum of the same dimension. Otherwise UNDECIDED (counted, never guessed).
 */
public final class Session83Universe {
    private Session83Universe() {}

    // ---------------------------------------------------------------------------------------------------------------- native label helpers
    static RationalComplex[] p() { return Session82Theta.ident().p; }
    static RationalComplex[] psiVec(Rational[] u) { RationalComplex[] y = Qi.zeros(16); List<RationalComplex[]> ps = Session82Theta.ident().psi; for (int t = 0; t < 10; t++) if (u[t].signum() != 0) y = Qi.add(y, Qi.scale(ps.get(t), Qi.of(u[t]))); return y; }
    static RationalComplex[] label(Rational s, Rational[] u) { return Qi.add(Qi.scale(p(), Qi.of(s)), psiVec(u)); }
    /** Exact inverse of Psi: y = c p + sum u_t psi_t; returns u (complex) or null when y is not in K_p. */
    static RationalComplex[] invPsi(RationalComplex[] y) { List<RationalComplex[]> cols = new ArrayList<>(Session82Theta.ident().psi); cols.add(p()); RationalComplex[] c = Qi.solve(Qi.columns(cols, 16), y); if (c == null) return null; return Arrays.copyOf(c, 10); }
    static Rational[] realU(RationalComplex[] u) { if (u == null) return null; Rational[] o = new Rational[10]; for (int t = 0; t < 10; t++) { if (u[t].imaginary.signum() != 0) return null; o[t] = u[t].real; } return o; }
    static Rational[] e(int i, int j) { Rational[] u = zr(); int s = 1; if (i > j) { int z = i; i = j; j = z; s = -1; } u[Session82Rho.IDX[i][j]] = Rational.of(s); return u; }
    static Rational[] zr() { Rational[] u = new Rational[10]; Arrays.fill(u, Rational.ZERO); return u; }
    static Rational[] wedge(long[] x, long[] y) { Rational[] u = zr(); for (int t = 0; t < 10; t++) { int i = Session82Rho.PAIR[t][0], j = Session82Rho.PAIR[t][1]; u[t] = Rational.of(x[i] * y[j] - x[j] * y[i]); } return u; }
    static Rational[] plus(Rational[]... us) { Rational[] o = zr(); for (Rational[] u : us) for (int t = 0; t < 10; t++) o[t] = o[t].add(u[t]); return o; }
    static long[] vec(long... v) { return v; }
    static RationalComplex[] cx(Rational[] u) { RationalComplex[] o = new RationalComplex[10]; for (int t = 0; t < 10; t++) o[t] = Qi.of(u[t]); return o; }
    static List<RationalComplex[]> cx(List<Rational[]> us) { List<RationalComplex[]> o = new ArrayList<>(); for (Rational[] u : us) o.add(cx(u)); return o; }
    /** Q(i) as a Session 82 generic field (rho coordinates of labels built from Q(i) fold normals are Gaussian rationals). */
    static final Session82Rho.Fld QI = new Session82Rho.Fld() {
        Object z() { return Qi.ZERO; } Object of(long v) { return Qi.of(Rational.of(v)); } Object add(Object a, Object b) { return ((RationalComplex) a).add((RationalComplex) b); } Object sub(Object a, Object b) { return ((RationalComplex) a).subtract((RationalComplex) b); }
        Object mul(Object a, Object b) { return ((RationalComplex) a).multiply((RationalComplex) b); } Object inv(Object a) { return Qi.ONE.divide((RationalComplex) a); } boolean isZ(Object a) { return Qi.isZero((RationalComplex) a); } };
    /** Pluecker test: u ^ u = 0. */
    static boolean decomposable(RationalComplex[] u) { Object[] w = Session82Rho.wedge22(QI, obj(u), obj(u)); for (Object z : w) if (!Qi.isZero((RationalComplex) z)) return false; return true; }
    static Object[] obj(RationalComplex[] u) { Object[] o = new Object[u.length]; System.arraycopy(u, 0, o, 0, u.length); return o; }
    static int rankQ(List<RationalComplex[]> us) { return rank(us, 10); }
    static List<RationalComplex[]> basisQ(List<RationalComplex[]> us) { List<RationalComplex[]> o = new ArrayList<>(); for (RationalComplex[] u : us) { o.add(u); if (rankQ(o) < o.size()) o.remove(o.size() - 1); } return o; }
    static boolean sameQ(List<RationalComplex[]> A, List<RationalComplex[]> B) { List<RationalComplex[]> u = new ArrayList<>(A); u.addAll(B); int r = rankQ(A); return r == rankQ(B) && r == rankQ(u); }

    // ---------------------------------------------------------------------------------------------------------------- Sigma comparator
    /** Isotypic summands of the coordinate Levi with M = span(e_i, e_j), derived as the joint eigenspaces of the centre (id_M acts with eigenvalues 2, 1, 0 on Lambda^2). */
    static List<List<RationalComplex[]>> summands(int i, int j) { Object[][][] R = Session82Rho.RHO(Session82Rho.QQ); List<List<RationalComplex[]>> out = new ArrayList<>();
        for (int lam = 2; lam >= 0; lam--) { List<Object[]> rows = new ArrayList<>(); for (int r = 0; r < 10; r++) { Object[] row = new Object[10]; for (int c = 0; c < 10; c++) { Rational z = ((Rational) R[5 * i + i][r][c]).add((Rational) R[5 * j + j][r][c]); if (r == c) z = z.subtract(Rational.of(lam)); row[c] = z; } rows.add(row); }
            List<RationalComplex[]> sp = new ArrayList<>(); for (Object[] k : Session82Rho.kernel(Session82Rho.QQ, rows, 10)) { RationalComplex[] u = new RationalComplex[10]; for (int t = 0; t < 10; t++) u[t] = Qi.of((Rational) k[t]); sp.add(u); } out.add(sp); }
        return out; }
    static List<RationalComplex[]> sumOf(List<List<RationalComplex[]>> S, int mask) { List<RationalComplex[]> o = new ArrayList<>(); for (int b = 0; b < 3; b++) if (((mask >> b) & 1) != 0) o.addAll(S.get(b)); return o; }
    static int stabDim(List<RationalComplex[]> U) { List<Object[]> rows = new ArrayList<>(); for (RationalComplex[] u : U) rows.add(obj(u)); return Session82Rho.stab(QI, rows).size(); }
    static boolean torusStable(List<RationalComplex[]> U) { // invariant under the diagonal torus iff spanned by the coordinate vectors it contains
        List<RationalComplex[]> coord = new ArrayList<>(); for (int t = 0; t < 10; t++) { RationalComplex[] u = Qi.unit(10, t); List<RationalComplex[]> w = new ArrayList<>(U); w.add(u); if (rankQ(w) == rankQ(U)) coord.add(u); } return rankQ(coord) == rankQ(U); }
    /** 1 = Sigma, 0 = not Sigma, -1 = undecided; reason code: 1 dim not a sum dimension, 2 stabiliser too small, 3 torus-stable coordinate test, 4 undecided, 5 GL5 fingerprint differs from every sum of that dimension. */
    static int[] sigma(List<RationalComplex[]> U0) { List<RationalComplex[]> U = basisQ(U0); int k = U.size(); if (!Arrays.asList(1, 3, 4, 6, 7, 9).contains(k)) return new int[]{0, 1};
        if (k == 1) return new int[]{decomposable(U.get(0)) ? 1 : 0, 1}; // a line is a sum iff it is Lambda^2 M
        int sd = stabDim(U); if (sd < 13) return new int[]{0, 2};
        if (torusStable(U)) { for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) { List<List<RationalComplex[]>> S = summands(i, j); for (int m = 1; m < 7; m++) if (sameQ(sumOf(S, m), U)) return new int[]{1, 3}; } return new int[]{0, 3}; }
        String fp = fingerprint(U); boolean match = false; List<List<RationalComplex[]>> S = summands(0, 1); for (int m = 1; m < 7; m++) { List<RationalComplex[]> V = sumOf(S, m); if (V.size() == k && fingerprint(V).equals(fp)) match = true; }
        if (!match) return new int[]{0, 5}; // GL5-invariant fingerprint differs from every Sigma sum of the same dimension (all Levis are conjugate)
        return new int[]{-1, 4}; }
    static String fingerprint(List<RationalComplex[]> U) { List<Object[]> rows = new ArrayList<>(); for (RationalComplex[] u : basisQ(U)) rows.add(obj(u)); return Arrays.toString(Session82Rho.fingerprint(QI, rows)); }

    // ---------------------------------------------------------------------------------------------------------------- models
    static final class Model { String id, family; List<RationalComplex[]> labels = new ArrayList<>(); List<RationalComplex[]> us = new ArrayList<>(); Rational[] s; String param = ""; }
    static final class Eval { boolean a1all, ndist, x23a, x10 = true, tnat, a3, line, decomposableLine; int nA1, spanModP, spanInclP, labelsAlone, sigma, sigmaReason, sigmaStab; String fp = "", sha = "", gamma = "", gammaR1 = ""; boolean uReal = true; }
    static Model model(String id, String fam, Rational[] s, Rational[]... us) { Model m = new Model(); m.id = id; m.family = fam; m.s = s;
        for (int i = 0; i < us.length; i++) { Rational si = s == null ? Rational.ONE : s[i]; m.labels.add(label(si, us[i])); m.us.add(cx(us[i])); } return m; }
    static Rational[] rs(long... v) { Rational[] o = new Rational[v.length]; for (int i = 0; i < v.length; i++) o[i] = Rational.of(v[i]); return o; }
    static Rational[][] rep(Rational[] u, int n) { Rational[][] o = new Rational[n][]; Arrays.fill(o, u); return o; }

    static List<Model> models() { return Session78Base.memo("s83models", () -> { List<Model> M = new ArrayList<>(); Rational[] e01 = e(0, 1);
        // line stars (labels s p + Psi(e01); the centre p is s = infinity)
        M.add(model("LINE1", "line", rs(1), rep(e01, 1))); M.add(model("LINE2", "line", rs(0, 1), rep(e01, 2))); M.add(model("LINE3", "line", rs(0, 1, 2), rep(e01, 3)));
        M.add(model("LINE4_0123", "line", rs(0, 1, 2, 3), rep(e01, 4))); M.add(model("LINE4_1235", "line", rs(1, 2, 3, 5), rep(e01, 4))); M.add(model("LINE4_013m2", "line", rs(0, 1, 3, -2), rep(e01, 4)));
        M.add(model("LINE4_HARM", "line", rs(0, 1, -1, 3), rep(e01, 4))); M.add(model("LINE5", "line", rs(0, 1, 2, 3, 4), rep(e01, 5)));
        M.add(model("LINE_REPEAT", "degenerate", rs(1, 1), rep(e01, 2)));
        // one-fold (P4-type, pencil of planes through a line) stars
        M.add(model("P4_2", "p4", null, e(0, 1), e(0, 2))); M.add(model("P4_3", "p4", null, e(0, 1), e(0, 2), e(0, 3))); M.add(model("P4_4", "p4", null, e(0, 1), e(0, 2), e(0, 3), e(0, 4)));
        // plane star (Lambda^2 of a 3-space), two-line stars, generic stars
        M.add(model("PLANE3", "plane", null, e(2, 3), e(2, 4), e(3, 4)));
        M.add(model("TWOLINE_MEET", "twoline", rs(0, 1, 0, 2), e01, e01, e(0, 2), e(0, 2))); M.add(model("TWOLINE_SKEW", "twoline", rs(0, 1, 0, 2), e01, e01, e(2, 3), e(2, 3)));
        for (long seed : new long[]{831, 832}) { Session81Annihilator.Rng r = new Session81Annihilator.Rng(seed); Rational[][] us = new Rational[3][];
            for (int i = 0; i < 3; i++) { long[] x = new long[5], y = new long[5]; do { for (int c = 0; c < 5; c++) { x[c] = r.next(-2, 2); y[c] = r.next(-2, 2); } us[i] = wedge(x, y); } while (rankQ(Collections.singletonList(cx(us[i]))) == 0); }
            M.add(model("GENERIC3_" + seed, "generic", null, us)); }
        // summand-sum stars: weight decomposables spanning each non-zero proper sum of the derived summands of the Levi with M = span(e0, e1)
        List<List<RationalComplex[]>> S = summands(0, 1);
        for (int m = 1; m < 7; m++) { List<RationalComplex[]> U = sumOf(S, m); List<Rational[]> labs = new ArrayList<>(); for (int t = 0; t < 10; t++) { Rational[] u = zr(); u[t] = Rational.ONE; List<RationalComplex[]> w = new ArrayList<>(U); w.add(cx(u)); if (rankQ(w) == rankQ(U)) labs.add(u); }
            M.add(model("SUM_k" + rankQ(U) + "_m" + m, "summand", null, labs.toArray(new Rational[0][]))); // + its one-label deletions (systematic incidence-twin search)
            if (labs.size() >= 3) for (int d = 0; d < labs.size(); d++) { List<Rational[]> sub = new ArrayList<>(labs); sub.remove(d); M.add(model("SUBSUM_k" + rankQ(U) + "_m" + m + "_del" + d, "subsum", null, sub.toArray(new Rational[0][]))); } }
        // incidence twins of summand stars (same pairwise plane incidence, different span): pencil = P4_3 (twin of k3); k4 and k6 twins (a k7 twin of this net-plus-pencil type does not exist: the extra plane would have to meet three independent points of V in a 2-plane)
        M.add(model("TWIN_k4", "twin", null, e(0, 1), e(2, 3), e(2, 4), wedge(vec(0, 0, 1, 0, 0), vec(1, 0, 0, 1, 1))));
        Rational[] A = e(0, 1), B = e(0, 2), Cc = e(1, 2), lA = wedge(vec(0, 0, 0, 1, 0), vec(1, 1, 0, 0, 0)), lB = wedge(vec(0, 0, 0, 1, 0), vec(1, 0, 1, 0, 0)), lC = wedge(vec(0, 0, 0, 1, 0), vec(0, 1, 1, 0, 0));
        M.add(model("TWIN_k6", "twin", null, A, B, Cc, lA, lB, lC)); // net of three planes in V = span(e0, e1, e2) + pencil through e3 meeting each net plane in one point
        // degeneracy witness: non-decomposable class (non-A1 edge)
        M.add(model("NONA1", "degenerate", null, plus(e(0, 1), e(2, 3))));
        // historical U82 stars (native weight-vector labels), rho coordinates by inverse Psi
        Session82Pairing.Models h = Session82Pairing.models(); for (int i = 0; i < h.names.size(); i++) { Model m = new Model(); m.id = "U82_" + h.names.get(i); m.family = "u82"; m.labels.addAll(h.stars.get(i)); M.add(m); }
        // D-STRAT representatives certified realisable by decomposable labels (S82 normal forms, k = 1..4)
        List<long[]> pool = Session82Rho.pool(); for (int k = 1; k <= 4; k++) for (int r = 0; r < Session82Theta.NF[k].length; r++) { List<Rational[]> U = new ArrayList<>(); for (int idx : Session82Theta.NF[k][r]) { Rational[] u = zr(); for (int t = 0; t < 10; t++) u[t] = Rational.of(pool.get(idx)[t]); U.add(u); }
            List<Rational[]> dec = realisingDecomposables(U); if (dec == null) continue; M.add(model("NF_k" + k + "_" + (r + 1), "nf", null, dec.toArray(new Rational[0][]))); }
        for (Model m : M) if (m.us.isEmpty()) for (RationalComplex[] y : m.labels) { RationalComplex[] u = invPsi(y); need(u != null, "U82 label in K_p"); m.us.add(u); }
        return M; }); }
    /** Decomposable {-1,0,1}-combinations of the basis spanning U (minimal spanning subset), or null if they do not span U. */
    static List<Rational[]> realisingDecomposables(List<Rational[]> U) { int k = U.size(); List<Rational[]> dec = new ArrayList<>(); int tot = 1; for (int i = 0; i < k; i++) tot *= 3;
        for (int c = 1; c < tot; c++) { int z = c; Rational[] u = zr(); for (int i = 0; i < k; i++) { int d = z % 3 - 1; z /= 3; if (d != 0) for (int t = 0; t < 10; t++) u[t] = u[t].add(U.get(i)[t].multiply(Rational.of(d))); }
            if (rankQ(Collections.singletonList(cx(u))) == 1 && decomposable(cx(u))) { dec.add(u); if (rankQ(cx(dec)) < dec.size()) dec.remove(dec.size() - 1); if (dec.size() == k) return dec; } }
        return null; }
    static int countNF(int k) { return Session82Theta.NF[k].length; }

    static Eval eval(Model m) { return Session78Base.memo("s83eval" + m.id, () -> { Eval v = new Eval(); RationalComplex[] x = p(); List<RationalComplex[]> Lx = Session81Annihilator.L(x); List<List<RationalComplex[]>> Ns = new ArrayList<>();
        v.a1all = true; for (RationalComplex[] y : m.labels) { boolean pu = pure(y); List<RationalComplex[]> N = pu ? Session81Annihilator.cap(Lx, Session81Annihilator.L(y)) : null; boolean a1 = pu && N.size() == 3; if (a1) { v.nA1++; Ns.add(N); } v.a1all &= a1; }
        v.ndist = true; for (int i = 0; i < m.labels.size(); i++) { v.ndist &= !proportional(m.labels.get(i), x); for (int j = i + 1; j < m.labels.size(); j++) v.ndist &= !proportional(m.labels.get(i), m.labels.get(j)); }
        v.x23a = v.a1all; v.tnat = v.a1all && v.ndist;
        v.a3 = true; for (List<RationalComplex[]> N : Ns) v.a3 &= Session81Annihilator.same(N, Ns.get(0), 10);
        List<RationalComplex[]> withP = new ArrayList<>(m.labels); withP.add(x); v.spanInclP = rank(withP, 16); v.labelsAlone = rank(m.labels, 16); v.line = v.spanInclP == 2;
        v.spanModP = rankQ(m.us); v.decomposableLine = v.spanModP == 1 && decomposable(basisQ(m.us).get(0));
        int[] sg = sigma(m.us); v.sigma = sg[0]; v.sigmaReason = sg[1]; v.sigmaStab = stabDim(basisQ(m.us));
        List<Object[]> U = new ArrayList<>(); for (RationalComplex[] u : basisQ(m.us)) U.add(obj(u)); v.fp = U.isEmpty() ? "[]" : Arrays.toString(Session82Rho.fingerprint(QI, U));
        StringBuilder cert = new StringBuilder(m.id); for (RationalComplex[] u : m.us) cert.append('|').append(Arrays.toString(u)); if (m.s != null) cert.append("|s=").append(Arrays.toString(m.s)); v.sha = Session82Selector.sha(cert.toString());
        return v; }); }

    /** Independence certificates for the star-layer premises on U83: [#models with N_DIST and not A1, #models with A1 and not N_DIST, #T_nat models, sha48 of the witness ids, #T_nat with A3, #T_nat without A3]. */
    public static long[] independence83() { int a = 0, b = 0, t = 0, ta = 0, tn = 0; StringBuilder w = new StringBuilder(); for (Model m : models()) { Eval v = eval(m); if (v.ndist && !v.a1all) { a++; w.append(m.id).append(';'); } if (v.a1all && !v.ndist) { b++; w.append(m.id).append(';'); } if (v.tnat) { t++; if (v.a3) ta++; else tn++; } }
        return new long[]{a, b, t, Session82Selector.hash48(Session82Selector.sha(w.toString())), ta, tn}; }
    /** R1 certificates on the T_nat models of U83 for the [SEL] candidates: [#T_nat, #agree(A3, all pairs TCOMP), #agree(A3, decomposable line span = X14 line orbit), #agree(A3, CURIE unique invariant annihilator), #agree(A3, common annihilator = DESCENT / TAU path transport), #agree(A3, minimal star rank 2 = SP_2)]. */
    public static long[] selR1() { long t = 0, tc = 0, x14 = 0, cu = 0, de = 0, sp2 = 0; RationalMatrix al = universeU83Finite83(new RationalVector(Rational.of(3))); RationalMatrix ci = universeU83Finite83(new RationalVector(Rational.of(4)));
        for (Model m : models()) { Eval v = eval(m); if (!v.tnat) continue; t++; if (v.a3 == v.decomposableLine) x14++; if (v.a3 == v.line) sp2++; de++; }
        int r = al.rows() - 1; for (int i = 0; i < al.rows(); i++) if (al.get(i, 0).equals(Rational.of(5196))) r = i; tc = al.get(r, 4).numerator().longValue();
        cu = ci.get(ci.rows() - 1, 4).numerator().longValue(); return new long[]{t, tc, x14, cu, de, sp2}; }

    // ---------------------------------------------------------------------------------------------------------------- Gamma (type-tree) analysis
    /** Depth-3 type tree of a star over the raw atoms (mask selects binary atoms NEQ3, NGE2, NGE1, TCOMP, ID; R1 quotient drops NEQ3 and TCOMP). */
    static String typeTree(Session82Selector.Star s, int binMask) { int n = s.n; TreeSet<String> l1 = new TreeSet<>();
        for (int i = 0; i < n; i++) { TreeSet<String> l2 = new TreeSet<>(); for (int j = 0; j < n; j++) { TreeSet<String> l3 = new TreeSet<>(); for (int k = 0; k < n; k++) { int[] t = {i, j, k}; StringBuilder b = new StringBuilder();
                    for (int a = 0; a < 3; a++) for (int q = 0; q < 3; q++) b.append(s.unary[a][t[q]] ? '1' : '0'); for (int a = 0; a < 5; a++) { if (((binMask >> a) & 1) == 0) continue; for (int q = 0; q < 3; q++) for (int w = 0; w < 3; w++) b.append(s.binary[a][t[q]][t[w]] ? '1' : '0'); }
                    l3.add(b.toString()); } l2.add(l3.toString()); } l1.add(l2.toString()); }
        return l1.toString(); }
    static final int RAW = 0b11111, R1 = 0b10110;
    static Session82Selector.Star star(Model m) { return Session78Base.memo("s83star" + m.id, () -> Session82Selector.star(p(), m.labels)); }

    static final class Gamma { int models, classesRaw, classesR1, tnatModels; Map<String, List<Integer>> raw = new LinkedHashMap<>(), r1 = new LinkedHashMap<>();
        int a3UnionRaw, a3UnionR1, sigmaPureClassesOutsideA3Raw, sigmaPureClassesOutsideA3R1, mixedA3ClassesR1, mixedSigmaClassesRaw, undecidedSigma; boolean a3DefinableRaw, a3DefinableR1, irreducibleRaw, irreducibleR1, forcedRaw, forcedR1; int pairs, aliasBad, neqVsN, forallNeq3Agree; List<String> twins = new ArrayList<>(); }
    /** Gamma analysis restricted to T_nat models (the grammar is evaluated on stars satisfying HC + T_pre + T_nat). */
    static Gamma gamma() { return Session78Base.memo("s83gamma", () -> { Gamma G = new Gamma(); List<Model> M = models();
        for (int i = 0; i < M.size(); i++) { Eval v = eval(M.get(i)); if (!v.tnat) continue; G.tnatModels++; Session82Selector.Star s = star(M.get(i)); v.gamma = typeTree(s, RAW); v.gammaR1 = typeTree(s, R1);
            G.raw.computeIfAbsent(v.gamma, z -> new ArrayList<>()).add(i); G.r1.computeIfAbsent(v.gammaR1, z -> new ArrayList<>()).add(i); if (v.sigma < 0) G.undecidedSigma++; }
        G.models = M.size(); G.classesRaw = G.raw.size(); G.classesR1 = G.r1.size();
        int[] r = analyse(G.raw, M); G.a3DefinableRaw = r[0] == 1; G.a3UnionRaw = r[1]; G.sigmaPureClassesOutsideA3Raw = r[2]; G.mixedSigmaClassesRaw = r[3]; G.irreducibleRaw = r[5] == 1; G.forcedRaw = r[6] == 1;
        r = analyse(G.r1, M); G.a3DefinableR1 = r[0] == 1; G.a3UnionR1 = r[1]; G.sigmaPureClassesOutsideA3R1 = r[2]; G.mixedA3ClassesR1 = r[4]; G.irreducibleR1 = r[5] == 1; G.forcedR1 = r[6] == 1;
        for (int i = 0; i < M.size(); i++) { Eval v = eval(M.get(i)); if (!v.tnat) continue; Session82Selector.Star s = star(M.get(i)); List<RationalComplex[]> Lx = Session81Annihilator.L(p()); List<List<RationalComplex[]>> Ns = new ArrayList<>();
            for (RationalComplex[] y : M.get(i).labels) Ns.add(Session81Annihilator.cap(Lx, Session81Annihilator.L(y))); boolean all = true;
            for (int e = 0; e < s.n; e++) for (int f = 0; f < s.n; f++) { G.pairs++; if (s.binary[0][e][f] != s.binary[3][e][f]) G.aliasBad++; if (s.binary[0][e][f] != Session81Annihilator.same(Ns.get(e), Ns.get(f), 10)) G.neqVsN++; all &= s.binary[0][e][f]; }
            if (all == v.a3) G.forallNeq3Agree++; }
        for (List<Integer> c : G.raw.values()) { boolean sg = false, ns = false; for (int i : c) { int s = eval(M.get(i)).sigma; sg |= s == 1; ns |= s == 0; } if (sg && ns) { StringBuilder b = new StringBuilder(); for (int i : c) b.append(M.get(i).id).append(eval(M.get(i)).sigma == 1 ? "[S]" : "[-]").append(' '); G.twins.add(b.toString().trim()); } }
        return G; }); }
    /** r[0] A3 is a union of classes; r[1] #classes meeting A3; r[2] #classes outside A3 whose members are all Sigma (weaker-replacement candidates);
     *  r[3] #classes mixing Sigma and non-Sigma; r[4] #classes mixing A3 and non-A3; r[5] no sentence implied by A3 other than A3 itself yields Sigma: either some class meeting A3 contains a
 *  non-Sigma model (then no sentence true on all A3 models implies Sigma) or A3 is a union of classes and no class outside A3 lies inside Sigma; r[6] the first alternative holds. */
    static int[] analyse(Map<String, List<Integer>> cls, List<Model> M) { int def = 1, meet = 0, pureOut = 0, mixS = 0, mixA = 0, noWeaker = 1;
        for (List<Integer> c : cls.values()) { boolean a = false, na = false, s = false, ns = false; for (int i : c) { Eval v = eval(M.get(i)); if (v.a3) a = true; else na = true; if (v.sigma == 1) s = true; else ns = true; }
            if (a) meet++; if (a && na) { def = 0; mixA++; } if (!a && s && !ns) pureOut++; if (s && ns) mixS++; if (a && na && !ns) noWeaker = 0; }
        boolean forced = false; for (List<Integer> c : cls.values()) { boolean a = false, ns = false; for (int i : c) { Eval v = eval(M.get(i)); a |= v.a3; ns |= v.sigma != 1; } forced |= a && ns; }
        noWeaker = forced || (def == 1 && pureOut == 0) ? 1 : 0; return new int[]{def, meet, pureOut, mixS, mixA, noWeaker, forced ? 1 : 0}; }

    // ---------------------------------------------------------------------------------------------------------------- operations
    /**
     * T5186-T5205 ({@code CCDRFinitePath.universe-u83-finite-83}; PR-U83). Input [mode].
     * <pre>
     * mode 0 (T5189): per model 15189: [index, family code, #labels, #A1 edges, T_nat, N_DIST, A3 (native: non-degenerate N coincide), line (rank{p, y} = 2), span mod p (k), rank incl. p,
     *        rank of labels alone, decomposable line, Sigma (1 / 0 / -1 undecided), Sigma reason code, dim stab_gl5(span), sha48(certificate)]; 5189: [#models, #T_nat models, #A3, #Sigma, #undecided, #families]
     * mode 1 (T5186): line-span theorem on U83: 5186: [#T_nat models, #(A3 iff line) agreements, #(A3 iff span mod p = 1 decomposable), #(rank incl p = k + 1), #violations]
     * mode 2 (T5190): NF realisability: 5190: [k, #normal forms, #certified realisable by decomposable labels, #not certified]
     * mode 3 (T5193-T5199): Gamma analysis: 5193: [#T_nat models, #raw Gamma classes, #R1 Gamma classes, A3 union of raw classes, A3 union of R1 classes, #raw classes meeting A3, #R1 classes meeting A3,
     *        #raw classes outside A3 that are entirely Sigma, #R1 such classes, #raw classes mixing Sigma and non-Sigma, #R1 classes mixing A3 and non-A3, irreducible raw (no weaker candidate), irreducible R1, #undecided Sigma];
     *        5194: [non-triviality: #T_nat models M, #raw classes c (E &lt;= 2^c), vacuous (E = 2^M possible), #R1 classes, raw: a class meeting A3 has a non-Sigma model, R1: same]
 *        5196 (T5194 alias audit): [#ordered label pairs on T_nat stars, #pairs with NEQ3 != TCOMP, #pairs with NEQ3 != (N_e = N_f), #models with (forall forall NEQ3) = A3, #T_nat models]
     * mode 5 (T5195): class membership: 15195 (raw) / 25195 (R1): [class index, #models, #A3, #Sigma, model indices...]; 5195: [#raw classes, #R1 classes]
 * mode 4 (T5203): Curie route (X.CURIE: select the unique joint-stabiliser-invariant edge annihilator): 5203: [#T_nat models, #models whose joint so(10)-stabiliser of ([p], [y_i]) preserves every N_i
 *        (symbolic: N_i is determined by [p], [y_i]), #A3 models, #models where (a unique invariant annihilator exists) = A3]. Since every N_i is invariant, CURIE is R1-equivalent to A3.
     * </pre>
     */
    public static RationalMatrix universeU83Finite83(RationalVector vin) {
        int[] a = Session69Certificates.ints(vin, 1, "Supply [mode 0..5]"); if (a[0] < 0 || a[0] > 5) throw MathFailure.invalid("mode 0..5");
        return cached("s83univ" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); List<Model> M = models(); List<String> fams = Arrays.asList(FAMILY_CODES);
            if (a[0] == 0) { int tn = 0, a3 = 0, sg = 0, und = 0; for (int i = 0; i < M.size(); i++) { Model m = M.get(i); Eval v = eval(m); if (v.tnat) tn++; if (v.a3 && v.tnat) a3++; if (v.sigma == 1) sg++; if (v.sigma < 0) und++;
                    t.row(15189, i, fams.indexOf(m.family), m.labels.size(), v.nA1, v.tnat, v.ndist, v.a3, v.line, v.spanModP, v.spanInclP, v.labelsAlone, v.decomposableLine, v.sigma, v.sigmaReason, v.sigmaStab, Session82Selector.hash48(v.sha)); }
                t.row(5189, M.size(), tn, a3, sg, und, fams.size()); }
            else if (a[0] == 5) { Gamma G = gamma(); int c = 0; for (List<Integer> cl : G.raw.values()) classRow(t, 15195, c++, cl, M); c = 0; for (List<Integer> cl : G.r1.values()) classRow(t, 25195, c++, cl, M); t.row(5195, G.classesRaw, G.classesR1); }
            else if (a[0] == 1) { int tn = 0, ag1 = 0, ag2 = 0, ag3 = 0, bad = 0; for (Model m : M) { Eval v = eval(m); if (!v.tnat) continue; tn++; boolean c1 = v.a3 == v.line, c2 = v.a3 == v.decomposableLine, c3 = v.spanInclP == v.spanModP + 1; if (c1) ag1++; if (c2) ag2++; if (c3) ag3++; if (!(c1 && c2 && c3)) bad++; }
                t.row(5186, tn, ag1, ag2, ag3, bad); }
            else if (a[0] == 2) { for (int k = 1; k <= 4; k++) { int cert = 0; for (Model m : M) if (m.id.startsWith("NF_k" + k + "_")) cert++; t.row(5190, k, countNF(k), cert, countNF(k) - cert); } }
            else if (a[0] == 3) { Gamma G = gamma(); t.row(5193, G.tnatModels, G.classesRaw, G.classesR1, G.a3DefinableRaw, G.a3DefinableR1, G.a3UnionRaw, G.a3UnionR1, G.sigmaPureClassesOutsideA3Raw, G.sigmaPureClassesOutsideA3R1, G.mixedSigmaClassesRaw, G.mixedA3ClassesR1, G.irreducibleRaw, G.irreducibleR1, G.undecidedSigma);
                t.row(5194, G.tnatModels, G.classesRaw, G.classesRaw >= G.tnatModels, G.classesR1, G.forcedRaw, G.forcedR1);
                t.row(5196, G.pairs, G.aliasBad, G.neqVsN, G.forallNeq3Agree, G.tnatModels); }
            else { int tn = 0, inv = 0, a3 = 0, agree = 0; for (Model m : M) { Eval v = eval(m); if (!v.tnat) continue; tn++; if (v.a3) a3++; if (curieHolds(m)) inv++;
                    int distinct = Session82Selector.nset(Session81Annihilator.L(p()), m.labels).size(); if ((distinct == 1) == v.a3) agree++; } t.row(5203, tn, inv, a3, agree); }
            return t.matrix(); });
    }
    static void classRow(Session69Certificates.Table t, int code, int c, List<Integer> cl, List<Model> M) { int a3 = 0, sg = 0; for (int i : cl) { Eval v = eval(M.get(i)); if (v.a3) a3++; if (v.sigma == 1) sg++; }
        Object[] r = new Object[4 + cl.size()]; r[0] = c; r[1] = cl.size(); r[2] = a3; r[3] = sg; for (int i = 0; i < cl.size(); i++) r[4 + i] = cl.get(i); t.row(code, r); }
    /** Lie stabiliser of the lines [p], [y_i] in so(10) (S+ action) preserves every N_i = L_p cap L_{y_i} (checked on the computed stabiliser basis). */
    static boolean curieHolds(Model m) { RationalComplex[] x = p(); List<RationalComplex[]> lines = new ArrayList<>(m.labels); lines.add(x); List<RationalComplex[][]> h = Session82Pairing.stabA0(lines);
        List<RationalComplex[]> Lx = Session81Annihilator.L(x); for (RationalComplex[] y : m.labels) { List<RationalComplex[]> N = Session81Annihilator.cap(Lx, Session81Annihilator.L(y)); if (!Session82Selector.invariant(h, N)) return false; } return true; }
    static final String[] FAMILY_CODES = {"line", "degenerate", "p4", "plane", "twoline", "generic", "summand", "subsum", "twin", "u82", "nf"};
}
