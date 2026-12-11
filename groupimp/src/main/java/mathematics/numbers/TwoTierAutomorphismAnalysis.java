package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import java.util.*;

/** Automorphism tests are multiplicative, not commutant calculations.
 * The dimension reported is that of the algebraic automorphism group's tangent Lie algebra
 * in characteristic zero; disconnected components are not classified here.
 */
public final class TwoTierAutomorphismAnalysis {
    private final TwoTierAlgebra algebra=new TwoTierAlgebra();
    private final TwoTierAssociatorOperatorAlgebra operators=new TwoTierAssociatorOperatorAlgebra();
    public int getAutomorphismDimension() { return operators.ordinaryDerivations().size(); }
    public boolean isAutomorphism(RationalMatrix t) {
        int n=TwoTierAlgebra.DIMENSION;
        if(t.rows()!=n || t.columns()!=n || t.rank()!=n) return false;
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) {
            int p=TwoTierAlgebra.productBasisIndex(i,j),s=TwoTierAlgebra.productBasisSign(i,j);
            RationalDixonZ2 left=RationalDixonZ2.fromVector(t.column(p).scale(Rational.of(s)));
            RationalDixonZ2 right=RationalDixonZ2.fromVector(t.column(i)).multiply(RationalDixonZ2.fromVector(t.column(j)));
            if(!left.equals(right)) return false;
        }
        return true;
    }
    public boolean preservesNucleus() { throw mathematics.core.MathFailure.undefined("UNRESOLVED: supply a particular automorphism to test"); }
    public boolean preservesCenter() { throw mathematics.core.MathFailure.undefined("UNRESOLVED: supply a particular automorphism to test"); }
    public boolean preservesComplexStructure() { throw mathematics.core.MathFailure.undefined("UNRESOLVED: supply a particular automorphism to test"); }
    public int getCenterStabilizerDimension() {
        List<RationalMatrix> ds=operators.ordinaryDerivations(); if(ds.isEmpty()) return 0;
        Rational[][] constraints=new Rational[TwoTierAlgebra.DIMENSION][ds.size()];
        for(int r=0;r<constraints.length;r++) for(int c=0;c<ds.size();c++) constraints[r][c]=ds.get(c).get(r,1);
        return ds.size()-new RationalMatrix(constraints).rank();
    }
    public List<RationalMatrix> getOctonionStabilizers() { throw mathematics.core.MathFailure.undefined("UNRESOLVED: specify the octonionic structures to stabilize"); }
    public TwoTierAlgebra getAlgebra() { return algebra; }
}
