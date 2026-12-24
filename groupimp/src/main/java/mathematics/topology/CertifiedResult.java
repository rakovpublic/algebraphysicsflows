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
    /** JSON payload excluding one certificate field; same header/order as json(), no invocation side effects. */
    public final String jsonWithoutCertificateField(String field) {
        Map<String,Object> c=new LinkedHashMap<>(cert);c.remove(field);TypedJson j=new TypedJson();
        j.s("operation",operation()).s("provenance",provenance().name()).s("status",status()).ss("assumptions",assumptions()).ss("source_quotes",sourceQuotes());
        j.raw("hypotheses",enc(new LinkedHashMap<String,Object>(hypotheses)));j.raw("certificate",enc(c));return j.close();
    }
    /** Real constructor invocation binding, not an authentication mechanism or a mathematical proof. */
    public static Map<String,Object> executionCertificate(CertifiedResult payload,String input,String region) {
        if(payload.has("execution"))throw MathFailure.invalid("execution must bind a fresh payload");
        DerivationIdentity d=new DerivationIdentity(payload.operation(),input,payload.json(),region,payload.provenance());
        Map<String,Object> e=c().put("operation_id",d.operationId).put("run_id",d.runId).put("input_canonical",input).put("input_hash",d.inputHash)
            .put("output_hash",d.outputHash).put("payload_sha256",sha256(payload.json())).put("region",d.region).put("provenance",d.provenance.name())
            .put("hash_convention","payload JSON before execution field; resultHash also includes execution").map();
        return c().putAll(payload.certificate()).put("execution",e).map();
    }
    public final boolean executionValid() {
        Object obj=cert.get("execution");if(!(obj instanceof Map))return false;Map<?,?> e=(Map<?,?>)obj;
        for(String k:Arrays.asList("operation_id","run_id","input_canonical","input_hash","output_hash","payload_sha256","region","provenance"))if(!(e.get(k) instanceof String))return false;
        String run=(String)e.get("run_id"),input=(String)e.get("input_canonical"),region=(String)e.get("region"),payload=jsonWithoutCertificateField("execution");
        return operation().equals(e.get("operation_id"))&&run.startsWith(operation()+":")&&run.substring(operation().length()+1).matches("[1-9][0-9]*")&&!region.trim().isEmpty()
            &&provenance().name().equals(e.get("provenance"))&&sha256(input).equals(e.get("input_hash"))&&sha256(payload).equals(e.get("payload_sha256"))
            &&DerivationIdentity.digest(operation()+"\n"+sha256(input)+"\n"+region+"\n"+provenance()+"\n"+payload).equals(e.get("output_hash"));
    }
    /** Used only by result types opting into the strong immutable JSON-container contract. */
    @SuppressWarnings("unchecked") protected static Map<String,Object> immutableCertificate(Map<String,Object> value) {
        return (Map<String,Object>)freeze(value,new IdentityHashMap<Object,Boolean>(),0);
    }
    private static Object freeze(Object x,IdentityHashMap<Object,Boolean> active,int depth) {
        if(depth>64)throw MathFailure.invalid("certificate nesting exceeds64");
        if(x==null||x instanceof String||x instanceof Boolean||x instanceof Integer||x instanceof Long||x instanceof Rational||x instanceof Enum)return x;
        if(active.put(x,Boolean.TRUE)!=null)throw MathFailure.invalid("cyclic certificate");
        try {
            if(x instanceof Map){Map<String,Object> y=new LinkedHashMap<>();for(Map.Entry<?,?> e:((Map<?,?>)x).entrySet()){if(!(e.getKey() instanceof String))throw MathFailure.invalid("string certificate keys required");y.put((String)e.getKey(),freeze(e.getValue(),active,depth+1));}return Collections.unmodifiableMap(y);}
            List<Object> y=new ArrayList<>();if(x instanceof List){for(Object v:(List<?>)x)y.add(freeze(v,active,depth+1));return Collections.unmodifiableList(y);}
            if(x.getClass().isArray()){for(int i=0;i<java.lang.reflect.Array.getLength(x);i++)y.add(freeze(java.lang.reflect.Array.get(x,i),active,depth+1));return Collections.unmodifiableList(y);}
            throw MathFailure.invalid("unsupported immutable certificate value "+x.getClass().getName());
        }finally{active.remove(x);}
    }
    public static String sha256(String s) { try { byte[] d = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8)); StringBuilder o = new StringBuilder(); for (byte x : d) o.append(String.format("%02x", x)); return o.toString(); } catch (Exception e) { throw new IllegalStateException(e); } }
    /** Small ordered-map builder for certificates. */
    public static final class C { final LinkedHashMap<String, Object> m = new LinkedHashMap<>(); public C put(String k, Object v) { m.put(k, v); return this; } public C putAll(Map<String, Object> o) { m.putAll(o); return this; } public Map<String, Object> map() { return m; } }
    public static final class H { final LinkedHashMap<String, String> m = new LinkedHashMap<>(); public H put(String k, boolean ok) { m.put(k, ok ? "PASS" : "FAIL"); return this; } public H na(String k) { m.put(k, "NOT_APPLICABLE"); return this; } public H nc(String k) { m.put(k, "NOT_CHECKED"); return this; } public Map<String, String> map() { return m; } public boolean all() { return !m.containsValue("FAIL") && !m.containsValue("NOT_CHECKED"); } }
    public static C c() { return new C(); }
    public static H h() { return new H(); }
}
