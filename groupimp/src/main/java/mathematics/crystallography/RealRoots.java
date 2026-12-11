package mathematics.crystallography;

import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.numbers.Rational;
import java.io.Serializable;
import java.util.*;

/**
 * Certified real-root description of a nonzero rational polynomial: exact multiplicities via Yun's squarefree factorisation,
 * exact rational roots, and Sturm-sequence isolation of the remaining real roots into disjoint rational intervals (lower, upper]
 * of width at most the requested tolerance. Interval endpoints are exact rationals, so sign and degeneracy statements are proofs,
 * not floating-point observations.
 */
public final class RealRoots implements Serializable {
    private static final long serialVersionUID=1L;
    public static final class Root implements Serializable, Comparable<Root> {
        private static final long serialVersionUID=1L;
        private final Rational lower,upper; private final boolean exact; private final int multiplicity; private final Polynomial minimal;
        Root(Rational lower,Rational upper,boolean exact,int multiplicity,Polynomial minimal) { this.lower=lower; this.upper=upper; this.exact=exact; this.multiplicity=multiplicity; this.minimal=minimal; }
        public Rational lower() { return lower; }
        public Rational upper() { return upper; }
        public boolean isExactRational() { return exact; }
        public Rational value() { if(!exact) throw MathFailure.undefined("root is irrational; use its isolating interval"); return lower; }
        public int multiplicity() { return multiplicity; }
        /** Squarefree rational polynomial having this root (exactly one root in the interval). */
        public Polynomial definingPolynomial() { return minimal; }
        /** Certified sign: -1, 0 or +1. */
        public int sign() { if(exact) return lower.signum(); if(lower.signum()>=0) return 1; if(upper.signum()<=0) return -1; throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"interval straddles zero"); }
        @Override public int compareTo(Root o) { return lower.compareTo(o.lower); }
        @Override public String toString() { return (exact?lower.toString():"("+lower+", "+upper+"]")+(multiplicity>1?"^"+multiplicity:""); }
    }
    private final Polynomial polynomial; private final List<Root> roots; private final Rational tolerance;
    public RealRoots(Polynomial p,Rational tolerance) {
        if(p==null || p.equals(Polynomial.ZERO)) throw MathFailure.undefined("the zero polynomial has no isolated roots");
        if(tolerance==null || tolerance.signum()<=0) throw MathFailure.invalid("tolerance must be positive");
        this.polynomial=p; this.tolerance=tolerance; List<Root> r=new ArrayList<>();
        List<Polynomial> sf=yun(p.monic());
        for(int m=0;m<sf.size();m++) { Polynomial f=sf.get(m); if(f.degree()<1) continue;
            for(Rational q:f.rationalRoots()) { r.add(new Root(q,q,true,m+1,new Polynomial(q.negate(),Rational.ONE))); f=f.divideExact(new Polynomial(q.negate(),Rational.ONE)); }
            if(f.degree()>=1) for(Rational[] iv:isolate(f,tolerance)) r.add(new Root(iv[0],iv[1],false,m+1,f)); }
        Collections.sort(r); this.roots=Collections.unmodifiableList(r);
    }
    /** Yun: p = prod_i a_i^i with a_i squarefree and pairwise coprime; returns [a_1, a_2, ...]. */
    static List<Polynomial> yun(Polynomial p) {
        List<Polynomial> out=new ArrayList<>(); if(p.degree()==0) return out;
        Polynomial d=p.derivative(),a=p.gcd(d).monic(),b=p.divideExact(a),c=d.divideExact(a),e=c.subtract(b.derivative());
        while(b.degree()>0) { Polynomial g=b.gcd(e).monic(); out.add(g); b=b.divideExact(g); c=e.divideExact(g); e=c.subtract(b.derivative()); }
        return out;
    }
    static List<Rational[]> isolate(Polynomial f,Rational tol) {
        List<Polynomial> s=new ArrayList<>(); s.add(f); s.add(f.derivative());
        while(s.get(s.size()-1).degree()>0) { Polynomial r=s.get(s.size()-2).remainder(s.get(s.size()-1)).negate(); if(r.equals(Polynomial.ZERO)) break; s.add(r); }
        Rational lead=f.coefficient(f.degree()).signum()<0?f.coefficient(f.degree()).negate():f.coefficient(f.degree()),bound=Rational.ONE;
        for(int i=0;i<f.degree();i++) { Rational c=f.coefficient(i).divide(lead); bound=bound.add(c.signum()<0?c.negate():c); }
        List<Rational[]> out=new ArrayList<>(); Deque<Rational[]> work=new ArrayDeque<>(); work.add(new Rational[]{bound.negate(),bound}); int guard=0;
        while(!work.isEmpty()) { if(++guard>200000) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"root isolation iteration cap");
            Rational[] iv=work.poll(); int n=changes(s,iv[0])-changes(s,iv[1]); if(n==0) continue;
            if(n==1 && iv[1].subtract(iv[0]).compareTo(tol)<=0 && !(iv[0].signum()<0 && iv[1].signum()>0)) { out.add(iv); continue; }
            Rational mid=iv[0].add(iv[1]).divide(Rational.of(2)); if(f.evaluate(mid).signum()==0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"unexpected rational root");
            work.add(new Rational[]{iv[0],mid}); work.add(new Rational[]{mid,iv[1]}); }
        out.sort((a,b)->a[0].compareTo(b[0])); return out;
    }
    private static int changes(List<Polynomial> s,Rational x) { int c=0,last=0; for(Polynomial p:s) { int v=p.evaluate(x).signum(); if(v==0) continue; if(last!=0 && v!=last) c++; last=v; } return c; }
    public Polynomial polynomial() { return polynomial; }
    public List<Root> roots() { return roots; }
    public Rational tolerance() { return tolerance; }
    /** Number of real roots counted with multiplicity. */
    public int realRootCount() { int n=0; for(Root r:roots) n+=r.multiplicity; return n; }
    public int countWithSign(int sign) { int n=0; for(Root r:roots) if(r.sign()==sign) n+=r.multiplicity; return n; }
    /** Rows [lower, upper, multiplicity, exact?1:0]. */
    public mathematics.linear.RationalMatrix table() { if(roots.isEmpty()) throw MathFailure.undefined("polynomial has no real roots"); Rational[][] t=new Rational[roots.size()][]; for(int i=0;i<t.length;i++) { Root r=roots.get(i); t[i]=new Rational[]{r.lower,r.upper,Rational.of(r.multiplicity),r.exact?Rational.ONE:Rational.ZERO}; } return Cx.mat(t); }
    @Override public boolean equals(Object o) { return o instanceof RealRoots && polynomial.equals(((RealRoots)o).polynomial) && tolerance.equals(((RealRoots)o).tolerance); }
    @Override public int hashCode() { return polynomial.hashCode()*31+tolerance.hashCode(); }
    @Override public String toString() { return "RealRoots"+roots; }
}
