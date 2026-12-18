package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

/**
 * Session 83 certificate export (T5326-T5330): evaluates every Session 83 operation (jordan and topology) at each registered argument and writes the exact rows
 * (task-coded, rational entries as strings) to one JSON file. The document writer builds the Session 83 audit files from these rows and from the typed graph v18 JSON;
 * it computes no mathematics itself. Usage: main(outFile).
 */
public final class Session83Export {
    private Session83Export() {}
    interface Op { RationalMatrix run(long[] a); }
    static RationalVector v(long... x) { Rational[] r = new Rational[x.length]; for (int i = 0; i < x.length; i++) r[i] = Rational.of(x[i]); return new RationalVector(r); }
    static Rational[] q(long... x) { Rational[] r = new Rational[x.length]; for (int i = 0; i < x.length; i++) r[i] = Rational.of(x[i]); return r; }
    public static void main(String[] args) throws Exception {
        Object[][] ops = {
            {"universe-u83-finite-83", (Op) a -> Session83Universe.universeU83Finite83(v(a)), new long[][]{{0}, {1}, {2}, {3}, {4}, {5}}},
            {"sigma-summand-83", (Op) a -> Session83Geometry.sigmaSummand83(v(a)), new long[][]{{0}, {1}, {2}, {3}, {4}}},
            {"fold-reflect-83", (Op) a -> Session83Geometry.foldReflect83(v(a)), new long[][]{{0}}},
            {"fold-pair-83", (Op) a -> Session83Geometry.foldPair83(v(a)), new long[][]{{0}, {1}, {2}, {3}}},
            {"fold-star-83", (Op) a -> Session83Geometry.foldStar83(v(a)), new long[][]{{0}}},
            {"dictionary-search-83", (Op) a -> Session83Geometry.dictionarySearch83(v(a)), new long[][]{{0}}},
            {"chr-reading-83", (Op) a -> Session83Geometry.chrReading83(v(a)), new long[][]{{0}}},
            {"gfam-grammar-83", (Op) a -> Session83Family.gfamGrammar83(v(a)), new long[][]{{0}, {1}, {2}, {3}, {4}}},
            {"family-census-83", (Op) a -> Session83Family.familyCensus83(v(a)), new long[][]{{0}, {1}, {2}}},
            {"theta-character-83", (Op) a -> Session83Theta.thetaCharacter83(v(a)), new long[][]{{0}, {1}}},
            {"theta-characteristic-83", (Op) a -> Session83Theta.thetaCharacteristic83(v(a)), new long[][]{{0}}},
            {"typed-graph-83", (Op) a -> mathematics.topology.Session83TypedGraph.typedGraph83(q(a)), new long[][]{{0, 0}, {0, 1}, {0, 2}, {1, 0}, {1, 1}, {1, 2}, {2, 0}}},
            {"struct-gate-83", (Op) a -> mathematics.topology.Session83StructGate.struct83Gate(q(a)), new long[][]{{0}, {1}, {2}, {3}, {4}, {5}, {6}, {7}, {8}, {9}}},
            {"ledger-83", (Op) a -> mathematics.topology.Session83StructGate.ledger83(q(a)), new long[][]{{0}, {1}, {2}}},
            {"sst83-certificate-83", (Op) a -> mathematics.topology.Session83StructGate.sst83Certificate(q(a)), new long[][]{{0}}},
            {"premise-classes-83", (Op) a -> mathematics.topology.Session83Premises.premiseClasses83(q(a)), new long[][]{{0}, {1}}}};
        StringBuilder b = new StringBuilder("{\n \"session\": 83,\n \"generator\": \"mathematics.jordan.Session83Export (Java source of truth; rows of the registered CCDRFinitePath.*-83 operations)\",\n \"ops\": {\n");
        for (int k = 0; k < ops.length; k++) { String name = (String) ops[k][0]; Op f = (Op) ops[k][1]; long[][] argv = (long[][]) ops[k][2]; b.append("  \"").append(name).append("\": {");
            for (int m = 0; m < argv.length; m++) { long t0 = System.currentTimeMillis(); RationalMatrix r = f.run(argv[m]); StringBuilder key = new StringBuilder(); for (int j = 0; j < argv[m].length; j++) key.append(j > 0 ? "," : "").append(argv[m][j]);
                b.append(m > 0 ? ", " : "").append("\"").append(key).append("\": {\"ms\": ").append(System.currentTimeMillis() - t0).append(", \"rows\": ").append(Session80Export.mat(r)).append("}");
                System.out.println(name + " " + key + " " + (System.currentTimeMillis() - t0) + " ms"); }
            b.append("}").append(k + 1 < ops.length ? ",\n" : "\n"); }
        b.append(" }\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "OPS_ROWS_S83.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8)); System.out.println("wrote " + p);
    }
}
