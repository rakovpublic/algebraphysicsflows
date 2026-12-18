package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/**
 * Session 89 evidence exporter (Java source of truth). Phase "flow": LOCAL hashes, the P*-driven flow runs (statuses, per-output hashes), semantics constants, formal/session89
 * Lean sources and the rows of every registered Session 89 operation that does not read the comparator target. Phase "comparator" (after the LOCAL and flow hashes are on
 * disk): re-checks the frozen hashes, then runs comparator v2.1 and the operations downstream of it (truth table, SST-89, gate v24, STRUCT89, diagram, export digest).
 */
public final class Session89Export {
    private Session89Export() {}
    interface Op { RationalMatrix run(long[] a); }
    static RationalVector vec(long[] a) { Rational[] r = new Rational[a.length]; for (int i = 0; i < a.length; i++) r[i] = Rational.of(a[i]); return new RationalVector(r); }
    static Op op(java.util.function.Function<RationalVector, RationalMatrix> f) { return a -> f.apply(vec(a)); }
    static final long[][] NONE = {{}};
    /** Flow-phase operations (no comparator target read). */
    public static Object[][] flowOps() { return new Object[][]{
        {"b89-base", op(Session89Local::b89Base), NONE}, {"levi-centre-89", op(Session89Local::leviCentre89), new long[][]{{}, {0}}}, {"central-cut-89", op(Session89Local::centralCut89), NONE},
        {"edge-orient-89", op(Session89Local::edgeOrient89), NONE}, {"edge-reverse-89", op(Session89Local::edgeReverse89), NONE}, {"local-sm-89", op(Session89Local::localSm89), new long[][]{{0}, {1}}},
        {"fold-transport-89", op(Session89Local::foldTransport89), NONE}, {"spin-lift-89", op(Session89Local::spinLift89), NONE}, {"holonomy-89", op(Session89Local::holonomy89), NONE}, {"two-fold-edge-89", op(Session89Local::twoFoldEdge89), NONE},
        {"transition-state-89", op(Session89Cascade::transitionState89), new long[][]{{}, {3, 2, 3, 4}}}, {"t1-selector-89", op(Session89Cascade::t1Selector89), NONE}, {"t2-update-89", op(Session89Cascade::t2Update89), NONE},
        {"t3-retrigger-89", op(Session89Cascade::t3Retrigger89), NONE}, {"t4-history-89", op(Session89Cascade::t4History89), NONE}, {"d-fold-89", op(Session89Cascade::dFold89), NONE},
        {"cascade-coherence-89", op(Session89Cascade::cascadeCoherence89), NONE}, {"cascade-regress-89", op(Session89Cascade::cascadeRegress89), NONE}, {"cascade-terminal-89", op(Session89Cascade::cascadeTerminal89), NONE},
        {"m89-semantics", op(Session89Selection::m89Semantics), NONE}, {"l2-kernel-89", op(Session89Selection::l2Kernel89), new long[][]{{0}, {1}, {2}}}, {"l3-model-89", op(Session89Selection::l3Model89), new long[][]{{0, 0}, {1, 0}, {0, 1}, {1, 1}}},
        {"sm-flow-89", op(Session89Selection::smFlow89), NONE}, {"ablation-89", op(Session89Selection::ablation89), NONE}, {"orientation-cover-89", op(Session89Selection::orientationCover89), NONE},
        {"gauge-terminal-89", op(Session89Fields::gaugeTerminal89), NONE}, {"selb-terminal-89", op(Session89Fields::selbTerminal89), NONE}, {"higgs-terminal-89", op(Session89Fields::higgsTerminal89), NONE},
        {"graded-transport-89", op(Session89Fields::gradedTransport89), NONE}, {"fam-cext-89", op(Session89Fields::famCext89), NONE}, {"fam-label-89", op(Session89Fields::famLabel89), NONE},
        {"fam-history-89", op(Session89Fields::famHistory89), NONE}, {"fam-terminal-89", op(Session89Fields::famTerminal89), NONE}, {"ledger-89", op(Session89Terminal::ledger89), NONE}}; }
    /** Comparator-phase operations. */
    public static Object[][] comparatorOps() { return new Object[][]{
        {"comparator-v21", op(Session89Terminal::comparatorV21), NONE}, {"terminal-rule-89", op(Session89Terminal::terminalRule89), NONE}, {"sst89-certificate", op(Session89Terminal::sst89Certificate), NONE},
        {"gate-v24", op(Session89Terminal::gateV24), NONE}, {"struct89-matrix", op(Session89Terminal::struct89Matrix), NONE}, {"cascade-diagram-89", op(Session89Terminal::cascadeDiagram89), NONE},
        {"formal-export-89", op(Session89Terminal::formalExport89), NONE}, {"export-session89", op(Session89Terminal::exportSession89), NONE}}; }
    public static Object[][] ops() { List<Object[]> o = new ArrayList<>(Arrays.asList(flowOps())); o.addAll(Arrays.asList(comparatorOps())); return o.toArray(new Object[0][]); }
    static String q(String s) { return Session88Export.q(s); }
    static String arr(List<String> l) { return Session88Export.arr(l); }
    static void write(Path p, String s) throws Exception { Session88Export.write(p, s); }
    static String matHash(RationalMatrix m) { StringBuilder b = new StringBuilder(); for (int r = 0; r < m.rows(); r++) { for (int c = 0; c < m.columns(); c++) b.append(m.get(r, c)).append(','); b.append(';'); } return Session88Flow.sha256(b.toString()); }
    /** LOCAL hashes: local-sm-89 rows of both orientations and central-cut-89 rows. */
    static String[] localHashes() { return new String[]{matHash(Session89Local.localSm89(vec(new long[]{0}))), matHash(Session89Local.localSm89(vec(new long[]{1}))), matHash(Session89Local.centralCut89(vec(new long[0])))}; }
    static String ops(Object[][] ops) { StringBuilder b = new StringBuilder(); for (int k = 0; k < ops.length; k++) b.append(Session86Export.json((String) ops[k][0], ((Op) ops[k][1])::run, (long[][]) ops[k][2])).append(k + 1 < ops.length ? ",\n" : "\n"); return b.toString(); }

    public static void main(String[] args) throws Exception { Path root = Paths.get(args.length > 0 ? args[0] : "."), dir = root.resolve("docs/audit/evidence/session89"); String phase = args.length > 1 ? args[1] : "flow"; long t0 = System.currentTimeMillis();
        if (phase.equals("flow")) {
            String[] lh = localHashes(); write(dir.resolve("TASK6191_PLUS_LOCAL_HASHES.json"), "{\n \"session\": 89,\n \"phase\": \"LOCAL hashes (before comparator)\",\n \"local_sm_89_orientation_0\": " + q(lh[0]) + ",\n \"local_sm_89_orientation_1\": " + q(lh[1]) + ",\n \"central_cut_89\": " + q(lh[2]) + "\n}\n");
            List<Session89Selection.Run> R = Session89Selection.primary(); StringBuilder f = new StringBuilder("{\n \"session\": 89,\n \"phase\": \"P*-driven flow over role objects (written before the comparator runs)\",\n \"outputs\": ").append(arr(Arrays.asList(Session89Selection.OUTPUTS))).append(",\n \"runs\": [\n");
            for (int i = 0; i < R.size(); i++) { Session89Selection.Run r = R.get(i); f.append("  {\"variant\": ").append(q(r.variant == 0 ? "A" : "B")).append(", \"pstar\": ").append(arr(Arrays.asList(r.pstar.split(",")))).append(", \"route\": ").append(q(r.route)).append(", \"edges\": ").append(r.nEdges)
                .append(", \"representative_independent\": ").append(r.repIndependent).append(", \"status\": ").append(arr(Arrays.asList(r.status))).append(", \"sha256\": ").append(arr(Arrays.asList(r.sha))).append("}").append(i + 1 < R.size() ? ",\n" : "\n"); }
            f.append(" ],\n \"output_class\": ["); for (int o = 0; o < Session89Selection.NOUT; o++) f.append(o > 0 ? ", " : "").append(Session89Selection.outputClass(o)); f.append("]\n}\n"); write(dir.resolve("TASK6191_PLUS_FLOW_OUTPUTS.json"), f.toString());
            StringBuilder s = new StringBuilder("{\n \"session\": 89,\n \"pool\": ").append(arr(Session89Selection.POOL)).append(",\n \"steps\": ").append(arr(Arrays.asList(Session89Selection.STEPS))).append(",\n \"atoms\": [\n");
            for (int i = 0; i < Session89Selection.ATOMS.length; i++) { String[] a = Session89Selection.ATOMS[i]; s.append("  ").append(arr(Arrays.asList(a))).append(i + 1 < Session89Selection.ATOMS.length ? ",\n" : "\n"); }
            s.append(" ],\n \"rules\": [\n"); for (int i = 0; i < Session89Selection.RULES.length; i++) { String[] r = Session89Selection.RULES[i]; s.append("  {\"id\": ").append(q(r[0])).append(", \"conclusion\": ").append(q(r[1])).append(", \"premises\": ").append(arr(r[2].isEmpty() ? new ArrayList<>() : Arrays.asList(r[2].split(",")))).append(", \"tag\": ").append(q(r[3])).append("}").append(i + 1 < Session89Selection.RULES.length ? ",\n" : "\n"); }
            s.append(" ],\n \"atom_objects\": [\n"); for (int i = 0; i < Session89Selection.ATOM_OBJECTS.length; i++) s.append("  ").append(arr(Arrays.asList(Session89Selection.ATOM_OBJECTS[i]))).append(i + 1 < Session89Selection.ATOM_OBJECTS.length ? ",\n" : "\n");
            s.append(" ],\n \"antichains\": {\n"); for (int v = 0; v < 3; v++) { List<String> l = new ArrayList<>(); for (List<String> P : Session89Selection.antichain(v)) l.add(String.join(",", P)); s.append("  ").append(q(v == 0 ? "A" : v == 1 ? "B" : "S88_pool_compat")).append(": ").append(arr(l)).append(v < 2 ? ",\n" : "\n"); }
            s.append(" },\n \"proofs\": [\n"); List<String> pr = new ArrayList<>(); for (int v = 0; v < 2; v++) { Session89Selection.Kernel K = Session89Selection.kernel(v); for (List<String> P : Session89Selection.antichain(v)) { StringBuilder p = new StringBuilder("  {\"variant\": " + q(v == 0 ? "A" : "B") + ", \"pstar\": " + arr(P) + ", \"steps\": [");
                List<String[]> ps = Session89Selection.proof(K, P); for (int j = 0; j < ps.size(); j++) p.append(j > 0 ? ", " : "").append("[").append(q(ps.get(j)[0])).append(", ").append(q(ps.get(j)[1])).append("]"); p.append("]");
                for (String pol : new String[]{"STRICT", "SPLIT_ALL"}) { Session89Selection.L3 l3 = Session89Selection.l3(P, v, pol); p.append(", \"l3_").append(pol).append("\": {\"verdict\": ").append(q(l3.verdict)).append(", \"undefined\": ").append(l3.undefined).append(", \"declared\": ").append(l3.declared).append(", \"supplied\": ").append(l3.supplied).append(", \"trivial\": ").append(l3.trivial).append("}"); }
                pr.add(p.append("}").toString()); } } s.append(String.join(",\n", pr)).append("\n ]\n}\n"); write(dir.resolve("TASK6191_PLUS_SEMANTICS.json"), s.toString());
            for (Map.Entry<String, String> e : Session89Terminal.formalFiles().entrySet()) write(root.resolve("formal/session89").resolve(e.getKey()), e.getValue());
            write(dir.resolve("TASK6191_PLUS_OPS_ROWS.json"), "{\n \"session\": 89,\n \"generator\": \"mathematics.jordan.Session89Export (rows of the registered CCDRFinitePath.*-89 operations; comparator-phase operations excluded)\",\n \"ops\": {\n" + ops(flowOps()) + " }\n}\n");
            System.out.println("wrote flow phase to " + dir + " in " + (System.currentTimeMillis() - t0) + " ms"); }
        else { String frozenL = new String(Files.readAllBytes(dir.resolve("TASK6191_PLUS_LOCAL_HASHES.json")), StandardCharsets.UTF_8), frozenF = new String(Files.readAllBytes(dir.resolve("TASK6191_PLUS_FLOW_OUTPUTS.json")), StandardCharsets.UTF_8);
            int okL = 0; for (String h : localHashes()) if (frozenL.contains(q(h))) okL++; int okF = 0, nF = 0; for (Session89Selection.Run r : Session89Selection.primary()) for (String h : r.sha) { nF++; if (frozenF.contains(q(h))) okF++; }
            if (okL != 3 || okF != nF) throw new IllegalStateException("frozen S89 hashes differ: LOCAL " + okL + "/3, flow " + okF + "/" + nF);
            Session89Terminal.Facts fa = Session89Terminal.facts(); String[] lab = Session89Terminal.layerLabels();
            write(dir.resolve("TASK6191_PLUS_COMPARATOR.json"), "{\n \"session\": 89,\n \"phase\": \"comparator v2.1 and terminal (after LOCAL and flow hashes are written)\",\n \"frozen_local_hashes_verified\": " + okL + ",\n \"frozen_flow_hashes_verified\": " + okF + ",\n \"categories\": " + arr(Arrays.asList(Session89Terminal.CATEGORIES))
                + ",\n \"layers\": " + arr(Arrays.asList(lab)) + ",\n \"terminal_STRICT\": " + q(fa.terminal) + ",\n \"alternative_SPLIT_ALL\": " + q(fa.alternative) + ",\n \"ops\": {\n" + ops(comparatorOps()) + " }\n}\n");
            System.out.println("wrote comparator phase; LOCAL " + okL + "/3, flow " + okF + "/" + nF + "; terminal " + fa.terminal + "; alternative " + fa.alternative + " in " + (System.currentTimeMillis() - t0) + " ms"); }
    }
}
