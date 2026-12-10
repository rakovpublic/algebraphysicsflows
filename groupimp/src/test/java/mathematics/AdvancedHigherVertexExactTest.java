package mathematics;
import algebra.concrete.*;
import mathematics.linear.*;
import mathematics.numbers.Rational;
import mathematics.structures.*;
import org.junit.Test;
import java.math.BigInteger;
import java.util.*;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;

public class AdvancedHigherVertexExactTest {
    private RationalTensor tensor(int d,int arity,int out,int... input) {
        int size=d; for(int i=0;i<arity;i++) size*=d; Rational[] c=new Rational[size]; Arrays.fill(c,q(0)); int offset=out;
        if(out>=0) { for(int i:input) offset=offset*d+i; c[offset]=q(1); }
        int[] shape=new int[arity+1]; Arrays.fill(shape,d); return new RationalTensor(shape,c);
    }
    @Test public void boundedStasheffIdentitiesDetectNonassociativityAndSupportNonzeroTernaryOperation() {
        ConcreteMathematics m=new ConcreteMathematics(); Rational[] coefficients=new Rational[8]; Arrays.fill(coefficients,q(0));
        coefficients[0]=q(1); coefficients[5]=q(1); coefficients[6]=q(1); // 1*1=1, 1*x=x, x*1=x.
        RationalTensor binary=new RationalTensor(new int[]{2,2,2},coefficients);
        BoundedAInfinity algebra=(BoundedAInfinity)run(m,m.higher,"from-binary",v(-1,-1),binary);
        assertEquals(true,run(m,m.higher,"verify-identities",algebra,null));
        assertEquals(true,run(m,m.higher,"strict-endomorphism",algebra,RationalMatrix.identity(2)));
        assertEquals(false,run(m,m.higher,"strict-endomorphism",algebra,RationalMatrix.identity(2).scale(q(2))));
        coefficients[5]=q(0); coefficients[3]=q(1); // 1*x=0 but x*x=1, so (1*x)*x != 1*(x*x).
        BoundedAInfinity invalid=(BoundedAInfinity)run(m,m.higher,"from-binary",v(-1,-1),new RationalTensor(new int[]{2,2,2},coefficients));
        assertEquals(false,run(m,m.higher,"verify-identities",invalid,null));
        BoundedAInfinity ternary=new BoundedAInfinity(new int[]{-1,-2},Arrays.asList(tensor(2,1,-1),tensor(2,2,-1),tensor(2,3,1,0,0,0)));
        assertEquals(true,run(m,m.higher,"verify-identities",ternary,null));
    }
    @Test public void differentialAndMaurerCartanObstructionsUseSuspendedDegrees() {
        ConcreteMathematics m=new ConcreteMathematics();
        BoundedAInfinity complex=new BoundedAInfinity(new int[]{0,1},Collections.singletonList(tensor(2,1,1,0)));
        assertEquals(true,run(m,m.higher,"verify-identities",complex,null));
        assertEquals(v(0,1),run(m,m.higher,"maurer-cartan-residual",complex,v(1,0)));
        assertEquals(v(0,0),run(m,m.higher,"maurer-cartan-residual",complex,v(0,0)));
        assertEquals(false,run(m,m.higher,"strict-endomorphism",complex,matrix(new long[][]{{1,0},{0,2}})));
    }
    private TruncatedHeisenbergState mode(ConcreteMathematics m,TruncatedHeisenbergState a,int k) { return (TruncatedHeisenbergState)run(m,m.heisenberg,"heisenberg-mode",a,BigInteger.valueOf(k)); }
    private TruncatedHeisenbergState L(ConcreteMathematics m,TruncatedHeisenbergState a,int k) { return (TruncatedHeisenbergState)run(m,m.heisenberg,"virasoro-mode",a,BigInteger.valueOf(k)); }
    @Test public void heisenbergAndVirasoroRelationsOnSafeEnergySubspaces() {
        ConcreteMathematics m=new ConcreteMathematics(); TruncatedHeisenbergState vacuum=TruncatedHeisenbergState.vacuum(8),state=vacuum;
        assertEquals(v(1,1,2,3,5,7,11,15,22),run(m,m.heisenberg,"character",vacuum,null));
        assertEquals(vacuum.scale(q(0)),run(m,m.heisenberg,"translation",vacuum,null));
        for(int energy=0;energy<=3;energy++) {
            assertEquals(BigInteger.valueOf(energy),run(m,m.heisenberg,"energy",state,null));
            assertEquals(state.scale(q(energy)),L(m,state,0));
            for(int a=-2;a<=2;a++) for(int b=-2;b<=2;b++) {
                TruncatedHeisenbergState comm=mode(m,mode(m,state,b),a).add(mode(m,mode(m,state,a),b).scale(q(-1)));
                assertEquals(state.scale(q(a+b==0?a:0)),comm);
                TruncatedHeisenbergState vir=L(m,L(m,state,b),a).add(L(m,L(m,state,a),b).scale(q(-1)));
                TruncatedHeisenbergState expected=L(m,state,a+b).scale(q(a-b));
                if(a+b==0) expected=expected.add(state.scale(Rational.of((long)a*a*a-a,12)));
                assertEquals(expected,vir);
            }
            state=mode(m,state,-1);
        }
        assertEquals(q(2),run(m,m.heisenberg,"norm-squared",L(m,vacuum,-2).scale(q(2)),null));
    }
    @Test public void fieldLocalityCoefficientsAndTranslationHoldAwayFromBoundary() {
        ConcreteMathematics m=new ConcreteMathematics(); TruncatedHeisenbergState state=mode(m,TruncatedHeisenbergState.vacuum(8),-1);
        for(int a=-2;a<=1;a++) for(int b=-2;b<=1;b++) {
            TruncatedHeisenbergState result=state.scale(q(0));
            for(int j=0;j<=2;j++) {
                int left=a+2-j,right=b+j; Rational factor=q(j==1?-2:1);
                result=result.add(mode(m,mode(m,state,right),left).add(mode(m,mode(m,state,left),right).scale(q(-1))).scale(factor));
            }
            assertEquals(state.scale(q(0)),result);
        }
        for(int k=-2;k<=2;k++) assertEquals(mode(m,state,k-1).scale(q(-k)),L(m,mode(m,state,k),-1).add(mode(m,L(m,state,-1),k).scale(q(-1))));
    }
    @Test public void cutoffBoundaryIsNotMisrepresentedAsAnExactFiniteVOA() {
        ConcreteMathematics m=new ConcreteMathematics(); TruncatedHeisenbergState top=TruncatedHeisenbergState.vacuum(4);
        for(int i=0;i<4;i++) top=mode(m,top,-1);
        TruncatedHeisenbergState comm=mode(m,mode(m,top,-1),1).add(mode(m,mode(m,top,1),-1).scale(q(-1)));
        assertEquals(top.scale(q(-4)),comm); assertFalse(top.equals(comm));
    }
    @Test public void everyNewRegistrationExecutesThroughSharedMathToolAndAlgebraFlow() {
        ConcreteMathematics m=new ConcreteMathematics(); int count=0;
        for(ConcreteAlgebra<?> builder:m.algebras()) if(owns(builder)) { exerciseBuilder(m,builder); count+=builder.operations().size(); }
        assertTrue(count>140);
    }
}
