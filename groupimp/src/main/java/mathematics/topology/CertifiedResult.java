package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.*;

/**
 * Session 98 (prompt section 6.5): common base of the S98 typed results. Besides the TypedDerivationResult header (operation, provenance, status, assumptions, source quotes) it
 * holds an ordered, immutable certificate record of exact values (Integer, Long, Boolean, Rational, String, int[], Rational[], Rational[][], int[][], List, nested Map) with typed accessors,
 * the checked hypotheses (name -> PASS / FAIL / NOT_APPLICABLE) and a deterministic SHA-256 of {@link #json()}. Each named subclass adds its own validity predicate over typed fields.
 */
public abstract class CertifiedResult extends TypedDerivationResult {
    private static final long serialVersionUID = 1L;
    private final Map<String, Object> cert; private final Map<String, String> hypotheses;
    protected CertifiedResult(String operation, DerivationProvenance provenance, String status, List<String> assumptions, List<String> quotes, Map<String, Object> cert, Map<String, String> hypotheses) {
        super(operation, provenance, status, assumptions, quotes); this.cert = Collections.unmodifiableMap(new LinkedHashMap<>(cert)); this.hypotheses = Collections.unmodifiableMap(new LinkedHashMap<>(hypotheses));
        for (String v : this.hypotheses.values()) if (!(v.equals("PASS") || v.equals("FAIL") || v.equals("NOT_APPLICABLE") || v.equals("NOT_CHECKED"))) throw MathFailure.invalid("hypothesis status " + v); }
    public final Map<String, Object> certificate() { return cert; }
    public final Map<String, String> hypotheses() { return hypotheses; }
    public final boolean allHypothesesPass() { for (String v : hypotheses.values()) if (!v.equals("PASS") && !v.equals("NOT_APPLICABLE")) return false; return true; }
    public final boolean has(String k) { return cert.containsKey(k); }
    public final int i(String k) { Object o = need(k); if (o instanceof Integer) return (Integer) o; if (o instanceof Long) return Math.toIntExact((Long) o); throw MathFailure.invalid(k + " is not an integer"); }
    public final boolean z(String k) { Object o = need(k); if (o instanceof Boolean) return (Boolean) o; throw MathFailure.invalid(k + " is not a boolean"); }
    public final Rational q(String k) { Object o = need(k); if (o instanceof Rational) return (Rational) o; if (o instanceof Integer) return Rational.of((Integer) o); throw MathFailure.invalid(k + " is not a rational"); }
    public final String s(String k) { Object o = need(k); if (o instanceof String) return (String) o; throw MathFailure.invalid(k + " is not a string"); }
    public final int[] ints(String k) { Object o = need(k); if (o instanceof int[]) return ((int[]) o).clone(); throw MathFailure.invalid(k + " is not an int[]"); }
    public final Rational[] rats(String k) { Object o = need(k); if (o instanceof Rational[]) return ((Rational[]) o).clone(); throw MathFailure.invalid(k + " is not a Rational[]"); }
    @SuppressWarnings("unchecked") public final <T> List<T> list(String k) { Object o = need(k); if (o instanceof List) return Collections.unmodifiableList((List<T>) o); throw MathFailure.invalid(k + " is not a list"); }
    private Object need(String k) { if (!cert.containsKey(k)) throw MathFailure.invalid("certificate field missing: " + k); return cert.get(k); }
    public final String resultHash() { return sha256(json()); }
    @Override protected final void body(TypedJson j) { j.raw("hypotheses", enc(new LinkedHashMap<String, Object>(hypotheses))); j.raw("certificate", enc(cert)); }
    @Override public boolean valid() { return baseValid() && check(); }
    /** Class-specific validity predicate. */
    protected abstract boolean check();
    static String enc(Object o) {
        if (o == null) return "null"; if (o instanceof Boolean || o instanceof Integer || o instanceof Long) return o.toString(); if (o instanceof Rational || o instanceof String || o instanceof Enum) return TypedJson.q(o.toString());
        if (o instanceof int[]) { int[] a = (int[]) o; StringBuilder b = new StringBuilder("["); for (int x = 0; x < a.length; x++) b.append(x > 0 ? "," : "").append(a[x]); return b.append(']').toString(); }
        if (o instanceof Object[]) { Object[] a = (Object[]) o; StringBuilder b = new StringBuilder("["); for (int x = 0; x < a.length; x++) b.append(x > 0 ? "," : "").append(enc(a[x])); return b.append(']').toString(); }
        if (o instanceof List) { List<?> a = (List<?>) o; StringBuilder b = new StringBuilder("["); for (int x = 0; x < a.size(); x++) b.append(x > 0 ? "," : "").append(enc(a.get(x))); return b.append(']').toString(); }
        if (o instanceof Map) { StringBuilder b = new StringBuilder("{"); boolean f = true; for (Map.Entry<?, ?> e : ((Map<?, ?>) o).entrySet()) { b.append(f ? "" : ",").append(TypedJson.q(String.valueOf(e.getKey()))).append(':').append(enc(e.getValue())); f = false; } return b.append('}').toString(); }
        if (o instanceof CertifiedResult) return TypedJson.q(((CertifiedResult) o).resultHash());
        throw MathFailure.invalid("unsupported certificate value " + o.getClass().getSimpleName()); }
    public static String sha256(String s) { try { byte[] d = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8)); StringBuilder o = new StringBuilder(); for (byte x : d) o.append(String.format("%02x", x)); return o.toString(); } catch (Exception e) { throw new IllegalStateException(e); } }
    /** Small ordered-map builder for certificates. */
    public static final class C { final LinkedHashMap<String, Object> m = new LinkedHashMap<>(); public C put(String k, Object v) { m.put(k, v); return this; } public C putAll(Map<String, Object> o) { m.putAll(o); return this; } public Map<String, Object> map() { return m; } }
    public static final class H { final LinkedHashMap<String, String> m = new LinkedHashMap<>(); public H put(String k, boolean ok) { m.put(k, ok ? "PASS" : "FAIL"); return this; } public H na(String k) { m.put(k, "NOT_APPLICABLE"); return this; } public H nc(String k) { m.put(k, "NOT_CHECKED"); return this; } public Map<String, String> map() { return m; } public boolean all() { return !m.containsValue("FAIL") && !m.containsValue("NOT_CHECKED"); } }
    public static C c() { return new C(); }
    public static H h() { return new H(); }
}
