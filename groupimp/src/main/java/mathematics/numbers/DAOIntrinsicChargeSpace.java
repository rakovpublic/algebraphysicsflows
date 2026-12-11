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
     * Computes the intersection of two subspaces represented as bases.
     */
    private List<RationalMatrix> intersectSpaces(List<RationalMatrix> space1, List<RationalMatrix> space2) {
        // This is the nullspace of the combined basis of both spaces.
        // Since we want X such that X = sum x_i B1_i and X = sum y_j B2_j,
        // this is equivalent to finding the kernel of the map (B1 | -B2).
        int dim1 = space1.size();
        int dim2 = space2.size();
        Rational[][] combined = new Rational[totalDimension * totalDimension][dim1 + dim2];
        
        for (int i = 0; i < dim1; i++) {
            for (int row = 0; row < totalDimension; row++) {
                for (int col = 0; col < totalDimension; col++) {
                    combined[row * totalDimension + col][i] = space1.get(i).get(row, col);
                }
            }
        }
        for (int j = 0; j < dim2; j++) {
            for (int row = 0; row < totalDimension; row++) {
                for (int col = 0; col < totalDimension; col++) {
                    combined[row * totalDimension + col][dim1 + j] = space2.get(j).get(row, col).negate();
                }
            }
        }

        return toMatrices(new RationalMatrix(combined).nullspace());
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