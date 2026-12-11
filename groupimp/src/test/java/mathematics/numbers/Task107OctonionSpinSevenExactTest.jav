package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Task107 (P1-P3, DA/O carrier): the seven imaginary octonion units give the
 * native Cl(0,7) system on O(Q); the centraliser of J=R_{e_b} in the resulting
 * spin(7) is computed exactly. */
public class Task107OctonionSpinSevenExactTest {
    static RationalMatrix rows(int jIndex,boolean includeJ) {
        Rational[][] r=new Rational[includeJ?8:7][8];
        for(int i=0;i<7;i++) { Arrays.fill(r[i],Rational.ZERO); r[i][i+1]=Rational.ONE; }
        if(includeJ) { Arrays.fill(r[7],Rational.ZERO); r[7][jIndex]=Rational.ONE; }
        return new RationalMatrix(r);
    }
    static RationalMatrix mat(long[][] a){return Task084SpectralExtensionExactTest.mat(a);}
    @Test public void sevenImaginaryUnitsAreANativeCliffordSystemWithSpinSevenSpan() {
        RationalMatrix units=rows(0,false);
        RationalMatrix g=FiniteAlgebraFieldAction.anticommutationGraph(units);
        for(int i=0;i<7;i++) for(int j=0;j<7;j++) assertEquals(i==j?Rational.ZERO:Rational.ONE,g.get(i,j));
        // L_{e_i}L_{e_j}+L_{e_j}L_{e_i} = -2 delta_ij I (alternativity) checked on the native left matrices
        for(int i=1;i<8;i++) for(int j=1;j<8;j++) {
            RationalMatrix li=Task100HermitianSelectorExactTest.octonionBasis(i).leftMultiplicationMatrix(),lj=Task100HermitianSelectorExactTest.octonionBasis(j).leftMultiplicationMatrix();
            assertEquals(RationalMatrix.identity(8).scale(Rational.of(i==j?-2:0)),li.multiply(lj).add(lj.multiply(li)));
        }
    }
    @Test public void everyRightImaginaryUnitBreaksSpinSevenToSu3PlusU1WithChargeRatioThree() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix expected=mat(new long[][]{{7,21,9,1,8,0},{-3,8,2,0,0,0},{0,1,0,0,0,0}});
        for(int b=1;b<8;b++) {
            RationalMatrix p=FiniteAlgebraFieldAction.spinCentraliserProfile(rows(b,true));
            for(int r=0;r<3;r++) for(int c=0;c<6;c++) assertEquals(expected.get(r,c),p.get(r,c));
            // Y^2=-9/4 on the 2-dim colour singlet, -1/4 on the 6-dim colour triplet
            assertEquals(Arrays.asList(Rational.of(-9,4),Rational.of(2),Rational.of(2),Rational.of(-1)),Arrays.asList(p.get(3,0),p.get(3,1),p.get(3,2),p.get(3,3)));
            assertEquals(Arrays.asList(Rational.of(-1,4),Rational.of(6),Rational.ZERO,Rational.of(-1)),Arrays.asList(p.get(4,0),p.get(4,1),p.get(4,2),p.get(4,3)));
            assertEquals(5,p.rows());
            if(b==7) assertEquals(p,DAOModuleFlow.spinCentraliserProfile(m,rows(b,true)).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        }
    }
}
