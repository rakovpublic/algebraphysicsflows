package algebraflow.imp;

import algebra.concrete.ConcreteMathematics;
import algebraflow.IAlgebraFlow;
import mathematics.numbers.DAOJointModuleDecomposition;
import mathematics.linear.RationalMatrix;
import java.util.Collections;
import java.util.List;

/** Typed entry point delegating execution entirely to the existing AlgebraFlow engine. */
public final class DAOModuleFlow {
    private DAOModuleFlow() { }
    public static IAlgebraFlow<DAOJointModuleDecomposition.Result> execute(ConcreteMathematics math,List<RationalMatrix> generators) {
        return math.flow(math.daoModules,Collections.singletonList(new DAOJointModuleDecomposition(generators)))
                .performAlgebraTransfer("analyze");
    }
}
