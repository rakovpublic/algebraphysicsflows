package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

/**
 * Session 85 certificate export (T5665): evaluates every Session 85 operation (jordan and topology) at each registered argument and writes the exact rows
 * (task-coded, rational entries as strings) to one JSON file. The document writer builds the Session 85 audit files from these rows and from the typed graph v20 JSON;
 * it computes no mathematics itself. Usage: main(outFile).
 */
public final class Session85Export {
    private Session85Export() {}
    interface Op { RationalMatrix run(long[] a); }
    static RationalVector v(long... x) { Rational[] r = new Rational[x.length]; for (int i = 0; i < x.length; i++) r[i] = Rational.of(x[i]); return new RationalVector(r); }
    static Rational[] q(long... x) { Rational[] r = new Rational[x.length]; for (int i = 0; i < x.length; i++) r[i] = Rational.of(x[i]); return r; }
    static final long[][] Z = {{0}};
    public static Object[][] ops() { return new Object[][]{
            {"transition-state-85", (Op) a -> Session85Transition.transitionState85(v(a)), new long[][]{{0}, {1, 3, 2, 2, 2}, {1, 3, 1, 4, 4}}},
            {"trigger-85", (Op) a -> Session85Transition.trigger85(v(a)), Z},
            {"selector-85", (Op) a -> Session85Transition.selector85(v(a)), new long[][]{{0}, {1}, {2}}},
            {"eigmult-85", (Op) a -> Session85Transition.eigmult85(v(a)), new long[][]{{0}, {1, 2, 1, 0, 0, 1}}},
            {"iso-box-85", (Op) a -> Session85Transition.isoBox85(v(a)), new long[][]{{1, 3, 1, 2, 100}, {2}, {3}, {4}}},
            {"retrigger-85", (Op) a -> Session85Transition.retrigger85(v(a)), new long[][]{{0}, {1, 1, 1, 1, 10, 3, 1, 2, 3}}},
            {"successor-85", (Op) a -> Session85Transition.successor85(v(a)), Z},
            {"collapse-glue-85", (Op) a -> Session85Transition.collapseGlue85(v(a)), Z},
            {"foldlink-85", (Op) a -> Session85Transition.foldlink85(v(a)), Z},
            {"stream-t-terminal-85", (Op) a -> Session85Transition.streamTTerminal85(v(a)), Z},
            {"u85cx-85", (Op) a -> Session85Selection.u85cx(v(a)), Z},
            {"moment-map-85", (Op) a -> Session85Selection.momentMap85(v(a)), Z},
            {"scheme-incidence-85", (Op) a -> Session85Selection.schemeIncidence85(v(a)), Z},
            {"derived-tor-85", (Op) a -> Session85Selection.derivedTor85(v(a)), Z},
            {"derived-descent-85", (Op) a -> Session85Selection.derivedDescent85(v(a)), Z},
            {"weights-85", (Op) a -> Session85Matter.weights85(v(a)), Z},
            {"tannaka-85", (Op) a -> Session85Matter.tannaka85(v(a)), Z},
            {"quiver-85", (Op) a -> Session85Matter.quiver85(v(a)), Z},
            {"ktheory-85", (Op) a -> Session85Matter.ktheory85(v(a)), Z},
            {"specseq-85", (Op) a -> Session85Matter.specseq85(v(a)), Z},
            {"iso-carrier-85", (Op) a -> Session85Matter.isoCarrier85(v(a)), Z},
            {"census-85", (Op) a -> Session85Matter.census85(v(a)), Z},
            {"bundle-85", (Op) a -> Session85Gauge.bundle85(v(a)), Z},
            {"holonomy-cx-85", (Op) a -> Session85Gauge.holonomy85(v(a)), Z},
            {"chern-weil-85", (Op) a -> Session85Gauge.chernWeil85(v(a)), Z},
            {"selb-derived-85", (Op) a -> Session85Gauge.selbDerived85(v(a)), Z},
            {"gauge-terminal-85", (Op) a -> Session85Gauge.gaugeTerminal85(v(a)), Z},
            {"theta-k4-85", (Op) a -> Session85DStrat.thetaK485(v(a)), Z},
            {"theta-z5-weyl-85", (Op) a -> Session85DStrat.thetaZ5Weyl85(v(a)), Z},
            {"gate-v20-85", (Op) a -> mathematics.topology.Session85TypedGraph.typedGraph85(q(a)), new long[][]{{0, 0}, {0, 1}, {0, 2}, {1, 0}, {1, 1}, {1, 2}, {2, 0}}},
            {"struct-matrix-85", (Op) a -> mathematics.topology.Session85StructGate.struct85Matrix(q(a)), new long[][]{{0}, {1}, {2}, {3}, {4}, {5}, {6}, {7}}},
            {"ledger-85", (Op) a -> mathematics.topology.Session85StructGate.ledger85(q(a)), new long[][]{{0}, {1}, {2}}},
            {"sst85-certificate-85", (Op) a -> mathematics.topology.Session85StructGate.sst85Certificate(q(a)), new long[][]{{0}}},
            {"formal-export-85", (Op) a -> formalExport85(v(a)), Z},
            {"premise-classes-85", (Op) a -> mathematics.topology.Session85Premises.premiseClasses85(q(a)), new long[][]{{0}, {1}}}}; }

    /** export-session85 (T5664): the export table itself as rows [5664, op index, #argument sets]; evaluates nothing. Takes [] or [0]. */
    public static RationalMatrix exportSession85(RationalVector v) {
        Session85Base.noArg(Session85Base.ints(v, "export-session85 takes [] or [0]"), "export-session85"); Session69Certificates.Table t = Session85Base.table(); Object[][] o = ops();
        for (int k = 0; k < o.length; k++) t.row(5664, k, ((long[][]) o[k][2]).length); t.row(15664, o.length); return t.matrix(); }
    /**
     * formal-export-85 (T5656-T5659): the decidable statements emitted to formal/session85 as rows, computed here and re-checked by the Lean sources.
     * 5657: Pluecker relation p12 p34 - p13 p24 + p14 p23 on the decomposable u = a ^ b for a, b over the integer grid {-1,0,1}^5 (value, which must be 0).
     * 5658: det of the Bourbaki Cartan matrices of D5 and E8 (4 and 1). 5659: trigger witnesses (Sum 1/l = 3/2), codimension m(m+1)/2 - 1 for m = 1..6,
     * and the d = 3 box criterion: for 1 &lt;= l1 &lt;= l2 &lt;= l3 &lt;= 4 the sign of l2^2 - l1 l3 and the bitmask of the argmin of I2^2(fold a) = 4 (l_i + l_j)^2 / (l_i l_j).
     */
    public static RationalMatrix formalExport85(RationalVector v) {
        Session85Base.noArg(Session85Base.ints(v, "formal-export-85 takes [] or [0]"), "formal-export-85"); Session69Certificates.Table t = Session85Base.table();
        long bad = 0, n = 0; int[] g = {-1, 0, 1};
        for (int x = 0; x < 243; x++) for (int y = 0; y < 243; y++) { long[] a = new long[5], b = new long[5]; int xx = x, yy = y; for (int i = 0; i < 5; i++) { a[i] = g[xx % 3]; b[i] = g[yy % 3]; xx /= 3; yy /= 3; }
            long[][] p = new long[5][5]; for (int i = 0; i < 5; i++) for (int j = 0; j < 5; j++) p[i][j] = a[i] * b[j] - a[j] * b[i];
            long val = p[0][1] * p[2][3] - p[0][2] * p[1][3] + p[0][3] * p[1][2]; n++; if (val != 0) bad++; }
        t.row(5657, n, bad);
        Rational[][] d5 = Session85Base.zeros(5, 5), e8 = Session85Base.zeros(8, 8); for (int i = 0; i < 5; i++) d5[i][i] = Rational.of(2); for (int i = 0; i < 8; i++) e8[i][i] = Rational.of(2);
        for (int[] e : new int[][]{{0, 1}, {1, 2}, {2, 3}, {2, 4}}) { d5[e[0]][e[1]] = Rational.of(-1); d5[e[1]][e[0]] = Rational.of(-1); }
        for (int[] e : new int[][]{{0, 2}, {2, 3}, {3, 4}, {4, 5}, {5, 6}, {6, 7}, {1, 3}}) { e8[e[0]][e[1]] = Rational.of(-1); e8[e[1]][e[0]] = Rational.of(-1); }
        t.row(5658, 5, new RationalMatrix(d5).determinant()); t.row(5658, 8, new RationalMatrix(e8).determinant());
        long[][] w = {{2, 2, 2}, {1, 4, 4}, {1, 3, 6}}; for (long[] l : w) t.row(5659, 0, l[0], l[1], l[2], Rational.of(1, l[0]).add(Rational.of(1, l[1])).add(Rational.of(1, l[2])));
        t.row(5659, 0, Rational.of(3, 2), Rational.of(3, 2), 6, Rational.of(2, 3).add(Rational.of(2, 3)).add(Rational.of(1, 6)));
        for (long m = 1; m <= 6; m++) t.row(5659, 1, m, m * (m + 1) / 2 - 1);
        for (long l1 = 1; l1 <= 4; l1++) for (long l2 = l1; l2 <= 4; l2++) for (long l3 = l2; l3 <= 4; l3++) { long[] l = {l1, l2, l3}; Rational[] f = new Rational[3]; Rational min = null;
            for (int a = 0; a < 3; a++) { long li = l[(a + 1) % 3], lj = l[(a + 2) % 3]; f[a] = Rational.of(4 * (li + lj) * (li + lj), li * lj); if (min == null || f[a].compareTo(min) < 0) min = f[a]; }
            long mask = 0; for (int a = 0; a < 3; a++) if (f[a].equals(min)) mask |= 1L << a; t.row(5659, 2, l1, l2, l3, Long.signum(l2 * l2 - l1 * l3), mask); }
        return t.matrix(); }
    public static void main(String[] args) throws Exception {
        Object[][] ops = ops(); StringBuilder b = new StringBuilder("{\n \"session\": 85,\n \"generator\": \"mathematics.jordan.Session85Export (Java source of truth; rows of the registered CCDRFinitePath.*-85 operations)\",\n \"ops\": {\n");
        for (int k = 0; k < ops.length; k++) { String name = (String) ops[k][0]; Op f = (Op) ops[k][1]; long[][] argv = (long[][]) ops[k][2]; b.append("  \"").append(name).append("\": {");
            for (int m = 0; m < argv.length; m++) { long t0 = System.currentTimeMillis(); RationalMatrix r = f.run(argv[m]); StringBuilder key = new StringBuilder(); for (int j = 0; j < argv[m].length; j++) key.append(j > 0 ? "," : "").append(argv[m][j]);
                b.append(m > 0 ? ", " : "").append("\"").append(key).append("\": {\"ms\": ").append(System.currentTimeMillis() - t0).append(", \"rows\": ").append(Session80Export.mat(r)).append("}");
                System.out.println(name + " " + key + " " + (System.currentTimeMillis() - t0) + " ms"); }
            b.append("}").append(k + 1 < ops.length ? ",\n" : "\n"); }
        b.append(" }\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "OPS_ROWS_S85.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8)); System.out.println("wrote " + p);
    }
}
