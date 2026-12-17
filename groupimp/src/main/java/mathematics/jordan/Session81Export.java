package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.function.Function;

/**
 * Session 81 certificate export (T4986, T4990): evaluates every Session 81 jordan operation at each registered argument and writes the exact rows
 * (task-coded, rational entries as strings) to one JSON file. The document writer builds the Session 81 audit JSON files from these rows; it computes no
 * mathematics itself. Usage: main(outFile).
 */
public final class Session81Export {
    private Session81Export() {}
    static RationalVector v(long x) { return new RationalVector(new Rational[]{Rational.of(x)}); }
    public static void main(String[] args) throws Exception {
        String[] names = {"annihilator-81", "ca-a3-81", "ca-sigma-81", "clifford-fold-81", "native-map-81", "dstrat-remainder-81", "finite-index-81", "lattice-index-81", "family-index-81", "sedenion-s3-81", "family-screens-81"};
        long[][] argv = {{0, 1, 2}, {0, 1, 2, 3, 4}, {0, 1}, {0, 1, 2, 3}, {0, 1}, {0, 1, 2, 3}, {0, 1}, {4, 6}, {0, 1, 2, 3, 4}, {0, 1, 2, 3, 4, 5}, {0, 1}};
        @SuppressWarnings("unchecked") Function<RationalVector, RationalMatrix>[] f = new Function[]{(Function<RationalVector, RationalMatrix>) Session81Annihilator::annihilator81, (Function<RationalVector, RationalMatrix>) Session81Annihilator::caA381,
            (Function<RationalVector, RationalMatrix>) Session81Annihilator::caSigma81, (Function<RationalVector, RationalMatrix>) Session81Fold::cliffordFold81, (Function<RationalVector, RationalMatrix>) Session81Fold::nativeMap81,
            (Function<RationalVector, RationalMatrix>) Session81Strata::dstratRemainder81, (Function<RationalVector, RationalMatrix>) Session81Index::finiteIndex81, (Function<RationalVector, RationalMatrix>) Session81Index::latticeIndex81,
            (Function<RationalVector, RationalMatrix>) Session81Index::familyIndex81, (Function<RationalVector, RationalMatrix>) Session81Sedenion::sedenionS381, (Function<RationalVector, RationalMatrix>) Session81Screens::familyScreens81};
        StringBuilder b = new StringBuilder("{\n \"session\": 81,\n \"generator\": \"mathematics.jordan.Session81Export (Java source of truth; rows of the registered CCDRFinitePath.*-81 operations)\",\n \"ops\": {\n");
        for (int k = 0; k < names.length; k++) { b.append("  \"").append(names[k]).append("\": {");
            for (int m = 0; m < argv[k].length; m++) { long t0 = System.currentTimeMillis(); RationalMatrix r = f[k].apply(v(argv[k][m])); b.append(m > 0 ? ", " : "").append("\"").append(argv[k][m]).append("\": {\"ms\": ").append(System.currentTimeMillis() - t0).append(", \"rows\": ").append(Session80Export.mat(r)).append("}");
                System.out.println(names[k] + " " + argv[k][m] + " " + (System.currentTimeMillis() - t0) + " ms"); }
            b.append("}").append(k + 1 < names.length ? ",\n" : "\n"); }
        b.append(" }\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "OPS_ROWS_S81.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8)); System.out.println("wrote " + p);
    }
}
