package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Analyzes the anomaly constraints and provenance of derived hypercharge candidates.
 *
 * <p>For each candidate hypercharge Y in the intrinsic charge space, we compute:
 * 1. The trace Tr(Y)
 * 2. The cubic trace Tr(Y^3)
 * 3. Mixed gauge traces (e.g., Tr(T_a T_b Y))
 *
 * <p>We distinguish between:
 * - Algebraically derived charges (from the construction)
 * - Charges selected by mathematical criteria (e.g., trace properties)
 * - Externally supplied benchmarks (Standard Model values)
 *
 * <p>The goal is to determine if any candidate Y satisfies the anomaly cancellation 
 * conditions without requiring external normalization.</p>
 */
public final class DAOHyperchargeAnomalyAnalysis {

    private final List<RationalMatrix> chargeSpaceBasis;
    private final List<RationalMatrix> colourGenerators;
    private final int weakFactorIndex;

    public DAOHyperchargeAnomalyAnalysis(int weakFactorIndex) {
        this.weakFactorIndex = weakFactorIndex;
        this.chargeSpaceBasis = DAOIntrinsicChargeSpace.new(weakFactorIndex).computeChargeSpace();
        this.colourGenerators = RestrictedColorStabilizer.model().generators();
    }

    /**
     * Computes the anomaly coefficients for all candidates in the charge space.
     */
    public List<AnomalyResult> analyzeAnomalies() {
        List<AnomalyResult> results = new ArrayList<>();
        
        for (int i = 0; i < chargeSpaceBasis.size(); i++) {
            RationalMatrix y = chargeSpaceBasis.get(i);
            
            // Trace and Cubic Trace
            Rational traceY = y.trace();
            Rational cubicTraceY = y.multiply(y).multiply(y).trace();
            
            // Mixed Gauge Traces (Anomaly Coefficients)
            // We compute the sum of Tr(T_a T_b Y) over the colour generators.
            // This is related to the mixed gauge anomaly.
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