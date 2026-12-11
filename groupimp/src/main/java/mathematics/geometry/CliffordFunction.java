package mathematics.geometry;

import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * Element of the positive-definite Clifford algebra Cl(d) (gamma_a gamma_b + gamma_b gamma_a = 2 delta_ab, d<=4) with
 * coefficients in Q(x_1..x_n): a local section of the Clifford bundle in an orthonormal frame.  Spinors are realised as
 * Cl(d) itself under left multiplication (a faithful module), so operator identities proved here hold on spinors.
 */
public final class CliffordFunction implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_DIMENSION=4;
    final int d,n; final RationalFunction[] c;
    CliffordFunction(int d,int n,RationalFunction[] c) { this.d=d; this.n=n; this.c=c; }
    public static CliffordFunction zero(int d,int n) { if(d<1||d>MAX_DIMENSION) throw MathFailure.undefined("Clifford dimension 1.."+MAX_DIMENSION); RationalFunction[] c=new RationalFunction[1<<d]; Arrays.fill(c,RationalFunction.constant(n,Rational.ZERO)); return new CliffordFunction(d,n,c); }
    public static CliffordFunction scalar(int d,RationalFunction f) { CliffordFunction z=zero(d,f.variables()); z.c[0]=f; return z; }
    public static CliffordFunction gamma(int d,int n,int a) { CliffordFunction z=zero(d,n); z.c[1<<a]=RationalFunction.constant(n,Rational.ONE); return z; }
    public static CliffordFunction blade(int d,int mask,RationalFunction f) { CliffordFunction z=zero(d,f.variables()); z.c[mask]=f; return z; }
    public int dimension() { return d; }
    public int variables() { return n; }
    public RationalFunction component(int mask) { return c[mask]; }
    static int sign(int a,int b) { int s=0; for(int i=0;i<32;i++) if(((b>>i)&1)==1) s+=Integer.bitCount(a>>>(i+1)); return (s&1)==0?1:-1; }
    public CliffordFunction add(CliffordFunction o) { same(o); RationalFunction[] r=new RationalFunction[c.length]; for(int i=0;i<c.length;i++) r[i]=c[i].add(o.c[i]); return new CliffordFunction(d,n,r); }
    public CliffordFunction subtract(CliffordFunction o) { return add(o.scale(RationalFunction.constant(n,Rational.of(-1)))); }
    public CliffordFunction scale(RationalFunction f) { RationalFunction[] r=new RationalFunction[c.length]; for(int i=0;i<c.length;i++) r[i]=c[i].multiply(f); return new CliffordFunction(d,n,r); }
    public CliffordFunction scale(Rational q) { return scale(RationalFunction.constant(n,q)); }
    public CliffordFunction multiply(CliffordFunction o) { same(o); RationalFunction[] r=new RationalFunction[c.length]; Arrays.fill(r,RationalFunction.constant(n,Rational.ZERO));
        for(int a=0;a<c.length;a++) { if(c[a].isZero()) continue; for(int b=0;b<c.length;b++) { if(o.c[b].isZero()) continue; RationalFunction p=c[a].multiply(o.c[b]); r[a^b]=r[a^b].add(sign(a,b)>0?p:p.negate()); } } return new CliffordFunction(d,n,r); }
    /** Reversion (anti-automorphism reversing products of vectors). */
    public CliffordFunction reverse() { RationalFunction[] r=new RationalFunction[c.length]; for(int a=0;a<c.length;a++) { int k=Integer.bitCount(a); r[a]=((k*(k-1)/2)%2==0)?c[a]:c[a].negate(); } return new CliffordFunction(d,n,r); }
    public CliffordFunction partial(int i) { RationalFunction[] r=new RationalFunction[c.length]; for(int a=0;a<c.length;a++) r[a]=c[a].partial(i); return new CliffordFunction(d,n,r); }
    public CliffordFunction substitute(List<RationalFunction> map) { RationalFunction[] r=new RationalFunction[c.length]; for(int a=0;a<c.length;a++) r[a]=c[a].substitute(map); return new CliffordFunction(d,map.get(0).variables(),r); }
    public boolean isZero() { for(RationalFunction f:c) if(!f.isZero()) return false; return true; }
    /** True when only the scalar component may be nonzero. */
    public boolean isScalar() { for(int a=1;a<c.length;a++) if(!c[a].isZero()) return false; return true; }
    public RationalFunction scalarPart() { return c[0]; }
    /** Inverse of an element whose norm x reverse(x) is a nonzero scalar (true for Clifford-group elements / versors). */
    public CliffordFunction inverse() { CliffordFunction nn=multiply(reverse()); if(!nn.isScalar()||nn.c[0].isZero()) throw MathFailure.undefined("Element is not invertible through its reversion norm"); return reverse().scale(nn.c[0].inverse()); }
    /** Trace on the irreducible spinor module of even dimension d: 2^{d/2} times the scalar part. */
    public RationalFunction spinorTrace() { if(d%2!=0) throw MathFailure.undefined("Spinor trace implemented for even d"); return c[0].scale(Rational.of(1<<(d/2))); }
    void same(CliffordFunction o) { if(o.d!=d||o.n!=n) throw MathFailure.undefined("Clifford dimension or variable mismatch"); }
    @Override public boolean equals(Object o) { if(!(o instanceof CliffordFunction)) return false; CliffordFunction b=(CliffordFunction)o; if(b.d!=d||b.n!=n) return false; for(int i=0;i<c.length;i++) if(!c[i].sameAs(b.c[i])) return false; return true; }
    @Override public int hashCode() { return Objects.hash(d,n); }
    @Override public String toString() { StringBuilder s=new StringBuilder("Cl"+d+"["); for(int a=0;a<c.length;a++) if(!c[a].isZero()) s.append(" e").append(Integer.toBinaryString(a)).append(":").append(c[a]); return s.append("]").toString(); }
}
