package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.*;
import java.io.Serializable;
import java.util.*;

/** Explicit weak tensor action on finite algebra-valued fields, NOT an internal
 * gauge or multiplicative spacetime map. Field coordinates reuse Mat(Q).
 * Source: M_N(Q), target: End_Q(A^N), rho(K)f = K f. A is the ACTUAL
 * O(Q) or Dixon-Z2 algebra, never an associative replacement for its product.
 * CDT indices are cochains, CST indices order elements, CFS indices atoms.
 */
public final class FiniteAlgebraFieldAction implements Serializable {
    private static final long serialVersionUID=1L;
    private final CCDRFinitePath.Spacetime spacetime;
    private final CCDRFinitePath.AlgebraicRoute route;
    private final RationalMatrix kernel;
    private FiniteAlgebraFieldAction(CCDRFinitePath.Spacetime s,CCDRFinitePath.AlgebraicRoute a,RationalMatrix k) {
        spacetime=Objects.requireNonNull(s); route=Objects.requireNonNull(a); kernel=Objects.requireNonNull(k);
        if(k.rows()!=k.columns()) throw MathFailure.invalid("Square geometric operator required");
    }
    public static FiniteAlgebraFieldAction cdt(FiniteCausalTriangulation t,CCDRFinitePath.AlgebraicRoute a) {
        return new FiniteAlgebraFieldAction(CCDRFinitePath.Spacetime.CDT,a,new CDTSpectralOperator(t).getDiracOperator());
    }
    public static FiniteAlgebraFieldAction cst(FiniteCausalSet t,CCDRFinitePath.AlgebraicRoute a) {
        return new FiniteAlgebraFieldAction(CCDRFinitePath.Spacetime.CST,a,new CSTDiscreteOperator(t).getDiscreteOperator());
    }
    public static FiniteAlgebraFieldAction cfs(FiniteCausalFermionSystem t,CCDRFinitePath.AlgebraicRoute a) {
        return new FiniteAlgebraFieldAction(CCDRFinitePath.Spacetime.CFS,a,new CFSOperatorExpansion(t,0).computeHessian().get(0));
    }
    /** Supplied scalar operator in the SAME finite field space. No geometry is inferred. */
    public FiniteAlgebraFieldAction withKernel(RationalMatrix k) {
        if(k.rows()!=kernel.rows() || k.columns()!=kernel.columns()) throw MathFailure.invalid("Kernel context dimensions differ");
        return new FiniteAlgebraFieldAction(spacetime,route,k);
    }
    public CCDRFinitePath.Spacetime spacetime() { return spacetime; }
    public CCDRFinitePath.AlgebraicRoute route() { return route; }
    public int algebraDimension() { return route==CCDRFinitePath.AlgebraicRoute.DAO?8:128; }
    public RationalMatrix kernel() { return kernel; }
    private void field(RationalMatrix f) {
        if(f.rows()!=kernel.rows() || f.columns()!=algebraDimension()) throw MathFailure.invalid("Field must have N rows and the actual algebra coordinate dimension");
    }
    public RationalMatrix apply(RationalMatrix f) { field(f); return kernel.multiply(f); }
    /** Reuses native nonassociative multiplication point by point. */
    public RationalMatrix pointwiseProduct(RationalMatrix f,RationalMatrix g) {
        field(f); field(g); Rational[][] result=new Rational[f.rows()][algebraDimension()];
        for(int i=0;i<f.rows();i++) {
            if(route==CCDRFinitePath.AlgebraicRoute.DAO) {
                // Native toVector/fromVector mean PURE IMAGINARY seven-vectors;
                // full fields use the existing eight-coordinate constructor/accessor.
                Rational[] x=new Rational[8],y=new Rational[8];
                for(int j=0;j<8;j++) { x[j]=f.get(i,j); y[j]=g.get(i,j); }
                RationalOctonion value=new RationalOctonion(x).multiply(new RationalOctonion(y));
                for(int j=0;j<8;j++) result[i][j]=value.coordinate(j);
            } else {
                RationalVector value=RationalDixonZ2.fromVector(f.row(i)).multiply(RationalDixonZ2.fromVector(g.row(i))).toVector();
                for(int j=0;j<algebraDimension();j++) result[i][j]=value.get(j);
            }
        }
        return new RationalMatrix(result);
    }
    /** All coefficients of rho(K)(e_s e_t)-rho(K)e_s e_t-e_s rho(K)e_t.
     * e_s is the site's algebra unit. Columns are ordered (s,t).
     * Vanishes iff K=0; the unit witnesses are complete for this scalar lift.
     */
    public RationalMatrix leibnizUnitResiduals() {
        int n=kernel.rows(); Rational[][] result=new Rational[n][n*n];
        for(int r=0;r<n;r++) for(int s=0;s<n;s++) for(int t=0;t<n;t++) {
            Rational x=s==t?kernel.get(r,s):Rational.ZERO;
            if(r==t) x=x.subtract(kernel.get(r,s)); if(r==s) x=x.subtract(kernel.get(r,t));
            result[r][s*n+t]=x;
        }
        return new RationalMatrix(result);
    }
    /** Coefficients of rho(K)(e_s e_t)-rho(K)e_s rho(K)e_t.
     * Vanishing is equivalent to at most one nonzero entry per row, equal to 1.
     * That condition suffices for ALL products, including nonassociative A.
     */
    public RationalMatrix multiplicativeUnitResiduals() {
        int n=kernel.rows(); Rational[][] result=new Rational[n][n*n];
        for(int r=0;r<n;r++) for(int s=0;s<n;s++) for(int t=0;t<n;t++)
            result[r][s*n+t]=(s==t?kernel.get(r,s):Rational.ZERO).subtract(kernel.get(r,s).multiply(kernel.get(r,t)));
        return new RationalMatrix(result);
    }
    public boolean preservesUnit() {
        for(int r=0;r<kernel.rows();r++) { Rational sum=Rational.ZERO; for(int s=0;s<kernel.columns();s++) sum=sum.add(kernel.get(r,s)); if(!sum.equals(Rational.ONE)) return false; }
        return true;
    }
    /** Necessary and sufficient skew-adjointness in the declared coordinate metric. */
    public RationalMatrix metricSkewResidual() { return kernel.add(kernel.transpose()); }
    /** Descent through (F tensor id_A), using the existing exact kernel/intertwiner solver.
     * The result is unique only for surjective F. This is LINEAR descent, not a
     * statement that F preserves the field algebra product.
     */
    public RationalMatrix inducedKernel(RationalMatrix f) { return RationalOperatorDescent.induced(f,kernel); }
}
