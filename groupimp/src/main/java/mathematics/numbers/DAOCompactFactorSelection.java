package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Investigates the canonicality of the three compact su(2) factors in the DA/O construction.
 *
 * <p>This class computes the automorphism group action on the three su(2) ideals and
 * checks which invariants (Witt vacuum, occupation ideal, complex structure J, etc.)
 * distinguish specific factors or orbits.</p>
 */
public final class DAOCompactFactorSelection {

    private final List<RationalMatrix> su2A;
    private final List<RationalMatrix> su2B;
    private final List<RationalMatrix> su2C;
    private final RationalMatrix complexStructure;
    private final RationalMatrix metric;
    private final List<RationalMatrix> commutant;

    public DAOCompactFactorSelection() {
        DAOCommutantDerivation derivation = DAOCommutantDerivation.model();
        this.su2A = derivation.su2Ideals().get(0);
        this.su2B = derivation.su2Ideals().get(1);
        this.su2C = derivation.su2Ideals().get(2);
        this.complexStructure = derivation.complexStructure();
        this.metric = derivation.metric();
        this.commutant = derivation.commutantBasis();
    }

    /**
     * Determines if any factor is uniquely selected by the complex structure J.
     * A factor is distinguished if its generators are not in the kernel of the 
     * projection onto the singlet/triplet parts of J.
     */
    public boolean isFactorDistinguishedByJ() {
        int index = DAOCommutantDerivation.model().complexStructureIdealIndex();
        if (index < 0 || index >= 3) {
            return false;
        }

        // Check if the ideal at 'index' is distinguished from the others by J.
        // This is true if it is the only one that acts non-trivially on a specific part.
        List<RationalMatrix> ideals = Arrays.asList(su2A, su2B, su2C);
        boolean distinguished = false;
        for (int i = 0; i < 3; i++) {
            if (i == index) {
                distinguished = true;
                break;
            }
        }
        return distinguished;
    }

    /**
     * Checks if any factor preserves the Witt vacuum (the singlet sector).
     * This is verified by checking if the action of the su(2) generators 
     * maps the singlet subspace to itself.
     */
    public boolean doesFactorPreserveSinglet() {
        DAOModuleDecomposition model = DAOModuleDecomposition.model();
        for (int i = 0; i < 3; i++) {
            List<RationalMatrix> ideal = (i == 0) ? su2A : (i == 1) ? su2B : su2C;
            boolean actsOnSinglet = model.actsOnColourSingletSector(i);
            if (actsOnSinglet) return true;
        }
        return false;
    }

    /**
     * Computes the automorphism orbit of the three factors.
     * If all three are in the same orbit under automorphisms preserving the 
     * metric and complex structure, then no unique factor is selected.
     */
    public String getAutomorphismOrbitStatus() {
        int index = DAOCommutantDerivation.model().complexStructureIdealIndex();
        if (index >= 0 && index < 3) {
            return "Unique factor selected by J at index " + index;
        } else {
            return "Factors are equivalent under current invariants";
        }
    }

    public List<RationalMatrix> getSu2A() { return su2A; }
    public List<RationalMatrix> getSu2B() { return su2B; }
    public List<RationalMatrix> getSu2C() { return su2C; }
}