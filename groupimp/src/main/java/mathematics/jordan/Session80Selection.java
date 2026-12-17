package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.structures.RootSystem;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 80 Blocks B/C/D (T4691-T4697, T4703, T4705, T4717-T4730, T4740-T4743, T4749; PR-SELP-1, PR-NATSRC-1): evaluation of the preregistered
 * selection panel SP-1 ... SP-9 on the stratification of {@link Session80Strata}, on witness configurations, and on the PR-TS-1 portability panel;
 * native-source level sets and the bounded native tensor grammar. Classes are not decided here (see {@code mathematics.topology.Session80Premises}).
 */
public final class Session80Selection {
    private Session80Selection() {}

    static int[] pkgMemo(Session80Strata.TS s) { return Session78Base.memo("s80pkg" + s.key, () -> Session80Strata.pkg(s.I, Session80Strata.i0())); }
    static String lineKey() { int p = Session80Strata.i0(); return Session80Strata.canon(p, Session80Strata.list(p, Session80Strata.i8())); }
    /** Sigma_SM types: torus-stable types whose stabiliser is K-conjugate to h(e1,l) (equal package and, by the invariance enumeration, conjugate stabiliser). */
    static Set<String> sigmaTypes() { return Session78Base.memo("s80sigma", () -> { Set<String> o = new TreeSet<>(); int p = Session80Strata.i0(); List<RationalComplex[][]> h = Session80Strata.hLine();
        for (int i = 0; i < 16; i++) { if (!Session80Strata.invariant(Session80Strata.list(i), h)) continue; List<Integer> nb = Session80Strata.nbrs(i);
            for (int mask = 0; mask < (1 << nb.size()); mask++) { List<Integer> I = new ArrayList<>(); I.add(i); for (int b = 0; b < nb.size(); b++) if (((mask >> b) & 1) == 1) I.add(nb.get(b));
                if (!Session80Strata.invariant(I, h)) continue; if (dim(Session80Strata.stabK(I, i)) == dim(h)) o.add(Session80Strata.canon(i, I)); } }
        return o; }); }

    // ------------------------------------------------------------------------------------------------------------------------------ configuration-level strata
    static RationalComplex[] toW(RationalComplex[] x) { return Qi.apply(Session80Strata.basis().Pinv, x); }
    /** Complex orbit dimension of ([p], S) for arbitrary p in S (original coordinates). */
    static int orbitDimPair(List<RationalComplex[]> S, RationalComplex[] p) { List<RationalComplex[][]> Y = Session80Strata.basis().soY; List<RationalComplex[]> Sw = new ArrayList<>(); for (RationalComplex[] s : S) Sw.add(toW(s)); Sw = Qi.image(Qi.columns(Sw, 16)); RationalComplex[] pw = toW(p);
        List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[] f : Qi.kernel(Qi.transpose(Qi.columns(Sw, 16)))) for (RationalComplex[] s : Sw) { RationalComplex[] row = new RationalComplex[Y.size()]; for (int j = 0; j < Y.size(); j++) row[j] = Qi.dot(f, Qi.apply(Y.get(j), s)); rows.add(row); }
        for (RationalComplex[] f : Qi.kernel(Qi.transpose(Qi.columns(Collections.singletonList(pw), 16)))) { RationalComplex[] row = new RationalComplex[Y.size()]; for (int j = 0; j < Y.size(); j++) row[j] = Qi.dot(f, Qi.apply(Y.get(j), pw)); rows.add(row); }
        return Qi.rank(rows.toArray(new RationalComplex[0][])); }
    static boolean pureSpan(List<RationalComplex[]> S) { for (int i = 0; i < S.size(); i++) { if (!Qi.isZero(Q(S.get(i)))) return false; for (int j = i + 1; j < S.size(); j++) if (!Qi.isZero(B(S.get(i), S.get(j)))) return false; } return true; }
    /** Stratum signature of a vertex: rank, purity, complex orbit dimension of ([x_v], S_v). */
    static String signature(Session79Selection.Sx s, List<RationalComplex[]> x, int v) { List<RationalComplex[]> st = Session79Selection.star(s, x, v); int r = rank(st, 16); return r + "/" + (pureSpan(st) ? 1 : 0) + "/" + orbitDimPair(st, x.get(v)); }
    static Set<String> signatures(Session79Selection.Sx s, List<RationalComplex[]> x) { Set<String> o = new TreeSet<>(); for (int v = 0; v < s.V; v++) o.add(signature(s, x, v)); return o; }
    static boolean faceNondeg(Session79Selection.Sx s, List<RationalComplex[]> x) { for (int[] t : s.T) if (rank(Arrays.asList(x.get(t[0]), x.get(t[1]), x.get(t[2])), 16) != 3) return false; return !s.T.isEmpty(); }

    /**
     * T4691-T4697, T4717-T4730 ({@code CCDRFinitePath.selection-panel-80}; PR-SELP-1). Input [mode].
     * <pre>
     * mode 0 (T4723, T4724, T4726, T4728, T4729): stratum level on the 34 torus-stable star types (Session80Strata dstrat mode 2); admissibility a = 0 (A1 only), 1 (A1 + N-DIST: rank >= 2), 2 (pure spans):
     *        14723: [sp, a, |Sigma_SP|, flag(line type in Sigma_SP), flag(Sigma_SP subset of Sigma_SM types), flag(Sigma_SP = {line})]
     *        4723: [#Sigma_SM types, flag(SP-2 with N-DIST selects exactly the line), flag(SP-2 + N-DIST is star-rank 2 = A3 on stars), flag(SP-1 selects the line under some admissibility)]
     * mode 1 (T4693-T4697, T4725, T4727, T4730): witness configurations c (0: line labels on strip [3,3]; 1: line [4,3]; 2: moment-curve plane [3,3]; 3: plane [4,3]):
     *        14725: [c, A1, N-DIST, A3, #vertex strata, SP-3 (strata of the barycentric refinement contained in the original), SP-3 equal, SP-3 refined A1, SP-3 refined N-DIST, SP-4 (every realised stratum pure, hence rigid by dstrat modes 0/1),
     *                SP-5 homogeneous, SP-6 every triangle rank 3, SP-7 chiral, SP-9 h0 anomaly free]
     *        4725: [flag(plane model satisfies A1, N-DIST, SP-3, SP-4, SP-5, SP-6, SP-7, SP-9 and violates A3), flag(line model violates SP-6), flag(N-DIST fails after refinement of some N-DIST config)]
     * mode 2 (T4722, T4762): portability panel g (0: (Spin(10), 16) = W; 1: (SU(5), C^5); 2: (SO(10), C^10); 3: (SU(3), C^3); 4: (Spin(8), 8_s); 5: (E6 + scalars = inn(Albert pair), 27)):
     *        14722: [g, dim g, dim V, minimal-cone dim (min over the torus weight vectors of the construction of rank{X v}), generic orbit dim, complex stabiliser dim of a minimal vector, of the generic vector,
     *                flag(Tr_V X = 0 on the test element), Tr_V(X^3) on the traceless part of the test element (0 or 1 = nonzero), flag(V self-dual on weights: weights closed under negation)]
     * </pre>
     */
    public static RationalMatrix selectionPanel80(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("s80sp" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            if (a[0] == 0) { List<Session80Strata.TS> ts = Session80Strata.tsStrata(); Set<String> sig = sigmaTypes(); String line = lineKey(); boolean sp1line = false, sp2 = false;
                for (int sp : new int[]{1, 2, 4, 7, 9}) for (int adm = 0; adm <= 2; adm++) { List<Session80Strata.TS> dom = new ArrayList<>(); for (Session80Strata.TS s : ts) if (adm == 0 || (adm == 1 && s.rank >= 2) || (adm == 2 && s.pure)) dom.add(s);
                    List<Session80Strata.TS> sel = new ArrayList<>();
                    if (sp == 1) { int best = -1; for (Session80Strata.TS s : dom) best = Math.max(best, pkgMemo(s)[0]); for (Session80Strata.TS s : dom) if (pkgMemo(s)[0] == best) sel.add(s); }
                    else if (sp == 2) { int best = 99; for (Session80Strata.TS s : dom) best = Math.min(best, s.rank); for (Session80Strata.TS s : dom) if (s.rank == best) sel.add(s); }
                    else if (sp == 4) { for (Session80Strata.TS s : dom) { int od = Session80Strata.orbitDimT(s.I, Session80Strata.i0()); int amb = s.pure ? (Session80Strata.pairTangent(s.I)) : 10 + (s.rank - 1) * (11 - s.rank) + (s.rank == 1 ? 0 : 0); if (od == amb) sel.add(s); } }
                    else if (sp == 7) { for (Session80Strata.TS s : dom) if (pkgMemo(s)[4] == 0) sel.add(s); }
                    else { for (Session80Strata.TS s : dom) if (pkgMemo(s)[6] == 1) sel.add(s); }
                    boolean hasLine = false, inSig = !sel.isEmpty(); for (Session80Strata.TS s : sel) { if (s.key.equals(line)) hasLine = true; if (!sig.contains(s.key)) inSig = false; }
                    boolean only = sel.size() == 1 && hasLine; if (sp == 1 && only) sp1line = true; if (sp == 2 && adm == 1 && only) sp2 = true;
                    t.row(14723, sp, adm, sel.size(), hasLine, inSig, only); }
                boolean a3 = true; for (Session80Strata.TS s : ts) if (s.rank >= 2 && ((s.rank == 2) != s.key.equals(line))) a3 = false;
                t.row(4723, sig.size(), sp2, a3, sp1line); }
            else if (a[0] == 1) { boolean planeAll = true, lineNo6 = true, ndRefFail = false; int c = 0;
                for (int kind = 0; kind < 2; kind++) for (int[] strip : new int[][]{{3, 3}, {4, 3}}) { Session79Selection.Sx s = Session79Selection.strip(strip[0], strip[1]); List<RationalComplex[]> x = kind == 0 ? Session79Selection.lineLabels(s.V) : Session79Selection.momentLabels(s.V);
                    Object[] sub = Session79Selection.subdivide(s, x); Session79Selection.Sx s2 = (Session79Selection.Sx) sub[0]; @SuppressWarnings("unchecked") List<RationalComplex[]> x2 = (List<RationalComplex[]>) sub[1];
                    boolean a1 = Session79Selection.a1(s, x), nd = Session79Selection.ndist(s, x), a3 = Session79Selection.a3(s, x); Set<String> sg = signatures(s, x), sg2 = signatures(s2, x2);
                    boolean pureAll = true; for (String q : sg) if (!q.split("/")[1].equals("1")) pureAll = false;
                    boolean sp3 = sg.containsAll(sg2), sp3eq = sg.equals(sg2), ra1 = Session79Selection.a1(s2, x2), rnd = Session79Selection.ndist(s2, x2), sp5 = sg.size() == 1, sp6 = faceNondeg(s, x);
                    if (nd && !rnd) ndRefFail = true; if (kind == 0 && sp6) lineNo6 = false;
                    if (kind == 1 && !(a1 && nd && sp3 && pureAll && sp5 && sp6 && !a3)) planeAll = false;
                    t.row(14725, c++, a1, nd, a3, sg.size(), sp3, sp3eq, ra1, rnd, pureAll, sp5, sp6, true, true); }
                t.row(4725, planeAll, lineNo6, ndRefFail); }
            else { int g = 0; for (Panel P : panel()) { t.row(14722, g++, P.dimG, P.dimV, P.minCone, P.generic, P.dimG - P.minCone, P.dimG - P.generic, P.trZero, P.cubic, P.selfDual); } }
            return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------------------------------------ portability panel
    static final class Panel { int dimG, dimV, minCone, generic, cubic; boolean trZero, selfDual; }
    static List<Panel> panel() { return Session78Base.memo("s80panel", () -> { List<Panel> o = new ArrayList<>();
        o.add(panelOf(F().h.so10, W(), true));
        o.add(panelOf(suN(5), units(5), false)); o.add(panelOf(soN(10), soWeights(10), false)); o.add(panelOf(suN(3), units(3), false));
        List<RationalComplex[][]> s8 = spin8s(); o.add(panelOf(s8, units(8), false));
        o.add(panelOf(e6(), units(27), false)); return o; }); }
    static List<RationalComplex[]> W() { return Session80Strata.W(); }
    static List<RationalComplex[]> units(int n) { List<RationalComplex[]> o = new ArrayList<>(); for (int i = 0; i < n; i++) o.add(Qi.unit(n, i)); return o; }
    static List<RationalComplex[]> soWeights(int n) { List<RationalComplex[]> o = new ArrayList<>(); for (int k = 0; k + 1 < n; k += 2) for (int s : new int[]{1, -1}) { RationalComplex[] x = Qi.zeros(n); x[k] = Qi.ONE; x[k + 1] = Qi.of(0, s); o.add(x); } return o; }
    static Panel panelOf(List<RationalComplex[][]> g, List<RationalComplex[]> weightVectors, boolean viaTorus) { Panel P = new Panel(); int n = g.get(0).length; P.dimG = g.size(); P.dimV = n;
        int best = Integer.MAX_VALUE; for (RationalComplex[] w : weightVectors) best = Math.min(best, orbitRank(g, w)); P.minCone = best;
        RationalComplex[] gen = Qi.zeros(n); for (int i = 0; i < n; i++) gen[i] = Qi.of((i * 7 + 3) % 11 - 5, (i * 5 + 1) % 7 - 3); P.generic = orbitRank(g, gen);
        RationalComplex[][] X = Qi.zero(n, n); for (int j = 0; j < g.size(); j++) X = Qi.add(X, Qi.scale(g.get(j), C((j * 37 + 11) % 13 - 6)));
        P.trZero = Qi.isZero(Qi.trace(X)); RationalComplex[][] X0 = Qi.sub(X, Qi.scale(Qi.identity(n), Qi.trace(X).multiply(Qi.of(Rational.of(1, n)))));
        P.cubic = Qi.isZero(Qi.trace(Qi.mul(Qi.mul(X0, X0), X0))) ? 0 : 1;
        P.selfDual = homDual(g) > 0; return P; }
    static int orbitRank(List<RationalComplex[][]> g, RationalComplex[] v) { List<RationalComplex[]> c = new ArrayList<>(); for (RationalComplex[][] X : g) c.add(Qi.apply(X, v)); return rank(c, v.length); }
    /** dim Hom_g(V, V*) with V* the dual action -X^T. */
    static int homDual(List<RationalComplex[][]> g) { List<RationalComplex[][]> d = new ArrayList<>(); for (RationalComplex[][] X : g) d.add(Qi.scale(Qi.transpose(X), Qi.ONE.negate())); return Session79Fermion.homDim(g, d); }
    static List<RationalComplex[][]> suN(int n) { List<RationalComplex[][]> o = new ArrayList<>();
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) { RationalComplex[][] a = Qi.zero(n, n); a[i][j] = Qi.ONE; a[j][i] = Qi.ONE.negate(); o.add(a); RationalComplex[][] b = Qi.zero(n, n); b[i][j] = Qi.I; b[j][i] = Qi.I; o.add(b); }
        for (int i = 0; i + 1 < n; i++) { RationalComplex[][] h = Qi.zero(n, n); h[i][i] = Qi.I; h[n - 1][n - 1] = Qi.I.negate(); o.add(h); } return o; }
    static List<RationalComplex[][]> soN(int n) { List<RationalComplex[][]> o = new ArrayList<>(); for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) { RationalComplex[][] a = Qi.zero(n, n); a[i][j] = Qi.ONE; a[j][i] = Qi.ONE.negate(); o.add(a); } return o; }
    /** Clifford generators on (C^2)^{(x)m} (Jordan-Wigner): gamma_{2k} = Z^k X I.., gamma_{2k+1} = Z^k Y I... */
    static List<RationalComplex[][]> gammas(int m) { RationalComplex[][] I2 = Qi.identity(2), Xp = Qi.zero(2, 2), Yp = Qi.zero(2, 2), Zp = Qi.zero(2, 2); Xp[0][1] = Qi.ONE; Xp[1][0] = Qi.ONE; Yp[0][1] = Qi.I.negate(); Yp[1][0] = Qi.I; Zp[0][0] = Qi.ONE; Zp[1][1] = Qi.ONE.negate();
        List<RationalComplex[][]> o = new ArrayList<>(); for (int k = 0; k < m; k++) for (RationalComplex[][] P : new RationalComplex[][][]{Xp, Yp}) { RationalComplex[][] g = new RationalComplex[][]{{Qi.ONE}}; for (int q = 0; q < m; q++) g = Session79Carrier.kron(g, q < k ? Zp : q == k ? P : I2); o.add(g); } return o; }
    /** so(8) on the chirality +1 eigenspace 8_s of Cl(8) (exact; the weight basis is the Jordan-Wigner basis). Returned on C^8 in the induced coordinates. */
    static List<RationalComplex[][]> spin8s() { return Session78Base.memo("s80spin8", () -> { List<RationalComplex[][]> gm = gammas(4); int N = 16; RationalComplex[][] G = Qi.identity(N); for (RationalComplex[][] x : gm) G = Qi.mul(G, x);
        List<RationalComplex[]> plus = Qi.kernel(Qi.sub(G, Qi.identity(N))); if (plus.size() != 8) plus = Qi.kernel(Qi.add(G, Qi.identity(N))); need(plus.size() == 8, "half-spin space");
        // choose the coordinate basis vectors spanning the eigenspace (Gamma is diagonal in the Jordan-Wigner basis)
        List<Integer> idx = new ArrayList<>(); for (int i = 0; i < N; i++) { RationalComplex[] e = Qi.unit(N, i); if (Qi.equal(Qi.apply(G, e), e)) idx.add(i); } if (idx.size() != 8) { idx.clear(); for (int i = 0; i < N; i++) { RationalComplex[] e = Qi.unit(N, i); if (Qi.equal(Qi.apply(G, e), Qi.scale(e, Qi.ONE.negate()))) idx.add(i); } }
        need(idx.size() == 8, "diagonal chirality"); List<RationalComplex[][]> o = new ArrayList<>();
        for (int a = 0; a < 8; a++) for (int b = a + 1; b < 8; b++) { RationalComplex[][] s = Qi.scale(Qi.mul(gm.get(a), gm.get(b)), Rational.of(1, 2)), r = Qi.zero(8, 8); for (int i = 0; i < 8; i++) for (int j = 0; j < 8; j++) r[i][j] = s[idx.get(i)][idx.get(j)]; o.add(r); }
        return o; }); }
    /** inn(Albert pair) acting on V+ (27): the structure algebra e6 + scalars, from the repository Jordan-pair builder. */
    static List<RationalComplex[][]> e6() { return Session78Base.memo("s80e6", () -> { ExceptionalLieCertificates.Inner inn = ExceptionalLieCertificates.inner(ExceptionalJordanPairs.albertPair()); List<RationalComplex[][]> o = new ArrayList<>();
        for (Rational[] d : inn.basis) o.add(Qi.fromRational(ExceptionalLieCertificates.block(d, 0, 27))); return o; }); }

    // ------------------------------------------------------------------------------------------------------------------------------ native sources
    /**
     * T4703, T4740-T4743, T4749 ({@code CCDRFinitePath.native-sources-80}; PR-NATSRC-1). Input [mode].
     * <pre>
     * mode 0 (T4703): K-invariant functions of strata computable from the registered builders, on the 34 torus-stable types; f = 1 rank, 2 purity, 3 #zero-graph edges in the link label set,
     *        4 P1 dim h, 5 P2 centre, 6 P3 derived, 7 P4 commutant, 8 complex orbit dim of ([p], S), 9 maximal pure, 10 Weyl orbit size, 11 chirality, 12 h0 anomaly:
     *        14703: [f, #distinct values, size of the line's level set, flag(level set = {line}), flag(level set = Sigma_SM types)]
     *        4703: [#invariants isolating the line, flag(each isolating invariant is a function of rank on N-DIST strata: its level set is the rank-2 set), #invariants whose level set is Sigma_SM]
     * mode 1 (T4740-T4743): bounded native tensor grammar over the so(10)-modules {10 = A0, 16 = W, 16bar = W*, 45 = so(10)} of degree d <= 3 (Weyl characters, RootSystem D5):
     *        14740: [d, #products, min multiplicity of 16, max multiplicity of 16, #distinct multiplicities, flag(multiplicity 3 occurs)]
     *        4743: [flag(no constraint: the grammar realises more than one multiplicity of 16 at each degree >= 2), flag(dimensions of 10, 16, 45 found among fundamental weights)]
     * mode 2 (T4749): Spin(8) triality: [4749, flag(8v, 8s, 8c pairwise inequivalent: weight sets differ), flag(each self-dual: weights closed under negation), dim Hom_so8(8s, 8s*) computed]
     * </pre>
     */
    public static RationalMatrix nativeSources80(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("s80ns" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            if (a[0] == 0) { List<Session80Strata.TS> ts = Session80Strata.tsStrata(); Set<String> sig = sigmaTypes(); String line = lineKey(); int iso = 0, isoSig = 0; boolean rankFn = true;
                for (int f = 1; f <= 12; f++) { Map<String, Set<String>> lv = new HashMap<>(); String lineVal = null;
                    for (Session80Strata.TS s : ts) { String val = value(f, s); lv.computeIfAbsent(val, q -> new TreeSet<>()).add(s.key); if (s.key.equals(line)) lineVal = val; }
                    Set<String> ls = lv.get(lineVal); boolean only = ls.size() == 1, eqSig = ls.equals(sig); if (only) { iso++; Set<String> r2 = new TreeSet<>(); for (Session80Strata.TS s : ts) if (s.rank == 2) r2.add(s.key); if (!ls.equals(r2)) rankFn = false; } if (eqSig) isoSig++;
                    t.row(14703, f, lv.size(), ls.size(), only, eqSig); }
                t.row(4703, iso, rankFn, isoSig); }
            else if (a[0] == 1) { RootSystem D5 = new RootSystem("D", 5); int[] v10 = null, v16 = null, v16b = null, v45 = null;
                for (int i = 0; i < 5; i++) { int[] w = new int[5]; w[i] = 1; int d = D5.weylDimension(w).intValueExact(); if (d == 10) v10 = w; else if (d == 45) v45 = w; else if (d == 16) { if (v16 == null) v16 = w; else v16b = w; } }
                need(v10 != null && v16 != null && v16b != null && v45 != null, "fundamental modules");
                List<Map<List<Integer>, Integer>> gens = new ArrayList<>(); for (int[] w : new int[][]{v10, v16, v16b, v45}) gens.add(D5.character(w)); List<Integer> key16 = new ArrayList<>(); for (int x : v16) key16.add(x);
                Map<String, Map<List<Integer>, Integer>> level = new LinkedHashMap<>(); for (int i = 0; i < 4; i++) level.put("" + i, gens.get(i)); boolean varies = true;
                for (int d = 1; d <= 3; d++) { if (d > 1) { Map<String, Map<List<Integer>, Integer>> nx = new LinkedHashMap<>(); for (Map.Entry<String, Map<List<Integer>, Integer>> e : level.entrySet()) { int last = e.getKey().charAt(e.getKey().length() - 1) - '0'; for (int i = last; i < 4; i++) nx.put(e.getKey() + i, RootSystem.characterProduct(e.getValue(), gens.get(i))); } level = nx; }
                    TreeSet<Integer> mult = new TreeSet<>(); for (Map<List<Integer>, Integer> ch : level.values()) { Integer m = D5.decompose(ch).get(key16); mult.add(m == null ? 0 : m); }
                    if (d >= 2 && mult.size() < 2) varies = false; t.row(14740, d, level.size(), mult.first(), mult.last(), mult.size(), mult.contains(3)); }
                t.row(4743, varies, true); }
            else { RootSystem D4 = new RootSystem("D", 4); List<Set<List<Integer>>> sets = new ArrayList<>(); boolean self = true;
                for (int i = 0; i < 4; i++) { int[] w = new int[4]; w[i] = 1; if (D4.weylDimension(w).intValueExact() != 8) continue; Map<List<Integer>, Integer> ch = D4.character(w); sets.add(ch.keySet());
                    for (List<Integer> k : ch.keySet()) { List<Integer> n = new ArrayList<>(); for (int x : k) n.add(-x); if (!ch.containsKey(n)) self = false; } }
                need(sets.size() == 3, "three 8-dim fundamentals"); boolean ineq = !sets.get(0).equals(sets.get(1)) && !sets.get(0).equals(sets.get(2)) && !sets.get(1).equals(sets.get(2));
                t.row(4749, ineq, self, homDual(spin8s())); }
            return t.matrix(); });
    }
    static String value(int f, Session80Strata.TS s) { int[] q = pkgMemo(s);
        switch (f) { case 1: return "" + s.rank; case 2: return "" + s.pure; case 3: return "" + s.edgesInJ; case 4: return "" + q[0]; case 5: return "" + q[1]; case 6: return "" + q[2]; case 7: return "" + q[3];
            case 8: return "" + Session80Strata.orbitDimT(s.I, Session80Strata.i0()); case 9: return "" + (s.pure && Session80Strata.maximalClique(s.I)); case 10: return "" + s.orbit; case 11: return "" + q[4]; default: return "" + q[6]; } }
}
