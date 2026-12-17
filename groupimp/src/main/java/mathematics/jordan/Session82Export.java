package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.function.Function;

/**
 * Session 82 certificate export (T5151, T5155): evaluates every Session 82 jordan operation at each registered argument and writes the exact rows
 * (task-coded, rational entries as strings) to one JSON file. The document writer builds the Session 82 audit files from these rows; it computes no
 * mathematics itself. The exhaustive k = 4 pool screen (dstrat-orbits-82 mode 14, about five minutes) and the k = 3 degeneration closure (mode 23) run here.
 * Usage: main(outFile).
 */
public final class Session82Export {
    private Session82Export() {}
    static RationalVector v(long x) { return new RationalVector(new Rational[]{Rational.of(x)}); }
    public static void main(String[] args) throws Exception {
        String[] names = {"root-grading-82", "theta-identify-82", "dstrat-orbits-82", "tau-pairing-82", "tau-transport-82", "selector-grammar-82", "curie-selector-82", "spin-z4-anomaly-82", "family-census-82"};
        long[][] argv = {{0, 1, 2}, {0, 1}, {1, 2, 3, 4, 5, 6, 7, 8, 9, 11, 12, 13, 14, 20, 21, 22, 23}, {0, 1, 2}, {0, 1}, {0, 1, 2}, {0, 1}, {0, 1, 2}, {0, 1}};
        @SuppressWarnings("unchecked") Function<RationalVector, RationalMatrix>[] f = new Function[]{(Function<RationalVector, RationalMatrix>) Session82Roots::rootGrading82, (Function<RationalVector, RationalMatrix>) Session82Theta::thetaIdentify82,
            (Function<RationalVector, RationalMatrix>) Session82Theta::dstratOrbits82, (Function<RationalVector, RationalMatrix>) Session82Pairing::tauPairing82, (Function<RationalVector, RationalMatrix>) Session82Pairing::tauTransport82,
            (Function<RationalVector, RationalMatrix>) Session82Selector::selectorGrammar82, (Function<RationalVector, RationalMatrix>) Session82Selector::curieSelector82, (Function<RationalVector, RationalMatrix>) Session82Family::spinZ4Anomaly82,
            (Function<RationalVector, RationalMatrix>) Session82Family::familyCensus82};
        StringBuilder b = new StringBuilder("{\n \"session\": 82,\n \"generator\": \"mathematics.jordan.Session82Export (Java source of truth; rows of the registered CCDRFinitePath.*-82 operations)\",\n \"ops\": {\n");
        for (int k = 0; k < names.length; k++) { b.append("  \"").append(names[k]).append("\": {");
            for (int m = 0; m < argv[k].length; m++) { long t0 = System.currentTimeMillis(); RationalMatrix r = f[k].apply(v(argv[k][m])); b.append(m > 0 ? ", " : "").append("\"").append(argv[k][m]).append("\": {\"ms\": ").append(System.currentTimeMillis() - t0).append(", \"rows\": ").append(Session80Export.mat(r)).append("}");
                System.out.println(names[k] + " " + argv[k][m] + " " + (System.currentTimeMillis() - t0) + " ms"); }
            b.append("}").append(k + 1 < names.length ? ",\n" : "\n"); }
        b.append(" }\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "OPS_ROWS_S82.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8)); System.out.println("wrote " + p);
    }
}
