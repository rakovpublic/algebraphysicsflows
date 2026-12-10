package mathematics;

import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import mathematics.core.MathFailure;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;

/** C2 + D1 integration: generic Lie superalgebra presentations and the generic Chevalley-Eilenberg constructor. */
public class Campaign32SuperLieCEExactTest {
    /** osp(1|2) basis H,E,F,Q+,Q- typed independently from the standard relations. */
    static LieSuperElement.Structure osp12(){
        int n=5; Rational[] t=new Rational[125]; Arrays.fill(t,q(0)); int[] p={0,0,0,1,1};
        int[][] br={{0,1,1,2},{0,2,2,-2},{1,2,0,1},{0,3,3,1},{0,4,4,-1},{1,4,3,-1},{2,3,4,-1},{3,3,1,2},{4,4,2,-2},{3,4,0,1}};
        for(int[] b:br){int i=b[0],j=b[1],k=b[2];t[(k*n+i)*n+j]=q(b[3]);if(i!=j)t[(k*n+j)*n+i]=p[i]*p[j]==1?q(b[3]):q(-b[3]);}
        return new LieSuperElement.Structure(p,new RationalTensor(new int[]{n,n,n},t));
    }
    static LieSuperElement.Structure sl2(){ return osp12().restrict(Arrays.asList(v(1,0,0,0,0),v(0,1,0,0,0),v(0,0,1,0,0))); }
    static int[] ceBetti(LieSuperElement.Structure g,int top){ SemiFreeDGA ce=g.chevalleyEilenberg(); int[] b=new int[top+1]; for(int k=0;k<=top;k++) b[k]=ce.cohomologyDimension(k,k); return b; }
    @Test public void superJacobiAndSkewAreCheckedOnPresentations(){
        assertEquals(9,LieSuperElement.Structure.gl(2,1).dimension());
        assertEquals(5,osp12().dimension());
        // break super-Jacobi: change one structure constant of osp(1|2) consistently with skew symmetry
        RationalTensor c=osp12().constants(); Rational[] t=new Rational[125]; for(int k=0;k<5;k++)for(int i=0;i<5;i++)for(int j=0;j<5;j++)t[(k*5+i)*5+j]=c.get(k,i,j);
        t[(1*5+3)*5+3]=q(3);
        try{ new LieSuperElement.Structure(new int[]{0,0,0,1,1},new RationalTensor(new int[]{5,5,5},t)); fail(); }catch(MathFailure e){ assertTrue(e.getMessage().contains("Jacobi")); }
        // odd-odd bracket must be symmetric: antisymmetric choice rejected
        Rational[] u=new Rational[27]; Arrays.fill(u,q(0)); u[(0*3+1)*3+2]=q(1); u[(0*3+2)*3+1]=q(-1);
        try{ new LieSuperElement.Structure(new int[]{0,1,1},new RationalTensor(new int[]{3,3,3},u)); fail(); }catch(MathFailure e){ assertTrue(e.getMessage().contains("skew")); }
        u[(0*3+2)*3+1]=q(1); assertEquals(3,new LieSuperElement.Structure(new int[]{0,1,1},new RationalTensor(new int[]{3,3,3},u)).dimension());
    }
    @Test public void genericCEMatchesIndependentCohomology(){
        // even: H*(sl2)=Lambda(x3) (Whitehead); abelian (1|0): exterior on one generator.
        assertArrayEquals(new int[]{1,0,0,1},ceBetti(sl2(),3));
        Rational[] z=new Rational[1]; z[0]=q(0);
        assertArrayEquals(new int[]{1,1,0},ceBetti(new LieSuperElement.Structure(new int[]{0},new RationalTensor(new int[]{1,1,1},z)),2));
        // odd abelian (0|1): CE = polynomial algebra on an even ghost with d=0, so every degree has dimension 1.
        assertArrayEquals(new int[]{1,1,1,1,1},ceBetti(new LieSuperElement.Structure(new int[]{1},new RationalTensor(new int[]{1,1,1},z)),4));
        // mixed: osp(1|2) has the cohomology of sl2 (Fuks), computed here from the generic constructor.
        assertArrayEquals(new int[]{1,0,0,1,0},ceBetti(osp12(),4));
        // mixed: gl(1|1) and gl(2|1) low degrees.
        assertArrayEquals(new int[]{1,1,0},ceBetti(LieSuperElement.Structure.gl(1,1),2));
        assertEquals(1,ceBetti(LieSuperElement.Structure.gl(2,1),1)[1]);
    }
    @Test public void wrongCESignIsRejectedByDSquaredCheck(){
        LieSuperElement.Structure g=osp12(); SemiFreeDGA ce=g.chevalleyEilenberg(); SuperPolynomial.Signature s=ce.presentation().signature();
        List<SuperPolynomial> wrong=new ArrayList<>();
        for(int k=0;k<5;k++){ SuperPolynomial t=SuperPolynomial.zero(s); for(int i=0;i<5;i++)for(int j=0;j<5;j++){ Rational x=g.f(k,i,j); if(x.signum()==0)continue; t=t.add(SuperPolynomial.generator(s,i).multiply(SuperPolynomial.generator(s,j)).scale(x.multiply(Rational.of(-1,2)))); } wrong.add(t); }
        try{ new SemiFreeDGA.Presentation(s,wrong); fail("unsigned CE differential must fail d^2=0 for odd generators"); }catch(MathFailure e){ assertTrue(e.getMessage().contains("d^2")); }
    }
    @Test public void evenCEBridgesToExistingExteriorDGA(){
        ExteriorDifferentialElement e=sl2().chevalleyEilenberg().toExterior();
        assertEquals(3,e.generatorImages().size());
        for(RationalExterior x:e.generatorImages()) assertEquals(Arrays.asList(2),x.degrees());
        try{ osp12().chevalleyEilenberg().toExterior(); fail(); }catch(MathFailure expected){}
    }
    @Test public void structureTheoryAndQuotientsAreExact(){
        LieSuperElement.Structure g=LieSuperElement.Structure.gl(1,1);
        assertEquals(1,g.center().size()); assertEquals(3,g.derived().size());
        assertTrue(g.solvable()); assertFalse(g.nilpotent());
        LieSuperElement.Structure sl=g.restrict(g.derived()); assertTrue(sl.nilpotent());
        assertFalse(osp12().solvable()); assertEquals(5,osp12().killing().rank());
        LieSuperElement.Structure q=g.quotient(g.center()); assertEquals(3,q.dimension());
        try{ g.quotient(Collections.singletonList(v(0,1,0,0))); fail(); }catch(MathFailure expected){}
    }
    @Test public void ceMapsAreFunctorialChainMaps(){
        LieSuperElement.Structure g=LieSuperElement.Structure.gl(1,1);
        SemiFreeDGAMorphism id=SemiFreeDGAMorphism.identity(g.chevalleyEilenberg().presentation());
        assertTrue(id.quasiIsomorphismOnPieces(3,3)); assertEquals(id,id.compose(id));
        RationalMatrix bad=RationalMatrix.identity(4).scale(q(2));
        assertFalse(SemiFreeDGAMorphism.isLieMorphism(g,g,bad));
        try{ SemiFreeDGAMorphism.chevalleyEilenberg(g,g,bad); fail(); }catch(MathFailure expected){}
        RationalMatrix inc=ExactLinear.columns(g.derived(),4); LieSuperElement.Structure d=g.restrict(g.derived());
        SemiFreeDGAMorphism f=SemiFreeDGAMorphism.chevalleyEilenberg(d,g,inc);
        assertEquals(d.chevalleyEilenberg().presentation(),f.target());
    }
}
