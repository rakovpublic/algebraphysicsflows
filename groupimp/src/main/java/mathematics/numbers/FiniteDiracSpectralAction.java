package mathematics.numbers;

import mathematics.linear.RationalMatrix;
import java.io.Serializable;
import java.util.Arrays;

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

    private static Rational frobenius(RationalMatrix matrix){
        Rational sum=Rational.ZERO;
        for(int r=0;r<matrix.rows();r++) for(int c=0;c<matrix.columns();c++) sum=sum.add(matrix.get(r,c).multiply(matrix.get(r,c)));
        return sum;
    }
    public static RationalMatrix commutator(RationalMatrix a,RationalMatrix b){
        return a.multiply(b).add(b.multiply(a).scale(Rational.ONE.negate()));
    }
}
