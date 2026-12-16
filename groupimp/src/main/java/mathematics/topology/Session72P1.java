package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

import static mathematics.numbers.Rational.ONE;
import static mathematics.numbers.Rational.ZERO;

/**
 * Session 72 P1 (CDT-DA/O) operations and the corrected P1 stack runner (T3305-T3306, T3325-T3326, T3380, T3416, T3426, T3429).
 * <ul>
 * <li>{@link #spinTopology72}: exact Z2 (co)homology of the native slab carrier S^3 x [0, 1] used by every P1 face transport, orientability,
 *     the w2 = 0 certificate (H^2(M; Z2) = 0), the spin-structure torsor H^1(M; Z2), and the Dirac-Kaehler index (Euler characteristic) on the
 *     absolute and relative domains, twisted by a trivial W-bundle (P7 Kaehler-Dirac route).</li>
 * <li>{@link #spectralMoments72}: the spectral-action Higgs coefficient m^2 = e f0 - 2 a f2 Lambda^2 over the full admissible moment domain
 *     (f0 = f(0) &gt; 0, f2, f4 &gt; 0, bathtub constraint f4 &gt;= f2^2 / (2 f0) for non-increasing cutoffs), with exact witnesses of both signs.</li>
 * <li>{@link #mtwoCertificate72}: the Session 71 Collatz-Wielandt certificate extended beyond m = 7 (budgeted; same algorithm).</li>
 * <li>{@link #main}: the corrected P1 stack (combinedCarrier63 with [face, alpha] = [5, 3/4], mtwoCertificate71 at m = 6, 7, the Session 72
 *     spin-topology entry, m = 8 attempt), with a cache keyed by (op, input) and a reproduction comparison against a reference manifest.</li>
 * </ul>
 */
public final class Session72P1 {
    private Session72P1() {}
    static Rational R(long v) { return Rational.of(v); }
    static Rational fl(boolean b) { return b ? ONE : ZERO; }
    /** Row without the 8-column truncation of {@code Session60P1Derivation.row}; {@link #padded} pads all rows to the widest one with zeros. */
    static Rational[] wide(Rational... r) { return r.clone(); }
    static RationalMatrix padded(List<Rational[]> l) { int w = 0; for (Rational[] r : l) w = Math.max(w, r.length); Rational[][] a = new Rational[l.size()][w];
        for (int i = 0; i < l.size(); i++) { Arrays.fill(a[i], ZERO); System.arraycopy(l.get(i), 0, a[i], 0, l.get(i).length); } return new RationalMatrix(a); }

    // ================================================================================================ T3393-T3395, T3365: slab topology
    /** GF(2) rank of a list of bit-rows (destructive on copies). */
    static int rank2(List<BitSet> rows) { List<BitSet> piv = new ArrayList<>(); List<Integer> lead = new ArrayList<>(); int r = 0;
        for (BitSet b0 : rows) { BitSet b = (BitSet) b0.clone(); for (int i = 0; i < piv.size(); i++) if (b.get(lead.get(i))) b.xor(piv.get(i)); int l = b.nextSetBit(0); if (l < 0) continue;
            // keep reduced basis: eliminate l from existing pivots is unnecessary for rank
            piv.add(b); lead.add(l); r++; }
        return r; }
    static final class Complex {
        final List<List<int[]>> simp = new ArrayList<>(); final List<Map<String, Integer>> index = new ArrayList<>();
        Complex(List<int[]> tops, java.util.function.Predicate<int[]> keep) {
            for (int d = 0; d <= 4; d++) { simp.add(new ArrayList<>()); index.add(new HashMap<>()); }
            for (int[] t : tops) for (int mask = 1; mask < 32; mask++) { int k = Integer.bitCount(mask); int[] s = new int[k]; int p = 0; for (int i = 0; i < 5; i++) if ((mask >> i & 1) != 0) s[p++] = t[i]; Arrays.sort(s);
                if (!keep.test(s)) continue; String key = Arrays.toString(s); Map<String, Integer> ix = index.get(k - 1); if (!ix.containsKey(key)) { ix.put(key, simp.get(k - 1).size()); simp.get(k - 1).add(s); } }
        }
        int n(int d) { return d < 0 || d > 4 ? 0 : simp.get(d).size(); }
        /** Rank over GF(2) of the boundary map C_d -&gt; C_{d-1} restricted to the simplices of this complex minus those of sub (relative chains). */
        int rankBoundary(int d, Complex sub) { if (d <= 0 || d > 4) return 0; List<BitSet> rows = new ArrayList<>();
            for (int[] s : simp.get(d)) { if (sub != null && sub.index.get(d).containsKey(Arrays.toString(s))) continue; BitSet b = new BitSet();
                for (int i = 0; i <= d; i++) { int[] f = new int[d]; int p = 0; for (int j = 0; j <= d; j++) if (j != i) f[p++] = s[j]; String key = Arrays.toString(f);
                    if (sub != null && sub.index.get(d - 1).containsKey(key)) continue; b.set(index.get(d - 1).get(key)); } rows.add(b); }
            return rank2(rows); }
        int[] betti(Complex sub) { int[] b = new int[5]; for (int d = 0; d <= 4; d++) { int nd = n(d) - (sub == null ? 0 : sub.n(d)); b[d] = nd - rankBoundary(d, sub) - rankBoundary(d + 1, sub); } return b; }
    }
    /**
     * T3416, T3426, T3380 ({@code CCDRFinitePath.spin-topology-72}). Input [0]. M = the native slab carrier of the P1 face transports
     * ({@code CDTGluedCarrier.slab()}: S^3 x [0, 1], 10 vertices, closure of its 4-simplices); boundary = simplices inside one time slice. Rows:
     * <pre>
     * 3416: [#vertices, #edges, #triangles, #tetrahedra, #4-simplices, flag(every tetrahedron lies in 1 or 2 four-simplices), flag(the tetrahedra in exactly one 4-simplex are the boundary tetrahedra)]
     * 3416: [b0, b1, b2, b3, b4 over Z2 (absolute), flag(H^2(M; Z2) = 0, hence w2(M) = 0), flag(H^1(M; Z2) = 0, hence w1 = 0), flag(orientable by explicit coherent orientation)]
     * 3416: [#spin structures = |H^1(M; Z2)| = 2^b1 (valid since w2 = 0), relative Betti numbers b0..b4 of (M, dM) over Z2]
     * 3426: [chi(M), chi(dM), chi(M, dM), Dirac-Kaehler index on the absolute domain = chi(M), on the relative domain = chi(M, dM), W-twisted indices 16 chi(M), 16 chi(M, dM)]
     * </pre>
     */
    public static RationalMatrix spinTopology72(Rational[] in) { return Session60P1Derivation.memo("spinTopology72", in, () -> spinTopology72Impl(in)); }
    static RationalMatrix spinTopology72Impl(Rational[] in) {
        if (in.length != 1 || in[0].signum() != 0) throw MathFailure.invalid("Supply [0]");
        CDTGluedCarrier.Slab sl = CDTGluedCarrier.slab(); int[] time = sl.time; int tmin = Integer.MAX_VALUE, tmax = Integer.MIN_VALUE; for (int x : time) { tmin = Math.min(tmin, x); tmax = Math.max(tmax, x); }
        final int lo = tmin, hi = tmax;
        Complex M = new Complex(sl.tops, s -> true);
        Complex dM = new Complex(sl.tops, s -> { boolean a = true, b = true; for (int x : s) { a &= time[x] == lo; b &= time[x] == hi; } return a || b; });
        Map<String, Integer> cnt = new HashMap<>(); for (int[] t : sl.tops) for (int i = 0; i < 5; i++) { int[] f = new int[4]; int p = 0; for (int j = 0; j < 5; j++) if (j != i) f[p++] = t[j]; Arrays.sort(f); cnt.merge(Arrays.toString(f), 1, Integer::sum); }
        boolean pseudo = true, bdry = true; for (Map.Entry<String, Integer> e : cnt.entrySet()) { pseudo &= e.getValue() <= 2; boolean isB = dM.index.get(3).containsKey(e.getKey()); bdry &= (e.getValue() == 1) == isB; }
        int[] b = M.betti(null), rb = M.betti(dM), bb = dM.betti(null);
        boolean orient = orientable(sl.tops);
        List<Rational[]> out = new ArrayList<>();
        out.add(wide(R(3416), R(M.n(0)), R(M.n(1)), R(M.n(2)), R(M.n(3)), R(M.n(4)), fl(pseudo), fl(bdry)));
        out.add(wide(R(3416), R(b[0]), R(b[1]), R(b[2]), R(b[3]), R(b[4]), fl(b[2] == 0), fl(b[1] == 0), fl(orient)));
        out.add(wide(R(3416), R(1L << b[1]), R(rb[0]), R(rb[1]), R(rb[2]), R(rb[3]), R(rb[4])));
        int chi = 0, chiB = 0, chiR = 0; for (int d = 0; d <= 4; d++) { int s = d % 2 == 0 ? 1 : -1; chi += s * b[d]; chiB += s * bb[d]; chiR += s * rb[d]; }
        out.add(wide(R(3426), R(chi), R(chiB), R(chiR), R(chi), R(chiR), R(16L * chi), R(16L * chiR)));
        return padded(out);
    }
    /** Coherent orientation of the 4-simplices across shared tetrahedra (sign of the omitted vertex position on sorted vertex lists). */
    static boolean orientable(List<int[]> tops) {
        int n = tops.size(); int[] o = new int[n]; Map<String, List<int[]>> faces = new HashMap<>();
        for (int t = 0; t < n; t++) { int[] s = tops.get(t).clone(); Arrays.sort(s); for (int i = 0; i < 5; i++) { int[] f = new int[4]; int p = 0; for (int j = 0; j < 5; j++) if (j != i) f[p++] = s[j]; faces.computeIfAbsent(Arrays.toString(f), z -> new ArrayList<>()).add(new int[]{t, i % 2 == 0 ? 1 : -1}); } }
        Map<Integer, List<int[]>> adj = new HashMap<>(); for (List<int[]> l : faces.values()) if (l.size() == 2) { int[] a = l.get(0), c = l.get(1); adj.computeIfAbsent(a[0], z -> new ArrayList<>()).add(new int[]{c[0], a[1], c[1]}); adj.computeIfAbsent(c[0], z -> new ArrayList<>()).add(new int[]{a[0], c[1], a[1]}); }
        for (int s = 0; s < n; s++) { if (o[s] != 0) continue; o[s] = 1; Deque<Integer> q = new ArrayDeque<>(); q.add(s);
            while (!q.isEmpty()) { int u = q.poll(); for (int[] e : adj.getOrDefault(u, Collections.emptyList())) { int w = e[0]; int need = -o[u] * e[1] * e[2]; // induced orientations must be opposite: o[u] s_u = - o[w] s_w
                    if (o[w] == 0) { o[w] = need; q.add(w); } else if (o[w] != need) return false; } } }
        return true;
    }

    // ================================================================================================ T3327-T3329, T3433-T3435: spectral moments
    /**
     * T3325-T3326, T3429 ({@code CCDRFinitePath.spectral-moments-72}). Input [a, e, b] (positive rationals: the Yukawa traces Tr Y^dag Y, Tr Y^dag Y M M^dag,
     * Tr (Y^dag Y)^2 of a finite Dirac operator; external inputs on every active path since no native D_F with Yukawa entries exists). Spectral action
     * Higgs potential (Chamseddine-Connes-Marcolli normalisation up to the common factor 1/pi^2): V = (e f0 - 2 a f2 Lambda^2) |H|^2 + (b f0 / 2) |H|^4.
     * Admissible domain: f0 = f(0) &gt; 0, f2 = int_0^inf f &gt; 0, f4 = int_0^inf u f &gt; 0, Lambda &gt; 0; for non-increasing 0 &lt;= f &lt;= f0 also f4 &gt;= f2^2 / (2 f0)
     * (bathtub inequality, equality for the step). Witnesses: step cutoffs f = f0 1[0, L] and two-step cutoffs. Rows:
     * <pre>
     * 3325: per witness cutoff [f0, f2, f4, flag(bathtub inequality), flag(equality: step)]
     * 3326: per (cutoff, Lambda^2): [Lambda^2, m^2 = e f0 - 2 a f2 Lambda^2, sign(m^2), quartic coefficient b f0 / 2, sign]
     * 3326: [flag(f0, f2, f4 &gt; 0 on all witnesses), flag(m^2 takes both signs on the admissible domain), flag(quartic coefficient positive on the whole domain: b f0 / 2 &gt; 0), threshold Lambda^2 = e f0 / (2 a f2) of the first witness]
     * </pre>
     */
    public static RationalMatrix spectralMoments72(Rational[] in) { return Session60P1Derivation.memo("spectralMoments72", in, () -> spectralMoments72Impl(in)); }
    static RationalMatrix spectralMoments72Impl(Rational[] in) {
        if (in.length != 3) throw MathFailure.invalid("Supply [a, e, b]"); for (Rational r : in) if (r.signum() <= 0) throw MathFailure.invalid("a, e, b must be positive");
        Rational a = in[0], e = in[1], b = in[2]; List<Rational[]> out = new ArrayList<>();
        // cutoffs: step f0 1[0,L] (f2 = f0 L, f4 = f0 L^2 / 2) and two-step h1 1[0,L1] + h2 1[0,L2]
        Rational[][] cut = {step(ONE, ONE), step(R(2), Rational.of(1, 2)), twoStep(ONE, ONE, Rational.of(1, 2), R(3))};
        boolean pos = true; for (Rational[] c : cut) { boolean bath = c[2].compareTo(c[1].multiply(c[1]).divide(c[0].multiply(R(2)))) >= 0; boolean eq = c[2].equals(c[1].multiply(c[1]).divide(c[0].multiply(R(2))));
            pos &= c[0].signum() > 0 && c[1].signum() > 0 && c[2].signum() > 0; out.add(wide(R(3325), c[0], c[1], c[2], fl(bath), fl(eq))); }
        boolean neg = false, plus = false, quart = true;
        for (Rational[] c : cut) { Rational thr = e.multiply(c[0]).divide(a.multiply(c[1]).multiply(R(2)));
            for (Rational L2 : new Rational[]{thr.divide(R(2)), thr.multiply(R(2))}) { Rational m2 = e.multiply(c[0]).subtract(a.multiply(c[1]).multiply(L2).multiply(R(2))); Rational q = b.multiply(c[0]).divide(R(2));
                if (m2.signum() < 0) neg = true; if (m2.signum() > 0) plus = true; quart &= q.signum() > 0;
                out.add(wide(R(3326), L2, m2, R(m2.signum()), q, R(q.signum()))); } }
        out.add(wide(R(3326), fl(pos), fl(neg && plus), fl(quart), e.multiply(cut[0][0]).divide(a.multiply(cut[0][1]).multiply(R(2)))));
        return padded(out);
    }
    static Rational[] step(Rational f0, Rational L) { return new Rational[]{f0, f0.multiply(L), f0.multiply(L).multiply(L).divide(R(2))}; }
    static Rational[] twoStep(Rational h1, Rational L1, Rational h2, Rational L2) { return new Rational[]{h1.add(h2), h1.multiply(L1).add(h2.multiply(L2)), h1.multiply(L1).multiply(L1).add(h2.multiply(L2).multiply(L2)).divide(R(2))}; }

    // ================================================================================================ T3400-T3401: m-certificates beyond m = 7
    /**
     * T3306 ({@code CCDRFinitePath.mtwo-certificate-72}). Input [m, c] (1 &lt;= m &lt;= 9, c &gt; 1). Same Collatz-Wielandt certificate as
     * {@code mtwo-certificate-71} (rows 3143/3144 renumbered 3306); the larger m is admitted, feasibility is decided by the budgeted stack run.
     */
    public static RationalMatrix mtwoCertificate72(Rational[] in) { return Session60P1Derivation.memo("mtwoCertificate72", in, () -> {
        if (in.length != 2) throw MathFailure.invalid("Supply [m, c]"); if (!in[0].denominator().equals(java.math.BigInteger.ONE)) throw MathFailure.invalid("m must be an integer");
        int m = in[0].numerator().intValueExact(); if (m < 1 || m > 9) throw MathFailure.invalid("1 <= m <= 9"); if (in[1].compareTo(ONE) <= 0) throw MathFailure.invalid("c > 1");
        return Session71P1.certificate(m, in[1], 3306, 3306); }); }

    // ================================================================================================ T3305-T3308, T3387-T3389: corrected P1 stack
    static List<Session71P1.Entry> stack() {
        Rational a = Rational.of(3, 4), c = Rational.of(11, 10); List<Session71P1.Entry> l = new ArrayList<>(Session71P1.stack());
        l.add(new Session71P1.Entry("mtwoCertificate71", Session71P1::mtwoCertificate71, R(6), c));
        l.add(new Session71P1.Entry("mtwoCertificate71", Session71P1::mtwoCertificate71, R(7), c));
        l.add(new Session71P1.Entry("spinTopology72", Session72P1::spinTopology72, R(0)));
        l.add(new Session71P1.Entry("mtwoCertificate72", Session72P1::mtwoCertificate72, R(8), c));
        return l;
    }
    static String key(Session71P1.Entry e) { return e.name + "\t" + Arrays.toString(e.in); }
    static Map<String, String> readManifest(Path mf) throws java.io.IOException { Map<String, String> m = new LinkedHashMap<>(); if (!Files.exists(mf)) return m;
        for (String line : Files.readAllLines(mf)) { if (line.startsWith("#") || line.isEmpty()) continue; String[] f = line.split("\t"); if (f.length >= 3) m.put(f[0] + "\t" + f[1], f[2]); } return m; }
    /**
     * Usage: {@code java -cp <classpath> mathematics.topology.Session72P1 <cache-dir> <budget-seconds> [reference-manifest] [--fresh]}.
     * Cache key = (op, input) in both the lookup and the reloaded manifest (Session 71 reloaded the manifest keyed by op name only, so a cache hit was impossible).
     * With --fresh every entry is recomputed; with a reference manifest each result hash is compared (REPRODUCED / MISMATCH / NEW). Per-entry timeout = remaining budget.
     */
    public static void main(String[] args) throws Exception { runStack(args, stack(), "Session72P1"); }
    /** Shared budgeted runner (Session 73 reuses it with its own stack, T3479). */
    static void runStack(String[] args, List<Session71P1.Entry> entries, String usage) throws Exception {
        if (args.length < 2) { System.err.println("usage: " + usage + " <cache-dir> <budget-seconds> [reference-manifest] [--fresh]"); System.exit(2); }
        Path dir = Paths.get(args[0]); Files.createDirectories(dir); long budget = Long.parseLong(args[1]); boolean fresh = Arrays.asList(args).contains("--fresh");
        Map<String, String> ref = new LinkedHashMap<>(); for (int i = 2; i < args.length; i++) if (!args[i].startsWith("--")) ref = readManifest(Paths.get(args[i]));
        Path mf = dir.resolve("manifest.tsv"); Map<String, String> manifest = fresh ? new LinkedHashMap<>() : readManifest(mf);
        long start = System.nanoTime(); List<String> report = new ArrayList<>(); report.add("# op\tinput\tsha256\trows\tcolumns\tseconds\tpeak_used_MB\tstatus\treference");
        int failed = 0;
        for (Session71P1.Entry e : entries) {
            String k = key(e); String file = e.name + "__" + Arrays.toString(e.in).replaceAll("[\\[\\] ]", "").replace('/', '_').replace(',', '_') + ".tsv"; Path f = dir.resolve(file);
            String refH = ref.get(k);
            if (!fresh && Files.exists(f) && manifest.containsKey(k)) { String h = Session71P1.sha256(new String(Files.readAllBytes(f), StandardCharsets.UTF_8));
                String st = h.equals(manifest.get(k)) ? "CACHE_HIT" : "CACHE_HASH_MISMATCH"; report.add(k + "\t" + h + "\t-\t-\t0\t0\t" + st + "\t" + cmp(refH, h)); System.out.println(report.get(report.size() - 1)); continue; }
            double left = budget - (System.nanoTime() - start) / 1e9; if (left <= 1) { report.add(k + "\t-\t-\t-\t-\t-\tSKIPPED_BUDGET\t" + (refH == null ? "NEW" : "NOT_RUN")); System.out.println(report.get(report.size() - 1)); failed++; continue; }
            final long[] peak = {0}; final boolean[] done = {false}; Runtime rt = Runtime.getRuntime();
            Thread mon = new Thread(() -> { while (!done[0]) { peak[0] = Math.max(peak[0], rt.totalMemory() - rt.freeMemory()); try { Thread.sleep(50); } catch (InterruptedException ie) { return; } } }); mon.setDaemon(true); mon.start();
            final RationalMatrix[] res = {null}; final Throwable[] err = {null};
            Thread w = new Thread(() -> { try { res[0] = e.op.run(e.in); } catch (Throwable ex) { err[0] = ex; } }); w.setDaemon(true);
            long t0 = System.nanoTime(); w.start(); w.join((long) (left * 1000)); double sec = (System.nanoTime() - t0) / 1e9; boolean timedOut = w.isAlive(); done[0] = true; mon.join();
            String status; RationalMatrix m = res[0];
            if (timedOut) { status = "TIMEOUT_BUDGET"; m = null; } else if (err[0] != null) status = "FAILED:" + err[0].getClass().getSimpleName() + ":" + String.valueOf(err[0].getMessage()).replace('\t', ' '); else status = "OK";
            if (m != null) { String txt = Session71P1.canonical(m); String h = Session71P1.sha256(txt); Files.write(f, txt.getBytes(StandardCharsets.UTF_8)); manifest.put(k, h);
                report.add(k + "\t" + h + "\t" + m.rows() + "\t" + m.columns() + "\t" + String.format(Locale.ROOT, "%.2f", sec) + "\t" + (peak[0] >> 20) + "\t" + status + "\t" + cmp(refH, h)); }
            else { failed++; report.add(k + "\t-\t-\t-\t" + String.format(Locale.ROOT, "%.2f", sec) + "\t" + (peak[0] >> 20) + "\t" + status + "\t" + (refH == null ? "NEW" : "NOT_REPRODUCED")); }
            System.out.println(report.get(report.size() - 1));
            if (timedOut) break; // the worker thread cannot be stopped safely; remaining entries are reported as skipped
        }
        Set<String> seen = new HashSet<>(); for (String r : report) if (!r.startsWith("#")) { String[] p = r.split("\t"); seen.add(p[0] + "\t" + p[1]); }
        for (Session71P1.Entry e : entries) if (!seen.contains(key(e))) { report.add(key(e) + "\t-\t-\t-\t-\t-\tSKIPPED_AFTER_TIMEOUT\t" + (ref.containsKey(key(e)) ? "NOT_RUN" : "NEW")); failed++; }
        List<String> ml = new ArrayList<>(); ml.add("# op\tinput\tsha256"); for (Map.Entry<String, String> me : manifest.entrySet()) ml.add(me.getKey() + "\t" + me.getValue());
        Files.write(mf, ml, StandardCharsets.UTF_8); Files.write(dir.resolve("profile.tsv"), report, StandardCharsets.UTF_8);
        System.out.println("total seconds " + String.format(Locale.ROOT, "%.1f", (System.nanoTime() - start) / 1e9) + " failed_or_skipped " + failed);
        System.exit(failed == 0 ? 0 : 3);
    }
    static String cmp(String ref, String h) { return ref == null ? "NEW" : ref.equals(h) ? "REPRODUCED" : "MISMATCH"; }
}
