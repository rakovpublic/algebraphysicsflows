package mathematics.topology;

import mathematics.numbers.Rational;

import java.util.List;

/** Session 97: minimal deterministic JSON object writer for typed-result evidence export (insertion order; rationals as strings). */
public final class TypedJson {
    private final StringBuilder b = new StringBuilder("{"); private boolean first = true;
    private TypedJson k(String key) { if (!first) b.append(','); first = false; b.append(q(key)).append(':'); return this; }
    static String q(String s) { StringBuilder o = new StringBuilder("\""); for (char c : s.toCharArray()) { if (c == '"' || c == '\\') o.append('\\').append(c); else if (c < 32) o.append(String.format("\\u%04x", (int) c)); else o.append(c); } return o.append('"').toString(); }
    public TypedJson s(String key, String v) { k(key); b.append(v == null ? "null" : q(v)); return this; }
    public TypedJson i(String key, long v) { k(key); b.append(v); return this; }
    public TypedJson z(String key, boolean v) { k(key); b.append(v); return this; }
    public TypedJson r(String key, Rational v) { return s(key, v == null ? null : v.toString()); }
    public TypedJson raw(String key, String json) { k(key); b.append(json); return this; }
    public TypedJson ss(String key, List<String> v) { k(key); b.append('['); for (int x = 0; x < v.size(); x++) b.append(x > 0 ? "," : "").append(q(v.get(x))); b.append(']'); return this; }
    public TypedJson ii(String key, int[] v) { k(key); b.append('['); for (int x = 0; x < v.length; x++) b.append(x > 0 ? "," : "").append(v[x]); b.append(']'); return this; }
    public TypedJson rr(String key, Rational[] v) { k(key); b.append('['); for (int x = 0; x < v.length; x++) b.append(x > 0 ? "," : "").append(q(v[x].toString())); b.append(']'); return this; }
    public TypedJson rm(String key, Rational[][] v) { k(key); b.append('['); for (int x = 0; x < v.length; x++) { b.append(x > 0 ? "," : "").append('['); for (int y = 0; y < v[x].length; y++) b.append(y > 0 ? "," : "").append(q(v[x][y].toString())); b.append(']'); } b.append(']'); return this; }
    public TypedJson im(String key, int[][] v) { k(key); b.append('['); for (int x = 0; x < v.length; x++) { b.append(x > 0 ? "," : "").append('['); for (int y = 0; y < v[x].length; y++) b.append(y > 0 ? "," : "").append(v[x][y]); b.append(']'); } b.append(']'); return this; }
    public String close() { return b.append('}').toString(); }
}
