package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import mathematics.calculus.MultivariatePolynomial;
import mathematics.linear.RationalVector;
import mathematics.numbers.Rational;
import mathematics.topology.ConstrainedEvolutionSystem;
import mathematics.topology.ConstrainedEvolutionTheory.HitTangent;
import mathematics.topology.ConstrainedEvolutionTheory.HitTangentRequest;
import org.junit.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class Session132HitTangentTest {
    private final ConcreteMathematics math=new ConcreteMathematics();
    private final String key=Session107TypedGraph.NODES.get("orbit-first-hit-tangent-s132").algebra;

    private ConstrainedEvolutionSystem system(String constructor,long... data){
        var v=new RationalVector(Arrays.stream(data).mapToObj(Rational::of).toArray(Rational[]::new));
        return Session105TypedGraph.transfer(math,math.finiteVectors.algebra(),v,constructor,ConstrainedEvolutionSystem.class);
    }

    private HitTangent tangent(ConstrainedEvolutionSystem s,boolean forward,Rational candidate){
        return Session105TypedGraph.transfer(math,math.constrainedEvolutionEvents.hitTangentInputs,
            new HitTangentRequest(s,forward,candidate,new Rational[]{Rational.ONE}),key,HitTangent.class);
    }

    @Test public void exactDirectionalHitTangentUsesActualParentAndDoesNotSupplyNativeOrbit(){
        var s=system("ConstrainedEvolutionSystem.kasner-scalar-system",1,5,0,1,0,0,0,1,1,1,1,14,0);
        var out=tangent(s,true,Rational.of(2));
        assertSame(s,out.parents.system);
        assertEquals(HitTangent.Status.DERIVED_ON_SUPPLIED_POLYNOMIAL_TANGENT,out.status);
        assertEquals(Rational.of(2),out.root);
        assertEquals(Rational.of(6),out.polynomialSlope);
        assertEquals(Rational.of(-1,6),out.parameterDerivative);
        var wrong=tangent(s,true,Rational.of(3));
        assertEquals(HitTangent.Status.WRONG_ROOT,wrong.status);
        assertNull(wrong.parameterDerivative);
        assertEquals(HitTangent.Status.NO_HIT_IN_DIRECTION,tangent(s,false,null).status);
        var base=system("ConstrainedEvolutionSystem.kasner-scalar-system",1,5,0,1,0,0,0,1,1,1,1,8,0);
        assertEquals(HitTangent.Status.INITIAL_ALREADY_ON_TRIGGER,tangent(base,true,null).status);
        var i3=system("CCDRFinitePath.fold-event-system",2,5,1,1,1,1,14);
        assertEquals(HitTangent.Status.ORBIT_ABSENT,tangent(i3,true,null).status);
    }

    @Test public void poleAndRepeatedRootsDoNotReceiveTangents(){
        var s=system("ConstrainedEvolutionSystem.kasner-scalar-system",1,5,0,1,0,0,0,1,1,1,1,14,0);
        var x=MultivariatePolynomial.variable(s.nvars(),s.extents[0]);
        var one=MultivariatePolynomial.constant(s.nvars(),Rational.ONE);
        var hit=x.subtract(one.scale(Rational.of(2)));
        var interior=x.subtract(one.scale(Rational.of(3,2)));
        for(var d:new MultivariatePolynomial[]{x.subtract(one),interior,hit.scale(Rational.of(2))}){
            var blocked=tangent(triggerFixture(s,d,hit),true,Rational.of(2));
            assertEquals(HitTangent.Status.SATURATION_DENOMINATOR_ZERO_ON_SEGMENT,blocked.status);
            assertNull(blocked.parameterDerivative);
        }
        assertEquals(HitTangent.Status.NONTRANSVERSE,tangent(triggerFixture(s,one,hit.multiply(hit)),true,Rational.of(2)).status);
        var earlier=x.subtract(one.scale(Rational.of(3,2)));
        assertEquals(HitTangent.Status.WRONG_ROOT,tangent(triggerFixture(s,one,hit.multiply(earlier)),true,Rational.of(2)).status);
        var backward=x.subtract(one.scale(Rational.of(1,2))).multiply(x.subtract(one.scale(Rational.of(3,4))));
        assertEquals(Rational.of(-4),tangent(triggerFixture(s,one,backward),false,Rational.of(3,4)).parameterDerivative);
    }

    private static ConstrainedEvolutionSystem triggerFixture(ConstrainedEvolutionSystem s,MultivariatePolynomial d,MultivariatePolynomial p){
        var b=ConstrainedEvolutionSystem.builder("synthetic trigger-domain test",s.d,s.m,s.variables)
            .spatial(s.extents,s.rates,s.scalarRates,s.spatial).base(s.basePoint)
            .field(s.field,s.fieldDenominator,s.timeForm,s.fieldPart).chi(d.subtract(p),d,s.chiPart)
            .metric(s.kineticMetric,s.metricPart,s.metricDerivation).directional(null,s.directionalPart)
            .qSource(null,s.qSourcePart).relaxation(s.relaxationPart);
        for(int i=0;i<s.constraints.size();i++)b.constraint(s.constraintNames.get(i),s.constraints.get(i),s.constraintParts.get(i));
        var fixture=b.build();
        assertNull(fixture.invalidReason());
        return fixture;
    }
}
