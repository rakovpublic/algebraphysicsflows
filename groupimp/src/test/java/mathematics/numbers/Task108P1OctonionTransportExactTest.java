package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** P1: actual CDT cochain transport. These are algebra bundles, NOT physical spinor lifts. */
public class Task108P1OctonionTransportExactTest {
    static Rational[][] zeros(int n,int d) { Rational[][] a=new Rational[n][d]; for(Rational[] row:a) Arrays.fill(row,Rational.ZERO); return a; }
    static RationalMatrix cliffordRows(RationalVector u) {
        Rational[][] a=zeros(8,8); for(int i=0;i<7;i++) a[i][i+1]=Rational.ONE;
        for(int i=0;i<8;i++) a[7][i]=u.get(i); return new RationalMatrix(a);
    }
    static RationalVector axis(int i) { return RationalMatrix.identity(8).row(i); }
    static RationalMatrix cycle() {
        int[] p={0,2,3,1,4,6,7,5}; Rational[][] a=zeros(8,8);
        for(int i=0;i<8;i++) a[p[i]][i]=Rational.ONE; return new RationalMatrix(a);
    }
    static RationalMatrix quaternionSign() {
        int[] sign={1,1,-1,-1,1,1,-1,-1}; Rational[][] a=zeros(8,8);
        for(int i=0;i<8;i++) a[i][i]=Rational.of(sign[i]); return new RationalMatrix(a);
    }
    static RationalMatrix moveAxis() {
        RationalOctonion a=RationalOctonion.L,b=RationalOctonion.J,c=RationalOctonion.I;
        RationalOctonion[] images={RationalOctonion.ONE,a,b,a.multiply(b),c,a.multiply(c),b.multiply(c),a.multiply(b).multiply(c)};
        Rational[][] out=zeros(8,8); for(int i=0;i<8;i++) for(int j=0;j<8;j++) out[j][i]=images[i].coordinate(j);
        return new RationalMatrix(out);
    }
    static FiniteAlgebraConnection chords(FiniteAlgebraFieldAction action,RationalMatrix... holonomies) {
        FiniteAlgebraConnection result=new FiniteAlgebraConnection(action); int n=action.kernel().rows();
        int[] component=new int[n]; for(int i=0;i<n;i++) component[i]=i;
        List<int[]> chords=new ArrayList<>();
        for(int r=0;r<n;r++) for(int s=r+1;s<n;s++) if(result.active(r,s) && result.active(s,r)) {
            int a=component[r],b=component[s];
            if(a==b) chords.add(new int[]{r,s}); else for(int i=0;i<n;i++) if(component[i]==b) component[i]=a;
        }
        assertTrue("Need enough genuine kernel-graph cycles",chords.size()>=holonomies.length);
        for(int k=0;k<holonomies.length;k++) {
            int[] e=chords.get(k); result=result.withTransport(e[0],e[1],holonomies[k]).withTransport(e[1],e[0],holonomies[k].inverse());
        }
        return result;
    }
    static FiniteAlgebraFieldAction cdt(int... layers) {
        return FiniteAlgebraFieldAction.cdt(FiniteCausalTriangulation.fromLayers(layers),CCDRFinitePath.AlgebraicRoute.DAO);
    }
    @Test public void nativeCdtHolonomyGivesSphereAxisOrNoParallelComplexSection() {
        FiniteAlgebraFieldAction action=cdt(2,2);
        FiniteAlgebraConnection flat=chords(action),c=chords(action,cycle()),cd=chords(action,cycle(),quaternionSign()),cdf=chords(action,cycle(),quaternionSign(),moveAxis());
        assertEquals(7,flat.octonionParallelImaginaryProjector().rank());
        assertEquals(3,c.octonionParallelImaginaryProjector().rank());
        assertEquals(1,cd.octonionParallelImaginaryProjector().rank());
        assertTrue(cdf.octonionParallelImaginaryProjector().isZero());
        for(FiniteAlgebraConnection conn:Arrays.asList(flat,c,cd,cdf)) assertTrue(conn.productCompatible());
        RationalMatrix p=cd.octonionParallelImaginaryProjector();
        assertEquals(p,p.transpose()); assertEquals(p,p.multiply(p));
        Rational[][] section=zeros(action.kernel().rows(),8); for(Rational[] row:section) row[4]=Rational.ONE;
        RationalMatrix u=new RationalMatrix(section);
        assertEquals(Rational.ZERO,cd.coordinateEnergy(u)); assertEquals(Rational.ZERO,cd.coordinateEnergy(u.scale(Rational.of(-1))));
        assertTrue(cdf.coordinateEnergy(u).signum()>0);
        assertEquals(p,DAOModuleFlow.octonionParallelImaginaryProjector(new ConcreteMathematics(),cd).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void conditionalParallelAxisVacuumHasNoMasslessUnitTangentOrWeakHiggsDoublet() {
        FiniteAlgebraFieldAction action=cdt(2,2); int n=action.kernel().rows();
        FiniteAlgebraConnection connection=chords(action,cycle(),quaternionSign());
        RationalMatrix differential=connection.matrix(); Rational[][] tangent=zeros(differential.rows(),6*n); int column=0;
        for(int site=0;site<n;site++) for(int coordinate=1;coordinate<8;coordinate++) if(coordinate!=4) {
            for(int row=0;row<differential.rows();row++) tangent[row][column]=differential.get(row,site*8+coordinate); column++;
        }
        // At a zero-energy parallel unit section, constrained Hessian is 2 A_tan^t A_tan.
        // Full column rank proves strict positivity without pretending it is a physical Higgs mass.
        assertEquals(6*n,new RationalMatrix(tangent).rank());
        assertEquals(1,connection.octonionParallelImaginaryProjector().rank());
    }
    @Test public void sameTopologyDoesNotChooseSameAlgebraicVacuumOrPhysicalDimension() {
        for(int[] layers:Arrays.asList(new int[]{2,2},new int[]{3,3},new int[]{2,3,2})) {
            FiniteCausalTriangulation t=FiniteCausalTriangulation.fromLayers(layers);
            assertEquals(1,t.vertexCount()-t.edgeCount()+t.triangleCount());
            FiniteAlgebraConnection flat=chords(FiniteAlgebraFieldAction.cdt(t,CCDRFinitePath.AlgebraicRoute.DAO));
            assertEquals(7,flat.octonionParallelImaginaryProjector().rank());
        }
    }
    @Test public void graphSpinLiftAmbiguityIsNotTheSpacetimeSpinStructureAndChangesWithResolution() {
        int previous=0;
        for(int width:new int[]{2,3}) {
            FiniteCausalTriangulation t=FiniteCausalTriangulation.fromLayers(new int[]{width,width});
            FiniteAlgebraFieldAction a=FiniteAlgebraFieldAction.cdt(t,CCDRFinitePath.AlgebraicRoute.DAO);
            int vertices=a.kernel().rows(),edges=0;
            for(int i=0;i<vertices;i++) for(int j=i+1;j<vertices;j++) if(a.kernel().get(i,j).signum()!=0) edges++;
            int graphB1=edges-vertices+1;
            assertEquals(width==2?6:12,graphB1); assertTrue(graphB1>previous);previous=graphB1;
            java.util.List<RationalMatrix> boundary=new CDTGeometryInvariants(t).getIncidenceMatrices();
            int spacetimeB1=t.edgeCount()-boundary.get(0).rank()-boundary.get(1).rank();
            assertEquals(0,spacetimeB1);
            assertEquals(t.vertexCount()-1,t.linkCount()); // induced two-layer CST link graph is a tree
            // 2^graphB1 central sign Wilson sectors for the graph, NOT 2^b1 of the disk.
            assertEquals(width==2?64:4096,1<<graphB1);
        }
    }
    @Test public void scalarLeakageIsNotDiscardedAndGlIsNotProductTransport() {
        FiniteAlgebraFieldAction action=cdt(2,2); Rational[][] shear=zeros(8,8);
        for(int i=0;i<8;i++) shear[i][i]=Rational.ONE; shear[0][4]=Rational.ONE;
        FiniteAlgebraConnection c=chords(action,new RationalMatrix(shear));
        assertFalse(c.productCompatible()); assertEquals(6,c.octonionParallelImaginaryProjector().rank());
    }
    @Test public void nativeLeftAndFullOrthogonalAlternativesDoNotSupplyCommutingWeakColour() {
        Rational[][] candidates={new Rational[]{Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ONE,Rational.ZERO,Rational.ZERO,Rational.ZERO},new Rational[]{Rational.ZERO,Rational.of(3,5),Rational.ZERO,Rational.ZERO,Rational.of(4,5),Rational.ZERO,Rational.ZERO,Rational.ZERO}};
        for(Rational[] values:candidates) {
            RationalVector u=new RationalVector(values); RationalMatrix rows=cliffordRows(u);
            RationalMatrix right=FiniteAlgebraFieldAction.spinCentraliserProfile(rows);
            RationalMatrix left=FiniteAlgebraFieldAction.octonionLeftSpinCentraliserProfile(rows);
            RationalMatrix full=FiniteAlgebraFieldAction.octonionFullOrthogonalCentraliserProfile(rows);
            assertEquals(Rational.of(9),right.get(0,2));
            assertEquals(Rational.of(15),left.get(0,2)); assertEquals(Rational.ZERO,left.get(0,3)); assertEquals(Rational.of(15),left.get(0,4));
            assertEquals(Rational.of(28),full.get(0,1)); assertEquals(Rational.of(16),full.get(0,2)); assertEquals(Rational.ONE,full.get(0,3)); assertEquals(Rational.of(15),full.get(0,4));
            for(RationalMatrix p:Arrays.asList(right,left,full)) assertEquals(Rational.ZERO,p.get(0,5));
            RationalMatrix weak=FiniteAlgebraFieldAction.octonionColourWeakCertificate(u);
            assertEquals(new RationalMatrix(new Rational[][]{{Rational.of(9),Rational.of(8),Rational.of(2),Rational.of(6),Rational.of(4),Rational.of(2),Rational.ZERO}}),weak);
        }
    }
    @Test public void genuineInternalSpinSevenTransportIsNotNecessarilyProductTransport() {
        RationalMatrix u=RationalOctonion.I.leftMultiplicationMatrix().multiply(RationalOctonion.J.leftMultiplicationMatrix());
        RationalMatrix plus=FiniteAlgebraFieldAction.octonionSpinTransportCertificate(u),minus=FiniteAlgebraFieldAction.octonionSpinTransportCertificate(u.scale(Rational.of(-1)));
        assertEquals(Rational.ZERO,plus.get(0,0)); assertEquals(Rational.ZERO,plus.get(0,1)); assertEquals(Rational.ZERO,plus.get(0,2)); assertEquals(Rational.ONE,plus.get(0,3));
        assertTrue(plus.get(0,4).signum()>0); assertTrue(plus.get(0,5).signum()>0);
        for(int i=1;i<8;i++) for(int j=0;j<7;j++) {
            assertEquals(plus.get(i,j),minus.get(i,j));
            assertEquals(i==j+1?Rational.of(i<=2?-1:1):Rational.ZERO,plus.get(i,j));
        }
        FiniteAlgebraConnection connection=chords(cdt(2,2),u); assertFalse(connection.productCompatible());
        assertEquals(plus,DAOModuleFlow.octonionSpinTransportCertificate(new ConcreteMathematics(),u).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        for(RationalMatrix g:Arrays.asList(cycle(),quaternionSign(),moveAxis())) {
            RationalMatrix cert=FiniteAlgebraFieldAction.octonionSpinTransportCertificate(g);
            for(int c:Arrays.asList(0,1,2,4,5)) assertEquals(Rational.ZERO,cert.get(0,c));
            assertEquals(Rational.ONE,cert.get(0,3));
        }
    }
    @Test public void identicalVectorTransportDoesNotDetermineTheCdtSpinLiftSigns() {
        RationalMatrix id=RationalMatrix.identity(8),minus=id.scale(Rational.of(-1));
        RationalMatrix a=FiniteAlgebraFieldAction.octonionSpinTransportCertificate(id),b=FiniteAlgebraFieldAction.octonionSpinTransportCertificate(minus);
        for(int i=1;i<8;i++) for(int j=0;j<7;j++) assertEquals(a.get(i,j),b.get(i,j));
        assertEquals(Rational.ZERO,b.get(0,1)); assertEquals(Rational.ONE,b.get(0,3));
        FiniteAlgebraConnection flat=chords(cdt(2,2)),twisted=chords(cdt(2,2),minus);
        assertEquals(7,flat.octonionParallelImaginaryProjector().rank()); assertTrue(twisted.octonionParallelImaginaryProjector().isZero());
        assertFalse(twisted.productCompatible());
    }
    @Test public void p1CompatibilityFormIsConstantOnTheEntireNativeComplexSphereThroughFlow() {
        Rational[][] frame=zeros(7,8); for(int i=0;i<7;i++) frame[i][i+1]=Rational.ONE;
        RationalMatrix rows=new RationalMatrix(frame),form=FiniteAlgebraFieldAction.spinRightComplexCompatibilityForm(rows);
        assertEquals(RationalMatrix.identity(7).scale(Rational.of(72)),form);
        ConcreteMathematics math=new ConcreteMathematics();
        assertEquals(form,DAOModuleFlow.spinRightComplexCompatibilityForm(math,rows).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        RationalMatrix input=cliffordRows(axis(4));
        assertEquals(FiniteAlgebraFieldAction.octonionLeftSpinCentraliserProfile(input),DAOModuleFlow.octonionLeftSpinCentraliserProfile(math,input).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(FiniteAlgebraFieldAction.octonionFullOrthogonalCentraliserProfile(input),DAOModuleFlow.octonionFullOrthogonalCentraliserProfile(math,input).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(FiniteAlgebraFieldAction.octonionColourWeakCertificate(axis(4)),DAOModuleFlow.octonionColourWeakCertificate(math,axis(4)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(FiniteAlgebraFieldAction.oddCliffordVolumeCertificate(rows),DAOModuleFlow.oddCliffordVolumeCertificate(math,rows).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        RationalMatrix factor=RationalMatrix.identity(8);
        assertEquals(FiniteAlgebraFieldAction.nativeMomentEnergyCertificate(factor),DAOModuleFlow.nativeMomentEnergyCertificate(math,factor).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void complexUnitValidationRejectsScalarAndNonUnitInputs() {
        for(RationalVector u:Arrays.asList(axis(0),axis(1).scale(Rational.of(2)))) {
            try { FiniteAlgebraFieldAction.octonionColourWeakCertificate(u); fail("Expected invalid complex unit"); } catch(RuntimeException expected) { }
        }
    }
}
