package mathematics.structures;

import mathematics.analytic.Evidence;
import mathematics.analytic.MathStatus;
import mathematics.calculus.Polynomial;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.numbers.PolynomialFactorization;
import mathematics.core.MathFailure;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/**
 * G4 extension of {@link NumberFieldElement}: (1) Dedekind cycle types by distinct-degree factorisation over F_p;
 * (2) the exact F20 sextic resolvent of a quintic, computed from power sums by symmetrisation over set partitions
 * (no numerics); (3) p-adic root recovery in a number field L: Hensel lifting at a degree-one prime of L, exact
 * integral LLL on the congruence lattice and exact verification in L, with a certified upper bound on the number of
 * roots coming from primes where L has a degree-one prime; (4) a splitting-field tower that uses Trager factorisation
 * while deg*[K:Q]<=24 and root recovery beyond it, giving explicit automorphisms and the permutation group; and
 * (5) quintic Galois-group identification by two independent routes (resolvent+discriminant, and tower degrees +
 * discriminant), cross-checked against Frobenius cycle types.
 */
public final class GaloisResolvents implements java.io.Serializable {
    private GaloisResolvents() {}

    // ------------------------------------------------------------------ F_p polynomial arithmetic
    static long[] modP(Polynomial f,long p) { long[] a=new long[f.degree()+1]; for(int i=0;i<a.length;i++) { Rational c=f.coefficient(i); BigInteger d=c.denominator(); if(d.mod(BigInteger.valueOf(p)).signum()==0) return null; a[i]=c.numerator().multiply(d.modInverse(BigInteger.valueOf(p))).mod(BigInteger.valueOf(p)).longValue(); } return trim(a); }
    static long[] trim(long[] a) { int n=a.length; while(n>0&&a[n-1]==0) n--; return Arrays.copyOf(a,n); }
    static int deg(long[] a) { return a.length-1; }
    static long inv(long a,long p) { return BigInteger.valueOf(a).modInverse(BigInteger.valueOf(p)).longValue(); }
    static long[] mul(long[] a,long[] b,long p) { if(a.length==0||b.length==0) return new long[0]; long[] o=new long[a.length+b.length-1]; for(int i=0;i<a.length;i++) if(a[i]!=0) for(int j=0;j<b.length;j++) o[i+j]=(o[i+j]+a[i]*b[j])%p; return trim(o); }
    static long[] rem(long[] a,long[] m,long p) { a=a.clone(); int dm=deg(m); long li=inv(m[dm],p); for(int i=deg(a);i>=dm;i--) { long c=a[i]*li%p; if(c==0) continue; for(int j=0;j<=dm;j++) a[i-dm+j]=((a[i-dm+j]-c*m[j])%p+p)%p; } return trim(Arrays.copyOf(a,Math.min(a.length,dm))); }
    static long[] quo(long[] a,long[] m,long p) { a=a.clone(); int dm=deg(m),da=deg(a); if(da<dm) return new long[0]; long[] q=new long[da-dm+1]; long li=inv(m[dm],p); for(int i=da;i>=dm;i--) { long c=a[i]*li%p; q[i-dm]=c; if(c==0) continue; for(int j=0;j<=dm;j++) a[i-dm+j]=((a[i-dm+j]-c*m[j])%p+p)%p; } return trim(q); }
    static long[] gcd(long[] a,long[] b,long p) { while(b.length>0) { long[] r=rem(a,b,p); a=b; b=r; } if(a.length==0) return a; long li=inv(a[deg(a)],p); long[] o=new long[a.length]; for(int i=0;i<a.length;i++) o[i]=a[i]*li%p; return o; }
    static long[] sub(long[] a,long[] b,long p) { long[] o=new long[Math.max(a.length,b.length)]; for(int i=0;i<o.length;i++) o[i]=(((i<a.length?a[i]:0)-(i<b.length?b[i]:0))%p+p)%p; return trim(o); }
    static long[] deriv(long[] a,long p) { if(a.length<=1) return new long[0]; long[] o=new long[a.length-1]; for(int i=1;i<a.length;i++) o[i-1]=a[i]*(i%p)%p; return trim(o); }
    static long[] powMod(long[] b,BigInteger e,long[] m,long p) { long[] r={1}; b=rem(b,m,p); for(int i=e.bitLength()-1;i>=0;i--) { r=rem(mul(r,r,p),m,p); if(e.testBit(i)) r=rem(mul(r,b,p),m,p); } return r; }
    static long eval(long[] a,long x,long p) { long r=0; for(int i=deg(a);i>=0;i--) r=(r*x+a[i])%p; return r; }
    static boolean isPrime(long n) { return BigInteger.valueOf(n).isProbablePrime(40); }

    /** Degrees of the irreducible factors of f mod p (Frobenius cycle type), or null if p is bad (divides a denominator, the leading coefficient or the discriminant). */
    public static int[] cycleType(Polynomial f,long p) {
        long[] a=modP(f,p); if(a==null||deg(a)!=f.degree()) return null; if(deg(gcd(a,deriv(a,p),p))>0) return null;
        List<Integer> out=new ArrayList<>(); long[] h={0,1}; long[] x={0,1}; int d=0;
        while(deg(a)>=2*(d+1)) { d++; h=powMod(h,BigInteger.valueOf(p),a,p); long[] g=gcd(a,sub(h,x,p),p); int k=deg(g)/d; for(int i=0;i<k;i++) out.add(d); if(deg(g)>0) { a=quo(a,g,p); h=rem(h,a,p); } }
        if(deg(a)>0) out.add(deg(a)); Collections.sort(out); int[] r=new int[out.size()]; for(int i=0;i<r.length;i++) r[i]=out.get(i); return r;
    }
    /** Cycle types for the good primes below bound, keyed by type. */
    public static Map<String,Integer> cycleTypeCensus(Polynomial f,long bound) { Map<String,Integer> m=new TreeMap<>(); for(long p=2;p<bound;p++) if(isPrime(p)) { int[] t=cycleType(f,p); if(t!=null) m.merge(Arrays.toString(t),1,Integer::sum); } return m; }
    static List<Long> rootsModP(long[] a,long p) { List<Long> r=new ArrayList<>(); if(p>200000) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Brute-force root search limited to p<=200000"); for(long x=0;x<p;x++) if(eval(a,x,p)==0) r.add(x); return r; }

    // ------------------------------------------------------------------ power sums, discriminant and the F20 resolvent
    static boolean integralMonic(Polynomial f) { if(!f.coefficient(f.degree()).equals(Rational.ONE)) return false; for(int i=0;i<=f.degree();i++) if(!f.coefficient(i).denominator().equals(BigInteger.ONE)) return false; return true; }
    /** Power sums p_0..p_K of the roots of a monic polynomial (Newton identities, exact). */
    public static Rational[] powerSums(Polynomial f,int K) {
        f=f.monic(); int n=f.degree(); Rational[] e=new Rational[n+1]; for(int i=0;i<=n;i++) e[i]=f.coefficient(n-i).multiply(Rational.of(i%2==0?1:-1)); // elementary symmetric functions
        Rational[] p=new Rational[K+1]; p[0]=Rational.of(n);
        for(int k=1;k<=K;k++) { Rational s=Rational.ZERO; for(int i=1;i<k&&i<=n;i++) s=s.add(e[i].multiply(p[k-i]).multiply(Rational.of(i%2==1?1:-1))); if(k<=n) s=s.add(e[k].multiply(Rational.of(k)).multiply(Rational.of(k%2==1?1:-1))); p[k]=s; }
        return p;
    }
    /** Discriminant prod_{i<j}(a_i-a_j)^2 = det [p_{i+j}] of a monic polynomial, computed from power sums (independent of resultants). */
    public static Rational discriminantFromPowerSums(Polynomial f) { int n=f.degree(); Rational[] p=powerSums(f,2*n-2); Rational[][] h=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) h[i][j]=p[i+j]; return new mathematics.linear.RationalMatrix(h).determinant(); }
    /** Set partitions of {0..n-1} with Moebius weights prod (-1)^{|B|-1}(|B|-1)!. */
    static List<int[][]> setPartitions(int n) { List<int[][]> out=new ArrayList<>(); rec(0,n,new ArrayList<List<Integer>>(),out); return out; }
    private static void rec(int i,int n,List<List<Integer>> cur,List<int[][]> out) { if(i==n) { int[][] a=new int[cur.size()][]; for(int b=0;b<a.length;b++) { a[b]=new int[cur.get(b).size()]; for(int j=0;j<a[b].length;j++) a[b][j]=cur.get(b).get(j); } out.add(a); return; }
        int sz=cur.size(); for(int bi=0;bi<sz;bi++) { List<Integer> b=cur.get(bi); b.add(i); rec(i+1,n,cur,out); b.remove(b.size()-1); } List<Integer> nb=new ArrayList<>(); nb.add(i); cur.add(nb); rec(i+1,n,cur,out); cur.remove(cur.size()-1); }
    /** sum over all permutations sigma of prod_i a_{sigma(i)}^{e_i}, via Moebius inversion on the partition lattice. */
    static Rational fullSymmetrization(int[] e,Rational[] p,List<int[][]> parts) {
        Rational s=Rational.ZERO; for(int[][] pi:parts) { Rational t=Rational.ONE; for(int[] b:pi) { int sum=0; for(int i:b) sum+=e[i]; long f=1; for(int k=2;k<b.length;k++) f*=k; t=t.multiply(p[sum]).multiply(Rational.of((b.length%2==1?1:-1)*f)); } s=s.add(t); } return s;
    }
    /** theta = sum_i x_i^2 (x_{i+1}x_{i+4} + x_{i+2}x_{i+3}) (indices mod 5), stabiliser F20 = <(01234),(1243)>. */
    static Map<List<Integer>,Rational> theta() { Map<List<Integer>,Rational> t=new HashMap<>(); for(int i=0;i<5;i++) { for(int[] pr:new int[][]{{1,4},{2,3}}) { Integer[] e=new Integer[]{0,0,0,0,0}; e[i]=2; e[(i+pr[0])%5]+=1; e[(i+pr[1])%5]+=1; t.merge(Arrays.asList(e),Rational.ONE,Rational::add); } } return t; }
    static Map<List<Integer>,Rational> polyMul(Map<List<Integer>,Rational> a,Map<List<Integer>,Rational> b) { Map<List<Integer>,Rational> o=new HashMap<>(); for(Map.Entry<List<Integer>,Rational> x:a.entrySet()) for(Map.Entry<List<Integer>,Rational> y:b.entrySet()) { Integer[] e=new Integer[5]; for(int i=0;i<5;i++) e[i]=x.getKey().get(i)+y.getKey().get(i); o.merge(Arrays.asList(e),x.getValue().multiply(y.getValue()),Rational::add); } o.values().removeIf(r->r.signum()==0); return o; }
    /** Size of the S5-orbit of theta (6 certifies Stab(theta)=F20 of order 20). */
    public static int thetaOrbitSize() { Set<Map<List<Integer>,Rational>> orbit=new HashSet<>(); for(int[] s:permutations(5)) { Map<List<Integer>,Rational> t=new HashMap<>(); for(Map.Entry<List<Integer>,Rational> e:theta().entrySet()) { Integer[] k=new Integer[5]; for(int i=0;i<5;i++) k[s[i]]=e.getKey().get(i); t.put(Arrays.asList(k),e.getValue()); } orbit.add(t); } return orbit.size(); }
    static List<int[]> permutations(int n) { List<int[]> out=new ArrayList<>(); perm(new int[n],new boolean[n],0,out); return out; }
    private static void perm(int[] a,boolean[] used,int i,List<int[]> out) { if(i==a.length) { out.add(a.clone()); return; } for(int v=0;v<a.length;v++) if(!used[v]) { used[v]=true; a[i]=v; perm(a,used,i+1,out); used[v]=false; } }
    /** Exact sextic resolvent R(y)=prod over S5/F20 cosets (y - theta_j) of a monic quintic. */
    public static Polynomial f20Resolvent(Polynomial f) {
        f=f.monic(); if(f.degree()!=5) throw MathFailure.undefined("The F20 resolvent is defined for quintics");
        Rational[] p=powerSums(f,24); List<int[][]> parts=setPartitions(5); Map<List<Integer>,Rational> th=theta(),pw=new HashMap<>(); pw.put(Arrays.asList(0,0,0,0,0),Rational.ONE);
        Map<List<Integer>,Rational> cache=new HashMap<>(); Rational[] P=new Rational[7];
        for(int k=1;k<=6;k++) { pw=polyMul(pw,th); Rational s=Rational.ZERO; for(Map.Entry<List<Integer>,Rational> e:pw.entrySet()) { List<Integer> key=new ArrayList<>(e.getKey()); Collections.sort(key); Rational v=cache.get(key); if(v==null) { int[] ex=new int[5]; for(int i=0;i<5;i++) ex[i]=key.get(i); v=fullSymmetrization(ex,p,parts); cache.put(key,v); } s=s.add(e.getValue().multiply(v)); } P[k]=s.divide(Rational.of(20)); }
        Rational[] el=new Rational[7]; el[0]=Rational.ONE; for(int k=1;k<=6;k++) { Rational s=Rational.ZERO; for(int i=1;i<=k;i++) s=s.add(el[k-i].multiply(P[i]).multiply(Rational.of(i%2==1?1:-1))); el[k]=s.divide(Rational.of(k)); }
        Rational[] c=new Rational[7]; for(int k=0;k<=6;k++) c[6-k]=el[k].multiply(Rational.of(k%2==0?1:-1)); return new Polynomial(c);
    }

    // ------------------------------------------------------------------ p-adic root recovery in a number field
    public static final class RootRecovery implements Serializable {
        private static final long serialVersionUID=1L;
        public final List<NumberFieldElement> roots; public final int upperBound; public final long prime; public final int precisionBits; public final Evidence evidence;
        RootRecovery(List<NumberFieldElement> r,int ub,long p,int bits,Evidence e) { roots=Collections.unmodifiableList(r); upperBound=ub; prime=p; precisionBits=bits; evidence=e; }
        public boolean complete() { return roots.size()==upperBound; }
    }
    static BigInteger henselRoot(Polynomial g,long r,long p,BigInteger P) {
        BigInteger x=BigInteger.valueOf(r),mod=BigInteger.valueOf(p);
        while(mod.compareTo(P)<0) { mod=mod.multiply(mod); if(mod.compareTo(P)>0) mod=P; BigInteger v=evalZ(g,x,mod),d=evalZ(g.derivative(),x,mod); x=x.subtract(v.multiply(d.modInverse(mod))).mod(mod); }
        return x.mod(P);
    }
    static BigInteger evalZ(Polynomial g,BigInteger x,BigInteger m) { BigInteger r=BigInteger.ZERO; for(int i=g.degree();i>=0;i--) { Rational c=g.coefficient(i); r=r.multiply(x).add(c.numerator().multiply(c.denominator().modInverse(m))).mod(m); } return r; }
    /** Image of x in Z/P under the embedding generator -> rP. */
    static BigInteger imageMod(NumberFieldElement x,BigInteger rP,BigInteger P) { BigInteger s=BigInteger.ZERO,pw=BigInteger.ONE; RationalVector c=x.coordinates(); for(int i=0;i<c.dimension();i++) { Rational q=c.get(i); s=s.add(q.numerator().multiply(q.denominator().modInverse(P)).multiply(pw)).mod(P); pw=pw.multiply(rP).mod(P); } return s; }
    /**
     * All roots of the monic integral polynomial f lying in L (whose defining polynomial must be monic integral), by
     * p-adic lifting + LLL + exact verification.  The upper bound is min over sampled primes p (at which L has a degree-one
     * prime) of #roots of f mod p; the result is complete iff the number of verified roots reaches it.
     */
    public static RootRecovery rootsIn(NumberFieldElement.Field L,Polynomial f,List<NumberFieldElement> known) {
        Polynomial chi=L.modulus(); int n=L.degree(); f=f.monic();
        if(!integralMonic(chi)||!integralMonic(f)) return new RootRecovery(new ArrayList<NumberFieldElement>(),f.degree(),0,0,Evidence.of(MathStatus.NOT_SUPPORTED,"L="+L).obligation("p-adic recovery needs monic integral defining polynomial and f"));
        long bestP=-1,bestR=-1; int bound=f.degree(); int tried=0;
        for(long p=101;tried<40&&p<200000;p+=2) { if(!isPrime(p)) continue; long[] c=modP(chi,p),fp=modP(f,p); if(c==null||fp==null||deg(gcd(fp,deriv(fp,p),p))>0) continue;
            long[] dc=deriv(c,p); long simple=-1; long[] g=gcd(c,sub(powMod(new long[]{0,1},BigInteger.valueOf(p),c,p),new long[]{0,1},p),p); if(deg(g)<1) continue;
            for(long x:rootsModP(g,p)) if(eval(dc,x,p)!=0) { simple=x; break; } if(simple<0) continue; tried++;
            int cnt=deg(gcd(fp,sub(powMod(new long[]{0,1},BigInteger.valueOf(p),fp,p),new long[]{0,1},p),p)); if(cnt<bound||bestP<0) { bound=Math.min(bound,cnt); if(cnt<=bound) { bestP=p; bestR=simple; } } }
        if(bestP<0) return new RootRecovery(new ArrayList<NumberFieldElement>(),f.degree(),0,0,Evidence.of(MathStatus.UNKNOWN,"L").obligation("No prime with a degree-one prime of L found"));
        List<NumberFieldElement> found=new ArrayList<>(); for(NumberFieldElement k:known) if(NumberFieldElement.evaluate(f,k).isZero()&&!found.contains(k)) found.add(k);
        long p=bestP; long[] fp=modP(f,p); int bits=32*(n+1); Evidence ev=Evidence.of(MathStatus.INCOMPLETE,"roots of f in "+L);
        for(int attempt=0;attempt<6&&found.size()<bound;attempt++,bits*=2) {
            BigInteger P=BigInteger.valueOf(p).pow(Math.max(1,(int)Math.ceil(bits/(Math.log(p)/Math.log(2))))); BigInteger rP=henselRoot(chi,bestR,p,P);
            Set<BigInteger> knownImages=new HashSet<>(); boolean ok=true; for(NumberFieldElement k:found) { try { knownImages.add(imageMod(k,rP,P)); } catch(ArithmeticException e) { ok=false; } } if(!ok) break;
            for(long rho:rootsModP(fp,p)) { BigInteger beta=henselRoot(f,rho,p,P); if(knownImages.contains(beta)) continue;
                BigInteger[][] B=new BigInteger[n+1][n+1]; for(BigInteger[] row:B) Arrays.fill(row,BigInteger.ZERO); B[0][0]=P; BigInteger pw=BigInteger.ONE;
                for(int i=1;i<n;i++) { pw=pw.multiply(rP).mod(P); B[i][i]=BigInteger.ONE; B[i][0]=pw.negate(); } B[n][n]=BigInteger.ONE; B[n][0]=beta;
                for(BigInteger[] v:IntegerLLL.reduce(B)) { if(v[n].signum()==0) continue; Rational[] c=new Rational[n]; for(int i=0;i<n;i++) c[i]=new Rational(v[i],v[n]); NumberFieldElement cand=L.of(c);
                    if(NumberFieldElement.evaluate(f,cand).isZero()&&!found.contains(cand)) { found.add(cand); knownImages.add(beta); break; } } } }
        if(found.size()==bound) ev=ev.status(MathStatus.EXACT_EVALUATED).certificate("f(root)=0 verified exactly in L for each root").certificate("#roots of f in L <= #roots of f mod "+p+" = "+bound+" (L has a degree-one prime over "+p+"; residue map is injective on roots as p does not divide disc f)");
        else ev=ev.obligation("Only "+found.size()+" of at most "+bound+" roots recovered at "+bits+" bits");
        return new RootRecovery(found,bound,p,bits,ev);
    }

    // ------------------------------------------------------------------ splitting fields and Galois groups
    public static final class SplittingField implements Serializable {
        private static final long serialVersionUID=1L;
        public final Polynomial polynomial; public final NumberFieldElement.Field field; public final List<NumberFieldElement> roots; public final List<int[]> permutations; public final List<Integer> towerDegrees; public final Evidence evidence; public final long millis;
        SplittingField(Polynomial p,NumberFieldElement.Field k,List<NumberFieldElement> r,List<int[]> perms,List<Integer> tower,Evidence e,long ms) { polynomial=p; field=k; roots=r; permutations=perms; towerDegrees=tower; evidence=e; millis=ms; }
        public boolean complete() { return evidence.status()==MathStatus.EXACT_EVALUATED; }
        /** Product of the certified tower degrees: divides the splitting degree (= |G|) and equals it when complete. */
        public int certifiedDegreeLowerBound() { int d=1; for(int t:towerDegrees) d*=t; return d; }
    }
    /**
     * Splitting field of an irreducible monic integral polynomial: tower K_0=Q(a_1) subset K_1 subset ..., using Trager
     * factorisation while deg*[K:Q]<=24 and certified p-adic root recovery beyond; an irreducible factor whose
     * extension would exceed absolute degree 24 stops the tower with status RESOURCE_LIMIT, but every recorded tower
     * degree [K_{i+1}:K_i] is certified (irreducible factor / no roots for degree<=3).
     */
    public static SplittingField splittingField(Polynomial f) {
        long t0=System.currentTimeMillis(); f=f.monic(); int deg=f.degree();
        if(!integralMonic(f)) throw MathFailure.undefined("Splitting fields are built for monic integral polynomials");
        if(!PolynomialFactorization.irreducible(f)) throw MathFailure.undefined("Polynomial must be irreducible over Q");
        NumberFieldElement.Field K=new NumberFieldElement.Field(f); List<NumberFieldElement> roots=new ArrayList<>(); roots.add(K.generator());
        Map<Integer,Rational> prim=new LinkedHashMap<>(); prim.put(0,Rational.ONE); List<Integer> tower=new ArrayList<>(); tower.add(deg);
        Evidence ev=Evidence.of(MathStatus.INCOMPLETE,"splitting field of "+f);
        while(true) {
            if(roots.size()<deg) {
                if(deg*K.degree()<=NumberFieldElement.FACTOR_LIMIT) { for(NumberFieldElement r:NumberFieldElement.rootsIn(K,f)) if(!roots.contains(r)) roots.add(r); ev=ev.certificate("roots in K (degree "+K.degree()+") by Trager factorisation"); }
                else { RootRecovery rr=rootsIn(K,f,roots); for(NumberFieldElement r:rr.roots) if(!roots.contains(r)) roots.add(r); if(!rr.complete()) return new SplittingField(f,K,roots,Collections.<int[]>emptyList(),tower,ev.status(MathStatus.INCOMPLETE).obligation("root recovery incomplete in degree "+K.degree()),System.currentTimeMillis()-t0); ev=ev.certificate("roots in K (degree "+K.degree()+") by p-adic recovery: "+rr.evidence.certificates()); }
            }
            if(roots.size()==deg) break;
            List<NumberFieldElement> rem=NumberFieldElement.lift(K,f); for(NumberFieldElement r:roots) rem=NumberFieldElement.polyDivide(K,rem,Arrays.asList(r.negate(),K.constant(Rational.ONE))).get(0);
            int m=rem.size()-1; List<NumberFieldElement> pick;
            if(m<=3) pick=rem; // no roots in K (certified above) and degree <= 3 imply irreducibility
            else if(m*K.degree()<=NumberFieldElement.FACTOR_LIMIT) { pick=null; for(List<NumberFieldElement> g:NumberFieldElement.factorOver(K,rem)) if(pick==null||g.size()<pick.size()) pick=g; }
            else return new SplittingField(f,K,roots,Collections.<int[]>emptyList(),tower,ev.status(MathStatus.RESOURCE_LIMIT).obligation("Factorisation of a degree-"+m+" factor over a degree-"+K.degree()+" field not attempted"),System.currentTimeMillis()-t0);
            int d=pick.size()-1; tower.add(d);
            if(d*K.degree()>NumberFieldElement.MATRIX_LIMIT) return new SplittingField(f,K,roots,Collections.<int[]>emptyList(),tower,ev.status(MathStatus.RESOURCE_LIMIT).certificate("next tower step has certified degree "+d+" (irreducible factor)").obligation("Extension of absolute degree "+d*K.degree()+" exceeds 24"),System.currentTimeMillis()-t0);
            NumberFieldElement[] ext=NumberFieldElement.extendIrreducible(K,pick); NumberFieldElement.Field K2=ext[0].field();
            List<NumberFieldElement> moved=new ArrayList<>(); for(NumberFieldElement r:roots) moved.add(NumberFieldElement.image(r,ext[1]));
            // new generator = b + s * (old generator); old generator = sum prim_j r_j
            int s=-1; for(int c=0;c<=12;c++) if(ext[0].add(ext[1].scale(Rational.of(c))).equals(K2.generator())) { s=c; break; }
            if(s<0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Primitive element shift not recognised");
            moved.add(ext[0]); Map<Integer,Rational> np=new LinkedHashMap<>(); for(Map.Entry<Integer,Rational> e:prim.entrySet()) np.put(e.getKey(),e.getValue().multiply(Rational.of(s))); np.merge(moved.size()-1,Rational.ONE,Rational::add); np.values().removeIf(q->q.signum()==0);
            prim=np; roots=moved; K=K2;
        }
        // automorphisms: generator = sum prim_j r_j ; candidates send the involved roots injectively to roots
        List<Integer> idx=new ArrayList<>(prim.keySet()); List<int[]> perms=new ArrayList<>(); Set<NumberFieldElement> seen=new HashSet<>();
        for(int[] assign:injections(idx.size(),deg)) { NumberFieldElement g=K.constant(Rational.ZERO); for(int i=0;i<idx.size();i++) g=g.add(roots.get(assign[i]).scale(prim.get(idx.get(i))));
            if(seen.contains(g)||!NumberFieldElement.evaluate(K.modulus(),g).isZero()) continue; seen.add(g); int[] pi=new int[deg];
            for(int k=0;k<deg;k++) { NumberFieldElement im=NumberFieldElement.image(roots.get(k),g); pi[k]=roots.indexOf(im); if(pi[k]<0) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Automorphism does not permute the roots"); } perms.add(pi); }
        if(perms.size()!=K.degree()) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Found "+perms.size()+" automorphisms of a degree-"+K.degree()+" splitting field");
        if(!closed(perms)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Automorphism permutations are not closed under composition");
        ev=ev.status(MathStatus.EXACT_EVALUATED).certificate("all "+deg+" roots lie in K, so K is the splitting field; "+perms.size()+"=[K:Q] automorphisms verified by chi(sigma(gamma))=0, closed under composition");
        return new SplittingField(f,K,roots,perms,tower,ev,System.currentTimeMillis()-t0);
    }
    static List<int[]> injections(int k,int n) { List<int[]> out=new ArrayList<>(); inj(new int[k],new boolean[n],0,out); return out; }
    private static void inj(int[] a,boolean[] used,int i,List<int[]> out) { if(i==a.length) { out.add(a.clone()); return; } for(int v=0;v<used.length;v++) if(!used[v]) { used[v]=true; a[i]=v; inj(a,used,i+1,out); used[v]=false; } }
    static int[] compose(int[] a,int[] b) { int[] c=new int[a.length]; for(int i=0;i<a.length;i++) c[i]=a[b[i]]; return c; }
    static boolean closed(List<int[]> g) { Set<List<Integer>> s=new HashSet<>(); for(int[] x:g) s.add(asList(x)); for(int[] x:g) for(int[] y:g) if(!s.contains(asList(compose(x,y)))) return false; return true; }
    static List<Integer> asList(int[] a) { List<Integer> l=new ArrayList<>(); for(int x:a) l.add(x); return l; }
    /** Cycle type of a permutation, sorted. */
    public static int[] cycleTypeOf(int[] pi) { boolean[] v=new boolean[pi.length]; List<Integer> c=new ArrayList<>(); for(int i=0;i<pi.length;i++) if(!v[i]) { int l=0,j=i; while(!v[j]) { v[j]=true; j=pi[j]; l++; } c.add(l); } Collections.sort(c); int[] r=new int[c.size()]; for(int i=0;i<r.length;i++) r[i]=c.get(i); return r; }

    // ------------------------------------------------------------------ quintic classification
    static final Map<String,Integer> ORDER=new LinkedHashMap<>(); static final Map<String,Set<String>> TYPES=new HashMap<>();
    static { ORDER.put("C5",5); ORDER.put("D5",10); ORDER.put("F20",20); ORDER.put("A5",60); ORDER.put("S5",120);
        String id="[1, 1, 1, 1, 1]",five="[5]",d22="[1, 2, 2]",f4="[1, 4]",a3="[1, 1, 3]",t2="[1, 1, 1, 2]",s23="[2, 3]";
        TYPES.put("C5",new HashSet<>(Arrays.asList(id,five))); TYPES.put("D5",new HashSet<>(Arrays.asList(id,five,d22))); TYPES.put("F20",new HashSet<>(Arrays.asList(id,five,d22,f4)));
        TYPES.put("A5",new HashSet<>(Arrays.asList(id,five,d22,a3))); TYPES.put("S5",new HashSet<>(Arrays.asList(id,five,d22,f4,a3,t2,s23))); }
    public static final class QuinticGalois implements Serializable {
        private static final long serialVersionUID=1L;
        public final String group; public final int order; public final Polynomial resolvent; public final Rational discriminant; public final Map<String,Integer> cycleTypes; public final String towerRoute; public final Evidence evidence;
        QuinticGalois(String g,Polynomial r,Rational d,Map<String,Integer> ct,String tower,Evidence e) { group=g; order=ORDER.get(g); resolvent=r; discriminant=d; cycleTypes=ct; towerRoute=tower; evidence=e; }
    }
    /** Identify the Galois group of an irreducible monic integral quintic by the resolvent route and the tower route; both must agree. */
    public static QuinticGalois quintic(Polynomial f) {
        f=f.monic(); if(f.degree()!=5) throw MathFailure.undefined("Quintic required"); if(!integralMonic(f)) throw MathFailure.undefined("Monic integral quintic required"); if(!PolynomialFactorization.irreducible(f)) throw MathFailure.undefined("Quintic must be irreducible over Q");
        Rational disc=discriminantFromPowerSums(f); boolean square=NumberFieldElement.isSquare(disc);
        Evidence ev=Evidence.of(MathStatus.CERTIFIED_WITH_HYPOTHESES,"Galois group of "+f).certificate("disc="+disc+(square?" is":" is not")+" a rational square").certificate("Stab_S5(theta) has index "+thetaOrbitSize());
        Polynomial R=null; int shift=0; Polynomial g=f;
        for(;shift<=10;shift++) { g=f.compose(new Polynomial(Rational.of(shift),Rational.ONE)); R=f20Resolvent(g); if(R.gcd(R.derivative()).degree()==0) break; R=null; }
        String byResolvent;
        if(R==null) { byResolvent=null; ev=ev.obligation("No squarefree resolvent within 10 shifts"); }
        else { boolean root=!R.rationalRoots().isEmpty(); ev=ev.certificate("F20 resolvent (shift "+shift+") "+(root?"has":"has no")+" rational root");
            if(!root) byResolvent=square?"A5":"S5"; else if(!square) byResolvent="F20"; else { RootRecovery rr=rootsIn(new NumberFieldElement.Field(f),f,Collections.singletonList(new NumberFieldElement.Field(f).generator())); if(!rr.complete()) byResolvent=null; else byResolvent=rr.roots.size()==5?"C5":"D5"; } }
        SplittingField sf=splittingField(f); String byTower=null;
        if(sf.complete()) byTower=nameByOrder(sf.permutations.size());
        else { int lb=sf.certifiedDegreeLowerBound(); if(lb%60==0) byTower=square?"A5":"S5"; }
        Map<String,Integer> census=cycleTypeCensus(f,600);
        String group=byTower!=null?byTower:byResolvent;
        if(group==null) return new QuinticGalois("S5",R,disc,census,"unknown",ev.status(MathStatus.UNKNOWN).obligation("Neither route certified a group"));
        if(byResolvent!=null&&byTower!=null&&!byResolvent.equals(byTower)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Resolvent route "+byResolvent+" disagrees with tower route "+byTower);
        for(String t:census.keySet()) if(!TYPES.get(group).contains(t)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Frobenius cycle type "+t+" impossible in "+group);
        if(sf.complete()) ev=ev.status(MathStatus.EXACT_EVALUATED).certificate("explicit splitting field of degree "+sf.field.degree()+" with "+sf.permutations.size()+" automorphisms");
        else ev=ev.certificate("tower degrees "+sf.towerDegrees+" certify 60 | |G|").hypothesis("Transitive subgroups of S5: C5,D5,F20,A5,S5 (classification); G<=A5 iff disc is a square");
        if(byResolvent!=null) ev=ev.hypothesis("Resolvent criterion: G<=F20 (up to conjugacy) iff the squarefree F20 resolvent has a rational root");
        ev=ev.certificate("Frobenius cycle types at good p<600 all occur in "+group+": "+census.keySet());
        return new QuinticGalois(group,R,disc,census,byTower==null?"resolvent":(sf.complete()?"explicit automorphisms":"tower degrees"),ev);
    }
    static String nameByOrder(int n) { for(Map.Entry<String,Integer> e:ORDER.entrySet()) if(e.getValue()==n) return e.getKey(); return null; }
}
