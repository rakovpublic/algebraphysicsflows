package mathematics;

import algebra.concrete.ConcreteMathematics;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.calculus.Polynomial;
import java.math.BigInteger;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;

/** E1/F1/F3/F4: Wedderburn data of group algebras vs character theory, radicals, double commutant, exact Jordan/spectral data vs constructed normal forms. */
public class Campaign32MatrixAlgebraSpectralExactTest {
    static RationalMatrix perm(int... p){ int n=p.length; long[][] a=new long[n][n]; for(int i=0;i<n;i++) a[p[i]][i]=1; return matrix(a); }
    static int phi(int n){ int r=0; for(int k=1;k<=n;k++) if(BigInteger.valueOf(k).gcd(BigInteger.valueOf(n)).intValue()==1) r++; return r; }
    static List<Integer> sorted(List<int[]> d,int c){ List<Integer> o=new ArrayList<>(); for(int[] x:d) o.add(x[c]); Collections.sort(o); return o; }
    @Test public void cyclicGroupAlgebrasSplitIntoCyclotomicFields(){
        for(int n=2;n<=8;n++){ int[] p=new int[n]; for(int i=0;i<n;i++) p[i]=(i+1)%n; MatrixAlgebraStructure a=new MatrixAlgebraStructure(Collections.singletonList(perm(p)));
            List<Integer> expected=new ArrayList<>(); for(int d=1;d<=n;d++) if(n%d==0) expected.add(phi(d)); Collections.sort(expected);
            assertEquals(n,a.dimension()); assertTrue(a.isSemisimple()); assertEquals(expected,sorted(a.blockData(),1)); assertEquals(expected.size(),a.centralIdempotents().size()); }
    }
    @Test public void symmetricGroupAlgebraMatchesCharacterTable(){
        int[][] els={{0,1,2},{1,0,2},{0,2,1},{2,1,0},{1,2,0},{2,0,1}}; List<RationalMatrix> reg=new ArrayList<>();
        for(int g:new int[]{1,4}){ int[] p=new int[6]; for(int h=0;h<6;h++){ int[] c=new int[3]; for(int i=0;i<3;i++) c[i]=els[g][els[h][i]]; for(int k=0;k<6;k++) if(Arrays.equals(els[k],c)) p[h]=k; } reg.add(perm(p)); }
        MatrixAlgebraStructure a=new MatrixAlgebraStructure(reg); // irreps of S3 over Q: dims 1,1,2 (all absolutely irreducible) => blocks M1,M1,M2
        assertEquals(6,a.dimension()); assertEquals(Arrays.asList(1,1,4),sorted(a.blockData(),0)); assertEquals(Arrays.asList(1,1,2),sorted(a.blockData(),2)); assertEquals(3,a.center().size());
        assertTrue(a.equalsBicommutant()); assertTrue(a.isStarClosed()); assertFalse(a.isFactor());
    }
    @Test public void quaternionsAreADivisionFactor(){
        MatrixAlgebraStructure h=new MatrixAlgebraStructure(Arrays.asList(matrix(new long[][]{{0,-1,0,0},{1,0,0,0},{0,0,0,-1},{0,0,1,0}}),matrix(new long[][]{{0,0,-1,0},{0,0,0,1},{1,0,0,0},{0,-1,0,0}})));
        assertEquals(4,h.dimension()); assertTrue(h.isFactor()); assertEquals(1,h.blockData().size()); assertArrayEquals(new int[]{4,1,2},h.blockData().get(0)); assertEquals(4,h.commutant().size()); // commutant = opposite quaternions
    }
    @Test public void radicalsOfTriangularAlgebrasAndBicommutant(){
        for(int n=2;n<=4;n++){ List<RationalMatrix> g=new ArrayList<>(); for(int i=0;i<n;i++) for(int j=i;j<n;j++){ long[][] e=new long[n][n]; e[i][j]=1; g.add(matrix(e)); }
            MatrixAlgebraStructure t=new MatrixAlgebraStructure(g); assertEquals(n*(n+1)/2,t.dimension()); assertEquals(n*(n-1)/2,t.radical().size()); assertFalse(t.isSemisimple()); assertFalse(t.equalsBicommutant());
            assertEquals(n,t.blockData().size()); assertEquals(1,t.centralIdempotents().size()); }
    }
    @Test public void jordanDataRecoveredFromConjugatedNormalForms(){
        Random rnd=new Random(11);
        // J = J_3(1) + J_1(1) + J_2(-2) + companion(x^2+1) block repeated in a 2x2 Jordan block (4x4)
        long[][] j=new long[10][10]; j[0][0]=1;j[0][1]=1;j[1][1]=1;j[1][2]=1;j[2][2]=1; j[3][3]=1; j[4][4]=-2;j[4][5]=1;j[5][5]=-2;
        int[][] c={{6,7},{8,9}}; j[6][7]=-1;j[7][6]=1;j[8][9]=-1;j[9][8]=1; j[6][8]=1;j[7][9]=1;
        RationalMatrix J=matrix(j),P; do { long[][] p=new long[10][10]; for(int a=0;a<10;a++) for(int b=0;b<10;b++) p[a][b]=rnd.nextInt(5)-2; P=matrix(p); } while(P.determinant().signum()==0);
        RationalMatrix A=P.multiply(J).multiply(P.inverse());
        Map<Polynomial,Integer> f=MatrixAlgebraStructure.characteristicFactors(A);
        assertEquals(Integer.valueOf(4),f.get(Campaign32NativeTestSupport.poly(-1,1))); assertEquals(Integer.valueOf(2),f.get(Campaign32NativeTestSupport.poly(2,1))); assertEquals(Integer.valueOf(2),f.get(Campaign32NativeTestSupport.poly(1,0,1)));
        assertEquals(Arrays.asList(3,1),MatrixAlgebraStructure.jordanPartition(A,Campaign32NativeTestSupport.poly(-1,1)));
        assertEquals(Arrays.asList(2),MatrixAlgebraStructure.jordanPartition(A,Campaign32NativeTestSupport.poly(2,1)));
        assertEquals(Arrays.asList(2),MatrixAlgebraStructure.jordanPartition(A,Campaign32NativeTestSupport.poly(1,0,1)));
        RationalMatrix[] sn=MatrixAlgebraStructure.jordanChevalley(A); assertEquals(A,sn[0].add(sn[1])); assertEquals(sn[0].multiply(sn[1]),sn[1].multiply(sn[0]));
        assertTrue(MatrixAlgebraStructure.diagonalizableOverAlgebraicClosure(sn[0])); assertFalse(MatrixAlgebraStructure.diagonalizableOverAlgebraicClosure(A));
        // the semisimple part of J (block-diagonal model) is known exactly: conjugate back
        long[][] s=j.clone(); for(int a=0;a<10;a++) s[a]=j[a].clone(); s[0][1]=0;s[1][2]=0;s[4][5]=0;s[6][8]=0;s[7][9]=0;
        assertEquals(P.multiply(matrix(s)).multiply(P.inverse()),sn[0]);
        int total=0; for(RationalMatrix p:MatrixAlgebraStructure.primaryProjections(A)) total+=p.rank(); assertEquals(10,total);
    }
    @Test public void bornRuleAndUncertaintyForRationalStates(){
        RationalMatrix sz=matrix(new long[][]{{1,0},{0,-1}}),sx=matrix(new long[][]{{0,1},{1,0}});
        RationalMatrix rho=new RationalMatrix(new Rational[][]{{Rational.of(3,4),Rational.of(1,4)},{Rational.of(1,4),Rational.of(1,4)}});
        List<Rational> mu=MatrixAlgebraStructure.spectralMeasure(sz,rho); Rational sum=Rational.ZERO; for(Rational r:mu) sum=sum.add(r); assertEquals(Rational.ONE,sum);
        assertEquals(Rational.of(1,2),MatrixAlgebraStructure.expectation(sz,rho)); assertEquals(Rational.of(3,4),MatrixAlgebraStructure.variance(sz,rho)); assertEquals(Rational.of(1,2),MatrixAlgebraStructure.uncertaintyGap(sz,sx,rho));
        Random rnd=new Random(3);
        for(int t=0;t<20;t++){ long[][] v=new long[3][2]; for(long[] r:v){ r[0]=rnd.nextInt(7)-3; r[1]=rnd.nextInt(7)-3; } RationalMatrix V=matrix(v); RationalMatrix g=V.multiply(V.transpose()); Rational tr=g.get(0,0).add(g.get(1,1)).add(g.get(2,2)); if(tr.signum()==0) continue;
            RationalMatrix st=g.scale(Rational.ONE.divide(tr)); RationalMatrix a=matrix(new long[][]{{1,2,0},{2,-1,1},{0,1,3}}),b=matrix(new long[][]{{0,1,1},{1,2,0},{1,0,-2}});
            assertTrue(MatrixAlgebraStructure.uncertaintyGap(a,b,st).signum()>=0); assertTrue(MatrixAlgebraStructure.variance(a,st).signum()>=0); }
        try { MatrixAlgebraStructure.expectation(sz,matrix(new long[][]{{2,0},{0,-1}})); fail(); } catch(mathematics.core.MathFailure expected) {}
    }
    @Test public void operationsRunThroughAlgebraFlow(){
        ConcreteMathematics m=new ConcreteMathematics();
        RationalTensor gens=new RationalTensor(new int[]{1,3,3},q(0),q(0),q(1),q(1),q(0),q(0),q(0),q(1),q(0));
        MatrixAlgebraElement x=(MatrixAlgebraElement)run(m,m.matrixAlgebras,"generated-by",gens,null);
        assertEquals(BigInteger.valueOf(3),run(m,m.matrixAlgebras,"dimension",x,null));
        assertEquals(Arrays.asList(BigInteger.ONE,BigInteger.valueOf(2)),run(m,m.matrixAlgebras,"wedderburn-center-degrees",x,null));
        assertEquals(Boolean.TRUE,run(m,m.matrixAlgebras,"equals-bicommutant",x,null));
        assertEquals(Arrays.asList(BigInteger.valueOf(2)),run(m,m.matrixAlgebras,"jordan-block-sizes",matrix(new long[][]{{3,1},{0,3}}),Campaign32NativeTestSupport.poly(-3,1)));
    }
}
