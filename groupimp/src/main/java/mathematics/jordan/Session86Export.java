package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

/**
 * Session 86 certificate export (T5833): evaluates every Session 86 operation (jordan and topology) at each registered argument and writes the exact rows to one JSON file.
 * Phase "flow" (default) writes OPS_ROWS_S86.json and FLOW_OUTPUTS_S86.json (the eight sm-flow-86 tables and their SHA-256 hashes) and never runs the comparator;
 * phase "comparator" re-checks the frozen flow hashes from FLOW_OUTPUTS_S86.json and then runs sm-comparator-86 (COMPARATOR_S86.json). Usage: main(outDir [, phase]).
 */
public final class Session86Export {
    private Session86Export() {}
    interface Op { RationalMatrix run(long[] a); }
    static RationalVector v(long... x) { Rational[] r = new Rational[x.length]; for (int i = 0; i < x.length; i++) r[i] = Rational.of(x[i]); return new RationalVector(r); }
    static Rational[] q(long... x) { Rational[] r = new Rational[x.length]; for (int i = 0; i < x.length; i++) r[i] = Rational.of(x[i]); return r; }
    static final long[][] Z = {{0}};
    public static Object[][] ops() { return new Object[][]{
            {"npu-86", (Op) a -> Session86Selection.npu86(v(a)), Z},
            {"npu-mm-86", (Op) a -> Session86Selection.npuMm86(v(a)), Z},
            {"npu-deg-86", (Op) a -> Session86Selection.npuDeg86(v(a)), Z},
            {"npu-routes-86", (Op) a -> Session86Selection.npuRoutes86(v(a)), Z},
            {"fsb-86", (Op) a -> Session86Selection.fsb86(v(a)), Z},
            {"npu-building-86", (Op) a -> Session86Selection.npuBuilding86(v(a)), Z},
            {"npu-propagation-86", (Op) a -> Session86Selection.npuPropagation86(v(a)), Z},
            {"npu-text-86", (Op) a -> Session86Selection.npuText86(v(a)), Z},
            {"sel-terminal-86", (Op) a -> Session86Selection.selTerminal86(v(a)), Z},
            {"og-native-86", (Op) a -> Session86Family.ogNative86(v(a)), Z},
            {"bwb-native-86", (Op) a -> Session86Family.bwb86(v(a)), Z},
            {"index-census-86", (Op) a -> Session86Family.indexCensus86(v(a)), Z},
            {"carrier-test-86", (Op) a -> Session86Family.carrierTest86(v(a)), Z},
            {"family-closure-86", (Op) a -> Session86Family.familyClosure86(v(a)), Z},
            {"fam-terminal-86", (Op) a -> Session86Family.famTerminal86(v(a)), Z},
            {"building-86", (Op) a -> Session86Gauge.building86(v(a)), Z},
            {"tits-projection-86", (Op) a -> Session86Gauge.titsProjection86(v(a)), Z},
            {"fibre-lift-86", (Op) a -> Session86Gauge.fibreLifts86(v(a)), Z},
            {"holonomy-building-86", (Op) a -> Session86Gauge.holonomy86(v(a)), Z},
            {"curvature-86", (Op) a -> Session86Gauge.curvature86(v(a)), Z},
            {"gauge-terminal-86", (Op) a -> Session86Gauge.gaugeTerminal86(v(a)), Z},
            {"selb-building-86", (Op) a -> Session86Gauge.selb86(v(a)), Z},
            {"tensor-terminal-86", (Op) a -> Session86Gauge.tensorTerminal86(v(a)), Z},
            {"theta-normaliser-86", (Op) a -> Session86DStrat.thetaNormaliser86(v(a)), Z},
            {"theta-dual-cert-86", (Op) a -> Session86DStrat.thetaDualCert86(v(a)), Z},
            {"theta-nilp-86", (Op) a -> Session86DStrat.thetaNilp86(v(a)), Z},
            {"theta-mixed-86", (Op) a -> Session86DStrat.thetaMixed86(v(a)), Z},
            {"orbit-closure-86", (Op) a -> Session86DStrat.orbitClosure86(v(a)), Z},
            {"stream-t-consolidate-86", (Op) a -> Session86StreamT.streamTConsolidate86(v(a)), Z},
            {"grammar-86", (Op) a -> Session86Closure.grammar86(v(a)), Z},
            {"closure-86", (Op) a -> Session86Closure.closure86(v(a)), Z},
            {"residue-matrix-86", (Op) a -> Session86Closure.residueMatrix86(v(a)), Z},
            {"premise-classes-86", (Op) a -> mathematics.topology.Session86Premises.premiseClasses86(q(a)), new long[][]{{0}, {1}}},
            {"gate-v21", (Op) a -> mathematics.topology.Session86TypedGraph.gateV21(q(a)), new long[][]{{0, 0}, {0, 1}, {0, 2}, {1, 0}, {1, 1}, {1, 2}, {2, 0}}},
            {"pmt-entail-86", (Op) a -> mathematics.topology.Session86StructGate.pmtEntail86(q(a)), new long[][]{{0}, {1}, {2}}},
            {"pmt-minimal-86", (Op) a -> mathematics.topology.Session86StructGate.pmtMinimal86(q(a)), new long[][]{{0}, {1}, {2}}},
            {"struct86-matrix", (Op) a -> mathematics.topology.Session86StructGate.struct86Matrix(q(a)), new long[][]{{0}, {1}, {2}, {3}, {4}, {5}, {6}, {7}, {8}}},
            {"ledger-86", (Op) a -> mathematics.topology.Session86StructGate.ledger86(q(a)), new long[][]{{0}, {1}}},
            {"sst86-certificate-86", (Op) a -> mathematics.topology.Session86StructGate.sst86Certificate(q(a)), new long[][]{{0}}},
            {"sm-flow-86", (Op) a -> Session86Flow.smFlow86(v(a)), new long[][]{{}}},
            {"formal-export-86", (Op) a -> formalExport86(v(a)), Z}}; }

    /** export-session86 (T5833): the export table itself as rows [5833, op index, #argument sets]; [15833, #ops, comparator in the table (0)]. Evaluates nothing. Takes [] or [0]. */
    public static RationalMatrix exportSession86(RationalVector v) {
        Session85Base.noArg(Session85Base.ints(v, "export-session86 takes [] or [0]"), "export-session86"); Session69Certificates.Table t = Session85Base.table(); Object[][] o = ops(); int cmp = 0;
        for (int k = 0; k < o.length; k++) { t.row(5833, k, ((long[][]) o[k][2]).length); if (((String) o[k][0]).contains("comparator")) cmp++; } t.row(15833, o.length, cmp); return t.matrix(); }

    /** Consistency model (T5800): index of a Session 83 universe model that is a T_nat star realising every configuration atom of the mask (A1, N_DIST, X23a; NPU / MAX_INSTABILITY via A3 = NPU), or -1. */
    public static long consistencyStar(int mask, String[] pool) { List<String> P = Arrays.asList(pool); boolean a1 = has(mask, P, "A1"), nd = has(mask, P, "N_DIST"), x23 = has(mask, P, "X23a"), npu = has(mask, P, "NPU") || has(mask, P, "MAX_INSTABILITY");
        List<Session83Universe.Model> M = Session83Universe.models(); for (int i = 0; i < M.size(); i++) { Session83Universe.Eval e = Session83Universe.eval(M.get(i)); if (!e.tnat) continue; if (a1 && !e.a1all) continue; if (nd && !e.ndist) continue; if (x23 && !e.x23a) continue; if (npu && !e.a3) continue; return i; } return -1; }
    static boolean has(int mask, List<String> P, String a) { int i = P.indexOf(a); return i >= 0 && (mask & (1 << i)) != 0; }
    /** Terminal codes read from the registered operations: [sel-terminal-86 code, fam-terminal-86 code, gauge-terminal-86 code, SEL_B code (selb-building-86)]. */
    public static long[] terminals() { RationalVector e = new RationalVector(new Rational[0]); return new long[]{Session86Selection.row(Session86Selection.selTerminal86(e), 5703, 1), Session86Selection.row(Session86Family.famTerminal86(e), 5735, 1),
            Session86Selection.row(Session86Gauge.gaugeTerminal86(e), 5762, 1), Session86Selection.row(Session86Gauge.selb86(e), 15751, 1)}; }

    /**
     * formal-export-86 (T5827-T5830): decidable statements emitted to formal/session86 and re-checked by the Lean sources (finite, computer-assisted; not a formal proof of the all-r theorem).
     * 5827: NPU obligations [#T_nat stars, #stars with NPU == A3, #stars with NPU == LINE]. 5828: moment-map triangle identity rows from npu-mm-86 (copied verbatim, tag 5828).
     * 5829: Jacobi on the computed g'' structure constants [dim, #triples checked, #violations]; Peirce [joint projectors commute, sectors invariant].
     * 5830: PMT table [#minimal sets, flag(antichain), flag(every leave-one-out set entails no minimal set), bitmask per minimal set].
     */
    public static RationalMatrix formalExport86(RationalVector v) {
        Session85Base.noArg(Session85Base.ints(v, "formal-export-86 takes [] or [0]"), "formal-export-86"); Session69Certificates.Table t = Session85Base.table(); RationalVector e = new RationalVector(new Rational[0]);
        RationalMatrix n = Session86Selection.npu86(e); for (int i = 0; i < n.rows(); i++) if (n.get(i, 0).equals(Rational.of(5696))) { Object[] r = new Object[n.columns()]; r[0] = 5827; for (int j = 1; j < r.length; j++) r[j] = n.get(i, j); Session86Flow.put(t, r); }
        RationalMatrix mm = Session86Selection.npuMm86(e); for (int i = 0; i < mm.rows(); i++) { Object[] r = new Object[mm.columns()]; r[0] = 5828; for (int j = 1; j < r.length; j++) r[j] = mm.get(i, j); Session86Flow.put(t, r); }
        List<Object[]> g = Session86Flow.out(0); int dim = ((Number) g.get(0)[1]).intValue(); Rational[][][] f = new Rational[dim][dim][dim]; for (Rational[][] a : f) for (Rational[] b : a) Arrays.fill(b, Rational.ZERO);
        for (Object[] r : g) if (((Number) r[0]).intValue() == 35806) { int a = (Integer) r[1], b = (Integer) r[2], k = (Integer) r[3]; f[a][b][k] = (Rational) r[4]; f[b][a][k] = ((Rational) r[4]).negate(); }
        long triples = 0, bad = 0; for (int a = 0; a < dim; a++) for (int b = a + 1; b < dim; b++) for (int c = b + 1; c < dim; c++) { triples++; for (int m = 0; m < dim; m++) { Rational s = Rational.ZERO;
            for (int k = 0; k < dim; k++) s = s.add(f[a][b][k].multiply(f[k][c][m])).add(f[b][c][k].multiply(f[k][a][m])).add(f[c][a][k].multiply(f[k][b][m])); if (s.signum() != 0) { bad++; break; } } }
        BiCayleyStandardModelChain C = BiCayleyStandardModelChain.get(); t.row(5829, dim, triples, bad); t.row(15829, C.peirceProjectorsCommute(), C.sectorsInvariant());
        RationalMatrix pm = mathematics.topology.Session86StructGate.pmtMinimal86(q(0)); List<Long> masks = new ArrayList<>(); for (int i = 0; i < pm.rows(); i++) masks.add(pm.get(i, 2).numerator().longValue());
        boolean anti = true; for (long x : masks) for (long y : masks) if (x != y && (x & y) == x) anti = false; boolean loo = true; for (long x : masks) for (int b = 0; b < 20; b++) if ((x & (1L << b)) != 0) { long s = x & ~(1L << b); for (long y : masks) if ((s & y) == y) loo = false; }
        t.row(5830, masks.size(), anti, loo); for (long x : masks) t.row(15830, x); return t.matrix(); }

    static String json(String name, Op f, long[][] argv) { StringBuilder b = new StringBuilder("  \"").append(name).append("\": {");
        for (int m = 0; m < argv.length; m++) { long t0 = System.currentTimeMillis(); RationalMatrix r = f.run(argv[m]); StringBuilder key = new StringBuilder(); for (int j = 0; j < argv[m].length; j++) key.append(j > 0 ? "," : "").append(argv[m][j]);
            b.append(m > 0 ? ", " : "").append("\"").append(key).append("\": {\"ms\": ").append(System.currentTimeMillis() - t0).append(", \"rows\": ").append(Session80Export.mat(r)).append("}"); System.out.println(name + " [" + key + "] " + (System.currentTimeMillis() - t0) + " ms"); }
        return b.append("}").toString(); }
    public static void main(String[] args) throws Exception {
        java.nio.file.Path dir = java.nio.file.Paths.get(args.length > 0 ? args[0] : "."); java.nio.file.Files.createDirectories(dir); String phase = args.length > 1 ? args[1] : "flow";
        if (phase.equals("flow")) { Object[][] ops = ops(); StringBuilder b = new StringBuilder("{\n \"session\": 86,\n \"generator\": \"mathematics.jordan.Session86Export (Java source of truth; rows of the registered CCDRFinitePath.*-86 operations; comparator excluded)\",\n \"ops\": {\n");
            for (int k = 0; k < ops.length; k++) b.append(json((String) ops[k][0], (Op) ops[k][1], (long[][]) ops[k][2])).append(k + 1 < ops.length ? ",\n" : "\n");
            b.append(" }\n}\n"); java.nio.file.Files.write(dir.resolve("OPS_ROWS_S86.json"), b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));
            String[] h = Session86Flow.outputHashes(); StringBuilder fb = new StringBuilder("{\n \"session\": 86,\n \"phase\": \"flow (written before the comparator runs)\",\n \"outputs\": {\n");
            for (int o = 0; o < 8; o++) fb.append("  \"").append(Session86Flow.OUTPUTS[o]).append("\": {\"sha256\": \"").append(h[o]).append("\", \"rows\": ").append(Session80Export.mat(Session86Flow.smFlow86(v(o)))).append("}").append(o < 7 ? ",\n" : "\n");
            fb.append(" }\n}\n"); java.nio.file.Files.write(dir.resolve("FLOW_OUTPUTS_S86.json"), fb.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8)); System.out.println("wrote flow phase to " + dir); }
        else { String frozen = new String(java.nio.file.Files.readAllBytes(dir.resolve("FLOW_OUTPUTS_S86.json")), java.nio.charset.StandardCharsets.UTF_8); String[] h = Session86Flow.outputHashes(); int ok = 0; for (String x : h) if (frozen.contains("\"sha256\": \"" + x + "\"")) ok++;
            if (ok != 8) throw new IllegalStateException("frozen flow hashes differ: " + ok + "/8"); RationalMatrix c = Session86Comparator.smComparator86(v());
            java.nio.file.Files.write(dir.resolve("COMPARATOR_S86.json"), ("{\n \"session\": 86,\n \"phase\": \"comparator (after S86-RESULTS)\",\n \"frozen_hashes_verified\": " + ok + ",\n \"rows\": " + Session80Export.mat(c) + "\n}\n").getBytes(java.nio.charset.StandardCharsets.UTF_8)); System.out.println("wrote comparator phase to " + dir); }
    }
}
