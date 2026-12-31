package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import java.util.EnumSet;
import java.util.List;
import mathematics.numbers.Rational;
import mathematics.topology.ObservableIdentifiabilityCertificate;
import mathematics.topology.SourceMechanismCertificate;
import mathematics.topology.SourceMechanismCertificate.RegularityComparison;
import org.junit.Test;
import static org.junit.Assert.*;

public class Session131FirstHitRegularityTest {
    @Test public void verifiesConflictIntervalWithoutPromotingPointwiseData() {
        var m = new ConcreteMathematics();
        var a = m.nativeLocalDynamics;
        var b = Session105TypedGraph.transfer(m,a.balanceInputs(),new ObservableIdentifiabilityCertificate.BalanceInput("declared local R",
                new Rational[][]{{Rational.ONE}},new Rational[]{Rational.of(1,4)},List.of("DECLARED control"),"declared coordinates","comparator only",
                ObservableIdentifiabilityCertificate.Domain.AFFINE),"NativeLocalDynamics.balance-system",ObservableIdentifiabilityCertificate.Balance.class);
        var p = Session105TypedGraph.transfer(m,a.observableInputs(),new ObservableIdentifiabilityCertificate.Request(b,new Rational[]{Rational.ONE},"declared observable"),
                "NativeLocalDynamics.observable-identifiability",ObservableIdentifiabilityCertificate.class);
        var set = EnumSet.allOf(SourceMechanismCertificate.HitHypothesis.class);
        var hit = Session105TypedGraph.transfer(m,a.hitInputs(),new SourceMechanismCertificate.HitRequest(Rational.of(1,2),Rational.of(1,4),set,p),
                SourceMechanismCertificate.FirstHit.OP,SourceMechanismCertificate.FirstHit.class);
        var op = Session107TypedGraph.NODES.get("conditional-first-hit-regularity-s131").algebra;
        var r = Session105TypedGraph.transfer(m,a.regularityInputs,new RegularityComparison.Request(hit,Rational.of(2)),op,RegularityComparison.class);
        assertSame(hit,r.parents.parent);
        assertEquals(RegularityComparison.Status.INCOMPATIBLE_DECLARED_ENVELOPES,r.status);
        assertEquals(Rational.of(2),r.lowerHitHorizon);
        assertEquals(Rational.of(3,2),r.conflictAfter);
        var zero = Session105TypedGraph.transfer(m,a.regularityInputs,new RegularityComparison.Request(hit,Rational.ZERO),op,RegularityComparison.class);
        assertEquals(Rational.ZERO,zero.conflictAfter);
        set.remove(SourceMechanismCertificate.HitHypothesis.DERIVATIVE_LOWER_BOUND_ALMOST_EVERYWHERE);
        var missing = Session105TypedGraph.transfer(m,a.hitInputs(),new SourceMechanismCertificate.HitRequest(Rational.of(1,2),Rational.of(1,4),set,p),
                SourceMechanismCertificate.FirstHit.OP,SourceMechanismCertificate.FirstHit.class);
        var uncertain = Session105TypedGraph.transfer(m,a.regularityInputs,new RegularityComparison.Request(missing,Rational.ONE),op,RegularityComparison.class);
        assertEquals(RegularityComparison.Status.LOWER_HIT_PREMISES_MISSING,uncertain.status);
        assertNull(uncertain.conflictAfter);
        assertFalse(hit.z("native_first_hit"));
    }
}
