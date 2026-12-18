package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;

/**
 * Session 89 Block D (T6271-T6290; PR-SEM89, PR-FLOW89): M89 semantics, the Horn kernel over U_PM89, L1-L4, the role-object flow, computed ablation and the global orientation cover.
 * U_PM89 = U_PM86 - X_TENSOR + X_TENSOR_LORENTZ + F_UPDATE + ORIENT (X_TENSOR^alg is in B89 as DERIVED_OVER[I88], AD-90). Steps add S2_orient (oriented edge), consumed by R7.hyper.
 * The flow never branches on atom names: every atom is mapped once (frozen table ATOM_OBJECTS) to a semantic role object with provenance; the flow queries roles and the statuses of
 * its outputs are computed from the provenance of the objects consumed (DEFINED, CONDITIONAL, UNDEFINED, TORSOR, TRIVIAL). The declared family dimension is read from PR-SEM89.json.
 */
public final class Session89Selection {
    private Session89Selection() {}
    static final List<String> S88POOL = mathematics.topology.Session88L1.pool();
    static final List<String> POOL; static { List<String> p = new ArrayList<>(S88POOL); p.remove("X_TENSOR"); p.add("X_TENSOR_LORENTZ"); p.add("F_UPDATE"); p.add("ORIENT"); POOL = Collections.unmodifiableList(p); }
    static final String[] STEPS = {"S1", "S2", "S2_orient", "S3", "S4", "S5", "S6_count", "S6_completeW", "S6_align", "S7", "S8", "S9", "S10", "S11"};
    /** atom, semantic type, clause kinds. */
    static final String[][] ATOMS = {
        {"A1", "CONFIGURATION", "ALG"}, {"CLIFFOLD", "CONFIGURATION", "ALG,CASCADE"}, {"D_FOLD", "PRINCIPLE", "CASCADE"}, {"EXT_SEDS3", "OBJECT_EXISTENCE", "EXTERNAL,TARGET"},
        {"H_UNIQUE", "PRINCIPLE", "CASCADE"}, {"INT_FLUX_SELECT", "NUMERICAL", "TARGET"}, {"INT_T2FLUX", "OBJECT_EXISTENCE", "EXTERNAL"}, {"ISO_CARRIER", "CONFIGURATION", "ALG"},
        {"N_DIST", "CONFIGURATION", "ALG"}, {"SCALAR_U1_FLUX", "FIELD", "EXTERNAL"}, {"SEL_B", "FIELD", "ALG,FIELD_CONTENT,LORENTZ"}, {"X23a", "DEFINITION", "ALG"},
        {"X_GAUGE", "FIELD", "ALG,FIELD_CONTENT"}, {"X_TENSOR_SECT", "FIELD", "ALG,FIELD_CONTENT,LORENTZ"}, {"NPU", "CONFIGURATION", "ALG"},
        {"FSB", "PRINCIPLE", "ALG,CASCADE"}, {"MULT_F_3", "NUMERICAL", "TARGET"}, {"P_KN_DEG", "PRINCIPLE", "ALG"}, {"MAX_INSTABILITY", "CONFIGURATION", "ALG"},
        {"X_TENSOR_LORENTZ", "FIELD", "LORENTZ"}, {"F_UPDATE", "PRINCIPLE", "CASCADE"}, {"ORIENT", "CONFIGURATION", "ALG"}};
    /** rule id, conclusion, premises, soundness tag. */
    static final String[][] RULES = {
        {"R1.npu", "S1", "X23a,NPU", "UNIVERSAL"}, {"R1.maxinst", "S1", "X23a,MAX_INSTABILITY", "UNIVERSAL"}, {"R1.fsb", "S1", "X23a,FSB", "FINITE_SCOPE[U85-CX+U86-CX]"},
        {"R1.pkn", "S1", "X23a,P_KN_DEG,N_DIST", "FINITE_SCOPE[strip [3,3]]"}, {"R1.cascade", "S1", "X23a,CLIFFOLD,D_FOLD,H_UNIQUE,F_UPDATE", "UNIVERSAL"},
        {"R2.edge", "S2", "S1,X23a", "UNIVERSAL"}, {"R2.orient.decl", "S2_orient", "S2,ORIENT", "UNIVERSAL_DEFINITIONAL"}, {"R2.orient.cascade", "S2_orient", "S2,D_FOLD,F_UPDATE,H_UNIQUE,CLIFFOLD", "UNIVERSAL"},
        {"R3.carrier.base", "S3", "", "UNIVERSAL_DERIVED_OVER[I88]"}, {"R4.chain", "S4", "S2", "UNIVERSAL"}, {"R5.sectors", "S5", "S4,S3", "UNIVERSAL"},
        {"R6.count.seds", "S6_count", "EXT_SEDS3", "UNIVERSAL_DEFINITIONAL"}, {"R6.count.sect", "S6_count", "X_TENSOR_SECT,MULT_F_3", "UNIVERSAL_DEFINITIONAL"},
        {"R6.count.flux", "S6_count", "INT_T2FLUX,INT_FLUX_SELECT", "UNSOUND_RULE38"}, {"R6.count.scalarflux", "S6_count", "INT_FLUX_SELECT,SCALAR_U1_FLUX", "UNSOUND_RULE38"},
        {"R6.completeW", "S6_completeW", "S6_count,S3", "UNIVERSAL_DEFINITIONAL"}, {"R6.align", "S6_align", "S6_count,S5", "UNIVERSAL_DEFINITIONAL"}, {"R7.hyper", "S7", "S4,S2_orient", "UNIVERSAL"},
        {"R8.chiral", "S8", "S5", "UNIVERSAL"}, {"R9.liealg", "S9", "S4", "UNIVERSAL_MODULO[Cartan-Killing classification]"}, {"R10.gauge", "S10", "X_GAUGE,S4", "UNIVERSAL_DEFINITIONAL"},
        {"R11.s11alg", "S11", "S4,X23a,SEL_B", "UNIVERSAL"}};

    // ================================================================== Horn kernel (L2) over a premise universe; variant: 0 = A (X23a in base), 1 = B, 2 = S88-pool compatibility (A, no S2_orient goal, S88 rules for S3/S7)
    static final class Kernel { final List<String> pool; final String[][] rules; final List<String> steps; final boolean x23aBase; Kernel(List<String> p, String[][] r, List<String> s, boolean a) { pool = p; rules = r; steps = s; x23aBase = a; } }
    static Kernel kernel(int variant) { if (variant < 2) return new Kernel(POOL, RULES, Arrays.asList(STEPS), variant == 0);
        List<String[]> r = new ArrayList<>(); for (String[] x : RULES) { if (x[1].equals("S2_orient")) continue; if (x[0].equals("R3.carrier.base")) r.add(new String[]{"R3.carrier", "S3", "X_TENSOR", "UNIVERSAL_DEFINITIONAL"}); else if (x[0].equals("R7.hyper")) r.add(new String[]{"R7.hyper", "S7", "S4", "UNIVERSAL"}); else if (x[0].equals("R1.cascade")) r.add(new String[]{"R1.cascade", "S1", "X23a,D_FOLD,H_UNIQUE,N_DIST", "L1_ONLY"}); else r.add(x); }
        List<String> st = new ArrayList<>(Arrays.asList(STEPS)); st.remove("S2_orient"); return new Kernel(S88POOL, r.toArray(new String[0][]), st, true); }
    static boolean admissible(String tag, boolean scoped) { return tag.startsWith("UNIVERSAL") || (scoped && tag.startsWith("FINITE_SCOPE")); }
    static long bitOf(Kernel K, String s) { int i = K.pool.indexOf(s); if (i >= 0) return 1L << i; int j = K.steps.indexOf(s); need(j >= 0, "unknown symbol " + s); return 1L << (24 + j); }
    static long[][] ruleMasks(Kernel K, boolean scoped) { List<long[]> o = new ArrayList<>(); for (String[] r : K.rules) { if (!admissible(r[3], scoped)) continue; long p = 0; if (!r[2].isEmpty()) for (String s : r[2].split(",")) p |= bitOf(K, s); o.add(new long[]{p, bitOf(K, r[1])}); } return o.toArray(new long[0][]); }
    static long closure(long m, long[][] R) { boolean ch = true; while (ch) { ch = false; for (long[] r : R) if ((m & r[0]) == r[0] && (m & r[1]) == 0) { m |= r[1]; ch = true; } } return m; }
    static long allSteps(Kernel K) { return ((1L << K.steps.size()) - 1) << 24; }
    static long x23a(Kernel K) { return 1L << K.pool.indexOf("X23a"); }
    static boolean entails(Kernel K, long atoms, boolean scoped) { long m = atoms | (K.x23aBase ? x23a(K) : 0); return (closure(m, ruleMasks(K, scoped)) & allSteps(K)) == allSteps(K); }
    static final class Search { int variant; boolean scoped; long subsets, entailing, monotoneViolations, millis; boolean emptyEntails; List<Long> minimal = new ArrayList<>(); }
    private static final Map<String, Search> SEARCH = new HashMap<>();
    static synchronized Search search(int variant, boolean scoped) { String key = variant + "/" + scoped; if (SEARCH.containsKey(key)) return SEARCH.get(key); long t0 = System.currentTimeMillis(); Kernel K = kernel(variant); Search S = new Search(); S.variant = variant; S.scoped = scoped;
        long[][] R = ruleMasks(K, scoped); long X = x23a(K), ALL = allSteps(K); int n = K.pool.size(), N = 1 << n; boolean[] ok = new boolean[N];
        for (int m = 0; m < N; m++) { if (K.x23aBase && (m & X) != 0) continue; ok[m] = (closure(m | (K.x23aBase ? X : 0), R) & ALL) == ALL; }
        for (int m = 0; m < N; m++) { if (K.x23aBase && (m & X) != 0) continue; S.subsets++; if (!ok[m]) continue; S.entailing++; boolean min = true; for (int i = 0; i < n; i++) if ((m & (1 << i)) != 0 && ok[m & ~(1 << i)]) { min = false; break; } if (min) S.minimal.add((long) m);
            for (int i = 0; i < n; i++) { if (K.x23aBase && (1L << i) == X) continue; if ((m & (1 << i)) == 0 && !ok[m | (1 << i)]) S.monotoneViolations++; } }
        S.emptyEntails = ok[0]; S.millis = System.currentTimeMillis() - t0; SEARCH.put(key, S); return S; }
    static List<String> names(Kernel K, long m) { List<String> o = new ArrayList<>(); for (int i = 0; i < K.pool.size(); i++) if ((m & (1L << i)) != 0) o.add(K.pool.get(i)); return o; }
    static long maskOf(Kernel K, Collection<String> s) { long m = 0; for (String a : s) m |= bitOf(K, a); return m; }
    public static List<List<String>> antichain(int variant) { Kernel K = kernel(variant); List<List<String>> o = new ArrayList<>(); for (long m : search(variant, false).minimal) o.add(names(K, m)); o.sort(Comparator.comparing((List<String> l) -> l.size()).thenComparing(Object::toString)); return o; }
    /** L2 proof object: rule applications in forward-chaining order with the consumed premises. */
    static List<String[]> proof(Kernel K, Collection<String> P) { long m = maskOf(K, P) | (K.x23aBase ? x23a(K) : 0); List<String[]> o = new ArrayList<>(); boolean ch = true;
        while (ch) { ch = false; for (String[] r : K.rules) { if (!admissible(r[3], false)) continue; long p = 0; if (!r[2].isEmpty()) for (String s : r[2].split(",")) p |= bitOf(K, s); long c = bitOf(K, r[1]); if ((m & p) == p && (m & c) == 0) { m |= c; ch = true; o.add(new String[]{r[1], r[0], r[2], r[3]}); } } } return o; }
    /** Independent proof checker: replays a proof object, each step's premises must be available and its rule admissible. */
    static boolean checkProof(Kernel K, Collection<String> P, List<String[]> proof) { Set<String> have = new HashSet<>(P); if (K.x23aBase) have.add("X23a"); for (String[] s : proof) { String[] rule = null; for (String[] r : K.rules) if (r[0].equals(s[1])) rule = r; if (rule == null || !admissible(rule[3], false) || !rule[1].equals(s[0])) return false;
            if (!rule[2].isEmpty()) for (String p : rule[2].split(",")) if (!have.contains(p)) return false; have.add(rule[1]); } return have.containsAll(K.steps); }

    // ================================================================== semantic role objects (frozen ATOM_OBJECTS, PR-FLOW89)
    enum Role { SELECTOR, EDGE_DOMAIN, ORIENTATION, FOLD_REFLECTION, FOLD_DICTIONARY, HISTORY_COHERENCE, UPDATE, SELECTOR_FIELD, LINK_FIELD, FAMILY_DECL, SECTOR_CARRIER, LORENTZ_CARRIER, NONE }
    enum Prov { NATIVE, DEFINITION, DECLARED, PREMISE_SUPPLIED, TRIVIAL_WITNESS, FINITE_SCOPE, BLOCKED }
    /** atom -&gt; {role, provenance, payload}. Payload of FAMILY_DECL is the PR-SEM89 key of the declared dimension. */
    static final String[][] ATOM_OBJECTS = {
        {"NPU", "SELECTOR", "NATIVE", "npu"}, {"MAX_INSTABILITY", "SELECTOR", "NATIVE", "deg_theorem86->npu"}, {"FSB", "SELECTOR", "FINITE_SCOPE", "fsb"}, {"P_KN_DEG", "SELECTOR", "FINITE_SCOPE", "pkn"},
        {"X23a", "EDGE_DOMAIN", "DEFINITION", "whitney"}, {"ORIENT", "ORIENTATION", "DECLARED", "declared section of Or(E_A1)"}, {"CLIFFOLD", "FOLD_REFLECTION", "NATIVE", "S84 fold = reflection"},
        {"D_FOLD", "FOLD_DICTIONARY", "PREMISE_SUPPLIED", "DF-WITT"}, {"H_UNIQUE", "HISTORY_COHERENCE", "PREMISE_SUPPLIED", "common plane"}, {"F_UPDATE", "UPDATE", "PREMISE_SUPPLIED", "U-RESTRICT"},
        {"SEL_B", "SELECTOR_FIELD", "NATIVE", "Whitney field of labels"}, {"X_GAUGE", "LINK_FIELD", "TRIVIAL_WITNESS", "identity links"}, {"EXT_SEDS3", "FAMILY_DECL", "DECLARED", "EXT_SEDS3"},
        {"X_TENSOR_SECT", "SECTOR_CARRIER", "DECLARED", "sector-wise carrier"}, {"MULT_F_3", "FAMILY_DECL", "DECLARED", "MULT_F_3"}, {"X_TENSOR_LORENTZ", "LORENTZ_CARRIER", "BLOCKED", "no Lorentz structure in B89"},
        {"A1", "NONE", "NATIVE", "redundant over B89"}, {"N_DIST", "NONE", "NATIVE", "adjacent labels distinct"}, {"ISO_CARRIER", "NONE", "NATIVE", "C^0(K;S+)"}, {"INT_FLUX_SELECT", "NONE", "DECLARED", "rule 38"},
        {"INT_T2FLUX", "NONE", "DECLARED", "rule 38"}, {"SCALAR_U1_FLUX", "NONE", "DECLARED", "rule 38"}};
    static final class Obj { final String atom; final Role role; final Prov prov; final String payload; Obj(String[] r) { atom = r[0]; role = Role.valueOf(r[1]); prov = Prov.valueOf(r[2]); payload = r[3]; } }
    static List<Obj> objects(Collection<String> P, boolean x23aBase) { Set<String> s = new TreeSet<>(P); if (x23aBase) s.add("X23a"); List<Obj> o = new ArrayList<>(); for (String a : s) { String[] row = null; for (String[] r : ATOM_OBJECTS) if (r[0].equals(a)) row = r; need(row != null, "atom without a frozen semantic object: " + a); o.add(new Obj(row)); } return o; }
    static boolean hasRole(Collection<String> P, Role r) { for (String x : P) for (String[] o : ATOM_OBJECTS) if (o[0].equals(x) && o[1].equals(r.name())) return true; return false; }
    static List<Obj> role(List<Obj> M, Role r) { List<Obj> o = new ArrayList<>(); for (Obj x : M) if (x.role == r) o.add(x); return o; }
    static boolean native1(List<Obj> os) { for (Obj o : os) if (o.prov == Prov.NATIVE || o.prov == Prov.DEFINITION) return true; return false; }
    /** Declared family dimension read from PR-SEM89.json (key = payload). */
    static int declaredDim(String key) { String root = System.getProperty("ccdr.root", ".."); java.nio.file.Path p = java.nio.file.Paths.get(root, "docs", "audit", "evidence", "session89", "preregistration", "PR-SEM89.json");
        try { String s = new String(java.nio.file.Files.readAllBytes(p), java.nio.charset.StandardCharsets.UTF_8); java.util.regex.Matcher m = java.util.regex.Pattern.compile("\"" + java.util.regex.Pattern.quote(key) + "\"\\s*:\\s*(\\d+)").matcher(s.substring(s.indexOf("declared_family_dimension")));
            need(m.find(), "declared dimension for " + key + " in PR-SEM89.json"); return Integer.parseInt(m.group(1)); } catch (java.io.IOException e) { throw new IllegalStateException("PR-SEM89.json not readable at " + p, e); } }

    // ================================================================== edges produced by the selection role or by the cascade
    /** Oriented edges reached through a native selector: every vertex of every U86-BLD complex with NPU at all vertices, every incident edge (no first-vertex / first-neighbour pick). */
    static List<Session89Local.Edge> selectedEdges(boolean oriented) { List<Session89Local.Edge> E = Session89Local.edges(); List<Session85Complex.Cx> A = Session86Selection.allCx(); List<Session89Local.Edge> o = new ArrayList<>();
        Set<Integer> npu = new HashSet<>(); for (int ci = 0; ci < A.size(); ci++) { Session85Complex.Cx c = A.get(ci); boolean all = !c.edges.isEmpty(); for (int v = 0; v < c.V.size() && all; v++) all = Session86Selection.npuAt(c, v); if (all) npu.add(ci); }
        for (Session89Local.Edge e : E) if (npu.contains(e.ci)) o.add(e); return o; }
    private static List<Session89Local.Edge> CASCADE;
    /** Edges constructed by the cascade from every vertex label of U86-BLD: frozen TS-89 = BOX (2,3,4), two S-FRAME folds under U-RESTRICT (axes 0, 1), DF-WITT, y = gamma(m) gamma(n) p_x. */
    static synchronized List<Session89Local.Edge> cascadeEdges() { if (CASCADE != null) return CASCADE; List<Session89Local.Edge> o = new ArrayList<>(); List<Session85Complex.Cx> A = Session86Selection.allCx(); int[] h = tsHistory();
        for (int ci = 0; ci < A.size(); ci++) for (int v = 0; v < A.get(ci).V.size(); v++) { RationalComplex[][] pe = Session89Cascade.construct(A.get(ci).V.get(v).p, h[0], h[1]); o.add(Session89Local.edgeOf(ci, v, -1, pe[0], pe[1], false)); } CASCADE = o; return o; }
    static final long[] TS89 = {2, 3, 4};
    static int[] tsHistory() { List<List<Integer>> H = new ArrayList<>(); int[] idx = {0, 1, 2}; Session89Cascade.histories(Session85Transition.rat(TS89), idx, 2, new ArrayList<>(), H); need(H.size() == 1, "TS-89 has a unique history"); return new int[]{H.get(0).get(0), H.get(0).get(1)}; }

    // ================================================================== flow
    static final String[] OUTPUTS = {"gauge_algebra", "hypercharge_on_oriented_edge", "chirality_assignment", "sector_content", "family_structure", "w_internal_trilinears", "doublet_triplet_sector", "anomaly_sums",
            "s11_graded_doublet_triplet", "gauge_link", "orientation_datum", "ideal_root_data"};
    static final int NOUT = OUTPUTS.length;
    static final String DEF = "DEFINED", COND = "CONDITIONAL", UNDEF = "UNDEFINED", TORSOR = "TORSOR", TRIV = "TRIVIAL";
    /** Orientation sensitivity of output o, computed: some unoriented A1 edge whose two orientations give different values on the same physical cells (e' read in the frame of e). */
    private static boolean[] SENS;
    static synchronized boolean orientationSensitive(int o) { if (SENS != null) return SENS[o]; boolean[] r = new boolean[NOUT]; List<Session89Local.Edge> E = Session89Local.edges();
        for (Session89Local.Edge e : E) { if (e.reversed) continue; for (Session89Local.Edge f : E) if (f.reversed && f.ci == e.ci && f.x == e.x && f.y == e.y) for (int k = 0; k < NOUT; k++) if (!digest(e, k, 0, false).equals(digest(f, k, 0, true))) r[k] = true; }
        SENS = r; return r[o]; }
    static final class Run { String pstar; int variant; String route = "NONE"; int nEdges; boolean repIndependent = true; String[] status = new String[NOUT], sha = new String[NOUT]; List<Obj> objs; }
    static String digest(Session89Local.Edge e, int o, int famDecl) { return digest(e, o, famDecl, false); }
    /** Invariant digest of one oriented edge for output o (cell k = 3i + j labelled (source Peirce index, target Peirce index)); tr = read the edge in the frame of its reverse (cells transposed). */
    static String digest(Session89Local.Edge e, int o, int famDecl, boolean tr) { int[] jd = new int[9], y = new int[9]; for (int k = 0; k < 9; k++) { int kk = tr ? 3 * (k % 3) + k / 3 : k; jd[k] = e.jointDim[kk / 3][kk % 3]; y[k] = e.yPrim[kk]; }
        StringBuilder b = new StringBuilder(); switch (o) {
        case 0: b.append(e.lcDim).append('/').append(e.derivedDim).append('/').append(e.zDim); break;
        case 1: case 7: { long s1 = 0, s3 = 0; for (int k = 0; k < 9; k++) { int d = jd[k]; if (d == 0) continue; if (o == 1) b.append(k).append(':').append(d).append(':').append(y[k]).append(';'); s1 += (long) d * y[k]; s3 += (long) d * y[k] * y[k] * y[k]; } if (o == 7) b.append(s1).append('/').append(s3); break; }
        case 2: case 3: for (int k = 0; k < 9; k++) b.append(jd[k]).append(','); break;
        case 5: { for (int s = 0; s < 9; s++) for (int t = s; t < 9; t++) for (int u = 0; u < 9; u++) { if (jd[s] * jd[t] * jd[u] == 0) continue; if (y[s] + y[t] + y[u] == 0) b.append(s).append(t).append(u).append('+'); if (y[s] + y[t] - y[u] == 0) b.append(s).append(t).append(u).append('-'); } break; }
        case 4: b.append(Session88Family.terminalCode()).append('/').append(famDecl); break;
        case 10: b.append(tr ? "target-as-source" : "source"); break;
        default: b.append(o); }
        return b.toString(); }
    static Run run(Collection<String> pstar, int variant) { Run r = new Run(); Set<String> P = new TreeSet<>(pstar); r.pstar = String.join(",", P); r.variant = variant; List<Obj> M = objects(P, variant != 1); r.objs = M;
        List<Obj> sel = role(M, Role.SELECTOR), dom = role(M, Role.EDGE_DOMAIN), ori = role(M, Role.ORIENTATION), fr = role(M, Role.FOLD_REFLECTION), df = role(M, Role.FOLD_DICTIONARY), hu = role(M, Role.HISTORY_COHERENCE), up = role(M, Role.UPDATE);
        boolean selNative = false; for (Obj o : sel) if (o.prov == Prov.NATIVE) selNative = true; boolean cascade = !fr.isEmpty() && !df.isEmpty() && !hu.isEmpty() && !up.isEmpty();
        List<Session89Local.Edge> E; boolean cond = false;
        if (dom.isEmpty()) { Arrays.fill(r.status, UNDEF); Arrays.fill(r.sha, "-"); r.route = "no edge domain"; return r; }
        if (selNative) { E = selectedEdges(true); r.route = "selector"; } else if (cascade) { E = cascadeEdges(); r.route = "cascade"; cond = true; } else { Arrays.fill(r.status, UNDEF); Arrays.fill(r.sha, "-"); r.route = "no native selection object"; return r; }
        boolean oriented = !ori.isEmpty() || cascade; boolean orientCond = ori.isEmpty() ? cascade : true; // declared orientation or cascade orientation: both conditional
        List<Obj> fam = role(M, Role.FAMILY_DECL), sect = role(M, Role.SECTOR_CARRIER); int famDecl = 0; for (Obj o : fam) { if (o.payload.equals("MULT_F_3") && sect.isEmpty()) continue; famDecl = Math.max(famDecl, declaredDim(o.payload)); }
        r.nEdges = E.size();
        for (int o = 0; o < NOUT; o++) { Set<String> ds = new TreeSet<>(); for (Session89Local.Edge e : E) ds.add(digest(e, o, famDecl)); if (ds.size() > 1) r.repIndependent = false; String d = String.join("|", ds);
            if (o == 8 || o == 6) d = role(M, Role.SELECTOR_FIELD).isEmpty() ? null : d + "/graded"; if (o == 9) d = role(M, Role.LINK_FIELD).isEmpty() ? null : "identity-links"; if (o == 11) d = rootDigest();
            if (d == null) { r.status[o] = UNDEF; r.sha[o] = "-"; continue; } r.sha[o] = Session88Flow.sha256(d);
            String st = cond ? COND : DEF; if (orientationSensitive(o)) st = !oriented ? TORSOR : orientCond ? COND : st; if (o == 4) st = famDecl > 0 ? COND : Session88Family.terminalCode() == 0 ? DEF : COND; if (o == 9) st = TRIV;
            r.status[o] = st; }
        return r; }
    static String rootDigest() { StringBuilder b = new StringBuilder(); for (int k = 0; k < 2; k++) { Session89Local.Lie L = Session89Local.lie(k == 1); for (Session89Local.Roots x : L.roots) b.append(Arrays.deepToString(x.cartan)).append(x.nRoots).append(';'); for (Object[] h : L.hw) b.append(Arrays.toString(h)).append(';'); } return b.toString(); }

    static final Map<String, Run> RUNS = new LinkedHashMap<>();
    static synchronized Run runOf(Collection<String> P, int variant) { String k = variant + ":" + String.join(",", new TreeSet<>(P)); return RUNS.computeIfAbsent(k, x -> run(P, variant)); }
    static List<Run> primary() { List<Run> o = new ArrayList<>(); for (int v = 0; v < 2; v++) for (List<String> P : antichain(v)) o.add(runOf(P, v)); return o; }
    static int ablationVerdict(Run full, Run abl, int o) { if (UNDEF.equals(abl.status[o]) && !UNDEF.equals(full.status[o])) return 2; if (!abl.status[o].equals(full.status[o])) return 3; return abl.sha[o].equals(full.sha[o]) ? 0 : 1; }
    /** Output class computed from runs and ablations: 0 DRIVEN_BY_PSTAR (value differs across P*, or removing a non-selection / non-domain atom changes or undefines it),
     *  2 ORIENTATION_CONDITIONAL (value invariant, but removing the orientation-providing object turns it into a TORSOR), 1 LOCAL_INVARIANT_OF_A1_ORBIT. Status differences
     *  that come only from provenance (DEFINED vs CONDITIONAL) are reported in the run table, not used as value changes. */
    /** Roles that only provide the edge set (selector route or cascade route); removing them removes the edge set, not a P*-driven value. */
    static final Set<Role> SELECTION_ROLES = EnumSet.of(Role.SELECTOR, Role.EDGE_DOMAIN, Role.FOLD_REFLECTION, Role.FOLD_DICTIONARY, Role.HISTORY_COHERENCE, Role.UPDATE);
    static int outputClass(int o) { List<Run> R = primary(); for (Run r : R) if (!r.sha[o].equals(R.get(0).sha[o])) return 0; boolean torsor = false;
        for (Run r : R) for (String a : r.pstar.split(",")) { Obj ob = objects(Collections.singletonList(a), false).get(0); if (SELECTION_ROLES.contains(ob.role)) continue; Set<String> P = new TreeSet<>(Arrays.asList(r.pstar.split(","))); P.remove(a); Run s = runOf(P, r.variant);
            int vd = ablationVerdict(r, s, o); if (vd == 1 || vd == 2) return 0; if (vd == 3 && TORSOR.equals(s.status[o])) torsor = true; }
        return torsor || orientationSensitive(o) ? 2 : 1; }

    // ================================================================== L3 (M89 interpretation)
    static final String TN = "TRUE_NATIVE", TT = "TRUE_NATIVE_TRIVIAL", TD = "TRUE_DECLARED_DATA", PS = "PREMISE_SUPPLIED", U = "UNDEFINED";
    static String[] interpret(Obj o, String policy) { String[] cl = null; for (String[] a : ATOMS) if (a[0].equals(o.atom)) cl = a[2].split(","); boolean split = "SPLIT_ALL".equals(policy);
        for (String c : cl) if (c.equals("LORENTZ") && !split) return new String[]{U, "LORENTZ clause: B89 / M89 carry no Lorentz structure (STRICT)"};
        switch (o.prov) { case NATIVE: case DEFINITION: return new String[]{TN, o.payload}; case TRIVIAL_WITNESS: return new String[]{TT, o.payload}; case PREMISE_SUPPLIED: return new String[]{PS, o.payload + " (premise permits, does not construct)"};
            case BLOCKED: return new String[]{U, o.payload}; case FINITE_SCOPE: return new String[]{TN, o.payload + " (finite scope)"}; default: return new String[]{TD, o.payload}; } }
    static final class L3 { List<String> P; int variant; String policy; int undefined, declared, supplied, trivial; String verdict; }
    static L3 l3(List<String> P, int variant, String policy) { L3 r = new L3(); r.P = P; r.variant = variant; r.policy = policy; for (Obj o : objects(P, variant != 1)) { String v = interpret(o, policy)[0]; if (v.equals(U)) r.undefined++; if (v.equals(TD)) r.declared++; if (v.equals(PS)) r.supplied++; if (v.equals(TT)) r.trivial++; }
        r.verdict = r.undefined > 0 ? "GRAPH_ONLY" : (r.declared + r.supplied > 0 || policy.equals("SPLIT_ALL")) ? "CONDITIONAL" : "CERTIFIED"; return r; }
    static int verdictCode(String v) { return v.equals("CERTIFIED") ? 0 : v.equals("CONDITIONAL") ? 1 : 2; }

    // ================================================================== orientation cover (T6281)
    static final class Cover { int edges, lineGraphEdges, cyclesRank, components; int[] oddSRC = new int[1], oddHT = new int[1]; boolean nativeCocycle; int cascadeConflicts, cascadeEdges; long[] h1 = new long[2]; }
    /** Line graph of A1 edges per complex: two edges adjacent when they share a vertex; frozen reading cocycles SRC (orientation relative to the shared vertex preserved) and HT (head-to-tail);
     *  obstruction = existence of a cycle with odd holonomy = non-bipartite consistency (2-colouring failure) per component; H^1 rank = E - V + C of the line graph. */
    static Cover cover() { Cover c = new Cover(); List<Session85Complex.Cx> A = Session86Selection.allCx(); int bad1 = 0, bad2 = 0;
        for (Session85Complex.Cx cx : A) { List<int[]> E = cx.edges; int n = E.size(); c.edges += n; if (n == 0) continue; List<int[]> L = new ArrayList<>(); for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) { int s = shared(E.get(i), E.get(j)); if (s >= 0) L.add(new int[]{i, j, s}); } c.lineGraphEdges += L.size();
            int comps = comps(n, L); c.components += comps; c.cyclesRank += L.size() - n + comps;
            for (int rd = 0; rd < 2; rd++) { // parity of the transition: orientation o_e in {0: e[0]->e[1], 1: e[1]->e[0]}; SRC: out(e, v) = out(e', v); HT: out(e, v) != out(e', v)
                int[] col = new int[n]; Arrays.fill(col, -1); boolean ok = true; for (int s = 0; s < n; s++) { if (col[s] >= 0) continue; col[s] = 0; Deque<Integer> q = new ArrayDeque<>(); q.add(s);
                    while (!q.isEmpty()) { int i = q.poll(); for (int[] l : L) { int j = l[0] == i ? l[1] : l[1] == i ? l[0] : -1; if (j < 0) continue; int v = l[2]; boolean outI = (E.get(i)[0] == v) == (col[i] == 0); int need = rd == 0 ? (outI ? 1 : 0) : (outI ? 0 : 1); // need: 1 if e' out of v
                        int cj = (E.get(j)[0] == v) == (need == 1) ? 0 : 1; if (col[j] < 0) { col[j] = cj; q.add(j); } else if (col[j] != cj) ok = false; } } }
                if (!ok) { if (rd == 0) bad1++; else bad2++; } } }
        c.oddSRC[0] = bad1; c.oddHT[0] = bad2; c.nativeCocycle = false;
        for (Session89Local.Edge e : cascadeEdges()) { RationalComplex[][] back = Session89Cascade.construct(e.py, tsHistory()[0], tsHistory()[1]); c.cascadeEdges++; if (Session89Local.sameSp(Session88Clifford.Lof(back[1]), Session88Clifford.Lof(e.px))) c.cascadeConflicts++; } return c; }
    static int shared(int[] a, int[] b) { if (a[0] == b[0] || a[0] == b[1]) return a[0]; if (a[1] == b[0] || a[1] == b[1]) return a[1]; return -1; }
    static int comps(int n, List<int[]> L) { int[] p = new int[n]; for (int i = 0; i < n; i++) p[i] = i; for (int[] l : L) { int a = find(p, l[0]), b = find(p, l[1]); p[a] = b; } int c = 0; for (int i = 0; i < n; i++) if (find(p, i) == i) c++; return c; }
    static int find(int[] p, int i) { while (p[i] != i) i = p[i] = p[p[i]]; return i; }

    // ================================================================== operations
    static String canon(String[][] T) { StringBuilder b = new StringBuilder(); for (String[] a : T) b.append(String.join("|", a)).append(";"); return b.toString(); }
    /** Soundness-tag codes: index in TAG_ORDER is checked first-match; code = TAG_CODE of that index; 5 = other (unsound). */
    static final String[] TAG_ORDER = {"UNIVERSAL_MODULO", "UNIVERSAL_DERIVED_OVER", "UNIVERSAL_DEFINITIONAL", "UNIVERSAL", "FINITE_SCOPE", "L1_ONLY"}; static final int[] TAG_CODE = {2, 6, 1, 0, 3, 4};
    static int tagCode(String t) { for (int i = 0; i < TAG_ORDER.length; i++) if (t.startsWith(TAG_ORDER[i])) return TAG_CODE[i]; return 5; }
    static int statusCode(String s) { switch (s) { case UNDEF: return 0; case DEF: return 1; case COND: return 2; case TORSOR: return 3; default: return 4; } }
    /**
     * T6271, T6272 ({@code CCDRFinitePath.m89-semantics}). Input []. Per atom [6271, index, type sha48, #clauses, CASCADE clause (1/0), role ordinal, provenance ordinal];
     * per rule [16271, index, conclusion step, #premises, tag code (0 U, 1 U_DEF, 2 U_MOD, 3 FINITE, 4 L1_ONLY, 5 UNSOUND, 6 U_DERIVED_OVER)]; [26271, sha48(atoms), sha48(rules), sha48(atom objects), #atoms, #rules, #steps].
     */
    public static RationalMatrix m89Semantics(RationalVector v) { noArg(ints(v, "m89-semantics takes []"), "m89-semantics"); return tableOf(t -> { for (int i = 0; i < ATOMS.length; i++) { need(ATOMS[i][0].equals(POOL.get(i)), "atom order = U_PM89 order"); Obj o = objects(Collections.singletonList(ATOMS[i][0]), false).get(0);
            t.row(6271, i, sha48(ATOMS[i][1]), ATOMS[i][2].split(",").length, ATOMS[i][2].contains("CASCADE"), o.role.ordinal(), o.prov.ordinal()); }
        for (int i = 0; i < RULES.length; i++) t.row(16271, i, Arrays.asList(STEPS).indexOf(RULES[i][1]), RULES[i][2].isEmpty() ? 0 : RULES[i][2].split(",").length, tagCode(RULES[i][3]));
        t.row(26271, sha48(canon(ATOMS)), sha48(canon(RULES)), sha48(canon(ATOM_OBJECTS)), ATOMS.length, RULES.length, STEPS.length); }); }
    static RationalMatrix tableOf(java.util.function.Consumer<Session69Certificates.Table> f) { Session69Certificates.Table t = table(); f.accept(t); return t.matrix(); }
    /**
     * T6273, T6274, T6282 ({@code CCDRFinitePath.l2-kernel-89}). Input [variant 0 A / 1 B / 2 S88-pool compatibility]. [6273, variant, #pool atoms, #subsets, #entailing, #monotonicity violations, empty entails, #minimal, min cardinality];
     * per minimal set [16273, index, cardinality, sha48(names), #proof steps, proof replays in the independent checker, uses R1.cascade (1/0), uses ORIENT (1/0)]; leave-one-out and all-proper-subsets minimality [26273, loo ok, subsets ok].
     */
    public static RationalMatrix l2Kernel89(RationalVector v) { int[] a = ints(v, "l2-kernel-89 takes [variant]"); need(a.length == 1 && a[0] >= 0 && a[0] <= 2, "l2-kernel-89 takes [variant 0/1/2]"); return Session77Base.cached("s89l2" + a[0], () -> { Session69Certificates.Table t = table();
        Kernel K = kernel(a[0]); Search S = search(a[0], false); int minC = Integer.MAX_VALUE; for (long m : S.minimal) minC = Math.min(minC, Long.bitCount(m)); t.row(6273, a[0], K.pool.size(), S.subsets, S.entailing, S.monotoneViolations, S.emptyEntails, S.minimal.size(), S.minimal.isEmpty() ? -1 : minC);
        List<List<String>> AC = antichain(a[0]); boolean loo = true, sub = true; for (int i = 0; i < AC.size(); i++) { List<String> P = AC.get(i); List<String[]> pr = proof(K, P); boolean casc = false; for (String[] s : pr) if (s[1].equals("R1.cascade")) casc = true;
            t.row(16273, i, P.size(), sha48(String.join(",", P)), pr.size(), checkProof(K, P, pr), casc, hasRole(P, Role.ORIENTATION)); long m = maskOf(K, P); for (int b = 0; b < 24; b++) if ((m & (1L << b)) != 0 && entails(K, m & ~(1L << b), false)) loo = false;
            for (long s = (m - 1) & m; ; s = (s - 1) & m) { if (s != m && entails(K, s, false)) sub = false; if (s == 0) break; } }
        t.row(26273, loo, sub); return t.matrix(); }); }
    /** Per variant / policy L3 rows [6274, variant, policy, set index, #undefined, #declared, #premise supplied, #trivial, verdict code (0 CERTIFIED, 1 CONDITIONAL, 2 GRAPH_ONLY)] ({@code CCDRFinitePath.l3-model-89}). Input [variant 0/1, policy 0 STRICT / 1 SPLIT_ALL]. */
    public static RationalMatrix l3Model89(RationalVector v) { int[] a = ints(v, "l3-model-89 takes [variant, policy]"); need(a.length == 2 && (a[0] == 0 || a[0] == 1) && (a[1] == 0 || a[1] == 1), "l3-model-89 takes [variant 0/1, policy 0/1]");
        return tableOf(t -> { List<List<String>> AC = antichain(a[0]); int[] c = new int[3]; for (int i = 0; i < AC.size(); i++) { L3 r = l3(AC.get(i), a[0], a[1] == 0 ? "STRICT" : "SPLIT_ALL"); c[verdictCode(r.verdict)]++; t.row(6274, a[0], a[1], i, r.undefined, r.declared, r.supplied, r.trivial, verdictCode(r.verdict)); } t.row(16274, a[0], a[1], c[0], c[1], c[2]); }); }
    /**
     * T6275, T6277, T6279 ({@code CCDRFinitePath.sm-flow-89}). Input []. Per primary run [6275, run, variant, P* sha48, route (1 selector, 2 cascade), #oriented edges evaluated, representative independent];
     * per (run, output) [16275, run, output, status (0 UNDEFINED, 1 DEFINED, 2 CONDITIONAL, 3 TORSOR, 4 TRIVIAL), sha48]; output classes [26277, output, class (0 DRIVEN_BY_PSTAR, 1 LOCAL_INVARIANT_OF_A1_ORBIT, 2 ORIENTATION_CONDITIONAL)];
     * selection-role domain [36279, #complexes of U86-BLD, #complexes with NPU at every vertex and an edge (= MAX_INSTABILITY domain by deg_theorem86)]; [46275, #runs, #outputs].
     */
    public static RationalMatrix smFlow89(RationalVector v) { noArg(ints(v, "sm-flow-89 takes []"), "sm-flow-89"); return Session77Base.cached("s89flow", () -> { Session69Certificates.Table t = table(); List<Run> R = primary();
        for (int i = 0; i < R.size(); i++) { Run r = R.get(i); t.row(6275, i, r.variant, sha48(r.pstar), r.route.equals("selector") ? 1 : r.route.equals("cascade") ? 2 : 0, r.nEdges, r.repIndependent); for (int o = 0; o < NOUT; o++) t.row(16275, i, o, statusCode(r.status[o]), r.sha[o].equals("-") ? 0 : sha48(r.sha[o])); }
        for (int o = 0; o < NOUT; o++) t.row(26277, o, outputClass(o)); List<Session85Complex.Cx> A = Session86Selection.allCx(); int npuAll = 0; for (Session85Complex.Cx cx : A) { boolean all = !cx.edges.isEmpty(); for (int x = 0; x < cx.V.size() && all; x++) all = Session86Selection.npuAt(cx, x); if (all) npuAll++; } t.row(36279, A.size(), npuAll); t.row(46275, R.size(), NOUT); return t.matrix(); }); }
    /** T6276, T6278 ({@code CCDRFinitePath.ablation-89}). Input []. Per (run, removed atom, output) [6276, run, atom sha48, output, verdict 0 UNCHANGED / 1 CHANGED / 2 UNDEFINED / 3 CONDITIONAL-or-status change]; [16276, #runs, #pairs, #cells, #UNCHANGED, #CHANGED, #UNDEFINED, #status]. */
    public static RationalMatrix ablation89(RationalVector v) { noArg(ints(v, "ablation-89 takes []"), "ablation-89"); return Session77Base.cached("s89abl", () -> { Session69Certificates.Table t = table(); List<Run> R = primary(); int pairs = 0, cells = 0; int[] c = new int[4];
        for (int i = 0; i < R.size(); i++) { Run r = R.get(i); for (String atom : r.pstar.split(",")) { Set<String> P = new TreeSet<>(Arrays.asList(r.pstar.split(","))); P.remove(atom); Run s = runOf(P, r.variant); pairs++; for (int o = 0; o < NOUT; o++) { int vd = ablationVerdict(r, s, o); c[vd]++; cells++; t.row(6276, i, sha48(atom), o, vd); } } }
        t.row(16276, R.size(), pairs, cells, c[0], c[1], c[2], c[3]); return t.matrix(); }); }
    /**
     * T6280, T6281, T6340 ({@code CCDRFinitePath.orientation-cover-89}). Input []. [6281, #unordered A1 edges (base), #oriented edges (cover), fibre size 2, native transition cocycle (0), #line-graph adjacencies, H^1(line graph; Z2) rank,
     * #components]; frozen reading cocycles [16281, reading 0 SRC / 1 HT, #complexes with odd holonomy (no global section)]; cascade [26281, #cascade-constructed edges x -&gt; y, #of them where the same frozen history started at y returns x (the edge then carries both orientations: no global cascade section)];
     * reversal action on the cut [36281, #oriented edges whose reversal exchanges the two non-trivial singlet charges and the two triplet charges (from LOCAL)].
     */
    public static RationalMatrix orientationCover89(RationalVector v) { noArg(ints(v, "orientation-cover-89 takes []"), "orientation-cover-89"); return Session77Base.cached("s89cov", () -> { Session69Certificates.Table t = table(); Cover c = cover();
        t.row(6281, c.edges, 2 * c.edges, 2, c.nativeCocycle, c.lineGraphEdges, c.cyclesRank, c.components); t.row(16281, 0, c.oddSRC[0]); t.row(16281, 1, c.oddHT[0]); t.row(26281, c.cascadeEdges, c.cascadeConflicts);
        List<Session89Local.Edge> E = Session89Local.edges(); int ex = 0; for (int i = 0; i < E.size(); i += 2) { Session89Local.Edge f = E.get(i), g = E.get(i + 1); int swaps = 0; for (int k = 0; k < 9; k++) { int kk = 3 * (k % 3) + k / 3; if (f.jointDim[k / 3][k % 3] > 0 && f.yPrim[k] != g.yPrim[kk]) swaps++; } if (swaps == 4) ex++; }
        t.row(36281, ex); return t.matrix(); }); }
}
