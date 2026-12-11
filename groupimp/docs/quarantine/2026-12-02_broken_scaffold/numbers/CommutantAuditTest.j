package mathematics.numbers;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.util.List;

public class CommutantAuditTest {
    @Test
    public void testCommutantDimensions() {
        RestrictedColorStabilizer color = RestrictedColorStabilizer.model();
        System.out.println("Color Commutant Dimension: " + color.commutantDimension());
        System.out.println("Octonion Commutant Dimension: " + color.octonionCommutantDimension());
        System.out.println("Complex Centralizer Dimension: " + color.complexCentralizerDimension());
        System.out.println("Hypercharge Non-Commuting Count: " + color.hyperchargeNonCommutingCount());
        System.out.println("Cubic Anomaly Vanishes: " + color.cubicAnomalyVanishes());
    }

    @Test
    public void testWeakSectorStatus() {
        HistoricalWeakSector weak = HistoricalWeakSector.model();
        System.out.println("Adjoint Contains Doublet: " + weak.adjointContainsDoublet());
        System.out.println("Left Contains Doublet: " + weak.leftContainsDoublet());
        System.out.println("Proposed Plane Invariant: " + weak.proposedPlaneInvariant());
    }
}
