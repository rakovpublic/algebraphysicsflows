package mathematics.numbers;
import mathematics.calculus.Polynomial;
import mathematics.linear.*;
import mathematics.structures.FiniteAssociativeElement;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/** Exact a+b sqrt(d), squarefree integer d != 0,1, |d|<=10^6. */
public final class RationalQuadratic implements Serializable {
    private static final long serialVersionUID=1L;
    private final int d;
    private final Rational a,b;
    public RationalQuadratic(int d,Rational a,Rational b) {
        long abs=Math.abs((long)d);
        if(abs>1000000) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Quadratic radicand bound 10^6");
        if(d==0||d==1) throw MathFailure.invalid("Quadratic field requires a nonsquare squarefree radicand");
        for(long p=2;p*p<=abs;p++) if(abs%(p*p)==0) throw MathFailure.invalid("Radicand must be squarefree (no implicit field identification)");
        this.d=d; this.a=Objects.requireNonNull(a); this.b=Objects.requireNonNull(b);
    }
    private RationalQuadratic with(Rational c,Rational e) { return new RationalQuadratic(d,c,e); }
    private void compatible(RationalQuadratic other) { if(d!=other.d) throw MathFailure.undefined("Quadratic fields differ"); }
    public int radicand() { return d; }
    public Rational rationalPart() { return a; }
    public Rational radicalPart() { return b; }
    public RationalQuadratic add(RationalQuadratic c) { compatible(c); return with(a.add(c.a),b.add(c.b)); }
    public RationalQuadratic multiply(RationalQuadratic c) { compatible(c); return with(a.multiply(c.a).add(b.multiply(c.b).multiply(Rational.of(d))),a.multiply(c.b).add(b.multiply(c.a))); }
    public RationalQuadratic conjugate() { return with(a,b.negate()); }
    public Rational trace() { return a.multiply(Rational.of(2)); }
    public Rational norm() { return a.multiply(a).subtract(b.multiply(b).multiply(Rational.of(d))); }
    public RationalQuadratic inverse() { Rational n=norm(); return with(a.divide(n),b.negate().divide(n)); }
    public Polynomial minimalPolynomial() {
        if(b.signum()==0) return new Polynomial(a.negate(),Rational.ONE);
        return new Polynomial(norm(),trace().negate(),Rational.ONE);
    }
    public List<RationalQuadratic> orbit() { return equals(conjugate())?Collections.singletonList(this):Arrays.asList(this,conjugate()); }
    public Rational toRational() { if(b.signum()!=0) throw MathFailure.undefined("Element is not in the fixed field Q"); return a; }
    public RationalMatrix regularMatrix() { return new RationalMatrix(new Rational[][]{{a,b.multiply(Rational.of(d))},{b,a}}); }
    public RationalQuadratic fromRegularMatrix(RationalMatrix m) { if(m.rows()!=2||m.columns()!=2||!m.get(0,0).equals(m.get(1,1))||!m.get(0,1).equals(m.get(1,0).multiply(Rational.of(d))))throw MathFailure.undefined("Matrix is not in this quadratic field's regular embedding");return with(m.get(0,0),m.get(1,0)); }
    public RationalMatrix galoisMatrix() { return new RationalMatrix(new Rational[][]{{Rational.ONE,Rational.ZERO},{Rational.ZERO,Rational.of(-1)}}); }
    public FiniteAssociativeElement finiteAlgebra() { Rational[] t=FiniteAssociativeElement.zeros(8);t[0]=Rational.ONE;t[3]=Rational.of(d);t[5]=Rational.ONE;t[6]=Rational.ONE;return new FiniteAssociativeElement(new FiniteAssociativeElement.Presentation(new RationalTensor(new int[]{2,2,2},t)),new RationalVector(a,b)); }
    @Override public boolean equals(Object o) { return o instanceof RationalQuadratic&&d==((RationalQuadratic)o).d&&a.equals(((RationalQuadratic)o).a)&&b.equals(((RationalQuadratic)o).b); }
    @Override public int hashCode() { return Objects.hash(d,a,b); }
    @Override public String toString() { return "Quadratic("+d+":"+a+","+b+")"; }
}
