package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebra.imp.Algebra;
import java.math.BigInteger;
import mathematics.topology.FiniteAlgebraFieldAction;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.v;
import static org.junit.Assert.*;

public class Session131A1ScalarCliffordBridgeTest {
    @Test public void actualS105ScalarRealityAndAllGaugeTensorEquationsMatchOnSameA1Parent(){check(0);}
    @Test public void distinctA1AddressPassesSameCliffordChain(){check(1);}
    private static void check(int address){
        var m=new ConcreteMathematics();var o=m.localCarrierDescent;
        var a=Session89Local.nativeEdgeAddresses()[address];
        var old=Session105TypedGraph.conditional(m,new FiniteAlgebraFieldAction.FoldPairInput(v(1,0,0,0),v(0,1,0,0),1),v(a[0],a[1],a[2],0));
        var e=run(m,o.a1Actions(),old.comparison.parents.edge,"a1-exchange-squares-s131",Session131A1ExchangeSquares.Result.class);
        var c=run(m,o.session113.a1ExchangeSquares,e,"a1-clifford-tensor-exchange-s131",Session131A1CliffordTensorExchange.Result.class);
        var r=run(m,o.session113.a1ScalarCliffordInputs,new Session131A1ScalarCliffordBridge.Request(c,old.krasnov,old.scalars),
                "a1-scalar-clifford-bridge-s131",Session131A1ScalarCliffordBridge.Result.class);
        assertSame(old.scalars,r.parents.scalar);
        assertEquals(120,r.actualInfinitesimalChecks);
        assertEquals(4,r.weakFixes);
        assertEquals(4,r.colourFixes);
        assertEquals(10,r.pulledTensors().size());
        var audit=run(m,o.session113.a1ScalarCliffordBridges,r,"a1-clifford-channel-audit-s131",Session131A1CliffordChannelAudit.Result.class);
        assertSame(r,audit.parent);
        assertEquals(84,audit.channels.size());
        assertEquals(9,audit.allowedNonzero);
        assertEquals(9,audit.cliffordNonzero);
        assertEquals(0,audit.allowedMissingFromClifford);
        assertEquals(9,audit.gaugeTensorDimension);
        var rel=run(m,o.session113.a1CliffordChannelAudits,audit,"a1-clifford-channel-relations-s131",Session131A1CliffordChannelRelations.Result.class);
        assertSame(audit,rel.parent);
        assertEquals(9,rel.gaugeVariables);
        assertEquals(8,rel.extraRank);
        assertEquals(1,rel.fullSpinDimension);
        assertEquals(450,rel.fullTensorChecks);
        assertFalse(rel.rankWitnesses.isEmpty());
        var weak=run(m,o.session113.a1CliffordChannelRelations,rel,"a1-weak-clifford-restriction-s131",Session131A1WeakCliffordRestriction.Result.class);
        assertSame(rel,weak.parent);
        assertEquals(4,weak.weakGaugeDimension);
        assertEquals(5,weak.colourGaugeDimension);
        assertEquals(0,weak.weakOnlyFullSpinDimension);
        assertTrue(weak.explicitMixedDefects>0&&weak.twoExchangesAgreeOnWeakTensors);
        var stabilizer=run(m,o.session113.a1WeakCliffordRestrictions,weak,"a1-weak-spin-stabilizer-s131",Session131A1WeakSpinStabilizer.Result.class);
        assertEquals(45,stabilizer.bivectorDimension);
        assertEquals(24,stabilizer.commutatorRank);
        assertEquals(21,stabilizer.covariantDimension);
        var components=run(m,o.session113.a1WeakSpinStabilizers,stabilizer,"a1-weak-spin-components-s131",Session131A1WeakSpinComponents.Result.class);
        assertSame(stabilizer,components.parent);
        assertEquals(2,components.componentCount);
        assertEquals(new Session131A1WeakSpinComponents.Witness(1,1,-1),components.orderFour);
        assertEquals(new Session131A1WeakSpinComponents.Witness(1,3,1),components.orderTwo);
        var axes=Session131A1WeakSpinComponents.compactAxes(stabilizer.projector(),4);
        var profile=Qi.scale(Qi.add(axes.get(0),Qi.scale(axes.get(1),Qi.of(2,0))),Qi.I);
        assertThrows(RuntimeException.class,()->new Session131A1WeakVectorStabilizer.Request(components,Qi.zeros(10)));
        assertThrows(RuntimeException.class,()->new Session131A1WeakVectorStabilizer.Request(components,axes.get(0)));
        var cut=run(m,o.session113.a1WeakVectorStabilizerInputs,new Session131A1WeakVectorStabilizer.Request(components,profile),
                "a1-weak-vector-stabilizer-s131",Session131A1WeakVectorStabilizer.Result.class);
        assertSame(components,cut.parents.parent);
        assertEquals(27,cut.jointConstraintRank);
        assertEquals(18,cut.fixedVectorCovarianceDimension);
        assertEquals(components.orderTwo,cut.disconnectedFixedVectorLift);
        var roots=Session105TypedGraph.transfer(m,m.naturals.algebra(),BigInteger.TWO,"ExceptionalLieRepresentation(Q).exceptional-type",ExceptionalLieData.class);
        var generated=Session106TypedGraph.generated(m,new Session106Generated.Request(Session106TypedGraph.parabolic(m,roots),old.comparison));
        var couplings=Session106TypedGraph.couplings(m,new Session106Couplings.Request(old.scalars,generated.common));
        var family=run(m,o.session113.a1GeneratedCliffordInputs,new Session131A1GeneratedCliffordFamily.Request(weak,generated,couplings),
                "a1-generated-clifford-family-s131",Session131A1GeneratedCliffordFamily.Result.class);
        assertSame(couplings,family.parents.couplings);
        assertEquals(3,family.familyDimension);
        assertEquals(78,family.splitGaugeDimension);
        assertEquals(36,family.weakGaugeDimension);
        assertEquals(6,family.fullCliffordFamilyDimension);
        assertEquals(9,family.actualEvaluationChecks);
        var k=Session94Field.fromRadicands(family.radicands);var y=k.idM(3);
        y[0][2]=k.of(Qi.I);y[2][0]=k.of(Qi.I);
        var full=family.embedSymmetric(y);
        var ix=Session131A1CliffordCoefficientAdmission.indices(family,true);
        var weakData=ix.stream().map(full::get).toList();
        var accepted=run(m,o.session113.a1CliffordCoefficientInputs,new Session131A1CliffordCoefficientAdmission.Request(family,true,weakData),
                "a1-clifford-coefficient-compare-s131",Session131A1CliffordCoefficientAdmission.Result.class);
        assertTrue(accepted.uniqueFullCliffordExtension);
        for(int i=0;i<full.size();i++)assertTrue(k.eqM(full.get(i),accepted.extension().get(i)));
        var perturbed=new java.util.ArrayList<>(weakData);
        perturbed.set(1,k.addM(perturbed.get(1),k.idM(3)));
        var rejected=run(m,o.session113.a1CliffordCoefficientInputs,new Session131A1CliffordCoefficientAdmission.Request(family,true,perturbed),
                "a1-clifford-coefficient-compare-s131",Session131A1CliffordCoefficientAdmission.Result.class);
        assertFalse(rejected.uniqueFullCliffordExtension);
        assertEquals(java.util.List.of(ix.get(1)),rejected.coefficientMismatch);
        var h=k.lift(new mathematics.numbers.RationalComplex[][]{{Qi.ONE},{Qi.I}});
        var y1=k.lift(new mathematics.numbers.RationalComplex[][]{{Qi.ONE,Qi.I,Qi.ZERO},{Qi.I,Qi.ONE.negate(),Qi.ZERO},{Qi.ZERO,Qi.ZERO,Qi.ZERO}});
        var mass=run(m,o.session113.a1CliffordMassInputs,new Session131A1CliffordMassRanks.Request(family,h,y1),
                "a1-clifford-mass-ranks-s131",Session131A1CliffordMassRanks.Result.class);
        assertSame(family,mass.parents.parent);
        assertEquals(1,mass.commonRank);
        assertEquals(java.util.List.of(1,1,3,3),mass.ranks.stream().map(Session131A1CliffordMassRanks.BlockRank::ambientRank).sorted().toList());
        assertTrue(mass.ranks.stream().allMatch(bk->bk.familyRank()==1));
    }
    private static <T,Q> T run(ConcreteMathematics m,Algebra<Q> a,Q q,String op,Class<T> t){
        return Session105TypedGraph.transfer(m,a,q,Session107TypedGraph.NODES.get(op).algebra,t);
    }
}
