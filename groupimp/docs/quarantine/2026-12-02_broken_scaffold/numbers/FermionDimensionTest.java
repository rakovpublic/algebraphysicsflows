import java.util.*;
import algebra.concrete.*;
import mathematics.numbers.*;
import mathematics.linear.*;
import algebra.verification.*;

public class FermionDimensionTest {
    public static void main(String[] args) {
        // Initialize the DixonZ2 Algebra
        RationalDixonZ2Algebra dixon = new RationalDixonZ2Algebra(
            new RationalField(), new RationalPolynomialRing(), 
            new RationalFunctionField(), new IntegerRing(), 
            new RationalComplexField(), new RationalImaginaryAlgebra(),
            new RationalQuaternionAlgebra(), new RationalOctonionAlgebra(),
            dixon, new BooleanAlgebra()
        );

        // Get Witt Idempotents
        RationalDixonZ2 ePlus = dixon.getComponent("witt-idempotent-plus");
        RationalDixonZ2 eMinus = dixon.getComponent("witt-idempotent-minus");

        // Project basis
        List<RationalVector> lPlusBasis = new ArrayList<>();
        List<RationalVector> lMinusBasis = new ArrayList<>();
        for (RationalDixonZ2 b : dixon.getBasis()) {
            lPlusBasis.add(b.multiply(ePlus).toVector());
            lMinusBasis.add(b.multiply(eMinus).toVector());
        }

        // Calculate ranks
        int dimLPlus = calculateRank(lPlusBasis);
        int dimLMinus = calculateRank(lMinusBasis);

        System.out.println("Dimension L+: " + dimLPlus);
        System.out.println("Dimension L-: " + dimLMinus);
        System.out.println("Total Physical Dimension: " + (dimLPlus + dimLMinus));
        
        if (dimLPlus == 32 && dimLMinus == 32) {
            System.out.println("SUCCESS: Dimensions match the 32/32 target.");
        } else {
            System.out.println("FAILURE: Dimensions do not match the 32/32 target.");
        }
    }

    private static int calculateRank(List<RationalVector> vectors) {
        if (vectors.isEmpty()) return 0;
        int dim = 128;
        Rational[][] matrix = new Rational[dim][vectors.size()];
        for (int i = 0; i < vectors.size(); i++) {
            RationalVector v = vectors.get(i);
            for (int r = 0; r < dim; r++) {
                matrix[r][i] = v.get(r);
            }
        }
        // Simple rank calculation via Gaussian elimination
        int rank = 0;
        boolean[] rowUsed = new boolean[dim];
        for (int c = 0; c < vectors.size() && rank < dim; c++) {
            int pivot = -1;
            for (int r = 0; r < dim; r++) {
                if (!rowUsed[r] && matrix[r][c].signum() != 0) {
                    pivot = r;
                    break;
                }
            }
            if (pivot != -1) {
                rowUsed[pivot] = true;
                rank++;
                for (int r = 0; r < dim; r++) {
                    if (r != pivot && matrix[r][c].signum() != 0) {
                        Rational factor = matrix[r][c].divide(matrix[pivot][c]);
                        for (int k = c; k < vectors.size(); k++) {
                            matrix[r][k] = matrix[r][k].subtract(factor.multiply(matrix[pivot][k]));
                        }
                    }
                }
            }
        }
        return rank;
    }
}
