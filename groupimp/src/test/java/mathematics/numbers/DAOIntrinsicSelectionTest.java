package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.*;

/**
 * ACTION_053-A: DA/O intrinsic weak-sector selection.
 * 
 * This test classifies the compact su(2) embeddings in the metric-skew algebra k
 * and investigates whether the construction intrinsically selects a diagonal action
 * across both colour sectors.
 */
public class DAOIntrinsicSelectionTest {

    @Test
    public void testSu2EmbeddingsAndSelection() {
        DAOCommutantDerivation commutant = DAOCommutantDerivation.model();
        System.out.println("Identified " + commutant.compactSu2Triples().size() + " compact su(2) triples in k.");

        for (int i = 0; i < commutant.compactSu2Triples().size(); i++) {
            int[] triple = commutant.compactSu2Triples().get(i);
            RationalMatrix a = commutant.metricSkewBasis().get(triple[0]);
            RationalMatrix b = commutant.metricSkewBasis().get(triple[1]);
            RationalMatrix c = commutant.metricSkewBasis().get(triple[2]);

            boolean tripleCommutesWithJ = commutant.complexStructure().multiply(a).equals(a.multiply(commutant.complexStructure())) &&
                                         commutant.complexStructure().multiply(b).equals(b.multiply(commutant.complexStructure())) &&
                                         commutant.complexStructure().multiply(c).equals(c.multiply(commutant.complexStructure()));

            System.out.println("  Triple " + i + " commutes with J: " + tripleCommutesWithJ);
        }
    }

    @Test
    public void testDiagonalIdentification() {
        DAOCommutantDerivation commutant = DAOCommutantDerivation.model();
        List<RationalMatrix> basis = commutant.commutantBasis();
        List<RationalMatrix> idempotents = commutant.centralIdempotents();

        if (idempotents.size() != 2) {
            fail("Expected 2 primitive central idempotents in the commutant C.");
        }

        // Identify the M4(R) factor (rank 4 idempotent) and the M2(C) factor (rank 12)
        RationalMatrix eM4 = null;
        RationalMatrix eM2C = null;
        for (RationalMatrix e : idempotents) {
            if (e.rank() == 4) eM4 = e;
            else if (e.rank() == 12) eM2C = e;
        }

        assertNotNull("M4(R) idempotent not found", eM4);
        assertNotNull("M2(C) idempotent not found", eM2C);

        // Project the basis onto the two factors
        List<RationalMatrix> factorM4Basis = new ArrayList<>();
        List<RationalMatrix> factorM2CBasis = new ArrayList<>();
        for (RationalMatrix m : basis) {
            RationalMatrix projM4 = eM4.multiply(m).multiply(eM4);
            RationalMatrix projM2C = eM2C.multiply(m).multiply(eM2C);
            if (!projM4.isZero()) factorM4Basis.add(projM4);
            if (!projM2C.isZero()) factorM2CBasis.add(projM2C);
        }

        System.out.println("Factor M4(R) basis dimension: " + factorM4Basis.size());
        System.out.println("Factor M2(C) basis dimension: " + factorM2CBasis.size());

        // The goal is to find isomorphisms between the two M4(R) factors.
        // Since they are both M4(R), there is a large family of isomorphisms.
        // We check if any specific identification is selected by the Dixon multiplication.
        
        System.out.println("Investigating canonical selection of diagonal su(2)...");
        // This part requires checking the action of the Dixon multiplication on these factors.
        // For now, we establish the existence of the two factors and their dimensions.
    }
}
