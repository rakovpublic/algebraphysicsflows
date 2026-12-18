package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

/**
 * Session 88 evidence exporter (Java source of truth). Phase "flow": rows of every registered Session 88 operation except the comparator, the P*-driven flow runs
 * (statuses, hashes, reference tables), semantics constants and formal/session88 Lean sources. Phase "comparator" (after S88 flow hashes are on disk): re-checks the
 * frozen hashes, runs comparator v2 and the post-hash S86 oracle regression.
 */
public final class Session88Export {
    private Session88Export() {}
    interface Op { RationalMatrix run(long[] a); }
    static RationalVector vec(long[] a) { Rational[] r = new Rational[a.length]; for (int i = 0; i < a.length; i++) r[i] = Rational.of(a[i]); return new RationalVector(r); }
    static Op op(java.util.function.Function<RationalVector, RationalMatrix> f) { return a -> f.apply(vec(a)); }
    static final long[][] NONE = {{}};
    public static Object[][] ops() { return new Object[][]{
        {"premise-sem-88", op(Session88Semantics::premiseSem88), NONE}, {"countermodel-88", op(Session88Semantics::countermodel88), NONE}, {"proof-kernel-88", op(Session88Semantics::proofKernel88), NONE},
        {"l2-entail-88", op(Session88Semantics::l2Entail88), new long[][]{{0, 0}, {1, 0}, {0, 1}, {1, 1}}}, {"l3-model-88", op(Session88Semantics::l3Model88), new long[][]{{0, 0}, {1, 0}, {0, 1}, {1, 1}}},
        {"l3-provenance-88", op(Session88Semantics::l3Provenance88), new long[][]{{0, 0}, {1, 0}, {0, 1}, {1, 1}}}, {"l4-minimal-88", op(Session88Semantics::l4Minimal88), new long[][]{{0}, {1}}},
        {"x23a-a1-88", op(Session88Semantics::x23aA188), NONE}, {"chain-of-88", op(Session88Terminal::chainOf88), new long[][]{{0}, {1}}},
        {"tripotent-spinor-88", op(Session88Clifford::tripotentSpinor88), NONE}, {"colinear-edge-88", op(Session88Clifford::colinearEdge88), NONE}, {"edge-transitive-88", op(Session88Clifford::edgeTransitive88), NONE},
        {"edge-levi-88", op(Session88Clifford::edgeLevi88), NONE}, {"rep-indep-88", op(Session88Clifford::repIndep88), NONE}, {"sm-flow-88", op(Session88Flow::smFlow88), NONE}, {"ablation-88", op(Session88Flow::ablation88), NONE},
        {"gr-edge-88", op(Session88Clifford::grEdge88), NONE}, {"ext-class-88", op(Session88Terminal::extClass88), NONE}, {"gr-transport-88", op(Session88Clifford::grTransport88), NONE},
        {"gauge-terminal-88", op(Session88Terminal::gaugeTerminal88), NONE}, {"selb-gr-88", op(Session88Terminal::selbGr88), NONE}, {"fam-category-88", op(Session88Family::famCategory88), NONE},
        {"bwb-symbolic-88", op(Session88Family::bwbSymbolic88), new long[][]{{}, {0, 0, 0, 0, 1}, {0, 0, 0, 0, -4}, {1, 0, 0, 0, -3}}}, {"splus-mult-88", op(Session88Family::splusMult88), NONE}, {"fam-terminal-88", op(Session88Family::famTerminal88), NONE},
        {"tensor-alg-88", op(Session88Terminal::tensorAlg88), NONE}, {"tensor-lorentz-88", op(Session88Terminal::tensorLorentz88), NONE}, {"sst88-certificate-88", op(Session88Terminal::sst88Certificate88), NONE},
        {"terminal-rule-88", op(Session88Terminal::terminalRule88), NONE}, {"gate-v23", op(Session88Terminal::gateV23), NONE}, {"struct88-matrix", op(Session88Terminal::struct88Matrix), NONE},
        {"ledger-88", op(Session88Terminal::ledger88), NONE}, {"formal-export-88", op(Session88Terminal::formalExport88), NONE}, {"export-session88", op(Session88Terminal::exportSession88), NONE}}; }
    static String q(String s) { return "\"" + s.replace("\\", "\\\\").replace("\"", "\\\"") + "\""; }
    static String arr(List<String> l) { StringBuilder b = new StringBuilder("["); for (int i = 0; i < l.size(); i++) b.append(i > 0 ? ", " : "").append(q(l.get(i))); return b.append("]").toString(); }
    static String rowsJson(List<Object[]> rows) { StringBuilder b = new StringBuilder("["); for (int i = 0; i < rows.size(); i++) { b.append(i > 0 ? ", " : "").append("["); Object[] r = rows.get(i); for (int j = 0; j < r.length; j++) b.append(j > 0 ? ", " : "").append(q(String.valueOf(r[j]))); b.append("]"); } return b.append("]").toString(); }
    static void write(Path p, String s) throws Exception { Files.createDirectories(p.getParent()); Files.write(p, s.getBytes(StandardCharsets.UTF_8)); }

    public static void main(String[] args) throws Exception { Path root = Paths.get(args.length > 0 ? args[0] : "."), dir = root.resolve("docs/audit/evidence/session88"); String phase = args.length > 1 ? args[1] : "flow";
        if (phase.equals("flow")) { long t0 = System.currentTimeMillis();
            // 1. flow first (hashes written before anything comparator-related runs)
            List<Session88Flow.Run> R = Session88Flow.primary(); StringBuilder f = new StringBuilder("{\n \"session\": 88,\n \"phase\": \"P*-driven flow (written before the comparator runs)\",\n \"outputs\": ").append(arr(Arrays.asList(Session88Flow.OUTPUTS))).append(",\n \"runs\": [\n");
            for (int i = 0; i < R.size(); i++) { Session88Flow.Run r = R.get(i); Session85Complex.Cx c = Session86Selection.allCx().get(r.ci); f.append("  {\"variant\": ").append(q(r.variantA ? "A" : "B")).append(", \"pstar\": ").append(arr(Arrays.asList(r.pstar.split(",")))).append(", \"selection_route\": ").append(q(r.selRoute))
                .append(", \"complex\": ").append(q(c.id)).append(", \"x\": ").append(r.x).append(", \"y\": ").append(r.y).append(", \"model\": ").append(q(r.model)).append(", \"status\": ").append(arr(Arrays.asList(r.status))).append(", \"sha256\": ").append(arr(Arrays.asList(r.sha))).append("}").append(i + 1 < R.size() ? ",\n" : "\n"); }
            f.append(" ],\n \"reference_tables\": {\n"); for (int o = 0; o < Session88Flow.NOUT; o++) f.append("  ").append(q(Session88Flow.OUTPUTS[o])).append(": ").append(rowsJson(R.get(0).tab.t.get(o))).append(o + 1 < Session88Flow.NOUT ? ",\n" : "\n"); f.append(" }\n}\n");
            write(dir.resolve("FLOW_OUTPUTS_S88.json"), f.toString()); StringBuilder fh = new StringBuilder("{\n \"session\": 88,\n \"phase\": \"flow output hashes of the reference run (before comparator)\",\n \"outputs\": {\n");
            for (int o = 0; o < Session88Flow.NOUT; o++) fh.append("  ").append(q(Session88Flow.OUTPUTS[o])).append(": ").append(q(R.get(0).sha[o])).append(o + 1 < Session88Flow.NOUT ? ",\n" : "\n"); fh.append(" }\n}\n"); write(dir.resolve("FLOW_HASHES_S88.json"), fh.toString());
            System.out.println("flow written " + (System.currentTimeMillis() - t0) + " ms");
            // 2. semantics constants
            StringBuilder s = new StringBuilder("{\n \"session\": 88,\n \"pool\": ").append(arr(Session88Semantics.POOL)).append(",\n \"steps\": ").append(arr(Arrays.asList(Session88Semantics.STEPS))).append(",\n \"atoms\": [\n");
            for (int i = 0; i < Session88Semantics.ATOMS.length; i++) { String[] a = Session88Semantics.ATOMS[i]; s.append("  {\"id\": ").append(q(a[0])).append(", \"type\": ").append(q(a[1])).append(", \"clauses\": ").append(arr(Arrays.asList(a[2].split(",")))).append("}").append(i + 1 < Session88Semantics.ATOMS.length ? ",\n" : "\n"); }
            s.append(" ],\n \"rules\": [\n"); for (int i = 0; i < Session88Semantics.RULES.length; i++) { String[] r = Session88Semantics.RULES[i]; s.append("  {\"id\": ").append(q(r[0])).append(", \"conclusion\": ").append(q(r[1])).append(", \"premises\": ").append(arr(Arrays.asList(r[2].split(",")))).append(", \"tag\": ").append(q(r[3])).append("}").append(i + 1 < Session88Semantics.RULES.length ? ",\n" : "\n"); }
            s.append(" ],\n \"countermodels\": [\n"); for (int i = 0; i < Session88Semantics.COUNTER.length; i++) { String[] c = Session88Semantics.COUNTER[i]; s.append("  {\"atom\": ").append(q(c[0])).append(", \"status\": ").append(q(c[1])).append(", \"witness\": ").append(q(c[2])).append("}").append(i + 1 < Session88Semantics.COUNTER.length ? ",\n" : "\n"); }
            s.append(" ],\n \"antichains\": {\n"); String[][] keys = {{"A", "0"}, {"B", "0"}, {"A_scoped", "1"}, {"B_scoped", "1"}}; for (int k = 0; k < keys.length; k++) { boolean vA = keys[k][0].startsWith("A"); List<String> l = new ArrayList<>(); for (List<String> P : Session88Semantics.antichain(vA, keys[k][1].equals("1"))) l.add(String.join(",", P)); s.append("  ").append(q(keys[k][0])).append(": ").append(arr(l)).append(k + 1 < keys.length ? ",\n" : "\n"); }
            s.append(" },\n \"l1_antichains\": {\n"); for (boolean vA : new boolean[]{true, false}) { List<String> l = new ArrayList<>(); for (List<String> P : mathematics.topology.Session88L1.antichain(vA)) l.add(String.join(",", P)); s.append("  ").append(q(vA ? "A" : "B")).append(": ").append(arr(l)).append(vA ? ",\n" : "\n"); }
            s.append(" },\n \"proofs\": [\n"); List<String> pr = new ArrayList<>(); for (boolean vA : new boolean[]{true, false}) for (List<String> P : Session88Semantics.antichain(vA, false)) { StringBuilder p = new StringBuilder("  {\"variant\": " + q(vA ? "A" : "B") + ", \"pstar\": " + arr(P) + ", \"steps\": ["); List<String[]> ps = Session88Semantics.proof(P, vA);
                for (int j = 0; j < ps.size(); j++) p.append(j > 0 ? ", " : "").append("[").append(q(ps.get(j)[0])).append(", ").append(q(ps.get(j)[1])).append("]"); p.append("]");
                for (String pol : new String[]{"STRICT", "SPLIT_ALL"}) { Session88Semantics.L3 l3 = Session88Semantics.l3(P, vA, pol); p.append(", \"l3_").append(pol).append("\": {\"certified\": ").append(l3.certified).append(", \"model\": ").append(q(l3.run.model)).append(", \"values\": ["); for (int j = 0; j < l3.values.size(); j++) { String[] x = l3.values.get(j); p.append(j > 0 ? ", " : "").append("[").append(q(x[0])).append(", ").append(q(x[1])).append(", ").append(q(x[2])).append("]"); } p.append("]}"); }
                pr.add(p.append("}").toString()); } s.append(String.join(",\n", pr)).append("\n ],\n");
            for (boolean vA : new boolean[]{true, false}) { Session88Terminal.Facts fa = Session88Terminal.facts(vA); s.append(" \"terminal_").append(vA ? "A" : "B").append("\": {\"label\": ").append(q(fa.terminal)).append(", \"alternative_SPLIT_ALL\": ").append(q(fa.alternative)).append(", \"failing_atom\": ").append(q(fa.failingAtom)).append(", \"failing_clause\": ").append(q(fa.failingClause)).append(", \"antichain\": ").append(fa.antichain).append(", \"min_card\": ").append(fa.minCard).append(", \"l2_checked\": ").append(fa.l2).append(", \"l3_strict\": ").append(fa.l3Strict).append(", \"l3_split\": ").append(fa.l3Split).append(", \"l4\": ").append(fa.l4).append("},\n"); }
            s.append(" \"search_ms\": ").append(Session88Semantics.search(true, false).millis + Session88Semantics.search(false, false).millis).append("\n}\n"); write(dir.resolve("SEMANTICS_S88.json"), s.toString());
            // 3. formal sources
            for (Map.Entry<String, String> e : Session88Terminal.formalFiles().entrySet()) write(root.resolve("formal/session88").resolve(e.getKey()), e.getValue());
            // 4. operation rows (comparator excluded)
            Object[][] ops = ops(); StringBuilder b = new StringBuilder("{\n \"session\": 88,\n \"generator\": \"mathematics.jordan.Session88Export (rows of the registered CCDRFinitePath.*-88 operations; comparator excluded)\",\n \"ops\": {\n");
            for (int k = 0; k < ops.length; k++) b.append(Session86Export.json((String) ops[k][0], ((Op) ops[k][1])::run, (long[][]) ops[k][2])).append(k + 1 < ops.length ? ",\n" : "\n"); b.append(" }\n}\n"); write(dir.resolve("OPS_ROWS_S88.json"), b.toString());
            System.out.println("wrote flow phase to " + dir + " in " + (System.currentTimeMillis() - t0) + " ms"); }
        else { String frozen = new String(Files.readAllBytes(dir.resolve("FLOW_HASHES_S88.json")), StandardCharsets.UTF_8); String[] h = Session88Flow.referenceHashes(); int ok = 0; for (String x : h) if (frozen.contains(q(x))) ok++;
            if (ok != Session88Flow.NOUT) throw new IllegalStateException("frozen S88 flow hashes differ: " + ok); RationalMatrix lt = Session88Comparator.lieType88(vec(new long[0])), c = Session88Comparator.smComparator88(vec(new long[0]));
            String[] reg = Session88Oracle.s86Regression(), com = Session88Oracle.s86Committed(); String s86 = new String(Files.readAllBytes(root.resolve("docs/audit/evidence/session86/FLOW_HASHES_S86.json")), StandardCharsets.UTF_8); int same = 0, file = 0; for (int i = 0; i < 8; i++) { if (reg[i].equals(com[i])) same++; if (s86.contains(q(reg[i]))) file++; }
            RationalMatrix c86 = Session86Comparator.smComparator86(vec(new long[0]));
            write(dir.resolve("COMPARATOR_S88.json"), "{\n \"session\": 88,\n \"phase\": \"comparator v2 (after S88 flow hashes are written)\",\n \"frozen_hashes_verified\": " + ok + ",\n \"categories\": " + arr(Arrays.asList(Session88Comparator.CATEGORIES)) + ",\n \"lie_type_rows\": " + Session80Export.mat(lt) + ",\n \"rows\": " + Session80Export.mat(c)
                + ",\n \"oracle_s86_regression\": {\"recomputed\": " + arr(Arrays.asList(reg)) + ", \"equal_to_session86_code\": " + same + ", \"equal_to_FLOW_HASHES_S86_json\": " + file + "},\n \"s86_comparator_rows\": " + Session80Export.mat(c86) + "\n}\n");
            System.out.println("wrote comparator phase; frozen " + ok + ", oracle " + same + "/" + file); }
    }
}
