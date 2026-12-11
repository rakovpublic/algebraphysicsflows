package mathematics;

import mathematics.geometry.*;
import mathematics.structures.*;
import mathematics.linear.*;
import mathematics.numbers.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;
import static mathematics.AdvancedNativeTestSupport.*;
import static mathematics.Campaign33NativeTestSupport.*;

/** C4/D4: supermanifold atlases with Berezinians; the variational bicomplex, BRST and Chern-Simons descent. */
public class Campaign33SuperJetExactTest {
    static RationalVector at(long z){return v(z);}
    @Test public void projectiveSuperlinesHaveExactBerezinianCocycles(){
        SuperAtlas a=SuperAtlas.projectiveLine11();
        assertTrue(a.inverseTransitions()); assertTrue(a.cocycleFailures().isEmpty()); assertTrue(a.berezinianCocycleFailures().isEmpty());
        // oracle for a split transition: Ber = (dw/dz) / (d eta/d theta) = (-1/z^2)/(1/z) = -1/z
        GrassmannFunction b=a.berezinian(a.transitions().get(0));
        for(long z:new long[]{1,2,-3,7}) assertEquals(r(-1,z),b.body().evaluate(at(z)));
        assertTrue(b.soul().isZero());
        SuperAtlas p=SuperAtlas.projectiveLine12(false);
        assertTrue(p.inverseTransitions()); assertTrue(p.cocycleFailures().isEmpty()); assertTrue(p.berezinianCocycleFailures().isEmpty());
        GrassmannFunction bp=p.berezinian(p.transitions().get(0));
        // hand computation: A - B D^{-1} C = -1/z^2 exactly (the theta1 theta2/z^3 terms cancel), det D = 1/z^2, so Ber = -1
        assertEquals(q(-1),bp.body().evaluate(at(3))); assertTrue(bp.soul().isZero());
        // Ber(J^{-1} o phi) Ber(J) = 1
        SuperAtlas.Transition t=p.transitions().get(0),u=p.transitions().get(1);
        GrassmannFunction one=p.berezinian(u).compose(t.even(),t.odd()).multiply(bp);
        assertEquals(q(1),one.body().evaluate(at(5))); assertTrue(one.soul().isZero());
    }
    @Test public void berezinianObeysTheChainRuleForNonlinearSuperMaps(){
        RationalFunction z=RationalFunction.variable(1,0),one=RationalFunction.constant(1,q(1));
        GrassmannFunction Z=GrassmannFunction.even(1,2,0),t1=GrassmannFunction.odd(1,2,0),t2=GrassmannFunction.odd(1,2,1),t12=t1.multiply(t2);
        // oracle: z -> z(1 + theta1 theta2), theta fixed has B = 0, so Ber = d_z w = 1 + theta1 theta2
        List<GrassmannFunction> phiE=Collections.singletonList(Z.add(Z.multiply(t12))),phiO=Arrays.asList(t1,t2);
        assertEquals(GrassmannFunction.of(2,one).add(t12),SuperAtlas.berezinian(phiE,phiO));
        // a second map mixing odd coordinates with the even one: z -> z + theta1 theta2, theta1 -> theta1 + z theta2, theta2 -> 2 theta2
        List<GrassmannFunction> psiE=Collections.singletonList(Z.add(t12)),psiO=Arrays.asList(t1.add(t2.scale(z)),t2.scale(q(2)));
        List<GrassmannFunction> compE=new ArrayList<>(),compO=new ArrayList<>(); for(GrassmannFunction g:psiE) compE.add(g.compose(phiE,phiO)); for(GrassmannFunction g:psiO) compO.add(g.compose(phiE,phiO));
        GrassmannFunction lhs=SuperAtlas.berezinian(compE,compO),rhs=SuperAtlas.berezinian(psiE,psiO).compose(phiE,phiO).multiply(SuperAtlas.berezinian(phiE,phiO));
        assertEquals(rhs,lhs); assertFalse(lhs.soul().isZero());
    }
    @Test public void brokenTransitionsAndNonGluingSectionsAreRejected(){
        SuperAtlas b=SuperAtlas.projectiveLine12(true); assertFalse(b.inverseTransitions());
        SuperAtlas a=SuperAtlas.projectiveLine11(); RationalFunction z=RationalFunction.variable(1,0);
        assertTrue(a.gluingFailures(Arrays.asList(GrassmannFunction.of(1,z),GrassmannFunction.of(1,z.inverse()))).isEmpty());
        assertEquals(2,a.gluingFailures(Arrays.asList(GrassmannFunction.of(1,z),GrassmannFunction.of(1,z))).size());
        // the odd coordinate glues as theta = z eta, i.e. eta/w on the second chart
        assertTrue(a.gluingFailures(Arrays.asList(GrassmannFunction.odd(1,1,0),GrassmannFunction.odd(1,1,0).scale(z.inverse()))).isEmpty());
    }
    @Test public void abelianBicomplexAndEulerLagrangeOperator(){
        JetBicomplex j=abelian(2); int[] z={0,0},e0={1,0},e1={0,1};
        assertEquals(38,j.variableCount()); assertTrue(j.differentialChecks().isEmpty()); assertTrue(j.russianFormula());
        JetBicomplex.Poly F=j.subtract(j.A(0,1,e0),j.A(0,0,e1)); JetBicomplex.Poly L=j.scale(j.multiply(F,F),r(1,2));
        // oracle: E_{A_0} = D_1 F_{01}, E_{A_1} = -D_0 F_{01}
        assertEquals(j.totalDerivative(F,1),j.euler(L,0,0));
        assertEquals(j.scale(j.totalDerivative(F,0),q(-1)),j.euler(L,0,1));
        JetBicomplex.Poly K=j.multiply(j.A(0,0,z),j.A(0,1,z));
        for(int mu=0;mu<2;mu++) { assertTrue(j.euler(j.totalDerivative(K,0),0,mu).isZero()); assertTrue(j.euler(j.totalDerivative(K,1),0,mu).isZero()); }
        try { j.totalDerivative(j.A(0,0,new int[]{2,0}),0); fail("jet truncation ignored"); } catch(RuntimeException expected) {}
    }
    @Test public void nonAbelianBRSTRussianFormulaAndNegativeControl(){
        Object[] g=JetBicomplex.sl2();
        JetBicomplex ok=new JetBicomplex(2,2,(Rational[][][])g[0],(Rational[][][])g[1],false,1);
        assertTrue(ok.differentialChecks().isEmpty()); assertTrue(ok.russianFormula());
        JetBicomplex bad=new JetBicomplex(2,2,(Rational[][][])g[0],(Rational[][][])g[1],false,-1);
        assertFalse(bad.differentialChecks().isEmpty()); assertFalse(bad.russianFormula());
        assertTrue(algebraGhostsAgree(ok));
    }
    static boolean algebraGhostsAgree(JetBicomplex j){ SemiFreeDGA ce=j.lieStructure().chevalleyEilenberg(); int d=j.gaugeDimension();
        for(int a=0;a<d;a++) for(int b=0;b<d;b++) for(int c=b+1;c<d;c++) { List<Integer> e=new ArrayList<>(Collections.nCopies(d,0)); e.set(b,1); e.set(c,1);
            if(!j.ghostCoefficient(j.ghostDifferential(a),b,c).equals(ce.presentation().differential().get(a).coefficient(e))) return false; } return true; }
    @Test public void chernSimonsDescentInThreeDimensions(){
        Object[] g=JetBicomplex.sl2(); JetBicomplex s=new JetBicomplex(3,2,(Rational[][][])g[0],(Rational[][][])g[1],false,1);
        Object[] d=s.chernSimonsDescent(); assertTrue(((List<?>)d[1]).isEmpty());
        JetBicomplex.Poly[] om=(JetBicomplex.Poly[])d[0]; assertEquals(24,om[0].size()); assertEquals(18,om[1].size()); assertEquals(9,om[2].size()); assertEquals(1,om[3].size());
        // omega^3 = tr(C^3)/3 ... nonzero only for nonabelian algebras
        assertTrue(((List<?>)abelian(3).chernSimonsDescent()[1]).isEmpty());
        assertTrue(((JetBicomplex.Poly[])abelian(3).chernSimonsDescent()[0])[3].isZero());
        JetBicomplex bad=new JetBicomplex(3,2,(Rational[][][])g[0],(Rational[][][])g[1],false,-1);
        assertFalse(((List<?>)bad.chernSimonsDescent()[1]).isEmpty());
    }
}
