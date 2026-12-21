import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.jordan.*;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.AvalancheResult;
import mathematics.topology.CascadeHistory;
import mathematics.topology.CertifiedResult;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Session 100 evidence exporter (T8212, T8217). Everything runs through the production MathTool wiring: the three SST-100 chains (DAOModuleFlow.sst100: STRICT, SPLIT_ALL, FIXTURE), the gate
 * (DAOModuleFlow.sst100Gate), the registered S100 CCDRFinitePath operations on their declared inputs (DAOModuleFlow.typed100), the new CompactificationCascade / EquivariantLocalCarrierDescent
 * algebras, the ConstrainedEvolutionSystem additions and the section 6.5 extensions (DAOModuleFlow.algebra100), and the AD-205 hash record. Writes one deterministic JSON document (no clock
 * values; runtime goes to stderr).
 * Usage: java -cp target/classes:... Session100Export docs/audit/evidence/session100/evidence100.json
 */
public class Session100Export {
    static String q(String s) { StringBuilder b = new StringBuilder("\""); for (char c : s.toCharArray()) { if (c == '"' || c == '\\') b.append('\\').append(c); else if (c == '\n') b.append("\\n"); else if (c < 32) b.append(String.format("\\u%04x", (int) c)); else b.append(c); } return b.append('"').toString(); }
    static Rational r(long a, long b) { return Rational.of(a, b); }
    static RationalVector v(long... x) { Rational[] o = new Rational[x.length]; for (int i = 0; i < x.length; i++) o[i] = Rational.of(x[i]); return new RationalVector(o); }
    static RationalVector vr(Rational... x) { return new RationalVector(x); }
    static RationalVector cat(RationalVector... xs) { List<Rational> o = new ArrayList<>(); for (RationalVector x : xs) for (int i = 0; i < x.dimension(); i++) o.add(x.get(i)); return new RationalVector(o.toArray(new Rational[0])); }
    static String row(String op, String in, Object res) { if (res instanceof CertifiedResult) { CertifiedResult r = (CertifiedResult) res; return "  {\"op\": " + q(op) + ", \"input\": " + q(in) + ", \"valid\": " + r.valid() + ", \"result_hash\": " + q(r.resultHash()) + ", \"result\": " + r.json() + "}"; }
        return "  {\"op\": " + q(op) + ", \"input\": " + q(in) + ", \"value\": " + q(String.valueOf(res)) + "}"; }
    static String fail(String op, String in, RuntimeException ex) { return "  {\"op\": " + q(op) + ", \"input\": " + q(in) + ", \"failure\": " + q(ex.getClass().getSimpleName() + ": " + ex.getMessage()) + "}"; }
    public static void main(String[] a) throws Exception {
        long t0 = System.currentTimeMillis(); ConcreteMathematics m = new ConcreteMathematics();
        StringBuilder o = new StringBuilder("{\n \"session\": 100,\n \"route\": \"DAOModuleFlow.sst100 / sst100Gate / typed100 / typed100Chain / algebra100 -> AlgebraFlow (production ConcreteMathematics)\",\n");
        o.append(" \"algebras\": ").append(m.algebras().size()).append(",\n \"operations\": ").append(m.operations().size()).append(",\n");
        SST100Result strict = DAOModuleFlow.sst100(m, false, "sst100-arrow-certificate"), split = DAOModuleFlow.sst100(m, false, "sst100-split-all"), fx = DAOModuleFlow.sst100(m, true, "sst100-fixture-gate");
        o.append(" \"gate\": ").append(DAOModuleFlow.sst100Gate(m)).append(",\n \"fixture_gate\": ").append(Session100Integration.gate(fx)).append(",\n \"sst\": {\n");
        String[] names = {"STRICT", "SPLIT_ALL", "FIXTURE"}; SST100Result[] rs = {strict, split, fx};
        for (int i = 0; i < 3; i++) { SST100Result r = rs[i]; o.append("  ").append(q(names[i])).append(": {\"status\": ").append(q(r.status())).append(", \"valid\": ").append(SST100Result.isValid(r)).append(", \"closed\": ").append(r.closedCount)
                .append(", \"terminal\": ").append(q(r.terminal)).append(", \"common_origin\": ").append(q(r.commonOrigin)).append(", \"inputs_hash_ok\": ").append(r.inputsHash.equals(r.inputs.hash())).append(", \"entries\": ").append(r.inputs.entries().size()).append(", \"arrows\": [");
            for (int k = 0; k < r.arrows.size(); k++) o.append(k == 0 ? "" : ", ").append("{\"arrow\": ").append(q(r.arrows.get(k))).append(", \"op\": ").append(q(r.arrowOps.get(k))).append(", \"closed\": ").append(r.closed[k]).append(", \"fixture_input\": ").append(r.fixtureInput[k]).append(", \"status\": ").append(q(r.arrowStatus.get(k))).append("}");
            o.append("]}").append(i < 2 ? ",\n" : "\n"); }
        o.append(" },\n \"pipeline\": {\n"); int n = 0;
        for (SST100Inputs.Entry e : strict.inputs.entries().values()) o.append(n++ == 0 ? "" : ",\n").append("  ").append(q(e.op)).append(": {\"result_hash\": ").append(q(e.resultHash)).append(", \"input_hash\": ").append(q(e.inputHash)).append(", \"upstream\": ").append(q(String.join(",", e.upstream))).append(", \"result_raw\": ").append(q(e.result.json())).append(", \"result\": ").append(e.result.json()).append("}");
        o.append("\n },\n \"fixture_only\": {\n"); n = 0;
        for (SST100Inputs.Entry e : fx.inputs.entries().values()) if (!strict.inputs.entries().containsKey(e.op)) o.append(n++ == 0 ? "" : ",\n").append("  ").append(q(e.op)).append(": {\"result_hash\": ").append(q(e.resultHash)).append(", \"result\": ").append(e.result.json()).append("}");
        // further registered S100 CCDR operations on declared inputs (variants used by the independent checker)
        RationalVector cube = v(4, 0, 1, 1, 1, 3, 0), box = Session100Pipeline.box(), burst = Session100Pipeline.burstBox();
        Object[][] ops = {{"fold-occupancy-tensor-v2", cube}, {"fold-selection-subspace", cube}, {"fold-selection-subspace", v(3, 0, 1, 1, 2, 0)}, {"fold-selection-subspace", v(5, 0, 2, 2, 3, 3, 7, 0)},
                {"fold-selection-rules", cat(v(0), cube)}, {"fold-selection-rules", v(1, 3, 3)}, {"fold-selection-rules", v(1, 4, 4)}, {"fold-metric-reset", cat(cube, v(0))}, {"fold-metric-reset", cat(cube, v(1))}, {"fold-hard-core-test", cube},
                {"cascade-capacity-ratio", cat(box, v(0, 1))}, {"cascade-capacity-ratio", cat(box, v(3, 0))}, {"cascade-burst", cat(burst, v(4, 1))}, {"cascade-burst", v(4, 1, 1, 2, 3, 3, 1)},
                {"cascade-direct-vs-burst", v(5, 1)}, {"cascade-direct-vs-burst", v(11, 7)}, {"cascade-endpoint", v(4, 1, 2, 3, 5, 4)},
                {"fold-first-hit", Session99Pipeline.i1()}, {"fold-fibre-spin-lift", v(3)}, {"fold-fibre-spin-lift", v(6)}, {"fold-burst-index", v(1)},
                {"e8-graded-constituents", v(0, 1, 0, 0, 0, 0, 0, 0, 0)}, {"e8-graded-constituents", v(0, 0, 0, 0, 0, 0, 0, 0, 1)}, {"e8-graded-constituents", v(1, 0, 0, 0, 0, 0, 0, 0, 1)}, {"e8-kac-scan", v(2, 16, 100)},
                {"p7-descent", v(15, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14)}, {"q-invariant-plane-variety", v(1)}};
        o.append("\n },\n \"ops\": [\n"); List<String> rows = new ArrayList<>();
        for (Object[] x : ops) { String op = (String) x[0]; RationalVector in = (RationalVector) x[1]; try { rows.add(row(op, in.toString(), DAOModuleFlow.typed100(m, op, in))); } catch (RuntimeException ex) { rows.add(fail(op, in.toString(), ex)); } }
        // E8 per-Kac-coordinate rows for orders 2..4 (independent checker recomputes g0 types / dims)
        for (int mm = 2; mm <= 4; mm++) { CertifiedResult kc = (CertifiedResult) DAOModuleFlow.algebra100(m, m.finiteVectors, v(mm), "RootSystem(A-G).kac-coordinates"); rows.add(row("RootSystem(A-G).kac-coordinates", "m=" + mm, kc)); }
        o.append(String.join(",\n", rows)).append("\n ],\n");
        // algebra level: ConstrainedEvolutionSystem additions on I1, new algebras, extensions
        rows = new ArrayList<>();
        String[] ce = {"occupancy-tensor", "selection-subspace", "selection-codimension", "selection-rule-compare", "event-transversality", "first-hit", "trigger-reached", "fold-reset-map", "metric-projection-reset", "reset-constraint-transport", "product-region-decomposition", "fibre-volume-area"};
        for (String s : ce) rows.add(row("ConstrainedEvolutionSystem.kasner-scalar-system(I1) > " + s, Session99Pipeline.i1().toString(), DAOModuleFlow.algebra100(m, m.finiteVectors, Session99Pipeline.i1(), "ConstrainedEvolutionSystem.kasner-scalar-system", s)));
        String[] lc = {"overlap-compare", "invariant-plane-variety", "q-extension", "q-fibre-product", "equivariant-transport", "path-independence", "cocycle", "descent-existence", "descent-uniqueness", "obstruction-witness", "edge-selector-compatibility", "fermionic-carrier-descent"};
        for (String s : lc) rows.add(row("LocalCarrierAtlas.p7-atlas > " + s, "[]", DAOModuleFlow.algebra100(m, m.finiteVectors, v(), "LocalCarrierAtlas.p7-atlas", s)));
        RationalVector bh = cat(burst, v(4));
        rows.add(row("CascadeHistory.burst-history > q-eff", bh.toString(), DAOModuleFlow.algebra100(m, m.finiteVectors, bh, "CascadeHistory.burst-history", "q-eff")));
        rows.add(row("CascadeHistory.burst-history > burst-decomposition", bh.toString(), DAOModuleFlow.algebra100(m, m.finiteVectors, bh, "CascadeHistory.burst-history", "burst-decomposition")));
        CascadeHistory hist = (CascadeHistory) DAOModuleFlow.typed100(m, "cascade-history", bh); CascadeHistory x1 = new CascadeHistory(hist.events.subList(0, 1)), x2 = new CascadeHistory(hist.events.subList(1, 2)), x3 = new CascadeHistory(hist.events.subList(2, 4));
        boolean reuseRejected; try { hist.compose(hist); reuseRejected = false; } catch (RuntimeException ex) { reuseRejected = true; }
        rows.add("  {\"op\": \"CascadeHistory laws\", \"input\": " + q(bh.toString()) + ", \"events\": " + hist.nEvents() + ", \"bursts\": " + hist.bursts().size() + ", \"q_eff\": " + q(hist.qEff().toString())
                + ", \"associative\": " + x1.compose(x2).compose(x3).equals(x1.compose(x2.compose(x3))) + ", \"identity\": " + (CascadeHistory.empty().compose(hist).equals(hist) && hist.compose(CascadeHistory.empty()).equals(hist))
                + ", \"q_eff_additive\": " + (x1.qEff().get("METRIC_ONLY") + x2.qEff().get("METRIC_ONLY") + x3.qEff().get("METRIC_ONLY") == hist.qEff().get("METRIC_ONLY")) + ", \"reuse_rejected\": " + reuseRejected + ", \"canonical_key_sha256\": " + q(CertifiedResult.sha256(hist.canonicalKey())) + "}");
        Object[][] extra = {{cat(Session100Pipeline.model(), v(0)), "CascadeHistory.compression-order"}, {cat(Session100Pipeline.model(), v(3)), "CascadeHistory.compression-order"}, {v(10, 6), "CascadeHistory.direct-vs-burst"},
                {v(0), "FiniteCategory.invariant-plane-variety"}, {v(), "FiniteCategory.q-fibre-product"}, {v(5), "RootSystem(A-G).kac-coordinates"}, {v(0, 0, 0, 0, 0, 1, 0, 0, 0), "RootSystem(A-G).grading-by-labels"},
                {v(2), "SpinAtlas(Q).fold-fibre-spin-lift"}, {v(0, 0, 0, 0, 0, 1, 0, 0, 0), "MatrixLie(Q).graded-constituents"}, {v(), "FiniteDiracModuli(Q(i)).jgammad-constructor-input"}, {v(0, 0, 0, 0, 0, 1, 0, 0, 0), "LocalBRSTComplex(Q).anomaly-descent"}};
        for (Object[] x : extra) rows.add(row((String) x[1], x[0].toString(), DAOModuleFlow.algebra100(m, m.finiteVectors, x[0], (String) x[1])));
        o.append(" \"algebra\": [\n").append(String.join(",\n", rows)).append("\n ],\n");
        AvalancheResult av = (AvalancheResult) m.flow(m.finiteVectors, Collections.singletonList(vr(Rational.of(7), Rational.of(1), Rational.of(2), Rational.of(3), Rational.of(5), Rational.of(7), Rational.of(11), Rational.of(3), r(1, 10), r(1, 2)))).performAlgebraTransfer("CCDRFinitePath.fold-avalanche").collectAlgebraItems().get(0).getResult();
        o.append(" \"repairs\": {\"AD205_avalanche_sha256\": ").append(q(CertifiedResult.sha256(av.json()))).append("},\n");
        o.append(" \"typed_graph_nodes\": ").append(Session100TypedGraph.nodes().size()).append(",\n \"pointer\": {\"next_task\": \"T8231\", \"next_ad\": \"AD-224\", \"ad97\": \"NOT YET\", \"ad85\": \"pending\"}\n}\n");
        try (Writer w = new OutputStreamWriter(new FileOutputStream(a[0]), StandardCharsets.UTF_8)) { w.write(o.toString()); }
        System.err.println("export_ms " + (System.currentTimeMillis() - t0));
        System.out.println("Session100Export: " + strict.status());
    }
}
