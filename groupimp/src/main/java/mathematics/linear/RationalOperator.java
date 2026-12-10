package mathematics.linear;
import mathematics.numbers.*;
import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Rational matrices on standard Euclidean spaces, viewed inside M_n(R), n<=8. Not a complete C*-algebra over Q. */
public final class RationalOperator implements Serializable {
    private static final long serialVersionUID=1L;
    private final RationalMatrix matrix;
    public RationalOperator(RationalMatrix matrix) {
        this.matrix=Objects.requireNonNull(matrix);
        if(matrix.rows()!=matrix.columns()) throw MathFailure.invalid("Operators require square matrices");
        if(matrix.rows()>8) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Operator dimension capped at 8");
    }
    public RationalMatrix matrix() { return matrix; }
    public RationalOperator adjoint() { return new RationalOperator(matrix.transpose()); }
    public RationalOperator add(RationalOperator b) { return new RationalOperator(matrix.add(b.matrix)); }
    public RationalOperator multiply(RationalOperator b) { return new RationalOperator(matrix.multiply(b.matrix)); }
    public RationalOperator scale(Rational r) { return new RationalOperator(matrix.scale(r)); }
    public RationalOperator jordan(RationalOperator b) { return multiply(b).add(b.multiply(this)).scale(Rational.of(1,2)); }
    public RationalOperator commutator(RationalOperator b) { return multiply(b).add(b.multiply(this).scale(Rational.of(-1))); }
    public boolean selfAdjoint() { return matrix.equals(matrix.transpose()); }
    public boolean normal() { return multiply(adjoint()).equals(adjoint().multiply(this)); }
    public boolean unitary() { return multiply(adjoint()).matrix.equals(RationalMatrix.identity(matrix.rows())); }
    public boolean projection() { return selfAdjoint()&&multiply(this).equals(this); }
    /** Exact PSD decision by all principal minors, including singular matrices; exponential but n<=8. */
    public boolean positive() {
        if(!selfAdjoint()) return false;
        int n=matrix.rows();
        for(int mask=1;mask<(1<<n);mask++) {
            int size=Integer.bitCount(mask); Rational[][] minor=new Rational[size][size]; int r=0;
            for(int i=0;i<n;i++) if((mask&(1<<i))!=0) { int c=0; for(int j=0;j<n;j++) if((mask&(1<<j))!=0) minor[r][c++]=matrix.get(i,j); r++; }
            if(new RationalMatrix(minor).determinant().signum()<0) return false;
        }
        return true;
    }
    public boolean density() { return positive()&&matrix.trace().equals(Rational.ONE); }
    public boolean pureDensity() { return density()&&projection(); }
    /** Expectation Tr(rho A), requiring a positive normalized state and self-adjoint observable. */
    public Rational expectation(RationalOperator observable) {
        if(!density()||!observable.selfAdjoint()) throw MathFailure.undefined("Expectation requires a density matrix and self-adjoint observable");
        return matrix.multiply(observable.matrix).trace();
    }
    public RationalOperator functionalCalculus(Polynomial p) { return new RationalOperator(matrix.evaluatePolynomial(p)); }
    public Rational normSquared() {
        RationalMatrix gram=matrix.transpose().multiply(matrix); List<Rational> roots=gram.rationalEigenvalues();
        int multiplicity=0; Rational maximum=Rational.ZERO;
        for(Rational r:roots) { multiplicity+=gram.eigenvalueMultiplicity(r); if(r.compareTo(maximum)>0) maximum=r; }
        if(multiplicity!=matrix.rows()) throw MathFailure.undefined("Norm-squared currently requires a rational spectrum of A^T A; no approximate fallback");
        return maximum;
    }
    public List<RationalOperator> commutantBasis() {
        List<RationalOperator> out=new ArrayList<>();
        for(RationalMatrix a:DAOJointModuleDecomposition.commutant(Collections.singletonList(matrix))) out.add(new RationalOperator(a)); return out;
    }
    public Rational projectionRank() {
        if(!projection()) throw MathFailure.undefined("K0 projection class requires a self-adjoint idempotent"); return Rational.of(matrix.rank());
    }
    @Override public boolean equals(Object o) { return o instanceof RationalOperator&&matrix.equals(((RationalOperator)o).matrix); }
    @Override public int hashCode() { return matrix.hashCode(); }
    @Override public String toString() { return "Operator"+matrix; }
}
