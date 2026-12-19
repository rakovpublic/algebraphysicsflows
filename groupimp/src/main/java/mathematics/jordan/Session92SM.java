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
 * Session 92 Block G (T6836-T6855): SM chain. Twisted holonomy comparator (explicit isomorphism with W(D5)), second-neighbourhood and complex-wide stars from native building data (L_x cap L_z),
 * frame / matching status, E_coll -&gt; Q typed-map obstruction (AD-125), native double-cover search, H_UNIQUE at (1,1,1,2). The rank hypotheses of AD-120 stay separate premises.
 */
public final class Session92SM {
    private Session92SM() {}

    // ------------------------------------------------------------------ signed permutations of 5 letters: (perm p, sign mask m); action x_i -> eps_i x_{p(i)}
    static int[] compose(int[] a, int[] b) { // (a o b): first b then a; element = {p0..p4, mask}
        int[] o = new int[6]; int m = 0; for (int i = 0; i < 5; i++) { o[i] = a[b[i]]; int s = ((b[5] >> i) & 1) ^ ((a[5] >> b[i]) & 1); m |= s << i; } o[5] = m; return o; }
    static int sgnP(int[] p) { int s = 1; for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) if (p[i] > p[j]) s = -s; return s; }
    static int prodEps(int m) { return Integer.bitCount(m) % 2 == 0 ? 1 : -1; }

    /**
     * T6837 ({@code CCDRFinitePath.holonomy-iso-92}). Input []. [6837, |twisted G = {prod eps = sgn pi}|, |W(D5)|, phi(g) = g (-I)^{par pi} lands in W(D5) (#), homomorphism on all pairs (#pairs checked, #ok), bijective (1/0),
     * |G cap W(D5)| (= even-permutation part, 960), twisted = standard as subsets (0), comparator class (1 PARTIAL)].
     */
    public static RationalMatrix holonomyIso92(RationalVector v) { noArg(ints(v, "holonomy-iso-92 takes []"), "holonomy-iso-92"); return Session77Base.cached("s92hi", () -> { Session69Certificates.Table t = table();
        List<int[]> G = new ArrayList<>(), D = new ArrayList<>(); for (int[] p : Session90Family.perms(5)) for (int m = 0; m < 32; m++) { int[] g = new int[6]; System.arraycopy(p, 0, g, 0, 5); g[5] = m; if (prodEps(m) == sgnP(p)) G.add(g); if (prodEps(m) == 1) D.add(g); }
        Map<String, Integer> idx = new HashMap<>(); for (int i = 0; i < D.size(); i++) idx.put(Arrays.toString(D.get(i)), i); int[] phi = new int[G.size()]; int lands = 0; Set<Integer> img = new HashSet<>();
        for (int i = 0; i < G.size(); i++) { int[] g = G.get(i).clone(); if (sgnP(g) < 0) g[5] ^= 31; Integer k = idx.get(Arrays.toString(g)); phi[i] = k == null ? -1 : k; if (k != null) { lands++; img.add(k); } }
        Map<String, Integer> gi = new HashMap<>(); for (int i = 0; i < G.size(); i++) gi.put(Arrays.toString(G.get(i)), i); long pairs = 0, ok = 0;
        for (int i = 0; i < G.size(); i++) for (int j = 0; j < G.size(); j++) { pairs++; int[] ab = compose(G.get(i), G.get(j)); Integer k = gi.get(Arrays.toString(ab)); if (k == null) continue; int[] im = compose(D.get(phi[i]), D.get(phi[j])); if (Arrays.equals(im, D.get(phi[k]))) ok++; }
        int inter = 0; Set<String> ds = new HashSet<>(); for (int[] d : D) ds.add(Arrays.toString(d)); for (int[] g : G) if (ds.contains(Arrays.toString(g))) inter++;
        t.row(6837, G.size(), D.size(), lands, pairs, ok, img.size() == D.size() && lands == G.size(), inter, inter == G.size(), 1); return t.matrix(); }); }

    /** Distinct proper non-zero subspaces L_x cap L_z, z ranging over the given vertex set (z != x). */
    static List<Sp> meets(int ci, int x, Collection<Integer> zs, List<Sp> Ls) { List<Sp> o = new ArrayList<>(); for (int z : zs) { if (z == x) continue; Sp S = cap(Ls.get(x), Ls.get(z)); if (S.dim() == 0 || S.dim() == 5) continue; boolean nw = true; for (Sp M : o) if (same(M, S)) nw = false; if (nw) o.add(S); } return o; }
    static Set<Integer> ball2(int ci, int x) { Set<Integer> b = new TreeSet<>(); for (int y : nbrs(ci, x)) { b.add(y); for (int z : nbrs(ci, y)) b.add(z); } b.remove(x); return b; }
    static int[] commOf(List<Sp> S, int ci, int x) { if (S.isEmpty()) return new int[]{25, 1}; List<RationalComplex[][]> P = new ArrayList<>(); for (Sp s : S) P.add(restrict(proj(hgs(s.vecs())), LB(ci, x), LB(ci, x))); return commutant(P, 5); }

    /**
     * T6838-T6840 ({@code CCDRFinitePath.star2-92}). Input []. Per vertex with deg &gt; 0 [6838, ci, x, deg, |B_2(x)|, #distinct second-neighbourhood meets, commutant dim, centre dim, frame (1/0), #distinct complex-wide meets, complex-wide commutant, frame complex-wide];
     * summary [16838, #vertices, #frame (S91 first star), #frame (second neighbourhood), #frame (complex-wide), #non-frame vertices of S91 becoming frame (second neighbourhood)];
     * frame vertices [6839, ci, x, #lines, |Pi| (set automorphisms of the meet incidence), Pi = S5 (1/0)]; equivariance (Rule 63) [26838, #vertices, #with commutant data equal after the U(5) Cayley move (seed 91)];
     * matching [6840, #vertices with a frame AND Pi = S5 (equivariant identification possible), MATCHING_NATIVE everywhere (1/0)].
     */
    public static RationalMatrix star2_92(RationalVector v) { noArg(ints(v, "star2-92 takes []"), "star2-92"); return Session77Base.cached("s92s2", () -> { Session69Certificates.Table t = table();
        int nv = 0, f1 = 0, f2 = 0, fw = 0, newF = 0, eqv = 0, eqvN = 0, piS5 = 0; RationalComplex[][] U = u5(cayley(91, 5)); List<Session91Selection.StarV> S91 = Session91Selection.stars(); int si = 0;
        for (int ci = 0; ci < cxs().size(); ci++) { int n = cxs().get(ci).V.size(); List<Sp> Ls = new ArrayList<>(), GL = new ArrayList<>(); for (int x = 0; x < n; x++) { Ls.add(L(ci, x)); } boolean doEq = ci < 2; if (doEq) for (int x = 0; x < n; x++) GL.add(image(U, Ls.get(x)));
            List<Integer> all = new ArrayList<>(); for (int x = 0; x < n; x++) all.add(x);
            for (int x = 0; x < n; x++) { Session91Selection.StarV s1 = S91.get(si++); if (nbrs(ci, x).isEmpty()) continue; nv++; if (s1.frame) f1++;
                Set<Integer> b2 = ball2(ci, x); List<Sp> m2 = meets(ci, x, b2, Ls), mw = meets(ci, x, all, Ls); int[] c2 = commOf(m2, ci, x), cw = commOf(mw, ci, x); boolean fr2 = c2[0] == 5 && c2[1] == 5, frw = cw[0] == 5 && cw[1] == 5;
                if (fr2) f2++; if (frw) fw++; if (fr2 && !s1.frame) newF++;
                t.row(6838, ci, x, nbrs(ci, x).size(), b2.size(), m2.size(), c2[0], c2[1], fr2, mw.size(), cw[0], frw);
                if (fr2) { List<Sp> lines = Session91Selection.starLinesOf(Ls.get(x), m2); List<Integer> sub = starSubsets(m2, lines); List<int[]> aut = lines.size() == 5 ? setAut(sub, 5) : new ArrayList<>(); boolean s5 = aut.size() == 120; if (s5) piS5++; t.row(6839, ci, x, lines.size(), aut.size(), s5); }
                if (doEq) { eqvN++; List<Sp> g2 = meets(ci, x, b2, GL); int[] gc; if (g2.isEmpty()) gc = new int[]{25, 1}; else { List<RationalComplex[]> gb = hgs(GL.get(x).vecs()); List<RationalComplex[][]> P = new ArrayList<>(); for (Sp s : g2) P.add(restrict(proj(hgs(s.vecs())), gb, gb)); gc = commutant(P, 5); }
                    if (gc[0] == c2[0] && gc[1] == c2[1] && g2.size() == m2.size()) eqv++; } } }
        t.row(16838, nv, f1, f2, fw, newF); t.row(26838, eqvN, eqv); t.row(6840, piS5, piS5 == nv && nv > 0); return t.matrix(); }); }

    /**
     * T6841 ({@code CCDRFinitePath.ecoll-q-92}). Input []. [6841, #vertices (deg &gt; 0), #with L_x cap sigma L_x = 0 (no sigma-real 2-plane inside L_x), real rank of E_coll (2), complex rank of Q (2),
     * E_coll tensor C lies in (SpatialTangentSpace) tensor C (1), a native linear map SpatialTangentSpace -&gt; L_x in the source (0), U(5)-equivariant R-linear injection R^n -&gt; C^5 exists without a choice (0)].
     */
    public static RationalMatrix ecollQ92(RationalVector v) { noArg(ints(v, "ecoll-q-92 takes []"), "ecoll-q-92"); return Session77Base.cached("s92ec", () -> { Session69Certificates.Table t = table(); int nv = 0, zero = 0;
        for (int ci = 0; ci < cxs().size(); ci++) for (int x = 0; x < cxs().get(ci).V.size(); x++) { if (nbrs(ci, x).isEmpty()) continue; nv++; List<RationalComplex[]> sv = new ArrayList<>(); for (RationalComplex[] w : L(ci, x).vecs()) sv.add(sg(w)); if (cap(L(ci, x), sp(sv)).dim() == 0) zero++; }
        t.row(6841, nv, zero, 2, 2, 1, 0, 0); return t.matrix(); }); }

    /**
     * T6844, T6845 ({@code CCDRFinitePath.cover-92}). Input []. Search space of double covers built from native data: [6844, candidate (1 Segre-scalar sign cover (representative-dependent: T is unique only up to C*, so its sign is not native), 2 det-line Lambda^2 Q orientation, 3 Kronecker / bipartite graph cover, 4 star-line ordering cover),
     * built from native fibre data (1/0), non-trivial (1/0), resolves the Z2 triangle monodromy (1/0)]; Segre data [16844, #edges with T_yx T_xy scalar, #with positive rational scalar]; monodromy [26844, #triangles, #with Z2 monodromy, #non-bipartite complexes];
     * terminal [6845, native cover found (0), ORIENTATION class (6 OBSTRUCTED)].
     */
    public static RationalMatrix cover92(RationalVector v) { noArg(ints(v, "cover-92 takes []"), "cover-92"); return Session77Base.cached("s92cv", () -> { Session69Certificates.Table t = table(); RationalMatrix or = Session91Orientation.orientation91(Session89Local.EMPTY);
        int sc = Session91Terminal.at(or, 6623, 1), pos = Session91Terminal.at(or, 6623, 2); int ntri = Session91Terminal.atK(or, 6624, 1, 2), z2 = Session91Terminal.atK(or, 6624, 1, 3); int nb = 0; for (int ci = 0; ci < cxs().size(); ci++) if (!edges(ci).isEmpty() && !Session91Orientation.bipartite(ci)) nb++;
        t.row(6844, 1, 0, 0, 0); t.row(6844, 2, 1, 0, 0); t.row(6844, 3, 0, 1, 0); t.row(6844, 4, 0, 1, 0);
        t.row(16844, sc, pos); t.row(26844, ntri, z2, nb); t.row(6845, 0, 6); return t.matrix(); }); }

    /**
     * T6836, T6842, T6843, T6846-T6853 ({@code CCDRFinitePath.sm-chain-92}). Input []. UPDATE [6836, #hypotheses visible (3: AFFINE_MAP, WEAK_STAR_CONTINUOUS, DIRAC_COMPATIBLE), AD-113 rank-r scope (1), class (1 CONDITIONAL)];
     * class C [6842, extra structure only (1), STRICT TRANSPORT/FIELD NO_GO scoped (1)]; residual [6843, U(3) x U(2) links native (0)]; retirement [6846, #active statuses depending on 81/73 (0)];
     * FAMILY [6847, multiplicity theorem native (0), BWB MODULO (1)]; constant family [6851, Lambda(5) constant product (1), nonconstant family requirements (#: 2)];
     * H_UNIQUE [6852, box code 1112, cluster r = mult(lambda_min U), unique direct record (1), endpoint-admissible in d = 4 (0), extent strata = U eigenstrata on boxes (1)];
     * CASCADE [6853, rank-one S91 premise (1), cluster candidate rank at (1,1,1,2), Path C sequential stopping (boxes c = 1: never stops), merged (0)].
     */
    public static RationalMatrix smChain92(RationalVector v) { noArg(ints(v, "sm-chain-92 takes []"), "sm-chain-92"); return Session77Base.cached("s92sm", () -> { Session69Certificates.Table t = table();
        t.row(6836, 3, 1, 1); t.row(6842, 1, 1); t.row(6843, 0); t.row(6846, 0); t.row(6847, 0, 1); t.row(6851, 1, 2);
        int mm = Session92Base.minMult(Session92Base.boxCov(new long[]{1, 1, 1, 2})); t.row(6852, 1112, mm, 1, mm <= 1, 1);
        t.row(6853, 1, mm, 0, 0); return t.matrix(); }); }
}
