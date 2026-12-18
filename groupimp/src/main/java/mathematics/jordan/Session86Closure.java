package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.RationalComplex;

import java.util.*;
import java.util.concurrent.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;

/**
 * Session 86 Block G (T5796-T5798): the frozen typed constructor grammar G86 (PR-CL86), the finite closure I86^{<=3} and the residue x term matrix.
 * <p>Terms are enumerated syntactically (seeds, 21 unary constructors, commutative sum / cap on V, D, L2, G, A, ordered tensor / dsum / quot on V x V, idx[b] at depth 1)
 * under the normal forms NF1-NF5 only, in the frozen generation order; the canonical-id list is hashed. Every term is evaluated exactly on each of the 84 U83 T_nat stars
 * (subspaces over Q(i); L3, S2, S3 and the terminal sorts T, P, Q by their exact dimension formulas from constructed subspaces; R by the BWB Euler characteristic of the
 * AD-62 bundle). The residue rules of PR-CL86 then fill the 19 x |terms| matrix. No residue is ever derived by a term; nothing in this class knows an SM value.
 */
public final class Session86Closure {
    private Session86Closure() {}
    static final String[] SORTS = {"V", "D", "L2", "L3", "S2", "S3", "G", "A", "T", "P", "Q", "R"};
    static final int V = 0, D = 1, L2 = 2, L3 = 3, S2 = 4, S3 = 5, G = 6, A = 7, T = 8, P = 9, Q = 10, R = 11;
    static final String[][] UN = {{"ann", "V", "D"}, {"annD", "D", "V"}, {"w2", "V", "L2"}, {"w3", "V", "L3"}, {"s2", "V", "S2"}, {"s3", "V", "S3"}, {"supp", "L2", "V"}, {"core", "L2", "V"},
            {"stabV", "V", "G"}, {"stabL", "L2", "G"}, {"cent", "G", "G"}, {"norm", "G", "G"}, {"der", "G", "G"}, {"fix", "G", "V"}, {"img", "G", "V"}, {"inv2", "G", "L2"},
            {"titsS", "A", "A"}, {"titsC", "A", "A"}, {"avec", "A", "V"}, {"aproj", "A", "V"}, {"adual", "A", "D"}};
    static final String[] COMM = {"V", "D", "L2", "G", "A"};
    static final String[][] ORD = {{"tensor", "T"}, {"dsum", "P"}, {"quot", "Q"}};
    static final String[] SEEDS = {"SUMP", "CAPP", "TOP", "W", "GL", "LX"}; static final int[] SEED_SORT = {V, V, V, L2, G, A};
    static final int NB = 189;
    static int sortOf(String s) { for (int i = 0; i < SORTS.length; i++) if (SORTS[i].equals(s)) return i; throw new IllegalArgumentException(s); }

    /** The enumerated grammar: constructor code (0..20 unary, 100+ sum, 200+ cap, 300 tensor, 301 dsum, 302 quot, -1 seed, -2 idx), arguments, sort, depth, canonical id. */
    static final class Grammar { int n; int[] ctor, a1, a2, sort, depth; String[] id; int[] cumulative = new int[4]; long[][] bySort = new long[4][SORTS.length]; String sha; long nf2, nf4, nf5; }
    private static Grammar GR;
    static synchronized Grammar grammar() { if (GR != null) return GR; Grammar g = new Grammar(); List<int[]> t = new ArrayList<>(); List<String> ids = new ArrayList<>(); Map<String, Integer> pos = new HashMap<>();
        for (int i = 0; i < SEEDS.length; i++) { pos.put(SEEDS[i], ids.size()); ids.add(SEEDS[i]); t.add(new int[]{-1, i, -1, SEED_SORT[i], 0}); }
        g.cumulative[0] = ids.size(); count(g, t, 0);
        for (int d = 1; d <= 3; d++) { int prevN = ids.size(); List<int[]> nw = new ArrayList<>(); List<String> nid = new ArrayList<>();
            for (int x = 0; x < prevN; x++) { int[] tx = t.get(x); String s = SORTS[tx[3]];
                for (int c = 0; c < UN.length; c++) { if (!UN[c][1].equals(s)) continue; String idx = ids.get(x);
                    if (UN[c][0].equals("annD") && idx.startsWith("ann(")) { g.nf4++; continue; } if (UN[c][0].equals("ann") && idx.startsWith("annD(")) { g.nf4++; continue; }
                    nw.add(new int[]{c, x, -1, sortOf(UN[c][2]), tx[4] + 1}); nid.add(UN[c][0] + "(" + idx + ")"); } }
            for (int cs = 0; cs < COMM.length; cs++) { int so = sortOf(COMM[cs]); List<Integer> L = new ArrayList<>(); for (int x = 0; x < prevN; x++) if (t.get(x)[3] == so) L.add(x); L.sort(Comparator.comparing(ids::get));
                for (int i = 0; i < L.size(); i++) { g.nf2 += 2; for (int j = i + 1; j < L.size(); j++) { int x = L.get(i), y = L.get(j); if (Math.max(t.get(x)[4], t.get(y)[4]) != d - 1) continue;
                    nw.add(new int[]{100 + so, x, y, so, d}); nid.add("sum(" + ids.get(x) + "," + ids.get(y) + ")"); nw.add(new int[]{200 + so, x, y, so, d}); nid.add("cap(" + ids.get(x) + "," + ids.get(y) + ")"); } } }
            List<Integer> LV = new ArrayList<>(); for (int x = 0; x < prevN; x++) if (t.get(x)[3] == V) LV.add(x);
            for (int x : LV) for (int y : LV) { if (Math.max(t.get(x)[4], t.get(y)[4]) != d - 1) continue; for (int c = 0; c < 3; c++) { if (c == 2 && x == y) { g.nf5++; continue; }
                nw.add(new int[]{300 + c, x, y, sortOf(ORD[c][1]), d}); nid.add(ORD[c][0] + "(" + ids.get(x) + "," + ids.get(y) + ")"); } }
            for (int k = 0; k < nw.size(); k++) if (nw.get(k)[4] == d && !pos.containsKey(nid.get(k))) { pos.put(nid.get(k), ids.size()); ids.add(nid.get(k)); t.add(nw.get(k)); }
            if (d == 1) for (int b = 0; b < NB; b++) { String s = "idx[" + b + "]"; pos.put(s, ids.size()); ids.add(s); t.add(new int[]{-2, b, -1, R, 1}); }
            g.cumulative[d] = ids.size(); count(g, t, d); }
        g.n = ids.size(); g.ctor = new int[g.n]; g.a1 = new int[g.n]; g.a2 = new int[g.n]; g.sort = new int[g.n]; g.depth = new int[g.n]; g.id = ids.toArray(new String[0]);
        for (int i = 0; i < g.n; i++) { int[] x = t.get(i); g.ctor[i] = x[0]; g.a1[i] = x[1]; g.a2[i] = x[2]; g.sort[i] = x[3]; g.depth[i] = x[4]; }
        g.sha = sha256(String.join("\n", ids)); GR = g; return g; }
    static void count(Grammar g, List<int[]> t, int d) { for (int[] x : t) g.bySort[d][x[3]]++; }
    static String sha256(String s) { try { byte[] h = java.security.MessageDigest.getInstance("SHA-256").digest(s.getBytes(java.nio.charset.StandardCharsets.UTF_8)); StringBuilder b = new StringBuilder(); for (byte x : h) b.append(String.format("%02x", x)); return b.toString(); } catch (Exception e) { throw new IllegalStateException(e); } }

    // ================================================================== evaluation on one star
    static final class Ctx { Sp sump, capp, top, w, gl, lx, v0, vstar; List<Sp> L = new ArrayList<>(); }
    static Ctx ctx(Session84Base.Star s) { Ctx c = new Ctx(); List<Sp> planes = new ArrayList<>(); for (RationalComplex[] u : s.u) planes.add(plane(u));
        c.sump = zero(5); for (Sp p : planes) c.sump = sum(c.sump, p); c.capp = whole(5); for (Sp p : planes) c.capp = cap(c.capp, p); c.top = whole(5);
        c.w = span(10, s.u); c.gl = whole(25); c.lx = Lvac(); for (int i = 0; i < s.u.size(); i++) c.L.add(Ly(s, i));
        List<RationalComplex[]> a = new ArrayList<>(), b = new ArrayList<>(); for (int i = 0; i < 5; i++) { a.add(Qi.unit(10, i)); b.add(Qi.unit(10, 5 + i)); } c.v0 = span(10, a); c.vstar = span(10, b); return c; }
    static final class Eval { final Ctx c; final Map<String, Object> memo = new HashMap<>(); final Map<String, Integer> intern = new HashMap<>(); final List<Sp> vals = new ArrayList<>(); long computations;
        Eval(Ctx c) { this.c = c; }
        int in(Sp x) { Integer i = intern.get(x.key); if (i != null) return i; intern.put(x.key, vals.size()); vals.add(x); return vals.size() - 1; } }

    /** Values per term on one star: for subspace sorts the interned subspace id (>= 0), for dimension-only sorts the dimension; dims[] always the dimension. */
    static int[] evalStar(Grammar g, Session84Base.Star s, long[] rValue, long[] comps) { Eval E = new Eval(ctx(s)); int[] id = new int[g.n], dim = new int[g.n];
        for (int k = 0; k < g.n; k++) { int c = g.ctor[k];
            if (c == -1) { Sp x = seed(E.c, g.a1[k]); id[k] = E.in(x); dim[k] = x.dim(); continue; }
            if (c == -2) { id[k] = -1; dim[k] = (int) rValue[g.a1[k]]; continue; }
            if (c >= 300) { int dx = dim[g.a1[k]], dy = dim[g.a2[k]]; if (c == 300) dim[k] = dx * dy; else if (c == 301) dim[k] = dx + dy; else { final int ix = id[g.a1[k]], iy = id[g.a2[k]]; Sp z = (Sp) cached(E, "capQ", ix, iy, () -> cap(E.vals.get(ix), E.vals.get(iy))); dim[k] = dx - z.dim(); } id[k] = -1; continue; }
            if (c >= 100) { boolean isSum = c < 200; int x = id[g.a1[k]], y = id[g.a2[k]]; Sp r = (Sp) cached(E, isSum ? "sum" : "cap", Math.min(x, y), Math.max(x, y), () -> isSum ? sum(E.vals.get(x), E.vals.get(y)) : cap(E.vals.get(x), E.vals.get(y))); id[k] = E.in(r); dim[k] = r.dim(); continue; }
            String nm = UN[c][0]; int so = g.sort[k];
            if (so == L3 || so == S2 || so == S3) { int kk = dim[g.a1[k]]; dim[k] = (int) (so == L3 ? binom(kk, 3) : so == S2 ? binom(kk + 1, 2) : binom(kk + 2, 3)); id[k] = -1; continue; }
            int x = id[g.a1[k]]; Sp r = (Sp) cached(E, nm, x, -1, () -> unary(E, nm, E.vals.get(x))); id[k] = E.in(r); dim[k] = r.dim(); }
        comps[0] = E.computations; comps[1] = E.vals.size(); return dim; }
    interface Fn { Object get(); }
    static Object cached(Eval E, String nm, int x, int y, Fn f) { String key = nm + "|" + x + "|" + y; Object o = E.memo.get(key); if (o == null) { o = f.get(); E.memo.put(key, o); E.computations++; } return o; }
    static Sp seed(Ctx c, int i) { switch (i) { case 0: return c.sump; case 1: return c.capp; case 2: return c.top; case 3: return c.w; case 4: return c.gl; default: return c.lx; } }

    static Sp unary(Eval E, String nm, Sp U) { Ctx c = E.c;
        switch (nm) {
            case "ann": case "annD": return ann(U);
            case "w2": { List<RationalComplex[]> v = new ArrayList<>(); for (int i = 0; i < U.dim(); i++) for (int j = i + 1; j < U.dim(); j++) v.add(wedge(U.b[i], U.b[j])); return span(10, v); }
            case "supp": { List<RationalComplex[]> v = new ArrayList<>(); for (RationalComplex[] w : U.b) { RationalComplex[][] S = skew(w); for (int j = 0; j < 5; j++) v.add(Qi.column(S, j)); } return span(5, v); }
            case "core": { List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[] w : U.b) { Object[][] cols = new Object[5][]; for (int m = 0; m < 5; m++) cols[m] = Session82Rho.wedge12(Session84Base.F, m, Session84Base.obj(w));
                    for (int tt = 0; tt < 10; tt++) { RationalComplex[] r = new RationalComplex[5]; for (int m = 0; m < 5; m++) r[m] = (RationalComplex) cols[m][tt]; rows.add(r); } } return ker(5, rows); }
            case "stabV": { List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[] xi : ann(U).b) for (RationalComplex[] u : U.b) { RationalComplex[] r = new RationalComplex[25]; for (int a = 0; a < 5; a++) for (int b = 0; b < 5; b++) r[5 * a + b] = xi[a].multiply(u[b]); rows.add(r); } return ker(25, rows); }
            case "stabL": { List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[] eta : ann(U).b) for (RationalComplex[] w : U.b) { RationalComplex[] r = new RationalComplex[25];
                    for (int e = 0; e < 25; e++) { RationalComplex s = Qi.ZERO; for (int i = 0; i < 10; i++) { if (Qi.isZero(eta[i])) continue; for (int j = 0; j < 10; j++) if (RHO[e][i][j] != 0 && !Qi.isZero(w[j])) s = s.add(eta[i].multiply(w[j]).multiply(cq(RHO[e][i][j]))); } r[e] = s; } rows.add(r); } return ker(25, rows); }
            case "cent": { List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[] y : U.b) { RationalComplex[][] Y = mat5(y); for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) { RationalComplex[] r = Qi.zeros(25);
                    for (int b = 0; b < 5; b++) r[5 * i + b] = r[5 * i + b].add(Y[b][j]); for (int a = 0; a < 5; a++) r[5 * a + j] = r[5 * a + j].subtract(Y[i][a]); rows.add(r); } } return ker(25, rows); }
            case "norm": { List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[] eta : ann(U).b) { RationalComplex[][] H = mat5(eta); for (RationalComplex[] y : U.b) { RationalComplex[][] Y = mat5(y); RationalComplex[] r = Qi.zeros(25);
                    for (int a = 0; a < 5; a++) for (int b = 0; b < 5; b++) { RationalComplex s = Qi.ZERO; for (int j = 0; j < 5; j++) s = s.add(H[a][j].multiply(Y[b][j])); for (int i = 0; i < 5; i++) s = s.subtract(H[i][b].multiply(Y[i][a])); r[5 * a + b] = s; } rows.add(r); } } return ker(25, rows); }
            case "der": { List<RationalComplex[]> v = new ArrayList<>(); for (int i = 0; i < U.dim(); i++) for (int j = i + 1; j < U.dim(); j++) v.add(flat5(Qi.commutator(mat5(U.b[i]), mat5(U.b[j])))); return span(25, v); }
            case "fix": { List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[] y : U.b) rows.addAll(Arrays.asList(mat5(y))); return ker(5, rows); }
            case "img": { List<RationalComplex[]> v = new ArrayList<>(); for (RationalComplex[] y : U.b) { RationalComplex[][] Y = mat5(y); for (int j = 0; j < 5; j++) v.add(Qi.column(Y, j)); } return span(5, v); }
            case "inv2": { List<RationalComplex[]> rows = new ArrayList<>(); for (RationalComplex[] y : U.b) rows.addAll(Arrays.asList(rho(y))); return ker(10, rows); }
            case "titsS": { Sp o = zero(10); for (Sp L : c.L) o = sum(o, cap(U, L)); return o; }
            case "titsC": { Sp o = U; for (Sp L : c.L) o = cap(o, L); return o; }
            case "avec": { Sp x = cap(U, c.v0); List<RationalComplex[]> v = new ArrayList<>(); for (RationalComplex[] y : x.b) v.add(Arrays.copyOf(y, 5)); return span(5, v); }
            case "aproj": { List<RationalComplex[]> v = new ArrayList<>(); for (RationalComplex[] y : U.b) v.add(Arrays.copyOf(y, 5)); return span(5, v); }
            case "adual": { Sp x = cap(U, c.vstar); List<RationalComplex[]> v = new ArrayList<>(); for (RationalComplex[] y : x.b) v.add(Arrays.copyOfRange(y, 5, 10)); return span(5, v); }
            default: throw new IllegalStateException(nm); } }

    // ================================================================== closure over the 84 stars
    static final class Closure { Grammar g; int stars; int[][] dim; long computations, distinct; boolean complete; long[] rValue; boolean[] npu; int firstNonNpu, cmA1, cmNdist; long cells; }
    private static Closure CL;
    static synchronized Closure closure() { if (CL != null) return CL; Grammar g = grammar(); List<Session84Base.Star> S = stars(); Closure c = new Closure(); c.g = g; c.stars = S.size(); c.rValue = new long[NB];
        for (int b = 0; b < NB; b++) c.rValue[b] = Session86Family.chi(b); need(g.n <= 1000000 && (long) g.n * S.size() <= 25000000L, "PR-CL86 budget");
        c.npu = new boolean[S.size()]; c.firstNonNpu = -1; for (int i = 0; i < S.size(); i++) { c.npu[i] = npu(S.get(i)); if (!c.npu[i] && c.firstNonNpu < 0) c.firstNonNpu = i; }
        List<Session83Universe.Model> M = Session83Universe.models(); c.cmA1 = -1; c.cmNdist = -1; for (int i = 0; i < M.size(); i++) { Session83Universe.Eval v = Session83Universe.eval(M.get(i)); if (c.cmA1 < 0 && v.ndist && !v.a1all) c.cmA1 = i; if (c.cmNdist < 0 && v.a1all && !v.ndist) c.cmNdist = i; }
        for (Session84Base.Star s : S) ctx(s); // warm shared memo-backed star data in this thread
        c.dim = new int[S.size()][]; long[][] comps = new long[S.size()][2]; ExecutorService ex = Executors.newFixedThreadPool(Math.max(1, Math.min(8, Runtime.getRuntime().availableProcessors()))); List<Future<?>> fs = new ArrayList<>();
        for (int i = 0; i < S.size(); i++) { final int ii = i; fs.add(ex.submit(() -> { c.dim[ii] = evalStar(g, S.get(ii), c.rValue, comps[ii]); })); }
        try { for (Future<?> f : fs) f.get(); } catch (Exception e) { throw new IllegalStateException(e); } finally { ex.shutdown(); }
        for (long[] x : comps) { c.computations += x[0]; c.distinct += x[1]; } c.cells = (long) g.n * S.size(); c.complete = true; CL = c; return c; }

    // ================================================================== residue rules (PR-CL86)
    static final String[] RES = {"NPU", "A1", "N_DIST", "X23a", "ISO_CARRIER", "S6.count", "S6.completeW", "S6.align", "X_GAUGE", "SEL_B", "X_TENSOR", "X_TENSOR_SECT", "CLIFFOLD", "D_FOLD", "H_UNIQUE", "EXT_SEDS3", "INT_FLUX_SELECT", "INT_T2FLUX", "SCALAR_U1_FLUX"};
    /** Cell code: 0 FAILS[CM-NPU], 1 FAILS[CM-A1], 2 FAILS[CM-NDIST], 3 FAILS[CM-ISO], 4 FAILS[(star, dim)], 5 NOT_APPLICABLE[type], 6 FAILS[IDX-VALUE], 7 NOT_APPLICABLE[multiplicity: dim 3 on all stars], 8 DERIVES (never assigned by a rule). */
    static int code(Closure c, int r, int k) { int so = c.g.sort[k];
        switch (r) { case 0: return 0; case 1: case 3: return 1; case 2: return 2; case 4: return 3;
            case 5: { if (so == R) return 6; return firstNon3(c, k) >= 0 ? 4 : 7; }
            case 6: case 7: return so == R ? 3 : 5; default: return 5; } }
    static int firstNon3(Closure c, int k) { for (int s = 0; s < c.stars; s++) if (c.dim[s][k] != 3) return s; return -1; }
    static String cell(Closure c, int r, int k) { int x = code(c, r, k); switch (x) { case 0: return "F:CM-NPU"; case 1: return "F:CM-A1"; case 2: return "F:CM-NDIST"; case 3: return "F:CM-ISO";
            case 4: { int s = firstNon3(c, k); return "F:s" + s + "d" + c.dim[s][k]; } case 6: return "F:IDX" + c.dim[0][k]; case 7: return "NA:MULT"; default: return "NA:TYPE"; } }

    /**
     * grammar-86 (T5796). Rows [5796, depth, cumulative #terms, #terms of each sort V, D, L2, L3, S2, S3, G, A, T, P, Q, R (cumulative)];
     * [15796, #terms, sha48 of the canonical-id list, #NF2 skips (idempotent pairs), #NF4 skips (double annihilators), #NF5 skips (quot(t, t)), #unary constructors, #seeds, #bundle parameters]. []
     */
    public static RationalMatrix grammar86(RationalVector v) { noArg(ints(v, "grammar-86 takes []"), "grammar-86"); return Session77Base.cached("s86gram", () -> { Session69Certificates.Table t = table(); Grammar g = grammar();
        for (int d = 0; d <= 3; d++) { Object[] r = new Object[2 + SORTS.length]; r[0] = d; r[1] = g.cumulative[d]; for (int s = 0; s < SORTS.length; s++) r[2 + s] = g.bySort[d][s]; t.row(5796, r); }
        t.row(15796, g.n, sha48(g.sha), g.nf2, g.nf4, g.nf5, UN.length, SEEDS.length, NB); return t.matrix(); }); }
    /**
     * closure-86 (T5797). Rows [5797, #terms, #stars, #cells, #distinct constructor evaluations (summed over stars), #distinct subspaces (summed), complete flag, budget max terms, budget max cells];
     * per sort [25797, sort, #terms, #terms with one dimension on all stars, #terms with dimension 3 on all stars, min dim, max dim]; countermodels [35797, CM-NPU star index (T_nat order), U83 index of CM-A1, U83 index of CM-NDIST, #NPU stars, #non-NPU stars]. []
     */
    public static RationalMatrix closure86(RationalVector v) { noArg(ints(v, "closure-86 takes []"), "closure-86"); return Session77Base.cached("s86clo", () -> { Session69Certificates.Table t = table(); Closure c = closure(); Grammar g = c.g;
        t.row(5797, g.n, c.stars, c.cells, c.computations, c.distinct, c.complete, 1000000, 25000000);
        for (int so = 0; so < SORTS.length; so++) { long n = 0, cons = 0, three = 0; int mn = Integer.MAX_VALUE, mx = Integer.MIN_VALUE; for (int k = 0; k < g.n; k++) { if (g.sort[k] != so) continue; n++; boolean same = true; for (int s = 0; s < c.stars; s++) { int d = c.dim[s][k]; mn = Math.min(mn, d); mx = Math.max(mx, d); if (d != c.dim[0][k]) same = false; } if (same) cons++; if (firstNon3(c, k) < 0) three++; }
            t.row(25797, so, n, cons, three, n == 0 ? 0 : mn, n == 0 ? 0 : mx); }
        long np = 0; for (boolean b : c.npu) if (b) np++; t.row(35797, c.firstNonNpu, c.cmA1, c.cmNdist, np, c.stars - np); return t.matrix(); }); }
    /**
     * residue-matrix-86 (T5798, T5698). Per residue [5798, residue index, #FAILS cells, #NOT_APPLICABLE cells, #DERIVES cells (0), #UNDECIDED (0), #distinct cell codes]; summary [15798, #residues, #terms, #cells, sha48 of the full matrix text];
     * separation diagnostic on depth <= 2 [35798, #terms of depth <= 2, #terms whose dimension separates NPU from non-NPU stars, index of the first such term, its depth, its dimension on NPU stars]. []
     */
    public static RationalMatrix residueMatrix86(RationalVector v) { noArg(ints(v, "residue-matrix-86 takes []"), "residue-matrix-86"); return Session77Base.cached("s86rm", () -> { Session69Certificates.Table t = table(); Closure c = closure(); Grammar g = c.g;
        StringBuilder all = new StringBuilder();
        for (int r = 0; r < RES.length; r++) { long f = 0, na = 0; Set<String> codes = new TreeSet<>(); for (int k = 0; k < g.n; k++) { String x = cell(c, r, k); codes.add(x.startsWith("F:s") ? "F:s" : x.startsWith("F:IDX") ? "F:IDX" : x); if (x.startsWith("F")) f++; else na++; all.append(x).append(k + 1 < g.n ? '\t' : '\n'); }
            t.row(5798, r, f, na, 0, 0, codes.size()); }
        t.row(15798, RES.length, g.n, (long) RES.length * g.n, sha48(all.toString()));
        long n2 = 0, sep = 0; int first = -1; for (int k = 0; k < g.n; k++) { if (g.depth[k] > 2) continue; n2++; Set<Integer> a = new HashSet<>(), b = new HashSet<>(); for (int s = 0; s < c.stars; s++) (c.npu[s] ? a : b).add((int) c.dim[s][k]);
            boolean disjoint = true; for (int x : a) if (b.contains(x)) disjoint = false; if (disjoint && !a.isEmpty() && !b.isEmpty()) { sep++; if (first < 0) first = k; } }
        int fd = -1; if (first >= 0) for (int s = 0; s < c.stars; s++) if (c.npu[s]) { fd = c.dim[s][first]; break; }
        t.row(35798, n2, sep, first, first < 0 ? -1 : g.depth[first], fd); return t.matrix(); }); }

    /** Writes the full matrix (one line per term: index, depth, sort, canonical id, dimension vector over the 84 stars, then the 19 cells) as gzip TSV; returns the SHA-256 of the uncompressed text. */
    public static String writeMatrix(java.nio.file.Path p) throws java.io.IOException { Closure c = closure(); Grammar g = c.g; java.security.MessageDigest md; try { md = java.security.MessageDigest.getInstance("SHA-256"); } catch (Exception e) { throw new IllegalStateException(e); }
        if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        try (java.io.Writer w = new java.io.OutputStreamWriter(new java.util.zip.GZIPOutputStream(java.nio.file.Files.newOutputStream(p)), java.nio.charset.StandardCharsets.UTF_8)) {
            StringBuilder h = new StringBuilder("index\tdepth\tsort\tid\tdims"); for (String r : RES) h.append('\t').append(r); h.append('\n'); w.write(h.toString()); md.update(h.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
            for (int k = 0; k < g.n; k++) { StringBuilder b = new StringBuilder(); b.append(k).append('\t').append(g.depth[k]).append('\t').append(SORTS[g.sort[k]]).append('\t').append(g.id[k]).append('\t');
                for (int s = 0; s < c.stars; s++) b.append(s > 0 ? "," : "").append(c.dim[s][k]); for (int r = 0; r < RES.length; r++) b.append('\t').append(cell(c, r, k)); b.append('\n'); w.write(b.toString()); md.update(b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8)); } }
        StringBuilder o = new StringBuilder(); for (byte x : md.digest()) o.append(String.format("%02x", x)); return o.toString(); }
}
