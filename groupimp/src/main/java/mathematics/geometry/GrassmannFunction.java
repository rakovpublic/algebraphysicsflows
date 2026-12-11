package mathematics.geometry;

import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.util.*;

/**
 * C4 local superfunction on R^{p|q}: f = sum_A f_A(x) theta^A, theta_i theta_j = -theta_j theta_i, theta_i^2 = 0, with
 * coefficients in Q(x_1..x_p) (q <= 6).  Supports products, parity, left odd derivatives, even derivatives, body,
 * Berezin integration (top coefficient) and composition with a coordinate change whose even images may carry
 * nilpotent parts (finite Taylor expansion).
 */
public final class GrassmannFunction implements Serializable {
    private static final long serialVersionUID=1L;
    public static final int MAX_ODD=6;
    final int p,q; final RationalFunction[] c;
    GrassmannFunction(int p,int q,RationalFunction[] c) { this.p=p; this.q=q; this.c=c; }
    public static GrassmannFunction zero(int p,int q) { if(q<0||q>MAX_ODD) throw MathFailure.undefined("0..6 odd variables"); RationalFunction[] c=new RationalFunction[1<<q]; Arrays.fill(c,RationalFunction.constant(p,Rational.ZERO)); return new GrassmannFunction(p,q,c); }
    public static GrassmannFunction of(int q,RationalFunction f) { GrassmannFunction g=zero(f.variables(),q); g.c[0]=f; return g; }
    public static GrassmannFunction even(int p,int q,int i) { return of(q,RationalFunction.variable(p,i)); }
    public static GrassmannFunction odd(int p,int q,int i) { GrassmannFunction g=zero(p,q); g.c[1<<i]=RationalFunction.constant(p,Rational.ONE); return g; }
    public static GrassmannFunction monomial(int q,int mask,RationalFunction f) { GrassmannFunction g=zero(f.variables(),q); g.c[mask]=f; return g; }
    public int evenCount() { return p; }
    public int oddCount() { return q; }
    public RationalFunction component(int mask) { return c[mask]; }
    public GrassmannFunction add(GrassmannFunction o) { same(o); RationalFunction[] r=new RationalFunction[c.length]; for(int i=0;i<c.length;i++) r[i]=c[i].add(o.c[i]); return new GrassmannFunction(p,q,r); }
    public GrassmannFunction scale(RationalFunction f) { RationalFunction[] r=new RationalFunction[c.length]; for(int i=0;i<c.length;i++) r[i]=c[i].multiply(f); return new GrassmannFunction(p,q,r); }
    public GrassmannFunction scale(Rational f) { return scale(RationalFunction.constant(p,f)); }
    public GrassmannFunction negate() { return scale(Rational.of(-1)); }
    public GrassmannFunction subtract(GrassmannFunction o) { return add(o.negate()); }
    public GrassmannFunction multiply(GrassmannFunction o) { same(o); RationalFunction[] r=new RationalFunction[c.length]; Arrays.fill(r,RationalFunction.constant(p,Rational.ZERO));
        for(int a=0;a<c.length;a++) { if(c[a].isZero()) continue; for(int b=0;b<c.length;b++) { if((a&b)!=0||o.c[b].isZero()) continue; RationalFunction x=c[a].multiply(o.c[b]); r[a|b]=r[a|b].add(CliffordFunction.sign(a,b)>0?x:x.negate()); } } return new GrassmannFunction(p,q,r); }
    public boolean isZero() { for(RationalFunction f:c) if(!f.isZero()) return false; return true; }
    /** 0 even, 1 odd, -1 inhomogeneous. */
    public int parity() { int par=-2; for(int a=0;a<c.length;a++) if(!c[a].isZero()) { int x=Integer.bitCount(a)&1; if(par==-2) par=x; else if(par!=x) return -1; } return par==-2?0:par; }
    public RationalFunction body() { return c[0]; }
    /** Nilpotent (soul) part f - body. */
    public GrassmannFunction soul() { GrassmannFunction g=new GrassmannFunction(p,q,c.clone()); g.c[0]=RationalFunction.constant(p,Rational.ZERO); return g; }
    public GrassmannFunction partialEven(int i) { RationalFunction[] r=new RationalFunction[c.length]; for(int a=0;a<c.length;a++) r[a]=c[a].partial(i); return new GrassmannFunction(p,q,r); }
    /** Left derivative d/dtheta_i. */
    public GrassmannFunction partialOdd(int i) { GrassmannFunction g=zero(p,q); for(int a=0;a<c.length;a++) { if(((a>>i)&1)==0||c[a].isZero()) continue; int s=Integer.bitCount(a&((1<<i)-1))%2==0?1:-1; g.c[a^(1<<i)]=g.c[a^(1<<i)].add(s>0?c[a]:c[a].negate()); } return g; }
    /** Berezin integral int d theta_q .. d theta_1 f = coefficient of theta_1..theta_q. */
    public RationalFunction berezin() { return c[c.length-1]; }
    /** Inverse of an element with invertible body: b^{-1} sum_k (-n/b)^k. */
    public GrassmannFunction inverse() { if(c[0].isZero()) throw MathFailure.undefined("Body is not invertible"); RationalFunction bi=c[0].inverse(); GrassmannFunction n=soul().scale(bi); GrassmannFunction s=of(q,RationalFunction.constant(p,Rational.ONE)),t=s; for(int k=1;k<=q;k++) { t=t.multiply(n).negate(); s=s.add(t); } return s.scale(bi); }
    /**
     * Composition f(y(x,theta), eta(x,theta)) for a coordinate change with even images y_i and odd images eta_j:
     * the body of f is Taylor-expanded around the body of y (finite because the souls are nilpotent), and odd
     * monomials eta^A are multiplied out.
     */
    public GrassmannFunction compose(List<GrassmannFunction> evenImages,List<GrassmannFunction> oddImages) {
        if(evenImages.size()!=p||oddImages.size()!=q) throw MathFailure.invalid("Need "+p+" even and "+q+" odd images"); int P=evenImages.get(0).p,Q=evenImages.get(0).q;
        List<RationalFunction> bodies=new ArrayList<>(); for(GrassmannFunction y:evenImages) bodies.add(y.c[0]);
        GrassmannFunction out=zero(P,Q);
        for(int a=0;a<c.length;a++) { if(c[a].isZero()) continue; GrassmannFunction mono=of(Q,RationalFunction.constant(P,Rational.ONE)); for(int i=0;i<q;i++) if(((a>>i)&1)==1) mono=mono.multiply(oddImages.get(i)); out=out.add(taylor(c[a],evenImages,bodies,P,Q).multiply(mono)); }
        return out; }
    static GrassmannFunction taylor(RationalFunction f,List<GrassmannFunction> ys,List<RationalFunction> bodies,int P,int Q) {
        // sum over multi-indices alpha with |alpha| <= Q of d^alpha f(body) * prod soul_i^alpha_i / alpha!
        List<GrassmannFunction> souls=new ArrayList<>(); for(GrassmannFunction y:ys) souls.add(y.soul()); GrassmannFunction out=zero(P,Q);
        List<int[]> alphas=new ArrayList<>(); multi(ys.size(),Q,new int[ys.size()],0,alphas);
        for(int[] al:alphas) { RationalFunction d=f; Rational fact=Rational.ONE; for(int i=0;i<al.length;i++) for(int k=0;k<al[i];k++) { d=d.partial(i); fact=fact.multiply(Rational.of(k+1)); } if(d.isZero()) continue; GrassmannFunction m=of(Q,d.substitute(bodies).scale(Rational.ONE.divide(fact))); for(int i=0;i<al.length;i++) for(int k=0;k<al[i];k++) m=m.multiply(souls.get(i)); out=out.add(m); }
        return out; }
    static void multi(int n,int max,int[] cur,int i,List<int[]> out) { if(i==n) { out.add(cur.clone()); return; } int used=0; for(int v:cur) used+=v; for(int v=0;v+used<=max;v++) { cur[i]=v; multi(n,max,cur,i+1,out); } cur[i]=0; }
    void same(GrassmannFunction o) { if(o.p!=p||o.q!=q) throw MathFailure.undefined("Superdomain mismatch"); }
    @Override public boolean equals(Object o) { if(!(o instanceof GrassmannFunction)) return false; GrassmannFunction g=(GrassmannFunction)o; if(g.p!=p||g.q!=q) return false; for(int i=0;i<c.length;i++) if(!c[i].sameAs(g.c[i])) return false; return true; }
    @Override public int hashCode() { return Objects.hash(p,q); }
    @Override public String toString() { StringBuilder s=new StringBuilder("G["); for(int a=0;a<c.length;a++) if(!c[a].isZero()) s.append(" th").append(Integer.toBinaryString(a)).append(":").append(c[a]); return s.append("]").toString(); }
}
