package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.util.*;
import java.util.concurrent.*;

/**
 * Session 86 (T5799-T5805, T5813-T5817; PR-PMT86, PR-GATE-21): premise-minimal entailment of the structural chain, the R86 ledger, the STRUCT86 matrix and the SST-86 certificate.
 * <p><b>PMT.</b> For P in the frozen pool U_PM86 (20 atoms), E(P) = {X.p.P7 : p in P} + D_native {X10, X22, X23b} + D_iso(P) ({D0_EQ_M, F_ALIGN, SPINZ4} iff ISO_CARRIER in P);
 * every other EXT atom is disabled. P entails the chain iff status(P7.STRUCT86.GATE) <= 1 in v21. All 2^20 subsets are evaluated directly (8 threads); minimal sets,
 * monotonicity, leave-one-out failing steps and the consistency model are reported. Nothing is adopted (AD-64 NOT YET); HC unchanged.
 */
public final class Session86StructGate {
    private Session86StructGate() {}
    static final String GATE = "P7.STRUCT86.GATE";
    public static final String[] POOL = {"A1", "CLIFFOLD", "D_FOLD", "EXT_SEDS3", "H_UNIQUE", "INT_FLUX_SELECT", "INT_T2FLUX", "ISO_CARRIER", "N_DIST", "SCALAR_U1_FLUX", "SEL_B", "X23a", "X_GAUGE", "X_TENSOR", "X_TENSOR_SECT", "NPU", "FSB", "MULT_F_3", "P_KN_DEG", "MAX_INSTABILITY"};
    static final String[] D_NATIVE = {"X10", "X22", "X23b"}, D_ISO = {"D0_EQ_M", "F_ALIGN", "SPINZ4"};
    static final String[] STEPS = {"S1", "S2", "S3", "S4", "S5", "S6_count", "S6_completeW", "S6_align", "S7", "S8", "S9", "S10", "S11"};
    static long sha48(String s) { try { byte[] h = java.security.MessageDigest.getInstance("SHA-256").digest(s.getBytes(java.nio.charset.StandardCharsets.UTF_8)); long o = 0; for (int i = 0; i < 6; i++) o = (o << 8) | (h[i] & 0xff); return o; } catch (Exception e) { throw new IllegalStateException(e); } }
    static String x(String b) { return "X." + b + ".P7"; }
    static Set<String> enabled(int mask) { Set<String> E = new HashSet<>(); for (int i = 0; i < POOL.length; i++) if ((mask & (1 << i)) != 0) E.add(x(POOL[i])); for (String d : D_NATIVE) E.add(x(d)); if ((mask & (1 << 7)) != 0) for (String d : D_ISO) E.add(x(d)); E.retainAll(Session86TypedGraph.spec().ext); return E; }
    static boolean ok(int mask) { Session71TypedGraph g = Session86TypedGraph.spec(); return g.eval(enabled(mask)).status(GATE) <= 1; }
    static String step(int mask) { Session71TypedGraph.Eval e = Session86TypedGraph.spec().eval(enabled(mask)); for (String s : STEPS) if (e.status("P7.STRUCT86." + s) > 1) return s; return e.status(GATE) > 1 ? "GATE" : "none"; }
    static String names(int mask) { List<String> o = new ArrayList<>(); for (int i = 0; i < POOL.length; i++) if ((mask & (1 << i)) != 0) o.add(POOL[i]); return String.join(",", o); }

    static final class Pmt { boolean[] ok; long entailing, monotoneViolations, millis; List<Integer> minimal = new ArrayList<>(); int minCard = -1; boolean fullPool; }
    private static Pmt PMT;
    static synchronized Pmt pmt() { if (PMT != null) return PMT; long t0 = System.currentTimeMillis(); Session86TypedGraph.spec(); int N = 1 << POOL.length; boolean[] ok = new boolean[N];
        int th = Math.max(1, Math.min(8, Runtime.getRuntime().availableProcessors())); ExecutorService ex = Executors.newFixedThreadPool(th); List<Future<?>> fs = new ArrayList<>(); int chunk = N / th;
        for (int t = 0; t < th; t++) { final int lo = t * chunk, hi = t == th - 1 ? N : (t + 1) * chunk; fs.add(ex.submit(() -> { for (int m = lo; m < hi; m++) ok[m] = ok(m); })); }
        try { for (Future<?> f : fs) f.get(); } catch (Exception e) { throw new IllegalStateException(e); } finally { ex.shutdown(); }
        Pmt P = new Pmt(); P.ok = ok; for (int m = 0; m < N; m++) { if (!ok[m]) continue; P.entailing++; boolean min = true; for (int i = 0; i < POOL.length; i++) if ((m & (1 << i)) != 0 && ok[m & ~(1 << i)]) { min = false; break; } if (min) P.minimal.add(m);
            for (int i = 0; i < POOL.length; i++) if ((m & (1 << i)) == 0 && !ok[m | (1 << i)]) P.monotoneViolations++; }
        for (int m : P.minimal) { int c = Integer.bitCount(m); if (P.minCard < 0 || c < P.minCard) P.minCard = c; } P.fullPool = ok[N - 1]; P.millis = System.currentTimeMillis() - t0; PMT = P; return P; }

    /**
     * T5799 ({@code CCDRFinitePath.pmt-entail-86}). Input [mode]. mode 0: [#subsets (2^20), #entailing, #monotonicity violations (0), full pool entails, empty set entails, #minimal sets, minimum cardinality, wall ms (informative), sha48 of the entailment bitmap];
     * mode 1: per pool atom [index, #entailing subsets containing it, atom in every minimal set, atom in some minimal set]; mode 2: base columns [status of GATE at E(empty), E(full pool), all extensions, author]. []
     */
    public static RationalMatrix pmtEntail86(Rational[] in) { return Session60P1Derivation.memo("pmtEntail86", in, () -> { if (in.length != 1) throw MathFailure.invalid("Supply [mode]"); int mode = Session63Derivation.intIn(in[0], 0, 2, "mode"); Pmt P = pmt(); List<Rational[]> out = new ArrayList<>();
        if (mode == 0) { StringBuilder b = new StringBuilder(); for (boolean v : P.ok) b.append(v ? '1' : '0'); out.add(Session71TypedGraph.row(P.ok.length, P.entailing, P.monotoneViolations, P.fullPool ? 1 : 0, P.ok[0] ? 1 : 0, P.minimal.size(), P.minCard, P.millis, sha48(b.toString()))); }
        else if (mode == 1) { for (int i = 0; i < POOL.length; i++) { long c = 0; for (int m = 0; m < P.ok.length; m++) if (P.ok[m] && (m & (1 << i)) != 0) c++; boolean every = !P.minimal.isEmpty(), some = false; for (int m : P.minimal) { if ((m & (1 << i)) != 0) some = true; else every = false; } out.add(Session71TypedGraph.row(i, c, every ? 1 : 0, some ? 1 : 0)); } }
        else { Session71TypedGraph g = Session86TypedGraph.spec(); out.add(Session71TypedGraph.row(g.eval(enabled(0)).status(GATE), g.eval(enabled((1 << POOL.length) - 1)).status(GATE), g.eval(g.enabled(1)).status(GATE), g.eval(g.enabled(0)).status(GATE))); }
        return Session60P1Derivation.rows(out); }); }

    /**
     * T5800 ({@code CCDRFinitePath.pmt-minimal-86}). Input [mode]. mode 0: per minimal set [index, cardinality, bitmask, sha48(names)]; mode 1: leave-one-out per (set, atom) [set, atom index, subset entails (0), first failing step index (0..12 = S1..S11 with S6 split, 13 = GATE)];
     * mode 2: consistency per minimal set [set, #configuration atoms, configuration model found (T_nat star index or -1), carrier model (1 if ISO_CARRIER realised by C^0(K; S+) else 0/NA -1), #field / principle atoms realised only as declared data]. []
     */
    public static RationalMatrix pmtMinimal86(Rational[] in) { return Session60P1Derivation.memo("pmtMinimal86", in, () -> { if (in.length != 1) throw MathFailure.invalid("Supply [mode]"); int mode = Session63Derivation.intIn(in[0], 0, 2, "mode"); Pmt P = pmt(); List<Rational[]> out = new ArrayList<>();
        for (int k = 0; k < P.minimal.size(); k++) { int m = P.minimal.get(k);
            if (mode == 0) out.add(Session71TypedGraph.row(k, Integer.bitCount(m), m, sha48(names(m))));
            else if (mode == 1) { for (int i = 0; i < POOL.length; i++) if ((m & (1 << i)) != 0) { int s = m & ~(1 << i); String st = step(s); int si = Arrays.asList(STEPS).indexOf(st); out.add(Session71TypedGraph.row(k, i, P.ok[s] ? 1 : 0, si < 0 ? 13 : si)); } }
            else { String[] cfg = {"A1", "N_DIST", "X23a", "NPU", "MAX_INSTABILITY"}; int nc = 0; for (String c : cfg) if ((m & (1 << Arrays.asList(POOL).indexOf(c))) != 0) nc++;
                long model = mathematics.jordan.Session86Export.consistencyStar(m, POOL); int iso = (m & (1 << 7)) != 0 ? 1 : -1; int declared = Integer.bitCount(m) - nc - (iso > 0 ? 1 : 0); out.add(Session71TypedGraph.row(k, nc, model, iso, declared)); } }
        return Session60P1Derivation.rows(out); }); }

    /** Flow gate for sm-flow-86: [#minimal P*, status of P7.STRUCT86.GATE at I86 + P* (column 8), at I86 (column 6)]. */
    public static long[] flowGate() { Pmt P = pmt(); return new long[]{P.minimal.size(), status(GATE, 8), status(GATE, 6)}; }

    // ------------------------------------------------------------------------------------------------ ledger R86
    static final String[] COLS = {"author", "all_extensions", "lambda_gen_minus", "plus_sel", "plus_fam", "plus_sel_fam", "I86", "I86_plus_R86", "I86_plus_Pstar"};
    static final String[] VERDICT = {"DERIVED_OVER[I86]", "NO_GO_SCOPED", "BLOCKED_WITH_EXACT_REASON", "DERIVED_OVER[I86|ISO_CARRIER]"};
    static final String[] SCOPE = {"", "U83", "Ufam", "U84-GAU", "U84-CAR", "U85-CX", "U86-BLD x FL86", "CM-ISO", "U86-BLD", "I86^{<=3}"};
    static final String[] NEW_SEL = {"X.NPU.P7", "X.MAX_INSTABILITY.P7", "X.FSB.P7"};
    static final class Ledger { TreeSet<String> all = new TreeSet<>(), sel = new TreeSet<>(), fam = new TreeSet<>(), gen = new TreeSet<>(), genMinus = new TreeSet<>(), derived = new TreeSet<>(), residue = new TreeSet<>();
        Map<String, Integer> verdict = new LinkedHashMap<>(), scope = new LinkedHashMap<>(); Map<String, String> reason = new LinkedHashMap<>(); Map<String, int[]> cols3 = new LinkedHashMap<>(); Session85StructGate.Ledger l85; }
    private static Ledger LEDGER;
    static synchronized Ledger ledger() { if (LEDGER != null) return LEDGER; Ledger L = new Ledger(); Session71TypedGraph g = Session86TypedGraph.spec(); L.l85 = Session85StructGate.ledger();
        L.all.addAll(L.l85.all); for (String s : NEW_SEL) if (g.ext.contains(s)) L.all.add(s); L.sel.addAll(L.l85.sel); for (String s : NEW_SEL) if (g.ext.contains(s)) L.sel.add(s); L.fam.addAll(L.l85.fam);
        for (String x : L.all) if (!L.sel.contains(x) && !L.fam.contains(x)) L.gen.add(x); L.genMinus.addAll(L.gen); L.genMinus.removeAll(Arrays.asList(Session85StructGate.STRONGER_SEL)); L.genMinus.removeAll(Arrays.asList(Session85StructGate.STRONGER_FAM));
        for (String x : L.gen) { String b = Session79Premises.base(x); int v = L.l85.verdict.get(x), sc = L.l85.scope.get(x); String r = L.l85.reason.get(x); int ev = 0, scc = 0, rel = 0;
            switch (b) {
                case "X_GAUGE": v = 1; sc = 6; ev = 1; scc = 1; r = "building-86 / fibre-lifts-86 / holonomy-bld-86: on 129 edges of U86-BLD the edge algebra (dim 28) admits no h-equivariant transport for TAUT, DUAL, L2, SPLINE; the SPLUS identity is canonical with trivial holonomy; no fibre passes S1-S5 with non-trivial holonomy"; break;
                case "SEL_B": v = 1; sc = 8; ev = 1; scc = 1; r = "selb-bld-86: N_e = L_x cap L_y has no h_xy-invariant complement in L_x on any of the 129 edges: the native data give a filtration, not a splitting"; break;
                case "ISO_CARRIER": v = 1; sc = 7; rel = 1; r = "errata F (S85 in S86): stable label NO_GO_SCOPED[CM-ISO]: isotypic and non-isotypic native carriers both exist (iso-carrier-85); no new evidence in Session 86 (relabel only)"; break;
                default: break; }
            L.verdict.put(x, v); L.scope.put(x, sc); L.reason.put(x, r); L.cols3.put(x, new int[]{ev, scc, rel}); if (v == 0 || v == 3) L.derived.add(x); }
        for (String x : L.gen) if (L.verdict.get(x) != 0 && L.verdict.get(x) != 3 && (L.l85.residue.contains(x) || L.l85.inAc.contains(x))) L.residue.add(x);
        LEDGER = L; return L; }
    static String verdictString(Ledger L, String x) { int v = L.verdict.get(x); return v == 1 ? "NO_GO_SCOPED[" + SCOPE[L.scope.get(x)] + "]" : VERDICT[v]; }
    static Set<String> col(int c) { Ledger L = ledger(); Session71TypedGraph g = Session86TypedGraph.spec(); Set<String> E = new HashSet<>();
        switch (c) { case 0: return g.enabled(0); case 1: return g.enabled(1); case 2: E.addAll(L.genMinus); break; case 3: E.addAll(L.genMinus); E.addAll(L.sel); break; case 4: E.addAll(L.genMinus); E.addAll(L.fam); break;
            case 5: E.addAll(L.genMinus); E.addAll(L.sel); E.addAll(L.fam); break; case 6: E.addAll(L.derived); break; case 7: E.addAll(L.derived); E.addAll(L.residue); E.addAll(L.sel); E.addAll(L.fam); break;
            default: { Pmt P = pmt(); if (P.minimal.isEmpty()) return new HashSet<>(); int best = P.minimal.get(0); for (int m : P.minimal) if (Integer.bitCount(m) < Integer.bitCount(best)) best = m; return enabled(best); } }
        E.retainAll(g.ext); return E; }
    public static int status(String id, int c) { return Session86TypedGraph.spec().eval(col(c)).status(id); }
    static String sid(String k, int s) { return k + ".STRUCT86." + (s == 12 ? "GATE" : s == 13 ? "S6_count" : s == 14 ? "S6_completeW" : s == 15 ? "S6_align" : "S" + s); }
    static final String[] EXTRA = {"P7.DSTRAT86", "P7.DSTRAT86_FULL", "P7.DSTRAT85", "P7.L4.selection_chain86", "P7.L4.npu_chain86", "P7.L4.maxinst_chain86", "P7.L4.fsb_chain86", "P7.L4.selection_chain84"};

    /** T5805 ({@code CCDRFinitePath.struct86-matrix}). Input [column 0..8]. Rows per active path: [path, status S1..S11, GATE, S6_count, S6_completeW, S6_align]; final row [99, status of EXTRA nodes]. */
    public static RationalMatrix struct86Matrix(Rational[] in) { return Session60P1Derivation.memo("struct86Matrix", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [column]"); int c = Session63Derivation.intIn(in[0], 0, COLS.length - 1, "column"); List<Rational[]> out = new ArrayList<>(); Session71TypedGraph.Eval ev = Session86TypedGraph.spec().eval(col(c));
        for (String k : Session86TypedGraph.ACTIVE) { long[] r = new long[16]; r[0] = Integer.parseInt(k.substring(1)); for (int s = 1; s <= 15; s++) r[s] = ev.status(sid(k, s)); out.add(Session71TypedGraph.row(r)); }
        long[] r = new long[16]; r[0] = 99; for (int i = 0; i < EXTRA.length; i++) r[i + 1] = ev.status(EXTRA[i]); out.add(Session71TypedGraph.row(r)); return Session60P1Derivation.rows(out); }); }

    /**
     * T5813 ({@code CCDRFinitePath.ledger-86}). Input [mode]. mode 0: [|Lambda_all|, |[SEL]|, |[FAM]|, |Lambda_gen|, |Lambda_gen^-|, #DERIVED_OVER[I86], #NO_GO_SCOPED, #BLOCKED, |R86 atoms|, |R85 atoms|, #new evidence, #scope changes, #relabels, #DERIVED_OVER[I86|ISO_CARRIER]];
     * mode 1: per Lambda_gen premise (sorted) [index, verdict, scope, S85 verdict, S85 scope, in R86, in R85, column evidence, column scope, column relabel].
     */
    public static RationalMatrix ledger86(Rational[] in) { return Session60P1Derivation.memo("ledger86", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [mode]"); int mode = Session63Derivation.intIn(in[0], 0, 1, "mode"); Ledger L = ledger(); List<Rational[]> out = new ArrayList<>();
        if (mode == 0) { long[] v = new long[4]; for (int x : L.verdict.values()) v[x]++; long e = 0, s = 0, r = 0; for (int[] c : L.cols3.values()) { e += c[0]; s += c[1]; r += c[2]; }
            out.add(Session71TypedGraph.row(L.all.size(), L.sel.size(), L.fam.size(), L.gen.size(), L.genMinus.size(), v[0], v[1], v[2], L.residue.size(), L.l85.residue.size(), e, s, r, v[3])); }
        else { int i = 0; for (String x : L.gen) { int[] c = L.cols3.get(x); out.add(Session71TypedGraph.row(i++, L.verdict.get(x), L.scope.get(x), L.l85.verdict.get(x), L.l85.scope.get(x), L.residue.contains(x) ? 1 : 0, L.l85.residue.contains(x) ? 1 : 0, c[0], c[1], c[2])); } }
        return Session60P1Derivation.rows(out); }); }

    static final String[] TERMINALS = {"SM_STRUCT_DERIVED_OVER[I86]", "SM_STRUCT_CONDITIONAL[P*]", "SM_STRUCT_OBSTRUCTED", "SM_STRUCT_INCOMPLETE_WITH_EXACT_BLOCKER"};
    /**
     * T5803-T5804 ({@code CCDRFinitePath.sst86-certificate-86}; PR-PMT86). Input [mode 0].
     * <pre>
     * 5803 terminal: [terminal code (0..3), empty set entails, #minimal P*, minimum |P*|, full pool entails, #Session 86 premises adopted (0), #N-gates passed (0 of 54), HC edits (0), 0]
     * 15803 gate status of P7.STRUCT86.GATE per column 0..8
     * 25803 [SEL] / [FAM] / gauge / SEL_B terminals: [sel-terminal code, fam-terminal code, gauge-terminal code, SEL_B code, 0 padding]; all rows have width 10
     * </pre>
     * Rule: DERIVED if the empty set entails; else CONDITIONAL[P*] if some P* entails; else OBSTRUCTED if a gate component is FALSIFIED / NO_GO for every subset; else INCOMPLETE.
     */
    public static RationalMatrix sst86Certificate(Rational[] in) { return Session60P1Derivation.memo("sst86Certificate", in, () -> {
        if (in.length != 1) throw MathFailure.invalid("Supply [mode 0]"); Session63Derivation.intIn(in[0], 0, 0, "mode"); Pmt P = pmt(); Session71TypedGraph g = Session86TypedGraph.spec(); List<Rational[]> out = new ArrayList<>();
        int adopted = 0; for (String x : g.ext) if (g.byId.get(x).session == 86 && !g.byId.get(x).adoption.equals("NONE")) adopted++;
        int code = P.ok[0] ? 0 : !P.minimal.isEmpty() ? 1 : 3; out.add(Session71TypedGraph.row(5803, code, P.ok[0] ? 1 : 0, P.minimal.size(), P.minCard, P.fullPool ? 1 : 0, adopted, 0, 0, 0));
        long[] st = new long[COLS.length + 1]; st[0] = 15803; for (int c = 0; c < COLS.length; c++) st[c + 1] = status(GATE, c); out.add(Session71TypedGraph.row(st));
        long[] t = mathematics.jordan.Session86Export.terminals(); out.add(Session71TypedGraph.row(25803, t[0], t[1], t[2], t[3], 0, 0, 0, 0, 0));
        return Session60P1Derivation.rows(out); }); }

    // ------------------------------------------------------------------------------------------------ JSON (typed graph v21)
    static String esc(String s) { return Session71TypedGraph.js(s); }
    static String ledgerJson() { Ledger L = ledger(); StringBuilder b = new StringBuilder("{\"lambda_all\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.all))).append(", \"sel\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.sel)))
            .append(", \"fam\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.fam))).append(", \"lambda_gen\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.gen))).append(", \"r86_atoms\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.residue)))
            .append(", \"r85_atoms\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.l85.residue))).append(", \"derived_over_i86\": ").append(Session71TypedGraph.jl(new ArrayList<>(L.derived))).append(", \"verdicts\": {");
        int i = 0; for (String x : L.gen) { int[] c = L.cols3.get(x); b.append(i++ > 0 ? ", " : "").append(esc(x)).append(": {\"verdict\": ").append(esc(verdictString(L, x))).append(", \"s85_verdict\": ").append(esc(Session85StructGate.verdictString(L.l85, x)))
            .append(", \"class\": ").append(esc(Session86Premises.classOf(x))).append(", \"in_r86\": ").append(L.residue.contains(x)).append(", \"new_evidence\": ").append(c[0] == 1).append(", \"scope_change\": ").append(c[1] == 1).append(", \"relabel_only\": ").append(c[2] == 1).append(", \"reason\": ").append(esc(L.reason.get(x))).append("}"); }
        return b.append("}}").toString(); }
    static String pmtJson() { Pmt P = pmt(); StringBuilder b = new StringBuilder("{\"pool\": ").append(Session71TypedGraph.jl(Arrays.asList(POOL))).append(", \"subsets\": ").append(P.ok.length).append(", \"entailing\": ").append(P.entailing)
            .append(", \"monotonicity_violations\": ").append(P.monotoneViolations).append(", \"empty_entails\": ").append(P.ok[0]).append(", \"full_pool_entails\": ").append(P.fullPool).append(", \"minimum_cardinality\": ").append(P.minCard).append(", \"minimal_sets\": [");
        for (int k = 0; k < P.minimal.size(); k++) { int m = P.minimal.get(k); b.append(k > 0 ? ", " : "").append("{\"atoms\": ").append(Session71TypedGraph.jl(Arrays.asList(names(m).split(",")))).append(", \"leave_one_out\": {");
            int j = 0; for (int i = 0; i < POOL.length; i++) if ((m & (1 << i)) != 0) b.append(j++ > 0 ? ", " : "").append(esc(POOL[i])).append(": ").append(esc(step(m & ~(1 << i)))); b.append("}}"); }
        return b.append("]}").toString(); }
    static String table(Session71TypedGraph g) { StringBuilder b = new StringBuilder("{");
        for (int pi = 0; pi < Session86TypedGraph.ACTIVE.length; pi++) { String k = Session86TypedGraph.ACTIVE[pi]; b.append(pi > 0 ? ", " : "").append("\"").append(k).append("\": {");
            for (int s = 1; s <= 15; s++) { String id = sid(k, s); b.append(s > 1 ? ", " : "").append("\"").append(id.substring(id.lastIndexOf('.') + 1)).append("\": {");
                for (int c = 0; c < COLS.length; c++) b.append(c > 0 ? ", " : "").append("\"").append(COLS[c]).append("\": ").append(esc(Session71TypedGraph.STATUS[status(id, c)])); b.append("}"); }
            b.append("}"); }
        b.append(", \"EXTRA\": {"); for (int d = 0; d < EXTRA.length; d++) { b.append(d > 0 ? ", " : "").append(esc(EXTRA[d])).append(": {"); for (int c = 0; c < COLS.length; c++) b.append(c > 0 ? ", " : "").append("\"").append(COLS[c]).append("\": ").append(esc(Session71TypedGraph.STATUS[status(EXTRA[d], c)])); b.append("}"); }
        return b.append("}}").toString(); }

    /** Writes the Session 86 typed graph JSON (v21). Usage: main(outFile). */
    public static void main(String[] args) throws Exception {
        Session71TypedGraph g = Session86TypedGraph.spec(); Session71TypedGraph.Eval a = g.eval(g.enabled(0)), x = g.eval(g.enabled(1)), z = g.eval(g.enabled(2));
        StringBuilder b = new StringBuilder("{\n \"session\": 86,\n \"version\": \"v21\",\n \"tasks\": \"T5681-T5850\",\n \"generator\": \"mathematics.topology.Session86StructGate (Java source of truth)\",\n");
        b.append(" \"n_nodes\": ").append(g.nodes.size()).append(",\n \"n_edges\": ").append(g.edges()).append(",\n \"n_ext\": ").append(g.ext.size()).append(",\n \"violations\": ").append(Session71TypedGraph.jl(g.violations)).append(",\n");
        b.append(" \"author_enabled\": ").append(Session71TypedGraph.jl(new ArrayList<>(new TreeSet<>(g.author())))).append(",\n \"premise_classes\": {");
        int i0 = 0; for (String e : new TreeSet<>(g.ext)) b.append(i0++ > 0 ? ", " : "").append(esc(e)).append(": {\"class\": ").append(esc(Session86Premises.classOf(e))).append(", \"features_G1_G6\": ").append(esc(Session86Premises.features(e)))
            .append(", \"session86_entry\": ").append(Session86Premises.isNew(e)).append(", \"primacy\": ").append(esc(Session86Premises.primacy(e))).append("}");
        b.append("},\n \"regression\": ").append(Arrays.toString(Session86TypedGraph.regression())).append(",\n \"ledger\": ").append(ledgerJson()).append(",\n \"pmt\": ").append(pmtJson()).append(",\n \"columns\": ").append(Session71TypedGraph.jl(Arrays.asList(COLS))).append(",\n \"struct_table\": ").append(table(g)).append(",\n \"nodes\": [\n");
        for (int i = 0; i < g.nodes.size(); i++) { Session71TypedGraph.Node n = g.nodes.get(i);
            b.append("  {\"id\": ").append(esc(n.id)).append(", \"session\": ").append(n.session).append(", \"path\": ").append(esc(n.path)).append(", \"kind\": ").append(esc(n.kind))
             .append(", \"own_claim\": ").append(esc(n.own)).append(", \"all_of\": ").append(Session71TypedGraph.jl(n.all)).append(", \"any_of\": [");
            for (int j = 0; j < n.any.size(); j++) { if (j > 0) b.append(", "); b.append(Session71TypedGraph.jl(n.any.get(j))); }
            b.append("], \"cont\": ").append(Session71TypedGraph.jl(n.creq)).append(", \"regime\": ").append(esc(n.regime)).append(", \"scope\": ").append(esc(n.scope)).append(", \"adoption\": ").append(esc(n.adoption)).append(", \"struct\": ").append(esc(n.struct))
             .append(", \"status_author\": ").append(esc(Session71TypedGraph.STATUS[a.status(n.id)])).append(", \"status_all_extensions\": ").append(esc(Session71TypedGraph.STATUS[x.status(n.id)]))
             .append(", \"status_no_extension\": ").append(esc(Session71TypedGraph.STATUS[z.status(n.id)])).append("}").append(i + 1 < g.nodes.size() ? ",\n" : "\n"); }
        b.append(" ]\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "TASK5681_PLUS_TYPED_GRAPH.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
        System.out.println("wrote " + p + " nodes=" + g.nodes.size() + " edges=" + g.edges() + " violations=" + g.violations.size());
    }
}
