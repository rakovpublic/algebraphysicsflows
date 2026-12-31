package mathematics.jordan;

import java.util.ArrayList;
import java.util.List;
import mathematics.core.MathFailure;
import mathematics.numbers.RationalComplex;
import org.junit.Test;
import static org.junit.Assert.*;

/** Small exact controls for the determinant-twisted dual inside the S115 owner. */
public class Session128OppositeSectorTest {
    private static RationalComplex[][] block(RationalComplex[][] u, int e, int n) {
        List<Integer> slots=new ArrayList<>();
        for(int i=0;i<Session84Base.EVEN.length;i++){
            int mask=Session84Base.EVEN[i];
            if(Integer.bitCount(mask&3)==e&&Integer.bitCount(mask>>2)==n)slots.add(i);
        }
        RationalComplex[][] m=Session114SourcePairStandardModel.evenExterior(u),s=Qi.zero(slots.size(),slots.size());
        for(int i=0;i<slots.size();i++)for(int j=0;j<slots.size();j++)s[i][j]=m[slots.get(i)][slots.get(j)];
        return s;
    }
    private static RationalComplex[][] dual(RationalComplex[][] u,int e,int n){
        return Session115PairTransport.complementaryCovector(u,e,n,block(u,e,n));
    }
    @Test public void exactDualityAndCompositionWithNontrivialDeterminants(){
        RationalComplex[][] u=Qi.identity(5),v=Qi.identity(5);
        u[0][0]=Qi.of(2,1);u[0][1]=Qi.I;u[2][3]=Qi.ONE;u[4][4]=Qi.of(3,0);
        v[1][0]=Qi.ONE;v[3][4]=Qi.I;v[3][3]=Qi.of(0,-1);
        assertFalse(Qi.equal(Qi.mul(v,u),Qi.mul(u,v)));
        boolean wrongOrder=false;
        for(int e=0;e<=2;e++)for(int n=0;n<=3;n++)if(((e+n)&1)==0){
            RationalComplex[][] a=dual(u,e,n),b=dual(v,e,n);
            assertTrue(Qi.equal(a,Qi.transpose(Session107Effective.inverse(block(u,e,n)))));
            assertTrue(Qi.equal(dual(Qi.mul(v,u),e,n),Qi.mul(b,a)));
            wrongOrder|=!Qi.equal(Qi.mul(a,b),Qi.mul(b,a));
        }
        assertTrue(wrongOrder);
        // In degree zero the unnormalized complementary action is det(u), not 1.
        assertFalse(Qi.ONE.equals(Session88Clifford.det(u)));
        assertTrue(Qi.equal(dual(u,0,0),Qi.identity(1)));
    }
    @Test public void rejectsSingularMixedOddAndMismatchedInputs(){
        RationalComplex[][] singular=Qi.identity(5);singular[0][0]=Qi.ZERO;
        assertTrue(assertThrows(MathFailure.class,()->dual(singular,0,0)).getMessage().contains("invertible creator arrow"));
        RationalComplex[][] mixed=Qi.identity(5);mixed[0][2]=Qi.ONE;
        assertTrue(assertThrows(MathFailure.class,()->dual(mixed,0,0)).getMessage().contains("E/N splitting"));
        assertTrue(assertThrows(MathFailure.class,()->Session115PairTransport.complementaryCovector(Qi.identity(5),0,1,Qi.identity(3))).getMessage().contains("even exterior bidegree"));
        RationalComplex[][] scaled=Qi.identity(5);scaled[0][0]=Qi.of(2,0);
        assertTrue(assertThrows(MathFailure.class,()->Session115PairTransport.complementaryCovector(scaled,1,1,Qi.identity(6))).getMessage().contains("covector evaluation square"));
    }
}
