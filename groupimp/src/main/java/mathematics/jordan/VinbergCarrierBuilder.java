package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.topology.DerivationProvenance;

import java.util.*;

/**
 * Session 97 Block G builder (T7691-T7702): exact Vinberg carrier tests on the 107 W_0-orbit representatives of E8 Z5 supports (S96 algorithm B). Every quantity is computed from the
 * S94 E8 root data (doubled coordinates, simple-root coefficients, Z5 grade = alpha_5 coefficient mod 5) and the S94 cocycle; carriers are identified up to W_0 by canonical keys.
 */
public final class VinbergCarrierBuilder {
    private VinbergCarrierBuilder() {}
    static final List<String> QS = Collections.singletonList("Q-3.7.1");
    static final class Rep { List<Integer> S = new ArrayList<>(); }
    static List<Rep> reps() { return Session78Base.memo("s97vreps", () -> { Session96E8.Census c = Session96E8.algB(); Session96E8.Data d = Session96E8.data(); List<Rep> o = new ArrayList<>();
        for (List<Long> R : c.reps) for (long mask : R) { Rep r = new Rep(); for (long x = mask; x != 0; x &= x - 1) r.S.add(d.g1.get(Long.numberOfTrailingZeros(x))); o.add(r); } return o; }); }
    public static int representatives() { return reps().size(); }
    /** Raw exact input for independent re-checking (T7699): rep >= 0 gives the support roots (doubled coordinates); rep = -1 gives all 240 roots with their Z5 grades. */
    public static String rawData(int rep) { Session94Strat.E8 e = Session94Strat.e8(); StringBuilder b = new StringBuilder("{\"representative\": ").append(rep);
        if (rep >= 0) { if (rep >= reps().size()) throw MathFailure.invalid("representative must lie in -1.." + (reps().size() - 1)); b.append(", \"support\": ["); List<Integer> S = reps().get(rep).S;
            for (int i = 0; i < S.size(); i++) b.append(i == 0 ? "" : ", ").append(Arrays.toString(e.roots.get(S.get(i)))); return b.append("]}").toString(); }
        b.append(", \"roots\": ["); for (int k = 0; k < 240; k++) b.append(k == 0 ? "" : ", ").append(Arrays.toString(e.roots.get(k))); b.append("], \"grades\": [");
        for (int k = 0; k < 240; k++) b.append(k == 0 ? "" : ", ").append(e.grade[8 + k]); return b.append("]}").toString(); }
    static final class Cert { int size, psi, psiHat, psiS, c0, c1, rank; boolean pi, ss; String key; }
    static Cert cert(Rep rep) { Session94Strat.E8 e = Session94Strat.e8(); List<Integer> S = rep.S; int n = S.size(); Cert c = new Cert(); c.size = n;
        Rational[][] G = new Rational[n][n]; c.pi = true; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) { int g = Session94Strat.dot(e.roots.get(S.get(i)), e.roots.get(S.get(j))); G[i][j] = Rational.of(g); if (i != j && g > 0) c.pi = false; }
        Rational[][] Gi = Session96Base.inv(G); List<Integer> hat = new ArrayList<>(); Map<Integer, Integer> deg = new HashMap<>();
        for (int k = 0; k < 240; k++) { int[] b = e.roots.get(k); Rational[] rhs = new Rational[n]; for (int i = 0; i < n; i++) rhs[i] = Rational.of(Session94Strat.dot(b, e.roots.get(S.get(i)))); Rational[] co = Session96Base.mv(Gi, rhs);
            int[] back = new int[8]; boolean inSpan = true; Rational[] acc = new Rational[8]; Arrays.fill(acc, Rational.ZERO); for (int i = 0; i < n; i++) for (int x = 0; x < 8; x++) acc[x] = acc[x].add(co[i].multiply(Rational.of(e.roots.get(S.get(i))[x])));
            for (int x = 0; x < 8; x++) inSpan &= acc[x].equals(Rational.of(b[x])); if (!inSpan) continue; c.psi++;
            Rational dg = Rational.ZERO; boolean integral = true, nonneg = true, nonpos = true; for (Rational x : co) { dg = dg.add(x); if (!x.denominator().equals(java.math.BigInteger.ONE)) integral = false; if (x.signum() < 0) nonneg = false; if (x.signum() > 0) nonpos = false; }
            if (integral && (nonneg || nonpos)) c.psiS++;
            if (!dg.denominator().equals(java.math.BigInteger.ONE)) continue; int di = dg.numerator().intValueExact(); if (Math.floorMod(di, 5) != e.grade[8 + k]) continue; hat.add(k); deg.put(k, di); }
        c.psiHat = hat.size(); List<Integer> d0 = new ArrayList<>(), d1 = new ArrayList<>(); for (int k : hat) { if (deg.get(k) == 0) d0.add(k); if (deg.get(k) == 1) d1.add(k); }
        c.c0 = n + d0.size(); c.c1 = d1.size(); c.ss = Session96Base.det(G).signum() != 0;
        // ad e : c_0 -> c_1, columns h_j (coroots of S) and e_gamma (deg 0), rows deg-1 roots
        Map<Integer, Integer> row = new HashMap<>(); for (int i = 0; i < d1.size(); i++) row.put(d1.get(i), i); Rational[][] M = new Rational[Math.max(1, d1.size())][c.c0]; for (Rational[] r : M) Arrays.fill(r, Rational.ZERO);
        for (int j = 0; j < n; j++) for (int a : S) { Integer r = row.get(a); if (r != null) M[r][j] = M[r][j].add(Rational.of(Session94Strat.dot(e.roots.get(a), e.roots.get(S.get(j))))); }
        for (int g = 0; g < d0.size(); g++) { int gm = d0.get(g); for (int a : S) { int[] s = new int[8]; for (int x = 0; x < 8; x++) s[x] = e.roots.get(gm)[x] + e.roots.get(a)[x]; Integer k = e.index.get(Arrays.toString(s)); if (k == null) continue; Integer r = row.get(k);
                if (r == null) throw MathFailure.invalid("grading: deg 0 + deg 1 root outside c_1"); M[r][n + g] = M[r][n + g].add(Rational.of(Session94Strat.eps(e.coef.get(gm), e.coef.get(a), e.cartan))); } }
        c.rank = d1.isEmpty() ? 0 : Session96Base.rank(Arrays.asList(M));
        c.key = canonical(hat, deg); return c; }
    /** W_0 canonical key of the graded root set (Psi-hat, deg): lexicographic minimum over the W_0 permutation group of the 240 roots. */
    static String canonical(List<Integer> hat, Map<Integer, Integer> deg) { String best = null; for (int[] p : w0()) { long[] code = new long[hat.size()]; for (int i = 0; i < code.length; i++) code[i] = (long) p[hat.get(i)] * 64 + (deg.get(hat.get(i)) + 32); Arrays.sort(code); String s = Arrays.toString(code); if (best == null || s.compareTo(best) < 0) best = s; } return best; }
    static List<int[]> w0() { return Session78Base.memo("s97w0", () -> { Session94Strat.E8 e = Session94Strat.e8(); Session96E8.Data d = Session96E8.data(); List<int[]> gens = new ArrayList<>();
        for (int a : d.g0) { int[] p = new int[240]; for (int k = 0; k < 240; k++) p[k] = e.index.get(Arrays.toString(Session95Terminal.refl(e.roots.get(k), e.roots.get(a)))); gens.add(p); }
        Set<String> seen = new HashSet<>(); List<int[]> out = new ArrayList<>(); int[] id = new int[240]; for (int k = 0; k < 240; k++) id[k] = k; Deque<int[]> q = new ArrayDeque<>(); q.add(id); seen.add(Arrays.toString(id));
        while (!q.isEmpty()) { int[] x = q.poll(); out.add(x); for (int[] g : gens) { int[] y = new int[240]; for (int k = 0; k < 240; k++) y[k] = g[x[k]]; if (seen.add(Arrays.toString(y))) q.add(y); } } return out; }); }
    public static int w0Order() { return w0().size(); }
    static List<Cert> certs() { return Session78Base.memo("s97vcert", () -> { List<Cert> o = new ArrayList<>(); for (Rep r : reps()) o.add(cert(r)); return o; }); }
    public static VinbergCarrierResult carrier(int rep) { List<Cert> C = certs(); if (rep < -1 || rep >= C.size()) throw MathFailure.invalid("representative must lie in -1.." + (C.size() - 1));
        if (rep >= 0) { Cert c = C.get(rep); boolean car = c.pi && c.ss && c.c0 == c.c1 && c.rank == c.c1;
            String st = (car ? "VINBERG_CARRIER" : "NOT_A_CARRIER") + "[rep " + rep + ", |S| = " + c.size + ": |Psi| = " + c.psi + ", |Psi-hat| = " + c.psiHat + ", |Psi_S| = " + c.psiS + ", dim c_0 = " + c.c0 + ", dim c_1 = " + c.c1 + ", rank ad e = " + c.rank + "]";
            return new VinbergCarrierResult("e8-carrier-closure", DerivationProvenance.NATIVE, st, Collections.emptyList(), QS, rep, c.size, c.pi, c.psi, c.psiHat, c.psiS, c.c0, c.c1, c.rank, c.ss, car ? 1 : 0, car ? 1 : 0); }
        int car = 0, comp = 0, flat = 0, reg = 0; Set<String> keys = new HashSet<>(); for (Cert c : C) { boolean k = c.pi && c.ss && c.c0 == c.c1 && c.rank == c.c1; if (c.psiHat == c.psiS) comp++; if (c.c0 == c.c1) flat++; if (c.rank == c.c1) reg++; if (k) { car++; keys.add(c.key); } }
        String st = "E8_CARRIER_CENSUS[" + C.size() + " W_0-orbit representatives (|W_0| = " + w0Order() + "): complete-as-generated " + comp + ", locally flat " + flat + ", regular " + reg + ", carriers " + car + ", W_0-classes of carriers " + keys.size()
                + " (an upper bound for the support-type nilpotent G_0-orbits: G_0-conjugacy beyond W_0 not decided); |S| <= 8 = rank is exhaustive for supports; carriers without a root support not covered -> E8_CARRIER_CLASSIFICATION_PARTIAL; carrier <-> orbit by Vinberg 1979 EXTERNAL_THEOREM]";
        return new VinbergCarrierResult("e8-carrier-closure", DerivationProvenance.NATIVE, st, Collections.singletonList("Vinberg 1979 carrier theorem (external)"), QS, -1, 0, true, 0, 0, 0, 0, 0, 0, true, car, keys.size()); }
}
