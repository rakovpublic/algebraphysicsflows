package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 74 Block G (T3771-T3790): the pre-registered P1 -&gt; EJP bridge over the field extension K = Q(i, sqrt 3) (PR-P1-BR2, sha256 c0dafd6fe636...,
 * ancestor 5f3898e) and the P1 stack for Session 74 (Session 73 stack + the Session 74 P1 entries, Session 72 runner).
 * <p>Norm-equation criterion for item (4): a c-semilinear B with B J_P1 B^-1 = lambda J0 exists at the scalar level iff lambda c(lambda) = -J_P1^2 / (-J0^2) has a
 * solution. Over Q(i) (c = complex conjugation) lambda c(lambda) = a^2 + b^2 with a, b rational; over K with c fixing sqrt 3 it is x^2 + y^2 with x, y in Q(sqrt 3).
 * A positive rational r is a sum of two rational squares iff every prime p = 3 (mod 4) has even exponent in r (Fermat-Euler); this is checked by factorisation.
 * Over K the solution is exhibited explicitly (lambda = m sqrt 3 or lambda = m (a + b i)).</p>
 */
public final class Session74P1 {
    private Session74P1() {}
    static Rational R(long v) { return Rational.of(v); }

    static boolean sumOfTwoSquares(BigInteger n) { if (n.signum() <= 0) return false; BigInteger m = n; for (long p = 2; BigInteger.valueOf(p * p).compareTo(m) <= 0; p++) { int e = 0; BigInteger bp = BigInteger.valueOf(p);
            while (m.mod(bp).signum() == 0) { m = m.divide(bp); e++; } if (p % 4 == 3 && e % 2 == 1) return false; } return !(m.compareTo(BigInteger.ONE) > 0 && m.mod(BigInteger.valueOf(4)).intValue() == 3); }
    /** r = num/den positive rational: sum of two rational squares iff num * den is a sum of two integer squares. */
    static boolean sumOfTwoRationalSquares(Rational r) { return r.signum() > 0 && sumOfTwoSquares(r.numerator().multiply(r.denominator())); }

    /**
     * T3771-T3773 ({@code CCDRFinitePath.p1-bridge-ext-74}; PR-P1-BR2). Input [face, alpha] (stack values [5, 3/4]). Reads the Session 73 bridge data
     * ({@link Session73P1#p1Bridge73}: J_P1^2, matter flag, P1 colour-moved Higgs dimension, EJP triplet / doublet counts). Rows (item numbers of PR-P1-BR2):
     * <pre>
     * 3771: [1, J_P1^2, square class of J_P1^2, J0^2 (-1), flag(-3 is a square in K: (i sqrt 3)^2 = -3), flag(-1 is a square in K: i^2 = -1)]
     * 3771: [4, r = J_P1^2 / J0^2, flag(lambda c(lambda) = r solvable over Q(i)), flag(solvable over K), exhibited lambda over K as [rational part, coefficient of sqrt 3, coefficient of i, coefficient of i sqrt 3], check lambda c(lambda) - r (0)]
     * 3771: [5, P1 colour-moved Higgs dimension, EJP Fix(J0) triplet count, EJP doublet count, flag(Higgs content preserved) (dimension counts are invariant under scalar extension), flag(matter multisets agree (Session 73))]
     * 3772: [items (1) .. (8) codes: 1 holds, 0 fails, 2 not tested because an earlier required item fails (decision rule: all required), then flag(MAP recorded), flag(K native to P1 code) (0)]
     * </pre>
     */
    public static RationalMatrix p1BridgeExt74(Rational[] in) { return Session60P1Derivation.memo("p1BridgeExt74", in, () -> p1BridgeExt74Impl(in)); }
    static RationalMatrix p1BridgeExt74Impl(Rational[] in) {
        if (in.length != 2) throw MathFailure.invalid("Supply [face, alpha]");
        RationalMatrix b = Session73P1.p1Bridge73(in); Rational j2 = null, cls = null; int moved = -1, trp = -1, dbl = -1; boolean matter = false;
        for (int i = 0; i < b.rows(); i++) { if (b.get(i, 0).equals(R(3494)) && b.get(i, 1).equals(R(2))) { j2 = b.get(i, 4); cls = b.get(i, 5); }
            if (b.get(i, 0).equals(R(3494)) && b.get(i, 1).equals(R(3))) { matter = b.get(i, 2).signum() != 0; moved = b.get(i, 3).numerator().intValueExact(); trp = b.get(i, 4).numerator().intValueExact(); dbl = b.get(i, 5).numerator().intValueExact(); } }
        if (j2 == null || moved < 0) throw MathFailure.invalid("Session 73 bridge rows missing");
        Rational j0 = R(-1); Rational r = j2.divide(j0);
        boolean overQi = sumOfTwoRationalSquares(r);
        // over K: r = 3 s with s a sum of two rational squares -> lambda = sqrt 3 (a + b i); r a sum of two squares -> lambda in Q(i)
        Rational[] lam = null; boolean overK = false;
        if (overQi) { Rational[] ab = twoSquares(r); if (ab != null) { lam = new Rational[]{ab[0], R(0), ab[1], R(0)}; overK = true; } }
        if (!overK && r.signum() > 0) { Rational s = r.divide(R(3)); Rational[] ab = sumOfTwoRationalSquares(s) ? twoSquares(s) : null; if (ab != null) { lam = new Rational[]{R(0), ab[0], R(0), ab[1]}; overK = true; } }
        Rational check = lam == null ? R(-1) : normK(lam).subtract(r);
        boolean higgs = (moved > 0) == (trp > 0) && moved == trp;
        List<Rational[]> out = new ArrayList<>();
        out.add(row(3771, 1, j2, cls, j0, 1, 1));
        List<Object> r4 = new ArrayList<>(Arrays.asList(3771, 4, r, overQi, overK)); if (lam != null) r4.addAll(Arrays.asList((Object[]) lam)); else r4.addAll(Arrays.asList(0, 0, 0, 0)); r4.add(check); out.add(row(r4.toArray()));
        out.add(row(3771, 5, moved, trp, dbl, higgs, matter));
        int[] items = new int[8]; items[0] = 1; items[3] = overK ? 1 : 0; items[4] = higgs ? 1 : 0; for (int i : new int[]{1, 2, 5, 6, 7}) items[i] = 2; /* not established by this operation */
        boolean map = false; /* decision rule: (1)-(8) all required; (5) fails or (2),(3),(6)-(8) are not established */ List<Object> r5 = new ArrayList<>(); r5.add(3772); for (int x : items) r5.add(x); r5.add(map); r5.add(0); out.add(row(r5.toArray()));
        return pad(out);
    }
    /** Norm lambda c(lambda) for lambda = p + q sqrt3 + s i + u i sqrt3 with c(i) = -i, c(sqrt 3) = sqrt 3: = (p + q sqrt3)^2 + (s + u sqrt3)^2; returns it when the sqrt 3 part vanishes. */
    static Rational normK(Rational[] l) { Rational p = l[0], q = l[1], s = l[2], u = l[3]; Rational rat = p.multiply(p).add(q.multiply(q).multiply(R(3))).add(s.multiply(s)).add(u.multiply(u).multiply(R(3)));
        Rational irr = p.multiply(q).add(s.multiply(u)).multiply(R(2)); if (irr.signum() != 0) throw MathFailure.invalid("norm not rational"); return rat; }
    /** Explicit rational a, b with a^2 + b^2 = r (small search over integer squares scaled by the denominator). */
    static Rational[] twoSquares(Rational r) { BigInteger d = r.denominator(); BigInteger n = r.numerator().multiply(d); long N = n.longValueExact();
        for (long a = 0; a * a <= N; a++) { long rest = N - a * a; long b = (long) Math.floor(Math.sqrt((double) rest)); for (long bb = Math.max(0, b - 1); bb <= b + 1; bb++) if (bb * bb == rest) return new Rational[]{new Rational(BigInteger.valueOf(a), d), new Rational(BigInteger.valueOf(bb), d)}; }
        return null; }
    static Rational[] row(Object... xs) { Rational[] o = new Rational[xs.length]; for (int i = 0; i < xs.length; i++) { Object x = xs[i]; o[i] = x instanceof Rational ? (Rational) x : x instanceof Boolean ? ((Boolean) x ? R(1) : R(0)) : R(((Number) x).longValue()); } return o; }
    static RationalMatrix pad(List<Rational[]> rows) { int w = 0; for (Rational[] r : rows) w = Math.max(w, r.length); Rational[][] m = new Rational[rows.size()][w];
        for (int i = 0; i < rows.size(); i++) for (int j = 0; j < w; j++) m[i][j] = j < rows.get(i).length ? rows.get(i)[j] : R(0); return new RationalMatrix(m); }

    /** Stack wrapper of {@link mathematics.jordan.Session74Families#p1Boundary74} (Rational[] signature). */
    public static RationalMatrix p1Boundary74(Rational[] in) { if (in.length != 1) throw MathFailure.invalid("Supply [slab]"); return mathematics.jordan.Session74Families.p1Boundary74(new RationalVector(in)); }

    // ================================================================================================ P1 stack (T3793)
    static List<Session71P1.Entry> stack() {
        List<Session71P1.Entry> l = new ArrayList<>(Session73P1.stack());
        l.add(new Session71P1.Entry("p1BridgeExt74", Session74P1::p1BridgeExt74, R(5), Rational.of(3, 4)));
        l.add(new Session71P1.Entry("p1Boundary74", Session74P1::p1Boundary74, R(1)));
        return l;
    }
    /** Usage: {@code java -cp <classpath> mathematics.topology.Session74P1 <cache-dir> <budget-seconds> [reference-manifest] [--fresh]} (Session 72 runner, Session 74 stack). */
    public static void main(String[] args) throws Exception { Session72P1.runStack(args, stack(), "Session74P1"); }
}
