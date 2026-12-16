package mathematics.jordan;

import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 69 Block B (T2801-T2835): a finite-dimensional Jordan pair V=(V+,V-) over Q(i) with DISTINCT carriers V+ and V-, given by a
 * rational Q-form: exact sparse structure tensors
 * <pre>  {e_i, f_j, e_l}_+ = sum_k T+[i][j][l]_k e_k   (e in V+, f in V-)
 *   {f_i, e_j, f_l}_- = sum_k T-[i][j][l]_k f_k   (independently stored, never copied from T+)</pre>
 * extended trilinearly to Gaussian-rational coordinates. An optional hermitian involution kappa exchanges the carriers antilinearly,
 * kappa_+(x)=K+ conj(x) in V-, kappa_-(y)=K- conj(y) in V+, with rational matrices K+-. The associated hermitian Jordan triple is built on
 * W = V- as [x,y,z] = {x, kappa_-(y), z}_-, linear in x,z and antilinear in y.
 *
 * <p>Sign conventions: delta(x,y) = (D(x,y), -D(y,x)) on V+ (+) V-, i.e. delta^sigma = sigma {v_sigma, v_-sigma, .}. The defining identity
 * checked is (Loos, linear form, valid since 2 and 3 are invertible):
 * {a,b,{c,d,e}} - {c,d,{a,b,e}} = {{a,b,c},d,e} - {c,{b,a,d},e} for both signs, together with outer symmetry {x,y,z}={z,y,x}.
 * It is literally the statement that every delta(a,b) is a derivation and equals the commutator identity
 * [D(a,b),D(c,d)] = D(D(a,b)c,d) - D(c,D(b,a)d) (same terms, rearranged).</p>
 */
public final class JordanPairStructure implements Serializable {
    private static final long serialVersionUID = 1L;
    /** Typed failure codes (T2835). */
    public enum Defect { DIMENSION, SCALAR_FIELD, SIGN, OUTER_SYMMETRY, PAIR_IDENTITY, KAPPA_INVOLUTION, KAPPA_COMPATIBILITY, NOT_TRIPOTENT, NOT_POSITIVE }
    public static MathFailure failure(Defect d, String message) { return MathFailure.invalid("[" + d + "] " + message); }

    /** Basis triple product provider used only at construction time. */
    public interface BasisProduct { Rational[] product(int i, int j, int l); }

    public final String name;
    private final int nP, nM;
    private final int[][][][] pIdx, mIdx;
    private final Rational[][][][] pVal, mVal;
    private final Rational[][] kPlus, kMinus;

    public JordanPairStructure(String name, int nPlus, int nMinus, BasisProduct plus, BasisProduct minus, Rational[][] kappaPlus, Rational[][] kappaMinus) {
        if (nPlus < 1 || nMinus < 1 || nPlus > 64 || nMinus > 64) throw failure(Defect.DIMENSION, "Jordan pair carriers need 1..64 basis vectors");
        this.name = Objects.requireNonNull(name); this.nP = nPlus; this.nM = nMinus;
        pIdx = new int[nP][nM][nP][]; pVal = new Rational[nP][nM][nP][];
        mIdx = new int[nM][nP][nM][]; mVal = new Rational[nM][nP][nM][];
        for (int i = 0; i < nP; i++) for (int j = 0; j < nM; j++) for (int l = 0; l < nP; l++) store(plus.product(i, j, l), nP, pIdx[i][j], pVal[i][j], l);
        for (int i = 0; i < nM; i++) for (int j = 0; j < nP; j++) for (int l = 0; l < nM; l++) store(minus.product(i, j, l), nM, mIdx[i][j], mVal[i][j], l);
        if ((kappaPlus == null) != (kappaMinus == null)) throw failure(Defect.KAPPA_INVOLUTION, "kappa needs both components");
        if (kappaPlus != null) {
            if (kappaPlus.length != nM || kappaPlus[0].length != nP || kappaMinus.length != nP || kappaMinus[0].length != nM) throw failure(Defect.DIMENSION, "kappa components must map V+ to V- and V- to V+");
        }
        kPlus = kappaPlus == null ? null : deep(kappaPlus); kMinus = kappaMinus == null ? null : deep(kappaMinus);
    }
    private static Rational[][] deep(Rational[][] a) { Rational[][] o = new Rational[a.length][]; for (int i = 0; i < a.length; i++) o[i] = a[i].clone(); return o; }
    private static void store(Rational[] v, int n, int[][] idx, Rational[][] val, int l) {
        if (v == null || v.length != n) throw failure(Defect.DIMENSION, "Basis triple product has the wrong output dimension");
        int c = 0; for (Rational r : v) if (r.signum() != 0) c++;
        idx[l] = new int[c]; val[l] = new Rational[c]; int k = 0;
        for (int t = 0; t < n; t++) if (v[t].signum() != 0) { idx[l][k] = t; val[l][k] = v[t]; k++; }
    }

    public int dimension(int sign) { return sgn(sign) > 0 ? nP : nM; }
    public boolean hasKappa() { return kPlus != null; }
    private static int sgn(int s) { if (s != 1 && s != -1) throw failure(Defect.SIGN, "Pair sign must be +1 or -1"); return s; }
    private int[][][][] idx(int s) { return sgn(s) > 0 ? pIdx : mIdx; }
    private Rational[][][][] val(int s) { return s > 0 ? pVal : mVal; }

    /** Sparse basis triple {e_i, f_j, e_l}_sigma as a dense rational vector. */
    public Rational[] basisTriple(int sign, int i, int j, int l) {
        int n = dimension(sign); Rational[] o = new Rational[n]; Arrays.fill(o, Rational.ZERO);
        int[] ix = idx(sign)[i][j][l]; Rational[] vx = val(sign)[i][j][l]; for (int k = 0; k < ix.length; k++) o[ix[k]] = vx[k]; return o;
    }
    /** {x,y,z}_sigma for x,z in V_sigma, y in V_-sigma (trilinear over Q(i)); invalid sign/dimension combinations are rejected. */
    public RationalComplex[] triple(int sign, RationalComplex[] x, RationalComplex[] y, RationalComplex[] z) {
        int n = dimension(sign), m = dimension(-sign);
        if (x.length != n || z.length != n || y.length != m) throw failure(Defect.DIMENSION, "Triple product needs (V_sigma, V_-sigma, V_sigma) operands for sigma=" + sign);
        RationalComplex[] o = Qi.zeros(n); int[][][][] I = idx(sign); Rational[][][][] V = val(sign);
        for (int i = 0; i < n; i++) { if (Qi.isZero(x[i])) continue; for (int j = 0; j < m; j++) { if (Qi.isZero(y[j])) continue; RationalComplex xy = x[i].multiply(y[j]);
            for (int l = 0; l < n; l++) { if (Qi.isZero(z[l])) continue; RationalComplex c = xy.multiply(z[l]); int[] ix = I[i][j][l]; Rational[] vx = V[i][j][l];
                for (int k = 0; k < ix.length; k++) o[ix[k]] = o[ix[k]].add(Qi.scale(c, vx[k])); } } }
        return o;
    }
    /** D(x,y) = {x,y,.}_sigma as an exact matrix on V_sigma. */
    public RationalComplex[][] dOperator(int sign, RationalComplex[] x, RationalComplex[] y) {
        int n = dimension(sign); RationalComplex[][] d = Qi.zero(n, n);
        for (int l = 0; l < n; l++) { RationalComplex[] c = triple(sign, x, y, Qi.unit(n, l)); for (int k = 0; k < n; k++) d[k][l] = c[k]; }
        return d;
    }
    /** Q_x(y) = {x,y,x}_sigma (quadratic in x, linear in y). */
    public RationalComplex[] quadratic(int sign, RationalComplex[] x, RationalComplex[] y) { return triple(sign, x, y, x); }

    /** Exhaustive exact outer symmetry on every basis triple of both signs (T2807); returns the number of basis triples checked. */
    public long outerSymmetry() {
        long count = 0;
        for (int s : new int[]{1, -1}) { int n = dimension(s), m = dimension(-s);
            for (int i = 0; i < n; i++) for (int j = 0; j < m; j++) for (int l = 0; l < n; l++) { count++;
                if (!Arrays.equals(basisTriple(s, i, j, l), basisTriple(s, l, j, i))) throw failure(Defect.OUTER_SYMMETRY, name + ": {x,y,z} != {z,y,x} at sign " + s + " basis (" + i + "," + j + "," + l + ")"); } }
        return count;
    }

    /** Result of an exhaustive exact identity check. */
    public static final class IdentityReport implements Serializable {
        private static final long serialVersionUID = 1L;
        public final long checked, failures; public final int[] witness;
        IdentityReport(long checked, long failures, int[] witness) { this.checked = checked; this.failures = failures; this.witness = witness; }
        public boolean holds() { return failures == 0; }
    }
    private long[][][][] scaled(int s, BigInteger d) {
        int n = dimension(s), m = dimension(-s); long[][][][] o = new long[n][m][n][];
        int[][][][] I = idx(s); Rational[][][][] V = val(s);
        for (int i = 0; i < n; i++) for (int j = 0; j < m; j++) for (int l = 0; l < n; l++) { Rational[] v = V[i][j][l]; long[] w = new long[v.length];
            for (int k = 0; k < v.length; k++) w[k] = v[k].multiply(Rational.of(d)).numerator().longValueExact(); o[i][j][l] = w; }
        return o;
    }
    private BigInteger commonDenominator() {
        List<Rational> all = new ArrayList<>();
        for (Rational[][][][] V : new Rational[][][][][]{pVal, mVal}) for (Rational[][][] a : V) for (Rational[][] b : a) for (Rational[] c : b) all.addAll(Arrays.asList(c));
        return RationalEchelon.lcmDenominators(all);
    }
    /**
     * Exhaustive exact Jordan-pair identity for sign sigma on every basis 5-tuple (T2809/T2812/T2814): by multilinearity this finite
     * certificate proves the identity on all of V. Arithmetic is exact: the tensors are scaled by the lcm D of their denominators (the identity
     * is homogeneous quadratic, so it holds for T iff it holds for D*T) and evaluated in overflow-checked long arithmetic.
     */
    public IdentityReport pairIdentity(int sign) {
        int s = sgn(sign), n = dimension(s), m = dimension(-s);
        BigInteger d = commonDenominator(); long[][][][] S = scaled(s, d), Sp = scaled(-s, d);
        int[][][][] I = idx(s), Ip = idx(-s);
        long checked = 0, failures = 0; int[] witness = null; long[] acc = new long[n];
        for (int a = 0; a < n; a++) for (int b = 0; b < m; b++) for (int c = 0; c < n; c++) for (int dd = 0; dd < m; dd++) {
            int[] iab_c = I[a][b][c]; long[] sab_c = S[a][b][c];
            int[] iba_d = Ip[b][a][dd]; long[] sba_d = Sp[b][a][dd];
            for (int e = 0; e < n; e++) {
                Arrays.fill(acc, 0L);
                int[] icde = I[c][dd][e]; long[] scde = S[c][dd][e];
                for (int t = 0; t < icde.length; t++) addTo(acc, I[a][b][icde[t]], S[a][b][icde[t]], scde[t]);
                int[] iabe = I[a][b][e]; long[] sabe = S[a][b][e];
                for (int t = 0; t < iabe.length; t++) addTo(acc, I[c][dd][iabe[t]], S[c][dd][iabe[t]], -sabe[t]);
                for (int t = 0; t < iab_c.length; t++) addTo(acc, I[iab_c[t]][dd][e], S[iab_c[t]][dd][e], -sab_c[t]);
                for (int t = 0; t < iba_d.length; t++) addTo(acc, I[c][iba_d[t]][e], S[c][iba_d[t]][e], sba_d[t]);
                checked++;
                for (long v : acc) if (v != 0) { failures++; if (witness == null) witness = new int[]{s, a, b, c, dd, e}; break; }
            }
        }
        return new IdentityReport(checked, failures, witness);
    }
    private static void addTo(long[] acc, int[] ix, long[] vx, long f) { if (f == 0) return; for (int k = 0; k < ix.length; k++) acc[ix[k]] = Math.addExact(acc[ix[k]], Math.multiplyExact(vx[k], f)); }

    /** Validates both outer symmetry and the pair identity, throwing a typed failure (T2835). */
    public JordanPairStructure validate() {
        outerSymmetry();
        for (int s : new int[]{1, -1}) { IdentityReport r = pairIdentity(s); if (!r.holds()) throw failure(Defect.PAIR_IDENTITY, name + ": Jordan pair identity fails at (sign,a,b,c,d,e)=" + Arrays.toString(r.witness)); }
        return this;
    }

    /** Standard quadratic identity JP3: Q_{Q_x y} z = Q_x Q_y Q_x z on supplied exact elements (T2810). Returns the residual vector. */
    public RationalComplex[] jp3Residual(int sign, RationalComplex[] x, RationalComplex[] y, RationalComplex[] z) {
        RationalComplex[] qxy = quadratic(sign, x, y);
        RationalComplex[] lhs = quadratic(sign, qxy, z);
        RationalComplex[] rhs = quadratic(sign, x, quadratic(-sign, y, quadratic(sign, x, z)));
        return Qi.sub(lhs, rhs);
    }
    /** JP2: D(Q_x y, y) = D(x, Q_y x), returned as the residual matrix. */
    public RationalComplex[][] jp2Residual(int sign, RationalComplex[] x, RationalComplex[] y) {
        return Qi.sub(dOperator(sign, quadratic(sign, x, y), y), dOperator(sign, x, quadratic(-sign, y, x)));
    }

    /** delta(x,y) = (D(x,y), -D(y,x)) on V+ (+) V- for x in V+, y in V-, flattened row-major: first the nP x nP block, then the nM x nM block. */
    public Rational[] innerDerivationVector(int i, int j) {
        Rational[] o = new Rational[nP * nP + nM * nM]; Arrays.fill(o, Rational.ZERO);
        for (int l = 0; l < nP; l++) { int[] ix = pIdx[i][j][l]; Rational[] vx = pVal[i][j][l]; for (int k = 0; k < ix.length; k++) o[ix[k] * nP + l] = vx[k]; }
        for (int l = 0; l < nM; l++) { int[] ix = mIdx[j][i][l]; Rational[] vx = mVal[j][i][l]; for (int k = 0; k < ix.length; k++) o[nP * nP + ix[k] * nM + l] = vx[k].negate(); }
        return o;
    }
    /** Exact echelon basis of inn(V) = span delta(e_i,f_j) (T2811); complex dimension = rank over Q because the tensors are rational. */
    public RationalEchelon innerDerivations() {
        RationalEchelon e = new RationalEchelon(nP * nP + nM * nM);
        for (int i = 0; i < nP; i++) for (int j = 0; j < nM; j++) e.add(innerDerivationVector(i, j));
        return e;
    }
    public int innerDerivationLength() { return nP * nP + nM * nM; }
    /** Block matrices of an inner-derivation vector. */
    public Rational[][] plusBlock(Rational[] v) { Rational[][] a = new Rational[nP][nP]; for (int r = 0; r < nP; r++) for (int c = 0; c < nP; c++) a[r][c] = v[r * nP + c]; return a; }
    public Rational[][] minusBlock(Rational[] v) { Rational[][] a = new Rational[nM][nM]; for (int r = 0; r < nM; r++) for (int c = 0; c < nM; c++) a[r][c] = v[nP * nP + r * nM + c]; return a; }
    public Rational[] fromBlocks(Rational[][] p, Rational[][] m) { Rational[] o = new Rational[nP * nP + nM * nM]; for (int r = 0; r < nP; r++) for (int c = 0; c < nP; c++) o[r * nP + c] = p[r][c]; for (int r = 0; r < nM; r++) for (int c = 0; c < nM; c++) o[nP * nP + r * nM + c] = m[r][c]; return o; }

    /** Rational derivation check of a block operator (X+, X-) on all basis triples of both signs: X{x,y,z} = {Xx,y,z}+{x,Xy,z}+{x,y,Xz}. */
    public long derivationDefects(Rational[][] xp, Rational[][] xm) {
        long bad = 0;
        for (int s : new int[]{1, -1}) { int n = dimension(s), m = dimension(-s); Rational[][] X = s > 0 ? xp : xm, Y = s > 0 ? xm : xp;
            for (int i = 0; i < n; i++) for (int j = 0; j < m; j++) for (int l = 0; l < n; l++) {
                Rational[] lhs = mulVec(X, basisTriple(s, i, j, l));
                Rational[] rhs = new Rational[n]; Arrays.fill(rhs, Rational.ZERO);
                for (int k = 0; k < n; k++) { if (X[k][i].signum() != 0) axpy(rhs, X[k][i], basisTriple(s, k, j, l)); if (X[k][l].signum() != 0) axpy(rhs, X[k][l], basisTriple(s, i, j, k)); }
                for (int k = 0; k < m; k++) if (Y[k][j].signum() != 0) axpy(rhs, Y[k][j], basisTriple(s, i, k, l));
                if (!Arrays.equals(lhs, rhs)) bad++;
            } }
        return bad;
    }
    static Rational[] mulVec(Rational[][] a, Rational[] v) { Rational[] o = new Rational[a.length]; Arrays.fill(o, Rational.ZERO); for (int i = 0; i < a.length; i++) for (int j = 0; j < v.length; j++) if (a[i][j].signum() != 0 && v[j].signum() != 0) o[i] = o[i].add(a[i][j].multiply(v[j])); return o; }
    static void axpy(Rational[] y, Rational a, Rational[] x) { for (int i = 0; i < y.length; i++) if (x[i].signum() != 0) y[i] = y[i].add(a.multiply(x[i])); }

    // ----- hermitian involution and the associated hermitian triple -----
    public Rational[][] kappaMatrix(int sign) { if (kPlus == null) throw failure(Defect.KAPPA_INVOLUTION, name + " has no hermitian involution"); return deep(sgn(sign) > 0 ? kPlus : kMinus); }
    /** kappa_sigma(x) = K_sigma conj(x) in V_-sigma (antilinear exchange, T2818). */
    public RationalComplex[] kappa(int sign, RationalComplex[] x) {
        Rational[][] k = kappaMatrix(sign); if (x.length != dimension(sign)) throw failure(Defect.DIMENSION, "kappa operand has the wrong carrier");
        RationalComplex[] c = Qi.conj(x), o = Qi.zeros(k.length);
        for (int i = 0; i < k.length; i++) for (int j = 0; j < c.length; j++) if (k[i][j].signum() != 0) o[i] = o[i].add(Qi.scale(c[j], k[i][j]));
        return o;
    }
    /** kappa^2 = 1 exactly: K- K+ = 1 and K+ K- = 1 (complex conjugation squares to 1). */
    public boolean kappaInvolutive() {
        if (kPlus == null) return false;
        return Arrays.deepEquals(mul(kMinus, kPlus), id(nP)) && Arrays.deepEquals(mul(kPlus, kMinus), id(nM));
    }
    static Rational[][] mul(Rational[][] a, Rational[][] b) { Rational[][] o = new Rational[a.length][b[0].length]; for (Rational[] r : o) Arrays.fill(r, Rational.ZERO); for (int i = 0; i < a.length; i++) for (int k = 0; k < b.length; k++) if (a[i][k].signum() != 0) for (int j = 0; j < b[0].length; j++) if (b[k][j].signum() != 0) o[i][j] = o[i][j].add(a[i][k].multiply(b[k][j])); return o; }
    static Rational[][] id(int n) { Rational[][] o = new Rational[n][n]; for (int i = 0; i < n; i++) { Arrays.fill(o[i], Rational.ZERO); o[i][i] = Rational.ONE; } return o; }
    /** kappa{x,y,z}_sigma = {kappa x, kappa y, kappa z}_-sigma on every basis triple (both sides antilinear-trilinear, so basis suffices; T2819). Returns failures. */
    public long kappaCompatibilityDefects() {
        long bad = 0;
        for (int s : new int[]{1, -1}) { int n = dimension(s), m = dimension(-s);
            for (int i = 0; i < n; i++) for (int j = 0; j < m; j++) for (int l = 0; l < n; l++) {
                RationalComplex[] lhs = kappa(s, Qi.fromRational(new Rational[][]{basisTriple(s, i, j, l)})[0]);
                RationalComplex[] rhs = triple(-s, kappa(s, Qi.unit(n, i)), kappa(-s, Qi.unit(m, j)), kappa(s, Qi.unit(n, l)));
                if (!Qi.equal(lhs, rhs)) bad++;
            } }
        return bad;
    }
    /** Typed check that kappa is an involutive antilinear exchange compatible with both products (T2818/T2819/T2835). */
    public JordanPairStructure requireHermitianInvolution() {
        if (!kappaInvolutive()) throw failure(Defect.KAPPA_INVOLUTION, name + ": kappa^2 != 1");
        long bad = kappaCompatibilityDefects(); if (bad != 0) throw failure(Defect.KAPPA_COMPATIBILITY, name + ": kappa fails to preserve the pair products on " + bad + " basis triples");
        return this;
    }
    /** Pair morphism defects (T2816): basis triples (both signs) where f{x,y,z} != {f x, f y, f z} for f = (f+, f-) into target. */
    public long morphismDefects(Rational[][] fPlus, Rational[][] fMinus, JordanPairStructure target) {
        if (fPlus.length != target.nP || fPlus[0].length != nP || fMinus.length != target.nM || fMinus[0].length != nM) throw failure(Defect.DIMENSION, "A pair morphism needs f+: V+ -> W+ and f-: V- -> W-");
        long bad = 0;
        for (int s : new int[]{1, -1}) { Rational[][] f = s > 0 ? fPlus : fMinus, g = s > 0 ? fMinus : fPlus; int n = dimension(s), m = dimension(-s);
            for (int i = 0; i < n; i++) for (int j = 0; j < m; j++) for (int l = 0; l < n; l++) {
                RationalComplex[] lhs = Qi.fromRational(new Rational[][]{mulVec(f, basisTriple(s, i, j, l))})[0];
                RationalComplex[] rhs = target.triple(s, Qi.fromRational(new Rational[][]{column(f, i)})[0], Qi.fromRational(new Rational[][]{column(g, j)})[0], Qi.fromRational(new Rational[][]{column(f, l)})[0]);
                if (!Qi.equal(lhs, rhs)) bad++;
            } }
        return bad;
    }
    private static Rational[] column(Rational[][] a, int j) { Rational[] o = new Rational[a.length]; for (int i = 0; i < a.length; i++) o[i] = a[i][j]; return o; }
    /** The opposite pair V^op = (V-, V+) with the products exchanged (T2817). */
    public JordanPairStructure opposite() {
        return new JordanPairStructure(name + "^op", nM, nP, (i, j, l) -> basisTriple(-1, i, j, l), (i, j, l) -> basisTriple(1, i, j, l), kMinus, kPlus);
    }
    /**
     * Hermitian Jordan triple identity on W = V- (T2820): [a,b,[c,d,e]] - [c,d,[a,b,e]] = [[a,b,c],d,e] - [c,[b,a,d],e] on basis 5-tuples.
     * Exhaustive when n^5 <= limit, otherwise on the deterministic stride-sample t = 0, stride, 2 stride, ... of the n^5 tuples. Returns {checked, failures}.
     */
    public long[] hermitianIdentity(long limit) {
        int n = nM; long total = (long) n * n * n * n * n, stride = total <= limit ? 1 : total / limit + 1, checked = 0, bad = 0;
        for (long t = 0; t < total; t += stride) {
            long r = t; RationalComplex[] a = Qi.unit(n, (int) (r % n)); r /= n; RationalComplex[] b = Qi.unit(n, (int) (r % n)); r /= n; RationalComplex[] c = Qi.unit(n, (int) (r % n)); r /= n; RationalComplex[] d = Qi.unit(n, (int) (r % n)); r /= n; RationalComplex[] e = Qi.unit(n, (int) (r % n));
            RationalComplex[] lhs = Qi.sub(herm(a, b, herm(c, d, e)), herm(c, d, herm(a, b, e)));
            RationalComplex[] rhs = Qi.sub(herm(herm(a, b, c), d, e), herm(c, herm(b, a, d), e));
            checked++; if (!Qi.equal(lhs, rhs)) bad++;
        }
        return new long[]{checked, bad};
    }
    /**
     * Entries violating self-adjointness of a complex-linear operator X for the trace form of {@link #traceGram()} (T2823/T2833):
     * with &lt;x|y&gt; = x^T G conj(y), &lt;Xx|y&gt; = &lt;x|Xy&gt; for all x, y is X^dagger conj(G) = conj(G) X.
     */
    public static int selfAdjointDefects(RationalComplex[][] x, RationalComplex[][] g) { RationalComplex[][] gc = Qi.conj(g); RationalComplex[][] d = Qi.sub(Qi.mul(Qi.adjoint(x), gc), Qi.mul(gc, x)); int c = 0; for (RationalComplex[] r : d) for (RationalComplex z : r) if (!Qi.isZero(z)) c++; return c; }
    /** Hermitian triple on W = V-: [x,y,z] = {x, kappa_-(y), z}_- (T2821). */
    public RationalComplex[] herm(RationalComplex[] x, RationalComplex[] y, RationalComplex[] z) { return triple(-1, x, kappa(-1, y), z); }
    public int tripleDimension() { return nM; }
    /** D(x,y) = [x,y,.] on W (complex linear). */
    public RationalComplex[][] hermD(RationalComplex[] x, RationalComplex[] y) { return dOperator(-1, x, kappa(-1, y)); }
    /** Q_x(y)=[x,y,x] is ANTILINEAR in y; returned as the matrix M with Q_x(y) = M conj(y) (T2822). */
    public RationalComplex[][] quadraticAntilinearMatrix(RationalComplex[] x) {
        int n = nM; RationalComplex[][] m = Qi.zero(n, n);
        for (int k = 0; k < n; k++) { RationalComplex[] c = herm(x, Qi.unit(n, k), x); for (int r = 0; r < n; r++) m[r][k] = c[r]; }
        return m;
    }
    /** Q_x^2 as a complex-LINEAR map: Q_x(Q_x(y)) = M conj(M conj(y)) = (M conj(M)) y. */
    public RationalComplex[][] quadraticSquared(RationalComplex[] x) { RationalComplex[][] m = quadraticAntilinearMatrix(x); return Qi.mul(m, Qi.conj(m)); }
    /** Gram matrix G[a][b] = Tr D(f_a, f_b) of the trace form <x|y> = Tr D(x,y) (linear in x, antilinear in y; T2824). */
    public RationalComplex[][] traceGram() {
        int n = nM; RationalComplex[][] g = Qi.zero(n, n);
        for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) g[a][b] = Qi.trace(hermD(Qi.unit(n, a), Qi.unit(n, b)));
        return g;
    }
    /** <x|y> from the Gram matrix. */
    public static RationalComplex form(RationalComplex[][] g, RationalComplex[] x, RationalComplex[] y) { RationalComplex s = Qi.ZERO; for (int a = 0; a < x.length; a++) for (int b = 0; b < y.length; b++) if (!Qi.isZero(g[a][b])) s = s.add(x[a].multiply(y[b].conjugate()).multiply(g[a][b])); return s; }
    /** Real Gram of Re<x|y> on the realified 2n-dimensional rational carrier (coordinates Re, Im). */
    public static Rational[][] realGram(RationalComplex[][] g) {
        int n = g.length; Rational[][] r = new Rational[2 * n][2 * n];
        for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) { Rational re = g[a][b].real, im = g[a][b].imaginary; r[a][b] = re; r[n + a][n + b] = re; r[a][n + b] = im; r[n + a][b] = im.negate(); }
        return r;
    }
    /** Hermitian symmetry G[a][b] = conj(G[b][a]). */
    public static boolean hermitian(RationalComplex[][] g) { for (int a = 0; a < g.length; a++) for (int b = 0; b < g.length; b++) if (!g[a][b].equals(g[b][a].conjugate())) return false; return true; }
    /** Exact positivity certificate of the trace form (T2825): Hermitian symmetry plus all-positive pivots of the realified Gram. */
    public boolean tracePositive() { RationalComplex[][] g = traceGram(); if (!hermitian(g)) return false; return RationalEchelon.positiveDefinite(realGram(g)); }
    public void requirePositive() { if (!tracePositive()) throw failure(Defect.NOT_POSITIVE, name + ": trace form is not positive definite"); }
}
