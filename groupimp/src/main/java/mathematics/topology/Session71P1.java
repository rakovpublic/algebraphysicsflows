package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

import static mathematics.numbers.Rational.ONE;
import static mathematics.numbers.Rational.ZERO;

/**
 * Session 71 Block E (P1): exact Collatz-Wielandt certification of u*(m) = lambda_max(A_m)^(1/3) for the stacked kernel matrices A_m of
 * Session 67 (symmetric, entrywise nonnegative, connected support), which removes the S70 NUMERICAL branch of m2Decision70 for m = 6, 7;
 * and the P1 Dirac-stack profile/cache runner (T3141-T3142), a command-line tool that runs outside surefire.
 */
public final class Session71P1 {
    private Session71P1() {}
    static Rational R(long v) { return Rational.of(v); }
    static Rational fl(boolean b) { return b ? ONE : ZERO; }

    /**
     * T3143-T3144 ({@code CCDRFinitePath.mtwo-certificate-71}). Input [m, c] (1 &lt;= m &lt;= 7, c &gt; 1 rational). For A = A_m (Session 67 kernel of the
     * Session 64 stacked transfer matrix) and a positive rational vector x (rounded power-iteration vector of A + I), the Collatz-Wielandt bounds
     * min_i (Ax)_i / x_i &lt;= lambda_max(A) &lt;= max_i (Ax)_i / x_i hold exactly for symmetric nonnegative A. Rows:
     * <pre>
     * 3143: [m, size s, flag(A symmetric), flag(A entrywise nonnegative), #connected components of the support graph, flag(x &gt; 0)]
     * 3143: [lower bound L, upper bound U (exact rationals), p = rational lower cube root of L, q = rational upper cube root of U, flag(p^3 &lt;= L), flag(q^3 &gt;= U)]
     * 3144: [u_m = c q, flag(u_m^3 &gt; U, hence u_m^3 I - A positive definite), flag(p^3 &lt; L, hence p^3 I - A not positive semidefinite), width U - L as a decimal]
     * </pre>
     */
    public static RationalMatrix mtwoCertificate71(Rational[] in) { return Session60P1Derivation.memo("mtwoCertificate71", in, () -> mtwoCertificate71Impl(in)); }
    static RationalMatrix mtwoCertificate71Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [m, c]"); if (!in[0].denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("m must be an integer");
        int m = in[0].numerator().intValueExact(); if (m < 1 || m > 7) throw MathFailure.invalid("1 <= m <= 7"); Rational c = in[1]; if (c.compareTo(ONE) <= 0) throw MathFailure.invalid("c > 1");
        return certificate(m, c, 3143, 3144);
    }
    /** The Collatz-Wielandt certificate for A_m (shared by mtwo-certificate-71 and Session 72's mtwo-certificate-72; ta/tb = row task ids). */
    static RationalMatrix certificate(int m, Rational c, long ta, long tb) {
        Session64Derivation.TM t = Session64Derivation.stacked(m); Rational[][] A = Session67Derivation.kernelA(t); int s = A.length;
        boolean sym = true, nonneg = true; for (int i = 0; i < s; i++) for (int j = 0; j < s; j++) { if (!A[i][j].equals(A[j][i])) sym = false; if (A[i][j].signum() < 0) nonneg = false; }
        int comps = components(A);
        // sparse rows
        List<int[]> idx = new ArrayList<>(); List<Rational[]> val = new ArrayList<>();
        for (int i = 0; i < s; i++) { List<Integer> ci = new ArrayList<>(); List<Rational> cv = new ArrayList<>(); for (int j = 0; j < s; j++) if (A[i][j].signum() != 0) { ci.add(j); cv.add(A[i][j]); } idx.add(ci.stream().mapToInt(Integer::intValue).toArray()); val.add(cv.toArray(new Rational[0])); }
        double[] v = new double[s]; Arrays.fill(v, 1.0);
        for (int it = 0; it < 20000; it++) { double[] w = new double[s]; double nrm = 0; for (int i = 0; i < s; i++) { double acc = v[i]; int[] ci = idx.get(i); Rational[] cv = val.get(i); for (int k = 0; k < ci.length; k++) acc += dbl(cv[k]) * v[ci[k]]; w[i] = acc; nrm = Math.max(nrm, Math.abs(acc)); } for (int i = 0; i < s; i++) w[i] /= nrm; v = w; }
        long scale = 1000000000000L; Rational[] x = new Rational[s]; boolean pos = true; for (int i = 0; i < s; i++) { long k = Math.round(v[i] * scale); if (k <= 0) { pos = false; k = 1; } x[i] = Rational.of(k, scale); }
        Rational lo = null, hi = null;
        for (int i = 0; i < s; i++) { Rational acc = ZERO; int[] ci = idx.get(i); Rational[] cv = val.get(i); for (int k = 0; k < ci.length; k++) acc = acc.add(cv[k].multiply(x[ci[k]])); Rational r = acc.divide(x[i]); if (lo == null || r.compareTo(lo) < 0) lo = r; if (hi == null || r.compareTo(hi) > 0) hi = r; }
        Rational p = Session68Derivation.cbrtLower(lo), q = Session68Derivation.cbrtUpper(hi), um = c.multiply(q);
        List<Rational[]> out = new ArrayList<>();
        out.add(Session60P1Derivation.row(R(ta), R(m), R(s), fl(sym), fl(nonneg), R(comps), fl(pos)));
        out.add(Session60P1Derivation.row(R(ta), lo, hi, p, q, fl(p.pow(3).compareTo(lo) <= 0), fl(q.pow(3).compareTo(hi) >= 0)));
        boolean certified = sym && nonneg && pos;
        out.add(Session60P1Derivation.row(R(tb), um, fl(certified && um.pow(3).compareTo(hi) > 0), fl(certified && p.pow(3).compareTo(lo) < 0), Session67Part2Derivation.dec(dbl(hi.subtract(lo)))));
        return Session60P1Derivation.rows(out);
    }
    static double dbl(Rational r) { return new java.math.BigDecimal(r.numerator()).divide(new java.math.BigDecimal(r.denominator()), java.math.MathContext.DECIMAL64).doubleValue(); }
    static int components(Rational[][] A) { int n = A.length; int[] comp = new int[n]; Arrays.fill(comp, -1); int c = 0;
        for (int s = 0; s < n; s++) if (comp[s] < 0) { Deque<Integer> st = new ArrayDeque<>(); st.push(s); comp[s] = c; while (!st.isEmpty()) { int u = st.pop(); for (int w = 0; w < n; w++) if (comp[w] < 0 && (A[u][w].signum() != 0 || A[w][u].signum() != 0)) { comp[w] = c; st.push(w); } } c++; }
        return c; }

    // ------------------------------------------------------------------ T3141-T3142: P1 Dirac-stack profile and cache (command-line tool, outside surefire)
    interface Op { RationalMatrix run(Rational[] in); }
    static final class Entry { final String name; final Rational[] in; final Op op; Entry(String n, Op o, Rational... in) { name = n; op = o; this.in = in; } }
    static List<Entry> stack() {
        Rational a = Rational.of(3, 4);
        return Arrays.asList(
            new Entry("spinTransport63", Session63Derivation::spinTransport63, a),
            new Entry("combinedCarrier63", Session63Derivation::combinedCarrier63, R(5), a),   // fixed after the official S71 run (which passed [5] and failed with "Supply [face, alpha]"); re-run in S72
            new Entry("speciesPolarisation67", Session67Derivation::speciesPolarisation67, a),
            new Entry("productTriple67", Session67Derivation::productTriple67, R(5), a, R(3), R(1)),
            new Entry("majoranaProduct67", Session67Part2Derivation::majoranaProduct67, R(5), a, R(1)),
            new Entry("localGauge68", Session68Part2Derivation::localGauge68, R(1), R(4)),
            new Entry("familyCommutant68", Session68Part2Derivation::familyCommutant68, R(5), a, R(0)));
    }
    /** Canonical text of a matrix (rows of exact rationals, tab-separated) and its SHA-256. */
    public static String canonical(RationalMatrix m) { StringBuilder b = new StringBuilder(); for (int i = 0; i < m.rows(); i++) { for (int j = 0; j < m.columns(); j++) { if (j > 0) b.append('\t'); b.append(m.get(i, j)); } b.append('\n'); } return b.toString(); }
    public static String sha256(String s) { try { MessageDigest d = MessageDigest.getInstance("SHA-256"); StringBuilder h = new StringBuilder(); for (byte x : d.digest(s.getBytes(StandardCharsets.UTF_8))) h.append(String.format("%02x", x)); return h.toString(); } catch (Exception e) { throw new IllegalStateException(e); } }

    /**
     * Usage: {@code java -cp <classpath> mathematics.topology.Session71P1 <cache-dir> [budget-seconds]}. Runs every stack operation once (profile: wall time,
     * peak used heap sampled every 50 ms, result size), writes the result to {@code <cache-dir>/<op>__<input>.tsv} and a {@code manifest.tsv} with the SHA-256
     * of each result. Operations already in the cache with a matching hash are reused (cache hit), so later sessions do not recompute them.
     */
    public static void main(String[] args) throws Exception {
        if (args.length < 1) { System.err.println("usage: Session71P1 <cache-dir> [budget-seconds]"); System.exit(2); }
        Path dir = Paths.get(args[0]); Files.createDirectories(dir); long budget = args.length > 1 ? Long.parseLong(args[1]) : 1800; long start = System.nanoTime();
        Map<String, String> manifest = new LinkedHashMap<>(); Path mf = dir.resolve("manifest.tsv");
        if (Files.exists(mf)) for (String line : Files.readAllLines(mf)) { if (line.startsWith("#") || line.isEmpty()) continue; String[] f = line.split("\t"); if (f.length >= 3) manifest.put(f[0], f[2]); }
        List<String> report = new ArrayList<>(); report.add("# op\tinput\tsha256\trows\tcolumns\tseconds\tpeak_used_MB\tstatus");
        for (Entry e : stack()) {
            String key = e.name + "__" + Arrays.toString(e.in).replaceAll("[\\[\\] ]", "").replace('/', '_').replace(',', '_');
            Path f = dir.resolve(key + ".tsv");
            if (Files.exists(f) && manifest.containsKey(e.name + "\t" + Arrays.toString(e.in)) ) { String txt = new String(Files.readAllBytes(f), StandardCharsets.UTF_8); String h = sha256(txt);
                String status = h.equals(manifest.get(e.name + "\t" + Arrays.toString(e.in))) ? "CACHE_HIT" : "CACHE_HASH_MISMATCH"; report.add(e.name + "\t" + Arrays.toString(e.in) + "\t" + h + "\t-\t-\t0\t0\t" + status); System.out.println(report.get(report.size() - 1)); continue; }
            if ((System.nanoTime() - start) / 1e9 > budget) { report.add(e.name + "\t" + Arrays.toString(e.in) + "\t-\t-\t-\t-\t-\tSKIPPED_BUDGET"); continue; }
            final long[] peak = {0}; final boolean[] done = {false}; Runtime rt = Runtime.getRuntime();
            Thread mon = new Thread(() -> { while (!done[0]) { peak[0] = Math.max(peak[0], rt.totalMemory() - rt.freeMemory()); try { Thread.sleep(50); } catch (InterruptedException ie) { return; } } }); mon.setDaemon(true); mon.start();
            long t0 = System.nanoTime(); String status = "OK"; RationalMatrix m = null;
            try { m = e.op.run(e.in); } catch (Throwable ex) { status = "FAILED:" + ex.getClass().getSimpleName() + ":" + String.valueOf(ex.getMessage()).replace('\t', ' '); }
            double sec = (System.nanoTime() - t0) / 1e9; done[0] = true; mon.join();
            if (m != null) { String txt = canonical(m); String h = sha256(txt); Files.write(f, txt.getBytes(StandardCharsets.UTF_8)); manifest.put(e.name + "\t" + Arrays.toString(e.in), h);
                report.add(e.name + "\t" + Arrays.toString(e.in) + "\t" + h + "\t" + m.rows() + "\t" + m.columns() + "\t" + String.format(Locale.ROOT, "%.2f", sec) + "\t" + (peak[0] >> 20) + "\t" + status); }
            else report.add(e.name + "\t" + Arrays.toString(e.in) + "\t-\t-\t-\t" + String.format(Locale.ROOT, "%.2f", sec) + "\t" + (peak[0] >> 20) + "\t" + status);
            System.out.println(report.get(report.size() - 1));
        }
        List<String> mlines = new ArrayList<>(); mlines.add("# op\tinput\tsha256"); for (Map.Entry<String, String> me : manifest.entrySet()) mlines.add(me.getKey() + "\t" + me.getValue());
        Files.write(mf, mlines, StandardCharsets.UTF_8); Files.write(dir.resolve("profile.tsv"), report, StandardCharsets.UTF_8);
        System.out.println("total seconds " + String.format(Locale.ROOT, "%.1f", (System.nanoTime() - start) / 1e9));
    }
}
