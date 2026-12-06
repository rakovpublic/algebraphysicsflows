package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.numbers.DAOJointModuleDecomposition;
import mathematics.numbers.RationalMatrix;
import java.util.List;

/**
 * Concrete builder for the DA/O construction, encapsulating the derivation of 
 * the joint module decomposition and its associated invariants.
 */
public final class DAOConstructionBuilder implements AlgebraBuilder<DAOModuleDecomposition> {

    private final List<RationalMatrix> generators;

    public DAOConstructionBuilder(List<RationalMatrix> generators) {
        this.generators = generators;
    }

    @Override
    public Algebra<DAOModuleDecomposition> build() {
        // The DA/O construction is defined by the joint module decomposition 
        // of the 16-dimensional Dixon occupation ideal under the derived colour action.
        DAOJointModuleDecomposition decomposer = new DAOJointModuleDecomposition(generators);
        List<RationalMatrix> basis = decomposer.decompose();
        
        // Return a production-ready Algebra instance that wraps the decomposition results.
        return new DAOModuleDecompositionAlgebra(basis, decomposer);
    }

    /**
     * Helper method to verify the integrity of the input generators before construction.
     */
    public boolean validateGenerators() {
        return generators != null && !generators.isEmpty();
    }
}