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
    /** T925.D. Supplied unordered double of the regular bimodule of one matrix factor, NOT a native carrier.
     * Input [n], n=1 or 2. Grading is the copy swap. J is the Session 38 real structure.
     * Solutions are complex-linear, self-adjoint, swap-odd and J-even, in the blockwise L_A+R_B normal form.
     * Row 0: [n, realDim, parameterCount, solutionDim, J squared to -1, J anticommutes with the swap, nonzero witness, witness obeys every matrix-unit first-order equation].
     * Row 1: up to eight coordinates of one kernel vector. Nonzero solutions are an alternative under the supplied double. */
    public static RationalMatrix unorderedDoubleSwapDirac(RationalVector in) {
        if(in.dimension()!=1||!in.get(0).denominator().equals(java.math.BigInteger.ONE)) throw mathematics.core.MathFailure.invalid("Supply [n]");
        int n=in.get(0).numerator().intValue();
        if(n<1||n>2) throw mathematics.core.MathFailure.invalid("n must be 1 or 2");
        int q=n*n,N=4*q;
        RationalMatrix swap=swapGrading(n),real=session38RealStructure(n);
        boolean jSquare=real.multiply(real).equals(RationalMatrix.identity(N).scale(Rational.of(-1)));
        boolean anti=real.multiply(swap).equals(swap.multiply(real).scale(Rational.of(-1)));
        List<RationalMatrix> ops=regularBlockBasis(n);
        List<Rational[]> rows=new ArrayList<Rational[]>();
        RationalMatrix[] skew=new RationalMatrix[ops.size()],odd=new RationalMatrix[ops.size()],reality=new RationalMatrix[ops.size()];
        for(int k=0;k<ops.size();k++) {
            RationalMatrix op=ops.get(k);
            skew[k]=op.subtract(op.transpose());
            odd[k]=op.multiply(swap).add(swap.multiply(op));
            reality[k]=real.multiply(op).subtract(op.multiply(real));
        }
        for(int i=0;i<N;i++) for(int j=0;j<N;j++) {
            rows.add(entryRow(skew,i,j)); rows.add(entryRow(odd,i,j)); rows.add(entryRow(reality,i,j));
        }
        List<RationalVector> kernel=new RationalMatrix(rows.toArray(new Rational[0][])).nullspace();
        RationalVector witness=null;
        for(RationalVector v:kernel) if(!vectorZero(v)) { witness=v; break; }
        if(witness==null) { Rational[] z=new Rational[Math.max(ops.size(),1)]; Arrays.fill(z,Rational.ZERO); witness=new RationalVector(z); }
        boolean equations=vectorZero(witness);
        if(!equations) {
            Rational[][] zeroRows=new Rational[N][N]; for(Rational[] row:zeroRows) Arrays.fill(row,Rational.ZERO);
            RationalMatrix D=new RationalMatrix(zeroRows);
            for(int k=0;k<ops.size();k++) if(witness.get(k).signum()!=0) D=D.add(ops.get(k).scale(witness.get(k)));
            equations=D.equals(D.transpose()) && swap.multiply(D).equals(D.multiply(swap).scale(Rational.of(-1)))
                    && real.multiply(D).equals(D.multiply(real)) && firstOrderOnMatrixUnits(n,D,real);
        }
        Rational[] coords=new Rational[8]; Arrays.fill(coords,Rational.ZERO);
        for(int k=0;k<coords.length&&k<witness.dimension();k++) coords[k]=witness.get(k);
        return new RationalMatrix(new Rational[][]{
                {Rational.of(n),Rational.of(N),Rational.of(ops.size()),Rational.of(kernel.size()),flag(jSquare),flag(anti),flag(!vectorZero(witness)),flag(equations)},
                coords});
    }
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
    private static boolean firstOrderOnMatrixUnits(int n,RationalMatrix dirac,RationalMatrix real){
        int q=n*n,h=2*q,N=2*h; RationalMatrix inverseJ=real.scale(Rational.of(-1));
        List<RationalMatrix> left=new ArrayList<RationalMatrix>();
        for(int im=0;im<2;im++) for(int a=0;a<n;a++) for(int b=0;b<n;b++){
            Rational[][] la=new Rational[N][N]; for(Rational[] row:la) Arrays.fill(row,Rational.ZERO);
            for(int copy=0;copy<2;copy++) for(int j=0;j<n;j++){
                int r=copy*q+a*n+j,c=copy*q+b*n+j;
                if(im==0){la[r][c]=Rational.ONE;la[h+r][h+c]=Rational.ONE;}
                else {la[r][h+c]=Rational.of(-1);la[h+r][c]=Rational.ONE;}
            }
            left.add(new RationalMatrix(la));
        }
        for(RationalMatrix a:left) for(RationalMatrix b:left){
            RationalMatrix right=real.multiply(b).multiply(inverseJ);
            RationalMatrix once=dirac.multiply(a).subtract(a.multiply(dirac));
            if(!once.multiply(right).subtract(right.multiply(once)).isZero()) return false;
        }
        return true;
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
