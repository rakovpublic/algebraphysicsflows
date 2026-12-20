package mathematics.jordan;

import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 95 exact sparse polynomials over Q with a budgeted Buchberger algorithm (Rule 135, PR-ALG95). Monomials are exponent arrays (at most 24 variables); orders grevlex and lex;
 * Buchberger criterion 1 (coprime leading monomials) and the chain criterion 2; reduced Groebner bases; normal form and ideal membership; Hilbert series numerators of monomial ideals by the
 * standard recursion HN(M) = HN(M \ m) - t^deg(m) HN((M \ m) : m), Krull dimension and degree from the reduced numerator. Budget overrun throws {@link Budget} (reported as BLOCKED_WITH_EXACT_REASON).
 */
final class Session95Poly {
    private Session95Poly() {}
    static final class Budget extends RuntimeException { Budget(String m) { super(m); } }
    static final class Mono { final int[] e; final int deg; final int hash; Mono(int[] e) { this.e = e; int d = 0; for (int x : e) d += x; deg = d; hash = Arrays.hashCode(e); }
        @Override public boolean equals(Object o) { return o instanceof Mono && Arrays.equals(e, ((Mono) o).e); } @Override public int hashCode() { return hash; }
        Mono mul(Mono b) { int[] c = new int[e.length]; for (int i = 0; i < e.length; i++) c[i] = e[i] + b.e[i]; return new Mono(c); }
        boolean divides(Mono b) { for (int i = 0; i < e.length; i++) if (e[i] > b.e[i]) return false; return true; }
        Mono div(Mono b) { int[] c = new int[e.length]; for (int i = 0; i < e.length; i++) c[i] = e[i] - b.e[i]; return new Mono(c); }
        Mono lcm(Mono b) { int[] c = new int[e.length]; for (int i = 0; i < e.length; i++) c[i] = Math.max(e[i], b.e[i]); return new Mono(c); }
        boolean coprime(Mono b) { for (int i = 0; i < e.length; i++) if (e[i] > 0 && b.e[i] > 0) return false; return true; } }
    /** grevlex (lex = false) or lex (lex = true), descending. */
    static Comparator<Mono> order(boolean lex) { return (a, b) -> { if (!lex) { if (a.deg != b.deg) return Integer.compare(b.deg, a.deg); for (int i = a.e.length - 1; i >= 0; i--) if (a.e[i] != b.e[i]) return Integer.compare(a.e[i], b.e[i]); return 0; }
        for (int i = 0; i < a.e.length; i++) if (a.e[i] != b.e[i]) return Integer.compare(b.e[i], a.e[i]); return 0; }; }
    static final class P { final TreeMap<Mono, Rational> t; final int n; final Comparator<Mono> ord; P(int n, Comparator<Mono> ord) { this.n = n; this.ord = ord; t = new TreeMap<>(ord); }
        boolean isZero() { return t.isEmpty(); } Mono lm() { return t.firstKey(); } Rational lc() { return t.firstEntry().getValue(); }
        P copy() { P o = new P(n, ord); o.t.putAll(t); return o; }
        void addTerm(Mono m, Rational c) { Rational x = t.get(m); Rational y = x == null ? c : x.add(c); if (y.signum() == 0) t.remove(m); else t.put(m, y); }
        P add(P b, Rational s, Mono shift) { P o = copy(); for (Map.Entry<Mono, Rational> en : b.t.entrySet()) o.addTerm(shift == null ? en.getKey() : en.getKey().mul(shift), en.getValue().multiply(s)); return o; }
        P monic() { P o = new P(n, ord); Rational l = lc(); for (Map.Entry<Mono, Rational> en : t.entrySet()) o.t.put(en.getKey(), en.getValue().divide(l)); return o; }
        P mul(P b) { P o = new P(n, ord); for (Map.Entry<Mono, Rational> x : t.entrySet()) for (Map.Entry<Mono, Rational> y : b.t.entrySet()) o.addTerm(x.getKey().mul(y.getKey()), x.getValue().multiply(y.getValue())); return o; }
        int deg() { int d = -1; for (Mono m : t.keySet()) d = Math.max(d, m.deg); return d; }
        Rational eval(Rational[] x) { Rational s = Rational.ZERO; for (Map.Entry<Mono, Rational> en : t.entrySet()) { Rational v = en.getValue(); for (int i = 0; i < n; i++) if (en.getKey().e[i] > 0) v = v.multiply(x[i].pow(en.getKey().e[i])); s = s.add(v); } return s; }
        @Override public String toString() { StringBuilder b = new StringBuilder(); for (Map.Entry<Mono, Rational> en : t.entrySet()) b.append(en.getValue()).append(Arrays.toString(en.getKey().e)).append(' '); return b.toString().trim(); } }
    static P var(int n, Comparator<Mono> ord, int i) { int[] e = new int[n]; e[i] = 1; P p = new P(n, ord); p.t.put(new Mono(e), Rational.ONE); return p; }
    static P constant(int n, Comparator<Mono> ord, Rational c) { P p = new P(n, ord); if (c.signum() != 0) p.t.put(new Mono(new int[n]), c); return p; }
    /** Full reduction of f modulo G. */
    static P reduce(P f, List<P> G) { P r = new P(f.n, f.ord), p = f.copy(); outer:
        while (!p.isZero()) { Mono m = p.lm(); Rational c = p.lc(); for (P g : G) if (g.lm().divides(m)) { p = p.add(g, c.divide(g.lc()).negate(), m.div(g.lm())); continue outer; } r.addTerm(m, c); p.t.remove(m); }
        return r; }
    static final class GB { List<P> basis = new ArrayList<>(); int pairs, zero, crit1, crit2, added; }
    /** Buchberger with criteria 1 and 2 and a budget on S-pairs and basis size; returns the reduced Groebner basis. */
    static GB groebner(List<P> F, int maxPairs, int maxBasis) { GB gb = new GB(); List<P> G = new ArrayList<>(); for (P f : F) if (!f.isZero()) G.add(f.monic());
        Deque<int[]> pairs = new ArrayDeque<>(); for (int i = 0; i < G.size(); i++) for (int j = i + 1; j < G.size(); j++) pairs.add(new int[]{i, j}); Set<String> done = new HashSet<>();
        while (!pairs.isEmpty()) { int[] pr = pairs.poll(); int i = pr[0], j = pr[1]; P a = G.get(i), b = G.get(j); done.add(i + ":" + j);
            if (a.lm().coprime(b.lm())) { gb.crit1++; continue; } Mono l = a.lm().lcm(b.lm()); boolean chain = false;
            for (int k = 0; k < G.size() && !chain; k++) if (k != i && k != j && G.get(k).lm().divides(l) && done.contains(Math.min(i, k) + ":" + Math.max(i, k)) && done.contains(Math.min(j, k) + ":" + Math.max(j, k))) chain = true;
            if (chain) { gb.crit2++; continue; } if (++gb.pairs > maxPairs) throw new Budget("S-pair budget " + maxPairs + " exceeded");
            P s = new P(a.n, a.ord).add(a, Rational.ONE.divide(a.lc()), l.div(a.lm())).add(b, Rational.ONE.divide(b.lc()).negate(), l.div(b.lm()));
            P r = reduce(s, G); if (r.isZero()) { gb.zero++; continue; } r = r.monic(); G.add(r); gb.added++; if (G.size() > maxBasis) throw new Budget("basis budget " + maxBasis + " exceeded");
            for (int k = 0; k < G.size() - 1; k++) pairs.add(new int[]{k, G.size() - 1}); }
        // minimal + reduced
        List<P> min = new ArrayList<>(); for (int i = 0; i < G.size(); i++) { boolean red = false; for (int j = 0; j < G.size(); j++) if (j != i && G.get(j).lm().divides(G.get(i).lm()) && (!G.get(i).lm().equals(G.get(j).lm()) || j < i)) red = true; if (!red) min.add(G.get(i)); }
        for (int i = 0; i < min.size(); i++) { List<P> rest = new ArrayList<>(min); rest.remove(i); P h = min.get(i); P lead = new P(h.n, h.ord); lead.t.put(h.lm(), h.lc()); P tail = h.copy(); tail.t.remove(h.lm());
            gb.basis.add(lead.add(reduce(tail, rest), Rational.ONE, null).monic()); }
        gb.basis.sort((x, y) -> x.ord.compare(x.lm(), y.lm())); return gb; }
    static boolean member(P f, List<P> gb) { return reduce(f, gb).isZero(); }

    // ------------------------------------------------------------------------------------------------------------ Hilbert series of monomial ideals
    /** Numerator K(t) (coefficients, index = degree) of the Hilbert series K(t) / (1 - t)^n of Q[x_1..x_n] / (monomials). */
    static long[] hilbertNumerator(List<Mono> gens) { List<Mono> m = minimal(gens); return hn(m); }
    static List<Mono> minimal(List<Mono> g) { List<Mono> o = new ArrayList<>(); for (int i = 0; i < g.size(); i++) { boolean red = false; for (int j = 0; j < g.size(); j++) if (j != i && g.get(j).divides(g.get(i)) && (!g.get(j).equals(g.get(i)) || j < i)) red = true; if (!red) o.add(g.get(i)); } return o; }
    private static long[] hn(List<Mono> M) { if (M.isEmpty()) return new long[]{1};
        boolean pure = true; for (Mono x : M) { int nz = 0; for (int v : x.e) if (v > 0) nz++; if (nz > 1) { pure = false; break; } }
        if (pure) { long[] r = {1}; for (Mono x : M) { long[] f = new long[x.deg + 1]; f[0] = 1; f[x.deg] -= 1; r = pmul(r, f); } return r; }
        Mono last = M.get(M.size() - 1); List<Mono> rest = new ArrayList<>(M.subList(0, M.size() - 1)); List<Mono> q = new ArrayList<>(); for (Mono x : rest) q.add(x.lcm(last).div(last));
        long[] a = hn(minimal(rest)), b = hn(minimal(q)); long[] sh = new long[b.length + last.deg]; for (int i = 0; i < b.length; i++) sh[i + last.deg] = b[i]; return psub(a, sh); }
    static long[] pmul(long[] a, long[] b) { long[] c = new long[a.length + b.length - 1]; for (int i = 0; i < a.length; i++) for (int j = 0; j < b.length; j++) c[i + j] += a[i] * b[j]; return c; }
    static long[] psub(long[] a, long[] b) { long[] c = new long[Math.max(a.length, b.length)]; for (int i = 0; i < a.length; i++) c[i] += a[i]; for (int i = 0; i < b.length; i++) c[i] -= b[i]; int d = c.length; while (d > 1 && c[d - 1] == 0) d--; return Arrays.copyOf(c, d); }
    /** [Krull dimension, degree, reduced numerator...]: divide K(t) by (1 - t) while K(1) = 0. */
    static long[] dimDeg(long[] K, int n) { long[] k = K.clone(); int dim = n; while (true) { long s = 0; for (long x : k) s += x; if (s != 0 || k.length == 1 && k[0] == 0) break; long[] q = new long[k.length - 1]; long acc = 0; for (int i = 0; i < q.length; i++) { acc += k[i]; q[i] = acc; } k = q; dim--; }
        long deg = 0; for (long x : k) deg += x; long[] o = new long[k.length + 2]; o[0] = dim; o[1] = deg; System.arraycopy(k, 0, o, 2, k.length); return o; }
    static List<Mono> leading(List<P> G) { List<Mono> o = new ArrayList<>(); for (P g : G) o.add(g.lm()); return o; }
    /** Hilbert function value at degree d from the numerator: coefficient of t^d in K(t) / (1 - t)^n. */
    static BigInteger hilbertFunction(long[] K, int n, int d) { BigInteger s = BigInteger.ZERO; for (int i = 0; i < K.length && i <= d; i++) s = s.add(BigInteger.valueOf(K[i]).multiply(binom(d - i + n - 1, n - 1))); return s; }
    static BigInteger binom(int a, int b) { if (b < 0 || a < b) return BigInteger.ZERO; BigInteger r = BigInteger.ONE; for (int i = 0; i < b; i++) r = r.multiply(BigInteger.valueOf(a - i)).divide(BigInteger.valueOf(i + 1)); return r; }
}
