package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import java.util.*;

/** Order-derived finite skew link operator D=L-L^T. This is a defined observable,
 * not a claimed continuum spinor Dirac operator or a CDT construction.
 */
public final class CSTDiscreteOperator {
    private final FiniteCausalSet order;
    private final RationalMatrix discreteOperator;
    public CSTDiscreteOperator(List<RationalMatrix> relations) { this(CSTInvariantExpansion.fromMatrices(relations)); }
    public CSTDiscreteOperator(FiniteCausalSet order) {
        this.order=Objects.requireNonNull(order); int n=order.size();
        if(n==0) throw MathFailure.undefined("Zero-sized rational operators are not represented");
        Rational[][] d=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) d[i][j]=Rational.of((order.isLink(i,j)?1:0)-(order.isLink(j,i)?1:0));
        discreteOperator=new RationalMatrix(d);
    }
    public List<Rational> computeSpectrum() {
        RationalMatrix square=discreteOperator.multiply(discreteOperator); List<Rational> result=new ArrayList<>();
        for(Rational eigen:square.rationalEigenvalues()) for(int i=0;i<square.eigenvalueMultiplicity(eigen);i++) result.add(eigen);
        if(result.size()!=square.rows()) throw MathFailure.undefined("D^2 has nonrational eigenvalues; no truncated spectrum is returned");
        return Collections.unmodifiableList(result);
    }
    public List<RationalVector> computeEigenvectors() {
        computeSpectrum(); RationalMatrix square=discreteOperator.multiply(discreteOperator); List<RationalVector> result=new ArrayList<>();
        for(Rational eigen:square.rationalEigenvalues()) result.addAll(square.eigenspace(eigen));
        if(result.size()!=square.rows()) throw MathFailure.undefined("Full rational eigenbasis unavailable");
        return Collections.unmodifiableList(result);
    }
    /** The explicitly intended finite symmetry is skew-adjointness, not weak chirality. */
    public boolean verifySymmetries() { return discreteOperator.transpose().equals(discreteOperator.scale(Rational.of(-1))); }
    public String determineContinuumLimit() { return "UNRESOLVED: no embedding, scale sequence, spin representation or convergence proof"; }
    public RationalMatrix getDiscreteOperator() { return discreteOperator; }
    public List<RationalMatrix> getCausalRelations() { return new CSTInvariantExpansion(order).getCausalRelations(); }
}
