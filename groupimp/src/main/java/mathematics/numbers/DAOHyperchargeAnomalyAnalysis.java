package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import java.util.*;

/** Exact candidate trace diagnostics. A physical chiral anomaly additionally requires
 * a specified complex Weyl representation and chirality conventions; this class does
 * not derive that representation. All mixed tensor components are retained: summing
 * components can hide nonzero anomalies by cancellation.
 */
public final class DAOHyperchargeAnomalyAnalysis {
    private final List<RationalMatrix> chargeSpaceBasis,colourGenerators,weakGenerators;
    public DAOHyperchargeAnomalyAnalysis(int weakFactorIndex) {
        this(new DAOIntrinsicChargeSpace(weakFactorIndex).computeChargeSpace(),RestrictedColorStabilizer.model().generators(),DAOModuleDecomposition.model().su2Ideal(weakFactorIndex));
    }
    public DAOHyperchargeAnomalyAnalysis(List<RationalMatrix> charges,List<RationalMatrix> colour,List<RationalMatrix> weak) {
        chargeSpaceBasis=Collections.unmodifiableList(new ArrayList<>(charges));
        colourGenerators=Collections.unmodifiableList(new ArrayList<>(colour)); weakGenerators=Collections.unmodifiableList(new ArrayList<>(weak));
        if(charges.isEmpty() || colour.isEmpty() || weak.isEmpty()) throw new IllegalArgumentException("Nonempty candidate and generator lists required");
        int n=charges.get(0).rows();
        List<RationalMatrix> all=new ArrayList<>(charges); all.addAll(colour); all.addAll(weak);
        for(RationalMatrix x:all) if(x.rows()!=n || x.columns()!=n) throw new IllegalArgumentException("Square representation dimensions differ");
    }
    public List<AnomalyResult> analyzeAnomalies() {
        List<AnomalyResult> results=new ArrayList<>();
        for(int i=0;i<chargeSpaceBasis.size();i++) {
            RationalMatrix y=chargeSpaceBasis.get(i);
            results.add(new AnomalyResult(i,y.trace(),y.multiply(y).multiply(y).trace(),mixed(y,colourGenerators),mixed(y,weakGenerators)));
        }
        return Collections.unmodifiableList(results);
    }
    private static RationalMatrix mixed(RationalMatrix y,List<RationalMatrix> generators) {
        Rational[][] tensor=new Rational[generators.size()][generators.size()];
        for(int i=0;i<tensor.length;i++) for(int j=0;j<tensor.length;j++) {
            RationalMatrix anticommutator=generators.get(i).multiply(generators.get(j)).add(generators.get(j).multiply(generators.get(i)));
            tensor[i][j]=y.multiply(anticommutator).trace();
        }
        return new RationalMatrix(tensor);
    }
    public static final class AnomalyResult {
        public final int basisIndex;
        public final Rational trace,cubicTrace;
        /** Legacy aggregate, never a criterion for vanishing of the tensor. */
        @Deprecated public final Rational mixedTrace;
        public final RationalMatrix mixedColourTensor,mixedWeakTensor;
        private AnomalyResult(int index,Rational trace,Rational cubic,RationalMatrix colour,RationalMatrix weak) {
            basisIndex=index; this.trace=trace; cubicTrace=cubic; mixedColourTensor=colour; mixedWeakTensor=weak;
            Rational sum=Rational.ZERO; for(int i=0;i<colour.rows();i++) for(int j=0;j<colour.columns();j++) sum=sum.add(colour.get(i,j));
            mixedTrace=sum.divide(Rational.of(2)); // reproduces the old unsymmetrized summed trace
        }
        public boolean traceDiagnosticsVanish() { return trace.signum()==0 && cubicTrace.signum()==0 && mixedColourTensor.isZero() && mixedWeakTensor.isZero(); }
        @Override public String toString() {
            return "Candidate "+basisIndex+": Tr(Y)="+trace+", Tr(Y^3)="+cubicTrace+", mixedColour="+mixedColourTensor+", mixedWeak="+mixedWeakTensor+"; physical Weyl matching unresolved";
        }
    }
}
