package mathematics;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.representation.FiniteMatrixGroup;
import mathematics.topology.TwistedKahlerDirac;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Package D (twisted simplicial Kähler-Dirac, refinement) and the crystallographic share (finite-group tensor invariants). */
public class Campaign34GeometryInvariantExactTest {
    static void check(int[][] K,int[] trivial,int[][] twisted){
        TwistedKahlerDirac a=new TwistedKahlerDirac(K,null,null);
        assertArrayEquals(trivial,a.bettiNumbers()); assertTrue(a.selfAdjoint()); assertTrue(a.squareIsLaplacian());
        assertEquals(Arrays.stream(trivial).sum(),a.kernelDimension()); assertEquals(a.eulerCharacteristic(),a.index());
        List<Map<List<Integer>,Integer>> h=a.z2CohomologyBasis(); assertEquals(twisted.length,h.size());
        for(int i=0;i<h.size();i++) { TwistedKahlerDirac b=a.withEdgeSigns(h.get(i)); assertTrue(b.twisted()); assertTrue(b.coboundarySquaresToZero());
            assertArrayEquals(twisted[i],b.bettiNumbers()); assertEquals(Arrays.stream(twisted[i]).sum(),b.kernelDimension()); assertEquals(a.eulerCharacteristic(),b.index()); }
    }
    @Test public void circleTorusAndProjectivePlane(){
        check(TwistedKahlerDirac.circle(),new int[]{1,1},new int[][]{{0,0}});
        check(TwistedKahlerDirac.torus(),new int[]{1,2,1},new int[][]{{0,0,0},{0,0,0}});
        check(TwistedKahlerDirac.projectivePlane(),new int[]{1,0,0},new int[][]{{0,0,1}});
    }
    @Test public void barycentricRefinementPreservesTwistedCohomology(){
        TwistedKahlerDirac rp2=new TwistedKahlerDirac(TwistedKahlerDirac.projectivePlane(),null,null), tw=rp2.twistedByH1Basis(0);
        TwistedKahlerDirac sd=tw.barycentric(); assertEquals(31,sd.count(0)); assertEquals(90,sd.count(1)); assertEquals(60,sd.count(2));
        assertTrue(sd.twisted()); assertArrayEquals(new int[]{0,0,1},sd.bettiNumbers());
        assertTrue(tw.pullbackCommutes(sd)); assertTrue(tw.pullbackIsCohomologyIsomorphism(sd));
        TwistedKahlerDirac c=new TwistedKahlerDirac(TwistedKahlerDirac.circle(),null,null); TwistedKahlerDirac cs=c.barycentric();
        assertTrue(c.pullbackCommutes(cs)); assertTrue(c.pullbackIsCohomologyIsomorphism(cs));
        try { c.pullbackMatrix(c,0); fail(); } catch(MathFailure f) { assertEquals(MathFailure.Kind.OPERATION_UNDEFINED,f.kind()); }
    }
    @Test public void nonCocycleSignsAndBadWeightsAreRefused(){
        Map<List<Integer>,Integer> bad=new HashMap<>(); bad.put(Arrays.asList(0,1),-1);
        try { new TwistedKahlerDirac(new int[][]{{0,1,2}},bad,null); fail(); } catch(MathFailure f) { assertEquals(MathFailure.Kind.OPERATION_UNDEFINED,f.kind()); }
        try { new TwistedKahlerDirac(new int[][]{{0,1}},null,Collections.singletonList(new Rational[]{Rational.ONE,Rational.of(-1)})); fail(); } catch(MathFailure f) { assertEquals(MathFailure.Kind.INVALID_MEMBER,f.kind()); }
        // positive non-unit weights change D but not its kernel dimension
        TwistedKahlerDirac w=new TwistedKahlerDirac(TwistedKahlerDirac.circle(),null,Arrays.asList(new Rational[]{Rational.ONE,Rational.of(2),Rational.of(3)},new Rational[]{Rational.of(1,2),Rational.ONE,Rational.of(5)}));
        assertTrue(w.selfAdjoint()); assertEquals(2,w.kernelDimension());
    }
    @Test public void arfCountsOfQuadraticRefinements(){
        for(int g=1;g<=4;g++) { int[] c=TwistedKahlerDirac.quadraticRefinementArfCounts(g); assertEquals((1<<(g-1))*((1<<g)+1),c[0]); assertEquals((1<<(g-1))*((1<<g)-1),c[1]); }
    }
    @Test public void pointGroupTensorInvariantsAgreeWithCharacterCounts(){
        int[][] expect={{48,1,0,2,3},{16,2,0,4,6},{8,3,0,6,9}}; FiniteMatrixGroup[] gs={FiniteMatrixGroup.cubicOh(),FiniteMatrixGroup.tetragonalD4h(),FiniteMatrixGroup.orthorhombicD2h()};
        for(int i=0;i<3;i++) { FiniteMatrixGroup g=gs[i]; assertEquals(expect[i][0],g.order());
            for(int k=1;k<=4;k++) for(FiniteMatrixGroup.Power p:FiniteMatrixGroup.Power.values()) { if(p==FiniteMatrixGroup.Power.EXTERIOR&&k>3) continue; assertEquals(Rational.of(g.invariants(k,p).size()),g.characterCount(k,p)); }
            assertEquals(expect[i][1],g.invariants(2,FiniteMatrixGroup.Power.SYMMETRIC).size()); assertEquals(expect[i][2],g.invariants(3,FiniteMatrixGroup.Power.SYMMETRIC).size());
            assertEquals(expect[i][3],g.invariants(4,FiniteMatrixGroup.Power.SYMMETRIC).size()); assertEquals(expect[i][4],g.symmetricSquareOfSymmetricPowerInvariants(2).size());
            assertEquals(Rational.of(expect[i][4]),g.characterCountSymmetricSquareOfSymmetricPower(2)); }
    }
    @Test public void signedPermutationAutomorphismsOfOctonionsFixThePhiForm(){
        FiniteMatrixGroup g=FiniteMatrixGroup.octonionSignedPermutationAutomorphisms(); assertEquals(1344,g.order());
        List<RationalVector> inv=g.invariants(3,FiniteMatrixGroup.Power.EXTERIOR); assertEquals(1,inv.size());
        Rational[] phi=FiniteMatrixGroup.octonionThreeForm(); Rational ratio=null;
        for(int i=0;i<phi.length;i++) { if(phi[i].signum()==0) { assertEquals(0,inv.get(0).get(i).signum()); continue; } Rational r=inv.get(0).get(i).divide(phi[i]); if(ratio==null) ratio=r; assertEquals(ratio,r); }
        assertEquals(Rational.ONE,g.characterCount(2,FiniteMatrixGroup.Power.SYMMETRIC));
        assertEquals(Rational.of(2),g.characterCount(4,FiniteMatrixGroup.Power.SYMMETRIC)); // G2 has only |x|^4: the finite group has an extra quartic
        try { new FiniteMatrixGroup(Collections.singletonList(new RationalMatrix(new Rational[][]{{Rational.of(2)}}))); fail(); } catch(MathFailure f) { assertEquals(MathFailure.Kind.IMPLEMENTATION_FAILURE,f.kind()); }
    }
}
