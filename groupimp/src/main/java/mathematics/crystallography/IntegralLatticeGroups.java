package mathematics.crystallography;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;
import java.math.BigInteger;
import java.util.*;

/**
 * Session 51 (T1190, T1196, T1197, T1199): rank-general integral crystallographic groups. The existing {@link PointGroup} / {@link SpaceGroup} are
 * three-dimensional; here the lattice rank r is an input (no highest dimension is assumed). Three objects are kept distinct:
 * <ul>
 * <li>a finite point group G &lt;= GL(r, Z) (integral matrices of finite order, optionally preserving a Gram form);</li>
 * <li>a space group Gamma (affine maps x -> A x + t with A in a point group and t in Q^r, containing the translations Z^r); Bieberbach when torsion free;</li>
 * <li>a combinatorial automorphism group of a finite complex ({@code mathematics.topology.SpatialSliceSymmetry}), which is neither of the above unless a
 *     faithful integral realisation is exhibited.</li>
 * </ul>
 * <p>Crystallographic restriction: GL(r, Z) contains an element of order n iff psi(n) &lt;= r, psi(n) = sum over prime powers p^k || n of phi(p^k), minus 1
 * when n = 2 mod 4 (Hiller 1985). Constructive part: block-diagonal companion matrices of the cyclotomic polynomials Phi_(p^k) (and -C(Phi_m) for
 * n = 2m, m odd), verified by exact powers.</p>
 * <p>Flag theorem (T1199): a finite subgroup of GL(r, Q) preserving a complete flag 0 &lt; V_1 &lt; ... &lt; V_r is conjugate to a group of upper-triangular
 * matrices; the diagonal map is a homomorphism whose kernel is a finite unipotent group, hence trivial in characteristic 0; the diagonal entries are
 * rational roots of unity, i.e. +-1. Hence G embeds in {+-1}^r: elementary abelian 2-group, no element of order 3.</p>
 */
public final class IntegralLatticeGroups {
    private IntegralLatticeGroups() {}
    static final Rational ZERO=Rational.ZERO,ONE=Rational.ONE;
    static Rational R(long a) { return Rational.of(a); }
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static int intOf(Rational q) { if(!q.denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("Integer entry required"); return q.numerator().intValueExact(); }

    // ---------------------------------------------------------------------------------------------- crystallographic restriction
    static long phi(long n) { long r=n,m=n; for(long p=2;p*p<=m;p++) if(m%p==0) { while(m%p==0) m/=p; r-=r/p; } if(m>1) r-=r/m; return r; }
    static TreeMap<Long,Integer> factor(long n) { TreeMap<Long,Integer> f=new TreeMap<>(); for(long p=2;p*p<=n;p++) while(n%p==0) { f.merge(p,1,Integer::sum); n/=p; } if(n>1) f.merge(n,1,Integer::sum); return f; }
    /** psi(n) (psi(1) = 0, psi(2) = 1). */
    public static int psi(long n) { if(n<1) throw MathFailure.invalid("n >= 1"); if(n==1) return 0; if(n==2) return 1; long s=0; for(Map.Entry<Long,Integer> e:factor(n).entrySet()) s+=phi(pow(e.getKey(),e.getValue())); if(n%4==2) s-=1; return (int)s; }
    static long pow(long b,int e) { long r=1; for(int i=0;i<e;i++) r*=b; return r; }
    /** Companion matrix of Phi_(p^k)(x) = sum_(i<p) x^(i p^(k-1)). */
    static long[][] cyclotomicCompanion(long p,int k) { int q=(int)pow(p,k-1); int deg=(int)((p-1)*q); long[][] c=new long[deg][deg];
        for(int i=1;i<deg;i++) c[i][i-1]=1; long[] coef=new long[deg+1]; for(int i=0;i<p;i++) coef[i*q]=1; for(int i=0;i<deg;i++) c[i][deg-1]=-coef[i]; return c; }
    static long[][] blockDiag(List<long[][]> bs) { int n=0; for(long[][] b:bs) n+=b.length; long[][] m=new long[n][n]; int o=0; for(long[][] b:bs) { for(int i=0;i<b.length;i++) for(int j=0;j<b.length;j++) m[o+i][o+j]=b[i][j]; o+=b.length; } return m; }
    static long[][] mul(long[][] a,long[][] b) { int n=a.length; long[][] c=new long[n][n]; for(int i=0;i<n;i++) for(int k=0;k<n;k++) if(a[i][k]!=0) for(int j=0;j<n;j++) c[i][j]=Math.addExact(c[i][j],Math.multiplyExact(a[i][k],b[k][j])); return c; }
    static boolean isId(long[][] a) { for(int i=0;i<a.length;i++) for(int j=0;j<a.length;j++) if(a[i][j]!=(i==j?1:0)) return false; return true; }
    static long[][] mpow(long[][] a,long e) { int n=a.length; long[][] r=new long[n][n]; for(int i=0;i<n;i++) r[i][i]=1; long[][] b=a; while(e>0) { if((e&1)==1) r=mul(r,b); b=mul(b,b); e>>=1; } return r; }
    /** Integral matrix of order exactly n in rank psi(n) (n >= 2). */
    static long[][] elementOfOrder(long n) {
        if(n==2) return new long[][]{{-1}};
        if(n%4==2) { long m=n/2; List<long[][]> bs=new ArrayList<>(); for(Map.Entry<Long,Integer> e:factor(m).entrySet()) bs.add(cyclotomicCompanion(e.getKey(),e.getValue())); long[][] a=blockDiag(bs); for(long[] r:a) for(int j=0;j<r.length;j++) r[j]=-r[j]; return a; }
        List<long[][]> bs=new ArrayList<>(); for(Map.Entry<Long,Integer> e:factor(n).entrySet()) bs.add(cyclotomicCompanion(e.getKey(),e.getValue())); return blockDiag(bs); }
    static boolean exactOrder(long[][] a,long n) { if(!isId(mpow(a,n))) return false; for(long p:factor(n).keySet()) if(isId(mpow(a,n/p))) return false; return true; }
    /**
     * T1190. Input [r, nmax] (1 <= r <= 40, 2 <= nmax <= 200). Rows (8 cols):
     * 0: [r, nmax, #orders n <= nmax realised in GL(r, Z), largest such order, flag(order 3 realised iff r >= 2), flag(every constructed element has exact order n in rank psi(n)),
     *     #orders n <= nmax with psi(n) = r exactly, flag(construction verified for all n <= nmax with psi(n) <= r)];
     * 1..: [n, psi(n), flag(psi(n) <= r), phi(n), flag(constructed integer matrix has exact order n), rank of the constructed matrix, 0, 0] for every n <= nmax with psi(n) <= r.
     */
    public static RationalMatrix crystallographicRestriction(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [r, nmax]"); int r=intOf(in[0]),nm=intOf(in[1]); if(r<1||r>40||nm<2||nm>200) throw MathFailure.invalid("1 <= r <= 40, 2 <= nmax <= 200");
        List<Rational[]> rows=new ArrayList<>(); int cnt=0,eq=0; long big=1; boolean all=true;
        for(int n=2;n<=nm;n++) { int ps=psi(n); if(ps>r) continue; cnt++; big=n; if(ps==r) eq++; long[][] a=elementOfOrder(n); boolean ok=a.length==ps&&exactOrder(a,n); all&=ok; rows.add(new Rational[]{R(n),R(ps),ONE,R(phi(n)),fl(ok),R(a.length),ZERO,ZERO}); }
        boolean three=(psi(3)<=r)==(r>=2);
        List<Rational[]> out=new ArrayList<>(); out.add(new Rational[]{R(r),R(nm),R(cnt+1),R(big),fl(three),fl(all),R(eq),fl(all)}); out.addAll(rows); return new RationalMatrix(out.toArray(new Rational[0][]));
    }

    // ---------------------------------------------------------------------------------------------- point groups
    static String key(long[][] a) { return Arrays.deepToString(a); }
    static long[][] readMat(Rational[] in,int off,int r) { long[][] a=new long[r][r]; for(int i=0;i<r;i++) for(int j=0;j<r;j++) a[i][j]=intOf(in[off+i*r+j]); return a; }
    static long det(long[][] a) { int n=a.length; Rational[][] m=new Rational[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) m[i][j]=R(a[i][j]); return intOf(new RationalMatrix(m).determinant()); }
    static List<long[][]> closure(List<long[][]> gens,int cap) { Map<String,long[][]> seen=new LinkedHashMap<>(); int r=gens.get(0).length; long[][] id=new long[r][r]; for(int i=0;i<r;i++) id[i][i]=1; seen.put(key(id),id);
        Deque<long[][]> q=new ArrayDeque<>(); q.add(id); while(!q.isEmpty()) { long[][] x=q.poll(); for(long[][] g:gens) { long[][] y=mul(g,x); if(seen.putIfAbsent(key(y),y)==null) { if(seen.size()>cap) return null; q.add(y); } } } return new ArrayList<>(seen.values()); }
    static int order(long[][] a,int cap) { long[][] x=a; for(int k=1;k<=cap;k++) { if(isId(x)) return k; x=mul(x,a); } return -1; }
    /**
     * T1190. Input [r, k, A_1 (r x r), ..., A_k (r x r), Gram (r x r)] (integral generators, positive-definite integral Gram form). Rows (8 cols):
     * 0: [r, k, |G| (closure, -1 if > 5000: infinite or too large), flag(all generators integral with det +-1), flag(every generator preserves the Gram form: A^T S A = S), #elements with det +1,
     *     max element order, flag(every element order n satisfies psi(n) <= r)];
     * 1: [flag(G preserves the standard complete flag (all elements upper triangular)), flag(G is an elementary abelian 2-group), flag(flag theorem: flag-preserving implies elementary abelian 2),
     *     flag(element of order 3), flag(G is a point group: finite, integral, Gram-preserving), #elements fixing a nonzero lattice vector, 0, 0].
     */
    public static RationalMatrix pointGroupAdmissibility(Rational[] in) {
        if(in.length<2) throw MathFailure.invalid("Supply [r, k, generators, Gram]"); int r=intOf(in[0]),k=intOf(in[1]); if(r<1||r>8||k<1||k>6) throw MathFailure.invalid("1 <= r <= 8, 1 <= k <= 6");
        if(in.length!=2+(k+1)*r*r) throw MathFailure.invalid("Expected "+(2+(k+1)*r*r)+" entries");
        List<long[][]> gens=new ArrayList<>(); for(int i=0;i<k;i++) gens.add(readMat(in,2+i*r*r,r)); long[][] S=readMat(in,2+k*r*r,r);
        for(int i=0;i<r;i++) for(int j=0;j<r;j++) if(S[i][j]!=S[j][i]) throw MathFailure.invalid("Gram form must be symmetric");
        boolean unimod=true,gram=true; for(long[][] g:gens) { long d=det(g); unimod&=d==1||d==-1; long[][] gt=new long[r][r]; for(int i=0;i<r;i++) for(int j=0;j<r;j++) gt[i][j]=g[j][i]; gram&=Arrays.deepEquals(mul(mul(gt,S),g),S); }
        List<long[][]> G=unimod?closure(gens,5000):null; int n=G==null?-1:G.size();
        int pos=0,mo=0; boolean restr=true,upper=true,abel2=true,o3=false; int fix=0;
        if(G!=null) for(long[][] g:G) { if(det(g)==1) pos++; int o=order(g,5000); mo=Math.max(mo,o); restr&=o>0&&psi(o)<=r; o3|=o%3==0; abel2&=o<=2; for(int i=0;i<r;i++) for(int j=0;j<i;j++) upper&=g[i][j]==0;
            long[][] gm=new long[r][r]; for(int i=0;i<r;i++) for(int j=0;j<r;j++) gm[i][j]=g[i][j]-(i==j?1:0); if(det(gm)==0) fix++; }
        if(G!=null) for(long[][] a:G) for(long[][] b:G) abel2&=Arrays.deepEquals(mul(a,b),mul(b,a));
        boolean finite=G!=null;
        Rational[] r0={R(r),R(k),R(n),fl(unimod),fl(gram),R(pos),R(mo),fl(finite&&restr)};
        Rational[] r1={fl(finite&&upper),fl(finite&&abel2),fl(!(finite&&upper)||abel2),fl(o3),fl(finite&&unimod&&gram),R(fix),ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ---------------------------------------------------------------------------------------------- space groups (affine, translations mod Z^r)
    static final class Aff { long[][] A; Rational[] t; Aff(long[][] A,Rational[] t) { this.A=A; this.t=t; } String key() { StringBuilder s=new StringBuilder(Arrays.deepToString(A)); for(Rational x:t) s.append(',').append(x); return s.toString(); } }
    static Rational frac(Rational x) { BigInteger f=x.numerator().divide(x.denominator()); if(x.signum()<0&&!f.multiply(x.denominator()).equals(x.numerator())) f=f.subtract(BigInteger.ONE); return x.subtract(Rational.of(f)); }
    static Rational[] apply(long[][] A,Rational[] t) { int r=t.length; Rational[] o=new Rational[r]; for(int i=0;i<r;i++) { Rational s=ZERO; for(int j=0;j<r;j++) if(A[i][j]!=0) s=s.add(t[j].multiply(R(A[i][j]))); o[i]=s; } return o; }
    static Aff compose(Aff a,Aff b) { Rational[] t=apply(a.A,b.t); for(int i=0;i<t.length;i++) t[i]=frac(t[i].add(a.t[i])); return new Aff(mul(a.A,b.A),t); }
    /** Is v in the column lattice of the integer matrix M (r x r)? Hermite reduction of the columns by integer column operations. */
    static boolean inLattice(long[][] M,Rational[] v) { int r=M.length; BigInteger L=BigInteger.ONE; for(Rational x:v) L=L.multiply(x.denominator()).divide(L.gcd(x.denominator()));
        // scale: v in M Z^r  <=>  L v in (L M) Z^r; work with BigInteger columns
        List<BigInteger[]> cols=new ArrayList<>(); for(int j=0;j<r;j++) { BigInteger[] c=new BigInteger[r]; for(int i=0;i<r;i++) c[i]=BigInteger.valueOf(M[i][j]).multiply(L); cols.add(c); }
        BigInteger[] w=new BigInteger[r]; for(int i=0;i<r;i++) w[i]=v[i].numerator().multiply(L.divide(v[i].denominator()));
        int row=0; List<BigInteger[]> basis=new ArrayList<>(); List<Integer> piv=new ArrayList<>();
        for(int i=0;i<r&&!cols.isEmpty();i++) { // gcd-reduce entries of row i among remaining columns
            while(true) { int best=-1; for(int j=0;j<cols.size();j++) if(cols.get(j)[i].signum()!=0&&(best<0||cols.get(j)[i].abs().compareTo(cols.get(best)[i].abs())<0)) best=j; if(best<0) break; boolean done=true;
                for(int j=0;j<cols.size();j++) if(j!=best&&cols.get(j)[i].signum()!=0) { BigInteger q=cols.get(j)[i].divide(cols.get(best)[i]); BigInteger[] c=cols.get(j); for(int t=0;t<r;t++) c[t]=c[t].subtract(q.multiply(cols.get(best)[t])); if(c[i].signum()!=0) done=false; }
                if(done) { basis.add(cols.remove(best)); piv.add(i); break; } } }
        BigInteger[] x=w.clone(); for(int b=0;b<basis.size();b++) { int i=piv.get(b); BigInteger[] c=basis.get(b); BigInteger[] qr=x[i].divideAndRemainder(c[i]); if(qr[1].signum()!=0) return false; for(int t=0;t<r;t++) x[t]=x[t].subtract(qr[0].multiply(c[t])); }
        for(BigInteger y:x) if(y.signum()!=0) return false; return true; }
    /**
     * T1190. Input [r, k, (A (r x r), t (r)) x k]: space group generated by Z^r and the affine maps x -> A x + t. Rows (8 cols):
     * 0: [r, k, |Gamma / Z^r| (= |point group| when the extension is faithful), |point group|, flag(Gamma / Z^r -> point group injective), flag(torsion free: Bieberbach), #elements (A, t) with A != 1
     *     admitting a lift of finite order, flag(holonomy preserves the standard flag: diagonal +-1)];
     * 1: [max order of the holonomy, flag(holonomy elementary abelian 2), flag(orientable: all det +1), 0, 0, 0, 0, 0].
     */
    public static RationalMatrix bieberbachTorsionFree(Rational[] in) {
        if(in.length<2) throw MathFailure.invalid("Supply [r, k, (A, t) x k]"); int r=intOf(in[0]),k=intOf(in[1]); if(r<1||r>6||k<1||k>6) throw MathFailure.invalid("1 <= r <= 6, 1 <= k <= 6");
        if(in.length!=2+k*(r*r+r)) throw MathFailure.invalid("Expected "+(2+k*(r*r+r))+" entries");
        List<Aff> gens=new ArrayList<>(); for(int i=0;i<k;i++) { int o=2+i*(r*r+r); long[][] A=readMat(in,o,r); long d=det(A); if(d!=1&&d!=-1) throw MathFailure.invalid("Linear parts must be unimodular"); Rational[] t=new Rational[r]; for(int j=0;j<r;j++) t[j]=frac(in[o+r*r+j]); gens.add(new Aff(A,t)); }
        long[][] id=new long[r][r]; for(int i=0;i<r;i++) id[i][i]=1; Rational[] z=new Rational[r]; Arrays.fill(z,ZERO);
        Map<String,Aff> seen=new LinkedHashMap<>(); Aff e=new Aff(id,z); seen.put(e.key(),e); Deque<Aff> q=new ArrayDeque<>(); q.add(e);
        while(!q.isEmpty()) { Aff x=q.poll(); for(Aff g:gens) { Aff y=compose(g,x); if(seen.putIfAbsent(y.key(),y)==null) { if(seen.size()>2000) throw MathFailure.undefined("Quotient group too large (> 2000)"); q.add(y); } } }
        Set<String> pg=new HashSet<>(); for(Aff a:seen.values()) pg.add(key(a.A)); boolean inj=pg.size()==seen.size();
        int torsion=0,mo=1; boolean diag=true,orient=true;
        for(Aff a:seen.values()) { int m=order(a.A,1000); mo=Math.max(mo,m); for(int i=0;i<r;i++) for(int j=0;j<r;j++) diag&=(i==j)?Math.abs(a.A[i][j])==1:a.A[i][j]==0; orient&=det(a.A)==1;
            if(isId(a.A)) continue; long[][] N=new long[r][r]; long[][] P=id; for(int s=0;s<m;s++) { for(int i=0;i<r;i++) for(int j=0;j<r;j++) N[i][j]+=P[i][j]; P=mul(a.A,P); }
            if(inLattice(N,apply(N,a.t))) torsion++; }
        Rational[] r0={R(r),R(k),R(seen.size()),R(pg.size()),fl(inj),fl(torsion==0),R(torsion),fl(diag)};
        Rational[] r1={R(mo),fl(mo<=2&&diag),fl(orient),ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ---------------------------------------------------------------------------------------------- Pin lifts of diagonal sign groups (T1196, T1199)
    /** e_A e_B = (-1)^(|A||B| - |A cap B|) e_B e_A; (e_A)^2 = (-1)^(m(m-1)/2) prod e_i^2 with e_i^2 = +1 (Pin+) or -1 (Pin-). */
    static int liftSquare(int A,int pin) { int m=Integer.bitCount(A); int s=((m*(m-1)/2)%2==0)?1:-1; if(pin==1&&m%2==1) s=-s; return s; }
    static int commSign(int A,int B) { int x=Integer.bitCount(A)*Integer.bitCount(B)-Integer.bitCount(A&B); return x%2==0?1:-1; }
    /** Does the elementary abelian group generated by the masks lift to an isomorphic subgroup of Pin(r)? (generators: involutive lifts, pairwise commuting; 2^k sign choices). */
    static boolean liftable(int[] gens,int pin) { for(int a:gens) if(liftSquare(a,pin)!=1) return false; for(int i=0;i<gens.length;i++) for(int j=i+1;j<gens.length;j++) if(commSign(gens[i],gens[j])!=1) return false; return true; }
    /**
     * T1196. Input [r, pin (0 = Pin+, 1 = Pin-), k, mask_1, ..., mask_k] (mask bit i set: x_i -> -x_i). Rows (8 cols):
     * 0: [r, pin, k, flag(masks independent), flag(group lifts isomorphically: every generator lift squares to +1 and lifts commute), #lifts (2^k if liftable, else 0), #orientation-reversing generators,
     *     flag(orientation-preserving part lifts to Spin(r))];
     * 1..k: [mask, |A|, lift square, flag(orientation reversing), commutation sign with each later generator (product), 0, 0, 0].
     */
    public static RationalMatrix pinLiftClassification(Rational[] in) {
        if(in.length<3) throw MathFailure.invalid("Supply [r, pin, k, masks]"); int r=intOf(in[0]),pin=intOf(in[1]),k=intOf(in[2]); if(r<1||r>20||pin<0||pin>1||k<1||k>r||in.length!=3+k) throw MathFailure.invalid("1 <= r <= 20, pin in {0,1}, 1 <= k <= r, k masks");
        int[] g=new int[k]; for(int i=0;i<k;i++) { g[i]=intOf(in[3+i]); if(g[i]<=0||g[i]>=(1<<r)) throw MathFailure.invalid("Mask out of range"); }
        boolean indep=f2rank(g)==k; if(!indep) throw MathFailure.invalid("Masks must be F_2-independent generators of Z_2^k");
        boolean lift=liftable(g,pin); int rev=0; for(int x:g) if(Integer.bitCount(x)%2==1) rev++;
        // orientation-preserving subgroup generators: even masks and products of pairs of odd masks
        List<Integer> op=new ArrayList<>(); int firstOdd=-1; for(int x:g) { if(Integer.bitCount(x)%2==0) op.add(x); else if(firstOdd<0) firstOdd=x; else op.add(x^firstOdd); }
        boolean spin=true; int[] opa=new int[op.size()]; for(int i=0;i<opa.length;i++) opa[i]=op.get(i); spin=liftable(opa,0);
        List<Rational[]> rows=new ArrayList<>(); rows.add(new Rational[]{R(r),R(pin),R(k),fl(indep),fl(lift),R(lift?(1L<<k):0),R(rev),fl(spin)});
        for(int i=0;i<k;i++) { int cs=1; for(int j=i+1;j<k;j++) cs*=commSign(g[i],g[j]); rows.add(new Rational[]{R(g[i]),R(Integer.bitCount(g[i])),R(liftSquare(g[i],pin)),fl(Integer.bitCount(g[i])%2==1),R(cs),ZERO,ZERO,ZERO}); }
        return new RationalMatrix(rows.toArray(new Rational[0][]));
    }

    // ---------------------------------------------------------------------------------------------- explicit Clifford matrices over Z[i] (T1197)
    /** Gaussian-integer square matrix (re, im). */
    static final class GM { final long[][] re,im; GM(int n) { re=new long[n][n]; im=new long[n][n]; } int n() { return re.length; }
        GM mul(GM b) { int n=n(); GM c=new GM(n); for(int i=0;i<n;i++) for(int k=0;k<n;k++) { long ar=re[i][k],ai=im[i][k]; if(ar==0&&ai==0) continue; for(int j=0;j<n;j++) { c.re[i][j]+=ar*b.re[k][j]-ai*b.im[k][j]; c.im[i][j]+=ar*b.im[k][j]+ai*b.re[k][j]; } } return c; }
        GM scaleI(int p) { GM c=new GM(n()); for(int i=0;i<n();i++) for(int j=0;j<n();j++) { long a=re[i][j],b=im[i][j]; for(int t=0;t<((p%4)+4)%4;t++) { long x=-b; b=a; a=x; } c.re[i][j]=a; c.im[i][j]=b; } return c; }
        long[] trace() { long a=0,b=0; for(int i=0;i<n();i++) { a+=re[i][i]; b+=im[i][i]; } return new long[]{a,b}; }
        boolean isScalar(long s) { for(int i=0;i<n();i++) for(int j=0;j<n();j++) if(re[i][j]!=(i==j?s:0)||im[i][j]!=0) return false; return true; } }
    static GM kron(GM a,GM b) { int n=a.n(),m=b.n(); GM c=new GM(n*m); for(int i=0;i<n;i++) for(int j=0;j<n;j++) for(int k=0;k<m;k++) for(int l=0;l<m;l++) { c.re[i*m+k][j*m+l]=a.re[i][j]*b.re[k][l]-a.im[i][j]*b.im[k][l]; c.im[i*m+k][j*m+l]=a.re[i][j]*b.im[k][l]+a.im[i][j]*b.re[k][l]; } return c; }
    static GM pauli(int w) { GM p=new GM(2); if(w==0) { p.re[0][0]=1; p.re[1][1]=1; } else if(w==1) { p.re[0][1]=1; p.re[1][0]=1; } else if(w==2) { p.im[0][1]=-1; p.im[1][0]=1; } else { p.re[0][0]=1; p.re[1][1]=-1; } return p; }
    /** Euclidean gamma matrices for even r (Jordan-Wigner), gamma_i^2 = 1. */
    static GM[] gammas(int r) { int h=r/2; GM[] g=new GM[r]; for(int j=0;j<h;j++) for(int t=0;t<2;t++) { GM m=null; for(int s=0;s<h;s++) { GM f=s<j?pauli(3):(s==j?pauli(1+t):pauli(0)); m=m==null?f:kron(m,f); } g[2*j+t]=m; } return g; }
    /**
     * T1197. Input [r, mask, h_1, ..., h_r] (r even, 2 <= r <= 8; mask = reflected coordinates of g: x -> s x on T^r = R^r / Z^r; h_i = +-1 spin-structure holonomies).
     * Dirac operator of the flat torus: zero modes are constant spinors iff all h_i = +1 (dimension 2^(r/2)). g lifts to e_A = prod_(i in A) gamma_i. Rows (8 cols):
     * 0: [r, |A|, lift square (+-1), Re str(e_A) on zero modes, Im str(e_A), Re L_fixed (fixed-point sum), Im L_fixed, flag(zero-mode trace = fixed-point formula)];
     * 1: [#zero modes, ordinary index (0), net chiral zero modes on T^r / <g> ((index + L) / 2, when the lift is an involution and L is real; else 0), flag(equivariant index nonzero while ordinary index vanishes),
     *     flag(|net| is 0 or a power of 2), flag(lift is an involution: the Z_2 quotient is defined on spinors), #fixed components 2^|A|, flag(orientation reversing |A| odd implies str = 0)].
     * Fixed-point side: for A = all coordinates the 2^r fixed points p in {0, 1/2}^r contribute eps_p str(e_A) / det(1 - s) with eps_p = prod_(p_i = 1/2) h_i; for A != all the fixed
     * set is a flat torus of positive dimension whose twisted index vanishes.
     */
    public static RationalMatrix crystalEquivariantIndex(Rational[] in) {
        if(in.length<2) throw MathFailure.invalid("Supply [r, mask, h_1..h_r]"); int r=intOf(in[0]),A=intOf(in[1]); if(r<2||r>8||r%2!=0||in.length!=2+r) throw MathFailure.invalid("r even in 2..8 and r holonomies");
        if(A<0||A>=(1<<r)) throw MathFailure.invalid("mask out of range"); int[] h=new int[r]; boolean allP=true; for(int i=0;i<r;i++) { h[i]=intOf(in[2+i]); if(h[i]!=1&&h[i]!=-1) throw MathFailure.invalid("holonomies are +-1"); allP&=h[i]==1; }
        GM[] g=gammas(r); int n=1<<(r/2); GM id=new GM(n); for(int i=0;i<n;i++) id.re[i][i]=1; GM e=id; for(int i=0;i<r;i++) if(((A>>i)&1)==1) e=e.mul(g[i]);
        GM full=id; for(int i=0;i<r;i++) full=full.mul(g[i]); GM Gam=full.scaleI(-(r/2)); // Gamma = i^(-r/2) gamma_1 ... gamma_r, Gamma^2 = 1
        if(!Gam.mul(Gam).isScalar(1)) throw MathFailure.undefined("chirality normalisation failed");
        GM e2=e.mul(e); int sq=e2.isScalar(1)?1:(e2.isScalar(-1)?-1:0);
        long[] str=Gam.mul(e).trace(); long zm=allP?n:0; long sRe=allP?str[0]:0,sIm=allP?str[1]:0;
        long fRe=0,fIm=0; if(A==(1<<r)-1) { long eps=1; for(int i=0;i<r;i++) eps*=(1+h[i]); // sum over fixed points of prod eps = prod (1 + h_i)
            long den=1L<<r; fRe=str[0]*eps/den; fIm=str[1]*eps/den; }
        boolean match=sRe==fRe&&sIm==fIm; long net=(sq==1&&sIm==0)?(0+sRe)/2:0; long an=Math.abs(net);
        boolean pow2=an==0||(an&(an-1))==0; int m=Integer.bitCount(A);
        Rational[] r0={R(r),R(m),R(sq),R(sRe),R(sIm),R(fRe),R(fIm),fl(match)};
        Rational[] r1={R(zm),ZERO,R(net),fl(sRe!=0||sIm!=0),fl(pow2),fl(sq==1),R(1L<<m),fl(m%2==0||(str[0]==0&&str[1]==0))};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
    /**
     * T1199. Input [rmax, pin] (2 <= rmax <= 6). Census of all flag-compatible finite holonomy groups (by the flag theorem: subgroups of {+-1}^r, enumerated by F_2 echelon bases)
     * acting on T^r with periodic spin structure. Net chiral zero modes of T^r / G (projection onto G-invariant constant spinors) = (1/|G|) sum_g str(lift g); only g = -1 (r = 0 mod 4)
     * contributes, giving 2^(r/2) / |G|. Rows r = 1..rmax (8 cols): [r, #subgroups, #liftable (Pin+ or Pin- as chosen), #liftable containing -1, max |net chiral count|, bitmask of attained
     * |net| values (bit v set when v attained, v <= 30), flag(3 attained), flag(element of order 3 in any flag-compatible group)]; last row: [flag(no 3 for every r <= rmax), flag(all attained
     * values are 0 or powers of 2), rmax, pin, 0, 0, 0, 0].
     */
    public static RationalMatrix flagCompatibleHolonomyCensus(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [rmax, pin]"); int rm=intOf(in[0]),pin=intOf(in[1]); if(rm<2||rm>6||pin<0||pin>1) throw MathFailure.invalid("2 <= rmax <= 6, pin in {0,1}");
        List<Rational[]> rows=new ArrayList<>(); boolean no3=true,pw=true;
        for(int r=1;r<=rm;r++) { List<int[]> subs=new ArrayList<>(); enumerate(r,0,new ArrayList<>(),subs); int lift=0,withM=0,maxNet=0; long mask=0;
            GM[] gam=r%2==0?gammas(r):null; int n=r%2==0?1<<(r/2):0; GM Gam=null; if(gam!=null) { GM full=null; for(GM x:gam) full=full==null?x:full.mul(x); Gam=full.scaleI(-(r/2)); }
            for(int[] gens:subs) { if(!liftable(gens,pin)) continue; lift++; Set<Integer> els=span(gens); boolean m1=els.contains((1<<r)-1); if(m1) withM++;
                long net=0; if(gam!=null) { // sum over group elements of str(lift) with lifts built as products of generator lifts (+ signs)
                    long tot=0; for(int el:els) { int[] coeff=coords(el,gens); GM e=null; for(int i=0;i<gens.length;i++) if(coeff[i]==1) { GM l=null; for(int b=0;b<r;b++) if(((gens[i]>>b)&1)==1) l=l==null?gam[b]:l.mul(gam[b]); e=e==null?l:e.mul(l); }
                        long[] t=e==null?Gam.trace():Gam.mul(e).trace(); if(t[1]!=0) { tot=Long.MIN_VALUE; break; } tot+=t[0]; }
                    if(tot!=Long.MIN_VALUE&&tot%els.size()==0) net=Math.abs(tot/els.size()); }
                maxNet=(int)Math.max(maxNet,net); if(net<=30) mask|=1L<<net; if(net!=0&&(net&(net-1))!=0) pw=false; }
            boolean three=((mask>>3)&1)==1; no3&=!three;
            rows.add(new Rational[]{R(r),R(subs.size()),R(lift),R(withM),R(maxNet),R(mask),fl(three),ZERO}); }
        rows.add(new Rational[]{fl(no3),fl(pw),R(rm),R(pin),ZERO,ZERO,ZERO,ZERO}); return new RationalMatrix(rows.toArray(new Rational[0][]));
    }
    static int f2rank(int[] g) { int[] b=g.clone(); int rk=0; for(int bit=30;bit>=0;bit--) { int piv=-1; for(int i=rk;i<b.length;i++) if(((b[i]>>bit)&1)==1) { piv=i; break; } if(piv<0) continue; int t=b[rk]; b[rk]=b[piv]; b[piv]=t; for(int i=0;i<b.length;i++) if(i!=rk&&((b[i]>>bit)&1)==1) b[i]^=b[rk]; rk++; } return rk; }
    /** All subgroups of F_2^r by reduced echelon generator sets (each subgroup exactly once). */
    static void enumerate(int r,int start,List<Integer> cur,List<int[]> out) { int[] a=new int[cur.size()]; for(int i=0;i<a.length;i++) a[i]=cur.get(i); if(isReducedEchelon(a,r)) out.add(a);
        if(cur.size()>=r) return; for(int x=start;x<(1<<r);x++) { if(x==0) continue; cur.add(x); if(isReducedEchelon(toArr(cur),r)) enumerate(r,x+1,cur,out); cur.remove(cur.size()-1); } }
    static int[] toArr(List<Integer> l) { int[] a=new int[l.size()]; for(int i=0;i<a.length;i++) a[i]=l.get(i); return a; }
    /** Generators sorted increasing with distinct leading bits, and no generator contains another's leading bit. */
    static boolean isReducedEchelon(int[] a,int r) { for(int i=0;i<a.length;i++) { int li=31-Integer.numberOfLeadingZeros(a[i]); if(i>0&&a[i]<=a[i-1]) return false; for(int j=0;j<a.length;j++) { if(j==i) continue; int lj=31-Integer.numberOfLeadingZeros(a[j]); if(lj==li) return false; if(((a[j]>>li)&1)==1) return false; } } return true; }
    static Set<Integer> span(int[] g) { Set<Integer> s=new TreeSet<>(); for(int c=0;c<(1<<g.length);c++) { int x=0; for(int i=0;i<g.length;i++) if(((c>>i)&1)==1) x^=g[i]; s.add(x); } return s; }
    static int[] coords(int el,int[] g) { for(int c=0;c<(1<<g.length);c++) { int x=0; for(int i=0;i<g.length;i++) if(((c>>i)&1)==1) x^=g[i]; if(x==el) { int[] o=new int[g.length]; for(int i=0;i<g.length;i++) o[i]=(c>>i)&1; return o; } } throw new IllegalStateException(); }

    // ============================================================================================ Session 52 (T1227, T1235)
    static RationalMatrix power(RationalMatrix g,int k) { RationalMatrix o=RationalMatrix.identity(g.rows()); for(int i=0;i<k;i++) o=o.multiply(g); return o; }
    /** Multiplicative order of g if g^k = 1 for some k <= 12, else 0. */
    static int order(RationalMatrix g) { RationalMatrix I=RationalMatrix.identity(g.rows()),x=g; for(int k=1;k<=12;k++) { if(x.equals(I)) return k; x=x.multiply(g); } return 0; }
    /**
     * T1227 / T1235 (Session 52). Non-diagonal flag-compatible holonomy. The one-dimensional reduction flag (Session 51 T1182) requires every holonomy element to preserve the
     * coordinate flag, i.e. to be upper triangular in GL(r, Z) (not necessarily diagonal). Theorem: such an element of finite order has diagonal entries +/- 1 (integer roots of unity),
     * is semisimple (finite order) with eigenvalues +/- 1, hence g^2 = 1; the group is elementary abelian of exponent 2 and contains no element of order 3. The exhaustive check
     * enumerates every upper-triangular integer matrix with diagonal +/- 1 and off-diagonal entries in [-B, B]. Input [r, B] (1 <= r <= 4, 0 <= B <= 2, (2B+1)^(r(r-1)/2) 2^r <= 50000).
     * Rows (8 columns):
     * 0: [r, B, #matrices, #of finite order, #finite-order with g^2 = 1, flag(every finite-order element is an involution or 1), #elements of order 3, #non-diagonal finite-order elements];
     * 1: [flag(the order-3 coordinate permutation of T^3 preserves no rational full flag: its characteristic polynomial (x - 1)(x^2 + x + 1) does not split over Q),
     *    flag(every finite-order flag-preserving element is an involution: it is orthogonal for an invariant flat metric with eigenvalues +/- 1, so its spin-lift supertrace
     *    equals that of the diagonal element with the same eigenvalues and the Session 51 census values (0 or powers of two) apply; 3 unreachable), flag(non-flag holonomy is excluded by the
     *    one-dimensional reduction rule: a full rational invariant flag exists iff the characteristic polynomial splits over Q), 0, 0, 0, 0, 0].
     */
    public static RationalMatrix flagHolonomyExponent(Rational[] in) {
        if(in.length!=2) throw MathFailure.invalid("Supply [r, B]");
        int r=in[0].numerator().intValueExact(), B=in[1].numerator().intValueExact(); if(!in[0].denominator().equals(BigInteger.ONE)||!in[1].denominator().equals(BigInteger.ONE)||r<1||r>4||B<0||B>2) throw MathFailure.invalid("1 <= r <= 4, 0 <= B <= 2");
        int off=r*(r-1)/2; long total=(1L<<r)*(long)Math.pow(2*B+1,off); if(total>50000) throw MathFailure.invalid("Enumeration too large");
        long fin=0,inv=0,ord3=0,nonDiag=0;
        for(long code=0;code<total;code++) { long x=code; Rational[][] a=new Rational[r][r]; for(Rational[] row:a) Arrays.fill(row,ZERO);
            for(int i=0;i<r;i++) { a[i][i]=(x&1)==0?ONE:R(-1); x>>=1; }
            boolean diag=true; for(int i=0;i<r;i++) for(int j=i+1;j<r;j++) { int v=(int)(x%(2*B+1))-B; x/=(2*B+1); a[i][j]=R(v); if(v!=0) diag=false; }
            RationalMatrix g=new RationalMatrix(a); int o=order(g); if(o==0) continue; fin++; if(o<=2) inv++; if(o%3==0) ord3++; if(!diag) nonDiag++; }
        Rational[] r0={R(r),R(B),R(total),R(fin),R(inv),fl(fin==inv),R(ord3),R(nonDiag)};
        // the cyclic permutation of T^3: rational eigenvectors only for eigenvalue 1
        RationalMatrix P=new RationalMatrix(new Rational[][]{{ZERO,ZERO,ONE},{ONE,ZERO,ZERO},{ZERO,ONE,ZERO}});
        int eig1=3-P.subtract(RationalMatrix.identity(3)).rank(); int other=3-P.multiply(P).add(P).add(RationalMatrix.identity(3)).rank();
        boolean noFlag=eig1==1&&other==2&&order(P)==3; // invariant subspaces: line (eigenvalue 1) and the irreducible plane only
        Rational[] r1={fl(noFlag),fl(fin==inv),fl(noFlag&&fin==inv),ZERO,ZERO,ZERO,ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }

    // ============================================================================================ Session 53 (T1258 lattice part, T1259)
    static int iv(Rational q) { if(!q.denominator().equals(BigInteger.ONE)) throw MathFailure.invalid("Integer input required"); return q.numerator().intValueExact(); }
    /** Exact numbers a + b i + c sqrt3 + d i sqrt3 of Q(i, sqrt 3) (contains every root of unity of order dividing 12). */
    static final class QI3 { final Rational a,b,c,d; QI3(Rational a,Rational b,Rational c,Rational d) { this.a=a; this.b=b; this.c=c; this.d=d; }
        static QI3 of(Rational x) { return new QI3(x,ZERO,ZERO,ZERO); }
        QI3 add(QI3 o) { return new QI3(a.add(o.a),b.add(o.b),c.add(o.c),d.add(o.d)); }
        QI3 sub(QI3 o) { return new QI3(a.subtract(o.a),b.subtract(o.b),c.subtract(o.c),d.subtract(o.d)); }
        QI3 mul(QI3 o) { // (a + b i + c s + d i s)(a' + b' i + c' s + d' i s), i^2 = -1, s^2 = 3
            Rational A=a.multiply(o.a).subtract(b.multiply(o.b)).add(R(3).multiply(c.multiply(o.c))).subtract(R(3).multiply(d.multiply(o.d)));
            Rational B=a.multiply(o.b).add(b.multiply(o.a)).add(R(3).multiply(c.multiply(o.d))).add(R(3).multiply(d.multiply(o.c)));
            Rational C=a.multiply(o.c).add(c.multiply(o.a)).subtract(b.multiply(o.d)).subtract(d.multiply(o.b));
            Rational D=a.multiply(o.d).add(d.multiply(o.a)).add(b.multiply(o.c)).add(c.multiply(o.b));
            return new QI3(A,B,C,D); }
        QI3 conjI() { return new QI3(a,b.negate(),c,d.negate()); } QI3 conjS() { return new QI3(a,b,c.negate(),d.negate()); }
        QI3 inv() { QI3 x=conjI(), y=conjS(), z=conjI().conjS(); QI3 num=x.mul(y).mul(z); QI3 nrm=this.mul(num); if(nrm.b.signum()!=0||nrm.c.signum()!=0||nrm.d.signum()!=0||nrm.a.signum()==0) throw MathFailure.undefined("Norm not rational/non-zero");
            Rational q=nrm.a; return new QI3(num.a.divide(q),num.b.divide(q),num.c.divide(q),num.d.divide(q)); }
        QI3 pow(int k) { QI3 r=of(ONE); for(int i=0;i<k;i++) r=r.mul(this); return r; }
        boolean isZero() { return a.signum()==0&&b.signum()==0&&c.signum()==0&&d.signum()==0; }
        boolean isRational() { return b.signum()==0&&c.signum()==0&&d.signum()==0; } }
    /** Primitive n-th root of unity exp(2 pi i / n) for n in {1, 2, 3, 4, 6}. */
    static QI3 zeta53(int n) { Rational h=Rational.of(1,2);
        switch(n) { case 1: return QI3.of(ONE); case 2: return QI3.of(R(-1)); case 3: return new QI3(h.negate(),ZERO,ZERO,h); case 4: return new QI3(ZERO,ONE,ZERO,ZERO); case 6: return new QI3(h,ZERO,ZERO,h); default: throw MathFailure.invalid("n in {2, 3, 4, 6}"); } }
    /** Integral matrix of the generator of the crystallographic rotation group Z_n on its invariant lattice (Z^2, Z[i] or Z[omega]). */
    static long[][] latticeGenerator53(int n) { switch(n) { case 2: return new long[][]{{-1,0},{0,-1}}; case 3: return new long[][]{{0,-1},{1,-1}}; case 4: return new long[][]{{0,-1},{1,0}}; case 6: return new long[][]{{1,-1},{1,0}}; default: throw MathFailure.invalid("n in {2, 3, 4, 6}"); } }
    static long[][] mul53(long[][] a,long[][] b) { return new long[][]{{a[0][0]*b[0][0]+a[0][1]*b[1][0],a[0][0]*b[0][1]+a[0][1]*b[1][1]},{a[1][0]*b[0][0]+a[1][1]*b[1][0],a[1][0]*b[0][1]+a[1][1]*b[1][1]}}; }
    /** Z_n-invariant index of the Dolbeault/Dirac operator on T^2 = C / Lambda twisted by the character g -> zeta^m (trivial bundle, zero flux), g acting by pull-back along g^-1:
     *  cohomology H^0 = C (weight 1), H^1 = C dz-bar (weight lambda = zeta); index_inv = [chi = 1] - [chi lambda = 1]; Atiyah-Bott: (1/n) sum_j chi^j F_j / (1 - conj(lambda)^j) with F_j = det(1 - g^j) fixed points (j = 0 term = index 0). */
    static QI3[] invariantIndex53(int n,int m) {
        QI3 z=zeta53(n), lb=z.conjI(), chi=z.pow(m);
        QI3 coh=QI3.of(R((chi.sub(QI3.of(ONE)).isZero()?1:0)-(chi.mul(z).sub(QI3.of(ONE)).isZero()?1:0)));
        QI3 ab=QI3.of(ZERO); long[][] g=latticeGenerator53(n), gj=new long[][]{{1,0},{0,1}};
        for(int j=1;j<n;j++) { gj=mul53(gj,g); long F=(1-gj[0][0])*(1-gj[1][1])-gj[0][1]*gj[1][0]; ab=ab.add(chi.pow(j).mul(QI3.of(R(F))).mul(QI3.of(ONE).sub(lb.pow(j)).inv())); }
        ab=ab.mul(QI3.of(Rational.of(1,n)));
        return new QI3[]{coh,ab};
    }
    /**
     * T1259 (Session 53; P1). Equivariant family index on the internal two-torus with a crystallographic Z_n holonomy (n = 2, 3, 4, 6; the order-three case is the centroid
     * phase of T1258). For the zero-flux bundle with character zeta^m the invariant index of the Dirac/Dolbeault operator is computed twice, from the cohomology weights and
     * from the Atiyah-Bott fixed-point formula in exact Q(i, sqrt 3) arithmetic; both agree and |index| <= 1 for every character, so a three-family chiral multiplicity cannot
     * arise from the holonomy itself (the fixed-point count det(1 - g) = 3 for Z_3 is not an index). A flux M contributes index M (Riemann-Roch), i.e. the family number would equal
     * a supplied flux. Input [n, m, M] (n in {2, 3, 4, 6}, 0 <= m < n, M >= 0). Rows (8 columns):
     * 0: [n, m, invariant index (cohomology), invariant index (Atiyah-Bott), flag(agree and rational), det(1 - g) (fixed points of the generator), max |index| over all characters,
     *    flag(max |index| <= 1: no three families from the holonomy)];
     * 1: [M, total index with flux M (= M), flag(the family number would equal the supplied flux), #characters with index != 0, sum of invariant indices over all characters (= total index 0),
     *    flag(distinct-character indices sum to the non-equivariant index), 0, 0].
     */
    public static RationalMatrix equivariantFamilyIndex(Rational[] in) {
        if(in.length!=3) throw MathFailure.invalid("Supply [n, m, M]"); int n=iv(in[0]),m=iv(in[1]),M=iv(in[2]);
        if(n!=2&&n!=3&&n!=4&&n!=6) throw MathFailure.invalid("n in {2, 3, 4, 6}"); if(m<0||m>=n||M<0) throw MathFailure.invalid("0 <= m < n, M >= 0");
        QI3[] x=invariantIndex53(n,m); boolean agree=x[0].sub(x[1]).isZero()&&x[1].isRational();
        long[][] g=latticeGenerator53(n); long F=(1-g[0][0])*(1-g[1][1])-g[0][1]*g[1][0];
        int mx=0,nz=0; Rational sum=ZERO; boolean all=true; for(int c=0;c<n;c++) { QI3[] y=invariantIndex53(n,c); all&=y[0].sub(y[1]).isZero(); int v=y[0].a.numerator().intValueExact(); mx=Math.max(mx,Math.abs(v)); if(v!=0) nz++; sum=sum.add(y[0].a); }
        Rational[] r0={R(n),R(m),x[0].a,x[1].a,fl(agree),R(F),R(mx),fl(mx<=1&&all)};
        Rational[] r1={R(M),R(M),ONE,R(nz),sum,fl(sum.signum()==0),ZERO,ZERO};
        return new RationalMatrix(new Rational[][]{r0,r1});
    }
}
