package mathematics.structures;

import mathematics.calculus.Polynomial;
import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import java.math.BigInteger;
import java.util.*;

/**
 * G4: rings of integers (p-maximal enlargement inside the trace dual, exact integer HNF) and Galois groups as explicit
 * permutation groups of the roots, decided from the splitting field's primitive element.
 */
public final class NumberFieldArithmetic {
    private NumberFieldArithmetic() {}
    public static final int MAX_ENUMERATION=1<<16, MAX_PERMUTATION_DEGREE=7;

    // ---------- integral bases ----------
    /** Z-basis of the maximal order O_K, as rows in power-basis coordinates of the field generator. */
    public static RationalMatrix integralBasis(NumberFieldElement.Field k) {
        int n=k.degree(); Polynomial f=k.modulus().monic();
        BigInteger d=BigInteger.ONE; for(int i=0;i<=n;i++) d=lcm(d,f.coefficient(i).denominator());
        // theta' = d theta is a root of the monic integral polynomial d^n f(x/d)
        Rational[][] b=new Rational[n][n]; for(int i=0;i<n;i++) { Arrays.fill(b[i],Rational.ZERO); b[i][i]=Rational.of(d.pow(i)); }
        RationalMatrix basis=new RationalMatrix(b);
        for(int i=0;i<n;i++) if(!integral(element(k,basis.row(i)))) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Equation order is not integral");
        while(true) {
            BigInteger disc=discriminant(k,basis).numerator(); boolean grown=false;
            for(BigInteger p:QuadraticSpaceElement.primeFactors(disc.abs())) {
                if(disc.mod(p.multiply(p)).signum()!=0) continue;
                RationalVector x=findIntegralOverP(k,basis,p);
                if(x!=null) { basis=hnfRows(basis,x); grown=true; break; }
            }
            if(!grown) return basis;
        }
    }
    public static BigInteger fieldDiscriminant(NumberFieldElement.Field k) { Rational r=discriminant(k,integralBasis(k)); if(!r.denominator().equals(BigInteger.ONE)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Non-integral discriminant"); return r.numerator(); }
    /** Index [O_K : Z[d theta]] of the monic integral equation order. */
    public static BigInteger equationOrderIndex(NumberFieldElement.Field k) {
        int n=k.degree(); Polynomial f=k.modulus().monic(); BigInteger d=BigInteger.ONE; for(int i=0;i<=n;i++) d=lcm(d,f.coefficient(i).denominator());
        Rational[][] b=new Rational[n][n]; for(int i=0;i<n;i++) { Arrays.fill(b[i],Rational.ZERO); b[i][i]=Rational.of(d.pow(i)); }
        Rational ratio=discriminant(k,new RationalMatrix(b)).divide(discriminant(k,integralBasis(k)));
        BigInteger r=ratio.numerator(), s=r.sqrt(); if(!ratio.denominator().equals(BigInteger.ONE)||!s.multiply(s).equals(r)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Index certificate failed");
        return s;
    }
    public static boolean isIntegral(NumberFieldElement x) { return integral(x); }
    static NumberFieldElement element(NumberFieldElement.Field k,RationalVector c) { return new NumberFieldElement(k,c); }
    static boolean integral(NumberFieldElement x) { Polynomial c=x.minimalPolynomial(); for(int i=0;i<=c.degree();i++) if(!c.coefficient(i).denominator().equals(BigInteger.ONE)) return false; return true; }
    static Rational discriminant(NumberFieldElement.Field k,RationalMatrix basis) {
        int n=k.degree(); Rational[][] t=new Rational[n][n]; NumberFieldElement[] e=new NumberFieldElement[n]; for(int i=0;i<n;i++) e[i]=element(k,basis.row(i));
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) t[i][j]=e[i].multiply(e[j]).trace(); return new RationalMatrix(t).determinant();
    }
    /** An integral element of (1/p)O not in O, searched in the trace-dual subspace mod p (necessary condition), or null if O is p-maximal. */
    static RationalVector findIntegralOverP(NumberFieldElement.Field k,RationalMatrix basis,BigInteger p) {
        int n=k.degree(); NumberFieldElement[] e=new NumberFieldElement[n]; for(int i=0;i<n;i++) e[i]=element(k,basis.row(i));
        long[][] tr=new long[n][n]; long pp=p.longValueExact();
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { Rational t=e[i].multiply(e[j]).trace(); if(!t.denominator().equals(BigInteger.ONE)) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Order is not integral"); tr[i][j]=t.numerator().mod(p).longValue(); }
        List<long[]> ker=nullspaceModP(tr,n,pp); int dim=ker.size(); if(dim==0) return null;
        if(Math.pow(pp,dim)>MAX_ENUMERATION) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Integral-basis search exceeds p^k<=65536 candidates");
        long total=1; for(int i=0;i<dim;i++) total*=pp;
        for(long code=1;code<total;code++) { long c=code; long[] a=new long[n];
            for(int t=0;t<dim;t++) { long digit=c%pp; c/=pp; for(int i=0;i<n;i++) a[i]=(a[i]+digit*ker.get(t)[i])%pp; }
            boolean zero=true; for(long v:a) if(v!=0) zero=false; if(zero) continue;
            RationalVector x=ExactLinear.zeros(n).length==0?null:new RationalVector(ExactLinear.zeros(n));
            for(int i=0;i<n;i++) if(a[i]!=0) x=x.add(basis.row(i).scale(Rational.of(a[i],pp)));
            if(integral(element(k,x))) return x; }
        return null;
    }
    static List<long[]> nullspaceModP(long[][] m,int n,long p) {
        long[][] a=new long[n][]; for(int i=0;i<n;i++) a[i]=m[i].clone(); int[] pivCol=new int[n]; Arrays.fill(pivCol,-1); int row=0; boolean[] isPiv=new boolean[n];
        for(int col=0;col<n&&row<n;col++) { int r=-1; for(int i=row;i<n;i++) if(a[i][col]%p!=0) { r=i; break; } if(r<0) continue;
            long[] t=a[r]; a[r]=a[row]; a[row]=t; long inv=BigInteger.valueOf(a[row][col]).modInverse(BigInteger.valueOf(p)).longValue();
            for(int j=0;j<n;j++) a[row][j]=Math.floorMod(a[row][j]*inv,p);
            for(int i=0;i<n;i++) if(i!=row&&a[i][col]!=0) { long f=a[i][col]; for(int j=0;j<n;j++) a[i][j]=Math.floorMod(a[i][j]-f*a[row][j],p); }
            pivCol[row]=col; isPiv[col]=true; row++; }
        List<long[]> out=new ArrayList<>();
        for(int free=0;free<n;free++) if(!isPiv[free]) { long[] v=new long[n]; v[free]=1; for(int i=0;i<row;i++) v[pivCol[i]]=Math.floorMod(-a[i][free],p); out.add(v); }
        return out;
    }
    /** Row HNF of the lattice spanned by the rows of b and x (rank n). */
    static RationalMatrix hnfRows(RationalMatrix b,RationalVector x) {
        int n=b.columns(); BigInteger den=BigInteger.ONE; List<RationalVector> rows=new ArrayList<>(b.rowVectors()); rows.add(x);
        for(RationalVector r:rows) for(int j=0;j<n;j++) den=lcm(den,r.get(j).denominator());
        BigInteger[][] a=new BigInteger[rows.size()][n]; for(int i=0;i<rows.size();i++) for(int j=0;j<n;j++) a[i][j]=rows.get(i).get(j).multiply(Rational.of(den)).numerator();
        int m=a.length,r=0;
        for(int col=0;col<n&&r<m;col++) {
            while(true) { int best=-1; for(int i=r;i<m;i++) if(a[i][col].signum()!=0&&(best<0||a[i][col].abs().compareTo(a[best][col].abs())<0)) best=i;
                if(best<0) break; BigInteger[] t=a[best]; a[best]=a[r]; a[r]=t; boolean done=true;
                for(int i=r+1;i<m;i++) if(a[i][col].signum()!=0) { BigInteger q=a[i][col].divide(a[r][col]); for(int j=0;j<n;j++) a[i][j]=a[i][j].subtract(q.multiply(a[r][j])); if(a[i][col].signum()!=0) done=false; }
                if(done) break; }
            if(a[r][col].signum()!=0) r++; }
        if(r!=n) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Lattice rank dropped");
        Rational[][] out=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) out[i][j]=new Rational(a[i][j],den);
        return new RationalMatrix(out);
    }
    static BigInteger lcm(BigInteger a,BigInteger b) { return a.divide(a.gcd(b)).multiply(b); }

    // ---------- Galois groups as permutation groups ----------
    /** All permutations (images of root indices) of the roots of a squarefree p realised by Galois automorphisms; roots are those of NumberFieldElement.splittingRoots. */
    public static List<int[]> galoisPermutations(Polynomial p) {
        List<NumberFieldElement> roots=NumberFieldElement.splittingRoots(p); int n=roots.size();
        if(n>MAX_PERMUTATION_DEGREE) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Permutation Galois groups limited to degree<=7");
        NumberFieldElement.Field L=roots.get(0).field(); int N=L.degree(); NumberFieldElement theta=L.generator();
        List<RationalVector> vs=new ArrayList<>(); for(NumberFieldElement r:roots) vs.add(r.coordinates()); vs.add(L.constant(Rational.ONE).coordinates());
        RationalVector c=ExactLinear.coordinates(vs,theta.coordinates(),N);
        if(c==null) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Primitive element is not an affine combination of the roots");
        List<int[]> out=new ArrayList<>(); int[] perm=new int[n]; boolean[] used=new boolean[n];
        search(roots,L,c,perm,used,0,out,N);
        if(out.size()!=N) throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Found "+out.size()+" automorphisms, expected [L:Q]="+N);
        return out;
    }
    static void search(List<NumberFieldElement> roots,NumberFieldElement.Field L,RationalVector c,int[] perm,boolean[] used,int i,List<int[]> out,int N) {
        int n=roots.size(); if(out.size()==N) return;
        if(i==n) { NumberFieldElement img=L.constant(c.get(n)); for(int j=0;j<n;j++) img=img.add(roots.get(perm[j]).scale(c.get(j)));
            if(!NumberFieldElement.evaluate(L.modulus(),img).isZero()) return;
            for(int j=0;j<n;j++) if(!NumberFieldElement.image(roots.get(j),img).equals(roots.get(perm[j]))) return;
            out.add(perm.clone()); return; }
        // roots of the same rational irreducible factor only map to each other
        for(int j=0;j<n;j++) if(!used[j]&&roots.get(j).minimalPolynomial().equals(roots.get(i).minimalPolynomial())) { used[j]=true; perm[i]=j; search(roots,L,c,perm,used,i+1,out,N); used[j]=false; }
    }
    public static boolean isTransitive(List<int[]> g) { int n=g.get(0).length; Set<Integer> orb=new HashSet<>(); for(int[] s:g) orb.add(s[0]); return orb.size()==n; }
    public static List<Integer> orbitLengths(List<int[]> g) { int n=g.get(0).length; boolean[] seen=new boolean[n]; List<Integer> out=new ArrayList<>(); for(int i=0;i<n;i++) if(!seen[i]) { Set<Integer> o=new TreeSet<>(); for(int[] s:g) o.add(s[i]); for(int j:o) seen[j]=true; out.add(o.size()); } return out; }
    static int[] compose(int[] a,int[] b) { int[] c=new int[a.length]; for(int i=0;i<a.length;i++) c[i]=a[b[i]]; return c; }
    static int[] invert(int[] a) { int[] c=new int[a.length]; for(int i=0;i<a.length;i++) c[a[i]]=i; return c; }
    static Set<List<Integer>> asSet(Collection<int[]> g) { Set<List<Integer>> s=new HashSet<>(); for(int[] x:g) { List<Integer> l=new ArrayList<>(); for(int v:x) l.add(v); s.add(l); } return s; }
    static int[] arr(List<Integer> l) { int[] a=new int[l.size()]; for(int i=0;i<a.length;i++) a[i]=l.get(i); return a; }
    /** Subgroup generated by commutators. */
    static List<int[]> derived(List<int[]> g) {
        Set<List<Integer>> gen=new HashSet<>(); for(int[] a:g) for(int[] b:g) gen.addAll(asSet(Collections.singletonList(compose(compose(invert(a),invert(b)),compose(a,b)))));
        Set<List<Integer>> closure=new HashSet<>(gen); Deque<List<Integer>> work=new ArrayDeque<>(gen);
        int n=g.get(0).length; List<Integer> id=new ArrayList<>(); for(int i=0;i<n;i++) id.add(i); closure.add(id);
        while(!work.isEmpty()) { int[] x=arr(work.pop()); for(List<Integer> y:new ArrayList<>(gen)) { List<Integer> z=new ArrayList<>(); for(int v:compose(x,arr(y))) z.add(v); if(closure.add(z)) work.push(z); } }
        List<int[]> out=new ArrayList<>(); for(List<Integer> l:closure) out.add(arr(l)); return out;
    }
    public static boolean isSolvable(List<int[]> g) { List<int[]> h=g; while(h.size()>1) { List<int[]> d=derived(h); if(d.size()==h.size()) return false; h=d; } return true; }
    public static boolean isAbelian(List<int[]> g) { for(int[] a:g) for(int[] b:g) if(!Arrays.equals(compose(a,b),compose(b,a))) return false; return true; }
    public static boolean isCyclic(List<int[]> g) { int order=g.size(); for(int[] a:g) { int k=1; int[] x=a.clone(); while(!isIdentity(x)) { x=compose(x,a); k++; } if(k==order) return true; } return false; }
    static boolean isIdentity(int[] a) { for(int i=0;i<a.length;i++) if(a[i]!=i) return false; return true; }
}
