package mathematics;

import mathematics.core.MathFailure;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.representation.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign34NativeTestSupport.*;

/** Package B: Clifford minimal ideals against the ABS table and complete finite Dirac solution spaces with KO signs. */
public class Campaign34SpectralKOExactTest {
    /** Expected (type, dim S, split) from (p - q) mod 8 with e_i^2 = +1 for i < p: 0,2 R; 1 R+R; 3,7 C; 4,6 H; 5 H+H. */
    static Object[] abs(int p,int q){ int n=p+q,r=((p-q)%8+8)%8; switch(r){
        case 0: case 2: return new Object[]{DivisionAlgebraType.Type.REAL,1<<(n/2),false};
        case 1: return new Object[]{DivisionAlgebraType.Type.REAL,1<<((n-1)/2),true};
        case 3: case 7: return new Object[]{DivisionAlgebraType.Type.COMPLEX,1<<((n+1)/2),false};
        case 4: case 6: return new Object[]{DivisionAlgebraType.Type.QUATERNIONIC,1<<((n+2)/2),false};
        default: return new Object[]{DivisionAlgebraType.Type.QUATERNIONIC,1<<((n+1)/2),true}; } }
    @Test public void minimalIdealsMatchTheABSTableUpToDimensionSix(){
        for(int n=1;n<=6;n++) for(int p=0;p<=n;p++) { int q=n-p; CliffordMinimalIdeal c=CliffordMinimalIdeal.compute(p,q); Object[] e=abs(p,q); String tag="Cl("+p+","+q+")";
            assertEquals(tag,e[0],c.endomorphismType.type); assertEquals(tag,e[1],c.idealDimension()); assertEquals(tag,e[2],c.splitCenter); assertTrue(tag,c.verify());
            int d=c.endomorphismType.type==DivisionAlgebraType.Type.REAL?1:c.endomorphismType.type==DivisionAlgebraType.Type.COMPLEX?2:4; assertEquals(tag,d,c.commutant.size());
            assertEquals(tag,(1<<n)/c.idealDimension()/(c.splitCenter?2:1),c.regularMultiplicity()); }
    }
    @Test public void sevenDimensionalSignaturesSplitOrComplex(){
        for(int[] pq:new int[][]{{0,7},{7,0},{1,6}}) { CliffordMinimalIdeal c=CliffordMinimalIdeal.compute(pq[0],pq[1]); Object[] e=abs(pq[0],pq[1]);
            assertEquals(e[0],c.endomorphismType.type); assertEquals(e[1],c.idealDimension()); assertEquals(e[2],c.splitCenter); }
        try { CliffordMinimalIdeal.compute(4,4); fail(); } catch(MathFailure f) { assertEquals(MathFailure.Kind.INVALID_MEMBER,f.kind()); }
    }
    @Test public void toyFiniteDiracSpacesAndKOSigns(){
        FiniteDiracModuli p=toyDirac(), mi=FiniteDiracModuli.solve(Collections.singletonList(ComplexRationalMatrix.identity(2)),ComplexRationalMatrix.identity(2),null,-1);
        assertEquals(3,p.dimension()); assertEquals(1,mi.dimension()); assertEquals(Integer.valueOf(1),p.epsilon);
        assertTrue(p.orderZero); assertTrue(p.recheckBasis()); assertTrue(mi.recheckBasis());
        assertEquals(Collections.singletonList(7),p.compatibleKODimensions());
        assertEquals(Collections.singletonList(1),mi.compatibleKODimensions());
        FiniteDiracModuli g=toyGraded(); assertEquals(Integer.valueOf(1),g.epsilonDoublePrime); assertTrue(g.recheckBasis());
        for(ComplexRationalMatrix d:g.solutionBasis) assertTrue(d.isHermitian());
        assertEquals(Collections.singletonList(0),g.compatibleKODimensions());
        // invalid inputs are refused
        try { FiniteDiracModuli.solve(Collections.singletonList(ComplexRationalMatrix.identity(2)),ComplexRationalMatrix.identity(2),null,2); fail(); } catch(MathFailure f) { assertEquals(MathFailure.Kind.INVALID_MEMBER,f.kind()); }
        try { FiniteDiracModuli.solve(Collections.emptyList(),ComplexRationalMatrix.identity(2),null,1); fail(); } catch(MathFailure f) { assertEquals(MathFailure.Kind.INVALID_MEMBER,f.kind()); }
    }
    @Test public void nativeDixonNucleusDiracSpacesSumToTheFirstOrderSpace(){
        Object[] d=FiniteDiracModuli.dixonNucleusData(); @SuppressWarnings("unchecked") List<ComplexRationalMatrix> a=(List<ComplexRationalMatrix>)d[0]; ComplexRationalMatrix u=(ComplexRationalMatrix)d[1];
        assertEquals(8,a.size());
        FiniteDiracModuli plus=FiniteDiracModuli.solve(a,u,null,1), minus=FiniteDiracModuli.solve(a,u,null,-1);
        assertTrue(plus.orderZero); assertTrue(plus.starClosed); assertEquals(Integer.valueOf(1),plus.epsilon);
        assertEquals(228,plus.dimension()); assertEquals(220,minus.dimension()); assertEquals(7*8*8,plus.dimension()+minus.dimension());
        assertEquals(Collections.singletonList(7),plus.compatibleKODimensions()); assertEquals(Collections.singletonList(1),minus.compatibleKODimensions());
        for(int i=0;i<plus.dimension();i+=37) assertTrue(FiniteDiracModuli.admissible(plus.solutionBasis.get(i),a,u,null,1));
        assertFalse(FiniteDiracModuli.admissible(plus.solutionBasis.get(0),a,u,null,-1)||minus.solutionBasis.isEmpty());
    }
}
