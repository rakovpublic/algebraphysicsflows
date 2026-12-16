package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.linear.AlbertJordanElement;
import mathematics.linear.RationalVector;
import mathematics.numbers.Bioctonion;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import mathematics.numbers.RationalOctonion;

import java.util.Arrays;

/**
 * Session 69 Blocks B-D (T2801-T2860): exact factories for the Jordan pairs used on the exceptional-Jordan path.
 * <ul>
 *   <li>{@link #matrixPair(int,int)}: control pair (M_{p,q}, M_{q,p}) with {x,y,z}=1/2(xyz+zyx) and kappa = conjugate transpose.</li>
 *   <li>{@link #albertPair()}: (h3(O_C), h3(O_C)) with the Jordan triple {x,y,z}=(x.y).z+(z.y).x-(x.z).y of the EXISTING native
 *       {@link AlbertJordanElement} product (structure constants are read from it, not retyped) and kappa = complex conjugation.</li>
 *   <li>{@link #biCayleyPair()}: V+ = 1x2 rows over O_C with 1/2(x(yz)+z(yx)); V- = 2x1 columns with the LEFT-parenthesised
 *       1/2((xy)z+(zy)x), (xy)_{ik}=x_i y_k; kappa = dagger (octonionic and complex conjugation, transpose).</li>
 *   <li>{@link #biCayleyLiteralColumnPair()}: the column product written literally as 1/2(x(yz)+z(yx)) with yz the scalar
 *       row-column product; kept only so that the exact counterexample to that reading (T2863/T2865) is reproducible.</li>
 * </ul>
 * All structure tensors are rational, so every pair is a Q-form extended to Q(i).
 */
public final class ExceptionalJordanPairs {
    private ExceptionalJordanPairs() {}
    private static final Rational HALF = Rational.of(1, 2);

    private static Rational[] zeros(int n) { Rational[] z = new Rational[n]; Arrays.fill(z, Rational.ZERO); return z; }

    // ---------------- control pair -----------------
    /** (M_{p,q}(Q(i)), M_{q,p}(Q(i))): V+ basis E_rc at index r*q+c, V- basis E_cr at index c*p+r. */
    public static JordanPairStructure matrixPair(int p, int q) {
        if (p < 1 || q < 1 || p * q > 36) throw JordanPairStructure.failure(JordanPairStructure.Defect.DIMENSION, "Matrix control pair needs 1 <= p*q <= 36");
        JordanPairStructure.BasisProduct plus = (i, j, l) -> matrixTriple(p, q, i, j, l);
        JordanPairStructure.BasisProduct minus = (i, j, l) -> matrixTriple(q, p, i, j, l);
        Rational[][] kp = new Rational[q * p][p * q], km = new Rational[p * q][q * p];
        for (Rational[] r : kp) Arrays.fill(r, Rational.ZERO); for (Rational[] r : km) Arrays.fill(r, Rational.ZERO);
        for (int r = 0; r < p; r++) for (int c = 0; c < q; c++) { kp[c * p + r][r * q + c] = Rational.ONE; km[r * q + c][c * p + r] = Rational.ONE; }
        return new JordanPairStructure("MatrixPair(" + p + "," + q + ")", p * q, q * p, plus, minus, kp, km);
    }
    /** 1/2(E_i E_j E_l + E_l E_j E_i) with E_i, E_l in M_{a,b}, E_j in M_{b,a}. */
    private static Rational[] matrixTriple(int a, int b, int i, int j, int l) {
        Rational[] o = zeros(a * b);
        int xr = i / b, xc = i % b, yr = j / a, yc = j % a, zr = l / b, zc = l % b;
        if (xc == yr && yc == zr) o[xr * b + zc] = o[xr * b + zc].add(HALF);
        if (zc == yr && yc == xr) o[zr * b + xc] = o[zr * b + xc].add(HALF);
        return o;
    }

    // ---------------- Albert pair -----------------
    private static volatile Rational[][][] albertConstants;
    /** c[i][j] = coordinates of e_i . e_j for the native rational Albert algebra (27 x 27 x 27), read from AlbertJordanElement#jordan. */
    public static Rational[][][] albertConstants() {
        Rational[][][] c = albertConstants;
        if (c != null) return c;
        c = new Rational[27][27][];
        for (int i = 0; i < 27; i++) for (int j = 0; j < 27; j++) { RationalVector v = albertUnit(i).jordan(albertUnit(j)).coordinates(); Rational[] o = new Rational[27]; for (int k = 0; k < 27; k++) o[k] = v.get(k); c[i][j] = o; }
        albertConstants = c; return c;
    }
    public static AlbertJordanElement albertUnit(int i) { Rational[] e = zeros(27); e[i] = Rational.ONE; return new AlbertJordanElement(new RationalVector(e)); }
    static Rational[] jordan(Rational[] x, Rational[] y) {
        Rational[][][] c = albertConstants(); Rational[] o = zeros(27);
        for (int i = 0; i < 27; i++) { if (x[i].signum() == 0) continue; for (int j = 0; j < 27; j++) { if (y[j].signum() == 0) continue; Rational s = x[i].multiply(y[j]); Rational[] cij = c[i][j]; for (int k = 0; k < 27; k++) if (cij[k].signum() != 0) o[k] = o[k].add(s.multiply(cij[k])); } }
        return o;
    }
    static Rational[] unitVec(int n, int i) { Rational[] e = zeros(n); e[i] = Rational.ONE; return e; }
    private static Rational[] sub(Rational[] a, Rational[] b) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].subtract(b[i]); return o; }
    private static Rational[] add(Rational[] a, Rational[] b) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i].add(b[i]); return o; }
    /** Albert Jordan triple on basis vectors: (e_i.e_j).e_l + (e_l.e_j).e_i - (e_i.e_l).e_j. */
    public static Rational[] albertTriple(int i, int j, int l) {
        Rational[] x = unitVec(27, i), y = unitVec(27, j), z = unitVec(27, l);
        return sub(add(jordan(jordan(x, y), z), jordan(jordan(z, y), x)), jordan(jordan(x, z), y));
    }
    private static volatile JordanPairStructure albert;
    /** The Albert Jordan pair (h3(O_C), h3(O_C)) with kappa = complex conjugation (x-dagger = conj(x) on Hermitian matrices). */
    public static JordanPairStructure albertPair() {
        JordanPairStructure a = albert;
        if (a != null) return a;
        Rational[][][][] t = new Rational[27][27][27][];
        for (int i = 0; i < 27; i++) for (int j = 0; j < 27; j++) for (int l = i; l < 27; l++) { t[i][j][l] = albertTriple(i, j, l); t[l][j][i] = t[i][j][l]; }
        Rational[][] k = JordanPairStructure.id(27);
        a = new JordanPairStructure("AlbertPair(h3(O_C))", 27, 27, (i, j, l) -> t[i][j][l], (i, j, l) -> albertTriple(i, j, l), k, k);
        albert = a; return a;
    }
    /** The paper's matrix-product display 1/2(x(yz)+z(yx)) in M3(O), evaluated literally on rational Albert elements (T2844 audit). */
    public static RationalOctonion[][] albertLiteralMatrixFormula(Rational[] x, Rational[] y, Rational[] z) {
        RationalOctonion[][] X = albertMatrix(x), Y = albertMatrix(y), Z = albertMatrix(z);
        RationalOctonion[][] a = mul3(X, mul3(Y, Z)), b = mul3(Z, mul3(Y, X)), o = new RationalOctonion[3][3];
        for (int r = 0; r < 3; r++) for (int c = 0; c < 3; c++) o[r][c] = a[r][c].add(b[r][c]).scale(HALF);
        return o;
    }
    public static RationalOctonion[][] albertMatrix(Rational[] v) {
        RationalOctonion[][] m = new RationalOctonion[3][3];
        for (int i = 0; i < 3; i++) m[i][i] = RationalOctonion.scalar(v[i]);
        m[0][1] = oct(v, 3); m[0][2] = oct(v, 11); m[1][2] = oct(v, 19);
        m[1][0] = m[0][1].conjugate(); m[2][0] = m[0][2].conjugate(); m[2][1] = m[1][2].conjugate();
        return m;
    }
    private static RationalOctonion oct(Rational[] v, int s) { return new RationalOctonion(Arrays.copyOfRange(v, s, s + 8)); }
    private static RationalOctonion[][] mul3(RationalOctonion[][] a, RationalOctonion[][] b) {
        RationalOctonion[][] o = new RationalOctonion[3][3];
        for (int i = 0; i < 3; i++) for (int j = 0; j < 3; j++) { RationalOctonion s = RationalOctonion.ZERO; for (int k = 0; k < 3; k++) s = s.add(a[i][k].multiply(b[k][j])); o[i][j] = s; }
        return o;
    }
    /** Hermitian-ness of a 3x3 octonion matrix: m[c][r] = conj(m[r][c]) and real diagonal. */
    public static boolean octonionHermitian(RationalOctonion[][] m) {
        for (int r = 0; r < 3; r++) for (int c = 0; c < 3; c++) if (!m[c][r].equals(m[r][c].conjugate())) return false;
        return true;
    }
    /** Coordinates of a Hermitian octonion matrix in the native Albert layout. */
    public static Rational[] albertCoordinates(RationalOctonion[][] m) {
        if (!octonionHermitian(m)) throw MathFailure.undefined("Matrix is not Hermitian, so it is not an Albert element");
        Rational[] o = zeros(27); for (int i = 0; i < 3; i++) o[i] = m[i][i].toRational();
        for (int k = 0; k < 8; k++) { o[3 + k] = m[0][1].coordinate(k); o[11 + k] = m[0][2].coordinate(k); o[19 + k] = m[1][2].coordinate(k); }
        return o;
    }

    // ---------------- bi-Cayley pair -----------------
    /** Row/column of two bioctonions: basis index 8*slot + unit. */
    private static int slot(int i) { return i / 8; }
    private static int unitOf(int i) { return i % 8; }
    /** e_a e_b in O as (sign, index). */
    private static void addProduct(Rational[] o, int slot, int a, int b, Rational coeff) { int k = Bioctonion.productIndex(a, b); int s = Bioctonion.productSign(a, b); o[8 * slot + k] = s > 0 ? o[8 * slot + k].add(coeff) : o[8 * slot + k].subtract(coeff); }
    /** Triple (u v) w of three octonion basis units placed in output slot, left-parenthesised. */
    private static void addLeft(Rational[] o, int slot, int a, int b, int c, Rational coeff) { int ab = Bioctonion.productIndex(a, b), s = Bioctonion.productSign(a, b); addProduct(o, slot, ab, c, s > 0 ? coeff : coeff.negate()); }
    /** Triple u (v w), right-parenthesised. */
    private static void addRight(Rational[] o, int slot, int a, int b, int c, Rational coeff) { int bc = Bioctonion.productIndex(b, c), s = Bioctonion.productSign(b, c); addProduct(o, slot, a, bc, s > 0 ? coeff : coeff.negate()); }
    /** Rows: {x,y,z} = 1/2(x(yz) + z(yx)), (x(yz))_j = sum_i x_i (y_i z_j). */
    private static Rational[] rowTriple(int i, int j, int l) {
        Rational[] o = zeros(16);
        // x = e_{unit(i)} in slot(i), y in slot(j), z in slot(l); x(yz): sum over row index of y matching slot of x: requires slot(i)==slot(j); output slot = slot(l)
        if (slot(i) == slot(j)) addRight(o, slot(l), unitOf(i), unitOf(j), unitOf(l), HALF);
        if (slot(l) == slot(j)) addRight(o, slot(i), unitOf(l), unitOf(j), unitOf(i), HALF);
        return o;
    }
    /** Columns: {x,y,z} = 1/2((xy)z + (zy)x), ((xy)z)_i = sum_k (x_i y_k) z_k. */
    private static Rational[] columnTriple(int i, int j, int l) {
        Rational[] o = zeros(16);
        if (slot(j) == slot(l)) addLeft(o, slot(i), unitOf(i), unitOf(j), unitOf(l), HALF);
        if (slot(j) == slot(i)) addLeft(o, slot(l), unitOf(l), unitOf(j), unitOf(i), HALF);
        return o;
    }
    /** Literal column reading 1/2(x(yz) + z(yx)) with yz = sum_k y_k z_k a bioctonion scalar: x_i (y_k z_k). */
    private static Rational[] literalColumnTriple(int i, int j, int l) {
        Rational[] o = zeros(16);
        if (slot(j) == slot(l)) addRight(o, slot(i), unitOf(i), unitOf(j), unitOf(l), HALF);
        if (slot(j) == slot(i)) addRight(o, slot(l), unitOf(l), unitOf(j), unitOf(i), HALF);
        return o;
    }
    private static Rational[][] daggerMatrix() {
        Rational[][] k = new Rational[16][16];
        for (Rational[] r : k) Arrays.fill(r, Rational.ZERO);
        for (int s = 0; s < 2; s++) for (int a = 0; a < 8; a++) k[8 * s + a][8 * s + a] = a == 0 ? Rational.ONE : Rational.of(-1);
        return k;
    }
    private static volatile JordanPairStructure biCayley;
    /** The bi-Cayley pair (O_C^2 rows, O_C^2 columns) with kappa = dagger. */
    public static JordanPairStructure biCayleyPair() {
        JordanPairStructure b = biCayley;
        if (b != null) return b;
        Rational[][] k = daggerMatrix();
        b = new JordanPairStructure("BiCayleyPair(O_C^2)", 16, 16, ExceptionalJordanPairs::rowTriple, ExceptionalJordanPairs::columnTriple, k, k);
        biCayley = b; return b;
    }
    /** The literal (failing) column reading, used only for the exact counterexample. */
    public static JordanPairStructure biCayleyLiteralColumnPair() {
        Rational[][] k = daggerMatrix();
        return new JordanPairStructure("BiCayleyPair(literal column reading)", 16, 16, ExceptionalJordanPairs::rowTriple, ExceptionalJordanPairs::literalColumnTriple, k, k);
    }
    /** Embedding of bi-Cayley columns (x0,x1)^T into the Albert Peirce-1/2 space of diag(0,0,1): A02 = x0, A12 = x1. */
    public static RationalComplex[] biCayleyToAlbert(RationalComplex[] w) {
        if (w.length != 16) throw JordanPairStructure.failure(JordanPairStructure.Defect.DIMENSION, "bi-Cayley element has 16 coordinates");
        RationalComplex[] o = Qi.zeros(27);
        for (int a = 0; a < 8; a++) { o[11 + a] = w[a]; o[19 + a] = w[8 + a]; }
        return o;
    }
    /** Albert element of the third diagonal idempotent diag(0,0,1) and the first diag(1,0,0). */
    public static RationalComplex[] albertDiagonal(int k) { RationalComplex[] o = Qi.zeros(27); o[k] = Qi.ONE; return o; }
    /** Bioctonion coordinates helpers. */
    public static RationalComplex[] column(Bioctonion x0, Bioctonion x1) { RationalComplex[] o = new RationalComplex[16]; for (int a = 0; a < 8; a++) { o[a] = x0.coordinate(a); o[8 + a] = x1.coordinate(a); } return o; }
    /** The minimal-tripotent seed u = (1 + i e_1)/2 in O_C (e_1 the native octonion unit of index 1). */
    public static Bioctonion halfIdempotent(int unit, int sign) {
        RationalComplex[] c = new RationalComplex[8]; Arrays.fill(c, Qi.ZERO);
        c[0] = Qi.of(Rational.of(1, 2)); c[unit] = new RationalComplex(Rational.ZERO, Rational.of(sign, 2));
        return new Bioctonion(c);
    }
}
