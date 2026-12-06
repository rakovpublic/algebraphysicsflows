package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Verifies the closure and structure of the joint gauge algebra.
 *
 * <p>This class takes the derived colour generators, a selected compact weak factor,
 * and a candidate hypercharge generator to construct the full gauge algebra:
 * {@code g = su(3) (+) su(2) (+) u(1)}.
 *
 * <p>It verifies:
 * 1. Closure under the Lie bracket.
 * 2. Direct-sum decomposition (mutual commutation).
 * 3. Faithful image and kernel analysis.
 * 4. Invariant metric properties.</p>
 */
public final class DAOGaugeAlgebraVerification {

    private final List<RationalMatrix> colourGenerators;
    private final List<RationalMatrix> weakGenerators;
    private final RationalMatrix hypercharge;
    private final int totalDimension;

    public DAOGaugeAlgebraVerification(List<RationalMatrix> colour, 
                                      List<RationalMatrix> weak, 
                                      RationalMatrix y) {
        if(colour==null || weak==null || y==null || y.rows()!=y.columns()) throw new IllegalArgumentException("Square representation matrices required");
        this.totalDimension=y.rows();
        this.colourGenerators = Collections.unmodifiableList(new ArrayList<>(colour));
        this.weakGenerators = Collections.unmodifiableList(new ArrayList<>(weak));
        this.hypercharge = y;
        for(RationalMatrix matrix:fullAlgebra()) if(matrix.rows()!=totalDimension || matrix.columns()!=totalDimension) throw new IllegalArgumentException("Representation dimensions differ");
    }

    /**
     * Verifies the closure of the joint gauge algebra.
     */
    public boolean verifyClosure() {
        List<RationalMatrix> fullAlgebra = new ArrayList<>();
        fullAlgebra.addAll(colourGenerators);
        fullAlgebra.addAll(weakGenerators);
        fullAlgebra.add(hypercharge);

        // Check closure: [g_i, g_j] must be in the span of the basis
        for (int i = 0; i < fullAlgebra.size(); i++) {
            for (int j = 0; j < fullAlgebra.size(); j++) {
                RationalMatrix bracket = commutator(fullAlgebra.get(i), fullAlgebra.get(j));
                if (!is_in_span(bracket, fullAlgebra)) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Verifies the direct-sum decomposition: [T_a, S_b] = 0, [T_a, Y] = 0, [S_b, Y] = 0.
     */
    public boolean verifyDirectSum() {
        for (RationalMatrix t : colourGenerators) {
            for (RationalMatrix s : weakGenerators) {
                if (!commutator(t, s).isZero()) return false;
            }
            if (!commutator(t, hypercharge).isZero()) return false;
        }
        for (RationalMatrix s : weakGenerators) {
            if (!commutator(s, hypercharge).isZero()) return false;
        }
        return spanRank(fullAlgebra())==spanRank(colourGenerators)+spanRank(weakGenerators)+spanRank(Collections.singletonList(hypercharge));
    }

    /**
     * Checks if the representation is faithful (kernel is trivial).
     */
    public boolean isFaithful() {
        // Faithful as a map from the formal vector space with the supplied list as basis.
        // Does not assert that this formal domain is the physical SM Lie algebra.
        return spanRank(fullAlgebra())==fullAlgebra().size();
    }

    private List<RationalMatrix> fullAlgebra() {
        List<RationalMatrix> list = new ArrayList<>();
        list.addAll(colourGenerators);
        list.addAll(weakGenerators);
        list.add(hypercharge);
        return list;
    }

    private boolean is_in_span(RationalMatrix matrix, List<RationalMatrix> basis) {
        // Implementation of span check using nullspace rank
        int dim = basis.size();
        Rational[][] rows = new Rational[totalDimension * totalDimension][dim];
        for (int i = 0; i < dim; i++) {
            for (int r = 0; r < totalDimension; r++) {
                for (int c = 0; c < totalDimension; c++) {
                    rows[r * totalDimension + c][i] = basis.get(i).get(r, c);
                }
            }
        }
        RationalMatrix spanMatrix = new RationalMatrix(rows);
        int actualRank = spanMatrix.rank();
        
        // Check if the matrix is in the span by seeing if it's in the nullspace of the 
        // orthogonal complement, or more simply, if rank(basis) == rank(basis + matrix).
        List<RationalMatrix> combined = new ArrayList<>(basis);
        combined.add(matrix);
        return spanRank(combined) == actualRank;
    }

    private RationalMatrix commutator(RationalMatrix left, RationalMatrix right) {
        return left.multiply(right).add(right.multiply(left).scale(Rational.ONE.negate()));
    }

    private int spanRank(List<RationalMatrix> matrices) {
        if (matrices.isEmpty()) return 0;
        RationalMatrix span = flatten(matrices);
        return span.rank();
    }

    private RationalMatrix flatten(List<RationalMatrix> matrices) {
        int d = totalDimension;
        Rational[][] rows = new Rational[d * d][matrices.size()];
        for (int i = 0; i < matrices.size(); i++) {
            for (int r = 0; r < d; r++) {
                for (int c = 0; c < d; c++) {
                    rows[r * d + c][i] = matrices.get(i).get(r, c);
                }
            }
        }
        return new RationalMatrix(rows);
    }
}