package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Constructs the space of operators satisfying the constraints for a physical hypercharge.
 *
 * <p>The hypercharge operator Y must satisfy:
 * 1. [Y, T_a] = 0 for all derived colour generators T_a.
 * 2. [Y, S_b] = 0 for all generators S_b of a candidate compact weak factor.
 *
 * <p>This class computes the exact dimension, basis, and invariants of this space to
 * determine if the construction singles out a unique u(1) generator or leaves remaining
 * degrees of freedom.</p>
 */
public final class DAOIntrinsicChargeSpace {

    private final List<RationalMatrix> colourGenerators;
    private final List<RationalMatrix> weakGenerators;
    private final RationalMatrix metric;
    private final int totalDimension = 16;

    /**
     * Constructs the charge space for a specific compact su(2) factor.
     * @param weakFactorIndex The index of the su(2) factor (0, 1, or 2) to use as the weak symmetry.
     */
    public DAOIntrinsicChargeSpace(int weakFactorIndex) {
        DAOModuleDecomposition model = DAOModuleDecomposition.model();
        this.colourGenerators = RestrictedColorStabilizer.model().generators();
        this.weakGenerators = model.su2Ideal(weakFactorIndex);
        this.metric = model.metric();
    }

    /**
     * Computes the space of operators satisfying the hypercharge constraints.
     * Returns the basis and the dimension of the resulting space.
     */
    public List<RationalMatrix> computeChargeSpace() {
        // The space is the intersection of the commutants:
        // C_colour = { X : [X, T_a] = 0 }
        // C_weak   = { X : [X, S_b] = 0 }
        
        List<RationalMatrix> colourCommutant = computeCommutant(colourGenerators);
        List<RationalMatrix> weakCommutant = computeCommutant(weakGenerators);

        // The joint commutant is the intersection of these two spaces.
        // We find this by solving the combined system of equations.
        List<RationalMatrix> jointCommutant = intersectSpaces(colourCommutant, weakCommutant);
        
        return jointCommutant;
    }

    /**
     * Computes the commutant of a set of generators in End_Q(Q^16).
     */
    private List<RationalMatrix> computeCommutant(List<RationalMatrix> generators) {
        int variables = totalDimension * totalDimension;
        List<Rational[]> equations = new ArrayList<>();
        
        for (RationalMatrix gen : generators) {
            for (int row = 0; row < totalDimension; row++) {
                for (int col = 0; col < totalDimension; col++) {
                    Rational[] eq = new Rational[variables];
                    Arrays.fill(eq, Rational.ZERO);
                    for (int k = 0; k < totalDimension; k++) {
                        // (X T)_{row,col}
                        eq[row * totalDimension + k] = eq[row * totalDimension + k]
                                .add(gen.get(k, col));
                        // -(T X)_{row,col}
                        eq[k * totalDimension + col] = eq[k * totalDimension + col]
                                .subtract(gen.get(row, k));
                    }
                    equations.add(eq);
                }
            }
        }
        
        Rational[][] eqMatrix = new Rational[equations.size()][variables];
        for (int i = 0; i < equations.size(); i++) {
            eqMatrix[i] = equations.get(i);
        }
        
        return toMatrices(new RationalMatrix(eqMatrix).nullspace());
    }

    /**
     * Intersection of two subspaces of matrices given by bases (Session 53, T1244 repair). The coefficient map (B1 | -B2) has a nullspace of
     * coefficient vectors (x, y) of length dim B1 + dim B2; each is turned back into the common matrix X = sum x_i B1_i, which is checked to equal
     * sum y_j B2_j exactly. (The pre-Session-53 code read the coefficient vectors themselves as 16 x 16 matrix entries, which is wrong whenever
     * dim B1 + dim B2 is not 256 and meaningless otherwise.)
     */
    private List<RationalMatrix> intersectSpaces(List<RationalMatrix> space1, List<RationalMatrix> space2) {
        return intersect(space1, space2);
    }

    /** Exact intersection of span(space1) and span(space2) (matrices of equal shape); returns an independent basis of common matrices. */
    public static List<RationalMatrix> intersect(List<RationalMatrix> space1, List<RationalMatrix> space2) {
        if (space1.isEmpty() || space2.isEmpty()) return new ArrayList<>();
        int rows = space1.get(0).rows(), cols = space1.get(0).columns();
        for (RationalMatrix m : space1) if (m.rows() != rows || m.columns() != cols) throw new IllegalArgumentException("Matrix shapes differ");
        for (RationalMatrix m : space2) if (m.rows() != rows || m.columns() != cols) throw new IllegalArgumentException("Matrix shapes differ");
        int dim1 = space1.size(), dim2 = space2.size();
        Rational[][] combined = new Rational[rows * cols][dim1 + dim2];
        for (int i = 0; i < dim1; i++) for (int r = 0; r < rows; r++) for (int c = 0; c < cols; c++) combined[r * cols + c][i] = space1.get(i).get(r, c);
        for (int j = 0; j < dim2; j++) for (int r = 0; r < rows; r++) for (int c = 0; c < cols; c++) combined[r * cols + c][dim1 + j] = space2.get(j).get(r, c).negate();
        List<RationalMatrix> out = new ArrayList<>();
        for (RationalVector v : new RationalMatrix(combined).nullspace()) {
            RationalMatrix x = combination(space1, v, 0), y = combination(space2, v, dim1);
            if (!x.equals(y)) throw new IllegalStateException("Reconstructed representatives B1 x and B2 y differ");
            if (x.isZero()) continue;   // dependent input bases
            List<RationalMatrix> t = new ArrayList<>(out); t.add(x);
            if (spanRank(t) > out.size()) out.add(x);
        }
        return out;
    }

    /** Direct exact joint commutant {X : [X, g] = 0 for every g in every list} (one linear system, Session 53). */
    @SafeVarargs
    public static List<RationalMatrix> jointCommutant(int n, List<RationalMatrix>... generatorLists) {
        List<RationalMatrix> all = new ArrayList<>(); for (List<RationalMatrix> g : generatorLists) all.addAll(g);
        return DAOCommutantDerivation.commutantSkew52(all, null, n);
    }

    static RationalMatrix combination(List<RationalMatrix> basis, RationalVector v, int offset) {
        RationalMatrix x = new RationalMatrix(zeros(basis.get(0).rows(), basis.get(0).columns()));
        for (int i = 0; i < basis.size(); i++) { Rational c = v.get(offset + i); if (c.signum() != 0) x = x.add(basis.get(i).scale(c)); }
        return x;
    }
    static Rational[][] zeros(int r, int c) { Rational[][] z = new Rational[r][c]; for (Rational[] row : z) Arrays.fill(row, Rational.ZERO); return z; }
    /** Q-rank of a list of equally shaped matrices (flattened). */
    public static int spanRank(List<RationalMatrix> xs) {
        if (xs.isEmpty()) return 0; int r = xs.get(0).rows(), c = xs.get(0).columns(); Rational[][] a = new Rational[xs.size()][r * c];
        for (int t = 0; t < xs.size(); t++) for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) a[t][i * c + j] = xs.get(t).get(i, j);
        return new RationalMatrix(a).rank();
    }
    static boolean sameSpan(List<RationalMatrix> a, List<RationalMatrix> b) { List<RationalMatrix> u = new ArrayList<>(a); u.addAll(b); int r = spanRank(u); return r == spanRank(a) && r == spanRank(b); }
    static Rational fl(boolean b) { return b ? Rational.ONE : Rational.ZERO; }

    /**
     * T1244 (Session 53). Repaired joint commutant of the colour generators and one compact su(2) ideal of the Dixon colour commutant (weak factor index 0, 1 or 2),
     * computed twice: (a) intersection of the two separately computed commutants with the reconstruction X = B1 x = B2 y, (b) the direct joint system [X, T_a] = 0, [X, S_b] = 0.
     * Input [index]. Rows (8 columns):
     * 0: [index, dim Comm(colour), dim Comm(weak factor), dim of the intersection (a), dim of the joint system (b), flag(the two spaces coincide),
     *    flag(every basis element is 16 x 16 and commutes with all colour and weak generators), length of the coefficient vectors the pre-Session-53 code read as 256 matrix entries];
     * 1: [flag(that length differs from 256: the old reading was out of range / ill-typed), flag(the basis is independent of the order of the two input spaces),
     *    trace of the projector-free invariant: dim Comm(colour) + dim Comm(weak) - dim(sum of the two spaces) (must equal row 0 column 3), 0, 0, 0, 0, 0].
     */
    public static RationalMatrix jointCommutantCertificate(Rational[] in) {
        if (in.length != 1 || !in[0].denominator().equals(java.math.BigInteger.ONE)) throw mathematics.core.MathFailure.invalid("Supply [weak factor index 0, 1 or 2]");
        int idx = in[0].numerator().intValueExact(); if (idx < 0 || idx > 2) throw mathematics.core.MathFailure.invalid("Weak factor index must be 0, 1 or 2");
        DAOIntrinsicChargeSpace cs = new DAOIntrinsicChargeSpace(idx);
        List<RationalMatrix> cc = DAOCommutantDerivation.commutantSkew52(cs.colourGenerators, null, 16), cw = DAOCommutantDerivation.commutantSkew52(cs.weakGenerators, null, 16);
        List<RationalMatrix> a = intersect(cc, cw), b = jointCommutant(16, cs.colourGenerators, cs.weakGenerators), a2 = intersect(cw, cc);
        boolean ok = true; for (RationalMatrix x : a) { ok &= x.rows() == 16 && x.columns() == 16; for (RationalMatrix g : cs.colourGenerators) ok &= x.multiply(g).equals(g.multiply(x)); for (RationalMatrix g : cs.weakGenerators) ok &= x.multiply(g).equals(g.multiply(x)); }
        List<RationalMatrix> sum = new ArrayList<>(cc); sum.addAll(cw); int grass = cc.size() + cw.size() - spanRank(sum);
        Rational[] r0 = {Rational.of(idx), Rational.of(cc.size()), Rational.of(cw.size()), Rational.of(a.size()), Rational.of(b.size()), fl(sameSpan(a, b) && a.size() == b.size()), fl(ok), Rational.of(cc.size() + cw.size())};
        Rational[] r1 = {fl(cc.size() + cw.size() != 256), fl(sameSpan(a, a2)), Rational.of(grass), Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO, Rational.ZERO};
        return new RationalMatrix(new Rational[][]{r0, r1});
    }

    private List<RationalMatrix> toMatrices(List<RationalVector> vectors) {
        List<RationalMatrix> result = new ArrayList<>();
        for (RationalVector v : vectors) {
            Rational[][] entries = new Rational[totalDimension][totalDimension];
            for (int r = 0; r < totalDimension; r++) {
                for (int c = 0; c < totalDimension; c++) {
                    entries[r][c] = v.get(r * totalDimension + c);
                }
            }
            result.add(new RationalMatrix(entries));
        }
        return result;
    }

    public int getDimension() {
        return computeChargeSpace().size();
    }

    public List<RationalMatrix> getBasis() {
        return computeChargeSpace();
    }

    /**
     * Computes the trace of the hypercharge operator.
     */
    public Rational getTrace(int basisIndex) {
        return computeChargeSpace().get(basisIndex).trace();
    }

    /**
     * Computes the quadratic trace Tr(Y^2).
     */
    public Rational getQuadraticTrace(int basisIndex) {
        RationalMatrix y = computeChargeSpace().get(basisIndex);
        return y.multiply(y).trace();
    }

    /**
     * Computes the cubic trace Tr(Y^3).
     */
    public Rational getCubicTrace(int basisIndex) {
        RationalMatrix y = computeChargeSpace().get(basisIndex);
        return y.multiply(y).multiply(y).trace();
    }
}