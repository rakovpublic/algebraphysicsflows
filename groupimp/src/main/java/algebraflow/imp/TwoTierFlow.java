package algebraflow.imp;

import algebra.concrete.ConcreteMathematics;
import algebraflow.IAlgebraFlow;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.TwoTierAssociatorOperatorAlgebra;
import java.util.Collections;

/** Uses the existing typed AlgebraFlow; no second engine or DA/O result transfer. */
public final class TwoTierFlow {
    private TwoTierFlow() { }
    public static IAlgebraFlow<RationalMatrix> regularBimoduleProjection(ConcreteMathematics math,RationalMatrix operator) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(operator))
                .performOneOperandOperation("CCDRFinitePath.regular-bimodule-first-order-projection");
    }
    public static IAlgebraFlow<RationalMatrix> cfsFixedMomentDescent(ConcreteMathematics math,mathematics.numbers.FiniteCausalFermionSystem measure) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.cfsMeasures,Collections.singletonList(measure)),math,math.ccdrFinitePaths.cfsMeasures.getAlgebraName())
                .performAlgebraTransfer("CCDRFinitePath.cfs-fixed-moment-descent-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> conditionalMajorana(ConcreteMathematics math,RationalMatrix chargesAndMass) {
        return math.flow(math.rectangularMatrices,Collections.singletonList(chargesAndMass))
                .performOneOperandOperation("CCDRFinitePath.conditional-majorana-charge-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> compactRadical(ConcreteMathematics math,TwoTierAssociatorOperatorAlgebra input,boolean graded) {
        return math.flow(math.twoTierOperators,Collections.singletonList(input))
                .performFlatAlgebraTransfer(graded?"compact-radical-j-graded":"compact-radical-j-linear");
    }
    public static IAlgebraFlow<RationalMatrix> binaryWitness(ConcreteMathematics math,TwoTierAssociatorOperatorAlgebra input,RationalMatrix candidate) {
        return math.flow(math.twoTierOperators,Collections.singletonList(input)).performLeftProjectionOperation("binary-leibniz-witness",candidate);
    }
    public static IAlgebraFlow<RationalMatrix> compactActionCertificate(ConcreteMathematics math,TwoTierAssociatorOperatorAlgebra input) {
        return math.flow(math.twoTierOperators,Collections.singletonList(input))
                .performAlgebraTransfer("compact-action-bicommutant-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> compactActionFixedProjector(ConcreteMathematics math,TwoTierAssociatorOperatorAlgebra input) {
        return math.flow(math.twoTierOperators,Collections.singletonList(input))
                .performAlgebraTransfer("compact-action-fixed-projector");
    }
    public static IAlgebraFlow<RationalMatrix> multiplicationEnvelope(ConcreteMathematics math,TwoTierAssociatorOperatorAlgebra input) {
        return math.flow(math.twoTierOperators,Collections.singletonList(input))
                .performAlgebraTransfer("full-multiplication-envelope-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> suppliedEnvelopeSu3(ConcreteMathematics math,TwoTierAssociatorOperatorAlgebra input) {
        return math.flow(math.twoTierOperators,Collections.singletonList(input))
                .performFlatAlgebraTransfer("envelope-supplied-su3");
    }
    public static IAlgebraFlow<RationalMatrix> execute(ConcreteMathematics math,TwoTierAssociatorOperatorAlgebra input) {
        return math.flow(math.twoTierOperators,Collections.singletonList(input))
                .performFlatAlgebraTransfer("associator-preservers");
    }
}
