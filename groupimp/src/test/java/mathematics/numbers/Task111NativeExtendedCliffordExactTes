package mathematics.numbers;
import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.FiniteAlgebraFieldAction;
import org.junit.Test;
import static org.junit.Assert.*;

/** Distinct native operator frames: the old nine-generator no-extension theorem is NOT contradicted. */
public class Task111NativeExtendedCliffordExactTest {
    @Test public void nativeNucleusSuppliesDifferentTenAndElevenPositiveCliffordFrames() {
        ConcreteMathematics math=new ConcreteMathematics();
        for(int size:new int[]{10,11}) {
            RationalMatrix c=FiniteAlgebraFieldAction.dixonExtendedCliffordCertificate(Rational.of(size));
            assertEquals(Rational.of(size),c.get(0,0));
            for(int col:new int[]{1,2,3,4}) assertEquals(Rational.ZERO,c.get(0,col));
            assertEquals(size==11?Rational.ZERO:Rational.of(256),c.get(0,5));
            assertEquals(Rational.of(-1),c.get(1,0));
            for(int col:new int[]{1,2,3,6,7}) assertEquals(Rational.ZERO,c.get(1,col));
            assertEquals(Rational.of(64),c.get(1,4));assertEquals(Rational.of(64),c.get(1,5));
            assertEquals(Rational.of(256),c.get(2,0));assertEquals(Rational.of(256),c.get(2,1));
            assertEquals(c,TwoTierFlow.dixonExtendedCliffordCertificate(math,Rational.of(size)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        }
        RationalMatrix frame=FiniteAlgebraFieldAction.dixonExtendedCliffordFrame(Rational.of(10));
        assertEquals(1280,frame.rows());assertEquals(128,frame.columns());
        assertEquals(frame,TwoTierFlow.dixonExtendedCliffordFrame(math,Rational.of(10)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
    }
    @Test public void extendedCentralisersLoseColourRatherThanGiveAnSmAlgebraByDimension() {
        RationalMatrix ten=FiniteAlgebraFieldAction.dixonExtendedSpinProfile(new RationalVector(Rational.of(10),Rational.ZERO));
        RationalMatrix eleven=FiniteAlgebraFieldAction.dixonExtendedSpinProfile(new RationalVector(Rational.of(11),Rational.ZERO));
        RationalMatrix graded=FiniteAlgebraFieldAction.dixonExtendedSpinProfile(new RationalVector(Rational.of(11),Rational.ONE));
        System.out.println("Task111 exact native Spin10 "+ten+" Spin11 "+eleven+" graded "+graded);
        assertEquals(Rational.of(45),ten.get(0,1));assertEquals(Rational.of(10),ten.get(0,2));assertEquals(Rational.ONE,ten.get(0,3));assertEquals(Rational.of(9),ten.get(0,4));
        assertEquals(Rational.of(55),eleven.get(0,1));assertEquals(Rational.of(13),eleven.get(0,2));assertEquals(Rational.ONE,eleven.get(0,3));assertEquals(Rational.of(12),eleven.get(0,4));
        assertEquals(Rational.of(10),graded.get(0,2));assertEquals(Rational.ONE,graded.get(0,3));assertEquals(Rational.of(9),graded.get(0,4));
        // Compact semisimple dimensions 9 and 12 force A1^3 and A1^4, not A2.
        int derived=0;for(int i=1;i<eleven.rows();i++) if(eleven.get(i,2).signum()>=0 && eleven.get(i,3).signum()==0 && eleven.get(i,0).signum()<0) derived+=eleven.get(i,1).numerator().intValue();
        assertEquals(12,derived);
        assertEquals(graded,TwoTierFlow.dixonExtendedSpinProfile(new ConcreteMathematics(),new RationalVector(Rational.of(11),Rational.ONE)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        System.out.println("Task111 native Spin10 "+ten+" Spin11 "+eleven+" graded "+graded);
    }
    @Test public void unrequestedSizesAndNonBooleanGradingFlagsAreRejected() {
        try {FiniteAlgebraFieldAction.dixonExtendedCliffordFrame(Rational.of(12));fail("invalid size");}catch(RuntimeException expected){}
        try {FiniteAlgebraFieldAction.dixonExtendedSpinProfile(new RationalVector(Rational.of(11),Rational.of(2)));fail("invalid grading flag");}catch(RuntimeException expected){}
    }
}
