package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.numbers.Rational;

import java.math.BigInteger;
import java.util.*;

/**
 * Session 68 Block B (T2631-T2660) and the Block A scenario matrix (T2626-T2627). Native operations registered as {@code CCDRFinitePath.*-68}:
 * Whitney-form discrete exterior calculus on CDT simplices and on the Kuhn 4-torus, shape-regular refinement of the 3-sphere and of CDT 4-simplices,
 * the positivity/entropy trajectory analysis of the stacked M1 transfer matrix and the X1a/X2/X3 scenario matrix of first-order responses.
 * Exact rational arithmetic is used wherever the claim is exact; double values (rounded to 13 significant digits) appear only in NUMERICAL rows.
 * No Standard-Model number is an input of any computation here.
 */
public final class Session68Derivation {
    private Session68Derivation() { }
    static final Rational ZERO=Rational.ZERO, ONE=Rational.ONE;
    static Rational R(long v) { return Rational.of(v); }
    static Rational Q(long a,long b) { return Rational.of(a,b); }
    static Rational fl(boolean b) { return b?ONE:ZERO; }
    static Rational[] row(Rational... r) { return Session60P1Derivation.row(r); }
    static RationalMatrix rows(List<Rational[]> r) { return Session60P1Derivation.rows(r); }
    static RationalMatrix memo(String op,Rational[] in,java.util.function.Supplier<RationalMatrix> f) { return Session60P1Derivation.memo(op,in,f); }
    static int intIn(Rational r,int lo,int hi,String n) { return Session63Derivation.intIn(r,lo,hi,n); }
    static double dbl(Rational r) { return Session67Part2Derivation.dbl(r); }
    static Rational dec(double x) { return Session67Part2Derivation.dec(x); }
    static int[] inertia(Rational[][] a) { return Session66Derivation.ldlInertia(new RationalMatrix(a)); }
    static Rational[][] zeros(int r,int c) { Rational[][] o=new Rational[r][c]; for(Rational[] x:o) Arrays.fill(x,ZERO); return o; }
    static long fact(int k) { long f=1; for(int i=2;i<=k;i++) f*=i; return f; }

    // ============================================================================================ dense double linear algebra (NUMERICAL rows only)
    /** Eigenvalues (ascending) of a real symmetric matrix: Householder tridiagonalisation followed by implicit QL. */
    static double[] eigvals(double[][] a0) { int n=a0.length; if(n==0) return new double[0]; double[][] a=new double[n][]; for(int i=0;i<n;i++) a[i]=a0[i].clone();
        double[] d=new double[n], e=new double[n];
        for(int i=n-1;i>0;i--) { int l=i-1; double h=0, scale=0;
            if(l>0) { for(int k=0;k<=l;k++) scale+=Math.abs(a[i][k]);
                if(scale==0) e[i]=a[i][l];
                else { for(int k=0;k<=l;k++) { a[i][k]/=scale; h+=a[i][k]*a[i][k]; } double f=a[i][l]; double g=f>=0?-Math.sqrt(h):Math.sqrt(h); e[i]=scale*g; h-=f*g; a[i][l]=f-g; f=0;
                    for(int j=0;j<=l;j++) { g=0; for(int k=0;k<=j;k++) g+=a[j][k]*a[i][k]; for(int k=j+1;k<=l;k++) g+=a[k][j]*a[i][k]; e[j]=g/h; f+=e[j]*a[i][j]; }
                    double hh=f/(h+h); for(int j=0;j<=l;j++) { f=a[i][j]; e[j]=g=e[j]-hh*f; for(int k=0;k<=j;k++) a[j][k]-=(f*e[k]+g*a[i][k]); } } }
            else e[i]=a[i][l]; }
        for(int i=0;i<n;i++) d[i]=a[i][i];
        for(int i=1;i<n;i++) e[i-1]=e[i]; e[n-1]=0;
        for(int l=0;l<n;l++) { int iter=0, m;
            do { for(m=l;m<n-1;m++) { double dd=Math.abs(d[m])+Math.abs(d[m+1]); if(Math.abs(e[m])<=1e-15*dd) break; }
                if(m!=l) { if(iter++==200) throw MathFailure.undefined("QL iteration did not converge");
                    double g=(d[l+1]-d[l])/(2*e[l]); double r=Math.hypot(g,1); g=d[m]-d[l]+e[l]/(g+Math.copySign(r,g)); double s=1, c=1, p=0; int i; boolean under=false;
                    for(i=m-1;i>=l;i--) { double f=s*e[i], b=c*e[i]; r=Math.hypot(f,g); e[i+1]=r; if(r==0) { d[i+1]-=p; e[m]=0; under=true; break; } s=f/r; c=g/r; g=d[i+1]-p; r=(d[i]-g)*s+2*c*b; p=s*r; d[i+1]=g+p; g=c*r-b; }
                    if(under) continue; d[l]-=p; e[l]=g; e[m]=0; } } while(m!=l); }
        Arrays.sort(d); return d; }
    /** Lower Cholesky factor, or null when the matrix is not numerically positive definite. */
    static double[][] chol(double[][] m) { int n=m.length; double[][] L=new double[n][n];
        for(int i=0;i<n;i++) for(int j=0;j<=i;j++) { double s=m[i][j]; for(int k=0;k<j;k++) s-=L[i][k]*L[j][k]; if(i==j) { if(s<=0) return null; L[i][i]=Math.sqrt(s); } else L[i][j]=s/L[j][j]; }
        return L; }
    /** Generalised eigenvalues of A u = lambda M u (A symmetric, M symmetric positive definite). */
    static double[] geneig(double[][] A,double[][] M) { int n=A.length; double[][] L=chol(M); if(L==null) throw MathFailure.undefined("mass matrix not positive definite");
        double[][] X=new double[n][n]; // X = L^-1 A
        for(int c=0;c<n;c++) for(int i=0;i<n;i++) { double s=A[i][c]; for(int k=0;k<i;k++) s-=L[i][k]*X[k][c]; X[i][c]=s/L[i][i]; }
        double[][] C=new double[n][n]; // C = X L^-T = (L^-1 X^T)^T
        for(int c=0;c<n;c++) for(int i=0;i<n;i++) { double s=X[c][i]; for(int k=0;k<i;k++) s-=L[i][k]*C[c][k]; C[c][i]=s/L[i][i]; }
        for(int i=0;i<n;i++) for(int j=0;j<i;j++) { double v=(C[i][j]+C[j][i])/2; C[i][j]=v; C[j][i]=v; }
        return eigvals(C); }
    /** Hermitian generalised problem given as real and imaginary parts, via the real 2n embedding (each eigenvalue appears twice; one copy is returned). */
    static double[] geneigH(double[][] Ar,double[][] Ai,double[][] Mr,double[][] Mi) { int n=Ar.length; double[][] A=new double[2*n][2*n], M=new double[2*n][2*n];
        for(int i=0;i<n;i++) for(int j=0;j<n;j++) { A[i][j]=Ar[i][j]; A[i+n][j+n]=Ar[i][j]; A[i][j+n]=-Ai[i][j]; A[i+n][j]=Ai[i][j]; M[i][j]=Mr[i][j]; M[i+n][j+n]=Mr[i][j]; M[i][j+n]=-Mi[i][j]; M[i+n][j]=Mi[i][j]; }
        double[] e=geneig(A,M); double[] o=new double[n]; for(int i=0;i<n;i++) o[i]=e[2*i]; return o; }
    static double[][] toD(Rational[][] a) { double[][] d=new double[a.length][a.length==0?0:a[0].length]; for(int i=0;i<a.length;i++) for(int j=0;j<a[i].length;j++) d[i][j]=dbl(a[i][j]); return d; }
    static double[][] mul(double[][] a,double[][] b) { int n=a.length, m=b[0].length, k=b.length; double[][] o=new double[n][m]; for(int i=0;i<n;i++) for(int t=0;t<k;t++) { double x=a[i][t]; if(x==0) continue; for(int j=0;j<m;j++) o[i][j]+=x*b[t][j]; } return o; }
    static double[][] tr(double[][] a) { int n=a.length, m=a[0].length; double[][] o=new double[m][n]; for(int i=0;i<n;i++) for(int j=0;j<m;j++) o[j][i]=a[i][j]; return o; }
    static double[][] add(double[][] a,double[][] b,double s) { int n=a.length, m=a[0].length; double[][] o=new double[n][m]; for(int i=0;i<n;i++) for(int j=0;j<m;j++) o[i][j]=a[i][j]+s*b[i][j]; return o; }

    // ============================================================================================ Whitney forms on a simplex
    /** Edge Gram G_ij = (l_0i + l_0j - l_ij)/2 (i, j = 1..n) from squared edge lengths. */
    static Rational[][] gramFromLengths(Rational[][] l) { int n=l.length-1; Rational[][] G=new Rational[n][n]; Rational h=Q(1,2);
        for(int i=1;i<=n;i++) for(int j=1;j<=n;j++) G[i-1][j-1]=l[0][i].add(l[0][j]).subtract(l[i][j]).multiply(h); return G; }
    /** Gradient Gram C_ab = &lt;grad lambda_a, grad lambda_b&gt; (a, b = 0..n) from the edge Gram (exact inverse). */
    static Rational[][] gradGram(Rational[][] G) { int n=G.length; RationalMatrix Gi=new RationalMatrix(G).inverse(); Rational[][] C=zeros(n+1,n+1);
        for(int i=1;i<=n;i++) for(int j=1;j<=n;j++) C[i][j]=Gi.get(i-1,j-1);
        Rational all=ZERO; for(int j=1;j<=n;j++) { Rational s=ZERO; for(int i=1;i<=n;i++) s=s.subtract(Gi.get(i-1,j-1)); C[0][j]=s; C[j][0]=s; all=all.subtract(s); }
        C[0][0]=all; return C; }
    static List<int[]> subsets(int n,int size) { List<int[]> o=new ArrayList<>(); for(int mask=0;mask<(1<<n);mask++) if(Integer.bitCount(mask)==size) { int[] s=new int[size]; int p=0; for(int i=0;i<n;i++) if((mask>>i&1)!=0) s[p++]=i; o.add(s); }
        o.sort((x,y)->{ for(int i=0;i<x.length;i++) if(x[i]!=y[i]) return Integer.compare(x[i],y[i]); return 0; }); return o; }
    static int[] drop(int[] s,int r) { int[] o=new int[s.length-1]; int p=0; for(int i=0;i<s.length;i++) if(i!=r) o[p++]=s[i]; return o; }
    static Rational detSub(Rational[][] C,int[] r,int[] c) { int k=r.length; if(k==0) return ONE; Rational[][] a=new Rational[k][k]; for(int i=0;i<k;i++) for(int j=0;j<k;j++) a[i][j]=C[r[i]][c[j]];
        if(k==1) return a[0][0]; return new RationalMatrix(a).determinant(); }
    /** Normalised local Whitney mass matrix M_k / vol on an n-simplex with gradient Gram C (rows: k-faces in lexicographic position order). */
    static Rational[][] whitneyLocal(Rational[][] C,int k) { int n=C.length-1; List<int[]> F=subsets(n+1,k+1); int N=F.size(); Rational[][] M=zeros(N,N); Rational fk2=R(fact(k)*fact(k)), den=R((long)(n+1)*(n+2));
        for(int a=0;a<N;a++) for(int b=a;b<N;b++) { int[] sa=F.get(a), sb=F.get(b); Rational s=ZERO;
            for(int r=0;r<=k;r++) for(int q=0;q<=k;q++) { Rational I=(sa[r]==sb[q]?R(2):ONE).divide(den); Rational d=detSub(C,drop(sa,r),drop(sb,q)); Rational t=I.multiply(d); s=((r+q)%2==0)?s.add(t):s.subtract(t); }
            M[a][b]=fk2.multiply(s); M[b][a]=M[a][b]; }
        return M; }
    /** Squared lengths of a CDT (4,1) or (3,2) simplex: vertex i at time slot t_i, same slot 1, different slot tau. */
    static Rational[][] cdtLengths(int[] slot,Rational tau) { int n=slot.length; Rational[][] l=zeros(n,n); for(int i=0;i<n;i++) for(int j=0;j<n;j++) if(i!=j) l[i][j]=slot[i]==slot[j]?ONE:tau; return l; }
    static final int[] S41={0,0,0,0,1}, S32={0,0,0,1,1};

    // ============================================================================================ simplicial complexes with Whitney assembly
    static final class WC {
        final List<int[]> tops=new ArrayList<>(); final List<Rational[][]> grads=new ArrayList<>(); final List<Integer> cls=new ArrayList<>();
        final List<List<int[]>> faces=new ArrayList<>(); final List<Map<String,Integer>> index=new ArrayList<>(); int dim=4;
        void add(int[] ordered,Rational[][] C,int c) { tops.add(ordered); grads.add(C); cls.add(c); }
        void build() { for(int k=0;k<=dim;k++) { faces.add(new ArrayList<>()); index.add(new HashMap<>()); }
            for(int[] s:tops) for(int k=0;k<=dim;k++) for(int[] pos:subsets(dim+1,k+1)) { int[] f=new int[k+1]; for(int i=0;i<=k;i++) f[i]=s[pos[i]]; Arrays.sort(f); String key=Arrays.toString(f); if(!index.get(k).containsKey(key)) { index.get(k).put(key,faces.get(k).size()); faces.get(k).add(f); } } }
        int count(int k) { return faces.get(k).size(); }
        /** Coboundary d_k: C^k -&gt; C^{k+1} entries {row (k+1)-face, column k-face, sign}. */
        List<int[]> cob(int k) { List<int[]> e=new ArrayList<>(); for(int j=0;j<count(k+1);j++) { int[] s=faces.get(k+1).get(j); for(int i=0;i<s.length;i++) e.add(new int[]{j,index.get(k).get(Arrays.toString(drop(s,i))),i%2==0?1:-1}); } return e; }
        /** Assembled normalised mass matrix of degree k restricted to volume class c (sum of vol-normalised local matrices; the class volume factor is applied by the caller). */
        Rational[][] mass(int k,int c) { int N=count(k); Rational[][] M=zeros(N,N); List<int[]> F=subsets(dim+1,k+1);
            for(int t=0;t<tops.size();t++) { if(cls.get(t)!=c) continue; int[] s=tops.get(t); Rational[][] loc=whitneyLocal(grads.get(t),k); int[] gi=new int[F.size()], sg=new int[F.size()];
                for(int a=0;a<F.size();a++) { int[] pos=F.get(a); int[] f=new int[k+1]; for(int i=0;i<=k;i++) f[i]=s[pos[i]]; sg[a]=perm(f); Arrays.sort(f); gi[a]=index.get(k).get(Arrays.toString(f)); }
                for(int a=0;a<F.size();a++) for(int b=0;b<F.size();b++) { Rational v=loc[a][b]; if(v.signum()==0) continue; M[gi[a]][gi[b]]=sg[a]*sg[b]>0?M[gi[a]][gi[b]].add(v):M[gi[a]][gi[b]].subtract(v); } }
            return M; }
    }
    /** Sign of the permutation sorting f. */
    static int perm(int[] f) { int s=1; for(int i=0;i<f.length;i++) for(int j=i+1;j<f.length;j++) if(f[i]>f[j]) s=-s; return s; }
    static double[][] cobD(WC w,int k) { double[][] d=new double[w.count(k+1)][w.count(k)]; for(int[] e:w.cob(k)) d[e[0]][e[1]]+=e[2]; return d; }
    static Rational[][] cobR(WC w,int k) { Rational[][] d=zeros(w.count(k+1),w.count(k)); for(int[] e:w.cob(k)) d[e[0]][e[1]]=d[e[0]][e[1]].add(R(e[2])); return d; }
    /** d_{k+1} d_k = 0 exactly (integer entries). */
    static boolean ddZero(WC w,int k) { Map<Long,Integer> acc=new HashMap<>(); Map<Integer,List<int[]>> byRow=new HashMap<>(); for(int[] e:w.cob(k)) byRow.computeIfAbsent(e[0],z->new ArrayList<>()).add(e);
        for(int[] e:w.cob(k+1)) { List<int[]> l=byRow.get(e[1]); if(l==null) continue; for(int[] f:l) acc.merge((long)e[0]*1000000L+f[1],e[2]*f[2],Integer::sum); }
        for(int v:acc.values()) if(v!=0) return false; return true; }
    /** Betti numbers over GF(2) via the Session-63 bitset rank (independent of the Whitney assembly). */
    static int[] betti2(WC w) { List<int[]> tops=new ArrayList<>(); for(int[] s:w.tops) { int[] c=s.clone(); Arrays.sort(c); tops.add(c); } Session63Derivation.Cx cx=new Session63Derivation.Cx(tops);
        int[] r=new int[6]; for(int k=1;k<=4;k++) r[k]=cx.rank2(k,Collections.<String>emptySet()); int[] b=new int[5]; for(int k=0;k<=4;k++) b[k]=cx.count(k)-r[k]-r[k+1]; return b; }

    /** Kuhn (Freudenthal) triangulation of the 4-torus Z_L^4 (L &gt;= 3; L = 2 is not a simplicial complex): 24 L^4 simplices in chain order, flat metric h = 1. */
    static WC kuhn(int L) { WC w=new WC(); Rational[][] G=zeros(4,4); for(int i=0;i<4;i++) for(int j=0;j<4;j++) G[i][j]=R(Math.min(i,j)+1); Rational[][] C=gradGram(G);
        for(int x=0;x<L*L*L*L;x++) for(int[] p:perms4()) { int[] c=coords(x,L); int[] s=new int[5]; s[0]=id(c,L); for(int a=0;a<4;a++) { c[p[a]]=(c[p[a]]+1)%L; s[a+1]=id(c,L); } w.add(s,C,0); }
        w.build(); return w; }
    static int[] coords(int x,int L) { return new int[]{x%L,(x/L)%L,(x/(L*L))%L,x/(L*L*L)}; }
    static int id(int[] c,int L) { return c[0]+L*(c[1]+L*(c[2]+L*c[3])); }
    static List<int[]> perms4() { List<int[]> o=new ArrayList<>(); permute(new int[]{0,1,2,3},0,o); return o; }
    static void permute(int[] a,int k,List<int[]> o) { if(k==a.length) { o.add(a.clone()); return; } for(int i=k;i<a.length;i++) { int t=a[k]; a[k]=a[i]; a[i]=t; permute(a,k+1,o); t=a[k]; a[k]=a[i]; a[i]=t; } }

    /** CDT configuration (T, m) of the Session-65 extended ensemble (first configuration); class 0 = (4,1), 1 = (3,2); time slot = gid / 64. */
    static WC cdt(int T,int m,Rational tau) { List<Session65Derivation.XConfig> cs=Session65Derivation.xconfigurations(T,m,200,new int[1]); if(cs.isEmpty()) throw MathFailure.undefined("no configuration");
        WC w=new WC(); Rational[][] C41=null, C32=null;
        for(int[] s0:Session65Derivation.xbuild(cs.get(0))) { int[] s=s0.clone(); Arrays.sort(s); int tmin=Integer.MAX_VALUE; Set<Integer> ts=new TreeSet<>(); for(int v:s) ts.add(v/64);
            if(ts.size()!=2) throw MathFailure.undefined("not foliated"); Iterator<Integer> it=ts.iterator(); int a=it.next(), b=it.next(); int lo=(b-a==1)?a:b; // periodic: slot pair {lo, lo+1 mod T}
            int nlo=0; for(int v:s) if(v/64==lo) nlo++; int[] ord=new int[5]; int p=0; for(int v:s) if(v/64==lo) ord[p++]=v; for(int v:s) if(v/64!=lo) ord[p++]=v;
            boolean is41=nlo==4||nlo==1; int[] slot=new int[5]; for(int i=0;i<5;i++) slot[i]=ord[i]/64==lo?0:1;
            Rational[][] C=gradGram(gramFromLengths(cdtLengths(slot,tau))); w.add(ord,C,is41?0:1); }
        w.build(); return w; }

    // ============================================================================================ CCDRFinitePath.whitney-forms-68
    /**
     * ({@code CCDRFinitePath.whitney-forms-68}, T2631-T2640, T2656). Modes: [0, alpha, wick] single-simplex Whitney mass inertia k = 0..4 for (4,1) and (3,2)
     * (rows: [alpha, wick, det G41, det G32, residuals vs tau/2 - 3/16 and 3 tau/4 - 7/16, flag(Euclidean)], per class [#positive k = 0..4, flag(all PD), class],
     * [#negative k = 0..4], [M0_00, M0_01, tr M1, M1_00, M1_01, C_00, C_01, C_44]; Euclidean alpha &lt;= 7/12 rejected with the exact det G32 reason);
     * [1, alpha] X3 boundary report; [2, L] Kuhn T^4 f-vector, flag(d o d = 0), Euler characteristic, GF(2) Betti; [3] exact P1 lambda_1 symbols (consistent,
     * multiplicity, lumped, multiplicity) for L = 3, 4, 6 plus NUMERICAL doublings L = 6..48 with observed order and Richardson value (continuum 4 pi^2);
     * [4, L] Fourier-block Whitney 1-form Hodge Laplacian [L, #harmonic, lambda_1, multiplicity, lambda_1 / 4 pi^2]; [5, T, m, alpha] CDT configuration
     * (f-vector, Betti, n41/n32, exact PD certificates, NUMERICAL lambda_1 Whitney / lumped / graph, harmonic 1-forms, 1-form lambda_1, volume); [6, L] KD taste data
     * (zero modes at theta = 0, splitting at theta = 2 pi e_1 / L).
     */
    public static RationalMatrix whitneyForms68(Rational[] in) { return memo("whitneyForms68",in,()->whitneyForms68Impl(in)); }
    static RationalMatrix whitneyForms68Impl(Rational[] in) {
        if(in.length<1) throw MathFailure.invalid("Supply [mode, ...]"); int mode=intIn(in[0],0,6,"mode"); List<Rational[]> out=new ArrayList<>();
        switch(mode) {
            case 0: { // [0, alpha, euclidean(1)/lorentzian(0)]: single-simplex Whitney mass matrices
                if(in.length!=3) throw MathFailure.invalid("Supply [0, alpha, wick]"); Rational a=in[1]; int wick=intIn(in[2],0,1,"wick"); if(a.signum()<=0) throw MathFailure.invalid("alpha must be positive");
                Rational tau=wick==1?a:a.negate(); Rational d41=new RationalMatrix(gramFromLengths(cdtLengths(S41,tau))).determinant(), d32=new RationalMatrix(gramFromLengths(cdtLengths(S32,tau))).determinant();
                if(wick==1&&a.compareTo(Q(7,12))<=0) throw MathFailure.invalid("X3 Euclidean Gram inadmissible: det G32 = 3 alpha/4 - 7/16 = "+d32+" <= 0 for alpha <= 7/12");
                out.add(row(a,R(wick),d41,d32,d41.subtract(tau.multiply(Q(1,2))).add(Q(3,16)),d32.subtract(tau.multiply(Q(3,4))).add(Q(7,16)),fl(wick==1),ZERO));
                for(int[] S:new int[][]{S41,S32}) { Rational[][] C=gradGram(gramFromLengths(cdtLengths(S,tau)));
                    Rational[] r=new Rational[8]; Arrays.fill(r,ZERO); Rational[] r2=new Rational[8]; Arrays.fill(r2,ZERO); boolean allPD=true;
                    for(int k=0;k<=4;k++) { Rational[][] M=whitneyLocal(C,k); int[] ie=inertia(M); r[k]=R(ie[0]); r2[k]=R(ie[1]); allPD&=ie[1]==0&&ie[2]==0; }
                    r[5]=fl(allPD); r[6]=R(S==S41?41:32); out.add(r); out.add(r2);
                    Rational[][] M1=whitneyLocal(C,1); Rational tr=ZERO; for(int i=0;i<M1.length;i++) tr=tr.add(M1[i][i]); Rational[][] M0=whitneyLocal(C,0);
                    out.add(row(M0[0][0],M0[0][1],tr,M1[0][0],M1[0][1],C[0][0],C[0][1],C[4][4])); }
                break; }
            case 1: { // [1, alpha]: X3 boundary report
                if(in.length!=2) throw MathFailure.invalid("Supply [1, alpha]"); Rational a=in[1];
                RationalMatrix G41=new RationalMatrix(gramFromLengths(cdtLengths(S41,a))), G32=new RationalMatrix(gramFromLengths(cdtLengths(S32,a)));
                int[] i41=inertia(toArr(G41)), i32=inertia(toArr(G32));
                out.add(row(a,G41.determinant(),G32.determinant(),R(G41.rank()),R(G32.rank()),R(i32[0]),R(i32[1]),R(i32[2])));
                out.add(row(R(i41[0]),R(i41[1]),R(i41[2]),fl(a.compareTo(Q(7,12))>0),fl(a.equals(Q(7,12))&&G32.rank()==3),ZERO,ZERO,ZERO));
                break; }
            case 2: { // [2, L]: Kuhn T^4 complex
                if(in.length!=2) throw MathFailure.invalid("Supply [2, L]"); int L=intIn(in[1],3,4,"L"); WC w=kuhn(L); int[] b=betti2(w);
                boolean dd=true; for(int k=0;k<3;k++) dd&=ddZero(w,k); int chi=0; for(int k=0;k<=4;k++) chi+=(k%2==0?1:-1)*w.count(k);
                out.add(row(R(L),R(w.count(0)),R(w.count(1)),R(w.count(2)),R(w.count(3)),R(w.count(4)),fl(dd),R(chi)));
                out.add(row(R(b[0]),R(b[1]),R(b[2]),R(b[3]),R(b[4]),fl(b[0]==1&&b[1]==4&&b[2]==6&&b[3]==4&&b[4]==1),ZERO,ZERO));
                break; }
            case 3: { // [3]: exact P1 lambda_1 symbols on Kuhn T^4 (L = 3, 4, 6) and NUMERICAL doublings
                for(int L:new int[]{3,4,6}) { Rational[] best=kuhnLambda1(L); out.add(row(R(L),best[0],best[1],best[2],best[3],dec(dbl(best[0])/(4*Math.PI*Math.PI)-1),dec(dbl(best[2])/(4*Math.PI*Math.PI)-1),ZERO)); }
                double[] lc=new double[4], ll=new double[4]; int[] Ls={6,12,24,48}; for(int i=0;i<4;i++) { double[] v=kuhnLambda1D(Ls[i]); lc[i]=v[0]; ll[i]=v[1]; }
                double c=4*Math.PI*Math.PI; double pc=Math.log((lc[1]-lc[0])/(lc[2]-lc[1]))/Math.log(2), pl=Math.log((ll[1]-ll[0])/(ll[2]-ll[1]))/Math.log(2);
                double rc=(4*lc[3]-lc[2])/3, rl=(4*ll[3]-ll[2])/3;
                out.add(row(dec(lc[0]),dec(lc[1]),dec(lc[2]),dec(lc[3]),dec(pc),dec(rc),dec(Math.abs(rc/c-1)),dec(c)));
                out.add(row(dec(ll[0]),dec(ll[1]),dec(ll[2]),dec(ll[3]),dec(pl),dec(rl),dec(Math.abs(rl/c-1)),dec(c)));
                break; }
            case 4: { // [4, L]: Whitney 1-form Hodge Laplacian on Kuhn T^4 by Fourier blocks
                if(in.length!=2) throw MathFailure.invalid("Supply [4, L]"); int L=intIn(in[1],3,6,"L"); double[] r=kuhnHodge(L,1);
                out.add(row(R(L),R((long)r[0]),dec(r[1]),R((long)r[2]),dec(r[1]/(4*Math.PI*Math.PI)),ZERO,ZERO,ZERO)); break; }
            case 5: { // [5, T, m, alpha]: CDT configuration Whitney data
                if(in.length!=4) throw MathFailure.invalid("Supply [5, T, m, alpha]"); int T=intIn(in[1],3,4,"T"), m=intIn(in[2],0,2,"m"); Rational a=in[3];
                if(a.compareTo(Q(7,12))<=0) throw MathFailure.invalid("X3 Euclidean Gram inadmissible for alpha <= 7/12"); out.addAll(cdtWhitney(T,m,a)); break; }
            default: { // [6, L]: KD taste splitting at theta = 2 pi e_1 / L
                if(in.length!=2) throw MathFailure.invalid("Supply [6, L]"); int L=intIn(in[1],3,8,"L"); out.add(kdTaste(L)); }
        }
        return rows(out); }
    static Rational[][] toArr(RationalMatrix m) { Rational[][] a=new Rational[m.rows()][m.columns()]; for(int i=0;i<m.rows();i++) for(int j=0;j<m.columns();j++) a[i][j]=m.get(i,j); return a; }

    // ---- Kuhn T^4 Fourier symbols
    /** Chain offsets o_a (a = 0..4) of the Kuhn simplex for permutation p. */
    static int[][] offsets(int[] p) { int[][] o=new int[5][4]; for(int a=1;a<=4;a++) { o[a]=o[a-1].clone(); o[a][p[a-1]]++; } return o; }
    static Rational cosRat(int j,int L) { j=((j%L)+L)%L; // cos(2 pi j / L) for L in {1,2,3,4,6}
        if(j==0) return ONE; if(2*j==L) return R(-1); if(L==4) return ZERO; if(L==3) return Q(-1,2); if(L==6) return (j==1||j==5)?Q(1,2):Q(-1,2); throw MathFailure.invalid("cos(2 pi j/L) not rational for L="+L); }
    static Rational[][] C4() { Rational[][] G=zeros(4,4); for(int i=0;i<4;i++) for(int j=0;j<4;j++) G[i][j]=R(Math.min(i,j)+1); return gradGram(G); }
    /** Exact smallest nonzero P1 eigenvalue on Kuhn T^4 (unit torus, h = 1/L): {consistent mass, multiplicity, lumped mass, multiplicity}. */
    static Rational[] kuhnLambda1(int L) { Rational[][] C=C4(); List<int[][]> offs=new ArrayList<>(); for(int[] p:perms4()) offs.add(offsets(p));
        Rational bc=null, bl=null; int mc=0, ml=0; Rational vol=Q(1,24);
        for(int x=1;x<L*L*L*L;x++) { int[] k=coords(x,L); Rational K=ZERO, M=ZERO;
            for(int[][] o:offs) for(int a=0;a<5;a++) for(int b=0;b<5;b++) { int ph=0; for(int i=0;i<4;i++) ph+=k[i]*(o[b][i]-o[a][i]); Rational cs=cosRat(ph,L); K=K.add(C[a][b].multiply(cs)); M=M.add((a==b?Q(2,30):Q(1,30)).multiply(cs)); }
            K=K.multiply(vol); M=M.multiply(vol); Rational lc=K.divide(M).multiply(R((long)L*L)), lm=K.multiply(R((long)L*L)); // lumped mass per vertex = 24 vol 5/5... = 1 at h = 1
            if(bc==null||lc.compareTo(bc)<0) { bc=lc; mc=1; } else if(lc.equals(bc)) mc++;
            if(bl==null||lm.compareTo(bl)<0) { bl=lm; ml=1; } else if(lm.equals(bl)) ml++; }
        return new Rational[]{bc,R(mc),bl,R(ml)}; }
    /** Double version over the 80 lowest modes k in {-1,0,1}^4 \ 0 (sufficient for L &gt;= 6). */
    static double[] kuhnLambda1D(int L) { double[][] C=toD(C4()); List<int[][]> offs=new ArrayList<>(); for(int[] p:perms4()) offs.add(offsets(p)); double bc=1e300, bl=1e300;
        for(int x=1;x<81;x++) { int[] k={x%3-1,(x/3)%3-1,(x/9)%3-1,x/27-1}; if(k[0]==0&&k[1]==0&&k[2]==0&&k[3]==0) continue; double K=0, M=0;
            for(int[][] o:offs) for(int a=0;a<5;a++) for(int b=0;b<5;b++) { int ph=0; for(int i=0;i<4;i++) ph+=k[i]*(o[b][i]-o[a][i]); double cs=Math.cos(2*Math.PI*ph/L); K+=C[a][b]*cs; M+=(a==b?2.0:1.0)/30*cs; }
            bc=Math.min(bc,K/M*L*L); bl=Math.min(bl,K/24*L*L); }
        return new double[]{bc,bl}; }
    /** Fourier-blocked Whitney data of Kuhn T^4: face types of each degree (chains of 0/1 offsets), local-to-type maps. */
    static final class KT { List<List<int[][]>> types=new ArrayList<>(); List<Map<String,Integer>> tix=new ArrayList<>(); }
    static String key(int[][] vs) { StringBuilder b=new StringBuilder(); for(int[] v:vs) b.append(Arrays.toString(v)); return b.toString(); }
    /** Normalise a chain of lattice points to (type, base) with base = first vertex. */
    static int[][] rel(int[][] vs) { int[][] o=new int[vs.length][4]; for(int i=0;i<vs.length;i++) for(int j=0;j<4;j++) o[i][j]=vs[i][j]-vs[0][j]; return o; }
    static KT ktypes() { KT t=new KT(); for(int k=0;k<=4;k++) { t.types.add(new ArrayList<>()); t.tix.add(new HashMap<>()); }
        for(int[] p:perms4()) { int[][] o=offsets(p); for(int k=0;k<=4;k++) for(int[] pos:subsets(5,k+1)) { int[][] vs=new int[k+1][]; for(int i=0;i<=k;i++) vs[i]=o[pos[i]]; int[][] r=rel(vs); String s=key(r); if(!t.tix.get(k).containsKey(s)) { t.tix.get(k).put(s,t.types.get(k).size()); t.types.get(k).add(r); } } }
        return t; }
    /** Fourier blocks at wave vector theta: coboundary d_k (complex) and mass M_k (Hermitian) as {re, im}. */
    static double[][][] dBlock(KT t,int k,double[] th) { int R=t.types.get(k+1).size(), Cc=t.types.get(k).size(); double[][] re=new double[R][Cc], im=new double[R][Cc];
        for(int j=0;j<R;j++) { int[][] s=t.types.get(k+1).get(j); for(int i=0;i<s.length;i++) { int[][] f=new int[s.length-1][]; int q=0; for(int a=0;a<s.length;a++) if(a!=i) f[q++]=s[a];
                int[] base=f[0]; int c=t.tix.get(k).get(key(rel(f))); double ph=0; for(int x=0;x<4;x++) ph+=th[x]*base[x]; double sg=i%2==0?1:-1; re[j][c]+=sg*Math.cos(ph); im[j][c]+=sg*Math.sin(ph); } }
        return new double[][][]{re,im}; }
    static double[][][] mBlock(KT t,int k,double[] th,double h) { int N=t.types.get(k).size(); double[][] re=new double[N][N], im=new double[N][N]; double[][] Mloc=toD(whitneyLocal(C4(),k)); List<int[]> F=subsets(5,k+1);
        double scale=Math.pow(h,4-2*k)/24.0;
        for(int[] p:perms4()) { int[][] o=offsets(p); int[] ty=new int[F.size()]; int[][] base=new int[F.size()][];
            for(int a=0;a<F.size();a++) { int[] pos=F.get(a); int[][] vs=new int[k+1][]; for(int i=0;i<=k;i++) vs[i]=o[pos[i]]; ty[a]=t.tix.get(k).get(key(rel(vs))); base[a]=vs[0]; }
            for(int a=0;a<F.size();a++) for(int b=0;b<F.size();b++) { double ph=0; for(int x=0;x<4;x++) ph+=th[x]*(base[b][x]-base[a][x]); re[ty[a]][ty[b]]+=scale*Mloc[a][b]*Math.cos(ph); im[ty[a]][ty[b]]+=scale*Mloc[a][b]*Math.sin(ph); } }
        return new double[][][]{re,im}; }
    // complex helpers on {re, im} pairs
    static double[][][] cmul(double[][][] a,double[][][] b) { double[][] rr=add(mul(a[0],b[0]),mul(a[1],b[1]),-1), ii=add(mul(a[0],b[1]),mul(a[1],b[0]),1); return new double[][][]{rr,ii}; }
    static double[][][] cadj(double[][][] a) { double[][] r=tr(a[0]), i=tr(a[1]); for(double[] x:i) for(int j=0;j<x.length;j++) x[j]=-x[j]; return new double[][][]{r,i}; }
    static double[][][] cinv(double[][][] a) { int n=a[0].length; double[][] E=new double[2*n][2*n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { E[i][j]=a[0][i][j]; E[i+n][j+n]=a[0][i][j]; E[i][j+n]=-a[1][i][j]; E[i+n][j]=a[1][i][j]; }
        double[][] I=inv(E); double[][] r=new double[n][n], im=new double[n][n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) { r[i][j]=I[i][j]; im[i][j]=I[i+n][j]; } return new double[][][]{r,im}; }
    static double[][] inv(double[][] a) { int n=a.length; double[][] m=new double[n][2*n]; for(int i=0;i<n;i++) { System.arraycopy(a[i],0,m[i],0,n); m[i][n+i]=1; }
        for(int c=0;c<n;c++) { int p=c; for(int r=c+1;r<n;r++) if(Math.abs(m[r][c])>Math.abs(m[p][c])) p=r; double[] t=m[c]; m[c]=m[p]; m[p]=t; double d=m[c][c]; if(Math.abs(d)<1e-300) throw MathFailure.undefined("singular");
            for(int j=0;j<2*n;j++) m[c][j]/=d; for(int r=0;r<n;r++) if(r!=c&&m[r][c]!=0) { double f=m[r][c]; for(int j=0;j<2*n;j++) m[r][j]-=f*m[c][j]; } }
        double[][] o=new double[n][n]; for(int i=0;i<n;i++) System.arraycopy(m[i],n,o[i],0,n); return o; }
    static double[][][] cadd(double[][][] a,double[][][] b) { return new double[][][]{add(a[0],b[0],1),add(a[1],b[1],1)}; }
    /** Hodge Laplacian on Whitney k-forms of Kuhn T^4 (unit torus) at wave vector index x: generalised eigenvalues of A u = lambda M_k u. */
    static double[] hodgeAt(KT t,int k,double[] th,double h) { double[][][] Mk=mBlock(t,k,th,h); int N=Mk[0].length; double[][][] A=new double[][][]{new double[N][N],new double[N][N]};
        if(k<4) { double[][][] d=dBlock(t,k,th); // the coboundary is metric-free; h enters through the mass matrices
            A=cadd(A,cmul(cadj(d),cmul(mBlock(t,k+1,th,h),d))); }
        if(k>0) { double[][][] d=dBlock(t,k-1,th);
            double[][][] Mm=mBlock(t,k-1,th,h); A=cadd(A,cmul(Mk,cmul(d,cmul(cinv(Mm),cmul(cadj(d),Mk))))); }
        double[][] Ar=A[0], Ai=A[1]; for(int i=0;i<N;i++) for(int j=0;j<i;j++) { double r=(Ar[i][j]+Ar[j][i])/2, q=(Ai[i][j]-Ai[j][i])/2; Ar[i][j]=r; Ar[j][i]=r; Ai[i][j]=q; Ai[j][i]=-q; }
        for(int i=0;i<N;i++) Ai[i][i]=0;
        return geneigH(Ar,Ai,Mk[0],Mk[1]); }
    /** {#harmonic k-forms, lambda_1 (smallest nonzero), multiplicity of lambda_1} for the Whitney Hodge Laplacian on Kuhn T^4 with L^4 cells. */
    static double[] kuhnHodge(int L,int k) { KT t=ktypes(); double h=1.0/L; int harm=0; double best=1e300; int mult=0; List<Double> all=new ArrayList<>();
        for(int x=0;x<L*L*L*L;x++) { int[] c=coords(x,L); double[] th=new double[4]; for(int i=0;i<4;i++) th[i]=2*Math.PI*c[i]/L; for(double e:hodgeAt(t,k,th,h)) { if(Math.abs(e)<1e-8) harm++; else all.add(e); } }
        Collections.sort(all); best=all.get(0); for(double e:all) if(Math.abs(e-best)<1e-7*best) mult++; return new double[]{harm,best,mult}; }
    /** Kahler-Dirac taste splitting: the 16 lowest eigenvalues of the direct sum of Whitney Hodge Laplacians at theta = 2 pi e_1 / L (continuum: 16 x 4 pi^2). */
    static Rational[] kdTaste(int L) { KT t=ktypes(); double h=1.0/L; double[] th={2*Math.PI/L,0,0,0}; List<Double> ev=new ArrayList<>();
        for(int k=0;k<=4;k++) { double[] e=hodgeAt(t,k,th,h); int want=new int[]{1,4,6,4,1}[k]; Arrays.sort(e); for(int i=0;i<want;i++) ev.add(e[i]); }
        double mn=Collections.min(ev), mx=Collections.max(ev), c=4*Math.PI*Math.PI; double mean=0; for(double e:ev) mean+=e; mean/=ev.size();
        // zero modes at theta = 0: sum of Betti numbers
        int zero=0; for(int k=0;k<=4;k++) for(double e:hodgeAt(t,k,new double[4],h)) if(Math.abs(e)<1e-8) zero++;
        return row(R(L),R(ev.size()),dec(mn),dec(mx),dec((mx-mn)/mean),dec(mean/c-1),R(zero),dec(c)); }

    /** CDT configuration Whitney rows (T2635-T2639). */
    static List<Rational[]> cdtWhitney(int T,int m,Rational a) { List<Rational[]> out=new ArrayList<>(); WC w=cdt(T,m,a); int[] b=betti2(w);
        int n41=0, n32=0; for(int c:w.cls) { if(c==0) n41++; else n32++; }
        boolean dd=true; for(int k=0;k<3;k++) dd&=ddZero(w,k);
        Rational d41=new RationalMatrix(gramFromLengths(cdtLengths(S41,a))).determinant(), d32=new RationalMatrix(gramFromLengths(cdtLengths(S32,a))).determinant();
        out.add(row(R(T),R(m),R(w.count(0)),R(w.count(1)),R(w.count(2)),R(w.count(3)),R(w.count(4)),fl(dd)));
        out.add(row(R(b[0]),R(b[1]),R(b[2]),R(b[3]),R(b[4]),R(n41),R(n32),a));
        // exact PD certificates: M_k = sqrt(d41)/24 A_k + sqrt(d32)/24 B_k with A_k, B_k PSD; PD iff A_k + B_k PD
        Rational[] pd=new Rational[8]; Arrays.fill(pd,ZERO); Rational[][][] A=new Rational[3][][], B=new Rational[3][][];
        for(int k=0;k<=2;k++) { A[k]=w.mass(k,0); B[k]=w.mass(k,1); Rational[][] S=zeros(A[k].length,A[k].length); for(int i=0;i<S.length;i++) for(int j=0;j<S.length;j++) S[i][j]=A[k][i][j].add(B[k][i][j]); int[] ie=inertia(S); pd[k]=fl(ie[1]==0&&ie[2]==0); }
        pd[3]=d41; pd[4]=d32; out.add(pd);
        double sa=Math.sqrt(dbl(d41))/24, sb=Math.sqrt(dbl(d32))/24; double[][][] M=new double[3][][]; for(int k=0;k<=2;k++) M[k]=add(scaleD(toD(A[k]),sa),toD(B[k]),sb);
        double[][] d0=cobD(w,0), d1=cobD(w,1); double[][] K0=mul(tr(d0),mul(M[1],d0)); double[] e0=geneig(K0,M[0]);
        int nv=w.count(0); double[][] lump=new double[nv][nv]; for(int i=0;i<nv;i++) { double s=0; for(int j=0;j<nv;j++) s+=M[0][i][j]; lump[i][i]=s; } double[] el=geneig(K0,lump);
        double[][] lap=mul(tr(d0),d0); double[] eg=eigvals(lap);
        double[][] A1=add(mul(tr(d1),mul(M[2],d1)),mul(M[1],mul(d0,mul(inv(M[0]),mul(tr(d0),M[1])))),1); double[] e1=geneig(A1,M[1]); int h1=0; double l1=1e300; for(double e:e1) { if(Math.abs(e)<1e-8) h1++; else l1=Math.min(l1,e); }
        double vol=n41*sa+n32*sb;
        out.add(row(dec(e0[1]),dec(el[1]),dec(eg[1]),R(h1),dec(l1),dec(vol),dec(e0[1]*Math.sqrt(vol)),ZERO));
        return out; }
    static double[][] scaleD(double[][] a,double s) { double[][] o=new double[a.length][a[0].length]; for(int i=0;i<a.length;i++) for(int j=0;j<a[0].length;j++) o[i][j]=a[i][j]*s; return o; }

    // ============================================================================================ CCDRFinitePath.refinement-68
    /**
     * ({@code CCDRFinitePath.refinement-68}, T2641-T2645). [0, level &lt;= 3]: Bey red refinement of the boundary of the 4-simplex, flat (block 0) and sphere-projected
     * (block 1); rows [block, level, #tets, #vertices, lambda_1, min dihedral, lambda_1 V^(2/3), ...] and an order/Richardson row (level -1) vs 3 (2 pi^2)^(2/3).
     * [1, alpha &gt; 7/12, level 1..3]: Freudenthal refinement of the (4,1) and (3,2) simplices: [class, level, #children (16^level), #similarity classes, flag(foliated),
     * flag(equilateral CDT class), min dihedral, #distinct edge lengths].
     */
    public static RationalMatrix refinement68(Rational[] in) { return memo("refinement68",in,()->refinement68Impl(in)); }
    static RationalMatrix refinement68Impl(Rational[] in) {
        if(in.length<2) throw MathFailure.invalid("Supply [mode, ...]"); int mode=intIn(in[0],0,1,"mode"); List<Rational[]> out=new ArrayList<>();
        if(mode==0) { int maxLevel=intIn(in[1],0,3,"level"); double target=3*Math.pow(2*Math.PI*Math.PI,2.0/3);
            for(int proj=0;proj<=1;proj++) { double[] lv=new double[maxLevel+1]; Mesh3 ms=Mesh3.boundary4Simplex();
                for(int L=0;L<=maxLevel;L++) { if(L>0) ms=ms.red(); Mesh3 g=proj==1?ms.projected():ms; double[] r=g.fem(); lv[L]=r[0]*Math.pow(r[1],2.0/3);
                    out.add(row(R(proj),R(L),R(g.tets.size()),R(g.x.size()),dec(r[0]),dec(r[1]),dec(lv[L]),dec(g.minDihedral()))); }
                if(maxLevel>=3) { double p=Math.log(Math.abs((lv[2]-lv[1])/(lv[3]-lv[2])))/Math.log(2); double rich=lv[3]+(lv[3]-lv[2])/(Math.pow(2,p)-1);
                    out.add(row(R(proj),R(-1),dec(p),dec(rich),dec(target),dec(Math.abs(lv[3]/target-1)),dec(Math.abs(rich/target-1)),ZERO)); } } }
        else { // [1, alpha, level]: Freudenthal 16-child refinement of the (4,1) and (3,2) simplices
            if(in.length!=3) throw MathFailure.invalid("Supply [1, alpha, level]"); Rational a=in[1]; int lev=intIn(in[2],1,3,"level"); if(a.compareTo(Q(7,12))<=0) throw MathFailure.invalid("alpha <= 7/12 inadmissible (X3)");
            for(int[] S:new int[][]{S41,S32}) out.add(freudenthal(S,a,lev)); }
        return rows(out); }
    /** Freudenthal subdivision of a 4-simplex with CDT lengths: {type, level, #children, #similarity classes, foliated, equilateral, min dihedral (deg), #distinct squared lengths}. */
    static Rational[] freudenthal(int[] S,Rational a,int lev) { Rational[][] G=gramFromLengths(cdtLengths(S,a)); int n=1<<lev; // children of K = {1 >= y1 >= ... >= y4 >= 0} on the grid 1/n
        List<Rational[][]> kids=new ArrayList<>(); Set<String> classes=new HashSet<>(); Set<Rational> lens=new TreeSet<>(); boolean foliated=true, equi=true; double minDih=1e9;
        // vertex p_j of the physical simplex <-> y = (1^j 0^{4-j}); point y -> barycentric weights w_j = y_j - y_{j+1} (y_0 = 1, y_5 = 0); time = sum of weights on apex-slot vertices
        for(int z=0;z<n*n*n*n;z++) { int[] c={z%n,(z/n)%n,(z/(n*n))%n,z/(n*n*n)}; for(int[] p:perms4()) { int[][] v=new int[5][]; v[0]=c.clone(); for(int i=1;i<=4;i++) { v[i]=v[i-1].clone(); v[i][p[i-1]]++; }
                boolean inside=true; for(int[] y:v) { if(y[0]>n||y[3]<0) inside=false; for(int i=0;i<3;i++) if(y[i]<y[i+1]) inside=false; } if(!inside) continue;
                // barycentric coordinates (times n) of each child vertex
                int[][] w=new int[5][5]; for(int q=0;q<5;q++) { int[] y=v[q]; int[] yy={n,y[0],y[1],y[2],y[3],0}; for(int j=0;j<5;j++) w[q][j]=yy[j]-yy[j+1]; }
                // child squared edge lengths: |sum_j (w_a - w_b)_j p_j|^2 / n^2 using G (p_0 origin)
                Rational[][] l=zeros(5,5); for(int a1=0;a1<5;a1++) for(int b1=0;b1<5;b1++) { Rational s=ZERO; for(int i=1;i<5;i++) for(int j=1;j<5;j++) s=s.add(G[i-1][j-1].multiply(R((long)(w[a1][i]-w[b1][i])*(w[a1][j]-w[b1][j])))); l[a1][b1]=s.divide(R((long)n*n)); }
                Set<Integer> times=new TreeSet<>(); for(int q=0;q<5;q++) { int t=0; for(int j=0;j<5;j++) if(S[j]==1) t+=w[q][j]; times.add(t); } // in units of 1/n
                Iterator<Integer> it=times.iterator(); int t0=it.next(); if(times.size()!=2||it.next()-t0!=1) foliated=false;
                List<Rational> ls=new ArrayList<>(); for(int a1=0;a1<5;a1++) for(int b1=a1+1;b1<5;b1++) { ls.add(l[a1][b1]); lens.add(l[a1][b1]); } Rational mn=Collections.min(ls); List<String> nl=new ArrayList<>(); for(Rational q:ls) nl.add(q.divide(mn).toString()); Collections.sort(nl); classes.add(nl.toString());
                Rational[][] C=gradGram(gramFromLengths(l)); for(int i=0;i<5;i++) for(int j=i+1;j<5;j++) { double cs=-dbl(C[i][j])/Math.sqrt(dbl(C[i][i])*dbl(C[j][j])); minDih=Math.min(minDih,Math.toDegrees(Math.acos(Math.max(-1,Math.min(1,cs))))); }
                kids.add(l); } }
        Rational sp=null; for(Rational[][] l:kids) for(int i=0;i<5;i++) for(int j=i+1;j<5;j++) { if(sp==null) sp=l[i][j]; else if(!sp.equals(l[i][j])) equi=false; }
        return row(R(S==S41?41:32),R(lev),R(kids.size()),R(classes.size()),fl(foliated),fl(equi),dec(minDih),R(lens.size())); }

    /** Triangulated 3-manifold embedded in R^5 (boundary of the 4-simplex and its Bey red refinements). */
    static final class Mesh3 { final List<double[]> x=new ArrayList<>(); final List<int[]> tets=new ArrayList<>();
        static Mesh3 boundary4Simplex() { Mesh3 m=new Mesh3(); for(int i=0;i<5;i++) { double[] p=new double[5]; p[i]=Math.sqrt(0.5); m.x.add(p); } // unit edge length
            for(int v=0;v<5;v++) { int[] t=new int[4]; int q=0; for(int j=0;j<5;j++) if(j!=v) t[q++]=j; m.tets.add(t); } return m; }
        /** Bey red refinement (8 children, vertex order preserved). */
        Mesh3 red() { Mesh3 m=new Mesh3(); for(double[] p:x) m.x.add(p.clone()); Map<Long,Integer> mid=new HashMap<>();
            for(int[] t:tets) { int[][] e=new int[4][4]; for(int i=0;i<4;i++) { e[i][i]=t[i]; for(int j=i+1;j<4;j++) { int a=Math.min(t[i],t[j]), b=Math.max(t[i],t[j]); long k=(long)a*100000+b; Integer id=mid.get(k);
                        if(id==null) { double[] p=new double[5]; for(int c=0;c<5;c++) p[c]=(x.get(a)[c]+x.get(b)[c])/2; id=m.x.size(); m.x.add(p); mid.put(k,id); } e[i][j]=id; e[j][i]=id; } }
                int x0=e[0][0], x1=e[1][1], x2=e[2][2], x3=e[3][3], x01=e[0][1], x02=e[0][2], x03=e[0][3], x12=e[1][2], x13=e[1][3], x23=e[2][3];
                int[][] ch={{x0,x01,x02,x03},{x01,x1,x12,x13},{x02,x12,x2,x23},{x03,x13,x23,x3},{x01,x02,x03,x13},{x01,x02,x12,x13},{x02,x03,x13,x23},{x02,x12,x13,x23}};
                m.tets.addAll(Arrays.asList(ch)); }
            return m; }
        Mesh3 projected() { Mesh3 m=new Mesh3(); double[] c=new double[5]; Arrays.fill(c,Math.sqrt(0.5)/5); double R0=dist(x.get(0),c);
            for(double[] p:x) { double d=dist(p,c); double[] q=new double[5]; for(int i=0;i<5;i++) q[i]=c[i]+(p[i]-c[i])*R0/d; m.x.add(q); } m.tets.addAll(tets); return m; }
        static double dist(double[] a,double[] b) { double s=0; for(int i=0;i<a.length;i++) s+=(a[i]-b[i])*(a[i]-b[i]); return Math.sqrt(s); }
        double[][] edgeGram(int[] t) { double[][] G=new double[3][3]; for(int i=0;i<3;i++) for(int j=0;j<3;j++) { double s=0; for(int c=0;c<5;c++) s+=(x.get(t[i+1])[c]-x.get(t[0])[c])*(x.get(t[j+1])[c]-x.get(t[0])[c]); G[i][j]=s; } return G; }
        static double[][] grads(double[][] G) { double[][] Gi=inv(G); double[][] C=new double[4][4]; for(int i=1;i<4;i++) for(int j=1;j<4;j++) C[i][j]=Gi[i-1][j-1];
            double all=0; for(int j=1;j<4;j++) { double s=0; for(int i=1;i<4;i++) s-=Gi[i-1][j-1]; C[0][j]=s; C[j][0]=s; all-=s; } C[0][0]=all; return C; }
        static double det3(double[][] G) { return G[0][0]*(G[1][1]*G[2][2]-G[1][2]*G[2][1])-G[0][1]*(G[1][0]*G[2][2]-G[1][2]*G[2][0])+G[0][2]*(G[1][0]*G[2][1]-G[1][1]*G[2][0]); }
        /** {lambda_1 of the P1 FEM Laplacian (consistent mass), total volume}. */
        double[] fem() { int n=x.size(); double[][] K=new double[n][n], M=new double[n][n]; double V=0;
            for(int[] t:tets) { double[][] G=edgeGram(t); double vol=Math.sqrt(det3(G))/6; V+=vol; double[][] C=grads(G);
                for(int a=0;a<4;a++) for(int b=0;b<4;b++) { K[t[a]][t[b]]+=vol*C[a][b]; M[t[a]][t[b]]+=vol*(a==b?2.0:1.0)/20; } }
            double[] e=geneig(K,M); return new double[]{e[1],V}; }
        double minDihedral() { double mn=1e9; for(int[] t:tets) { double[][] C=grads(edgeGram(t)); for(int i=0;i<4;i++) for(int j=i+1;j<4;j++) { double cs=-C[i][j]/Math.sqrt(C[i][i]*C[j][j]); mn=Math.min(mn,Math.toDegrees(Math.acos(Math.max(-1,Math.min(1,cs))))); } } return mn; }
    }

    // ============================================================================================ CCDRFinitePath.trajectory-68
    /**
     * ({@code CCDRFinitePath.trajectory-68}, T2646-T2655). [0, m &lt;= 7]: stacked-state counts per n0 vs the slot-tree bound (F = z(1+F)^4, S = z(1+F)^5) and
     * trees of degree &lt;= 5, final row [m, #states, lambda_max(A), u*, 256/27, ...]; [1, m &lt;= 4, c, x, T]: exact Z = tr W^T with W = X(I + A/u^3)X, u = c q and
     * certified q^3 &gt;= lambda_max, flags for sum x^(2 T n0) &lt;= Z &lt;= (1 + c^-3)^T sum x^(2 T n0); [2, m &lt;= 5]: link-RP threshold bracket; [3, m &lt;= 6, c, x]: NUMERICAL gap and xi.
     */
    public static RationalMatrix trajectory68(Rational[] in) { return memo("trajectory68",in,()->trajectory68Impl(in)); }
    static RationalMatrix trajectory68Impl(Rational[] in) {
        if(in.length<2) throw MathFailure.invalid("Supply [mode, m, ...]"); int mode=intIn(in[0],0,3,"mode"); List<Rational[]> out=new ArrayList<>();
        switch(mode) {
            case 0: { int m=intIn(in[1],1,7,"m"); Session64Derivation.TM t=Session64Derivation.stacked(m); int[] cnt=new int[5+m+1]; for(int v:t.n0) cnt[v]++;
                BigInteger[] slot=slotTrees(m+1);
                for(int n=5;n<=5+m;n++) { int k=n-4; out.add(row(R(n),R(cnt[n]),Rational.of(slot[k]),fl(BigInteger.valueOf(cnt[n]).compareTo(slot[k])<=0),R(trees5(k)),fl(cnt[n]>=trees5(k)),n>5&&cnt[n-1]>0?Q(cnt[n],cnt[n-1]):ZERO,ZERO)); }
                double[] ea=eigvals(Session67Derivation.toD(Session67Derivation.kernelA(t))); double lm=ea[ea.length-1];
                out.add(row(R(m),R(t.s),dec(lm),dec(Math.cbrt(lm)),Q(256,27),dec((1+Math.sqrt(5))/2),dec(Math.pow(slot[m+1].doubleValue(),1.0/(m+1))),ZERO)); break; }
            case 1: { // [1, m, c, x, T]: exact Schur-Horn / Araki-Lieb-Thirring bounds along u = c q (q >= u*(m) certified)
                if(in.length!=5) throw MathFailure.invalid("Supply [1, m, c, x, T]"); int m=intIn(in[1],1,4,"m"); Rational c=in[2], x=in[3]; int T=intIn(in[4],1,6,"T");
                if(c.compareTo(ONE)<0||x.signum()<=0) throw MathFailure.invalid("need c >= 1 and x > 0");
                Session64Derivation.TM t=Session64Derivation.stacked(m); Rational[][] A=Session67Derivation.kernelA(t); Rational[] br=Session67Derivation.lambdaBracket(A); if(br==null) throw MathFailure.undefined("bracket not certified");
                Rational q=cbrtUpper(br[1]); Rational u=c.multiply(q); Rational u3=u.pow(3); int s=t.s; Rational[][] W=new Rational[s][s];
                for(int i=0;i<s;i++) for(int j=0;j<s;j++) W[i][j]=(i==j?ONE:ZERO).add(A[i][j].divide(u3)).multiply(x.pow(t.n0[i]+t.n0[j]));
                int[] ie=inertia(W); RationalMatrix Wm=new RationalMatrix(W), P=RationalMatrix.identity(s); for(int k=0;k<T;k++) P=P.multiply(Wm); Rational Z=P.trace();
                Rational lo=ZERO; for(int i=0;i<s;i++) lo=lo.add(x.pow(2*T*t.n0[i])); Rational hi=ONE.add(ONE.divide(c.pow(3))).pow(T).multiply(lo);
                out.add(row(R(m),c,x,R(T),q,fl(ie[1]==0&&ie[2]==0),Z,fl(lo.compareTo(Z)<=0&&Z.compareTo(hi)<=0)));
                out.add(row(lo,hi,br[0],br[1],ZERO,ZERO,ZERO,ZERO)); break; }
            case 2: { // [2, m]: link reflection positivity threshold = u*(m)
                int m=intIn(in[1],1,5,"m"); Session64Derivation.TM t=Session64Derivation.stacked(m); Rational[][] A=Session67Derivation.kernelA(t); Rational[] br=Session67Derivation.lambdaBracket(A); if(br==null) throw MathFailure.undefined("bracket not certified");
                int s=t.s; Rational p=cbrtLower(br[0]), q=cbrtUpper(br[1]); boolean below=!psd(shift(A,p.pow(3))), above=psd(shift(A,q.pow(3))); boolean sym=true; for(int i=0;i<s;i++) for(int j=0;j<s;j++) sym&=A[i][j].equals(A[j][i]);
                out.add(row(R(m),p,q,fl(below),fl(above),fl(sym),R(s),ZERO)); break; }
            default: { // [3, m, c, x]: NUMERICAL gap and correlation length along u = c u*(m)
                if(in.length!=4) throw MathFailure.invalid("Supply [3, m, c, x]"); int m=intIn(in[1],1,6,"m"); double c=dbl(in[2]), x=dbl(in[3]);
                Session64Derivation.TM t=Session64Derivation.stacked(m); double[][] A=Session67Derivation.toD(Session67Derivation.kernelA(t)); double lm=eigvals(A)[A.length-1]; double u3=c*c*c*lm; int s=t.s; double[][] W=new double[s][s];
                for(int i=0;i<s;i++) for(int j=0;j<s;j++) W[i][j]=((i==j?1:0)+A[i][j]/u3)*Math.pow(x,t.n0[i]+t.n0[j]); double[] e=eigvals(W); double l0=e[s-1], l1=s>1?Math.max(Math.abs(e[s-2]),Math.abs(e[0])):0;
                out.add(row(R(m),dec(c),dec(x),dec(l0),dec(l1),dec(s>1?1/Math.log(l0/l1):0),dec(Math.cbrt(lm)),dec(Math.log(c*Math.cbrt(lm))))); }
        }
        return rows(out); }
    static Rational[][] shift(Rational[][] A,Rational c) { int s=A.length; Rational[][] x=new Rational[s][s]; for(int i=0;i<s;i++) for(int j=0;j<s;j++) x[i][j]=(i==j?c:ZERO).add(A[i][j]); return x; }
    static boolean psd(Rational[][] a) { return inertia(a)[1]==0; }
    /** Rational q with q^3 &gt;= b (10^-6 grid). */
    static Rational cbrtUpper(Rational b) { long k=(long)Math.ceil(Math.cbrt(dbl(b))*1e6); Rational q=Rational.of(k,1000000); while(q.pow(3).compareTo(b)<0) q=q.add(Q(1,1000000)); return q; }
    static Rational cbrtLower(Rational a) { long k=(long)Math.floor(Math.cbrt(dbl(a))*1e6); Rational p=Rational.of(k,1000000); while(p.pow(3).compareTo(a)>0) p=p.subtract(Q(1,1000000)); return p; }
    static double powerMax(double[][] A) { int n=A.length; double[] v=new double[n]; Arrays.fill(v,1); double lam=0; for(int it=0;it<5000;it++) { double[] w=new double[n]; for(int i=0;i<n;i++) for(int j=0;j<n;j++) w[i]+=A[i][j]*v[j]+(i==j?v[j]:0);
            double nr=0; for(double z:w) nr+=z*z; nr=Math.sqrt(nr); for(int i=0;i<n;i++) w[i]/=nr; double nl=nr-1; if(Math.abs(nl-lam)<1e-13*Math.max(1,nl)) { lam=nl; break; } lam=nl; v=w; } return lam; }
    /** Slot trees: [z^k] z (1+F)^5 with F = z (1+F)^4 (stacked 4-ball gluing sequences; an upper bound for stacked 3-sphere classes). */
    static BigInteger[] slotTrees(int K) { BigInteger[] F=new BigInteger[K+1]; Arrays.fill(F,BigInteger.ZERO);
        for(int k=1;k<=K;k++) { BigInteger[] p=onePlusPow(F,4,k-1); F[k]=p[k-1]; }
        BigInteger[] p5=onePlusPow(F,5,K); BigInteger[] S=new BigInteger[K+1]; S[0]=BigInteger.ZERO; for(int k=1;k<=K;k++) S[k]=p5[k-1]; return S; }
    static BigInteger[] onePlusPow(BigInteger[] F,int e,int deg) { BigInteger[] r=new BigInteger[deg+1]; Arrays.fill(r,BigInteger.ZERO); r[0]=BigInteger.ONE;
        for(int t=0;t<e;t++) { BigInteger[] o=new BigInteger[deg+1]; Arrays.fill(o,BigInteger.ZERO); for(int i=0;i<=deg;i++) { if(r[i].signum()==0) continue; o[i]=o[i].add(r[i]); for(int j=1;i+j<=deg;j++) o[i+j]=o[i+j].add(r[i].multiply(F[j])); } r=o; } return r; }
    /** Number of unlabelled trees on k nodes with maximum degree &lt;= 5 (canonical AHU strings; k &lt;= 12). */
    static int trees5(int k) { Set<String> cur=new HashSet<>(); cur.add(""); // adjacency as parent arrays, canonical by centre rooting
        List<int[]> level=new ArrayList<>(); level.add(new int[]{-1}); Set<String> seen=new HashSet<>(); seen.add(canonTree(new int[]{-1}));
        for(int n=2;n<=k;n++) { List<int[]> nxt=new ArrayList<>(); Set<String> s2=new HashSet<>();
            for(int[] par:level) { int[] deg=degrees(par); for(int v=0;v<par.length;v++) { if(deg[v]>=5) continue; int[] np=Arrays.copyOf(par,par.length+1); np[par.length]=v; String c=canonTree(np); if(s2.add(c)) nxt.add(np); } }
            level=nxt; }
        return level.size(); }
    static int[] degrees(int[] par) { int[] d=new int[par.length]; for(int i=0;i<par.length;i++) if(par[i]>=0) { d[i]++; d[par[i]]++; } return d; }
    static String canonTree(int[] par) { int n=par.length; List<List<Integer>> adj=new ArrayList<>(); for(int i=0;i<n;i++) adj.add(new ArrayList<>()); for(int i=0;i<n;i++) if(par[i]>=0) { adj.get(i).add(par[i]); adj.get(par[i]).add(i); }
        // centres by leaf stripping
        int[] deg=new int[n]; List<Integer> leaves=new ArrayList<>(); for(int i=0;i<n;i++) { deg[i]=adj.get(i).size(); if(deg[i]<=1) leaves.add(i); } int rem=n; boolean[] gone=new boolean[n];
        while(rem>2) { List<Integer> nl=new ArrayList<>(); for(int l:leaves) { gone[l]=true; rem--; for(int w:adj.get(l)) if(!gone[w]&&--deg[w]==1) nl.add(w); } leaves=nl; }
        String best=null; for(int c=0;c<n;c++) if(!gone[c]) { String s=ahu(adj,c,-1); if(best==null||s.compareTo(best)<0) best=s; } return best; }
    static String ahu(List<List<Integer>> adj,int v,int p) { List<String> ch=new ArrayList<>(); for(int w:adj.get(v)) if(w!=p) ch.add(ahu(adj,w,v)); Collections.sort(ch); StringBuilder b=new StringBuilder("("); for(String s:ch) b.append(s); return b.append(")").toString(); }

    // ============================================================================================ CCDRFinitePath.scenario-matrix-68
    /**
     * ({@code CCDRFinitePath.scenario-matrix-68}, T2626-T2627). Input [m &lt;= 3, T in 2..4, kind (0 M0, 1 M1, 2 G1), x1a (0 count action, 1 ALT_HINGE, 2 ALT_NONLOCAL)]
     * at y = z = u = 1. Rows [m, T, kind, x1a, Z, &lt;N0&gt;, &lt;N41&gt;, &lt;N32&gt;] and [&lt;N3&gt;, exact responses -Cov(O, H) for O = N0, N41, N32, N3, flag, 0, 0];
     * ALT_HINGE H = sum over slices of sum of squared slice-edge degrees, ALT_NONLOCAL H = sum_{t &lt; s} n3(t) n3(s).
     */
    public static RationalMatrix scenarioMatrix68(Rational[] in) { return memo("scenarioMatrix68",in,()->scenarioMatrix68Impl(in)); }
    /** [m, T, kind (0 M0, 1 M1, 2 G1), x1a (0 BASELINE, 1 ALT_HINGE, 2 ALT_NONLOCAL)] at y = z = u = 1: Z, &lt;N0&gt;, &lt;N41&gt;, &lt;N32&gt;, and exact first-order responses -Cov(O, H). */
    static RationalMatrix scenarioMatrix68Impl(Rational[] in) {
        if(in.length!=4) throw MathFailure.invalid("Supply [m, T, kind, x1a]"); int m=intIn(in[0],1,3,"m"), T=intIn(in[1],2,4,"T"), kind=intIn(in[2],0,2,"kind"), x=intIn(in[3],0,2,"x1a");
        Session64Derivation.TM t=Session64Derivation.stacked(m); int s=t.s; Rational[][] F=Session67Derivation.form(t,ONE,ONE,ONE,kind); RationalMatrix W=new RationalMatrix(F);
        Rational[] n0=new Rational[s], n3=new Rational[s], hh=new Rational[s]; for(int i=0;i<s;i++) { n0[i]=R(t.n0[i]); n3[i]=R(t.n3[i]); hh[i]=R(hingeSq(t.reps.get(i))); }
        Rational[][] e41=new Rational[s][s], e32=new Rational[s][s]; for(int i=0;i<s;i++) for(int j=0;j<s;j++) { int[] e=Session64Derivation.layerExp(t,i,j); e41[i][j]=R(e[1]); e32[i][j]=R(e[2]); }
        // observables as lists of insertions; slice insertion = diag vector at slice t, layer insertion = Hadamard at layer t
        Corr cr=new Corr(W,T); Rational Z=cr.Z;
        Rational[] obs=new Rational[4]; Rational[] resp=new Rational[4];
        for(int o=0;o<4;o++) { obs[o]=ZERO; resp[o]=ZERO; }
        // one-point functions (translation invariant: T x single insertion at slice/layer 0)
        obs[0]=cr.one(n0,null).multiply(R(T)); obs[1]=cr.one(null,e41).multiply(R(T)); obs[2]=cr.one(null,e32).multiply(R(T)); obs[3]=cr.one(n3,null).multiply(R(T));
        if(x>0) { Rational Hm; Rational[] OH=new Rational[4];
            if(x==1) { Hm=cr.one(hh,null).multiply(R(T)); for(int o=0;o<4;o++) OH[o]=cr.two(o,n0,e41,e32,n3,hh,1); }
            else { Hm=ZERO; for(int a=0;a<T;a++) for(int b=a+1;b<T;b++) Hm=Hm.add(cr.slices(new int[]{a,b},new Rational[][]{n3,n3})); for(int o=0;o<4;o++) OH[o]=cr.withPairs(o,n0,e41,e32,n3); }
            for(int o=0;o<4;o++) resp[o]=OH[o].subtract(obs[o].multiply(Hm)).negate(); }
        List<Rational[]> out=new ArrayList<>(); out.add(row(R(m),R(T),R(kind),R(x),Z,obs[0],obs[1],obs[2])); out.add(row(obs[3],resp[0],resp[1],resp[2],resp[3],fl(x==0||resp[0].signum()!=0||resp[3].signum()!=0),ZERO,ZERO));
        return rows(out); }
    /** Slice hinge-local operator: sum over edges e of the slice 3-sphere of deg(e)^2 (deg = number of tetrahedra containing e). */
    static int hingeSq(Session64Derivation.Sph K) { Map<Integer,Integer> deg=new HashMap<>(); for(int f:K.f) { int[] v=bitsOf(f); for(int i=0;i<v.length;i++) for(int j=i+1;j<v.length;j++) deg.merge((1<<v[i])|(1<<v[j]),1,Integer::sum); }
        int s=0; for(int d:deg.values()) s+=d*d; return s; }
    static int[] bitsOf(int x) { int[] o=new int[Integer.bitCount(x)]; int p=0; for(int v=0;v<31;v++) if((x>>v&1)!=0) o[p++]=v; return o; }
    /** Exact periodic transfer-matrix correlators: slice t sits before layer t. Normalised by Z. */
    static final class Corr { final RationalMatrix W; final int T; final Rational Z; final int s;
        Corr(RationalMatrix W,int T) { this.W=W; this.T=T; s=W.rows(); RationalMatrix P=RationalMatrix.identity(s); for(int k=0;k<T;k++) P=P.multiply(W); Z=P.trace(); }
        Rational eval(Rational[][] sl,Rational[][][] ly) { RationalMatrix P=RationalMatrix.identity(s); for(int k=0;k<T;k++) { if(sl[k]!=null) P=P.multiply(diag(sl[k])); P=P.multiply(ly[k]==null?W:had(W,ly[k])); } return P.trace().divide(Z); }
        RationalMatrix diag(Rational[] v) { Rational[][] d=zeros(s,s); for(int i=0;i<s;i++) d[i][i]=v[i]; return new RationalMatrix(d); }
        RationalMatrix had(RationalMatrix a,Rational[][] e) { Rational[][] o=new Rational[s][s]; for(int i=0;i<s;i++) for(int j=0;j<s;j++) o[i][j]=a.get(i,j).multiply(e[i][j]); return new RationalMatrix(o); }
        Rational one(Rational[] slice,Rational[][] layer) { Rational[][] sl=new Rational[T][]; Rational[][][] ly=new Rational[T][][]; if(slice!=null) sl[0]=slice; else ly[0]=layer; return eval(sl,ly); }
        /** Product of slice observables at the given slices (distinct or equal: equal slices multiply pointwise). */
        Rational slices(int[] at,Rational[][] f) { Rational[][] sl=new Rational[T][]; for(int i=0;i<at.length;i++) sl[at[i]]=sl[at[i]]==null?f[i]:pw(sl[at[i]],f[i]); return eval(sl,new Rational[T][][]); }
        Rational[] pw(Rational[] a,Rational[] b) { Rational[] o=new Rational[s]; for(int i=0;i<s;i++) o[i]=a[i].multiply(b[i]); return o; }
        Rational[][] pw2(Rational[][] a,Rational[][] b) { Rational[][] o=new Rational[s][s]; for(int i=0;i<s;i++) for(int j=0;j<s;j++) o[i][j]=a[i][j].multiply(b[i][j]); return o; }
        /** &lt;O H&gt; with H = sum_t h(slice t), O = sum over slices/layers of observable o (0 N0, 1 N41, 2 N32, 3 N3). */
        Rational two(int o,Rational[] n0,Rational[][] e41,Rational[][] e32,Rational[] n3,Rational[] h,int dummy) { Rational acc=ZERO;
            for(int a=0;a<T;a++) for(int b=0;b<T;b++) { Rational[][] sl=new Rational[T][]; Rational[][][] ly=new Rational[T][][]; sl[b]=h;
                if(o==0||o==3) { Rational[] f=o==0?n0:n3; sl[a]=sl[a]==null?f:pw(sl[a],f); } else ly[a]=o==1?e41:e32; acc=acc.add(eval(sl,ly)); }
            return acc; }
        /** &lt;O H_nl&gt; with H_nl = sum_{a&lt;b} n3(a) n3(b). */
        Rational withPairs(int o,Rational[] n0,Rational[][] e41,Rational[][] e32,Rational[] n3) { Rational acc=ZERO;
            for(int a=0;a<T;a++) for(int b=a+1;b<T;b++) for(int c=0;c<T;c++) { Rational[][] sl=new Rational[T][]; Rational[][][] ly=new Rational[T][][]; sl[a]=n3; sl[b]=n3;
                if(o==0||o==3) { Rational[] f=o==0?n0:n3; sl[c]=sl[c]==null?f:pw(sl[c],f); } else ly[c]=o==1?e41:e32; acc=acc.add(eval(sl,ly)); }
            return acc; }
    }
}
