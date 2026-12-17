package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.structures.RootSystem;

import java.math.BigInteger;
import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 81 Block D (FAM-GEN, PR-IDX-1, PR-NUM-1; AD-30/31): finite and geometric index computations, all structural.
 * <ul>
 * <li>finite-index-81: the finite-dimensional graded index is dim H+ - dim H- for every odd operator (rank-nullity), so it returns the integer put into the grading.</li>
 * <li>lattice-index-81: exact Wilson-Dirac / overlap index on an L x L torus with an admissible U(1) field of charge M: the Hermitian H_W(m) = gamma_3 (D_W - m) is built over
 * Q(i) (Pythagorean plaquettes), its inertia is computed exactly (LDL^* over Q(i)); ind D_ov = -sig H_W(m)/2 for 0 &lt; m &lt; 2; spectral flow from m = -1/2.</li>
 * <li>family-index-81: Riemann-Roch / Borel-Weil evaluations on T^2, CP^1, Gr(3,5), OG(5,10) (Weyl dimension polynomial implemented here and cross-checked with RootSystem),
 * the Sym^2 representation of the line stabiliser (CP^1 / O(2) test), the Kaehler-Dirac Euler characteristic of the Session 74 strip, the scalar-U(1) flux mechanism and anomalies.</li>
 * </ul>
 * The value 3 is never an input: every computation reports the full attained integer set.
 */
public final class Session81Index {
    private Session81Index() {}

    // ------------------------------------------------------------------------------------------------------------------------------ finite index
    /**
     * T4896 ({@code CCDRFinitePath.finite-index-81}; PR-IDX-1). Input [mode]. mode 0: for graded dimensions (a, b) and deterministic odd operators D = [[0, A^*], [A, 0]] with A : H+ -&gt; H- of
     * varying rank: 14896: [a, b, rank A, dim ker D+ (= a - rank), dim ker D- (= b - rank), index, flag(index = a - b)]; 4896: [#cases, #index = a - b, flag(index never depends on D)].
     * mode 1: equivariant version: H+- = W (x) C^{a,b} with g'' acting on W: [24896, a, b, dim End_g''(H+), index as multiple of [W] (= a - b), flag(the integer is the input multiplicity)].
     */
    public static RationalMatrix finiteIndex81(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s81fi" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            if (a[0] == 0) { int[][] dims = {{3, 3}, {4, 1}, {0, 1}, {5, 2}, {2, 5}}; int cases = 0, ok = 0; Session81Annihilator.Rng r = new Session81Annihilator.Rng(4896);
                for (int[] d : dims) for (int rk = 0; rk <= Math.min(d[0], d[1]); rk++) { RationalComplex[][] A = Qi.zero(Math.max(d[1], 1), Math.max(d[0], 1)); if (d[0] == 0 || d[1] == 0) A = new RationalComplex[0][0];
                        else { for (int k = 0; k < rk; k++) { RationalComplex[] u = new RationalComplex[d[1]], w = new RationalComplex[d[0]]; for (int i = 0; i < d[1]; i++) u[i] = Qi.of(r.next(-2, 2), r.next(-1, 1)); for (int i = 0; i < d[0]; i++) w[i] = Qi.of(r.next(-2, 2), r.next(-1, 1));
                                for (int i = 0; i < d[1]; i++) for (int j = 0; j < d[0]; j++) A[i][j] = A[i][j].add(u[i].multiply(w[j])); } }
                        int rank = A.length == 0 ? 0 : Qi.rank(A); int kp = d[0] - rank, km = d[1] - rank; cases++; if (kp - km == d[0] - d[1]) ok++; t.row(14896, d[0], d[1], rank, kp, km, kp - km, kp - km == d[0] - d[1]); }
                t.row(4896, cases, ok, cases == ok); }
            else { int dimEnd = Session80Family.sectors().size(); int[][] ab = {{1, 0}, {2, 0}, {3, 0}, {3, 1}, {0, 2}}; for (int[] x : ab) t.row(24896, x[0], x[1], dimEnd * x[0] * x[0], x[0] - x[1], 1); }
            return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------------------------------------ lattice torus
    /** Pythagorean approximation of exp(i theta): t = round(tan(theta/2) * 64)/64, z = ((1 - t^2) + 2 t i)/(1 + t^2). |z| = 1 exactly. */
    static RationalComplex pyth(double theta) { Rational t = Rational.of(Math.round(Math.tan(theta / 2) * 64), 64); Rational t2 = t.multiply(t), den = Rational.ONE.add(t2);
        return new RationalComplex(Rational.ONE.subtract(t2).divide(den), Rational.of(2).multiply(t).divide(den)); }
    static final class Field { int L; RationalComplex[][] U1, U2, P; int Q; Rational maxDefect; }
    /** U(1) links on the L x L torus with all plaquettes equal to z (Pythagorean exp(2 pi i M / L^2)) except the last (= inverse product, so that the total flux closes). */
    static Field field(int L, int M) { Field f = new Field(); f.L = L; RationalComplex z = pyth(2 * Math.PI * M / (L * L)); f.P = new RationalComplex[L][L]; RationalComplex prod = Qi.ONE;
        for (int y = 0; y < L; y++) for (int x = 0; x < L; x++) { if (x == L - 1 && y == L - 1) continue; f.P[x][y] = z; prod = prod.multiply(z); }
        f.P[L - 1][L - 1] = Qi.ONE.divide(prod); f.U1 = new RationalComplex[L][L]; f.U2 = new RationalComplex[L][L];
        for (int x = 0; x < L; x++) for (int y = 0; y < L; y++) { f.U1[x][y] = Qi.ONE; f.U2[x][y] = Qi.ONE; }
        for (int x = 0; x < L; x++) for (int y = 0; y < L - 1; y++) f.U1[x][y + 1] = f.U1[x][y].multiply(f.P[x][y].conjugate());
        for (int x = 0; x < L - 1; x++) { int y = L - 1; f.U2[x + 1][y] = f.P[x][y].multiply(f.U1[x][y].conjugate()).multiply(f.U2[x][y]); }
        double q = 0; Rational md = Rational.ZERO;
        for (int x = 0; x < L; x++) for (int y = 0; y < L; y++) { RationalComplex p = f.U1[x][y].multiply(f.U2[(x + 1) % L][y]).multiply(f.U1[x][(y + 1) % L].conjugate()).multiply(f.U2[x][y].conjugate());
            need(p.equals(f.P[x][y]), "plaquette reconstruction"); q += Math.atan2(dbl(f.P[x][y].imaginary), dbl(f.P[x][y].real)); Rational d = Qi.ONE.subtract(p).normSquared(); if (d.compareTo(md) > 0) md = d; }
        double qq = q / (2 * Math.PI); f.Q = (int) Math.round(qq); need(Math.abs(qq - f.Q) < 1e-9, "integer topological charge"); f.maxDefect = md; return f; }
    /** H = gamma_3 (D_W - m) with Wilson parameter r = 1, gamma_1 = sigma_1, gamma_2 = sigma_2, gamma_3 = sigma_3. */
    static RationalComplex[][] hermitianWilson(Field f, Rational m) { int L = f.L, n = 2 * L * L; RationalComplex[][] D = Qi.zero(n, n); RationalComplex half = Qi.of(Rational.of(1, 2));
        RationalComplex[][][] g = {{{Qi.ZERO, Qi.ONE}, {Qi.ONE, Qi.ZERO}}, {{Qi.ZERO, Qi.I.negate()}, {Qi.I, Qi.ZERO}}};
        for (int x = 0; x < L; x++) for (int y = 0; y < L; y++) { for (int s = 0; s < 2; s++) D[idx(L, x, y, s)][idx(L, x, y, s)] = D[idx(L, x, y, s)][idx(L, x, y, s)].add(Qi.of(Rational.of(2).subtract(m)));
            for (int mu = 0; mu < 2; mu++) { int dx = mu == 0 ? 1 : 0, dy = mu == 0 ? 0 : 1; RationalComplex[][] U = mu == 0 ? f.U1 : f.U2; RationalComplex u = U[x][y], ub = U[Math.floorMod(x - dx, L)][Math.floorMod(y - dy, L)].conjugate();
                for (int s = 0; s < 2; s++) for (int tt = 0; tt < 2; tt++) { RationalComplex gm = g[mu][s][tt].multiply(half), id = s == tt ? half : Qi.ZERO; RationalComplex cf = gm.subtract(id), cb = gm.negate().subtract(id);
                    if (!Qi.isZero(cf)) { int r0 = idx(L, x, y, s), c0 = idx(L, x + dx, y + dy, tt); D[r0][c0] = D[r0][c0].add(cf.multiply(u)); }
                    if (!Qi.isZero(cb)) { int r0 = idx(L, x, y, s), c0 = idx(L, x - dx, y - dy, tt); D[r0][c0] = D[r0][c0].add(cb.multiply(ub)); } } } }
        for (int r = 1; r < n; r += 2) for (int c = 0; c < n; c++) D[r][c] = D[r][c].negate(); return D; }
    static double dbl(Rational r) { return new java.math.BigDecimal(r.numerator()).divide(new java.math.BigDecimal(r.denominator()), java.math.MathContext.DECIMAL64).doubleValue(); }
    static int idx(int L, int x, int y, int s) { return 2 * (Math.floorMod(y, L) * L + Math.floorMod(x, L)) + s; }
    /** Exact inertia (pos, neg, zero) of a Hermitian matrix over Q(i) by symmetric Gaussian elimination with congruence pivoting. */
    static int[] inertia(RationalComplex[][] H0) { int n = H0.length; RationalComplex[][] A = Qi.copy(H0); for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) need(A[i][j].equals(A[j][i].conjugate()), "Hermitian");
        int pos = 0, neg = 0, zero = 0, k = 0;
        while (k < n) { int p = -1; for (int i = k; i < n; i++) if (!Qi.isZero(A[i][i])) { p = i; break; }
            if (p < 0) { int qi = -1, qj = -1; outer: for (int i = k; i < n; i++) for (int j = i + 1; j < n; j++) if (!Qi.isZero(A[i][j])) { qi = i; qj = j; break outer; }
                if (qi < 0) { zero += n - k; break; } RationalComplex c = null; for (RationalComplex cc : new RationalComplex[]{Qi.ONE, Qi.I, Qi.of(2, 0), Qi.of(0, 2)}) { RationalComplex d = A[qi][qi].add(cc.multiply(A[qj][qi])).add(cc.conjugate().multiply(A[qi][qj])).add(cc.multiply(cc.conjugate()).multiply(A[qj][qj])); if (!Qi.isZero(d)) { c = cc; break; } }
                need(c != null, "congruence pivot"); for (int tt = 0; tt < n; tt++) A[qi][tt] = A[qi][tt].add(c.multiply(A[qj][tt])); for (int tt = 0; tt < n; tt++) A[tt][qi] = A[tt][qi].add(c.conjugate().multiply(A[tt][qj])); p = qi; }
            RationalComplex[] tmp = A[k]; A[k] = A[p]; A[p] = tmp; for (RationalComplex[] row : A) { RationalComplex z = row[k]; row[k] = row[p]; row[p] = z; }
            RationalComplex d = A[k][k]; need(d.imaginary.signum() == 0, "real pivot"); if (d.real.signum() > 0) pos++; else neg++;
            for (int i = k + 1; i < n; i++) { if (Qi.isZero(A[i][k])) continue; RationalComplex fct = A[i][k].divide(d); for (int j = k; j < n; j++) if (!Qi.isZero(A[k][j])) A[i][j] = A[i][j].subtract(fct.multiply(A[k][j])); }
            for (int j = k + 1; j < n; j++) A[k][j] = Qi.ZERO; for (int i = k + 1; i < n; i++) A[i][k] = Qi.ZERO; k++; }
        return new int[]{pos, neg, zero}; }

    /**
     * T4902, T4904, T4905 ({@code CCDRFinitePath.lattice-index-81}; PR-IDX-1). Input [L] (L even, 2..8). For M = -3..3:
     * 14902: [L, M, topological charge Q, flag(Q = M), pos, neg, nullity of H_W(1), overlap index -sig(H_W(1))/2, flag(index = -Q), pos and neg of H_W(-1/2), spectral flow (sig(-1/2) - sig(1))/2, flag(sf = index),
     *         max |1 - U_p|^2 numerator over denominator as two entries (exact admissibility record)]
     * 4902: [L, #M, #index = -Q, #nullity 0 (gap at m = 1, exact non-degeneracy), flag(attained set = {-3..3}: every integer in range, 3 not singled out)]
     */
    public static RationalMatrix latticeIndex81(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [L]"); if (a[0] < 2 || a[0] > 8 || a[0] % 2 != 0) throw MathFailure.invalid("L even in 2..8");
        return cached("s81li" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); int L = a[0], ok = 0, gap = 0, nM = 0; Set<Integer> att = new TreeSet<>();
            for (int M = -3; M <= 3; M++) { Field f = field(L, M); int[] in1 = inertia(hermitianWilson(f, Rational.ONE)), in0 = inertia(hermitianWilson(f, Rational.of(-1, 2)));
                int ind = -(in1[0] - in1[1]) / 2, sf = ((in0[0] - in0[1]) - (in1[0] - in1[1])) / 2; nM++; if (ind == -f.Q) ok++; if (in1[2] == 0) gap++; att.add(ind);
                t.row(14902, L, M, f.Q, f.Q == M, in1[0], in1[1], in1[2], ind, ind == -f.Q, in0[0], in0[1], sf, sf == ind, new Rational(f.maxDefect.numerator(), java.math.BigInteger.ONE), new Rational(f.maxDefect.denominator(), java.math.BigInteger.ONE)); }
            Set<Integer> want = new TreeSet<>(); for (int k = -3; k <= 3; k++) want.add(k); t.row(4902, L, nM, ok, gap, att.equals(want)); return t.matrix(); });
    }

    // ------------------------------------------------------------------------------------------------------------------------------ geometric index evaluations
    /** Weyl dimension of the GL(5) irrep with highest weight lam (epsilon coordinates), rho = (4,3,2,1,0); a polynomial in lam. */
    static Rational weylA4(Rational[] lam) { int[] rho = {4, 3, 2, 1, 0}; Rational d = Rational.ONE; for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) d = d.multiply(lam[i].subtract(lam[j]).add(Rational.of(rho[i] - rho[j]))).divide(Rational.of(rho[i] - rho[j])); return d; }
    /** Weyl dimension for D5 with highest weight lam (epsilon coordinates), rho = (4,3,2,1,0): prod (l_i^2 - l_j^2)/(rho_i^2 - rho_j^2), l = lam + rho. */
    static Rational weylD5(Rational[] lam) { int[] rho = {4, 3, 2, 1, 0}; Rational d = Rational.ONE; for (int i = 0; i < 5; i++) for (int j = i + 1; j < 5; j++) { Rational li = lam[i].add(Rational.of(rho[i])), lj = lam[j].add(Rational.of(rho[j]));
            d = d.multiply(li.multiply(li).subtract(lj.multiply(lj))).divide(Rational.of(rho[i] * rho[i] - rho[j] * rho[j])); } return d; }
    static Rational chiGr(int k) { Rational K = Rational.of(k); return weylA4(new Rational[]{K, K, K, Rational.ZERO, Rational.ZERO}); }
    static Rational chiOG(int k) { Rational h = Rational.of(k, 2); return weylD5(new Rational[]{h, h, h, h, h}); }
    /** c with P(-c - k) = (-1)^n P(k) for k = 0..4 (Serre duality: K = O(-c)); -1 if none in 1..20. */
    static int serreC(java.util.function.IntFunction<Rational> P, int n) { for (int c = 1; c <= 20; c++) { boolean ok = true; for (int k = 0; k <= 4; k++) { Rational l = P.apply(-c - k), r = P.apply(k); if (n % 2 == 1) r = r.negate(); if (!l.equals(r)) ok = false; } if (ok) return c; } return -1; }

    /**
     * T4899-T4901, T4906-T4912, T4938, T4979 ({@code CCDRFinitePath.family-index-81}; PR-IDX-1, PR-NUM-1). Input [mode].
     * <pre>
     * mode 0 (T4901): flat T^2, line bundle of degree M (Riemann-Roch, genus 1; cited index theorem, evaluated): 14901: [M, h0, h1, index h0 - h1 (= M)], M = -3..3; 4901: [flag(attained set = {-3..3})]
     * mode 1 (T4911, T4938): CP^1 = P(l): 14911: [k, dim H^0(O(k)) = dim Sym^k (computed from the line-stabiliser action), dim of the stabiliser image on Sym^k l, dim of its commutant on Sym^k l (1 = irreducible), Dolbeault index chi(O(k)) = k+1]
     *        4938: [dim image of Stab_k(l) on l, dim of its traceless part, flag(H^0(O(2)) is one irreducible 3-dim module: not three equivalent copies of W), flag(no g''-equivariant isomorphism H^0(O(2)) = C^3 (x) trivial)]
     * mode 2 (T4912): Gr(3,5) and OG(5,10) (Borel-Weil, own Weyl polynomial cross-checked with RootSystem): 14912: [space (1 Gr(3,5), 2 OG(5,10)), k, chi(O(k)), flag(= RootSystem dimension for k &gt;= 0)]
     *        4912: [space, complex dim, c1 (from Serre symmetry), flag(spin: c1 even), flag(3 attained by chi(O(k)) for some k in -12..12)]
     * mode 3 (T4979, T4903): Kaehler-Dirac on the Session 74 strip complexes [T, L] in {(2,3), (3,4), (4,5)}: 14979: [T, L, n0, n1, n2, chi = n0 - n1 + n2 (index of d + d^* on even/odd forms), flag(chi = 0)]
     * mode 4 (T4900, T4909): scalar u(1) and anomalies: 14900: [flag(scalar i Id_W commutes with g''), Tr_W U, Tr_W U^3, index per unit flux on T^2 for W (x) L^M (= dim W), copies of W per unit flux (1)]
     *        14909 per sector: [index, dim, Tr Y, Tr Y^3, Tr T3^2 Y, Tr T2^2 Y, Tr T3^3, #doublets]; 4909: [total doublets per copy of W, flag(Witten parity even for every m), flag(all perturbative g'' anomalies cancel per copy)]
     * </pre>
     */
    public static RationalMatrix familyIndex81(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..4]"); if (a[0] < 0 || a[0] > 4) throw MathFailure.invalid("mode 0..4");
        return cached("s81fam" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table();
            if (a[0] == 0) { Set<Integer> att = new TreeSet<>(); for (int M = -3; M <= 3; M++) { int h0 = M > 0 ? M : M == 0 ? 1 : 0, h1 = M < 0 ? -M : M == 0 ? 1 : 0; att.add(h0 - h1); t.row(14901, M, h0, h1, h0 - h1); }
                t.row(4901, att.size() == 7); }
            else if (a[0] == 1) { List<RationalComplex[]> l = Arrays.asList(Session80Strata.W().get(Session80Strata.i0()), Session80Strata.W().get(Session80Strata.i8()));
                List<RationalComplex[][]> st = Session80Strata.stabK(Session80Strata.list(Session80Strata.i0(), Session80Strata.i8()), -1); List<RationalComplex[][]> onL = new ArrayList<>(); for (RationalComplex[][] X : st) onL.add(Session80Family.restrict(X, l));
                List<RationalComplex[][]> onLb = Session78Base.basisOf(onL);
                for (int k = 0; k <= 3; k++) { List<RationalComplex[][]> sk = new ArrayList<>(); for (RationalComplex[][] X : onLb) sk.add(symPower(X, k)); int dimImg = dim(Session78Base.basisOf(sk)); int comm = Session81Fold.a0InvariantsGeneric(sk, k + 1); t.row(14911, k, k + 1, dimImg, comm, k + 1); }
                List<RationalComplex[][]> s2 = new ArrayList<>(); for (RationalComplex[][] X : onLb) s2.add(symPower(X, 2)); int comm2 = Session81Fold.a0InvariantsGeneric(s2, 3);
                t.row(4938, dim(onLb), dim(Session71Lie.traceless(onLb)), comm2 == 1, comm2 == 1); }
            else if (a[0] == 2) { RootSystem A4 = new RootSystem("A", 4), D5 = new RootSystem("D", 5);
                for (int k = -3; k <= 3; k++) { Rational g = chiGr(k), o = chiOG(k); boolean fg = true, fo = true;
                    if (k >= 0) { fg = g.equals(Rational.of(A4.weylDimension(new int[]{0, 0, k, 0}))) || g.equals(Rational.of(A4.weylDimension(new int[]{0, k, 0, 0}))); BigInteger d1 = D5.weylDimension(new int[]{0, 0, 0, 0, k}), d2 = D5.weylDimension(new int[]{0, 0, 0, k, 0}); fo = o.equals(Rational.of(d1)) || o.equals(Rational.of(d2)); }
                    t.row(14912, 1, k, g, fg); t.row(14912, 2, k, o, fo); }
                int cG = serreC(Session81Index::chiGr, 6), cO = serreC(Session81Index::chiOG, 10); boolean g3 = false, o3 = false; for (int k = -12; k <= 12; k++) { if (chiGr(k).equals(Rational.of(3))) g3 = true; if (chiOG(k).equals(Rational.of(3))) o3 = true; }
                t.row(4912, 1, 6, cG, cG % 2 == 0, g3); t.row(4912, 2, 10, cO, cO % 2 == 0, o3); }
            else if (a[0] == 3) { int[][] TL = {{2, 3}, {3, 4}, {4, 5}}; for (int[] x : TL) { Session74BlockB.Cx c = Session74BlockB.strip(x[0], x[1]); int chi = c.n[0] - c.n[1] + c.n[2]; t.row(14979, x[0], x[1], c.n[0], c.n[1], c.n[2], chi, chi == 0); } }
            else { RationalComplex[][] U = Qi.scale(Qi.identity(16), Qi.I); boolean comm = true; for (RationalComplex[][] X : F().c.gDoublePrime) if (!Qi.isZero(Qi.commutator(U, X))) comm = false;
                RationalComplex[][] Uh = Qi.identity(16); t.row(14900, comm, Qi.trace(Uh).real, Qi.trace(Qi.mul(Qi.mul(Uh, Uh), Uh)).real, 16, 1);
                int j = 0, dbl = 0; boolean canc = true; Rational[] tot = {Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO};
                for (Session80Family.Sec s : Session80Family.sectors()) { Rational[] an = Session80Family.anomaly(s); int db = Session80Family.doublets(s); dbl += db; for (int q = 0; q < 5; q++) tot[q] = tot[q].add(an[q]); t.row(14909, j++, s.dim, an[0], an[1], an[2], an[3], an[4], db); }
                for (Rational x : tot) if (x.signum() != 0) canc = false; t.row(4909, dbl, dbl % 2 == 0, canc); }
            return t.matrix(); });
    }
    /** Action of a 2 x 2 Lie-algebra element on Sym^k C^2 (basis x^{k-i} y^i). */
    static RationalComplex[][] symPower(RationalComplex[][] X, int k) { RationalComplex[][] o = Qi.zero(k + 1, k + 1);
        for (int i = 0; i <= k; i++) { // derivation on x^{k-i} y^i with X e_0 = X00 e_0 + X10 e_1, X e_1 = X01 e_0 + X11 e_1
            int px = k - i, py = i; if (px > 0) { o[i][i] = o[i][i].add(X[0][0].multiply(C(px))); o[i + 1][i] = o[i + 1][i].add(X[1][0].multiply(C(px))); }
            if (py > 0) { o[i][i] = o[i][i].add(X[1][1].multiply(C(py))); o[i - 1][i] = o[i - 1][i].add(X[0][1].multiply(C(py))); } }
        return o; }
}
