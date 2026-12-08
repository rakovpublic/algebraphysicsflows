package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Task106: centraliser of a native complex structure J=R_b inside the so(9)
 * spanned by the Task105 Clifford system, computed by exact rational linear
 * algebra on the 128-dimensional regular representation. */
public class Task106SpinCentraliserExactTest {
    static RationalMatrix withJ(int jIndex) {
        RationalMatrix c=Task104DixonHermitianGapExactTest.nineClique();
        Rational[][] rows=new Rational[10][128];
        for(int i=0;i<9;i++) for(int k=0;k<128;k++) rows[i][k]=c.get(i,k);
        Arrays.fill(rows[9],Rational.ZERO); rows[9][jIndex]=Rational.ONE;
        return new RationalMatrix(rows);
    }
    static List<List<Rational>> rows(RationalMatrix m) {
        List<List<Rational>> out=new ArrayList<>();
        for(int i=0;i<m.rows();i++) { List<Rational> r=new ArrayList<>(); for(int k=0;k<m.columns();k++) r.add(m.get(i,k)); out.add(r); }
        return out;
    }
    @Test public void rightMultiplicationByE4BreaksSo9ToATwelveDimensionalReductiveAlgebra() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix input=withJ(8);   // real coordinate 8 = octonion unit e4 in the even block
        RationalMatrix p=FiniteAlgebraFieldAction.spinCentraliserProfile(input);
        System.out.println("Task106 profile e4: "+rows(p));
        assertEquals(p,DAOModuleFlow.spinCentraliserProfile(m,input).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(p,TwoTierFlow.spinCentraliserProfile(m,input).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        // row 0: nine Clifford generators, so(9) of dimension 36, centraliser 12, centre 1, derived 11, J^2=-1
        assertEquals(Arrays.asList(Rational.of(9),Rational.of(36),Rational.of(12),Rational.ONE,Rational.of(11),Rational.ZERO),rows(p).get(0));
        // Killing/trace eigen-ideals: phi=-3/16 (dim 8, fixes a 32-dim subspace), phi=-1/16 (dim 3, no fixed vector), phi=0 (centre)
        assertEquals(Arrays.asList(Rational.of(-3,16),Rational.of(8),Rational.of(32),Rational.ZERO,Rational.ZERO,Rational.ZERO),rows(p).get(1));
        assertEquals(Arrays.asList(Rational.of(-1,16),Rational.of(3),Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO),rows(p).get(2));
        assertEquals(Arrays.asList(Rational.ZERO,Rational.ONE,Rational.ZERO,Rational.ZERO,Rational.ZERO,Rational.ZERO),rows(p).get(3));
        // centre Y: Y^2=-9/4 exactly on the 32-dim colour-singlet space, -1/4 on its 96-dim complement: |Y| ratio 3
        assertEquals(Arrays.asList(Rational.of(-9,4),Rational.of(32),Rational.of(32),Rational.of(-1),Rational.ZERO,Rational.ZERO),rows(p).get(4));
        assertEquals(Arrays.asList(Rational.of(-1,4),Rational.of(96),Rational.ZERO,Rational.of(-1),Rational.ZERO,Rational.ZERO),rows(p).get(5));
        assertEquals(6,p.rows());
    }
    @Test public void theComplexStructureIsNotSelectedRightMultiplicationByE1GivesATenDimensionalCentraliser() {
        RationalMatrix p=FiniteAlgebraFieldAction.spinCentraliserProfile(withJ(2));   // real coordinate 2 = e1
        System.out.println("Task106 profile e1: "+rows(p));
        assertEquals(Rational.of(10),p.get(0,2));
        assertEquals(Rational.ZERO,p.get(0,5));
    }
}
