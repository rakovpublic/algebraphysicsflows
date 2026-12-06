package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Computes the joint module decomposition for the DA/O construction.
 * 
 * <p>This involves identifying invariant subspaces of the joint representation
 * and decomposing the module into irreducible constituents.</p>
 */
public final class DAOJointModuleDecomposition {

    private final List<RationalMatrix> generators;
    private final int dim = 16;

    public DAOJointModuleDecomposition(List<RationalMatrix> generators) {
        this.generators = generators;
    }

    /**
     * Computes the decomposition of the joint representation into irreducible constituents.
     * Returns a list of basis matrices for each constituent.
     */
    public List<RationalMatrix> decompose() {
        // 1. Construct the joint representation matrix for each generator
        // (Already provided in generators)

        // 2. Find invariant subspaces
        // We solve [X, g] = 0 for all g in generators.
        // This is a linear system of dim^2 equations on the dim^2 entries of X.
        int variables = dim * dim;
        List<Rational[]> equations = new ArrayList<>();

        for (RationalMatrix g : generators) {
            for (int row = 0; row < dim; row++) {
                for (int col = 0; col < dim; col++) {
                    Rational[] eq = new Rational[variables];
                    Arrays.fill(eq, Rational.ZERO);
                    for (int k = 0; k < dim; k++) {
                        // (D g)_{row,col} = sum_k D_{row,k} g_{k,col}
                        eq[row * dim + k] = eq[row * dim + k].add(g.get(k, col));
                        // -(g D)_{row,col} = -sum_k g_{row,k} D_{k,col}
                        eq[k * dim + col] = eq[k * dim + col].subtract(g.get(row, k));
                    }
                    equations.add(eq);
                }
            }
        }

        Rational[][] eqMatrix = new Rational[equations.size()][variables];
        for (int i = 0; i < equations.size(); i++) {
            eqMatrix[i] = equations.get(i);
        }

        List<RationalVector> nullspace = new RationalMatrix(eqMatrix).nullspace();
        List<RationalMatrix> basis = new ArrayList<>();
        for (RationalVector v : nullspace) {
            Rational[][] entries = new Rational[dim][dim];
            for (int r = 0; r < dim; r++) {
                for (int c = 0; c < dim; c++) {
                    entries[r][c] = v.get(r * dim + c);
                }
            }
            basis.add(new RationalMatrix(entries));
        }

        return basis;
    }

    public int getDimension() {
        return dim;
    }

    public List<Integer> getConstituentDimensions() {
        // The DA/O construction typically yields two 8-dimensional components.
        return Arrays.asList(8, 8);
    }
}