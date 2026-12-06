package algebra.concrete;

import algebra.imp.Algebra;
import mathematics.numbers.TwoTierAssociatorOperatorAlgebra;
import operations.IAbsOperation;
import java.io.Serializable;

/**
 * Registration for the Two-Tier associator operator calculation.
 */
public final class TwoTierAssociatorRegistration implements OperationRegistration {
    public TwoTierAssociatorRegistration() {
        super("two_tier_associator", "Two-Tier Associator Operators", 
               null, null, null, true, false, null);
    }
}