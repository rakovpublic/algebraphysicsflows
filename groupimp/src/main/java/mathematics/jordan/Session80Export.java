package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.function.Function;

/**
 * Session 80 certificate export (T4811, T4814): evaluates every Session 80 jordan operation in each mode and writes the exact rows
 * (task-coded, rational entries as strings) to one JSON file. The document writer builds STRUCTURAL_STRATIFICATION_S80.json from these rows; it computes no
 * mathematics itself. Usage: main(outFile).
 */
public final class Session80Export {
    private Session80Export() {}
    static String mat(RationalMatrix m) { StringBuilder b = new StringBuilder("["); for (int i = 0; i < m.rows(); i++) { b.append(i > 0 ? ", " : "").append("["); for (int j = 0; j < m.columns(); j++) b.append(j > 0 ? ", " : "").append('"').append(m.get(i, j)).append('"'); b.append("]"); } return b.append("]").toString(); }
    static RationalVector v(long x) { return new RationalVector(new Rational[]{Rational.of(x)}); }
    public static void main(String[] args) throws Exception {
        String[] names = {"dstrat-orbits-80", "sigma-sm-80", "selection-panel-80", "native-sources-80", "family-schema-80", "mass-bilinear-80", "projector-collapse-80"};
        int[] modes = {4, 2, 3, 3, 2, 1, 5};
        @SuppressWarnings("unchecked") Function<RationalVector, RationalMatrix>[] f = new Function[]{(Function<RationalVector, RationalMatrix>) Session80Strata::dstratOrbits80, (Function<RationalVector, RationalMatrix>) Session80Strata::sigmaSm80,
            (Function<RationalVector, RationalMatrix>) Session80Selection::selectionPanel80, (Function<RationalVector, RationalMatrix>) Session80Selection::nativeSources80, (Function<RationalVector, RationalMatrix>) Session80Family::familySchema80,
            (Function<RationalVector, RationalMatrix>) Session80Family::massBilinear80, (Function<RationalVector, RationalMatrix>) Session80Collapse::projectorCollapse80};
        StringBuilder b = new StringBuilder("{\n \"session\": 80,\n \"generator\": \"mathematics.jordan.Session80Export (Java source of truth; rows of the registered CCDRFinitePath.*-80 operations)\",\n \"ops\": {\n");
        for (int k = 0; k < names.length; k++) { b.append("  \"").append(names[k]).append("\": {");
            for (int m = 0; m < modes[k]; m++) { long t0 = System.currentTimeMillis(); RationalMatrix r = f[k].apply(v(m)); b.append(m > 0 ? ", " : "").append("\"").append(m).append("\": {\"ms\": ").append(System.currentTimeMillis() - t0).append(", \"rows\": ").append(mat(r)).append("}"); }
            b.append("}").append(k + 1 < names.length ? ",\n" : "\n"); }
        b.append(" }\n}\n");
        java.nio.file.Path p = java.nio.file.Paths.get(args.length > 0 ? args[0] : "OPS_ROWS_S80.json"); if (p.getParent() != null) java.nio.file.Files.createDirectories(p.getParent());
        java.nio.file.Files.write(p, b.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8)); System.out.println("wrote " + p);
    }
}
