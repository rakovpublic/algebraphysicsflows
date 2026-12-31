package mathematics.jordan;

import java.util.List;
import mathematics.numbers.RationalComplex;
import org.junit.Test;
import static mathematics.jordan.Session107ConstructionTest.rejects;
import static mathematics.jordan.Session113StructuralTest.*;
import static org.junit.Assert.*;

public class Session131OppositeLorentzTraceTest {
    @Test public void compatibleTraceCanBeZeroProperOrWholeForSuppliedEndpointMaps() throws Exception {
        parents();
        var s=m.localCarrierDescent;
        var jets=s.session115.session116.session117.session118.session119;
        var w=run(s.session113.weylInputs,new Session113Lorentz.Request((Session107Operator.Frozen)equipped.audit.target.parent.lift(),
            new Session113Lorentz.Background("supplied chart","g","o","t","spin")),"lorentz-weyl-dictionary-s113",Session113Lorentz.Weyl.class);
        var plus=run(jets.parityJetInputs,new Session119SourceFoldJets.Request(1,0),"source-orbifold-parity-jets-s119-c2",Session119SourceFoldJets.Result.class);
        var minus=run(jets.parityJetInputs,new Session119SourceFoldJets.Request(-1,0),"source-orbifold-parity-jets-s119-c2",Session119SourceFoldJets.Result.class);
        var key="endpoint-trace-compatibility-s132";
        var zero=run(jets.endpointTraceInputs,new Session131LorentzJetAction.EndpointTraceRequest(plus,minus,Qi.identity(4),false),
            key,Session131LorentzJetAction.EndpointTrace.class);
        assertSame(plus,zero.parents.from);
        assertSame(minus,zero.parents.to);
        assertEquals(Session131LorentzJetAction.EndpointTrace.Status.ZERO_SOURCE_TRACE,zero.status);
        assertTrue(zero.sourceBasis().isEmpty());
        var charge=run(jets.endpointTraceInputs,new Session131LorentzJetAction.EndpointTraceRequest(plus,minus,w.chargeConjugation(),true),
            key,Session131LorentzJetAction.EndpointTrace.class);
        assertEquals(Session131LorentzJetAction.EndpointTrace.Status.WHOLE_SOURCE_TRACE,charge.status);
        assertEquals(2,charge.complexDimension);
        assertEquals(1,charge.sourceSign);
        assertEquals(-1,charge.targetSign);
        var shear=Qi.add(Qi.identity(4),Qi.mul(minus.inclusion(0),Qi.mul(new RationalComplex[][]{{Qi.ONE,Qi.I},{Qi.ZERO,Qi.ZERO}},plus.retraction(0))));
        var proper=run(jets.endpointTraceInputs,new Session131LorentzJetAction.EndpointTraceRequest(plus,plus,shear,true),
            key,Session131LorentzJetAction.EndpointTrace.class);
        assertEquals(Session131LorentzJetAction.EndpointTrace.Status.PROPER_SOURCE_SUBSPACE,proper.status);
        assertEquals(1,proper.complexDimension);
        var x=proper.sourceBasis().get(0);var y=proper.targetBasis().get(0);
        var coord=Qi.apply(plus.retraction(0),x);
        assertEquals(Qi.I.multiply(coord[1]),coord[0]);
        assertTrue(Qi.equal(Qi.apply(shear,Qi.conj(x)),y));
        assertTrue(Qi.equal(Qi.apply(plus.projector(0),y),y));
    }
    @Test public void cancellingEndpointLeaksDoNotRemoveIntermediateTraceCondition() throws Exception {
        var math=new algebra.concrete.ConcreteMathematics();
        var jets=math.localCarrierDescent.session115.session116.session117.session118.session119;
        var plus=Session105TypedGraph.transfer(math,jets.parityJetInputs,new Session119SourceFoldJets.Request(1,0),
            "LocalCarrierAtlas.source-orbifold-parity-jets-s119-c2",Session119SourceFoldJets.Result.class);
        var minus=Session119SourceFoldJets.construct(new Session119SourceFoldJets.Request(-1,0));
        var nil=Qi.mul(minus.inclusion(0),Qi.mul(new RationalComplex[][]{{Qi.ONE,Qi.I},{Qi.ZERO,Qi.ZERO}},plus.retraction(0)));
        var shear=Qi.add(Qi.identity(4),nil);
        var backward=Qi.conj(Qi.sub(Qi.identity(4),nil));
        var key=Session107TypedGraph.NODES.get("endpoint-trace-compatibility-s132").algebra;
        var reverse=Session105TypedGraph.transfer(math,jets.endpointTraceInputs,
            new Session131LorentzJetAction.EndpointTraceRequest(plus,plus,backward,true),key,Session131LorentzJetAction.EndpointTrace.class);
        for(boolean semilinear:new boolean[]{false,true}){
            var first=Session105TypedGraph.transfer(math,jets.endpointTraceInputs,
                new Session131LorentzJetAction.EndpointTraceRequest(plus,plus,shear,semilinear),key,Session131LorentzJetAction.EndpointTrace.class);
            var path=Session105TypedGraph.transfer(math,jets.endpointPathInputs,new Session131LorentzJetAction.EndpointPathRequest(first,reverse),
                Session107TypedGraph.NODES.get("endpoint-trace-path-s132").algebra,Session131LorentzJetAction.EndpointPath.class);
            assertSame(first,path.parents.first());
            assertSame(reverse,path.parents.second());
            assertEquals(!semilinear,path.direct.parents.antiLinear);
            assertEquals(2,path.direct.complexDimension);
            assertEquals(1,path.pathComplexDimension);
            assertEquals(1,path.middleSumRank);
            assertEquals(1,path.directOnlyCodimension);
            var witness=path.directOnlyWitness();
            assertNotNull(witness);
            var atMiddle=Qi.apply(shear,semilinear?Qi.conj(witness):witness);
            assertFalse(Qi.equal(Qi.apply(plus.projector(0),atMiddle),atMiddle));
            var atEnd=Qi.apply(backward,Qi.conj(atMiddle));
            assertTrue(Qi.equal(Qi.apply(plus.projector(0),atEnd),atEnd));
            var k=Qi.apply(plus.retraction(0),path.pathSourceBasis().get(0));
            assertEquals((semilinear?Qi.I:Qi.I.negate()).multiply(k[1]),k[0]);
        }
        var twin=Session119SourceFoldJets.construct(new Session119SourceFoldJets.Request(1,0));
        var detached=Session131LorentzJetAction.compareEndpointTrace(new Session131LorentzJetAction.EndpointTraceRequest(twin,plus,shear,true));
        rejects(()->new Session131LorentzJetAction.EndpointPathRequest(reverse,detached),"identical actual intermediate");
    }
    @Test public void actualMiddleIntersectionDetectsDisjointAndEqualTraceDomains(){
        var plus=Session119SourceFoldJets.construct(new Session119SourceFoldJets.Request(1,0));
        var minus=Session119SourceFoldJets.construct(new Session119SourceFoldJets.Request(-1,0));
        var id=Qi.identity(4);
        var u=Qi.add(id,Qi.mul(minus.inclusion(0),Qi.mul(new RationalComplex[][]{{Qi.ONE,Qi.ZERO},{Qi.ZERO,Qi.ZERO}},plus.retraction(0))));
        var v=Qi.add(id,Qi.mul(minus.inclusion(0),Qi.mul(new RationalComplex[][]{{Qi.ZERO,Qi.ONE},{Qi.ZERO,Qi.ZERO}},plus.retraction(0))));
        var a=Session131LorentzJetAction.compareEndpointTrace(new Session131LorentzJetAction.EndpointTraceRequest(plus,plus,u,false));
        var b=Session131LorentzJetAction.compareEndpointTrace(new Session131LorentzJetAction.EndpointTraceRequest(plus,plus,v,false));
        var ident=Session131LorentzJetAction.compareEndpointTrace(new Session131LorentzJetAction.EndpointTraceRequest(plus,plus,id,false));
        var disjoint=Session131LorentzJetAction.compareEndpointPath(new Session131LorentzJetAction.EndpointPathRequest(a,b));
        assertEquals(2,disjoint.middleSumRank);
        assertEquals(0,disjoint.pathComplexDimension);
        assertEquals(1,disjoint.directOnlyCodimension);
        assertNotNull(disjoint.directOnlyWitness());
        var equal=Session131LorentzJetAction.compareEndpointPath(new Session131LorentzJetAction.EndpointPathRequest(a,ident));
        assertEquals(1,equal.pathComplexDimension);
        assertEquals(0,equal.directOnlyCodimension);
        assertNull(equal.directOnlyWitness());
    }
    @Test public void singularEndpointMapSeparatesAdmittedFromNonzeroTransportedDimensions(){
        var math=new algebra.concrete.ConcreteMathematics();
        var jets=math.localCarrierDescent.session115.session116.session117.session118.session119;
        var plus=Session119SourceFoldJets.construct(new Session119SourceFoldJets.Request(1,0));
        var minus=Session119SourceFoldJets.construct(new Session119SourceFoldJets.Request(-1,0));
        var select=new RationalComplex[][]{{Qi.ONE,Qi.ZERO},{Qi.ZERO,Qi.ZERO}};
        var keep=Qi.mul(plus.inclusion(0),Qi.mul(select,plus.retraction(0)));
        var leak=Qi.add(Qi.identity(4),Qi.mul(minus.inclusion(0),Qi.mul(select,plus.retraction(0))));
        var key=Session107TypedGraph.NODES.get("endpoint-trace-compatibility-s132").algebra;
        var a=Session105TypedGraph.transfer(math,jets.endpointTraceInputs,new Session131LorentzJetAction.EndpointTraceRequest(plus,plus,keep,true),
            key,Session131LorentzJetAction.EndpointTrace.class);
        var b=Session105TypedGraph.transfer(math,jets.endpointTraceInputs,new Session131LorentzJetAction.EndpointTraceRequest(plus,plus,leak,false),
            key,Session131LorentzJetAction.EndpointTrace.class);
        assertEquals(2,a.complexDimension);
        assertEquals(1,a.imageDimension);
        assertEquals(1,a.killedDimension);
        assertEquals(2,a.transportedSourceBasis().size());
        assertEquals(1,a.targetBasis().size());
        var path=Session105TypedGraph.transfer(math,jets.endpointPathInputs,new Session131LorentzJetAction.EndpointPathRequest(a,b),
            Session107TypedGraph.NODES.get("endpoint-trace-path-s132").algebra,Session131LorentzJetAction.EndpointPath.class);
        assertEquals(2,path.middleSumRank);
        assertEquals(1,path.pathComplexDimension);
        assertTrue(Qi.isZero(Qi.apply(keep,Qi.conj(path.pathSourceBasis().get(0)))));
        var zero=Session131LorentzJetAction.compareEndpointTrace(new Session131LorentzJetAction.EndpointTraceRequest(plus,plus,Qi.zero(4,4),false));
        var allKilled=Session131LorentzJetAction.compareEndpointPath(new Session131LorentzJetAction.EndpointPathRequest(zero,b));
        assertEquals(2,allKilled.pathComplexDimension);
        assertEquals(0,allKilled.direct.imageDimension);
        assertNull(allKilled.directOnlyWitness());
    }
    @Test public void oneComplexSpinElementSeparatesOppositeSignedTraces() throws Exception {
        parents();
        var s = m.localCarrierDescent;
        var jets = s.session115.session116.session117.session118.session119;
        var w = run(s.session113.weylInputs, new Session113Lorentz.Request((Session107Operator.Frozen) equipped.audit.target.parent.lift(),
                new Session113Lorentz.Background("supplied M", "g", "o", "t", "spin")), "lorentz-weyl-dictionary-s113", Session113Lorentz.Weyl.class);
        var plus = run(jets.parityJetInputs, new Session119SourceFoldJets.Request(1, 0), "source-orbifold-parity-jets-s119-c2", Session119SourceFoldJets.Result.class);
        var minus = run(jets.parityJetInputs, new Session119SourceFoldJets.Request(-1, 0), "source-orbifold-parity-jets-s119-c2", Session119SourceFoldJets.Result.class);
        var z = Qi.of(2, 1);
        RationalComplex[][] g = {{z,Qi.ZERO},{Qi.ZERO,Qi.ONE.divide(z)}};
        var key = "lorentz-signed-jet-action-s131";
        var a = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, plus, g), key, Session131LorentzJetAction.Result.class);
        var b = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, minus, g), key, Session131LorentzJetAction.Result.class);
        var ck = "lorentz-opposite-trace-s131";
        var r = run(jets.oppositeTraceInputs, new Session131LorentzJetAction.OppositeTraceRequest(a, b), ck, Session131LorentzJetAction.OppositeTrace.class);
        assertEquals(0, r.elementLinearHomDimension);
        assertTrue(r.fullLinearHomVanishesByThisElement);
        assertTrue(Qi.equal(Qi.mul(r.antiLinear(), Qi.conj(a.block(0))), Qi.mul(b.block(0), r.antiLinear())));
        var id = Qi.identity(2);
        var ia = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, plus, id), key, Session131LorentzJetAction.Result.class);
        var ib = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, minus, id), key, Session131LorentzJetAction.Result.class);
        var both = run(jets.oppositeTraceInputs, new Session131LorentzJetAction.OppositeTraceRequest(ia, ib), ck, Session131LorentzJetAction.OppositeTrace.class);
        assertEquals(ia.block(0).length * ib.block(0).length, both.elementLinearHomDimension);
        assertFalse(both.fullLinearHomVanishesByThisElement);
        rejects(() -> new Session131LorentzJetAction.OppositeTraceRequest(a, ib), "same actual supplied Weyl parent and Spin element");

        RationalComplex[][] h = {{Qi.ONE,Qi.I},{Qi.ZERO,Qi.ONE}};
        var ha = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, plus, h), key, Session131LorentzJetAction.Result.class);
        var hb = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, minus, h), key, Session131LorentzJetAction.Result.class);
        var realKey = "lorentz-charge-fixed-trace-s132";
        var all = run(jets.realTraceInputs, new Session131LorentzJetAction.TraceRealityRequest(List.of(r.parents,
                new Session131LorentzJetAction.OppositeTraceRequest(ha, hb))), realKey, Session131LorentzJetAction.TraceReality.class);
        assertEquals(2, all.testedRealCommutantDimension);
        assertTrue(all.noProperSpinEquivariantRealTraceProjector);
        assertEquals(4, Qi.rank(all.fixedFrame()));
        var diagonalOnly = run(jets.realTraceInputs, new Session131LorentzJetAction.TraceRealityRequest(List.of(r.parents)),
                realKey, Session131LorentzJetAction.TraceReality.class);
        assertEquals(4, diagonalOnly.testedRealCommutantDimension);
        assertFalse(diagonalOnly.noProperSpinEquivariantRealTraceProjector);
        var identityOnly = run(jets.realTraceInputs, new Session131LorentzJetAction.TraceRealityRequest(List.of(both.parents)),
                realKey, Session131LorentzJetAction.TraceReality.class);
        assertEquals(16, identityOnly.testedRealCommutantDimension);
        assertFalse(identityOnly.noProperSpinEquivariantRealTraceProjector);
        var anotherPlus = Session119SourceFoldJets.construct(new Session119SourceFoldJets.Request(1, 0));
        var otherA = run(jets.lorentzJetInputs, new Session131LorentzJetAction.Request(w, anotherPlus, g), key, Session131LorentzJetAction.Result.class);
        rejects(() -> new Session131LorentzJetAction.TraceRealityRequest(List.of(r.parents,
                new Session131LorentzJetAction.OppositeTraceRequest(otherA, b))), "common actual opposite signed trace");
    }
}
