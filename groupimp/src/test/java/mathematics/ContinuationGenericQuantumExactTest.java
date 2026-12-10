package mathematics;
import algebra.concrete.*;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import java.math.BigInteger;
import org.junit.Test;
import static mathematics.AdvancedNativeTestSupport.*;
import static org.junit.Assert.*;

public class ContinuationGenericQuantumExactTest {
    private final ConcreteMathematics m=new ConcreteMathematics();
    private QuantumSl2Module module(long parameter,int weight){Rational[] v=FiniteAssociativeElement.zeros(weight+1);v[0]=q(1);return new QuantumSl2Module(q(parameter),weight,new RationalVector(v));}
    @Test public void allSevenHighestWeightModulesObeyQuantumRelationsAndActualActions(){for(int n=0;n<=6;n++){QuantumSl2Module a=module(2,n);assertEquals(true,run(m,m.quantumSl2,"verify-relations",a,null));assertEquals(q(0),a.act('E').coordinates().dot(a.act('E').coordinates()));assertEquals(a.qInteger(n+1),run(m,m.quantumSl2,"quantum-dimension",a,null));assertEquals(BigInteger.valueOf(n),run(m,m.quantumSl2,"highest-weight",a,null));assertEquals(a,run(m,m.quantumSl2,"from-parameter-coordinates",q(2),payload(a)));}}
    private RationalVector payload(QuantumSl2Module a){Rational[] p=new Rational[a.highestWeight()+2];p[0]=q(a.highestWeight());for(int i=1;i<p.length;i++)p[i]=a.coordinates().get(i-1);return new RationalVector(p);}
    @Test public void fundamentalRHasTheCorrectDeformationAndNontrivialBraidEigenvalues(){QuantumSl2Module a=module(2,1);RationalMatrix expected=new RationalMatrix(new Rational[][]{{q(2),q(0),q(0),q(0)},{q(0),Rational.of(1,2),Rational.of(15,8),q(0)},{q(0),q(0),Rational.of(1,2),q(0)},{q(0),q(0),q(0),q(2)}});assertEquals(expected,run(m,m.quantumSl2,"R-matrix",a,a));RationalMatrix braid=(RationalMatrix)run(m,m.quantumSl2,"braiding-matrix",a,a);assertEquals(3,braid.eigenvalueMultiplicity(q(2)));assertEquals(1,braid.eigenvalueMultiplicity(Rational.of(-1,8)));assertEquals(v(2,0),run(m,m.quantumSl2,"fusion-highest-weights",a,a));}
    @Test public void allBoundedTensorPairsHaveComputedRAndClebschIntertwinersAndRibbonBalancing(){for(int n=0;n<=6;n++)for(int k=0;n+k<=6;k++){QuantumSl2Module a=module(2,n),b=module(2,k);assertEquals("R "+n+","+k,true,run(m,m.quantumSl2,"verify-R",a,b));assertEquals("Clebsch "+n+","+k,true,run(m,m.quantumSl2,"verify-Clebsch",a,b));assertEquals("ribbon "+n+","+k,true,run(m,m.quantumSl2,"verify-ribbon-balancing",a,b));}}
    @Test public void representationYangBaxterIsCheckedForDifferentDimensionsAndParameters(){for(int[] ns:new int[][]{{1,1,1},{2,1,2},{2,2,2},{3,1,2},{0,3,3}})for(long v:new long[]{2,3,-2})assertEquals(true,run(m,m.quantumSl2,"verify-Yang-Baxter",module(v,ns[0]),v(ns[1],ns[2])));}
    @Test public void rootOfUnityClassicalLimitContextAndWorkBoundsAreExplicitlyRejected(){assertThrows(MathFailure.class,()->module(1,1));assertThrows(MathFailure.class,()->module(0,1));assertThrows(MathFailure.class,()->run(m,m.quantumSl2,"R-matrix",module(2,1),module(3,1)));assertThrows(MathFailure.class,()->run(m,m.quantumSl2,"Clebsch-matrix",module(2,4),module(2,3)));assertThrows(MathFailure.class,()->module(2,1).verifyYangBaxter(Integer.MAX_VALUE,1));assertThrows(MathFailure.class,()->run(m,m.quantumSl2,"symmetric-q-integer",module(2,1),BigInteger.ONE.shiftLeft(90)));}
}
