package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Solves for the linear constraints on a Dirac operator D satisfying gauge equivariance.
 *
 * <p>The condition [D, rho(X)] = 0 for all X in the gauge algebra g implies that D
 * must be an intertwiner of the representation rho. This class constructs the 
 * system of linear equations for the entries of D and computes the solution space.</p>
 */
public final class DAOGaugeCompatibleDiracSolver {

    private final List<RationalMatrix> gaugeGenerators;
    private final int dim = 16;

    public DAOGaugeCompatibleDiracSolver(List<RationalMatrix> generators) {
        this.gaugeGenerators = generators;
    }

    /**
     * Computes the space of Dirac operators D such that [D, rho(X)] = 0.
     * Returns a basis for the solution space.
     */
    public List<RationalMatrix> solve() {
        int variables = dim * dim;
        List<Rational[]> equations = new ArrayList<>();

        for (RationalMatrix g : gaugeGenerators) {
            // For each generator g, we require [D, g] = 0
            // This is a system of dim^2 linear equations on the dim^2 entries of D.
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

    /**
     * Filters the solution space for self-adjointness (D = D^T).
     */
    public List<RationalMatrix> filterSelfAdjoint() {
        List<RationalMatrix> all = solve();
        List<RationalMatrix> result = new ArrayList<>();
        for (RationalMatrix d : all) {
            if (d.equals(d.transpose())) {
                result.add(d);
            }
        }
        return result;
    }

    /**
     * Filters the solution space for grading compatibility (D gamma = -gamma D).
     */
    public List<RationalMatrix> filterGradingCompatible(RationalMatrix gamma) {
        List<RationalMatrix> all = solve();
        List<RationalMatrix> result = new ArrayList<>();
        for (RationalMatrix d : all) {
            if (d.multiply(gamma).equals(gamma.multiply(d).scale(Rational.ONE.negate()))) {
                result.add(d);
            }
        }
        return result;
    }

    /**
     * Filters the solution space for real structure compatibility (J D = -D J).
     */
    public List<RationalMatrix> filterRealStructureCompatible(RationalMatrix j) {
        List<RationalMatrix> all = solve();
        List<RationalMatrix> result = new ArrayList<>();
        for (RationalMatrix d : all) {
            if (d.multiply(j).equals(j.multiply(d).scale(Rational.ONE.negate()))) {
                result.add(d);
            }
        }
        return result;
    }

    public int solutionDimension() {
        return solve().size();
    }
}