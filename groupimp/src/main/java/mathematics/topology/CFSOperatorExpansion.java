package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.FiniteCausalFermionSystem;
import mathematics.numbers.Rational;
import java.util.*;

/** Exact extension of the existing finite n=1 causal FERMION system, not CFT.
 * Hessians here vary measure WEIGHTS at fixed operator support, not the operators.
 */
public final class CFSOperatorExpansion {
    private final FiniteCausalFermionSystem system;
    private final int selected;
    /** Explicitly uses the repository's supplied example, not a derived vacuum. */
    public CFSOperatorExpansion() { this(FiniteCausalFermionSystem.model(),0); }
    public CFSOperatorExpansion(FiniteCausalFermionSystem system,int selectedOperator) {
        this.system=Objects.requireNonNull(system);
        if(selectedOperator<0 || selectedOperator>=system.size()) throw new IllegalArgumentException("Operator index out of range");
        selected=selectedOperator;
    }
    /** All eigenvalues of the selected operator, only when the spectrum is rational. */
    public List<Rational> computeEigenvalues() {
        RationalMatrix a=system.operator(selected); List<Rational> result=new ArrayList<>();
        for(Rational eigen:a.rationalEigenvalues()) for(int k=0;k<a.eigenvalueMultiplicity(eigen);k++) result.add(eigen);
        if(result.size()!=a.rows()) throw MathFailure.undefined("Spectrum contains nonrational eigenvalues; no rational truncation is returned");
        return Collections.unmodifiableList(result);
    }
    public Rational computeTrace() { return system.operator(selected).trace(); }
    public Rational computeDeterminant() { return system.operator(selected).determinant(); }
    public Rational computeCausalAction() { return system.action(); }
    /** d^2 S / dw_i dw_j = L_ij + L_ji, at fixed support operators. */
    public List<RationalMatrix> computeHessian() {
        Rational[][] h=new Rational[system.size()][system.size()];
        for(int i=0;i<h.length;i++) for(int j=0;j<h.length;j++) h[i][j]=system.lagrangian(i,j).add(system.lagrangian(j,i));
        return Collections.singletonList(new RationalMatrix(h));
    }
    public List<Rational> weightGradient() {
        List<Rational> result=new ArrayList<>(); RationalMatrix h=computeHessian().get(0);
        for(int i=0;i<system.size();i++) {
            Rational sum=Rational.ZERO; for(int j=0;j<system.size();j++) sum=sum.add(h.get(i,j).multiply(system.weight(j)));
            result.add(sum);
        }
        return Collections.unmodifiableList(result);
    }
    /** Tr(A), Tr(A^2), ..., Tr(A^n), not heat-kernel coefficients. */
    public List<Rational> computeSpectralInvariants() {
        RationalMatrix a=system.operator(selected),power=RationalMatrix.identity(a.rows()); List<Rational> traces=new ArrayList<>();
        for(int i=1;i<=a.rows();i++) { power=power.multiply(a); traces.add(power.trace()); }
        return Collections.unmodifiableList(traces);
    }
    public List<RationalMatrix> getOperatorBasis() { return system.operators(); }
    public Rational getCausalAction() { return system.action(); }
}
