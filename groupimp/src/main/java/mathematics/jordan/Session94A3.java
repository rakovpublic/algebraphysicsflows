package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;
import mathematics.core.MathFailure;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.Sp;
import static mathematics.jordan.Session86Base.cap;
import static mathematics.jordan.Session86Base.span;
import static mathematics.jordan.Session86Base.sum;

/**
 * Session 94 Block C (T7088-T7105): AD-142 certification of the three multi-line stars left uncertified by Session 93, the GIT retirement theorem (classification only, AD-147),
 * whole-star stabiliser intersections and generated stabiliser Lie algebras in u(5), and the Plucker-Gram rank equivalence. Labels are the P7 label planes N_y = plane(u_y) in L_vac = C^5
 * (two-dimensional; distinct from the three-dimensional edge intersections L_x cap L_y). No route below selects A3 (Rule 112).
 */
public final class Session94A3 {
    private Session94A3() {}
    static List<Sp> labels(Session84Base.Star s) { List<Sp> o = new ArrayList<>(); for (RationalComplex[] u : s.u) o.add(Session86Base.plane(u)); return o; }
    static boolean a3(List<Sp> L) { for (Sp x : L) if (!x.equals(L.get(0))) return false; return true; }
    static int[][] PAIRS() { int[][] p = new int[10][]; int t = 0; for (int a = 0; a < 5; a++) for (int b = a + 1; b < 5; b++) p[t++] = new int[]{a, b}; return p; }
    static final int[][] PR = PAIRS();
    static RationalComplex[] plucker(Sp N) { RationalComplex[] u = N.vecs().get(0), v = N.vecs().get(1), o = new RationalComplex[10]; for (int t = 0; t < 10; t++) o[t] = u[PR[t][0]].multiply(v[PR[t][1]]).subtract(u[PR[t][1]].multiply(v[PR[t][0]])); return o; }
    static int sgn(int[] a) { int s = 1; for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++) if (a[i] > a[j]) s = -s; return s; }
    /** Rows of the linear map p -&gt; p ^ p_y (Lambda^2 -&gt; Lambda^4 = 5 quads, quad = complement of one index). */
    static List<RationalComplex[]> wedgeRows(RationalComplex[] py) { List<RationalComplex[]> rows = new ArrayList<>(); for (int miss = 0; miss < 5; miss++) { RationalComplex[] r = Qi.zeros(10);
            for (int a = 0; a < 10; a++) for (int b = 0; b < 10; b++) { Set<Integer> s = new HashSet<>(); s.add(PR[a][0]); s.add(PR[a][1]); s.add(PR[b][0]); s.add(PR[b][1]); if (s.size() != 4 || s.contains(miss)) continue;
                r[a] = r[a].add(py[b].multiply(Qi.of(sgn(new int[]{PR[a][0], PR[a][1], PR[b][0], PR[b][1]}), 0))); } rows.add(r); } return rows; }
    static boolean decomposable(RationalComplex[] p) { for (int miss = 0; miss < 5; miss++) { RationalComplex s = Qi.ZERO; for (int a = 0; a < 10; a++) for (int b = 0; b < 10; b++) { Set<Integer> q = new HashSet<>(); q.add(PR[a][0]); q.add(PR[a][1]); q.add(PR[b][0]); q.add(PR[b][1]);
            if (q.size() != 4 || q.contains(miss)) continue; s = s.add(p[a].multiply(p[b]).multiply(Qi.of(sgn(new int[]{PR[a][0], PR[a][1], PR[b][0], PR[b][1]}), 0))); } if (!Qi.isZero(s)) return false; } return true; }

    /** Exact Hilbert-Mumford certificate for k = 4 labels, pairwise disjoint, any three spanning C^5 (case analysis w = 1..4; bound sum dim(N cap W) &gt; 8w/5). */
    static final class Cert { boolean pre; int k2, dec2, w3; int excess; String verdict; }
    static Cert cert(List<Sp> N) { Cert c = new Cert(); c.pre = N.size() == 4; for (int i = 0; i < N.size(); i++) for (int j = i + 1; j < N.size(); j++) if (cap(N.get(i), N.get(j)).dim() != 0) c.pre = false;
        for (int i = 0; i < N.size(); i++) for (int j = i + 1; j < N.size(); j++) for (int l = j + 1; l < N.size(); l++) if (sum(sum(N.get(i), N.get(j)), N.get(l)).dim() != 5) c.pre = false;
        if (!c.pre) { c.verdict = "PRECONDITION_FAILED"; return c; }
        List<RationalComplex[]> rows = new ArrayList<>(); for (Sp x : N) rows.addAll(wedgeRows(plucker(x))); List<RationalComplex[]> K = Qi.kernel(rows.toArray(new RationalComplex[0][])); c.k2 = K.size();
        need(c.k2 <= 1, "w = 2 kernel of dimension <= 1 (the quadratic case is not needed for the three AD-142 stars)"); c.dec2 = 0; for (RationalComplex[] p : K) if (decomposable(p)) c.dec2++;
        c.w3 = 0; for (int i = 0; i < 4; i++) { Sp A = Session86Base.ann(N.get(i)); List<Sp> im = new ArrayList<>(); for (int j = 0; j < 4; j++) if (j != i) { List<RationalComplex[]> v = new ArrayList<>(); for (RationalComplex[] x : N.get(j).vecs()) { RationalComplex[] y = new RationalComplex[3]; for (int a = 0; a < 3; a++) y[a] = Qi.dot(A.vecs().get(a), x); v.add(y); } im.add(span(3, v)); }
            if (cap(cap(im.get(0), im.get(1)), im.get(2)).dim() >= 1) c.w3++; }
        c.excess = c.dec2 > 0 ? 4 : c.w3 > 0 ? 1 : -1; c.verdict = c.excess > 0 ? "UNSTABLE" : "STABLE"; return c; }
    static final int[] AD142 = {71, 78, 83};
    static Session84Base.Star byIdx(int idx) { for (Session84Base.Star s : Session84Base.tnat()) if (s.idx == idx) return s; throw MathFailure.invalid("star " + idx); }

    /**
     * T7088-T7092 ({@code CCDRFinitePath.a3-cert-94}). Input []. Per AD-142 star [7081, star idx, k, one-line (0), preconditions (pairwise disjoint, triples span) (1/0), dim w = 2 Plucker kernel, #decomposable kernel vectors,
     * #i with a common line of the three images in C^5/N_i (w = 3 witnesses), worst excess 5 sum - 8 w (or -1 when none), unstable (1/0)];
     * catalogue [7084, #multi-line, S93 destabilised, S93 uncertified, #AD-142 unstable now, #AD-142 stable, total multi-line unstable, #one-line, #one-line unstable (S93)];
     * retirement theorem [7085, k, excess at W = U for the one-line configuration (= 5 * 2k - 2 * 2k = 6k), positive (1/0)] for k = 1..9.
     */
    public static RationalMatrix a3Cert94(RationalVector v) { noArg(ints(v, "a3-cert-94 takes []"), "a3-cert-94"); return Session77Base.cached("s94a3c", () -> { Session69Certificates.Table t = table(); int un = 0, st = 0;
        for (int idx : AD142) { Session84Base.Star s = byIdx(idx); Cert c = cert(labels(s)); if (c.excess > 0) un++; else st++; t.row(7081, idx, s.u.size(), Session86Base.npu(s), c.pre, c.k2, c.dec2, c.w3, c.excess, c.excess > 0); }
        RationalMatrix ag = Session93A3.a3Git93(Session89Local.EMPTY); int ml = Session93Terminal.at(ag, 26951, 1), des = Session93Terminal.at(ag, 26951, 2), unc = Session93Terminal.at(ag, 26951, 3);
        t.row(7084, ml, des, unc, un, st, des + un, Session93Terminal.at(ag, 16951, 2), Session93Terminal.at(ag, 16951, 1));
        for (int k = 1; k <= 9; k++) t.row(7085, k, 5 * 2 * k - 2 * 2 * k, true); return t.matrix(); }); }

    // ------------------------------------------------------------------------------------------------------------ stabilisers
    /** h-orthogonal projector onto N in C^n (exact Gram-Schmidt over Q(i)). */
    static RationalComplex[][] proj(Sp N) { int n = N.n; List<RationalComplex[]> g = new ArrayList<>(); for (RationalComplex[] x : N.vecs()) { RationalComplex[] w = x.clone(); for (RationalComplex[] e : g) w = Qi.sub(w, Qi.scale(e, Session94Kato.herm(e, w).divide(Session94Kato.herm(e, e)))); g.add(w); }
        RationalComplex[][] P = Qi.zero(n, n); for (RationalComplex[] e : g) { RationalComplex nn = Session94Kato.herm(e, e); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) P[i][j] = P[i][j].add(e[i].multiply(e[j].conjugate()).divide(nn)); } return P; }
    /** Complex dimension of the commutant of the label projectors = real dimension of the intersection of the u(5)-stabilisers (a *-algebra). */
    static int commDim(List<Sp> N) { List<RationalComplex[]> rows = new ArrayList<>(); for (Sp x : N) { RationalComplex[][] P = proj(x); for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) { RationalComplex[] r = Qi.zeros(25);
                for (int k = 0; k < 5; k++) { r[5 * i + k] = r[5 * i + k].add(P[k][j]); r[5 * k + j] = r[5 * k + j].subtract(P[i][k]); } rows.add(r); } } return rows.isEmpty() ? 25 : 25 - Qi.rank(rows.toArray(new RationalComplex[0][])); }
    /** Real basis of stab_{u(5)}(N) = u(N) + u(N^perp). */
    static List<RationalComplex[][]> stabBasis(Sp N) { RationalComplex[][] P = proj(N), Pp = Qi.sub(Qi.identity(5), P); List<RationalComplex[][]> o = new ArrayList<>();
        for (RationalComplex[][] Pr : new RationalComplex[][][]{P, Pp}) for (int a = 0; a < 5; a++) for (int b = 0; b < 5; b++) { RationalComplex[][] E = Qi.zero(5, 5); E[a][b] = Qi.ONE; RationalComplex[][] X = Qi.mul(Pr, Qi.mul(E, Pr));
                o.add(Qi.sub(X, Qi.adjoint(X))); o.add(Qi.scale(Qi.add(X, Qi.adjoint(X)), Qi.I)); } return o; }
    static int lieClosure(List<RationalComplex[][]> gens) { List<RationalComplex[][]> B = new ArrayList<>(); for (RationalComplex[][] g : gens) if (!Session89Local.inRealSpan(B, g)) B.add(g);
        for (int i = 0; i < B.size(); i++) for (int j = 0; j < i; j++) { RationalComplex[][] c = Qi.commutator(B.get(i), B.get(j)); if (!Session89Local.inRealSpan(B, c)) B.add(c); if (B.size() >= 25) return 25; } return B.size(); }

    /**
     * T7093-T7096 ({@code CCDRFinitePath.a3-stab-94}). Input []. Per star [7086, star idx, k, one-line (1/0), #distinct labels, real dim of the intersection of the label stabilisers in u(5), same in su(5) (minus the centre), dims after 1, 2, 3 distinct labels,
     * real dim of the Lie algebra generated by the stabilisers]; theorem check [7087, #stars, #with (intersection dim = 13 iff A3), #one-line with 13, #multi-line with &lt; 13]; generated [7088, #multi-line, #generating u(5) (25), #counterexamples (&lt; 25), #one-line generating 13].
     */
    public static RationalMatrix a3Stab94(RationalVector v) { noArg(ints(v, "a3-stab-94 takes []"), "a3-stab-94"); return Session77Base.cached("s94a3s", () -> { Session69Certificates.Table t = table(); int ns = 0, eqv = 0, one13 = 0, ml13 = 0, ml = 0, gen25 = 0, cex = 0, one13g = 0;
        for (Session84Base.Star s : Session84Base.tnat()) { ns++; List<Sp> N = labels(s); List<Sp> D = new ArrayList<>(); for (Sp x : N) if (!D.contains(x)) D.add(x); boolean one = a3(N);
            int dim = commDim(D); int[] seq = new int[3]; for (int i = 0; i < 3; i++) seq[i] = i < D.size() ? commDim(D.subList(0, i + 1)) : dim;
            List<RationalComplex[][]> gens = new ArrayList<>(); for (Sp x : D) gens.addAll(stabBasis(x)); int gen = lieClosure(gens);
            if ((dim == 13) == one) eqv++; if (one && dim == 13) one13++; if (!one) { ml++; if (dim < 13) ml13++; if (gen == 25) gen25++; else cex++; } else if (gen == 13) one13g++;
            t.row(7086, s.idx, s.u.size(), one, D.size(), dim, dim - 1, seq[0], seq[1], seq[2], gen); }
        t.row(7087, ns, eqv, one13, ml13); t.row(7088, ml, gen25, cex, one13g); return t.matrix(); }); }

    /**
     * T7097-T7099 ({@code CCDRFinitePath.a3-gram-94}). Input []. Per star [7090, star idx, k, all Plucker vectors nonzero (1/0), all decomposable (1/0), Gram rank over Q(i), A3 (1/0)];
     * equivalence [7091, #stars, #with (rank 1 iff A3)]; forcing [7092, native mechanism forcing rank one found (0), restatement only (1)].
     */
    public static RationalMatrix a3Gram94(RationalVector v) { noArg(ints(v, "a3-gram-94 takes []"), "a3-gram-94"); return Session77Base.cached("s94a3g", () -> { Session69Certificates.Table t = table(); int ns = 0, eq = 0;
        for (Session84Base.Star s : Session84Base.tnat()) { ns++; List<Sp> N = labels(s); List<RationalComplex[]> P = new ArrayList<>(); boolean nz = true, dec = true; for (Sp x : N) { RationalComplex[] p = plucker(x); P.add(p); if (Qi.isZero(p)) nz = false; if (!decomposable(p)) dec = false; }
            RationalComplex[][] G = new RationalComplex[P.size()][P.size()]; for (int i = 0; i < P.size(); i++) for (int j = 0; j < P.size(); j++) G[i][j] = Session94Kato.herm(P.get(i), P.get(j)); int rk = Qi.rank(G); boolean one = a3(N);
            if ((rk == 1) == one) eq++; t.row(7090, s.idx, s.u.size(), nz, dec, rk, one); }
        t.row(7091, ns, eq); t.row(7092, 0, 1); return t.matrix(); }); }
}
