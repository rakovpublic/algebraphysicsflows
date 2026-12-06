package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class DAOHyperchargeAnomalyAnalysis {
    private final List<RationalMatrix> chargeSpaceBasis;
    private final List<RationalMatrix> colourGenerators;
    private final int weakFactorIndex;

    public DAOHyperchargeAnomalyAnalysis(int weakFactorIndex) {
        this.weakFactorIndex = weakFactorIndex;
        this.chargeSpaceBasis = DAOIntrinsicChargeSpace.new(weakFactorIndex).computeChargeSpace();
        this.colourGenerators = RestrictedColorStabilizer.model().generators();
    }

    public List<AnomalyResult> analyzeAnomalies() {
        List<AnomalyResult> results = new ArrayList<>();
        for (int i = 0; i < chargeSpaceBasis.size(); i++) {
            RationalMatrix y = chargeSpaceBasis.get(i);
            Rational traceY = y.trace();
            Rational cubicTraceY = y.multiply(y).multiply(y).trace();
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
            return "Candidate " + basisIndex + ": Tr(Y)=" + trace + ", Tr(Y^3)=" + cubicTrace + ", MixedTrace=" + mixedTrace;
        }
    }
}