package mathematics;
import algebra.concrete.*;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import org.junit.Test;
import java.math.BigInteger;
import java.util.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static org.junit.Assert.*;

public class ContinuationSpinKExactTest {
    private final ConcreteMathematics m=new ConcreteMathematics();
    @Test public void pinWitnessesGroupInverseDoubleCoverAndSpinNormConvention(){
        RationalVector qf=v(1,-1);RationalPinVersor p=(RationalPinVersor)run(m,m.pin,"from-unit-vector",RationalClifford.basis(qf,1),null),negative=(RationalPinVersor)run(m,m.pin,"from-unit-vector",RationalClifford.basis(qf,1).scale(q(-1)),null);
        RationalPinVersor plus=(RationalPinVersor)run(m,m.pin,"multiply",p,p),minus=(RationalPinVersor)run(m,m.pin,"multiply",p,negative);assertNotEquals(plus,minus);assertEquals(run(m,m.pin,"orthogonal-matrix",plus,null),run(m,m.pin,"orthogonal-matrix",minus,null));assertEquals(true,run(m,m.pin,"is-even-norm-one-spin",minus,null));
        RationalPinVersor boost=(RationalPinVersor)run(m,m.pin,"multiply",p,RationalPinVersor.fromUnitVector(RationalClifford.basis(qf,2)));assertEquals(false,run(m,m.pin,"is-even-norm-one-spin",boost,null));assertEquals(true,run(m,m.pin,"verify-orthogonal",boost,null));assertEquals(boost.identity(),run(m,m.pin,"multiply",boost,run(m,m.pin,"inverse",boost,null)));
        SplitSpinorState psi=SplitSpinorState.vacuum(1);assertEquals(psi.scale(new RationalComplex(q(-1),q(0))),run(m,m.splitSpinors,"Pin-action",psi,minus));
        assertThrows(MathFailure.class,()->run(m,m.pin,"from-unit-vector",RationalClifford.basis(v(2),1),null));
    }
    @Test public void minimalSplitGammaRelationsAndChiralityAreComputedForThreeFamilies(){
        for(int n=1;n<=3;n++){SplitSpinorState s=(SplitSpinorState)run(m,m.splitSpinors,"vacuum",BigInteger.valueOf(n),null);int dim=1<<n;assertEquals(BigInteger.valueOf(dim),run(m,m.splitSpinors,"dimension",s,null));assertEquals(true,run(m,m.splitSpinors,"verify-minimal-representation",s,null));RationalMatrix chirality=(RationalMatrix)run(m,m.splitSpinors,"chirality-matrix",s,null);assertEquals(RationalMatrix.identity(dim),chirality.multiply(chirality));
            for(int i=0;i<2*n;i++)for(int j=0;j<2*n;j++){RationalMatrix a=(RationalMatrix)run(m,m.splitSpinors,"gamma-matrix",s,BigInteger.valueOf(i)),b=(RationalMatrix)run(m,m.splitSpinors,"gamma-matrix",s,BigInteger.valueOf(j));assertEquals(RationalMatrix.identity(dim).scale(q(i==j?(i<n?2:-2):0)),a.multiply(b).add(b.multiply(a)));assertEquals(chirality.multiply(a).scale(q(-1)),a.multiply(chirality));}
        }
    }
    @Test public void majoranaWeylAndHermitianInnerProductAreActualConditions(){
        SplitSpinorState a=SplitSpinorState.vacuum(2),z=(SplitSpinorState)run(m,m.splitSpinors,"scale",a,new RationalComplex(q(2),q(3)));assertEquals(false,run(m,m.splitSpinors,"is-Majorana",z,null));assertEquals(new RationalComplex(q(13),q(0)),run(m,m.splitSpinors,"inner-product",z,z));assertEquals(a.scale(new RationalComplex(q(2),q(-3))),run(m,m.splitSpinors,"conjugate",z,null));
        SplitSpinorState odd=(SplitSpinorState)run(m,m.splitSpinors,"gamma-action",a,BigInteger.ZERO),sum=(SplitSpinorState)run(m,m.splitSpinors,"add",a,odd);assertEquals(a,run(m,m.splitSpinors,"Weyl-plus",sum,null));assertEquals(odd,run(m,m.splitSpinors,"Weyl-minus",sum,null));assertEquals(true,run(m,m.splitSpinors,"is-Majorana",odd,null));assertEquals(false,run(m,m.splitSpinors,"is-Weyl-plus",sum,null));
        RationalVector qf=a.quadratic();RationalPinVersor p=RationalPinVersor.fromUnitVector(RationalClifford.basis(qf,1)).multiply(RationalPinVersor.fromUnitVector(RationalClifford.basis(qf,2)));SplitSpinorState acted=(SplitSpinorState)run(m,m.splitSpinors,"Pin-action",a,p);assertEquals(true,run(m,m.splitSpinors,"is-Weyl-plus",acted,null));assertEquals(true,run(m,m.splitSpinors,"is-Majorana",acted,null));
    }
    @Test public void spinConnectionLieRepresentationSatisfiesGammaCovariance(){
        SplitSpinorState s=SplitSpinorState.vacuum(2);RationalMatrix omega=matrix(new long[][]{{0,1,0,0},{-1,0,0,0},{0,0,0,0},{0,0,0,0}}),eta=matrix(new long[][]{{0,0,1,0},{0,0,0,0},{1,0,0,0},{0,0,0,0}});RationalMatrix rho=(RationalMatrix)run(m,m.splitSpinors,"spin-connection-coefficient",s,omega),sigma=(RationalMatrix)run(m,m.splitSpinors,"spin-connection-coefficient",s,eta);
        for(int j=0;j<4;j++){RationalMatrix gamma=(RationalMatrix)run(m,m.splitSpinors,"gamma-matrix",s,BigInteger.valueOf(j)),expected=RationalMatrix.identity(4).scale(q(0));for(int i=0;i<4;i++)expected=expected.add(((RationalMatrix)run(m,m.splitSpinors,"gamma-matrix",s,BigInteger.valueOf(i))).scale(omega.get(i,j)));assertEquals(expected,rho.multiply(gamma).add(gamma.multiply(rho).scale(q(-1))));}
        assertEquals(rho.multiply(sigma).add(sigma.multiply(rho).scale(q(-1))),run(m,m.splitSpinors,"spin-connection-coefficient",s,omega.multiply(eta).add(eta.multiply(omega).scale(q(-1)))));assertThrows(MathFailure.class,()->run(m,m.splitSpinors,"spin-connection-coefficient",s,RationalMatrix.identity(4)));
    }
    private static BigInteger[] ints(long... v){BigInteger[] a=new BigInteger[v.length];for(int i=0;i<v.length;i++)a[i]=BigInteger.valueOf(v[i]);return a;}
    @Test public void projectiveGrothendieckClassesStableEquivalenceAndMoritaAreNotJustOneRank(){
        FiniteBlockK0 a=(FiniteBlockK0)run(m,m.finiteKTheory,"from-blocks-coordinates",v(2,3),v(1,2)),b=(FiniteBlockK0)run(m,m.finiteKTheory,"from-blocks-coordinates",v(2,3),v(-1,4));assertEquals(BigInteger.TEN,run(m,m.finiteKTheory,"virtual-complex-dimension",b,null));assertEquals(false,run(m,m.finiteKTheory,"is-projective-module-class",b,null));assertEquals(new FiniteBlockK0(new int[]{2,3},ints(0,6)),run(m,m.finiteKTheory,"add",a,b));
        List<?> projections=(List<?>)run(m,m.finiteKTheory,"projection-representatives",a,null);assertEquals(2,projections.size());for(int i=0;i<2;i++){RationalMatrix p=(RationalMatrix)projections.get(i);assertEquals(p,p.multiply(p));assertEquals(i+1,p.rank());}
        FiniteBlockK0 center=(FiniteBlockK0)run(m,m.finiteKTheory,"Morita-to-center",a,null);assertEquals(a,run(m,m.finiteKTheory,"Morita-to-blocks",center,v(2,3)));assertNotEquals(((FiniteBlockK0)run(m,m.finiteKTheory,"unit-class",center,null)).rationalCoordinates(),((FiniteBlockK0)run(m,m.finiteKTheory,"Morita-to-center",run(m,m.finiteKTheory,"unit-class",a,null),null)).rationalCoordinates());
        assertThrows(MathFailure.class,()->run(m,m.finiteKTheory,"projection-representatives",b,null));
    }
    @Test public void inducedStarMapsAreFunctorialAndSplitK0SequenceIsActuallyExact(){
        FiniteBlockK0 a=new FiniteBlockK0(new int[]{1,1},ints(2,-1));FiniteBlockStarMap f=(FiniteBlockStarMap)run(m,m.finiteKTheory,"star-map-from-blocks",a,matrix(new long[][]{{3,2,1}}));assertEquals(true,run(m,m.finiteKTheory,"star-map-is-unital",f,null));FiniteBlockK0 middle=(FiniteBlockK0)run(m,m.finiteKTheory,"star-map-apply",f,a);assertEquals(new FiniteBlockK0(new int[]{3},ints(3)),middle);FiniteBlockStarMap g=(FiniteBlockStarMap)run(m,m.finiteKTheory,"star-map-from-blocks",middle,matrix(new long[][]{{6,2}}));assertEquals(run(m,m.finiteKTheory,"star-map-apply",g,middle),run(m,m.finiteKTheory,"star-map-apply",run(m,m.finiteKTheory,"star-map-then",f,g),a));
        FiniteBlockStarMap inclusion=new FiniteBlockStarMap(new int[]{1},new int[]{1,2},new BigInteger[][]{ints(1),ints(0)}),projection=new FiniteBlockStarMap(new int[]{1,2},new int[]{2},new BigInteger[][]{ints(0,1)});assertEquals(false,run(m,m.finiteKTheory,"star-map-is-unital",inclusion,null));
        for(int r=-3;r<=3;r++)for(int s=-3;s<=3;s++){FiniteBlockK0 v=new FiniteBlockK0(new int[]{1,2},ints(r,s));FiniteBlockK0 image=(FiniteBlockK0)run(m,m.finiteKTheory,"star-map-apply",projection,v);assertEquals(BigInteger.valueOf(s),image.coordinates()[0]);if(s==0)assertEquals(v,run(m,m.finiteKTheory,"star-map-apply",inclusion,new FiniteBlockK0(new int[]{1},ints(r))));}
    }
    @Test public void finiteKkMoritaProductsCanonicalCyclesAndIndexPairingsAreMeaningful(){
        FiniteBlockK0 source=new FiniteBlockK0(new int[]{2},ints(3));FiniteKKClass forward=(FiniteKKClass)run(m,m.finiteKTheory,"KK-from-blocks",source,matrix(new long[][]{{1,1}}));assertThrows(MathFailure.class,()->run(m,m.finiteKTheory,"star-map-from-blocks",source,matrix(new long[][]{{1,1}})));FiniteKKClass backward=new FiniteKKClass(new int[]{1},new int[]{2},new BigInteger[][]{ints(1)});assertEquals(true,run(m,m.finiteKTheory,"verify-cycle-bimodule",forward,null));assertEquals(BigInteger.valueOf(2),run(m,m.finiteKTheory,"cycle-positive-dimension",forward,null));assertEquals(BigInteger.ZERO,run(m,m.finiteKTheory,"cycle-negative-dimension",forward,null));
        FiniteKKClass identity=(FiniteKKClass)run(m,m.finiteKTheory,"Kasparov-product",forward,backward);assertEquals(new FiniteKKClass(new int[]{2},new int[]{2},new BigInteger[][]{ints(1)}),identity);assertEquals(source,run(m,m.finiteKTheory,"index-pairing",identity,source));assertEquals(new FiniteBlockK0(new int[]{1},ints(3)),run(m,m.finiteKTheory,"index-pairing",forward,source));
        FiniteKKClass negative=(FiniteKKClass)run(m,m.finiteKTheory,"KK-negate",forward,null);assertEquals(BigInteger.valueOf(2),run(m,m.finiteKTheory,"cycle-negative-dimension",negative,null));assertEquals(new FiniteKKClass(new int[]{2},new int[]{1},new BigInteger[][]{ints(0)}),run(m,m.finiteKTheory,"KK-add",forward,negative));
    }
    @Test public void actualFiniteFredholmMatricesGiveKernelCokernelIndexAndCompatibleKkClass(){
        for(Rational t:Arrays.asList(q(0),Rational.of(1,2),q(1))){RationalMatrix plus=new RationalMatrix(new Rational[][]{{q(1),q(0),q(0)},{q(0),t,q(0)}});FiniteEvenFredholmCycle cycle=(FiniteEvenFredholmCycle)run(m,m.finiteKTheory,"Fredholm-from-matrix",plus,null);assertEquals(BigInteger.ONE,run(m,m.finiteKTheory,"Fredholm-index",cycle,null));assertEquals(true,run(m,m.finiteKTheory,"verify-Fredholm-cycle",cycle,null));assertEquals(new FiniteKKClass(new int[]{1},new int[]{1},new BigInteger[][]{ints(1)}),run(m,m.finiteKTheory,"Fredholm-KK-class",cycle,null));RationalMatrix f=(RationalMatrix)run(m,m.finiteKTheory,"Fredholm-odd-operator",cycle,null),grading=(RationalMatrix)run(m,m.finiteKTheory,"Fredholm-grading",cycle,null);assertEquals(f.scale(q(0)),f.multiply(grading).add(grading.multiply(f)));}
    }
}
