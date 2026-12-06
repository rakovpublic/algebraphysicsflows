package algebraflow.imp;

import algebra.concrete.ConcreteMathematics;
import algebraflow.IAlgebraFlow;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.TwoTierAssociatorOperatorAlgebra;
import java.util.Collections;

/** Uses the existing typed AlgebraFlow; no second engine or DA/O result transfer. */
public final class TwoTierFlow {
    private TwoTierFlow() { }
    public static IAlgebraFlow<RationalMatrix> execute(ConcreteMathematics math,TwoTierAssociatorOperatorAlgebra input) {
        return math.flow(math.twoTierOperators,Collections.singletonList(input))
                .performFlatAlgebraTransfer("associator-preservers");
    }
}
