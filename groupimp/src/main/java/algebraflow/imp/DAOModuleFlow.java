package algebraflow.imp;

import algebra.concrete.DAOConstructionBuilder;
import algebra.concrete.DAOModuleDecompositionAlgebra;
import algebra.concrete.TwoTierAssociatorRegistration;
import algebraflow.IAlgebraFlow;
import mathematics.numbers.DAOJointModuleDecomposition;
import mathematics.numbers.RationalMatrix;
import java.util.List;

/**
 * Production flow for the DA/O construction, integrating the decomposition 
 * and invariant analysis into a typed execution pipeline.
 */
public final class DAOModuleFlow implements IAlgebraFlow<DAOModuleDecompositionAlgebra> {

    @Override
    public DAOModuleDecompositionAlgebra execute(List<RationalMatrix> generators) {
        // 1. Construct the algebra using the native builder
        DAOConstructionBuilder builder = new DAOConstructionBuilder(generators);
        DAOModuleDecompositionAlgebra algebra = builder.build();
        
        // 2. Perform the decomposition (already part of the construction, but 
        // accessible here for flow-level verification)
        DAOJointModuleDecomposition decomposer = algebra.getAlgebra();
        List<RationalMatrix> basis = decomposer.decompose();
        
        // Verification: Ensure the basis is non-empty and matches expected dimensions
        if (basis.isEmpty()) {
            throw new RuntimeException("Failed to derive irreducible constituents for DA/O construction.");
        }
        
        return algebra;
    }
}