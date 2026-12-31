package mathematics.jordan;

import mathematics.numbers.Rational;
import mathematics.numbers.RationalComplex;
import org.junit.Test;
import static mathematics.jordan.Session122ConnectionWilsonTest.*;
import static org.junit.Assert.*;

public class Session131OverlapActionComparisonTest {
    private static Session122OverlapSource.Result overlap(Session122ConnectionWilson.Result w){
        var sign=new Rational[]{Rational.ZERO,Rational.of(49,30),Rational.ZERO,Rational.of(-8,15)};
        var p=run(owner.connectionOverlapInputs,new Session122ConnectionWilson.OverlapRequest(w,Rational.of(3,4),Rational.ONE,sign),
                "source-edge-overlap-input-s122-c1",Session122OverlapSource.Request.class);
        return run(owner.overlapInputs,p,"certified-source-overlap-s122",Session122OverlapSource.Result.class);
    }
    private static Session131OverlapActionComparison.Result compare(Session122ConnectionWilson.Result a,Session122ConnectionWilson.Result b,
            Session122OverlapSource.Result oa,Session122OverlapSource.Result ob,RationalComplex[][] x){
        var h=run(owner.connectionHomInputs,new Session131ParallelConnectionHom.Request(a,b,true),"source-edge-parallel-hom-s131",Session131ParallelConnectionHom.Result.class);
        var wh=run(owner.connectionHoms,h,"source-edge-wilson-hom-s131",Session131WilsonOperatorHom.Result.class);
        var o=run(owner.certifiedOverlapHomInputs,new Session131CertifiedOverlapHom.Request(wh,oa,ob),"source-edge-overlap-hom-s131",Session131CertifiedOverlapHom.Result.class);
        return run(owner.overlapActionComparisonInputs,new Session131OverlapActionComparison.Request(o,o.coordinatesFor(x)),
                "source-edge-overlap-action-compare-s131",Session131OverlapActionComparison.Result.class);
    }
    @Test public void fullHessianDoesNotGuaranteeTransportOfIncludedProfiles(){
        init();
        // Catalogue 0 is the existing S119 proper-profile witness, unlike the S122 catalogue 7 control.
        var profiles=source(0);
        var a=produce("overlap_profile_parent",request(profiles,0,2,Rational.ZERO));
        var oa=overlap(a);
        var t=Session122OverlapSourceTest.frames(2,false);
        var moved=run(owner.connectionTransports,new Session122ConnectionWilson.TransportRequest(a,t),"source-edge-wilson-frame-s122-c1",Session122ConnectionWilson.Result.class);
        var c=compare(a,moved,oa,overlap(moved),Session107Effective.inverse(Session122OverlapSource.local(t,a.vertices,a.coefficientDimension)));
        assertTrue(c.isometry&&c.rawCongruence&&c.fullHessianCongruence);
        assertTrue(c.profileMaps&&c.reducedHessianCongruence);
        var request=a.parents;var ep=request.equipment;
        var j=new RationalComplex[a.vertices][][];var g=new RationalComplex[a.vertices][][];var gamma=new RationalComplex[a.vertices][][];
        for(int v=0;v<a.vertices;v++){j[v]=ep.real(v);g[v]=ep.metric(v);gamma[v]=request.gamma(v);}
        var profileOnly=new RationalComplex[a.vertices][][];
        var inclusion=profiles.parent.inclusion();
        var constraint=profiles.parent.constraint();
        int leakingSite=-1;
        for(int v=0;v<a.vertices;v++){
            profileOnly[v]=Qi.identity(a.coefficientDimension);
            var e=Qi.zero(a.vertices,a.vertices);e[v][v]=Qi.ONE;
            if(leakingSite<0&&!Qi.isZero(Qi.mul(constraint,Qi.mul(e,inclusion)))) leakingSite=v;
        }
        assertTrue("actual proper-profile fixture has a non-invariant site multiplier",leakingSite>=0);
        profileOnly[leakingSite]=Qi.scale(profileOnly[leakingSite],Qi.of(2,0));
        var changed=produce("changed_profiles_only",new Session122ConnectionWilson.Request(ep.source,ep.coefficientDimension,ep.realSquare,ep.normalization,j,g,profileOnly,gamma,
                links(request),odd(request),weights(request),request.wilsonWeight));
        var d=compare(a,changed,oa,overlap(changed),Qi.identity(a.dimension));
        assertTrue(d.isometry&&d.fullHessianCongruence);
        assertFalse(d.profileMaps);
        assertNull(d.profileArrow());
        assertFalse(Qi.isZero(d.profileLeakage()));
    }
}
