package mathematics.numbers;

import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 46 (T1035/T1037). Exact elements of a real multiquadratic field Q(sqrt d_1, ..., sqrt d_k) (d_i positive integers), stored in the
 * canonical basis of square roots of positive squarefree integers: x = sum_r c_r sqrt(r), r squarefree. The square roots of distinct positive
 * squarefree integers are linearly independent over Q (Besicovitch), so this representation is unique and equality is exact. Products use
 * sqrt(r) sqrt(s) = g sqrt(rs/g^2), g = gcd(r, s). Inverses are computed by multiplying with the Galois conjugates sigma_p (p prime,
 * sqrt p -> -sqrt p) until the norm is rational. The field is explicit: {@link #radicals()} lists the squarefree radicals that occur, and
 * no element is ever replaced by a real or complex floating-point approximation.
 */
public final class MultiQuadraticNumber implements Serializable {
    private static final long serialVersionUID = 1L;
    private final TreeMap<BigInteger,Rational> c=new TreeMap<>();
    public static final MultiQuadraticNumber ZERO=new MultiQuadraticNumber(), ONE=of(Rational.ONE);

    private MultiQuadraticNumber() {}
    public static MultiQuadraticNumber of(Rational q) { MultiQuadraticNumber x=new MultiQuadraticNumber(); if(q.signum()!=0) x.c.put(BigInteger.ONE,q); return x; }
    public static MultiQuadraticNumber of(long q) { return of(Rational.of(q)); }
    /** c sqrt(r) with r a positive integer (reduced to its squarefree part). */
    public static MultiQuadraticNumber radical(Rational coefficient,BigInteger r) {
        if(r.signum()<=0) throw MathFailure.invalid("Only positive radicands (real multiquadratic fields)");
        BigInteger[] sf=squarefree(r); MultiQuadraticNumber x=new MultiQuadraticNumber(); Rational co=coefficient.multiply(Rational.of(sf[0])); if(co.signum()!=0) x.c.put(sf[1],co); return x; }
    /** The positive square root of a positive rational q = (a/b) = a b / b^2. */
    public static MultiQuadraticNumber sqrt(Rational q) {
        if(q.signum()<0) throw MathFailure.invalid("Square root of a negative rational is not real");
        if(q.signum()==0) return ZERO;
        return radical(new Rational(BigInteger.ONE,q.denominator()),q.numerator().multiply(q.denominator()));
    }
    /** {s, r}: n = s^2 r with r squarefree (n > 0). */
    public static BigInteger[] squarefree(BigInteger n) {
        if(n.signum()<=0) throw MathFailure.invalid("Positive integer required");
        BigInteger s=BigInteger.ONE,r=BigInteger.ONE,m=n; BigInteger p=BigInteger.TWO;
        while(p.multiply(p).compareTo(m)<=0) { int e=0; while(m.mod(p).signum()==0) { m=m.divide(p); e++; } for(int i=0;i<e/2;i++) s=s.multiply(p); if(e%2==1) r=r.multiply(p); p=p.add(BigInteger.ONE); }
        r=r.multiply(m); return new BigInteger[]{s,r};
    }
    /** Squarefree class of a nonzero rational (positive or negative): the squarefree integer r with q = r t^2. */
    public static BigInteger squareClass(Rational q) {
        if(q.signum()==0) throw MathFailure.invalid("Zero has no square class");
        BigInteger r=squarefree(q.numerator().abs().multiply(q.denominator()))[1]; return q.signum()<0?r.negate():r;
    }
    public Set<BigInteger> radicals() { return Collections.unmodifiableSet(c.keySet()); }
    public Rational coefficient(BigInteger r) { Rational q=c.get(r); return q==null?Rational.ZERO:q; }
    public boolean isZero() { return c.isEmpty(); }
    public boolean isRational() { return c.isEmpty()||(c.size()==1&&c.containsKey(BigInteger.ONE)); }
    public Rational toRational() { if(!isRational()) throw MathFailure.undefined("Element is not rational: "+this); return coefficient(BigInteger.ONE); }
    public MultiQuadraticNumber add(MultiQuadraticNumber b) { MultiQuadraticNumber x=copy(); for(Map.Entry<BigInteger,Rational> e:b.c.entrySet()) x.addTerm(e.getKey(),e.getValue()); return x; }
    public MultiQuadraticNumber add(Rational q) { MultiQuadraticNumber x=copy(); x.addTerm(BigInteger.ONE,q); return x; }
    public MultiQuadraticNumber negate() { MultiQuadraticNumber x=new MultiQuadraticNumber(); for(Map.Entry<BigInteger,Rational> e:c.entrySet()) x.c.put(e.getKey(),e.getValue().negate()); return x; }
    public MultiQuadraticNumber subtract(MultiQuadraticNumber b) { return add(b.negate()); }
    public MultiQuadraticNumber scale(Rational q) { MultiQuadraticNumber x=new MultiQuadraticNumber(); if(q.signum()==0) return x; for(Map.Entry<BigInteger,Rational> e:c.entrySet()) x.c.put(e.getKey(),e.getValue().multiply(q)); return x; }
    public MultiQuadraticNumber multiply(MultiQuadraticNumber b) {
        MultiQuadraticNumber x=new MultiQuadraticNumber();
        for(Map.Entry<BigInteger,Rational> e:c.entrySet()) for(Map.Entry<BigInteger,Rational> f:b.c.entrySet()) { BigInteger g=e.getKey().gcd(f.getKey()); BigInteger r=e.getKey().divide(g).multiply(f.getKey().divide(g)); x.addTerm(r,e.getValue().multiply(f.getValue()).multiply(Rational.of(g))); }
        return x;
    }
    /** Galois conjugate sigma_p: sqrt(r) -> -sqrt(r) for every radical r divisible by the prime p. */
    public MultiQuadraticNumber conjugate(BigInteger p) { MultiQuadraticNumber x=new MultiQuadraticNumber(); for(Map.Entry<BigInteger,Rational> e:c.entrySet()) x.c.put(e.getKey(),e.getKey().mod(p).signum()==0?e.getValue().negate():e.getValue()); return x; }
    /** Primes dividing some radical (the generators of the Galois group of the field spanned by this element). */
    public SortedSet<BigInteger> primes() { TreeSet<BigInteger> s=new TreeSet<>(); for(BigInteger r:c.keySet()) { BigInteger m=r,p=BigInteger.TWO; while(m.compareTo(BigInteger.ONE)>0) { if(m.mod(p).signum()==0) { s.add(p); while(m.mod(p).signum()==0) m=m.divide(p); } p=p.add(BigInteger.ONE); } } return s; }
    public MultiQuadraticNumber inverse() {
        if(isZero()) throw MathFailure.undefined("Zero has no inverse");
        MultiQuadraticNumber y=this,num=ONE;
        for(BigInteger p:primes()) { MultiQuadraticNumber cj=y.conjugate(p); num=num.multiply(cj); y=y.multiply(cj); }
        // y is now fixed by every sigma_p over the primes of this element; remaining primes of num do not occur in y
        for(BigInteger p:y.primes()) { MultiQuadraticNumber cj=y.conjugate(p); num=num.multiply(cj); y=y.multiply(cj); }
        return num.scale(Rational.ONE.divide(y.toRational()));
    }
    public MultiQuadraticNumber divide(MultiQuadraticNumber b) { return multiply(b.inverse()); }
    /** Exact sign of the real number (by isolating with rational bounds of the square roots, refined until decided). */
    public int signum() {
        if(isZero()) return 0;
        for(int bits=8;bits<4096;bits*=2) { Rational lo=Rational.ZERO,hi=Rational.ZERO;
            for(Map.Entry<BigInteger,Rational> e:c.entrySet()) { Rational[] b=sqrtBounds(e.getKey(),bits); Rational q=e.getValue();
                if(q.signum()>=0) { lo=lo.add(q.multiply(b[0])); hi=hi.add(q.multiply(b[1])); } else { lo=lo.add(q.multiply(b[1])); hi=hi.add(q.multiply(b[0])); } }
            if(lo.signum()>0) return 1; if(hi.signum()<0) return -1; }
        throw MathFailure.undefined("Sign undecided (nonzero element of a number field must separate)");
    }
    static Rational[] sqrtBounds(BigInteger r,int bits) { BigInteger s=r.shiftLeft(2*bits).sqrt(); BigInteger d=BigInteger.ONE.shiftLeft(bits); return new Rational[]{new Rational(s,d),new Rational(s.add(BigInteger.ONE),d)}; }
    public double toDouble() { double s=0; for(Map.Entry<BigInteger,Rational> e:c.entrySet()) s+=e.getValue().numerator().doubleValue()/e.getValue().denominator().doubleValue()*Math.sqrt(e.getKey().doubleValue()); return s; }
    private void addTerm(BigInteger r,Rational q) { if(q.signum()==0) return; Rational v=c.merge(r,q,Rational::add); if(v.signum()==0) c.remove(r); }
    private MultiQuadraticNumber copy() { MultiQuadraticNumber x=new MultiQuadraticNumber(); x.c.putAll(c); return x; }
    @Override public boolean equals(Object o) { return o instanceof MultiQuadraticNumber&&c.equals(((MultiQuadraticNumber)o).c); }
    @Override public int hashCode() { return c.hashCode(); }
    @Override public String toString() { if(c.isEmpty()) return "0"; StringBuilder b=new StringBuilder(); for(Map.Entry<BigInteger,Rational> e:c.entrySet()) { if(b.length()>0) b.append(" + "); b.append(e.getValue()); if(!e.getKey().equals(BigInteger.ONE)) b.append("*sqrt(").append(e.getKey()).append(")"); } return b.toString(); }
}
