package mathematics.analytic;

import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Objects;

/**
 * Closed rational interval [lo,hi] with outward-correct arithmetic and rigorous enclosures of exp, sqrt and pi.
 * Every operation returns an interval guaranteed to contain the exact real result; no floating point is used.
 */
public final class RationalInterval implements Serializable {
    private static final long serialVersionUID=1L;
    /** Archimedes-type rational bounds 333/106 < pi < 355/113. */
    /** pi enclosed by its first 35 decimals (3.14159265358979323846264338327950288|419...). */
    public static final RationalInterval PI=new RationalInterval(new Rational(new BigInteger("314159265358979323846264338327950288"),BigInteger.TEN.pow(35)),new Rational(new BigInteger("314159265358979323846264338327950289"),BigInteger.TEN.pow(35)));
    public final Rational lo,hi;
    public RationalInterval(Rational lo,Rational hi) { this.lo=Objects.requireNonNull(lo); this.hi=Objects.requireNonNull(hi); if(lo.compareTo(hi)>0) throw MathFailure.invalid("Empty interval"); }
    public static RationalInterval point(Rational q) { return new RationalInterval(q,q); }
    public static RationalInterval point(long q) { return point(Rational.of(q)); }
    public Rational width() { return hi.subtract(lo); }
    public boolean contains(Rational q) { return lo.compareTo(q)<=0&&q.compareTo(hi)<=0; }
    public boolean containsZero() { return contains(Rational.ZERO); }
    public boolean isPositive() { return lo.signum()>0; }
    public boolean isNegative() { return hi.signum()<0; }
    public RationalInterval add(RationalInterval b) { return new RationalInterval(lo.add(b.lo),hi.add(b.hi)); }
    public RationalInterval negate() { return new RationalInterval(hi.negate(),lo.negate()); }
    public RationalInterval subtract(RationalInterval b) { return add(b.negate()); }
    public RationalInterval multiply(RationalInterval b) { Rational a1=lo.multiply(b.lo),a2=lo.multiply(b.hi),a3=hi.multiply(b.lo),a4=hi.multiply(b.hi); return new RationalInterval(min(min(a1,a2),min(a3,a4)),max(max(a1,a2),max(a3,a4))); }
    public RationalInterval scale(Rational q) { return multiply(point(q)); }
    public RationalInterval inverse() { if(containsZero()) throw MathFailure.undefined("Interval inverse through zero"); return new RationalInterval(Rational.ONE.divide(hi),Rational.ONE.divide(lo)); }
    public RationalInterval divide(RationalInterval b) { return multiply(b.inverse()); }
    public RationalInterval pow(int k) { RationalInterval r=point(1); for(int i=0;i<k;i++) r=r.multiply(this); if(k%2==0&&lo.signum()<0&&hi.signum()>0) return new RationalInterval(Rational.ZERO,r.hi); return r; }
    public RationalInterval hull(RationalInterval b) { return new RationalInterval(min(lo,b.lo),max(hi,b.hi)); }
    static Rational min(Rational a,Rational b) { return a.compareTo(b)<=0?a:b; }
    static Rational max(Rational a,Rational b) { return a.compareTo(b)>=0?a:b; }
    /** Enclosure of exp(q) by Taylor partial sums with the geometric tail bound (valid for 0<=q<K+2), using exp(-q)=1/exp(q). */
    public static RationalInterval exp(Rational q,int terms) {
        if(q.signum()<0) return exp(q.negate(),terms).inverse();
        int halvings=0; Rational x=q; while(x.compareTo(Rational.ONE)>0) { x=x.divide(Rational.of(2)); halvings++; if(halvings>64) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Exponent too large"); }
        Rational s=Rational.ZERO,t=Rational.ONE; for(int k=0;k<=terms;k++) { s=s.add(t); t=t.multiply(x).divide(Rational.of(k+1)); }
        // tail <= t * 1/(1 - x/(terms+2)) with t = x^{K+1}/(K+1)!
        Rational tail=t.divide(Rational.ONE.subtract(x.divide(Rational.of(terms+2))));
        RationalInterval r=new RationalInterval(s,s.add(tail)).rounded(200); for(int i=0;i<halvings;i++) r=r.multiply(r).rounded(200); return r;
    }
    /** Outward rounding to dyadic endpoints with denominator 2^bits (keeps certified enclosures small). */
    public RationalInterval rounded(int bits) { BigInteger d=BigInteger.ONE.shiftLeft(bits); BigInteger[] l=lo.numerator().multiply(d).divideAndRemainder(lo.denominator()); BigInteger fl=l[0]; if(l[1].signum()<0) fl=fl.subtract(BigInteger.ONE); BigInteger[] h=hi.numerator().multiply(d).divideAndRemainder(hi.denominator()); BigInteger ch=h[0]; if(h[1].signum()>0) ch=ch.add(BigInteger.ONE); return new RationalInterval(new Rational(fl,d),new Rational(ch,d)); }
    /** Midpoint as a double (display only). */
    public double approx() { Rational m=lo.add(hi).divide(Rational.of(2)); return new java.math.BigDecimal(m.numerator()).divide(new java.math.BigDecimal(m.denominator()),java.math.MathContext.DECIMAL64).doubleValue(); }
    public RationalInterval exp(int terms) { RationalInterval a=exp(lo,terms),b=exp(hi,terms); return new RationalInterval(a.lo,b.hi); }
    /** Enclosure of sqrt(q), q>=0, with denominator 2^bits. */
    public static RationalInterval sqrt(Rational q,int bits) {
        if(q.signum()<0) throw MathFailure.undefined("sqrt of a negative number"); BigInteger s=BigInteger.ONE.shiftLeft(2*bits);
        BigInteger lowNum=isqrt(q.numerator().multiply(s).divide(q.denominator())); BigInteger d=BigInteger.ONE.shiftLeft(bits);
        Rational low=new Rational(lowNum,d); Rational high=new Rational(lowNum.add(BigInteger.ONE),d);
        if(low.multiply(low).compareTo(q)>0||high.multiply(high).compareTo(q)<0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"sqrt enclosure failed");
        return new RationalInterval(low,high);
    }
    public RationalInterval sqrt(int bits) { return new RationalInterval(sqrt(lo,bits).lo,sqrt(hi,bits).hi); }
    static BigInteger isqrt(BigInteger n) { if(n.signum()==0) return n; BigInteger x=BigInteger.ONE.shiftLeft(n.bitLength()/2+1); while(true) { BigInteger y=x.add(n.divide(x)).shiftRight(1); if(y.compareTo(x)>=0) return x; x=y; } }
    @Override public boolean equals(Object o) { return o instanceof RationalInterval&&lo.equals(((RationalInterval)o).lo)&&hi.equals(((RationalInterval)o).hi); }
    @Override public int hashCode() { return Objects.hash(lo,hi); }
    @Override public String toString() { return "["+lo+", "+hi+"]"; }
}
