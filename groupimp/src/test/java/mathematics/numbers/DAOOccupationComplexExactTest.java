package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.linear.RationalVector;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Actual matrices only: no particle labels or supplied charges enter these tests. */
public class DAOOccupationComplexExactTest {
    private static final HistoricalIdealInvariance H=HistoricalIdealInvariance.model();
    private static final RationalMatrix B=H.basis(),G=B.transpose().multiply(B),J=H.complexStructureCoordinates();
    private static final DAOJointModuleDecomposition D=new DAOJointModuleDecomposition(RestrictedColorStabilizer.model().generators());
    private static RationalMatrix stack(RationalMatrix a,RationalMatrix b) {
        Rational[][] x=new Rational[2*a.rows()][a.columns()];
        for(int r=0;r<a.rows();r++) for(int c=0;c<a.columns();c++) {x[r][c]=a.get(r,c);x[r+a.rows()][c]=b.get(r,c);}return new RationalMatrix(x);
    }
    private static final RationalMatrix INPUT=stack(G,J);
    private static final List<RationalMatrix> PS=D.complexPrimitiveProjectors(INPUT);
    private static RationalMatrix sub(RationalMatrix p) {
        List<Integer> cols=new ArrayList<>(); RationalMatrix w=null;
        for(int k=0;k<p.columns();k++) {
            List<Integer> next=new ArrayList<>(cols);next.add(k);
            Rational[][] a=new Rational[p.rows()][next.size()];for(int r=0;r<a.length;r++)for(int c=0;c<next.size();c++)a[r][c]=p.get(r,next.get(c));
            RationalMatrix trial=new RationalMatrix(a);if(trial.rank()>cols.size()){cols=next;w=trial;}
        }
        return w;
    }
    private static List<RationalMatrix> restrict(RationalMatrix w) {
        RationalMatrix l=w.transpose().multiply(w).inverse().multiply(w.transpose());List<RationalMatrix> out=new ArrayList<>();for(RationalMatrix a:D.generators())out.add(l.multiply(a).multiply(w));return out;
    }
    @Test public void actualJHermitianCommutantAndPrimitiveProjectorsAreComplete() {
        assertEquals(8,D.complexHermitianCommutant(INPUT).size());assertEquals(16,D.complexSelfIntertwiners(INPUT,false).size());assertEquals(8,D.complexSelfIntertwiners(INPUT,true).size());
        assertEquals(4,PS.size());RationalMatrix sum=J.scale(Rational.ZERO);List<Integer> ranks=new ArrayList<>();
        for(RationalMatrix p:PS){assertEquals(p,p.multiply(p));assertEquals(p.multiply(J),J.multiply(p));assertEquals(G.multiply(p),p.transpose().multiply(G));for(RationalMatrix a:D.generators())assertEquals(p.multiply(a),a.multiply(p));for(RationalMatrix q:PS)if(p!=q)assertTrue(p.multiply(q).isZero());sum=sum.add(p);ranks.add(p.rank());}
        assertEquals(RationalMatrix.identity(16),sum);Collections.sort(ranks);assertEquals(Arrays.asList(2,2,6,6),ranks);
    }
    @Test public void everyBlockIsChosenComplexIrreducibleAndTripletsAreRepeatedNotConjugate() {
        for(RationalMatrix p:PS){RationalMatrix w=sub(p),l=w.transpose().multiply(w).inverse().multiply(w.transpose()),j=l.multiply(J).multiply(w);DAOJointModuleDecomposition local=new DAOJointModuleDecomposition(restrict(w));assertEquals(Rational.ONE,local.complexModuleCertificate(stack(w.transpose().multiply(G).multiply(w),j)).get(0,3));}
        for(int a=0;a<4;a++)for(int b=0;b<4;b++){
            RationalMatrix w=sub(PS.get(a)),v=sub(PS.get(b)),wl=w.transpose().multiply(w).inverse().multiply(w.transpose()),vl=v.transpose().multiply(v).inverse().multiply(v.transpose());
            DAOJointModuleDecomposition source=new DAOJointModuleDecomposition(restrict(w));RationalMatrix sj=wl.multiply(J).multiply(w),tj=vl.multiply(J).multiply(v);
            List<RationalMatrix> linear=source.complexIntertwiners(restrict(v),sj,tj,false),anti=source.complexIntertwiners(restrict(v),sj,tj,true);
            boolean same=w.columns()==v.columns();assertEquals(same?2:0,linear.size());assertEquals(same&&w.columns()==2?2:0,anti.size());
            if(same)assertEquals(w.columns(),linear.get(0).rank());
        }
    }
    @Test public void complexCubicTensorDoesNotVanishDespiteZeroRealCubicTrace() {
        RationalMatrix a=D.generators().get(0),cube=a.multiply(a).multiply(a);
        assertEquals(Rational.ZERO,cube.trace());assertEquals(Rational.of(-192),J.multiply(cube).trace());
        // Tr_C(A^3) = Tr_R(A^3)/2 - i Tr_R(J A^3)/2 = 96 i.
        // Conditional all-left-Weyl interpretation would have a colour anomaly, not cancellation.
    }
    @Test public void nativeOccupationProductIsNotClosedAndProjectionWouldChangeTheProduct() {
        RationalMatrix l=H.gramInverse().multiply(B.transpose());int outside=0;
        for(int a=0;a<16;a++)for(int b=0;b<16;b++){
            RationalVector p=RationalDixonZ2.fromVector(B.column(a)).multiply(RationalDixonZ2.fromVector(B.column(b))).toVector();
            if(!B.multiply(l.multiply(p)).equals(p))outside++;
        }
        assertEquals(96,outside);
        RationalDixonZ2 x=RationalDixonZ2.fromVector(B.column(2)),y=RationalDixonZ2.fromVector(B.column(3));
        assertFalse(B.multiply(l.multiply(x.multiply(y).toVector())).equals(x.multiply(y).toVector()));
    }
    @Test public void compactMultiplicitySU2ExistsKinematicallyButSingletDoubletMovesFixedVacuum() {
        List<RationalMatrix> cs=D.complexSelfIntertwiners(INPUT,false);
        int pairs=0;
        for(int i=0;i<4;i++)for(int k=i+1;k<4;k++)if(PS.get(i).rank()==PS.get(k).rank()){
            RationalMatrix p=PS.get(i),q=PS.get(k),t=null;
            for(RationalMatrix c:cs){RationalMatrix candidate=p.multiply(c).multiply(q);if(candidate.rank()==q.rank()&&candidate.transpose().multiply(candidate).equals(q)){t=candidate;break;}}
            assertNotNull(t);RationalMatrix tt=t.transpose(),xx=t.subtract(tt).scale(Rational.of(1,2)),yy=J.multiply(t.add(tt)).scale(Rational.of(1,2)),zz=J.multiply(p.subtract(q)).scale(Rational.of(1,2));
            assertEquals(zz,xx.multiply(yy).subtract(yy.multiply(xx)));assertEquals(xx,yy.multiply(zz).subtract(zz.multiply(yy)));assertEquals(yy,zz.multiply(xx).subtract(xx.multiply(zz)));
            for(RationalMatrix a:Arrays.asList(xx,yy,zz)){assertEquals(a.scale(Rational.of(-1)),a.transpose());assertEquals(a.multiply(J),J.multiply(a));for(RationalMatrix g:D.generators())assertEquals(a.multiply(g),g.multiply(a));}
            if(p.rank()==2){RationalVector vacuum=H.gramInverse().multiply(B.transpose()).multiply(DixonMinimalLeftIdeal.wittVacuum().toVector());assertFalse(xx.multiply(vacuum).equals(vacuum.scale(Rational.ZERO)));}
            pairs++;
        }
        assertEquals(2,pairs);
    }
    @Test public void allNewRegisteredOperationsRunInOriginalTypedFlows() {
        ConcreteMathematics math=new ConcreteMathematics();
        assertEquals(4,DAOModuleFlow.complexProjectors(math,D.generators(),INPUT).collectAlgebraItems().size());
        assertEquals(8,DAOModuleFlow.complexHermitianCommutant(math,D.generators(),INPUT).collectAlgebraItems().size());
        assertEquals(16,math.flow(math.daoModules,Collections.singletonList(D)).performLeftProjectionFlatOperation("complex-linear-commutant",INPUT).collectAlgebraItems().size());
        assertEquals(8,math.flow(math.daoModules,Collections.singletonList(D)).performLeftProjectionFlatOperation("complex-antilinear-commutant",INPUT).collectAlgebraItems().size());
        DAOJointModuleDecomposition actual=math.unit.buildAlgebraItem(mathematics.foundations.Unit.INSTANCE).<DAOJointModuleDecomposition>performAlgebraTransfer("DAOJointModule.occupation-module").getResult();assertEquals(D.generators(),actual.generators());
        assertEquals(INPUT,math.unit.buildAlgebraItem(mathematics.foundations.Unit.INSTANCE).<RationalMatrix>performAlgebraTransfer("DAOJointModule.occupation-metric-and-j").getResult());
    }
    @Test public void nativeProductResidualOperationRetainsTheNonclosureWitness() {
        ConcreteMathematics m=new ConcreteMathematics();RationalMatrix r=m.unit.buildAlgebraItem(mathematics.foundations.Unit.INSTANCE).<RationalMatrix>performAlgebraTransfer("DAOJointModule.occupation-product-closure-residuals").getResult();
        int count=0;for(int i=0;i<16;i++)for(int k=0;k<16;k++)if(r.get(i,k).signum()!=0)count++;assertEquals(96,count);assertTrue(r.get(2,3).signum()>0);
    }
    @Test public void fixingNativeWittVacuumReducesCompactMultiplicityAlgebraToFiveDimensions() {
        ConcreteMathematics m=new ConcreteMathematics();List<RationalMatrix> xs=new ArrayList<>();
        for(algebra.IAlgebraItem<RationalMatrix> item:m.unit.buildAlgebraItem(mathematics.foundations.Unit.INSTANCE).<RationalMatrix>performAlgebraFlatTransfer("DAOJointModule.occupation-compact-vacuum-stabilizer")) xs.add(item.getResult());
        assertEquals(5,xs.size());RationalVector v=H.gramInverse().multiply(B.transpose()).multiply(DixonMinimalLeftIdeal.wittVacuum().toVector());
        for(RationalMatrix x:xs){assertEquals(x.multiply(J),J.multiply(x));assertTrue(x.multiply(v).equals(v.scale(Rational.ZERO)));assertTrue(x.transpose().multiply(G).add(G.multiply(x)).isZero());}
    }
    @Test public void invalidComplexStructuresAndUncertifiedSplittingsFailExplicitly() {
        assertThrows(MathFailure.class,()->D.complexPrimitiveProjectors(G));
        assertThrows(MathFailure.class,()->D.complexSelfIntertwiners(stack(G,RationalMatrix.identity(16)),false));
        RationalMatrix a=new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.ONE},{Rational.ZERO,Rational.ZERO}});
        assertThrows(MathFailure.class,()->new DAOJointModuleDecomposition(Collections.singletonList(a)).complexIntertwiners(Collections.singletonList(a),RationalMatrix.identity(2),RationalMatrix.identity(2),false));
    }
}
