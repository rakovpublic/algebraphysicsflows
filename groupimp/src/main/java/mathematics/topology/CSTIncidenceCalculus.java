package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.Objects;

/** Label-independent finite causal-set incidence calculus, independent of CDT.
 * Z_xy=1_{x<=y}; C=Z-I is nilpotent even if labels are not topologically sorted.
 * mu=I-C+C^2-...+(-C)^(n-1) inverts Z exactly. No continuum kernel is inferred.
 */
public final class CSTIncidenceCalculus implements Serializable {
    private static final long serialVersionUID=1L;
    private final FiniteCausalSet order;
    public CSTIncidenceCalculus(FiniteCausalSet order) {
        this.order=Objects.requireNonNull(order);
        if(order.size()==0) throw MathFailure.undefined("Native rational matrices require positive dimensions; empty causal set has a unique empty incidence operator");
    }
    public RationalMatrix zeta() {
        int n=order.size(); Rational[][] z=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) z[i][j]=order.related(i,j)?Rational.ONE:Rational.ZERO;
        return new RationalMatrix(z);
    }
    public RationalMatrix mobius() {
        int n=order.size(); RationalMatrix identity=RationalMatrix.identity(n),z=zeta();
        RationalMatrix negativeStrict=identity.subtract(z),power=identity,result=identity;
        for(int k=1;k<n;k++) { power=power.multiply(negativeStrict); result=result.add(power); }
        if(!power.multiply(negativeStrict).isZero() || !z.multiply(result).equals(identity) || !result.multiply(z).equals(identity))
            throw new IllegalStateException("Finite incidence inversion certificate failed");
        return result;
    }
}
