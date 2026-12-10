package mathematics.numbers;

import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import java.util.*;

/**
 * Exact factorization of rational polynomials over Q (Berlekamp-Zassenhaus style): square-free decomposition,
 * reduction to a monic integer polynomial, Cantor-Zassenhaus factorization modulo a good prime (deterministic seed),
 * multifactor Hensel lifting beyond twice the Mignotte-type bound 2^n * sum|a_i|, and exhaustive recombination with
 * exact trial division.  Every returned factor is verified by exact division and the product is re-checked, so a
 * result is a proof; the only failure mode is an explicit resource refusal (degree > 40 or more than 2^20 subsets).
 */
public final class PolynomialFactorization {
    private PolynomialFactorization() {}
    public static final int MAX_DEGREE=40; static final long MAX_SUBSETS=1L<<20;

    /** Monic irreducible factors over Q with repetition (multiplicity = number of occurrences). */
    public static List<Polynomial> factor(Polynomial p) {
        if(p.degree()<0) throw MathFailure.undefined("The zero polynomial has no factorization");
        Polynomial f=p.monic(); List<Polynomial> out=new ArrayList<>(); if(f.degree()<=0) return out;
        if(f.degree()>MAX_DEGREE) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Factorization is limited to degree "+MAX_DEGREE);
        Polynomial sq=f.divideExact(f.gcd(f.derivative()).monic()).monic();
        List<Polynomial> irr=squarefreeFactor(sq);
        Polynomial rest=f;
        for(Polynomial g:irr) { while(rest.degree()>0&&rest.remainder(g).degree()<0) { out.add(g); rest=rest.divideExact(g).monic(); } }
        if(rest.degree()!=0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Internal factorization check failed");
        Polynomial prod=Polynomial.ONE; for(Polynomial g:out) prod=prod.multiply(g); if(!prod.equals(f)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Factor product check failed");
        out.sort(Comparator.comparingInt(Polynomial::degree).thenComparing(Polynomial::toString)); return out;
    }
    public static boolean irreducible(Polynomial p) { return p.degree()>=1&&factor(p).size()==1; }

    /** Factor a monic square-free rational polynomial. */
    static List<Polynomial> squarefreeFactor(Polynomial f) {
        int n=f.degree(); List<Polynomial> out=new ArrayList<>(); if(n<=1) { out.add(f); return out; }
        // integer monic transform: f(x)=sum a_i x^i, D=lcm(denominators); F(x)=D^n f(x/D) is monic with integer coefficients
        BigInteger D=BigInteger.ONE; for(int i=0;i<=n;i++) D=lcm(D,f.coefficient(i).denominator());
        BigInteger[] F=new BigInteger[n+1]; BigInteger pw=BigInteger.ONE; // coefficient i: a_i D^{n-i}
        for(int i=n;i>=0;i--) { Rational c=f.coefficient(i).multiply(Rational.of(pw)); if(!c.denominator().equals(BigInteger.ONE)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Integral transform failed"); F[i]=c.numerator(); pw=pw.multiply(D); }
        for(BigInteger[] g:factorMonicInteger(F)) { // back: G(Dx) primitive, monic over Q
            Rational[] c=new Rational[g.length]; BigInteger q=BigInteger.ONE; for(int i=0;i<g.length;i++) { c[i]=Rational.of(g[i].multiply(q)); q=q.multiply(D); }
            out.add(new Polynomial(c).monic()); }
        return out;
    }
    static BigInteger lcm(BigInteger a,BigInteger b) { return a.divide(a.gcd(b)).multiply(b); }

    /** Factor a monic square-free integer polynomial (coefficients low to high). */
    static List<BigInteger[]> factorMonicInteger(BigInteger[] f) {
        int n=f.length-1; List<BigInteger[]> out=new ArrayList<>(); if(n<=1) { out.add(f); return out; }
        long p=goodPrime(f); List<long[]> modFactors=factorModP(reduce(f,p),p);
        if(modFactors.size()==1) { out.add(f); return out; }
        BigInteger bound=BigInteger.ONE.shiftLeft(n).multiply(sumAbs(f)).shiftLeft(1);
        BigInteger P=BigInteger.valueOf(p),M=P; int k=1; while(M.compareTo(bound)<=0) { M=M.multiply(P); k++; }
        List<BigInteger[]> lifted=liftAll(f,modFactors,p,k);
        // recombination
        List<BigInteger[]> remaining=new ArrayList<>(lifted); BigInteger[] g=f; int size=1;
        while(2*size<=remaining.size()) {
            boolean found=false; int r=remaining.size(); if(binomial(r,size)>MAX_SUBSETS) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Recombination exceeds 2^20 subsets");
            int[] idx=new int[size]; for(int i=0;i<size;i++) idx[i]=i;
            while(true) {
                BigInteger[] cand=new BigInteger[]{BigInteger.ONE}; for(int i:idx) cand=mulMod(cand,remaining.get(i),M); cand=symmetric(cand,M);
                BigInteger[] q=divideExactInteger(g,cand);
                if(q!=null) { out.add(cand); g=q; List<BigInteger[]> nr=new ArrayList<>(); Set<Integer> used=new HashSet<>(); for(int i:idx) used.add(i); for(int i=0;i<r;i++) if(!used.contains(i)) nr.add(remaining.get(i)); remaining=nr; found=true; break; }
                if(!nextCombination(idx,r)) break;
            }
            if(!found) size++;
        }
        out.add(g); return out;
    }
    static long binomial(int n,int k) { long r=1; for(int i=1;i<=k;i++) { r=r*(n-k+i)/i; if(r>MAX_SUBSETS) return r; } return r; }
    static boolean nextCombination(int[] idx,int n) { int k=idx.length; int i=k-1; while(i>=0&&idx[i]==n-k+i) i--; if(i<0) return false; idx[i]++; for(int j=i+1;j<k;j++) idx[j]=idx[j-1]+1; return true; }
    static BigInteger sumAbs(BigInteger[] f) { BigInteger s=BigInteger.ZERO; for(BigInteger c:f) s=s.add(c.abs()); return s; }
    static BigInteger[] symmetric(BigInteger[] a,BigInteger M) { BigInteger half=M.shiftRight(1); BigInteger[] o=new BigInteger[a.length]; for(int i=0;i<a.length;i++) { BigInteger c=a[i].mod(M); o[i]=c.compareTo(half)>0?c.subtract(M):c; } return o; }
    /** Exact quotient of monic integer polynomials, or null if not divisible. */
    static BigInteger[] divideExactInteger(BigInteger[] a,BigInteger[] b) {
        int da=a.length-1,db=b.length-1; if(db>da) return null; BigInteger[] r=a.clone(); BigInteger[] q=new BigInteger[da-db+1];
        for(int i=da-db;i>=0;i--) { BigInteger c=r[i+db]; q[i]=c; if(c.signum()!=0) for(int j=0;j<=db;j++) r[i+j]=r[i+j].subtract(c.multiply(b[j])); }
        for(int i=0;i<db;i++) if(r[i].signum()!=0) return null; return q;
    }
    static long goodPrime(BigInteger[] f) {
        for(long p=3;p<100000;p+=2) { if(!BigInteger.valueOf(p).isProbablePrime(40)) continue; long[] fp=reduce(f,p); if(degree(fp)!=f.length-1) continue;
            long[] g=gcd(fp,derivative(fp,p),p); if(degree(g)==0) return p; }
        throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"No good prime below 100000");
    }
    // ---- polynomials mod p as long[] low->high ----
    static long[] reduce(BigInteger[] f,long p) { long[] a=new long[f.length]; BigInteger P=BigInteger.valueOf(p); for(int i=0;i<f.length;i++) a[i]=f[i].mod(P).longValue(); return trim(a); }
    static long[] trim(long[] a) { int d=a.length-1; while(d>0&&a[d]==0) d--; return Arrays.copyOf(a,Math.max(d+1,1)); }
    static int degree(long[] a) { a=trim(a); return a.length==1&&a[0]==0?-1:a.length-1; }
    static long inv(long a,long p) { return BigInteger.valueOf(a).modInverse(BigInteger.valueOf(p)).longValue(); }
    static long[] derivative(long[] a,long p) { if(a.length<=1) return new long[]{0}; long[] o=new long[a.length-1]; for(int i=1;i<a.length;i++) o[i-1]=(a[i]*(i%p))%p; return trim(o); }
    static long[] sub(long[] a,long[] b,long p) { long[] o=new long[Math.max(a.length,b.length)]; for(int i=0;i<o.length;i++) { long x=i<a.length?a[i]:0,y=i<b.length?b[i]:0; o[i]=((x-y)%p+p)%p; } return trim(o); }
    static long[] mul(long[] a,long[] b,long p) { long[] o=new long[a.length+b.length-1]; for(int i=0;i<a.length;i++) if(a[i]!=0) for(int j=0;j<b.length;j++) o[i+j]=(o[i+j]+a[i]*b[j])%p; return trim(o); }
    static long[][] divmod(long[] a,long[] b,long p) { a=trim(a); b=trim(b); int db=degree(b); if(db<0) throw MathFailure.undefined("Division by zero polynomial"); long li=inv(b[db],p); long[] r=a.clone(); int da=degree(r); long[] q=new long[Math.max(da-db+1,1)];
        for(int i=da-db;i>=0;i--) { long c=(r[i+db]*li)%p; q[i]=c; if(c!=0) for(int j=0;j<=db;j++) r[i+j]=((r[i+j]-c*b[j])%p+p)%p; }
        return new long[][]{trim(q),trim(r)}; }
    static long[] mod(long[] a,long[] b,long p) { return divmod(a,b,p)[1]; }
    static long[] monic(long[] a,long p) { a=trim(a); long l=inv(a[a.length-1],p); long[] o=new long[a.length]; for(int i=0;i<a.length;i++) o[i]=(a[i]*l)%p; return o; }
    static long[] gcd(long[] a,long[] b,long p) { a=trim(a); b=trim(b); while(degree(b)>=0) { long[] r=mod(a,b,p); a=b; b=r; } return degree(a)<0?a:monic(a,p); }
    static long[] powMod(long[] base,BigInteger e,long[] m,long p) { long[] r={1}; long[] b=mod(base,m,p); for(int i=e.bitLength()-1;i>=0;i--) { r=mod(mul(r,r,p),m,p); if(e.testBit(i)) r=mod(mul(r,b,p),m,p); } return r; }
    /** Monic irreducible factors of a square-free polynomial mod p (distinct-degree then Cantor-Zassenhaus). */
    static List<long[]> factorModP(long[] f,long p) {
        f=monic(f,p); List<long[]> out=new ArrayList<>(); long[] x={0,1}; long[] h=x; long[] rest=f; int i=0; Random rnd=new Random(1234567L+p);
        while(degree(rest)>=2*(i+1)) { i++; h=powMod(h,BigInteger.valueOf(p),rest,p); long[] g=gcd(sub(h,x,p),rest,p);
            if(degree(g)>0) { out.addAll(equalDegree(g,i,p,rnd)); rest=divmod(rest,g,p)[0]; h=mod(h,rest,p); } }
        if(degree(rest)>0) out.add(monic(rest,p)); return out;
    }
    static List<long[]> equalDegree(long[] f,int d,long p,Random rnd) {
        List<long[]> out=new ArrayList<>(); int n=degree(f); if(n==d) { out.add(monic(f,p)); return out; }
        BigInteger e=BigInteger.valueOf(p).pow(d).subtract(BigInteger.ONE).shiftRight(1);
        for(int tries=0;tries<10000;tries++) { long[] a=new long[n]; for(int j=0;j<n;j++) a[j]=Math.floorMod(rnd.nextLong(),p); a=trim(a); if(degree(a)<1) continue;
            long[] g=gcd(a,f,p); if(degree(g)>0&&degree(g)<n) { out.addAll(equalDegree(g,d,p,rnd)); out.addAll(equalDegree(divmod(f,g,p)[0],d,p,rnd)); return out; }
            long[] b=sub(powMod(a,e,f,p),new long[]{1},p); g=gcd(b,f,p); if(degree(g)>0&&degree(g)<n) { out.addAll(equalDegree(g,d,p,rnd)); out.addAll(equalDegree(divmod(f,g,p)[0],d,p,rnd)); return out; } }
        throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Equal-degree splitting did not terminate");
    }
    /** Extended gcd mod p: returns {s,t} with s a + t b = 1 for coprime a,b. */
    static long[][] xgcd(long[] a,long[] b,long p) {
        long[] r0=trim(a),r1=trim(b),s0={1},s1={0},t0={0},t1={1};
        while(degree(r1)>=0) { long[][] qr=divmod(r0,r1,p); long[] q=qr[0]; long[] r2=qr[1]; long[] s2=sub(s0,mul(q,s1,p),p),t2=sub(t0,mul(q,t1,p),p); r0=r1; r1=r2; s0=s1; s1=s2; t0=t1; t1=t2; }
        long l=inv(r0[degree(r0)],p); if(degree(r0)!=0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Factors not coprime mod p");
        return new long[][]{scaleL(s0,l,p),scaleL(t0,l,p)};
    }
    static long[] scaleL(long[] a,long c,long p) { long[] o=new long[a.length]; for(int i=0;i<a.length;i++) o[i]=(a[i]*c)%p; return trim(o); }
    // ---- integer polynomials mod M ----
    static BigInteger[] big(long[] a) { BigInteger[] o=new BigInteger[a.length]; for(int i=0;i<a.length;i++) o[i]=BigInteger.valueOf(a[i]); return o; }
    static BigInteger[] mulMod(BigInteger[] a,BigInteger[] b,BigInteger M) { BigInteger[] o=new BigInteger[a.length+b.length-1]; Arrays.fill(o,BigInteger.ZERO); for(int i=0;i<a.length;i++) for(int j=0;j<b.length;j++) o[i+j]=o[i+j].add(a[i].multiply(b[j])); for(int i=0;i<o.length;i++) o[i]=o[i].mod(M); return o; }
    static BigInteger[] mulZ(BigInteger[] a,BigInteger[] b) { BigInteger[] o=new BigInteger[a.length+b.length-1]; Arrays.fill(o,BigInteger.ZERO); for(int i=0;i<a.length;i++) for(int j=0;j<b.length;j++) o[i+j]=o[i+j].add(a[i].multiply(b[j])); return o; }
    static long[] toModP(BigInteger[] a,long p) { return reduce(a,p); }
    /** Lift monic f = g h (mod p) to mod p^k (linear Hensel steps). */
    static BigInteger[][] liftPair(BigInteger[] f,long[] g0,long[] h0,long p,int k) {
        long[][] st=xgcd(g0,h0,p); long[] s=st[0],t=st[1]; BigInteger[] g=big(g0),h=big(h0); BigInteger P=BigInteger.valueOf(p),m=P;
        for(int j=1;j<k;j++) {
            BigInteger[] gh=mulZ(g,h); BigInteger[] e=new BigInteger[f.length]; for(int i=0;i<f.length;i++) { BigInteger c=f[i].subtract(i<gh.length?gh[i]:BigInteger.ZERO); if(c.mod(m).signum()!=0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Hensel invariant failed"); e[i]=c.divide(m); }
            long[] ep=toModP(e,p); long[][] qr=divmod(mul(s,ep,p),h0,p); long[] q=qr[0],r=qr[1];
            long[] dg=trim(addL(mul(t,ep,p),mul(q,g0,p),p)); // g* = g + m (t e + q g0)
            g=addBig(g,big(dg),m); h=addBig(h,big(r),m); m=m.multiply(P);
            for(int i=0;i<g.length;i++) g[i]=g[i].mod(m); for(int i=0;i<h.length;i++) h[i]=h[i].mod(m);
        }
        return new BigInteger[][]{g,h};
    }
    static long[] addL(long[] a,long[] b,long p) { long[] o=new long[Math.max(a.length,b.length)]; for(int i=0;i<o.length;i++) o[i]=((i<a.length?a[i]:0)+(i<b.length?b[i]:0))%p; return o; }
    static BigInteger[] addBig(BigInteger[] a,BigInteger[] b,BigInteger m) { BigInteger[] o=new BigInteger[Math.max(a.length,b.length)]; for(int i=0;i<o.length;i++) o[i]=(i<a.length?a[i]:BigInteger.ZERO).add(m.multiply(i<b.length?b[i]:BigInteger.ZERO)); return o; }
    static List<BigInteger[]> liftAll(BigInteger[] f,List<long[]> factors,long p,int k) {
        List<BigInteger[]> out=new ArrayList<>(); if(factors.size()==1) { out.add(f); return out; }
        int half=factors.size()/2; long[] g0={1},h0={1}; for(int i=0;i<half;i++) g0=mul(g0,factors.get(i),p); for(int i=half;i<factors.size();i++) h0=mul(h0,factors.get(i),p);
        BigInteger[][] gh=liftPair(f,g0,h0,p,k); BigInteger M=BigInteger.valueOf(p).pow(k);
        out.addAll(liftAllMod(gh[0],factors.subList(0,half),p,k,M)); out.addAll(liftAllMod(gh[1],factors.subList(half,factors.size()),p,k,M));
        return out;
    }
    /** Same as liftAll but f is only known modulo M=p^k (its lifted factors are computed modulo M). */
    static List<BigInteger[]> liftAllMod(BigInteger[] f,List<long[]> factors,long p,int k,BigInteger M) {
        List<BigInteger[]> out=new ArrayList<>(); if(factors.size()==1) { out.add(f); return out; }
        int half=factors.size()/2; long[] g0={1},h0={1}; for(int i=0;i<half;i++) g0=mul(g0,factors.get(i),p); for(int i=half;i<factors.size();i++) h0=mul(h0,factors.get(i),p);
        BigInteger[] fs=symmetric(f,M); BigInteger[][] gh=liftPairMod(fs,g0,h0,p,k,M);
        out.addAll(liftAllMod(gh[0],factors.subList(0,half),p,k,M)); out.addAll(liftAllMod(gh[1],factors.subList(half,factors.size()),p,k,M));
        return out;
    }
    static BigInteger[][] liftPairMod(BigInteger[] f,long[] g0,long[] h0,long p,int k,BigInteger M) {
        long[][] st=xgcd(g0,h0,p); long[] s=st[0],t=st[1]; BigInteger[] g=big(g0),h=big(h0); BigInteger P=BigInteger.valueOf(p),m=P;
        for(int j=1;j<k;j++) {
            BigInteger[] gh=mulZ(g,h); BigInteger[] e=new BigInteger[f.length]; BigInteger mp=m.multiply(P);
            for(int i=0;i<f.length;i++) { BigInteger c=f[i].subtract(i<gh.length?gh[i]:BigInteger.ZERO).mod(mp); if(c.mod(m).signum()!=0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Hensel invariant failed"); e[i]=c.divide(m); }
            long[] ep=toModP(e,p); long[][] qr=divmod(mul(s,ep,p),h0,p); long[] q=qr[0],r=qr[1];
            long[] dg=trim(addL(mul(t,ep,p),mul(q,g0,p),p));
            g=addBig(g,big(dg),m); h=addBig(h,big(r),m); m=mp;
            for(int i=0;i<g.length;i++) g[i]=g[i].mod(m); for(int i=0;i<h.length;i++) h[i]=h[i].mod(m);
        }
        return new BigInteger[][]{g,h};
    }
}
