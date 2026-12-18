package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.jordan.Session83Family;
import mathematics.jordan.Session83Universe;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 83 (T5236-T5255, T5301-T5330; PR-LEDGER-83, PR-SST-83, PR-GATE-18): the premise ledger Lambda_all of the gate, its partition into [SEL], [FAM] and Lambda_gen,
 * the gate matrix v18 (every cell reports its own node's status - the Session 82 "dstrat" column erratum), and the SST-83 certificate with its terminal guard.
 * <p><b>Ledger.</b> Lambda_all = union of the premises of every antichain member of P7.STRUCT82.GATE and P7.STRUCT83.GATE plus the route premises of PR-LEDGER-83
 * (CURIE, TAU_TRANSPORT, DESCENT, CLIFFOLD, SPINZ4, D0_EQ_M, F_ALIGN, D_FOLD, H_UNIQUE). [SEL] = the premises certified R1-equivalent to A3 on the T_nat models of U83,
 * [FAM] = the premises certified R1-equivalent to MULT_F_3 on the T-models of Ufam. Everything else is Lambda_gen; a premise whose R1 equivalence is not representable on the
 * certified universe stays in Lambda_gen (no class membership is assumed).
 * <p><b>Terminal guard.</b> SST-83(b) needs containment necessity: every sufficient package (antichain member) contains a certified [SEL] and a certified [FAM] member.
 * Where a package reaches the endpoint through a strictly stronger, uncertified premise (D_FOLD + H_UNIQUE; EXT_SEDS3; the flux packages) the certificate fails and the
 * result is SST83_NOT_CLOSED_WITH_EXACT_REASON together with the strongest proved conditional theorem over Lambda_gen^- (Lambda_gen without those premises).
 */
public final class Session83StructGate {
    private Session83StructGate() {}
    static final String GATE = "P7.STRUCT83.GATE";
    static final String[] COLS = {"author", "all_extensions", "lambda_gen", "lambda_gen_sel", "lambda_gen_sel_fam", "lambda_gen_minus_dfold_hunique_fam", "lambda_gen_minus", "lambda_gen_minus_sel_fam", "lambda_gen_minus_sel", "lambda_gen_minus_fam"};
    static final String[] SEL_CAND = {"X.A3.P7", "X.T_COLL.P7", "X.X14", "X.CURIE.P7", "X.TAU_TRANSPORT.P7", "X.DESCENT.P7", "X.SP_2.P7"};
    static final String[] FAM_CAND = {"X.MULT_F_3.P7"};
    static final String[] ROUTE = {"X.CURIE.P7", "X.TAU_TRANSPORT.P7", "X.DESCENT.P7", "X.CLIFFOLD.P7", "X.SPINZ4.P7", "X.D0_EQ_M.P7", "X.F_ALIGN.P7", "X.D_FOLD.P7", "X.H_UNIQUE.P7"};
    static final String[] STRONGER_SEL = {"X.D_FOLD.P7", "X.H_UNIQUE.P7"};
    static final String[] STRONGER_FAM = {"X.EXT_SEDS3.P7", "X.INT_FLUX_SELECT.P7", "X.INT_T2FLUX.P7", "X.SCALAR_U1_FLUX.P7"};
    static final String[] VERDICT = {"DERIVED_FROM_HC", "INDEPENDENT[U83]", "INDEPENDENT[Ufam]", "ELIMINABLE", "BLOCKED_WITH_EXACT_REASON"};

    // ------------------------------------------------------------------------------------------------ ledger
    static final class Ledger { TreeSet<String> all = new TreeSet<>(), sel = new TreeSet<>(), fam = new TreeSet<>(), gen = new TreeSet<>(), genMinus = new TreeSet<>(); Map<String, Integer> verdict = new LinkedHashMap<>(); Map<String, String> reason = new LinkedHashMap<>();
        long[] selR1, indep, famIndep; boolean spinEntailed; }
    private static Ledger LEDGER;
    static synchronized Ledger ledger() { if (LEDGER != null) return LEDGER; Ledger L = new Ledger(); Session71TypedGraph g = Session83TypedGraph.spec(); Session79TypedGraph.Antichains A = Session83TypedGraph.antichains();
        for (TreeSet<String> m : Session82TypedGraph.antichains().of("P7.STRUCT82.GATE")) L.all.addAll(m); for (TreeSet<String> m : A.of(GATE)) L.all.addAll(m); for (String r : ROUTE) if (g.ext.contains(r)) L.all.add(r);
        // R1 certificates on U83 (T_nat) for the [SEL] candidates
        L.selR1 = Session83Universe.selR1(); long t = L.selR1[0]; boolean[] selOk = {true, L.selR1[1] == t, L.selR1[2] == t, L.selR1[3] == t, L.selR1[4] == t, L.selR1[4] == t, L.selR1[5] == t};
        for (int i = 0; i < SEL_CAND.length; i++) if (selOk[i] && L.all.contains(SEL_CAND[i])) L.sel.add(SEL_CAND[i]);
        RationalMatrix f0 = Session83Family.gfamGrammar83(new RationalVector(Rational.ZERO)); boolean famEq = f0.get(0, 8).signum() != 0; if (famEq) for (String x : FAM_CAND) if (L.all.contains(x)) L.fam.add(x);
        for (String x : L.all) if (!L.sel.contains(x) && !L.fam.contains(x)) L.gen.add(x);
        L.genMinus.addAll(L.gen); L.genMinus.removeAll(Arrays.asList(STRONGER_SEL)); L.genMinus.removeAll(Arrays.asList(STRONGER_FAM));
        L.indep = Session83Universe.independence83(); RationalMatrix f4 = Session83Family.gfamGrammar83(new RationalVector(Rational.of(4))); L.famIndep = new long[4]; for (int i = 0; i < 4; i++) L.famIndep[i] = f4.get(i, 4).signum();
        L.spinEntailed = f4.get(4, 1).signum() != 0;
        for (String x : L.gen) { String b = Session79Premises.base(x); int v = 4; String r;
            switch (b) {
                case "A1": case "X23a": v = L.indep[0] > 0 && L.indep[2] > 0 ? 1 : 4; r = "U83 witness: N_DIST holds and A1 fails (non-A1 star), and T_nat models where both hold (universe-u83-finite-83, independence83)"; if (b.equals("X23a")) r += "; X23a is the A1 admissibility clause of the label definition (author definition in its predating part)"; break;
                case "N_DIST": v = L.indep[1] > 0 && L.indep[2] > 0 ? 1 : 4; r = "U83 witness: A1 holds and N_DIST fails (repeated label), and T_nat models where both hold"; break;
                case "X_TENSOR": v = L.famIndep[0] > 0 ? 2 : 4; r = "Ufam: models with the remaining T-conditions and no independent carrier (product universe; scope: flag encoding)"; break;
                case "F_ALIGN": v = L.famIndep[1] > 0 ? 2 : 4; r = "Ufam: models with the remaining T-conditions and no alignment"; break;
                case "D0_EQ_M": v = L.famIndep[3] > 0 ? 2 : 4; r = "Ufam: models with the remaining T-conditions and d0_total != m (nu16 = 0 still possible: d0_total = m + 16 n)"; break;
                case "SPINZ4": v = L.spinEntailed ? 3 : 4; r = "entailed by D0_EQ_M and mbar = 0 (nu16 = 15 (m - mbar) + d0_total = 16 m = 0 mod 16): eliminable relative to Lambda_gen, not independent"; break;
                case "X10": v = 3; r = "convention: native symmetry acts transitively on the frame choices and the endpoint outputs are representative-independent (S78 T4336, T4509/T4521)"; break;
                case "D_FOLD": case "H_UNIQUE": r = "jointly entail A3 (fold-plane theorem) but are not R1-equivalent to A3 (A3 is a star property; they constrain cascade histories); absent from the predating texts (dictionary-search-83): stronger than [SEL], not adopted"; break;
                case "EXT_SEDS3": case "INT_FLUX_SELECT": case "INT_T2FLUX": case "SCALAR_U1_FLUX": r = "sufficient for S6 in a v17 package; R1 equivalence with MULT_F_3 is not representable on Ufam (flux / external degree data are not Ufam atoms): stronger than or equal to [FAM], uncertified"; break;
                case "CLIFFOLD": r = "edge realisability by two reflections is a theorem (fold-pair-83: every A1 edge, free lambda), but the dictionary clause fold = A0 normal is the D_FOLD content, absent from the predating texts"; break;
                case "X_TENSOR_SECT": r = "sector-wise generalisation (AD-24, SP panel NOT YET under AD-28): not separately represented on Ufam"; break;
                case "SEL_B": r = "bosonic W-valued selector: no certified universe of selector fields; derivation from HC + T_pre not found"; break;
                case "X_GAUGE": r = "G'' is computed, but the existence of an independent G''-valued link field is a field-content premise with no certified universe"; break;
                case "X22": case "X23b": r = "component of the A1 label definition (rank-one labels / cone admissibility); every U83 model satisfies it by construction, so U83 certifies no countermodel"; break;
                default: r = "no certified universe and no derivation from HC + T_pre in Session 83"; }
            L.verdict.put(x, v); L.reason.put(x, r); }
        LEDGER = L; return L; }

    // ------------------------------------------------------------------------------------------------ gate matrix v18
    static Set<String> col(int c) { Ledger L = ledger(); Session71TypedGraph g = Session83TypedGraph.spec(); Set<String> E = new HashSet<>();
        switch (c) { case 0: return g.enabled(0); case 1: return g.enabled(1); case 2: E.addAll(L.gen); break; case 3: E.addAll(L.gen); E.addAll(L.sel); break; case 4: E.addAll(L.gen); E.addAll(L.sel); E.addAll(L.fam); break;
            case 5: E.addAll(L.genMinus); E.addAll(Arrays.asList(STRONGER_SEL)); E.addAll(L.fam); break; case 6: E.addAll(L.genMinus); break; case 7: E.addAll(L.genMinus); E.addAll(L.sel); E.addAll(L.fam); break;
            case 8: E.addAll(L.genMinus); E.addAll(L.sel); break; default: E.addAll(L.genMinus); E.addAll(L.fam); }
        E.retainAll(g.ext); return E; }
    public static int status(String id, int c) { return Session83TypedGraph.spec().eval(col(c)).status(id); }
    static Rational[] pad(int w, long... v) { long[] o = new long[w]; System.arraycopy(v, 0, o, 0, v.length); return Session71TypedGraph.row(o); }
    static String sid(String k, int s) { return k + ".STRUCT83." + (s == 12 ? "GATE" : s == 13 ? "S6_count" : s == 14 ? "S6_completeW" : s == 15 ? "S6_align" : "S" + s); }

    /**
     * T5305-T5310 ({@code CCDRFinitePath.struct-gate-83}). Input [column 0..9] (author, all, Lambda_gen, +[SEL], +[SEL]+[FAM], Lambda_gen^- + D_FOLD + H_UNIQUE + [FAM], Lambda_gen^-, +[SEL]+[FAM], +[SEL], +[FAM]).
     * Rows per active path: [path, status S1..S11, GATE, S6_count, S6_completeW, S6_align]; final row [99, status P7.DSTRAT83, P7.DSTRAT83_FULL, P7.DSTRAT82, P7.L4.selection_chain83, P7.L4.chr_route83] - each cell is its own node.
     */
    public static RationalMatrix struct83Gate(Rational[] in) { return Session60P1Derivation.memo("struct83Gate", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [column]"); int c = Session63Derivation.intIn(in[0], 0, COLS.length - 1, "column"); List<Rational[]> out = new ArrayList<>(); Session71TypedGraph.Eval ev = Session83TypedGraph.spec().eval(col(c));
        for (String k : Session83TypedGraph.ACTIVE) { long[] r = new long[16]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 15; s++) r[s] = ev.status(sid(k, s)); out.add(Session71TypedGraph.row(r)); }
        out.add(pad(16, 99, ev.status("P7.DSTRAT83"), ev.status("P7.DSTRAT83_FULL"), ev.status("P7.DSTRAT82"), ev.status("P7.L4.selection_chain83"), ev.status("P7.L4.chr_route83")));
        return Session60P1Derivation.rows(out); }); }

    /**
     * T5236-T5255 ({@code CCDRFinitePath.ledger-83}). Input [mode].
     * <pre>
     * mode 0: [|Lambda_all|, |[SEL]|, |[FAM]|, |Lambda_gen|, |Lambda_gen^-|, #DERIVED_FROM_HC, #INDEPENDENT[U83], #INDEPENDENT[Ufam], #ELIMINABLE, #BLOCKED_WITH_EXACT_REASON, #v18 gate antichain members, #v17 gate antichain members,
     *          #premises new in v18 antichains (vs v17), #v17 antichain premises dropped in v18 (0)]
     * mode 1: per Lambda_all premise (sorted): [index, partition (0 SEL, 1 FAM, 2 Lambda_gen), class index (GENERIC 0, TARGET_SHAPED 1, CONVENTION 2, AUTHOR_DEFINITION 3), verdict (-1 for class members, else 0..4), in Lambda_gen^-,
     *          occurs in a v18 antichain member, deleting it from Lambda_gen^- + [SEL] + [FAM] breaks the gate]
     * mode 2: R1 certificates: [#T_nat models, #agree(A3, all-pairs TCOMP), #agree(A3, X14 line orbit), #agree(A3, CURIE), #agree(A3, DESCENT / TAU common annihilator, definitional), #agree(A3, SP_2 minimal star rank), U83 independence witnesses (#non-A1, #non-N_DIST), sha48]
     * </pre>
     */
    public static RationalMatrix ledger83(Rational[] in) { return Session60P1Derivation.memo("ledger83", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [mode]"); int mode = Session63Derivation.intIn(in[0], 0, 2, "mode"); Ledger L = ledger(); List<Rational[]> out = new ArrayList<>(); Session79TypedGraph.Antichains A = Session83TypedGraph.antichains();
        TreeSet<String> u17 = new TreeSet<>(), u18 = new TreeSet<>(); for (TreeSet<String> m : Session82TypedGraph.antichains().of("P7.STRUCT82.GATE")) u17.addAll(m); for (TreeSet<String> m : A.of(GATE)) u18.addAll(m);
        if (mode == 0) { long[] v = new long[5]; for (int x : L.verdict.values()) v[x]++; TreeSet<String> nw = new TreeSet<>(u18); nw.removeAll(u17); TreeSet<String> dr = new TreeSet<>(u17); dr.removeAll(u18);
            out.add(Session71TypedGraph.row(L.all.size(), L.sel.size(), L.fam.size(), L.gen.size(), L.genMinus.size(), v[0], v[1], v[2], v[3], v[4], A.of(GATE).size(), Session82TypedGraph.antichains().of("P7.STRUCT82.GATE").size(), nw.size(), dr.size())); }
        else if (mode == 1) { int i = 0; Set<String> full = col(7); for (String x : L.all) { int part = L.sel.contains(x) ? 0 : L.fam.contains(x) ? 1 : 2; Set<String> s = new HashSet<>(full); s.remove(x); boolean nec = full.contains(x) && Session83TypedGraph.spec().eval(s).status(GATE) > 1;
                out.add(Session71TypedGraph.row(i++, part, Session79Premises.classIndex(Session83Premises.classOf(x)), part == 2 ? L.verdict.get(x) : -1, L.genMinus.contains(x) ? 1 : 0, u18.contains(x) ? 1 : 0, nec ? 1 : 0)); } }
        else out.add(Session71TypedGraph.row(L.selR1[0], L.selR1[1], L.selR1[2], L.selR1[3], L.selR1[4], L.selR1[5], L.indep[0], L.indep[1], L.indep[3]));
        return Session60P1Derivation.rows(out); }); }

    /**
     * T5311-T5330 ({@code CCDRFinitePath.sst83-certificate-83}; PR-SST-83). Input [mode 0].
     * <pre>
     * 5321 form (a): [A3 native (0 unless D_FOLD and H_UNIQUE have predating credit), MULT_F_3 native (0), D_FOLD in predating text (0)]
     * 5322 [SEL]: [#v18 gate antichain members, #containing a certified [SEL] member (containment), #entailing A3 (a [SEL] member or D_FOLD + H_UNIQUE), INDEPENDENT[U83] (T_nat models with and without A3), IRREDUCIBLE[G_min^R1, U83]]
     * 5323 [FAM]: [#members, #containing MULT_F_3, #containing MULT_F_3 or a stronger family premise, INDEPENDENT[Ufam], IRREDUCIBLE[G_fam, Ufam]]
     * 5324 Lambda_gen: [|Lambda_gen|, #DERIVED_FROM_HC, #INDEPENDENT[U83], #INDEPENDENT[Ufam], #ELIMINABLE, #BLOCKED_WITH_EXACT_REASON, flag(every member has a verdict)]
     * 5325 strongest conditional theorem over Lambda_gen^-: [gate status with [SEL] + [FAM] (1 CONDITIONAL), without both, with [SEL] only, with [FAM] only, flag(both entailment-necessary relative to Lambda_gen^-)]
     * 5326 terminal: [code (0 SST83(a), 1 SST83(b), 2 SST83_NOT_CLOSED_WITH_EXACT_REASON), failed-certificate bits (1 form (a) nativity, 2 [SEL] containment necessity, 4 [FAM] containment necessity, 8 independence, 16 irreducibility, 32 Lambda_gen verdicts),
     *      SM status code (0 NOT_DERIVED), #N-gates passed (0 of 54), #Session 83 premises adopted (0)]
     * </pre>
     */
    public static RationalMatrix sst83Certificate(Rational[] in) { return Session60P1Derivation.memo("sst83Certificate", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [mode 0]"); Session63Derivation.intIn(in[0], 0, 0, "mode"); Ledger L = ledger(); List<Rational[]> out = new ArrayList<>(); Session71TypedGraph g = Session83TypedGraph.spec();
        List<TreeSet<String>> M = Session83TypedGraph.antichains().of(GATE); int cs = 0, es = 0, cf = 0, ef = 0;
        for (TreeSet<String> m : M) { boolean s = false, f = false; for (String x : m) { if (L.sel.contains(x)) s = true; if (L.fam.contains(x)) f = true; } if (s) cs++; if (s || m.containsAll(Arrays.asList(STRONGER_SEL))) es++; if (f) cf++;
            boolean sf = f; for (String x : STRONGER_FAM) if (m.contains(x)) sf = true; if (sf) ef++; }
        out.add(pad(8, 5321, 0, 0, 0));
        long[] ind = L.indep; boolean selInd = ind[4] > 0 && ind[5] > 0; RationalMatrix u = Session83Universe.universeU83Finite83(new RationalVector(Rational.of(3))); boolean selIrr = false; for (int i = 0; i < u.rows(); i++) if (u.get(i, 0).equals(Rational.of(5194))) selIrr = u.get(i, 6).signum() > 0; // 5194 col 6: R1 forced (every R1 class meeting A3 has a non-Sigma model)
        out.add(pad(8, 5322, M.size(), cs, es, selInd ? 1 : 0, selIrr ? 1 : 0));
        RationalMatrix f0 = Session83Family.gfamGrammar83(new RationalVector(Rational.ZERO)), f1 = Session83Family.gfamGrammar83(new RationalVector(Rational.ONE)); boolean famInd = f0.get(0, 9).signum() > 0, famIrr = f1.get(f1.rows() - 1, 2).signum() == 0;
        out.add(pad(8, 5323, M.size(), cf, ef, famInd ? 1 : 0, famIrr ? 1 : 0));
        long[] v = new long[5]; for (int x : L.verdict.values()) v[x]++; out.add(pad(8, 5324, L.gen.size(), v[0], v[1], v[2], v[3], v[4], L.verdict.size() == L.gen.size() ? 1 : 0));
        int sf = status(GATE, 7), none = status(GATE, 6), so = status(GATE, 8), fo = status(GATE, 9); boolean nec = sf <= 1 && none > 1 && so > 1 && fo > 1;
        out.add(pad(8, 5325, sf, none, so, fo, nec ? 1 : 0));
        int bits = 1; if (cs < M.size()) bits |= 2; if (cf < M.size()) bits |= 4; if (!selInd || !famInd) bits |= 8; if (!selIrr || !famIrr) bits |= 16; if (L.verdict.size() != L.gen.size()) bits |= 32;
        int code = (bits & ~1) == 0 ? 1 : 2; int adopted = 0; for (String x : g.ext) if (g.byId.get(x).session == 83 && !g.byId.get(x).adoption.equals("NONE")) adopted++;
        out.add(pad(8, 5326, code, bits, 0, 0, adopted));
        return Session60P1Derivation.rows(out); }); }

    // ------------------------------------------------------------------------------------------------ JSON
    static String esc(String s) { return Session71TypedGraph.js(s); }
    static String ledgerJson() { Ledger L = ledger(); StringBuilder b = new StringBuilder("{\"lambda_all\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.all))).append(", \"sel\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.sel)))
            .append(", \"fam\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.fam))).append(", \"lambda_gen\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.gen))).append(", \"lambda_gen_minus\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.genMinus))).append(", \"verdicts\": {");
        int i = 0; for (String x : L.gen) b.append(i++ > 0 ? ", " : "").append(esc(x)).append(": {\"verdict\": ").append(esc(VERDICT[L.verdict.get(x)])).append(", \"class\": ").append(esc(Session83Premises.classOf(x))).append(", \"reason\": ").append(esc(L.reason.get(x))).append("}");
        return b.append("}}").toString(); }
    static String table(Session71TypedGraph g) { Session79TypedGraph.Antichains A = Session83TypedGraph.antichains(); StringBuilder b = new StringBuilder("{");
        for (int pi = 0; pi < Session83TypedGraph.ACTIVE.length; pi++) { String k = Session83TypedGraph.ACTIVE[pi]; b.append(pi > 0 ? ", " : "").append("\"").append(k).append("\": {");
            for (int s = 1; s <= 15; s++) { String id = sid(k, s); b.append(s > 1 ? ", " : "").append("\"").append(id.substring(id.lastIndexOf('.') + 1)).append("\": {");
                for (int c = 0; c < COLS.length; c++) b.append(c > 0 ? ", " : "").append("\"").append(COLS[c]).append("\": ").append(esc(Session71TypedGraph.STATUS[status(id, c)]));
                if (k.equals("P7") && s == 12) { b.append(", \"antichain\": ["); List<TreeSet<String>> ac = A.of(id); for (int i = 0; i < ac.size(); i++) b.append(i > 0 ? ", " : "").append(Session71TypedGraph.jl(new ArrayList<>(ac.get(i)))); b.append("]"); }
                b.append("}"); }
            b.append("}"); }
        b.append(", \"DSTRAT\": {"); String[] ds = {"P7.DSTRAT83", "P7.DSTRAT83_FULL", "P7.DSTRAT82"}; for (int d = 0; d < ds.length; d++) { b.append(d > 0 ? ", " : "").append(esc(ds[d])).append(": {"); for (int c = 0; c < COLS.length; c++) b.append(c > 0 ? ", " : "").append("\"").append(COLS[c]).append("\": ").append(esc(Session71TypedGraph.STATUS[status(ds[d], c)])); b.append("}"); }
        return b.append("}}").toString(); }

    /** Writes the Session 83 typed graph JSON (v18). Usage: main(outFile). */
    public static void main(String[] args) throws Exception {
        Session71TypedGraph g = Session83TypedGraph.spec(); Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1)), z = g.eval(g.enabled(2));
        StringBuilder b = new StringBuilder("{\n \"session\": 83,\n \"version\": \"v18\",\n \"tasks\": \"T5171-T5340\",\n \"generator\": \"mathematics.topology.Session83StructGate (Java source of truth)\",\n");
        b.append(" \"n_nodes\": ").append(g.nodes.size()).append(",\n \"n_edges\": ").append(g.edges()).append(",\n \"n_ext\": ").append(g.ext.size()).append(",\n \"violations\": ").append(Session71TypedGraph.jl(g.violations)).append(",\n");
        b.append(" \"author_enabled\": ").append(Session71TypedGraph.jl(new ArrayList<>(new TreeSet<>(g.author())))).append(",\n \"premise_classes\": {");
        int i0 = 0; for (String e : new TreeSet<>(g.ext)) b.append(i0++ > 0 ? ", " : "").append(esc(e)).append(": {\"class\": ").append(esc(Session83Premises.classOf(e))).append(", \"features_G1_G6\": ").append(esc(Session83Premises.features(e)))
            .append(", \"session83_entry\": ").append(Session83Premises.isNew(e)).append(", \"primacy\": ").append(esc(Session83Premises.primacy(e))).append("}");
        b.append("},\n \"regression\": ").append(Arrays.toString(Session83TypedGraph.regression())).append(",\n \"ledger\": ").append(ledgerJson()).append(",\n \"columns\": ").append(Session71TypedGraph.jl(Arrays.asList(COLS))).append(",\n \"struct_table\": ").append(table(g)).append(",\n \"nodes\": [\n");
        for (int i = 0; i < g.nodes.size(); i++) { Session71TypedGraph.Node n = g.nodes.get(i);
            b.append("  {\"id\": ").append(esc(n.id)).append(", \"session\": ").append(n.session).append(", \"path\": ").append(esc(n.path)).append(", \"kind\": ").append(esc(n.kind))
             .append(", \"own_claim\": ").append(esc(n.own)).append(", \"all_of\": ").append(Session71TypedGraph.jl(n.all)).append(", \"any_of\": [");
            for (int j = 0; j < n.any.size(); j++) { if (j > 0) b.append(", "); b.append(Session71TypedGraph.jl(n.any.get(j))); }
            b.append("], \"scope\": ").append(esc(n.scope)).append(", \"adoption\": ").append(esc(n.adoption)).append(", \"struct\": ").append(esc(n.struct))
             .append(", \"status_author\": ").append(esc(Session71TypedGraph.STATUS[a.status(n.id)])).append(", \"status_all_extensions\": ").append(esc(Session71TypedGraph.STATUS[x.status(n.id)]))
             .append(", \"status_no_extension\": ").append(esc(Session71TypedGraph.STATUS[z.status(n.id)])).append("}").append(i + 1 < g.nodes.size() ? ",\n" : "\n"); }
        b.append(" ]\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "TASK5171_PLUS_TYPED_GRAPH.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("wrote " + p + " nodes=" + g.nodes.size() + " edges=" + g.edges() + " violations=" + g.violations.size());
    }
}
