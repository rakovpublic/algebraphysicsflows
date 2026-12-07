package algebra.concrete;

import mathematics.numbers.TwoTierAssociatorOperatorAlgebra;

/** Native operation construction, not an implementation of the final registration descriptor. */
public final class TwoTierAssociatorRegistration extends ConcreteAlgebra<TwoTierAssociatorOperatorAlgebra> {
    private static final long serialVersionUID=1L;
    public TwoTierAssociatorRegistration(ConcreteMathematics math) {
        super(carrier("TwoTierTensorOperators",TwoTierAssociatorOperatorAlgebra.class,"Full rational binary/ternary operator equations",x->true),math.unit);
        law("Binary derivations and ternary associator derivations are solved as distinct exact homogeneous systems; each is closed under the operator commutator.");
        unaryFlat("associator-preservers",algebra(),math.rectangularMatrices.algebra(),false,TwoTierAssociatorOperatorAlgebra::solve);
        unaryFlat("ordinary-derivations",algebra(),math.rectangularMatrices.algebra(),false,TwoTierAssociatorOperatorAlgebra::ordinaryDerivations);
        unaryFlat("intersection",algebra(),math.rectangularMatrices.algebra(),false,TwoTierAssociatorOperatorAlgebra::intersectWithDerivations);
        unaryFlat("associator-image",algebra(),math.rectangularMatrices.algebra(),false,TwoTierAssociatorOperatorAlgebra::getAssociatorBasis);
        unaryFlat("compact-radical-j-linear",algebra(),math.rectangularMatrices.algebra(),true,x->x.compactRadicalOperators(false));
        unaryFlat("compact-radical-j-graded",algebra(),math.rectangularMatrices.algebra(),true,x->x.compactRadicalOperators(true));
        binary("binary-leibniz-witness",algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,TwoTierAssociatorOperatorAlgebra::firstBinaryLeibnizDefect);
        unary("radical-product-recovery-certificate",algebra(),math.rectangularMatrices.algebra(),true,TwoTierAssociatorOperatorAlgebra::radicalProductRecoveryCertificate);
        binary("radical-binary-defect-recovery",algebra(),math.rectangularMatrices.algebra(),math.rectangularMatrices.algebra(),true,TwoTierAssociatorOperatorAlgebra::radicalBinaryDefectRecovery);
        unary("lie-closed",algebra(),math.booleans.algebra(),false,TwoTierAssociatorOperatorAlgebra::isLieClosed);
        unary("associator-radical-projector",algebra(),math.rectangularMatrices.algebra(),false,TwoTierAssociatorOperatorAlgebra::associatorRadicalProjector);
        unary("associator-splitting-certificate",algebra(),math.rectangularMatrices.algebra(),true,TwoTierAssociatorOperatorAlgebra::associatorSplittingCertificate);
        unary("binary-structure-certificate",algebra(),math.rectangularMatrices.algebra(),true,TwoTierAssociatorOperatorAlgebra::binaryStructureCertificate);
        unary("ternary-structure-certificate",algebra(),math.rectangularMatrices.algebra(),true,TwoTierAssociatorOperatorAlgebra::ternaryStructureCertificate);
        unary("compact-derivation-structure-certificate",algebra(),math.rectangularMatrices.algebra(),true,TwoTierAssociatorOperatorAlgebra::compactDerivationStructureCertificate);
    }
}
