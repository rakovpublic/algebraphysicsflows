import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.jordan.*;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.AvalancheResult;
import mathematics.topology.CertifiedResult;
import mathematics.topology.ConstrainedEvolutionSystem;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Session 99 evidence exporter (T8051-T8053). Everything runs through the production MathTool wiring: the three SST-99 chains (DAOModuleFlow.sst99: STRICT, SPLIT_ALL, FIXTURE), the gate
 * (DAOModuleFlow.sst99Gate), the registered S99 CCDRFinitePath operations on their declared inputs (DAOModuleFlow.typed99 / typed99Chain), the ConstrainedEvolutionEvent algebra and the
 * section 6.5 extensions (DAOModuleFlow.algebra99), and the AD-205 / E23 / E24 repair records. Writes one deterministic JSON document (no clock values; runtime goes to stderr).
 * Usage: java -cp target/classes:... Session99Export docs/audit/evidence/session99/evidence99.json
 */
public class Session99Export {
    static String q(String s) { StringBuilder b = new StringBuilder("\""); for (char c : s.toCharArray()) { if (c == '"' || c == '\\') b.append('\\').append(c); else if (c == '\n') b.append("\\n"); else if (c < 32) b.append(String.format("\\u%04x", (int) c)); else b.append(c); } return b.append('"').toString(); }
    static Rational r(long a, long b) { return Rational.of(a, b); }
    static RationalVector v(long... x) { Rational[] o = new Rational[x.length]; for (int i = 0; i < x.length; i++) o[i] = Rational.of(x[i]); return new RationalVector(o); }
    static RationalVector vr(Rational... x) { return new RationalVector(x); }
    static RationalVector cat(RationalVector... xs) { List<Rational> o = new ArrayList<>(); for (RationalVector x : xs) for (int i = 0; i < x.dimension(); i++) o.add(x.get(i)); return new RationalVector(o.toArray(new Rational[0])); }
    /** I1 encoding for D with W1 exponents, extents 2..D, box-area content (FIXTURE). */
    static RationalVector i1(int D) { int n = D - 1; Rational[] p = mathematics.topology.BianchiCosmology.w1(n), a = new Rational[n]; for (int i = 0; i < n; i++) a[i] = Rational.of(i + 2);
        List<Rational> x = new ArrayList<>(Arrays.asList(Rational.ONE, Rational.of(D), Rational.ZERO)); x.addAll(Arrays.asList(p)); x.addAll(Arrays.asList(a)); x.add(mathematics.topology.BianchiCosmology.boxArea(a)); x.add(Rational.ZERO); return new RationalVector(x.toArray(new Rational[0])); }
    public static void main(String[] a) throws Exception {
        long t0 = System.currentTimeMillis(); ConcreteMathematics m = new ConcreteMathematics();
        StringBuilder o = new StringBuilder("{\n \"session\": 99,\n \"route\": \"DAOModuleFlow.sst99 / sst99Gate / typed99 / typed99Chain / algebra99 -> AlgebraFlow (production ConcreteMathematics)\",\n");
        o.append(" \"algebras\": ").append(m.algebras().size()).append(",\n \"operations\": ").append(m.operations().size()).append(",\n");
        SST99Result strict = DAOModuleFlow.sst99(m, false, "sst99-arrow-certificate"), split = DAOModuleFlow.sst99(m, false, "sst99-split-all"), fx = DAOModuleFlow.sst99(m, true, "sst99-fixture-gate");
        o.append(" \"gate\": ").append(DAOModuleFlow.sst99Gate(m)).append(",\n \"fixture_gate\": ").append(Session99Integration.gate(fx)).append(",\n \"sst\": {\n");
        String[] names = {"STRICT", "SPLIT_ALL", "FIXTURE"}; SST99Result[] rs = {strict, split, fx};
        for (int i = 0; i < 3; i++) { SST99Result r = rs[i]; o.append("  ").append(q(names[i])).append(": {\"status\": ").append(q(r.status())).append(", \"valid\": ").append(SST99Result.isValid(r)).append(", \"closed\": ").append(r.closedCount)
                .append(", \"terminal\": ").append(q(r.terminal)).append(", \"common_origin\": ").append(q(r.commonOrigin)).append(", \"inputs_hash_ok\": ").append(r.inputsHash.equals(r.inputs.hash())).append(", \"entries\": ").append(r.inputs.entries().size()).append(", \"arrows\": [");
            for (int k = 0; k < r.arrows.size(); k++) o.append(k == 0 ? "" : ", ").append("{\"arrow\": ").append(q(r.arrows.get(k))).append(", \"op\": ").append(q(r.arrowOps.get(k))).append(", \"closed\": ").append(r.closed[k]).append(", \"fixture_input\": ").append(r.fixtureInput[k]).append(", \"status\": ").append(q(r.arrowStatus.get(k))).append("}");
            o.append("]}").append(i < 2 ? ",\n" : "\n"); }
        o.append(" },\n \"pipeline\": {\n"); int n = 0;
        for (SST99Inputs.Entry e : strict.inputs.entries().values()) { o.append(n++ == 0 ? "" : ",\n").append("  ").append(q(e.op)).append(": {\"result_hash\": ").append(q(e.resultHash)).append(", \"input_hash\": ").append(q(e.inputHash)).append(", \"upstream\": ").append(q(String.join(",", e.upstream))).append(", \"result_raw\": ").append(q(e.result.json())).append(", \"result\": ").append(e.result.json()).append("}"); }
        // the remaining registered S99 CCDR operations on declared inputs
        Object[][] ops = {{"fold-kinetic-metric", v(4, 0)}, {"fold-kinetic-metric", v(10, 0)}, {"fold-gauge-reduced-spectrum", vr(Rational.of(3), Rational.ZERO, r(-1, 3), r(2, 3), r(2, 3))},
                {"fold-event-genericity", vr(r(4, 1), r(-1, 3), r(2, 3), r(2, 3))}, {"fold-tie-orbit", vr(r(4, 1), r(-1, 3), r(2, 3), r(2, 3))}, {"fold-gr-comparator", vr(Rational.ONE, r(-1, 3), r(2, 3), r(2, 3))},
                {"fold-gr-comparator", vr(Rational.of(2), Rational.of(10), r(-5421, 14545), r(-5421, 14545), r(-4776, 14545), r(4309, 14545), r(4309, 14545), r(4309, 14545), r(4309, 14545), r(4309, 14545), r(4309, 14545), r(4309, 14545))}, {"fold-gr-comparator", v(3, 11)}, {"fold-gr-comparator", vr(Rational.of(4), Rational.of(5), r(-1, 2), r(1, 2), r(1, 2), r(1, 2), Rational.ZERO)},
                {"q-local-fibre", v(7, 0)}, {"q-local-fibre", v(14, 0)}, {"fold-spin-lift", v(1)}, {"fold-equivariant-dirac", v(1)}, {"fold-torus-gauge-index", v(6, 2)}, {"fold-torus-gauge-index", v(11, 7)}};
        o.append("\n },\n \"ops\": [\n");
        for (int i = 0; i < ops.length; i++) { CertifiedResult r; try { r = DAOModuleFlow.typed99(m, (String) ops[i][0], (RationalVector) ops[i][1]); } catch (RuntimeException ex) { o.append("  {\"op\": ").append(q((String) ops[i][0])).append(", \"input\": ").append(q(ops[i][1].toString())).append(", \"failure\": ").append(q(ex.getClass().getSimpleName() + ": " + ex.getMessage())).append("}").append(",\n"); continue; }
            o.append("  {\"op\": ").append(q((String) ops[i][0])).append(", \"input\": ").append(q(ops[i][1].toString())).append(", \"valid\": ").append(r.valid()).append(", \"result_hash\": ").append(q(r.resultHash())).append(", \"result\": ").append(r.json()).append("},\n"); }
        // H1 for n = 3..10 on the W1 Kasner points; G2 ties on S_m-tied Kasner points
        for (int nn = 3; nn <= 10; nn++) { Rational[] w = mathematics.topology.BianchiCosmology.w1(nn); RationalVector in = cat(v(nn, 0), vr(w)); CertifiedResult r = DAOModuleFlow.typed99(m, "fold-gauge-reduced-spectrum", in);
            o.append("  {\"op\": \"fold-gauge-reduced-spectrum\", \"input\": ").append(q("W1(" + nn + ")")).append(", \"valid\": ").append(r.valid()).append(", \"result_hash\": ").append(q(r.resultHash())).append(", \"result\": ").append(r.json()).append("},\n"); }
        for (RationalVector in : new RationalVector[]{v(4, 0, 0, 1), v(5, 0, 0, 0, 1), v(7, 0, 0, 0, 0, 0, 1)}) { CertifiedResult r = DAOModuleFlow.typed99(m, "fold-tie-orbit", in);
            o.append("  {\"op\": \"fold-tie-orbit\", \"input\": ").append(q(in.toString())).append(", \"valid\": ").append(r.valid()).append(", \"result_hash\": ").append(q(r.resultHash())).append(", \"result\": ").append(r.json()).append("},\n"); }
        // cascade D = 5..11 on I1(D)
        for (int D = 5; D <= 11; D++) { CertifiedResult r = DAOModuleFlow.typed99(m, "fold-cascade-dynamics", cat(v(3, 0, 0), i1(D)));
            o.append("  {\"op\": \"fold-cascade-dynamics\", \"input\": ").append(q("D=" + D)).append(", \"valid\": ").append(r.valid()).append(", \"result_hash\": ").append(q(r.resultHash())).append(", \"result\": ").append(r.json()).append("},\n"); }
        CertifiedResult eq = (CertifiedResult) DAOModuleFlow.typed99Chain(m, cat(Session99Pipeline.theoremInput(), v(3, 0)), "a3-native-fold-q-selector", "a3-equivariant-star-map");
        o.append("  {\"op\": \"a3-equivariant-star-map\", \"input\": \"selector chain\", \"valid\": ").append(eq.valid()).append(", \"result_hash\": ").append(q(eq.resultHash())).append(", \"result\": ").append(eq.json()).append("}\n ],\n");
        // ConstrainedEvolutionEvent algebra on I1 and Bianchi II / proper time; extensions
        String[] alg = {"constraint-manifold", "constraint-preservation", "kinetic-metric", "constrained-hessian", "flow", "saturation", "trigger-surface", "spatial-fibration", "directional-saturation", "transversality", "fold-direction", "reset-map", "post-fold-carrier", "relaxation", "retrigger", "event-sequence", "simultaneous-rank"};
        o.append(" \"algebra\": [\n"); List<String> rows = new ArrayList<>();
        for (String s : alg) { CertifiedResult r = (CertifiedResult) DAOModuleFlow.algebra99(m, m.finiteVectors, Session99Pipeline.i1(), "ConstrainedEvolutionSystem.kasner-scalar-system", s); rows.add("  {\"chain\": " + q("kasner-scalar-system(I1) > " + s) + ", \"valid\": " + r.valid() + ", \"result_hash\": " + q(r.resultHash()) + ", \"result\": " + r.json() + "}"); }
        Object[][] extra = {{vr(Rational.of(3), r(-1, 3), r(2, 3), r(2, 3), Rational.ZERO), "ConstrainedEvolutionSystem.bianchi-ii-system", "flow"}, {vr(Rational.of(3), r(-1, 3), r(2, 3), r(2, 3), Rational.ZERO), "ConstrainedEvolutionSystem.bianchi-ii-system", "constraint-preservation"},
                {vr(Rational.of(4), Rational.of(3), r(-1, 3), r(2, 3), r(2, 3), Rational.ONE, Rational.ONE, Rational.ONE), "ConstrainedEvolutionSystem.proper-time-system", "flow"},
                {v(), "TannakianReconstruction(Q(i)).global-q-descent", null}, {v(), "TannakianReconstruction(Q(i)).cocycle-obstruction", null}, {v(1), "ExceptionalLieRepresentation(Q).weyl-orbit-stabiliser", null}, {v(1), "ExceptionalLieRepresentation(Q).centraliser-classification", null},
                {v(), "ExceptionalLieRepresentation(Q).vinberg-conjugacy", null}, {v(1), "EquivariantIndex(Q).derived-anomaly", null}, {v(1), "EquivariantIndex(Q).spin-lift", null}, {v(), "SpectralTripleDeformation(Q).native-deformation-definition", null},
                {v(1, 1, 1, 0, 1, 1, 0), "SpectralTripleDeformation(Q).spectral-triple-axioms", null}};
        for (Object[] x : extra) { CertifiedResult r = (CertifiedResult) (x[2] == null ? DAOModuleFlow.algebra99(m, m.finiteVectors, x[0], (String) x[1]) : DAOModuleFlow.algebra99(m, m.finiteVectors, x[0], (String) x[1], (String) x[2]));
            rows.add("  {\"chain\": " + q(x[1] + (x[2] == null ? "" : " > " + x[2]) + " " + x[0]) + ", \"valid\": " + r.valid() + ", \"result_hash\": " + q(r.resultHash()) + ", \"result\": " + r.json() + "}"); }
        o.append(String.join(",\n", rows)).append("\n ],\n");
        // repairs
        AvalancheResult av = avalanche(m);
        CertifiedResult adm = DAOModuleFlow.typed98(m, "fold-bifurcation-adm", v()); CertifiedResult rank = DAOModuleFlow.typed98(m, "fold-rank-theorem", v(3));
        CertifiedResult idx = (CertifiedResult) DAOModuleFlow.typed98Chain(m, vr(r(5, 1), r(-1, 2), r(1, 2), r(1, 2), r(1, 2), Rational.ONE, Rational.ZERO), "fold-kk-reduce", "fold-index-family");
        o.append(" \"repairs\": {\n  \"E28_avalanche_sha256\": ").append(q(CertifiedResult.sha256(av.json()))).append(",\n  \"E28_avalanche\": ").append(av.json())
                .append(",\n  \"E23_adm\": ").append(adm.json()).append(",\n  \"E23_rank_theorem_flow\": ").append(q(String.valueOf(rank.certificate().get("kasner_circle_spectral_flow"))))
                .append(",\n  \"E24_index_family\": ").append(idx.json()).append("\n },\n");
        o.append(" \"typed_graph_nodes\": ").append(Session99TypedGraph.nodes().size()).append(",\n \"pointer\": {\"next_task\": \"T8061\", \"next_ad\": \"AD-212\", \"ad97\": \"NOT YET\", \"ad85\": \"pending\"}\n}\n");
        try (Writer w = new OutputStreamWriter(new FileOutputStream(a[0]), StandardCharsets.UTF_8)) { w.write(o.toString()); }
        System.err.println("export_ms " + (System.currentTimeMillis() - t0));
        System.out.println("Session99Export: " + strict.status());
    }
    @SuppressWarnings("unchecked") static AvalancheResult avalanche(ConcreteMathematics m) { return (AvalancheResult) m.flow(m.finiteVectors, Collections.singletonList(vr(Rational.of(7), Rational.of(1), Rational.of(2), Rational.of(3), Rational.of(5), Rational.of(7), Rational.of(11), Rational.of(3), r(1, 10), r(1, 2)))).performAlgebraTransfer("CCDRFinitePath.fold-avalanche").collectAlgebraItems().get(0).getResult(); }
}
