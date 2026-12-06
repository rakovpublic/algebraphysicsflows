package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.util.*;

/** Open CDT dynamics boundary. A list of matrices is not metric/Regge ensemble data.
 * The previous constant zero action and empty transfer list were not calculations.
 */
public final class CDTActionTransfer {
    public Rational computeReggeAction(List<RationalMatrix> geometryData) { throw MathFailure.undefined("UNRESOLVED: specify metric hinges, deficit angles, boundary terms, couplings and conventions"); }
    public List<RationalMatrix> constructTransferMatrix() { throw MathFailure.undefined("UNRESOLVED: no ensemble sum, weights, measure or spatial state space supplied"); }
    public List<String> getAdmissibleMoves() { throw MathFailure.undefined("UNRESOLVED: admissibility depends on dimension, foliation and actual local gluing data"); }
    public List<RationalMatrix> getTransferMatrices() { return constructTransferMatrix(); }
    public Rational getReggeAction() { throw MathFailure.undefined("UNRESOLVED: no action has been calculated"); }
}
