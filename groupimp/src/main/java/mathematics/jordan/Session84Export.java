package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

/**
 * Session 84 certificate export (T5493): evaluates every Session 84 operation (jordan and topology) at each registered argument and writes the exact rows
 * (task-coded, rational entries as strings) to one JSON file. The document writer builds the Session 84 audit files from these rows and from the typed graph v19 JSON;
 * it computes no mathematics itself. Usage: main(outFile).
 */
public final class Session84Export {
    private Session84Export() {}
    interface Op { RationalMatrix run(long[] a); }
    static RationalVector v(long... x) { Rational[] r = new Rational[x.length]; for (int i = 0; i < x.length; i++) r[i] = Rational.of(x[i]); return new RationalVector(r); }
    static Rational[] q(long... x) { Rational[] r = new Rational[x.length]; for (int i = 0; i < x.length; i++) r[i] = Rational.of(x[i]); return r; }
    public static void main(String[] args) throws Exception {
        Object[][] ops = {
            {"plucker-84", (Op) a -> Session84Selection.plucker84(v(a)), new long[][]{{0}}},
            {"clique-84", (Op) a -> Session84Selection.clique84(v(a)), new long[][]{{0}, {1}}},
            {"triangle-84", (Op) a -> Session84Selection.triangle84(v(a)), new long[][]{{0}}},
            {"cech-84", (Op) a -> Session84Selection.cech84(v(a)), new long[][]{{0}}},
            {"groebner-84", (Op) a -> Session84Selection.groebner84(v(a)), new long[][]{{0}}},
            {"functional-search-84", (Op) a -> Session84Selection.functionalSearch84(v(a)), new long[][]{{0}}},
            {"hm-weight-84", (Op) a -> Session84Selection.hmWeight84(v(a)), new long[][]{{0}, {1}}},
            {"kempf-ness-84", (Op) a -> Session84Selection.kempfNess84(v(a)), new long[][]{{0}, {1}}},
            {"deform-star-84", (Op) a -> Session84Selection.deformStar84(v(a)), new long[][]{{0}}},
            {"extremal-84", (Op) a -> Session84Selection.extremal84(v(a)), new long[][]{{0}, {1}}},
            {"jordan-pair-84", (Op) a -> Session84Selection.jordanPair84(v(a)), new long[][]{{0}}},
            {"peirce-84", (Op) a -> Session84Selection.peirce84(v(a)), new long[][]{{0}}},
            {"tripotent-star-84", (Op) a -> Session84Selection.tripotentStar84(v(a)), new long[][]{{0}}},
            {"theta-frame-84", (Op) a -> Session84Family.thetaFrame84(v(a)), new long[][]{{0}, {1}}},
            {"e8-branch-84", (Op) a -> Session84Family.e8Branch84(v(a)), new long[][]{{0}}},
            {"commutant-84", (Op) a -> Session84Family.commutant84(v(a)), new long[][]{{0}}},
            {"carrier-search-84", (Op) a -> Session84Family.carrierSearch84(v(a)), new long[][]{{0}}},
            {"index-84", (Op) a -> Session84Family.index84(v(a)), new long[][]{{0}}},
            {"census-84", (Op) a -> Session84Family.census84(v(a)), new long[][]{{0}, {1}}},
            {"clifford-carrier-84", (Op) a -> Session84Fields.cliffordCarrier84(v(a)), new long[][]{{0}}},
            {"deform-labels-84", (Op) a -> Session84Fields.deformLabels84(v(a)), new long[][]{{0}}},
            {"unipotent-transport-84", (Op) a -> Session84Fields.unipotentTransport84(v(a)), new long[][]{{0}}},
            {"holonomy-84", (Op) a -> Session84Fields.holonomy84(v(a)), new long[][]{{0}}},
            {"yukawa-clifford-84", (Op) a -> Session84Fields.yukawaClifford84(v(a)), new long[][]{{0}}},
            {"chevalley-84", (Op) a -> Session84Chevalley.chevalley84(v(a)), new long[][]{{0}, {1}}},
            {"theta-char-84", (Op) a -> Session84Chevalley.thetaChar84(v(a)), new long[][]{{1}, {2}, {3}, {4}}},
            {"theta-z5-84", (Op) a -> Session84Chevalley.thetaZ584(v(a)), new long[][]{{0}, {1}}},
            {"gate-v19-84", (Op) a -> mathematics.topology.Session84TypedGraph.typedGraph84(q(a)), new long[][]{{0, 0}, {0, 1}, {0, 2}, {1, 0}, {1, 1}, {1, 2}, {2, 0}}},
            {"struct-matrix-84", (Op) a -> mathematics.topology.Session84StructGate.struct84Matrix(q(a)), new long[][]{{0}, {1}, {2}, {3}, {4}, {5}, {6}, {7}}},
            {"ledger-84", (Op) a -> mathematics.topology.Session84StructGate.ledger84(q(a)), new long[][]{{0}, {1}, {2}}},
            {"sst84-certificate-84", (Op) a -> mathematics.topology.Session84StructGate.sst84Certificate(q(a)), new long[][]{{0}}},
            {"premise-classes-84", (Op) a -> mathematics.topology.Session84Premises.premiseClasses84(q(a)), new long[][]{{0}, {1}}}};
        StringBuilder b = new StringBuilder("{\n \"session\": 84,\n \"generator\": \"mathematics.jordan.Session84Export (Java source of truth; rows of the registered CCDRFinitePath.*-84 operations)\",\n \"ops\": {\n");
        for (int k = 0; k < ops.length; k++) { String name = (String) ops[k][0]; Op f = (Op) ops[k][1]; long[][] argv = (long[][]) ops[k][2]; b.append("  \"").append(name).append("\": {");
            for (int m = 0; m < argv.length; m++) { long t0 = System.currentTimeMillis(); RationalMatrix r = f.run(argv[m]); StringBuilder key = new StringBuilder(); for (int j = 0; j < argv[m].length; j++) key.append(j > 0 ? "," : "").append(argv[m][j]);
                b.append(m > 0 ? ", " : "").append("\"").append(key).append("\": {\"ms\": ").append(System.currentTimeMillis() - t0).append(", \"rows\": ").append(Session80Export.mat(r)).append("}");
                System.out.println(name + " " + key + " " + (System.currentTimeMillis() - t0) + " ms"); }
            b.append("}").append(k + 1 < ops.length ? ",\n" : "\n"); }
        b.append(" }\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "OPS_ROWS_S84.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8)); System.out.println("wrote " + p);
    }
}
