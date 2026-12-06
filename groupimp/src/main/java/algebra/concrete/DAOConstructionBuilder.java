package algebra.concrete;

import mathematics.numbers.DAOJointModuleDecomposition;
import mathematics.linear.RationalMatrix;
import java.util.List;

/** Compatibility facade; uses the existing concrete carrier, not an invented builder interface. */
public final class DAOConstructionBuilder {
    private final DAOJointModuleDecomposition input;
    public DAOConstructionBuilder(List<RationalMatrix> generators) { input=new DAOJointModuleDecomposition(generators); }
    public DAOModuleDecompositionAlgebra build(ConcreteMathematics math) { return math.daoModules; }
    public DAOJointModuleDecomposition input() { return input; }
    public boolean validateGenerators() { return input.getDimension()>0; }
}
