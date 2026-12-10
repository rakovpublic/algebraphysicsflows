package mathematics;

import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;

/** C3: super representations with Koszul signs; oracles are Sergeev duality, Burnside and supertrace identities. */
public class Campaign32SuperRepresentationExactTest {
    @Test public void sergeevDualityForSecondTensorPower(){
        // End_{gl(m|n)}(V tensor V) is the image of Q[S_2] (dimension 2 for m,n>=1, 2<(m+1)(n+1)).
        for(int[] pq:new int[][]{{1,1},{2,1}}){ SuperRepresentation v=SuperRepresentation.definingGl(pq[0],pq[1]),vv=v.tensor(v);
            assertEquals(2,vv.intertwiners(vv,0).size()); assertEquals(0,vv.intertwiners(vv,1).size());
            assertEquals((pq[0]-pq[1])*(pq[0]-pq[1]),vv.superDimension()); }
    }
    @Test public void superSwapIsAnEvenIntertwiner(){
        SuperRepresentation v=SuperRepresentation.definingGl(1,1),vv=v.tensor(v); int[] gr=v.grading(); int d=2; Rational[][] t=new Rational[4][4];
        for(Rational[] r:t)Arrays.fill(r,q(0)); for(int i=0;i<d;i++)for(int j=0;j<d;j++) t[j*d+i][i*d+j]=q(gr[i]*gr[j]==1?-1:1);
        RationalMatrix tau=new RationalMatrix(t); List<RationalMatrix> basis=vv.intertwiners(vv,0); List<RationalVector> flat=new ArrayList<>();
        for(RationalMatrix b:basis){Rational[] f=new Rational[16];for(int i=0;i<4;i++)for(int j=0;j<4;j++)f[i*4+j]=b.get(i,j);flat.add(new RationalVector(f));}
        Rational[] f=new Rational[16];for(int i=0;i<4;i++)for(int j=0;j<4;j++)f[i*4+j]=tau.get(i,j);
        assertTrue(ExactLinear.inSpan(flat,new RationalVector(f),16));
    }
    @Test public void dualAndEvaluationAreCompatible(){
        SuperRepresentation v=SuperRepresentation.definingGl(2,1),one=SuperRepresentation.trivial(v.algebra(),new int[]{0});
        assertEquals(1,v.tensor(v.dual()).intertwiners(one,0).size());
        assertEquals(1,v.intertwiners(v,0).size());
    }
    @Test public void irreducibilityCriteria(){
        assertTrue(SuperRepresentation.definingGl(1,1).absolutelyIrreducible());
        SuperRepresentation ad=SuperRepresentation.adjoint(LieSuperElement.Structure.gl(1,1));
        assertFalse(ad.absolutelyIrreducible()); List<RationalVector> w=ad.properSubmoduleWitness(); assertNotNull(w); assertTrue(ad.isSubmodule(w));
        SuperRepresentation q=ad.quotient(ad.generatedSubmodule(v(1,0,0,1))); assertEquals(3,q.dimension());
    }
    @Test public void invalidRepresentationsAreRejected(){
        LieSuperElement.Structure g=LieSuperElement.Structure.gl(1,1); List<RationalMatrix> a=new ArrayList<>(SuperRepresentation.definingGl(1,1).action());
        a.set(1,a.get(1).scale(q(2)));
        try{ new SuperRepresentation(g,new int[]{0,1},a); fail(); }catch(MathFailure e){ assertTrue(e.getMessage().contains("relation")); }
        try{ new SuperRepresentation(g,new int[]{0,0},SuperRepresentation.definingGl(1,1).action()); fail(); }catch(MathFailure e){ assertTrue(e.getMessage().contains("homogeneous")); }
    }
    @Test public void weightsAndTensorRoundTrip(){
        SuperRepresentation v=SuperRepresentation.definingGl(2,1);
        RationalMatrix w=v.weights(Arrays.asList(0,4,8)); assertEquals(q(1),w.get(0,0)); assertEquals(q(1),w.get(2,2)); assertEquals(q(1),w.get(2,3));
        assertEquals(v,SuperRepresentation.fromTensor(v.algebra(),v.toTensor()));
    }
}
