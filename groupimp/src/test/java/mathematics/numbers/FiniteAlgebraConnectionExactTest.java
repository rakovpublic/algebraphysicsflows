package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.*;
import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.topology.*;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

public class FiniteAlgebraConnectionExactTest {
    private static RationalMatrix matrix(long... v) {
        return new RationalMatrix(new Rational[][]{{Rational.of(v[0]),Rational.of(v[1])},{Rational.of(v[2]),Rational.of(v[3])}});
    }
    private static RationalMatrix zeros(int r,int c) { Rational[][] a=new Rational[r][c]; for(Rational[] x:a) Arrays.fill(x,Rational.ZERO); return new RationalMatrix(a); }
    private static List<FiniteAlgebraFieldAction> six() {
        List<FiniteAlgebraFieldAction> out=new ArrayList<>();
        for(CCDRFinitePath.AlgebraicRoute a:CCDRFinitePath.AlgebraicRoute.values()) {
            out.add(FiniteAlgebraFieldAction.cdt(FiniteCausalTriangulation.fromLayers(new int[]{2,2}),a));
            out.add(FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(2),a));
            out.add(FiniteAlgebraFieldAction.cfs(FiniteCausalFermionSystem.of(Arrays.asList(matrix(2,0,0,-1),matrix(3,1,1,-1)),Arrays.asList(Rational.of(1,3),Rational.of(2,3))),a));
        }
        return out;
    }
    private static RationalMatrix field(FiniteAlgebraFieldAction a) {
        Rational[][] v=new Rational[a.kernel().rows()][a.algebraDimension()];
        for(int i=0;i<v.length;i++) for(int j=0;j<v[i].length;j++) v[i][j]=Rational.of((3*i+j)%5-2,3);
        return new RationalMatrix(v);
    }
    private static RationalMatrix flatten(RationalMatrix f) {
        Rational[][] v=new Rational[f.rows()*f.columns()][1];
        for(int i=0;i<f.rows();i++) for(int j=0;j<f.columns();j++) v[i*f.columns()+j][0]=f.get(i,j);
        return new RationalMatrix(v);
    }
    private static RationalMatrix frames(int n,int d,boolean orthogonal) {
        Rational[][] v=new Rational[n*d][d];
        for(int r=0;r<n;r++) for(int i=0;i<d;i++) for(int j=0;j<d;j++)
            v[r*d+i][j]=i==j?(orthogonal?Rational.of((r+i)%2==0?1:-1):Rational.of(r+1)):Rational.ZERO;
        return new RationalMatrix(v);
    }
    private static RationalMatrix transformed(RationalMatrix f,RationalMatrix frames,int n) {
        int d=f.columns(); Rational[][] v=new Rational[n][d];
        for(int r=0;r<n;r++) for(int i=0;i<d;i++) {
            v[r][i]=Rational.ZERO;
            for(int j=0;j<d;j++) v[r][i]=v[r][i].add(frames.get(r*d+i,j).multiply(f.get(r,j)));
        }
        return new RationalMatrix(v);
    }
    @Test public void sixIndependentSourcesHaveAnActualScalarBaseLeibnizConnection() {
        ConcreteMathematics math=new ConcreteMathematics();
        for(FiniteAlgebraFieldAction a:six()) {
            FiniteAlgebraConnection c=new FiniteAlgebraConnection(a); RationalMatrix f=field(a); int n=f.rows(),d=f.columns();
            Rational[][] bf=new Rational[n][d];
            for(int r=0;r<n;r++) for(int j=0;j<d;j++) bf[r][j]=f.get(r,j).multiply(Rational.of(r+2));
            RationalMatrix lhs=c.apply(new RationalMatrix(bf)),df=c.apply(f); boolean nonzero=false;
            for(int r=0;r<n;r++) for(int s=0;s<n;s++) for(int j=0;j<d;j++) {
                Rational db=(r!=s?a.kernel().get(r,s):Rational.ZERO).multiply(Rational.of(s-r));
                assertEquals(lhs.get(r*n+s,j),df.get(r*n+s,j).multiply(Rational.of(s+2)).add(f.get(r,j).multiply(db)));
                if(lhs.get(r*n+s,j).signum()!=0) nonzero=true;
            }
            assertTrue(nonzero); assertTrue(c.productCompatible()); assertTrue(c.incidence().multiply(zeros(n,1).add(new RationalMatrix(Collections.nCopies(n,new Rational[]{Rational.ONE}).toArray(new Rational[0][])))).isZero());
            FiniteAlgebraConnection nativeValue=math.ccdrFinitePaths.fieldActions.buildAlgebraItem(a).<FiniteAlgebraConnection>performAlgebraTransfer("CCDRFinitePath.field-flat-connection").perform().getResult();
            assertEquals(c.apply(f),nativeValue.apply(f));
            // Nonassociative product remains the native fibre product; no cochain/spinor identification.
            assertFalse(a.leibnizUnitResiduals().isZero());
        }
    }
    @Test public void matrixKernelBoundaryAndPermutationChecksAreExact() {
        FiniteAlgebraFieldAction a=six().get(1); FiniteAlgebraConnection c=new FiniteAlgebraConnection(a);
        RationalMatrix f=field(a); assertEquals(flatten(c.apply(f)),c.matrix().multiply(flatten(f)));
        assertEquals(8,c.matrix().nullspace().size());
        FiniteAlgebraConnection empty=new FiniteAlgebraConnection(a.withKernel(matrix(4,0,0,7)));
        assertTrue(empty.apply(f).isZero()); assertEquals(16,empty.matrix().nullspace().size());
        FiniteAlgebraFieldAction one=FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(1),CCDRFinitePath.AlgebraicRoute.DAO);
        assertTrue(new FiniteAlgebraConnection(one).matrix().isZero());
        RationalMatrix swap=matrix(0,1,1,0); FiniteAlgebraFieldAction b=a.withKernel(swap.multiply(a.kernel()).multiply(swap));
        RationalMatrix changed=new FiniteAlgebraConnection(b).apply(swap.multiply(f));
        RationalMatrix original=c.apply(f);
        for(int r=0;r<2;r++) for(int s=0;s<2;s++) assertEquals(original.row(r*2+s),changed.row((1-r)*2+1-s));
    }
    @Test public void suppliedFramesGiveCovarianceButOnlyOrthogonalFramesPreserveCoordinateEnergy() {
        FiniteAlgebraFieldAction a=six().get(1); FiniteAlgebraConnection c=new FiniteAlgebraConnection(a); RationalMatrix f=field(a);
        for(boolean orthogonal:Arrays.asList(false,true)) {
            RationalMatrix gs=frames(2,8,orthogonal),fp=transformed(f,gs,2);
            FiniteAlgebraConnection cp=c.gaugeTransform(gs); RationalMatrix left=cp.apply(fp),right=c.apply(f);
            for(int r=0;r<2;r++) for(int s=0;s<2;s++) for(int i=0;i<8;i++) {
                Rational value=Rational.ZERO; for(int j=0;j<8;j++) value=value.add(gs.get(r*8+i,j).multiply(right.get(r*2+s,j)));
                assertEquals(value,left.get(r*2+s,i));
            }
            assertEquals(orthogonal,c.coordinateEnergy(f).equals(cp.coordinateEnergy(fp)));
        }
    }
    @Test public void binaryCompatibilityIsSeparateFromInvertibilityForBothActualAlgebras() {
        for(int index:Arrays.asList(1,4)) {
            FiniteAlgebraFieldAction a=six().get(index); FiniteAlgebraConnection c=new FiniteAlgebraConnection(a); int d=a.algebraDimension();
            Rational[][] diag=new Rational[d][d];
            for(int i=0;i<d;i++) for(int j=0;j<d;j++) diag[i][j]=i==j?Rational.of((d==8?i:(i/2)%8)>=4?-1:1):Rational.ZERO;
            assertTrue(c.withTransport(0,1,new RationalMatrix(diag)).productCompatible());
            Rational[][] twice=new Rational[d][d];
            for(int i=0;i<d;i++) for(int j=0;j<d;j++) twice[i][j]=i==j?Rational.of(2):Rational.ZERO;
            assertFalse(c.withTransport(0,1,new RationalMatrix(twice)).productCompatible());
        }
    }
    @Test public void curvatureAndAllNativeQueriesExecuteWithRejectedDomains() {
        FiniteAlgebraFieldAction a=FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(3),CCDRFinitePath.AlgebraicRoute.DAO)
            .withKernel(new RationalMatrix(new Rational[][]{{Rational.ZERO,Rational.ONE,Rational.ONE},{Rational.ONE,Rational.ZERO,Rational.ONE},{Rational.ONE,Rational.ONE,Rational.ZERO}}));
        FiniteAlgebraConnection flat=new FiniteAlgebraConnection(a); RationalVector tri=new RationalVector(Rational.ZERO,Rational.ONE,Rational.of(2));
        assertTrue(flat.triangleCurvature(tri).isZero());
        RationalMatrix gs=frames(3,8,false); assertTrue(flat.gaugeTransform(gs).triangleCurvature(tri).isZero());
        Rational[][] two=new Rational[8][8]; for(int i=0;i<8;i++) for(int j=0;j<8;j++) two[i][j]=i==j?Rational.of(2):Rational.ZERO;
        FiniteAlgebraConnection c=flat.withTransport(0,2,new RationalMatrix(two)); assertFalse(c.triangleCurvature(tri).isZero());
        RationalMatrix curved=c.gaugeTransform(gs).triangleCurvature(tri);
        assertEquals(c.triangleCurvature(tri).scale(Rational.of(1,3)),curved);
        ConcreteMathematics math=new ConcreteMathematics();
        String[] ids={"connection-incidence","connection-matrix","connection-links"}; RationalMatrix[] expected={c.incidence(),c.matrix(),c.linkTable()};
        for(int i=0;i<ids.length;i++) assertEquals(expected[i],flow(math,c).<RationalMatrix>performAlgebraTransfer("CCDRFinitePath."+ids[i]).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertFalse(flow(math,c).<Boolean>performAlgebraTransfer("CCDRFinitePath.connection-product-compatible").<Boolean>collectAlgebraItems().get(0).getResult());
        RationalMatrix f=field(a);
        assertEquals(c.apply(f),flow(math,c).performLeftProjectionOperation("CCDRFinitePath.connection-apply",f).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(c.coordinateEnergy(f),flow(math,c).<Rational,RationalMatrix>performAlgebraUnsafe("CCDRFinitePath.connection-coordinate-energy",f).<Rational>collectAlgebraItems().get(0).getResult());
        assertEquals(c.triangleCurvature(tri),flow(math,c).<RationalMatrix,RationalVector>performAlgebraUnsafe("CCDRFinitePath.connection-triangle-curvature",tri).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        FiniteAlgebraConnection restored=flow(math,flat).performCustomMemberOperation("CCDRFinitePath.connection-with-links",c.linkTable()).<FiniteAlgebraConnection>collectAlgebraItems().get(0).getResult();
        assertEquals(c.apply(f),restored.apply(f));
        FiniteAlgebraConnection gauged=flow(math,c).performCustomMemberOperation("CCDRFinitePath.connection-gauge-transform",gs).<FiniteAlgebraConnection>collectAlgebraItems().get(0).getResult();
        assertEquals(curved,gauged.triangleCurvature(tri));
        assertThrows(MathFailure.class,()->c.withTransport(0,0,RationalMatrix.identity(8)));
        assertThrows(MathFailure.class,()->c.withTransport(0,1,zeros(8,8)));
        assertThrows(MathFailure.class,()->c.apply(RationalMatrix.identity(8)));
        assertThrows(MathFailure.class,()->c.gaugeTransform(zeros(24,8)));
        assertThrows(MathFailure.class,()->c.withLinks(RationalMatrix.identity(8)));
        assertThrows(MathFailure.class,()->c.triangleCurvature(new RationalVector(Rational.ZERO,Rational.ONE,Rational.of(1,2))));
        assertThrows(MathFailure.class,()->new FiniteAlgebraConnection(six().get(1)).triangleCurvature(tri));
    }
    private static AlgebraFlow<FiniteAlgebraConnection> flow(ConcreteMathematics m,FiniteAlgebraConnection c) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(m.ccdrFinitePaths.fieldConnections,Collections.singletonList(c)),m,m.ccdrFinitePaths.fieldConnections.getAlgebraName());
    }
}
