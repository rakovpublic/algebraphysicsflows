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
 * Session 91 Block D (T6601-T6620): vertex-fibre transport on L, holonomy layers and Levi reduction.
 *
 * <p>Transport (PR-TRN91, {@link Session91Base}): Phi_xy(lambda) = id_N (+) lambda T_xy on L_x = N (+) Q_x, reverse Phi_yx(lambda) = Phi_xy(lambda)^-1 = id_N (+) lambda^-1 T_xy^-1.
 * Unitary representatives: |lambda_e|^2 = 1 / s_e (the U(1) torsor); lambda = 1 is the Gaussian-rational (non-unitary, conformal on Q) representative used for exact certificates.
 *
 * <p>Triangle expansion: for a triangle a -&gt; b -&gt; c -&gt; a the unitary holonomy is U(z) = sum_S W_S prod_{e in S} z_e s_e^(-1/2) (|z_e| = 1), with W_S the product of the Q-parts on the
 * edges in S and the N-parts elsewhere (exact Gaussian-rational matrices). tr U is a non-constant trigonometric polynomial iff tr W_S != 0 for some S != {}; then U(z) has infinite order for all z
 * outside a measure-zero set (finite-order traces form a countable set).
 *
 * <p>Levi certificate (Zariski): the set Z of lambda in (C*)^E for which the holonomy group has an invariant 2-plane is Zariski closed (projection along the compact Gr(2,5)); the unitary torus
 * prod {|lambda_e| = s_e^(-1/2)} is Zariski dense. If the holonomy algebra A at lambda = 1 has no invariant 2-plane, Z is proper and Z cap torus has measure zero: for almost all torsor
 * representatives there is no invariant 2-plane and hence (unitarity) no 3 + 2 split. "No invariant 2-plane at lambda = 1" is certified from the composition data of A: radical J (trace form,
 * Dickson), k = dim Z(A / J) simple components, sum d_i^2 = dim A / J; an invariant subspace has dimension equal to a sub-multiset sum of the composition-factor dimensions.
 */
public final class Session91Transport {
    private Session91Transport() {}

    /** Triangle classification codes. */
    static final int SCALAR_PHASE = 1, BLOCK_U2 = 2, MIXING = 3;
    static final class Tri { int cls, support; boolean traceNonConst, flatPositive, modulus; RationalComplex[][][] W = new RationalComplex[8][][]; }
    /** parts[i] = {N-part, Q-part} of the i-th traversal (ambient), base = h-orthogonal basis of the start fibre, q1 = Q-plane basis of the first edge at the start vertex, s = the three s_e. */
    static Tri triangle(RationalComplex[][][][] parts, List<RationalComplex[]> base, List<RationalComplex[]> q1, Rational[] s) { Tri t = new Tri(); int n = base.size();
        for (int S = 0; S < 8; S++) { RationalComplex[][] M = parts[0][S & 1]; M = Qi.mul(parts[1][(S >> 1) & 1], M); M = Qi.mul(parts[2][(S >> 2) & 1], M); t.W[S] = restrict(M, base, base); if (!Qi.isZero(t.W[S])) t.support |= 1 << S; if (S != 0 && !Qi.isZero(Qi.trace(t.W[S]))) t.traceNonConst = true; }
        if ((t.support & ~((1) | (1 << 7))) == 0) { RationalComplex[][] Pq = restrict(proj(q1), base, base);
            // scalar test: W_7 = c P_Q1 for one c
            RationalComplex cc = null; boolean scalar = true; for (int i = 0; i < n && scalar; i++) for (int j = 0; j < n; j++) { RationalComplex p = Pq[i][j], w = t.W[7][i][j]; if (Qi.isZero(p)) { if (!Qi.isZero(w)) { scalar = false; break; } continue; } RationalComplex r = w.divide(p); if (cc == null) cc = r; else if (!cc.equals(r)) { scalar = false; break; } }
            if (scalar && cc != null) { t.cls = SCALAR_PHASE; Rational prod = s[0].multiply(s[1]).multiply(s[2]); t.modulus = cc.normSquared().equals(prod); t.flatPositive = cc.imaginary.signum() == 0 && cc.real.signum() > 0 && cc.real.multiply(cc.real).equals(prod); } else t.cls = BLOCK_U2; }
        else t.cls = MIXING; return t; }

    static RationalComplex[][][][] triParts(int ci, int a, int b, int c) { return new RationalComplex[][][][]{parts(ci, a, b), parts(ci, b, c), parts(ci, c, a)}; }
    static Tri nativeTriangle(int ci, int[] tr) { int a = tr[0], b = tr[1], c = tr[2]; EdgeT e = edge(ci, Math.min(a, b), Math.max(a, b)); List<RationalComplex[]> q1 = a < b ? e.qx : e.qy;
        return triangle(triParts(ci, a, b, c), LB(ci, a), q1, new Rational[]{sOf(ci, a, b), sOf(ci, b, c), sOf(ci, c, a)}); }
    /** N planes of the two triangle edges at each vertex coincide (literal plane equality, S90 reading). */
    static boolean planeEqual(int ci, int[] tr) { for (int i = 0; i < 3; i++) { int a = tr[i], b = tr[(i + 1) % 3], c = tr[(i + 2) % 3]; if (!same(cap(L(ci, a), L(ci, b)), cap(L(ci, a), L(ci, c)))) return false; } return true; }

    // ================================================================== vertex transport
    /**
     * T6601-T6604, T6614, T6616 ({@code CCDRFinitePath.vertex-transport-91}). Input []. Over the 129 unordered native A1 edges (258 oriented traversals):
     * typing [6601, #edges, #pairing B invertible, #Segre identity q(w, Tw) = 0, #T*T = s id (s &gt; 0), #Phi(L_x) = L_y, #Phi = id on N, #reverse law Phi_yx Phi_xy = P_{L_x} (exact), #Phi(lambda)^-1 = Phi_N + lambda^-1 T^-1 at lambda = 1 + i,
     * #s a norm from Q(i) (Gaussian-rational unitary representative exists), #s not a norm];
     * S90 relation [16601, #edges with Q_y = sigma Q_x, #T proportional to the S90 intertwiner sigma o j on Q_x];
     * S+ lift [6602, #edges with Phi* Phi = P_N + s P_Q on L_x, #N-blocks with Hom_{u(3)}(N, N) of dimension 1 (scalar), lift code (1 = projective lift: compact SO(10) extension of the normalised Phi, Spin(10) lift up to sign, times the U(1) torsor)];
     * tests [6603, test id, #pass, #total, exact theorem (1) or finite check (0)] for the seven S90-type tests and six path tests;
     * comparison maps [6604, #triangles, #with literal plane equality at all vertices, #failing, #vertex incidences with unequal planes, #HERMITIAN_POLAR invertible, #LAMBDA2_LINE invertible, #PHI_INDUCED invertible at lambda = 1];
     * polar regression [6614, #oriented traversals with P_{Q_y}|Q_x = 0 (S90 Th 5)]; tau [6616, #DF-WITT constructed edges at the reference vertex, #rho(tau) maps L_x onto L_y, #rho(tau) = id on N, #rho(tau)|Q proportional to T (projectively equal)].
     */
    public static RationalMatrix vertexTransport91(RationalVector v) { noArg(ints(v, "vertex-transport-91 takes []"), "vertex-transport-91"); return Session77Base.cached("s91vt", () -> { Session69Certificates.Table t = table();
        int n = 0, pair = 0, segre = 0, tts = 0, img = 0, idN = 0, rev = 0, inv = 0, norm = 0, nonNorm = 0, sig = 0, s90 = 0, gram = 0; RationalComplex lam = new RationalComplex(R(1), R(1));
        for (int ci = 0; ci < cxs().size(); ci++) for (int[] ed : edges(ci)) { EdgeT e = edge(ci, ed[0], ed[1]); n++; if (e.pairingInvertible) pair++; if (e.segre) segre++; if (e.ttScalar) tts++; if (isNorm(e.s)) norm++; else nonNorm++;
            RationalComplex[][] P = Qi.add(e.PhiN, e.PhiQ); Sp Lx = L(ci, ed[0]), Ly = L(ci, ed[1]); if (same(image(P, Lx), Ly)) img++; boolean ok = true; for (RationalComplex[] x : e.nb) if (!Qi.equal(Qi.apply(P, x), x)) ok = false; if (ok) idN++;
            RationalComplex[][] R = Qi.add(e.RevN, e.RevQ); if (Qi.equal(Qi.mul(R, P), proj(LB(ci, ed[0])))) rev++;
            RationalComplex[][] Pl = Qi.add(e.PhiN, Qi.scale(e.PhiQ, lam)), Rl = Qi.add(e.RevN, Qi.scale(e.RevQ, ONE.divide(lam))); if (Qi.equal(Qi.mul(Rl, Pl), proj(LB(ci, ed[0])))) inv++;
            List<RationalComplex[]> sq = new ArrayList<>(); for (RationalComplex[] x : e.qx) sq.add(sg(x)); if (same(sp(sq), sp(e.qy))) sig++;
            RationalComplex[] t0 = Session90Transport.T(e.qx.get(0), e.qx.get(1), e.qx.get(0)), t1 = Session90Transport.T(e.qx.get(0), e.qx.get(1), e.qx.get(1)), m0 = Qi.apply(e.PhiQ, e.qx.get(0)), m1 = Qi.apply(e.PhiQ, e.qx.get(1));
            RationalComplex r = ratio(t0, m0); if (r != null && Qi.equal(Qi.scale(m1, r), t1)) s90++;
            RationalComplex[][] G = restrict(Qi.mul(Qi.adjoint(P), P), LB(ci, ed[0]), LB(ci, ed[0])), expect = Qi.add(restrict(proj(e.nb), LB(ci, ed[0]), LB(ci, ed[0])), Qi.scale(restrict(proj(e.qx), LB(ci, ed[0]), LB(ci, ed[0])), Qi.of(e.s))); if (Qi.equal(G, expect)) gram++; }
        t.row(6601, n, pair, segre, tts, img, idN, rev, inv, norm, nonNorm); t.row(16601, sig, s90); t.row(6602, gram, n, 1);
        // tests: 1 image, 2 complex-linear (by construction: Q(i)-linear matrices), 3 id on N, 4 Q_x -> Q_y, 5 Segre isotropy, 6 T*T scalar, 7 reverse law; path tests 8 identity, 9 reverse, 10 associativity, 11 composability, 12 phase bookkeeping, 13 triangle definedness
        int qq = 0; for (int ci = 0; ci < cxs().size(); ci++) for (int[] ed : edges(ci)) { EdgeT e = edge(ci, ed[0], ed[1]); boolean ok = true; for (RationalComplex[] x : e.qx) if (!Session88Clifford.inSpan(sp(e.qy), Qi.apply(e.PhiQ, x))) ok = false; if (ok) qq++; }
        int tri = 0, triDef = 0, assoc = 0, ident = 0, comp = 0; for (int ci = 0; ci < cxs().size(); ci++) for (int[] tr : cxs().get(ci).tri) { tri++; RationalComplex[][] A = phi(ci, tr[0], tr[1]), B = phi(ci, tr[1], tr[2]), C = phi(ci, tr[2], tr[0]);
            if (Qi.equal(Qi.mul(C, Qi.mul(B, A)), Qi.mul(Qi.mul(C, B), A))) assoc++; try { restrict(Qi.mul(C, Qi.mul(B, A)), LB(ci, tr[0]), LB(ci, tr[0])); triDef++; comp++; } catch (RuntimeException ex) { }
            if (Qi.equal(Qi.mul(proj(LB(ci, tr[1])), A), A)) ident++; }
        t.row(6603, 1, img, n, 1); t.row(6603, 2, n, n, 1); t.row(6603, 3, idN, n, 1); t.row(6603, 4, qq, n, 1); t.row(6603, 5, segre, n, 1); t.row(6603, 6, tts, n, 1); t.row(6603, 7, rev, n, 1);
        t.row(6603, 8, ident, tri, 1); t.row(6603, 9, rev, n, 1); t.row(6603, 10, assoc, tri, 1); t.row(6603, 11, comp, tri, 1); t.row(6603, 12, inv, n, 1); t.row(6603, 13, triDef, tri, 1);
        // comparison maps on triangles failing literal plane equality
        int eq = 0, fail = 0, inc = 0, pol = 0, l2 = 0, ind = 0; for (int ci = 0; ci < cxs().size(); ci++) for (int[] tr : cxs().get(ci).tri) { if (planeEqual(ci, tr)) { eq++; continue; } fail++;
            for (int i = 0; i < 3; i++) { int a = tr[i], b = tr[(i + 1) % 3], c = tr[(i + 2) % 3]; Sp N1 = cap(L(ci, a), L(ci, b)), N2 = cap(L(ci, a), L(ci, c)); if (same(N1, N2)) continue; inc++;
                List<RationalComplex[]> Q1 = hgs(cap(L(ci, a), hperp(N1)).vecs()), Q2 = hgs(cap(L(ci, a), hperp(N2)).vecs()); RationalComplex[][] Pm = Session90Transport.projMatrix(Q2, Q1); RationalComplex d = Session88Clifford.det(Pm);
                if (!Qi.isZero(d)) { pol++; l2++; } RationalComplex[][] H = Qi.mul(phi(ci, c, a), Qi.mul(phi(ci, b, c), phi(ci, a, b))); List<RationalComplex[]> im = new ArrayList<>(); for (RationalComplex[] x : Q1) im.add(Qi.apply(H, x));
                RationalComplex[][] Pi = Session90Transport.projMatrix(Q2, im); if (!Qi.isZero(Session88Clifford.det(Pi))) ind++; } }
        t.row(6604, tri, eq, fail, inc, pol, l2, ind);
        int polar = 0; for (int ci = 0; ci < cxs().size(); ci++) for (int[] ed : edges(ci)) { EdgeT e = edge(ci, ed[0], ed[1]); boolean z = true; for (RationalComplex[] a : e.qx) for (RationalComplex[] b : e.qy) if (!Qi.isZero(h(a, b))) z = false; if (z) polar += 2; }
        t.row(6614, polar);
        // fold reflection tau = gamma(m) gamma(n) at the reference vertex: vector action rho(tau) = R_m R_n
        RationalComplex[] px = Session89Cascade.refVertex(); List<RationalComplex[]> f = Session89Cascade.wittFrame(px); Sp Lx = Session88Clifford.Lof(px); int np = 0, maps = 0, onN = 0, prop = 0;
        for (int a = 0; a < 5; a++) for (int b = a + 1; b < 5; b++) { np++; RationalComplex[] m = Session89Cascade.dfWitt(f, a), nn = Session89Cascade.dfWitt(f, b); RationalComplex[][] rho = Qi.mul(refl(m), refl(nn)); Sp Ly = Session88Clifford.Lof(Session89Cascade.construct(px, a, b)[1]);
            if (same(image(rho, Lx), Ly)) maps++; EdgeT e = buildFrom(Lx, Ly); boolean id = true; for (RationalComplex[] x : e.nb) if (!Qi.equal(Qi.apply(rho, x), x)) id = false; if (id) onN++;
            RationalComplex[] r0 = Qi.apply(rho, e.qx.get(0)), r1 = Qi.apply(rho, e.qx.get(1)), t0 = Qi.apply(e.PhiQ, e.qx.get(0)), t1 = Qi.apply(e.PhiQ, e.qx.get(1)); RationalComplex r = ratio(r0, t0); if (r != null && Qi.equal(Qi.scale(t1, r), r1)) prop++; }
        t.row(6616, np, maps, onN, prop); return t.matrix(); }); }

    static RationalComplex[][] refl(RationalComplex[] m) { RationalComplex qm = q(m, m); RationalComplex[][] R = Qi.identity(10); for (int i = 0; i < 10; i++) for (int j = 0; j < 10; j++) { RationalComplex[] ej = Qi.unit(10, j); RationalComplex c = q(m, ej).multiply(Qi.of(R(2))).divide(qm); R[i][j] = R[i][j].subtract(c.multiply(m[i])); } return R; }
    /** a = r b for a scalar r (null if not proportional or b = 0). */
    static RationalComplex ratio(RationalComplex[] a, RationalComplex[] b) { RationalComplex r = null; for (int i = 0; i < a.length; i++) { if (Qi.isZero(b[i])) { if (!Qi.isZero(a[i])) return null; continue; } RationalComplex x = a[i].divide(b[i]); if (r == null) r = x; else if (!r.equals(x)) return null; } return r; }
    /** s &gt; 0 is a norm from Q(i) iff every prime = 3 mod 4 divides numerator and denominator to even total exponent. */
    static boolean isNorm(Rational s) { if (s.signum() <= 0) return false; for (java.math.BigInteger x : new java.math.BigInteger[]{s.numerator(), s.denominator()}) { long v = x.longValueExact(); for (long p = 2; p * p <= v; p++) { int e = 0; while (v % p == 0) { v /= p; e++; } if (p % 4 == 3 && e % 2 == 1) return false; } if (v > 1 && v % 4 == 3) return false; } return true; }

    // ================================================================== holonomy (native complex)
    static final class Comp { int ci, root, V, E, b1, dimA, rad, k, cands, cands2, comm, centre, gens, gDim, gRad, gK, gCands, gCands2, sDim, sRad, sK, sCands, sCands2, explicitQ, verdict; boolean section; }
    static final int RED_ALL = 1, IRR_AE = 2, UNDECIDED = 0, RED_SS = 4;
    private static List<Comp> COMPS;
    static boolean invariant(List<RationalComplex[][]> mats, List<RationalComplex[]> W) { Sp S = span(W.get(0).length, W); for (RationalComplex[][] M : mats) for (RationalComplex[] w : W) if (!Session88Clifford.inSpan(S, Qi.apply(M, w))) return false; return true; }
    static synchronized List<Comp> comps() { if (COMPS != null) return COMPS; List<Comp> o = new ArrayList<>(); for (int ci = 0; ci < cxs().size(); ci++) { if (edges(ci).isEmpty()) continue; Forest f = forest(ci);
            for (int r : f.roots) { Comp c = new Comp(); c.ci = ci; c.root = r; Set<Integer> vs = new TreeSet<>(); for (Map.Entry<Integer, Integer> en : f.root.entrySet()) if (en.getValue() == r) vs.add(en.getKey()); c.V = vs.size(); for (int[] e : edges(ci)) if (vs.contains(e[0])) c.E++; c.b1 = c.E - c.V + 1;
                List<RationalComplex[][]> gens = new ArrayList<>(), gg = new ArrayList<>(); for (int[] e : f.nonTree) if (vs.contains(e[0])) { gens.add(cycleHolAt(f, e[0], e[1], false)); gg.add(cycleHolAt(f, e[0], e[1], true)); } c.gens = gens.size();
                int[] st = structure(algebra(gens, 5)); c.dimA = st[0]; c.rad = st[1]; c.k = st[2]; int[] cc = compositionCandidates(c.k, c.dimA - c.rad, 5, 2); c.cands = cc[0]; c.cands2 = cc[1];
                int[] sg2 = structure(algebra(gg, 5)); c.gDim = sg2[0]; c.gRad = sg2[1]; c.gK = sg2[2]; int[] gc = compositionCandidates(c.gK, c.gDim - c.gRad, 5, 2); c.gCands = gc[0]; c.gCands2 = gc[1];
                List<RationalComplex[][]> sat = saturated(f, r); int[] ss = structure(algebra(sat, 5)); c.sDim = ss[0]; c.sRad = ss[1]; c.sK = ss[2]; int[] sc2 = compositionCandidates(c.sK, c.sDim - c.sRad, 5, 2); c.sCands = sc2[0]; c.sCands2 = sc2[1];
                for (int y : nbrs(ci, r)) { EdgeT e = edge(ci, Math.min(r, y), Math.max(r, y)); List<RationalComplex[]> Q = r < y ? e.qx : e.qy; List<RationalComplex[]> Qc = new ArrayList<>(); for (RationalComplex[] w : Q) Qc.add(coords(LB(ci, r), w)); if (invariant(sat, Qc)) { c.explicitQ++; } }
                int[] cm = commutant(gg, 5); c.comm = cm[0]; c.centre = cm[1]; c.section = true; for (int x : vs) if (distinctN(ci, x).size() != 1) c.section = false;
                c.verdict = c.b1 == 0 || c.explicitQ > 0 ? RED_ALL : (c.sRad == 0 && c.sCands > 0 && c.sCands2 == c.sCands) ? RED_SS : c.gCands2 == 0 ? IRR_AE : UNDECIDED; o.add(c); } }
        COMPS = o; return o; }

    /**
     * T6605-T6613 ({@code CCDRFinitePath.holonomy-91}). Input []. Triangles [6605, ci, a, b, c, class (1 SCALAR_PHASE, 2 BLOCK_U2, 3 MIXING), support bitmask of the W_S, trace non-constant in the phases (1/0),
     * |c|^2 = s_1 s_2 s_3 for SCALAR_PHASE (1/0), identity under the positive-real unitary normalisation (1/0), literal plane equality (1/0)];
     * summary [16605, #triangles, #SCALAR_PHASE, #BLOCK_U2, #MIXING, #trace non-constant, #identity under positive-real normalisation];
     * cycle basis [6606, ci, root, V, E, b_1, #generators, dim A (lambda = 1), dim J(A), k simple components, #composition candidates, #candidates admitting an invariant 2-plane, commutant dim, centre dim, native Q-section (single N at every vertex) (1/0)];
     * graph [16606, V, E, C, b_1 = E - V + C, #triangles, rank of the triangle boundary vectors (independent triangles), #redundant triangles];
     * group layers [6607, full group infinite for a.e. representative (#components with a trace-non-constant triangle), central phase kernel present (#SCALAR_PHASE triangles), permutation image defined on the native complex (0: no Witt frame at 79/81 vertices)];
     * phase independence [6608, #components whose holonomy algebra at lambda = 1 is phase-sensitive (some triangle trace non-constant)];
     * generic and saturated algebras [36606, ci, root, dim A(lambda_0), dim J, k, #candidates, #admitting a 2-plane, dim A_sat, dim J_sat, k_sat, #A_sat candidates, #A_sat candidates admitting a 2-plane, #root Q-planes invariant under A_sat (all representatives), component verdict (1 REDUCIBLE for all representatives by an explicit native Q-plane or b_1 = 0, 4 REDUCIBLE for all representatives by semisimplicity of A_sat (an invariant 2-plane exists; not a Q-plane), 2 IRREDUCIBLE for a.e. representative, 0 undecided)];\n     * Levi [6609, class A verdict, class B verdict, class C (3 = extra structure, not native), #irreducible witnesses, #reducible components, #undecided] with codes 1 LEVI_REDUCIBLE[section] on all components, 2 LEVI_IRREDUCIBLE[witness] (a.e. representative), 0 undecided;
     * Levi witnesses [16609, ci, root] for components with no invariant 2-plane at lambda = 1; reducible components [26609, ci, root, native section (1/0), #invariant root Q-planes, tree component (1/0), verdict code]; undecided [46609, ci, root];
     * star relation [6611, ci, frame vertex, #cycle generators at the frame vertex mapping star lines to star lines, #generators];
     * which U(1) [6613, #oriented traversals, #with X_y preserving L_x, #with compression P_{L_x} X_y|L_x = i (P_N - P_Q), coefficient of X_x in i P_Q (num, den), coefficient of Y = i (3 P_Q - 2 P_N) (num, den), central in u(5)_x (0)].
     */
    public static RationalMatrix holonomy91(RationalVector v) { noArg(ints(v, "holonomy-91 takes []"), "holonomy-91"); return Session77Base.cached("s91ho", () -> { Session69Certificates.Table t = table();
        int nt = 0, sc = 0, bl = 0, mx = 0, nc = 0, fp = 0; Set<String> sensitive = new HashSet<>();
        for (int ci = 0; ci < cxs().size(); ci++) for (int[] tr : cxs().get(ci).tri) { Tri r = nativeTriangle(ci, tr); nt++; if (r.cls == SCALAR_PHASE) sc++; else if (r.cls == BLOCK_U2) bl++; else mx++; if (r.traceNonConst) { nc++; sensitive.add(ci + ":" + forest(ci).root.get(tr[0])); } if (r.flatPositive) fp++;
            t.row(6605, ci, tr[0], tr[1], tr[2], r.cls, r.support, r.traceNonConst, r.modulus, r.flatPositive, planeEqual(ci, tr)); }
        t.row(16605, nt, sc, bl, mx, nc, fp);
        int V = 0, E = 0, C = 0; List<Comp> cs = comps(); for (Comp c : cs) { t.row(6606, c.ci, c.root, c.V, c.E, c.b1, c.gens, c.dimA, c.rad, c.k, c.cands, c.cands2, c.comm, c.centre, c.section); t.row(36606, c.ci, c.root, c.gDim, c.gRad, c.gK, c.gCands, c.gCands2, c.sDim, c.sRad, c.sK, c.sCands, c.sCands2, c.explicitQ, c.verdict); V += c.V; E += c.E; C++; }
        List<Rational[]> rows = new ArrayList<>(); int cols = 0; Map<String, Integer> eidx = new HashMap<>(); for (int ci = 0; ci < cxs().size(); ci++) for (int[] e : edges(ci)) eidx.put(ci + ":" + e[0] + ":" + e[1], cols++);
        for (int ci = 0; ci < cxs().size(); ci++) for (int[] tr : cxs().get(ci).tri) { Rational[] r = new Rational[cols]; Arrays.fill(r, Rational.ZERO); for (int i = 0; i < 3; i++) { int a = tr[i], b = tr[(i + 1) % 3]; int k = eidx.get(ci + ":" + Math.min(a, b) + ":" + Math.max(a, b)); r[k] = r[k].add(R(a < b ? 1 : -1)); } rows.add(r); }
        int rk = rankRows(rows, cols); t.row(16606, V, E, C, E - V + C, nt, rk, nt - rk);
        t.row(6607, sensitive.size(), sc, 0); t.row(6608, sensitive.size());
        int irr = 0, red = 0, und = 0; for (Comp c : cs) { if (c.verdict == IRR_AE) { irr++; t.row(16609, c.ci, c.root); } else if (c.verdict == RED_ALL || c.verdict == RED_SS) { red++; t.row(26609, c.ci, c.root, c.section, c.explicitQ, c.b1 == 0, c.verdict); } else { und++; t.row(46609, c.ci, c.root); } }
        int clsB = irr > 0 ? 2 : und > 0 ? 0 : 1; t.row(6609, clsB, clsB, 3, irr, red, und);
        // star relation at the frame vertices (frame determined by the star)
        for (int ci = 0; ci < cxs().size(); ci++) { if (edges(ci).isEmpty()) continue; Forest f = forest(ci); for (int x : new TreeSet<>(f.root.keySet())) { List<Sp> lines = starLines(ci, x); if (lines.isEmpty() || !f.roots.contains(x)) continue; int ok = 0, g = 0;
                for (int[] e : f.nonTree) { if (!f.root.get(e[0]).equals(x)) continue; g++; List<Integer> pa = rootPath(f, e[0]), pb = rootPath(f, e[1]); List<Integer> loop = new ArrayList<>(pa); loop.add(e[1]); List<Integer> back = new ArrayList<>(pb); Collections.reverse(back); for (int i = 1; i < back.size(); i++) loop.add(back.get(i));
                    RationalComplex[][] G = along(ci, loop); boolean perm = true; for (Sp l : lines) { Sp im = image(G, l); boolean hit = false; for (Sp m : lines) if (same(im, m)) hit = true; if (!hit) perm = false; } if (perm) ok++; }
                t.row(6611, ci, x, ok, g); } }
        // which U(1): X_y on L_x (preserves L_x iff Q_x lies in sigma L_y); compression P_{L_x} X_y |L_x compared with i (P_N - P_Q)
        int xy = 0, xyc = 0, nOr = 0; for (int ci = 0; ci < cxs().size(); ci++) for (int[] ed : edges(ci)) for (int dir = 0; dir < 2; dir++) { nOr++; int x = dir == 0 ? ed[0] : ed[1], y = dir == 0 ? ed[1] : ed[0]; EdgeT e = edge(ci, ed[0], ed[1]); List<RationalComplex[]> qx = dir == 0 ? e.qx : e.qy;
            RationalComplex[][] Xy = centreX(L(ci, y)); if (same(image(Xy, L(ci, x)), L(ci, x))) xy++; RationalComplex[][] lhs = compress(Xy, LB(ci, x), LB(ci, x)), rhs = Qi.scale(Qi.sub(restrict(proj(e.nb), LB(ci, x), LB(ci, x)), restrict(proj(qx), LB(ci, x), LB(ci, x))), Qi.I); if (Qi.equal(lhs, rhs)) xyc++; }
        // i P_Q = a (i id) + b i (3 P_Q - 2 P_N): on Q: 1 = a + 3b, on N: 0 = a - 2b  =>  b = 1/5, a = 2/5
        Rational b = R(1, 5), a = R(2, 5); need(a.add(b.multiply(R(3))).equals(Rational.ONE) && a.subtract(b.multiply(R(2))).signum() == 0, "U(1) decomposition"); t.row(6613, nOr, xy, xyc, a, b, 0); return t.matrix(); }); }
    /** Centre element X_L = i on L, -i on sigma L (ambient). */
    static RationalComplex[][] centreX(Sp L) { List<RationalComplex[]> src = new ArrayList<>(), img = new ArrayList<>(); for (RationalComplex[] v : L.vecs()) { src.add(v); img.add(Qi.scale(v, Qi.I)); } for (RationalComplex[] v : L.vecs()) { src.add(sg(v)); img.add(Qi.scale(sg(v), Qi.I.negate())); }
        return Qi.mul(Qi.columns(img, 10), Session88Clifford.inverse(Qi.columns(src, 10))); }

    // ================================================================== Fock 16-label model
    static Sp fockL(int S) { List<RationalComplex[]> o = new ArrayList<>(); for (int a = 0; a < 5; a++) o.add(Qi.unit(10, ((S >> a) & 1) == 1 ? a + 5 : a)); return sp(o); }
    static List<Integer> fockLabels() { List<Integer> o = new ArrayList<>(); for (int S = 0; S < 32; S++) if (Integer.bitCount(S) % 2 == 0) o.add(S); return o; }
    static List<RationalComplex[]> fockBasis(int S) { List<RationalComplex[]> o = new ArrayList<>(); for (int a = 0; a < 5; a++) o.add(Qi.unit(10, ((S >> a) & 1) == 1 ? a + 5 : a)); return o; }
    private static final Map<String, EdgeT> FC = new HashMap<>();
    static synchronized RationalComplex[][][] fockParts(int u, int w) { int a = Math.min(u, w), b = Math.max(u, w); EdgeT e = FC.computeIfAbsent(a + ":" + b, k -> buildFrom(fockL(a), fockL(b))); return u < w ? new RationalComplex[][][]{e.PhiN, e.PhiQ} : new RationalComplex[][][]{e.RevN, e.RevQ}; }
    static RationalComplex[][] fockPhi(int u, int w) { RationalComplex[][][] p = fockParts(u, w); return Qi.add(p[0], p[1]); }
    static boolean fockAdj(int S, int T) { return Integer.bitCount(S ^ T) == 2; }
    static boolean monomial(RationalComplex[][] M) { for (int j = 0; j < M[0].length; j++) { int nz = 0; for (RationalComplex[] r : M) if (!Qi.isZero(r[j])) nz++; if (nz > 1) return false; } return true; }

    /**
     * T6607, T6608 ({@code CCDRFinitePath.fock-holonomy-91}). Input []. 16-label Fock model (labels = even subsets S of {0..4}, L_S = span(e_{a+5} : a in S; e_a : a not in S), edges |S xor S'| = 2), same Segre transport rule:
     * model [6607, #labels, #edges, #triangles, b_1, #edges with s = 1, #parts monomial in the Witt bases (of 2 x #oriented traversals)];
     * group [16607, #cycle generators at the empty label, group order (closure, capped at 4000), #elements with all entries in {0, 1, -1}, permutation image order, kernel order (sign changes), #kernel elements with an even number of -1, order 1920 with even kernel (1/0), #elements with an even number of -1 (standard W(D_5) character), #elements with (-1)^{#-1} = sgn(permutation) (twisted character)];
     * triangle (0, {0,1}, {0,2}) [26607, row, entries real parts of row (5), imaginary parts all zero (1/0)];
     * phase layers [6608, #Fock triangles, #trace non-constant (infinite order for a.e. phases), permutation image phase-independent (all parts monomial) (1/0)].
     */
    public static RationalMatrix fockHolonomy91(RationalVector v) { noArg(ints(v, "fock-holonomy-91 takes []"), "fock-holonomy-91"); return Session77Base.cached("s91fh", () -> { Session69Certificates.Table t = table(); List<Integer> lab = fockLabels();
        int ne = 0, s1 = 0, mono = 0, ntri = 0; for (int i = 0; i < lab.size(); i++) for (int j = i + 1; j < lab.size(); j++) { int S = lab.get(i), T = lab.get(j); if (!fockAdj(S, T)) continue; ne++; fockParts(S, T);
            EdgeT ed = FC.get(Math.min(S, T) + ":" + Math.max(S, T)); if (ed.s.equals(Rational.ONE)) s1++; for (int d = 0; d < 2; d++) { RationalComplex[][][] p = fockParts(d == 0 ? S : T, d == 0 ? T : S); List<RationalComplex[]> src = fockBasis(d == 0 ? S : T), dst = fockBasis(d == 0 ? T : S);
                if (monomial(restrict(p[0], src, dst)) && monomial(restrict(p[1], src, dst))) mono++; } }
        List<int[]> tris = new ArrayList<>(); for (int i = 0; i < lab.size(); i++) for (int j = i + 1; j < lab.size(); j++) for (int k = j + 1; k < lab.size(); k++) { int a = lab.get(i), b = lab.get(j), c = lab.get(k); if (fockAdj(a, b) && fockAdj(b, c) && fockAdj(a, c)) tris.add(new int[]{a, b, c}); }
        ntri = tris.size(); t.row(6607, lab.size(), ne, ntri, ne - lab.size() + 1, s1, mono);
        // BFS tree from the empty label, cycle generators
        Map<Integer, Integer> par = new HashMap<>(); Deque<Integer> dq = new ArrayDeque<>(); dq.add(0); par.put(0, -1); List<int[]> treeE = new ArrayList<>(); while (!dq.isEmpty()) { int u = dq.poll(); for (int w : lab) if (fockAdj(u, w) && !par.containsKey(w)) { par.put(w, u); treeE.add(new int[]{u, w}); dq.add(w); } }
        List<RationalComplex[][]> gens = new ArrayList<>(); List<RationalComplex[]> base = fockBasis(0); for (int i = 0; i < lab.size(); i++) for (int j = i + 1; j < lab.size(); j++) { int a = lab.get(i), b = lab.get(j); if (!fockAdj(a, b) || par.get(b) == a || par.get(a) == b) continue;
            List<Integer> pa = fpath(par, a), pb = fpath(par, b); List<Integer> loop = new ArrayList<>(pa); loop.add(b); List<Integer> back = new ArrayList<>(pb); Collections.reverse(back); for (int k = 1; k < back.size(); k++) loop.add(back.get(k));
            RationalComplex[][] G = null; for (int k = 0; k + 1 < loop.size(); k++) { RationalComplex[][] P = fockPhi(loop.get(k), loop.get(k + 1)); G = G == null ? P : Qi.mul(P, G); } gens.add(restrict(G, base, base)); }
        Map<String, RationalComplex[][]> grp = new LinkedHashMap<>(); Deque<RationalComplex[][]> q = new ArrayDeque<>(); RationalComplex[][] I = Qi.identity(5); grp.put(Arrays.deepToString(I), I); q.add(I);
        while (!q.isEmpty() && grp.size() <= 4000) { RationalComplex[][] g = q.poll(); for (RationalComplex[][] x : gens) { RationalComplex[][] p = Qi.mul(x, g); String k = Arrays.deepToString(p); if (!grp.containsKey(k)) { grp.put(k, p); q.add(p); } } }
        int unit = 0, kern = 0, even = 0, evenAll = 0, twisted = 0; Set<String> permImg = new HashSet<>(); for (RationalComplex[][] g : grp.values()) { boolean u = true; int[] pi = new int[5]; int neg = 0; for (int j = 0; j < 5; j++) for (int i = 0; i < 5; i++) { RationalComplex z = g[i][j]; if (Qi.isZero(z)) continue; pi[j] = i; if (z.equals(ONE)) { } else if (z.equals(ONE.negate())) neg++; else u = false; }
            if (u) unit++; permImg.add(Arrays.toString(pi)); if (neg % 2 == 0) evenAll++; if ((neg % 2 == 0) == (permSign(pi) == 1)) twisted++; boolean id = true; for (int j = 0; j < 5; j++) if (pi[j] != j) id = false; if (id) { kern++; if (neg % 2 == 0) even++; } }
        int order = grp.size(); t.row(16607, gens.size(), order, unit, permImg.size(), kern, even, order == 1920 && even == kern, evenAll, twisted);
        int a = 0, b = 3, c = 5; RationalComplex[][] Hm = restrict(Qi.mul(fockPhi(c, a), Qi.mul(fockPhi(b, c), fockPhi(a, b))), base, base); boolean realM = true; for (RationalComplex[] r : Hm) for (RationalComplex z : r) if (z.imaginary.signum() != 0) realM = false;
        for (int i = 0; i < 5; i++) t.row(26607, i, Hm[i][0].real, Hm[i][1].real, Hm[i][2].real, Hm[i][3].real, Hm[i][4].real, realM);
        int nc = 0; for (int[] tr : tris) { RationalComplex[][][][] parts = {fockParts(tr[0], tr[1]), fockParts(tr[1], tr[2]), fockParts(tr[2], tr[0])}; EdgeT e = FC.get(Math.min(tr[0], tr[1]) + ":" + Math.max(tr[0], tr[1])); List<RationalComplex[]> q1 = tr[0] < tr[1] ? e.qx : e.qy;
            Tri r = triangle(parts, fockBasis(tr[0]), q1, new Rational[]{Rational.ONE, Rational.ONE, Rational.ONE}); if (r.traceNonConst) nc++; }
        t.row(6608, ntri, nc, mono == 2 * ne); return t.matrix(); }); }
    static int permSign(int[] p) { int s = 1; boolean[] seen = new boolean[p.length]; for (int i = 0; i < p.length; i++) { if (seen[i]) continue; int len = 0, j = i; while (!seen[j]) { seen[j] = true; j = p[j]; len++; } if (len % 2 == 0) s = -s; } return s; }
    static List<Integer> fpath(Map<Integer, Integer> par, int x) { LinkedList<Integer> p = new LinkedList<>(); int u = x; p.addFirst(u); while (par.get(u) != -1) { u = par.get(u); p.addFirst(u); } return p; }

    // ================================================================== gauge residual and X_GAUGE terminal
    /**
     * T6610, T6612, T6617-T6619 ({@code CCDRFinitePath.gauge-residual-91}). Input []. Abelian residual [6617, #edges, edgewise unitary representative exists (symbolic: lambda = s^(-1/2)) #edges,
     * #edges with a Gaussian-rational unitary representative (s a norm), set-theoretic selection over all edges exists (1), reverse-compatible selection exists (1: reverse := inverse),
     * path-compatible (flat) selection established (0 = not established; flat representatives lie in a measure-zero real-algebraic subset on witness components), canonical / equivariant section (0)];
     * non-abelian residual [6618, #oriented edges with edge stabiliser {A : A N in N, A Q in Q} of complex dimension 13 (u(3) + u(2)), native supplies (1 = identification Phi up to the U(1) torsor), extra structure (1 = G_SM-valued links)];
     * global residual [16618, ci, root, commutant dim of the lambda = 1 holonomy, centre dim];
     * unification [6610, direction 1 coherent Q-section =&gt; holonomy-invariant 2-plane (1 lemma), direction 2 invariant 2-plane =&gt; coherent section (1 lemma), #components with neither (no invariant 2-plane at lambda = 1)];
     * curvature [6612, #triangles flat for every representative (0 unless W_S = 0 for S != {} and W_0 = I), #flat under the positive-real normalisation, #representative-dependent (trace non-constant)];
     * verdict [6619, code (1 CONNECTION_CANDIDATE, 2 LINK_TORSOR, 3 RESIDUAL_UNIFIED, 4 CONNECTION_NO_GO_SCOPED, 5 BLOCKED), #witness components].
     */
    public static RationalMatrix gaugeResidual91(RationalVector v) { noArg(ints(v, "gauge-residual-91 takes []"), "gauge-residual-91"); return Session77Base.cached("s91gr", () -> { Session69Certificates.Table t = table();
        int n = 0, nrm = 0, st13 = 0; for (int ci = 0; ci < cxs().size(); ci++) for (int[] ed : edges(ci)) { EdgeT e = edge(ci, ed[0], ed[1]); n++; if (isNorm(e.s)) nrm++;
            for (int d = 0; d < 2; d++) { int x = d == 0 ? ed[0] : ed[1]; List<RationalComplex[]> qx = d == 0 ? e.qx : e.qy; List<RationalComplex[][]> P = Arrays.asList(restrict(proj(e.nb), LB(ci, x), LB(ci, x)), restrict(proj(qx), LB(ci, x), LB(ci, x))); if (commutant(P, 5)[0] == 13) st13++; } }
        t.row(6617, n, n, nrm, 1, 1, 0, 0); t.row(6618, st13, 1, 1); int wit = 0; for (Comp c : comps()) { t.row(16618, c.ci, c.root, c.comm, c.centre); if (c.verdict == IRR_AE) wit++; }
        t.row(6610, 1, 1, wit); int flatAll = 0, fp = 0, dep = 0; for (int ci = 0; ci < cxs().size(); ci++) for (int[] tr : cxs().get(ci).tri) { Tri r = nativeTriangle(ci, tr); if (r.support == 1 && Qi.equal(r.W[0], Qi.identity(5))) flatAll++; if (r.flatPositive) fp++; if (r.traceNonConst) dep++; }
        t.row(6612, flatAll, fp, dep); t.row(6619, wit > 0 ? 4 : 2, wit); return t.matrix(); }); }
}
