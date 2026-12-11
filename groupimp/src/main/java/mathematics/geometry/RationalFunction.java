package mathematics.geometry;

import mathematics.calculus.MultivariatePolynomial;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * Exact element of Q(x_1..x_n), stored as num / prod_i h_i^{k_i} with a finite list of non-constant denominator bases.
 * Arithmetic keeps denominators factored (lcm of base powers), cancels a base whenever it divides the numerator
 * exactly (multivariate division, lex order) and never approximates.  Equality is decided exactly by cross
 * multiplication.  Used as the coefficient field of chart functions, metrics, frames, connections and super functions.
 */
public final class RationalFunction implements Serializable {
    private static final long serialVersionUID=1L;
    private final int n; private final MultivariatePolynomial num; private final List<MultivariatePolynomial> bases; private final int[] exps;
    private RationalFunction(int n,MultivariatePolynomial num,List<MultivariatePolynomial> bases,int[] exps) { this.n=n; this.num=num; this.bases=bases; this.exps=exps; }
    public static RationalFunction of(MultivariatePolynomial p) { return new RationalFunction(p.variableCount(),p,Collections.<MultivariatePolynomial>emptyList(),new int[0]); }
    public static RationalFunction constant(int n,Rational q) { return of(MultivariatePolynomial.constant(n,q)); }
    public static RationalFunction constant(int n,long q) { return constant(n,Rational.of(q)); }
    public static RationalFunction variable(int n,int i) { return of(MultivariatePolynomial.variable(n,i)); }
    /** num/den with den != 0. */
    public static RationalFunction quotient(MultivariatePolynomial num,MultivariatePolynomial den) { return of(num).multiply(of(den).inverse()); }
    public int variables() { return n; }
    public MultivariatePolynomial numerator() { return num; }
    public MultivariatePolynomial denominator() { MultivariatePolynomial d=MultivariatePolynomial.constant(n,Rational.ONE); for(int i=0;i<bases.size();i++) d=d.multiply(bases.get(i).pow(BigInteger.valueOf(exps[i]))); return d; }
    public List<MultivariatePolynomial> denominatorBases() { return Collections.unmodifiableList(bases); }
    public boolean isZero() { return num.isZero(); }
    public boolean isPolynomial() { return bases.isEmpty(); }
    public boolean isConstant() { return bases.isEmpty()&&num.degree()<=0; }
    public Rational constantValue() { if(!isConstant()) throw MathFailure.undefined("Not a constant function"); return num.constantPart(); }
    // ---------- exact division ----------
    static final Comparator<List<Integer>> LEX=(a,b)->{ for(int i=0;i<a.size();i++){ int c=Integer.compare(a.get(i),b.get(i)); if(c!=0) return c; } return 0; };
    /** Exact quotient a/b when b divides a in Q[x], else null (single-divisor division algorithm, lex order). */
    public static MultivariatePolynomial divideExact(MultivariatePolynomial a,MultivariatePolynomial b) {
        if(b.isZero()) throw MathFailure.undefined("Division by zero polynomial");
        int nv=a.variableCount(); TreeMap<List<Integer>,Rational> r=new TreeMap<>(LEX); r.putAll(a.coefficients()); TreeMap<List<Integer>,Rational> bt=new TreeMap<>(LEX); bt.putAll(b.coefficients());
        List<Integer> lb=bt.lastKey(); Rational lc=bt.get(lb); Map<List<Integer>,Rational> q=new HashMap<>(); int guard=0;
        while(!r.isEmpty()) { if(++guard>200000) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Exact division budget exceeded");
            List<Integer> lt=r.lastKey(); List<Integer> e=new ArrayList<>(); for(int i=0;i<nv;i++){ int d=lt.get(i)-lb.get(i); if(d<0) return null; e.add(d); }
            Rational c=r.get(lt).divide(lc); q.merge(e,c,Rational::add);
            for(Map.Entry<List<Integer>,Rational> t:bt.entrySet()) { List<Integer> w=new ArrayList<>(); for(int i=0;i<nv;i++) w.add(t.getKey().get(i)+e.get(i)); Rational v=r.getOrDefault(w,Rational.ZERO).subtract(c.multiply(t.getValue())); if(v.signum()==0) r.remove(w); else r.put(w,v); } }
        return new MultivariatePolynomial(nv,q);
    }
    private static RationalFunction normalize(int n,MultivariatePolynomial num,List<MultivariatePolynomial> b,int[] e) {
        if(num.isZero()) return of(MultivariatePolynomial.constant(n,Rational.ZERO));
        List<MultivariatePolynomial> nb=new ArrayList<>(); List<Integer> ne=new ArrayList<>();
        for(int i=0;i<b.size();i++) { int k=e[i]; MultivariatePolynomial h=b.get(i);
            if(h.degree()<=0) { num=num.scale(Rational.ONE.divide(h.constantPart().pow(k))); continue; }
            while(k>0) { MultivariatePolynomial q=divideExact(num,h); if(q==null) break; num=q; k--; }
            if(k>0) { int at=nb.indexOf(h); if(at>=0) ne.set(at,ne.get(at)+k); else { nb.add(h); ne.add(k); } } }
        int[] ee=new int[ne.size()]; for(int i=0;i<ee.length;i++) ee[i]=ne.get(i);
        return new RationalFunction(n,num,Collections.unmodifiableList(nb),ee);
    }
    private void same(RationalFunction o) { if(o.n!=n) throw MathFailure.undefined("Rational functions in different numbers of variables"); }
    private static MultivariatePolynomial pow(MultivariatePolynomial h,int k) { return h.pow(BigInteger.valueOf(k)); }
    public RationalFunction add(RationalFunction o) {
        same(o); if(o.isZero()) return this; if(isZero()) return o;
        List<MultivariatePolynomial> b=new ArrayList<>(bases); List<Integer> e=new ArrayList<>(); for(int x:exps) e.add(x);
        for(int i=0;i<o.bases.size();i++) { int at=b.indexOf(o.bases.get(i)); if(at<0) { b.add(o.bases.get(i)); e.add(o.exps[i]); } else e.set(at,Math.max(e.get(at),o.exps[i])); }
        MultivariatePolynomial a=num,c=o.num;
        for(int j=0;j<b.size();j++) { int mine=expOf(b.get(j)),theirs=o.expOf(b.get(j)); if(e.get(j)>mine) a=a.multiply(pow(b.get(j),e.get(j)-mine)); if(e.get(j)>theirs) c=c.multiply(pow(b.get(j),e.get(j)-theirs)); }
        int[] ee=new int[e.size()]; for(int i=0;i<ee.length;i++) ee[i]=e.get(i); return normalize(n,a.add(c),b,ee);
    }
    int expOf(MultivariatePolynomial h) { int at=bases.indexOf(h); return at<0?0:exps[at]; }
    public RationalFunction negate() { return new RationalFunction(n,num.negate(),bases,exps); }
    public RationalFunction subtract(RationalFunction o) { return add(o.negate()); }
    public RationalFunction scale(Rational q) { return q.signum()==0?constant(n,Rational.ZERO):new RationalFunction(n,num.scale(q),bases,exps); }
    public RationalFunction multiply(RationalFunction o) {
        same(o); if(isZero()||o.isZero()) return constant(n,Rational.ZERO);
        List<MultivariatePolynomial> b=new ArrayList<>(bases); List<Integer> e=new ArrayList<>(); for(int x:exps) e.add(x);
        for(int i=0;i<o.bases.size();i++) { int at=b.indexOf(o.bases.get(i)); if(at<0) { b.add(o.bases.get(i)); e.add(o.exps[i]); } else e.set(at,e.get(at)+o.exps[i]); }
        int[] ee=new int[e.size()]; for(int i=0;i<ee.length;i++) ee[i]=e.get(i); return normalize(n,num.multiply(o.num),b,ee);
    }
    public RationalFunction pow(int k) { if(k<0) return inverse().pow(-k); RationalFunction r=constant(n,Rational.ONE); for(int i=0;i<k;i++) r=r.multiply(this); return r; }
    public RationalFunction inverse() {
        if(isZero()) throw MathFailure.undefined("Zero rational function has no inverse");
        MultivariatePolynomial d=MultivariatePolynomial.constant(n,Rational.ONE); for(int i=0;i<bases.size();i++) d=d.multiply(pow(bases.get(i),exps[i]));
        if(num.degree()==0) return normalize(n,d.scale(Rational.ONE.divide(num.constantPart())),Collections.<MultivariatePolynomial>emptyList(),new int[0]);
        Rational lead=num.coefficients().get(num.coefficients().lastKey()); MultivariatePolynomial h=num.scale(Rational.ONE.divide(lead));
        return normalize(n,d.scale(Rational.ONE.divide(lead)),Collections.singletonList(h),new int[]{1});
    }
    public RationalFunction divide(RationalFunction o) { return multiply(o.inverse()); }
    /** d/dx_i by the quotient rule on the factored denominator. */
    public RationalFunction partial(int i) {
        MultivariatePolynomial d=num.partial(i); if(bases.isEmpty()) return of(d);
        // f = num * prod h^{-k}; f' = (num' prod h - num sum_j k_j h_j' prod_{l!=j} h_l) / prod h^{k+1}
        MultivariatePolynomial all=MultivariatePolynomial.constant(n,Rational.ONE); for(MultivariatePolynomial h:bases) all=all.multiply(h);
        MultivariatePolynomial top=d.multiply(all);
        for(int j=0;j<bases.size();j++) { MultivariatePolynomial hp=bases.get(j).partial(i); if(hp.isZero()) continue; MultivariatePolynomial others=MultivariatePolynomial.constant(n,Rational.ONE); for(int l=0;l<bases.size();l++) if(l!=j) others=others.multiply(bases.get(l)); top=top.subtract(num.multiply(hp).multiply(others).scale(Rational.of(exps[j]))); }
        int[] e=new int[exps.length]; for(int j=0;j<e.length;j++) e[j]=exps[j]+1; return normalize(n,top,bases,e);
    }
    public boolean sameAs(RationalFunction o) { same(o); return subtract(o).isZero(); }
    public Rational evaluate(RationalVector p) {
        Rational v=num.evaluate(p); for(int i=0;i<bases.size();i++) { Rational h=bases.get(i).evaluate(p); if(h.signum()==0) throw MathFailure.undefined("Point outside the domain (denominator vanishes)"); v=v.divide(h.pow(exps[i])); } return v;
    }
    /** True when the point is in the domain of definition. */
    public boolean definedAt(RationalVector p) { for(MultivariatePolynomial h:bases) if(h.evaluate(p).signum()==0) return false; return true; }
    /** Composition f(r_1,..,r_n) with r_j rational functions in m variables. */
    public RationalFunction substitute(List<RationalFunction> r) {
        if(r.size()!=n) throw MathFailure.undefined("Substitution needs one function per variable");
        int m=r.get(0).n; RationalFunction top=evalPoly(num,r,m); RationalFunction den=constant(m,Rational.ONE); for(int i=0;i<bases.size();i++) den=den.multiply(evalPoly(bases.get(i),r,m).pow(exps[i])); return top.divide(den);
    }
    static RationalFunction evalPoly(MultivariatePolynomial p,List<RationalFunction> r,int m) {
        Map<Long,RationalFunction> cache=new HashMap<>(); RationalFunction s=constant(m,Rational.ZERO);
        for(Map.Entry<List<Integer>,Rational> t:p.coefficients().entrySet()) { RationalFunction term=constant(m,t.getValue()); for(int j=0;j<t.getKey().size();j++) { int e=t.getKey().get(j); if(e==0) continue; long key=((long)j<<32)|e; RationalFunction pw=cache.get(key); if(pw==null) { pw=r.get(j).pow(e); cache.put(key,pw); } term=term.multiply(pw); } s=s.add(term); }
        return s;
    }
    @Override public boolean equals(Object o) { return o instanceof RationalFunction&&((RationalFunction)o).n==n&&sameAs((RationalFunction)o); }
    @Override public int hashCode() { return n; }
    @Override public String toString() { return bases.isEmpty()?num.coefficients().toString():"("+num.coefficients()+")/"+denominator().coefficients(); }
}
