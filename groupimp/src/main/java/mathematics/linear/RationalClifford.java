package mathematics.linear;

import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/** Exact Cl(Q^n,diag(q)); ordered blade basis, e_i^2=q_i, including degenerate q. */
public final class RationalClifford implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_DIMENSION=20, MAX_MATRIX_DIMENSION=8;
    private final RationalVector quadratic;
    private final RationalExterior coordinates;
    public RationalClifford(RationalVector quadratic,RationalExterior coordinates) {
        this.quadratic=Objects.requireNonNull(quadratic); this.coordinates=Objects.requireNonNull(coordinates);
        if(quadratic.dimension()!=coordinates.dimension()) throw MathFailure.invalid("Quadratic form and blade dimension disagree");
    }
    public static RationalClifford basis(RationalVector q,int mask) {
        return new RationalClifford(q,new RationalExterior(q.dimension(),Collections.singletonMap(mask,Rational.ONE)));
    }
    public RationalVector quadratic() { return quadratic; }
    public RationalExterior coordinates() { return coordinates; }
    public int dimension() { return quadratic.dimension(); }
    public BigInteger algebraDimension() { return BigInteger.ONE.shiftLeft(dimension()); }
    private void compatible(RationalClifford b) {
        if(!quadratic.equals(b.quadratic)) throw MathFailure.undefined("Clifford quadratic forms must agree exactly");
    }
    public RationalClifford add(RationalClifford b) { compatible(b); return with(coordinates.add(b.coordinates)); }
    public RationalClifford scale(Rational r) { return with(coordinates.scale(r)); }
    private RationalClifford with(RationalExterior c) { return new RationalClifford(quadratic,c); }
    public RationalClifford grade(int k) { return with(coordinates.grade(k)); }
    public RationalClifford reverse() { return with(coordinates.reverse()); }
    public RationalClifford involution() { return with(coordinates.gradeInvolution()); }
    public RationalClifford conjugate() { return reverse().involution(); }
    public RationalClifford even() { return add(involution()).scale(Rational.of(1,2)); }
    public RationalClifford odd() { return add(involution().scale(Rational.of(-1))).scale(Rational.of(1,2)); }
    public RationalClifford wedge(RationalClifford b) { compatible(b); return with(coordinates.wedge(b.coordinates)); }
    private static int sign(int a,int b) {
        int parity=0;
        while(a!=0) { int bit=Integer.lowestOneBit(a); parity^=Integer.bitCount(b&(bit-1))&1; a^=bit; }
        return parity==0?1:-1;
    }
    /** Left contraction: <A_r B_s>_(s-r), zero for r>s, extended bilinearly. */
    public RationalClifford contract(RationalClifford b) { return multiply(b,true); }
    public RationalClifford multiply(RationalClifford b) { return multiply(b,false); }
    private RationalClifford multiply(RationalClifford b,boolean contraction) {
        compatible(b);
        if((long)coordinates.coefficients().size()*b.coordinates.coefficients().size()>RationalExterior.MAX_PRODUCTS)
            throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Clifford sparse product budget exceeded");
        Map<Integer,Rational> out=new TreeMap<>();
        for(Map.Entry<Integer,Rational> x:coordinates.coefficients().entrySet())
            for(Map.Entry<Integer,Rational> y:b.coordinates.coefficients().entrySet()) {
                int a=x.getKey(),c=y.getKey(),mask=a^c;
                if(contraction && (Integer.bitCount(a)>Integer.bitCount(c) || Integer.bitCount(mask)!=Integer.bitCount(c)-Integer.bitCount(a))) continue;
                Rational value=x.getValue().multiply(y.getValue()).multiply(Rational.of(sign(a,c)));
                for(int repeat=a&c;repeat!=0;repeat&=repeat-1) value=value.multiply(quadratic.get(Integer.numberOfTrailingZeros(repeat)));
                Rational total=out.getOrDefault(mask,Rational.ZERO).add(value);
                if(total.signum()==0) out.remove(mask); else out.put(mask,total);
            }
        return with(new RationalExterior(dimension(),out));
    }
    public RationalClifford commutator(RationalClifford b) { return multiply(b).add(b.multiply(this).scale(Rational.of(-1))); }
    public Rational scalar() { return coordinates.toScalar(); }
    /** Inverse for elements with nonzero scalar a*reverse(a)=reverse(a)*a (in particular nonisotropic versors). */
    public RationalClifford versorInverse() {
        Rational norm=multiply(reverse()).scalar();
        if(norm.signum()==0 || !reverse().multiply(this).equals(basis(quadratic,0).scale(norm))) throw MathFailure.undefined("Noninvertible reverse norm");
        return reverse().scale(Rational.ONE.divide(norm));
    }
    /** Twisted adjoint of a homogeneous invertible element; checks preservation of the vector space. */
    public RationalClifford orthogonalAction(RationalClifford vector) {
        compatible(vector); vector.coordinates.toVector();
        if(!even().coordinates.isZero()&&!odd().coordinates.isZero()) throw MathFailure.undefined("Twisted adjoint requires a parity-homogeneous element");
        RationalClifford out=involution().multiply(vector).multiply(versorInverse());
        out.coordinates.toVector(); return out;
    }
    /** Faithful left regular representation, not a minimal spin representation. */
    public RationalMatrix leftMatrix() {
        if(dimension()>MAX_MATRIX_DIMENSION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Regular matrices limited to n<=8");
        int size=1<<dimension(); Rational[][] out=new Rational[size][size];
        for(int j=0;j<size;j++) {
            Map<Integer,Rational> column=multiply(basis(quadratic,j)).coordinates.coefficients();
            for(int i=0;i<size;i++) out[i][j]=column.getOrDefault(i,Rational.ZERO);
        }
        return new RationalMatrix(out);
    }
    /** Clifford automorphism induced by an isometry of this diagonal quadratic space. */
    public RationalClifford isometryMap(RationalMatrix a) {
        int n=dimension();
        if(a.rows()!=n||a.columns()!=n) throw MathFailure.undefined("Isometry matrix dimension mismatch");
        Rational[][] diagonal=new Rational[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) diagonal[i][j]=i==j?quadratic.get(i):Rational.ZERO;
        RationalMatrix g=new RationalMatrix(diagonal);
        if(!a.transpose().multiply(g).multiply(a).equals(g)||a.determinant().signum()==0) throw MathFailure.undefined("Matrix is not an invertible quadratic isometry");
        return with(coordinates.map(a));
    }
    public boolean isCentral() {
        for(int i=0;i<dimension();i++) if(!commutator(basis(quadratic,1<<i)).coordinates.isZero()) return false;
        return true;
    }
    /** Basis of the center: diagonal forms make each blade an independent simultaneous commutation eigenvector (or zero). */
    public List<RationalClifford> centerBasis() {
        if(dimension()>10) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Center enumeration limited to n<=10");
        List<RationalClifford> out=new ArrayList<>();
        for(int i=0;i<(1<<dimension());i++) { RationalClifford e=basis(quadratic,i); if(e.isCentral()) out.add(e); }
        return out;
    }
    @Override public boolean equals(Object o) { return o instanceof RationalClifford && quadratic.equals(((RationalClifford)o).quadratic) && coordinates.equals(((RationalClifford)o).coordinates); }
    @Override public int hashCode() { return Objects.hash(quadratic,coordinates); }
    @Override public String toString() { return "Clifford("+quadratic+")"+coordinates.coefficients(); }
}
