package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.DAOModuleFlow;
import algebraflow.imp.TwoTierFlow;
import mathematics.linear.*;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Task104: the self-adjoint Dixon fibre gap. Exact witness 4/9 from nine pairwise
 * anticommuting self-adjoint involutions (improving the Task100 bound 4/3), the exact
 * clique profile of the self-adjoint basis, and the Motzkin-Straus reduction for
 * basis-diagonal moment matrices. The global value m_+=4/9 for arbitrary moment
 * matrices is NOT asserted here (numerical evidence only). */
public class Task104DixonHermitianGapExactTest {
    /** Nine self-adjoint basis units: i_C e1,i_C e2,i_C e3,i_C e4, i_C k_H e4 u, i_C j_H e4 u, i_H e5, i_H e6, i_H e7. */
    static final int[] NINE={3,5,7,9,2*(32+3*8+4)+1,2*(32+2*8+4)+1,2*(8+5),2*(8+6),2*(8+7)};
    static RationalMatrix nineClique() {
        Rational[][] r=new Rational[9][128];
        for(int i=0;i<9;i++) { Arrays.fill(r[i],Rational.ZERO); r[i][NINE[i]]=Rational.ONE; }
        return new RationalMatrix(r);
    }
    static RationalMatrix signedDesign(RationalMatrix rows,Rational factor) {
        Rational[][] out=new Rational[2*rows.rows()][rows.columns()];
        for(int i=0;i<rows.rows();i++) for(int k=0;k<rows.columns();k++) { out[2*i][k]=rows.get(i,k).multiply(factor); out[2*i+1][k]=rows.get(i,k).multiply(factor).negate(); }
        return new RationalMatrix(out);
    }
    static RationalDixonZ2 el(RationalMatrix m,int i) { return RationalDixonZ2.fromVector(m.row(i)); }

    @Test public void selfAdjointBasisCliqueProfileHasCliqueNumberNine() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix profile=FiniteAlgebraFieldAction.dixonHermitianCliqueProfile();
        RationalMatrix expected=Task084SpectralExtensionExactTest.mat(new long[][]{{1,1},{3,165},{5,1152},{7,1616},{9,80}});
        assertEquals(expected,profile);
        assertEquals(expected,DAOModuleFlow.dixonHermitianCliqueProfile(m).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(expected,TwoTierFlow.dixonHermitianCliqueProfile(m).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        RationalMatrix basis=FiniteAlgebraFieldAction.dixonHermitianBasis();
        assertEquals(64,basis.rows());
        // every self-adjoint basis unit is an involution: x*=x, x^2=1
        for(int i=0;i<64;i++) { RationalDixonZ2 x=el(basis,i); assertTrue(x.isHermitian()); assertEquals(RationalDixonZ2.ONE,x.multiply(x)); }
    }

    @Test public void nineAnticommutingSelfAdjointInvolutionsGiveExactEnergyFourNinths() {
        ConcreteMathematics m=new ConcreteMathematics();
        RationalMatrix nine=nineClique();
        RationalMatrix g=FiniteAlgebraFieldAction.anticommutationGraph(nine);
        for(int i=0;i<9;i++) for(int j=0;j<9;j++) assertEquals(i==j?Rational.ZERO:Rational.ONE,g.get(i,j));
        assertEquals(g,TwoTierFlow.anticommutationGraph(m,nine).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        for(int i=0;i<9;i++) { assertTrue(el(nine,i).isHermitian()); assertEquals(RationalDixonZ2.ONE,el(nine,i).multiply(el(nine,i))); }
        // uniform centred measure on the eighteen points +-c_i, realised as a native CST field with 18 rows
        FiniteAlgebraFieldAction action=FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(18),CCDRFinitePath.AlgebraicRoute.TWO_TIER);
        RationalMatrix field=signedDesign(nine,Rational.ONE);
        RationalMatrix e=action.nativeUniformMeasureEnergies(field);
        assertEquals(Arrays.asList(Rational.of(4,9),Rational.ZERO,Rational.ONE,Rational.ONE),Arrays.asList(e.get(0,0),e.get(0,1),e.get(0,2),e.get(0,3)));
        assertEquals(e,TwoTierFlow.nativeUniformMeasureEnergies(m,action,field).<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertTrue(Rational.of(4,9).compareTo(Rational.of(4,3))<0);
        // anti-self-adjoint copy i_C c_i: same energy (central isometry), defect 4 per unit row
        RationalDixonZ2 ic=RationalDixonZ2.fromComplex(new RationalComplex(Rational.ZERO,Rational.ONE));
        Rational[][] anti=new Rational[18][];
        for(int i=0;i<18;i++) { RationalVector v=ic.multiply(el(field,i)).toVector(); anti[i]=new Rational[128]; for(int k=0;k<128;k++) anti[i][k]=v.get(k); }
        RationalMatrix ea=action.nativeUniformMeasureEnergies(new RationalMatrix(anti));
        assertEquals(Rational.of(4,9),ea.get(0,0)); assertEquals(Rational.of(4),ea.get(0,1)); assertEquals(Rational.of(-1),ea.get(0,2));
    }

    @Test public void basisDiagonalMomentEnergyIsTheMotzkinStrausFormOfTheCommutationGraph() {
        // Pair energy between self-adjoint basis units is 4 if they commute and 0 if they anticommute.
        RationalMatrix basis=FiniteAlgebraFieldAction.dixonHermitianBasis();
        RationalMatrix g=FiniteAlgebraFieldAction.anticommutationGraph(basis);
        FiniteAlgebraFieldAction action=FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(64),CCDRFinitePath.AlgebraicRoute.TWO_TIER);
        RationalMatrix w=action.nativeAnticommutatorPotential(basis);
        for(int i=0;i<64;i++) for(int j=0;j<64;j++) assertEquals(g.get(i,j).signum()!=0?Rational.ZERO:Rational.of(4),w.get(i,j));
        // hence E(p)=4 p^T (I+A_comm) p = 4(1 - sum_{i!=j anticommuting} p_i p_j) >= 4/omega = 4/9 (Motzkin-Straus),
        // with equality at the uniform weight on a maximum clique; check the equality case and a non-clique weight.
        int[] clique=new int[9]; int c=0;
        for(int i=0;i<64;i++) for(int k:NINE) if(basis.get(i,k).signum()!=0) clique[c++]=i;
        assertEquals(9,c);
        Rational e=Rational.ZERO;
        for(int a:clique) for(int b:clique) e=e.add(w.get(a,b));
        assertEquals(Rational.of(4,9),e.multiply(Rational.of(1,81)));
        Rational uniform=Rational.ZERO;
        for(int i=0;i<64;i++) for(int j=0;j<64;j++) uniform=uniform.add(w.get(i,j));
        assertEquals(Rational.of(65,32),uniform.multiply(Rational.of(1,4096)));
    }

    @Test public void nullMeasureAndCliqueMeasureBracketThePenalisedDixonFunctional() {
        // E+lambda*D: the centred null pair {a,-a} gives (0,2); the clique gives (4/9,0).
        FiniteAlgebraFieldAction action=FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(2),CCDRFinitePath.AlgebraicRoute.TWO_TIER);
        RationalVector a=Task100HermitianSelectorExactTest.task099Nilpotent().toVector();
        Rational[][] rows=new Rational[2][128];
        for(int k=0;k<128;k++) { rows[0][k]=a.get(k); rows[1][k]=a.get(k).negate(); }
        RationalMatrix e=action.nativeUniformMeasureEnergies(new RationalMatrix(rows));
        assertEquals(Rational.ZERO,e.get(0,0)); assertEquals(Rational.of(2),e.get(0,1)); assertEquals(Rational.ZERO,e.get(0,2));
    }

    @Test public void complexifiedSpinFactorCannotGoBelowFourNinthsEvenWithAntiHermitianWeight() {
        // For x=A+i_C B, y=A'+i_C B' with A,B,A',B' in the real span V9 of the clique,
        // {x,y}=2 z^T w 1 (z=A+iB in C^9), so E=4||E[z z^*]||_F^2 >= 4/9: the complexified
        // spin factor does NOT reach the numerically observed penalised curve 2 lambda - 9 lambda^2/4.
        RationalMatrix nine=nineClique();
        RationalDixonZ2 ic=RationalDixonZ2.fromComplex(new RationalComplex(Rational.ZERO,Rational.ONE));
        Rational[][] f=new Rational[36][]; int row=0;
        for(int i=0;i<9;i++) for(int s=-1;s<=1;s+=2) for(int u=-1;u<=1;u+=2) {
            RationalDixonZ2 c=el(nine,i);
            RationalDixonZ2 x=c.scale(Rational.of(4*s,5)).add(ic.multiply(c).scale(Rational.of(3*u,5)));
            RationalVector v=x.toVector(); f[row]=new Rational[128]; for(int k=0;k<128;k++) f[row][k]=v.get(k); row++;
            // the anticommutator of two elements of C(x)V9 is a complex scalar
            RationalDixonZ2 y=el(nine,(i+1)%9).add(ic.multiply(c));
            RationalDixonZ2 ac=x.multiply(y).add(y.multiply(x));
            for(int k=1;k<64;k++) assertTrue(ac.coordinate(k).equals(RationalDixonZ2.ZERO.coordinate(k)));
        }
        FiniteAlgebraFieldAction action=FiniteAlgebraFieldAction.cst(FiniteCausalSet.chain(36),CCDRFinitePath.AlgebraicRoute.TWO_TIER);
        RationalMatrix e=action.nativeUniformMeasureEnergies(new RationalMatrix(f));
        assertEquals(Rational.of(4,9),e.get(0,0));
        assertEquals(Rational.of(36,25),e.get(0,1));
        assertEquals(Rational.of(7,25),e.get(0,2));
        assertEquals(Rational.ONE,e.get(0,3));
    }
}
