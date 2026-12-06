package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.numbers.DAOModuleDecomposition;
import mathematics.numbers.RationalMatrix;
import java.util.List;

/**
 * Production Algebra instance for the DA/O construction, providing access to 
 * the derived module symmetries and their invariants.
 */
public final class DAOModuleDecompositionAlgebra implements Algebra<DAOModuleDecomposition> {
    private final List<RationalMatrix> basis;
    private final DAOModuleDecomposition decomposer;

    public DAOModuleDecompositionAlgebra(List<RationalMatrix> basis, DAOModuleDecomposition decomposer) {
        this.basis = basis;
        this.decomposer = decomposer;
    }

    @Override
    public DAOModuleDecomposition getAlgebra() {
        return decomposer;
    }

    @Override
    public List<RationalMatrix> getBasis() {
        return basis;
    }

    @Override
    public int getDimension() {
        return decomposer.getDimension();
    }

    @Override
    public String getName() {
        return "DA/O Module Decomposition";
    }
}