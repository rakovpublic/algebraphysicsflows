package algebra.concrete;

import mathematics.numbers.CCDRFinitePath;

/** Registers six finite input combinations in the EXISTING engine. No coupling is invented. */
public final class CCDRFinitePathAlgebra extends ConcreteAlgebra<CCDRFinitePath> {
    private static final long serialVersionUID=1L;
    public final algebra.imp.Algebra<mathematics.topology.CDTRenormalizationGroup> suppliedRGMaps;
    public CCDRFinitePathAlgebra(ConcreteMathematics math) {
        super(carrier("CCDRFinitePath",CCDRFinitePath.class,"Typed finite spacetime/algebra inputs; continuum and coupling unresolved",x->true),math.unit);
        algebra.imp.Algebra<CCDRFinitePath.Result> result=carrier("CCDRFinitePathResult",CCDRFinitePath.Result.class,"Computed finite ingredients, not an SM derivation",x->x.finiteObservables!=null);
        unary("analyze",algebra(),result,false,CCDRFinitePath::analyze);
        unary("finite-operator",algebra(),math.rectangularMatrices.algebra(),true,CCDRFinitePath::finiteOperator);
        suppliedRGMaps=carrier("SuppliedAffineRGMap",mathematics.topology.CDTRenormalizationGroup.class,"Explicit finite map g'=Ag+b; not inferred from CDT data",x->true);
        unary("rg-fixed-points",suppliedRGMaps,math.affineSpaces.algebra(),true,mathematics.topology.CDTRenormalizationGroup::fixedPoints);
        unary("rg-jacobian",suppliedRGMaps,math.rectangularMatrices.algebra(),true,mathematics.topology.CDTRenormalizationGroup::jacobian);
        binary("rg-step",suppliedRGMaps,math.finiteVectors.algebra(),math.finiteVectors.algebra(),true,mathematics.topology.CDTRenormalizationGroup::step);
        law("Each path evaluates its own finite spacetime data and independent algebra input; no spacetime-to-gauge map or continuum limit is inferred.");
    }
}
