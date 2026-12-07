package mathematics.numbers;

import algebra.concrete.ConcreteMathematics;
import algebraflow.imp.AlgebraFlow;
import algebraflow.imp.ListAlgebraInput;
import mathematics.core.MathFailure;
import mathematics.linear.RationalMatrix;
import mathematics.topology.CFSCausalActionVariation;
import org.junit.Test;
import java.util.*;
import static org.junit.Assert.*;

/** Native exact boundary tests; no replacement arithmetic or approximate derivatives. */
public class CFSBoundaryExactTest {
    private static RationalMatrix m(long a,long b,long d) {
        return new RationalMatrix(new Rational[][]{{Rational.of(a),Rational.of(b)},{Rational.of(b),Rational.of(d)}});
    }
    private static List<RationalMatrix> projectors() {
        return Arrays.asList(m(1,0,0),m(0,0,1),m(9,12,16).scale(Rational.of(1,25)),m(16,-12,9).scale(Rational.of(1,25)));
    }
    private static List<RationalMatrix> zeros(int n) { return Collections.nCopies(n,m(0,0,0)); }
    private static List<Rational> ws(Rational... a) { return Arrays.asList(a); }
    private static FiniteCausalFermionSystem base() {
        return FiniteCausalFermionSystem.of(projectors(),ws(Rational.of(1,2),Rational.of(1,2),Rational.ZERO,Rational.ZERO));
    }
    private static List<Rational> insertion() { return ws(Rational.of(-1,2),Rational.of(-1,2),Rational.of(1,2),Rational.of(1,2)); }
    private static FiniteCausalFermionSystem shift(FiniteCausalFermionSystem s,List<RationalMatrix> us,List<Rational> dw,Rational t) {
        List<RationalMatrix> xs=new ArrayList<>(); List<Rational> weights=new ArrayList<>();
        for(int i=0;i<s.size();i++) { xs.add(s.operator(i).add(us.get(i).scale(t))); weights.add(s.weight(i).add(dw.get(i).multiply(t))); }
        return FiniteCausalFermionSystem.of(xs,weights);
    }
    private static Rational evaluate(RationalMatrix p,int row,Rational t) {
        Rational r=Rational.ZERO; for(int k=p.columns()-1;k>=0;k--) r=r.multiply(t).add(p.get(row,k)); return r;
    }
    private static void nativePolynomialCheck(FiniteCausalFermionSystem s,List<RationalMatrix> us,List<Rational> dw) {
        CFSCausalActionVariation j=CFSCausalActionVariation.rightHanded(s,us,dw);
        Rational r=j.rightAdmissibleRadius(); assertTrue(r.signum()>0);
        RationalMatrix p=j.rightFunctionalPolynomials(); assertEquals(4,p.rows()); assertEquals(7,p.columns());
        for(int k=0;k<=6;k++) {
            Rational t=r.multiply(Rational.of(k,6)); FiniteCausalFermionSystem shifted=shift(s,us,dw,t);
            assertEquals(shifted.action(),evaluate(p,0,t)); assertEquals(shifted.boundednessFunctional(),evaluate(p,1,t));
            Rational volume=Rational.ZERO; for(Rational w:shifted.weights()) volume=volume.add(w);
            assertEquals(volume,evaluate(p,2,t)); assertEquals(shifted.traceConstraintValue(),evaluate(p,3,t));
        }
        assertEquals(p.get(0,1),j.firstDerivative()); assertEquals(p.get(0,2).multiply(Rational.of(2)),j.secondDerivative());
        assertEquals(p.get(1,1),j.boundednessFirstDerivative()); assertEquals(p.get(1,2).multiply(Rational.of(2)),j.boundednessSecondDerivative());
    }
    @Test public void insertionAtZeroWeightsIsExactFeasibleDescentWithBothCrossAndSelfTerms() {
        FiniteCausalFermionSystem s=base(); CFSCausalActionVariation j=CFSCausalActionVariation.rightHanded(s,zeros(4),insertion());
        assertEquals(Rational.of(1,4),s.action()); assertEquals(Rational.of(1,2),s.boundednessFunctional());
        assertEquals(Rational.of(-144,625),j.firstDerivative()); assertEquals(Rational.of(288,625),j.secondDerivative());
        assertEquals(Rational.of(-288,625),j.boundednessFirstDerivative()); assertEquals(Rational.of(576,625),j.boundednessSecondDerivative());
        assertTrue(j.rightConstraintFeasible(Rational.of(1,2))); assertFalse(j.rightConstraintFeasible(Rational.ZERO));
        nativePolynomialCheck(s,zeros(4),insertion());
        FiniteCausalFermionSystem midpoint=shift(s,zeros(4),insertion(),Rational.of(1,2));
        assertEquals(Rational.of(481,2500),midpoint.action()); assertEquals(Rational.of(481,1250),midpoint.boundednessFunctional());
        FiniteCausalFermionSystem removed=shift(s,zeros(4),insertion(),Rational.ONE);
        assertEquals(Rational.ZERO,removed.weight(0)); assertEquals(Rational.ZERO,removed.weight(1));
        assertEquals(s.action(),removed.action()); assertEquals(s.traceConstraintValue(),removed.traceConstraintValue());
    }
    @Test public void discriminantBoundaryHasRightJetsButNotAnOrdinaryHessian() {
        FiniteCausalFermionSystem s=FiniteCausalFermionSystem.of(Arrays.asList(m(1,0,-1),m(2,1,0)),ws(Rational.of(1,2),Rational.of(1,2)));
        List<Rational> dw=ws(Rational.ZERO,Rational.ZERO);
        List<RationalMatrix> plus=Arrays.asList(m(0,0,0),m(1,0,0)),minus=Arrays.asList(m(0,0,0),m(-1,0,0));
        CFSCausalActionVariation p=CFSCausalActionVariation.rightHanded(s,plus,dw),q=CFSCausalActionVariation.rightHanded(s,minus,dw);
        assertEquals(Rational.ONE,p.firstDerivative().add(q.firstDerivative()));
        assertThrows(MathFailure.class,()->new CFSCausalActionVariation(s,plus,dw).firstDerivative());
        nativePolynomialCheck(s,plus,dw); nativePolynomialCheck(s,minus,dw);
    }
    @Test public void rankZeroAndSecondOrderSpectralOpeningAreIncluded() {
        FiniteCausalFermionSystem s=FiniteCausalFermionSystem.of(Arrays.asList(m(0,0,0),m(2,0,-1)),ws(Rational.ZERO,Rational.ONE));
        nativePolynomialCheck(s,Arrays.asList(m(1,0,-1),m(0,0,0)),ws(Rational.ONE,Rational.ZERO));
        FiniteCausalFermionSystem fixedWeights=FiniteCausalFermionSystem.of(s.operators(),ws(Rational.of(1,2),Rational.of(1,2)));
        CFSCausalActionVariation j=CFSCausalActionVariation.rightHanded(fixedWeights,Arrays.asList(m(1,0,-1),m(0,0,0)),ws(Rational.ZERO,Rational.ZERO));
        assertEquals(Rational.ZERO,j.firstDerivative()); assertTrue(j.secondDerivative().signum()>0);
        nativePolynomialCheck(fixedWeights,Arrays.asList(m(1,0,-1),m(0,0,0)),ws(Rational.ZERO,Rational.ZERO));
    }
    @Test public void invalidAffineGermsFailAndLegacyTwoSidedContractIsUnchanged() {
        FiniteCausalFermionSystem s=base();
        assertThrows(MathFailure.class,()->new CFSCausalActionVariation(s,zeros(4),insertion()));
        assertThrows(MathFailure.class,()->CFSCausalActionVariation.rightHanded(s,zeros(4),ws(Rational.ZERO,Rational.ZERO,Rational.of(-1),Rational.ONE)));
        FiniteCausalFermionSystem one=FiniteCausalFermionSystem.of(Collections.singletonList(m(1,0,0)),Collections.singletonList(Rational.ONE));
        assertThrows(MathFailure.class,()->CFSCausalActionVariation.rightHanded(one,Collections.singletonList(m(0,0,1)),Collections.singletonList(Rational.ZERO)));
        nativePolynomialCheck(one,Collections.singletonList(m(0,1,0)),Collections.singletonList(Rational.ZERO)); // det=-t^2
        FiniteCausalFermionSystem zero=FiniteCausalFermionSystem.of(Collections.singletonList(m(0,0,0)),Collections.singletonList(Rational.ONE));
        assertThrows(MathFailure.class,()->CFSCausalActionVariation.rightHanded(zero,Collections.singletonList(m(1,0,1)),Collections.singletonList(Rational.ZERO)));
        assertThrows(MathFailure.class,()->CFSCausalActionVariation.rightHanded(s,zeros(1),insertion()));
        FiniteCausalFermionSystem smooth=FiniteCausalFermionSystem.of(Collections.singletonList(m(2,0,-1)),Collections.singletonList(Rational.ONE));
        CFSCausalActionVariation old=new CFSCausalActionVariation(smooth,zeros(1));
        assertThrows(MathFailure.class,old::rightFunctionalPolynomials); assertThrows(MathFailure.class,old::rightAdmissibleRadius);
        assertThrows(MathFailure.class,()->old.rightConstraintFeasible(Rational.of(100)));
    }
    @Test public void firstOrderConstraintTestsCannotReplaceFullGermFeasibility() {
        FiniteCausalFermionSystem s=FiniteCausalFermionSystem.of(Collections.singletonList(m(1,0,-1)),Collections.singletonList(Rational.ONE));
        CFSCausalActionVariation j=CFSCausalActionVariation.rightHanded(s,Collections.singletonList(m(0,1,0)),Collections.singletonList(Rational.ZERO));
        assertEquals(Rational.ZERO,j.boundednessFirstDerivative()); assertEquals(Rational.of(16),j.boundednessSecondDerivative());
        assertFalse(j.rightConstraintFeasible(Rational.of(4))); assertTrue(j.rightConstraintFeasible(Rational.of(5)));
        nativePolynomialCheck(s,Collections.singletonList(m(0,1,0)),Collections.singletonList(Rational.ZERO));
        FiniteCausalFermionSystem pair=FiniteCausalFermionSystem.of(Arrays.asList(m(1,0,0),m(0,0,1)),ws(Rational.of(1,2),Rational.of(1,2)));
        CFSCausalActionVariation mixed=CFSCausalActionVariation.rightHanded(pair,Arrays.asList(m(1,0,0),m(-1,0,0)),ws(Rational.ONE,Rational.of(-1)));
        assertEquals(Rational.ZERO,mixed.traceFirstDerivative()); assertEquals(Rational.of(4),mixed.traceSecondDerivative());
        assertFalse(mixed.rightConstraintFeasible(Rational.of(100)));
    }
    @Test public void rightJetsAgreeWithLegacyJetsOnTheirCommonSmoothDomain() {
        FiniteCausalFermionSystem s=FiniteCausalFermionSystem.of(Arrays.asList(m(2,0,-1),m(3,1,-1)),ws(Rational.of(1,3),Rational.of(2,3)));
        List<RationalMatrix> us=Arrays.asList(m(1,1,0),m(0,1,-1)); List<Rational> dw=ws(Rational.ONE,Rational.of(-1));
        CFSCausalActionVariation old=new CFSCausalActionVariation(s,us,dw),right=CFSCausalActionVariation.rightHanded(s,us,dw);
        assertEquals(old.firstDerivative(),right.firstDerivative()); assertEquals(old.secondDerivative(),right.secondDerivative());
        assertEquals(old.boundednessFirstDerivative(),right.boundednessFirstDerivative()); assertEquals(old.boundednessSecondDerivative(),right.boundednessSecondDerivative());
        assertEquals(old.traceFirstDerivative(),right.traceFirstDerivative()); assertEquals(old.traceSecondDerivative(),right.traceSecondDerivative());
        nativePolynomialCheck(s,us,dw);
    }
    @Test public void commutingMomentBoundsAndNoncommutingCompetitorHaveIndependentNativeChecks() {
        List<RationalMatrix> diagonal=new ArrayList<>(); for(int a=-2;a<=2;a++) for(int d=-2;d<=2;d++) if(a*d<=0) diagonal.add(m(a,0,d));
        for(RationalMatrix x:diagonal) for(RationalMatrix y:diagonal) {
            FiniteCausalFermionSystem s=FiniteCausalFermionSystem.of(Arrays.asList(x,y),ws(Rational.of(1,3),Rational.of(2,3)));
            Rational t=s.traceConstraintValue();
            assertTrue(s.action().compareTo(t.pow(4).divide(Rational.of(4)))>=0);
            assertTrue(s.boundednessFunctional().compareTo(t.pow(4).divide(Rational.of(2)))>=0);
        }
        assertFalse(projectors().get(0).multiply(projectors().get(2)).equals(projectors().get(2).multiply(projectors().get(0))));
        for(Rational scale:ws(Rational.of(-2),Rational.of(3,2))) {
            List<RationalMatrix> xs=new ArrayList<>(); for(RationalMatrix p:projectors()) xs.add(p.scale(scale));
            FiniteCausalFermionSystem s=FiniteCausalFermionSystem.of(xs,Collections.nCopies(4,Rational.of(3,4)));
            Rational factor=s.traceConstraintValue().pow(4).divide(Rational.of(9));
            assertEquals(factor.multiply(Rational.of(481,2500)),s.action());
            assertEquals(factor.multiply(Rational.of(481,1250)),s.boundednessFunctional());
        }
    }
    private static AlgebraFlow<CFSCausalActionVariation> flow(ConcreteMathematics math,CFSCausalActionVariation j) {
        return new AlgebraFlow<>(new ListAlgebraInput<>(math.ccdrFinitePaths.cfsOperatorVariations,Collections.singletonList(j)),math,"CFSOperatorVariation");
    }
    @Test public void allNewQueriesAndExistingJetsExecuteThroughOriginalMathToolAndTypedFlow() {
        ConcreteMathematics math=new ConcreteMathematics(); CFSCausalActionVariation j=CFSCausalActionVariation.rightHanded(base(),zeros(4),insertion());
        assertEquals(j.rightFunctionalPolynomials(),flow(math,j).<RationalMatrix>performAlgebraTransfer("CCDRFinitePath.cfs-right-functional-polynomials").<RationalMatrix>collectAlgebraItems().get(0).getResult());
        assertEquals(j.rightAdmissibleRadius(),flow(math,j).<Rational>performAlgebraTransfer("CCDRFinitePath.cfs-right-admissible-radius").<Rational>collectAlgebraItems().get(0).getResult());
        assertEquals(Boolean.TRUE,flow(math,j).<Boolean,Rational>performAlgebraUnsafe("CCDRFinitePath.cfs-right-constraint-feasible",Rational.of(1,2)).<Boolean>collectAlgebraItems().get(0).getResult());
        assertEquals(j.rightFunctionalPolynomials(),math.ccdrFinitePaths.cfsOperatorVariations.buildAlgebraItem(j).<RationalMatrix>performAlgebraTransfer("CCDRFinitePath.cfs-right-functional-polynomials").perform().getResult());
        String[] names={"cfs-operator-first-variation","cfs-operator-second-variation","cfs-boundedness-first-variation","cfs-boundedness-second-variation","cfs-volume-first-variation","cfs-trace-first-variation","cfs-trace-second-variation"};
        Rational[] expected={j.firstDerivative(),j.secondDerivative(),j.boundednessFirstDerivative(),j.boundednessSecondDerivative(),j.volumeFirstDerivative(),j.traceFirstDerivative(),j.traceSecondDerivative()};
        for(int k=0;k<names.length;k++) assertEquals(expected[k],flow(math,j).<Rational>performAlgebraTransfer("CCDRFinitePath."+names[k]).<Rational>collectAlgebraItems().get(0).getResult());
    }
}
