package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.util.*;

/**
 * Exact derivation of the full colour-module commutant on the 16-dimensional Dixon ideal.
 * 
 * <p>This class solves the system [X, T_a] = 0 for all derived colour generators T_a,
 * and identifies the associative structure and metric-skew Lie algebra k.</p>
 */
public final class DAOCommutantDerivation {

    private final List<RationalMatrix> commutantBasis;
    private final Rational[][][] commutantStructureConstants;
    private final List<RationalMatrix> metricSkewLieAlgebra;
    private final int commutantDimension;
    private final int lieAlgebraDimension;

    public DAOCommutantDerivation(List<RationalMatrix> commutantBasis, 
                                  Rational[][][] commutantStructureConstants, 
                                  List<RationalMatrix> metricSkewLieAlgebra, 
                                  int commutantDimension, 
                                  int lieAlgebraDimension) {
        this.commutantBasis = commutantBasis;
        this.commutantStructureConstants = commutantStructureConstants;
        this.metricSkewLieAlgebra = metricSkewLieAlgebra;
        this.commutantDimension = commutantDimension;
        this.lieAlgebraDimension = lieAlgebraDimension;
    }

    private static final DAOCommutantDerivation MODEL = compute();

    public static DAOCommutantDerivation model() { return MODEL; }

    public List<RationalMatrix> commutantBasis() { return commutantBasis; }
    public Rational[][][] structureConstants() { return commutantStructureConstants; }
    public List<RationalMatrix> lieAlgebra() { return metricSkewLieAlgebra; }
    public int commutantDimension() { return commutantDimension; }
    public int lieAlgebraDimension() { return lieAlgebraDimension; }

    private static DAOCommutantDerivation compute() {
        HistoricalIdealInvariance invariance = HistoricalIdealInvariance.model();
        RationalMatrix basis = invariance.basis();
        RationalMatrix gram = basis.transpose().multiply(basis);
        
        RestrictedColorStabilizer color = RestrictedColorStabilizer.model();
        List<RationalMatrix> generators = color.generators();

        int dim = 16;
        // The commutant is the nullspace of the map L(X) = sum_a [X, Ta]
        // This is a linear map from End(V) to End(V).
        // We represent this as a matrix M of size (8*dim^2) x (dim^2).
        Rational[][] joint = new Rational[generators.size() * dim * dim][dim * dim];
        
        for (int a = 0; a < generators.size(); a++) {
            RationalMatrix Ta = generators.get(a);
            for (int i = 0; i < dim; i++) {
                for (int v = 0; v < dim; v++) {
                    // Equation for (i,v): sum_m X_{im} T_{mv} - sum_m T_{um} X_{mv} = 0
                    for (int u = 0; u < dim; u++) {
                        for (int w = 0; w < dim; w++) {
                            Rational coeff = Rational.ZERO;
                            if (u == i) coeff = coeff.add(Ta.get(w, v));
                            if (w == v) coeff = coeff.subtract(Ta.get(i, u));
                            joint[a * dim * dim + i * dim + v][u * dim + w] = coeff;
                        }
                    }
                }
            }
        }

        RationalMatrix systemMat = new RationalMatrix(joint);
        List<RationalVector> nullspace = systemMat.nullspace();
        
        List<RationalMatrix> cBasis = new ArrayList<>();
        for (RationalVector nv : nullspace) {
            Rational[][] m = new Rational[dim][dim];
            for (int r = 0; r < dim; r++) {
                for (int c = 0; c < dim; c++) {
                    m[r][c] = nv.get(r * dim + c);
                }
            }
            cBasis.add(new RationalMatrix(m));
        }
        
        int cDim = cBasis.size();

        // Structure Constants
        Rational[][][] csc = new Rational[cDim][cDim][cDim];
        for (int i = 0; i < cDim; i++) {
            for (int j = 0; j < cDim; j++) {
                RationalMatrix b1 = cBasis.get(i);
                RationalMatrix b2 = cBasis.get(j);
                RationalMatrix bracket = b1.multiply(b2).add(b2.multiply(b1).scale(Rational.ONE.negate()));
                
                RationalMatrix span = flatten(cBasis);
                RationalMatrix solve = span.transpose().multiply(span).inverse().multiply(span.transpose());
                
                // Project bracket onto the basis: sum_k f_{ij}^k B_k = bracket
                // We find coefficients c_k by solving the system.
                Rational[] bVecArr = new Rational[dim * dim];
                for (int k = 0; k < dim * dim; k++) {
                    bVecArr[k] = bracket.get(k / dim, k % dim);
                }
                RationalVector bVec = new RationalVector(bVecArr);
                RationalVector coeffs = solve.multiply(bVec);
                
                for (int k = 0; k < cDim; k++) {
                    csc[i][j][k] = coeffs.get(k);
                }
            }
        }

        // Metric-Skew Lie Algebra k
        List<RationalMatrix> msl = new ArrayList<>();
        for (RationalMatrix B : cBasis) {
            if (B.transpose().multiply(gram).add(gram.multiply(B)).isZero()) {
                msl.add(B);
            }
        }

        return new DAOCommutantDerivation(cBasis, csc, msl, cDim, msl.size());
    }

    private static RationalMatrix commutator(RationalMatrix a, RationalMatrix b) {
        return a.multiply(b).add(b.multiply(a).scale(Rational.ONE.negate()));
    }

    private static RationalMatrix flatten(List<RationalMatrix> matrices) {
        int size = matrices.get(0).rows();
        Rational[][] rows = new Rational[size * size][matrices.size()];
        for (int k = 0; k < matrices.size(); k++) {
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    rows[r * size + c][k] = matrices.get(k).get(r, c);
                }
            }
        }
        return new RationalMatrix(rows);
    }
}
