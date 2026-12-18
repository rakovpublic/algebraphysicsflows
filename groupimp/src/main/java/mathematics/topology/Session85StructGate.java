package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.jordan.Session83Family;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 85 (T5641-T5660; PR-SST-85, PR-GATE-20): the residue ledger R85, the STRUCT85 matrix and the SST-85 certificate.
 * <p><b>Ledger.</b> Lambda_all(85) = Lambda_all(84) plus the premises of every antichain member of P7.STRUCT85.GATE (the carrier premise ISO_CARRIER). [SEL] and [FAM]
 * are those of Session 85 (P_KN_DEG R1 to A3, now also by the moment-map theorem momentMap85). Verdicts: DERIVED_OVER[I85], DERIVED_OVER[I85|ISO_CARRIER] (conditional on
 * the independent carrier premise: D0_EQ_M, F_ALIGN, SPINZ4), NO_GO_SCOPED[U] or BLOCKED_WITH_EXACT_REASON. R85 = [SEL] + [FAM] + the non-derived Lambda_gen atoms that occur in
 * some v20 antichain member or are named residues. Structural mode (AD-49); nothing adopted (AD-57 NOT YET); HC unchanged (AD-54).
 */
public final class Session85StructGate {
    private Session85StructGate() {}
    static final String GATE = "P7.STRUCT85.GATE";
    static final String[] COLS = {"author", "all_extensions", "lambda_gen_minus", "plus_sel", "plus_fam", "plus_sel_fam", "I85", "I85_plus_R85"};
    static final String[] STRONGER_SEL = Session83StructGate.STRONGER_SEL, STRONGER_FAM = Session83StructGate.STRONGER_FAM;
    static final String[] VERDICT = {"DERIVED_OVER[I85]", "NO_GO_SCOPED", "BLOCKED_WITH_EXACT_REASON", "DERIVED_OVER[I85|ISO_CARRIER]"};
    static final String[] SCOPE = {"", "U83", "Ufam", "U84-GAU", "U84-CAR", "U85-CX"};
    static final String[] NAMED = {"SEL_B", "X_TENSOR", "D0_EQ_M", "F_ALIGN", "X_GAUGE", "X22", "X23b", "X_TENSOR_SECT", "ISO_CARRIER"};

    static final class Ledger { TreeSet<String> all = new TreeSet<>(), sel = new TreeSet<>(), fam = new TreeSet<>(), gen = new TreeSet<>(), genMinus = new TreeSet<>(), derived = new TreeSet<>(), residue = new TreeSet<>(), inAc = new TreeSet<>(), core = new TreeSet<>();
        List<TreeSet<String>> minPk = new ArrayList<>(); int minSize; Map<Integer, Integer> hist = new TreeMap<>();
        Map<String, Integer> verdict = new LinkedHashMap<>(), scope = new LinkedHashMap<>(); Map<String, String> reason = new LinkedHashMap<>(); Session84StructGate.Ledger l84; Session83StructGate.Ledger l83; boolean pknR1; long[] pkn; }
    private static Ledger LEDGER;
    static synchronized Ledger ledger() { if (LEDGER != null) return LEDGER; Ledger L = new Ledger(); Session71TypedGraph g = Session85TypedGraph.spec(); Session79TypedGraph.Antichains A = Session85TypedGraph.antichains();
        L.l84 = Session84StructGate.ledger(); L.l83 = L.l84.l83; L.all.addAll(L.l84.all); for (TreeSet<String> m : A.of(GATE)) { L.all.addAll(m); L.inAc.addAll(m); } if (g.ext.contains("X.P_KN_DEG.P7")) L.all.add("X.P_KN_DEG.P7");
        L.sel.addAll(L.l84.sel); L.fam.addAll(L.l84.fam);
        L.pkn = L.l84.pkn; L.pknR1 = L.l84.pknR1; if (g.ext.contains("X.ISO_CARRIER.P7")) L.all.add("X.ISO_CARRIER.P7");
        for (String x : L.all) if (!L.sel.contains(x) && !L.fam.contains(x)) L.gen.add(x);
        L.genMinus.addAll(L.gen); L.genMinus.removeAll(Arrays.asList(STRONGER_SEL)); L.genMinus.removeAll(Arrays.asList(STRONGER_FAM));
        for (String x : L.gen) { String b = Session79Premises.base(x); int v = 2, sc = 0; String r;
            switch (b) {
                case "F_ALIGN": v = 3; r = "conditional on ISO_CARRIER (iso-carrier-85: INDEPENDENT[U85-CX]); native algebraic carrier C^0(K; S+) = S+ (x) C^V (clifford-carrier-84) and End_so10(S+) = C (commutant-84): Schur-Weyl gives one multiplicity space for every component (align flag 1)"; break;
                case "D0_EQ_M": v = 3; r = "conditional on ISO_CARRIER: on the isotypic native carrier every multiplicity copy is one S+: d0 = m on 84/84 (clifford-carrier-84); the S83 Ufam countermodels use carriers that are not native"; break;
                case "SPINZ4": v = 3; r = "conditional on ISO_CARRIER: nu16 = 15 (m - mbar) + d0_total with D0_EQ_M derived and mbar = 0 (the native carrier is S+ only: omega = +1, clifford-carrier-84)"; break;
                case "X10": v = 0; r = "convention: native symmetry transitive on the frame choices, endpoint outputs representative-independent (S78 T4336, T4509/T4521)"; break;
                case "X22": v = 0; r = "entailed by the A1 clause dim(L_p cap L_y) = 3: Pluecker theorem (plucker-84 5356) gives y = s p + Psi(u) with u decomposable (rank one) on 360/360 labels"; break;
                case "X23b": v = 0; r = "entailed by the A1 clause: a non-pure D5 spinor has dim L_y = 1 (L_y = span Q(y); plucker-84 25356, 12/12), so dim(L_p cap L_y) = 3 forces purity (cone admissibility)"; break;
                case "A1": case "X23a": v = 1; sc = 1; r = "U83 countermodels: N_DIST holds and A1 fails, and T_nat models where both hold (independence83): not derivable over I84 at scope U83"; break;
                case "N_DIST": v = 1; sc = 1; r = "U83 countermodels: A1 holds and N_DIST fails (repeated label): not derivable over I84 at scope U83"; break;
                case "X_GAUGE": v = 1; sc = 5; r = "U85-CX (holonomy-cx-85, bundle-85): the two native chart transports differ by non-trivial stabiliser elements D_e on edges in both charts, so no chart-independent connection exists in I85; single-chart holonomy is trivial and mixed assignments are not native"; break;
                case "X_TENSOR": r = "algebraic content derived (native carrier S+ (x) C^V); the remaining S_L Lorentz-spinor factor is outside the algebraic scope (AD-49: Lorentz BLOCKED)"; break;
                case "X_TENSOR_SECT": r = "sector-wise split subsumed by the aligned native carrier; the S_L Lorentz factor is BLOCKED (AD-49)"; break;
                case "SEL_B": r = "selb-derived-85: the derived deformation complex is computed on U85-CX (Def, trivial gl5 + translations, H1) but I85 defines no N_e field, so no SEL_B selector is output; Lorentz-scalar property BLOCKED (AD-49)"; break;
                case "ISO_CARRIER": v = 1; sc = 5; r = "INDEPENDENT[U85-CX]: isotypic native carriers C^0(K; S+) on the ten complexes and the non-isotypic native carrier S+ + S- (iso-carrier-85)"; break;
                case "D_FOLD": case "H_UNIQUE": r = "AD-47 NOT YET: not in the predating texts (dictionary-search-83, functional-search-84); stronger than [SEL]"; break;
                case "CLIFFOLD": r = "its dictionary clause fold = A0 normal is the D_FOLD content (AD-47 NOT YET)"; break;
                case "EXT_SEDS3": case "INT_FLUX_SELECT": case "INT_T2FLUX": case "SCALAR_U1_FLUX": r = "AD-50 investigate-only exceptional / external route; flux and external degree data are not I84 objects"; break;
                default: r = "no native proof and no certified universe in Session 85"; }
            L.verdict.put(x, v); L.scope.put(x, sc); L.reason.put(x, r); if (v == 0 || v == 3) L.derived.add(x); }
        for (String x : L.gen) if (L.verdict.get(x) != 0 && L.verdict.get(x) != 3 && (L.inAc.contains(x) || Arrays.asList(NAMED).contains(Session79Premises.base(x)))) L.residue.add(x);
        // residual (non-derived Lambda_gen) atoms of each package: the core (needed by every package) and the minimal residual packages
        TreeSet<String> inter = null; L.minSize = Integer.MAX_VALUE; List<TreeSet<String>> res = new ArrayList<>();
        for (TreeSet<String> m : A.of(GATE)) { TreeSet<String> r = new TreeSet<>(); for (String x : m) if (L.gen.contains(x) && !L.derived.contains(x)) r.add(x); res.add(r); L.hist.merge(r.size(), 1, Integer::sum); L.minSize = Math.min(L.minSize, r.size()); if (inter == null) inter = new TreeSet<>(r); else inter.retainAll(r); }
        if (inter != null) L.core.addAll(inter); for (TreeSet<String> r : res) if (r.size() == L.minSize && !L.minPk.contains(r)) L.minPk.add(r);
        LEDGER = L; return L; }
    static String verdictString(Ledger L, String x) { int v = L.verdict.get(x); return v == 1 ? "NO_GO_SCOPED[" + SCOPE[L.scope.get(x)] + "]" : VERDICT[v]; }

    static Set<String> col(int c) { Ledger L = ledger(); Session71TypedGraph g = Session85TypedGraph.spec(); Set<String> E = new HashSet<>();
        switch (c) { case 0: return g.enabled(0); case 1: return g.enabled(1); case 2: E.addAll(L.genMinus); break; case 3: E.addAll(L.genMinus); E.addAll(L.sel); break; case 4: E.addAll(L.genMinus); E.addAll(L.fam); break;
            case 5: E.addAll(L.genMinus); E.addAll(L.sel); E.addAll(L.fam); break; case 6: E.addAll(L.derived); break; default: E.addAll(L.derived); E.addAll(L.residue); E.addAll(L.sel); E.addAll(L.fam); }
        E.retainAll(g.ext); return E; }
    public static int status(String id, int c) { return Session85TypedGraph.spec().eval(col(c)).status(id); }
    static Rational[] pad(int w, long... v) { long[] o = new long[w]; System.arraycopy(v, 0, o, 0, v.length); return Session71TypedGraph.row(o); }
    static String sid(String k, int s) { return k + ".STRUCT85." + (s == 12 ? "GATE" : s == 13 ? "S6_count" : s == 14 ? "S6_completeW" : s == 15 ? "S6_align" : "S" + s); }
    static final String[] EXTRA = {"P7.DSTRAT85", "P7.DSTRAT85_FULL", "P7.DSTRAT84", "P7.L4.selection_chain84", "P7.L4.git_route84", "P7.L5.s6_completew85", "P7.L5.s6_align85", "P7.L5.families85"};

    /**
     * T5641 ({@code CCDRFinitePath.struct-matrix-85}). Input [column 0..7] (author, all extensions, Lambda_gen^-, +[SEL], +[FAM], +[SEL]+[FAM], I84 (derived atoms only), I84 + R84).
     * Rows per active path: [path, status S1..S11, GATE, S6_count, S6_completeW, S6_align]; final row [99, status of P7.DSTRAT84, P7.DSTRAT84_FULL, P7.DSTRAT83, P7.L4.selection_chain84,
     * P7.L4.git_route84, P7.L5.s6_completew84, P7.L5.s6_align84, P7.L5.families84] - each cell is its own node.
     */
    public static RationalMatrix struct85Matrix(Rational[] in) { return Session60P1Derivation.memo("struct85Matrix", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [column]"); int c = Session63Derivation.intIn(in[0], 0, COLS.length - 1, "column"); List<Rational[]> out = new ArrayList<>(); Session71TypedGraph.Eval ev = Session85TypedGraph.spec().eval(col(c));
        for (String k : Session85TypedGraph.ACTIVE) { long[] r = new long[16]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 15; s++) r[s] = ev.status(sid(k, s)); out.add(Session71TypedGraph.row(r)); }
        long[] r = new long[16]; r[0] = 99; for (int i = 0; i < EXTRA.length; i++) r[i + 1] = ev.status(EXTRA[i]); out.add(Session71TypedGraph.row(r));
        return Session60P1Derivation.rows(out); }); }

    /**
     * T5643 ({@code CCDRFinitePath.ledger-85}). Input [mode].
     * <pre>
     * mode 0: [|Lambda_all|, |[SEL]|, |[FAM]|, |Lambda_gen|, |Lambda_gen^-|, #DERIVED_OVER[I84], #NO_GO_SCOPED, #BLOCKED_WITH_EXACT_REASON, |R84 atoms|, #v19 antichain members, #v18 antichain members, flag(P_KN_DEG R1 to A3)]
     * mode 1: per Lambda_all premise (sorted): [index, partition (0 SEL, 1 FAM, 2 Lambda_gen), class index, verdict (-1 for class members, else 0..2), scope (0 none, 1 U83, 2 Ufam, 3 U84-GAU, 4 U84-CAR), in Lambda_gen^-,
     *          occurs in a v19 antichain member, in R84, S83 verdict (-1 if not an S83 Lambda_gen member; 0 DERIVED_FROM_HC, 1 INDEP[U83], 2 INDEP[Ufam], 3 ELIMINABLE, 4 BLOCKED)]
     * mode 2: P_KN_DEG R1 certificate: [#T_nat models, #computed, #models with (DEG maximal iff decomposable line)]
     * </pre>
     */
    public static RationalMatrix ledger85(Rational[] in) { return Session60P1Derivation.memo("ledger85", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [mode]"); int mode = Session63Derivation.intIn(in[0], 0, 2, "mode"); Ledger L = ledger(); List<Rational[]> out = new ArrayList<>();
        if (mode == 0) { long[] v = new long[4]; for (int x : L.verdict.values()) v[x]++;
            out.add(Session71TypedGraph.row(L.all.size(), L.sel.size(), L.fam.size(), L.gen.size(), L.genMinus.size(), v[0], v[1], v[2], L.residue.size(), Session85TypedGraph.antichains().of(GATE).size(), Session84TypedGraph.antichains().of("P7.STRUCT84.GATE").size(), L.pknR1 ? 1 : 0, v[3])); }
        else if (mode == 1) { int i = 0; for (String x : L.all) { int part = L.sel.contains(x) ? 0 : L.fam.contains(x) ? 1 : 2;
                out.add(Session71TypedGraph.row(i++, part, Session79Premises.classIndex(Session85Premises.classOf(x)), part == 2 ? L.verdict.get(x) : -1, part == 2 ? L.scope.get(x) : 0, L.genMinus.contains(x) ? 1 : 0, L.inAc.contains(x) ? 1 : 0, L.residue.contains(x) ? 1 : 0, L.l84.verdict.getOrDefault(x, -1))); } }
        else out.add(Session71TypedGraph.row(L.pkn));
        return Session60P1Derivation.rows(out); }); }

    /**
     * T5644-T5650 ({@code CCDRFinitePath.sst85-certificate-85}; PR-SST-85). Input [mode 0].
     * <pre>
     * 5477 statement (two-level count): [#residue classes, #R84 atoms, |[SEL]|, |[FAM]|, #R84 atoms NO_GO_SCOPED, #R84 atoms BLOCKED, S83 classes (2), S83 BLOCKED (12), #Lambda_gen BLOCKED in S84, #S83 non-derived atoms now DERIVED_OVER[I84]]
     * 25477 package level: [minimum #residual atoms (non-derived Lambda_gen) over the v19 antichain members, #distinct minimal residual sets, |core| (atoms in every package), core contains SEL_B, X_GAUGE, X_TENSOR, #members attaining the minimum]
     * 15478 per v19 antichain member: [index, size, [SEL] entailment (1 class member, 2 D_FOLD + H_UNIQUE, 0 none), [FAM] entailment (1 MULT_F_3, 2 stronger family premise, 0 none), #R84 atoms]
     * 5478 necessity / independence: [#members, #entailing [SEL], #entailing [FAM], [SEL] independent on U83, [FAM] independent on Ufam, flag(both entailment-necessary relative to Lambda_gen^-)]
     * 5480 gate status per column 0..7
     * 5495 terminal: [code (1 SST-84 stated with a reduced residue list, 0 stated without reduction), SM status code (0 NOT_DERIVED), #N-gates passed (0 of 54), #Session 85 premises adopted (0), flag(every Lambda_gen atom has exactly one verdict)]
     * </pre>
     */
    public static RationalMatrix sst85Certificate(Rational[] in) { return Session60P1Derivation.memo("sst85Certificate", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [mode 0]"); Session63Derivation.intIn(in[0], 0, 0, "mode"); Ledger L = ledger(); List<Rational[]> out = new ArrayList<>(); Session71TypedGraph g = Session85TypedGraph.spec();
        long ng = 0, bl = 0, blGen = 0, red = 0; for (String x : L.residue) { if (L.verdict.get(x) == 1) ng++; else bl++; } for (String x : L.gen) if (L.verdict.get(x) == 2) blGen++;
        for (String x : L.gen) { Integer v84 = L.l84.verdict.get(x); if (v84 != null && v84 != 0 && L.verdict.get(x) == 0) red++; }
        out.add(pad(11, 5477, 2, L.residue.size(), L.sel.size(), L.fam.size(), ng, bl, 2, 12, blGen, red));
        boolean[] cf = new boolean[3]; String[] cn = {"X.SEL_B.P7", "X.X_GAUGE.P7", "X.X_TENSOR.P7"}; for (int i = 0; i < 3; i++) cf[i] = L.core.contains(cn[i]);
        out.add(pad(11, 25477, L.minSize, L.minPk.size(), L.core.size(), cf[0] ? 1 : 0, cf[1] ? 1 : 0, cf[2] ? 1 : 0, L.hist.getOrDefault(L.minSize, 0)));
        List<TreeSet<String>> M = Session85TypedGraph.antichains().of(GATE); int es = 0, ef = 0, idx = 0;
        for (TreeSet<String> m : M) { int s = 0, f = 0, ra = 0; for (String x : m) { if (L.sel.contains(x)) s = 1; if (L.fam.contains(x)) f = 1; if (L.residue.contains(x)) ra++; }
            if (s == 0 && m.containsAll(Arrays.asList(STRONGER_SEL))) s = 2; if (f == 0) for (String x : STRONGER_FAM) if (m.contains(x)) f = 2; if (s > 0) es++; if (f > 0) ef++;
            out.add(pad(11, 15478, idx++, m.size(), s, f, ra)); }
        boolean selInd = L.l83.indep[4] > 0 && L.l83.indep[5] > 0; boolean famInd = Session83Family.gfamGrammar83(new RationalVector(Rational.ZERO)).get(0, 9).signum() > 0;
        int sf = status(GATE, 5), none = status(GATE, 2), so = status(GATE, 3), fo = status(GATE, 4); boolean nec = sf <= 1 && none > 1 && so > 1 && fo > 1;
        out.add(pad(11, 5478, M.size(), es, ef, selInd ? 1 : 0, famInd ? 1 : 0, nec ? 1 : 0));
        long[] st = new long[COLS.length + 1]; st[0] = 5480; for (int c = 0; c < COLS.length; c++) st[c + 1] = status(GATE, c); out.add(pad(11, st));
        int adopted = 0; for (String x : g.ext) if (g.byId.get(x).session == 85 && !g.byId.get(x).adoption.equals("NONE")) adopted++;
        out.add(pad(11, 5495, red > 0 ? 1 : 0, 0, 0, adopted, L.verdict.size() == L.gen.size() ? 1 : 0));
        return Session60P1Derivation.rows(out); }); }

    // ------------------------------------------------------------------------------------------------ JSON
    static String esc(String s) { return Session71TypedGraph.js(s); }
    static String ledgerJson() { Ledger L = ledger(); StringBuilder b = new StringBuilder("{\"lambda_all\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.all))).append(", \"sel\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.sel)))
            .append(", \"fam\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.fam))).append(", \"lambda_gen\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.gen))).append(", \"lambda_gen_minus\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.genMinus)))
            .append(", \"r85_atoms\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.residue))).append(", \"r85_core_every_package\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.core))).append(", \"r85_minimal_residual_sets\": [");
        for (int k = 0; k < L.minPk.size(); k++) b.append(k > 0 ? ", " : "").append(Session71TypedGraph.jl(new ArrayList<>(L.minPk.get(k)))); b.append("], \"residual_size_histogram\": ").append(esc(L.hist.toString()))
            .append(", \"derived_over_i85\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.derived))).append(", \"verdicts\": {");
        int i = 0; for (String x : L.gen) b.append(i++ > 0 ? ", " : "").append(esc(x)).append(": {\"verdict\": ").append(esc(verdictString(L, x))).append(", \"s84_verdict\": ").append(esc(L.l84.verdict.containsKey(x) ? Session84StructGate.verdictString(L.l84, x) : "NEW_OR_CLASS"))
            .append(", \"class\": ").append(esc(Session85Premises.classOf(x))).append(", \"in_r85\": ").append(L.residue.contains(x)).append(", \"reason\": ").append(esc(L.reason.get(x))).append("}");
        return b.append("}}").toString(); }
    static String table(Session71TypedGraph g) { Session79TypedGraph.Antichains A = Session85TypedGraph.antichains(); StringBuilder b = new StringBuilder("{");
        for (int pi = 0; pi < Session85TypedGraph.ACTIVE.length; pi++) { String k = Session85TypedGraph.ACTIVE[pi]; b.append(pi > 0 ? ", " : "").append("\"").append(k).append("\": {");
            for (int s = 1; s <= 15; s++) { String id = sid(k, s); b.append(s > 1 ? ", " : "").append("\"").append(id.substring(id.lastIndexOf('.') + 1)).append("\": {");
                for (int c = 0; c < COLS.length; c++) b.append(c > 0 ? ", " : "").append("\"").append(COLS[c]).append("\": ").append(esc(Session71TypedGraph.STATUS[status(id, c)]));
                if (k.equals("P7") && s == 12) { b.append(", \"antichain\": ["); List<TreeSet<String>> ac = A.of(id); for (int i = 0; i < ac.size(); i++) b.append(i > 0 ? ", " : "").append(Session71TypedGraph.jl(new ArrayList<>(ac.get(i)))); b.append("]"); }
                b.append("}"); }
            b.append("}"); }
        b.append(", \"DSTRAT\": {"); String[] ds = {"P7.DSTRAT85", "P7.DSTRAT85_FULL", "P7.DSTRAT84"}; for (int d = 0; d < ds.length; d++) { b.append(d > 0 ? ", " : "").append(esc(ds[d])).append(": {"); for (int c = 0; c < COLS.length; c++) b.append(c > 0 ? ", " : "").append("\"").append(COLS[c]).append("\": ").append(esc(Session71TypedGraph.STATUS[status(ds[d], c)])); b.append("}"); }
        return b.append("}}").toString(); }

    /** Writes the Session 85 typed graph JSON (v20). Usage: main(outFile). */
    public static void main(String[] args) throws Exception {
        Session71TypedGraph g = Session85TypedGraph.spec(); Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1)), z = g.eval(g.enabled(2));
        StringBuilder b = new StringBuilder("{\n \"session\": 85,\n \"version\": \"v20\",\n \"tasks\": \"T5511-T5680\",\n \"generator\": \"mathematics.topology.Session85StructGate (Java source of truth)\",\n");
        b.append(" \"n_nodes\": ").append(g.nodes.size()).append(",\n \"n_edges\": ").append(g.edges()).append(",\n \"n_ext\": ").append(g.ext.size()).append(",\n \"violations\": ").append(Session71TypedGraph.jl(g.violations)).append(",\n");
        b.append(" \"author_enabled\": ").append(Session71TypedGraph.jl(new ArrayList<>(new TreeSet<>(g.author())))).append(",\n \"premise_classes\": {");
        int i0 = 0; for (String e : new TreeSet<>(g.ext)) b.append(i0++ > 0 ? ", " : "").append(esc(e)).append(": {\"class\": ").append(esc(Session85Premises.classOf(e))).append(", \"features_G1_G6\": ").append(esc(Session85Premises.features(e)))
            .append(", \"session85_entry\": ").append(Session85Premises.isNew(e)).append(", \"primacy\": ").append(esc(Session85Premises.primacy(e))).append("}");
        b.append("},\n \"regression\": ").append(Arrays.toString(Session85TypedGraph.regression())).append(",\n \"ledger\": ").append(ledgerJson()).append(",\n \"columns\": ").append(Session71TypedGraph.jl(Arrays.asList(COLS))).append(",\n \"struct_table\": ").append(table(g)).append(",\n \"nodes\": [\n");
        for (int i = 0; i < g.nodes.size(); i++) { Session71TypedGraph.Node n = g.nodes.get(i);
            b.append("  {\"id\": ").append(esc(n.id)).append(", \"session\": ").append(n.session).append(", \"path\": ").append(esc(n.path)).append(", \"kind\": ").append(esc(n.kind))
             .append(", \"own_claim\": ").append(esc(n.own)).append(", \"all_of\": ").append(Session71TypedGraph.jl(n.all)).append(", \"any_of\": [");
            for (int j = 0; j < n.any.size(); j++) { if (j > 0) b.append(", "); b.append(Session71TypedGraph.jl(n.any.get(j))); }
            b.append("], \"scope\": ").append(esc(n.scope)).append(", \"adoption\": ").append(esc(n.adoption)).append(", \"struct\": ").append(esc(n.struct))
             .append(", \"status_author\": ").append(esc(Session71TypedGraph.STATUS[a.status(n.id)])).append(", \"status_all_extensions\": ").append(esc(Session71TypedGraph.STATUS[x.status(n.id)]))
             .append(", \"status_no_extension\": ").append(esc(Session71TypedGraph.STATUS[z.status(n.id)])).append("}").append(i + 1 < g.nodes.size() ? ",\n" : "\n"); }
        b.append(" ]\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "TASK5511_PLUS_TYPED_GRAPH.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("wrote " + p + " nodes=" + g.nodes.size() + " edges=" + g.edges() + " violations=" + g.violations.size());
    }
}
