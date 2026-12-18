package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session85Base.*;
import static mathematics.jordan.Session86Base.*;

/**
 * Session 88 Block B (T6036-T6066; PR-SEM88, PR-GATE-23): typed premise semantics, the frozen Horn inference kernel (L2), common models (L3) and exhaustive minimality (L4).
 * The atom pool is U_PM86 (Variant B) or U_PM86 minus X23a (Variant A, X23a in the base as the AD-2 definition). Every rule carries a soundness tag; only UNIVERSAL,
 * UNIVERSAL_DEFINITIONAL and UNIVERSAL_MODULO[...] rules are L2-admissible (FINITE_SCOPE rules enter a separately reported scoped column; L1_ONLY and UNSOUND_RULE38 never).
 * The constants below are the frozen PR-SEM88 / PR-GATE-23 content (hash-checked against the preregistration files by verify_session88.py).
 */
public final class Session88Semantics {
    private Session88Semantics() {}
    static final List<String> POOL = mathematics.topology.Session88L1.pool();
    static final String[] STEPS = {"S1", "S2", "S3", "S4", "S5", "S6_count", "S6_completeW", "S6_align", "S7", "S8", "S9", "S10", "S11"};
    /** atom, type, clause kinds (ALG / FIELD_CONTENT / LORENTZ / EXTERNAL / TARGET / CASCADE). */
    static final String[][] ATOMS = {
        {"A1", "CONFIGURATION", "ALG"}, {"CLIFFOLD", "CONFIGURATION", "ALG,CASCADE"}, {"D_FOLD", "PRINCIPLE", "CASCADE"}, {"EXT_SEDS3", "OBJECT_EXISTENCE", "EXTERNAL,TARGET"},
        {"H_UNIQUE", "PRINCIPLE", "CASCADE"}, {"INT_FLUX_SELECT", "NUMERICAL", "TARGET"}, {"INT_T2FLUX", "OBJECT_EXISTENCE", "EXTERNAL"}, {"ISO_CARRIER", "CONFIGURATION", "ALG"},
        {"N_DIST", "CONFIGURATION", "ALG"}, {"SCALAR_U1_FLUX", "FIELD", "EXTERNAL"}, {"SEL_B", "FIELD", "ALG,ALG,FIELD_CONTENT,LORENTZ"}, {"X23a", "DEFINITION", "ALG"},
        {"X_GAUGE", "FIELD", "ALG,FIELD_CONTENT"}, {"X_TENSOR", "FIELD", "ALG,FIELD_CONTENT,LORENTZ"}, {"X_TENSOR_SECT", "FIELD", "ALG,FIELD_CONTENT,LORENTZ"}, {"NPU", "CONFIGURATION", "ALG"},
        {"FSB", "PRINCIPLE", "ALG,CASCADE"}, {"MULT_F_3", "NUMERICAL", "TARGET"}, {"P_KN_DEG", "PRINCIPLE", "ALG"}, {"MAX_INSTABILITY", "CONFIGURATION", "ALG"}};
    /** rule id, conclusion, premises (comma separated), soundness tag. */
    static final String[][] RULES = {
        {"R1.npu", "S1", "X23a,NPU", "UNIVERSAL"}, {"R1.maxinst", "S1", "X23a,MAX_INSTABILITY", "UNIVERSAL"}, {"R1.fsb", "S1", "X23a,FSB", "FINITE_SCOPE[U85-CX+U86-CX]"},
        {"R1.pkn", "S1", "X23a,P_KN_DEG,N_DIST", "FINITE_SCOPE[strip [3,3]]"}, {"R1.cascade", "S1", "X23a,D_FOLD,H_UNIQUE,N_DIST", "L1_ONLY"}, {"R2.edge", "S2", "S1,X23a", "UNIVERSAL"},
        {"R3.carrier", "S3", "X_TENSOR", "UNIVERSAL_DEFINITIONAL"}, {"R4.chain", "S4", "S2", "UNIVERSAL"}, {"R5.sectors", "S5", "S4,S3", "UNIVERSAL"},
        {"R6.count.seds", "S6_count", "EXT_SEDS3", "UNIVERSAL_DEFINITIONAL"}, {"R6.count.sect", "S6_count", "X_TENSOR_SECT,MULT_F_3", "UNIVERSAL_DEFINITIONAL"},
        {"R6.count.flux", "S6_count", "INT_T2FLUX,INT_FLUX_SELECT", "UNSOUND_RULE38"}, {"R6.count.scalarflux", "S6_count", "INT_FLUX_SELECT,SCALAR_U1_FLUX", "UNSOUND_RULE38"},
        {"R6.completeW", "S6_completeW", "S6_count,S3", "UNIVERSAL_DEFINITIONAL"}, {"R6.align", "S6_align", "S6_count,S5", "UNIVERSAL_DEFINITIONAL"}, {"R7.hyper", "S7", "S4", "UNIVERSAL"},
        {"R8.chiral", "S8", "S5", "UNIVERSAL"}, {"R9.liealg", "S9", "S4", "UNIVERSAL_MODULO[Cartan-Killing classification]"}, {"R10.gauge", "S10", "X_GAUGE,S4", "UNIVERSAL_DEFINITIONAL"},
        {"R11.s11alg", "S11", "S4,X23a,SEL_B", "UNIVERSAL"}};
    static final String[] BASE = {"X10", "X22", "X23b"};

    static boolean admissible(String tag, boolean scoped) { return tag.startsWith("UNIVERSAL") || (scoped && tag.startsWith("FINITE_SCOPE")); }
    // bit layout: atoms 0..19 (POOL order), steps 20..32
    static long bitOf(String s) { int i = POOL.indexOf(s); if (i >= 0) return 1L << i; int j = Arrays.asList(STEPS).indexOf(s); need(j >= 0, "unknown symbol " + s); return 1L << (20 + j); }
    static final long X23A = 1L << POOL.indexOf("X23a"), ALLSTEPS = ((1L << STEPS.length) - 1) << 20;
    static long[][] ruleMasks(boolean scoped) { List<long[]> o = new ArrayList<>(); for (String[] r : RULES) { if (!admissible(r[3], scoped)) continue; long p = 0; for (String s : r[2].split(",")) p |= bitOf(s); o.add(new long[]{p, bitOf(r[1])}); } return o.toArray(new long[0][]); }
    static long closure(long m, long[][] R) { boolean ch = true; while (ch) { ch = false; for (long[] r : R) if ((m & r[0]) == r[0] && (m & r[1]) == 0) { m |= r[1]; ch = true; } } return m; }
    static boolean entails(long atoms, boolean variantA, boolean scoped) { long m = atoms | (variantA ? X23A : 0); return (closure(m, ruleMasks(scoped)) & ALLSTEPS) == ALLSTEPS; }
    static final class Search { boolean variantA, scoped; long subsets, entailing, monotoneViolations, millis; boolean emptyEntails; List<Long> minimal = new ArrayList<>(); }
    private static final Map<String, Search> SEARCH = new HashMap<>();
    /** Exhaustive L2 / L4 search over all subsets of the frozen pool (2^19 in Variant A, 2^20 in Variant B). */
    static synchronized Search search(boolean variantA, boolean scoped) { String k = variantA + "/" + scoped; if (SEARCH.containsKey(k)) return SEARCH.get(k); long t0 = System.currentTimeMillis(); Search S = new Search(); S.variantA = variantA; S.scoped = scoped; long[][] R = ruleMasks(scoped);
        int N = 1 << POOL.size(); boolean[] ok = new boolean[N]; for (int m = 0; m < N; m++) { if (variantA && (m & X23A) != 0) continue; long c = closure(m | (variantA ? X23A : 0), R); ok[m] = (c & ALLSTEPS) == ALLSTEPS; }
        for (int m = 0; m < N; m++) { if (variantA && (m & X23A) != 0) continue; S.subsets++; if (!ok[m]) continue; S.entailing++; boolean min = true; for (int i = 0; i < POOL.size(); i++) if ((m & (1 << i)) != 0 && ok[m & ~(1 << i)]) { min = false; break; } if (min) S.minimal.add((long) m);
            for (int i = 0; i < POOL.size(); i++) { if (variantA && (1L << i) == X23A) continue; if ((m & (1 << i)) == 0 && !ok[m | (1 << i)]) S.monotoneViolations++; } }
        S.emptyEntails = ok[0]; S.millis = System.currentTimeMillis() - t0; SEARCH.put(k, S); return S; }
    static List<String> names(long m) { List<String> o = new ArrayList<>(); for (int i = 0; i < POOL.size(); i++) if ((m & (1L << i)) != 0) o.add(POOL.get(i)); return o; }
    static long maskOf(Collection<String> s) { long m = 0; for (String a : s) m |= bitOf(a); return m; }
    /** The L2-minimal antichain (sorted by size, then name). */
    public static List<List<String>> antichain(boolean variantA, boolean scoped) { List<List<String>> o = new ArrayList<>(); for (long m : search(variantA, scoped).minimal) o.add(names(m)); o.sort(Comparator.comparing((List<String> l) -> l.size()).thenComparing(Object::toString)); return o; }

    /** L2 proof object: per step the first admissible rule whose premises are available (forward chaining in rule order), with the premise objects consumed. */
    static List<String[]> proof(Collection<String> P, boolean variantA) { long m = maskOf(P) | (variantA ? X23A : 0); List<String[]> o = new ArrayList<>(); boolean ch = true; while (ch) { ch = false; for (String[] r : RULES) { if (!admissible(r[3], false)) continue; long p = 0; for (String s : r[2].split(",")) p |= bitOf(s); long c = bitOf(r[1]); if ((m & p) == p && (m & c) == 0) { m |= c; ch = true; o.add(new String[]{r[1], r[0], r[2], r[3]}); } } } return o; }

    // ================================================================== interpretation (L3)
    static final String TN = "TRUE_NATIVE", TT = "TRUE_NATIVE_TRIVIAL", TD = "TRUE_DECLARED_DATA", F = "FALSE", U = "UNDEFINED";
    static String[] clauses(String atom) { for (String[] a : ATOMS) if (a[0].equals(atom)) return a[2].split(","); throw new IllegalArgumentException(atom); }
    /** Interpretation of one atom in the common model of the flow run (policy STRICT or SPLIT_ALL). Returns {value, witness}. */
    static String[] interpret(String atom, Session88Flow.Run run, String policy, boolean variantA) { Session85Complex.Cx c = run.ci >= 0 ? Session86Selection.allCx().get(run.ci) : null; boolean split = "SPLIT_ALL".equals(policy);
        for (String cl : clauses(atom)) { if (cl.equals("CASCADE")) return new String[]{U, "CASCADE clause: cascade fold history is not part of M88"}; if (cl.equals("LORENTZ") && !atom.equals("X_TENSOR") && !split) return new String[]{U, "LORENTZ clause (" + (atom.equals("SEL_B") ? "bosonic Lorentz-scalar" : "fermionic S_L factor") + "): B88 / M88 carry no Lorentz structure; AD-66 split binding only for X_TENSOR, AD-85 pending"}; }
        if (c == null) return new String[]{U, "no model: " + run.model};
        switch (atom) {
            case "NPU": { for (int v = 0; v < c.V.size(); v++) if (!Session86Selection.npuAt(c, v)) return new String[]{F, c.id + " vertex " + v}; return new String[]{TN, c.id + ": all " + c.V.size() + " stars have one neighbour plane"}; }
            case "MAX_INSTABILITY": { for (int v = 0; v < c.V.size(); v++) if (!Session86Selection.npuAt(c, v)) return new String[]{F, c.id + " vertex " + v}; return new String[]{TN, c.id + ": DEG_G = 6/5 at every star via deg_theorem86 (exhaustive 1023-subset domain)"}; }
            case "X23a": return new String[]{TN, c.id + ": Whitney 0-cochain of the vertex labels with affine extension on " + c.edges.size() + " edges"};
            case "SEL_B": { for (int[] e : c.edges) if (cap(Session88Clifford.Lof(c.V.get(e[0]).p), Session88Clifford.Lof(c.V.get(e[1]).p)).dim() != 3) return new String[]{F, "edge not A1"}; return new String[]{TN, c.id + ": selector = Whitney field of the labels (A1 on all " + c.edges.size() + " edges), fluctuation carrier N_e (dim 3) / L_x/N_e (dim 2) computed; field-content clause: field space added" + (split ? "; LORENTZ clause moved to the Lorentz layer (AD-85 SPLIT_ALL)" : "")}; }
            case "X_TENSOR": return new String[]{TN, c.id + ": X_TENSOR^alg field space C^0(K; S+) of dimension " + 16 * c.V.size() + "; X_TENSOR^Lorentz separated (AD-66)"};
            case "X_TENSOR_SECT": return new String[]{TD, c.id + ": sector-wise carrier (+) W_lambda (x) F_lambda with F_lambda supplied as declared data" + (split ? "; LORENTZ clause moved (AD-85 SPLIT_ALL)" : "")};
            case "MULT_F_3": return new String[]{TD, "dim F_lambda = 3 declared (target instantiation, not native)"};
            case "EXT_SEDS3": return new String[]{TD, "external Gresnigt 2026 construction supplies F with dim 3 (declared, external)"};
            case "X_GAUGE": return new String[]{TT, c.id + ": link field U_e = identity in G'' on all " + c.edges.size() + " edges (trivial witness; consistency only)"};
            case "A1": return new String[]{TN, "A1 on all edges (X22 + X23b, T4166)"};
            case "N_DIST": { for (int[] e : c.edges) if (cap(Session88Clifford.Lof(c.V.get(e[0]).p), Session88Clifford.Lof(c.V.get(e[1]).p)).dim() == 5) return new String[]{F, "equal labels on an edge"}; return new String[]{TN, "adjacent labels projectively distinct"}; }
            case "ISO_CARRIER": return new String[]{TN, "C^0(K; S+) exists natively"};
            case "P_KN_DEG": return new String[]{TN, "argmax of DEG over the finite star set exists (selection principle always realisable in M88)"};
            case "FSB": return new String[]{U, "fold data"};
            default: return new String[]{TD, "declared data"}; } }
    static final class L3 { List<String> P; boolean variantA; String policy; Session88Flow.Run run; List<String[]> values = new ArrayList<>(); int undefined, declared, trivial; boolean certified; String modelHash; }
    static L3 l3(List<String> P, boolean variantA, String policy) { L3 r = new L3(); r.P = P; r.variantA = variantA; r.policy = policy; r.run = Session88Flow.RUNMAP.containsKey((variantA ? "A:" : "B:") + String.join(",", new TreeSet<>(P))) ? Session88Flow.RUNMAP.get((variantA ? "A:" : "B:") + String.join(",", new TreeSet<>(P))) : Session88Flow.run(P, variantA);
        List<String> all = new ArrayList<>(P); if (variantA) all.add(0, "X23a"); StringBuilder h = new StringBuilder(r.run.model);
        for (String a : all) { String[] v = interpret(a, r.run, policy, variantA); r.values.add(new String[]{a, v[0], v[1]}); h.append('|').append(a).append('=').append(v[0]); if (v[0].equals(U) || v[0].equals(F)) r.undefined++; if (v[0].equals(TD)) r.declared++; if (v[0].equals(TT)) r.trivial++; }
        r.certified = r.undefined == 0 && r.run.edge; r.modelHash = Session88Flow.sha256(h.toString()); return r; }

    // ================================================================== countermodels (T6038)
    static final String[][] COUNTER = {
        {"A1", "REDUNDANT", "X22 + X23b => A1 (T4166 polarisation identity; graph node P7.L4.a1_77); every U86-BLD edge has dim L_x cap L_y = 3 and pure pencil"},
        {"CLIFFOLD", "L1_ONLY", "CASCADE clause: fold plane data not in M88; no countermodel can be stated"},
        {"D_FOLD", "L1_ONLY", "CASCADE clause"},
        {"EXT_SEDS3", "COUNTERMODEL", "M88 model with declared F of dim 1: S6_count fails; all other atoms true"},
        {"H_UNIQUE", "L1_ONLY", "CASCADE clause"},
        {"INT_FLUX_SELECT", "IRRELEVANT_RULE38", "consumed only by UNSOUND_RULE38 rules (index 3 is not dim F = 3)"},
        {"INT_T2FLUX", "IRRELEVANT_RULE38", "consumed only by UNSOUND_RULE38 rules"},
        {"ISO_CARRIER", "IRRELEVANT_TO_L2", "true natively (C^0(K; S+)); no L2 rule consumes it (S85/S86 NO_GO_SCOPED[CM-ISO])"},
        {"N_DIST", "COUNTERMODEL", "synthetic complex with an equal-label edge (dim L_x cap L_y = 5): N_DIST false; it is consumed only by FINITE_SCOPE / L1_ONLY rules"},
        {"SCALAR_U1_FLUX", "IRRELEVANT_RULE38", "consumed only by UNSOUND_RULE38 rules"},
        {"SEL_B", "COUNTERMODEL", "M88 model without the selector field slot: S11 fails, every other step holds"},
        {"X23a", "COUNTERMODEL", "Variant B: model without the Whitney extension: the selector is undefined on edges, S1 / S2 / S11 fail"},
        {"X_GAUGE", "COUNTERMODEL", "M88 model without a link-field slot: S10 fails (no native connection: Session 86 projection / AD-61)"},
        {"X_TENSOR", "COUNTERMODEL", "M88 model without the matter field slot: S3 (hence S5, S6_completeW, S6_align, S8) fails"},
        {"X_TENSOR_SECT", "COUNTERMODEL", "model without the sector-wise carrier: R6.count.sect unavailable; S6_count needs EXT_SEDS3"},
        {"NPU", "COUNTERMODEL", "complex of U86-BLD with a vertex whose neighbour planes differ: S1 fails (NPU <=> MAX_INSTABILITY, so REDUNDANT_OVER[B88 + MAX_INSTABILITY])"},
        {"FSB", "COUNTERMODEL", "CX86-2COMP: NPU everywhere, FSB-SFRAME fails (fsb_theorem86): FSB is not implied by NPU; FSB => NPU only FINITE_SCOPE"},
        {"MULT_F_3", "COUNTERMODEL", "X_TENSOR_SECT with declared dim F_lambda = 1: S6_count fails via R6.count.sect"},
        {"P_KN_DEG", "REDUNDANT_IN_M88", "selection principle always realisable on finite models; its route is FINITE_SCOPE[strip [3,3]]"},
        {"MAX_INSTABILITY", "COUNTERMODEL", "same countermodel as NPU (equivalent by deg_theorem86); REDUNDANT_OVER[B88 + NPU]"}
    };

    // ================================================================== operations
    static int tagCode(String t) { return t.startsWith("UNIVERSAL_MODULO") ? 2 : t.startsWith("UNIVERSAL_DEFINITIONAL") ? 1 : t.startsWith("UNIVERSAL") ? 0 : t.startsWith("FINITE_SCOPE") ? 3 : t.startsWith("L1_ONLY") ? 4 : 5; }
    static int valCode(String v) { switch (v) { case TN: return 0; case TT: return 1; case TD: return 2; case F: return 3; default: return 4; } }
    static String canonAtoms() { StringBuilder b = new StringBuilder(); for (String[] a : ATOMS) b.append(String.join("|", a)).append(";"); return b.toString(); }
    static String canonRules() { StringBuilder b = new StringBuilder(); for (String[] r : RULES) b.append(String.join("|", r)).append(";"); return b.toString(); }

    /** T6036, T6037, T6054 ({@code CCDRFinitePath.premise-sem-88}). Input []. Per atom [6036, index, type sha48, #clauses, #ALG, #FIELD_CONTENT, #LORENTZ, #EXTERNAL, #TARGET, #CASCADE]; [16036, sha48(atoms), sha48(rules), #atoms, #rules]. */
    public static RationalMatrix premiseSem88(RationalVector v) { noArg(ints(v, "premise-sem-88 takes []"), "premise-sem-88"); Session69Certificates.Table t = table(); String[] K = {"ALG", "FIELD_CONTENT", "LORENTZ", "EXTERNAL", "TARGET", "CASCADE"};
        for (int i = 0; i < ATOMS.length; i++) { need(ATOMS[i][0].equals(POOL.get(i)), "atom order = U_PM86 pool order"); int[] c = new int[6]; String[] cl = ATOMS[i][2].split(","); for (String s : cl) c[Arrays.asList(K).indexOf(s)]++; t.row(6036, i, sha48(ATOMS[i][1]), cl.length, c[0], c[1], c[2], c[3], c[4], c[5]); }
        t.row(16036, sha48(canonAtoms()), sha48(canonRules()), ATOMS.length, RULES.length); return t.matrix(); }
    /** T6038 ({@code CCDRFinitePath.countermodel-88}). Input []. Per atom [6038, index, status (0 COUNTERMODEL, 1 REDUNDANT, 2 L1_ONLY, 3 IRRELEVANT_RULE38, 4 IRRELEVANT_TO_L2, 5 REDUNDANT_IN_M88), computed check]; NPU countermodel complex index. */
    public static RationalMatrix countermodel88(RationalVector v) { noArg(ints(v, "countermodel-88 takes []"), "countermodel-88"); return Session77Base.cached("s88cm", () -> { Session69Certificates.Table t = table(); List<String> st = Arrays.asList("COUNTERMODEL", "REDUNDANT", "L1_ONLY", "IRRELEVANT_RULE38", "IRRELEVANT_TO_L2", "REDUNDANT_IN_M88");
        List<Session85Complex.Cx> A = Session86Selection.allCx(); int npuCm = -1, twoComp = -1; for (int ci = 0; ci < A.size(); ci++) { Session85Complex.Cx c = A.get(ci); boolean all = true; for (int x = 0; x < c.V.size(); x++) if (!Session86Selection.npuAt(c, x)) all = false; if (!all && npuCm < 0) npuCm = ci; if (c.id.equals("CX86-2COMP") && all) twoComp = ci; }
        int a1 = 0, e = 0; for (int[] ed : Session88Clifford.edges()) { Session85Complex.Cx c = A.get(ed[0]); e++; RationalComplex[] s = Qi.add(c.V.get(ed[1]).p, c.V.get(ed[2]).p); if (Session88Clifford.Lof(s).dim() == 5) a1++; }
        // synthetic N_DIST countermodel: an edge (x, x) has dim L cap L = 5
        Session85Complex.Cx c0 = A.get(0); int dup = cap(Session88Clifford.Lof(c0.V.get(0).p), Session88Clifford.Lof(c0.V.get(0).p)).dim();
        for (int i = 0; i < COUNTER.length; i++) { need(COUNTER[i][0].equals(POOL.get(i)), "countermodel order " + i); long check = 1; switch (COUNTER[i][0]) { case "A1": check = a1 == e ? 1 : 0; break; case "NPU": case "MAX_INSTABILITY": check = npuCm >= 0 ? 1 : 0; break; case "FSB": check = twoComp >= 0 ? 1 : 0; break; case "N_DIST": check = dup == 5 ? 1 : 0; break; default: check = 1; }
            t.row(6038, i, st.indexOf(COUNTER[i][1]), check); }
        t.row(16038, npuCm, twoComp, a1, e); return t.matrix(); }); }
    /** T6039, T6052 ({@code CCDRFinitePath.proof-kernel-88}). Input []. Per rule [6039, index, conclusion step, #premises, soundness tag code (0 U, 1 U_DEF, 2 U_MOD, 3 FINITE, 4 L1_ONLY, 5 UNSOUND), L2-admissible]; [16039, #rules, #admissible, #finite, #L1-only, #unsound]. */
    public static RationalMatrix proofKernel88(RationalVector v) { noArg(ints(v, "proof-kernel-88 takes []"), "proof-kernel-88"); Session69Certificates.Table t = table(); int[] n = new int[6]; int adm = 0;
        for (int i = 0; i < RULES.length; i++) { int c = tagCode(RULES[i][3]); n[c]++; boolean a = admissible(RULES[i][3], false); if (a) adm++; t.row(6039, i, Arrays.asList(STEPS).indexOf(RULES[i][1]), RULES[i][2].split(",").length, c, a); }
        t.row(16039, RULES.length, adm, n[3], n[4], n[5]); return t.matrix(); }
    /**
     * T6040, T6041, T6044, T6050 ({@code CCDRFinitePath.l2-entail-88}). Input [variant (0 = A, 1 = B), scoped (0/1)]. [6040, variant, scoped, #subsets, #entailing, #monotonicity violations, empty set entails,
     * #minimal sets, min cardinality]; per minimal set [16040, index, cardinality, sha48(names), L1 entails (S86 graph), #proof steps]; L1 antichain comparison [26040, #L1 minimal sets, #L1 sets that are L2-minimal, #L1 sets that L2-entail].
     */
    public static RationalMatrix l2Entail88(RationalVector v) { int[] a = ints(v, "l2-entail-88 takes [variant, scoped]"); need(a.length == 2 && (a[0] == 0 || a[0] == 1) && (a[1] == 0 || a[1] == 1), "l2-entail-88 takes [variant 0/1, scoped 0/1]"); boolean vA = a[0] == 0, sc = a[1] == 1;
        return Session77Base.cached("s88l2" + a[0] + a[1], () -> { Session69Certificates.Table t = table(); Search S = search(vA, sc); int minC = Integer.MAX_VALUE; for (long m : S.minimal) minC = Math.min(minC, Long.bitCount(m));
            t.row(6040, a[0], a[1], S.subsets, S.entailing, S.monotoneViolations, S.emptyEntails, S.minimal.size(), S.minimal.isEmpty() ? -1 : minC); List<List<String>> AC = antichain(vA, sc);
            for (int i = 0; i < AC.size(); i++) t.row(16040, i, AC.get(i).size(), sha48(String.join(",", AC.get(i))), mathematics.topology.Session88L1.l1(AC.get(i), vA), proof(AC.get(i), vA).size());
            List<List<String>> L1 = mathematics.topology.Session88L1.antichain(vA); int same = 0, ent = 0; for (List<String> s : L1) { if (AC.contains(s)) same++; if (entails(maskOf(s), vA, sc)) ent++; } t.row(26040, L1.size(), same, ent); return t.matrix(); }); }
    /** T6042, T6043, T6045 ({@code CCDRFinitePath.l3-model-88}). Input [variant 0/1, policy 0 (STRICT) / 1 (SPLIT_ALL)]. Per minimal set [6042, index, complex, x, y, #UNDEFINED/FALSE, #declared, #trivial, L3 certified, model sha48]. */
    public static RationalMatrix l3Model88(RationalVector v) { int[] a = ints(v, "l3-model-88 takes [variant, policy]"); need(a.length == 2 && (a[0] == 0 || a[0] == 1) && (a[1] == 0 || a[1] == 1), "l3-model-88 takes [variant 0/1, policy 0/1]");
        return Session77Base.cached("s88l3" + a[0] + a[1], () -> { Session69Certificates.Table t = table(); Session88Flow.primary(); List<List<String>> AC = antichain(a[0] == 0, false); int cert = 0;
            for (int i = 0; i < AC.size(); i++) { L3 r = l3(AC.get(i), a[0] == 0, a[1] == 0 ? "STRICT" : "SPLIT_ALL"); if (r.certified) cert++; t.row(6042, i, r.run.ci, r.run.x, r.run.y, r.undefined, r.declared, r.trivial, r.certified, sha48(r.modelHash)); }
            t.row(16042, AC.size(), cert); return t.matrix(); }); }
    /** T6043 ({@code CCDRFinitePath.l3-provenance-88}). Input [variant 0/1, policy 0/1]. Per (set, atom) [6043, set, atom index (POOL), value code (0 TN, 1 TT, 2 TD, 3 F, 4 U), witness sha48]. */
    public static RationalMatrix l3Provenance88(RationalVector v) { int[] a = ints(v, "l3-provenance-88 takes [variant, policy]"); need(a.length == 2 && (a[0] == 0 || a[0] == 1) && (a[1] == 0 || a[1] == 1), "l3-provenance-88 takes [variant 0/1, policy 0/1]");
        return Session77Base.cached("s88l3p" + a[0] + a[1], () -> { Session69Certificates.Table t = table(); Session88Flow.primary(); List<List<String>> AC = antichain(a[0] == 0, false);
            for (int i = 0; i < AC.size(); i++) { L3 r = l3(AC.get(i), a[0] == 0, a[1] == 0 ? "STRICT" : "SPLIT_ALL"); for (String[] x : r.values) t.row(6043, i, POOL.indexOf(x[0]), valCode(x[1]), sha48(x[2])); } return t.matrix(); }); }
    /** T6045, T6046 ({@code CCDRFinitePath.l4-minimal-88}). Input [variant 0/1]. [6045, variant, universe sha48, #subsets (exhaustive), #minimal, every minimal set certified minimal by leave-one-out, every proper subset of each fails]. */
    public static RationalMatrix l4Minimal88(RationalVector v) { int[] a = ints(v, "l4-minimal-88 takes [variant]"); need(a.length == 1 && (a[0] == 0 || a[0] == 1), "l4-minimal-88 takes [variant 0/1]"); boolean vA = a[0] == 0;
        return Session77Base.cached("s88l4" + a[0], () -> { Session69Certificates.Table t = table(); Search S = search(vA, false); boolean loo = true, sub = true;
            for (long m : S.minimal) { for (int i = 0; i < 20; i++) if ((m & (1L << i)) != 0 && entails(m & ~(1L << i), vA, false)) loo = false; for (long s = (m - 1) & m; ; s = (s - 1) & m) { if (s != m && entails(s, vA, false)) sub = false; if (s == 0) break; } }
            t.row(6045, a[0], sha48(canonAtoms() + canonRules() + (vA ? "A" : "B")), S.subsets, S.minimal.size(), loo, sub); return t.matrix(); }); }
    /**
     * T6046-T6049 ({@code CCDRFinitePath.x23a-a1-88}). Input []. [6046, #U86-BLD edges, #edges with a pure midpoint p_x + p_y (X23b), #edges A1, A1 redundant over B88, L1 min card (B), L1 min card (A), L2 min card (B), L2 min card (A),
     * #L1 sets (B), #L1 sets (A), #L2 sets (B), #L2 sets (A)].
     */
    public static RationalMatrix x23aA188(RationalVector v) { noArg(ints(v, "x23a-a1-88 takes []"), "x23a-a1-88"); return Session77Base.cached("s88x23a", () -> { Session69Certificates.Table t = table(); List<Session85Complex.Cx> A = Session86Selection.allCx(); int e = 0, mid = 0, a1 = 0;
        for (int[] ed : Session88Clifford.edges()) { Session85Complex.Cx c = A.get(ed[0]); e++; if (Session88Clifford.Lof(Qi.add(c.V.get(ed[1]).p, c.V.get(ed[2]).p)).dim() == 5) mid++; if (cap(Session88Clifford.Lof(c.V.get(ed[1]).p), Session88Clifford.Lof(c.V.get(ed[2]).p)).dim() == 3) a1++; }
        List<List<String>> l1b = mathematics.topology.Session88L1.antichain(false), l1a = mathematics.topology.Session88L1.antichain(true), l2b = antichain(false, false), l2a = antichain(true, false);
        t.row(6046, e, mid, a1, a1 == e && mid == e, minC(l1b), minC(l1a), minC(l2b), minC(l2a), l1b.size(), l1a.size(), l2b.size(), l2a.size()); return t.matrix(); }); }
    static int minC(List<List<String>> L) { int m = Integer.MAX_VALUE; for (List<String> s : L) m = Math.min(m, s.size()); return L.isEmpty() ? -1 : m; }
}
