import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.jordan.*;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.*;

import java.io.*;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.function.Supplier;

/**
 * Session 97 evidence export (T7714). Orchestration only: every value is obtained by a registered operation through MathTool (DAOModuleFlow typed flows) and serialised with the result's
 * own json(); typed failures are recorded as {"rejected": message}. Usage: java -cp groupimp/target/classes:... Session97Export OUT.json
 */
public final class Session97Export {
    static final ConcreteMathematics M = new ConcreteMathematics();
    static final StringBuilder OUT = new StringBuilder("{\n"); static boolean first = true;
    static void put(String key, String json) { OUT.append(first ? "" : ",\n").append('"').append(key).append("\": ").append(json); first = false; }
    static String arr(List<String> xs) { return "[" + String.join(",\n  ", xs) + "]"; }
    static String esc(String s) { return '"' + s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", " ") + '"'; }
    static String tryJson(Supplier<Object> s) { try { Object r = s.get(); return r instanceof TypedDerivationResult ? ((TypedDerivationResult) r).json() : String.valueOf(r); }
        catch (RuntimeException e) { Throwable t = e; String m = String.valueOf(e.getMessage()); while (t.getCause() != null) { t = t.getCause(); if (t.getMessage() != null) m = t.getMessage(); } return "{\"rejected\": " + esc(m) + "}"; } }
    static RationalVector v(long... x) { Rational[] r = new Rational[x.length]; for (int i = 0; i < x.length; i++) r[i] = Rational.of(x[i]); return new RationalVector(r); }
    static RationalVector vq(String... x) { Rational[] r = new Rational[x.length]; for (int i = 0; i < x.length; i++) { String[] p = x[i].split("/"); r[i] = p.length == 1 ? Rational.of(Long.parseLong(p[0])) : Rational.of(Long.parseLong(p[0]), Long.parseLong(p[1])); } return new RationalVector(r); }
    static String[] cat(String h, String[] p) { String[] a = new String[p.length + 1]; a[0] = h; System.arraycopy(p, 0, a, 1, p.length); return a; }
    static String adm(String consumer, Object r) { Session97TypedGraph.Admission a = Session97TypedGraph.admit(consumer, r); return "{\"consumer\": " + esc(consumer) + ", \"rule\": " + esc(a.rule) + ", \"accepted\": " + a.accepted + ", \"reason\": " + esc(a.reason) + "}"; }

    public static void main(String[] args) throws IOException { long t0 = System.currentTimeMillis();
        List<String> xs = new ArrayList<>();
        for (ChiReading r : ChiReading.values()) for (int k = 4; k <= 11; k++) { final int kk = k; xs.add(tryJson(() -> DAOModuleFlow.chiDimension97(M, v(r.ordinal(), kk)))); } put("chi", arr(xs));
        long[][] occ = {{3, 1, 2, 3, 4, -3, 0}, {3, 1, 2, 3, 0, 0, 0}, {3, 2, 1, 1, -5, 1, 1}, {4, 1, 2, 3, 4, 1, -2, 0, 3}, {3, 1, 2, 3, -4, -3, 0}};
        xs = new ArrayList<>(); for (OccupancyBranch b : OccupancyBranch.values()) for (ChiReading r : ChiReading.values()) for (long[] f : occ) { long[] a = new long[f.length + 2]; a[0] = b.ordinal(); a[1] = r.ordinal(); System.arraycopy(f, 0, a, 2, f.length); xs.add(tryJson(() -> DAOModuleFlow.occupancyBranch97(M, v(a)))); }
        xs.add(tryJson(() -> DAOModuleFlow.occupancyBranch97(M, v(9, 0, 3, 1, 2, 3, 0, 0, 0)))); xs.add(tryJson(() -> DAOModuleFlow.occupancyBranch97(M, v(1, 2, 3, 1, 2)))); put("occupancy", arr(xs));
        xs = new ArrayList<>(); for (int k = 4; k <= 5; k++) for (int f = 0; f < 8; f++) { final int kk = k, ff = f; String j = tryJson(() -> DAOModuleFlow.weylSplit97(M, v(kk, ff))); if (j.contains("rejected") && f > 0) break; xs.add(j); } put("weyl", arr(xs));
        xs = new ArrayList<>(); for (int n = 3; n <= 10; n++) { final int nn = n; xs.add(tryJson(() -> DAOModuleFlow.kasner97(M, v(nn)))); } put("kasner", arr(xs));
        String[][] P = {{"-2/7", "3/7", "6/7"}, {"-1/3", "2/3", "2/3"}, {"-3/13", "4/13", "12/13"}, {"-4/21", "5/21", "20/21"}, {"12/13", "4/13", "-3/13"}};
        List<String> td = new ArrayList<>(), up = new ArrayList<>(), in = new ArrayList<>(), md = new ArrayList<>(), er = new ArrayList<>();
        for (String[] p : P) { td.add(tryJson(() -> DAOModuleFlow.tidal97(M, vq(p)))); up.add(tryJson(() -> DAOModuleFlow.bianchi1Flow97(M, vq(p)))); er.add(tryJson(() -> DAOModuleFlow.eventRank97(M, vq(p))));
            for (String o : new String[]{"0", "1"}) { in.add(tryJson(() -> DAOModuleFlow.instability97(M, vq(cat(o, p))))); md.add(tryJson(() -> DAOModuleFlow.dynamicsTheorem97(M, vq(cat(o, p))))); } }
        put("tidal", arr(td)); put("update", arr(up)); put("instability", arr(in)); put("mode_direction", arr(md)); put("event_rank", arr(er));
        xs = new ArrayList<>(); for (int d = 4; d <= 12; d++) { final int dd = d; xs.add(tryJson(() -> DAOModuleFlow.signReconcile97(M, v(dd)))); } put("sign", arr(xs));
        xs = new ArrayList<>(); xs.add(tryJson(() -> DAOModuleFlow.trigger97(M, vq("7", "3", "-2/7", "3/7", "6/7", "1", "2", "50", "30")))); xs.add(tryJson(() -> DAOModuleFlow.trigger97(M, vq("7", "3", "-2/7", "3/7", "6/7", "1", "1", "1", "30"))));
        xs.add(tryJson(() -> DAOModuleFlow.trigger97(M, vq("13", "3", "-3/13", "4/13", "12/13", "2", "3", "5", "40")))); put("trigger", arr(xs));
        xs = new ArrayList<>(); long[][] boxes = {{2, 3, 4}, {1, 2, 3, 5}, {1, 1, 2, 3, 5}, {2, 3, 5, 7, 11, 13}};
        for (long[] l : boxes) { int n = l.length; for (int q = 1; q <= Math.min(3, n - 1); q++) for (int s0 = 0; s0 + q <= n; s0++) { long[] a = new long[2 + n + q]; a[0] = n; System.arraycopy(l, 0, a, 1, n); a[1 + n] = q; for (int i = 0; i < q; i++) a[2 + n + i] = s0 + i; xs.add(tryJson(() -> DAOModuleFlow.quotient97(M, "fold-quotient-rank-q", v(a)))); } }
        xs.add(tryJson(() -> DAOModuleFlow.quotient97(M, "fold-polytope-quotient", v(3, 3, 1, 0, 0, 0, 2, 0, 0, 0, 3, 1, 0))));
        xs.add(tryJson(() -> DAOModuleFlow.quotient97(M, "fold-polytope-quotient", v(2, 3, 1, 0, 0, 1, 1, 1, 1, 0))));
        xs.add(tryJson(() -> DAOModuleFlow.quotient97(M, "fold-polytope-quotient", v(3, 4, 1, 0, 0, 0, 1, 0, 0, 0, 1, 1, 1, 1, 1, 2))));
        xs.add(tryJson(() -> DAOModuleFlow.quotient97(M, "fold-ellipsoid-projection-q", v(3, 1, 0, 0, 0, 4, 0, 0, 0, 9, 1, 0, 0, 0, 1, 0, 0, 0, 1, 1))));
        xs.add(tryJson(() -> DAOModuleFlow.quotient97(M, "fold-ellipsoid-projection-q", v(3, 2, 1, 0, 1, 2, 0, 0, 0, 3, 1, 0, 0, 0, 1, 0, 0, 0, 1, 2))));
        xs.add(tryJson(() -> DAOModuleFlow.quotient97(M, "fold-ellipsoid-projection-q", v(2, 1, 0, 0, 1, 1, 1, 0, 1, 1)))); put("quotient", arr(xs));
        xs = new ArrayList<>(); xs.add(tryJson(() -> DAOModuleFlow.directVsSequential97(M, v(4, 1, 2, 3, 5, 2, 0, 2)))); xs.add(tryJson(() -> DAOModuleFlow.directVsSequential97(M, v(4, 2, 2, 2, 5, 2, 0, 1))));
        xs.add(tryJson(() -> DAOModuleFlow.directVsSequential97(M, v(5, 1, 2, 3, 5, 8, 3, 0, 1, 2)))); xs.add(tryJson(() -> DAOModuleFlow.directVsSequential97(M, v(4, 1, 2, 3, 5, 2, 0, 2, 10, 0, 0, 1, 1))));
        xs.add(tryJson(() -> DAOModuleFlow.directVsSequential97(M, v(5, 1, 1, 1, 1, 7, 3, 0, 1, 2)))); put("sequential", arr(xs));
        xs = new ArrayList<>(); for (int d = 5; d <= 11; d++) { long[] a = new long[d + 3]; a[0] = d; for (int i = 1; i < d; i++) a[i] = i; a[d] = 100; a[d + 1] = 0; a[d + 2] = 1; xs.add(tryJson(() -> DAOModuleFlow.avalanche97(M, v(a))));
            long[] b = a.clone(); b[d] = 2; xs.add(tryJson(() -> DAOModuleFlow.avalanche97(M, v(b)))); } put("avalanche", arr(xs));
        xs = new ArrayList<>(); List<String> ds = new ArrayList<>(); for (int c = 0; c < ProjectorTransportDescent.complexes(); c++) { final BigInteger b = BigInteger.valueOf(c);
            xs.add(tryJson(() -> DAOModuleFlow.<QTransportResult>graph97(M, b, "q-kato-transport"))); ds.add(tryJson(() -> DAOModuleFlow.<QDescentResult>graph97(M, b, "q-descent-object"))); }
        put("q_transport", arr(xs)); put("q_descent", arr(ds)); put("q_transport_census", tryJson(() -> DAOModuleFlow.qTransportCensus97(M))); put("q_descent_census", tryJson(() -> DAOModuleFlow.qIntercomponent97(M)));
        xs = new ArrayList<>(); List<String> hs = new ArrayList<>(); for (int s : SubspaceConfigurationStability.starIndices()) { final BigInteger b = BigInteger.valueOf(s);
            xs.add(tryJson(() -> DAOModuleFlow.<MumfordCertificateResult>star97(M, b, "a3-mumford-certificate"))); hs.add(tryJson(() -> DAOModuleFlow.<HNFiltrationResult>star97(M, b, "a3-hn-filtration"))); }
        put("mumford", arr(xs)); put("hn", arr(hs)); put("a3_audit", tryJson(() -> DAOModuleFlow.a3Audit97(M)));
        xs = new ArrayList<>(); for (int r = 0; r < VinbergCarrierBuilder.representatives(); r++) { final int rr = r; xs.add(tryJson(() -> DAOModuleFlow.e8Carrier97(M, rr))); } put("e8", arr(xs)); put("e8_census", tryJson(() -> DAOModuleFlow.e8Carrier97(M, -1)));
        put("sst_strict", tryJson(() -> DAOModuleFlow.sst97(M, 0))); put("sst_split_all", tryJson(() -> DAOModuleFlow.sst97(M, 1))); put("gate_strict", tryJson(() -> DAOModuleFlow.sst97Gate(M, 0))); put("gate_split_all", tryJson(() -> DAOModuleFlow.sst97Gate(M, 1)));
        // admission (typed graph R1-R8) on representative typed results, positive and negative
        xs = new ArrayList<>();
        xs.add(adm("C-OCCUPANCY-TYPED", DAOModuleFlow.occupancyBranch97(M, v(1, 2, 3, 1, 2, 3, 4, -3, 0)))); TidalOperatorResult t = DAOModuleFlow.tidal97(M, vq(P[0]));
        xs.add(adm("C-DYNAMICS", t)); xs.add(adm("C-DYNAMICS", DAOModuleFlow.dynamicsTheorem97(M, vq(cat("0", P[0]))))); xs.add(adm("C-UPDATE-LAW", DAOModuleFlow.bianchi1Flow97(M, vq(P[0]))));
        xs.add(adm("C-UPDATE-LAW", t)); xs.add(adm("C-EVENT", DAOModuleFlow.eventRank97(M, vq(P[0])))); xs.add(adm("C-SEQUENTIAL-EQUIVALENCE", DAOModuleFlow.directVsSequential97(M, v(4, 1, 2, 3, 5, 2, 0, 2))));
        xs.add(adm("C-GLOBAL-Q", DAOModuleFlow.<QDescentResult>graph97(M, BigInteger.valueOf(7), "q-descent-object"))); xs.add(adm("C-GLOBAL-Q", DAOModuleFlow.qIntercomponent97(M)));
        xs.add(adm("C-KEMPF-HN", DAOModuleFlow.<HNFiltrationResult>star97(M, BigInteger.valueOf(15), "a3-hn-filtration"))); xs.add(adm("C-E8-CARRIER", DAOModuleFlow.e8Carrier97(M, 0)));
        for (int r = 0; r < VinbergCarrierBuilder.representatives(); r++) { VinbergCarrierResult x = DAOModuleFlow.e8Carrier97(M, r); if (!x.carrier()) { xs.add(adm("C-E8-CARRIER", x)); break; } }
        xs.add(adm("C-E8-CARRIER", DAOModuleFlow.e8Carrier97(M, -1))); put("admission", arr(xs));
        List<String> nodes = new ArrayList<>(); for (Session97TypedGraph.Node n : Session97TypedGraph.nodes().values()) nodes.add("{\"id\": " + esc(n.id) + ", \"kind\": " + esc(n.kind) + ", \"family\": " + esc(n.family) + ", \"algebra\": " + esc(n.algebra) + ", \"input\": " + esc(n.input) + ", \"output\": " + esc(n.output) + ", \"prerequisites\": " + esc(String.join(",", n.prerequisites)) + ", \"rule\": " + esc(n.rule) + "}");
        put("typed_graph", arr(nodes)); List<String> laws = new ArrayList<>(); for (String l : M.ccdrFinitePaths.laws()) laws.add(esc(l)); put("ccdr_laws", arr(laws));
        xs = new ArrayList<>(); for (int st : SubspaceConfigurationStability.starIndices()) xs.add(SubspaceConfigurationStability.rawData(st)); put("raw_stars", arr(xs));
        xs = new ArrayList<>(); for (int r = -1; r < VinbergCarrierBuilder.representatives(); r++) xs.add(VinbergCarrierBuilder.rawData(r)); put("raw_e8", arr(xs));
        OUT.append("\n}\n"); System.err.println("export_ms " + (System.currentTimeMillis() - t0));
        try (Writer w = new OutputStreamWriter(new FileOutputStream(args[0]), StandardCharsets.UTF_8)) { w.write(OUT.toString()); } System.out.println("wrote " + args[0] + " in " + (System.currentTimeMillis() - t0) + " ms"); }
}
