package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalAffineSpace;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.FiniteCausalFermionSystem;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/** Exact local constrained diagnostics, not a minimizing-measure solver.
 * Coordinates per atom: (weight, x00, x01=x10, x11).
 * All weights are positive, all operators strictly indefinite, all pair
 * discriminants nonzero. B <= supplied bound; volume and trace are fixed at
 * their current values. Active B is included as an equality for two-sided
 * tangent tests. KKT sign and constraint qualification are checked separately.
 */
public final class CFSConstraintAnalysis implements Serializable {
    private static final long serialVersionUID=1L;
    private final FiniteCausalFermionSystem system;
    private final Rational bound;
    private transient RationalMatrix gradients;
    public CFSConstraintAnalysis(FiniteCausalFermionSystem system,Rational bound) {
        this.system=Objects.requireNonNull(system); this.bound=Objects.requireNonNull(bound);
        if(bound.compareTo(system.boundednessFunctional())<0) throw MathFailure.invalid("Infeasible boundedness bound");
        for(int i=0;i<system.size();i++) {
            if(system.weight(i).signum()<=0) throw MathFailure.undefined("Strictly positive atom weights required");
            if(system.operator(i).determinant().signum()>=0) throw MathFailure.undefined("Strictly indefinite support required");
        }
        // The original jet validates every active spectral branch, including i=j.
        variation(zero()).firstDerivative();
    }
    public int dimension() { return 4*system.size(); }
    public boolean boundednessActive() { return bound.equals(system.boundednessFunctional()); }
    private RationalVector zero() {
        Rational[] z=new Rational[dimension()]; Arrays.fill(z,Rational.ZERO); return new RationalVector(z);
    }
    private RationalVector unit(int index) {
        Rational[] z=new Rational[dimension()]; Arrays.fill(z,Rational.ZERO); z[index]=Rational.ONE; return new RationalVector(z);
    }
    public CFSCausalActionVariation variation(RationalVector direction) {
        if(direction.dimension()!=dimension()) throw MathFailure.invalid("Four coordinates per atom required");
        List<RationalMatrix> v=new ArrayList<>(); List<Rational> dw=new ArrayList<>();
        for(int i=0;i<system.size();i++) {
            int k=4*i; dw.add(direction.get(k));
            v.add(new RationalMatrix(new Rational[][]{{direction.get(k+1),direction.get(k+2)},
                    {direction.get(k+2),direction.get(k+3)}}));
        }
        return new CFSCausalActionVariation(system,v,dw);
    }
    /** Rows: dS, dV, dTrace, dB. */
    public synchronized RationalMatrix gradients() {
        if(gradients==null) {
            Rational[][] g=new Rational[4][dimension()];
            for(int c=0;c<dimension();c++) {
                CFSCausalActionVariation v=variation(unit(c));
                g[0][c]=v.firstDerivative(); g[1][c]=v.volumeFirstDerivative();
                g[2][c]=v.traceFirstDerivative(); g[3][c]=v.boundednessFirstDerivative();
            }
            gradients=new RationalMatrix(g);
        }
        return gradients;
    }
    public RationalMatrix constraintJacobian() {
        int rows=boundednessActive()?3:2; Rational[][] c=new Rational[rows][dimension()];
        for(int r=0;r<rows;r++) for(int j=0;j<dimension();j++) c[r][j]=gradients().get(r+1,j);
        return new RationalMatrix(c);
    }
    public boolean regular() { RationalMatrix c=constraintJacobian(); return c.rank()==c.rows(); }
    /** Full rational basis for the equality-linearized tangent. May be empty. */
    public List<RationalVector> tangentBasis() { return constraintJacobian().nullspace(); }
    /** I - C^+ C; valid even for dependent constraint gradients. */
    public RationalMatrix tangentProjector() {
        return RationalMatrix.identity(dimension()).subtract(constraintJacobian().rowProjector());
    }
    /** d = -P grad S. Under regularity, a nonzero d lifts to a feasible descent curve. */
    public RationalVector descentDirection() { return tangentProjector().multiply(gradients().row(0)).scale(Rational.of(-1)); }
    /** All solutions of C^T lambda = -grad S, not automatic KKT certificates. */
    public RationalAffineSpace stationaryMultipliers() {
        return constraintJacobian().transpose().solve(gradients().row(0).scale(Rational.of(-1)));
    }
    /** Supplied exact stationary multiplier, with kappa >= 0 when B is active. */
    public boolean kktMultiplier(RationalVector multipliers) {
        RationalMatrix c=constraintJacobian();
        if(multipliers.dimension()!=c.rows()) throw MathFailure.invalid("One multiplier per active constraint required");
        if(boundednessActive() && multipliers.get(2).signum()<0) return false;
        return c.transpose().multiply(multipliers).add(gradients().row(0)).equals(zero());
    }
    private Rational lagrangianSecond(RationalVector direction,RationalVector multipliers) {
        CFSCausalActionVariation v=variation(direction);
        Rational result=v.secondDerivative().add(multipliers.get(1).multiply(v.traceSecondDerivative()));
        if(boundednessActive()) result=result.add(multipliers.get(2).multiply(v.boundednessSecondDerivative()));
        return result;
    }
    /** Hessian of S+lambda_V V+lambda_T Trace+kappa(B-bound), by exact polarization.
     * Defined for any correctly sized multiplier. A necessary-minimum interpretation
     * additionally requires KKT and constraint qualification; neither is inferred.
     */
    public RationalMatrix lagrangianHessian(RationalVector multipliers) {
        if(multipliers.dimension()!=constraintJacobian().rows())
            throw MathFailure.invalid("One multiplier per active constraint required");
        Rational[][] h=new Rational[dimension()][dimension()]; Rational[] diagonal=new Rational[dimension()];
        for(int i=0;i<dimension();i++) { diagonal[i]=lagrangianSecond(unit(i),multipliers); h[i][i]=diagonal[i]; }
        for(int i=0;i<dimension();i++) for(int j=0;j<i;j++) {
            Rational value=lagrangianSecond(unit(i).add(unit(j)),multipliers)
                    .subtract(diagonal[i]).subtract(diagonal[j]).divide(Rational.of(2));
            h[i][j]=value; h[j][i]=value;
        }
        return new RationalMatrix(h);
    }
}
