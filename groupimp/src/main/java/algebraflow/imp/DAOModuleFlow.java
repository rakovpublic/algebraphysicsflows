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
    public static IAlgebraFlow<RationalMatrix> conditionalOrbifold(ConcreteMathematics math,mathematics.linear.RationalVector signs) {
        return math.flow(math.finiteVectors,Collections.singletonList(signs))
                .performAlgebraTransfer("O(Q).octonion-conditional-orbifold-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> gradedOctonionDouble(ConcreteMathematics math) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.unit,Collections.singletonList(mathematics.foundations.Unit.INSTANCE)),math,math.unit.getAlgebraName())
                .performAlgebraTransfer("O(Q).octonion-graded-complex-double-certificate");
    }
    public static IAlgebraFlow<RationalMatrix> complexification(ConcreteMathematics math,List<RationalMatrix> generators,RationalMatrix metric) {
        return math.flow(math.daoModules,Collections.singletonList(new DAOJointModuleDecomposition(generators)))
                .performLeftProjectionOperation("complexification-certificate",metric);
    }
    public static IAlgebraFlow<RationalMatrix> complexModule(ConcreteMathematics math,List<RationalMatrix> generators,RationalMatrix metricAndJ) {
        return math.flow(math.daoModules,Collections.singletonList(new DAOJointModuleDecomposition(generators)))
                .performLeftProjectionOperation("complex-module-certificate",metricAndJ);
    }
    public static IAlgebraFlow<RationalMatrix> complexEigenprojector(ConcreteMathematics math,List<RationalMatrix> generators,RationalMatrix metricAndJ) {
        return math.flow(math.daoModules,Collections.singletonList(new DAOJointModuleDecomposition(generators)))
                .performLeftProjectionOperation("complex-eigenprojector",metricAndJ);
    }
    public static IAlgebraFlow<RationalMatrix> complexProjectors(ConcreteMathematics math,List<RationalMatrix> generators,RationalMatrix metricAndJ) {
        return math.flow(math.daoModules,Collections.singletonList(new DAOJointModuleDecomposition(generators)))
                .performLeftProjectionFlatOperation("complex-primitive-projectors",metricAndJ);
    }
    public static IAlgebraFlow<RationalMatrix> complexHermitianCommutant(ConcreteMathematics math,List<RationalMatrix> generators,RationalMatrix metricAndJ) {
        return math.flow(math.daoModules,Collections.singletonList(new DAOJointModuleDecomposition(generators)))
                .performLeftProjectionFlatOperation("complex-hermitian-commutant",metricAndJ);
    }
    public static IAlgebraFlow<DAOJointModuleDecomposition.Result> execute(ConcreteMathematics math,List<RationalMatrix> generators) {
        return math.flow(math.daoModules,Collections.singletonList(new DAOJointModuleDecomposition(generators)))
                .performAlgebraTransfer("analyze");
    }
}
