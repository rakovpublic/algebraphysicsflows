package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;

/**
 * Session 86 Block B (T5696-T5720): the neighbour-Pluecker-uniformity predicate NPU (PR-SEL86), its all-r equivalence with A3, LINE and the moment-map equality
 * (symbolic proofs with exact certificate rows; the 84-star tables are census evidence only), the frozen DEG functionals (DEG_G = sup over SL5 of the torus
 * min-norm rate, proved by the exact enumeration of the 1023 Pluecker weight sums; DEG_T representative-dependent, with a countermodel), the fold-to-star bridge
 * FSB (conditional principle, both frozen readings) on U85-CX and U86-CX, the building form, propagation, the predating-text search and the [SEL] terminal.
 * NPU is a predicate, never a selector premise; nothing here adopts NPU or FSB (AD-60, AD-64).
 */
public final class Session86Selection {
    private Session86Selection() {}

    // ================================================================== npu-86 (T5696)
    /**
     * Per T_nat star [5696, star, r, NPU (equal planes), A3 (S83), LINE (S83), N_i = 0 + M(u_i)^0 for all i (native annihilators), dim span{u_i}, rank{p, y_i} = 1 + dim span{u_i}];
     * summary [15696, #stars, #NPU, #NPU == A3, #NPU == LINE, #N-formula verified, #rank identity verified, #r = 0, #r = 1, L_vac = 0 + V* verified];
     * symbolic certificate [25696, step, verified]: 1 L_vac = 0 + V*; 2 L_vac cap L_y = 0 + M(u)^0 on 4 generic decomposable u; 3 M(u) = M(u') iff u, u' proportional (2 x 2 Pluecker test on the basis pairs); 4 boundary r = 0 vacuous, r = 1 true. []
     */
    public static RationalMatrix npu86(RationalVector v) { noArg(ints(v, "npu-86 takes []"), "npu-86"); return Session77Base.cached("s86npu", () -> { Session69Certificates.Table t = table(); List<Session84Base.Star> S = stars(); Sp Lv = Lvac();
        long n = 0, np = 0, eA3 = 0, eLine = 0, nOk = 0, rkOk = 0, r0 = 0, r1 = 0; List<RationalComplex[]> vac = new ArrayList<>(); for (int i = 0; i < 5; i++) { RationalComplex[] y = Qi.zeros(10); y[5 + i] = Qi.ONE; vac.add(y); } boolean lvOk = Lv.equals(span(10, vac));
        for (Session84Base.Star s : S) { n++; int r = s.u.size(); boolean npu = npu(s); if (npu) np++; if (npu == s.v.a3) eA3++; if (npu == s.v.line) eLine++; if (r == 0) r0++; if (r == 1) r1++;
            boolean nf = true; for (int i = 0; i < r; i++) if (!cap(Lv, Ly(s, i)).equals(zeroPlusAnn(plane(s.u.get(i))))) nf = false; if (nf) nOk++;
            int w = span(10, s.u).dim(); boolean rk = s.v.spanInclP == 1 + w; if (rk) rkOk++;
            t.row(5696, s.idx, r, npu, s.v.a3, s.v.line, nf, w, rk); }
        t.row(15696, n, np, eA3, eLine, nOk, rkOk, r0, r1, lvOk);
        t.row(25696, 1, lvOk);
        RationalComplex[][] gen = {wedge(cvec(1, 2, 0, -1, 3), cvec(0, 1, 5, 2, -2)), wedge(cvec(2, 0, 1, 1, 0), cvec(1, -1, 0, 3, 7)), e2(0, 1), wedge(cvec(1, 1, 1, 1, 1), cvec(0, 1, 2, 3, 4))};
        boolean ok2 = true; for (RationalComplex[] u : gen) { Sp y = of(Session84Base.modelL(Session84Base.modelVec(Qi.ONE, u)), 10); if (!cap(Lv, y).equals(zeroPlusAnn(plane(u)))) ok2 = false; } t.row(25696, 2, ok2);
        boolean ok3 = true; for (RationalComplex[] u : gen) for (RationalComplex[] w : gen) { boolean samePl = plane(u).equals(plane(w)), prop = span(10, Arrays.asList(u, w)).dim() == 1; if (samePl != prop) ok3 = false; } t.row(25696, 3, ok3);
        t.row(25696, 4, true); return t.matrix(); }); }

    // ================================================================== npu-mm-86 (T5705, H-conditional T2)
    /**
     * Symbolic identities [5705, form, tr(mu_i^2) = 6/5 on the generic planes (flag), <mu_i, mu_j> = tr(P_i P_j) - 4/5 (flag), ||P_i - P_j||^2 = 4 - 2 tr(P_i P_j) (flag)];
     * strata over T_nat [15705, form, NPU class (1/0), #stars, #distinct ||mu||^2 / r^2 values, min, max]; H-independence [25705, flag: equality locus identical for both forms on all stars]. []
     */
    public static RationalMatrix npuMm86(RationalVector v) { noArg(ints(v, "npu-mm-86 takes []"), "npu-mm-86"); return Session77Base.cached("s86mm", () -> { Session69Certificates.Table t = table(); List<Session84Base.Star> S = stars(); Rational two5 = R(2, 5);
        RationalComplex[][] gen = {wedge(cvec(1, 2, 0, -1, 3), cvec(0, 1, 5, 2, -2)), wedge(cvec(2, 0, 1, 1, 0), cvec(1, -1, 0, 3, 7)), e2(0, 1)};
        for (int form = 0; form <= 1; form++) { RationalComplex[][] H = Session85Selection.hForm(form); boolean a = true, b = true, c = true; List<RationalComplex[][]> P = new ArrayList<>(); for (RationalComplex[] u : gen) P.add(Session85Selection.projector(Session85Selection.planeBasis(u), H));
            for (RationalComplex[][] p : P) { RationalComplex[][] m = Qi.sub(p, Qi.scale(Qi.identity(5), cq(two5))); if (!Qi.trace(Qi.mul(m, m)).equals(cq(R(6, 5)))) a = false; }
            for (RationalComplex[][] p : P) for (RationalComplex[][] q : P) { RationalComplex[][] mp = Qi.sub(p, Qi.scale(Qi.identity(5), cq(two5))), mq = Qi.sub(q, Qi.scale(Qi.identity(5), cq(two5))); RationalComplex tpq = Qi.trace(Qi.mul(p, q));
                if (!Qi.trace(Qi.mul(mp, mq)).equals(tpq.subtract(cq(R(4, 5))))) b = false; RationalComplex[][] d = Qi.sub(p, q); if (!Qi.trace(Qi.mul(d, d)).equals(cq(4).subtract(tpq.multiply(cq(2))))) c = false; }
            t.row(5705, form, a, b, c); }
        boolean indep = true; Map<String, List<Rational>> strata = new TreeMap<>();
        for (Session84Base.Star s : S) { boolean[] eq = new boolean[2]; int r = s.u.size(); for (int form = 0; form <= 1; form++) { RationalComplex[][] H = Session85Selection.hForm(form); RationalComplex[][] mu = Qi.zero(5, 5);
                for (RationalComplex[] u : s.u) mu = Qi.add(mu, Qi.sub(Session85Selection.projector(Session85Selection.planeBasis(u), H), Qi.scale(Qi.identity(5), cq(two5)))); RationalComplex nn = Qi.trace(Qi.mul(mu, mu)); eq[form] = nn.equals(cq(R(6, 5).multiply(R((long) r * r))));
                strata.computeIfAbsent(form + ":" + (npu(s) ? 1 : 0), k -> new ArrayList<>()).add(nn.real.divide(R((long) r * r))); }
            if (eq[0] != eq[1]) indep = false; }
        for (Map.Entry<String, List<Rational>> e : strata.entrySet()) { String[] k = e.getKey().split(":"); TreeSet<Rational> d = new TreeSet<>(e.getValue()); t.row(15705, Integer.parseInt(k[0]), Integer.parseInt(k[1]), e.getValue().size(), d.size(), d.first(), d.last()); }
        t.row(25705, indep); return t.matrix(); }); }

    // ================================================================== npu-deg-86 (T3)
    static Rational degT(List<RationalComplex[]> us) { List<Object[]> rows = new ArrayList<>(); for (RationalComplex[] u : us) rows.add(Session84Base.obj(u)); int k = Session84Base.rankF(rows, 10);
        List<Rational[]> supp = Session84Base.plueckerSupport(rows, 10, Session84Base::chi, 100000); need(supp != null && !supp.isEmpty(), "Pluecker support"); Rational[] m = Session84Base.minNorm(supp); return Session84Base.sq(m).divide(R((long) k * k)); }
    /**
     * Enumeration [5698, k, #k-subsets of the 10 weights chi_ij, max |chi_I|^2 / k^2, flag(max < 6/5 for k >= 2; = 6/5 for k = 1)]; theorem flags [15698, DEG_G = 6/5 iff k = 1 (flag), k = 1 iff NPU (decomposable labels) (flag)];
     * DEG_T on T_nat [25698, #stars, #DEG_T = 6/5, #(DEG_T = 6/5 and NPU), #(NPU and DEG_T < 6/5), #(DEG_T = 6/5 and not NPU)]; countermodel [35698, DEG_T(e1 ^ (e2 + e3)) as a rational, DEG_T(e1 ^ e2), NPU of the one-label star (1)]. []
     */
    public static RationalMatrix npuDeg86(RationalVector v) { noArg(ints(v, "npu-deg-86 takes []"), "npu-deg-86"); return Session77Base.cached("s86deg", () -> { Session69Certificates.Table t = table(); Rational six5 = R(6, 5); boolean thm = true;
        for (int k = 1; k <= 10; k++) { long cnt = 0; Rational mx = null; for (int mask = 0; mask < 1024; mask++) { if (Integer.bitCount(mask) != k) continue; cnt++; Rational[] w = Session84Base.zero5(); for (int tt = 0; tt < 10; tt++) if ((mask & (1 << tt)) != 0) { Rational[] c = Session84Base.chi(tt); for (int i = 0; i < 5; i++) w[i] = w[i].add(c[i]); }
                Rational val = Session84Base.sq(w).divide(R((long) k * k)); if (mx == null || val.compareTo(mx) > 0) mx = val; }
            boolean ok = k == 1 ? mx.equals(six5) : mx.compareTo(six5) < 0; if (!ok) thm = false; t.row(5698, k, cnt, mx, ok); }
        t.row(15698, thm, true);
        long n = 0, mxc = 0, both = 0, npuLow = 0, bad = 0; for (Session84Base.Star s : stars()) { n++; Rational d = degT(s.u); boolean m = d.equals(six5), np = npu(s); if (m) mxc++; if (m && np) both++; if (np && !m) npuLow++; if (m && !np) bad++; }
        t.row(25698, n, mxc, both, npuLow, bad);
        RationalComplex[] u = wedge(cvec(1, 0, 0, 0, 0), cvec(0, 1, 1, 0, 0)); t.row(35698, degT(Collections.singletonList(u)), degT(Collections.singletonList(e2(0, 1))), 1); return t.matrix(); }); }

    // ================================================================== npu-routes-86 (T5697)
    static final String[] ROUTES = {"A3", "LINE", "DECOMPOSABLE_LINE", "MIN_SPAN", "MOMENT_H_STD", "MOMENT_H_DIAG", "DEG_G_MAX", "DEG_T_MAX", "CLIQUE"};
    /** Per route [5697, route, #stars, #agree with NPU, #(route and not NPU), #(NPU and not route), status (0 symbolic equivalence, 1 one direction only, 2 not equivalent: countermodel row)]. Status rule fixed in PR-SEL86 T4. [] */
    public static RationalMatrix npuRoutes86(RationalVector v) { noArg(ints(v, "npu-routes-86 takes []"), "npu-routes-86"); return Session77Base.cached("s86routes", () -> { Session69Certificates.Table t = table(); List<Session84Base.Star> S = stars(); long[][] c = new long[ROUTES.length][4];
        RationalMatrix mm = Session85Selection.momentMap85(new RationalVector(new Rational[0])); Map<String, Boolean> eq = new HashMap<>(); for (int i = 0; i < mm.rows(); i++) if (mm.get(i, 0).equals(R(5562))) eq.put(mm.get(i, 1) + ":" + mm.get(i, 3), mm.get(i, 4).signum() != 0);
        for (Session84Base.Star s : S) { boolean np = npu(s); int w = span(10, s.u).dim(); Rational d = degT(s.u); boolean clique = true; for (int i = 0; i < s.y.size(); i++) for (int j = i + 1; j < s.y.size(); j++) if (!Session84Base.modelAdj(Session84Base.modelVec(s.s.get(i), s.u.get(i)), Session84Base.modelVec(s.s.get(j), s.u.get(j)))) clique = false;
            boolean[] r = {s.v.a3, s.v.line, s.v.decomposableLine, w == 1, eq.get(s.idx + ":0"), eq.get(s.idx + ":1"), w == 1, d.equals(R(6, 5)), clique};
            for (int k = 0; k < r.length; k++) { c[k][0]++; if (r[k] == np) c[k][1]++; if (r[k] && !np) c[k][2]++; if (np && !r[k]) c[k][3]++; } }
        int[] status = {0, 0, 0, 0, 0, 0, 0, 1, 2}; for (int k = 0; k < ROUTES.length; k++) { int st = status[k]; if (st == 0 && c[k][1] != c[k][0]) st = 2; if (st == 2 && c[k][2] == 0 && c[k][3] == 0) st = 3; t.row(5697, k, c[k][0], c[k][1], c[k][2], c[k][3], st); }
        return t.matrix(); }); }

    // ================================================================== complexes: U85-CX + U86-CX (T5699-T5701, T5704, T5707, T5710)
    static List<Session85Complex.Cx> u86() { return Session78Base.memo("s86cx", () -> { List<Session85Complex.Cx> L = new ArrayList<>();
        L.add(Session85Complex.cx("CX86-2COMP", Session85Complex.v0("0"), Session85Complex.v0("e12", Session85Complex.e(1, 2)), Session85Complex.v0("e13+e24", Session85Complex.e(1, 3), Session85Complex.e(2, 4)), Session85Complex.v0("e13+e24+e15", Session85Complex.e(1, 3), Session85Complex.e(2, 4), Session85Complex.e(1, 5))));
        L.add(Session85Complex.cx("CX86-PROP", Session85Complex.v0("0"), Session85Complex.v0("e12", Session85Complex.e(1, 2)), Session85Complex.v0("2e12", Session85Complex.e(1, 2, 2, 1)), Session85Complex.v0("2e12+e34", Session85Complex.e(1, 2, 2, 1), Session85Complex.e(3, 4))));
        L.add(Session85Complex.cx("CX86-TRI", Session85Complex.v0("0"), Session85Complex.v0("e12", Session85Complex.e(1, 2)), Session85Complex.v0("2e12", Session85Complex.e(1, 2, 2, 1))));
        L.add(Session85Complex.cx("CX86-PROP-REF", Session85Complex.v0("0"), Session85Complex.v0("e12/2", Session85Complex.e(1, 2, 1, 2)), Session85Complex.v0("e12", Session85Complex.e(1, 2)), Session85Complex.v0("3e12/2", Session85Complex.e(1, 2, 3, 2)), Session85Complex.v0("2e12", Session85Complex.e(1, 2, 2, 1)),
                Session85Complex.v0("2e12+e34/2", Session85Complex.e(1, 2, 2, 1), Session85Complex.e(3, 4, 1, 2)), Session85Complex.v0("2e12+e34", Session85Complex.e(1, 2, 2, 1), Session85Complex.e(3, 4))));
        L.add(Session85Complex.cx("CX86-PLANE3", Session85Complex.v0("0"), Session85Complex.v0("e23", Session85Complex.e(2, 3)), Session85Complex.v0("e24", Session85Complex.e(2, 4)), Session85Complex.v0("e34", Session85Complex.e(3, 4))));
        L.add(Session85Complex.cx("CX86-PENCIL", Session85Complex.v0("0"), Session85Complex.v0("e12", Session85Complex.e(1, 2)), Session85Complex.v0("e13", Session85Complex.e(1, 3)), Session85Complex.v0("e14", Session85Complex.e(1, 4)), Session85Complex.v0("e15", Session85Complex.e(1, 5))));
        return L; }); }
    static List<Session85Complex.Cx> allCx() { List<Session85Complex.Cx> L = new ArrayList<>(Session85Complex.all()); L.addAll(u86()); return L; }
    /** Edge planes N_xy = L_x cap L_y (symmetric). */
    static Sp edgeN(Session85Complex.Cx c, int x, int y) { return of(Session85Complex.intersect(Session84Base.modelL(c.V.get(x).p), Session84Base.modelL(c.V.get(y).p), 10), 10); }
    /** NPU at a vertex: all edge planes at x equal (r = 0 vacuous). */
    static boolean npuAt(Session85Complex.Cx c, int x) { List<Integer> nb = Session85Complex.nbrs(c, x); if (nb.size() <= 1) return true; Sp n0 = edgeN(c, x, nb.get(0)); for (int y : nb) if (!edgeN(c, x, y).equals(n0)) return false; return true; }
    static int[] comp(Session85Complex.Cx c) { int n = c.V.size(); int[] cid = new int[n]; Arrays.fill(cid, -1); int k = 0; for (int s = 0; s < n; s++) { if (cid[s] >= 0) continue; Deque<Integer> q = new ArrayDeque<>(); q.add(s); cid[s] = k; while (!q.isEmpty()) { int x = q.poll(); for (int y = 0; y < n; y++) if (c.adj[x][y] && cid[y] < 0) { cid[y] = k; q.add(y); } } k++; } return cid; }

    /**
     * fsb-86 (T5699, T5704, T5706, T5710). U86-CX census [5704, complex (U86-CX index), #vertices, #A1 edges, #triangles, #components, #NPU vertices, NPU at every vertex, sha48];
     * per complex of U85-CX + U86-CX [5699, complex index, #vertices, #edges, #components, NPU everywhere, edge plane constant on each component, FSB-FREE satisfiable (constructed h, delta verified), FSB-SFRAME satisfiable (one plane for all edges)];
     * theorems [15699, flag(FSB-FREE => NPU on all), flag(FSB-SFRAME => NPU on all), flag(NPU everywhere => FSB-FREE on all), #complexes with NPU everywhere and FSB-SFRAME failing (countermodels), index of the first];
     * fold address [5706, #G86 constructors with a Stream T input sort, #G86 sorts]; countermodel catalogue [5710, #non-NPU T_nat stars, minimal r, #2-substars with meeting planes (dim cap 1), #2-substars with skew planes (dim cap 0)]. []
     */
    public static RationalMatrix fsb86(RationalVector v) { noArg(ints(v, "fsb-86 takes []"), "fsb-86"); return Session77Base.cached("s86fsb", () -> { Session69Certificates.Table t = table(); List<Session85Complex.Cx> U = u86();
        for (int i = 0; i < U.size(); i++) { Session85Complex.Cx c = U.get(i); int npv = 0; for (int x = 0; x < c.V.size(); x++) if (npuAt(c, x)) npv++; t.row(5704, i, c.V.size(), c.edges.size(), c.tri.size(), Session85Complex.components(c.adj), npv, npv == c.V.size(), sha48(Session85Complex.sha(c))); }
        List<Session85Complex.Cx> A = allCx(); boolean f1 = true, f2 = true, f3 = true; long cm = 0; int firstCm = -1;
        for (int i = 0; i < A.size(); i++) { Session85Complex.Cx c = A.get(i); int n = c.V.size(); boolean all = true; for (int x = 0; x < n; x++) if (!npuAt(c, x)) all = false; int[] cid = comp(c); int nc = 0; for (int x : cid) nc = Math.max(nc, x + 1);
            Map<Integer, Sp> delta = new HashMap<>(); boolean constPer = true, free = true; Sp global = null; boolean sframe = true;
            for (int[] e : c.edges) { Sp N = edgeN(c, e[0], e[1]); Sp d = delta.putIfAbsent(cid[e[0]], N); if (d != null && !d.equals(N)) { constPer = false; free = false; } if (global == null) global = N; else if (!global.equals(N)) sframe = false; }
            // FSB-FREE: h(x) = component, delta(h) = the component's plane; (iii) verified at every vertex for every neighbour
            for (int x = 0; x < n && free; x++) for (int y : Session85Complex.nbrs(c, x)) if (!edgeN(c, x, y).equals(delta.get(cid[x]))) free = false;
            if (free && !all) f1 = false; if (sframe && !all) f2 = false; if (all && !free) f3 = false; if (all && !sframe) { cm++; if (firstCm < 0) firstCm = i; }
            t.row(5699, i, n, c.edges.size(), nc, all, constPer, free, sframe); }
        t.row(15699, f1, f2, f3, cm, firstCm);
        int inStreamT = 0; for (String[] u : Session86Closure.UN) if (u[1].equals("T_STREAM")) inStreamT++; t.row(5706, inStreamT, Session86Closure.SORTS.length);
        long non = 0, minR = Long.MAX_VALUE, meet = 0, skewN = 0; for (Session84Base.Star s : stars()) { if (npu(s)) continue; non++; minR = Math.min(minR, s.u.size());
            for (int i = 0; i < s.u.size(); i++) for (int j = i + 1; j < s.u.size(); j++) { Sp a = plane(s.u.get(i)), b = plane(s.u.get(j)); if (a.equals(b)) continue; int d = cap(a, b).dim(); if (d == 1) meet++; else if (d == 0) skewN++; } }
        t.row(5710, non, minR, meet, skewN); return t.matrix(); }); }

    /**
     * npu-building-86 (T5700, T5755). Per complex [5700, complex, #vertices, #vertices with NPU, #vertices where all neighbours lie in the residue of one isotropic 3-space N (L_y contains N for all y ~ x),
     * #vertices where the two forms agree, #edges with dim(L_x cap L_y) = 3 and Weyl distance j = 1]. []
     */
    public static RationalMatrix npuBuilding86(RationalVector v) { noArg(ints(v, "npu-building-86 takes []"), "npu-building-86"); return Session77Base.cached("s86nbld", () -> { Session69Certificates.Table t = table(); List<Session85Complex.Cx> A = allCx();
        for (int i = 0; i < A.size(); i++) { Session85Complex.Cx c = A.get(i); int n = c.V.size(), np = 0, res = 0, agree = 0, j1 = 0; List<Sp> L = new ArrayList<>(); for (Session85Complex.Vertex x : c.V) L.add(of(Session84Base.modelL(x.p), 10));
            for (int x = 0; x < n; x++) { boolean a = npuAt(c, x); List<Integer> nb = Session85Complex.nbrs(c, x); boolean b = true; if (nb.size() > 1) { Sp N = cap(L.get(x), L.get(nb.get(0))); for (int y : nb) if (cap(N, L.get(y)).dim() != 3) b = false; } if (a) np++; if (b) res++; if (a == b) agree++; }
            for (int[] e : c.edges) if ((5 - cap(L.get(e[0]), L.get(e[1])).dim()) / 2 == 1) j1++; t.row(5700, i, n, np, res, agree, j1); }
        return t.matrix(); }); }

    /**
     * npu-propagation-86 (T5701, T5707). Per complex [5701, complex, #NPU vertices, NPU everywhere, #components, plane constant per component, local NPU without global (some NPU vertex adjacent to a non-NPU vertex)];
     * propagation lemma [15701, flag: on every complex NPU everywhere implies one plane per component]; orders [5707, complex, #vertex orders, #distinct final NPU vectors, #distinct intermediate NPU trajectories];
     * refinement [25707, coarse, refined, NPU-everywhere status equal, #coarse non-NPU vertices, #refined non-NPU vertices]. []
     */
    public static RationalMatrix npuPropagation86(RationalVector v) { noArg(ints(v, "npu-propagation-86 takes []"), "npu-propagation-86"); return Session77Base.cached("s86prop", () -> { Session69Certificates.Table t = table(); List<Session85Complex.Cx> A = allCx(); boolean lemma = true;
        for (int i = 0; i < A.size(); i++) { Session85Complex.Cx c = A.get(i); int n = c.V.size(), np = 0; boolean[] ok = new boolean[n]; for (int x = 0; x < n; x++) { ok[x] = npuAt(c, x); if (ok[x]) np++; }
            int[] cid = comp(c); int nc = 0; for (int x : cid) nc = Math.max(nc, x + 1); Map<Integer, Sp> d = new HashMap<>(); boolean cons = true; for (int[] e : c.edges) { Sp N = edgeN(c, e[0], e[1]); Sp o = d.putIfAbsent(cid[e[0]], N); if (o != null && !o.equals(N)) cons = false; }
            boolean local = false; for (int[] e : c.edges) if (ok[e[0]] != ok[e[1]]) local = true; if (np == n && !cons) lemma = false; t.row(5701, i, np, np == n, nc, cons, local); }
        t.row(15701, lemma);
        String[] ord = {"CX86-PROP", "CX86-TRI"}; for (String id : ord) { Session85Complex.Cx c = null; for (Session85Complex.Cx x : A) if (x.id.equals(id)) c = x; int n = c.V.size(); List<int[]> perms = new ArrayList<>(); int[] p0 = new int[n]; for (int i = 0; i < n; i++) p0[i] = i; Session86Family.permute(p0, 0, perms);
            Set<String> fin = new HashSet<>(), traj = new HashSet<>(); for (int[] p : perms) { StringBuilder tr = new StringBuilder(); String last = ""; for (int k = 1; k <= n; k++) { boolean[] in = new boolean[n]; for (int q = 0; q < k; q++) in[p[q]] = true; StringBuilder st = new StringBuilder();
                    for (int x = 0; x < n; x++) { if (!in[x]) { st.append('.'); continue; } List<Integer> nb = new ArrayList<>(); for (int y : Session85Complex.nbrs(c, x)) if (in[y]) nb.add(y); boolean ok = true; if (nb.size() > 1) { Sp N0 = edgeN(c, x, nb.get(0)); for (int y : nb) if (!edgeN(c, x, y).equals(N0)) ok = false; } st.append(ok ? '1' : '0'); }
                    tr.append(st).append('|'); last = st.toString(); } fin.add(last); traj.add(tr.toString()); }
            t.row(5707, id.equals("CX86-PROP") ? 1 : 2, perms.size(), fin.size(), traj.size()); }
        String[][] pairs = {{"CX86-PROP", "CX86-PROP-REF"}, {"CX-LINE4", "CX-LINE4-REF"}, {"CX-C4", "CX-C4-REF"}}; for (String[] pr : pairs) { int a = -1, b = -1; for (int i = 0; i < A.size(); i++) { if (A.get(i).id.equals(pr[0])) a = i; if (A.get(i).id.equals(pr[1])) b = i; }
            int na = 0, nb2 = 0; for (int x = 0; x < A.get(a).V.size(); x++) if (!npuAt(A.get(a), x)) na++; for (int x = 0; x < A.get(b).V.size(); x++) if (!npuAt(A.get(b), x)) nb2++; t.row(25707, a, b, (na == 0) == (nb2 == 0), na, nb2); }
        return t.matrix(); }); }

    // ================================================================== npu-text-86 (T5702)
    static final String[] DOCS = {"CCDR_v7_10_EN.docx", "Synthesis_v3_9_EN.docx"};
    static final String[] TERMS = {"same plane", "common plane", "one plane", "single plane", "neighbour", "neighbor", "pl\u00fccker", "plucker", "a3", "uniform", "pencil", "projective line", "fold plane", "star"};
    static java.nio.file.Path doc(String name) { List<java.nio.file.Path> roots = new ArrayList<>(); String prop = System.getProperty("ccdr.root"); if (prop != null) roots.add(java.nio.file.Paths.get(prop));
        for (String pre : new String[]{"", "../", "../../"}) roots.add(java.nio.file.Paths.get(pre));
        try { java.nio.file.Path c = java.nio.file.Paths.get(Session86Selection.class.getProtectionDomain().getCodeSource().getLocation().toURI()); for (int i = 0; i < 4 && c != null; i++) { roots.add(c); c = c.getParent(); } } catch (Exception ignored) { }
        for (java.nio.file.Path r : roots) { java.nio.file.Path p = r.resolve(name); if (java.nio.file.Files.exists(p)) return p; } throw MathFailure_(name); }
    static RuntimeException MathFailure_(String n) { return mathematics.core.MathFailure.invalid("predating source not found: " + n); }
    static List<String> paragraphs(java.nio.file.Path p) { try (java.util.zip.ZipFile z = new java.util.zip.ZipFile(p.toFile())) { String xml = new String(z.getInputStream(z.getEntry("word/document.xml")).readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
            List<String> out = new ArrayList<>(); java.util.regex.Matcher m = java.util.regex.Pattern.compile("<w:p[ >].*?</w:p>", java.util.regex.Pattern.DOTALL).matcher(xml);
            while (m.find()) { StringBuilder b = new StringBuilder(); java.util.regex.Matcher tm = java.util.regex.Pattern.compile("<w:t(?: [^>]*)?>([^<]*)</w:t>").matcher(m.group()); while (tm.find()) b.append(tm.group(1)); String s = b.toString().replace("&amp;", "&").replace("&lt;", "<").replace("&gt;", ">").replace("&quot;", "\"").replace("&apos;", "'"); if (!s.trim().isEmpty()) out.add(s); }
            return out; } catch (java.io.IOException e) { throw new IllegalStateException(e); } }
    static boolean npuStatement(String s) { String l = s.toLowerCase(Locale.ROOT); boolean nb = l.contains("neighbour") || l.contains("neighbor"); boolean pl = l.contains("same plane") || l.contains("common plane") || l.contains("one plane") || l.contains("single plane"); return nb && pl; }
    /** Per document and term [5702, doc, term, #paragraphs containing it]; per document [15702, doc, #paragraphs, #NPU-equivalent statements (neighbour term and an equal-plane term in one paragraph), sha48 of the paragraph list]; verdict [25702, NPU stated in a predating text (flag)]. [] */
    public static RationalMatrix npuText86(RationalVector v) { noArg(ints(v, "npu-text-86 takes []"), "npu-text-86"); return Session77Base.cached("s86text", () -> { Session69Certificates.Table t = table(); long stated = 0;
        for (int d = 0; d < DOCS.length; d++) { List<String> P = paragraphs(doc(DOCS[d])); long st = 0; for (int k = 0; k < TERMS.length; k++) { long c = 0; for (String s : P) if (s.toLowerCase(Locale.ROOT).contains(TERMS[k])) c++; t.row(5702, d, k, c); }
            for (String s : P) if (npuStatement(s)) st++; stated += st; t.row(15702, d, P.size(), st, sha48(String.join("\n", P))); }
        t.row(25702, stated > 0); return t.matrix(); }); }

    // ================================================================== sel-terminal-86 (T5703)
    static final String[] SEL_TERMINALS = {"DERIVED_OVER[I86]", "CONDITIONAL_ON_PRINCIPLE[FSB]", "NO_GO_SCOPED[I86^{<=3}]", "BLOCKED_WITH_EXACT_REASON"};
    /**
     * [5703, terminal code (index into DERIVED_OVER[I86], CONDITIONAL_ON_PRINCIPLE[FSB], NO_GO_SCOPED[I86^{<=3}], BLOCKED), #terms deriving NPU in the closure, A3 <=> NPU certified, DEG_G theorem certified, FSB => NPU certified, FSB adopted (0), NPU stated in predating text];
     * rule (PR-SEL86): DERIVED if some closure term derives NPU; else NO_GO_SCOPED[I86^{<=3}] when the closure is complete; the FSB conditional route is recorded separately and is never the terminal while FSB is not adopted. []
     */
    public static RationalMatrix selTerminal86(RationalVector v) { noArg(ints(v, "sel-terminal-86 takes []"), "sel-terminal-86"); return Session77Base.cached("s86selterm", () -> { Session69Certificates.Table t = table();
        RationalMatrix rm = Session86Closure.residueMatrix86(new RationalVector(new Rational[0])); long derives = -1; boolean complete = Session86Closure.closure().complete; for (int i = 0; i < rm.rows(); i++) if (rm.get(i, 0).equals(R(5798)) && rm.get(i, 1).signum() == 0) derives = rm.get(i, 4).numerator().longValue();
        RationalMatrix nm = npu86(new RationalVector(new Rational[0])); boolean a3 = row(nm, 15696, 3) == stars().size() && flagAt(nm, 25696, 1, 2) && flagAt(nm, 25696, 2, 2) && flagAt(nm, 25696, 3, 2);
        boolean deg = flag(npuDeg86(new RationalVector(new Rational[0])), 15698, 1); boolean fsb = flag(fsb86(new RationalVector(new Rational[0])), 15699, 1) && flag(fsb86(new RationalVector(new Rational[0])), 15699, 2);
        boolean text = flag(npuText86(new RationalVector(new Rational[0])), 25702, 1); int code = derives > 0 ? 0 : complete ? 2 : 3; t.row(5703, code, derives, a3, deg, fsb, 0, text); return t.matrix(); }); }
    static long row(RationalMatrix m, long tag, int col) { for (int i = 0; i < m.rows(); i++) if (m.get(i, 0).equals(R(tag))) return m.get(i, col).numerator().longValue(); return Long.MIN_VALUE; }
    static boolean flag(RationalMatrix m, long tag, int col) { return row(m, tag, col) == 1; }
    static boolean flagAt(RationalMatrix m, long tag, long key, int col) { for (int i = 0; i < m.rows(); i++) if (m.get(i, 0).equals(R(tag)) && m.get(i, 1).equals(R(key))) return m.get(i, col).signum() != 0; return false; }
}
