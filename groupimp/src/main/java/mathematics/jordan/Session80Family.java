package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.util.*;

import static mathematics.jordan.Session77Base.*;

/**
 * Session 80 Blocks C/D (T4706-T4713, T4731-T4739, T4744-T4747, T4752-T4754; PR-FAM-80, AD-24): sector-wise carrier, commutant, anomaly lattice over the
 * sector multiplicities, MULT-F(m), X16 versus MULT-F(3), and the invariant mass bilinears. The g'' sectors are the exact joint eigenspaces of the su(3)
 * and su(2) Casimirs and the derived hypercharge (Session 79 builders); every coefficient below is computed from those matrices, none is typed in.
 */
public final class Session80Family {
    private Session80Family() {}

    static final class Sec { Rational c3, c2, y6; List<RationalComplex[]> basis; List<RationalComplex[][]> g; int dim; }
    /** g'' sectors of W with the restricted g'' action (coordinates in the sector basis). Sorted by (dim desc, 6Y). */
    static List<Sec> sectors() { return Session78Base.memo("s80sec", () -> { Session78Base.LineDec d = Session78Base.lineDec(); Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm(); List<Sec> o = new ArrayList<>();
        for (Object[] p : Session79Carrier.sectors(d.su3, d.su2L, sm.Y, 16)) { Rational[] e = (Rational[]) p[0]; @SuppressWarnings("unchecked") List<RationalComplex[]> b = (List<RationalComplex[]>) p[1]; Sec s = new Sec(); s.c3 = e[0]; s.c2 = e[1]; s.y6 = e[2]; s.basis = b; s.dim = b.size();
            s.g = new ArrayList<>(); for (RationalComplex[][] X : F().c.gDoublePrime) s.g.add(restrict(X, b)); o.add(s); }
        o.sort(Comparator.comparingInt((Sec s) -> -s.dim).thenComparing(s -> s.y6)); return o; }); }
    static RationalComplex[][] restrict(RationalComplex[][] X, List<RationalComplex[]> b) { RationalComplex[][] B = Qi.columns(b, 16); int k = b.size(); RationalComplex[][] r = Qi.zero(k, k);
        for (int j = 0; j < k; j++) { RationalComplex[] c = Qi.solve(B, Qi.apply(X, b.get(j))); for (int i = 0; i < k; i++) r[i][j] = c[i]; } return r; }
    static RationalComplex[][] restrictOp(RationalComplex[][] X, Sec s) { return restrict(X, s.basis); }
    static Rational re(RationalComplex z) { need(z.imaginary.signum() == 0, "real trace"); return z.real; }
    static Rational tr(RationalComplex[][] X) { return re(Qi.trace(X)); }

    /** Anomaly coefficients of one copy of a sector: [Tr Y, Tr Y^3, Tr T3^2 Y, Tr T2^2 Y, Tr T3^3] with Y = i * hypercharge operator, T3 / T2 Hermitian test elements of su(3) / su(2). */
    static Rational[] anomaly(Sec s) { Session78Base.LineDec d = Session78Base.lineDec(); Session70ExceptionalAlgebra.SM sm = Session70ExceptionalAlgebra.sm();
        RationalComplex[][] Y = restrictOp(Session78Base.iTimes(sm.Y), s), T3 = Qi.zero(s.dim, s.dim), T2 = Qi.zero(s.dim, s.dim);
        for (int j = 0; j < d.su3.size(); j++) T3 = Qi.add(T3, Qi.scale(restrictOp(Session78Base.iTimes(d.su3.get(j)), s), C(j + 1)));
        for (int j = 0; j < d.su2L.size(); j++) T2 = Qi.add(T2, Qi.scale(restrictOp(Session78Base.iTimes(d.su2L.get(j)), s), C(j + 1)));
        return new Rational[]{tr(Y), tr(Qi.mul(Qi.mul(Y, Y), Y)), tr(Qi.mul(Qi.mul(T3, T3), Y)), tr(Qi.mul(Qi.mul(T2, T2), Y)), tr(Qi.mul(Qi.mul(T3, T3), T3))}; }
    static int doublets(Sec s) { return s.c2.signum() == 0 ? 0 : s.dim / 2; }

    /**
     * T4706-T4713, T4731-T4733, T4744-T4747, T4752-T4754 ({@code CCDRFinitePath.family-schema-80}; PR-FAM-80). Input [mode].
     * <pre>
     * mode 0 (T4707, T4710-T4712, T4733): 14707 per sector [index, dim, Casimir su3, Casimir su2, 6Y, dim End_g''(W_lambda)];
     *        4707: [#sectors, flag(pairwise inequivalent: label triples distinct), dim End_g''(W) (computed), flag(= sum of 1 over sectors), dim Hom_Lorentz(S_L, S_L),
     *               brute-force dim End of W (+) (extra copy of the 1-dim Y=0 sector) (= 1+1+1+1+1+4 expected by Schur), flag(brute force = sum d_lambda^2)]
     *        24707 commutant table for uniform F of dim n = 1..4: [n, dim End of S_L (x) W (x) F (sector-wise product: 6 n^2), dim of the diagonal End(F) (n^2), flag(diagonal proper for n >= 1: 6 n^2 > n^2)]
     * mode 1 (T4744-T4746, T4752-T4754): anomaly lattice over sector multiplicities d_lambda:
     *        14744 per sector [index, Tr Y, Tr Y^3, Tr T3^2 Y, Tr T2^2 Y, Tr T3^3, #doublets]
     *        4744: [rank of the 5 x 6 anomaly matrix, kernel dim, flag(kernel = span(charged all-equal, singlet-free)), flag(Witten parity even on the kernel lattice for every m), index of the free sector]
     *        34744 kernel basis rows (integral, primitive): [k, d_0 .. d_5]
     *        24752 MULT-F(m) for m = 0..6: [m, flag(charged dims m consistent), flag(d_singlet free: m and m+1 and 0 all consistent)]
     *        4753: [flag(X16 == MULT-F(3) under the uniform aligned schema), flag(X16 strictly stronger than sector-wise MULT-F(3): singlet multiplicity unconstrained by anomaly)]
     * </pre>
     */
    public static RationalMatrix familySchema80(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0..1]"); if (a[0] < 0 || a[0] > 1) throw MathFailure.invalid("mode 0..1");
        return cached("s80fam" + a[0], () -> { Session69Certificates.Table t = new Session69Certificates.Table(); List<Sec> sec = sectors();
            if (a[0] == 0) { Set<String> labels = new HashSet<>(); int i = 0, sum = 0; for (Sec s : sec) { int e = Session77Spine.commutantDim(s.g, s.dim); sum += e; labels.add(s.c3 + "," + s.c2 + "," + s.y6); t.row(14707, i++, s.dim, s.c3, s.c2, s.y6, e); }
                int endW = Session77Spine.commutantW(F().c.gDoublePrime); int lor = Session79Fermion.homDim(Session79Fermion.lorentz(1, 0), Session79Fermion.lorentz(1, 0));
                Sec single = null; for (Sec s : sec) if (s.dim == 1 && s.y6.signum() == 0) single = s; need(single != null, "Y = 0 singlet sector");
                List<RationalComplex[][]> big = new ArrayList<>(); for (RationalComplex[][] X : F().c.gDoublePrime) { RationalComplex[][] M = Qi.zero(17, 17); for (int r = 0; r < 16; r++) for (int c = 0; c < 16; c++) M[r][c] = X[r][c]; M[16][16] = restrict(X, single.basis)[0][0]; big.add(M); }
                int bf = Session77Spine.commutantDim(big, 17), expect = (sec.size() - 1) + 4;
                t.row(4707, sec.size(), labels.size() == sec.size(), endW, endW == sum, lor, bf, bf == expect);
                for (int n = 1; n <= 4; n++) t.row(24707, n, sec.size() * n * n, n * n, sec.size() * n * n > n * n); }
            else { int k = sec.size(); List<Rational[]> rows = new ArrayList<>(); Rational[][] A = new Rational[5][k]; int i = 0, free = -1;
                for (Sec s : sec) { Rational[] an = anomaly(s); for (int r = 0; r < 5; r++) A[r][i] = an[r]; t.row(14744, i, an[0], an[1], an[2], an[3], an[4], doublets(s)); if (s.dim == 1 && s.y6.signum() == 0) free = i; i++; }
                for (Rational[] r : A) rows.add(r); int rk = RationalEchelon.rank(rows, k); List<Rational[]> ker = RationalEchelon.nullspace(rows, k);
                Rational[] charged = new Rational[k], singlet = new Rational[k]; for (int j = 0; j < k; j++) { charged[j] = j == free ? Rational.ZERO : Rational.ONE; singlet[j] = j == free ? Rational.ONE : Rational.ZERO; }
                List<Rational[]> span = new ArrayList<>(ker); int r0 = RationalEchelon.rank(span, k); span.add(charged); span.add(singlet); boolean eqSpan = ker.size() == 2 && RationalEchelon.rank(span, k) == r0;
                int dbl = 0; for (int j = 0; j < k; j++) if (j != free) dbl += doublets(sec.get(j));
                t.row(4744, rk, ker.size(), eqSpan, dbl % 2 == 0, free);
                int kk = 0; for (Rational[] kv : new Rational[][]{charged, singlet}) { Object[] o = new Object[k + 1]; o[0] = kk++; for (int j = 0; j < k; j++) o[j + 1] = kv[j]; t.row(34744, o); }
                for (int m = 0; m <= 6; m++) { boolean ok = consistent(A, sec, free, m, 0) && consistent(A, sec, free, m, m) && consistent(A, sec, free, m, m + 1); t.row(24752, m, consistent(A, sec, free, m, m), ok); }
                t.row(4753, consistent(A, sec, free, 3, 3), consistent(A, sec, free, 3, 0) && consistent(A, sec, free, 3, 1)); }
            return t.matrix(); });
    }
    static boolean consistent(Rational[][] A, List<Sec> sec, int free, int m, int ds) { for (Rational[] row : A) { Rational s = Rational.ZERO; for (int j = 0; j < row.length; j++) s = s.add(row[j].multiply(Rational.of(j == free ? ds : m))); if (s.signum() != 0) return false; }
        int dbl = 0; for (int j = 0; j < sec.size(); j++) dbl += doublets(sec.get(j)) * (j == free ? ds : m); return dbl % 2 == 0; }

    /**
     * T4734-T4739 ({@code CCDRFinitePath.mass-bilinear-80}; PR-FAM-80). Input [mode 0].
     * <pre>
     * 14735 per sector pair lambda <= mu: [lambda, mu, dim Hom_g''(W_lambda (x) W_mu, C), for lambda = mu: dim of symmetric invariant forms, dim antisymmetric]
     * 4735: [#nonzero channels, flag(the only channel is the Y = 0 singlet self-pairing), Lorentz (1/2,0)(x)(1/2,0) -> (0,0): symmetric dim, antisymmetric dim,
     *        Majorana coefficient space dim for family dim n = 3 (symmetric n x n forms, computed), radical dim on one copy of W (16 - rank), flag(W not self-dual: Hom_g''(W, W*) != full-rank)]
     * </pre>
     */
    public static RationalMatrix massBilinear80(RationalVector v) {
        int[] a = Session69Certificates.ints(v, 1, "Supply [mode 0]"); if (a[0] != 0) throw MathFailure.invalid("mode 0");
        return cached("s80mass", () -> { Session69Certificates.Table t = new Session69Certificates.Table(); List<Sec> sec = sectors(); int nz = 0; boolean onlySinglet = true; int rankW = 0;
            for (int l = 0; l < sec.size(); l++) for (int m = l; m < sec.size(); m++) { Sec A = sec.get(l), Bs = sec.get(m); List<RationalComplex[][]> dual = new ArrayList<>(); for (RationalComplex[][] X : Bs.g) dual.add(Qi.scale(Qi.transpose(X), Qi.ONE.negate()));
                int h = Session79Fermion.homDim(A.g, dual); int sym = 0, anti = 0; if (l == m) { sym = Session79Fermion.formDim(A.g, 1, new int[1]); anti = Session79Fermion.formDim(A.g, -1, new int[1]); }
                if (h > 0) { nz++; if (!(l == m && A.dim == 1 && A.y6.signum() == 0)) onlySinglet = false; rankW += (l == m ? A.dim : 2 * Math.min(A.dim, Bs.dim)); }
                t.row(14735, l, m, h, sym, anti); }
            int ls = Session79Fermion.formDim(Session79Fermion.lorentz(1, 0), 1, new int[1]), la = Session79Fermion.formDim(Session79Fermion.lorentz(1, 0), -1, new int[1]);
            List<RationalComplex[][]> triv = Collections.singletonList(Qi.zero(3, 3)); int maj = Session79Fermion.formDim(triv, 1, new int[1]);
            List<RationalComplex[][]> dW = new ArrayList<>(); for (RationalComplex[][] X : F().c.gDoublePrime) dW.add(Qi.scale(Qi.transpose(X), Qi.ONE.negate()));
            t.row(4735, nz, onlySinglet, ls, la, maj, 16 - rankW, Session79Fermion.homDim(F().c.gDoublePrime, dW) < 16);
            return t.matrix(); });
    }
}
