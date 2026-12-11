package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Supplied finite spectral data on the 128 rational coordinates of {@link RationalDixonZ2}.
 * The unfluctuated D is self-adjoint, but the legacy real Higgs fluctuation is
 * D+phi H with H^t=-H. For nonzero real phi it is NOT a self-adjoint Dirac
 * operator and does not establish a physical spectral-triple Higgs sector.
 * N_g=1. The grading is the octonion grading involution. The real structure swaps the
 * two octonion grades and conjugates Q(i). The Dirac operator pairs those grades across
 * the C2 fold. Inner fluctuations use A + J A J^{-1}.
 */
public final class FiniteDiracSpectralAction implements Serializable {
    private static final long serialVersionUID=1L;
    private static final int N=128;
    private static final FiniteDiracSpectralAction MODEL=build();
    private final RationalMatrix gamma,realStructure,dirac,higgsDirection,sampleFluctuation;
    private final Rational quarticNumerator,quadraticNumerator;

    private FiniteDiracSpectralAction(RationalMatrix gamma,RationalMatrix realStructure,RationalMatrix dirac,RationalMatrix higgsDirection,RationalMatrix sampleFluctuation,Rational quarticNumerator,Rational quadraticNumerator){
        this.gamma=gamma;this.realStructure=realStructure;this.dirac=dirac;this.higgsDirection=higgsDirection;this.sampleFluctuation=sampleFluctuation;this.quarticNumerator=quarticNumerator;this.quadraticNumerator=quadraticNumerator;
    }
    /** T925: complete KO-6 Dirac family on H=M_n(C) (+) M_n(C), left regular action,
     * Gamma=(1,-1), J(x,y)=(-y*,x*). Input [Re X | Im X] (n by 2n, 1<=n<=12).
     * D_X=[[0,ad_X],[ad_X*,0]], represented as [Re D,-Im D;Im D,Re D].
     * All solutions on this specified regular bimodule have this form; X modulo complex scalars.
     * Nonzero parameters are SUPPLIED, not selected by native data. Direct sums implement the nine native factors.
     * See TASK925_PLUS_MATHEMATICAL_RESULTS.md for classification and unitary quotient. */
    public static RationalMatrix regularKO6Dirac(RationalMatrix x) {
        int n=x.rows(); if(n<1||n>12||x.columns()!=2*n) throw mathematics.core.MathFailure.invalid("Supply n by 2n [Re X|Im X], 1<=n<=12");
        int q=n*n,h=2*q; Rational[][] d=new Rational[2*h][2*h];for(Rational[] r:d) Arrays.fill(r,Rational.ZERO);
        for(int a=0;a<n;a++) for(int b=0;b<n;b++) for(int c=0;c<n;c++) for(int e=0;e<n;e++) {
            int r=a*n+b,k=c*n+e;
            Rational re=(b==e?x.get(a,c):Rational.ZERO).subtract(a==c?x.get(e,b):Rational.ZERO);
            Rational im=(b==e?x.get(a,n+c):Rational.ZERO).subtract(a==c?x.get(e,n+b):Rational.ZERO);
            d[r][q+k]=re;d[r][h+q+k]=im.negate();d[h+r][q+k]=im;d[h+r][h+q+k]=re;
            d[q+k][r]=re;d[q+k][h+r]=im;d[h+q+k][r]=im.negate();d[h+q+k][h+r]=re;
        }
        return new RationalMatrix(d);
    }
    /** T925.D (Session 39 operation, Session 40 correction). Supplied unordered double H = M_n(C) + M_n(C) of the regular
     * bimodule of ONE matrix factor; NOT a native CDT carrier, and the copy-swap grading S is supplied data.
     * Realification: real coordinates (Re copy0, Re copy1, Im copy0, Im copy1), each copy M_n(C) in row-major order, so the complex
     * structure is I=[[0,-1],[1,0]]. The real structure is J(x,y)=(-y*,x*) (antilinear: J I=-I J; orthogonal, hence antiunitary).
     * The represented algebra acts by left multiplication on both copies; the induced opposite action J b* J^-1 is right
     * multiplication by b on both copies (checked). The Dirac problem is solved over ALL complex-linear operators
     * (8q^2 real parameters, q=n^2) with self-adjointness, S-oddness, JD=DJ AND every first-order equation
     * [[D,a],J b* J^-1]=0 for all real algebra generators a,b in {E_ij, iE_ij} imposed in one exact linear system
     * (stage 1: the three linear KO conditions; stage 2: all first-order rows restricted to that kernel, i.e. the intersection).
     * Session 39 reported the kernel of only the first three conditions inside the blockwise L_A+R_B normal form; first order was then
     * tested on one witness only. That number happens to equal the final dimension (the normal form is exactly the first-order space,
     * proved and re-checked here), but it was not a solution of the full system.
     * Output width W=max(8,8q^2). Row 0: [n, N=4q, normal-form parameter count 8(2n^2-1), FINAL solution dim, flag(J^2=-1), flag(JS=-SJ),
     *   flag(final dim>0), flag(every final basis vector verified: complex-linear, self-adjoint, odd, J-even, all first-order equations)].
     * Row 1: [complex-linear parameter count 8q^2, dim before first order, dim of first-order complex-linear operators,
     *   flag(that space equals the span of the L_A+R_B normal form), normal-form-restricted kernel dim (Session 39 number),
     *   flag(it equals the final dim), flag(JI=-IJ), flag(J orthogonal)].
     * Row 2: [flag(order zero for all generator pairs), flag(J b* J^-1 = right multiplication by b on both copies),
     *   flag(final space = span of D_{H,K}=[[ad H, ad K],[-ad K,-ad H]], H Hermitian, K anti-Hermitian, both traceless), 2(n^2-1),
     *   flag(U=[[1,-1],[1,1]] (x) 1 commutes with J and the action and conjugates S to the copy-diagonal grading diag(-1,1)),
     *   flag(V=diag(i,-i) commutes with J and the action and conjugates S to -S), flag(rational combination of the basis verified),
     *   number of first-order equation rows]. Rows 3..: final basis in complex-linear coordinates p=((r*2q+c)*2+imag).
     * Status: PROVEN_EXACT_FINITE for this supplied carrier and grading; the grading is one point of an orbit of the J-compatible
     * commutant symmetry, so it is not a natural (native) selection. */
    public static RationalMatrix unorderedDoubleSwapDirac(RationalVector in) {
        if(in.dimension()!=1||!in.get(0).denominator().equals(java.math.BigInteger.ONE)) throw mathematics.core.MathFailure.invalid("Supply [n]");
        int n=in.get(0).numerator().intValue();
        if(n<1||n>2) throw mathematics.core.MathFailure.invalid("n must be 1 or 2");
        int q=n*n,h=2*q,N=4*q;
        RationalMatrix swap=swapGrading(n),real=session38RealStructure(n),inverseJ=real.scale(Rational.of(-1)),cplx=complexStructure(n),id=RationalMatrix.identity(N);
        boolean jSquare=real.multiply(real).equals(id.scale(Rational.of(-1)));
        boolean anti=real.multiply(swap).equals(swap.multiply(real).scale(Rational.of(-1)));
        boolean antilinear=real.multiply(cplx).equals(cplx.multiply(real).scale(Rational.of(-1)));
        boolean orthogonal=real.transpose().multiply(real).equals(id);
        // full complex-linear parameter basis
        List<RationalMatrix> full=new ArrayList<RationalMatrix>();
        for(int r=0;r<h;r++) for(int c=0;c<h;c++) for(int im=0;im<2;im++) full.add(complexUnit(n,r,c,im==1));
        List<RationalMatrix> left=leftGenerators(n),opp=new ArrayList<RationalMatrix>();
        for(RationalMatrix b:left) opp.add(real.multiply(b.transpose()).multiply(inverseJ));
        boolean orderZero=true; for(RationalMatrix a:left) for(RationalMatrix b:opp) orderZero&=a.multiply(b).equals(b.multiply(a));
        boolean rightAction=true; int g=0;
        for(int im=0;im<2;im++) for(int a=0;a<n;a++) for(int b=0;b<n;b++) rightAction&=opp.get(g++).equals(rightMultiplication(n,a,b,im==1));
        // stage 1: self-adjoint, odd, J-even over all complex-linear operators
        List<Rational[]> rows=new ArrayList<Rational[]>();
        RationalMatrix[] skew=new RationalMatrix[full.size()],odd=new RationalMatrix[full.size()],reality=new RationalMatrix[full.size()];
        for(int k=0;k<full.size();k++) { RationalMatrix op=full.get(k); skew[k]=op.subtract(op.transpose()); odd[k]=op.multiply(swap).add(swap.multiply(op)); reality[k]=real.multiply(op).subtract(op.multiply(real)); }
        for(int i=0;i<N;i++) for(int j=0;j<N;j++) { addRow(rows,entryRow(skew,i,j)); addRow(rows,entryRow(odd,i,j)); addRow(rows,entryRow(reality,i,j)); }
        List<RationalVector> pre=rows.isEmpty()?standardBasis(full.size()):new RationalMatrix(rows.toArray(new Rational[0][])).nullspace();
        List<RationalMatrix> preOps=new ArrayList<RationalMatrix>(); for(RationalVector v:pre) preOps.add(combine(full,v));
        // stage 2: every first-order equation, restricted to the stage-1 kernel
        int foRows=0; List<Rational[]> fo=new ArrayList<Rational[]>();
        for(RationalMatrix a:left) for(RationalMatrix b:opp) {
            RationalMatrix[] img=new RationalMatrix[preOps.size()];
            for(int k=0;k<preOps.size();k++) img[k]=firstOrderDefect(preOps.get(k),a,b);
            for(int i=0;i<N;i++) for(int j=0;j<N;j++) { foRows++; if(!preOps.isEmpty()) addRow(fo,entryRow(img,i,j)); }
        }
        List<RationalVector> coeff=preOps.isEmpty()?new ArrayList<RationalVector>():(fo.isEmpty()?standardBasis(preOps.size()):new RationalMatrix(fo.toArray(new Rational[0][])).nullspace());
        List<RationalVector> finalBasis=new ArrayList<RationalVector>(); List<RationalMatrix> finalOps=new ArrayList<RationalMatrix>();
        for(RationalVector c:coeff) { Rational[] x=new Rational[full.size()]; Arrays.fill(x,Rational.ZERO);
            for(int k=0;k<pre.size();k++) if(c.get(k).signum()!=0) for(int p=0;p<full.size();p++) x[p]=x[p].add(c.get(k).multiply(pre.get(k).get(p)));
            RationalVector v=new RationalVector(x); finalBasis.add(v); finalOps.add(combine(full,v)); }
        boolean verified=true; for(RationalMatrix D:finalOps) verified&=isDirac(D,swap,real,cplx,left,opp);
        RationalMatrix mix=zeroMatrix(N); for(int k=0;k<finalOps.size();k++) mix=mix.add(finalOps.get(k).scale(Rational.of(k+1,k+2)));
        boolean comb=finalOps.isEmpty()||isDirac(mix,swap,real,cplx,left,opp);
        // first-order space over complex-linear operators (complex generator pairs suffice for complex-linear D: L_{iE}=I L_E, R_{iE}=I R_E)
        List<Rational[]> foFull=new ArrayList<Rational[]>();
        for(int a=0;a<n*n;a++) for(int b=0;b<n*n;b++) {
            RationalMatrix la=left.get(a),rb=opp.get(b); RationalMatrix[] img=new RationalMatrix[full.size()];
            for(int k=0;k<full.size();k++) img[k]=firstOrderDefect(full.get(k),la,rb);
            for(int i=0;i<N;i++) for(int j=0;j<N;j++) addRow(foFull,entryRow(img,i,j));
        }
        int foDim=foFull.isEmpty()?full.size():full.size()-new RationalMatrix(foFull.toArray(new Rational[0][])).rank();
        List<RationalMatrix> normal=regularBlockBasis(n); boolean normalFirstOrder=true;
        for(RationalMatrix x:normal) for(RationalMatrix a:left) for(RationalMatrix b:opp) normalFirstOrder&=firstOrderDefect(x,a,b).isZero();
        boolean normalIsFo=normalFirstOrder&&spanDim(normal)==normal.size()&&normal.size()==foDim;
        int restricted=restrictedKernel(normal,swap,real,N);
        // closed form D_{H,K}
        List<RationalMatrix> closed=closedForm(n); List<RationalMatrix> union=new ArrayList<RationalMatrix>(finalOps); union.addAll(closed);
        boolean closedOk=spanDim(closed)==closed.size()&&spanDim(union)==finalOps.size()&&closed.size()==finalOps.size();
        boolean uOk=copyScalar(n,new int[][]{{1,-1},{1,1}},false),vOk=copyScalar(n,null,true);
        int width=Math.max(8,full.size()); Rational[][] out=new Rational[3+finalBasis.size()][width]; for(Rational[] row:out) Arrays.fill(row,Rational.ZERO);
        Rational[] r0={Rational.of(n),Rational.of(N),Rational.of(normal.size()),Rational.of(finalBasis.size()),flag(jSquare),flag(anti),flag(!finalBasis.isEmpty()),flag(verified)};
        Rational[] r1={Rational.of(full.size()),Rational.of(pre.size()),Rational.of(foDim),flag(normalIsFo),Rational.of(restricted),flag(restricted==finalBasis.size()),flag(antilinear),flag(orthogonal)};
        Rational[] r2={flag(orderZero),flag(rightAction),flag(closedOk),Rational.of(2*(n*n-1)),flag(uOk),flag(vOk),flag(comb),Rational.of(foRows)};
        System.arraycopy(r0,0,out[0],0,8); System.arraycopy(r1,0,out[1],0,8); System.arraycopy(r2,0,out[2],0,8);
        for(int k=0;k<finalBasis.size();k++) for(int p=0;p<full.size();p++) out[3+k][p]=finalBasis.get(k).get(p);
        return new RationalMatrix(out);
    }
    private static void addRow(List<Rational[]> rows,Rational[] row){ for(Rational x:row) if(x.signum()!=0) { rows.add(row); return; } }
    private static List<RationalVector> standardBasis(int m){ List<RationalVector> out=new ArrayList<RationalVector>(); for(int k=0;k<m;k++){ Rational[] x=new Rational[m]; Arrays.fill(x,Rational.ZERO); x[k]=Rational.ONE; out.add(new RationalVector(x)); } return out; }
    private static RationalMatrix zeroMatrix(int N){ Rational[][] z=new Rational[N][N]; for(Rational[] row:z) Arrays.fill(row,Rational.ZERO); return new RationalMatrix(z); }
    private static RationalMatrix combine(List<RationalMatrix> ops,RationalVector v){ RationalMatrix D=zeroMatrix(ops.get(0).rows()); for(int k=0;k<ops.size();k++) if(v.get(k).signum()!=0) D=D.add(ops.get(k).scale(v.get(k))); return D; }
    private static RationalMatrix firstOrderDefect(RationalMatrix D,RationalMatrix a,RationalMatrix b){ RationalMatrix once=D.multiply(a).subtract(a.multiply(D)); return once.multiply(b).subtract(b.multiply(once)); }
    private static int spanDim(List<RationalMatrix> ops){ if(ops.isEmpty()) return 0; int N=ops.get(0).rows(); Rational[][] m=new Rational[ops.size()][N*N];
        for(int k=0;k<ops.size();k++) for(int i=0;i<N;i++) for(int j=0;j<N;j++) m[k][i*N+j]=ops.get(k).get(i,j); return new RationalMatrix(m).rank(); }
    private static boolean isDirac(RationalMatrix D,RationalMatrix swap,RationalMatrix real,RationalMatrix cplx,List<RationalMatrix> left,List<RationalMatrix> opp){
        if(!D.equals(D.transpose())||!swap.multiply(D).equals(D.multiply(swap).scale(Rational.of(-1)))||!real.multiply(D).equals(D.multiply(real))||!cplx.multiply(D).equals(D.multiply(cplx))) return false;
        for(RationalMatrix a:left) for(RationalMatrix b:opp) if(!firstOrderDefect(D,a,b).isZero()) return false;
        return true; }
    /** Realified complex N/2 x N/2 matrix with a single entry 1 (or i) at (r,c). */
    private static RationalMatrix complexUnit(int n,int r,int c,boolean imag){ int h=2*n*n; RationalMatrix z=zeroMatrix(2*h); Rational[][] d=new Rational[2*h][2*h];
        for(int i=0;i<2*h;i++) for(int j=0;j<2*h;j++) d[i][j]=Rational.ZERO;
        if(!imag){ d[r][c]=Rational.ONE; d[h+r][h+c]=Rational.ONE; } else { d[r][h+c]=Rational.of(-1); d[h+r][c]=Rational.ONE; }
        return new RationalMatrix(d); }
    private static RationalMatrix complexStructure(int n){ int h=2*n*n; Rational[][] d=new Rational[2*h][2*h]; for(Rational[] row:d) Arrays.fill(row,Rational.ZERO);
        for(int i=0;i<h;i++){ d[i][h+i]=Rational.of(-1); d[h+i][i]=Rational.ONE; } return new RationalMatrix(d); }
    /** Real generators E_ab then iE_ab of the represented M_n(C), acting by left multiplication on both copies. */
    private static List<RationalMatrix> leftGenerators(int n){ int q=n*n,h=2*q,N=2*h; List<RationalMatrix> left=new ArrayList<RationalMatrix>();
        for(int im=0;im<2;im++) for(int a=0;a<n;a++) for(int b=0;b<n;b++){
            Rational[][] la=new Rational[N][N]; for(Rational[] row:la) Arrays.fill(row,Rational.ZERO);
            for(int copy=0;copy<2;copy++) for(int j=0;j<n;j++){ int r=copy*q+a*n+j,c=copy*q+b*n+j;
                if(im==0){la[r][c]=Rational.ONE;la[h+r][h+c]=Rational.ONE;} else {la[r][h+c]=Rational.of(-1);la[h+r][c]=Rational.ONE;} }
            left.add(new RationalMatrix(la)); }
        return left; }
    /** Right multiplication x -> x b on both copies, b=E_ab or iE_ab. */
    private static RationalMatrix rightMultiplication(int n,int a,int b,boolean imag){ int q=n*n,h=2*q,N=2*h; Rational[][] m=new Rational[N][N]; for(Rational[] row:m) Arrays.fill(row,Rational.ZERO);
        for(int copy=0;copy<2;copy++) for(int i=0;i<n;i++){ int r=copy*q+i*n+b,c=copy*q+i*n+a;
            if(!imag){ m[r][c]=Rational.ONE; m[h+r][h+c]=Rational.ONE; } else { m[r][h+c]=Rational.of(-1); m[h+r][c]=Rational.ONE; } }
        return new RationalMatrix(m); }
    private static int restrictedKernel(List<RationalMatrix> ops,RationalMatrix swap,RationalMatrix real,int N){
        List<Rational[]> rows=new ArrayList<Rational[]>(); RationalMatrix[] skew=new RationalMatrix[ops.size()],odd=new RationalMatrix[ops.size()],reality=new RationalMatrix[ops.size()];
        for(int k=0;k<ops.size();k++){ RationalMatrix op=ops.get(k); skew[k]=op.subtract(op.transpose()); odd[k]=op.multiply(swap).add(swap.multiply(op)); reality[k]=real.multiply(op).subtract(op.multiply(real)); }
        for(int i=0;i<N;i++) for(int j=0;j<N;j++){ addRow(rows,entryRow(skew,i,j)); addRow(rows,entryRow(odd,i,j)); addRow(rows,entryRow(reality,i,j)); }
        return rows.isEmpty()?ops.size():ops.size()-new RationalMatrix(rows.toArray(new Rational[0][])).rank(); }
    /** D_{H,K}=[[ad H, ad K],[-ad K,-ad H]] on the double, for H in a basis of traceless Hermitian and K of traceless anti-Hermitian matrices. */
    private static List<RationalMatrix> closedForm(int n){ List<RationalMatrix> out=new ArrayList<RationalMatrix>(); int q=n*n;
        List<Rational[][][]> herm=new ArrayList<Rational[][][]>(),aherm=new ArrayList<Rational[][][]>();
        for(int a=0;a<n;a++) for(int b=a+1;b<n;b++){
            herm.add(cm(n,new int[][]{{a,b,1,0},{b,a,1,0}})); herm.add(cm(n,new int[][]{{a,b,0,-1},{b,a,0,1}}));
            aherm.add(cm(n,new int[][]{{a,b,0,1},{b,a,0,1}})); aherm.add(cm(n,new int[][]{{a,b,1,0},{b,a,-1,0}})); }
        for(int k=1;k<n;k++){ herm.add(cm(n,new int[][]{{k,k,1,0},{0,0,-1,0}})); aherm.add(cm(n,new int[][]{{k,k,0,1},{0,0,0,-1}})); }
        for(Rational[][][] x:herm) out.add(blockDouble(n,adjoint(n,x),null,q));
        for(Rational[][][] x:aherm) out.add(blockDouble(n,null,adjoint(n,x),q));
        return out; }
    private static Rational[][][] cm(int n,int[][] entries){ Rational[][][] m=new Rational[2][n][n]; for(int p=0;p<2;p++) for(Rational[] row:m[p]) Arrays.fill(row,Rational.ZERO);
        for(int[] e:entries){ m[0][e[0]][e[1]]=m[0][e[0]][e[1]].add(Rational.of(e[2])); m[1][e[0]][e[1]]=m[1][e[0]][e[1]].add(Rational.of(e[3])); } return m; }
    /** Complex q x q matrix (re,im) of ad X = L_X - R_X on M_n in row-major coordinates. */
    private static Rational[][][] adjoint(int n,Rational[][][] x){ int q=n*n; Rational[][][] m=new Rational[2][q][q]; for(int p=0;p<2;p++) for(Rational[] row:m[p]) Arrays.fill(row,Rational.ZERO);
        for(int p=0;p<2;p++) for(int a=0;a<n;a++) for(int b=0;b<n;b++){ Rational v=x[p][a][b]; if(v.signum()==0) continue;
            for(int j=0;j<n;j++){ m[p][a*n+j][b*n+j]=m[p][a*n+j][b*n+j].add(v); m[p][j*n+b][j*n+a]=m[p][j*n+b][j*n+a].subtract(v); } }
        return m; }
    private static RationalMatrix blockDouble(int n,Rational[][][] diag,Rational[][][] off,int q){ int h=2*q,N=2*h; Rational[][] d=new Rational[N][N]; for(Rational[] row:d) Arrays.fill(row,Rational.ZERO);
        for(int bi=0;bi<2;bi++) for(int bj=0;bj<2;bj++){ Rational[][][] blk=bi==bj?diag:off; if(blk==null) continue; Rational sign=Rational.of((bi==bj?(bi==0?1:-1):(bi==0?1:-1)));
            for(int i=0;i<q;i++) for(int j=0;j<q;j++){ Rational re=blk[0][i][j].multiply(sign),im=blk[1][i][j].multiply(sign); int r=bi*q+i,c=bj*q+j;
                d[r][c]=re; d[h+r][h+c]=re; d[r][h+c]=im.negate(); d[h+r][c]=im; } }
        return new RationalMatrix(d); }
    /** U (x) 1 for a scalar 2x2 copy matrix: U=[[1,-1],[1,1]] (real) or V=diag(i,-i). Checks [U,J]=0, [U,left action]=0 and the conjugated swap. */
    private static boolean copyScalar(int n,int[][] u,boolean v){ int q=n*n,h=2*q,N=2*h; Rational[][] d=new Rational[N][N],dinv=new Rational[N][N];
        for(Rational[] row:d) Arrays.fill(row,Rational.ZERO); for(Rational[] row:dinv) Arrays.fill(row,Rational.ZERO);
        for(int k=0;k<q;k++){
            if(!v){ for(int a=0;a<2;a++) for(int b=0;b<2;b++){ d[a*q+k][b*q+k]=Rational.of(u[a][b]); d[h+a*q+k][h+b*q+k]=Rational.of(u[a][b]);
                    dinv[a*q+k][b*q+k]=Rational.of(u[b][a],2); dinv[h+a*q+k][h+b*q+k]=Rational.of(u[b][a],2); } }
            else { d[k][h+k]=Rational.of(-1); d[h+k][k]=Rational.ONE; d[q+k][h+q+k]=Rational.ONE; d[h+q+k][q+k]=Rational.of(-1);
                   dinv[k][h+k]=Rational.ONE; dinv[h+k][k]=Rational.of(-1); dinv[q+k][h+q+k]=Rational.of(-1); dinv[h+q+k][q+k]=Rational.ONE; } }
        RationalMatrix U=new RationalMatrix(d),Ui=new RationalMatrix(dinv); if(!U.multiply(Ui).equals(RationalMatrix.identity(N))) return false;
        RationalMatrix J=session38RealStructure(n),S=swapGrading(n); if(!U.multiply(J).equals(J.multiply(U))) return false;
        for(RationalMatrix a:leftGenerators(n)) if(!U.multiply(a).equals(a.multiply(U))) return false;
        RationalMatrix conj=U.multiply(S).multiply(Ui);
        if(v) return conj.equals(S.scale(Rational.of(-1)));
        Rational[][] g=new Rational[N][N]; for(Rational[] row:g) Arrays.fill(row,Rational.ZERO);
        for(int part=0;part<2;part++) for(int b=0;b<2;b++) for(int k=0;k<q;k++) g[part*h+b*q+k][part*h+b*q+k]=Rational.of(b==0?-1:1);
        return conj.equals(new RationalMatrix(g)); }
    private static Rational flag(boolean b){return b?Rational.ONE:Rational.ZERO;}
    private static boolean vectorZero(RationalVector v){for(int i=0;i<v.dimension();i++) if(v.get(i).signum()!=0) return false; return true;}
    private static Rational[] entryRow(RationalMatrix[] ops,int i,int j){
        Rational[] row=new Rational[ops.length];
        for(int k=0;k<ops.length;k++) row[k]=ops[k].get(i,j);
        return row;
    }
    static RationalMatrix swapGrading(int n){
        int q=n*n,N=4*q; Rational[][] g=new Rational[N][N];
        for(Rational[] row:g) Arrays.fill(row,Rational.ZERO);
        for(int part=0;part<2;part++) for(int b=0;b<2;b++) for(int k=0;k<q;k++) g[part*2*q+b*q+k][part*2*q+(1-b)*q+k]=Rational.ONE;
        return new RationalMatrix(g);
    }
    static RationalMatrix session38RealStructure(int n){
        int q=n*n,h=2*q,N=2*h; Rational[][] j=new Rational[N][N];
        for(Rational[] row:j) Arrays.fill(row,Rational.ZERO);
        for(int part=0;part<2;part++) for(int b=0;b<2;b++) for(int a=0;a<n;a++) for(int c=0;c<n;c++){
            int row=part*h+b*q+a*n+c,col=part*h+(1-b)*q+c*n+a;
            j[row][col]=Rational.of((b==0?-1:1)*(part==0?1:-1));
        }
        return new RationalMatrix(j);
    }
    private static List<RationalMatrix> regularBlockBasis(int n){
        List<RationalMatrix> ops=new ArrayList<RationalMatrix>();
        for(int src=0;src<2;src++) for(int dst=0;dst<2;dst++){
            for(int p=0;p<n;p++) for(int qq=0;qq<n;qq++) if(p!=qq) for(int im=0;im<2;im++) ops.add(leftOrRight(n,src,dst,p,qq,im==1,false,false));
            for(int k=1;k<n;k++) for(int im=0;im<2;im++) ops.add(leftOrRight(n,src,dst,k,k,im==1,false,true));
            for(int p=0;p<n;p++) for(int qq=0;qq<n;qq++) for(int im=0;im<2;im++) ops.add(leftOrRight(n,src,dst,p,qq,im==1,true,false));
        }
        return ops;
    }
    private static RationalMatrix leftOrRight(int n,int src,int dst,int p,int qq,boolean imag,boolean right,boolean traceFix){
        int q=n*n; Rational[][] re=new Rational[q][q],im=new Rational[q][q];
        for(int i=0;i<q;i++){Arrays.fill(re[i],Rational.ZERO);Arrays.fill(im[i],Rational.ZERO);}
        stamp(re,n,p,qq,right,Rational.ONE);
        if(traceFix) stamp(re,n,0,0,false,Rational.of(-1));
        return imag?embedBlock(n,src,dst,im,re):embedBlock(n,src,dst,re,im);
    }
    private static void stamp(Rational[][] m,int n,int p,int qq,boolean right,Rational value){
        if(!right){for(int b=0;b<n;b++) m[p*n+b][qq*n+b]=m[p*n+b][qq*n+b].add(value);}
        else for(int a=0;a<n;a++) m[a*n+qq][a*n+p]=m[a*n+qq][a*n+p].add(value);
    }
    private static RationalMatrix embedBlock(int n,int src,int dst,Rational[][] re,Rational[][] im){
        int q=n*n,N=4*q; Rational[][] d=new Rational[N][N];
        for(Rational[] row:d) Arrays.fill(row,Rational.ZERO);
        for(int i=0;i<q;i++) for(int j=0;j<q;j++){
            Rational rv=re[i][j],iv=im[i][j]; if(rv.signum()==0&&iv.signum()==0) continue;
            int rd=dst*q,cd=src*q,ri=2*q+dst*q,ci=2*q+src*q;
            d[rd+i][cd+j]=rv; d[rd+i][ci+j]=iv.negate(); d[ri+i][cd+j]=iv; d[ri+i][ci+j]=rv;
        }
        return new RationalMatrix(d);
    }
    public static FiniteDiracSpectralAction model(){return MODEL;}
    public RationalMatrix gamma(){return gamma;}
    public RationalMatrix realStructure(){return realStructure;}
    public RationalMatrix dirac(){return dirac;}
    public RationalMatrix higgsDirection(){return higgsDirection;}
    /** The block-odd direction was chosen so the trace polynomial has a positive quartic. It is not derived from a gauge orbit. */
    public boolean higgsDirectionIsAnsatz(){return true;}
    public int dimension(){return N;}
    /** Coefficient of phi^4 in Tr(D_A^4), with D_A = D + phi H and H the symmetrized Higgs direction. */
    public Rational quarticNumerator(){return quarticNumerator;}
    /** Coefficient of phi^2 in the legacy trace polynomial. Its negative sign
     * is NOT a physical tachyonic mass: D+phi H is not self-adjoint for phi!=0. */
    public Rational quadraticNumerator(){return quadraticNumerator;}
    public boolean quarticIsPositive(){return quarticNumerator.signum()>0;}

    public RationalMatrix fluctuated(Rational phi){
        return dirac.add(sampleFluctuation.scale(phi));
    }

    private static FiniteDiracSpectralAction build(){
        RationalMatrix gamma=gradingMatrix();
        RationalMatrix real=realStructureMatrix();
        RationalMatrix dirac=diracMatrix();
        // Legacy block-odd ansatz: H^2=-I and H^t=-H. The resulting negative
        // quadratic trace term cannot be promoted to a self-adjoint spectral Higgs action.
        RationalMatrix rawHiggs=blockSignature().multiply(dirac);
        RationalMatrix higgs=rawHiggs.add(real.multiply(rawHiggs).multiply(real)).scale(Rational.of(1,2));
        Rational constant=tracePolynomial(dirac,higgs,0);
        Rational atOne=tracePolynomial(dirac,higgs,1);
        Rational atTwo=tracePolynomial(dirac,higgs,2);
        // Tr = a + b phi^2 + c phi^4. Samples 0,1,2.
        Rational a=constant;
        Rational c=atTwo.subtract(a).subtract(atOne.subtract(a).multiply(Rational.of(4))).divide(Rational.of(12));
        Rational b=atOne.subtract(a).subtract(c);
        return new FiniteDiracSpectralAction(gamma,real,dirac,higgs,higgs,c,b);
    }
    private static Rational tracePolynomial(RationalMatrix dirac,RationalMatrix higgs,int phi){
        RationalMatrix fluctuated=dirac.add(higgs.scale(Rational.of(phi)));
        RationalMatrix square=fluctuated.multiply(fluctuated);
        return square.multiply(square).trace();
    }

    static RationalMatrix gradingMatrix(){
        int[] image=new int[N]; int[] sign=new int[N];
        for(int i=0;i<N;i++){image[i]=i;sign[i]=octonionIndex(i)<4?1:-1;}
        return permutation(image,sign);
    }
    static RationalMatrix realStructureMatrix(){
        int[] image=new int[N]; int[] sign=new int[N];
        for(int i=0;i<N;i++){image[i]=pack(block(i),quaternion(i),octonionIndex(i)^4,part(i));sign[i]=part(i)==0?1:-1;}
        return permutation(image,sign);
    }
    static RationalMatrix blockSignature(){
        int[] image=new int[N]; int[] sign=new int[N];
        for(int i=0;i<N;i++){image[i]=i;sign[i]=block(i)==0?1:-1;}
        return permutation(image,sign);
    }
    static RationalMatrix diracMatrix(){
        int[] image=new int[N]; int[] sign=new int[N];
        for(int i=0;i<N;i++){image[i]=pack(block(i)^1,quaternion(i),octonionIndex(i)^4,part(i));sign[i]=1;}
        return permutation(image,sign);
    }
    private static RationalMatrix permutation(int[] image,int[] sign){
        Rational[][] rows=new Rational[N][N];
        for(int r=0;r<N;r++) Arrays.fill(rows[r],Rational.ZERO);
        for(int c=0;c<N;c++) rows[image[c]][c]=sign[c]>0?Rational.ONE:Rational.ONE.negate();
        return new RationalMatrix(rows);
    }
    private static int complexCoordinate(int index){return index/2;}
    private static int block(int index){return complexCoordinate(index)/32;}
    private static int quaternion(int index){return (complexCoordinate(index)%32)/8;}
    private static int octonionIndex(int index){return complexCoordinate(index)%8;}
    private static int part(int index){return index%2;}
    private static int pack(int block,int quaternion,int octonion,int part){return 2*(block*32+quaternion*8+octonion)+part;}

    /** Left multiplication by a complex scalar, which is central in the coordinate representation. */
    public static RationalMatrix complexScalarMatrix(RationalComplex scalar){
        Rational[][] rows=new Rational[N][N];
        for(int r=0;r<N;r++) Arrays.fill(rows[r],Rational.ZERO);
        for(int c=0;c<64;c++){
            rows[2*c][2*c]=scalar.real; rows[2*c][2*c+1]=scalar.imaginary.negate();
            rows[2*c+1][2*c]=scalar.imaginary; rows[2*c+1][2*c+1]=scalar.real;
        }
        return new RationalMatrix(rows);
    }
    /** First-order defect of one associative-slice element against complex i, as a squared Frobenius norm. */
    public static Rational associativeSliceDefect(RationalDixonZ2 element){
        RationalMatrix dirac=model().dirac();
        RationalMatrix real=model().realStructure();
        RationalMatrix left=element.leftMultiplicationMatrix();
        RationalMatrix scalar=complexScalarMatrix(new RationalComplex(Rational.ZERO,Rational.ONE));
        RationalMatrix opposite=real.multiply(left).multiply(real);
        RationalMatrix defect=commutator(commutator(dirac,scalar),opposite);
        return frobenius(defect);
    }
    /** Conditional associative two-point real even spectral model on C^4
     * (8 real coordinates), not an algebra or matter sector derived from CCDR.
     * States (l,r) carry pi(a) by the left label and the opposite action by r. */
    public static RationalMatrix twoPointRepresentation(RationalComplex a,RationalComplex b) {
        Rational[][] out=smallZero();
        for(int r=0;r<2;r++)for(int l=0;l<2;l++)putComplex(out,2*r+l,2*r+l,l==0?a:b);
        return new RationalMatrix(out);
    }
    private static Rational[][] smallZero(){Rational[][] a=new Rational[8][8];for(Rational[] row:a)Arrays.fill(row,Rational.ZERO);return a;}
    private static void putComplex(Rational[][] a,int row,int col,RationalComplex z) {
        a[2*row][2*col]=z.real;a[2*row][2*col+1]=z.imaginary.negate();
        a[2*row+1][2*col]=z.imaginary;a[2*row+1][2*col+1]=z.real;
    }
    public static RationalMatrix twoPointRealStructure() {
        Rational[][] a=smallZero();
        for(int r=0;r<2;r++)for(int l=0;l<2;l++) {
            int from=2*r+l,to=2*l+r;a[2*to][2*from]=Rational.ONE;a[2*to+1][2*from+1]=Rational.of(-1);
        }
        return new RationalMatrix(a);
    }
    public static RationalMatrix twoPointGrading() {
        Rational[][] a=smallZero();
        for(int r=0;r<2;r++)for(int l=0;l<2;l++)for(int p=0;p<2;p++)a[2*(2*r+l)+p][2*(2*r+l)+p]=Rational.of(l==r?1:-1);
        return new RationalMatrix(a);
    }
    /** D(h)=L(h)+J L(h) J, L(h) changes only the left label.
     * D(h)^*=D(h) for every Gaussian rational h, unlike the legacy ansatz. */
    public static RationalMatrix twoPointDirac(RationalComplex h) {
        Rational[][] a=smallZero();
        RationalComplex hc=new RationalComplex(h.real,h.imaginary.negate());
        for(int r=0;r<2;r++){putComplex(a,2*r+1,2*r,h);putComplex(a,2*r,2*r+1,hc);}
        RationalMatrix left=new RationalMatrix(a),j=twoPointRealStructure();
        return left.add(j.multiply(left).multiply(j));
    }
    /** Row [realDim,orderZeroFailures,firstOrderFailures,selfAdjoint,JD=DJ,
     * oddGrading,Tr_real(D^2),Tr_real(D^4)]. No orientability, Poincare duality,
     * weak doublet, CCDR selection or Standard Model claim is made. */
    public static RationalMatrix twoPointSpectralCertificate(RationalComplex h) {
        RationalComplex zero=new RationalComplex(Rational.ZERO,Rational.ZERO),one=new RationalComplex(Rational.ONE,Rational.ZERO),i=new RationalComplex(Rational.ZERO,Rational.ONE);
        RationalMatrix[] algebra={twoPointRepresentation(one,zero),twoPointRepresentation(zero,one),twoPointRepresentation(i,zero),twoPointRepresentation(zero,i)};
        RationalMatrix j=twoPointRealStructure(),d=twoPointDirac(h),gamma=twoPointGrading();int orderZero=0,firstOrder=0;
        for(RationalMatrix a:algebra)for(RationalMatrix b:algebra) {
            RationalMatrix opposite=j.multiply(b.transpose()).multiply(j);
            if(!commutator(a,opposite).isZero())orderZero++;
            if(!commutator(commutator(d,a),opposite).isZero())firstOrder++;
        }
        RationalMatrix square=d.multiply(d);
        return new RationalMatrix(new Rational[][]{{Rational.of(8),Rational.of(orderZero),Rational.of(firstOrder),
                d.equals(d.transpose())?Rational.ONE:Rational.ZERO,j.multiply(d).equals(d.multiply(j))?Rational.ONE:Rational.ZERO,
                gamma.multiply(d).add(d.multiply(gamma)).isZero()?Rational.ONE:Rational.ZERO,square.trace(),square.multiply(square).trace()}});
    }

    /** Canonical factors [A|B] for the Hilbert-Schmidt projection of a supplied
     * operator on M_n(Q) onto D(X)=AX+XB. Vectorization is row-major (r*n+c).
     * tr(A)=0 fixes the scalar ambiguity. After complex extension these are
     * precisely the complex-linear first-order operators on the regular
     * M_n(C) bimodule. No algebra/module selection or spectral axiom is assumed.
     * This works on n^2 coordinates, NOT on an arbitrary n-dimensional module. */
    public static RationalMatrix regularBimoduleFirstOrderFactors(RationalMatrix operator) {
        int n=regularBimoduleSize(operator);
        Rational[][] factors=new Rational[n][2*n];
        Rational scalar=operator.trace().divide(Rational.of((long)n*n));
        for(int r=0;r<n;r++) for(int c=0;c<n;c++) {
            Rational left=Rational.ZERO,right=Rational.ZERO;
            for(int j=0;j<n;j++) {
                left=left.add(operator.get(r*n+j,c*n+j));
                right=right.add(operator.get(j*n+c,j*n+r));
            }
            factors[r][c]=left.divide(Rational.of(n)).subtract(r==c?scalar:Rational.ZERO);
            factors[r][n+c]=right.divide(Rational.of(n));
        }
        return new RationalMatrix(factors);
    }
    private static int regularBimoduleSize(RationalMatrix operator) {
        if(operator.rows()!=operator.columns()) throw mathematics.core.MathFailure.invalid("Square operator on M_n required");
        int n=(int)Math.sqrt(operator.rows());
        if(n*n!=operator.rows()) throw mathematics.core.MathFailure.invalid("Operator dimension must be n squared");
        return n;
    }
    /** Orthogonal projection onto all regular-bimodule first-order operators.
     * Fixed points, and only fixed points, satisfy [[D,L_a],R_b]=0 for all a,b.
     * Rational coefficients specify a real-coefficient slice; the proof extends
     * complex-linearly and does not test arbitrary anti-linear operators. */
    public static RationalMatrix regularBimoduleFirstOrderProjection(RationalMatrix operator) {
        int n=regularBimoduleSize(operator);
        RationalMatrix f=regularBimoduleFirstOrderFactors(operator);
        Rational[][] projected=new Rational[n*n][n*n];
        for(int r=0;r<n;r++) for(int c=0;c<n;c++) for(int k=0;k<n;k++) for(int l=0;l<n;l++)
            projected[r*n+c][k*n+l]=(c==l?f.get(r,k):Rational.ZERO)
                    .add(r==k?f.get(l,n+c):Rational.ZERO);
        return new RationalMatrix(projected);
    }

    /** Rows [i,a,j,b,mu] specify complete rectangular simple bimodule copies.
     * The represented algebra and module are supplied, not selected by CCDR. */
    private static int[][] bimoduleCoordinates(RationalMatrix descriptor) {
        if(descriptor.columns()!=5) throw mathematics.core.MathFailure.invalid("Bimodule descriptor needs five columns");
        int[][] c=new int[descriptor.rows()][5];
        java.util.Map<Integer,Integer> dims=new java.util.HashMap<>();
        java.util.Set<String> rows=new java.util.HashSet<>();
        for(int r=0;r<c.length;r++) {
            for(int k=0;k<5;k++) {
                try { c[r][k]=descriptor.get(r,k).numerator().intValueExact(); }
                catch(ArithmeticException e) {throw mathematics.core.MathFailure.invalid("Coordinate outside int range");}
                if(c[r][k]<0 || !descriptor.get(r,k).equals(Rational.of(c[r][k]))) throw mathematics.core.MathFailure.invalid("Nonnegative integer coordinates required");
                if((k==1 || k==3) && c[r][k]>=c.length) throw mathematics.core.MathFailure.invalid("Complete rectangle index exceeds module dimension");
            }
            if(!rows.add(java.util.Arrays.toString(c[r]))) throw mathematics.core.MathFailure.invalid("Duplicate bimodule coordinate");
            dims.put(c[r][0],Math.max(dims.getOrDefault(c[r][0],0),c[r][1]+1));
            dims.put(c[r][2],Math.max(dims.getOrDefault(c[r][2],0),c[r][3]+1));
        }
        for(int[] v:c) for(int a=0;a<dims.get(v[0]);a++) for(int b=0;b<dims.get(v[2]);b++)
            if(!rows.contains(java.util.Arrays.toString(new int[]{v[0],a,v[2],b,v[4]}))) throw mathematics.core.MathFailure.invalid("Incomplete bimodule rectangle");
        return c;
    }
    private static int coordinateIndex(int[][] c,int[] v) {
        for(int k=0;k<c.length;k++) if(java.util.Arrays.equals(c[k],v)) return k;
        throw mathematics.core.MathFailure.invalid("Missing bimodule coordinate");
    }
    private static RationalMatrix bimoduleExpectation(RationalMatrix d,int[][] c,boolean left) {
        int vertex=left?0:2,index=left?1:3;
        Rational[][] out=new Rational[c.length][c.length];
        for(int r=0;r<c.length;r++) for(int s=0;s<c.length;s++) {
            Rational sum=Rational.ZERO;
            if(c[r][vertex]==c[s][vertex] && c[r][index]==c[s][index]) {
                int n=0;for(int[] v:c) if(v[vertex]==c[r][vertex]) n=Math.max(n,v[index]+1);
                for(int a=0;a<n;a++) {
                    int[] vr=c[r].clone(),vs=c[s].clone();vr[index]=a;vs[index]=a;
                    sum=sum.add(d.get(coordinateIndex(c,vr),coordinateIndex(c,vs)));
                }
                sum=sum.divide(Rational.of(n));
            }
            out[r][s]=sum;
        }
        return new RationalMatrix(out);
    }
    /** Orthogonal first-order projection Pi=E_left+E_right-E_left E_right
     * on any supplied finite complex semisimple bimodule, rational slice. */
    public static RationalMatrix semisimpleBimoduleFirstOrderProjection(RationalMatrix operator,RationalMatrix descriptor) {
        int[][] c=bimoduleCoordinates(descriptor);
        if(operator.rows()!=c.length || operator.columns()!=c.length) throw mathematics.core.MathFailure.invalid("Operator/module shape mismatch");
        RationalMatrix l=bimoduleExpectation(operator,c,true),r=bimoduleExpectation(operator,c,false);
        return l.add(r).subtract(bimoduleExpectation(r,c,true));
    }
    /** Row: dim H, left/right/joint commutant dimensions, first-order dimension,
     * squared projection residual, squared idempotence defect. Complex dimensions. */
    public static RationalMatrix semisimpleBimoduleFirstOrderCertificate(RationalMatrix operator,RationalMatrix descriptor) {
        int[][] c=bimoduleCoordinates(descriptor); RationalMatrix p=semisimpleBimoduleFirstOrderProjection(operator,descriptor);
        java.util.Map<Integer,java.util.Set<String>> lm=new java.util.HashMap<>(),rm=new java.util.HashMap<>();
        java.util.Map<String,java.util.Set<Integer>> mult=new java.util.HashMap<>();
        for(int[] v:c) {
            lm.computeIfAbsent(v[0],k->new java.util.HashSet<>()).add(v[2]+":"+v[3]+":"+v[4]);
            rm.computeIfAbsent(v[2],k->new java.util.HashSet<>()).add(v[0]+":"+v[1]+":"+v[4]);
            mult.computeIfAbsent(v[0]+":"+v[2],k->new java.util.HashSet<>()).add(v[4]);
        }
        long dl=0,dr=0,di=0;
        for(java.util.Set<String> v:lm.values()) dl+=(long)v.size()*v.size();
        for(java.util.Set<String> v:rm.values()) dr+=(long)v.size()*v.size();
        for(java.util.Set<Integer> v:mult.values()) di+=(long)v.size()*v.size();
        return new RationalMatrix(new Rational[][]{{Rational.of(c.length),Rational.of(dl),Rational.of(dr),Rational.of(di),Rational.of(dl+dr-di),frobenius(operator.subtract(p)),frobenius(p.subtract(semisimpleBimoduleFirstOrderProjection(p,descriptor)))}});
    }

    /** Canonical lift on the supplied bifundamental module. Certificate row:
     * number of active factors, dim complex algebra, dim central potentials,
     * dim continuous lift kernel, dim compact gauge image, reverse-copy closure,
     * left faithfulness, right faithfulness. No physical group is selected. */
    public static RationalMatrix semisimpleBimoduleGaugeCertificate(RationalMatrix descriptor) {
        int[][] c=bimoduleCoordinates(descriptor);
        java.util.Map<Integer,Integer> dims=new java.util.TreeMap<>();
        java.util.Map<Integer,java.util.Set<Integer>> graph=new java.util.HashMap<>();
        java.util.Map<String,java.util.Set<Integer>> mult=new java.util.HashMap<>();
        java.util.Set<Integer> left=new java.util.HashSet<>(),right=new java.util.HashSet<>();
        for(int[] v:c) {
            dims.put(v[0],Math.max(dims.getOrDefault(v[0],0),v[1]+1));
            dims.put(v[2],Math.max(dims.getOrDefault(v[2],0),v[3]+1));
            graph.computeIfAbsent(v[0],k->new java.util.HashSet<>()).add(v[2]);
            graph.computeIfAbsent(v[2],k->new java.util.HashSet<>()).add(v[0]);
            mult.computeIfAbsent(v[0]+":"+v[2],k->new java.util.HashSet<>()).add(v[4]);
            left.add(v[0]);right.add(v[2]);
        }
        long algebra=0;for(int n:dims.values()) algebra+=(long)n*n;
        int components=0;java.util.Set<Integer> seen=new java.util.HashSet<>();
        for(int v:dims.keySet()) if(seen.add(v)) {
            components++;java.util.List<Integer> queue=new java.util.ArrayList<>();queue.add(v);
            for(int k=0;k<queue.size();k++)for(int w:graph.get(queue.get(k)))if(seen.add(w))queue.add(w);
        }
        boolean reverse=true;
        for(int[] v:c) if(!mult.containsKey(v[2]+":"+v[0]) || mult.get(v[0]+":"+v[2]).size()!=mult.get(v[2]+":"+v[0]).size()) reverse=false;
        return new RationalMatrix(new Rational[][]{{Rational.of(dims.size()),Rational.of(algebra),Rational.of(dims.size()),Rational.of(components),Rational.of(algebra-components),reverse?Rational.ONE:Rational.ZERO,left.size()==dims.size()?Rational.ONE:Rational.ZERO,right.size()==dims.size()?Rational.ONE:Rational.ZERO}});
    }

    /** Graded descriptor rows [i,a,j,b,mu,epsilon], epsilon=+/-1.
     * A supplied grading must be constant on each full simple rectangle.
     * It is signed Weyl bookkeeping, NOT a foundation-derived chirality. */
    private static int[][] gradedBimoduleCoordinates(RationalMatrix descriptor) {
        if(descriptor.columns()!=6) throw mathematics.core.MathFailure.invalid("Graded descriptor needs six columns");
        Rational[][] plain=new Rational[descriptor.rows()][5];
        for(int r=0;r<plain.length;r++)for(int k=0;k<5;k++)plain[r][k]=descriptor.get(r,k);
        int[][] c=bimoduleCoordinates(new RationalMatrix(plain));
        java.util.Map<String,Rational> signs=new java.util.HashMap<>();
        for(int r=0;r<c.length;r++) {
            Rational s=descriptor.get(r,5);
            if(!s.equals(Rational.ONE) && !s.equals(Rational.of(-1))) throw mathematics.core.MathFailure.invalid("Grading signs must be +/-1");
            String key=c[r][0]+":"+c[r][2]+":"+c[r][4];
            if(signs.containsKey(key) && !signs.get(key).equals(s)) throw mathematics.core.MathFailure.invalid("Grading must commute with both full simple actions");
            signs.put(key,s);
        }
        return c;
    }
    private static java.util.SortedMap<Integer,Integer> gradedDimensions(int[][] c) {
        java.util.SortedMap<Integer,Integer> n=new java.util.TreeMap<>();
        for(int[] v:c) {
            n.put(v[0],Math.max(n.getOrDefault(v[0],0),v[1]+1));
            n.put(v[2],Math.max(n.getOrDefault(v[2],0),v[3]+1));
        }
        return n;
    }
    private static int centralCharge(int[] coordinate,int factor) {
        return (coordinate[0]==factor?1:0)-(coordinate[2]==factor?1:0);
    }
    /** Exact local anomaly polynomial coefficients for supplied graded canonical
     * complex bifundamentals. Rows [kind,i,j,k,coefficient], labels sorted.
     * kind 0: coefficient of c_i in Tr Gamma C (j=k=-1).
     * kind 1: coefficient of c_i c_j c_k in Tr Gamma C^3, i<=j<=k;
     * includes the 1/3/6 permutation multiplicity, NOT a raw tensor entry.
     * kind 2: SU(n_i)^2 c_j coefficient with 2T(fund)=1 (k=-1), n_i>=2.
     * kind 3: SU(n_i)^3, fund index=1 (j=k=-1), n_i>=3.
     * kind 4: SU(2) global parity, both chiralities counted, j=k=-1.
     * Spectral J partners are not automatically independent physical Weyl fields.
     * No selected central subspace, hypercharge, or native algebra is supplied. */
    public static RationalMatrix semisimpleChiralAnomalyCoefficients(RationalMatrix descriptor) {
        int[][] c=gradedBimoduleCoordinates(descriptor);
        java.util.SortedMap<Integer,Integer> dims=gradedDimensions(c);
        Integer[] ids=dims.keySet().toArray(new Integer[0]);
        java.util.List<Rational[]> out=new java.util.ArrayList<>();
        for(int i:ids) {
            Rational sum=Rational.ZERO;
            for(int r=0;r<c.length;r++)sum=sum.add(descriptor.get(r,5).multiply(Rational.of(centralCharge(c[r],i))));
            out.add(new Rational[]{Rational.ZERO,Rational.of(i),Rational.of(-1),Rational.of(-1),sum});
        }
        for(int a=0;a<ids.length;a++)for(int b=a;b<ids.length;b++)for(int d=b;d<ids.length;d++) {
            int i=ids[a],j=ids[b],k=ids[d],multiplicity=a==d?1:(a==b || b==d?3:6);
            Rational sum=Rational.ZERO;
            for(int r=0;r<c.length;r++)sum=sum.add(descriptor.get(r,5).multiply(Rational.of((long)multiplicity*centralCharge(c[r],i)*centralCharge(c[r],j)*centralCharge(c[r],k))));
            out.add(new Rational[]{Rational.ONE,Rational.of(i),Rational.of(j),Rational.of(k),sum});
        }
        for(int i:ids)if(dims.get(i)>=2) {
            for(int j:ids) {
                Rational sum=Rational.ZERO;
                for(int r=0;r<c.length;r++) {
                    int legs=(c[r][0]==i?1:0)+(c[r][2]==i?1:0);
                    sum=sum.add(descriptor.get(r,5).multiply(Rational.of((long)legs*centralCharge(c[r],j))).divide(Rational.of(dims.get(i))));
                }
                out.add(new Rational[]{Rational.of(2),Rational.of(i),Rational.of(j),Rational.of(-1),sum});
            }
            Rational cubic=Rational.ZERO,count=Rational.ZERO;
            for(int r=0;r<c.length;r++) {
                cubic=cubic.add(descriptor.get(r,5).multiply(Rational.of(centralCharge(c[r],i))).divide(Rational.of(dims.get(i))));
                int legs=(c[r][0]==i?1:0)+(c[r][2]==i?1:0);
                count=count.add(Rational.of(legs).divide(Rational.of(dims.get(i))));
            }
            if(dims.get(i)>=3)out.add(new Rational[]{Rational.of(3),Rational.of(i),Rational.of(-1),Rational.of(-1),cubic});
            if(dims.get(i)==2) {
                if(!count.denominator().equals(java.math.BigInteger.ONE)) throw new IllegalStateException("Noninteger doublet index");
                out.add(new Rational[]{Rational.of(4),Rational.of(i),Rational.of(-1),Rational.of(-1),Rational.of(count.numerator().mod(java.math.BigInteger.valueOf(2)).longValue())});
            }
        }
        return new RationalMatrix(out.toArray(new Rational[0][]));
    }
    /** Rank-one-minimal-projection intersection Q_ij=Tr Gamma L(p_i)R(p_j).
     * Rows/columns are active simple-factor labels in ascending order. Not the
     * central-idempotent trace, which has extra n_i n_j factors. */
    public static RationalMatrix semisimpleChiralIntersection(RationalMatrix descriptor) {
        int[][] c=gradedBimoduleCoordinates(descriptor);java.util.SortedMap<Integer,Integer> dims=gradedDimensions(c);
        java.util.List<Integer> ids=new java.util.ArrayList<>(dims.keySet());
        Rational[][] out=new Rational[ids.size()][ids.size()];for(Rational[] row:out)Arrays.fill(row,Rational.ZERO);
        for(int r=0;r<c.length;r++) {
            int i=ids.indexOf(c[r][0]),j=ids.indexOf(c[r][2]);
            out[i][j]=out[i][j].add(descriptor.get(r,5).divide(Rational.of((long)dims.get(c[r][0])*dims.get(c[r][2]))));
        }
        return new RationalMatrix(out);
    }
    /** All odd complex-linear first-order operators, rational coefficient slice.
     * Does not impose a real structure or select a nonzero physical Dirac map. */
    public static RationalMatrix semisimpleGradedFirstOrderProjection(RationalMatrix operator,RationalMatrix descriptor) {
        int[][] c=gradedBimoduleCoordinates(descriptor);Rational[][] plain=new Rational[c.length][5];
        for(int r=0;r<c.length;r++)for(int k=0;k<5;k++)plain[r][k]=Rational.of(c[r][k]);
        RationalMatrix p=semisimpleBimoduleFirstOrderProjection(operator,new RationalMatrix(plain));
        Rational[][] out=new Rational[c.length][c.length];
        for(int r=0;r<c.length;r++)for(int s=0;s<c.length;s++)out[r][s]=descriptor.get(r,5).equals(descriptor.get(s,5))?Rational.ZERO:p.get(r,s);
        return new RationalMatrix(out);
    }
    /** Row [dim H,dim H+,dim H-,dim odd first-order space,opposite-J-closure,
     * rank minimal-projection intersection]. Dimensions are complex; closure
     * means existence of a chosen adjoint-exchange J with JGamma=-GammaJ. */
    public static RationalMatrix semisimpleGradedFirstOrderCertificate(RationalMatrix descriptor) {
        int[][] c=gradedBimoduleCoordinates(descriptor);java.util.SortedMap<Integer,Integer> dims=gradedDimensions(c);
        java.util.Map<Integer,long[]> left=new java.util.HashMap<>(),right=new java.util.HashMap<>();
        java.util.Map<String,int[]> copies=new java.util.HashMap<>();java.util.Set<String> seen=new java.util.HashSet<>();
        long plus=0,minus=0;
        for(int r=0;r<c.length;r++) {
            int[] v=c[r];int sign=descriptor.get(r,5).signum()>0?0:1;
            if(sign==0)plus++;else minus++;
            String copy=v[0]+":"+v[2]+":"+v[4];
            if(seen.add(copy)) {
                left.computeIfAbsent(v[0],k->new long[2])[sign]+=dims.get(v[2]);
                right.computeIfAbsent(v[2],k->new long[2])[sign]+=dims.get(v[0]);
                copies.computeIfAbsent(v[0]+":"+v[2],k->new int[2])[sign]++;
            }
        }
        java.math.BigInteger half=java.math.BigInteger.ZERO;
        for(long[] v:left.values())half=half.add(java.math.BigInteger.valueOf(v[0]).multiply(java.math.BigInteger.valueOf(v[1])));
        for(long[] v:right.values())half=half.add(java.math.BigInteger.valueOf(v[0]).multiply(java.math.BigInteger.valueOf(v[1])));
        boolean closure=true;
        for(int i:dims.keySet())for(int j:dims.keySet()) {
            int[] v=copies.getOrDefault(i+":"+j,new int[2]),w=copies.getOrDefault(j+":"+i,new int[2]);
            half=half.subtract(java.math.BigInteger.valueOf(v[0]).multiply(java.math.BigInteger.valueOf(v[1])));
            if(v[0]!=w[1] || v[1]!=w[0])closure=false;
        }
        Rational dimension=new Rational(half.multiply(java.math.BigInteger.valueOf(2)),java.math.BigInteger.ONE);
        return new RationalMatrix(new Rational[][]{{Rational.of(c.length),Rational.of(plus),Rational.of(minus),dimension,closure?Rational.ONE:Rational.ZERO,Rational.of(semisimpleChiralIntersection(descriptor).rank())}});
    }

    /** Pull back canonical anomalies to a SUPPLIED central subspace. Rows of
     * potentials are active factors in ascending label order; columns are its
     * abelian generators. Output uses the unrestricted coefficient convention,
     * but abelian indices now refer to columns. This selects no hypercharge. */
    public static RationalMatrix semisimpleRestrictedAnomalyCoefficients(RationalMatrix descriptor,RationalMatrix potentials) {
        int[][] c=gradedBimoduleCoordinates(descriptor);
        java.util.SortedMap<Integer,Integer> dims=gradedDimensions(c);
        java.util.List<Integer> ids=new java.util.ArrayList<>(dims.keySet());
        if(potentials.rows()!=ids.size())throw mathematics.core.MathFailure.invalid("One potential row per active factor required");
        int s=potentials.columns();Rational[][] charges=new Rational[c.length][s];
        for(int r=0;r<c.length;r++)for(int a=0;a<s;a++)charges[r][a]=potentials.get(ids.indexOf(c[r][0]),a).subtract(potentials.get(ids.indexOf(c[r][2]),a));
        java.util.List<Rational[]> out=new java.util.ArrayList<>();
        for(int a=0;a<s;a++) {
            Rational value=Rational.ZERO;
            for(int r=0;r<c.length;r++)value=value.add(descriptor.get(r,5).multiply(charges[r][a]));
            out.add(new Rational[]{Rational.ZERO,Rational.of(a),Rational.of(-1),Rational.of(-1),value});
        }
        for(int a=0;a<s;a++)for(int b=a;b<s;b++)for(int d=b;d<s;d++) {
            Rational value=Rational.ZERO;
            for(int r=0;r<c.length;r++)value=value.add(descriptor.get(r,5).multiply(charges[r][a]).multiply(charges[r][b]).multiply(charges[r][d]));
            int mult=a==d?1:(a==b||b==d?3:6);
            out.add(new Rational[]{Rational.ONE,Rational.of(a),Rational.of(b),Rational.of(d),value.multiply(Rational.of(mult))});
        }
        for(int i:ids)if(dims.get(i)>=2)for(int a=0;a<s;a++) {
            Rational value=Rational.ZERO;
            for(int r=0;r<c.length;r++) {
                int legs=(c[r][0]==i?1:0)+(c[r][2]==i?1:0);
                value=value.add(descriptor.get(r,5).multiply(charges[r][a]).multiply(Rational.of(legs)).divide(Rational.of(dims.get(i))));
            }
            out.add(new Rational[]{Rational.of(2),Rational.of(i),Rational.of(a),Rational.of(-1),value});
        }
        RationalMatrix full=semisimpleChiralAnomalyCoefficients(descriptor);
        for(int r=0;r<full.rows();r++)if(full.get(r,0).compareTo(Rational.of(3))>=0) {
            Rational[] row=new Rational[5];for(int a=0;a<5;a++)row[a]=full.get(r,a);out.add(row);
        }
        return new RationalMatrix(out.toArray(new Rational[0][]));
    }

    /** Factor-changing odd first-order scalar channels of a SUPPLIED graded
     * complex bimodule. Rows [i,k,j,mu_i,mu_k,epsilon_i,n_i,n_k,n_i*n_k,q_0,...],
     * i<k, common right spectator j; the block has identity on that spectator.
     * This is not the actual Omega rank or a list of same-factor adjoint blocks.
     * No channels: one zero row with i=k=j=-1, dimension0 (carrier sentinel).
     * Potentials are supplied active-factor rows, not a derived hypercharge. */
    public static RationalMatrix semisimpleOddScalarChannels(RationalMatrix descriptor,RationalMatrix potentials) {
        int[][] c=gradedBimoduleCoordinates(descriptor);
        java.util.SortedMap<Integer,Integer> dims=gradedDimensions(c);
        java.util.List<Integer> ids=new java.util.ArrayList<>(dims.keySet());
        if(potentials.rows()!=ids.size())throw mathematics.core.MathFailure.invalid("One potential row per active factor required");
        java.util.List<Integer> copies=new java.util.ArrayList<>();java.util.Set<String> seen=new java.util.HashSet<>();
        for(int r=0;r<c.length;r++)if(seen.add(c[r][0]+":"+c[r][2]+":"+c[r][4]))copies.add(r);
        java.util.List<Rational[]> out=new java.util.ArrayList<>();
        for(int r:copies)for(int s:copies)if(c[r][0]<c[s][0]&&c[r][2]==c[s][2]&&!descriptor.get(r,5).equals(descriptor.get(s,5))) {
            int i=c[r][0],k=c[s][0],ni=dims.get(i),nk=dims.get(k);Rational[] row=new Rational[9+potentials.columns()];
            row[0]=Rational.of(i);row[1]=Rational.of(k);row[2]=Rational.of(c[r][2]);row[3]=Rational.of(c[r][4]);row[4]=Rational.of(c[s][4]);
            row[5]=descriptor.get(r,5);row[6]=Rational.of(ni);row[7]=Rational.of(nk);row[8]=Rational.of((long)ni*nk);
            for(int a=0;a<potentials.columns();a++)row[9+a]=potentials.get(ids.indexOf(i),a).subtract(potentials.get(ids.indexOf(k),a));
            out.add(row);
        }
        if(out.isEmpty()){Rational[] row=new Rational[9+potentials.columns()];Arrays.fill(row,Rational.ZERO);row[0]=row[1]=row[2]=Rational.of(-1);out.add(row);}
        return new RationalMatrix(out.toArray(new Rational[0][]));
    }

    /** Actual represented span L(a)[D,L(b)] for supplied semisimple left data.
     * descriptor has five columns. Output columns are row-major flattened
     * operators. A zero space is one zero column (rank0), since the existing
     * matrix carrier requires positive dimensions. No first-order/J/physical
     * scalar constraints are silently imposed. Rational slice, complex span. */
    public static RationalMatrix semisimpleInnerOneFormBasis(RationalMatrix operator,RationalMatrix descriptor) {
        int[][] c=bimoduleCoordinates(descriptor);int n=c.length;
        if(operator.rows()!=n||operator.columns()!=n)throw mathematics.core.MathFailure.invalid("Operator/module shape mismatch");
        java.util.SortedMap<Integer,Integer> dims=gradedDimensions(c);
        java.util.List<RationalMatrix> actions=new java.util.ArrayList<>();
        for(int factor:dims.keySet())for(int a=0;a<dims.get(factor);a++)for(int b=0;b<dims.get(factor);b++) {
            Rational[][] x=new Rational[n][n];for(Rational[] row:x)Arrays.fill(row,Rational.ZERO);
            for(int r=0;r<n;r++)for(int t=0;t<n;t++)if(c[r][0]==factor&&c[t][0]==factor&&c[r][1]==a&&c[t][1]==b&&c[r][2]==c[t][2]&&c[r][3]==c[t][3]&&c[r][4]==c[t][4])x[r][t]=Rational.ONE;
            actions.add(new RationalMatrix(x));
        }
        mathematics.linear.RationalHomogeneousSystem span=new mathematics.linear.RationalHomogeneousSystem(n*n);
        java.util.List<Rational[]> basis=new java.util.ArrayList<>();
        for(RationalMatrix b:actions) {
            RationalMatrix db=commutator(operator,b);if(db.isZero())continue;
            for(RationalMatrix a:actions) {
                RationalMatrix form=a.multiply(db);Rational[] flat=new Rational[n*n];
                for(int r=0;r<n;r++)for(int t=0;t<n;t++)flat[r*n+t]=form.get(r,t);
                if(span.add(flat))basis.add(flat);
            }
        }
        Rational[][] out=new Rational[n*n][Math.max(1,basis.size())];
        for(Rational[] row:out)Arrays.fill(row,Rational.ZERO);
        for(int a=0;a<basis.size();a++)for(int r=0;r<n*n;r++)out[r][a]=basis.get(a)[r];
        return new RationalMatrix(out);
    }

    private static Rational frobenius(RationalMatrix matrix){
        Rational sum=Rational.ZERO;
        for(int r=0;r<matrix.rows();r++) for(int c=0;c<matrix.columns();c++) sum=sum.add(matrix.get(r,c).multiply(matrix.get(r,c)));
        return sum;
    }
    public static RationalMatrix commutator(RationalMatrix a,RationalMatrix b){
        return a.multiply(b).add(b.multiply(a).scale(Rational.ONE.negate()));
    }
}
