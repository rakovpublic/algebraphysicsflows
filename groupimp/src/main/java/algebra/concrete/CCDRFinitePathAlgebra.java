package algebra.concrete;

import mathematics.numbers.CCDRFinitePath;

/** Registers six finite input combinations in the EXISTING engine. No coupling is invented. */
public final class CCDRFinitePathAlgebra extends ConcreteAlgebra<CCDRFinitePath> {
    private static final long serialVersionUID=1L;
    public final algebra.imp.Algebra<mathematics.topology.CDTRenormalizationGroup> suppliedRGMaps;
    public final algebra.imp.Algebra<mathematics.topology.CDTStripTransfer> cdtStripTransfers;
    public final algebra.imp.Algebra<mathematics.topology.CSTIncidenceCalculus> cstIncidence;
    public final algebra.imp.Algebra<mathematics.topology.CFSCausalActionVariation> cfsOperatorVariations;
    public CCDRFinitePathAlgebra(ConcreteMathematics math) {
        super(carrier("CCDRFinitePath",CCDRFinitePath.class,"Typed finite spacetime/algebra inputs; continuum and coupling unresolved",x->true),math.unit);
        algebra.imp.Algebra<CCDRFinitePath.Result> result=carrier("CCDRFinitePathResult",CCDRFinitePath.Result.class,"Computed finite ingredients, not an SM derivation",x->x.finiteObservables!=null);
        unary("analyze",algebra(),result,false,CCDRFinitePath::analyze);
        unary("finite-operator",algebra(),math.rectangularMatrices.algebra(),true,CCDRFinitePath::finiteOperator);
        suppliedRGMaps=carrier("SuppliedAffineRGMap",mathematics.topology.CDTRenormalizationGroup.class,"Explicit finite map g'=Ag+b; not inferred from CDT data",x->true);
        unary("rg-fixed-points",suppliedRGMaps,math.affineSpaces.algebra(),true,mathematics.topology.CDTRenormalizationGroup::fixedPoints);
        unary("rg-jacobian",suppliedRGMaps,math.rectangularMatrices.algebra(),true,mathematics.topology.CDTRenormalizationGroup::jacobian);
        binary("rg-step",suppliedRGMaps,math.finiteVectors.algebra(),math.finiteVectors.algebra(),true,mathematics.topology.CDTRenormalizationGroup::step);
        cdtStripTransfers=carrier("CDTRootedStripTransfer",mathematics.topology.CDTStripTransfer.class,"Specified 1+1 causal-word ensemble, not inferred four-dimensional dynamics",x->true);
        unary("strip-transfer",cdtStripTransfers,math.rectangularMatrices.algebra(),false,mathematics.topology.CDTStripTransfer::transfer);
        unary("strip-blocked-transfer",cdtStripTransfers,math.rectangularMatrices.algebra(),false,mathematics.topology.CDTStripTransfer::blockedTransfer);
        unary("strip-balance-metric",cdtStripTransfers,math.rectangularMatrices.algebra(),false,mathematics.topology.CDTStripTransfer::balanceMetric);
        unary("strip-row-tails",cdtStripTransfers,math.rectangularMatrices.algebra(),false,mathematics.topology.CDTStripTransfer::rowTails);
        unary("strip-two-step-tail-bounds",cdtStripTransfers,math.rectangularMatrices.algebra(),true,mathematics.topology.CDTStripTransfer::twoStepTailBounds);
        unary("strip-one-coupling-residual",cdtStripTransfers,math.rationals.algebra(),true,mathematics.topology.CDTStripTransfer::oneCouplingResidual);
        cstIncidence=carrier("CSTIncidenceCalculus",mathematics.topology.CSTIncidenceCalculus.class,"Exact finite order incidence and Mobius inverse; no continuum assertion",x->true);
        unary("cst-zeta",cstIncidence,math.rectangularMatrices.algebra(),false,mathematics.topology.CSTIncidenceCalculus::zeta);
        unary("cst-mobius",cstIncidence,math.rectangularMatrices.algebra(),false,mathematics.topology.CSTIncidenceCalculus::mobius);
        cfsOperatorVariations=carrier("CFSOperatorVariation",mathematics.topology.CFSCausalActionVariation.class,"Fixed-weight unconstrained local operator variations on certified smooth spectral branches",x->true);
        unary("cfs-operator-first-variation",cfsOperatorVariations,math.rationals.algebra(),true,mathematics.topology.CFSCausalActionVariation::firstDerivative);
        unary("cfs-operator-second-variation",cfsOperatorVariations,math.rationals.algebra(),true,mathematics.topology.CFSCausalActionVariation::secondDerivative);
        law("Each path evaluates its own finite spacetime data and independent algebra input; no spacetime-to-gauge map or continuum limit is inferred.");
        law("Rooted strip transfer entries count explicit causal words; finite time blocking need not close in the original one-coupling family.");
        law("Finite causal-set Mobius matrices invert their own order zeta matrices; CFS variations differentiate the actual n=1 action on smooth spectral branches.");
    }
}
