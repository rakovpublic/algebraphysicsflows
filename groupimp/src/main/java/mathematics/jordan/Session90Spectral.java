package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;

/**
 * Session 90 Workstream C (T6406-T6430): the spectral flag of the covariance operator and the bridge to the geometric A1 datum.
 *
 * <p>Spectral object (T6406): the covariance M of the cell measure, a real symmetric operator on (R^d, standard inner product) (Hermitian on C^d after complexification);
 * the spectral theorem applies (T6407). Compression along a unit eigenvector v: P = I - v v^T / (v^T v), C = P M P on ran P (T6409).
 *
 * <p>Geometric target (T6416): the plane Q = L_x cap N^perp_h subset L_x (complex, dim 2) of an A1 edge x -&gt; y, equivalently the real compact plane Pi = {w - sigma w : w in Q}
 * subset V_R; the edge is L_y = N + sigma Q with N = L_x cap Q^perp_h. Any bridge must send a real flag of R^5 into Q; the only available maps are frames
 * iota: C^5 -&gt; L_x (DF-WITT), so the bridge is E |-&gt; iota(E tensor C).
 */
public final class Session90Spectral {
    private Session90Spectral() {}
    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }

    static Rational[][] proj(Rational[] v) { int n = v.length; Rational vv = Rational.ZERO; for (Rational x : v) vv = vv.add(x.multiply(x)); Rational[][] P = idm(n); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) P[i][j] = P[i][j].subtract(v[i].multiply(v[j]).divide(vv)); return P; }
    static Rational[][] sub(Rational[][] a, Rational[][] b) { Rational[][] o = zeros(a.length, a[0].length); for (int i = 0; i < a.length; i++) for (int j = 0; j < a[0].length; j++) o[i][j] = a[i][j].subtract(b[i][j]); return o; }
    static Rational[] col(Rational[][] O, int j) { Rational[] v = new Rational[O.length]; for (int i = 0; i < O.length; i++) v[i] = O[i][j]; return v; }
    static Rational[] lin(Rational[] a, Rational s, Rational[] b, Rational t) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].multiply(s).add(b[i].multiply(t)); return o; }
    static Rational[] polyFrom(Rational... roots) { Rational[] p = {Rational.ONE}; for (Rational r : roots) p = pmul(p, new Rational[]{r.negate(), Rational.ONE}); return p; }
    static boolean samePoly(Rational[] a, Rational[] b) { return Arrays.equals(trim(a), trim(b)); }
    static Rational[][] diagM(Rational... d) { Rational[][] D = zeros(d.length, d.length); for (int i = 0; i < d.length; i++) D[i][i] = d[i]; return D; }

    static final long[][] CAYLEY = {{1, 2, 3}, {2, -1, 1}, {1, 1, -2}, {3, 1, 2}, {1, -3, 2}};
    static final long[][] SIMPLE = {{1, 2, 3}, {1, 4, 9}, {2, 3, 7}}, TIED = {{1, 1, 4}, {2, 5, 5}};

    /**
     * T6406-T6415 ({@code CCDRFinitePath.spectral-flag-90}). Input []. Rational family M = O D O^T (O Cayley-orthogonal, 5 choices; D simple, 3 choices):
     * [6408, #(O, D, i), #P M = M P (complement of the eigenline invariant), #char poly of P M P = t prod_{j != i}(t - d_j)];
     * iterated [6410, #(O, D, i, j), #char poly of the second compression = t^2 (t - d_k), #ran P2 subset ran P (P P2 = P2)]; sign / phase [6413, #(v, -v) give the same projector];
     * ties D in {(1,1,4), (2,5,5)} [6411, #(O, D), #first-step compressions differ for two eigenvectors of the tied eigenspace, #same char poly, #same projector onto the tied eigenspace (E_{&lt;=2} canonical)];
     * coordinate (S-FRAME) fold [6414, #(O, D), #S-FRAME axis an eigenvector, #compression char poly equal to a product of two eigenvalue factors];
     * SIMP3 strata (S89 T1 re-run) [16414, #simplices, #S-FRAME = S-EIG-1, #simple lowest eigenvalue, #m = 2, #m = 3];
     * U-RESTRICT audit [6415, U-RESTRICT = U0 on covariances (1), forced by the base axioms (0), forced by AFF (1), adopted (0)].
     */
    public static RationalMatrix spectralFlag90(RationalVector v) { noArg(ints(v, "spectral-flag-90 takes []"), "spectral-flag-90"); return Session77Base.cached("s90sf", () -> { Session69Certificates.Table t = table();
        int n1 = 0, inv = 0, cp1 = 0, n2 = 0, cp2 = 0, nest = 0, sgn = 0; for (long[] k : CAYLEY) { Rational[][] O = Session89Cascade.cayley(k[0], k[1], k[2]); for (long[] d : SIMPLE) { Rational[] D = {R(d[0]), R(d[1]), R(d[2])}; Rational[][] M = mul(mul(O, diagM(D)), tr(O));
            for (int i = 0; i < 3; i++) { n1++; Rational[] vi = col(O, i); Rational[][] P = proj(vi); if (eq(mul(P, M), mul(M, P))) inv++; List<Rational> rest = new ArrayList<>(); rest.add(R(0)); for (int j = 0; j < 3; j++) if (j != i) rest.add(D[j]);
                if (samePoly(charPoly(mul(mul(P, M), P)), polyFrom(rest.toArray(new Rational[0])))) cp1++; Rational[] neg = new Rational[3]; for (int x = 0; x < 3; x++) neg[x] = vi[x].negate(); if (eq(P, proj(neg))) sgn++;
                for (int j = 0; j < 3; j++) { if (j == i) continue; n2++; Rational[][] P2 = sub(P, sub(idm(3), proj(col(O, j)))); int kk = 3 - i - j; if (samePoly(charPoly(mul(mul(P2, M), P2)), polyFrom(R(0), R(0), D[kk]))) cp2++; if (eq(mul(P, P2), P2)) nest++; } } } }
        t.row(6408, n1, inv, cp1); t.row(6410, n2, cp2, nest); t.row(6413, n1, sgn);
        int nt = 0, differ = 0, samecp = 0, sameE = 0; for (long[] k : CAYLEY) { Rational[][] O = Session89Cascade.cayley(k[0], k[1], k[2]); for (long[] d : TIED) { Rational[] D = {R(d[0]), R(d[1]), R(d[2])}; int a = d[0] == d[1] ? 0 : 1, b = a + 1; nt++; Rational[][] M = mul(mul(O, diagM(D)), tr(O));
            Rational[] v1 = col(O, a), v2 = lin(col(O, a), R(3, 5), col(O, b), R(4, 5)); Rational[][] P = proj(v1), Pp = proj(v2); Rational[][] C = mul(mul(P, M), P), Cp = mul(mul(Pp, M), Pp); if (!eq(C, Cp)) differ++; if (samePoly(charPoly(C), charPoly(Cp))) samecp++;
            Rational[] w1 = lin(col(O, a), R(-4, 5), col(O, b), R(3, 5)); Rational[][] E = sub(idm(3), sub(proj(col(O, a)), sub(idm(3), proj(col(O, b))))), Ep = sub(idm(3), sub(proj(v2), sub(idm(3), proj(w1)))); if (eq(E, Ep)) sameE++; } }
        t.row(6411, nt, differ, samecp, sameE);
        int nc = 0, eigAxis = 0, sub = 0; for (long[] k : CAYLEY) { Rational[][] O = Session89Cascade.cayley(k[0], k[1], k[2]); for (long[] d : SIMPLE) { Rational[] D = {R(d[0]), R(d[1]), R(d[2])}; Rational[][] M = mul(mul(O, diagM(D)), tr(O)); nc++;
            int a = Session89Cascade.argmin(Session89Cascade.diag(M)).iterator().next(); boolean e = true; for (int i = 0; i < 3; i++) if (i != a && M[i][a].signum() != 0) e = false; if (e) eigAxis++; Rational[] cpc = charPoly(Session89Cascade.dropRC(M, a)); boolean s = false;
            for (int i = 0; i < 3; i++) for (int j = i + 1; j < 3; j++) if (samePoly(cpc, polyFrom(D[i], D[j]))) s = true; if (s) sub++; } }
        t.row(6414, nc, eigAxis, sub); RationalMatrix t1 = Session89Cascade.t1Selector89(Session89Local.EMPTY); t.row(16414, Session89Cascade.last(t1, 16232, 1), Session89Cascade.last(t1, 16232, 2), Session89Cascade.last(t1, 16232, 3), Session89Cascade.last(t1, 16232, 4), Session89Cascade.last(t1, 16232, 5));
        RationalMatrix ut = Session90Update.updateTheorem90(Session89Local.EMPTY); t.row(6415, 1, 0, Session89Cascade.last(ut, 6404, 3), 0); return t.matrix(); }); }

    // ================================================================== bridge (T6416-T6427)
    static List<RationalComplex[]> hrows(Sp S) { List<RationalComplex[]> r = new ArrayList<>(); for (RationalComplex[] x : S.vecs()) r.add(Qi.conj(x)); return r; }
    static Sp hperp(Sp S) { return ker(10, hrows(S)); }
    /** Edge from a plane Q subset L_x: L_y = (L_x cap Q^perp_h) + sigma Q. */
    static Sp edgeOf(Sp Lx, Sp Q) { Sp N = cap(Lx, hperp(Q)); List<RationalComplex[]> v = new ArrayList<>(N.vecs()); for (RationalComplex[] x : Q.vecs()) v.add(Session88Clifford.sigma(x)); return span(10, v); }
    static boolean isotropic(Sp L) { for (RationalComplex[] a : L.vecs()) for (RationalComplex[] b : L.vecs()) if (!Qi.isZero(Session88Clifford.q(a, b))) return false; return true; }
    static Sp sp(RationalComplex[]... v) { return span(10, Arrays.asList(v)); }
    static RationalComplex[] lc(RationalComplex[] a, RationalComplex s, RationalComplex[] b, RationalComplex t) { return Qi.add(Qi.scale(a, s), Qi.scale(b, t)); }
    /** f-coordinates of a vector of L_x (f h-orthogonal). */
    static RationalComplex[] coords(List<RationalComplex[]> f, RationalComplex[] w) { RationalComplex[] c = new RationalComplex[f.size()]; for (int i = 0; i < f.size(); i++) c[i] = Session88Clifford.herm(f.get(i), w).divide(Session88Clifford.herm(f.get(i), f.get(i))); return c; }

    /**
     * T6416-T6430 ({@code CCDRFinitePath.a1-bridge-90}). Input []. Reference vertex x, DF-WITT frame f (h-orthogonal, norms n_i):
     * stabiliser [6418, #u(5) generators X = B diag(A, conj A) B^-1, #in so(q), #compact (commute with sigma), #preserve L_x, real rank, complex commutant dimension on L_x, antilinear commutant dimension];
     * frame dependence [6427, Q(iota) = Q(iota_real) (1/0), Q(iota) = Q(iota_complex) (1/0), Q(iota_complex) conj-invariant in iota coordinates (1/0), #distinct edges L_y among the three, #edges isotropic of dim 5, #edges with dim L_x cap L_y = 3];
     * edge depends only on Q [6425, #DF-WITT planes {a, b}, #L_y(construct) = N + sigma Q, #twisted Pi (f_a + sigma f_a) gives the same L_y];
     * Clifford [6423, #planes, #gamma(m)^2 = c q(m, m) I with one common constant c, #gamma(m) gamma(n) + gamma(n) gamma(m) = 0, Re c, Im c]; verdict [6429, bridge code (2 = CONDITIONAL[frame / real structure], 0 native), invariant 2-plane exists (0), invariant real structure exists (0)].
     */
    public static RationalMatrix a1Bridge90(RationalVector v) { noArg(ints(v, "a1-bridge-90 takes []"), "a1-bridge-90"); return Session77Base.cached("s90ab", () -> { Session69Certificates.Table t = table(); RationalComplex[] px = Session89Cascade.refVertex(); Sp Lx = Session88Clifford.Lof(px);
        List<RationalComplex[]> f = Session89Cascade.wittFrame(px); Rational[] n = new Rational[5]; for (int i = 0; i < 5; i++) n[i] = Session89Local.re(Session88Clifford.herm(f.get(i), f.get(i)));
        List<RationalComplex[]> cols = new ArrayList<>(f); for (RationalComplex[] x : f) cols.add(Session88Clifford.sigma(x)); RationalComplex[][] B = Qi.columns(cols, 10), Bi = Session88Clifford.inverse(B), Qm = Session88Clifford.Q();
        List<RationalComplex[][]> As = new ArrayList<>(), Xs = new ArrayList<>(); for (int i = 0; i < 5; i++) for (int j = i; j < 5; j++) for (int kind = 0; kind < (i == j ? 1 : 2); kind++) { RationalComplex[][] K = Qi.zero(5, 5);
            if (i == j) K[i][i] = Qi.I; else if (kind == 0) { K[i][j] = Qi.ONE; K[j][i] = Qi.ONE.negate(); } else { K[i][j] = Qi.I; K[j][i] = Qi.I; }
            RationalComplex[][] A = Qi.zero(5, 5); for (int r = 0; r < 5; r++) for (int c = 0; c < 5; c++) A[r][c] = K[r][c].divide(Qi.of(n[r])); As.add(A);
            RationalComplex[][] D = Qi.zero(10, 10); for (int r = 0; r < 5; r++) for (int c = 0; c < 5; c++) { D[r][c] = A[r][c]; D[r + 5][c + 5] = A[r][c].conjugate(); } Xs.add(Qi.mul(Qi.mul(B, D), Bi)); }
        int inSo = 0, cpt = 0, pres = 0; for (RationalComplex[][] X : Xs) { if (Qi.isZero(Qi.add(Qi.mul(Qi.transpose(X), Qm), Qi.mul(Qm, X)))) inSo++; if (Session89Local.compact(X)) cpt++; boolean ok = true; for (RationalComplex[] w : Lx.vecs()) if (!Session88Clifford.inSpan(Lx, Qi.apply(X, w))) ok = false; if (ok) pres++; }
        List<RationalComplex[]> rowsC = new ArrayList<>(), rowsA = new ArrayList<>(); for (RationalComplex[][] A : As) for (int r = 0; r < 5; r++) for (int c = 0; c < 5; c++) { RationalComplex[] a = Qi.zeros(25), b = Qi.zeros(25);
            for (int k = 0; k < 5; k++) { a[5 * r + k] = a[5 * r + k].add(A[k][c]); a[5 * k + c] = a[5 * k + c].subtract(A[r][k]); b[5 * r + k] = b[5 * r + k].add(A[k][c].conjugate()); b[5 * k + c] = b[5 * k + c].subtract(A[r][k]); } rowsC.add(a); rowsA.add(b); }
        t.row(6418, Xs.size(), inSo, cpt, pres, Session89Local.realRank(Xs), ker(25, rowsC).dim(), ker(25, rowsA).dim());
        // frame dependence of the bridge E = span(e_0, e_1) |-> iota(E (x) C)
        RationalComplex[] f0 = f.get(0), f1 = f.get(1), f2 = f.get(2); Sp Q0 = sp(f0, f1), Qr = sp(Qi.add(f0, f2), f1), Qc = sp(lc(f0, Qi.ONE, f2, Qi.I), f1);
        RationalComplex[] cc = coords(f, lc(f0, Qi.ONE, f2, Qi.I)); RationalComplex[] ccConj = Qi.conj(cc); List<RationalComplex[]> qcCoords = Arrays.asList(cc, coords(f, f1)); List<RationalComplex[]> withConj = new ArrayList<>(qcCoords); withConj.add(ccConj);
        boolean realForm = span(5, withConj).dim() == 2; List<Sp> Ly = new ArrayList<>(); int iso = 0, a1 = 0; for (Sp Q : new Sp[]{Q0, Qr, Qc}) { Sp L = edgeOf(Lx, Q); Ly.add(L); if (L.dim() == 5 && isotropic(L)) iso++; if (cap(Lx, L).dim() == 3) a1++; }
        int distinct = 0; for (int i = 0; i < 3; i++) { boolean nw = true; for (int j = 0; j < i; j++) if (Session89Local.sameSp(Ly.get(i), Ly.get(j))) nw = false; if (nw) distinct++; }
        t.row(6427, Session89Local.sameSp(Q0, Qr), Session89Local.sameSp(Q0, Qc), realForm, distinct, iso, a1);
        int np = 0, viaQ = 0, twist = 0, sq = 0, anti = 0; RationalComplex[] ratio0 = new RationalComplex[1]; for (int a = 0; a < 5; a++) for (int b = a + 1; b < 5; b++) { np++; RationalComplex[][] g = Session89Cascade.construct(px, a, b); Sp Lc = Session88Clifford.Lof(g[1]); Sp Q = sp(f.get(a), f.get(b)); if (Session89Local.sameSp(Lc, edgeOf(Lx, Q))) viaQ++;
            RationalComplex[] m = Session89Cascade.dfWitt(f, a), nn = Session89Cascade.dfWitt(f, b), mt = Qi.add(f.get(a), Session88Clifford.sigma(f.get(a))); RationalComplex[] pyt = Qi.apply(Qi.mul(Session89Local.gamma32(mt), Session89Local.gamma32(nn)), px); if (Session89Local.sameSp(Session88Clifford.Lof(pyt), Lc)) twist++;
            RationalComplex[][] gm = Session89Local.gamma32(m), gn = Session89Local.gamma32(nn); RationalComplex[][] g2 = Qi.mul(gm, gm); RationalComplex s0 = g2[0][0], ratio = s0.divide(Session88Clifford.q(m, m)); if (ratio0[0] == null) ratio0[0] = ratio; if (Qi.equal(g2, Qi.scale(Qi.identity(32), s0)) && ratio.equals(ratio0[0])) sq++; if (Qi.isZero(Qi.add(Qi.mul(gm, gn), Qi.mul(gn, gm)))) anti++; }
        t.row(6425, np, viaQ, twist); t.row(6423, np, sq, anti, ratio0[0].real, ratio0[0].imaginary); int com = ker(25, rowsC).dim(), acom = ker(25, rowsA).dim(); t.row(6429, distinct > 1 ? 2 : 0, 0, acom == 0 ? 0 : 1); return t.matrix(); }); }
}
