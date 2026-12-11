package mathematics.structures;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/** Pointed skeletal Q-linear braided category on Z/n; scalar associators and braidings checked exactly. */
public final class PointedBraidedCategory implements Serializable {
    private static final long serialVersionUID=1L;
    private final RationalTensor associator;
    private final RationalMatrix braiding;
    private final int order;
    public PointedBraidedCategory(RationalTensor associator,RationalMatrix braiding) {
        this.associator=Objects.requireNonNull(associator); this.braiding=Objects.requireNonNull(braiding); order=braiding.rows();
        if(order>8) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Pointed category order limit 8");
        if(braiding.columns()!=order||!associator.shape().equals(Arrays.asList(order,order,order))) throw MathFailure.invalid("Associator/braiding dimensions disagree");
        if(!verify()) throw MathFailure.invalid("Pointed category violates normalization, pentagon or hexagon");
    }
    public int order() { return order; }
    public RationalTensor associator() { return associator; }
    public RationalMatrix braiding() { return braiding; }
    private void label(int a) { if(a<0||a>=order) throw MathFailure.undefined("Simple-object label outside Z/n"); }
    public int fusion(int a,int b) { label(a); label(b); return (a+b)%order; }
    public int dual(int a) { label(a); return (order-a)%order; }
    public Rational r(int a,int b) { label(a); label(b); return braiding.get(a,b); }
    public Rational omega(int a,int b,int c) { label(a); label(b); label(c); return associator.get(a,b,c); }
    public boolean verify() {
        for(int a=0;a<order;a++) for(int b=0;b<order;b++) {
            if(r(a,b).signum()==0||!r(0,a).equals(Rational.ONE)||!r(a,0).equals(Rational.ONE)) return false;
            for(int c=0;c<order;c++) {
                if(omega(a,b,c).signum()==0) return false;
                if((a==0||b==0||c==0)&&!omega(a,b,c).equals(Rational.ONE)) return false;
                // alpha_(a,b,c): (a tensor b) tensor c -> a tensor (b tensor c).
                Rational first=omega(a,b,c).multiply(r(a,fusion(b,c))).multiply(omega(b,c,a));
                Rational second=r(a,b).multiply(omega(b,a,c)).multiply(r(a,c));
                if(!first.equals(second)) return false;
                // Equivalent second hexagon: R(a+b,c)=R(a,c)R(b,c) omega(a,b,c)omega(c,a,b)/omega(a,c,b).
                if(!r(fusion(a,b),c).multiply(omega(a,c,b)).equals(r(a,c).multiply(r(b,c)).multiply(omega(a,b,c)).multiply(omega(c,a,b)))) return false;
                for(int d=0;d<order;d++) {
                    Rational left=omega(b,c,d).multiply(omega(a,fusion(b,c),d)).multiply(omega(a,b,c));
                    Rational right=omega(fusion(a,b),c,d).multiply(omega(a,b,fusion(c,d)));
                    if(!left.equals(right)) return false;
                }
            }
        }
        return true;
    }
    public boolean symmetric() {
        for(int a=0;a<order;a++) for(int b=0;b<order;b++) if(!r(a,b).multiply(r(b,a)).equals(Rational.ONE)) return false; return true;
    }
    /** Full braiding on V tensor V for V=sum of all simple objects, in ordered pair basis. */
    public RationalMatrix braidingMatrix() {
        Rational[][] out=new Rational[order*order][order*order]; for(Rational[] row:out) Arrays.fill(row,Rational.ZERO);
        for(int a=0;a<order;a++) for(int b=0;b<order;b++) out[b*order+a][a*order+b]=r(a,b); return new RationalMatrix(out);
    }
    @Override public String toString() { return "PointedBraided(Z/"+order+",omega="+associator+",R="+braiding+")"; }
}
