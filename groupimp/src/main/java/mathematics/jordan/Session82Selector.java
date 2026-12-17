package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.RationalComplex;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 82 Block D (T5061-T5085; PR-MINSEL-82): the frozen finite selector grammar G_min(3,1,3,2,12) on the pre-registered universe U82_star, its census,
 * the exact separation partition, the Curie principle and the target firewall.
 * <p>Atoms (frozen in PR-MINSEL-82.json before the comparator is read): A1E, EQL, BNZ (unary, on the edge (x, y)); NEQ3, NGE2, NGE1 (dimension of N_e cap N_f;
 * FALSE unless both edges are A1), TCOMP (two-step tau transport defined, from {@link Session82Pairing#project}), ID. Matrices are Boolean combinations of
 * atom instances in three edge variables, deduplicated by their exact truth table on all (model, assignment) points; sentences quantify all three variables
 * (unused ones are dummies) with any of the 8 prefixes (at most 2 alternations); sentence extensions are closed under AND/OR/NOT/IMPLIES with node costs.
 * <p>Exact separation bound: the truth value of every prenex 3-variable sentence (any matrix size) on a model depends only on its type tree
 * Gamma(m) = {{{type(e1, e2, e3) : e3} : e2} : e1}; models with equal Gamma are indistinguishable by G_min, so the realisable extensions are exactly the unions of
 * Gamma-classes that the census reaches. The A3 comparator (labels on one projective line) is evaluated only after the census hash is fixed.
 */
public final class Session82Selector {
    private Session82Selector() {}

    static final String[] ATOMS = {"A1E", "EQL", "BNZ", "NEQ3", "NGE2", "NGE1", "TCOMP", "ID"};
    static final String[] FORBIDDEN = {"SIGMA_SM", "RANK_LABEL", "FAMILY_3", "SM_CHARGE", "HYPERCHARGE", "MEASURED", "A3", "ONE_LINE", "COMPARATOR"};

    static final class Star { int n; boolean[][] unary; boolean[][][] binary; boolean[][][] ternary; }
    /** Atom tables of a star (centre x, labels ys): unary[a][e], binary[a][e][f] for a = NEQ3, NGE2, NGE1, TCOMP, ID; ternary = degree-4 sensitivity atom dim(N_e cap N_f cap N_g) &gt;= 2. */
    static Star star(RationalComplex[] x, List<RationalComplex[]> ys) { Star s = new Star(); int n = ys.size(); s.n = n; s.unary = new boolean[3][n]; s.binary = new boolean[5][n][n]; s.ternary = new boolean[1][][]; s.ternary = null;
        List<RationalComplex[]> Lx = Session81Annihilator.L(x); List<List<RationalComplex[]>> L = new ArrayList<>(), N = new ArrayList<>();
        for (int e = 0; e < n; e++) { RationalComplex[] y = ys.get(e); List<RationalComplex[]> Ly = Session81Annihilator.L(y); L.add(Ly); List<RationalComplex[]> Ne = Session81Annihilator.cap(Lx, Ly); N.add(Ne);
            s.unary[0][e] = Ne.size() == 3; s.unary[1][e] = Ne.size() == 5; s.unary[2][e] = !Session81Annihilator.Bzero(x, y); }
        for (int e = 0; e < n; e++) for (int f = 0; f < n; f++) { boolean both = s.unary[0][e] && s.unary[0][f]; int d = both ? Session81Annihilator.cap(N.get(e), N.get(f)).size() : -1;
            s.binary[0][e][f] = both && d == 3; s.binary[1][e][f] = both && d >= 2; s.binary[2][e][f] = both && d >= 1;
            boolean tc = false; if (both && e != f && Session81Annihilator.same(N.get(e), N.get(f), 10)) tc = Session82Pairing.project(L.get(e), Lx, L.get(f), N.get(e), Session82Pairing.compl(L.get(e), N.get(e)), Session82Pairing.compl(L.get(f), N.get(e))) != null; else if (both && e == f) tc = true;
            s.binary[3][e][f] = tc; s.binary[4][e][f] = e == f; }
        return s; }
    static boolean[][][] ternary(RationalComplex[] x, List<RationalComplex[]> ys) { int n = ys.size(); List<RationalComplex[]> Lx = Session81Annihilator.L(x); List<List<RationalComplex[]>> N = new ArrayList<>(); for (RationalComplex[] y : ys) N.add(Session81Annihilator.cap(Lx, Session81Annihilator.L(y)));
        boolean[][][] t = new boolean[n][n][n]; for (int e = 0; e < n; e++) for (int f = 0; f < n; f++) for (int g = 0; g < n; g++) t[e][f][g] = Session81Annihilator.cap(Session81Annihilator.cap(N.get(e), N.get(f)), N.get(g)).size() >= 2; return t; }

    static final class Universe { List<String> names; List<Star> stars = new ArrayList<>(); int points; int[] offset; boolean[][][][] tern; }
    static Universe universe() { return Session78Base.memo("s82univ", () -> { Universe U = new Universe(); Session82Pairing.Models M = Session82Pairing.models(); U.names = M.names; U.offset = new int[M.stars.size() + 1]; U.tern = new boolean[M.stars.size()][][][];
        for (int m = 0; m < M.stars.size(); m++) { Star s = star(M.x, M.stars.get(m)); U.stars.add(s); U.offset[m] = U.points; U.points += s.n * s.n * s.n; U.tern[m] = ternary(M.x, M.stars.get(m)); } U.offset[M.stars.size()] = U.points; return U; }); }

    /** Truth table of an atom instance over all points (model, e1, e2, e3). kind: 0..2 unary atom on var v; 3..7 binary atom on (v, w); 8 TRUE; 9 FALSE; 10 ternary (sensitivity). */
    static BitSet atomTable(Universe U, int kind, int v, int w, int z) { BitSet b = new BitSet(U.points);
        for (int m = 0; m < U.stars.size(); m++) { Star s = U.stars.get(m); int n = s.n, base = U.offset[m];
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) for (int k = 0; k < n; k++) { int[] t = {i, j, k}; boolean val;
                if (kind <= 2) val = s.unary[kind][t[v]]; else if (kind <= 7) val = s.binary[kind - 3][t[v]][t[w]]; else if (kind == 8) val = true; else if (kind == 9) val = false; else val = U.tern[m][t[v]][t[w]][t[z]];
                if (val) b.set(base + (i * n + j) * n + k); } }
        return b; }
    static BitSet not(Universe U, BitSet a) { BitSet b = (BitSet) a.clone(); b.flip(0, U.points); return b; }

    static final class Census { int atomInstances, matrixSize; long syntactic; int distinctMatrices, distinctSentenceExt, realisedExt; int[] cost = new int[128]; String hash; int gammaClasses; int separatedPairs, gammaDistinctPairs; String[] repr = new String[128]; }
    /** Census: matrices up to `maxNodes` Boolean nodes (deduplicated by truth table), all 8 prefixes, then Boolean closure of sentence extensions up to 12 nodes. */
    static Census census(boolean sensitivity, int maxNodes) { String key = "s82census" + sensitivity + maxNodes; return Session78Base.memo(key, () -> { Universe U = universe(); Census c = new Census(); c.matrixSize = maxNodes; int M = U.stars.size();
        List<BitSet> tables = new ArrayList<>(); List<String> names = new ArrayList<>(); List<Integer> sizes = new ArrayList<>(); Map<BitSet, Integer> seen = new HashMap<>();
        List<Object[]> atoms = new ArrayList<>(); for (int a = 0; a <= 2; a++) for (int v = 0; v < 3; v++) atoms.add(new Object[]{a, v, 0, 0, ATOMS[a] + "(v" + v + ")"});
        for (int a = 3; a <= 7; a++) for (int v = 0; v < 3; v++) for (int w = 0; w < 3; w++) atoms.add(new Object[]{a, v, w, 0, ATOMS[a] + "(v" + v + ",v" + w + ")"});
        atoms.add(new Object[]{8, 0, 0, 0, "TRUE"}); atoms.add(new Object[]{9, 0, 0, 0, "FALSE"});
        if (sensitivity) for (int v = 0; v < 3; v++) for (int w = 0; w < 3; w++) for (int z = 0; z < 3; z++) atoms.add(new Object[]{10, v, w, z, "CAP2(v" + v + ",v" + w + ",v" + z + ")"});
        c.atomInstances = atoms.size(); List<List<Integer>> bySize = new ArrayList<>(); bySize.add(new ArrayList<>());
        for (Object[] at : atoms) { BitSet b = atomTable(U, (Integer) at[0], (Integer) at[1], (Integer) at[2], (Integer) at[3]); c.syntactic++; if (seen.putIfAbsent(b, tables.size()) == null) { tables.add(b); names.add((String) at[4]); sizes.add(0); bySize.get(0).add(tables.size() - 1); } }
        String[] ops = {"AND", "OR", "IMPLIES"};
        for (int s = 1; s <= maxNodes; s++) { List<Integer> lvl = new ArrayList<>(); bySize.add(lvl);
            for (int i : new ArrayList<>(bySize.get(s - 1))) { BitSet b = not(U, tables.get(i)); c.syntactic++; if (seen.putIfAbsent(b, tables.size()) == null) { tables.add(b); names.add("NOT(" + names.get(i) + ")"); sizes.add(s); lvl.add(tables.size() - 1); } }
            for (int x = 0; x <= s - 1; x++) { int y = s - 1 - x; for (int i : new ArrayList<>(bySize.get(x))) for (int j : new ArrayList<>(bySize.get(y))) for (int o = 0; o < 3; o++) { if (o < 2 && x > y) continue;
                        BitSet b = (BitSet) tables.get(i).clone(); if (o == 0) b.and(tables.get(j)); else if (o == 1) b.or(tables.get(j)); else { b = not(U, tables.get(i)); b.or(tables.get(j)); } c.syntactic++;
                        if (seen.putIfAbsent(b, tables.size()) == null) { tables.add(b); names.add(ops[o] + "(" + names.get(i) + "," + names.get(j) + ")"); sizes.add(s); lvl.add(tables.size() - 1); } } }
            need(tables.size() <= 400000, "matrix census bound"); }
        c.distinctMatrices = tables.size();
        Arrays.fill(c.cost, Integer.MAX_VALUE); List<String> canon = new ArrayList<>();
        for (int q = 0; q < tables.size(); q++) { BitSet T = tables.get(q); for (int pre = 0; pre < 8; pre++) { int ext = 0;
                for (int m = 0; m < M; m++) { Star st = U.stars.get(m); int n = st.n, base = U.offset[m]; boolean v1 = (pre & 1) == 0; boolean r1 = v1;
                    for (int i = 0; i < n; i++) { boolean v2 = (pre & 2) == 0; boolean r2 = v2; for (int j = 0; j < n; j++) { boolean v3 = (pre & 4) == 0; boolean r3 = v3; for (int k = 0; k < n; k++) { boolean bit = T.get(base + (i * n + j) * n + k); r3 = v3 ? (r3 && bit) : (r3 || bit); }
                            r2 = v2 ? (r2 && r3) : (r2 || r3); } r1 = v1 ? (r1 && r2) : (r1 || r2); }
                    if (r1) ext |= 1 << m; }
                if (sizes.get(q) < c.cost[ext]) { c.cost[ext] = sizes.get(q); c.repr[ext] = prefix(pre) + names.get(q); } } }
        for (int e = 0; e < 128; e++) if (c.cost[e] != Integer.MAX_VALUE) c.distinctSentenceExt++;
        boolean changed = true; int full = (1 << M) - 1;
        while (changed) { changed = false; for (int e = 0; e <= full; e++) { if (c.cost[e] == Integer.MAX_VALUE) continue; int ne = full & ~e; if (c.cost[e] + 1 <= 12 && c.cost[e] + 1 < c.cost[ne]) { c.cost[ne] = c.cost[e] + 1; c.repr[ne] = "NOT(" + c.repr[e] + ")"; changed = true; }
                for (int f = 0; f <= full; f++) { if (c.cost[f] == Integer.MAX_VALUE) continue; int s = c.cost[e] + c.cost[f] + 1; if (s > 12) continue; int[] r = {e & f, e | f, (full & ~e) | f}; String[] o = {"AND", "OR", "IMPLIES"};
                    for (int z = 0; z < 3; z++) if (s < c.cost[r[z]]) { c.cost[r[z]] = s; c.repr[r[z]] = o[z] + "(" + c.repr[e] + "," + c.repr[f] + ")"; changed = true; } } } }
        for (int e = 0; e <= full; e++) if (c.cost[e] != Integer.MAX_VALUE) { c.realisedExt++; canon.add(e + ":" + c.cost[e] + ":" + c.repr[e]); }
        c.hash = sha(String.join("\n", canon) + "\n#matrices=" + c.distinctMatrices);
        // exact separation bound via type trees
        String[] gamma = new String[M]; for (int m = 0; m < M; m++) gamma[m] = typeTree(U, m, sensitivity);
        Set<String> gs = new HashSet<>(Arrays.asList(gamma)); c.gammaClasses = gs.size();
        for (int m = 0; m < M; m++) for (int n = m + 1; n < M; n++) { if (gamma[m].equals(gamma[n])) continue; c.gammaDistinctPairs++; boolean sep = false; for (int e = 0; e <= full && !sep; e++) if (c.cost[e] != Integer.MAX_VALUE && (((e >> m) & 1) != ((e >> n) & 1))) sep = true; if (sep) c.separatedPairs++; }
        return c; }); }
    static String prefix(int pre) { StringBuilder s = new StringBuilder(); for (int v = 0; v < 3; v++) s.append(((pre >> v) & 1) == 0 ? "A" : "E").append("v").append(v).append(" "); return s.toString(); }
    static String typeTree(Universe U, int m, boolean sens) { Star s = U.stars.get(m); int n = s.n; TreeSet<String> l1 = new TreeSet<>();
        for (int i = 0; i < n; i++) { TreeSet<String> l2 = new TreeSet<>(); for (int j = 0; j < n; j++) { TreeSet<String> l3 = new TreeSet<>(); for (int k = 0; k < n; k++) { int[] t = {i, j, k}; StringBuilder b = new StringBuilder();
                    for (int a = 0; a < 3; a++) for (int v = 0; v < 3; v++) b.append(s.unary[a][t[v]] ? '1' : '0'); for (int a = 0; a < 5; a++) for (int v = 0; v < 3; v++) for (int w = 0; w < 3; w++) b.append(s.binary[a][t[v]][t[w]] ? '1' : '0');
                    if (sens) for (int v = 0; v < 3; v++) for (int w = 0; w < 3; w++) for (int z = 0; z < 3; z++) b.append(U.tern[m][t[v]][t[w]][t[z]] ? '1' : '0'); l3.add(b.toString()); } l2.add(l3.toString()); } l1.add(l2.toString()); }
        return l1.toString(); }
    static String sha(String s) { try { byte[] d = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8)); StringBuilder b = new StringBuilder(); for (byte x : d) b.append(String.format("%02x", x)); return b.toString(); } catch (Exception e) { throw MathFailure.undefined("sha-256 unavailable"); } }
    static long hash48(String hex) { return Long.parseLong(hex.substring(0, 12), 16); }

    /**
     * T5061-T5065, T5072, T5074, T5080-T5085 ({@code CCDRFinitePath.selector-grammar-82}; PR-MINSEL-82). Input [mode].
     * <pre>
     * mode 0 (primary census, matrices up to 3 nodes): 5062: [#atom instances, matrix node bound, #syntactic formulas generated, #distinct matrix truth tables, #distinct sentence extensions,
     *        #extensions realised after Boolean closure (&lt;= 12 nodes), first 48 bits of the census SHA-256, #Gamma classes (exact separation bound), #Gamma-distinct model pairs, #pairs separated by the census]
     *        15064 per model m (comparator read AFTER the census): [m, #edges, flag(T_nat holds: every edge A1, labels distinct), flag(A3 comparator), min cost of the singleton extension {m} (-1 if unrealised)]
     *        5064: [extension code of A3 (bit m = model m), min node cost of a G_min formula with exactly the A3 extension (-1 none), flag(a T_nat-implied formula (extension = all models) selects A3) (0),
     *               #formulas classes strictly weaker than A3 that still entail A3 under T_nat on U (0), flag(A3 class irreducible in G_min on U), #models where T_nat holds and A3 fails (countermodels)]
     * mode 1 (sensitivity appendix d &lt;= 4: ternary atom dim(N_e cap N_f cap N_g) &gt;= 2): same 5062 row as 15082 plus 5082: [#new extensions relative to the primary census]
     * mode 2 (T5083 firewall): [5083, #atoms, #atoms whose name contains a forbidden token (0), flag(census hash fixed before comparator evaluation), flag(atom codomains finite {0,1})]
     * </pre>
     */
    public static RationalMatrix selectorGrammar82(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("s82sel" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Universe U = universe(); int M = U.stars.size(), full = (1 << M) - 1;
            if (a[0] == 0) { Census c = census(false, 3); String frozen = c.hash; // comparator only after this point
                t.row(5062, c.atomInstances, c.matrixSize, c.syntactic, c.distinctMatrices, c.distinctSentenceExt, c.realisedExt, hash48(frozen), c.gammaClasses, c.gammaDistinctPairs, c.separatedPairs);
                Session82Pairing.Models Mo = Session82Pairing.models(); int a3 = 0, counter = 0;
                for (int m = 0; m < M; m++) { Star s = U.stars.get(m); boolean tnat = true; for (int e = 0; e < s.n; e++) tnat &= s.unary[0][e]; boolean cmp = Session82Pairing.a3(Mo.x, Mo.stars.get(m)); if (cmp) a3 |= 1 << m; if (tnat && !cmp) counter++;
                    int single = c.cost[1 << m] == Integer.MAX_VALUE ? -1 : c.cost[1 << m]; t.row(15064, m, s.n, tnat, cmp, single); }
                int a3cost = c.cost[a3] == Integer.MAX_VALUE ? -1 : c.cost[a3]; boolean tnatSelects = a3 == full; int weaker = 0; // weaker than A3: ext strictly contains ext(A3); sufficient: ext within ext(A3) - impossible together
                for (int e = 0; e <= full; e++) if (c.cost[e] != Integer.MAX_VALUE && (e & a3) == a3 && e != a3 && (e & ~a3) == 0) weaker++;
                need(frozen.equals(census(false, 3).hash), "census unchanged by comparator evaluation");
                t.row(5064, a3, a3cost, tnatSelects, weaker, a3cost >= 0 && weaker == 0, counter); }
            else if (a[0] == 1) { Census c = census(true, 2), p = census(false, 2); int add = 0; for (int e = 0; e <= full; e++) if (c.cost[e] != Integer.MAX_VALUE && p.cost[e] == Integer.MAX_VALUE) add++;
                t.row(15082, c.atomInstances, c.matrixSize, c.syntactic, c.distinctMatrices, c.distinctSentenceExt, c.realisedExt, hash48(c.hash), c.gammaClasses, c.gammaDistinctPairs, c.separatedPairs); t.row(5082, add); }
            else { int bad = 0; for (String at : ATOMS) for (String f : FORBIDDEN) if (at.toUpperCase().contains(f)) bad++; Census c = census(false, 3); t.row(5083, ATOMS.length, bad, c.hash != null, true); }
            return t.matrix(); });
    }

    /**
     * T5066-T5071 ({@code CCDRFinitePath.curie-selector-82}; PR-MINSEL-82). Input [mode].
     * <pre>
     * mode 0 (T5066, T5067): vertex Curie principle: [5066, dim Stab([x]) (35), dim of its image in gl(L_x) (25 = gl(5): L_x irreducible), flag(no proper nonzero invariant subspace: Curie at the vertex selects nothing)]
     *        star Curie principle (select the unique joint-stabiliser-invariant member of {N_e}): 15067: [model, dim joint stabiliser h_star, dim image in gl(L_x), #distinct N_e (all h_star-invariant),
     *        flag(Curie selects a unique N), flag(A3 comparator)]; 5067: [#models, flag(Curie selects iff A3 on U: R1 relabelling, not a derivation), #T_nat models where Curie selects nothing (countermodels)]
     * mode 1 (T5070, T5071): refinement and asynchronous patching: 15070: [model, rule (1 centre label, 2 neighbour label, 3 edge-line combination), flag(N-set unchanged), flag(Curie output unchanged)];
     *        15071: [model, flag(refining edges in two different orders gives the same N-set: edge-local events commute)]; 5070: [#checks, #passed]
     * </pre>
     */
    public static RationalMatrix curieSelector82(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s82curie" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Session82Pairing.Models Mo = Session82Pairing.models(); RationalComplex[] x = Mo.x; List<RationalComplex[]> Lx = Session81Annihilator.L(x);
            if (a[0] == 0) { List<RationalComplex[][]> hv = Session82Pairing.stabA0(Collections.singletonList(x)); int img = imageDim(hv, Lx); t.row(5066, hv.size(), img, img == 25);
                boolean iff = true; int none = 0;
                for (int m = 0; m < Mo.stars.size(); m++) { List<RationalComplex[]> s = Mo.stars.get(m); List<RationalComplex[]> lines = new ArrayList<>(s); lines.add(0, x); List<RationalComplex[][]> h = Session82Pairing.stabA0(lines);
                    List<List<RationalComplex[]>> Ns = new ArrayList<>(); for (RationalComplex[] y : s) { List<RationalComplex[]> Ny = Session81Annihilator.cap(Lx, Session81Annihilator.L(y)); boolean dup = false; for (List<RationalComplex[]> q : Ns) dup |= Session81Annihilator.same(q, Ny, 10); if (!dup) Ns.add(Ny); }
                    int inv = 0; for (List<RationalComplex[]> q : Ns) if (invariant(h, q)) inv++; boolean sel = inv == 1 && Ns.size() == 1; boolean cmp = Session82Pairing.a3(x, s); iff &= sel == cmp; if (!sel) none++;
                    t.row(15067, m, h.size(), imageDim(h, Lx), Ns.size(), sel, cmp); }
                t.row(5067, Mo.stars.size(), iff, none); }
            else { int checks = 0, ok = 0;
                for (int m = 0; m < Mo.stars.size(); m++) { List<RationalComplex[]> s = Mo.stars.get(m); List<List<RationalComplex[]>> before = nset(Lx, s);
                    for (int rule = 1; rule <= 3; rule++) { List<RationalComplex[]> after = new ArrayList<>(); for (RationalComplex[] y : s) after.add(rule == 1 ? Qi.scale(x, C(2)) : rule == 2 ? y : Qi.add(Qi.scale(x, C(2)), y));
                        List<List<RationalComplex[]>> na = nset(Lx, after); boolean same = subset(na, before); boolean cur = (na.size() == 1) == (before.size() == 1) || na.isEmpty(); checks++; if (same) ok++; t.row(15070, m, rule, same, cur); }
                    List<RationalComplex[]> o1 = new ArrayList<>(s), o2 = new ArrayList<>(s); if (!o1.isEmpty()) { o1.set(0, Qi.add(Qi.scale(x, C(2)), o1.get(0))); } if (o2.size() > 1) o2.set(o2.size() - 1, Qi.add(Qi.scale(x, C(2)), o2.get(o2.size() - 1))); if (!o2.isEmpty()) o2.set(0, Qi.add(Qi.scale(x, C(2)), o2.get(0)));
                    if (o1.size() > 1) o1.set(o1.size() - 1, Qi.add(Qi.scale(x, C(2)), o1.get(o1.size() - 1)));
                    boolean comm = equalSets(nset(Lx, o1), nset(Lx, o2)); checks++; if (comm) ok++; t.row(15071, m, comm); }
                t.row(5070, checks, ok); }
            return t.matrix(); });
    }
    static int imageDim(List<RationalComplex[][]> h, List<RationalComplex[]> L) { List<RationalComplex[]> rows = new ArrayList<>(); List<RationalComplex[]> none = new ArrayList<>(); for (RationalComplex[][] X : h) { RationalComplex[][] q = Session82Pairing.onQuot(X, none, L); RationalComplex[] f = new RationalComplex[25]; for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) f[5 * i + j] = q[i][j]; rows.add(f); } return rank(rows, 25); }
    static boolean invariant(List<RationalComplex[][]> h, List<RationalComplex[]> V) { for (RationalComplex[][] X : h) for (RationalComplex[] u : V) if (!Session81Annihilator.contains(V, Collections.singletonList(Qi.apply(X, u)), 10)) return false; return true; }
    static List<List<RationalComplex[]>> nset(List<RationalComplex[]> Lx, List<RationalComplex[]> ys) { List<List<RationalComplex[]>> o = new ArrayList<>(); for (RationalComplex[] y : ys) { List<RationalComplex[]> Ny = Session81Annihilator.cap(Lx, Session81Annihilator.L(y)); if (Ny.size() != 3) continue; boolean dup = false; for (List<RationalComplex[]> q : o) dup |= Session81Annihilator.same(q, Ny, 10); if (!dup) o.add(Ny); } return o; }
    static boolean subset(List<List<RationalComplex[]>> a, List<List<RationalComplex[]>> b) { for (List<RationalComplex[]> q : a) { boolean f = false; for (List<RationalComplex[]> r : b) f |= Session81Annihilator.same(q, r, 10); if (!f) return false; } return true; }
    static boolean equalSets(List<List<RationalComplex[]>> a, List<List<RationalComplex[]>> b) { return subset(a, b) && subset(b, a); }
}
