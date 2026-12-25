package mathematics.jordan;

import algebra.concrete.ConcreteMathematics;
import algebra.imp.Algebra;
import mathematics.linear.RationalVector;
import mathematics.linear.SymmetricTensorSelection;
import mathematics.numbers.Rational;
import mathematics.topology.*;
import java.util.*;
import org.junit.Test;
import static org.junit.Assert.*;

/** Production slices enter MathTool via public typed flows; explicit comparator inputs never become native physics. */
public class NativeTransitionAndResetTest {
    private static final ConcreteMathematics M=new ConcreteMathematics();
    private static Rational q(long x) { return Rational.of(x); }
    private static RationalVector v(long... x) { Rational[] a=new Rational[x.length];for(int i=0;i<x.length;i++)a[i]=q(x[i]);return new RationalVector(a); }
    private static void rejects(Runnable r) { try { r.run();fail("must reject invalid input"); } catch(RuntimeException expected) { assertNotNull(expected); } }
    @SuppressWarnings("unchecked") private static <I,O> O run(Algebra<I> carrier,I input,String operation) {
        return (O)M.flow(carrier,Collections.singletonList(input)).performAlgebraTransfer(operation).collectAlgebraItems().get(0).getResult();
    }
    private static TransitionState apply(LocalTransitionRequest r) { return run(M.nativeLocalDynamics.requests(),r,"NativeLocalDynamics.transition-apply"); }
    private static ResetDifferentialCertificate reset(ResetDifferentialInput r) { return run(M.nativeResetDifferentials.inputs(),r,"NativeResetDifferential.differentiate"); }
    private static TransitionState compose(TransitionState a,TransitionState b) {
        return (TransitionState)M.flow(M.nativeLocalDynamics,Collections.singletonList(a)).performCustomResultOperation("transition-compose",b).collectAlgebraItems().get(0).getResult();
    }
    @Test public void registeredAlgebrasAndOperationsAreDiscoverable() {
        assertSame(M.nativeLocalDynamics.algebra(),M.mathTool.getAlgebra("NativeLocalDynamics"));
        assertSame(M.nativeResetDifferentials.algebra(),M.mathTool.getAlgebra("NativeResetDifferential"));
        assertNotNull(M.nativeLocalDynamics.operations().get("balance-system"));
        assertNotNull(M.nativeLocalDynamics.operations().get("observable-identifiability"));
        assertNotNull(M.nativeResetDifferentials.operations().get("composite-spatial-rank"));
        assertTrue(M.operations().containsKey("NativeResetDifferential.metric-completion-comparison"));
        assertTrue(M.operations().containsKey("NativeResetDifferential.validate-map"));assertTrue(M.operations().containsKey("NativeResetDifferential.rank-comparison"));
        assertTrue(M.operations().containsKey("NativeLocalDynamics.transition-compose"));
    }
    @Test public void missingOrderingAndQueueNeverSupplyALaw() {
        for(UpdateLaw.Evidence e:new UpdateLaw.Evidence[]{UpdateLaw.Evidence.SOURCE_INPUT_MISSING,UpdateLaw.Evidence.MONOTONE_ORDER_ONLY,UpdateLaw.Evidence.QUEUE_ONLY}) {
            UpdateLaw law=UpdateLaw.missing(e,"r",2,DerivationIdentity.digest("declared scoped search"),Collections.singletonList("Q101-SYNTHESIS-P216"));
            TransitionState x=run(M.nativeLocalDynamics.updateLaws(),law,"NativeLocalDynamics.update-law-inspect");
            assertTrue(x.isValid());assertEquals(TransitionState.Status.UPDATE_LAW_ABSENT,x.status);assertNull(x.postState);
            assertFalse(x.globallyWellPosedOnDeclaredSpace);assertFalse(x.nativeTransition());assertFalse(law.nativeLaw());
            TransitionState y=apply(LocalTransitionRequest.unconstrained(law,v(1,2),q(3)));assertNull(y.postState);
            rejects(()->law.apply(v(1,2),q(1)));
        }
    }
    @Test public void translationDimensionEndpointsAndPublicLawRepresentation(){
        for(int n:new int[]{1,8}){Rational[] a=new Rational[n];Arrays.fill(a,Rational.ZERO);UpdateLaw law=UpdateLaw.translation("r",new RationalVector(a));assertTrue(law.isValid());assertTrue(law.canonical().contains("DECLARED_TRANSLATION"));assertTrue(law.canonical().contains(String.valueOf((char)10)+n+String.valueOf((char)10)));}
        for(int n:new int[]{0,9})rejects(()->UpdateLaw.missing(UpdateLaw.Evidence.SOURCE_INPUT_MISSING,"r",n,DerivationIdentity.digest("scoped missing-law record"),Collections.emptyList()));
    }
    @Test public void declaredTranslationIsExactAndNotNative() {
        UpdateLaw law=UpdateLaw.translation("r",v(1,-2));
        TransitionState x=apply(LocalTransitionRequest.unconstrained(law,v(3,4),q(2)));
        assertEquals(v(5,0),x.postState);assertTrue(x.isValid());assertTrue(x.globallyWellPosedOnDeclaredSpace);
        assertEquals(DerivationProvenance.EXTERNAL_COMPARATOR,x.identity.provenance);assertFalse(x.nativeTransition());
        assertEquals(64,x.identity.inputHash.length());assertEquals(64,x.identity.outputHash.length());
    }
    @Test public void alteredActualTransitionCannotPassItsValidityPredicate() throws Exception {
        TransitionState x=apply(LocalTransitionRequest.unconstrained(UpdateLaw.translation("r",v(1)),v(0),q(1)));assertTrue(x.isValid());java.lang.reflect.Field f=TransitionState.class.getDeclaredField("globallyWellPosedOnDeclaredSpace");f.setAccessible(true);f.set(x,false);java.lang.reflect.Field identity=TransitionState.class.getDeclaredField("identity");identity.setAccessible(true);identity.set(x,new DerivationIdentity(x.identity.operationId,x.certificateInput(),x.certificatePayload(),x.request.region,x.identity.provenance));assertTrue(x.identity.validFor(x.identity.operationId,x.certificateInput(),x.certificatePayload(),x.request.region,x.identity.provenance));assertFalse(x.isValid());
    }
    @Test public void rehashedAbsentLawCannotClaimWellPosednessOrConstraintInvariance() throws Exception {
        for(String name:Arrays.asList("globallyWellPosedOnDeclaredSpace","linearConstraintInvariant","postSatisfiesConstraints")) {
            UpdateLaw law=UpdateLaw.missing(UpdateLaw.Evidence.SOURCE_INPUT_MISSING,"r",1,DerivationIdentity.digest("bounded absent-law source record"),Collections.emptyList());
            TransitionState x=run(M.nativeLocalDynamics.updateLaws(),law,"NativeLocalDynamics.update-law-inspect");assertTrue(x.isValid());
            java.lang.reflect.Field f=TransitionState.class.getDeclaredField(name);f.setAccessible(true);f.set(x,true);
            java.lang.reflect.Field id=TransitionState.class.getDeclaredField("identity");id.setAccessible(true);id.set(x,new DerivationIdentity(x.identity.operationId,x.certificateInput(),x.certificatePayload(),x.request.region,x.identity.provenance));
            assertTrue(x.identity.validFor(x.identity.operationId,x.certificateInput(),x.certificatePayload(),x.request.region,x.identity.provenance));assertFalse(name,x.isValid());
        }
    }
    @Test public void explicitSemigroupCompositionAndIdentity() {
        UpdateLaw law=UpdateLaw.translation("r",v(1,2));
        TransitionState a=apply(LocalTransitionRequest.unconstrained(law,v(0,0),q(2)));
        TransitionState b=apply(LocalTransitionRequest.unconstrained(law,a.postState,q(3)));
        TransitionState c=compose(a,b);assertEquals(v(5,10),c.postState);assertEquals(q(5),c.request.parameter);assertEquals(2,c.producers().size());assertTrue(c.isValid());
        TransitionState id=apply(LocalTransitionRequest.unconstrained(law,v(0,0),q(0)));
        assertEquals(a.postState,compose(id,a).postState);
        TransitionState d=apply(LocalTransitionRequest.unconstrained(law,b.postState,q(4)));
        assertEquals(compose(compose(a,b),d).postState,compose(a,compose(b,d)).postState);
    }
    @Test public void compositionRejectsDifferentLawStateAndRegion() {
        UpdateLaw law=UpdateLaw.translation("r",v(1));
        TransitionState a=apply(LocalTransitionRequest.unconstrained(law,v(0),q(1)));
        TransitionState wrongState=apply(LocalTransitionRequest.unconstrained(law,v(2),q(1)));
        TransitionState wrongLaw=apply(LocalTransitionRequest.unconstrained(UpdateLaw.translation("r",v(2)),v(1),q(1)));
        TransitionState wrongRegion=apply(LocalTransitionRequest.unconstrained(UpdateLaw.translation("other",v(1)),v(1),q(1)));
        rejects(()->compose(a,wrongState));rejects(()->compose(a,wrongLaw));rejects(()->compose(a,wrongRegion));
    }
    @Test public void constraintsUseExactGeneratorAndSeparateResiduals() {
        Rational[][] a={{q(1),q(1)}};Rational[] c={q(5)};
        LocalTransitionRequest invariant=new LocalTransitionRequest(UpdateLaw.translation("r",v(1,-1)),"r",v(2,3),q(2),a,c);
        TransitionState x=run(M.nativeLocalDynamics.requests(),invariant,"NativeLocalDynamics.constraint-action");
        assertTrue(x.linearConstraintInvariant);assertTrue(x.preSatisfiesConstraints);assertTrue(x.postSatisfiesConstraints);
        LocalTransitionRequest nonInvariant=new LocalTransitionRequest(UpdateLaw.translation("r",v(1,0)),"r",v(2,3),q(2),a,c);
        TransitionState y=run(M.nativeLocalDynamics.requests(),nonInvariant,"NativeLocalDynamics.constraint-action");
        assertFalse(y.linearConstraintInvariant);assertTrue(y.preSatisfiesConstraints);assertFalse(y.postSatisfiesConstraints);
    }
    @Test public void localityAndWellPosednessStayInDeclaredDomain() {
        UpdateLaw law=UpdateLaw.translation("local-r",v(2));
        TransitionState l=run(M.nativeLocalDynamics.requests(),LocalTransitionRequest.unconstrained(law,v(1),q(3)),"NativeLocalDynamics.locality-check");
        TransitionState w=run(M.nativeLocalDynamics.updateLaws(),law,"NativeLocalDynamics.well-posedness-check");
        assertEquals("local-r",l.identity.region);assertEquals(v(7),l.postState);assertTrue(w.globallyWellPosedOnDeclaredSpace);
        rejects(()->new LocalTransitionRequest(law,"elsewhere",v(1),q(1),new Rational[0][],new Rational[0]));
    }
    @Test public void invocationIdentityDoesNotDestabilizeMathematicalHash() {
        UpdateLaw law=UpdateLaw.translation("r",v(1));LocalTransitionRequest input=LocalTransitionRequest.unconstrained(law,v(0),q(1));
        TransitionState a=apply(input),b=apply(input);assertNotEquals(a.identity.runId,b.identity.runId);assertEquals(a.identity.outputHash,b.identity.outputHash);
        TransitionState a2=apply(LocalTransitionRequest.unconstrained(law,v(1),q(2))),b2=apply(LocalTransitionRequest.unconstrained(law,v(1),q(2)));
        assertEquals(compose(a,a2).identity.outputHash,compose(b,b2).identity.outputHash);
    }
    @Test public void blockJacobiansKeepFullAndSpatialKernelsSeparate() {
        Rational[][] inclusion={{q(1),q(0)},{q(0),q(1)},{q(0),q(0)}};
        for(int b=-3;b<=3;b++) {
            Rational[][] j={{q(0),q(0),q(0)},{q(0),q(1),q(0)},{q(b),q(0),q(1)}};
            ResetDifferentialCertificate x=reset(ResetDifferentialInput.linear("r",j,inclusion));
            assertTrue(x.isValid());assertEquals(Integer.valueOf(1),x.fullNullity);assertEquals(Integer.valueOf(b==0?1:0),x.spatialNullity);
            assertEquals(x.fullNullity,x.fullFibreDimension);assertEquals(x.spatialNullity,x.spatialFibreDimension);
            assertFalse(x.nativeMap());assertEquals(DerivationProvenance.EXTERNAL_COMPARATOR,x.identity.provenance);
            for(Rational[] k:x.fullKernel()) for(Rational value:SymmetricTensorSelection.apply(j,k)) assertEquals(q(0),value);
        }
    }
    @Test public void arbitrarySpatialInclusionIsActuallyUsed() {
        ResetDifferentialInput r=ResetDifferentialInput.linear("r",new Rational[][]{{q(1),q(0)}},new Rational[][]{{q(0)},{q(1)}});
        ResetDifferentialCertificate x=run(M.nativeResetDifferentials.inputs(),r,"NativeResetDifferential.spatial-kernel");
        assertEquals(Integer.valueOf(1),x.spatialNullity);assertEquals(Integer.valueOf(1),x.fullNullity);assertEquals("C_INFINITY_ON_DECLARED_STRATUM",x.regularity());assertEquals("AFFINE_CONSTANT_RANK",x.fibreJustification());
        ResetDifferentialCertificate y=run(M.nativeResetDifferentials.inputs(),r,"NativeResetDifferential.full-nullity");assertEquals(x.fullNullity,y.fullNullity);
    }
    @Test public void missingResetNeverFillsAnyRank() {
        ResetDifferentialCertificate x=reset(ResetDifferentialInput.absent("r"));
        assertTrue(x.isValid());assertEquals(ResetDifferentialCertificate.Status.NATIVE_RESET_NOT_DERIVED,x.status);assertEquals("NOT_SUPPLIED",x.regularity());assertEquals("EXACT_SCALAR_LEVEL_SET_OR_ABSENT",x.fibreJustification());
        assertNull(x.fullNullity);assertNull(x.spatialNullity);assertNull(x.fullFibreDimension);assertFalse(x.differentialDefined);assertFalse(x.nativeMap());
    }
    @Test public void nonsmoothAndSingularFibresAreNotJacobianNullities() {
        ResetDifferentialCertificate a=run(M.nativeResetDifferentials.inputs(),ResetDifferentialInput.absoluteValue("r",q(0)),"NativeResetDifferential.fibre-analysis");
        assertTrue(a.isValid());assertEquals("NONDIFFERENTIABLE_AT_POINT",a.regularity());assertFalse(a.differentialDefined);assertNull(a.fullNullity);assertEquals(Integer.valueOf(0),a.fullFibreDimension);
        assertEquals(ResetDifferentialCertificate.Status.DIFFERENTIAL_NOT_DEFINED,a.status);
        ResetDifferentialCertificate b=reset(ResetDifferentialInput.square("r",q(0)));
        assertTrue(b.isValid());assertTrue(b.differentialDefined);assertFalse(b.constantRankNearPoint);assertEquals(Integer.valueOf(1),b.spatialNullity);assertEquals(Integer.valueOf(0),b.spatialFibreDimension);
        for(long p:new long[]{-2,2}) { ResetDifferentialCertificate c=reset(ResetDifferentialInput.absoluteValue("r",q(p)));assertEquals(Integer.valueOf(0),c.fullNullity);assertTrue(c.constantRankNearPoint); }
    }
    @Test public void malformedMatricesAndNoninjectiveSpatialDirectionsReject() {
        rejects(()->ResetDifferentialInput.linear("r",new Rational[][]{{q(1),q(0)},{q(1)}},new Rational[][]{{q(1)},{q(0)}}));
        rejects(()->ResetDifferentialInput.linear("r",new Rational[][]{{q(1)}},new Rational[][]{{q(0)}}));
        rejects(()->ResetDifferentialInput.linear("r",new Rational[][]{{q(1),q(0)}},new Rational[][]{{q(1)}}));
        rejects(()->ResetDifferentialInput.linear("r",new Rational[0][],new Rational[][]{{q(1)}}));
    }
    @Test public void exactDomainsRejectEightyMalformedInputCases() {
        // 80 input-domain cases, NOT 80 production code mutants; these do not satisfy T8390 by relabelling.
        for(int i=1;i<=20;i++) {
            final int k=i;UpdateLaw law=UpdateLaw.translation("r",v(1));
            rejects(()->LocalTransitionRequest.unconstrained(law,v(0),q(-k)));
            rejects(()->new LocalTransitionRequest(law,"wrong-"+k,v(0),q(1),new Rational[0][],new Rational[0]));
            rejects(()->UpdateLaw.missing(UpdateLaw.Evidence.SOURCE_INPUT_MISSING,"r",1,"not-a-sha-"+k,Collections.emptyList()));
            rejects(()->ResetDifferentialInput.linear("r",new Rational[][]{{q(k),q(0)}},new Rational[][]{{q(0)},{q(0)}}));
        }
    }
    @Test public void defensiveCopiesProtectConstraintsAndRankWitnesses() {
        Rational[][] j={{q(1),q(0)}},inc={{q(1),q(0)},{q(0),q(1)}};ResetDifferentialInput in=ResetDifferentialInput.linear("r",j,inc);
        j[0][0]=q(0);ResetDifferentialCertificate x=reset(in);assertEquals(Integer.valueOf(1),x.fullRank);
        Rational[][] kernel=x.fullKernel();kernel[0][1]=q(5);assertEquals(q(1),x.fullKernel()[0][1]);assertTrue(x.isValid());
    }
    @Test public void auxiliaryCarrierFlowRetainsMathToolInstanceIsolation() {
        ConcreteMathematics other=new ConcreteMathematics();UpdateLaw law=UpdateLaw.translation("r",v(1));
        rejects(()->M.flow(other.nativeLocalDynamics.updateLaws(),Collections.singletonList(law)));
    }
}
