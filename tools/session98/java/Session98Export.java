import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.jordan.*;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.CertifiedResult;

import java.io.*;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Session 98 evidence exporter (T7887). Everything runs through the production MathTool wiring: the three SST-98 chains (DAOModuleFlow.sst98: STRICT, SPLIT_ALL, FIXTURE), the gate
 * (DAOModuleFlow.sst98Gate) and the four algebra chains (DAOModuleFlow.algebra98). Writes one deterministic JSON document (no clock values; runtime goes to stderr).
 * Usage: java -cp target/classes:... Session98Export docs/audit/evidence/session98/evidence98.json
 */
public class Session98Export {
    static String q(String s) { StringBuilder b = new StringBuilder("\""); for (char c : s.toCharArray()) { if (c == '"' || c == '\\') b.append('\\').append(c); else if (c == '\n') b.append("\\n"); else if (c < 32) b.append(String.format("\\u%04x", (int) c)); else b.append(c); } return b.append('"').toString(); }
    public static void main(String[] a) throws Exception {
        long t0 = System.currentTimeMillis(); ConcreteMathematics m = new ConcreteMathematics(); StringBuilder o = new StringBuilder("{\n \"session\": 98,\n \"route\": \"DAOModuleFlow.sst98 / sst98Gate / algebra98 -> AlgebraFlow.performAlgebraTransfer (production ConcreteMathematics)\",\n");
        o.append(" \"algebras\": ").append(m.algebras().size()).append(",\n \"operations\": ").append(m.operations().size()).append(",\n");
        SST98Result strict = DAOModuleFlow.sst98(m, false, "sst98-arrow-certificate"), split = DAOModuleFlow.sst98(m, false, "sst98-split-all"), fx = DAOModuleFlow.sst98(m, true, "sst98-fixture-gate");
        o.append(" \"gate\": ").append(DAOModuleFlow.sst98Gate(m)).append(",\n \"sst\": {\n");
        String[] names = {"STRICT", "SPLIT_ALL", "FIXTURE"}; SST98Result[] rs = {strict, split, fx};
        for (int i = 0; i < 3; i++) { SST98Result r = rs[i]; o.append("  ").append(q(names[i])).append(": {\"status\": ").append(q(r.status())).append(", \"valid\": ").append(SST98Result.isValid(r)).append(", \"closed\": ").append(r.closedCount)
                .append(", \"terminal\": ").append(q(r.terminal)).append(", \"common_origin\": ").append(q(r.commonOrigin)).append(", \"inputs_hash_ok\": ").append(r.inputsHash.equals(r.inputs.hash())).append(", \"arrows\": [");
            for (int k = 0; k < r.arrows.size(); k++) o.append(k == 0 ? "" : ", ").append("{\"arrow\": ").append(q(r.arrows.get(k))).append(", \"op\": ").append(q(r.arrowOps.get(k))).append(", \"closed\": ").append(r.closed[k]).append(", \"fixture_input\": ").append(r.fixtureInput[k]).append(", \"status\": ").append(q(r.arrowStatus.get(k))).append("}");
            o.append("]}").append(i < 2 ? ",\n" : "\n"); }
        o.append(" },\n \"ops\": {\n"); int n = 0;
        for (SST98Inputs.Entry e : strict.inputs.entries().values()) { o.append(n++ == 0 ? "" : ",\n").append("  ").append(q(e.op)).append(": {\"result_hash\": ").append(q(e.resultHash)).append(", \"input_hash\": ").append(q(e.inputHash)).append(", \"upstream\": ").append(q(String.join(",", e.upstream))).append(", \"result\": ").append(e.result.json()).append("}"); }
        Object[][] chains = {{m.naturals, BigInteger.valueOf(3), "EquivariantIndex(Q).figure-eight-cover", "EquivariantIndex(Q).equivariant-index"}, {m.naturals, BigInteger.valueOf(3), "EquivariantBifurcation(Q).symmetric-standard-family", "EquivariantBifurcation(Q).isotropy-lattice"},
                {m.naturals, BigInteger.valueOf(3), "EquivariantBifurcation(Q).symmetric-standard-family", "EquivariantBifurcation(Q).isotypic-decomposition"}, {m.rationals, Rational.ONE, "SpectralTripleDeformation(Q).two-point-problem", "SpectralTripleDeformation(Q).deformation-cohomology"},
                {m.naturals, BigInteger.ONE, "SpectralTripleDeformation(Q).algebra-problem", "SpectralTripleDeformation(Q).hochschild-cohomology"}, {m.naturals, BigInteger.valueOf(3), "SpectralTripleDeformation(Q).algebra-problem", "SpectralTripleDeformation(Q).hochschild-cohomology"},
                {m.naturals, BigInteger.valueOf(3), "SpectralTripleDeformation(Q).representation-problem", "SpectralTripleDeformation(Q).representation-deformation"}, {m.naturals, BigInteger.valueOf(2), "ExceptionalLieRepresentation(Q).exceptional-type", "ExceptionalLieRepresentation(Q).jacobi-certificate"}};
        o.append("\n },\n \"algebra_chains\": [\n");
        for (int i = 0; i < chains.length; i++) { Object[] c = chains[i]; @SuppressWarnings({"rawtypes", "unchecked"}) CertifiedResult r = DAOModuleFlow.<Object, CertifiedResult>algebra98(m, (algebra.concrete.ConcreteAlgebra) c[0], c[1], (String) c[2], (String) c[3]);
            o.append("  {\"input\": ").append(q(String.valueOf(c[1]))).append(", \"constructor\": ").append(q((String) c[2])).append(", \"op\": ").append(q((String) c[3])).append(", \"result_hash\": ").append(q(r.resultHash())).append(", \"result\": ").append(r.json()).append("}").append(i < chains.length - 1 ? ",\n" : "\n"); }
        o.append(" ]\n}\n");
        try (Writer w = new OutputStreamWriter(new FileOutputStream(a[0]), StandardCharsets.UTF_8)) { w.write(o.toString()); }
        System.err.println("export_ms " + (System.currentTimeMillis() - t0)); System.err.println("e8_classification_ms " + ExceptionalLieAlgorithms.LAST_RUN_MS);
        System.out.println("Session98Export: " + strict.status());
    }
}
