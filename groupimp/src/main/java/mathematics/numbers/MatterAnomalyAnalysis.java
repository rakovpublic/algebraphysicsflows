package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Calculates exact traces and anomaly expressions for the derived matter representations.
 *
 * <p>This class investigates:
 * 1. Exact traces Tr(Y) and Tr(Y^3) for all candidate hypercharges Y.
 * 2. Mixed gauge traces using the actual derived representation.
 * 3. Anomaly cancellation from the algebraic construction vs external assumptions.</p>
 */
public final class MatterAnomalyAnalysis {

    private final List<RationalMatrix> matterBasis;
    private final List<RationalMatrix> colourGenerators;
    private final List<RationalMatrix> weakGenerators;

    public MatterAnomalyAnalysis(List<RationalMatrix> matterBasis, 
                                 List<RationalMatrix> colourGenerators, 
                                 List<RationalMatrix> weakGenerators) {
        this.matterBasis = matterBasis;
        this.colourGenerators = colourGenerators;
        this.weakGenerators = weakGenerators;
    }

    /**
     * Calculates anomaly coefficients for all candidate hypercharges in the space.
     */
    public List<AnomalyResult> analyzeAnomalies() {
        List<AnomalyResult> results = new ArrayList<>();
        
        // Iterate over candidates from the intrinsic charge space
        for (int i = 0; i < matterBasis.size(); i++) {
            RationalMatrix y = matterBasis.get(i);
            
            // Exact traces
            Rational traceY = y.trace();
            Rational cubicTraceY = y.multiply(y).multiply(y).trace();
            
            // Mixed gauge traces (anomaly coefficients)
            // Sum of Tr(T_a T_b Y) over the colour generators
            Rational mixedTrace = Rational.ZERO;
            for (RationalMatrix t1 : colourGenerators) {
                for (RationalMatrix t2 : colourGenerators) {
                    mixedTrace = mixedTrace.add(t1.multiply(t2).multiply(y).trace());
                }
            }

            results.add(new AnomalyResult(i, traceY, cubicTraceY, mixedTrace));
        }
        return Collections.unmodifiableList(results);
    }

    /**
     * Data class for anomaly results.
     */
    public static class AnomalyResult {
        public final int basisIndex;
        public final Rational trace;
        public final Rational cubicTrace;
        public final Rational mixedTrace;

        public AnomalyResult(int index, Rational t, Rational ct, Rational mt) {
            this.basisIndex = index;
            this.trace = t;
            this.cubicTrace = ct;
            this.mixedTrace = mt;
        }

        @Override
        public String toString() {
            return String.format("Candidate %d: Tr(Y)=%s, Tr(Y^3)=%s, MixedTrace=%s", 
                    basisIndex, trace, cubicTrace, mixedTrace);
        }
    }
}