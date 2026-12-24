package mathematics.topology;

import java.util.List;
import java.util.Map;
import java.util.OptionalInt;

/** Read contract of the existing intrinsic path carrier,not a new carrier construction or proof admission.
 * The registered runtime type remains IntrinsicCarrierResult;implementing this interface is not evidence.
 * Basis covariance,global Q descent,physical spinor descent and family multiplicity are separate claims.
 */
public interface FrameFreeCarrierResult {
    enum Scope { INTRINSIC_FINITE_FREE_PATH_GROUPOID }
    Scope carrierScope();
    int fibreRank();
    List<Map<String,Object>> fibreRecords();
    List<Map<String,Object>> transportRecords();
    List<Map<String,Object>> componentRecords();
    String basisChangeLaw();
    String recordedIsomorphismProof();
    boolean sourceFrameAssigned();
    boolean selectedQ();
    boolean pathIndependentTrivialisationClaimed();
    boolean physicalConnectionClaimed();
    boolean physicalFamilyDerived();
    OptionalInt physicalFamilyCount();
}
