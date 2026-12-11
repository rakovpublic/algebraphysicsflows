package mathematics.topology;

import mathematics.core.MathFailure;
import mathematics.foundations.FiniteSet;
import mathematics.linear.IntegerMatrix;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.linear.IntegerVector;
import mathematics.linear.IntegerSmithNormalForm.Computation;
import mathematics.structures.AbelianGroupElement;
import mathematics.structures.AbelianGroupHomomorphism;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.*;

/** Homogeneous integral cochains in the lexicographic increasing-vertex simplex basis. */
public final class SimplicialCochain implements Serializable {
    private static final long serialVersionUID=1L;
    /** T929. Whitney k-form mass divided by the volume of ONE Euclidean four-simplex.
     * Input is its positive-definite edge Gram matrix based at vertex 0; increasing face orientation.
     * Exact rational integration: mean(lambda_i lambda_j)=(1+delta_ij)/30.
     * Global assembly must restore EACH simplex's volume; this normalized local matrix alone is NOT a global Hodge star.
     * Lorentzian metrics are rejected: a Wick choice or positive slice metric is additional input here. */
    public static RationalMatrix whitneyNormalizedMass(RationalMatrix gram,Rational degree) {
        if(gram.rows()!=4||gram.columns()!=4||!gram.equals(gram.transpose())) throw MathFailure.invalid("symmetric 4 by 4 Gram matrix required");
        if(!degree.denominator().equals(BigInteger.ONE)||degree.signum()<0||degree.compareTo(Rational.of(4))>0) throw MathFailure.invalid("Whitney degree 0..4");
        for(int k=1;k<=4;k++) {Rational[][] a=new Rational[k][k];for(int i=0;i<k;i++)for(int j=0;j<k;j++)a[i][j]=gram.get(i,j);if(new RationalMatrix(a).determinant().signum()<=0)throw MathFailure.invalid("positive metric required");}
        int k=degree.numerator().intValue();RationalMatrix inv=gram.inverse();Rational[][] dl=new Rational[5][4];
        for(int a=0;a<5;a++) for(int j=0;j<4;j++) dl[a][j]=a==0?Rational.of(-1):(a==j+1?Rational.ONE:Rational.ZERO);
        Rational[][] inner=new Rational[5][5];for(int a=0;a<5;a++)for(int b=0;b<5;b++){Rational sum=Rational.ZERO;for(int i=0;i<4;i++)for(int j=0;j<4;j++)sum=sum.add(dl[a][i].multiply(inv.get(i,j)).multiply(dl[b][j]));inner[a][b]=sum;}
        List<int[]> faces=new ArrayList<>();for(int mask=1;mask<32;mask++)if(Integer.bitCount(mask)==k+1){int[] f=new int[k+1];int p=0;for(int i=0;i<5;i++)if((mask&(1<<i))!=0)f[p++]=i;faces.add(f);}
        Collections.sort(faces,(a,b)->{for(int i=0;i<a.length;i++)if(a[i]!=b[i])return Integer.compare(a[i],b[i]);return 0;});
        int fac=1;for(int i=2;i<=k;i++)fac*=i;Rational[][] mass=new Rational[faces.size()][faces.size()];
        for(int a=0;a<faces.size();a++)for(int b=0;b<faces.size();b++){Rational sum=Rational.ZERO;int[] f=faces.get(a),g=faces.get(b);
            for(int r=0;r<=k;r++)for(int s=0;s<=k;s++){Rational det=Rational.ONE;if(k>0){Rational[][] minor=new Rational[k][k];int ii=0;for(int i=0;i<=k;i++)if(i!=r){int jj=0;for(int j=0;j<=k;j++)if(j!=s)minor[ii][jj++]=inner[f[i]][g[j]];ii++;}det=new RationalMatrix(minor).determinant();}
                sum=sum.add(det.multiply(Rational.of(((r+s)%2==0?1:-1)*(f[r]==g[s]?2:1),30)));}
            mass[a][b]=sum.multiply(Rational.of(fac*fac));}
        return new RationalMatrix(mass);
    }
    /** T929. Comparison model, not a native CDT metric: two Euclidean 4-simplices with the SAME supplied positive
     * Gram matrix, sharing the tetrahedron on vertices 0,1,2,3; the second simplex uses vertices 0,1,2,3,5. Degree-zero
     * normalized Whitney masses (1+delta_ij)/30 are summed with equal unit volume weights. Session 40 audit: the degree-zero
     * normalized mass is metric-INDEPENDENT (the Gram matrix only enters through validation), so this output is the same for
     * every positive Gram; the vertex orderings [0,1,2,3,4] and [0,1,2,3,5] induce the SAME orientation on the shared face,
     * so they are not an oriented gluing (irrelevant for this symmetric mass, relevant for any oriented construction).
     * Use whitney-two-simplex-assembly for distinct metrics, volume weights, all degrees and oriented gluing. Continuum
     * convergence is not claimed. */
    public static RationalMatrix whitneyTwoSimplexVertexMass(RationalMatrix gram) {
        RationalMatrix local=whitneyNormalizedMass(gram,Rational.ZERO); int[] map={0,1,2,3,5};
        Rational[][] assembled=new Rational[6][6]; for(Rational[] row:assembled) Arrays.fill(row,Rational.ZERO);
        for(int a=0;a<5;a++) for(int b=0;b<5;b++) {
            assembled[a][b]=assembled[a][b].add(local.get(a,b));
            assembled[map[a]][map[b]]=assembled[map[a]][map[b]].add(local.get(a,b));
        }
        return new RationalMatrix(assembled);
    }
    /** T929 (Session 40). Global Whitney k-form mass on the six-vertex complex sigma1=[0,1,2,3,4] u sigma2=[0,1,2,3,5], glued along
     * tau=[0,1,2,3] with the ORIENTED convention +sigma1, -sigma2 (opposite induced orientations on tau). data is 8x4: rows 0-3 the edge Gram
     * G1 of sigma1 (edges v_j-v_0, j=1..4), rows 4-7 the edge Gram G2 of sigma2 (vertex 5 in the fourth slot); v=[k,w1,w2] with degree k
     * and positive volume weights w_i. The shared-face metric must agree: the upper-left 3x3 blocks of G1 and G2 coincide (else invalid).
     * M = w1 E1^T N(G1) E1 + w2 E2^T N(G2) E2 with N the normalized local mass and E_i the increasing face embeddings (order preserving,
     * so no face-orientation signs enter). Output rows 0..F-1: M (F = number of k-faces, padded to width max(F,8)); last row:
     * [flag(shared-face compatible), flag(symmetric), flag(positive definite by leading minors), flag(new gluing orientations opposite on tau),
     *  flag(Session 39 orderings induce the SAME orientation on tau), flag(576 w1^2 = det G1: w1 is the Euclidean volume),
     *  flag(576 w2^2 = det G2), F]. PD proof: each local mass is PD on its faces and the two face sets cover all faces.
     * Supplied finite comparison model: the metrics and weights are inputs, not native CDT data; no continuum claim. */
    public static RationalMatrix whitneyTwoSimplexAssembly(RationalMatrix data,RationalVector v) {
        if(data.rows()!=8||data.columns()!=4) throw MathFailure.invalid("Supply an 8x4 matrix [G1;G2]");
        if(v.dimension()!=3) throw MathFailure.invalid("Supply [k,w1,w2]");
        Rational kr=v.get(0),w1=v.get(1),w2=v.get(2);
        if(w1.signum()<=0||w2.signum()<=0) throw MathFailure.invalid("volume weights must be positive");
        Rational[][] a=new Rational[4][4],b=new Rational[4][4]; for(int i=0;i<4;i++) for(int j=0;j<4;j++) { a[i][j]=data.get(i,j); b[i][j]=data.get(i+4,j); }
        RationalMatrix g1=new RationalMatrix(a),g2=new RationalMatrix(b);
        for(int i=0;i<3;i++) for(int j=0;j<3;j++) if(!g1.get(i,j).equals(g2.get(i,j))) throw MathFailure.invalid("shared-face metrics differ");
        RationalMatrix n1=whitneyNormalizedMass(g1,kr),n2=whitneyNormalizedMass(g2,kr); int k=kr.numerator().intValue();
        int[][] maps={{0,1,2,3,4},{0,1,2,3,5}}; List<List<Integer>> global=new ArrayList<>(); List<List<List<Integer>>> local=new ArrayList<>();
        for(int[] map:maps) { List<List<Integer>> faces=new ArrayList<>();
            for(int mask=1;mask<32;mask++) if(Integer.bitCount(mask)==k+1) { List<Integer> f=new ArrayList<>(); for(int i=0;i<5;i++) if((mask&(1<<i))!=0) f.add(map[i]); faces.add(f); }
            faces.sort((x,y)->{for(int i=0;i<x.size();i++) if(!x.get(i).equals(y.get(i))) return Integer.compare(x.get(i),y.get(i)); return 0;});
            local.add(faces); for(List<Integer> f:faces) if(!global.contains(f)) global.add(f); }
        global.sort((x,y)->{for(int i=0;i<x.size();i++) if(!x.get(i).equals(y.get(i))) return Integer.compare(x.get(i),y.get(i)); return 0;});
        int f=global.size(),w=Math.max(f,8); Rational[][] out=new Rational[f+1][w]; for(Rational[] row:out) Arrays.fill(row,Rational.ZERO);
        RationalMatrix[] ns={n1,n2}; Rational[] ws={w1,w2};
        for(int s=0;s<2;s++) { List<List<Integer>> faces=local.get(s);
            for(int x=0;x<faces.size();x++) for(int y=0;y<faces.size();y++) { int gx=global.indexOf(faces.get(x)),gy=global.indexOf(faces.get(y));
                out[gx][gy]=out[gx][gy].add(ns[s].get(x,y).multiply(ws[s])); } }
        boolean sym=true,pd=true; for(int i=0;i<f;i++) for(int j=0;j<f;j++) sym&=out[i][j].equals(out[j][i]);
        for(int m=1;m<=f;m++) { Rational[][] minor=new Rational[m][m]; for(int i=0;i<m;i++) for(int j=0;j<m;j++) minor[i][j]=out[i][j]; pd&=new RationalMatrix(minor).determinant().signum()>0; }
        // Induced orientation of tau=[0,1,2,3] from [v0..v4] is (-1)^(position of the omitted vertex)=(-1)^4=+1 for both orderings.
        int ind1=1,ind2=1,eps1=1,eps2=-1; boolean opposite=eps1*ind1+eps2*ind2==0,same=ind1==ind2;
        out[f]=new Rational[w]; Arrays.fill(out[f],Rational.ZERO);
        Rational[] flags={Rational.ONE,sym?Rational.ONE:Rational.ZERO,pd?Rational.ONE:Rational.ZERO,opposite?Rational.ONE:Rational.ZERO,same?Rational.ONE:Rational.ZERO,
            w1.multiply(w1).multiply(Rational.of(576)).equals(g1.determinant())?Rational.ONE:Rational.ZERO,w2.multiply(w2).multiply(Rational.of(576)).equals(g2.determinant())?Rational.ONE:Rational.ZERO,Rational.of(f)};
        for(int i=0;i<8;i++) out[f][i]=flags[i];
        return new RationalMatrix(out);
    }
    private final FiniteSimplicialComplex complex;
    private final BigInteger degree;
    private final IntegerVector coordinates;
    public SimplicialCochain(FiniteSimplicialComplex complex,BigInteger degree,IntegerVector coordinates) {
        this.complex=Objects.requireNonNull(complex); this.degree=Objects.requireNonNull(degree); this.coordinates=Objects.requireNonNull(coordinates);
        if(basis(complex,degree).size()!=coordinates.dimension()) throw MathFailure.undefined("Cochain coordinates must match the retained complex and degree");
    }
    private static void check(FiniteSimplicialComplex complex,BigInteger degree) {
        if(degree.signum()<0) throw MathFailure.undefined("Cochain degree must be nonnegative");
        if(complex.faces().size()>FiniteSimplicialMap.MAX_SIMPLICES)
            throw new MathFailure(MathFailure.Kind.IMPLEMENTATION_FAILURE,"Simplicial cochains allow at most 4096 nonempty simplices");
    }
    private static List<FiniteSet<Integer>> basis(FiniteSimplicialComplex complex,BigInteger degree) {
        check(complex,degree);
        return degree.compareTo(BigInteger.valueOf(complex.dimension()))>0?Collections.emptyList():IntegralSimplicialHomology.orderedBasis(complex,null,degree.intValueExact());
    }
    public FiniteSimplicialComplex complex() { return complex; }
    public BigInteger degree() { return degree; }
    public IntegerVector coordinates() { return coordinates; }
    public SimplicialCochain withCoordinates(IntegerVector values) { return new SimplicialCochain(complex,degree,values); }
    public static SimplicialCochain zero(FiniteSimplicialComplex complex,BigInteger degree) {
        return new SimplicialCochain(complex,degree,IntegerVector.zero(basis(complex,degree).size()));
    }
    public static SimplicialCochain unit(FiniteSimplicialComplex complex) {
        BigInteger[] values=new BigInteger[basis(complex,BigInteger.ZERO).size()]; Arrays.fill(values,BigInteger.ONE);
        return new SimplicialCochain(complex,BigInteger.ZERO,new IntegerVector(values));
    }
    public static List<SimplicialCochain> basisCochains(FiniteSimplicialComplex complex,BigInteger degree) {
        int size=basis(complex,degree).size(); List<SimplicialCochain> result=new ArrayList<>();
        for(int i=0;i<size;i++) { BigInteger[] values=new BigInteger[size]; Arrays.fill(values,BigInteger.ZERO); values[i]=BigInteger.ONE; result.add(new SimplicialCochain(complex,degree,new IntegerVector(values))); }
        return Collections.unmodifiableList(result);
    }
    private void sameComplex(SimplicialCochain other) {
        if(!complex.equals(other.complex)) throw MathFailure.undefined("Cochains must retain the same labelled complex");
    }
    private void sameDegree(SimplicialCochain other) {
        sameComplex(other); if(!degree.equals(other.degree)) throw MathFailure.undefined("Additive cochain operations require the same degree");
    }
    public SimplicialCochain add(SimplicialCochain other) { sameDegree(other); return withCoordinates(coordinates.add(other.coordinates)); }
    public SimplicialCochain subtract(SimplicialCochain other) { return add(other.negate()); }
    public SimplicialCochain scale(BigInteger scalar) { return withCoordinates(coordinates.scale(scalar)); }
    public SimplicialCochain negate() { return scale(BigInteger.ONE.negate()); }
    public boolean isZero() { return coordinates.equals(IntegerVector.zero(coordinates.dimension())); }
    public BigInteger evaluate(IntegerVector chain) { return coordinates.dot(chain); }
    private static IntegerMatrix dualBoundary(FiniteSimplicialComplex complex,BigInteger boundaryDegree,Computation work) {
        check(complex,boundaryDegree); IntegerMatrix boundary=complex.integralBoundaryMatrix(boundaryDegree);
        work.use((long)boundary.rows()*boundary.columns()); return boundary.transpose();
    }
    private IntegerVector differential(Computation work) { return work.apply(dualBoundary(complex,degree.add(BigInteger.ONE),work),coordinates); }
    public SimplicialCochain coboundary() { return new SimplicialCochain(complex,degree.add(BigInteger.ONE),differential(new Computation())); }
    boolean isCocycle(Computation work) { IntegerVector value=differential(work); return value.equals(IntegerVector.zero(value.dimension())); }
    public boolean isCocycle() { return isCocycle(new Computation()); }
    public boolean isCoboundary() { Computation work=new Computation(); return work.hasSolution(dualBoundary(complex,degree,work),coordinates); }
    /** Coordinates of one primitive in C^(degree-1); at degree zero only the zero cochain has the empty primitive. */
    public IntegerVector coboundingCoordinates() { Computation work=new Computation(); return work.solve(dualBoundary(complex,degree,work),coordinates); }
    public boolean cohomologous(SimplicialCochain other) {
        sameDegree(other); Computation work=new Computation();
        if(!isCocycle(work) || !other.isCocycle(work)) throw MathFailure.undefined("Cohomology comparison requires two cocycles");
        return work.hasSolution(dualBoundary(complex,degree,work),coordinates.add(other.coordinates.scale(BigInteger.ONE.negate())));
    }
    /** Alexander-Whitney front/back product, with the shared vertex at the left degree. */
    public SimplicialCochain cup(SimplicialCochain other) { return cup(other,new Computation()); }
    private SimplicialCochain cup(SimplicialCochain other,Computation work) {
        sameComplex(other); BigInteger total=degree.add(other.degree); List<FiniteSet<Integer>> resultBasis=basis(complex,total);
        return new SimplicialCochain(complex,total,cupCoordinates(basis(complex,degree),coordinates,basis(complex,other.degree),other.coordinates,resultBasis,degree,work));
    }
    /** Missing input faces represent zero, allowing the same formula on relative quotient bases. */
    static IntegerVector cupCoordinates(List<FiniteSet<Integer>> firstBasis,IntegerVector firstValues,
                                        List<FiniteSet<Integer>> secondBasis,IntegerVector secondValues,
                                        List<FiniteSet<Integer>> resultBasis,BigInteger firstDegree,Computation work) {
        if(resultBasis.isEmpty()) return IntegerVector.zero(0);
        Map<FiniteSet<Integer>,BigInteger> first=values(firstBasis,firstValues),second=values(secondBasis,secondValues);
        int split=firstDegree.intValueExact(); BigInteger[] result=new BigInteger[resultBasis.size()];
        for(int i=0;i<result.length;i++) {
            List<Integer> labels=IntegralSimplicialHomology.vertices(resultBasis.get(i)); work.use(labels.size());
            result[i]=first.getOrDefault(new FiniteSet<>(labels.subList(0,split+1)),BigInteger.ZERO)
                    .multiply(second.getOrDefault(new FiniteSet<>(labels.subList(split,labels.size())),BigInteger.ZERO));
        }
        return new IntegerVector(result);
    }
    private static Map<FiniteSet<Integer>,BigInteger> values(List<FiniteSet<Integer>> faces,IntegerVector coordinates) {
        Map<FiniteSet<Integer>,BigInteger> result=new HashMap<>();
        for(int i=0;i<faces.size();i++) result.put(faces.get(i),coordinates.get(i)); return result;
    }
    public static IntegralHomology cohomology(FiniteSimplicialComplex complex,BigInteger degree) { return cohomology(complex,degree,new Computation()); }
    static IntegralHomology cohomology(FiniteSimplicialComplex complex,BigInteger degree,Computation work) {
        check(complex,degree);
        return new IntegralHomology(dualBoundary(complex,degree.add(BigInteger.ONE),work),dualBoundary(complex,degree,work),work);
    }
    public IntegralHomology cohomology() { return cohomology(complex,degree); }
    public static List<IntegralHomology> cohomologyDegrees(FiniteSimplicialComplex complex) {
        check(complex,BigInteger.ZERO); Computation work=new Computation(); List<IntegralHomology> result=new ArrayList<>();
        for(int k=0;k<=complex.dimension();k++) result.add(cohomology(complex,BigInteger.valueOf(k),work)); return Collections.unmodifiableList(result);
    }
    public AbelianGroupElement classOf() { Computation work=new Computation(); return cohomology(complex,degree,work).classOf(coordinates,work); }
    public SimplicialCochain representative(AbelianGroupElement element) {
        Computation work=new Computation(); return withCoordinates(cohomology(complex,degree,work).representative(element,work));
    }
    public List<SimplicialCochain> cocycleGenerators() {
        Computation work=new Computation(); List<SimplicialCochain> result=new ArrayList<>();
        for(IntegerVector generator : cohomology(complex,degree,work).generators(work)) result.add(withCoordinates(generator)); return Collections.unmodifiableList(result);
    }
    public AbelianGroupElement cupClass(SimplicialCochain other) {
        sameComplex(other); Computation work=new Computation();
        if(!isCocycle(work) || !other.isCocycle(work)) throw MathFailure.undefined("Cup product of classes requires two cocycles");
        SimplicialCochain product=cup(other,work); return cohomology(complex,product.degree,work).classOf(product.coordinates,work);
    }
    public SimplicialCochain pullback(FiniteSimplicialMap map) {
        if(!complex.equals(map.target())) throw MathFailure.undefined("Pullback requires the cochain's full complex to equal the map target");
        Computation work=new Computation(); return new SimplicialCochain(map.source(),degree,work.apply(map.chainMatrix(degree,work).transpose(),coordinates));
    }
    /** Contravariant H^k(target)->H^k(source), retaining both cohomology presentations. */
    public static AbelianGroupHomomorphism cohomologyMap(FiniteSimplicialMap map,BigInteger degree) { return cohomologyMap(map,degree,new Computation()); }
    static AbelianGroupHomomorphism cohomologyMap(FiniteSimplicialMap map,BigInteger degree,Computation work) {
        IntegralHomology from=cohomology(map.target(),degree,work),to=map.source().equals(map.target())?from:cohomology(map.source(),degree,work);
        return from.inducedMap(to,map.chainMatrix(degree,work).transpose(),work);
    }
    public static List<AbelianGroupHomomorphism> cohomologyMaps(FiniteSimplicialMap map) {
        Computation work=new Computation(); List<AbelianGroupHomomorphism> result=new ArrayList<>();
        for(int k=0;k<=Math.max(map.source().dimension(),map.target().dimension());k++) result.add(cohomologyMap(map,BigInteger.valueOf(k),work)); return Collections.unmodifiableList(result);
    }
    @Override public boolean equals(Object other) {
        if(!(other instanceof SimplicialCochain)) return false; SimplicialCochain c=(SimplicialCochain)other;
        return complex.equals(c.complex) && degree.equals(c.degree) && coordinates.equals(c.coordinates);
    }
    @Override public int hashCode() { return Objects.hash(complex,degree,coordinates); }
    @Override public String toString() { return "SimplicialCochain(complex="+complex+", degree="+degree+", coordinates="+coordinates+")"; }
}
