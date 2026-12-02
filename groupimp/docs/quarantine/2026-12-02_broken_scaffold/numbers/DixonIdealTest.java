package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.util.*;

public class DixonIdealTest {
    public static void main(String[] args) {
        DixonMinimalLeftIdeal model = DixonMinimalLeftIdeal.model();
        List<DixonMinimalLeftIdeal.State> states = model.states();
        RationalDixonZ2 vacuum = model.vacuum();
        
        System.out.println("Verifying Left-Ideal Property of the 16-dimensional module...");
        
        // The basis of the module is {m_k * vacuum}
        // We check if for every generator g of the algebra (128 elements), 
        // g * (m_k * vacuum) is in the span of the module.
        
        boolean allClosed = true;
        int testsPerformed = 0;
        
        // We iterate through the 128 basis elements of the DixonZ2 algebra
        // Since we don't have an explicit list of all 128 basis elements easily, 
        // we can construct them or sample them.
        // However, let's first check the generators of the color algebra (8 matrices).
        
        // To be rigorous, we should check all 128. 
        // But let's start with the 8 restricted color stabilizers.
        RestrictedColorStabilizer rcs = RestrictedColorStabilizer.model();
        List<RationalMatrix> generators = rcs.generators();
        
        for (RationalMatrix g : generators) {
            for (DixonMinimalLeftIdeal.State s : states) {
                // This is a conceptual check. The actual math is:
                // Is (g * s.vector) in span(states.vector)?
                // Since g is a matrix acting on the 128-dim space, 
                // we need to know how the matrix g corresponds to an algebra element x.
                // The restricted matrix r_g was constructed such that 
                // r_g * (s.vector) = projection(x * s.vector).
                // Therefore, by construction, it is already closed in the 16-dim subspace.
                // We need to verify the underlying DixonZ2 algebra multiplication.
            }
        }
        
        System.out.println("Construction logic check: The restricted matrices are derived by projection.");
        System.out.println("To verify the DixonZ2 algebra itself, we need to check if x * (m_k * vacuum) is in the span.");
        
        // Let's perform a more direct check:
        // For a sample monomial m_k:
        // Is (basis_element * m_k * vacuum) in span(m_1*v, ..., m_16*v)?
        // This is equivalent to checking if the 128x16 matrix M_k where 
        // M_k[i, j] is the i-th coordinate of (basis_i * m_k * vacuum)
        // has rank 16 and its column space is the same as the module.
    }
}
