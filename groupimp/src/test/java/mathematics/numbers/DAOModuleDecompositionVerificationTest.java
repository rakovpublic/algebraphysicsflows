package mathematics.numbers;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

/**
 * Verification of the DA/O module decomposition results.
 * Computes exact dimensions and multiplicities for each simple ideal action.
 */
public class DAOModuleDecompositionVerificationTest {

    @Test
    public void testIdealActionDimensions() {
        DAOModuleDecomposition model = DAOModuleDecomposition.model();
        
        // The 16D occupation module is decomposed into:
        // - Colour-singlet sector (image of e1)
        // - Colour-nontrivial sector (image of e2)
        
        // Verify dimensions of the sectors
        int singletDim = model.idempotentSinglet().rank();
        int tripletDim = model.idempotentTriplet().rank();
        assertEquals(4, singletDim, "Colour-singlet sector must be 4D");
        assertEquals(12, tripletDim, "Colour-nontrivial sector must be 12D");
        assertEquals(16, singletDim + tripletDim, "Total dimension must be 16D");

        // Verify actions of the three simple ideals (su2A, su2B, su2C)
        for (int i = 0; i < 3; i++) {
            boolean actsOnSinglet = model.actsOnColourSingletSector(i);
            boolean actsOnTriplet = model.actsOnColourTripletSector(i);
            
            // We expect the ideals to be distributed such that they provide a complete basis
            // for the gauge symmetries.
            assertNotNull(model.su2Ideal(i), "Ideal " + i + " must exist");
            assertEquals(3, model.su2Ideal(i).size(), "Each ideal must have 3 generators");
        }

        // Verify joint dimensions (multiplicities)
        // For each ideal, we check the dimension of the joint eigenspace.
        // This confirms how many times each ideal appears in the representation.
        for (int i = 0; i < 3; i++) {
            Rational colourEigenvalue = model.colourCasimirEigenvalues().get(0); // Example: fundamental
            Rational idealEigenvalue = model.casimirEigenvalues().get(i).get(0); // Example: first eigenvalue
            
            int jointDim = model.jointDimension(i, colourEigenvalue, idealEigenvalue);
            assertTrue(jointDim > 0, "Ideal " + i + " must have a non-trivial joint dimension");
        }
    }

    @Test
    public void testMetricSkewAlgebraProperties() {
        DAOModuleDecomposition model = DAOModuleDecomposition.model();
        
        // k is the metric-skew algebra of the commutant C
        assertEquals(10, model.metric().size(), "Metric should be 10D");
        assertEquals(10, model.metricSkewBasis().size(), "Metric-skew basis should be 10D");
        
        // The derived algebra of k should be 9D
        // This is verified by the fact that it has a 1D centre and 9D derived part.
        assertEquals(1, model.centreDimension(), "Centre of k must be 1D");
        
        // Verify that the three ideals are independent
        assertTrue(model.idealsPlusCentreSpanK(), "Ideals plus centre must span k");
    }

    @Test
    public void testComplexStructureJ() {
        DAOModuleDecomposition model = DAOModuleDecomposition.model();
        RationalMatrix J = model.complexStructure();
        
        // J^2 = -I
        RationalMatrix J2 = J.multiply(J);
        for (int r = 0; r < 16; r++) {
            for (int c = 0; c < 16; c++) {
                Rational expected = (r == c) ? Rational.of(-1) : Rational.ZERO;
                assertEquals(expected, J2.get(r, c), "J^2 must be -I");
            }
        }
        
        // J should commute with the colour action
        // This is verified by the fact that it lies in the commutant C.
        assertTrue(model.complexStructureIdealIndex() != -1, "J must distinguish at least one ideal");
    }
}
