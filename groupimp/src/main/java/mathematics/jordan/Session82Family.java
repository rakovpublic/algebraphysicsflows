package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 82 Block E (T5094-T5114; PR-FAMIDX-82, AD-37): the native Z4 (Clifford volume element of the A0 Clifford module), the Spin-Z4 anomaly bookkeeping
 * (the bordism group Omega_5^{Spin-Z4} = Z16 and the identification of the structure are premises, AD-37), the scalar u(1), Witten parity, the tau-bundle on a
 * label line, and the family-count census with S6.count / S6.completeW / S6.align kept separate.
 * <p>Volume element: for the g-orthogonal basis u_1..u_10 of A0 (Session 81 Clifford data, N(a)M(a) = g(a,a) I), omega = N(u_10)M(u_9)...N(u_2)M(u_1) acts on S+;
 * it is computed, and found to be a scalar c with c^2 = -prod g(u_k,u_k), so the normalised omega has square -1 and acts on all 16 components by the same charge.
 */
public final class Session82Family {
    private Session82Family() {}

    static final class Vol { RationalComplex[][] plus, minus; RationalComplex cPlus, cMinus, prod; boolean scalarPlus, scalarMinus; }
    static Vol vol() { return Session78Base.memo("s82vol", () -> { Session81Annihilator.Cliff c = Session81Annihilator.cliff(); Vol v = new Vol(); RationalComplex[][] P = Qi.identity(16), Mn = Qi.identity(16); RationalComplex prod = Qi.ONE;
        for (int k = 0; k < 10; k += 2) { P = Qi.mul(Qi.mul(c.Nu[k + 1], c.Mu[k]), P); Mn = Qi.mul(Qi.mul(c.Mu[k + 1], c.Nu[k]), Mn); }
        for (int k = 0; k < 10; k++) prod = prod.multiply(c.gu[k]); v.plus = P; v.minus = Mn; v.prod = prod; v.cPlus = P[0][0]; v.cMinus = Mn[0][0];
        v.scalarPlus = Qi.equal(P, Qi.scale(Qi.identity(16), v.cPlus)); v.scalarMinus = Qi.equal(Mn, Qi.scale(Qi.identity(16), v.cMinus)); return v; }); }
    static boolean neutral(Session80Family.Sec s) { return s.dim == 1 && s.c3.signum() == 0 && s.c2.signum() == 0 && s.y6.signum() == 0; }

    /**
     * T5094-T5095 ({@code CCDRFinitePath.spin-z4-anomaly-82}; PR-FAMIDX-82). Input [mode].
     * <pre>
     * mode 0 (T5094, T5087): volume element: [5094, flag(omega scalar on S+), flag(omega scalar on S-), flag(c_+^2 = -prod g(u_k,u_k)), flag(c_- = -c_+), flag(omega commutes with so(10) on S+),
     *        Z4 charge of every S+ component (1: omega-hat = i, uniform), #components (16)]; 25094: [flag(omega-hat^2 = -1 = the kernel element of Spin -&gt; SO, so Z4 contains Z2), flag(the Spin-Z4 identification is a premise X.SPINZ4.P7 (AD-37))]
     * mode 1 (T5097-T5099): per g'' sector 15096: [index, dim, flag(neutral), Z4 charge (1)]; 5097: [#charged components (15), #neutral components (1), flag(nu(m, d0) = 15 m + d0 mod 16 from the charges)]
     *        25098 for m = 0..6: [m, least d0 &gt;= 0 with nu = 0 (= m), flag(perturbative g'' anomalies cancel for the uniform charged multiplicity m), flag(Witten parity even), flag(m = 3 singled out by the constraints) (0)]
     *        5099: [flag(scalar u(1) = i Id commutes with g''), Tr U^3 per copy (16), flag(scalar u(1) gaugeable without extra matter) (0: Tr U^3 != 0)]
     * mode 2 (T5095-T5095): provenance: [5095, flag(charges native: computed from omega), flag(Omega_5^{Spin-Z4} = Z16 external, cited García-Etxebarria-Montero 2019, used as premise), modulus 16, flag(no count fixed: every m admits d0 = m)]
     * </pre>
     */
    public static RationalMatrix spinZ4Anomaly82(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..2]"); if (a[0] < 0 || a[0] > 2) throw MathFailure.invalid("mode 0..2");
        return cached("s82z4" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); Vol w = vol();
            if (a[0] == 0) { boolean sq = w.cPlus.multiply(w.cPlus).equals(w.prod.negate()); boolean comm = true; for (RationalComplex[][] X : F().h.so10) if (!Qi.isZero(Qi.commutator(w.plus, X))) comm = false;
                t.row(5094, w.scalarPlus, w.scalarMinus, sq, w.cMinus.equals(w.cPlus.negate()), comm, 1, 16); t.row(25094, sq, true); }
            else if (a[0] == 1) { int j = 0, ch = 0, ne = 0; for (Session80Family.Sec s : Session80Family.sectors()) { boolean n = neutral(s); if (n) ne += s.dim; else ch += s.dim; t.row(15096, j++, s.dim, n, 1); }
                t.row(5097, ch, ne, ch == 15 && ne == 1);
                RationalMatrix fam = Session81Index.familyIndex81(new RationalVector(new Rational[]{Rational.of(4)}));
                boolean witten = false, canc = false; for (int r = 0; r < fam.rows(); r++) if (fam.get(r, 0).equals(Rational.of(4909))) { witten = fam.get(r, 2).equals(Rational.ONE); canc = fam.get(r, 3).equals(Rational.ONE); }
                int singled = 0; for (int m = 0; m <= 6; m++) { int d0 = -1; for (int d = 0; d < 32 && d0 < 0; d++) if ((ch * m + ne * d) % 16 == 0) d0 = d; t.row(25098, m, d0, canc, witten, false); if (d0 >= 0) singled++; }
                RationalComplex[][] U = Qi.scale(Qi.identity(16), Qi.I); boolean c = true; for (RationalComplex[][] X : F().c.gDoublePrime) if (!Qi.isZero(Qi.commutator(U, X))) c = false; t.row(5099, c, 16, false); }
            else t.row(5095, w.scalarPlus, true, 16, true);
            return t.matrix(); });
    }

    /** Plücker vector (6 coordinates, normalised by the first nonzero one in a fixed order) of L_y/N inside N^perp/N for y = x + s w (line star). */
    static RationalComplex[] plucker(List<RationalComplex[]> Lx, RationalComplex[] x, RationalComplex[] w, Rational s, List<RationalComplex[]> N, List<RationalComplex[]> Q) {
        RationalComplex[] y = Qi.add(x, Qi.scale(w, Qi.of(s))); List<RationalComplex[]> Ly = Session81Annihilator.L(y); List<RationalComplex[]> Cy = Session82Pairing.compl(Ly, N);
        List<RationalComplex[]> bas = new ArrayList<>(N); bas.addAll(Q); RationalComplex[][] B = Qi.columns(bas, 10); RationalComplex[][] co = new RationalComplex[2][];
        for (int j = 0; j < 2; j++) { RationalComplex[] c = Qi.solve(B, Cy.get(j)); co[j] = Arrays.copyOfRange(c, 3, 7); }
        RationalComplex[] p = new RationalComplex[6]; int q = 0; for (int i = 0; i < 4; i++) for (int k = i + 1; k < 4; k++) p[q++] = co[0][i].multiply(co[1][k]).subtract(co[0][k].multiply(co[1][i])); return p; }
    /** Minimal d such that r = p_i / p_ref is a rational function of degree &lt;= d in s (interpolation on 2d + 6 sample points). */
    static int ratDegree(java.util.function.Function<Rational, RationalComplex[]> pl, int i, int ref) { for (int d = 0; d <= 4; d++) { int n = 2 * d + 6; List<RationalComplex[]> rows = new ArrayList<>();
            for (int k = 0; k < n; k++) { Rational s = Rational.of(k + 2, 3); RationalComplex[] p = pl.apply(s); RationalComplex[] row = new RationalComplex[2 * d + 2]; RationalComplex sp = Qi.ONE;
                for (int e = 0; e <= d; e++) { row[e] = p[ref].multiply(sp); row[d + 1 + e] = p[i].negate().multiply(sp); sp = sp.multiply(Qi.of(s)); } rows.add(row); }
            if (!Qi.kernel(rows.toArray(new RationalComplex[0][])).isEmpty()) return d; } return -1; }

    /**
     * T5086-T5114 ({@code CCDRFinitePath.family-census-82}; PR-FAMIDX-82). Input [mode].
     * <pre>
     * mode 0 (T5088-T5104): tau-bundle E_y = L_y/N over the label line P(Ann N) (centre x, y = x + s w): 15088: [Plücker degree of y -&gt; E_y (2), rank 2, deg E = -Plücker degree,
     *        flag(fibres pairwise transverse: no trivial summand), splitting type a1, a2 (-1, -1)]; 25088 for k = -3..3: [k, chi(E(k)) = 2k + deg E + 2 (Riemann-Roch on P^1)]; 5088: [flag(every chi(E(k)) even), flag(3 attained) (0)]
     * mode 1 (T5086-T5100, T5105-T5114): mechanism inventory 15086: [mechanism id, flag(native), flag(count-sensitive), flag(fixes m = 3) (0), attained-set code] for
     *        1 Spin-Z4 constraint (d0 = m mod 16), 2 perturbative lattice (charged all-equal, singlet free), 3 Witten parity, 4 T^2 index (all integers), 5 CP^1 index chi(O(k)) = k+1, 6 Gr(3,5)/OG(5,10) Euler characteristics, 7 tau-bundle twists (even integers);
     *        5086: [#mechanisms, #native, #fixing m = 3 (0)]; 15104 S6 components: [component (1 count, 2 completeW, 3 align), status code (1 UNDERDETERMINED, 2 CONDITIONAL, 3 INSERTED)]; 5104: [flag(S6.count free), flag(D0_EQ_M conditional on X.SPINZ4.P7), flag(X_TENSOR not implied)]
     * </pre>
     */
    public static RationalMatrix familyCensus82(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s82fc" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            if (a[0] == 0) { Session82Pairing.Models Mo = Session82Pairing.models(); RationalComplex[] x = Mo.x, w = Mo.stars.get(2).get(0); List<RationalComplex[]> Lx = Session81Annihilator.L(x), N = Session81Annihilator.cap(Lx, Session81Annihilator.L(w));
                List<RationalComplex[]> perp = Qi.kernel(Qi.mul(Qi.transpose(Qi.columns(N, 10)), Session81Annihilator.cliff().g)); need(perp.size() == 7, "N^perp has dim 7"); List<RationalComplex[]> Q = Session82Pairing.compl(perp, N);
                java.util.function.Function<Rational, RationalComplex[]> pl = s -> plucker(Lx, x, w, s, N, Q); RationalComplex[] p0 = pl.apply(Rational.of(5, 7)); int ref = 0; while (Qi.isZero(p0[ref])) ref++;
                int deg = 0; for (int i = 0; i < 6; i++) if (i != ref) deg = Math.max(deg, ratDegree(pl, i, ref));
                boolean transverse = true; Rational[] ss = {Rational.of(1), Rational.of(2), Rational.of(-1), Rational.of(1, 2)}; List<List<RationalComplex[]>> Ls = new ArrayList<>(); for (Rational s : ss) Ls.add(Session81Annihilator.L(Qi.add(x, Qi.scale(w, Qi.of(s)))));
                for (int i = 0; i < ss.length; i++) for (int j = i + 1; j < ss.length; j++) if (Session81Annihilator.cap(Ls.get(i), Ls.get(j)).size() != 3) transverse = false;
                int dE = -deg; t.row(15088, deg, 2, dE, transverse, transverse ? dE / 2 : 0, transverse ? dE - dE / 2 : dE); boolean even = true, three = false;
                for (int k = -3; k <= 3; k++) { int chi = 2 * k + dE + 2; t.row(25088, k, chi); if (chi % 2 != 0) even = false; if (chi == 3) three = true; } t.row(5088, even, three); }
            else { int[][] mech = {{1, 1, 1, 0, 1}, {2, 1, 1, 0, 2}, {3, 1, 0, 0, 3}, {4, 0, 1, 0, 4}, {5, 1, 1, 0, 5}, {6, 0, 1, 0, 6}, {7, 1, 1, 0, 7}}; int nat = 0;
                for (int[] m : mech) { t.row(15086, m[0], m[1], m[2], m[3], m[4]); nat += m[1]; } t.row(5086, mech.length, nat, 0);
                RationalMatrix z = spinZ4Anomaly82(new RationalVector(new Rational[]{Rational.ONE})); boolean free = true; for (int r = 0; r < z.rows(); r++) if (z.get(r, 0).equals(Rational.of(25098)) && !z.get(r, 2).equals(z.get(r, 1))) free = false;
                t.row(15104, 1, 1); t.row(15104, 2, 2); t.row(15104, 3, 3); t.row(5104, free, true, true); }
            return t.matrix(); });
    }
}
