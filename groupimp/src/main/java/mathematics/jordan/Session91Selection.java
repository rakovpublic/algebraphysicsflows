package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;
import static mathematics.jordan.Session91Base.*;

/**
 * Session 91 Block C (T6571-T6600): native tensor catalogue, Q type, building star, STAR-FRAME, matching, A1 claims and locality.
 *
 * <p>Q type (Rule 66): L_x is a Q(i)-span (closed under i), h is a positive-definite Hermitian form, Q_x = L_x cap N^perp_h is a complex 2-plane in L_x = C^5 (complex rank 3 complement N);
 * the Grassmannian of the native definitions is Gr_C(2, 5). A real 2-plane arises only after choosing a real form of L_x (a frame; sigma maps L_x to sigma L_x with L_x cap sigma L_x = 0).
 *
 * <p>A1 for every Q (symbolic): for any complex 2-plane Q in L_x put N = L_x cap Q^perp_h and L_y = N + sigma Q. Since q(sigma u, v) = h(u, v): q(sigma w, n) = h(w, n) = 0,
 * q(sigma w, sigma w') = conj q(w, w') = 0, so L_y is isotropic of dimension 5; if n + sigma w lies in L_x then sigma w lies in L_x, hence h(w, w) = q(sigma w, w) = 0 (L_x isotropic) and w = 0.
 * Therefore L_x cap L_y = N exactly: the exceptional locus is empty on Gr_C(2, L_x).
 *
 * <p>Full building star: the A1 neighbours of x are in bijection with Gr_C(3, L_x) via y |-&gt; N (for each N an affine line of neighbours, the sigma-edge being the h-orthogonal one); U(5) acts
 * transitively on Gr_C(3, 5), so the full star is homogeneous and Th 4 applies (no U(5)-fixed rank-two projector). The star inside a frozen native complex is finite and may reduce U(5).
 */
public final class Session91Selection {
    private Session91Selection() {}
    static int[] refVertexIndex() { int[] e = Session88Clifford.edges().get(0); return new int[]{e[0], e[1]}; }

    /**
     * T6571-T6573, T6593, T6595 ({@code CCDRFinitePath.tensor-catalogue-91}). Input []. Reference vertex x (first S88 edge vertex):
     * catalogue [6571, entry id, non-scalar on L_x (1/0), needs a neighbour or complex choice (1/0), complex commutant dimension in gl(L_x) (25 = U(5)-invariant), proof type (0 exact computation, 1 symbolic)]
     * for 1 GRADING (Peirce / tripotent S_x), 2 CLIFFORD_BILINEAR (U(5)-semi-invariant: symbolic), 3 EDGE_CENTRE (compression of X_y, worst neighbour), 4 STAR_SUBSPACE (P_N of one neighbour), 5 STAR_IN_COMPLEX (all P_N),
     * 6 TRANSPORTED_M (type mismatch: lives on the box, code -1), 7 S+_FILTRATION (Lambda^even L_x, symbolic), 8 HERMITIAN_FORM h|L_x;
     * stabilisers [6572, entry id, real dimension of the stabiliser (= complex commutant dimension), #simple factors (centre dim)];
     * Q type [6573, #vertices, #L_x closed under i, #h positive on the L_x basis, #L_x cap sigma L_x = 0, #oriented traversals with Q_x a complex 2-plane (closed under i), field code (2 = Q(i), complex), complex dim of Q, real dim, complement complex rank,
     * Grassmannian code (1 Gr_C(2,5), 2 Gr_R(2,5), 3 Gr_R(2,10)), #vertices whose native-complex star fixes P_Q (single N), equivariant vertex-native rank-two projector from the catalogue (0)];
     * colour piece [6593, #oriented traversals with dim N = 3 and N = L_x cap L_y, N complex (1)]; DF-SPEC [6595, valid vertex-native non-scalar tensor (0), closed BLOCKED under AD-102 (1)].
     */
    public static RationalMatrix tensorCatalogue91(RationalVector v) { noArg(ints(v, "tensor-catalogue-91 takes []"), "tensor-catalogue-91"); return Session77Base.cached("s91tc", () -> { Session69Certificates.Table t = table(); int[] rv = refVertexIndex(); int ci = rv[0], x = rv[1];
        List<RationalComplex[]> B = LB(ci, x); RationalComplex[][] S = restrict(Session88Clifford.grading(L(ci, x)), B, B); int cS = commutant(Collections.singletonList(S), 5)[0];
        int worstX = 25, cN = 25; for (int y : nbrs(ci, x)) { RationalComplex[][] X = compress(Session91Transport.centreX(L(ci, y)), B, B); worstX = Math.min(worstX, commutant(Collections.singletonList(X), 5)[0]); cN = Math.min(cN, commutant(Collections.singletonList(restrict(proj(hgs(cap(L(ci, x), L(ci, y)).vecs())), B, B)), 5)[0]); }
        int[] star = commutant(starProjectors(ci, x), 5); RationalComplex[][] H = new RationalComplex[5][5]; for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) H[i][j] = h(B.get(i), B.get(j)); boolean hdiag = true; for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) if (i != j && !Qi.isZero(H[i][j])) hdiag = false;
        int cH = 25; // h restricted to L_x is a positive Hermitian form; its unitary group is U(5) (invariant datum)
        t.row(6571, 1, cS != 25, 0, cS, 0); t.row(6571, 2, 0, 0, 25, 1); t.row(6571, 3, worstX != 25, 1, worstX, 0); t.row(6571, 4, cN != 25, 1, cN, 0); t.row(6571, 5, star[0] != 25, 1, star[0], 0); t.row(6571, 6, 0, 0, -1, 1); t.row(6571, 7, 0, 0, 25, 1); t.row(6571, 8, 0, 0, cH, hdiag ? 0 : 1);
        t.row(6572, 1, cS, 1); t.row(6572, 3, worstX, commutant(Collections.singletonList(compress(Session91Transport.centreX(L(ci, nbrs(ci, x).get(0))), B, B)), 5)[1]); t.row(6572, 4, cN, 2); t.row(6572, 5, star[0], star[1]);
        int nv = 0, closed = 0, hpos = 0, trans = 0, qc = 0, nt = 0, single = 0, col = 0; for (int c = 0; c < cxs().size(); c++) for (int y = 0; y < cxs().get(c).V.size(); y++) { nv++; Sp L = L(c, y); boolean cl = true, hp = true; for (RationalComplex[] w : L.vecs()) { if (!Session88Clifford.inSpan(L, Qi.scale(w, Qi.I))) cl = false; RationalComplex n = h(w, w); if (n.imaginary.signum() != 0 || n.real.signum() <= 0) hp = false; }
            if (cl) closed++; if (hp) hpos++; List<RationalComplex[]> s = new ArrayList<>(); for (RationalComplex[] w : L.vecs()) s.add(sg(w)); if (cap(L, sp(s)).dim() == 0) trans++; if (!nbrs(c, y).isEmpty() && distinctN(c, y).size() == 1) single++; }
        for (int c = 0; c < cxs().size(); c++) for (int[] ed : edges(c)) { EdgeT e = edge(c, ed[0], ed[1]); for (List<RationalComplex[]> Q : Arrays.asList(e.qx, e.qy)) { nt++; Sp Qs = sp(Q); boolean ok = Qs.dim() == 2; for (RationalComplex[] w : Q) if (!Session88Clifford.inSpan(Qs, Qi.scale(w, Qi.I))) ok = false; if (ok) qc++; if (e.N.dim() == 3) col++; } }
        t.row(6573, nv, closed, hpos, trans, nt, qc, 2, 2, 4, 3, 1, single, 0); t.row(6593, col, 1); t.row(6595, 0, 1); return t.matrix(); }); }

    // ================================================================== star frame
    static final class StarV { int ci, x, deg, nN, comm, centre; boolean frame; List<Sp> lines = new ArrayList<>(); List<Integer> subsets = new ArrayList<>(); List<int[]> aut = new ArrayList<>(); }
    private static List<StarV> STARS;
    static synchronized List<StarV> stars() { if (STARS != null) return STARS; List<StarV> o = new ArrayList<>(); for (int c = 0; c < cxs().size(); c++) for (int x = 0; x < cxs().get(c).V.size(); x++) { StarV s = new StarV(); s.ci = c; s.x = x; s.deg = nbrs(c, x).size();
            List<Sp> Ns = distinctN(c, x); s.nN = Ns.size(); int[] cm = Ns.isEmpty() ? new int[]{25, 1} : commutant(starProjectors(c, x), 5); s.comm = cm[0]; s.centre = cm[1]; s.frame = s.comm == 5 && s.centre == 5;
            if (s.frame) { s.lines = starLines(c, x); s.subsets = starSubsets(Ns, s.lines); s.aut = setAut(s.subsets, 5); } o.add(s); } STARS = o; return o; }
    /** Order of the subgroup of S_5 generated... here: |set-automorphism group| and its orbits on the 10 line pairs. */
    static int pairOrbits(List<int[]> G) { Set<Integer> seen = new HashSet<>(); int orb = 0; for (int a = 0; a < 5; a++) for (int b = a + 1; b < 5; b++) { int m = (1 << a) | (1 << b); if (seen.contains(m)) continue; orb++; for (int[] p : G) seen.add((1 << p[a]) | (1 << p[b])); } return orb; }

    /** Real-form rotation in SO(10) (compact, commutes with sigma), outside U(5) in general: Cayley transform of a seeded antisymmetric integer matrix in the real basis e_a + e_{a+5}, i (e_a - e_{a+5}). */
    static RationalComplex[][] so10(long seed) { long z = seed; Rational[][] K = zeros(10, 10); for (int i = 0; i < 10; i++) for (int j = i + 1; j < 10; j++) { z = lcg(z); long a = (z >> 16) % 3 - 1; K[i][j] = R(a); K[j][i] = R(-a); }
        RationalComplex[][] Kc = Qi.fromRational(K), I = Qi.identity(10), Rm = Qi.mul(Session88Clifford.inverse(Qi.sub(I, Kc)), Qi.add(I, Kc)); List<RationalComplex[]> cols = new ArrayList<>();
        for (int a = 0; a < 5; a++) { RationalComplex[] u = Qi.zeros(10); u[a] = ONE; u[a + 5] = ONE; cols.add(u); RationalComplex[] w = Qi.zeros(10); w[a] = Qi.I; w[a + 5] = Qi.I.negate(); cols.add(w); }
        RationalComplex[][] Bm = Qi.columns(cols, 10); return Qi.mul(Qi.mul(Bm, Rm), Session88Clifford.inverse(Bm)); }
    static boolean preservesForms(RationalComplex[][] G) { RationalComplex[][] Qm = Session88Clifford.Q(); return Qi.equal(Qi.mul(Qi.transpose(G), Qi.mul(Qm, G)), Qm) && Qi.equal(Qi.mul(Qi.adjoint(G), G), Qi.identity(10)); }
    /** Equivariance test on one complex: transform every L by G and compare distinct-N counts, commutant dimensions and line images at every vertex. Returns {#vertices, #consistent}. */
    static int[] equivTest(int ci, RationalComplex[][] G) { int n = 0, ok = 0; int nv = cxs().get(ci).V.size(); List<Sp> GL = new ArrayList<>(); for (int x = 0; x < nv; x++) GL.add(image(G, L(ci, x)));
        for (int x = 0; x < nv; x++) { if (nbrs(ci, x).isEmpty()) continue; n++; List<Sp> Ns = new ArrayList<>(); for (int y : nbrs(ci, x)) { Sp N = cap(GL.get(x), GL.get(y)); boolean nw = true; for (Sp M : Ns) if (same(M, N)) nw = false; if (nw) Ns.add(N); }
            List<Sp> orig = distinctN(ci, x); boolean good = Ns.size() == orig.size(); if (good) for (Sp N : orig) { Sp im = image(G, N); boolean hit = false; for (Sp M : Ns) if (same(M, im)) hit = true; if (!hit) good = false; } if (good) ok++; }
        return new int[]{n, ok}; }

    /**
     * T6574-T6578, T6582, T6594 ({@code CCDRFinitePath.star-frame-91}). Input []. Per vertex [6574, ci, x, #A1 neighbours in the complex, #distinct N, complex commutant dimension of {P_N}, centre dimension, frame determined (1/0)];
     * target independence [16574, inputs = neighbour fibres only (1), Q selector consulted (0)]; distribution [26574, #distinct N, commutant, centre, #vertices];
     * STAR-FRAME [6575, ci, x, #lines, |Pi| (set-system automorphisms = permutation image), phase-torus dimension (centre), connected stabiliser real dimension, |signed-permutation subgroup| = 2^5 |Pi|, residual centre U(1) (1), Pi = S_5 (1/0)];
     * theorem [16575, #vertices, #frame determined, STAR-FRAME holds on the native complexes (0: only at the frame vertices), full building star frame (0)];
     * equivariance [6576, test id, group (1 U(5) Cayley, 2 SO(10) real-form Cayley outside U(5)), preserves q and h (1/0), #vertices tested, #consistent, proof (1 = symbolic naturality + exact tests)];
     * Th 4 [6577, full building star homogeneous (1), #vertices whose finite star reduces U(5) (commutant &lt; 25), min stabiliser real dimension, max];
     * groupoids [6578, ci, x, |Pi|, #Pi-orbits on the 10 line pairs, #line pairs realised as Q of a neighbour, #S_5-orbits on the 10 S89 labels (1), S90 |Aut| of a two-fold history in S_5 (6)];
     * S-FRAME vs building [6582, S-FRAME S_d-equivariant on boxes (1), S5-equivariant identification with a building frame (0), TT_CONDITIONAL[frame] retained (1)];
     * frame changes [6594, change (1 torus inside the star stabiliser, 2 U(5) outside, 3 SO(10) outside U(5)), #frame vertices with lines fixed, #with lines moved covariantly, #edges whose Q is moved (of the frame vertex edges)].
     */
    public static RationalMatrix starFrame91(RationalVector v) { noArg(ints(v, "star-frame-91 takes []"), "star-frame-91"); return Session77Base.cached("s91sf", () -> { Session69Certificates.Table t = table(); List<StarV> S = stars(); Map<String, Integer> dist = new TreeMap<>();
        int fr = 0, red = 0, minD = 25, maxD = 0; for (StarV s : S) { t.row(6574, s.ci, s.x, s.deg, s.nN, s.comm, s.centre, s.frame); if (s.deg == 0) continue; dist.merge(s.nN + ":" + s.comm + ":" + s.centre, 1, Integer::sum); if (s.frame) fr++; if (s.comm < 25) red++; minD = Math.min(minD, s.comm); maxD = Math.max(maxD, s.comm); }
        t.row(16574, 1, 0); for (Map.Entry<String, Integer> en : dist.entrySet()) { String[] p = en.getKey().split(":"); t.row(26574, Integer.parseInt(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2]), en.getValue()); }
        for (StarV s : S) if (s.frame) t.row(6575, s.ci, s.x, s.lines.size(), s.aut.size(), s.centre, s.centre, 32 * s.aut.size(), 1, s.aut.size() == 120);
        int nv = 0; for (StarV s : S) if (s.deg > 0) nv++; t.row(16575, nv, fr, 0, 0);
        int id = 0; for (int k = 0; k < 3; k++) { RationalComplex[][] G = u5(cayley(91 + k, 5)); int[] r = new int[2]; for (int c = 0; c < cxs().size(); c++) { int[] q = equivTest(c, G); r[0] += q[0]; r[1] += q[1]; } t.row(6576, ++id, 1, preservesForms(G), r[0], r[1], 1); }
        for (int k = 0; k < 2; k++) { RationalComplex[][] G = so10(191 + k); int[] r = new int[2]; for (int c = 0; c < cxs().size(); c++) { int[] q = equivTest(c, G); r[0] += q[0]; r[1] += q[1]; } t.row(6576, ++id, 2, preservesForms(G), r[0], r[1], 1); }
        t.row(6577, 1, red, minD, maxD);
        for (StarV s : S) if (s.frame) { Set<Integer> real = new HashSet<>(); for (int m : s.subsets) real.add(31 & ~m); t.row(6578, s.ci, s.x, s.aut.size(), pairOrbits(s.aut), real.size(), 1, 6); }
        t.row(6582, 1, 0, 1);
        // frame changes at the frame vertices: torus element diag(phases) in the line basis; U(5) Cayley; SO(10) Cayley
        for (int kind = 1; kind <= 3; kind++) { int fixed = 0, cov = 0, qmoved = 0, qtot = 0; for (StarV s : S) { if (!s.frame) continue; RationalComplex[][] G;
                if (kind == 1) { List<RationalComplex[]> src = new ArrayList<>(), img = new ArrayList<>(); RationalComplex[] ph = {new RationalComplex(R(3, 5), R(4, 5)), new RationalComplex(R(5, 13), R(12, 13)), ONE, new RationalComplex(R(-3, 5), R(4, 5)), new RationalComplex(R(8, 17), R(15, 17))};
                    for (int i = 0; i < 5; i++) { RationalComplex[] w = s.lines.get(i).b[0]; src.add(w); img.add(Qi.scale(w, ph[i])); } for (RationalComplex[] w : L(s.ci, s.x).vecs()) { src.add(sg(w)); } for (int i = 0; i < 5; i++) img.add(sg(img.get(i))); RationalComplex[][] srcM = Qi.columns(src, 10); G = Qi.mul(Qi.columns(img, 10), Session88Clifford.inverse(srcM)); }
                else G = kind == 2 ? u5(cayley(97, 5)) : so10(197);
                boolean allFixed = true, allCov = true; for (Sp l : s.lines) { Sp im = image(G, l); boolean f = false; for (Sp m : s.lines) if (same(m, im)) f = true; if (!f) allFixed = false; } if (allFixed) fixed++;
                List<Sp> GL = new ArrayList<>(); for (int x = 0; x < cxs().get(s.ci).V.size(); x++) GL.add(image(G, L(s.ci, x))); List<Sp> Ns = new ArrayList<>(); for (int y : nbrs(s.ci, s.x)) Ns.add(cap(GL.get(s.x), GL.get(y)));
                List<Sp> gl = starLinesOf(GL.get(s.x), Ns); for (Sp l : s.lines) { Sp im = image(G, l); boolean f = false; for (Sp m : gl) if (same(m, im)) f = true; if (!f) allCov = false; } if (allCov && gl.size() == 5) cov++;
                for (int y : nbrs(s.ci, s.x)) { qtot++; Sp Q = cap(L(s.ci, s.x), hperp(cap(L(s.ci, s.x), L(s.ci, y)))); if (!same(image(G, Q), Q)) qmoved++; } }
            t.row(6594, kind, fixed, cov, qmoved, qtot); }
        return t.matrix(); }); }
    static List<Sp> starLinesOf(Sp Lx, List<Sp> NsAll) { List<Sp> Ns = new ArrayList<>(); for (Sp N : NsAll) { boolean nw = true; for (Sp M : Ns) if (same(M, N)) nw = false; if (nw) Ns.add(N); } List<Sp> lines = new ArrayList<>(); int k = Ns.size();
        for (int mask = 0; mask < (1 << k); mask++) { Sp S = Lx; for (int i = 0; i < k && S.dim() > 0; i++) S = cap(S, ((mask >> i) & 1) == 1 ? Ns.get(i) : cap(Lx, hperp(Ns.get(i)))); if (S.dim() == 1) { boolean nw = true; for (Sp l : lines) if (same(l, S)) nw = false; if (nw) lines.add(S); } } return lines; }

    // ================================================================== matching, spectral comparison, A1 claims, locality
    /** Simple spectrum of a 3 x 3 rational symmetric matrix (gcd(p, p') constant). */
    static boolean simple3(Rational[][] M) { Rational tr = M[0][0].add(M[1][1]).add(M[2][2]); Rational m2 = Rational.ZERO; for (int i = 0; i < 3; i++) for (int j = i + 1; j < 3; j++) m2 = m2.add(M[i][i].multiply(M[j][j]).subtract(M[i][j].multiply(M[j][i])));
        Rational dt = Session91State.det3(M); Rational[] p = {dt.negate(), m2, tr.negate(), Rational.ONE}; return deg(pgcd(p, pder(p))) == 0; }
    /** E_{&lt;=2}(M) is a coordinate plane: some axis c with M_ac = 0 for a != c and M_cc the largest eigenvalue (strictly above the other two). */
    static boolean coordPlane3(Rational[][] M) { for (int c = 0; c < 3; c++) { boolean zero = true; for (int a = 0; a < 3; a++) if (a != c && M[a][c].signum() != 0) zero = false; if (!zero) continue; Rational[][] R2 = Session89Cascade.dropRC(M, c);
            // eigenvalues of the 2 x 2 block below M_cc: M_cc - lambda_max(R2) > 0 iff (M_cc - a)(M_cc - d) - b^2 > 0 and M_cc > (a + d) / 2
            Rational a = R2[0][0], d = R2[1][1], b = R2[0][1], m = M[c][c]; if (m.multiply(R(2)).compareTo(a.add(d)) > 0 && m.subtract(a).multiply(m.subtract(d)).subtract(b.multiply(b)).signum() > 0) return true; } return false; }

    /**
     * T6579-T6581, T6583-T6588, T6590-T6592, T6596 ({@code CCDRFinitePath.matching-91}). Input []. Matching [6579, #frame vertices, #with Pi = S_5, G_k / fold-address matching equivariant (0), terminal code (3 = MATCHING_SUPPLIED)];
     * D_FOLD [6580, Q derived from folded star lines (0: no native matching), D_FOLD = supplied Q + residual stabiliser U(3) x U(2) (1)];
     * spectral vs star [6581, dataset (1 TS89 d=3, 2 TS89 d=4, 3 LCG, 4 W90), #states, #E_{&lt;=2} unique, #E_{&lt;=2} a coordinate plane (= a star plane under a supplied index matching)];
     * A1_GENERIC [6583, #vertices, #L_x cap sigma L_x = 0, #h positive definite on L_x, #seeded Q tested, #sigma-edges isotropic of dim 5, #with L_x cap L_y = Q^perp exactly, exceptional locus empty (1)];
     * A1_AVOIDS_LOCUS [6584, #DF-WITT planes at the reference vertex giving A1 sigma-edges, #single-N star vertices whose star Q gives an A1 sigma-edge, #counterexamples (0)];
     * A1_CANONICAL [6585, Q native and equivariant (0), terminal code (2 = A1_CONDITIONAL[Q supplied; residual stabiliser])];
     * locality [6586, #vertices, min |R(x)|, max |R(x)|, inputs adjacency only (1), Q consulted (0)]; overlaps [6587, #vertex-incidence pairs (adjacent vertices), #region-intersection pairs (distance &lt;= 2), #transport-overlap pairs (Phi defined), #empty];
     * H_UNIQUE across stars [6588, #frame vertices whose holonomy maps star frames to star frames (0 expected), local witness (1,1,1,2) class, code (3 = HISTORY_PATH_DEPENDENT)];
     * CASCADE [6590, code (2 = CONDITIONAL[Q*_91])]; D_FOLD edge [6592, #native edges, #native edge = sigma-edge N + sigma Q_x];
     * sequential vs simultaneous [6596, d, #TS89 states, #sequential two-fold plane equals the simultaneous lowest-two plane (unique), #order-only, #different].
     */
    public static RationalMatrix matching91(RationalVector v) { noArg(ints(v, "matching-91 takes []"), "matching-91"); return Session77Base.cached("s91ma", () -> { Session69Certificates.Table t = table(); int fr = 0, s5 = 0; for (StarV s : stars()) if (s.frame) { fr++; if (s.aut.size() == 120) s5++; }
        t.row(6579, fr, s5, 0, 3); t.row(6580, 0, 1);
        for (int d = 3; d <= 4; d++) { int n = 0, u = 0, cp = 0; for (long[] b : Session85Transition.multisets(d)) { n++; Rational[] l = Session85Transition.rat(b); Rational[] srt = l.clone(); Arrays.sort(srt); if (srt[1].compareTo(srt[2]) < 0) { u++; cp++; } } t.row(6581, d - 2, n, u, cp); }
        int n = 0, u = 0, cp = 0; for (long[][] S : Session90Update.lcgSample()) { if (Session90Update.det3(S).signum() == 0) continue; n++; Rational[][] M = Session85Transition.simplexCov(S); if (simple3(M)) u++; if (coordPlane3(M)) cp++; } t.row(6581, 3, n, u, cp);
        Rational[][] W = Session85Transition.simplexCov(Session90Update.W90); t.row(6581, 4, 1, simple3(W), coordPlane3(W));
        int nv = 0, trans = 0, hp = 0, nq = 0, iso = 0, a1 = 0; long z = 91; for (int c = 0; c < cxs().size(); c++) for (int x = 0; x < cxs().get(c).V.size(); x++) { nv++; Sp L = L(c, x); List<RationalComplex[]> s = new ArrayList<>(); for (RationalComplex[] w : L.vecs()) s.add(sg(w)); if (cap(L, sp(s)).dim() == 0) trans++;
            boolean pos = true; for (RationalComplex[] w : LB(c, x)) { RationalComplex nn = h(w, w); if (nn.imaginary.signum() != 0 || nn.real.signum() <= 0) pos = false; } if (pos) hp++;
            for (int k = 0; k < 3; k++) { List<RationalComplex[]> Qv = new ArrayList<>(); for (int j = 0; j < 2; j++) { RationalComplex[] w = Qi.zeros(10); for (RationalComplex[] bv : L.vecs()) { z = lcg(z); long a = (z >> 16) % 7 - 3; z = lcg(z); long b = (z >> 16) % 7 - 3; w = Qi.add(w, Qi.scale(bv, new RationalComplex(R(a), R(b)))); } Qv.add(w); }
                Sp Q = sp(Qv); if (Q.dim() != 2) continue; nq++; Sp Ly = Session90Spectral.edgeOf(L, Q); if (Ly.dim() == 5 && Session91State.isotropic(Ly)) iso++; if (same(cap(L, Ly), cap(L, hperp(Q)))) a1++; } }
        t.row(6583, nv, trans, hp, nq, iso, a1, nq == a1 && nq == iso);
        RationalComplex[] px = Session89Cascade.refVertex(); List<RationalComplex[]> f = Session89Cascade.wittFrame(px); Sp Lx = Session88Clifford.Lof(px); int df = 0; for (int a = 0; a < 5; a++) for (int b = a + 1; b < 5; b++) { Sp Ly = Session90Spectral.edgeOf(Lx, sp(Arrays.asList(f.get(a), f.get(b)))); if (cap(Lx, Ly).dim() == 3 && Session91State.isotropic(Ly)) df++; }
        int sv = 0; for (int c = 0; c < cxs().size(); c++) for (int x = 0; x < cxs().get(c).V.size(); x++) { if (nbrs(c, x).isEmpty() || distinctN(c, x).size() != 1) continue; Sp Q = cap(L(c, x), hperp(distinctN(c, x).get(0))); Sp Ly = Session90Spectral.edgeOf(L(c, x), Q); if (cap(L(c, x), Ly).dim() == 3 && Session91State.isotropic(Ly)) sv++; }
        t.row(6584, df, sv, 0); t.row(6585, 0, 2);
        int mn = 99, mx = 0, inc = 0, reg = 0, tro = 0, nvv = 0; for (int c = 0; c < cxs().size(); c++) { int nn = cxs().get(c).V.size(); for (int x = 0; x < nn; x++) { if (nbrs(c, x).isEmpty()) continue; nvv++; int r = 1 + nbrs(c, x).size(); mn = Math.min(mn, r); mx = Math.max(mx, r); }
            for (int x = 0; x < nn; x++) for (int y = x + 1; y < nn; y++) { if (nbrs(c, x).isEmpty() || nbrs(c, y).isEmpty()) continue; Set<Integer> Rx = new HashSet<>(nbrs(c, x)), Ry = new HashSet<>(nbrs(c, y)); Rx.add(x); Ry.add(y); boolean adj = Rx.contains(y); if (adj) { inc++; tro++; } Rx.retainAll(Ry); if (!Rx.isEmpty()) reg++; } }
        t.row(6586, nvv, mn, mx, 1, 0); t.row(6587, inc, reg, tro, 0);
        int fm = 0; RationalMatrix ho = Session91Transport.holonomy91(Session89Local.EMPTY); for (int i = 0; i < ho.rows(); i++) if (ho.get(i, 0).equals(R(6611)) && ho.get(i, 3).equals(ho.get(i, 4)) && ho.get(i, 4).signum() > 0) fm++;
        t.row(6588, fm, Session89Cascade.historyClass(new long[]{1, 1, 1, 2}), 3); t.row(6590, 2);
        int ne = 0, se = 0; for (int c = 0; c < cxs().size(); c++) for (int[] ed : edges(c)) { ne++; EdgeT e = edge(c, ed[0], ed[1]); if (same(Session90Spectral.edgeOf(L(c, ed[0]), sp(e.qx)), L(c, ed[1]))) se++; } t.row(6592, ne, se);
        for (int d = 3; d <= 4; d++) { int nn = 0; int[] cl = new int[3]; for (long[] b : Session85Transition.multisets(d)) { nn++; cl[Session89Cascade.historyClass(b)]++; } t.row(6596, d, nn, cl[0], cl[1], cl[2]); }
        return t.matrix(); }); }
}
