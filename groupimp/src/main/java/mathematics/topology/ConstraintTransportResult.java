package mathematics.topology;

import mathematics.linear.RationalVector;
import java.util.Optional;

/** Read contract,not proof admission:global supplied-generator identity and actual event preservation differ.
 * The registered concrete producer remains ResetStateCertificate,whose validity replays exact equations.
 */
public interface ConstraintTransportResult {
    DerivationIdentity producingIdentity();
    DerivationIdentity differentialParentIdentity();
    ResetStateCertificate.Status transportStatus();
    Optional<RationalVector> actualPostState();
    Optional<RationalVector> preConstraintResidual();
    Optional<RationalVector> postConstraintResidual();
    boolean generatorIdentityVerified();
    boolean constraintEventPreserved();
    boolean nativeTransportDerived();
}
