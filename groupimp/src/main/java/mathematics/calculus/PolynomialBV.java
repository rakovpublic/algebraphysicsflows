package mathematics.calculus;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Polynomial functions on the odd cotangent coordinate space (q_i even, theta_i odd), exact over Q. */
public final class PolynomialBV implements Serializable {
    private static final long serialVersionUID=1L;
    private final PolynomialDifferentialForm coordinates;
    public PolynomialBV(PolynomialDifferentialForm coordinates) {
        this.coordinates=Objects.requireNonNull(coordinates);
        if(coordinates.dimension()>8||coordinates.coefficientTermCount()>4096)
            throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Polynomial BV limits: 8 coordinate pairs, 4096 coefficient terms");
    }
    public PolynomialDifferentialForm coordinates() { return coordinates; }
    public PolynomialBV add(PolynomialBV b) { return new PolynomialBV(coordinates.add(b.coordinates)); }
    public PolynomialBV multiply(PolynomialBV b) { return new PolynomialBV(coordinates.wedge(b.coordinates)); }
    public PolynomialBV scale(Rational r) { return new PolynomialBV(coordinates.scale(r)); }
    public PolynomialBV laplacian() {
        PolynomialDifferentialForm out=PolynomialDifferentialForm.zero(coordinates.dimension());
        for(Map.Entry<Integer,MultivariatePolynomial> term:coordinates.coefficients().entrySet()) {
            int position=0;
            for(int bits=term.getKey();bits!=0;bits&=bits-1) {
                int bit=Integer.lowestOneBit(bits),i=Integer.numberOfTrailingZeros(bit);
                MultivariatePolynomial value=term.getValue().partial(i).scale(Rational.of(position%2==0?1:-1));
                out=out.add(new PolynomialDifferentialForm(coordinates.dimension(),Collections.singletonMap(term.getKey()^bit,value))); position++;
            }
        }
        return new PolynomialBV(out);
    }
    /** {a,b}=(-1)^|a|(Delta(ab)-(Delta a)b-(-1)^|a|a Delta b), extended by parity. */
    public PolynomialBV antibracket(PolynomialBV b) {
        if(coordinates.dimension()!=b.coordinates.dimension()) throw MathFailure.undefined("BV odd cotangent coordinate dimensions differ");
        PolynomialBV result=new PolynomialBV(PolynomialDifferentialForm.zero(coordinates.dimension()));
        for(int k:coordinates.degrees()) {
            PolynomialBV a=new PolynomialBV(coordinates.grade(k)); Rational sign=Rational.of(k%2==0?1:-1);
            result=result.add(a.multiply(b).laplacian().add(a.laplacian().multiply(b).scale(Rational.of(-1))).scale(sign)
                .add(a.multiply(b.laplacian()).scale(Rational.of(-1))));
        }
        return result;
    }
    private void requireEven() {
        if(!coordinates.equals(coordinates.gradeInvolution())) throw MathFailure.undefined("BV master action must be even");
    }
    public PolynomialBV classicalMasterResidual() { requireEven(); return antibracket(this).scale(Rational.of(1,2)); }
    /** Residual 1/2{S,S}-h Delta S for formal exp(S/h) convention; h supplied as exact rational specialization. */
    public PolynomialBV quantumMasterResidual(Rational h) { return classicalMasterResidual().add(laplacian().scale(h.negate())); }
    /** Hamiltonian BV differential only when the classical master equation holds. */
    public PolynomialBV differentialOn(PolynomialBV observable) {
        if(!classicalMasterResidual().coordinates.isZero()) throw MathFailure.undefined("Classical master equation fails"); return antibracket(observable);
    }
    @Override public boolean equals(Object o) { return o instanceof PolynomialBV&&coordinates.equals(((PolynomialBV)o).coordinates); }
    @Override public int hashCode() { return coordinates.hashCode(); }
    @Override public String toString() { return "PolynomialBV"+coordinates; }
}
