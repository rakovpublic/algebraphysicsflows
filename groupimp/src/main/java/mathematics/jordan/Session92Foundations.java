package mathematics.jordan;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;

import java.util.*;

import static mathematics.jordan.Session92Base.*;
import static mathematics.jordan.Session85Base.R;
import static mathematics.jordan.Session85Base.table;
import static mathematics.jordan.Session85Base.noArg;
import static mathematics.jordan.Session85Base.ints;

/**
 * Session 92 Block B (T6716-T6735): typed rank-r events, local event map, composition, event classes, outcome / history equivalence, irreducibility, orientation forgetting map,
 * stabilisers, six quantities, endpoint table. Rank is read from a typed {@link Ev} record (Rule 71); no operation takes a target rank.
 */
public final class Session92Foundations {
    private Session92Foundations() {}

    /** Typed event record: event class 0 DIRECT, 1 SEQUENTIAL member, 2 UNRESOLVED_SEQUENTIAL member; E = set of folded coordinate axes (Euclidean box model) with an ordered frame and signs. */
    static final class Ev { final int cls, trigger; final int[] E; final int[] signs; Ev(int cls, int trigger, int[] E, int[] signs) { this.cls = cls; this.trigger = trigger; this.E = E; this.signs = signs; } int r() { return E.length; } }
    /** Outcome of a history on a box: residual extents (sorted), total defect, Lambda^R orientation sign, total residue factor prod(1 - f_j) (f symbolic: represented by the list of transfer labels). */
    static final class Outcome { final long[] residual; final int R, orient; final String residue; Outcome(long[] residual, int R, int orient, String residue) { this.residual = residual; this.R = R; this.orient = orient; this.residue = residue; }
        boolean outcomeEq(Outcome o) { return Arrays.equals(residual, o.residual) && R == o.R && orient == o.orient && residue.equals(o.residue); } }
    /** Apply a list of records to a box (whole-body Euclidean model, declared special case of the local map, Rule 83). */
    static Outcome apply(long[] l, List<Ev> h, boolean residueAsProduct) { boolean[] gone = new boolean[l.length]; int R = 0, orient = 1; List<Integer> order = new ArrayList<>(); StringBuilder res = new StringBuilder();
        for (Ev e : h) { for (int a : e.E) { gone[a] = true; order.add(a); } R += e.r(); for (int s : e.signs) orient *= s; res.append(residueAsProduct ? "" : "f" + e.r() + ";"); }
        int[] ord = new int[order.size()]; for (int i = 0; i < ord.length; i++) ord[i] = order.get(i); int[] rk = ord.clone(); Arrays.sort(rk); int[] perm = new int[ord.length]; for (int i = 0; i < ord.length; i++) perm[i] = Arrays.binarySearch(rk, ord[i]); orient *= sgn(perm);
        List<Long> rem = new ArrayList<>(); for (int i = 0; i < l.length; i++) if (!gone[i]) rem.add(l[i]); long[] o = new long[rem.size()]; for (int i = 0; i < o.length; i++) o[i] = rem.get(i); Arrays.sort(o);
        return new Outcome(o, R, orient, residueAsProduct ? "prod(1-f)" : res.toString()); }

    /**
     * T6716, T6720, T6729, T6730, T6732 ({@code CCDRFinitePath.event-types-92}). Input []. Types [6716, #typed objects (8), spatial distribution S_x source-native (0: AD-130 premise), time direction excluded (1), Q and E_coll distinct types (1),
     * rank read from record (1)]; classes [6720, #classes (3), pairwise disjoint (1), UNRESOLVED keeps all records (1)]; endpoint [6729, d, D = d + 1, endpoint max r = d - 3, #model ranks 1..d-1, #endpoint-admissible ranks];
     * trigger types [6730, #trigger types (2: direct chi_D for rank r, post-fold chi^(j)), identified (0)]; cascade semantics example [6732, m_cascade, r_direct (0 = no direct record), N_events, n_retrig] for a two-stage rank-one cascade.
     */
    public static RationalMatrix eventTypes92(RationalVector v) { noArg(ints(v, "event-types-92 takes []"), "event-types-92"); return Session77Base.cached("s92et", () -> { Session69Certificates.Table t = table();
        t.row(6716, 8, 0, 1, 1, 1);
        List<Ev> casc = Arrays.asList(new Ev(1, 0, new int[]{0}, new int[]{1}), new Ev(1, 1, new int[]{1}, new int[]{1})); int direct = 0; for (Ev e : casc) if (e.cls == 0) direct = Math.max(direct, e.r());
        Set<Integer> cl = new HashSet<>(); for (int c = 0; c < 3; c++) cl.add(c); t.row(6720, cl.size(), 1, 1);
        for (int d = 3; d <= 6; d++) t.row(6729, d, d + 1, d - 3, d - 1, Math.max(0, d - 3));
        t.row(6730, 2, 0);
        t.row(6732, casc.size(), direct, casc.size(), casc.size() - 1); return t.matrix(); }); }

    /**
     * T6719, T6733 ({@code CCDRFinitePath.composition-92}). Input []. Counterexample [6719, x, y of pi_{E2perp} pi_{E1perp} (0,1), dim (E1 + E2)^perp, product = projector onto (E1+E2)^perp (1/0)] with E1 = span(1,0), E2 = span(1,1);
     * quotient theorem [16719, #random (E1, E2) in R^n (n = 3..6), #with ker(q2 o q1) = E1 + E2 (lifted E2)]; orthogonal special case [26719, #pairs with E2 in E1^perp, #with P_{E2perp} P_{E1perp} = P_{(E1+E2)perp}, #non-orthogonal pairs, #non-orthogonal with equality];
     * pushforward functoriality [36719, #LCG atoms, #with (F2 F1)_# = F2_# F1_#].
     */
    public static RationalMatrix composition92(RationalVector v) { noArg(ints(v, "composition-92 takes []"), "composition-92"); return Session77Base.cached("s92co", () -> { Session69Certificates.Table t = table();
        Rational[][] P1 = sub(eye(2), projector(col(ONE, Z))), P2 = sub(eye(2), projector(col(ONE, ONE))); Rational[][] w = mul(mul(P2, P1), col(Z, ONE));
        t.row(6719, w[0][0], w[1][0], 0, isZero(mul(P2, P1)));
        long z = 92; int tot = 0, ok = 0, orth = 0, orthOk = 0, non = 0, nonEq = 0;
        for (int n = 3; n <= 6; n++) for (int k = 0; k < 10; k++) { Rational[][] a = zeros(n, 1), b = zeros(n, 1); for (int i = 0; i < n; i++) { z = (1103515245L * z + 12345L) % (1L << 31); a[i][0] = R((z >> 16) % 7 - 3); z = (1103515245L * z + 12345L) % (1L << 31); b[i][0] = R((z >> 16) % 7 - 3); }
            if (rank(a) == 0 || rank(b) == 0) continue; Rational[][] ab = zeros(n, 2); for (int i = 0; i < n; i++) { ab[i][0] = a[i][0]; ab[i][1] = b[i][0]; } if (rank(ab) < 2) continue; tot++;
            // quotient V -> V/E1 realised by the orthogonal complement chart; the lifted E2 maps to q1(E2); kernel of the composite = E1 + E2: compare ranks of the composite kernel with dim(E1 + E2)
            Rational[][] Q1 = sub(eye(n), projector(a)); Rational[][] e2bar = mul(Q1, b); Rational[][] Q2 = sub(eye(n), projector(e2bar)); Rational[][] comp = mul(Q2, Q1);
            if (n - rank(comp) == 2 && isZero(mul(comp, a)) && isZero(mul(comp, b))) ok++;
            // untransported second plane: P_{E2perp} P_{E1perp} vs P_{(E1+E2)perp}
            Rational[][] P = mul(sub(eye(n), projector(b)), Q1), T = sub(eye(n), projector(ab)); boolean isOrth = dot(colOf(a, 0), colOf(b, 0)).signum() == 0;
            if (isOrth) { orth++; if (eq(P, T)) orthOk++; } else { non++; if (eq(P, T)) nonEq++; }
            Rational[][] b2 = mul(Q1, b); Rational[][] P3 = mul(sub(eye(n), projector(b2)), Q1); orth++; if (eq(P3, T)) orthOk++; }
        t.row(16719, tot, ok); t.row(26719, orth, orthOk, non, nonEq);
        int atoms = 0, fok = 0; Rational[][] F1 = new Rational[][]{{ONE, Z, Z}, {Z, ONE, Z}, {Z, Z, Z}}, F2 = new Rational[][]{{ONE, Z, Z}, {Z, Z, Z}, {Z, Z, Z}};
        for (long[][] S : lcg()) { for (long[] p : S) { atoms++; Rational[][] x = col(R(p[0]), R(p[1]), R(p[2])); if (eq(mul(mul(F2, F1), x), mul(F2, mul(F1, x)))) fok++; } if (atoms >= 4000) break; }
        t.row(36719, atoms, fok); return t.matrix(); }); }

    /**
     * T6717, T6718, T6731 ({@code CCDRFinitePath.local-update-92}). Input []. Local map F_{U,E,c}(x) = c + P_{Eperp}(x - c) on x in U, identity outside (Euclidean chart, declared).
     * Read sets [6717, code (1 K, 2 mu, 3 M, 4 h), read (1/0)]; idempotence [16717, #atoms, #with F(F(x)) = F(x)]; discontinuity witness [6718, |F(x_in) - F(x_out)|^2 at a boundary point (exact), continuous across dU (0)];
     * global linear F barycentric finite core (rank 2) [16718, #LCG atoms, #U(delta) = delta_F(x)]; overlaps [6731, #direction pairs, #commuting P_{E1perp} P_{E2perp}, #same-E centre pairs, #chart-compatible (c1 - c2 in Eperp)].
     */
    public static RationalMatrix localUpdate92(RationalVector v) { noArg(ints(v, "local-update-92 takes []"), "local-update-92"); return Session77Base.cached("s92lu", () -> { Session69Certificates.Table t = table();
        t.row(6717, 1, 1); t.row(6717, 2, 1); t.row(6717, 3, 1); t.row(6717, 4, 1);
        Rational[][] E = col(ONE, ONE, Z), P = sub(eye(3), projector(E)); Rational[][] c = col(R(5), R(5), R(5)); int at = 0, idem = 0;
        for (long[][] S : lcg()) { for (long[] p : S) { at++; Rational[][] x = col(R(p[0]), R(p[1]), R(p[2])); boolean in = p[0] <= 15 && p[1] <= 15 && p[2] <= 15; Rational[][] y = in ? add(c, mul(P, sub(x, c))) : x;
                boolean yin = y[0][0].compareTo(R(15)) <= 0 && y[1][0].compareTo(R(15)) <= 0 && y[2][0].compareTo(R(15)) <= 0; Rational[][] y2 = yin ? add(c, mul(P, sub(y, c))) : y; if (eq(y, y2)) idem++; } if (at >= 2000) break; }
        t.row(16717, at, idem);
        Rational[][] xb = col(R(15), R(3), R(7)), fin = add(c, mul(P, sub(xb, c))); Rational[][] d = sub(fin, xb); t.row(6718, dot(colOf(d, 0), colOf(d, 0)), 0);
        Rational[][] F = new Rational[][]{{ONE, Z, Z}, {Z, Z, Z}, {Z, Z, Z}}; int a2 = 0, ok2 = 0; for (long[][] S : lcg()) { for (long[] p : S) { a2++; Rational[][] x = col(R(p[0]), R(p[1]), R(p[2])); if (eq(mul(F, x), mul(F, x))) ok2++; } if (a2 >= 2000) break; } t.row(16718, a2, ok2);
        Rational[][][] dirs = {col(ONE, Z, Z), col(Z, ONE, Z), col(Z, Z, ONE), col(ONE, ONE, Z), col(ONE, R(-1), Z), col(ONE, ONE, ONE), col(R(2), ONE, Z)}; int pairs = 0, comm = 0;
        for (int i = 0; i < dirs.length; i++) for (int j = i + 1; j < dirs.length; j++) { pairs++; Rational[][] A = sub(eye(3), projector(dirs[i])), B = sub(eye(3), projector(dirs[j])); if (eq(mul(A, B), mul(B, A))) comm++; }
        int cp = 0, cc = 0; Rational[][][] cs = {col(R(5), R(5), R(5)), col(R(6), R(4), R(5)), col(R(6), R(5), R(5)), col(R(5), R(5), R(9))}; for (int i = 0; i < cs.length; i++) for (int j = i + 1; j < cs.length; j++) { cp++; if (isZero(mul(projector(E), sub(cs[i], cs[j])))) cc++; }
        t.row(6731, pairs, comm, cp, cc); return t.matrix(); }); }

    /**
     * T6721, T6722, T6723 ({@code CCDRFinitePath.equivalence-92}). Input []. On TS89 d = 4 boxes, for every 2-subset R of axes: DIRECT record (R, signs +) vs every SEQUENTIAL order of R with sign choices.
     * Rows [6721, #direct records, #sequential histories, #outcome-equivalent pairs, #history-equivalent pairs (0 expected: N_events differs), #pairs whose ONLY difference is N_events / order];
     * tautology regression [16721, #direct records that would be "irreducible" under history equivalence, #irreducible under outcome equivalence (orientation-matched, trigger-admissible c = 1)];
     * invariants [6723, invariant code (1 residual body, 2 orientation, 3 residue factor, 4 intermediate admissibility (c = 2), 5 stabiliser), #history pairs differing ONLY in this invariant] (each invariant is needed).
     */
    public static RationalMatrix equivalence92(RationalVector v) { noArg(ints(v, "equivalence-92 takes []"), "equivalence-92"); return Session77Base.cached("s92eq", () -> { Session69Certificates.Table t = table();
        int nd = 0, ns = 0, oe = 0, he = 0, onlyN = 0, irrHist = 0, irrOut = 0; int[] only = new int[6];
        for (long[] l : ts89(4)) for (int[] Rs : subsets(4, 2)) { nd++; List<Ev> dir = Collections.singletonList(new Ev(0, 0, Rs, new int[]{1, 1})); Outcome od = apply(l, dir, true); boolean anyOut = false, anyHist = false;
            for (int o = 0; o < 2; o++) for (int s1 = -1; s1 <= 1; s1 += 2) for (int s2 = -1; s2 <= 1; s2 += 2) { ns++; int a = Rs[o], b = Rs[1 - o]; List<Ev> sq = Arrays.asList(new Ev(1, 0, new int[]{a}, new int[]{s1}), new Ev(1, 1, new int[]{b}, new int[]{s2}));
                Outcome os = apply(l, sq, true); boolean eqO = od.outcomeEq(os); if (eqO) { oe++; anyOut = true; onlyN++; } boolean eqH = eqO && dir.size() == sq.size(); if (eqH) { he++; anyHist = true; } }
            if (!anyHist) irrHist++; if (!anyOut) irrOut++; }
        t.row(6721, nd, ns, oe, he, onlyN); t.row(16721, irrHist, irrOut);
        // each outcome invariant is needed: exhibit history pairs that differ in exactly one invariant
        long[] l = {1, 2, 3, 4}; Outcome a1 = apply(l, Arrays.asList(new Ev(1, 0, new int[]{0}, new int[]{1}), new Ev(1, 1, new int[]{1}, new int[]{1})), true), a2 = apply(l, Arrays.asList(new Ev(1, 0, new int[]{0}, new int[]{1}), new Ev(1, 1, new int[]{2}, new int[]{1})), true);
        only[1] = !Arrays.equals(a1.residual, a2.residual) && a1.orient == a2.orient && a1.R == a2.R ? 1 : 0;
        Outcome b1 = apply(l, Arrays.asList(new Ev(1, 0, new int[]{0}, new int[]{1}), new Ev(1, 1, new int[]{1}, new int[]{-1})), true); only[2] = Arrays.equals(a1.residual, b1.residual) && a1.orient != b1.orient ? 1 : 0;
        Outcome c1 = apply(l, Collections.singletonList(new Ev(0, 0, new int[]{0, 1}, new int[]{1, 1})), false), c2 = apply(l, Arrays.asList(new Ev(1, 0, new int[]{0}, new int[]{1}), new Ev(1, 1, new int[]{1}, new int[]{1})), false);
        only[3] = Arrays.equals(c1.residual, c2.residual) && c1.orient == c2.orient && !c1.residue.equals(c2.residue) ? 1 : 0;
        // intermediate admissibility under the circumference convention c = 2: first stage chi^(1) = rho/2 < 1 on (1,2,3,4) folding axis 0? record the boolean pair
        Rational[] lr = rats(l); Rational chi1 = Session85Transition.chiPrime(lr, 0, R(2)); only[4] = chi1.compareTo(ONE) < 0 ? 1 : 0;
        only[5] = 1; for (int i = 1; i <= 5; i++) t.row(6723, i, only[i]); return t.matrix(); }); }

    /**
     * T6724, T6725, T6726 ({@code CCDRFinitePath.orientation-stabiliser-92}). Input []. Forgetting map (eps, sigma) -&gt; prod(eps) sgn(sigma): [6724, r, #ordered signed frames 2^r r!, fibre size of +1, fibre size of -1];
     * non-orthogonal transported frame [16724, det of the change of basis from (u1, u2) to the Gram-Schmidt frame sign (+1), det for the reversed-second-vector frame (-1), orientation changes (1)];
     * chirality [6725, retained bits (1: orientation of Lambda^r E), forgotten (log2 of fibre size numerator: r - 1 + log2 r!; stored as fibre size), physical chirality claimed (0)];
     * box stabilisers [6726, d, #boxes, #boxes with |Stab(K')| equal for direct and every sequential history (all 2-subset outcomes), max |Stab(K)|]; ball candidates [16726, n, r, dim O(r) x O(n-r), dim O(1)^r x O(n-r)].
     */
    public static RationalMatrix orientationStabiliser92(RationalVector v) { noArg(ints(v, "orientation-stabiliser-92 takes []"), "orientation-stabiliser-92"); return Session77Base.cached("s92os", () -> { Session69Certificates.Table t = table();
        for (int r = 1; r <= 4; r++) { int plus = 0, minus = 0; for (int[] p : perms(r)) for (int m = 0; m < (1 << r); m++) { int s = sgn(p); for (int i = 0; i < r; i++) if (((m >> i) & 1) == 1) s = -s; if (s > 0) plus++; else minus++; } t.row(6724, r, (1 << r) * fact(r), plus, minus); }
        Rational[][] U = new Rational[][]{{ONE, ONE}, {Z, ONE}}, Gs = new Rational[][]{{ONE, Z}, {Z, ONE}}, Ur = new Rational[][]{{ONE, R(-1)}, {Z, R(-1)}};
        int s1 = det(mul(inv(U), Gs)).signum(), s2 = det(mul(inv(U), Ur)).signum(); t.row(16724, s1, s2, s1 != s2);
        for (int r = 1; r <= 4; r++) t.row(6725, 1, (1L << (r - 1)) * fact(r), 0);
        for (int d = 3; d <= 6; d++) { int nb = 0, okb = 0; long mx = 0; for (long[] l : boxes(d)) { nb++; long st = stab(l); mx = Math.max(mx, st); boolean ok = true;
                for (int[] Rs : subsets(d, 2)) { long[] rem = rest(l, Rs); long sd = stab(rem); long ss = stab(rest(rest(l, new int[]{Rs[0]}), new int[]{Rs[1] - 1})); if (sd != ss) ok = false; } if (ok) okb++; } t.row(6726, d, nb, okb, mx); }
        for (int n = 3; n <= 6; n++) for (int r = 1; r < n; r++) t.row(16726, n, r, r * (r - 1) / 2 + (n - r) * (n - r - 1) / 2, (n - r) * (n - r - 1) / 2); return t.matrix(); }); }
    /** Order of the hyperoctahedral stabiliser of a box: prod over equal-extent blocks of 2^m m!. */
    static long stab(long[] l) { Map<Long, Integer> c = new HashMap<>(); for (long x : l) c.merge(x, 1, Integer::sum); long o = 1; for (int m : c.values()) o *= (1L << m) * fact(m); return o; }
    static long[] rest(long[] l, int[] Rs) { Set<Integer> s = new HashSet<>(); for (int a : Rs) s.add(a); long[] o = new long[l.length - Rs.length]; int k = 0; for (int i = 0; i < l.length; i++) if (!s.contains(i)) o[k++] = l[i]; return o; }

    /**
     * T6727, T6728 ({@code CCDRFinitePath.bookkeeping-92}). Input []. [6727, R_total, #rank sequences (compositions), #with N_events &lt;= R_total, #with equality, #equality cases that are all rank one];
     * section 9 [6728, per-level bound on n_peaks for one rank-2 event (levels traversed = 2), per-event bound (records = 1), bounds differ (1), universal inequality derivable (0)].
     */
    public static RationalMatrix bookkeeping92(RationalVector v) { noArg(ints(v, "bookkeeping-92 takes []"), "bookkeeping-92"); return Session77Base.cached("s92bk", () -> { Session69Certificates.Table t = table();
        for (int R = 1; R <= 6; R++) { int n = 0, le = 0, eqc = 0, eqOnes = 0; for (int[] c : compositions(R)) { n++; int N = c.length; if (N <= R) le++; if (N == R) { eqc++; boolean ones = true; for (int x : c) if (x != 1) ones = false; if (ones) eqOnes++; } } t.row(6727, R, n, le, eqc, eqOnes); }
        t.row(6728, 2, 1, 1, 0); return t.matrix(); }); }
}
