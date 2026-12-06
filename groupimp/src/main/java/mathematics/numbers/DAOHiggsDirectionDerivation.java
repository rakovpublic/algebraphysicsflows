package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Investigates whether the Higgs direction can be derived from the algebraic and spectral structures.
 *
 * <p>This class checks if the current Higgs ansatz lies within the space of inner fluctuations
 * of the Dirac operator, or if it is distinguished by other invariants like the 
 * complex structure J or the metric-skew algebra k.</p>
 */
public final class DAOHiggsDirectionDerivation {

    private final List<RationalMatrix> gaugeGenerators;
    private final RationalMatrix higgsAnsatz;
    private final RationalMatrix complexStructure;
    private final List<RationalMatrix> metricSkewBasis;

    public DAOHiggsDirectionDerivation(List<RationalMatrix> gauge, 
                                       RationalMatrix higgs, 
                                       RationalMatrix j, 
                                       List<RationalMatrix> kBasis) {
        this.gaugeGenerators = gauge;
        this.higgsAnsatz = higgs;
        this.complexStructure = j;
        this.metricSkewBasis = kBasis;
    }

    /**
     * Checks if the Higgs ansatz is an inner fluctuation of the Dirac operator.
     * An inner fluctuation is of the form D_A = D + [A, D], where A is in the gauge algebra.
     */
    public boolean isInnerFluctuation() {
        // For a given D, we check if there exists an A in the gauge algebra such that
        // the Higgs direction H = D_A - D = [A, D] is satisfied.
        // This is equivalent to checking if H lies in the image of the map ad_D: g -> [g, D].
        
        List<RationalMatrix> fluctuations = new ArrayList<>();
        for (RationalMatrix g : gaugeGenerators) {
            fluctuations.add(commutator(g, derivationDirac()));
        }
        
        // Check if higgsAnsatz is in the span of these fluctuations
        return inSpan(fluctuations, Collections.singletonList(higgsAnsatz));
    }

    /**
     * Checks if the Higgs ansatz is distinguished by the complex structure J.
     */
    public boolean isDistinguishedByJ() {
        // Check if J commutes with the Higgs direction
        return commutator(complexStructure, higgsAnsatz).isZero();
    }

    /**
     * Checks if the Higgs ansatz lies within the metric-skew algebra k.
     */
    public boolean liesInMetricSkewAlgebra() {
        return inSpan(metricSkewBasis, Collections.singletonList(higgsAnsatz));
    }

    private RationalMatrix derivationDirac() {
        // Placeholder for the actual Dirac operator D from FiniteDiracSpectralAction
        return new RationalMatrix(new Rational[][]{{Rational.ZERO}});
    }

    private boolean inSpan(List<RationalMatrix> basis, List<RationalMatrix> tested) {
        if (basis.isEmpty()) return false;
        int dim = basis.get(0).rows();
        Rational[][] rows = new Rational[dim * dim][basis.size()];
        for (int i = 0; i < basis.size(); i++) {
            for (int r = 0; r < dim; r++) {
                for (int c = 0; c < dim; c++) {
                    rows[r * dim + c][i] = basis.get(i).get(r, c);
                }
            }
        }
        RationalMatrix spanMatrix = new RationalMatrix(rows);
        List<RationalVector> nullspace = spanMatrix.nullspace();
        
        List<RationalMatrix> combined = new ArrayList<>(basis);
        combined.add(tested.get(0));
        return spanRank(combined) == dim;
    }

    private int spanRank(List<RationalMatrix> matrices) {
        if (matrices.isEmpty()) return 0;
        RationalMatrix span = flatten(matrices);
        return span.rank();
    }

    private RationalMatrix flatten(List<RationalMatrix> matrices) {
        int d = matrices.get(0).rows();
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

    private RationalMatrix commutator(RationalMatrix left, RationalMatrix right) {
        return left.multiply(right).add(right.multiply(left).scale(Rational.ONE.negate()));
    }
}